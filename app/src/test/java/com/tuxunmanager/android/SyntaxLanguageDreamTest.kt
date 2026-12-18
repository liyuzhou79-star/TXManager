package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageDreamTest: screen-saver and ambient-mode
 * audit tests in v0.1.378 (SyntaxLanguageTest hit the JVM
 * class-size limit in CI in v0.1.319, so new audit tests
 * live in their own class). */
class SyntaxLanguageDreamTest {

    @Test
    fun dream378KotlinJavaScala() {
        // v0.1.378 dream audit: Kotlin DreamService and onDreamingStarted, Java AmbientLifecycleObserver and ACTION_DREAM_SETTINGS, Scala DreamService, AmbientModeSupport dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "DreamService", "val", "DreamManager", "val", "DreamOverlayService", "val", "IDreamManager", "val", "IDreamOverlay", "val", "IDreamOverlayCallback", "val", "IDreamOverlayClient", "val", "IDreamOverlayClientCallback", "val", "AmbientModeSupport", "val", "AmbientController", "val", "AmbientCallback", "val", "AmbientCallbackProvider", "val", "AmbientLifecycleObserver", "val", "AmbientLifecycleCallback", "val", "AmbientDetails", "val", "AmbientMode", "val", "AmbientModeManager", "val", "LocalAmbientModeManager", "val", "WearableActivity", "val", "AmbientDisplayConfiguration", "val", "onDreamingStarted", "val", "onDreamingStopped", "val", "onWakeUp", "val", "wakeUp", "val", "setInteractive", "val", "isInteractive", "val", "setFullscreen", "val", "isFullscreen", "val", "setScreenBright", "val", "isScreenBright", "val", "onAttachedToWindow", "val", "onDetachedFromWindow", "val", "setContentView", "val", "val", "findViewById", "val", "val", "onEnterAmbient", "val", "onExitAmbient", "val", "onUpdateAmbient", "val", "isAmbient", "val", "setAmbientEnabled", "val", "getAmbientCallback", "val", "attachAmbientSupport", "val", "setAmbientOffloadEnabled", "val", "setAutoResumeEnabled", "val", "burnInProtectionRequired", "val", "deviceHasLowBitAmbient", "val", "getBurnInProtectionRequired", "val", "getDeviceHasLowBitAmbient", "val", "currentAmbientMode", "val", "rememberAmbientModeManager", "val", "AmbientTickEffect", "val", "withAmbientTick", "val", "isLowBitAmbientSupported", "val", "isBurnInProtectionRequired", "val", "onAmbientModeChanged", "val", "getAmbientController", "val", "isInAmbientMode", "val", "isScreensaverEnabled", "val", "setScreensaverEnabled", "val", "areDreamsSupported", "val", "setActiveDream", "val", "setSystemDreamComponent", "val", "setDreamOverlay", "val", "isDreaming", "val", "startDream", "val", "stopDream", "val", "getDreamComponents", "val", "setDreamComponents", "val", "getDefaultDreamComponent", "val", "DREAM_META_DATA", "val", "BIND_DREAM_SERVICE", "val", "ACTION_DREAM_SETTINGS", "val", "ACTION_DREAMING_STARTED", "val", "ACTION_DREAMING_STOPPED", "val", "SCREENSAVER_ENABLED", "val", "SCREENSAVER_COMPONENTS", "val", "SCREENSAVER_ACTIVATE_ON_DOCK", "val", "SCREENSAVER_ACTIVATE_ON_SLEEP", "val", "SCREENSAVER_DEFAULT_COMPONENT", "val", "EXTRA_BURN_IN_PROTECTION", "val", "EXTRA_LOWBIT_AMBIENT", "val", "READ_DREAM_STATE", "val", "WRITE_DREAM_STATE", "val", "showClockAndComplications", "val", "previewImage", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "getWindow", "val", "val", "val", "true"),
            keywords("val a0: DreamService = x; val a1: DreamManager = x; val a2: DreamOverlayService = x; val a3: IDreamManager = x; val a4: IDreamOverlay = x; val a5: IDreamOverlayCallback = x; val a6: IDreamOverlayClient = x; val a7: IDreamOverlayClientCallback = x; val a8: AmbientModeSupport = x; val a9: AmbientController = x; val a10: AmbientCallback = x; val a11: AmbientCallbackProvider = x; val a12: AmbientLifecycleObserver = x; val a13: AmbientLifecycleCallback = x; val a14: AmbientDetails = x; val a15: AmbientMode = x; val a16: AmbientModeManager = x; val a17: LocalAmbientModeManager = x; val a18: WearableActivity = x; val a19: AmbientDisplayConfiguration = x; val a20: onDreamingStarted = x; val a21: onDreamingStopped = x; val a22: onWakeUp = x; val a23: wakeUp = x; val a24: setInteractive = x; val a25: isInteractive = x; val a26: setFullscreen = x; val a27: isFullscreen = x; val a28: setScreenBright = x; val a29: isScreenBright = x; val a30: onAttachedToWindow = x; val a31: onDetachedFromWindow = x; val a32: setContentView = x; val a33: addContentView = x; val a34: findViewById = x; val a35: requireViewById = x; val a36: onEnterAmbient = x; val a37: onExitAmbient = x; val a38: onUpdateAmbient = x; val a39: isAmbient = x; val a40: setAmbientEnabled = x; val a41: getAmbientCallback = x; val a42: attachAmbientSupport = x; val a43: setAmbientOffloadEnabled = x; val a44: setAutoResumeEnabled = x; val a45: burnInProtectionRequired = x; val a46: deviceHasLowBitAmbient = x; val a47: getBurnInProtectionRequired = x; val a48: getDeviceHasLowBitAmbient = x; val a49: currentAmbientMode = x; val a50: rememberAmbientModeManager = x; val a51: AmbientTickEffect = x; val a52: withAmbientTick = x; val a53: isLowBitAmbientSupported = x; val a54: isBurnInProtectionRequired = x; val a55: onAmbientModeChanged = x; val a56: getAmbientController = x; val a57: isInAmbientMode = x; val a58: isScreensaverEnabled = x; val a59: setScreensaverEnabled = x; val a60: areDreamsSupported = x; val a61: setActiveDream = x; val a62: setSystemDreamComponent = x; val a63: setDreamOverlay = x; val a64: isDreaming = x; val a65: startDream = x; val a66: stopDream = x; val a67: getDreamComponents = x; val a68: setDreamComponents = x; val a69: getDefaultDreamComponent = x; val a70: DREAM_META_DATA = x; val a71: BIND_DREAM_SERVICE = x; val a72: ACTION_DREAM_SETTINGS = x; val a73: ACTION_DREAMING_STARTED = x; val a74: ACTION_DREAMING_STOPPED = x; val a75: SCREENSAVER_ENABLED = x; val a76: SCREENSAVER_COMPONENTS = x; val a77: SCREENSAVER_ACTIVATE_ON_DOCK = x; val a78: SCREENSAVER_ACTIVATE_ON_SLEEP = x; val a79: SCREENSAVER_DEFAULT_COMPONENT = x; val a80: EXTRA_BURN_IN_PROTECTION = x; val a81: EXTRA_LOWBIT_AMBIENT = x; val a82: READ_DREAM_STATE = x; val a83: WRITE_DREAM_STATE = x; val a84: showClockAndComplications = x; val a85: previewImage = x; val a86: settingsActivity = x; val a87: Dream = x; val a88: Ambient = x; val a89: Daydream = x; val a90: ScreenSaver = x; val a91: dream = x; val a92: ambient = x; val a93: screensaver = x; val a94: daydream = x; val a95: attach = x; val a96: finish = x; val a97: getWindow = x; val a98: android = x; val a99: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: DreamService = x; val a1: DreamManager = x; val a2: DreamOverlayService = x; val a3: IDreamManager = x; val a4: IDreamOverlay = x; val a5: IDreamOverlayCallback = x; val a6: IDreamOverlayClient = x; val a7: IDreamOverlayClientCallback = x; val a8: AmbientModeSupport = x; val a9: AmbientController = x; val a10: AmbientCallback = x; val a11: AmbientCallbackProvider = x; val a12: AmbientLifecycleObserver = x; val a13: AmbientLifecycleCallback = x; val a14: AmbientDetails = x; val a15: AmbientMode = x; val a16: AmbientModeManager = x; val a17: LocalAmbientModeManager = x; val a18: WearableActivity = x; val a19: AmbientDisplayConfiguration = x; val a20: onDreamingStarted = x; val a21: onDreamingStopped = x; val a22: onWakeUp = x; val a23: wakeUp = x; val a24: setInteractive = x; val a25: isInteractive = x; val a26: setFullscreen = x; val a27: isFullscreen = x; val a28: setScreenBright = x; val a29: isScreenBright = x; val a30: onAttachedToWindow = x; val a31: onDetachedFromWindow = x; val a32: setContentView = x; val a33: addContentView = x; val a34: findViewById = x; val a35: requireViewById = x; val a36: onEnterAmbient = x; val a37: onExitAmbient = x; val a38: onUpdateAmbient = x; val a39: isAmbient = x; val a40: setAmbientEnabled = x; val a41: getAmbientCallback = x; val a42: attachAmbientSupport = x; val a43: setAmbientOffloadEnabled = x; val a44: setAutoResumeEnabled = x; val a45: burnInProtectionRequired = x; val a46: deviceHasLowBitAmbient = x; val a47: getBurnInProtectionRequired = x; val a48: getDeviceHasLowBitAmbient = x; val a49: currentAmbientMode = x; val a50: rememberAmbientModeManager = x; val a51: AmbientTickEffect = x; val a52: withAmbientTick = x; val a53: isLowBitAmbientSupported = x; val a54: isBurnInProtectionRequired = x; val a55: onAmbientModeChanged = x; val a56: getAmbientController = x; val a57: isInAmbientMode = x; val a58: isScreensaverEnabled = x; val a59: setScreensaverEnabled = x; val a60: areDreamsSupported = x; val a61: setActiveDream = x; val a62: setSystemDreamComponent = x; val a63: setDreamOverlay = x; val a64: isDreaming = x; val a65: startDream = x; val a66: stopDream = x; val a67: getDreamComponents = x; val a68: setDreamComponents = x; val a69: getDefaultDreamComponent = x; val a70: DREAM_META_DATA = x; val a71: BIND_DREAM_SERVICE = x; val a72: ACTION_DREAM_SETTINGS = x; val a73: ACTION_DREAMING_STARTED = x; val a74: ACTION_DREAMING_STOPPED = x; val a75: SCREENSAVER_ENABLED = x; val a76: SCREENSAVER_COMPONENTS = x; val a77: SCREENSAVER_ACTIVATE_ON_DOCK = x; val a78: SCREENSAVER_ACTIVATE_ON_SLEEP = x; val a79: SCREENSAVER_DEFAULT_COMPONENT = x; val a80: EXTRA_BURN_IN_PROTECTION = x; val a81: EXTRA_LOWBIT_AMBIENT = x; val a82: READ_DREAM_STATE = x; val a83: WRITE_DREAM_STATE = x; val a84: showClockAndComplications = x; val a85: previewImage = x; val a86: settingsActivity = x; val a87: Dream = x; val a88: Ambient = x; val a89: Daydream = x; val a90: ScreenSaver = x; val a91: dream = x; val a92: ambient = x; val a93: screensaver = x; val a94: daydream = x; val a95: attach = x; val a96: finish = x; val a97: getWindow = x; val a98: android = x; val a99: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "DreamService", "val", "DreamOverlayService", "val", "AmbientLifecycleObserver", "val", "AmbientModeManager", "val", "DreamController", "val", "DreamManagerService", "val", "DreamBackend", "val", "DreamInfo", "val", "getDreamInfos", "val", "getActiveDream", "val", "val", "createOverlayConnection", "val", "DreamOverlayConnectionHandler", "val", "onExitRequested", "val", "onWakeUpComplete", "val", "requestExitDream", "val", "EXTRA_DREAM_OVERLAY_COMPONENT", "val", "DREAM_SERVICE", "val", "SERVICE_INTERFACE", "val", "isDreaming", "val", "startDream", "val", "stopDream", "val", "wakeUp", "val", "onWakeUp", "val", "setScreenBright", "val", "isScreenBright", "val", "AmbientTickEffect", "val", "withAmbientTick", "val", "rememberAmbientModeManager", "val", "LocalAmbientModeManager", "val", "currentAmbientMode", "val", "burnInProtectionRequired", "val", "deviceHasLowBitAmbient", "val", "EXTRA_BURN_IN_PROTECTION", "val", "EXTRA_LOWBIT_AMBIENT", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "getWindow", "val", "val", "val", "true"),
            keywords("val a0: DreamService = x; val a1: DreamOverlayService = x; val a2: AmbientLifecycleObserver = x; val a3: AmbientModeManager = x; val a4: DreamController = x; val a5: DreamManagerService = x; val a6: DreamBackend = x; val a7: DreamInfo = x; val a8: getDreamInfos = x; val a9: getActiveDream = x; val a10: setDebug = x; val a11: createOverlayConnection = x; val a12: DreamOverlayConnectionHandler = x; val a13: onExitRequested = x; val a14: onWakeUpComplete = x; val a15: requestExitDream = x; val a16: EXTRA_DREAM_OVERLAY_COMPONENT = x; val a17: DREAM_SERVICE = x; val a18: SERVICE_INTERFACE = x; val a19: isDreaming = x; val a20: startDream = x; val a21: stopDream = x; val a22: wakeUp = x; val a23: onWakeUp = x; val a24: setScreenBright = x; val a25: isScreenBright = x; val a26: AmbientTickEffect = x; val a27: withAmbientTick = x; val a28: rememberAmbientModeManager = x; val a29: LocalAmbientModeManager = x; val a30: currentAmbientMode = x; val a31: burnInProtectionRequired = x; val a32: deviceHasLowBitAmbient = x; val a33: EXTRA_BURN_IN_PROTECTION = x; val a34: EXTRA_LOWBIT_AMBIENT = x; val a35: Dream = x; val a36: Ambient = x; val a37: Daydream = x; val a38: ScreenSaver = x; val a39: dream = x; val a40: ambient = x; val a41: screensaver = x; val a42: daydream = x; val a43: attach = x; val a44: finish = x; val a45: getWindow = x; val a46: android = x; val a47: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: DreamService = x; val a1: DreamOverlayService = x; val a2: AmbientLifecycleObserver = x; val a3: AmbientModeManager = x; val a4: DreamController = x; val a5: DreamManagerService = x; val a6: DreamBackend = x; val a7: DreamInfo = x; val a8: getDreamInfos = x; val a9: getActiveDream = x; val a10: setDebug = x; val a11: createOverlayConnection = x; val a12: DreamOverlayConnectionHandler = x; val a13: onExitRequested = x; val a14: onWakeUpComplete = x; val a15: requestExitDream = x; val a16: EXTRA_DREAM_OVERLAY_COMPONENT = x; val a17: DREAM_SERVICE = x; val a18: SERVICE_INTERFACE = x; val a19: isDreaming = x; val a20: startDream = x; val a21: stopDream = x; val a22: wakeUp = x; val a23: onWakeUp = x; val a24: setScreenBright = x; val a25: isScreenBright = x; val a26: AmbientTickEffect = x; val a27: withAmbientTick = x; val a28: rememberAmbientModeManager = x; val a29: LocalAmbientModeManager = x; val a30: currentAmbientMode = x; val a31: burnInProtectionRequired = x; val a32: deviceHasLowBitAmbient = x; val a33: EXTRA_BURN_IN_PROTECTION = x; val a34: EXTRA_LOWBIT_AMBIENT = x; val a35: Dream = x; val a36: Ambient = x; val a37: Daydream = x; val a38: ScreenSaver = x; val a39: dream = x; val a40: ambient = x; val a41: screensaver = x; val a42: daydream = x; val a43: attach = x; val a44: finish = x; val a45: getWindow = x; val a46: android = x; val a47: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("DreamService", "null", "DreamManager", "null", "DreamOverlayService", "null", "IDreamManager", "null", "IDreamOverlay", "null", "IDreamOverlayCallback", "null", "IDreamOverlayClient", "null", "IDreamOverlayClientCallback", "null", "AmbientModeSupport", "null", "AmbientController", "null", "AmbientCallback", "null", "AmbientCallbackProvider", "null", "AmbientLifecycleObserver", "null", "AmbientLifecycleCallback", "null", "AmbientDetails", "null", "AmbientMode", "null", "AmbientModeManager", "null", "LocalAmbientModeManager", "null", "WearableActivity", "null", "AmbientDisplayConfiguration", "null", "onDreamingStarted", "null", "onDreamingStopped", "null", "onWakeUp", "null", "wakeUp", "null", "setInteractive", "null", "isInteractive", "null", "setFullscreen", "null", "isFullscreen", "null", "setScreenBright", "null", "isScreenBright", "null", "onAttachedToWindow", "null", "onDetachedFromWindow", "null", "setContentView", "null", "null", "findViewById", "null", "null", "onEnterAmbient", "null", "onExitAmbient", "null", "onUpdateAmbient", "null", "isAmbient", "null", "setAmbientEnabled", "null", "getAmbientCallback", "null", "attachAmbientSupport", "null", "setAmbientOffloadEnabled", "null", "setAutoResumeEnabled", "null", "burnInProtectionRequired", "null", "deviceHasLowBitAmbient", "null", "getBurnInProtectionRequired", "null", "getDeviceHasLowBitAmbient", "null", "currentAmbientMode", "null", "rememberAmbientModeManager", "null", "AmbientTickEffect", "null", "withAmbientTick", "null", "isLowBitAmbientSupported", "null", "isBurnInProtectionRequired", "null", "onAmbientModeChanged", "null", "getAmbientController", "null", "isInAmbientMode", "null", "isScreensaverEnabled", "null", "setScreensaverEnabled", "null", "areDreamsSupported", "null", "setActiveDream", "null", "setSystemDreamComponent", "null", "setDreamOverlay", "null", "isDreaming", "null", "startDream", "null", "stopDream", "null", "getDreamComponents", "null", "setDreamComponents", "null", "getDefaultDreamComponent", "null", "DREAM_META_DATA", "null", "BIND_DREAM_SERVICE", "null", "ACTION_DREAM_SETTINGS", "null", "ACTION_DREAMING_STARTED", "null", "ACTION_DREAMING_STOPPED", "null", "SCREENSAVER_ENABLED", "null", "SCREENSAVER_COMPONENTS", "null", "SCREENSAVER_ACTIVATE_ON_DOCK", "null", "SCREENSAVER_ACTIVATE_ON_SLEEP", "null", "SCREENSAVER_DEFAULT_COMPONENT", "null", "EXTRA_BURN_IN_PROTECTION", "null", "EXTRA_LOWBIT_AMBIENT", "null", "READ_DREAM_STATE", "null", "WRITE_DREAM_STATE", "null", "showClockAndComplications", "null", "previewImage", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "getWindow", "null", "null", "null", "boolean", "true"),
            keywords("DreamService a0 = null; DreamManager a1 = null; DreamOverlayService a2 = null; IDreamManager a3 = null; IDreamOverlay a4 = null; IDreamOverlayCallback a5 = null; IDreamOverlayClient a6 = null; IDreamOverlayClientCallback a7 = null; AmbientModeSupport a8 = null; AmbientController a9 = null; AmbientCallback a10 = null; AmbientCallbackProvider a11 = null; AmbientLifecycleObserver a12 = null; AmbientLifecycleCallback a13 = null; AmbientDetails a14 = null; AmbientMode a15 = null; AmbientModeManager a16 = null; LocalAmbientModeManager a17 = null; WearableActivity a18 = null; AmbientDisplayConfiguration a19 = null; onDreamingStarted a20 = null; onDreamingStopped a21 = null; onWakeUp a22 = null; wakeUp a23 = null; setInteractive a24 = null; isInteractive a25 = null; setFullscreen a26 = null; isFullscreen a27 = null; setScreenBright a28 = null; isScreenBright a29 = null; onAttachedToWindow a30 = null; onDetachedFromWindow a31 = null; setContentView a32 = null; addContentView a33 = null; findViewById a34 = null; requireViewById a35 = null; onEnterAmbient a36 = null; onExitAmbient a37 = null; onUpdateAmbient a38 = null; isAmbient a39 = null; setAmbientEnabled a40 = null; getAmbientCallback a41 = null; attachAmbientSupport a42 = null; setAmbientOffloadEnabled a43 = null; setAutoResumeEnabled a44 = null; burnInProtectionRequired a45 = null; deviceHasLowBitAmbient a46 = null; getBurnInProtectionRequired a47 = null; getDeviceHasLowBitAmbient a48 = null; currentAmbientMode a49 = null; rememberAmbientModeManager a50 = null; AmbientTickEffect a51 = null; withAmbientTick a52 = null; isLowBitAmbientSupported a53 = null; isBurnInProtectionRequired a54 = null; onAmbientModeChanged a55 = null; getAmbientController a56 = null; isInAmbientMode a57 = null; isScreensaverEnabled a58 = null; setScreensaverEnabled a59 = null; areDreamsSupported a60 = null; setActiveDream a61 = null; setSystemDreamComponent a62 = null; setDreamOverlay a63 = null; isDreaming a64 = null; startDream a65 = null; stopDream a66 = null; getDreamComponents a67 = null; setDreamComponents a68 = null; getDefaultDreamComponent a69 = null; DREAM_META_DATA a70 = null; BIND_DREAM_SERVICE a71 = null; ACTION_DREAM_SETTINGS a72 = null; ACTION_DREAMING_STARTED a73 = null; ACTION_DREAMING_STOPPED a74 = null; SCREENSAVER_ENABLED a75 = null; SCREENSAVER_COMPONENTS a76 = null; SCREENSAVER_ACTIVATE_ON_DOCK a77 = null; SCREENSAVER_ACTIVATE_ON_SLEEP a78 = null; SCREENSAVER_DEFAULT_COMPONENT a79 = null; EXTRA_BURN_IN_PROTECTION a80 = null; EXTRA_LOWBIT_AMBIENT a81 = null; READ_DREAM_STATE a82 = null; WRITE_DREAM_STATE a83 = null; showClockAndComplications a84 = null; previewImage a85 = null; settingsActivity a86 = null; Dream a87 = null; Ambient a88 = null; Daydream a89 = null; ScreenSaver a90 = null; dream a91 = null; ambient a92 = null; screensaver a93 = null; daydream a94 = null; attach a95 = null; finish a96 = null; getWindow a97 = null; android a98 = null; androidx a99 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("DreamService a0 = null; DreamManager a1 = null; DreamOverlayService a2 = null; IDreamManager a3 = null; IDreamOverlay a4 = null; IDreamOverlayCallback a5 = null; IDreamOverlayClient a6 = null; IDreamOverlayClientCallback a7 = null; AmbientModeSupport a8 = null; AmbientController a9 = null; AmbientCallback a10 = null; AmbientCallbackProvider a11 = null; AmbientLifecycleObserver a12 = null; AmbientLifecycleCallback a13 = null; AmbientDetails a14 = null; AmbientMode a15 = null; AmbientModeManager a16 = null; LocalAmbientModeManager a17 = null; WearableActivity a18 = null; AmbientDisplayConfiguration a19 = null; onDreamingStarted a20 = null; onDreamingStopped a21 = null; onWakeUp a22 = null; wakeUp a23 = null; setInteractive a24 = null; isInteractive a25 = null; setFullscreen a26 = null; isFullscreen a27 = null; setScreenBright a28 = null; isScreenBright a29 = null; onAttachedToWindow a30 = null; onDetachedFromWindow a31 = null; setContentView a32 = null; addContentView a33 = null; findViewById a34 = null; requireViewById a35 = null; onEnterAmbient a36 = null; onExitAmbient a37 = null; onUpdateAmbient a38 = null; isAmbient a39 = null; setAmbientEnabled a40 = null; getAmbientCallback a41 = null; attachAmbientSupport a42 = null; setAmbientOffloadEnabled a43 = null; setAutoResumeEnabled a44 = null; burnInProtectionRequired a45 = null; deviceHasLowBitAmbient a46 = null; getBurnInProtectionRequired a47 = null; getDeviceHasLowBitAmbient a48 = null; currentAmbientMode a49 = null; rememberAmbientModeManager a50 = null; AmbientTickEffect a51 = null; withAmbientTick a52 = null; isLowBitAmbientSupported a53 = null; isBurnInProtectionRequired a54 = null; onAmbientModeChanged a55 = null; getAmbientController a56 = null; isInAmbientMode a57 = null; isScreensaverEnabled a58 = null; setScreensaverEnabled a59 = null; areDreamsSupported a60 = null; setActiveDream a61 = null; setSystemDreamComponent a62 = null; setDreamOverlay a63 = null; isDreaming a64 = null; startDream a65 = null; stopDream a66 = null; getDreamComponents a67 = null; setDreamComponents a68 = null; getDefaultDreamComponent a69 = null; DREAM_META_DATA a70 = null; BIND_DREAM_SERVICE a71 = null; ACTION_DREAM_SETTINGS a72 = null; ACTION_DREAMING_STARTED a73 = null; ACTION_DREAMING_STOPPED a74 = null; SCREENSAVER_ENABLED a75 = null; SCREENSAVER_COMPONENTS a76 = null; SCREENSAVER_ACTIVATE_ON_DOCK a77 = null; SCREENSAVER_ACTIVATE_ON_SLEEP a78 = null; SCREENSAVER_DEFAULT_COMPONENT a79 = null; EXTRA_BURN_IN_PROTECTION a80 = null; EXTRA_LOWBIT_AMBIENT a81 = null; READ_DREAM_STATE a82 = null; WRITE_DREAM_STATE a83 = null; showClockAndComplications a84 = null; previewImage a85 = null; settingsActivity a86 = null; Dream a87 = null; Ambient a88 = null; Daydream a89 = null; ScreenSaver a90 = null; dream a91 = null; ambient a92 = null; screensaver a93 = null; daydream a94 = null; attach a95 = null; finish a96 = null; getWindow a97 = null; android a98 = null; androidx a99 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("DreamService", "null", "DreamOverlayService", "null", "AmbientLifecycleObserver", "null", "AmbientModeManager", "null", "DreamController", "null", "DreamManagerService", "null", "DreamBackend", "null", "DreamInfo", "null", "getDreamInfos", "null", "getActiveDream", "null", "null", "createOverlayConnection", "null", "DreamOverlayConnectionHandler", "null", "onExitRequested", "null", "onWakeUpComplete", "null", "requestExitDream", "null", "EXTRA_DREAM_OVERLAY_COMPONENT", "null", "DREAM_SERVICE", "null", "SERVICE_INTERFACE", "null", "isDreaming", "null", "startDream", "null", "stopDream", "null", "wakeUp", "null", "onWakeUp", "null", "setScreenBright", "null", "isScreenBright", "null", "AmbientTickEffect", "null", "withAmbientTick", "null", "rememberAmbientModeManager", "null", "LocalAmbientModeManager", "null", "currentAmbientMode", "null", "burnInProtectionRequired", "null", "deviceHasLowBitAmbient", "null", "EXTRA_BURN_IN_PROTECTION", "null", "EXTRA_LOWBIT_AMBIENT", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "getWindow", "null", "null", "null", "boolean", "true"),
            keywords("DreamService a0 = null; DreamOverlayService a1 = null; AmbientLifecycleObserver a2 = null; AmbientModeManager a3 = null; DreamController a4 = null; DreamManagerService a5 = null; DreamBackend a6 = null; DreamInfo a7 = null; getDreamInfos a8 = null; getActiveDream a9 = null; setDebug a10 = null; createOverlayConnection a11 = null; DreamOverlayConnectionHandler a12 = null; onExitRequested a13 = null; onWakeUpComplete a14 = null; requestExitDream a15 = null; EXTRA_DREAM_OVERLAY_COMPONENT a16 = null; DREAM_SERVICE a17 = null; SERVICE_INTERFACE a18 = null; isDreaming a19 = null; startDream a20 = null; stopDream a21 = null; wakeUp a22 = null; onWakeUp a23 = null; setScreenBright a24 = null; isScreenBright a25 = null; AmbientTickEffect a26 = null; withAmbientTick a27 = null; rememberAmbientModeManager a28 = null; LocalAmbientModeManager a29 = null; currentAmbientMode a30 = null; burnInProtectionRequired a31 = null; deviceHasLowBitAmbient a32 = null; EXTRA_BURN_IN_PROTECTION a33 = null; EXTRA_LOWBIT_AMBIENT a34 = null; Dream a35 = null; Ambient a36 = null; Daydream a37 = null; ScreenSaver a38 = null; dream a39 = null; ambient a40 = null; screensaver a41 = null; daydream a42 = null; attach a43 = null; finish a44 = null; getWindow a45 = null; android a46 = null; androidx a47 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("DreamService a0 = null; DreamOverlayService a1 = null; AmbientLifecycleObserver a2 = null; AmbientModeManager a3 = null; DreamController a4 = null; DreamManagerService a5 = null; DreamBackend a6 = null; DreamInfo a7 = null; getDreamInfos a8 = null; getActiveDream a9 = null; setDebug a10 = null; createOverlayConnection a11 = null; DreamOverlayConnectionHandler a12 = null; onExitRequested a13 = null; onWakeUpComplete a14 = null; requestExitDream a15 = null; EXTRA_DREAM_OVERLAY_COMPONENT a16 = null; DREAM_SERVICE a17 = null; SERVICE_INTERFACE a18 = null; isDreaming a19 = null; startDream a20 = null; stopDream a21 = null; wakeUp a22 = null; onWakeUp a23 = null; setScreenBright a24 = null; isScreenBright a25 = null; AmbientTickEffect a26 = null; withAmbientTick a27 = null; rememberAmbientModeManager a28 = null; LocalAmbientModeManager a29 = null; currentAmbientMode a30 = null; burnInProtectionRequired a31 = null; deviceHasLowBitAmbient a32 = null; EXTRA_BURN_IN_PROTECTION a33 = null; EXTRA_LOWBIT_AMBIENT a34 = null; Dream a35 = null; Ambient a36 = null; Daydream a37 = null; ScreenSaver a38 = null; dream a39 = null; ambient a40 = null; screensaver a41 = null; daydream a42 = null; attach a43 = null; finish a44 = null; getWindow a45 = null; android a46 = null; androidx a47 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "DreamService", "null", "val", "DreamManager", "null", "val", "DreamOverlayService", "null", "val", "IDreamManager", "null", "val", "IDreamOverlay", "null", "val", "IDreamOverlayCallback", "null", "val", "IDreamOverlayClient", "null", "val", "IDreamOverlayClientCallback", "null", "val", "AmbientModeSupport", "null", "val", "AmbientController", "null", "val", "AmbientCallback", "null", "val", "AmbientCallbackProvider", "null", "val", "AmbientLifecycleObserver", "null", "val", "AmbientLifecycleCallback", "null", "val", "AmbientDetails", "null", "val", "AmbientMode", "null", "val", "AmbientModeManager", "null", "val", "LocalAmbientModeManager", "null", "val", "WearableActivity", "null", "val", "AmbientDisplayConfiguration", "null", "val", "onDreamingStarted", "null", "val", "onDreamingStopped", "null", "val", "onWakeUp", "null", "val", "wakeUp", "null", "val", "setInteractive", "null", "val", "isInteractive", "null", "val", "setFullscreen", "null", "val", "isFullscreen", "null", "val", "setScreenBright", "null", "val", "isScreenBright", "null", "val", "onAttachedToWindow", "null", "val", "onDetachedFromWindow", "null", "val", "setContentView", "null", "val", "null", "val", "null", "val", "null", "val", "onEnterAmbient", "null", "val", "onExitAmbient", "null", "val", "onUpdateAmbient", "null", "val", "isAmbient", "null", "val", "setAmbientEnabled", "null", "val", "getAmbientCallback", "null", "val", "attachAmbientSupport", "null", "val", "setAmbientOffloadEnabled", "null", "val", "setAutoResumeEnabled", "null", "val", "burnInProtectionRequired", "null", "val", "deviceHasLowBitAmbient", "null", "val", "getBurnInProtectionRequired", "null", "val", "getDeviceHasLowBitAmbient", "null", "val", "currentAmbientMode", "null", "val", "rememberAmbientModeManager", "null", "val", "AmbientTickEffect", "null", "val", "withAmbientTick", "null", "val", "isLowBitAmbientSupported", "null", "val", "isBurnInProtectionRequired", "null", "val", "onAmbientModeChanged", "null", "val", "getAmbientController", "null", "val", "isInAmbientMode", "null", "val", "isScreensaverEnabled", "null", "val", "setScreensaverEnabled", "null", "val", "areDreamsSupported", "null", "val", "setActiveDream", "null", "val", "setSystemDreamComponent", "null", "val", "setDreamOverlay", "null", "val", "isDreaming", "null", "val", "startDream", "null", "val", "stopDream", "null", "val", "getDreamComponents", "null", "val", "setDreamComponents", "null", "val", "getDefaultDreamComponent", "null", "val", "DREAM_META_DATA", "null", "val", "BIND_DREAM_SERVICE", "null", "val", "ACTION_DREAM_SETTINGS", "null", "val", "ACTION_DREAMING_STARTED", "null", "val", "ACTION_DREAMING_STOPPED", "null", "val", "SCREENSAVER_ENABLED", "null", "val", "SCREENSAVER_COMPONENTS", "null", "val", "SCREENSAVER_ACTIVATE_ON_DOCK", "null", "val", "SCREENSAVER_ACTIVATE_ON_SLEEP", "null", "val", "SCREENSAVER_DEFAULT_COMPONENT", "null", "val", "EXTRA_BURN_IN_PROTECTION", "null", "val", "EXTRA_LOWBIT_AMBIENT", "null", "val", "READ_DREAM_STATE", "null", "val", "WRITE_DREAM_STATE", "null", "val", "showClockAndComplications", "null", "val", "previewImage", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "getWindow", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: DreamService = null; val a1: DreamManager = null; val a2: DreamOverlayService = null; val a3: IDreamManager = null; val a4: IDreamOverlay = null; val a5: IDreamOverlayCallback = null; val a6: IDreamOverlayClient = null; val a7: IDreamOverlayClientCallback = null; val a8: AmbientModeSupport = null; val a9: AmbientController = null; val a10: AmbientCallback = null; val a11: AmbientCallbackProvider = null; val a12: AmbientLifecycleObserver = null; val a13: AmbientLifecycleCallback = null; val a14: AmbientDetails = null; val a15: AmbientMode = null; val a16: AmbientModeManager = null; val a17: LocalAmbientModeManager = null; val a18: WearableActivity = null; val a19: AmbientDisplayConfiguration = null; val a20: onDreamingStarted = null; val a21: onDreamingStopped = null; val a22: onWakeUp = null; val a23: wakeUp = null; val a24: setInteractive = null; val a25: isInteractive = null; val a26: setFullscreen = null; val a27: isFullscreen = null; val a28: setScreenBright = null; val a29: isScreenBright = null; val a30: onAttachedToWindow = null; val a31: onDetachedFromWindow = null; val a32: setContentView = null; val a33: addContentView = null; val a34: findViewById = null; val a35: requireViewById = null; val a36: onEnterAmbient = null; val a37: onExitAmbient = null; val a38: onUpdateAmbient = null; val a39: isAmbient = null; val a40: setAmbientEnabled = null; val a41: getAmbientCallback = null; val a42: attachAmbientSupport = null; val a43: setAmbientOffloadEnabled = null; val a44: setAutoResumeEnabled = null; val a45: burnInProtectionRequired = null; val a46: deviceHasLowBitAmbient = null; val a47: getBurnInProtectionRequired = null; val a48: getDeviceHasLowBitAmbient = null; val a49: currentAmbientMode = null; val a50: rememberAmbientModeManager = null; val a51: AmbientTickEffect = null; val a52: withAmbientTick = null; val a53: isLowBitAmbientSupported = null; val a54: isBurnInProtectionRequired = null; val a55: onAmbientModeChanged = null; val a56: getAmbientController = null; val a57: isInAmbientMode = null; val a58: isScreensaverEnabled = null; val a59: setScreensaverEnabled = null; val a60: areDreamsSupported = null; val a61: setActiveDream = null; val a62: setSystemDreamComponent = null; val a63: setDreamOverlay = null; val a64: isDreaming = null; val a65: startDream = null; val a66: stopDream = null; val a67: getDreamComponents = null; val a68: setDreamComponents = null; val a69: getDefaultDreamComponent = null; val a70: DREAM_META_DATA = null; val a71: BIND_DREAM_SERVICE = null; val a72: ACTION_DREAM_SETTINGS = null; val a73: ACTION_DREAMING_STARTED = null; val a74: ACTION_DREAMING_STOPPED = null; val a75: SCREENSAVER_ENABLED = null; val a76: SCREENSAVER_COMPONENTS = null; val a77: SCREENSAVER_ACTIVATE_ON_DOCK = null; val a78: SCREENSAVER_ACTIVATE_ON_SLEEP = null; val a79: SCREENSAVER_DEFAULT_COMPONENT = null; val a80: EXTRA_BURN_IN_PROTECTION = null; val a81: EXTRA_LOWBIT_AMBIENT = null; val a82: READ_DREAM_STATE = null; val a83: WRITE_DREAM_STATE = null; val a84: showClockAndComplications = null; val a85: previewImage = null; val a86: settingsActivity = null; val a87: Dream = null; val a88: Ambient = null; val a89: Daydream = null; val a90: ScreenSaver = null; val a91: dream = null; val a92: ambient = null; val a93: screensaver = null; val a94: daydream = null; val a95: attach = null; val a96: finish = null; val a97: getWindow = null; val a98: android = null; val a99: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: DreamService = null; val a1: DreamManager = null; val a2: DreamOverlayService = null; val a3: IDreamManager = null; val a4: IDreamOverlay = null; val a5: IDreamOverlayCallback = null; val a6: IDreamOverlayClient = null; val a7: IDreamOverlayClientCallback = null; val a8: AmbientModeSupport = null; val a9: AmbientController = null; val a10: AmbientCallback = null; val a11: AmbientCallbackProvider = null; val a12: AmbientLifecycleObserver = null; val a13: AmbientLifecycleCallback = null; val a14: AmbientDetails = null; val a15: AmbientMode = null; val a16: AmbientModeManager = null; val a17: LocalAmbientModeManager = null; val a18: WearableActivity = null; val a19: AmbientDisplayConfiguration = null; val a20: onDreamingStarted = null; val a21: onDreamingStopped = null; val a22: onWakeUp = null; val a23: wakeUp = null; val a24: setInteractive = null; val a25: isInteractive = null; val a26: setFullscreen = null; val a27: isFullscreen = null; val a28: setScreenBright = null; val a29: isScreenBright = null; val a30: onAttachedToWindow = null; val a31: onDetachedFromWindow = null; val a32: setContentView = null; val a33: addContentView = null; val a34: findViewById = null; val a35: requireViewById = null; val a36: onEnterAmbient = null; val a37: onExitAmbient = null; val a38: onUpdateAmbient = null; val a39: isAmbient = null; val a40: setAmbientEnabled = null; val a41: getAmbientCallback = null; val a42: attachAmbientSupport = null; val a43: setAmbientOffloadEnabled = null; val a44: setAutoResumeEnabled = null; val a45: burnInProtectionRequired = null; val a46: deviceHasLowBitAmbient = null; val a47: getBurnInProtectionRequired = null; val a48: getDeviceHasLowBitAmbient = null; val a49: currentAmbientMode = null; val a50: rememberAmbientModeManager = null; val a51: AmbientTickEffect = null; val a52: withAmbientTick = null; val a53: isLowBitAmbientSupported = null; val a54: isBurnInProtectionRequired = null; val a55: onAmbientModeChanged = null; val a56: getAmbientController = null; val a57: isInAmbientMode = null; val a58: isScreensaverEnabled = null; val a59: setScreensaverEnabled = null; val a60: areDreamsSupported = null; val a61: setActiveDream = null; val a62: setSystemDreamComponent = null; val a63: setDreamOverlay = null; val a64: isDreaming = null; val a65: startDream = null; val a66: stopDream = null; val a67: getDreamComponents = null; val a68: setDreamComponents = null; val a69: getDefaultDreamComponent = null; val a70: DREAM_META_DATA = null; val a71: BIND_DREAM_SERVICE = null; val a72: ACTION_DREAM_SETTINGS = null; val a73: ACTION_DREAMING_STARTED = null; val a74: ACTION_DREAMING_STOPPED = null; val a75: SCREENSAVER_ENABLED = null; val a76: SCREENSAVER_COMPONENTS = null; val a77: SCREENSAVER_ACTIVATE_ON_DOCK = null; val a78: SCREENSAVER_ACTIVATE_ON_SLEEP = null; val a79: SCREENSAVER_DEFAULT_COMPONENT = null; val a80: EXTRA_BURN_IN_PROTECTION = null; val a81: EXTRA_LOWBIT_AMBIENT = null; val a82: READ_DREAM_STATE = null; val a83: WRITE_DREAM_STATE = null; val a84: showClockAndComplications = null; val a85: previewImage = null; val a86: settingsActivity = null; val a87: Dream = null; val a88: Ambient = null; val a89: Daydream = null; val a90: ScreenSaver = null; val a91: dream = null; val a92: ambient = null; val a93: screensaver = null; val a94: daydream = null; val a95: attach = null; val a96: finish = null; val a97: getWindow = null; val a98: android = null; val a99: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "DreamService", "null", "val", "DreamOverlayService", "null", "val", "AmbientLifecycleObserver", "null", "val", "AmbientModeManager", "null", "val", "DreamController", "null", "val", "DreamManagerService", "null", "val", "DreamBackend", "null", "val", "DreamInfo", "null", "val", "getDreamInfos", "null", "val", "getActiveDream", "null", "val", "null", "val", "createOverlayConnection", "null", "val", "DreamOverlayConnectionHandler", "null", "val", "onExitRequested", "null", "val", "onWakeUpComplete", "null", "val", "requestExitDream", "null", "val", "EXTRA_DREAM_OVERLAY_COMPONENT", "null", "val", "DREAM_SERVICE", "null", "val", "SERVICE_INTERFACE", "null", "val", "isDreaming", "null", "val", "startDream", "null", "val", "stopDream", "null", "val", "wakeUp", "null", "val", "onWakeUp", "null", "val", "setScreenBright", "null", "val", "isScreenBright", "null", "val", "AmbientTickEffect", "null", "val", "withAmbientTick", "null", "val", "rememberAmbientModeManager", "null", "val", "LocalAmbientModeManager", "null", "val", "currentAmbientMode", "null", "val", "burnInProtectionRequired", "null", "val", "deviceHasLowBitAmbient", "null", "val", "EXTRA_BURN_IN_PROTECTION", "null", "val", "EXTRA_LOWBIT_AMBIENT", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "getWindow", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: DreamService = null; val a1: DreamOverlayService = null; val a2: AmbientLifecycleObserver = null; val a3: AmbientModeManager = null; val a4: DreamController = null; val a5: DreamManagerService = null; val a6: DreamBackend = null; val a7: DreamInfo = null; val a8: getDreamInfos = null; val a9: getActiveDream = null; val a10: setDebug = null; val a11: createOverlayConnection = null; val a12: DreamOverlayConnectionHandler = null; val a13: onExitRequested = null; val a14: onWakeUpComplete = null; val a15: requestExitDream = null; val a16: EXTRA_DREAM_OVERLAY_COMPONENT = null; val a17: DREAM_SERVICE = null; val a18: SERVICE_INTERFACE = null; val a19: isDreaming = null; val a20: startDream = null; val a21: stopDream = null; val a22: wakeUp = null; val a23: onWakeUp = null; val a24: setScreenBright = null; val a25: isScreenBright = null; val a26: AmbientTickEffect = null; val a27: withAmbientTick = null; val a28: rememberAmbientModeManager = null; val a29: LocalAmbientModeManager = null; val a30: currentAmbientMode = null; val a31: burnInProtectionRequired = null; val a32: deviceHasLowBitAmbient = null; val a33: EXTRA_BURN_IN_PROTECTION = null; val a34: EXTRA_LOWBIT_AMBIENT = null; val a35: Dream = null; val a36: Ambient = null; val a37: Daydream = null; val a38: ScreenSaver = null; val a39: dream = null; val a40: ambient = null; val a41: screensaver = null; val a42: daydream = null; val a43: attach = null; val a44: finish = null; val a45: getWindow = null; val a46: android = null; val a47: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: DreamService = null; val a1: DreamOverlayService = null; val a2: AmbientLifecycleObserver = null; val a3: AmbientModeManager = null; val a4: DreamController = null; val a5: DreamManagerService = null; val a6: DreamBackend = null; val a7: DreamInfo = null; val a8: getDreamInfos = null; val a9: getActiveDream = null; val a10: setDebug = null; val a11: createOverlayConnection = null; val a12: DreamOverlayConnectionHandler = null; val a13: onExitRequested = null; val a14: onWakeUpComplete = null; val a15: requestExitDream = null; val a16: EXTRA_DREAM_OVERLAY_COMPONENT = null; val a17: DREAM_SERVICE = null; val a18: SERVICE_INTERFACE = null; val a19: isDreaming = null; val a20: startDream = null; val a21: stopDream = null; val a22: wakeUp = null; val a23: onWakeUp = null; val a24: setScreenBright = null; val a25: isScreenBright = null; val a26: AmbientTickEffect = null; val a27: withAmbientTick = null; val a28: rememberAmbientModeManager = null; val a29: LocalAmbientModeManager = null; val a30: currentAmbientMode = null; val a31: burnInProtectionRequired = null; val a32: deviceHasLowBitAmbient = null; val a33: EXTRA_BURN_IN_PROTECTION = null; val a34: EXTRA_LOWBIT_AMBIENT = null; val a35: Dream = null; val a36: Ambient = null; val a37: Daydream = null; val a38: ScreenSaver = null; val a39: dream = null; val a40: ambient = null; val a41: screensaver = null; val a42: daydream = null; val a43: attach = null; val a44: finish = null; val a45: getWindow = null; val a46: android = null; val a47: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun dream378JsSwiftGroovyObjc() {
        // v0.1.378 dream audit: JS WakeLockSentinel dyes as before and DreamService stays plain, Swift ScreenSaverView stays plain, Groovy DreamService, ObjC ScreenSaverView stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "WakeLockSentinel", "const", "WakeLock", "const", "wakeLock", "const", "onrelease", "const", "released", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = WakeLockSentinel; const a1 = WakeLock; const a2 = wakeLock; const a3 = onrelease; const a4 = released; const a5 = DreamService; const a6 = ScreenSaver; const a7 = screensaver; const a8 = ambient; const a9 = dream; const a10 = window; const a11 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = WakeLockSentinel; const a1 = WakeLock; const a2 = wakeLock; const a3 = onrelease; const a4 = released; const a5 = DreamService; const a6 = ScreenSaver; const a7 = screensaver; const a8 = ambient; const a9 = dream; const a10 = window; const a11 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "WakeLockSentinel", "const", "WakeLock", "const", "wakeLock", "const", "onrelease", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = WakeLockSentinel; const a1 = WakeLock; const a2 = wakeLock; const a3 = onrelease; const a4 = DreamService; const a5 = screensaver; const a6 = ambient; const a7 = dream; const a8 = window; const a9 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = WakeLockSentinel; const a1 = WakeLock; const a2 = wakeLock; const a3 = onrelease; const a4 = DreamService; const a5 = screensaver; const a6 = ambient; const a7 = dream; const a8 = window; const a9 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "WakeLockSentinel", "let", "WakeLock", "let", "wakeLock", "let", "onrelease", "let", "released", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: WakeLockSentinel = x; let a1: WakeLock = x; let a2: wakeLock = x; let a3: onrelease = x; let a4: released = x; let a5: DreamService = x; let a6: ScreenSaver = x; let a7: screensaver = x; let a8: ambient = x; let a9: dream = x; let a10: window = x; let a11: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: WakeLockSentinel = x; let a1: WakeLock = x; let a2: wakeLock = x; let a3: onrelease = x; let a4: released = x; let a5: DreamService = x; let a6: ScreenSaver = x; let a7: screensaver = x; let a8: ambient = x; let a9: dream = x; let a10: window = x; let a11: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "WakeLockSentinel", "let", "WakeLock", "let", "wakeLock", "let", "onrelease", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: WakeLockSentinel = x; let a1: WakeLock = x; let a2: wakeLock = x; let a3: onrelease = x; let a4: DreamService = x; let a5: screensaver = x; let a6: ambient = x; let a7: dream = x; let a8: window = x; let a9: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: WakeLockSentinel = x; let a1: WakeLock = x; let a2: wakeLock = x; let a3: onrelease = x; let a4: DreamService = x; let a5: screensaver = x; let a6: ambient = x; let a7: dream = x; let a8: window = x; let a9: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: ScreenSaverView = x; var a1: ScreenSaverDefaults = x; var a2: animateOneFrame = x; var a3: hasConfigureSheet = x; var a4: configureSheet = x; var a5: animationTimeInterval = x; var a6: startAnimation = x; var a7: stopAnimation = x; var a8: isPreview = x; var a9: DreamService = x; var a10: screensaver = x; var a11: ambient = x; var a12: dream = x; var a13: uikit = x; var a14: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ScreenSaverView = x; var a1: ScreenSaverDefaults = x; var a2: animateOneFrame = x; var a3: hasConfigureSheet = x; var a4: configureSheet = x; var a5: animationTimeInterval = x; var a6: startAnimation = x; var a7: stopAnimation = x; var a8: isPreview = x; var a9: DreamService = x; var a10: screensaver = x; var a11: ambient = x; var a12: dream = x; var a13: uikit = x; var a14: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: ScreenSaverView = x; var a1: ScreenSaverDefaults = x; var a2: animateOneFrame = x; var a3: hasConfigureSheet = x; var a4: configureSheet = x; var a5: DreamService = x; var a6: screensaver = x; var a7: ambient = x; var a8: dream = x; var a9: uikit = x; var a10: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ScreenSaverView = x; var a1: ScreenSaverDefaults = x; var a2: animateOneFrame = x; var a3: hasConfigureSheet = x; var a4: configureSheet = x; var a5: DreamService = x; var a6: screensaver = x; var a7: ambient = x; var a8: dream = x; var a9: uikit = x; var a10: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("DreamService", "null", "DreamManager", "null", "DreamOverlayService", "null", "IDreamManager", "null", "IDreamOverlay", "null", "IDreamOverlayCallback", "null", "IDreamOverlayClient", "null", "IDreamOverlayClientCallback", "null", "AmbientModeSupport", "null", "AmbientController", "null", "AmbientCallback", "null", "AmbientCallbackProvider", "null", "AmbientLifecycleObserver", "null", "AmbientLifecycleCallback", "null", "AmbientDetails", "null", "AmbientMode", "null", "AmbientModeManager", "null", "LocalAmbientModeManager", "null", "WearableActivity", "null", "AmbientDisplayConfiguration", "null", "onDreamingStarted", "null", "onDreamingStopped", "null", "onWakeUp", "null", "wakeUp", "null", "setInteractive", "null", "isInteractive", "null", "setFullscreen", "null", "isFullscreen", "null", "setScreenBright", "null", "isScreenBright", "null", "onAttachedToWindow", "null", "onDetachedFromWindow", "null", "setContentView", "null", "null", "null", "null", "onEnterAmbient", "null", "onExitAmbient", "null", "onUpdateAmbient", "null", "isAmbient", "null", "setAmbientEnabled", "null", "getAmbientCallback", "null", "attachAmbientSupport", "null", "setAmbientOffloadEnabled", "null", "setAutoResumeEnabled", "null", "burnInProtectionRequired", "null", "deviceHasLowBitAmbient", "null", "getBurnInProtectionRequired", "null", "getDeviceHasLowBitAmbient", "null", "currentAmbientMode", "null", "rememberAmbientModeManager", "null", "AmbientTickEffect", "null", "withAmbientTick", "null", "isLowBitAmbientSupported", "null", "isBurnInProtectionRequired", "null", "onAmbientModeChanged", "null", "getAmbientController", "null", "isInAmbientMode", "null", "isScreensaverEnabled", "null", "setScreensaverEnabled", "null", "areDreamsSupported", "null", "setActiveDream", "null", "setSystemDreamComponent", "null", "setDreamOverlay", "null", "isDreaming", "null", "startDream", "null", "stopDream", "null", "getDreamComponents", "null", "setDreamComponents", "null", "getDefaultDreamComponent", "null", "DREAM_META_DATA", "null", "BIND_DREAM_SERVICE", "null", "ACTION_DREAM_SETTINGS", "null", "ACTION_DREAMING_STARTED", "null", "ACTION_DREAMING_STOPPED", "null", "SCREENSAVER_ENABLED", "null", "SCREENSAVER_COMPONENTS", "null", "SCREENSAVER_ACTIVATE_ON_DOCK", "null", "SCREENSAVER_ACTIVATE_ON_SLEEP", "null", "SCREENSAVER_DEFAULT_COMPONENT", "null", "EXTRA_BURN_IN_PROTECTION", "null", "EXTRA_LOWBIT_AMBIENT", "null", "READ_DREAM_STATE", "null", "WRITE_DREAM_STATE", "null", "showClockAndComplications", "null", "previewImage", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "getWindow", "null", "null", "null", "def", "true"),
            keywords("DreamService a0 = null; DreamManager a1 = null; DreamOverlayService a2 = null; IDreamManager a3 = null; IDreamOverlay a4 = null; IDreamOverlayCallback a5 = null; IDreamOverlayClient a6 = null; IDreamOverlayClientCallback a7 = null; AmbientModeSupport a8 = null; AmbientController a9 = null; AmbientCallback a10 = null; AmbientCallbackProvider a11 = null; AmbientLifecycleObserver a12 = null; AmbientLifecycleCallback a13 = null; AmbientDetails a14 = null; AmbientMode a15 = null; AmbientModeManager a16 = null; LocalAmbientModeManager a17 = null; WearableActivity a18 = null; AmbientDisplayConfiguration a19 = null; onDreamingStarted a20 = null; onDreamingStopped a21 = null; onWakeUp a22 = null; wakeUp a23 = null; setInteractive a24 = null; isInteractive a25 = null; setFullscreen a26 = null; isFullscreen a27 = null; setScreenBright a28 = null; isScreenBright a29 = null; onAttachedToWindow a30 = null; onDetachedFromWindow a31 = null; setContentView a32 = null; addContentView a33 = null; findViewById a34 = null; requireViewById a35 = null; onEnterAmbient a36 = null; onExitAmbient a37 = null; onUpdateAmbient a38 = null; isAmbient a39 = null; setAmbientEnabled a40 = null; getAmbientCallback a41 = null; attachAmbientSupport a42 = null; setAmbientOffloadEnabled a43 = null; setAutoResumeEnabled a44 = null; burnInProtectionRequired a45 = null; deviceHasLowBitAmbient a46 = null; getBurnInProtectionRequired a47 = null; getDeviceHasLowBitAmbient a48 = null; currentAmbientMode a49 = null; rememberAmbientModeManager a50 = null; AmbientTickEffect a51 = null; withAmbientTick a52 = null; isLowBitAmbientSupported a53 = null; isBurnInProtectionRequired a54 = null; onAmbientModeChanged a55 = null; getAmbientController a56 = null; isInAmbientMode a57 = null; isScreensaverEnabled a58 = null; setScreensaverEnabled a59 = null; areDreamsSupported a60 = null; setActiveDream a61 = null; setSystemDreamComponent a62 = null; setDreamOverlay a63 = null; isDreaming a64 = null; startDream a65 = null; stopDream a66 = null; getDreamComponents a67 = null; setDreamComponents a68 = null; getDefaultDreamComponent a69 = null; DREAM_META_DATA a70 = null; BIND_DREAM_SERVICE a71 = null; ACTION_DREAM_SETTINGS a72 = null; ACTION_DREAMING_STARTED a73 = null; ACTION_DREAMING_STOPPED a74 = null; SCREENSAVER_ENABLED a75 = null; SCREENSAVER_COMPONENTS a76 = null; SCREENSAVER_ACTIVATE_ON_DOCK a77 = null; SCREENSAVER_ACTIVATE_ON_SLEEP a78 = null; SCREENSAVER_DEFAULT_COMPONENT a79 = null; EXTRA_BURN_IN_PROTECTION a80 = null; EXTRA_LOWBIT_AMBIENT a81 = null; READ_DREAM_STATE a82 = null; WRITE_DREAM_STATE a83 = null; showClockAndComplications a84 = null; previewImage a85 = null; settingsActivity a86 = null; Dream a87 = null; Ambient a88 = null; Daydream a89 = null; ScreenSaver a90 = null; dream a91 = null; ambient a92 = null; screensaver a93 = null; daydream a94 = null; attach a95 = null; finish a96 = null; getWindow a97 = null; android a98 = null; androidx a99 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("DreamService a0 = null; DreamManager a1 = null; DreamOverlayService a2 = null; IDreamManager a3 = null; IDreamOverlay a4 = null; IDreamOverlayCallback a5 = null; IDreamOverlayClient a6 = null; IDreamOverlayClientCallback a7 = null; AmbientModeSupport a8 = null; AmbientController a9 = null; AmbientCallback a10 = null; AmbientCallbackProvider a11 = null; AmbientLifecycleObserver a12 = null; AmbientLifecycleCallback a13 = null; AmbientDetails a14 = null; AmbientMode a15 = null; AmbientModeManager a16 = null; LocalAmbientModeManager a17 = null; WearableActivity a18 = null; AmbientDisplayConfiguration a19 = null; onDreamingStarted a20 = null; onDreamingStopped a21 = null; onWakeUp a22 = null; wakeUp a23 = null; setInteractive a24 = null; isInteractive a25 = null; setFullscreen a26 = null; isFullscreen a27 = null; setScreenBright a28 = null; isScreenBright a29 = null; onAttachedToWindow a30 = null; onDetachedFromWindow a31 = null; setContentView a32 = null; addContentView a33 = null; findViewById a34 = null; requireViewById a35 = null; onEnterAmbient a36 = null; onExitAmbient a37 = null; onUpdateAmbient a38 = null; isAmbient a39 = null; setAmbientEnabled a40 = null; getAmbientCallback a41 = null; attachAmbientSupport a42 = null; setAmbientOffloadEnabled a43 = null; setAutoResumeEnabled a44 = null; burnInProtectionRequired a45 = null; deviceHasLowBitAmbient a46 = null; getBurnInProtectionRequired a47 = null; getDeviceHasLowBitAmbient a48 = null; currentAmbientMode a49 = null; rememberAmbientModeManager a50 = null; AmbientTickEffect a51 = null; withAmbientTick a52 = null; isLowBitAmbientSupported a53 = null; isBurnInProtectionRequired a54 = null; onAmbientModeChanged a55 = null; getAmbientController a56 = null; isInAmbientMode a57 = null; isScreensaverEnabled a58 = null; setScreensaverEnabled a59 = null; areDreamsSupported a60 = null; setActiveDream a61 = null; setSystemDreamComponent a62 = null; setDreamOverlay a63 = null; isDreaming a64 = null; startDream a65 = null; stopDream a66 = null; getDreamComponents a67 = null; setDreamComponents a68 = null; getDefaultDreamComponent a69 = null; DREAM_META_DATA a70 = null; BIND_DREAM_SERVICE a71 = null; ACTION_DREAM_SETTINGS a72 = null; ACTION_DREAMING_STARTED a73 = null; ACTION_DREAMING_STOPPED a74 = null; SCREENSAVER_ENABLED a75 = null; SCREENSAVER_COMPONENTS a76 = null; SCREENSAVER_ACTIVATE_ON_DOCK a77 = null; SCREENSAVER_ACTIVATE_ON_SLEEP a78 = null; SCREENSAVER_DEFAULT_COMPONENT a79 = null; EXTRA_BURN_IN_PROTECTION a80 = null; EXTRA_LOWBIT_AMBIENT a81 = null; READ_DREAM_STATE a82 = null; WRITE_DREAM_STATE a83 = null; showClockAndComplications a84 = null; previewImage a85 = null; settingsActivity a86 = null; Dream a87 = null; Ambient a88 = null; Daydream a89 = null; ScreenSaver a90 = null; dream a91 = null; ambient a92 = null; screensaver a93 = null; daydream a94 = null; attach a95 = null; finish a96 = null; getWindow a97 = null; android a98 = null; androidx a99 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("DreamService", "null", "DreamOverlayService", "null", "AmbientLifecycleObserver", "null", "AmbientModeManager", "null", "DreamController", "null", "DreamManagerService", "null", "DreamBackend", "null", "DreamInfo", "null", "getDreamInfos", "null", "getActiveDream", "null", "null", "createOverlayConnection", "null", "DreamOverlayConnectionHandler", "null", "onExitRequested", "null", "onWakeUpComplete", "null", "requestExitDream", "null", "EXTRA_DREAM_OVERLAY_COMPONENT", "null", "DREAM_SERVICE", "null", "SERVICE_INTERFACE", "null", "isDreaming", "null", "startDream", "null", "stopDream", "null", "wakeUp", "null", "onWakeUp", "null", "setScreenBright", "null", "isScreenBright", "null", "AmbientTickEffect", "null", "withAmbientTick", "null", "rememberAmbientModeManager", "null", "LocalAmbientModeManager", "null", "currentAmbientMode", "null", "burnInProtectionRequired", "null", "deviceHasLowBitAmbient", "null", "EXTRA_BURN_IN_PROTECTION", "null", "EXTRA_LOWBIT_AMBIENT", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "getWindow", "null", "null", "null", "def", "true"),
            keywords("DreamService a0 = null; DreamOverlayService a1 = null; AmbientLifecycleObserver a2 = null; AmbientModeManager a3 = null; DreamController a4 = null; DreamManagerService a5 = null; DreamBackend a6 = null; DreamInfo a7 = null; getDreamInfos a8 = null; getActiveDream a9 = null; setDebug a10 = null; createOverlayConnection a11 = null; DreamOverlayConnectionHandler a12 = null; onExitRequested a13 = null; onWakeUpComplete a14 = null; requestExitDream a15 = null; EXTRA_DREAM_OVERLAY_COMPONENT a16 = null; DREAM_SERVICE a17 = null; SERVICE_INTERFACE a18 = null; isDreaming a19 = null; startDream a20 = null; stopDream a21 = null; wakeUp a22 = null; onWakeUp a23 = null; setScreenBright a24 = null; isScreenBright a25 = null; AmbientTickEffect a26 = null; withAmbientTick a27 = null; rememberAmbientModeManager a28 = null; LocalAmbientModeManager a29 = null; currentAmbientMode a30 = null; burnInProtectionRequired a31 = null; deviceHasLowBitAmbient a32 = null; EXTRA_BURN_IN_PROTECTION a33 = null; EXTRA_LOWBIT_AMBIENT a34 = null; Dream a35 = null; Ambient a36 = null; Daydream a37 = null; ScreenSaver a38 = null; dream a39 = null; ambient a40 = null; screensaver a41 = null; daydream a42 = null; attach a43 = null; finish a44 = null; getWindow a45 = null; android a46 = null; androidx a47 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("DreamService a0 = null; DreamOverlayService a1 = null; AmbientLifecycleObserver a2 = null; AmbientModeManager a3 = null; DreamController a4 = null; DreamManagerService a5 = null; DreamBackend a6 = null; DreamInfo a7 = null; getDreamInfos a8 = null; getActiveDream a9 = null; setDebug a10 = null; createOverlayConnection a11 = null; DreamOverlayConnectionHandler a12 = null; onExitRequested a13 = null; onWakeUpComplete a14 = null; requestExitDream a15 = null; EXTRA_DREAM_OVERLAY_COMPONENT a16 = null; DREAM_SERVICE a17 = null; SERVICE_INTERFACE a18 = null; isDreaming a19 = null; startDream a20 = null; stopDream a21 = null; wakeUp a22 = null; onWakeUp a23 = null; setScreenBright a24 = null; isScreenBright a25 = null; AmbientTickEffect a26 = null; withAmbientTick a27 = null; rememberAmbientModeManager a28 = null; LocalAmbientModeManager a29 = null; currentAmbientMode a30 = null; burnInProtectionRequired a31 = null; deviceHasLowBitAmbient a32 = null; EXTRA_BURN_IN_PROTECTION a33 = null; EXTRA_LOWBIT_AMBIENT a34 = null; Dream a35 = null; Ambient a36 = null; Daydream a37 = null; ScreenSaver a38 = null; dream a39 = null; ambient a40 = null; screensaver a41 = null; daydream a42 = null; attach a43 = null; finish a44 = null; getWindow a45 = null; android a46 = null; androidx a47 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("ScreenSaverView *a0 = nil; ScreenSaverDefaults *a1 = nil; animateOneFrame *a2 = nil; hasConfigureSheet *a3 = nil; configureSheet *a4 = nil; animationTimeInterval *a5 = nil; DreamService *a6 = nil; ambient *a7 = nil; dream *a8 = nil; foundation *a9 = nil; screensaver *a10 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("ScreenSaverView *a0 = nil; ScreenSaverDefaults *a1 = nil; animateOneFrame *a2 = nil; hasConfigureSheet *a3 = nil; configureSheet *a4 = nil; animationTimeInterval *a5 = nil; DreamService *a6 = nil; ambient *a7 = nil; dream *a8 = nil; foundation *a9 = nil; screensaver *a10 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("ScreenSaverView *a0 = nil; ScreenSaverDefaults *a1 = nil; animateOneFrame *a2 = nil; configureSheet *a3 = nil; DreamService *a4 = nil; ambient *a5 = nil; dream *a6 = nil; foundation *a7 = nil; screensaver *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("ScreenSaverView *a0 = nil; ScreenSaverDefaults *a1 = nil; animateOneFrame *a2 = nil; configureSheet *a3 = nil; DreamService *a4 = nil; ambient *a5 = nil; dream *a6 = nil; foundation *a7 = nil; screensaver *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun dream378DartCsHtmlPythonConfirm() {
        // v0.1.378 dream audit: Dart DreamService stays plain and WakelockPlus dyes as before, C# SystemParametersInfo stays plain; HTML data-dream and lang dye as before, Python DreamService stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "WakelockPlus", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: WakelockPlus = x; var a1: WakeLockSentinel = x; var a2: DreamService = x; var a3: ScreenSaver = x; var a4: screensaver = x; var a5: ambient = x; var a6: dream = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WakelockPlus = x; var a1: WakeLockSentinel = x; var a2: DreamService = x; var a3: ScreenSaver = x; var a4: screensaver = x; var a5: ambient = x; var a6: dream = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "WakelockPlus", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: WakelockPlus = x; var a1: WakeLockSentinel = x; var a2: DreamService = x; var a3: screensaver = x; var a4: ambient = x; var a5: dream = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WakelockPlus = x; var a1: WakeLockSentinel = x; var a2: DreamService = x; var a3: screensaver = x; var a4: ambient = x; var a5: dream = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("SystemParametersInfo a0 = null; SPI_GETSCREENSAVEACTIVE a1 = null; SPI_GETSCREENSAVETIMEOUT a2 = null; SPI_GETSCREENSAVERRUNNING a3 = null; SPI_SETSCREENSAVEACTIVE a4 = null; SPI_SETSCREENSAVETIMEOUT a5 = null; SPI_SETSCREENSAVESECURE a6 = null; DreamService a7 = null; ScreenSaver a8 = null; screensaver a9 = null; ambient a10 = null; dream a11 = null; windows a12 = null; system a13 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("SystemParametersInfo a0 = null; SPI_GETSCREENSAVEACTIVE a1 = null; SPI_GETSCREENSAVETIMEOUT a2 = null; SPI_GETSCREENSAVERRUNNING a3 = null; SPI_SETSCREENSAVEACTIVE a4 = null; SPI_SETSCREENSAVETIMEOUT a5 = null; SPI_SETSCREENSAVESECURE a6 = null; DreamService a7 = null; ScreenSaver a8 = null; screensaver a9 = null; ambient a10 = null; dream a11 = null; windows a12 = null; system a13 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("SystemParametersInfo a0 = null; SPI_GETSCREENSAVEACTIVE a1 = null; SPI_SETSCREENSAVETIMEOUT a2 = null; DreamService a3 = null; ScreenSaver a4 = null; screensaver a5 = null; ambient a6 = null; dream a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("SystemParametersInfo a0 = null; SPI_GETSCREENSAVEACTIVE a1 = null; SPI_SETSCREENSAVETIMEOUT a2 = null; DreamService a3 = null; ScreenSaver a4 = null; screensaver a5 = null; ambient a6 = null; dream a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-dream", "lang", "</div", "<script", "</script"),
            keywords("<div data-dream=\"app\" lang=\"en\"></div><script>const a = dream;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-dream=\"app\" lang=\"en\"></div><script>const a = dream;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-dream", "lang", "</div", "<script", "</script"),
            keywords("<div data-dream=\"app\" lang=\"en\"></div><script>const a = dream;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-dream=\"app\" lang=\"en\"></div><script>const a = dream;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = DreamService\nb = ScreenSaverView\nc = XScreenSaverQueryInfo\nd = XScreenSaverInfo\ne = dream\nf = ambient\ng = screensaver\nh = Tk\ni = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = DreamService\nb = ScreenSaverView\nc = XScreenSaverQueryInfo\nd = XScreenSaverInfo\ne = dream\nf = ambient\ng = screensaver\nh = Tk\ni = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = DreamService\nb = ScreenSaverView\nc = XScreenSaverQueryInfo\nd = XScreenSaverInfo\ne = dream\nf = ambient\ng = screensaver\nh = Tk\ni = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = DreamService\nb = ScreenSaverView\nc = XScreenSaverQueryInfo\nd = XScreenSaverInfo\ne = dream\nf = ambient\ng = screensaver\nh = Tk\ni = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: DreamService = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: DreamService = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 378\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 378\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 378\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 378\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = DreamService\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = DreamService\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 378; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 378; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 378\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 378\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 378\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 378\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 378; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 378; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 378; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 378; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: DreamService = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: DreamService = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 378\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 378\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 378\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 378\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = DreamService\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = DreamService\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 378; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 378; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 378\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 378\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 378\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 378\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 378; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 378; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 378; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 378; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("DevicePolicyManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("DevicePolicyManager true", SyntaxLanguage.PLAIN)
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
            keywords("DevicePolicyManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("DevicePolicyManager true", SyntaxLanguage.PLAIN)
        )
    }
}
