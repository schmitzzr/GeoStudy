package com.schmitzzr.geostudy.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface RestCountriesApi {
    @GET("countries/v5")
    suspend fun getCountries(
        @Query("limit") limit: Int = 100,
        @Query("offset") offset: Int = 0,
        @Query("response_fields") responseFields: String =
            "names,codes,capitals,population,flag,classification,region,subregion,continents"
    ): CountriesResponseDto
}