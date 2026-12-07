package com.example.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.CitiesAndStatesData
import com.example.data.DinvisheshAndCultureData
import com.example.data.GoogleAuthHelper
import com.example.data.KaalyogiFirestoreRepository
import com.example.data.LocalNotificationHelper
import com.example.data.LocalUserPreferences
import com.example.data.PreferencesRepository
import com.example.data.VerifiedCalendarData
import com.example.localization.AppStrings
import com.example.model.AppConfigDoc
import com.example.model.AppLanguage
import com.example.model.AuditLogDoc
import com.example.model.CalendarViewStyle
import com.example.model.CustomCalendarEntryDoc
import com.example.model.IndianCity
import com.example.model.PanchangDay
import com.example.model.SearchResultCategory
import com.example.model.SearchResultItem
import com.example.model.UiState
import com.example.model.UserFeedbackDoc
import com.example.model.UserReminderDoc
import com.example.model.VratEvent
import com.example.panchang.VedicAstronomyEngine
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.Locale

data class CalendarDateSelection(
    val year: Int,
    val month: Int,
    val day: Int
) {
    val dateIso: String get() = String.format(Locale.US, "%04d-%02d-%02d", year, month, day)
}

class KaalyogiViewModel(
    private val appContext: Context,
    private val prefsRepo: PreferencesRepository,
    private val firestoreRepo: KaalyogiFirestoreRepository
) : ViewModel() {

    val preferences: StateFlow<LocalUserPreferences> = prefsRepo.preferencesFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = LocalUserPreferences()
    )

    private val todayCal = Calendar.getInstance()
    val todaySelection = CalendarDateSelection(
        year = todayCal.get(Calendar.YEAR),
        month = todayCal.get(Calendar.MONTH) + 1,
        day = todayCal.get(Calendar.DAY_OF_MONTH)
    )

    private val _selectedDate = MutableStateFlow(todaySelection)
    val selectedDate: StateFlow<CalendarDateSelection> = _selectedDate.asStateFlow()

    private val _viewingYear = MutableStateFlow(todaySelection.year)
    val viewingYear: StateFlow<Int> = _viewingYear.asStateFlow()

    private val _viewingMonth = MutableStateFlow(todaySelection.month)
    val viewingMonth: StateFlow<Int> = _viewingMonth.asStateFlow()

    val selectedCity: StateFlow<IndianCity> = preferences.combine(_selectedDate) { prefs, _ ->
        CitiesAndStatesData.cityById(prefs.cityId)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), CitiesAndStatesData.defaultCity)

    val todayPanchang: StateFlow<PanchangDay> = preferences.combine(MutableStateFlow(todaySelection)) { prefs, today ->
        val city = CitiesAndStatesData.cityById(prefs.cityId)
        VedicAstronomyEngine.computeDay(today.year, today.month, today.day, city)
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000L),
        VedicAstronomyEngine.computeDay(todaySelection.year, todaySelection.month, todaySelection.day, CitiesAndStatesData.defaultCity)
    )

    val selectedPanchang: StateFlow<PanchangDay> = combine(preferences, _selectedDate) { prefs, sel ->
        val city = CitiesAndStatesData.cityById(prefs.cityId)
        VedicAstronomyEngine.computeDay(sel.year, sel.month, sel.day, city)
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000L),
        VedicAstronomyEngine.computeDay(todaySelection.year, todaySelection.month, todaySelection.day, CitiesAndStatesData.defaultCity)
    )

    val monthPanchangGrid: StateFlow<List<PanchangDay>> = combine(preferences, _viewingYear, _viewingMonth) { prefs, y, m ->
        val city = CitiesAndStatesData.cityById(prefs.cityId)
        VedicAstronomyEngine.computeMonthGrid(y, m, city)
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000L),
        VedicAstronomyEngine.computeMonthGrid(todaySelection.year, todaySelection.month, CitiesAndStatesData.defaultCity)
    )

    val prevMonthPanchangGrid: StateFlow<List<PanchangDay>> = combine(preferences, _viewingYear, _viewingMonth) { prefs, y, m ->
        val city = CitiesAndStatesData.cityById(prefs.cityId)
        val (py, pm) = if (m == 1) (y - 1) to 12 else y to (m - 1)
        VedicAstronomyEngine.computeMonthGrid(py, pm, city)
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000L),
        run {
            val (py, pm) = if (todaySelection.month == 1) (todaySelection.year - 1) to 12 else todaySelection.year to (todaySelection.month - 1)
            VedicAstronomyEngine.computeMonthGrid(py, pm, CitiesAndStatesData.defaultCity)
        }
    )

    val nextMonthPanchangGrid: StateFlow<List<PanchangDay>> = combine(preferences, _viewingYear, _viewingMonth) { prefs, y, m ->
        val city = CitiesAndStatesData.cityById(prefs.cityId)
        val (ny, nm) = if (m == 12) (y + 1) to 1 else y to (m + 1)
        VedicAstronomyEngine.computeMonthGrid(ny, nm, city)
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000L),
        run {
            val (ny, nm) = if (todaySelection.month == 12) (todaySelection.year + 1) to 1 else todaySelection.year to (todaySelection.month + 1)
            VedicAstronomyEngine.computeMonthGrid(ny, nm, CitiesAndStatesData.defaultCity)
        }
    )

    private val vratCache = mutableMapOf<String, List<VratEvent>>()

    fun getVratsForYear(year: Int, city: IndianCity): List<VratEvent> {
        val key = "${year}_${city.id}"
        return vratCache.getOrPut(key) {
            VerifiedCalendarData.generateVratsForYear(year, city)
        }
    }

    // --- Cloud Synced States (ONLY populated when authenticated with Google) ---
    private val _remindersState = MutableStateFlow<UiState<List<UserReminderDoc>>>(UiState.Success(emptyList()))
    val remindersState: StateFlow<UiState<List<UserReminderDoc>>> = _remindersState.asStateFlow()

    private val _customEntries = MutableStateFlow<List<CustomCalendarEntryDoc>>(emptyList())
    val customEntries: StateFlow<List<CustomCalendarEntryDoc>> = _customEntries.asStateFlow()

    private val _appConfig = MutableStateFlow(AppConfigDoc())
    val appConfig: StateFlow<AppConfigDoc> = _appConfig.asStateFlow()

    private val _feedbackList = MutableStateFlow<List<UserFeedbackDoc>>(emptyList())
    val feedbackList: StateFlow<List<UserFeedbackDoc>> = _feedbackList.asStateFlow()

    private val _auditLogs = MutableStateFlow<List<AuditLogDoc>>(emptyList())
    val auditLogs: StateFlow<List<AuditLogDoc>> = _auditLogs.asStateFlow()

    private val _actionMessage = MutableStateFlow<String?>(null)
    val actionMessage: StateFlow<String?> = _actionMessage.asStateFlow()

    private val _activeUid = MutableStateFlow<String?>(null)
    val activeUid: StateFlow<String?> = _activeUid.asStateFlow()

    private var syncJobs: MutableList<Job> = mutableListOf()

    fun attachAuthenticatedSync(uid: String, displayName: String) {
        if (uid.isBlank() || _activeUid.value == uid) return
        detachAuthenticatedSync()
        _activeUid.value = uid
        val isAdmin = GoogleAuthHelper.isBootstrappedAdmin()

        // Sync user profile preferences to Firestore
        viewModelScope.launch {
            val p = preferences.value
            firestoreRepo.upsertUserProfile(
                displayName = displayName,
                languageCode = p.language.code,
                cityId = p.cityId,
                stateCode = p.stateCode,
                calendarViewStyle = p.calendarViewStyle.name,
                reducedMotion = p.reducedMotion,
                quizScoreTotal = p.localQuizScore.toLong()
            )
        }

        _remindersState.value = UiState.Loading
        syncJobs += viewModelScope.launch {
            firestoreRepo.observeReminders(uid)
                .catch { err ->
                    val fsErr = unwrapFirestoreException(err)
                    if (fsErr == null && err is CancellationException) throw err
                    _remindersState.value = UiState.Error((fsErr ?: err).message ?: "Failed to load reminders")
                }
                .collect { list ->
                    _remindersState.value = UiState.Success(list)
                }
        }

        syncJobs += viewModelScope.launch {
            firestoreRepo.observeCustomEntries(uid, isAdmin)
                .catch { err ->
                    val fsErr = unwrapFirestoreException(err)
                    if (fsErr == null && err is CancellationException) throw err
                }
                .collect { _customEntries.value = it }
        }

        syncJobs += viewModelScope.launch {
            firestoreRepo.observeAppConfig(uid)
                .catch { err ->
                    val fsErr = unwrapFirestoreException(err)
                    if (fsErr == null && err is CancellationException) throw err
                }
                .collect { cfg ->
                    if (cfg != null) _appConfig.value = cfg
                }
        }

        syncJobs += viewModelScope.launch {
            firestoreRepo.observeFeedback(uid, isAdmin)
                .catch { err ->
                    val fsErr = unwrapFirestoreException(err)
                    if (fsErr == null && err is CancellationException) throw err
                }
                .collect { _feedbackList.value = it }
        }

        if (isAdmin) {
            syncJobs += viewModelScope.launch {
                firestoreRepo.observeAuditLogs(uid)
                    .catch { err ->
                        val fsErr = unwrapFirestoreException(err)
                        if (fsErr == null && err is CancellationException) throw err
                    }
                    .collect { _auditLogs.value = it }
            }
        }
    }

    fun detachAuthenticatedSync() {
        syncJobs.forEach { it.cancel() }
        syncJobs.clear()
        _activeUid.value = null
        _remindersState.value = UiState.Success(emptyList())
        _customEntries.value = emptyList()
        _feedbackList.value = emptyList()
        _auditLogs.value = emptyList()
    }

    private fun unwrapFirestoreException(err: Throwable): FirebaseFirestoreException? =
        generateSequence(err) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()

    // --- Date & Navigation Controls ---
    fun selectDate(year: Int, month: Int, day: Int) {
        _selectedDate.value = CalendarDateSelection(year, month, day)
        _viewingYear.value = year
        _viewingMonth.value = month
    }

    fun jumpToMonth(year: Int, month: Int) {
        val minY = _appConfig.value.minYear.toInt().coerceAtLeast(1950)
        val maxY = _appConfig.value.maxYear.toInt().coerceAtMost(2100)
        val clampedY = year.coerceIn(minY, maxY)
        val clampedM = month.coerceIn(1, 12)
        _viewingYear.value = clampedY
        _viewingMonth.value = clampedM
    }

    fun nextMonth() {
        val y = _viewingYear.value
        val m = _viewingMonth.value
        if (m == 12) jumpToMonth(y + 1, 1) else jumpToMonth(y, m + 1)
    }

    fun previousMonth() {
        val y = _viewingYear.value
        val m = _viewingMonth.value
        if (m == 1) jumpToMonth(y - 1, 12) else jumpToMonth(y, m - 1)
    }

    fun jumpToToday() {
        selectDate(todaySelection.year, todaySelection.month, todaySelection.day)
    }

    // --- Preferences Updates ---
    fun setLanguage(lang: AppLanguage, completeOnboarding: Boolean = false) {
        viewModelScope.launch {
            prefsRepo.setLanguage(lang, completeOnboarding)
        }
    }

    fun setCity(cityId: String) {
        viewModelScope.launch {
            prefsRepo.setCityId(cityId)
        }
    }

    fun setStateCode(code: String) {
        viewModelScope.launch {
            prefsRepo.setStateCode(code)
        }
    }

    fun setCalendarViewStyle(style: CalendarViewStyle) {
        viewModelScope.launch {
            prefsRepo.setCalendarViewStyle(style)
        }
    }

    fun setDarkTheme(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.setDarkTheme(enabled)
        }
    }

    fun setReducedMotion(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.setReducedMotion(enabled)
        }
    }

    fun setNotificationsEnabled(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.setNotificationsEnabled(enabled)
            if (enabled) LocalNotificationHelper.ensureChannel(appContext)
        }
    }

    fun recordQuizAnswerCorrect() {
        viewModelScope.launch {
            prefsRepo.incrementQuizScore(1)
        }
    }

    // --- Firestore Actions (Auth-Gated) ---
    fun addReminder(title: String, dateIso: String, timeText: String, category: String, note: String) {
        viewModelScope.launch {
            val res = firestoreRepo.addReminder(title, dateIso, timeText, category, note)
            res.onSuccess {
                LocalNotificationHelper.showReminderConfirmation(appContext, title, dateIso, timeText)
                _actionMessage.value = "Reminder saved & scheduled"
            }.onFailure { err ->
                _actionMessage.value = err.message ?: "Sign in with Google to save reminders"
            }
        }
    }

    fun toggleReminder(reminderId: String, active: Boolean) {
        viewModelScope.launch {
            firestoreRepo.toggleReminder(reminderId, active)
        }
    }

    fun deleteReminder(reminderId: String) {
        viewModelScope.launch {
            firestoreRepo.deleteReminder(reminderId)
        }
    }

    fun submitFeedback(category: String, message: String, rating: Int) {
        viewModelScope.launch {
            val res = firestoreRepo.submitFeedback(category, message, rating)
            res.onSuccess {
                _actionMessage.value = "Thank you! Feedback submitted."
            }.onFailure { err ->
                _actionMessage.value = err.message ?: "Unable to submit feedback"
            }
        }
    }

    fun adminAddEntry(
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
    ) {
        viewModelScope.launch {
            val res = firestoreRepo.adminCreateEntry(
                entryType, dateIso, titleEn, titleMr, titleHi, titleGu,
                summaryEn, summaryMr, summaryHi, summaryGu, sourceRef, published
            )
            res.onSuccess { _actionMessage.value = "Entry published to Kaalyogi catalog" }
                .onFailure { _actionMessage.value = it.message ?: "Admin permission required" }
        }
    }

    fun adminTogglePublish(entryId: String, published: Boolean) {
        viewModelScope.launch {
            val res = firestoreRepo.adminTogglePublishEntry(entryId, published)
            res.onSuccess { _actionMessage.value = if (published) "Entry published" else "Entry unpublished" }
                .onFailure { _actionMessage.value = it.message ?: "Update failed" }
        }
    }

    fun adminResolveFeedback(feedbackId: String, status: String) {
        viewModelScope.launch {
            val res = firestoreRepo.adminUpdateFeedbackStatus(feedbackId, status)
            res.onSuccess { _actionMessage.value = "Feedback updated to $status" }
                .onFailure { _actionMessage.value = it.message ?: "Update failed" }
        }
    }

    fun adminSaveConfig(config: AppConfigDoc) {
        viewModelScope.launch {
            val res = firestoreRepo.adminSaveAppConfig(
                adsEnabled = config.adsEnabled,
                homeBannerEnabled = config.homeBannerEnabled,
                calendarAdEnabled = config.calendarAdEnabled,
                panchangAdEnabled = config.panchangAdEnabled,
                articlesAdEnabled = config.articlesAdEnabled,
                adMode = config.adMode,
                admobBannerUnitId = config.admobBannerUnitId,
                sponsorTitle = config.sponsorTitle,
                sponsorSubtitle = config.sponsorSubtitle,
                sponsorCtaLabel = config.sponsorCtaLabel,
                sponsorTargetUrl = config.sponsorTargetUrl,
                minYear = config.minYear.toInt(),
                maxYear = config.maxYear.toInt(),
                appVersionLabel = config.appVersionLabel,
                bannerNotice = config.bannerNotice
            )
            res.onSuccess { _actionMessage.value = "Advertising & App Configuration saved" }
                .onFailure { _actionMessage.value = it.message ?: "Config save failed" }
        }
    }

    fun clearActionMessage() {
        _actionMessage.value = null
    }

    // --- Global Multi-Criteria Search ---
    fun searchGlobal(
        query: String,
        lang: AppLanguage,
        filterCategory: SearchResultCategory? = null,
        filterMonth: Int? = null,
        filterYear: Int? = null
    ): List<SearchResultItem> {
        val q = query.trim().lowercase(Locale.getDefault())
        if (q.isEmpty() && filterCategory == null && filterMonth == null) return emptyList()
        val results = mutableListOf<SearchResultItem>()

        fun matchesDate(iso: String?): Boolean {
            if (iso == null || iso.length < 10) return filterMonth == null && filterYear == null
            val y = iso.substring(0, 4).toIntOrNull()
            val m = iso.substring(5, 7).toIntOrNull()
            return (filterYear == null || y == filterYear) && (filterMonth == null || m == filterMonth)
        }

        if (filterCategory == null || filterCategory == SearchResultCategory.FESTIVAL) {
            VerifiedCalendarData.festivals.forEach { f ->
                val textPool = "${f.name.en} ${f.name.mr} ${f.name.hi} ${f.name.gu} ${f.dateIso} ${f.shortSummary.get(lang)}".lowercase()
                if ((q.isEmpty() || textPool.contains(q)) && matchesDate(f.dateIso)) {
                    results += SearchResultItem(f.id, SearchResultCategory.FESTIVAL, f.name.get(lang), "${f.dateIso} • ${f.shortSummary.get(lang)}", f.dateIso, "festivals")
                }
            }
        }

        if (filterCategory == null || filterCategory == SearchResultCategory.VRAT) {
            val yearToSearch = filterYear ?: _viewingYear.value
            val vrats = getVratsForYear(yearToSearch, selectedCity.value)
            vrats.forEach { v ->
                val textPool = "${v.name.en} ${v.name.mr} ${v.name.hi} ${v.name.gu} ${v.dateIso} ekadashi vrat एकादशी".lowercase()
                if ((q.isEmpty() || textPool.contains(q)) && matchesDate(v.dateIso)) {
                    results += SearchResultItem(v.id, SearchResultCategory.VRAT, v.name.get(lang), "${v.dateIso} • ${v.tithiStartEnd}", v.dateIso, "vrat")
                }
            }
        }

        if (filterCategory == null || filterCategory == SearchResultCategory.HOLIDAY) {
            VerifiedCalendarData.governmentHolidays.forEach { h ->
                val textPool = "${h.name.en} ${h.name.mr} ${h.name.hi} ${h.name.gu} ${h.dateIso} holiday सुट्टी".lowercase()
                if ((q.isEmpty() || textPool.contains(q)) && matchesDate(h.dateIso)) {
                    results += SearchResultItem(h.id, SearchResultCategory.HOLIDAY, h.name.get(lang), "${h.dateIso} • ${h.category.name}", h.dateIso, "holidays")
                }
            }
        }

        if (filterCategory == null || filterCategory == SearchResultCategory.DINVISHESH) {
            DinvisheshAndCultureData.dinvisheshEntries.forEach { d ->
                val m = d.monthDay.substring(0, 2).toIntOrNull()
                val textPool = "${d.title.en} ${d.title.mr} ${d.title.hi} ${d.title.gu} ${d.explanation.get(lang)} ${d.subject.get(lang)} ${d.monthDay}".lowercase()
                if ((q.isEmpty() || textPool.contains(q)) && (filterMonth == null || m == filterMonth)) {
                    results += SearchResultItem(d.id, SearchResultCategory.DINVISHESH, d.title.get(lang), "${d.monthDay} • ${d.subject.get(lang)}", null, "special")
                }
            }
        }

        if (filterCategory == null || filterCategory == SearchResultCategory.RASHI) {
            DinvisheshAndCultureData.rashis.forEach { r ->
                val textPool = "${r.name.en} ${r.name.mr} ${r.name.hi} ${r.name.gu} rashi राशी".lowercase()
                if (q.isEmpty() || textPool.contains(q)) {
                    results += SearchResultItem("rashi_${r.index}", SearchResultCategory.RASHI, "${r.symbol} ${r.name.get(lang)}", r.dailyGuidance.get(lang), null, "rashi")
                }
            }
        }

        if (filterCategory == null || filterCategory == SearchResultCategory.ECLIPSE) {
            VerifiedCalendarData.eclipses.forEach { e ->
                val textPool = "${e.title.en} ${e.title.mr} ${e.title.hi} ${e.title.gu} ${e.dateIso} eclipse ग्रहण".lowercase()
                if ((q.isEmpty() || textPool.contains(q)) && matchesDate(e.dateIso)) {
                    results += SearchResultItem(e.id, SearchResultCategory.ECLIPSE, e.title.get(lang), "${e.dateIso} • ${e.indiaVisibilityDetail.get(lang)}", e.dateIso, "eclipses")
                }
            }
        }

        if (filterCategory == null || filterCategory == SearchResultCategory.ARTICLE) {
            DinvisheshAndCultureData.heritageArticles.forEach { a ->
                val textPool = "${a.title.en} ${a.title.mr} ${a.title.hi} ${a.title.gu} ${a.subtitle.get(lang)}".lowercase()
                if ((q.isEmpty() || textPool.contains(q)) && (filterMonth == null || a.month == filterMonth)) {
                    results += SearchResultItem(a.id, SearchResultCategory.ARTICLE, a.title.get(lang), a.subtitle.get(lang), null, "articles")
                }
            }
        }

        if (filterCategory == null || filterCategory == SearchResultCategory.PANCHANG_TERM) {
            val terms = listOf(
                AppStrings.t("rahu_kaal", lang) to "Rahu Kaal • Daily inauspicious window",
                AppStrings.t("abhijit_muhurat", lang) to "Abhijit Muhurat • Midday auspicious window",
                AppStrings.t("brahma_muhurat", lang) to "Brahma Muhurat • Pre-dawn sacred period",
                AppStrings.t("choghadiya", lang) to "Choghadiya • 8 Day & 8 Night planetary slots",
                AppStrings.t("panchak", lang) to "Panchak • Moon transit across Dhanishta–Revati"
            )
            terms.forEachIndexed { idx, (title, sub) ->
                if (q.isNotEmpty() && ("$title $sub".lowercase().contains(q))) {
                    results += SearchResultItem("term_$idx", SearchResultCategory.PANCHANG_TERM, title, sub, null, "panchang")
                }
            }
        }

        return results.take(40)
    }

    override fun onCleared() {
        detachAuthenticatedSync()
        super.onCleared()
    }

    class Factory(private val context: Context) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            val appCtx = context.applicationContext
            return KaalyogiViewModel(
                appContext = appCtx,
                prefsRepo = PreferencesRepository(appCtx),
                firestoreRepo = KaalyogiFirestoreRepository(appCtx)
            ) as T
        }
    }
}
