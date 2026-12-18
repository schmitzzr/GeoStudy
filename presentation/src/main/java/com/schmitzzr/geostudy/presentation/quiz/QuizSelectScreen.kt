package com.schmitzzr.geostudy.presentation.quiz

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyButton
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyScaffold
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme

@Composable
fun QuizSelectScreen(
    onBack: () -> Unit,
    onStartQuiz: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    GeoStudyScaffold(
        title = "Quiz Setup",
        onBackClick = onBack
    ) { paddingValues ->
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            GeoStudyButton(
                text = "Start Quiz",
                onClick = { onStartQuiz(5) },
            )
        }
    }
}


@Preview
@Composable
private fun QuizSelectScreenPreview() {
    GeoStudyTheme() {
        QuizSelectScreen(
            onBack = {},
            onStartQuiz = {}
        )
    }
}