package com.schmitzzr.geostudy.presentation.quiz

import com.schmitzzr.geostudy.presentation.quiz.model.Feedback
import com.schmitzzr.geostudy.presentation.quiz.model.Question

data class QuizState(
    val isLoading: Boolean = true,
    val questions: List<Question> = emptyList(),
    val index: Int = 0,
    val answerText: String = "",
    val suggestions: List<String> = emptyList(),
    val score: Int = 0,
    val feedback: Feedback? = null,
    val isFinished: Boolean = false
) {
    val current: Question?
        get() = questions.getOrNull(index)
    val progressLabel: String
        get() = if (questions.isEmpty()) "" else "${index + 1} / ${questions.size}"
}