package com.schmitzzr.geostudy.presentation.quiz.model

sealed interface Feedback {
    data object Correct : Feedback
    data class Incorrect(val correctAnswer: String) : Feedback
}