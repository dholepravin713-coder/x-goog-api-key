package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppLanguage
import com.example.model.CalendarViewStyle
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.kaalyogiDataStore: DataStore<Preferences> by preferencesDataStore(name = "kaalyogi_prefs")

data class LocalUserPreferences(
    val language: AppLanguage = AppLanguage.MARATHI,
    val hasCompletedOnboarding: Boolean = true,
    val cityId: String = "pune",
    val stateCode: String = "MH",
    val calendarViewStyle: CalendarViewStyle = CalendarViewStyle.TRADITIONAL,
    val darkTheme: Boolean = false,
    val reducedMotion: Boolean = false,
    val notificationsEnabled: Boolean = false,
    val localQuizScore: Int = 0
)

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val LANGUAGE = stringPreferencesKey("language_code")
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
        val CITY_ID = stringPreferencesKey("city_id")
        val STATE_CODE = stringPreferencesKey("state_code")
        val CALENDAR_STYLE = stringPreferencesKey("calendar_style")
        val DARK_THEME = booleanPreferencesKey("dark_theme")
        val REDUCED_MOTION = booleanPreferencesKey("reduced_motion")
        val NOTIFICATIONS = booleanPreferencesKey("notifications_enabled")
        val QUIZ_SCORE = intPreferencesKey("local_quiz_score")
    }

    val preferencesFlow: Flow<LocalUserPreferences> = context.kaalyogiDataStore.data.map { prefs ->
        LocalUserPreferences(
            language = AppLanguage.fromCode(prefs[Keys.LANGUAGE]),
            hasCompletedOnboarding = prefs[Keys.ONBOARDING_DONE] ?: true,
            cityId = prefs[Keys.CITY_ID] ?: "pune",
            stateCode = prefs[Keys.STATE_CODE] ?: "MH",
            calendarViewStyle = CalendarViewStyle.fromName(prefs[Keys.CALENDAR_STYLE]),
            darkTheme = prefs[Keys.DARK_THEME] ?: false,
            reducedMotion = prefs[Keys.REDUCED_MOTION] ?: false,
            notificationsEnabled = prefs[Keys.NOTIFICATIONS] ?: false,
            localQuizScore = prefs[Keys.QUIZ_SCORE] ?: 0
        )
    }

    suspend fun setLanguage(lang: AppLanguage, markOnboardingDone: Boolean = false) {
        context.kaalyogiDataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = lang.code
            if (markOnboardingDone) prefs[Keys.ONBOARDING_DONE] = true
        }
    }

    suspend fun setCityId(cityId: String) {
        context.kaalyogiDataStore.edit { it[Keys.CITY_ID] = cityId }
    }

    suspend fun setStateCode(stateCode: String) {
        context.kaalyogiDataStore.edit { it[Keys.STATE_CODE] = stateCode }
    }

    suspend fun setCalendarViewStyle(style: CalendarViewStyle) {
        context.kaalyogiDataStore.edit { it[Keys.CALENDAR_STYLE] = style.name }
    }

    suspend fun setDarkTheme(enabled: Boolean) {
        context.kaalyogiDataStore.edit { it[Keys.DARK_THEME] = enabled }
    }

    suspend fun setReducedMotion(enabled: Boolean) {
        context.kaalyogiDataStore.edit { it[Keys.REDUCED_MOTION] = enabled }
    }

    suspend fun setNotificationsEnabled(enabled: Boolean) {
        context.kaalyogiDataStore.edit { it[Keys.NOTIFICATIONS] = enabled }
    }

    suspend fun incrementQuizScore(delta: Int) {
        context.kaalyogiDataStore.edit { prefs ->
            prefs[Keys.QUIZ_SCORE] = (prefs[Keys.QUIZ_SCORE] ?: 0) + delta
        }
    }
}
