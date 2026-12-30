package com.schmitzzr.geostudy.presentation.settings

import com.schmitzzr.geostudy.domain.model.ColorScheme
import com.schmitzzr.geostudy.domain.model.ThemeMode

data class SettingsState(
    val isLoading: Boolean = true,
    val sovereignOnly: Boolean = false,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val colorScheme: ColorScheme = ColorScheme.COASTAL,
    val isDialogOpen: Boolean = false
)