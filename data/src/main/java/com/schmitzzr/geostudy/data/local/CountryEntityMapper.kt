package com.schmitzzr.geostudy.data.local

import com.schmitzzr.geostudy.domain.Country

fun CountryEntity.toDomain() = Country(
    code = code,
    name = name,
    capital = capital,
    population = population,
    flagImgUrl = flagImgUrl,
    isoStatusOfficial = isoStatusOfficial
)

fun Country.toEntity() = CountryEntity(
    code = code,
    name = name,
    capital = capital,
    population = population,
    flagImgUrl = flagImgUrl,
    isoStatusOfficial = isoStatusOfficial
)