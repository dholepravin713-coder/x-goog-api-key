package com.example.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

sealed class UiState<out T> {
    data object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}

@Keep
@IgnoreExtraProperties
data class UserProfileDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val languageCode: String = "mr",
    val cityId: String = "pune",
    val stateCode: String = "MH",
    val calendarViewStyle: String = "TRADITIONAL",
    val reducedMotion: Boolean = false,
    val quizScoreTotal: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class UserReminderDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val dateIso: String = "",
    val timeText: String = "07:00",
    val category: String = "PERSONAL",
    val note: String = "",
    val active: Boolean = true,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class UserFeedbackDoc(
    @DocumentId val id: String = "",
    val userId: String = "",
    val category: String = "GENERAL",
    val message: String = "",
    val rating: Long = 5L,
    val status: String = "OPEN",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CustomCalendarEntryDoc(
    @DocumentId val id: String = "",
    val entryType: String = "FESTIVAL",
    val dateIso: String = "",
    val titleEn: String = "",
    val titleMr: String = "",
    val titleHi: String = "",
    val titleGu: String = "",
    val summaryEn: String = "",
    val summaryMr: String = "",
    val summaryHi: String = "",
    val summaryGu: String = "",
    val sourceRef: String = "Kaalyogi Editorial",
    val published: Boolean = true,
    val updatedBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class AppConfigDoc(
    @DocumentId val id: String = "",
    val adsEnabled: Boolean = true,
    val homeBannerEnabled: Boolean = true,
    val calendarAdEnabled: Boolean = true,
    val panchangAdEnabled: Boolean = true,
    val articlesAdEnabled: Boolean = true,
    val adMode: String = "BOTH",
    val admobBannerUnitId: String = "ca-app-pub-3940256099942544/6300978111",
    val sponsorTitle: String = "",
    val sponsorSubtitle: String = "",
    val sponsorCtaLabel: String = "Visit",
    val sponsorTargetUrl: String = "",
    val minYear: Long = 2020L,
    val maxYear: Long = 2035L,
    val appVersionLabel: String = "1.0.0",
    val bannerNotice: String = "",
    val updatedBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class AuditLogDoc(
    @DocumentId val id: String = "",
    val actorUid: String = "",
    val actorEmail: String = "",
    val action: String = "",
    val targetCollection: String = "",
    val targetId: String = "",
    val summary: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null
)
