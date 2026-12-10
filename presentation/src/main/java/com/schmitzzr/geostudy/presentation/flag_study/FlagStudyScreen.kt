package com.schmitzzr.geostudy.presentation.flag_study

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.schmitzzr.geostudy.presentation.R
import com.schmitzzr.geostudy.presentation.common.CountryUi
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyDialog
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyScaffold
import com.schmitzzr.geostudy.presentation.flag_study.components.FlagFlashCard
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun FlagStudyScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: FlagStudyViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    FlagStudyScreenInternal(
        state = state,
        onAction = { action ->
            when (action) {
                is FlagStudyAction.OnExit -> onBack()
                else -> Unit
            }
            viewModel.onAction(action)
        },
        modifier = modifier
    )
}

@Composable
fun FlagStudyScreenInternal(
    state: FlagStudyState,
    onAction: (FlagStudyAction) -> Unit,
    modifier: Modifier = Modifier
) {
    if (state.isDialogOpen) {
        GeoStudyDialog(
            title = stringResource(R.string.reset_all_progress),
            subtitle = stringResource(R.string.reset_region_progress_subtitle),
            onDismiss = { onAction(FlagStudyAction.OnDismissResetDialog) },
            onConfirm = { onAction(FlagStudyAction.OnConfirmResetDialog) }
        )
    }
    GeoStudyScaffold(
        title = "Study Flags",
        onBackClick = { onAction(FlagStudyAction.OnExit) },
    ) { paddingValues ->
        if (state.isLoading) {
            Box(
                modifier = modifier
                    .padding(paddingValues)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top,
                modifier = modifier
                    .padding(paddingValues)
                    .fillMaxSize()
                    .padding(20.dp)
            ) {
                Text(
                    text = "Regions selected:\n${state.selectionLabel}",
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth(),
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Known: ${state.knownCount} / ${state.totalCount}"
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    contentAlignment = Alignment.Center
                ) {
                    if (state.allKnown) {
                        Text(
                            text = "All flags known!",
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.titleLarge
                        )
                    } else {
                        key(state.currentCountry?.code) {
                            FlagFlashCard(
                                name = state.currentCountry?.name ?: "",
                                flagUrl = state.currentCountry?.flagImgUrl ?: "",
                                isFlipped = state.isFlipped,
                                onFlip = { onAction(FlagStudyAction.OnClickCard) },
                                modifier = Modifier
                                    .fillMaxSize()
                            )
                        }
                    }
                }
                Spacer(
                    modifier = Modifier.height(40.dp)
                )
                Button(
                    onClick = { onAction(FlagStudyAction.OnNext) },
                    modifier = Modifier.fillMaxWidth(0.8f),
                    enabled = !state.allKnown
                ) {
                    Text(text = "Next")
                }
                OutlinedButton(
                    onClick = { onAction(FlagStudyAction.OnMarkKnown) },
                    modifier = Modifier.fillMaxWidth(0.8f),
                    enabled = !state.allKnown
                ) {
                    Text(text = "Mark as known")
                }
                Spacer(modifier = Modifier.weight(1f))
                OutlinedButton(
                    onClick = { onAction(FlagStudyAction.OnResetProgress) },
                    modifier = Modifier.fillMaxWidth(0.8f)
                ) {
                    Text(text = "Reset progress")
                }
            }
        }
    }
}

@Preview
@Composable
private fun FlagStudyScreenPreview() {
    GeoStudyTheme() {
        FlagStudyScreenInternal(
            state = FlagStudyState(
                isLoading = false,
                currentCountry = CountryUi(
                    code = "USA",
                    name = "United States of America",
                    flagImgUrl = ""
                ),
                isFlipped = true,
                selectionLabel = "Africa, Asia"
            ),
            onAction = {}
        )
    }
}

@Preview
@Composable
private fun FlagStudyScreenLoadingPreview() {
    GeoStudyTheme() {
        FlagStudyScreenInternal(
            state = FlagStudyState(
                isLoading = true,
                currentCountry = CountryUi(
                    code = "USA",
                    name = "United States of America",
                    flagImgUrl = ""
                ),
                isFlipped = true
            ),
            onAction = {}
        )
    }
}