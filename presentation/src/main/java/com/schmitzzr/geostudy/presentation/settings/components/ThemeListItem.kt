package com.schmitzzr.geostudy.presentation.settings.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.schmitzzr.geostudy.domain.model.ThemeMode
import com.schmitzzr.geostudy.presentation.common.components.DropdownListItem

@Composable
fun ThemeListItem(
    themeMode: ThemeMode,
    onSetTheme: (ThemeMode) -> Unit,
    modifier: Modifier = Modifier
) {
    DropdownListItem(
        title = "Set theme",
        subtitle = "Set light/dark mode, or use system default of the app",
        selected = themeMode,
        options = ThemeMode.entries,
        label = { it.label() },
        onSelect = onSetTheme,
        modifier = modifier
    )
}

private fun ThemeMode.label(): String = when(this) {
    ThemeMode.SYSTEM -> "System"
    ThemeMode.LIGHT -> "Light"
    ThemeMode.DARK -> "Dark"
}