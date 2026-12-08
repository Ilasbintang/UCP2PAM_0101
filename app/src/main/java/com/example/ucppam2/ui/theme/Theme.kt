package com.example.ucppam2.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColors = lightColorScheme(
    primary = Indigo,
    onPrimary = Color.White,
    primaryContainer = IndigoMuda,
    onPrimaryContainer = Color(0xFF12114A),
    secondary = Koral,
    onSecondary = Color.White,
    secondaryContainer = KoralMuda,
    onSecondaryContainer = Color(0xFF5A1405),
    tertiary = Teal,
    background = Lavender,
    onBackground = TeksGelap,
    surface = Color.White,
    onSurface = TeksGelap,
    surfaceVariant = Color(0xFFE8E7F3),
    onSurfaceVariant = Color(0xFF5B5A70),
    outline = Color(0xFFB4B3C9),
    outlineVariant = Color(0xFFDAD9EA),
    error = Color(0xFFB3261E),
    onError = Color.White,
    errorContainer = Color(0xFFFBE0DD),
    onErrorContainer = Color(0xFF410E0B)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFC0BFFF),
    onPrimary = Color(0xFF1E1D6B),
    primaryContainer = Color(0xFF34338A),
    onPrimaryContainer = IndigoMuda,
    secondary = Color(0xFFFFB4A4),
    onSecondary = Color(0xFF561100),
    secondaryContainer = Color(0xFF7A2410),
    onSecondaryContainer = KoralMuda,
    tertiary = Color(0xFF6FD6CB),
    background = Color(0xFF12121E),
    onBackground = Color(0xFFE6E5F2),
    surface = Color(0xFF1B1B2B),
    onSurface = Color(0xFFE6E5F2),
    surfaceVariant = Color(0xFF2B2B3F),
    onSurfaceVariant = Color(0xFFC5C4D8),
    outline = Color(0xFF918FA8),
    outlineVariant = Color(0xFF3A3A52),
    error = Color(0xFFF2B8B5),
    onError = Color(0xFF601410),
    errorContainer = Color(0xFF601410),
    onErrorContainer = Color(0xFFF9DEDC)
)

private val UcpPam2Shapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(20.dp)
)

@Composable
fun UcpPam2Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = UcpPam2Typography,
        shapes = UcpPam2Shapes,
        content = content
    )
}
