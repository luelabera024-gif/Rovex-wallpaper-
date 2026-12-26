package com.example

import com.example.data.catalog.WallpaperCatalog
import com.example.data.model.WallpaperCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun catalogHasExactly100UniqueWallpapersAcrossAllSixCategories() {
        val items = WallpaperCatalog.items
        assertEquals(100, items.size)
        assertEquals(100, items.map { it.id }.toSet().size)
        assertEquals(100, items.map { it.title }.toSet().size)

        WallpaperCategory.browsable.forEach { category ->
            val count = items.count { it.category == category }
            assertTrue("Expected wallpapers in $category", count >= 16)
        }
    }

    @Test
    fun searchMatchesCategoryTitleAndResolution() {
        val amoledMatches = WallpaperCatalog.items.filter { it.matchesQuery("amoled") }
        assertTrue(amoledMatches.size >= 16)

        val fourKMatches = WallpaperCatalog.items.filter { it.matchesQuery("4k") }
        assertTrue(fourKMatches.isNotEmpty())

        val carMatches = WallpaperCatalog.items.filter { it.matchesQuery("hypercar") }
        assertTrue(carMatches.isNotEmpty())
    }
}
