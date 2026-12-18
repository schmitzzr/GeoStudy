package com.schmitzzr.geostudy.presentation.quiz.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme

@Composable
fun AnswerField(
    value: String,
    suggestions: List<String>,
    enabled: Boolean,
    onValueChange: (String) -> Unit,
    onSuggestionSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        if (suggestions.isNotEmpty() && enabled) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp)
            ) {
                LazyColumn(
                    modifier = Modifier.heightIn(max = 200.dp),
                    reverseLayout = true
                ) {
                    items(suggestions) { suggestion ->
                        Text(
                            text = suggestion,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onSuggestionSelect(suggestion) }
                                .padding(horizontal = 16.dp, vertical = 12.dp)
                        )
                    }
                }
            }
        }
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            enabled = enabled,
            singleLine = true,
            label = { Text(text = "Answer") },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 56.dp)
        )
    }
}

@Preview
@Composable
private fun AnswerFieldPreview() {
    GeoStudyTheme() {
        AnswerField(
            value = "a",
            suggestions = listOf("aardvark", "about", "acclimate"),
            enabled = true,
            onValueChange = {},
            onSuggestionSelect = {}
        )
    }
}