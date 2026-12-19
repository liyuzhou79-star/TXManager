package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageIdentityTest: identity-credential audit tests
 * in v0.1.385 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class). */
class SyntaxLanguageIdentityTest {

    @Test
    fun identity385KotlinJavaScala() {
        // v0.1.385 identity audit: Kotlin IdentityCredentialStore and PresentationSession, Java IdentityCredentialStore, Scala IdentityCredentialStore, CredentialManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "IdentityCredentialStore", "val", "IdentityCredential", "val", "WritableIdentityCredential", "val", "PresentationSession", "val", "AccessControlProfile", "val", "AccessControlProfileId", "val", "AuthenticationKeyMetadata", "val", "CredentialDataRequest", "val", "CredentialDataResult", "val", "PersonalizationData", "val", "ResultData", "val", "Entries", "val", "AlreadyPersonalizedException", "val", "CipherSuiteNotSupportedException", "val", "DocTypeNotSupportedException", "val", "EphemeralPublicKeyNotFoundException", "val", "IdentityCredentialException", "val", "InvalidReaderSignatureException", "val", "InvalidRequestMessageException", "val", "MessageDecryptionException", "val", "NoAuthenticationKeyAvailableException", "val", "SessionTranscriptMismatchException", "val", "UnknownAuthenticationKeyException", "val", "CredentialManager", "val", "DigitalCredential", "val", "GetDigitalCredentialOption", "val", "CreateDigitalCredentialRequest", "val", "CreateDigitalCredentialResponse", "val", "ExperimentalDigitalCredentialApi", "val", "BindingTokenOptions", "val", "val", "createCredential", "val", "createPresentationSession", "val", "deleteCredentialByName", "val", "getCredentialByName", "val", "getDirectAccessInstance", "val", "getSupportedDocTypes", "val", "CIPHERSUITE_ECDHE_HKDF_ECDSA_WITH_AES_256_GCM_SHA256", "val", "FEATURE_IDENTITY_CREDENTIAL_HARDWARE", "val", "FEATURE_IDENTITY_CREDENTIAL_HARDWARE_DIRECT_ACCESS", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: IdentityCredentialStore = x; val a1: IdentityCredential = x; val a2: WritableIdentityCredential = x; val a3: PresentationSession = x; val a4: AccessControlProfile = x; val a5: AccessControlProfileId = x; val a6: AuthenticationKeyMetadata = x; val a7: CredentialDataRequest = x; val a8: CredentialDataResult = x; val a9: PersonalizationData = x; val a10: ResultData = x; val a11: Entries = x; val a12: AlreadyPersonalizedException = x; val a13: CipherSuiteNotSupportedException = x; val a14: DocTypeNotSupportedException = x; val a15: EphemeralPublicKeyNotFoundException = x; val a16: IdentityCredentialException = x; val a17: InvalidReaderSignatureException = x; val a18: InvalidRequestMessageException = x; val a19: MessageDecryptionException = x; val a20: NoAuthenticationKeyAvailableException = x; val a21: SessionTranscriptMismatchException = x; val a22: UnknownAuthenticationKeyException = x; val a23: CredentialManager = x; val a24: DigitalCredential = x; val a25: GetDigitalCredentialOption = x; val a26: CreateDigitalCredentialRequest = x; val a27: CreateDigitalCredentialResponse = x; val a28: ExperimentalDigitalCredentialApi = x; val a29: BindingTokenOptions = x; val a30: DigitalCredentialOption = x; val a31: createCredential = x; val a32: createPresentationSession = x; val a33: deleteCredentialByName = x; val a34: getCredentialByName = x; val a35: getDirectAccessInstance = x; val a36: getSupportedDocTypes = x; val a37: CIPHERSUITE_ECDHE_HKDF_ECDSA_WITH_AES_256_GCM_SHA256 = x; val a38: FEATURE_IDENTITY_CREDENTIAL_HARDWARE = x; val a39: FEATURE_IDENTITY_CREDENTIAL_HARDWARE_DIRECT_ACCESS = x; val a40: credential = x; val a41: identity = x; val a42: android = x; val a43: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: IdentityCredentialStore = x; val a1: IdentityCredential = x; val a2: WritableIdentityCredential = x; val a3: PresentationSession = x; val a4: AccessControlProfile = x; val a5: AccessControlProfileId = x; val a6: AuthenticationKeyMetadata = x; val a7: CredentialDataRequest = x; val a8: CredentialDataResult = x; val a9: PersonalizationData = x; val a10: ResultData = x; val a11: Entries = x; val a12: AlreadyPersonalizedException = x; val a13: CipherSuiteNotSupportedException = x; val a14: DocTypeNotSupportedException = x; val a15: EphemeralPublicKeyNotFoundException = x; val a16: IdentityCredentialException = x; val a17: InvalidReaderSignatureException = x; val a18: InvalidRequestMessageException = x; val a19: MessageDecryptionException = x; val a20: NoAuthenticationKeyAvailableException = x; val a21: SessionTranscriptMismatchException = x; val a22: UnknownAuthenticationKeyException = x; val a23: CredentialManager = x; val a24: DigitalCredential = x; val a25: GetDigitalCredentialOption = x; val a26: CreateDigitalCredentialRequest = x; val a27: CreateDigitalCredentialResponse = x; val a28: ExperimentalDigitalCredentialApi = x; val a29: BindingTokenOptions = x; val a30: DigitalCredentialOption = x; val a31: createCredential = x; val a32: createPresentationSession = x; val a33: deleteCredentialByName = x; val a34: getCredentialByName = x; val a35: getDirectAccessInstance = x; val a36: getSupportedDocTypes = x; val a37: CIPHERSUITE_ECDHE_HKDF_ECDSA_WITH_AES_256_GCM_SHA256 = x; val a38: FEATURE_IDENTITY_CREDENTIAL_HARDWARE = x; val a39: FEATURE_IDENTITY_CREDENTIAL_HARDWARE_DIRECT_ACCESS = x; val a40: credential = x; val a41: identity = x; val a42: android = x; val a43: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "IdentityCredentialStore", "val", "PresentationSession", "val", "DigitalCredential", "val", "createEphemeralKeyPair", "val", "decryptMessageFromReader", "val", "encryptMessageToReader", "val", "getAuthKeysNeedingCertification", "val", "getAuthenticationDataUsageCount", "val", "getAuthenticationKeyMetadata", "val", "getCredentialKeyCertificateChain", "val", "getEntries", "val", "proveOwnership", "val", "setAllowUsingExhaustedKeys", "val", "setAllowUsingExpiredKeys", "val", "setAvailableAuthenticationKeys", "val", "setReaderEphemeralPublicKey", "val", "storeStaticAuthenticationData", "val", "personalize", "val", "getCredentialData", "val", "getEphemeralKeyPair", "val", "setSessionTranscript", "val", "addAccessControlProfile", "val", "putEntry", "val", "setReaderCertificate", "val", "setUserAuthenticationRequired", "val", "setUserAuthenticationTimeout", "val", "val", "val", "val", "val", "setRequestMessage", "val", "setReaderSignature", "val", "setDeviceSignedEntriesToRequest", "val", "setIssuerSignedEntriesToRequest", "val", "setIncrementUseCount", "val", "getRequestMessage", "val", "getReaderSignature", "val", "getDeviceSignedEntriesToRequest", "val", "getIssuerSignedEntriesToRequest", "val", "isIncrementUseCount", "val", "getDeviceMac", "val", "getDeviceNameSpaces", "val", "getDeviceSignature", "val", "getDeviceSignedEntries", "val", "getIssuerSignedEntries", "val", "getStaticAuthenticationData", "val", "getAuthenticatedData", "val", "getEntry", "val", "getEntryNames", "val", "getNamespaces", "val", "getRetrievedEntryNames", "val", "getStatus", "val", "getExpirationDate", "val", "getUsageCount", "val", "val", "STATUS_OK", "val", "STATUS_NO_SUCH_ENTRY", "val", "STATUS_NOT_REQUESTED", "val", "STATUS_NOT_IN_REQUEST_MESSAGE", "val", "STATUS_USER_AUTHENTICATION_FAILED", "val", "STATUS_READER_AUTHENTICATION_FAILED", "val", "STATUS_NO_ACCESS_CONTROL_PROFILES", "val", "RegistryManager", "val", "OpenId4VpRegistry", "val", "SdJwtEntry", "val", "MdocEntry", "val", "RegisterCreationOptionsRequest", "val", "PendingIntentHandler", "val", "CallingAppInfo", "val", "ProviderGetCredentialRequest", "val", "ProviderCreateCredentialRequest", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: IdentityCredentialStore = x; val a1: PresentationSession = x; val a2: DigitalCredential = x; val a3: createEphemeralKeyPair = x; val a4: decryptMessageFromReader = x; val a5: encryptMessageToReader = x; val a6: getAuthKeysNeedingCertification = x; val a7: getAuthenticationDataUsageCount = x; val a8: getAuthenticationKeyMetadata = x; val a9: getCredentialKeyCertificateChain = x; val a10: getEntries = x; val a11: proveOwnership = x; val a12: setAllowUsingExhaustedKeys = x; val a13: setAllowUsingExpiredKeys = x; val a14: setAvailableAuthenticationKeys = x; val a15: setReaderEphemeralPublicKey = x; val a16: storeStaticAuthenticationData = x; val a17: personalize = x; val a18: getCredentialData = x; val a19: getEphemeralKeyPair = x; val a20: setSessionTranscript = x; val a21: addAccessControlProfile = x; val a22: putEntry = x; val a23: setReaderCertificate = x; val a24: setUserAuthenticationRequired = x; val a25: setUserAuthenticationTimeout = x; val a26: getReaderCertificate = x; val a27: isUserAuthenticationRequired = x; val a28: getUserAuthenticationTimeout = x; val a29: getUserAuthenticationTimeoutMillis = x; val a30: setRequestMessage = x; val a31: setReaderSignature = x; val a32: setDeviceSignedEntriesToRequest = x; val a33: setIssuerSignedEntriesToRequest = x; val a34: setIncrementUseCount = x; val a35: getRequestMessage = x; val a36: getReaderSignature = x; val a37: getDeviceSignedEntriesToRequest = x; val a38: getIssuerSignedEntriesToRequest = x; val a39: isIncrementUseCount = x; val a40: getDeviceMac = x; val a41: getDeviceNameSpaces = x; val a42: getDeviceSignature = x; val a43: getDeviceSignedEntries = x; val a44: getIssuerSignedEntries = x; val a45: getStaticAuthenticationData = x; val a46: getAuthenticatedData = x; val a47: getEntry = x; val a48: getEntryNames = x; val a49: getNamespaces = x; val a50: getRetrievedEntryNames = x; val a51: getStatus = x; val a52: getExpirationDate = x; val a53: getUsageCount = x; val a54: getId = x; val a55: STATUS_OK = x; val a56: STATUS_NO_SUCH_ENTRY = x; val a57: STATUS_NOT_REQUESTED = x; val a58: STATUS_NOT_IN_REQUEST_MESSAGE = x; val a59: STATUS_USER_AUTHENTICATION_FAILED = x; val a60: STATUS_READER_AUTHENTICATION_FAILED = x; val a61: STATUS_NO_ACCESS_CONTROL_PROFILES = x; val a62: RegistryManager = x; val a63: OpenId4VpRegistry = x; val a64: SdJwtEntry = x; val a65: MdocEntry = x; val a66: RegisterCreationOptionsRequest = x; val a67: PendingIntentHandler = x; val a68: CallingAppInfo = x; val a69: ProviderGetCredentialRequest = x; val a70: ProviderCreateCredentialRequest = x; val a71: getInstance = x; val a72: delete = x; val a73: update = x; val a74: build = x; val a75: credential = x; val a76: identity = x; val a77: android = x; val a78: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: IdentityCredentialStore = x; val a1: PresentationSession = x; val a2: DigitalCredential = x; val a3: createEphemeralKeyPair = x; val a4: decryptMessageFromReader = x; val a5: encryptMessageToReader = x; val a6: getAuthKeysNeedingCertification = x; val a7: getAuthenticationDataUsageCount = x; val a8: getAuthenticationKeyMetadata = x; val a9: getCredentialKeyCertificateChain = x; val a10: getEntries = x; val a11: proveOwnership = x; val a12: setAllowUsingExhaustedKeys = x; val a13: setAllowUsingExpiredKeys = x; val a14: setAvailableAuthenticationKeys = x; val a15: setReaderEphemeralPublicKey = x; val a16: storeStaticAuthenticationData = x; val a17: personalize = x; val a18: getCredentialData = x; val a19: getEphemeralKeyPair = x; val a20: setSessionTranscript = x; val a21: addAccessControlProfile = x; val a22: putEntry = x; val a23: setReaderCertificate = x; val a24: setUserAuthenticationRequired = x; val a25: setUserAuthenticationTimeout = x; val a26: getReaderCertificate = x; val a27: isUserAuthenticationRequired = x; val a28: getUserAuthenticationTimeout = x; val a29: getUserAuthenticationTimeoutMillis = x; val a30: setRequestMessage = x; val a31: setReaderSignature = x; val a32: setDeviceSignedEntriesToRequest = x; val a33: setIssuerSignedEntriesToRequest = x; val a34: setIncrementUseCount = x; val a35: getRequestMessage = x; val a36: getReaderSignature = x; val a37: getDeviceSignedEntriesToRequest = x; val a38: getIssuerSignedEntriesToRequest = x; val a39: isIncrementUseCount = x; val a40: getDeviceMac = x; val a41: getDeviceNameSpaces = x; val a42: getDeviceSignature = x; val a43: getDeviceSignedEntries = x; val a44: getIssuerSignedEntries = x; val a45: getStaticAuthenticationData = x; val a46: getAuthenticatedData = x; val a47: getEntry = x; val a48: getEntryNames = x; val a49: getNamespaces = x; val a50: getRetrievedEntryNames = x; val a51: getStatus = x; val a52: getExpirationDate = x; val a53: getUsageCount = x; val a54: getId = x; val a55: STATUS_OK = x; val a56: STATUS_NO_SUCH_ENTRY = x; val a57: STATUS_NOT_REQUESTED = x; val a58: STATUS_NOT_IN_REQUEST_MESSAGE = x; val a59: STATUS_USER_AUTHENTICATION_FAILED = x; val a60: STATUS_READER_AUTHENTICATION_FAILED = x; val a61: STATUS_NO_ACCESS_CONTROL_PROFILES = x; val a62: RegistryManager = x; val a63: OpenId4VpRegistry = x; val a64: SdJwtEntry = x; val a65: MdocEntry = x; val a66: RegisterCreationOptionsRequest = x; val a67: PendingIntentHandler = x; val a68: CallingAppInfo = x; val a69: ProviderGetCredentialRequest = x; val a70: ProviderCreateCredentialRequest = x; val a71: getInstance = x; val a72: delete = x; val a73: update = x; val a74: build = x; val a75: credential = x; val a76: identity = x; val a77: android = x; val a78: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("IdentityCredentialStore", "null", "IdentityCredential", "null", "WritableIdentityCredential", "null", "PresentationSession", "null", "AccessControlProfile", "null", "AccessControlProfileId", "null", "AuthenticationKeyMetadata", "null", "CredentialDataRequest", "null", "CredentialDataResult", "null", "PersonalizationData", "null", "ResultData", "null", "Entries", "null", "AlreadyPersonalizedException", "null", "CipherSuiteNotSupportedException", "null", "DocTypeNotSupportedException", "null", "EphemeralPublicKeyNotFoundException", "null", "IdentityCredentialException", "null", "InvalidReaderSignatureException", "null", "InvalidRequestMessageException", "null", "MessageDecryptionException", "null", "NoAuthenticationKeyAvailableException", "null", "SessionTranscriptMismatchException", "null", "UnknownAuthenticationKeyException", "null", "CredentialManager", "null", "DigitalCredential", "null", "GetDigitalCredentialOption", "null", "CreateDigitalCredentialRequest", "null", "CreateDigitalCredentialResponse", "null", "ExperimentalDigitalCredentialApi", "null", "BindingTokenOptions", "null", "null", "createCredential", "null", "createPresentationSession", "null", "deleteCredentialByName", "null", "getCredentialByName", "null", "getDirectAccessInstance", "null", "getSupportedDocTypes", "null", "CIPHERSUITE_ECDHE_HKDF_ECDSA_WITH_AES_256_GCM_SHA256", "null", "FEATURE_IDENTITY_CREDENTIAL_HARDWARE", "null", "FEATURE_IDENTITY_CREDENTIAL_HARDWARE_DIRECT_ACCESS", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("IdentityCredentialStore a0 = null; IdentityCredential a1 = null; WritableIdentityCredential a2 = null; PresentationSession a3 = null; AccessControlProfile a4 = null; AccessControlProfileId a5 = null; AuthenticationKeyMetadata a6 = null; CredentialDataRequest a7 = null; CredentialDataResult a8 = null; PersonalizationData a9 = null; ResultData a10 = null; Entries a11 = null; AlreadyPersonalizedException a12 = null; CipherSuiteNotSupportedException a13 = null; DocTypeNotSupportedException a14 = null; EphemeralPublicKeyNotFoundException a15 = null; IdentityCredentialException a16 = null; InvalidReaderSignatureException a17 = null; InvalidRequestMessageException a18 = null; MessageDecryptionException a19 = null; NoAuthenticationKeyAvailableException a20 = null; SessionTranscriptMismatchException a21 = null; UnknownAuthenticationKeyException a22 = null; CredentialManager a23 = null; DigitalCredential a24 = null; GetDigitalCredentialOption a25 = null; CreateDigitalCredentialRequest a26 = null; CreateDigitalCredentialResponse a27 = null; ExperimentalDigitalCredentialApi a28 = null; BindingTokenOptions a29 = null; DigitalCredentialOption a30 = null; createCredential a31 = null; createPresentationSession a32 = null; deleteCredentialByName a33 = null; getCredentialByName a34 = null; getDirectAccessInstance a35 = null; getSupportedDocTypes a36 = null; CIPHERSUITE_ECDHE_HKDF_ECDSA_WITH_AES_256_GCM_SHA256 a37 = null; FEATURE_IDENTITY_CREDENTIAL_HARDWARE a38 = null; FEATURE_IDENTITY_CREDENTIAL_HARDWARE_DIRECT_ACCESS a39 = null; credential a40 = null; identity a41 = null; android a42 = null; androidx a43 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("IdentityCredentialStore a0 = null; IdentityCredential a1 = null; WritableIdentityCredential a2 = null; PresentationSession a3 = null; AccessControlProfile a4 = null; AccessControlProfileId a5 = null; AuthenticationKeyMetadata a6 = null; CredentialDataRequest a7 = null; CredentialDataResult a8 = null; PersonalizationData a9 = null; ResultData a10 = null; Entries a11 = null; AlreadyPersonalizedException a12 = null; CipherSuiteNotSupportedException a13 = null; DocTypeNotSupportedException a14 = null; EphemeralPublicKeyNotFoundException a15 = null; IdentityCredentialException a16 = null; InvalidReaderSignatureException a17 = null; InvalidRequestMessageException a18 = null; MessageDecryptionException a19 = null; NoAuthenticationKeyAvailableException a20 = null; SessionTranscriptMismatchException a21 = null; UnknownAuthenticationKeyException a22 = null; CredentialManager a23 = null; DigitalCredential a24 = null; GetDigitalCredentialOption a25 = null; CreateDigitalCredentialRequest a26 = null; CreateDigitalCredentialResponse a27 = null; ExperimentalDigitalCredentialApi a28 = null; BindingTokenOptions a29 = null; DigitalCredentialOption a30 = null; createCredential a31 = null; createPresentationSession a32 = null; deleteCredentialByName a33 = null; getCredentialByName a34 = null; getDirectAccessInstance a35 = null; getSupportedDocTypes a36 = null; CIPHERSUITE_ECDHE_HKDF_ECDSA_WITH_AES_256_GCM_SHA256 a37 = null; FEATURE_IDENTITY_CREDENTIAL_HARDWARE a38 = null; FEATURE_IDENTITY_CREDENTIAL_HARDWARE_DIRECT_ACCESS a39 = null; credential a40 = null; identity a41 = null; android a42 = null; androidx a43 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("IdentityCredentialStore", "null", "PresentationSession", "null", "DigitalCredential", "null", "createEphemeralKeyPair", "null", "decryptMessageFromReader", "null", "encryptMessageToReader", "null", "getAuthKeysNeedingCertification", "null", "getAuthenticationDataUsageCount", "null", "getAuthenticationKeyMetadata", "null", "getCredentialKeyCertificateChain", "null", "getEntries", "null", "proveOwnership", "null", "setAllowUsingExhaustedKeys", "null", "setAllowUsingExpiredKeys", "null", "setAvailableAuthenticationKeys", "null", "setReaderEphemeralPublicKey", "null", "storeStaticAuthenticationData", "null", "personalize", "null", "getCredentialData", "null", "getEphemeralKeyPair", "null", "setSessionTranscript", "null", "addAccessControlProfile", "null", "putEntry", "null", "setReaderCertificate", "null", "setUserAuthenticationRequired", "null", "setUserAuthenticationTimeout", "null", "null", "null", "null", "null", "setRequestMessage", "null", "setReaderSignature", "null", "setDeviceSignedEntriesToRequest", "null", "setIssuerSignedEntriesToRequest", "null", "setIncrementUseCount", "null", "getRequestMessage", "null", "getReaderSignature", "null", "getDeviceSignedEntriesToRequest", "null", "getIssuerSignedEntriesToRequest", "null", "isIncrementUseCount", "null", "getDeviceMac", "null", "getDeviceNameSpaces", "null", "getDeviceSignature", "null", "getDeviceSignedEntries", "null", "getIssuerSignedEntries", "null", "getStaticAuthenticationData", "null", "getAuthenticatedData", "null", "getEntry", "null", "getEntryNames", "null", "getNamespaces", "null", "getRetrievedEntryNames", "null", "getStatus", "null", "getExpirationDate", "null", "getUsageCount", "null", "null", "STATUS_OK", "null", "STATUS_NO_SUCH_ENTRY", "null", "STATUS_NOT_REQUESTED", "null", "STATUS_NOT_IN_REQUEST_MESSAGE", "null", "STATUS_USER_AUTHENTICATION_FAILED", "null", "STATUS_READER_AUTHENTICATION_FAILED", "null", "STATUS_NO_ACCESS_CONTROL_PROFILES", "null", "RegistryManager", "null", "OpenId4VpRegistry", "null", "SdJwtEntry", "null", "MdocEntry", "null", "RegisterCreationOptionsRequest", "null", "PendingIntentHandler", "null", "CallingAppInfo", "null", "ProviderGetCredentialRequest", "null", "ProviderCreateCredentialRequest", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("IdentityCredentialStore a0 = null; PresentationSession a1 = null; DigitalCredential a2 = null; createEphemeralKeyPair a3 = null; decryptMessageFromReader a4 = null; encryptMessageToReader a5 = null; getAuthKeysNeedingCertification a6 = null; getAuthenticationDataUsageCount a7 = null; getAuthenticationKeyMetadata a8 = null; getCredentialKeyCertificateChain a9 = null; getEntries a10 = null; proveOwnership a11 = null; setAllowUsingExhaustedKeys a12 = null; setAllowUsingExpiredKeys a13 = null; setAvailableAuthenticationKeys a14 = null; setReaderEphemeralPublicKey a15 = null; storeStaticAuthenticationData a16 = null; personalize a17 = null; getCredentialData a18 = null; getEphemeralKeyPair a19 = null; setSessionTranscript a20 = null; addAccessControlProfile a21 = null; putEntry a22 = null; setReaderCertificate a23 = null; setUserAuthenticationRequired a24 = null; setUserAuthenticationTimeout a25 = null; getReaderCertificate a26 = null; isUserAuthenticationRequired a27 = null; getUserAuthenticationTimeout a28 = null; getUserAuthenticationTimeoutMillis a29 = null; setRequestMessage a30 = null; setReaderSignature a31 = null; setDeviceSignedEntriesToRequest a32 = null; setIssuerSignedEntriesToRequest a33 = null; setIncrementUseCount a34 = null; getRequestMessage a35 = null; getReaderSignature a36 = null; getDeviceSignedEntriesToRequest a37 = null; getIssuerSignedEntriesToRequest a38 = null; isIncrementUseCount a39 = null; getDeviceMac a40 = null; getDeviceNameSpaces a41 = null; getDeviceSignature a42 = null; getDeviceSignedEntries a43 = null; getIssuerSignedEntries a44 = null; getStaticAuthenticationData a45 = null; getAuthenticatedData a46 = null; getEntry a47 = null; getEntryNames a48 = null; getNamespaces a49 = null; getRetrievedEntryNames a50 = null; getStatus a51 = null; getExpirationDate a52 = null; getUsageCount a53 = null; getId a54 = null; STATUS_OK a55 = null; STATUS_NO_SUCH_ENTRY a56 = null; STATUS_NOT_REQUESTED a57 = null; STATUS_NOT_IN_REQUEST_MESSAGE a58 = null; STATUS_USER_AUTHENTICATION_FAILED a59 = null; STATUS_READER_AUTHENTICATION_FAILED a60 = null; STATUS_NO_ACCESS_CONTROL_PROFILES a61 = null; RegistryManager a62 = null; OpenId4VpRegistry a63 = null; SdJwtEntry a64 = null; MdocEntry a65 = null; RegisterCreationOptionsRequest a66 = null; PendingIntentHandler a67 = null; CallingAppInfo a68 = null; ProviderGetCredentialRequest a69 = null; ProviderCreateCredentialRequest a70 = null; getInstance a71 = null; delete a72 = null; update a73 = null; build a74 = null; credential a75 = null; identity a76 = null; android a77 = null; androidx a78 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("IdentityCredentialStore a0 = null; PresentationSession a1 = null; DigitalCredential a2 = null; createEphemeralKeyPair a3 = null; decryptMessageFromReader a4 = null; encryptMessageToReader a5 = null; getAuthKeysNeedingCertification a6 = null; getAuthenticationDataUsageCount a7 = null; getAuthenticationKeyMetadata a8 = null; getCredentialKeyCertificateChain a9 = null; getEntries a10 = null; proveOwnership a11 = null; setAllowUsingExhaustedKeys a12 = null; setAllowUsingExpiredKeys a13 = null; setAvailableAuthenticationKeys a14 = null; setReaderEphemeralPublicKey a15 = null; storeStaticAuthenticationData a16 = null; personalize a17 = null; getCredentialData a18 = null; getEphemeralKeyPair a19 = null; setSessionTranscript a20 = null; addAccessControlProfile a21 = null; putEntry a22 = null; setReaderCertificate a23 = null; setUserAuthenticationRequired a24 = null; setUserAuthenticationTimeout a25 = null; getReaderCertificate a26 = null; isUserAuthenticationRequired a27 = null; getUserAuthenticationTimeout a28 = null; getUserAuthenticationTimeoutMillis a29 = null; setRequestMessage a30 = null; setReaderSignature a31 = null; setDeviceSignedEntriesToRequest a32 = null; setIssuerSignedEntriesToRequest a33 = null; setIncrementUseCount a34 = null; getRequestMessage a35 = null; getReaderSignature a36 = null; getDeviceSignedEntriesToRequest a37 = null; getIssuerSignedEntriesToRequest a38 = null; isIncrementUseCount a39 = null; getDeviceMac a40 = null; getDeviceNameSpaces a41 = null; getDeviceSignature a42 = null; getDeviceSignedEntries a43 = null; getIssuerSignedEntries a44 = null; getStaticAuthenticationData a45 = null; getAuthenticatedData a46 = null; getEntry a47 = null; getEntryNames a48 = null; getNamespaces a49 = null; getRetrievedEntryNames a50 = null; getStatus a51 = null; getExpirationDate a52 = null; getUsageCount a53 = null; getId a54 = null; STATUS_OK a55 = null; STATUS_NO_SUCH_ENTRY a56 = null; STATUS_NOT_REQUESTED a57 = null; STATUS_NOT_IN_REQUEST_MESSAGE a58 = null; STATUS_USER_AUTHENTICATION_FAILED a59 = null; STATUS_READER_AUTHENTICATION_FAILED a60 = null; STATUS_NO_ACCESS_CONTROL_PROFILES a61 = null; RegistryManager a62 = null; OpenId4VpRegistry a63 = null; SdJwtEntry a64 = null; MdocEntry a65 = null; RegisterCreationOptionsRequest a66 = null; PendingIntentHandler a67 = null; CallingAppInfo a68 = null; ProviderGetCredentialRequest a69 = null; ProviderCreateCredentialRequest a70 = null; getInstance a71 = null; delete a72 = null; update a73 = null; build a74 = null; credential a75 = null; identity a76 = null; android a77 = null; androidx a78 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "IdentityCredentialStore", "null", "val", "IdentityCredential", "null", "val", "WritableIdentityCredential", "null", "val", "PresentationSession", "null", "val", "AccessControlProfile", "null", "val", "AccessControlProfileId", "null", "val", "AuthenticationKeyMetadata", "null", "val", "CredentialDataRequest", "null", "val", "CredentialDataResult", "null", "val", "PersonalizationData", "null", "val", "ResultData", "null", "val", "Entries", "null", "val", "AlreadyPersonalizedException", "null", "val", "CipherSuiteNotSupportedException", "null", "val", "DocTypeNotSupportedException", "null", "val", "EphemeralPublicKeyNotFoundException", "null", "val", "IdentityCredentialException", "null", "val", "InvalidReaderSignatureException", "null", "val", "InvalidRequestMessageException", "null", "val", "MessageDecryptionException", "null", "val", "NoAuthenticationKeyAvailableException", "null", "val", "SessionTranscriptMismatchException", "null", "val", "UnknownAuthenticationKeyException", "null", "val", "CredentialManager", "null", "val", "DigitalCredential", "null", "val", "GetDigitalCredentialOption", "null", "val", "CreateDigitalCredentialRequest", "null", "val", "CreateDigitalCredentialResponse", "null", "val", "ExperimentalDigitalCredentialApi", "null", "val", "BindingTokenOptions", "null", "val", "null", "val", "createCredential", "null", "val", "createPresentationSession", "null", "val", "deleteCredentialByName", "null", "val", "getCredentialByName", "null", "val", "getDirectAccessInstance", "null", "val", "getSupportedDocTypes", "null", "val", "CIPHERSUITE_ECDHE_HKDF_ECDSA_WITH_AES_256_GCM_SHA256", "null", "val", "FEATURE_IDENTITY_CREDENTIAL_HARDWARE", "null", "val", "FEATURE_IDENTITY_CREDENTIAL_HARDWARE_DIRECT_ACCESS", "null", "val", "null", "val", "identity", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: IdentityCredentialStore = null; val a1: IdentityCredential = null; val a2: WritableIdentityCredential = null; val a3: PresentationSession = null; val a4: AccessControlProfile = null; val a5: AccessControlProfileId = null; val a6: AuthenticationKeyMetadata = null; val a7: CredentialDataRequest = null; val a8: CredentialDataResult = null; val a9: PersonalizationData = null; val a10: ResultData = null; val a11: Entries = null; val a12: AlreadyPersonalizedException = null; val a13: CipherSuiteNotSupportedException = null; val a14: DocTypeNotSupportedException = null; val a15: EphemeralPublicKeyNotFoundException = null; val a16: IdentityCredentialException = null; val a17: InvalidReaderSignatureException = null; val a18: InvalidRequestMessageException = null; val a19: MessageDecryptionException = null; val a20: NoAuthenticationKeyAvailableException = null; val a21: SessionTranscriptMismatchException = null; val a22: UnknownAuthenticationKeyException = null; val a23: CredentialManager = null; val a24: DigitalCredential = null; val a25: GetDigitalCredentialOption = null; val a26: CreateDigitalCredentialRequest = null; val a27: CreateDigitalCredentialResponse = null; val a28: ExperimentalDigitalCredentialApi = null; val a29: BindingTokenOptions = null; val a30: DigitalCredentialOption = null; val a31: createCredential = null; val a32: createPresentationSession = null; val a33: deleteCredentialByName = null; val a34: getCredentialByName = null; val a35: getDirectAccessInstance = null; val a36: getSupportedDocTypes = null; val a37: CIPHERSUITE_ECDHE_HKDF_ECDSA_WITH_AES_256_GCM_SHA256 = null; val a38: FEATURE_IDENTITY_CREDENTIAL_HARDWARE = null; val a39: FEATURE_IDENTITY_CREDENTIAL_HARDWARE_DIRECT_ACCESS = null; val a40: credential = null; val a41: identity = null; val a42: android = null; val a43: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: IdentityCredentialStore = null; val a1: IdentityCredential = null; val a2: WritableIdentityCredential = null; val a3: PresentationSession = null; val a4: AccessControlProfile = null; val a5: AccessControlProfileId = null; val a6: AuthenticationKeyMetadata = null; val a7: CredentialDataRequest = null; val a8: CredentialDataResult = null; val a9: PersonalizationData = null; val a10: ResultData = null; val a11: Entries = null; val a12: AlreadyPersonalizedException = null; val a13: CipherSuiteNotSupportedException = null; val a14: DocTypeNotSupportedException = null; val a15: EphemeralPublicKeyNotFoundException = null; val a16: IdentityCredentialException = null; val a17: InvalidReaderSignatureException = null; val a18: InvalidRequestMessageException = null; val a19: MessageDecryptionException = null; val a20: NoAuthenticationKeyAvailableException = null; val a21: SessionTranscriptMismatchException = null; val a22: UnknownAuthenticationKeyException = null; val a23: CredentialManager = null; val a24: DigitalCredential = null; val a25: GetDigitalCredentialOption = null; val a26: CreateDigitalCredentialRequest = null; val a27: CreateDigitalCredentialResponse = null; val a28: ExperimentalDigitalCredentialApi = null; val a29: BindingTokenOptions = null; val a30: DigitalCredentialOption = null; val a31: createCredential = null; val a32: createPresentationSession = null; val a33: deleteCredentialByName = null; val a34: getCredentialByName = null; val a35: getDirectAccessInstance = null; val a36: getSupportedDocTypes = null; val a37: CIPHERSUITE_ECDHE_HKDF_ECDSA_WITH_AES_256_GCM_SHA256 = null; val a38: FEATURE_IDENTITY_CREDENTIAL_HARDWARE = null; val a39: FEATURE_IDENTITY_CREDENTIAL_HARDWARE_DIRECT_ACCESS = null; val a40: credential = null; val a41: identity = null; val a42: android = null; val a43: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "IdentityCredentialStore", "null", "val", "PresentationSession", "null", "val", "DigitalCredential", "null", "val", "createEphemeralKeyPair", "null", "val", "decryptMessageFromReader", "null", "val", "encryptMessageToReader", "null", "val", "getAuthKeysNeedingCertification", "null", "val", "getAuthenticationDataUsageCount", "null", "val", "getAuthenticationKeyMetadata", "null", "val", "getCredentialKeyCertificateChain", "null", "val", "getEntries", "null", "val", "proveOwnership", "null", "val", "setAllowUsingExhaustedKeys", "null", "val", "setAllowUsingExpiredKeys", "null", "val", "setAvailableAuthenticationKeys", "null", "val", "setReaderEphemeralPublicKey", "null", "val", "storeStaticAuthenticationData", "null", "val", "personalize", "null", "val", "getCredentialData", "null", "val", "getEphemeralKeyPair", "null", "val", "setSessionTranscript", "null", "val", "addAccessControlProfile", "null", "val", "putEntry", "null", "val", "setReaderCertificate", "null", "val", "setUserAuthenticationRequired", "null", "val", "setUserAuthenticationTimeout", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "setRequestMessage", "null", "val", "setReaderSignature", "null", "val", "setDeviceSignedEntriesToRequest", "null", "val", "setIssuerSignedEntriesToRequest", "null", "val", "setIncrementUseCount", "null", "val", "getRequestMessage", "null", "val", "getReaderSignature", "null", "val", "getDeviceSignedEntriesToRequest", "null", "val", "getIssuerSignedEntriesToRequest", "null", "val", "isIncrementUseCount", "null", "val", "getDeviceMac", "null", "val", "getDeviceNameSpaces", "null", "val", "getDeviceSignature", "null", "val", "getDeviceSignedEntries", "null", "val", "getIssuerSignedEntries", "null", "val", "getStaticAuthenticationData", "null", "val", "getAuthenticatedData", "null", "val", "getEntry", "null", "val", "getEntryNames", "null", "val", "getNamespaces", "null", "val", "getRetrievedEntryNames", "null", "val", "getStatus", "null", "val", "getExpirationDate", "null", "val", "getUsageCount", "null", "val", "null", "val", "STATUS_OK", "null", "val", "STATUS_NO_SUCH_ENTRY", "null", "val", "STATUS_NOT_REQUESTED", "null", "val", "STATUS_NOT_IN_REQUEST_MESSAGE", "null", "val", "STATUS_USER_AUTHENTICATION_FAILED", "null", "val", "STATUS_READER_AUTHENTICATION_FAILED", "null", "val", "STATUS_NO_ACCESS_CONTROL_PROFILES", "null", "val", "RegistryManager", "null", "val", "OpenId4VpRegistry", "null", "val", "SdJwtEntry", "null", "val", "MdocEntry", "null", "val", "RegisterCreationOptionsRequest", "null", "val", "PendingIntentHandler", "null", "val", "CallingAppInfo", "null", "val", "ProviderGetCredentialRequest", "null", "val", "ProviderCreateCredentialRequest", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "identity", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: IdentityCredentialStore = null; val a1: PresentationSession = null; val a2: DigitalCredential = null; val a3: createEphemeralKeyPair = null; val a4: decryptMessageFromReader = null; val a5: encryptMessageToReader = null; val a6: getAuthKeysNeedingCertification = null; val a7: getAuthenticationDataUsageCount = null; val a8: getAuthenticationKeyMetadata = null; val a9: getCredentialKeyCertificateChain = null; val a10: getEntries = null; val a11: proveOwnership = null; val a12: setAllowUsingExhaustedKeys = null; val a13: setAllowUsingExpiredKeys = null; val a14: setAvailableAuthenticationKeys = null; val a15: setReaderEphemeralPublicKey = null; val a16: storeStaticAuthenticationData = null; val a17: personalize = null; val a18: getCredentialData = null; val a19: getEphemeralKeyPair = null; val a20: setSessionTranscript = null; val a21: addAccessControlProfile = null; val a22: putEntry = null; val a23: setReaderCertificate = null; val a24: setUserAuthenticationRequired = null; val a25: setUserAuthenticationTimeout = null; val a26: getReaderCertificate = null; val a27: isUserAuthenticationRequired = null; val a28: getUserAuthenticationTimeout = null; val a29: getUserAuthenticationTimeoutMillis = null; val a30: setRequestMessage = null; val a31: setReaderSignature = null; val a32: setDeviceSignedEntriesToRequest = null; val a33: setIssuerSignedEntriesToRequest = null; val a34: setIncrementUseCount = null; val a35: getRequestMessage = null; val a36: getReaderSignature = null; val a37: getDeviceSignedEntriesToRequest = null; val a38: getIssuerSignedEntriesToRequest = null; val a39: isIncrementUseCount = null; val a40: getDeviceMac = null; val a41: getDeviceNameSpaces = null; val a42: getDeviceSignature = null; val a43: getDeviceSignedEntries = null; val a44: getIssuerSignedEntries = null; val a45: getStaticAuthenticationData = null; val a46: getAuthenticatedData = null; val a47: getEntry = null; val a48: getEntryNames = null; val a49: getNamespaces = null; val a50: getRetrievedEntryNames = null; val a51: getStatus = null; val a52: getExpirationDate = null; val a53: getUsageCount = null; val a54: getId = null; val a55: STATUS_OK = null; val a56: STATUS_NO_SUCH_ENTRY = null; val a57: STATUS_NOT_REQUESTED = null; val a58: STATUS_NOT_IN_REQUEST_MESSAGE = null; val a59: STATUS_USER_AUTHENTICATION_FAILED = null; val a60: STATUS_READER_AUTHENTICATION_FAILED = null; val a61: STATUS_NO_ACCESS_CONTROL_PROFILES = null; val a62: RegistryManager = null; val a63: OpenId4VpRegistry = null; val a64: SdJwtEntry = null; val a65: MdocEntry = null; val a66: RegisterCreationOptionsRequest = null; val a67: PendingIntentHandler = null; val a68: CallingAppInfo = null; val a69: ProviderGetCredentialRequest = null; val a70: ProviderCreateCredentialRequest = null; val a71: getInstance = null; val a72: delete = null; val a73: update = null; val a74: build = null; val a75: credential = null; val a76: identity = null; val a77: android = null; val a78: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: IdentityCredentialStore = null; val a1: PresentationSession = null; val a2: DigitalCredential = null; val a3: createEphemeralKeyPair = null; val a4: decryptMessageFromReader = null; val a5: encryptMessageToReader = null; val a6: getAuthKeysNeedingCertification = null; val a7: getAuthenticationDataUsageCount = null; val a8: getAuthenticationKeyMetadata = null; val a9: getCredentialKeyCertificateChain = null; val a10: getEntries = null; val a11: proveOwnership = null; val a12: setAllowUsingExhaustedKeys = null; val a13: setAllowUsingExpiredKeys = null; val a14: setAvailableAuthenticationKeys = null; val a15: setReaderEphemeralPublicKey = null; val a16: storeStaticAuthenticationData = null; val a17: personalize = null; val a18: getCredentialData = null; val a19: getEphemeralKeyPair = null; val a20: setSessionTranscript = null; val a21: addAccessControlProfile = null; val a22: putEntry = null; val a23: setReaderCertificate = null; val a24: setUserAuthenticationRequired = null; val a25: setUserAuthenticationTimeout = null; val a26: getReaderCertificate = null; val a27: isUserAuthenticationRequired = null; val a28: getUserAuthenticationTimeout = null; val a29: getUserAuthenticationTimeoutMillis = null; val a30: setRequestMessage = null; val a31: setReaderSignature = null; val a32: setDeviceSignedEntriesToRequest = null; val a33: setIssuerSignedEntriesToRequest = null; val a34: setIncrementUseCount = null; val a35: getRequestMessage = null; val a36: getReaderSignature = null; val a37: getDeviceSignedEntriesToRequest = null; val a38: getIssuerSignedEntriesToRequest = null; val a39: isIncrementUseCount = null; val a40: getDeviceMac = null; val a41: getDeviceNameSpaces = null; val a42: getDeviceSignature = null; val a43: getDeviceSignedEntries = null; val a44: getIssuerSignedEntries = null; val a45: getStaticAuthenticationData = null; val a46: getAuthenticatedData = null; val a47: getEntry = null; val a48: getEntryNames = null; val a49: getNamespaces = null; val a50: getRetrievedEntryNames = null; val a51: getStatus = null; val a52: getExpirationDate = null; val a53: getUsageCount = null; val a54: getId = null; val a55: STATUS_OK = null; val a56: STATUS_NO_SUCH_ENTRY = null; val a57: STATUS_NOT_REQUESTED = null; val a58: STATUS_NOT_IN_REQUEST_MESSAGE = null; val a59: STATUS_USER_AUTHENTICATION_FAILED = null; val a60: STATUS_READER_AUTHENTICATION_FAILED = null; val a61: STATUS_NO_ACCESS_CONTROL_PROFILES = null; val a62: RegistryManager = null; val a63: OpenId4VpRegistry = null; val a64: SdJwtEntry = null; val a65: MdocEntry = null; val a66: RegisterCreationOptionsRequest = null; val a67: PendingIntentHandler = null; val a68: CallingAppInfo = null; val a69: ProviderGetCredentialRequest = null; val a70: ProviderCreateCredentialRequest = null; val a71: getInstance = null; val a72: delete = null; val a73: update = null; val a74: build = null; val a75: credential = null; val a76: identity = null; val a77: android = null; val a78: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun identity385JsSwiftGroovyObjc() {
        // v0.1.385 identity audit: JS DigitalCredential dyes as before and IdentityCredentialStore stays plain, Swift IdentityDocumentProviderRegistrationStore stays plain, Groovy IdentityCredentialStore dyes, ObjC IdentityCredentialStore stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "DigitalCredential", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = DigitalCredential; const a1 = DigitalCredentialPresentationProtocol; const a2 = userAgentAllowsProtocol; const a3 = IdentityCredentialStore; const a4 = PresentationSession; const a5 = credential; const a6 = identity; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = DigitalCredential; const a1 = DigitalCredentialPresentationProtocol; const a2 = userAgentAllowsProtocol; const a3 = IdentityCredentialStore; const a4 = PresentationSession; const a5 = credential; const a6 = identity; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "DigitalCredential", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = DigitalCredential; const a1 = DigitalCredentialPresentationProtocol; const a2 = userAgentAllowsProtocol; const a3 = IdentityCredentialStore; const a4 = PresentationSession; const a5 = credential; const a6 = identity; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = DigitalCredential; const a1 = DigitalCredentialPresentationProtocol; const a2 = userAgentAllowsProtocol; const a3 = IdentityCredentialStore; const a4 = PresentationSession; const a5 = credential; const a6 = identity; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "DigitalCredential", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: DigitalCredential = x; let a1: DigitalCredentialPresentationProtocol = x; let a2: userAgentAllowsProtocol = x; let a3: IdentityCredentialStore = x; let a4: PresentationSession = x; let a5: credential = x; let a6: identity = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: DigitalCredential = x; let a1: DigitalCredentialPresentationProtocol = x; let a2: userAgentAllowsProtocol = x; let a3: IdentityCredentialStore = x; let a4: PresentationSession = x; let a5: credential = x; let a6: identity = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "DigitalCredential", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: DigitalCredential = x; let a1: DigitalCredentialPresentationProtocol = x; let a2: userAgentAllowsProtocol = x; let a3: IdentityCredentialStore = x; let a4: PresentationSession = x; let a5: credential = x; let a6: identity = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: DigitalCredential = x; let a1: DigitalCredentialPresentationProtocol = x; let a2: userAgentAllowsProtocol = x; let a3: IdentityCredentialStore = x; let a4: PresentationSession = x; let a5: credential = x; let a6: identity = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: IdentityDocumentProviderRegistrationStore = x; var a1: MobileDocumentRegistration = x; var a2: IdentityDocumentProvider = x; var a3: IdentityDocumentRequestScene = x; var a4: ISO18013MobileDocumentRequestScene = x; var a5: ISO18013MobileDocumentRequestContext = x; var a6: ISO18013MobileDocumentRawRequestScene = x; var a7: OpenID4VPRawRequestScene = x; var a8: IdentityDocumentWebPresentmentController = x; var a9: addRegistration = x; var a10: IdentityCredentialStore = x; var a11: credential = x; var a12: identity = x; var a13: identitydocumentservices = x; var a14: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: IdentityDocumentProviderRegistrationStore = x; var a1: MobileDocumentRegistration = x; var a2: IdentityDocumentProvider = x; var a3: IdentityDocumentRequestScene = x; var a4: ISO18013MobileDocumentRequestScene = x; var a5: ISO18013MobileDocumentRequestContext = x; var a6: ISO18013MobileDocumentRawRequestScene = x; var a7: OpenID4VPRawRequestScene = x; var a8: IdentityDocumentWebPresentmentController = x; var a9: addRegistration = x; var a10: IdentityCredentialStore = x; var a11: credential = x; var a12: identity = x; var a13: identitydocumentservices = x; var a14: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: IdentityDocumentProviderRegistrationStore = x; var a1: MobileDocumentRegistration = x; var a2: IdentityDocumentProvider = x; var a3: IdentityDocumentRequestScene = x; var a4: ISO18013MobileDocumentRequestScene = x; var a5: ISO18013MobileDocumentRequestContext = x; var a6: ISO18013MobileDocumentRawRequestScene = x; var a7: OpenID4VPRawRequestScene = x; var a8: IdentityDocumentWebPresentmentController = x; var a9: addRegistration = x; var a10: IdentityCredentialStore = x; var a11: credential = x; var a12: identity = x; var a13: identitydocumentservices = x; var a14: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: IdentityDocumentProviderRegistrationStore = x; var a1: MobileDocumentRegistration = x; var a2: IdentityDocumentProvider = x; var a3: IdentityDocumentRequestScene = x; var a4: ISO18013MobileDocumentRequestScene = x; var a5: ISO18013MobileDocumentRequestContext = x; var a6: ISO18013MobileDocumentRawRequestScene = x; var a7: OpenID4VPRawRequestScene = x; var a8: IdentityDocumentWebPresentmentController = x; var a9: addRegistration = x; var a10: IdentityCredentialStore = x; var a11: credential = x; var a12: identity = x; var a13: identitydocumentservices = x; var a14: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("IdentityCredentialStore", "null", "IdentityCredential", "null", "WritableIdentityCredential", "null", "PresentationSession", "null", "AccessControlProfile", "null", "AccessControlProfileId", "null", "AuthenticationKeyMetadata", "null", "CredentialDataRequest", "null", "CredentialDataResult", "null", "PersonalizationData", "null", "ResultData", "null", "Entries", "null", "AlreadyPersonalizedException", "null", "CipherSuiteNotSupportedException", "null", "DocTypeNotSupportedException", "null", "EphemeralPublicKeyNotFoundException", "null", "IdentityCredentialException", "null", "InvalidReaderSignatureException", "null", "InvalidRequestMessageException", "null", "MessageDecryptionException", "null", "NoAuthenticationKeyAvailableException", "null", "SessionTranscriptMismatchException", "null", "UnknownAuthenticationKeyException", "null", "CredentialManager", "null", "DigitalCredential", "null", "GetDigitalCredentialOption", "null", "CreateDigitalCredentialRequest", "null", "CreateDigitalCredentialResponse", "null", "ExperimentalDigitalCredentialApi", "null", "BindingTokenOptions", "null", "null", "createCredential", "null", "createPresentationSession", "null", "deleteCredentialByName", "null", "getCredentialByName", "null", "getDirectAccessInstance", "null", "getSupportedDocTypes", "null", "CIPHERSUITE_ECDHE_HKDF_ECDSA_WITH_AES_256_GCM_SHA256", "null", "FEATURE_IDENTITY_CREDENTIAL_HARDWARE", "null", "FEATURE_IDENTITY_CREDENTIAL_HARDWARE_DIRECT_ACCESS", "null", "null", "null", "null", "null", "def", "true"),
            keywords("IdentityCredentialStore a0 = null; IdentityCredential a1 = null; WritableIdentityCredential a2 = null; PresentationSession a3 = null; AccessControlProfile a4 = null; AccessControlProfileId a5 = null; AuthenticationKeyMetadata a6 = null; CredentialDataRequest a7 = null; CredentialDataResult a8 = null; PersonalizationData a9 = null; ResultData a10 = null; Entries a11 = null; AlreadyPersonalizedException a12 = null; CipherSuiteNotSupportedException a13 = null; DocTypeNotSupportedException a14 = null; EphemeralPublicKeyNotFoundException a15 = null; IdentityCredentialException a16 = null; InvalidReaderSignatureException a17 = null; InvalidRequestMessageException a18 = null; MessageDecryptionException a19 = null; NoAuthenticationKeyAvailableException a20 = null; SessionTranscriptMismatchException a21 = null; UnknownAuthenticationKeyException a22 = null; CredentialManager a23 = null; DigitalCredential a24 = null; GetDigitalCredentialOption a25 = null; CreateDigitalCredentialRequest a26 = null; CreateDigitalCredentialResponse a27 = null; ExperimentalDigitalCredentialApi a28 = null; BindingTokenOptions a29 = null; DigitalCredentialOption a30 = null; createCredential a31 = null; createPresentationSession a32 = null; deleteCredentialByName a33 = null; getCredentialByName a34 = null; getDirectAccessInstance a35 = null; getSupportedDocTypes a36 = null; CIPHERSUITE_ECDHE_HKDF_ECDSA_WITH_AES_256_GCM_SHA256 a37 = null; FEATURE_IDENTITY_CREDENTIAL_HARDWARE a38 = null; FEATURE_IDENTITY_CREDENTIAL_HARDWARE_DIRECT_ACCESS a39 = null; credential a40 = null; identity a41 = null; android a42 = null; androidx a43 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("IdentityCredentialStore a0 = null; IdentityCredential a1 = null; WritableIdentityCredential a2 = null; PresentationSession a3 = null; AccessControlProfile a4 = null; AccessControlProfileId a5 = null; AuthenticationKeyMetadata a6 = null; CredentialDataRequest a7 = null; CredentialDataResult a8 = null; PersonalizationData a9 = null; ResultData a10 = null; Entries a11 = null; AlreadyPersonalizedException a12 = null; CipherSuiteNotSupportedException a13 = null; DocTypeNotSupportedException a14 = null; EphemeralPublicKeyNotFoundException a15 = null; IdentityCredentialException a16 = null; InvalidReaderSignatureException a17 = null; InvalidRequestMessageException a18 = null; MessageDecryptionException a19 = null; NoAuthenticationKeyAvailableException a20 = null; SessionTranscriptMismatchException a21 = null; UnknownAuthenticationKeyException a22 = null; CredentialManager a23 = null; DigitalCredential a24 = null; GetDigitalCredentialOption a25 = null; CreateDigitalCredentialRequest a26 = null; CreateDigitalCredentialResponse a27 = null; ExperimentalDigitalCredentialApi a28 = null; BindingTokenOptions a29 = null; DigitalCredentialOption a30 = null; createCredential a31 = null; createPresentationSession a32 = null; deleteCredentialByName a33 = null; getCredentialByName a34 = null; getDirectAccessInstance a35 = null; getSupportedDocTypes a36 = null; CIPHERSUITE_ECDHE_HKDF_ECDSA_WITH_AES_256_GCM_SHA256 a37 = null; FEATURE_IDENTITY_CREDENTIAL_HARDWARE a38 = null; FEATURE_IDENTITY_CREDENTIAL_HARDWARE_DIRECT_ACCESS a39 = null; credential a40 = null; identity a41 = null; android a42 = null; androidx a43 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("IdentityCredentialStore", "null", "PresentationSession", "null", "DigitalCredential", "null", "createEphemeralKeyPair", "null", "decryptMessageFromReader", "null", "encryptMessageToReader", "null", "getAuthKeysNeedingCertification", "null", "getAuthenticationDataUsageCount", "null", "getAuthenticationKeyMetadata", "null", "getCredentialKeyCertificateChain", "null", "getEntries", "null", "proveOwnership", "null", "setAllowUsingExhaustedKeys", "null", "setAllowUsingExpiredKeys", "null", "setAvailableAuthenticationKeys", "null", "setReaderEphemeralPublicKey", "null", "storeStaticAuthenticationData", "null", "personalize", "null", "getCredentialData", "null", "getEphemeralKeyPair", "null", "setSessionTranscript", "null", "addAccessControlProfile", "null", "putEntry", "null", "setReaderCertificate", "null", "setUserAuthenticationRequired", "null", "setUserAuthenticationTimeout", "null", "null", "null", "null", "null", "setRequestMessage", "null", "setReaderSignature", "null", "setDeviceSignedEntriesToRequest", "null", "setIssuerSignedEntriesToRequest", "null", "setIncrementUseCount", "null", "getRequestMessage", "null", "getReaderSignature", "null", "getDeviceSignedEntriesToRequest", "null", "getIssuerSignedEntriesToRequest", "null", "isIncrementUseCount", "null", "getDeviceMac", "null", "getDeviceNameSpaces", "null", "getDeviceSignature", "null", "getDeviceSignedEntries", "null", "getIssuerSignedEntries", "null", "getStaticAuthenticationData", "null", "getAuthenticatedData", "null", "getEntry", "null", "getEntryNames", "null", "getNamespaces", "null", "getRetrievedEntryNames", "null", "getStatus", "null", "getExpirationDate", "null", "getUsageCount", "null", "null", "STATUS_OK", "null", "STATUS_NO_SUCH_ENTRY", "null", "STATUS_NOT_REQUESTED", "null", "STATUS_NOT_IN_REQUEST_MESSAGE", "null", "STATUS_USER_AUTHENTICATION_FAILED", "null", "STATUS_READER_AUTHENTICATION_FAILED", "null", "STATUS_NO_ACCESS_CONTROL_PROFILES", "null", "RegistryManager", "null", "OpenId4VpRegistry", "null", "SdJwtEntry", "null", "MdocEntry", "null", "RegisterCreationOptionsRequest", "null", "PendingIntentHandler", "null", "CallingAppInfo", "null", "ProviderGetCredentialRequest", "null", "ProviderCreateCredentialRequest", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("IdentityCredentialStore a0 = null; PresentationSession a1 = null; DigitalCredential a2 = null; createEphemeralKeyPair a3 = null; decryptMessageFromReader a4 = null; encryptMessageToReader a5 = null; getAuthKeysNeedingCertification a6 = null; getAuthenticationDataUsageCount a7 = null; getAuthenticationKeyMetadata a8 = null; getCredentialKeyCertificateChain a9 = null; getEntries a10 = null; proveOwnership a11 = null; setAllowUsingExhaustedKeys a12 = null; setAllowUsingExpiredKeys a13 = null; setAvailableAuthenticationKeys a14 = null; setReaderEphemeralPublicKey a15 = null; storeStaticAuthenticationData a16 = null; personalize a17 = null; getCredentialData a18 = null; getEphemeralKeyPair a19 = null; setSessionTranscript a20 = null; addAccessControlProfile a21 = null; putEntry a22 = null; setReaderCertificate a23 = null; setUserAuthenticationRequired a24 = null; setUserAuthenticationTimeout a25 = null; getReaderCertificate a26 = null; isUserAuthenticationRequired a27 = null; getUserAuthenticationTimeout a28 = null; getUserAuthenticationTimeoutMillis a29 = null; setRequestMessage a30 = null; setReaderSignature a31 = null; setDeviceSignedEntriesToRequest a32 = null; setIssuerSignedEntriesToRequest a33 = null; setIncrementUseCount a34 = null; getRequestMessage a35 = null; getReaderSignature a36 = null; getDeviceSignedEntriesToRequest a37 = null; getIssuerSignedEntriesToRequest a38 = null; isIncrementUseCount a39 = null; getDeviceMac a40 = null; getDeviceNameSpaces a41 = null; getDeviceSignature a42 = null; getDeviceSignedEntries a43 = null; getIssuerSignedEntries a44 = null; getStaticAuthenticationData a45 = null; getAuthenticatedData a46 = null; getEntry a47 = null; getEntryNames a48 = null; getNamespaces a49 = null; getRetrievedEntryNames a50 = null; getStatus a51 = null; getExpirationDate a52 = null; getUsageCount a53 = null; getId a54 = null; STATUS_OK a55 = null; STATUS_NO_SUCH_ENTRY a56 = null; STATUS_NOT_REQUESTED a57 = null; STATUS_NOT_IN_REQUEST_MESSAGE a58 = null; STATUS_USER_AUTHENTICATION_FAILED a59 = null; STATUS_READER_AUTHENTICATION_FAILED a60 = null; STATUS_NO_ACCESS_CONTROL_PROFILES a61 = null; RegistryManager a62 = null; OpenId4VpRegistry a63 = null; SdJwtEntry a64 = null; MdocEntry a65 = null; RegisterCreationOptionsRequest a66 = null; PendingIntentHandler a67 = null; CallingAppInfo a68 = null; ProviderGetCredentialRequest a69 = null; ProviderCreateCredentialRequest a70 = null; getInstance a71 = null; delete a72 = null; update a73 = null; build a74 = null; credential a75 = null; identity a76 = null; android a77 = null; androidx a78 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("IdentityCredentialStore a0 = null; PresentationSession a1 = null; DigitalCredential a2 = null; createEphemeralKeyPair a3 = null; decryptMessageFromReader a4 = null; encryptMessageToReader a5 = null; getAuthKeysNeedingCertification a6 = null; getAuthenticationDataUsageCount a7 = null; getAuthenticationKeyMetadata a8 = null; getCredentialKeyCertificateChain a9 = null; getEntries a10 = null; proveOwnership a11 = null; setAllowUsingExhaustedKeys a12 = null; setAllowUsingExpiredKeys a13 = null; setAvailableAuthenticationKeys a14 = null; setReaderEphemeralPublicKey a15 = null; storeStaticAuthenticationData a16 = null; personalize a17 = null; getCredentialData a18 = null; getEphemeralKeyPair a19 = null; setSessionTranscript a20 = null; addAccessControlProfile a21 = null; putEntry a22 = null; setReaderCertificate a23 = null; setUserAuthenticationRequired a24 = null; setUserAuthenticationTimeout a25 = null; getReaderCertificate a26 = null; isUserAuthenticationRequired a27 = null; getUserAuthenticationTimeout a28 = null; getUserAuthenticationTimeoutMillis a29 = null; setRequestMessage a30 = null; setReaderSignature a31 = null; setDeviceSignedEntriesToRequest a32 = null; setIssuerSignedEntriesToRequest a33 = null; setIncrementUseCount a34 = null; getRequestMessage a35 = null; getReaderSignature a36 = null; getDeviceSignedEntriesToRequest a37 = null; getIssuerSignedEntriesToRequest a38 = null; isIncrementUseCount a39 = null; getDeviceMac a40 = null; getDeviceNameSpaces a41 = null; getDeviceSignature a42 = null; getDeviceSignedEntries a43 = null; getIssuerSignedEntries a44 = null; getStaticAuthenticationData a45 = null; getAuthenticatedData a46 = null; getEntry a47 = null; getEntryNames a48 = null; getNamespaces a49 = null; getRetrievedEntryNames a50 = null; getStatus a51 = null; getExpirationDate a52 = null; getUsageCount a53 = null; getId a54 = null; STATUS_OK a55 = null; STATUS_NO_SUCH_ENTRY a56 = null; STATUS_NOT_REQUESTED a57 = null; STATUS_NOT_IN_REQUEST_MESSAGE a58 = null; STATUS_USER_AUTHENTICATION_FAILED a59 = null; STATUS_READER_AUTHENTICATION_FAILED a60 = null; STATUS_NO_ACCESS_CONTROL_PROFILES a61 = null; RegistryManager a62 = null; OpenId4VpRegistry a63 = null; SdJwtEntry a64 = null; MdocEntry a65 = null; RegisterCreationOptionsRequest a66 = null; PendingIntentHandler a67 = null; CallingAppInfo a68 = null; ProviderGetCredentialRequest a69 = null; ProviderCreateCredentialRequest a70 = null; getInstance a71 = null; delete a72 = null; update a73 = null; build a74 = null; credential a75 = null; identity a76 = null; android a77 = null; androidx a78 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("IdentityCredentialStore *a0 = nil; PresentationSession *a1 = nil; DigitalCredential *a2 = nil; IdentityDocumentProviderRegistrationStore *a3 = nil; credential *a4 = nil; identity *a5 = nil; foundation *a6 = nil; identitydocumentservices *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("IdentityCredentialStore *a0 = nil; PresentationSession *a1 = nil; DigitalCredential *a2 = nil; IdentityDocumentProviderRegistrationStore *a3 = nil; credential *a4 = nil; identity *a5 = nil; foundation *a6 = nil; identitydocumentservices *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("IdentityCredentialStore *a0 = nil; PresentationSession *a1 = nil; DigitalCredential *a2 = nil; IdentityDocumentProviderRegistrationStore *a3 = nil; credential *a4 = nil; identity *a5 = nil; foundation *a6 = nil; identitydocumentservices *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("IdentityCredentialStore *a0 = nil; PresentationSession *a1 = nil; DigitalCredential *a2 = nil; IdentityDocumentProviderRegistrationStore *a3 = nil; credential *a4 = nil; identity *a5 = nil; foundation *a6 = nil; identitydocumentservices *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun identity385DartCsHtmlPythonConfirm() {
        // v0.1.385 identity audit: Dart IdentityCredentialStore stays plain, C# IdentityCredentialStore stays plain; HTML data-identity and identity dye as before, Python IdentityCredentialStore stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "CredentialManager", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: IdentityCredentialStore = x; var a1: PresentationSession = x; var a2: DigitalCredential = x; var a3: CredentialManager = x; var a4: GetDigitalCredentialOption = x; var a5: credential = x; var a6: identity = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: IdentityCredentialStore = x; var a1: PresentationSession = x; var a2: DigitalCredential = x; var a3: CredentialManager = x; var a4: GetDigitalCredentialOption = x; var a5: credential = x; var a6: identity = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "CredentialManager", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: IdentityCredentialStore = x; var a1: PresentationSession = x; var a2: DigitalCredential = x; var a3: CredentialManager = x; var a4: GetDigitalCredentialOption = x; var a5: credential = x; var a6: identity = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: IdentityCredentialStore = x; var a1: PresentationSession = x; var a2: DigitalCredential = x; var a3: CredentialManager = x; var a4: GetDigitalCredentialOption = x; var a5: credential = x; var a6: identity = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("IdentityCredentialStore a0 = null; PresentationSession a1 = null; IdentityCredential a2 = null; WritableIdentityCredential a3 = null; CredentialDataRequest a4 = null; DigitalCredential a5 = null; credential a6 = null; identity a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("IdentityCredentialStore a0 = null; PresentationSession a1 = null; IdentityCredential a2 = null; WritableIdentityCredential a3 = null; CredentialDataRequest a4 = null; DigitalCredential a5 = null; credential a6 = null; identity a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("IdentityCredentialStore a0 = null; PresentationSession a1 = null; IdentityCredential a2 = null; WritableIdentityCredential a3 = null; CredentialDataRequest a4 = null; DigitalCredential a5 = null; credential a6 = null; identity a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("IdentityCredentialStore a0 = null; PresentationSession a1 = null; IdentityCredential a2 = null; WritableIdentityCredential a3 = null; CredentialDataRequest a4 = null; DigitalCredential a5 = null; credential a6 = null; identity a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-identity", "identity", "</div", "<script", "</script"),
            keywords("<div data-identity=\"app\" identity=\"x\"></div><script>const a = identity;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-identity=\"app\" identity=\"x\"></div><script>const a = identity;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-identity", "identity", "</div", "<script", "</script"),
            keywords("<div data-identity=\"app\" identity=\"x\"></div><script>const a = identity;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-identity=\"app\" identity=\"x\"></div><script>const a = identity;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = IdentityCredentialStore\nb = PresentationSession\nc = DigitalCredential\nd = credential\ne = identity\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = IdentityCredentialStore\nb = PresentationSession\nc = DigitalCredential\nd = credential\ne = identity\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = IdentityCredentialStore\nb = PresentationSession\nc = DigitalCredential\nd = credential\ne = identity\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = IdentityCredentialStore\nb = PresentationSession\nc = DigitalCredential\nd = credential\ne = identity\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: IdentityManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: IdentityManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 385\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 385\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 385\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 385\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = IdentityManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = IdentityManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 385; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 385; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 385\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 385\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 385\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 385\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 385; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 385; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 385; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 385; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: IdentityManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: IdentityManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 385\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 385\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 385\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 385\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = IdentityManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = IdentityManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 385; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 385; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 385\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 385\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 385\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 385\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 385; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 385; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 385; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 385; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("IdentityManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("IdentityManager true", SyntaxLanguage.PLAIN)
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
            keywords("IdentityManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("IdentityManager true", SyntaxLanguage.PLAIN)
        )
    }
}
