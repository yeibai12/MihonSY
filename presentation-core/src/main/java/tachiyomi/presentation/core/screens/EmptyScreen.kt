package tachiyomi.presentation.core.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.icerock.moko.resources.StringResource
import tachiyomi.presentation.core.i18n.stringResource

data class EmptyScreenAction(
    val stringRes: StringResource,
    val icon: ImageVector,
    val onClick: () -> Unit,
)

@Composable
fun EmptyScreen(
    stringRes: StringResource,
    modifier: Modifier = Modifier,
    actions: List<EmptyScreenAction>? = null,
    icon: ImageVector = Icons.Outlined.SearchOff,
) {
    EmptyScreen(
        message = stringResource(stringRes),
        modifier = modifier,
        actions = actions,
        icon = icon,
    )
}

@Composable
fun EmptyScreen(
    message: String,
    modifier: Modifier = Modifier,
    actions: List<EmptyScreenAction>? = null,
    icon: ImageVector = Icons.Outlined.SearchOff,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        val entry = remember { Animatable(0f) }
        val motion = MaterialTheme.motionScheme
        LaunchedEffect(entry) { entry.animateTo(1f, motion.defaultSpatialSpec()) }
        Box(
            modifier = Modifier.size(124.dp).graphicsLayer {
                scaleX = 0.75f + entry.value * 0.25f
                scaleY = scaleX
                rotationZ = (1f - entry.value) * -15f
            },
            contentAlignment = Alignment.Center,
        ) {
            val colors = MaterialTheme.colorScheme
            Box(
                modifier = Modifier
                    .size(108.dp)
                    .rotate(-10f)
                    .background(colors.primaryContainer, MaterialShapes.Cookie9Sided.toShape()),
                contentAlignment = Alignment.Center,
            ) {
                Icon(icon, contentDescription = null, modifier = Modifier.size(52.dp), tint = colors.onPrimaryContainer)
            }
            Box(
                Modifier.align(Alignment.TopEnd)
                    .size(30.dp)
                    .background(colors.tertiary, MaterialShapes.Sunny.toShape()),
            )
            Box(
                Modifier.align(Alignment.BottomStart)
                    .size(18.dp)
                    .background(colors.secondary, MaterialShapes.Diamond.toShape()),
            )
        }
        Text(
            text = message,
            modifier = Modifier.widthIn(max = 420.dp).padding(top = 20.dp, bottom = 16.dp),
            style = if (message.length > 50) MaterialTheme.typography.bodyLarge else MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
        )
        actions?.forEachIndexed { index, action ->
            if (index == 0) {
                Button(onClick = action.onClick, shapes = ButtonDefaults.shapes()) {
                    ActionLabel(action)
                }
            } else {
                TextButton(onClick = action.onClick) { ActionLabel(action) }
            }
        }
    }
}

@Composable
private fun ActionLabel(action: EmptyScreenAction) {
    Icon(action.icon, contentDescription = null, modifier = Modifier.size(20.dp))
    Text(stringResource(action.stringRes), modifier = Modifier.padding(start = 8.dp), textAlign = TextAlign.Center)
}
