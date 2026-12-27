package eu.kanade.presentation.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
internal fun ReadingProgress(
    read: Long,
    total: Long,
    color: Color = MaterialTheme.colorScheme.primary,
) {
    var appeared by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { appeared = true }
    val fraction by animateFloatAsState(
        targetValue = if (appeared && total > 0) read.toFloat() / total else 0f,
        animationSpec = MaterialTheme.motionScheme.slowEffectsSpec(),
        label = "readingProgress",
    )
    LinearWavyProgressIndicator(
        progress = { fraction.coerceIn(0f, 1f) },
        modifier = Modifier.fillMaxWidth(),
        color = color,
        trackColor = color.copy(alpha = 0.32f),
        waveSpeed = 0.dp,
    )
}
