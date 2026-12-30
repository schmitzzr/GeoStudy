package com.schmitzzr.geostudy

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.schmitzzr.geostudy.domain.StudyPreferences
import com.schmitzzr.geostudy.domain.model.ColorScheme
import com.schmitzzr.geostudy.domain.model.ThemeMode
import com.schmitzzr.geostudy.presentation.navigation.GeoStudyNavHost
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme
import com.schmitzzr.geostudy.reminders.ReminderNotifier
import org.koin.android.ext.android.inject
import org.koin.compose.koinInject

class MainActivity : ComponentActivity() {

    private val reminderNotifier: ReminderNotifier by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val studyPreferences: StudyPreferences = koinInject()
            val themeMode by studyPreferences.theme.collectAsStateWithLifecycle(initialValue = ThemeMode.SYSTEM)
            val colorScheme by studyPreferences.colorScheme.collectAsStateWithLifecycle(initialValue = ColorScheme.COASTAL)

            val darkTheme = when (themeMode) {
                ThemeMode.SYSTEM -> isSystemInDarkTheme()
                ThemeMode.LIGHT -> false
                ThemeMode.DARK -> true
            }

            DisposableEffect(darkTheme) {
                enableEdgeToEdge(
                    statusBarStyle = SystemBarStyle.auto(
                        Color.TRANSPARENT,
                        Color.TRANSPARENT,
                    ) { darkTheme },
                    navigationBarStyle = SystemBarStyle.auto(
                        Color.TRANSPARENT,
                        Color.TRANSPARENT,
                    ) { darkTheme }
                )
                onDispose {}
            }

            GeoStudyTheme(
                darkTheme = darkTheme,
                colorScheme = colorScheme
            ) {
                GeoStudyNavHost()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        reminderNotifier.dismiss()
    }
}