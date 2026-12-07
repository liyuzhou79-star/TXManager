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
 * Already showing the same directory (v0.1.91): only sync the scroll
 * position — pushing a duplicate on the back stack made one back press
 * go nowhere, and there is no selection to clear.
 */
fun PaneState.copyDirFrom(source: PaneState, scroll: PaneScroll): PaneState {
    if (source.current == current) return copy(scrollTarget = scroll)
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

/** Enter [dir]: push the current dir on the back stack, drop the
 *  forward stack, clear selection. The dir is canonicalized on
 *  entry, so a symlinked spelling (/sdcard) becomes the real path
 *  (/storage/emulated/0) and ".." walks the real chain. Entering
 *  the directory you are already in (v0.1.91) changes nothing:
 *  without this, tapping the drawer row for the current directory
 *  pushed a duplicate on the back stack and one back press went
 *  nowhere. Pure — the ViewModel only wraps it in a StateFlow update. */
fun PaneState.navigateTo(dir: File): PaneState {
    val target = canonicalDir(dir)
    if (target == current) return this
    return copy(
        back = back + current,
        forward = emptyList(),
        current = target,
        selected = emptySet(),
        query = "",
        anchor = null,
        scrollTarget = null
    )
}

/** One step back in this pane's own history, or this state unchanged
 *  when there is nothing to go back to. */
fun PaneState.stepBack(): PaneState {
    val prev = back.lastOrNull() ?: return this
    return copy(
        back = back.dropLast(1),
        forward = listOf(current) + forward,
        current = prev,
        selected = emptySet(),
        query = "",
        anchor = null,
        scrollTarget = null
    )
}

/** One step forward in this pane's own history, or unchanged. */
fun PaneState.stepForward(): PaneState {
    val next = forward.firstOrNull() ?: return this
    return copy(
        back = back + current,
        forward = forward.drop(1),
        current = next,
        selected = emptySet(),
        query = "",
        anchor = null,
        scrollTarget = null
    )
}

/** The parent of the current directory (canonical), or null at the
 *  filesystem root. */
fun PaneState.parentDir(): File? = canonicalDir(current).parentFile
