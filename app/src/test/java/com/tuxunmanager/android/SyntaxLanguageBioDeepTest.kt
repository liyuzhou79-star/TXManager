package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageBioDeepTest: biodeep audit tests
 * in v0.1.435 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageBioDeepTest {

    @Test
    fun biodeep435KotlinJavaScala() {
        // v0.1.435 biodeep audit: Kotlin BIOMETRIC_STRONG and setAllowedAuthenticators, Java BIOMETRIC_STRONG, Scala BIOMETRIC_STRONG, BiometricPrompt dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "BiometricPrompt", "val", "BiometricManager", "val", "canAuthenticate", "val", "Authenticators", "val", "PromptInfo", "val", "CryptoObject", "val", "AuthenticationCallback", "val", "AuthenticationResult", "val", "FingerprintManager", "val", "FaceManager", "val", "BiometricStateListener", "val", "FEATURE_FINGERPRINT", "val", "FEATURE_FACE", "val", "setTitle", "val", "setSubtitle", "val", "getSubtitle", "val", "getDescription", "val", "BIOMETRIC_STRONG", "val", "BIOMETRIC_WEAK", "val", "DEVICE_CREDENTIAL", "val", "BIOMETRIC_SUCCESS", "val", "BIOMETRIC_ERROR_NO_HARDWARE", "val", "BIOMETRIC_ERROR_HW_UNAVAILABLE", "val", "BIOMETRIC_ERROR_NONE_ENROLLED", "val", "BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED", "val", "BIOMETRIC_ERROR_UNSUPPORTED", "val", "BIOMETRIC_STATUS_UNKNOWN", "val", "setAllowedAuthenticators", "val", "setConfirmationRequired", "val", "setDeviceCredentialAllowed", "val", "setNegativeButtonText", "val", "setDescription", "val", "onAuthenticationSucceeded", "val", "onAuthenticationFailed", "val", "onAuthenticationError", "val", "cancelAuthentication", "val", "authenticate", "val", "ERROR_CANCELED", "val", "ERROR_HW_NOT_PRESENT", "val", "ERROR_HW_UNAVAILABLE", "val", "ERROR_LOCKOUT", "val", "ERROR_LOCKOUT_PERMANENT", "val", "ERROR_NEGATIVE_BUTTON", "val", "ERROR_NO_BIOMETRICS", "val", "ERROR_NO_DEVICE_CREDENTIAL", "val", "ERROR_NO_SPACE", "val", "ERROR_TIMEOUT", "val", "ERROR_UNABLE_TO_PROCESS", "val", "ERROR_USER_CANCELED", "val", "ERROR_VENDOR", "val", "getCryptoObject", "val", "getCipher", "val", "getMac", "val", "getSignature", "val", "getIdentityCredential", "val", "getAuthenticationType", "val", "AUTHENTICATION_RESULT_TYPE_BIOMETRIC", "val", "AUTHENTICATION_RESULT_TYPE_DEVICE_CREDENTIAL", "val", "AUTHENTICATION_RESULT_TYPE_UNKNOWN", "val", "getAllowedAuthenticators", "val", "getNegativeButtonText", "val", "isConfirmationRequired", "val", "isDeviceCredentialAllowed", "val", "getTitle", "val", "hasEnrolledFingerprints", "val", "hasEnrolledTemplates", "val", "isHardwareDetected", "val", "getEnrolledFingerprints", "val", "getEnrolledTemplates", "val", "generateChallenge", "val", "revokeChallenge", "val", "getAuthenticatorId", "val", "getFingerId", "val", "ACTION_BIOMETRIC_ENROLL", "val", "EXTRA_BIOMETRIC_AUTHENTICATORS_ALLOWED", "val", "FEATURE_IRIS", "val", "USE_BIOMETRIC", "val", "USE_FINGERPRINT", "val", "getStrings", "val", "getButtonLabel", "val", "getPromptMessage", "val", "getSettingName", "val", "FingerprintManagerCompat", "val", "onAuthenticationHelp", "val", "onAuthenticationAcquired", "val", "dismissKeyguard", "val", "setLogoText", "val", "setLogoRes", "val", "setUseDefaultSubtitle", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: BiometricPrompt = x; val a1: BiometricManager = x; val a2: canAuthenticate = x; val a3: Authenticators = x; val a4: PromptInfo = x; val a5: CryptoObject = x; val a6: AuthenticationCallback = x; val a7: AuthenticationResult = x; val a8: FingerprintManager = x; val a9: FaceManager = x; val a10: BiometricStateListener = x; val a11: FEATURE_FINGERPRINT = x; val a12: FEATURE_FACE = x; val a13: setTitle = x; val a14: setSubtitle = x; val a15: getSubtitle = x; val a16: getDescription = x; val a17: BIOMETRIC_STRONG = x; val a18: BIOMETRIC_WEAK = x; val a19: DEVICE_CREDENTIAL = x; val a20: BIOMETRIC_SUCCESS = x; val a21: BIOMETRIC_ERROR_NO_HARDWARE = x; val a22: BIOMETRIC_ERROR_HW_UNAVAILABLE = x; val a23: BIOMETRIC_ERROR_NONE_ENROLLED = x; val a24: BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED = x; val a25: BIOMETRIC_ERROR_UNSUPPORTED = x; val a26: BIOMETRIC_STATUS_UNKNOWN = x; val a27: setAllowedAuthenticators = x; val a28: setConfirmationRequired = x; val a29: setDeviceCredentialAllowed = x; val a30: setNegativeButtonText = x; val a31: setDescription = x; val a32: onAuthenticationSucceeded = x; val a33: onAuthenticationFailed = x; val a34: onAuthenticationError = x; val a35: cancelAuthentication = x; val a36: authenticate = x; val a37: ERROR_CANCELED = x; val a38: ERROR_HW_NOT_PRESENT = x; val a39: ERROR_HW_UNAVAILABLE = x; val a40: ERROR_LOCKOUT = x; val a41: ERROR_LOCKOUT_PERMANENT = x; val a42: ERROR_NEGATIVE_BUTTON = x; val a43: ERROR_NO_BIOMETRICS = x; val a44: ERROR_NO_DEVICE_CREDENTIAL = x; val a45: ERROR_NO_SPACE = x; val a46: ERROR_TIMEOUT = x; val a47: ERROR_UNABLE_TO_PROCESS = x; val a48: ERROR_USER_CANCELED = x; val a49: ERROR_VENDOR = x; val a50: getCryptoObject = x; val a51: getCipher = x; val a52: getMac = x; val a53: getSignature = x; val a54: getIdentityCredential = x; val a55: getAuthenticationType = x; val a56: AUTHENTICATION_RESULT_TYPE_BIOMETRIC = x; val a57: AUTHENTICATION_RESULT_TYPE_DEVICE_CREDENTIAL = x; val a58: AUTHENTICATION_RESULT_TYPE_UNKNOWN = x; val a59: getAllowedAuthenticators = x; val a60: getNegativeButtonText = x; val a61: isConfirmationRequired = x; val a62: isDeviceCredentialAllowed = x; val a63: getTitle = x; val a64: hasEnrolledFingerprints = x; val a65: hasEnrolledTemplates = x; val a66: isHardwareDetected = x; val a67: getEnrolledFingerprints = x; val a68: getEnrolledTemplates = x; val a69: generateChallenge = x; val a70: revokeChallenge = x; val a71: getAuthenticatorId = x; val a72: getFingerId = x; val a73: ACTION_BIOMETRIC_ENROLL = x; val a74: EXTRA_BIOMETRIC_AUTHENTICATORS_ALLOWED = x; val a75: FEATURE_IRIS = x; val a76: USE_BIOMETRIC = x; val a77: USE_FINGERPRINT = x; val a78: getStrings = x; val a79: getButtonLabel = x; val a80: getPromptMessage = x; val a81: getSettingName = x; val a82: FingerprintManagerCompat = x; val a83: onAuthenticationHelp = x; val a84: onAuthenticationAcquired = x; val a85: dismissKeyguard = x; val a86: setLogoText = x; val a87: setLogoRes = x; val a88: setUseDefaultSubtitle = x; val a89: biometric = x; val a90: fingerprint = x; val a91: android = x; val a92: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BiometricPrompt = x; val a1: BiometricManager = x; val a2: canAuthenticate = x; val a3: Authenticators = x; val a4: PromptInfo = x; val a5: CryptoObject = x; val a6: AuthenticationCallback = x; val a7: AuthenticationResult = x; val a8: FingerprintManager = x; val a9: FaceManager = x; val a10: BiometricStateListener = x; val a11: FEATURE_FINGERPRINT = x; val a12: FEATURE_FACE = x; val a13: setTitle = x; val a14: setSubtitle = x; val a15: getSubtitle = x; val a16: getDescription = x; val a17: BIOMETRIC_STRONG = x; val a18: BIOMETRIC_WEAK = x; val a19: DEVICE_CREDENTIAL = x; val a20: BIOMETRIC_SUCCESS = x; val a21: BIOMETRIC_ERROR_NO_HARDWARE = x; val a22: BIOMETRIC_ERROR_HW_UNAVAILABLE = x; val a23: BIOMETRIC_ERROR_NONE_ENROLLED = x; val a24: BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED = x; val a25: BIOMETRIC_ERROR_UNSUPPORTED = x; val a26: BIOMETRIC_STATUS_UNKNOWN = x; val a27: setAllowedAuthenticators = x; val a28: setConfirmationRequired = x; val a29: setDeviceCredentialAllowed = x; val a30: setNegativeButtonText = x; val a31: setDescription = x; val a32: onAuthenticationSucceeded = x; val a33: onAuthenticationFailed = x; val a34: onAuthenticationError = x; val a35: cancelAuthentication = x; val a36: authenticate = x; val a37: ERROR_CANCELED = x; val a38: ERROR_HW_NOT_PRESENT = x; val a39: ERROR_HW_UNAVAILABLE = x; val a40: ERROR_LOCKOUT = x; val a41: ERROR_LOCKOUT_PERMANENT = x; val a42: ERROR_NEGATIVE_BUTTON = x; val a43: ERROR_NO_BIOMETRICS = x; val a44: ERROR_NO_DEVICE_CREDENTIAL = x; val a45: ERROR_NO_SPACE = x; val a46: ERROR_TIMEOUT = x; val a47: ERROR_UNABLE_TO_PROCESS = x; val a48: ERROR_USER_CANCELED = x; val a49: ERROR_VENDOR = x; val a50: getCryptoObject = x; val a51: getCipher = x; val a52: getMac = x; val a53: getSignature = x; val a54: getIdentityCredential = x; val a55: getAuthenticationType = x; val a56: AUTHENTICATION_RESULT_TYPE_BIOMETRIC = x; val a57: AUTHENTICATION_RESULT_TYPE_DEVICE_CREDENTIAL = x; val a58: AUTHENTICATION_RESULT_TYPE_UNKNOWN = x; val a59: getAllowedAuthenticators = x; val a60: getNegativeButtonText = x; val a61: isConfirmationRequired = x; val a62: isDeviceCredentialAllowed = x; val a63: getTitle = x; val a64: hasEnrolledFingerprints = x; val a65: hasEnrolledTemplates = x; val a66: isHardwareDetected = x; val a67: getEnrolledFingerprints = x; val a68: getEnrolledTemplates = x; val a69: generateChallenge = x; val a70: revokeChallenge = x; val a71: getAuthenticatorId = x; val a72: getFingerId = x; val a73: ACTION_BIOMETRIC_ENROLL = x; val a74: EXTRA_BIOMETRIC_AUTHENTICATORS_ALLOWED = x; val a75: FEATURE_IRIS = x; val a76: USE_BIOMETRIC = x; val a77: USE_FINGERPRINT = x; val a78: getStrings = x; val a79: getButtonLabel = x; val a80: getPromptMessage = x; val a81: getSettingName = x; val a82: FingerprintManagerCompat = x; val a83: onAuthenticationHelp = x; val a84: onAuthenticationAcquired = x; val a85: dismissKeyguard = x; val a86: setLogoText = x; val a87: setLogoRes = x; val a88: setUseDefaultSubtitle = x; val a89: biometric = x; val a90: fingerprint = x; val a91: android = x; val a92: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "PENDING", "val", "val", "val", "val", "true"),
            keywords("val a0: biometric = x; val a1: fingerprint = x; val a2: face = x; val a3: iris = x; val a4: authenticator = x; val a5: credential = x; val a6: OK = x; val a7: ERROR = x; val a8: PENDING = x; val a9: ACTIVE = x; val a10: android = x; val a11: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: biometric = x; val a1: fingerprint = x; val a2: face = x; val a3: iris = x; val a4: authenticator = x; val a5: credential = x; val a6: OK = x; val a7: ERROR = x; val a8: PENDING = x; val a9: ACTIVE = x; val a10: android = x; val a11: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("BiometricPrompt", "null", "BiometricManager", "null", "canAuthenticate", "null", "Authenticators", "null", "PromptInfo", "null", "CryptoObject", "null", "AuthenticationCallback", "null", "AuthenticationResult", "null", "FingerprintManager", "null", "FaceManager", "null", "BiometricStateListener", "null", "FEATURE_FINGERPRINT", "null", "FEATURE_FACE", "null", "setTitle", "null", "setSubtitle", "null", "getSubtitle", "null", "getDescription", "null", "BIOMETRIC_STRONG", "null", "BIOMETRIC_WEAK", "null", "DEVICE_CREDENTIAL", "null", "BIOMETRIC_SUCCESS", "null", "BIOMETRIC_ERROR_NO_HARDWARE", "null", "BIOMETRIC_ERROR_HW_UNAVAILABLE", "null", "BIOMETRIC_ERROR_NONE_ENROLLED", "null", "BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED", "null", "BIOMETRIC_ERROR_UNSUPPORTED", "null", "BIOMETRIC_STATUS_UNKNOWN", "null", "setAllowedAuthenticators", "null", "setConfirmationRequired", "null", "setDeviceCredentialAllowed", "null", "setNegativeButtonText", "null", "setDescription", "null", "onAuthenticationSucceeded", "null", "onAuthenticationFailed", "null", "onAuthenticationError", "null", "cancelAuthentication", "null", "authenticate", "null", "ERROR_CANCELED", "null", "ERROR_HW_NOT_PRESENT", "null", "ERROR_HW_UNAVAILABLE", "null", "ERROR_LOCKOUT", "null", "ERROR_LOCKOUT_PERMANENT", "null", "ERROR_NEGATIVE_BUTTON", "null", "ERROR_NO_BIOMETRICS", "null", "ERROR_NO_DEVICE_CREDENTIAL", "null", "ERROR_NO_SPACE", "null", "ERROR_TIMEOUT", "null", "ERROR_UNABLE_TO_PROCESS", "null", "ERROR_USER_CANCELED", "null", "ERROR_VENDOR", "null", "getCryptoObject", "null", "getCipher", "null", "getMac", "null", "getSignature", "null", "getIdentityCredential", "null", "getAuthenticationType", "null", "AUTHENTICATION_RESULT_TYPE_BIOMETRIC", "null", "AUTHENTICATION_RESULT_TYPE_DEVICE_CREDENTIAL", "null", "AUTHENTICATION_RESULT_TYPE_UNKNOWN", "null", "getAllowedAuthenticators", "null", "getNegativeButtonText", "null", "isConfirmationRequired", "null", "isDeviceCredentialAllowed", "null", "getTitle", "null", "hasEnrolledFingerprints", "null", "hasEnrolledTemplates", "null", "isHardwareDetected", "null", "getEnrolledFingerprints", "null", "getEnrolledTemplates", "null", "generateChallenge", "null", "revokeChallenge", "null", "getAuthenticatorId", "null", "getFingerId", "null", "ACTION_BIOMETRIC_ENROLL", "null", "EXTRA_BIOMETRIC_AUTHENTICATORS_ALLOWED", "null", "FEATURE_IRIS", "null", "USE_BIOMETRIC", "null", "USE_FINGERPRINT", "null", "getStrings", "null", "getButtonLabel", "null", "getPromptMessage", "null", "getSettingName", "null", "FingerprintManagerCompat", "null", "onAuthenticationHelp", "null", "onAuthenticationAcquired", "null", "dismissKeyguard", "null", "setLogoText", "null", "setLogoRes", "null", "setUseDefaultSubtitle", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("BiometricPrompt a0 = null; BiometricManager a1 = null; canAuthenticate a2 = null; Authenticators a3 = null; PromptInfo a4 = null; CryptoObject a5 = null; AuthenticationCallback a6 = null; AuthenticationResult a7 = null; FingerprintManager a8 = null; FaceManager a9 = null; BiometricStateListener a10 = null; FEATURE_FINGERPRINT a11 = null; FEATURE_FACE a12 = null; setTitle a13 = null; setSubtitle a14 = null; getSubtitle a15 = null; getDescription a16 = null; BIOMETRIC_STRONG a17 = null; BIOMETRIC_WEAK a18 = null; DEVICE_CREDENTIAL a19 = null; BIOMETRIC_SUCCESS a20 = null; BIOMETRIC_ERROR_NO_HARDWARE a21 = null; BIOMETRIC_ERROR_HW_UNAVAILABLE a22 = null; BIOMETRIC_ERROR_NONE_ENROLLED a23 = null; BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED a24 = null; BIOMETRIC_ERROR_UNSUPPORTED a25 = null; BIOMETRIC_STATUS_UNKNOWN a26 = null; setAllowedAuthenticators a27 = null; setConfirmationRequired a28 = null; setDeviceCredentialAllowed a29 = null; setNegativeButtonText a30 = null; setDescription a31 = null; onAuthenticationSucceeded a32 = null; onAuthenticationFailed a33 = null; onAuthenticationError a34 = null; cancelAuthentication a35 = null; authenticate a36 = null; ERROR_CANCELED a37 = null; ERROR_HW_NOT_PRESENT a38 = null; ERROR_HW_UNAVAILABLE a39 = null; ERROR_LOCKOUT a40 = null; ERROR_LOCKOUT_PERMANENT a41 = null; ERROR_NEGATIVE_BUTTON a42 = null; ERROR_NO_BIOMETRICS a43 = null; ERROR_NO_DEVICE_CREDENTIAL a44 = null; ERROR_NO_SPACE a45 = null; ERROR_TIMEOUT a46 = null; ERROR_UNABLE_TO_PROCESS a47 = null; ERROR_USER_CANCELED a48 = null; ERROR_VENDOR a49 = null; getCryptoObject a50 = null; getCipher a51 = null; getMac a52 = null; getSignature a53 = null; getIdentityCredential a54 = null; getAuthenticationType a55 = null; AUTHENTICATION_RESULT_TYPE_BIOMETRIC a56 = null; AUTHENTICATION_RESULT_TYPE_DEVICE_CREDENTIAL a57 = null; AUTHENTICATION_RESULT_TYPE_UNKNOWN a58 = null; getAllowedAuthenticators a59 = null; getNegativeButtonText a60 = null; isConfirmationRequired a61 = null; isDeviceCredentialAllowed a62 = null; getTitle a63 = null; hasEnrolledFingerprints a64 = null; hasEnrolledTemplates a65 = null; isHardwareDetected a66 = null; getEnrolledFingerprints a67 = null; getEnrolledTemplates a68 = null; generateChallenge a69 = null; revokeChallenge a70 = null; getAuthenticatorId a71 = null; getFingerId a72 = null; ACTION_BIOMETRIC_ENROLL a73 = null; EXTRA_BIOMETRIC_AUTHENTICATORS_ALLOWED a74 = null; FEATURE_IRIS a75 = null; USE_BIOMETRIC a76 = null; USE_FINGERPRINT a77 = null; getStrings a78 = null; getButtonLabel a79 = null; getPromptMessage a80 = null; getSettingName a81 = null; FingerprintManagerCompat a82 = null; onAuthenticationHelp a83 = null; onAuthenticationAcquired a84 = null; dismissKeyguard a85 = null; setLogoText a86 = null; setLogoRes a87 = null; setUseDefaultSubtitle a88 = null; biometric a89 = null; fingerprint a90 = null; android a91 = null; androidx a92 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("BiometricPrompt a0 = null; BiometricManager a1 = null; canAuthenticate a2 = null; Authenticators a3 = null; PromptInfo a4 = null; CryptoObject a5 = null; AuthenticationCallback a6 = null; AuthenticationResult a7 = null; FingerprintManager a8 = null; FaceManager a9 = null; BiometricStateListener a10 = null; FEATURE_FINGERPRINT a11 = null; FEATURE_FACE a12 = null; setTitle a13 = null; setSubtitle a14 = null; getSubtitle a15 = null; getDescription a16 = null; BIOMETRIC_STRONG a17 = null; BIOMETRIC_WEAK a18 = null; DEVICE_CREDENTIAL a19 = null; BIOMETRIC_SUCCESS a20 = null; BIOMETRIC_ERROR_NO_HARDWARE a21 = null; BIOMETRIC_ERROR_HW_UNAVAILABLE a22 = null; BIOMETRIC_ERROR_NONE_ENROLLED a23 = null; BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED a24 = null; BIOMETRIC_ERROR_UNSUPPORTED a25 = null; BIOMETRIC_STATUS_UNKNOWN a26 = null; setAllowedAuthenticators a27 = null; setConfirmationRequired a28 = null; setDeviceCredentialAllowed a29 = null; setNegativeButtonText a30 = null; setDescription a31 = null; onAuthenticationSucceeded a32 = null; onAuthenticationFailed a33 = null; onAuthenticationError a34 = null; cancelAuthentication a35 = null; authenticate a36 = null; ERROR_CANCELED a37 = null; ERROR_HW_NOT_PRESENT a38 = null; ERROR_HW_UNAVAILABLE a39 = null; ERROR_LOCKOUT a40 = null; ERROR_LOCKOUT_PERMANENT a41 = null; ERROR_NEGATIVE_BUTTON a42 = null; ERROR_NO_BIOMETRICS a43 = null; ERROR_NO_DEVICE_CREDENTIAL a44 = null; ERROR_NO_SPACE a45 = null; ERROR_TIMEOUT a46 = null; ERROR_UNABLE_TO_PROCESS a47 = null; ERROR_USER_CANCELED a48 = null; ERROR_VENDOR a49 = null; getCryptoObject a50 = null; getCipher a51 = null; getMac a52 = null; getSignature a53 = null; getIdentityCredential a54 = null; getAuthenticationType a55 = null; AUTHENTICATION_RESULT_TYPE_BIOMETRIC a56 = null; AUTHENTICATION_RESULT_TYPE_DEVICE_CREDENTIAL a57 = null; AUTHENTICATION_RESULT_TYPE_UNKNOWN a58 = null; getAllowedAuthenticators a59 = null; getNegativeButtonText a60 = null; isConfirmationRequired a61 = null; isDeviceCredentialAllowed a62 = null; getTitle a63 = null; hasEnrolledFingerprints a64 = null; hasEnrolledTemplates a65 = null; isHardwareDetected a66 = null; getEnrolledFingerprints a67 = null; getEnrolledTemplates a68 = null; generateChallenge a69 = null; revokeChallenge a70 = null; getAuthenticatorId a71 = null; getFingerId a72 = null; ACTION_BIOMETRIC_ENROLL a73 = null; EXTRA_BIOMETRIC_AUTHENTICATORS_ALLOWED a74 = null; FEATURE_IRIS a75 = null; USE_BIOMETRIC a76 = null; USE_FINGERPRINT a77 = null; getStrings a78 = null; getButtonLabel a79 = null; getPromptMessage a80 = null; getSettingName a81 = null; FingerprintManagerCompat a82 = null; onAuthenticationHelp a83 = null; onAuthenticationAcquired a84 = null; dismissKeyguard a85 = null; setLogoText a86 = null; setLogoRes a87 = null; setUseDefaultSubtitle a88 = null; biometric a89 = null; fingerprint a90 = null; android a91 = null; androidx a92 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "boolean", "true"),
            keywords("biometric a0 = null; fingerprint a1 = null; face a2 = null; iris a3 = null; authenticator a4 = null; credential a5 = null; OK a6 = null; ERROR a7 = null; PENDING a8 = null; ACTIVE a9 = null; android a10 = null; androidx a11 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("biometric a0 = null; fingerprint a1 = null; face a2 = null; iris a3 = null; authenticator a4 = null; credential a5 = null; OK a6 = null; ERROR a7 = null; PENDING a8 = null; ACTIVE a9 = null; android a10 = null; androidx a11 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "BiometricPrompt", "null", "val", "BiometricManager", "null", "val", "canAuthenticate", "null", "val", "Authenticators", "null", "val", "PromptInfo", "null", "val", "CryptoObject", "null", "val", "AuthenticationCallback", "null", "val", "AuthenticationResult", "null", "val", "FingerprintManager", "null", "val", "FaceManager", "null", "val", "BiometricStateListener", "null", "val", "FEATURE_FINGERPRINT", "null", "val", "FEATURE_FACE", "null", "val", "setTitle", "null", "val", "setSubtitle", "null", "val", "getSubtitle", "null", "val", "getDescription", "null", "val", "BIOMETRIC_STRONG", "null", "val", "BIOMETRIC_WEAK", "null", "val", "DEVICE_CREDENTIAL", "null", "val", "BIOMETRIC_SUCCESS", "null", "val", "BIOMETRIC_ERROR_NO_HARDWARE", "null", "val", "BIOMETRIC_ERROR_HW_UNAVAILABLE", "null", "val", "BIOMETRIC_ERROR_NONE_ENROLLED", "null", "val", "BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED", "null", "val", "BIOMETRIC_ERROR_UNSUPPORTED", "null", "val", "BIOMETRIC_STATUS_UNKNOWN", "null", "val", "setAllowedAuthenticators", "null", "val", "setConfirmationRequired", "null", "val", "setDeviceCredentialAllowed", "null", "val", "setNegativeButtonText", "null", "val", "setDescription", "null", "val", "onAuthenticationSucceeded", "null", "val", "onAuthenticationFailed", "null", "val", "onAuthenticationError", "null", "val", "cancelAuthentication", "null", "val", "authenticate", "null", "val", "ERROR_CANCELED", "null", "val", "ERROR_HW_NOT_PRESENT", "null", "val", "ERROR_HW_UNAVAILABLE", "null", "val", "ERROR_LOCKOUT", "null", "val", "ERROR_LOCKOUT_PERMANENT", "null", "val", "ERROR_NEGATIVE_BUTTON", "null", "val", "ERROR_NO_BIOMETRICS", "null", "val", "ERROR_NO_DEVICE_CREDENTIAL", "null", "val", "ERROR_NO_SPACE", "null", "val", "ERROR_TIMEOUT", "null", "val", "ERROR_UNABLE_TO_PROCESS", "null", "val", "ERROR_USER_CANCELED", "null", "val", "ERROR_VENDOR", "null", "val", "getCryptoObject", "null", "val", "getCipher", "null", "val", "getMac", "null", "val", "getSignature", "null", "val", "getIdentityCredential", "null", "val", "getAuthenticationType", "null", "val", "AUTHENTICATION_RESULT_TYPE_BIOMETRIC", "null", "val", "AUTHENTICATION_RESULT_TYPE_DEVICE_CREDENTIAL", "null", "val", "AUTHENTICATION_RESULT_TYPE_UNKNOWN", "null", "val", "getAllowedAuthenticators", "null", "val", "getNegativeButtonText", "null", "val", "isConfirmationRequired", "null", "val", "isDeviceCredentialAllowed", "null", "val", "getTitle", "null", "val", "hasEnrolledFingerprints", "null", "val", "hasEnrolledTemplates", "null", "val", "isHardwareDetected", "null", "val", "getEnrolledFingerprints", "null", "val", "getEnrolledTemplates", "null", "val", "generateChallenge", "null", "val", "revokeChallenge", "null", "val", "getAuthenticatorId", "null", "val", "getFingerId", "null", "val", "ACTION_BIOMETRIC_ENROLL", "null", "val", "EXTRA_BIOMETRIC_AUTHENTICATORS_ALLOWED", "null", "val", "FEATURE_IRIS", "null", "val", "USE_BIOMETRIC", "null", "val", "USE_FINGERPRINT", "null", "val", "getStrings", "null", "val", "getButtonLabel", "null", "val", "getPromptMessage", "null", "val", "getSettingName", "null", "val", "FingerprintManagerCompat", "null", "val", "onAuthenticationHelp", "null", "val", "onAuthenticationAcquired", "null", "val", "dismissKeyguard", "null", "val", "setLogoText", "null", "val", "setLogoRes", "null", "val", "setUseDefaultSubtitle", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: BiometricPrompt = null; val a1: BiometricManager = null; val a2: canAuthenticate = null; val a3: Authenticators = null; val a4: PromptInfo = null; val a5: CryptoObject = null; val a6: AuthenticationCallback = null; val a7: AuthenticationResult = null; val a8: FingerprintManager = null; val a9: FaceManager = null; val a10: BiometricStateListener = null; val a11: FEATURE_FINGERPRINT = null; val a12: FEATURE_FACE = null; val a13: setTitle = null; val a14: setSubtitle = null; val a15: getSubtitle = null; val a16: getDescription = null; val a17: BIOMETRIC_STRONG = null; val a18: BIOMETRIC_WEAK = null; val a19: DEVICE_CREDENTIAL = null; val a20: BIOMETRIC_SUCCESS = null; val a21: BIOMETRIC_ERROR_NO_HARDWARE = null; val a22: BIOMETRIC_ERROR_HW_UNAVAILABLE = null; val a23: BIOMETRIC_ERROR_NONE_ENROLLED = null; val a24: BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED = null; val a25: BIOMETRIC_ERROR_UNSUPPORTED = null; val a26: BIOMETRIC_STATUS_UNKNOWN = null; val a27: setAllowedAuthenticators = null; val a28: setConfirmationRequired = null; val a29: setDeviceCredentialAllowed = null; val a30: setNegativeButtonText = null; val a31: setDescription = null; val a32: onAuthenticationSucceeded = null; val a33: onAuthenticationFailed = null; val a34: onAuthenticationError = null; val a35: cancelAuthentication = null; val a36: authenticate = null; val a37: ERROR_CANCELED = null; val a38: ERROR_HW_NOT_PRESENT = null; val a39: ERROR_HW_UNAVAILABLE = null; val a40: ERROR_LOCKOUT = null; val a41: ERROR_LOCKOUT_PERMANENT = null; val a42: ERROR_NEGATIVE_BUTTON = null; val a43: ERROR_NO_BIOMETRICS = null; val a44: ERROR_NO_DEVICE_CREDENTIAL = null; val a45: ERROR_NO_SPACE = null; val a46: ERROR_TIMEOUT = null; val a47: ERROR_UNABLE_TO_PROCESS = null; val a48: ERROR_USER_CANCELED = null; val a49: ERROR_VENDOR = null; val a50: getCryptoObject = null; val a51: getCipher = null; val a52: getMac = null; val a53: getSignature = null; val a54: getIdentityCredential = null; val a55: getAuthenticationType = null; val a56: AUTHENTICATION_RESULT_TYPE_BIOMETRIC = null; val a57: AUTHENTICATION_RESULT_TYPE_DEVICE_CREDENTIAL = null; val a58: AUTHENTICATION_RESULT_TYPE_UNKNOWN = null; val a59: getAllowedAuthenticators = null; val a60: getNegativeButtonText = null; val a61: isConfirmationRequired = null; val a62: isDeviceCredentialAllowed = null; val a63: getTitle = null; val a64: hasEnrolledFingerprints = null; val a65: hasEnrolledTemplates = null; val a66: isHardwareDetected = null; val a67: getEnrolledFingerprints = null; val a68: getEnrolledTemplates = null; val a69: generateChallenge = null; val a70: revokeChallenge = null; val a71: getAuthenticatorId = null; val a72: getFingerId = null; val a73: ACTION_BIOMETRIC_ENROLL = null; val a74: EXTRA_BIOMETRIC_AUTHENTICATORS_ALLOWED = null; val a75: FEATURE_IRIS = null; val a76: USE_BIOMETRIC = null; val a77: USE_FINGERPRINT = null; val a78: getStrings = null; val a79: getButtonLabel = null; val a80: getPromptMessage = null; val a81: getSettingName = null; val a82: FingerprintManagerCompat = null; val a83: onAuthenticationHelp = null; val a84: onAuthenticationAcquired = null; val a85: dismissKeyguard = null; val a86: setLogoText = null; val a87: setLogoRes = null; val a88: setUseDefaultSubtitle = null; val a89: biometric = null; val a90: fingerprint = null; val a91: android = null; val a92: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BiometricPrompt = null; val a1: BiometricManager = null; val a2: canAuthenticate = null; val a3: Authenticators = null; val a4: PromptInfo = null; val a5: CryptoObject = null; val a6: AuthenticationCallback = null; val a7: AuthenticationResult = null; val a8: FingerprintManager = null; val a9: FaceManager = null; val a10: BiometricStateListener = null; val a11: FEATURE_FINGERPRINT = null; val a12: FEATURE_FACE = null; val a13: setTitle = null; val a14: setSubtitle = null; val a15: getSubtitle = null; val a16: getDescription = null; val a17: BIOMETRIC_STRONG = null; val a18: BIOMETRIC_WEAK = null; val a19: DEVICE_CREDENTIAL = null; val a20: BIOMETRIC_SUCCESS = null; val a21: BIOMETRIC_ERROR_NO_HARDWARE = null; val a22: BIOMETRIC_ERROR_HW_UNAVAILABLE = null; val a23: BIOMETRIC_ERROR_NONE_ENROLLED = null; val a24: BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED = null; val a25: BIOMETRIC_ERROR_UNSUPPORTED = null; val a26: BIOMETRIC_STATUS_UNKNOWN = null; val a27: setAllowedAuthenticators = null; val a28: setConfirmationRequired = null; val a29: setDeviceCredentialAllowed = null; val a30: setNegativeButtonText = null; val a31: setDescription = null; val a32: onAuthenticationSucceeded = null; val a33: onAuthenticationFailed = null; val a34: onAuthenticationError = null; val a35: cancelAuthentication = null; val a36: authenticate = null; val a37: ERROR_CANCELED = null; val a38: ERROR_HW_NOT_PRESENT = null; val a39: ERROR_HW_UNAVAILABLE = null; val a40: ERROR_LOCKOUT = null; val a41: ERROR_LOCKOUT_PERMANENT = null; val a42: ERROR_NEGATIVE_BUTTON = null; val a43: ERROR_NO_BIOMETRICS = null; val a44: ERROR_NO_DEVICE_CREDENTIAL = null; val a45: ERROR_NO_SPACE = null; val a46: ERROR_TIMEOUT = null; val a47: ERROR_UNABLE_TO_PROCESS = null; val a48: ERROR_USER_CANCELED = null; val a49: ERROR_VENDOR = null; val a50: getCryptoObject = null; val a51: getCipher = null; val a52: getMac = null; val a53: getSignature = null; val a54: getIdentityCredential = null; val a55: getAuthenticationType = null; val a56: AUTHENTICATION_RESULT_TYPE_BIOMETRIC = null; val a57: AUTHENTICATION_RESULT_TYPE_DEVICE_CREDENTIAL = null; val a58: AUTHENTICATION_RESULT_TYPE_UNKNOWN = null; val a59: getAllowedAuthenticators = null; val a60: getNegativeButtonText = null; val a61: isConfirmationRequired = null; val a62: isDeviceCredentialAllowed = null; val a63: getTitle = null; val a64: hasEnrolledFingerprints = null; val a65: hasEnrolledTemplates = null; val a66: isHardwareDetected = null; val a67: getEnrolledFingerprints = null; val a68: getEnrolledTemplates = null; val a69: generateChallenge = null; val a70: revokeChallenge = null; val a71: getAuthenticatorId = null; val a72: getFingerId = null; val a73: ACTION_BIOMETRIC_ENROLL = null; val a74: EXTRA_BIOMETRIC_AUTHENTICATORS_ALLOWED = null; val a75: FEATURE_IRIS = null; val a76: USE_BIOMETRIC = null; val a77: USE_FINGERPRINT = null; val a78: getStrings = null; val a79: getButtonLabel = null; val a80: getPromptMessage = null; val a81: getSettingName = null; val a82: FingerprintManagerCompat = null; val a83: onAuthenticationHelp = null; val a84: onAuthenticationAcquired = null; val a85: dismissKeyguard = null; val a86: setLogoText = null; val a87: setLogoRes = null; val a88: setUseDefaultSubtitle = null; val a89: biometric = null; val a90: fingerprint = null; val a91: android = null; val a92: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "PENDING", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: biometric = null; val a1: fingerprint = null; val a2: face = null; val a3: iris = null; val a4: authenticator = null; val a5: credential = null; val a6: OK = null; val a7: ERROR = null; val a8: PENDING = null; val a9: ACTIVE = null; val a10: android = null; val a11: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: biometric = null; val a1: fingerprint = null; val a2: face = null; val a3: iris = null; val a4: authenticator = null; val a5: credential = null; val a6: OK = null; val a7: ERROR = null; val a8: PENDING = null; val a9: ACTIVE = null; val a10: android = null; val a11: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun biodeep435JsSwiftGroovyObjc() {
        // v0.1.435 biodeep audit: JS setAllowedAuthenticators stays plain and PublicKeyCredential and window dye as before, Swift LAContext dyes as before, Groovy BIOMETRIC_STRONG dyes, ObjC LAContext dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "PublicKeyCredential", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = setAllowedAuthenticators; const a1 = PublicKeyCredential; const a2 = window; const a3 = navigator; const a4 = biometric; const a5 = fingerprint; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = setAllowedAuthenticators; const a1 = PublicKeyCredential; const a2 = window; const a3 = navigator; const a4 = biometric; const a5 = fingerprint; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "PublicKeyCredential", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = setAllowedAuthenticators; const a1 = PublicKeyCredential; const a2 = window; const a3 = navigator; const a4 = biometric; const a5 = fingerprint; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = setAllowedAuthenticators; const a1 = PublicKeyCredential; const a2 = window; const a3 = navigator; const a4 = biometric; const a5 = fingerprint; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "PublicKeyCredential", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: setAllowedAuthenticators = x; let a1: PublicKeyCredential = x; let a2: window = x; let a3: navigator = x; let a4: biometric = x; let a5: fingerprint = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: setAllowedAuthenticators = x; let a1: PublicKeyCredential = x; let a2: window = x; let a3: navigator = x; let a4: biometric = x; let a5: fingerprint = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "PublicKeyCredential", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: setAllowedAuthenticators = x; let a1: PublicKeyCredential = x; let a2: window = x; let a3: navigator = x; let a4: biometric = x; let a5: fingerprint = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: setAllowedAuthenticators = x; let a1: PublicKeyCredential = x; let a2: window = x; let a3: navigator = x; let a4: biometric = x; let a5: fingerprint = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "LAContext", "var", "LAPolicy", "var", "var", "var", "let", "true"),
            keywords("var a0: LAContext = x; var a1: LAPolicy = x; var a2: setAllowedAuthenticators = x; var a3: foundation = x; var a4: biometric = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: LAContext = x; var a1: LAPolicy = x; var a2: setAllowedAuthenticators = x; var a3: foundation = x; var a4: biometric = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "LAContext", "var", "LAPolicy", "var", "var", "var", "let", "true"),
            keywords("var a0: LAContext = x; var a1: LAPolicy = x; var a2: setAllowedAuthenticators = x; var a3: foundation = x; var a4: biometric = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: LAContext = x; var a1: LAPolicy = x; var a2: setAllowedAuthenticators = x; var a3: foundation = x; var a4: biometric = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("BiometricPrompt", "null", "BiometricManager", "null", "canAuthenticate", "null", "Authenticators", "null", "PromptInfo", "null", "CryptoObject", "null", "AuthenticationCallback", "null", "AuthenticationResult", "null", "FingerprintManager", "null", "FaceManager", "null", "BiometricStateListener", "null", "FEATURE_FINGERPRINT", "null", "FEATURE_FACE", "null", "setTitle", "null", "setSubtitle", "null", "getSubtitle", "null", "getDescription", "null", "BIOMETRIC_STRONG", "null", "BIOMETRIC_WEAK", "null", "DEVICE_CREDENTIAL", "null", "BIOMETRIC_SUCCESS", "null", "BIOMETRIC_ERROR_NO_HARDWARE", "null", "BIOMETRIC_ERROR_HW_UNAVAILABLE", "null", "BIOMETRIC_ERROR_NONE_ENROLLED", "null", "BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED", "null", "BIOMETRIC_ERROR_UNSUPPORTED", "null", "BIOMETRIC_STATUS_UNKNOWN", "null", "setAllowedAuthenticators", "null", "setConfirmationRequired", "null", "setDeviceCredentialAllowed", "null", "setNegativeButtonText", "null", "setDescription", "null", "onAuthenticationSucceeded", "null", "onAuthenticationFailed", "null", "onAuthenticationError", "null", "cancelAuthentication", "null", "authenticate", "null", "ERROR_CANCELED", "null", "ERROR_HW_NOT_PRESENT", "null", "ERROR_HW_UNAVAILABLE", "null", "ERROR_LOCKOUT", "null", "ERROR_LOCKOUT_PERMANENT", "null", "ERROR_NEGATIVE_BUTTON", "null", "ERROR_NO_BIOMETRICS", "null", "ERROR_NO_DEVICE_CREDENTIAL", "null", "ERROR_NO_SPACE", "null", "ERROR_TIMEOUT", "null", "ERROR_UNABLE_TO_PROCESS", "null", "ERROR_USER_CANCELED", "null", "ERROR_VENDOR", "null", "getCryptoObject", "null", "getCipher", "null", "getMac", "null", "getSignature", "null", "getIdentityCredential", "null", "getAuthenticationType", "null", "AUTHENTICATION_RESULT_TYPE_BIOMETRIC", "null", "AUTHENTICATION_RESULT_TYPE_DEVICE_CREDENTIAL", "null", "AUTHENTICATION_RESULT_TYPE_UNKNOWN", "null", "getAllowedAuthenticators", "null", "getNegativeButtonText", "null", "isConfirmationRequired", "null", "isDeviceCredentialAllowed", "null", "getTitle", "null", "hasEnrolledFingerprints", "null", "hasEnrolledTemplates", "null", "isHardwareDetected", "null", "getEnrolledFingerprints", "null", "getEnrolledTemplates", "null", "generateChallenge", "null", "revokeChallenge", "null", "getAuthenticatorId", "null", "getFingerId", "null", "ACTION_BIOMETRIC_ENROLL", "null", "EXTRA_BIOMETRIC_AUTHENTICATORS_ALLOWED", "null", "FEATURE_IRIS", "null", "USE_BIOMETRIC", "null", "USE_FINGERPRINT", "null", "getStrings", "null", "getButtonLabel", "null", "getPromptMessage", "null", "getSettingName", "null", "FingerprintManagerCompat", "null", "onAuthenticationHelp", "null", "onAuthenticationAcquired", "null", "dismissKeyguard", "null", "setLogoText", "null", "setLogoRes", "null", "setUseDefaultSubtitle", "null", "null", "null", "null", "null", "def", "true"),
            keywords("BiometricPrompt a0 = null; BiometricManager a1 = null; canAuthenticate a2 = null; Authenticators a3 = null; PromptInfo a4 = null; CryptoObject a5 = null; AuthenticationCallback a6 = null; AuthenticationResult a7 = null; FingerprintManager a8 = null; FaceManager a9 = null; BiometricStateListener a10 = null; FEATURE_FINGERPRINT a11 = null; FEATURE_FACE a12 = null; setTitle a13 = null; setSubtitle a14 = null; getSubtitle a15 = null; getDescription a16 = null; BIOMETRIC_STRONG a17 = null; BIOMETRIC_WEAK a18 = null; DEVICE_CREDENTIAL a19 = null; BIOMETRIC_SUCCESS a20 = null; BIOMETRIC_ERROR_NO_HARDWARE a21 = null; BIOMETRIC_ERROR_HW_UNAVAILABLE a22 = null; BIOMETRIC_ERROR_NONE_ENROLLED a23 = null; BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED a24 = null; BIOMETRIC_ERROR_UNSUPPORTED a25 = null; BIOMETRIC_STATUS_UNKNOWN a26 = null; setAllowedAuthenticators a27 = null; setConfirmationRequired a28 = null; setDeviceCredentialAllowed a29 = null; setNegativeButtonText a30 = null; setDescription a31 = null; onAuthenticationSucceeded a32 = null; onAuthenticationFailed a33 = null; onAuthenticationError a34 = null; cancelAuthentication a35 = null; authenticate a36 = null; ERROR_CANCELED a37 = null; ERROR_HW_NOT_PRESENT a38 = null; ERROR_HW_UNAVAILABLE a39 = null; ERROR_LOCKOUT a40 = null; ERROR_LOCKOUT_PERMANENT a41 = null; ERROR_NEGATIVE_BUTTON a42 = null; ERROR_NO_BIOMETRICS a43 = null; ERROR_NO_DEVICE_CREDENTIAL a44 = null; ERROR_NO_SPACE a45 = null; ERROR_TIMEOUT a46 = null; ERROR_UNABLE_TO_PROCESS a47 = null; ERROR_USER_CANCELED a48 = null; ERROR_VENDOR a49 = null; getCryptoObject a50 = null; getCipher a51 = null; getMac a52 = null; getSignature a53 = null; getIdentityCredential a54 = null; getAuthenticationType a55 = null; AUTHENTICATION_RESULT_TYPE_BIOMETRIC a56 = null; AUTHENTICATION_RESULT_TYPE_DEVICE_CREDENTIAL a57 = null; AUTHENTICATION_RESULT_TYPE_UNKNOWN a58 = null; getAllowedAuthenticators a59 = null; getNegativeButtonText a60 = null; isConfirmationRequired a61 = null; isDeviceCredentialAllowed a62 = null; getTitle a63 = null; hasEnrolledFingerprints a64 = null; hasEnrolledTemplates a65 = null; isHardwareDetected a66 = null; getEnrolledFingerprints a67 = null; getEnrolledTemplates a68 = null; generateChallenge a69 = null; revokeChallenge a70 = null; getAuthenticatorId a71 = null; getFingerId a72 = null; ACTION_BIOMETRIC_ENROLL a73 = null; EXTRA_BIOMETRIC_AUTHENTICATORS_ALLOWED a74 = null; FEATURE_IRIS a75 = null; USE_BIOMETRIC a76 = null; USE_FINGERPRINT a77 = null; getStrings a78 = null; getButtonLabel a79 = null; getPromptMessage a80 = null; getSettingName a81 = null; FingerprintManagerCompat a82 = null; onAuthenticationHelp a83 = null; onAuthenticationAcquired a84 = null; dismissKeyguard a85 = null; setLogoText a86 = null; setLogoRes a87 = null; setUseDefaultSubtitle a88 = null; biometric a89 = null; fingerprint a90 = null; android a91 = null; androidx a92 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("BiometricPrompt a0 = null; BiometricManager a1 = null; canAuthenticate a2 = null; Authenticators a3 = null; PromptInfo a4 = null; CryptoObject a5 = null; AuthenticationCallback a6 = null; AuthenticationResult a7 = null; FingerprintManager a8 = null; FaceManager a9 = null; BiometricStateListener a10 = null; FEATURE_FINGERPRINT a11 = null; FEATURE_FACE a12 = null; setTitle a13 = null; setSubtitle a14 = null; getSubtitle a15 = null; getDescription a16 = null; BIOMETRIC_STRONG a17 = null; BIOMETRIC_WEAK a18 = null; DEVICE_CREDENTIAL a19 = null; BIOMETRIC_SUCCESS a20 = null; BIOMETRIC_ERROR_NO_HARDWARE a21 = null; BIOMETRIC_ERROR_HW_UNAVAILABLE a22 = null; BIOMETRIC_ERROR_NONE_ENROLLED a23 = null; BIOMETRIC_ERROR_SECURITY_UPDATE_REQUIRED a24 = null; BIOMETRIC_ERROR_UNSUPPORTED a25 = null; BIOMETRIC_STATUS_UNKNOWN a26 = null; setAllowedAuthenticators a27 = null; setConfirmationRequired a28 = null; setDeviceCredentialAllowed a29 = null; setNegativeButtonText a30 = null; setDescription a31 = null; onAuthenticationSucceeded a32 = null; onAuthenticationFailed a33 = null; onAuthenticationError a34 = null; cancelAuthentication a35 = null; authenticate a36 = null; ERROR_CANCELED a37 = null; ERROR_HW_NOT_PRESENT a38 = null; ERROR_HW_UNAVAILABLE a39 = null; ERROR_LOCKOUT a40 = null; ERROR_LOCKOUT_PERMANENT a41 = null; ERROR_NEGATIVE_BUTTON a42 = null; ERROR_NO_BIOMETRICS a43 = null; ERROR_NO_DEVICE_CREDENTIAL a44 = null; ERROR_NO_SPACE a45 = null; ERROR_TIMEOUT a46 = null; ERROR_UNABLE_TO_PROCESS a47 = null; ERROR_USER_CANCELED a48 = null; ERROR_VENDOR a49 = null; getCryptoObject a50 = null; getCipher a51 = null; getMac a52 = null; getSignature a53 = null; getIdentityCredential a54 = null; getAuthenticationType a55 = null; AUTHENTICATION_RESULT_TYPE_BIOMETRIC a56 = null; AUTHENTICATION_RESULT_TYPE_DEVICE_CREDENTIAL a57 = null; AUTHENTICATION_RESULT_TYPE_UNKNOWN a58 = null; getAllowedAuthenticators a59 = null; getNegativeButtonText a60 = null; isConfirmationRequired a61 = null; isDeviceCredentialAllowed a62 = null; getTitle a63 = null; hasEnrolledFingerprints a64 = null; hasEnrolledTemplates a65 = null; isHardwareDetected a66 = null; getEnrolledFingerprints a67 = null; getEnrolledTemplates a68 = null; generateChallenge a69 = null; revokeChallenge a70 = null; getAuthenticatorId a71 = null; getFingerId a72 = null; ACTION_BIOMETRIC_ENROLL a73 = null; EXTRA_BIOMETRIC_AUTHENTICATORS_ALLOWED a74 = null; FEATURE_IRIS a75 = null; USE_BIOMETRIC a76 = null; USE_FINGERPRINT a77 = null; getStrings a78 = null; getButtonLabel a79 = null; getPromptMessage a80 = null; getSettingName a81 = null; FingerprintManagerCompat a82 = null; onAuthenticationHelp a83 = null; onAuthenticationAcquired a84 = null; dismissKeyguard a85 = null; setLogoText a86 = null; setLogoRes a87 = null; setUseDefaultSubtitle a88 = null; biometric a89 = null; fingerprint a90 = null; android a91 = null; androidx a92 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "def", "true"),
            keywords("biometric a0 = null; fingerprint a1 = null; face a2 = null; iris a3 = null; authenticator a4 = null; credential a5 = null; OK a6 = null; ERROR a7 = null; PENDING a8 = null; ACTIVE a9 = null; android a10 = null; androidx a11 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("biometric a0 = null; fingerprint a1 = null; face a2 = null; iris a3 = null; authenticator a4 = null; credential a5 = null; OK a6 = null; ERROR a7 = null; PENDING a8 = null; ACTIVE a9 = null; android a10 = null; androidx a11 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("LAContext", "nil", "LAPolicy", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("LAContext *a0 = nil; LAPolicy *a1 = nil; setAllowedAuthenticators *a2 = nil; foundation *a3 = nil; biometric *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("LAContext *a0 = nil; LAPolicy *a1 = nil; setAllowedAuthenticators *a2 = nil; foundation *a3 = nil; biometric *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("LAContext", "nil", "LAPolicy", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("LAContext *a0 = nil; LAPolicy *a1 = nil; setAllowedAuthenticators *a2 = nil; foundation *a3 = nil; biometric *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("LAContext *a0 = nil; LAPolicy *a1 = nil; setAllowedAuthenticators *a2 = nil; foundation *a3 = nil; biometric *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun biodeep435DartCsHtmlPythonConfirm() {
        // v0.1.435 biodeep audit: Dart LocalAuthentication dyes as before and setAllowedAuthenticators stays plain, C# PublicKeyCredential dyes as before; HTML data-biometric dyes as before, Python setAllowedAuthenticators stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "LocalAuthentication", "var", "BiometricType", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: LocalAuthentication = x; var a1: BiometricType = x; var a2: setAllowedAuthenticators = x; var a3: flutter = x; var a4: dart = x; var a5: biometric = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: LocalAuthentication = x; var a1: BiometricType = x; var a2: setAllowedAuthenticators = x; var a3: flutter = x; var a4: dart = x; var a5: biometric = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "LocalAuthentication", "var", "BiometricType", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: LocalAuthentication = x; var a1: BiometricType = x; var a2: setAllowedAuthenticators = x; var a3: flutter = x; var a4: dart = x; var a5: biometric = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: LocalAuthentication = x; var a1: BiometricType = x; var a2: setAllowedAuthenticators = x; var a3: flutter = x; var a4: dart = x; var a5: biometric = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("PublicKeyCredential", "null", "Fingerprint", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("PublicKeyCredential a0 = null; Fingerprint a1 = null; setAllowedAuthenticators a2 = null; windows a3 = null; system a4 = null; biometric a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PublicKeyCredential a0 = null; Fingerprint a1 = null; setAllowedAuthenticators a2 = null; windows a3 = null; system a4 = null; biometric a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("PublicKeyCredential", "null", "Fingerprint", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("PublicKeyCredential a0 = null; Fingerprint a1 = null; setAllowedAuthenticators a2 = null; windows a3 = null; system a4 = null; biometric a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PublicKeyCredential a0 = null; Fingerprint a1 = null; setAllowedAuthenticators a2 = null; windows a3 = null; system a4 = null; biometric a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-biometric", "biometric", "</div", "<script", "</script"),
            keywords("<div data-biometric=\"secret\" biometric=\"x\"></div><script>const a = biometric;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-biometric=\"secret\" biometric=\"x\"></div><script>const a = biometric;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-biometric", "biometric", "</div", "<script", "</script"),
            keywords("<div data-biometric=\"secret\" biometric=\"x\"></div><script>const a = biometric;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-biometric=\"secret\" biometric=\"x\"></div><script>const a = biometric;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = setAllowedAuthenticators\nb = biometric\nc = fingerprint\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = setAllowedAuthenticators\nb = biometric\nc = fingerprint\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = setAllowedAuthenticators\nb = biometric\nc = fingerprint\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = setAllowedAuthenticators\nb = biometric\nc = fingerprint\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: BioDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: BioDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 435\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 435\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 435\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 435\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = BioDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = BioDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 435; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 435; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 435\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 435\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 435\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 435\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 435; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 435; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 435; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 435; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: BioDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: BioDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 435\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 435\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 435\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 435\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = BioDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = BioDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 435; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 435; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 435\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 435\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 435\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 435\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 435; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 435; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 435; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 435; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("BioDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("BioDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("BioDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("BioDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
