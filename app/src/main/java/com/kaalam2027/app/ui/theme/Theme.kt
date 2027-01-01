package com.kaalam2027.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.kaalam2027.app.model.AccentTheme

@Composable
fun KaalamTheme(
    darkTheme: Boolean = true,
    accent: AccentTheme = AccentTheme.GOLD_TEAL,
    content: @Composable () -> Unit
) {
    val primary = when (accent) {
        AccentTheme.GOLD_TEAL -> Color(0xFF14B8A6)
        AccentTheme.EMERALD -> Color(0xFF10B981)
        AccentTheme.OCEAN_BLUE -> Color(0xFF0EA5E9)
        AccentTheme.MAROON -> Color(0xFFBE123C)
    }
    val secondary = Color(0xFFF59E0B)
    val scheme = if (darkTheme) {
        darkColorScheme(
            primary = primary,
            secondary = secondary,
            background = Color(0xFF0B1120),
            surface = Color(0xFF111827)
        )
    } else {
        lightColorScheme(
            primary = primary,
            secondary = secondary,
            background = Color(0xFFFAF8F5),
            surface = Color(0xFFFFFFFF)
        )
    }
    MaterialTheme(colorScheme = scheme, content = content)
}
