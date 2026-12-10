package com.schmitzzr.geostudy.presentation.study.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.schmitzzr.geostudy.presentation.common.components.FlashCard
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme

@Composable
fun CapitalFlashCard(
    name: String,
    capital: String,
    isFlipped: Boolean,
    onFlip: () -> Unit,
    modifier: Modifier = Modifier
) {
    FlashCard(
        front = {
            Text(
                text = name,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        },
        back = {
            Text(
                text = capital,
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
private fun CapitalFlashCardPreview() {
    GeoStudyTheme() {
        CapitalFlashCard(
            name = "United States",
            capital = "Washington, D.C.",
            isFlipped = true,
            onFlip = {}
        )
    }
}