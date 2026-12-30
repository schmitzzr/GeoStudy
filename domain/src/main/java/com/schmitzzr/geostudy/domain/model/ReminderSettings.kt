package com.schmitzzr.geostudy.domain.model

import java.time.DayOfWeek
import java.time.LocalTime


data class ReminderSettings(
    val frequency: NotificationFrequency = NotificationFrequency.NONE,
    val time: LocalTime = LocalTime.of(18,0),
    val dayOfWeek: DayOfWeek = DayOfWeek.MONDAY, // WEEKLY
    val dayOfMonth: Int = 1 // MONTHLY
)

interface ReminderScheduler {
    fun schedule(settings: ReminderSettings)
    fun ensureScheduled(settings: ReminderSettings)
}