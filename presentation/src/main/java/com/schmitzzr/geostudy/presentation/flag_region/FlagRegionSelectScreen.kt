package com.schmitzzr.geostudy.presentation.flag_region

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyScaffold
import com.schmitzzr.geostudy.presentation.flag_region.components.RegionChoiceRow
import com.schmitzzr.geostudy.presentation.flag_region.model.RegionChoice
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme
import org.koin.androidx.compose.koinViewModel

@Composable
fun FlagRegionSelectScreen(
    onBack: () -> Unit,
    onStart: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: FlagRegionSelectViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    FlagRegionSelectScreenInternal(
        state = state,
        onAction = { action ->
            when (action) {
                FlagRegionSelectAction.OnBack -> onBack()
                is FlagRegionSelectAction.OnStart -> onStart(action.regions)
                else -> Unit
            }
            viewModel.onAction(action)
        },
        modifier = modifier
    )
}

@Composable
private fun FlagRegionSelectScreenInternal(
    state: FlagRegionSelectState,
    onAction: (FlagRegionSelectAction) -> Unit,
    modifier: Modifier = Modifier
) {

    GeoStudyScaffold(
        title = "Select regions to study",
        onBackClick = { onAction(FlagRegionSelectAction.OnBack) },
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
                verticalArrangement = Arrangement.Center,
                modifier = modifier
                    .padding(paddingValues)
                    .fillMaxSize()
            ) {
                OutlinedButton(
                    onClick = { onAction(FlagRegionSelectAction.OnSelectAll) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 40.dp, vertical = 20.dp)
                ) {
                    Text(
                        text = if (state.regions.all {it.checked}) "Clear" else "Select all"
                    )
                }
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 40.dp)
                ) {
                    items(
                        items = state.regions,
                        key = { it.name }
                    ) { choice ->
                        RegionChoiceRow(
                            choice = choice,
                            onToggle = { onAction(FlagRegionSelectAction.OnToggleRegion(choice.name)) }
                        )
                    }
                }
                Button(
                    onClick = {
                        val regions = state.regions
                            .filter { it.checked }
                            .map { it.name }
                            .sorted()
                            .joinToString("|")
                        onAction(FlagRegionSelectAction.OnStart(regions))
                    },
                    enabled = state.regions.any { it.checked },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    Text(text = "Start")
                }
            }
        }
    }
}

@Preview
@Composable
private fun FlagRegionSelectScreenPreview() {
     GeoStudyTheme {
        FlagRegionSelectScreenInternal(
            state = FlagRegionSelectState(
                isLoading = false,
                regions = listOf(
                    RegionChoice("Africa", countryCount = 54, knownCount = 10, checked = true),
                    RegionChoice("Europe", countryCount = 44, knownCount = 44, checked = true),
                    RegionChoice("Asia", countryCount = 48, knownCount = 2, checked = false)
                )
            ),
            onAction = {}
        )
    }
}