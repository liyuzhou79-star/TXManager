package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageBackGestureTest: backgesture audit tests
 * in v0.1.398 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageBackGestureTest {

    @Test
    fun backgesture398KotlinJavaScala() {
        // v0.1.398 backgesture audit: Kotlin OnBackPressedDispatcher and enableOnBackInvokedCallback, Java BackEventCompat, Scala OnBackPressedDispatcher, OnBackInvokedCallback dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "OnBackInvokedCallback", "val", "OnBackInvokedDispatcher", "val", "OnBackPressedDispatcher", "val", "OnBackPressedCallback", "val", "BackEventCompat", "val", "BackEvent", "val", "PredictiveBackHandler", "val", "BackHandler", "val", "OnBackPressedDispatcherOwner", "val", "ViewTreeOnBackPressedDispatcherOwner", "val", "LocalOnBackPressedDispatcherOwner", "val", "ComponentActivity", "val", "Activity", "val", "enableOnBackInvokedCallback", "val", "onBackInvoked", "val", "onBackStarted", "val", "onBackProgressed", "val", "onBackCancelled", "val", "onBackPressed", "val", "handleOnBackPressed", "val", "getOnBackInvokedDispatcher", "val", "getOnBackPressedDispatcher", "val", "registerOnBackInvokedCallback", "val", "unregisterOnBackInvokedCallback", "val", "hasEnabledCallbacks", "val", "EDGE_LEFT", "val", "EDGE_RIGHT", "val", "PRIORITY_DEFAULT", "val", "PRIORITY_OVERLAY", "val", "KEYCODE_BACK", "val", "getTouchX", "val", "getTouchY", "val", "getProgress", "val", "getSwipeEdge", "val", "touchX", "val", "touchY", "val", "swipeEdge", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: OnBackInvokedCallback = x; val a1: OnBackInvokedDispatcher = x; val a2: OnBackPressedDispatcher = x; val a3: OnBackPressedCallback = x; val a4: BackEventCompat = x; val a5: BackEvent = x; val a6: PredictiveBackHandler = x; val a7: BackHandler = x; val a8: OnBackPressedDispatcherOwner = x; val a9: ViewTreeOnBackPressedDispatcherOwner = x; val a10: LocalOnBackPressedDispatcherOwner = x; val a11: ComponentActivity = x; val a12: Activity = x; val a13: enableOnBackInvokedCallback = x; val a14: onBackInvoked = x; val a15: onBackStarted = x; val a16: onBackProgressed = x; val a17: onBackCancelled = x; val a18: onBackPressed = x; val a19: handleOnBackPressed = x; val a20: getOnBackInvokedDispatcher = x; val a21: getOnBackPressedDispatcher = x; val a22: registerOnBackInvokedCallback = x; val a23: unregisterOnBackInvokedCallback = x; val a24: hasEnabledCallbacks = x; val a25: EDGE_LEFT = x; val a26: EDGE_RIGHT = x; val a27: PRIORITY_DEFAULT = x; val a28: PRIORITY_OVERLAY = x; val a29: KEYCODE_BACK = x; val a30: getTouchX = x; val a31: getTouchY = x; val a32: getProgress = x; val a33: getSwipeEdge = x; val a34: touchX = x; val a35: touchY = x; val a36: swipeEdge = x; val a37: back = x; val a38: gesture = x; val a39: swipe = x; val a40: android = x; val a41: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: OnBackInvokedCallback = x; val a1: OnBackInvokedDispatcher = x; val a2: OnBackPressedDispatcher = x; val a3: OnBackPressedCallback = x; val a4: BackEventCompat = x; val a5: BackEvent = x; val a6: PredictiveBackHandler = x; val a7: BackHandler = x; val a8: OnBackPressedDispatcherOwner = x; val a9: ViewTreeOnBackPressedDispatcherOwner = x; val a10: LocalOnBackPressedDispatcherOwner = x; val a11: ComponentActivity = x; val a12: Activity = x; val a13: enableOnBackInvokedCallback = x; val a14: onBackInvoked = x; val a15: onBackStarted = x; val a16: onBackProgressed = x; val a17: onBackCancelled = x; val a18: onBackPressed = x; val a19: handleOnBackPressed = x; val a20: getOnBackInvokedDispatcher = x; val a21: getOnBackPressedDispatcher = x; val a22: registerOnBackInvokedCallback = x; val a23: unregisterOnBackInvokedCallback = x; val a24: hasEnabledCallbacks = x; val a25: EDGE_LEFT = x; val a26: EDGE_RIGHT = x; val a27: PRIORITY_DEFAULT = x; val a28: PRIORITY_OVERLAY = x; val a29: KEYCODE_BACK = x; val a30: getTouchX = x; val a31: getTouchY = x; val a32: getProgress = x; val a33: getSwipeEdge = x; val a34: touchX = x; val a35: touchY = x; val a36: swipeEdge = x; val a37: back = x; val a38: gesture = x; val a39: swipe = x; val a40: android = x; val a41: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "popBackStack", "val", "popBackStackImmediate", "val", "getBackStackEntryCount", "val", "BackStackEntry", "val", "dispatchKeyEvent", "val", "val", "val", "val", "addCallback", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: popBackStack = x; val a1: popBackStackImmediate = x; val a2: getBackStackEntryCount = x; val a3: BackStackEntry = x; val a4: dispatchKeyEvent = x; val a5: setEnabled = x; val a6: isEnabled = x; val a7: remove = x; val a8: addCallback = x; val a9: OnBackAnimationCallback = x; val a10: BackAnimationController = x; val a11: PredictiveBackAnimation = x; val a12: SystemBackAnimation = x; val a13: BackGesture = x; val a14: GestureNavigation = x; val a15: addOnBackPressedCallback = x; val a16: setOnBackInvokedCallback = x; val a17: registerOnBackPressedCallback = x; val a18: onBackInvokedCallback = x; val a19: predictiveBackProgress = x; val a20: rememberPredictiveBackProgress = x; val a21: fromBackEvent = x; val a22: back = x; val a23: gesture = x; val a24: swipe = x; val a25: progress = x; val a26: cancel = x; val a27: start = x; val a28: android = x; val a29: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: popBackStack = x; val a1: popBackStackImmediate = x; val a2: getBackStackEntryCount = x; val a3: BackStackEntry = x; val a4: dispatchKeyEvent = x; val a5: setEnabled = x; val a6: isEnabled = x; val a7: remove = x; val a8: addCallback = x; val a9: OnBackAnimationCallback = x; val a10: BackAnimationController = x; val a11: PredictiveBackAnimation = x; val a12: SystemBackAnimation = x; val a13: BackGesture = x; val a14: GestureNavigation = x; val a15: addOnBackPressedCallback = x; val a16: setOnBackInvokedCallback = x; val a17: registerOnBackPressedCallback = x; val a18: onBackInvokedCallback = x; val a19: predictiveBackProgress = x; val a20: rememberPredictiveBackProgress = x; val a21: fromBackEvent = x; val a22: back = x; val a23: gesture = x; val a24: swipe = x; val a25: progress = x; val a26: cancel = x; val a27: start = x; val a28: android = x; val a29: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("OnBackInvokedCallback", "null", "OnBackInvokedDispatcher", "null", "OnBackPressedDispatcher", "null", "OnBackPressedCallback", "null", "BackEventCompat", "null", "BackEvent", "null", "PredictiveBackHandler", "null", "BackHandler", "null", "OnBackPressedDispatcherOwner", "null", "ViewTreeOnBackPressedDispatcherOwner", "null", "LocalOnBackPressedDispatcherOwner", "null", "ComponentActivity", "null", "Activity", "null", "enableOnBackInvokedCallback", "null", "onBackInvoked", "null", "onBackStarted", "null", "onBackProgressed", "null", "onBackCancelled", "null", "onBackPressed", "null", "handleOnBackPressed", "null", "getOnBackInvokedDispatcher", "null", "getOnBackPressedDispatcher", "null", "registerOnBackInvokedCallback", "null", "unregisterOnBackInvokedCallback", "null", "hasEnabledCallbacks", "null", "EDGE_LEFT", "null", "EDGE_RIGHT", "null", "PRIORITY_DEFAULT", "null", "PRIORITY_OVERLAY", "null", "KEYCODE_BACK", "null", "getTouchX", "null", "getTouchY", "null", "getProgress", "null", "getSwipeEdge", "null", "touchX", "null", "touchY", "null", "swipeEdge", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("OnBackInvokedCallback a0 = null; OnBackInvokedDispatcher a1 = null; OnBackPressedDispatcher a2 = null; OnBackPressedCallback a3 = null; BackEventCompat a4 = null; BackEvent a5 = null; PredictiveBackHandler a6 = null; BackHandler a7 = null; OnBackPressedDispatcherOwner a8 = null; ViewTreeOnBackPressedDispatcherOwner a9 = null; LocalOnBackPressedDispatcherOwner a10 = null; ComponentActivity a11 = null; Activity a12 = null; enableOnBackInvokedCallback a13 = null; onBackInvoked a14 = null; onBackStarted a15 = null; onBackProgressed a16 = null; onBackCancelled a17 = null; onBackPressed a18 = null; handleOnBackPressed a19 = null; getOnBackInvokedDispatcher a20 = null; getOnBackPressedDispatcher a21 = null; registerOnBackInvokedCallback a22 = null; unregisterOnBackInvokedCallback a23 = null; hasEnabledCallbacks a24 = null; EDGE_LEFT a25 = null; EDGE_RIGHT a26 = null; PRIORITY_DEFAULT a27 = null; PRIORITY_OVERLAY a28 = null; KEYCODE_BACK a29 = null; getTouchX a30 = null; getTouchY a31 = null; getProgress a32 = null; getSwipeEdge a33 = null; touchX a34 = null; touchY a35 = null; swipeEdge a36 = null; back a37 = null; gesture a38 = null; swipe a39 = null; android a40 = null; androidx a41 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("OnBackInvokedCallback a0 = null; OnBackInvokedDispatcher a1 = null; OnBackPressedDispatcher a2 = null; OnBackPressedCallback a3 = null; BackEventCompat a4 = null; BackEvent a5 = null; PredictiveBackHandler a6 = null; BackHandler a7 = null; OnBackPressedDispatcherOwner a8 = null; ViewTreeOnBackPressedDispatcherOwner a9 = null; LocalOnBackPressedDispatcherOwner a10 = null; ComponentActivity a11 = null; Activity a12 = null; enableOnBackInvokedCallback a13 = null; onBackInvoked a14 = null; onBackStarted a15 = null; onBackProgressed a16 = null; onBackCancelled a17 = null; onBackPressed a18 = null; handleOnBackPressed a19 = null; getOnBackInvokedDispatcher a20 = null; getOnBackPressedDispatcher a21 = null; registerOnBackInvokedCallback a22 = null; unregisterOnBackInvokedCallback a23 = null; hasEnabledCallbacks a24 = null; EDGE_LEFT a25 = null; EDGE_RIGHT a26 = null; PRIORITY_DEFAULT a27 = null; PRIORITY_OVERLAY a28 = null; KEYCODE_BACK a29 = null; getTouchX a30 = null; getTouchY a31 = null; getProgress a32 = null; getSwipeEdge a33 = null; touchX a34 = null; touchY a35 = null; swipeEdge a36 = null; back a37 = null; gesture a38 = null; swipe a39 = null; android a40 = null; androidx a41 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("popBackStack", "null", "popBackStackImmediate", "null", "getBackStackEntryCount", "null", "BackStackEntry", "null", "dispatchKeyEvent", "null", "null", "null", "null", "addCallback", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("popBackStack a0 = null; popBackStackImmediate a1 = null; getBackStackEntryCount a2 = null; BackStackEntry a3 = null; dispatchKeyEvent a4 = null; setEnabled a5 = null; isEnabled a6 = null; remove a7 = null; addCallback a8 = null; OnBackAnimationCallback a9 = null; BackAnimationController a10 = null; PredictiveBackAnimation a11 = null; SystemBackAnimation a12 = null; BackGesture a13 = null; GestureNavigation a14 = null; addOnBackPressedCallback a15 = null; setOnBackInvokedCallback a16 = null; registerOnBackPressedCallback a17 = null; onBackInvokedCallback a18 = null; predictiveBackProgress a19 = null; rememberPredictiveBackProgress a20 = null; fromBackEvent a21 = null; back a22 = null; gesture a23 = null; swipe a24 = null; progress a25 = null; cancel a26 = null; start a27 = null; android a28 = null; androidx a29 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("popBackStack a0 = null; popBackStackImmediate a1 = null; getBackStackEntryCount a2 = null; BackStackEntry a3 = null; dispatchKeyEvent a4 = null; setEnabled a5 = null; isEnabled a6 = null; remove a7 = null; addCallback a8 = null; OnBackAnimationCallback a9 = null; BackAnimationController a10 = null; PredictiveBackAnimation a11 = null; SystemBackAnimation a12 = null; BackGesture a13 = null; GestureNavigation a14 = null; addOnBackPressedCallback a15 = null; setOnBackInvokedCallback a16 = null; registerOnBackPressedCallback a17 = null; onBackInvokedCallback a18 = null; predictiveBackProgress a19 = null; rememberPredictiveBackProgress a20 = null; fromBackEvent a21 = null; back a22 = null; gesture a23 = null; swipe a24 = null; progress a25 = null; cancel a26 = null; start a27 = null; android a28 = null; androidx a29 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "OnBackInvokedCallback", "null", "val", "OnBackInvokedDispatcher", "null", "val", "OnBackPressedDispatcher", "null", "val", "OnBackPressedCallback", "null", "val", "BackEventCompat", "null", "val", "BackEvent", "null", "val", "PredictiveBackHandler", "null", "val", "BackHandler", "null", "val", "OnBackPressedDispatcherOwner", "null", "val", "ViewTreeOnBackPressedDispatcherOwner", "null", "val", "LocalOnBackPressedDispatcherOwner", "null", "val", "ComponentActivity", "null", "val", "Activity", "null", "val", "enableOnBackInvokedCallback", "null", "val", "onBackInvoked", "null", "val", "onBackStarted", "null", "val", "onBackProgressed", "null", "val", "onBackCancelled", "null", "val", "onBackPressed", "null", "val", "handleOnBackPressed", "null", "val", "getOnBackInvokedDispatcher", "null", "val", "getOnBackPressedDispatcher", "null", "val", "registerOnBackInvokedCallback", "null", "val", "unregisterOnBackInvokedCallback", "null", "val", "hasEnabledCallbacks", "null", "val", "EDGE_LEFT", "null", "val", "EDGE_RIGHT", "null", "val", "PRIORITY_DEFAULT", "null", "val", "PRIORITY_OVERLAY", "null", "val", "KEYCODE_BACK", "null", "val", "getTouchX", "null", "val", "getTouchY", "null", "val", "getProgress", "null", "val", "getSwipeEdge", "null", "val", "touchX", "null", "val", "touchY", "null", "val", "swipeEdge", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: OnBackInvokedCallback = null; val a1: OnBackInvokedDispatcher = null; val a2: OnBackPressedDispatcher = null; val a3: OnBackPressedCallback = null; val a4: BackEventCompat = null; val a5: BackEvent = null; val a6: PredictiveBackHandler = null; val a7: BackHandler = null; val a8: OnBackPressedDispatcherOwner = null; val a9: ViewTreeOnBackPressedDispatcherOwner = null; val a10: LocalOnBackPressedDispatcherOwner = null; val a11: ComponentActivity = null; val a12: Activity = null; val a13: enableOnBackInvokedCallback = null; val a14: onBackInvoked = null; val a15: onBackStarted = null; val a16: onBackProgressed = null; val a17: onBackCancelled = null; val a18: onBackPressed = null; val a19: handleOnBackPressed = null; val a20: getOnBackInvokedDispatcher = null; val a21: getOnBackPressedDispatcher = null; val a22: registerOnBackInvokedCallback = null; val a23: unregisterOnBackInvokedCallback = null; val a24: hasEnabledCallbacks = null; val a25: EDGE_LEFT = null; val a26: EDGE_RIGHT = null; val a27: PRIORITY_DEFAULT = null; val a28: PRIORITY_OVERLAY = null; val a29: KEYCODE_BACK = null; val a30: getTouchX = null; val a31: getTouchY = null; val a32: getProgress = null; val a33: getSwipeEdge = null; val a34: touchX = null; val a35: touchY = null; val a36: swipeEdge = null; val a37: back = null; val a38: gesture = null; val a39: swipe = null; val a40: android = null; val a41: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: OnBackInvokedCallback = null; val a1: OnBackInvokedDispatcher = null; val a2: OnBackPressedDispatcher = null; val a3: OnBackPressedCallback = null; val a4: BackEventCompat = null; val a5: BackEvent = null; val a6: PredictiveBackHandler = null; val a7: BackHandler = null; val a8: OnBackPressedDispatcherOwner = null; val a9: ViewTreeOnBackPressedDispatcherOwner = null; val a10: LocalOnBackPressedDispatcherOwner = null; val a11: ComponentActivity = null; val a12: Activity = null; val a13: enableOnBackInvokedCallback = null; val a14: onBackInvoked = null; val a15: onBackStarted = null; val a16: onBackProgressed = null; val a17: onBackCancelled = null; val a18: onBackPressed = null; val a19: handleOnBackPressed = null; val a20: getOnBackInvokedDispatcher = null; val a21: getOnBackPressedDispatcher = null; val a22: registerOnBackInvokedCallback = null; val a23: unregisterOnBackInvokedCallback = null; val a24: hasEnabledCallbacks = null; val a25: EDGE_LEFT = null; val a26: EDGE_RIGHT = null; val a27: PRIORITY_DEFAULT = null; val a28: PRIORITY_OVERLAY = null; val a29: KEYCODE_BACK = null; val a30: getTouchX = null; val a31: getTouchY = null; val a32: getProgress = null; val a33: getSwipeEdge = null; val a34: touchX = null; val a35: touchY = null; val a36: swipeEdge = null; val a37: back = null; val a38: gesture = null; val a39: swipe = null; val a40: android = null; val a41: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "popBackStack", "null", "val", "popBackStackImmediate", "null", "val", "getBackStackEntryCount", "null", "val", "BackStackEntry", "null", "val", "dispatchKeyEvent", "null", "val", "null", "val", "null", "val", "null", "val", "addCallback", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: popBackStack = null; val a1: popBackStackImmediate = null; val a2: getBackStackEntryCount = null; val a3: BackStackEntry = null; val a4: dispatchKeyEvent = null; val a5: setEnabled = null; val a6: isEnabled = null; val a7: remove = null; val a8: addCallback = null; val a9: OnBackAnimationCallback = null; val a10: BackAnimationController = null; val a11: PredictiveBackAnimation = null; val a12: SystemBackAnimation = null; val a13: BackGesture = null; val a14: GestureNavigation = null; val a15: addOnBackPressedCallback = null; val a16: setOnBackInvokedCallback = null; val a17: registerOnBackPressedCallback = null; val a18: onBackInvokedCallback = null; val a19: predictiveBackProgress = null; val a20: rememberPredictiveBackProgress = null; val a21: fromBackEvent = null; val a22: back = null; val a23: gesture = null; val a24: swipe = null; val a25: progress = null; val a26: cancel = null; val a27: start = null; val a28: android = null; val a29: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: popBackStack = null; val a1: popBackStackImmediate = null; val a2: getBackStackEntryCount = null; val a3: BackStackEntry = null; val a4: dispatchKeyEvent = null; val a5: setEnabled = null; val a6: isEnabled = null; val a7: remove = null; val a8: addCallback = null; val a9: OnBackAnimationCallback = null; val a10: BackAnimationController = null; val a11: PredictiveBackAnimation = null; val a12: SystemBackAnimation = null; val a13: BackGesture = null; val a14: GestureNavigation = null; val a15: addOnBackPressedCallback = null; val a16: setOnBackInvokedCallback = null; val a17: registerOnBackPressedCallback = null; val a18: onBackInvokedCallback = null; val a19: predictiveBackProgress = null; val a20: rememberPredictiveBackProgress = null; val a21: fromBackEvent = null; val a22: back = null; val a23: gesture = null; val a24: swipe = null; val a25: progress = null; val a26: cancel = null; val a27: start = null; val a28: android = null; val a29: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun backgesture398JsSwiftGroovyObjc() {
        // v0.1.398 backgesture audit: JS window dyes as before and OnBackInvokedCallback stays plain, Swift OnBackInvokedCallback stays plain, Groovy BackEventCompat dyes, ObjC OnBackInvokedCallback stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "beforeunload", "const", "true"),
            keywords("const a0 = OnBackInvokedCallback; const a1 = OnBackPressedDispatcher; const a2 = BackEventCompat; const a3 = enableOnBackInvokedCallback; const a4 = back; const a5 = gesture; const a6 = swipe; const a7 = window; const a8 = navigator; const a9 = popstate; const a10 = beforeunload; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = OnBackInvokedCallback; const a1 = OnBackPressedDispatcher; const a2 = BackEventCompat; const a3 = enableOnBackInvokedCallback; const a4 = back; const a5 = gesture; const a6 = swipe; const a7 = window; const a8 = navigator; const a9 = popstate; const a10 = beforeunload; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "beforeunload", "const", "true"),
            keywords("const a0 = OnBackInvokedCallback; const a1 = OnBackPressedDispatcher; const a2 = BackEventCompat; const a3 = enableOnBackInvokedCallback; const a4 = back; const a5 = gesture; const a6 = swipe; const a7 = window; const a8 = navigator; const a9 = popstate; const a10 = beforeunload; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = OnBackInvokedCallback; const a1 = OnBackPressedDispatcher; const a2 = BackEventCompat; const a3 = enableOnBackInvokedCallback; const a4 = back; const a5 = gesture; const a6 = swipe; const a7 = window; const a8 = navigator; const a9 = popstate; const a10 = beforeunload; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "let", "beforeunload", "const", "boolean", "true"),
            keywords("let a0: OnBackInvokedCallback = x; let a1: OnBackPressedDispatcher = x; let a2: BackEventCompat = x; let a3: enableOnBackInvokedCallback = x; let a4: back = x; let a5: gesture = x; let a6: swipe = x; let a7: window = x; let a8: navigator = x; let a9: popstate = x; let a10: beforeunload = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: OnBackInvokedCallback = x; let a1: OnBackPressedDispatcher = x; let a2: BackEventCompat = x; let a3: enableOnBackInvokedCallback = x; let a4: back = x; let a5: gesture = x; let a6: swipe = x; let a7: window = x; let a8: navigator = x; let a9: popstate = x; let a10: beforeunload = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "let", "beforeunload", "const", "boolean", "true"),
            keywords("let a0: OnBackInvokedCallback = x; let a1: OnBackPressedDispatcher = x; let a2: BackEventCompat = x; let a3: enableOnBackInvokedCallback = x; let a4: back = x; let a5: gesture = x; let a6: swipe = x; let a7: window = x; let a8: navigator = x; let a9: popstate = x; let a10: beforeunload = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: OnBackInvokedCallback = x; let a1: OnBackPressedDispatcher = x; let a2: BackEventCompat = x; let a3: enableOnBackInvokedCallback = x; let a4: back = x; let a5: gesture = x; let a6: swipe = x; let a7: window = x; let a8: navigator = x; let a9: popstate = x; let a10: beforeunload = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: OnBackInvokedCallback = x; var a1: OnBackPressedDispatcher = x; var a2: BackEventCompat = x; var a3: enableOnBackInvokedCallback = x; var a4: interactivePopGestureRecognizer = x; var a5: back = x; var a6: gesture = x; var a7: swipe = x; var a8: foundation = x; var a9: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: OnBackInvokedCallback = x; var a1: OnBackPressedDispatcher = x; var a2: BackEventCompat = x; var a3: enableOnBackInvokedCallback = x; var a4: interactivePopGestureRecognizer = x; var a5: back = x; var a6: gesture = x; var a7: swipe = x; var a8: foundation = x; var a9: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: OnBackInvokedCallback = x; var a1: OnBackPressedDispatcher = x; var a2: BackEventCompat = x; var a3: enableOnBackInvokedCallback = x; var a4: interactivePopGestureRecognizer = x; var a5: back = x; var a6: gesture = x; var a7: swipe = x; var a8: foundation = x; var a9: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: OnBackInvokedCallback = x; var a1: OnBackPressedDispatcher = x; var a2: BackEventCompat = x; var a3: enableOnBackInvokedCallback = x; var a4: interactivePopGestureRecognizer = x; var a5: back = x; var a6: gesture = x; var a7: swipe = x; var a8: foundation = x; var a9: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("OnBackInvokedCallback", "null", "OnBackInvokedDispatcher", "null", "OnBackPressedDispatcher", "null", "OnBackPressedCallback", "null", "BackEventCompat", "null", "BackEvent", "null", "PredictiveBackHandler", "null", "BackHandler", "null", "OnBackPressedDispatcherOwner", "null", "ViewTreeOnBackPressedDispatcherOwner", "null", "LocalOnBackPressedDispatcherOwner", "null", "ComponentActivity", "null", "Activity", "null", "enableOnBackInvokedCallback", "null", "onBackInvoked", "null", "onBackStarted", "null", "onBackProgressed", "null", "onBackCancelled", "null", "onBackPressed", "null", "handleOnBackPressed", "null", "getOnBackInvokedDispatcher", "null", "getOnBackPressedDispatcher", "null", "registerOnBackInvokedCallback", "null", "unregisterOnBackInvokedCallback", "null", "hasEnabledCallbacks", "null", "EDGE_LEFT", "null", "EDGE_RIGHT", "null", "PRIORITY_DEFAULT", "null", "PRIORITY_OVERLAY", "null", "KEYCODE_BACK", "null", "getTouchX", "null", "getTouchY", "null", "getProgress", "null", "getSwipeEdge", "null", "touchX", "null", "touchY", "null", "swipeEdge", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("OnBackInvokedCallback a0 = null; OnBackInvokedDispatcher a1 = null; OnBackPressedDispatcher a2 = null; OnBackPressedCallback a3 = null; BackEventCompat a4 = null; BackEvent a5 = null; PredictiveBackHandler a6 = null; BackHandler a7 = null; OnBackPressedDispatcherOwner a8 = null; ViewTreeOnBackPressedDispatcherOwner a9 = null; LocalOnBackPressedDispatcherOwner a10 = null; ComponentActivity a11 = null; Activity a12 = null; enableOnBackInvokedCallback a13 = null; onBackInvoked a14 = null; onBackStarted a15 = null; onBackProgressed a16 = null; onBackCancelled a17 = null; onBackPressed a18 = null; handleOnBackPressed a19 = null; getOnBackInvokedDispatcher a20 = null; getOnBackPressedDispatcher a21 = null; registerOnBackInvokedCallback a22 = null; unregisterOnBackInvokedCallback a23 = null; hasEnabledCallbacks a24 = null; EDGE_LEFT a25 = null; EDGE_RIGHT a26 = null; PRIORITY_DEFAULT a27 = null; PRIORITY_OVERLAY a28 = null; KEYCODE_BACK a29 = null; getTouchX a30 = null; getTouchY a31 = null; getProgress a32 = null; getSwipeEdge a33 = null; touchX a34 = null; touchY a35 = null; swipeEdge a36 = null; back a37 = null; gesture a38 = null; swipe a39 = null; android a40 = null; androidx a41 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("OnBackInvokedCallback a0 = null; OnBackInvokedDispatcher a1 = null; OnBackPressedDispatcher a2 = null; OnBackPressedCallback a3 = null; BackEventCompat a4 = null; BackEvent a5 = null; PredictiveBackHandler a6 = null; BackHandler a7 = null; OnBackPressedDispatcherOwner a8 = null; ViewTreeOnBackPressedDispatcherOwner a9 = null; LocalOnBackPressedDispatcherOwner a10 = null; ComponentActivity a11 = null; Activity a12 = null; enableOnBackInvokedCallback a13 = null; onBackInvoked a14 = null; onBackStarted a15 = null; onBackProgressed a16 = null; onBackCancelled a17 = null; onBackPressed a18 = null; handleOnBackPressed a19 = null; getOnBackInvokedDispatcher a20 = null; getOnBackPressedDispatcher a21 = null; registerOnBackInvokedCallback a22 = null; unregisterOnBackInvokedCallback a23 = null; hasEnabledCallbacks a24 = null; EDGE_LEFT a25 = null; EDGE_RIGHT a26 = null; PRIORITY_DEFAULT a27 = null; PRIORITY_OVERLAY a28 = null; KEYCODE_BACK a29 = null; getTouchX a30 = null; getTouchY a31 = null; getProgress a32 = null; getSwipeEdge a33 = null; touchX a34 = null; touchY a35 = null; swipeEdge a36 = null; back a37 = null; gesture a38 = null; swipe a39 = null; android a40 = null; androidx a41 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("popBackStack", "null", "popBackStackImmediate", "null", "getBackStackEntryCount", "null", "BackStackEntry", "null", "dispatchKeyEvent", "null", "null", "null", "null", "addCallback", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("popBackStack a0 = null; popBackStackImmediate a1 = null; getBackStackEntryCount a2 = null; BackStackEntry a3 = null; dispatchKeyEvent a4 = null; setEnabled a5 = null; isEnabled a6 = null; remove a7 = null; addCallback a8 = null; OnBackAnimationCallback a9 = null; BackAnimationController a10 = null; PredictiveBackAnimation a11 = null; SystemBackAnimation a12 = null; BackGesture a13 = null; GestureNavigation a14 = null; addOnBackPressedCallback a15 = null; setOnBackInvokedCallback a16 = null; registerOnBackPressedCallback a17 = null; onBackInvokedCallback a18 = null; predictiveBackProgress a19 = null; rememberPredictiveBackProgress a20 = null; fromBackEvent a21 = null; back a22 = null; gesture a23 = null; swipe a24 = null; progress a25 = null; cancel a26 = null; start a27 = null; android a28 = null; androidx a29 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("popBackStack a0 = null; popBackStackImmediate a1 = null; getBackStackEntryCount a2 = null; BackStackEntry a3 = null; dispatchKeyEvent a4 = null; setEnabled a5 = null; isEnabled a6 = null; remove a7 = null; addCallback a8 = null; OnBackAnimationCallback a9 = null; BackAnimationController a10 = null; PredictiveBackAnimation a11 = null; SystemBackAnimation a12 = null; BackGesture a13 = null; GestureNavigation a14 = null; addOnBackPressedCallback a15 = null; setOnBackInvokedCallback a16 = null; registerOnBackPressedCallback a17 = null; onBackInvokedCallback a18 = null; predictiveBackProgress a19 = null; rememberPredictiveBackProgress a20 = null; fromBackEvent a21 = null; back a22 = null; gesture a23 = null; swipe a24 = null; progress a25 = null; cancel a26 = null; start a27 = null; android a28 = null; androidx a29 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("OnBackInvokedCallback *a0 = nil; OnBackPressedDispatcher *a1 = nil; BackEventCompat *a2 = nil; enableOnBackInvokedCallback *a3 = nil; interactivePopGestureRecognizer *a4 = nil; back *a5 = nil; gesture *a6 = nil; swipe *a7 = nil; foundation *a8 = nil; uikit *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("OnBackInvokedCallback *a0 = nil; OnBackPressedDispatcher *a1 = nil; BackEventCompat *a2 = nil; enableOnBackInvokedCallback *a3 = nil; interactivePopGestureRecognizer *a4 = nil; back *a5 = nil; gesture *a6 = nil; swipe *a7 = nil; foundation *a8 = nil; uikit *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("OnBackInvokedCallback *a0 = nil; OnBackPressedDispatcher *a1 = nil; BackEventCompat *a2 = nil; enableOnBackInvokedCallback *a3 = nil; interactivePopGestureRecognizer *a4 = nil; back *a5 = nil; gesture *a6 = nil; swipe *a7 = nil; foundation *a8 = nil; uikit *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("OnBackInvokedCallback *a0 = nil; OnBackPressedDispatcher *a1 = nil; BackEventCompat *a2 = nil; enableOnBackInvokedCallback *a3 = nil; interactivePopGestureRecognizer *a4 = nil; back *a5 = nil; gesture *a6 = nil; swipe *a7 = nil; foundation *a8 = nil; uikit *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun backgesture398DartCsHtmlPythonConfirm() {
        // v0.1.398 backgesture audit: Dart PopScope stays plain, C# OnBackButtonPressed stays plain; HTML data-backgesture and backgesture dye as before, Python OnBackInvokedCallback stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: OnBackInvokedCallback = x; var a1: OnBackPressedDispatcher = x; var a2: BackEventCompat = x; var a3: enableOnBackInvokedCallback = x; var a4: PopScope = x; var a5: WillPopScope = x; var a6: onPopInvoked = x; var a7: onPopInvokedWithResult = x; var a8: canPop = x; var a9: back = x; var a10: gesture = x; var a11: swipe = x; var a12: flutter = x; var a13: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: OnBackInvokedCallback = x; var a1: OnBackPressedDispatcher = x; var a2: BackEventCompat = x; var a3: enableOnBackInvokedCallback = x; var a4: PopScope = x; var a5: WillPopScope = x; var a6: onPopInvoked = x; var a7: onPopInvokedWithResult = x; var a8: canPop = x; var a9: back = x; var a10: gesture = x; var a11: swipe = x; var a12: flutter = x; var a13: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: OnBackInvokedCallback = x; var a1: OnBackPressedDispatcher = x; var a2: BackEventCompat = x; var a3: enableOnBackInvokedCallback = x; var a4: PopScope = x; var a5: WillPopScope = x; var a6: onPopInvoked = x; var a7: onPopInvokedWithResult = x; var a8: canPop = x; var a9: back = x; var a10: gesture = x; var a11: swipe = x; var a12: flutter = x; var a13: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: OnBackInvokedCallback = x; var a1: OnBackPressedDispatcher = x; var a2: BackEventCompat = x; var a3: enableOnBackInvokedCallback = x; var a4: PopScope = x; var a5: WillPopScope = x; var a6: onPopInvoked = x; var a7: onPopInvokedWithResult = x; var a8: canPop = x; var a9: back = x; var a10: gesture = x; var a11: swipe = x; var a12: flutter = x; var a13: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("OnBackInvokedCallback a0 = null; OnBackPressedDispatcher a1 = null; BackEventCompat a2 = null; enableOnBackInvokedCallback a3 = null; OnBackButtonPressed a4 = null; back a5 = null; gesture a6 = null; swipe a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("OnBackInvokedCallback a0 = null; OnBackPressedDispatcher a1 = null; BackEventCompat a2 = null; enableOnBackInvokedCallback a3 = null; OnBackButtonPressed a4 = null; back a5 = null; gesture a6 = null; swipe a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("OnBackInvokedCallback a0 = null; OnBackPressedDispatcher a1 = null; BackEventCompat a2 = null; enableOnBackInvokedCallback a3 = null; OnBackButtonPressed a4 = null; back a5 = null; gesture a6 = null; swipe a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("OnBackInvokedCallback a0 = null; OnBackPressedDispatcher a1 = null; BackEventCompat a2 = null; enableOnBackInvokedCallback a3 = null; OnBackButtonPressed a4 = null; back a5 = null; gesture a6 = null; swipe a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-backgesture", "backgesture", "</div", "<script", "</script"),
            keywords("<div data-backgesture=\"app\" backgesture=\"x\"></div><script>const a = backgesture;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-backgesture=\"app\" backgesture=\"x\"></div><script>const a = backgesture;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-backgesture", "backgesture", "</div", "<script", "</script"),
            keywords("<div data-backgesture=\"app\" backgesture=\"x\"></div><script>const a = backgesture;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-backgesture=\"app\" backgesture=\"x\"></div><script>const a = backgesture;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = OnBackInvokedCallback\nb = enableOnBackInvokedCallback\nc = back\nd = gesture\ne = swipe\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = OnBackInvokedCallback\nb = enableOnBackInvokedCallback\nc = back\nd = gesture\ne = swipe\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = OnBackInvokedCallback\nb = enableOnBackInvokedCallback\nc = back\nd = gesture\ne = swipe\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = OnBackInvokedCallback\nb = enableOnBackInvokedCallback\nc = back\nd = gesture\ne = swipe\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: BackGestureScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: BackGestureScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 398\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 398\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 398\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 398\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = BackGestureScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = BackGestureScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 398; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 398; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 398\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 398\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 398\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 398\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 398; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 398; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 398; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 398; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: BackGestureScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: BackGestureScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 398\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 398\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 398\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 398\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = BackGestureScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = BackGestureScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 398; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 398; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 398\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 398\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 398\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 398\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 398; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 398; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 398; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 398; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("BackGestureScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("BackGestureScreen true", SyntaxLanguage.PLAIN)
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
            keywords("BackGestureScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("BackGestureScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
