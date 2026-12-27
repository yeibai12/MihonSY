package eu.kanade.presentation.library.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import eu.kanade.presentation.util.LocalCoverMotion
import eu.kanade.presentation.util.sharedCover
import eu.kanade.tachiyomi.ui.library.LibraryItem
import tachiyomi.domain.library.model.LibraryManga
import tachiyomi.domain.manga.model.MangaCover

@Composable
internal fun LibraryCompactGrid(
    items: List<LibraryItem>,
    showTitle: Boolean,
    onOpenFeatured: (LibraryManga) -> Unit,
    columns: Int,
    contentPadding: PaddingValues,
    selection: Set<Long>,
    onClick: (LibraryManga) -> Unit,
    onLongClick: (LibraryManga) -> Unit,
    onClickContinueReading: ((LibraryManga) -> Unit)?,
    searchQuery: String?,
    onGlobalSearchClicked: () -> Unit,
) {
    val config = LocalConfiguration.current
    val motion = LocalCoverMotion.current
    val automatic = showTitle && columns == 0 && searchQuery == null
    val mosaic = automatic && config.screenWidthDp in 340..599 && config.fontScale <= 1.3f
    val recent = remember(items, automatic) {
        if (automatic) recentReading(items.map { it.libraryManga }) else emptyList()
    }
    val featureFirst = automatic && (items.size == 1 || (recent.isEmpty() && items.size != 2))
    val showShelf = featureFirst || recent.isNotEmpty()
    val offset = if (featureFirst) 1 else 0
    LazyLibraryGrid(
        mosaic = mosaic,
        modifier = Modifier.fillMaxSize(),
        columns = columns,
        contentPadding = contentPadding,
    ) {
        globalSearchItem(searchQuery, onGlobalSearchClicked)

        if (showShelf) {
            item(key = "readingShelf", span = { GridItemSpan(maxLineSpan) }) {
                ReadingShelf(
                    recent = recent,
                    first = items.first(),
                    selection = selection,
                    onClick = onClick,
                    onLongClick = onLongClick,
                    onRead = onOpenFeatured,
                )
            }
        }
        items(
            count = items.size - offset,
            key = { items[it + offset].id },
            span = if (mosaic) {
                { GridItemSpan(shelfSpan(it, items.size - offset)) }
            } else {
                null
            },
            contentType = { "library_compact_grid_item" },
        ) { index ->
            val libraryItem = items[index + offset]
            val manga = libraryItem.libraryManga.manga
            MangaCompactGridItem(
                modifier = Modifier.animateItem(),
                coverModifier = Modifier.sharedCover(manga.id, fromShelf = false),
                isSelected = manga.id in selection,
                title = manga.title.takeIf { showTitle },
                coverData = MangaCover(
                    mangaId = manga.id,
                    sourceId = manga.source,
                    isMangaFavorite = manga.favorite,
                    ogUrl = manga.thumbnailUrl,
                    lastModified = manga.coverLastModified,
                ),
                coverBadgeStart = {
                    DownloadsBadge(count = libraryItem.badges.downloadCount)
                    UnreadBadge(count = libraryItem.badges.unreadCount)
                },
                coverBadgeEnd = {
                    LanguageBadge(
                        isLocal = libraryItem.badges.isLocal,
                        sourceLanguage = libraryItem.badges.sourceLanguage,
                    )
                },
                onLongClick = { onLongClick(libraryItem.libraryManga) },
                onClick = {
                    motion?.origin?.fromShelf = false
                    onClick(libraryItem.libraryManga)
                },
                onClickContinueReading = if (onClickContinueReading != null && libraryItem.unreadCount > 0) {
                    { onClickContinueReading(libraryItem.libraryManga) }
                } else {
                    null
                },
            )
        }
    }
}
