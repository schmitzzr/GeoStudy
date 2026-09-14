package com.schmitzzr.geostudy

import android.app.Application
import com.schmitzzr.geostudy.data.di.dataModule
import com.schmitzzr.geostudy.di.appModule
import com.schmitzzr.geostudy.presentation.di.presentationModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class GeoStudyApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger(Level.INFO)
            androidContext(this@GeoStudyApplication)
            modules(appModule, dataModule, presentationModule)
        }
    }
}