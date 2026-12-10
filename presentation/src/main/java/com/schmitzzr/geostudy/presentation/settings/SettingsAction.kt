package com.schmitzzr.geostudy.presentation.settings

sealed interface SettingsAction {
    data object OnBack: SettingsAction
    data object OnClearKnownFlags: SettingsAction
    data object OnConfirmClearDialog : SettingsAction
    data object OnDismissClearDialog : SettingsAction
    data class OnSetSovereignOnly(val enabled: Boolean): SettingsAction
}