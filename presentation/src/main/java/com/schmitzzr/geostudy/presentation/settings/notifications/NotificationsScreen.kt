package com.schmitzzr.geostudy.presentation.settings.notifications

import android.Manifest
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationManagerCompat
import androidx.lifecycle.compose.LifecycleResumeEffect
import androidx.lifecycle.compose.LifecycleStartEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.schmitzzr.geostudy.domain.model.NotificationFrequency
import com.schmitzzr.geostudy.presentation.common.components.GeoStudyScaffold
import com.schmitzzr.geostudy.presentation.settings.notifications.components.DayOfMonthListItem
import com.schmitzzr.geostudy.presentation.settings.notifications.components.DayOfWeekListItem
import com.schmitzzr.geostudy.presentation.settings.notifications.components.NotificationFrequencyListItem
import com.schmitzzr.geostudy.presentation.settings.notifications.components.NotificationTimeListItem
import com.schmitzzr.geostudy.presentation.settings.notifications.components.NotificationTimePickerDialog
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun NotificationsScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: NotificationsViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    fun checkPermission() : Boolean {
        val allowed = NotificationManagerCompat.from(context).areNotificationsEnabled()
        viewModel.onAction(NotificationsAction.OnPermissionChecked(allowed))
        return allowed
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { checkPermission() }

    // Check when the screen is first opened
    LifecycleStartEffect(Unit) {
        checkPermission()
        onStopOrDispose { }
    }

    // Re-check whenever the screen resumes, e.g. after visiting system settings
    LifecycleResumeEffect(Unit) {
        checkPermission()
        onPauseOrDispose { }
    }

    NotificationsScreenInternal(
        state = state,
        onAction = { action ->
            viewModel.onAction(action)
            when (action) {
                NotificationsAction.OnBack -> onBack()
                NotificationsAction.OnOpenSystemSettings -> openNotificationSettings(context)
                is NotificationsAction.OnSetFrequency -> {
                    if (action.frequency != NotificationFrequency.NONE &&
                        Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                        !checkPermission()
                    ) {
                        permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                    }
                }
                else -> Unit
            }
        },
        modifier = modifier
    )
}

@Composable
private fun NotificationsScreenInternal(
    state: NotificationsState,
    onAction: (NotificationsAction) -> Unit,
    modifier: Modifier = Modifier
) {
    if (state.isTimePickerOpen) {
        NotificationTimePickerDialog(
            initialTime = state.notificationTime,
            onDismiss = { onAction(NotificationsAction.OnDismissTimePicker) },
            onConfirm = { onAction(NotificationsAction.OnSetTime(it)) }
        )
    }

    GeoStudyScaffold(
        title = "Notifications",
        onBackClick = {
            onAction(NotificationsAction.OnBack)
        },
        modifier = modifier
    ) { paddingValues ->
        if (!state.isLoading) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.Top),
                modifier = modifier
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
            ) {
                if (state.showPermissionWarning) {
                    val openSettings = { onAction(NotificationsAction.OnOpenSystemSettings) }
                    ListItem(
                        headlineContent = { Text("Notifications are disabled") },
                        supportingContent = { Text("Please enable notifications to receive reminders") },
                        trailingContent = {
                            TextButton(onClick = openSettings) { Text("Open settings") }
                        },
                        modifier = Modifier.clickable { openSettings() }
                    )
                }
                NotificationFrequencyListItem(
                    frequency = state.notificationFrequency,
                    onSetFrequency = {
                        onAction(NotificationsAction.OnSetFrequency(it))
                    }
                )

                if (state.showDayOfWeek) {
                    DayOfWeekListItem(
                        dayOfWeek = state.notificationDayOfWeek,
                        onSetDayOfWeek = {
                            onAction(NotificationsAction.OnSetDayOfWeek(it))
                        }
                    )
                }
                if (state.showDayOfMonth) {
                    DayOfMonthListItem(
                        dayOfMonth = state.notificationDayOfMonth,
                        onSetDayOfMonth = {
                            onAction(NotificationsAction.OnSetDayOfMonth(it))
                        }
                    )
                }
                if (state.isEnabled) {
                    NotificationTimeListItem(
                        time = state.notificationTime,
                        onOpenTimePicker = {
                            onAction(NotificationsAction.OnOpenTimePicker)
                        }
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun NotificationsScreenPreview() {
    GeoStudyTheme() {
        NotificationsScreenInternal(
            state = NotificationsState(
                notificationFrequency = NotificationFrequency.WEEKLY,
                areNotificationsAllowed = true,
                isLoading = false
            ),
            onAction = {}
        )
    }
}

private fun openNotificationSettings(context: Context) {
    val intent = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
            .putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName)
    } else {
        Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            Uri.fromParts("package", context.packageName, null)
        )
    }
    context.startActivity(intent)
}
