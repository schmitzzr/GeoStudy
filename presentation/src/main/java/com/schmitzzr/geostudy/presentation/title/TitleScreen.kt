package com.schmitzzr.geostudy.presentation.title

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.schmitzzr.geostudy.presentation.R
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyButton
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme

@Composable
fun TitleScreen(
    onClickCountryList: () -> Unit,
    onClickStudyFlags: () -> Unit,
    onClickStudyCapitals: () -> Unit,
    onClickQuiz: () -> Unit,
    onClickSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    val inPreview = LocalInspectionMode.current
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            if (inPreview) {
                Text(text = "GeoStudy")
            } else {
                Image(
                    painter = painterResource(id = R.drawable.geostudy),
                    contentDescription = "Logo",
                    modifier = Modifier.size(250.dp)
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .weight(1f)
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
                text = "Study Capitals",
                onClick = onClickStudyCapitals
            )
            GeoStudyButton(
                text = "Quiz Yourself!",
                onClick = onClickQuiz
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
           {},
           {},
           {}
       )
   }
}