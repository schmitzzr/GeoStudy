package com.schmitzzr.geostudy.presentation.quiz.model

sealed interface Question {
    val question: String
    val answer: String

    fun isCorrect(userAnswer: String) = answer.equals(userAnswer, ignoreCase = true)

    data class Flag(
        override val question: String = "Which country's flag is this?",
        override val answer: String,
        val flagUrl: String
    ) : Question

    data class CapitalToCountry(
        override val question: String = "Which country has this capital?",
        override val answer: String,
        val capital: String
    ) : Question

    data class CountryToCapital(
        override val question: String = "What is the capital of this country?",
        override val answer: String,
        val country: String
    ) : Question

}