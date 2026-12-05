package com.tuxunmanager.android

import java.io.File

/** Scroll position of a pane, captured when the swap button is hit so the
 *  other pane can jump to the same place. Raw LazyColumn values
 *  (first visible item index + scroll offset), so the other pane lands
 *  on exactly the same row. */
data class PaneScroll(val index: Int, val offset: Int)

data class PaneState(
    val current: File,
    val back: List<File> = emptyList(),
    val forward: List<File> = emptyList(),
    val selected: Set<String> = emptySet(),
    val query: String = "",
    /** Last swipe/tap-added item: start point for hold-to-range-select. */
    val anchor: String? = null,
    /** Set by "copy to other pane": the other pane scrolls here once. */
    val scrollTarget: PaneScroll? = null
)

/**
 * Copy [source]'s directory into this pane (the ⇄ button): the other pane
 * shows the same directory and scrolls to [scroll]; its own history keeps
 * the previous directory so back still works. Selection is cleared.
 */
fun PaneState.copyDirFrom(source: PaneState, scroll: PaneScroll): PaneState {
    return copy(
        back = back + current,
        forward = emptyList(),
        current = source.current,
        selected = emptySet(),
        query = "",
        anchor = null,
        scrollTarget = scroll
    )
}

/** Clear a consumed scroll target. */
fun PaneState.consumeScrollTarget(): PaneState = copy(scrollTarget = null)
