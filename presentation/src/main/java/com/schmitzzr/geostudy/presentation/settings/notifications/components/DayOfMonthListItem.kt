package com.schmitzzr.geostudy.presentation.settings.notifications.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.schmitzzr.geostudy.presentation.common.components.DropdownListItem

@Composable
fun DayOfMonthListItem(
    dayOfMonth: Int,
    onSetDayOfMonth: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    DropdownListItem(
        title = "Day of month",
        subtitle = if (dayOfMonth > 28) {
            "Shorter months use their last day"
        } else "Which date to send your reminder",
        selected = dayOfMonth,
        options = (1..31).toList(),
        label = { it.toString() },
        onSelect = { onSetDayOfMonth(it) },
        modifier = modifier
    )
}