package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageTextClassifierTest: textclassifier audit tests
 * in v0.1.389 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class). */
class SyntaxLanguageTextClassifierTest {

    @Test
    fun textclassifier389KotlinJavaScala() {
        // v0.1.389 textclassifier audit: Kotlin TextClassifier and TextClassificationManager, Java TextClassifier, Scala TextClassifier, getLocale dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "TextClassifier", "val", "TextClassificationManager", "val", "TextClassification", "val", "TextSelection", "val", "TextLinks", "val", "TextLanguage", "val", "TextClassificationContext", "val", "TextClassificationSessionId", "val", "TextClassifierEvent", "val", "ConversationAction", "val", "ConversationActions", "val", "SelectionEvent", "val", "EntityConfig", "val", "TextLink", "val", "TextLinkSpan", "val", "ConversationActionsEvent", "val", "LanguageDetectionEvent", "val", "TextLinkifyEvent", "val", "TextSelectionEvent", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: TextClassifier = x; val a1: TextClassificationManager = x; val a2: TextClassification = x; val a3: TextSelection = x; val a4: TextLinks = x; val a5: TextLanguage = x; val a6: TextClassificationContext = x; val a7: TextClassificationSessionId = x; val a8: TextClassifierEvent = x; val a9: ConversationAction = x; val a10: ConversationActions = x; val a11: SelectionEvent = x; val a12: EntityConfig = x; val a13: TextLink = x; val a14: TextLinkSpan = x; val a15: ConversationActionsEvent = x; val a16: LanguageDetectionEvent = x; val a17: TextLinkifyEvent = x; val a18: TextSelectionEvent = x; val a19: text = x; val a20: language = x; val a21: android = x; val a22: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: TextClassifier = x; val a1: TextClassificationManager = x; val a2: TextClassification = x; val a3: TextSelection = x; val a4: TextLinks = x; val a5: TextLanguage = x; val a6: TextClassificationContext = x; val a7: TextClassificationSessionId = x; val a8: TextClassifierEvent = x; val a9: ConversationAction = x; val a10: ConversationActions = x; val a11: SelectionEvent = x; val a12: EntityConfig = x; val a13: TextLink = x; val a14: TextLinkSpan = x; val a15: ConversationActionsEvent = x; val a16: LanguageDetectionEvent = x; val a17: TextLinkifyEvent = x; val a18: TextSelectionEvent = x; val a19: text = x; val a20: language = x; val a21: android = x; val a22: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "getTextClassifier", "val", "setTextClassifier", "val", "createTextClassificationSession", "val", "setTextClassificationSessionFactory", "val", "classifyText", "val", "suggestSelection", "val", "generateLinks", "val", "detectLanguage", "val", "suggestConversationActions", "val", "onSelectionEvent", "val", "onTextClassifierEvent", "val", "getMaxGenerateLinksTextLength", "val", "isDestroyed", "val", "getEntityCount", "val", "getEntity", "val", "getConfidenceScore", "val", "getSelectionStartIndex", "val", "getSelectionEndIndex", "val", "getTextClassification", "val", "getLocaleHypothesisCount", "val", "getLocale", "val", "getConversationActions", "val", "getTextReply", "val", "setTextReply", "val", "setEntityType", "val", "setIncludedEntityTypes", "val", "setExcludedEntityTypes", "val", "setShouldIncludeTypesFromTextClassifier", "val", "setDefaultLocales", "val", "setReferenceTime", "val", "setIncludeTextClassification", "val", "setMaxSuggestions", "val", "EXTRA_CLASSIFICATION_TIMEOUT_MS", "val", "EXTRA_FROM_TEXT_CLASSIFIER", "val", "EXTRA_OTP_TRUSTED_PACKAGES", "val", "EXTRA_TEXT_ORIGIN_PACKAGE", "val", "HINT_TEXT_IS_EDITABLE", "val", "HINT_TEXT_IS_NOT_EDITABLE", "val", "TIMEOUT_NO_TIMEOUT", "val", "TYPE_ADDRESS", "val", "TYPE_DATE_TIME", "val", "TYPE_EMAIL", "val", "TYPE_FLIGHT_NUMBER", "val", "TYPE_OTP", "val", "TYPE_PHONE", "val", "TYPE_SMS_RETRIEVER_OTP", "val", "TYPE_SMS_WEB_OTP", "val", "TYPE_URL", "val", "WIDGET_TYPE_CLIPBOARD", "val", "WIDGET_TYPE_CUSTOM_EDITTEXT", "val", "WIDGET_TYPE_CUSTOM_TEXTVIEW", "val", "WIDGET_TYPE_CUSTOM_UNSELECTABLE_TEXTVIEW", "val", "WIDGET_TYPE_EDITTEXT", "val", "WIDGET_TYPE_EDIT_WEBVIEW", "val", "WIDGET_TYPE_NOTIFICATION", "val", "WIDGET_TYPE_TEXTVIEW", "val", "WIDGET_TYPE_UNSELECTABLE_TEXTVIEW", "val", "WIDGET_TYPE_WEBVIEW", "val", "TYPE_TEXT_REPLY", "val", "TYPE_OPEN_URL", "val", "TYPE_SEND_SMS", "val", "TYPE_SEND_EMAIL", "val", "TYPE_CALL_PHONE", "val", "TYPE_VIEW_CALENDAR", "val", "TYPE_VIEW_MAP", "val", "TYPE_TRACK_FLIGHT", "val", "TYPE_CREATE_REMINDER", "val", "TYPE_SHARE_LOCATION", "val", "CATEGORY_CONVERSATION_ACTIONS", "val", "CATEGORY_LANGUAGE_DETECTION", "val", "CATEGORY_LINKIFY", "val", "CATEGORY_SELECTION", "val", "TYPE_ACTIONS_GENERATED", "val", "TYPE_ACTIONS_SHOWN", "val", "TYPE_AUTO_SELECTION", "val", "TYPE_COPY_ACTION", "val", "TYPE_CUT_ACTION", "val", "TYPE_LINKS_GENERATED", "val", "TYPE_LINK_CLICKED", "val", "TYPE_MANUAL_REPLY", "val", "TYPE_OTHER_ACTION", "val", "TYPE_OVERTYPE", "val", "TYPE_PASTE_ACTION", "val", "TYPE_SELECTION_RESET", "val", "TYPE_SELECTION_STARTED", "val", "TEXT_CLASSIFICATION_SERVICE", "val", "val", "val", "getText", "val", "val", "val", "val", "val", "getActions", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: getTextClassifier = x; val a1: setTextClassifier = x; val a2: createTextClassificationSession = x; val a3: setTextClassificationSessionFactory = x; val a4: classifyText = x; val a5: suggestSelection = x; val a6: generateLinks = x; val a7: detectLanguage = x; val a8: suggestConversationActions = x; val a9: onSelectionEvent = x; val a10: onTextClassifierEvent = x; val a11: getMaxGenerateLinksTextLength = x; val a12: isDestroyed = x; val a13: getEntityCount = x; val a14: getEntity = x; val a15: getConfidenceScore = x; val a16: getSelectionStartIndex = x; val a17: getSelectionEndIndex = x; val a18: getTextClassification = x; val a19: getLocaleHypothesisCount = x; val a20: getLocale = x; val a21: getConversationActions = x; val a22: getTextReply = x; val a23: setTextReply = x; val a24: setEntityType = x; val a25: setIncludedEntityTypes = x; val a26: setExcludedEntityTypes = x; val a27: setShouldIncludeTypesFromTextClassifier = x; val a28: setDefaultLocales = x; val a29: setReferenceTime = x; val a30: setIncludeTextClassification = x; val a31: setMaxSuggestions = x; val a32: EXTRA_CLASSIFICATION_TIMEOUT_MS = x; val a33: EXTRA_FROM_TEXT_CLASSIFIER = x; val a34: EXTRA_OTP_TRUSTED_PACKAGES = x; val a35: EXTRA_TEXT_ORIGIN_PACKAGE = x; val a36: HINT_TEXT_IS_EDITABLE = x; val a37: HINT_TEXT_IS_NOT_EDITABLE = x; val a38: TIMEOUT_NO_TIMEOUT = x; val a39: TYPE_ADDRESS = x; val a40: TYPE_DATE_TIME = x; val a41: TYPE_EMAIL = x; val a42: TYPE_FLIGHT_NUMBER = x; val a43: TYPE_OTP = x; val a44: TYPE_PHONE = x; val a45: TYPE_SMS_RETRIEVER_OTP = x; val a46: TYPE_SMS_WEB_OTP = x; val a47: TYPE_URL = x; val a48: WIDGET_TYPE_CLIPBOARD = x; val a49: WIDGET_TYPE_CUSTOM_EDITTEXT = x; val a50: WIDGET_TYPE_CUSTOM_TEXTVIEW = x; val a51: WIDGET_TYPE_CUSTOM_UNSELECTABLE_TEXTVIEW = x; val a52: WIDGET_TYPE_EDITTEXT = x; val a53: WIDGET_TYPE_EDIT_WEBVIEW = x; val a54: WIDGET_TYPE_NOTIFICATION = x; val a55: WIDGET_TYPE_TEXTVIEW = x; val a56: WIDGET_TYPE_UNSELECTABLE_TEXTVIEW = x; val a57: WIDGET_TYPE_WEBVIEW = x; val a58: TYPE_TEXT_REPLY = x; val a59: TYPE_OPEN_URL = x; val a60: TYPE_SEND_SMS = x; val a61: TYPE_SEND_EMAIL = x; val a62: TYPE_CALL_PHONE = x; val a63: TYPE_VIEW_CALENDAR = x; val a64: TYPE_VIEW_MAP = x; val a65: TYPE_TRACK_FLIGHT = x; val a66: TYPE_CREATE_REMINDER = x; val a67: TYPE_SHARE_LOCATION = x; val a68: CATEGORY_CONVERSATION_ACTIONS = x; val a69: CATEGORY_LANGUAGE_DETECTION = x; val a70: CATEGORY_LINKIFY = x; val a71: CATEGORY_SELECTION = x; val a72: TYPE_ACTIONS_GENERATED = x; val a73: TYPE_ACTIONS_SHOWN = x; val a74: TYPE_AUTO_SELECTION = x; val a75: TYPE_COPY_ACTION = x; val a76: TYPE_CUT_ACTION = x; val a77: TYPE_LINKS_GENERATED = x; val a78: TYPE_LINK_CLICKED = x; val a79: TYPE_MANUAL_REPLY = x; val a80: TYPE_OTHER_ACTION = x; val a81: TYPE_OVERTYPE = x; val a82: TYPE_PASTE_ACTION = x; val a83: TYPE_SELECTION_RESET = x; val a84: TYPE_SELECTION_STARTED = x; val a85: TEXT_CLASSIFICATION_SERVICE = x; val a86: text = x; val a87: language = x; val a88: getText = x; val a89: getId = x; val a90: getExtras = x; val a91: getLabel = x; val a92: getIntent = x; val a93: getActions = x; val a94: builder = x; val a95: build = x; val a96: create = x; val a97: destroy = x; val a98: reset = x; val a99: apply = x; val a100: getStart = x; val a101: getEnd = x; val a102: TYPE_DATE = x; val a103: TYPE_OTHER = x; val a104: TYPE_UNKNOWN = x; val a105: WIDGET_TYPE_UNKNOWN = x; val a106: NO_OP = x; val a107: android = x; val a108: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: getTextClassifier = x; val a1: setTextClassifier = x; val a2: createTextClassificationSession = x; val a3: setTextClassificationSessionFactory = x; val a4: classifyText = x; val a5: suggestSelection = x; val a6: generateLinks = x; val a7: detectLanguage = x; val a8: suggestConversationActions = x; val a9: onSelectionEvent = x; val a10: onTextClassifierEvent = x; val a11: getMaxGenerateLinksTextLength = x; val a12: isDestroyed = x; val a13: getEntityCount = x; val a14: getEntity = x; val a15: getConfidenceScore = x; val a16: getSelectionStartIndex = x; val a17: getSelectionEndIndex = x; val a18: getTextClassification = x; val a19: getLocaleHypothesisCount = x; val a20: getLocale = x; val a21: getConversationActions = x; val a22: getTextReply = x; val a23: setTextReply = x; val a24: setEntityType = x; val a25: setIncludedEntityTypes = x; val a26: setExcludedEntityTypes = x; val a27: setShouldIncludeTypesFromTextClassifier = x; val a28: setDefaultLocales = x; val a29: setReferenceTime = x; val a30: setIncludeTextClassification = x; val a31: setMaxSuggestions = x; val a32: EXTRA_CLASSIFICATION_TIMEOUT_MS = x; val a33: EXTRA_FROM_TEXT_CLASSIFIER = x; val a34: EXTRA_OTP_TRUSTED_PACKAGES = x; val a35: EXTRA_TEXT_ORIGIN_PACKAGE = x; val a36: HINT_TEXT_IS_EDITABLE = x; val a37: HINT_TEXT_IS_NOT_EDITABLE = x; val a38: TIMEOUT_NO_TIMEOUT = x; val a39: TYPE_ADDRESS = x; val a40: TYPE_DATE_TIME = x; val a41: TYPE_EMAIL = x; val a42: TYPE_FLIGHT_NUMBER = x; val a43: TYPE_OTP = x; val a44: TYPE_PHONE = x; val a45: TYPE_SMS_RETRIEVER_OTP = x; val a46: TYPE_SMS_WEB_OTP = x; val a47: TYPE_URL = x; val a48: WIDGET_TYPE_CLIPBOARD = x; val a49: WIDGET_TYPE_CUSTOM_EDITTEXT = x; val a50: WIDGET_TYPE_CUSTOM_TEXTVIEW = x; val a51: WIDGET_TYPE_CUSTOM_UNSELECTABLE_TEXTVIEW = x; val a52: WIDGET_TYPE_EDITTEXT = x; val a53: WIDGET_TYPE_EDIT_WEBVIEW = x; val a54: WIDGET_TYPE_NOTIFICATION = x; val a55: WIDGET_TYPE_TEXTVIEW = x; val a56: WIDGET_TYPE_UNSELECTABLE_TEXTVIEW = x; val a57: WIDGET_TYPE_WEBVIEW = x; val a58: TYPE_TEXT_REPLY = x; val a59: TYPE_OPEN_URL = x; val a60: TYPE_SEND_SMS = x; val a61: TYPE_SEND_EMAIL = x; val a62: TYPE_CALL_PHONE = x; val a63: TYPE_VIEW_CALENDAR = x; val a64: TYPE_VIEW_MAP = x; val a65: TYPE_TRACK_FLIGHT = x; val a66: TYPE_CREATE_REMINDER = x; val a67: TYPE_SHARE_LOCATION = x; val a68: CATEGORY_CONVERSATION_ACTIONS = x; val a69: CATEGORY_LANGUAGE_DETECTION = x; val a70: CATEGORY_LINKIFY = x; val a71: CATEGORY_SELECTION = x; val a72: TYPE_ACTIONS_GENERATED = x; val a73: TYPE_ACTIONS_SHOWN = x; val a74: TYPE_AUTO_SELECTION = x; val a75: TYPE_COPY_ACTION = x; val a76: TYPE_CUT_ACTION = x; val a77: TYPE_LINKS_GENERATED = x; val a78: TYPE_LINK_CLICKED = x; val a79: TYPE_MANUAL_REPLY = x; val a80: TYPE_OTHER_ACTION = x; val a81: TYPE_OVERTYPE = x; val a82: TYPE_PASTE_ACTION = x; val a83: TYPE_SELECTION_RESET = x; val a84: TYPE_SELECTION_STARTED = x; val a85: TEXT_CLASSIFICATION_SERVICE = x; val a86: text = x; val a87: language = x; val a88: getText = x; val a89: getId = x; val a90: getExtras = x; val a91: getLabel = x; val a92: getIntent = x; val a93: getActions = x; val a94: builder = x; val a95: build = x; val a96: create = x; val a97: destroy = x; val a98: reset = x; val a99: apply = x; val a100: getStart = x; val a101: getEnd = x; val a102: TYPE_DATE = x; val a103: TYPE_OTHER = x; val a104: TYPE_UNKNOWN = x; val a105: WIDGET_TYPE_UNKNOWN = x; val a106: NO_OP = x; val a107: android = x; val a108: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("TextClassifier", "null", "TextClassificationManager", "null", "TextClassification", "null", "TextSelection", "null", "TextLinks", "null", "TextLanguage", "null", "TextClassificationContext", "null", "TextClassificationSessionId", "null", "TextClassifierEvent", "null", "ConversationAction", "null", "ConversationActions", "null", "SelectionEvent", "null", "EntityConfig", "null", "TextLink", "null", "TextLinkSpan", "null", "ConversationActionsEvent", "null", "LanguageDetectionEvent", "null", "TextLinkifyEvent", "null", "TextSelectionEvent", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("TextClassifier a0 = null; TextClassificationManager a1 = null; TextClassification a2 = null; TextSelection a3 = null; TextLinks a4 = null; TextLanguage a5 = null; TextClassificationContext a6 = null; TextClassificationSessionId a7 = null; TextClassifierEvent a8 = null; ConversationAction a9 = null; ConversationActions a10 = null; SelectionEvent a11 = null; EntityConfig a12 = null; TextLink a13 = null; TextLinkSpan a14 = null; ConversationActionsEvent a15 = null; LanguageDetectionEvent a16 = null; TextLinkifyEvent a17 = null; TextSelectionEvent a18 = null; text a19 = null; language a20 = null; android a21 = null; androidx a22 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("TextClassifier a0 = null; TextClassificationManager a1 = null; TextClassification a2 = null; TextSelection a3 = null; TextLinks a4 = null; TextLanguage a5 = null; TextClassificationContext a6 = null; TextClassificationSessionId a7 = null; TextClassifierEvent a8 = null; ConversationAction a9 = null; ConversationActions a10 = null; SelectionEvent a11 = null; EntityConfig a12 = null; TextLink a13 = null; TextLinkSpan a14 = null; ConversationActionsEvent a15 = null; LanguageDetectionEvent a16 = null; TextLinkifyEvent a17 = null; TextSelectionEvent a18 = null; text a19 = null; language a20 = null; android a21 = null; androidx a22 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("getTextClassifier", "null", "setTextClassifier", "null", "createTextClassificationSession", "null", "setTextClassificationSessionFactory", "null", "classifyText", "null", "suggestSelection", "null", "generateLinks", "null", "detectLanguage", "null", "suggestConversationActions", "null", "onSelectionEvent", "null", "onTextClassifierEvent", "null", "getMaxGenerateLinksTextLength", "null", "isDestroyed", "null", "getEntityCount", "null", "getEntity", "null", "getConfidenceScore", "null", "getSelectionStartIndex", "null", "getSelectionEndIndex", "null", "getTextClassification", "null", "getLocaleHypothesisCount", "null", "getLocale", "null", "getConversationActions", "null", "getTextReply", "null", "setTextReply", "null", "setEntityType", "null", "setIncludedEntityTypes", "null", "setExcludedEntityTypes", "null", "setShouldIncludeTypesFromTextClassifier", "null", "setDefaultLocales", "null", "setReferenceTime", "null", "setIncludeTextClassification", "null", "setMaxSuggestions", "null", "EXTRA_CLASSIFICATION_TIMEOUT_MS", "null", "EXTRA_FROM_TEXT_CLASSIFIER", "null", "EXTRA_OTP_TRUSTED_PACKAGES", "null", "EXTRA_TEXT_ORIGIN_PACKAGE", "null", "HINT_TEXT_IS_EDITABLE", "null", "HINT_TEXT_IS_NOT_EDITABLE", "null", "TIMEOUT_NO_TIMEOUT", "null", "TYPE_ADDRESS", "null", "TYPE_DATE_TIME", "null", "TYPE_EMAIL", "null", "TYPE_FLIGHT_NUMBER", "null", "TYPE_OTP", "null", "TYPE_PHONE", "null", "TYPE_SMS_RETRIEVER_OTP", "null", "TYPE_SMS_WEB_OTP", "null", "TYPE_URL", "null", "WIDGET_TYPE_CLIPBOARD", "null", "WIDGET_TYPE_CUSTOM_EDITTEXT", "null", "WIDGET_TYPE_CUSTOM_TEXTVIEW", "null", "WIDGET_TYPE_CUSTOM_UNSELECTABLE_TEXTVIEW", "null", "WIDGET_TYPE_EDITTEXT", "null", "WIDGET_TYPE_EDIT_WEBVIEW", "null", "WIDGET_TYPE_NOTIFICATION", "null", "WIDGET_TYPE_TEXTVIEW", "null", "WIDGET_TYPE_UNSELECTABLE_TEXTVIEW", "null", "WIDGET_TYPE_WEBVIEW", "null", "TYPE_TEXT_REPLY", "null", "TYPE_OPEN_URL", "null", "TYPE_SEND_SMS", "null", "TYPE_SEND_EMAIL", "null", "TYPE_CALL_PHONE", "null", "TYPE_VIEW_CALENDAR", "null", "TYPE_VIEW_MAP", "null", "TYPE_TRACK_FLIGHT", "null", "TYPE_CREATE_REMINDER", "null", "TYPE_SHARE_LOCATION", "null", "CATEGORY_CONVERSATION_ACTIONS", "null", "CATEGORY_LANGUAGE_DETECTION", "null", "CATEGORY_LINKIFY", "null", "CATEGORY_SELECTION", "null", "TYPE_ACTIONS_GENERATED", "null", "TYPE_ACTIONS_SHOWN", "null", "TYPE_AUTO_SELECTION", "null", "TYPE_COPY_ACTION", "null", "TYPE_CUT_ACTION", "null", "TYPE_LINKS_GENERATED", "null", "TYPE_LINK_CLICKED", "null", "TYPE_MANUAL_REPLY", "null", "TYPE_OTHER_ACTION", "null", "TYPE_OVERTYPE", "null", "TYPE_PASTE_ACTION", "null", "TYPE_SELECTION_RESET", "null", "TYPE_SELECTION_STARTED", "null", "TEXT_CLASSIFICATION_SERVICE", "null", "null", "null", "getText", "null", "null", "null", "null", "null", "getActions", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("getTextClassifier a0 = null; setTextClassifier a1 = null; createTextClassificationSession a2 = null; setTextClassificationSessionFactory a3 = null; classifyText a4 = null; suggestSelection a5 = null; generateLinks a6 = null; detectLanguage a7 = null; suggestConversationActions a8 = null; onSelectionEvent a9 = null; onTextClassifierEvent a10 = null; getMaxGenerateLinksTextLength a11 = null; isDestroyed a12 = null; getEntityCount a13 = null; getEntity a14 = null; getConfidenceScore a15 = null; getSelectionStartIndex a16 = null; getSelectionEndIndex a17 = null; getTextClassification a18 = null; getLocaleHypothesisCount a19 = null; getLocale a20 = null; getConversationActions a21 = null; getTextReply a22 = null; setTextReply a23 = null; setEntityType a24 = null; setIncludedEntityTypes a25 = null; setExcludedEntityTypes a26 = null; setShouldIncludeTypesFromTextClassifier a27 = null; setDefaultLocales a28 = null; setReferenceTime a29 = null; setIncludeTextClassification a30 = null; setMaxSuggestions a31 = null; EXTRA_CLASSIFICATION_TIMEOUT_MS a32 = null; EXTRA_FROM_TEXT_CLASSIFIER a33 = null; EXTRA_OTP_TRUSTED_PACKAGES a34 = null; EXTRA_TEXT_ORIGIN_PACKAGE a35 = null; HINT_TEXT_IS_EDITABLE a36 = null; HINT_TEXT_IS_NOT_EDITABLE a37 = null; TIMEOUT_NO_TIMEOUT a38 = null; TYPE_ADDRESS a39 = null; TYPE_DATE_TIME a40 = null; TYPE_EMAIL a41 = null; TYPE_FLIGHT_NUMBER a42 = null; TYPE_OTP a43 = null; TYPE_PHONE a44 = null; TYPE_SMS_RETRIEVER_OTP a45 = null; TYPE_SMS_WEB_OTP a46 = null; TYPE_URL a47 = null; WIDGET_TYPE_CLIPBOARD a48 = null; WIDGET_TYPE_CUSTOM_EDITTEXT a49 = null; WIDGET_TYPE_CUSTOM_TEXTVIEW a50 = null; WIDGET_TYPE_CUSTOM_UNSELECTABLE_TEXTVIEW a51 = null; WIDGET_TYPE_EDITTEXT a52 = null; WIDGET_TYPE_EDIT_WEBVIEW a53 = null; WIDGET_TYPE_NOTIFICATION a54 = null; WIDGET_TYPE_TEXTVIEW a55 = null; WIDGET_TYPE_UNSELECTABLE_TEXTVIEW a56 = null; WIDGET_TYPE_WEBVIEW a57 = null; TYPE_TEXT_REPLY a58 = null; TYPE_OPEN_URL a59 = null; TYPE_SEND_SMS a60 = null; TYPE_SEND_EMAIL a61 = null; TYPE_CALL_PHONE a62 = null; TYPE_VIEW_CALENDAR a63 = null; TYPE_VIEW_MAP a64 = null; TYPE_TRACK_FLIGHT a65 = null; TYPE_CREATE_REMINDER a66 = null; TYPE_SHARE_LOCATION a67 = null; CATEGORY_CONVERSATION_ACTIONS a68 = null; CATEGORY_LANGUAGE_DETECTION a69 = null; CATEGORY_LINKIFY a70 = null; CATEGORY_SELECTION a71 = null; TYPE_ACTIONS_GENERATED a72 = null; TYPE_ACTIONS_SHOWN a73 = null; TYPE_AUTO_SELECTION a74 = null; TYPE_COPY_ACTION a75 = null; TYPE_CUT_ACTION a76 = null; TYPE_LINKS_GENERATED a77 = null; TYPE_LINK_CLICKED a78 = null; TYPE_MANUAL_REPLY a79 = null; TYPE_OTHER_ACTION a80 = null; TYPE_OVERTYPE a81 = null; TYPE_PASTE_ACTION a82 = null; TYPE_SELECTION_RESET a83 = null; TYPE_SELECTION_STARTED a84 = null; TEXT_CLASSIFICATION_SERVICE a85 = null; text a86 = null; language a87 = null; getText a88 = null; getId a89 = null; getExtras a90 = null; getLabel a91 = null; getIntent a92 = null; getActions a93 = null; builder a94 = null; build a95 = null; create a96 = null; destroy a97 = null; reset a98 = null; apply a99 = null; getStart a100 = null; getEnd a101 = null; TYPE_DATE a102 = null; TYPE_OTHER a103 = null; TYPE_UNKNOWN a104 = null; WIDGET_TYPE_UNKNOWN a105 = null; NO_OP a106 = null; android a107 = null; androidx a108 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("getTextClassifier a0 = null; setTextClassifier a1 = null; createTextClassificationSession a2 = null; setTextClassificationSessionFactory a3 = null; classifyText a4 = null; suggestSelection a5 = null; generateLinks a6 = null; detectLanguage a7 = null; suggestConversationActions a8 = null; onSelectionEvent a9 = null; onTextClassifierEvent a10 = null; getMaxGenerateLinksTextLength a11 = null; isDestroyed a12 = null; getEntityCount a13 = null; getEntity a14 = null; getConfidenceScore a15 = null; getSelectionStartIndex a16 = null; getSelectionEndIndex a17 = null; getTextClassification a18 = null; getLocaleHypothesisCount a19 = null; getLocale a20 = null; getConversationActions a21 = null; getTextReply a22 = null; setTextReply a23 = null; setEntityType a24 = null; setIncludedEntityTypes a25 = null; setExcludedEntityTypes a26 = null; setShouldIncludeTypesFromTextClassifier a27 = null; setDefaultLocales a28 = null; setReferenceTime a29 = null; setIncludeTextClassification a30 = null; setMaxSuggestions a31 = null; EXTRA_CLASSIFICATION_TIMEOUT_MS a32 = null; EXTRA_FROM_TEXT_CLASSIFIER a33 = null; EXTRA_OTP_TRUSTED_PACKAGES a34 = null; EXTRA_TEXT_ORIGIN_PACKAGE a35 = null; HINT_TEXT_IS_EDITABLE a36 = null; HINT_TEXT_IS_NOT_EDITABLE a37 = null; TIMEOUT_NO_TIMEOUT a38 = null; TYPE_ADDRESS a39 = null; TYPE_DATE_TIME a40 = null; TYPE_EMAIL a41 = null; TYPE_FLIGHT_NUMBER a42 = null; TYPE_OTP a43 = null; TYPE_PHONE a44 = null; TYPE_SMS_RETRIEVER_OTP a45 = null; TYPE_SMS_WEB_OTP a46 = null; TYPE_URL a47 = null; WIDGET_TYPE_CLIPBOARD a48 = null; WIDGET_TYPE_CUSTOM_EDITTEXT a49 = null; WIDGET_TYPE_CUSTOM_TEXTVIEW a50 = null; WIDGET_TYPE_CUSTOM_UNSELECTABLE_TEXTVIEW a51 = null; WIDGET_TYPE_EDITTEXT a52 = null; WIDGET_TYPE_EDIT_WEBVIEW a53 = null; WIDGET_TYPE_NOTIFICATION a54 = null; WIDGET_TYPE_TEXTVIEW a55 = null; WIDGET_TYPE_UNSELECTABLE_TEXTVIEW a56 = null; WIDGET_TYPE_WEBVIEW a57 = null; TYPE_TEXT_REPLY a58 = null; TYPE_OPEN_URL a59 = null; TYPE_SEND_SMS a60 = null; TYPE_SEND_EMAIL a61 = null; TYPE_CALL_PHONE a62 = null; TYPE_VIEW_CALENDAR a63 = null; TYPE_VIEW_MAP a64 = null; TYPE_TRACK_FLIGHT a65 = null; TYPE_CREATE_REMINDER a66 = null; TYPE_SHARE_LOCATION a67 = null; CATEGORY_CONVERSATION_ACTIONS a68 = null; CATEGORY_LANGUAGE_DETECTION a69 = null; CATEGORY_LINKIFY a70 = null; CATEGORY_SELECTION a71 = null; TYPE_ACTIONS_GENERATED a72 = null; TYPE_ACTIONS_SHOWN a73 = null; TYPE_AUTO_SELECTION a74 = null; TYPE_COPY_ACTION a75 = null; TYPE_CUT_ACTION a76 = null; TYPE_LINKS_GENERATED a77 = null; TYPE_LINK_CLICKED a78 = null; TYPE_MANUAL_REPLY a79 = null; TYPE_OTHER_ACTION a80 = null; TYPE_OVERTYPE a81 = null; TYPE_PASTE_ACTION a82 = null; TYPE_SELECTION_RESET a83 = null; TYPE_SELECTION_STARTED a84 = null; TEXT_CLASSIFICATION_SERVICE a85 = null; text a86 = null; language a87 = null; getText a88 = null; getId a89 = null; getExtras a90 = null; getLabel a91 = null; getIntent a92 = null; getActions a93 = null; builder a94 = null; build a95 = null; create a96 = null; destroy a97 = null; reset a98 = null; apply a99 = null; getStart a100 = null; getEnd a101 = null; TYPE_DATE a102 = null; TYPE_OTHER a103 = null; TYPE_UNKNOWN a104 = null; WIDGET_TYPE_UNKNOWN a105 = null; NO_OP a106 = null; android a107 = null; androidx a108 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "TextClassifier", "null", "val", "TextClassificationManager", "null", "val", "TextClassification", "null", "val", "TextSelection", "null", "val", "TextLinks", "null", "val", "TextLanguage", "null", "val", "TextClassificationContext", "null", "val", "TextClassificationSessionId", "null", "val", "TextClassifierEvent", "null", "val", "ConversationAction", "null", "val", "ConversationActions", "null", "val", "SelectionEvent", "null", "val", "EntityConfig", "null", "val", "TextLink", "null", "val", "TextLinkSpan", "null", "val", "ConversationActionsEvent", "null", "val", "LanguageDetectionEvent", "null", "val", "TextLinkifyEvent", "null", "val", "TextSelectionEvent", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: TextClassifier = null; val a1: TextClassificationManager = null; val a2: TextClassification = null; val a3: TextSelection = null; val a4: TextLinks = null; val a5: TextLanguage = null; val a6: TextClassificationContext = null; val a7: TextClassificationSessionId = null; val a8: TextClassifierEvent = null; val a9: ConversationAction = null; val a10: ConversationActions = null; val a11: SelectionEvent = null; val a12: EntityConfig = null; val a13: TextLink = null; val a14: TextLinkSpan = null; val a15: ConversationActionsEvent = null; val a16: LanguageDetectionEvent = null; val a17: TextLinkifyEvent = null; val a18: TextSelectionEvent = null; val a19: text = null; val a20: language = null; val a21: android = null; val a22: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: TextClassifier = null; val a1: TextClassificationManager = null; val a2: TextClassification = null; val a3: TextSelection = null; val a4: TextLinks = null; val a5: TextLanguage = null; val a6: TextClassificationContext = null; val a7: TextClassificationSessionId = null; val a8: TextClassifierEvent = null; val a9: ConversationAction = null; val a10: ConversationActions = null; val a11: SelectionEvent = null; val a12: EntityConfig = null; val a13: TextLink = null; val a14: TextLinkSpan = null; val a15: ConversationActionsEvent = null; val a16: LanguageDetectionEvent = null; val a17: TextLinkifyEvent = null; val a18: TextSelectionEvent = null; val a19: text = null; val a20: language = null; val a21: android = null; val a22: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "getTextClassifier", "null", "val", "setTextClassifier", "null", "val", "createTextClassificationSession", "null", "val", "setTextClassificationSessionFactory", "null", "val", "classifyText", "null", "val", "suggestSelection", "null", "val", "generateLinks", "null", "val", "detectLanguage", "null", "val", "suggestConversationActions", "null", "val", "onSelectionEvent", "null", "val", "onTextClassifierEvent", "null", "val", "getMaxGenerateLinksTextLength", "null", "val", "isDestroyed", "null", "val", "getEntityCount", "null", "val", "getEntity", "null", "val", "getConfidenceScore", "null", "val", "getSelectionStartIndex", "null", "val", "getSelectionEndIndex", "null", "val", "getTextClassification", "null", "val", "getLocaleHypothesisCount", "null", "val", "getLocale", "null", "val", "getConversationActions", "null", "val", "getTextReply", "null", "val", "setTextReply", "null", "val", "setEntityType", "null", "val", "setIncludedEntityTypes", "null", "val", "setExcludedEntityTypes", "null", "val", "setShouldIncludeTypesFromTextClassifier", "null", "val", "setDefaultLocales", "null", "val", "setReferenceTime", "null", "val", "setIncludeTextClassification", "null", "val", "setMaxSuggestions", "null", "val", "EXTRA_CLASSIFICATION_TIMEOUT_MS", "null", "val", "EXTRA_FROM_TEXT_CLASSIFIER", "null", "val", "EXTRA_OTP_TRUSTED_PACKAGES", "null", "val", "EXTRA_TEXT_ORIGIN_PACKAGE", "null", "val", "HINT_TEXT_IS_EDITABLE", "null", "val", "HINT_TEXT_IS_NOT_EDITABLE", "null", "val", "TIMEOUT_NO_TIMEOUT", "null", "val", "TYPE_ADDRESS", "null", "val", "TYPE_DATE_TIME", "null", "val", "TYPE_EMAIL", "null", "val", "TYPE_FLIGHT_NUMBER", "null", "val", "TYPE_OTP", "null", "val", "TYPE_PHONE", "null", "val", "TYPE_SMS_RETRIEVER_OTP", "null", "val", "TYPE_SMS_WEB_OTP", "null", "val", "TYPE_URL", "null", "val", "WIDGET_TYPE_CLIPBOARD", "null", "val", "WIDGET_TYPE_CUSTOM_EDITTEXT", "null", "val", "WIDGET_TYPE_CUSTOM_TEXTVIEW", "null", "val", "WIDGET_TYPE_CUSTOM_UNSELECTABLE_TEXTVIEW", "null", "val", "WIDGET_TYPE_EDITTEXT", "null", "val", "WIDGET_TYPE_EDIT_WEBVIEW", "null", "val", "WIDGET_TYPE_NOTIFICATION", "null", "val", "WIDGET_TYPE_TEXTVIEW", "null", "val", "WIDGET_TYPE_UNSELECTABLE_TEXTVIEW", "null", "val", "WIDGET_TYPE_WEBVIEW", "null", "val", "TYPE_TEXT_REPLY", "null", "val", "TYPE_OPEN_URL", "null", "val", "TYPE_SEND_SMS", "null", "val", "TYPE_SEND_EMAIL", "null", "val", "TYPE_CALL_PHONE", "null", "val", "TYPE_VIEW_CALENDAR", "null", "val", "TYPE_VIEW_MAP", "null", "val", "TYPE_TRACK_FLIGHT", "null", "val", "TYPE_CREATE_REMINDER", "null", "val", "TYPE_SHARE_LOCATION", "null", "val", "CATEGORY_CONVERSATION_ACTIONS", "null", "val", "CATEGORY_LANGUAGE_DETECTION", "null", "val", "CATEGORY_LINKIFY", "null", "val", "CATEGORY_SELECTION", "null", "val", "TYPE_ACTIONS_GENERATED", "null", "val", "TYPE_ACTIONS_SHOWN", "null", "val", "TYPE_AUTO_SELECTION", "null", "val", "TYPE_COPY_ACTION", "null", "val", "TYPE_CUT_ACTION", "null", "val", "TYPE_LINKS_GENERATED", "null", "val", "TYPE_LINK_CLICKED", "null", "val", "TYPE_MANUAL_REPLY", "null", "val", "TYPE_OTHER_ACTION", "null", "val", "TYPE_OVERTYPE", "null", "val", "TYPE_PASTE_ACTION", "null", "val", "TYPE_SELECTION_RESET", "null", "val", "TYPE_SELECTION_STARTED", "null", "val", "TEXT_CLASSIFICATION_SERVICE", "null", "val", "null", "val", "null", "val", "getText", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "getActions", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: getTextClassifier = null; val a1: setTextClassifier = null; val a2: createTextClassificationSession = null; val a3: setTextClassificationSessionFactory = null; val a4: classifyText = null; val a5: suggestSelection = null; val a6: generateLinks = null; val a7: detectLanguage = null; val a8: suggestConversationActions = null; val a9: onSelectionEvent = null; val a10: onTextClassifierEvent = null; val a11: getMaxGenerateLinksTextLength = null; val a12: isDestroyed = null; val a13: getEntityCount = null; val a14: getEntity = null; val a15: getConfidenceScore = null; val a16: getSelectionStartIndex = null; val a17: getSelectionEndIndex = null; val a18: getTextClassification = null; val a19: getLocaleHypothesisCount = null; val a20: getLocale = null; val a21: getConversationActions = null; val a22: getTextReply = null; val a23: setTextReply = null; val a24: setEntityType = null; val a25: setIncludedEntityTypes = null; val a26: setExcludedEntityTypes = null; val a27: setShouldIncludeTypesFromTextClassifier = null; val a28: setDefaultLocales = null; val a29: setReferenceTime = null; val a30: setIncludeTextClassification = null; val a31: setMaxSuggestions = null; val a32: EXTRA_CLASSIFICATION_TIMEOUT_MS = null; val a33: EXTRA_FROM_TEXT_CLASSIFIER = null; val a34: EXTRA_OTP_TRUSTED_PACKAGES = null; val a35: EXTRA_TEXT_ORIGIN_PACKAGE = null; val a36: HINT_TEXT_IS_EDITABLE = null; val a37: HINT_TEXT_IS_NOT_EDITABLE = null; val a38: TIMEOUT_NO_TIMEOUT = null; val a39: TYPE_ADDRESS = null; val a40: TYPE_DATE_TIME = null; val a41: TYPE_EMAIL = null; val a42: TYPE_FLIGHT_NUMBER = null; val a43: TYPE_OTP = null; val a44: TYPE_PHONE = null; val a45: TYPE_SMS_RETRIEVER_OTP = null; val a46: TYPE_SMS_WEB_OTP = null; val a47: TYPE_URL = null; val a48: WIDGET_TYPE_CLIPBOARD = null; val a49: WIDGET_TYPE_CUSTOM_EDITTEXT = null; val a50: WIDGET_TYPE_CUSTOM_TEXTVIEW = null; val a51: WIDGET_TYPE_CUSTOM_UNSELECTABLE_TEXTVIEW = null; val a52: WIDGET_TYPE_EDITTEXT = null; val a53: WIDGET_TYPE_EDIT_WEBVIEW = null; val a54: WIDGET_TYPE_NOTIFICATION = null; val a55: WIDGET_TYPE_TEXTVIEW = null; val a56: WIDGET_TYPE_UNSELECTABLE_TEXTVIEW = null; val a57: WIDGET_TYPE_WEBVIEW = null; val a58: TYPE_TEXT_REPLY = null; val a59: TYPE_OPEN_URL = null; val a60: TYPE_SEND_SMS = null; val a61: TYPE_SEND_EMAIL = null; val a62: TYPE_CALL_PHONE = null; val a63: TYPE_VIEW_CALENDAR = null; val a64: TYPE_VIEW_MAP = null; val a65: TYPE_TRACK_FLIGHT = null; val a66: TYPE_CREATE_REMINDER = null; val a67: TYPE_SHARE_LOCATION = null; val a68: CATEGORY_CONVERSATION_ACTIONS = null; val a69: CATEGORY_LANGUAGE_DETECTION = null; val a70: CATEGORY_LINKIFY = null; val a71: CATEGORY_SELECTION = null; val a72: TYPE_ACTIONS_GENERATED = null; val a73: TYPE_ACTIONS_SHOWN = null; val a74: TYPE_AUTO_SELECTION = null; val a75: TYPE_COPY_ACTION = null; val a76: TYPE_CUT_ACTION = null; val a77: TYPE_LINKS_GENERATED = null; val a78: TYPE_LINK_CLICKED = null; val a79: TYPE_MANUAL_REPLY = null; val a80: TYPE_OTHER_ACTION = null; val a81: TYPE_OVERTYPE = null; val a82: TYPE_PASTE_ACTION = null; val a83: TYPE_SELECTION_RESET = null; val a84: TYPE_SELECTION_STARTED = null; val a85: TEXT_CLASSIFICATION_SERVICE = null; val a86: text = null; val a87: language = null; val a88: getText = null; val a89: getId = null; val a90: getExtras = null; val a91: getLabel = null; val a92: getIntent = null; val a93: getActions = null; val a94: builder = null; val a95: build = null; val a96: create = null; val a97: destroy = null; val a98: reset = null; val a99: apply = null; val a100: getStart = null; val a101: getEnd = null; val a102: TYPE_DATE = null; val a103: TYPE_OTHER = null; val a104: TYPE_UNKNOWN = null; val a105: WIDGET_TYPE_UNKNOWN = null; val a106: NO_OP = null; val a107: android = null; val a108: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: getTextClassifier = null; val a1: setTextClassifier = null; val a2: createTextClassificationSession = null; val a3: setTextClassificationSessionFactory = null; val a4: classifyText = null; val a5: suggestSelection = null; val a6: generateLinks = null; val a7: detectLanguage = null; val a8: suggestConversationActions = null; val a9: onSelectionEvent = null; val a10: onTextClassifierEvent = null; val a11: getMaxGenerateLinksTextLength = null; val a12: isDestroyed = null; val a13: getEntityCount = null; val a14: getEntity = null; val a15: getConfidenceScore = null; val a16: getSelectionStartIndex = null; val a17: getSelectionEndIndex = null; val a18: getTextClassification = null; val a19: getLocaleHypothesisCount = null; val a20: getLocale = null; val a21: getConversationActions = null; val a22: getTextReply = null; val a23: setTextReply = null; val a24: setEntityType = null; val a25: setIncludedEntityTypes = null; val a26: setExcludedEntityTypes = null; val a27: setShouldIncludeTypesFromTextClassifier = null; val a28: setDefaultLocales = null; val a29: setReferenceTime = null; val a30: setIncludeTextClassification = null; val a31: setMaxSuggestions = null; val a32: EXTRA_CLASSIFICATION_TIMEOUT_MS = null; val a33: EXTRA_FROM_TEXT_CLASSIFIER = null; val a34: EXTRA_OTP_TRUSTED_PACKAGES = null; val a35: EXTRA_TEXT_ORIGIN_PACKAGE = null; val a36: HINT_TEXT_IS_EDITABLE = null; val a37: HINT_TEXT_IS_NOT_EDITABLE = null; val a38: TIMEOUT_NO_TIMEOUT = null; val a39: TYPE_ADDRESS = null; val a40: TYPE_DATE_TIME = null; val a41: TYPE_EMAIL = null; val a42: TYPE_FLIGHT_NUMBER = null; val a43: TYPE_OTP = null; val a44: TYPE_PHONE = null; val a45: TYPE_SMS_RETRIEVER_OTP = null; val a46: TYPE_SMS_WEB_OTP = null; val a47: TYPE_URL = null; val a48: WIDGET_TYPE_CLIPBOARD = null; val a49: WIDGET_TYPE_CUSTOM_EDITTEXT = null; val a50: WIDGET_TYPE_CUSTOM_TEXTVIEW = null; val a51: WIDGET_TYPE_CUSTOM_UNSELECTABLE_TEXTVIEW = null; val a52: WIDGET_TYPE_EDITTEXT = null; val a53: WIDGET_TYPE_EDIT_WEBVIEW = null; val a54: WIDGET_TYPE_NOTIFICATION = null; val a55: WIDGET_TYPE_TEXTVIEW = null; val a56: WIDGET_TYPE_UNSELECTABLE_TEXTVIEW = null; val a57: WIDGET_TYPE_WEBVIEW = null; val a58: TYPE_TEXT_REPLY = null; val a59: TYPE_OPEN_URL = null; val a60: TYPE_SEND_SMS = null; val a61: TYPE_SEND_EMAIL = null; val a62: TYPE_CALL_PHONE = null; val a63: TYPE_VIEW_CALENDAR = null; val a64: TYPE_VIEW_MAP = null; val a65: TYPE_TRACK_FLIGHT = null; val a66: TYPE_CREATE_REMINDER = null; val a67: TYPE_SHARE_LOCATION = null; val a68: CATEGORY_CONVERSATION_ACTIONS = null; val a69: CATEGORY_LANGUAGE_DETECTION = null; val a70: CATEGORY_LINKIFY = null; val a71: CATEGORY_SELECTION = null; val a72: TYPE_ACTIONS_GENERATED = null; val a73: TYPE_ACTIONS_SHOWN = null; val a74: TYPE_AUTO_SELECTION = null; val a75: TYPE_COPY_ACTION = null; val a76: TYPE_CUT_ACTION = null; val a77: TYPE_LINKS_GENERATED = null; val a78: TYPE_LINK_CLICKED = null; val a79: TYPE_MANUAL_REPLY = null; val a80: TYPE_OTHER_ACTION = null; val a81: TYPE_OVERTYPE = null; val a82: TYPE_PASTE_ACTION = null; val a83: TYPE_SELECTION_RESET = null; val a84: TYPE_SELECTION_STARTED = null; val a85: TEXT_CLASSIFICATION_SERVICE = null; val a86: text = null; val a87: language = null; val a88: getText = null; val a89: getId = null; val a90: getExtras = null; val a91: getLabel = null; val a92: getIntent = null; val a93: getActions = null; val a94: builder = null; val a95: build = null; val a96: create = null; val a97: destroy = null; val a98: reset = null; val a99: apply = null; val a100: getStart = null; val a101: getEnd = null; val a102: TYPE_DATE = null; val a103: TYPE_OTHER = null; val a104: TYPE_UNKNOWN = null; val a105: WIDGET_TYPE_UNKNOWN = null; val a106: NO_OP = null; val a107: android = null; val a108: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun textclassifier389JsSwiftGroovyObjc() {
        // v0.1.389 textclassifier audit: JS window dyes as before and TextClassifier stays plain, Swift NLLanguageRecognizer dyes, Groovy TextClassifier dyes, ObjC NLTagger dyes.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = TextClassifier; const a1 = TextClassificationManager; const a2 = NLLanguageRecognizer; const a3 = NLTagger; const a4 = text; const a5 = language; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = TextClassifier; const a1 = TextClassificationManager; const a2 = NLLanguageRecognizer; const a3 = NLTagger; const a4 = text; const a5 = language; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = TextClassifier; const a1 = TextClassificationManager; const a2 = NLLanguageRecognizer; const a3 = NLTagger; const a4 = text; const a5 = language; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = TextClassifier; const a1 = TextClassificationManager; const a2 = NLLanguageRecognizer; const a3 = NLTagger; const a4 = text; const a5 = language; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: TextClassifier = x; let a1: TextClassificationManager = x; let a2: NLLanguageRecognizer = x; let a3: NLTagger = x; let a4: text = x; let a5: language = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: TextClassifier = x; let a1: TextClassificationManager = x; let a2: NLLanguageRecognizer = x; let a3: NLTagger = x; let a4: text = x; let a5: language = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: TextClassifier = x; let a1: TextClassificationManager = x; let a2: NLLanguageRecognizer = x; let a3: NLTagger = x; let a4: text = x; let a5: language = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: TextClassifier = x; let a1: TextClassificationManager = x; let a2: NLLanguageRecognizer = x; let a3: NLTagger = x; let a4: text = x; let a5: language = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "NLLanguageRecognizer", "var", "NLTagger", "var", "NLLanguage", "var", "NLTag", "var", "NLTagScheme", "var", "NLTokenizer", "var", "NLTokenUnit", "var", "NLEmbedding", "var", "NLModel", "var", "dominantLanguage", "var", "languageHypotheses", "var", "languageConstraints", "var", "languageHints", "var", "processString", "var", "enumerateTags", "var", "tagSchemes", "var", "availableTagSchemes", "var", "wordEmbedding", "var", "sentenceEmbedding", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: NLLanguageRecognizer = x; var a1: NLTagger = x; var a2: NLLanguage = x; var a3: NLTag = x; var a4: NLTagScheme = x; var a5: NLTokenizer = x; var a6: NLTokenUnit = x; var a7: NLEmbedding = x; var a8: NLModel = x; var a9: dominantLanguage = x; var a10: languageHypotheses = x; var a11: languageConstraints = x; var a12: languageHints = x; var a13: processString = x; var a14: enumerateTags = x; var a15: tagSchemes = x; var a16: availableTagSchemes = x; var a17: wordEmbedding = x; var a18: sentenceEmbedding = x; var a19: text = x; var a20: language = x; var a21: NaturalLanguage = x; var a22: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: NLLanguageRecognizer = x; var a1: NLTagger = x; var a2: NLLanguage = x; var a3: NLTag = x; var a4: NLTagScheme = x; var a5: NLTokenizer = x; var a6: NLTokenUnit = x; var a7: NLEmbedding = x; var a8: NLModel = x; var a9: dominantLanguage = x; var a10: languageHypotheses = x; var a11: languageConstraints = x; var a12: languageHints = x; var a13: processString = x; var a14: enumerateTags = x; var a15: tagSchemes = x; var a16: availableTagSchemes = x; var a17: wordEmbedding = x; var a18: sentenceEmbedding = x; var a19: text = x; var a20: language = x; var a21: NaturalLanguage = x; var a22: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "lexicalClass", "var", "nameType", "var", "nameTypeOrLexicalClass", "var", "lemma", "var", "sentimentScore", "var", "personalName", "var", "placeName", "var", "organizationName", "var", "var", "var", "var", "omitPunctuation", "var", "omitWhitespace", "var", "var", "var", "dominantLanguage", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: lexicalClass = x; var a1: nameType = x; var a2: nameTypeOrLexicalClass = x; var a3: lemma = x; var a4: sentimentScore = x; var a5: personalName = x; var a6: placeName = x; var a7: organizationName = x; var a8: noun = x; var a9: verb = x; var a10: adjective = x; var a11: omitPunctuation = x; var a12: omitWhitespace = x; var a13: setModels = x; var a14: tokens = x; var a15: dominantLanguage = x; var a16: text = x; var a17: language = x; var a18: NaturalLanguage = x; var a19: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: lexicalClass = x; var a1: nameType = x; var a2: nameTypeOrLexicalClass = x; var a3: lemma = x; var a4: sentimentScore = x; var a5: personalName = x; var a6: placeName = x; var a7: organizationName = x; var a8: noun = x; var a9: verb = x; var a10: adjective = x; var a11: omitPunctuation = x; var a12: omitWhitespace = x; var a13: setModels = x; var a14: tokens = x; var a15: dominantLanguage = x; var a16: text = x; var a17: language = x; var a18: NaturalLanguage = x; var a19: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("TextClassifier", "null", "TextClassificationManager", "null", "TextClassification", "null", "TextSelection", "null", "TextLinks", "null", "TextLanguage", "null", "TextClassificationContext", "null", "TextClassificationSessionId", "null", "TextClassifierEvent", "null", "ConversationAction", "null", "ConversationActions", "null", "SelectionEvent", "null", "EntityConfig", "null", "TextLink", "null", "TextLinkSpan", "null", "ConversationActionsEvent", "null", "LanguageDetectionEvent", "null", "TextLinkifyEvent", "null", "TextSelectionEvent", "null", "null", "null", "null", "null", "def", "true"),
            keywords("TextClassifier a0 = null; TextClassificationManager a1 = null; TextClassification a2 = null; TextSelection a3 = null; TextLinks a4 = null; TextLanguage a5 = null; TextClassificationContext a6 = null; TextClassificationSessionId a7 = null; TextClassifierEvent a8 = null; ConversationAction a9 = null; ConversationActions a10 = null; SelectionEvent a11 = null; EntityConfig a12 = null; TextLink a13 = null; TextLinkSpan a14 = null; ConversationActionsEvent a15 = null; LanguageDetectionEvent a16 = null; TextLinkifyEvent a17 = null; TextSelectionEvent a18 = null; text a19 = null; language a20 = null; android a21 = null; androidx a22 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("TextClassifier a0 = null; TextClassificationManager a1 = null; TextClassification a2 = null; TextSelection a3 = null; TextLinks a4 = null; TextLanguage a5 = null; TextClassificationContext a6 = null; TextClassificationSessionId a7 = null; TextClassifierEvent a8 = null; ConversationAction a9 = null; ConversationActions a10 = null; SelectionEvent a11 = null; EntityConfig a12 = null; TextLink a13 = null; TextLinkSpan a14 = null; ConversationActionsEvent a15 = null; LanguageDetectionEvent a16 = null; TextLinkifyEvent a17 = null; TextSelectionEvent a18 = null; text a19 = null; language a20 = null; android a21 = null; androidx a22 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("getTextClassifier", "null", "setTextClassifier", "null", "createTextClassificationSession", "null", "setTextClassificationSessionFactory", "null", "classifyText", "null", "suggestSelection", "null", "generateLinks", "null", "detectLanguage", "null", "suggestConversationActions", "null", "onSelectionEvent", "null", "onTextClassifierEvent", "null", "getMaxGenerateLinksTextLength", "null", "isDestroyed", "null", "getEntityCount", "null", "getEntity", "null", "getConfidenceScore", "null", "getSelectionStartIndex", "null", "getSelectionEndIndex", "null", "getTextClassification", "null", "getLocaleHypothesisCount", "null", "getLocale", "null", "getConversationActions", "null", "getTextReply", "null", "setTextReply", "null", "setEntityType", "null", "setIncludedEntityTypes", "null", "setExcludedEntityTypes", "null", "setShouldIncludeTypesFromTextClassifier", "null", "setDefaultLocales", "null", "setReferenceTime", "null", "setIncludeTextClassification", "null", "setMaxSuggestions", "null", "EXTRA_CLASSIFICATION_TIMEOUT_MS", "null", "EXTRA_FROM_TEXT_CLASSIFIER", "null", "EXTRA_OTP_TRUSTED_PACKAGES", "null", "EXTRA_TEXT_ORIGIN_PACKAGE", "null", "HINT_TEXT_IS_EDITABLE", "null", "HINT_TEXT_IS_NOT_EDITABLE", "null", "TIMEOUT_NO_TIMEOUT", "null", "TYPE_ADDRESS", "null", "TYPE_DATE_TIME", "null", "TYPE_EMAIL", "null", "TYPE_FLIGHT_NUMBER", "null", "TYPE_OTP", "null", "TYPE_PHONE", "null", "TYPE_SMS_RETRIEVER_OTP", "null", "TYPE_SMS_WEB_OTP", "null", "TYPE_URL", "null", "WIDGET_TYPE_CLIPBOARD", "null", "WIDGET_TYPE_CUSTOM_EDITTEXT", "null", "WIDGET_TYPE_CUSTOM_TEXTVIEW", "null", "WIDGET_TYPE_CUSTOM_UNSELECTABLE_TEXTVIEW", "null", "WIDGET_TYPE_EDITTEXT", "null", "WIDGET_TYPE_EDIT_WEBVIEW", "null", "WIDGET_TYPE_NOTIFICATION", "null", "WIDGET_TYPE_TEXTVIEW", "null", "WIDGET_TYPE_UNSELECTABLE_TEXTVIEW", "null", "WIDGET_TYPE_WEBVIEW", "null", "TYPE_TEXT_REPLY", "null", "TYPE_OPEN_URL", "null", "TYPE_SEND_SMS", "null", "TYPE_SEND_EMAIL", "null", "TYPE_CALL_PHONE", "null", "TYPE_VIEW_CALENDAR", "null", "TYPE_VIEW_MAP", "null", "TYPE_TRACK_FLIGHT", "null", "TYPE_CREATE_REMINDER", "null", "TYPE_SHARE_LOCATION", "null", "CATEGORY_CONVERSATION_ACTIONS", "null", "CATEGORY_LANGUAGE_DETECTION", "null", "CATEGORY_LINKIFY", "null", "CATEGORY_SELECTION", "null", "TYPE_ACTIONS_GENERATED", "null", "TYPE_ACTIONS_SHOWN", "null", "TYPE_AUTO_SELECTION", "null", "TYPE_COPY_ACTION", "null", "TYPE_CUT_ACTION", "null", "TYPE_LINKS_GENERATED", "null", "TYPE_LINK_CLICKED", "null", "TYPE_MANUAL_REPLY", "null", "TYPE_OTHER_ACTION", "null", "TYPE_OVERTYPE", "null", "TYPE_PASTE_ACTION", "null", "TYPE_SELECTION_RESET", "null", "TYPE_SELECTION_STARTED", "null", "TEXT_CLASSIFICATION_SERVICE", "null", "null", "null", "getText", "null", "null", "null", "null", "null", "getActions", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("getTextClassifier a0 = null; setTextClassifier a1 = null; createTextClassificationSession a2 = null; setTextClassificationSessionFactory a3 = null; classifyText a4 = null; suggestSelection a5 = null; generateLinks a6 = null; detectLanguage a7 = null; suggestConversationActions a8 = null; onSelectionEvent a9 = null; onTextClassifierEvent a10 = null; getMaxGenerateLinksTextLength a11 = null; isDestroyed a12 = null; getEntityCount a13 = null; getEntity a14 = null; getConfidenceScore a15 = null; getSelectionStartIndex a16 = null; getSelectionEndIndex a17 = null; getTextClassification a18 = null; getLocaleHypothesisCount a19 = null; getLocale a20 = null; getConversationActions a21 = null; getTextReply a22 = null; setTextReply a23 = null; setEntityType a24 = null; setIncludedEntityTypes a25 = null; setExcludedEntityTypes a26 = null; setShouldIncludeTypesFromTextClassifier a27 = null; setDefaultLocales a28 = null; setReferenceTime a29 = null; setIncludeTextClassification a30 = null; setMaxSuggestions a31 = null; EXTRA_CLASSIFICATION_TIMEOUT_MS a32 = null; EXTRA_FROM_TEXT_CLASSIFIER a33 = null; EXTRA_OTP_TRUSTED_PACKAGES a34 = null; EXTRA_TEXT_ORIGIN_PACKAGE a35 = null; HINT_TEXT_IS_EDITABLE a36 = null; HINT_TEXT_IS_NOT_EDITABLE a37 = null; TIMEOUT_NO_TIMEOUT a38 = null; TYPE_ADDRESS a39 = null; TYPE_DATE_TIME a40 = null; TYPE_EMAIL a41 = null; TYPE_FLIGHT_NUMBER a42 = null; TYPE_OTP a43 = null; TYPE_PHONE a44 = null; TYPE_SMS_RETRIEVER_OTP a45 = null; TYPE_SMS_WEB_OTP a46 = null; TYPE_URL a47 = null; WIDGET_TYPE_CLIPBOARD a48 = null; WIDGET_TYPE_CUSTOM_EDITTEXT a49 = null; WIDGET_TYPE_CUSTOM_TEXTVIEW a50 = null; WIDGET_TYPE_CUSTOM_UNSELECTABLE_TEXTVIEW a51 = null; WIDGET_TYPE_EDITTEXT a52 = null; WIDGET_TYPE_EDIT_WEBVIEW a53 = null; WIDGET_TYPE_NOTIFICATION a54 = null; WIDGET_TYPE_TEXTVIEW a55 = null; WIDGET_TYPE_UNSELECTABLE_TEXTVIEW a56 = null; WIDGET_TYPE_WEBVIEW a57 = null; TYPE_TEXT_REPLY a58 = null; TYPE_OPEN_URL a59 = null; TYPE_SEND_SMS a60 = null; TYPE_SEND_EMAIL a61 = null; TYPE_CALL_PHONE a62 = null; TYPE_VIEW_CALENDAR a63 = null; TYPE_VIEW_MAP a64 = null; TYPE_TRACK_FLIGHT a65 = null; TYPE_CREATE_REMINDER a66 = null; TYPE_SHARE_LOCATION a67 = null; CATEGORY_CONVERSATION_ACTIONS a68 = null; CATEGORY_LANGUAGE_DETECTION a69 = null; CATEGORY_LINKIFY a70 = null; CATEGORY_SELECTION a71 = null; TYPE_ACTIONS_GENERATED a72 = null; TYPE_ACTIONS_SHOWN a73 = null; TYPE_AUTO_SELECTION a74 = null; TYPE_COPY_ACTION a75 = null; TYPE_CUT_ACTION a76 = null; TYPE_LINKS_GENERATED a77 = null; TYPE_LINK_CLICKED a78 = null; TYPE_MANUAL_REPLY a79 = null; TYPE_OTHER_ACTION a80 = null; TYPE_OVERTYPE a81 = null; TYPE_PASTE_ACTION a82 = null; TYPE_SELECTION_RESET a83 = null; TYPE_SELECTION_STARTED a84 = null; TEXT_CLASSIFICATION_SERVICE a85 = null; text a86 = null; language a87 = null; getText a88 = null; getId a89 = null; getExtras a90 = null; getLabel a91 = null; getIntent a92 = null; getActions a93 = null; builder a94 = null; build a95 = null; create a96 = null; destroy a97 = null; reset a98 = null; apply a99 = null; getStart a100 = null; getEnd a101 = null; TYPE_DATE a102 = null; TYPE_OTHER a103 = null; TYPE_UNKNOWN a104 = null; WIDGET_TYPE_UNKNOWN a105 = null; NO_OP a106 = null; android a107 = null; androidx a108 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("getTextClassifier a0 = null; setTextClassifier a1 = null; createTextClassificationSession a2 = null; setTextClassificationSessionFactory a3 = null; classifyText a4 = null; suggestSelection a5 = null; generateLinks a6 = null; detectLanguage a7 = null; suggestConversationActions a8 = null; onSelectionEvent a9 = null; onTextClassifierEvent a10 = null; getMaxGenerateLinksTextLength a11 = null; isDestroyed a12 = null; getEntityCount a13 = null; getEntity a14 = null; getConfidenceScore a15 = null; getSelectionStartIndex a16 = null; getSelectionEndIndex a17 = null; getTextClassification a18 = null; getLocaleHypothesisCount a19 = null; getLocale a20 = null; getConversationActions a21 = null; getTextReply a22 = null; setTextReply a23 = null; setEntityType a24 = null; setIncludedEntityTypes a25 = null; setExcludedEntityTypes a26 = null; setShouldIncludeTypesFromTextClassifier a27 = null; setDefaultLocales a28 = null; setReferenceTime a29 = null; setIncludeTextClassification a30 = null; setMaxSuggestions a31 = null; EXTRA_CLASSIFICATION_TIMEOUT_MS a32 = null; EXTRA_FROM_TEXT_CLASSIFIER a33 = null; EXTRA_OTP_TRUSTED_PACKAGES a34 = null; EXTRA_TEXT_ORIGIN_PACKAGE a35 = null; HINT_TEXT_IS_EDITABLE a36 = null; HINT_TEXT_IS_NOT_EDITABLE a37 = null; TIMEOUT_NO_TIMEOUT a38 = null; TYPE_ADDRESS a39 = null; TYPE_DATE_TIME a40 = null; TYPE_EMAIL a41 = null; TYPE_FLIGHT_NUMBER a42 = null; TYPE_OTP a43 = null; TYPE_PHONE a44 = null; TYPE_SMS_RETRIEVER_OTP a45 = null; TYPE_SMS_WEB_OTP a46 = null; TYPE_URL a47 = null; WIDGET_TYPE_CLIPBOARD a48 = null; WIDGET_TYPE_CUSTOM_EDITTEXT a49 = null; WIDGET_TYPE_CUSTOM_TEXTVIEW a50 = null; WIDGET_TYPE_CUSTOM_UNSELECTABLE_TEXTVIEW a51 = null; WIDGET_TYPE_EDITTEXT a52 = null; WIDGET_TYPE_EDIT_WEBVIEW a53 = null; WIDGET_TYPE_NOTIFICATION a54 = null; WIDGET_TYPE_TEXTVIEW a55 = null; WIDGET_TYPE_UNSELECTABLE_TEXTVIEW a56 = null; WIDGET_TYPE_WEBVIEW a57 = null; TYPE_TEXT_REPLY a58 = null; TYPE_OPEN_URL a59 = null; TYPE_SEND_SMS a60 = null; TYPE_SEND_EMAIL a61 = null; TYPE_CALL_PHONE a62 = null; TYPE_VIEW_CALENDAR a63 = null; TYPE_VIEW_MAP a64 = null; TYPE_TRACK_FLIGHT a65 = null; TYPE_CREATE_REMINDER a66 = null; TYPE_SHARE_LOCATION a67 = null; CATEGORY_CONVERSATION_ACTIONS a68 = null; CATEGORY_LANGUAGE_DETECTION a69 = null; CATEGORY_LINKIFY a70 = null; CATEGORY_SELECTION a71 = null; TYPE_ACTIONS_GENERATED a72 = null; TYPE_ACTIONS_SHOWN a73 = null; TYPE_AUTO_SELECTION a74 = null; TYPE_COPY_ACTION a75 = null; TYPE_CUT_ACTION a76 = null; TYPE_LINKS_GENERATED a77 = null; TYPE_LINK_CLICKED a78 = null; TYPE_MANUAL_REPLY a79 = null; TYPE_OTHER_ACTION a80 = null; TYPE_OVERTYPE a81 = null; TYPE_PASTE_ACTION a82 = null; TYPE_SELECTION_RESET a83 = null; TYPE_SELECTION_STARTED a84 = null; TEXT_CLASSIFICATION_SERVICE a85 = null; text a86 = null; language a87 = null; getText a88 = null; getId a89 = null; getExtras a90 = null; getLabel a91 = null; getIntent a92 = null; getActions a93 = null; builder a94 = null; build a95 = null; create a96 = null; destroy a97 = null; reset a98 = null; apply a99 = null; getStart a100 = null; getEnd a101 = null; TYPE_DATE a102 = null; TYPE_OTHER a103 = null; TYPE_UNKNOWN a104 = null; WIDGET_TYPE_UNKNOWN a105 = null; NO_OP a106 = null; android a107 = null; androidx a108 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("NLLanguageRecognizer", "nil", "NLTagger", "nil", "NLLanguage", "nil", "NLTag", "nil", "NLTagScheme", "nil", "NLTokenizer", "nil", "NLTokenUnit", "nil", "NLEmbedding", "nil", "NLModel", "nil", "dominantLanguage", "nil", "languageHypotheses", "nil", "languageConstraints", "nil", "languageHints", "nil", "processString", "nil", "enumerateTags", "nil", "tagSchemes", "nil", "availableTagSchemes", "nil", "wordEmbedding", "nil", "sentenceEmbedding", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NLLanguageRecognizer *a0 = nil; NLTagger *a1 = nil; NLLanguage *a2 = nil; NLTag *a3 = nil; NLTagScheme *a4 = nil; NLTokenizer *a5 = nil; NLTokenUnit *a6 = nil; NLEmbedding *a7 = nil; NLModel *a8 = nil; dominantLanguage *a9 = nil; languageHypotheses *a10 = nil; languageConstraints *a11 = nil; languageHints *a12 = nil; processString *a13 = nil; enumerateTags *a14 = nil; tagSchemes *a15 = nil; availableTagSchemes *a16 = nil; wordEmbedding *a17 = nil; sentenceEmbedding *a18 = nil; text *a19 = nil; language *a20 = nil; NaturalLanguage *a21 = nil; foundation *a22 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NLLanguageRecognizer *a0 = nil; NLTagger *a1 = nil; NLLanguage *a2 = nil; NLTag *a3 = nil; NLTagScheme *a4 = nil; NLTokenizer *a5 = nil; NLTokenUnit *a6 = nil; NLEmbedding *a7 = nil; NLModel *a8 = nil; dominantLanguage *a9 = nil; languageHypotheses *a10 = nil; languageConstraints *a11 = nil; languageHints *a12 = nil; processString *a13 = nil; enumerateTags *a14 = nil; tagSchemes *a15 = nil; availableTagSchemes *a16 = nil; wordEmbedding *a17 = nil; sentenceEmbedding *a18 = nil; text *a19 = nil; language *a20 = nil; NaturalLanguage *a21 = nil; foundation *a22 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("lexicalClass", "nil", "nameType", "nil", "nameTypeOrLexicalClass", "nil", "lemma", "nil", "sentimentScore", "nil", "personalName", "nil", "placeName", "nil", "organizationName", "nil", "nil", "nil", "nil", "omitPunctuation", "nil", "omitWhitespace", "nil", "nil", "nil", "dominantLanguage", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("lexicalClass *a0 = nil; nameType *a1 = nil; nameTypeOrLexicalClass *a2 = nil; lemma *a3 = nil; sentimentScore *a4 = nil; personalName *a5 = nil; placeName *a6 = nil; organizationName *a7 = nil; noun *a8 = nil; verb *a9 = nil; adjective *a10 = nil; omitPunctuation *a11 = nil; omitWhitespace *a12 = nil; setModels *a13 = nil; tokens *a14 = nil; dominantLanguage *a15 = nil; text *a16 = nil; language *a17 = nil; NaturalLanguage *a18 = nil; foundation *a19 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("lexicalClass *a0 = nil; nameType *a1 = nil; nameTypeOrLexicalClass *a2 = nil; lemma *a3 = nil; sentimentScore *a4 = nil; personalName *a5 = nil; placeName *a6 = nil; organizationName *a7 = nil; noun *a8 = nil; verb *a9 = nil; adjective *a10 = nil; omitPunctuation *a11 = nil; omitWhitespace *a12 = nil; setModels *a13 = nil; tokens *a14 = nil; dominantLanguage *a15 = nil; text *a16 = nil; language *a17 = nil; NaturalLanguage *a18 = nil; foundation *a19 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun textclassifier389DartCsHtmlPythonConfirm() {
        // v0.1.389 textclassifier audit: Dart TextClassifier stays plain and LanguageIdentifier dyes as before, C# TextClassifier stays plain; HTML data-textclassifier and textclassifier dye as before, Python TextClassifier stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "LanguageIdentifier", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: TextClassifier = x; var a1: LanguageIdentifier = x; var a2: identifyLanguage = x; var a3: NLLanguageRecognizer = x; var a4: NLTagger = x; var a5: text = x; var a6: language = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: TextClassifier = x; var a1: LanguageIdentifier = x; var a2: identifyLanguage = x; var a3: NLLanguageRecognizer = x; var a4: NLTagger = x; var a5: text = x; var a6: language = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "LanguageIdentifier", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: TextClassifier = x; var a1: LanguageIdentifier = x; var a2: identifyLanguage = x; var a3: NLLanguageRecognizer = x; var a4: NLTagger = x; var a5: text = x; var a6: language = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: TextClassifier = x; var a1: LanguageIdentifier = x; var a2: identifyLanguage = x; var a3: NLLanguageRecognizer = x; var a4: NLTagger = x; var a5: text = x; var a6: language = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("TextClassifier a0 = null; TextClassificationManager a1 = null; NLLanguageRecognizer a2 = null; NLTagger a3 = null; text a4 = null; language a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("TextClassifier a0 = null; TextClassificationManager a1 = null; NLLanguageRecognizer a2 = null; NLTagger a3 = null; text a4 = null; language a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("TextClassifier a0 = null; TextClassificationManager a1 = null; NLLanguageRecognizer a2 = null; NLTagger a3 = null; text a4 = null; language a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("TextClassifier a0 = null; TextClassificationManager a1 = null; NLLanguageRecognizer a2 = null; NLTagger a3 = null; text a4 = null; language a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-textclassifier", "textclassifier", "</div", "<script", "</script"),
            keywords("<div data-textclassifier=\"app\" textclassifier=\"x\"></div><script>const a = textclassifier;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-textclassifier=\"app\" textclassifier=\"x\"></div><script>const a = textclassifier;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-textclassifier", "textclassifier", "</div", "<script", "</script"),
            keywords("<div data-textclassifier=\"app\" textclassifier=\"x\"></div><script>const a = textclassifier;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-textclassifier=\"app\" textclassifier=\"x\"></div><script>const a = textclassifier;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = TextClassifier\nb = TextClassificationManager\nc = NLLanguageRecognizer\nd = text\ne = language\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = TextClassifier\nb = TextClassificationManager\nc = NLLanguageRecognizer\nd = text\ne = language\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = TextClassifier\nb = TextClassificationManager\nc = NLLanguageRecognizer\nd = text\ne = language\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = TextClassifier\nb = TextClassificationManager\nc = NLLanguageRecognizer\nd = text\ne = language\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: TextClassifier = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: TextClassifier = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 389\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 389\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 389\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 389\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = TextClassifier\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = TextClassifier\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 389; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 389; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 389\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 389\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 389\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 389\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 389; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 389; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 389; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 389; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: TextClassifier = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: TextClassifier = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 389\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 389\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 389\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 389\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = TextClassifier\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = TextClassifier\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 389; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 389; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 389\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 389\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 389\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 389\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 389; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 389; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 389; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 389; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("TextManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("TextManager true", SyntaxLanguage.PLAIN)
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
            keywords("TextManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("TextManager true", SyntaxLanguage.PLAIN)
        )
    }
}
