package com.schmitzzr.geostudy.presentation.country_list

import com.schmitzzr.geostudy.presentation.country_list.model.CountrySection

enum class CountrySort { NameAsc, NameDesc, PopulationAsc, PopulationDesc }
enum class CountryGroup { None, Region, Subregion, FirstLetter }

data class CountryListState(
    val isRefreshing: Boolean = false,
    val searchQuery: String = "",
    val sort: CountrySort = CountrySort.NameAsc,
    val group: CountryGroup = CountryGroup.None,
    val showSortGroupSheet: Boolean = false,
    val sections: List<CountrySection> = emptyList()
)