package com.schmitzzr.geostudy.presentation.quiz.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.schmitzzr.geostudy.presentation.quiz.model.Question
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme

@Composable
fun FlagQuestion(
    question: Question.Flag,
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
        Spacer(modifier = Modifier.height(20.dp))
        AsyncImage(
            model = question.flagUrl,
            contentDescription = "flag image",
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 180.dp)
        )
    }
}

@Preview
@Composable
private fun FlagQuestionPreview() {
    GeoStudyTheme() {
        FlagQuestion(
            question = Question.Flag(
                answer = "United States of America",
                flagUrl = "https://flagcdn.com/w320/us.png"
            )
        )
    }
}