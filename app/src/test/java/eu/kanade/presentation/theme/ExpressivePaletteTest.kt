package eu.kanade.presentation.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import eu.kanade.presentation.theme.colorscheme.TachiyomiColorScheme
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class ExpressivePaletteTest {
    @Test
    fun lightAndDarkTextStayLegible() {
        assertContrast(TachiyomiColorScheme.lightScheme)
        assertContrast(TachiyomiColorScheme.darkScheme)
    }

    @Test
    fun amoledPreservesBlackAndSeparatesElevatedSurfaces() {
        val scheme = TachiyomiColorScheme.getColorScheme(
            isDark = true,
            isAmoled = true,
            overrideDarkSurfaceContainers = true,
        )
        assertEquals(Color.Black, scheme.surface)
        assertTrue(scheme.surface.luminance() < scheme.surfaceContainerLow.luminance())
        assertTrue(scheme.surfaceContainerLow.luminance() < scheme.surfaceContainerHigh.luminance())
        assertContrast(scheme)
    }

    private fun assertContrast(scheme: ColorScheme) = with(scheme) {
        listOf(
            onPrimary to primary,
            onPrimaryContainer to primaryContainer,
            onSecondaryContainer to secondaryContainer,
            onTertiaryContainer to tertiaryContainer,
            onSurface to surface,
            onSurfaceVariant to surfaceContainerLow,
            primary to surfaceContainer,
            inverseOnSurface to inverseSurface,
        ).forEach { (text, fill) ->
            val a = text.luminance()
            val b = fill.luminance()
            val contrast = (maxOf(a, b) + 0.05f) / (minOf(a, b) + 0.05f)
            assertTrue(contrast >= 4.5f, "Contrast $contrast for $text on $fill")
        }
    }
}
