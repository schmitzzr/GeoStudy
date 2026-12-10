package com.schmitzzr.geostudy.presentation.common

import com.schmitzzr.geostudy.domain.model.Country

fun Country?.toCountryUi() : CountryUi {
    if (this == null) {
        return CountryUi()
    }

    return CountryUi(
        code = code,
        name = name,
        capital = capital,
        population = population,
        flagImgUrl = flagImgUrl,
        region = region,
        subregion = subregion,
        continents = continents
    )
}

fun CountryUi.toDomain() : Country {
    return Country(
        code = code,
        name = name,
        capital = capital,
        population = population,
        flagImgUrl = flagImgUrl,
        isoStatusOfficial = true,
        region = region,
        subregion = subregion,
        continents = continents,
        sovereign = true
    )
}