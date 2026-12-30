package com.schmitzzr.geostudy.data.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.schmitzzr.geostudy.domain.StudyPreferences
import com.schmitzzr.geostudy.domain.model.ColorScheme
import com.schmitzzr.geostudy.domain.model.NotificationFrequency
import com.schmitzzr.geostudy.domain.model.ReminderSettings
import com.schmitzzr.geostudy.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import java.time.DayOfWeek
import java.time.LocalTime

class DataStoreStudyPreferences(
    private val dataStore: DataStore<Preferences>
) : StudyPreferences {

    override val sovereignOnly: Flow<Boolean> = dataStore.data
        .map { prefs -> prefs[SovereignOnlyKey] ?: false }
        .distinctUntilChanged()

    override val theme: Flow<ThemeMode> = dataStore.data
        .map { prefs ->
            prefs[ThemeModeKey]?.let { name ->
                runCatching { ThemeMode.valueOf(name) }.getOrNull()
            } ?: ThemeMode.SYSTEM
        }
        .distinctUntilChanged()

    override val colorScheme: Flow<ColorScheme> = dataStore.data
        .map { prefs ->
            prefs[ColorSchemeKey]?.let { name ->
                runCatching { ColorScheme.valueOf(name) }.getOrNull()
            } ?: ColorScheme.COASTAL
        }
        .distinctUntilChanged()

    override val reminderSettings: Flow<ReminderSettings> = dataStore.data
        .map { prefs ->
            val defaults = ReminderSettings()
            ReminderSettings(
                frequency = prefs[ReminderFrequencyKey]?.let { name ->
                    runCatching { NotificationFrequency.valueOf(name) }.getOrNull()
                } ?: defaults.frequency,
                time = prefs[ReminderMinuteKey]?.let { LocalTime.of(it / 60, it % 60) }
                    ?: defaults.time,
                dayOfWeek = prefs[ReminderDayOfWeekKey]?.let { DayOfWeek.of(it) }
                    ?: defaults.dayOfWeek,
                dayOfMonth = prefs[ReminderDayOfMonthKey] ?: defaults.dayOfMonth
            )
        }
        .distinctUntilChanged()

    override suspend fun setSovereignOnly(enabled: Boolean) {
        dataStore.edit { prefs ->
            prefs[SovereignOnlyKey] = enabled
        }
    }

    override suspend fun setTheme(theme: ThemeMode) {
        dataStore.edit { prefs ->
            prefs[ThemeModeKey] = theme.name
        }
    }

    override suspend fun setColorScheme(colorScheme: ColorScheme) {
        dataStore.edit { prefs ->
            prefs[ColorSchemeKey] = colorScheme.name
        }
    }

    override suspend fun setReminderSettings(settings: ReminderSettings) {
        dataStore.edit { prefs ->
            prefs[ReminderFrequencyKey] = settings.frequency.name
            prefs[ReminderMinuteKey] = settings.time.hour * 60 + settings.time.minute
            prefs[ReminderDayOfWeekKey] = settings.dayOfWeek.value
            prefs[ReminderDayOfMonthKey] = settings.dayOfMonth
        }
    }

    private companion object {
        val SovereignOnlyKey = booleanPreferencesKey("sovereign_only")
        val ThemeModeKey = stringPreferencesKey("theme_mode")
        val ColorSchemeKey = stringPreferencesKey("color_scheme")

        val ReminderFrequencyKey = stringPreferencesKey("reminder_frequency")
        val ReminderMinuteKey = intPreferencesKey("reminder_minute_of_day")
        val ReminderDayOfWeekKey = intPreferencesKey("reminder_day_of_week")
        val ReminderDayOfMonthKey = intPreferencesKey("reminder_day_of_month")
    }
}