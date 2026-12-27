package eu.kanade.presentation.util

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.BoundsTransform
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier

/** One manga can be visible twice. Remember which representation opened the details. */
internal class CoverOrigin(var fromShelf: Boolean = false)

internal class CoverMotion(
    val shared: SharedTransitionScope,
    val visibility: AnimatedVisibilityScope,
    val origin: CoverOrigin,
)

internal val LocalCoverLayout = staticCompositionLocalOf<SharedTransitionScope?> { null }
internal val LocalCoverMotion = staticCompositionLocalOf<CoverMotion?> { null }

private data class CoverKey(val mangaId: Long, val fromShelf: Boolean)

@Composable
internal fun Modifier.sharedCover(mangaId: Long, fromShelf: Boolean? = null): Modifier {
    val motion = LocalCoverMotion.current ?: return this
    val scheme = MaterialTheme.motionScheme
    with(motion.shared) {
        return sharedElement(
            sharedContentState = rememberSharedContentState(CoverKey(mangaId, fromShelf ?: motion.origin.fromShelf)),
            animatedVisibilityScope = motion.visibility,
            boundsTransform = BoundsTransform { _, _ -> scheme.defaultSpatialSpec() },
        )
    }
}
