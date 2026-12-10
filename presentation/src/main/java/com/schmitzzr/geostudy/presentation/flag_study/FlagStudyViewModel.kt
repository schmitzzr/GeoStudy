package com.schmitzzr.geostudy.presentation.flag_study

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.schmitzzr.geostudy.domain.Country
import com.schmitzzr.geostudy.domain.CountryRepository
import com.schmitzzr.geostudy.presentation.common.toCountryUi
import com.schmitzzr.geostudy.presentation.navigation.CountryFlagsRoute
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FlagStudyViewModel(
    private val repository: CountryRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val regions: Set<String> = savedStateHandle
        .toRoute<CountryFlagsRoute>()
        .regions
        .split("|")
        .filter { it.isNotEmpty() }
        .toSet()

    private val order = MutableStateFlow<List<String>>(emptyList())
    private val isFlipped = MutableStateFlow(false)
    private val isDialogOpen = MutableStateFlow(false)

    val state: StateFlow<FlagStudyState> = combine(
        repository.observeCountries(),
        repository.observeKnownCodes(),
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
            .map { it.region.ifBlank {"Unknown"} }
            .toSet()
        val selectionLabel = if (allRegions.isNotEmpty() && regions == allRegions) {
            "All"
        } else {
            regions.sorted().joinToString(", ")
        }

        FlagStudyState(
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
        initialValue = FlagStudyState()
    )

    init {
        viewModelScope.launch {
            val countries = repository.observeCountries().first { it.isNotEmpty() }
            order.value = countries.inSelection().map { it.code }.shuffled()
        }
    }

    fun onAction(
        action: FlagStudyAction
    ) {
        when (action) {
            is FlagStudyAction.OnClickCard -> {
                isFlipped.value = !isFlipped.value
            }
            is FlagStudyAction.OnMarkKnown -> {
                val code = state.value.currentCountry?.code ?: return
                isFlipped.value = false
                viewModelScope.launch {
                    repository.setFlagKnown(code, true)
                }
            }
            is FlagStudyAction.OnNext -> {
                val code = state.value.currentCountry?.code ?: return
                isFlipped.value = false
                order.update { list -> list.filterNot { it == code } + code }
            }
            is FlagStudyAction.OnConfirmResetDialog -> {
                viewModelScope.launch {
                    val codes = repository.observeCountries().first()
                        .inSelection()
                        .map { it.code }
                    codes.forEach { repository.setFlagKnown(it, false) }
                    order.value = order.value.shuffled()
                }
                isFlipped.value = false
                isDialogOpen.value = false
            }
            is FlagStudyAction.OnDismissResetDialog -> {
                isDialogOpen.value = false
            }
            is FlagStudyAction.OnResetProgress -> {
                isDialogOpen.value = true
            }
            else -> Unit
        }
    }

    private fun List<Country>.inSelection(): List<Country> =
        filter { it.region.ifBlank { "Unknown" } in regions }
}