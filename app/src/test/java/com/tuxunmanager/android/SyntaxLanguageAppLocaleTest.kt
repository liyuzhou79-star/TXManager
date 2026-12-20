package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageAppLocaleTest: applocale audit tests
 * in v0.1.399 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageAppLocaleTest {

    @Test
    fun applocale399KotlinJavaScala() {
        // v0.1.399 applocale audit: Kotlin getOverrideLocaleConfig and autoStoreLocales, Java AppLocalesMetadataHolderService, Scala getOverrideLocaleConfig, LocaleManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "LocaleManager", "val", "LocaleConfig", "val", "LocaleList", "val", "LocaleListCompat", "val", "AppCompatDelegate", "val", "AppLocalesMetadataHolderService", "val", "Locale", "val", "ConfigurationCompat", "val", "ResourcesCompat", "val", "getApplicationLocales", "val", "setApplicationLocales", "val", "getSystemLocales", "val", "getOverrideLocaleConfig", "val", "setOverrideLocaleConfig", "val", "getSupportedLocales", "val", "getDefaultLocale", "val", "autoStoreLocales", "val", "localeConfig", "val", "val", "getConfigurationLocales", "val", "getLocales", "val", "setLocales", "val", "forLanguageTags", "val", "toLanguageTags", "val", "getEmptyLocaleList", "val", "getAdjustedDefault", "val", "getFirstMatch", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: LocaleManager = x; val a1: LocaleConfig = x; val a2: LocaleList = x; val a3: LocaleListCompat = x; val a4: AppCompatDelegate = x; val a5: AppLocalesMetadataHolderService = x; val a6: Locale = x; val a7: ConfigurationCompat = x; val a8: ResourcesCompat = x; val a9: getApplicationLocales = x; val a10: setApplicationLocales = x; val a11: getSystemLocales = x; val a12: getOverrideLocaleConfig = x; val a13: setOverrideLocaleConfig = x; val a14: getSupportedLocales = x; val a15: getDefaultLocale = x; val a16: autoStoreLocales = x; val a17: localeConfig = x; val a18: locales_config = x; val a19: getConfigurationLocales = x; val a20: getLocales = x; val a21: setLocales = x; val a22: forLanguageTags = x; val a23: toLanguageTags = x; val a24: getEmptyLocaleList = x; val a25: getAdjustedDefault = x; val a26: getFirstMatch = x; val a27: unwrap = x; val a28: wrap = x; val a29: locale = x; val a30: language = x; val a31: locales = x; val a32: app = x; val a33: android = x; val a34: androidx = x; val a35: appcompat = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: LocaleManager = x; val a1: LocaleConfig = x; val a2: LocaleList = x; val a3: LocaleListCompat = x; val a4: AppCompatDelegate = x; val a5: AppLocalesMetadataHolderService = x; val a6: Locale = x; val a7: ConfigurationCompat = x; val a8: ResourcesCompat = x; val a9: getApplicationLocales = x; val a10: setApplicationLocales = x; val a11: getSystemLocales = x; val a12: getOverrideLocaleConfig = x; val a13: setOverrideLocaleConfig = x; val a14: getSupportedLocales = x; val a15: getDefaultLocale = x; val a16: autoStoreLocales = x; val a17: localeConfig = x; val a18: locales_config = x; val a19: getConfigurationLocales = x; val a20: getLocales = x; val a21: setLocales = x; val a22: forLanguageTags = x; val a23: toLanguageTags = x; val a24: getEmptyLocaleList = x; val a25: getAdjustedDefault = x; val a26: getFirstMatch = x; val a27: unwrap = x; val a28: wrap = x; val a29: locale = x; val a30: language = x; val a31: locales = x; val a32: app = x; val a33: android = x; val a34: androidx = x; val a35: appcompat = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "applicationLocales", "val", "systemLocales", "val", "supportedLocales", "val", "defaultLocale", "val", "overrideLocaleConfig", "val", "LOCALE_SERVICE", "val", "ACTION_LOCALE_CHANGED", "val", "getLocale", "val", "setLocale", "val", "val", "val", "val", "val", "val", "createConfigurationContext", "val", "updateConfiguration", "val", "getDisplayLanguage", "val", "toLanguageTag", "val", "forLanguageTag", "val", "val", "val", "val", "indexOf", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: ApplicationLocales = x; val a1: AppLocales = x; val a2: LocaleInfo = x; val a3: SupportedLocales = x; val a4: DefaultLocale = x; val a5: SystemLocales = x; val a6: OverrideLocaleConfig = x; val a7: getApplicationLocale = x; val a8: setApplicationLocale = x; val a9: applicationLocales = x; val a10: systemLocales = x; val a11: supportedLocales = x; val a12: defaultLocale = x; val a13: overrideLocaleConfig = x; val a14: LOCALE_SERVICE = x; val a15: ACTION_LOCALE_CHANGED = x; val a16: getLocale = x; val a17: setLocale = x; val a18: LocaleManagerService = x; val a19: ILocaleManager = x; val a20: perAppLanguage = x; val a21: appLanguage = x; val a22: applicationLanguage = x; val a23: createConfigurationContext = x; val a24: updateConfiguration = x; val a25: getDisplayLanguage = x; val a26: toLanguageTag = x; val a27: forLanguageTag = x; val a28: getDefault = x; val a29: setDefault = x; val a30: isEmpty = x; val a31: indexOf = x; val a32: locale = x; val a33: language = x; val a34: locales = x; val a35: app = x; val a36: android = x; val a37: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ApplicationLocales = x; val a1: AppLocales = x; val a2: LocaleInfo = x; val a3: SupportedLocales = x; val a4: DefaultLocale = x; val a5: SystemLocales = x; val a6: OverrideLocaleConfig = x; val a7: getApplicationLocale = x; val a8: setApplicationLocale = x; val a9: applicationLocales = x; val a10: systemLocales = x; val a11: supportedLocales = x; val a12: defaultLocale = x; val a13: overrideLocaleConfig = x; val a14: LOCALE_SERVICE = x; val a15: ACTION_LOCALE_CHANGED = x; val a16: getLocale = x; val a17: setLocale = x; val a18: LocaleManagerService = x; val a19: ILocaleManager = x; val a20: perAppLanguage = x; val a21: appLanguage = x; val a22: applicationLanguage = x; val a23: createConfigurationContext = x; val a24: updateConfiguration = x; val a25: getDisplayLanguage = x; val a26: toLanguageTag = x; val a27: forLanguageTag = x; val a28: getDefault = x; val a29: setDefault = x; val a30: isEmpty = x; val a31: indexOf = x; val a32: locale = x; val a33: language = x; val a34: locales = x; val a35: app = x; val a36: android = x; val a37: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("LocaleManager", "null", "LocaleConfig", "null", "LocaleList", "null", "LocaleListCompat", "null", "AppCompatDelegate", "null", "AppLocalesMetadataHolderService", "null", "Locale", "null", "ConfigurationCompat", "null", "ResourcesCompat", "null", "getApplicationLocales", "null", "setApplicationLocales", "null", "getSystemLocales", "null", "getOverrideLocaleConfig", "null", "setOverrideLocaleConfig", "null", "getSupportedLocales", "null", "getDefaultLocale", "null", "autoStoreLocales", "null", "localeConfig", "null", "null", "getConfigurationLocales", "null", "getLocales", "null", "setLocales", "null", "forLanguageTags", "null", "toLanguageTags", "null", "getEmptyLocaleList", "null", "getAdjustedDefault", "null", "getFirstMatch", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("LocaleManager a0 = null; LocaleConfig a1 = null; LocaleList a2 = null; LocaleListCompat a3 = null; AppCompatDelegate a4 = null; AppLocalesMetadataHolderService a5 = null; Locale a6 = null; ConfigurationCompat a7 = null; ResourcesCompat a8 = null; getApplicationLocales a9 = null; setApplicationLocales a10 = null; getSystemLocales a11 = null; getOverrideLocaleConfig a12 = null; setOverrideLocaleConfig a13 = null; getSupportedLocales a14 = null; getDefaultLocale a15 = null; autoStoreLocales a16 = null; localeConfig a17 = null; locales_config a18 = null; getConfigurationLocales a19 = null; getLocales a20 = null; setLocales a21 = null; forLanguageTags a22 = null; toLanguageTags a23 = null; getEmptyLocaleList a24 = null; getAdjustedDefault a25 = null; getFirstMatch a26 = null; unwrap a27 = null; wrap a28 = null; locale a29 = null; language a30 = null; locales a31 = null; app a32 = null; android a33 = null; androidx a34 = null; appcompat a35 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("LocaleManager a0 = null; LocaleConfig a1 = null; LocaleList a2 = null; LocaleListCompat a3 = null; AppCompatDelegate a4 = null; AppLocalesMetadataHolderService a5 = null; Locale a6 = null; ConfigurationCompat a7 = null; ResourcesCompat a8 = null; getApplicationLocales a9 = null; setApplicationLocales a10 = null; getSystemLocales a11 = null; getOverrideLocaleConfig a12 = null; setOverrideLocaleConfig a13 = null; getSupportedLocales a14 = null; getDefaultLocale a15 = null; autoStoreLocales a16 = null; localeConfig a17 = null; locales_config a18 = null; getConfigurationLocales a19 = null; getLocales a20 = null; setLocales a21 = null; forLanguageTags a22 = null; toLanguageTags a23 = null; getEmptyLocaleList a24 = null; getAdjustedDefault a25 = null; getFirstMatch a26 = null; unwrap a27 = null; wrap a28 = null; locale a29 = null; language a30 = null; locales a31 = null; app a32 = null; android a33 = null; androidx a34 = null; appcompat a35 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "applicationLocales", "null", "systemLocales", "null", "supportedLocales", "null", "defaultLocale", "null", "overrideLocaleConfig", "null", "LOCALE_SERVICE", "null", "ACTION_LOCALE_CHANGED", "null", "getLocale", "null", "setLocale", "null", "null", "null", "null", "null", "null", "createConfigurationContext", "null", "updateConfiguration", "null", "getDisplayLanguage", "null", "toLanguageTag", "null", "forLanguageTag", "null", "null", "null", "isEmpty", "null", "indexOf", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("ApplicationLocales a0 = null; AppLocales a1 = null; LocaleInfo a2 = null; SupportedLocales a3 = null; DefaultLocale a4 = null; SystemLocales a5 = null; OverrideLocaleConfig a6 = null; getApplicationLocale a7 = null; setApplicationLocale a8 = null; applicationLocales a9 = null; systemLocales a10 = null; supportedLocales a11 = null; defaultLocale a12 = null; overrideLocaleConfig a13 = null; LOCALE_SERVICE a14 = null; ACTION_LOCALE_CHANGED a15 = null; getLocale a16 = null; setLocale a17 = null; LocaleManagerService a18 = null; ILocaleManager a19 = null; perAppLanguage a20 = null; appLanguage a21 = null; applicationLanguage a22 = null; createConfigurationContext a23 = null; updateConfiguration a24 = null; getDisplayLanguage a25 = null; toLanguageTag a26 = null; forLanguageTag a27 = null; getDefault a28 = null; setDefault a29 = null; isEmpty a30 = null; indexOf a31 = null; locale a32 = null; language a33 = null; locales a34 = null; app a35 = null; android a36 = null; androidx a37 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("ApplicationLocales a0 = null; AppLocales a1 = null; LocaleInfo a2 = null; SupportedLocales a3 = null; DefaultLocale a4 = null; SystemLocales a5 = null; OverrideLocaleConfig a6 = null; getApplicationLocale a7 = null; setApplicationLocale a8 = null; applicationLocales a9 = null; systemLocales a10 = null; supportedLocales a11 = null; defaultLocale a12 = null; overrideLocaleConfig a13 = null; LOCALE_SERVICE a14 = null; ACTION_LOCALE_CHANGED a15 = null; getLocale a16 = null; setLocale a17 = null; LocaleManagerService a18 = null; ILocaleManager a19 = null; perAppLanguage a20 = null; appLanguage a21 = null; applicationLanguage a22 = null; createConfigurationContext a23 = null; updateConfiguration a24 = null; getDisplayLanguage a25 = null; toLanguageTag a26 = null; forLanguageTag a27 = null; getDefault a28 = null; setDefault a29 = null; isEmpty a30 = null; indexOf a31 = null; locale a32 = null; language a33 = null; locales a34 = null; app a35 = null; android a36 = null; androidx a37 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "LocaleManager", "null", "val", "LocaleConfig", "null", "val", "LocaleList", "null", "val", "LocaleListCompat", "null", "val", "AppCompatDelegate", "null", "val", "AppLocalesMetadataHolderService", "null", "val", "Locale", "null", "val", "ConfigurationCompat", "null", "val", "ResourcesCompat", "null", "val", "getApplicationLocales", "null", "val", "setApplicationLocales", "null", "val", "getSystemLocales", "null", "val", "getOverrideLocaleConfig", "null", "val", "setOverrideLocaleConfig", "null", "val", "getSupportedLocales", "null", "val", "getDefaultLocale", "null", "val", "autoStoreLocales", "null", "val", "localeConfig", "null", "val", "null", "val", "getConfigurationLocales", "null", "val", "getLocales", "null", "val", "setLocales", "null", "val", "forLanguageTags", "null", "val", "toLanguageTags", "null", "val", "getEmptyLocaleList", "null", "val", "getAdjustedDefault", "null", "val", "getFirstMatch", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: LocaleManager = null; val a1: LocaleConfig = null; val a2: LocaleList = null; val a3: LocaleListCompat = null; val a4: AppCompatDelegate = null; val a5: AppLocalesMetadataHolderService = null; val a6: Locale = null; val a7: ConfigurationCompat = null; val a8: ResourcesCompat = null; val a9: getApplicationLocales = null; val a10: setApplicationLocales = null; val a11: getSystemLocales = null; val a12: getOverrideLocaleConfig = null; val a13: setOverrideLocaleConfig = null; val a14: getSupportedLocales = null; val a15: getDefaultLocale = null; val a16: autoStoreLocales = null; val a17: localeConfig = null; val a18: locales_config = null; val a19: getConfigurationLocales = null; val a20: getLocales = null; val a21: setLocales = null; val a22: forLanguageTags = null; val a23: toLanguageTags = null; val a24: getEmptyLocaleList = null; val a25: getAdjustedDefault = null; val a26: getFirstMatch = null; val a27: unwrap = null; val a28: wrap = null; val a29: locale = null; val a30: language = null; val a31: locales = null; val a32: app = null; val a33: android = null; val a34: androidx = null; val a35: appcompat = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: LocaleManager = null; val a1: LocaleConfig = null; val a2: LocaleList = null; val a3: LocaleListCompat = null; val a4: AppCompatDelegate = null; val a5: AppLocalesMetadataHolderService = null; val a6: Locale = null; val a7: ConfigurationCompat = null; val a8: ResourcesCompat = null; val a9: getApplicationLocales = null; val a10: setApplicationLocales = null; val a11: getSystemLocales = null; val a12: getOverrideLocaleConfig = null; val a13: setOverrideLocaleConfig = null; val a14: getSupportedLocales = null; val a15: getDefaultLocale = null; val a16: autoStoreLocales = null; val a17: localeConfig = null; val a18: locales_config = null; val a19: getConfigurationLocales = null; val a20: getLocales = null; val a21: setLocales = null; val a22: forLanguageTags = null; val a23: toLanguageTags = null; val a24: getEmptyLocaleList = null; val a25: getAdjustedDefault = null; val a26: getFirstMatch = null; val a27: unwrap = null; val a28: wrap = null; val a29: locale = null; val a30: language = null; val a31: locales = null; val a32: app = null; val a33: android = null; val a34: androidx = null; val a35: appcompat = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "applicationLocales", "null", "val", "systemLocales", "null", "val", "supportedLocales", "null", "val", "defaultLocale", "null", "val", "overrideLocaleConfig", "null", "val", "LOCALE_SERVICE", "null", "val", "ACTION_LOCALE_CHANGED", "null", "val", "getLocale", "null", "val", "setLocale", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "createConfigurationContext", "null", "val", "updateConfiguration", "null", "val", "getDisplayLanguage", "null", "val", "toLanguageTag", "null", "val", "forLanguageTag", "null", "val", "null", "val", "null", "val", "isEmpty", "null", "val", "indexOf", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: ApplicationLocales = null; val a1: AppLocales = null; val a2: LocaleInfo = null; val a3: SupportedLocales = null; val a4: DefaultLocale = null; val a5: SystemLocales = null; val a6: OverrideLocaleConfig = null; val a7: getApplicationLocale = null; val a8: setApplicationLocale = null; val a9: applicationLocales = null; val a10: systemLocales = null; val a11: supportedLocales = null; val a12: defaultLocale = null; val a13: overrideLocaleConfig = null; val a14: LOCALE_SERVICE = null; val a15: ACTION_LOCALE_CHANGED = null; val a16: getLocale = null; val a17: setLocale = null; val a18: LocaleManagerService = null; val a19: ILocaleManager = null; val a20: perAppLanguage = null; val a21: appLanguage = null; val a22: applicationLanguage = null; val a23: createConfigurationContext = null; val a24: updateConfiguration = null; val a25: getDisplayLanguage = null; val a26: toLanguageTag = null; val a27: forLanguageTag = null; val a28: getDefault = null; val a29: setDefault = null; val a30: isEmpty = null; val a31: indexOf = null; val a32: locale = null; val a33: language = null; val a34: locales = null; val a35: app = null; val a36: android = null; val a37: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ApplicationLocales = null; val a1: AppLocales = null; val a2: LocaleInfo = null; val a3: SupportedLocales = null; val a4: DefaultLocale = null; val a5: SystemLocales = null; val a6: OverrideLocaleConfig = null; val a7: getApplicationLocale = null; val a8: setApplicationLocale = null; val a9: applicationLocales = null; val a10: systemLocales = null; val a11: supportedLocales = null; val a12: defaultLocale = null; val a13: overrideLocaleConfig = null; val a14: LOCALE_SERVICE = null; val a15: ACTION_LOCALE_CHANGED = null; val a16: getLocale = null; val a17: setLocale = null; val a18: LocaleManagerService = null; val a19: ILocaleManager = null; val a20: perAppLanguage = null; val a21: appLanguage = null; val a22: applicationLanguage = null; val a23: createConfigurationContext = null; val a24: updateConfiguration = null; val a25: getDisplayLanguage = null; val a26: toLanguageTag = null; val a27: forLanguageTag = null; val a28: getDefault = null; val a29: setDefault = null; val a30: isEmpty = null; val a31: indexOf = null; val a32: locale = null; val a33: language = null; val a34: locales = null; val a35: app = null; val a36: android = null; val a37: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun applocale399JsSwiftGroovyObjc() {
        // v0.1.399 applocale audit: JS window dyes as before and LocaleManager stays plain, Swift LocaleManager stays plain, Groovy AppLocalesMetadataHolderService dyes, ObjC LocaleManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "languages", "const", "true"),
            keywords("const a0 = LocaleManager; const a1 = getApplicationLocales; const a2 = setApplicationLocales; const a3 = LocaleListCompat; const a4 = autoStoreLocales; const a5 = locale; const a6 = language; const a7 = window; const a8 = navigator; const a9 = languages; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = LocaleManager; const a1 = getApplicationLocales; const a2 = setApplicationLocales; const a3 = LocaleListCompat; const a4 = autoStoreLocales; const a5 = locale; const a6 = language; const a7 = window; const a8 = navigator; const a9 = languages; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "languages", "const", "true"),
            keywords("const a0 = LocaleManager; const a1 = getApplicationLocales; const a2 = setApplicationLocales; const a3 = LocaleListCompat; const a4 = autoStoreLocales; const a5 = locale; const a6 = language; const a7 = window; const a8 = navigator; const a9 = languages; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = LocaleManager; const a1 = getApplicationLocales; const a2 = setApplicationLocales; const a3 = LocaleListCompat; const a4 = autoStoreLocales; const a5 = locale; const a6 = language; const a7 = window; const a8 = navigator; const a9 = languages; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "languages", "const", "boolean", "true"),
            keywords("let a0: LocaleManager = x; let a1: getApplicationLocales = x; let a2: setApplicationLocales = x; let a3: LocaleListCompat = x; let a4: autoStoreLocales = x; let a5: locale = x; let a6: language = x; let a7: window = x; let a8: navigator = x; let a9: languages = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: LocaleManager = x; let a1: getApplicationLocales = x; let a2: setApplicationLocales = x; let a3: LocaleListCompat = x; let a4: autoStoreLocales = x; let a5: locale = x; let a6: language = x; let a7: window = x; let a8: navigator = x; let a9: languages = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "languages", "const", "boolean", "true"),
            keywords("let a0: LocaleManager = x; let a1: getApplicationLocales = x; let a2: setApplicationLocales = x; let a3: LocaleListCompat = x; let a4: autoStoreLocales = x; let a5: locale = x; let a6: language = x; let a7: window = x; let a8: navigator = x; let a9: languages = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: LocaleManager = x; let a1: getApplicationLocales = x; let a2: setApplicationLocales = x; let a3: LocaleListCompat = x; let a4: autoStoreLocales = x; let a5: locale = x; let a6: language = x; let a7: window = x; let a8: navigator = x; let a9: languages = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "preferredLocalizations", "var", "preferredLanguages", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: LocaleManager = x; var a1: getApplicationLocales = x; var a2: setApplicationLocales = x; var a3: preferredLocalizations = x; var a4: preferredLanguages = x; var a5: AppleLanguages = x; var a6: locale = x; var a7: language = x; var a8: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: LocaleManager = x; var a1: getApplicationLocales = x; var a2: setApplicationLocales = x; var a3: preferredLocalizations = x; var a4: preferredLanguages = x; var a5: AppleLanguages = x; var a6: locale = x; var a7: language = x; var a8: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "preferredLocalizations", "var", "preferredLanguages", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: LocaleManager = x; var a1: getApplicationLocales = x; var a2: setApplicationLocales = x; var a3: preferredLocalizations = x; var a4: preferredLanguages = x; var a5: AppleLanguages = x; var a6: locale = x; var a7: language = x; var a8: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: LocaleManager = x; var a1: getApplicationLocales = x; var a2: setApplicationLocales = x; var a3: preferredLocalizations = x; var a4: preferredLanguages = x; var a5: AppleLanguages = x; var a6: locale = x; var a7: language = x; var a8: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("LocaleManager", "null", "LocaleConfig", "null", "LocaleList", "null", "LocaleListCompat", "null", "AppCompatDelegate", "null", "AppLocalesMetadataHolderService", "null", "Locale", "null", "ConfigurationCompat", "null", "ResourcesCompat", "null", "getApplicationLocales", "null", "setApplicationLocales", "null", "getSystemLocales", "null", "getOverrideLocaleConfig", "null", "setOverrideLocaleConfig", "null", "getSupportedLocales", "null", "getDefaultLocale", "null", "autoStoreLocales", "null", "localeConfig", "null", "null", "getConfigurationLocales", "null", "getLocales", "null", "setLocales", "null", "forLanguageTags", "null", "toLanguageTags", "null", "getEmptyLocaleList", "null", "getAdjustedDefault", "null", "getFirstMatch", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("LocaleManager a0 = null; LocaleConfig a1 = null; LocaleList a2 = null; LocaleListCompat a3 = null; AppCompatDelegate a4 = null; AppLocalesMetadataHolderService a5 = null; Locale a6 = null; ConfigurationCompat a7 = null; ResourcesCompat a8 = null; getApplicationLocales a9 = null; setApplicationLocales a10 = null; getSystemLocales a11 = null; getOverrideLocaleConfig a12 = null; setOverrideLocaleConfig a13 = null; getSupportedLocales a14 = null; getDefaultLocale a15 = null; autoStoreLocales a16 = null; localeConfig a17 = null; locales_config a18 = null; getConfigurationLocales a19 = null; getLocales a20 = null; setLocales a21 = null; forLanguageTags a22 = null; toLanguageTags a23 = null; getEmptyLocaleList a24 = null; getAdjustedDefault a25 = null; getFirstMatch a26 = null; unwrap a27 = null; wrap a28 = null; locale a29 = null; language a30 = null; locales a31 = null; app a32 = null; android a33 = null; androidx a34 = null; appcompat a35 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("LocaleManager a0 = null; LocaleConfig a1 = null; LocaleList a2 = null; LocaleListCompat a3 = null; AppCompatDelegate a4 = null; AppLocalesMetadataHolderService a5 = null; Locale a6 = null; ConfigurationCompat a7 = null; ResourcesCompat a8 = null; getApplicationLocales a9 = null; setApplicationLocales a10 = null; getSystemLocales a11 = null; getOverrideLocaleConfig a12 = null; setOverrideLocaleConfig a13 = null; getSupportedLocales a14 = null; getDefaultLocale a15 = null; autoStoreLocales a16 = null; localeConfig a17 = null; locales_config a18 = null; getConfigurationLocales a19 = null; getLocales a20 = null; setLocales a21 = null; forLanguageTags a22 = null; toLanguageTags a23 = null; getEmptyLocaleList a24 = null; getAdjustedDefault a25 = null; getFirstMatch a26 = null; unwrap a27 = null; wrap a28 = null; locale a29 = null; language a30 = null; locales a31 = null; app a32 = null; android a33 = null; androidx a34 = null; appcompat a35 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "applicationLocales", "null", "systemLocales", "null", "supportedLocales", "null", "defaultLocale", "null", "overrideLocaleConfig", "null", "LOCALE_SERVICE", "null", "ACTION_LOCALE_CHANGED", "null", "getLocale", "null", "setLocale", "null", "null", "null", "null", "null", "null", "createConfigurationContext", "null", "updateConfiguration", "null", "getDisplayLanguage", "null", "toLanguageTag", "null", "forLanguageTag", "null", "null", "null", "null", "indexOf", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("ApplicationLocales a0 = null; AppLocales a1 = null; LocaleInfo a2 = null; SupportedLocales a3 = null; DefaultLocale a4 = null; SystemLocales a5 = null; OverrideLocaleConfig a6 = null; getApplicationLocale a7 = null; setApplicationLocale a8 = null; applicationLocales a9 = null; systemLocales a10 = null; supportedLocales a11 = null; defaultLocale a12 = null; overrideLocaleConfig a13 = null; LOCALE_SERVICE a14 = null; ACTION_LOCALE_CHANGED a15 = null; getLocale a16 = null; setLocale a17 = null; LocaleManagerService a18 = null; ILocaleManager a19 = null; perAppLanguage a20 = null; appLanguage a21 = null; applicationLanguage a22 = null; createConfigurationContext a23 = null; updateConfiguration a24 = null; getDisplayLanguage a25 = null; toLanguageTag a26 = null; forLanguageTag a27 = null; getDefault a28 = null; setDefault a29 = null; isEmpty a30 = null; indexOf a31 = null; locale a32 = null; language a33 = null; locales a34 = null; app a35 = null; android a36 = null; androidx a37 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("ApplicationLocales a0 = null; AppLocales a1 = null; LocaleInfo a2 = null; SupportedLocales a3 = null; DefaultLocale a4 = null; SystemLocales a5 = null; OverrideLocaleConfig a6 = null; getApplicationLocale a7 = null; setApplicationLocale a8 = null; applicationLocales a9 = null; systemLocales a10 = null; supportedLocales a11 = null; defaultLocale a12 = null; overrideLocaleConfig a13 = null; LOCALE_SERVICE a14 = null; ACTION_LOCALE_CHANGED a15 = null; getLocale a16 = null; setLocale a17 = null; LocaleManagerService a18 = null; ILocaleManager a19 = null; perAppLanguage a20 = null; appLanguage a21 = null; applicationLanguage a22 = null; createConfigurationContext a23 = null; updateConfiguration a24 = null; getDisplayLanguage a25 = null; toLanguageTag a26 = null; forLanguageTag a27 = null; getDefault a28 = null; setDefault a29 = null; isEmpty a30 = null; indexOf a31 = null; locale a32 = null; language a33 = null; locales a34 = null; app a35 = null; android a36 = null; androidx a37 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "preferredLocalizations", "nil", "preferredLanguages", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("LocaleManager *a0 = nil; getApplicationLocales *a1 = nil; setApplicationLocales *a2 = nil; preferredLocalizations *a3 = nil; preferredLanguages *a4 = nil; AppleLanguages *a5 = nil; locale *a6 = nil; language *a7 = nil; foundation *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("LocaleManager *a0 = nil; getApplicationLocales *a1 = nil; setApplicationLocales *a2 = nil; preferredLocalizations *a3 = nil; preferredLanguages *a4 = nil; AppleLanguages *a5 = nil; locale *a6 = nil; language *a7 = nil; foundation *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "preferredLocalizations", "nil", "preferredLanguages", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("LocaleManager *a0 = nil; getApplicationLocales *a1 = nil; setApplicationLocales *a2 = nil; preferredLocalizations *a3 = nil; preferredLanguages *a4 = nil; AppleLanguages *a5 = nil; locale *a6 = nil; language *a7 = nil; foundation *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("LocaleManager *a0 = nil; getApplicationLocales *a1 = nil; setApplicationLocales *a2 = nil; preferredLocalizations *a3 = nil; preferredLanguages *a4 = nil; AppleLanguages *a5 = nil; locale *a6 = nil; language *a7 = nil; foundation *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun applocale399DartCsHtmlPythonConfirm() {
        // v0.1.399 applocale audit: Dart supportedLocales dyes as before and LocaleManager stays plain, C# ApplicationLanguages stays plain; HTML data-applocale and applocale dye as before, Python LocaleManager stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "supportedLocales", "var", "localeResolutionCallback", "var", "localizationsDelegates", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: LocaleManager = x; var a1: getApplicationLocales = x; var a2: setApplicationLocales = x; var a3: supportedLocales = x; var a4: localeResolutionCallback = x; var a5: localizationsDelegates = x; var a6: locale = x; var a7: language = x; var a8: flutter = x; var a9: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: LocaleManager = x; var a1: getApplicationLocales = x; var a2: setApplicationLocales = x; var a3: supportedLocales = x; var a4: localeResolutionCallback = x; var a5: localizationsDelegates = x; var a6: locale = x; var a7: language = x; var a8: flutter = x; var a9: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "supportedLocales", "var", "localeResolutionCallback", "var", "localizationsDelegates", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: LocaleManager = x; var a1: getApplicationLocales = x; var a2: setApplicationLocales = x; var a3: supportedLocales = x; var a4: localeResolutionCallback = x; var a5: localizationsDelegates = x; var a6: locale = x; var a7: language = x; var a8: flutter = x; var a9: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: LocaleManager = x; var a1: getApplicationLocales = x; var a2: setApplicationLocales = x; var a3: supportedLocales = x; var a4: localeResolutionCallback = x; var a5: localizationsDelegates = x; var a6: locale = x; var a7: language = x; var a8: flutter = x; var a9: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("LocaleManager a0 = null; getApplicationLocales a1 = null; setApplicationLocales a2 = null; ApplicationLanguages a3 = null; PrimaryLanguageOverride a4 = null; locale a5 = null; language a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("LocaleManager a0 = null; getApplicationLocales a1 = null; setApplicationLocales a2 = null; ApplicationLanguages a3 = null; PrimaryLanguageOverride a4 = null; locale a5 = null; language a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("LocaleManager a0 = null; getApplicationLocales a1 = null; setApplicationLocales a2 = null; ApplicationLanguages a3 = null; PrimaryLanguageOverride a4 = null; locale a5 = null; language a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("LocaleManager a0 = null; getApplicationLocales a1 = null; setApplicationLocales a2 = null; ApplicationLanguages a3 = null; PrimaryLanguageOverride a4 = null; locale a5 = null; language a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-applocale", "applocale", "</div", "<script", "</script"),
            keywords("<div data-applocale=\"app\" applocale=\"x\"></div><script>const a = applocale;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-applocale=\"app\" applocale=\"x\"></div><script>const a = applocale;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-applocale", "applocale", "</div", "<script", "</script"),
            keywords("<div data-applocale=\"app\" applocale=\"x\"></div><script>const a = applocale;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-applocale=\"app\" applocale=\"x\"></div><script>const a = applocale;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = LocaleManager\nb = getApplicationLocales\nc = locale\nd = language\ne = locales\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = LocaleManager\nb = getApplicationLocales\nc = locale\nd = language\ne = locales\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = LocaleManager\nb = getApplicationLocales\nc = locale\nd = language\ne = locales\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = LocaleManager\nb = getApplicationLocales\nc = locale\nd = language\ne = locales\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: AppLocaleScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: AppLocaleScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 399\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 399\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 399\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 399\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = AppLocaleScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AppLocaleScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 399; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 399; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 399\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 399\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 399\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 399\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 399; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 399; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 399; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 399; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf("SELECT", "FROM", "WHERE", "TRUE"),
            keywords("SELECT name FROM t WHERE flag = TRUE;", SyntaxLanguage.SQL)
        )
        assertEquals(
            listOf<String>(),
            strings("SELECT name FROM t WHERE flag = TRUE;", SyntaxLanguage.SQL)
        )
        assertEquals(
            listOf("printf"),
            keywords("printf \"x\"\nz=true", SyntaxLanguage.SHELL)
        )
        assertEquals(
            listOf("\"x\""),
            strings("printf \"x\"\nz=true", SyntaxLanguage.SHELL)
        )
        assertEquals(
            listOf("a", "color", "@media", "a", "color"),
            keywords("a { color: black; } @media (hover: hover) { a { color: black; } }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf<String>(),
            strings("a { color: black; } @media (hover: hover) { a { color: black; } }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: AppLocaleScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: AppLocaleScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 399\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 399\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 399\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 399\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = AppLocaleScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AppLocaleScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 399; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 399; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 399\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 399\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 399\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 399\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 399; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 399; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 399; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 399; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf("SELECT", "FROM", "WHERE", "TRUE"),
            keywords("SELECT name FROM t WHERE flag = TRUE;", SyntaxLanguage.SQL)
        )
        assertEquals(
            listOf<String>(),
            strings("SELECT name FROM t WHERE flag = TRUE;", SyntaxLanguage.SQL)
        )
        assertEquals(
            listOf("printf"),
            keywords("printf \"x\"\nz=true", SyntaxLanguage.SHELL)
        )
        assertEquals(
            listOf("\"x\""),
            strings("printf \"x\"\nz=true", SyntaxLanguage.SHELL)
        )
        assertEquals(
            listOf("a", "color", "@media", "a", "color"),
            keywords("a { color: black; } @media (hover: hover) { a { color: black; } }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf<String>(),
            strings("a { color: black; } @media (hover: hover) { a { color: black; } }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label: x\nflag: true", SyntaxLanguage.YAML)
        )
        assertEquals(
            listOf<String>(),
            strings("label: x\nflag: true", SyntaxLanguage.YAML)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label = \"x\"\nflag = true", SyntaxLanguage.TOML)
        )
        assertEquals(
            listOf("\"x\""),
            strings("label = \"x\"\nflag = true", SyntaxLanguage.TOML)
        )
        assertEquals(
            listOf("true"),
            keywords("{\"label\": \"x\", \"flag\": true}", SyntaxLanguage.JSON)
        )
        assertEquals(
            listOf("\"label\"", "\"x\"", "\"flag\""),
            strings("{\"label\": \"x\", \"flag\": true}", SyntaxLanguage.JSON)
        )
        assertEquals(
            listOf("<config", "label", "</config"),
            keywords("<config label=\"x\">true</config>", SyntaxLanguage.XML)
        )
        assertEquals(
            listOf("\"x\""),
            strings("<config label=\"x\">true</config>", SyntaxLanguage.XML)
        )
        assertEquals(
            listOf("**bold**"),
            keywords("Label **bold** true", SyntaxLanguage.MARKDOWN)
        )
        assertEquals(
            listOf<String>(),
            strings("Label **bold** true", SyntaxLanguage.MARKDOWN)
        )
        assertEquals(
            listOf("--- a/src/Main.kt", "+++ b/src/Main.kt"),
            keywords("--- a/src/Main.kt\n+++ b/src/Main.kt\n+val y = true", SyntaxLanguage.DIFF)
        )
        assertEquals(
            listOf<String>(),
            strings("--- a/src/Main.kt\n+++ b/src/Main.kt\n+val y = true", SyntaxLanguage.DIFF)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label=x\nflag=true", SyntaxLanguage.INI)
        )
        assertEquals(
            listOf<String>(),
            strings("label=x\nflag=true", SyntaxLanguage.INI)
        )
        assertEquals(
            listOf("inc", "eax", "ret"),
            keywords("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            strings("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            keywords("AppLocaleScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AppLocaleScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label: x\nflag: true", SyntaxLanguage.YAML)
        )
        assertEquals(
            listOf<String>(),
            strings("label: x\nflag: true", SyntaxLanguage.YAML)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label = \"x\"\nflag = true", SyntaxLanguage.TOML)
        )
        assertEquals(
            listOf("\"x\""),
            strings("label = \"x\"\nflag = true", SyntaxLanguage.TOML)
        )
        assertEquals(
            listOf("true"),
            keywords("{\"label\": \"x\", \"flag\": true}", SyntaxLanguage.JSON)
        )
        assertEquals(
            listOf("\"label\"", "\"x\"", "\"flag\""),
            strings("{\"label\": \"x\", \"flag\": true}", SyntaxLanguage.JSON)
        )
        assertEquals(
            listOf("<config", "label", "</config"),
            keywords("<config label=\"x\">true</config>", SyntaxLanguage.XML)
        )
        assertEquals(
            listOf("\"x\""),
            strings("<config label=\"x\">true</config>", SyntaxLanguage.XML)
        )
        assertEquals(
            listOf("**bold**"),
            keywords("Label **bold** true", SyntaxLanguage.MARKDOWN)
        )
        assertEquals(
            listOf<String>(),
            strings("Label **bold** true", SyntaxLanguage.MARKDOWN)
        )
        assertEquals(
            listOf("--- a/src/Main.kt", "+++ b/src/Main.kt"),
            keywords("--- a/src/Main.kt\n+++ b/src/Main.kt\n+val y = true", SyntaxLanguage.DIFF)
        )
        assertEquals(
            listOf<String>(),
            strings("--- a/src/Main.kt\n+++ b/src/Main.kt\n+val y = true", SyntaxLanguage.DIFF)
        )
        assertEquals(
            listOf("label", "flag", "true"),
            keywords("label=x\nflag=true", SyntaxLanguage.INI)
        )
        assertEquals(
            listOf<String>(),
            strings("label=x\nflag=true", SyntaxLanguage.INI)
        )
        assertEquals(
            listOf("inc", "eax", "ret"),
            keywords("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            strings("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            keywords("AppLocaleScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AppLocaleScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
