package com.schmitzzr.geostudy.presentation.country_detail

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.schmitzzr.geostudy.presentation.common.CountryUi
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyScaffold
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme
import com.schmitzzr.geostudy.presentation.util.toFormattedNumber

@Composable
fun CountryDetailScreen(
    country: CountryUi,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Log.d("CountryDetailScreen", "country: $country")
    GeoStudyScaffold(
        title = country.name,
        onBackClick = onBackClick
    ) { paddingValues ->
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
            modifier = modifier.padding(paddingValues).fillMaxSize()
        ) {
            AsyncImage(
                model = country.flagImgUrl,
                contentDescription = "Flag of ${country.name}",
                onError = { Log.e("FlagImage", "failed ${country.flagImgUrl}", it.result.throwable)}
            )
            Text(
                text = country.name,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            CountryDetailItem(
                title = "Population",
                description = country.population.toFormattedNumber()
            )
            CountryDetailItem(
                title = "Capital",
                description = country.capital
            )
        }
    }
}

@Composable
fun CountryDetailItem(
    title: String,
    description: String,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = title,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = description,
            fontSize = 20.sp
        )
    }
}

@Preview
@Composable
private fun CountryDetailScreenPreview() {
    GeoStudyTheme(
    ) {
        CountryDetailScreen(
            country = CountryUi(
                code = "US",
                name = "United States",
                capital = "Washington, D.C.",
                population = 3310
            ),
            onBackClick = {}
        )
    }
}