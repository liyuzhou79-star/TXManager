package com.tuxunmanager.android

/**
 * Swipe-to-select state machine (pure Kotlin, no Android imports).
 *
 * [selected] holds absolute paths; [anchor] is the last item added by a
 * swipe or a tap inside multi-select, and is the start point for a
 * hold-to-range-select.
 */
data class SwipeSelection(
    val selected: Set<String> = emptySet(),
    val anchor: String? = null
)

/**
 * One horizontal swipe on the item at [index] of the currently displayed
 * [items] (absolute paths, in display order).
 *
 * - First swipe (nothing selected yet): select just this item.
 * - Plain swipe (finger lifted right away): add this item, move the
 *   anchor to it.
 * - Hold swipe (finger stayed down ~400ms after the swipe): select the
 *   whole range from the anchor to this item, in either direction, and
 *   move the anchor to it. When there is no usable anchor, behaves
 *   like a plain swipe.
 *
 * An out-of-range index changes nothing.
 */
fun applySwipeSelect(
    current: SwipeSelection,
    items: List<String>,
    index: Int,
    hold: Boolean
): SwipeSelection {
    if (index !in items.indices) return current
    val path = items[index]
    if (current.selected.isEmpty()) {
        return SwipeSelection(setOf(path), path)
    }
    if (hold) {
        val anchorIndex = current.anchor?.let { items.indexOf(it) } ?: -1
        if (anchorIndex < 0) {
            return SwipeSelection(current.selected + path, path)
        }
        val from = minOf(anchorIndex, index)
        val to = maxOf(anchorIndex, index)
        val range = items.subList(from, to + 1).toSet()
        return SwipeSelection(current.selected + range, path)
    }
    return SwipeSelection(current.selected + path, path)
}

/**
 * Tap-toggle inside multi-select: add when missing, remove when present.
 * Adding moves the anchor to the tapped item; removing keeps the anchor.
 */
fun swipeTapToggle(current: SwipeSelection, path: String): SwipeSelection {
    return if (current.selected.contains(path)) {
        current.copy(selected = current.selected - path)
    } else {
        SwipeSelection(current.selected + path, path)
    }
}

/** Clear the whole multi-select state (navigation, cancel, ...). */
fun swipeClear(): SwipeSelection = SwipeSelection()
