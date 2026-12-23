package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageCredentialTest: credential audit tests
 * in v0.1.431 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageCredentialTest {

    @Test
    fun credential431KotlinJavaScala() {
        // v0.1.431 credential audit: Kotlin SignalAllAcceptedCredentialIdsRequest and signalAllAcceptedCredentialIds, Java CameraControl, Scala CameraControl, ImageCapture dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "CredentialManager", "val", "GetPasswordOption", "val", "CreatePublicKeyCredentialRequest", "val", "signalUnknownCredential", "val", "GetCredentialRequest", "val", "CreatePasswordRequest", "val", "GetPublicKeyCredentialOption", "val", "GetGoogleIdOption", "val", "PasswordCredential", "val", "PublicKeyCredential", "val", "GoogleIdTokenCredential", "val", "NoCredentialException", "val", "ClearCredentialStateRequest", "val", "clearCredentialState", "val", "prepareGetCredential", "val", "getCredential", "val", "createCredential", "val", "CreateCustomCredentialException", "val", "CreatePublicKeyCredentialDomException", "val", "GetPublicKeyCredentialDomException", "val", "signalAllAcceptedCredentialIds", "val", "SignalAllAcceptedCredentialIdsRequest", "val", "CustomCredentialOption", "val", "setAllowedUserIds", "val", "setPreferIdentityDocUi", "val", "setRequireUserVerification", "val", "setServerClientId", "val", "setFilterByAuthorizedAccounts", "val", "setAutoSelectEnabled", "val", "setUserId", "val", "setAuthenticationResponseJson", "val", "setRegistrationResponseJson", "val", "setCredentialData", "val", "setRequestDisplayName", "val", "setPreferKeyAgreement", "val", "setIsAutoSelectAllowed", "val", "TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", "val", "TYPE_SIGN_IN_WITH_GOOGLE_CREDENTIAL", "val", "GetCustomCredentialException", "val", "CreateCredentialNoCreateOptionException", "val", "PublicKeyCredentialDomException", "val", "DomError", "val", "NotSupportedError", "val", "setCredentialId", "val", "setAllAcceptedCredentialIds", "val", "setAllowedProviders", "val", "setRequestVerifiedPhoneNumber", "val", "TYPE_DIGITAL_CREDENTIAL", "val", "CreateRestoreCredentialRequest", "val", "GetRestoreCredentialOption", "val", "RestoreCredential", "val", "TYPE_RESTORE_CREDENTIAL", "val", "BeginCreateCustomCredentialRequest", "val", "ProviderClearCredentialStateRequest", "val", "ClearCredentialUnknownException", "val", "ClearCredentialCancellationException", "val", "ClearCredentialInterruptedException", "val", "ClearCredentialProviderConfigurationException", "val", "ClearCredentialUnsupportedException", "val", "ClearCredentialCustomException", "val", "onBeginGetCredentialRequest", "val", "onBeginCreateCredentialRequest", "val", "onClearCredentialStateRequest", "val", "AuthenticationResponseJSON", "val", "RegistrationResponseJSON", "val", "AuthenticatorData", "val", "AttestationObject", "val", "PublicKeyCredentialEntity", "val", "getCredentialId", "val", "SignInWithGoogleCredential", "val", "PendingHandle", "val", "getPendingHandle", "val", "retrieveBeginGetCredentialRequest", "val", "retrieveBeginCreateCredentialRequest", "val", "retrieveProviderClearCredentialStateRequest", "val", "retrieveGetCredentialRequest", "val", "retrieveCreateCredentialRequest", "val", "setGetCredentialResponse", "val", "setCreateCredentialResponse", "val", "setClearCredentialStateResponse", "val", "setGetCredentialException", "val", "setCreateCredentialException", "val", "setClearCredentialStateException", "val", "BeginGetCredentialOption", "val", "SliceHint", "val", "setFillInIntent", "val", "setLastUsedTime", "val", "setTypeDisplayName", "val", "getFamilyName", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: CredentialManager = x; val a1: GetPasswordOption = x; val a2: CreatePublicKeyCredentialRequest = x; val a3: signalUnknownCredential = x; val a4: GetCredentialRequest = x; val a5: CreatePasswordRequest = x; val a6: GetPublicKeyCredentialOption = x; val a7: GetGoogleIdOption = x; val a8: PasswordCredential = x; val a9: PublicKeyCredential = x; val a10: GoogleIdTokenCredential = x; val a11: NoCredentialException = x; val a12: ClearCredentialStateRequest = x; val a13: clearCredentialState = x; val a14: prepareGetCredential = x; val a15: getCredential = x; val a16: createCredential = x; val a17: CreateCustomCredentialException = x; val a18: CreatePublicKeyCredentialDomException = x; val a19: GetPublicKeyCredentialDomException = x; val a20: signalAllAcceptedCredentialIds = x; val a21: SignalAllAcceptedCredentialIdsRequest = x; val a22: CustomCredentialOption = x; val a23: setAllowedUserIds = x; val a24: setPreferIdentityDocUi = x; val a25: setRequireUserVerification = x; val a26: setServerClientId = x; val a27: setFilterByAuthorizedAccounts = x; val a28: setAutoSelectEnabled = x; val a29: setUserId = x; val a30: setAuthenticationResponseJson = x; val a31: setRegistrationResponseJson = x; val a32: setCredentialData = x; val a33: setRequestDisplayName = x; val a34: setPreferKeyAgreement = x; val a35: setIsAutoSelectAllowed = x; val a36: TYPE_GOOGLE_ID_TOKEN_CREDENTIAL = x; val a37: TYPE_SIGN_IN_WITH_GOOGLE_CREDENTIAL = x; val a38: GetCustomCredentialException = x; val a39: CreateCredentialNoCreateOptionException = x; val a40: PublicKeyCredentialDomException = x; val a41: DomError = x; val a42: NotSupportedError = x; val a43: setCredentialId = x; val a44: setAllAcceptedCredentialIds = x; val a45: setAllowedProviders = x; val a46: setRequestVerifiedPhoneNumber = x; val a47: TYPE_DIGITAL_CREDENTIAL = x; val a48: CreateRestoreCredentialRequest = x; val a49: GetRestoreCredentialOption = x; val a50: RestoreCredential = x; val a51: TYPE_RESTORE_CREDENTIAL = x; val a52: BeginCreateCustomCredentialRequest = x; val a53: ProviderClearCredentialStateRequest = x; val a54: ClearCredentialUnknownException = x; val a55: ClearCredentialCancellationException = x; val a56: ClearCredentialInterruptedException = x; val a57: ClearCredentialProviderConfigurationException = x; val a58: ClearCredentialUnsupportedException = x; val a59: ClearCredentialCustomException = x; val a60: onBeginGetCredentialRequest = x; val a61: onBeginCreateCredentialRequest = x; val a62: onClearCredentialStateRequest = x; val a63: AuthenticationResponseJSON = x; val a64: RegistrationResponseJSON = x; val a65: AuthenticatorData = x; val a66: AttestationObject = x; val a67: PublicKeyCredentialEntity = x; val a68: getCredentialId = x; val a69: SignInWithGoogleCredential = x; val a70: PendingHandle = x; val a71: getPendingHandle = x; val a72: retrieveBeginGetCredentialRequest = x; val a73: retrieveBeginCreateCredentialRequest = x; val a74: retrieveProviderClearCredentialStateRequest = x; val a75: retrieveGetCredentialRequest = x; val a76: retrieveCreateCredentialRequest = x; val a77: setGetCredentialResponse = x; val a78: setCreateCredentialResponse = x; val a79: setClearCredentialStateResponse = x; val a80: setGetCredentialException = x; val a81: setCreateCredentialException = x; val a82: setClearCredentialStateException = x; val a83: BeginGetCredentialOption = x; val a84: SliceHint = x; val a85: setFillInIntent = x; val a86: setLastUsedTime = x; val a87: setTypeDisplayName = x; val a88: getFamilyName = x; val a89: credential = x; val a90: passkey = x; val a91: password = x; val a92: credentials = x; val a93: android = x; val a94: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: CredentialManager = x; val a1: GetPasswordOption = x; val a2: CreatePublicKeyCredentialRequest = x; val a3: signalUnknownCredential = x; val a4: GetCredentialRequest = x; val a5: CreatePasswordRequest = x; val a6: GetPublicKeyCredentialOption = x; val a7: GetGoogleIdOption = x; val a8: PasswordCredential = x; val a9: PublicKeyCredential = x; val a10: GoogleIdTokenCredential = x; val a11: NoCredentialException = x; val a12: ClearCredentialStateRequest = x; val a13: clearCredentialState = x; val a14: prepareGetCredential = x; val a15: getCredential = x; val a16: createCredential = x; val a17: CreateCustomCredentialException = x; val a18: CreatePublicKeyCredentialDomException = x; val a19: GetPublicKeyCredentialDomException = x; val a20: signalAllAcceptedCredentialIds = x; val a21: SignalAllAcceptedCredentialIdsRequest = x; val a22: CustomCredentialOption = x; val a23: setAllowedUserIds = x; val a24: setPreferIdentityDocUi = x; val a25: setRequireUserVerification = x; val a26: setServerClientId = x; val a27: setFilterByAuthorizedAccounts = x; val a28: setAutoSelectEnabled = x; val a29: setUserId = x; val a30: setAuthenticationResponseJson = x; val a31: setRegistrationResponseJson = x; val a32: setCredentialData = x; val a33: setRequestDisplayName = x; val a34: setPreferKeyAgreement = x; val a35: setIsAutoSelectAllowed = x; val a36: TYPE_GOOGLE_ID_TOKEN_CREDENTIAL = x; val a37: TYPE_SIGN_IN_WITH_GOOGLE_CREDENTIAL = x; val a38: GetCustomCredentialException = x; val a39: CreateCredentialNoCreateOptionException = x; val a40: PublicKeyCredentialDomException = x; val a41: DomError = x; val a42: NotSupportedError = x; val a43: setCredentialId = x; val a44: setAllAcceptedCredentialIds = x; val a45: setAllowedProviders = x; val a46: setRequestVerifiedPhoneNumber = x; val a47: TYPE_DIGITAL_CREDENTIAL = x; val a48: CreateRestoreCredentialRequest = x; val a49: GetRestoreCredentialOption = x; val a50: RestoreCredential = x; val a51: TYPE_RESTORE_CREDENTIAL = x; val a52: BeginCreateCustomCredentialRequest = x; val a53: ProviderClearCredentialStateRequest = x; val a54: ClearCredentialUnknownException = x; val a55: ClearCredentialCancellationException = x; val a56: ClearCredentialInterruptedException = x; val a57: ClearCredentialProviderConfigurationException = x; val a58: ClearCredentialUnsupportedException = x; val a59: ClearCredentialCustomException = x; val a60: onBeginGetCredentialRequest = x; val a61: onBeginCreateCredentialRequest = x; val a62: onClearCredentialStateRequest = x; val a63: AuthenticationResponseJSON = x; val a64: RegistrationResponseJSON = x; val a65: AuthenticatorData = x; val a66: AttestationObject = x; val a67: PublicKeyCredentialEntity = x; val a68: getCredentialId = x; val a69: SignInWithGoogleCredential = x; val a70: PendingHandle = x; val a71: getPendingHandle = x; val a72: retrieveBeginGetCredentialRequest = x; val a73: retrieveBeginCreateCredentialRequest = x; val a74: retrieveProviderClearCredentialStateRequest = x; val a75: retrieveGetCredentialRequest = x; val a76: retrieveCreateCredentialRequest = x; val a77: setGetCredentialResponse = x; val a78: setCreateCredentialResponse = x; val a79: setClearCredentialStateResponse = x; val a80: setGetCredentialException = x; val a81: setCreateCredentialException = x; val a82: setClearCredentialStateException = x; val a83: BeginGetCredentialOption = x; val a84: SliceHint = x; val a85: setFillInIntent = x; val a86: setLastUsedTime = x; val a87: setTypeDisplayName = x; val a88: getFamilyName = x; val a89: credential = x; val a90: passkey = x; val a91: password = x; val a92: credentials = x; val a93: android = x; val a94: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "PENDING", "val", "val", "val", "val", "true"),
            keywords("val a0: credentialId = x; val a1: userId = x; val a2: displayName = x; val a3: userName = x; val a4: password = x; val a5: passkey = x; val a6: passkeys = x; val a7: credential = x; val a8: credentials = x; val a9: webauthn = x; val a10: fido2 = x; val a11: authenticator = x; val a12: attestation = x; val a13: assertion = x; val a14: residentKey = x; val a15: userVerification = x; val a16: relyingParty = x; val a17: origin = x; val a18: challenge = x; val a19: timeout = x; val a20: excludeCredentials = x; val a21: allowCredentials = x; val a22: transports = x; val a23: hints = x; val a24: largeBlob = x; val a25: credProps = x; val a26: OK = x; val a27: ERROR = x; val a28: PENDING = x; val a29: ACTIVE = x; val a30: android = x; val a31: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: credentialId = x; val a1: userId = x; val a2: displayName = x; val a3: userName = x; val a4: password = x; val a5: passkey = x; val a6: passkeys = x; val a7: credential = x; val a8: credentials = x; val a9: webauthn = x; val a10: fido2 = x; val a11: authenticator = x; val a12: attestation = x; val a13: assertion = x; val a14: residentKey = x; val a15: userVerification = x; val a16: relyingParty = x; val a17: origin = x; val a18: challenge = x; val a19: timeout = x; val a20: excludeCredentials = x; val a21: allowCredentials = x; val a22: transports = x; val a23: hints = x; val a24: largeBlob = x; val a25: credProps = x; val a26: OK = x; val a27: ERROR = x; val a28: PENDING = x; val a29: ACTIVE = x; val a30: android = x; val a31: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("CredentialManager", "null", "GetPasswordOption", "null", "CreatePublicKeyCredentialRequest", "null", "signalUnknownCredential", "null", "GetCredentialRequest", "null", "CreatePasswordRequest", "null", "GetPublicKeyCredentialOption", "null", "GetGoogleIdOption", "null", "PasswordCredential", "null", "PublicKeyCredential", "null", "GoogleIdTokenCredential", "null", "NoCredentialException", "null", "ClearCredentialStateRequest", "null", "clearCredentialState", "null", "prepareGetCredential", "null", "getCredential", "null", "createCredential", "null", "CreateCustomCredentialException", "null", "CreatePublicKeyCredentialDomException", "null", "GetPublicKeyCredentialDomException", "null", "signalAllAcceptedCredentialIds", "null", "SignalAllAcceptedCredentialIdsRequest", "null", "CustomCredentialOption", "null", "setAllowedUserIds", "null", "setPreferIdentityDocUi", "null", "setRequireUserVerification", "null", "setServerClientId", "null", "setFilterByAuthorizedAccounts", "null", "setAutoSelectEnabled", "null", "setUserId", "null", "setAuthenticationResponseJson", "null", "setRegistrationResponseJson", "null", "setCredentialData", "null", "setRequestDisplayName", "null", "setPreferKeyAgreement", "null", "setIsAutoSelectAllowed", "null", "TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", "null", "TYPE_SIGN_IN_WITH_GOOGLE_CREDENTIAL", "null", "GetCustomCredentialException", "null", "CreateCredentialNoCreateOptionException", "null", "PublicKeyCredentialDomException", "null", "DomError", "null", "NotSupportedError", "null", "setCredentialId", "null", "setAllAcceptedCredentialIds", "null", "setAllowedProviders", "null", "setRequestVerifiedPhoneNumber", "null", "TYPE_DIGITAL_CREDENTIAL", "null", "CreateRestoreCredentialRequest", "null", "GetRestoreCredentialOption", "null", "RestoreCredential", "null", "TYPE_RESTORE_CREDENTIAL", "null", "BeginCreateCustomCredentialRequest", "null", "ProviderClearCredentialStateRequest", "null", "ClearCredentialUnknownException", "null", "ClearCredentialCancellationException", "null", "ClearCredentialInterruptedException", "null", "ClearCredentialProviderConfigurationException", "null", "ClearCredentialUnsupportedException", "null", "ClearCredentialCustomException", "null", "onBeginGetCredentialRequest", "null", "onBeginCreateCredentialRequest", "null", "onClearCredentialStateRequest", "null", "AuthenticationResponseJSON", "null", "RegistrationResponseJSON", "null", "AuthenticatorData", "null", "AttestationObject", "null", "PublicKeyCredentialEntity", "null", "getCredentialId", "null", "SignInWithGoogleCredential", "null", "PendingHandle", "null", "getPendingHandle", "null", "retrieveBeginGetCredentialRequest", "null", "retrieveBeginCreateCredentialRequest", "null", "retrieveProviderClearCredentialStateRequest", "null", "retrieveGetCredentialRequest", "null", "retrieveCreateCredentialRequest", "null", "setGetCredentialResponse", "null", "setCreateCredentialResponse", "null", "setClearCredentialStateResponse", "null", "setGetCredentialException", "null", "setCreateCredentialException", "null", "setClearCredentialStateException", "null", "BeginGetCredentialOption", "null", "SliceHint", "null", "setFillInIntent", "null", "setLastUsedTime", "null", "setTypeDisplayName", "null", "getFamilyName", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("CredentialManager a0 = null; GetPasswordOption a1 = null; CreatePublicKeyCredentialRequest a2 = null; signalUnknownCredential a3 = null; GetCredentialRequest a4 = null; CreatePasswordRequest a5 = null; GetPublicKeyCredentialOption a6 = null; GetGoogleIdOption a7 = null; PasswordCredential a8 = null; PublicKeyCredential a9 = null; GoogleIdTokenCredential a10 = null; NoCredentialException a11 = null; ClearCredentialStateRequest a12 = null; clearCredentialState a13 = null; prepareGetCredential a14 = null; getCredential a15 = null; createCredential a16 = null; CreateCustomCredentialException a17 = null; CreatePublicKeyCredentialDomException a18 = null; GetPublicKeyCredentialDomException a19 = null; signalAllAcceptedCredentialIds a20 = null; SignalAllAcceptedCredentialIdsRequest a21 = null; CustomCredentialOption a22 = null; setAllowedUserIds a23 = null; setPreferIdentityDocUi a24 = null; setRequireUserVerification a25 = null; setServerClientId a26 = null; setFilterByAuthorizedAccounts a27 = null; setAutoSelectEnabled a28 = null; setUserId a29 = null; setAuthenticationResponseJson a30 = null; setRegistrationResponseJson a31 = null; setCredentialData a32 = null; setRequestDisplayName a33 = null; setPreferKeyAgreement a34 = null; setIsAutoSelectAllowed a35 = null; TYPE_GOOGLE_ID_TOKEN_CREDENTIAL a36 = null; TYPE_SIGN_IN_WITH_GOOGLE_CREDENTIAL a37 = null; GetCustomCredentialException a38 = null; CreateCredentialNoCreateOptionException a39 = null; PublicKeyCredentialDomException a40 = null; DomError a41 = null; NotSupportedError a42 = null; setCredentialId a43 = null; setAllAcceptedCredentialIds a44 = null; setAllowedProviders a45 = null; setRequestVerifiedPhoneNumber a46 = null; TYPE_DIGITAL_CREDENTIAL a47 = null; CreateRestoreCredentialRequest a48 = null; GetRestoreCredentialOption a49 = null; RestoreCredential a50 = null; TYPE_RESTORE_CREDENTIAL a51 = null; BeginCreateCustomCredentialRequest a52 = null; ProviderClearCredentialStateRequest a53 = null; ClearCredentialUnknownException a54 = null; ClearCredentialCancellationException a55 = null; ClearCredentialInterruptedException a56 = null; ClearCredentialProviderConfigurationException a57 = null; ClearCredentialUnsupportedException a58 = null; ClearCredentialCustomException a59 = null; onBeginGetCredentialRequest a60 = null; onBeginCreateCredentialRequest a61 = null; onClearCredentialStateRequest a62 = null; AuthenticationResponseJSON a63 = null; RegistrationResponseJSON a64 = null; AuthenticatorData a65 = null; AttestationObject a66 = null; PublicKeyCredentialEntity a67 = null; getCredentialId a68 = null; SignInWithGoogleCredential a69 = null; PendingHandle a70 = null; getPendingHandle a71 = null; retrieveBeginGetCredentialRequest a72 = null; retrieveBeginCreateCredentialRequest a73 = null; retrieveProviderClearCredentialStateRequest a74 = null; retrieveGetCredentialRequest a75 = null; retrieveCreateCredentialRequest a76 = null; setGetCredentialResponse a77 = null; setCreateCredentialResponse a78 = null; setClearCredentialStateResponse a79 = null; setGetCredentialException a80 = null; setCreateCredentialException a81 = null; setClearCredentialStateException a82 = null; BeginGetCredentialOption a83 = null; SliceHint a84 = null; setFillInIntent a85 = null; setLastUsedTime a86 = null; setTypeDisplayName a87 = null; getFamilyName a88 = null; credential a89 = null; passkey a90 = null; password a91 = null; credentials a92 = null; android a93 = null; androidx a94 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("CredentialManager a0 = null; GetPasswordOption a1 = null; CreatePublicKeyCredentialRequest a2 = null; signalUnknownCredential a3 = null; GetCredentialRequest a4 = null; CreatePasswordRequest a5 = null; GetPublicKeyCredentialOption a6 = null; GetGoogleIdOption a7 = null; PasswordCredential a8 = null; PublicKeyCredential a9 = null; GoogleIdTokenCredential a10 = null; NoCredentialException a11 = null; ClearCredentialStateRequest a12 = null; clearCredentialState a13 = null; prepareGetCredential a14 = null; getCredential a15 = null; createCredential a16 = null; CreateCustomCredentialException a17 = null; CreatePublicKeyCredentialDomException a18 = null; GetPublicKeyCredentialDomException a19 = null; signalAllAcceptedCredentialIds a20 = null; SignalAllAcceptedCredentialIdsRequest a21 = null; CustomCredentialOption a22 = null; setAllowedUserIds a23 = null; setPreferIdentityDocUi a24 = null; setRequireUserVerification a25 = null; setServerClientId a26 = null; setFilterByAuthorizedAccounts a27 = null; setAutoSelectEnabled a28 = null; setUserId a29 = null; setAuthenticationResponseJson a30 = null; setRegistrationResponseJson a31 = null; setCredentialData a32 = null; setRequestDisplayName a33 = null; setPreferKeyAgreement a34 = null; setIsAutoSelectAllowed a35 = null; TYPE_GOOGLE_ID_TOKEN_CREDENTIAL a36 = null; TYPE_SIGN_IN_WITH_GOOGLE_CREDENTIAL a37 = null; GetCustomCredentialException a38 = null; CreateCredentialNoCreateOptionException a39 = null; PublicKeyCredentialDomException a40 = null; DomError a41 = null; NotSupportedError a42 = null; setCredentialId a43 = null; setAllAcceptedCredentialIds a44 = null; setAllowedProviders a45 = null; setRequestVerifiedPhoneNumber a46 = null; TYPE_DIGITAL_CREDENTIAL a47 = null; CreateRestoreCredentialRequest a48 = null; GetRestoreCredentialOption a49 = null; RestoreCredential a50 = null; TYPE_RESTORE_CREDENTIAL a51 = null; BeginCreateCustomCredentialRequest a52 = null; ProviderClearCredentialStateRequest a53 = null; ClearCredentialUnknownException a54 = null; ClearCredentialCancellationException a55 = null; ClearCredentialInterruptedException a56 = null; ClearCredentialProviderConfigurationException a57 = null; ClearCredentialUnsupportedException a58 = null; ClearCredentialCustomException a59 = null; onBeginGetCredentialRequest a60 = null; onBeginCreateCredentialRequest a61 = null; onClearCredentialStateRequest a62 = null; AuthenticationResponseJSON a63 = null; RegistrationResponseJSON a64 = null; AuthenticatorData a65 = null; AttestationObject a66 = null; PublicKeyCredentialEntity a67 = null; getCredentialId a68 = null; SignInWithGoogleCredential a69 = null; PendingHandle a70 = null; getPendingHandle a71 = null; retrieveBeginGetCredentialRequest a72 = null; retrieveBeginCreateCredentialRequest a73 = null; retrieveProviderClearCredentialStateRequest a74 = null; retrieveGetCredentialRequest a75 = null; retrieveCreateCredentialRequest a76 = null; setGetCredentialResponse a77 = null; setCreateCredentialResponse a78 = null; setClearCredentialStateResponse a79 = null; setGetCredentialException a80 = null; setCreateCredentialException a81 = null; setClearCredentialStateException a82 = null; BeginGetCredentialOption a83 = null; SliceHint a84 = null; setFillInIntent a85 = null; setLastUsedTime a86 = null; setTypeDisplayName a87 = null; getFamilyName a88 = null; credential a89 = null; passkey a90 = null; password a91 = null; credentials a92 = null; android a93 = null; androidx a94 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "boolean", "true"),
            keywords("credentialId a0 = null; userId a1 = null; displayName a2 = null; userName a3 = null; password a4 = null; passkey a5 = null; passkeys a6 = null; credential a7 = null; credentials a8 = null; webauthn a9 = null; fido2 a10 = null; authenticator a11 = null; attestation a12 = null; assertion a13 = null; residentKey a14 = null; userVerification a15 = null; relyingParty a16 = null; origin a17 = null; challenge a18 = null; timeout a19 = null; excludeCredentials a20 = null; allowCredentials a21 = null; transports a22 = null; hints a23 = null; largeBlob a24 = null; credProps a25 = null; OK a26 = null; ERROR a27 = null; PENDING a28 = null; ACTIVE a29 = null; android a30 = null; androidx a31 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("credentialId a0 = null; userId a1 = null; displayName a2 = null; userName a3 = null; password a4 = null; passkey a5 = null; passkeys a6 = null; credential a7 = null; credentials a8 = null; webauthn a9 = null; fido2 a10 = null; authenticator a11 = null; attestation a12 = null; assertion a13 = null; residentKey a14 = null; userVerification a15 = null; relyingParty a16 = null; origin a17 = null; challenge a18 = null; timeout a19 = null; excludeCredentials a20 = null; allowCredentials a21 = null; transports a22 = null; hints a23 = null; largeBlob a24 = null; credProps a25 = null; OK a26 = null; ERROR a27 = null; PENDING a28 = null; ACTIVE a29 = null; android a30 = null; androidx a31 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "CredentialManager", "null", "val", "GetPasswordOption", "null", "val", "CreatePublicKeyCredentialRequest", "null", "val", "signalUnknownCredential", "null", "val", "GetCredentialRequest", "null", "val", "CreatePasswordRequest", "null", "val", "GetPublicKeyCredentialOption", "null", "val", "GetGoogleIdOption", "null", "val", "PasswordCredential", "null", "val", "PublicKeyCredential", "null", "val", "GoogleIdTokenCredential", "null", "val", "NoCredentialException", "null", "val", "ClearCredentialStateRequest", "null", "val", "clearCredentialState", "null", "val", "prepareGetCredential", "null", "val", "getCredential", "null", "val", "createCredential", "null", "val", "CreateCustomCredentialException", "null", "val", "CreatePublicKeyCredentialDomException", "null", "val", "GetPublicKeyCredentialDomException", "null", "val", "signalAllAcceptedCredentialIds", "null", "val", "SignalAllAcceptedCredentialIdsRequest", "null", "val", "CustomCredentialOption", "null", "val", "setAllowedUserIds", "null", "val", "setPreferIdentityDocUi", "null", "val", "setRequireUserVerification", "null", "val", "setServerClientId", "null", "val", "setFilterByAuthorizedAccounts", "null", "val", "setAutoSelectEnabled", "null", "val", "setUserId", "null", "val", "setAuthenticationResponseJson", "null", "val", "setRegistrationResponseJson", "null", "val", "setCredentialData", "null", "val", "setRequestDisplayName", "null", "val", "setPreferKeyAgreement", "null", "val", "setIsAutoSelectAllowed", "null", "val", "TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", "null", "val", "TYPE_SIGN_IN_WITH_GOOGLE_CREDENTIAL", "null", "val", "GetCustomCredentialException", "null", "val", "CreateCredentialNoCreateOptionException", "null", "val", "PublicKeyCredentialDomException", "null", "val", "DomError", "null", "val", "NotSupportedError", "null", "val", "setCredentialId", "null", "val", "setAllAcceptedCredentialIds", "null", "val", "setAllowedProviders", "null", "val", "setRequestVerifiedPhoneNumber", "null", "val", "TYPE_DIGITAL_CREDENTIAL", "null", "val", "CreateRestoreCredentialRequest", "null", "val", "GetRestoreCredentialOption", "null", "val", "RestoreCredential", "null", "val", "TYPE_RESTORE_CREDENTIAL", "null", "val", "BeginCreateCustomCredentialRequest", "null", "val", "ProviderClearCredentialStateRequest", "null", "val", "ClearCredentialUnknownException", "null", "val", "ClearCredentialCancellationException", "null", "val", "ClearCredentialInterruptedException", "null", "val", "ClearCredentialProviderConfigurationException", "null", "val", "ClearCredentialUnsupportedException", "null", "val", "ClearCredentialCustomException", "null", "val", "onBeginGetCredentialRequest", "null", "val", "onBeginCreateCredentialRequest", "null", "val", "onClearCredentialStateRequest", "null", "val", "AuthenticationResponseJSON", "null", "val", "RegistrationResponseJSON", "null", "val", "AuthenticatorData", "null", "val", "AttestationObject", "null", "val", "PublicKeyCredentialEntity", "null", "val", "getCredentialId", "null", "val", "SignInWithGoogleCredential", "null", "val", "PendingHandle", "null", "val", "getPendingHandle", "null", "val", "retrieveBeginGetCredentialRequest", "null", "val", "retrieveBeginCreateCredentialRequest", "null", "val", "retrieveProviderClearCredentialStateRequest", "null", "val", "retrieveGetCredentialRequest", "null", "val", "retrieveCreateCredentialRequest", "null", "val", "setGetCredentialResponse", "null", "val", "setCreateCredentialResponse", "null", "val", "setClearCredentialStateResponse", "null", "val", "setGetCredentialException", "null", "val", "setCreateCredentialException", "null", "val", "setClearCredentialStateException", "null", "val", "BeginGetCredentialOption", "null", "val", "SliceHint", "null", "val", "setFillInIntent", "null", "val", "setLastUsedTime", "null", "val", "setTypeDisplayName", "null", "val", "getFamilyName", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: CredentialManager = null; val a1: GetPasswordOption = null; val a2: CreatePublicKeyCredentialRequest = null; val a3: signalUnknownCredential = null; val a4: GetCredentialRequest = null; val a5: CreatePasswordRequest = null; val a6: GetPublicKeyCredentialOption = null; val a7: GetGoogleIdOption = null; val a8: PasswordCredential = null; val a9: PublicKeyCredential = null; val a10: GoogleIdTokenCredential = null; val a11: NoCredentialException = null; val a12: ClearCredentialStateRequest = null; val a13: clearCredentialState = null; val a14: prepareGetCredential = null; val a15: getCredential = null; val a16: createCredential = null; val a17: CreateCustomCredentialException = null; val a18: CreatePublicKeyCredentialDomException = null; val a19: GetPublicKeyCredentialDomException = null; val a20: signalAllAcceptedCredentialIds = null; val a21: SignalAllAcceptedCredentialIdsRequest = null; val a22: CustomCredentialOption = null; val a23: setAllowedUserIds = null; val a24: setPreferIdentityDocUi = null; val a25: setRequireUserVerification = null; val a26: setServerClientId = null; val a27: setFilterByAuthorizedAccounts = null; val a28: setAutoSelectEnabled = null; val a29: setUserId = null; val a30: setAuthenticationResponseJson = null; val a31: setRegistrationResponseJson = null; val a32: setCredentialData = null; val a33: setRequestDisplayName = null; val a34: setPreferKeyAgreement = null; val a35: setIsAutoSelectAllowed = null; val a36: TYPE_GOOGLE_ID_TOKEN_CREDENTIAL = null; val a37: TYPE_SIGN_IN_WITH_GOOGLE_CREDENTIAL = null; val a38: GetCustomCredentialException = null; val a39: CreateCredentialNoCreateOptionException = null; val a40: PublicKeyCredentialDomException = null; val a41: DomError = null; val a42: NotSupportedError = null; val a43: setCredentialId = null; val a44: setAllAcceptedCredentialIds = null; val a45: setAllowedProviders = null; val a46: setRequestVerifiedPhoneNumber = null; val a47: TYPE_DIGITAL_CREDENTIAL = null; val a48: CreateRestoreCredentialRequest = null; val a49: GetRestoreCredentialOption = null; val a50: RestoreCredential = null; val a51: TYPE_RESTORE_CREDENTIAL = null; val a52: BeginCreateCustomCredentialRequest = null; val a53: ProviderClearCredentialStateRequest = null; val a54: ClearCredentialUnknownException = null; val a55: ClearCredentialCancellationException = null; val a56: ClearCredentialInterruptedException = null; val a57: ClearCredentialProviderConfigurationException = null; val a58: ClearCredentialUnsupportedException = null; val a59: ClearCredentialCustomException = null; val a60: onBeginGetCredentialRequest = null; val a61: onBeginCreateCredentialRequest = null; val a62: onClearCredentialStateRequest = null; val a63: AuthenticationResponseJSON = null; val a64: RegistrationResponseJSON = null; val a65: AuthenticatorData = null; val a66: AttestationObject = null; val a67: PublicKeyCredentialEntity = null; val a68: getCredentialId = null; val a69: SignInWithGoogleCredential = null; val a70: PendingHandle = null; val a71: getPendingHandle = null; val a72: retrieveBeginGetCredentialRequest = null; val a73: retrieveBeginCreateCredentialRequest = null; val a74: retrieveProviderClearCredentialStateRequest = null; val a75: retrieveGetCredentialRequest = null; val a76: retrieveCreateCredentialRequest = null; val a77: setGetCredentialResponse = null; val a78: setCreateCredentialResponse = null; val a79: setClearCredentialStateResponse = null; val a80: setGetCredentialException = null; val a81: setCreateCredentialException = null; val a82: setClearCredentialStateException = null; val a83: BeginGetCredentialOption = null; val a84: SliceHint = null; val a85: setFillInIntent = null; val a86: setLastUsedTime = null; val a87: setTypeDisplayName = null; val a88: getFamilyName = null; val a89: credential = null; val a90: passkey = null; val a91: password = null; val a92: credentials = null; val a93: android = null; val a94: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: CredentialManager = null; val a1: GetPasswordOption = null; val a2: CreatePublicKeyCredentialRequest = null; val a3: signalUnknownCredential = null; val a4: GetCredentialRequest = null; val a5: CreatePasswordRequest = null; val a6: GetPublicKeyCredentialOption = null; val a7: GetGoogleIdOption = null; val a8: PasswordCredential = null; val a9: PublicKeyCredential = null; val a10: GoogleIdTokenCredential = null; val a11: NoCredentialException = null; val a12: ClearCredentialStateRequest = null; val a13: clearCredentialState = null; val a14: prepareGetCredential = null; val a15: getCredential = null; val a16: createCredential = null; val a17: CreateCustomCredentialException = null; val a18: CreatePublicKeyCredentialDomException = null; val a19: GetPublicKeyCredentialDomException = null; val a20: signalAllAcceptedCredentialIds = null; val a21: SignalAllAcceptedCredentialIdsRequest = null; val a22: CustomCredentialOption = null; val a23: setAllowedUserIds = null; val a24: setPreferIdentityDocUi = null; val a25: setRequireUserVerification = null; val a26: setServerClientId = null; val a27: setFilterByAuthorizedAccounts = null; val a28: setAutoSelectEnabled = null; val a29: setUserId = null; val a30: setAuthenticationResponseJson = null; val a31: setRegistrationResponseJson = null; val a32: setCredentialData = null; val a33: setRequestDisplayName = null; val a34: setPreferKeyAgreement = null; val a35: setIsAutoSelectAllowed = null; val a36: TYPE_GOOGLE_ID_TOKEN_CREDENTIAL = null; val a37: TYPE_SIGN_IN_WITH_GOOGLE_CREDENTIAL = null; val a38: GetCustomCredentialException = null; val a39: CreateCredentialNoCreateOptionException = null; val a40: PublicKeyCredentialDomException = null; val a41: DomError = null; val a42: NotSupportedError = null; val a43: setCredentialId = null; val a44: setAllAcceptedCredentialIds = null; val a45: setAllowedProviders = null; val a46: setRequestVerifiedPhoneNumber = null; val a47: TYPE_DIGITAL_CREDENTIAL = null; val a48: CreateRestoreCredentialRequest = null; val a49: GetRestoreCredentialOption = null; val a50: RestoreCredential = null; val a51: TYPE_RESTORE_CREDENTIAL = null; val a52: BeginCreateCustomCredentialRequest = null; val a53: ProviderClearCredentialStateRequest = null; val a54: ClearCredentialUnknownException = null; val a55: ClearCredentialCancellationException = null; val a56: ClearCredentialInterruptedException = null; val a57: ClearCredentialProviderConfigurationException = null; val a58: ClearCredentialUnsupportedException = null; val a59: ClearCredentialCustomException = null; val a60: onBeginGetCredentialRequest = null; val a61: onBeginCreateCredentialRequest = null; val a62: onClearCredentialStateRequest = null; val a63: AuthenticationResponseJSON = null; val a64: RegistrationResponseJSON = null; val a65: AuthenticatorData = null; val a66: AttestationObject = null; val a67: PublicKeyCredentialEntity = null; val a68: getCredentialId = null; val a69: SignInWithGoogleCredential = null; val a70: PendingHandle = null; val a71: getPendingHandle = null; val a72: retrieveBeginGetCredentialRequest = null; val a73: retrieveBeginCreateCredentialRequest = null; val a74: retrieveProviderClearCredentialStateRequest = null; val a75: retrieveGetCredentialRequest = null; val a76: retrieveCreateCredentialRequest = null; val a77: setGetCredentialResponse = null; val a78: setCreateCredentialResponse = null; val a79: setClearCredentialStateResponse = null; val a80: setGetCredentialException = null; val a81: setCreateCredentialException = null; val a82: setClearCredentialStateException = null; val a83: BeginGetCredentialOption = null; val a84: SliceHint = null; val a85: setFillInIntent = null; val a86: setLastUsedTime = null; val a87: setTypeDisplayName = null; val a88: getFamilyName = null; val a89: credential = null; val a90: passkey = null; val a91: password = null; val a92: credentials = null; val a93: android = null; val a94: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "PENDING", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: credentialId = null; val a1: userId = null; val a2: displayName = null; val a3: userName = null; val a4: password = null; val a5: passkey = null; val a6: passkeys = null; val a7: credential = null; val a8: credentials = null; val a9: webauthn = null; val a10: fido2 = null; val a11: authenticator = null; val a12: attestation = null; val a13: assertion = null; val a14: residentKey = null; val a15: userVerification = null; val a16: relyingParty = null; val a17: origin = null; val a18: challenge = null; val a19: timeout = null; val a20: excludeCredentials = null; val a21: allowCredentials = null; val a22: transports = null; val a23: hints = null; val a24: largeBlob = null; val a25: credProps = null; val a26: OK = null; val a27: ERROR = null; val a28: PENDING = null; val a29: ACTIVE = null; val a30: android = null; val a31: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: credentialId = null; val a1: userId = null; val a2: displayName = null; val a3: userName = null; val a4: password = null; val a5: passkey = null; val a6: passkeys = null; val a7: credential = null; val a8: credentials = null; val a9: webauthn = null; val a10: fido2 = null; val a11: authenticator = null; val a12: attestation = null; val a13: assertion = null; val a14: residentKey = null; val a15: userVerification = null; val a16: relyingParty = null; val a17: origin = null; val a18: challenge = null; val a19: timeout = null; val a20: excludeCredentials = null; val a21: allowCredentials = null; val a22: transports = null; val a23: hints = null; val a24: largeBlob = null; val a25: credProps = null; val a26: OK = null; val a27: ERROR = null; val a28: PENDING = null; val a29: ACTIVE = null; val a30: android = null; val a31: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun credential431JsSwiftGroovyObjc() {
        // v0.1.431 credential audit: JS SignalAllAcceptedCredentialIdsRequest stays plain and window dyes as before, Swift SKProduct dyes as before, Groovy SignalAllAcceptedCredentialIdsRequest dyes, ObjC SKProduct dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = SignalAllAcceptedCredentialIdsRequest; const a1 = window; const a2 = navigator; const a3 = credential; const a4 = passkey; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = SignalAllAcceptedCredentialIdsRequest; const a1 = window; const a2 = navigator; const a3 = credential; const a4 = passkey; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = SignalAllAcceptedCredentialIdsRequest; const a1 = window; const a2 = navigator; const a3 = credential; const a4 = passkey; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = SignalAllAcceptedCredentialIdsRequest; const a1 = window; const a2 = navigator; const a3 = credential; const a4 = passkey; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: SignalAllAcceptedCredentialIdsRequest = x; let a1: window = x; let a2: navigator = x; let a3: credential = x; let a4: passkey = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: SignalAllAcceptedCredentialIdsRequest = x; let a1: window = x; let a2: navigator = x; let a3: credential = x; let a4: passkey = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: SignalAllAcceptedCredentialIdsRequest = x; let a1: window = x; let a2: navigator = x; let a3: credential = x; let a4: passkey = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: SignalAllAcceptedCredentialIdsRequest = x; let a1: window = x; let a2: navigator = x; let a3: credential = x; let a4: passkey = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "SKProduct", "var", "SKPaymentQueue", "var", "var", "var", "let", "true"),
            keywords("var a0: SKProduct = x; var a1: SKPaymentQueue = x; var a2: SignalAllAcceptedCredentialIdsRequest = x; var a3: foundation = x; var a4: credential = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SKProduct = x; var a1: SKPaymentQueue = x; var a2: SignalAllAcceptedCredentialIdsRequest = x; var a3: foundation = x; var a4: credential = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "SKProduct", "var", "SKPaymentQueue", "var", "var", "var", "let", "true"),
            keywords("var a0: SKProduct = x; var a1: SKPaymentQueue = x; var a2: SignalAllAcceptedCredentialIdsRequest = x; var a3: foundation = x; var a4: credential = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SKProduct = x; var a1: SKPaymentQueue = x; var a2: SignalAllAcceptedCredentialIdsRequest = x; var a3: foundation = x; var a4: credential = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("CredentialManager", "null", "GetPasswordOption", "null", "CreatePublicKeyCredentialRequest", "null", "signalUnknownCredential", "null", "GetCredentialRequest", "null", "CreatePasswordRequest", "null", "GetPublicKeyCredentialOption", "null", "GetGoogleIdOption", "null", "PasswordCredential", "null", "PublicKeyCredential", "null", "GoogleIdTokenCredential", "null", "NoCredentialException", "null", "ClearCredentialStateRequest", "null", "clearCredentialState", "null", "prepareGetCredential", "null", "getCredential", "null", "createCredential", "null", "CreateCustomCredentialException", "null", "CreatePublicKeyCredentialDomException", "null", "GetPublicKeyCredentialDomException", "null", "signalAllAcceptedCredentialIds", "null", "SignalAllAcceptedCredentialIdsRequest", "null", "CustomCredentialOption", "null", "setAllowedUserIds", "null", "setPreferIdentityDocUi", "null", "setRequireUserVerification", "null", "setServerClientId", "null", "setFilterByAuthorizedAccounts", "null", "setAutoSelectEnabled", "null", "setUserId", "null", "setAuthenticationResponseJson", "null", "setRegistrationResponseJson", "null", "setCredentialData", "null", "setRequestDisplayName", "null", "setPreferKeyAgreement", "null", "setIsAutoSelectAllowed", "null", "TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", "null", "TYPE_SIGN_IN_WITH_GOOGLE_CREDENTIAL", "null", "GetCustomCredentialException", "null", "CreateCredentialNoCreateOptionException", "null", "PublicKeyCredentialDomException", "null", "DomError", "null", "NotSupportedError", "null", "setCredentialId", "null", "setAllAcceptedCredentialIds", "null", "setAllowedProviders", "null", "setRequestVerifiedPhoneNumber", "null", "TYPE_DIGITAL_CREDENTIAL", "null", "CreateRestoreCredentialRequest", "null", "GetRestoreCredentialOption", "null", "RestoreCredential", "null", "TYPE_RESTORE_CREDENTIAL", "null", "BeginCreateCustomCredentialRequest", "null", "ProviderClearCredentialStateRequest", "null", "ClearCredentialUnknownException", "null", "ClearCredentialCancellationException", "null", "ClearCredentialInterruptedException", "null", "ClearCredentialProviderConfigurationException", "null", "ClearCredentialUnsupportedException", "null", "ClearCredentialCustomException", "null", "onBeginGetCredentialRequest", "null", "onBeginCreateCredentialRequest", "null", "onClearCredentialStateRequest", "null", "AuthenticationResponseJSON", "null", "RegistrationResponseJSON", "null", "AuthenticatorData", "null", "AttestationObject", "null", "PublicKeyCredentialEntity", "null", "getCredentialId", "null", "SignInWithGoogleCredential", "null", "PendingHandle", "null", "getPendingHandle", "null", "retrieveBeginGetCredentialRequest", "null", "retrieveBeginCreateCredentialRequest", "null", "retrieveProviderClearCredentialStateRequest", "null", "retrieveGetCredentialRequest", "null", "retrieveCreateCredentialRequest", "null", "setGetCredentialResponse", "null", "setCreateCredentialResponse", "null", "setClearCredentialStateResponse", "null", "setGetCredentialException", "null", "setCreateCredentialException", "null", "setClearCredentialStateException", "null", "BeginGetCredentialOption", "null", "SliceHint", "null", "setFillInIntent", "null", "setLastUsedTime", "null", "setTypeDisplayName", "null", "getFamilyName", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("CredentialManager a0 = null; GetPasswordOption a1 = null; CreatePublicKeyCredentialRequest a2 = null; signalUnknownCredential a3 = null; GetCredentialRequest a4 = null; CreatePasswordRequest a5 = null; GetPublicKeyCredentialOption a6 = null; GetGoogleIdOption a7 = null; PasswordCredential a8 = null; PublicKeyCredential a9 = null; GoogleIdTokenCredential a10 = null; NoCredentialException a11 = null; ClearCredentialStateRequest a12 = null; clearCredentialState a13 = null; prepareGetCredential a14 = null; getCredential a15 = null; createCredential a16 = null; CreateCustomCredentialException a17 = null; CreatePublicKeyCredentialDomException a18 = null; GetPublicKeyCredentialDomException a19 = null; signalAllAcceptedCredentialIds a20 = null; SignalAllAcceptedCredentialIdsRequest a21 = null; CustomCredentialOption a22 = null; setAllowedUserIds a23 = null; setPreferIdentityDocUi a24 = null; setRequireUserVerification a25 = null; setServerClientId a26 = null; setFilterByAuthorizedAccounts a27 = null; setAutoSelectEnabled a28 = null; setUserId a29 = null; setAuthenticationResponseJson a30 = null; setRegistrationResponseJson a31 = null; setCredentialData a32 = null; setRequestDisplayName a33 = null; setPreferKeyAgreement a34 = null; setIsAutoSelectAllowed a35 = null; TYPE_GOOGLE_ID_TOKEN_CREDENTIAL a36 = null; TYPE_SIGN_IN_WITH_GOOGLE_CREDENTIAL a37 = null; GetCustomCredentialException a38 = null; CreateCredentialNoCreateOptionException a39 = null; PublicKeyCredentialDomException a40 = null; DomError a41 = null; NotSupportedError a42 = null; setCredentialId a43 = null; setAllAcceptedCredentialIds a44 = null; setAllowedProviders a45 = null; setRequestVerifiedPhoneNumber a46 = null; TYPE_DIGITAL_CREDENTIAL a47 = null; CreateRestoreCredentialRequest a48 = null; GetRestoreCredentialOption a49 = null; RestoreCredential a50 = null; TYPE_RESTORE_CREDENTIAL a51 = null; BeginCreateCustomCredentialRequest a52 = null; ProviderClearCredentialStateRequest a53 = null; ClearCredentialUnknownException a54 = null; ClearCredentialCancellationException a55 = null; ClearCredentialInterruptedException a56 = null; ClearCredentialProviderConfigurationException a57 = null; ClearCredentialUnsupportedException a58 = null; ClearCredentialCustomException a59 = null; onBeginGetCredentialRequest a60 = null; onBeginCreateCredentialRequest a61 = null; onClearCredentialStateRequest a62 = null; AuthenticationResponseJSON a63 = null; RegistrationResponseJSON a64 = null; AuthenticatorData a65 = null; AttestationObject a66 = null; PublicKeyCredentialEntity a67 = null; getCredentialId a68 = null; SignInWithGoogleCredential a69 = null; PendingHandle a70 = null; getPendingHandle a71 = null; retrieveBeginGetCredentialRequest a72 = null; retrieveBeginCreateCredentialRequest a73 = null; retrieveProviderClearCredentialStateRequest a74 = null; retrieveGetCredentialRequest a75 = null; retrieveCreateCredentialRequest a76 = null; setGetCredentialResponse a77 = null; setCreateCredentialResponse a78 = null; setClearCredentialStateResponse a79 = null; setGetCredentialException a80 = null; setCreateCredentialException a81 = null; setClearCredentialStateException a82 = null; BeginGetCredentialOption a83 = null; SliceHint a84 = null; setFillInIntent a85 = null; setLastUsedTime a86 = null; setTypeDisplayName a87 = null; getFamilyName a88 = null; credential a89 = null; passkey a90 = null; password a91 = null; credentials a92 = null; android a93 = null; androidx a94 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("CredentialManager a0 = null; GetPasswordOption a1 = null; CreatePublicKeyCredentialRequest a2 = null; signalUnknownCredential a3 = null; GetCredentialRequest a4 = null; CreatePasswordRequest a5 = null; GetPublicKeyCredentialOption a6 = null; GetGoogleIdOption a7 = null; PasswordCredential a8 = null; PublicKeyCredential a9 = null; GoogleIdTokenCredential a10 = null; NoCredentialException a11 = null; ClearCredentialStateRequest a12 = null; clearCredentialState a13 = null; prepareGetCredential a14 = null; getCredential a15 = null; createCredential a16 = null; CreateCustomCredentialException a17 = null; CreatePublicKeyCredentialDomException a18 = null; GetPublicKeyCredentialDomException a19 = null; signalAllAcceptedCredentialIds a20 = null; SignalAllAcceptedCredentialIdsRequest a21 = null; CustomCredentialOption a22 = null; setAllowedUserIds a23 = null; setPreferIdentityDocUi a24 = null; setRequireUserVerification a25 = null; setServerClientId a26 = null; setFilterByAuthorizedAccounts a27 = null; setAutoSelectEnabled a28 = null; setUserId a29 = null; setAuthenticationResponseJson a30 = null; setRegistrationResponseJson a31 = null; setCredentialData a32 = null; setRequestDisplayName a33 = null; setPreferKeyAgreement a34 = null; setIsAutoSelectAllowed a35 = null; TYPE_GOOGLE_ID_TOKEN_CREDENTIAL a36 = null; TYPE_SIGN_IN_WITH_GOOGLE_CREDENTIAL a37 = null; GetCustomCredentialException a38 = null; CreateCredentialNoCreateOptionException a39 = null; PublicKeyCredentialDomException a40 = null; DomError a41 = null; NotSupportedError a42 = null; setCredentialId a43 = null; setAllAcceptedCredentialIds a44 = null; setAllowedProviders a45 = null; setRequestVerifiedPhoneNumber a46 = null; TYPE_DIGITAL_CREDENTIAL a47 = null; CreateRestoreCredentialRequest a48 = null; GetRestoreCredentialOption a49 = null; RestoreCredential a50 = null; TYPE_RESTORE_CREDENTIAL a51 = null; BeginCreateCustomCredentialRequest a52 = null; ProviderClearCredentialStateRequest a53 = null; ClearCredentialUnknownException a54 = null; ClearCredentialCancellationException a55 = null; ClearCredentialInterruptedException a56 = null; ClearCredentialProviderConfigurationException a57 = null; ClearCredentialUnsupportedException a58 = null; ClearCredentialCustomException a59 = null; onBeginGetCredentialRequest a60 = null; onBeginCreateCredentialRequest a61 = null; onClearCredentialStateRequest a62 = null; AuthenticationResponseJSON a63 = null; RegistrationResponseJSON a64 = null; AuthenticatorData a65 = null; AttestationObject a66 = null; PublicKeyCredentialEntity a67 = null; getCredentialId a68 = null; SignInWithGoogleCredential a69 = null; PendingHandle a70 = null; getPendingHandle a71 = null; retrieveBeginGetCredentialRequest a72 = null; retrieveBeginCreateCredentialRequest a73 = null; retrieveProviderClearCredentialStateRequest a74 = null; retrieveGetCredentialRequest a75 = null; retrieveCreateCredentialRequest a76 = null; setGetCredentialResponse a77 = null; setCreateCredentialResponse a78 = null; setClearCredentialStateResponse a79 = null; setGetCredentialException a80 = null; setCreateCredentialException a81 = null; setClearCredentialStateException a82 = null; BeginGetCredentialOption a83 = null; SliceHint a84 = null; setFillInIntent a85 = null; setLastUsedTime a86 = null; setTypeDisplayName a87 = null; getFamilyName a88 = null; credential a89 = null; passkey a90 = null; password a91 = null; credentials a92 = null; android a93 = null; androidx a94 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "def", "true"),
            keywords("credentialId a0 = null; userId a1 = null; displayName a2 = null; userName a3 = null; password a4 = null; passkey a5 = null; passkeys a6 = null; credential a7 = null; credentials a8 = null; webauthn a9 = null; fido2 a10 = null; authenticator a11 = null; attestation a12 = null; assertion a13 = null; residentKey a14 = null; userVerification a15 = null; relyingParty a16 = null; origin a17 = null; challenge a18 = null; timeout a19 = null; excludeCredentials a20 = null; allowCredentials a21 = null; transports a22 = null; hints a23 = null; largeBlob a24 = null; credProps a25 = null; OK a26 = null; ERROR a27 = null; PENDING a28 = null; ACTIVE a29 = null; android a30 = null; androidx a31 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("credentialId a0 = null; userId a1 = null; displayName a2 = null; userName a3 = null; password a4 = null; passkey a5 = null; passkeys a6 = null; credential a7 = null; credentials a8 = null; webauthn a9 = null; fido2 a10 = null; authenticator a11 = null; attestation a12 = null; assertion a13 = null; residentKey a14 = null; userVerification a15 = null; relyingParty a16 = null; origin a17 = null; challenge a18 = null; timeout a19 = null; excludeCredentials a20 = null; allowCredentials a21 = null; transports a22 = null; hints a23 = null; largeBlob a24 = null; credProps a25 = null; OK a26 = null; ERROR a27 = null; PENDING a28 = null; ACTIVE a29 = null; android a30 = null; androidx a31 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("SKProduct", "nil", "SKPaymentQueue", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SKProduct *a0 = nil; SKPaymentQueue *a1 = nil; SignalAllAcceptedCredentialIdsRequest *a2 = nil; foundation *a3 = nil; credential *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SKProduct *a0 = nil; SKPaymentQueue *a1 = nil; SignalAllAcceptedCredentialIdsRequest *a2 = nil; foundation *a3 = nil; credential *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("SKProduct", "nil", "SKPaymentQueue", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SKProduct *a0 = nil; SKPaymentQueue *a1 = nil; SignalAllAcceptedCredentialIdsRequest *a2 = nil; foundation *a3 = nil; credential *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SKProduct *a0 = nil; SKPaymentQueue *a1 = nil; SignalAllAcceptedCredentialIdsRequest *a2 = nil; foundation *a3 = nil; credential *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun credential431DartCsHtmlPythonConfirm() {
        // v0.1.431 credential audit: Dart InAppPurchase dyes as before and SignalAllAcceptedCredentialIdsRequest stays plain, C# Fitness dyes as before; HTML data-credential and firebase dye as before, Python SignalAllAcceptedCredentialIdsRequest stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "InAppPurchase", "var", "PurchaseDetails", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: InAppPurchase = x; var a1: PurchaseDetails = x; var a2: SignalAllAcceptedCredentialIdsRequest = x; var a3: flutter = x; var a4: dart = x; var a5: credential = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: InAppPurchase = x; var a1: PurchaseDetails = x; var a2: SignalAllAcceptedCredentialIdsRequest = x; var a3: flutter = x; var a4: dart = x; var a5: credential = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "InAppPurchase", "var", "PurchaseDetails", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: InAppPurchase = x; var a1: PurchaseDetails = x; var a2: SignalAllAcceptedCredentialIdsRequest = x; var a3: flutter = x; var a4: dart = x; var a5: credential = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: InAppPurchase = x; var a1: PurchaseDetails = x; var a2: SignalAllAcceptedCredentialIdsRequest = x; var a3: flutter = x; var a4: dart = x; var a5: credential = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("Fitness", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Fitness a0 = null; FileOpenPicker a1 = null; SignalAllAcceptedCredentialIdsRequest a2 = null; windows a3 = null; system a4 = null; credential a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Fitness a0 = null; FileOpenPicker a1 = null; SignalAllAcceptedCredentialIdsRequest a2 = null; windows a3 = null; system a4 = null; credential a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("Fitness", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Fitness a0 = null; FileOpenPicker a1 = null; SignalAllAcceptedCredentialIdsRequest a2 = null; windows a3 = null; system a4 = null; credential a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Fitness a0 = null; FileOpenPicker a1 = null; SignalAllAcceptedCredentialIdsRequest a2 = null; windows a3 = null; system a4 = null; credential a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-credential", "credential", "</div", "<script", "</script"),
            keywords("<div data-credential=\"secret\" credential=\"x\"></div><script>const a = credential;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-credential=\"secret\" credential=\"x\"></div><script>const a = credential;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-credential", "credential", "</div", "<script", "</script"),
            keywords("<div data-credential=\"secret\" credential=\"x\"></div><script>const a = credential;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-credential=\"secret\" credential=\"x\"></div><script>const a = credential;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = SignalAllAcceptedCredentialIdsRequest\nb = credential\nc = passkey\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SignalAllAcceptedCredentialIdsRequest\nb = credential\nc = passkey\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = SignalAllAcceptedCredentialIdsRequest\nb = credential\nc = passkey\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SignalAllAcceptedCredentialIdsRequest\nb = credential\nc = passkey\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: CredentialScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: CredentialScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 431\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 431\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 431\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 431\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = CredentialScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CredentialScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 431; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 431; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 431\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 431\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 431\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 431\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 431; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 431; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 431; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 431; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: CredentialScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: CredentialScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 431\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 431\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 431\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 431\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = CredentialScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CredentialScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 431; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 431; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 431\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 431\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 431\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 431\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 431; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 431; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 431; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 431; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("CredentialScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("CredentialScreen true", SyntaxLanguage.PLAIN)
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
            keywords("CredentialScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("CredentialScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
