package com.schmitzzr.geostudy.data.local

import com.schmitzzr.geostudy.domain.model.Country

fun CountryEntity.toDomain() = Country(
    code = code,
    name = name,
    capital = capital,
    population = population,
    flagImgUrl = flagImgUrl,
    isoStatusOfficial = isoStatusOfficial,
    region = region,
    subregion = subregion,
    continents = continents.split(","),
    sovereign = sovereign
)

fun Country.toEntity() = CountryEntity(
    code = code,
    name = name,
    capital = capital,
    population = population,
    flagImgUrl = flagImgUrl,
    isoStatusOfficial = isoStatusOfficial,
    region = region,
    subregion = subregion,
    continents = continents.joinToString(","),
    sovereign = sovereign
)