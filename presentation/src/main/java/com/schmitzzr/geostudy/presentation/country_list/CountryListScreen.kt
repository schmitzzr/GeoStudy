package com.schmitzzr.geostudy.presentation.country_list

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.schmitzzr.geostudy.presentation.R
import com.schmitzzr.geostudy.presentation.common.CountryUi
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyScaffold
import com.schmitzzr.geostudy.presentation.country_list.components.CountryListItem
import com.schmitzzr.geostudy.presentation.country_list.components.CountrySectionStickyHeader
import com.schmitzzr.geostudy.presentation.country_list.components.CountrySortGroupSheet
import com.schmitzzr.geostudy.presentation.country_list.model.CountrySection
import com.schmitzzr.geostudy.presentation.country_list.model.comparator
import com.schmitzzr.geostudy.presentation.country_list.model.groupKey
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

@Composable
fun CountryListScreen(
    onCountryClick: (String) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CountryListViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    CountryListScreenInternal(
        state = state,
        onAction = { action ->
            when (action) {
                is CountryListAction.OnBackClick -> onBackClick()
                is CountryListAction.OnCountryClick -> onCountryClick(action.code)
                else -> Unit
            }
            viewModel.onAction(action)
        },
        modifier = modifier
    )
}

@Composable
fun CountryListScreenInternal(
    state: CountryListState,
    onAction: (CountryListAction) -> Unit,
    modifier: Modifier = Modifier
) {
    val lazyListState = rememberLazyListState()

    LaunchedEffect(state.sort, state.group) {
        lazyListState.animateScrollToItem(0)
    }

    if (state.showSortGroupSheet) {
        CountrySortGroupSheet(
            sort = state.sort,
            group = state.group,
            onSortChange = {
                onAction(CountryListAction.OnSortChange(it))
            },
            onGroupChange = {
                onAction(CountryListAction.OnGroupChange(it))
            },
            onDismiss = {
                onAction(CountryListAction.OnCloseSortGroupSheet)
            }
        )
    }

    GeoStudyScaffold(
        title = "Countries",
        onBackClick = {
            onAction(CountryListAction.OnBackClick)
        },
        actions = {
            IconButton(onClick = { onAction(CountryListAction.OnOpenSortGroupSheet) }) {
                Icon(
                    painter = painterResource(id = R.drawable.settings),
                    contentDescription = "Sort and group"
                )
            }
        },
        modifier = modifier
    ) { paddingValues ->
        PullToRefreshBox(
            isRefreshing = state.isRefreshing,
            onRefresh = {
                onAction(CountryListAction.OnRefresh)
            }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                OutlinedTextField(
                    value = state.searchQuery,
                    onValueChange = { onAction(CountryListAction.OnSearchQueryChange(it)) },
                    placeholder = { Text("Search countries") },
                    singleLine = true,
                    leadingIcon = {
                        Icon(
                            painter = painterResource(id = R.drawable.search),
                            contentDescription = "Search"
                        )
                    },
                    trailingIcon = {
                        if (state.searchQuery.isNotEmpty()) {
                            IconButton(
                                onClick = { onAction(CountryListAction.OnSearchQueryChange("")) }
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.close),
                                    contentDescription = "Clear search"
                                )
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                )

                LazyColumn(
                    state = lazyListState,
                    modifier = Modifier.fillMaxSize()
                ) {
                    if (state.sections.all { it.countries.isEmpty()}) {
                        item {
                            Text(
                                text =
                                    if (state.searchQuery.isEmpty()) "No countries"
                                    else "No countries match \"${state.searchQuery}\"",
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                        return@LazyColumn
                    }

                    state.sections.forEach { section ->
                        if (state.group != CountryGroup.None) {
                            stickyHeader(key = "header-${section.title}") {
                                CountrySectionStickyHeader(
                                    title = section.title
                                )
                            }
                        }

                        items(
                            count = section.countries.size,
                            key = { index -> section.countries[index].code }
                        ) { index ->
                            val country = section.countries[index]
                            CountryListItem(
                                country = country,
                                onClick = { onAction(CountryListAction.OnCountryClick(country.code)) },
                            )
                            if (index < section.countries.lastIndex) {
                                HorizontalDivider(
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    thickness = 1.dp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun CountryListScreenPreview() {
    GeoStudyTheme() {
        CountryListScreenInternal(
            state = CountryListState(
                sections = listOf(
                    CountrySection(
                        title = "Americas",
                        countries = listOf(
                            CountryUi(
                                code = "US",
                                name = "United States",
                            ),
                            CountryUi(
                                code = "CA",
                                name = "Canada",
                            )
                        )
                    ),
                    CountrySection(
                        title = "Europe",
                        countries = listOf(
                            CountryUi(
                                code = "GB",
                                name = "United Kingdom",
                            )
                        )
                    )
                ),
                group = CountryGroup.Region
            ),
            onAction = {}
        )
    }
}