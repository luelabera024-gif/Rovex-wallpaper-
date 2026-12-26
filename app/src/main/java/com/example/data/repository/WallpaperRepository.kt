package com.example.data.repository

import com.example.data.catalog.WallpaperCatalog
import com.example.data.local.DownloadEntity
import com.example.data.local.FavoriteEntity
import com.example.data.local.WallpaperDao
import com.example.data.model.WallpaperCategory
import com.example.data.model.WallpaperItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class WallpaperRepository(
    private val dao: WallpaperDao,
) {
    val allWallpapers: List<WallpaperItem> = WallpaperCatalog.items

    val featuredWallpapers: List<WallpaperItem> =
        allWallpapers.filter { it.isFeatured }

    val favoriteIds: Flow<Set<String>> = dao.observeFavorites()
        .map { list -> list.mapTo(LinkedHashSet()) { it.wallpaperId } }

    val favoriteEntities: Flow<List<FavoriteEntity>> = dao.observeFavorites()

    val downloadEntities: Flow<List<DownloadEntity>> = dao.observeDownloads()

    fun getById(id: String): WallpaperItem? =
        allWallpapers.firstOrNull { it.id == id }

    fun countForCategory(category: WallpaperCategory): Int =
        if (category == WallpaperCategory.ALL) allWallpapers.size
        else allWallpapers.count { it.category == category }

    fun coverForCategory(category: WallpaperCategory): WallpaperItem =
        allWallpapers.firstOrNull { it.category == category && it.bundledDrawableRes != null }
            ?: allWallpapers.first { it.category == category }

    suspend fun toggleFavorite(wallpaperId: String, currentlyFavorite: Boolean) {
        if (currentlyFavorite) {
            dao.deleteFavorite(wallpaperId)
        } else {
            dao.insertFavorite(FavoriteEntity(wallpaperId = wallpaperId))
        }
    }

    suspend fun recordDownload(wallpaperId: String, uriString: String, sizeBytes: Long) {
        dao.insertDownload(
            DownloadEntity(
                wallpaperId = wallpaperId,
                savedUri = uriString,
                sizeBytes = sizeBytes,
            )
        )
    }

    suspend fun removeDownloadRecord(wallpaperId: String) {
        dao.deleteDownload(wallpaperId)
    }
}
