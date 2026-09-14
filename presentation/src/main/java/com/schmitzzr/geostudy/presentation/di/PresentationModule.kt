package com.schmitzzr.geostudy.presentation.di

import com.schmitzzr.geostudy.presentation.CountriesViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val presentationModule = module {
    viewModelOf(::CountriesViewModel)
}