package com.schmitzzr.geostudy.presentation.flag_study.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.schmitzzr.geostudy.presentation.common.components.FlagImage
import com.schmitzzr.geostudy.presentation.common.components.FlashCard
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme

@Composable
fun FlagFlashCard(
    name: String,
    flagUrl: String,
    isFlipped: Boolean,
    onFlip: () -> Unit,
    modifier: Modifier = Modifier
) {
    FlashCard(
        front = {
            FlagImage(
                url = flagUrl,
                contentDescription = "Flag of $name"
            )
        },
        back = {
            Text(
                text = name,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        },
        isFlipped = isFlipped,
        onFlip = onFlip,
        modifier = modifier
    )
}

@Preview
@Composable
private fun FlagFlashCardPreview() {
    GeoStudyTheme() {
        FlagFlashCard(
            name = "United States",
            flagUrl = "",
            isFlipped = true,
            onFlip = {}
        )
    }
}