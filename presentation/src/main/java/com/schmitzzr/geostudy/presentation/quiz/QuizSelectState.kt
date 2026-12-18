package com.schmitzzr.geostudy.presentation.quiz

import com.schmitzzr.geostudy.presentation.common.QuizTopic

data class QuizSelectState(
    val numQuestions: Float = 10f,
    val quizTopic: QuizTopic = QuizTopic.ALL
)
