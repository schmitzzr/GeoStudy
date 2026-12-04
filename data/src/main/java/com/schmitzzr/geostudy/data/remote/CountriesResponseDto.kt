package com.schmitzzr.geostudy.data.remote

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CountriesResponseDto(
    val data: CountriesDataDto? = null,
    val meta: MetaDto? = null
)

@Serializable
data class CountriesDataDto(
    val objects: List<CountryDto> = emptyList()
)

@Serializable
data class MetaDto(
    val total: Int? = null,
    val limit: Int? = null,
    val offset: Int? = null,
    val more: Boolean? = null
)

@Serializable
data class CountryDto(
    val names: NamesDto? = null,
    val codes: CodesDto? = null,
    val capitals: List<CapitalDto> = emptyList(),
    val population: Long? = null,
    val flag: FlagDto? = null,
    val classification: ClassificationDto? = null,
    val region: String = "",
    val subregion: String = "",
    val continents: List<String> = emptyList()
)

@Serializable
data class NamesDto(val common: String? = null, val official: String? = null)

@Serializable
data class CodesDto(
    @SerialName("alpha_2") val alpha2: String? = null,
    @SerialName("alpha_3") val alpha3: String? = null,
)

@Serializable
data class CapitalDto(val name: String? = null)

@Serializable
data class FlagDto(
    @SerialName("url_png") val urlPng: String? = null,
)

@Serializable
data class ClassificationDto(
    @SerialName("iso_status") val isoStatus: String? = null,
    val sovereign: Boolean? = null
)