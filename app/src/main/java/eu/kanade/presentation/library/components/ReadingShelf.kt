package eu.kanade.presentation.library.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import eu.kanade.presentation.components.ReadingProgress
import eu.kanade.presentation.manga.components.MangaCover
import eu.kanade.presentation.util.LocalCoverMotion
import eu.kanade.presentation.util.sharedCover
import eu.kanade.tachiyomi.ui.library.LibraryItem
import tachiyomi.domain.library.model.LibraryManga
import tachiyomi.i18n.MR
import tachiyomi.presentation.core.components.BadgeGroup
import tachiyomi.presentation.core.components.material.pressFeedback
import tachiyomi.presentation.core.i18n.stringResource
import kotlin.math.abs

/** Five covers use two rows of a six-column grid. Keep incomplete final rows balanced. */
internal fun shelfSpan(index: Int, count: Int): Int {
    // A remainder of one would leave an orphan. Lay out the final six as two rows of three.
    if (count > 1 && count % 5 == 1 && index >= count - 6) return 2
    val remaining = count - index + index % 5
    return when {
        remaining == 3 -> 2
        remaining == 4 || index % 5 < 2 -> 3
        else -> 2
    }
}

/** Maintain a bounded shortlist even for very large libraries. */
internal fun recentReading(books: List<LibraryManga>): List<LibraryManga> =
    buildList {
        for (book in books) {
            if (book.lastRead <= 0 || book.unreadCount <= 0) continue
            val index = indexOfFirst { it.lastRead < book.lastRead }.let { if (it < 0) size else it }
            if (index >= 5) continue
            add(index, book)
            if (size > 5) removeAt(5)
        }
    }

@Composable
internal fun ReadingShelf(
    recent: List<LibraryManga>,
    first: LibraryItem,
    selection: Set<Long>,
    onClick: (LibraryManga) -> Unit,
    onLongClick: (LibraryManga) -> Unit,
    onRead: (LibraryManga) -> Unit,
) {
    val motion = LocalCoverMotion.current
    val books = recent.ifEmpty { listOf(first.libraryManga) }
    val pager = rememberPagerState { books.size }
    Column(modifier = Modifier.padding(2.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        HorizontalPager(
            state = pager,
            key = { books[it].id },
            pageSpacing = 10.dp,
            contentPadding = PaddingValues(end = if (books.size > 1) 16.dp else 0.dp),
        ) { page ->
            val book = books[page]
            val interactions = remember { MutableInteractionSource() }
            val isSelected = book.id in selection
            val shape = MaterialTheme.shapes.extraLarge
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .graphicsLayer {
                        val distance = abs(pager.getOffsetDistanceInPages(page)).coerceAtMost(1f)
                        scaleY = 1f - distance * 0.1f
                        alpha = 1f - distance * 0.3f
                    }
                    .pressFeedback(interactions, isSelected)
                    .clip(shape)
                    .background(Color(0xFF1F2030))
                    .then(if (isSelected) Modifier.border(4.dp, MaterialTheme.colorScheme.primary, shape) else Modifier)
                    .semantics { selected = isSelected }
                    .combinedClickable(
                        interactionSource = interactions,
                        indication = LocalIndication.current,
                        onClick = {
                            motion?.origin?.fromShelf = true
                            onClick(book)
                        },
                        onLongClick = { onLongClick(book) },
                    ),
            ) {
                AsyncImage(
                    model = book.manga,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.matchParentSize().graphicsLayer {
                        translationX = pager.getOffsetDistanceInPages(page) * size.width * 0.12f
                        scaleX = 1.24f
                    },
                )
                Box(
                    Modifier.matchParentSize().background(
                        Brush.verticalGradient(
                            0f to Color.Black.copy(alpha = 0.16f),
                            0.34f to Color.Black.copy(alpha = 0.70f),
                            1f to Color(0xF810111A),
                        ),
                    ),
                )
                Row(
                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 54.dp, bottom = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.Bottom,
                ) {
                    MangaCover.Book(
                        data = book.manga,
                        modifier = Modifier.width(88.dp).sharedCover(book.id, fromShelf = true),
                        shape = MaterialTheme.shapes.medium,
                        contentDescription = null,
                    )
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = book.manga.title,
                            color = Color.White,
                            style = MaterialTheme.typography.titleLarge,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                        )
                        if (book.totalChapters > 0) {
                            Text(
                                text = "${stringResource(MR.strings.chapters)}   ${book.readCount} / ${book.totalChapters}",
                                color = Color.White.copy(alpha = 0.88f),
                                style = MaterialTheme.typography.labelLarge,
                            )
                            ReadingProgress(book.readCount, book.totalChapters, color = Color.White)
                        }
                        if (book.unreadCount > 0 && selection.isEmpty()) {
                            Button(
                                onClick = { onRead(book) },
                                modifier = Modifier.fillMaxWidth(),
                                shapes = ButtonDefaults.shapes(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                ),
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp),
                            ) {
                                Icon(Icons.Filled.PlayArrow, null, Modifier.size(20.dp))
                                val resume = book.lastRead > 0 || book.hasStarted
                                Text(
                                    stringResource(if (resume) MR.strings.action_resume else MR.strings.action_start),
                                    modifier = Modifier.padding(start = 6.dp),
                                )
                            }
                        }
                    }
                }
                if (recent.isEmpty()) {
                    BadgeGroup(Modifier.padding(14.dp)) {
                        DownloadsBadge(first.badges.downloadCount)
                        UnreadBadge(first.badges.unreadCount)
                        LanguageBadge(first.badges.isLocal, first.badges.sourceLanguage)
                    }
                } else {
                    Text(
                        text = stringResource(MR.strings.action_sort_last_read),
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.White,
                        modifier = Modifier.padding(14.dp)
                            .background(Color.Black.copy(alpha = 0.65f), CircleShape)
                            .padding(horizontal = 12.dp, vertical = 6.dp),
                    )
                }
            }
        }
        if (books.size > 1) {
            Row(Modifier.align(Alignment.CenterHorizontally), horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                repeat(books.size) { index ->
                    val active = index == pager.currentPage
                    val width by animateDpAsState(
                        if (active) 22.dp else 6.dp,
                        MaterialTheme.motionScheme.defaultSpatialSpec(),
                        label = "shelfPage",
                    )
                    val colors = MaterialTheme.colorScheme
                    Box(
                        Modifier.width(width).height(6.dp)
                            .background(if (active) colors.primary else colors.outlineVariant, CircleShape),
                    )
                }
            }
        }
    }
}
