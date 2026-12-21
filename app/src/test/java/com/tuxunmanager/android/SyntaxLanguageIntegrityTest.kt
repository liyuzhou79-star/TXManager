package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageIntegrityTest: integrity audit tests
 * in v0.1.409 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageIntegrityTest {

    @Test
    fun integrity409KotlinJavaScala() {
        // v0.1.409 integrity audit: Kotlin IntegrityDialogTypeCode and MEETS_DEVICE_INTEGRITY, Java decodeIntegrityToken, Scala IntegrityDialogTypeCode, IntegrityManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "IntegrityManager", "val", "IntegrityTokenRequest", "val", "IntegrityTokenResponse", "val", "StandardIntegrityManager", "val", "requestIntegrityToken", "val", "prepareIntegrityToken", "val", "setCloudProjectNumber", "val", "setNonce", "val", "setRequestHash", "val", "IntegrityDialogTypeCode", "val", "IntegrityDialogResponseCode", "val", "StandardIntegrityDialogRequest", "val", "SafetyNet", "val", "SafetyNetApi", "val", "AttestationResponse", "val", "decodeIntegrityToken", "val", "setIntegrityTokenResponse", "val", "setStandardIntegrityResponse", "val", "getDialogResponseCode", "val", "showDialog", "val", "verifyWithRecaptcha", "val", "appRecognitionVerdict", "val", "deviceRecognitionVerdict", "val", "appLicensingVerdict", "val", "appAccessRiskVerdict", "val", "playProtectVerdict", "val", "certificateSha256Digest", "val", "requestPackageName", "val", "recentDeviceActivity", "val", "deviceActivityLevel", "val", "MEETS_DEVICE_INTEGRITY", "val", "MEETS_BASIC_INTEGRITY", "val", "MEETS_STRONG_INTEGRITY", "val", "MEETS_VIRTUAL_INTEGRITY", "val", "PLAY_RECOGNIZED", "val", "UNRECOGNIZED_VERSION", "val", "UNLICENSED", "val", "API_NOT_AVAILABLE", "val", "NETWORK_ERROR", "val", "PLAY_STORE_ACCOUNT_NOT_FOUND", "val", "APP_NOT_INSTALLED", "val", "PLAY_STORE_VERSION_OUTDATED", "val", "PLAY_SERVICES_VERSION_OUTDATED", "val", "CLOUD_PROJECT_NUMBER_IS_INVALID", "val", "NONCE_TOO_SHORT", "val", "NONCE_TOO_LONG", "val", "NONCE_IS_NOT_BASE64", "val", "CLIENT_TRANSIENT_ERROR", "val", "REQUEST_HASH_TOO_LONG", "val", "GET_LICENSED", "val", "GET_INTEGRITY", "val", "DIALOG_SUCCESSFUL", "val", "DIALOG_CANCELLED", "val", "DIALOG_FAILED", "val", "DIALOG_UNAVAILABLE", "val", "KeyAttestation", "val", "DeviceAttestation", "val", "appIntegrity", "val", "deviceIntegrity", "val", "accountDetails", "val", "environmentDetails", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: IntegrityManager = x; val a1: IntegrityTokenRequest = x; val a2: IntegrityTokenResponse = x; val a3: StandardIntegrityManager = x; val a4: requestIntegrityToken = x; val a5: prepareIntegrityToken = x; val a6: setCloudProjectNumber = x; val a7: setNonce = x; val a8: setRequestHash = x; val a9: IntegrityDialogTypeCode = x; val a10: IntegrityDialogResponseCode = x; val a11: StandardIntegrityDialogRequest = x; val a12: SafetyNet = x; val a13: SafetyNetApi = x; val a14: AttestationResponse = x; val a15: decodeIntegrityToken = x; val a16: setIntegrityTokenResponse = x; val a17: setStandardIntegrityResponse = x; val a18: getDialogResponseCode = x; val a19: showDialog = x; val a20: verifyWithRecaptcha = x; val a21: appRecognitionVerdict = x; val a22: deviceRecognitionVerdict = x; val a23: appLicensingVerdict = x; val a24: appAccessRiskVerdict = x; val a25: playProtectVerdict = x; val a26: certificateSha256Digest = x; val a27: requestPackageName = x; val a28: recentDeviceActivity = x; val a29: deviceActivityLevel = x; val a30: MEETS_DEVICE_INTEGRITY = x; val a31: MEETS_BASIC_INTEGRITY = x; val a32: MEETS_STRONG_INTEGRITY = x; val a33: MEETS_VIRTUAL_INTEGRITY = x; val a34: PLAY_RECOGNIZED = x; val a35: UNRECOGNIZED_VERSION = x; val a36: UNLICENSED = x; val a37: API_NOT_AVAILABLE = x; val a38: NETWORK_ERROR = x; val a39: PLAY_STORE_ACCOUNT_NOT_FOUND = x; val a40: APP_NOT_INSTALLED = x; val a41: PLAY_STORE_VERSION_OUTDATED = x; val a42: PLAY_SERVICES_VERSION_OUTDATED = x; val a43: CLOUD_PROJECT_NUMBER_IS_INVALID = x; val a44: NONCE_TOO_SHORT = x; val a45: NONCE_TOO_LONG = x; val a46: NONCE_IS_NOT_BASE64 = x; val a47: CLIENT_TRANSIENT_ERROR = x; val a48: REQUEST_HASH_TOO_LONG = x; val a49: GET_LICENSED = x; val a50: GET_INTEGRITY = x; val a51: DIALOG_SUCCESSFUL = x; val a52: DIALOG_CANCELLED = x; val a53: DIALOG_FAILED = x; val a54: DIALOG_UNAVAILABLE = x; val a55: KeyAttestation = x; val a56: DeviceAttestation = x; val a57: appIntegrity = x; val a58: deviceIntegrity = x; val a59: accountDetails = x; val a60: environmentDetails = x; val a61: integrity = x; val a62: verdict = x; val a63: token = x; val a64: nonce = x; val a65: attestation = x; val a66: play = x; val a67: device = x; val a68: app = x; val a69: android = x; val a70: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: IntegrityManager = x; val a1: IntegrityTokenRequest = x; val a2: IntegrityTokenResponse = x; val a3: StandardIntegrityManager = x; val a4: requestIntegrityToken = x; val a5: prepareIntegrityToken = x; val a6: setCloudProjectNumber = x; val a7: setNonce = x; val a8: setRequestHash = x; val a9: IntegrityDialogTypeCode = x; val a10: IntegrityDialogResponseCode = x; val a11: StandardIntegrityDialogRequest = x; val a12: SafetyNet = x; val a13: SafetyNetApi = x; val a14: AttestationResponse = x; val a15: decodeIntegrityToken = x; val a16: setIntegrityTokenResponse = x; val a17: setStandardIntegrityResponse = x; val a18: getDialogResponseCode = x; val a19: showDialog = x; val a20: verifyWithRecaptcha = x; val a21: appRecognitionVerdict = x; val a22: deviceRecognitionVerdict = x; val a23: appLicensingVerdict = x; val a24: appAccessRiskVerdict = x; val a25: playProtectVerdict = x; val a26: certificateSha256Digest = x; val a27: requestPackageName = x; val a28: recentDeviceActivity = x; val a29: deviceActivityLevel = x; val a30: MEETS_DEVICE_INTEGRITY = x; val a31: MEETS_BASIC_INTEGRITY = x; val a32: MEETS_STRONG_INTEGRITY = x; val a33: MEETS_VIRTUAL_INTEGRITY = x; val a34: PLAY_RECOGNIZED = x; val a35: UNRECOGNIZED_VERSION = x; val a36: UNLICENSED = x; val a37: API_NOT_AVAILABLE = x; val a38: NETWORK_ERROR = x; val a39: PLAY_STORE_ACCOUNT_NOT_FOUND = x; val a40: APP_NOT_INSTALLED = x; val a41: PLAY_STORE_VERSION_OUTDATED = x; val a42: PLAY_SERVICES_VERSION_OUTDATED = x; val a43: CLOUD_PROJECT_NUMBER_IS_INVALID = x; val a44: NONCE_TOO_SHORT = x; val a45: NONCE_TOO_LONG = x; val a46: NONCE_IS_NOT_BASE64 = x; val a47: CLIENT_TRANSIENT_ERROR = x; val a48: REQUEST_HASH_TOO_LONG = x; val a49: GET_LICENSED = x; val a50: GET_INTEGRITY = x; val a51: DIALOG_SUCCESSFUL = x; val a52: DIALOG_CANCELLED = x; val a53: DIALOG_FAILED = x; val a54: DIALOG_UNAVAILABLE = x; val a55: KeyAttestation = x; val a56: DeviceAttestation = x; val a57: appIntegrity = x; val a58: deviceIntegrity = x; val a59: accountDetails = x; val a60: environmentDetails = x; val a61: integrity = x; val a62: verdict = x; val a63: token = x; val a64: nonce = x; val a65: attestation = x; val a66: play = x; val a67: device = x; val a68: app = x; val a69: android = x; val a70: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "INTERNAL_ERROR", "val", "NO_ERROR", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: PlayIntegrityManager = x; val a1: IntegrityVerdict = x; val a2: DeviceIntegrityVerdict = x; val a3: AppIntegrityVerdict = x; val a4: warmUpIntegrityToken = x; val a5: requestDetails = x; val a6: LICENSED = x; val a7: UNEVALUATED = x; val a8: NO_ISSUES = x; val a9: POSSIBLE_RISK = x; val a10: MEDIUM_RISK = x; val a11: HIGH_RISK = x; val a12: INTERNAL_ERROR = x; val a13: NO_ERROR = x; val a14: setActivity = x; val a15: integrity = x; val a16: verdict = x; val a17: token = x; val a18: nonce = x; val a19: attestation = x; val a20: play = x; val a21: device = x; val a22: app = x; val a23: android = x; val a24: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: PlayIntegrityManager = x; val a1: IntegrityVerdict = x; val a2: DeviceIntegrityVerdict = x; val a3: AppIntegrityVerdict = x; val a4: warmUpIntegrityToken = x; val a5: requestDetails = x; val a6: LICENSED = x; val a7: UNEVALUATED = x; val a8: NO_ISSUES = x; val a9: POSSIBLE_RISK = x; val a10: MEDIUM_RISK = x; val a11: HIGH_RISK = x; val a12: INTERNAL_ERROR = x; val a13: NO_ERROR = x; val a14: setActivity = x; val a15: integrity = x; val a16: verdict = x; val a17: token = x; val a18: nonce = x; val a19: attestation = x; val a20: play = x; val a21: device = x; val a22: app = x; val a23: android = x; val a24: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("IntegrityManager", "null", "IntegrityTokenRequest", "null", "IntegrityTokenResponse", "null", "StandardIntegrityManager", "null", "requestIntegrityToken", "null", "prepareIntegrityToken", "null", "setCloudProjectNumber", "null", "setNonce", "null", "setRequestHash", "null", "IntegrityDialogTypeCode", "null", "IntegrityDialogResponseCode", "null", "StandardIntegrityDialogRequest", "null", "SafetyNet", "null", "SafetyNetApi", "null", "AttestationResponse", "null", "decodeIntegrityToken", "null", "setIntegrityTokenResponse", "null", "setStandardIntegrityResponse", "null", "getDialogResponseCode", "null", "showDialog", "null", "verifyWithRecaptcha", "null", "appRecognitionVerdict", "null", "deviceRecognitionVerdict", "null", "appLicensingVerdict", "null", "appAccessRiskVerdict", "null", "playProtectVerdict", "null", "certificateSha256Digest", "null", "requestPackageName", "null", "recentDeviceActivity", "null", "deviceActivityLevel", "null", "MEETS_DEVICE_INTEGRITY", "null", "MEETS_BASIC_INTEGRITY", "null", "MEETS_STRONG_INTEGRITY", "null", "MEETS_VIRTUAL_INTEGRITY", "null", "PLAY_RECOGNIZED", "null", "UNRECOGNIZED_VERSION", "null", "UNLICENSED", "null", "API_NOT_AVAILABLE", "null", "NETWORK_ERROR", "null", "PLAY_STORE_ACCOUNT_NOT_FOUND", "null", "APP_NOT_INSTALLED", "null", "PLAY_STORE_VERSION_OUTDATED", "null", "PLAY_SERVICES_VERSION_OUTDATED", "null", "CLOUD_PROJECT_NUMBER_IS_INVALID", "null", "NONCE_TOO_SHORT", "null", "NONCE_TOO_LONG", "null", "NONCE_IS_NOT_BASE64", "null", "CLIENT_TRANSIENT_ERROR", "null", "REQUEST_HASH_TOO_LONG", "null", "GET_LICENSED", "null", "GET_INTEGRITY", "null", "DIALOG_SUCCESSFUL", "null", "DIALOG_CANCELLED", "null", "DIALOG_FAILED", "null", "DIALOG_UNAVAILABLE", "null", "KeyAttestation", "null", "DeviceAttestation", "null", "appIntegrity", "null", "deviceIntegrity", "null", "accountDetails", "null", "environmentDetails", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("IntegrityManager a0 = null; IntegrityTokenRequest a1 = null; IntegrityTokenResponse a2 = null; StandardIntegrityManager a3 = null; requestIntegrityToken a4 = null; prepareIntegrityToken a5 = null; setCloudProjectNumber a6 = null; setNonce a7 = null; setRequestHash a8 = null; IntegrityDialogTypeCode a9 = null; IntegrityDialogResponseCode a10 = null; StandardIntegrityDialogRequest a11 = null; SafetyNet a12 = null; SafetyNetApi a13 = null; AttestationResponse a14 = null; decodeIntegrityToken a15 = null; setIntegrityTokenResponse a16 = null; setStandardIntegrityResponse a17 = null; getDialogResponseCode a18 = null; showDialog a19 = null; verifyWithRecaptcha a20 = null; appRecognitionVerdict a21 = null; deviceRecognitionVerdict a22 = null; appLicensingVerdict a23 = null; appAccessRiskVerdict a24 = null; playProtectVerdict a25 = null; certificateSha256Digest a26 = null; requestPackageName a27 = null; recentDeviceActivity a28 = null; deviceActivityLevel a29 = null; MEETS_DEVICE_INTEGRITY a30 = null; MEETS_BASIC_INTEGRITY a31 = null; MEETS_STRONG_INTEGRITY a32 = null; MEETS_VIRTUAL_INTEGRITY a33 = null; PLAY_RECOGNIZED a34 = null; UNRECOGNIZED_VERSION a35 = null; UNLICENSED a36 = null; API_NOT_AVAILABLE a37 = null; NETWORK_ERROR a38 = null; PLAY_STORE_ACCOUNT_NOT_FOUND a39 = null; APP_NOT_INSTALLED a40 = null; PLAY_STORE_VERSION_OUTDATED a41 = null; PLAY_SERVICES_VERSION_OUTDATED a42 = null; CLOUD_PROJECT_NUMBER_IS_INVALID a43 = null; NONCE_TOO_SHORT a44 = null; NONCE_TOO_LONG a45 = null; NONCE_IS_NOT_BASE64 a46 = null; CLIENT_TRANSIENT_ERROR a47 = null; REQUEST_HASH_TOO_LONG a48 = null; GET_LICENSED a49 = null; GET_INTEGRITY a50 = null; DIALOG_SUCCESSFUL a51 = null; DIALOG_CANCELLED a52 = null; DIALOG_FAILED a53 = null; DIALOG_UNAVAILABLE a54 = null; KeyAttestation a55 = null; DeviceAttestation a56 = null; appIntegrity a57 = null; deviceIntegrity a58 = null; accountDetails a59 = null; environmentDetails a60 = null; integrity a61 = null; verdict a62 = null; token a63 = null; nonce a64 = null; attestation a65 = null; play a66 = null; device a67 = null; app a68 = null; android a69 = null; androidx a70 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("IntegrityManager a0 = null; IntegrityTokenRequest a1 = null; IntegrityTokenResponse a2 = null; StandardIntegrityManager a3 = null; requestIntegrityToken a4 = null; prepareIntegrityToken a5 = null; setCloudProjectNumber a6 = null; setNonce a7 = null; setRequestHash a8 = null; IntegrityDialogTypeCode a9 = null; IntegrityDialogResponseCode a10 = null; StandardIntegrityDialogRequest a11 = null; SafetyNet a12 = null; SafetyNetApi a13 = null; AttestationResponse a14 = null; decodeIntegrityToken a15 = null; setIntegrityTokenResponse a16 = null; setStandardIntegrityResponse a17 = null; getDialogResponseCode a18 = null; showDialog a19 = null; verifyWithRecaptcha a20 = null; appRecognitionVerdict a21 = null; deviceRecognitionVerdict a22 = null; appLicensingVerdict a23 = null; appAccessRiskVerdict a24 = null; playProtectVerdict a25 = null; certificateSha256Digest a26 = null; requestPackageName a27 = null; recentDeviceActivity a28 = null; deviceActivityLevel a29 = null; MEETS_DEVICE_INTEGRITY a30 = null; MEETS_BASIC_INTEGRITY a31 = null; MEETS_STRONG_INTEGRITY a32 = null; MEETS_VIRTUAL_INTEGRITY a33 = null; PLAY_RECOGNIZED a34 = null; UNRECOGNIZED_VERSION a35 = null; UNLICENSED a36 = null; API_NOT_AVAILABLE a37 = null; NETWORK_ERROR a38 = null; PLAY_STORE_ACCOUNT_NOT_FOUND a39 = null; APP_NOT_INSTALLED a40 = null; PLAY_STORE_VERSION_OUTDATED a41 = null; PLAY_SERVICES_VERSION_OUTDATED a42 = null; CLOUD_PROJECT_NUMBER_IS_INVALID a43 = null; NONCE_TOO_SHORT a44 = null; NONCE_TOO_LONG a45 = null; NONCE_IS_NOT_BASE64 a46 = null; CLIENT_TRANSIENT_ERROR a47 = null; REQUEST_HASH_TOO_LONG a48 = null; GET_LICENSED a49 = null; GET_INTEGRITY a50 = null; DIALOG_SUCCESSFUL a51 = null; DIALOG_CANCELLED a52 = null; DIALOG_FAILED a53 = null; DIALOG_UNAVAILABLE a54 = null; KeyAttestation a55 = null; DeviceAttestation a56 = null; appIntegrity a57 = null; deviceIntegrity a58 = null; accountDetails a59 = null; environmentDetails a60 = null; integrity a61 = null; verdict a62 = null; token a63 = null; nonce a64 = null; attestation a65 = null; play a66 = null; device a67 = null; app a68 = null; android a69 = null; androidx a70 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "INTERNAL_ERROR", "null", "NO_ERROR", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("PlayIntegrityManager a0 = null; IntegrityVerdict a1 = null; DeviceIntegrityVerdict a2 = null; AppIntegrityVerdict a3 = null; warmUpIntegrityToken a4 = null; requestDetails a5 = null; LICENSED a6 = null; UNEVALUATED a7 = null; NO_ISSUES a8 = null; POSSIBLE_RISK a9 = null; MEDIUM_RISK a10 = null; HIGH_RISK a11 = null; INTERNAL_ERROR a12 = null; NO_ERROR a13 = null; setActivity a14 = null; integrity a15 = null; verdict a16 = null; token a17 = null; nonce a18 = null; attestation a19 = null; play a20 = null; device a21 = null; app a22 = null; android a23 = null; androidx a24 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("PlayIntegrityManager a0 = null; IntegrityVerdict a1 = null; DeviceIntegrityVerdict a2 = null; AppIntegrityVerdict a3 = null; warmUpIntegrityToken a4 = null; requestDetails a5 = null; LICENSED a6 = null; UNEVALUATED a7 = null; NO_ISSUES a8 = null; POSSIBLE_RISK a9 = null; MEDIUM_RISK a10 = null; HIGH_RISK a11 = null; INTERNAL_ERROR a12 = null; NO_ERROR a13 = null; setActivity a14 = null; integrity a15 = null; verdict a16 = null; token a17 = null; nonce a18 = null; attestation a19 = null; play a20 = null; device a21 = null; app a22 = null; android a23 = null; androidx a24 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "IntegrityManager", "null", "val", "IntegrityTokenRequest", "null", "val", "IntegrityTokenResponse", "null", "val", "StandardIntegrityManager", "null", "val", "requestIntegrityToken", "null", "val", "prepareIntegrityToken", "null", "val", "setCloudProjectNumber", "null", "val", "setNonce", "null", "val", "setRequestHash", "null", "val", "IntegrityDialogTypeCode", "null", "val", "IntegrityDialogResponseCode", "null", "val", "StandardIntegrityDialogRequest", "null", "val", "SafetyNet", "null", "val", "SafetyNetApi", "null", "val", "AttestationResponse", "null", "val", "decodeIntegrityToken", "null", "val", "setIntegrityTokenResponse", "null", "val", "setStandardIntegrityResponse", "null", "val", "getDialogResponseCode", "null", "val", "showDialog", "null", "val", "verifyWithRecaptcha", "null", "val", "appRecognitionVerdict", "null", "val", "deviceRecognitionVerdict", "null", "val", "appLicensingVerdict", "null", "val", "appAccessRiskVerdict", "null", "val", "playProtectVerdict", "null", "val", "certificateSha256Digest", "null", "val", "requestPackageName", "null", "val", "recentDeviceActivity", "null", "val", "deviceActivityLevel", "null", "val", "MEETS_DEVICE_INTEGRITY", "null", "val", "MEETS_BASIC_INTEGRITY", "null", "val", "MEETS_STRONG_INTEGRITY", "null", "val", "MEETS_VIRTUAL_INTEGRITY", "null", "val", "PLAY_RECOGNIZED", "null", "val", "UNRECOGNIZED_VERSION", "null", "val", "UNLICENSED", "null", "val", "API_NOT_AVAILABLE", "null", "val", "NETWORK_ERROR", "null", "val", "PLAY_STORE_ACCOUNT_NOT_FOUND", "null", "val", "APP_NOT_INSTALLED", "null", "val", "PLAY_STORE_VERSION_OUTDATED", "null", "val", "PLAY_SERVICES_VERSION_OUTDATED", "null", "val", "CLOUD_PROJECT_NUMBER_IS_INVALID", "null", "val", "NONCE_TOO_SHORT", "null", "val", "NONCE_TOO_LONG", "null", "val", "NONCE_IS_NOT_BASE64", "null", "val", "CLIENT_TRANSIENT_ERROR", "null", "val", "REQUEST_HASH_TOO_LONG", "null", "val", "GET_LICENSED", "null", "val", "GET_INTEGRITY", "null", "val", "DIALOG_SUCCESSFUL", "null", "val", "DIALOG_CANCELLED", "null", "val", "DIALOG_FAILED", "null", "val", "DIALOG_UNAVAILABLE", "null", "val", "KeyAttestation", "null", "val", "DeviceAttestation", "null", "val", "appIntegrity", "null", "val", "deviceIntegrity", "null", "val", "accountDetails", "null", "val", "environmentDetails", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: IntegrityManager = null; val a1: IntegrityTokenRequest = null; val a2: IntegrityTokenResponse = null; val a3: StandardIntegrityManager = null; val a4: requestIntegrityToken = null; val a5: prepareIntegrityToken = null; val a6: setCloudProjectNumber = null; val a7: setNonce = null; val a8: setRequestHash = null; val a9: IntegrityDialogTypeCode = null; val a10: IntegrityDialogResponseCode = null; val a11: StandardIntegrityDialogRequest = null; val a12: SafetyNet = null; val a13: SafetyNetApi = null; val a14: AttestationResponse = null; val a15: decodeIntegrityToken = null; val a16: setIntegrityTokenResponse = null; val a17: setStandardIntegrityResponse = null; val a18: getDialogResponseCode = null; val a19: showDialog = null; val a20: verifyWithRecaptcha = null; val a21: appRecognitionVerdict = null; val a22: deviceRecognitionVerdict = null; val a23: appLicensingVerdict = null; val a24: appAccessRiskVerdict = null; val a25: playProtectVerdict = null; val a26: certificateSha256Digest = null; val a27: requestPackageName = null; val a28: recentDeviceActivity = null; val a29: deviceActivityLevel = null; val a30: MEETS_DEVICE_INTEGRITY = null; val a31: MEETS_BASIC_INTEGRITY = null; val a32: MEETS_STRONG_INTEGRITY = null; val a33: MEETS_VIRTUAL_INTEGRITY = null; val a34: PLAY_RECOGNIZED = null; val a35: UNRECOGNIZED_VERSION = null; val a36: UNLICENSED = null; val a37: API_NOT_AVAILABLE = null; val a38: NETWORK_ERROR = null; val a39: PLAY_STORE_ACCOUNT_NOT_FOUND = null; val a40: APP_NOT_INSTALLED = null; val a41: PLAY_STORE_VERSION_OUTDATED = null; val a42: PLAY_SERVICES_VERSION_OUTDATED = null; val a43: CLOUD_PROJECT_NUMBER_IS_INVALID = null; val a44: NONCE_TOO_SHORT = null; val a45: NONCE_TOO_LONG = null; val a46: NONCE_IS_NOT_BASE64 = null; val a47: CLIENT_TRANSIENT_ERROR = null; val a48: REQUEST_HASH_TOO_LONG = null; val a49: GET_LICENSED = null; val a50: GET_INTEGRITY = null; val a51: DIALOG_SUCCESSFUL = null; val a52: DIALOG_CANCELLED = null; val a53: DIALOG_FAILED = null; val a54: DIALOG_UNAVAILABLE = null; val a55: KeyAttestation = null; val a56: DeviceAttestation = null; val a57: appIntegrity = null; val a58: deviceIntegrity = null; val a59: accountDetails = null; val a60: environmentDetails = null; val a61: integrity = null; val a62: verdict = null; val a63: token = null; val a64: nonce = null; val a65: attestation = null; val a66: play = null; val a67: device = null; val a68: app = null; val a69: android = null; val a70: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: IntegrityManager = null; val a1: IntegrityTokenRequest = null; val a2: IntegrityTokenResponse = null; val a3: StandardIntegrityManager = null; val a4: requestIntegrityToken = null; val a5: prepareIntegrityToken = null; val a6: setCloudProjectNumber = null; val a7: setNonce = null; val a8: setRequestHash = null; val a9: IntegrityDialogTypeCode = null; val a10: IntegrityDialogResponseCode = null; val a11: StandardIntegrityDialogRequest = null; val a12: SafetyNet = null; val a13: SafetyNetApi = null; val a14: AttestationResponse = null; val a15: decodeIntegrityToken = null; val a16: setIntegrityTokenResponse = null; val a17: setStandardIntegrityResponse = null; val a18: getDialogResponseCode = null; val a19: showDialog = null; val a20: verifyWithRecaptcha = null; val a21: appRecognitionVerdict = null; val a22: deviceRecognitionVerdict = null; val a23: appLicensingVerdict = null; val a24: appAccessRiskVerdict = null; val a25: playProtectVerdict = null; val a26: certificateSha256Digest = null; val a27: requestPackageName = null; val a28: recentDeviceActivity = null; val a29: deviceActivityLevel = null; val a30: MEETS_DEVICE_INTEGRITY = null; val a31: MEETS_BASIC_INTEGRITY = null; val a32: MEETS_STRONG_INTEGRITY = null; val a33: MEETS_VIRTUAL_INTEGRITY = null; val a34: PLAY_RECOGNIZED = null; val a35: UNRECOGNIZED_VERSION = null; val a36: UNLICENSED = null; val a37: API_NOT_AVAILABLE = null; val a38: NETWORK_ERROR = null; val a39: PLAY_STORE_ACCOUNT_NOT_FOUND = null; val a40: APP_NOT_INSTALLED = null; val a41: PLAY_STORE_VERSION_OUTDATED = null; val a42: PLAY_SERVICES_VERSION_OUTDATED = null; val a43: CLOUD_PROJECT_NUMBER_IS_INVALID = null; val a44: NONCE_TOO_SHORT = null; val a45: NONCE_TOO_LONG = null; val a46: NONCE_IS_NOT_BASE64 = null; val a47: CLIENT_TRANSIENT_ERROR = null; val a48: REQUEST_HASH_TOO_LONG = null; val a49: GET_LICENSED = null; val a50: GET_INTEGRITY = null; val a51: DIALOG_SUCCESSFUL = null; val a52: DIALOG_CANCELLED = null; val a53: DIALOG_FAILED = null; val a54: DIALOG_UNAVAILABLE = null; val a55: KeyAttestation = null; val a56: DeviceAttestation = null; val a57: appIntegrity = null; val a58: deviceIntegrity = null; val a59: accountDetails = null; val a60: environmentDetails = null; val a61: integrity = null; val a62: verdict = null; val a63: token = null; val a64: nonce = null; val a65: attestation = null; val a66: play = null; val a67: device = null; val a68: app = null; val a69: android = null; val a70: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "INTERNAL_ERROR", "null", "val", "NO_ERROR", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: PlayIntegrityManager = null; val a1: IntegrityVerdict = null; val a2: DeviceIntegrityVerdict = null; val a3: AppIntegrityVerdict = null; val a4: warmUpIntegrityToken = null; val a5: requestDetails = null; val a6: LICENSED = null; val a7: UNEVALUATED = null; val a8: NO_ISSUES = null; val a9: POSSIBLE_RISK = null; val a10: MEDIUM_RISK = null; val a11: HIGH_RISK = null; val a12: INTERNAL_ERROR = null; val a13: NO_ERROR = null; val a14: setActivity = null; val a15: integrity = null; val a16: verdict = null; val a17: token = null; val a18: nonce = null; val a19: attestation = null; val a20: play = null; val a21: device = null; val a22: app = null; val a23: android = null; val a24: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: PlayIntegrityManager = null; val a1: IntegrityVerdict = null; val a2: DeviceIntegrityVerdict = null; val a3: AppIntegrityVerdict = null; val a4: warmUpIntegrityToken = null; val a5: requestDetails = null; val a6: LICENSED = null; val a7: UNEVALUATED = null; val a8: NO_ISSUES = null; val a9: POSSIBLE_RISK = null; val a10: MEDIUM_RISK = null; val a11: HIGH_RISK = null; val a12: INTERNAL_ERROR = null; val a13: NO_ERROR = null; val a14: setActivity = null; val a15: integrity = null; val a16: verdict = null; val a17: token = null; val a18: nonce = null; val a19: attestation = null; val a20: play = null; val a21: device = null; val a22: app = null; val a23: android = null; val a24: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun integrity409JsSwiftGroovyObjc() {
        // v0.1.409 integrity audit: JS window dyes as before and IntegrityManager stays plain, Swift IntegrityManager stays plain, Groovy decodeIntegrityToken dyes, ObjC IntegrityManager stays plain.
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
            keywords("const a0 = IntegrityManager; const a1 = MEETS_DEVICE_INTEGRITY; const a2 = integrity; const a3 = verdict; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = IntegrityManager; const a1 = MEETS_DEVICE_INTEGRITY; const a2 = integrity; const a3 = verdict; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = IntegrityManager; const a1 = MEETS_DEVICE_INTEGRITY; const a2 = integrity; const a3 = verdict; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = IntegrityManager; const a1 = MEETS_DEVICE_INTEGRITY; const a2 = integrity; const a3 = verdict; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: IntegrityManager = x; let a1: MEETS_DEVICE_INTEGRITY = x; let a2: integrity = x; let a3: verdict = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: IntegrityManager = x; let a1: MEETS_DEVICE_INTEGRITY = x; let a2: integrity = x; let a3: verdict = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: IntegrityManager = x; let a1: MEETS_DEVICE_INTEGRITY = x; let a2: integrity = x; let a3: verdict = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: IntegrityManager = x; let a1: MEETS_DEVICE_INTEGRITY = x; let a2: integrity = x; let a3: verdict = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: IntegrityManager = x; var a1: MEETS_DEVICE_INTEGRITY = x; var a2: PHPickerViewController = x; var a3: integrity = x; var a4: verdict = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: IntegrityManager = x; var a1: MEETS_DEVICE_INTEGRITY = x; var a2: PHPickerViewController = x; var a3: integrity = x; var a4: verdict = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: IntegrityManager = x; var a1: MEETS_DEVICE_INTEGRITY = x; var a2: PHPickerViewController = x; var a3: integrity = x; var a4: verdict = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: IntegrityManager = x; var a1: MEETS_DEVICE_INTEGRITY = x; var a2: PHPickerViewController = x; var a3: integrity = x; var a4: verdict = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("IntegrityManager", "null", "IntegrityTokenRequest", "null", "IntegrityTokenResponse", "null", "StandardIntegrityManager", "null", "requestIntegrityToken", "null", "prepareIntegrityToken", "null", "setCloudProjectNumber", "null", "setNonce", "null", "setRequestHash", "null", "IntegrityDialogTypeCode", "null", "IntegrityDialogResponseCode", "null", "StandardIntegrityDialogRequest", "null", "SafetyNet", "null", "SafetyNetApi", "null", "AttestationResponse", "null", "decodeIntegrityToken", "null", "setIntegrityTokenResponse", "null", "setStandardIntegrityResponse", "null", "getDialogResponseCode", "null", "showDialog", "null", "verifyWithRecaptcha", "null", "appRecognitionVerdict", "null", "deviceRecognitionVerdict", "null", "appLicensingVerdict", "null", "appAccessRiskVerdict", "null", "playProtectVerdict", "null", "certificateSha256Digest", "null", "requestPackageName", "null", "recentDeviceActivity", "null", "deviceActivityLevel", "null", "MEETS_DEVICE_INTEGRITY", "null", "MEETS_BASIC_INTEGRITY", "null", "MEETS_STRONG_INTEGRITY", "null", "MEETS_VIRTUAL_INTEGRITY", "null", "PLAY_RECOGNIZED", "null", "UNRECOGNIZED_VERSION", "null", "UNLICENSED", "null", "API_NOT_AVAILABLE", "null", "NETWORK_ERROR", "null", "PLAY_STORE_ACCOUNT_NOT_FOUND", "null", "APP_NOT_INSTALLED", "null", "PLAY_STORE_VERSION_OUTDATED", "null", "PLAY_SERVICES_VERSION_OUTDATED", "null", "CLOUD_PROJECT_NUMBER_IS_INVALID", "null", "NONCE_TOO_SHORT", "null", "NONCE_TOO_LONG", "null", "NONCE_IS_NOT_BASE64", "null", "CLIENT_TRANSIENT_ERROR", "null", "REQUEST_HASH_TOO_LONG", "null", "GET_LICENSED", "null", "GET_INTEGRITY", "null", "DIALOG_SUCCESSFUL", "null", "DIALOG_CANCELLED", "null", "DIALOG_FAILED", "null", "DIALOG_UNAVAILABLE", "null", "KeyAttestation", "null", "DeviceAttestation", "null", "appIntegrity", "null", "deviceIntegrity", "null", "accountDetails", "null", "environmentDetails", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("IntegrityManager a0 = null; IntegrityTokenRequest a1 = null; IntegrityTokenResponse a2 = null; StandardIntegrityManager a3 = null; requestIntegrityToken a4 = null; prepareIntegrityToken a5 = null; setCloudProjectNumber a6 = null; setNonce a7 = null; setRequestHash a8 = null; IntegrityDialogTypeCode a9 = null; IntegrityDialogResponseCode a10 = null; StandardIntegrityDialogRequest a11 = null; SafetyNet a12 = null; SafetyNetApi a13 = null; AttestationResponse a14 = null; decodeIntegrityToken a15 = null; setIntegrityTokenResponse a16 = null; setStandardIntegrityResponse a17 = null; getDialogResponseCode a18 = null; showDialog a19 = null; verifyWithRecaptcha a20 = null; appRecognitionVerdict a21 = null; deviceRecognitionVerdict a22 = null; appLicensingVerdict a23 = null; appAccessRiskVerdict a24 = null; playProtectVerdict a25 = null; certificateSha256Digest a26 = null; requestPackageName a27 = null; recentDeviceActivity a28 = null; deviceActivityLevel a29 = null; MEETS_DEVICE_INTEGRITY a30 = null; MEETS_BASIC_INTEGRITY a31 = null; MEETS_STRONG_INTEGRITY a32 = null; MEETS_VIRTUAL_INTEGRITY a33 = null; PLAY_RECOGNIZED a34 = null; UNRECOGNIZED_VERSION a35 = null; UNLICENSED a36 = null; API_NOT_AVAILABLE a37 = null; NETWORK_ERROR a38 = null; PLAY_STORE_ACCOUNT_NOT_FOUND a39 = null; APP_NOT_INSTALLED a40 = null; PLAY_STORE_VERSION_OUTDATED a41 = null; PLAY_SERVICES_VERSION_OUTDATED a42 = null; CLOUD_PROJECT_NUMBER_IS_INVALID a43 = null; NONCE_TOO_SHORT a44 = null; NONCE_TOO_LONG a45 = null; NONCE_IS_NOT_BASE64 a46 = null; CLIENT_TRANSIENT_ERROR a47 = null; REQUEST_HASH_TOO_LONG a48 = null; GET_LICENSED a49 = null; GET_INTEGRITY a50 = null; DIALOG_SUCCESSFUL a51 = null; DIALOG_CANCELLED a52 = null; DIALOG_FAILED a53 = null; DIALOG_UNAVAILABLE a54 = null; KeyAttestation a55 = null; DeviceAttestation a56 = null; appIntegrity a57 = null; deviceIntegrity a58 = null; accountDetails a59 = null; environmentDetails a60 = null; integrity a61 = null; verdict a62 = null; token a63 = null; nonce a64 = null; attestation a65 = null; play a66 = null; device a67 = null; app a68 = null; android a69 = null; androidx a70 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("IntegrityManager a0 = null; IntegrityTokenRequest a1 = null; IntegrityTokenResponse a2 = null; StandardIntegrityManager a3 = null; requestIntegrityToken a4 = null; prepareIntegrityToken a5 = null; setCloudProjectNumber a6 = null; setNonce a7 = null; setRequestHash a8 = null; IntegrityDialogTypeCode a9 = null; IntegrityDialogResponseCode a10 = null; StandardIntegrityDialogRequest a11 = null; SafetyNet a12 = null; SafetyNetApi a13 = null; AttestationResponse a14 = null; decodeIntegrityToken a15 = null; setIntegrityTokenResponse a16 = null; setStandardIntegrityResponse a17 = null; getDialogResponseCode a18 = null; showDialog a19 = null; verifyWithRecaptcha a20 = null; appRecognitionVerdict a21 = null; deviceRecognitionVerdict a22 = null; appLicensingVerdict a23 = null; appAccessRiskVerdict a24 = null; playProtectVerdict a25 = null; certificateSha256Digest a26 = null; requestPackageName a27 = null; recentDeviceActivity a28 = null; deviceActivityLevel a29 = null; MEETS_DEVICE_INTEGRITY a30 = null; MEETS_BASIC_INTEGRITY a31 = null; MEETS_STRONG_INTEGRITY a32 = null; MEETS_VIRTUAL_INTEGRITY a33 = null; PLAY_RECOGNIZED a34 = null; UNRECOGNIZED_VERSION a35 = null; UNLICENSED a36 = null; API_NOT_AVAILABLE a37 = null; NETWORK_ERROR a38 = null; PLAY_STORE_ACCOUNT_NOT_FOUND a39 = null; APP_NOT_INSTALLED a40 = null; PLAY_STORE_VERSION_OUTDATED a41 = null; PLAY_SERVICES_VERSION_OUTDATED a42 = null; CLOUD_PROJECT_NUMBER_IS_INVALID a43 = null; NONCE_TOO_SHORT a44 = null; NONCE_TOO_LONG a45 = null; NONCE_IS_NOT_BASE64 a46 = null; CLIENT_TRANSIENT_ERROR a47 = null; REQUEST_HASH_TOO_LONG a48 = null; GET_LICENSED a49 = null; GET_INTEGRITY a50 = null; DIALOG_SUCCESSFUL a51 = null; DIALOG_CANCELLED a52 = null; DIALOG_FAILED a53 = null; DIALOG_UNAVAILABLE a54 = null; KeyAttestation a55 = null; DeviceAttestation a56 = null; appIntegrity a57 = null; deviceIntegrity a58 = null; accountDetails a59 = null; environmentDetails a60 = null; integrity a61 = null; verdict a62 = null; token a63 = null; nonce a64 = null; attestation a65 = null; play a66 = null; device a67 = null; app a68 = null; android a69 = null; androidx a70 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "INTERNAL_ERROR", "null", "NO_ERROR", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("PlayIntegrityManager a0 = null; IntegrityVerdict a1 = null; DeviceIntegrityVerdict a2 = null; AppIntegrityVerdict a3 = null; warmUpIntegrityToken a4 = null; requestDetails a5 = null; LICENSED a6 = null; UNEVALUATED a7 = null; NO_ISSUES a8 = null; POSSIBLE_RISK a9 = null; MEDIUM_RISK a10 = null; HIGH_RISK a11 = null; INTERNAL_ERROR a12 = null; NO_ERROR a13 = null; setActivity a14 = null; integrity a15 = null; verdict a16 = null; token a17 = null; nonce a18 = null; attestation a19 = null; play a20 = null; device a21 = null; app a22 = null; android a23 = null; androidx a24 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("PlayIntegrityManager a0 = null; IntegrityVerdict a1 = null; DeviceIntegrityVerdict a2 = null; AppIntegrityVerdict a3 = null; warmUpIntegrityToken a4 = null; requestDetails a5 = null; LICENSED a6 = null; UNEVALUATED a7 = null; NO_ISSUES a8 = null; POSSIBLE_RISK a9 = null; MEDIUM_RISK a10 = null; HIGH_RISK a11 = null; INTERNAL_ERROR a12 = null; NO_ERROR a13 = null; setActivity a14 = null; integrity a15 = null; verdict a16 = null; token a17 = null; nonce a18 = null; attestation a19 = null; play a20 = null; device a21 = null; app a22 = null; android a23 = null; androidx a24 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("IntegrityManager *a0 = nil; MEETS_DEVICE_INTEGRITY *a1 = nil; PHPickerViewController *a2 = nil; integrity *a3 = nil; verdict *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("IntegrityManager *a0 = nil; MEETS_DEVICE_INTEGRITY *a1 = nil; PHPickerViewController *a2 = nil; integrity *a3 = nil; verdict *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("IntegrityManager *a0 = nil; MEETS_DEVICE_INTEGRITY *a1 = nil; PHPickerViewController *a2 = nil; integrity *a3 = nil; verdict *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("IntegrityManager *a0 = nil; MEETS_DEVICE_INTEGRITY *a1 = nil; PHPickerViewController *a2 = nil; integrity *a3 = nil; verdict *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun integrity409DartCsHtmlPythonConfirm() {
        // v0.1.409 integrity audit: Dart ImagePicker dyes as before and IntegrityManager stays plain, C# FileOpenPicker dyes as before; HTML data-integrity and integrity dye as before, Python IntegrityManager stays plain and Tk dyes as before.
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
            keywords("var a0: IntegrityManager = x; var a1: MEETS_DEVICE_INTEGRITY = x; var a2: requestIntegrityToken = x; var a3: ImagePicker = x; var a4: integrity = x; var a5: verdict = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: IntegrityManager = x; var a1: MEETS_DEVICE_INTEGRITY = x; var a2: requestIntegrityToken = x; var a3: ImagePicker = x; var a4: integrity = x; var a5: verdict = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: IntegrityManager = x; var a1: MEETS_DEVICE_INTEGRITY = x; var a2: requestIntegrityToken = x; var a3: ImagePicker = x; var a4: integrity = x; var a5: verdict = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: IntegrityManager = x; var a1: MEETS_DEVICE_INTEGRITY = x; var a2: requestIntegrityToken = x; var a3: ImagePicker = x; var a4: integrity = x; var a5: verdict = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("IntegrityManager a0 = null; MEETS_DEVICE_INTEGRITY a1 = null; StandardIntegrityManager a2 = null; FileOpenPicker a3 = null; integrity a4 = null; verdict a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("IntegrityManager a0 = null; MEETS_DEVICE_INTEGRITY a1 = null; StandardIntegrityManager a2 = null; FileOpenPicker a3 = null; integrity a4 = null; verdict a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("IntegrityManager a0 = null; MEETS_DEVICE_INTEGRITY a1 = null; StandardIntegrityManager a2 = null; FileOpenPicker a3 = null; integrity a4 = null; verdict a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("IntegrityManager a0 = null; MEETS_DEVICE_INTEGRITY a1 = null; StandardIntegrityManager a2 = null; FileOpenPicker a3 = null; integrity a4 = null; verdict a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-integrity", "hce", "</div", "<script", "</script"),
            keywords("<div data-integrity=\"secret\" hce=\"x\"></div><script>const a = integrity;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-integrity=\"secret\" hce=\"x\"></div><script>const a = integrity;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-integrity", "hce", "</div", "<script", "</script"),
            keywords("<div data-integrity=\"secret\" hce=\"x\"></div><script>const a = integrity;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-integrity=\"secret\" hce=\"x\"></div><script>const a = integrity;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = IntegrityManager\nb = MEETS_DEVICE_INTEGRITY\nc = integrity\nd = verdict\ne = requestIntegrityToken\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = IntegrityManager\nb = MEETS_DEVICE_INTEGRITY\nc = integrity\nd = verdict\ne = requestIntegrityToken\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = IntegrityManager\nb = MEETS_DEVICE_INTEGRITY\nc = integrity\nd = verdict\ne = requestIntegrityToken\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = IntegrityManager\nb = MEETS_DEVICE_INTEGRITY\nc = integrity\nd = verdict\ne = requestIntegrityToken\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: IntegrityScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: IntegrityScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 409\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 409\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 409\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 409\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = IntegrityScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = IntegrityScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 409; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 409; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 409\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 409\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 409\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 409\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 409; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 409; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 409; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 409; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: IntegrityScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: IntegrityScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 409\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 409\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 409\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 409\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = IntegrityScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = IntegrityScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 409; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 409; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 409\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 409\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 409\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 409\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 409; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 409; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 409; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 409; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("IntegrityScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("IntegrityScreen true", SyntaxLanguage.PLAIN)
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
            keywords("IntegrityScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("IntegrityScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
