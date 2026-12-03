package com.schmitzzr.geostudy.presentation.flag_study

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.schmitzzr.geostudy.presentation.common.CountryUi
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyScaffold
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
    GeoStudyScaffold(
        title = "Flag Study",
        onBackClick = { onAction(FlagStudyAction.OnExit) },
        modifier = modifier
    ) {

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
                isFlipped = true
            ),
            onAction = {}
        )
    }
}