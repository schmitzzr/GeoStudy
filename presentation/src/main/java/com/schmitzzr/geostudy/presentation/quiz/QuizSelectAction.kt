package com.schmitzzr.geostudy.presentation.quiz

import com.schmitzzr.geostudy.presentation.common.QuizTopic

sealed interface QuizSelectAction {
    data object OnBack : QuizSelectAction
    data class OnQuestionValueChange(val value: Float) : QuizSelectAction
    data class OnSelectTopic(val topic: QuizTopic) : QuizSelectAction
    data class OnStartQuiz(val numQuestions: Int, val quizTopic: QuizTopic) : QuizSelectAction
}