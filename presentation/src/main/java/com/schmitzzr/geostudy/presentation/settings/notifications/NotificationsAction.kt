package com.schmitzzr.geostudy.presentation.settings.notifications

import com.schmitzzr.geostudy.domain.model.NotificationFrequency
import java.time.DayOfWeek
import java.time.LocalTime

sealed interface NotificationsAction {
    data object OnBack : NotificationsAction
    data class OnSetFrequency(val frequency: NotificationFrequency) : NotificationsAction
    data class OnSetDayOfWeek(val day: DayOfWeek) : NotificationsAction
    data class OnSetDayOfMonth(val day: Int) : NotificationsAction

    data class OnSetTime(val time: LocalTime) : NotificationsAction
    data object OnOpenTimePicker : NotificationsAction
    data object OnDismissTimePicker : NotificationsAction

    data class OnPermissionChecked(val granted: Boolean) : NotificationsAction
    data object OnOpenSystemSettings : NotificationsAction
}