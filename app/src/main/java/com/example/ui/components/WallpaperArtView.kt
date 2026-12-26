package com.example.ui.components

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import coil.compose.AsyncImage
import com.example.data.media.WallpaperArtworkEngine
import com.example.data.model.WallpaperItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Displays either a bundled photorealistic drawable via Coil AsyncImage or a crisply rendered
 * procedural offline artwork bitmap decoded on Dispatchers.Default with LRU caching.
 */
@Composable
fun WallpaperArtView(
    item: WallpaperItem,
    modifier: Modifier = Modifier,
    contentDescription: String = item.title,
    targetWidth: Int = 420,
    targetHeight: Int = 740,
    contentScale: ContentScale = ContentScale.Crop,
) {
    val bundledRes = item.bundledDrawableRes
    if (bundledRes != null) {
        val previewPainter = if (LocalInspectionMode.current) {
            painterResource(bundledRes)
        } else {
            null
        }
        AsyncImage(
            model = bundledRes,
            contentDescription = contentDescription,
            placeholder = previewPainter,
            error = previewPainter,
            contentScale = contentScale,
            modifier = modifier,
        )
        return
    }

    val context = LocalContext.current
    val initialCached = remember(item.id, targetWidth, targetHeight) {
        WallpaperArtworkEngine.getCachedThumbnail(item, targetWidth, targetHeight)
    }
    val bitmap by produceState<Bitmap?>(
        initialValue = initialCached,
        key1 = item.id,
        key2 = targetWidth,
        key3 = targetHeight,
    ) {
        if (value == null) {
            value = withContext(Dispatchers.Default) {
                WallpaperArtworkEngine.renderWallpaper(
                    context = context,
                    item = item,
                    width = targetWidth,
                    height = targetHeight,
                    useCache = true,
                )
            }
        }
    }

    val fallbackBrush = remember(item.id) {
        Brush.verticalGradient(
            listOf(
                Color(item.baseColor),
                Color(item.midColor),
                Color(item.accentColor).copy(alpha = 0.65f),
                Color(item.baseColor),
            )
        )
    }

    Box(modifier = modifier.background(fallbackBrush)) {
        bitmap?.let { bmp ->
            val imageBitmap = remember(bmp) { bmp.asImageBitmap() }
            Image(
                bitmap = imageBitmap,
                contentDescription = contentDescription,
                contentScale = contentScale,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}
