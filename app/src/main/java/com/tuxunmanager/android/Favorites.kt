package com.tuxunmanager.android

/**
 * Favorites + history: plain list logic, no Android. Stored in
 * SharedPreferences as one string, paths joined by '\n'.
 * A stored path never contains '\n' (the file manager never
 * produces one), so split/join round-trips exactly.
 */
const val MAX_FAVORITES = 50
const val MAX_HISTORY = 20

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
