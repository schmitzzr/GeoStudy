package com.schmitzzr.geostudy.data.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import com.schmitzzr.geostudy.domain.StudyPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

class DataStoreStudyPreferences(
    private val dataStore: DataStore<Preferences>
) : StudyPreferences {

    override val sovereignOnly: Flow<Boolean> = dataStore.data
        .map { prefs -> prefs[SovereignOnlyKey] ?: false }
        .distinctUntilChanged()

    override suspend fun setSovereignOnly(enabled: Boolean) {
        dataStore.edit { prefs ->
            prefs[SovereignOnlyKey] = enabled
        }
    }

    private companion object {
        val SovereignOnlyKey = booleanPreferencesKey("sovereign_only")
    }
}