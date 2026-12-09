package com.schmitzzr.geostudy.presentation.country_list.model

import com.schmitzzr.geostudy.presentation.common.CountryUi
import com.schmitzzr.geostudy.presentation.country_list.CountryGroup
import com.schmitzzr.geostudy.presentation.country_list.CountrySort

fun CountrySort.comparator(): Comparator<CountryUi> = when (this) {
    CountrySort.NameAsc -> compareBy(String.CASE_INSENSITIVE_ORDER) { it.name }
    CountrySort.NameDesc -> compareByDescending(String.CASE_INSENSITIVE_ORDER) { it.name }
    CountrySort.PopulationAsc -> compareBy { it.population }
    CountrySort.PopulationDesc -> compareByDescending { it.population }
}

fun CountryUi.groupKey(group: CountryGroup): String = when (group) {
    CountryGroup.None -> ""
    CountryGroup.Region -> region.ifBlank { "Unknown" }
    CountryGroup.Subregion -> subregion.ifBlank { "Unknown" }
    CountryGroup.FirstLetter -> name.firstOrNull()?.uppercaseChar()?.toString() ?: "#"
}

val CountrySort.label: String
    get() = when (this) {
        CountrySort.NameAsc -> "Name A–Z"
        CountrySort.NameDesc -> "Name Z–A"
        CountrySort.PopulationAsc -> "Population (low → high)"
        CountrySort.PopulationDesc -> "Population (high → low)"
    }
val CountryGroup.label: String
    get() = when (this) {
        CountryGroup.None -> "None"
        CountryGroup.Region -> "Region"
        CountryGroup.Subregion -> "Subregion"
        CountryGroup.FirstLetter -> "First letter"
    }