package com.schmitzzr.geostudy.data.local

import android.content.Context
import coil3.ImageLoader
import coil3.imageLoader
import coil3.request.CachePolicy
import coil3.request.ImageRequest
import com.schmitzzr.geostudy.domain.FlagImagePreloader
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

class CoilFlagImagePreloader(
    private val context: Context,
) : FlagImagePreloader {

    override suspend fun preload(urls: List<String>) {
        val imageLoader = context.imageLoader
        urls.filter { it.isNotBlank() }
            .distinct()
            .chunked(8)
            .forEach { batch ->
                coroutineScope {
                    batch.map { url ->
                        async(Dispatchers.IO) {
                            runCatching {
                                imageLoader.execute(
                                    ImageRequest.Builder(context)
                                        .data(url)
                                        .memoryCachePolicy(CachePolicy.DISABLED)
                                        .diskCachePolicy(CachePolicy.ENABLED)
                                        .build()
                                )
                            }
                        }
                    }.awaitAll()
                }
            }
    }
}