package com.schmitzzr.geostudy.data.remote

import com.schmitzzr.geostudy.domain.model.Country

fun CountryDto.toDomain(): Country? {
    val code = codes?.alpha2 ?: return null
    val name = names?.common ?: return null

    return Country(
        code = code,
        name = name,
        capital = capitals.firstOrNull()?.name.orEmpty(),
        population = population ?: 0L,
        flagImgUrl = flag?.urlPng.orEmpty(),
        isoStatusOfficial = classification?.isoStatus == "official",
        region = region,
        subregion = subregion,
        continents = continents,
        sovereign = classification?.sovereign ?: false
    )
}