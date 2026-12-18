package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageWallpaperTest: wallpaper and live-wallpaper audit
 * tests in v0.1.371 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in their own
 * class). */
class SyntaxLanguageWallpaperTest {

    @Test
    fun wallpaper371KotlinJavaScala() {
        // v0.1.371 wallpaper audit: Kotlin WallpaperManager and getWallpaperInfo, Java WallpaperManager, Scala WallpaperManager, onCreateEngine dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "WallpaperManager", "val", "WallpaperService", "val", "WallpaperInfo", "val", "WallpaperColors", "val", "WallpaperDescription", "val", "WallpaperInstance", "val", "OnColorsChangedListener", "val", "getWallpaperInfo", "val", "getWallpaperColors", "val", "getWallpaperFile", "val", "getWallpaperId", "val", "getBuiltInDrawable", "val", "getCropAndSetWallpaperIntent", "val", "setBitmap", "val", "setStream", "val", "setResource", "val", "clearWallpaper", "val", "clearWallpaperOffsets", "val", "forgetLoadedWallpaper", "val", "suggestDesiredDimensions", "val", "getDesiredMinimumWidth", "val", "getDesiredMinimumHeight", "val", "setWallpaperOffsets", "val", "setWallpaperOffsetSteps", "val", "sendWallpaperCommand", "val", "addOnColorsChangedListener", "val", "removeOnColorsChangedListener", "val", "isWallpaperSupported", "val", "isSetWallpaperAllowed", "val", "hasResourceWallpaper", "val", "setWallpaperComponent", "val", "peekDrawable", "val", "getDrawable", "val", "peekFastDrawable", "val", "getFastDrawable", "val", "onCreateEngine", "val", "onApplyWallpaper", "val", "onComputeColors", "val", "onVisibilityChanged", "val", "onOffsetsChanged", "val", "onTouchEvent", "val", "onCommand", "val", "onSurfaceCreated", "val", "onSurfaceChanged", "val", "onSurfaceDestroyed", "val", "onSurfaceRedrawNeeded", "val", "onDesiredSizeChanged", "val", "isPreview", "val", "setTouchEventsEnabled", "val", "setOffsetNotificationsEnabled", "val", "getSurfaceHolder", "val", "notifyColorsChanged", "val", "getWallpaperFlags", "val", "onWallpaperFlagsChanged", "val", "isInAmbientMode", "val", "onAmbientModeChanged", "val", "loadThumbnail", "val", "loadLabel", "val", "loadDescription", "val", "loadAuthor", "val", "loadContextDescription", "val", "getSettingsActivity", "val", "getSettingsSliceUri", "val", "getShowMetadataInPreview", "val", "getServiceName", "val", "getServiceInfo", "val", "FLAG_SYSTEM", "val", "FLAG_LOCK", "val", "ACTION_CHANGE_LIVE_WALLPAPER", "val", "ACTION_CROP_AND_SET_WALLPAPER", "val", "ACTION_LIVE_WALLPAPER_CHOOSER", "val", "EXTRA_LIVE_WALLPAPER_COMPONENT", "val", "WALLPAPER_PREVIEW_META_DATA", "val", "COMMAND_TAP", "val", "COMMAND_SECONDARY_TAP", "val", "COMMAND_DROP", "val", "SERVICE_INTERFACE", "val", "SERVICE_META_DATA", "val", "HINT_SUPPORTS_DARK_TEXT", "val", "HINT_SUPPORTS_DARK_THEME", "val", "WALLPAPER_SERVICE", "val", "SET_WALLPAPER", "val", "SET_WALLPAPER_HINTS", "val", "BIND_WALLPAPER", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: WallpaperManager = x; val a1: WallpaperService = x; val a2: WallpaperInfo = x; val a3: WallpaperColors = x; val a4: WallpaperDescription = x; val a5: WallpaperInstance = x; val a6: OnColorsChangedListener = x; val a7: getWallpaperInfo = x; val a8: getWallpaperColors = x; val a9: getWallpaperFile = x; val a10: getWallpaperId = x; val a11: getBuiltInDrawable = x; val a12: getCropAndSetWallpaperIntent = x; val a13: setBitmap = x; val a14: setStream = x; val a15: setResource = x; val a16: clearWallpaper = x; val a17: clearWallpaperOffsets = x; val a18: forgetLoadedWallpaper = x; val a19: suggestDesiredDimensions = x; val a20: getDesiredMinimumWidth = x; val a21: getDesiredMinimumHeight = x; val a22: setWallpaperOffsets = x; val a23: setWallpaperOffsetSteps = x; val a24: sendWallpaperCommand = x; val a25: addOnColorsChangedListener = x; val a26: removeOnColorsChangedListener = x; val a27: isWallpaperSupported = x; val a28: isSetWallpaperAllowed = x; val a29: hasResourceWallpaper = x; val a30: setWallpaperComponent = x; val a31: peekDrawable = x; val a32: getDrawable = x; val a33: peekFastDrawable = x; val a34: getFastDrawable = x; val a35: onCreateEngine = x; val a36: onApplyWallpaper = x; val a37: onComputeColors = x; val a38: onVisibilityChanged = x; val a39: onOffsetsChanged = x; val a40: onTouchEvent = x; val a41: onCommand = x; val a42: onSurfaceCreated = x; val a43: onSurfaceChanged = x; val a44: onSurfaceDestroyed = x; val a45: onSurfaceRedrawNeeded = x; val a46: onDesiredSizeChanged = x; val a47: isPreview = x; val a48: setTouchEventsEnabled = x; val a49: setOffsetNotificationsEnabled = x; val a50: getSurfaceHolder = x; val a51: notifyColorsChanged = x; val a52: getWallpaperFlags = x; val a53: onWallpaperFlagsChanged = x; val a54: isInAmbientMode = x; val a55: onAmbientModeChanged = x; val a56: loadThumbnail = x; val a57: loadLabel = x; val a58: loadDescription = x; val a59: loadAuthor = x; val a60: loadContextDescription = x; val a61: getSettingsActivity = x; val a62: getSettingsSliceUri = x; val a63: getShowMetadataInPreview = x; val a64: getServiceName = x; val a65: getServiceInfo = x; val a66: FLAG_SYSTEM = x; val a67: FLAG_LOCK = x; val a68: ACTION_CHANGE_LIVE_WALLPAPER = x; val a69: ACTION_CROP_AND_SET_WALLPAPER = x; val a70: ACTION_LIVE_WALLPAPER_CHOOSER = x; val a71: EXTRA_LIVE_WALLPAPER_COMPONENT = x; val a72: WALLPAPER_PREVIEW_META_DATA = x; val a73: COMMAND_TAP = x; val a74: COMMAND_SECONDARY_TAP = x; val a75: COMMAND_DROP = x; val a76: SERVICE_INTERFACE = x; val a77: SERVICE_META_DATA = x; val a78: HINT_SUPPORTS_DARK_TEXT = x; val a79: HINT_SUPPORTS_DARK_THEME = x; val a80: WALLPAPER_SERVICE = x; val a81: SET_WALLPAPER = x; val a82: SET_WALLPAPER_HINTS = x; val a83: BIND_WALLPAPER = x; val a84: wallpaper = x; val a85: liveWallpaper = x; val a86: Engine = x; val a87: android = x; val a88: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WallpaperManager = x; val a1: WallpaperService = x; val a2: WallpaperInfo = x; val a3: WallpaperColors = x; val a4: WallpaperDescription = x; val a5: WallpaperInstance = x; val a6: OnColorsChangedListener = x; val a7: getWallpaperInfo = x; val a8: getWallpaperColors = x; val a9: getWallpaperFile = x; val a10: getWallpaperId = x; val a11: getBuiltInDrawable = x; val a12: getCropAndSetWallpaperIntent = x; val a13: setBitmap = x; val a14: setStream = x; val a15: setResource = x; val a16: clearWallpaper = x; val a17: clearWallpaperOffsets = x; val a18: forgetLoadedWallpaper = x; val a19: suggestDesiredDimensions = x; val a20: getDesiredMinimumWidth = x; val a21: getDesiredMinimumHeight = x; val a22: setWallpaperOffsets = x; val a23: setWallpaperOffsetSteps = x; val a24: sendWallpaperCommand = x; val a25: addOnColorsChangedListener = x; val a26: removeOnColorsChangedListener = x; val a27: isWallpaperSupported = x; val a28: isSetWallpaperAllowed = x; val a29: hasResourceWallpaper = x; val a30: setWallpaperComponent = x; val a31: peekDrawable = x; val a32: getDrawable = x; val a33: peekFastDrawable = x; val a34: getFastDrawable = x; val a35: onCreateEngine = x; val a36: onApplyWallpaper = x; val a37: onComputeColors = x; val a38: onVisibilityChanged = x; val a39: onOffsetsChanged = x; val a40: onTouchEvent = x; val a41: onCommand = x; val a42: onSurfaceCreated = x; val a43: onSurfaceChanged = x; val a44: onSurfaceDestroyed = x; val a45: onSurfaceRedrawNeeded = x; val a46: onDesiredSizeChanged = x; val a47: isPreview = x; val a48: setTouchEventsEnabled = x; val a49: setOffsetNotificationsEnabled = x; val a50: getSurfaceHolder = x; val a51: notifyColorsChanged = x; val a52: getWallpaperFlags = x; val a53: onWallpaperFlagsChanged = x; val a54: isInAmbientMode = x; val a55: onAmbientModeChanged = x; val a56: loadThumbnail = x; val a57: loadLabel = x; val a58: loadDescription = x; val a59: loadAuthor = x; val a60: loadContextDescription = x; val a61: getSettingsActivity = x; val a62: getSettingsSliceUri = x; val a63: getShowMetadataInPreview = x; val a64: getServiceName = x; val a65: getServiceInfo = x; val a66: FLAG_SYSTEM = x; val a67: FLAG_LOCK = x; val a68: ACTION_CHANGE_LIVE_WALLPAPER = x; val a69: ACTION_CROP_AND_SET_WALLPAPER = x; val a70: ACTION_LIVE_WALLPAPER_CHOOSER = x; val a71: EXTRA_LIVE_WALLPAPER_COMPONENT = x; val a72: WALLPAPER_PREVIEW_META_DATA = x; val a73: COMMAND_TAP = x; val a74: COMMAND_SECONDARY_TAP = x; val a75: COMMAND_DROP = x; val a76: SERVICE_INTERFACE = x; val a77: SERVICE_META_DATA = x; val a78: HINT_SUPPORTS_DARK_TEXT = x; val a79: HINT_SUPPORTS_DARK_THEME = x; val a80: WALLPAPER_SERVICE = x; val a81: SET_WALLPAPER = x; val a82: SET_WALLPAPER_HINTS = x; val a83: BIND_WALLPAPER = x; val a84: wallpaper = x; val a85: liveWallpaper = x; val a86: Engine = x; val a87: android = x; val a88: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "WallpaperManager", "val", "WallpaperService", "val", "WallpaperInfo", "val", "WallpaperColors", "val", "WallpaperDescription", "val", "getContextDescription", "val", "getContextUri", "val", "supportsMultipleDisplays", "val", "loadContextUri", "val", "loadIcon", "val", "getComponent", "val", "getPrimaryColor", "val", "getSecondaryColor", "val", "getTertiaryColor", "val", "getColorHints", "val", "fromBitmap", "val", "fromDrawable", "val", "onColorsChanged", "val", "setDisplayOffset", "val", "setDisplayPadding", "val", "ACTION_SET_WALLPAPER", "val", "ACTION_WALLPAPER_CHANGED", "val", "EXTRA_NEW_WALLPAPER_ID", "val", "shouldUseDefaultUnfoldTransition", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: WallpaperManager = x; val a1: WallpaperService = x; val a2: WallpaperInfo = x; val a3: WallpaperColors = x; val a4: WallpaperDescription = x; val a5: getContextDescription = x; val a6: getContextUri = x; val a7: supportsMultipleDisplays = x; val a8: loadContextUri = x; val a9: loadIcon = x; val a10: getComponent = x; val a11: getPrimaryColor = x; val a12: getSecondaryColor = x; val a13: getTertiaryColor = x; val a14: getColorHints = x; val a15: fromBitmap = x; val a16: fromDrawable = x; val a17: onColorsChanged = x; val a18: setDisplayOffset = x; val a19: setDisplayPadding = x; val a20: ACTION_SET_WALLPAPER = x; val a21: ACTION_WALLPAPER_CHANGED = x; val a22: EXTRA_NEW_WALLPAPER_ID = x; val a23: shouldUseDefaultUnfoldTransition = x; val a24: wallpaper = x; val a25: liveWallpaper = x; val a26: Engine = x; val a27: android = x; val a28: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WallpaperManager = x; val a1: WallpaperService = x; val a2: WallpaperInfo = x; val a3: WallpaperColors = x; val a4: WallpaperDescription = x; val a5: getContextDescription = x; val a6: getContextUri = x; val a7: supportsMultipleDisplays = x; val a8: loadContextUri = x; val a9: loadIcon = x; val a10: getComponent = x; val a11: getPrimaryColor = x; val a12: getSecondaryColor = x; val a13: getTertiaryColor = x; val a14: getColorHints = x; val a15: fromBitmap = x; val a16: fromDrawable = x; val a17: onColorsChanged = x; val a18: setDisplayOffset = x; val a19: setDisplayPadding = x; val a20: ACTION_SET_WALLPAPER = x; val a21: ACTION_WALLPAPER_CHANGED = x; val a22: EXTRA_NEW_WALLPAPER_ID = x; val a23: shouldUseDefaultUnfoldTransition = x; val a24: wallpaper = x; val a25: liveWallpaper = x; val a26: Engine = x; val a27: android = x; val a28: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("WallpaperManager", "null", "WallpaperService", "null", "WallpaperInfo", "null", "WallpaperColors", "null", "WallpaperDescription", "null", "WallpaperInstance", "null", "OnColorsChangedListener", "null", "getWallpaperInfo", "null", "getWallpaperColors", "null", "getWallpaperFile", "null", "getWallpaperId", "null", "getBuiltInDrawable", "null", "getCropAndSetWallpaperIntent", "null", "setBitmap", "null", "setStream", "null", "setResource", "null", "clearWallpaper", "null", "clearWallpaperOffsets", "null", "forgetLoadedWallpaper", "null", "suggestDesiredDimensions", "null", "getDesiredMinimumWidth", "null", "getDesiredMinimumHeight", "null", "setWallpaperOffsets", "null", "setWallpaperOffsetSteps", "null", "sendWallpaperCommand", "null", "addOnColorsChangedListener", "null", "removeOnColorsChangedListener", "null", "isWallpaperSupported", "null", "isSetWallpaperAllowed", "null", "hasResourceWallpaper", "null", "setWallpaperComponent", "null", "peekDrawable", "null", "getDrawable", "null", "peekFastDrawable", "null", "getFastDrawable", "null", "onCreateEngine", "null", "onApplyWallpaper", "null", "onComputeColors", "null", "onVisibilityChanged", "null", "onOffsetsChanged", "null", "onTouchEvent", "null", "onCommand", "null", "onSurfaceCreated", "null", "onSurfaceChanged", "null", "onSurfaceDestroyed", "null", "onSurfaceRedrawNeeded", "null", "onDesiredSizeChanged", "null", "isPreview", "null", "setTouchEventsEnabled", "null", "setOffsetNotificationsEnabled", "null", "getSurfaceHolder", "null", "notifyColorsChanged", "null", "getWallpaperFlags", "null", "onWallpaperFlagsChanged", "null", "isInAmbientMode", "null", "onAmbientModeChanged", "null", "loadThumbnail", "null", "loadLabel", "null", "loadDescription", "null", "loadAuthor", "null", "loadContextDescription", "null", "getSettingsActivity", "null", "getSettingsSliceUri", "null", "getShowMetadataInPreview", "null", "getServiceName", "null", "getServiceInfo", "null", "FLAG_SYSTEM", "null", "FLAG_LOCK", "null", "ACTION_CHANGE_LIVE_WALLPAPER", "null", "ACTION_CROP_AND_SET_WALLPAPER", "null", "ACTION_LIVE_WALLPAPER_CHOOSER", "null", "EXTRA_LIVE_WALLPAPER_COMPONENT", "null", "WALLPAPER_PREVIEW_META_DATA", "null", "COMMAND_TAP", "null", "COMMAND_SECONDARY_TAP", "null", "COMMAND_DROP", "null", "SERVICE_INTERFACE", "null", "SERVICE_META_DATA", "null", "HINT_SUPPORTS_DARK_TEXT", "null", "HINT_SUPPORTS_DARK_THEME", "null", "WALLPAPER_SERVICE", "null", "SET_WALLPAPER", "null", "SET_WALLPAPER_HINTS", "null", "BIND_WALLPAPER", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("WallpaperManager a0 = null; WallpaperService a1 = null; WallpaperInfo a2 = null; WallpaperColors a3 = null; WallpaperDescription a4 = null; WallpaperInstance a5 = null; OnColorsChangedListener a6 = null; getWallpaperInfo a7 = null; getWallpaperColors a8 = null; getWallpaperFile a9 = null; getWallpaperId a10 = null; getBuiltInDrawable a11 = null; getCropAndSetWallpaperIntent a12 = null; setBitmap a13 = null; setStream a14 = null; setResource a15 = null; clearWallpaper a16 = null; clearWallpaperOffsets a17 = null; forgetLoadedWallpaper a18 = null; suggestDesiredDimensions a19 = null; getDesiredMinimumWidth a20 = null; getDesiredMinimumHeight a21 = null; setWallpaperOffsets a22 = null; setWallpaperOffsetSteps a23 = null; sendWallpaperCommand a24 = null; addOnColorsChangedListener a25 = null; removeOnColorsChangedListener a26 = null; isWallpaperSupported a27 = null; isSetWallpaperAllowed a28 = null; hasResourceWallpaper a29 = null; setWallpaperComponent a30 = null; peekDrawable a31 = null; getDrawable a32 = null; peekFastDrawable a33 = null; getFastDrawable a34 = null; onCreateEngine a35 = null; onApplyWallpaper a36 = null; onComputeColors a37 = null; onVisibilityChanged a38 = null; onOffsetsChanged a39 = null; onTouchEvent a40 = null; onCommand a41 = null; onSurfaceCreated a42 = null; onSurfaceChanged a43 = null; onSurfaceDestroyed a44 = null; onSurfaceRedrawNeeded a45 = null; onDesiredSizeChanged a46 = null; isPreview a47 = null; setTouchEventsEnabled a48 = null; setOffsetNotificationsEnabled a49 = null; getSurfaceHolder a50 = null; notifyColorsChanged a51 = null; getWallpaperFlags a52 = null; onWallpaperFlagsChanged a53 = null; isInAmbientMode a54 = null; onAmbientModeChanged a55 = null; loadThumbnail a56 = null; loadLabel a57 = null; loadDescription a58 = null; loadAuthor a59 = null; loadContextDescription a60 = null; getSettingsActivity a61 = null; getSettingsSliceUri a62 = null; getShowMetadataInPreview a63 = null; getServiceName a64 = null; getServiceInfo a65 = null; FLAG_SYSTEM a66 = null; FLAG_LOCK a67 = null; ACTION_CHANGE_LIVE_WALLPAPER a68 = null; ACTION_CROP_AND_SET_WALLPAPER a69 = null; ACTION_LIVE_WALLPAPER_CHOOSER a70 = null; EXTRA_LIVE_WALLPAPER_COMPONENT a71 = null; WALLPAPER_PREVIEW_META_DATA a72 = null; COMMAND_TAP a73 = null; COMMAND_SECONDARY_TAP a74 = null; COMMAND_DROP a75 = null; SERVICE_INTERFACE a76 = null; SERVICE_META_DATA a77 = null; HINT_SUPPORTS_DARK_TEXT a78 = null; HINT_SUPPORTS_DARK_THEME a79 = null; WALLPAPER_SERVICE a80 = null; SET_WALLPAPER a81 = null; SET_WALLPAPER_HINTS a82 = null; BIND_WALLPAPER a83 = null; wallpaper a84 = null; liveWallpaper a85 = null; Engine a86 = null; android a87 = null; androidx a88 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("WallpaperManager a0 = null; WallpaperService a1 = null; WallpaperInfo a2 = null; WallpaperColors a3 = null; WallpaperDescription a4 = null; WallpaperInstance a5 = null; OnColorsChangedListener a6 = null; getWallpaperInfo a7 = null; getWallpaperColors a8 = null; getWallpaperFile a9 = null; getWallpaperId a10 = null; getBuiltInDrawable a11 = null; getCropAndSetWallpaperIntent a12 = null; setBitmap a13 = null; setStream a14 = null; setResource a15 = null; clearWallpaper a16 = null; clearWallpaperOffsets a17 = null; forgetLoadedWallpaper a18 = null; suggestDesiredDimensions a19 = null; getDesiredMinimumWidth a20 = null; getDesiredMinimumHeight a21 = null; setWallpaperOffsets a22 = null; setWallpaperOffsetSteps a23 = null; sendWallpaperCommand a24 = null; addOnColorsChangedListener a25 = null; removeOnColorsChangedListener a26 = null; isWallpaperSupported a27 = null; isSetWallpaperAllowed a28 = null; hasResourceWallpaper a29 = null; setWallpaperComponent a30 = null; peekDrawable a31 = null; getDrawable a32 = null; peekFastDrawable a33 = null; getFastDrawable a34 = null; onCreateEngine a35 = null; onApplyWallpaper a36 = null; onComputeColors a37 = null; onVisibilityChanged a38 = null; onOffsetsChanged a39 = null; onTouchEvent a40 = null; onCommand a41 = null; onSurfaceCreated a42 = null; onSurfaceChanged a43 = null; onSurfaceDestroyed a44 = null; onSurfaceRedrawNeeded a45 = null; onDesiredSizeChanged a46 = null; isPreview a47 = null; setTouchEventsEnabled a48 = null; setOffsetNotificationsEnabled a49 = null; getSurfaceHolder a50 = null; notifyColorsChanged a51 = null; getWallpaperFlags a52 = null; onWallpaperFlagsChanged a53 = null; isInAmbientMode a54 = null; onAmbientModeChanged a55 = null; loadThumbnail a56 = null; loadLabel a57 = null; loadDescription a58 = null; loadAuthor a59 = null; loadContextDescription a60 = null; getSettingsActivity a61 = null; getSettingsSliceUri a62 = null; getShowMetadataInPreview a63 = null; getServiceName a64 = null; getServiceInfo a65 = null; FLAG_SYSTEM a66 = null; FLAG_LOCK a67 = null; ACTION_CHANGE_LIVE_WALLPAPER a68 = null; ACTION_CROP_AND_SET_WALLPAPER a69 = null; ACTION_LIVE_WALLPAPER_CHOOSER a70 = null; EXTRA_LIVE_WALLPAPER_COMPONENT a71 = null; WALLPAPER_PREVIEW_META_DATA a72 = null; COMMAND_TAP a73 = null; COMMAND_SECONDARY_TAP a74 = null; COMMAND_DROP a75 = null; SERVICE_INTERFACE a76 = null; SERVICE_META_DATA a77 = null; HINT_SUPPORTS_DARK_TEXT a78 = null; HINT_SUPPORTS_DARK_THEME a79 = null; WALLPAPER_SERVICE a80 = null; SET_WALLPAPER a81 = null; SET_WALLPAPER_HINTS a82 = null; BIND_WALLPAPER a83 = null; wallpaper a84 = null; liveWallpaper a85 = null; Engine a86 = null; android a87 = null; androidx a88 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("WallpaperManager", "null", "WallpaperService", "null", "WallpaperInfo", "null", "WallpaperColors", "null", "WallpaperDescription", "null", "getContextDescription", "null", "getContextUri", "null", "supportsMultipleDisplays", "null", "loadContextUri", "null", "loadIcon", "null", "getComponent", "null", "getPrimaryColor", "null", "getSecondaryColor", "null", "getTertiaryColor", "null", "getColorHints", "null", "fromBitmap", "null", "fromDrawable", "null", "onColorsChanged", "null", "setDisplayOffset", "null", "setDisplayPadding", "null", "ACTION_SET_WALLPAPER", "null", "ACTION_WALLPAPER_CHANGED", "null", "EXTRA_NEW_WALLPAPER_ID", "null", "shouldUseDefaultUnfoldTransition", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("WallpaperManager a0 = null; WallpaperService a1 = null; WallpaperInfo a2 = null; WallpaperColors a3 = null; WallpaperDescription a4 = null; getContextDescription a5 = null; getContextUri a6 = null; supportsMultipleDisplays a7 = null; loadContextUri a8 = null; loadIcon a9 = null; getComponent a10 = null; getPrimaryColor a11 = null; getSecondaryColor a12 = null; getTertiaryColor a13 = null; getColorHints a14 = null; fromBitmap a15 = null; fromDrawable a16 = null; onColorsChanged a17 = null; setDisplayOffset a18 = null; setDisplayPadding a19 = null; ACTION_SET_WALLPAPER a20 = null; ACTION_WALLPAPER_CHANGED a21 = null; EXTRA_NEW_WALLPAPER_ID a22 = null; shouldUseDefaultUnfoldTransition a23 = null; wallpaper a24 = null; liveWallpaper a25 = null; Engine a26 = null; android a27 = null; androidx a28 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("WallpaperManager a0 = null; WallpaperService a1 = null; WallpaperInfo a2 = null; WallpaperColors a3 = null; WallpaperDescription a4 = null; getContextDescription a5 = null; getContextUri a6 = null; supportsMultipleDisplays a7 = null; loadContextUri a8 = null; loadIcon a9 = null; getComponent a10 = null; getPrimaryColor a11 = null; getSecondaryColor a12 = null; getTertiaryColor a13 = null; getColorHints a14 = null; fromBitmap a15 = null; fromDrawable a16 = null; onColorsChanged a17 = null; setDisplayOffset a18 = null; setDisplayPadding a19 = null; ACTION_SET_WALLPAPER a20 = null; ACTION_WALLPAPER_CHANGED a21 = null; EXTRA_NEW_WALLPAPER_ID a22 = null; shouldUseDefaultUnfoldTransition a23 = null; wallpaper a24 = null; liveWallpaper a25 = null; Engine a26 = null; android a27 = null; androidx a28 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "WallpaperManager", "null", "val", "WallpaperService", "null", "val", "WallpaperInfo", "null", "val", "WallpaperColors", "null", "val", "WallpaperDescription", "null", "val", "WallpaperInstance", "null", "val", "OnColorsChangedListener", "null", "val", "getWallpaperInfo", "null", "val", "getWallpaperColors", "null", "val", "getWallpaperFile", "null", "val", "getWallpaperId", "null", "val", "getBuiltInDrawable", "null", "val", "getCropAndSetWallpaperIntent", "null", "val", "setBitmap", "null", "val", "setStream", "null", "val", "setResource", "null", "val", "clearWallpaper", "null", "val", "clearWallpaperOffsets", "null", "val", "forgetLoadedWallpaper", "null", "val", "suggestDesiredDimensions", "null", "val", "getDesiredMinimumWidth", "null", "val", "getDesiredMinimumHeight", "null", "val", "setWallpaperOffsets", "null", "val", "setWallpaperOffsetSteps", "null", "val", "sendWallpaperCommand", "null", "val", "addOnColorsChangedListener", "null", "val", "removeOnColorsChangedListener", "null", "val", "isWallpaperSupported", "null", "val", "isSetWallpaperAllowed", "null", "val", "hasResourceWallpaper", "null", "val", "setWallpaperComponent", "null", "val", "peekDrawable", "null", "val", "getDrawable", "null", "val", "peekFastDrawable", "null", "val", "getFastDrawable", "null", "val", "onCreateEngine", "null", "val", "onApplyWallpaper", "null", "val", "onComputeColors", "null", "val", "onVisibilityChanged", "null", "val", "onOffsetsChanged", "null", "val", "onTouchEvent", "null", "val", "onCommand", "null", "val", "onSurfaceCreated", "null", "val", "onSurfaceChanged", "null", "val", "onSurfaceDestroyed", "null", "val", "onSurfaceRedrawNeeded", "null", "val", "onDesiredSizeChanged", "null", "val", "isPreview", "null", "val", "setTouchEventsEnabled", "null", "val", "setOffsetNotificationsEnabled", "null", "val", "getSurfaceHolder", "null", "val", "notifyColorsChanged", "null", "val", "getWallpaperFlags", "null", "val", "onWallpaperFlagsChanged", "null", "val", "isInAmbientMode", "null", "val", "onAmbientModeChanged", "null", "val", "loadThumbnail", "null", "val", "loadLabel", "null", "val", "loadDescription", "null", "val", "loadAuthor", "null", "val", "loadContextDescription", "null", "val", "getSettingsActivity", "null", "val", "getSettingsSliceUri", "null", "val", "getShowMetadataInPreview", "null", "val", "getServiceName", "null", "val", "getServiceInfo", "null", "val", "FLAG_SYSTEM", "null", "val", "FLAG_LOCK", "null", "val", "ACTION_CHANGE_LIVE_WALLPAPER", "null", "val", "ACTION_CROP_AND_SET_WALLPAPER", "null", "val", "ACTION_LIVE_WALLPAPER_CHOOSER", "null", "val", "EXTRA_LIVE_WALLPAPER_COMPONENT", "null", "val", "WALLPAPER_PREVIEW_META_DATA", "null", "val", "COMMAND_TAP", "null", "val", "COMMAND_SECONDARY_TAP", "null", "val", "COMMAND_DROP", "null", "val", "SERVICE_INTERFACE", "null", "val", "SERVICE_META_DATA", "null", "val", "HINT_SUPPORTS_DARK_TEXT", "null", "val", "HINT_SUPPORTS_DARK_THEME", "null", "val", "WALLPAPER_SERVICE", "null", "val", "SET_WALLPAPER", "null", "val", "SET_WALLPAPER_HINTS", "null", "val", "BIND_WALLPAPER", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: WallpaperManager = null; val a1: WallpaperService = null; val a2: WallpaperInfo = null; val a3: WallpaperColors = null; val a4: WallpaperDescription = null; val a5: WallpaperInstance = null; val a6: OnColorsChangedListener = null; val a7: getWallpaperInfo = null; val a8: getWallpaperColors = null; val a9: getWallpaperFile = null; val a10: getWallpaperId = null; val a11: getBuiltInDrawable = null; val a12: getCropAndSetWallpaperIntent = null; val a13: setBitmap = null; val a14: setStream = null; val a15: setResource = null; val a16: clearWallpaper = null; val a17: clearWallpaperOffsets = null; val a18: forgetLoadedWallpaper = null; val a19: suggestDesiredDimensions = null; val a20: getDesiredMinimumWidth = null; val a21: getDesiredMinimumHeight = null; val a22: setWallpaperOffsets = null; val a23: setWallpaperOffsetSteps = null; val a24: sendWallpaperCommand = null; val a25: addOnColorsChangedListener = null; val a26: removeOnColorsChangedListener = null; val a27: isWallpaperSupported = null; val a28: isSetWallpaperAllowed = null; val a29: hasResourceWallpaper = null; val a30: setWallpaperComponent = null; val a31: peekDrawable = null; val a32: getDrawable = null; val a33: peekFastDrawable = null; val a34: getFastDrawable = null; val a35: onCreateEngine = null; val a36: onApplyWallpaper = null; val a37: onComputeColors = null; val a38: onVisibilityChanged = null; val a39: onOffsetsChanged = null; val a40: onTouchEvent = null; val a41: onCommand = null; val a42: onSurfaceCreated = null; val a43: onSurfaceChanged = null; val a44: onSurfaceDestroyed = null; val a45: onSurfaceRedrawNeeded = null; val a46: onDesiredSizeChanged = null; val a47: isPreview = null; val a48: setTouchEventsEnabled = null; val a49: setOffsetNotificationsEnabled = null; val a50: getSurfaceHolder = null; val a51: notifyColorsChanged = null; val a52: getWallpaperFlags = null; val a53: onWallpaperFlagsChanged = null; val a54: isInAmbientMode = null; val a55: onAmbientModeChanged = null; val a56: loadThumbnail = null; val a57: loadLabel = null; val a58: loadDescription = null; val a59: loadAuthor = null; val a60: loadContextDescription = null; val a61: getSettingsActivity = null; val a62: getSettingsSliceUri = null; val a63: getShowMetadataInPreview = null; val a64: getServiceName = null; val a65: getServiceInfo = null; val a66: FLAG_SYSTEM = null; val a67: FLAG_LOCK = null; val a68: ACTION_CHANGE_LIVE_WALLPAPER = null; val a69: ACTION_CROP_AND_SET_WALLPAPER = null; val a70: ACTION_LIVE_WALLPAPER_CHOOSER = null; val a71: EXTRA_LIVE_WALLPAPER_COMPONENT = null; val a72: WALLPAPER_PREVIEW_META_DATA = null; val a73: COMMAND_TAP = null; val a74: COMMAND_SECONDARY_TAP = null; val a75: COMMAND_DROP = null; val a76: SERVICE_INTERFACE = null; val a77: SERVICE_META_DATA = null; val a78: HINT_SUPPORTS_DARK_TEXT = null; val a79: HINT_SUPPORTS_DARK_THEME = null; val a80: WALLPAPER_SERVICE = null; val a81: SET_WALLPAPER = null; val a82: SET_WALLPAPER_HINTS = null; val a83: BIND_WALLPAPER = null; val a84: wallpaper = null; val a85: liveWallpaper = null; val a86: Engine = null; val a87: android = null; val a88: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WallpaperManager = null; val a1: WallpaperService = null; val a2: WallpaperInfo = null; val a3: WallpaperColors = null; val a4: WallpaperDescription = null; val a5: WallpaperInstance = null; val a6: OnColorsChangedListener = null; val a7: getWallpaperInfo = null; val a8: getWallpaperColors = null; val a9: getWallpaperFile = null; val a10: getWallpaperId = null; val a11: getBuiltInDrawable = null; val a12: getCropAndSetWallpaperIntent = null; val a13: setBitmap = null; val a14: setStream = null; val a15: setResource = null; val a16: clearWallpaper = null; val a17: clearWallpaperOffsets = null; val a18: forgetLoadedWallpaper = null; val a19: suggestDesiredDimensions = null; val a20: getDesiredMinimumWidth = null; val a21: getDesiredMinimumHeight = null; val a22: setWallpaperOffsets = null; val a23: setWallpaperOffsetSteps = null; val a24: sendWallpaperCommand = null; val a25: addOnColorsChangedListener = null; val a26: removeOnColorsChangedListener = null; val a27: isWallpaperSupported = null; val a28: isSetWallpaperAllowed = null; val a29: hasResourceWallpaper = null; val a30: setWallpaperComponent = null; val a31: peekDrawable = null; val a32: getDrawable = null; val a33: peekFastDrawable = null; val a34: getFastDrawable = null; val a35: onCreateEngine = null; val a36: onApplyWallpaper = null; val a37: onComputeColors = null; val a38: onVisibilityChanged = null; val a39: onOffsetsChanged = null; val a40: onTouchEvent = null; val a41: onCommand = null; val a42: onSurfaceCreated = null; val a43: onSurfaceChanged = null; val a44: onSurfaceDestroyed = null; val a45: onSurfaceRedrawNeeded = null; val a46: onDesiredSizeChanged = null; val a47: isPreview = null; val a48: setTouchEventsEnabled = null; val a49: setOffsetNotificationsEnabled = null; val a50: getSurfaceHolder = null; val a51: notifyColorsChanged = null; val a52: getWallpaperFlags = null; val a53: onWallpaperFlagsChanged = null; val a54: isInAmbientMode = null; val a55: onAmbientModeChanged = null; val a56: loadThumbnail = null; val a57: loadLabel = null; val a58: loadDescription = null; val a59: loadAuthor = null; val a60: loadContextDescription = null; val a61: getSettingsActivity = null; val a62: getSettingsSliceUri = null; val a63: getShowMetadataInPreview = null; val a64: getServiceName = null; val a65: getServiceInfo = null; val a66: FLAG_SYSTEM = null; val a67: FLAG_LOCK = null; val a68: ACTION_CHANGE_LIVE_WALLPAPER = null; val a69: ACTION_CROP_AND_SET_WALLPAPER = null; val a70: ACTION_LIVE_WALLPAPER_CHOOSER = null; val a71: EXTRA_LIVE_WALLPAPER_COMPONENT = null; val a72: WALLPAPER_PREVIEW_META_DATA = null; val a73: COMMAND_TAP = null; val a74: COMMAND_SECONDARY_TAP = null; val a75: COMMAND_DROP = null; val a76: SERVICE_INTERFACE = null; val a77: SERVICE_META_DATA = null; val a78: HINT_SUPPORTS_DARK_TEXT = null; val a79: HINT_SUPPORTS_DARK_THEME = null; val a80: WALLPAPER_SERVICE = null; val a81: SET_WALLPAPER = null; val a82: SET_WALLPAPER_HINTS = null; val a83: BIND_WALLPAPER = null; val a84: wallpaper = null; val a85: liveWallpaper = null; val a86: Engine = null; val a87: android = null; val a88: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "WallpaperManager", "null", "val", "WallpaperService", "null", "val", "WallpaperInfo", "null", "val", "WallpaperColors", "null", "val", "WallpaperDescription", "null", "val", "getContextDescription", "null", "val", "getContextUri", "null", "val", "supportsMultipleDisplays", "null", "val", "loadContextUri", "null", "val", "loadIcon", "null", "val", "getComponent", "null", "val", "getPrimaryColor", "null", "val", "getSecondaryColor", "null", "val", "getTertiaryColor", "null", "val", "getColorHints", "null", "val", "fromBitmap", "null", "val", "fromDrawable", "null", "val", "onColorsChanged", "null", "val", "setDisplayOffset", "null", "val", "setDisplayPadding", "null", "val", "ACTION_SET_WALLPAPER", "null", "val", "ACTION_WALLPAPER_CHANGED", "null", "val", "EXTRA_NEW_WALLPAPER_ID", "null", "val", "shouldUseDefaultUnfoldTransition", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: WallpaperManager = null; val a1: WallpaperService = null; val a2: WallpaperInfo = null; val a3: WallpaperColors = null; val a4: WallpaperDescription = null; val a5: getContextDescription = null; val a6: getContextUri = null; val a7: supportsMultipleDisplays = null; val a8: loadContextUri = null; val a9: loadIcon = null; val a10: getComponent = null; val a11: getPrimaryColor = null; val a12: getSecondaryColor = null; val a13: getTertiaryColor = null; val a14: getColorHints = null; val a15: fromBitmap = null; val a16: fromDrawable = null; val a17: onColorsChanged = null; val a18: setDisplayOffset = null; val a19: setDisplayPadding = null; val a20: ACTION_SET_WALLPAPER = null; val a21: ACTION_WALLPAPER_CHANGED = null; val a22: EXTRA_NEW_WALLPAPER_ID = null; val a23: shouldUseDefaultUnfoldTransition = null; val a24: wallpaper = null; val a25: liveWallpaper = null; val a26: Engine = null; val a27: android = null; val a28: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WallpaperManager = null; val a1: WallpaperService = null; val a2: WallpaperInfo = null; val a3: WallpaperColors = null; val a4: WallpaperDescription = null; val a5: getContextDescription = null; val a6: getContextUri = null; val a7: supportsMultipleDisplays = null; val a8: loadContextUri = null; val a9: loadIcon = null; val a10: getComponent = null; val a11: getPrimaryColor = null; val a12: getSecondaryColor = null; val a13: getTertiaryColor = null; val a14: getColorHints = null; val a15: fromBitmap = null; val a16: fromDrawable = null; val a17: onColorsChanged = null; val a18: setDisplayOffset = null; val a19: setDisplayPadding = null; val a20: ACTION_SET_WALLPAPER = null; val a21: ACTION_WALLPAPER_CHANGED = null; val a22: EXTRA_NEW_WALLPAPER_ID = null; val a23: shouldUseDefaultUnfoldTransition = null; val a24: wallpaper = null; val a25: liveWallpaper = null; val a26: Engine = null; val a27: android = null; val a28: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun wallpaper371JsSwiftGroovyObjc() {
        // v0.1.371 wallpaper audit: JS window dyes as before and WallpaperManager stays plain, Swift WallpaperManager stays plain, Groovy WallpaperManager, ObjC WallpaperManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = WallpaperManager; const a1 = WallpaperService; const a2 = WallpaperInfo; const a3 = UserProfilePersonalizationSettings; const a4 = wallpaper; const a5 = liveWallpaper; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = WallpaperManager; const a1 = WallpaperService; const a2 = WallpaperInfo; const a3 = UserProfilePersonalizationSettings; const a4 = wallpaper; const a5 = liveWallpaper; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = WallpaperManager; const a1 = UserProfilePersonalizationSettings; const a2 = wallpaper; const a3 = window; const a4 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = WallpaperManager; const a1 = UserProfilePersonalizationSettings; const a2 = wallpaper; const a3 = window; const a4 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: WallpaperManager = x; let a1: WallpaperService = x; let a2: WallpaperInfo = x; let a3: UserProfilePersonalizationSettings = x; let a4: wallpaper = x; let a5: liveWallpaper = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: WallpaperManager = x; let a1: WallpaperService = x; let a2: WallpaperInfo = x; let a3: UserProfilePersonalizationSettings = x; let a4: wallpaper = x; let a5: liveWallpaper = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: WallpaperManager = x; let a1: UserProfilePersonalizationSettings = x; let a2: wallpaper = x; let a3: window = x; let a4: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: WallpaperManager = x; let a1: UserProfilePersonalizationSettings = x; let a2: wallpaper = x; let a3: window = x; let a4: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: WallpaperManager = x; var a1: WallpaperService = x; var a2: WallpaperInfo = x; var a3: WallpaperColors = x; var a4: UserProfilePersonalizationSettings = x; var a5: wallpaper = x; var a6: liveWallpaper = x; var a7: uikit = x; var a8: swiftui = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WallpaperManager = x; var a1: WallpaperService = x; var a2: WallpaperInfo = x; var a3: WallpaperColors = x; var a4: UserProfilePersonalizationSettings = x; var a5: wallpaper = x; var a6: liveWallpaper = x; var a7: uikit = x; var a8: swiftui = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: WallpaperManager = x; var a1: WallpaperInfo = x; var a2: wallpaper = x; var a3: uikit = x; var a4: swiftui = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WallpaperManager = x; var a1: WallpaperInfo = x; var a2: wallpaper = x; var a3: uikit = x; var a4: swiftui = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("WallpaperManager", "null", "WallpaperService", "null", "WallpaperInfo", "null", "WallpaperColors", "null", "WallpaperDescription", "null", "WallpaperInstance", "null", "OnColorsChangedListener", "null", "getWallpaperInfo", "null", "getWallpaperColors", "null", "getWallpaperFile", "null", "getWallpaperId", "null", "getBuiltInDrawable", "null", "getCropAndSetWallpaperIntent", "null", "setBitmap", "null", "setStream", "null", "setResource", "null", "clearWallpaper", "null", "clearWallpaperOffsets", "null", "forgetLoadedWallpaper", "null", "suggestDesiredDimensions", "null", "getDesiredMinimumWidth", "null", "getDesiredMinimumHeight", "null", "setWallpaperOffsets", "null", "setWallpaperOffsetSteps", "null", "sendWallpaperCommand", "null", "addOnColorsChangedListener", "null", "removeOnColorsChangedListener", "null", "isWallpaperSupported", "null", "isSetWallpaperAllowed", "null", "hasResourceWallpaper", "null", "setWallpaperComponent", "null", "peekDrawable", "null", "getDrawable", "null", "peekFastDrawable", "null", "getFastDrawable", "null", "onCreateEngine", "null", "onApplyWallpaper", "null", "onComputeColors", "null", "onVisibilityChanged", "null", "onOffsetsChanged", "null", "onTouchEvent", "null", "onCommand", "null", "onSurfaceCreated", "null", "onSurfaceChanged", "null", "onSurfaceDestroyed", "null", "onSurfaceRedrawNeeded", "null", "onDesiredSizeChanged", "null", "isPreview", "null", "setTouchEventsEnabled", "null", "setOffsetNotificationsEnabled", "null", "getSurfaceHolder", "null", "notifyColorsChanged", "null", "getWallpaperFlags", "null", "onWallpaperFlagsChanged", "null", "isInAmbientMode", "null", "onAmbientModeChanged", "null", "loadThumbnail", "null", "loadLabel", "null", "loadDescription", "null", "loadAuthor", "null", "loadContextDescription", "null", "getSettingsActivity", "null", "getSettingsSliceUri", "null", "getShowMetadataInPreview", "null", "getServiceName", "null", "getServiceInfo", "null", "FLAG_SYSTEM", "null", "FLAG_LOCK", "null", "ACTION_CHANGE_LIVE_WALLPAPER", "null", "ACTION_CROP_AND_SET_WALLPAPER", "null", "ACTION_LIVE_WALLPAPER_CHOOSER", "null", "EXTRA_LIVE_WALLPAPER_COMPONENT", "null", "WALLPAPER_PREVIEW_META_DATA", "null", "COMMAND_TAP", "null", "COMMAND_SECONDARY_TAP", "null", "COMMAND_DROP", "null", "SERVICE_INTERFACE", "null", "SERVICE_META_DATA", "null", "HINT_SUPPORTS_DARK_TEXT", "null", "HINT_SUPPORTS_DARK_THEME", "null", "WALLPAPER_SERVICE", "null", "SET_WALLPAPER", "null", "SET_WALLPAPER_HINTS", "null", "BIND_WALLPAPER", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("WallpaperManager a0 = null; WallpaperService a1 = null; WallpaperInfo a2 = null; WallpaperColors a3 = null; WallpaperDescription a4 = null; WallpaperInstance a5 = null; OnColorsChangedListener a6 = null; getWallpaperInfo a7 = null; getWallpaperColors a8 = null; getWallpaperFile a9 = null; getWallpaperId a10 = null; getBuiltInDrawable a11 = null; getCropAndSetWallpaperIntent a12 = null; setBitmap a13 = null; setStream a14 = null; setResource a15 = null; clearWallpaper a16 = null; clearWallpaperOffsets a17 = null; forgetLoadedWallpaper a18 = null; suggestDesiredDimensions a19 = null; getDesiredMinimumWidth a20 = null; getDesiredMinimumHeight a21 = null; setWallpaperOffsets a22 = null; setWallpaperOffsetSteps a23 = null; sendWallpaperCommand a24 = null; addOnColorsChangedListener a25 = null; removeOnColorsChangedListener a26 = null; isWallpaperSupported a27 = null; isSetWallpaperAllowed a28 = null; hasResourceWallpaper a29 = null; setWallpaperComponent a30 = null; peekDrawable a31 = null; getDrawable a32 = null; peekFastDrawable a33 = null; getFastDrawable a34 = null; onCreateEngine a35 = null; onApplyWallpaper a36 = null; onComputeColors a37 = null; onVisibilityChanged a38 = null; onOffsetsChanged a39 = null; onTouchEvent a40 = null; onCommand a41 = null; onSurfaceCreated a42 = null; onSurfaceChanged a43 = null; onSurfaceDestroyed a44 = null; onSurfaceRedrawNeeded a45 = null; onDesiredSizeChanged a46 = null; isPreview a47 = null; setTouchEventsEnabled a48 = null; setOffsetNotificationsEnabled a49 = null; getSurfaceHolder a50 = null; notifyColorsChanged a51 = null; getWallpaperFlags a52 = null; onWallpaperFlagsChanged a53 = null; isInAmbientMode a54 = null; onAmbientModeChanged a55 = null; loadThumbnail a56 = null; loadLabel a57 = null; loadDescription a58 = null; loadAuthor a59 = null; loadContextDescription a60 = null; getSettingsActivity a61 = null; getSettingsSliceUri a62 = null; getShowMetadataInPreview a63 = null; getServiceName a64 = null; getServiceInfo a65 = null; FLAG_SYSTEM a66 = null; FLAG_LOCK a67 = null; ACTION_CHANGE_LIVE_WALLPAPER a68 = null; ACTION_CROP_AND_SET_WALLPAPER a69 = null; ACTION_LIVE_WALLPAPER_CHOOSER a70 = null; EXTRA_LIVE_WALLPAPER_COMPONENT a71 = null; WALLPAPER_PREVIEW_META_DATA a72 = null; COMMAND_TAP a73 = null; COMMAND_SECONDARY_TAP a74 = null; COMMAND_DROP a75 = null; SERVICE_INTERFACE a76 = null; SERVICE_META_DATA a77 = null; HINT_SUPPORTS_DARK_TEXT a78 = null; HINT_SUPPORTS_DARK_THEME a79 = null; WALLPAPER_SERVICE a80 = null; SET_WALLPAPER a81 = null; SET_WALLPAPER_HINTS a82 = null; BIND_WALLPAPER a83 = null; wallpaper a84 = null; liveWallpaper a85 = null; Engine a86 = null; android a87 = null; androidx a88 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("WallpaperManager a0 = null; WallpaperService a1 = null; WallpaperInfo a2 = null; WallpaperColors a3 = null; WallpaperDescription a4 = null; WallpaperInstance a5 = null; OnColorsChangedListener a6 = null; getWallpaperInfo a7 = null; getWallpaperColors a8 = null; getWallpaperFile a9 = null; getWallpaperId a10 = null; getBuiltInDrawable a11 = null; getCropAndSetWallpaperIntent a12 = null; setBitmap a13 = null; setStream a14 = null; setResource a15 = null; clearWallpaper a16 = null; clearWallpaperOffsets a17 = null; forgetLoadedWallpaper a18 = null; suggestDesiredDimensions a19 = null; getDesiredMinimumWidth a20 = null; getDesiredMinimumHeight a21 = null; setWallpaperOffsets a22 = null; setWallpaperOffsetSteps a23 = null; sendWallpaperCommand a24 = null; addOnColorsChangedListener a25 = null; removeOnColorsChangedListener a26 = null; isWallpaperSupported a27 = null; isSetWallpaperAllowed a28 = null; hasResourceWallpaper a29 = null; setWallpaperComponent a30 = null; peekDrawable a31 = null; getDrawable a32 = null; peekFastDrawable a33 = null; getFastDrawable a34 = null; onCreateEngine a35 = null; onApplyWallpaper a36 = null; onComputeColors a37 = null; onVisibilityChanged a38 = null; onOffsetsChanged a39 = null; onTouchEvent a40 = null; onCommand a41 = null; onSurfaceCreated a42 = null; onSurfaceChanged a43 = null; onSurfaceDestroyed a44 = null; onSurfaceRedrawNeeded a45 = null; onDesiredSizeChanged a46 = null; isPreview a47 = null; setTouchEventsEnabled a48 = null; setOffsetNotificationsEnabled a49 = null; getSurfaceHolder a50 = null; notifyColorsChanged a51 = null; getWallpaperFlags a52 = null; onWallpaperFlagsChanged a53 = null; isInAmbientMode a54 = null; onAmbientModeChanged a55 = null; loadThumbnail a56 = null; loadLabel a57 = null; loadDescription a58 = null; loadAuthor a59 = null; loadContextDescription a60 = null; getSettingsActivity a61 = null; getSettingsSliceUri a62 = null; getShowMetadataInPreview a63 = null; getServiceName a64 = null; getServiceInfo a65 = null; FLAG_SYSTEM a66 = null; FLAG_LOCK a67 = null; ACTION_CHANGE_LIVE_WALLPAPER a68 = null; ACTION_CROP_AND_SET_WALLPAPER a69 = null; ACTION_LIVE_WALLPAPER_CHOOSER a70 = null; EXTRA_LIVE_WALLPAPER_COMPONENT a71 = null; WALLPAPER_PREVIEW_META_DATA a72 = null; COMMAND_TAP a73 = null; COMMAND_SECONDARY_TAP a74 = null; COMMAND_DROP a75 = null; SERVICE_INTERFACE a76 = null; SERVICE_META_DATA a77 = null; HINT_SUPPORTS_DARK_TEXT a78 = null; HINT_SUPPORTS_DARK_THEME a79 = null; WALLPAPER_SERVICE a80 = null; SET_WALLPAPER a81 = null; SET_WALLPAPER_HINTS a82 = null; BIND_WALLPAPER a83 = null; wallpaper a84 = null; liveWallpaper a85 = null; Engine a86 = null; android a87 = null; androidx a88 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("WallpaperManager", "null", "WallpaperService", "null", "WallpaperInfo", "null", "WallpaperColors", "null", "WallpaperDescription", "null", "getContextDescription", "null", "getContextUri", "null", "supportsMultipleDisplays", "null", "loadContextUri", "null", "loadIcon", "null", "getComponent", "null", "getPrimaryColor", "null", "getSecondaryColor", "null", "getTertiaryColor", "null", "getColorHints", "null", "fromBitmap", "null", "fromDrawable", "null", "onColorsChanged", "null", "setDisplayOffset", "null", "setDisplayPadding", "null", "ACTION_SET_WALLPAPER", "null", "ACTION_WALLPAPER_CHANGED", "null", "EXTRA_NEW_WALLPAPER_ID", "null", "shouldUseDefaultUnfoldTransition", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("WallpaperManager a0 = null; WallpaperService a1 = null; WallpaperInfo a2 = null; WallpaperColors a3 = null; WallpaperDescription a4 = null; getContextDescription a5 = null; getContextUri a6 = null; supportsMultipleDisplays a7 = null; loadContextUri a8 = null; loadIcon a9 = null; getComponent a10 = null; getPrimaryColor a11 = null; getSecondaryColor a12 = null; getTertiaryColor a13 = null; getColorHints a14 = null; fromBitmap a15 = null; fromDrawable a16 = null; onColorsChanged a17 = null; setDisplayOffset a18 = null; setDisplayPadding a19 = null; ACTION_SET_WALLPAPER a20 = null; ACTION_WALLPAPER_CHANGED a21 = null; EXTRA_NEW_WALLPAPER_ID a22 = null; shouldUseDefaultUnfoldTransition a23 = null; wallpaper a24 = null; liveWallpaper a25 = null; Engine a26 = null; android a27 = null; androidx a28 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("WallpaperManager a0 = null; WallpaperService a1 = null; WallpaperInfo a2 = null; WallpaperColors a3 = null; WallpaperDescription a4 = null; getContextDescription a5 = null; getContextUri a6 = null; supportsMultipleDisplays a7 = null; loadContextUri a8 = null; loadIcon a9 = null; getComponent a10 = null; getPrimaryColor a11 = null; getSecondaryColor a12 = null; getTertiaryColor a13 = null; getColorHints a14 = null; fromBitmap a15 = null; fromDrawable a16 = null; onColorsChanged a17 = null; setDisplayOffset a18 = null; setDisplayPadding a19 = null; ACTION_SET_WALLPAPER a20 = null; ACTION_WALLPAPER_CHANGED a21 = null; EXTRA_NEW_WALLPAPER_ID a22 = null; shouldUseDefaultUnfoldTransition a23 = null; wallpaper a24 = null; liveWallpaper a25 = null; Engine a26 = null; android a27 = null; androidx a28 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("WallpaperManager *a0 = nil; WallpaperService *a1 = nil; WallpaperInfo *a2 = nil; UserProfilePersonalizationSettings *a3 = nil; wallpaper *a4 = nil; liveWallpaper *a5 = nil; uikit *a6 = nil; foundation *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("WallpaperManager *a0 = nil; WallpaperService *a1 = nil; WallpaperInfo *a2 = nil; UserProfilePersonalizationSettings *a3 = nil; wallpaper *a4 = nil; liveWallpaper *a5 = nil; uikit *a6 = nil; foundation *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("WallpaperManager *a0 = nil; WallpaperInfo *a1 = nil; wallpaper *a2 = nil; uikit *a3 = nil; foundation *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("WallpaperManager *a0 = nil; WallpaperInfo *a1 = nil; wallpaper *a2 = nil; uikit *a3 = nil; foundation *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun wallpaper371DartCsHtmlPythonConfirm() {
        // v0.1.371 wallpaper audit: Dart WallpaperManagerPlus stays plain, C# UserProfilePersonalizationSettings stays plain; HTML data-wallpaper and lang dye as before, Python WallpaperManager stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: WallpaperManager = x; var a1: WallpaperManagerPlus = x; var a2: setLiveWallpaper = x; var a3: setWallpaper = x; var a4: wallpaper = x; var a5: liveWallpaper = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WallpaperManager = x; var a1: WallpaperManagerPlus = x; var a2: setLiveWallpaper = x; var a3: setWallpaper = x; var a4: wallpaper = x; var a5: liveWallpaper = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: WallpaperManagerPlus = x; var a1: setLiveWallpaper = x; var a2: wallpaper = x; var a3: flutter = x; var a4: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WallpaperManagerPlus = x; var a1: setLiveWallpaper = x; var a2: wallpaper = x; var a3: flutter = x; var a4: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("UserProfilePersonalizationSettings a0 = null; TrySetWallpaperImageAsync a1 = null; TrySetLockScreenImageAsync a2 = null; WallpaperManager a3 = null; SystemParametersInfo a4 = null; SPI_SETDESKWALLPAPER a5 = null; wallpaper a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("UserProfilePersonalizationSettings a0 = null; TrySetWallpaperImageAsync a1 = null; TrySetLockScreenImageAsync a2 = null; WallpaperManager a3 = null; SystemParametersInfo a4 = null; SPI_SETDESKWALLPAPER a5 = null; wallpaper a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("UserProfilePersonalizationSettings a0 = null; TrySetWallpaperImageAsync a1 = null; WallpaperManager a2 = null; wallpaper a3 = null; windows a4 = null; system a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("UserProfilePersonalizationSettings a0 = null; TrySetWallpaperImageAsync a1 = null; WallpaperManager a2 = null; wallpaper a3 = null; windows a4 = null; system a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-wallpaper", "lang", "</div", "<script", "</script"),
            keywords("<div data-wallpaper=\"app\" lang=\"en\"></div><script>const a = wallpaper;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-wallpaper=\"app\" lang=\"en\"></div><script>const a = wallpaper;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-wallpaper", "lang", "</div"),
            keywords("<div data-wallpaper=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-wallpaper=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = WallpaperManager\nb = WallpaperService\nc = UserProfilePersonalizationSettings\nd = wallpaper\ne = liveWallpaper\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WallpaperManager\nb = WallpaperService\nc = UserProfilePersonalizationSettings\nd = wallpaper\ne = liveWallpaper\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = WallpaperManager\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WallpaperManager\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: WallpaperManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: WallpaperManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 371\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 371\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 371\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 371\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = WallpaperManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WallpaperManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 371; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 371; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 371\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 371\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 371\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 371\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 371; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 371; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 371; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 371; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            listOf("inc", "eax", "ret"),
            keywords("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            strings("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            keywords("WallpaperManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("WallpaperManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("WallpaperManagerManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("WallpaperManagerManager true", SyntaxLanguage.PLAIN)
        )
    }
}
