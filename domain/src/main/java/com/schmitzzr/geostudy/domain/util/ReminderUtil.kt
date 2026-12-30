package com.schmitzzr.geostudy.domain.util

import com.schmitzzr.geostudy.domain.model.NotificationFrequency
import com.schmitzzr.geostudy.domain.model.ReminderSettings
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.YearMonth
import java.time.ZonedDateTime

private val weekendDays = setOf(DayOfWeek.SATURDAY, DayOfWeek.SUNDAY)
private val allDays = DayOfWeek.entries.toSet()
private val weekDays = allDays - weekendDays

fun nextReminder(settings: ReminderSettings, now: ZonedDateTime) : ZonedDateTime? {
    val today = now.toLocalDate()

    fun at(date: LocalDate) = date.atTime(settings.time).atZone(now.zone)
    fun inMonth(m: YearMonth) = at(m.atDay(minOf(settings.dayOfMonth, m.lengthOfMonth())))

    fun nextOn(days: Set<DayOfWeek>): ZonedDateTime =
        (0L..7L)
            .map { today.plusDays(it) }
            .filter { it.dayOfWeek in days }
            .map { at(it) }
            .first { it > now }

    return when (settings.frequency) {
        NotificationFrequency.NONE -> null
        NotificationFrequency.DAILY -> nextOn(allDays)
        NotificationFrequency.WEEKDAYS -> nextOn(weekDays)
        NotificationFrequency.WEEKENDS -> nextOn(weekendDays)
        NotificationFrequency.WEEKLY -> nextOn(setOf(settings.dayOfWeek))
        NotificationFrequency.MONTHLY -> {
            val month = YearMonth.from(today)
            inMonth(month).takeIf { it > now } ?: inMonth(month.plusMonths(1))
        }
    }
}