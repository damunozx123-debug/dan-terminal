package com.dan.terminal.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val CircuitBackground = Color(0xFF0B0D13)
private val CircuitSurface = Color(0xFF151D2A)
private val CircuitSurfaceVariant = Color(0xFF202B3D)
private val CircuitText = Color(0xFFF0F4FA)
private val CircuitMuted = Color(0xFFAAB8CD)
private val CircuitCyan = Color(0xFF63F7FF)
private val CircuitGold = Color(0xFFF6BD70)
private val CircuitAmethyst = Color(0xFFB18BFA)
private val CircuitError = Color(0xFFFF8897)
private val CircuitErrorContainer = Color(0xFF421927)
private val CircuitOutline = Color(0xFF8799B3)

private val MidnightCircuitColors = darkColorScheme(
    primary = CircuitCyan, onPrimary = CircuitBackground,
    primaryContainer = CircuitSurfaceVariant, onPrimaryContainer = CircuitCyan,
    secondary = CircuitGold, onSecondary = CircuitBackground,
    secondaryContainer = CircuitSurfaceVariant, onSecondaryContainer = CircuitGold,
    tertiary = CircuitAmethyst, onTertiary = CircuitBackground,
    tertiaryContainer = CircuitSurfaceVariant, onTertiaryContainer = CircuitAmethyst,
    background = CircuitBackground, onBackground = CircuitText,
    surface = CircuitSurface, onSurface = CircuitText,
    surfaceVariant = CircuitSurfaceVariant, onSurfaceVariant = CircuitMuted,
    inverseSurface = CircuitText, inverseOnSurface = CircuitBackground, inversePrimary = CircuitBackground,
    error = CircuitError, onError = CircuitBackground,
    errorContainer = CircuitErrorContainer, onErrorContainer = CircuitText,
    outline = CircuitOutline, outlineVariant = CircuitSurfaceVariant,
    surfaceTint = CircuitCyan,
    surfaceDim = CircuitBackground, surfaceBright = CircuitSurfaceVariant,
    surfaceContainerLowest = CircuitBackground, surfaceContainerLow = CircuitSurface,
    surfaceContainer = CircuitSurface, surfaceContainerHigh = CircuitSurfaceVariant,
    surfaceContainerHighest = CircuitSurfaceVariant
)

@Composable
fun DanTerminalTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    midnightCircuit: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = when {
            midnightCircuit -> MidnightCircuitColors
            darkTheme -> darkColorScheme()
            else -> lightColorScheme()
        },
        content = content
    )
}
