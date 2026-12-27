package tachiyomi.presentation.core.components.material

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp

/** Use small inner corners between adjacent rows, and round the outside of a group. */
@Composable
fun Modifier.listSurface(
    first: Boolean = true,
    last: Boolean = true,
    selected: Boolean = false,
): Modifier {
    val top = if (first) 24.dp else 5.dp
    val bottom = if (last) 24.dp else 5.dp
    val colors = MaterialTheme.colorScheme
    val background by animateColorAsState(
        targetValue = if (selected) colors.secondaryContainer else colors.surfaceContainerLow,
        animationSpec = MaterialTheme.motionScheme.fastEffectsSpec(),
        label = "listSelection",
    )
    return padding(horizontal = 12.dp, vertical = if (first && last) 3.dp else 1.dp)
        .clip(RoundedCornerShape(top, top, bottom, bottom))
        .background(background)
}
