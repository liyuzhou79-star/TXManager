package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageFoldTest: fold audit tests in
 * v0.1.362 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageFoldTest {

    @Test
    fun fold362KotlinJavaJs() {
        // v0.1.362 fold audit: Kotlin FoldingFeature and currentWindowAdaptiveInfo, Java ListDetailPaneScaffold, JS WindowInfoTracker stays plain, WindowInfoTracker dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "WindowInfoTracker", "val", "WindowLayoutInfo", "val", "DisplayFeature", "val", "FoldingFeature", "val", "WindowMetrics", "val", "WindowMetricsCalculator", "val", "WindowSizeClass", "val", "WindowWidthSizeClass", "val", "WindowHeightSizeClass", "val", "WindowAdaptiveInfo", "val", "WindowInfoTrackerCallbackAdapter", "val", "ExperimentalWindowApi", "val", "ExperimentalMaterial3WindowSizeClassApi", "val", "ExperimentalMaterial3AdaptiveApi", "val", "ListDetailPaneScaffold", "val", "SupportingPaneScaffold", "val", "ThreePaneScaffold", "val", "NavigableListDetailPaneScaffold", "val", "NavigableSupportingPaneScaffold", "val", "ListDetailPaneScaffoldRole", "val", "SupportingPaneScaffoldRole", "val", "ThreePaneScaffoldRole", "val", "PaneScaffoldDirective", "val", "PaneScaffoldValue", "val", "ThreePaneScaffoldValue", "val", "ListDetailPaneScaffoldNavigator", "val", "SupportingPaneScaffoldNavigator", "val", "ThreePaneScaffoldNavigator", "val", "PaneScaffoldNavigator", "val", "BackNavigationBehavior", "val", "PaneAdaptedValue", "val", "NavigationSuiteScaffold", "val", "NavigationSuiteScaffoldLayout", "val", "NavigationSuiteType", "val", "NavigationSuiteItem", "val", "NavigationSuiteItemColors", "val", "NavigationSuiteColors", "val", "NavigationSuiteDefaults", "val", "AdaptiveNavigationSuiteScaffold", "val", "NavigationRail", "val", "NavigationDrawer", "val", "ModalNavigationDrawer", "val", "PermanentNavigationDrawer", "val", "DismissibleNavigationDrawer", "val", "NavigationRailItem", "val", "NavigationDrawerItem", "val", "NavigationBarItem", "val", "SlidingPaneLayout", "val", "PanelSlideListener", "val", "DevicePosture", "val", "BookPosture", "val", "TabletopPosture", "val", "SplitController", "val", "SplitInfo", "val", "SplitPairFilter", "val", "SplitPairRule", "val", "SplitPlaceholderRule", "val", "ActivityFilter", "val", "ActivityRule", "val", "SplitAttributes", "val", "SplitAttributesCalculator", "val", "SplitAttributesCalculatorParams", "val", "SplitPinRule", "val", "TaskFragmentInfo", "val", "WindowManager", "val", "WindowInsets", "val", "DisplayCutout", "val", "calculateWindowSizeClass", "val", "currentWindowAdaptiveInfo", "val", "windowLayoutInfo", "val", "currentWindowMetrics", "val", "maximumWindowMetrics", "val", "computeCurrentWindowMetrics", "val", "computeMaximumWindowMetrics", "val", "calculatePaneScaffoldDirective", "val", "rememberListDetailPaneScaffoldNavigator", "val", "rememberSupportingPaneScaffoldNavigator", "val", "isSeparating", "val", "occlusionType", "val", "isBookPosture", "val", "isTabletopPosture", "val", "setSplitAttributesCalculator", "val", "clearSplitAttributesCalculator", "val", "isActivityEmbedded", "val", "openPane", "val", "closePane", "val", "isSlideable", "val", "setPanelSlideListener", "val", "STATE_FLAT", "val", "STATE_HALF_OPENED", "val", "ORIENTATION_HORIZONTAL", "val", "ORIENTATION_VERTICAL", "val", "OCCLUSION_TYPE_NONE", "val", "OCCLUSION_TYPE_FULL", "val", "LOCK_MODE_UNLOCKED", "val", "LOCK_MODE_LOCKED_CLOSED", "val", "LOCK_MODE_LOCKED_OPEN", "val", "WIDTH_DP_MEDIUM_LOWER_BOUND", "val", "WIDTH_DP_EXPANDED_LOWER_BOUND", "val", "HEIGHT_DP_MEDIUM_LOWER_BOUND", "val", "HEIGHT_DP_EXPANDED_LOWER_BOUND", "val", "Window", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: WindowInfoTracker = x; val a1: WindowLayoutInfo = x; val a2: DisplayFeature = x; val a3: FoldingFeature = x; val a4: WindowMetrics = x; val a5: WindowMetricsCalculator = x; val a6: WindowSizeClass = x; val a7: WindowWidthSizeClass = x; val a8: WindowHeightSizeClass = x; val a9: WindowAdaptiveInfo = x; val a10: WindowInfoTrackerCallbackAdapter = x; val a11: ExperimentalWindowApi = x; val a12: ExperimentalMaterial3WindowSizeClassApi = x; val a13: ExperimentalMaterial3AdaptiveApi = x; val a14: ListDetailPaneScaffold = x; val a15: SupportingPaneScaffold = x; val a16: ThreePaneScaffold = x; val a17: NavigableListDetailPaneScaffold = x; val a18: NavigableSupportingPaneScaffold = x; val a19: ListDetailPaneScaffoldRole = x; val a20: SupportingPaneScaffoldRole = x; val a21: ThreePaneScaffoldRole = x; val a22: PaneScaffoldDirective = x; val a23: PaneScaffoldValue = x; val a24: ThreePaneScaffoldValue = x; val a25: ListDetailPaneScaffoldNavigator = x; val a26: SupportingPaneScaffoldNavigator = x; val a27: ThreePaneScaffoldNavigator = x; val a28: PaneScaffoldNavigator = x; val a29: BackNavigationBehavior = x; val a30: PaneAdaptedValue = x; val a31: NavigationSuiteScaffold = x; val a32: NavigationSuiteScaffoldLayout = x; val a33: NavigationSuiteType = x; val a34: NavigationSuiteItem = x; val a35: NavigationSuiteItemColors = x; val a36: NavigationSuiteColors = x; val a37: NavigationSuiteDefaults = x; val a38: AdaptiveNavigationSuiteScaffold = x; val a39: NavigationRail = x; val a40: NavigationDrawer = x; val a41: ModalNavigationDrawer = x; val a42: PermanentNavigationDrawer = x; val a43: DismissibleNavigationDrawer = x; val a44: NavigationRailItem = x; val a45: NavigationDrawerItem = x; val a46: NavigationBarItem = x; val a47: SlidingPaneLayout = x; val a48: PanelSlideListener = x; val a49: DevicePosture = x; val a50: BookPosture = x; val a51: TabletopPosture = x; val a52: SplitController = x; val a53: SplitInfo = x; val a54: SplitPairFilter = x; val a55: SplitPairRule = x; val a56: SplitPlaceholderRule = x; val a57: ActivityFilter = x; val a58: ActivityRule = x; val a59: SplitAttributes = x; val a60: SplitAttributesCalculator = x; val a61: SplitAttributesCalculatorParams = x; val a62: SplitPinRule = x; val a63: TaskFragmentInfo = x; val a64: WindowManager = x; val a65: WindowInsets = x; val a66: DisplayCutout = x; val a67: calculateWindowSizeClass = x; val a68: currentWindowAdaptiveInfo = x; val a69: windowLayoutInfo = x; val a70: currentWindowMetrics = x; val a71: maximumWindowMetrics = x; val a72: computeCurrentWindowMetrics = x; val a73: computeMaximumWindowMetrics = x; val a74: calculatePaneScaffoldDirective = x; val a75: rememberListDetailPaneScaffoldNavigator = x; val a76: rememberSupportingPaneScaffoldNavigator = x; val a77: isSeparating = x; val a78: occlusionType = x; val a79: isBookPosture = x; val a80: isTabletopPosture = x; val a81: setSplitAttributesCalculator = x; val a82: clearSplitAttributesCalculator = x; val a83: isActivityEmbedded = x; val a84: openPane = x; val a85: closePane = x; val a86: isSlideable = x; val a87: setPanelSlideListener = x; val a88: STATE_FLAT = x; val a89: STATE_HALF_OPENED = x; val a90: ORIENTATION_HORIZONTAL = x; val a91: ORIENTATION_VERTICAL = x; val a92: OCCLUSION_TYPE_NONE = x; val a93: OCCLUSION_TYPE_FULL = x; val a94: LOCK_MODE_UNLOCKED = x; val a95: LOCK_MODE_LOCKED_CLOSED = x; val a96: LOCK_MODE_LOCKED_OPEN = x; val a97: WIDTH_DP_MEDIUM_LOWER_BOUND = x; val a98: WIDTH_DP_EXPANDED_LOWER_BOUND = x; val a99: HEIGHT_DP_MEDIUM_LOWER_BOUND = x; val a100: HEIGHT_DP_EXPANDED_LOWER_BOUND = x; val a101: Window = x; val a102: Pane = x; val a103: Foldable = x; val a104: Hinge = x; val a105: Posture = x; val a106: Compact = x; val a107: Medium = x; val a108: Expanded = x; val a109: Primary = x; val a110: Secondary = x; val a111: state = x; val a112: orientation = x; val a113: bounds = x; val a114: width = x; val a115: height = x; val a116: window = x; val a117: foldable = x; val a118: androidx = x; val a119: adaptive = x; val a120: material3 = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WindowInfoTracker = x; val a1: WindowLayoutInfo = x; val a2: DisplayFeature = x; val a3: FoldingFeature = x; val a4: WindowMetrics = x; val a5: WindowMetricsCalculator = x; val a6: WindowSizeClass = x; val a7: WindowWidthSizeClass = x; val a8: WindowHeightSizeClass = x; val a9: WindowAdaptiveInfo = x; val a10: WindowInfoTrackerCallbackAdapter = x; val a11: ExperimentalWindowApi = x; val a12: ExperimentalMaterial3WindowSizeClassApi = x; val a13: ExperimentalMaterial3AdaptiveApi = x; val a14: ListDetailPaneScaffold = x; val a15: SupportingPaneScaffold = x; val a16: ThreePaneScaffold = x; val a17: NavigableListDetailPaneScaffold = x; val a18: NavigableSupportingPaneScaffold = x; val a19: ListDetailPaneScaffoldRole = x; val a20: SupportingPaneScaffoldRole = x; val a21: ThreePaneScaffoldRole = x; val a22: PaneScaffoldDirective = x; val a23: PaneScaffoldValue = x; val a24: ThreePaneScaffoldValue = x; val a25: ListDetailPaneScaffoldNavigator = x; val a26: SupportingPaneScaffoldNavigator = x; val a27: ThreePaneScaffoldNavigator = x; val a28: PaneScaffoldNavigator = x; val a29: BackNavigationBehavior = x; val a30: PaneAdaptedValue = x; val a31: NavigationSuiteScaffold = x; val a32: NavigationSuiteScaffoldLayout = x; val a33: NavigationSuiteType = x; val a34: NavigationSuiteItem = x; val a35: NavigationSuiteItemColors = x; val a36: NavigationSuiteColors = x; val a37: NavigationSuiteDefaults = x; val a38: AdaptiveNavigationSuiteScaffold = x; val a39: NavigationRail = x; val a40: NavigationDrawer = x; val a41: ModalNavigationDrawer = x; val a42: PermanentNavigationDrawer = x; val a43: DismissibleNavigationDrawer = x; val a44: NavigationRailItem = x; val a45: NavigationDrawerItem = x; val a46: NavigationBarItem = x; val a47: SlidingPaneLayout = x; val a48: PanelSlideListener = x; val a49: DevicePosture = x; val a50: BookPosture = x; val a51: TabletopPosture = x; val a52: SplitController = x; val a53: SplitInfo = x; val a54: SplitPairFilter = x; val a55: SplitPairRule = x; val a56: SplitPlaceholderRule = x; val a57: ActivityFilter = x; val a58: ActivityRule = x; val a59: SplitAttributes = x; val a60: SplitAttributesCalculator = x; val a61: SplitAttributesCalculatorParams = x; val a62: SplitPinRule = x; val a63: TaskFragmentInfo = x; val a64: WindowManager = x; val a65: WindowInsets = x; val a66: DisplayCutout = x; val a67: calculateWindowSizeClass = x; val a68: currentWindowAdaptiveInfo = x; val a69: windowLayoutInfo = x; val a70: currentWindowMetrics = x; val a71: maximumWindowMetrics = x; val a72: computeCurrentWindowMetrics = x; val a73: computeMaximumWindowMetrics = x; val a74: calculatePaneScaffoldDirective = x; val a75: rememberListDetailPaneScaffoldNavigator = x; val a76: rememberSupportingPaneScaffoldNavigator = x; val a77: isSeparating = x; val a78: occlusionType = x; val a79: isBookPosture = x; val a80: isTabletopPosture = x; val a81: setSplitAttributesCalculator = x; val a82: clearSplitAttributesCalculator = x; val a83: isActivityEmbedded = x; val a84: openPane = x; val a85: closePane = x; val a86: isSlideable = x; val a87: setPanelSlideListener = x; val a88: STATE_FLAT = x; val a89: STATE_HALF_OPENED = x; val a90: ORIENTATION_HORIZONTAL = x; val a91: ORIENTATION_VERTICAL = x; val a92: OCCLUSION_TYPE_NONE = x; val a93: OCCLUSION_TYPE_FULL = x; val a94: LOCK_MODE_UNLOCKED = x; val a95: LOCK_MODE_LOCKED_CLOSED = x; val a96: LOCK_MODE_LOCKED_OPEN = x; val a97: WIDTH_DP_MEDIUM_LOWER_BOUND = x; val a98: WIDTH_DP_EXPANDED_LOWER_BOUND = x; val a99: HEIGHT_DP_MEDIUM_LOWER_BOUND = x; val a100: HEIGHT_DP_EXPANDED_LOWER_BOUND = x; val a101: Window = x; val a102: Pane = x; val a103: Foldable = x; val a104: Hinge = x; val a105: Posture = x; val a106: Compact = x; val a107: Medium = x; val a108: Expanded = x; val a109: Primary = x; val a110: Secondary = x; val a111: state = x; val a112: orientation = x; val a113: bounds = x; val a114: width = x; val a115: height = x; val a116: window = x; val a117: foldable = x; val a118: androidx = x; val a119: adaptive = x; val a120: material3 = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "WindowInfoTracker", "val", "FoldingFeature", "val", "WindowLayoutInfo", "val", "WindowSizeClass", "val", "ListDetailPaneScaffold", "val", "NavigationSuiteScaffold", "val", "SlidingPaneLayout", "val", "calculateWindowSizeClass", "val", "currentWindowAdaptiveInfo", "val", "STATE_FLAT", "val", "Window", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: WindowInfoTracker = x; val a1: FoldingFeature = x; val a2: WindowLayoutInfo = x; val a3: WindowSizeClass = x; val a4: ListDetailPaneScaffold = x; val a5: NavigationSuiteScaffold = x; val a6: SlidingPaneLayout = x; val a7: calculateWindowSizeClass = x; val a8: currentWindowAdaptiveInfo = x; val a9: STATE_FLAT = x; val a10: Window = x; val a11: Pane = x; val a12: Foldable = x; val a13: window = x; val a14: foldable = x; val a15: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WindowInfoTracker = x; val a1: FoldingFeature = x; val a2: WindowLayoutInfo = x; val a3: WindowSizeClass = x; val a4: ListDetailPaneScaffold = x; val a5: NavigationSuiteScaffold = x; val a6: SlidingPaneLayout = x; val a7: calculateWindowSizeClass = x; val a8: currentWindowAdaptiveInfo = x; val a9: STATE_FLAT = x; val a10: Window = x; val a11: Pane = x; val a12: Foldable = x; val a13: window = x; val a14: foldable = x; val a15: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("WindowInfoTracker", "null", "WindowLayoutInfo", "null", "DisplayFeature", "null", "FoldingFeature", "null", "WindowMetrics", "null", "WindowMetricsCalculator", "null", "WindowSizeClass", "null", "WindowWidthSizeClass", "null", "WindowHeightSizeClass", "null", "WindowAdaptiveInfo", "null", "WindowInfoTrackerCallbackAdapter", "null", "ExperimentalWindowApi", "null", "ExperimentalMaterial3WindowSizeClassApi", "null", "ExperimentalMaterial3AdaptiveApi", "null", "ListDetailPaneScaffold", "null", "SupportingPaneScaffold", "null", "ThreePaneScaffold", "null", "NavigableListDetailPaneScaffold", "null", "NavigableSupportingPaneScaffold", "null", "ListDetailPaneScaffoldRole", "null", "SupportingPaneScaffoldRole", "null", "ThreePaneScaffoldRole", "null", "PaneScaffoldDirective", "null", "PaneScaffoldValue", "null", "ThreePaneScaffoldValue", "null", "ListDetailPaneScaffoldNavigator", "null", "SupportingPaneScaffoldNavigator", "null", "ThreePaneScaffoldNavigator", "null", "PaneScaffoldNavigator", "null", "BackNavigationBehavior", "null", "PaneAdaptedValue", "null", "NavigationSuiteScaffold", "null", "NavigationSuiteScaffoldLayout", "null", "NavigationSuiteType", "null", "NavigationSuiteItem", "null", "NavigationSuiteItemColors", "null", "NavigationSuiteColors", "null", "NavigationSuiteDefaults", "null", "AdaptiveNavigationSuiteScaffold", "null", "NavigationRail", "null", "NavigationDrawer", "null", "ModalNavigationDrawer", "null", "PermanentNavigationDrawer", "null", "DismissibleNavigationDrawer", "null", "NavigationRailItem", "null", "NavigationDrawerItem", "null", "NavigationBarItem", "null", "SlidingPaneLayout", "null", "PanelSlideListener", "null", "DevicePosture", "null", "BookPosture", "null", "TabletopPosture", "null", "SplitController", "null", "SplitInfo", "null", "SplitPairFilter", "null", "SplitPairRule", "null", "SplitPlaceholderRule", "null", "ActivityFilter", "null", "ActivityRule", "null", "SplitAttributes", "null", "SplitAttributesCalculator", "null", "SplitAttributesCalculatorParams", "null", "SplitPinRule", "null", "TaskFragmentInfo", "null", "WindowManager", "null", "WindowInsets", "null", "DisplayCutout", "null", "calculateWindowSizeClass", "null", "currentWindowAdaptiveInfo", "null", "windowLayoutInfo", "null", "currentWindowMetrics", "null", "maximumWindowMetrics", "null", "computeCurrentWindowMetrics", "null", "computeMaximumWindowMetrics", "null", "calculatePaneScaffoldDirective", "null", "rememberListDetailPaneScaffoldNavigator", "null", "rememberSupportingPaneScaffoldNavigator", "null", "isSeparating", "null", "occlusionType", "null", "isBookPosture", "null", "isTabletopPosture", "null", "setSplitAttributesCalculator", "null", "clearSplitAttributesCalculator", "null", "isActivityEmbedded", "null", "openPane", "null", "closePane", "null", "isSlideable", "null", "setPanelSlideListener", "null", "STATE_FLAT", "null", "STATE_HALF_OPENED", "null", "ORIENTATION_HORIZONTAL", "null", "ORIENTATION_VERTICAL", "null", "OCCLUSION_TYPE_NONE", "null", "OCCLUSION_TYPE_FULL", "null", "LOCK_MODE_UNLOCKED", "null", "LOCK_MODE_LOCKED_CLOSED", "null", "LOCK_MODE_LOCKED_OPEN", "null", "WIDTH_DP_MEDIUM_LOWER_BOUND", "null", "WIDTH_DP_EXPANDED_LOWER_BOUND", "null", "HEIGHT_DP_MEDIUM_LOWER_BOUND", "null", "HEIGHT_DP_EXPANDED_LOWER_BOUND", "null", "Window", "null", "null", "null", "null", "null", "null", "null", "null", "Primary", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("WindowInfoTracker a0 = null; WindowLayoutInfo a1 = null; DisplayFeature a2 = null; FoldingFeature a3 = null; WindowMetrics a4 = null; WindowMetricsCalculator a5 = null; WindowSizeClass a6 = null; WindowWidthSizeClass a7 = null; WindowHeightSizeClass a8 = null; WindowAdaptiveInfo a9 = null; WindowInfoTrackerCallbackAdapter a10 = null; ExperimentalWindowApi a11 = null; ExperimentalMaterial3WindowSizeClassApi a12 = null; ExperimentalMaterial3AdaptiveApi a13 = null; ListDetailPaneScaffold a14 = null; SupportingPaneScaffold a15 = null; ThreePaneScaffold a16 = null; NavigableListDetailPaneScaffold a17 = null; NavigableSupportingPaneScaffold a18 = null; ListDetailPaneScaffoldRole a19 = null; SupportingPaneScaffoldRole a20 = null; ThreePaneScaffoldRole a21 = null; PaneScaffoldDirective a22 = null; PaneScaffoldValue a23 = null; ThreePaneScaffoldValue a24 = null; ListDetailPaneScaffoldNavigator a25 = null; SupportingPaneScaffoldNavigator a26 = null; ThreePaneScaffoldNavigator a27 = null; PaneScaffoldNavigator a28 = null; BackNavigationBehavior a29 = null; PaneAdaptedValue a30 = null; NavigationSuiteScaffold a31 = null; NavigationSuiteScaffoldLayout a32 = null; NavigationSuiteType a33 = null; NavigationSuiteItem a34 = null; NavigationSuiteItemColors a35 = null; NavigationSuiteColors a36 = null; NavigationSuiteDefaults a37 = null; AdaptiveNavigationSuiteScaffold a38 = null; NavigationRail a39 = null; NavigationDrawer a40 = null; ModalNavigationDrawer a41 = null; PermanentNavigationDrawer a42 = null; DismissibleNavigationDrawer a43 = null; NavigationRailItem a44 = null; NavigationDrawerItem a45 = null; NavigationBarItem a46 = null; SlidingPaneLayout a47 = null; PanelSlideListener a48 = null; DevicePosture a49 = null; BookPosture a50 = null; TabletopPosture a51 = null; SplitController a52 = null; SplitInfo a53 = null; SplitPairFilter a54 = null; SplitPairRule a55 = null; SplitPlaceholderRule a56 = null; ActivityFilter a57 = null; ActivityRule a58 = null; SplitAttributes a59 = null; SplitAttributesCalculator a60 = null; SplitAttributesCalculatorParams a61 = null; SplitPinRule a62 = null; TaskFragmentInfo a63 = null; WindowManager a64 = null; WindowInsets a65 = null; DisplayCutout a66 = null; calculateWindowSizeClass a67 = null; currentWindowAdaptiveInfo a68 = null; windowLayoutInfo a69 = null; currentWindowMetrics a70 = null; maximumWindowMetrics a71 = null; computeCurrentWindowMetrics a72 = null; computeMaximumWindowMetrics a73 = null; calculatePaneScaffoldDirective a74 = null; rememberListDetailPaneScaffoldNavigator a75 = null; rememberSupportingPaneScaffoldNavigator a76 = null; isSeparating a77 = null; occlusionType a78 = null; isBookPosture a79 = null; isTabletopPosture a80 = null; setSplitAttributesCalculator a81 = null; clearSplitAttributesCalculator a82 = null; isActivityEmbedded a83 = null; openPane a84 = null; closePane a85 = null; isSlideable a86 = null; setPanelSlideListener a87 = null; STATE_FLAT a88 = null; STATE_HALF_OPENED a89 = null; ORIENTATION_HORIZONTAL a90 = null; ORIENTATION_VERTICAL a91 = null; OCCLUSION_TYPE_NONE a92 = null; OCCLUSION_TYPE_FULL a93 = null; LOCK_MODE_UNLOCKED a94 = null; LOCK_MODE_LOCKED_CLOSED a95 = null; LOCK_MODE_LOCKED_OPEN a96 = null; WIDTH_DP_MEDIUM_LOWER_BOUND a97 = null; WIDTH_DP_EXPANDED_LOWER_BOUND a98 = null; HEIGHT_DP_MEDIUM_LOWER_BOUND a99 = null; HEIGHT_DP_EXPANDED_LOWER_BOUND a100 = null; Window a101 = null; Pane a102 = null; Foldable a103 = null; Hinge a104 = null; Posture a105 = null; Compact a106 = null; Medium a107 = null; Expanded a108 = null; Primary a109 = null; Secondary a110 = null; state a111 = null; orientation a112 = null; bounds a113 = null; width a114 = null; height a115 = null; window a116 = null; foldable a117 = null; androidx a118 = null; adaptive a119 = null; material3 a120 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("WindowInfoTracker a0 = null; WindowLayoutInfo a1 = null; DisplayFeature a2 = null; FoldingFeature a3 = null; WindowMetrics a4 = null; WindowMetricsCalculator a5 = null; WindowSizeClass a6 = null; WindowWidthSizeClass a7 = null; WindowHeightSizeClass a8 = null; WindowAdaptiveInfo a9 = null; WindowInfoTrackerCallbackAdapter a10 = null; ExperimentalWindowApi a11 = null; ExperimentalMaterial3WindowSizeClassApi a12 = null; ExperimentalMaterial3AdaptiveApi a13 = null; ListDetailPaneScaffold a14 = null; SupportingPaneScaffold a15 = null; ThreePaneScaffold a16 = null; NavigableListDetailPaneScaffold a17 = null; NavigableSupportingPaneScaffold a18 = null; ListDetailPaneScaffoldRole a19 = null; SupportingPaneScaffoldRole a20 = null; ThreePaneScaffoldRole a21 = null; PaneScaffoldDirective a22 = null; PaneScaffoldValue a23 = null; ThreePaneScaffoldValue a24 = null; ListDetailPaneScaffoldNavigator a25 = null; SupportingPaneScaffoldNavigator a26 = null; ThreePaneScaffoldNavigator a27 = null; PaneScaffoldNavigator a28 = null; BackNavigationBehavior a29 = null; PaneAdaptedValue a30 = null; NavigationSuiteScaffold a31 = null; NavigationSuiteScaffoldLayout a32 = null; NavigationSuiteType a33 = null; NavigationSuiteItem a34 = null; NavigationSuiteItemColors a35 = null; NavigationSuiteColors a36 = null; NavigationSuiteDefaults a37 = null; AdaptiveNavigationSuiteScaffold a38 = null; NavigationRail a39 = null; NavigationDrawer a40 = null; ModalNavigationDrawer a41 = null; PermanentNavigationDrawer a42 = null; DismissibleNavigationDrawer a43 = null; NavigationRailItem a44 = null; NavigationDrawerItem a45 = null; NavigationBarItem a46 = null; SlidingPaneLayout a47 = null; PanelSlideListener a48 = null; DevicePosture a49 = null; BookPosture a50 = null; TabletopPosture a51 = null; SplitController a52 = null; SplitInfo a53 = null; SplitPairFilter a54 = null; SplitPairRule a55 = null; SplitPlaceholderRule a56 = null; ActivityFilter a57 = null; ActivityRule a58 = null; SplitAttributes a59 = null; SplitAttributesCalculator a60 = null; SplitAttributesCalculatorParams a61 = null; SplitPinRule a62 = null; TaskFragmentInfo a63 = null; WindowManager a64 = null; WindowInsets a65 = null; DisplayCutout a66 = null; calculateWindowSizeClass a67 = null; currentWindowAdaptiveInfo a68 = null; windowLayoutInfo a69 = null; currentWindowMetrics a70 = null; maximumWindowMetrics a71 = null; computeCurrentWindowMetrics a72 = null; computeMaximumWindowMetrics a73 = null; calculatePaneScaffoldDirective a74 = null; rememberListDetailPaneScaffoldNavigator a75 = null; rememberSupportingPaneScaffoldNavigator a76 = null; isSeparating a77 = null; occlusionType a78 = null; isBookPosture a79 = null; isTabletopPosture a80 = null; setSplitAttributesCalculator a81 = null; clearSplitAttributesCalculator a82 = null; isActivityEmbedded a83 = null; openPane a84 = null; closePane a85 = null; isSlideable a86 = null; setPanelSlideListener a87 = null; STATE_FLAT a88 = null; STATE_HALF_OPENED a89 = null; ORIENTATION_HORIZONTAL a90 = null; ORIENTATION_VERTICAL a91 = null; OCCLUSION_TYPE_NONE a92 = null; OCCLUSION_TYPE_FULL a93 = null; LOCK_MODE_UNLOCKED a94 = null; LOCK_MODE_LOCKED_CLOSED a95 = null; LOCK_MODE_LOCKED_OPEN a96 = null; WIDTH_DP_MEDIUM_LOWER_BOUND a97 = null; WIDTH_DP_EXPANDED_LOWER_BOUND a98 = null; HEIGHT_DP_MEDIUM_LOWER_BOUND a99 = null; HEIGHT_DP_EXPANDED_LOWER_BOUND a100 = null; Window a101 = null; Pane a102 = null; Foldable a103 = null; Hinge a104 = null; Posture a105 = null; Compact a106 = null; Medium a107 = null; Expanded a108 = null; Primary a109 = null; Secondary a110 = null; state a111 = null; orientation a112 = null; bounds a113 = null; width a114 = null; height a115 = null; window a116 = null; foldable a117 = null; androidx a118 = null; adaptive a119 = null; material3 a120 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("WindowInfoTracker", "null", "FoldingFeature", "null", "WindowLayoutInfo", "null", "WindowSizeClass", "null", "ListDetailPaneScaffold", "null", "NavigationSuiteScaffold", "null", "SlidingPaneLayout", "null", "calculateWindowSizeClass", "null", "currentWindowAdaptiveInfo", "null", "STATE_FLAT", "null", "Window", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("WindowInfoTracker a0 = null; FoldingFeature a1 = null; WindowLayoutInfo a2 = null; WindowSizeClass a3 = null; ListDetailPaneScaffold a4 = null; NavigationSuiteScaffold a5 = null; SlidingPaneLayout a6 = null; calculateWindowSizeClass a7 = null; currentWindowAdaptiveInfo a8 = null; STATE_FLAT a9 = null; Window a10 = null; Pane a11 = null; Foldable a12 = null; window a13 = null; foldable a14 = null; androidx a15 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("WindowInfoTracker a0 = null; FoldingFeature a1 = null; WindowLayoutInfo a2 = null; WindowSizeClass a3 = null; ListDetailPaneScaffold a4 = null; NavigationSuiteScaffold a5 = null; SlidingPaneLayout a6 = null; calculateWindowSizeClass a7 = null; currentWindowAdaptiveInfo a8 = null; STATE_FLAT a9 = null; Window a10 = null; Pane a11 = null; Foldable a12 = null; window a13 = null; foldable a14 = null; androidx a15 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "window", "const", "const", "const", "true"),
            keywords("const a0 = WindowInfoTracker; const a1 = FoldingFeature; const a2 = WindowLayoutInfo; const a3 = WindowSizeClass; const a4 = UISplitViewController; const a5 = FoldableDisplay; const a6 = window; const a7 = foldable; const a8 = adaptive; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = WindowInfoTracker; const a1 = FoldingFeature; const a2 = WindowLayoutInfo; const a3 = WindowSizeClass; const a4 = UISplitViewController; const a5 = FoldableDisplay; const a6 = window; const a7 = foldable; const a8 = adaptive; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "window", "const", "const", "const", "true"),
            keywords("const a0 = WindowInfoTracker; const a1 = FoldingFeature; const a2 = WindowSizeClass; const a3 = UISplitViewController; const a4 = window; const a5 = foldable; const a6 = adaptive; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = WindowInfoTracker; const a1 = FoldingFeature; const a2 = WindowSizeClass; const a3 = UISplitViewController; const a4 = window; const a5 = foldable; const a6 = adaptive; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "window", "let", "let", "const", "boolean", "true"),
            keywords("let a0: WindowInfoTracker = x; let a1: FoldingFeature = x; let a2: WindowLayoutInfo = x; let a3: WindowSizeClass = x; let a4: UISplitViewController = x; let a5: FoldableDisplay = x; let a6: window = x; let a7: foldable = x; let a8: adaptive = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: WindowInfoTracker = x; let a1: FoldingFeature = x; let a2: WindowLayoutInfo = x; let a3: WindowSizeClass = x; let a4: UISplitViewController = x; let a5: FoldableDisplay = x; let a6: window = x; let a7: foldable = x; let a8: adaptive = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "window", "let", "let", "const", "boolean", "true"),
            keywords("let a0: WindowInfoTracker = x; let a1: FoldingFeature = x; let a2: WindowSizeClass = x; let a3: UISplitViewController = x; let a4: window = x; let a5: foldable = x; let a6: adaptive = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: WindowInfoTracker = x; let a1: FoldingFeature = x; let a2: WindowSizeClass = x; let a3: UISplitViewController = x; let a4: window = x; let a5: foldable = x; let a6: adaptive = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
    }

    @Test
    fun fold362SwiftDartScalaGroovyObjc() {
        // v0.1.362 fold audit: Swift UISplitViewController stays plain and traitCollectionDidChange dyes as before, Dart WindowInfoTracker stays plain, Scala FoldingFeature, Groovy FoldingFeature, ObjC UISplitViewController stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "UITraitCollection", "var", "UIUserInterfaceSizeClass", "var", "var", "var", "horizontalSizeClass", "var", "verticalSizeClass", "var", "traitCollectionDidChange", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: UISplitViewController = x; var a1: UITraitCollection = x; var a2: UIUserInterfaceSizeClass = x; var a3: WindowInfoTracker = x; var a4: FoldingFeature = x; var a5: horizontalSizeClass = x; var a6: verticalSizeClass = x; var a7: traitCollectionDidChange = x; var a8: preferredDisplayMode = x; var a9: ipad = x; var a10: splitview = x; var a11: window = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UISplitViewController = x; var a1: UITraitCollection = x; var a2: UIUserInterfaceSizeClass = x; var a3: WindowInfoTracker = x; var a4: FoldingFeature = x; var a5: horizontalSizeClass = x; var a6: verticalSizeClass = x; var a7: traitCollectionDidChange = x; var a8: preferredDisplayMode = x; var a9: ipad = x; var a10: splitview = x; var a11: window = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "UITraitCollection", "var", "horizontalSizeClass", "var", "traitCollectionDidChange", "var", "var", "var", "let", "true"),
            keywords("var a0: UISplitViewController = x; var a1: UITraitCollection = x; var a2: horizontalSizeClass = x; var a3: traitCollectionDidChange = x; var a4: ipad = x; var a5: splitview = x; var a6: window = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UISplitViewController = x; var a1: UITraitCollection = x; var a2: horizontalSizeClass = x; var a3: traitCollectionDidChange = x; var a4: ipad = x; var a5: splitview = x; var a6: window = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "MediaQueryData", "var", "var", "var", "var", "true"),
            keywords("var a0: WindowInfoTracker = x; var a1: FoldingFeature = x; var a2: WindowLayoutInfo = x; var a3: WindowSizeClass = x; var a4: FoldableDisplay = x; var a5: MediaQueryData = x; var a6: flutter = x; var a7: foldable = x; var a8: window = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WindowInfoTracker = x; var a1: FoldingFeature = x; var a2: WindowLayoutInfo = x; var a3: WindowSizeClass = x; var a4: FoldableDisplay = x; var a5: MediaQueryData = x; var a6: flutter = x; var a7: foldable = x; var a8: window = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: WindowInfoTracker = x; var a1: FoldingFeature = x; var a2: WindowSizeClass = x; var a3: FoldableDisplay = x; var a4: flutter = x; var a5: foldable = x; var a6: window = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WindowInfoTracker = x; var a1: FoldingFeature = x; var a2: WindowSizeClass = x; var a3: FoldableDisplay = x; var a4: flutter = x; var a5: foldable = x; var a6: window = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "WindowInfoTracker", "null", "val", "WindowLayoutInfo", "null", "val", "DisplayFeature", "null", "val", "FoldingFeature", "null", "val", "WindowMetrics", "null", "val", "WindowMetricsCalculator", "null", "val", "WindowSizeClass", "null", "val", "WindowWidthSizeClass", "null", "val", "WindowHeightSizeClass", "null", "val", "WindowAdaptiveInfo", "null", "val", "WindowInfoTrackerCallbackAdapter", "null", "val", "ExperimentalWindowApi", "null", "val", "ExperimentalMaterial3WindowSizeClassApi", "null", "val", "ExperimentalMaterial3AdaptiveApi", "null", "val", "ListDetailPaneScaffold", "null", "val", "SupportingPaneScaffold", "null", "val", "ThreePaneScaffold", "null", "val", "NavigableListDetailPaneScaffold", "null", "val", "NavigableSupportingPaneScaffold", "null", "val", "ListDetailPaneScaffoldRole", "null", "val", "SupportingPaneScaffoldRole", "null", "val", "ThreePaneScaffoldRole", "null", "val", "PaneScaffoldDirective", "null", "val", "PaneScaffoldValue", "null", "val", "ThreePaneScaffoldValue", "null", "val", "ListDetailPaneScaffoldNavigator", "null", "val", "SupportingPaneScaffoldNavigator", "null", "val", "ThreePaneScaffoldNavigator", "null", "val", "PaneScaffoldNavigator", "null", "val", "BackNavigationBehavior", "null", "val", "PaneAdaptedValue", "null", "val", "NavigationSuiteScaffold", "null", "val", "NavigationSuiteScaffoldLayout", "null", "val", "NavigationSuiteType", "null", "val", "NavigationSuiteItem", "null", "val", "NavigationSuiteItemColors", "null", "val", "NavigationSuiteColors", "null", "val", "NavigationSuiteDefaults", "null", "val", "AdaptiveNavigationSuiteScaffold", "null", "val", "NavigationRail", "null", "val", "NavigationDrawer", "null", "val", "ModalNavigationDrawer", "null", "val", "PermanentNavigationDrawer", "null", "val", "DismissibleNavigationDrawer", "null", "val", "NavigationRailItem", "null", "val", "NavigationDrawerItem", "null", "val", "NavigationBarItem", "null", "val", "SlidingPaneLayout", "null", "val", "PanelSlideListener", "null", "val", "DevicePosture", "null", "val", "BookPosture", "null", "val", "TabletopPosture", "null", "val", "SplitController", "null", "val", "SplitInfo", "null", "val", "SplitPairFilter", "null", "val", "SplitPairRule", "null", "val", "SplitPlaceholderRule", "null", "val", "ActivityFilter", "null", "val", "ActivityRule", "null", "val", "SplitAttributes", "null", "val", "SplitAttributesCalculator", "null", "val", "SplitAttributesCalculatorParams", "null", "val", "SplitPinRule", "null", "val", "TaskFragmentInfo", "null", "val", "WindowManager", "null", "val", "WindowInsets", "null", "val", "DisplayCutout", "null", "val", "calculateWindowSizeClass", "null", "val", "currentWindowAdaptiveInfo", "null", "val", "windowLayoutInfo", "null", "val", "currentWindowMetrics", "null", "val", "maximumWindowMetrics", "null", "val", "computeCurrentWindowMetrics", "null", "val", "computeMaximumWindowMetrics", "null", "val", "calculatePaneScaffoldDirective", "null", "val", "rememberListDetailPaneScaffoldNavigator", "null", "val", "rememberSupportingPaneScaffoldNavigator", "null", "val", "isSeparating", "null", "val", "occlusionType", "null", "val", "isBookPosture", "null", "val", "isTabletopPosture", "null", "val", "setSplitAttributesCalculator", "null", "val", "clearSplitAttributesCalculator", "null", "val", "isActivityEmbedded", "null", "val", "openPane", "null", "val", "closePane", "null", "val", "isSlideable", "null", "val", "setPanelSlideListener", "null", "val", "STATE_FLAT", "null", "val", "STATE_HALF_OPENED", "null", "val", "ORIENTATION_HORIZONTAL", "null", "val", "ORIENTATION_VERTICAL", "null", "val", "OCCLUSION_TYPE_NONE", "null", "val", "OCCLUSION_TYPE_FULL", "null", "val", "LOCK_MODE_UNLOCKED", "null", "val", "LOCK_MODE_LOCKED_CLOSED", "null", "val", "LOCK_MODE_LOCKED_OPEN", "null", "val", "WIDTH_DP_MEDIUM_LOWER_BOUND", "null", "val", "WIDTH_DP_EXPANDED_LOWER_BOUND", "null", "val", "HEIGHT_DP_MEDIUM_LOWER_BOUND", "null", "val", "HEIGHT_DP_EXPANDED_LOWER_BOUND", "null", "val", "Window", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "Primary", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: WindowInfoTracker = null; val a1: WindowLayoutInfo = null; val a2: DisplayFeature = null; val a3: FoldingFeature = null; val a4: WindowMetrics = null; val a5: WindowMetricsCalculator = null; val a6: WindowSizeClass = null; val a7: WindowWidthSizeClass = null; val a8: WindowHeightSizeClass = null; val a9: WindowAdaptiveInfo = null; val a10: WindowInfoTrackerCallbackAdapter = null; val a11: ExperimentalWindowApi = null; val a12: ExperimentalMaterial3WindowSizeClassApi = null; val a13: ExperimentalMaterial3AdaptiveApi = null; val a14: ListDetailPaneScaffold = null; val a15: SupportingPaneScaffold = null; val a16: ThreePaneScaffold = null; val a17: NavigableListDetailPaneScaffold = null; val a18: NavigableSupportingPaneScaffold = null; val a19: ListDetailPaneScaffoldRole = null; val a20: SupportingPaneScaffoldRole = null; val a21: ThreePaneScaffoldRole = null; val a22: PaneScaffoldDirective = null; val a23: PaneScaffoldValue = null; val a24: ThreePaneScaffoldValue = null; val a25: ListDetailPaneScaffoldNavigator = null; val a26: SupportingPaneScaffoldNavigator = null; val a27: ThreePaneScaffoldNavigator = null; val a28: PaneScaffoldNavigator = null; val a29: BackNavigationBehavior = null; val a30: PaneAdaptedValue = null; val a31: NavigationSuiteScaffold = null; val a32: NavigationSuiteScaffoldLayout = null; val a33: NavigationSuiteType = null; val a34: NavigationSuiteItem = null; val a35: NavigationSuiteItemColors = null; val a36: NavigationSuiteColors = null; val a37: NavigationSuiteDefaults = null; val a38: AdaptiveNavigationSuiteScaffold = null; val a39: NavigationRail = null; val a40: NavigationDrawer = null; val a41: ModalNavigationDrawer = null; val a42: PermanentNavigationDrawer = null; val a43: DismissibleNavigationDrawer = null; val a44: NavigationRailItem = null; val a45: NavigationDrawerItem = null; val a46: NavigationBarItem = null; val a47: SlidingPaneLayout = null; val a48: PanelSlideListener = null; val a49: DevicePosture = null; val a50: BookPosture = null; val a51: TabletopPosture = null; val a52: SplitController = null; val a53: SplitInfo = null; val a54: SplitPairFilter = null; val a55: SplitPairRule = null; val a56: SplitPlaceholderRule = null; val a57: ActivityFilter = null; val a58: ActivityRule = null; val a59: SplitAttributes = null; val a60: SplitAttributesCalculator = null; val a61: SplitAttributesCalculatorParams = null; val a62: SplitPinRule = null; val a63: TaskFragmentInfo = null; val a64: WindowManager = null; val a65: WindowInsets = null; val a66: DisplayCutout = null; val a67: calculateWindowSizeClass = null; val a68: currentWindowAdaptiveInfo = null; val a69: windowLayoutInfo = null; val a70: currentWindowMetrics = null; val a71: maximumWindowMetrics = null; val a72: computeCurrentWindowMetrics = null; val a73: computeMaximumWindowMetrics = null; val a74: calculatePaneScaffoldDirective = null; val a75: rememberListDetailPaneScaffoldNavigator = null; val a76: rememberSupportingPaneScaffoldNavigator = null; val a77: isSeparating = null; val a78: occlusionType = null; val a79: isBookPosture = null; val a80: isTabletopPosture = null; val a81: setSplitAttributesCalculator = null; val a82: clearSplitAttributesCalculator = null; val a83: isActivityEmbedded = null; val a84: openPane = null; val a85: closePane = null; val a86: isSlideable = null; val a87: setPanelSlideListener = null; val a88: STATE_FLAT = null; val a89: STATE_HALF_OPENED = null; val a90: ORIENTATION_HORIZONTAL = null; val a91: ORIENTATION_VERTICAL = null; val a92: OCCLUSION_TYPE_NONE = null; val a93: OCCLUSION_TYPE_FULL = null; val a94: LOCK_MODE_UNLOCKED = null; val a95: LOCK_MODE_LOCKED_CLOSED = null; val a96: LOCK_MODE_LOCKED_OPEN = null; val a97: WIDTH_DP_MEDIUM_LOWER_BOUND = null; val a98: WIDTH_DP_EXPANDED_LOWER_BOUND = null; val a99: HEIGHT_DP_MEDIUM_LOWER_BOUND = null; val a100: HEIGHT_DP_EXPANDED_LOWER_BOUND = null; val a101: Window = null; val a102: Pane = null; val a103: Foldable = null; val a104: Hinge = null; val a105: Posture = null; val a106: Compact = null; val a107: Medium = null; val a108: Expanded = null; val a109: Primary = null; val a110: Secondary = null; val a111: state = null; val a112: orientation = null; val a113: bounds = null; val a114: width = null; val a115: height = null; val a116: window = null; val a117: foldable = null; val a118: androidx = null; val a119: adaptive = null; val a120: material3 = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WindowInfoTracker = null; val a1: WindowLayoutInfo = null; val a2: DisplayFeature = null; val a3: FoldingFeature = null; val a4: WindowMetrics = null; val a5: WindowMetricsCalculator = null; val a6: WindowSizeClass = null; val a7: WindowWidthSizeClass = null; val a8: WindowHeightSizeClass = null; val a9: WindowAdaptiveInfo = null; val a10: WindowInfoTrackerCallbackAdapter = null; val a11: ExperimentalWindowApi = null; val a12: ExperimentalMaterial3WindowSizeClassApi = null; val a13: ExperimentalMaterial3AdaptiveApi = null; val a14: ListDetailPaneScaffold = null; val a15: SupportingPaneScaffold = null; val a16: ThreePaneScaffold = null; val a17: NavigableListDetailPaneScaffold = null; val a18: NavigableSupportingPaneScaffold = null; val a19: ListDetailPaneScaffoldRole = null; val a20: SupportingPaneScaffoldRole = null; val a21: ThreePaneScaffoldRole = null; val a22: PaneScaffoldDirective = null; val a23: PaneScaffoldValue = null; val a24: ThreePaneScaffoldValue = null; val a25: ListDetailPaneScaffoldNavigator = null; val a26: SupportingPaneScaffoldNavigator = null; val a27: ThreePaneScaffoldNavigator = null; val a28: PaneScaffoldNavigator = null; val a29: BackNavigationBehavior = null; val a30: PaneAdaptedValue = null; val a31: NavigationSuiteScaffold = null; val a32: NavigationSuiteScaffoldLayout = null; val a33: NavigationSuiteType = null; val a34: NavigationSuiteItem = null; val a35: NavigationSuiteItemColors = null; val a36: NavigationSuiteColors = null; val a37: NavigationSuiteDefaults = null; val a38: AdaptiveNavigationSuiteScaffold = null; val a39: NavigationRail = null; val a40: NavigationDrawer = null; val a41: ModalNavigationDrawer = null; val a42: PermanentNavigationDrawer = null; val a43: DismissibleNavigationDrawer = null; val a44: NavigationRailItem = null; val a45: NavigationDrawerItem = null; val a46: NavigationBarItem = null; val a47: SlidingPaneLayout = null; val a48: PanelSlideListener = null; val a49: DevicePosture = null; val a50: BookPosture = null; val a51: TabletopPosture = null; val a52: SplitController = null; val a53: SplitInfo = null; val a54: SplitPairFilter = null; val a55: SplitPairRule = null; val a56: SplitPlaceholderRule = null; val a57: ActivityFilter = null; val a58: ActivityRule = null; val a59: SplitAttributes = null; val a60: SplitAttributesCalculator = null; val a61: SplitAttributesCalculatorParams = null; val a62: SplitPinRule = null; val a63: TaskFragmentInfo = null; val a64: WindowManager = null; val a65: WindowInsets = null; val a66: DisplayCutout = null; val a67: calculateWindowSizeClass = null; val a68: currentWindowAdaptiveInfo = null; val a69: windowLayoutInfo = null; val a70: currentWindowMetrics = null; val a71: maximumWindowMetrics = null; val a72: computeCurrentWindowMetrics = null; val a73: computeMaximumWindowMetrics = null; val a74: calculatePaneScaffoldDirective = null; val a75: rememberListDetailPaneScaffoldNavigator = null; val a76: rememberSupportingPaneScaffoldNavigator = null; val a77: isSeparating = null; val a78: occlusionType = null; val a79: isBookPosture = null; val a80: isTabletopPosture = null; val a81: setSplitAttributesCalculator = null; val a82: clearSplitAttributesCalculator = null; val a83: isActivityEmbedded = null; val a84: openPane = null; val a85: closePane = null; val a86: isSlideable = null; val a87: setPanelSlideListener = null; val a88: STATE_FLAT = null; val a89: STATE_HALF_OPENED = null; val a90: ORIENTATION_HORIZONTAL = null; val a91: ORIENTATION_VERTICAL = null; val a92: OCCLUSION_TYPE_NONE = null; val a93: OCCLUSION_TYPE_FULL = null; val a94: LOCK_MODE_UNLOCKED = null; val a95: LOCK_MODE_LOCKED_CLOSED = null; val a96: LOCK_MODE_LOCKED_OPEN = null; val a97: WIDTH_DP_MEDIUM_LOWER_BOUND = null; val a98: WIDTH_DP_EXPANDED_LOWER_BOUND = null; val a99: HEIGHT_DP_MEDIUM_LOWER_BOUND = null; val a100: HEIGHT_DP_EXPANDED_LOWER_BOUND = null; val a101: Window = null; val a102: Pane = null; val a103: Foldable = null; val a104: Hinge = null; val a105: Posture = null; val a106: Compact = null; val a107: Medium = null; val a108: Expanded = null; val a109: Primary = null; val a110: Secondary = null; val a111: state = null; val a112: orientation = null; val a113: bounds = null; val a114: width = null; val a115: height = null; val a116: window = null; val a117: foldable = null; val a118: androidx = null; val a119: adaptive = null; val a120: material3 = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "WindowInfoTracker", "null", "val", "FoldingFeature", "null", "val", "WindowLayoutInfo", "null", "val", "WindowSizeClass", "null", "val", "ListDetailPaneScaffold", "null", "val", "NavigationSuiteScaffold", "null", "val", "SlidingPaneLayout", "null", "val", "calculateWindowSizeClass", "null", "val", "currentWindowAdaptiveInfo", "null", "val", "STATE_FLAT", "null", "val", "Window", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: WindowInfoTracker = null; val a1: FoldingFeature = null; val a2: WindowLayoutInfo = null; val a3: WindowSizeClass = null; val a4: ListDetailPaneScaffold = null; val a5: NavigationSuiteScaffold = null; val a6: SlidingPaneLayout = null; val a7: calculateWindowSizeClass = null; val a8: currentWindowAdaptiveInfo = null; val a9: STATE_FLAT = null; val a10: Window = null; val a11: Pane = null; val a12: Foldable = null; val a13: window = null; val a14: foldable = null; val a15: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WindowInfoTracker = null; val a1: FoldingFeature = null; val a2: WindowLayoutInfo = null; val a3: WindowSizeClass = null; val a4: ListDetailPaneScaffold = null; val a5: NavigationSuiteScaffold = null; val a6: SlidingPaneLayout = null; val a7: calculateWindowSizeClass = null; val a8: currentWindowAdaptiveInfo = null; val a9: STATE_FLAT = null; val a10: Window = null; val a11: Pane = null; val a12: Foldable = null; val a13: window = null; val a14: foldable = null; val a15: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("WindowInfoTracker", "null", "WindowLayoutInfo", "null", "DisplayFeature", "null", "FoldingFeature", "null", "WindowMetrics", "null", "WindowMetricsCalculator", "null", "WindowSizeClass", "null", "WindowWidthSizeClass", "null", "WindowHeightSizeClass", "null", "WindowAdaptiveInfo", "null", "WindowInfoTrackerCallbackAdapter", "null", "ExperimentalWindowApi", "null", "ExperimentalMaterial3WindowSizeClassApi", "null", "ExperimentalMaterial3AdaptiveApi", "null", "ListDetailPaneScaffold", "null", "SupportingPaneScaffold", "null", "ThreePaneScaffold", "null", "NavigableListDetailPaneScaffold", "null", "NavigableSupportingPaneScaffold", "null", "ListDetailPaneScaffoldRole", "null", "SupportingPaneScaffoldRole", "null", "ThreePaneScaffoldRole", "null", "PaneScaffoldDirective", "null", "PaneScaffoldValue", "null", "ThreePaneScaffoldValue", "null", "ListDetailPaneScaffoldNavigator", "null", "SupportingPaneScaffoldNavigator", "null", "ThreePaneScaffoldNavigator", "null", "PaneScaffoldNavigator", "null", "BackNavigationBehavior", "null", "PaneAdaptedValue", "null", "NavigationSuiteScaffold", "null", "NavigationSuiteScaffoldLayout", "null", "NavigationSuiteType", "null", "NavigationSuiteItem", "null", "NavigationSuiteItemColors", "null", "NavigationSuiteColors", "null", "NavigationSuiteDefaults", "null", "AdaptiveNavigationSuiteScaffold", "null", "NavigationRail", "null", "NavigationDrawer", "null", "ModalNavigationDrawer", "null", "PermanentNavigationDrawer", "null", "DismissibleNavigationDrawer", "null", "NavigationRailItem", "null", "NavigationDrawerItem", "null", "NavigationBarItem", "null", "SlidingPaneLayout", "null", "PanelSlideListener", "null", "DevicePosture", "null", "BookPosture", "null", "TabletopPosture", "null", "SplitController", "null", "SplitInfo", "null", "SplitPairFilter", "null", "SplitPairRule", "null", "SplitPlaceholderRule", "null", "ActivityFilter", "null", "ActivityRule", "null", "SplitAttributes", "null", "SplitAttributesCalculator", "null", "SplitAttributesCalculatorParams", "null", "SplitPinRule", "null", "TaskFragmentInfo", "null", "WindowManager", "null", "WindowInsets", "null", "DisplayCutout", "null", "calculateWindowSizeClass", "null", "currentWindowAdaptiveInfo", "null", "windowLayoutInfo", "null", "currentWindowMetrics", "null", "maximumWindowMetrics", "null", "computeCurrentWindowMetrics", "null", "computeMaximumWindowMetrics", "null", "calculatePaneScaffoldDirective", "null", "rememberListDetailPaneScaffoldNavigator", "null", "rememberSupportingPaneScaffoldNavigator", "null", "isSeparating", "null", "occlusionType", "null", "isBookPosture", "null", "isTabletopPosture", "null", "setSplitAttributesCalculator", "null", "clearSplitAttributesCalculator", "null", "isActivityEmbedded", "null", "openPane", "null", "closePane", "null", "isSlideable", "null", "setPanelSlideListener", "null", "STATE_FLAT", "null", "STATE_HALF_OPENED", "null", "ORIENTATION_HORIZONTAL", "null", "ORIENTATION_VERTICAL", "null", "OCCLUSION_TYPE_NONE", "null", "OCCLUSION_TYPE_FULL", "null", "LOCK_MODE_UNLOCKED", "null", "LOCK_MODE_LOCKED_CLOSED", "null", "LOCK_MODE_LOCKED_OPEN", "null", "WIDTH_DP_MEDIUM_LOWER_BOUND", "null", "WIDTH_DP_EXPANDED_LOWER_BOUND", "null", "HEIGHT_DP_MEDIUM_LOWER_BOUND", "null", "HEIGHT_DP_EXPANDED_LOWER_BOUND", "null", "Window", "null", "null", "null", "null", "null", "null", "null", "null", "Primary", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("WindowInfoTracker a0 = null; WindowLayoutInfo a1 = null; DisplayFeature a2 = null; FoldingFeature a3 = null; WindowMetrics a4 = null; WindowMetricsCalculator a5 = null; WindowSizeClass a6 = null; WindowWidthSizeClass a7 = null; WindowHeightSizeClass a8 = null; WindowAdaptiveInfo a9 = null; WindowInfoTrackerCallbackAdapter a10 = null; ExperimentalWindowApi a11 = null; ExperimentalMaterial3WindowSizeClassApi a12 = null; ExperimentalMaterial3AdaptiveApi a13 = null; ListDetailPaneScaffold a14 = null; SupportingPaneScaffold a15 = null; ThreePaneScaffold a16 = null; NavigableListDetailPaneScaffold a17 = null; NavigableSupportingPaneScaffold a18 = null; ListDetailPaneScaffoldRole a19 = null; SupportingPaneScaffoldRole a20 = null; ThreePaneScaffoldRole a21 = null; PaneScaffoldDirective a22 = null; PaneScaffoldValue a23 = null; ThreePaneScaffoldValue a24 = null; ListDetailPaneScaffoldNavigator a25 = null; SupportingPaneScaffoldNavigator a26 = null; ThreePaneScaffoldNavigator a27 = null; PaneScaffoldNavigator a28 = null; BackNavigationBehavior a29 = null; PaneAdaptedValue a30 = null; NavigationSuiteScaffold a31 = null; NavigationSuiteScaffoldLayout a32 = null; NavigationSuiteType a33 = null; NavigationSuiteItem a34 = null; NavigationSuiteItemColors a35 = null; NavigationSuiteColors a36 = null; NavigationSuiteDefaults a37 = null; AdaptiveNavigationSuiteScaffold a38 = null; NavigationRail a39 = null; NavigationDrawer a40 = null; ModalNavigationDrawer a41 = null; PermanentNavigationDrawer a42 = null; DismissibleNavigationDrawer a43 = null; NavigationRailItem a44 = null; NavigationDrawerItem a45 = null; NavigationBarItem a46 = null; SlidingPaneLayout a47 = null; PanelSlideListener a48 = null; DevicePosture a49 = null; BookPosture a50 = null; TabletopPosture a51 = null; SplitController a52 = null; SplitInfo a53 = null; SplitPairFilter a54 = null; SplitPairRule a55 = null; SplitPlaceholderRule a56 = null; ActivityFilter a57 = null; ActivityRule a58 = null; SplitAttributes a59 = null; SplitAttributesCalculator a60 = null; SplitAttributesCalculatorParams a61 = null; SplitPinRule a62 = null; TaskFragmentInfo a63 = null; WindowManager a64 = null; WindowInsets a65 = null; DisplayCutout a66 = null; calculateWindowSizeClass a67 = null; currentWindowAdaptiveInfo a68 = null; windowLayoutInfo a69 = null; currentWindowMetrics a70 = null; maximumWindowMetrics a71 = null; computeCurrentWindowMetrics a72 = null; computeMaximumWindowMetrics a73 = null; calculatePaneScaffoldDirective a74 = null; rememberListDetailPaneScaffoldNavigator a75 = null; rememberSupportingPaneScaffoldNavigator a76 = null; isSeparating a77 = null; occlusionType a78 = null; isBookPosture a79 = null; isTabletopPosture a80 = null; setSplitAttributesCalculator a81 = null; clearSplitAttributesCalculator a82 = null; isActivityEmbedded a83 = null; openPane a84 = null; closePane a85 = null; isSlideable a86 = null; setPanelSlideListener a87 = null; STATE_FLAT a88 = null; STATE_HALF_OPENED a89 = null; ORIENTATION_HORIZONTAL a90 = null; ORIENTATION_VERTICAL a91 = null; OCCLUSION_TYPE_NONE a92 = null; OCCLUSION_TYPE_FULL a93 = null; LOCK_MODE_UNLOCKED a94 = null; LOCK_MODE_LOCKED_CLOSED a95 = null; LOCK_MODE_LOCKED_OPEN a96 = null; WIDTH_DP_MEDIUM_LOWER_BOUND a97 = null; WIDTH_DP_EXPANDED_LOWER_BOUND a98 = null; HEIGHT_DP_MEDIUM_LOWER_BOUND a99 = null; HEIGHT_DP_EXPANDED_LOWER_BOUND a100 = null; Window a101 = null; Pane a102 = null; Foldable a103 = null; Hinge a104 = null; Posture a105 = null; Compact a106 = null; Medium a107 = null; Expanded a108 = null; Primary a109 = null; Secondary a110 = null; state a111 = null; orientation a112 = null; bounds a113 = null; width a114 = null; height a115 = null; window a116 = null; foldable a117 = null; androidx a118 = null; adaptive a119 = null; material3 a120 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("WindowInfoTracker a0 = null; WindowLayoutInfo a1 = null; DisplayFeature a2 = null; FoldingFeature a3 = null; WindowMetrics a4 = null; WindowMetricsCalculator a5 = null; WindowSizeClass a6 = null; WindowWidthSizeClass a7 = null; WindowHeightSizeClass a8 = null; WindowAdaptiveInfo a9 = null; WindowInfoTrackerCallbackAdapter a10 = null; ExperimentalWindowApi a11 = null; ExperimentalMaterial3WindowSizeClassApi a12 = null; ExperimentalMaterial3AdaptiveApi a13 = null; ListDetailPaneScaffold a14 = null; SupportingPaneScaffold a15 = null; ThreePaneScaffold a16 = null; NavigableListDetailPaneScaffold a17 = null; NavigableSupportingPaneScaffold a18 = null; ListDetailPaneScaffoldRole a19 = null; SupportingPaneScaffoldRole a20 = null; ThreePaneScaffoldRole a21 = null; PaneScaffoldDirective a22 = null; PaneScaffoldValue a23 = null; ThreePaneScaffoldValue a24 = null; ListDetailPaneScaffoldNavigator a25 = null; SupportingPaneScaffoldNavigator a26 = null; ThreePaneScaffoldNavigator a27 = null; PaneScaffoldNavigator a28 = null; BackNavigationBehavior a29 = null; PaneAdaptedValue a30 = null; NavigationSuiteScaffold a31 = null; NavigationSuiteScaffoldLayout a32 = null; NavigationSuiteType a33 = null; NavigationSuiteItem a34 = null; NavigationSuiteItemColors a35 = null; NavigationSuiteColors a36 = null; NavigationSuiteDefaults a37 = null; AdaptiveNavigationSuiteScaffold a38 = null; NavigationRail a39 = null; NavigationDrawer a40 = null; ModalNavigationDrawer a41 = null; PermanentNavigationDrawer a42 = null; DismissibleNavigationDrawer a43 = null; NavigationRailItem a44 = null; NavigationDrawerItem a45 = null; NavigationBarItem a46 = null; SlidingPaneLayout a47 = null; PanelSlideListener a48 = null; DevicePosture a49 = null; BookPosture a50 = null; TabletopPosture a51 = null; SplitController a52 = null; SplitInfo a53 = null; SplitPairFilter a54 = null; SplitPairRule a55 = null; SplitPlaceholderRule a56 = null; ActivityFilter a57 = null; ActivityRule a58 = null; SplitAttributes a59 = null; SplitAttributesCalculator a60 = null; SplitAttributesCalculatorParams a61 = null; SplitPinRule a62 = null; TaskFragmentInfo a63 = null; WindowManager a64 = null; WindowInsets a65 = null; DisplayCutout a66 = null; calculateWindowSizeClass a67 = null; currentWindowAdaptiveInfo a68 = null; windowLayoutInfo a69 = null; currentWindowMetrics a70 = null; maximumWindowMetrics a71 = null; computeCurrentWindowMetrics a72 = null; computeMaximumWindowMetrics a73 = null; calculatePaneScaffoldDirective a74 = null; rememberListDetailPaneScaffoldNavigator a75 = null; rememberSupportingPaneScaffoldNavigator a76 = null; isSeparating a77 = null; occlusionType a78 = null; isBookPosture a79 = null; isTabletopPosture a80 = null; setSplitAttributesCalculator a81 = null; clearSplitAttributesCalculator a82 = null; isActivityEmbedded a83 = null; openPane a84 = null; closePane a85 = null; isSlideable a86 = null; setPanelSlideListener a87 = null; STATE_FLAT a88 = null; STATE_HALF_OPENED a89 = null; ORIENTATION_HORIZONTAL a90 = null; ORIENTATION_VERTICAL a91 = null; OCCLUSION_TYPE_NONE a92 = null; OCCLUSION_TYPE_FULL a93 = null; LOCK_MODE_UNLOCKED a94 = null; LOCK_MODE_LOCKED_CLOSED a95 = null; LOCK_MODE_LOCKED_OPEN a96 = null; WIDTH_DP_MEDIUM_LOWER_BOUND a97 = null; WIDTH_DP_EXPANDED_LOWER_BOUND a98 = null; HEIGHT_DP_MEDIUM_LOWER_BOUND a99 = null; HEIGHT_DP_EXPANDED_LOWER_BOUND a100 = null; Window a101 = null; Pane a102 = null; Foldable a103 = null; Hinge a104 = null; Posture a105 = null; Compact a106 = null; Medium a107 = null; Expanded a108 = null; Primary a109 = null; Secondary a110 = null; state a111 = null; orientation a112 = null; bounds a113 = null; width a114 = null; height a115 = null; window a116 = null; foldable a117 = null; androidx a118 = null; adaptive a119 = null; material3 a120 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("WindowInfoTracker", "null", "FoldingFeature", "null", "WindowLayoutInfo", "null", "WindowSizeClass", "null", "ListDetailPaneScaffold", "null", "NavigationSuiteScaffold", "null", "SlidingPaneLayout", "null", "calculateWindowSizeClass", "null", "currentWindowAdaptiveInfo", "null", "STATE_FLAT", "null", "Window", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("WindowInfoTracker a0 = null; FoldingFeature a1 = null; WindowLayoutInfo a2 = null; WindowSizeClass a3 = null; ListDetailPaneScaffold a4 = null; NavigationSuiteScaffold a5 = null; SlidingPaneLayout a6 = null; calculateWindowSizeClass a7 = null; currentWindowAdaptiveInfo a8 = null; STATE_FLAT a9 = null; Window a10 = null; Pane a11 = null; Foldable a12 = null; window a13 = null; foldable a14 = null; androidx a15 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("WindowInfoTracker a0 = null; FoldingFeature a1 = null; WindowLayoutInfo a2 = null; WindowSizeClass a3 = null; ListDetailPaneScaffold a4 = null; NavigationSuiteScaffold a5 = null; SlidingPaneLayout a6 = null; calculateWindowSizeClass a7 = null; currentWindowAdaptiveInfo a8 = null; STATE_FLAT a9 = null; Window a10 = null; Pane a11 = null; Foldable a12 = null; window a13 = null; foldable a14 = null; androidx a15 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "UITraitCollection", "nil", "nil", "nil", "nil", "traitCollectionDidChange", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UISplitViewController *a0 = nil; UITraitCollection *a1 = nil; UIUserInterfaceSizeClass *a2 = nil; WindowInfoTracker *a3 = nil; FoldingFeature *a4 = nil; traitCollectionDidChange *a5 = nil; preferredDisplayMode *a6 = nil; ipad *a7 = nil; splitview *a8 = nil; window *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UISplitViewController *a0 = nil; UITraitCollection *a1 = nil; UIUserInterfaceSizeClass *a2 = nil; WindowInfoTracker *a3 = nil; FoldingFeature *a4 = nil; traitCollectionDidChange *a5 = nil; preferredDisplayMode *a6 = nil; ipad *a7 = nil; splitview *a8 = nil; window *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "UITraitCollection", "nil", "traitCollectionDidChange", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UISplitViewController *a0 = nil; UITraitCollection *a1 = nil; traitCollectionDidChange *a2 = nil; ipad *a3 = nil; splitview *a4 = nil; window *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UISplitViewController *a0 = nil; UITraitCollection *a1 = nil; traitCollectionDidChange *a2 = nil; ipad *a3 = nil; splitview *a4 = nil; window *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun fold362CsHtmlPythonConfirm() {
        // v0.1.362 fold audit: C# WindowInfoTracker stays plain; HTML data-fold and lang dye as before, Python WindowInfoTracker stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("WindowInfoTracker a0 = null; FoldingFeature a1 = null; WindowLayoutInfo a2 = null; WindowSizeClass a3 = null; TwoPaneView a4 = null; UISplitViewController a5 = null; windows a6 = null; foldable a7 = null; maui a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("WindowInfoTracker a0 = null; FoldingFeature a1 = null; WindowLayoutInfo a2 = null; WindowSizeClass a3 = null; TwoPaneView a4 = null; UISplitViewController a5 = null; windows a6 = null; foldable a7 = null; maui a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("WindowInfoTracker a0 = null; FoldingFeature a1 = null; TwoPaneView a2 = null; windows a3 = null; foldable a4 = null; maui a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("WindowInfoTracker a0 = null; FoldingFeature a1 = null; TwoPaneView a2 = null; windows a3 = null; foldable a4 = null; maui a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-fold", "lang", "</div", "<script", "</script"),
            keywords("<div data-fold=\"app\" lang=\"en\"></div><script>const a = foldable;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-fold=\"app\" lang=\"en\"></div><script>const a = foldable;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-fold", "lang", "</div"),
            keywords("<div data-fold=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-fold=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = WindowInfoTracker\nb = FoldingFeature\nc = WindowSizeClass\nd = UISplitViewController\ne = foldable\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WindowInfoTracker\nb = FoldingFeature\nc = WindowSizeClass\nd = UISplitViewController\ne = foldable\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = WindowInfoTracker\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WindowInfoTracker\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: WindowInfoTracker = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: WindowInfoTracker = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 362\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 362\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 362\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 362\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = WindowInfoTracker\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WindowInfoTracker\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 362; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 362; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 362\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 362\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 362\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 362\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 362; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 362; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 362; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 362; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("WindowInfoTracker true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("WindowInfoTracker true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("WindowInfoTrackerManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("WindowInfoTrackerManager true", SyntaxLanguage.PLAIN)
        )
    }
}
