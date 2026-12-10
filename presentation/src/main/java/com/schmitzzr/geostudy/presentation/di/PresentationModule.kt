package com.schmitzzr.geostudy.presentation.di

import com.schmitzzr.geostudy.presentation.CountriesViewModel
import com.schmitzzr.geostudy.presentation.country_list.CountryListViewModel
import com.schmitzzr.geostudy.presentation.flag_region.FlagRegionSelectViewModel
import com.schmitzzr.geostudy.presentation.flag_study.FlagStudyViewModel
import com.schmitzzr.geostudy.presentation.settings.SettingsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val presentationModule = module {
    viewModelOf(::CountriesViewModel)
    viewModelOf(::CountryListViewModel)
    viewModelOf(::FlagStudyViewModel)
    viewModelOf(::FlagRegionSelectViewModel)
    viewModelOf(::SettingsViewModel)
}
