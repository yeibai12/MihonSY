package tachiyomi.presentation.core.components.material

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

/** The front and back of the indicator travel at different speeds, including on interrupted taps. */
@Composable
fun NavigationBar(
    selectedIndex: Int,
    itemCount: Int,
    modifier: Modifier = Modifier,
    windowInsets: WindowInsets = NavigationBarDefaults.windowInsets,
    content: @Composable RowScope.() -> Unit,
) {
    val colors = MaterialTheme.colorScheme
    val target = selectedIndex.toFloat()
    val front by animateFloatAsState(target, MaterialTheme.motionScheme.fastSpatialSpec(), label = "navFront")
    val tail by animateFloatAsState(target, MaterialTheme.motionScheme.defaultSpatialSpec(), label = "navTail")
    Surface(
        color = colors.surfaceContainerHigh,
        border = BorderStroke(1.dp, colors.outlineVariant.copy(alpha = 0.55f)),
        shadowElevation = 4.dp,
        modifier = modifier
            .windowInsetsPadding(windowInsets)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        shape = CircleShape,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(5.dp)
                .selectableGroup()
                .drawBehind {
                    if (selectedIndex !in 0 until itemCount) return@drawBehind
                    val cell = size.width / itemCount
                    val start = minOf(front, tail).coerceAtLeast(0f) * cell
                    val end = ((maxOf(front, tail) + 1f) * cell).coerceAtMost(size.width)
                    drawRoundRect(
                        color = colors.primaryContainer,
                        topLeft = Offset(if (layoutDirection == LayoutDirection.Rtl) size.width - end else start, 0f),
                        size = Size(end - start, size.height),
                        cornerRadius = CornerRadius(size.height / 2),
                    )
                },
            content = content,
        )
    }
}
