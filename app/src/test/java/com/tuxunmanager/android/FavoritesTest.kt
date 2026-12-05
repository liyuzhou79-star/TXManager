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
}
