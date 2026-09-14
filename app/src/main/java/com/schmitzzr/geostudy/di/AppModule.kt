package com.schmitzzr.geostudy.di

import com.schmitzzr.geostudy.BuildConfig
import org.koin.core.qualifier.named
import org.koin.dsl.module

val appModule = module {
    single(qualifier = named("REST_COUNTRIES_API_KEY")) {
        BuildConfig.REST_COUNTRIES_API_KEY
    }
}