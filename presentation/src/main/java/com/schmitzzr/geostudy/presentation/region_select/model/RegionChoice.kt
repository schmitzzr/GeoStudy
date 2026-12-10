package com.schmitzzr.geostudy.presentation.region_select.model

data class RegionChoice(
    val name: String,
    val countryCount: Int,
    val knownCount: Int,
    val checked: Boolean
)
