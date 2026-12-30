package com.schmitzzr.geostudy.presentation.settings.notifications.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.schmitzzr.geostudy.domain.model.NotificationFrequency
import com.schmitzzr.geostudy.domain.model.ThemeMode
import com.schmitzzr.geostudy.presentation.R
import com.schmitzzr.geostudy.presentation.common.components.DropdownListItem

@Composable
fun NotificationFrequencyListItem(
    frequency: NotificationFrequency,
    onSetFrequency: (NotificationFrequency) -> Unit,
    modifier: Modifier = Modifier
) {
    DropdownListItem(
        title = "Frequency",
        subtitle = "How often to send study reminders",
        selected = frequency,
        options = NotificationFrequency.entries,
        label = { it.label() },
        onSelect = onSetFrequency,
        modifier = modifier
    )
}

private fun NotificationFrequency.label(): String = when(this) {
    NotificationFrequency.NONE -> "None"
    NotificationFrequency.DAILY -> "Every day"
    NotificationFrequency.WEEKDAYS -> "Weekdays"
    NotificationFrequency.WEEKENDS -> "Weekends"
    NotificationFrequency.WEEKLY -> "Once a week"
    NotificationFrequency.MONTHLY -> "Once a month"
}