package com.schmitzzr.geostudy.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
object TitleRoute

@Serializable
object CountryListRoute

@Serializable
data class CountryDetailRoute(val countryCode: String)

@Serializable
data class CountryFlagsRoute(val regions: String)

@Serializable
object FlagRegionSelectRoute

@Serializable
object SettingsRoute
