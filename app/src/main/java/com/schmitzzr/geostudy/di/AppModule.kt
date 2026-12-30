package com.schmitzzr.geostudy.di

import com.schmitzzr.geostudy.BuildConfig
import com.schmitzzr.geostudy.domain.model.ReminderScheduler
import com.schmitzzr.geostudy.reminders.ReminderNotifier
import com.schmitzzr.geostudy.reminders.WorkManagerReminderScheduler
import org.koin.android.ext.koin.androidContext
import org.koin.core.qualifier.named
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule = module {
    single(qualifier = named("REST_COUNTRIES_API_KEY")) {
        BuildConfig.REST_COUNTRIES_API_KEY
    }
    single { ReminderNotifier(androidContext()) }
    single { WorkManagerReminderScheduler(androidContext()) } bind ReminderScheduler::class
}