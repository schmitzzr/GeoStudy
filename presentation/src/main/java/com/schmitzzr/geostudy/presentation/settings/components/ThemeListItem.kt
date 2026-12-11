package com.schmitzzr.geostudy.presentation.settings.components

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
import com.schmitzzr.geostudy.domain.model.ThemeMode
import com.schmitzzr.geostudy.presentation.R

@Composable
fun ThemeListItem(
    themeMode: ThemeMode,
    onSetTheme: (ThemeMode) -> Unit,
    modifier: Modifier = Modifier
) {
    var menuExpanded by remember { mutableStateOf(false) }

    ListItem(
        headlineContent = { Text("Set theme") },
        supportingContent = { Text("Set light/dark mode, or use system default of the app") },
        trailingContent = {
            Box(
                modifier = Modifier
                    .width(100.dp)
                    .border(1.dp, MaterialTheme.colorScheme.onBackground)
            ) {
                TextButton(onClick = { menuExpanded = true }) {
                    Text(
                        text = themeMode.label(),
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.arrow_dropdown),
                        contentDescription = null
                    )
                }
            }
            DropdownMenu(
                expanded = menuExpanded,
                onDismissRequest = { menuExpanded = false },
                modifier = Modifier.width(100.dp)
            ) {
                ThemeMode.entries.forEach { theme ->
                    DropdownMenuItem(
                        text = { Text(theme.label()) },
                        onClick = {
                            onSetTheme(theme)
                            menuExpanded = false
                        }
                    )
                }
            }
        },
        modifier = modifier.clickable { menuExpanded = true }
    )
}

private fun ThemeMode.label(): String = when(this) {
    ThemeMode.SYSTEM -> "System"
    ThemeMode.LIGHT -> "Light"
    ThemeMode.DARK -> "Dark"
}