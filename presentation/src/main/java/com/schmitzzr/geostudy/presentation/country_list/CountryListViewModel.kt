package com.schmitzzr.geostudy.presentation.country_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schmitzzr.geostudy.domain.CountryRepository
import com.schmitzzr.geostudy.presentation.common.CountryUi
import com.schmitzzr.geostudy.presentation.common.toCountryUi
import com.schmitzzr.geostudy.presentation.country_list.model.CountrySection
import com.schmitzzr.geostudy.presentation.country_list.model.comparator
import com.schmitzzr.geostudy.presentation.country_list.model.groupKey
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.collections.component1
import kotlin.collections.component2

class CountryListViewModel(
    private val repository: CountryRepository
) : ViewModel() {

    private val ui = MutableStateFlow(CountryListState())

    val state: StateFlow<CountryListState> = combine(
        repository.observeCountries(),
        ui
    ) { countries, uiState ->
        uiState.copy(
            sections = buildSections(
                countries = countries.map { it.toCountryUi() },
                searchQuery = uiState.searchQuery,
                sort = uiState.sort,
                group = uiState.group
            )
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = CountryListState()
    )

    fun onAction(action: CountryListAction) {
        when (action) {
            is CountryListAction.OnSearchQueryChange -> {
                ui.update {
                    it.copy(searchQuery = action.query)
                }
            }
            is CountryListAction.OnGroupChange -> {
                ui.update {
                    it.copy(group = action.group)
                }
            }
            is CountryListAction.OnSortChange -> {
                ui.update {
                    it.copy(sort = action.sort)
                }
            }
            CountryListAction.OnOpenSortGroupSheet -> {
                ui.update {
                    it.copy(showSortGroupSheet = true)
                }
            }
            CountryListAction.OnCloseSortGroupSheet -> {
                ui.update {
                    it.copy(showSortGroupSheet = false)
                }
            }
            CountryListAction.OnRefresh -> {
                viewModelScope.launch {
                    ui.update { it.copy(isRefreshing = true) }
                    repository.syncCountries()
                    ui.update { it.copy(isRefreshing = false) }
                }
            }
            else -> Unit
        }
    }

    private fun buildSections(
        countries: List<CountryUi>,
        searchQuery: String,
        sort: CountrySort,
        group: CountryGroup
    ) : List<CountrySection> {
        val query = searchQuery.trim()
        val filteredCountries = if (query.isEmpty()) countries
        else countries.filter { country ->
            country.name.contains(query, ignoreCase = true)
        }

        val sorted = when (group) {
            CountryGroup.None -> filteredCountries.sortedWith(sort.comparator())
            else -> filteredCountries.sortedWith(
                compareBy<CountryUi> { it.groupKey(group) }
                    .then(sort.comparator())
            )
        }

        return if (group == CountryGroup.None) {
            listOf(CountrySection(title = "", countries = sorted))
        } else {
            sorted
                .groupBy { it.groupKey(group) }
                .map { (title, items) -> CountrySection(title = title, countries = items) }
        }
    }

}