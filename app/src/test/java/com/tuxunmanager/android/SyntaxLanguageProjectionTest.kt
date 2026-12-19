package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageProjectionTest: media-projection audit tests
 * in v0.1.383 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class). */
class SyntaxLanguageProjectionTest {

    @Test
    fun projection383KotlinJavaScala() {
        // v0.1.383 projection audit: Kotlin DISPLAY_CATEGORY_PRESENTATION and DEFAULT_DISPLAY, Java DISPLAY_CATEGORY_PRESENTATION, Scala DISPLAY_CATEGORY_PRESENTATION, MediaProjectionManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "MediaProjectionManager", "val", "MediaProjection", "val", "MediaProjectionConfig", "val", "VirtualDisplay", "val", "DisplayManager", "val", "Display", "val", "DisplayListener", "val", "createScreenCaptureIntent", "val", "getMediaProjection", "val", "createVirtualDisplay", "val", "registerCallback", "val", "unregisterCallback", "val", "onStop", "val", "onCapturedContentResize", "val", "onCapturedContentVisibilityChanged", "val", "createConfigForDefaultDisplay", "val", "createConfigForUserChoice", "val", "getDisplay", "val", "getDisplays", "val", "registerDisplayListener", "val", "unregisterDisplayListener", "val", "onDisplayAdded", "val", "onDisplayRemoved", "val", "onDisplayChanged", "val", "getDisplayId", "val", "getFlags", "val", "getState", "val", "getRotation", "val", "getRealSize", "val", "getRealMetrics", "val", "getCurrentSizeRange", "val", "getRectSize", "val", "isValid", "val", "getRefreshRate", "val", "getSupportedRefreshRates", "val", "getMode", "val", "getSupportedModes", "val", "getHdrCapabilities", "val", "isHdr", "val", "isWideColorGamut", "val", "getCutout", "val", "getSurface", "val", "setSurface", "val", "onPaused", "val", "onResumed", "val", "onStopped", "val", "val", "val", "val", "val", "getSize", "val", "getMetrics", "val", "MEDIA_PROJECTION_SERVICE", "val", "DISPLAY_SERVICE", "val", "DISPLAY_CATEGORY_PRESENTATION", "val", "VIRTUAL_DISPLAY_FLAG_PUBLIC", "val", "VIRTUAL_DISPLAY_FLAG_PRESENTATION", "val", "VIRTUAL_DISPLAY_FLAG_SECURE", "val", "VIRTUAL_DISPLAY_FLAG_OWN_CONTENT_ONLY", "val", "VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR", "val", "DEFAULT_DISPLAY", "val", "INVALID_DISPLAY", "val", "FLAG_SECURE", "val", "FLAG_PRIVATE", "val", "FLAG_PRESENTATION", "val", "FLAG_ROUND", "val", "STATE_OFF", "val", "STATE_ON", "val", "STATE_DOZE", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: MediaProjectionManager = x; val a1: MediaProjection = x; val a2: MediaProjectionConfig = x; val a3: VirtualDisplay = x; val a4: DisplayManager = x; val a5: Display = x; val a6: DisplayListener = x; val a7: createScreenCaptureIntent = x; val a8: getMediaProjection = x; val a9: createVirtualDisplay = x; val a10: registerCallback = x; val a11: unregisterCallback = x; val a12: onStop = x; val a13: onCapturedContentResize = x; val a14: onCapturedContentVisibilityChanged = x; val a15: createConfigForDefaultDisplay = x; val a16: createConfigForUserChoice = x; val a17: getDisplay = x; val a18: getDisplays = x; val a19: registerDisplayListener = x; val a20: unregisterDisplayListener = x; val a21: onDisplayAdded = x; val a22: onDisplayRemoved = x; val a23: onDisplayChanged = x; val a24: getDisplayId = x; val a25: getFlags = x; val a26: getState = x; val a27: getRotation = x; val a28: getRealSize = x; val a29: getRealMetrics = x; val a30: getCurrentSizeRange = x; val a31: getRectSize = x; val a32: isValid = x; val a33: getRefreshRate = x; val a34: getSupportedRefreshRates = x; val a35: getMode = x; val a36: getSupportedModes = x; val a37: getHdrCapabilities = x; val a38: isHdr = x; val a39: isWideColorGamut = x; val a40: getCutout = x; val a41: getSurface = x; val a42: setSurface = x; val a43: onPaused = x; val a44: onResumed = x; val a45: onStopped = x; val a46: stop = x; val a47: resize = x; val a48: release = x; val a49: getName = x; val a50: getSize = x; val a51: getMetrics = x; val a52: MEDIA_PROJECTION_SERVICE = x; val a53: DISPLAY_SERVICE = x; val a54: DISPLAY_CATEGORY_PRESENTATION = x; val a55: VIRTUAL_DISPLAY_FLAG_PUBLIC = x; val a56: VIRTUAL_DISPLAY_FLAG_PRESENTATION = x; val a57: VIRTUAL_DISPLAY_FLAG_SECURE = x; val a58: VIRTUAL_DISPLAY_FLAG_OWN_CONTENT_ONLY = x; val a59: VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR = x; val a60: DEFAULT_DISPLAY = x; val a61: INVALID_DISPLAY = x; val a62: FLAG_SECURE = x; val a63: FLAG_PRIVATE = x; val a64: FLAG_PRESENTATION = x; val a65: FLAG_ROUND = x; val a66: STATE_OFF = x; val a67: STATE_ON = x; val a68: STATE_DOZE = x; val a69: projection = x; val a70: display = x; val a71: virtual = x; val a72: android = x; val a73: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MediaProjectionManager = x; val a1: MediaProjection = x; val a2: MediaProjectionConfig = x; val a3: VirtualDisplay = x; val a4: DisplayManager = x; val a5: Display = x; val a6: DisplayListener = x; val a7: createScreenCaptureIntent = x; val a8: getMediaProjection = x; val a9: createVirtualDisplay = x; val a10: registerCallback = x; val a11: unregisterCallback = x; val a12: onStop = x; val a13: onCapturedContentResize = x; val a14: onCapturedContentVisibilityChanged = x; val a15: createConfigForDefaultDisplay = x; val a16: createConfigForUserChoice = x; val a17: getDisplay = x; val a18: getDisplays = x; val a19: registerDisplayListener = x; val a20: unregisterDisplayListener = x; val a21: onDisplayAdded = x; val a22: onDisplayRemoved = x; val a23: onDisplayChanged = x; val a24: getDisplayId = x; val a25: getFlags = x; val a26: getState = x; val a27: getRotation = x; val a28: getRealSize = x; val a29: getRealMetrics = x; val a30: getCurrentSizeRange = x; val a31: getRectSize = x; val a32: isValid = x; val a33: getRefreshRate = x; val a34: getSupportedRefreshRates = x; val a35: getMode = x; val a36: getSupportedModes = x; val a37: getHdrCapabilities = x; val a38: isHdr = x; val a39: isWideColorGamut = x; val a40: getCutout = x; val a41: getSurface = x; val a42: setSurface = x; val a43: onPaused = x; val a44: onResumed = x; val a45: onStopped = x; val a46: stop = x; val a47: resize = x; val a48: release = x; val a49: getName = x; val a50: getSize = x; val a51: getMetrics = x; val a52: MEDIA_PROJECTION_SERVICE = x; val a53: DISPLAY_SERVICE = x; val a54: DISPLAY_CATEGORY_PRESENTATION = x; val a55: VIRTUAL_DISPLAY_FLAG_PUBLIC = x; val a56: VIRTUAL_DISPLAY_FLAG_PRESENTATION = x; val a57: VIRTUAL_DISPLAY_FLAG_SECURE = x; val a58: VIRTUAL_DISPLAY_FLAG_OWN_CONTENT_ONLY = x; val a59: VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR = x; val a60: DEFAULT_DISPLAY = x; val a61: INVALID_DISPLAY = x; val a62: FLAG_SECURE = x; val a63: FLAG_PRIVATE = x; val a64: FLAG_PRESENTATION = x; val a65: FLAG_ROUND = x; val a66: STATE_OFF = x; val a67: STATE_ON = x; val a68: STATE_DOZE = x; val a69: projection = x; val a70: display = x; val a71: virtual = x; val a72: android = x; val a73: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "MediaProjectionManager", "val", "VirtualDisplay", "val", "HdrCapabilities", "val", "DisplayCutout", "val", "DeviceProductInfo", "val", "getDeviceProductInfo", "val", "getUniqueId", "val", "getAppVsyncOffsetNanos", "val", "getPresentationDeadlineNanos", "val", "getSupportedColorSpaces", "val", "getPreferredWideColorGamutColorSpace", "val", "getWideColorGamut", "val", "getHdrSdrRatio", "val", "getPhysicalWidth", "val", "getPhysicalHeight", "val", "getAlternativeRefreshRates", "val", "getModeId", "val", "getSupportedHdrTypes", "val", "getDesiredMinLuminance", "val", "getDesiredMaxLuminance", "val", "getDesiredMaxAverageLuminance", "val", "HDR_TYPE_DOLBY_VISION", "val", "HDR_TYPE_HDR10", "val", "HDR_TYPE_HLG", "val", "HDR_TYPE_HDR10_PLUS", "val", "getSafeInsetLeft", "val", "getSafeInsetRight", "val", "getSafeInsetTop", "val", "getSafeInsetBottom", "val", "getBoundingRects", "val", "getWaterfallInsets", "val", "VIRTUAL_DISPLAY_FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD", "val", "VIRTUAL_DISPLAY_FLAG_DESTROY_CONTENT_ON_REMOVAL", "val", "VIRTUAL_DISPLAY_FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS", "val", "VIRTUAL_DISPLAY_FLAG_TRUSTED", "val", "VIRTUAL_DISPLAY_FLAG_OWN_DISPLAY_GROUP", "val", "VIRTUAL_DISPLAY_FLAG_ALWAYS_UNLOCKED", "val", "VIRTUAL_DISPLAY_FLAG_TOUCH_FEEDBACK_DISABLED", "val", "FLAG_SUPPORTS_PROTECTED_BUFFERS", "val", "FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD", "val", "FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS", "val", "FLAG_TRUSTED", "val", "FLAG_OWN_DISPLAY_GROUP", "val", "FLAG_ALWAYS_UNLOCKED", "val", "FLAG_TOUCH_FEEDBACK_DISABLED", "val", "STATE_UNKNOWN", "val", "STATE_DOZE_SUSPEND", "val", "STATE_VR", "val", "STATE_ON_SUSPEND", "val", "DISPLAY_CATEGORY_ALL_INCLUDING_DISABLED", "val", "FOREGROUND_SERVICE_MEDIA_PROJECTION", "val", "CAPTURE_VIDEO_OUTPUT", "val", "CAPTURE_SECURE_VIDEO_OUTPUT", "val", "VirtualDisplayConfig", "val", "val", "val", "val", "val", "getDisplayInfo", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: MediaProjectionManager = x; val a1: VirtualDisplay = x; val a2: HdrCapabilities = x; val a3: DisplayCutout = x; val a4: DeviceProductInfo = x; val a5: getDeviceProductInfo = x; val a6: getUniqueId = x; val a7: getAppVsyncOffsetNanos = x; val a8: getPresentationDeadlineNanos = x; val a9: getSupportedColorSpaces = x; val a10: getPreferredWideColorGamutColorSpace = x; val a11: getWideColorGamut = x; val a12: getHdrSdrRatio = x; val a13: getPhysicalWidth = x; val a14: getPhysicalHeight = x; val a15: getAlternativeRefreshRates = x; val a16: getModeId = x; val a17: getSupportedHdrTypes = x; val a18: getDesiredMinLuminance = x; val a19: getDesiredMaxLuminance = x; val a20: getDesiredMaxAverageLuminance = x; val a21: HDR_TYPE_DOLBY_VISION = x; val a22: HDR_TYPE_HDR10 = x; val a23: HDR_TYPE_HLG = x; val a24: HDR_TYPE_HDR10_PLUS = x; val a25: getSafeInsetLeft = x; val a26: getSafeInsetRight = x; val a27: getSafeInsetTop = x; val a28: getSafeInsetBottom = x; val a29: getBoundingRects = x; val a30: getWaterfallInsets = x; val a31: VIRTUAL_DISPLAY_FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD = x; val a32: VIRTUAL_DISPLAY_FLAG_DESTROY_CONTENT_ON_REMOVAL = x; val a33: VIRTUAL_DISPLAY_FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS = x; val a34: VIRTUAL_DISPLAY_FLAG_TRUSTED = x; val a35: VIRTUAL_DISPLAY_FLAG_OWN_DISPLAY_GROUP = x; val a36: VIRTUAL_DISPLAY_FLAG_ALWAYS_UNLOCKED = x; val a37: VIRTUAL_DISPLAY_FLAG_TOUCH_FEEDBACK_DISABLED = x; val a38: FLAG_SUPPORTS_PROTECTED_BUFFERS = x; val a39: FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD = x; val a40: FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS = x; val a41: FLAG_TRUSTED = x; val a42: FLAG_OWN_DISPLAY_GROUP = x; val a43: FLAG_ALWAYS_UNLOCKED = x; val a44: FLAG_TOUCH_FEEDBACK_DISABLED = x; val a45: STATE_UNKNOWN = x; val a46: STATE_DOZE_SUSPEND = x; val a47: STATE_VR = x; val a48: STATE_ON_SUSPEND = x; val a49: DISPLAY_CATEGORY_ALL_INCLUDING_DISABLED = x; val a50: FOREGROUND_SERVICE_MEDIA_PROJECTION = x; val a51: CAPTURE_VIDEO_OUTPUT = x; val a52: CAPTURE_SECURE_VIDEO_OUTPUT = x; val a53: VirtualDisplayConfig = x; val a54: BrightnessConfiguration = x; val a55: DisplayViewport = x; val a56: getProjectionState = x; val a57: setResizeMode = x; val a58: getDisplayInfo = x; val a59: projection = x; val a60: display = x; val a61: virtual = x; val a62: android = x; val a63: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MediaProjectionManager = x; val a1: VirtualDisplay = x; val a2: HdrCapabilities = x; val a3: DisplayCutout = x; val a4: DeviceProductInfo = x; val a5: getDeviceProductInfo = x; val a6: getUniqueId = x; val a7: getAppVsyncOffsetNanos = x; val a8: getPresentationDeadlineNanos = x; val a9: getSupportedColorSpaces = x; val a10: getPreferredWideColorGamutColorSpace = x; val a11: getWideColorGamut = x; val a12: getHdrSdrRatio = x; val a13: getPhysicalWidth = x; val a14: getPhysicalHeight = x; val a15: getAlternativeRefreshRates = x; val a16: getModeId = x; val a17: getSupportedHdrTypes = x; val a18: getDesiredMinLuminance = x; val a19: getDesiredMaxLuminance = x; val a20: getDesiredMaxAverageLuminance = x; val a21: HDR_TYPE_DOLBY_VISION = x; val a22: HDR_TYPE_HDR10 = x; val a23: HDR_TYPE_HLG = x; val a24: HDR_TYPE_HDR10_PLUS = x; val a25: getSafeInsetLeft = x; val a26: getSafeInsetRight = x; val a27: getSafeInsetTop = x; val a28: getSafeInsetBottom = x; val a29: getBoundingRects = x; val a30: getWaterfallInsets = x; val a31: VIRTUAL_DISPLAY_FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD = x; val a32: VIRTUAL_DISPLAY_FLAG_DESTROY_CONTENT_ON_REMOVAL = x; val a33: VIRTUAL_DISPLAY_FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS = x; val a34: VIRTUAL_DISPLAY_FLAG_TRUSTED = x; val a35: VIRTUAL_DISPLAY_FLAG_OWN_DISPLAY_GROUP = x; val a36: VIRTUAL_DISPLAY_FLAG_ALWAYS_UNLOCKED = x; val a37: VIRTUAL_DISPLAY_FLAG_TOUCH_FEEDBACK_DISABLED = x; val a38: FLAG_SUPPORTS_PROTECTED_BUFFERS = x; val a39: FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD = x; val a40: FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS = x; val a41: FLAG_TRUSTED = x; val a42: FLAG_OWN_DISPLAY_GROUP = x; val a43: FLAG_ALWAYS_UNLOCKED = x; val a44: FLAG_TOUCH_FEEDBACK_DISABLED = x; val a45: STATE_UNKNOWN = x; val a46: STATE_DOZE_SUSPEND = x; val a47: STATE_VR = x; val a48: STATE_ON_SUSPEND = x; val a49: DISPLAY_CATEGORY_ALL_INCLUDING_DISABLED = x; val a50: FOREGROUND_SERVICE_MEDIA_PROJECTION = x; val a51: CAPTURE_VIDEO_OUTPUT = x; val a52: CAPTURE_SECURE_VIDEO_OUTPUT = x; val a53: VirtualDisplayConfig = x; val a54: BrightnessConfiguration = x; val a55: DisplayViewport = x; val a56: getProjectionState = x; val a57: setResizeMode = x; val a58: getDisplayInfo = x; val a59: projection = x; val a60: display = x; val a61: virtual = x; val a62: android = x; val a63: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("MediaProjectionManager", "null", "MediaProjection", "null", "MediaProjectionConfig", "null", "VirtualDisplay", "null", "DisplayManager", "null", "Display", "null", "DisplayListener", "null", "createScreenCaptureIntent", "null", "getMediaProjection", "null", "createVirtualDisplay", "null", "registerCallback", "null", "unregisterCallback", "null", "onStop", "null", "onCapturedContentResize", "null", "onCapturedContentVisibilityChanged", "null", "createConfigForDefaultDisplay", "null", "createConfigForUserChoice", "null", "getDisplay", "null", "getDisplays", "null", "registerDisplayListener", "null", "unregisterDisplayListener", "null", "onDisplayAdded", "null", "onDisplayRemoved", "null", "onDisplayChanged", "null", "getDisplayId", "null", "getFlags", "null", "getState", "null", "getRotation", "null", "getRealSize", "null", "getRealMetrics", "null", "getCurrentSizeRange", "null", "getRectSize", "null", "isValid", "null", "getRefreshRate", "null", "getSupportedRefreshRates", "null", "getMode", "null", "getSupportedModes", "null", "getHdrCapabilities", "null", "isHdr", "null", "isWideColorGamut", "null", "getCutout", "null", "getSurface", "null", "setSurface", "null", "onPaused", "null", "onResumed", "null", "onStopped", "null", "null", "null", "null", "null", "getSize", "null", "getMetrics", "null", "MEDIA_PROJECTION_SERVICE", "null", "DISPLAY_SERVICE", "null", "DISPLAY_CATEGORY_PRESENTATION", "null", "VIRTUAL_DISPLAY_FLAG_PUBLIC", "null", "VIRTUAL_DISPLAY_FLAG_PRESENTATION", "null", "VIRTUAL_DISPLAY_FLAG_SECURE", "null", "VIRTUAL_DISPLAY_FLAG_OWN_CONTENT_ONLY", "null", "VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR", "null", "DEFAULT_DISPLAY", "null", "INVALID_DISPLAY", "null", "FLAG_SECURE", "null", "FLAG_PRIVATE", "null", "FLAG_PRESENTATION", "null", "FLAG_ROUND", "null", "STATE_OFF", "null", "STATE_ON", "null", "STATE_DOZE", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("MediaProjectionManager a0 = null; MediaProjection a1 = null; MediaProjectionConfig a2 = null; VirtualDisplay a3 = null; DisplayManager a4 = null; Display a5 = null; DisplayListener a6 = null; createScreenCaptureIntent a7 = null; getMediaProjection a8 = null; createVirtualDisplay a9 = null; registerCallback a10 = null; unregisterCallback a11 = null; onStop a12 = null; onCapturedContentResize a13 = null; onCapturedContentVisibilityChanged a14 = null; createConfigForDefaultDisplay a15 = null; createConfigForUserChoice a16 = null; getDisplay a17 = null; getDisplays a18 = null; registerDisplayListener a19 = null; unregisterDisplayListener a20 = null; onDisplayAdded a21 = null; onDisplayRemoved a22 = null; onDisplayChanged a23 = null; getDisplayId a24 = null; getFlags a25 = null; getState a26 = null; getRotation a27 = null; getRealSize a28 = null; getRealMetrics a29 = null; getCurrentSizeRange a30 = null; getRectSize a31 = null; isValid a32 = null; getRefreshRate a33 = null; getSupportedRefreshRates a34 = null; getMode a35 = null; getSupportedModes a36 = null; getHdrCapabilities a37 = null; isHdr a38 = null; isWideColorGamut a39 = null; getCutout a40 = null; getSurface a41 = null; setSurface a42 = null; onPaused a43 = null; onResumed a44 = null; onStopped a45 = null; stop a46 = null; resize a47 = null; release a48 = null; getName a49 = null; getSize a50 = null; getMetrics a51 = null; MEDIA_PROJECTION_SERVICE a52 = null; DISPLAY_SERVICE a53 = null; DISPLAY_CATEGORY_PRESENTATION a54 = null; VIRTUAL_DISPLAY_FLAG_PUBLIC a55 = null; VIRTUAL_DISPLAY_FLAG_PRESENTATION a56 = null; VIRTUAL_DISPLAY_FLAG_SECURE a57 = null; VIRTUAL_DISPLAY_FLAG_OWN_CONTENT_ONLY a58 = null; VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR a59 = null; DEFAULT_DISPLAY a60 = null; INVALID_DISPLAY a61 = null; FLAG_SECURE a62 = null; FLAG_PRIVATE a63 = null; FLAG_PRESENTATION a64 = null; FLAG_ROUND a65 = null; STATE_OFF a66 = null; STATE_ON a67 = null; STATE_DOZE a68 = null; projection a69 = null; display a70 = null; virtual a71 = null; android a72 = null; androidx a73 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaProjectionManager a0 = null; MediaProjection a1 = null; MediaProjectionConfig a2 = null; VirtualDisplay a3 = null; DisplayManager a4 = null; Display a5 = null; DisplayListener a6 = null; createScreenCaptureIntent a7 = null; getMediaProjection a8 = null; createVirtualDisplay a9 = null; registerCallback a10 = null; unregisterCallback a11 = null; onStop a12 = null; onCapturedContentResize a13 = null; onCapturedContentVisibilityChanged a14 = null; createConfigForDefaultDisplay a15 = null; createConfigForUserChoice a16 = null; getDisplay a17 = null; getDisplays a18 = null; registerDisplayListener a19 = null; unregisterDisplayListener a20 = null; onDisplayAdded a21 = null; onDisplayRemoved a22 = null; onDisplayChanged a23 = null; getDisplayId a24 = null; getFlags a25 = null; getState a26 = null; getRotation a27 = null; getRealSize a28 = null; getRealMetrics a29 = null; getCurrentSizeRange a30 = null; getRectSize a31 = null; isValid a32 = null; getRefreshRate a33 = null; getSupportedRefreshRates a34 = null; getMode a35 = null; getSupportedModes a36 = null; getHdrCapabilities a37 = null; isHdr a38 = null; isWideColorGamut a39 = null; getCutout a40 = null; getSurface a41 = null; setSurface a42 = null; onPaused a43 = null; onResumed a44 = null; onStopped a45 = null; stop a46 = null; resize a47 = null; release a48 = null; getName a49 = null; getSize a50 = null; getMetrics a51 = null; MEDIA_PROJECTION_SERVICE a52 = null; DISPLAY_SERVICE a53 = null; DISPLAY_CATEGORY_PRESENTATION a54 = null; VIRTUAL_DISPLAY_FLAG_PUBLIC a55 = null; VIRTUAL_DISPLAY_FLAG_PRESENTATION a56 = null; VIRTUAL_DISPLAY_FLAG_SECURE a57 = null; VIRTUAL_DISPLAY_FLAG_OWN_CONTENT_ONLY a58 = null; VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR a59 = null; DEFAULT_DISPLAY a60 = null; INVALID_DISPLAY a61 = null; FLAG_SECURE a62 = null; FLAG_PRIVATE a63 = null; FLAG_PRESENTATION a64 = null; FLAG_ROUND a65 = null; STATE_OFF a66 = null; STATE_ON a67 = null; STATE_DOZE a68 = null; projection a69 = null; display a70 = null; virtual a71 = null; android a72 = null; androidx a73 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("MediaProjectionManager", "null", "VirtualDisplay", "null", "HdrCapabilities", "null", "DisplayCutout", "null", "DeviceProductInfo", "null", "getDeviceProductInfo", "null", "getUniqueId", "null", "getAppVsyncOffsetNanos", "null", "getPresentationDeadlineNanos", "null", "getSupportedColorSpaces", "null", "getPreferredWideColorGamutColorSpace", "null", "getWideColorGamut", "null", "getHdrSdrRatio", "null", "getPhysicalWidth", "null", "getPhysicalHeight", "null", "getAlternativeRefreshRates", "null", "getModeId", "null", "getSupportedHdrTypes", "null", "getDesiredMinLuminance", "null", "getDesiredMaxLuminance", "null", "getDesiredMaxAverageLuminance", "null", "HDR_TYPE_DOLBY_VISION", "null", "HDR_TYPE_HDR10", "null", "HDR_TYPE_HLG", "null", "HDR_TYPE_HDR10_PLUS", "null", "getSafeInsetLeft", "null", "getSafeInsetRight", "null", "getSafeInsetTop", "null", "getSafeInsetBottom", "null", "getBoundingRects", "null", "getWaterfallInsets", "null", "VIRTUAL_DISPLAY_FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD", "null", "VIRTUAL_DISPLAY_FLAG_DESTROY_CONTENT_ON_REMOVAL", "null", "VIRTUAL_DISPLAY_FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS", "null", "VIRTUAL_DISPLAY_FLAG_TRUSTED", "null", "VIRTUAL_DISPLAY_FLAG_OWN_DISPLAY_GROUP", "null", "VIRTUAL_DISPLAY_FLAG_ALWAYS_UNLOCKED", "null", "VIRTUAL_DISPLAY_FLAG_TOUCH_FEEDBACK_DISABLED", "null", "FLAG_SUPPORTS_PROTECTED_BUFFERS", "null", "FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD", "null", "FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS", "null", "FLAG_TRUSTED", "null", "FLAG_OWN_DISPLAY_GROUP", "null", "FLAG_ALWAYS_UNLOCKED", "null", "FLAG_TOUCH_FEEDBACK_DISABLED", "null", "STATE_UNKNOWN", "null", "STATE_DOZE_SUSPEND", "null", "STATE_VR", "null", "STATE_ON_SUSPEND", "null", "DISPLAY_CATEGORY_ALL_INCLUDING_DISABLED", "null", "FOREGROUND_SERVICE_MEDIA_PROJECTION", "null", "CAPTURE_VIDEO_OUTPUT", "null", "CAPTURE_SECURE_VIDEO_OUTPUT", "null", "VirtualDisplayConfig", "null", "null", "null", "null", "null", "getDisplayInfo", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("MediaProjectionManager a0 = null; VirtualDisplay a1 = null; HdrCapabilities a2 = null; DisplayCutout a3 = null; DeviceProductInfo a4 = null; getDeviceProductInfo a5 = null; getUniqueId a6 = null; getAppVsyncOffsetNanos a7 = null; getPresentationDeadlineNanos a8 = null; getSupportedColorSpaces a9 = null; getPreferredWideColorGamutColorSpace a10 = null; getWideColorGamut a11 = null; getHdrSdrRatio a12 = null; getPhysicalWidth a13 = null; getPhysicalHeight a14 = null; getAlternativeRefreshRates a15 = null; getModeId a16 = null; getSupportedHdrTypes a17 = null; getDesiredMinLuminance a18 = null; getDesiredMaxLuminance a19 = null; getDesiredMaxAverageLuminance a20 = null; HDR_TYPE_DOLBY_VISION a21 = null; HDR_TYPE_HDR10 a22 = null; HDR_TYPE_HLG a23 = null; HDR_TYPE_HDR10_PLUS a24 = null; getSafeInsetLeft a25 = null; getSafeInsetRight a26 = null; getSafeInsetTop a27 = null; getSafeInsetBottom a28 = null; getBoundingRects a29 = null; getWaterfallInsets a30 = null; VIRTUAL_DISPLAY_FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD a31 = null; VIRTUAL_DISPLAY_FLAG_DESTROY_CONTENT_ON_REMOVAL a32 = null; VIRTUAL_DISPLAY_FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS a33 = null; VIRTUAL_DISPLAY_FLAG_TRUSTED a34 = null; VIRTUAL_DISPLAY_FLAG_OWN_DISPLAY_GROUP a35 = null; VIRTUAL_DISPLAY_FLAG_ALWAYS_UNLOCKED a36 = null; VIRTUAL_DISPLAY_FLAG_TOUCH_FEEDBACK_DISABLED a37 = null; FLAG_SUPPORTS_PROTECTED_BUFFERS a38 = null; FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD a39 = null; FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS a40 = null; FLAG_TRUSTED a41 = null; FLAG_OWN_DISPLAY_GROUP a42 = null; FLAG_ALWAYS_UNLOCKED a43 = null; FLAG_TOUCH_FEEDBACK_DISABLED a44 = null; STATE_UNKNOWN a45 = null; STATE_DOZE_SUSPEND a46 = null; STATE_VR a47 = null; STATE_ON_SUSPEND a48 = null; DISPLAY_CATEGORY_ALL_INCLUDING_DISABLED a49 = null; FOREGROUND_SERVICE_MEDIA_PROJECTION a50 = null; CAPTURE_VIDEO_OUTPUT a51 = null; CAPTURE_SECURE_VIDEO_OUTPUT a52 = null; VirtualDisplayConfig a53 = null; BrightnessConfiguration a54 = null; DisplayViewport a55 = null; getProjectionState a56 = null; setResizeMode a57 = null; getDisplayInfo a58 = null; projection a59 = null; display a60 = null; virtual a61 = null; android a62 = null; androidx a63 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaProjectionManager a0 = null; VirtualDisplay a1 = null; HdrCapabilities a2 = null; DisplayCutout a3 = null; DeviceProductInfo a4 = null; getDeviceProductInfo a5 = null; getUniqueId a6 = null; getAppVsyncOffsetNanos a7 = null; getPresentationDeadlineNanos a8 = null; getSupportedColorSpaces a9 = null; getPreferredWideColorGamutColorSpace a10 = null; getWideColorGamut a11 = null; getHdrSdrRatio a12 = null; getPhysicalWidth a13 = null; getPhysicalHeight a14 = null; getAlternativeRefreshRates a15 = null; getModeId a16 = null; getSupportedHdrTypes a17 = null; getDesiredMinLuminance a18 = null; getDesiredMaxLuminance a19 = null; getDesiredMaxAverageLuminance a20 = null; HDR_TYPE_DOLBY_VISION a21 = null; HDR_TYPE_HDR10 a22 = null; HDR_TYPE_HLG a23 = null; HDR_TYPE_HDR10_PLUS a24 = null; getSafeInsetLeft a25 = null; getSafeInsetRight a26 = null; getSafeInsetTop a27 = null; getSafeInsetBottom a28 = null; getBoundingRects a29 = null; getWaterfallInsets a30 = null; VIRTUAL_DISPLAY_FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD a31 = null; VIRTUAL_DISPLAY_FLAG_DESTROY_CONTENT_ON_REMOVAL a32 = null; VIRTUAL_DISPLAY_FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS a33 = null; VIRTUAL_DISPLAY_FLAG_TRUSTED a34 = null; VIRTUAL_DISPLAY_FLAG_OWN_DISPLAY_GROUP a35 = null; VIRTUAL_DISPLAY_FLAG_ALWAYS_UNLOCKED a36 = null; VIRTUAL_DISPLAY_FLAG_TOUCH_FEEDBACK_DISABLED a37 = null; FLAG_SUPPORTS_PROTECTED_BUFFERS a38 = null; FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD a39 = null; FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS a40 = null; FLAG_TRUSTED a41 = null; FLAG_OWN_DISPLAY_GROUP a42 = null; FLAG_ALWAYS_UNLOCKED a43 = null; FLAG_TOUCH_FEEDBACK_DISABLED a44 = null; STATE_UNKNOWN a45 = null; STATE_DOZE_SUSPEND a46 = null; STATE_VR a47 = null; STATE_ON_SUSPEND a48 = null; DISPLAY_CATEGORY_ALL_INCLUDING_DISABLED a49 = null; FOREGROUND_SERVICE_MEDIA_PROJECTION a50 = null; CAPTURE_VIDEO_OUTPUT a51 = null; CAPTURE_SECURE_VIDEO_OUTPUT a52 = null; VirtualDisplayConfig a53 = null; BrightnessConfiguration a54 = null; DisplayViewport a55 = null; getProjectionState a56 = null; setResizeMode a57 = null; getDisplayInfo a58 = null; projection a59 = null; display a60 = null; virtual a61 = null; android a62 = null; androidx a63 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "MediaProjectionManager", "null", "val", "MediaProjection", "null", "val", "MediaProjectionConfig", "null", "val", "VirtualDisplay", "null", "val", "DisplayManager", "null", "val", "Display", "null", "val", "DisplayListener", "null", "val", "createScreenCaptureIntent", "null", "val", "getMediaProjection", "null", "val", "createVirtualDisplay", "null", "val", "registerCallback", "null", "val", "unregisterCallback", "null", "val", "onStop", "null", "val", "onCapturedContentResize", "null", "val", "onCapturedContentVisibilityChanged", "null", "val", "createConfigForDefaultDisplay", "null", "val", "createConfigForUserChoice", "null", "val", "getDisplay", "null", "val", "getDisplays", "null", "val", "registerDisplayListener", "null", "val", "unregisterDisplayListener", "null", "val", "onDisplayAdded", "null", "val", "onDisplayRemoved", "null", "val", "onDisplayChanged", "null", "val", "getDisplayId", "null", "val", "getFlags", "null", "val", "getState", "null", "val", "getRotation", "null", "val", "getRealSize", "null", "val", "getRealMetrics", "null", "val", "getCurrentSizeRange", "null", "val", "getRectSize", "null", "val", "isValid", "null", "val", "getRefreshRate", "null", "val", "getSupportedRefreshRates", "null", "val", "getMode", "null", "val", "getSupportedModes", "null", "val", "getHdrCapabilities", "null", "val", "isHdr", "null", "val", "isWideColorGamut", "null", "val", "getCutout", "null", "val", "getSurface", "null", "val", "setSurface", "null", "val", "onPaused", "null", "val", "onResumed", "null", "val", "onStopped", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "getSize", "null", "val", "getMetrics", "null", "val", "MEDIA_PROJECTION_SERVICE", "null", "val", "DISPLAY_SERVICE", "null", "val", "DISPLAY_CATEGORY_PRESENTATION", "null", "val", "VIRTUAL_DISPLAY_FLAG_PUBLIC", "null", "val", "VIRTUAL_DISPLAY_FLAG_PRESENTATION", "null", "val", "VIRTUAL_DISPLAY_FLAG_SECURE", "null", "val", "VIRTUAL_DISPLAY_FLAG_OWN_CONTENT_ONLY", "null", "val", "VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR", "null", "val", "DEFAULT_DISPLAY", "null", "val", "INVALID_DISPLAY", "null", "val", "FLAG_SECURE", "null", "val", "FLAG_PRIVATE", "null", "val", "FLAG_PRESENTATION", "null", "val", "FLAG_ROUND", "null", "val", "STATE_OFF", "null", "val", "STATE_ON", "null", "val", "STATE_DOZE", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: MediaProjectionManager = null; val a1: MediaProjection = null; val a2: MediaProjectionConfig = null; val a3: VirtualDisplay = null; val a4: DisplayManager = null; val a5: Display = null; val a6: DisplayListener = null; val a7: createScreenCaptureIntent = null; val a8: getMediaProjection = null; val a9: createVirtualDisplay = null; val a10: registerCallback = null; val a11: unregisterCallback = null; val a12: onStop = null; val a13: onCapturedContentResize = null; val a14: onCapturedContentVisibilityChanged = null; val a15: createConfigForDefaultDisplay = null; val a16: createConfigForUserChoice = null; val a17: getDisplay = null; val a18: getDisplays = null; val a19: registerDisplayListener = null; val a20: unregisterDisplayListener = null; val a21: onDisplayAdded = null; val a22: onDisplayRemoved = null; val a23: onDisplayChanged = null; val a24: getDisplayId = null; val a25: getFlags = null; val a26: getState = null; val a27: getRotation = null; val a28: getRealSize = null; val a29: getRealMetrics = null; val a30: getCurrentSizeRange = null; val a31: getRectSize = null; val a32: isValid = null; val a33: getRefreshRate = null; val a34: getSupportedRefreshRates = null; val a35: getMode = null; val a36: getSupportedModes = null; val a37: getHdrCapabilities = null; val a38: isHdr = null; val a39: isWideColorGamut = null; val a40: getCutout = null; val a41: getSurface = null; val a42: setSurface = null; val a43: onPaused = null; val a44: onResumed = null; val a45: onStopped = null; val a46: stop = null; val a47: resize = null; val a48: release = null; val a49: getName = null; val a50: getSize = null; val a51: getMetrics = null; val a52: MEDIA_PROJECTION_SERVICE = null; val a53: DISPLAY_SERVICE = null; val a54: DISPLAY_CATEGORY_PRESENTATION = null; val a55: VIRTUAL_DISPLAY_FLAG_PUBLIC = null; val a56: VIRTUAL_DISPLAY_FLAG_PRESENTATION = null; val a57: VIRTUAL_DISPLAY_FLAG_SECURE = null; val a58: VIRTUAL_DISPLAY_FLAG_OWN_CONTENT_ONLY = null; val a59: VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR = null; val a60: DEFAULT_DISPLAY = null; val a61: INVALID_DISPLAY = null; val a62: FLAG_SECURE = null; val a63: FLAG_PRIVATE = null; val a64: FLAG_PRESENTATION = null; val a65: FLAG_ROUND = null; val a66: STATE_OFF = null; val a67: STATE_ON = null; val a68: STATE_DOZE = null; val a69: projection = null; val a70: display = null; val a71: virtual = null; val a72: android = null; val a73: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MediaProjectionManager = null; val a1: MediaProjection = null; val a2: MediaProjectionConfig = null; val a3: VirtualDisplay = null; val a4: DisplayManager = null; val a5: Display = null; val a6: DisplayListener = null; val a7: createScreenCaptureIntent = null; val a8: getMediaProjection = null; val a9: createVirtualDisplay = null; val a10: registerCallback = null; val a11: unregisterCallback = null; val a12: onStop = null; val a13: onCapturedContentResize = null; val a14: onCapturedContentVisibilityChanged = null; val a15: createConfigForDefaultDisplay = null; val a16: createConfigForUserChoice = null; val a17: getDisplay = null; val a18: getDisplays = null; val a19: registerDisplayListener = null; val a20: unregisterDisplayListener = null; val a21: onDisplayAdded = null; val a22: onDisplayRemoved = null; val a23: onDisplayChanged = null; val a24: getDisplayId = null; val a25: getFlags = null; val a26: getState = null; val a27: getRotation = null; val a28: getRealSize = null; val a29: getRealMetrics = null; val a30: getCurrentSizeRange = null; val a31: getRectSize = null; val a32: isValid = null; val a33: getRefreshRate = null; val a34: getSupportedRefreshRates = null; val a35: getMode = null; val a36: getSupportedModes = null; val a37: getHdrCapabilities = null; val a38: isHdr = null; val a39: isWideColorGamut = null; val a40: getCutout = null; val a41: getSurface = null; val a42: setSurface = null; val a43: onPaused = null; val a44: onResumed = null; val a45: onStopped = null; val a46: stop = null; val a47: resize = null; val a48: release = null; val a49: getName = null; val a50: getSize = null; val a51: getMetrics = null; val a52: MEDIA_PROJECTION_SERVICE = null; val a53: DISPLAY_SERVICE = null; val a54: DISPLAY_CATEGORY_PRESENTATION = null; val a55: VIRTUAL_DISPLAY_FLAG_PUBLIC = null; val a56: VIRTUAL_DISPLAY_FLAG_PRESENTATION = null; val a57: VIRTUAL_DISPLAY_FLAG_SECURE = null; val a58: VIRTUAL_DISPLAY_FLAG_OWN_CONTENT_ONLY = null; val a59: VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR = null; val a60: DEFAULT_DISPLAY = null; val a61: INVALID_DISPLAY = null; val a62: FLAG_SECURE = null; val a63: FLAG_PRIVATE = null; val a64: FLAG_PRESENTATION = null; val a65: FLAG_ROUND = null; val a66: STATE_OFF = null; val a67: STATE_ON = null; val a68: STATE_DOZE = null; val a69: projection = null; val a70: display = null; val a71: virtual = null; val a72: android = null; val a73: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "MediaProjectionManager", "null", "val", "VirtualDisplay", "null", "val", "HdrCapabilities", "null", "val", "DisplayCutout", "null", "val", "DeviceProductInfo", "null", "val", "getDeviceProductInfo", "null", "val", "getUniqueId", "null", "val", "getAppVsyncOffsetNanos", "null", "val", "getPresentationDeadlineNanos", "null", "val", "getSupportedColorSpaces", "null", "val", "getPreferredWideColorGamutColorSpace", "null", "val", "getWideColorGamut", "null", "val", "getHdrSdrRatio", "null", "val", "getPhysicalWidth", "null", "val", "getPhysicalHeight", "null", "val", "getAlternativeRefreshRates", "null", "val", "getModeId", "null", "val", "getSupportedHdrTypes", "null", "val", "getDesiredMinLuminance", "null", "val", "getDesiredMaxLuminance", "null", "val", "getDesiredMaxAverageLuminance", "null", "val", "HDR_TYPE_DOLBY_VISION", "null", "val", "HDR_TYPE_HDR10", "null", "val", "HDR_TYPE_HLG", "null", "val", "HDR_TYPE_HDR10_PLUS", "null", "val", "getSafeInsetLeft", "null", "val", "getSafeInsetRight", "null", "val", "getSafeInsetTop", "null", "val", "getSafeInsetBottom", "null", "val", "getBoundingRects", "null", "val", "getWaterfallInsets", "null", "val", "VIRTUAL_DISPLAY_FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD", "null", "val", "VIRTUAL_DISPLAY_FLAG_DESTROY_CONTENT_ON_REMOVAL", "null", "val", "VIRTUAL_DISPLAY_FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS", "null", "val", "VIRTUAL_DISPLAY_FLAG_TRUSTED", "null", "val", "VIRTUAL_DISPLAY_FLAG_OWN_DISPLAY_GROUP", "null", "val", "VIRTUAL_DISPLAY_FLAG_ALWAYS_UNLOCKED", "null", "val", "VIRTUAL_DISPLAY_FLAG_TOUCH_FEEDBACK_DISABLED", "null", "val", "FLAG_SUPPORTS_PROTECTED_BUFFERS", "null", "val", "FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD", "null", "val", "FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS", "null", "val", "FLAG_TRUSTED", "null", "val", "FLAG_OWN_DISPLAY_GROUP", "null", "val", "FLAG_ALWAYS_UNLOCKED", "null", "val", "FLAG_TOUCH_FEEDBACK_DISABLED", "null", "val", "STATE_UNKNOWN", "null", "val", "STATE_DOZE_SUSPEND", "null", "val", "STATE_VR", "null", "val", "STATE_ON_SUSPEND", "null", "val", "DISPLAY_CATEGORY_ALL_INCLUDING_DISABLED", "null", "val", "FOREGROUND_SERVICE_MEDIA_PROJECTION", "null", "val", "CAPTURE_VIDEO_OUTPUT", "null", "val", "CAPTURE_SECURE_VIDEO_OUTPUT", "null", "val", "VirtualDisplayConfig", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "getDisplayInfo", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: MediaProjectionManager = null; val a1: VirtualDisplay = null; val a2: HdrCapabilities = null; val a3: DisplayCutout = null; val a4: DeviceProductInfo = null; val a5: getDeviceProductInfo = null; val a6: getUniqueId = null; val a7: getAppVsyncOffsetNanos = null; val a8: getPresentationDeadlineNanos = null; val a9: getSupportedColorSpaces = null; val a10: getPreferredWideColorGamutColorSpace = null; val a11: getWideColorGamut = null; val a12: getHdrSdrRatio = null; val a13: getPhysicalWidth = null; val a14: getPhysicalHeight = null; val a15: getAlternativeRefreshRates = null; val a16: getModeId = null; val a17: getSupportedHdrTypes = null; val a18: getDesiredMinLuminance = null; val a19: getDesiredMaxLuminance = null; val a20: getDesiredMaxAverageLuminance = null; val a21: HDR_TYPE_DOLBY_VISION = null; val a22: HDR_TYPE_HDR10 = null; val a23: HDR_TYPE_HLG = null; val a24: HDR_TYPE_HDR10_PLUS = null; val a25: getSafeInsetLeft = null; val a26: getSafeInsetRight = null; val a27: getSafeInsetTop = null; val a28: getSafeInsetBottom = null; val a29: getBoundingRects = null; val a30: getWaterfallInsets = null; val a31: VIRTUAL_DISPLAY_FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD = null; val a32: VIRTUAL_DISPLAY_FLAG_DESTROY_CONTENT_ON_REMOVAL = null; val a33: VIRTUAL_DISPLAY_FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS = null; val a34: VIRTUAL_DISPLAY_FLAG_TRUSTED = null; val a35: VIRTUAL_DISPLAY_FLAG_OWN_DISPLAY_GROUP = null; val a36: VIRTUAL_DISPLAY_FLAG_ALWAYS_UNLOCKED = null; val a37: VIRTUAL_DISPLAY_FLAG_TOUCH_FEEDBACK_DISABLED = null; val a38: FLAG_SUPPORTS_PROTECTED_BUFFERS = null; val a39: FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD = null; val a40: FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS = null; val a41: FLAG_TRUSTED = null; val a42: FLAG_OWN_DISPLAY_GROUP = null; val a43: FLAG_ALWAYS_UNLOCKED = null; val a44: FLAG_TOUCH_FEEDBACK_DISABLED = null; val a45: STATE_UNKNOWN = null; val a46: STATE_DOZE_SUSPEND = null; val a47: STATE_VR = null; val a48: STATE_ON_SUSPEND = null; val a49: DISPLAY_CATEGORY_ALL_INCLUDING_DISABLED = null; val a50: FOREGROUND_SERVICE_MEDIA_PROJECTION = null; val a51: CAPTURE_VIDEO_OUTPUT = null; val a52: CAPTURE_SECURE_VIDEO_OUTPUT = null; val a53: VirtualDisplayConfig = null; val a54: BrightnessConfiguration = null; val a55: DisplayViewport = null; val a56: getProjectionState = null; val a57: setResizeMode = null; val a58: getDisplayInfo = null; val a59: projection = null; val a60: display = null; val a61: virtual = null; val a62: android = null; val a63: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MediaProjectionManager = null; val a1: VirtualDisplay = null; val a2: HdrCapabilities = null; val a3: DisplayCutout = null; val a4: DeviceProductInfo = null; val a5: getDeviceProductInfo = null; val a6: getUniqueId = null; val a7: getAppVsyncOffsetNanos = null; val a8: getPresentationDeadlineNanos = null; val a9: getSupportedColorSpaces = null; val a10: getPreferredWideColorGamutColorSpace = null; val a11: getWideColorGamut = null; val a12: getHdrSdrRatio = null; val a13: getPhysicalWidth = null; val a14: getPhysicalHeight = null; val a15: getAlternativeRefreshRates = null; val a16: getModeId = null; val a17: getSupportedHdrTypes = null; val a18: getDesiredMinLuminance = null; val a19: getDesiredMaxLuminance = null; val a20: getDesiredMaxAverageLuminance = null; val a21: HDR_TYPE_DOLBY_VISION = null; val a22: HDR_TYPE_HDR10 = null; val a23: HDR_TYPE_HLG = null; val a24: HDR_TYPE_HDR10_PLUS = null; val a25: getSafeInsetLeft = null; val a26: getSafeInsetRight = null; val a27: getSafeInsetTop = null; val a28: getSafeInsetBottom = null; val a29: getBoundingRects = null; val a30: getWaterfallInsets = null; val a31: VIRTUAL_DISPLAY_FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD = null; val a32: VIRTUAL_DISPLAY_FLAG_DESTROY_CONTENT_ON_REMOVAL = null; val a33: VIRTUAL_DISPLAY_FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS = null; val a34: VIRTUAL_DISPLAY_FLAG_TRUSTED = null; val a35: VIRTUAL_DISPLAY_FLAG_OWN_DISPLAY_GROUP = null; val a36: VIRTUAL_DISPLAY_FLAG_ALWAYS_UNLOCKED = null; val a37: VIRTUAL_DISPLAY_FLAG_TOUCH_FEEDBACK_DISABLED = null; val a38: FLAG_SUPPORTS_PROTECTED_BUFFERS = null; val a39: FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD = null; val a40: FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS = null; val a41: FLAG_TRUSTED = null; val a42: FLAG_OWN_DISPLAY_GROUP = null; val a43: FLAG_ALWAYS_UNLOCKED = null; val a44: FLAG_TOUCH_FEEDBACK_DISABLED = null; val a45: STATE_UNKNOWN = null; val a46: STATE_DOZE_SUSPEND = null; val a47: STATE_VR = null; val a48: STATE_ON_SUSPEND = null; val a49: DISPLAY_CATEGORY_ALL_INCLUDING_DISABLED = null; val a50: FOREGROUND_SERVICE_MEDIA_PROJECTION = null; val a51: CAPTURE_VIDEO_OUTPUT = null; val a52: CAPTURE_SECURE_VIDEO_OUTPUT = null; val a53: VirtualDisplayConfig = null; val a54: BrightnessConfiguration = null; val a55: DisplayViewport = null; val a56: getProjectionState = null; val a57: setResizeMode = null; val a58: getDisplayInfo = null; val a59: projection = null; val a60: display = null; val a61: virtual = null; val a62: android = null; val a63: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun projection383JsSwiftGroovyObjc() {
        // v0.1.383 projection audit: JS getDisplayMedia dyes as before and MediaProjection stays plain, Swift SCStream confirm-only, Groovy DISPLAY_CATEGORY_PRESENTATION dyes, ObjC SCStream confirm-only.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "getDisplayMedia", "const", "MediaStream", "const", "MediaStreamTrack", "const", "CaptureController", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = getDisplayMedia; const a1 = MediaStream; const a2 = MediaStreamTrack; const a3 = CaptureController; const a4 = MediaProjection; const a5 = VirtualDisplay; const a6 = projection; const a7 = display; const a8 = window; const a9 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = getDisplayMedia; const a1 = MediaStream; const a2 = MediaStreamTrack; const a3 = CaptureController; const a4 = MediaProjection; const a5 = VirtualDisplay; const a6 = projection; const a7 = display; const a8 = window; const a9 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "getDisplayMedia", "const", "MediaStream", "const", "MediaStreamTrack", "const", "CaptureController", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = getDisplayMedia; const a1 = MediaStream; const a2 = MediaStreamTrack; const a3 = CaptureController; const a4 = MediaProjection; const a5 = VirtualDisplay; const a6 = projection; const a7 = display; const a8 = window; const a9 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = getDisplayMedia; const a1 = MediaStream; const a2 = MediaStreamTrack; const a3 = CaptureController; const a4 = MediaProjection; const a5 = VirtualDisplay; const a6 = projection; const a7 = display; const a8 = window; const a9 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "getDisplayMedia", "let", "MediaStream", "let", "MediaStreamTrack", "let", "CaptureController", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: getDisplayMedia = x; let a1: MediaStream = x; let a2: MediaStreamTrack = x; let a3: CaptureController = x; let a4: MediaProjection = x; let a5: VirtualDisplay = x; let a6: projection = x; let a7: display = x; let a8: window = x; let a9: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: getDisplayMedia = x; let a1: MediaStream = x; let a2: MediaStreamTrack = x; let a3: CaptureController = x; let a4: MediaProjection = x; let a5: VirtualDisplay = x; let a6: projection = x; let a7: display = x; let a8: window = x; let a9: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "getDisplayMedia", "let", "MediaStream", "let", "MediaStreamTrack", "let", "CaptureController", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: getDisplayMedia = x; let a1: MediaStream = x; let a2: MediaStreamTrack = x; let a3: CaptureController = x; let a4: MediaProjection = x; let a5: VirtualDisplay = x; let a6: projection = x; let a7: display = x; let a8: window = x; let a9: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: getDisplayMedia = x; let a1: MediaStream = x; let a2: MediaStreamTrack = x; let a3: CaptureController = x; let a4: MediaProjection = x; let a5: VirtualDisplay = x; let a6: projection = x; let a7: display = x; let a8: window = x; let a9: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "RPScreenRecorder", "var", "RPPreviewViewController", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: SCStream = x; var a1: SCShareableContent = x; var a2: SCContentFilter = x; var a3: SCStreamConfiguration = x; var a4: SCDisplay = x; var a5: SCWindow = x; var a6: SCRunningApplication = x; var a7: SCStreamDelegate = x; var a8: RPScreenRecorder = x; var a9: RPPreviewViewController = x; var a10: projection = x; var a11: display = x; var a12: screencapturekit = x; var a13: replaykit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SCStream = x; var a1: SCShareableContent = x; var a2: SCContentFilter = x; var a3: SCStreamConfiguration = x; var a4: SCDisplay = x; var a5: SCWindow = x; var a6: SCRunningApplication = x; var a7: SCStreamDelegate = x; var a8: RPScreenRecorder = x; var a9: RPPreviewViewController = x; var a10: projection = x; var a11: display = x; var a12: screencapturekit = x; var a13: replaykit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "RPScreenRecorder", "var", "RPPreviewViewController", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: SCStream = x; var a1: SCShareableContent = x; var a2: SCContentFilter = x; var a3: SCStreamConfiguration = x; var a4: SCDisplay = x; var a5: SCWindow = x; var a6: SCRunningApplication = x; var a7: SCStreamDelegate = x; var a8: RPScreenRecorder = x; var a9: RPPreviewViewController = x; var a10: projection = x; var a11: display = x; var a12: screencapturekit = x; var a13: replaykit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SCStream = x; var a1: SCShareableContent = x; var a2: SCContentFilter = x; var a3: SCStreamConfiguration = x; var a4: SCDisplay = x; var a5: SCWindow = x; var a6: SCRunningApplication = x; var a7: SCStreamDelegate = x; var a8: RPScreenRecorder = x; var a9: RPPreviewViewController = x; var a10: projection = x; var a11: display = x; var a12: screencapturekit = x; var a13: replaykit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("MediaProjectionManager", "null", "MediaProjection", "null", "MediaProjectionConfig", "null", "VirtualDisplay", "null", "DisplayManager", "null", "Display", "null", "DisplayListener", "null", "createScreenCaptureIntent", "null", "getMediaProjection", "null", "createVirtualDisplay", "null", "registerCallback", "null", "unregisterCallback", "null", "onStop", "null", "onCapturedContentResize", "null", "onCapturedContentVisibilityChanged", "null", "createConfigForDefaultDisplay", "null", "createConfigForUserChoice", "null", "getDisplay", "null", "getDisplays", "null", "registerDisplayListener", "null", "unregisterDisplayListener", "null", "onDisplayAdded", "null", "onDisplayRemoved", "null", "onDisplayChanged", "null", "getDisplayId", "null", "getFlags", "null", "getState", "null", "getRotation", "null", "getRealSize", "null", "getRealMetrics", "null", "getCurrentSizeRange", "null", "getRectSize", "null", "isValid", "null", "getRefreshRate", "null", "getSupportedRefreshRates", "null", "getMode", "null", "getSupportedModes", "null", "getHdrCapabilities", "null", "isHdr", "null", "isWideColorGamut", "null", "getCutout", "null", "getSurface", "null", "setSurface", "null", "onPaused", "null", "onResumed", "null", "onStopped", "null", "null", "null", "null", "null", "getSize", "null", "getMetrics", "null", "MEDIA_PROJECTION_SERVICE", "null", "DISPLAY_SERVICE", "null", "DISPLAY_CATEGORY_PRESENTATION", "null", "VIRTUAL_DISPLAY_FLAG_PUBLIC", "null", "VIRTUAL_DISPLAY_FLAG_PRESENTATION", "null", "VIRTUAL_DISPLAY_FLAG_SECURE", "null", "VIRTUAL_DISPLAY_FLAG_OWN_CONTENT_ONLY", "null", "VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR", "null", "DEFAULT_DISPLAY", "null", "INVALID_DISPLAY", "null", "FLAG_SECURE", "null", "FLAG_PRIVATE", "null", "FLAG_PRESENTATION", "null", "FLAG_ROUND", "null", "STATE_OFF", "null", "STATE_ON", "null", "STATE_DOZE", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("MediaProjectionManager a0 = null; MediaProjection a1 = null; MediaProjectionConfig a2 = null; VirtualDisplay a3 = null; DisplayManager a4 = null; Display a5 = null; DisplayListener a6 = null; createScreenCaptureIntent a7 = null; getMediaProjection a8 = null; createVirtualDisplay a9 = null; registerCallback a10 = null; unregisterCallback a11 = null; onStop a12 = null; onCapturedContentResize a13 = null; onCapturedContentVisibilityChanged a14 = null; createConfigForDefaultDisplay a15 = null; createConfigForUserChoice a16 = null; getDisplay a17 = null; getDisplays a18 = null; registerDisplayListener a19 = null; unregisterDisplayListener a20 = null; onDisplayAdded a21 = null; onDisplayRemoved a22 = null; onDisplayChanged a23 = null; getDisplayId a24 = null; getFlags a25 = null; getState a26 = null; getRotation a27 = null; getRealSize a28 = null; getRealMetrics a29 = null; getCurrentSizeRange a30 = null; getRectSize a31 = null; isValid a32 = null; getRefreshRate a33 = null; getSupportedRefreshRates a34 = null; getMode a35 = null; getSupportedModes a36 = null; getHdrCapabilities a37 = null; isHdr a38 = null; isWideColorGamut a39 = null; getCutout a40 = null; getSurface a41 = null; setSurface a42 = null; onPaused a43 = null; onResumed a44 = null; onStopped a45 = null; stop a46 = null; resize a47 = null; release a48 = null; getName a49 = null; getSize a50 = null; getMetrics a51 = null; MEDIA_PROJECTION_SERVICE a52 = null; DISPLAY_SERVICE a53 = null; DISPLAY_CATEGORY_PRESENTATION a54 = null; VIRTUAL_DISPLAY_FLAG_PUBLIC a55 = null; VIRTUAL_DISPLAY_FLAG_PRESENTATION a56 = null; VIRTUAL_DISPLAY_FLAG_SECURE a57 = null; VIRTUAL_DISPLAY_FLAG_OWN_CONTENT_ONLY a58 = null; VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR a59 = null; DEFAULT_DISPLAY a60 = null; INVALID_DISPLAY a61 = null; FLAG_SECURE a62 = null; FLAG_PRIVATE a63 = null; FLAG_PRESENTATION a64 = null; FLAG_ROUND a65 = null; STATE_OFF a66 = null; STATE_ON a67 = null; STATE_DOZE a68 = null; projection a69 = null; display a70 = null; virtual a71 = null; android a72 = null; androidx a73 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaProjectionManager a0 = null; MediaProjection a1 = null; MediaProjectionConfig a2 = null; VirtualDisplay a3 = null; DisplayManager a4 = null; Display a5 = null; DisplayListener a6 = null; createScreenCaptureIntent a7 = null; getMediaProjection a8 = null; createVirtualDisplay a9 = null; registerCallback a10 = null; unregisterCallback a11 = null; onStop a12 = null; onCapturedContentResize a13 = null; onCapturedContentVisibilityChanged a14 = null; createConfigForDefaultDisplay a15 = null; createConfigForUserChoice a16 = null; getDisplay a17 = null; getDisplays a18 = null; registerDisplayListener a19 = null; unregisterDisplayListener a20 = null; onDisplayAdded a21 = null; onDisplayRemoved a22 = null; onDisplayChanged a23 = null; getDisplayId a24 = null; getFlags a25 = null; getState a26 = null; getRotation a27 = null; getRealSize a28 = null; getRealMetrics a29 = null; getCurrentSizeRange a30 = null; getRectSize a31 = null; isValid a32 = null; getRefreshRate a33 = null; getSupportedRefreshRates a34 = null; getMode a35 = null; getSupportedModes a36 = null; getHdrCapabilities a37 = null; isHdr a38 = null; isWideColorGamut a39 = null; getCutout a40 = null; getSurface a41 = null; setSurface a42 = null; onPaused a43 = null; onResumed a44 = null; onStopped a45 = null; stop a46 = null; resize a47 = null; release a48 = null; getName a49 = null; getSize a50 = null; getMetrics a51 = null; MEDIA_PROJECTION_SERVICE a52 = null; DISPLAY_SERVICE a53 = null; DISPLAY_CATEGORY_PRESENTATION a54 = null; VIRTUAL_DISPLAY_FLAG_PUBLIC a55 = null; VIRTUAL_DISPLAY_FLAG_PRESENTATION a56 = null; VIRTUAL_DISPLAY_FLAG_SECURE a57 = null; VIRTUAL_DISPLAY_FLAG_OWN_CONTENT_ONLY a58 = null; VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR a59 = null; DEFAULT_DISPLAY a60 = null; INVALID_DISPLAY a61 = null; FLAG_SECURE a62 = null; FLAG_PRIVATE a63 = null; FLAG_PRESENTATION a64 = null; FLAG_ROUND a65 = null; STATE_OFF a66 = null; STATE_ON a67 = null; STATE_DOZE a68 = null; projection a69 = null; display a70 = null; virtual a71 = null; android a72 = null; androidx a73 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("MediaProjectionManager", "null", "VirtualDisplay", "null", "HdrCapabilities", "null", "DisplayCutout", "null", "DeviceProductInfo", "null", "getDeviceProductInfo", "null", "getUniqueId", "null", "getAppVsyncOffsetNanos", "null", "getPresentationDeadlineNanos", "null", "getSupportedColorSpaces", "null", "getPreferredWideColorGamutColorSpace", "null", "getWideColorGamut", "null", "getHdrSdrRatio", "null", "getPhysicalWidth", "null", "getPhysicalHeight", "null", "getAlternativeRefreshRates", "null", "getModeId", "null", "getSupportedHdrTypes", "null", "getDesiredMinLuminance", "null", "getDesiredMaxLuminance", "null", "getDesiredMaxAverageLuminance", "null", "HDR_TYPE_DOLBY_VISION", "null", "HDR_TYPE_HDR10", "null", "HDR_TYPE_HLG", "null", "HDR_TYPE_HDR10_PLUS", "null", "getSafeInsetLeft", "null", "getSafeInsetRight", "null", "getSafeInsetTop", "null", "getSafeInsetBottom", "null", "getBoundingRects", "null", "getWaterfallInsets", "null", "VIRTUAL_DISPLAY_FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD", "null", "VIRTUAL_DISPLAY_FLAG_DESTROY_CONTENT_ON_REMOVAL", "null", "VIRTUAL_DISPLAY_FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS", "null", "VIRTUAL_DISPLAY_FLAG_TRUSTED", "null", "VIRTUAL_DISPLAY_FLAG_OWN_DISPLAY_GROUP", "null", "VIRTUAL_DISPLAY_FLAG_ALWAYS_UNLOCKED", "null", "VIRTUAL_DISPLAY_FLAG_TOUCH_FEEDBACK_DISABLED", "null", "FLAG_SUPPORTS_PROTECTED_BUFFERS", "null", "FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD", "null", "FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS", "null", "FLAG_TRUSTED", "null", "FLAG_OWN_DISPLAY_GROUP", "null", "FLAG_ALWAYS_UNLOCKED", "null", "FLAG_TOUCH_FEEDBACK_DISABLED", "null", "STATE_UNKNOWN", "null", "STATE_DOZE_SUSPEND", "null", "STATE_VR", "null", "STATE_ON_SUSPEND", "null", "DISPLAY_CATEGORY_ALL_INCLUDING_DISABLED", "null", "FOREGROUND_SERVICE_MEDIA_PROJECTION", "null", "CAPTURE_VIDEO_OUTPUT", "null", "CAPTURE_SECURE_VIDEO_OUTPUT", "null", "VirtualDisplayConfig", "null", "null", "null", "null", "null", "getDisplayInfo", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("MediaProjectionManager a0 = null; VirtualDisplay a1 = null; HdrCapabilities a2 = null; DisplayCutout a3 = null; DeviceProductInfo a4 = null; getDeviceProductInfo a5 = null; getUniqueId a6 = null; getAppVsyncOffsetNanos a7 = null; getPresentationDeadlineNanos a8 = null; getSupportedColorSpaces a9 = null; getPreferredWideColorGamutColorSpace a10 = null; getWideColorGamut a11 = null; getHdrSdrRatio a12 = null; getPhysicalWidth a13 = null; getPhysicalHeight a14 = null; getAlternativeRefreshRates a15 = null; getModeId a16 = null; getSupportedHdrTypes a17 = null; getDesiredMinLuminance a18 = null; getDesiredMaxLuminance a19 = null; getDesiredMaxAverageLuminance a20 = null; HDR_TYPE_DOLBY_VISION a21 = null; HDR_TYPE_HDR10 a22 = null; HDR_TYPE_HLG a23 = null; HDR_TYPE_HDR10_PLUS a24 = null; getSafeInsetLeft a25 = null; getSafeInsetRight a26 = null; getSafeInsetTop a27 = null; getSafeInsetBottom a28 = null; getBoundingRects a29 = null; getWaterfallInsets a30 = null; VIRTUAL_DISPLAY_FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD a31 = null; VIRTUAL_DISPLAY_FLAG_DESTROY_CONTENT_ON_REMOVAL a32 = null; VIRTUAL_DISPLAY_FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS a33 = null; VIRTUAL_DISPLAY_FLAG_TRUSTED a34 = null; VIRTUAL_DISPLAY_FLAG_OWN_DISPLAY_GROUP a35 = null; VIRTUAL_DISPLAY_FLAG_ALWAYS_UNLOCKED a36 = null; VIRTUAL_DISPLAY_FLAG_TOUCH_FEEDBACK_DISABLED a37 = null; FLAG_SUPPORTS_PROTECTED_BUFFERS a38 = null; FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD a39 = null; FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS a40 = null; FLAG_TRUSTED a41 = null; FLAG_OWN_DISPLAY_GROUP a42 = null; FLAG_ALWAYS_UNLOCKED a43 = null; FLAG_TOUCH_FEEDBACK_DISABLED a44 = null; STATE_UNKNOWN a45 = null; STATE_DOZE_SUSPEND a46 = null; STATE_VR a47 = null; STATE_ON_SUSPEND a48 = null; DISPLAY_CATEGORY_ALL_INCLUDING_DISABLED a49 = null; FOREGROUND_SERVICE_MEDIA_PROJECTION a50 = null; CAPTURE_VIDEO_OUTPUT a51 = null; CAPTURE_SECURE_VIDEO_OUTPUT a52 = null; VirtualDisplayConfig a53 = null; BrightnessConfiguration a54 = null; DisplayViewport a55 = null; getProjectionState a56 = null; setResizeMode a57 = null; getDisplayInfo a58 = null; projection a59 = null; display a60 = null; virtual a61 = null; android a62 = null; androidx a63 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaProjectionManager a0 = null; VirtualDisplay a1 = null; HdrCapabilities a2 = null; DisplayCutout a3 = null; DeviceProductInfo a4 = null; getDeviceProductInfo a5 = null; getUniqueId a6 = null; getAppVsyncOffsetNanos a7 = null; getPresentationDeadlineNanos a8 = null; getSupportedColorSpaces a9 = null; getPreferredWideColorGamutColorSpace a10 = null; getWideColorGamut a11 = null; getHdrSdrRatio a12 = null; getPhysicalWidth a13 = null; getPhysicalHeight a14 = null; getAlternativeRefreshRates a15 = null; getModeId a16 = null; getSupportedHdrTypes a17 = null; getDesiredMinLuminance a18 = null; getDesiredMaxLuminance a19 = null; getDesiredMaxAverageLuminance a20 = null; HDR_TYPE_DOLBY_VISION a21 = null; HDR_TYPE_HDR10 a22 = null; HDR_TYPE_HLG a23 = null; HDR_TYPE_HDR10_PLUS a24 = null; getSafeInsetLeft a25 = null; getSafeInsetRight a26 = null; getSafeInsetTop a27 = null; getSafeInsetBottom a28 = null; getBoundingRects a29 = null; getWaterfallInsets a30 = null; VIRTUAL_DISPLAY_FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD a31 = null; VIRTUAL_DISPLAY_FLAG_DESTROY_CONTENT_ON_REMOVAL a32 = null; VIRTUAL_DISPLAY_FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS a33 = null; VIRTUAL_DISPLAY_FLAG_TRUSTED a34 = null; VIRTUAL_DISPLAY_FLAG_OWN_DISPLAY_GROUP a35 = null; VIRTUAL_DISPLAY_FLAG_ALWAYS_UNLOCKED a36 = null; VIRTUAL_DISPLAY_FLAG_TOUCH_FEEDBACK_DISABLED a37 = null; FLAG_SUPPORTS_PROTECTED_BUFFERS a38 = null; FLAG_CAN_SHOW_WITH_INSECURE_KEYGUARD a39 = null; FLAG_SHOULD_SHOW_SYSTEM_DECORATIONS a40 = null; FLAG_TRUSTED a41 = null; FLAG_OWN_DISPLAY_GROUP a42 = null; FLAG_ALWAYS_UNLOCKED a43 = null; FLAG_TOUCH_FEEDBACK_DISABLED a44 = null; STATE_UNKNOWN a45 = null; STATE_DOZE_SUSPEND a46 = null; STATE_VR a47 = null; STATE_ON_SUSPEND a48 = null; DISPLAY_CATEGORY_ALL_INCLUDING_DISABLED a49 = null; FOREGROUND_SERVICE_MEDIA_PROJECTION a50 = null; CAPTURE_VIDEO_OUTPUT a51 = null; CAPTURE_SECURE_VIDEO_OUTPUT a52 = null; VirtualDisplayConfig a53 = null; BrightnessConfiguration a54 = null; DisplayViewport a55 = null; getProjectionState a56 = null; setResizeMode a57 = null; getDisplayInfo a58 = null; projection a59 = null; display a60 = null; virtual a61 = null; android a62 = null; androidx a63 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "RPScreenRecorder", "nil", "RPPreviewViewController", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SCStream *a0 = nil; RPScreenRecorder *a1 = nil; RPPreviewViewController *a2 = nil; MediaProjection *a3 = nil; VirtualDisplay *a4 = nil; projection *a5 = nil; display *a6 = nil; foundation *a7 = nil; uikit *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SCStream *a0 = nil; RPScreenRecorder *a1 = nil; RPPreviewViewController *a2 = nil; MediaProjection *a3 = nil; VirtualDisplay *a4 = nil; projection *a5 = nil; display *a6 = nil; foundation *a7 = nil; uikit *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "RPScreenRecorder", "nil", "RPPreviewViewController", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SCStream *a0 = nil; RPScreenRecorder *a1 = nil; RPPreviewViewController *a2 = nil; MediaProjection *a3 = nil; VirtualDisplay *a4 = nil; projection *a5 = nil; display *a6 = nil; foundation *a7 = nil; uikit *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SCStream *a0 = nil; RPScreenRecorder *a1 = nil; RPPreviewViewController *a2 = nil; MediaProjection *a3 = nil; VirtualDisplay *a4 = nil; projection *a5 = nil; display *a6 = nil; foundation *a7 = nil; uikit *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun projection383DartCsHtmlPythonConfirm() {
        // v0.1.383 projection audit: Dart MediaProjection stays plain, C# MediaProjection stays plain; HTML data-projection and projection dye as before, Python MediaProjection stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "getDisplayMedia", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: MediaProjection = x; var a1: VirtualDisplay = x; var a2: DisplayManager = x; var a3: getDisplayMedia = x; var a4: ScreenCapturer = x; var a5: projection = x; var a6: display = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MediaProjection = x; var a1: VirtualDisplay = x; var a2: DisplayManager = x; var a3: getDisplayMedia = x; var a4: ScreenCapturer = x; var a5: projection = x; var a6: display = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "getDisplayMedia", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: MediaProjection = x; var a1: VirtualDisplay = x; var a2: DisplayManager = x; var a3: getDisplayMedia = x; var a4: ScreenCapturer = x; var a5: projection = x; var a6: display = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MediaProjection = x; var a1: VirtualDisplay = x; var a2: DisplayManager = x; var a3: getDisplayMedia = x; var a4: ScreenCapturer = x; var a5: projection = x; var a6: display = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("MediaProjection a0 = null; VirtualDisplay a1 = null; DisplayManager a2 = null; GraphicsCaptureItem a3 = null; GraphicsCaptureSession a4 = null; Direct3D11CaptureFramePool a5 = null; projection a6 = null; display a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaProjection a0 = null; VirtualDisplay a1 = null; DisplayManager a2 = null; GraphicsCaptureItem a3 = null; GraphicsCaptureSession a4 = null; Direct3D11CaptureFramePool a5 = null; projection a6 = null; display a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("MediaProjection a0 = null; VirtualDisplay a1 = null; DisplayManager a2 = null; GraphicsCaptureItem a3 = null; GraphicsCaptureSession a4 = null; Direct3D11CaptureFramePool a5 = null; projection a6 = null; display a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaProjection a0 = null; VirtualDisplay a1 = null; DisplayManager a2 = null; GraphicsCaptureItem a3 = null; GraphicsCaptureSession a4 = null; Direct3D11CaptureFramePool a5 = null; projection a6 = null; display a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-projection", "projection", "</div", "<script", "</script"),
            keywords("<div data-projection=\"app\" projection=\"x\"></div><script>const a = projection;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-projection=\"app\" projection=\"x\"></div><script>const a = projection;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-projection", "projection", "</div", "<script", "</script"),
            keywords("<div data-projection=\"app\" projection=\"x\"></div><script>const a = projection;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-projection=\"app\" projection=\"x\"></div><script>const a = projection;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = MediaProjection\nb = VirtualDisplay\nc = DisplayManager\nd = projection\ne = display\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MediaProjection\nb = VirtualDisplay\nc = DisplayManager\nd = projection\ne = display\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = MediaProjection\nb = VirtualDisplay\nc = DisplayManager\nd = projection\ne = display\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MediaProjection\nb = VirtualDisplay\nc = DisplayManager\nd = projection\ne = display\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: MediaProjection = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: MediaProjection = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 383\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 383\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 383\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 383\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = MediaProjection\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MediaProjection\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 383; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 383; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 383\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 383\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 383\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 383\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 383; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 383; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 383; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 383; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: MediaProjection = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: MediaProjection = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 383\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 383\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 383\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 383\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = MediaProjection\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MediaProjection\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 383; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 383; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 383\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 383\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 383\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 383\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 383; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 383; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 383; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 383; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("MediaProjection true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaProjection true", SyntaxLanguage.PLAIN)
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
            keywords("MediaProjection true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaProjection true", SyntaxLanguage.PLAIN)
        )
    }
}
