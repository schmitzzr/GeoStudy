package com.schmitzzr.geostudy.presentation.settings

import com.schmitzzr.geostudy.domain.model.ColorScheme
import com.schmitzzr.geostudy.domain.model.ThemeMode

sealed interface SettingsAction {
    data object OnBack: SettingsAction
    data object OnClearProgress: SettingsAction
    data object OnConfirmClearDialog : SettingsAction
    data object OnDismissClearDialog : SettingsAction
    data class OnSetSovereignOnly(val enabled: Boolean): SettingsAction
    data class OnSetTheme(val theme: ThemeMode): SettingsAction
    data class OnSetColorScheme(val colorScheme: ColorScheme): SettingsAction
    data object OnOpenNotifications: SettingsAction
}