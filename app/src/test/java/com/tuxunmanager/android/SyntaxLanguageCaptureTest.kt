package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageCaptureTest: content-capture and
 * translation audit tests in v0.1.380 (SyntaxLanguageTest
 * hit the JVM class-size limit in CI in v0.1.319, so new
 * audit tests live in their own class). */
class SyntaxLanguageCaptureTest {

    @Test
    fun capture380KotlinJavaScala() {
        // v0.1.380 capture audit: Kotlin ContentCaptureManager and TranslationManager, Java ContentCaptureSession and Translator, Scala ContentCaptureManager, ViewNode dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "ContentCaptureManager", "val", "ContentCaptureSession", "val", "ContentCaptureContext", "val", "ContentCaptureCondition", "val", "ContentCaptureService", "val", "ContentCaptureEvent", "val", "ViewNode", "val", "DataRemovalRequest", "val", "DataShareRequest", "val", "DataShareRequestAdapter", "val", "TranslationManager", "val", "Translator", "val", "TranslationContext", "val", "TranslationRequest", "val", "TranslationResponse", "val", "TranslationSpec", "val", "TranslationCapability", "val", "TranslationResponseValue", "val", "UiTranslationStateCallback", "val", "ViewTranslationCallback", "val", "ViewTranslationRequest", "val", "ViewTranslationResponse", "val", "getMainContentCaptureSession", "val", "createContentCaptureSession", "val", "isContentCaptureEnabled", "val", "setContentCaptureEnabled", "val", "getContentCaptureConditions", "val", "setContentCaptureConditions", "val", "getContentCaptureContext", "val", "setContentCaptureContext", "val", "notifyViewAppeared", "val", "notifyViewDisappeared", "val", "notifyViewTextChanged", "val", "val", "val", "val", "val", "notifyContentCaptureEvent", "val", "onCreateContentCaptureSession", "val", "onDestroyContentCaptureSession", "val", "onContentCaptureEvent", "val", "onDataRemovalRequest", "val", "onDataShareRequest", "val", "val", "forLocusId", "val", "getLocusId", "val", "getFlags", "val", "val", "val", "isForEverything", "val", "addLocusId", "val", "getBlob", "val", "getMimeType", "val", "setBlob", "val", "val", "val", "createOnDeviceTranslator", "val", "getOnDeviceTranslationCapabilities", "val", "addOnDeviceTranslationCapabilityChangedListener", "val", "removeOnDeviceTranslationCapabilityChangedListener", "val", "val", "onUiTranslationStateChanged", "val", "val", "val", "val", "val", "val", "getLocale", "val", "DATA_FORMAT_TEXT", "val", "val", "val", "val", "val", "val", "RESULT_SUCCESS", "val", "RESULT_ERROR_UNKNOWN", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "Builder", "val", "val", "val", "true"),
            keywords("val a0: ContentCaptureManager = x; val a1: ContentCaptureSession = x; val a2: ContentCaptureContext = x; val a3: ContentCaptureCondition = x; val a4: ContentCaptureService = x; val a5: ContentCaptureEvent = x; val a6: ViewNode = x; val a7: DataRemovalRequest = x; val a8: DataShareRequest = x; val a9: DataShareRequestAdapter = x; val a10: TranslationManager = x; val a11: Translator = x; val a12: TranslationContext = x; val a13: TranslationRequest = x; val a14: TranslationResponse = x; val a15: TranslationSpec = x; val a16: TranslationCapability = x; val a17: TranslationResponseValue = x; val a18: UiTranslationStateCallback = x; val a19: ViewTranslationCallback = x; val a20: ViewTranslationRequest = x; val a21: ViewTranslationResponse = x; val a22: getMainContentCaptureSession = x; val a23: createContentCaptureSession = x; val a24: isContentCaptureEnabled = x; val a25: setContentCaptureEnabled = x; val a26: getContentCaptureConditions = x; val a27: setContentCaptureConditions = x; val a28: getContentCaptureContext = x; val a29: setContentCaptureContext = x; val a30: notifyViewAppeared = x; val a31: notifyViewDisappeared = x; val a32: notifyViewTextChanged = x; val a33: notifyViewInsetsChanged = x; val a34: notifySessionPaused = x; val a35: notifySessionResumed = x; val a36: notifySessionFinished = x; val a37: notifyContentCaptureEvent = x; val a38: onCreateContentCaptureSession = x; val a39: onDestroyContentCaptureSession = x; val a40: onContentCaptureEvent = x; val a41: onDataRemovalRequest = x; val a42: onDataShareRequest = x; val a43: disableSelf = x; val a44: forLocusId = x; val a45: getLocusId = x; val a46: getFlags = x; val a47: FLAG_EXCLUDE_DESCENDANTS = x; val a48: FLAG_INCLUDE_DESCENDANTS = x; val a49: isForEverything = x; val a50: addLocusId = x; val a51: getBlob = x; val a52: getMimeType = x; val a53: setBlob = x; val a54: onRejected = x; val a55: onAccepted = x; val a56: createOnDeviceTranslator = x; val a57: getOnDeviceTranslationCapabilities = x; val a58: addOnDeviceTranslationCapabilityChangedListener = x; val a59: removeOnDeviceTranslationCapabilityChangedListener = x; val a60: onTranslationCapabilityChanged = x; val a61: onUiTranslationStateChanged = x; val a62: onViewTranslationRequest = x; val a63: onViewTranslationResponse = x; val a64: getTranslationSpec = x; val a65: getSourceSpec = x; val a66: getTargetSpec = x; val a67: getLocale = x; val a68: DATA_FORMAT_TEXT = x; val a69: DATA_FORMAT_RICH_TEXT = x; val a70: STATE_UI_TRANSLATION_STARTED = x; val a71: STATE_UI_TRANSLATION_PAUSED = x; val a72: STATE_UI_TRANSLATION_RESUMED = x; val a73: STATE_UI_TRANSLATION_FINISHED = x; val a74: RESULT_SUCCESS = x; val a75: RESULT_ERROR_UNKNOWN = x; val a76: capture = x; val a77: translate = x; val a78: translation = x; val a79: session = x; val a80: manager = x; val a81: context = x; val a82: ContentCapture = x; val a83: Translation = x; val a84: getId = x; val a85: destroy = x; val a86: Builder = x; val a87: android = x; val a88: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ContentCaptureManager = x; val a1: ContentCaptureSession = x; val a2: ContentCaptureContext = x; val a3: ContentCaptureCondition = x; val a4: ContentCaptureService = x; val a5: ContentCaptureEvent = x; val a6: ViewNode = x; val a7: DataRemovalRequest = x; val a8: DataShareRequest = x; val a9: DataShareRequestAdapter = x; val a10: TranslationManager = x; val a11: Translator = x; val a12: TranslationContext = x; val a13: TranslationRequest = x; val a14: TranslationResponse = x; val a15: TranslationSpec = x; val a16: TranslationCapability = x; val a17: TranslationResponseValue = x; val a18: UiTranslationStateCallback = x; val a19: ViewTranslationCallback = x; val a20: ViewTranslationRequest = x; val a21: ViewTranslationResponse = x; val a22: getMainContentCaptureSession = x; val a23: createContentCaptureSession = x; val a24: isContentCaptureEnabled = x; val a25: setContentCaptureEnabled = x; val a26: getContentCaptureConditions = x; val a27: setContentCaptureConditions = x; val a28: getContentCaptureContext = x; val a29: setContentCaptureContext = x; val a30: notifyViewAppeared = x; val a31: notifyViewDisappeared = x; val a32: notifyViewTextChanged = x; val a33: notifyViewInsetsChanged = x; val a34: notifySessionPaused = x; val a35: notifySessionResumed = x; val a36: notifySessionFinished = x; val a37: notifyContentCaptureEvent = x; val a38: onCreateContentCaptureSession = x; val a39: onDestroyContentCaptureSession = x; val a40: onContentCaptureEvent = x; val a41: onDataRemovalRequest = x; val a42: onDataShareRequest = x; val a43: disableSelf = x; val a44: forLocusId = x; val a45: getLocusId = x; val a46: getFlags = x; val a47: FLAG_EXCLUDE_DESCENDANTS = x; val a48: FLAG_INCLUDE_DESCENDANTS = x; val a49: isForEverything = x; val a50: addLocusId = x; val a51: getBlob = x; val a52: getMimeType = x; val a53: setBlob = x; val a54: onRejected = x; val a55: onAccepted = x; val a56: createOnDeviceTranslator = x; val a57: getOnDeviceTranslationCapabilities = x; val a58: addOnDeviceTranslationCapabilityChangedListener = x; val a59: removeOnDeviceTranslationCapabilityChangedListener = x; val a60: onTranslationCapabilityChanged = x; val a61: onUiTranslationStateChanged = x; val a62: onViewTranslationRequest = x; val a63: onViewTranslationResponse = x; val a64: getTranslationSpec = x; val a65: getSourceSpec = x; val a66: getTargetSpec = x; val a67: getLocale = x; val a68: DATA_FORMAT_TEXT = x; val a69: DATA_FORMAT_RICH_TEXT = x; val a70: STATE_UI_TRANSLATION_STARTED = x; val a71: STATE_UI_TRANSLATION_PAUSED = x; val a72: STATE_UI_TRANSLATION_RESUMED = x; val a73: STATE_UI_TRANSLATION_FINISHED = x; val a74: RESULT_SUCCESS = x; val a75: RESULT_ERROR_UNKNOWN = x; val a76: capture = x; val a77: translate = x; val a78: translation = x; val a79: session = x; val a80: manager = x; val a81: context = x; val a82: ContentCapture = x; val a83: Translation = x; val a84: getId = x; val a85: destroy = x; val a86: Builder = x; val a87: android = x; val a88: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "ContentCaptureManager", "val", "ContentCaptureSession", "val", "TranslationManager", "val", "Translator", "val", "val", "TranslatorOptions", "val", "TranslateLanguage", "val", "LanguageIdentification", "val", "LanguageIdentifier", "val", "IdentifiedLanguage", "val", "RemoteModelManager", "val", "TranslateRemoteModel", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "notifyViewTextChanged", "val", "notifyViewAppeared", "val", "createOnDeviceTranslator", "val", "val", "downloadModelIfNeeded", "val", "val", "val", "val", "val", "setSourceLanguage", "val", "setTargetLanguage", "val", "getSourceLanguage", "val", "getTargetLanguage", "val", "identifyLanguage", "val", "identifyPossibleLanguages", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: ContentCaptureManager = x; val a1: ContentCaptureSession = x; val a2: TranslationManager = x; val a3: Translator = x; val a4: TranslationSession = x; val a5: TranslatorOptions = x; val a6: TranslateLanguage = x; val a7: LanguageIdentification = x; val a8: LanguageIdentifier = x; val a9: IdentifiedLanguage = x; val a10: RemoteModelManager = x; val a11: TranslateRemoteModel = x; val a12: Translation = x; val a13: ContentCaptureServiceSession = x; val a14: IContentCaptureManager = x; val a15: ContentCaptureManagerService = x; val a16: TranslationManagerService = x; val a17: UiTranslationController = x; val a18: ViewTranslationController = x; val a19: getContentCaptureSessionId = x; val a20: getSessionId = x; val a21: notifyViewTextChanged = x; val a22: notifyViewAppeared = x; val a23: createOnDeviceTranslator = x; val a24: translate = x; val a25: downloadModelIfNeeded = x; val a26: getAllModels = x; val a27: deleteDownloadedModel = x; val a28: isModelDownloaded = x; val a29: getDownloadedModels = x; val a30: setSourceLanguage = x; val a31: setTargetLanguage = x; val a32: getSourceLanguage = x; val a33: getTargetLanguage = x; val a34: identifyLanguage = x; val a35: identifyPossibleLanguages = x; val a36: possibleLanguages = x; val a37: BIND_CONTENT_CAPTURE_SERVICE = x; val a38: ACTION_CONTENT_CAPTURE = x; val a39: CONTENT_CAPTURE_SERVICE = x; val a40: TRANSLATION_SERVICE = x; val a41: capture = x; val a42: translation = x; val a43: session = x; val a44: ContentCapture = x; val a45: getId = x; val a46: destroy = x; val a47: android = x; val a48: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ContentCaptureManager = x; val a1: ContentCaptureSession = x; val a2: TranslationManager = x; val a3: Translator = x; val a4: TranslationSession = x; val a5: TranslatorOptions = x; val a6: TranslateLanguage = x; val a7: LanguageIdentification = x; val a8: LanguageIdentifier = x; val a9: IdentifiedLanguage = x; val a10: RemoteModelManager = x; val a11: TranslateRemoteModel = x; val a12: Translation = x; val a13: ContentCaptureServiceSession = x; val a14: IContentCaptureManager = x; val a15: ContentCaptureManagerService = x; val a16: TranslationManagerService = x; val a17: UiTranslationController = x; val a18: ViewTranslationController = x; val a19: getContentCaptureSessionId = x; val a20: getSessionId = x; val a21: notifyViewTextChanged = x; val a22: notifyViewAppeared = x; val a23: createOnDeviceTranslator = x; val a24: translate = x; val a25: downloadModelIfNeeded = x; val a26: getAllModels = x; val a27: deleteDownloadedModel = x; val a28: isModelDownloaded = x; val a29: getDownloadedModels = x; val a30: setSourceLanguage = x; val a31: setTargetLanguage = x; val a32: getSourceLanguage = x; val a33: getTargetLanguage = x; val a34: identifyLanguage = x; val a35: identifyPossibleLanguages = x; val a36: possibleLanguages = x; val a37: BIND_CONTENT_CAPTURE_SERVICE = x; val a38: ACTION_CONTENT_CAPTURE = x; val a39: CONTENT_CAPTURE_SERVICE = x; val a40: TRANSLATION_SERVICE = x; val a41: capture = x; val a42: translation = x; val a43: session = x; val a44: ContentCapture = x; val a45: getId = x; val a46: destroy = x; val a47: android = x; val a48: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("ContentCaptureManager", "null", "ContentCaptureSession", "null", "ContentCaptureContext", "null", "ContentCaptureCondition", "null", "ContentCaptureService", "null", "ContentCaptureEvent", "null", "ViewNode", "null", "DataRemovalRequest", "null", "DataShareRequest", "null", "DataShareRequestAdapter", "null", "TranslationManager", "null", "Translator", "null", "TranslationContext", "null", "TranslationRequest", "null", "TranslationResponse", "null", "TranslationSpec", "null", "TranslationCapability", "null", "TranslationResponseValue", "null", "UiTranslationStateCallback", "null", "ViewTranslationCallback", "null", "ViewTranslationRequest", "null", "ViewTranslationResponse", "null", "getMainContentCaptureSession", "null", "createContentCaptureSession", "null", "isContentCaptureEnabled", "null", "setContentCaptureEnabled", "null", "getContentCaptureConditions", "null", "setContentCaptureConditions", "null", "getContentCaptureContext", "null", "setContentCaptureContext", "null", "notifyViewAppeared", "null", "notifyViewDisappeared", "null", "notifyViewTextChanged", "null", "null", "null", "null", "null", "notifyContentCaptureEvent", "null", "onCreateContentCaptureSession", "null", "onDestroyContentCaptureSession", "null", "onContentCaptureEvent", "null", "onDataRemovalRequest", "null", "onDataShareRequest", "null", "null", "forLocusId", "null", "getLocusId", "null", "getFlags", "null", "null", "null", "isForEverything", "null", "addLocusId", "null", "getBlob", "null", "getMimeType", "null", "setBlob", "null", "null", "null", "createOnDeviceTranslator", "null", "getOnDeviceTranslationCapabilities", "null", "addOnDeviceTranslationCapabilityChangedListener", "null", "removeOnDeviceTranslationCapabilityChangedListener", "null", "null", "onUiTranslationStateChanged", "null", "null", "null", "null", "null", "null", "getLocale", "null", "DATA_FORMAT_TEXT", "null", "null", "null", "null", "null", "null", "RESULT_SUCCESS", "null", "RESULT_ERROR_UNKNOWN", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "Builder", "null", "null", "null", "boolean", "true"),
            keywords("ContentCaptureManager a0 = null; ContentCaptureSession a1 = null; ContentCaptureContext a2 = null; ContentCaptureCondition a3 = null; ContentCaptureService a4 = null; ContentCaptureEvent a5 = null; ViewNode a6 = null; DataRemovalRequest a7 = null; DataShareRequest a8 = null; DataShareRequestAdapter a9 = null; TranslationManager a10 = null; Translator a11 = null; TranslationContext a12 = null; TranslationRequest a13 = null; TranslationResponse a14 = null; TranslationSpec a15 = null; TranslationCapability a16 = null; TranslationResponseValue a17 = null; UiTranslationStateCallback a18 = null; ViewTranslationCallback a19 = null; ViewTranslationRequest a20 = null; ViewTranslationResponse a21 = null; getMainContentCaptureSession a22 = null; createContentCaptureSession a23 = null; isContentCaptureEnabled a24 = null; setContentCaptureEnabled a25 = null; getContentCaptureConditions a26 = null; setContentCaptureConditions a27 = null; getContentCaptureContext a28 = null; setContentCaptureContext a29 = null; notifyViewAppeared a30 = null; notifyViewDisappeared a31 = null; notifyViewTextChanged a32 = null; notifyViewInsetsChanged a33 = null; notifySessionPaused a34 = null; notifySessionResumed a35 = null; notifySessionFinished a36 = null; notifyContentCaptureEvent a37 = null; onCreateContentCaptureSession a38 = null; onDestroyContentCaptureSession a39 = null; onContentCaptureEvent a40 = null; onDataRemovalRequest a41 = null; onDataShareRequest a42 = null; disableSelf a43 = null; forLocusId a44 = null; getLocusId a45 = null; getFlags a46 = null; FLAG_EXCLUDE_DESCENDANTS a47 = null; FLAG_INCLUDE_DESCENDANTS a48 = null; isForEverything a49 = null; addLocusId a50 = null; getBlob a51 = null; getMimeType a52 = null; setBlob a53 = null; onRejected a54 = null; onAccepted a55 = null; createOnDeviceTranslator a56 = null; getOnDeviceTranslationCapabilities a57 = null; addOnDeviceTranslationCapabilityChangedListener a58 = null; removeOnDeviceTranslationCapabilityChangedListener a59 = null; onTranslationCapabilityChanged a60 = null; onUiTranslationStateChanged a61 = null; onViewTranslationRequest a62 = null; onViewTranslationResponse a63 = null; getTranslationSpec a64 = null; getSourceSpec a65 = null; getTargetSpec a66 = null; getLocale a67 = null; DATA_FORMAT_TEXT a68 = null; DATA_FORMAT_RICH_TEXT a69 = null; STATE_UI_TRANSLATION_STARTED a70 = null; STATE_UI_TRANSLATION_PAUSED a71 = null; STATE_UI_TRANSLATION_RESUMED a72 = null; STATE_UI_TRANSLATION_FINISHED a73 = null; RESULT_SUCCESS a74 = null; RESULT_ERROR_UNKNOWN a75 = null; capture a76 = null; translate a77 = null; translation a78 = null; session a79 = null; manager a80 = null; context a81 = null; ContentCapture a82 = null; Translation a83 = null; getId a84 = null; destroy a85 = null; Builder a86 = null; android a87 = null; androidx a88 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("ContentCaptureManager a0 = null; ContentCaptureSession a1 = null; ContentCaptureContext a2 = null; ContentCaptureCondition a3 = null; ContentCaptureService a4 = null; ContentCaptureEvent a5 = null; ViewNode a6 = null; DataRemovalRequest a7 = null; DataShareRequest a8 = null; DataShareRequestAdapter a9 = null; TranslationManager a10 = null; Translator a11 = null; TranslationContext a12 = null; TranslationRequest a13 = null; TranslationResponse a14 = null; TranslationSpec a15 = null; TranslationCapability a16 = null; TranslationResponseValue a17 = null; UiTranslationStateCallback a18 = null; ViewTranslationCallback a19 = null; ViewTranslationRequest a20 = null; ViewTranslationResponse a21 = null; getMainContentCaptureSession a22 = null; createContentCaptureSession a23 = null; isContentCaptureEnabled a24 = null; setContentCaptureEnabled a25 = null; getContentCaptureConditions a26 = null; setContentCaptureConditions a27 = null; getContentCaptureContext a28 = null; setContentCaptureContext a29 = null; notifyViewAppeared a30 = null; notifyViewDisappeared a31 = null; notifyViewTextChanged a32 = null; notifyViewInsetsChanged a33 = null; notifySessionPaused a34 = null; notifySessionResumed a35 = null; notifySessionFinished a36 = null; notifyContentCaptureEvent a37 = null; onCreateContentCaptureSession a38 = null; onDestroyContentCaptureSession a39 = null; onContentCaptureEvent a40 = null; onDataRemovalRequest a41 = null; onDataShareRequest a42 = null; disableSelf a43 = null; forLocusId a44 = null; getLocusId a45 = null; getFlags a46 = null; FLAG_EXCLUDE_DESCENDANTS a47 = null; FLAG_INCLUDE_DESCENDANTS a48 = null; isForEverything a49 = null; addLocusId a50 = null; getBlob a51 = null; getMimeType a52 = null; setBlob a53 = null; onRejected a54 = null; onAccepted a55 = null; createOnDeviceTranslator a56 = null; getOnDeviceTranslationCapabilities a57 = null; addOnDeviceTranslationCapabilityChangedListener a58 = null; removeOnDeviceTranslationCapabilityChangedListener a59 = null; onTranslationCapabilityChanged a60 = null; onUiTranslationStateChanged a61 = null; onViewTranslationRequest a62 = null; onViewTranslationResponse a63 = null; getTranslationSpec a64 = null; getSourceSpec a65 = null; getTargetSpec a66 = null; getLocale a67 = null; DATA_FORMAT_TEXT a68 = null; DATA_FORMAT_RICH_TEXT a69 = null; STATE_UI_TRANSLATION_STARTED a70 = null; STATE_UI_TRANSLATION_PAUSED a71 = null; STATE_UI_TRANSLATION_RESUMED a72 = null; STATE_UI_TRANSLATION_FINISHED a73 = null; RESULT_SUCCESS a74 = null; RESULT_ERROR_UNKNOWN a75 = null; capture a76 = null; translate a77 = null; translation a78 = null; session a79 = null; manager a80 = null; context a81 = null; ContentCapture a82 = null; Translation a83 = null; getId a84 = null; destroy a85 = null; Builder a86 = null; android a87 = null; androidx a88 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("ContentCaptureManager", "null", "ContentCaptureSession", "null", "TranslationManager", "null", "Translator", "null", "null", "TranslatorOptions", "null", "TranslateLanguage", "null", "LanguageIdentification", "null", "LanguageIdentifier", "null", "IdentifiedLanguage", "null", "RemoteModelManager", "null", "TranslateRemoteModel", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "notifyViewTextChanged", "null", "notifyViewAppeared", "null", "createOnDeviceTranslator", "null", "null", "downloadModelIfNeeded", "null", "null", "null", "null", "null", "setSourceLanguage", "null", "setTargetLanguage", "null", "getSourceLanguage", "null", "getTargetLanguage", "null", "identifyLanguage", "null", "identifyPossibleLanguages", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("ContentCaptureManager a0 = null; ContentCaptureSession a1 = null; TranslationManager a2 = null; Translator a3 = null; TranslationSession a4 = null; TranslatorOptions a5 = null; TranslateLanguage a6 = null; LanguageIdentification a7 = null; LanguageIdentifier a8 = null; IdentifiedLanguage a9 = null; RemoteModelManager a10 = null; TranslateRemoteModel a11 = null; Translation a12 = null; ContentCaptureServiceSession a13 = null; IContentCaptureManager a14 = null; ContentCaptureManagerService a15 = null; TranslationManagerService a16 = null; UiTranslationController a17 = null; ViewTranslationController a18 = null; getContentCaptureSessionId a19 = null; getSessionId a20 = null; notifyViewTextChanged a21 = null; notifyViewAppeared a22 = null; createOnDeviceTranslator a23 = null; translate a24 = null; downloadModelIfNeeded a25 = null; getAllModels a26 = null; deleteDownloadedModel a27 = null; isModelDownloaded a28 = null; getDownloadedModels a29 = null; setSourceLanguage a30 = null; setTargetLanguage a31 = null; getSourceLanguage a32 = null; getTargetLanguage a33 = null; identifyLanguage a34 = null; identifyPossibleLanguages a35 = null; possibleLanguages a36 = null; BIND_CONTENT_CAPTURE_SERVICE a37 = null; ACTION_CONTENT_CAPTURE a38 = null; CONTENT_CAPTURE_SERVICE a39 = null; TRANSLATION_SERVICE a40 = null; capture a41 = null; translation a42 = null; session a43 = null; ContentCapture a44 = null; getId a45 = null; destroy a46 = null; android a47 = null; androidx a48 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("ContentCaptureManager a0 = null; ContentCaptureSession a1 = null; TranslationManager a2 = null; Translator a3 = null; TranslationSession a4 = null; TranslatorOptions a5 = null; TranslateLanguage a6 = null; LanguageIdentification a7 = null; LanguageIdentifier a8 = null; IdentifiedLanguage a9 = null; RemoteModelManager a10 = null; TranslateRemoteModel a11 = null; Translation a12 = null; ContentCaptureServiceSession a13 = null; IContentCaptureManager a14 = null; ContentCaptureManagerService a15 = null; TranslationManagerService a16 = null; UiTranslationController a17 = null; ViewTranslationController a18 = null; getContentCaptureSessionId a19 = null; getSessionId a20 = null; notifyViewTextChanged a21 = null; notifyViewAppeared a22 = null; createOnDeviceTranslator a23 = null; translate a24 = null; downloadModelIfNeeded a25 = null; getAllModels a26 = null; deleteDownloadedModel a27 = null; isModelDownloaded a28 = null; getDownloadedModels a29 = null; setSourceLanguage a30 = null; setTargetLanguage a31 = null; getSourceLanguage a32 = null; getTargetLanguage a33 = null; identifyLanguage a34 = null; identifyPossibleLanguages a35 = null; possibleLanguages a36 = null; BIND_CONTENT_CAPTURE_SERVICE a37 = null; ACTION_CONTENT_CAPTURE a38 = null; CONTENT_CAPTURE_SERVICE a39 = null; TRANSLATION_SERVICE a40 = null; capture a41 = null; translation a42 = null; session a43 = null; ContentCapture a44 = null; getId a45 = null; destroy a46 = null; android a47 = null; androidx a48 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "ContentCaptureManager", "null", "val", "ContentCaptureSession", "null", "val", "ContentCaptureContext", "null", "val", "ContentCaptureCondition", "null", "val", "ContentCaptureService", "null", "val", "ContentCaptureEvent", "null", "val", "ViewNode", "null", "val", "DataRemovalRequest", "null", "val", "DataShareRequest", "null", "val", "DataShareRequestAdapter", "null", "val", "TranslationManager", "null", "val", "Translator", "null", "val", "TranslationContext", "null", "val", "TranslationRequest", "null", "val", "TranslationResponse", "null", "val", "TranslationSpec", "null", "val", "TranslationCapability", "null", "val", "TranslationResponseValue", "null", "val", "UiTranslationStateCallback", "null", "val", "ViewTranslationCallback", "null", "val", "ViewTranslationRequest", "null", "val", "ViewTranslationResponse", "null", "val", "getMainContentCaptureSession", "null", "val", "createContentCaptureSession", "null", "val", "isContentCaptureEnabled", "null", "val", "setContentCaptureEnabled", "null", "val", "getContentCaptureConditions", "null", "val", "setContentCaptureConditions", "null", "val", "getContentCaptureContext", "null", "val", "setContentCaptureContext", "null", "val", "notifyViewAppeared", "null", "val", "notifyViewDisappeared", "null", "val", "notifyViewTextChanged", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "notifyContentCaptureEvent", "null", "val", "onCreateContentCaptureSession", "null", "val", "onDestroyContentCaptureSession", "null", "val", "onContentCaptureEvent", "null", "val", "onDataRemovalRequest", "null", "val", "onDataShareRequest", "null", "val", "null", "val", "forLocusId", "null", "val", "getLocusId", "null", "val", "getFlags", "null", "val", "null", "val", "null", "val", "isForEverything", "null", "val", "addLocusId", "null", "val", "getBlob", "null", "val", "getMimeType", "null", "val", "setBlob", "null", "val", "null", "val", "null", "val", "createOnDeviceTranslator", "null", "val", "getOnDeviceTranslationCapabilities", "null", "val", "addOnDeviceTranslationCapabilityChangedListener", "null", "val", "removeOnDeviceTranslationCapabilityChangedListener", "null", "val", "null", "val", "onUiTranslationStateChanged", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "getLocale", "null", "val", "DATA_FORMAT_TEXT", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "RESULT_SUCCESS", "null", "val", "RESULT_ERROR_UNKNOWN", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "Builder", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: ContentCaptureManager = null; val a1: ContentCaptureSession = null; val a2: ContentCaptureContext = null; val a3: ContentCaptureCondition = null; val a4: ContentCaptureService = null; val a5: ContentCaptureEvent = null; val a6: ViewNode = null; val a7: DataRemovalRequest = null; val a8: DataShareRequest = null; val a9: DataShareRequestAdapter = null; val a10: TranslationManager = null; val a11: Translator = null; val a12: TranslationContext = null; val a13: TranslationRequest = null; val a14: TranslationResponse = null; val a15: TranslationSpec = null; val a16: TranslationCapability = null; val a17: TranslationResponseValue = null; val a18: UiTranslationStateCallback = null; val a19: ViewTranslationCallback = null; val a20: ViewTranslationRequest = null; val a21: ViewTranslationResponse = null; val a22: getMainContentCaptureSession = null; val a23: createContentCaptureSession = null; val a24: isContentCaptureEnabled = null; val a25: setContentCaptureEnabled = null; val a26: getContentCaptureConditions = null; val a27: setContentCaptureConditions = null; val a28: getContentCaptureContext = null; val a29: setContentCaptureContext = null; val a30: notifyViewAppeared = null; val a31: notifyViewDisappeared = null; val a32: notifyViewTextChanged = null; val a33: notifyViewInsetsChanged = null; val a34: notifySessionPaused = null; val a35: notifySessionResumed = null; val a36: notifySessionFinished = null; val a37: notifyContentCaptureEvent = null; val a38: onCreateContentCaptureSession = null; val a39: onDestroyContentCaptureSession = null; val a40: onContentCaptureEvent = null; val a41: onDataRemovalRequest = null; val a42: onDataShareRequest = null; val a43: disableSelf = null; val a44: forLocusId = null; val a45: getLocusId = null; val a46: getFlags = null; val a47: FLAG_EXCLUDE_DESCENDANTS = null; val a48: FLAG_INCLUDE_DESCENDANTS = null; val a49: isForEverything = null; val a50: addLocusId = null; val a51: getBlob = null; val a52: getMimeType = null; val a53: setBlob = null; val a54: onRejected = null; val a55: onAccepted = null; val a56: createOnDeviceTranslator = null; val a57: getOnDeviceTranslationCapabilities = null; val a58: addOnDeviceTranslationCapabilityChangedListener = null; val a59: removeOnDeviceTranslationCapabilityChangedListener = null; val a60: onTranslationCapabilityChanged = null; val a61: onUiTranslationStateChanged = null; val a62: onViewTranslationRequest = null; val a63: onViewTranslationResponse = null; val a64: getTranslationSpec = null; val a65: getSourceSpec = null; val a66: getTargetSpec = null; val a67: getLocale = null; val a68: DATA_FORMAT_TEXT = null; val a69: DATA_FORMAT_RICH_TEXT = null; val a70: STATE_UI_TRANSLATION_STARTED = null; val a71: STATE_UI_TRANSLATION_PAUSED = null; val a72: STATE_UI_TRANSLATION_RESUMED = null; val a73: STATE_UI_TRANSLATION_FINISHED = null; val a74: RESULT_SUCCESS = null; val a75: RESULT_ERROR_UNKNOWN = null; val a76: capture = null; val a77: translate = null; val a78: translation = null; val a79: session = null; val a80: manager = null; val a81: context = null; val a82: ContentCapture = null; val a83: Translation = null; val a84: getId = null; val a85: destroy = null; val a86: Builder = null; val a87: android = null; val a88: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ContentCaptureManager = null; val a1: ContentCaptureSession = null; val a2: ContentCaptureContext = null; val a3: ContentCaptureCondition = null; val a4: ContentCaptureService = null; val a5: ContentCaptureEvent = null; val a6: ViewNode = null; val a7: DataRemovalRequest = null; val a8: DataShareRequest = null; val a9: DataShareRequestAdapter = null; val a10: TranslationManager = null; val a11: Translator = null; val a12: TranslationContext = null; val a13: TranslationRequest = null; val a14: TranslationResponse = null; val a15: TranslationSpec = null; val a16: TranslationCapability = null; val a17: TranslationResponseValue = null; val a18: UiTranslationStateCallback = null; val a19: ViewTranslationCallback = null; val a20: ViewTranslationRequest = null; val a21: ViewTranslationResponse = null; val a22: getMainContentCaptureSession = null; val a23: createContentCaptureSession = null; val a24: isContentCaptureEnabled = null; val a25: setContentCaptureEnabled = null; val a26: getContentCaptureConditions = null; val a27: setContentCaptureConditions = null; val a28: getContentCaptureContext = null; val a29: setContentCaptureContext = null; val a30: notifyViewAppeared = null; val a31: notifyViewDisappeared = null; val a32: notifyViewTextChanged = null; val a33: notifyViewInsetsChanged = null; val a34: notifySessionPaused = null; val a35: notifySessionResumed = null; val a36: notifySessionFinished = null; val a37: notifyContentCaptureEvent = null; val a38: onCreateContentCaptureSession = null; val a39: onDestroyContentCaptureSession = null; val a40: onContentCaptureEvent = null; val a41: onDataRemovalRequest = null; val a42: onDataShareRequest = null; val a43: disableSelf = null; val a44: forLocusId = null; val a45: getLocusId = null; val a46: getFlags = null; val a47: FLAG_EXCLUDE_DESCENDANTS = null; val a48: FLAG_INCLUDE_DESCENDANTS = null; val a49: isForEverything = null; val a50: addLocusId = null; val a51: getBlob = null; val a52: getMimeType = null; val a53: setBlob = null; val a54: onRejected = null; val a55: onAccepted = null; val a56: createOnDeviceTranslator = null; val a57: getOnDeviceTranslationCapabilities = null; val a58: addOnDeviceTranslationCapabilityChangedListener = null; val a59: removeOnDeviceTranslationCapabilityChangedListener = null; val a60: onTranslationCapabilityChanged = null; val a61: onUiTranslationStateChanged = null; val a62: onViewTranslationRequest = null; val a63: onViewTranslationResponse = null; val a64: getTranslationSpec = null; val a65: getSourceSpec = null; val a66: getTargetSpec = null; val a67: getLocale = null; val a68: DATA_FORMAT_TEXT = null; val a69: DATA_FORMAT_RICH_TEXT = null; val a70: STATE_UI_TRANSLATION_STARTED = null; val a71: STATE_UI_TRANSLATION_PAUSED = null; val a72: STATE_UI_TRANSLATION_RESUMED = null; val a73: STATE_UI_TRANSLATION_FINISHED = null; val a74: RESULT_SUCCESS = null; val a75: RESULT_ERROR_UNKNOWN = null; val a76: capture = null; val a77: translate = null; val a78: translation = null; val a79: session = null; val a80: manager = null; val a81: context = null; val a82: ContentCapture = null; val a83: Translation = null; val a84: getId = null; val a85: destroy = null; val a86: Builder = null; val a87: android = null; val a88: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "ContentCaptureManager", "null", "val", "ContentCaptureSession", "null", "val", "TranslationManager", "null", "val", "Translator", "null", "val", "null", "val", "TranslatorOptions", "null", "val", "TranslateLanguage", "null", "val", "LanguageIdentification", "null", "val", "LanguageIdentifier", "null", "val", "IdentifiedLanguage", "null", "val", "RemoteModelManager", "null", "val", "TranslateRemoteModel", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "notifyViewTextChanged", "null", "val", "notifyViewAppeared", "null", "val", "createOnDeviceTranslator", "null", "val", "null", "val", "downloadModelIfNeeded", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "setSourceLanguage", "null", "val", "setTargetLanguage", "null", "val", "getSourceLanguage", "null", "val", "getTargetLanguage", "null", "val", "identifyLanguage", "null", "val", "identifyPossibleLanguages", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: ContentCaptureManager = null; val a1: ContentCaptureSession = null; val a2: TranslationManager = null; val a3: Translator = null; val a4: TranslationSession = null; val a5: TranslatorOptions = null; val a6: TranslateLanguage = null; val a7: LanguageIdentification = null; val a8: LanguageIdentifier = null; val a9: IdentifiedLanguage = null; val a10: RemoteModelManager = null; val a11: TranslateRemoteModel = null; val a12: Translation = null; val a13: ContentCaptureServiceSession = null; val a14: IContentCaptureManager = null; val a15: ContentCaptureManagerService = null; val a16: TranslationManagerService = null; val a17: UiTranslationController = null; val a18: ViewTranslationController = null; val a19: getContentCaptureSessionId = null; val a20: getSessionId = null; val a21: notifyViewTextChanged = null; val a22: notifyViewAppeared = null; val a23: createOnDeviceTranslator = null; val a24: translate = null; val a25: downloadModelIfNeeded = null; val a26: getAllModels = null; val a27: deleteDownloadedModel = null; val a28: isModelDownloaded = null; val a29: getDownloadedModels = null; val a30: setSourceLanguage = null; val a31: setTargetLanguage = null; val a32: getSourceLanguage = null; val a33: getTargetLanguage = null; val a34: identifyLanguage = null; val a35: identifyPossibleLanguages = null; val a36: possibleLanguages = null; val a37: BIND_CONTENT_CAPTURE_SERVICE = null; val a38: ACTION_CONTENT_CAPTURE = null; val a39: CONTENT_CAPTURE_SERVICE = null; val a40: TRANSLATION_SERVICE = null; val a41: capture = null; val a42: translation = null; val a43: session = null; val a44: ContentCapture = null; val a45: getId = null; val a46: destroy = null; val a47: android = null; val a48: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ContentCaptureManager = null; val a1: ContentCaptureSession = null; val a2: TranslationManager = null; val a3: Translator = null; val a4: TranslationSession = null; val a5: TranslatorOptions = null; val a6: TranslateLanguage = null; val a7: LanguageIdentification = null; val a8: LanguageIdentifier = null; val a9: IdentifiedLanguage = null; val a10: RemoteModelManager = null; val a11: TranslateRemoteModel = null; val a12: Translation = null; val a13: ContentCaptureServiceSession = null; val a14: IContentCaptureManager = null; val a15: ContentCaptureManagerService = null; val a16: TranslationManagerService = null; val a17: UiTranslationController = null; val a18: ViewTranslationController = null; val a19: getContentCaptureSessionId = null; val a20: getSessionId = null; val a21: notifyViewTextChanged = null; val a22: notifyViewAppeared = null; val a23: createOnDeviceTranslator = null; val a24: translate = null; val a25: downloadModelIfNeeded = null; val a26: getAllModels = null; val a27: deleteDownloadedModel = null; val a28: isModelDownloaded = null; val a29: getDownloadedModels = null; val a30: setSourceLanguage = null; val a31: setTargetLanguage = null; val a32: getSourceLanguage = null; val a33: getTargetLanguage = null; val a34: identifyLanguage = null; val a35: identifyPossibleLanguages = null; val a36: possibleLanguages = null; val a37: BIND_CONTENT_CAPTURE_SERVICE = null; val a38: ACTION_CONTENT_CAPTURE = null; val a39: CONTENT_CAPTURE_SERVICE = null; val a40: TRANSLATION_SERVICE = null; val a41: capture = null; val a42: translation = null; val a43: session = null; val a44: ContentCapture = null; val a45: getId = null; val a46: destroy = null; val a47: android = null; val a48: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun capture380JsSwiftGroovyObjc() {
        // v0.1.380 capture audit: JS Translator stays plain, Swift TranslationSession dyes, Groovy ContentCaptureManager, ObjC TranslationSession stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = Translator; const a1 = TranslationManager; const a2 = ContentCaptureManager; const a3 = ContentCaptureSession; const a4 = TranslationSession; const a5 = translate; const a6 = LanguageDetector; const a7 = LanguageTranslator; const a8 = createTranslator; const a9 = availability; const a10 = canTranslate; const a11 = supportedLanguages; const a12 = capture; const a13 = translation; const a14 = window; const a15 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = Translator; const a1 = TranslationManager; const a2 = ContentCaptureManager; const a3 = ContentCaptureSession; const a4 = TranslationSession; const a5 = translate; const a6 = LanguageDetector; const a7 = LanguageTranslator; const a8 = createTranslator; const a9 = availability; const a10 = canTranslate; const a11 = supportedLanguages; const a12 = capture; const a13 = translation; const a14 = window; const a15 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = Translator; const a1 = createTranslator; const a2 = canTranslate; const a3 = ContentCaptureManager; const a4 = TranslationSession; const a5 = capture; const a6 = translation; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = Translator; const a1 = createTranslator; const a2 = canTranslate; const a3 = ContentCaptureManager; const a4 = TranslationSession; const a5 = capture; const a6 = translation; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: Translator = x; let a1: TranslationManager = x; let a2: ContentCaptureManager = x; let a3: ContentCaptureSession = x; let a4: TranslationSession = x; let a5: translate = x; let a6: LanguageDetector = x; let a7: LanguageTranslator = x; let a8: createTranslator = x; let a9: availability = x; let a10: canTranslate = x; let a11: supportedLanguages = x; let a12: capture = x; let a13: translation = x; let a14: window = x; let a15: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: Translator = x; let a1: TranslationManager = x; let a2: ContentCaptureManager = x; let a3: ContentCaptureSession = x; let a4: TranslationSession = x; let a5: translate = x; let a6: LanguageDetector = x; let a7: LanguageTranslator = x; let a8: createTranslator = x; let a9: availability = x; let a10: canTranslate = x; let a11: supportedLanguages = x; let a12: capture = x; let a13: translation = x; let a14: window = x; let a15: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: Translator = x; let a1: createTranslator = x; let a2: canTranslate = x; let a3: ContentCaptureManager = x; let a4: TranslationSession = x; let a5: capture = x; let a6: translation = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: Translator = x; let a1: createTranslator = x; let a2: canTranslate = x; let a3: ContentCaptureManager = x; let a4: TranslationSession = x; let a5: capture = x; let a6: translation = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "TranslationSession", "var", "LanguageAvailability", "var", "translationTask", "var", "translationPresentation", "var", "prepareTranslation", "var", "var", "supportedLanguages", "var", "var", "Configuration", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: TranslationSession = x; var a1: LanguageAvailability = x; var a2: translationTask = x; var a3: translationPresentation = x; var a4: prepareTranslation = x; var a5: translate = x; var a6: supportedLanguages = x; var a7: status = x; var a8: Configuration = x; var a9: Response = x; var a10: Request = x; var a11: ContentCaptureManager = x; var a12: Translator = x; var a13: capture = x; var a14: translation = x; var a15: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: TranslationSession = x; var a1: LanguageAvailability = x; var a2: translationTask = x; var a3: translationPresentation = x; var a4: prepareTranslation = x; var a5: translate = x; var a6: supportedLanguages = x; var a7: status = x; var a8: Configuration = x; var a9: Response = x; var a10: Request = x; var a11: ContentCaptureManager = x; var a12: Translator = x; var a13: capture = x; var a14: translation = x; var a15: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "TranslationSession", "var", "LanguageAvailability", "var", "translationTask", "var", "prepareTranslation", "var", "supportedLanguages", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: TranslationSession = x; var a1: LanguageAvailability = x; var a2: translationTask = x; var a3: prepareTranslation = x; var a4: supportedLanguages = x; var a5: ContentCaptureManager = x; var a6: capture = x; var a7: translation = x; var a8: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: TranslationSession = x; var a1: LanguageAvailability = x; var a2: translationTask = x; var a3: prepareTranslation = x; var a4: supportedLanguages = x; var a5: ContentCaptureManager = x; var a6: capture = x; var a7: translation = x; var a8: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("ContentCaptureManager", "null", "ContentCaptureSession", "null", "ContentCaptureContext", "null", "ContentCaptureCondition", "null", "ContentCaptureService", "null", "ContentCaptureEvent", "null", "ViewNode", "null", "DataRemovalRequest", "null", "DataShareRequest", "null", "DataShareRequestAdapter", "null", "TranslationManager", "null", "Translator", "null", "TranslationContext", "null", "TranslationRequest", "null", "TranslationResponse", "null", "TranslationSpec", "null", "TranslationCapability", "null", "TranslationResponseValue", "null", "UiTranslationStateCallback", "null", "ViewTranslationCallback", "null", "ViewTranslationRequest", "null", "ViewTranslationResponse", "null", "getMainContentCaptureSession", "null", "createContentCaptureSession", "null", "isContentCaptureEnabled", "null", "setContentCaptureEnabled", "null", "getContentCaptureConditions", "null", "setContentCaptureConditions", "null", "getContentCaptureContext", "null", "setContentCaptureContext", "null", "notifyViewAppeared", "null", "notifyViewDisappeared", "null", "notifyViewTextChanged", "null", "null", "null", "null", "null", "notifyContentCaptureEvent", "null", "onCreateContentCaptureSession", "null", "onDestroyContentCaptureSession", "null", "onContentCaptureEvent", "null", "onDataRemovalRequest", "null", "onDataShareRequest", "null", "null", "forLocusId", "null", "getLocusId", "null", "getFlags", "null", "null", "null", "isForEverything", "null", "addLocusId", "null", "getBlob", "null", "getMimeType", "null", "setBlob", "null", "null", "null", "createOnDeviceTranslator", "null", "getOnDeviceTranslationCapabilities", "null", "addOnDeviceTranslationCapabilityChangedListener", "null", "removeOnDeviceTranslationCapabilityChangedListener", "null", "null", "onUiTranslationStateChanged", "null", "null", "null", "null", "null", "null", "getLocale", "null", "DATA_FORMAT_TEXT", "null", "null", "null", "null", "null", "null", "RESULT_SUCCESS", "null", "RESULT_ERROR_UNKNOWN", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "Builder", "null", "null", "null", "def", "true"),
            keywords("ContentCaptureManager a0 = null; ContentCaptureSession a1 = null; ContentCaptureContext a2 = null; ContentCaptureCondition a3 = null; ContentCaptureService a4 = null; ContentCaptureEvent a5 = null; ViewNode a6 = null; DataRemovalRequest a7 = null; DataShareRequest a8 = null; DataShareRequestAdapter a9 = null; TranslationManager a10 = null; Translator a11 = null; TranslationContext a12 = null; TranslationRequest a13 = null; TranslationResponse a14 = null; TranslationSpec a15 = null; TranslationCapability a16 = null; TranslationResponseValue a17 = null; UiTranslationStateCallback a18 = null; ViewTranslationCallback a19 = null; ViewTranslationRequest a20 = null; ViewTranslationResponse a21 = null; getMainContentCaptureSession a22 = null; createContentCaptureSession a23 = null; isContentCaptureEnabled a24 = null; setContentCaptureEnabled a25 = null; getContentCaptureConditions a26 = null; setContentCaptureConditions a27 = null; getContentCaptureContext a28 = null; setContentCaptureContext a29 = null; notifyViewAppeared a30 = null; notifyViewDisappeared a31 = null; notifyViewTextChanged a32 = null; notifyViewInsetsChanged a33 = null; notifySessionPaused a34 = null; notifySessionResumed a35 = null; notifySessionFinished a36 = null; notifyContentCaptureEvent a37 = null; onCreateContentCaptureSession a38 = null; onDestroyContentCaptureSession a39 = null; onContentCaptureEvent a40 = null; onDataRemovalRequest a41 = null; onDataShareRequest a42 = null; disableSelf a43 = null; forLocusId a44 = null; getLocusId a45 = null; getFlags a46 = null; FLAG_EXCLUDE_DESCENDANTS a47 = null; FLAG_INCLUDE_DESCENDANTS a48 = null; isForEverything a49 = null; addLocusId a50 = null; getBlob a51 = null; getMimeType a52 = null; setBlob a53 = null; onRejected a54 = null; onAccepted a55 = null; createOnDeviceTranslator a56 = null; getOnDeviceTranslationCapabilities a57 = null; addOnDeviceTranslationCapabilityChangedListener a58 = null; removeOnDeviceTranslationCapabilityChangedListener a59 = null; onTranslationCapabilityChanged a60 = null; onUiTranslationStateChanged a61 = null; onViewTranslationRequest a62 = null; onViewTranslationResponse a63 = null; getTranslationSpec a64 = null; getSourceSpec a65 = null; getTargetSpec a66 = null; getLocale a67 = null; DATA_FORMAT_TEXT a68 = null; DATA_FORMAT_RICH_TEXT a69 = null; STATE_UI_TRANSLATION_STARTED a70 = null; STATE_UI_TRANSLATION_PAUSED a71 = null; STATE_UI_TRANSLATION_RESUMED a72 = null; STATE_UI_TRANSLATION_FINISHED a73 = null; RESULT_SUCCESS a74 = null; RESULT_ERROR_UNKNOWN a75 = null; capture a76 = null; translate a77 = null; translation a78 = null; session a79 = null; manager a80 = null; context a81 = null; ContentCapture a82 = null; Translation a83 = null; getId a84 = null; destroy a85 = null; Builder a86 = null; android a87 = null; androidx a88 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("ContentCaptureManager a0 = null; ContentCaptureSession a1 = null; ContentCaptureContext a2 = null; ContentCaptureCondition a3 = null; ContentCaptureService a4 = null; ContentCaptureEvent a5 = null; ViewNode a6 = null; DataRemovalRequest a7 = null; DataShareRequest a8 = null; DataShareRequestAdapter a9 = null; TranslationManager a10 = null; Translator a11 = null; TranslationContext a12 = null; TranslationRequest a13 = null; TranslationResponse a14 = null; TranslationSpec a15 = null; TranslationCapability a16 = null; TranslationResponseValue a17 = null; UiTranslationStateCallback a18 = null; ViewTranslationCallback a19 = null; ViewTranslationRequest a20 = null; ViewTranslationResponse a21 = null; getMainContentCaptureSession a22 = null; createContentCaptureSession a23 = null; isContentCaptureEnabled a24 = null; setContentCaptureEnabled a25 = null; getContentCaptureConditions a26 = null; setContentCaptureConditions a27 = null; getContentCaptureContext a28 = null; setContentCaptureContext a29 = null; notifyViewAppeared a30 = null; notifyViewDisappeared a31 = null; notifyViewTextChanged a32 = null; notifyViewInsetsChanged a33 = null; notifySessionPaused a34 = null; notifySessionResumed a35 = null; notifySessionFinished a36 = null; notifyContentCaptureEvent a37 = null; onCreateContentCaptureSession a38 = null; onDestroyContentCaptureSession a39 = null; onContentCaptureEvent a40 = null; onDataRemovalRequest a41 = null; onDataShareRequest a42 = null; disableSelf a43 = null; forLocusId a44 = null; getLocusId a45 = null; getFlags a46 = null; FLAG_EXCLUDE_DESCENDANTS a47 = null; FLAG_INCLUDE_DESCENDANTS a48 = null; isForEverything a49 = null; addLocusId a50 = null; getBlob a51 = null; getMimeType a52 = null; setBlob a53 = null; onRejected a54 = null; onAccepted a55 = null; createOnDeviceTranslator a56 = null; getOnDeviceTranslationCapabilities a57 = null; addOnDeviceTranslationCapabilityChangedListener a58 = null; removeOnDeviceTranslationCapabilityChangedListener a59 = null; onTranslationCapabilityChanged a60 = null; onUiTranslationStateChanged a61 = null; onViewTranslationRequest a62 = null; onViewTranslationResponse a63 = null; getTranslationSpec a64 = null; getSourceSpec a65 = null; getTargetSpec a66 = null; getLocale a67 = null; DATA_FORMAT_TEXT a68 = null; DATA_FORMAT_RICH_TEXT a69 = null; STATE_UI_TRANSLATION_STARTED a70 = null; STATE_UI_TRANSLATION_PAUSED a71 = null; STATE_UI_TRANSLATION_RESUMED a72 = null; STATE_UI_TRANSLATION_FINISHED a73 = null; RESULT_SUCCESS a74 = null; RESULT_ERROR_UNKNOWN a75 = null; capture a76 = null; translate a77 = null; translation a78 = null; session a79 = null; manager a80 = null; context a81 = null; ContentCapture a82 = null; Translation a83 = null; getId a84 = null; destroy a85 = null; Builder a86 = null; android a87 = null; androidx a88 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("ContentCaptureManager", "null", "ContentCaptureSession", "null", "TranslationManager", "null", "Translator", "null", "null", "TranslatorOptions", "null", "TranslateLanguage", "null", "LanguageIdentification", "null", "LanguageIdentifier", "null", "IdentifiedLanguage", "null", "RemoteModelManager", "null", "TranslateRemoteModel", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "notifyViewTextChanged", "null", "notifyViewAppeared", "null", "createOnDeviceTranslator", "null", "null", "downloadModelIfNeeded", "null", "null", "null", "null", "null", "setSourceLanguage", "null", "setTargetLanguage", "null", "getSourceLanguage", "null", "getTargetLanguage", "null", "identifyLanguage", "null", "identifyPossibleLanguages", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("ContentCaptureManager a0 = null; ContentCaptureSession a1 = null; TranslationManager a2 = null; Translator a3 = null; TranslationSession a4 = null; TranslatorOptions a5 = null; TranslateLanguage a6 = null; LanguageIdentification a7 = null; LanguageIdentifier a8 = null; IdentifiedLanguage a9 = null; RemoteModelManager a10 = null; TranslateRemoteModel a11 = null; Translation a12 = null; ContentCaptureServiceSession a13 = null; IContentCaptureManager a14 = null; ContentCaptureManagerService a15 = null; TranslationManagerService a16 = null; UiTranslationController a17 = null; ViewTranslationController a18 = null; getContentCaptureSessionId a19 = null; getSessionId a20 = null; notifyViewTextChanged a21 = null; notifyViewAppeared a22 = null; createOnDeviceTranslator a23 = null; translate a24 = null; downloadModelIfNeeded a25 = null; getAllModels a26 = null; deleteDownloadedModel a27 = null; isModelDownloaded a28 = null; getDownloadedModels a29 = null; setSourceLanguage a30 = null; setTargetLanguage a31 = null; getSourceLanguage a32 = null; getTargetLanguage a33 = null; identifyLanguage a34 = null; identifyPossibleLanguages a35 = null; possibleLanguages a36 = null; BIND_CONTENT_CAPTURE_SERVICE a37 = null; ACTION_CONTENT_CAPTURE a38 = null; CONTENT_CAPTURE_SERVICE a39 = null; TRANSLATION_SERVICE a40 = null; capture a41 = null; translation a42 = null; session a43 = null; ContentCapture a44 = null; getId a45 = null; destroy a46 = null; android a47 = null; androidx a48 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("ContentCaptureManager a0 = null; ContentCaptureSession a1 = null; TranslationManager a2 = null; Translator a3 = null; TranslationSession a4 = null; TranslatorOptions a5 = null; TranslateLanguage a6 = null; LanguageIdentification a7 = null; LanguageIdentifier a8 = null; IdentifiedLanguage a9 = null; RemoteModelManager a10 = null; TranslateRemoteModel a11 = null; Translation a12 = null; ContentCaptureServiceSession a13 = null; IContentCaptureManager a14 = null; ContentCaptureManagerService a15 = null; TranslationManagerService a16 = null; UiTranslationController a17 = null; ViewTranslationController a18 = null; getContentCaptureSessionId a19 = null; getSessionId a20 = null; notifyViewTextChanged a21 = null; notifyViewAppeared a22 = null; createOnDeviceTranslator a23 = null; translate a24 = null; downloadModelIfNeeded a25 = null; getAllModels a26 = null; deleteDownloadedModel a27 = null; isModelDownloaded a28 = null; getDownloadedModels a29 = null; setSourceLanguage a30 = null; setTargetLanguage a31 = null; getSourceLanguage a32 = null; getTargetLanguage a33 = null; identifyLanguage a34 = null; identifyPossibleLanguages a35 = null; possibleLanguages a36 = null; BIND_CONTENT_CAPTURE_SERVICE a37 = null; ACTION_CONTENT_CAPTURE a38 = null; CONTENT_CAPTURE_SERVICE a39 = null; TRANSLATION_SERVICE a40 = null; capture a41 = null; translation a42 = null; session a43 = null; ContentCapture a44 = null; getId a45 = null; destroy a46 = null; android a47 = null; androidx a48 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "NLLanguageRecognizer", "nil", "NLLanguage", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("TranslationSession *a0 = nil; LanguageAvailability *a1 = nil; ContentCaptureManager *a2 = nil; Translator *a3 = nil; NLLanguageRecognizer *a4 = nil; NLLanguage *a5 = nil; capture *a6 = nil; translation *a7 = nil; foundation *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("TranslationSession *a0 = nil; LanguageAvailability *a1 = nil; ContentCaptureManager *a2 = nil; Translator *a3 = nil; NLLanguageRecognizer *a4 = nil; NLLanguage *a5 = nil; capture *a6 = nil; translation *a7 = nil; foundation *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("TranslationSession *a0 = nil; LanguageAvailability *a1 = nil; ContentCaptureManager *a2 = nil; capture *a3 = nil; translation *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("TranslationSession *a0 = nil; LanguageAvailability *a1 = nil; ContentCaptureManager *a2 = nil; capture *a3 = nil; translation *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun capture380DartCsHtmlPythonConfirm() {
        // v0.1.380 capture audit: Dart ContentCaptureManager stays plain and OnDeviceTranslator dyes as before, C# TranslationManager stays plain; HTML data-capture and lang dye as before, Python ContentCaptureManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "OnDeviceTranslator", "var", "TranslateLanguage", "var", "LanguageIdentifier", "var", "IdentifiedLanguage", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: OnDeviceTranslator = x; var a1: TranslateLanguage = x; var a2: LanguageIdentifier = x; var a3: IdentifiedLanguage = x; var a4: TranslatorOptions = x; var a5: RemoteModelManager = x; var a6: TranslateRemoteModel = x; var a7: Translation = x; var a8: ContentCaptureManager = x; var a9: TranslationManager = x; var a10: Translator = x; var a11: capture = x; var a12: translation = x; var a13: flutter = x; var a14: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: OnDeviceTranslator = x; var a1: TranslateLanguage = x; var a2: LanguageIdentifier = x; var a3: IdentifiedLanguage = x; var a4: TranslatorOptions = x; var a5: RemoteModelManager = x; var a6: TranslateRemoteModel = x; var a7: Translation = x; var a8: ContentCaptureManager = x; var a9: TranslationManager = x; var a10: Translator = x; var a11: capture = x; var a12: translation = x; var a13: flutter = x; var a14: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "OnDeviceTranslator", "var", "TranslateLanguage", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: OnDeviceTranslator = x; var a1: TranslateLanguage = x; var a2: TranslatorOptions = x; var a3: ContentCaptureManager = x; var a4: capture = x; var a5: translation = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: OnDeviceTranslator = x; var a1: TranslateLanguage = x; var a2: TranslatorOptions = x; var a3: ContentCaptureManager = x; var a4: capture = x; var a5: translation = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("TranslationManager a0 = null; Translator a1 = null; ContentCaptureManager a2 = null; TranslationSession a3 = null; LanguageAvailability a4 = null; TranslatorOptions a5 = null; TranslateLanguage a6 = null; capture a7 = null; translation a8 = null; windows a9 = null; system a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("TranslationManager a0 = null; Translator a1 = null; ContentCaptureManager a2 = null; TranslationSession a3 = null; LanguageAvailability a4 = null; TranslatorOptions a5 = null; TranslateLanguage a6 = null; capture a7 = null; translation a8 = null; windows a9 = null; system a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("TranslationManager a0 = null; Translator a1 = null; TranslationSession a2 = null; ContentCaptureManager a3 = null; capture a4 = null; translation a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("TranslationManager a0 = null; Translator a1 = null; TranslationSession a2 = null; ContentCaptureManager a3 = null; capture a4 = null; translation a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-capture", "lang", "</div", "<script", "</script"),
            keywords("<div data-capture=\"app\" lang=\"en\"></div><script>const a = capture;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-capture=\"app\" lang=\"en\"></div><script>const a = capture;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-capture", "lang", "</div", "<script", "</script"),
            keywords("<div data-capture=\"app\" lang=\"en\"></div><script>const a = capture;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-capture=\"app\" lang=\"en\"></div><script>const a = capture;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = ContentCaptureManager\nb = TranslationManager\nc = Translator\nd = TranslationSession\ne = capture\nf = translate\ng = translation\nh = Tk\ni = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ContentCaptureManager\nb = TranslationManager\nc = Translator\nd = TranslationSession\ne = capture\nf = translate\ng = translation\nh = Tk\ni = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = ContentCaptureManager\nb = TranslationManager\nc = Translator\nd = TranslationSession\ne = capture\nf = translate\ng = translation\nh = Tk\ni = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ContentCaptureManager\nb = TranslationManager\nc = Translator\nd = TranslationSession\ne = capture\nf = translate\ng = translation\nh = Tk\ni = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: ContentCaptureManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: ContentCaptureManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 380\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 380\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 380\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 380\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = ContentCaptureManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ContentCaptureManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 380; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 380; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 380\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 380\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 380\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 380\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 380; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 380; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 380; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 380; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: ContentCaptureManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: ContentCaptureManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 380\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 380\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 380\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 380\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = ContentCaptureManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ContentCaptureManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 380; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 380; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 380\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 380\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 380\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 380\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 380; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 380; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 380; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 380; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("ContentCaptureManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("ContentCaptureManager true", SyntaxLanguage.PLAIN)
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
            keywords("ContentCaptureManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("ContentCaptureManager true", SyntaxLanguage.PLAIN)
        )
    }
}
