package com.schmitzzr.geostudy.data.di

import androidx.room.Room
import com.schmitzzr.geostudy.data.CountryRepositoryImpl
import com.schmitzzr.geostudy.data.local.GeoStudyDatabase
import com.schmitzzr.geostudy.data.remote.createRestCountriesApi
import com.schmitzzr.geostudy.domain.CountryRepository
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            GeoStudyDatabase::class.java,
            "geo_study_database"
        ).build()
    }

    single { get<GeoStudyDatabase>().countryDao() }

    single { get<GeoStudyDatabase>().syncMetaDao() }

    single {
        // API key provided from :app (see appModule)
        createRestCountriesApi(apiKey = get(
            qualifier = org.koin.core.qualifier.named("REST_COUNTRIES_API_KEY")
        ))
    }

    single<CountryRepository> {
        CountryRepositoryImpl(
            api = get(),
            countryDao = get(),
            syncMetaDao = get()
        )
    }
}