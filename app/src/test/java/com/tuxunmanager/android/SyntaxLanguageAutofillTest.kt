package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageAutofillTest: autofill framework audit tests in
 * v0.1.370 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageAutofillTest {

    @Test
    fun autofill370KotlinJavaSwift() {
        // v0.1.370 autofill audit: Kotlin AutofillManager and requestAutofill, Java AutofillManager, Swift ASAuthorizationPasswordProvider, CredentialManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "AutofillManager", "val", "AutofillService", "val", "AutofillCallback", "val", "AutofillId", "val", "AutofillValue", "val", "FillRequest", "val", "FillResponse", "val", "FillContext", "val", "FillCallback", "val", "FillEventHistory", "val", "SaveRequest", "val", "SaveInfo", "val", "SaveCallback", "val", "Dataset", "val", "InlinePresentation", "val", "InlineSuggestionsRequest", "val", "UserData", "val", "FieldClassification", "val", "AssistStructure", "val", "ViewStructure", "val", "ViewNode", "val", "WindowNode", "val", "HtmlInfo", "val", "HintConstants", "val", "AutofillNode", "val", "AutofillTree", "val", "AutofillType", "val", "LocalAutofill", "val", "LocalAutofillTree", "val", "CredentialManager", "val", "PasswordCredential", "val", "GetCredentialRequest", "val", "onFillRequest", "val", "onSaveRequest", "val", "getFillEventHistory", "val", "requestAutofill", "val", "notifyViewEntered", "val", "notifyViewExited", "val", "notifyValueChanged", "val", "registerCallback", "val", "unregisterCallback", "val", "hasEnabledAutofillServices", "val", "isAutofillSupported", "val", "disableAutofillServices", "val", "getAutofillServiceComponentName", "val", "setAutofillHints", "val", "getAutofillHints", "val", "setImportantForAutofill", "val", "addDataset", "val", "setSaveInfo", "val", "getFillContexts", "val", "getInlineSuggestionsRequest", "val", "AUTOFILL_HINT_USERNAME", "val", "AUTOFILL_HINT_PASSWORD", "val", "AUTOFILL_HINT_NEW_USERNAME", "val", "AUTOFILL_HINT_NEW_PASSWORD", "val", "AUTOFILL_HINT_EMAIL_ADDRESS", "val", "AUTOFILL_HINT_PERSON_NAME", "val", "AUTOFILL_HINT_PHONE", "val", "AUTOFILL_HINT_POSTAL_ADDRESS", "val", "AUTOFILL_HINT_POSTAL_CODE", "val", "AUTOFILL_HINT_CREDIT_CARD_NUMBER", "val", "AUTOFILL_HINT_CREDIT_CARD_SECURITY_CODE", "val", "AUTOFILL_HINT_CREDIT_CARD_EXPIRATION_DATE", "val", "AUTOFILL_HINT_SMS_OTP", "val", "IMPORTANT_FOR_AUTOFILL_AUTO", "val", "IMPORTANT_FOR_AUTOFILL_YES", "val", "IMPORTANT_FOR_AUTOFILL_NO", "val", "IMPORTANT_FOR_AUTOFILL_YES_EXCLUDE_DESCENDANTS", "val", "IMPORTANT_FOR_AUTOFILL_NO_EXCLUDE_DESCENDANTS", "val", "AUTOFILL_TYPE_TEXT", "val", "AUTOFILL_TYPE_LIST", "val", "AUTOFILL_TYPE_DATE", "val", "AUTOFILL_TYPE_TOGGLE", "val", "SAVE_DATA_TYPE_USERNAME", "val", "SAVE_DATA_TYPE_PASSWORD", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: AutofillManager = x; val a1: AutofillService = x; val a2: AutofillCallback = x; val a3: AutofillId = x; val a4: AutofillValue = x; val a5: FillRequest = x; val a6: FillResponse = x; val a7: FillContext = x; val a8: FillCallback = x; val a9: FillEventHistory = x; val a10: SaveRequest = x; val a11: SaveInfo = x; val a12: SaveCallback = x; val a13: Dataset = x; val a14: InlinePresentation = x; val a15: InlineSuggestionsRequest = x; val a16: UserData = x; val a17: FieldClassification = x; val a18: AssistStructure = x; val a19: ViewStructure = x; val a20: ViewNode = x; val a21: WindowNode = x; val a22: HtmlInfo = x; val a23: HintConstants = x; val a24: AutofillNode = x; val a25: AutofillTree = x; val a26: AutofillType = x; val a27: LocalAutofill = x; val a28: LocalAutofillTree = x; val a29: CredentialManager = x; val a30: PasswordCredential = x; val a31: GetCredentialRequest = x; val a32: onFillRequest = x; val a33: onSaveRequest = x; val a34: getFillEventHistory = x; val a35: requestAutofill = x; val a36: notifyViewEntered = x; val a37: notifyViewExited = x; val a38: notifyValueChanged = x; val a39: registerCallback = x; val a40: unregisterCallback = x; val a41: hasEnabledAutofillServices = x; val a42: isAutofillSupported = x; val a43: disableAutofillServices = x; val a44: getAutofillServiceComponentName = x; val a45: setAutofillHints = x; val a46: getAutofillHints = x; val a47: setImportantForAutofill = x; val a48: addDataset = x; val a49: setSaveInfo = x; val a50: getFillContexts = x; val a51: getInlineSuggestionsRequest = x; val a52: AUTOFILL_HINT_USERNAME = x; val a53: AUTOFILL_HINT_PASSWORD = x; val a54: AUTOFILL_HINT_NEW_USERNAME = x; val a55: AUTOFILL_HINT_NEW_PASSWORD = x; val a56: AUTOFILL_HINT_EMAIL_ADDRESS = x; val a57: AUTOFILL_HINT_PERSON_NAME = x; val a58: AUTOFILL_HINT_PHONE = x; val a59: AUTOFILL_HINT_POSTAL_ADDRESS = x; val a60: AUTOFILL_HINT_POSTAL_CODE = x; val a61: AUTOFILL_HINT_CREDIT_CARD_NUMBER = x; val a62: AUTOFILL_HINT_CREDIT_CARD_SECURITY_CODE = x; val a63: AUTOFILL_HINT_CREDIT_CARD_EXPIRATION_DATE = x; val a64: AUTOFILL_HINT_SMS_OTP = x; val a65: IMPORTANT_FOR_AUTOFILL_AUTO = x; val a66: IMPORTANT_FOR_AUTOFILL_YES = x; val a67: IMPORTANT_FOR_AUTOFILL_NO = x; val a68: IMPORTANT_FOR_AUTOFILL_YES_EXCLUDE_DESCENDANTS = x; val a69: IMPORTANT_FOR_AUTOFILL_NO_EXCLUDE_DESCENDANTS = x; val a70: AUTOFILL_TYPE_TEXT = x; val a71: AUTOFILL_TYPE_LIST = x; val a72: AUTOFILL_TYPE_DATE = x; val a73: AUTOFILL_TYPE_TOGGLE = x; val a74: SAVE_DATA_TYPE_USERNAME = x; val a75: SAVE_DATA_TYPE_PASSWORD = x; val a76: autofill = x; val a77: password = x; val a78: username = x; val a79: android = x; val a80: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AutofillManager = x; val a1: AutofillService = x; val a2: AutofillCallback = x; val a3: AutofillId = x; val a4: AutofillValue = x; val a5: FillRequest = x; val a6: FillResponse = x; val a7: FillContext = x; val a8: FillCallback = x; val a9: FillEventHistory = x; val a10: SaveRequest = x; val a11: SaveInfo = x; val a12: SaveCallback = x; val a13: Dataset = x; val a14: InlinePresentation = x; val a15: InlineSuggestionsRequest = x; val a16: UserData = x; val a17: FieldClassification = x; val a18: AssistStructure = x; val a19: ViewStructure = x; val a20: ViewNode = x; val a21: WindowNode = x; val a22: HtmlInfo = x; val a23: HintConstants = x; val a24: AutofillNode = x; val a25: AutofillTree = x; val a26: AutofillType = x; val a27: LocalAutofill = x; val a28: LocalAutofillTree = x; val a29: CredentialManager = x; val a30: PasswordCredential = x; val a31: GetCredentialRequest = x; val a32: onFillRequest = x; val a33: onSaveRequest = x; val a34: getFillEventHistory = x; val a35: requestAutofill = x; val a36: notifyViewEntered = x; val a37: notifyViewExited = x; val a38: notifyValueChanged = x; val a39: registerCallback = x; val a40: unregisterCallback = x; val a41: hasEnabledAutofillServices = x; val a42: isAutofillSupported = x; val a43: disableAutofillServices = x; val a44: getAutofillServiceComponentName = x; val a45: setAutofillHints = x; val a46: getAutofillHints = x; val a47: setImportantForAutofill = x; val a48: addDataset = x; val a49: setSaveInfo = x; val a50: getFillContexts = x; val a51: getInlineSuggestionsRequest = x; val a52: AUTOFILL_HINT_USERNAME = x; val a53: AUTOFILL_HINT_PASSWORD = x; val a54: AUTOFILL_HINT_NEW_USERNAME = x; val a55: AUTOFILL_HINT_NEW_PASSWORD = x; val a56: AUTOFILL_HINT_EMAIL_ADDRESS = x; val a57: AUTOFILL_HINT_PERSON_NAME = x; val a58: AUTOFILL_HINT_PHONE = x; val a59: AUTOFILL_HINT_POSTAL_ADDRESS = x; val a60: AUTOFILL_HINT_POSTAL_CODE = x; val a61: AUTOFILL_HINT_CREDIT_CARD_NUMBER = x; val a62: AUTOFILL_HINT_CREDIT_CARD_SECURITY_CODE = x; val a63: AUTOFILL_HINT_CREDIT_CARD_EXPIRATION_DATE = x; val a64: AUTOFILL_HINT_SMS_OTP = x; val a65: IMPORTANT_FOR_AUTOFILL_AUTO = x; val a66: IMPORTANT_FOR_AUTOFILL_YES = x; val a67: IMPORTANT_FOR_AUTOFILL_NO = x; val a68: IMPORTANT_FOR_AUTOFILL_YES_EXCLUDE_DESCENDANTS = x; val a69: IMPORTANT_FOR_AUTOFILL_NO_EXCLUDE_DESCENDANTS = x; val a70: AUTOFILL_TYPE_TEXT = x; val a71: AUTOFILL_TYPE_LIST = x; val a72: AUTOFILL_TYPE_DATE = x; val a73: AUTOFILL_TYPE_TOGGLE = x; val a74: SAVE_DATA_TYPE_USERNAME = x; val a75: SAVE_DATA_TYPE_PASSWORD = x; val a76: autofill = x; val a77: password = x; val a78: username = x; val a79: android = x; val a80: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "AutofillManager", "val", "AutofillService", "val", "FillRequest", "val", "FillResponse", "val", "Dataset", "val", "RegexValidator", "val", "LuhnChecksumValidator", "val", "CharSequenceTransformation", "val", "DateTransformation", "val", "TextValueSanitizer", "val", "LocalAutofillManager", "val", "ContentType", "val", "ContentDataType", "val", "FillableData", "val", "requestAutofillForNode", "val", "cancelAutofillForNode", "val", "performAutofill", "val", "EXTRA_FILL_RESPONSE", "val", "EXTRA_AUTHENTICATION_RESULT", "val", "EXTRA_ASSIST_STRUCTURE", "val", "ACTION_REQUEST_SET_AUTOFILL_SERVICE", "val", "BIND_AUTOFILL_SERVICE", "val", "FLAG_MANUAL_REQUEST", "val", "FLAG_COMPATIBILITY_MODE_REQUEST", "val", "SAVE_DATA_TYPE_EMAIL_ADDRESS", "val", "SAVE_DATA_TYPE_CREDIT_CARD", "val", "SAVE_DATA_TYPE_ADDRESS", "val", "SAVE_DATA_TYPE_GENERIC", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: AutofillManager = x; val a1: AutofillService = x; val a2: FillRequest = x; val a3: FillResponse = x; val a4: Dataset = x; val a5: RegexValidator = x; val a6: LuhnChecksumValidator = x; val a7: CharSequenceTransformation = x; val a8: DateTransformation = x; val a9: TextValueSanitizer = x; val a10: LocalAutofillManager = x; val a11: ContentType = x; val a12: ContentDataType = x; val a13: FillableData = x; val a14: requestAutofillForNode = x; val a15: cancelAutofillForNode = x; val a16: performAutofill = x; val a17: EXTRA_FILL_RESPONSE = x; val a18: EXTRA_AUTHENTICATION_RESULT = x; val a19: EXTRA_ASSIST_STRUCTURE = x; val a20: ACTION_REQUEST_SET_AUTOFILL_SERVICE = x; val a21: BIND_AUTOFILL_SERVICE = x; val a22: FLAG_MANUAL_REQUEST = x; val a23: FLAG_COMPATIBILITY_MODE_REQUEST = x; val a24: SAVE_DATA_TYPE_EMAIL_ADDRESS = x; val a25: SAVE_DATA_TYPE_CREDIT_CARD = x; val a26: SAVE_DATA_TYPE_ADDRESS = x; val a27: SAVE_DATA_TYPE_GENERIC = x; val a28: autofill = x; val a29: password = x; val a30: username = x; val a31: android = x; val a32: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AutofillManager = x; val a1: AutofillService = x; val a2: FillRequest = x; val a3: FillResponse = x; val a4: Dataset = x; val a5: RegexValidator = x; val a6: LuhnChecksumValidator = x; val a7: CharSequenceTransformation = x; val a8: DateTransformation = x; val a9: TextValueSanitizer = x; val a10: LocalAutofillManager = x; val a11: ContentType = x; val a12: ContentDataType = x; val a13: FillableData = x; val a14: requestAutofillForNode = x; val a15: cancelAutofillForNode = x; val a16: performAutofill = x; val a17: EXTRA_FILL_RESPONSE = x; val a18: EXTRA_AUTHENTICATION_RESULT = x; val a19: EXTRA_ASSIST_STRUCTURE = x; val a20: ACTION_REQUEST_SET_AUTOFILL_SERVICE = x; val a21: BIND_AUTOFILL_SERVICE = x; val a22: FLAG_MANUAL_REQUEST = x; val a23: FLAG_COMPATIBILITY_MODE_REQUEST = x; val a24: SAVE_DATA_TYPE_EMAIL_ADDRESS = x; val a25: SAVE_DATA_TYPE_CREDIT_CARD = x; val a26: SAVE_DATA_TYPE_ADDRESS = x; val a27: SAVE_DATA_TYPE_GENERIC = x; val a28: autofill = x; val a29: password = x; val a30: username = x; val a31: android = x; val a32: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("AutofillManager", "null", "AutofillService", "null", "AutofillCallback", "null", "AutofillId", "null", "AutofillValue", "null", "FillRequest", "null", "FillResponse", "null", "FillContext", "null", "FillCallback", "null", "FillEventHistory", "null", "SaveRequest", "null", "SaveInfo", "null", "SaveCallback", "null", "Dataset", "null", "InlinePresentation", "null", "InlineSuggestionsRequest", "null", "UserData", "null", "FieldClassification", "null", "AssistStructure", "null", "ViewStructure", "null", "ViewNode", "null", "WindowNode", "null", "HtmlInfo", "null", "HintConstants", "null", "AutofillNode", "null", "AutofillTree", "null", "AutofillType", "null", "LocalAutofill", "null", "LocalAutofillTree", "null", "CredentialManager", "null", "PasswordCredential", "null", "GetCredentialRequest", "null", "onFillRequest", "null", "onSaveRequest", "null", "getFillEventHistory", "null", "requestAutofill", "null", "notifyViewEntered", "null", "notifyViewExited", "null", "notifyValueChanged", "null", "registerCallback", "null", "unregisterCallback", "null", "hasEnabledAutofillServices", "null", "isAutofillSupported", "null", "disableAutofillServices", "null", "getAutofillServiceComponentName", "null", "setAutofillHints", "null", "getAutofillHints", "null", "setImportantForAutofill", "null", "addDataset", "null", "setSaveInfo", "null", "getFillContexts", "null", "getInlineSuggestionsRequest", "null", "AUTOFILL_HINT_USERNAME", "null", "AUTOFILL_HINT_PASSWORD", "null", "AUTOFILL_HINT_NEW_USERNAME", "null", "AUTOFILL_HINT_NEW_PASSWORD", "null", "AUTOFILL_HINT_EMAIL_ADDRESS", "null", "AUTOFILL_HINT_PERSON_NAME", "null", "AUTOFILL_HINT_PHONE", "null", "AUTOFILL_HINT_POSTAL_ADDRESS", "null", "AUTOFILL_HINT_POSTAL_CODE", "null", "AUTOFILL_HINT_CREDIT_CARD_NUMBER", "null", "AUTOFILL_HINT_CREDIT_CARD_SECURITY_CODE", "null", "AUTOFILL_HINT_CREDIT_CARD_EXPIRATION_DATE", "null", "AUTOFILL_HINT_SMS_OTP", "null", "IMPORTANT_FOR_AUTOFILL_AUTO", "null", "IMPORTANT_FOR_AUTOFILL_YES", "null", "IMPORTANT_FOR_AUTOFILL_NO", "null", "IMPORTANT_FOR_AUTOFILL_YES_EXCLUDE_DESCENDANTS", "null", "IMPORTANT_FOR_AUTOFILL_NO_EXCLUDE_DESCENDANTS", "null", "AUTOFILL_TYPE_TEXT", "null", "AUTOFILL_TYPE_LIST", "null", "AUTOFILL_TYPE_DATE", "null", "AUTOFILL_TYPE_TOGGLE", "null", "SAVE_DATA_TYPE_USERNAME", "null", "SAVE_DATA_TYPE_PASSWORD", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("AutofillManager a0 = null; AutofillService a1 = null; AutofillCallback a2 = null; AutofillId a3 = null; AutofillValue a4 = null; FillRequest a5 = null; FillResponse a6 = null; FillContext a7 = null; FillCallback a8 = null; FillEventHistory a9 = null; SaveRequest a10 = null; SaveInfo a11 = null; SaveCallback a12 = null; Dataset a13 = null; InlinePresentation a14 = null; InlineSuggestionsRequest a15 = null; UserData a16 = null; FieldClassification a17 = null; AssistStructure a18 = null; ViewStructure a19 = null; ViewNode a20 = null; WindowNode a21 = null; HtmlInfo a22 = null; HintConstants a23 = null; AutofillNode a24 = null; AutofillTree a25 = null; AutofillType a26 = null; LocalAutofill a27 = null; LocalAutofillTree a28 = null; CredentialManager a29 = null; PasswordCredential a30 = null; GetCredentialRequest a31 = null; onFillRequest a32 = null; onSaveRequest a33 = null; getFillEventHistory a34 = null; requestAutofill a35 = null; notifyViewEntered a36 = null; notifyViewExited a37 = null; notifyValueChanged a38 = null; registerCallback a39 = null; unregisterCallback a40 = null; hasEnabledAutofillServices a41 = null; isAutofillSupported a42 = null; disableAutofillServices a43 = null; getAutofillServiceComponentName a44 = null; setAutofillHints a45 = null; getAutofillHints a46 = null; setImportantForAutofill a47 = null; addDataset a48 = null; setSaveInfo a49 = null; getFillContexts a50 = null; getInlineSuggestionsRequest a51 = null; AUTOFILL_HINT_USERNAME a52 = null; AUTOFILL_HINT_PASSWORD a53 = null; AUTOFILL_HINT_NEW_USERNAME a54 = null; AUTOFILL_HINT_NEW_PASSWORD a55 = null; AUTOFILL_HINT_EMAIL_ADDRESS a56 = null; AUTOFILL_HINT_PERSON_NAME a57 = null; AUTOFILL_HINT_PHONE a58 = null; AUTOFILL_HINT_POSTAL_ADDRESS a59 = null; AUTOFILL_HINT_POSTAL_CODE a60 = null; AUTOFILL_HINT_CREDIT_CARD_NUMBER a61 = null; AUTOFILL_HINT_CREDIT_CARD_SECURITY_CODE a62 = null; AUTOFILL_HINT_CREDIT_CARD_EXPIRATION_DATE a63 = null; AUTOFILL_HINT_SMS_OTP a64 = null; IMPORTANT_FOR_AUTOFILL_AUTO a65 = null; IMPORTANT_FOR_AUTOFILL_YES a66 = null; IMPORTANT_FOR_AUTOFILL_NO a67 = null; IMPORTANT_FOR_AUTOFILL_YES_EXCLUDE_DESCENDANTS a68 = null; IMPORTANT_FOR_AUTOFILL_NO_EXCLUDE_DESCENDANTS a69 = null; AUTOFILL_TYPE_TEXT a70 = null; AUTOFILL_TYPE_LIST a71 = null; AUTOFILL_TYPE_DATE a72 = null; AUTOFILL_TYPE_TOGGLE a73 = null; SAVE_DATA_TYPE_USERNAME a74 = null; SAVE_DATA_TYPE_PASSWORD a75 = null; autofill a76 = null; password a77 = null; username a78 = null; android a79 = null; androidx a80 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("AutofillManager a0 = null; AutofillService a1 = null; AutofillCallback a2 = null; AutofillId a3 = null; AutofillValue a4 = null; FillRequest a5 = null; FillResponse a6 = null; FillContext a7 = null; FillCallback a8 = null; FillEventHistory a9 = null; SaveRequest a10 = null; SaveInfo a11 = null; SaveCallback a12 = null; Dataset a13 = null; InlinePresentation a14 = null; InlineSuggestionsRequest a15 = null; UserData a16 = null; FieldClassification a17 = null; AssistStructure a18 = null; ViewStructure a19 = null; ViewNode a20 = null; WindowNode a21 = null; HtmlInfo a22 = null; HintConstants a23 = null; AutofillNode a24 = null; AutofillTree a25 = null; AutofillType a26 = null; LocalAutofill a27 = null; LocalAutofillTree a28 = null; CredentialManager a29 = null; PasswordCredential a30 = null; GetCredentialRequest a31 = null; onFillRequest a32 = null; onSaveRequest a33 = null; getFillEventHistory a34 = null; requestAutofill a35 = null; notifyViewEntered a36 = null; notifyViewExited a37 = null; notifyValueChanged a38 = null; registerCallback a39 = null; unregisterCallback a40 = null; hasEnabledAutofillServices a41 = null; isAutofillSupported a42 = null; disableAutofillServices a43 = null; getAutofillServiceComponentName a44 = null; setAutofillHints a45 = null; getAutofillHints a46 = null; setImportantForAutofill a47 = null; addDataset a48 = null; setSaveInfo a49 = null; getFillContexts a50 = null; getInlineSuggestionsRequest a51 = null; AUTOFILL_HINT_USERNAME a52 = null; AUTOFILL_HINT_PASSWORD a53 = null; AUTOFILL_HINT_NEW_USERNAME a54 = null; AUTOFILL_HINT_NEW_PASSWORD a55 = null; AUTOFILL_HINT_EMAIL_ADDRESS a56 = null; AUTOFILL_HINT_PERSON_NAME a57 = null; AUTOFILL_HINT_PHONE a58 = null; AUTOFILL_HINT_POSTAL_ADDRESS a59 = null; AUTOFILL_HINT_POSTAL_CODE a60 = null; AUTOFILL_HINT_CREDIT_CARD_NUMBER a61 = null; AUTOFILL_HINT_CREDIT_CARD_SECURITY_CODE a62 = null; AUTOFILL_HINT_CREDIT_CARD_EXPIRATION_DATE a63 = null; AUTOFILL_HINT_SMS_OTP a64 = null; IMPORTANT_FOR_AUTOFILL_AUTO a65 = null; IMPORTANT_FOR_AUTOFILL_YES a66 = null; IMPORTANT_FOR_AUTOFILL_NO a67 = null; IMPORTANT_FOR_AUTOFILL_YES_EXCLUDE_DESCENDANTS a68 = null; IMPORTANT_FOR_AUTOFILL_NO_EXCLUDE_DESCENDANTS a69 = null; AUTOFILL_TYPE_TEXT a70 = null; AUTOFILL_TYPE_LIST a71 = null; AUTOFILL_TYPE_DATE a72 = null; AUTOFILL_TYPE_TOGGLE a73 = null; SAVE_DATA_TYPE_USERNAME a74 = null; SAVE_DATA_TYPE_PASSWORD a75 = null; autofill a76 = null; password a77 = null; username a78 = null; android a79 = null; androidx a80 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("AutofillManager", "null", "AutofillService", "null", "FillRequest", "null", "FillResponse", "null", "Dataset", "null", "RegexValidator", "null", "LuhnChecksumValidator", "null", "CharSequenceTransformation", "null", "DateTransformation", "null", "TextValueSanitizer", "null", "LocalAutofillManager", "null", "ContentType", "null", "ContentDataType", "null", "FillableData", "null", "requestAutofillForNode", "null", "cancelAutofillForNode", "null", "performAutofill", "null", "EXTRA_FILL_RESPONSE", "null", "EXTRA_AUTHENTICATION_RESULT", "null", "EXTRA_ASSIST_STRUCTURE", "null", "ACTION_REQUEST_SET_AUTOFILL_SERVICE", "null", "BIND_AUTOFILL_SERVICE", "null", "FLAG_MANUAL_REQUEST", "null", "FLAG_COMPATIBILITY_MODE_REQUEST", "null", "SAVE_DATA_TYPE_EMAIL_ADDRESS", "null", "SAVE_DATA_TYPE_CREDIT_CARD", "null", "SAVE_DATA_TYPE_ADDRESS", "null", "SAVE_DATA_TYPE_GENERIC", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("AutofillManager a0 = null; AutofillService a1 = null; FillRequest a2 = null; FillResponse a3 = null; Dataset a4 = null; RegexValidator a5 = null; LuhnChecksumValidator a6 = null; CharSequenceTransformation a7 = null; DateTransformation a8 = null; TextValueSanitizer a9 = null; LocalAutofillManager a10 = null; ContentType a11 = null; ContentDataType a12 = null; FillableData a13 = null; requestAutofillForNode a14 = null; cancelAutofillForNode a15 = null; performAutofill a16 = null; EXTRA_FILL_RESPONSE a17 = null; EXTRA_AUTHENTICATION_RESULT a18 = null; EXTRA_ASSIST_STRUCTURE a19 = null; ACTION_REQUEST_SET_AUTOFILL_SERVICE a20 = null; BIND_AUTOFILL_SERVICE a21 = null; FLAG_MANUAL_REQUEST a22 = null; FLAG_COMPATIBILITY_MODE_REQUEST a23 = null; SAVE_DATA_TYPE_EMAIL_ADDRESS a24 = null; SAVE_DATA_TYPE_CREDIT_CARD a25 = null; SAVE_DATA_TYPE_ADDRESS a26 = null; SAVE_DATA_TYPE_GENERIC a27 = null; autofill a28 = null; password a29 = null; username a30 = null; android a31 = null; androidx a32 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("AutofillManager a0 = null; AutofillService a1 = null; FillRequest a2 = null; FillResponse a3 = null; Dataset a4 = null; RegexValidator a5 = null; LuhnChecksumValidator a6 = null; CharSequenceTransformation a7 = null; DateTransformation a8 = null; TextValueSanitizer a9 = null; LocalAutofillManager a10 = null; ContentType a11 = null; ContentDataType a12 = null; FillableData a13 = null; requestAutofillForNode a14 = null; cancelAutofillForNode a15 = null; performAutofill a16 = null; EXTRA_FILL_RESPONSE a17 = null; EXTRA_AUTHENTICATION_RESULT a18 = null; EXTRA_ASSIST_STRUCTURE a19 = null; ACTION_REQUEST_SET_AUTOFILL_SERVICE a20 = null; BIND_AUTOFILL_SERVICE a21 = null; FLAG_MANUAL_REQUEST a22 = null; FLAG_COMPATIBILITY_MODE_REQUEST a23 = null; SAVE_DATA_TYPE_EMAIL_ADDRESS a24 = null; SAVE_DATA_TYPE_CREDIT_CARD a25 = null; SAVE_DATA_TYPE_ADDRESS a26 = null; SAVE_DATA_TYPE_GENERIC a27 = null; autofill a28 = null; password a29 = null; username a30 = null; android a31 = null; androidx a32 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("var", "ASAuthorizationPasswordProvider", "var", "ASCredentialProviderViewController", "var", "ASCredentialProviderExtensionContext", "var", "ASCredentialIdentityStore", "var", "ASCredentialIdentityStoreState", "var", "ASPasswordCredentialIdentity", "var", "ASCredentialServiceIdentifier", "var", "ASPasswordCredential", "var", "ASAuthorizationPasswordCredential", "var", "ASAuthorizationPasswordRequest", "var", "ASOneTimeCodeCredential", "var", "UITextContentType", "var", "prepareCredentialList", "var", "provideCredentialWithoutUserInteraction", "var", "prepareInterfaceToProvideCredential", "var", "prepareInterfaceForExtensionConfiguration", "var", "saveCredentialIdentities", "var", "removeCredentialIdentities", "var", "removeAllCredentialIdentities", "var", "replaceCredentialIdentities", "var", "completeExtensionConfigurationRequest", "var", "completeAssertionRequest", "var", "completeRegistrationRequest", "var", "completeOneTimeCodeRequest", "var", "var", "var", "var", "var", "emailAddress", "var", "var", "let", "true"),
            keywords("var a0: ASAuthorizationPasswordProvider = x; var a1: ASCredentialProviderViewController = x; var a2: ASCredentialProviderExtensionContext = x; var a3: ASCredentialIdentityStore = x; var a4: ASCredentialIdentityStoreState = x; var a5: ASPasswordCredentialIdentity = x; var a6: ASCredentialServiceIdentifier = x; var a7: ASPasswordCredential = x; var a8: ASAuthorizationPasswordCredential = x; var a9: ASAuthorizationPasswordRequest = x; var a10: ASOneTimeCodeCredential = x; var a11: UITextContentType = x; var a12: prepareCredentialList = x; var a13: provideCredentialWithoutUserInteraction = x; var a14: prepareInterfaceToProvideCredential = x; var a15: prepareInterfaceForExtensionConfiguration = x; var a16: saveCredentialIdentities = x; var a17: removeCredentialIdentities = x; var a18: removeAllCredentialIdentities = x; var a19: replaceCredentialIdentities = x; var a20: completeExtensionConfigurationRequest = x; var a21: completeAssertionRequest = x; var a22: completeRegistrationRequest = x; var a23: completeOneTimeCodeRequest = x; var a24: username = x; var a25: password = x; var a26: newPassword = x; var a27: oneTimeCode = x; var a28: emailAddress = x; var a29: authenticationservices = x; var a30: autofill = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ASAuthorizationPasswordProvider = x; var a1: ASCredentialProviderViewController = x; var a2: ASCredentialProviderExtensionContext = x; var a3: ASCredentialIdentityStore = x; var a4: ASCredentialIdentityStoreState = x; var a5: ASPasswordCredentialIdentity = x; var a6: ASCredentialServiceIdentifier = x; var a7: ASPasswordCredential = x; var a8: ASAuthorizationPasswordCredential = x; var a9: ASAuthorizationPasswordRequest = x; var a10: ASOneTimeCodeCredential = x; var a11: UITextContentType = x; var a12: prepareCredentialList = x; var a13: provideCredentialWithoutUserInteraction = x; var a14: prepareInterfaceToProvideCredential = x; var a15: prepareInterfaceForExtensionConfiguration = x; var a16: saveCredentialIdentities = x; var a17: removeCredentialIdentities = x; var a18: removeAllCredentialIdentities = x; var a19: replaceCredentialIdentities = x; var a20: completeExtensionConfigurationRequest = x; var a21: completeAssertionRequest = x; var a22: completeRegistrationRequest = x; var a23: completeOneTimeCodeRequest = x; var a24: username = x; var a25: password = x; var a26: newPassword = x; var a27: oneTimeCode = x; var a28: emailAddress = x; var a29: authenticationservices = x; var a30: autofill = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "ASAuthorizationPasswordProvider", "var", "ASCredentialProviderViewController", "var", "ASCredentialIdentityStore", "var", "ASCredentialUpdater", "var", "ASSettingsHelper", "var", "ASExtensionErrorDomain", "var", "ASOneTimeCodeCredentialIdentity", "var", "supportsIncrementalAuthorization", "var", "prepareCredentialList", "var", "saveCredentialIdentities", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: ASAuthorizationPasswordProvider = x; var a1: ASCredentialProviderViewController = x; var a2: ASCredentialIdentityStore = x; var a3: ASCredentialUpdater = x; var a4: ASSettingsHelper = x; var a5: ASExtensionErrorDomain = x; var a6: ASOneTimeCodeCredentialIdentity = x; var a7: supportsIncrementalAuthorization = x; var a8: prepareCredentialList = x; var a9: saveCredentialIdentities = x; var a10: username = x; var a11: password = x; var a12: newPassword = x; var a13: authenticationservices = x; var a14: autofill = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ASAuthorizationPasswordProvider = x; var a1: ASCredentialProviderViewController = x; var a2: ASCredentialIdentityStore = x; var a3: ASCredentialUpdater = x; var a4: ASSettingsHelper = x; var a5: ASExtensionErrorDomain = x; var a6: ASOneTimeCodeCredentialIdentity = x; var a7: supportsIncrementalAuthorization = x; var a8: prepareCredentialList = x; var a9: saveCredentialIdentities = x; var a10: username = x; var a11: password = x; var a12: newPassword = x; var a13: authenticationservices = x; var a14: autofill = x; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun autofill370JsScalaGroovyObjc() {
        // v0.1.370 autofill audit: JS autocomplete dyes as before and AutofillManager stays plain, Scala AutofillManager, Groovy AutofillManager, ObjC ASAuthorizationPasswordProvider and sharedStore.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "PasswordCredential", "const", "PublicKeyCredential", "const", "FederatedCredential", "const", "autocomplete", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = AutofillManager; const a1 = AutofillService; const a2 = ASAuthorizationPasswordProvider; const a3 = ASCredentialIdentityStore; const a4 = AutofillGroup; const a5 = AutofillHints; const a6 = PasswordCredential; const a7 = PublicKeyCredential; const a8 = FederatedCredential; const a9 = autocomplete; const a10 = autofillHints; const a11 = autofill; const a12 = password; const a13 = username; const a14 = window; const a15 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = AutofillManager; const a1 = AutofillService; const a2 = ASAuthorizationPasswordProvider; const a3 = ASCredentialIdentityStore; const a4 = AutofillGroup; const a5 = AutofillHints; const a6 = PasswordCredential; const a7 = PublicKeyCredential; const a8 = FederatedCredential; const a9 = autocomplete; const a10 = autofillHints; const a11 = autofill; const a12 = password; const a13 = username; const a14 = window; const a15 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "PasswordCredential", "const", "autocomplete", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = AutofillManager; const a1 = ASAuthorizationPasswordProvider; const a2 = ASCredentialIdentityStore; const a3 = PasswordCredential; const a4 = autocomplete; const a5 = autofill; const a6 = password; const a7 = username; const a8 = window; const a9 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = AutofillManager; const a1 = ASAuthorizationPasswordProvider; const a2 = ASCredentialIdentityStore; const a3 = PasswordCredential; const a4 = autocomplete; const a5 = autofill; const a6 = password; const a7 = username; const a8 = window; const a9 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "PasswordCredential", "let", "PublicKeyCredential", "let", "FederatedCredential", "let", "autocomplete", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: AutofillManager = x; let a1: AutofillService = x; let a2: ASAuthorizationPasswordProvider = x; let a3: ASCredentialIdentityStore = x; let a4: AutofillGroup = x; let a5: AutofillHints = x; let a6: PasswordCredential = x; let a7: PublicKeyCredential = x; let a8: FederatedCredential = x; let a9: autocomplete = x; let a10: autofillHints = x; let a11: autofill = x; let a12: password = x; let a13: username = x; let a14: window = x; let a15: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: AutofillManager = x; let a1: AutofillService = x; let a2: ASAuthorizationPasswordProvider = x; let a3: ASCredentialIdentityStore = x; let a4: AutofillGroup = x; let a5: AutofillHints = x; let a6: PasswordCredential = x; let a7: PublicKeyCredential = x; let a8: FederatedCredential = x; let a9: autocomplete = x; let a10: autofillHints = x; let a11: autofill = x; let a12: password = x; let a13: username = x; let a14: window = x; let a15: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "PasswordCredential", "let", "autocomplete", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: AutofillManager = x; let a1: ASAuthorizationPasswordProvider = x; let a2: ASCredentialIdentityStore = x; let a3: PasswordCredential = x; let a4: autocomplete = x; let a5: autofill = x; let a6: password = x; let a7: username = x; let a8: window = x; let a9: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: AutofillManager = x; let a1: ASAuthorizationPasswordProvider = x; let a2: ASCredentialIdentityStore = x; let a3: PasswordCredential = x; let a4: autocomplete = x; let a5: autofill = x; let a6: password = x; let a7: username = x; let a8: window = x; let a9: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("val", "AutofillManager", "null", "val", "AutofillService", "null", "val", "AutofillCallback", "null", "val", "AutofillId", "null", "val", "AutofillValue", "null", "val", "FillRequest", "null", "val", "FillResponse", "null", "val", "FillContext", "null", "val", "FillCallback", "null", "val", "FillEventHistory", "null", "val", "SaveRequest", "null", "val", "SaveInfo", "null", "val", "SaveCallback", "null", "val", "Dataset", "null", "val", "InlinePresentation", "null", "val", "InlineSuggestionsRequest", "null", "val", "UserData", "null", "val", "FieldClassification", "null", "val", "AssistStructure", "null", "val", "ViewStructure", "null", "val", "ViewNode", "null", "val", "WindowNode", "null", "val", "HtmlInfo", "null", "val", "HintConstants", "null", "val", "AutofillNode", "null", "val", "AutofillTree", "null", "val", "AutofillType", "null", "val", "LocalAutofill", "null", "val", "LocalAutofillTree", "null", "val", "CredentialManager", "null", "val", "PasswordCredential", "null", "val", "GetCredentialRequest", "null", "val", "onFillRequest", "null", "val", "onSaveRequest", "null", "val", "getFillEventHistory", "null", "val", "requestAutofill", "null", "val", "notifyViewEntered", "null", "val", "notifyViewExited", "null", "val", "notifyValueChanged", "null", "val", "registerCallback", "null", "val", "unregisterCallback", "null", "val", "hasEnabledAutofillServices", "null", "val", "isAutofillSupported", "null", "val", "disableAutofillServices", "null", "val", "getAutofillServiceComponentName", "null", "val", "setAutofillHints", "null", "val", "getAutofillHints", "null", "val", "setImportantForAutofill", "null", "val", "addDataset", "null", "val", "setSaveInfo", "null", "val", "getFillContexts", "null", "val", "getInlineSuggestionsRequest", "null", "val", "AUTOFILL_HINT_USERNAME", "null", "val", "AUTOFILL_HINT_PASSWORD", "null", "val", "AUTOFILL_HINT_NEW_USERNAME", "null", "val", "AUTOFILL_HINT_NEW_PASSWORD", "null", "val", "AUTOFILL_HINT_EMAIL_ADDRESS", "null", "val", "AUTOFILL_HINT_PERSON_NAME", "null", "val", "AUTOFILL_HINT_PHONE", "null", "val", "AUTOFILL_HINT_POSTAL_ADDRESS", "null", "val", "AUTOFILL_HINT_POSTAL_CODE", "null", "val", "AUTOFILL_HINT_CREDIT_CARD_NUMBER", "null", "val", "AUTOFILL_HINT_CREDIT_CARD_SECURITY_CODE", "null", "val", "AUTOFILL_HINT_CREDIT_CARD_EXPIRATION_DATE", "null", "val", "AUTOFILL_HINT_SMS_OTP", "null", "val", "IMPORTANT_FOR_AUTOFILL_AUTO", "null", "val", "IMPORTANT_FOR_AUTOFILL_YES", "null", "val", "IMPORTANT_FOR_AUTOFILL_NO", "null", "val", "IMPORTANT_FOR_AUTOFILL_YES_EXCLUDE_DESCENDANTS", "null", "val", "IMPORTANT_FOR_AUTOFILL_NO_EXCLUDE_DESCENDANTS", "null", "val", "AUTOFILL_TYPE_TEXT", "null", "val", "AUTOFILL_TYPE_LIST", "null", "val", "AUTOFILL_TYPE_DATE", "null", "val", "AUTOFILL_TYPE_TOGGLE", "null", "val", "SAVE_DATA_TYPE_USERNAME", "null", "val", "SAVE_DATA_TYPE_PASSWORD", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: AutofillManager = null; val a1: AutofillService = null; val a2: AutofillCallback = null; val a3: AutofillId = null; val a4: AutofillValue = null; val a5: FillRequest = null; val a6: FillResponse = null; val a7: FillContext = null; val a8: FillCallback = null; val a9: FillEventHistory = null; val a10: SaveRequest = null; val a11: SaveInfo = null; val a12: SaveCallback = null; val a13: Dataset = null; val a14: InlinePresentation = null; val a15: InlineSuggestionsRequest = null; val a16: UserData = null; val a17: FieldClassification = null; val a18: AssistStructure = null; val a19: ViewStructure = null; val a20: ViewNode = null; val a21: WindowNode = null; val a22: HtmlInfo = null; val a23: HintConstants = null; val a24: AutofillNode = null; val a25: AutofillTree = null; val a26: AutofillType = null; val a27: LocalAutofill = null; val a28: LocalAutofillTree = null; val a29: CredentialManager = null; val a30: PasswordCredential = null; val a31: GetCredentialRequest = null; val a32: onFillRequest = null; val a33: onSaveRequest = null; val a34: getFillEventHistory = null; val a35: requestAutofill = null; val a36: notifyViewEntered = null; val a37: notifyViewExited = null; val a38: notifyValueChanged = null; val a39: registerCallback = null; val a40: unregisterCallback = null; val a41: hasEnabledAutofillServices = null; val a42: isAutofillSupported = null; val a43: disableAutofillServices = null; val a44: getAutofillServiceComponentName = null; val a45: setAutofillHints = null; val a46: getAutofillHints = null; val a47: setImportantForAutofill = null; val a48: addDataset = null; val a49: setSaveInfo = null; val a50: getFillContexts = null; val a51: getInlineSuggestionsRequest = null; val a52: AUTOFILL_HINT_USERNAME = null; val a53: AUTOFILL_HINT_PASSWORD = null; val a54: AUTOFILL_HINT_NEW_USERNAME = null; val a55: AUTOFILL_HINT_NEW_PASSWORD = null; val a56: AUTOFILL_HINT_EMAIL_ADDRESS = null; val a57: AUTOFILL_HINT_PERSON_NAME = null; val a58: AUTOFILL_HINT_PHONE = null; val a59: AUTOFILL_HINT_POSTAL_ADDRESS = null; val a60: AUTOFILL_HINT_POSTAL_CODE = null; val a61: AUTOFILL_HINT_CREDIT_CARD_NUMBER = null; val a62: AUTOFILL_HINT_CREDIT_CARD_SECURITY_CODE = null; val a63: AUTOFILL_HINT_CREDIT_CARD_EXPIRATION_DATE = null; val a64: AUTOFILL_HINT_SMS_OTP = null; val a65: IMPORTANT_FOR_AUTOFILL_AUTO = null; val a66: IMPORTANT_FOR_AUTOFILL_YES = null; val a67: IMPORTANT_FOR_AUTOFILL_NO = null; val a68: IMPORTANT_FOR_AUTOFILL_YES_EXCLUDE_DESCENDANTS = null; val a69: IMPORTANT_FOR_AUTOFILL_NO_EXCLUDE_DESCENDANTS = null; val a70: AUTOFILL_TYPE_TEXT = null; val a71: AUTOFILL_TYPE_LIST = null; val a72: AUTOFILL_TYPE_DATE = null; val a73: AUTOFILL_TYPE_TOGGLE = null; val a74: SAVE_DATA_TYPE_USERNAME = null; val a75: SAVE_DATA_TYPE_PASSWORD = null; val a76: autofill = null; val a77: password = null; val a78: username = null; val a79: android = null; val a80: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AutofillManager = null; val a1: AutofillService = null; val a2: AutofillCallback = null; val a3: AutofillId = null; val a4: AutofillValue = null; val a5: FillRequest = null; val a6: FillResponse = null; val a7: FillContext = null; val a8: FillCallback = null; val a9: FillEventHistory = null; val a10: SaveRequest = null; val a11: SaveInfo = null; val a12: SaveCallback = null; val a13: Dataset = null; val a14: InlinePresentation = null; val a15: InlineSuggestionsRequest = null; val a16: UserData = null; val a17: FieldClassification = null; val a18: AssistStructure = null; val a19: ViewStructure = null; val a20: ViewNode = null; val a21: WindowNode = null; val a22: HtmlInfo = null; val a23: HintConstants = null; val a24: AutofillNode = null; val a25: AutofillTree = null; val a26: AutofillType = null; val a27: LocalAutofill = null; val a28: LocalAutofillTree = null; val a29: CredentialManager = null; val a30: PasswordCredential = null; val a31: GetCredentialRequest = null; val a32: onFillRequest = null; val a33: onSaveRequest = null; val a34: getFillEventHistory = null; val a35: requestAutofill = null; val a36: notifyViewEntered = null; val a37: notifyViewExited = null; val a38: notifyValueChanged = null; val a39: registerCallback = null; val a40: unregisterCallback = null; val a41: hasEnabledAutofillServices = null; val a42: isAutofillSupported = null; val a43: disableAutofillServices = null; val a44: getAutofillServiceComponentName = null; val a45: setAutofillHints = null; val a46: getAutofillHints = null; val a47: setImportantForAutofill = null; val a48: addDataset = null; val a49: setSaveInfo = null; val a50: getFillContexts = null; val a51: getInlineSuggestionsRequest = null; val a52: AUTOFILL_HINT_USERNAME = null; val a53: AUTOFILL_HINT_PASSWORD = null; val a54: AUTOFILL_HINT_NEW_USERNAME = null; val a55: AUTOFILL_HINT_NEW_PASSWORD = null; val a56: AUTOFILL_HINT_EMAIL_ADDRESS = null; val a57: AUTOFILL_HINT_PERSON_NAME = null; val a58: AUTOFILL_HINT_PHONE = null; val a59: AUTOFILL_HINT_POSTAL_ADDRESS = null; val a60: AUTOFILL_HINT_POSTAL_CODE = null; val a61: AUTOFILL_HINT_CREDIT_CARD_NUMBER = null; val a62: AUTOFILL_HINT_CREDIT_CARD_SECURITY_CODE = null; val a63: AUTOFILL_HINT_CREDIT_CARD_EXPIRATION_DATE = null; val a64: AUTOFILL_HINT_SMS_OTP = null; val a65: IMPORTANT_FOR_AUTOFILL_AUTO = null; val a66: IMPORTANT_FOR_AUTOFILL_YES = null; val a67: IMPORTANT_FOR_AUTOFILL_NO = null; val a68: IMPORTANT_FOR_AUTOFILL_YES_EXCLUDE_DESCENDANTS = null; val a69: IMPORTANT_FOR_AUTOFILL_NO_EXCLUDE_DESCENDANTS = null; val a70: AUTOFILL_TYPE_TEXT = null; val a71: AUTOFILL_TYPE_LIST = null; val a72: AUTOFILL_TYPE_DATE = null; val a73: AUTOFILL_TYPE_TOGGLE = null; val a74: SAVE_DATA_TYPE_USERNAME = null; val a75: SAVE_DATA_TYPE_PASSWORD = null; val a76: autofill = null; val a77: password = null; val a78: username = null; val a79: android = null; val a80: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "AutofillManager", "null", "val", "AutofillService", "null", "val", "FillRequest", "null", "val", "FillResponse", "null", "val", "Dataset", "null", "val", "RegexValidator", "null", "val", "LuhnChecksumValidator", "null", "val", "CharSequenceTransformation", "null", "val", "DateTransformation", "null", "val", "TextValueSanitizer", "null", "val", "LocalAutofillManager", "null", "val", "ContentType", "null", "val", "ContentDataType", "null", "val", "FillableData", "null", "val", "requestAutofillForNode", "null", "val", "cancelAutofillForNode", "null", "val", "performAutofill", "null", "val", "EXTRA_FILL_RESPONSE", "null", "val", "EXTRA_AUTHENTICATION_RESULT", "null", "val", "EXTRA_ASSIST_STRUCTURE", "null", "val", "ACTION_REQUEST_SET_AUTOFILL_SERVICE", "null", "val", "BIND_AUTOFILL_SERVICE", "null", "val", "FLAG_MANUAL_REQUEST", "null", "val", "FLAG_COMPATIBILITY_MODE_REQUEST", "null", "val", "SAVE_DATA_TYPE_EMAIL_ADDRESS", "null", "val", "SAVE_DATA_TYPE_CREDIT_CARD", "null", "val", "SAVE_DATA_TYPE_ADDRESS", "null", "val", "SAVE_DATA_TYPE_GENERIC", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: AutofillManager = null; val a1: AutofillService = null; val a2: FillRequest = null; val a3: FillResponse = null; val a4: Dataset = null; val a5: RegexValidator = null; val a6: LuhnChecksumValidator = null; val a7: CharSequenceTransformation = null; val a8: DateTransformation = null; val a9: TextValueSanitizer = null; val a10: LocalAutofillManager = null; val a11: ContentType = null; val a12: ContentDataType = null; val a13: FillableData = null; val a14: requestAutofillForNode = null; val a15: cancelAutofillForNode = null; val a16: performAutofill = null; val a17: EXTRA_FILL_RESPONSE = null; val a18: EXTRA_AUTHENTICATION_RESULT = null; val a19: EXTRA_ASSIST_STRUCTURE = null; val a20: ACTION_REQUEST_SET_AUTOFILL_SERVICE = null; val a21: BIND_AUTOFILL_SERVICE = null; val a22: FLAG_MANUAL_REQUEST = null; val a23: FLAG_COMPATIBILITY_MODE_REQUEST = null; val a24: SAVE_DATA_TYPE_EMAIL_ADDRESS = null; val a25: SAVE_DATA_TYPE_CREDIT_CARD = null; val a26: SAVE_DATA_TYPE_ADDRESS = null; val a27: SAVE_DATA_TYPE_GENERIC = null; val a28: autofill = null; val a29: password = null; val a30: username = null; val a31: android = null; val a32: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AutofillManager = null; val a1: AutofillService = null; val a2: FillRequest = null; val a3: FillResponse = null; val a4: Dataset = null; val a5: RegexValidator = null; val a6: LuhnChecksumValidator = null; val a7: CharSequenceTransformation = null; val a8: DateTransformation = null; val a9: TextValueSanitizer = null; val a10: LocalAutofillManager = null; val a11: ContentType = null; val a12: ContentDataType = null; val a13: FillableData = null; val a14: requestAutofillForNode = null; val a15: cancelAutofillForNode = null; val a16: performAutofill = null; val a17: EXTRA_FILL_RESPONSE = null; val a18: EXTRA_AUTHENTICATION_RESULT = null; val a19: EXTRA_ASSIST_STRUCTURE = null; val a20: ACTION_REQUEST_SET_AUTOFILL_SERVICE = null; val a21: BIND_AUTOFILL_SERVICE = null; val a22: FLAG_MANUAL_REQUEST = null; val a23: FLAG_COMPATIBILITY_MODE_REQUEST = null; val a24: SAVE_DATA_TYPE_EMAIL_ADDRESS = null; val a25: SAVE_DATA_TYPE_CREDIT_CARD = null; val a26: SAVE_DATA_TYPE_ADDRESS = null; val a27: SAVE_DATA_TYPE_GENERIC = null; val a28: autofill = null; val a29: password = null; val a30: username = null; val a31: android = null; val a32: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("AutofillManager", "null", "AutofillService", "null", "AutofillCallback", "null", "AutofillId", "null", "AutofillValue", "null", "FillRequest", "null", "FillResponse", "null", "FillContext", "null", "FillCallback", "null", "FillEventHistory", "null", "SaveRequest", "null", "SaveInfo", "null", "SaveCallback", "null", "Dataset", "null", "InlinePresentation", "null", "InlineSuggestionsRequest", "null", "UserData", "null", "FieldClassification", "null", "AssistStructure", "null", "ViewStructure", "null", "ViewNode", "null", "WindowNode", "null", "HtmlInfo", "null", "HintConstants", "null", "AutofillNode", "null", "AutofillTree", "null", "AutofillType", "null", "LocalAutofill", "null", "LocalAutofillTree", "null", "CredentialManager", "null", "PasswordCredential", "null", "GetCredentialRequest", "null", "onFillRequest", "null", "onSaveRequest", "null", "getFillEventHistory", "null", "requestAutofill", "null", "notifyViewEntered", "null", "notifyViewExited", "null", "notifyValueChanged", "null", "registerCallback", "null", "unregisterCallback", "null", "hasEnabledAutofillServices", "null", "isAutofillSupported", "null", "disableAutofillServices", "null", "getAutofillServiceComponentName", "null", "setAutofillHints", "null", "getAutofillHints", "null", "setImportantForAutofill", "null", "addDataset", "null", "setSaveInfo", "null", "getFillContexts", "null", "getInlineSuggestionsRequest", "null", "AUTOFILL_HINT_USERNAME", "null", "AUTOFILL_HINT_PASSWORD", "null", "AUTOFILL_HINT_NEW_USERNAME", "null", "AUTOFILL_HINT_NEW_PASSWORD", "null", "AUTOFILL_HINT_EMAIL_ADDRESS", "null", "AUTOFILL_HINT_PERSON_NAME", "null", "AUTOFILL_HINT_PHONE", "null", "AUTOFILL_HINT_POSTAL_ADDRESS", "null", "AUTOFILL_HINT_POSTAL_CODE", "null", "AUTOFILL_HINT_CREDIT_CARD_NUMBER", "null", "AUTOFILL_HINT_CREDIT_CARD_SECURITY_CODE", "null", "AUTOFILL_HINT_CREDIT_CARD_EXPIRATION_DATE", "null", "AUTOFILL_HINT_SMS_OTP", "null", "IMPORTANT_FOR_AUTOFILL_AUTO", "null", "IMPORTANT_FOR_AUTOFILL_YES", "null", "IMPORTANT_FOR_AUTOFILL_NO", "null", "IMPORTANT_FOR_AUTOFILL_YES_EXCLUDE_DESCENDANTS", "null", "IMPORTANT_FOR_AUTOFILL_NO_EXCLUDE_DESCENDANTS", "null", "AUTOFILL_TYPE_TEXT", "null", "AUTOFILL_TYPE_LIST", "null", "AUTOFILL_TYPE_DATE", "null", "AUTOFILL_TYPE_TOGGLE", "null", "SAVE_DATA_TYPE_USERNAME", "null", "SAVE_DATA_TYPE_PASSWORD", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("AutofillManager a0 = null; AutofillService a1 = null; AutofillCallback a2 = null; AutofillId a3 = null; AutofillValue a4 = null; FillRequest a5 = null; FillResponse a6 = null; FillContext a7 = null; FillCallback a8 = null; FillEventHistory a9 = null; SaveRequest a10 = null; SaveInfo a11 = null; SaveCallback a12 = null; Dataset a13 = null; InlinePresentation a14 = null; InlineSuggestionsRequest a15 = null; UserData a16 = null; FieldClassification a17 = null; AssistStructure a18 = null; ViewStructure a19 = null; ViewNode a20 = null; WindowNode a21 = null; HtmlInfo a22 = null; HintConstants a23 = null; AutofillNode a24 = null; AutofillTree a25 = null; AutofillType a26 = null; LocalAutofill a27 = null; LocalAutofillTree a28 = null; CredentialManager a29 = null; PasswordCredential a30 = null; GetCredentialRequest a31 = null; onFillRequest a32 = null; onSaveRequest a33 = null; getFillEventHistory a34 = null; requestAutofill a35 = null; notifyViewEntered a36 = null; notifyViewExited a37 = null; notifyValueChanged a38 = null; registerCallback a39 = null; unregisterCallback a40 = null; hasEnabledAutofillServices a41 = null; isAutofillSupported a42 = null; disableAutofillServices a43 = null; getAutofillServiceComponentName a44 = null; setAutofillHints a45 = null; getAutofillHints a46 = null; setImportantForAutofill a47 = null; addDataset a48 = null; setSaveInfo a49 = null; getFillContexts a50 = null; getInlineSuggestionsRequest a51 = null; AUTOFILL_HINT_USERNAME a52 = null; AUTOFILL_HINT_PASSWORD a53 = null; AUTOFILL_HINT_NEW_USERNAME a54 = null; AUTOFILL_HINT_NEW_PASSWORD a55 = null; AUTOFILL_HINT_EMAIL_ADDRESS a56 = null; AUTOFILL_HINT_PERSON_NAME a57 = null; AUTOFILL_HINT_PHONE a58 = null; AUTOFILL_HINT_POSTAL_ADDRESS a59 = null; AUTOFILL_HINT_POSTAL_CODE a60 = null; AUTOFILL_HINT_CREDIT_CARD_NUMBER a61 = null; AUTOFILL_HINT_CREDIT_CARD_SECURITY_CODE a62 = null; AUTOFILL_HINT_CREDIT_CARD_EXPIRATION_DATE a63 = null; AUTOFILL_HINT_SMS_OTP a64 = null; IMPORTANT_FOR_AUTOFILL_AUTO a65 = null; IMPORTANT_FOR_AUTOFILL_YES a66 = null; IMPORTANT_FOR_AUTOFILL_NO a67 = null; IMPORTANT_FOR_AUTOFILL_YES_EXCLUDE_DESCENDANTS a68 = null; IMPORTANT_FOR_AUTOFILL_NO_EXCLUDE_DESCENDANTS a69 = null; AUTOFILL_TYPE_TEXT a70 = null; AUTOFILL_TYPE_LIST a71 = null; AUTOFILL_TYPE_DATE a72 = null; AUTOFILL_TYPE_TOGGLE a73 = null; SAVE_DATA_TYPE_USERNAME a74 = null; SAVE_DATA_TYPE_PASSWORD a75 = null; autofill a76 = null; password a77 = null; username a78 = null; android a79 = null; androidx a80 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("AutofillManager a0 = null; AutofillService a1 = null; AutofillCallback a2 = null; AutofillId a3 = null; AutofillValue a4 = null; FillRequest a5 = null; FillResponse a6 = null; FillContext a7 = null; FillCallback a8 = null; FillEventHistory a9 = null; SaveRequest a10 = null; SaveInfo a11 = null; SaveCallback a12 = null; Dataset a13 = null; InlinePresentation a14 = null; InlineSuggestionsRequest a15 = null; UserData a16 = null; FieldClassification a17 = null; AssistStructure a18 = null; ViewStructure a19 = null; ViewNode a20 = null; WindowNode a21 = null; HtmlInfo a22 = null; HintConstants a23 = null; AutofillNode a24 = null; AutofillTree a25 = null; AutofillType a26 = null; LocalAutofill a27 = null; LocalAutofillTree a28 = null; CredentialManager a29 = null; PasswordCredential a30 = null; GetCredentialRequest a31 = null; onFillRequest a32 = null; onSaveRequest a33 = null; getFillEventHistory a34 = null; requestAutofill a35 = null; notifyViewEntered a36 = null; notifyViewExited a37 = null; notifyValueChanged a38 = null; registerCallback a39 = null; unregisterCallback a40 = null; hasEnabledAutofillServices a41 = null; isAutofillSupported a42 = null; disableAutofillServices a43 = null; getAutofillServiceComponentName a44 = null; setAutofillHints a45 = null; getAutofillHints a46 = null; setImportantForAutofill a47 = null; addDataset a48 = null; setSaveInfo a49 = null; getFillContexts a50 = null; getInlineSuggestionsRequest a51 = null; AUTOFILL_HINT_USERNAME a52 = null; AUTOFILL_HINT_PASSWORD a53 = null; AUTOFILL_HINT_NEW_USERNAME a54 = null; AUTOFILL_HINT_NEW_PASSWORD a55 = null; AUTOFILL_HINT_EMAIL_ADDRESS a56 = null; AUTOFILL_HINT_PERSON_NAME a57 = null; AUTOFILL_HINT_PHONE a58 = null; AUTOFILL_HINT_POSTAL_ADDRESS a59 = null; AUTOFILL_HINT_POSTAL_CODE a60 = null; AUTOFILL_HINT_CREDIT_CARD_NUMBER a61 = null; AUTOFILL_HINT_CREDIT_CARD_SECURITY_CODE a62 = null; AUTOFILL_HINT_CREDIT_CARD_EXPIRATION_DATE a63 = null; AUTOFILL_HINT_SMS_OTP a64 = null; IMPORTANT_FOR_AUTOFILL_AUTO a65 = null; IMPORTANT_FOR_AUTOFILL_YES a66 = null; IMPORTANT_FOR_AUTOFILL_NO a67 = null; IMPORTANT_FOR_AUTOFILL_YES_EXCLUDE_DESCENDANTS a68 = null; IMPORTANT_FOR_AUTOFILL_NO_EXCLUDE_DESCENDANTS a69 = null; AUTOFILL_TYPE_TEXT a70 = null; AUTOFILL_TYPE_LIST a71 = null; AUTOFILL_TYPE_DATE a72 = null; AUTOFILL_TYPE_TOGGLE a73 = null; SAVE_DATA_TYPE_USERNAME a74 = null; SAVE_DATA_TYPE_PASSWORD a75 = null; autofill a76 = null; password a77 = null; username a78 = null; android a79 = null; androidx a80 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("AutofillManager", "null", "AutofillService", "null", "FillRequest", "null", "FillResponse", "null", "Dataset", "null", "RegexValidator", "null", "LuhnChecksumValidator", "null", "CharSequenceTransformation", "null", "DateTransformation", "null", "TextValueSanitizer", "null", "LocalAutofillManager", "null", "ContentType", "null", "ContentDataType", "null", "FillableData", "null", "requestAutofillForNode", "null", "cancelAutofillForNode", "null", "performAutofill", "null", "EXTRA_FILL_RESPONSE", "null", "EXTRA_AUTHENTICATION_RESULT", "null", "EXTRA_ASSIST_STRUCTURE", "null", "ACTION_REQUEST_SET_AUTOFILL_SERVICE", "null", "BIND_AUTOFILL_SERVICE", "null", "FLAG_MANUAL_REQUEST", "null", "FLAG_COMPATIBILITY_MODE_REQUEST", "null", "SAVE_DATA_TYPE_EMAIL_ADDRESS", "null", "SAVE_DATA_TYPE_CREDIT_CARD", "null", "SAVE_DATA_TYPE_ADDRESS", "null", "SAVE_DATA_TYPE_GENERIC", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("AutofillManager a0 = null; AutofillService a1 = null; FillRequest a2 = null; FillResponse a3 = null; Dataset a4 = null; RegexValidator a5 = null; LuhnChecksumValidator a6 = null; CharSequenceTransformation a7 = null; DateTransformation a8 = null; TextValueSanitizer a9 = null; LocalAutofillManager a10 = null; ContentType a11 = null; ContentDataType a12 = null; FillableData a13 = null; requestAutofillForNode a14 = null; cancelAutofillForNode a15 = null; performAutofill a16 = null; EXTRA_FILL_RESPONSE a17 = null; EXTRA_AUTHENTICATION_RESULT a18 = null; EXTRA_ASSIST_STRUCTURE a19 = null; ACTION_REQUEST_SET_AUTOFILL_SERVICE a20 = null; BIND_AUTOFILL_SERVICE a21 = null; FLAG_MANUAL_REQUEST a22 = null; FLAG_COMPATIBILITY_MODE_REQUEST a23 = null; SAVE_DATA_TYPE_EMAIL_ADDRESS a24 = null; SAVE_DATA_TYPE_CREDIT_CARD a25 = null; SAVE_DATA_TYPE_ADDRESS a26 = null; SAVE_DATA_TYPE_GENERIC a27 = null; autofill a28 = null; password a29 = null; username a30 = null; android a31 = null; androidx a32 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("AutofillManager a0 = null; AutofillService a1 = null; FillRequest a2 = null; FillResponse a3 = null; Dataset a4 = null; RegexValidator a5 = null; LuhnChecksumValidator a6 = null; CharSequenceTransformation a7 = null; DateTransformation a8 = null; TextValueSanitizer a9 = null; LocalAutofillManager a10 = null; ContentType a11 = null; ContentDataType a12 = null; FillableData a13 = null; requestAutofillForNode a14 = null; cancelAutofillForNode a15 = null; performAutofill a16 = null; EXTRA_FILL_RESPONSE a17 = null; EXTRA_AUTHENTICATION_RESULT a18 = null; EXTRA_ASSIST_STRUCTURE a19 = null; ACTION_REQUEST_SET_AUTOFILL_SERVICE a20 = null; BIND_AUTOFILL_SERVICE a21 = null; FLAG_MANUAL_REQUEST a22 = null; FLAG_COMPATIBILITY_MODE_REQUEST a23 = null; SAVE_DATA_TYPE_EMAIL_ADDRESS a24 = null; SAVE_DATA_TYPE_CREDIT_CARD a25 = null; SAVE_DATA_TYPE_ADDRESS a26 = null; SAVE_DATA_TYPE_GENERIC a27 = null; autofill a28 = null; password a29 = null; username a30 = null; android a31 = null; androidx a32 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("ASAuthorizationPasswordProvider", "nil", "ASCredentialProviderViewController", "nil", "ASCredentialProviderExtensionContext", "nil", "ASCredentialIdentityStore", "nil", "ASCredentialIdentityStoreState", "nil", "ASPasswordCredentialIdentity", "nil", "ASCredentialServiceIdentifier", "nil", "ASPasswordCredential", "nil", "ASAuthorizationPasswordCredential", "nil", "ASAuthorizationPasswordRequest", "nil", "ASOneTimeCodeCredential", "nil", "UITextContentType", "nil", "prepareCredentialListForServiceIdentifiers", "nil", "provideCredentialWithoutUserInteractionForCredentialIdentity", "nil", "prepareInterfaceToProvideCredentialForCredentialIdentity", "nil", "prepareInterfaceForExtensionConfiguration", "nil", "completeRequestWithSelectedCredential", "nil", "cancelRequestWithError", "nil", "completeExtensionConfigurationRequest", "nil", "sharedStore", "nil", "getStateWithCompletionHandler", "nil", "saveCredentialIdentities", "nil", "removeCredentialIdentities", "nil", "removeAllCredentialIdentities", "nil", "replaceCredentialIdentities", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("ASAuthorizationPasswordProvider *a0 = nil; ASCredentialProviderViewController *a1 = nil; ASCredentialProviderExtensionContext *a2 = nil; ASCredentialIdentityStore *a3 = nil; ASCredentialIdentityStoreState *a4 = nil; ASPasswordCredentialIdentity *a5 = nil; ASCredentialServiceIdentifier *a6 = nil; ASPasswordCredential *a7 = nil; ASAuthorizationPasswordCredential *a8 = nil; ASAuthorizationPasswordRequest *a9 = nil; ASOneTimeCodeCredential *a10 = nil; UITextContentType *a11 = nil; prepareCredentialListForServiceIdentifiers *a12 = nil; provideCredentialWithoutUserInteractionForCredentialIdentity *a13 = nil; prepareInterfaceToProvideCredentialForCredentialIdentity *a14 = nil; prepareInterfaceForExtensionConfiguration *a15 = nil; completeRequestWithSelectedCredential *a16 = nil; cancelRequestWithError *a17 = nil; completeExtensionConfigurationRequest *a18 = nil; sharedStore *a19 = nil; getStateWithCompletionHandler *a20 = nil; saveCredentialIdentities *a21 = nil; removeCredentialIdentities *a22 = nil; removeAllCredentialIdentities *a23 = nil; replaceCredentialIdentities *a24 = nil; username *a25 = nil; password *a26 = nil; newPassword *a27 = nil; oneTimeCode *a28 = nil; emailAddress *a29 = nil; authenticationservices *a30 = nil; autofill *a31 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("ASAuthorizationPasswordProvider *a0 = nil; ASCredentialProviderViewController *a1 = nil; ASCredentialProviderExtensionContext *a2 = nil; ASCredentialIdentityStore *a3 = nil; ASCredentialIdentityStoreState *a4 = nil; ASPasswordCredentialIdentity *a5 = nil; ASCredentialServiceIdentifier *a6 = nil; ASPasswordCredential *a7 = nil; ASAuthorizationPasswordCredential *a8 = nil; ASAuthorizationPasswordRequest *a9 = nil; ASOneTimeCodeCredential *a10 = nil; UITextContentType *a11 = nil; prepareCredentialListForServiceIdentifiers *a12 = nil; provideCredentialWithoutUserInteractionForCredentialIdentity *a13 = nil; prepareInterfaceToProvideCredentialForCredentialIdentity *a14 = nil; prepareInterfaceForExtensionConfiguration *a15 = nil; completeRequestWithSelectedCredential *a16 = nil; cancelRequestWithError *a17 = nil; completeExtensionConfigurationRequest *a18 = nil; sharedStore *a19 = nil; getStateWithCompletionHandler *a20 = nil; saveCredentialIdentities *a21 = nil; removeCredentialIdentities *a22 = nil; removeAllCredentialIdentities *a23 = nil; replaceCredentialIdentities *a24 = nil; username *a25 = nil; password *a26 = nil; newPassword *a27 = nil; oneTimeCode *a28 = nil; emailAddress *a29 = nil; authenticationservices *a30 = nil; autofill *a31 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("ASAuthorizationPasswordProvider", "nil", "ASCredentialProviderViewController", "nil", "ASCredentialIdentityStore", "nil", "ASCredentialUpdater", "nil", "ASSettingsHelper", "nil", "ASExtensionErrorDomain", "nil", "ASOneTimeCodeCredentialIdentity", "nil", "supportsIncrementalAuthorization", "nil", "sharedStore", "nil", "prepareCredentialListForServiceIdentifiers", "nil", "saveCredentialIdentities", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("ASAuthorizationPasswordProvider *a0 = nil; ASCredentialProviderViewController *a1 = nil; ASCredentialIdentityStore *a2 = nil; ASCredentialUpdater *a3 = nil; ASSettingsHelper *a4 = nil; ASExtensionErrorDomain *a5 = nil; ASOneTimeCodeCredentialIdentity *a6 = nil; supportsIncrementalAuthorization *a7 = nil; sharedStore *a8 = nil; prepareCredentialListForServiceIdentifiers *a9 = nil; saveCredentialIdentities *a10 = nil; username *a11 = nil; password *a12 = nil; newPassword *a13 = nil; authenticationservices *a14 = nil; autofill *a15 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("ASAuthorizationPasswordProvider *a0 = nil; ASCredentialProviderViewController *a1 = nil; ASCredentialIdentityStore *a2 = nil; ASCredentialUpdater *a3 = nil; ASSettingsHelper *a4 = nil; ASExtensionErrorDomain *a5 = nil; ASOneTimeCodeCredentialIdentity *a6 = nil; supportsIncrementalAuthorization *a7 = nil; sharedStore *a8 = nil; prepareCredentialListForServiceIdentifiers *a9 = nil; saveCredentialIdentities *a10 = nil; username *a11 = nil; password *a12 = nil; newPassword *a13 = nil; authenticationservices *a14 = nil; autofill *a15 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun autofill370DartCsHtmlPythonConfirm() {
        // v0.1.370 autofill audit: Dart AutofillGroup dyes as before and finishAutofillContext stays plain, C# AutofillManager stays plain; HTML data-autofill and lang dye as before, Python AutofillManager stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "AutofillGroup", "var", "AutofillHints", "var", "autofillHints", "var", "var", "TextInput", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: AutofillGroup = x; var a1: AutofillHints = x; var a2: autofillHints = x; var a3: finishAutofillContext = x; var a4: TextInput = x; var a5: AutofillManager = x; var a6: ASAuthorizationPasswordProvider = x; var a7: username = x; var a8: password = x; var a9: newPassword = x; var a10: oneTimeCode = x; var a11: flutter = x; var a12: autofill = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AutofillGroup = x; var a1: AutofillHints = x; var a2: autofillHints = x; var a3: finishAutofillContext = x; var a4: TextInput = x; var a5: AutofillManager = x; var a6: ASAuthorizationPasswordProvider = x; var a7: username = x; var a8: password = x; var a9: newPassword = x; var a10: oneTimeCode = x; var a11: flutter = x; var a12: autofill = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "AutofillGroup", "var", "AutofillHints", "var", "autofillHints", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: AutofillGroup = x; var a1: AutofillHints = x; var a2: autofillHints = x; var a3: finishAutofillContext = x; var a4: AutofillManager = x; var a5: username = x; var a6: password = x; var a7: newPassword = x; var a8: flutter = x; var a9: autofill = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AutofillGroup = x; var a1: AutofillHints = x; var a2: autofillHints = x; var a3: finishAutofillContext = x; var a4: AutofillManager = x; var a5: username = x; var a6: password = x; var a7: newPassword = x; var a8: flutter = x; var a9: autofill = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "CredentialPicker", "null", "PasswordCredential", "null", "CredentialManager", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("AutofillManager a0 = null; AutofillService a1 = null; ASAuthorizationPasswordProvider a2 = null; CredentialPicker a3 = null; PasswordCredential a4 = null; CredentialManager a5 = null; PasswordVault a6 = null; password a7 = null; username a8 = null; windows a9 = null; autofill a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("AutofillManager a0 = null; AutofillService a1 = null; ASAuthorizationPasswordProvider a2 = null; CredentialPicker a3 = null; PasswordCredential a4 = null; CredentialManager a5 = null; PasswordVault a6 = null; password a7 = null; username a8 = null; windows a9 = null; autofill a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "CredentialPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("AutofillManager a0 = null; ASAuthorizationPasswordProvider a1 = null; CredentialPicker a2 = null; PasswordVault a3 = null; windows a4 = null; autofill a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("AutofillManager a0 = null; ASAuthorizationPasswordProvider a1 = null; CredentialPicker a2 = null; PasswordVault a3 = null; windows a4 = null; autofill a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-autofill", "lang", "</div", "<script", "</script"),
            keywords("<div data-autofill=\"app\" lang=\"en\"></div><script>const a = autofill;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-autofill=\"app\" lang=\"en\"></div><script>const a = autofill;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-autofill", "lang", "</div"),
            keywords("<div data-autofill=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-autofill=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = AutofillManager\nb = ASAuthorizationPasswordProvider\nc = ASCredentialIdentityStore\nd = autofill\ne = password\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AutofillManager\nb = ASAuthorizationPasswordProvider\nc = ASCredentialIdentityStore\nd = autofill\ne = password\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = AutofillManager\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AutofillManager\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: AutofillManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: AutofillManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 370\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 370\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 370\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 370\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = AutofillManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AutofillManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 370; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 370; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 370\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 370\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 370\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 370\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 370; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 370; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 370; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 370; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("AutofillManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AutofillManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("AutofillManagerManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AutofillManagerManager true", SyntaxLanguage.PLAIN)
        )
    }
}
