package com.schmitzzr.geostudy.presentation.country_list

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.schmitzzr.geostudy.presentation.common.CountryUi
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyScaffold
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme
import kotlinx.coroutines.launch

@Composable
fun CountryListScreen(
    countries: List<CountryUi>,
    onCountryClick: (String) -> Unit,
    onBackClick: () -> Unit,
    onRefresh: suspend () -> Unit,
    modifier: Modifier = Modifier,
) {
    var isRefreshing by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    GeoStudyScaffold(
        title = "Countries",
        onBackClick = onBackClick,
        modifier = modifier
    ) { paddingValues ->
        PullToRefreshBox(
            isRefreshing = isRefreshing,
            onRefresh = {
                scope.launch {
                    isRefreshing = true
                    onRefresh()
                    isRefreshing = false
                }
            }
        ) {
            LazyColumn(
                contentPadding = paddingValues,
                modifier = Modifier.fillMaxSize()
            ) {
                items(countries.size) { index ->
                    CountryListItem(
                        country = countries[index],
                        onClick = onCountryClick
                    )
                    if (index < countries.lastIndex) {
                        HorizontalDivider(color = Color.DarkGray, thickness = 1.dp)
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
        CountryListScreen(
            countries = listOf(
                CountryUi(
                    code = "US",
                    name = "United States"
                ),
                CountryUi(
                    code = "CA",
                    name = "Canada"
                )
            ),
            onCountryClick = {},
            onBackClick = {},
            onRefresh = {}
        )
    }
}