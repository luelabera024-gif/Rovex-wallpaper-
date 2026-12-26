package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.DownloadDone
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.HighQuality
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Wallpaper
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.WallpaperCategory
import com.example.data.model.WallpaperItem
import com.example.ui.components.CategoryShowcaseCard
import com.example.ui.components.EmptyCollectionState
import com.example.ui.components.FeaturedHeroCarousel
import com.example.ui.components.OfflineReadyPill
import com.example.ui.components.WallpaperArtView
import com.example.ui.components.WallpaperGridCard
import com.example.ui.theme.RovixCobalt
import com.example.ui.theme.RovixElectricCyan
import com.example.ui.theme.RovixOutline
import com.example.ui.theme.RovixSuccess
import com.example.ui.theme.RovixTextSecondary
import com.example.ui.theme.RovixTextTertiary
import com.example.ui.viewmodel.ResolutionFilter
import com.example.ui.viewmodel.SavedWallpaperRecord
import com.example.ui.viewmodel.WallpaperUiState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ExploreScreen(
    state: WallpaperUiState,
    columns: Int,
    onSearchChange: (String) -> Unit,
    onSelectCategory: (WallpaperCategory) -> Unit,
    onCycleResolution: () -> Unit,
    onClearFilters: () -> Unit,
    onOpenWallpaper: (WallpaperItem) -> Unit,
    onToggleFavorite: (WallpaperItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current
    val showFeatured = state.searchQuery.isBlank() &&
        state.selectedCategory == WallpaperCategory.ALL &&
        state.resolutionFilter == ResolutionFilter.ALL

    LazyVerticalGrid(
        columns = GridCells.Fixed(columns),
        contentPadding = PaddingValues(bottom = 28.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .fillMaxSize()
            .testTag("explore_grid"),
    ) {
        // Brand Header
        item(span = { GridItemSpan(maxLineSpan) }) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.linearGradient(listOf(RovixCobalt, RovixElectricCyan))
                                )
                        )
                        Text(
                            text = stringResource(R.string.brand_wordmark),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                    }
                    Text(
                        text = stringResource(R.string.brand_subtitle),
                        style = MaterialTheme.typography.bodySmall,
                        color = RovixTextSecondary,
                    )
                }

                OfflineReadyPill(count = state.allWallpapers.size)
            }
        }

        // Search Bar
        item(span = { GridItemSpan(maxLineSpan) }) {
            OutlinedTextField(
                value = state.searchQuery,
                onValueChange = onSearchChange,
                placeholder = {
                    Text(
                        text = stringResource(R.string.search_placeholder),
                        style = MaterialTheme.typography.bodyMedium,
                        color = RovixTextTertiary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Search,
                        contentDescription = stringResource(R.string.cd_search),
                        tint = RovixElectricCyan,
                    )
                },
                trailingIcon = {
                    if (state.searchQuery.isNotEmpty()) {
                        IconButton(
                            onClick = { onSearchChange("") },
                            modifier = Modifier.testTag("clear_search_btn"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = stringResource(R.string.cd_clear_search),
                                tint = RovixTextSecondary,
                            )
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(18.dp),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = MaterialTheme.colorScheme.surfaceContainer,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    focusedBorderColor = MaterialTheme.colorScheme.secondary,
                    unfocusedBorderColor = RovixOutline.copy(alpha = 0.7f),
                    focusedTextColor = MaterialTheme.colorScheme.onBackground,
                    unfocusedTextColor = MaterialTheme.colorScheme.onBackground,
                    cursorColor = RovixElectricCyan,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
                    .testTag("search_input"),
            )
        }

        // Featured Hero Carousel
        if (showFeatured) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Column(modifier = Modifier.padding(top = 6.dp)) {
                    FeaturedHeroCarousel(
                        items = state.featuredWallpapers,
                        favoriteIds = state.favoriteIds,
                        onOpenWallpaper = onOpenWallpaper,
                        onToggleFavorite = onToggleFavorite,
                    )
                }
            }
        }

        // Category Filter Chips
        item(span = { GridItemSpan(maxLineSpan) }) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 2.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                WallpaperCategory.filterChips.forEach { category ->
                    val selected = state.selectedCategory == category
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectCategory(category) },
                        label = {
                            Text(
                                text = category.label,
                                style = MaterialTheme.typography.labelLarge,
                                maxLines = 1,
                            )
                        },
                        shape = RoundedCornerShape(50),
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            labelColor = RovixTextSecondary,
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = Color.White,
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selected,
                            borderColor = RovixOutline.copy(alpha = 0.8f),
                            selectedBorderColor = RovixElectricCyan.copy(alpha = 0.8f),
                        ),
                        modifier = Modifier.testTag("chip_cat_${category.id}"),
                    )
                }
            }
        }

        // Section Header + Resolution Toggle
        item(span = { GridItemSpan(maxLineSpan) }) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 16.dp, end = 16.dp, top = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    val heading = when {
                        state.searchQuery.isNotBlank() -> "Search Results"
                        state.selectedCategory == WallpaperCategory.ALL -> "Curated Collection"
                        else -> "${state.selectedCategory.label} Studio"
                    }
                    Text(
                        text = heading,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Text(
                        text = "${state.filteredWallpapers.size} wallpapers ready offline",
                        style = MaterialTheme.typography.bodySmall,
                        color = RovixTextSecondary,
                    )
                }

                Surface(
                    onClick = onCycleResolution,
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    shape = RoundedCornerShape(50),
                    border = BorderStroke(
                        1.dp,
                        if (state.resolutionFilter != ResolutionFilter.ALL) RovixElectricCyan
                        else RovixOutline,
                    ),
                    modifier = Modifier.testTag("resolution_filter_btn"),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.HighQuality,
                            contentDescription = stringResource(R.string.cd_filter_resolution),
                            tint = if (state.resolutionFilter != ResolutionFilter.ALL) RovixElectricCyan
                            else RovixTextSecondary,
                            modifier = Modifier.size(16.dp),
                        )
                        Text(
                            text = state.resolutionFilter.label,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                    }
                }
            }
        }

        // Empty State or Grid Items
        if (state.filteredWallpapers.isEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                EmptyCollectionState(
                    title = stringResource(R.string.empty_search_title),
                    body = stringResource(R.string.empty_search_body),
                    actionLabel = "Reset Filters",
                    onAction = onClearFilters,
                )
            }
        } else {
            itemsIndexed(
                items = state.filteredWallpapers,
                key = { _, item -> item.id },
            ) { index, item ->
                val isFirstInRow = index % columns == 0
                val isLastInRow = (index + 1) % columns == 0
                WallpaperGridCard(
                    item = item,
                    isFavorite = state.favoriteIds.contains(item.id),
                    onOpen = { onOpenWallpaper(item) },
                    onToggleFavorite = { onToggleFavorite(item) },
                    modifier = Modifier.padding(
                        start = if (isFirstInRow) 16.dp else 0.dp,
                        end = if (isLastInRow) 16.dp else 0.dp,
                    ),
                )
            }
        }
    }
}

@Composable
fun CategoriesScreen(
    countForCategory: (WallpaperCategory) -> Int,
    coverForCategory: (WallpaperCategory) -> WallpaperItem,
    onSelectCategory: (WallpaperCategory) -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = modifier
            .fillMaxSize()
            .testTag("categories_list"),
    ) {
        item {
            Column(modifier = Modifier.padding(bottom = 4.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = RovixElectricCyan,
                        modifier = Modifier.size(20.dp),
                    )
                    Text(
                        text = "Categories",
                        style = MaterialTheme.typography.displaySmall,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "6 curated studios • 100 crisp HD+ and 4K UHD artworks bundled offline",
                    style = MaterialTheme.typography.bodyMedium,
                    color = RovixTextSecondary,
                )
            }
        }

        items(
            items = WallpaperCategory.browsable,
            key = { it.id },
        ) { category ->
            CategoryShowcaseCard(
                category = category,
                coverItem = coverForCategory(category),
                itemCount = countForCategory(category),
                onClick = { onSelectCategory(category) },
            )
        }

        item {
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun FavoritesScreen(
    favorites: List<WallpaperItem>,
    columns: Int,
    onOpenWallpaper: (WallpaperItem) -> Unit,
    onToggleFavorite: (WallpaperItem) -> Unit,
    onBrowseExplore: () -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(columns),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 28.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .fillMaxSize()
            .testTag("favorites_grid"),
    ) {
        item(span = { GridItemSpan(maxLineSpan) }) {
            Column(modifier = Modifier.padding(bottom = 4.dp)) {
                Text(
                    text = "Favorites",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "${favorites.size} saved locally for instant offline access",
                    style = MaterialTheme.typography.bodyMedium,
                    color = RovixTextSecondary,
                )
            }
        }

        if (favorites.isEmpty()) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                EmptyCollectionState(
                    icon = Icons.Rounded.FavoriteBorder,
                    title = stringResource(R.string.empty_favorites_title),
                    body = stringResource(R.string.empty_favorites_body),
                    actionLabel = "Explore Wallpapers",
                    onAction = onBrowseExplore,
                )
            }
        } else {
            items(
                items = favorites,
                key = { it.id },
            ) { item ->
                WallpaperGridCard(
                    item = item,
                    isFavorite = true,
                    onOpen = { onOpenWallpaper(item) },
                    onToggleFavorite = { onToggleFavorite(item) },
                )
            }
        }
    }
}

@Composable
fun SavedScreen(
    records: List<SavedWallpaperRecord>,
    onOpenWallpaper: (WallpaperItem) -> Unit,
    onShareWallpaper: (WallpaperItem) -> Unit,
    onRemoveRecord: (String) -> Unit,
    onBrowseExplore: () -> Unit,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .fillMaxSize()
            .testTag("saved_list"),
    ) {
        item {
            Column(modifier = Modifier.padding(bottom = 4.dp)) {
                Text(
                    text = "Saved Gallery",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Wallpapers exported to Pictures/Rovix Flow",
                    style = MaterialTheme.typography.bodyMedium,
                    color = RovixTextSecondary,
                )
            }
        }

        if (records.isEmpty()) {
            item {
                EmptyCollectionState(
                    icon = Icons.Rounded.DownloadDone,
                    title = stringResource(R.string.empty_downloads_title),
                    body = stringResource(R.string.empty_downloads_body),
                    actionLabel = "Browse Collection",
                    onAction = onBrowseExplore,
                )
            }
        } else {
            items(
                items = records,
                key = { it.wallpaper.id },
            ) { entry ->
                SavedRecordRow(
                    entry = entry,
                    onOpen = { onOpenWallpaper(entry.wallpaper) },
                    onShare = { onShareWallpaper(entry.wallpaper) },
                    onRemove = { onRemoveRecord(entry.wallpaper.id) },
                )
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun SavedRecordRow(
    entry: SavedWallpaperRecord,
    onOpen: () -> Unit,
    onShare: () -> Unit,
    onRemove: () -> Unit,
) {
    val sizeMb = String.format(Locale.US, "%.1f MB", entry.record.sizeBytes / (1024f * 1024f))
    val dateLabel = SimpleDateFormat("MMM d, HH:mm", Locale.getDefault())
        .format(Date(entry.record.downloadedAt))

    Surface(
        onClick = onOpen,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, RovixOutline.copy(alpha = 0.75f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("saved_row_${entry.wallpaper.id}"),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                modifier = Modifier
                    .width(60.dp)
                    .height(88.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .border(1.dp, RovixOutline, RoundedCornerShape(12.dp)),
            ) {
                WallpaperArtView(
                    item = entry.wallpaper,
                    targetWidth = 180,
                    targetHeight = 264,
                    modifier = Modifier.fillMaxSize(),
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = entry.wallpaper.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(modifier = Modifier.height(3.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Wallpaper,
                        contentDescription = null,
                        tint = RovixSuccess,
                        modifier = Modifier.size(14.dp),
                    )
                    Text(
                        text = "${entry.wallpaper.resolution.label} • $sizeMb",
                        style = MaterialTheme.typography.labelSmall,
                        color = RovixElectricCyan,
                    )
                }
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = "Saved $dateLabel",
                    style = MaterialTheme.typography.bodySmall,
                    color = RovixTextTertiary,
                )
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onShare,
                    modifier = Modifier.testTag("saved_share_${entry.wallpaper.id}"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = stringResource(R.string.cd_share),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp),
                    )
                }
                IconButton(
                    onClick = onRemove,
                    modifier = Modifier.testTag("saved_delete_${entry.wallpaper.id}"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = "Remove from saved list",
                        tint = RovixTextTertiary,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
        }
    }
}
