package com.schmitzzr.geostudy.presentation.quiz

import com.schmitzzr.geostudy.presentation.quiz.model.Feedback
import com.schmitzzr.geostudy.presentation.quiz.model.Question

/**
 * State for the quiz screen.
 *
 * @property isLoading whether the quiz is loading
 * @property questions the list of questions
 * @property index the current question index
 * @property answerText the text entered by the user
 * @property suggestions the list of suggestions for the answer
 * @property score the user's score
 * @property feedback the question feedback (correct or incorrect answer)
 * @property isFinished whether the quiz is finished
 */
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
        get() = if (questions.isEmpty()) "" else "Q${index + 1} / ${questions.size}"
    val isFinalQuestion: Boolean
        get() = index >= questions.lastIndex
}