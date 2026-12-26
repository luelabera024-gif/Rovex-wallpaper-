package com.example.data.catalog

import com.example.R
import com.example.data.model.ArtworkStyle
import com.example.data.model.ResolutionTier
import com.example.data.model.WallpaperCategory
import com.example.data.model.WallpaperItem

/**
 * Curated offline library containing exactly 100 distinct HD+ and 4K UHD wallpapers
 * across Nature (17), Cars (17), Luxury (17), Technology (17), Abstract (16), and AMOLED (16).
 */
object WallpaperCatalog {

    val items: List<WallpaperItem> = buildList {
        // ============================================================
        // NATURE (17 wallpapers)
        // ============================================================
        add(
            WallpaperItem(
                id = "nat_01",
                title = "Sapphire Alpine Mirror",
                subtitle = "Blue hour glacier peaks & still lake",
                category = WallpaperCategory.NATURE,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.ALPINE_HORIZON,
                seed = 1001L,
                baseColor = 0xFF040B1A,
                midColor = 0xFF0B2A52,
                accentColor = 0xFF1CC8EE,
                highlightColor = 0xFFFFB284,
                tags = listOf("alpine", "mountains", "lake", "reflection", "blue hour", "nature", "snow", "twilight", "scenic"),
                bundledDrawableRes = R.drawable.img_hero_nature,
                isFeatured = true,
                artist = "Rovix Alpine Edition",
            )
        )
        add(
            WallpaperItem(
                id = "nat_02",
                title = "Nordic Aurora Fjord",
                subtitle = "Electric emerald & cobalt ribbons over sea",
                category = WallpaperCategory.NATURE,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.OCEAN_AURORA,
                seed = 1002L,
                baseColor = 0xFF020812,
                midColor = 0xFF07233B,
                accentColor = 0xFF00E5B8,
                highlightColor = 0xFF2979FF,
                tags = listOf("aurora", "northern lights", "fjord", "night", "sky", "blue", "green", "ocean"),
                isFeatured = true,
            )
        )
        add(
            WallpaperItem(
                id = "nat_03",
                title = "Midnight Sahara Dunes",
                subtitle = "Moonlit cobalt sand ridges under stars",
                category = WallpaperCategory.NATURE,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.DESERT_DUNES,
                seed = 1003L,
                baseColor = 0xFF040714,
                midColor = 0xFF102048,
                accentColor = 0xFF3E7BFA,
                highlightColor = 0xFF9AD9FF,
                tags = listOf("desert", "dunes", "moon", "sand", "night", "stars", "minimal", "blue"),
            )
        )
        add(
            WallpaperItem(
                id = "nat_04",
                title = "Glacier Silence",
                subtitle = "Frozen ridges & arctic mist",
                category = WallpaperCategory.NATURE,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.ALPINE_HORIZON,
                seed = 1004L,
                baseColor = 0xFF030A18,
                midColor = 0xFF0F2D4A,
                accentColor = 0xFF42C5FF,
                highlightColor = 0xFFD9F3FF,
                tags = listOf("glacier", "ice", "cold", "winter", "mountains", "arctic", "blue"),
            )
        )
        add(
            WallpaperItem(
                id = "nat_05",
                title = "Whispering Pine Mist",
                subtitle = "Volumetric fog weaving through dark conifers",
                category = WallpaperCategory.NATURE,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.FOREST_MIST,
                seed = 1005L,
                baseColor = 0xFF030811,
                midColor = 0xFF0B2335,
                accentColor = 0xFF1F7FA6,
                highlightColor = 0xFF8BE2FF,
                tags = listOf("forest", "pine", "trees", "fog", "mist", "moody", "calm"),
            )
        )
        add(
            WallpaperItem(
                id = "nat_06",
                title = "Cobalt Horizon Storm",
                subtitle = "Thunderhead glow above dark ocean swells",
                category = WallpaperCategory.NATURE,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.OCEAN_AURORA,
                seed = 1006L,
                baseColor = 0xFF02060E,
                midColor = 0xFF0A1D3D,
                accentColor = 0xFF2979FF,
                highlightColor = 0xFF80D8FF,
                tags = listOf("storm", "ocean", "waves", "clouds", "dramatic", "dark blue"),
            )
        )
        add(
            WallpaperItem(
                id = "nat_07",
                title = "Amber Dusk Ridge",
                subtitle = "Last warm ray slicing midnight peaks",
                category = WallpaperCategory.NATURE,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.ALPINE_HORIZON,
                seed = 1007L,
                baseColor = 0xFF060916,
                midColor = 0xFF1B2344,
                accentColor = 0xFF4A78D6,
                highlightColor = 0xFFFF9F68,
                tags = listOf("sunset", "dusk", "mountain", "amber", "blue", "horizon"),
            )
        )
        add(
            WallpaperItem(
                id = "nat_08",
                title = "Silver Moon Dunes",
                subtitle = "Crisp nocturnal waves of windswept silica",
                category = WallpaperCategory.NATURE,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.DESERT_DUNES,
                seed = 1008L,
                baseColor = 0xFF02050D,
                midColor = 0xFF101B33,
                accentColor = 0xFF5D89BA,
                highlightColor = 0xFFE1F0FF,
                tags = listOf("moonlight", "desert", "silver", "minimal", "calm", "sand"),
            )
        )
        add(
            WallpaperItem(
                id = "nat_09",
                title = "Bioluminescent Cove",
                subtitle = "Electric cyan tide lighting midnight cliffs",
                category = WallpaperCategory.NATURE,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.OCEAN_AURORA,
                seed = 1009L,
                baseColor = 0xFF01060F,
                midColor = 0xFF052038,
                accentColor = 0xFF00F0FF,
                highlightColor = 0xFF7CE8FF,
                tags = listOf("bioluminescent", "beach", "cyan", "glow", "sea", "night"),
            )
        )
        add(
            WallpaperItem(
                id = "nat_10",
                title = "Deep Taiga Twilight",
                subtitle = "Blue silhouettes & glowing firefly drift",
                category = WallpaperCategory.NATURE,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.FOREST_MIST,
                seed = 1010L,
                baseColor = 0xFF030712,
                midColor = 0xFF0E203C,
                accentColor = 0xFF3474C9,
                highlightColor = 0xFF91D5FF,
                tags = listOf("taiga", "forest", "fireflies", "twilight", "blue", "nature"),
            )
        )
        add(
            WallpaperItem(
                id = "nat_11",
                title = "Indigo Summit Trail",
                subtitle = "High-altitude ridgeline under crisp stars",
                category = WallpaperCategory.NATURE,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.ALPINE_HORIZON,
                seed = 1011L,
                baseColor = 0xFF040514,
                midColor = 0xFF151E4B,
                accentColor = 0xFF5674FF,
                highlightColor = 0xFFC2D4FF,
                tags = listOf("summit", "indigo", "stars", "ridge", "alps", "night"),
            )
        )
        add(
            WallpaperItem(
                id = "nat_12",
                title = "Emerald Borealis Valley",
                subtitle = "Curved northern glow above frozen pines",
                category = WallpaperCategory.NATURE,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.FOREST_MIST,
                seed = 1012L,
                baseColor = 0xFF010A0F,
                midColor = 0xFF072B33,
                accentColor = 0xFF00DCA8,
                highlightColor = 0xFF83F2FF,
                tags = listOf("borealis", "emerald", "forest", "winter", "aurora"),
            )
        )
        add(
            WallpaperItem(
                id = "nat_13",
                title = "Obsidian Canyon Dusk",
                subtitle = "Layered sandstone bathed in steel blue",
                category = WallpaperCategory.NATURE,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.DESERT_DUNES,
                seed = 1013L,
                baseColor = 0xFF070712,
                midColor = 0xFF1E223D,
                accentColor = 0xFF5072C4,
                highlightColor = 0xFFFFBA8C,
                tags = listOf("canyon", "desert", "dusk", "rocks", "warm", "blue"),
            )
        )
        add(
            WallpaperItem(
                id = "nat_14",
                title = "Polar Dawn Reflection",
                subtitle = "Icebergs mirrored in glass-still arctic water",
                category = WallpaperCategory.NATURE,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.ALPINE_HORIZON,
                seed = 1014L,
                baseColor = 0xFF020B17,
                midColor = 0xFF0B3554,
                accentColor = 0xFF3FD5FF,
                highlightColor = 0xFFFFFFFF,
                tags = listOf("polar", "dawn", "ice", "reflection", "clean", "bright"),
            )
        )
        add(
            WallpaperItem(
                id = "nat_15",
                title = "Violet Sky Tundra",
                subtitle = "Sub-arctic twilight sweeping across dark sea",
                category = WallpaperCategory.NATURE,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.OCEAN_AURORA,
                seed = 1015L,
                baseColor = 0xFF060414,
                midColor = 0xFF1D1748,
                accentColor = 0xFF5E6BFF,
                highlightColor = 0xFF7CE8FF,
                tags = listOf("tundra", "violet", "blue", "sky", "night", "aurora"),
            )
        )
        add(
            WallpaperItem(
                id = "nat_16",
                title = "Moonshadow Cedar",
                subtitle = "Quiet mountain grove framed in midnight haze",
                category = WallpaperCategory.NATURE,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.FOREST_MIST,
                seed = 1016L,
                baseColor = 0xFF02060F,
                midColor = 0xFF0C1A30,
                accentColor = 0xFF2B6CB0,
                highlightColor = 0xFF9AC8F5,
                tags = listOf("cedar", "moon", "forest", "dark", "peaceful"),
            )
        )
        add(
            WallpaperItem(
                id = "nat_17",
                title = "Blue Mirage Oasis",
                subtitle = "Silk-smooth dunes meeting indigo dawn",
                category = WallpaperCategory.NATURE,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.DESERT_DUNES,
                seed = 1017L,
                baseColor = 0xFF010814,
                midColor = 0xFF0C2B54,
                accentColor = 0xFF00B4FF,
                highlightColor = 0xFFA2E8FF,
                tags = listOf("mirage", "oasis", "dunes", "blue", "dawn", "minimal"),
            )
        )

        // ============================================================
        // CARS (17 wallpapers)
        // ============================================================
        add(
            WallpaperItem(
                id = "car_01",
                title = "Obsidian Apex Hypercar",
                subtitle = "Rain-slick street & electric blue blades",
                category = WallpaperCategory.CARS,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.HYPER_SPEED,
                seed = 2001L,
                baseColor = 0xFF030710,
                midColor = 0xFF0A1D3D,
                accentColor = 0xFF2979FF,
                highlightColor = 0xFF00E5FF,
                tags = listOf("hypercar", "supercar", "car", "black", "blue", "rain", "night", "led", "luxury"),
                bundledDrawableRes = R.drawable.img_hero_cars,
                isFeatured = true,
                artist = "Rovix Motorsport",
            )
        )
        add(
            WallpaperItem(
                id = "car_02",
                title = "Midnight Autobahn Pulse",
                subtitle = "Long-exposure cobalt beams at 300 km/h",
                category = WallpaperCategory.CARS,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.HYPER_SPEED,
                seed = 2002L,
                baseColor = 0xFF02040C,
                midColor = 0xFF0A193B,
                accentColor = 0xFF00C2FF,
                highlightColor = 0xFFE3F7FF,
                tags = listOf("autobahn", "speed", "headlights", "night", "drift", "car"),
                isFeatured = true,
            )
        )
        add(
            WallpaperItem(
                id = "car_03",
                title = "Forged Carbon Aero",
                subtitle = "Diagonal weave catching electric rim light",
                category = WallpaperCategory.CARS,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.CARBON_AERO,
                seed = 2003L,
                baseColor = 0xFF04060B,
                midColor = 0xFF0D1422,
                accentColor = 0xFF2979FF,
                highlightColor = 0xFF7DD8FF,
                tags = listOf("carbon", "fiber", "aero", "texture", "racing", "dark"),
            )
        )
        add(
            WallpaperItem(
                id = "car_04",
                title = "Velocity Tunnel Warp",
                subtitle = "Infinite illuminated expressway rings",
                category = WallpaperCategory.CARS,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.TUNNEL_WARP,
                seed = 2004L,
                baseColor = 0xFF02040B,
                midColor = 0xFF0A1B45,
                accentColor = 0xFF00D1FF,
                highlightColor = 0xFFFFFFFF,
                tags = listOf("tunnel", "warp", "speed", "neon", "drive", "car"),
            )
        )
        add(
            WallpaperItem(
                id = "car_05",
                title = "Phantom Coupe Silhouette",
                subtitle = "Sculpted low profile under sapphire studio arc",
                category = WallpaperCategory.CARS,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.HYPER_SPEED,
                seed = 2005L,
                baseColor = 0xFF03050C,
                midColor = 0xFF101C36,
                accentColor = 0xFF3E7BFF,
                highlightColor = 0xFFA6D8FF,
                tags = listOf("coupe", "silhouette", "studio", "black", "blue", "car"),
            )
        )
        add(
            WallpaperItem(
                id = "car_06",
                title = "Crimson Brake Glow",
                subtitle = "Dark track tarmac with sapphire & red trails",
                category = WallpaperCategory.CARS,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.TUNNEL_WARP,
                seed = 2006L,
                baseColor = 0xFF06030A,
                midColor = 0xFF1B1026,
                accentColor = 0xFFFF3864,
                highlightColor = 0xFF2979FF,
                tags = listOf("taillight", "brake", "red", "track", "racing", "night"),
            )
        )
        add(
            WallpaperItem(
                id = "car_07",
                title = "Titanium Turbine Blade",
                subtitle = "Machined wheel geometry in cold studio light",
                category = WallpaperCategory.CARS,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.CARBON_AERO,
                seed = 2007L,
                baseColor = 0xFF05080F,
                midColor = 0xFF132033,
                accentColor = 0xFF60A5FA,
                highlightColor = 0xFFE2EFFF,
                tags = listOf("titanium", "wheel", "rim", "metal", "car", "dark"),
            )
        )
        add(
            WallpaperItem(
                id = "car_08",
                title = "Neon Tokyo Drift",
                subtitle = "Rain-soaked expressway curves at midnight",
                category = WallpaperCategory.CARS,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.HYPER_SPEED,
                seed = 2008L,
                baseColor = 0xFF030512,
                midColor = 0xFF0F1A48,
                accentColor = 0xFF00E5FF,
                highlightColor = 0xFFFF5CA8,
                tags = listOf("tokyo", "drift", "jdm", "neon", "rain", "street"),
            )
        )
        add(
            WallpaperItem(
                id = "car_09",
                title = "Monolith GT Track",
                subtitle = "Carbon diffuser & precision blue diffuser strip",
                category = WallpaperCategory.CARS,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.CARBON_AERO,
                seed = 2009L,
                baseColor = 0xFF020408,
                midColor = 0xFF0C1524,
                accentColor = 0xFF1D6DFF,
                highlightColor = 0xFF69F0FF,
                tags = listOf("gt", "track", "carbon", "wing", "racing"),
            )
        )
        add(
            WallpaperItem(
                id = "car_10",
                title = "Electric Hyper Loop",
                subtitle = "Futuristic EV light tunnel streaking blue",
                category = WallpaperCategory.CARS,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.TUNNEL_WARP,
                seed = 2010L,
                baseColor = 0xFF01050E,
                midColor = 0xFF08244A,
                accentColor = 0xFF00E0FF,
                highlightColor = 0xFFB8F5FF,
                tags = listOf("electric", "ev", "futuristic", "tunnel", "speed"),
            )
        )
        add(
            WallpaperItem(
                id = "car_11",
                title = "Stealth V12 Horizon",
                subtitle = "Widebody night cruiser facing coastal mist",
                category = WallpaperCategory.CARS,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.HYPER_SPEED,
                seed = 2011L,
                baseColor = 0xFF04060D,
                midColor = 0xFF141E36,
                accentColor = 0xFF4785FF,
                highlightColor = 0xFFD0E7FF,
                tags = listOf("v12", "stealth", "widebody", "dark", "luxury car"),
            )
        )
        add(
            WallpaperItem(
                id = "car_12",
                title = "Kevlar Blue Weave",
                subtitle = "Micro-etched racing chassis macro surface",
                category = WallpaperCategory.CARS,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.CARBON_AERO,
                seed = 2012L,
                baseColor = 0xFF020714,
                midColor = 0xFF0A2454,
                accentColor = 0xFF2B7FFF,
                highlightColor = 0xFF9EE4FF,
                tags = listOf("kevlar", "blue", "carbon", "macro", "texture"),
            )
        )
        add(
            WallpaperItem(
                id = "car_13",
                title = "Afterburner Exit",
                subtitle = "Glowing twin velocity vortex in night garage",
                category = WallpaperCategory.CARS,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.TUNNEL_WARP,
                seed = 2013L,
                baseColor = 0xFF020409,
                midColor = 0xFF0D1D3D,
                accentColor = 0xFF3391FF,
                highlightColor = 0xFFFFB547,
                tags = listOf("exhaust", "afterburner", "amber", "blue", "garage"),
            )
        )
        add(
            WallpaperItem(
                id = "car_14",
                title = "Circuit Apex Blue",
                subtitle = "Sweeping raceway kerb & motion light lines",
                category = WallpaperCategory.CARS,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.HYPER_SPEED,
                seed = 2014L,
                baseColor = 0xFF02060E,
                midColor = 0xFF0B254A,
                accentColor = 0xFF1AA7FF,
                highlightColor = 0xFF96EAFF,
                tags = listOf("circuit", "apex", "f1", "motorsport", "blue"),
            )
        )
        add(
            WallpaperItem(
                id = "car_15",
                title = "Brushed Alloy Louver",
                subtitle = "Sculpted intake slats under crisp rim gleam",
                category = WallpaperCategory.CARS,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.CARBON_AERO,
                seed = 2015L,
                baseColor = 0xFF060912,
                midColor = 0xFF182438,
                accentColor = 0xFF6B8FB8,
                highlightColor = 0xFFF0F6FF,
                tags = listOf("alloy", "metal", "intake", "minimal", "car"),
            )
        )
        add(
            WallpaperItem(
                id = "car_16",
                title = "Hyperdrive Overpass",
                subtitle = "Elevated midnight highway dissolving into light",
                category = WallpaperCategory.CARS,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.TUNNEL_WARP,
                seed = 2016L,
                baseColor = 0xFF030510,
                midColor = 0xFF0C204C,
                accentColor = 0xFF00C2FF,
                highlightColor = 0xFF7DF4FF,
                tags = listOf("overpass", "highway", "night", "city", "car"),
            )
        )
        add(
            WallpaperItem(
                id = "car_17",
                title = "Frost Matte Roadster",
                subtitle = "Low open-top aero form over midnight tarmac",
                category = WallpaperCategory.CARS,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.HYPER_SPEED,
                seed = 2017L,
                baseColor = 0xFF020710,
                midColor = 0xFF0F2640,
                accentColor = 0xFF4AD5FF,
                highlightColor = 0xFFFFFFFF,
                tags = listOf("roadster", "matte", "supercar", "ice", "blue"),
            )
        )

        // ============================================================
        // LUXURY (17 wallpapers)
        // ============================================================
        add(
            WallpaperItem(
                id = "lux_01",
                title = "Obsidian Sapphire Marble",
                subtitle = "Sculptural dark stone with cobalt mineral veins",
                category = WallpaperCategory.LUXURY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.OBSIDIAN_MARBLE,
                seed = 3001L,
                baseColor = 0xFF040710,
                midColor = 0xFF0E1D3B,
                accentColor = 0xFF2979FF,
                highlightColor = 0xFFE3C89A,
                tags = listOf("marble", "obsidian", "luxury", "stone", "architecture", "gold", "blue", "elegant"),
                bundledDrawableRes = R.drawable.img_hero_luxury,
                isFeatured = true,
                artist = "Rovix Atelier",
            )
        )
        add(
            WallpaperItem(
                id = "lux_02",
                title = "Champagne Gold Obsidian",
                subtitle = "Molten brass fissures etched into black basalt",
                category = WallpaperCategory.LUXURY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.OBSIDIAN_MARBLE,
                seed = 3002L,
                baseColor = 0xFF050508,
                midColor = 0xFF141824,
                accentColor = 0xFFD9B26F,
                highlightColor = 0xFFFFE6B8,
                tags = listOf("gold", "black", "marble", "luxury", "premium", "elegant"),
                isFeatured = true,
            )
        )
        add(
            WallpaperItem(
                id = "lux_03",
                title = "Royal Sapphire Silk",
                subtitle = "Fluid satin drapery with metallic sheen",
                category = WallpaperCategory.LUXURY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.ROYAL_SILK,
                seed = 3003L,
                baseColor = 0xFF020614,
                midColor = 0xFF0A245C,
                accentColor = 0xFF2979FF,
                highlightColor = 0xFF9EE4FF,
                tags = listOf("silk", "royal", "blue", "satin", "luxury", "smooth"),
            )
        )
        add(
            WallpaperItem(
                id = "lux_04",
                title = "Faceted Onyx Diamond",
                subtitle = "Architectural prism cuts reflecting blue ice",
                category = WallpaperCategory.LUXURY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.FACET_LUXURY,
                seed = 3004L,
                baseColor = 0xFF03050C,
                midColor = 0xFF111D36,
                accentColor = 0xFF3E7BFF,
                highlightColor = 0xFFD6EAFF,
                tags = listOf("diamond", "onyx", "crystal", "facets", "geometric", "luxury"),
            )
        )
        add(
            WallpaperItem(
                id = "lux_05",
                title = "Midnight Platinum Wave",
                subtitle = "Brushed silver silk folding into pure shadow",
                category = WallpaperCategory.LUXURY,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.ROYAL_SILK,
                seed = 3005L,
                baseColor = 0xFF04060C,
                midColor = 0xFF1A2233,
                accentColor = 0xFF7B93BA,
                highlightColor = 0xFFF2F6FF,
                tags = listOf("platinum", "silver", "silk", "minimal", "luxury"),
            )
        )
        add(
            WallpaperItem(
                id = "lux_06",
                title = "Blue Quartz Vein",
                subtitle = "Rare polished slab inlaid with electric azure",
                category = WallpaperCategory.LUXURY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.OBSIDIAN_MARBLE,
                seed = 3006L,
                baseColor = 0xFF020814,
                midColor = 0xFF0C2652,
                accentColor = 0xFF00C2FF,
                highlightColor = 0xFFC7F4FF,
                tags = listOf("quartz", "stone", "marble", "azure", "luxury"),
            )
        )
        add(
            WallpaperItem(
                id = "lux_07",
                title = "Monolith Gold Facets",
                subtitle = "Champagne bronze light across dark monoliths",
                category = WallpaperCategory.LUXURY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.FACET_LUXURY,
                seed = 3007L,
                baseColor = 0xFF06060B,
                midColor = 0xFF171A29,
                accentColor = 0xFFCBA052,
                highlightColor = 0xFFFFE5A8,
                tags = listOf("bronze", "gold", "architectural", "facets", "luxury"),
            )
        )
        add(
            WallpaperItem(
                id = "lux_08",
                title = "Black Pearl Drape",
                subtitle = "Iridescent obsidian folds bathed in cool mist",
                category = WallpaperCategory.LUXURY,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.ROYAL_SILK,
                seed = 3008L,
                baseColor = 0xFF020408,
                midColor = 0xFF0D1729,
                accentColor = 0xFF3A6FA8,
                highlightColor = 0xFFB8DAFF,
                tags = listOf("pearl", "dark", "silk", "velvet", "minimal"),
            )
        )
        add(
            WallpaperItem(
                id = "lux_09",
                title = "Cobalt Marble Atrium",
                subtitle = "Polished gallery stone lit by sharp blue seams",
                category = WallpaperCategory.LUXURY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.OBSIDIAN_MARBLE,
                seed = 3009L,
                baseColor = 0xFF03060E,
                midColor = 0xFF0D1B38,
                accentColor = 0xFF2E6EFF,
                highlightColor = 0xFF8CD9FF,
                tags = listOf("atrium", "cobalt", "marble", "interior", "luxury"),
            )
        )
        add(
            WallpaperItem(
                id = "lux_10",
                title = "Crown Sapphire Prism",
                subtitle = "High-clarity gem geometry on midnight velvet",
                category = WallpaperCategory.LUXURY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.FACET_LUXURY,
                seed = 3010L,
                baseColor = 0xFF020512,
                midColor = 0xFF092254,
                accentColor = 0xFF00B8FF,
                highlightColor = 0xFFE3F7FF,
                tags = listOf("crown", "sapphire", "gem", "prism", "luxury"),
            )
        )
        add(
            WallpaperItem(
                id = "lux_11",
                title = "Velvet Gold Horizon",
                subtitle = "Warm gilt silk sweeping over deep navy dark",
                category = WallpaperCategory.LUXURY,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.ROYAL_SILK,
                seed = 3011L,
                baseColor = 0xFF050712,
                midColor = 0xFF141D36,
                accentColor = 0xFFD4AA5F,
                highlightColor = 0xFFFFEAB8,
                tags = listOf("velvet", "gold", "navy", "silk", "classy"),
            )
        )
        add(
            WallpaperItem(
                id = "lux_12",
                title = "Slate Silver Fracture",
                subtitle = "Cool volcanic slate split by silver seams",
                category = WallpaperCategory.LUXURY,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.OBSIDIAN_MARBLE,
                seed = 3012L,
                baseColor = 0xFF05070B,
                midColor = 0xFF161D2B,
                accentColor = 0xFF7D95B5,
                highlightColor = 0xFFEDF3FA,
                tags = listOf("slate", "silver", "marble", "minimal", "modern"),
            )
        )
        add(
            WallpaperItem(
                id = "lux_13",
                title = "Gilded Glass Lattice",
                subtitle = "Beveled skyscraper glass reflecting dusk blue",
                category = WallpaperCategory.LUXURY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.FACET_LUXURY,
                seed = 3013L,
                baseColor = 0xFF030711,
                midColor = 0xFF10203B,
                accentColor = 0xFF5FA8FF,
                highlightColor = 0xFFE3C184,
                tags = listOf("glass", "penthouse", "architecture", "luxury", "gold"),
            )
        )
        add(
            WallpaperItem(
                id = "lux_14",
                title = "Imperial Indigo Linen",
                subtitle = "Sculpted textile waves in deep midnight blue",
                category = WallpaperCategory.LUXURY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.ROYAL_SILK,
                seed = 3014L,
                baseColor = 0xFF040514,
                midColor = 0xFF161B4A,
                accentColor = 0xFF4F6DFF,
                highlightColor = 0xFFB8C9FF,
                tags = listOf("imperial", "indigo", "silk", "luxury", "rich"),
            )
        )
        add(
            WallpaperItem(
                id = "lux_15",
                title = "Noir Rose Quartz",
                subtitle = "Deep charcoal stone veined with cool blush ice",
                category = WallpaperCategory.LUXURY,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.OBSIDIAN_MARBLE,
                seed = 3015L,
                baseColor = 0xFF06050D,
                midColor = 0xFF1C182E,
                accentColor = 0xFF8AA8E0,
                highlightColor = 0xFFF2CED8,
                tags = listOf("noir", "quartz", "marble", "editorial", "luxury"),
            )
        )
        add(
            WallpaperItem(
                id = "lux_16",
                title = "Titanium Crown Grid",
                subtitle = "Refined matte facets with electric rim highlights",
                category = WallpaperCategory.LUXURY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.FACET_LUXURY,
                seed = 3016L,
                baseColor = 0xFF02040A,
                midColor = 0xFF0E1A30,
                accentColor = 0xFF2979FF,
                highlightColor = 0xFFFFFFFF,
                tags = listOf("titanium", "minimal", "luxury", "geometric", "dark"),
            )
        )
        add(
            WallpaperItem(
                id = "lux_17",
                title = "Arctic Satin Cascade",
                subtitle = "Crisp glacier blue silk ribbon in dark air",
                category = WallpaperCategory.LUXURY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.ROYAL_SILK,
                seed = 3017L,
                baseColor = 0xFF020814,
                midColor = 0xFF0B2C52,
                accentColor = 0xFF00D1FF,
                highlightColor = 0xFFEAFBFF,
                tags = listOf("arctic", "satin", "cyan", "luxury", "silk"),
            )
        )

        // ============================================================
        // TECHNOLOGY (17 wallpapers)
        // ============================================================
        add(
            WallpaperItem(
                id = "tec_01",
                title = "Quantum Neural Lattice",
                subtitle = "Interconnected glowing synaptic constellation",
                category = WallpaperCategory.TECHNOLOGY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.NEURAL_MESH,
                seed = 4001L,
                baseColor = 0xFF020612,
                midColor = 0xFF082047,
                accentColor = 0xFF00D1FF,
                highlightColor = 0xFF91F0FF,
                tags = listOf("neural", "ai", "quantum", "nodes", "network", "tech", "blue", "cyber"),
                isFeatured = true,
            )
        )
        add(
            WallpaperItem(
                id = "tec_02",
                title = "Cyber Horizon Grid",
                subtitle = "Perspective wireframe plain & holographic ring",
                category = WallpaperCategory.TECHNOLOGY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.CYBER_GRID,
                seed = 4002L,
                baseColor = 0xFF02040D,
                midColor = 0xFF0B1C48,
                accentColor = 0xFF2979FF,
                highlightColor = 0xFF00F0FF,
                tags = listOf("grid", "cyber", "synth", "horizon", "futuristic", "tech", "blue"),
            )
        )
        add(
            WallpaperItem(
                id = "tec_03",
                title = "Silicon Core Matrix",
                subtitle = "Precision microchip pathways pulsing azure",
                category = WallpaperCategory.TECHNOLOGY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.CYBER_GRID,
                seed = 4003L,
                baseColor = 0xFF01050D,
                midColor = 0xFF08223D,
                accentColor = 0xFF00E5FF,
                highlightColor = 0xFFD9FBFF,
                tags = listOf("silicon", "chip", "cpu", "matrix", "circuit", "tech"),
            )
        )
        add(
            WallpaperItem(
                id = "tec_04",
                title = "Orbital Data Mesh",
                subtitle = "Satellite telemetry arcs across midnight void",
                category = WallpaperCategory.TECHNOLOGY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.NEURAL_MESH,
                seed = 4004L,
                baseColor = 0xFF02050F,
                midColor = 0xFF0D204A,
                accentColor = 0xFF3E7BFF,
                highlightColor = 0xFFA6D8FF,
                tags = listOf("orbital", "data", "satellite", "space", "network", "tech"),
            )
        )
        add(
            WallpaperItem(
                id = "tec_05",
                title = "Fiber Optic Bloom",
                subtitle = "Luminous glass light streams converging sharply",
                category = WallpaperCategory.TECHNOLOGY,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.TUNNEL_WARP,
                seed = 4005L,
                baseColor = 0xFF020612,
                midColor = 0xFF0A2454,
                accentColor = 0xFF00D1FF,
                highlightColor = 0xFFFFFFFF,
                tags = listOf("fiber", "optic", "light", "stream", "network", "blue"),
            )
        )
        add(
            WallpaperItem(
                id = "tec_06",
                title = "Cryo Circuit Pulse",
                subtitle = "Superconducting indigo traces on matte black",
                category = WallpaperCategory.TECHNOLOGY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.CYBER_GRID,
                seed = 4006L,
                baseColor = 0xFF030412,
                midColor = 0xFF14184A,
                accentColor = 0xFF5D78FF,
                highlightColor = 0xFF7CE8FF,
                tags = listOf("cryo", "circuit", "indigo", "future", "tech"),
            )
        )
        add(
            WallpaperItem(
                id = "tec_07",
                title = "Zero-G Vault Core",
                subtitle = "Central hologram halo with orbit nodes",
                category = WallpaperCategory.TECHNOLOGY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.NEURAL_MESH,
                seed = 4007L,
                baseColor = 0xFF020810,
                midColor = 0xFF082D42,
                accentColor = 0xFF00F0C8,
                highlightColor = 0xFF00B8FF,
                tags = listOf("vault", "core", "security", "hologram", "tech"),
            )
        )
        add(
            WallpaperItem(
                id = "tec_08",
                title = "Laser Prism Telemetry",
                subtitle = "Angular vector grids under crisp blue scanlines",
                category = WallpaperCategory.TECHNOLOGY,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.CYBER_GRID,
                seed = 4008L,
                baseColor = 0xFF02050D,
                midColor = 0xFF0B1F3A,
                accentColor = 0xFF2979FF,
                highlightColor = 0xFF8CD9FF,
                tags = listOf("laser", "prism", "telemetry", "grid", "hud"),
            )
        )
        add(
            WallpaperItem(
                id = "tec_09",
                title = "Blockchain Hex Web",
                subtitle = "Verified luminous links floating in deep blue",
                category = WallpaperCategory.TECHNOLOGY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.NEURAL_MESH,
                seed = 4009L,
                baseColor = 0xFF02050E,
                midColor = 0xFF0B1E42,
                accentColor = 0xFF3385FF,
                highlightColor = 0xFF8AE6FF,
                tags = listOf("crypto", "hex", "web", "nodes", "digital"),
            )
        )
        add(
            WallpaperItem(
                id = "tec_10",
                title = "Dark Terminal Wave",
                subtitle = "Monospace energy horizon for coder setups",
                category = WallpaperCategory.TECHNOLOGY,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.CYBER_GRID,
                seed = 4010L,
                baseColor = 0xFF010409,
                midColor = 0xFF091B33,
                accentColor = 0xFF1DB9FF,
                highlightColor = 0xFF6CF2C2,
                tags = listOf("terminal", "code", "developer", "dark", "minimal"),
            )
        )
        add(
            WallpaperItem(
                id = "tec_11",
                title = "Synapse Arc Field",
                subtitle = "High-voltage sapphire links sparking outward",
                category = WallpaperCategory.TECHNOLOGY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.NEURAL_MESH,
                seed = 4011L,
                baseColor = 0xFF030514,
                midColor = 0xFF102052,
                accentColor = 0xFF5674FF,
                highlightColor = 0xFF00E5FF,
                tags = listOf("synapse", "spark", "brain", "ai", "blue"),
            )
        )
        add(
            WallpaperItem(
                id = "tec_12",
                title = "Nanotech Glass Sphere",
                subtitle = "Refracting data particles inside dark shell",
                category = WallpaperCategory.TECHNOLOGY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.FLUID_BLOOM,
                seed = 4012L,
                baseColor = 0xFF020612,
                midColor = 0xFF0B254F,
                accentColor = 0xFF00C2FF,
                highlightColor = 0xFFD9F7FF,
                tags = listOf("nanotech", "sphere", "3d", "glass", "tech"),
            )
        )
        add(
            WallpaperItem(
                id = "tec_13",
                title = "Hyper Grid Dawn",
                subtitle = "Cobalt lattice rising toward ice-blue zenith",
                category = WallpaperCategory.TECHNOLOGY,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.CYBER_GRID,
                seed = 4013L,
                baseColor = 0xFF02040C,
                midColor = 0xFF0A2457,
                accentColor = 0xFF2979FF,
                highlightColor = 0xFFB0EEFF,
                tags = listOf("hyper", "grid", "dawn", "futuristic", "scifi"),
            )
        )
        add(
            WallpaperItem(
                id = "tec_14",
                title = "Radar Echo Rings",
                subtitle = "Concentric cyan pulses in tactical midnight",
                category = WallpaperCategory.TECHNOLOGY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.AMOLED_OPTIC,
                seed = 4014L,
                baseColor = 0xFF000208,
                midColor = 0xFF05182E,
                accentColor = 0xFF00E0FF,
                highlightColor = 0xFF9DF4FF,
                tags = listOf("radar", "rings", "sonar", "cyan", "tech"),
            )
        )
        add(
            WallpaperItem(
                id = "tec_15",
                title = "Photon Router Array",
                subtitle = "Crisp angled beams inside dark server vault",
                category = WallpaperCategory.TECHNOLOGY,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.CARBON_AERO,
                seed = 4015L,
                baseColor = 0xFF03060E,
                midColor = 0xFF0E203C,
                accentColor = 0xFF2980FF,
                highlightColor = 0xFF8BE2FF,
                tags = listOf("server", "photon", "hardware", "minimal", "blue"),
            )
        )
        add(
            WallpaperItem(
                id = "tec_16",
                title = "Cloud Atlas Nodes",
                subtitle = "Global mesh constellation lit in ice blue",
                category = WallpaperCategory.TECHNOLOGY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.NEURAL_MESH,
                seed = 4016L,
                baseColor = 0xFF020612,
                midColor = 0xFF09234A,
                accentColor = 0xFF00B4FF,
                highlightColor = 0xFFE3F7FF,
                tags = listOf("cloud", "atlas", "global", "mesh", "network"),
            )
        )
        add(
            WallpaperItem(
                id = "tec_17",
                title = "Synthwave Blue Core",
                subtitle = "Infinite horizon grid under glowing cyan sun",
                category = WallpaperCategory.TECHNOLOGY,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.CYBER_GRID,
                seed = 4017L,
                baseColor = 0xFF02030C,
                midColor = 0xFF0F1B52,
                accentColor = 0xFF00E5FF,
                highlightColor = 0xFF7B8BFF,
                tags = listOf("synthwave", "retro", "grid", "cyan", "tech"),
            )
        )

        // ============================================================
        // ABSTRACT (16 wallpapers)
        // ============================================================
        add(
            WallpaperItem(
                id = "abs_01",
                title = "Liquid Cobalt Flow",
                subtitle = "Fluid chromatic glass blooming in obsidian air",
                category = WallpaperCategory.ABSTRACT,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.FLUID_BLOOM,
                seed = 5001L,
                baseColor = 0xFF020512,
                midColor = 0xFF0C2661,
                accentColor = 0xFF2979FF,
                highlightColor = 0xFF00E5FF,
                tags = listOf("fluid", "liquid", "abstract", "cobalt", "flow", "blue", "modern"),
                isFeatured = true,
            )
        )
        add(
            WallpaperItem(
                id = "abs_02",
                title = "Prismatic Silk Vortex",
                subtitle = "Sweeping layered curves of sapphire & ice",
                category = WallpaperCategory.ABSTRACT,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.ROYAL_SILK,
                seed = 5002L,
                baseColor = 0xFF030514,
                midColor = 0xFF142159,
                accentColor = 0xFF4F7BFF,
                highlightColor = 0xFF8EF0FF,
                tags = listOf("prism", "silk", "vortex", "curves", "abstract", "blue"),
            )
        )
        add(
            WallpaperItem(
                id = "abs_03",
                title = "Electric Ink Bloom",
                subtitle = "Diffused azure droplets suspended in void",
                category = WallpaperCategory.ABSTRACT,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.FLUID_BLOOM,
                seed = 5003L,
                baseColor = 0xFF02040D,
                midColor = 0xFF0A244A,
                accentColor = 0xFF00C2FF,
                highlightColor = 0xFFBAFAFF,
                tags = listOf("ink", "bloom", "smoke", "blur", "abstract", "minimal"),
            )
        )
        add(
            WallpaperItem(
                id = "abs_04",
                title = "Chromatic Facet Drift",
                subtitle = "Low-poly translucent shards over indigo depth",
                category = WallpaperCategory.ABSTRACT,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.FACET_LUXURY,
                seed = 5004L,
                baseColor = 0xFF040512,
                midColor = 0xFF171E4A,
                accentColor = 0xFF5B6BFF,
                highlightColor = 0xFF6CE8FF,
                tags = listOf("shards", "geometric", "indigo", "abstract", "modern"),
            )
        )
        add(
            WallpaperItem(
                id = "abs_05",
                title = "Smoked Glass Horizon",
                subtitle = "Soft layered translucent panes & cyan edge",
                category = WallpaperCategory.ABSTRACT,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.ROYAL_SILK,
                seed = 5005L,
                baseColor = 0xFF03060E,
                midColor = 0xFF10203B,
                accentColor = 0xFF3E8BFF,
                highlightColor = 0xFFD9F0FF,
                tags = listOf("glass", "frosted", "minimal", "abstract", "clean"),
            )
        )
        add(
            WallpaperItem(
                id = "abs_06",
                title = "Aurora Ink Cloud",
                subtitle = "Deep violet & teal gradients dissolving smoothly",
                category = WallpaperCategory.ABSTRACT,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.FLUID_BLOOM,
                seed = 5006L,
                baseColor = 0xFF040312,
                midColor = 0xFF1A184A,
                accentColor = 0xFF00D1FF,
                highlightColor = 0xFF9C7CFF,
                tags = listOf("aurora", "cloud", "violet", "gradient", "abstract"),
            )
        )
        add(
            WallpaperItem(
                id = "abs_07",
                title = "Cobalt Sand Ripples",
                subtitle = "Smooth harmonic contours sculpted in shadow",
                category = WallpaperCategory.ABSTRACT,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.DESERT_DUNES,
                seed = 5007L,
                baseColor = 0xFF020612,
                midColor = 0xFF0A224F,
                accentColor = 0xFF2E7CFF,
                highlightColor = 0xFF8FD9FF,
                tags = listOf("ripples", "waves", "contour", "minimal", "blue"),
            )
        )
        add(
            WallpaperItem(
                id = "abs_08",
                title = "Kinetic Ribbon Fold",
                subtitle = "Zero-gravity blue satin twisting cleanly",
                category = WallpaperCategory.ABSTRACT,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.ROYAL_SILK,
                seed = 5008L,
                baseColor = 0xFF02040D,
                midColor = 0xFF0D1E45,
                accentColor = 0xFF1D74FF,
                highlightColor = 0xFF7BE8FF,
                tags = listOf("kinetic", "ribbon", "flow", "wave", "abstract"),
            )
        )
        add(
            WallpaperItem(
                id = "abs_09",
                title = "Nebula Glass Orb",
                subtitle = "Luminous soft-focus spheres over deep navy",
                category = WallpaperCategory.ABSTRACT,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.FLUID_BLOOM,
                seed = 5009L,
                baseColor = 0xFF020512,
                midColor = 0xFF0F265A,
                accentColor = 0xFF00E5FF,
                highlightColor = 0xFF8F9BFF,
                tags = listOf("nebula", "orb", "sphere", "gradient", "glow"),
            )
        )
        add(
            WallpaperItem(
                id = "abs_10",
                title = "Subzero Marble Mist",
                subtitle = "Organic frozen fluid veins across slate black",
                category = WallpaperCategory.ABSTRACT,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.OBSIDIAN_MARBLE,
                seed = 5010L,
                baseColor = 0xFF020812,
                midColor = 0xFF0B2742,
                accentColor = 0xFF3FD0FF,
                highlightColor = 0xFFEBFBFF,
                tags = listOf("subzero", "ice", "veins", "abstract", "minimal"),
            )
        )
        add(
            WallpaperItem(
                id = "abs_11",
                title = "Spectral Prism Mesh",
                subtitle = "Geometric triangle field bathed in blue fire",
                category = WallpaperCategory.ABSTRACT,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.FACET_LUXURY,
                seed = 5011L,
                baseColor = 0xFF020510,
                midColor = 0xFF0B2354,
                accentColor = 0xFF00C2FF,
                highlightColor = 0xFF5A75FF,
                tags = listOf("spectral", "prism", "polygon", "abstract", "blue"),
            )
        )
        add(
            WallpaperItem(
                id = "abs_12",
                title = "Deep Teal Drift",
                subtitle = "Calm oceanic abstract glow with ice rim",
                category = WallpaperCategory.ABSTRACT,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.FLUID_BLOOM,
                seed = 5012L,
                baseColor = 0xFF01080E,
                midColor = 0xFF062C3B,
                accentColor = 0xFF00D6C6,
                highlightColor = 0xFF7BE8FF,
                tags = listOf("teal", "calm", "drift", "abstract", "modern"),
            )
        )
        add(
            WallpaperItem(
                id = "abs_13",
                title = "Arctic Paper Layers",
                subtitle = "Sculpted stepped waves catching cool skylight",
                category = WallpaperCategory.ABSTRACT,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.DESERT_DUNES,
                seed = 5013L,
                baseColor = 0xFF030816,
                midColor = 0xFF0F2C5C,
                accentColor = 0xFF429CFF,
                highlightColor = 0xFFD9F3FF,
                tags = listOf("paper", "layers", "minimal", "blue", "clean"),
            )
        )
        add(
            WallpaperItem(
                id = "abs_14",
                title = "Ultraviolet Current",
                subtitle = "Electric cobalt ribbons intersecting violet fog",
                category = WallpaperCategory.ABSTRACT,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.ROYAL_SILK,
                seed = 5014L,
                baseColor = 0xFF060314,
                midColor = 0xFF1F1654,
                accentColor = 0xFF5D78FF,
                highlightColor = 0xFF00E5FF,
                tags = listOf("ultraviolet", "current", "violet", "blue", "abstract"),
            )
        )
        add(
            WallpaperItem(
                id = "abs_15",
                title = "Obsidian Pulse Drops",
                subtitle = "Balanced dark orbs surrounded by quiet glow",
                category = WallpaperCategory.ABSTRACT,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.FLUID_BLOOM,
                seed = 5015L,
                baseColor = 0xFF02040A,
                midColor = 0xFF0B1C3D,
                accentColor = 0xFF2979FF,
                highlightColor = 0xFF9EE4FF,
                tags = listOf("pulse", "drops", "minimal", "abstract", "dark"),
            )
        )
        add(
            WallpaperItem(
                id = "abs_16",
                title = "Mirage Glass Flow",
                subtitle = "Thin optical caustics drifting across deep sea",
                category = WallpaperCategory.ABSTRACT,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.OBSIDIAN_MARBLE,
                seed = 5016L,
                baseColor = 0xFF010612,
                midColor = 0xFF072347,
                accentColor = 0xFF00C2FF,
                highlightColor = 0xFFAEF3FF,
                tags = listOf("caustics", "glass", "water", "abstract", "blue"),
            )
        )

        // ============================================================
        // AMOLED (16 wallpapers) — True #000000 pitch-black OLED saver
        // ============================================================
        add(
            WallpaperItem(
                id = "amo_01",
                title = "Liquid Blue OLED Wave",
                subtitle = "True #000000 glass wave with cyan edge light",
                category = WallpaperCategory.AMOLED,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.AMOLED_OPTIC,
                seed = 6001L,
                baseColor = 0xFF000000,
                midColor = 0xFF000000,
                accentColor = 0xFF00C8FF,
                highlightColor = 0xFF2979FF,
                tags = listOf("amoled", "oled", "black", "wave", "blue", "minimal", "battery"),
                bundledDrawableRes = R.drawable.img_hero_amoled,
                isFeatured = true,
                isAmoledTrueBlack = true,
                artist = "Rovix OLED Lab",
            )
        )
        add(
            WallpaperItem(
                id = "amo_02",
                title = "Cobalt Eclipse Ring",
                subtitle = "Razor-thin glowing halo on pure black canvas",
                category = WallpaperCategory.AMOLED,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.AMOLED_OPTIC,
                seed = 6002L,
                baseColor = 0xFF000000,
                midColor = 0xFF000000,
                accentColor = 0xFF2979FF,
                highlightColor = 0xFF8CD9FF,
                tags = listOf("eclipse", "ring", "amoled", "black", "minimal", "halo"),
                isAmoledTrueBlack = true,
            )
        )
        add(
            WallpaperItem(
                id = "amo_03",
                title = "Void Cyan Arc",
                subtitle = "Single bioluminescent curve floating in darkness",
                category = WallpaperCategory.AMOLED,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.AMOLED_OPTIC,
                seed = 6003L,
                baseColor = 0xFF000000,
                midColor = 0xFF000000,
                accentColor = 0xFF00F0FF,
                highlightColor = 0xFFD9FBFF,
                tags = listOf("arc", "cyan", "minimal", "oled", "clean"),
                isAmoledTrueBlack = true,
            )
        )
        add(
            WallpaperItem(
                id = "amo_04",
                title = "Pure Black Pulse Line",
                subtitle = "Subtle electric horizon slash for clean docks",
                category = WallpaperCategory.AMOLED,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.AMOLED_OPTIC,
                seed = 6004L,
                baseColor = 0xFF000000,
                midColor = 0xFF000000,
                accentColor = 0xFF1E6BFF,
                highlightColor = 0xFF00E5FF,
                tags = listOf("pulse", "line", "minimal", "black", "amoled"),
                isAmoledTrueBlack = true,
            )
        )
        add(
            WallpaperItem(
                id = "amo_05",
                title = "Indigo Singularity",
                subtitle = "Deep gravity lens glowing faint electric violet",
                category = WallpaperCategory.AMOLED,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.AMOLED_OPTIC,
                seed = 6005L,
                baseColor = 0xFF000000,
                midColor = 0xFF000000,
                accentColor = 0xFF5D78FF,
                highlightColor = 0xFF91B8FF,
                tags = listOf("singularity", "black hole", "indigo", "space", "oled"),
                isAmoledTrueBlack = true,
            )
        )
        add(
            WallpaperItem(
                id = "amo_06",
                title = "Electric Emerald Crescent",
                subtitle = "Sharp glowing sliver cutting pitch-black sky",
                category = WallpaperCategory.AMOLED,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.AMOLED_OPTIC,
                seed = 6006L,
                baseColor = 0xFF000000,
                midColor = 0xFF000000,
                accentColor = 0xFF00E5B8,
                highlightColor = 0xFF9FFFE9,
                tags = listOf("crescent", "emerald", "moon", "black", "amoled"),
                isAmoledTrueBlack = true,
            )
        )
        add(
            WallpaperItem(
                id = "amo_07",
                title = "Zero Pixel Starfield",
                subtitle = "Sparse cobalt micro-stars across true black",
                category = WallpaperCategory.AMOLED,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.AMOLED_OPTIC,
                seed = 6007L,
                baseColor = 0xFF000000,
                midColor = 0xFF000000,
                accentColor = 0xFF3E8BFF,
                highlightColor = 0xFFEBF5FF,
                tags = listOf("stars", "space", "minimal", "black", "oled"),
                isAmoledTrueBlack = true,
            )
        )
        add(
            WallpaperItem(
                id = "amo_08",
                title = "Neon Blue Edge Frame",
                subtitle = "Subtle glowing optical border hugging corners",
                category = WallpaperCategory.AMOLED,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.AMOLED_OPTIC,
                seed = 6008L,
                baseColor = 0xFF000000,
                midColor = 0xFF000000,
                accentColor = 0xFF00D1FF,
                highlightColor = 0xFF2979FF,
                tags = listOf("edge", "border", "frame", "neon", "amoled"),
                isAmoledTrueBlack = true,
            )
        )
        add(
            WallpaperItem(
                id = "amo_09",
                title = "Pitch Black Infinity",
                subtitle = "Twin luminous sapphire ribbons crossing smoothly",
                category = WallpaperCategory.AMOLED,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.AMOLED_OPTIC,
                seed = 6009L,
                baseColor = 0xFF000000,
                midColor = 0xFF000000,
                accentColor = 0xFF2979FF,
                highlightColor = 0xFF00E5FF,
                tags = listOf("infinity", "ribbon", "blue", "oled", "minimal"),
                isAmoledTrueBlack = true,
            )
        )
        add(
            WallpaperItem(
                id = "amo_10",
                title = "Crimson Void Slash",
                subtitle = "Razor-thin ruby beam bisecting pure darkness",
                category = WallpaperCategory.AMOLED,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.AMOLED_OPTIC,
                seed = 6010L,
                baseColor = 0xFF000000,
                midColor = 0xFF000000,
                accentColor = 0xFFFF3366,
                highlightColor = 0xFFFFA8BE,
                tags = listOf("crimson", "red", "slash", "black", "amoled"),
                isAmoledTrueBlack = true,
            )
        )
        add(
            WallpaperItem(
                id = "amo_11",
                title = "Gold Halo Minimal",
                subtitle = "Warm champagne arc gleaming against #000000",
                category = WallpaperCategory.AMOLED,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.AMOLED_OPTIC,
                seed = 6011L,
                baseColor = 0xFF000000,
                midColor = 0xFF000000,
                accentColor = 0xFFD9B26F,
                highlightColor = 0xFFFFEAB8,
                tags = listOf("gold", "halo", "luxury", "black", "amoled"),
                isAmoledTrueBlack = true,
            )
        )
        add(
            WallpaperItem(
                id = "amo_12",
                title = "OLED Prism Core",
                subtitle = "Sharp floating diamond outline glowing ice blue",
                category = WallpaperCategory.AMOLED,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.AMOLED_OPTIC,
                seed = 6012L,
                baseColor = 0xFF000000,
                midColor = 0xFF000000,
                accentColor = 0xFF00C2FF,
                highlightColor = 0xFF8BE2FF,
                tags = listOf("prism", "diamond", "geometric", "black", "oled"),
                isAmoledTrueBlack = true,
            )
        )
        add(
            WallpaperItem(
                id = "amo_13",
                title = "Midnight Sine Flow",
                subtitle = "Delicate audio-inspired wave in electric blue",
                category = WallpaperCategory.AMOLED,
                resolution = ResolutionTier.HD_PLUS,
                style = ArtworkStyle.AMOLED_OPTIC,
                seed = 6013L,
                baseColor = 0xFF000000,
                midColor = 0xFF000000,
                accentColor = 0xFF2E82FF,
                highlightColor = 0xFF8EEAFF,
                tags = listOf("sine", "wave", "minimal", "music", "amoled"),
                isAmoledTrueBlack = true,
            )
        )
        add(
            WallpaperItem(
                id = "amo_14",
                title = "Dark Carbon Monolith",
                subtitle = "Low-luminance vertical bar lit by cyan edge",
                category = WallpaperCategory.AMOLED,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.AMOLED_OPTIC,
                seed = 6014L,
                baseColor = 0xFF000000,
                midColor = 0xFF000000,
                accentColor = 0xFF00D1FF,
                highlightColor = 0xFFB0EEFF,
                tags = listOf("monolith", "vertical", "minimal", "oled", "clean"),
                isAmoledTrueBlack = true,
            )
        )
        add(
            WallpaperItem(
                id = "amo_15",
                title = "Sapphire Twin Orbits",
                subtitle = "Intersecting planetary ellipses on pitch black",
                category = WallpaperCategory.AMOLED,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.AMOLED_OPTIC,
                seed = 6015L,
                baseColor = 0xFF000000,
                midColor = 0xFF000000,
                accentColor = 0xFF3E7BFF,
                highlightColor = 0xFF00F0FF,
                tags = listOf("orbit", "rings", "space", "blue", "amoled"),
                isAmoledTrueBlack = true,
            )
        )
        add(
            WallpaperItem(
                id = "amo_16",
                title = "Frost Horizon OLED",
                subtitle = "Razor-thin glowing sea line for battery savings",
                category = WallpaperCategory.AMOLED,
                resolution = ResolutionTier.UHD_4K,
                style = ArtworkStyle.AMOLED_OPTIC,
                seed = 6016L,
                baseColor = 0xFF000000,
                midColor = 0xFF000000,
                accentColor = 0xFF00B8FF,
                highlightColor = 0xFFE3F7FF,
                tags = listOf("frost", "horizon", "minimal", "true black", "oled"),
                isAmoledTrueBlack = true,
            )
        )
    }
}
