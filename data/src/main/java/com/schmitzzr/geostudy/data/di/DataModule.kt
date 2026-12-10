package com.schmitzzr.geostudy.data.di

import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStoreFile
import androidx.room.Room
import com.schmitzzr.geostudy.data.CountryRepositoryImpl
import com.schmitzzr.geostudy.data.local.CoilFlagImagePreloader
import com.schmitzzr.geostudy.data.local.GeoStudyDatabase
import com.schmitzzr.geostudy.data.preferences.DataStoreStudyPreferences
import com.schmitzzr.geostudy.data.remote.createRestCountriesApi
import com.schmitzzr.geostudy.domain.CountryRepository
import com.schmitzzr.geostudy.domain.FlagImagePreloader
import com.schmitzzr.geostudy.domain.StudyPreferences
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataModule = module {
    single {
        Room.databaseBuilder(
                androidContext(),
                GeoStudyDatabase::class.java,
                "geo_study_database"
            )
            .fallbackToDestructiveMigration(true)
            .build()
    }

    single { get<GeoStudyDatabase>().countryDao() }

    single { get<GeoStudyDatabase>().syncMetaDao() }

    single { get<GeoStudyDatabase>().knownFlagDao() }

    single<FlagImagePreloader> {
        CoilFlagImagePreloader(context = androidContext())
    }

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
            syncMetaDao = get(),
            knownItemDao = get(),
            flagImagePreloader = get(),
            studyPreferences = get()
        )
    }

    single {
        PreferenceDataStoreFactory.create(
            corruptionHandler = ReplaceFileCorruptionHandler(
                produceNewData = { emptyPreferences() }
            ),
            produceFile = {
                androidContext().preferencesDataStoreFile("study_preferences")
            }
        )
    }

    single<StudyPreferences> {
        DataStoreStudyPreferences(dataStore = get())
    }
}