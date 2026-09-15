package com.schmitzzr.geostudy.presentation.common.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import coil3.compose.AsyncImage
import coil3.request.CachePolicy
import coil3.request.ImageRequest
import com.schmitzzr.geostudy.presentation.util.rememberIsOnline

@Composable
fun FlagImage(
    url: String,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isOnline = rememberIsOnline()
    val model = remember(url, isOnline) {
        ImageRequest.Builder(context)
            .data(url)
            .diskCachePolicy(CachePolicy.ENABLED)
            .networkCachePolicy(
                if (isOnline) CachePolicy.ENABLED else CachePolicy.DISABLED
            )
            .build()
    }

    AsyncImage(
        model = model,
        contentDescription = contentDescription,
        modifier = modifier
    )
}