package com.schmitzzr.geostudy.presentation.quiz

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.schmitzzr.geostudy.domain.CountryRepository
import com.schmitzzr.geostudy.domain.model.Country
import com.schmitzzr.geostudy.presentation.common.QuizTopic
import com.schmitzzr.geostudy.presentation.navigation.QuizRoute
import com.schmitzzr.geostudy.presentation.quiz.model.Feedback
import com.schmitzzr.geostudy.presentation.quiz.model.Question
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class QuizViewModel(
    private val repository: CountryRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val route = savedStateHandle.toRoute<QuizRoute>()

    private var countries: List<Country> = emptyList()
    private val ui = MutableStateFlow(QuizState())
    private var allCountryNames: List<String> = emptyList()
    private var allCapitalNames: List<String> = emptyList()

    val state: StateFlow<QuizState> = ui.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = QuizState()
    )

    init {
        viewModelScope.launch {
            countries = repository.observeCountries().first { it.isNotEmpty() }
            allCountryNames = countries.map { it.name }.distinct().sorted()
            allCapitalNames = countries
                .map { it.capital }
                .filter { it.isNotBlank() }
                .distinct()
                .sorted()

            ui.value = QuizState(
                isLoading = false,
                questions = buildQuestions(countries)
            )
        }
    }

    fun onAction(action: QuizAction) {
        when (action) {
            is QuizAction.OnAnswerChange -> onAnswerChange(action.text)
            is QuizAction.OnSelectSuggestion -> {
                ui.update {
                    it.copy(answerText = action.name, suggestions = emptyList())
                }
            }
            QuizAction.OnSubmitAnswer -> submit()
            QuizAction.OnNext -> next()
            QuizAction.OnRestart -> restart()
            else -> Unit
        }
    }

    private fun buildQuestions(countries: List<Country>) : List<Question> {
        val counts = questionCounts(route.numQuestions, route.quizTopic)
        val withFlags = countries.filter { it.flagImgUrl.isNotBlank() }.shuffled()
        val withCapitals = countries.filter { it.capital.isNotBlank() }.shuffled()

        return (
            withFlags.take(counts.flags).map {
                Question.Flag(answer = it.name, flagUrl = it.flagImgUrl)
            } + withCapitals.take(counts.capitals).map {
                Question.Capital(answer = it.capital, country = it.name)
            }
        ).shuffled()
    }

    private fun onAnswerChange(text: String) {
        val current = ui.value.current ?: return
        if (ui.value.feedback != null) return

        ui.update {
            it.copy(
                answerText = text,
                suggestions = suggestionsFor(current, text)
            )
        }
    }

    private fun next() {
        ui.update { state ->
            if (state.feedback == null) return@update state
            val nextIndex = state.index + 1
            if (nextIndex >= state.questions.size) {
                state.copy(
                    isFinished = true,
                    feedback = null,
                    answerText = "",
                    suggestions = emptyList()
                )
            } else {
                state.copy(
                    index = nextIndex,
                    feedback = null,
                    answerText = "",
                    suggestions = emptyList()
                )
            }
        }
    }

    private fun submit() {
        val state = ui.value
        val question = state.current ?: return
        if (state.feedback != null || state.answerText.isBlank()) return

        val correct = question.isCorrect(state.answerText)
        ui.update {
            it.copy(
                feedback =
                    if (correct) Feedback.Correct
                    else Feedback.Incorrect(question.answer),
                answerText = "",
                score = if (correct) it.score + 1 else it.score,
                suggestions = emptyList()
            )
        }
    }

    private fun restart() {
        if (countries.isEmpty()) return
        ui.value = QuizState(
            isLoading = false,
            questions = buildQuestions(countries)
        )
    }

    private fun suggestionsFor(
        question: Question,
        query: String
    ) : List<String> {
        if (query.isBlank()) return emptyList()
        val pool = when (question) {
            is Question.Flag -> allCountryNames
            is Question.Capital -> allCapitalNames
        }
        return pool.filter { it.contains(query, ignoreCase = true) }.take(8)
    }

    private data class QuestionCounts(
        val flags: Int,
        val capitals: Int
    )

    private fun questionCounts(
        total: Int,
        topic: QuizTopic
    ) : QuestionCounts = when (topic) {
        QuizTopic.FLAGS -> QuestionCounts(total, 0)
        QuizTopic.CAPITALS -> QuestionCounts(0, total)
        QuizTopic.ALL -> {
            val minEach = (total + 2) / 3
            val flags = (minEach..(total - minEach)).random()
            QuestionCounts(flags = flags, capitals = total - flags)
        }
    }
}