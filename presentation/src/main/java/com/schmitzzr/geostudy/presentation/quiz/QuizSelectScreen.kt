package com.schmitzzr.geostudy.presentation.quiz

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.schmitzzr.geostudy.presentation.common.QuizTopic
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyButton
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyScaffold
import com.schmitzzr.geostudy.presentation.quiz.components.QuizTopicListItem
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun QuizSelectScreen(
    onBack: () -> Unit,
    onStartQuiz: (Int, QuizTopic) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: QuizSelectViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    QuizSelectScreenInternal(
        state = state,
        onAction = { action ->
            when (action) {
                QuizSelectAction.OnBack -> onBack()
                is QuizSelectAction.OnStartQuiz -> onStartQuiz(
                    state.numQuestions.toInt(),
                    state.quizTopic
                )
                else -> Unit
            }
            viewModel.onAction(action)
        },
        modifier = modifier
    )
}

@Composable
fun QuizSelectScreenInternal(
    state: QuizSelectState,
    onAction: (QuizSelectAction) -> Unit,
    modifier: Modifier = Modifier
) {
    GeoStudyScaffold(
        title = "Quiz Setup",
        onBackClick = { onAction(QuizSelectAction.OnBack) }
    ) { paddingValues ->
        Column(
            verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(horizontal = 20.dp)
            ) {
                Text("${state.numQuestions.toInt()} questions")
                Slider(
                    value = state.numQuestions,
                    onValueChange = { onAction(QuizSelectAction.OnQuestionValueChange(it)) },
                    valueRange = MINIMUM_QUESTIONS..MAXIMUM_QUESTIONS,
                    steps = ((MAXIMUM_QUESTIONS - MINIMUM_QUESTIONS) / STEP_SIZE - 1f).toInt(),
                )
            }
            QuizTopicListItem(
                topic = state.quizTopic,
                onSetQuizTopic = { onAction(QuizSelectAction.OnSelectTopic(it)) }
            )
            Spacer(modifier = Modifier.height(20.dp))
            GeoStudyButton(
                text = "Start Quiz",
                onClick = {
                    onAction(
                        QuizSelectAction.OnStartQuiz(
                            numQuestions = state.numQuestions.toInt(),
                            quizTopic = state.quizTopic
                        )
                    )
                },
            )
        }
    }
}


@Preview
@Composable
private fun QuizSelectScreenPreview() {
    GeoStudyTheme() {
        QuizSelectScreenInternal(
            state = QuizSelectState(),
            onAction = {}
        )
    }
}

private const val MINIMUM_QUESTIONS = 10f
private const val MAXIMUM_QUESTIONS = 30f
private const val STEP_SIZE = 5f
