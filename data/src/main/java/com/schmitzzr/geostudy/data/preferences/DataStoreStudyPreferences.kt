package com.schmitzzr.geostudy.data.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.schmitzzr.geostudy.domain.StudyPreferences
import com.schmitzzr.geostudy.domain.model.ColorScheme
import com.schmitzzr.geostudy.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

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

    private companion object {
        val SovereignOnlyKey = booleanPreferencesKey("sovereign_only")
        val ThemeModeKey = stringPreferencesKey("theme_mode")
        val ColorSchemeKey = stringPreferencesKey("color_scheme")
    }
}