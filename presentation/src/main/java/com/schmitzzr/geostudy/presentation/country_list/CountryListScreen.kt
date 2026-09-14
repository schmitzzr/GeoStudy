package com.schmitzzr.geostudy.presentation.country_list

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.schmitzzr.geostudy.presentation.common.CountryUi
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyScaffold
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme

@Composable
fun CountryListScreen(
    countries: List<CountryUi>,
    onCountryClick: (String) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    GeoStudyScaffold(
        title = "Countries",
        onBackClick = onBackClick,
        modifier = modifier
    ) { paddingValues ->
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
            onBackClick = {}
        )
    }
}