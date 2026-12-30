package com.schmitzzr.geostudy.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schmitzzr.geostudy.domain.CountryRepository
import com.schmitzzr.geostudy.domain.StudyPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val studyPreferences: StudyPreferences,
    private val repository: CountryRepository
) : ViewModel() {

    private val ui = MutableStateFlow(SettingsState())

    val state: StateFlow<SettingsState> = combine(
        studyPreferences.sovereignOnly,
        studyPreferences.theme,
        studyPreferences.colorScheme,
        ui
    ) { sovereignOnly, theme, colorScheme, uiState ->
        uiState.copy(
            sovereignOnly = sovereignOnly,
            themeMode = theme,
            colorScheme = colorScheme,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = SettingsState(),
    )

    fun onAction(action: SettingsAction) {
        when (action) {
            is SettingsAction.OnSetSovereignOnly -> {
                viewModelScope.launch {
                    studyPreferences.setSovereignOnly(action.enabled)
                }
            }
            is SettingsAction.OnSetTheme -> {
                viewModelScope.launch {
                    studyPreferences.setTheme(action.theme)
                }
            }
            is SettingsAction.OnSetColorScheme -> {
                viewModelScope.launch {
                    studyPreferences.setColorScheme(action.colorScheme)
                }
            }
            is SettingsAction.OnClearProgress -> {
                ui.value = ui.value.copy(isDialogOpen = true)
            }
            is SettingsAction.OnConfirmClearDialog -> {
                viewModelScope.launch {
                    repository.clearAllKnown()
                }
                ui.value = ui.value.copy(isDialogOpen = false)
            }
            is SettingsAction.OnDismissClearDialog -> {
                ui.value = ui.value.copy(isDialogOpen = false)
            }
            else -> Unit
        }
    }

}