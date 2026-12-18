package com.schmitzzr.geostudy.presentation.quiz.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.schmitzzr.geostudy.presentation.quiz.model.Question
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme

@Composable
fun CapitalQuestion(
    question: Question.Capital,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxWidth(),
    ) {
        Text(
            text = question.question,
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center
        )
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
        ) {
            Text(
                text = question.country,
                style = MaterialTheme.typography.displayMedium,
                textAlign = TextAlign.Center,
                autoSize = TextAutoSize.StepBased(
                    minFontSize = 12.sp,
                    maxFontSize = MaterialTheme.typography.displayMedium.fontSize
                )
            )
        }
    }
}

@Preview
@Composable
private fun CapitalQuestionPreview() {
    GeoStudyTheme() {
        CapitalQuestion(
            question = Question.Capital(
                answer = "Bangkok",
                country = "Thailand"
            )
        )
    }
}