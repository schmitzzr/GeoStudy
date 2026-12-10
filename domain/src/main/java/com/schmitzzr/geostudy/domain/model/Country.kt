package com.schmitzzr.geostudy.domain.model

/**
 * A simple data class representing a country.
 *
 * @property code The ISO 3166-1 alpha-2 code of the country.
 * @property name The name of the country.
 * @property capital The primary capital city of the country.
 * @property population The population of the country.
 * @property flagImgUrl The URL of the flag image of the country.
 * @property isoStatusOfficial Whether the country is an official member of the ISO 3166-1 standard.
 * @property region The region to which the country belongs.
 * @property subregion The subregion within the region to which the country belongs.
 * @property continents The continents to which the country belongs.
 * @property sovereign Whether the country is a sovereign state.
 */
data class Country(
    val code: String,
    val name: String,
    val capital: String,
    val population: Long,
    val flagImgUrl: String,
    val isoStatusOfficial: Boolean,
    val region: String,
    val subregion: String,
    val continents: List<String>,
    val sovereign: Boolean,
)