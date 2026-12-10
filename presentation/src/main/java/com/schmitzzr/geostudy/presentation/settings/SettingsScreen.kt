package com.schmitzzr.geostudy.presentation.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ListItem
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.schmitzzr.geostudy.presentation.R
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyButton
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyDialog
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyScaffold
import com.schmitzzr.geostudy.presentation.flag_study.FlagStudyAction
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