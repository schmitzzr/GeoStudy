package com.schmitzzr.geostudy.presentation.flag_study

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schmitzzr.geostudy.domain.CountryRepository
import com.schmitzzr.geostudy.presentation.common.toCountryUi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FlagStudyViewModel(
    private val repository: CountryRepository
) : ViewModel() {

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
        val byCode = countries.associateBy { it.code }

        val current = order
            .asSequence()
            .filterNot {it in knownCodes}
            .mapNotNull { byCode[it] }      // tolerates codes removed by a re-sync
            .firstOrNull()

        FlagStudyState(
            isLoading = countries.isEmpty(),
            currentCountry = current?.toCountryUi(),
            isFlipped = flipped,
            knownCount = countries.count { it.code in knownCodes },
            totalCount = countries.size,
            isDialogOpen = isDialogOpen
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = FlagStudyState()
    )

    init {
        viewModelScope.launch {
            val countries = repository.observeCountries().first { it.isNotEmpty() }
            order.value = countries.map { it.code }.shuffled()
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
                    repository.clearKnownFlags()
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
}