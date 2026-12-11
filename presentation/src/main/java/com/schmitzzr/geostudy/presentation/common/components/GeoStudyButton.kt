package com.schmitzzr.geostudy.presentation.common.components

import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme

@Composable
fun GeoStudyButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    width: Dp = 200.dp
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.widthIn(min = width)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
    }
}

@PreviewLightDark
@Composable
private fun GeoStudyButtonPreview() {
    GeoStudyTheme() {
        GeoStudyButton(
            text = "Button text",
            onClick = {}
        )
    }
}