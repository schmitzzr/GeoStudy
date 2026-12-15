package com.schmitzzr.geostudy.presentation.quiz

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme

@Composable
fun QuizScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {

}

@Composable
private fun QuizScreenInternal(
    modifier: Modifier = Modifier
) {

}

@Preview
@Composable
private fun QuizScreenPreview() {
    GeoStudyTheme {
        QuizScreenInternal()
    }
}