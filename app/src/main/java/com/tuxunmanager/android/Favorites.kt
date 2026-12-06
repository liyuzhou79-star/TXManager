package com.tuxunmanager.android

/**
 * Favorites + history: plain list logic, no Android. Stored in
 * SharedPreferences as one string, paths joined by '\n'.
 * A stored path never contains '\n' (the file manager never
 * produces one), so split/join round-trips exactly.
 */
const val MAX_FAVORITES = 50
const val MAX_HISTORY = 20

/** Dex search history (v0.1.61): the last few search terms,
 *  newest first, capped at [MAX_DEX_SEARCH_HISTORY]. A term
 *  never contains '\n' (the search field is single-line), so
 *  the same encodePaths / decodePaths round-trip applies. */
const val MAX_DEX_SEARCH_HISTORY = 10

/** Record a dex search term: blank (after trim) records
 *  nothing; already there -> moves to the front; oldest
 *  drops off past [MAX_DEX_SEARCH_HISTORY]. */
fun addSearchHistory(history: List<String>, query: String): List<String> {
    val trimmed = query.trim()
    if (trimmed.isEmpty()) return history
    return (listOf(trimmed) + history.filter { it != trimmed })
        .take(MAX_DEX_SEARCH_HISTORY)
}

/** Drop one dex search term (v0.1.62): long-press a history
 *  row deletes just that term; a term that is not there
 *  leaves the list unchanged. Same function serves both the
 *  main search history and the strings-group history. */
fun removeSearchHistory(history: List<String>, term: String): List<String> =
    history.filter { it != term }

fun encodePaths(paths: List<String>): String = paths.joinToString("\n")

fun decodePaths(raw: String): List<String> =
    raw.split("\n").filter { it.isNotEmpty() }

/** Add to favorites: already there -> unchanged; newest first;
 *  oldest drops off past [MAX_FAVORITES]. */
fun addFavorite(favorites: List<String>, path: String): List<String> {
    if (favorites.contains(path)) return favorites
    return (listOf(path) + favorites).take(MAX_FAVORITES)
}

/** Record a visited directory: most recent first, one entry per
 *  path (re-visiting moves it to the front), capped at
 *  [MAX_HISTORY]. */
fun addHistory(history: List<String>, path: String): List<String> =
    (listOf(path) + history.filter { it != path }).take(MAX_HISTORY)

fun removePath(paths: List<String>, path: String): List<String> =
    paths.filter { it != path }
