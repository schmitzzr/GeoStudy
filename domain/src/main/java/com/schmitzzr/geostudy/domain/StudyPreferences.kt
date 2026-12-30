package com.schmitzzr.geostudy.domain

import com.schmitzzr.geostudy.domain.model.ColorScheme
import com.schmitzzr.geostudy.domain.model.ReminderSettings
import com.schmitzzr.geostudy.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow

interface StudyPreferences {
    val sovereignOnly: Flow<Boolean>
    suspend fun setSovereignOnly(enabled: Boolean)
    val theme: Flow<ThemeMode>
    suspend fun setTheme(theme: ThemeMode)
    val colorScheme: Flow<ColorScheme>
    suspend fun setColorScheme(colorScheme: ColorScheme)
    val reminderSettings: Flow<ReminderSettings>
    suspend fun setReminderSettings(settings: ReminderSettings)
}