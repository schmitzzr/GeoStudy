package com.schmitzzr.geostudy.presentation

import android.util.Log
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel

@Composable
fun GeoStudyApp(
    modifier: Modifier = Modifier,
    viewModel: CountriesViewModel = koinViewModel()
) {
    val countries by viewModel.countries.collectAsStateWithLifecycle()

    Log.d("GeoStudyApp", "countries: $countries")

    LazyColumn(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxWidth()
    ) {
        items(countries.size) { index ->
            Text(text = countries[index].name)
        }
    }
}