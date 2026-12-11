package com.gikoo.app

import android.app.Application
import coil.ImageLoader
import coil.ImageLoaderFactory
import coil.disk.DiskCache
import coil.memory.MemoryCache
import coil.request.CachePolicy
import coil.request.ImageRequest
import coil.size.Precision
import com.gikoo.app.data.GikooRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

class GikooApplication : Application(), ImageLoaderFactory {

    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        prefetchCatalogImages()
    }

    override fun newImageLoader(): ImageLoader {
        return ImageLoader.Builder(this)
            .memoryCache {
                MemoryCache.Builder(this)
                    .maxSizePercent(0.25)
                    .build()
            }
            .diskCache {
                DiskCache.Builder()
                    .directory(cacheDir.resolve("gikoo_image_cache"))
                    .maxSizeBytes(50L * 1024 * 1024)
                    .build()
            }
            .memoryCachePolicy(CachePolicy.ENABLED)
            .diskCachePolicy(CachePolicy.ENABLED)
            .crossfade(150)
            .precision(Precision.INEXACT)
            .allowHardware(true)
            .respectCacheHeaders(false)
            .build()
    }

    private fun prefetchCatalogImages() {
        appScope.launch {
            val loader = coil.Coil.imageLoader(this@GikooApplication)
            GikooRepository.catalogShoes.take(6).forEach { shoe ->
                loader.enqueue(
                    ImageRequest.Builder(this@GikooApplication)
                        .data(shoe.thumbnailUrl)
                        .size(540, 540)
                        .build()
                )
            }
            GikooRepository.initialLiveSessions.firstOrNull()?.let { firstLive ->
                loader.enqueue(
                    ImageRequest.Builder(this@GikooApplication)
                        .data(firstLive.stageImageUrl)
                        .build()
                )
            }
        }
    }
}
