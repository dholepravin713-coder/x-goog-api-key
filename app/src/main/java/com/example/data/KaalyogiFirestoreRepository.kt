package com.example.data

import android.content.Context
import com.example.R
import com.example.model.AppConfigDoc
import com.example.model.AuditLogDoc
import com.example.model.CustomCalendarEntryDoc
import com.example.model.UserFeedbackDoc
import com.example.model.UserProfileDoc
import com.example.model.UserReminderDoc
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class KaalyogiFirestoreRepository(private val db: FirebaseFirestore) {

    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private val auth = Firebase.auth

    private fun requireUserId(): String {
        val uid = auth.currentUser?.uid
        if (uid.isNullOrBlank()) {
            throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
        }
        return uid
    }

    private fun handleStreamError(error: Throwable, uid: String, op: OperationType, path: String) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) throw error
        val exceptionToLog = firestoreError ?: (error as? Exception)
        if (exceptionToLog != null && auth.currentUser?.uid == uid) {
            handleFirestoreError(exceptionToLog, op, path)
        }
    }

    fun observeReminders(uid: String): Flow<List<UserReminderDoc>> = flow {
        if (uid.isBlank() || auth.currentUser?.uid != uid) return@flow
        val path = "users/$uid/reminders"
        emitAll(
            db.collection("users").document(uid).collection("reminders")
                .snapshots()
                .map { snap ->
                    snap.toObjects(UserReminderDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedBy { it.dateIso }
                }
                .catch { error ->
                    handleStreamError(error, uid, OperationType.LIST, path)
                    throw error
                }
        )
    }

    fun observeCustomEntries(uid: String, isAdmin: Boolean): Flow<List<CustomCalendarEntryDoc>> = flow {
        if (uid.isBlank() || auth.currentUser?.uid != uid) return@flow
        val path = "custom_entries"
        val query = if (isAdmin) {
            db.collection(path)
        } else {
            db.collection(path).whereEqualTo("published", true)
        }
        emitAll(
            query.snapshots()
                .map { snap ->
                    snap.toObjects(CustomCalendarEntryDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedByDescending { it.dateIso }
                }
                .catch { error ->
                    handleStreamError(error, uid, OperationType.LIST, path)
                    throw error
                }
        )
    }

    fun observeAppConfig(uid: String): Flow<AppConfigDoc?> = flow {
        if (uid.isBlank() || auth.currentUser?.uid != uid) return@flow
        val path = "app_config/global"
        emitAll(
            db.collection("app_config").document("global")
                .snapshots()
                .map { snap ->
                    if (snap.exists()) {
                        snap.toObject(AppConfigDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                    } else null
                }
                .catch { error ->
                    handleStreamError(error, uid, OperationType.GET, path)
                    throw error
                }
        )
    }

    fun observeFeedback(uid: String, isAdmin: Boolean): Flow<List<UserFeedbackDoc>> = flow {
        if (uid.isBlank() || auth.currentUser?.uid != uid) return@flow
        val path = "feedback"
        val query = if (isAdmin) {
            db.collection(path)
        } else {
            db.collection(path).whereEqualTo("userId", uid)
        }
        emitAll(
            query.snapshots()
                .map { snap ->
                    snap.toObjects(UserFeedbackDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    handleStreamError(error, uid, OperationType.LIST, path)
                    throw error
                }
        )
    }

    fun observeAuditLogs(uid: String): Flow<List<AuditLogDoc>> = flow {
        if (uid.isBlank() || auth.currentUser?.uid != uid || !GoogleAuthHelper.isBootstrappedAdmin()) return@flow
        val path = "audit_logs"
        emitAll(
            db.collection(path)
                .snapshots()
                .map { snap ->
                    snap.toObjects(AuditLogDoc::class.java, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE)
                        .sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    handleStreamError(error, uid, OperationType.LIST, path)
                    throw error
                }
        )
    }

    suspend fun upsertUserProfile(
        displayName: String,
        languageCode: String,
        cityId: String,
        stateCode: String,
        calendarViewStyle: String,
        reducedMotion: Boolean,
        quizScoreTotal: Long
    ): Result<Unit> {
        var docPath = "users/unauthenticated"
        return try {
            val uid = requireUserId()
            docPath = "users/$uid"
            val safeName = displayName.trim().ifBlank { "Kaalyogi User" }.take(80)
            val safeLang = if (languageCode in listOf("mr", "hi", "gu", "en")) languageCode else "mr"
            val safeStyle = if (calendarViewStyle in listOf("TRADITIONAL", "MODERN", "COMPACT")) calendarViewStyle else "TRADITIONAL"
            val docRef = db.collection("users").document(uid)
            val snap = docRef.get().await()
            if (snap.exists()) {
                docRef.update(
                    mapOf(
                        "displayName" to safeName,
                        "languageCode" to safeLang,
                        "cityId" to cityId.take(64),
                        "stateCode" to stateCode.take(10),
                        "calendarViewStyle" to safeStyle,
                        "reducedMotion" to reducedMotion,
                        "quizScoreTotal" to quizScoreTotal.coerceIn(0L, 1_000_000L),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "displayName" to safeName,
                        "languageCode" to safeLang,
                        "cityId" to cityId.take(64),
                        "stateCode" to stateCode.take(10),
                        "calendarViewStyle" to safeStyle,
                        "reducedMotion" to reducedMotion,
                        "quizScoreTotal" to quizScoreTotal.coerceIn(0L, 1_000_000L),
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun addReminder(
        title: String,
        dateIso: String,
        timeText: String,
        category: String,
        note: String?
    ): Result<Unit> {
        var docPath = "users/unauthenticated/reminders"
        return try {
            val uid = requireUserId()
            val cleanTitle = title.trim().take(120)
            require(cleanTitle.isNotEmpty()) { "Title cannot be empty" }
            require(Regex("^[0-9]{4}-[0-9]{2}-[0-9]{2}$").matches(dateIso)) { "Invalid date format" }
            val validCat = if (category in listOf("EKADASHI", "FESTIVAL", "BIRTHDAY", "HOLIDAY", "EXAM", "PERSONAL")) category else "PERSONAL"
            val docRef = db.collection("users").document(uid).collection("reminders").document()
            docPath = docRef.path
            val payload = mutableMapOf<String, Any?>(
                "userId" to uid,
                "title" to cleanTitle,
                "dateIso" to dateIso,
                "timeText" to timeText.trim().ifBlank { "07:00" }.take(10),
                "category" to validCat,
                "note" to note?.trim()?.take(400)?.ifBlank { null },
                "active" to true,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null }
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun toggleReminder(reminderId: String, active: Boolean): Result<Unit> {
        var docPath = "users/unauthenticated/reminders/$reminderId"
        return try {
            val uid = requireUserId()
            require(reminderId.isNotBlank())
            val docRef = db.collection("users").document(uid).collection("reminders").document(reminderId)
            docPath = docRef.path
            docRef.update(
                mapOf(
                    "active" to active,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteReminder(reminderId: String): Result<Unit> {
        var docPath = "users/unauthenticated/reminders/$reminderId"
        return try {
            val uid = requireUserId()
            require(reminderId.isNotBlank())
            val docRef = db.collection("users").document(uid).collection("reminders").document(reminderId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun submitFeedback(category: String, message: String, rating: Int): Result<Unit> {
        var docPath = "feedback"
        return try {
            val uid = requireUserId()
            val cleanMsg = message.trim().take(1000)
            require(cleanMsg.length >= 3) { "Message must be at least 3 characters" }
            val validCat = if (category in listOf("PANCHANG_CORRECTION", "FESTIVAL", "EXAM_FACT", "FEATURE", "GENERAL")) category else "GENERAL"
            val docRef = db.collection("feedback").document()
            docPath = docRef.path
            docRef.set(
                mapOf(
                    "userId" to uid,
                    "category" to validCat,
                    "message" to cleanMsg,
                    "rating" to rating.coerceIn(1, 5),
                    "status" to "OPEN",
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun adminCreateEntry(
        entryType: String,
        dateIso: String,
        titleEn: String,
        titleMr: String,
        titleHi: String,
        titleGu: String,
        summaryEn: String,
        summaryMr: String,
        summaryHi: String,
        summaryGu: String,
        sourceRef: String,
        published: Boolean
    ): Result<Unit> {
        var docPath = "custom_entries"
        return try {
            val uid = requireUserId()
            val validType = if (entryType in listOf("FESTIVAL", "EXAM_FACT", "HOLIDAY", "ARTICLE", "ANNOUNCEMENT")) entryType else "FESTIVAL"
            require(Regex("^[0-9]{4}-[0-9]{2}-[0-9]{2}$").matches(dateIso)) { "Date must be YYYY-MM-DD" }
            val tEn = titleEn.trim().take(160).ifBlank { titleMr.trim().take(160) }
            require(tEn.isNotEmpty()) { "Title required" }
            val sEn = summaryEn.trim().take(2000).ifBlank { summaryMr.trim().take(2000) }
            require(sEn.isNotEmpty()) { "Summary required" }
            val docRef = db.collection("custom_entries").document()
            docPath = docRef.path
            docRef.set(
                mapOf(
                    "entryType" to validType,
                    "dateIso" to dateIso,
                    "titleEn" to tEn,
                    "titleMr" to titleMr.trim().ifBlank { tEn }.take(160),
                    "titleHi" to titleHi.trim().ifBlank { tEn }.take(160),
                    "titleGu" to titleGu.trim().ifBlank { tEn }.take(160),
                    "summaryEn" to sEn,
                    "summaryMr" to summaryMr.trim().ifBlank { sEn }.take(2000),
                    "summaryHi" to summaryHi.trim().ifBlank { sEn }.take(2000),
                    "summaryGu" to summaryGu.trim().ifBlank { sEn }.take(2000),
                    "sourceRef" to sourceRef.trim().ifBlank { "Kaalyogi Editorial" }.take(240),
                    "published" to published,
                    "updatedBy" to uid,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            writeAuditLog("CREATE_ENTRY", "custom_entries", docRef.id, "Created $validType: $tEn")
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun adminTogglePublishEntry(entryId: String, published: Boolean): Result<Unit> {
        var docPath = "custom_entries/$entryId"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("custom_entries").document(entryId)
            docPath = docRef.path
            docRef.update(
                mapOf(
                    "published" to published,
                    "updatedBy" to uid,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            writeAuditLog(if (published) "PUBLISH_ENTRY" else "UNPUBLISH_ENTRY", "custom_entries", entryId, "Set published=$published")
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun adminUpdateFeedbackStatus(feedbackId: String, status: String): Result<Unit> {
        var docPath = "feedback/$feedbackId"
        return try {
            requireUserId()
            val validStatus = if (status in listOf("OPEN", "REVIEWED", "RESOLVED")) status else "REVIEWED"
            val docRef = db.collection("feedback").document(feedbackId)
            docPath = docRef.path
            docRef.update(
                mapOf(
                    "status" to validStatus,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            writeAuditLog("UPDATE_FEEDBACK", "feedback", feedbackId, "Marked feedback as $validStatus")
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun adminSaveAppConfig(
        adsEnabled: Boolean,
        homeBannerEnabled: Boolean,
        calendarAdEnabled: Boolean,
        panchangAdEnabled: Boolean,
        articlesAdEnabled: Boolean,
        adMode: String,
        admobBannerUnitId: String,
        sponsorTitle: String,
        sponsorSubtitle: String,
        sponsorCtaLabel: String,
        sponsorTargetUrl: String,
        minYear: Int,
        maxYear: Int,
        appVersionLabel: String,
        bannerNotice: String
    ): Result<Unit> {
        val docPath = "app_config/global"
        return try {
            val uid = requireUserId()
            val safeMin = minYear.coerceIn(1900, 2026)
            val safeMax = maxYear.coerceIn(2026, 2150)
            val validMode = if (adMode in listOf("ADMOB", "SPONSOR", "BOTH")) adMode else "BOTH"
            val cleanUnitId = admobBannerUnitId.trim().take(100)
                .ifBlank { "ca-app-pub-3940256099942544/6300978111" }
            val rawUrl = sponsorTargetUrl.trim().take(300)
            val safeUrl = if (rawUrl.isEmpty() || rawUrl.startsWith("https://") || Regex("^tel:[+0-9\\- ]+$").matches(rawUrl)) {
                rawUrl
            } else {
                ""
            }
            val cleanNotice = bannerNotice.trim().take(300)
            val docRef = db.collection("app_config").document("global")
            val snap = docRef.get().await()
            val baseFields = mapOf(
                "adsEnabled" to adsEnabled,
                "homeBannerEnabled" to homeBannerEnabled,
                "calendarAdEnabled" to calendarAdEnabled,
                "panchangAdEnabled" to panchangAdEnabled,
                "articlesAdEnabled" to articlesAdEnabled,
                "adMode" to validMode,
                "admobBannerUnitId" to cleanUnitId,
                "sponsorTitle" to sponsorTitle.trim().take(100),
                "sponsorSubtitle" to sponsorSubtitle.trim().take(220),
                "sponsorCtaLabel" to sponsorCtaLabel.trim().ifBlank { "Visit" }.take(40),
                "sponsorTargetUrl" to safeUrl,
                "minYear" to safeMin,
                "maxYear" to safeMax,
                "appVersionLabel" to appVersionLabel.trim().ifBlank { "1.0.0" }.take(40),
                "bannerNotice" to cleanNotice,
                "updatedBy" to uid,
                "updatedAt" to FieldValue.serverTimestamp()
            )
            if (snap.exists()) {
                docRef.update(baseFields).await()
            } else {
                docRef.set(baseFields + ("createdAt" to FieldValue.serverTimestamp())).await()
            }
            writeAuditLog("UPDATE_CONFIG", "app_config", "global", "adsEnabled=$adsEnabled mode=$validMode years=$safeMin..$safeMax")
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    private suspend fun writeAuditLog(action: String, collection: String, targetId: String, summary: String) {
        try {
            val user = auth.currentUser ?: return
            val docRef = db.collection("audit_logs").document()
            docRef.set(
                mapOf(
                    "actorUid" to user.uid,
                    "actorEmail" to (user.email ?: "admin@kaalyogi.app").take(160),
                    "action" to action.take(60),
                    "targetCollection" to collection.take(60),
                    "targetId" to targetId.take(128),
                    "summary" to summary.take(400),
                    "createdAt" to FieldValue.serverTimestamp()
                )
            ).await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, "audit_logs")
        }
    }
}
