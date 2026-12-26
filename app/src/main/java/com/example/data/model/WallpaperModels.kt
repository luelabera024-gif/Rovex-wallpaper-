package com.example.data.model

import androidx.annotation.DrawableRes
import androidx.compose.runtime.Immutable

enum class WallpaperCategory(
    val id: String,
    val label: String,
    val tagline: String,
    val accentHex: Long,
    val secondaryHex: Long,
) {
    ALL(
        id = "all",
        label = "All",
        tagline = "Complete offline 4K collection",
        accentHex = 0xFF2979FF,
        secondaryHex = 0xFF00D1FF,
    ),
    NATURE(
        id = "nature",
        label = "Nature",
        tagline = "Alpine peaks, auroras & ocean dusk",
        accentHex = 0xFF1CC8EE,
        secondaryHex = 0xFF0A4D7C,
    ),
    CARS(
        id = "cars",
        label = "Cars",
        tagline = "Hypercars, night drift & carbon aero",
        accentHex = 0xFF2E82FF,
        secondaryHex = 0xFF00E5FF,
    ),
    LUXURY(
        id = "luxury",
        label = "Luxury",
        tagline = "Obsidian marble, silk & brushed gold",
        accentHex = 0xFF5FA8FF,
        secondaryHex = 0xFFD9B26F,
    ),
    TECHNOLOGY(
        id = "technology",
        label = "Technology",
        tagline = "Neural lattices, grids & cyber optics",
        accentHex = 0xFF00D1FF,
        secondaryHex = 0xFF4C6FFF,
    ),
    ABSTRACT(
        id = "abstract",
        label = "Abstract",
        tagline = "Liquid ribbons, prisms & deep glass",
        accentHex = 0xFF5E7CFF,
        secondaryHex = 0xFF00C2FF,
    ),
    AMOLED(
        id = "amoled",
        label = "AMOLED",
        tagline = "True #000000 black battery savers",
        accentHex = 0xFF00B8FF,
        secondaryHex = 0xFF1A5CFF,
    );

    companion object {
        val browsable: List<WallpaperCategory> = listOf(
            NATURE, CARS, LUXURY, TECHNOLOGY, ABSTRACT, AMOLED,
        )

        val filterChips: List<WallpaperCategory> = listOf(
            ALL, NATURE, CARS, LUXURY, TECHNOLOGY, ABSTRACT, AMOLED,
        )
    }
}

enum class ResolutionTier(
    val label: String,
    val width: Int,
    val height: Int,
    val estimatedSizeMb: String,
) {
    UHD_4K(
        label = "4K UHD",
        width = 2160,
        height = 3840,
        estimatedSizeMb = "2.4 MB",
    ),
    HD_PLUS(
        label = "HD+",
        width = 1440,
        height = 2560,
        estimatedSizeMb = "1.3 MB",
    ),
}

enum class ArtworkStyle {
    ALPINE_HORIZON,
    OCEAN_AURORA,
    DESERT_DUNES,
    FOREST_MIST,
    HYPER_SPEED,
    CARBON_AERO,
    TUNNEL_WARP,
    OBSIDIAN_MARBLE,
    FACET_LUXURY,
    ROYAL_SILK,
    CYBER_GRID,
    NEURAL_MESH,
    FLUID_BLOOM,
    AMOLED_OPTIC,
}

enum class ApplyTarget(val label: String) {
    HOME("Home Screen"),
    LOCK("Lock Screen"),
    BOTH("Both Screens"),
}

@Immutable
data class WallpaperItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val category: WallpaperCategory,
    val resolution: ResolutionTier,
    val style: ArtworkStyle,
    val seed: Long,
    val baseColor: Long,
    val midColor: Long,
    val accentColor: Long,
    val highlightColor: Long,
    val tags: List<String>,
    @DrawableRes val bundledDrawableRes: Int? = null,
    val isFeatured: Boolean = false,
    val isAmoledTrueBlack: Boolean = false,
    val artist: String = "Rovix Studio",
) {
    val dimensionsLabel: String
        get() = "${resolution.width} × ${resolution.height}"

    val palette: List<Long>
        get() = listOf(baseColor, midColor, accentColor, highlightColor)

    fun matchesQuery(rawQuery: String): Boolean {
        val query = rawQuery.trim().lowercase()
        if (query.isEmpty()) return true
        if (title.lowercase().contains(query)) return true
        if (subtitle.lowercase().contains(query)) return true
        if (category.label.lowercase().contains(query)) return true
        if (resolution.label.lowercase().contains(query)) return true
        if (artist.lowercase().contains(query)) return true
        if (isAmoledTrueBlack && (query.contains("black") || query.contains("oled") || query.contains("dark"))) {
            return true
        }
        return tags.any { it.lowercase().contains(query) }
    }
}
