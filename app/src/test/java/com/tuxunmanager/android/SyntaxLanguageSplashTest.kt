package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageSplashTest: splash audit tests
 * in v0.1.397 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageSplashTest {

    @Test
    fun splash397KotlinJavaScala() {
        // v0.1.397 splash audit: Kotlin installSplashScreen and setKeepOnScreenCondition, Java SplashScreenViewProvider, Scala installSplashScreen, AppInitializer dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "SplashScreen", "val", "SplashScreenViewProvider", "val", "KeepOnScreenCondition", "val", "OnExitAnimationListener", "val", "AppInitializer", "val", "Initializer", "val", "FullyDrawnReporter", "val", "FullyDrawnReporterOwner", "val", "BaselineProfileRule", "val", "StartupMode", "val", "StartupTimingMetric", "val", "CompilationMode", "val", "MacrobenchmarkScope", "val", "ProfileInstaller", "val", "ProfileVerifier", "val", "ComponentActivity", "val", "Activity", "val", "Application", "val", "installSplashScreen", "val", "getSplashScreen", "val", "setKeepOnScreenCondition", "val", "setOnExitAnimationListener", "val", "clearOnExitAnimationListener", "val", "onSplashScreenExit", "val", "getIconView", "val", "getIconAnimationStartMillis", "val", "getIconAnimationDurationMillis", "val", "getIconAnimationStart", "val", "getIconAnimationDuration", "val", "setSplashScreenTheme", "val", "reportFullyDrawn", "val", "discoverAndInitialize", "val", "initializeComponent", "val", "isEagerlyInitialized", "val", "writeProfile", "val", "registerForProfileWritten", "val", "getCompilationStatus", "val", "splashScreen", "val", "iconView", "val", "iconAnimationStartMillis", "val", "iconAnimationDurationMillis", "val", "val", "val", "val", "val", "val", "val", "launch", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: SplashScreen = x; val a1: SplashScreenViewProvider = x; val a2: KeepOnScreenCondition = x; val a3: OnExitAnimationListener = x; val a4: AppInitializer = x; val a5: Initializer = x; val a6: FullyDrawnReporter = x; val a7: FullyDrawnReporterOwner = x; val a8: BaselineProfileRule = x; val a9: StartupMode = x; val a10: StartupTimingMetric = x; val a11: CompilationMode = x; val a12: MacrobenchmarkScope = x; val a13: ProfileInstaller = x; val a14: ProfileVerifier = x; val a15: ComponentActivity = x; val a16: Activity = x; val a17: Application = x; val a18: installSplashScreen = x; val a19: getSplashScreen = x; val a20: setKeepOnScreenCondition = x; val a21: setOnExitAnimationListener = x; val a22: clearOnExitAnimationListener = x; val a23: onSplashScreenExit = x; val a24: getIconView = x; val a25: getIconAnimationStartMillis = x; val a26: getIconAnimationDurationMillis = x; val a27: getIconAnimationStart = x; val a28: getIconAnimationDuration = x; val a29: setSplashScreenTheme = x; val a30: reportFullyDrawn = x; val a31: discoverAndInitialize = x; val a32: initializeComponent = x; val a33: isEagerlyInitialized = x; val a34: writeProfile = x; val a35: registerForProfileWritten = x; val a36: getCompilationStatus = x; val a37: splashScreen = x; val a38: iconView = x; val a39: iconAnimationStartMillis = x; val a40: iconAnimationDurationMillis = x; val a41: SplashScreenManager = x; val a42: AppStartup = x; val a43: SplashScreenView = x; val a44: setKeepOnScreen = x; val a45: installSplashScreens = x; val a46: splash = x; val a47: launch = x; val a48: startup = x; val a49: coldStart = x; val a50: view = x; val a51: remove = x; val a52: create = x; val a53: dependencies = x; val a54: android = x; val a55: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: SplashScreen = x; val a1: SplashScreenViewProvider = x; val a2: KeepOnScreenCondition = x; val a3: OnExitAnimationListener = x; val a4: AppInitializer = x; val a5: Initializer = x; val a6: FullyDrawnReporter = x; val a7: FullyDrawnReporterOwner = x; val a8: BaselineProfileRule = x; val a9: StartupMode = x; val a10: StartupTimingMetric = x; val a11: CompilationMode = x; val a12: MacrobenchmarkScope = x; val a13: ProfileInstaller = x; val a14: ProfileVerifier = x; val a15: ComponentActivity = x; val a16: Activity = x; val a17: Application = x; val a18: installSplashScreen = x; val a19: getSplashScreen = x; val a20: setKeepOnScreenCondition = x; val a21: setOnExitAnimationListener = x; val a22: clearOnExitAnimationListener = x; val a23: onSplashScreenExit = x; val a24: getIconView = x; val a25: getIconAnimationStartMillis = x; val a26: getIconAnimationDurationMillis = x; val a27: getIconAnimationStart = x; val a28: getIconAnimationDuration = x; val a29: setSplashScreenTheme = x; val a30: reportFullyDrawn = x; val a31: discoverAndInitialize = x; val a32: initializeComponent = x; val a33: isEagerlyInitialized = x; val a34: writeProfile = x; val a35: registerForProfileWritten = x; val a36: getCompilationStatus = x; val a37: splashScreen = x; val a38: iconView = x; val a39: iconAnimationStartMillis = x; val a40: iconAnimationDurationMillis = x; val a41: SplashScreenManager = x; val a42: AppStartup = x; val a43: SplashScreenView = x; val a44: setKeepOnScreen = x; val a45: installSplashScreens = x; val a46: splash = x; val a47: launch = x; val a48: startup = x; val a49: coldStart = x; val a50: view = x; val a51: remove = x; val a52: create = x; val a53: dependencies = x; val a54: android = x; val a55: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "windowSplashScreenBackground", "val", "windowSplashScreenAnimatedIcon", "val", "windowSplashScreenAnimationDuration", "val", "windowSplashScreenIconBackgroundColor", "val", "windowSplashScreenBrandingImage", "val", "windowSplashScreenBehavior", "val", "postSplashScreenTheme", "val", "val", "val", "FrameTimingMetric", "val", "MemoryUsageMetric", "val", "PowerMetric", "val", "TraceSectionMetric", "val", "addReporter", "val", "removeReporter", "val", "isFullyDrawnReported", "val", "fullyDrawnReported", "val", "setDecorFitsSystemWindows", "val", "enableEdgeToEdge", "val", "val", "val", "val", "measureRepeated", "val", "collect", "val", "val", "val", "val", "val", "val", "launch", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: windowSplashScreenBackground = x; val a1: windowSplashScreenAnimatedIcon = x; val a2: windowSplashScreenAnimationDuration = x; val a3: windowSplashScreenIconBackgroundColor = x; val a4: windowSplashScreenBrandingImage = x; val a5: windowSplashScreenBehavior = x; val a6: postSplashScreenTheme = x; val a7: splashScreenTheme = x; val a8: getSplashScreenTheme = x; val a9: FrameTimingMetric = x; val a10: MemoryUsageMetric = x; val a11: PowerMetric = x; val a12: TraceSectionMetric = x; val a13: addReporter = x; val a14: removeReporter = x; val a15: isFullyDrawnReported = x; val a16: fullyDrawnReported = x; val a17: setDecorFitsSystemWindows = x; val a18: enableEdgeToEdge = x; val a19: COLD = x; val a20: WARM = x; val a21: HOT = x; val a22: measureRepeated = x; val a23: collect = x; val a24: getInstance = x; val a25: SplashScreenTheme = x; val a26: addOnFullyDrawnListener = x; val a27: RESULT_CODE_PROFILE_VERIFIED_BY_IDMAP = x; val a28: splash = x; val a29: launch = x; val a30: startup = x; val a31: coldStart = x; val a32: view = x; val a33: remove = x; val a34: create = x; val a35: dependencies = x; val a36: android = x; val a37: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: windowSplashScreenBackground = x; val a1: windowSplashScreenAnimatedIcon = x; val a2: windowSplashScreenAnimationDuration = x; val a3: windowSplashScreenIconBackgroundColor = x; val a4: windowSplashScreenBrandingImage = x; val a5: windowSplashScreenBehavior = x; val a6: postSplashScreenTheme = x; val a7: splashScreenTheme = x; val a8: getSplashScreenTheme = x; val a9: FrameTimingMetric = x; val a10: MemoryUsageMetric = x; val a11: PowerMetric = x; val a12: TraceSectionMetric = x; val a13: addReporter = x; val a14: removeReporter = x; val a15: isFullyDrawnReported = x; val a16: fullyDrawnReported = x; val a17: setDecorFitsSystemWindows = x; val a18: enableEdgeToEdge = x; val a19: COLD = x; val a20: WARM = x; val a21: HOT = x; val a22: measureRepeated = x; val a23: collect = x; val a24: getInstance = x; val a25: SplashScreenTheme = x; val a26: addOnFullyDrawnListener = x; val a27: RESULT_CODE_PROFILE_VERIFIED_BY_IDMAP = x; val a28: splash = x; val a29: launch = x; val a30: startup = x; val a31: coldStart = x; val a32: view = x; val a33: remove = x; val a34: create = x; val a35: dependencies = x; val a36: android = x; val a37: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("SplashScreen", "null", "SplashScreenViewProvider", "null", "KeepOnScreenCondition", "null", "OnExitAnimationListener", "null", "AppInitializer", "null", "Initializer", "null", "FullyDrawnReporter", "null", "FullyDrawnReporterOwner", "null", "BaselineProfileRule", "null", "StartupMode", "null", "StartupTimingMetric", "null", "CompilationMode", "null", "MacrobenchmarkScope", "null", "ProfileInstaller", "null", "ProfileVerifier", "null", "ComponentActivity", "null", "Activity", "null", "Application", "null", "installSplashScreen", "null", "getSplashScreen", "null", "setKeepOnScreenCondition", "null", "setOnExitAnimationListener", "null", "clearOnExitAnimationListener", "null", "onSplashScreenExit", "null", "getIconView", "null", "getIconAnimationStartMillis", "null", "getIconAnimationDurationMillis", "null", "getIconAnimationStart", "null", "getIconAnimationDuration", "null", "setSplashScreenTheme", "null", "reportFullyDrawn", "null", "discoverAndInitialize", "null", "initializeComponent", "null", "isEagerlyInitialized", "null", "writeProfile", "null", "registerForProfileWritten", "null", "getCompilationStatus", "null", "splashScreen", "null", "iconView", "null", "iconAnimationStartMillis", "null", "iconAnimationDurationMillis", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("SplashScreen a0 = null; SplashScreenViewProvider a1 = null; KeepOnScreenCondition a2 = null; OnExitAnimationListener a3 = null; AppInitializer a4 = null; Initializer a5 = null; FullyDrawnReporter a6 = null; FullyDrawnReporterOwner a7 = null; BaselineProfileRule a8 = null; StartupMode a9 = null; StartupTimingMetric a10 = null; CompilationMode a11 = null; MacrobenchmarkScope a12 = null; ProfileInstaller a13 = null; ProfileVerifier a14 = null; ComponentActivity a15 = null; Activity a16 = null; Application a17 = null; installSplashScreen a18 = null; getSplashScreen a19 = null; setKeepOnScreenCondition a20 = null; setOnExitAnimationListener a21 = null; clearOnExitAnimationListener a22 = null; onSplashScreenExit a23 = null; getIconView a24 = null; getIconAnimationStartMillis a25 = null; getIconAnimationDurationMillis a26 = null; getIconAnimationStart a27 = null; getIconAnimationDuration a28 = null; setSplashScreenTheme a29 = null; reportFullyDrawn a30 = null; discoverAndInitialize a31 = null; initializeComponent a32 = null; isEagerlyInitialized a33 = null; writeProfile a34 = null; registerForProfileWritten a35 = null; getCompilationStatus a36 = null; splashScreen a37 = null; iconView a38 = null; iconAnimationStartMillis a39 = null; iconAnimationDurationMillis a40 = null; SplashScreenManager a41 = null; AppStartup a42 = null; SplashScreenView a43 = null; setKeepOnScreen a44 = null; installSplashScreens a45 = null; splash a46 = null; launch a47 = null; startup a48 = null; coldStart a49 = null; view a50 = null; remove a51 = null; create a52 = null; dependencies a53 = null; android a54 = null; androidx a55 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("SplashScreen a0 = null; SplashScreenViewProvider a1 = null; KeepOnScreenCondition a2 = null; OnExitAnimationListener a3 = null; AppInitializer a4 = null; Initializer a5 = null; FullyDrawnReporter a6 = null; FullyDrawnReporterOwner a7 = null; BaselineProfileRule a8 = null; StartupMode a9 = null; StartupTimingMetric a10 = null; CompilationMode a11 = null; MacrobenchmarkScope a12 = null; ProfileInstaller a13 = null; ProfileVerifier a14 = null; ComponentActivity a15 = null; Activity a16 = null; Application a17 = null; installSplashScreen a18 = null; getSplashScreen a19 = null; setKeepOnScreenCondition a20 = null; setOnExitAnimationListener a21 = null; clearOnExitAnimationListener a22 = null; onSplashScreenExit a23 = null; getIconView a24 = null; getIconAnimationStartMillis a25 = null; getIconAnimationDurationMillis a26 = null; getIconAnimationStart a27 = null; getIconAnimationDuration a28 = null; setSplashScreenTheme a29 = null; reportFullyDrawn a30 = null; discoverAndInitialize a31 = null; initializeComponent a32 = null; isEagerlyInitialized a33 = null; writeProfile a34 = null; registerForProfileWritten a35 = null; getCompilationStatus a36 = null; splashScreen a37 = null; iconView a38 = null; iconAnimationStartMillis a39 = null; iconAnimationDurationMillis a40 = null; SplashScreenManager a41 = null; AppStartup a42 = null; SplashScreenView a43 = null; setKeepOnScreen a44 = null; installSplashScreens a45 = null; splash a46 = null; launch a47 = null; startup a48 = null; coldStart a49 = null; view a50 = null; remove a51 = null; create a52 = null; dependencies a53 = null; android a54 = null; androidx a55 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("windowSplashScreenBackground", "null", "windowSplashScreenAnimatedIcon", "null", "windowSplashScreenAnimationDuration", "null", "windowSplashScreenIconBackgroundColor", "null", "windowSplashScreenBrandingImage", "null", "windowSplashScreenBehavior", "null", "postSplashScreenTheme", "null", "null", "null", "FrameTimingMetric", "null", "MemoryUsageMetric", "null", "PowerMetric", "null", "TraceSectionMetric", "null", "addReporter", "null", "removeReporter", "null", "isFullyDrawnReported", "null", "fullyDrawnReported", "null", "setDecorFitsSystemWindows", "null", "enableEdgeToEdge", "null", "null", "null", "null", "measureRepeated", "null", "collect", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("windowSplashScreenBackground a0 = null; windowSplashScreenAnimatedIcon a1 = null; windowSplashScreenAnimationDuration a2 = null; windowSplashScreenIconBackgroundColor a3 = null; windowSplashScreenBrandingImage a4 = null; windowSplashScreenBehavior a5 = null; postSplashScreenTheme a6 = null; splashScreenTheme a7 = null; getSplashScreenTheme a8 = null; FrameTimingMetric a9 = null; MemoryUsageMetric a10 = null; PowerMetric a11 = null; TraceSectionMetric a12 = null; addReporter a13 = null; removeReporter a14 = null; isFullyDrawnReported a15 = null; fullyDrawnReported a16 = null; setDecorFitsSystemWindows a17 = null; enableEdgeToEdge a18 = null; COLD a19 = null; WARM a20 = null; HOT a21 = null; measureRepeated a22 = null; collect a23 = null; getInstance a24 = null; SplashScreenTheme a25 = null; addOnFullyDrawnListener a26 = null; RESULT_CODE_PROFILE_VERIFIED_BY_IDMAP a27 = null; splash a28 = null; launch a29 = null; startup a30 = null; coldStart a31 = null; view a32 = null; remove a33 = null; create a34 = null; dependencies a35 = null; android a36 = null; androidx a37 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("windowSplashScreenBackground a0 = null; windowSplashScreenAnimatedIcon a1 = null; windowSplashScreenAnimationDuration a2 = null; windowSplashScreenIconBackgroundColor a3 = null; windowSplashScreenBrandingImage a4 = null; windowSplashScreenBehavior a5 = null; postSplashScreenTheme a6 = null; splashScreenTheme a7 = null; getSplashScreenTheme a8 = null; FrameTimingMetric a9 = null; MemoryUsageMetric a10 = null; PowerMetric a11 = null; TraceSectionMetric a12 = null; addReporter a13 = null; removeReporter a14 = null; isFullyDrawnReported a15 = null; fullyDrawnReported a16 = null; setDecorFitsSystemWindows a17 = null; enableEdgeToEdge a18 = null; COLD a19 = null; WARM a20 = null; HOT a21 = null; measureRepeated a22 = null; collect a23 = null; getInstance a24 = null; SplashScreenTheme a25 = null; addOnFullyDrawnListener a26 = null; RESULT_CODE_PROFILE_VERIFIED_BY_IDMAP a27 = null; splash a28 = null; launch a29 = null; startup a30 = null; coldStart a31 = null; view a32 = null; remove a33 = null; create a34 = null; dependencies a35 = null; android a36 = null; androidx a37 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "SplashScreen", "null", "val", "SplashScreenViewProvider", "null", "val", "KeepOnScreenCondition", "null", "val", "OnExitAnimationListener", "null", "val", "AppInitializer", "null", "val", "Initializer", "null", "val", "FullyDrawnReporter", "null", "val", "FullyDrawnReporterOwner", "null", "val", "BaselineProfileRule", "null", "val", "StartupMode", "null", "val", "StartupTimingMetric", "null", "val", "CompilationMode", "null", "val", "MacrobenchmarkScope", "null", "val", "ProfileInstaller", "null", "val", "ProfileVerifier", "null", "val", "ComponentActivity", "null", "val", "Activity", "null", "val", "Application", "null", "val", "installSplashScreen", "null", "val", "getSplashScreen", "null", "val", "setKeepOnScreenCondition", "null", "val", "setOnExitAnimationListener", "null", "val", "clearOnExitAnimationListener", "null", "val", "onSplashScreenExit", "null", "val", "getIconView", "null", "val", "getIconAnimationStartMillis", "null", "val", "getIconAnimationDurationMillis", "null", "val", "getIconAnimationStart", "null", "val", "getIconAnimationDuration", "null", "val", "setSplashScreenTheme", "null", "val", "reportFullyDrawn", "null", "val", "discoverAndInitialize", "null", "val", "initializeComponent", "null", "val", "isEagerlyInitialized", "null", "val", "writeProfile", "null", "val", "registerForProfileWritten", "null", "val", "getCompilationStatus", "null", "val", "splashScreen", "null", "val", "iconView", "null", "val", "iconAnimationStartMillis", "null", "val", "iconAnimationDurationMillis", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: SplashScreen = null; val a1: SplashScreenViewProvider = null; val a2: KeepOnScreenCondition = null; val a3: OnExitAnimationListener = null; val a4: AppInitializer = null; val a5: Initializer = null; val a6: FullyDrawnReporter = null; val a7: FullyDrawnReporterOwner = null; val a8: BaselineProfileRule = null; val a9: StartupMode = null; val a10: StartupTimingMetric = null; val a11: CompilationMode = null; val a12: MacrobenchmarkScope = null; val a13: ProfileInstaller = null; val a14: ProfileVerifier = null; val a15: ComponentActivity = null; val a16: Activity = null; val a17: Application = null; val a18: installSplashScreen = null; val a19: getSplashScreen = null; val a20: setKeepOnScreenCondition = null; val a21: setOnExitAnimationListener = null; val a22: clearOnExitAnimationListener = null; val a23: onSplashScreenExit = null; val a24: getIconView = null; val a25: getIconAnimationStartMillis = null; val a26: getIconAnimationDurationMillis = null; val a27: getIconAnimationStart = null; val a28: getIconAnimationDuration = null; val a29: setSplashScreenTheme = null; val a30: reportFullyDrawn = null; val a31: discoverAndInitialize = null; val a32: initializeComponent = null; val a33: isEagerlyInitialized = null; val a34: writeProfile = null; val a35: registerForProfileWritten = null; val a36: getCompilationStatus = null; val a37: splashScreen = null; val a38: iconView = null; val a39: iconAnimationStartMillis = null; val a40: iconAnimationDurationMillis = null; val a41: SplashScreenManager = null; val a42: AppStartup = null; val a43: SplashScreenView = null; val a44: setKeepOnScreen = null; val a45: installSplashScreens = null; val a46: splash = null; val a47: launch = null; val a48: startup = null; val a49: coldStart = null; val a50: view = null; val a51: remove = null; val a52: create = null; val a53: dependencies = null; val a54: android = null; val a55: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: SplashScreen = null; val a1: SplashScreenViewProvider = null; val a2: KeepOnScreenCondition = null; val a3: OnExitAnimationListener = null; val a4: AppInitializer = null; val a5: Initializer = null; val a6: FullyDrawnReporter = null; val a7: FullyDrawnReporterOwner = null; val a8: BaselineProfileRule = null; val a9: StartupMode = null; val a10: StartupTimingMetric = null; val a11: CompilationMode = null; val a12: MacrobenchmarkScope = null; val a13: ProfileInstaller = null; val a14: ProfileVerifier = null; val a15: ComponentActivity = null; val a16: Activity = null; val a17: Application = null; val a18: installSplashScreen = null; val a19: getSplashScreen = null; val a20: setKeepOnScreenCondition = null; val a21: setOnExitAnimationListener = null; val a22: clearOnExitAnimationListener = null; val a23: onSplashScreenExit = null; val a24: getIconView = null; val a25: getIconAnimationStartMillis = null; val a26: getIconAnimationDurationMillis = null; val a27: getIconAnimationStart = null; val a28: getIconAnimationDuration = null; val a29: setSplashScreenTheme = null; val a30: reportFullyDrawn = null; val a31: discoverAndInitialize = null; val a32: initializeComponent = null; val a33: isEagerlyInitialized = null; val a34: writeProfile = null; val a35: registerForProfileWritten = null; val a36: getCompilationStatus = null; val a37: splashScreen = null; val a38: iconView = null; val a39: iconAnimationStartMillis = null; val a40: iconAnimationDurationMillis = null; val a41: SplashScreenManager = null; val a42: AppStartup = null; val a43: SplashScreenView = null; val a44: setKeepOnScreen = null; val a45: installSplashScreens = null; val a46: splash = null; val a47: launch = null; val a48: startup = null; val a49: coldStart = null; val a50: view = null; val a51: remove = null; val a52: create = null; val a53: dependencies = null; val a54: android = null; val a55: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "windowSplashScreenBackground", "null", "val", "windowSplashScreenAnimatedIcon", "null", "val", "windowSplashScreenAnimationDuration", "null", "val", "windowSplashScreenIconBackgroundColor", "null", "val", "windowSplashScreenBrandingImage", "null", "val", "windowSplashScreenBehavior", "null", "val", "postSplashScreenTheme", "null", "val", "null", "val", "null", "val", "FrameTimingMetric", "null", "val", "MemoryUsageMetric", "null", "val", "PowerMetric", "null", "val", "TraceSectionMetric", "null", "val", "addReporter", "null", "val", "removeReporter", "null", "val", "isFullyDrawnReported", "null", "val", "fullyDrawnReported", "null", "val", "setDecorFitsSystemWindows", "null", "val", "enableEdgeToEdge", "null", "val", "null", "val", "null", "val", "null", "val", "measureRepeated", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: windowSplashScreenBackground = null; val a1: windowSplashScreenAnimatedIcon = null; val a2: windowSplashScreenAnimationDuration = null; val a3: windowSplashScreenIconBackgroundColor = null; val a4: windowSplashScreenBrandingImage = null; val a5: windowSplashScreenBehavior = null; val a6: postSplashScreenTheme = null; val a7: splashScreenTheme = null; val a8: getSplashScreenTheme = null; val a9: FrameTimingMetric = null; val a10: MemoryUsageMetric = null; val a11: PowerMetric = null; val a12: TraceSectionMetric = null; val a13: addReporter = null; val a14: removeReporter = null; val a15: isFullyDrawnReported = null; val a16: fullyDrawnReported = null; val a17: setDecorFitsSystemWindows = null; val a18: enableEdgeToEdge = null; val a19: COLD = null; val a20: WARM = null; val a21: HOT = null; val a22: measureRepeated = null; val a23: collect = null; val a24: getInstance = null; val a25: SplashScreenTheme = null; val a26: addOnFullyDrawnListener = null; val a27: RESULT_CODE_PROFILE_VERIFIED_BY_IDMAP = null; val a28: splash = null; val a29: launch = null; val a30: startup = null; val a31: coldStart = null; val a32: view = null; val a33: remove = null; val a34: create = null; val a35: dependencies = null; val a36: android = null; val a37: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: windowSplashScreenBackground = null; val a1: windowSplashScreenAnimatedIcon = null; val a2: windowSplashScreenAnimationDuration = null; val a3: windowSplashScreenIconBackgroundColor = null; val a4: windowSplashScreenBrandingImage = null; val a5: windowSplashScreenBehavior = null; val a6: postSplashScreenTheme = null; val a7: splashScreenTheme = null; val a8: getSplashScreenTheme = null; val a9: FrameTimingMetric = null; val a10: MemoryUsageMetric = null; val a11: PowerMetric = null; val a12: TraceSectionMetric = null; val a13: addReporter = null; val a14: removeReporter = null; val a15: isFullyDrawnReported = null; val a16: fullyDrawnReported = null; val a17: setDecorFitsSystemWindows = null; val a18: enableEdgeToEdge = null; val a19: COLD = null; val a20: WARM = null; val a21: HOT = null; val a22: measureRepeated = null; val a23: collect = null; val a24: getInstance = null; val a25: SplashScreenTheme = null; val a26: addOnFullyDrawnListener = null; val a27: RESULT_CODE_PROFILE_VERIFIED_BY_IDMAP = null; val a28: splash = null; val a29: launch = null; val a30: startup = null; val a31: coldStart = null; val a32: view = null; val a33: remove = null; val a34: create = null; val a35: dependencies = null; val a36: android = null; val a37: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun splash397JsSwiftGroovyObjc() {
        // v0.1.397 splash audit: JS window dyes as before and installSplashScreen stays plain, Swift installSplashScreen stays plain and ControlWidget dyes as before, Groovy SplashScreenViewProvider dyes, ObjC installSplashScreen stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = installSplashScreen; const a1 = SplashScreen; const a2 = setKeepOnScreenCondition; const a3 = windowSplashScreenBackground; const a4 = splash; const a5 = launch; const a6 = startup; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = installSplashScreen; const a1 = SplashScreen; const a2 = setKeepOnScreenCondition; const a3 = windowSplashScreenBackground; const a4 = splash; const a5 = launch; const a6 = startup; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = installSplashScreen; const a1 = SplashScreen; const a2 = setKeepOnScreenCondition; const a3 = windowSplashScreenBackground; const a4 = splash; const a5 = launch; const a6 = startup; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = installSplashScreen; const a1 = SplashScreen; const a2 = setKeepOnScreenCondition; const a3 = windowSplashScreenBackground; const a4 = splash; const a5 = launch; const a6 = startup; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: installSplashScreen = x; let a1: SplashScreen = x; let a2: setKeepOnScreenCondition = x; let a3: windowSplashScreenBackground = x; let a4: splash = x; let a5: launch = x; let a6: startup = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: installSplashScreen = x; let a1: SplashScreen = x; let a2: setKeepOnScreenCondition = x; let a3: windowSplashScreenBackground = x; let a4: splash = x; let a5: launch = x; let a6: startup = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: installSplashScreen = x; let a1: SplashScreen = x; let a2: setKeepOnScreenCondition = x; let a3: windowSplashScreenBackground = x; let a4: splash = x; let a5: launch = x; let a6: startup = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: installSplashScreen = x; let a1: SplashScreen = x; let a2: setKeepOnScreenCondition = x; let a3: windowSplashScreenBackground = x; let a4: splash = x; let a5: launch = x; let a6: startup = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "ControlWidget", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: ControlWidget = x; var a1: installSplashScreen = x; var a2: SplashScreen = x; var a3: setKeepOnScreenCondition = x; var a4: windowSplashScreenBackground = x; var a5: splash = x; var a6: launch = x; var a7: startup = x; var a8: foundation = x; var a9: widgetkit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ControlWidget = x; var a1: installSplashScreen = x; var a2: SplashScreen = x; var a3: setKeepOnScreenCondition = x; var a4: windowSplashScreenBackground = x; var a5: splash = x; var a6: launch = x; var a7: startup = x; var a8: foundation = x; var a9: widgetkit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "ControlWidget", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: ControlWidget = x; var a1: installSplashScreen = x; var a2: SplashScreen = x; var a3: setKeepOnScreenCondition = x; var a4: windowSplashScreenBackground = x; var a5: splash = x; var a6: launch = x; var a7: startup = x; var a8: foundation = x; var a9: widgetkit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ControlWidget = x; var a1: installSplashScreen = x; var a2: SplashScreen = x; var a3: setKeepOnScreenCondition = x; var a4: windowSplashScreenBackground = x; var a5: splash = x; var a6: launch = x; var a7: startup = x; var a8: foundation = x; var a9: widgetkit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("SplashScreen", "null", "SplashScreenViewProvider", "null", "KeepOnScreenCondition", "null", "OnExitAnimationListener", "null", "AppInitializer", "null", "Initializer", "null", "FullyDrawnReporter", "null", "FullyDrawnReporterOwner", "null", "BaselineProfileRule", "null", "StartupMode", "null", "StartupTimingMetric", "null", "CompilationMode", "null", "MacrobenchmarkScope", "null", "ProfileInstaller", "null", "ProfileVerifier", "null", "ComponentActivity", "null", "Activity", "null", "Application", "null", "installSplashScreen", "null", "getSplashScreen", "null", "setKeepOnScreenCondition", "null", "setOnExitAnimationListener", "null", "clearOnExitAnimationListener", "null", "onSplashScreenExit", "null", "getIconView", "null", "getIconAnimationStartMillis", "null", "getIconAnimationDurationMillis", "null", "getIconAnimationStart", "null", "getIconAnimationDuration", "null", "setSplashScreenTheme", "null", "reportFullyDrawn", "null", "discoverAndInitialize", "null", "initializeComponent", "null", "isEagerlyInitialized", "null", "writeProfile", "null", "registerForProfileWritten", "null", "getCompilationStatus", "null", "splashScreen", "null", "iconView", "null", "iconAnimationStartMillis", "null", "iconAnimationDurationMillis", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("SplashScreen a0 = null; SplashScreenViewProvider a1 = null; KeepOnScreenCondition a2 = null; OnExitAnimationListener a3 = null; AppInitializer a4 = null; Initializer a5 = null; FullyDrawnReporter a6 = null; FullyDrawnReporterOwner a7 = null; BaselineProfileRule a8 = null; StartupMode a9 = null; StartupTimingMetric a10 = null; CompilationMode a11 = null; MacrobenchmarkScope a12 = null; ProfileInstaller a13 = null; ProfileVerifier a14 = null; ComponentActivity a15 = null; Activity a16 = null; Application a17 = null; installSplashScreen a18 = null; getSplashScreen a19 = null; setKeepOnScreenCondition a20 = null; setOnExitAnimationListener a21 = null; clearOnExitAnimationListener a22 = null; onSplashScreenExit a23 = null; getIconView a24 = null; getIconAnimationStartMillis a25 = null; getIconAnimationDurationMillis a26 = null; getIconAnimationStart a27 = null; getIconAnimationDuration a28 = null; setSplashScreenTheme a29 = null; reportFullyDrawn a30 = null; discoverAndInitialize a31 = null; initializeComponent a32 = null; isEagerlyInitialized a33 = null; writeProfile a34 = null; registerForProfileWritten a35 = null; getCompilationStatus a36 = null; splashScreen a37 = null; iconView a38 = null; iconAnimationStartMillis a39 = null; iconAnimationDurationMillis a40 = null; SplashScreenManager a41 = null; AppStartup a42 = null; SplashScreenView a43 = null; setKeepOnScreen a44 = null; installSplashScreens a45 = null; splash a46 = null; launch a47 = null; startup a48 = null; coldStart a49 = null; view a50 = null; remove a51 = null; create a52 = null; dependencies a53 = null; android a54 = null; androidx a55 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("SplashScreen a0 = null; SplashScreenViewProvider a1 = null; KeepOnScreenCondition a2 = null; OnExitAnimationListener a3 = null; AppInitializer a4 = null; Initializer a5 = null; FullyDrawnReporter a6 = null; FullyDrawnReporterOwner a7 = null; BaselineProfileRule a8 = null; StartupMode a9 = null; StartupTimingMetric a10 = null; CompilationMode a11 = null; MacrobenchmarkScope a12 = null; ProfileInstaller a13 = null; ProfileVerifier a14 = null; ComponentActivity a15 = null; Activity a16 = null; Application a17 = null; installSplashScreen a18 = null; getSplashScreen a19 = null; setKeepOnScreenCondition a20 = null; setOnExitAnimationListener a21 = null; clearOnExitAnimationListener a22 = null; onSplashScreenExit a23 = null; getIconView a24 = null; getIconAnimationStartMillis a25 = null; getIconAnimationDurationMillis a26 = null; getIconAnimationStart a27 = null; getIconAnimationDuration a28 = null; setSplashScreenTheme a29 = null; reportFullyDrawn a30 = null; discoverAndInitialize a31 = null; initializeComponent a32 = null; isEagerlyInitialized a33 = null; writeProfile a34 = null; registerForProfileWritten a35 = null; getCompilationStatus a36 = null; splashScreen a37 = null; iconView a38 = null; iconAnimationStartMillis a39 = null; iconAnimationDurationMillis a40 = null; SplashScreenManager a41 = null; AppStartup a42 = null; SplashScreenView a43 = null; setKeepOnScreen a44 = null; installSplashScreens a45 = null; splash a46 = null; launch a47 = null; startup a48 = null; coldStart a49 = null; view a50 = null; remove a51 = null; create a52 = null; dependencies a53 = null; android a54 = null; androidx a55 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("windowSplashScreenBackground", "null", "windowSplashScreenAnimatedIcon", "null", "windowSplashScreenAnimationDuration", "null", "windowSplashScreenIconBackgroundColor", "null", "windowSplashScreenBrandingImage", "null", "windowSplashScreenBehavior", "null", "postSplashScreenTheme", "null", "null", "null", "FrameTimingMetric", "null", "MemoryUsageMetric", "null", "PowerMetric", "null", "TraceSectionMetric", "null", "addReporter", "null", "removeReporter", "null", "isFullyDrawnReported", "null", "fullyDrawnReported", "null", "setDecorFitsSystemWindows", "null", "enableEdgeToEdge", "null", "null", "null", "null", "measureRepeated", "null", "collect", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("windowSplashScreenBackground a0 = null; windowSplashScreenAnimatedIcon a1 = null; windowSplashScreenAnimationDuration a2 = null; windowSplashScreenIconBackgroundColor a3 = null; windowSplashScreenBrandingImage a4 = null; windowSplashScreenBehavior a5 = null; postSplashScreenTheme a6 = null; splashScreenTheme a7 = null; getSplashScreenTheme a8 = null; FrameTimingMetric a9 = null; MemoryUsageMetric a10 = null; PowerMetric a11 = null; TraceSectionMetric a12 = null; addReporter a13 = null; removeReporter a14 = null; isFullyDrawnReported a15 = null; fullyDrawnReported a16 = null; setDecorFitsSystemWindows a17 = null; enableEdgeToEdge a18 = null; COLD a19 = null; WARM a20 = null; HOT a21 = null; measureRepeated a22 = null; collect a23 = null; getInstance a24 = null; SplashScreenTheme a25 = null; addOnFullyDrawnListener a26 = null; RESULT_CODE_PROFILE_VERIFIED_BY_IDMAP a27 = null; splash a28 = null; launch a29 = null; startup a30 = null; coldStart a31 = null; view a32 = null; remove a33 = null; create a34 = null; dependencies a35 = null; android a36 = null; androidx a37 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("windowSplashScreenBackground a0 = null; windowSplashScreenAnimatedIcon a1 = null; windowSplashScreenAnimationDuration a2 = null; windowSplashScreenIconBackgroundColor a3 = null; windowSplashScreenBrandingImage a4 = null; windowSplashScreenBehavior a5 = null; postSplashScreenTheme a6 = null; splashScreenTheme a7 = null; getSplashScreenTheme a8 = null; FrameTimingMetric a9 = null; MemoryUsageMetric a10 = null; PowerMetric a11 = null; TraceSectionMetric a12 = null; addReporter a13 = null; removeReporter a14 = null; isFullyDrawnReported a15 = null; fullyDrawnReported a16 = null; setDecorFitsSystemWindows a17 = null; enableEdgeToEdge a18 = null; COLD a19 = null; WARM a20 = null; HOT a21 = null; measureRepeated a22 = null; collect a23 = null; getInstance a24 = null; SplashScreenTheme a25 = null; addOnFullyDrawnListener a26 = null; RESULT_CODE_PROFILE_VERIFIED_BY_IDMAP a27 = null; splash a28 = null; launch a29 = null; startup a30 = null; coldStart a31 = null; view a32 = null; remove a33 = null; create a34 = null; dependencies a35 = null; android a36 = null; androidx a37 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("installSplashScreen *a0 = nil; SplashScreen *a1 = nil; setKeepOnScreenCondition *a2 = nil; windowSplashScreenBackground *a3 = nil; splash *a4 = nil; launch *a5 = nil; startup *a6 = nil; foundation *a7 = nil; widgetkit *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("installSplashScreen *a0 = nil; SplashScreen *a1 = nil; setKeepOnScreenCondition *a2 = nil; windowSplashScreenBackground *a3 = nil; splash *a4 = nil; launch *a5 = nil; startup *a6 = nil; foundation *a7 = nil; widgetkit *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("installSplashScreen *a0 = nil; SplashScreen *a1 = nil; setKeepOnScreenCondition *a2 = nil; windowSplashScreenBackground *a3 = nil; splash *a4 = nil; launch *a5 = nil; startup *a6 = nil; foundation *a7 = nil; widgetkit *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("installSplashScreen *a0 = nil; SplashScreen *a1 = nil; setKeepOnScreenCondition *a2 = nil; windowSplashScreenBackground *a3 = nil; splash *a4 = nil; launch *a5 = nil; startup *a6 = nil; foundation *a7 = nil; widgetkit *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun splash397DartCsHtmlPythonConfirm() {
        // v0.1.397 splash audit: Dart installSplashScreen stays plain, C# installSplashScreen stays plain; HTML data-splash and splash dye as before, Python installSplashScreen stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: installSplashScreen = x; var a1: SplashScreen = x; var a2: setKeepOnScreenCondition = x; var a3: windowSplashScreenBackground = x; var a4: splash = x; var a5: launch = x; var a6: startup = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: installSplashScreen = x; var a1: SplashScreen = x; var a2: setKeepOnScreenCondition = x; var a3: windowSplashScreenBackground = x; var a4: splash = x; var a5: launch = x; var a6: startup = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: installSplashScreen = x; var a1: SplashScreen = x; var a2: setKeepOnScreenCondition = x; var a3: windowSplashScreenBackground = x; var a4: splash = x; var a5: launch = x; var a6: startup = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: installSplashScreen = x; var a1: SplashScreen = x; var a2: setKeepOnScreenCondition = x; var a3: windowSplashScreenBackground = x; var a4: splash = x; var a5: launch = x; var a6: startup = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("installSplashScreen a0 = null; SplashScreen a1 = null; setKeepOnScreenCondition a2 = null; windowSplashScreenBackground a3 = null; splash a4 = null; launch a5 = null; startup a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("installSplashScreen a0 = null; SplashScreen a1 = null; setKeepOnScreenCondition a2 = null; windowSplashScreenBackground a3 = null; splash a4 = null; launch a5 = null; startup a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("installSplashScreen a0 = null; SplashScreen a1 = null; setKeepOnScreenCondition a2 = null; windowSplashScreenBackground a3 = null; splash a4 = null; launch a5 = null; startup a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("installSplashScreen a0 = null; SplashScreen a1 = null; setKeepOnScreenCondition a2 = null; windowSplashScreenBackground a3 = null; splash a4 = null; launch a5 = null; startup a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-splash", "splash", "</div", "<script", "</script"),
            keywords("<div data-splash=\"app\" splash=\"x\"></div><script>const a = splash;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-splash=\"app\" splash=\"x\"></div><script>const a = splash;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-splash", "splash", "</div", "<script", "</script"),
            keywords("<div data-splash=\"app\" splash=\"x\"></div><script>const a = splash;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-splash=\"app\" splash=\"x\"></div><script>const a = splash;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = installSplashScreen\nb = setKeepOnScreenCondition\nc = splash\nd = launch\ne = startup\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = installSplashScreen\nb = setKeepOnScreenCondition\nc = splash\nd = launch\ne = startup\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = installSplashScreen\nb = setKeepOnScreenCondition\nc = splash\nd = launch\ne = startup\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = installSplashScreen\nb = setKeepOnScreenCondition\nc = splash\nd = launch\ne = startup\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: SplashScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SplashScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 397\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 397\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 397\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 397\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SplashScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SplashScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 397; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 397; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 397\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 397\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 397\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 397\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 397; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 397; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 397; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 397; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: SplashScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SplashScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 397\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 397\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 397\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 397\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SplashScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SplashScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 397; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 397; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 397\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 397\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 397\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 397\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 397; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 397; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 397; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 397; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("SplashScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SplashScreen true", SyntaxLanguage.PLAIN)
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
            keywords("SplashScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SplashScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
