package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

enum class ReaderThemeMode(val label: String, val subtitle: String) {
    KAGHAZ("Kaghaz", "Saaf Safaid"),
    SEPIA("Sepia", "Purani Kitab"),
    SHAB("Shab", "Raat Ka Sukoon")
}

private val KaghazColorScheme = lightColorScheme(
    primary = KaghazPrimary,
    onPrimary = KaghazOnPrimary,
    primaryContainer = KaghazPrimaryContainer,
    onPrimaryContainer = KaghazOnPrimaryContainer,
    secondary = KaghazSecondary,
    onSecondary = KaghazOnSecondary,
    secondaryContainer = KaghazSecondaryContainer,
    onSecondaryContainer = KaghazOnSecondaryContainer,
    tertiary = KaghazTertiary,
    onTertiary = KaghazOnTertiary,
    tertiaryContainer = KaghazTertiaryContainer,
    onTertiaryContainer = KaghazOnTertiaryContainer,
    background = KaghazBackground,
    onBackground = KaghazOnBackground,
    surface = KaghazSurface,
    onSurface = KaghazOnSurface,
    surfaceVariant = KaghazSurfaceVariant,
    onSurfaceVariant = KaghazOnSurfaceVariant,
    outline = KaghazOutline
)

private val SepiaColorScheme = lightColorScheme(
    primary = SepiaPrimary,
    onPrimary = SepiaOnPrimary,
    primaryContainer = SepiaPrimaryContainer,
    onPrimaryContainer = SepiaOnPrimaryContainer,
    secondary = SepiaSecondary,
    onSecondary = SepiaOnSecondary,
    secondaryContainer = SepiaSecondaryContainer,
    onSecondaryContainer = SepiaOnSecondaryContainer,
    tertiary = SepiaTertiary,
    onTertiary = SepiaOnTertiary,
    tertiaryContainer = SepiaTertiaryContainer,
    onTertiaryContainer = SepiaOnTertiaryContainer,
    background = SepiaBackground,
    onBackground = SepiaOnBackground,
    surface = SepiaSurface,
    onSurface = SepiaOnSurface,
    surfaceVariant = SepiaSurfaceVariant,
    onSurfaceVariant = SepiaOnSurfaceVariant,
    outline = SepiaOutline
)

private val ShabColorScheme = darkColorScheme(
    primary = ShabPrimary,
    onPrimary = ShabOnPrimary,
    primaryContainer = ShabPrimaryContainer,
    onPrimaryContainer = ShabOnPrimaryContainer,
    secondary = ShabSecondary,
    onSecondary = ShabOnSecondary,
    secondaryContainer = ShabSecondaryContainer,
    onSecondaryContainer = ShabOnSecondaryContainer,
    tertiary = ShabTertiary,
    onTertiary = ShabOnTertiary,
    tertiaryContainer = ShabTertiaryContainer,
    onTertiaryContainer = ShabOnTertiaryContainer,
    background = ShabBackground,
    onBackground = ShabOnBackground,
    surface = ShabSurface,
    onSurface = ShabOnSurface,
    surfaceVariant = ShabSurfaceVariant,
    onSurfaceVariant = ShabOnSurfaceVariant,
    outline = ShabOutline
)

val ZehnNamaShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp)
)

@Composable
fun ZehnNamaTheme(
    themeMode: ReaderThemeMode = ReaderThemeMode.KAGHAZ,
    content: @Composable () -> Unit
) {
    val colorScheme = when (themeMode) {
        ReaderThemeMode.KAGHAZ -> KaghazColorScheme
        ReaderThemeMode.SEPIA -> SepiaColorScheme
        ReaderThemeMode.SHAB -> ShabColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars =
                    themeMode != ReaderThemeMode.SHAB
                WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars =
                    themeMode != ReaderThemeMode.SHAB
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = ZehnNamaTypography,
        shapes = ZehnNamaShapes,
        content = content
    )
}
