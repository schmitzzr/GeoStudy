package com.schmitzzr.geostudy.reminders

import android.content.Context
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ProcessLifecycleOwner
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.schmitzzr.geostudy.domain.StudyPreferences
import com.schmitzzr.geostudy.domain.util.nextReminder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import java.time.ZonedDateTime

class ReminderWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params), KoinComponent {

    private val preferences: StudyPreferences by inject()
    private val scheduler: WorkManagerReminderScheduler by inject()
    private val notifier: ReminderNotifier by inject()

    override suspend fun doWork(): Result {
        val settings = preferences.reminderSettings.first()
        val now = ZonedDateTime.now()

        // Was a reminder due within the last few hours?
        val due = nextReminder(settings, now.minusHours(MAX_LATE_HOURS))
        if (due != null && !due.isAfter(now) && !isAppInForeground()) {
            notifier.show()
        }

        scheduler.scheduleNext(settings)
        return Result.success()
    }

    private suspend fun isAppInForeground(): Boolean = withContext(Dispatchers.Main) {
        ProcessLifecycleOwner.get().lifecycle.currentState.isAtLeast(Lifecycle.State.STARTED)
    }

    private companion object {
        const val MAX_LATE_HOURS = 3L
    }
}