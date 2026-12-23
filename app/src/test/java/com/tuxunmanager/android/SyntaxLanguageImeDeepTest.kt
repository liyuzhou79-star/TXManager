package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageImeDeepTest: imedeep audit tests
 * in v0.1.440 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageImeDeepTest {

    @Test
    fun imedeep440KotlinJavaScala() {
        // v0.1.440 imedeep audit: Kotlin onEvaluateInputViewShown and getSurroundingText, Java onEvaluateInputViewShown, Scala onEvaluateInputViewShown, InputMethodService dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "InputMethodService", "val", "InputConnection", "val", "EditorInfo", "val", "InputMethodManager", "val", "commitText", "val", "setComposingText", "val", "onEvaluateInputViewShown", "val", "onEvaluateFullscreenMode", "val", "onComputeInsets", "val", "onConfigureWindow", "val", "onWindowShown", "val", "onWindowHidden", "val", "onBindInput", "val", "onUnbindInput", "val", "onShowInputRequested", "val", "onExtractedTextClicked", "val", "onExtractedCursorMovement", "val", "onUpdateExtractedText", "val", "onUpdateExtractingVisibility", "val", "onViewClicked", "val", "onCreateExtractTextView", "val", "requestShowSelf", "val", "requestHideSelf", "val", "sendDownUpKeyEvents", "val", "sendKeyChar", "val", "updateFullscreenMode", "val", "isInputViewShown", "val", "isCandidatesViewShown", "val", "isExtractViewShown", "val", "isFullscreenMode", "val", "setExtractViewShown", "val", "getMaxHeight", "val", "showStatusIcon", "val", "hideStatusIcon", "val", "onCreateInlineSuggestionsRequest", "val", "onInlineSuggestionsResponse", "val", "getSurroundingText", "val", "setSelection", "val", "performSpellCheck", "val", "getInputMethodSubtypeList", "val", "switchInputMethod", "val", "isActive", "val", "isAcceptingText", "val", "isWatchingCursor", "val", "restartInput", "val", "showSoftInputFromInputMethod", "val", "hideSoftInputFromInputMethod", "val", "getInputMethodWindowVisibleHeight", "val", "dispatchKeyEventFromInputMethod", "val", "SentenceSuggestionsInfo", "val", "SuggestionsInfo", "val", "SpellCheckerInfo", "val", "SpellCheckerSessionListener", "val", "getSpellCheckerList", "val", "getCurrentSpellChecker", "val", "isSpellCheckerEnabled", "val", "setSpellCheckerEnabled", "val", "getLanguageTag", "val", "containsExtraValueKey", "val", "isAuxiliary", "val", "getSubtypeId", "val", "makeCompatible", "val", "getNameResId", "val", "getIconResId", "val", "getExtraValue", "val", "BACK_DISPOSITION_DEFAULT", "val", "BACK_DISPOSITION_WILL_NOT_DISMISS", "val", "BACK_DISPOSITION_WILL_DISMISS", "val", "SUBTYPE_MODE_KEYBOARD", "val", "SUBTYPE_MODE_VOICE", "val", "SUBTYPE_MODE_HANDWRITING", "val", "GET_TEXT_WITH_STYLES", "val", "GET_EXTRACTED_TEXT_MONITOR", "val", "INPUT_CONTENT_GRANT_READ_URI_PERMISSION", "val", "CURSOR_UPDATE_IMMEDIATE", "val", "CURSOR_UPDATE_MONITOR", "val", "TYPE_MASK_CLASS", "val", "TYPE_MASK_VARIATION", "val", "TYPE_MASK_FLAGS", "val", "IME_FLAG_NO_PERSONALIZED_LEARNING", "val", "keyboard", "val", "val", "val", "true"),
            keywords("val a0: InputMethodService = x; val a1: InputConnection = x; val a2: EditorInfo = x; val a3: InputMethodManager = x; val a4: commitText = x; val a5: setComposingText = x; val a6: onEvaluateInputViewShown = x; val a7: onEvaluateFullscreenMode = x; val a8: onComputeInsets = x; val a9: onConfigureWindow = x; val a10: onWindowShown = x; val a11: onWindowHidden = x; val a12: onBindInput = x; val a13: onUnbindInput = x; val a14: onShowInputRequested = x; val a15: onExtractedTextClicked = x; val a16: onExtractedCursorMovement = x; val a17: onUpdateExtractedText = x; val a18: onUpdateExtractingVisibility = x; val a19: onViewClicked = x; val a20: onCreateExtractTextView = x; val a21: requestShowSelf = x; val a22: requestHideSelf = x; val a23: sendDownUpKeyEvents = x; val a24: sendKeyChar = x; val a25: updateFullscreenMode = x; val a26: isInputViewShown = x; val a27: isCandidatesViewShown = x; val a28: isExtractViewShown = x; val a29: isFullscreenMode = x; val a30: setExtractViewShown = x; val a31: getMaxHeight = x; val a32: showStatusIcon = x; val a33: hideStatusIcon = x; val a34: onCreateInlineSuggestionsRequest = x; val a35: onInlineSuggestionsResponse = x; val a36: getSurroundingText = x; val a37: setSelection = x; val a38: performSpellCheck = x; val a39: getInputMethodSubtypeList = x; val a40: switchInputMethod = x; val a41: isActive = x; val a42: isAcceptingText = x; val a43: isWatchingCursor = x; val a44: restartInput = x; val a45: showSoftInputFromInputMethod = x; val a46: hideSoftInputFromInputMethod = x; val a47: getInputMethodWindowVisibleHeight = x; val a48: dispatchKeyEventFromInputMethod = x; val a49: SentenceSuggestionsInfo = x; val a50: SuggestionsInfo = x; val a51: SpellCheckerInfo = x; val a52: SpellCheckerSessionListener = x; val a53: getSpellCheckerList = x; val a54: getCurrentSpellChecker = x; val a55: isSpellCheckerEnabled = x; val a56: setSpellCheckerEnabled = x; val a57: getLanguageTag = x; val a58: containsExtraValueKey = x; val a59: isAuxiliary = x; val a60: getSubtypeId = x; val a61: makeCompatible = x; val a62: getNameResId = x; val a63: getIconResId = x; val a64: getExtraValue = x; val a65: BACK_DISPOSITION_DEFAULT = x; val a66: BACK_DISPOSITION_WILL_NOT_DISMISS = x; val a67: BACK_DISPOSITION_WILL_DISMISS = x; val a68: SUBTYPE_MODE_KEYBOARD = x; val a69: SUBTYPE_MODE_VOICE = x; val a70: SUBTYPE_MODE_HANDWRITING = x; val a71: GET_TEXT_WITH_STYLES = x; val a72: GET_EXTRACTED_TEXT_MONITOR = x; val a73: INPUT_CONTENT_GRANT_READ_URI_PERMISSION = x; val a74: CURSOR_UPDATE_IMMEDIATE = x; val a75: CURSOR_UPDATE_MONITOR = x; val a76: TYPE_MASK_CLASS = x; val a77: TYPE_MASK_VARIATION = x; val a78: TYPE_MASK_FLAGS = x; val a79: IME_FLAG_NO_PERSONALIZED_LEARNING = x; val a80: keyboard = x; val a81: android = x; val a82: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: InputMethodService = x; val a1: InputConnection = x; val a2: EditorInfo = x; val a3: InputMethodManager = x; val a4: commitText = x; val a5: setComposingText = x; val a6: onEvaluateInputViewShown = x; val a7: onEvaluateFullscreenMode = x; val a8: onComputeInsets = x; val a9: onConfigureWindow = x; val a10: onWindowShown = x; val a11: onWindowHidden = x; val a12: onBindInput = x; val a13: onUnbindInput = x; val a14: onShowInputRequested = x; val a15: onExtractedTextClicked = x; val a16: onExtractedCursorMovement = x; val a17: onUpdateExtractedText = x; val a18: onUpdateExtractingVisibility = x; val a19: onViewClicked = x; val a20: onCreateExtractTextView = x; val a21: requestShowSelf = x; val a22: requestHideSelf = x; val a23: sendDownUpKeyEvents = x; val a24: sendKeyChar = x; val a25: updateFullscreenMode = x; val a26: isInputViewShown = x; val a27: isCandidatesViewShown = x; val a28: isExtractViewShown = x; val a29: isFullscreenMode = x; val a30: setExtractViewShown = x; val a31: getMaxHeight = x; val a32: showStatusIcon = x; val a33: hideStatusIcon = x; val a34: onCreateInlineSuggestionsRequest = x; val a35: onInlineSuggestionsResponse = x; val a36: getSurroundingText = x; val a37: setSelection = x; val a38: performSpellCheck = x; val a39: getInputMethodSubtypeList = x; val a40: switchInputMethod = x; val a41: isActive = x; val a42: isAcceptingText = x; val a43: isWatchingCursor = x; val a44: restartInput = x; val a45: showSoftInputFromInputMethod = x; val a46: hideSoftInputFromInputMethod = x; val a47: getInputMethodWindowVisibleHeight = x; val a48: dispatchKeyEventFromInputMethod = x; val a49: SentenceSuggestionsInfo = x; val a50: SuggestionsInfo = x; val a51: SpellCheckerInfo = x; val a52: SpellCheckerSessionListener = x; val a53: getSpellCheckerList = x; val a54: getCurrentSpellChecker = x; val a55: isSpellCheckerEnabled = x; val a56: setSpellCheckerEnabled = x; val a57: getLanguageTag = x; val a58: containsExtraValueKey = x; val a59: isAuxiliary = x; val a60: getSubtypeId = x; val a61: makeCompatible = x; val a62: getNameResId = x; val a63: getIconResId = x; val a64: getExtraValue = x; val a65: BACK_DISPOSITION_DEFAULT = x; val a66: BACK_DISPOSITION_WILL_NOT_DISMISS = x; val a67: BACK_DISPOSITION_WILL_DISMISS = x; val a68: SUBTYPE_MODE_KEYBOARD = x; val a69: SUBTYPE_MODE_VOICE = x; val a70: SUBTYPE_MODE_HANDWRITING = x; val a71: GET_TEXT_WITH_STYLES = x; val a72: GET_EXTRACTED_TEXT_MONITOR = x; val a73: INPUT_CONTENT_GRANT_READ_URI_PERMISSION = x; val a74: CURSOR_UPDATE_IMMEDIATE = x; val a75: CURSOR_UPDATE_MONITOR = x; val a76: TYPE_MASK_CLASS = x; val a77: TYPE_MASK_VARIATION = x; val a78: TYPE_MASK_FLAGS = x; val a79: IME_FLAG_NO_PERSONALIZED_LEARNING = x; val a80: keyboard = x; val a81: android = x; val a82: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "keyboard", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "getWindow", "val", "onKeyDown", "val", "onKeyUp", "val", "getText", "val", "val", "true"),
            keywords("val a0: keyboard = x; val a1: android = x; val a2: androidx = x; val a3: getInputView = x; val a4: getCandidatesView = x; val a5: getExtractTextView = x; val a6: InputMethodServiceImpl = x; val a7: SessionImpl = x; val a8: getCurrentInputMethodInfo = x; val a9: onExtractedSelectionChanged = x; val a10: onUpdateExtractingSelection = x; val a11: Insets = x; val a12: inputType = x; val a13: imeOptions = x; val a14: hintText = x; val a15: getWindow = x; val a16: onKeyDown = x; val a17: onKeyUp = x; val a18: getText = x; val a19: setText = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: keyboard = x; val a1: android = x; val a2: androidx = x; val a3: getInputView = x; val a4: getCandidatesView = x; val a5: getExtractTextView = x; val a6: InputMethodServiceImpl = x; val a7: SessionImpl = x; val a8: getCurrentInputMethodInfo = x; val a9: onExtractedSelectionChanged = x; val a10: onUpdateExtractingSelection = x; val a11: Insets = x; val a12: inputType = x; val a13: imeOptions = x; val a14: hintText = x; val a15: getWindow = x; val a16: onKeyDown = x; val a17: onKeyUp = x; val a18: getText = x; val a19: setText = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("InputMethodService", "null", "InputConnection", "null", "EditorInfo", "null", "InputMethodManager", "null", "commitText", "null", "setComposingText", "null", "onEvaluateInputViewShown", "null", "onEvaluateFullscreenMode", "null", "onComputeInsets", "null", "onConfigureWindow", "null", "onWindowShown", "null", "onWindowHidden", "null", "onBindInput", "null", "onUnbindInput", "null", "onShowInputRequested", "null", "onExtractedTextClicked", "null", "onExtractedCursorMovement", "null", "onUpdateExtractedText", "null", "onUpdateExtractingVisibility", "null", "onViewClicked", "null", "onCreateExtractTextView", "null", "requestShowSelf", "null", "requestHideSelf", "null", "sendDownUpKeyEvents", "null", "sendKeyChar", "null", "updateFullscreenMode", "null", "isInputViewShown", "null", "isCandidatesViewShown", "null", "isExtractViewShown", "null", "isFullscreenMode", "null", "setExtractViewShown", "null", "getMaxHeight", "null", "showStatusIcon", "null", "hideStatusIcon", "null", "onCreateInlineSuggestionsRequest", "null", "onInlineSuggestionsResponse", "null", "getSurroundingText", "null", "setSelection", "null", "performSpellCheck", "null", "getInputMethodSubtypeList", "null", "switchInputMethod", "null", "isActive", "null", "isAcceptingText", "null", "isWatchingCursor", "null", "restartInput", "null", "showSoftInputFromInputMethod", "null", "hideSoftInputFromInputMethod", "null", "getInputMethodWindowVisibleHeight", "null", "dispatchKeyEventFromInputMethod", "null", "SentenceSuggestionsInfo", "null", "SuggestionsInfo", "null", "SpellCheckerInfo", "null", "SpellCheckerSessionListener", "null", "getSpellCheckerList", "null", "getCurrentSpellChecker", "null", "isSpellCheckerEnabled", "null", "setSpellCheckerEnabled", "null", "getLanguageTag", "null", "containsExtraValueKey", "null", "isAuxiliary", "null", "getSubtypeId", "null", "makeCompatible", "null", "getNameResId", "null", "getIconResId", "null", "getExtraValue", "null", "BACK_DISPOSITION_DEFAULT", "null", "BACK_DISPOSITION_WILL_NOT_DISMISS", "null", "BACK_DISPOSITION_WILL_DISMISS", "null", "SUBTYPE_MODE_KEYBOARD", "null", "SUBTYPE_MODE_VOICE", "null", "SUBTYPE_MODE_HANDWRITING", "null", "GET_TEXT_WITH_STYLES", "null", "GET_EXTRACTED_TEXT_MONITOR", "null", "INPUT_CONTENT_GRANT_READ_URI_PERMISSION", "null", "CURSOR_UPDATE_IMMEDIATE", "null", "CURSOR_UPDATE_MONITOR", "null", "TYPE_MASK_CLASS", "null", "TYPE_MASK_VARIATION", "null", "TYPE_MASK_FLAGS", "null", "IME_FLAG_NO_PERSONALIZED_LEARNING", "null", "keyboard", "null", "null", "null", "boolean", "true"),
            keywords("InputMethodService a0 = null; InputConnection a1 = null; EditorInfo a2 = null; InputMethodManager a3 = null; commitText a4 = null; setComposingText a5 = null; onEvaluateInputViewShown a6 = null; onEvaluateFullscreenMode a7 = null; onComputeInsets a8 = null; onConfigureWindow a9 = null; onWindowShown a10 = null; onWindowHidden a11 = null; onBindInput a12 = null; onUnbindInput a13 = null; onShowInputRequested a14 = null; onExtractedTextClicked a15 = null; onExtractedCursorMovement a16 = null; onUpdateExtractedText a17 = null; onUpdateExtractingVisibility a18 = null; onViewClicked a19 = null; onCreateExtractTextView a20 = null; requestShowSelf a21 = null; requestHideSelf a22 = null; sendDownUpKeyEvents a23 = null; sendKeyChar a24 = null; updateFullscreenMode a25 = null; isInputViewShown a26 = null; isCandidatesViewShown a27 = null; isExtractViewShown a28 = null; isFullscreenMode a29 = null; setExtractViewShown a30 = null; getMaxHeight a31 = null; showStatusIcon a32 = null; hideStatusIcon a33 = null; onCreateInlineSuggestionsRequest a34 = null; onInlineSuggestionsResponse a35 = null; getSurroundingText a36 = null; setSelection a37 = null; performSpellCheck a38 = null; getInputMethodSubtypeList a39 = null; switchInputMethod a40 = null; isActive a41 = null; isAcceptingText a42 = null; isWatchingCursor a43 = null; restartInput a44 = null; showSoftInputFromInputMethod a45 = null; hideSoftInputFromInputMethod a46 = null; getInputMethodWindowVisibleHeight a47 = null; dispatchKeyEventFromInputMethod a48 = null; SentenceSuggestionsInfo a49 = null; SuggestionsInfo a50 = null; SpellCheckerInfo a51 = null; SpellCheckerSessionListener a52 = null; getSpellCheckerList a53 = null; getCurrentSpellChecker a54 = null; isSpellCheckerEnabled a55 = null; setSpellCheckerEnabled a56 = null; getLanguageTag a57 = null; containsExtraValueKey a58 = null; isAuxiliary a59 = null; getSubtypeId a60 = null; makeCompatible a61 = null; getNameResId a62 = null; getIconResId a63 = null; getExtraValue a64 = null; BACK_DISPOSITION_DEFAULT a65 = null; BACK_DISPOSITION_WILL_NOT_DISMISS a66 = null; BACK_DISPOSITION_WILL_DISMISS a67 = null; SUBTYPE_MODE_KEYBOARD a68 = null; SUBTYPE_MODE_VOICE a69 = null; SUBTYPE_MODE_HANDWRITING a70 = null; GET_TEXT_WITH_STYLES a71 = null; GET_EXTRACTED_TEXT_MONITOR a72 = null; INPUT_CONTENT_GRANT_READ_URI_PERMISSION a73 = null; CURSOR_UPDATE_IMMEDIATE a74 = null; CURSOR_UPDATE_MONITOR a75 = null; TYPE_MASK_CLASS a76 = null; TYPE_MASK_VARIATION a77 = null; TYPE_MASK_FLAGS a78 = null; IME_FLAG_NO_PERSONALIZED_LEARNING a79 = null; keyboard a80 = null; android a81 = null; androidx a82 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("InputMethodService a0 = null; InputConnection a1 = null; EditorInfo a2 = null; InputMethodManager a3 = null; commitText a4 = null; setComposingText a5 = null; onEvaluateInputViewShown a6 = null; onEvaluateFullscreenMode a7 = null; onComputeInsets a8 = null; onConfigureWindow a9 = null; onWindowShown a10 = null; onWindowHidden a11 = null; onBindInput a12 = null; onUnbindInput a13 = null; onShowInputRequested a14 = null; onExtractedTextClicked a15 = null; onExtractedCursorMovement a16 = null; onUpdateExtractedText a17 = null; onUpdateExtractingVisibility a18 = null; onViewClicked a19 = null; onCreateExtractTextView a20 = null; requestShowSelf a21 = null; requestHideSelf a22 = null; sendDownUpKeyEvents a23 = null; sendKeyChar a24 = null; updateFullscreenMode a25 = null; isInputViewShown a26 = null; isCandidatesViewShown a27 = null; isExtractViewShown a28 = null; isFullscreenMode a29 = null; setExtractViewShown a30 = null; getMaxHeight a31 = null; showStatusIcon a32 = null; hideStatusIcon a33 = null; onCreateInlineSuggestionsRequest a34 = null; onInlineSuggestionsResponse a35 = null; getSurroundingText a36 = null; setSelection a37 = null; performSpellCheck a38 = null; getInputMethodSubtypeList a39 = null; switchInputMethod a40 = null; isActive a41 = null; isAcceptingText a42 = null; isWatchingCursor a43 = null; restartInput a44 = null; showSoftInputFromInputMethod a45 = null; hideSoftInputFromInputMethod a46 = null; getInputMethodWindowVisibleHeight a47 = null; dispatchKeyEventFromInputMethod a48 = null; SentenceSuggestionsInfo a49 = null; SuggestionsInfo a50 = null; SpellCheckerInfo a51 = null; SpellCheckerSessionListener a52 = null; getSpellCheckerList a53 = null; getCurrentSpellChecker a54 = null; isSpellCheckerEnabled a55 = null; setSpellCheckerEnabled a56 = null; getLanguageTag a57 = null; containsExtraValueKey a58 = null; isAuxiliary a59 = null; getSubtypeId a60 = null; makeCompatible a61 = null; getNameResId a62 = null; getIconResId a63 = null; getExtraValue a64 = null; BACK_DISPOSITION_DEFAULT a65 = null; BACK_DISPOSITION_WILL_NOT_DISMISS a66 = null; BACK_DISPOSITION_WILL_DISMISS a67 = null; SUBTYPE_MODE_KEYBOARD a68 = null; SUBTYPE_MODE_VOICE a69 = null; SUBTYPE_MODE_HANDWRITING a70 = null; GET_TEXT_WITH_STYLES a71 = null; GET_EXTRACTED_TEXT_MONITOR a72 = null; INPUT_CONTENT_GRANT_READ_URI_PERMISSION a73 = null; CURSOR_UPDATE_IMMEDIATE a74 = null; CURSOR_UPDATE_MONITOR a75 = null; TYPE_MASK_CLASS a76 = null; TYPE_MASK_VARIATION a77 = null; TYPE_MASK_FLAGS a78 = null; IME_FLAG_NO_PERSONALIZED_LEARNING a79 = null; keyboard a80 = null; android a81 = null; androidx a82 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("keyboard", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "Insets", "null", "null", "null", "null", "getWindow", "null", "onKeyDown", "null", "onKeyUp", "null", "getText", "null", "null", "boolean", "true"),
            keywords("keyboard a0 = null; android a1 = null; androidx a2 = null; getInputView a3 = null; getCandidatesView a4 = null; getExtractTextView a5 = null; InputMethodServiceImpl a6 = null; SessionImpl a7 = null; getCurrentInputMethodInfo a8 = null; onExtractedSelectionChanged a9 = null; onUpdateExtractingSelection a10 = null; Insets a11 = null; inputType a12 = null; imeOptions a13 = null; hintText a14 = null; getWindow a15 = null; onKeyDown a16 = null; onKeyUp a17 = null; getText a18 = null; setText a19 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("keyboard a0 = null; android a1 = null; androidx a2 = null; getInputView a3 = null; getCandidatesView a4 = null; getExtractTextView a5 = null; InputMethodServiceImpl a6 = null; SessionImpl a7 = null; getCurrentInputMethodInfo a8 = null; onExtractedSelectionChanged a9 = null; onUpdateExtractingSelection a10 = null; Insets a11 = null; inputType a12 = null; imeOptions a13 = null; hintText a14 = null; getWindow a15 = null; onKeyDown a16 = null; onKeyUp a17 = null; getText a18 = null; setText a19 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "InputMethodService", "null", "val", "InputConnection", "null", "val", "EditorInfo", "null", "val", "InputMethodManager", "null", "val", "commitText", "null", "val", "setComposingText", "null", "val", "onEvaluateInputViewShown", "null", "val", "onEvaluateFullscreenMode", "null", "val", "onComputeInsets", "null", "val", "onConfigureWindow", "null", "val", "onWindowShown", "null", "val", "onWindowHidden", "null", "val", "onBindInput", "null", "val", "onUnbindInput", "null", "val", "onShowInputRequested", "null", "val", "onExtractedTextClicked", "null", "val", "onExtractedCursorMovement", "null", "val", "onUpdateExtractedText", "null", "val", "onUpdateExtractingVisibility", "null", "val", "onViewClicked", "null", "val", "onCreateExtractTextView", "null", "val", "requestShowSelf", "null", "val", "requestHideSelf", "null", "val", "sendDownUpKeyEvents", "null", "val", "sendKeyChar", "null", "val", "updateFullscreenMode", "null", "val", "isInputViewShown", "null", "val", "isCandidatesViewShown", "null", "val", "isExtractViewShown", "null", "val", "isFullscreenMode", "null", "val", "setExtractViewShown", "null", "val", "getMaxHeight", "null", "val", "showStatusIcon", "null", "val", "hideStatusIcon", "null", "val", "onCreateInlineSuggestionsRequest", "null", "val", "onInlineSuggestionsResponse", "null", "val", "getSurroundingText", "null", "val", "setSelection", "null", "val", "performSpellCheck", "null", "val", "getInputMethodSubtypeList", "null", "val", "switchInputMethod", "null", "val", "isActive", "null", "val", "isAcceptingText", "null", "val", "isWatchingCursor", "null", "val", "restartInput", "null", "val", "showSoftInputFromInputMethod", "null", "val", "hideSoftInputFromInputMethod", "null", "val", "getInputMethodWindowVisibleHeight", "null", "val", "dispatchKeyEventFromInputMethod", "null", "val", "SentenceSuggestionsInfo", "null", "val", "SuggestionsInfo", "null", "val", "SpellCheckerInfo", "null", "val", "SpellCheckerSessionListener", "null", "val", "getSpellCheckerList", "null", "val", "getCurrentSpellChecker", "null", "val", "isSpellCheckerEnabled", "null", "val", "setSpellCheckerEnabled", "null", "val", "getLanguageTag", "null", "val", "containsExtraValueKey", "null", "val", "isAuxiliary", "null", "val", "getSubtypeId", "null", "val", "makeCompatible", "null", "val", "getNameResId", "null", "val", "getIconResId", "null", "val", "getExtraValue", "null", "val", "BACK_DISPOSITION_DEFAULT", "null", "val", "BACK_DISPOSITION_WILL_NOT_DISMISS", "null", "val", "BACK_DISPOSITION_WILL_DISMISS", "null", "val", "SUBTYPE_MODE_KEYBOARD", "null", "val", "SUBTYPE_MODE_VOICE", "null", "val", "SUBTYPE_MODE_HANDWRITING", "null", "val", "GET_TEXT_WITH_STYLES", "null", "val", "GET_EXTRACTED_TEXT_MONITOR", "null", "val", "INPUT_CONTENT_GRANT_READ_URI_PERMISSION", "null", "val", "CURSOR_UPDATE_IMMEDIATE", "null", "val", "CURSOR_UPDATE_MONITOR", "null", "val", "TYPE_MASK_CLASS", "null", "val", "TYPE_MASK_VARIATION", "null", "val", "TYPE_MASK_FLAGS", "null", "val", "IME_FLAG_NO_PERSONALIZED_LEARNING", "null", "val", "keyboard", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: InputMethodService = null; val a1: InputConnection = null; val a2: EditorInfo = null; val a3: InputMethodManager = null; val a4: commitText = null; val a5: setComposingText = null; val a6: onEvaluateInputViewShown = null; val a7: onEvaluateFullscreenMode = null; val a8: onComputeInsets = null; val a9: onConfigureWindow = null; val a10: onWindowShown = null; val a11: onWindowHidden = null; val a12: onBindInput = null; val a13: onUnbindInput = null; val a14: onShowInputRequested = null; val a15: onExtractedTextClicked = null; val a16: onExtractedCursorMovement = null; val a17: onUpdateExtractedText = null; val a18: onUpdateExtractingVisibility = null; val a19: onViewClicked = null; val a20: onCreateExtractTextView = null; val a21: requestShowSelf = null; val a22: requestHideSelf = null; val a23: sendDownUpKeyEvents = null; val a24: sendKeyChar = null; val a25: updateFullscreenMode = null; val a26: isInputViewShown = null; val a27: isCandidatesViewShown = null; val a28: isExtractViewShown = null; val a29: isFullscreenMode = null; val a30: setExtractViewShown = null; val a31: getMaxHeight = null; val a32: showStatusIcon = null; val a33: hideStatusIcon = null; val a34: onCreateInlineSuggestionsRequest = null; val a35: onInlineSuggestionsResponse = null; val a36: getSurroundingText = null; val a37: setSelection = null; val a38: performSpellCheck = null; val a39: getInputMethodSubtypeList = null; val a40: switchInputMethod = null; val a41: isActive = null; val a42: isAcceptingText = null; val a43: isWatchingCursor = null; val a44: restartInput = null; val a45: showSoftInputFromInputMethod = null; val a46: hideSoftInputFromInputMethod = null; val a47: getInputMethodWindowVisibleHeight = null; val a48: dispatchKeyEventFromInputMethod = null; val a49: SentenceSuggestionsInfo = null; val a50: SuggestionsInfo = null; val a51: SpellCheckerInfo = null; val a52: SpellCheckerSessionListener = null; val a53: getSpellCheckerList = null; val a54: getCurrentSpellChecker = null; val a55: isSpellCheckerEnabled = null; val a56: setSpellCheckerEnabled = null; val a57: getLanguageTag = null; val a58: containsExtraValueKey = null; val a59: isAuxiliary = null; val a60: getSubtypeId = null; val a61: makeCompatible = null; val a62: getNameResId = null; val a63: getIconResId = null; val a64: getExtraValue = null; val a65: BACK_DISPOSITION_DEFAULT = null; val a66: BACK_DISPOSITION_WILL_NOT_DISMISS = null; val a67: BACK_DISPOSITION_WILL_DISMISS = null; val a68: SUBTYPE_MODE_KEYBOARD = null; val a69: SUBTYPE_MODE_VOICE = null; val a70: SUBTYPE_MODE_HANDWRITING = null; val a71: GET_TEXT_WITH_STYLES = null; val a72: GET_EXTRACTED_TEXT_MONITOR = null; val a73: INPUT_CONTENT_GRANT_READ_URI_PERMISSION = null; val a74: CURSOR_UPDATE_IMMEDIATE = null; val a75: CURSOR_UPDATE_MONITOR = null; val a76: TYPE_MASK_CLASS = null; val a77: TYPE_MASK_VARIATION = null; val a78: TYPE_MASK_FLAGS = null; val a79: IME_FLAG_NO_PERSONALIZED_LEARNING = null; val a80: keyboard = null; val a81: android = null; val a82: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: InputMethodService = null; val a1: InputConnection = null; val a2: EditorInfo = null; val a3: InputMethodManager = null; val a4: commitText = null; val a5: setComposingText = null; val a6: onEvaluateInputViewShown = null; val a7: onEvaluateFullscreenMode = null; val a8: onComputeInsets = null; val a9: onConfigureWindow = null; val a10: onWindowShown = null; val a11: onWindowHidden = null; val a12: onBindInput = null; val a13: onUnbindInput = null; val a14: onShowInputRequested = null; val a15: onExtractedTextClicked = null; val a16: onExtractedCursorMovement = null; val a17: onUpdateExtractedText = null; val a18: onUpdateExtractingVisibility = null; val a19: onViewClicked = null; val a20: onCreateExtractTextView = null; val a21: requestShowSelf = null; val a22: requestHideSelf = null; val a23: sendDownUpKeyEvents = null; val a24: sendKeyChar = null; val a25: updateFullscreenMode = null; val a26: isInputViewShown = null; val a27: isCandidatesViewShown = null; val a28: isExtractViewShown = null; val a29: isFullscreenMode = null; val a30: setExtractViewShown = null; val a31: getMaxHeight = null; val a32: showStatusIcon = null; val a33: hideStatusIcon = null; val a34: onCreateInlineSuggestionsRequest = null; val a35: onInlineSuggestionsResponse = null; val a36: getSurroundingText = null; val a37: setSelection = null; val a38: performSpellCheck = null; val a39: getInputMethodSubtypeList = null; val a40: switchInputMethod = null; val a41: isActive = null; val a42: isAcceptingText = null; val a43: isWatchingCursor = null; val a44: restartInput = null; val a45: showSoftInputFromInputMethod = null; val a46: hideSoftInputFromInputMethod = null; val a47: getInputMethodWindowVisibleHeight = null; val a48: dispatchKeyEventFromInputMethod = null; val a49: SentenceSuggestionsInfo = null; val a50: SuggestionsInfo = null; val a51: SpellCheckerInfo = null; val a52: SpellCheckerSessionListener = null; val a53: getSpellCheckerList = null; val a54: getCurrentSpellChecker = null; val a55: isSpellCheckerEnabled = null; val a56: setSpellCheckerEnabled = null; val a57: getLanguageTag = null; val a58: containsExtraValueKey = null; val a59: isAuxiliary = null; val a60: getSubtypeId = null; val a61: makeCompatible = null; val a62: getNameResId = null; val a63: getIconResId = null; val a64: getExtraValue = null; val a65: BACK_DISPOSITION_DEFAULT = null; val a66: BACK_DISPOSITION_WILL_NOT_DISMISS = null; val a67: BACK_DISPOSITION_WILL_DISMISS = null; val a68: SUBTYPE_MODE_KEYBOARD = null; val a69: SUBTYPE_MODE_VOICE = null; val a70: SUBTYPE_MODE_HANDWRITING = null; val a71: GET_TEXT_WITH_STYLES = null; val a72: GET_EXTRACTED_TEXT_MONITOR = null; val a73: INPUT_CONTENT_GRANT_READ_URI_PERMISSION = null; val a74: CURSOR_UPDATE_IMMEDIATE = null; val a75: CURSOR_UPDATE_MONITOR = null; val a76: TYPE_MASK_CLASS = null; val a77: TYPE_MASK_VARIATION = null; val a78: TYPE_MASK_FLAGS = null; val a79: IME_FLAG_NO_PERSONALIZED_LEARNING = null; val a80: keyboard = null; val a81: android = null; val a82: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "keyboard", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "getWindow", "null", "val", "onKeyDown", "null", "val", "onKeyUp", "null", "val", "getText", "null", "val", "null", "val", "true"),
            keywords("val a0: keyboard = null; val a1: android = null; val a2: androidx = null; val a3: getInputView = null; val a4: getCandidatesView = null; val a5: getExtractTextView = null; val a6: InputMethodServiceImpl = null; val a7: SessionImpl = null; val a8: getCurrentInputMethodInfo = null; val a9: onExtractedSelectionChanged = null; val a10: onUpdateExtractingSelection = null; val a11: Insets = null; val a12: inputType = null; val a13: imeOptions = null; val a14: hintText = null; val a15: getWindow = null; val a16: onKeyDown = null; val a17: onKeyUp = null; val a18: getText = null; val a19: setText = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: keyboard = null; val a1: android = null; val a2: androidx = null; val a3: getInputView = null; val a4: getCandidatesView = null; val a5: getExtractTextView = null; val a6: InputMethodServiceImpl = null; val a7: SessionImpl = null; val a8: getCurrentInputMethodInfo = null; val a9: onExtractedSelectionChanged = null; val a10: onUpdateExtractingSelection = null; val a11: Insets = null; val a12: inputType = null; val a13: imeOptions = null; val a14: hintText = null; val a15: getWindow = null; val a16: onKeyDown = null; val a17: onKeyUp = null; val a18: getText = null; val a19: setText = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun imedeep440JsSwiftGroovyObjc() {
        // v0.1.440 imedeep audit: JS onEvaluateInputViewShown stays plain and VirtualKeyboard and window dye as before, Swift UIInputViewController dyes as before, Groovy onEvaluateInputViewShown dyes, ObjC UIInputViewController dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "VirtualKeyboard", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = onEvaluateInputViewShown; const a1 = VirtualKeyboard; const a2 = window; const a3 = navigator; const a4 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = onEvaluateInputViewShown; const a1 = VirtualKeyboard; const a2 = window; const a3 = navigator; const a4 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "VirtualKeyboard", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = onEvaluateInputViewShown; const a1 = VirtualKeyboard; const a2 = window; const a3 = navigator; const a4 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = onEvaluateInputViewShown; const a1 = VirtualKeyboard; const a2 = window; const a3 = navigator; const a4 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "VirtualKeyboard", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: onEvaluateInputViewShown = x; let a1: VirtualKeyboard = x; let a2: window = x; let a3: navigator = x; let a4: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: onEvaluateInputViewShown = x; let a1: VirtualKeyboard = x; let a2: window = x; let a3: navigator = x; let a4: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "VirtualKeyboard", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: onEvaluateInputViewShown = x; let a1: VirtualKeyboard = x; let a2: window = x; let a3: navigator = x; let a4: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: onEvaluateInputViewShown = x; let a1: VirtualKeyboard = x; let a2: window = x; let a3: navigator = x; let a4: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "UIInputViewController", "var", "UITextInputMode", "var", "var", "var", "let", "true"),
            keywords("var a0: UIInputViewController = x; var a1: UITextInputMode = x; var a2: onEvaluateInputViewShown = x; var a3: foundation = x; var a4: keyboard = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UIInputViewController = x; var a1: UITextInputMode = x; var a2: onEvaluateInputViewShown = x; var a3: foundation = x; var a4: keyboard = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "UIInputViewController", "var", "UITextInputMode", "var", "var", "var", "let", "true"),
            keywords("var a0: UIInputViewController = x; var a1: UITextInputMode = x; var a2: onEvaluateInputViewShown = x; var a3: foundation = x; var a4: keyboard = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UIInputViewController = x; var a1: UITextInputMode = x; var a2: onEvaluateInputViewShown = x; var a3: foundation = x; var a4: keyboard = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("InputMethodService", "null", "InputConnection", "null", "EditorInfo", "null", "InputMethodManager", "null", "commitText", "null", "setComposingText", "null", "onEvaluateInputViewShown", "null", "onEvaluateFullscreenMode", "null", "onComputeInsets", "null", "onConfigureWindow", "null", "onWindowShown", "null", "onWindowHidden", "null", "onBindInput", "null", "onUnbindInput", "null", "onShowInputRequested", "null", "onExtractedTextClicked", "null", "onExtractedCursorMovement", "null", "onUpdateExtractedText", "null", "onUpdateExtractingVisibility", "null", "onViewClicked", "null", "onCreateExtractTextView", "null", "requestShowSelf", "null", "requestHideSelf", "null", "sendDownUpKeyEvents", "null", "sendKeyChar", "null", "updateFullscreenMode", "null", "isInputViewShown", "null", "isCandidatesViewShown", "null", "isExtractViewShown", "null", "isFullscreenMode", "null", "setExtractViewShown", "null", "getMaxHeight", "null", "showStatusIcon", "null", "hideStatusIcon", "null", "onCreateInlineSuggestionsRequest", "null", "onInlineSuggestionsResponse", "null", "getSurroundingText", "null", "setSelection", "null", "performSpellCheck", "null", "getInputMethodSubtypeList", "null", "switchInputMethod", "null", "isActive", "null", "isAcceptingText", "null", "isWatchingCursor", "null", "restartInput", "null", "showSoftInputFromInputMethod", "null", "hideSoftInputFromInputMethod", "null", "getInputMethodWindowVisibleHeight", "null", "dispatchKeyEventFromInputMethod", "null", "SentenceSuggestionsInfo", "null", "SuggestionsInfo", "null", "SpellCheckerInfo", "null", "SpellCheckerSessionListener", "null", "getSpellCheckerList", "null", "getCurrentSpellChecker", "null", "isSpellCheckerEnabled", "null", "setSpellCheckerEnabled", "null", "getLanguageTag", "null", "containsExtraValueKey", "null", "isAuxiliary", "null", "getSubtypeId", "null", "makeCompatible", "null", "getNameResId", "null", "getIconResId", "null", "getExtraValue", "null", "BACK_DISPOSITION_DEFAULT", "null", "BACK_DISPOSITION_WILL_NOT_DISMISS", "null", "BACK_DISPOSITION_WILL_DISMISS", "null", "SUBTYPE_MODE_KEYBOARD", "null", "SUBTYPE_MODE_VOICE", "null", "SUBTYPE_MODE_HANDWRITING", "null", "GET_TEXT_WITH_STYLES", "null", "GET_EXTRACTED_TEXT_MONITOR", "null", "INPUT_CONTENT_GRANT_READ_URI_PERMISSION", "null", "CURSOR_UPDATE_IMMEDIATE", "null", "CURSOR_UPDATE_MONITOR", "null", "TYPE_MASK_CLASS", "null", "TYPE_MASK_VARIATION", "null", "TYPE_MASK_FLAGS", "null", "IME_FLAG_NO_PERSONALIZED_LEARNING", "null", "keyboard", "null", "null", "null", "def", "true"),
            keywords("InputMethodService a0 = null; InputConnection a1 = null; EditorInfo a2 = null; InputMethodManager a3 = null; commitText a4 = null; setComposingText a5 = null; onEvaluateInputViewShown a6 = null; onEvaluateFullscreenMode a7 = null; onComputeInsets a8 = null; onConfigureWindow a9 = null; onWindowShown a10 = null; onWindowHidden a11 = null; onBindInput a12 = null; onUnbindInput a13 = null; onShowInputRequested a14 = null; onExtractedTextClicked a15 = null; onExtractedCursorMovement a16 = null; onUpdateExtractedText a17 = null; onUpdateExtractingVisibility a18 = null; onViewClicked a19 = null; onCreateExtractTextView a20 = null; requestShowSelf a21 = null; requestHideSelf a22 = null; sendDownUpKeyEvents a23 = null; sendKeyChar a24 = null; updateFullscreenMode a25 = null; isInputViewShown a26 = null; isCandidatesViewShown a27 = null; isExtractViewShown a28 = null; isFullscreenMode a29 = null; setExtractViewShown a30 = null; getMaxHeight a31 = null; showStatusIcon a32 = null; hideStatusIcon a33 = null; onCreateInlineSuggestionsRequest a34 = null; onInlineSuggestionsResponse a35 = null; getSurroundingText a36 = null; setSelection a37 = null; performSpellCheck a38 = null; getInputMethodSubtypeList a39 = null; switchInputMethod a40 = null; isActive a41 = null; isAcceptingText a42 = null; isWatchingCursor a43 = null; restartInput a44 = null; showSoftInputFromInputMethod a45 = null; hideSoftInputFromInputMethod a46 = null; getInputMethodWindowVisibleHeight a47 = null; dispatchKeyEventFromInputMethod a48 = null; SentenceSuggestionsInfo a49 = null; SuggestionsInfo a50 = null; SpellCheckerInfo a51 = null; SpellCheckerSessionListener a52 = null; getSpellCheckerList a53 = null; getCurrentSpellChecker a54 = null; isSpellCheckerEnabled a55 = null; setSpellCheckerEnabled a56 = null; getLanguageTag a57 = null; containsExtraValueKey a58 = null; isAuxiliary a59 = null; getSubtypeId a60 = null; makeCompatible a61 = null; getNameResId a62 = null; getIconResId a63 = null; getExtraValue a64 = null; BACK_DISPOSITION_DEFAULT a65 = null; BACK_DISPOSITION_WILL_NOT_DISMISS a66 = null; BACK_DISPOSITION_WILL_DISMISS a67 = null; SUBTYPE_MODE_KEYBOARD a68 = null; SUBTYPE_MODE_VOICE a69 = null; SUBTYPE_MODE_HANDWRITING a70 = null; GET_TEXT_WITH_STYLES a71 = null; GET_EXTRACTED_TEXT_MONITOR a72 = null; INPUT_CONTENT_GRANT_READ_URI_PERMISSION a73 = null; CURSOR_UPDATE_IMMEDIATE a74 = null; CURSOR_UPDATE_MONITOR a75 = null; TYPE_MASK_CLASS a76 = null; TYPE_MASK_VARIATION a77 = null; TYPE_MASK_FLAGS a78 = null; IME_FLAG_NO_PERSONALIZED_LEARNING a79 = null; keyboard a80 = null; android a81 = null; androidx a82 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("InputMethodService a0 = null; InputConnection a1 = null; EditorInfo a2 = null; InputMethodManager a3 = null; commitText a4 = null; setComposingText a5 = null; onEvaluateInputViewShown a6 = null; onEvaluateFullscreenMode a7 = null; onComputeInsets a8 = null; onConfigureWindow a9 = null; onWindowShown a10 = null; onWindowHidden a11 = null; onBindInput a12 = null; onUnbindInput a13 = null; onShowInputRequested a14 = null; onExtractedTextClicked a15 = null; onExtractedCursorMovement a16 = null; onUpdateExtractedText a17 = null; onUpdateExtractingVisibility a18 = null; onViewClicked a19 = null; onCreateExtractTextView a20 = null; requestShowSelf a21 = null; requestHideSelf a22 = null; sendDownUpKeyEvents a23 = null; sendKeyChar a24 = null; updateFullscreenMode a25 = null; isInputViewShown a26 = null; isCandidatesViewShown a27 = null; isExtractViewShown a28 = null; isFullscreenMode a29 = null; setExtractViewShown a30 = null; getMaxHeight a31 = null; showStatusIcon a32 = null; hideStatusIcon a33 = null; onCreateInlineSuggestionsRequest a34 = null; onInlineSuggestionsResponse a35 = null; getSurroundingText a36 = null; setSelection a37 = null; performSpellCheck a38 = null; getInputMethodSubtypeList a39 = null; switchInputMethod a40 = null; isActive a41 = null; isAcceptingText a42 = null; isWatchingCursor a43 = null; restartInput a44 = null; showSoftInputFromInputMethod a45 = null; hideSoftInputFromInputMethod a46 = null; getInputMethodWindowVisibleHeight a47 = null; dispatchKeyEventFromInputMethod a48 = null; SentenceSuggestionsInfo a49 = null; SuggestionsInfo a50 = null; SpellCheckerInfo a51 = null; SpellCheckerSessionListener a52 = null; getSpellCheckerList a53 = null; getCurrentSpellChecker a54 = null; isSpellCheckerEnabled a55 = null; setSpellCheckerEnabled a56 = null; getLanguageTag a57 = null; containsExtraValueKey a58 = null; isAuxiliary a59 = null; getSubtypeId a60 = null; makeCompatible a61 = null; getNameResId a62 = null; getIconResId a63 = null; getExtraValue a64 = null; BACK_DISPOSITION_DEFAULT a65 = null; BACK_DISPOSITION_WILL_NOT_DISMISS a66 = null; BACK_DISPOSITION_WILL_DISMISS a67 = null; SUBTYPE_MODE_KEYBOARD a68 = null; SUBTYPE_MODE_VOICE a69 = null; SUBTYPE_MODE_HANDWRITING a70 = null; GET_TEXT_WITH_STYLES a71 = null; GET_EXTRACTED_TEXT_MONITOR a72 = null; INPUT_CONTENT_GRANT_READ_URI_PERMISSION a73 = null; CURSOR_UPDATE_IMMEDIATE a74 = null; CURSOR_UPDATE_MONITOR a75 = null; TYPE_MASK_CLASS a76 = null; TYPE_MASK_VARIATION a77 = null; TYPE_MASK_FLAGS a78 = null; IME_FLAG_NO_PERSONALIZED_LEARNING a79 = null; keyboard a80 = null; android a81 = null; androidx a82 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("keyboard", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "Insets", "null", "null", "null", "null", "getWindow", "null", "onKeyDown", "null", "onKeyUp", "null", "getText", "null", "null", "def", "true"),
            keywords("keyboard a0 = null; android a1 = null; androidx a2 = null; getInputView a3 = null; getCandidatesView a4 = null; getExtractTextView a5 = null; InputMethodServiceImpl a6 = null; SessionImpl a7 = null; getCurrentInputMethodInfo a8 = null; onExtractedSelectionChanged a9 = null; onUpdateExtractingSelection a10 = null; Insets a11 = null; inputType a12 = null; imeOptions a13 = null; hintText a14 = null; getWindow a15 = null; onKeyDown a16 = null; onKeyUp a17 = null; getText a18 = null; setText a19 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("keyboard a0 = null; android a1 = null; androidx a2 = null; getInputView a3 = null; getCandidatesView a4 = null; getExtractTextView a5 = null; InputMethodServiceImpl a6 = null; SessionImpl a7 = null; getCurrentInputMethodInfo a8 = null; onExtractedSelectionChanged a9 = null; onUpdateExtractingSelection a10 = null; Insets a11 = null; inputType a12 = null; imeOptions a13 = null; hintText a14 = null; getWindow a15 = null; onKeyDown a16 = null; onKeyUp a17 = null; getText a18 = null; setText a19 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("UIInputViewController", "nil", "UITextInputMode", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UIInputViewController *a0 = nil; UITextInputMode *a1 = nil; onEvaluateInputViewShown *a2 = nil; foundation *a3 = nil; keyboard *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UIInputViewController *a0 = nil; UITextInputMode *a1 = nil; onEvaluateInputViewShown *a2 = nil; foundation *a3 = nil; keyboard *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("UIInputViewController", "nil", "UITextInputMode", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UIInputViewController *a0 = nil; UITextInputMode *a1 = nil; onEvaluateInputViewShown *a2 = nil; foundation *a3 = nil; keyboard *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UIInputViewController *a0 = nil; UITextInputMode *a1 = nil; onEvaluateInputViewShown *a2 = nil; foundation *a3 = nil; keyboard *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun imedeep440DartCsHtmlPythonConfirm() {
        // v0.1.440 imedeep audit: Dart TextInputType dyes as before and onEvaluateInputViewShown stays plain, C# InputMethod dyes as before; HTML data-ime dyes as before, Python onEvaluateInputViewShown stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "TextInputType", "var", "TextEditingController", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: TextInputType = x; var a1: TextEditingController = x; var a2: onEvaluateInputViewShown = x; var a3: flutter = x; var a4: dart = x; var a5: keyboard = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: TextInputType = x; var a1: TextEditingController = x; var a2: onEvaluateInputViewShown = x; var a3: flutter = x; var a4: dart = x; var a5: keyboard = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "TextInputType", "var", "TextEditingController", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: TextInputType = x; var a1: TextEditingController = x; var a2: onEvaluateInputViewShown = x; var a3: flutter = x; var a4: dart = x; var a5: keyboard = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: TextInputType = x; var a1: TextEditingController = x; var a2: onEvaluateInputViewShown = x; var a3: flutter = x; var a4: dart = x; var a5: keyboard = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("InputMethod", "null", "InputScope", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("InputMethod a0 = null; InputScope a1 = null; onEvaluateInputViewShown a2 = null; windows a3 = null; system a4 = null; keyboard a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("InputMethod a0 = null; InputScope a1 = null; onEvaluateInputViewShown a2 = null; windows a3 = null; system a4 = null; keyboard a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("InputMethod", "null", "InputScope", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("InputMethod a0 = null; InputScope a1 = null; onEvaluateInputViewShown a2 = null; windows a3 = null; system a4 = null; keyboard a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("InputMethod a0 = null; InputScope a1 = null; onEvaluateInputViewShown a2 = null; windows a3 = null; system a4 = null; keyboard a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-ime", "ime", "</div", "<script", "</script"),
            keywords("<div data-ime=\"secret\" ime=\"x\"></div><script>const a = ime;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-ime=\"secret\" ime=\"x\"></div><script>const a = ime;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-ime", "ime", "</div", "<script", "</script"),
            keywords("<div data-ime=\"secret\" ime=\"x\"></div><script>const a = ime;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-ime=\"secret\" ime=\"x\"></div><script>const a = ime;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = onEvaluateInputViewShown\nb = keyboard\nc = keyboard\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = onEvaluateInputViewShown\nb = keyboard\nc = keyboard\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = onEvaluateInputViewShown\nb = keyboard\nc = keyboard\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = onEvaluateInputViewShown\nb = keyboard\nc = keyboard\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: ImeDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: ImeDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 440\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 440\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 440\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 440\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = ImeDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ImeDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 440; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 440; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 440\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 440\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 440\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 440\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 440; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 440; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 440; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 440; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: ImeDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: ImeDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 440\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 440\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 440\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 440\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = ImeDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ImeDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 440; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 440; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 440\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 440\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 440\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 440\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 440; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 440; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 440; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 440; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("ImeDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("ImeDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("ImeDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("ImeDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
