package eu.kanade.presentation.library.components

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import tachiyomi.domain.library.model.LibraryManga
import tachiyomi.domain.manga.model.Manga

class ReadingShelfTest {
    @Test
    fun rowsAreFullAndEvenExceptForASingleTrailingBook() {
        for (count in 1..100) {
            var used = 0
            var previous = 0
            repeat(count) { index ->
                val span = shelfSpan(index, count)
                assertTrue(span == 2 || span == 3)
                if (used != 0) assertEquals(previous, span)
                used += span
                assertTrue(used <= 6)
                if (used == 6) used = 0
                previous = span
            }
            assertEquals(if (count == 1) 3 else 0, used)
        }
    }

    @Test
    fun resumeIncludesPartialFirstChaptersButSkipsCompletedAndClearedHistory() {
        val books = listOf(
            book(1, lastRead = 100, read = 10),
            book(2, lastRead = 0, read = 3),
            book(3, lastRead = 10, read = 1),
            book(4, lastRead = 90, read = 0),
        )
        assertEquals(listOf(4L, 3L), recentReading(books).map { it.id })
        assertTrue(recentReading(emptyList()).isEmpty())
    }

    @Test
    fun resumeIsLimitedToFiveAndLeavesLibraryOrderUntouched() {
        val books = (1L..8L).map { book(it, it, 2) }
        assertEquals(listOf(8L, 7L, 6L, 5L, 4L), recentReading(books).map { it.id })
        assertEquals(1L, books.first().id)
    }

    private fun book(id: Long, lastRead: Long, read: Long) = LibraryManga(
        manga = Manga.create().copy(id = id),
        categories = emptyList(),
        totalChapters = 10,
        readCount = read,
        bookmarkCount = 0,
        latestUpload = 0,
        chapterFetchedAt = 0,
        lastRead = lastRead,
    )
}
