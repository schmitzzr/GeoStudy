package com.schmitzzr.geostudy.presentation.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class QuizSelectViewModel : ViewModel() {

    private val _state = MutableStateFlow(QuizSelectState())
    val state: StateFlow<QuizSelectState> =  _state.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = QuizSelectState()
    )

    fun onAction(action: QuizSelectAction) {
        when (action) {
            is QuizSelectAction.OnQuestionValueChange -> {
                _state.value = _state.value.copy(numQuestions = action.value)
            }
            is QuizSelectAction.OnSelectTopic -> {
                _state.value = _state.value.copy(quizTopic = action.topic)
            }
            else -> Unit
        }
    }
}