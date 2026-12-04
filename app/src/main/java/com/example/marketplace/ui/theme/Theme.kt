
package com.example.marketplace.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val MarketplaceDarkColorScheme = darkColorScheme(
    primary = NeonCyan,
    onPrimary = MarketplaceBackground,

    secondary = ElectricPurple,
    onSecondary = PrimaryText,

    tertiary = NeonBlue,
    onTertiary = PrimaryText,

    background = MarketplaceBackground,
    onBackground = PrimaryText,

    surface = MarketplaceSurface,
    onSurface = PrimaryText,

    surfaceVariant = MarketplaceCard,
    onSurfaceVariant = SecondaryText,

    outline = BorderColor,
    error = ErrorColor,
    onError = PrimaryText
)

@Composable
fun MarketPlaceTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MarketplaceDarkColorScheme,
        typography = Typography,
        content = content
    )
}
