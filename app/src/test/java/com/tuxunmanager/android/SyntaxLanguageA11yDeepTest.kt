package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageA11yDeepTest: a11ydeep audit tests
 * in v0.1.439 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageA11yDeepTest {

    @Test
    fun a11ydeep439KotlinJavaScala() {
        // v0.1.439 a11ydeep audit: Kotlin performGlobalAction and getRootInActiveWindow, Java performGlobalAction, Scala performGlobalAction, AccessibilityService dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "AccessibilityManager", "val", "AccessibilityNodeInfo", "val", "AccessibilityEvent", "val", "AccessibilityRecord", "val", "AccessibilityService", "val", "AccessibilityServiceInfo", "val", "AccessibilityWindowInfo", "val", "AccessibilityNodeProvider", "val", "AccessibilityInteractionClient", "val", "AccessibilityDelegate", "val", "performAction", "val", "performGlobalAction", "val", "getRootInActiveWindow", "val", "findAccessibilityNodeInfosByText", "val", "findAccessibilityNodeInfosByViewId", "val", "getViewIdResourceName", "val", "getBoundsInScreen", "val", "getBoundsInParent", "val", "isVisibleToUser", "val", "isAccessibilityFocused", "val", "ACTION_CLICK", "val", "ACTION_LONG_CLICK", "val", "ACTION_SCROLL_FORWARD", "val", "ACTION_SCROLL_BACKWARD", "val", "ACTION_ACCESSIBILITY_FOCUS", "val", "ACTION_CLEAR_ACCESSIBILITY_FOCUS", "val", "ACTION_SET_TEXT", "val", "ACTION_SET_SELECTION", "val", "ACTION_SHOW_ON_SCREEN", "val", "ACTION_SCROLL_TO_POSITION", "val", "TYPE_VIEW_CLICKED", "val", "TYPE_VIEW_LONG_CLICKED", "val", "TYPE_VIEW_TEXT_CHANGED", "val", "TYPE_WINDOW_STATE_CHANGED", "val", "TYPE_NOTIFICATION_STATE_CHANGED", "val", "TYPE_VIEW_HOVER_ENTER", "val", "TYPE_TOUCH_INTERACTION_START", "val", "TYPE_WINDOWS_CHANGED", "val", "TYPE_VIEW_SCROLLED", "val", "TYPE_ANNOUNCEMENT", "val", "TYPE_VIEW_ACCESSIBILITY_FOCUSED", "val", "TYPE_WINDOW_CONTENT_CHANGED", "val", "GLOBAL_ACTION_BACK", "val", "GLOBAL_ACTION_HOME", "val", "GLOBAL_ACTION_RECENTS", "val", "GLOBAL_ACTION_NOTIFICATIONS", "val", "GLOBAL_ACTION_QUICK_SETTINGS", "val", "GLOBAL_ACTION_POWER_DIALOG", "val", "GLOBAL_ACTION_TAKE_SCREENSHOT", "val", "GLOBAL_ACTION_LOCK_SCREEN", "val", "CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT", "val", "CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION", "val", "CAPABILITY_CAN_PERFORM_GESTURES", "val", "CAPABILITY_CAN_TAKE_SCREENSHOT", "val", "FEEDBACK_SPOKEN", "val", "FEEDBACK_HAPTIC", "val", "FEEDBACK_AUDIBLE", "val", "FLAG_INCLUDE_NOT_IMPORTANT_VIEWS", "val", "FLAG_REQUEST_TOUCH_EXPLORATION_MODE", "val", "FLAG_REPORT_VIEW_IDS", "val", "FLAG_RETRIEVE_INTERACTIVE_WINDOWS", "val", "AccessibilityButtonController", "val", "GestureDescription", "val", "MagnificationController", "val", "SoftKeyboardController", "val", "TakeScreenshotCallback", "val", "AccessibilityNodeInfoCompat", "val", "AccessibilityDelegateCompat", "val", "onAccessibilityEvent", "val", "onInterrupt", "val", "onServiceConnected", "val", "setServiceInfo", "val", "getEnabledAccessibilityServiceList", "val", "isTouchExplorationEnabled", "val", "dispatchGesture", "val", "getWindowsOnAllDisplays", "val", "AccessibilityAction", "val", "getCollectionInfo", "val", "getRangeInfo", "val", "MOVEMENT_GRANULARITY_CHARACTER", "val", "MOVEMENT_GRANULARITY_WORD", "val", "IMPORTANT_FOR_ACCESSIBILITY_AUTO", "val", "LIVE_REGION_POLITE", "val", "LIVE_REGION_ASSERTIVE", "val", "val", "val", "val", "true"),
            keywords("val a0: AccessibilityManager = x; val a1: AccessibilityNodeInfo = x; val a2: AccessibilityEvent = x; val a3: AccessibilityRecord = x; val a4: AccessibilityService = x; val a5: AccessibilityServiceInfo = x; val a6: AccessibilityWindowInfo = x; val a7: AccessibilityNodeProvider = x; val a8: AccessibilityInteractionClient = x; val a9: AccessibilityDelegate = x; val a10: performAction = x; val a11: performGlobalAction = x; val a12: getRootInActiveWindow = x; val a13: findAccessibilityNodeInfosByText = x; val a14: findAccessibilityNodeInfosByViewId = x; val a15: getViewIdResourceName = x; val a16: getBoundsInScreen = x; val a17: getBoundsInParent = x; val a18: isVisibleToUser = x; val a19: isAccessibilityFocused = x; val a20: ACTION_CLICK = x; val a21: ACTION_LONG_CLICK = x; val a22: ACTION_SCROLL_FORWARD = x; val a23: ACTION_SCROLL_BACKWARD = x; val a24: ACTION_ACCESSIBILITY_FOCUS = x; val a25: ACTION_CLEAR_ACCESSIBILITY_FOCUS = x; val a26: ACTION_SET_TEXT = x; val a27: ACTION_SET_SELECTION = x; val a28: ACTION_SHOW_ON_SCREEN = x; val a29: ACTION_SCROLL_TO_POSITION = x; val a30: TYPE_VIEW_CLICKED = x; val a31: TYPE_VIEW_LONG_CLICKED = x; val a32: TYPE_VIEW_TEXT_CHANGED = x; val a33: TYPE_WINDOW_STATE_CHANGED = x; val a34: TYPE_NOTIFICATION_STATE_CHANGED = x; val a35: TYPE_VIEW_HOVER_ENTER = x; val a36: TYPE_TOUCH_INTERACTION_START = x; val a37: TYPE_WINDOWS_CHANGED = x; val a38: TYPE_VIEW_SCROLLED = x; val a39: TYPE_ANNOUNCEMENT = x; val a40: TYPE_VIEW_ACCESSIBILITY_FOCUSED = x; val a41: TYPE_WINDOW_CONTENT_CHANGED = x; val a42: GLOBAL_ACTION_BACK = x; val a43: GLOBAL_ACTION_HOME = x; val a44: GLOBAL_ACTION_RECENTS = x; val a45: GLOBAL_ACTION_NOTIFICATIONS = x; val a46: GLOBAL_ACTION_QUICK_SETTINGS = x; val a47: GLOBAL_ACTION_POWER_DIALOG = x; val a48: GLOBAL_ACTION_TAKE_SCREENSHOT = x; val a49: GLOBAL_ACTION_LOCK_SCREEN = x; val a50: CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT = x; val a51: CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION = x; val a52: CAPABILITY_CAN_PERFORM_GESTURES = x; val a53: CAPABILITY_CAN_TAKE_SCREENSHOT = x; val a54: FEEDBACK_SPOKEN = x; val a55: FEEDBACK_HAPTIC = x; val a56: FEEDBACK_AUDIBLE = x; val a57: FLAG_INCLUDE_NOT_IMPORTANT_VIEWS = x; val a58: FLAG_REQUEST_TOUCH_EXPLORATION_MODE = x; val a59: FLAG_REPORT_VIEW_IDS = x; val a60: FLAG_RETRIEVE_INTERACTIVE_WINDOWS = x; val a61: AccessibilityButtonController = x; val a62: GestureDescription = x; val a63: MagnificationController = x; val a64: SoftKeyboardController = x; val a65: TakeScreenshotCallback = x; val a66: AccessibilityNodeInfoCompat = x; val a67: AccessibilityDelegateCompat = x; val a68: onAccessibilityEvent = x; val a69: onInterrupt = x; val a70: onServiceConnected = x; val a71: setServiceInfo = x; val a72: getEnabledAccessibilityServiceList = x; val a73: isTouchExplorationEnabled = x; val a74: dispatchGesture = x; val a75: getWindowsOnAllDisplays = x; val a76: AccessibilityAction = x; val a77: getCollectionInfo = x; val a78: getRangeInfo = x; val a79: MOVEMENT_GRANULARITY_CHARACTER = x; val a80: MOVEMENT_GRANULARITY_WORD = x; val a81: IMPORTANT_FOR_ACCESSIBILITY_AUTO = x; val a82: LIVE_REGION_POLITE = x; val a83: LIVE_REGION_ASSERTIVE = x; val a84: accessibility = x; val a85: android = x; val a86: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AccessibilityManager = x; val a1: AccessibilityNodeInfo = x; val a2: AccessibilityEvent = x; val a3: AccessibilityRecord = x; val a4: AccessibilityService = x; val a5: AccessibilityServiceInfo = x; val a6: AccessibilityWindowInfo = x; val a7: AccessibilityNodeProvider = x; val a8: AccessibilityInteractionClient = x; val a9: AccessibilityDelegate = x; val a10: performAction = x; val a11: performGlobalAction = x; val a12: getRootInActiveWindow = x; val a13: findAccessibilityNodeInfosByText = x; val a14: findAccessibilityNodeInfosByViewId = x; val a15: getViewIdResourceName = x; val a16: getBoundsInScreen = x; val a17: getBoundsInParent = x; val a18: isVisibleToUser = x; val a19: isAccessibilityFocused = x; val a20: ACTION_CLICK = x; val a21: ACTION_LONG_CLICK = x; val a22: ACTION_SCROLL_FORWARD = x; val a23: ACTION_SCROLL_BACKWARD = x; val a24: ACTION_ACCESSIBILITY_FOCUS = x; val a25: ACTION_CLEAR_ACCESSIBILITY_FOCUS = x; val a26: ACTION_SET_TEXT = x; val a27: ACTION_SET_SELECTION = x; val a28: ACTION_SHOW_ON_SCREEN = x; val a29: ACTION_SCROLL_TO_POSITION = x; val a30: TYPE_VIEW_CLICKED = x; val a31: TYPE_VIEW_LONG_CLICKED = x; val a32: TYPE_VIEW_TEXT_CHANGED = x; val a33: TYPE_WINDOW_STATE_CHANGED = x; val a34: TYPE_NOTIFICATION_STATE_CHANGED = x; val a35: TYPE_VIEW_HOVER_ENTER = x; val a36: TYPE_TOUCH_INTERACTION_START = x; val a37: TYPE_WINDOWS_CHANGED = x; val a38: TYPE_VIEW_SCROLLED = x; val a39: TYPE_ANNOUNCEMENT = x; val a40: TYPE_VIEW_ACCESSIBILITY_FOCUSED = x; val a41: TYPE_WINDOW_CONTENT_CHANGED = x; val a42: GLOBAL_ACTION_BACK = x; val a43: GLOBAL_ACTION_HOME = x; val a44: GLOBAL_ACTION_RECENTS = x; val a45: GLOBAL_ACTION_NOTIFICATIONS = x; val a46: GLOBAL_ACTION_QUICK_SETTINGS = x; val a47: GLOBAL_ACTION_POWER_DIALOG = x; val a48: GLOBAL_ACTION_TAKE_SCREENSHOT = x; val a49: GLOBAL_ACTION_LOCK_SCREEN = x; val a50: CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT = x; val a51: CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION = x; val a52: CAPABILITY_CAN_PERFORM_GESTURES = x; val a53: CAPABILITY_CAN_TAKE_SCREENSHOT = x; val a54: FEEDBACK_SPOKEN = x; val a55: FEEDBACK_HAPTIC = x; val a56: FEEDBACK_AUDIBLE = x; val a57: FLAG_INCLUDE_NOT_IMPORTANT_VIEWS = x; val a58: FLAG_REQUEST_TOUCH_EXPLORATION_MODE = x; val a59: FLAG_REPORT_VIEW_IDS = x; val a60: FLAG_RETRIEVE_INTERACTIVE_WINDOWS = x; val a61: AccessibilityButtonController = x; val a62: GestureDescription = x; val a63: MagnificationController = x; val a64: SoftKeyboardController = x; val a65: TakeScreenshotCallback = x; val a66: AccessibilityNodeInfoCompat = x; val a67: AccessibilityDelegateCompat = x; val a68: onAccessibilityEvent = x; val a69: onInterrupt = x; val a70: onServiceConnected = x; val a71: setServiceInfo = x; val a72: getEnabledAccessibilityServiceList = x; val a73: isTouchExplorationEnabled = x; val a74: dispatchGesture = x; val a75: getWindowsOnAllDisplays = x; val a76: AccessibilityAction = x; val a77: getCollectionInfo = x; val a78: getRangeInfo = x; val a79: MOVEMENT_GRANULARITY_CHARACTER = x; val a80: MOVEMENT_GRANULARITY_WORD = x; val a81: IMPORTANT_FOR_ACCESSIBILITY_AUTO = x; val a82: LIVE_REGION_POLITE = x; val a83: LIVE_REGION_ASSERTIVE = x; val a84: accessibility = x; val a85: android = x; val a86: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: accessibility = x; val a1: android = x; val a2: androidx = x; val a3: isEnabled = x; val a4: isChecked = x; val a5: isSelected = x; val a6: setText = x; val a7: setEnabled = x; val a8: refresh = x; val a9: recycle = x; val a10: obtain = x; val a11: getChild = x; val a12: getParent = x; val a13: findFocus = x; val a14: focusSearch = x; val a15: onGesture = x; val a16: onKeyEvent = x; val a17: getWindows = x; val a18: CollectionInfo = x; val a19: RangeInfo = x; val a20: TouchDelegateInfo = x; val a21: AccessibilityGestureEvent = x; val a22: AccessibilityShortcutInfo = x; val a23: FingerprintGestureController = x; val a24: GestureResultCallback = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: accessibility = x; val a1: android = x; val a2: androidx = x; val a3: isEnabled = x; val a4: isChecked = x; val a5: isSelected = x; val a6: setText = x; val a7: setEnabled = x; val a8: refresh = x; val a9: recycle = x; val a10: obtain = x; val a11: getChild = x; val a12: getParent = x; val a13: findFocus = x; val a14: focusSearch = x; val a15: onGesture = x; val a16: onKeyEvent = x; val a17: getWindows = x; val a18: CollectionInfo = x; val a19: RangeInfo = x; val a20: TouchDelegateInfo = x; val a21: AccessibilityGestureEvent = x; val a22: AccessibilityShortcutInfo = x; val a23: FingerprintGestureController = x; val a24: GestureResultCallback = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("AccessibilityManager", "null", "AccessibilityNodeInfo", "null", "AccessibilityEvent", "null", "AccessibilityRecord", "null", "AccessibilityService", "null", "AccessibilityServiceInfo", "null", "AccessibilityWindowInfo", "null", "AccessibilityNodeProvider", "null", "AccessibilityInteractionClient", "null", "AccessibilityDelegate", "null", "performAction", "null", "performGlobalAction", "null", "getRootInActiveWindow", "null", "findAccessibilityNodeInfosByText", "null", "findAccessibilityNodeInfosByViewId", "null", "getViewIdResourceName", "null", "getBoundsInScreen", "null", "getBoundsInParent", "null", "isVisibleToUser", "null", "isAccessibilityFocused", "null", "ACTION_CLICK", "null", "ACTION_LONG_CLICK", "null", "ACTION_SCROLL_FORWARD", "null", "ACTION_SCROLL_BACKWARD", "null", "ACTION_ACCESSIBILITY_FOCUS", "null", "ACTION_CLEAR_ACCESSIBILITY_FOCUS", "null", "ACTION_SET_TEXT", "null", "ACTION_SET_SELECTION", "null", "ACTION_SHOW_ON_SCREEN", "null", "ACTION_SCROLL_TO_POSITION", "null", "TYPE_VIEW_CLICKED", "null", "TYPE_VIEW_LONG_CLICKED", "null", "TYPE_VIEW_TEXT_CHANGED", "null", "TYPE_WINDOW_STATE_CHANGED", "null", "TYPE_NOTIFICATION_STATE_CHANGED", "null", "TYPE_VIEW_HOVER_ENTER", "null", "TYPE_TOUCH_INTERACTION_START", "null", "TYPE_WINDOWS_CHANGED", "null", "TYPE_VIEW_SCROLLED", "null", "TYPE_ANNOUNCEMENT", "null", "TYPE_VIEW_ACCESSIBILITY_FOCUSED", "null", "TYPE_WINDOW_CONTENT_CHANGED", "null", "GLOBAL_ACTION_BACK", "null", "GLOBAL_ACTION_HOME", "null", "GLOBAL_ACTION_RECENTS", "null", "GLOBAL_ACTION_NOTIFICATIONS", "null", "GLOBAL_ACTION_QUICK_SETTINGS", "null", "GLOBAL_ACTION_POWER_DIALOG", "null", "GLOBAL_ACTION_TAKE_SCREENSHOT", "null", "GLOBAL_ACTION_LOCK_SCREEN", "null", "CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT", "null", "CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION", "null", "CAPABILITY_CAN_PERFORM_GESTURES", "null", "CAPABILITY_CAN_TAKE_SCREENSHOT", "null", "FEEDBACK_SPOKEN", "null", "FEEDBACK_HAPTIC", "null", "FEEDBACK_AUDIBLE", "null", "FLAG_INCLUDE_NOT_IMPORTANT_VIEWS", "null", "FLAG_REQUEST_TOUCH_EXPLORATION_MODE", "null", "FLAG_REPORT_VIEW_IDS", "null", "FLAG_RETRIEVE_INTERACTIVE_WINDOWS", "null", "AccessibilityButtonController", "null", "GestureDescription", "null", "MagnificationController", "null", "SoftKeyboardController", "null", "TakeScreenshotCallback", "null", "AccessibilityNodeInfoCompat", "null", "AccessibilityDelegateCompat", "null", "onAccessibilityEvent", "null", "onInterrupt", "null", "onServiceConnected", "null", "setServiceInfo", "null", "getEnabledAccessibilityServiceList", "null", "isTouchExplorationEnabled", "null", "dispatchGesture", "null", "getWindowsOnAllDisplays", "null", "AccessibilityAction", "null", "getCollectionInfo", "null", "getRangeInfo", "null", "MOVEMENT_GRANULARITY_CHARACTER", "null", "MOVEMENT_GRANULARITY_WORD", "null", "IMPORTANT_FOR_ACCESSIBILITY_AUTO", "null", "LIVE_REGION_POLITE", "null", "LIVE_REGION_ASSERTIVE", "null", "null", "null", "null", "boolean", "true"),
            keywords("AccessibilityManager a0 = null; AccessibilityNodeInfo a1 = null; AccessibilityEvent a2 = null; AccessibilityRecord a3 = null; AccessibilityService a4 = null; AccessibilityServiceInfo a5 = null; AccessibilityWindowInfo a6 = null; AccessibilityNodeProvider a7 = null; AccessibilityInteractionClient a8 = null; AccessibilityDelegate a9 = null; performAction a10 = null; performGlobalAction a11 = null; getRootInActiveWindow a12 = null; findAccessibilityNodeInfosByText a13 = null; findAccessibilityNodeInfosByViewId a14 = null; getViewIdResourceName a15 = null; getBoundsInScreen a16 = null; getBoundsInParent a17 = null; isVisibleToUser a18 = null; isAccessibilityFocused a19 = null; ACTION_CLICK a20 = null; ACTION_LONG_CLICK a21 = null; ACTION_SCROLL_FORWARD a22 = null; ACTION_SCROLL_BACKWARD a23 = null; ACTION_ACCESSIBILITY_FOCUS a24 = null; ACTION_CLEAR_ACCESSIBILITY_FOCUS a25 = null; ACTION_SET_TEXT a26 = null; ACTION_SET_SELECTION a27 = null; ACTION_SHOW_ON_SCREEN a28 = null; ACTION_SCROLL_TO_POSITION a29 = null; TYPE_VIEW_CLICKED a30 = null; TYPE_VIEW_LONG_CLICKED a31 = null; TYPE_VIEW_TEXT_CHANGED a32 = null; TYPE_WINDOW_STATE_CHANGED a33 = null; TYPE_NOTIFICATION_STATE_CHANGED a34 = null; TYPE_VIEW_HOVER_ENTER a35 = null; TYPE_TOUCH_INTERACTION_START a36 = null; TYPE_WINDOWS_CHANGED a37 = null; TYPE_VIEW_SCROLLED a38 = null; TYPE_ANNOUNCEMENT a39 = null; TYPE_VIEW_ACCESSIBILITY_FOCUSED a40 = null; TYPE_WINDOW_CONTENT_CHANGED a41 = null; GLOBAL_ACTION_BACK a42 = null; GLOBAL_ACTION_HOME a43 = null; GLOBAL_ACTION_RECENTS a44 = null; GLOBAL_ACTION_NOTIFICATIONS a45 = null; GLOBAL_ACTION_QUICK_SETTINGS a46 = null; GLOBAL_ACTION_POWER_DIALOG a47 = null; GLOBAL_ACTION_TAKE_SCREENSHOT a48 = null; GLOBAL_ACTION_LOCK_SCREEN a49 = null; CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT a50 = null; CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION a51 = null; CAPABILITY_CAN_PERFORM_GESTURES a52 = null; CAPABILITY_CAN_TAKE_SCREENSHOT a53 = null; FEEDBACK_SPOKEN a54 = null; FEEDBACK_HAPTIC a55 = null; FEEDBACK_AUDIBLE a56 = null; FLAG_INCLUDE_NOT_IMPORTANT_VIEWS a57 = null; FLAG_REQUEST_TOUCH_EXPLORATION_MODE a58 = null; FLAG_REPORT_VIEW_IDS a59 = null; FLAG_RETRIEVE_INTERACTIVE_WINDOWS a60 = null; AccessibilityButtonController a61 = null; GestureDescription a62 = null; MagnificationController a63 = null; SoftKeyboardController a64 = null; TakeScreenshotCallback a65 = null; AccessibilityNodeInfoCompat a66 = null; AccessibilityDelegateCompat a67 = null; onAccessibilityEvent a68 = null; onInterrupt a69 = null; onServiceConnected a70 = null; setServiceInfo a71 = null; getEnabledAccessibilityServiceList a72 = null; isTouchExplorationEnabled a73 = null; dispatchGesture a74 = null; getWindowsOnAllDisplays a75 = null; AccessibilityAction a76 = null; getCollectionInfo a77 = null; getRangeInfo a78 = null; MOVEMENT_GRANULARITY_CHARACTER a79 = null; MOVEMENT_GRANULARITY_WORD a80 = null; IMPORTANT_FOR_ACCESSIBILITY_AUTO a81 = null; LIVE_REGION_POLITE a82 = null; LIVE_REGION_ASSERTIVE a83 = null; accessibility a84 = null; android a85 = null; androidx a86 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("AccessibilityManager a0 = null; AccessibilityNodeInfo a1 = null; AccessibilityEvent a2 = null; AccessibilityRecord a3 = null; AccessibilityService a4 = null; AccessibilityServiceInfo a5 = null; AccessibilityWindowInfo a6 = null; AccessibilityNodeProvider a7 = null; AccessibilityInteractionClient a8 = null; AccessibilityDelegate a9 = null; performAction a10 = null; performGlobalAction a11 = null; getRootInActiveWindow a12 = null; findAccessibilityNodeInfosByText a13 = null; findAccessibilityNodeInfosByViewId a14 = null; getViewIdResourceName a15 = null; getBoundsInScreen a16 = null; getBoundsInParent a17 = null; isVisibleToUser a18 = null; isAccessibilityFocused a19 = null; ACTION_CLICK a20 = null; ACTION_LONG_CLICK a21 = null; ACTION_SCROLL_FORWARD a22 = null; ACTION_SCROLL_BACKWARD a23 = null; ACTION_ACCESSIBILITY_FOCUS a24 = null; ACTION_CLEAR_ACCESSIBILITY_FOCUS a25 = null; ACTION_SET_TEXT a26 = null; ACTION_SET_SELECTION a27 = null; ACTION_SHOW_ON_SCREEN a28 = null; ACTION_SCROLL_TO_POSITION a29 = null; TYPE_VIEW_CLICKED a30 = null; TYPE_VIEW_LONG_CLICKED a31 = null; TYPE_VIEW_TEXT_CHANGED a32 = null; TYPE_WINDOW_STATE_CHANGED a33 = null; TYPE_NOTIFICATION_STATE_CHANGED a34 = null; TYPE_VIEW_HOVER_ENTER a35 = null; TYPE_TOUCH_INTERACTION_START a36 = null; TYPE_WINDOWS_CHANGED a37 = null; TYPE_VIEW_SCROLLED a38 = null; TYPE_ANNOUNCEMENT a39 = null; TYPE_VIEW_ACCESSIBILITY_FOCUSED a40 = null; TYPE_WINDOW_CONTENT_CHANGED a41 = null; GLOBAL_ACTION_BACK a42 = null; GLOBAL_ACTION_HOME a43 = null; GLOBAL_ACTION_RECENTS a44 = null; GLOBAL_ACTION_NOTIFICATIONS a45 = null; GLOBAL_ACTION_QUICK_SETTINGS a46 = null; GLOBAL_ACTION_POWER_DIALOG a47 = null; GLOBAL_ACTION_TAKE_SCREENSHOT a48 = null; GLOBAL_ACTION_LOCK_SCREEN a49 = null; CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT a50 = null; CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION a51 = null; CAPABILITY_CAN_PERFORM_GESTURES a52 = null; CAPABILITY_CAN_TAKE_SCREENSHOT a53 = null; FEEDBACK_SPOKEN a54 = null; FEEDBACK_HAPTIC a55 = null; FEEDBACK_AUDIBLE a56 = null; FLAG_INCLUDE_NOT_IMPORTANT_VIEWS a57 = null; FLAG_REQUEST_TOUCH_EXPLORATION_MODE a58 = null; FLAG_REPORT_VIEW_IDS a59 = null; FLAG_RETRIEVE_INTERACTIVE_WINDOWS a60 = null; AccessibilityButtonController a61 = null; GestureDescription a62 = null; MagnificationController a63 = null; SoftKeyboardController a64 = null; TakeScreenshotCallback a65 = null; AccessibilityNodeInfoCompat a66 = null; AccessibilityDelegateCompat a67 = null; onAccessibilityEvent a68 = null; onInterrupt a69 = null; onServiceConnected a70 = null; setServiceInfo a71 = null; getEnabledAccessibilityServiceList a72 = null; isTouchExplorationEnabled a73 = null; dispatchGesture a74 = null; getWindowsOnAllDisplays a75 = null; AccessibilityAction a76 = null; getCollectionInfo a77 = null; getRangeInfo a78 = null; MOVEMENT_GRANULARITY_CHARACTER a79 = null; MOVEMENT_GRANULARITY_WORD a80 = null; IMPORTANT_FOR_ACCESSIBILITY_AUTO a81 = null; LIVE_REGION_POLITE a82 = null; LIVE_REGION_ASSERTIVE a83 = null; accessibility a84 = null; android a85 = null; androidx a86 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "getParent", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("accessibility a0 = null; android a1 = null; androidx a2 = null; isEnabled a3 = null; isChecked a4 = null; isSelected a5 = null; setText a6 = null; setEnabled a7 = null; refresh a8 = null; recycle a9 = null; obtain a10 = null; getChild a11 = null; getParent a12 = null; findFocus a13 = null; focusSearch a14 = null; onGesture a15 = null; onKeyEvent a16 = null; getWindows a17 = null; CollectionInfo a18 = null; RangeInfo a19 = null; TouchDelegateInfo a20 = null; AccessibilityGestureEvent a21 = null; AccessibilityShortcutInfo a22 = null; FingerprintGestureController a23 = null; GestureResultCallback a24 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("accessibility a0 = null; android a1 = null; androidx a2 = null; isEnabled a3 = null; isChecked a4 = null; isSelected a5 = null; setText a6 = null; setEnabled a7 = null; refresh a8 = null; recycle a9 = null; obtain a10 = null; getChild a11 = null; getParent a12 = null; findFocus a13 = null; focusSearch a14 = null; onGesture a15 = null; onKeyEvent a16 = null; getWindows a17 = null; CollectionInfo a18 = null; RangeInfo a19 = null; TouchDelegateInfo a20 = null; AccessibilityGestureEvent a21 = null; AccessibilityShortcutInfo a22 = null; FingerprintGestureController a23 = null; GestureResultCallback a24 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "AccessibilityManager", "null", "val", "AccessibilityNodeInfo", "null", "val", "AccessibilityEvent", "null", "val", "AccessibilityRecord", "null", "val", "AccessibilityService", "null", "val", "AccessibilityServiceInfo", "null", "val", "AccessibilityWindowInfo", "null", "val", "AccessibilityNodeProvider", "null", "val", "AccessibilityInteractionClient", "null", "val", "AccessibilityDelegate", "null", "val", "performAction", "null", "val", "performGlobalAction", "null", "val", "getRootInActiveWindow", "null", "val", "findAccessibilityNodeInfosByText", "null", "val", "findAccessibilityNodeInfosByViewId", "null", "val", "getViewIdResourceName", "null", "val", "getBoundsInScreen", "null", "val", "getBoundsInParent", "null", "val", "isVisibleToUser", "null", "val", "isAccessibilityFocused", "null", "val", "ACTION_CLICK", "null", "val", "ACTION_LONG_CLICK", "null", "val", "ACTION_SCROLL_FORWARD", "null", "val", "ACTION_SCROLL_BACKWARD", "null", "val", "ACTION_ACCESSIBILITY_FOCUS", "null", "val", "ACTION_CLEAR_ACCESSIBILITY_FOCUS", "null", "val", "ACTION_SET_TEXT", "null", "val", "ACTION_SET_SELECTION", "null", "val", "ACTION_SHOW_ON_SCREEN", "null", "val", "ACTION_SCROLL_TO_POSITION", "null", "val", "TYPE_VIEW_CLICKED", "null", "val", "TYPE_VIEW_LONG_CLICKED", "null", "val", "TYPE_VIEW_TEXT_CHANGED", "null", "val", "TYPE_WINDOW_STATE_CHANGED", "null", "val", "TYPE_NOTIFICATION_STATE_CHANGED", "null", "val", "TYPE_VIEW_HOVER_ENTER", "null", "val", "TYPE_TOUCH_INTERACTION_START", "null", "val", "TYPE_WINDOWS_CHANGED", "null", "val", "TYPE_VIEW_SCROLLED", "null", "val", "TYPE_ANNOUNCEMENT", "null", "val", "TYPE_VIEW_ACCESSIBILITY_FOCUSED", "null", "val", "TYPE_WINDOW_CONTENT_CHANGED", "null", "val", "GLOBAL_ACTION_BACK", "null", "val", "GLOBAL_ACTION_HOME", "null", "val", "GLOBAL_ACTION_RECENTS", "null", "val", "GLOBAL_ACTION_NOTIFICATIONS", "null", "val", "GLOBAL_ACTION_QUICK_SETTINGS", "null", "val", "GLOBAL_ACTION_POWER_DIALOG", "null", "val", "GLOBAL_ACTION_TAKE_SCREENSHOT", "null", "val", "GLOBAL_ACTION_LOCK_SCREEN", "null", "val", "CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT", "null", "val", "CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION", "null", "val", "CAPABILITY_CAN_PERFORM_GESTURES", "null", "val", "CAPABILITY_CAN_TAKE_SCREENSHOT", "null", "val", "FEEDBACK_SPOKEN", "null", "val", "FEEDBACK_HAPTIC", "null", "val", "FEEDBACK_AUDIBLE", "null", "val", "FLAG_INCLUDE_NOT_IMPORTANT_VIEWS", "null", "val", "FLAG_REQUEST_TOUCH_EXPLORATION_MODE", "null", "val", "FLAG_REPORT_VIEW_IDS", "null", "val", "FLAG_RETRIEVE_INTERACTIVE_WINDOWS", "null", "val", "AccessibilityButtonController", "null", "val", "GestureDescription", "null", "val", "MagnificationController", "null", "val", "SoftKeyboardController", "null", "val", "TakeScreenshotCallback", "null", "val", "AccessibilityNodeInfoCompat", "null", "val", "AccessibilityDelegateCompat", "null", "val", "onAccessibilityEvent", "null", "val", "onInterrupt", "null", "val", "onServiceConnected", "null", "val", "setServiceInfo", "null", "val", "getEnabledAccessibilityServiceList", "null", "val", "isTouchExplorationEnabled", "null", "val", "dispatchGesture", "null", "val", "getWindowsOnAllDisplays", "null", "val", "AccessibilityAction", "null", "val", "getCollectionInfo", "null", "val", "getRangeInfo", "null", "val", "MOVEMENT_GRANULARITY_CHARACTER", "null", "val", "MOVEMENT_GRANULARITY_WORD", "null", "val", "IMPORTANT_FOR_ACCESSIBILITY_AUTO", "null", "val", "LIVE_REGION_POLITE", "null", "val", "LIVE_REGION_ASSERTIVE", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: AccessibilityManager = null; val a1: AccessibilityNodeInfo = null; val a2: AccessibilityEvent = null; val a3: AccessibilityRecord = null; val a4: AccessibilityService = null; val a5: AccessibilityServiceInfo = null; val a6: AccessibilityWindowInfo = null; val a7: AccessibilityNodeProvider = null; val a8: AccessibilityInteractionClient = null; val a9: AccessibilityDelegate = null; val a10: performAction = null; val a11: performGlobalAction = null; val a12: getRootInActiveWindow = null; val a13: findAccessibilityNodeInfosByText = null; val a14: findAccessibilityNodeInfosByViewId = null; val a15: getViewIdResourceName = null; val a16: getBoundsInScreen = null; val a17: getBoundsInParent = null; val a18: isVisibleToUser = null; val a19: isAccessibilityFocused = null; val a20: ACTION_CLICK = null; val a21: ACTION_LONG_CLICK = null; val a22: ACTION_SCROLL_FORWARD = null; val a23: ACTION_SCROLL_BACKWARD = null; val a24: ACTION_ACCESSIBILITY_FOCUS = null; val a25: ACTION_CLEAR_ACCESSIBILITY_FOCUS = null; val a26: ACTION_SET_TEXT = null; val a27: ACTION_SET_SELECTION = null; val a28: ACTION_SHOW_ON_SCREEN = null; val a29: ACTION_SCROLL_TO_POSITION = null; val a30: TYPE_VIEW_CLICKED = null; val a31: TYPE_VIEW_LONG_CLICKED = null; val a32: TYPE_VIEW_TEXT_CHANGED = null; val a33: TYPE_WINDOW_STATE_CHANGED = null; val a34: TYPE_NOTIFICATION_STATE_CHANGED = null; val a35: TYPE_VIEW_HOVER_ENTER = null; val a36: TYPE_TOUCH_INTERACTION_START = null; val a37: TYPE_WINDOWS_CHANGED = null; val a38: TYPE_VIEW_SCROLLED = null; val a39: TYPE_ANNOUNCEMENT = null; val a40: TYPE_VIEW_ACCESSIBILITY_FOCUSED = null; val a41: TYPE_WINDOW_CONTENT_CHANGED = null; val a42: GLOBAL_ACTION_BACK = null; val a43: GLOBAL_ACTION_HOME = null; val a44: GLOBAL_ACTION_RECENTS = null; val a45: GLOBAL_ACTION_NOTIFICATIONS = null; val a46: GLOBAL_ACTION_QUICK_SETTINGS = null; val a47: GLOBAL_ACTION_POWER_DIALOG = null; val a48: GLOBAL_ACTION_TAKE_SCREENSHOT = null; val a49: GLOBAL_ACTION_LOCK_SCREEN = null; val a50: CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT = null; val a51: CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION = null; val a52: CAPABILITY_CAN_PERFORM_GESTURES = null; val a53: CAPABILITY_CAN_TAKE_SCREENSHOT = null; val a54: FEEDBACK_SPOKEN = null; val a55: FEEDBACK_HAPTIC = null; val a56: FEEDBACK_AUDIBLE = null; val a57: FLAG_INCLUDE_NOT_IMPORTANT_VIEWS = null; val a58: FLAG_REQUEST_TOUCH_EXPLORATION_MODE = null; val a59: FLAG_REPORT_VIEW_IDS = null; val a60: FLAG_RETRIEVE_INTERACTIVE_WINDOWS = null; val a61: AccessibilityButtonController = null; val a62: GestureDescription = null; val a63: MagnificationController = null; val a64: SoftKeyboardController = null; val a65: TakeScreenshotCallback = null; val a66: AccessibilityNodeInfoCompat = null; val a67: AccessibilityDelegateCompat = null; val a68: onAccessibilityEvent = null; val a69: onInterrupt = null; val a70: onServiceConnected = null; val a71: setServiceInfo = null; val a72: getEnabledAccessibilityServiceList = null; val a73: isTouchExplorationEnabled = null; val a74: dispatchGesture = null; val a75: getWindowsOnAllDisplays = null; val a76: AccessibilityAction = null; val a77: getCollectionInfo = null; val a78: getRangeInfo = null; val a79: MOVEMENT_GRANULARITY_CHARACTER = null; val a80: MOVEMENT_GRANULARITY_WORD = null; val a81: IMPORTANT_FOR_ACCESSIBILITY_AUTO = null; val a82: LIVE_REGION_POLITE = null; val a83: LIVE_REGION_ASSERTIVE = null; val a84: accessibility = null; val a85: android = null; val a86: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AccessibilityManager = null; val a1: AccessibilityNodeInfo = null; val a2: AccessibilityEvent = null; val a3: AccessibilityRecord = null; val a4: AccessibilityService = null; val a5: AccessibilityServiceInfo = null; val a6: AccessibilityWindowInfo = null; val a7: AccessibilityNodeProvider = null; val a8: AccessibilityInteractionClient = null; val a9: AccessibilityDelegate = null; val a10: performAction = null; val a11: performGlobalAction = null; val a12: getRootInActiveWindow = null; val a13: findAccessibilityNodeInfosByText = null; val a14: findAccessibilityNodeInfosByViewId = null; val a15: getViewIdResourceName = null; val a16: getBoundsInScreen = null; val a17: getBoundsInParent = null; val a18: isVisibleToUser = null; val a19: isAccessibilityFocused = null; val a20: ACTION_CLICK = null; val a21: ACTION_LONG_CLICK = null; val a22: ACTION_SCROLL_FORWARD = null; val a23: ACTION_SCROLL_BACKWARD = null; val a24: ACTION_ACCESSIBILITY_FOCUS = null; val a25: ACTION_CLEAR_ACCESSIBILITY_FOCUS = null; val a26: ACTION_SET_TEXT = null; val a27: ACTION_SET_SELECTION = null; val a28: ACTION_SHOW_ON_SCREEN = null; val a29: ACTION_SCROLL_TO_POSITION = null; val a30: TYPE_VIEW_CLICKED = null; val a31: TYPE_VIEW_LONG_CLICKED = null; val a32: TYPE_VIEW_TEXT_CHANGED = null; val a33: TYPE_WINDOW_STATE_CHANGED = null; val a34: TYPE_NOTIFICATION_STATE_CHANGED = null; val a35: TYPE_VIEW_HOVER_ENTER = null; val a36: TYPE_TOUCH_INTERACTION_START = null; val a37: TYPE_WINDOWS_CHANGED = null; val a38: TYPE_VIEW_SCROLLED = null; val a39: TYPE_ANNOUNCEMENT = null; val a40: TYPE_VIEW_ACCESSIBILITY_FOCUSED = null; val a41: TYPE_WINDOW_CONTENT_CHANGED = null; val a42: GLOBAL_ACTION_BACK = null; val a43: GLOBAL_ACTION_HOME = null; val a44: GLOBAL_ACTION_RECENTS = null; val a45: GLOBAL_ACTION_NOTIFICATIONS = null; val a46: GLOBAL_ACTION_QUICK_SETTINGS = null; val a47: GLOBAL_ACTION_POWER_DIALOG = null; val a48: GLOBAL_ACTION_TAKE_SCREENSHOT = null; val a49: GLOBAL_ACTION_LOCK_SCREEN = null; val a50: CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT = null; val a51: CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION = null; val a52: CAPABILITY_CAN_PERFORM_GESTURES = null; val a53: CAPABILITY_CAN_TAKE_SCREENSHOT = null; val a54: FEEDBACK_SPOKEN = null; val a55: FEEDBACK_HAPTIC = null; val a56: FEEDBACK_AUDIBLE = null; val a57: FLAG_INCLUDE_NOT_IMPORTANT_VIEWS = null; val a58: FLAG_REQUEST_TOUCH_EXPLORATION_MODE = null; val a59: FLAG_REPORT_VIEW_IDS = null; val a60: FLAG_RETRIEVE_INTERACTIVE_WINDOWS = null; val a61: AccessibilityButtonController = null; val a62: GestureDescription = null; val a63: MagnificationController = null; val a64: SoftKeyboardController = null; val a65: TakeScreenshotCallback = null; val a66: AccessibilityNodeInfoCompat = null; val a67: AccessibilityDelegateCompat = null; val a68: onAccessibilityEvent = null; val a69: onInterrupt = null; val a70: onServiceConnected = null; val a71: setServiceInfo = null; val a72: getEnabledAccessibilityServiceList = null; val a73: isTouchExplorationEnabled = null; val a74: dispatchGesture = null; val a75: getWindowsOnAllDisplays = null; val a76: AccessibilityAction = null; val a77: getCollectionInfo = null; val a78: getRangeInfo = null; val a79: MOVEMENT_GRANULARITY_CHARACTER = null; val a80: MOVEMENT_GRANULARITY_WORD = null; val a81: IMPORTANT_FOR_ACCESSIBILITY_AUTO = null; val a82: LIVE_REGION_POLITE = null; val a83: LIVE_REGION_ASSERTIVE = null; val a84: accessibility = null; val a85: android = null; val a86: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "getParent", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: accessibility = null; val a1: android = null; val a2: androidx = null; val a3: isEnabled = null; val a4: isChecked = null; val a5: isSelected = null; val a6: setText = null; val a7: setEnabled = null; val a8: refresh = null; val a9: recycle = null; val a10: obtain = null; val a11: getChild = null; val a12: getParent = null; val a13: findFocus = null; val a14: focusSearch = null; val a15: onGesture = null; val a16: onKeyEvent = null; val a17: getWindows = null; val a18: CollectionInfo = null; val a19: RangeInfo = null; val a20: TouchDelegateInfo = null; val a21: AccessibilityGestureEvent = null; val a22: AccessibilityShortcutInfo = null; val a23: FingerprintGestureController = null; val a24: GestureResultCallback = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: accessibility = null; val a1: android = null; val a2: androidx = null; val a3: isEnabled = null; val a4: isChecked = null; val a5: isSelected = null; val a6: setText = null; val a7: setEnabled = null; val a8: refresh = null; val a9: recycle = null; val a10: obtain = null; val a11: getChild = null; val a12: getParent = null; val a13: findFocus = null; val a14: focusSearch = null; val a15: onGesture = null; val a16: onKeyEvent = null; val a17: getWindows = null; val a18: CollectionInfo = null; val a19: RangeInfo = null; val a20: TouchDelegateInfo = null; val a21: AccessibilityGestureEvent = null; val a22: AccessibilityShortcutInfo = null; val a23: FingerprintGestureController = null; val a24: GestureResultCallback = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun a11ydeep439JsSwiftGroovyObjc() {
        // v0.1.439 a11ydeep audit: JS performGlobalAction stays plain and ariaLabel and window dye as before, Swift UIAccessibility dyes as before, Groovy performGlobalAction dyes, ObjC UIAccessibility dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "ariaLabel", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = performGlobalAction; const a1 = ariaLabel; const a2 = window; const a3 = navigator; const a4 = accessibility; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = performGlobalAction; const a1 = ariaLabel; const a2 = window; const a3 = navigator; const a4 = accessibility; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "ariaLabel", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = performGlobalAction; const a1 = ariaLabel; const a2 = window; const a3 = navigator; const a4 = accessibility; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = performGlobalAction; const a1 = ariaLabel; const a2 = window; const a3 = navigator; const a4 = accessibility; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "ariaLabel", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: performGlobalAction = x; let a1: ariaLabel = x; let a2: window = x; let a3: navigator = x; let a4: accessibility = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: performGlobalAction = x; let a1: ariaLabel = x; let a2: window = x; let a3: navigator = x; let a4: accessibility = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "ariaLabel", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: performGlobalAction = x; let a1: ariaLabel = x; let a2: window = x; let a3: navigator = x; let a4: accessibility = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: performGlobalAction = x; let a1: ariaLabel = x; let a2: window = x; let a3: navigator = x; let a4: accessibility = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "UIAccessibility", "var", "accessibilityLabel", "var", "var", "var", "let", "true"),
            keywords("var a0: UIAccessibility = x; var a1: accessibilityLabel = x; var a2: performGlobalAction = x; var a3: foundation = x; var a4: accessibility = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UIAccessibility = x; var a1: accessibilityLabel = x; var a2: performGlobalAction = x; var a3: foundation = x; var a4: accessibility = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "UIAccessibility", "var", "accessibilityLabel", "var", "var", "var", "let", "true"),
            keywords("var a0: UIAccessibility = x; var a1: accessibilityLabel = x; var a2: performGlobalAction = x; var a3: foundation = x; var a4: accessibility = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UIAccessibility = x; var a1: accessibilityLabel = x; var a2: performGlobalAction = x; var a3: foundation = x; var a4: accessibility = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("AccessibilityManager", "null", "AccessibilityNodeInfo", "null", "AccessibilityEvent", "null", "AccessibilityRecord", "null", "AccessibilityService", "null", "AccessibilityServiceInfo", "null", "AccessibilityWindowInfo", "null", "AccessibilityNodeProvider", "null", "AccessibilityInteractionClient", "null", "AccessibilityDelegate", "null", "performAction", "null", "performGlobalAction", "null", "getRootInActiveWindow", "null", "findAccessibilityNodeInfosByText", "null", "findAccessibilityNodeInfosByViewId", "null", "getViewIdResourceName", "null", "getBoundsInScreen", "null", "getBoundsInParent", "null", "isVisibleToUser", "null", "isAccessibilityFocused", "null", "ACTION_CLICK", "null", "ACTION_LONG_CLICK", "null", "ACTION_SCROLL_FORWARD", "null", "ACTION_SCROLL_BACKWARD", "null", "ACTION_ACCESSIBILITY_FOCUS", "null", "ACTION_CLEAR_ACCESSIBILITY_FOCUS", "null", "ACTION_SET_TEXT", "null", "ACTION_SET_SELECTION", "null", "ACTION_SHOW_ON_SCREEN", "null", "ACTION_SCROLL_TO_POSITION", "null", "TYPE_VIEW_CLICKED", "null", "TYPE_VIEW_LONG_CLICKED", "null", "TYPE_VIEW_TEXT_CHANGED", "null", "TYPE_WINDOW_STATE_CHANGED", "null", "TYPE_NOTIFICATION_STATE_CHANGED", "null", "TYPE_VIEW_HOVER_ENTER", "null", "TYPE_TOUCH_INTERACTION_START", "null", "TYPE_WINDOWS_CHANGED", "null", "TYPE_VIEW_SCROLLED", "null", "TYPE_ANNOUNCEMENT", "null", "TYPE_VIEW_ACCESSIBILITY_FOCUSED", "null", "TYPE_WINDOW_CONTENT_CHANGED", "null", "GLOBAL_ACTION_BACK", "null", "GLOBAL_ACTION_HOME", "null", "GLOBAL_ACTION_RECENTS", "null", "GLOBAL_ACTION_NOTIFICATIONS", "null", "GLOBAL_ACTION_QUICK_SETTINGS", "null", "GLOBAL_ACTION_POWER_DIALOG", "null", "GLOBAL_ACTION_TAKE_SCREENSHOT", "null", "GLOBAL_ACTION_LOCK_SCREEN", "null", "CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT", "null", "CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION", "null", "CAPABILITY_CAN_PERFORM_GESTURES", "null", "CAPABILITY_CAN_TAKE_SCREENSHOT", "null", "FEEDBACK_SPOKEN", "null", "FEEDBACK_HAPTIC", "null", "FEEDBACK_AUDIBLE", "null", "FLAG_INCLUDE_NOT_IMPORTANT_VIEWS", "null", "FLAG_REQUEST_TOUCH_EXPLORATION_MODE", "null", "FLAG_REPORT_VIEW_IDS", "null", "FLAG_RETRIEVE_INTERACTIVE_WINDOWS", "null", "AccessibilityButtonController", "null", "GestureDescription", "null", "MagnificationController", "null", "SoftKeyboardController", "null", "TakeScreenshotCallback", "null", "AccessibilityNodeInfoCompat", "null", "AccessibilityDelegateCompat", "null", "onAccessibilityEvent", "null", "onInterrupt", "null", "onServiceConnected", "null", "setServiceInfo", "null", "getEnabledAccessibilityServiceList", "null", "isTouchExplorationEnabled", "null", "dispatchGesture", "null", "getWindowsOnAllDisplays", "null", "AccessibilityAction", "null", "getCollectionInfo", "null", "getRangeInfo", "null", "MOVEMENT_GRANULARITY_CHARACTER", "null", "MOVEMENT_GRANULARITY_WORD", "null", "IMPORTANT_FOR_ACCESSIBILITY_AUTO", "null", "LIVE_REGION_POLITE", "null", "LIVE_REGION_ASSERTIVE", "null", "null", "null", "null", "def", "true"),
            keywords("AccessibilityManager a0 = null; AccessibilityNodeInfo a1 = null; AccessibilityEvent a2 = null; AccessibilityRecord a3 = null; AccessibilityService a4 = null; AccessibilityServiceInfo a5 = null; AccessibilityWindowInfo a6 = null; AccessibilityNodeProvider a7 = null; AccessibilityInteractionClient a8 = null; AccessibilityDelegate a9 = null; performAction a10 = null; performGlobalAction a11 = null; getRootInActiveWindow a12 = null; findAccessibilityNodeInfosByText a13 = null; findAccessibilityNodeInfosByViewId a14 = null; getViewIdResourceName a15 = null; getBoundsInScreen a16 = null; getBoundsInParent a17 = null; isVisibleToUser a18 = null; isAccessibilityFocused a19 = null; ACTION_CLICK a20 = null; ACTION_LONG_CLICK a21 = null; ACTION_SCROLL_FORWARD a22 = null; ACTION_SCROLL_BACKWARD a23 = null; ACTION_ACCESSIBILITY_FOCUS a24 = null; ACTION_CLEAR_ACCESSIBILITY_FOCUS a25 = null; ACTION_SET_TEXT a26 = null; ACTION_SET_SELECTION a27 = null; ACTION_SHOW_ON_SCREEN a28 = null; ACTION_SCROLL_TO_POSITION a29 = null; TYPE_VIEW_CLICKED a30 = null; TYPE_VIEW_LONG_CLICKED a31 = null; TYPE_VIEW_TEXT_CHANGED a32 = null; TYPE_WINDOW_STATE_CHANGED a33 = null; TYPE_NOTIFICATION_STATE_CHANGED a34 = null; TYPE_VIEW_HOVER_ENTER a35 = null; TYPE_TOUCH_INTERACTION_START a36 = null; TYPE_WINDOWS_CHANGED a37 = null; TYPE_VIEW_SCROLLED a38 = null; TYPE_ANNOUNCEMENT a39 = null; TYPE_VIEW_ACCESSIBILITY_FOCUSED a40 = null; TYPE_WINDOW_CONTENT_CHANGED a41 = null; GLOBAL_ACTION_BACK a42 = null; GLOBAL_ACTION_HOME a43 = null; GLOBAL_ACTION_RECENTS a44 = null; GLOBAL_ACTION_NOTIFICATIONS a45 = null; GLOBAL_ACTION_QUICK_SETTINGS a46 = null; GLOBAL_ACTION_POWER_DIALOG a47 = null; GLOBAL_ACTION_TAKE_SCREENSHOT a48 = null; GLOBAL_ACTION_LOCK_SCREEN a49 = null; CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT a50 = null; CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION a51 = null; CAPABILITY_CAN_PERFORM_GESTURES a52 = null; CAPABILITY_CAN_TAKE_SCREENSHOT a53 = null; FEEDBACK_SPOKEN a54 = null; FEEDBACK_HAPTIC a55 = null; FEEDBACK_AUDIBLE a56 = null; FLAG_INCLUDE_NOT_IMPORTANT_VIEWS a57 = null; FLAG_REQUEST_TOUCH_EXPLORATION_MODE a58 = null; FLAG_REPORT_VIEW_IDS a59 = null; FLAG_RETRIEVE_INTERACTIVE_WINDOWS a60 = null; AccessibilityButtonController a61 = null; GestureDescription a62 = null; MagnificationController a63 = null; SoftKeyboardController a64 = null; TakeScreenshotCallback a65 = null; AccessibilityNodeInfoCompat a66 = null; AccessibilityDelegateCompat a67 = null; onAccessibilityEvent a68 = null; onInterrupt a69 = null; onServiceConnected a70 = null; setServiceInfo a71 = null; getEnabledAccessibilityServiceList a72 = null; isTouchExplorationEnabled a73 = null; dispatchGesture a74 = null; getWindowsOnAllDisplays a75 = null; AccessibilityAction a76 = null; getCollectionInfo a77 = null; getRangeInfo a78 = null; MOVEMENT_GRANULARITY_CHARACTER a79 = null; MOVEMENT_GRANULARITY_WORD a80 = null; IMPORTANT_FOR_ACCESSIBILITY_AUTO a81 = null; LIVE_REGION_POLITE a82 = null; LIVE_REGION_ASSERTIVE a83 = null; accessibility a84 = null; android a85 = null; androidx a86 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("AccessibilityManager a0 = null; AccessibilityNodeInfo a1 = null; AccessibilityEvent a2 = null; AccessibilityRecord a3 = null; AccessibilityService a4 = null; AccessibilityServiceInfo a5 = null; AccessibilityWindowInfo a6 = null; AccessibilityNodeProvider a7 = null; AccessibilityInteractionClient a8 = null; AccessibilityDelegate a9 = null; performAction a10 = null; performGlobalAction a11 = null; getRootInActiveWindow a12 = null; findAccessibilityNodeInfosByText a13 = null; findAccessibilityNodeInfosByViewId a14 = null; getViewIdResourceName a15 = null; getBoundsInScreen a16 = null; getBoundsInParent a17 = null; isVisibleToUser a18 = null; isAccessibilityFocused a19 = null; ACTION_CLICK a20 = null; ACTION_LONG_CLICK a21 = null; ACTION_SCROLL_FORWARD a22 = null; ACTION_SCROLL_BACKWARD a23 = null; ACTION_ACCESSIBILITY_FOCUS a24 = null; ACTION_CLEAR_ACCESSIBILITY_FOCUS a25 = null; ACTION_SET_TEXT a26 = null; ACTION_SET_SELECTION a27 = null; ACTION_SHOW_ON_SCREEN a28 = null; ACTION_SCROLL_TO_POSITION a29 = null; TYPE_VIEW_CLICKED a30 = null; TYPE_VIEW_LONG_CLICKED a31 = null; TYPE_VIEW_TEXT_CHANGED a32 = null; TYPE_WINDOW_STATE_CHANGED a33 = null; TYPE_NOTIFICATION_STATE_CHANGED a34 = null; TYPE_VIEW_HOVER_ENTER a35 = null; TYPE_TOUCH_INTERACTION_START a36 = null; TYPE_WINDOWS_CHANGED a37 = null; TYPE_VIEW_SCROLLED a38 = null; TYPE_ANNOUNCEMENT a39 = null; TYPE_VIEW_ACCESSIBILITY_FOCUSED a40 = null; TYPE_WINDOW_CONTENT_CHANGED a41 = null; GLOBAL_ACTION_BACK a42 = null; GLOBAL_ACTION_HOME a43 = null; GLOBAL_ACTION_RECENTS a44 = null; GLOBAL_ACTION_NOTIFICATIONS a45 = null; GLOBAL_ACTION_QUICK_SETTINGS a46 = null; GLOBAL_ACTION_POWER_DIALOG a47 = null; GLOBAL_ACTION_TAKE_SCREENSHOT a48 = null; GLOBAL_ACTION_LOCK_SCREEN a49 = null; CAPABILITY_CAN_RETRIEVE_WINDOW_CONTENT a50 = null; CAPABILITY_CAN_REQUEST_TOUCH_EXPLORATION a51 = null; CAPABILITY_CAN_PERFORM_GESTURES a52 = null; CAPABILITY_CAN_TAKE_SCREENSHOT a53 = null; FEEDBACK_SPOKEN a54 = null; FEEDBACK_HAPTIC a55 = null; FEEDBACK_AUDIBLE a56 = null; FLAG_INCLUDE_NOT_IMPORTANT_VIEWS a57 = null; FLAG_REQUEST_TOUCH_EXPLORATION_MODE a58 = null; FLAG_REPORT_VIEW_IDS a59 = null; FLAG_RETRIEVE_INTERACTIVE_WINDOWS a60 = null; AccessibilityButtonController a61 = null; GestureDescription a62 = null; MagnificationController a63 = null; SoftKeyboardController a64 = null; TakeScreenshotCallback a65 = null; AccessibilityNodeInfoCompat a66 = null; AccessibilityDelegateCompat a67 = null; onAccessibilityEvent a68 = null; onInterrupt a69 = null; onServiceConnected a70 = null; setServiceInfo a71 = null; getEnabledAccessibilityServiceList a72 = null; isTouchExplorationEnabled a73 = null; dispatchGesture a74 = null; getWindowsOnAllDisplays a75 = null; AccessibilityAction a76 = null; getCollectionInfo a77 = null; getRangeInfo a78 = null; MOVEMENT_GRANULARITY_CHARACTER a79 = null; MOVEMENT_GRANULARITY_WORD a80 = null; IMPORTANT_FOR_ACCESSIBILITY_AUTO a81 = null; LIVE_REGION_POLITE a82 = null; LIVE_REGION_ASSERTIVE a83 = null; accessibility a84 = null; android a85 = null; androidx a86 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("accessibility a0 = null; android a1 = null; androidx a2 = null; isEnabled a3 = null; isChecked a4 = null; isSelected a5 = null; setText a6 = null; setEnabled a7 = null; refresh a8 = null; recycle a9 = null; obtain a10 = null; getChild a11 = null; getParent a12 = null; findFocus a13 = null; focusSearch a14 = null; onGesture a15 = null; onKeyEvent a16 = null; getWindows a17 = null; CollectionInfo a18 = null; RangeInfo a19 = null; TouchDelegateInfo a20 = null; AccessibilityGestureEvent a21 = null; AccessibilityShortcutInfo a22 = null; FingerprintGestureController a23 = null; GestureResultCallback a24 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("accessibility a0 = null; android a1 = null; androidx a2 = null; isEnabled a3 = null; isChecked a4 = null; isSelected a5 = null; setText a6 = null; setEnabled a7 = null; refresh a8 = null; recycle a9 = null; obtain a10 = null; getChild a11 = null; getParent a12 = null; findFocus a13 = null; focusSearch a14 = null; onGesture a15 = null; onKeyEvent a16 = null; getWindows a17 = null; CollectionInfo a18 = null; RangeInfo a19 = null; TouchDelegateInfo a20 = null; AccessibilityGestureEvent a21 = null; AccessibilityShortcutInfo a22 = null; FingerprintGestureController a23 = null; GestureResultCallback a24 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("UIAccessibility", "nil", "UIAccessibilityElement", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UIAccessibility *a0 = nil; UIAccessibilityElement *a1 = nil; performGlobalAction *a2 = nil; foundation *a3 = nil; accessibility *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UIAccessibility *a0 = nil; UIAccessibilityElement *a1 = nil; performGlobalAction *a2 = nil; foundation *a3 = nil; accessibility *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("UIAccessibility", "nil", "UIAccessibilityElement", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UIAccessibility *a0 = nil; UIAccessibilityElement *a1 = nil; performGlobalAction *a2 = nil; foundation *a3 = nil; accessibility *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UIAccessibility *a0 = nil; UIAccessibilityElement *a1 = nil; performGlobalAction *a2 = nil; foundation *a3 = nil; accessibility *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun a11ydeep439DartCsHtmlPythonConfirm() {
        // v0.1.439 a11ydeep audit: Dart Semantics dyes as before and performGlobalAction stays plain, C# AutomationPeer dyes as before; HTML data-a11y dyes as before, Python performGlobalAction stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "Semantics", "var", "SemanticsNode", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Semantics = x; var a1: SemanticsNode = x; var a2: performGlobalAction = x; var a3: flutter = x; var a4: dart = x; var a5: accessibility = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Semantics = x; var a1: SemanticsNode = x; var a2: performGlobalAction = x; var a3: flutter = x; var a4: dart = x; var a5: accessibility = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "Semantics", "var", "SemanticsNode", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Semantics = x; var a1: SemanticsNode = x; var a2: performGlobalAction = x; var a3: flutter = x; var a4: dart = x; var a5: accessibility = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Semantics = x; var a1: SemanticsNode = x; var a2: performGlobalAction = x; var a3: flutter = x; var a4: dart = x; var a5: accessibility = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("AutomationPeer", "null", "AutomationProperties", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("AutomationPeer a0 = null; AutomationProperties a1 = null; performGlobalAction a2 = null; windows a3 = null; system a4 = null; accessibility a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("AutomationPeer a0 = null; AutomationProperties a1 = null; performGlobalAction a2 = null; windows a3 = null; system a4 = null; accessibility a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("AutomationPeer", "null", "AutomationProperties", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("AutomationPeer a0 = null; AutomationProperties a1 = null; performGlobalAction a2 = null; windows a3 = null; system a4 = null; accessibility a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("AutomationPeer a0 = null; AutomationProperties a1 = null; performGlobalAction a2 = null; windows a3 = null; system a4 = null; accessibility a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-a11y", "a11y", "</div", "<script", "</script"),
            keywords("<div data-a11y=\"secret\" a11y=\"x\"></div><script>const a = a11y;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-a11y=\"secret\" a11y=\"x\"></div><script>const a = a11y;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-a11y", "a11y", "</div", "<script", "</script"),
            keywords("<div data-a11y=\"secret\" a11y=\"x\"></div><script>const a = a11y;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-a11y=\"secret\" a11y=\"x\"></div><script>const a = a11y;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = performGlobalAction\nb = accessibility\nc = accessibility\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = performGlobalAction\nb = accessibility\nc = accessibility\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = performGlobalAction\nb = accessibility\nc = accessibility\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = performGlobalAction\nb = accessibility\nc = accessibility\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: A11yDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: A11yDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 439\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 439\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 439\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 439\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = A11yDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = A11yDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 439; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 439; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 439\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 439\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 439\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 439\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 439; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 439; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 439; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 439; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: A11yDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: A11yDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 439\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 439\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 439\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 439\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = A11yDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = A11yDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 439; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 439; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 439\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 439\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 439\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 439\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 439; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 439; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 439; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 439; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("A11yDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("A11yDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("A11yDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("A11yDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
