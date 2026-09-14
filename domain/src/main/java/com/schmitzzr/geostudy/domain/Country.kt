package com.schmitzzr.geostudy.domain

/**
 * A simple data class representing a country.
 *
 * @property code The ISO 3166-1 alpha-2 code of the country.
 * @property name The name of the country.
 * @property capital The primary capital city of the country.
 * @property population The population of the country.
 * @property flagImgUrl The URL of the flag image of the country.
 */
data class Country(
    val code: String,
    val name: String,
    val capital: String,
    val population: Long,
    val flagImgUrl: String,
)
