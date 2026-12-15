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
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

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
    private val lastUndo = MutableStateFlow<UndoEntry?>(null)
    private val ui = MutableStateFlow(StudyState())

    val state: StateFlow<StudyState> = combine(
        repository.observeCountries(),
        repository.observeKnownCodes(topic),
        order,
        lastUndo,
        ui
    ) { countries, knownCodes, order, lastUndo, ui ->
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
            isFlipped = ui.isFlipped,
            canUndo = lastUndo != null,
            knownCount = selected.count { it.code in knownCodes },
            totalCount = selected.size,
            isDialogOpen = ui.isDialogOpen,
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
                ui.update {
                    it.copy(
                        isFlipped = !it.isFlipped
                    )
                }
            }
            is StudyAction.OnMarkKnown -> {
                val code = state.value.currentCountry?.code ?: return
                lastUndo.value = UndoEntry(code, markedKnown = true)
                ui.update {
                    it.copy(
                        isFlipped = false
                    )
                }
                persistKnown(code, true)
            }
            is StudyAction.OnNext -> {
                val code = state.value.currentCountry?.code ?: return
                lastUndo.value = UndoEntry(code, markedKnown = false)
                ui.update {
                    it.copy(
                        isFlipped = false
                    )
                }
                order.update { list -> list.filterNot { it == code } + code }
            }
            is StudyAction.OnUndo -> {
                val entry = lastUndo.value ?: return
                lastUndo.value = null
                ui.update {
                    it.copy(
                        isFlipped = false
                    )
                }
                if (entry.markedKnown) {
                    persistKnown(entry.code, false)
                }
                order.update { list -> listOf(entry.code) + list.filterNot { it == entry.code } }
            }
            is StudyAction.OnConfirmResetDialog -> {
                lastUndo.value = null
                viewModelScope.launch {
                    knownMutex.withLock {
                        val codes = repository.observeCountries().first()
                            .inSelection()
                            .map { it.code }
                        codes.forEach { repository.setKnown(topic, it, false) }
                    }
                    order.value = order.value.shuffled()
                }
                ui.update {
                    it.copy(
                        isFlipped = false,
                        isDialogOpen = false
                    )
                }
            }
            is StudyAction.OnDismissResetDialog -> {
                ui.update {
                    it.copy(
                        isDialogOpen = false
                    )
                }
            }
            is StudyAction.OnResetProgress -> {
                ui.update {
                    it.copy(
                        isDialogOpen = true,
                    )
                }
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

    private val knownMutex = Mutex()

    private fun persistKnown(code: String, known: Boolean) {
        viewModelScope.launch {
            knownMutex.withLock {
                repository.setKnown(topic, code, known)
            }
        }
    }
}

private data class UndoEntry(
    val code: String,
    val markedKnown: Boolean
)