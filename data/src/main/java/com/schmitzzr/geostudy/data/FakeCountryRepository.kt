package com.schmitzzr.geostudy.data

import com.schmitzzr.geostudy.domain.Country
import com.schmitzzr.geostudy.domain.CountryRepository

class FakeCountryRepository : CountryRepository {
    override fun getSampleCountry() = Country("FR", "France", "Paris", "")
}