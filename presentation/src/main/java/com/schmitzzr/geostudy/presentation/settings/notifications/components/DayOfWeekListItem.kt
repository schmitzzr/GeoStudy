package com.schmitzzr.geostudy.presentation.settings.notifications.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.schmitzzr.geostudy.presentation.common.components.DropdownListItem
import java.time.DayOfWeek
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun DayOfWeekListItem(
    dayOfWeek: DayOfWeek,
    onSetDayOfWeek: (DayOfWeek) -> Unit,
    modifier: Modifier = Modifier
) {
    DropdownListItem(
        title = "Day of week",
        subtitle = "Which day to send your reminder",
        selected = dayOfWeek,
        options = DayOfWeek.entries,
        label = { it.getDisplayName(TextStyle.FULL, Locale.getDefault()) },
        onSelect = onSetDayOfWeek,
        modifier = modifier
    )
}