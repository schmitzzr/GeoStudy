package com.schmitzzr.geostudy.presentation.region_select

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.schmitzzr.geostudy.domain.CountryRepository
import com.schmitzzr.geostudy.domain.model.StudyTopic
import com.schmitzzr.geostudy.presentation.navigation.RegionSelectRoute
import com.schmitzzr.geostudy.presentation.navigation.StudyRoute
import com.schmitzzr.geostudy.presentation.region_select.model.RegionChoice
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class RegionSelectViewModel(
    private val repository: CountryRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val topic = savedStateHandle.toRoute<RegionSelectRoute>().topic
    private val checkedNames = MutableStateFlow<Set<String>?>(null)

    val state: StateFlow<RegionSelectState> = combine(
        repository.observeCountries(),
        repository.observeKnownCodes(topic),
        checkedNames
    ) { countries, knownCodes, checkedNames ->

        val eligible = when (topic) {
            StudyTopic.Flags -> countries.filter { it.flagImgUrl.isNotBlank() }
            StudyTopic.Capitals -> countries.filter { it.capital.isNotBlank() }
        }

        val regions = eligible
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

        RegionSelectState(
            isLoading = countries.isEmpty(),
            regions = regions,
            topic = topic
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = RegionSelectState()
    )

    fun onAction(action: RegionSelectAction) {
        when (action) {
            is RegionSelectAction.OnToggleRegion -> {
                val current = checkedNames.value.orEmpty()
                checkedNames.value = if (action.name in current) { // unchecking
                    current - action.name
                } else { // checking
                    current + action.name
                }
            }
            is RegionSelectAction.OnSelectAll -> {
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