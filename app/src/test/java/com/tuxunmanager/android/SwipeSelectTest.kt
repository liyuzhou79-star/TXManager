package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SwipeSelectTest {

    private val items = listOf("a", "b", "c", "d", "e")

    @Test
    fun `first swipe selects just that item and sets anchor`() {
        val next = applySwipeSelect(SwipeSelection(), items, 2, false)
        assertEquals(setOf("c"), next.selected)
        assertEquals("c", next.anchor)
    }

    @Test
    fun `plain swipe adds the item and moves anchor`() {
        val start = SwipeSelection(setOf("b"), "b")
        val next = applySwipeSelect(start, items, 4, false)
        assertEquals(setOf("b", "e"), next.selected)
        assertEquals("e", next.anchor)
    }

    @Test
    fun `plain swipe on an already selected item keeps it selected`() {
        val start = SwipeSelection(setOf("b", "d"), "b")
        val next = applySwipeSelect(start, items, 3, false)
        assertEquals(setOf("b", "d"), next.selected)
        assertEquals("d", next.anchor)
    }

    @Test
    fun `hold swipe selects the range forward from anchor`() {
        val start = SwipeSelection(setOf("b"), "b")
        val next = applySwipeSelect(start, items, 4, true)
        assertEquals(setOf("b", "c", "d", "e"), next.selected)
        assertEquals("e", next.anchor)
    }

    @Test
    fun `hold swipe selects the range backward from anchor`() {
        val start = SwipeSelection(setOf("d"), "d")
        val next = applySwipeSelect(start, items, 1, true)
        assertEquals(setOf("b", "c", "d"), next.selected)
        assertEquals("b", next.anchor)
    }

    @Test
    fun `hold swipe unions with the existing selection`() {
        val start = SwipeSelection(setOf("a", "e"), "e")
        val next = applySwipeSelect(start, items, 2, true)
        assertEquals(setOf("a", "c", "d", "e"), next.selected)
    }

    @Test
    fun `hold swipe with anchor not in the list behaves like a plain swipe`() {
        val start = SwipeSelection(setOf("z"), "z")
        val next = applySwipeSelect(start, items, 1, true)
        assertEquals(setOf("z", "b"), next.selected)
        assertEquals("b", next.anchor)
    }

    @Test
    fun `hold swipe on the anchor itself selects just the anchor`() {
        val start = SwipeSelection(setOf("c"), "c")
        val next = applySwipeSelect(start, items, 2, true)
        assertEquals(setOf("c"), next.selected)
        assertEquals("c", next.anchor)
    }

    @Test
    fun `out of range index changes nothing`() {
        val start = SwipeSelection(setOf("b"), "b")
        assertEquals(start, applySwipeSelect(start, items, 9, false))
        assertEquals(start, applySwipeSelect(start, items, -1, true))
        assertEquals(SwipeSelection(), applySwipeSelect(SwipeSelection(), items, 5, false))
    }

    @Test
    fun `empty list changes nothing`() {
        val start = SwipeSelection(setOf("b"), "b")
        assertEquals(start, applySwipeSelect(start, emptyList(), 0, false))
    }

    @Test
    fun `tap toggle adds and moves anchor, second tap removes`() {
        val added = swipeTapToggle(SwipeSelection(setOf("a"), "a"), "c")
        assertEquals(setOf("a", "c"), added.selected)
        assertEquals("c", added.anchor)
        val removed = swipeTapToggle(added, "c")
        assertEquals(setOf("a"), removed.selected)
        assertEquals("c", removed.anchor)
    }

    @Test
    fun `clear empties selection and anchor`() {
        assertEquals(SwipeSelection(), swipeClear())
    }
}
