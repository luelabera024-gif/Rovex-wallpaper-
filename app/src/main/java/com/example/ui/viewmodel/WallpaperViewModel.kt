package com.example.ui.viewmodel

import android.content.Context
import android.content.Intent
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.DownloadEntity
import com.example.data.media.WallpaperActionsHelper
import com.example.data.model.ApplyTarget
import com.example.data.model.ResolutionTier
import com.example.data.model.WallpaperCategory
import com.example.data.model.WallpaperItem
import com.example.data.repository.WallpaperRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class MainTab(val label: String) {
    EXPLORE("Explore"),
    CATEGORIES("Categories"),
    FAVORITES("Favorites"),
    SAVED("Saved"),
}

enum class ResolutionFilter(val label: String) {
    ALL("All"),
    UHD_4K("4K UHD"),
    HD_PLUS("HD+"),
}

data class SavedWallpaperRecord(
    val wallpaper: WallpaperItem,
    val record: DownloadEntity,
)

data class WallpaperUiState(
    val activeTab: MainTab = MainTab.EXPLORE,
    val selectedCategory: WallpaperCategory = WallpaperCategory.ALL,
    val resolutionFilter: ResolutionFilter = ResolutionFilter.ALL,
    val searchQuery: String = "",
    val allWallpapers: List<WallpaperItem> = emptyList(),
    val featuredWallpapers: List<WallpaperItem> = emptyList(),
    val filteredWallpapers: List<WallpaperItem> = emptyList(),
    val favoriteIds: Set<String> = emptySet(),
    val favoriteWallpapers: List<WallpaperItem> = emptyList(),
    val savedRecords: List<SavedWallpaperRecord> = emptyList(),
    val selectedWallpaper: WallpaperItem? = null,
    val busyActionLabel: String? = null,
    val showApplySheet: Boolean = false,
    val showClockOverlay: Boolean = false,
    val showInfoPanel: Boolean = false,
)

sealed interface WallpaperUiEvent {
    data class ShowMessage(val text: String, val isError: Boolean = false) : WallpaperUiEvent
    data class LaunchShare(val intent: Intent) : WallpaperUiEvent
}

private data class FilterState(
    val tab: MainTab = MainTab.EXPLORE,
    val category: WallpaperCategory = WallpaperCategory.ALL,
    val resolution: ResolutionFilter = ResolutionFilter.ALL,
    val query: String = "",
    val selectedId: String? = null,
    val busyLabel: String? = null,
    val showApplySheet: Boolean = false,
    val showClockOverlay: Boolean = false,
    val showInfoPanel: Boolean = false,
)

class WallpaperViewModel(
    private val repository: WallpaperRepository,
) : ViewModel() {

    private val filterState = MutableStateFlow(FilterState())

    private val _events = MutableSharedFlow<WallpaperUiEvent>(extraBufferCapacity = 8)
    val events = _events.asSharedFlow()

    val uiState: StateFlow<WallpaperUiState> = combine(
        filterState,
        repository.favoriteIds,
        repository.favoriteEntities,
        repository.downloadEntities,
    ) { filter, favIds, favEntities, downloadEntities ->
        val filtered = repository.allWallpapers.filter { item ->
            val matchesCategory = filter.category == WallpaperCategory.ALL || item.category == filter.category
            val matchesRes = when (filter.resolution) {
                ResolutionFilter.ALL -> true
                ResolutionFilter.UHD_4K -> item.resolution == ResolutionTier.UHD_4K
                ResolutionFilter.HD_PLUS -> item.resolution == ResolutionTier.HD_PLUS
            }
            matchesCategory && matchesRes && item.matchesQuery(filter.query)
        }

        val favoritesOrdered = favEntities.mapNotNull { entity ->
            repository.getById(entity.wallpaperId)
        }

        val savedOrdered = downloadEntities.mapNotNull { entity ->
            repository.getById(entity.wallpaperId)?.let { item ->
                SavedWallpaperRecord(wallpaper = item, record = entity)
            }
        }

        WallpaperUiState(
            activeTab = filter.tab,
            selectedCategory = filter.category,
            resolutionFilter = filter.resolution,
            searchQuery = filter.query,
            allWallpapers = repository.allWallpapers,
            featuredWallpapers = repository.featuredWallpapers,
            filteredWallpapers = filtered,
            favoriteIds = favIds,
            favoriteWallpapers = favoritesOrdered,
            savedRecords = savedOrdered,
            selectedWallpaper = filter.selectedId?.let { repository.getById(it) },
            busyActionLabel = filter.busyLabel,
            showApplySheet = filter.showApplySheet,
            showClockOverlay = filter.showClockOverlay,
            showInfoPanel = filter.showInfoPanel,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000L),
        initialValue = WallpaperUiState(
            allWallpapers = repository.allWallpapers,
            featuredWallpapers = repository.featuredWallpapers,
            filteredWallpapers = repository.allWallpapers,
        ),
    )

    fun countForCategory(category: WallpaperCategory): Int = repository.countForCategory(category)

    fun coverForCategory(category: WallpaperCategory): WallpaperItem = repository.coverForCategory(category)

    fun selectTab(tab: MainTab) {
        filterState.update { it.copy(tab = tab) }
    }

    fun setCategory(category: WallpaperCategory, switchToExplore: Boolean = false) {
        filterState.update {
            it.copy(
                category = category,
                tab = if (switchToExplore) MainTab.EXPLORE else it.tab,
            )
        }
    }

    fun cycleResolutionFilter() {
        filterState.update { state ->
            val next = when (state.resolution) {
                ResolutionFilter.ALL -> ResolutionFilter.UHD_4K
                ResolutionFilter.UHD_4K -> ResolutionFilter.HD_PLUS
                ResolutionFilter.HD_PLUS -> ResolutionFilter.ALL
            }
            state.copy(resolution = next)
        }
    }

    fun setResolutionFilter(resolution: ResolutionFilter) {
        filterState.update { it.copy(resolution = resolution) }
    }

    fun updateSearchQuery(query: String) {
        filterState.update { it.copy(query = query) }
    }

    fun clearFilters() {
        filterState.update {
            it.copy(query = "", category = WallpaperCategory.ALL, resolution = ResolutionFilter.ALL)
        }
    }

    fun openWallpaper(item: WallpaperItem) {
        filterState.update {
            it.copy(
                selectedId = item.id,
                showApplySheet = false,
                showClockOverlay = false,
                showInfoPanel = false,
            )
        }
    }

    fun closeWallpaper() {
        filterState.update {
            it.copy(
                selectedId = null,
                showApplySheet = false,
                showClockOverlay = false,
                showInfoPanel = false,
            )
        }
    }

    fun toggleClockOverlay() {
        filterState.update { it.copy(showClockOverlay = !it.showClockOverlay) }
    }

    fun toggleInfoPanel() {
        filterState.update { it.copy(showInfoPanel = !it.showInfoPanel) }
    }

    fun setApplySheetVisible(visible: Boolean) {
        filterState.update { it.copy(showApplySheet = visible) }
    }

    fun toggleFavorite(item: WallpaperItem) {
        val currentlyFav = uiState.value.favoriteIds.contains(item.id)
        viewModelScope.launch {
            repository.toggleFavorite(item.id, currentlyFav)
            _events.tryEmit(
                WallpaperUiEvent.ShowMessage(
                    if (currentlyFav) "Removed from Favorites" else "Added to Favorites"
                )
            )
        }
    }

    fun downloadWallpaper(context: Context, item: WallpaperItem) {
        if (filterState.value.busyLabel != null) return
        viewModelScope.launch {
            filterState.update { it.copy(busyLabel = "Saving ${item.resolution.label}…") }
            val result = WallpaperActionsHelper.saveToGallery(context.applicationContext, item)
            filterState.update { it.copy(busyLabel = null) }
            result.onSuccess { saved ->
                repository.recordDownload(item.id, saved.uriString, saved.sizeBytes)
                _events.tryEmit(
                    WallpaperUiEvent.ShowMessage("Saved to Pictures/Rovix Flow")
                )
            }.onFailure {
                _events.tryEmit(
                    WallpaperUiEvent.ShowMessage("Could not save wallpaper to gallery", isError = true)
                )
            }
        }
    }

    fun applyWallpaper(context: Context, item: WallpaperItem, target: ApplyTarget) {
        if (filterState.value.busyLabel != null) return
        viewModelScope.launch {
            filterState.update {
                it.copy(
                    showApplySheet = false,
                    busyLabel = "Applying to ${target.label}…",
                )
            }
            val result = WallpaperActionsHelper.applyWallpaper(context.applicationContext, item, target)
            filterState.update { it.copy(busyLabel = null) }
            result.onSuccess {
                val msg = when (target) {
                    ApplyTarget.HOME -> "Applied to Home Screen"
                    ApplyTarget.LOCK -> "Applied to Lock Screen"
                    ApplyTarget.BOTH -> "Applied to Home & Lock Screen"
                }
                _events.tryEmit(WallpaperUiEvent.ShowMessage(msg))
            }.onFailure {
                _events.tryEmit(
                    WallpaperUiEvent.ShowMessage("Could not apply wallpaper on this device", isError = true)
                )
            }
        }
    }

    fun shareWallpaper(context: Context, item: WallpaperItem) {
        if (filterState.value.busyLabel != null) return
        viewModelScope.launch {
            filterState.update { it.copy(busyLabel = "Preparing share…") }
            val result = WallpaperActionsHelper.prepareShareIntent(context.applicationContext, item)
            filterState.update { it.copy(busyLabel = null) }
            result.onSuccess { intent ->
                _events.tryEmit(WallpaperUiEvent.LaunchShare(intent))
            }.onFailure {
                _events.tryEmit(
                    WallpaperUiEvent.ShowMessage("Could not prepare image for sharing", isError = true)
                )
            }
        }
    }

    fun removeSavedRecord(wallpaperId: String) {
        viewModelScope.launch {
            repository.removeDownloadRecord(wallpaperId)
            _events.tryEmit(WallpaperUiEvent.ShowMessage("Removed from Saved list"))
        }
    }

    class Factory(private val repository: WallpaperRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return WallpaperViewModel(repository) as T
        }
    }
}
