package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val RovixDarkColorScheme = darkColorScheme(
    primary = RovixCobalt,
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = RovixCobaltDeep,
    onPrimaryContainer = RovixIceBlue,
    secondary = RovixElectricCyan,
    onSecondary = Color(0xFF001A24),
    secondaryContainer = Color(0xFF092A3D),
    onSecondaryContainer = RovixIceBlue,
    tertiary = RovixIndigoGlow,
    onTertiary = Color(0xFFFFFFFF),
    background = RovixVoid,
    onBackground = RovixTextPrimary,
    surface = RovixObsidian,
    onSurface = RovixTextPrimary,
    surfaceVariant = RovixSurface,
    onSurfaceVariant = RovixTextSecondary,
    surfaceContainerLowest = RovixPureBlack,
    surfaceContainerLow = RovixSurfaceLow,
    surfaceContainer = RovixSurface,
    surfaceContainerHigh = RovixSurfaceHigh,
    surfaceContainerHighest = RovixSurfaceBright,
    outline = RovixOutline,
    outlineVariant = RovixOutlineSubtle,
    error = RovixError,
    onError = Color(0xFF2B0008),
)

val RovixShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun RovixFlowTheme(
    content: @Composable () -> Unit,
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                val controller = WindowCompat.getInsetsController(window, view)
                controller.isAppearanceLightStatusBars = false
                controller.isAppearanceLightNavigationBars = false
            }
        }
    }

    MaterialTheme(
        colorScheme = RovixDarkColorScheme,
        typography = RovixTypography,
        shapes = RovixShapes,
        content = content,
    )
}
