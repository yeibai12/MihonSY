package eu.kanade.presentation.theme.colorscheme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/** Indigo, violet and teal with cool neutral surfaces. */
internal object TachiyomiColorScheme : BaseColorScheme() {

    override val darkScheme = darkColorScheme(
        primary = Color(0xFFBDC2FF),
        onPrimary = Color(0xFF1E2375),
        primaryContainer = Color(0xFF363B90),
        onPrimaryContainer = Color(0xFFE1E2FF),
        inversePrimary = Color(0xFF5056AC),
        secondary = Color(0xFFD1BCFF), // Unread badge
        onSecondary = Color(0xFF3B235F), // Unread badge text
        secondaryContainer = Color(0xFF523B78), // Navigation bar selector pill & pro
        onSecondaryContainer = Color(0xFFEADDFF), // Navigation bar selector icon
        tertiary = Color(0xFF72D9CB), // Downloaded badge
        onTertiary = Color(0xFF003731), // Downloaded badge text
        tertiaryContainer = Color(0xFF005047),
        onTertiaryContainer = Color(0xFF92F6E7),
        background = Color(0xFF11121C),
        onBackground = Color(0xFFE4E4F2),
        surface = Color(0xFF11121C),
        onSurface = Color(0xFFE4E4F2),
        surfaceVariant = Color(0xFF454653), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFFC6C5D6),
        surfaceTint = Color(0xFFBDC2FF),
        inverseSurface = Color(0xFFE4E4F2),
        inverseOnSurface = Color(0xFF2E303B),
        error = Color(0xFFFFB4AB),
        onError = Color(0xFF690005),
        errorContainer = Color(0xFF93000A),
        onErrorContainer = Color(0xFFFFDAD6),
        outline = Color(0xFF908F9F),
        outlineVariant = Color(0xFF464654),
        surfaceContainerLowest = Color(0xFF0D0E17),
        surfaceContainerLow = Color(0xFF191B27),
        surfaceContainer = Color(0xFF1F2130), // Navigation bar background
        surfaceContainerHigh = Color(0xFF2A2C3B),
        surfaceContainerHighest = Color(0xFF353747),
    )

    override val lightScheme = lightColorScheme(
        primary = Color(0xFF4851B7),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFE0E2FF),
        onPrimaryContainer = Color(0xFF252D8E),
        inversePrimary = Color(0xFFBDC2FF),
        secondary = Color(0xFF6B4D9D), // Unread badge
        onSecondary = Color(0xFFFFFFFF), // Unread badge text
        secondaryContainer = Color(0xFFEBDDFF), // Navigation bar selector pill & progress indicator (remaining)
        onSecondaryContainer = Color(0xFF4D307B), // Navigation bar selector icon
        tertiary = Color(0xFF006B61), // Downloaded badge
        onTertiary = Color(0xFFFFFFFF), // Downloaded badge text
        tertiaryContainer = Color(0xFF97F3E2),
        onTertiaryContainer = Color(0xFF005047),
        background = Color(0xFFF8F8FF),
        onBackground = Color(0xFF191B29),
        surface = Color(0xFFF8F8FF),
        onSurface = Color(0xFF191B29),
        surfaceVariant = Color(0xFFE3E3F1), // Navigation bar background (ThemePrefWidget)
        onSurfaceVariant = Color(0xFF454656),
        surfaceTint = Color(0xFF4851B7),
        inverseSurface = Color(0xFF2E303B),
        inverseOnSurface = Color(0xFFF2F0FF),
        error = Color(0xFFBA1A1A),
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFFDAD6),
        onErrorContainer = Color(0xFF410002),
        outline = Color(0xFF767687),
        outlineVariant = Color(0xFFC6C5D6),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        surfaceContainerLow = Color(0xFFF1F1FB),
        surfaceContainer = Color(0xFFEBEBF7), // Navigation bar background
        surfaceContainerHigh = Color(0xFFE5E5F3),
        surfaceContainerHighest = Color(0xFFDEDFED),
    )
}
