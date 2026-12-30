package com.schmitzzr.geostudy.presentation.settings.notifications

import com.schmitzzr.geostudy.domain.model.NotificationFrequency
import java.time.DayOfWeek
import java.time.LocalTime

data class NotificationsState(
    val isLoading: Boolean = true,
    val notificationFrequency: NotificationFrequency = NotificationFrequency.NONE,
    val notificationTime: LocalTime = LocalTime.of(18,0),
    val notificationDayOfWeek: DayOfWeek = DayOfWeek.MONDAY, // WEEKLY
    val notificationDayOfMonth: Int = 1,
    val isTimePickerOpen: Boolean = false,
    val areNotificationsAllowed: Boolean = false
) {
    val isEnabled: Boolean
        get() = notificationFrequency != NotificationFrequency.NONE

    val showDayOfWeek: Boolean
        get() = notificationFrequency == NotificationFrequency.WEEKLY

    val showDayOfMonth: Boolean
        get() = notificationFrequency == NotificationFrequency.MONTHLY

    val showPermissionWarning: Boolean
        get() = !areNotificationsAllowed && isEnabled
}
