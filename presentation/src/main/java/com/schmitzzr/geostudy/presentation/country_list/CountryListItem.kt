package com.schmitzzr.geostudy.presentation.country_list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.schmitzzr.geostudy.presentation.common.CountryUi
import com.schmitzzr.geostudy.presentation.common.components.FlagImage

@Composable
fun CountryListItem(
    country: CountryUi,
    onClick: (code: String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.Start),
        modifier = modifier
            .fillMaxWidth()
            .clickable {
                onClick(country.code)
            }
            .padding(10.dp)
    ) {
        FlagImage(
            url = country.flagImgUrl,
            contentDescription = "Flag of ${country.name}",
            modifier = Modifier.size(40.dp)
        )
        Text(
            text = country.name
        )
    }
}

@Preview
@Composable
private fun CountryListItemPreview() {
    CountryListItem(
        country = CountryUi(
            code = "US",
            name = "United States",
        ),
        onClick = {}
    )
}