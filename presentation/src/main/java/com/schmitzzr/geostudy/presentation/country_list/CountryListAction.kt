package com.schmitzzr.geostudy.presentation.country_list

sealed interface CountryListAction {
    data object OnRefresh : CountryListAction
    data object OnBackClick : CountryListAction
    data class OnCountryClick(val code: String) : CountryListAction
    data class OnSearchQueryChange(val query: String) : CountryListAction
    data object OnOpenSortGroupSheet : CountryListAction
    data object OnCloseSortGroupSheet : CountryListAction
    data class OnSortChange(val sort: CountrySort) : CountryListAction
    data class OnGroupChange(val group: CountryGroup) : CountryListAction
}