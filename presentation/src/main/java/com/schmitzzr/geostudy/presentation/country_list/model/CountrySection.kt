package com.schmitzzr.geostudy.presentation.country_list.model

import com.schmitzzr.geostudy.presentation.common.CountryUi

data class CountrySection(
    val title: String,
    val countries: List<CountryUi>
)