package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageBaselineTest: baseline profile audit tests
 * in v0.1.417 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageBaselineTest {

    @Test
    fun baseline417KotlinJavaScala() {
        // v0.1.417 baseline profile audit: Kotlin MacrobenchmarkRule and collectBaselineProfile, Java measureRepeated, Scala MacrobenchmarkRule, BaselineProfileRule dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "BaselineProfileRule", "val", "CompilationMode", "val", "StartupMode", "val", "FrameTimingMetric", "val", "MemoryUsageMetric", "val", "PowerMetric", "val", "TraceSectionMetric", "val", "ProfileInstaller", "val", "ProfileVerifier", "val", "MacrobenchmarkScope", "val", "StartupTimingMetric", "val", "FullyDrawnReporter", "val", "writeProfile", "val", "reportFullyDrawn", "val", "MacrobenchmarkRule", "val", "BenchmarkRule", "val", "BenchmarkState", "val", "BaselineProfileMode", "val", "CompilationStatus", "val", "PerfettoTrace", "val", "PerfettoTraceProcessor", "val", "UiDevice", "val", "UiObject", "val", "UiObject2", "val", "UiSelector", "val", "BySelector", "val", "Until", "val", "Configurator", "val", "UiWatcher", "val", "UiScrollable", "val", "UiCollection", "val", "UiObjectNotFoundException", "val", "PowerCategory", "val", "FrameOverrunMetric", "val", "UseIfAvailable", "val", "collectBaselineProfile", "val", "measureRepeated", "val", "measureRepeatedSync", "val", "keepRunning", "val", "waitForIdle", "val", "startActivityAndWait", "val", "pressHome", "val", "pressBack", "val", "pressRecentApps", "val", "killProcess", "val", "isProfileCompiled", "val", "getCompilationStatusAsync", "val", "includeInStartupProfile", "val", "warmupIterations", "val", "stableIterations", "val", "maxIterations", "val", "outputFilePrefix", "val", "filterPredicate", "val", "baselineProfileMode", "val", "compilationMode", "val", "startupMode", "val", "targetPackageName", "val", "findObject", "val", "findObjects", "val", "hasObject", "val", "waitForWindowUpdate", "val", "dumpWindowHierarchy", "val", "takeScreenshot", "val", "registerWatcher", "val", "runWatchers", "val", "removeWatcher", "val", "setCompressedLayoutHierarchy", "val", "getCurrentPackageName", "val", "freezeRotation", "val", "unfreezeRotation", "val", "setOrientationNatural", "val", "setOrientationLeft", "val", "setOrientationRight", "val", "scrollIntoView", "val", "waitForExists", "val", "waitUntilGone", "val", "getVisibleBounds", "val", "getVisibleCenter", "val", "isCheckable", "val", "isClickable", "val", "isLongClickable", "val", "clearTextField", "val", "getResourceName", "val", "textContains", "val", "textStartsWith", "val", "textMatches", "val", "scrollUntil", "val", "swipeUntil", "val", "clickAndWait", "val", "setGestureMargins", "val", "newWindow", "val", "windowTitle", "val", "scrollStateChanged", "val", "enabledChanged", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: BaselineProfileRule = x; val a1: CompilationMode = x; val a2: StartupMode = x; val a3: FrameTimingMetric = x; val a4: MemoryUsageMetric = x; val a5: PowerMetric = x; val a6: TraceSectionMetric = x; val a7: ProfileInstaller = x; val a8: ProfileVerifier = x; val a9: MacrobenchmarkScope = x; val a10: StartupTimingMetric = x; val a11: FullyDrawnReporter = x; val a12: writeProfile = x; val a13: reportFullyDrawn = x; val a14: MacrobenchmarkRule = x; val a15: BenchmarkRule = x; val a16: BenchmarkState = x; val a17: BaselineProfileMode = x; val a18: CompilationStatus = x; val a19: PerfettoTrace = x; val a20: PerfettoTraceProcessor = x; val a21: UiDevice = x; val a22: UiObject = x; val a23: UiObject2 = x; val a24: UiSelector = x; val a25: BySelector = x; val a26: Until = x; val a27: Configurator = x; val a28: UiWatcher = x; val a29: UiScrollable = x; val a30: UiCollection = x; val a31: UiObjectNotFoundException = x; val a32: PowerCategory = x; val a33: FrameOverrunMetric = x; val a34: UseIfAvailable = x; val a35: collectBaselineProfile = x; val a36: measureRepeated = x; val a37: measureRepeatedSync = x; val a38: keepRunning = x; val a39: waitForIdle = x; val a40: startActivityAndWait = x; val a41: pressHome = x; val a42: pressBack = x; val a43: pressRecentApps = x; val a44: killProcess = x; val a45: isProfileCompiled = x; val a46: getCompilationStatusAsync = x; val a47: includeInStartupProfile = x; val a48: warmupIterations = x; val a49: stableIterations = x; val a50: maxIterations = x; val a51: outputFilePrefix = x; val a52: filterPredicate = x; val a53: baselineProfileMode = x; val a54: compilationMode = x; val a55: startupMode = x; val a56: targetPackageName = x; val a57: findObject = x; val a58: findObjects = x; val a59: hasObject = x; val a60: waitForWindowUpdate = x; val a61: dumpWindowHierarchy = x; val a62: takeScreenshot = x; val a63: registerWatcher = x; val a64: runWatchers = x; val a65: removeWatcher = x; val a66: setCompressedLayoutHierarchy = x; val a67: getCurrentPackageName = x; val a68: freezeRotation = x; val a69: unfreezeRotation = x; val a70: setOrientationNatural = x; val a71: setOrientationLeft = x; val a72: setOrientationRight = x; val a73: scrollIntoView = x; val a74: waitForExists = x; val a75: waitUntilGone = x; val a76: getVisibleBounds = x; val a77: getVisibleCenter = x; val a78: isCheckable = x; val a79: isClickable = x; val a80: isLongClickable = x; val a81: clearTextField = x; val a82: getResourceName = x; val a83: textContains = x; val a84: textStartsWith = x; val a85: textMatches = x; val a86: scrollUntil = x; val a87: swipeUntil = x; val a88: clickAndWait = x; val a89: setGestureMargins = x; val a90: newWindow = x; val a91: windowTitle = x; val a92: scrollStateChanged = x; val a93: enabledChanged = x; val a94: profile = x; val a95: benchmark = x; val a96: startup = x; val a97: frame = x; val a98: android = x; val a99: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BaselineProfileRule = x; val a1: CompilationMode = x; val a2: StartupMode = x; val a3: FrameTimingMetric = x; val a4: MemoryUsageMetric = x; val a5: PowerMetric = x; val a6: TraceSectionMetric = x; val a7: ProfileInstaller = x; val a8: ProfileVerifier = x; val a9: MacrobenchmarkScope = x; val a10: StartupTimingMetric = x; val a11: FullyDrawnReporter = x; val a12: writeProfile = x; val a13: reportFullyDrawn = x; val a14: MacrobenchmarkRule = x; val a15: BenchmarkRule = x; val a16: BenchmarkState = x; val a17: BaselineProfileMode = x; val a18: CompilationStatus = x; val a19: PerfettoTrace = x; val a20: PerfettoTraceProcessor = x; val a21: UiDevice = x; val a22: UiObject = x; val a23: UiObject2 = x; val a24: UiSelector = x; val a25: BySelector = x; val a26: Until = x; val a27: Configurator = x; val a28: UiWatcher = x; val a29: UiScrollable = x; val a30: UiCollection = x; val a31: UiObjectNotFoundException = x; val a32: PowerCategory = x; val a33: FrameOverrunMetric = x; val a34: UseIfAvailable = x; val a35: collectBaselineProfile = x; val a36: measureRepeated = x; val a37: measureRepeatedSync = x; val a38: keepRunning = x; val a39: waitForIdle = x; val a40: startActivityAndWait = x; val a41: pressHome = x; val a42: pressBack = x; val a43: pressRecentApps = x; val a44: killProcess = x; val a45: isProfileCompiled = x; val a46: getCompilationStatusAsync = x; val a47: includeInStartupProfile = x; val a48: warmupIterations = x; val a49: stableIterations = x; val a50: maxIterations = x; val a51: outputFilePrefix = x; val a52: filterPredicate = x; val a53: baselineProfileMode = x; val a54: compilationMode = x; val a55: startupMode = x; val a56: targetPackageName = x; val a57: findObject = x; val a58: findObjects = x; val a59: hasObject = x; val a60: waitForWindowUpdate = x; val a61: dumpWindowHierarchy = x; val a62: takeScreenshot = x; val a63: registerWatcher = x; val a64: runWatchers = x; val a65: removeWatcher = x; val a66: setCompressedLayoutHierarchy = x; val a67: getCurrentPackageName = x; val a68: freezeRotation = x; val a69: unfreezeRotation = x; val a70: setOrientationNatural = x; val a71: setOrientationLeft = x; val a72: setOrientationRight = x; val a73: scrollIntoView = x; val a74: waitForExists = x; val a75: waitUntilGone = x; val a76: getVisibleBounds = x; val a77: getVisibleCenter = x; val a78: isCheckable = x; val a79: isClickable = x; val a80: isLongClickable = x; val a81: clearTextField = x; val a82: getResourceName = x; val a83: textContains = x; val a84: textStartsWith = x; val a85: textMatches = x; val a86: scrollUntil = x; val a87: swipeUntil = x; val a88: clickAndWait = x; val a89: setGestureMargins = x; val a90: newWindow = x; val a91: windowTitle = x; val a92: scrollStateChanged = x; val a93: enabledChanged = x; val a94: profile = x; val a95: benchmark = x; val a96: startup = x; val a97: frame = x; val a98: android = x; val a99: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "DISPLAY", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: benchmark = x; val a1: macrobenchmark = x; val a2: baselineProfile = x; val a3: profile = x; val a4: startup = x; val a5: frame = x; val a6: By = x; val a7: Metric = x; val a8: Mode = x; val a9: device = x; val a10: iterations = x; val a11: COLD = x; val a12: WARM = x; val a13: HOT = x; val a14: Full = x; val a15: Ignore = x; val a16: Require = x; val a17: Disable = x; val a18: res = x; val a19: desc = x; val a20: clazz = x; val a21: pkg = x; val a22: TOTAL = x; val a23: DISPLAY = x; val a24: CPU = x; val a25: GPU = x; val a26: MEMORY = x; val a27: NETWORK = x; val a28: LOCATION = x; val a29: BaselineProfile = x; val a30: Macrobenchmark = x; val a31: UiAutomator = x; val a32: android = x; val a33: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: benchmark = x; val a1: macrobenchmark = x; val a2: baselineProfile = x; val a3: profile = x; val a4: startup = x; val a5: frame = x; val a6: By = x; val a7: Metric = x; val a8: Mode = x; val a9: device = x; val a10: iterations = x; val a11: COLD = x; val a12: WARM = x; val a13: HOT = x; val a14: Full = x; val a15: Ignore = x; val a16: Require = x; val a17: Disable = x; val a18: res = x; val a19: desc = x; val a20: clazz = x; val a21: pkg = x; val a22: TOTAL = x; val a23: DISPLAY = x; val a24: CPU = x; val a25: GPU = x; val a26: MEMORY = x; val a27: NETWORK = x; val a28: LOCATION = x; val a29: BaselineProfile = x; val a30: Macrobenchmark = x; val a31: UiAutomator = x; val a32: android = x; val a33: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("BaselineProfileRule", "null", "CompilationMode", "null", "StartupMode", "null", "FrameTimingMetric", "null", "MemoryUsageMetric", "null", "PowerMetric", "null", "TraceSectionMetric", "null", "ProfileInstaller", "null", "ProfileVerifier", "null", "MacrobenchmarkScope", "null", "StartupTimingMetric", "null", "FullyDrawnReporter", "null", "writeProfile", "null", "reportFullyDrawn", "null", "MacrobenchmarkRule", "null", "BenchmarkRule", "null", "BenchmarkState", "null", "BaselineProfileMode", "null", "CompilationStatus", "null", "PerfettoTrace", "null", "PerfettoTraceProcessor", "null", "UiDevice", "null", "UiObject", "null", "UiObject2", "null", "UiSelector", "null", "BySelector", "null", "Until", "null", "Configurator", "null", "UiWatcher", "null", "UiScrollable", "null", "UiCollection", "null", "UiObjectNotFoundException", "null", "PowerCategory", "null", "FrameOverrunMetric", "null", "UseIfAvailable", "null", "collectBaselineProfile", "null", "measureRepeated", "null", "measureRepeatedSync", "null", "keepRunning", "null", "waitForIdle", "null", "startActivityAndWait", "null", "pressHome", "null", "pressBack", "null", "pressRecentApps", "null", "killProcess", "null", "isProfileCompiled", "null", "getCompilationStatusAsync", "null", "includeInStartupProfile", "null", "warmupIterations", "null", "stableIterations", "null", "maxIterations", "null", "outputFilePrefix", "null", "filterPredicate", "null", "baselineProfileMode", "null", "compilationMode", "null", "startupMode", "null", "targetPackageName", "null", "findObject", "null", "findObjects", "null", "hasObject", "null", "waitForWindowUpdate", "null", "dumpWindowHierarchy", "null", "takeScreenshot", "null", "registerWatcher", "null", "runWatchers", "null", "removeWatcher", "null", "setCompressedLayoutHierarchy", "null", "getCurrentPackageName", "null", "freezeRotation", "null", "unfreezeRotation", "null", "setOrientationNatural", "null", "setOrientationLeft", "null", "setOrientationRight", "null", "scrollIntoView", "null", "waitForExists", "null", "waitUntilGone", "null", "getVisibleBounds", "null", "getVisibleCenter", "null", "isCheckable", "null", "isClickable", "null", "isLongClickable", "null", "clearTextField", "null", "getResourceName", "null", "textContains", "null", "textStartsWith", "null", "textMatches", "null", "scrollUntil", "null", "swipeUntil", "null", "clickAndWait", "null", "setGestureMargins", "null", "newWindow", "null", "windowTitle", "null", "scrollStateChanged", "null", "enabledChanged", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("BaselineProfileRule a0 = null; CompilationMode a1 = null; StartupMode a2 = null; FrameTimingMetric a3 = null; MemoryUsageMetric a4 = null; PowerMetric a5 = null; TraceSectionMetric a6 = null; ProfileInstaller a7 = null; ProfileVerifier a8 = null; MacrobenchmarkScope a9 = null; StartupTimingMetric a10 = null; FullyDrawnReporter a11 = null; writeProfile a12 = null; reportFullyDrawn a13 = null; MacrobenchmarkRule a14 = null; BenchmarkRule a15 = null; BenchmarkState a16 = null; BaselineProfileMode a17 = null; CompilationStatus a18 = null; PerfettoTrace a19 = null; PerfettoTraceProcessor a20 = null; UiDevice a21 = null; UiObject a22 = null; UiObject2 a23 = null; UiSelector a24 = null; BySelector a25 = null; Until a26 = null; Configurator a27 = null; UiWatcher a28 = null; UiScrollable a29 = null; UiCollection a30 = null; UiObjectNotFoundException a31 = null; PowerCategory a32 = null; FrameOverrunMetric a33 = null; UseIfAvailable a34 = null; collectBaselineProfile a35 = null; measureRepeated a36 = null; measureRepeatedSync a37 = null; keepRunning a38 = null; waitForIdle a39 = null; startActivityAndWait a40 = null; pressHome a41 = null; pressBack a42 = null; pressRecentApps a43 = null; killProcess a44 = null; isProfileCompiled a45 = null; getCompilationStatusAsync a46 = null; includeInStartupProfile a47 = null; warmupIterations a48 = null; stableIterations a49 = null; maxIterations a50 = null; outputFilePrefix a51 = null; filterPredicate a52 = null; baselineProfileMode a53 = null; compilationMode a54 = null; startupMode a55 = null; targetPackageName a56 = null; findObject a57 = null; findObjects a58 = null; hasObject a59 = null; waitForWindowUpdate a60 = null; dumpWindowHierarchy a61 = null; takeScreenshot a62 = null; registerWatcher a63 = null; runWatchers a64 = null; removeWatcher a65 = null; setCompressedLayoutHierarchy a66 = null; getCurrentPackageName a67 = null; freezeRotation a68 = null; unfreezeRotation a69 = null; setOrientationNatural a70 = null; setOrientationLeft a71 = null; setOrientationRight a72 = null; scrollIntoView a73 = null; waitForExists a74 = null; waitUntilGone a75 = null; getVisibleBounds a76 = null; getVisibleCenter a77 = null; isCheckable a78 = null; isClickable a79 = null; isLongClickable a80 = null; clearTextField a81 = null; getResourceName a82 = null; textContains a83 = null; textStartsWith a84 = null; textMatches a85 = null; scrollUntil a86 = null; swipeUntil a87 = null; clickAndWait a88 = null; setGestureMargins a89 = null; newWindow a90 = null; windowTitle a91 = null; scrollStateChanged a92 = null; enabledChanged a93 = null; profile a94 = null; benchmark a95 = null; startup a96 = null; frame a97 = null; android a98 = null; androidx a99 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("BaselineProfileRule a0 = null; CompilationMode a1 = null; StartupMode a2 = null; FrameTimingMetric a3 = null; MemoryUsageMetric a4 = null; PowerMetric a5 = null; TraceSectionMetric a6 = null; ProfileInstaller a7 = null; ProfileVerifier a8 = null; MacrobenchmarkScope a9 = null; StartupTimingMetric a10 = null; FullyDrawnReporter a11 = null; writeProfile a12 = null; reportFullyDrawn a13 = null; MacrobenchmarkRule a14 = null; BenchmarkRule a15 = null; BenchmarkState a16 = null; BaselineProfileMode a17 = null; CompilationStatus a18 = null; PerfettoTrace a19 = null; PerfettoTraceProcessor a20 = null; UiDevice a21 = null; UiObject a22 = null; UiObject2 a23 = null; UiSelector a24 = null; BySelector a25 = null; Until a26 = null; Configurator a27 = null; UiWatcher a28 = null; UiScrollable a29 = null; UiCollection a30 = null; UiObjectNotFoundException a31 = null; PowerCategory a32 = null; FrameOverrunMetric a33 = null; UseIfAvailable a34 = null; collectBaselineProfile a35 = null; measureRepeated a36 = null; measureRepeatedSync a37 = null; keepRunning a38 = null; waitForIdle a39 = null; startActivityAndWait a40 = null; pressHome a41 = null; pressBack a42 = null; pressRecentApps a43 = null; killProcess a44 = null; isProfileCompiled a45 = null; getCompilationStatusAsync a46 = null; includeInStartupProfile a47 = null; warmupIterations a48 = null; stableIterations a49 = null; maxIterations a50 = null; outputFilePrefix a51 = null; filterPredicate a52 = null; baselineProfileMode a53 = null; compilationMode a54 = null; startupMode a55 = null; targetPackageName a56 = null; findObject a57 = null; findObjects a58 = null; hasObject a59 = null; waitForWindowUpdate a60 = null; dumpWindowHierarchy a61 = null; takeScreenshot a62 = null; registerWatcher a63 = null; runWatchers a64 = null; removeWatcher a65 = null; setCompressedLayoutHierarchy a66 = null; getCurrentPackageName a67 = null; freezeRotation a68 = null; unfreezeRotation a69 = null; setOrientationNatural a70 = null; setOrientationLeft a71 = null; setOrientationRight a72 = null; scrollIntoView a73 = null; waitForExists a74 = null; waitUntilGone a75 = null; getVisibleBounds a76 = null; getVisibleCenter a77 = null; isCheckable a78 = null; isClickable a79 = null; isLongClickable a80 = null; clearTextField a81 = null; getResourceName a82 = null; textContains a83 = null; textStartsWith a84 = null; textMatches a85 = null; scrollUntil a86 = null; swipeUntil a87 = null; clickAndWait a88 = null; setGestureMargins a89 = null; newWindow a90 = null; windowTitle a91 = null; scrollStateChanged a92 = null; enabledChanged a93 = null; profile a94 = null; benchmark a95 = null; startup a96 = null; frame a97 = null; android a98 = null; androidx a99 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "DISPLAY", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("benchmark a0 = null; macrobenchmark a1 = null; baselineProfile a2 = null; profile a3 = null; startup a4 = null; frame a5 = null; By a6 = null; Metric a7 = null; Mode a8 = null; device a9 = null; iterations a10 = null; COLD a11 = null; WARM a12 = null; HOT a13 = null; Full a14 = null; Ignore a15 = null; Require a16 = null; Disable a17 = null; res a18 = null; desc a19 = null; clazz a20 = null; pkg a21 = null; TOTAL a22 = null; DISPLAY a23 = null; CPU a24 = null; GPU a25 = null; MEMORY a26 = null; NETWORK a27 = null; LOCATION a28 = null; BaselineProfile a29 = null; Macrobenchmark a30 = null; UiAutomator a31 = null; android a32 = null; androidx a33 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("benchmark a0 = null; macrobenchmark a1 = null; baselineProfile a2 = null; profile a3 = null; startup a4 = null; frame a5 = null; By a6 = null; Metric a7 = null; Mode a8 = null; device a9 = null; iterations a10 = null; COLD a11 = null; WARM a12 = null; HOT a13 = null; Full a14 = null; Ignore a15 = null; Require a16 = null; Disable a17 = null; res a18 = null; desc a19 = null; clazz a20 = null; pkg a21 = null; TOTAL a22 = null; DISPLAY a23 = null; CPU a24 = null; GPU a25 = null; MEMORY a26 = null; NETWORK a27 = null; LOCATION a28 = null; BaselineProfile a29 = null; Macrobenchmark a30 = null; UiAutomator a31 = null; android a32 = null; androidx a33 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "BaselineProfileRule", "null", "val", "CompilationMode", "null", "val", "StartupMode", "null", "val", "FrameTimingMetric", "null", "val", "MemoryUsageMetric", "null", "val", "PowerMetric", "null", "val", "TraceSectionMetric", "null", "val", "ProfileInstaller", "null", "val", "ProfileVerifier", "null", "val", "MacrobenchmarkScope", "null", "val", "StartupTimingMetric", "null", "val", "FullyDrawnReporter", "null", "val", "writeProfile", "null", "val", "reportFullyDrawn", "null", "val", "MacrobenchmarkRule", "null", "val", "BenchmarkRule", "null", "val", "BenchmarkState", "null", "val", "BaselineProfileMode", "null", "val", "CompilationStatus", "null", "val", "PerfettoTrace", "null", "val", "PerfettoTraceProcessor", "null", "val", "UiDevice", "null", "val", "UiObject", "null", "val", "UiObject2", "null", "val", "UiSelector", "null", "val", "BySelector", "null", "val", "Until", "null", "val", "Configurator", "null", "val", "UiWatcher", "null", "val", "UiScrollable", "null", "val", "UiCollection", "null", "val", "UiObjectNotFoundException", "null", "val", "PowerCategory", "null", "val", "FrameOverrunMetric", "null", "val", "UseIfAvailable", "null", "val", "collectBaselineProfile", "null", "val", "measureRepeated", "null", "val", "measureRepeatedSync", "null", "val", "keepRunning", "null", "val", "waitForIdle", "null", "val", "startActivityAndWait", "null", "val", "pressHome", "null", "val", "pressBack", "null", "val", "pressRecentApps", "null", "val", "killProcess", "null", "val", "isProfileCompiled", "null", "val", "getCompilationStatusAsync", "null", "val", "includeInStartupProfile", "null", "val", "warmupIterations", "null", "val", "stableIterations", "null", "val", "maxIterations", "null", "val", "outputFilePrefix", "null", "val", "filterPredicate", "null", "val", "baselineProfileMode", "null", "val", "compilationMode", "null", "val", "startupMode", "null", "val", "targetPackageName", "null", "val", "findObject", "null", "val", "findObjects", "null", "val", "hasObject", "null", "val", "waitForWindowUpdate", "null", "val", "dumpWindowHierarchy", "null", "val", "takeScreenshot", "null", "val", "registerWatcher", "null", "val", "runWatchers", "null", "val", "removeWatcher", "null", "val", "setCompressedLayoutHierarchy", "null", "val", "getCurrentPackageName", "null", "val", "freezeRotation", "null", "val", "unfreezeRotation", "null", "val", "setOrientationNatural", "null", "val", "setOrientationLeft", "null", "val", "setOrientationRight", "null", "val", "scrollIntoView", "null", "val", "waitForExists", "null", "val", "waitUntilGone", "null", "val", "getVisibleBounds", "null", "val", "getVisibleCenter", "null", "val", "isCheckable", "null", "val", "isClickable", "null", "val", "isLongClickable", "null", "val", "clearTextField", "null", "val", "getResourceName", "null", "val", "textContains", "null", "val", "textStartsWith", "null", "val", "textMatches", "null", "val", "scrollUntil", "null", "val", "swipeUntil", "null", "val", "clickAndWait", "null", "val", "setGestureMargins", "null", "val", "newWindow", "null", "val", "windowTitle", "null", "val", "scrollStateChanged", "null", "val", "enabledChanged", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: BaselineProfileRule = null; val a1: CompilationMode = null; val a2: StartupMode = null; val a3: FrameTimingMetric = null; val a4: MemoryUsageMetric = null; val a5: PowerMetric = null; val a6: TraceSectionMetric = null; val a7: ProfileInstaller = null; val a8: ProfileVerifier = null; val a9: MacrobenchmarkScope = null; val a10: StartupTimingMetric = null; val a11: FullyDrawnReporter = null; val a12: writeProfile = null; val a13: reportFullyDrawn = null; val a14: MacrobenchmarkRule = null; val a15: BenchmarkRule = null; val a16: BenchmarkState = null; val a17: BaselineProfileMode = null; val a18: CompilationStatus = null; val a19: PerfettoTrace = null; val a20: PerfettoTraceProcessor = null; val a21: UiDevice = null; val a22: UiObject = null; val a23: UiObject2 = null; val a24: UiSelector = null; val a25: BySelector = null; val a26: Until = null; val a27: Configurator = null; val a28: UiWatcher = null; val a29: UiScrollable = null; val a30: UiCollection = null; val a31: UiObjectNotFoundException = null; val a32: PowerCategory = null; val a33: FrameOverrunMetric = null; val a34: UseIfAvailable = null; val a35: collectBaselineProfile = null; val a36: measureRepeated = null; val a37: measureRepeatedSync = null; val a38: keepRunning = null; val a39: waitForIdle = null; val a40: startActivityAndWait = null; val a41: pressHome = null; val a42: pressBack = null; val a43: pressRecentApps = null; val a44: killProcess = null; val a45: isProfileCompiled = null; val a46: getCompilationStatusAsync = null; val a47: includeInStartupProfile = null; val a48: warmupIterations = null; val a49: stableIterations = null; val a50: maxIterations = null; val a51: outputFilePrefix = null; val a52: filterPredicate = null; val a53: baselineProfileMode = null; val a54: compilationMode = null; val a55: startupMode = null; val a56: targetPackageName = null; val a57: findObject = null; val a58: findObjects = null; val a59: hasObject = null; val a60: waitForWindowUpdate = null; val a61: dumpWindowHierarchy = null; val a62: takeScreenshot = null; val a63: registerWatcher = null; val a64: runWatchers = null; val a65: removeWatcher = null; val a66: setCompressedLayoutHierarchy = null; val a67: getCurrentPackageName = null; val a68: freezeRotation = null; val a69: unfreezeRotation = null; val a70: setOrientationNatural = null; val a71: setOrientationLeft = null; val a72: setOrientationRight = null; val a73: scrollIntoView = null; val a74: waitForExists = null; val a75: waitUntilGone = null; val a76: getVisibleBounds = null; val a77: getVisibleCenter = null; val a78: isCheckable = null; val a79: isClickable = null; val a80: isLongClickable = null; val a81: clearTextField = null; val a82: getResourceName = null; val a83: textContains = null; val a84: textStartsWith = null; val a85: textMatches = null; val a86: scrollUntil = null; val a87: swipeUntil = null; val a88: clickAndWait = null; val a89: setGestureMargins = null; val a90: newWindow = null; val a91: windowTitle = null; val a92: scrollStateChanged = null; val a93: enabledChanged = null; val a94: profile = null; val a95: benchmark = null; val a96: startup = null; val a97: frame = null; val a98: android = null; val a99: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BaselineProfileRule = null; val a1: CompilationMode = null; val a2: StartupMode = null; val a3: FrameTimingMetric = null; val a4: MemoryUsageMetric = null; val a5: PowerMetric = null; val a6: TraceSectionMetric = null; val a7: ProfileInstaller = null; val a8: ProfileVerifier = null; val a9: MacrobenchmarkScope = null; val a10: StartupTimingMetric = null; val a11: FullyDrawnReporter = null; val a12: writeProfile = null; val a13: reportFullyDrawn = null; val a14: MacrobenchmarkRule = null; val a15: BenchmarkRule = null; val a16: BenchmarkState = null; val a17: BaselineProfileMode = null; val a18: CompilationStatus = null; val a19: PerfettoTrace = null; val a20: PerfettoTraceProcessor = null; val a21: UiDevice = null; val a22: UiObject = null; val a23: UiObject2 = null; val a24: UiSelector = null; val a25: BySelector = null; val a26: Until = null; val a27: Configurator = null; val a28: UiWatcher = null; val a29: UiScrollable = null; val a30: UiCollection = null; val a31: UiObjectNotFoundException = null; val a32: PowerCategory = null; val a33: FrameOverrunMetric = null; val a34: UseIfAvailable = null; val a35: collectBaselineProfile = null; val a36: measureRepeated = null; val a37: measureRepeatedSync = null; val a38: keepRunning = null; val a39: waitForIdle = null; val a40: startActivityAndWait = null; val a41: pressHome = null; val a42: pressBack = null; val a43: pressRecentApps = null; val a44: killProcess = null; val a45: isProfileCompiled = null; val a46: getCompilationStatusAsync = null; val a47: includeInStartupProfile = null; val a48: warmupIterations = null; val a49: stableIterations = null; val a50: maxIterations = null; val a51: outputFilePrefix = null; val a52: filterPredicate = null; val a53: baselineProfileMode = null; val a54: compilationMode = null; val a55: startupMode = null; val a56: targetPackageName = null; val a57: findObject = null; val a58: findObjects = null; val a59: hasObject = null; val a60: waitForWindowUpdate = null; val a61: dumpWindowHierarchy = null; val a62: takeScreenshot = null; val a63: registerWatcher = null; val a64: runWatchers = null; val a65: removeWatcher = null; val a66: setCompressedLayoutHierarchy = null; val a67: getCurrentPackageName = null; val a68: freezeRotation = null; val a69: unfreezeRotation = null; val a70: setOrientationNatural = null; val a71: setOrientationLeft = null; val a72: setOrientationRight = null; val a73: scrollIntoView = null; val a74: waitForExists = null; val a75: waitUntilGone = null; val a76: getVisibleBounds = null; val a77: getVisibleCenter = null; val a78: isCheckable = null; val a79: isClickable = null; val a80: isLongClickable = null; val a81: clearTextField = null; val a82: getResourceName = null; val a83: textContains = null; val a84: textStartsWith = null; val a85: textMatches = null; val a86: scrollUntil = null; val a87: swipeUntil = null; val a88: clickAndWait = null; val a89: setGestureMargins = null; val a90: newWindow = null; val a91: windowTitle = null; val a92: scrollStateChanged = null; val a93: enabledChanged = null; val a94: profile = null; val a95: benchmark = null; val a96: startup = null; val a97: frame = null; val a98: android = null; val a99: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "DISPLAY", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: benchmark = null; val a1: macrobenchmark = null; val a2: baselineProfile = null; val a3: profile = null; val a4: startup = null; val a5: frame = null; val a6: By = null; val a7: Metric = null; val a8: Mode = null; val a9: device = null; val a10: iterations = null; val a11: COLD = null; val a12: WARM = null; val a13: HOT = null; val a14: Full = null; val a15: Ignore = null; val a16: Require = null; val a17: Disable = null; val a18: res = null; val a19: desc = null; val a20: clazz = null; val a21: pkg = null; val a22: TOTAL = null; val a23: DISPLAY = null; val a24: CPU = null; val a25: GPU = null; val a26: MEMORY = null; val a27: NETWORK = null; val a28: LOCATION = null; val a29: BaselineProfile = null; val a30: Macrobenchmark = null; val a31: UiAutomator = null; val a32: android = null; val a33: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: benchmark = null; val a1: macrobenchmark = null; val a2: baselineProfile = null; val a3: profile = null; val a4: startup = null; val a5: frame = null; val a6: By = null; val a7: Metric = null; val a8: Mode = null; val a9: device = null; val a10: iterations = null; val a11: COLD = null; val a12: WARM = null; val a13: HOT = null; val a14: Full = null; val a15: Ignore = null; val a16: Require = null; val a17: Disable = null; val a18: res = null; val a19: desc = null; val a20: clazz = null; val a21: pkg = null; val a22: TOTAL = null; val a23: DISPLAY = null; val a24: CPU = null; val a25: GPU = null; val a26: MEMORY = null; val a27: NETWORK = null; val a28: LOCATION = null; val a29: BaselineProfile = null; val a30: Macrobenchmark = null; val a31: UiAutomator = null; val a32: android = null; val a33: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun baseline417JsSwiftGroovyObjc() {
        // v0.1.417 baseline profile audit: JS window dyes as before and MacrobenchmarkRule stays plain, Swift MacrobenchmarkRule stays plain, Groovy measureRepeated dyes, ObjC MacrobenchmarkRule stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = MacrobenchmarkRule; const a1 = collectBaselineProfile; const a2 = profile; const a3 = benchmark; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = MacrobenchmarkRule; const a1 = collectBaselineProfile; const a2 = profile; const a3 = benchmark; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = MacrobenchmarkRule; const a1 = collectBaselineProfile; const a2 = profile; const a3 = benchmark; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = MacrobenchmarkRule; const a1 = collectBaselineProfile; const a2 = profile; const a3 = benchmark; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: MacrobenchmarkRule = x; let a1: collectBaselineProfile = x; let a2: profile = x; let a3: benchmark = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: MacrobenchmarkRule = x; let a1: collectBaselineProfile = x; let a2: profile = x; let a3: benchmark = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: MacrobenchmarkRule = x; let a1: collectBaselineProfile = x; let a2: profile = x; let a3: benchmark = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: MacrobenchmarkRule = x; let a1: collectBaselineProfile = x; let a2: profile = x; let a3: benchmark = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: MacrobenchmarkRule = x; var a1: collectBaselineProfile = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: profile = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MacrobenchmarkRule = x; var a1: collectBaselineProfile = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: profile = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: MacrobenchmarkRule = x; var a1: collectBaselineProfile = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: profile = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MacrobenchmarkRule = x; var a1: collectBaselineProfile = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: profile = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("BaselineProfileRule", "null", "CompilationMode", "null", "StartupMode", "null", "FrameTimingMetric", "null", "MemoryUsageMetric", "null", "PowerMetric", "null", "TraceSectionMetric", "null", "ProfileInstaller", "null", "ProfileVerifier", "null", "MacrobenchmarkScope", "null", "StartupTimingMetric", "null", "FullyDrawnReporter", "null", "writeProfile", "null", "reportFullyDrawn", "null", "MacrobenchmarkRule", "null", "BenchmarkRule", "null", "BenchmarkState", "null", "BaselineProfileMode", "null", "CompilationStatus", "null", "PerfettoTrace", "null", "PerfettoTraceProcessor", "null", "UiDevice", "null", "UiObject", "null", "UiObject2", "null", "UiSelector", "null", "BySelector", "null", "Until", "null", "Configurator", "null", "UiWatcher", "null", "UiScrollable", "null", "UiCollection", "null", "UiObjectNotFoundException", "null", "PowerCategory", "null", "FrameOverrunMetric", "null", "UseIfAvailable", "null", "collectBaselineProfile", "null", "measureRepeated", "null", "measureRepeatedSync", "null", "keepRunning", "null", "waitForIdle", "null", "startActivityAndWait", "null", "pressHome", "null", "pressBack", "null", "pressRecentApps", "null", "killProcess", "null", "isProfileCompiled", "null", "getCompilationStatusAsync", "null", "includeInStartupProfile", "null", "warmupIterations", "null", "stableIterations", "null", "maxIterations", "null", "outputFilePrefix", "null", "filterPredicate", "null", "baselineProfileMode", "null", "compilationMode", "null", "startupMode", "null", "targetPackageName", "null", "findObject", "null", "findObjects", "null", "hasObject", "null", "waitForWindowUpdate", "null", "dumpWindowHierarchy", "null", "takeScreenshot", "null", "registerWatcher", "null", "runWatchers", "null", "removeWatcher", "null", "setCompressedLayoutHierarchy", "null", "getCurrentPackageName", "null", "freezeRotation", "null", "unfreezeRotation", "null", "setOrientationNatural", "null", "setOrientationLeft", "null", "setOrientationRight", "null", "scrollIntoView", "null", "waitForExists", "null", "waitUntilGone", "null", "getVisibleBounds", "null", "getVisibleCenter", "null", "isCheckable", "null", "isClickable", "null", "isLongClickable", "null", "clearTextField", "null", "getResourceName", "null", "textContains", "null", "textStartsWith", "null", "textMatches", "null", "scrollUntil", "null", "swipeUntil", "null", "clickAndWait", "null", "setGestureMargins", "null", "newWindow", "null", "windowTitle", "null", "scrollStateChanged", "null", "enabledChanged", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("BaselineProfileRule a0 = null; CompilationMode a1 = null; StartupMode a2 = null; FrameTimingMetric a3 = null; MemoryUsageMetric a4 = null; PowerMetric a5 = null; TraceSectionMetric a6 = null; ProfileInstaller a7 = null; ProfileVerifier a8 = null; MacrobenchmarkScope a9 = null; StartupTimingMetric a10 = null; FullyDrawnReporter a11 = null; writeProfile a12 = null; reportFullyDrawn a13 = null; MacrobenchmarkRule a14 = null; BenchmarkRule a15 = null; BenchmarkState a16 = null; BaselineProfileMode a17 = null; CompilationStatus a18 = null; PerfettoTrace a19 = null; PerfettoTraceProcessor a20 = null; UiDevice a21 = null; UiObject a22 = null; UiObject2 a23 = null; UiSelector a24 = null; BySelector a25 = null; Until a26 = null; Configurator a27 = null; UiWatcher a28 = null; UiScrollable a29 = null; UiCollection a30 = null; UiObjectNotFoundException a31 = null; PowerCategory a32 = null; FrameOverrunMetric a33 = null; UseIfAvailable a34 = null; collectBaselineProfile a35 = null; measureRepeated a36 = null; measureRepeatedSync a37 = null; keepRunning a38 = null; waitForIdle a39 = null; startActivityAndWait a40 = null; pressHome a41 = null; pressBack a42 = null; pressRecentApps a43 = null; killProcess a44 = null; isProfileCompiled a45 = null; getCompilationStatusAsync a46 = null; includeInStartupProfile a47 = null; warmupIterations a48 = null; stableIterations a49 = null; maxIterations a50 = null; outputFilePrefix a51 = null; filterPredicate a52 = null; baselineProfileMode a53 = null; compilationMode a54 = null; startupMode a55 = null; targetPackageName a56 = null; findObject a57 = null; findObjects a58 = null; hasObject a59 = null; waitForWindowUpdate a60 = null; dumpWindowHierarchy a61 = null; takeScreenshot a62 = null; registerWatcher a63 = null; runWatchers a64 = null; removeWatcher a65 = null; setCompressedLayoutHierarchy a66 = null; getCurrentPackageName a67 = null; freezeRotation a68 = null; unfreezeRotation a69 = null; setOrientationNatural a70 = null; setOrientationLeft a71 = null; setOrientationRight a72 = null; scrollIntoView a73 = null; waitForExists a74 = null; waitUntilGone a75 = null; getVisibleBounds a76 = null; getVisibleCenter a77 = null; isCheckable a78 = null; isClickable a79 = null; isLongClickable a80 = null; clearTextField a81 = null; getResourceName a82 = null; textContains a83 = null; textStartsWith a84 = null; textMatches a85 = null; scrollUntil a86 = null; swipeUntil a87 = null; clickAndWait a88 = null; setGestureMargins a89 = null; newWindow a90 = null; windowTitle a91 = null; scrollStateChanged a92 = null; enabledChanged a93 = null; profile a94 = null; benchmark a95 = null; startup a96 = null; frame a97 = null; android a98 = null; androidx a99 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("BaselineProfileRule a0 = null; CompilationMode a1 = null; StartupMode a2 = null; FrameTimingMetric a3 = null; MemoryUsageMetric a4 = null; PowerMetric a5 = null; TraceSectionMetric a6 = null; ProfileInstaller a7 = null; ProfileVerifier a8 = null; MacrobenchmarkScope a9 = null; StartupTimingMetric a10 = null; FullyDrawnReporter a11 = null; writeProfile a12 = null; reportFullyDrawn a13 = null; MacrobenchmarkRule a14 = null; BenchmarkRule a15 = null; BenchmarkState a16 = null; BaselineProfileMode a17 = null; CompilationStatus a18 = null; PerfettoTrace a19 = null; PerfettoTraceProcessor a20 = null; UiDevice a21 = null; UiObject a22 = null; UiObject2 a23 = null; UiSelector a24 = null; BySelector a25 = null; Until a26 = null; Configurator a27 = null; UiWatcher a28 = null; UiScrollable a29 = null; UiCollection a30 = null; UiObjectNotFoundException a31 = null; PowerCategory a32 = null; FrameOverrunMetric a33 = null; UseIfAvailable a34 = null; collectBaselineProfile a35 = null; measureRepeated a36 = null; measureRepeatedSync a37 = null; keepRunning a38 = null; waitForIdle a39 = null; startActivityAndWait a40 = null; pressHome a41 = null; pressBack a42 = null; pressRecentApps a43 = null; killProcess a44 = null; isProfileCompiled a45 = null; getCompilationStatusAsync a46 = null; includeInStartupProfile a47 = null; warmupIterations a48 = null; stableIterations a49 = null; maxIterations a50 = null; outputFilePrefix a51 = null; filterPredicate a52 = null; baselineProfileMode a53 = null; compilationMode a54 = null; startupMode a55 = null; targetPackageName a56 = null; findObject a57 = null; findObjects a58 = null; hasObject a59 = null; waitForWindowUpdate a60 = null; dumpWindowHierarchy a61 = null; takeScreenshot a62 = null; registerWatcher a63 = null; runWatchers a64 = null; removeWatcher a65 = null; setCompressedLayoutHierarchy a66 = null; getCurrentPackageName a67 = null; freezeRotation a68 = null; unfreezeRotation a69 = null; setOrientationNatural a70 = null; setOrientationLeft a71 = null; setOrientationRight a72 = null; scrollIntoView a73 = null; waitForExists a74 = null; waitUntilGone a75 = null; getVisibleBounds a76 = null; getVisibleCenter a77 = null; isCheckable a78 = null; isClickable a79 = null; isLongClickable a80 = null; clearTextField a81 = null; getResourceName a82 = null; textContains a83 = null; textStartsWith a84 = null; textMatches a85 = null; scrollUntil a86 = null; swipeUntil a87 = null; clickAndWait a88 = null; setGestureMargins a89 = null; newWindow a90 = null; windowTitle a91 = null; scrollStateChanged a92 = null; enabledChanged a93 = null; profile a94 = null; benchmark a95 = null; startup a96 = null; frame a97 = null; android a98 = null; androidx a99 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "DISPLAY", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("benchmark a0 = null; macrobenchmark a1 = null; baselineProfile a2 = null; profile a3 = null; startup a4 = null; frame a5 = null; By a6 = null; Metric a7 = null; Mode a8 = null; device a9 = null; iterations a10 = null; COLD a11 = null; WARM a12 = null; HOT a13 = null; Full a14 = null; Ignore a15 = null; Require a16 = null; Disable a17 = null; res a18 = null; desc a19 = null; clazz a20 = null; pkg a21 = null; TOTAL a22 = null; DISPLAY a23 = null; CPU a24 = null; GPU a25 = null; MEMORY a26 = null; NETWORK a27 = null; LOCATION a28 = null; BaselineProfile a29 = null; Macrobenchmark a30 = null; UiAutomator a31 = null; android a32 = null; androidx a33 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("benchmark a0 = null; macrobenchmark a1 = null; baselineProfile a2 = null; profile a3 = null; startup a4 = null; frame a5 = null; By a6 = null; Metric a7 = null; Mode a8 = null; device a9 = null; iterations a10 = null; COLD a11 = null; WARM a12 = null; HOT a13 = null; Full a14 = null; Ignore a15 = null; Require a16 = null; Disable a17 = null; res a18 = null; desc a19 = null; clazz a20 = null; pkg a21 = null; TOTAL a22 = null; DISPLAY a23 = null; CPU a24 = null; GPU a25 = null; MEMORY a26 = null; NETWORK a27 = null; LOCATION a28 = null; BaselineProfile a29 = null; Macrobenchmark a30 = null; UiAutomator a31 = null; android a32 = null; androidx a33 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("MacrobenchmarkRule *a0 = nil; collectBaselineProfile *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; profile *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("MacrobenchmarkRule *a0 = nil; collectBaselineProfile *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; profile *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("MacrobenchmarkRule *a0 = nil; collectBaselineProfile *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; profile *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("MacrobenchmarkRule *a0 = nil; collectBaselineProfile *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; profile *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun baseline417DartCsHtmlPythonConfirm() {
        // v0.1.417 baseline profile audit: Dart ImagePicker dyes as before and MacrobenchmarkRule stays plain, C# FileOpenPicker dyes as before; HTML data-baseline and baseline dye as before, Python MacrobenchmarkRule stays plain and Tk dyes as before.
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
            keywords("var a0: MacrobenchmarkRule = x; var a1: collectBaselineProfile = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: profile = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MacrobenchmarkRule = x; var a1: collectBaselineProfile = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: profile = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: MacrobenchmarkRule = x; var a1: collectBaselineProfile = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: profile = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MacrobenchmarkRule = x; var a1: collectBaselineProfile = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: profile = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("MacrobenchmarkRule a0 = null; collectBaselineProfile a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; profile a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("MacrobenchmarkRule a0 = null; collectBaselineProfile a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; profile a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("MacrobenchmarkRule a0 = null; collectBaselineProfile a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; profile a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("MacrobenchmarkRule a0 = null; collectBaselineProfile a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; profile a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-baseline", "baseline", "</div", "<script", "</script"),
            keywords("<div data-baseline=\"secret\" baseline=\"x\"></div><script>const a = profile;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-baseline=\"secret\" baseline=\"x\"></div><script>const a = profile;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-baseline", "baseline", "</div", "<script", "</script"),
            keywords("<div data-baseline=\"secret\" baseline=\"x\"></div><script>const a = profile;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-baseline=\"secret\" baseline=\"x\"></div><script>const a = profile;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = MacrobenchmarkRule\nb = collectBaselineProfile\nc = profile\nd = benchmark\ne = BaselineProfileRule\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MacrobenchmarkRule\nb = collectBaselineProfile\nc = profile\nd = benchmark\ne = BaselineProfileRule\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = MacrobenchmarkRule\nb = collectBaselineProfile\nc = profile\nd = benchmark\ne = BaselineProfileRule\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MacrobenchmarkRule\nb = collectBaselineProfile\nc = profile\nd = benchmark\ne = BaselineProfileRule\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: BaselineScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: BaselineScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 417\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 417\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 417\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 417\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = BaselineScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = BaselineScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 417; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 417; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 417\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 417\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 417\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 417\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 417; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 417; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 417; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 417; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: BaselineScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: BaselineScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 417\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 417\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 417\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 417\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = BaselineScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = BaselineScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 417; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 417; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 417\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 417\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 417\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 417\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 417; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 417; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 417; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 417; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("BaselineScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("BaselineScreen true", SyntaxLanguage.PLAIN)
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
            keywords("BaselineScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("BaselineScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
