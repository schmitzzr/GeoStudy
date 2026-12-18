package com.schmitzzr.geostudy.presentation.quiz.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.schmitzzr.geostudy.presentation.R
import com.schmitzzr.geostudy.presentation.common.QuizTopic

@Composable
fun QuizTopicListItem(
    topic: QuizTopic,
    onSetQuizTopic: (QuizTopic) -> Unit,
    modifier: Modifier = Modifier
) {
    var menuExpanded by remember { mutableStateOf(false) }

    ListItem(
        headlineContent = { Text("Choose quiz topic") },
        trailingContent = {
            Box(
                modifier = Modifier
                    .width(180.dp)
                    .border(1.dp, MaterialTheme.colorScheme.onBackground)
            ) {
                TextButton(onClick = { menuExpanded = true }) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = topic.label(),
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.arrow_dropdown),
                        contentDescription = null
                    )
                }
            }
            DropdownMenu(
                expanded = menuExpanded,
                onDismissRequest = { menuExpanded = false },
                modifier = Modifier.width(180.dp)
            ) {
                QuizTopic.entries.forEach { quizTopic ->
                    DropdownMenuItem(
                        text = { Text(quizTopic.label()) },
                        onClick = {
                            onSetQuizTopic(quizTopic)
                            menuExpanded = false
                        }
                    )
                }
            }
        },
        modifier = modifier.clickable { menuExpanded = true }
    )
}

private fun QuizTopic.label() : String =
    when (this) {
        QuizTopic.FLAGS -> "Flags"
        QuizTopic.CAPITALS -> "Capitals"
        QuizTopic.ALL -> "Flags + capitals"
    }