package com.schmitzzr.geostudy.presentation.settings

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.schmitzzr.geostudy.domain.model.ThemeMode
import com.schmitzzr.geostudy.presentation.R
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyButton
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyDialog
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyScaffold
import com.schmitzzr.geostudy.presentation.settings.components.ColorSchemeListItem
import com.schmitzzr.geostudy.presentation.settings.components.ThemeListItem
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SettingsViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    SettingsScreenInternal(
        state = state,
        onAction = { action ->
            when (action) {
                SettingsAction.OnBack -> onBack()
                else -> viewModel.onAction(action)
            }
        },
        modifier = modifier
    )
}

@Composable
fun SettingsScreenInternal(
    state: SettingsState,
    onAction: (SettingsAction) -> Unit,
    modifier: Modifier = Modifier
) {
    if (state.isDialogOpen) {
        GeoStudyDialog(
            title = stringResource(R.string.reset_all_progress),
            subtitle = stringResource(R.string.reset_all_progress_subtitle),
            onDismiss = { onAction(SettingsAction.OnDismissClearDialog) },
            onConfirm = { onAction(SettingsAction.OnConfirmClearDialog) }
        )
    }

    GeoStudyScaffold(
        title = "Settings",
        onBackClick = { onAction(SettingsAction.OnBack) },
    ) { paddingValues ->
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.Top),
            modifier = modifier.padding(paddingValues)
        ) {
            ListItem(
                headlineContent = { Text("Sovereign nations only") },
                supportingContent = { Text("Only show countries in sovereign states (no territories)") },
                trailingContent = {
                    Switch(
                        checked = state.sovereignOnly,
                        onCheckedChange = { onAction(SettingsAction.OnSetSovereignOnly(it)) }
                    )
                },
                modifier = Modifier
                    .clickable {
                        onAction(SettingsAction.OnSetSovereignOnly(!state.sovereignOnly))
                    }
            )
            ThemeListItem(
                themeMode = state.themeMode,
                onSetTheme = { onAction(SettingsAction.OnSetTheme(it)) }
            )
            ColorSchemeListItem(
                colorScheme = state.colorScheme,
                onSetColorScheme = { onAction(SettingsAction.OnSetColorScheme(it)) }
            )
            GeoStudyButton(
                text = "Clear all known flags",
                onClick = { onAction(SettingsAction.OnClearKnownFlags) }
            )
        }
    }
}



@Preview
@Composable
private fun SettingsScreenPreview() {
    GeoStudyTheme() {
        SettingsScreenInternal(
            state = SettingsState(),
            onAction = {}
        )
    }
}