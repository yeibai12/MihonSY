package tachiyomi.presentation.core.components.material

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer

/** Reuse the clickable's interaction stream so a scroll cancellation releases the surface too. */
@Composable
fun Modifier.pressFeedback(interactions: InteractionSource, selected: Boolean = false): Modifier {
    val pressed by interactions.collectIsPressedAsState()
    val motion = MaterialTheme.motionScheme
    val scale by animateFloatAsState(
        targetValue = when {
            pressed -> 0.94f
            selected -> 0.97f
            else -> 1f
        },
        animationSpec = if (pressed) motion.fastSpatialSpec() else motion.defaultSpatialSpec(),
        label = "pressScale",
    )
    return graphicsLayer {
        scaleX = scale
        scaleY = scale
    }
}
