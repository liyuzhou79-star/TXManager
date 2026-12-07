package com.tuxunmanager.android

import android.content.Context

/** Small SharedPreferences store: language, theme and list sort. */
class Prefs(context: Context) {
    private val sp = context.getSharedPreferences("txmanager", Context.MODE_PRIVATE)

    var language: String
        get() = sp.getString(KEY_LANGUAGE, LANGUAGE_SYSTEM) ?: LANGUAGE_SYSTEM
        set(value) { sp.edit().putString(KEY_LANGUAGE, value).apply() }

    var theme: String
        get() = sp.getString(KEY_THEME, THEME_SYSTEM) ?: THEME_SYSTEM
        set(value) { sp.edit().putString(KEY_THEME, value).apply() }

    var sortMode: String
        get() = sp.getString(KEY_SORT, SORT_NAME) ?: SORT_NAME
        set(value) { sp.edit().putString(KEY_SORT, value).apply() }

    var sortAscending: Boolean
        get() = sp.getBoolean(KEY_SORT_ASC, true)
        set(value) { sp.edit().putBoolean(KEY_SORT_ASC, value).apply() }

    /** Favorites + history (v0.1.16): one string each, paths joined
     *  by '\n'; the pure encode/decode lives in Favorites.kt. */
    var favoritesRaw: String
        get() = sp.getString(KEY_FAVORITES, "") ?: ""
        set(value) { sp.edit().putString(KEY_FAVORITES, value).apply() }

    var historyRaw: String
        get() = sp.getString(KEY_HISTORY, "") ?: ""
        set(value) { sp.edit().putString(KEY_HISTORY, value).apply() }

    /** Dex search history (v0.1.61): recent search terms, one
     *  per line, newest first — same encoding as favorites /
     *  history above. */
    var dexSearchHistoryRaw: String
        get() = sp.getString(KEY_DEX_SEARCH_HISTORY, "") ?: ""
        set(value) { sp.edit().putString(KEY_DEX_SEARCH_HISTORY, value).apply() }

    /** Dex strings-group search history (v0.1.62): the small
     *  search box in the strings group keeps its own list —
     *  same encoding as the main search history, its own key,
     *  so the two lists never mix. */
    var dexStringSearchHistoryRaw: String
        get() = sp.getString(KEY_DEX_STRING_SEARCH_HISTORY, "") ?: ""
        set(value) { sp.edit().putString(KEY_DEX_STRING_SEARCH_HISTORY, value).apply() }

    /** About page "save log" switch (v0.1.87): off means a crash
     *  leaves no new record behind (the old record stays).
     *  Default on: same behaviour as before this switch existed. */
    var saveCrashLog: Boolean
        get() = sp.getBoolean(KEY_SAVE_CRASH_LOG, true)
        set(value) { sp.edit().putBoolean(KEY_SAVE_CRASH_LOG, value).apply() }

    companion object {
        const val LANGUAGE_SYSTEM = "system"
        const val LANGUAGE_ZH = "zh"
        const val LANGUAGE_EN = "en"

        const val THEME_SYSTEM = "system"
        const val THEME_LIGHT = "light"
        const val THEME_DARK = "dark"

        const val SORT_NAME = "name"
        const val SORT_DATE = "date"
        const val SORT_SIZE = "size"

        private const val KEY_LANGUAGE = "language"
        private const val KEY_THEME = "theme"
        private const val KEY_SORT = "sort"
        private const val KEY_SORT_ASC = "sort_asc"
        private const val KEY_FAVORITES = "favorites"
        private const val KEY_HISTORY = "history"
        private const val KEY_DEX_SEARCH_HISTORY = "dex_search_history"
        private const val KEY_DEX_STRING_SEARCH_HISTORY = "dex_string_search_history"
        private const val KEY_SAVE_CRASH_LOG = "save_crash_log"
    }
}
