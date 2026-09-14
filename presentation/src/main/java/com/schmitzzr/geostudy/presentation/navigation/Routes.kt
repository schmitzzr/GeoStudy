package com.schmitzzr.geostudy.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
object TitleRoute

@Serializable
object CountryListRoute

@Serializable
data class CountryDetailRoute(val countryCode: String)

@Serializable
object CountryFlagsRoute