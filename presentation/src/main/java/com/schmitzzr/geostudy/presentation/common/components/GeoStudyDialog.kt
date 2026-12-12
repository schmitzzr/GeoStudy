package com.schmitzzr.geostudy.presentation.common.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.schmitzzr.geostudy.presentation.ui.theme.GeoStudyTheme

@Composable
fun GeoStudyDialog(
    title: String,
    subtitle: String,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier
) {
    Dialog(onDismissRequest = { onDismiss() }) {
        GeoStudyDialogContent(
            title = title,
            subtitle = subtitle,
            onDismiss = onDismiss,
            onConfirm = onConfirm,
            modifier = modifier
        )
    }
}

@Composable
private fun GeoStudyDialogContent(
    title: String,
    subtitle: String,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
            .padding(16.dp),
        shape = RoundedCornerShape(16.dp),
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium
            )
        }
        Spacer(modifier = Modifier.weight(1f))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.End)
        ) {
            OutlinedButton(
                onClick = onDismiss,
                modifier = Modifier.width(120.dp)
            ) {
                Text(text = "Cancel")
            }
            Button(
                onClick = onConfirm,
                modifier = Modifier.width(120.dp)
            ) {
                Text(text = "Confirm")
            }
        }
    }
}


@Preview
@Composable
private fun ResetProgressDialogPreview() {
    GeoStudyTheme() {
        GeoStudyDialogContent(
            title = "Reset all progress?",
            subtitle = "This will unmark all known flags in your selected region(s) and reshuffle them.",
            onDismiss = {},
            onConfirm = {}
        )
    }
}