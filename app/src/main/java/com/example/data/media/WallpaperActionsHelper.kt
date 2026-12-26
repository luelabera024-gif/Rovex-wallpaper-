package com.example.data.media

import android.app.WallpaperManager
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.media.MediaScannerConnection
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.core.content.FileProvider
import com.example.data.model.ApplyTarget
import com.example.data.model.WallpaperItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

data class SavedWallpaperResult(
    val uriString: String,
    val sizeBytes: Long,
)

/**
 * Real offline Android system actions for saving to Gallery (MediaStore),
 * applying to Home/Lock/Both screens (WallpaperManager), and sharing via FileProvider.
 */
object WallpaperActionsHelper {

    private fun safeFileName(item: WallpaperItem): String {
        val cleanTitle = item.title
            .lowercase()
            .replace(Regex("[^a-z0-9]+"), "_")
            .trim('_')
        return "rovix_flow_${item.id}_$cleanTitle.jpg"
    }

    /**
     * Picks safe export dimensions that deliver crisp HD+/4K artwork without risking OOM on low-RAM devices.
     */
    private fun exportDimensions(item: WallpaperItem): Pair<Int, Int> {
        val maxMemoryMb = Runtime.getRuntime().maxMemory() / (1024L * 1024L)
        return when {
            item.resolution.width >= 2160 && maxMemoryMb >= 256 -> 2160 to 3840
            maxMemoryMb >= 192 -> 1440 to 2560
            else -> 1080 to 1920
        }
    }

    suspend fun saveToGallery(context: Context, item: WallpaperItem): Result<SavedWallpaperResult> =
        withContext(Dispatchers.IO) {
            runCatching {
                val (w, h) = exportDimensions(item)
                val bitmap = WallpaperArtworkEngine.renderWallpaper(
                    context = context,
                    item = item,
                    width = w,
                    height = h,
                    useCache = false,
                )
                val fileName = safeFileName(item)

                try {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                        val values = ContentValues().apply {
                            put(MediaStore.Images.Media.DISPLAY_NAME, fileName)
                            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
                            put(MediaStore.Images.Media.RELATIVE_PATH, "${Environment.DIRECTORY_PICTURES}/Rovix Flow")
                            put(MediaStore.Images.Media.IS_PENDING, 1)
                        }
                        val resolver = context.contentResolver
                        val uri: Uri = resolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values)
                            ?: error("Failed to create MediaStore record")
                        var bytesWritten = 0L
                        resolver.openOutputStream(uri)?.use { out ->
                            bitmap.compress(Bitmap.CompressFormat.JPEG, 94, out)
                            out.flush()
                        } ?: error("Failed to open MediaStore output stream")

                        resolver.openFileDescriptor(uri, "r")?.use { pfd ->
                            bytesWritten = pfd.statSize.coerceAtLeast(0L)
                        }

                        val doneValues = ContentValues().apply {
                            put(MediaStore.Images.Media.IS_PENDING, 0)
                        }
                        resolver.update(uri, doneValues, null, null)
                        SavedWallpaperResult(uri.toString(), bytesWritten)
                    } else {
                        @Suppress("DEPRECATION")
                        val picturesDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES)
                        val rovixDir = File(picturesDir, "Rovix Flow").apply { mkdirs() }
                        val targetFile = File(rovixDir, fileName)
                        FileOutputStream(targetFile).use { out ->
                            bitmap.compress(Bitmap.CompressFormat.JPEG, 94, out)
                            out.flush()
                        }
                        MediaScannerConnection.scanFile(
                            context,
                            arrayOf(targetFile.absolutePath),
                            arrayOf("image/jpeg"),
                            null,
                        )
                        SavedWallpaperResult(Uri.fromFile(targetFile).toString(), targetFile.length())
                    }
                } finally {
                    if (!bitmap.isRecycled) bitmap.recycle()
                }
            }
        }

    suspend fun applyWallpaper(
        context: Context,
        item: WallpaperItem,
        target: ApplyTarget,
    ): Result<Unit> = withContext(Dispatchers.IO) {
        runCatching {
            val metrics = context.resources.displayMetrics
            val targetW = metrics.widthPixels.coerceIn(1080, 1440)
            val targetH = metrics.heightPixels.coerceIn(1920, 2880)
            val bitmap = WallpaperArtworkEngine.renderWallpaper(
                context = context,
                item = item,
                width = targetW,
                height = targetH,
                useCache = false,
            )
            try {
                val manager = WallpaperManager.getInstance(context)
                val flag = when (target) {
                    ApplyTarget.HOME -> WallpaperManager.FLAG_SYSTEM
                    ApplyTarget.LOCK -> WallpaperManager.FLAG_LOCK
                    ApplyTarget.BOTH -> WallpaperManager.FLAG_SYSTEM or WallpaperManager.FLAG_LOCK
                }
                manager.setBitmap(bitmap, null, true, flag)
            } finally {
                if (!bitmap.isRecycled) bitmap.recycle()
            }
            Unit
        }
    }

    suspend fun prepareShareIntent(context: Context, item: WallpaperItem): Result<Intent> =
        withContext(Dispatchers.IO) {
            runCatching {
                val shareDir = File(context.cacheDir, "shared_wallpapers").apply { mkdirs() }
                val file = File(shareDir, safeFileName(item))
                val bitmap = WallpaperArtworkEngine.renderWallpaper(
                    context = context,
                    item = item,
                    width = 1080,
                    height = 1920,
                    useCache = false,
                )
                try {
                    FileOutputStream(file).use { out ->
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 92, out)
                        out.flush()
                    }
                } finally {
                    if (!bitmap.isRecycled) bitmap.recycle()
                }
                val uri = FileProvider.getUriForFile(
                    context,
                    "${context.packageName}.fileprovider",
                    file,
                )
                val sendIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "image/jpeg"
                    putExtra(Intent.EXTRA_STREAM, uri)
                    putExtra(
                        Intent.EXTRA_TEXT,
                        "${item.title} (${item.resolution.label}) — Rovix Flow Wallpapers",
                    )
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                Intent.createChooser(sendIntent, "Share Wallpaper")
            }
        }
}
