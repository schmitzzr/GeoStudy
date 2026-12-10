package com.schmitzzr.geostudy.presentation.flag_region

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schmitzzr.geostudy.domain.CountryRepository
import com.schmitzzr.geostudy.presentation.flag_region.model.RegionChoice
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class FlagRegionSelectViewModel(
    private val repository: CountryRepository
) : ViewModel() {

    private val checkedNames = MutableStateFlow<Set<String>?>(null)

    val state: StateFlow<FlagRegionSelectState> = combine(
        repository.observeCountries(),
        repository.observeKnownCodes(),
        checkedNames
    ) { countries, knownCodes, checkedNames ->
        val regions = countries
            .groupBy { it.region.ifBlank { "Unknown" }}
            .map { (name, group) ->
                RegionChoice(
                    name = name,
                    countryCount = group.size,
                    knownCount = group.count { it.code in knownCodes },
                    checked = checkedNames?.contains(name) ?: false
                )
            }
            .sortedBy { it.name }

        FlagRegionSelectState(
            isLoading = countries.isEmpty(),
            regions = regions
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = FlagRegionSelectState()
    )

    fun onAction(action: FlagRegionSelectAction) {
        when (action) {
            is FlagRegionSelectAction.OnToggleRegion -> {
                val current = checkedNames.value.orEmpty()
                checkedNames.value = if (action.name in current) { // unchecking
                    current - action.name
                } else { // checking
                    current + action.name
                }
            }
            is FlagRegionSelectAction.OnSelectAll -> {
                val regions = state.value.regions
                checkedNames.value = if (regions.all { it.checked }) {
                    emptySet()
                } else {
                    regions.map {it.name}.toSet()
                }
            }
            else -> Unit
        }
    }
}