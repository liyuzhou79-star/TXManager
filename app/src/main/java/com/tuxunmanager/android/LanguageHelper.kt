package com.tuxunmanager.android

import android.content.Context
import android.content.res.Configuration
import java.util.Locale

/** Apply the saved language by wrapping the base context. */
fun wrapContextWithLanguage(base: Context): Context {
    val code = Prefs(base).language
    if (code == Prefs.LANGUAGE_SYSTEM) {
        // Back to following the system: restore the process default
        // locale too, so it does not stay stuck on a language the
        // user picked earlier and then switched away from.
        Locale.setDefault(base.resources.configuration.locales[0])
        return base
    }
    val locale = Locale.forLanguageTag(code)
    Locale.setDefault(locale)
    val config = Configuration(base.resources.configuration)
    config.setLocale(locale)
    return base.createConfigurationContext(config)
}
