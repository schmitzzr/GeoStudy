package com.schmitzzr.geostudy.presentation.title

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyButton
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme

@Composable
fun TitleScreen(
    onClickCountryList: () -> Unit,
    onClickStudyFlags: () -> Unit,
    onClickSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.fillMaxSize()
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxHeight(0.4f)
                .fillMaxWidth()
        ) {
            Text(
                text = "GeoStudy",
                style = MaterialTheme.typography.titleLarge
            )
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth()
        ) {
            GeoStudyButton(
                text = "Country List",
                onClick = onClickCountryList,
            )
            GeoStudyButton(
                text = "Study Flags",
                onClick = onClickStudyFlags
            )
            GeoStudyButton(
                text = "Settings",
                onClick = onClickSettings
            )
        }
    }
}

@Preview
@Composable
private fun TitleScreenPreview() {
    GeoStudyTheme() {
       TitleScreen(
           {},
           {},
           {}
       )
   }
}