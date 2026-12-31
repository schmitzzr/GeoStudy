package com.schmitzzr.geostudy.presentation.common.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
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
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.schmitzzr.geostudy.presentation.R
import com.schmitzzr.geostudy.presentation.ui.ArrowDropUpIcon
import com.schmitzzr.geostudy.presentation.ui.ArrowDropdownIcon

@Composable
fun <T> DropdownListItem(
    title: String,
    subtitle: String,
    selected: T,
    options: List<T>,
    label: (T) -> String,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: (@Composable (T) -> Unit)? = null
) {
    var menuExpanded by remember { mutableStateOf(false) }

    ListItem(
        headlineContent = { Text(title) },
        supportingContent = { Text(subtitle) },
        trailingContent = {
            Box(
                modifier = Modifier
                    .width(dimensionResource(R.dimen.dropdown_width))
                    .border(1.dp, MaterialTheme.colorScheme.onBackground)
            ) {
                TextButton(
                    onClick = { menuExpanded = true },
                    contentPadding = PaddingValues(start = 12.dp, end = 4.dp)
                ) {
                    if (leadingIcon != null) {
                        leadingIcon(selected)
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                    Text(
                        text = label(selected),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = if (menuExpanded) ArrowDropUpIcon else ArrowDropdownIcon,
                        contentDescription = null
                    )
                }
                DropdownMenu(
                    expanded = menuExpanded,
                    onDismissRequest = { menuExpanded = false },
                    modifier = Modifier
                        .width(dimensionResource(R.dimen.dropdown_width))
                        .heightIn(max = 320.dp)
                ) {
                    options.forEach { option ->
                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = label(option),
                                    fontWeight = if (option == selected) FontWeight.Bold else null
                                )
                            },
                            onClick = {
                                onSelect(option)
                                menuExpanded = false
                            },
                            leadingIcon = if (leadingIcon != null) {
                                { leadingIcon(option) }
                            } else {
                                null
                            }
                        )
                    }
                }
            }
        },
        modifier = modifier.clickable { menuExpanded = true }
    )
}
