package com.schmitzzr.geostudy.presentation.settings.notifications

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schmitzzr.geostudy.domain.StudyPreferences
import com.schmitzzr.geostudy.domain.model.ReminderScheduler
import com.schmitzzr.geostudy.domain.model.ReminderSettings
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

class NotificationsViewModel(
    private val studyPreferences: StudyPreferences,
    private val reminderScheduler: ReminderScheduler
) : ViewModel() {

    private val mutex = Mutex()

    private val ui = MutableStateFlow(NotificationsState())

    val state: StateFlow<NotificationsState> = combine(
        studyPreferences.reminderSettings,
        ui
    ) { settings, uiState ->
        uiState.copy(
            isLoading = false,
            notificationFrequency = settings.frequency,
            notificationTime = settings.time,
            notificationDayOfWeek = settings.dayOfWeek,
            notificationDayOfMonth = settings.dayOfMonth
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = NotificationsState()
    )

    fun onAction(action: NotificationsAction) {
        when (action) {
            is NotificationsAction.OnSetFrequency ->
                updateSettings { it.copy(frequency = action.frequency) }

            is NotificationsAction.OnSetDayOfWeek ->
                updateSettings { it.copy(dayOfWeek = action.day) }

            is NotificationsAction.OnSetDayOfMonth ->
                updateSettings { it.copy(dayOfMonth = action.day.coerceIn(1, 31)) }

            is NotificationsAction.OnSetTime -> {
                ui.update { it.copy(isTimePickerOpen = false) }
                updateSettings { it.copy(time = action.time) }
            }

            NotificationsAction.OnOpenTimePicker ->
                ui.update { it.copy(isTimePickerOpen = true) }

            NotificationsAction.OnDismissTimePicker ->
                ui.update { it.copy(isTimePickerOpen = false) }

            is NotificationsAction.OnPermissionChecked ->
                ui.update { it.copy(areNotificationsAllowed = action.granted) }

            else -> Unit
        }
    }

    private fun updateSettings(change: (ReminderSettings) -> ReminderSettings) {
        viewModelScope.launch {
            withContext(NonCancellable) {
                mutex.withLock {
                    val current = studyPreferences.reminderSettings.first()
                    val updated = change(current)
                    if (updated != current) {
                        studyPreferences.setReminderSettings(updated)
                        reminderScheduler.schedule(updated)
                    }
                }
            }
        }
    }
}