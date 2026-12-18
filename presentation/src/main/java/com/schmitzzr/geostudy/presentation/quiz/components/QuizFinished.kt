package com.schmitzzr.geostudy.presentation.quiz.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyButton
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme

@Composable
fun QuizFinished(
    score: Int,
    total: Int,
    onRestart: () -> Unit,
    onExit: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "You scored $score out of $total!"
        )
        GeoStudyButton(
            text = "Restart",
            onClick = onRestart
        )
        GeoStudyButton(
            text = "Change quiz settings",
            onClick = onExit
        )
    }
}

@Preview
@Composable
private fun QuizFinishedPreview() {
    GeoStudyTheme() {
        QuizFinished(
            score = 10,
            total = 100,
            onRestart = {},
            onExit = {}
        )
    }
}