package eu.kanade.presentation.manga

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import eu.kanade.presentation.components.ReadingProgress
import eu.kanade.tachiyomi.ui.manga.MangaScreenModel
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.i18n.stringResource

@Composable
internal fun ChapterProgress(state: MangaScreenModel.State.Success, onRead: (() -> Unit)?) {
    val total = state.chapters.size
    if (total == 0) return
    val read = remember(state.chapters) { state.chapters.count { it.chapter.read } }
    val started = read > 0 || state.chapters.any { it.chapter.lastPageRead > 0L }
    Column(
        modifier = Modifier
            .padding(horizontal = 12.dp, vertical = 4.dp)
            .background(MaterialTheme.colorScheme.surfaceContainer, MaterialTheme.shapes.large)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            AnimatedContent(
                targetState = read,
                transitionSpec = {
                    val direction = if (initialState < targetState) 1 else -1
                    (slideInVertically { direction * it } + fadeIn()) togetherWith
                        (slideOutVertically { -direction * it } + fadeOut())
                },
                label = "chaptersRead",
            ) {
                Text(
                    text = it.toString(),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
            Text(
                text = "/ $total",
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(stringResource(MR.strings.chapters), style = MaterialTheme.typography.labelLarge)
        }
        ReadingProgress(read.toLong(), total.toLong())
        if (onRead != null) {
            Button(
                onClick = onRead,
                shapes = ButtonDefaults.shapes(),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Icon(Icons.Filled.PlayArrow, null, Modifier.size(20.dp))
                Text(
                    text = stringResource(if (started) MR.strings.action_resume else MR.strings.action_start),
                    modifier = Modifier.padding(start = 6.dp),
                )
            }
        }
    }
}
