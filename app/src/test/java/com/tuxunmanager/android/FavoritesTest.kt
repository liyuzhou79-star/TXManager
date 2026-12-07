package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class FavoritesTest {

    @Test
    fun encodeDecodeRoundTrip() {
        val paths = listOf("/", "/storage/emulated/0", "/storage/emulated/0/Download")
        assertEquals(paths, decodePaths(encodePaths(paths)))
    }

    @Test
    fun decodeSkipsBlankLines() {
        assertEquals(
            listOf("/a", "/b"),
            decodePaths("/a\n\n/b\n")
        )
    }

    @Test
    fun decodeEmptyIsEmpty() {
        assertEquals(emptyList<String>(), decodePaths(""))
    }

    @Test
    fun addFavoritePrepends() {
        val next = addFavorite(listOf("/b", "/c"), "/a")
        assertEquals(listOf("/a", "/b", "/c"), next)
    }

    @Test
    fun addFavoriteDuplicateIsNoop() {
        val before = listOf("/a", "/b")
        assertEquals(before, addFavorite(before, "/a"))
    }

    @Test
    fun addFavoriteCapsAtFifty() {
        val full = (0 until MAX_FAVORITES).map { "/dir$it" }
        val next = addFavorite(full, "/new")
        assertEquals(MAX_FAVORITES, next.size)
        assertEquals("/new", next.first())
        assertTrue(!next.contains("/dir49"))
    }

    @Test
    fun addHistoryPrependsAndDedupes() {
        val next = addHistory(listOf("/a", "/b", "/c"), "/b")
        assertEquals(listOf("/b", "/a", "/c"), next)
    }

    @Test
    fun addHistoryCapsAtTwenty() {
        val full = (0 until MAX_HISTORY).map { "/dir$it" }
        val next = addHistory(full, "/new")
        assertEquals(MAX_HISTORY, next.size)
        assertEquals("/new", next.first())
        assertTrue(!next.contains("/dir19"))
    }

    @Test
    fun removePathDropsOnlyThatOne() {
        assertEquals(
            listOf("/a", "/c"),
            removePath(listOf("/a", "/b", "/c"), "/b")
        )
    }

    @Test
    fun removePathMissingIsNoop() {
        val before = listOf("/a", "/b")
        assertEquals(before, removePath(before, "/z"))
    }

    @Test
    fun addSearchHistoryPrependsAndTrims() {
        val next = addSearchHistory(listOf("onCreate"), "  MainActivity.Signature  ")
        assertEquals(listOf("MainActivity.Signature", "onCreate"), next)
    }

    @Test
    fun addSearchHistoryBlankIsNoop() {
        val before = listOf("onCreate")
        assertEquals(before, addSearchHistory(before, "   "))
        assertEquals(before, addSearchHistory(before, ""))
    }

    @Test
    fun addSearchHistoryDuplicateMovesToFront() {
        val next = addSearchHistory(
            listOf("onCreate", "Signature", "MainActivity.onCreate"), "Signature"
        )
        assertEquals(listOf("Signature", "onCreate", "MainActivity.onCreate"), next)
    }

    @Test
    fun addSearchHistoryCapsAtTen() {
        val full = (0 until MAX_DEX_SEARCH_HISTORY).map { "q$it" }
        val next = addSearchHistory(full, "qNew")
        assertEquals(MAX_DEX_SEARCH_HISTORY, next.size)
        assertEquals("qNew", next.first())
        assertTrue(!next.contains("q9"))
    }

    @Test
    fun addSearchHistoryKeepsQualifiedQueryAsIs() {
        val next = addSearchHistory(emptyList(), "HandwritingGestureApi34.Signature")
        assertEquals(listOf("HandwritingGestureApi34.Signature"), next)
    }

    @Test
    fun removeSearchHistoryRemovesMiddle() {
        val history = listOf("onCreate", "Signature", "MainActivity.onCreate")
        assertEquals(
            listOf("onCreate", "MainActivity.onCreate"),
            removeSearchHistory(history, "Signature")
        )
    }

    @Test
    fun removeSearchHistoryRemovesFirstAndLast() {
        val history = listOf("onCreate", "Signature", "MainActivity.onCreate")
        assertEquals(
            listOf("Signature", "MainActivity.onCreate"),
            removeSearchHistory(history, "onCreate")
        )
        assertEquals(
            listOf("onCreate", "Signature"),
            removeSearchHistory(history, "MainActivity.onCreate")
        )
    }

    @Test
    fun removeSearchHistoryMissingIsNoop() {
        val history = listOf("onCreate", "Signature")
        assertEquals(history, removeSearchHistory(history, "zzz"))
    }

    @Test
    fun removeSearchHistoryOnEmptyIsEmpty() {
        assertEquals(emptyList<String>(), removeSearchHistory(emptyList(), "onCreate"))
    }

    @Test
    fun stringSearchHistoryReusesAddSearchHistory() {
        // v0.1.62: the strings-group history uses the same
        // addSearchHistory (same trim / dedupe / cap 10) — only
        // the stored key differs.
        val next = addSearchHistory(listOf("nativeCanvas"), "  ModifierNodeElement  ")
        assertEquals(listOf("ModifierNodeElement", "nativeCanvas"), next)
        val full = (0 until MAX_DEX_SEARCH_HISTORY).map { "s$it" }
        val capped = addSearchHistory(full, "sNew")
        assertEquals(MAX_DEX_SEARCH_HISTORY, capped.size)
        assertTrue(!capped.contains("s9"))
    }

    @Test
    fun addFavoriteAcceptsFilePath() {
        // v0.1.74: a file path favorites the same way a directory
        // does — the stored list never cared which kind it is.
        val next = addFavorite(listOf("/dir"), "/notes/readme.txt")
        assertEquals(listOf("/notes/readme.txt", "/dir"), next)
        assertEquals(next, addFavorite(next, "/notes/readme.txt"))
    }

    @Test
    fun addHistoryRecordsOpenedFile() {
        // v0.1.74: opening a file records it in the same history
        // the visited directories live in — newest first, one
        // entry per path, re-opening moves it to the front.
        val next = addHistory(listOf("/a", "/b"), "/notes/readme.txt")
        assertEquals(listOf("/notes/readme.txt", "/a", "/b"), next)
        val moved = addHistory(next, "/a")
        assertEquals(listOf("/a", "/notes/readme.txt", "/b"), moved)
    }

    @Test
    fun addHistoryMixesFilesAndDirsWithinCap() {
        // v0.1.74: files and directories share the 20-entry cap —
        // a full list drops the oldest entry whichever kind it is.
        val full = (0 until MAX_HISTORY).map {
            if (it % 2 == 0) "/dir$it" else "/file$it.txt"
        }
        val next = addHistory(full, "/new.apk")
        assertEquals(MAX_HISTORY, next.size)
        assertEquals("/new.apk", next.first())
        assertTrue(!next.contains("/file19.txt"))
        assertTrue(next.contains("/dir18"))
    }
}
