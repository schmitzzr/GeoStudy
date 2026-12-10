package com.schmitzzr.geostudy.presentation.study

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.schmitzzr.geostudy.domain.model.Country
import com.schmitzzr.geostudy.domain.CountryRepository
import com.schmitzzr.geostudy.domain.model.StudyTopic
import com.schmitzzr.geostudy.presentation.common.toCountryUi
import com.schmitzzr.geostudy.presentation.navigation.StudyRoute
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class StudyViewModel(
    private val repository: CountryRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val topic = savedStateHandle.toRoute<StudyRoute>().topic
    private val regions: Set<String> = savedStateHandle
        .toRoute<StudyRoute>()
        .regions
        .split("|")
        .filter { it.isNotEmpty() }
        .toSet()

    private val order = MutableStateFlow<List<String>>(emptyList())
    private val isFlipped = MutableStateFlow(false)
    private val isDialogOpen = MutableStateFlow(false)

    val state: StateFlow<StudyState> = combine(
        repository.observeCountries(),
        repository.observeKnownCodes(topic),
        order,
        isFlipped,
        isDialogOpen
    ) { countries, knownCodes, order, flipped, isDialogOpen ->
        val selected = countries.inSelection()
        val byCode = countries.associateBy { it.code }

        val current = order
            .asSequence()
            .filterNot { it in knownCodes }
            .firstNotNullOfOrNull { byCode[it] }

        val allRegions = countries
            .eligibleForTopic()
            .map { it.region.ifBlank {"Unknown"} }
            .toSet()
        val selectionLabel = if (allRegions.isNotEmpty() && regions == allRegions) {
            "All"
        } else {
            regions.sorted().joinToString(", ")
        }

        StudyState(
            topic = topic,
            isLoading = countries.isEmpty(),
            currentCountry = current?.toCountryUi(),
            isFlipped = flipped,
            knownCount = selected.count { it.code in knownCodes },
            totalCount = selected.size,
            isDialogOpen = isDialogOpen,
            selectionLabel = selectionLabel
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = StudyState()
    )

    init {
        viewModelScope.launch {
            val countries = repository.observeCountries().first { it.isNotEmpty() }
            order.value = countries.inSelection().map { it.code }.shuffled()
        }
    }

    fun onAction(
        action: StudyAction
    ) {
        when (action) {
            is StudyAction.OnClickCard -> {
                isFlipped.value = !isFlipped.value
            }
            is StudyAction.OnMarkKnown -> {
                val code = state.value.currentCountry?.code ?: return
                isFlipped.value = false
                viewModelScope.launch {
                    repository.setKnown(topic, code, true)
                }
            }
            is StudyAction.OnNext -> {
                val code = state.value.currentCountry?.code ?: return
                isFlipped.value = false
                order.update { list -> list.filterNot { it == code } + code }
            }
            is StudyAction.OnConfirmResetDialog -> {
                viewModelScope.launch {
                    val codes = repository.observeCountries().first()
                        .inSelection()
                        .map { it.code }
                    codes.forEach { repository.setKnown(topic, it, false) }
                    order.value = order.value.shuffled()
                }
                isFlipped.value = false
                isDialogOpen.value = false
            }
            is StudyAction.OnDismissResetDialog -> {
                isDialogOpen.value = false
            }
            is StudyAction.OnResetProgress -> {
                isDialogOpen.value = true
            }
            else -> Unit
        }
    }

    private fun List<Country>.inSelection(): List<Country> =
        filter { it.region.ifBlank { "Unknown" } in regions }

    private fun List<Country>.eligibleForTopic(): List<Country> =
        when(topic) {
            StudyTopic.Flags -> filter { it.flagImgUrl.isNotBlank() }
            StudyTopic.Capitals -> filter { it.capital.isNotBlank() }
        }
}