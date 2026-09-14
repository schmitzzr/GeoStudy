package com.schmitzzr.geostudy.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schmitzzr.geostudy.domain.Country
import com.schmitzzr.geostudy.domain.CountryRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CountriesViewModel(
    private val repository: CountryRepository
) : ViewModel() {
    val countries: StateFlow<List<Country>> = repository.observeCountries()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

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