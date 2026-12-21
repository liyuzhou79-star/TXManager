package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguagePipTest: picture-in-picture audit tests
 * in v0.1.416 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguagePipTest {

    @Test
    fun pip416KotlinJavaScala() {
        // v0.1.416 picture-in-picture audit: Kotlin PictureInPictureParamsCompat and FEATURE_PICTURE_IN_PICTURE, Java onPictureInPictureUiStateChanged, Scala PictureInPictureParamsCompat, PictureInPictureParams dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "PictureInPictureParams", "val", "enterPictureInPictureMode", "val", "isInPictureInPictureMode", "val", "setPictureInPictureParams", "val", "onPictureInPictureModeChanged", "val", "RemoteAction", "val", "WindowManager", "val", "ActivityOptions", "val", "setLaunchWindowingMode", "val", "WINDOWING_MODE_FREEFORM", "val", "isInMultiWindowMode", "val", "onMultiWindowModeChanged", "val", "supportsPictureInPicture", "val", "PictureInPictureParamsCompat", "val", "PictureInPictureDelegate", "val", "BasicPictureInPicture", "val", "VideoPlaybackPictureInPicture", "val", "PictureInPictureProvider", "val", "PictureInPictureModeChangedInfo", "val", "OnPictureInPictureModeChangedProvider", "val", "OnPictureInPictureUiStateChangedProvider", "val", "OnPictureInPictureEventListener", "val", "OnMultiWindowModeChangedProvider", "val", "addOnPictureInPictureModeChangedListener", "val", "removeOnPictureInPictureModeChangedListener", "val", "addOnPictureInPictureUiStateChangedListener", "val", "removeOnPictureInPictureUiStateChangedListener", "val", "addOnMultiWindowModeChangedListener", "val", "removeOnMultiWindowModeChangedListener", "val", "addOnPictureInPictureEventListener", "val", "removeOnPictureInPictureEventListener", "val", "onPictureInPictureEvent", "val", "onPictureInPictureUiStateChanged", "val", "isStashed", "val", "setActions", "val", "getActions", "val", "getAspectRatio", "val", "getCloseAction", "val", "getExpandedAspectRatio", "val", "isAutoEnterEnabled", "val", "isSeamlessResizeEnabled", "val", "getSourceRectHint", "val", "config_isDesktopModeSupported", "val", "setShouldShowIcon", "val", "shouldShowIcon", "val", "getActionIntent", "val", "getContentDescription", "val", "FEATURE_PICTURE_IN_PICTURE", "val", "FEATURE_FREEFORM_WINDOW_MANAGEMENT", "val", "FEATURE_ACTIVITIES_ON_SECONDARY_DISPLAYS", "val", "resizeableActivity", "val", "maxAspectRatio", "val", "minAspectRatio", "val", "resizeMode", "val", "RESIZE_MODE_RESIZEABLE", "val", "RESIZE_MODE_UNRESIZEABLE", "val", "RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION", "val", "FLAG_ACTIVITY_LAUNCH_ADJACENT", "val", "getLaunchWindowingMode", "val", "setLaunchDisplayId", "val", "getLaunchDisplayId", "val", "getMaxNumPictureInPictureActions", "val", "launchDisplayId", "val", "windowConfiguration", "val", "getWindowingMode", "val", "setWindowingMode", "val", "windowingMode", "val", "getDisplayWindowingMode", "val", "setDisplayWindowingMode", "val", "displayWindowingMode", "val", "WINDOWING_MODE_SPLIT_SCREEN_PRIMARY", "val", "WINDOWING_MODE_SPLIT_SCREEN_SECONDARY", "val", "WINDOWING_MODE_FULLSCREEN_OR_SPLIT_SCREEN_SECONDARY", "val", "ACTIVITY_TYPE_UNDEFINED", "val", "ACTIVITY_TYPE_ASSISTANT", "val", "ACTIVITY_TYPE_DREAM", "val", "getAppBounds", "val", "setAppBounds", "val", "getMaxBounds", "val", "setMaxBounds", "val", "pictureInPictureParamsBuilder", "val", "aspectRatio", "val", "sourceRectHint", "val", "closeAction", "val", "expandedAspectRatio", "val", "subTitle", "val", "setOverlayActions", "val", "PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: PictureInPictureParams = x; val a1: enterPictureInPictureMode = x; val a2: isInPictureInPictureMode = x; val a3: setPictureInPictureParams = x; val a4: onPictureInPictureModeChanged = x; val a5: RemoteAction = x; val a6: WindowManager = x; val a7: ActivityOptions = x; val a8: setLaunchWindowingMode = x; val a9: WINDOWING_MODE_FREEFORM = x; val a10: isInMultiWindowMode = x; val a11: onMultiWindowModeChanged = x; val a12: supportsPictureInPicture = x; val a13: PictureInPictureParamsCompat = x; val a14: PictureInPictureDelegate = x; val a15: BasicPictureInPicture = x; val a16: VideoPlaybackPictureInPicture = x; val a17: PictureInPictureProvider = x; val a18: PictureInPictureModeChangedInfo = x; val a19: OnPictureInPictureModeChangedProvider = x; val a20: OnPictureInPictureUiStateChangedProvider = x; val a21: OnPictureInPictureEventListener = x; val a22: OnMultiWindowModeChangedProvider = x; val a23: addOnPictureInPictureModeChangedListener = x; val a24: removeOnPictureInPictureModeChangedListener = x; val a25: addOnPictureInPictureUiStateChangedListener = x; val a26: removeOnPictureInPictureUiStateChangedListener = x; val a27: addOnMultiWindowModeChangedListener = x; val a28: removeOnMultiWindowModeChangedListener = x; val a29: addOnPictureInPictureEventListener = x; val a30: removeOnPictureInPictureEventListener = x; val a31: onPictureInPictureEvent = x; val a32: onPictureInPictureUiStateChanged = x; val a33: isStashed = x; val a34: setActions = x; val a35: getActions = x; val a36: getAspectRatio = x; val a37: getCloseAction = x; val a38: getExpandedAspectRatio = x; val a39: isAutoEnterEnabled = x; val a40: isSeamlessResizeEnabled = x; val a41: getSourceRectHint = x; val a42: config_isDesktopModeSupported = x; val a43: setShouldShowIcon = x; val a44: shouldShowIcon = x; val a45: getActionIntent = x; val a46: getContentDescription = x; val a47: FEATURE_PICTURE_IN_PICTURE = x; val a48: FEATURE_FREEFORM_WINDOW_MANAGEMENT = x; val a49: FEATURE_ACTIVITIES_ON_SECONDARY_DISPLAYS = x; val a50: resizeableActivity = x; val a51: maxAspectRatio = x; val a52: minAspectRatio = x; val a53: resizeMode = x; val a54: RESIZE_MODE_RESIZEABLE = x; val a55: RESIZE_MODE_UNRESIZEABLE = x; val a56: RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION = x; val a57: FLAG_ACTIVITY_LAUNCH_ADJACENT = x; val a58: getLaunchWindowingMode = x; val a59: setLaunchDisplayId = x; val a60: getLaunchDisplayId = x; val a61: getMaxNumPictureInPictureActions = x; val a62: launchDisplayId = x; val a63: windowConfiguration = x; val a64: getWindowingMode = x; val a65: setWindowingMode = x; val a66: windowingMode = x; val a67: getDisplayWindowingMode = x; val a68: setDisplayWindowingMode = x; val a69: displayWindowingMode = x; val a70: WINDOWING_MODE_SPLIT_SCREEN_PRIMARY = x; val a71: WINDOWING_MODE_SPLIT_SCREEN_SECONDARY = x; val a72: WINDOWING_MODE_FULLSCREEN_OR_SPLIT_SCREEN_SECONDARY = x; val a73: ACTIVITY_TYPE_UNDEFINED = x; val a74: ACTIVITY_TYPE_ASSISTANT = x; val a75: ACTIVITY_TYPE_DREAM = x; val a76: getAppBounds = x; val a77: setAppBounds = x; val a78: getMaxBounds = x; val a79: setMaxBounds = x; val a80: pictureInPictureParamsBuilder = x; val a81: aspectRatio = x; val a82: sourceRectHint = x; val a83: closeAction = x; val a84: expandedAspectRatio = x; val a85: subTitle = x; val a86: setOverlayActions = x; val a87: PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED = x; val a88: picture = x; val a89: window = x; val a90: mode = x; val a91: desktop = x; val a92: freeform = x; val a93: pip = x; val a94: multiWindow = x; val a95: android = x; val a96: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: PictureInPictureParams = x; val a1: enterPictureInPictureMode = x; val a2: isInPictureInPictureMode = x; val a3: setPictureInPictureParams = x; val a4: onPictureInPictureModeChanged = x; val a5: RemoteAction = x; val a6: WindowManager = x; val a7: ActivityOptions = x; val a8: setLaunchWindowingMode = x; val a9: WINDOWING_MODE_FREEFORM = x; val a10: isInMultiWindowMode = x; val a11: onMultiWindowModeChanged = x; val a12: supportsPictureInPicture = x; val a13: PictureInPictureParamsCompat = x; val a14: PictureInPictureDelegate = x; val a15: BasicPictureInPicture = x; val a16: VideoPlaybackPictureInPicture = x; val a17: PictureInPictureProvider = x; val a18: PictureInPictureModeChangedInfo = x; val a19: OnPictureInPictureModeChangedProvider = x; val a20: OnPictureInPictureUiStateChangedProvider = x; val a21: OnPictureInPictureEventListener = x; val a22: OnMultiWindowModeChangedProvider = x; val a23: addOnPictureInPictureModeChangedListener = x; val a24: removeOnPictureInPictureModeChangedListener = x; val a25: addOnPictureInPictureUiStateChangedListener = x; val a26: removeOnPictureInPictureUiStateChangedListener = x; val a27: addOnMultiWindowModeChangedListener = x; val a28: removeOnMultiWindowModeChangedListener = x; val a29: addOnPictureInPictureEventListener = x; val a30: removeOnPictureInPictureEventListener = x; val a31: onPictureInPictureEvent = x; val a32: onPictureInPictureUiStateChanged = x; val a33: isStashed = x; val a34: setActions = x; val a35: getActions = x; val a36: getAspectRatio = x; val a37: getCloseAction = x; val a38: getExpandedAspectRatio = x; val a39: isAutoEnterEnabled = x; val a40: isSeamlessResizeEnabled = x; val a41: getSourceRectHint = x; val a42: config_isDesktopModeSupported = x; val a43: setShouldShowIcon = x; val a44: shouldShowIcon = x; val a45: getActionIntent = x; val a46: getContentDescription = x; val a47: FEATURE_PICTURE_IN_PICTURE = x; val a48: FEATURE_FREEFORM_WINDOW_MANAGEMENT = x; val a49: FEATURE_ACTIVITIES_ON_SECONDARY_DISPLAYS = x; val a50: resizeableActivity = x; val a51: maxAspectRatio = x; val a52: minAspectRatio = x; val a53: resizeMode = x; val a54: RESIZE_MODE_RESIZEABLE = x; val a55: RESIZE_MODE_UNRESIZEABLE = x; val a56: RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION = x; val a57: FLAG_ACTIVITY_LAUNCH_ADJACENT = x; val a58: getLaunchWindowingMode = x; val a59: setLaunchDisplayId = x; val a60: getLaunchDisplayId = x; val a61: getMaxNumPictureInPictureActions = x; val a62: launchDisplayId = x; val a63: windowConfiguration = x; val a64: getWindowingMode = x; val a65: setWindowingMode = x; val a66: windowingMode = x; val a67: getDisplayWindowingMode = x; val a68: setDisplayWindowingMode = x; val a69: displayWindowingMode = x; val a70: WINDOWING_MODE_SPLIT_SCREEN_PRIMARY = x; val a71: WINDOWING_MODE_SPLIT_SCREEN_SECONDARY = x; val a72: WINDOWING_MODE_FULLSCREEN_OR_SPLIT_SCREEN_SECONDARY = x; val a73: ACTIVITY_TYPE_UNDEFINED = x; val a74: ACTIVITY_TYPE_ASSISTANT = x; val a75: ACTIVITY_TYPE_DREAM = x; val a76: getAppBounds = x; val a77: setAppBounds = x; val a78: getMaxBounds = x; val a79: setMaxBounds = x; val a80: pictureInPictureParamsBuilder = x; val a81: aspectRatio = x; val a82: sourceRectHint = x; val a83: closeAction = x; val a84: expandedAspectRatio = x; val a85: subTitle = x; val a86: setOverlayActions = x; val a87: PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED = x; val a88: picture = x; val a89: window = x; val a90: mode = x; val a91: desktop = x; val a92: freeform = x; val a93: pip = x; val a94: multiWindow = x; val a95: android = x; val a96: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: FEATURE_MULTI_WINDOW = x; val a1: FEATURE_DESKTOP_WINDOWING = x; val a2: WINDOWING_MODE_DESKTOP = x; val a3: DesktopMode = x; val a4: desktopMode = x; val a5: isDesktopMode = x; val a6: isDesktopModeEnabled = x; val a7: DesktopModeManager = x; val a8: SemDesktopModeManager = x; val a9: isFreeform = x; val a10: freeformWindow = x; val a11: multiWindowMode = x; val a12: pictureInPicture = x; val a13: PictureInPicture = x; val a14: PiPMode = x; val a15: pipMode = x; val a16: enterPipMode = x; val a17: config_supportsMultiWindow = x; val a18: config_freeformWindowManagement = x; val a19: getMaxNumPictureInPictureOverlayActions = x; val a20: picture = x; val a21: window = x; val a22: mode = x; val a23: desktop = x; val a24: android = x; val a25: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: FEATURE_MULTI_WINDOW = x; val a1: FEATURE_DESKTOP_WINDOWING = x; val a2: WINDOWING_MODE_DESKTOP = x; val a3: DesktopMode = x; val a4: desktopMode = x; val a5: isDesktopMode = x; val a6: isDesktopModeEnabled = x; val a7: DesktopModeManager = x; val a8: SemDesktopModeManager = x; val a9: isFreeform = x; val a10: freeformWindow = x; val a11: multiWindowMode = x; val a12: pictureInPicture = x; val a13: PictureInPicture = x; val a14: PiPMode = x; val a15: pipMode = x; val a16: enterPipMode = x; val a17: config_supportsMultiWindow = x; val a18: config_freeformWindowManagement = x; val a19: getMaxNumPictureInPictureOverlayActions = x; val a20: picture = x; val a21: window = x; val a22: mode = x; val a23: desktop = x; val a24: android = x; val a25: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("PictureInPictureParams", "null", "enterPictureInPictureMode", "null", "isInPictureInPictureMode", "null", "setPictureInPictureParams", "null", "onPictureInPictureModeChanged", "null", "RemoteAction", "null", "WindowManager", "null", "ActivityOptions", "null", "setLaunchWindowingMode", "null", "WINDOWING_MODE_FREEFORM", "null", "isInMultiWindowMode", "null", "onMultiWindowModeChanged", "null", "supportsPictureInPicture", "null", "PictureInPictureParamsCompat", "null", "PictureInPictureDelegate", "null", "BasicPictureInPicture", "null", "VideoPlaybackPictureInPicture", "null", "PictureInPictureProvider", "null", "PictureInPictureModeChangedInfo", "null", "OnPictureInPictureModeChangedProvider", "null", "OnPictureInPictureUiStateChangedProvider", "null", "OnPictureInPictureEventListener", "null", "OnMultiWindowModeChangedProvider", "null", "addOnPictureInPictureModeChangedListener", "null", "removeOnPictureInPictureModeChangedListener", "null", "addOnPictureInPictureUiStateChangedListener", "null", "removeOnPictureInPictureUiStateChangedListener", "null", "addOnMultiWindowModeChangedListener", "null", "removeOnMultiWindowModeChangedListener", "null", "addOnPictureInPictureEventListener", "null", "removeOnPictureInPictureEventListener", "null", "onPictureInPictureEvent", "null", "onPictureInPictureUiStateChanged", "null", "isStashed", "null", "setActions", "null", "getActions", "null", "getAspectRatio", "null", "getCloseAction", "null", "getExpandedAspectRatio", "null", "isAutoEnterEnabled", "null", "isSeamlessResizeEnabled", "null", "getSourceRectHint", "null", "config_isDesktopModeSupported", "null", "setShouldShowIcon", "null", "shouldShowIcon", "null", "getActionIntent", "null", "getContentDescription", "null", "FEATURE_PICTURE_IN_PICTURE", "null", "FEATURE_FREEFORM_WINDOW_MANAGEMENT", "null", "FEATURE_ACTIVITIES_ON_SECONDARY_DISPLAYS", "null", "resizeableActivity", "null", "maxAspectRatio", "null", "minAspectRatio", "null", "resizeMode", "null", "RESIZE_MODE_RESIZEABLE", "null", "RESIZE_MODE_UNRESIZEABLE", "null", "RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION", "null", "FLAG_ACTIVITY_LAUNCH_ADJACENT", "null", "getLaunchWindowingMode", "null", "setLaunchDisplayId", "null", "getLaunchDisplayId", "null", "getMaxNumPictureInPictureActions", "null", "launchDisplayId", "null", "windowConfiguration", "null", "getWindowingMode", "null", "setWindowingMode", "null", "windowingMode", "null", "getDisplayWindowingMode", "null", "setDisplayWindowingMode", "null", "displayWindowingMode", "null", "WINDOWING_MODE_SPLIT_SCREEN_PRIMARY", "null", "WINDOWING_MODE_SPLIT_SCREEN_SECONDARY", "null", "WINDOWING_MODE_FULLSCREEN_OR_SPLIT_SCREEN_SECONDARY", "null", "ACTIVITY_TYPE_UNDEFINED", "null", "ACTIVITY_TYPE_ASSISTANT", "null", "ACTIVITY_TYPE_DREAM", "null", "getAppBounds", "null", "setAppBounds", "null", "getMaxBounds", "null", "setMaxBounds", "null", "pictureInPictureParamsBuilder", "null", "aspectRatio", "null", "sourceRectHint", "null", "closeAction", "null", "expandedAspectRatio", "null", "subTitle", "null", "setOverlayActions", "null", "PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("PictureInPictureParams a0 = null; enterPictureInPictureMode a1 = null; isInPictureInPictureMode a2 = null; setPictureInPictureParams a3 = null; onPictureInPictureModeChanged a4 = null; RemoteAction a5 = null; WindowManager a6 = null; ActivityOptions a7 = null; setLaunchWindowingMode a8 = null; WINDOWING_MODE_FREEFORM a9 = null; isInMultiWindowMode a10 = null; onMultiWindowModeChanged a11 = null; supportsPictureInPicture a12 = null; PictureInPictureParamsCompat a13 = null; PictureInPictureDelegate a14 = null; BasicPictureInPicture a15 = null; VideoPlaybackPictureInPicture a16 = null; PictureInPictureProvider a17 = null; PictureInPictureModeChangedInfo a18 = null; OnPictureInPictureModeChangedProvider a19 = null; OnPictureInPictureUiStateChangedProvider a20 = null; OnPictureInPictureEventListener a21 = null; OnMultiWindowModeChangedProvider a22 = null; addOnPictureInPictureModeChangedListener a23 = null; removeOnPictureInPictureModeChangedListener a24 = null; addOnPictureInPictureUiStateChangedListener a25 = null; removeOnPictureInPictureUiStateChangedListener a26 = null; addOnMultiWindowModeChangedListener a27 = null; removeOnMultiWindowModeChangedListener a28 = null; addOnPictureInPictureEventListener a29 = null; removeOnPictureInPictureEventListener a30 = null; onPictureInPictureEvent a31 = null; onPictureInPictureUiStateChanged a32 = null; isStashed a33 = null; setActions a34 = null; getActions a35 = null; getAspectRatio a36 = null; getCloseAction a37 = null; getExpandedAspectRatio a38 = null; isAutoEnterEnabled a39 = null; isSeamlessResizeEnabled a40 = null; getSourceRectHint a41 = null; config_isDesktopModeSupported a42 = null; setShouldShowIcon a43 = null; shouldShowIcon a44 = null; getActionIntent a45 = null; getContentDescription a46 = null; FEATURE_PICTURE_IN_PICTURE a47 = null; FEATURE_FREEFORM_WINDOW_MANAGEMENT a48 = null; FEATURE_ACTIVITIES_ON_SECONDARY_DISPLAYS a49 = null; resizeableActivity a50 = null; maxAspectRatio a51 = null; minAspectRatio a52 = null; resizeMode a53 = null; RESIZE_MODE_RESIZEABLE a54 = null; RESIZE_MODE_UNRESIZEABLE a55 = null; RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION a56 = null; FLAG_ACTIVITY_LAUNCH_ADJACENT a57 = null; getLaunchWindowingMode a58 = null; setLaunchDisplayId a59 = null; getLaunchDisplayId a60 = null; getMaxNumPictureInPictureActions a61 = null; launchDisplayId a62 = null; windowConfiguration a63 = null; getWindowingMode a64 = null; setWindowingMode a65 = null; windowingMode a66 = null; getDisplayWindowingMode a67 = null; setDisplayWindowingMode a68 = null; displayWindowingMode a69 = null; WINDOWING_MODE_SPLIT_SCREEN_PRIMARY a70 = null; WINDOWING_MODE_SPLIT_SCREEN_SECONDARY a71 = null; WINDOWING_MODE_FULLSCREEN_OR_SPLIT_SCREEN_SECONDARY a72 = null; ACTIVITY_TYPE_UNDEFINED a73 = null; ACTIVITY_TYPE_ASSISTANT a74 = null; ACTIVITY_TYPE_DREAM a75 = null; getAppBounds a76 = null; setAppBounds a77 = null; getMaxBounds a78 = null; setMaxBounds a79 = null; pictureInPictureParamsBuilder a80 = null; aspectRatio a81 = null; sourceRectHint a82 = null; closeAction a83 = null; expandedAspectRatio a84 = null; subTitle a85 = null; setOverlayActions a86 = null; PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED a87 = null; picture a88 = null; window a89 = null; mode a90 = null; desktop a91 = null; freeform a92 = null; pip a93 = null; multiWindow a94 = null; android a95 = null; androidx a96 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("PictureInPictureParams a0 = null; enterPictureInPictureMode a1 = null; isInPictureInPictureMode a2 = null; setPictureInPictureParams a3 = null; onPictureInPictureModeChanged a4 = null; RemoteAction a5 = null; WindowManager a6 = null; ActivityOptions a7 = null; setLaunchWindowingMode a8 = null; WINDOWING_MODE_FREEFORM a9 = null; isInMultiWindowMode a10 = null; onMultiWindowModeChanged a11 = null; supportsPictureInPicture a12 = null; PictureInPictureParamsCompat a13 = null; PictureInPictureDelegate a14 = null; BasicPictureInPicture a15 = null; VideoPlaybackPictureInPicture a16 = null; PictureInPictureProvider a17 = null; PictureInPictureModeChangedInfo a18 = null; OnPictureInPictureModeChangedProvider a19 = null; OnPictureInPictureUiStateChangedProvider a20 = null; OnPictureInPictureEventListener a21 = null; OnMultiWindowModeChangedProvider a22 = null; addOnPictureInPictureModeChangedListener a23 = null; removeOnPictureInPictureModeChangedListener a24 = null; addOnPictureInPictureUiStateChangedListener a25 = null; removeOnPictureInPictureUiStateChangedListener a26 = null; addOnMultiWindowModeChangedListener a27 = null; removeOnMultiWindowModeChangedListener a28 = null; addOnPictureInPictureEventListener a29 = null; removeOnPictureInPictureEventListener a30 = null; onPictureInPictureEvent a31 = null; onPictureInPictureUiStateChanged a32 = null; isStashed a33 = null; setActions a34 = null; getActions a35 = null; getAspectRatio a36 = null; getCloseAction a37 = null; getExpandedAspectRatio a38 = null; isAutoEnterEnabled a39 = null; isSeamlessResizeEnabled a40 = null; getSourceRectHint a41 = null; config_isDesktopModeSupported a42 = null; setShouldShowIcon a43 = null; shouldShowIcon a44 = null; getActionIntent a45 = null; getContentDescription a46 = null; FEATURE_PICTURE_IN_PICTURE a47 = null; FEATURE_FREEFORM_WINDOW_MANAGEMENT a48 = null; FEATURE_ACTIVITIES_ON_SECONDARY_DISPLAYS a49 = null; resizeableActivity a50 = null; maxAspectRatio a51 = null; minAspectRatio a52 = null; resizeMode a53 = null; RESIZE_MODE_RESIZEABLE a54 = null; RESIZE_MODE_UNRESIZEABLE a55 = null; RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION a56 = null; FLAG_ACTIVITY_LAUNCH_ADJACENT a57 = null; getLaunchWindowingMode a58 = null; setLaunchDisplayId a59 = null; getLaunchDisplayId a60 = null; getMaxNumPictureInPictureActions a61 = null; launchDisplayId a62 = null; windowConfiguration a63 = null; getWindowingMode a64 = null; setWindowingMode a65 = null; windowingMode a66 = null; getDisplayWindowingMode a67 = null; setDisplayWindowingMode a68 = null; displayWindowingMode a69 = null; WINDOWING_MODE_SPLIT_SCREEN_PRIMARY a70 = null; WINDOWING_MODE_SPLIT_SCREEN_SECONDARY a71 = null; WINDOWING_MODE_FULLSCREEN_OR_SPLIT_SCREEN_SECONDARY a72 = null; ACTIVITY_TYPE_UNDEFINED a73 = null; ACTIVITY_TYPE_ASSISTANT a74 = null; ACTIVITY_TYPE_DREAM a75 = null; getAppBounds a76 = null; setAppBounds a77 = null; getMaxBounds a78 = null; setMaxBounds a79 = null; pictureInPictureParamsBuilder a80 = null; aspectRatio a81 = null; sourceRectHint a82 = null; closeAction a83 = null; expandedAspectRatio a84 = null; subTitle a85 = null; setOverlayActions a86 = null; PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED a87 = null; picture a88 = null; window a89 = null; mode a90 = null; desktop a91 = null; freeform a92 = null; pip a93 = null; multiWindow a94 = null; android a95 = null; androidx a96 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("FEATURE_MULTI_WINDOW a0 = null; FEATURE_DESKTOP_WINDOWING a1 = null; WINDOWING_MODE_DESKTOP a2 = null; DesktopMode a3 = null; desktopMode a4 = null; isDesktopMode a5 = null; isDesktopModeEnabled a6 = null; DesktopModeManager a7 = null; SemDesktopModeManager a8 = null; isFreeform a9 = null; freeformWindow a10 = null; multiWindowMode a11 = null; pictureInPicture a12 = null; PictureInPicture a13 = null; PiPMode a14 = null; pipMode a15 = null; enterPipMode a16 = null; config_supportsMultiWindow a17 = null; config_freeformWindowManagement a18 = null; getMaxNumPictureInPictureOverlayActions a19 = null; picture a20 = null; window a21 = null; mode a22 = null; desktop a23 = null; android a24 = null; androidx a25 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("FEATURE_MULTI_WINDOW a0 = null; FEATURE_DESKTOP_WINDOWING a1 = null; WINDOWING_MODE_DESKTOP a2 = null; DesktopMode a3 = null; desktopMode a4 = null; isDesktopMode a5 = null; isDesktopModeEnabled a6 = null; DesktopModeManager a7 = null; SemDesktopModeManager a8 = null; isFreeform a9 = null; freeformWindow a10 = null; multiWindowMode a11 = null; pictureInPicture a12 = null; PictureInPicture a13 = null; PiPMode a14 = null; pipMode a15 = null; enterPipMode a16 = null; config_supportsMultiWindow a17 = null; config_freeformWindowManagement a18 = null; getMaxNumPictureInPictureOverlayActions a19 = null; picture a20 = null; window a21 = null; mode a22 = null; desktop a23 = null; android a24 = null; androidx a25 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "PictureInPictureParams", "null", "val", "enterPictureInPictureMode", "null", "val", "isInPictureInPictureMode", "null", "val", "setPictureInPictureParams", "null", "val", "onPictureInPictureModeChanged", "null", "val", "RemoteAction", "null", "val", "WindowManager", "null", "val", "ActivityOptions", "null", "val", "setLaunchWindowingMode", "null", "val", "WINDOWING_MODE_FREEFORM", "null", "val", "isInMultiWindowMode", "null", "val", "onMultiWindowModeChanged", "null", "val", "supportsPictureInPicture", "null", "val", "PictureInPictureParamsCompat", "null", "val", "PictureInPictureDelegate", "null", "val", "BasicPictureInPicture", "null", "val", "VideoPlaybackPictureInPicture", "null", "val", "PictureInPictureProvider", "null", "val", "PictureInPictureModeChangedInfo", "null", "val", "OnPictureInPictureModeChangedProvider", "null", "val", "OnPictureInPictureUiStateChangedProvider", "null", "val", "OnPictureInPictureEventListener", "null", "val", "OnMultiWindowModeChangedProvider", "null", "val", "addOnPictureInPictureModeChangedListener", "null", "val", "removeOnPictureInPictureModeChangedListener", "null", "val", "addOnPictureInPictureUiStateChangedListener", "null", "val", "removeOnPictureInPictureUiStateChangedListener", "null", "val", "addOnMultiWindowModeChangedListener", "null", "val", "removeOnMultiWindowModeChangedListener", "null", "val", "addOnPictureInPictureEventListener", "null", "val", "removeOnPictureInPictureEventListener", "null", "val", "onPictureInPictureEvent", "null", "val", "onPictureInPictureUiStateChanged", "null", "val", "isStashed", "null", "val", "setActions", "null", "val", "getActions", "null", "val", "getAspectRatio", "null", "val", "getCloseAction", "null", "val", "getExpandedAspectRatio", "null", "val", "isAutoEnterEnabled", "null", "val", "isSeamlessResizeEnabled", "null", "val", "getSourceRectHint", "null", "val", "config_isDesktopModeSupported", "null", "val", "setShouldShowIcon", "null", "val", "shouldShowIcon", "null", "val", "getActionIntent", "null", "val", "getContentDescription", "null", "val", "FEATURE_PICTURE_IN_PICTURE", "null", "val", "FEATURE_FREEFORM_WINDOW_MANAGEMENT", "null", "val", "FEATURE_ACTIVITIES_ON_SECONDARY_DISPLAYS", "null", "val", "resizeableActivity", "null", "val", "maxAspectRatio", "null", "val", "minAspectRatio", "null", "val", "resizeMode", "null", "val", "RESIZE_MODE_RESIZEABLE", "null", "val", "RESIZE_MODE_UNRESIZEABLE", "null", "val", "RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION", "null", "val", "FLAG_ACTIVITY_LAUNCH_ADJACENT", "null", "val", "getLaunchWindowingMode", "null", "val", "setLaunchDisplayId", "null", "val", "getLaunchDisplayId", "null", "val", "getMaxNumPictureInPictureActions", "null", "val", "launchDisplayId", "null", "val", "windowConfiguration", "null", "val", "getWindowingMode", "null", "val", "setWindowingMode", "null", "val", "windowingMode", "null", "val", "getDisplayWindowingMode", "null", "val", "setDisplayWindowingMode", "null", "val", "displayWindowingMode", "null", "val", "WINDOWING_MODE_SPLIT_SCREEN_PRIMARY", "null", "val", "WINDOWING_MODE_SPLIT_SCREEN_SECONDARY", "null", "val", "WINDOWING_MODE_FULLSCREEN_OR_SPLIT_SCREEN_SECONDARY", "null", "val", "ACTIVITY_TYPE_UNDEFINED", "null", "val", "ACTIVITY_TYPE_ASSISTANT", "null", "val", "ACTIVITY_TYPE_DREAM", "null", "val", "getAppBounds", "null", "val", "setAppBounds", "null", "val", "getMaxBounds", "null", "val", "setMaxBounds", "null", "val", "pictureInPictureParamsBuilder", "null", "val", "aspectRatio", "null", "val", "sourceRectHint", "null", "val", "closeAction", "null", "val", "expandedAspectRatio", "null", "val", "subTitle", "null", "val", "setOverlayActions", "null", "val", "PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: PictureInPictureParams = null; val a1: enterPictureInPictureMode = null; val a2: isInPictureInPictureMode = null; val a3: setPictureInPictureParams = null; val a4: onPictureInPictureModeChanged = null; val a5: RemoteAction = null; val a6: WindowManager = null; val a7: ActivityOptions = null; val a8: setLaunchWindowingMode = null; val a9: WINDOWING_MODE_FREEFORM = null; val a10: isInMultiWindowMode = null; val a11: onMultiWindowModeChanged = null; val a12: supportsPictureInPicture = null; val a13: PictureInPictureParamsCompat = null; val a14: PictureInPictureDelegate = null; val a15: BasicPictureInPicture = null; val a16: VideoPlaybackPictureInPicture = null; val a17: PictureInPictureProvider = null; val a18: PictureInPictureModeChangedInfo = null; val a19: OnPictureInPictureModeChangedProvider = null; val a20: OnPictureInPictureUiStateChangedProvider = null; val a21: OnPictureInPictureEventListener = null; val a22: OnMultiWindowModeChangedProvider = null; val a23: addOnPictureInPictureModeChangedListener = null; val a24: removeOnPictureInPictureModeChangedListener = null; val a25: addOnPictureInPictureUiStateChangedListener = null; val a26: removeOnPictureInPictureUiStateChangedListener = null; val a27: addOnMultiWindowModeChangedListener = null; val a28: removeOnMultiWindowModeChangedListener = null; val a29: addOnPictureInPictureEventListener = null; val a30: removeOnPictureInPictureEventListener = null; val a31: onPictureInPictureEvent = null; val a32: onPictureInPictureUiStateChanged = null; val a33: isStashed = null; val a34: setActions = null; val a35: getActions = null; val a36: getAspectRatio = null; val a37: getCloseAction = null; val a38: getExpandedAspectRatio = null; val a39: isAutoEnterEnabled = null; val a40: isSeamlessResizeEnabled = null; val a41: getSourceRectHint = null; val a42: config_isDesktopModeSupported = null; val a43: setShouldShowIcon = null; val a44: shouldShowIcon = null; val a45: getActionIntent = null; val a46: getContentDescription = null; val a47: FEATURE_PICTURE_IN_PICTURE = null; val a48: FEATURE_FREEFORM_WINDOW_MANAGEMENT = null; val a49: FEATURE_ACTIVITIES_ON_SECONDARY_DISPLAYS = null; val a50: resizeableActivity = null; val a51: maxAspectRatio = null; val a52: minAspectRatio = null; val a53: resizeMode = null; val a54: RESIZE_MODE_RESIZEABLE = null; val a55: RESIZE_MODE_UNRESIZEABLE = null; val a56: RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION = null; val a57: FLAG_ACTIVITY_LAUNCH_ADJACENT = null; val a58: getLaunchWindowingMode = null; val a59: setLaunchDisplayId = null; val a60: getLaunchDisplayId = null; val a61: getMaxNumPictureInPictureActions = null; val a62: launchDisplayId = null; val a63: windowConfiguration = null; val a64: getWindowingMode = null; val a65: setWindowingMode = null; val a66: windowingMode = null; val a67: getDisplayWindowingMode = null; val a68: setDisplayWindowingMode = null; val a69: displayWindowingMode = null; val a70: WINDOWING_MODE_SPLIT_SCREEN_PRIMARY = null; val a71: WINDOWING_MODE_SPLIT_SCREEN_SECONDARY = null; val a72: WINDOWING_MODE_FULLSCREEN_OR_SPLIT_SCREEN_SECONDARY = null; val a73: ACTIVITY_TYPE_UNDEFINED = null; val a74: ACTIVITY_TYPE_ASSISTANT = null; val a75: ACTIVITY_TYPE_DREAM = null; val a76: getAppBounds = null; val a77: setAppBounds = null; val a78: getMaxBounds = null; val a79: setMaxBounds = null; val a80: pictureInPictureParamsBuilder = null; val a81: aspectRatio = null; val a82: sourceRectHint = null; val a83: closeAction = null; val a84: expandedAspectRatio = null; val a85: subTitle = null; val a86: setOverlayActions = null; val a87: PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED = null; val a88: picture = null; val a89: window = null; val a90: mode = null; val a91: desktop = null; val a92: freeform = null; val a93: pip = null; val a94: multiWindow = null; val a95: android = null; val a96: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: PictureInPictureParams = null; val a1: enterPictureInPictureMode = null; val a2: isInPictureInPictureMode = null; val a3: setPictureInPictureParams = null; val a4: onPictureInPictureModeChanged = null; val a5: RemoteAction = null; val a6: WindowManager = null; val a7: ActivityOptions = null; val a8: setLaunchWindowingMode = null; val a9: WINDOWING_MODE_FREEFORM = null; val a10: isInMultiWindowMode = null; val a11: onMultiWindowModeChanged = null; val a12: supportsPictureInPicture = null; val a13: PictureInPictureParamsCompat = null; val a14: PictureInPictureDelegate = null; val a15: BasicPictureInPicture = null; val a16: VideoPlaybackPictureInPicture = null; val a17: PictureInPictureProvider = null; val a18: PictureInPictureModeChangedInfo = null; val a19: OnPictureInPictureModeChangedProvider = null; val a20: OnPictureInPictureUiStateChangedProvider = null; val a21: OnPictureInPictureEventListener = null; val a22: OnMultiWindowModeChangedProvider = null; val a23: addOnPictureInPictureModeChangedListener = null; val a24: removeOnPictureInPictureModeChangedListener = null; val a25: addOnPictureInPictureUiStateChangedListener = null; val a26: removeOnPictureInPictureUiStateChangedListener = null; val a27: addOnMultiWindowModeChangedListener = null; val a28: removeOnMultiWindowModeChangedListener = null; val a29: addOnPictureInPictureEventListener = null; val a30: removeOnPictureInPictureEventListener = null; val a31: onPictureInPictureEvent = null; val a32: onPictureInPictureUiStateChanged = null; val a33: isStashed = null; val a34: setActions = null; val a35: getActions = null; val a36: getAspectRatio = null; val a37: getCloseAction = null; val a38: getExpandedAspectRatio = null; val a39: isAutoEnterEnabled = null; val a40: isSeamlessResizeEnabled = null; val a41: getSourceRectHint = null; val a42: config_isDesktopModeSupported = null; val a43: setShouldShowIcon = null; val a44: shouldShowIcon = null; val a45: getActionIntent = null; val a46: getContentDescription = null; val a47: FEATURE_PICTURE_IN_PICTURE = null; val a48: FEATURE_FREEFORM_WINDOW_MANAGEMENT = null; val a49: FEATURE_ACTIVITIES_ON_SECONDARY_DISPLAYS = null; val a50: resizeableActivity = null; val a51: maxAspectRatio = null; val a52: minAspectRatio = null; val a53: resizeMode = null; val a54: RESIZE_MODE_RESIZEABLE = null; val a55: RESIZE_MODE_UNRESIZEABLE = null; val a56: RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION = null; val a57: FLAG_ACTIVITY_LAUNCH_ADJACENT = null; val a58: getLaunchWindowingMode = null; val a59: setLaunchDisplayId = null; val a60: getLaunchDisplayId = null; val a61: getMaxNumPictureInPictureActions = null; val a62: launchDisplayId = null; val a63: windowConfiguration = null; val a64: getWindowingMode = null; val a65: setWindowingMode = null; val a66: windowingMode = null; val a67: getDisplayWindowingMode = null; val a68: setDisplayWindowingMode = null; val a69: displayWindowingMode = null; val a70: WINDOWING_MODE_SPLIT_SCREEN_PRIMARY = null; val a71: WINDOWING_MODE_SPLIT_SCREEN_SECONDARY = null; val a72: WINDOWING_MODE_FULLSCREEN_OR_SPLIT_SCREEN_SECONDARY = null; val a73: ACTIVITY_TYPE_UNDEFINED = null; val a74: ACTIVITY_TYPE_ASSISTANT = null; val a75: ACTIVITY_TYPE_DREAM = null; val a76: getAppBounds = null; val a77: setAppBounds = null; val a78: getMaxBounds = null; val a79: setMaxBounds = null; val a80: pictureInPictureParamsBuilder = null; val a81: aspectRatio = null; val a82: sourceRectHint = null; val a83: closeAction = null; val a84: expandedAspectRatio = null; val a85: subTitle = null; val a86: setOverlayActions = null; val a87: PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED = null; val a88: picture = null; val a89: window = null; val a90: mode = null; val a91: desktop = null; val a92: freeform = null; val a93: pip = null; val a94: multiWindow = null; val a95: android = null; val a96: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: FEATURE_MULTI_WINDOW = null; val a1: FEATURE_DESKTOP_WINDOWING = null; val a2: WINDOWING_MODE_DESKTOP = null; val a3: DesktopMode = null; val a4: desktopMode = null; val a5: isDesktopMode = null; val a6: isDesktopModeEnabled = null; val a7: DesktopModeManager = null; val a8: SemDesktopModeManager = null; val a9: isFreeform = null; val a10: freeformWindow = null; val a11: multiWindowMode = null; val a12: pictureInPicture = null; val a13: PictureInPicture = null; val a14: PiPMode = null; val a15: pipMode = null; val a16: enterPipMode = null; val a17: config_supportsMultiWindow = null; val a18: config_freeformWindowManagement = null; val a19: getMaxNumPictureInPictureOverlayActions = null; val a20: picture = null; val a21: window = null; val a22: mode = null; val a23: desktop = null; val a24: android = null; val a25: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: FEATURE_MULTI_WINDOW = null; val a1: FEATURE_DESKTOP_WINDOWING = null; val a2: WINDOWING_MODE_DESKTOP = null; val a3: DesktopMode = null; val a4: desktopMode = null; val a5: isDesktopMode = null; val a6: isDesktopModeEnabled = null; val a7: DesktopModeManager = null; val a8: SemDesktopModeManager = null; val a9: isFreeform = null; val a10: freeformWindow = null; val a11: multiWindowMode = null; val a12: pictureInPicture = null; val a13: PictureInPicture = null; val a14: PiPMode = null; val a15: pipMode = null; val a16: enterPipMode = null; val a17: config_supportsMultiWindow = null; val a18: config_freeformWindowManagement = null; val a19: getMaxNumPictureInPictureOverlayActions = null; val a20: picture = null; val a21: window = null; val a22: mode = null; val a23: desktop = null; val a24: android = null; val a25: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun pip416JsSwiftGroovyObjc() {
        // v0.1.416 picture-in-picture audit: JS window dyes as before and PictureInPictureParamsCompat stays plain, Swift PictureInPictureParamsCompat stays plain, Groovy onPictureInPictureUiStateChanged dyes, ObjC PictureInPictureParamsCompat stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "window", "const", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = PictureInPictureParamsCompat; const a1 = FEATURE_PICTURE_IN_PICTURE; const a2 = picture; const a3 = window; const a4 = mode; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PictureInPictureParamsCompat; const a1 = FEATURE_PICTURE_IN_PICTURE; const a2 = picture; const a3 = window; const a4 = mode; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "window", "const", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = PictureInPictureParamsCompat; const a1 = FEATURE_PICTURE_IN_PICTURE; const a2 = picture; const a3 = window; const a4 = mode; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PictureInPictureParamsCompat; const a1 = FEATURE_PICTURE_IN_PICTURE; const a2 = picture; const a3 = window; const a4 = mode; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "window", "let", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: PictureInPictureParamsCompat = x; let a1: FEATURE_PICTURE_IN_PICTURE = x; let a2: picture = x; let a3: window = x; let a4: mode = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PictureInPictureParamsCompat = x; let a1: FEATURE_PICTURE_IN_PICTURE = x; let a2: picture = x; let a3: window = x; let a4: mode = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "window", "let", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: PictureInPictureParamsCompat = x; let a1: FEATURE_PICTURE_IN_PICTURE = x; let a2: picture = x; let a3: window = x; let a4: mode = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PictureInPictureParamsCompat = x; let a1: FEATURE_PICTURE_IN_PICTURE = x; let a2: picture = x; let a3: window = x; let a4: mode = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: PictureInPictureParamsCompat = x; var a1: FEATURE_PICTURE_IN_PICTURE = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: picture = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PictureInPictureParamsCompat = x; var a1: FEATURE_PICTURE_IN_PICTURE = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: picture = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: PictureInPictureParamsCompat = x; var a1: FEATURE_PICTURE_IN_PICTURE = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: picture = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PictureInPictureParamsCompat = x; var a1: FEATURE_PICTURE_IN_PICTURE = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: picture = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("PictureInPictureParams", "null", "enterPictureInPictureMode", "null", "isInPictureInPictureMode", "null", "setPictureInPictureParams", "null", "onPictureInPictureModeChanged", "null", "RemoteAction", "null", "WindowManager", "null", "ActivityOptions", "null", "setLaunchWindowingMode", "null", "WINDOWING_MODE_FREEFORM", "null", "isInMultiWindowMode", "null", "onMultiWindowModeChanged", "null", "supportsPictureInPicture", "null", "PictureInPictureParamsCompat", "null", "PictureInPictureDelegate", "null", "BasicPictureInPicture", "null", "VideoPlaybackPictureInPicture", "null", "PictureInPictureProvider", "null", "PictureInPictureModeChangedInfo", "null", "OnPictureInPictureModeChangedProvider", "null", "OnPictureInPictureUiStateChangedProvider", "null", "OnPictureInPictureEventListener", "null", "OnMultiWindowModeChangedProvider", "null", "addOnPictureInPictureModeChangedListener", "null", "removeOnPictureInPictureModeChangedListener", "null", "addOnPictureInPictureUiStateChangedListener", "null", "removeOnPictureInPictureUiStateChangedListener", "null", "addOnMultiWindowModeChangedListener", "null", "removeOnMultiWindowModeChangedListener", "null", "addOnPictureInPictureEventListener", "null", "removeOnPictureInPictureEventListener", "null", "onPictureInPictureEvent", "null", "onPictureInPictureUiStateChanged", "null", "isStashed", "null", "setActions", "null", "getActions", "null", "getAspectRatio", "null", "getCloseAction", "null", "getExpandedAspectRatio", "null", "isAutoEnterEnabled", "null", "isSeamlessResizeEnabled", "null", "getSourceRectHint", "null", "config_isDesktopModeSupported", "null", "setShouldShowIcon", "null", "shouldShowIcon", "null", "getActionIntent", "null", "getContentDescription", "null", "FEATURE_PICTURE_IN_PICTURE", "null", "FEATURE_FREEFORM_WINDOW_MANAGEMENT", "null", "FEATURE_ACTIVITIES_ON_SECONDARY_DISPLAYS", "null", "resizeableActivity", "null", "maxAspectRatio", "null", "minAspectRatio", "null", "resizeMode", "null", "RESIZE_MODE_RESIZEABLE", "null", "RESIZE_MODE_UNRESIZEABLE", "null", "RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION", "null", "FLAG_ACTIVITY_LAUNCH_ADJACENT", "null", "getLaunchWindowingMode", "null", "setLaunchDisplayId", "null", "getLaunchDisplayId", "null", "getMaxNumPictureInPictureActions", "null", "launchDisplayId", "null", "windowConfiguration", "null", "getWindowingMode", "null", "setWindowingMode", "null", "windowingMode", "null", "getDisplayWindowingMode", "null", "setDisplayWindowingMode", "null", "displayWindowingMode", "null", "WINDOWING_MODE_SPLIT_SCREEN_PRIMARY", "null", "WINDOWING_MODE_SPLIT_SCREEN_SECONDARY", "null", "WINDOWING_MODE_FULLSCREEN_OR_SPLIT_SCREEN_SECONDARY", "null", "ACTIVITY_TYPE_UNDEFINED", "null", "ACTIVITY_TYPE_ASSISTANT", "null", "ACTIVITY_TYPE_DREAM", "null", "getAppBounds", "null", "setAppBounds", "null", "getMaxBounds", "null", "setMaxBounds", "null", "pictureInPictureParamsBuilder", "null", "aspectRatio", "null", "sourceRectHint", "null", "closeAction", "null", "expandedAspectRatio", "null", "subTitle", "null", "setOverlayActions", "null", "PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("PictureInPictureParams a0 = null; enterPictureInPictureMode a1 = null; isInPictureInPictureMode a2 = null; setPictureInPictureParams a3 = null; onPictureInPictureModeChanged a4 = null; RemoteAction a5 = null; WindowManager a6 = null; ActivityOptions a7 = null; setLaunchWindowingMode a8 = null; WINDOWING_MODE_FREEFORM a9 = null; isInMultiWindowMode a10 = null; onMultiWindowModeChanged a11 = null; supportsPictureInPicture a12 = null; PictureInPictureParamsCompat a13 = null; PictureInPictureDelegate a14 = null; BasicPictureInPicture a15 = null; VideoPlaybackPictureInPicture a16 = null; PictureInPictureProvider a17 = null; PictureInPictureModeChangedInfo a18 = null; OnPictureInPictureModeChangedProvider a19 = null; OnPictureInPictureUiStateChangedProvider a20 = null; OnPictureInPictureEventListener a21 = null; OnMultiWindowModeChangedProvider a22 = null; addOnPictureInPictureModeChangedListener a23 = null; removeOnPictureInPictureModeChangedListener a24 = null; addOnPictureInPictureUiStateChangedListener a25 = null; removeOnPictureInPictureUiStateChangedListener a26 = null; addOnMultiWindowModeChangedListener a27 = null; removeOnMultiWindowModeChangedListener a28 = null; addOnPictureInPictureEventListener a29 = null; removeOnPictureInPictureEventListener a30 = null; onPictureInPictureEvent a31 = null; onPictureInPictureUiStateChanged a32 = null; isStashed a33 = null; setActions a34 = null; getActions a35 = null; getAspectRatio a36 = null; getCloseAction a37 = null; getExpandedAspectRatio a38 = null; isAutoEnterEnabled a39 = null; isSeamlessResizeEnabled a40 = null; getSourceRectHint a41 = null; config_isDesktopModeSupported a42 = null; setShouldShowIcon a43 = null; shouldShowIcon a44 = null; getActionIntent a45 = null; getContentDescription a46 = null; FEATURE_PICTURE_IN_PICTURE a47 = null; FEATURE_FREEFORM_WINDOW_MANAGEMENT a48 = null; FEATURE_ACTIVITIES_ON_SECONDARY_DISPLAYS a49 = null; resizeableActivity a50 = null; maxAspectRatio a51 = null; minAspectRatio a52 = null; resizeMode a53 = null; RESIZE_MODE_RESIZEABLE a54 = null; RESIZE_MODE_UNRESIZEABLE a55 = null; RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION a56 = null; FLAG_ACTIVITY_LAUNCH_ADJACENT a57 = null; getLaunchWindowingMode a58 = null; setLaunchDisplayId a59 = null; getLaunchDisplayId a60 = null; getMaxNumPictureInPictureActions a61 = null; launchDisplayId a62 = null; windowConfiguration a63 = null; getWindowingMode a64 = null; setWindowingMode a65 = null; windowingMode a66 = null; getDisplayWindowingMode a67 = null; setDisplayWindowingMode a68 = null; displayWindowingMode a69 = null; WINDOWING_MODE_SPLIT_SCREEN_PRIMARY a70 = null; WINDOWING_MODE_SPLIT_SCREEN_SECONDARY a71 = null; WINDOWING_MODE_FULLSCREEN_OR_SPLIT_SCREEN_SECONDARY a72 = null; ACTIVITY_TYPE_UNDEFINED a73 = null; ACTIVITY_TYPE_ASSISTANT a74 = null; ACTIVITY_TYPE_DREAM a75 = null; getAppBounds a76 = null; setAppBounds a77 = null; getMaxBounds a78 = null; setMaxBounds a79 = null; pictureInPictureParamsBuilder a80 = null; aspectRatio a81 = null; sourceRectHint a82 = null; closeAction a83 = null; expandedAspectRatio a84 = null; subTitle a85 = null; setOverlayActions a86 = null; PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED a87 = null; picture a88 = null; window a89 = null; mode a90 = null; desktop a91 = null; freeform a92 = null; pip a93 = null; multiWindow a94 = null; android a95 = null; androidx a96 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("PictureInPictureParams a0 = null; enterPictureInPictureMode a1 = null; isInPictureInPictureMode a2 = null; setPictureInPictureParams a3 = null; onPictureInPictureModeChanged a4 = null; RemoteAction a5 = null; WindowManager a6 = null; ActivityOptions a7 = null; setLaunchWindowingMode a8 = null; WINDOWING_MODE_FREEFORM a9 = null; isInMultiWindowMode a10 = null; onMultiWindowModeChanged a11 = null; supportsPictureInPicture a12 = null; PictureInPictureParamsCompat a13 = null; PictureInPictureDelegate a14 = null; BasicPictureInPicture a15 = null; VideoPlaybackPictureInPicture a16 = null; PictureInPictureProvider a17 = null; PictureInPictureModeChangedInfo a18 = null; OnPictureInPictureModeChangedProvider a19 = null; OnPictureInPictureUiStateChangedProvider a20 = null; OnPictureInPictureEventListener a21 = null; OnMultiWindowModeChangedProvider a22 = null; addOnPictureInPictureModeChangedListener a23 = null; removeOnPictureInPictureModeChangedListener a24 = null; addOnPictureInPictureUiStateChangedListener a25 = null; removeOnPictureInPictureUiStateChangedListener a26 = null; addOnMultiWindowModeChangedListener a27 = null; removeOnMultiWindowModeChangedListener a28 = null; addOnPictureInPictureEventListener a29 = null; removeOnPictureInPictureEventListener a30 = null; onPictureInPictureEvent a31 = null; onPictureInPictureUiStateChanged a32 = null; isStashed a33 = null; setActions a34 = null; getActions a35 = null; getAspectRatio a36 = null; getCloseAction a37 = null; getExpandedAspectRatio a38 = null; isAutoEnterEnabled a39 = null; isSeamlessResizeEnabled a40 = null; getSourceRectHint a41 = null; config_isDesktopModeSupported a42 = null; setShouldShowIcon a43 = null; shouldShowIcon a44 = null; getActionIntent a45 = null; getContentDescription a46 = null; FEATURE_PICTURE_IN_PICTURE a47 = null; FEATURE_FREEFORM_WINDOW_MANAGEMENT a48 = null; FEATURE_ACTIVITIES_ON_SECONDARY_DISPLAYS a49 = null; resizeableActivity a50 = null; maxAspectRatio a51 = null; minAspectRatio a52 = null; resizeMode a53 = null; RESIZE_MODE_RESIZEABLE a54 = null; RESIZE_MODE_UNRESIZEABLE a55 = null; RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION a56 = null; FLAG_ACTIVITY_LAUNCH_ADJACENT a57 = null; getLaunchWindowingMode a58 = null; setLaunchDisplayId a59 = null; getLaunchDisplayId a60 = null; getMaxNumPictureInPictureActions a61 = null; launchDisplayId a62 = null; windowConfiguration a63 = null; getWindowingMode a64 = null; setWindowingMode a65 = null; windowingMode a66 = null; getDisplayWindowingMode a67 = null; setDisplayWindowingMode a68 = null; displayWindowingMode a69 = null; WINDOWING_MODE_SPLIT_SCREEN_PRIMARY a70 = null; WINDOWING_MODE_SPLIT_SCREEN_SECONDARY a71 = null; WINDOWING_MODE_FULLSCREEN_OR_SPLIT_SCREEN_SECONDARY a72 = null; ACTIVITY_TYPE_UNDEFINED a73 = null; ACTIVITY_TYPE_ASSISTANT a74 = null; ACTIVITY_TYPE_DREAM a75 = null; getAppBounds a76 = null; setAppBounds a77 = null; getMaxBounds a78 = null; setMaxBounds a79 = null; pictureInPictureParamsBuilder a80 = null; aspectRatio a81 = null; sourceRectHint a82 = null; closeAction a83 = null; expandedAspectRatio a84 = null; subTitle a85 = null; setOverlayActions a86 = null; PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED a87 = null; picture a88 = null; window a89 = null; mode a90 = null; desktop a91 = null; freeform a92 = null; pip a93 = null; multiWindow a94 = null; android a95 = null; androidx a96 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("FEATURE_MULTI_WINDOW a0 = null; FEATURE_DESKTOP_WINDOWING a1 = null; WINDOWING_MODE_DESKTOP a2 = null; DesktopMode a3 = null; desktopMode a4 = null; isDesktopMode a5 = null; isDesktopModeEnabled a6 = null; DesktopModeManager a7 = null; SemDesktopModeManager a8 = null; isFreeform a9 = null; freeformWindow a10 = null; multiWindowMode a11 = null; pictureInPicture a12 = null; PictureInPicture a13 = null; PiPMode a14 = null; pipMode a15 = null; enterPipMode a16 = null; config_supportsMultiWindow a17 = null; config_freeformWindowManagement a18 = null; getMaxNumPictureInPictureOverlayActions a19 = null; picture a20 = null; window a21 = null; mode a22 = null; desktop a23 = null; android a24 = null; androidx a25 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("FEATURE_MULTI_WINDOW a0 = null; FEATURE_DESKTOP_WINDOWING a1 = null; WINDOWING_MODE_DESKTOP a2 = null; DesktopMode a3 = null; desktopMode a4 = null; isDesktopMode a5 = null; isDesktopModeEnabled a6 = null; DesktopModeManager a7 = null; SemDesktopModeManager a8 = null; isFreeform a9 = null; freeformWindow a10 = null; multiWindowMode a11 = null; pictureInPicture a12 = null; PictureInPicture a13 = null; PiPMode a14 = null; pipMode a15 = null; enterPipMode a16 = null; config_supportsMultiWindow a17 = null; config_freeformWindowManagement a18 = null; getMaxNumPictureInPictureOverlayActions a19 = null; picture a20 = null; window a21 = null; mode a22 = null; desktop a23 = null; android a24 = null; androidx a25 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("PictureInPictureParamsCompat *a0 = nil; FEATURE_PICTURE_IN_PICTURE *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; picture *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("PictureInPictureParamsCompat *a0 = nil; FEATURE_PICTURE_IN_PICTURE *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; picture *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("PictureInPictureParamsCompat *a0 = nil; FEATURE_PICTURE_IN_PICTURE *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; picture *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("PictureInPictureParamsCompat *a0 = nil; FEATURE_PICTURE_IN_PICTURE *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; picture *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun pip416DartCsHtmlPythonConfirm() {
        // v0.1.416 picture-in-picture audit: Dart ImagePicker dyes as before and PictureInPictureParamsCompat stays plain, C# FileOpenPicker dyes as before; HTML data-pip and pip dye as before, Python PictureInPictureParamsCompat stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: PictureInPictureParamsCompat = x; var a1: FEATURE_PICTURE_IN_PICTURE = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: picture = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PictureInPictureParamsCompat = x; var a1: FEATURE_PICTURE_IN_PICTURE = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: picture = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: PictureInPictureParamsCompat = x; var a1: FEATURE_PICTURE_IN_PICTURE = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: picture = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PictureInPictureParamsCompat = x; var a1: FEATURE_PICTURE_IN_PICTURE = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: picture = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("PictureInPictureParamsCompat a0 = null; FEATURE_PICTURE_IN_PICTURE a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; picture a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PictureInPictureParamsCompat a0 = null; FEATURE_PICTURE_IN_PICTURE a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; picture a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("PictureInPictureParamsCompat a0 = null; FEATURE_PICTURE_IN_PICTURE a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; picture a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PictureInPictureParamsCompat a0 = null; FEATURE_PICTURE_IN_PICTURE a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; picture a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-pip", "pip", "</div", "<script", "</script"),
            keywords("<div data-pip=\"secret\" pip=\"x\"></div><script>const a = picture;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-pip=\"secret\" pip=\"x\"></div><script>const a = picture;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-pip", "pip", "</div", "<script", "</script"),
            keywords("<div data-pip=\"secret\" pip=\"x\"></div><script>const a = picture;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-pip=\"secret\" pip=\"x\"></div><script>const a = picture;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = PictureInPictureParamsCompat\nb = FEATURE_PICTURE_IN_PICTURE\nc = picture\nd = window\ne = PictureInPictureParams\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PictureInPictureParamsCompat\nb = FEATURE_PICTURE_IN_PICTURE\nc = picture\nd = window\ne = PictureInPictureParams\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = PictureInPictureParamsCompat\nb = FEATURE_PICTURE_IN_PICTURE\nc = picture\nd = window\ne = PictureInPictureParams\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PictureInPictureParamsCompat\nb = FEATURE_PICTURE_IN_PICTURE\nc = picture\nd = window\ne = PictureInPictureParams\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: PipScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PipScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 416\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 416\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 416\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 416\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = PipScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PipScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 416; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 416; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 416\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 416\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 416\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 416\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 416; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 416; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 416; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 416; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: PipScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PipScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 416\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 416\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 416\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 416\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = PipScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PipScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 416; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 416; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 416\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 416\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 416\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 416\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 416; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 416; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 416; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 416; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("PipScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PipScreen true", SyntaxLanguage.PLAIN)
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
            keywords("PipScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PipScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
