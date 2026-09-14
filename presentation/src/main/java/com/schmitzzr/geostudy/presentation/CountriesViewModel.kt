package com.schmitzzr.geostudy.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schmitzzr.geostudy.domain.Country
import com.schmitzzr.geostudy.domain.CountryRepository
import com.schmitzzr.geostudy.presentation.common.CountryUi
import com.schmitzzr.geostudy.presentation.common.toCountryUi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CountriesViewModel(
    private val repository: CountryRepository
) : ViewModel() {

    val countries: StateFlow<List<CountryUi>> = repository.observeCountries()
        .map { domainCountries ->
            domainCountries.map {
                it.toCountryUi()
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList<CountryUi>())

    init {
        viewModelScope.launch {
            repository.refreshIfNeeded()
        }
    }

    fun refresh() {
        viewModelScope.launch {
            repository.syncCountries()
        }
    }
}