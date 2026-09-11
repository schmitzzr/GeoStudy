package com.schmitzzr.geostudy.domain

data class Country(
    val code: String,
    val name: String,
    val capital: String,
    val flagImgUrl: String
)

interface CountryRepository {
    fun getSampleCountry() : Country
}
