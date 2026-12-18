package com.schmitzzr.geostudy.presentation.quiz

sealed interface QuizAction {
    data object OnExit : QuizAction
    data class OnAnswerChange(val text: String) : QuizAction
    data class OnSelectSuggestion(val name: String) : QuizAction
    data object OnSubmitAnswer : QuizAction
    data object OnNext : QuizAction
    data object OnRestart : QuizAction
}