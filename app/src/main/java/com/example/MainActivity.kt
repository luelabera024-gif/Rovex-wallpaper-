package com.example

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.DownloadDone
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.rounded.Category
import androidx.compose.material.icons.rounded.DownloadDone
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.model.WallpaperItem
import com.example.ui.screens.CategoriesScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.FavoritesScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.screens.WallpaperDetailScreen
import com.example.ui.theme.RovixCobalt
import com.example.ui.theme.RovixElectricCyan
import com.example.ui.theme.RovixFlowTheme
import com.example.ui.theme.RovixObsidian
import com.example.ui.theme.RovixPureBlack
import com.example.ui.theme.RovixSurfaceHigh
import com.example.ui.theme.RovixTextSecondary
import com.example.ui.theme.RovixVoid
import com.example.ui.viewmodel.MainTab
import com.example.ui.viewmodel.WallpaperUiEvent
import com.example.ui.viewmodel.WallpaperViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val repository = (application as RovixFlowApp).repository

        setContent {
            RovixFlowTheme {
                val vm: WallpaperViewModel = viewModel(
                    factory = WallpaperViewModel.Factory(repository)
                )
                RovixFlowRoot(viewModel = vm)
            }
        }
    }
}

@Composable
private fun RovixFlowRoot(viewModel: WallpaperViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    var pendingDownloadItem by remember { mutableStateOf<WallpaperItem?>(null) }

    val legacyStorageLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { granted ->
        val item = pendingDownloadItem
        pendingDownloadItem = null
        if (granted && item != null) {
            viewModel.downloadWallpaper(context, item)
        }
    }

    val requestDownload: (WallpaperItem) -> Unit = { item ->
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            viewModel.downloadWallpaper(context, item)
        } else {
            val granted = ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.WRITE_EXTERNAL_STORAGE,
            ) == PackageManager.PERMISSION_GRANTED
            if (granted) {
                viewModel.downloadWallpaper(context, item)
            } else {
                pendingDownloadItem = item
                legacyStorageLauncher.launch(Manifest.permission.WRITE_EXTERNAL_STORAGE)
            }
        }
    }

    LaunchedEffect(viewModel) {
        viewModel.events.collect { event ->
            when (event) {
                is WallpaperUiEvent.ShowMessage -> {
                    snackbarHostState.showSnackbar(
                        message = event.text,
                        duration = SnackbarDuration.Short,
                    )
                }
                is WallpaperUiEvent.LaunchShare -> {
                    context.startActivity(event.intent)
                }
            }
        }
    }

    val ambientBrush = remember {
        Brush.radialGradient(
            colors = listOf(
                Color(0xFF0B2352).copy(alpha = 0.45f),
                RovixVoid,
                RovixPureBlack,
            )
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ambientBrush),
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val isWide = maxWidth >= 600.dp
            val gridColumns = when {
                maxWidth >= 900.dp -> 4
                maxWidth >= 600.dp -> 3
                else -> 2
            }

            Scaffold(
                containerColor = Color.Transparent,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                snackbarHost = {
                    SnackbarHost(
                        hostState = snackbarHostState,
                        modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing),
                    ) { data ->
                        Snackbar(
                            snackbarData = data,
                            containerColor = Color(0xFF0F1E3A),
                            contentColor = Color.White,
                            shape = RoundedCornerShape(16.dp),
                        )
                    }
                },
                bottomBar = {
                    if (!isWide && state.selectedWallpaper == null) {
                        RovixBottomBar(
                            activeTab = state.activeTab,
                            onSelectTab = viewModel::selectTab,
                        )
                    }
                },
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                ) {
                    if (isWide && state.selectedWallpaper == null) {
                        RovixNavigationRail(
                            activeTab = state.activeTab,
                            onSelectTab = viewModel::selectTab,
                            modifier = Modifier
                                .fillMaxHeight()
                                .windowInsetsPadding(WindowInsets.safeDrawing),
                        )
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .then(
                                if (state.selectedWallpaper == null) {
                                    Modifier.windowInsetsPadding(WindowInsets.safeDrawing)
                                } else {
                                    Modifier
                                }
                            ),
                    ) {
                        val selected = state.selectedWallpaper
                        AnimatedContent(
                            targetState = selected,
                            transitionSpec = {
                                fadeIn(tween(220)) togetherWith fadeOut(tween(180))
                            },
                            label = "main_or_detail",
                        ) { detailItem ->
                            if (detailItem != null) {
                                WallpaperDetailScreen(
                                    item = detailItem,
                                    isFavorite = state.favoriteIds.contains(detailItem.id),
                                    isSaved = state.savedRecords.any { it.wallpaper.id == detailItem.id },
                                    showClockOverlay = state.showClockOverlay,
                                    showInfoPanel = state.showInfoPanel,
                                    showApplySheet = state.showApplySheet,
                                    busyActionLabel = state.busyActionLabel,
                                    onBack = viewModel::closeWallpaper,
                                    onToggleFavorite = { viewModel.toggleFavorite(detailItem) },
                                    onToggleClockOverlay = viewModel::toggleClockOverlay,
                                    onToggleInfoPanel = viewModel::toggleInfoPanel,
                                    onOpenApplySheet = { viewModel.setApplySheetVisible(true) },
                                    onDismissApplySheet = { viewModel.setApplySheetVisible(false) },
                                    onApply = { target -> viewModel.applyWallpaper(context, detailItem, target) },
                                    onDownload = { requestDownload(detailItem) },
                                    onShare = { viewModel.shareWallpaper(context, detailItem) },
                                )
                            } else {
                                when (state.activeTab) {
                                    MainTab.EXPLORE -> ExploreScreen(
                                        state = state,
                                        columns = gridColumns,
                                        onSearchChange = viewModel::updateSearchQuery,
                                        onSelectCategory = { viewModel.setCategory(it) },
                                        onCycleResolution = viewModel::cycleResolutionFilter,
                                        onClearFilters = viewModel::clearFilters,
                                        onOpenWallpaper = viewModel::openWallpaper,
                                        onToggleFavorite = viewModel::toggleFavorite,
                                    )
                                    MainTab.CATEGORIES -> CategoriesScreen(
                                        countForCategory = viewModel::countForCategory,
                                        coverForCategory = viewModel::coverForCategory,
                                        onSelectCategory = { cat ->
                                            viewModel.setCategory(cat, switchToExplore = true)
                                        },
                                    )
                                    MainTab.FAVORITES -> FavoritesScreen(
                                        favorites = state.favoriteWallpapers,
                                        columns = gridColumns,
                                        onOpenWallpaper = viewModel::openWallpaper,
                                        onToggleFavorite = viewModel::toggleFavorite,
                                        onBrowseExplore = { viewModel.selectTab(MainTab.EXPLORE) },
                                    )
                                    MainTab.SAVED -> SavedScreen(
                                        records = state.savedRecords,
                                        onOpenWallpaper = viewModel::openWallpaper,
                                        onShareWallpaper = { viewModel.shareWallpaper(context, it) },
                                        onRemoveRecord = viewModel::removeSavedRecord,
                                        onBrowseExplore = { viewModel.selectTab(MainTab.EXPLORE) },
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RovixBottomBar(
    activeTab: MainTab,
    onSelectTab: (MainTab) -> Unit,
) {
    NavigationBar(
        containerColor = RovixObsidian.copy(alpha = 0.96f),
        contentColor = Color.White,
        tonalElevation = 0.dp,
        modifier = Modifier.testTag("bottom_nav_bar"),
    ) {
        MainTab.entries.forEach { tab ->
            val selected = activeTab == tab
            val icon = when (tab) {
                MainTab.EXPLORE -> if (selected) Icons.Rounded.Explore else Icons.Outlined.Explore
                MainTab.CATEGORIES -> if (selected) Icons.Rounded.Category else Icons.Outlined.Category
                MainTab.FAVORITES -> if (selected) Icons.Rounded.Favorite else Icons.Outlined.FavoriteBorder
                MainTab.SAVED -> if (selected) Icons.Rounded.DownloadDone else Icons.Outlined.DownloadDone
            }
            NavigationBarItem(
                selected = selected,
                onClick = { onSelectTab(tab) },
                icon = { Icon(imageVector = icon, contentDescription = tab.label) },
                label = {
                    Text(
                        text = tab.label,
                        style = MaterialTheme.typography.labelSmall,
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = RovixElectricCyan,
                    selectedTextColor = Color.White,
                    unselectedIconColor = RovixTextSecondary,
                    unselectedTextColor = RovixTextSecondary,
                    indicatorColor = RovixCobalt.copy(alpha = 0.25f),
                ),
                modifier = Modifier.testTag("nav_${tab.name.lowercase()}"),
            )
        }
    }
}

@Composable
private fun RovixNavigationRail(
    activeTab: MainTab,
    onSelectTab: (MainTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    NavigationRail(
        containerColor = RovixObsidian.copy(alpha = 0.95f),
        contentColor = Color.White,
        modifier = modifier.testTag("nav_rail"),
    ) {
        MainTab.entries.forEach { tab ->
            val selected = activeTab == tab
            val icon = when (tab) {
                MainTab.EXPLORE -> if (selected) Icons.Rounded.Explore else Icons.Outlined.Explore
                MainTab.CATEGORIES -> if (selected) Icons.Rounded.Category else Icons.Outlined.Category
                MainTab.FAVORITES -> if (selected) Icons.Rounded.Favorite else Icons.Outlined.FavoriteBorder
                MainTab.SAVED -> if (selected) Icons.Rounded.DownloadDone else Icons.Outlined.DownloadDone
            }
            NavigationRailItem(
                selected = selected,
                onClick = { onSelectTab(tab) },
                icon = { Icon(imageVector = icon, contentDescription = tab.label) },
                label = {
                    Text(
                        text = tab.label,
                        style = MaterialTheme.typography.labelSmall,
                    )
                },
                colors = NavigationRailItemDefaults.colors(
                    selectedIconColor = RovixElectricCyan,
                    selectedTextColor = Color.White,
                    unselectedIconColor = RovixTextSecondary,
                    unselectedTextColor = RovixTextSecondary,
                    indicatorColor = RovixSurfaceHigh,
                ),
            )
        }
    }
}
