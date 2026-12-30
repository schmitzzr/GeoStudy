package com.schmitzzr.geostudy

import android.app.Application
import coil3.ImageLoader
import coil3.PlatformContext
import coil3.SingletonImageLoader
import coil3.disk.DiskCache
import coil3.disk.directory
import com.schmitzzr.geostudy.data.di.dataModule
import com.schmitzzr.geostudy.di.appModule
import com.schmitzzr.geostudy.domain.StudyPreferences
import com.schmitzzr.geostudy.domain.model.ReminderScheduler
import com.schmitzzr.geostudy.presentation.di.presentationModule
import com.schmitzzr.geostudy.reminders.ReminderNotifier
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level
import org.koin.android.ext.android.get

class GeoStudyApplication : Application(), SingletonImageLoader.Factory {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger(Level.INFO)
            androidContext(this@GeoStudyApplication)
            modules(appModule, dataModule, presentationModule)
        }

        get<ReminderNotifier>().createChannel()

        val preferences = get<StudyPreferences>()
        val scheduler = get<ReminderScheduler>()
        CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
            scheduler.ensureScheduled(preferences.reminderSettings.first())
        }
    }

    override fun newImageLoader(context: PlatformContext): ImageLoader {
        return ImageLoader.Builder(context)
            .diskCache {
                DiskCache.Builder()
                    .directory(context.cacheDir.resolve("flag_cache"))
                    .maxSizeBytes(50L * 1024 * 1024)
                    .build()
            }
            .build()
    }
}