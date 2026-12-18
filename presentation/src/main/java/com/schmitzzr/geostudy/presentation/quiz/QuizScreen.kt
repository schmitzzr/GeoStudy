package com.schmitzzr.geostudy.presentation.quiz

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyButton
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyScaffold
import com.schmitzzr.geostudy.presentation.quiz.components.AnswerField
import com.schmitzzr.geostudy.presentation.quiz.components.CapitalQuestion
import com.schmitzzr.geostudy.presentation.quiz.components.FlagQuestion
import com.schmitzzr.geostudy.presentation.quiz.components.QuizFinished
import com.schmitzzr.geostudy.presentation.quiz.model.Feedback
import com.schmitzzr.geostudy.presentation.quiz.model.Question
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun QuizScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: QuizViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    QuizScreenInternal(
        state = state,
        onAction = { action ->
            when(action) {
                is QuizAction.OnExit -> {
                    onBack()
                }
                else -> Unit
            }
            viewModel.onAction(action)
        },
        modifier = modifier
    )
}

@Composable
private fun QuizScreenInternal(
    state: QuizState,
    onAction: (QuizAction) -> Unit,
    modifier: Modifier = Modifier
) {
    GeoStudyScaffold(
        title = "Quiz",
        onBackClick = {
            onAction(QuizAction.OnExit)
        }
    ) { paddingValues ->
        if (state.isLoading) {
            Box(
                modifier = modifier
                    .padding(paddingValues)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (state.isFinished) {
            QuizFinished(
                score = state.score,
                total = state.questions.size,
                onRestart = {
                    onAction(QuizAction.OnRestart)
                },
                onExit = {
                    onAction(QuizAction.OnExit)
                }
            )
        } else {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = modifier
                    .padding(paddingValues)
                    .fillMaxSize()
                    .padding(horizontal = 20.dp)
                    .imePadding()
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(top = 20.dp)
                ) {
                    Text(
                        text = state.progressLabel,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.End
                    )
                    Spacer(modifier = Modifier.height(32.dp))
                    state.current.let {
                        when (it) {
                            is Question.Flag -> FlagQuestion(question = it)
                            is Question.Capital -> CapitalQuestion(question = it)
                            else -> Unit
                        }
                    }
                }
                state.feedback.let {
                    when (it) {
                        is Feedback.Correct -> {
                            Text(
                                text = "Correct!",
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        is Feedback.Incorrect -> {
                            Text(
                                text = "Incorrect. The answer was ${it.correctAnswer}.",
                                color = MaterialTheme.colorScheme.error
                            )
                        }

                        else -> Unit
                    }
                }
                AnswerField(
                    value = state.answerText,
                    suggestions = state.suggestions,
                    enabled = state.feedback == null,
                    onValueChange = {
                        onAction(QuizAction.OnAnswerChange(it))
                    },
                    onSuggestionSelect = {
                        onAction(QuizAction.OnSelectSuggestion(it))
                    }
                )
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.CenterEnd
                ) {
                    if (state.feedback == null) {
                        GeoStudyButton(
                            text = "Submit",
                            onClick = {
                                onAction(QuizAction.OnSubmitAnswer)
                            }
                        )
                    } else {
                        GeoStudyButton(
                            text = if (state.isFinalQuestion) "Finish" else "Next Question",
                            onClick = {
                                onAction(QuizAction.OnNext)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun QuizScreenPreview() {
    GeoStudyTheme {
        QuizScreenInternal(
            state = QuizState(
                isLoading = false,
                questions = listOf(
                    Question.Flag(
                        answer = "United States of America",
                        flagUrl = "https://flagcdn.com/w320/us.png"
                    ),
                    Question.Capital(
                        answer = "Bangkok",
                        country = "Thailand"
                    )
                ),
                index = 1,
                feedback = Feedback.Incorrect(correctAnswer = "Bangkok")
            ),
            onAction = {}
        )
    }
}