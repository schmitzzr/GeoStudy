package com.schmitzzr.geostudy.reminders

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.Operation
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.await
import com.schmitzzr.geostudy.domain.model.ReminderScheduler
import com.schmitzzr.geostudy.domain.model.ReminderSettings
import com.schmitzzr.geostudy.domain.util.nextReminder
import java.time.ZonedDateTime
import java.util.concurrent.TimeUnit

class WorkManagerReminderScheduler(context: Context) : ReminderScheduler {

    private val workManager = WorkManager.getInstance(context)

    // User changed settings: discard the old job and start fresh
    override fun schedule(settings: ReminderSettings) {
        enqueue(settings, ExistingPeriodicWorkPolicy.UPDATE)
    }

    // App startup: only create a job if none exists
    override fun ensureScheduled(settings: ReminderSettings) {
        enqueue(settings, ExistingPeriodicWorkPolicy.KEEP)
    }

    suspend fun scheduleNext(settings: ReminderSettings) {
        enqueue(settings, ExistingPeriodicWorkPolicy.UPDATE).await()
    }

    private fun enqueue(
        settings: ReminderSettings,
        policy: ExistingPeriodicWorkPolicy
    ) : Operation {
        val next = nextReminder(settings, ZonedDateTime.now())
            ?: return workManager.cancelUniqueWork(WORK_NAME)

        val request = PeriodicWorkRequestBuilder<ReminderWorker>(1, TimeUnit.DAYS)
            .setNextScheduleTimeOverride(next.toInstant().toEpochMilli())
            .build()

        return workManager.enqueueUniquePeriodicWork(
            WORK_NAME,
            policy,
            request
        )
    }

    private companion object {
        const val WORK_NAME = "study_reminder"
    }
}