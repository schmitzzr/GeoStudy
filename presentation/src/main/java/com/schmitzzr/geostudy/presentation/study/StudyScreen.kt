package com.schmitzzr.geostudy.presentation.study

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.schmitzzr.geostudy.domain.model.StudyTopic
import com.schmitzzr.geostudy.presentation.R
import com.schmitzzr.geostudy.presentation.common.CountryUi
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyDialog
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyScaffold
import com.schmitzzr.geostudy.presentation.study.components.CapitalFlashCard
import com.schmitzzr.geostudy.presentation.study.components.FlagFlashCard
import com.schmitzzr.geostudy.presentation.study.model.getText
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun StudyScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: StudyViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    StudyScreenInternal(
        state = state,
        onAction = { action ->
            when (action) {
                is StudyAction.OnExit -> onBack()
                else -> Unit
            }
            viewModel.onAction(action)
        },
        modifier = modifier
    )
}

@Composable
fun StudyScreenInternal(
    state: StudyState,
    onAction: (StudyAction) -> Unit,
    modifier: Modifier = Modifier
) {
    val topicText = state.topic.getText()

    if (state.isDialogOpen) {
        GeoStudyDialog(
            title = topicText.dialogTitle,
            subtitle = topicText.dialogSubtitle,
            onDismiss = { onAction(StudyAction.OnDismissResetDialog) },
            onConfirm = { onAction(StudyAction.OnConfirmResetDialog) }
        )
    }
    GeoStudyScaffold(
        title = topicText.screenTitle,
        onBackClick = { onAction(StudyAction.OnExit) },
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
                            text = topicText.allKnownText,
                            textAlign = TextAlign.Center,
                            style = MaterialTheme.typography.titleLarge
                        )
                    } else {
                        key(state.currentCountry?.code) {
                            when (state.topic) {
                                StudyTopic.Flags -> FlagFlashCard(
                                    name = state.currentCountry?.name ?: "",
                                    flagUrl = state.currentCountry?.flagImgUrl ?: "",
                                    isFlipped = state.isFlipped,
                                    onFlip = { onAction(StudyAction.OnClickCard) },
                                    modifier = Modifier
                                        .fillMaxSize()
                                )
                                StudyTopic.Capitals -> CapitalFlashCard(
                                    name = state.currentCountry?.name ?: "",
                                    capital = state.currentCountry?.capital ?: "",
                                    isFlipped = state.isFlipped,
                                    onFlip = { onAction(StudyAction.OnClickCard) },
                                    modifier = Modifier
                                        .fillMaxSize()
                                )
                            }

                        }
                    }
                }
                Spacer(
                    modifier = Modifier.height(40.dp)
                )
                Button(
                    onClick = { onAction(StudyAction.OnNext) },
                    modifier = Modifier.fillMaxWidth(0.8f),
                    enabled = !state.allKnown
                ) {
                    Text(text = "Next")
                }
                Row(
                    modifier = Modifier.fillMaxWidth(0.8f)
                ) {
                    OutlinedButton(
                        onClick = { onAction(StudyAction.OnMarkKnown) },
                        modifier = Modifier.weight(1f),
                        enabled = !state.allKnown
                    ) {
                        Text(text = "Mark as known")
                    }
                    OutlinedIconButton(
                        onClick = { onAction(StudyAction.OnUndo) },
                        enabled = state.canUndo
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(id = R.drawable.undo),
                            contentDescription = "Undo"
                        )
                    }
                }
                Spacer(modifier = Modifier.weight(1f))
                OutlinedButton(
                    onClick = { onAction(StudyAction.OnResetProgress) },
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
private fun StudyScreenPreview() {
    GeoStudyTheme() {
        StudyScreenInternal(
            state = StudyState(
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
private fun StudyScreenLoadingPreview() {
    GeoStudyTheme() {
        StudyScreenInternal(
            state = StudyState(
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