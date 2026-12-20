package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageEsimTest: esim audit tests
 * in v0.1.404 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageEsimTest {

    @Test
    fun esim404KotlinJavaScala() {
        // v0.1.404 esim audit: Kotlin DownloadableSubscription and ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS, Java EuiccService, Scala DownloadableSubscription, EuiccManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "EuiccManager", "val", "EuiccInfo", "val", "SubscriptionManager", "val", "SubscriptionInfo", "val", "WIPE_EUICC", "val", "getSubscriptionId", "val", "INVALID_SUBSCRIPTION_ID", "val", "DownloadableSubscription", "val", "EuiccService", "val", "EuiccCardManager", "val", "createForCardId", "val", "deleteSubscription", "val", "downloadSubscription", "val", "getAvailableMemoryInBytes", "val", "getEid", "val", "getEuiccInfo", "val", "isSimPortAvailable", "val", "startResolutionActivity", "val", "switchToSubscription", "val", "updateSubscriptionNickname", "val", "forActivationCode", "val", "getEncodedActivationCode", "val", "getConfirmationCode", "val", "setConfirmationCode", "val", "setEncodedActivationCode", "val", "getOsVersion", "val", "isEmbedded", "val", "isOpportunistic", "val", "getCardId", "val", "getPortIndex", "val", "ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS", "val", "ACTION_NOTIFY_CARRIER_SETUP_INCOMPLETE", "val", "ACTION_START_EUICC_ACTIVATION", "val", "ACTION_BIND_CARRIER_PROVISIONING_SERVICE", "val", "EMBEDDED_SUBSCRIPTION_RESULT_ERROR", "val", "EMBEDDED_SUBSCRIPTION_RESULT_OK", "val", "EMBEDDED_SUBSCRIPTION_RESULT_RESOLVABLE_ERROR", "val", "ERROR_ADDRESS_MISSING", "val", "ERROR_CARRIER_LOCKED", "val", "ERROR_CERTIFICATE_ERROR", "val", "ERROR_CONNECTION_ERROR", "val", "ERROR_DISALLOWED_BY_PPR", "val", "ERROR_EUICC_INSUFFICIENT_MEMORY", "val", "ERROR_EUICC_MISSING", "val", "ERROR_INCOMPATIBLE_CARRIER", "val", "ERROR_INSTALL_PROFILE", "val", "ERROR_INVALID_ACTIVATION_CODE", "val", "ERROR_INVALID_CONFIRMATION_CODE", "val", "ERROR_INVALID_PORT", "val", "ERROR_INVALID_RESPONSE", "val", "ERROR_NO_PROFILES_AVAILABLE", "val", "ERROR_OPERATION_BUSY", "val", "ERROR_SIM_MISSING", "val", "ERROR_TIME_OUT", "val", "ERROR_UNSUPPORTED_VERSION", "val", "EUICC_MEMORY_FIELD_UNAVAILABLE", "val", "EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE", "val", "EXTRA_EMBEDDED_SUBSCRIPTION_DOWNLOADABLE_SUBSCRIPTION", "val", "EXTRA_EMBEDDED_SUBSCRIPTION_ERROR_CODE", "val", "EXTRA_EMBEDDED_SUBSCRIPTION_OPERATION_CODE", "val", "EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_REASON_CODE", "val", "EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_SUBJECT_CODE", "val", "EXTRA_USE_QR_SCANNER", "val", "META_DATA_CARRIER_ICON", "val", "OPERATION_APDU", "val", "OPERATION_DOWNLOAD", "val", "OPERATION_EUICC_CARD", "val", "OPERATION_EUICC_GSMA", "val", "OPERATION_HTTP", "val", "OPERATION_METADATA", "val", "OPERATION_SIM_SLOT", "val", "OPERATION_SMDX", "val", "OPERATION_SMDX_SUBJECT_REASON_CODE", "val", "OPERATION_SWITCH", "val", "OPERATION_SYSTEM", "val", "EUICC_SERVICE", "val", "FEATURE_TELEPHONY_EUICC", "val", "FEATURE_TELEPHONY_EUICC_MEP", "val", "WRITE_EMBEDDED_SUBSCRIPTIONS", "val", "encodedActivationCode", "val", "confirmationCode", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: EuiccManager = x; val a1: EuiccInfo = x; val a2: SubscriptionManager = x; val a3: SubscriptionInfo = x; val a4: WIPE_EUICC = x; val a5: getSubscriptionId = x; val a6: INVALID_SUBSCRIPTION_ID = x; val a7: DownloadableSubscription = x; val a8: EuiccService = x; val a9: EuiccCardManager = x; val a10: createForCardId = x; val a11: deleteSubscription = x; val a12: downloadSubscription = x; val a13: getAvailableMemoryInBytes = x; val a14: getEid = x; val a15: getEuiccInfo = x; val a16: isSimPortAvailable = x; val a17: startResolutionActivity = x; val a18: switchToSubscription = x; val a19: updateSubscriptionNickname = x; val a20: forActivationCode = x; val a21: getEncodedActivationCode = x; val a22: getConfirmationCode = x; val a23: setConfirmationCode = x; val a24: setEncodedActivationCode = x; val a25: getOsVersion = x; val a26: isEmbedded = x; val a27: isOpportunistic = x; val a28: getCardId = x; val a29: getPortIndex = x; val a30: ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS = x; val a31: ACTION_NOTIFY_CARRIER_SETUP_INCOMPLETE = x; val a32: ACTION_START_EUICC_ACTIVATION = x; val a33: ACTION_BIND_CARRIER_PROVISIONING_SERVICE = x; val a34: EMBEDDED_SUBSCRIPTION_RESULT_ERROR = x; val a35: EMBEDDED_SUBSCRIPTION_RESULT_OK = x; val a36: EMBEDDED_SUBSCRIPTION_RESULT_RESOLVABLE_ERROR = x; val a37: ERROR_ADDRESS_MISSING = x; val a38: ERROR_CARRIER_LOCKED = x; val a39: ERROR_CERTIFICATE_ERROR = x; val a40: ERROR_CONNECTION_ERROR = x; val a41: ERROR_DISALLOWED_BY_PPR = x; val a42: ERROR_EUICC_INSUFFICIENT_MEMORY = x; val a43: ERROR_EUICC_MISSING = x; val a44: ERROR_INCOMPATIBLE_CARRIER = x; val a45: ERROR_INSTALL_PROFILE = x; val a46: ERROR_INVALID_ACTIVATION_CODE = x; val a47: ERROR_INVALID_CONFIRMATION_CODE = x; val a48: ERROR_INVALID_PORT = x; val a49: ERROR_INVALID_RESPONSE = x; val a50: ERROR_NO_PROFILES_AVAILABLE = x; val a51: ERROR_OPERATION_BUSY = x; val a52: ERROR_SIM_MISSING = x; val a53: ERROR_TIME_OUT = x; val a54: ERROR_UNSUPPORTED_VERSION = x; val a55: EUICC_MEMORY_FIELD_UNAVAILABLE = x; val a56: EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE = x; val a57: EXTRA_EMBEDDED_SUBSCRIPTION_DOWNLOADABLE_SUBSCRIPTION = x; val a58: EXTRA_EMBEDDED_SUBSCRIPTION_ERROR_CODE = x; val a59: EXTRA_EMBEDDED_SUBSCRIPTION_OPERATION_CODE = x; val a60: EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_REASON_CODE = x; val a61: EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_SUBJECT_CODE = x; val a62: EXTRA_USE_QR_SCANNER = x; val a63: META_DATA_CARRIER_ICON = x; val a64: OPERATION_APDU = x; val a65: OPERATION_DOWNLOAD = x; val a66: OPERATION_EUICC_CARD = x; val a67: OPERATION_EUICC_GSMA = x; val a68: OPERATION_HTTP = x; val a69: OPERATION_METADATA = x; val a70: OPERATION_SIM_SLOT = x; val a71: OPERATION_SMDX = x; val a72: OPERATION_SMDX_SUBJECT_REASON_CODE = x; val a73: OPERATION_SWITCH = x; val a74: OPERATION_SYSTEM = x; val a75: EUICC_SERVICE = x; val a76: FEATURE_TELEPHONY_EUICC = x; val a77: FEATURE_TELEPHONY_EUICC_MEP = x; val a78: WRITE_EMBEDDED_SUBSCRIPTIONS = x; val a79: encodedActivationCode = x; val a80: confirmationCode = x; val a81: sim = x; val a82: subscription = x; val a83: carrier = x; val a84: embedded = x; val a85: euicc = x; val a86: esim = x; val a87: profile = x; val a88: activationCode = x; val a89: eid = x; val a90: android = x; val a91: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: EuiccManager = x; val a1: EuiccInfo = x; val a2: SubscriptionManager = x; val a3: SubscriptionInfo = x; val a4: WIPE_EUICC = x; val a5: getSubscriptionId = x; val a6: INVALID_SUBSCRIPTION_ID = x; val a7: DownloadableSubscription = x; val a8: EuiccService = x; val a9: EuiccCardManager = x; val a10: createForCardId = x; val a11: deleteSubscription = x; val a12: downloadSubscription = x; val a13: getAvailableMemoryInBytes = x; val a14: getEid = x; val a15: getEuiccInfo = x; val a16: isSimPortAvailable = x; val a17: startResolutionActivity = x; val a18: switchToSubscription = x; val a19: updateSubscriptionNickname = x; val a20: forActivationCode = x; val a21: getEncodedActivationCode = x; val a22: getConfirmationCode = x; val a23: setConfirmationCode = x; val a24: setEncodedActivationCode = x; val a25: getOsVersion = x; val a26: isEmbedded = x; val a27: isOpportunistic = x; val a28: getCardId = x; val a29: getPortIndex = x; val a30: ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS = x; val a31: ACTION_NOTIFY_CARRIER_SETUP_INCOMPLETE = x; val a32: ACTION_START_EUICC_ACTIVATION = x; val a33: ACTION_BIND_CARRIER_PROVISIONING_SERVICE = x; val a34: EMBEDDED_SUBSCRIPTION_RESULT_ERROR = x; val a35: EMBEDDED_SUBSCRIPTION_RESULT_OK = x; val a36: EMBEDDED_SUBSCRIPTION_RESULT_RESOLVABLE_ERROR = x; val a37: ERROR_ADDRESS_MISSING = x; val a38: ERROR_CARRIER_LOCKED = x; val a39: ERROR_CERTIFICATE_ERROR = x; val a40: ERROR_CONNECTION_ERROR = x; val a41: ERROR_DISALLOWED_BY_PPR = x; val a42: ERROR_EUICC_INSUFFICIENT_MEMORY = x; val a43: ERROR_EUICC_MISSING = x; val a44: ERROR_INCOMPATIBLE_CARRIER = x; val a45: ERROR_INSTALL_PROFILE = x; val a46: ERROR_INVALID_ACTIVATION_CODE = x; val a47: ERROR_INVALID_CONFIRMATION_CODE = x; val a48: ERROR_INVALID_PORT = x; val a49: ERROR_INVALID_RESPONSE = x; val a50: ERROR_NO_PROFILES_AVAILABLE = x; val a51: ERROR_OPERATION_BUSY = x; val a52: ERROR_SIM_MISSING = x; val a53: ERROR_TIME_OUT = x; val a54: ERROR_UNSUPPORTED_VERSION = x; val a55: EUICC_MEMORY_FIELD_UNAVAILABLE = x; val a56: EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE = x; val a57: EXTRA_EMBEDDED_SUBSCRIPTION_DOWNLOADABLE_SUBSCRIPTION = x; val a58: EXTRA_EMBEDDED_SUBSCRIPTION_ERROR_CODE = x; val a59: EXTRA_EMBEDDED_SUBSCRIPTION_OPERATION_CODE = x; val a60: EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_REASON_CODE = x; val a61: EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_SUBJECT_CODE = x; val a62: EXTRA_USE_QR_SCANNER = x; val a63: META_DATA_CARRIER_ICON = x; val a64: OPERATION_APDU = x; val a65: OPERATION_DOWNLOAD = x; val a66: OPERATION_EUICC_CARD = x; val a67: OPERATION_EUICC_GSMA = x; val a68: OPERATION_HTTP = x; val a69: OPERATION_METADATA = x; val a70: OPERATION_SIM_SLOT = x; val a71: OPERATION_SMDX = x; val a72: OPERATION_SMDX_SUBJECT_REASON_CODE = x; val a73: OPERATION_SWITCH = x; val a74: OPERATION_SYSTEM = x; val a75: EUICC_SERVICE = x; val a76: FEATURE_TELEPHONY_EUICC = x; val a77: FEATURE_TELEPHONY_EUICC_MEP = x; val a78: WRITE_EMBEDDED_SUBSCRIPTIONS = x; val a79: encodedActivationCode = x; val a80: confirmationCode = x; val a81: sim = x; val a82: subscription = x; val a83: carrier = x; val a84: embedded = x; val a85: euicc = x; val a86: esim = x; val a87: profile = x; val a88: activationCode = x; val a89: eid = x; val a90: android = x; val a91: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: isEuiccProvisioned = x; val a1: EuiccOtaManager = x; val a2: UiccAccessRule = x; val a3: getDownloadableSubscriptionMetadata = x; val a4: eraseSubscriptions = x; val a5: getSimSlotMapping = x; val a6: setSimSlotMapping = x; val a7: META_DATA_CARRIER_NAME = x; val a8: BIND_EUICC_SERVICE = x; val a9: ACTION_EUICC_OTA_STATUS_CHANGED = x; val a10: sim = x; val a11: subscription = x; val a12: carrier = x; val a13: embedded = x; val a14: euicc = x; val a15: esim = x; val a16: profile = x; val a17: activationCode = x; val a18: eid = x; val a19: android = x; val a20: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: isEuiccProvisioned = x; val a1: EuiccOtaManager = x; val a2: UiccAccessRule = x; val a3: getDownloadableSubscriptionMetadata = x; val a4: eraseSubscriptions = x; val a5: getSimSlotMapping = x; val a6: setSimSlotMapping = x; val a7: META_DATA_CARRIER_NAME = x; val a8: BIND_EUICC_SERVICE = x; val a9: ACTION_EUICC_OTA_STATUS_CHANGED = x; val a10: sim = x; val a11: subscription = x; val a12: carrier = x; val a13: embedded = x; val a14: euicc = x; val a15: esim = x; val a16: profile = x; val a17: activationCode = x; val a18: eid = x; val a19: android = x; val a20: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("EuiccManager", "null", "EuiccInfo", "null", "SubscriptionManager", "null", "SubscriptionInfo", "null", "WIPE_EUICC", "null", "getSubscriptionId", "null", "INVALID_SUBSCRIPTION_ID", "null", "DownloadableSubscription", "null", "EuiccService", "null", "EuiccCardManager", "null", "createForCardId", "null", "deleteSubscription", "null", "downloadSubscription", "null", "getAvailableMemoryInBytes", "null", "getEid", "null", "getEuiccInfo", "null", "isSimPortAvailable", "null", "startResolutionActivity", "null", "switchToSubscription", "null", "updateSubscriptionNickname", "null", "forActivationCode", "null", "getEncodedActivationCode", "null", "getConfirmationCode", "null", "setConfirmationCode", "null", "setEncodedActivationCode", "null", "getOsVersion", "null", "isEmbedded", "null", "isOpportunistic", "null", "getCardId", "null", "getPortIndex", "null", "ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS", "null", "ACTION_NOTIFY_CARRIER_SETUP_INCOMPLETE", "null", "ACTION_START_EUICC_ACTIVATION", "null", "ACTION_BIND_CARRIER_PROVISIONING_SERVICE", "null", "EMBEDDED_SUBSCRIPTION_RESULT_ERROR", "null", "EMBEDDED_SUBSCRIPTION_RESULT_OK", "null", "EMBEDDED_SUBSCRIPTION_RESULT_RESOLVABLE_ERROR", "null", "ERROR_ADDRESS_MISSING", "null", "ERROR_CARRIER_LOCKED", "null", "ERROR_CERTIFICATE_ERROR", "null", "ERROR_CONNECTION_ERROR", "null", "ERROR_DISALLOWED_BY_PPR", "null", "ERROR_EUICC_INSUFFICIENT_MEMORY", "null", "ERROR_EUICC_MISSING", "null", "ERROR_INCOMPATIBLE_CARRIER", "null", "ERROR_INSTALL_PROFILE", "null", "ERROR_INVALID_ACTIVATION_CODE", "null", "ERROR_INVALID_CONFIRMATION_CODE", "null", "ERROR_INVALID_PORT", "null", "ERROR_INVALID_RESPONSE", "null", "ERROR_NO_PROFILES_AVAILABLE", "null", "ERROR_OPERATION_BUSY", "null", "ERROR_SIM_MISSING", "null", "ERROR_TIME_OUT", "null", "ERROR_UNSUPPORTED_VERSION", "null", "EUICC_MEMORY_FIELD_UNAVAILABLE", "null", "EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE", "null", "EXTRA_EMBEDDED_SUBSCRIPTION_DOWNLOADABLE_SUBSCRIPTION", "null", "EXTRA_EMBEDDED_SUBSCRIPTION_ERROR_CODE", "null", "EXTRA_EMBEDDED_SUBSCRIPTION_OPERATION_CODE", "null", "EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_REASON_CODE", "null", "EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_SUBJECT_CODE", "null", "EXTRA_USE_QR_SCANNER", "null", "META_DATA_CARRIER_ICON", "null", "OPERATION_APDU", "null", "OPERATION_DOWNLOAD", "null", "OPERATION_EUICC_CARD", "null", "OPERATION_EUICC_GSMA", "null", "OPERATION_HTTP", "null", "OPERATION_METADATA", "null", "OPERATION_SIM_SLOT", "null", "OPERATION_SMDX", "null", "OPERATION_SMDX_SUBJECT_REASON_CODE", "null", "OPERATION_SWITCH", "null", "OPERATION_SYSTEM", "null", "EUICC_SERVICE", "null", "FEATURE_TELEPHONY_EUICC", "null", "FEATURE_TELEPHONY_EUICC_MEP", "null", "WRITE_EMBEDDED_SUBSCRIPTIONS", "null", "encodedActivationCode", "null", "confirmationCode", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("EuiccManager a0 = null; EuiccInfo a1 = null; SubscriptionManager a2 = null; SubscriptionInfo a3 = null; WIPE_EUICC a4 = null; getSubscriptionId a5 = null; INVALID_SUBSCRIPTION_ID a6 = null; DownloadableSubscription a7 = null; EuiccService a8 = null; EuiccCardManager a9 = null; createForCardId a10 = null; deleteSubscription a11 = null; downloadSubscription a12 = null; getAvailableMemoryInBytes a13 = null; getEid a14 = null; getEuiccInfo a15 = null; isSimPortAvailable a16 = null; startResolutionActivity a17 = null; switchToSubscription a18 = null; updateSubscriptionNickname a19 = null; forActivationCode a20 = null; getEncodedActivationCode a21 = null; getConfirmationCode a22 = null; setConfirmationCode a23 = null; setEncodedActivationCode a24 = null; getOsVersion a25 = null; isEmbedded a26 = null; isOpportunistic a27 = null; getCardId a28 = null; getPortIndex a29 = null; ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS a30 = null; ACTION_NOTIFY_CARRIER_SETUP_INCOMPLETE a31 = null; ACTION_START_EUICC_ACTIVATION a32 = null; ACTION_BIND_CARRIER_PROVISIONING_SERVICE a33 = null; EMBEDDED_SUBSCRIPTION_RESULT_ERROR a34 = null; EMBEDDED_SUBSCRIPTION_RESULT_OK a35 = null; EMBEDDED_SUBSCRIPTION_RESULT_RESOLVABLE_ERROR a36 = null; ERROR_ADDRESS_MISSING a37 = null; ERROR_CARRIER_LOCKED a38 = null; ERROR_CERTIFICATE_ERROR a39 = null; ERROR_CONNECTION_ERROR a40 = null; ERROR_DISALLOWED_BY_PPR a41 = null; ERROR_EUICC_INSUFFICIENT_MEMORY a42 = null; ERROR_EUICC_MISSING a43 = null; ERROR_INCOMPATIBLE_CARRIER a44 = null; ERROR_INSTALL_PROFILE a45 = null; ERROR_INVALID_ACTIVATION_CODE a46 = null; ERROR_INVALID_CONFIRMATION_CODE a47 = null; ERROR_INVALID_PORT a48 = null; ERROR_INVALID_RESPONSE a49 = null; ERROR_NO_PROFILES_AVAILABLE a50 = null; ERROR_OPERATION_BUSY a51 = null; ERROR_SIM_MISSING a52 = null; ERROR_TIME_OUT a53 = null; ERROR_UNSUPPORTED_VERSION a54 = null; EUICC_MEMORY_FIELD_UNAVAILABLE a55 = null; EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE a56 = null; EXTRA_EMBEDDED_SUBSCRIPTION_DOWNLOADABLE_SUBSCRIPTION a57 = null; EXTRA_EMBEDDED_SUBSCRIPTION_ERROR_CODE a58 = null; EXTRA_EMBEDDED_SUBSCRIPTION_OPERATION_CODE a59 = null; EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_REASON_CODE a60 = null; EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_SUBJECT_CODE a61 = null; EXTRA_USE_QR_SCANNER a62 = null; META_DATA_CARRIER_ICON a63 = null; OPERATION_APDU a64 = null; OPERATION_DOWNLOAD a65 = null; OPERATION_EUICC_CARD a66 = null; OPERATION_EUICC_GSMA a67 = null; OPERATION_HTTP a68 = null; OPERATION_METADATA a69 = null; OPERATION_SIM_SLOT a70 = null; OPERATION_SMDX a71 = null; OPERATION_SMDX_SUBJECT_REASON_CODE a72 = null; OPERATION_SWITCH a73 = null; OPERATION_SYSTEM a74 = null; EUICC_SERVICE a75 = null; FEATURE_TELEPHONY_EUICC a76 = null; FEATURE_TELEPHONY_EUICC_MEP a77 = null; WRITE_EMBEDDED_SUBSCRIPTIONS a78 = null; encodedActivationCode a79 = null; confirmationCode a80 = null; sim a81 = null; subscription a82 = null; carrier a83 = null; embedded a84 = null; euicc a85 = null; esim a86 = null; profile a87 = null; activationCode a88 = null; eid a89 = null; android a90 = null; androidx a91 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("EuiccManager a0 = null; EuiccInfo a1 = null; SubscriptionManager a2 = null; SubscriptionInfo a3 = null; WIPE_EUICC a4 = null; getSubscriptionId a5 = null; INVALID_SUBSCRIPTION_ID a6 = null; DownloadableSubscription a7 = null; EuiccService a8 = null; EuiccCardManager a9 = null; createForCardId a10 = null; deleteSubscription a11 = null; downloadSubscription a12 = null; getAvailableMemoryInBytes a13 = null; getEid a14 = null; getEuiccInfo a15 = null; isSimPortAvailable a16 = null; startResolutionActivity a17 = null; switchToSubscription a18 = null; updateSubscriptionNickname a19 = null; forActivationCode a20 = null; getEncodedActivationCode a21 = null; getConfirmationCode a22 = null; setConfirmationCode a23 = null; setEncodedActivationCode a24 = null; getOsVersion a25 = null; isEmbedded a26 = null; isOpportunistic a27 = null; getCardId a28 = null; getPortIndex a29 = null; ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS a30 = null; ACTION_NOTIFY_CARRIER_SETUP_INCOMPLETE a31 = null; ACTION_START_EUICC_ACTIVATION a32 = null; ACTION_BIND_CARRIER_PROVISIONING_SERVICE a33 = null; EMBEDDED_SUBSCRIPTION_RESULT_ERROR a34 = null; EMBEDDED_SUBSCRIPTION_RESULT_OK a35 = null; EMBEDDED_SUBSCRIPTION_RESULT_RESOLVABLE_ERROR a36 = null; ERROR_ADDRESS_MISSING a37 = null; ERROR_CARRIER_LOCKED a38 = null; ERROR_CERTIFICATE_ERROR a39 = null; ERROR_CONNECTION_ERROR a40 = null; ERROR_DISALLOWED_BY_PPR a41 = null; ERROR_EUICC_INSUFFICIENT_MEMORY a42 = null; ERROR_EUICC_MISSING a43 = null; ERROR_INCOMPATIBLE_CARRIER a44 = null; ERROR_INSTALL_PROFILE a45 = null; ERROR_INVALID_ACTIVATION_CODE a46 = null; ERROR_INVALID_CONFIRMATION_CODE a47 = null; ERROR_INVALID_PORT a48 = null; ERROR_INVALID_RESPONSE a49 = null; ERROR_NO_PROFILES_AVAILABLE a50 = null; ERROR_OPERATION_BUSY a51 = null; ERROR_SIM_MISSING a52 = null; ERROR_TIME_OUT a53 = null; ERROR_UNSUPPORTED_VERSION a54 = null; EUICC_MEMORY_FIELD_UNAVAILABLE a55 = null; EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE a56 = null; EXTRA_EMBEDDED_SUBSCRIPTION_DOWNLOADABLE_SUBSCRIPTION a57 = null; EXTRA_EMBEDDED_SUBSCRIPTION_ERROR_CODE a58 = null; EXTRA_EMBEDDED_SUBSCRIPTION_OPERATION_CODE a59 = null; EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_REASON_CODE a60 = null; EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_SUBJECT_CODE a61 = null; EXTRA_USE_QR_SCANNER a62 = null; META_DATA_CARRIER_ICON a63 = null; OPERATION_APDU a64 = null; OPERATION_DOWNLOAD a65 = null; OPERATION_EUICC_CARD a66 = null; OPERATION_EUICC_GSMA a67 = null; OPERATION_HTTP a68 = null; OPERATION_METADATA a69 = null; OPERATION_SIM_SLOT a70 = null; OPERATION_SMDX a71 = null; OPERATION_SMDX_SUBJECT_REASON_CODE a72 = null; OPERATION_SWITCH a73 = null; OPERATION_SYSTEM a74 = null; EUICC_SERVICE a75 = null; FEATURE_TELEPHONY_EUICC a76 = null; FEATURE_TELEPHONY_EUICC_MEP a77 = null; WRITE_EMBEDDED_SUBSCRIPTIONS a78 = null; encodedActivationCode a79 = null; confirmationCode a80 = null; sim a81 = null; subscription a82 = null; carrier a83 = null; embedded a84 = null; euicc a85 = null; esim a86 = null; profile a87 = null; activationCode a88 = null; eid a89 = null; android a90 = null; androidx a91 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("isEuiccProvisioned a0 = null; EuiccOtaManager a1 = null; UiccAccessRule a2 = null; getDownloadableSubscriptionMetadata a3 = null; eraseSubscriptions a4 = null; getSimSlotMapping a5 = null; setSimSlotMapping a6 = null; META_DATA_CARRIER_NAME a7 = null; BIND_EUICC_SERVICE a8 = null; ACTION_EUICC_OTA_STATUS_CHANGED a9 = null; sim a10 = null; subscription a11 = null; carrier a12 = null; embedded a13 = null; euicc a14 = null; esim a15 = null; profile a16 = null; activationCode a17 = null; eid a18 = null; android a19 = null; androidx a20 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("isEuiccProvisioned a0 = null; EuiccOtaManager a1 = null; UiccAccessRule a2 = null; getDownloadableSubscriptionMetadata a3 = null; eraseSubscriptions a4 = null; getSimSlotMapping a5 = null; setSimSlotMapping a6 = null; META_DATA_CARRIER_NAME a7 = null; BIND_EUICC_SERVICE a8 = null; ACTION_EUICC_OTA_STATUS_CHANGED a9 = null; sim a10 = null; subscription a11 = null; carrier a12 = null; embedded a13 = null; euicc a14 = null; esim a15 = null; profile a16 = null; activationCode a17 = null; eid a18 = null; android a19 = null; androidx a20 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "EuiccManager", "null", "val", "EuiccInfo", "null", "val", "SubscriptionManager", "null", "val", "SubscriptionInfo", "null", "val", "WIPE_EUICC", "null", "val", "getSubscriptionId", "null", "val", "INVALID_SUBSCRIPTION_ID", "null", "val", "DownloadableSubscription", "null", "val", "EuiccService", "null", "val", "EuiccCardManager", "null", "val", "createForCardId", "null", "val", "deleteSubscription", "null", "val", "downloadSubscription", "null", "val", "getAvailableMemoryInBytes", "null", "val", "getEid", "null", "val", "getEuiccInfo", "null", "val", "isSimPortAvailable", "null", "val", "startResolutionActivity", "null", "val", "switchToSubscription", "null", "val", "updateSubscriptionNickname", "null", "val", "forActivationCode", "null", "val", "getEncodedActivationCode", "null", "val", "getConfirmationCode", "null", "val", "setConfirmationCode", "null", "val", "setEncodedActivationCode", "null", "val", "getOsVersion", "null", "val", "isEmbedded", "null", "val", "isOpportunistic", "null", "val", "getCardId", "null", "val", "getPortIndex", "null", "val", "ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS", "null", "val", "ACTION_NOTIFY_CARRIER_SETUP_INCOMPLETE", "null", "val", "ACTION_START_EUICC_ACTIVATION", "null", "val", "ACTION_BIND_CARRIER_PROVISIONING_SERVICE", "null", "val", "EMBEDDED_SUBSCRIPTION_RESULT_ERROR", "null", "val", "EMBEDDED_SUBSCRIPTION_RESULT_OK", "null", "val", "EMBEDDED_SUBSCRIPTION_RESULT_RESOLVABLE_ERROR", "null", "val", "ERROR_ADDRESS_MISSING", "null", "val", "ERROR_CARRIER_LOCKED", "null", "val", "ERROR_CERTIFICATE_ERROR", "null", "val", "ERROR_CONNECTION_ERROR", "null", "val", "ERROR_DISALLOWED_BY_PPR", "null", "val", "ERROR_EUICC_INSUFFICIENT_MEMORY", "null", "val", "ERROR_EUICC_MISSING", "null", "val", "ERROR_INCOMPATIBLE_CARRIER", "null", "val", "ERROR_INSTALL_PROFILE", "null", "val", "ERROR_INVALID_ACTIVATION_CODE", "null", "val", "ERROR_INVALID_CONFIRMATION_CODE", "null", "val", "ERROR_INVALID_PORT", "null", "val", "ERROR_INVALID_RESPONSE", "null", "val", "ERROR_NO_PROFILES_AVAILABLE", "null", "val", "ERROR_OPERATION_BUSY", "null", "val", "ERROR_SIM_MISSING", "null", "val", "ERROR_TIME_OUT", "null", "val", "ERROR_UNSUPPORTED_VERSION", "null", "val", "EUICC_MEMORY_FIELD_UNAVAILABLE", "null", "val", "EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE", "null", "val", "EXTRA_EMBEDDED_SUBSCRIPTION_DOWNLOADABLE_SUBSCRIPTION", "null", "val", "EXTRA_EMBEDDED_SUBSCRIPTION_ERROR_CODE", "null", "val", "EXTRA_EMBEDDED_SUBSCRIPTION_OPERATION_CODE", "null", "val", "EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_REASON_CODE", "null", "val", "EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_SUBJECT_CODE", "null", "val", "EXTRA_USE_QR_SCANNER", "null", "val", "META_DATA_CARRIER_ICON", "null", "val", "OPERATION_APDU", "null", "val", "OPERATION_DOWNLOAD", "null", "val", "OPERATION_EUICC_CARD", "null", "val", "OPERATION_EUICC_GSMA", "null", "val", "OPERATION_HTTP", "null", "val", "OPERATION_METADATA", "null", "val", "OPERATION_SIM_SLOT", "null", "val", "OPERATION_SMDX", "null", "val", "OPERATION_SMDX_SUBJECT_REASON_CODE", "null", "val", "OPERATION_SWITCH", "null", "val", "OPERATION_SYSTEM", "null", "val", "EUICC_SERVICE", "null", "val", "FEATURE_TELEPHONY_EUICC", "null", "val", "FEATURE_TELEPHONY_EUICC_MEP", "null", "val", "WRITE_EMBEDDED_SUBSCRIPTIONS", "null", "val", "encodedActivationCode", "null", "val", "confirmationCode", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: EuiccManager = null; val a1: EuiccInfo = null; val a2: SubscriptionManager = null; val a3: SubscriptionInfo = null; val a4: WIPE_EUICC = null; val a5: getSubscriptionId = null; val a6: INVALID_SUBSCRIPTION_ID = null; val a7: DownloadableSubscription = null; val a8: EuiccService = null; val a9: EuiccCardManager = null; val a10: createForCardId = null; val a11: deleteSubscription = null; val a12: downloadSubscription = null; val a13: getAvailableMemoryInBytes = null; val a14: getEid = null; val a15: getEuiccInfo = null; val a16: isSimPortAvailable = null; val a17: startResolutionActivity = null; val a18: switchToSubscription = null; val a19: updateSubscriptionNickname = null; val a20: forActivationCode = null; val a21: getEncodedActivationCode = null; val a22: getConfirmationCode = null; val a23: setConfirmationCode = null; val a24: setEncodedActivationCode = null; val a25: getOsVersion = null; val a26: isEmbedded = null; val a27: isOpportunistic = null; val a28: getCardId = null; val a29: getPortIndex = null; val a30: ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS = null; val a31: ACTION_NOTIFY_CARRIER_SETUP_INCOMPLETE = null; val a32: ACTION_START_EUICC_ACTIVATION = null; val a33: ACTION_BIND_CARRIER_PROVISIONING_SERVICE = null; val a34: EMBEDDED_SUBSCRIPTION_RESULT_ERROR = null; val a35: EMBEDDED_SUBSCRIPTION_RESULT_OK = null; val a36: EMBEDDED_SUBSCRIPTION_RESULT_RESOLVABLE_ERROR = null; val a37: ERROR_ADDRESS_MISSING = null; val a38: ERROR_CARRIER_LOCKED = null; val a39: ERROR_CERTIFICATE_ERROR = null; val a40: ERROR_CONNECTION_ERROR = null; val a41: ERROR_DISALLOWED_BY_PPR = null; val a42: ERROR_EUICC_INSUFFICIENT_MEMORY = null; val a43: ERROR_EUICC_MISSING = null; val a44: ERROR_INCOMPATIBLE_CARRIER = null; val a45: ERROR_INSTALL_PROFILE = null; val a46: ERROR_INVALID_ACTIVATION_CODE = null; val a47: ERROR_INVALID_CONFIRMATION_CODE = null; val a48: ERROR_INVALID_PORT = null; val a49: ERROR_INVALID_RESPONSE = null; val a50: ERROR_NO_PROFILES_AVAILABLE = null; val a51: ERROR_OPERATION_BUSY = null; val a52: ERROR_SIM_MISSING = null; val a53: ERROR_TIME_OUT = null; val a54: ERROR_UNSUPPORTED_VERSION = null; val a55: EUICC_MEMORY_FIELD_UNAVAILABLE = null; val a56: EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE = null; val a57: EXTRA_EMBEDDED_SUBSCRIPTION_DOWNLOADABLE_SUBSCRIPTION = null; val a58: EXTRA_EMBEDDED_SUBSCRIPTION_ERROR_CODE = null; val a59: EXTRA_EMBEDDED_SUBSCRIPTION_OPERATION_CODE = null; val a60: EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_REASON_CODE = null; val a61: EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_SUBJECT_CODE = null; val a62: EXTRA_USE_QR_SCANNER = null; val a63: META_DATA_CARRIER_ICON = null; val a64: OPERATION_APDU = null; val a65: OPERATION_DOWNLOAD = null; val a66: OPERATION_EUICC_CARD = null; val a67: OPERATION_EUICC_GSMA = null; val a68: OPERATION_HTTP = null; val a69: OPERATION_METADATA = null; val a70: OPERATION_SIM_SLOT = null; val a71: OPERATION_SMDX = null; val a72: OPERATION_SMDX_SUBJECT_REASON_CODE = null; val a73: OPERATION_SWITCH = null; val a74: OPERATION_SYSTEM = null; val a75: EUICC_SERVICE = null; val a76: FEATURE_TELEPHONY_EUICC = null; val a77: FEATURE_TELEPHONY_EUICC_MEP = null; val a78: WRITE_EMBEDDED_SUBSCRIPTIONS = null; val a79: encodedActivationCode = null; val a80: confirmationCode = null; val a81: sim = null; val a82: subscription = null; val a83: carrier = null; val a84: embedded = null; val a85: euicc = null; val a86: esim = null; val a87: profile = null; val a88: activationCode = null; val a89: eid = null; val a90: android = null; val a91: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: EuiccManager = null; val a1: EuiccInfo = null; val a2: SubscriptionManager = null; val a3: SubscriptionInfo = null; val a4: WIPE_EUICC = null; val a5: getSubscriptionId = null; val a6: INVALID_SUBSCRIPTION_ID = null; val a7: DownloadableSubscription = null; val a8: EuiccService = null; val a9: EuiccCardManager = null; val a10: createForCardId = null; val a11: deleteSubscription = null; val a12: downloadSubscription = null; val a13: getAvailableMemoryInBytes = null; val a14: getEid = null; val a15: getEuiccInfo = null; val a16: isSimPortAvailable = null; val a17: startResolutionActivity = null; val a18: switchToSubscription = null; val a19: updateSubscriptionNickname = null; val a20: forActivationCode = null; val a21: getEncodedActivationCode = null; val a22: getConfirmationCode = null; val a23: setConfirmationCode = null; val a24: setEncodedActivationCode = null; val a25: getOsVersion = null; val a26: isEmbedded = null; val a27: isOpportunistic = null; val a28: getCardId = null; val a29: getPortIndex = null; val a30: ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS = null; val a31: ACTION_NOTIFY_CARRIER_SETUP_INCOMPLETE = null; val a32: ACTION_START_EUICC_ACTIVATION = null; val a33: ACTION_BIND_CARRIER_PROVISIONING_SERVICE = null; val a34: EMBEDDED_SUBSCRIPTION_RESULT_ERROR = null; val a35: EMBEDDED_SUBSCRIPTION_RESULT_OK = null; val a36: EMBEDDED_SUBSCRIPTION_RESULT_RESOLVABLE_ERROR = null; val a37: ERROR_ADDRESS_MISSING = null; val a38: ERROR_CARRIER_LOCKED = null; val a39: ERROR_CERTIFICATE_ERROR = null; val a40: ERROR_CONNECTION_ERROR = null; val a41: ERROR_DISALLOWED_BY_PPR = null; val a42: ERROR_EUICC_INSUFFICIENT_MEMORY = null; val a43: ERROR_EUICC_MISSING = null; val a44: ERROR_INCOMPATIBLE_CARRIER = null; val a45: ERROR_INSTALL_PROFILE = null; val a46: ERROR_INVALID_ACTIVATION_CODE = null; val a47: ERROR_INVALID_CONFIRMATION_CODE = null; val a48: ERROR_INVALID_PORT = null; val a49: ERROR_INVALID_RESPONSE = null; val a50: ERROR_NO_PROFILES_AVAILABLE = null; val a51: ERROR_OPERATION_BUSY = null; val a52: ERROR_SIM_MISSING = null; val a53: ERROR_TIME_OUT = null; val a54: ERROR_UNSUPPORTED_VERSION = null; val a55: EUICC_MEMORY_FIELD_UNAVAILABLE = null; val a56: EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE = null; val a57: EXTRA_EMBEDDED_SUBSCRIPTION_DOWNLOADABLE_SUBSCRIPTION = null; val a58: EXTRA_EMBEDDED_SUBSCRIPTION_ERROR_CODE = null; val a59: EXTRA_EMBEDDED_SUBSCRIPTION_OPERATION_CODE = null; val a60: EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_REASON_CODE = null; val a61: EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_SUBJECT_CODE = null; val a62: EXTRA_USE_QR_SCANNER = null; val a63: META_DATA_CARRIER_ICON = null; val a64: OPERATION_APDU = null; val a65: OPERATION_DOWNLOAD = null; val a66: OPERATION_EUICC_CARD = null; val a67: OPERATION_EUICC_GSMA = null; val a68: OPERATION_HTTP = null; val a69: OPERATION_METADATA = null; val a70: OPERATION_SIM_SLOT = null; val a71: OPERATION_SMDX = null; val a72: OPERATION_SMDX_SUBJECT_REASON_CODE = null; val a73: OPERATION_SWITCH = null; val a74: OPERATION_SYSTEM = null; val a75: EUICC_SERVICE = null; val a76: FEATURE_TELEPHONY_EUICC = null; val a77: FEATURE_TELEPHONY_EUICC_MEP = null; val a78: WRITE_EMBEDDED_SUBSCRIPTIONS = null; val a79: encodedActivationCode = null; val a80: confirmationCode = null; val a81: sim = null; val a82: subscription = null; val a83: carrier = null; val a84: embedded = null; val a85: euicc = null; val a86: esim = null; val a87: profile = null; val a88: activationCode = null; val a89: eid = null; val a90: android = null; val a91: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: isEuiccProvisioned = null; val a1: EuiccOtaManager = null; val a2: UiccAccessRule = null; val a3: getDownloadableSubscriptionMetadata = null; val a4: eraseSubscriptions = null; val a5: getSimSlotMapping = null; val a6: setSimSlotMapping = null; val a7: META_DATA_CARRIER_NAME = null; val a8: BIND_EUICC_SERVICE = null; val a9: ACTION_EUICC_OTA_STATUS_CHANGED = null; val a10: sim = null; val a11: subscription = null; val a12: carrier = null; val a13: embedded = null; val a14: euicc = null; val a15: esim = null; val a16: profile = null; val a17: activationCode = null; val a18: eid = null; val a19: android = null; val a20: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: isEuiccProvisioned = null; val a1: EuiccOtaManager = null; val a2: UiccAccessRule = null; val a3: getDownloadableSubscriptionMetadata = null; val a4: eraseSubscriptions = null; val a5: getSimSlotMapping = null; val a6: setSimSlotMapping = null; val a7: META_DATA_CARRIER_NAME = null; val a8: BIND_EUICC_SERVICE = null; val a9: ACTION_EUICC_OTA_STATUS_CHANGED = null; val a10: sim = null; val a11: subscription = null; val a12: carrier = null; val a13: embedded = null; val a14: euicc = null; val a15: esim = null; val a16: profile = null; val a17: activationCode = null; val a18: eid = null; val a19: android = null; val a20: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun esim404JsSwiftGroovyObjc() {
        // v0.1.404 esim audit: JS window dyes as before and EuiccManager stays plain, Swift EuiccManager stays plain, Groovy EuiccService dyes, ObjC EuiccManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = EuiccManager; const a1 = DownloadableSubscription; const a2 = ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS; const a3 = sim; const a4 = esim; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = EuiccManager; const a1 = DownloadableSubscription; const a2 = ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS; const a3 = sim; const a4 = esim; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = EuiccManager; const a1 = DownloadableSubscription; const a2 = ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS; const a3 = sim; const a4 = esim; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = EuiccManager; const a1 = DownloadableSubscription; const a2 = ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS; const a3 = sim; const a4 = esim; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: EuiccManager = x; let a1: DownloadableSubscription = x; let a2: ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS = x; let a3: sim = x; let a4: esim = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: EuiccManager = x; let a1: DownloadableSubscription = x; let a2: ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS = x; let a3: sim = x; let a4: esim = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: EuiccManager = x; let a1: DownloadableSubscription = x; let a2: ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS = x; let a3: sim = x; let a4: esim = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: EuiccManager = x; let a1: DownloadableSubscription = x; let a2: ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS = x; let a3: sim = x; let a4: esim = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: EuiccManager = x; var a1: DownloadableSubscription = x; var a2: PHPickerViewController = x; var a3: sim = x; var a4: esim = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: EuiccManager = x; var a1: DownloadableSubscription = x; var a2: PHPickerViewController = x; var a3: sim = x; var a4: esim = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: EuiccManager = x; var a1: DownloadableSubscription = x; var a2: PHPickerViewController = x; var a3: sim = x; var a4: esim = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: EuiccManager = x; var a1: DownloadableSubscription = x; var a2: PHPickerViewController = x; var a3: sim = x; var a4: esim = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("EuiccManager", "null", "EuiccInfo", "null", "SubscriptionManager", "null", "SubscriptionInfo", "null", "WIPE_EUICC", "null", "getSubscriptionId", "null", "INVALID_SUBSCRIPTION_ID", "null", "DownloadableSubscription", "null", "EuiccService", "null", "EuiccCardManager", "null", "createForCardId", "null", "deleteSubscription", "null", "downloadSubscription", "null", "getAvailableMemoryInBytes", "null", "getEid", "null", "getEuiccInfo", "null", "isSimPortAvailable", "null", "startResolutionActivity", "null", "switchToSubscription", "null", "updateSubscriptionNickname", "null", "forActivationCode", "null", "getEncodedActivationCode", "null", "getConfirmationCode", "null", "setConfirmationCode", "null", "setEncodedActivationCode", "null", "getOsVersion", "null", "isEmbedded", "null", "isOpportunistic", "null", "getCardId", "null", "getPortIndex", "null", "ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS", "null", "ACTION_NOTIFY_CARRIER_SETUP_INCOMPLETE", "null", "ACTION_START_EUICC_ACTIVATION", "null", "ACTION_BIND_CARRIER_PROVISIONING_SERVICE", "null", "EMBEDDED_SUBSCRIPTION_RESULT_ERROR", "null", "EMBEDDED_SUBSCRIPTION_RESULT_OK", "null", "EMBEDDED_SUBSCRIPTION_RESULT_RESOLVABLE_ERROR", "null", "ERROR_ADDRESS_MISSING", "null", "ERROR_CARRIER_LOCKED", "null", "ERROR_CERTIFICATE_ERROR", "null", "ERROR_CONNECTION_ERROR", "null", "ERROR_DISALLOWED_BY_PPR", "null", "ERROR_EUICC_INSUFFICIENT_MEMORY", "null", "ERROR_EUICC_MISSING", "null", "ERROR_INCOMPATIBLE_CARRIER", "null", "ERROR_INSTALL_PROFILE", "null", "ERROR_INVALID_ACTIVATION_CODE", "null", "ERROR_INVALID_CONFIRMATION_CODE", "null", "ERROR_INVALID_PORT", "null", "ERROR_INVALID_RESPONSE", "null", "ERROR_NO_PROFILES_AVAILABLE", "null", "ERROR_OPERATION_BUSY", "null", "ERROR_SIM_MISSING", "null", "ERROR_TIME_OUT", "null", "ERROR_UNSUPPORTED_VERSION", "null", "EUICC_MEMORY_FIELD_UNAVAILABLE", "null", "EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE", "null", "EXTRA_EMBEDDED_SUBSCRIPTION_DOWNLOADABLE_SUBSCRIPTION", "null", "EXTRA_EMBEDDED_SUBSCRIPTION_ERROR_CODE", "null", "EXTRA_EMBEDDED_SUBSCRIPTION_OPERATION_CODE", "null", "EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_REASON_CODE", "null", "EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_SUBJECT_CODE", "null", "EXTRA_USE_QR_SCANNER", "null", "META_DATA_CARRIER_ICON", "null", "OPERATION_APDU", "null", "OPERATION_DOWNLOAD", "null", "OPERATION_EUICC_CARD", "null", "OPERATION_EUICC_GSMA", "null", "OPERATION_HTTP", "null", "OPERATION_METADATA", "null", "OPERATION_SIM_SLOT", "null", "OPERATION_SMDX", "null", "OPERATION_SMDX_SUBJECT_REASON_CODE", "null", "OPERATION_SWITCH", "null", "OPERATION_SYSTEM", "null", "EUICC_SERVICE", "null", "FEATURE_TELEPHONY_EUICC", "null", "FEATURE_TELEPHONY_EUICC_MEP", "null", "WRITE_EMBEDDED_SUBSCRIPTIONS", "null", "encodedActivationCode", "null", "confirmationCode", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("EuiccManager a0 = null; EuiccInfo a1 = null; SubscriptionManager a2 = null; SubscriptionInfo a3 = null; WIPE_EUICC a4 = null; getSubscriptionId a5 = null; INVALID_SUBSCRIPTION_ID a6 = null; DownloadableSubscription a7 = null; EuiccService a8 = null; EuiccCardManager a9 = null; createForCardId a10 = null; deleteSubscription a11 = null; downloadSubscription a12 = null; getAvailableMemoryInBytes a13 = null; getEid a14 = null; getEuiccInfo a15 = null; isSimPortAvailable a16 = null; startResolutionActivity a17 = null; switchToSubscription a18 = null; updateSubscriptionNickname a19 = null; forActivationCode a20 = null; getEncodedActivationCode a21 = null; getConfirmationCode a22 = null; setConfirmationCode a23 = null; setEncodedActivationCode a24 = null; getOsVersion a25 = null; isEmbedded a26 = null; isOpportunistic a27 = null; getCardId a28 = null; getPortIndex a29 = null; ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS a30 = null; ACTION_NOTIFY_CARRIER_SETUP_INCOMPLETE a31 = null; ACTION_START_EUICC_ACTIVATION a32 = null; ACTION_BIND_CARRIER_PROVISIONING_SERVICE a33 = null; EMBEDDED_SUBSCRIPTION_RESULT_ERROR a34 = null; EMBEDDED_SUBSCRIPTION_RESULT_OK a35 = null; EMBEDDED_SUBSCRIPTION_RESULT_RESOLVABLE_ERROR a36 = null; ERROR_ADDRESS_MISSING a37 = null; ERROR_CARRIER_LOCKED a38 = null; ERROR_CERTIFICATE_ERROR a39 = null; ERROR_CONNECTION_ERROR a40 = null; ERROR_DISALLOWED_BY_PPR a41 = null; ERROR_EUICC_INSUFFICIENT_MEMORY a42 = null; ERROR_EUICC_MISSING a43 = null; ERROR_INCOMPATIBLE_CARRIER a44 = null; ERROR_INSTALL_PROFILE a45 = null; ERROR_INVALID_ACTIVATION_CODE a46 = null; ERROR_INVALID_CONFIRMATION_CODE a47 = null; ERROR_INVALID_PORT a48 = null; ERROR_INVALID_RESPONSE a49 = null; ERROR_NO_PROFILES_AVAILABLE a50 = null; ERROR_OPERATION_BUSY a51 = null; ERROR_SIM_MISSING a52 = null; ERROR_TIME_OUT a53 = null; ERROR_UNSUPPORTED_VERSION a54 = null; EUICC_MEMORY_FIELD_UNAVAILABLE a55 = null; EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE a56 = null; EXTRA_EMBEDDED_SUBSCRIPTION_DOWNLOADABLE_SUBSCRIPTION a57 = null; EXTRA_EMBEDDED_SUBSCRIPTION_ERROR_CODE a58 = null; EXTRA_EMBEDDED_SUBSCRIPTION_OPERATION_CODE a59 = null; EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_REASON_CODE a60 = null; EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_SUBJECT_CODE a61 = null; EXTRA_USE_QR_SCANNER a62 = null; META_DATA_CARRIER_ICON a63 = null; OPERATION_APDU a64 = null; OPERATION_DOWNLOAD a65 = null; OPERATION_EUICC_CARD a66 = null; OPERATION_EUICC_GSMA a67 = null; OPERATION_HTTP a68 = null; OPERATION_METADATA a69 = null; OPERATION_SIM_SLOT a70 = null; OPERATION_SMDX a71 = null; OPERATION_SMDX_SUBJECT_REASON_CODE a72 = null; OPERATION_SWITCH a73 = null; OPERATION_SYSTEM a74 = null; EUICC_SERVICE a75 = null; FEATURE_TELEPHONY_EUICC a76 = null; FEATURE_TELEPHONY_EUICC_MEP a77 = null; WRITE_EMBEDDED_SUBSCRIPTIONS a78 = null; encodedActivationCode a79 = null; confirmationCode a80 = null; sim a81 = null; subscription a82 = null; carrier a83 = null; embedded a84 = null; euicc a85 = null; esim a86 = null; profile a87 = null; activationCode a88 = null; eid a89 = null; android a90 = null; androidx a91 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("EuiccManager a0 = null; EuiccInfo a1 = null; SubscriptionManager a2 = null; SubscriptionInfo a3 = null; WIPE_EUICC a4 = null; getSubscriptionId a5 = null; INVALID_SUBSCRIPTION_ID a6 = null; DownloadableSubscription a7 = null; EuiccService a8 = null; EuiccCardManager a9 = null; createForCardId a10 = null; deleteSubscription a11 = null; downloadSubscription a12 = null; getAvailableMemoryInBytes a13 = null; getEid a14 = null; getEuiccInfo a15 = null; isSimPortAvailable a16 = null; startResolutionActivity a17 = null; switchToSubscription a18 = null; updateSubscriptionNickname a19 = null; forActivationCode a20 = null; getEncodedActivationCode a21 = null; getConfirmationCode a22 = null; setConfirmationCode a23 = null; setEncodedActivationCode a24 = null; getOsVersion a25 = null; isEmbedded a26 = null; isOpportunistic a27 = null; getCardId a28 = null; getPortIndex a29 = null; ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS a30 = null; ACTION_NOTIFY_CARRIER_SETUP_INCOMPLETE a31 = null; ACTION_START_EUICC_ACTIVATION a32 = null; ACTION_BIND_CARRIER_PROVISIONING_SERVICE a33 = null; EMBEDDED_SUBSCRIPTION_RESULT_ERROR a34 = null; EMBEDDED_SUBSCRIPTION_RESULT_OK a35 = null; EMBEDDED_SUBSCRIPTION_RESULT_RESOLVABLE_ERROR a36 = null; ERROR_ADDRESS_MISSING a37 = null; ERROR_CARRIER_LOCKED a38 = null; ERROR_CERTIFICATE_ERROR a39 = null; ERROR_CONNECTION_ERROR a40 = null; ERROR_DISALLOWED_BY_PPR a41 = null; ERROR_EUICC_INSUFFICIENT_MEMORY a42 = null; ERROR_EUICC_MISSING a43 = null; ERROR_INCOMPATIBLE_CARRIER a44 = null; ERROR_INSTALL_PROFILE a45 = null; ERROR_INVALID_ACTIVATION_CODE a46 = null; ERROR_INVALID_CONFIRMATION_CODE a47 = null; ERROR_INVALID_PORT a48 = null; ERROR_INVALID_RESPONSE a49 = null; ERROR_NO_PROFILES_AVAILABLE a50 = null; ERROR_OPERATION_BUSY a51 = null; ERROR_SIM_MISSING a52 = null; ERROR_TIME_OUT a53 = null; ERROR_UNSUPPORTED_VERSION a54 = null; EUICC_MEMORY_FIELD_UNAVAILABLE a55 = null; EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE a56 = null; EXTRA_EMBEDDED_SUBSCRIPTION_DOWNLOADABLE_SUBSCRIPTION a57 = null; EXTRA_EMBEDDED_SUBSCRIPTION_ERROR_CODE a58 = null; EXTRA_EMBEDDED_SUBSCRIPTION_OPERATION_CODE a59 = null; EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_REASON_CODE a60 = null; EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_SUBJECT_CODE a61 = null; EXTRA_USE_QR_SCANNER a62 = null; META_DATA_CARRIER_ICON a63 = null; OPERATION_APDU a64 = null; OPERATION_DOWNLOAD a65 = null; OPERATION_EUICC_CARD a66 = null; OPERATION_EUICC_GSMA a67 = null; OPERATION_HTTP a68 = null; OPERATION_METADATA a69 = null; OPERATION_SIM_SLOT a70 = null; OPERATION_SMDX a71 = null; OPERATION_SMDX_SUBJECT_REASON_CODE a72 = null; OPERATION_SWITCH a73 = null; OPERATION_SYSTEM a74 = null; EUICC_SERVICE a75 = null; FEATURE_TELEPHONY_EUICC a76 = null; FEATURE_TELEPHONY_EUICC_MEP a77 = null; WRITE_EMBEDDED_SUBSCRIPTIONS a78 = null; encodedActivationCode a79 = null; confirmationCode a80 = null; sim a81 = null; subscription a82 = null; carrier a83 = null; embedded a84 = null; euicc a85 = null; esim a86 = null; profile a87 = null; activationCode a88 = null; eid a89 = null; android a90 = null; androidx a91 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("isEuiccProvisioned a0 = null; EuiccOtaManager a1 = null; UiccAccessRule a2 = null; getDownloadableSubscriptionMetadata a3 = null; eraseSubscriptions a4 = null; getSimSlotMapping a5 = null; setSimSlotMapping a6 = null; META_DATA_CARRIER_NAME a7 = null; BIND_EUICC_SERVICE a8 = null; ACTION_EUICC_OTA_STATUS_CHANGED a9 = null; sim a10 = null; subscription a11 = null; carrier a12 = null; embedded a13 = null; euicc a14 = null; esim a15 = null; profile a16 = null; activationCode a17 = null; eid a18 = null; android a19 = null; androidx a20 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("isEuiccProvisioned a0 = null; EuiccOtaManager a1 = null; UiccAccessRule a2 = null; getDownloadableSubscriptionMetadata a3 = null; eraseSubscriptions a4 = null; getSimSlotMapping a5 = null; setSimSlotMapping a6 = null; META_DATA_CARRIER_NAME a7 = null; BIND_EUICC_SERVICE a8 = null; ACTION_EUICC_OTA_STATUS_CHANGED a9 = null; sim a10 = null; subscription a11 = null; carrier a12 = null; embedded a13 = null; euicc a14 = null; esim a15 = null; profile a16 = null; activationCode a17 = null; eid a18 = null; android a19 = null; androidx a20 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("EuiccManager *a0 = nil; DownloadableSubscription *a1 = nil; PHPickerViewController *a2 = nil; sim *a3 = nil; esim *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("EuiccManager *a0 = nil; DownloadableSubscription *a1 = nil; PHPickerViewController *a2 = nil; sim *a3 = nil; esim *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("EuiccManager *a0 = nil; DownloadableSubscription *a1 = nil; PHPickerViewController *a2 = nil; sim *a3 = nil; esim *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("EuiccManager *a0 = nil; DownloadableSubscription *a1 = nil; PHPickerViewController *a2 = nil; sim *a3 = nil; esim *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun esim404DartCsHtmlPythonConfirm() {
        // v0.1.404 esim audit: Dart ImagePicker dyes as before and EuiccManager stays plain, C# FileOpenPicker dyes as before; HTML data-esim and esim dye as before, Python EuiccManager stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: EuiccManager = x; var a1: DownloadableSubscription = x; var a2: downloadSubscription = x; var a3: ImagePicker = x; var a4: sim = x; var a5: esim = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: EuiccManager = x; var a1: DownloadableSubscription = x; var a2: downloadSubscription = x; var a3: ImagePicker = x; var a4: sim = x; var a5: esim = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: EuiccManager = x; var a1: DownloadableSubscription = x; var a2: downloadSubscription = x; var a3: ImagePicker = x; var a4: sim = x; var a5: esim = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: EuiccManager = x; var a1: DownloadableSubscription = x; var a2: downloadSubscription = x; var a3: ImagePicker = x; var a4: sim = x; var a5: esim = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("EuiccManager a0 = null; DownloadableSubscription a1 = null; Euicc a2 = null; FileOpenPicker a3 = null; sim a4 = null; esim a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("EuiccManager a0 = null; DownloadableSubscription a1 = null; Euicc a2 = null; FileOpenPicker a3 = null; sim a4 = null; esim a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("EuiccManager a0 = null; DownloadableSubscription a1 = null; Euicc a2 = null; FileOpenPicker a3 = null; sim a4 = null; esim a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("EuiccManager a0 = null; DownloadableSubscription a1 = null; Euicc a2 = null; FileOpenPicker a3 = null; sim a4 = null; esim a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-esim", "esim", "</div", "<script", "</script"),
            keywords("<div data-esim=\"sim\" esim=\"x\"></div><script>const a = esim;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"sim\"", "\"x\""),
            strings("<div data-esim=\"sim\" esim=\"x\"></div><script>const a = esim;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-esim", "esim", "</div", "<script", "</script"),
            keywords("<div data-esim=\"sim\" esim=\"x\"></div><script>const a = esim;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"sim\"", "\"x\""),
            strings("<div data-esim=\"sim\" esim=\"x\"></div><script>const a = esim;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = EuiccManager\nb = DownloadableSubscription\nc = sim\nd = esim\ne = ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = EuiccManager\nb = DownloadableSubscription\nc = sim\nd = esim\ne = ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = EuiccManager\nb = DownloadableSubscription\nc = sim\nd = esim\ne = ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = EuiccManager\nb = DownloadableSubscription\nc = sim\nd = esim\ne = ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: EsimScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: EsimScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 404\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 404\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 404\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 404\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = EsimScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = EsimScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 404; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 404; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 404\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 404\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 404\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 404\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 404; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 404; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 404; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 404; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: EsimScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: EsimScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 404\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 404\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 404\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 404\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = EsimScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = EsimScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 404; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 404; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 404\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 404\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 404\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 404\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 404; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 404; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 404; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 404; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("EsimScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("EsimScreen true", SyntaxLanguage.PLAIN)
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
            keywords("EsimScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("EsimScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
