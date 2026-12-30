package com.schmitzzr.geostudy.presentation.di

import com.schmitzzr.geostudy.presentation.CountriesViewModel
import com.schmitzzr.geostudy.presentation.country_list.CountryListViewModel
import com.schmitzzr.geostudy.presentation.quiz.QuizSelectViewModel
import com.schmitzzr.geostudy.presentation.quiz.QuizViewModel
import com.schmitzzr.geostudy.presentation.study.RegionSelectViewModel
import com.schmitzzr.geostudy.presentation.study.StudyViewModel
import com.schmitzzr.geostudy.presentation.settings.SettingsViewModel
import com.schmitzzr.geostudy.presentation.settings.notifications.NotificationsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val presentationModule = module {
    viewModelOf(::CountriesViewModel)
    viewModelOf(::CountryListViewModel)
    viewModelOf(::StudyViewModel)
    viewModelOf(::RegionSelectViewModel)
    viewModelOf(::SettingsViewModel)
    viewModelOf(::NotificationsViewModel)
    viewModelOf(::QuizViewModel)
    viewModelOf(::QuizSelectViewModel)
}
