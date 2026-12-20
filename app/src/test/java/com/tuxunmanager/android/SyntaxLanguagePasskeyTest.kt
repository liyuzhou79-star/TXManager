package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguagePasskeyTest: passkey audit tests
 * in v0.1.394 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class). */
class SyntaxLanguagePasskeyTest {

    @Test
    fun passkey394KotlinJavaScala() {
        // v0.1.394 passkey audit: Kotlin PasskeyManager and getCredential, Java PasskeyManager, Scala PasskeyManager, CredentialManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "CredentialManager", "val", "GetCredentialRequest", "val", "GetCredentialResponse", "val", "CreateCredentialRequest", "val", "CreateCredentialResponse", "val", "GetPasswordOption", "val", "GetPublicKeyCredentialOption", "val", "CreatePasswordRequest", "val", "CreatePublicKeyCredentialRequest", "val", "CreatePublicKeyCredentialResponse", "val", "PublicKeyCredential", "val", "PasswordCredential", "val", "CustomCredential", "val", "Credential", "val", "CredentialOption", "val", "Fido2ApiClient", "val", "PublicKeyCredentialCreationOptions", "val", "PublicKeyCredentialRequestOptions", "val", "AuthenticatorAttestationResponse", "val", "AuthenticatorAssertionResponse", "val", "Passkey", "val", "WebAuthn", "val", "PasskeyManager", "val", "PasskeyCredential", "val", "PasskeyProvider", "val", "CredentialStore", "val", "WebAuthnClient", "val", "Fido2Credential", "val", "Fido2PrivilegedApiClient", "val", "Fido2PendingIntent", "val", "COSEAlgorithmIdentifier", "val", "EC2Algorithm", "val", "RSAAlgorithm", "val", "FidoAppIdExtension", "val", "GoogleKeyHandle", "val", "AuthenticationExtensions", "val", "AuthenticationExtensionsLargeBlobInputs", "val", "AuthenticationExtensionsLargeBlobOutputs", "val", "AuthenticationExtensionsPRFInputs", "val", "AuthenticationExtensionsPRFOutputs", "val", "AuthenticationExtensionsPRFValues", "val", "AuthenticationExtensionsCredPropsOutputs", "val", "CredentialPropertiesOutput", "val", "AuthenticationExtensionsAppIDInputs", "val", "AuthenticationExtensionsAppIDExcludeInputs", "val", "PublicKeyCredentialClientCapabilities", "val", "CredentialProviderInfo", "val", "SignalCredentialStateRequest", "val", "DomException", "val", "AbortError", "val", "ConstraintError", "val", "EncodingError", "val", "InvalidStateError", "val", "NetworkError", "val", "NotAllowedError", "val", "NotReadableError", "val", "SecurityError", "val", "UnknownError", "val", "TimeoutError", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: CredentialManager = x; val a1: GetCredentialRequest = x; val a2: GetCredentialResponse = x; val a3: CreateCredentialRequest = x; val a4: CreateCredentialResponse = x; val a5: GetPasswordOption = x; val a6: GetPublicKeyCredentialOption = x; val a7: CreatePasswordRequest = x; val a8: CreatePublicKeyCredentialRequest = x; val a9: CreatePublicKeyCredentialResponse = x; val a10: PublicKeyCredential = x; val a11: PasswordCredential = x; val a12: CustomCredential = x; val a13: Credential = x; val a14: CredentialOption = x; val a15: Fido2ApiClient = x; val a16: PublicKeyCredentialCreationOptions = x; val a17: PublicKeyCredentialRequestOptions = x; val a18: AuthenticatorAttestationResponse = x; val a19: AuthenticatorAssertionResponse = x; val a20: Passkey = x; val a21: WebAuthn = x; val a22: PasskeyManager = x; val a23: PasskeyCredential = x; val a24: PasskeyProvider = x; val a25: CredentialStore = x; val a26: WebAuthnClient = x; val a27: Fido2Credential = x; val a28: Fido2PrivilegedApiClient = x; val a29: Fido2PendingIntent = x; val a30: COSEAlgorithmIdentifier = x; val a31: EC2Algorithm = x; val a32: RSAAlgorithm = x; val a33: FidoAppIdExtension = x; val a34: GoogleKeyHandle = x; val a35: AuthenticationExtensions = x; val a36: AuthenticationExtensionsLargeBlobInputs = x; val a37: AuthenticationExtensionsLargeBlobOutputs = x; val a38: AuthenticationExtensionsPRFInputs = x; val a39: AuthenticationExtensionsPRFOutputs = x; val a40: AuthenticationExtensionsPRFValues = x; val a41: AuthenticationExtensionsCredPropsOutputs = x; val a42: CredentialPropertiesOutput = x; val a43: AuthenticationExtensionsAppIDInputs = x; val a44: AuthenticationExtensionsAppIDExcludeInputs = x; val a45: PublicKeyCredentialClientCapabilities = x; val a46: CredentialProviderInfo = x; val a47: SignalCredentialStateRequest = x; val a48: DomException = x; val a49: AbortError = x; val a50: ConstraintError = x; val a51: EncodingError = x; val a52: InvalidStateError = x; val a53: NetworkError = x; val a54: NotAllowedError = x; val a55: NotReadableError = x; val a56: SecurityError = x; val a57: UnknownError = x; val a58: TimeoutError = x; val a59: credential = x; val a60: passkey = x; val a61: password = x; val a62: webauthn = x; val a63: android = x; val a64: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: CredentialManager = x; val a1: GetCredentialRequest = x; val a2: GetCredentialResponse = x; val a3: CreateCredentialRequest = x; val a4: CreateCredentialResponse = x; val a5: GetPasswordOption = x; val a6: GetPublicKeyCredentialOption = x; val a7: CreatePasswordRequest = x; val a8: CreatePublicKeyCredentialRequest = x; val a9: CreatePublicKeyCredentialResponse = x; val a10: PublicKeyCredential = x; val a11: PasswordCredential = x; val a12: CustomCredential = x; val a13: Credential = x; val a14: CredentialOption = x; val a15: Fido2ApiClient = x; val a16: PublicKeyCredentialCreationOptions = x; val a17: PublicKeyCredentialRequestOptions = x; val a18: AuthenticatorAttestationResponse = x; val a19: AuthenticatorAssertionResponse = x; val a20: Passkey = x; val a21: WebAuthn = x; val a22: PasskeyManager = x; val a23: PasskeyCredential = x; val a24: PasskeyProvider = x; val a25: CredentialStore = x; val a26: WebAuthnClient = x; val a27: Fido2Credential = x; val a28: Fido2PrivilegedApiClient = x; val a29: Fido2PendingIntent = x; val a30: COSEAlgorithmIdentifier = x; val a31: EC2Algorithm = x; val a32: RSAAlgorithm = x; val a33: FidoAppIdExtension = x; val a34: GoogleKeyHandle = x; val a35: AuthenticationExtensions = x; val a36: AuthenticationExtensionsLargeBlobInputs = x; val a37: AuthenticationExtensionsLargeBlobOutputs = x; val a38: AuthenticationExtensionsPRFInputs = x; val a39: AuthenticationExtensionsPRFOutputs = x; val a40: AuthenticationExtensionsPRFValues = x; val a41: AuthenticationExtensionsCredPropsOutputs = x; val a42: CredentialPropertiesOutput = x; val a43: AuthenticationExtensionsAppIDInputs = x; val a44: AuthenticationExtensionsAppIDExcludeInputs = x; val a45: PublicKeyCredentialClientCapabilities = x; val a46: CredentialProviderInfo = x; val a47: SignalCredentialStateRequest = x; val a48: DomException = x; val a49: AbortError = x; val a50: ConstraintError = x; val a51: EncodingError = x; val a52: InvalidStateError = x; val a53: NetworkError = x; val a54: NotAllowedError = x; val a55: NotReadableError = x; val a56: SecurityError = x; val a57: UnknownError = x; val a58: TimeoutError = x; val a59: credential = x; val a60: passkey = x; val a61: password = x; val a62: webauthn = x; val a63: android = x; val a64: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "GetCredentialException", "val", "CreateCredentialException", "val", "NoCredentialException", "val", "CredentialProviderService", "val", "ProviderGetCredentialRequest", "val", "ProviderCreateCredentialRequest", "val", "BeginGetCredentialRequest", "val", "BeginCreateCredentialRequest", "val", "CallingAppInfo", "val", "CredentialEntry", "val", "PublicKeyCredentialEntry", "val", "ClearCredentialStateRequest", "val", "SignalAllAcceptedCredentialsRequest", "val", "SignalCurrentUserDetailsRequest", "val", "SignalUnknownCredentialRequest", "val", "AuthenticatorTransport", "val", "AttestationConveyancePreference", "val", "UserVerificationRequirement", "val", "ResidentKeyRequirement", "val", "PublicKeyCredentialDescriptor", "val", "PublicKeyCredentialRpEntity", "val", "PublicKeyCredentialUserEntity", "val", "getCredential", "val", "clearCredentialState", "val", "prepareGetCredential", "val", "signalCredentialState", "val", "isSupportedCredential", "val", "setCredentialOptions", "val", "addCredentialOption", "val", "setPreferImmediatelyAvailableCredentials", "val", "setRequestJson", "val", "setOrigin", "val", "setClientDataHash", "val", "setIsConditional", "val", "isConditionalMediationAvailable", "val", "isUserVerifyingPlatformAuthenticatorAvailable", "val", "parseCreationOptionsFromJSON", "val", "parseRequestOptionsFromJSON", "val", "getClientCapabilities", "val", "signalAllAcceptedCredentials", "val", "signalCurrentUserDetails", "val", "signalUnknownCredential", "val", "getAuthenticationResponseJson", "val", "getRegistrationResponseJson", "val", "getClientExtensionResults", "val", "getAuthenticatorAttachment", "val", "getCredentialEntries", "val", "getAuthenticationActions", "val", "getCallingAppInfo", "val", "getCredentialOptions", "val", "getCandidateQueryData", "val", "getAllowedProviders", "val", "isSystemProviderRequired", "val", "getRequestData", "val", "getCredentialRetrievalData", "val", "TYPE_PUBLIC_KEY_CREDENTIAL", "val", "TYPE_PASSWORD_CREDENTIAL", "val", "TYPE_CUSTOM_CREDENTIAL", "val", "CREDENTIAL_TYPE_PUBLIC_KEY", "val", "CREDENTIAL_TYPE_PASSWORD", "val", "FEATURE_CREDENTIAL_MANAGER", "val", "FEATURE_PASSKEY", "val", "PROVIDER_TYPE_CREDENTIAL", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: GetCredentialException = x; val a1: CreateCredentialException = x; val a2: NoCredentialException = x; val a3: CredentialProviderService = x; val a4: ProviderGetCredentialRequest = x; val a5: ProviderCreateCredentialRequest = x; val a6: BeginGetCredentialRequest = x; val a7: BeginCreateCredentialRequest = x; val a8: CallingAppInfo = x; val a9: CredentialEntry = x; val a10: PublicKeyCredentialEntry = x; val a11: ClearCredentialStateRequest = x; val a12: SignalAllAcceptedCredentialsRequest = x; val a13: SignalCurrentUserDetailsRequest = x; val a14: SignalUnknownCredentialRequest = x; val a15: AuthenticatorTransport = x; val a16: AttestationConveyancePreference = x; val a17: UserVerificationRequirement = x; val a18: ResidentKeyRequirement = x; val a19: PublicKeyCredentialDescriptor = x; val a20: PublicKeyCredentialRpEntity = x; val a21: PublicKeyCredentialUserEntity = x; val a22: getCredential = x; val a23: clearCredentialState = x; val a24: prepareGetCredential = x; val a25: signalCredentialState = x; val a26: isSupportedCredential = x; val a27: setCredentialOptions = x; val a28: addCredentialOption = x; val a29: setPreferImmediatelyAvailableCredentials = x; val a30: setRequestJson = x; val a31: setOrigin = x; val a32: setClientDataHash = x; val a33: setIsConditional = x; val a34: isConditionalMediationAvailable = x; val a35: isUserVerifyingPlatformAuthenticatorAvailable = x; val a36: parseCreationOptionsFromJSON = x; val a37: parseRequestOptionsFromJSON = x; val a38: getClientCapabilities = x; val a39: signalAllAcceptedCredentials = x; val a40: signalCurrentUserDetails = x; val a41: signalUnknownCredential = x; val a42: getAuthenticationResponseJson = x; val a43: getRegistrationResponseJson = x; val a44: getClientExtensionResults = x; val a45: getAuthenticatorAttachment = x; val a46: getCredentialEntries = x; val a47: getAuthenticationActions = x; val a48: getCallingAppInfo = x; val a49: getCredentialOptions = x; val a50: getCandidateQueryData = x; val a51: getAllowedProviders = x; val a52: isSystemProviderRequired = x; val a53: getRequestData = x; val a54: getCredentialRetrievalData = x; val a55: TYPE_PUBLIC_KEY_CREDENTIAL = x; val a56: TYPE_PASSWORD_CREDENTIAL = x; val a57: TYPE_CUSTOM_CREDENTIAL = x; val a58: CREDENTIAL_TYPE_PUBLIC_KEY = x; val a59: CREDENTIAL_TYPE_PASSWORD = x; val a60: FEATURE_CREDENTIAL_MANAGER = x; val a61: FEATURE_PASSKEY = x; val a62: PROVIDER_TYPE_CREDENTIAL = x; val a63: credential = x; val a64: passkey = x; val a65: password = x; val a66: webauthn = x; val a67: android = x; val a68: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: GetCredentialException = x; val a1: CreateCredentialException = x; val a2: NoCredentialException = x; val a3: CredentialProviderService = x; val a4: ProviderGetCredentialRequest = x; val a5: ProviderCreateCredentialRequest = x; val a6: BeginGetCredentialRequest = x; val a7: BeginCreateCredentialRequest = x; val a8: CallingAppInfo = x; val a9: CredentialEntry = x; val a10: PublicKeyCredentialEntry = x; val a11: ClearCredentialStateRequest = x; val a12: SignalAllAcceptedCredentialsRequest = x; val a13: SignalCurrentUserDetailsRequest = x; val a14: SignalUnknownCredentialRequest = x; val a15: AuthenticatorTransport = x; val a16: AttestationConveyancePreference = x; val a17: UserVerificationRequirement = x; val a18: ResidentKeyRequirement = x; val a19: PublicKeyCredentialDescriptor = x; val a20: PublicKeyCredentialRpEntity = x; val a21: PublicKeyCredentialUserEntity = x; val a22: getCredential = x; val a23: clearCredentialState = x; val a24: prepareGetCredential = x; val a25: signalCredentialState = x; val a26: isSupportedCredential = x; val a27: setCredentialOptions = x; val a28: addCredentialOption = x; val a29: setPreferImmediatelyAvailableCredentials = x; val a30: setRequestJson = x; val a31: setOrigin = x; val a32: setClientDataHash = x; val a33: setIsConditional = x; val a34: isConditionalMediationAvailable = x; val a35: isUserVerifyingPlatformAuthenticatorAvailable = x; val a36: parseCreationOptionsFromJSON = x; val a37: parseRequestOptionsFromJSON = x; val a38: getClientCapabilities = x; val a39: signalAllAcceptedCredentials = x; val a40: signalCurrentUserDetails = x; val a41: signalUnknownCredential = x; val a42: getAuthenticationResponseJson = x; val a43: getRegistrationResponseJson = x; val a44: getClientExtensionResults = x; val a45: getAuthenticatorAttachment = x; val a46: getCredentialEntries = x; val a47: getAuthenticationActions = x; val a48: getCallingAppInfo = x; val a49: getCredentialOptions = x; val a50: getCandidateQueryData = x; val a51: getAllowedProviders = x; val a52: isSystemProviderRequired = x; val a53: getRequestData = x; val a54: getCredentialRetrievalData = x; val a55: TYPE_PUBLIC_KEY_CREDENTIAL = x; val a56: TYPE_PASSWORD_CREDENTIAL = x; val a57: TYPE_CUSTOM_CREDENTIAL = x; val a58: CREDENTIAL_TYPE_PUBLIC_KEY = x; val a59: CREDENTIAL_TYPE_PASSWORD = x; val a60: FEATURE_CREDENTIAL_MANAGER = x; val a61: FEATURE_PASSKEY = x; val a62: PROVIDER_TYPE_CREDENTIAL = x; val a63: credential = x; val a64: passkey = x; val a65: password = x; val a66: webauthn = x; val a67: android = x; val a68: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("CredentialManager", "null", "GetCredentialRequest", "null", "GetCredentialResponse", "null", "CreateCredentialRequest", "null", "CreateCredentialResponse", "null", "GetPasswordOption", "null", "GetPublicKeyCredentialOption", "null", "CreatePasswordRequest", "null", "CreatePublicKeyCredentialRequest", "null", "CreatePublicKeyCredentialResponse", "null", "PublicKeyCredential", "null", "PasswordCredential", "null", "CustomCredential", "null", "Credential", "null", "CredentialOption", "null", "Fido2ApiClient", "null", "PublicKeyCredentialCreationOptions", "null", "PublicKeyCredentialRequestOptions", "null", "AuthenticatorAttestationResponse", "null", "AuthenticatorAssertionResponse", "null", "Passkey", "null", "WebAuthn", "null", "PasskeyManager", "null", "PasskeyCredential", "null", "PasskeyProvider", "null", "CredentialStore", "null", "WebAuthnClient", "null", "Fido2Credential", "null", "Fido2PrivilegedApiClient", "null", "Fido2PendingIntent", "null", "COSEAlgorithmIdentifier", "null", "EC2Algorithm", "null", "RSAAlgorithm", "null", "FidoAppIdExtension", "null", "GoogleKeyHandle", "null", "AuthenticationExtensions", "null", "AuthenticationExtensionsLargeBlobInputs", "null", "AuthenticationExtensionsLargeBlobOutputs", "null", "AuthenticationExtensionsPRFInputs", "null", "AuthenticationExtensionsPRFOutputs", "null", "AuthenticationExtensionsPRFValues", "null", "AuthenticationExtensionsCredPropsOutputs", "null", "CredentialPropertiesOutput", "null", "AuthenticationExtensionsAppIDInputs", "null", "AuthenticationExtensionsAppIDExcludeInputs", "null", "PublicKeyCredentialClientCapabilities", "null", "CredentialProviderInfo", "null", "SignalCredentialStateRequest", "null", "DomException", "null", "AbortError", "null", "ConstraintError", "null", "EncodingError", "null", "InvalidStateError", "null", "NetworkError", "null", "NotAllowedError", "null", "NotReadableError", "null", "SecurityError", "null", "UnknownError", "null", "TimeoutError", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("CredentialManager a0 = null; GetCredentialRequest a1 = null; GetCredentialResponse a2 = null; CreateCredentialRequest a3 = null; CreateCredentialResponse a4 = null; GetPasswordOption a5 = null; GetPublicKeyCredentialOption a6 = null; CreatePasswordRequest a7 = null; CreatePublicKeyCredentialRequest a8 = null; CreatePublicKeyCredentialResponse a9 = null; PublicKeyCredential a10 = null; PasswordCredential a11 = null; CustomCredential a12 = null; Credential a13 = null; CredentialOption a14 = null; Fido2ApiClient a15 = null; PublicKeyCredentialCreationOptions a16 = null; PublicKeyCredentialRequestOptions a17 = null; AuthenticatorAttestationResponse a18 = null; AuthenticatorAssertionResponse a19 = null; Passkey a20 = null; WebAuthn a21 = null; PasskeyManager a22 = null; PasskeyCredential a23 = null; PasskeyProvider a24 = null; CredentialStore a25 = null; WebAuthnClient a26 = null; Fido2Credential a27 = null; Fido2PrivilegedApiClient a28 = null; Fido2PendingIntent a29 = null; COSEAlgorithmIdentifier a30 = null; EC2Algorithm a31 = null; RSAAlgorithm a32 = null; FidoAppIdExtension a33 = null; GoogleKeyHandle a34 = null; AuthenticationExtensions a35 = null; AuthenticationExtensionsLargeBlobInputs a36 = null; AuthenticationExtensionsLargeBlobOutputs a37 = null; AuthenticationExtensionsPRFInputs a38 = null; AuthenticationExtensionsPRFOutputs a39 = null; AuthenticationExtensionsPRFValues a40 = null; AuthenticationExtensionsCredPropsOutputs a41 = null; CredentialPropertiesOutput a42 = null; AuthenticationExtensionsAppIDInputs a43 = null; AuthenticationExtensionsAppIDExcludeInputs a44 = null; PublicKeyCredentialClientCapabilities a45 = null; CredentialProviderInfo a46 = null; SignalCredentialStateRequest a47 = null; DomException a48 = null; AbortError a49 = null; ConstraintError a50 = null; EncodingError a51 = null; InvalidStateError a52 = null; NetworkError a53 = null; NotAllowedError a54 = null; NotReadableError a55 = null; SecurityError a56 = null; UnknownError a57 = null; TimeoutError a58 = null; credential a59 = null; passkey a60 = null; password a61 = null; webauthn a62 = null; android a63 = null; androidx a64 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("CredentialManager a0 = null; GetCredentialRequest a1 = null; GetCredentialResponse a2 = null; CreateCredentialRequest a3 = null; CreateCredentialResponse a4 = null; GetPasswordOption a5 = null; GetPublicKeyCredentialOption a6 = null; CreatePasswordRequest a7 = null; CreatePublicKeyCredentialRequest a8 = null; CreatePublicKeyCredentialResponse a9 = null; PublicKeyCredential a10 = null; PasswordCredential a11 = null; CustomCredential a12 = null; Credential a13 = null; CredentialOption a14 = null; Fido2ApiClient a15 = null; PublicKeyCredentialCreationOptions a16 = null; PublicKeyCredentialRequestOptions a17 = null; AuthenticatorAttestationResponse a18 = null; AuthenticatorAssertionResponse a19 = null; Passkey a20 = null; WebAuthn a21 = null; PasskeyManager a22 = null; PasskeyCredential a23 = null; PasskeyProvider a24 = null; CredentialStore a25 = null; WebAuthnClient a26 = null; Fido2Credential a27 = null; Fido2PrivilegedApiClient a28 = null; Fido2PendingIntent a29 = null; COSEAlgorithmIdentifier a30 = null; EC2Algorithm a31 = null; RSAAlgorithm a32 = null; FidoAppIdExtension a33 = null; GoogleKeyHandle a34 = null; AuthenticationExtensions a35 = null; AuthenticationExtensionsLargeBlobInputs a36 = null; AuthenticationExtensionsLargeBlobOutputs a37 = null; AuthenticationExtensionsPRFInputs a38 = null; AuthenticationExtensionsPRFOutputs a39 = null; AuthenticationExtensionsPRFValues a40 = null; AuthenticationExtensionsCredPropsOutputs a41 = null; CredentialPropertiesOutput a42 = null; AuthenticationExtensionsAppIDInputs a43 = null; AuthenticationExtensionsAppIDExcludeInputs a44 = null; PublicKeyCredentialClientCapabilities a45 = null; CredentialProviderInfo a46 = null; SignalCredentialStateRequest a47 = null; DomException a48 = null; AbortError a49 = null; ConstraintError a50 = null; EncodingError a51 = null; InvalidStateError a52 = null; NetworkError a53 = null; NotAllowedError a54 = null; NotReadableError a55 = null; SecurityError a56 = null; UnknownError a57 = null; TimeoutError a58 = null; credential a59 = null; passkey a60 = null; password a61 = null; webauthn a62 = null; android a63 = null; androidx a64 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("GetCredentialException", "null", "CreateCredentialException", "null", "NoCredentialException", "null", "CredentialProviderService", "null", "ProviderGetCredentialRequest", "null", "ProviderCreateCredentialRequest", "null", "BeginGetCredentialRequest", "null", "BeginCreateCredentialRequest", "null", "CallingAppInfo", "null", "CredentialEntry", "null", "PublicKeyCredentialEntry", "null", "ClearCredentialStateRequest", "null", "SignalAllAcceptedCredentialsRequest", "null", "SignalCurrentUserDetailsRequest", "null", "SignalUnknownCredentialRequest", "null", "AuthenticatorTransport", "null", "AttestationConveyancePreference", "null", "UserVerificationRequirement", "null", "ResidentKeyRequirement", "null", "PublicKeyCredentialDescriptor", "null", "PublicKeyCredentialRpEntity", "null", "PublicKeyCredentialUserEntity", "null", "getCredential", "null", "clearCredentialState", "null", "prepareGetCredential", "null", "signalCredentialState", "null", "isSupportedCredential", "null", "setCredentialOptions", "null", "addCredentialOption", "null", "setPreferImmediatelyAvailableCredentials", "null", "setRequestJson", "null", "setOrigin", "null", "setClientDataHash", "null", "setIsConditional", "null", "isConditionalMediationAvailable", "null", "isUserVerifyingPlatformAuthenticatorAvailable", "null", "parseCreationOptionsFromJSON", "null", "parseRequestOptionsFromJSON", "null", "getClientCapabilities", "null", "signalAllAcceptedCredentials", "null", "signalCurrentUserDetails", "null", "signalUnknownCredential", "null", "getAuthenticationResponseJson", "null", "getRegistrationResponseJson", "null", "getClientExtensionResults", "null", "getAuthenticatorAttachment", "null", "getCredentialEntries", "null", "getAuthenticationActions", "null", "getCallingAppInfo", "null", "getCredentialOptions", "null", "getCandidateQueryData", "null", "getAllowedProviders", "null", "isSystemProviderRequired", "null", "getRequestData", "null", "getCredentialRetrievalData", "null", "TYPE_PUBLIC_KEY_CREDENTIAL", "null", "TYPE_PASSWORD_CREDENTIAL", "null", "TYPE_CUSTOM_CREDENTIAL", "null", "CREDENTIAL_TYPE_PUBLIC_KEY", "null", "CREDENTIAL_TYPE_PASSWORD", "null", "FEATURE_CREDENTIAL_MANAGER", "null", "FEATURE_PASSKEY", "null", "PROVIDER_TYPE_CREDENTIAL", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("GetCredentialException a0 = null; CreateCredentialException a1 = null; NoCredentialException a2 = null; CredentialProviderService a3 = null; ProviderGetCredentialRequest a4 = null; ProviderCreateCredentialRequest a5 = null; BeginGetCredentialRequest a6 = null; BeginCreateCredentialRequest a7 = null; CallingAppInfo a8 = null; CredentialEntry a9 = null; PublicKeyCredentialEntry a10 = null; ClearCredentialStateRequest a11 = null; SignalAllAcceptedCredentialsRequest a12 = null; SignalCurrentUserDetailsRequest a13 = null; SignalUnknownCredentialRequest a14 = null; AuthenticatorTransport a15 = null; AttestationConveyancePreference a16 = null; UserVerificationRequirement a17 = null; ResidentKeyRequirement a18 = null; PublicKeyCredentialDescriptor a19 = null; PublicKeyCredentialRpEntity a20 = null; PublicKeyCredentialUserEntity a21 = null; getCredential a22 = null; clearCredentialState a23 = null; prepareGetCredential a24 = null; signalCredentialState a25 = null; isSupportedCredential a26 = null; setCredentialOptions a27 = null; addCredentialOption a28 = null; setPreferImmediatelyAvailableCredentials a29 = null; setRequestJson a30 = null; setOrigin a31 = null; setClientDataHash a32 = null; setIsConditional a33 = null; isConditionalMediationAvailable a34 = null; isUserVerifyingPlatformAuthenticatorAvailable a35 = null; parseCreationOptionsFromJSON a36 = null; parseRequestOptionsFromJSON a37 = null; getClientCapabilities a38 = null; signalAllAcceptedCredentials a39 = null; signalCurrentUserDetails a40 = null; signalUnknownCredential a41 = null; getAuthenticationResponseJson a42 = null; getRegistrationResponseJson a43 = null; getClientExtensionResults a44 = null; getAuthenticatorAttachment a45 = null; getCredentialEntries a46 = null; getAuthenticationActions a47 = null; getCallingAppInfo a48 = null; getCredentialOptions a49 = null; getCandidateQueryData a50 = null; getAllowedProviders a51 = null; isSystemProviderRequired a52 = null; getRequestData a53 = null; getCredentialRetrievalData a54 = null; TYPE_PUBLIC_KEY_CREDENTIAL a55 = null; TYPE_PASSWORD_CREDENTIAL a56 = null; TYPE_CUSTOM_CREDENTIAL a57 = null; CREDENTIAL_TYPE_PUBLIC_KEY a58 = null; CREDENTIAL_TYPE_PASSWORD a59 = null; FEATURE_CREDENTIAL_MANAGER a60 = null; FEATURE_PASSKEY a61 = null; PROVIDER_TYPE_CREDENTIAL a62 = null; credential a63 = null; passkey a64 = null; password a65 = null; webauthn a66 = null; android a67 = null; androidx a68 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("GetCredentialException a0 = null; CreateCredentialException a1 = null; NoCredentialException a2 = null; CredentialProviderService a3 = null; ProviderGetCredentialRequest a4 = null; ProviderCreateCredentialRequest a5 = null; BeginGetCredentialRequest a6 = null; BeginCreateCredentialRequest a7 = null; CallingAppInfo a8 = null; CredentialEntry a9 = null; PublicKeyCredentialEntry a10 = null; ClearCredentialStateRequest a11 = null; SignalAllAcceptedCredentialsRequest a12 = null; SignalCurrentUserDetailsRequest a13 = null; SignalUnknownCredentialRequest a14 = null; AuthenticatorTransport a15 = null; AttestationConveyancePreference a16 = null; UserVerificationRequirement a17 = null; ResidentKeyRequirement a18 = null; PublicKeyCredentialDescriptor a19 = null; PublicKeyCredentialRpEntity a20 = null; PublicKeyCredentialUserEntity a21 = null; getCredential a22 = null; clearCredentialState a23 = null; prepareGetCredential a24 = null; signalCredentialState a25 = null; isSupportedCredential a26 = null; setCredentialOptions a27 = null; addCredentialOption a28 = null; setPreferImmediatelyAvailableCredentials a29 = null; setRequestJson a30 = null; setOrigin a31 = null; setClientDataHash a32 = null; setIsConditional a33 = null; isConditionalMediationAvailable a34 = null; isUserVerifyingPlatformAuthenticatorAvailable a35 = null; parseCreationOptionsFromJSON a36 = null; parseRequestOptionsFromJSON a37 = null; getClientCapabilities a38 = null; signalAllAcceptedCredentials a39 = null; signalCurrentUserDetails a40 = null; signalUnknownCredential a41 = null; getAuthenticationResponseJson a42 = null; getRegistrationResponseJson a43 = null; getClientExtensionResults a44 = null; getAuthenticatorAttachment a45 = null; getCredentialEntries a46 = null; getAuthenticationActions a47 = null; getCallingAppInfo a48 = null; getCredentialOptions a49 = null; getCandidateQueryData a50 = null; getAllowedProviders a51 = null; isSystemProviderRequired a52 = null; getRequestData a53 = null; getCredentialRetrievalData a54 = null; TYPE_PUBLIC_KEY_CREDENTIAL a55 = null; TYPE_PASSWORD_CREDENTIAL a56 = null; TYPE_CUSTOM_CREDENTIAL a57 = null; CREDENTIAL_TYPE_PUBLIC_KEY a58 = null; CREDENTIAL_TYPE_PASSWORD a59 = null; FEATURE_CREDENTIAL_MANAGER a60 = null; FEATURE_PASSKEY a61 = null; PROVIDER_TYPE_CREDENTIAL a62 = null; credential a63 = null; passkey a64 = null; password a65 = null; webauthn a66 = null; android a67 = null; androidx a68 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "CredentialManager", "null", "val", "GetCredentialRequest", "null", "val", "GetCredentialResponse", "null", "val", "CreateCredentialRequest", "null", "val", "CreateCredentialResponse", "null", "val", "GetPasswordOption", "null", "val", "GetPublicKeyCredentialOption", "null", "val", "CreatePasswordRequest", "null", "val", "CreatePublicKeyCredentialRequest", "null", "val", "CreatePublicKeyCredentialResponse", "null", "val", "PublicKeyCredential", "null", "val", "PasswordCredential", "null", "val", "CustomCredential", "null", "val", "Credential", "null", "val", "CredentialOption", "null", "val", "Fido2ApiClient", "null", "val", "PublicKeyCredentialCreationOptions", "null", "val", "PublicKeyCredentialRequestOptions", "null", "val", "AuthenticatorAttestationResponse", "null", "val", "AuthenticatorAssertionResponse", "null", "val", "Passkey", "null", "val", "WebAuthn", "null", "val", "PasskeyManager", "null", "val", "PasskeyCredential", "null", "val", "PasskeyProvider", "null", "val", "CredentialStore", "null", "val", "WebAuthnClient", "null", "val", "Fido2Credential", "null", "val", "Fido2PrivilegedApiClient", "null", "val", "Fido2PendingIntent", "null", "val", "COSEAlgorithmIdentifier", "null", "val", "EC2Algorithm", "null", "val", "RSAAlgorithm", "null", "val", "FidoAppIdExtension", "null", "val", "GoogleKeyHandle", "null", "val", "AuthenticationExtensions", "null", "val", "AuthenticationExtensionsLargeBlobInputs", "null", "val", "AuthenticationExtensionsLargeBlobOutputs", "null", "val", "AuthenticationExtensionsPRFInputs", "null", "val", "AuthenticationExtensionsPRFOutputs", "null", "val", "AuthenticationExtensionsPRFValues", "null", "val", "AuthenticationExtensionsCredPropsOutputs", "null", "val", "CredentialPropertiesOutput", "null", "val", "AuthenticationExtensionsAppIDInputs", "null", "val", "AuthenticationExtensionsAppIDExcludeInputs", "null", "val", "PublicKeyCredentialClientCapabilities", "null", "val", "CredentialProviderInfo", "null", "val", "SignalCredentialStateRequest", "null", "val", "DomException", "null", "val", "AbortError", "null", "val", "ConstraintError", "null", "val", "EncodingError", "null", "val", "InvalidStateError", "null", "val", "NetworkError", "null", "val", "NotAllowedError", "null", "val", "NotReadableError", "null", "val", "SecurityError", "null", "val", "UnknownError", "null", "val", "TimeoutError", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: CredentialManager = null; val a1: GetCredentialRequest = null; val a2: GetCredentialResponse = null; val a3: CreateCredentialRequest = null; val a4: CreateCredentialResponse = null; val a5: GetPasswordOption = null; val a6: GetPublicKeyCredentialOption = null; val a7: CreatePasswordRequest = null; val a8: CreatePublicKeyCredentialRequest = null; val a9: CreatePublicKeyCredentialResponse = null; val a10: PublicKeyCredential = null; val a11: PasswordCredential = null; val a12: CustomCredential = null; val a13: Credential = null; val a14: CredentialOption = null; val a15: Fido2ApiClient = null; val a16: PublicKeyCredentialCreationOptions = null; val a17: PublicKeyCredentialRequestOptions = null; val a18: AuthenticatorAttestationResponse = null; val a19: AuthenticatorAssertionResponse = null; val a20: Passkey = null; val a21: WebAuthn = null; val a22: PasskeyManager = null; val a23: PasskeyCredential = null; val a24: PasskeyProvider = null; val a25: CredentialStore = null; val a26: WebAuthnClient = null; val a27: Fido2Credential = null; val a28: Fido2PrivilegedApiClient = null; val a29: Fido2PendingIntent = null; val a30: COSEAlgorithmIdentifier = null; val a31: EC2Algorithm = null; val a32: RSAAlgorithm = null; val a33: FidoAppIdExtension = null; val a34: GoogleKeyHandle = null; val a35: AuthenticationExtensions = null; val a36: AuthenticationExtensionsLargeBlobInputs = null; val a37: AuthenticationExtensionsLargeBlobOutputs = null; val a38: AuthenticationExtensionsPRFInputs = null; val a39: AuthenticationExtensionsPRFOutputs = null; val a40: AuthenticationExtensionsPRFValues = null; val a41: AuthenticationExtensionsCredPropsOutputs = null; val a42: CredentialPropertiesOutput = null; val a43: AuthenticationExtensionsAppIDInputs = null; val a44: AuthenticationExtensionsAppIDExcludeInputs = null; val a45: PublicKeyCredentialClientCapabilities = null; val a46: CredentialProviderInfo = null; val a47: SignalCredentialStateRequest = null; val a48: DomException = null; val a49: AbortError = null; val a50: ConstraintError = null; val a51: EncodingError = null; val a52: InvalidStateError = null; val a53: NetworkError = null; val a54: NotAllowedError = null; val a55: NotReadableError = null; val a56: SecurityError = null; val a57: UnknownError = null; val a58: TimeoutError = null; val a59: credential = null; val a60: passkey = null; val a61: password = null; val a62: webauthn = null; val a63: android = null; val a64: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: CredentialManager = null; val a1: GetCredentialRequest = null; val a2: GetCredentialResponse = null; val a3: CreateCredentialRequest = null; val a4: CreateCredentialResponse = null; val a5: GetPasswordOption = null; val a6: GetPublicKeyCredentialOption = null; val a7: CreatePasswordRequest = null; val a8: CreatePublicKeyCredentialRequest = null; val a9: CreatePublicKeyCredentialResponse = null; val a10: PublicKeyCredential = null; val a11: PasswordCredential = null; val a12: CustomCredential = null; val a13: Credential = null; val a14: CredentialOption = null; val a15: Fido2ApiClient = null; val a16: PublicKeyCredentialCreationOptions = null; val a17: PublicKeyCredentialRequestOptions = null; val a18: AuthenticatorAttestationResponse = null; val a19: AuthenticatorAssertionResponse = null; val a20: Passkey = null; val a21: WebAuthn = null; val a22: PasskeyManager = null; val a23: PasskeyCredential = null; val a24: PasskeyProvider = null; val a25: CredentialStore = null; val a26: WebAuthnClient = null; val a27: Fido2Credential = null; val a28: Fido2PrivilegedApiClient = null; val a29: Fido2PendingIntent = null; val a30: COSEAlgorithmIdentifier = null; val a31: EC2Algorithm = null; val a32: RSAAlgorithm = null; val a33: FidoAppIdExtension = null; val a34: GoogleKeyHandle = null; val a35: AuthenticationExtensions = null; val a36: AuthenticationExtensionsLargeBlobInputs = null; val a37: AuthenticationExtensionsLargeBlobOutputs = null; val a38: AuthenticationExtensionsPRFInputs = null; val a39: AuthenticationExtensionsPRFOutputs = null; val a40: AuthenticationExtensionsPRFValues = null; val a41: AuthenticationExtensionsCredPropsOutputs = null; val a42: CredentialPropertiesOutput = null; val a43: AuthenticationExtensionsAppIDInputs = null; val a44: AuthenticationExtensionsAppIDExcludeInputs = null; val a45: PublicKeyCredentialClientCapabilities = null; val a46: CredentialProviderInfo = null; val a47: SignalCredentialStateRequest = null; val a48: DomException = null; val a49: AbortError = null; val a50: ConstraintError = null; val a51: EncodingError = null; val a52: InvalidStateError = null; val a53: NetworkError = null; val a54: NotAllowedError = null; val a55: NotReadableError = null; val a56: SecurityError = null; val a57: UnknownError = null; val a58: TimeoutError = null; val a59: credential = null; val a60: passkey = null; val a61: password = null; val a62: webauthn = null; val a63: android = null; val a64: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "GetCredentialException", "null", "val", "CreateCredentialException", "null", "val", "NoCredentialException", "null", "val", "CredentialProviderService", "null", "val", "ProviderGetCredentialRequest", "null", "val", "ProviderCreateCredentialRequest", "null", "val", "BeginGetCredentialRequest", "null", "val", "BeginCreateCredentialRequest", "null", "val", "CallingAppInfo", "null", "val", "CredentialEntry", "null", "val", "PublicKeyCredentialEntry", "null", "val", "ClearCredentialStateRequest", "null", "val", "SignalAllAcceptedCredentialsRequest", "null", "val", "SignalCurrentUserDetailsRequest", "null", "val", "SignalUnknownCredentialRequest", "null", "val", "AuthenticatorTransport", "null", "val", "AttestationConveyancePreference", "null", "val", "UserVerificationRequirement", "null", "val", "ResidentKeyRequirement", "null", "val", "PublicKeyCredentialDescriptor", "null", "val", "PublicKeyCredentialRpEntity", "null", "val", "PublicKeyCredentialUserEntity", "null", "val", "getCredential", "null", "val", "clearCredentialState", "null", "val", "prepareGetCredential", "null", "val", "signalCredentialState", "null", "val", "isSupportedCredential", "null", "val", "setCredentialOptions", "null", "val", "addCredentialOption", "null", "val", "setPreferImmediatelyAvailableCredentials", "null", "val", "setRequestJson", "null", "val", "setOrigin", "null", "val", "setClientDataHash", "null", "val", "setIsConditional", "null", "val", "isConditionalMediationAvailable", "null", "val", "isUserVerifyingPlatformAuthenticatorAvailable", "null", "val", "parseCreationOptionsFromJSON", "null", "val", "parseRequestOptionsFromJSON", "null", "val", "getClientCapabilities", "null", "val", "signalAllAcceptedCredentials", "null", "val", "signalCurrentUserDetails", "null", "val", "signalUnknownCredential", "null", "val", "getAuthenticationResponseJson", "null", "val", "getRegistrationResponseJson", "null", "val", "getClientExtensionResults", "null", "val", "getAuthenticatorAttachment", "null", "val", "getCredentialEntries", "null", "val", "getAuthenticationActions", "null", "val", "getCallingAppInfo", "null", "val", "getCredentialOptions", "null", "val", "getCandidateQueryData", "null", "val", "getAllowedProviders", "null", "val", "isSystemProviderRequired", "null", "val", "getRequestData", "null", "val", "getCredentialRetrievalData", "null", "val", "TYPE_PUBLIC_KEY_CREDENTIAL", "null", "val", "TYPE_PASSWORD_CREDENTIAL", "null", "val", "TYPE_CUSTOM_CREDENTIAL", "null", "val", "CREDENTIAL_TYPE_PUBLIC_KEY", "null", "val", "CREDENTIAL_TYPE_PASSWORD", "null", "val", "FEATURE_CREDENTIAL_MANAGER", "null", "val", "FEATURE_PASSKEY", "null", "val", "PROVIDER_TYPE_CREDENTIAL", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: GetCredentialException = null; val a1: CreateCredentialException = null; val a2: NoCredentialException = null; val a3: CredentialProviderService = null; val a4: ProviderGetCredentialRequest = null; val a5: ProviderCreateCredentialRequest = null; val a6: BeginGetCredentialRequest = null; val a7: BeginCreateCredentialRequest = null; val a8: CallingAppInfo = null; val a9: CredentialEntry = null; val a10: PublicKeyCredentialEntry = null; val a11: ClearCredentialStateRequest = null; val a12: SignalAllAcceptedCredentialsRequest = null; val a13: SignalCurrentUserDetailsRequest = null; val a14: SignalUnknownCredentialRequest = null; val a15: AuthenticatorTransport = null; val a16: AttestationConveyancePreference = null; val a17: UserVerificationRequirement = null; val a18: ResidentKeyRequirement = null; val a19: PublicKeyCredentialDescriptor = null; val a20: PublicKeyCredentialRpEntity = null; val a21: PublicKeyCredentialUserEntity = null; val a22: getCredential = null; val a23: clearCredentialState = null; val a24: prepareGetCredential = null; val a25: signalCredentialState = null; val a26: isSupportedCredential = null; val a27: setCredentialOptions = null; val a28: addCredentialOption = null; val a29: setPreferImmediatelyAvailableCredentials = null; val a30: setRequestJson = null; val a31: setOrigin = null; val a32: setClientDataHash = null; val a33: setIsConditional = null; val a34: isConditionalMediationAvailable = null; val a35: isUserVerifyingPlatformAuthenticatorAvailable = null; val a36: parseCreationOptionsFromJSON = null; val a37: parseRequestOptionsFromJSON = null; val a38: getClientCapabilities = null; val a39: signalAllAcceptedCredentials = null; val a40: signalCurrentUserDetails = null; val a41: signalUnknownCredential = null; val a42: getAuthenticationResponseJson = null; val a43: getRegistrationResponseJson = null; val a44: getClientExtensionResults = null; val a45: getAuthenticatorAttachment = null; val a46: getCredentialEntries = null; val a47: getAuthenticationActions = null; val a48: getCallingAppInfo = null; val a49: getCredentialOptions = null; val a50: getCandidateQueryData = null; val a51: getAllowedProviders = null; val a52: isSystemProviderRequired = null; val a53: getRequestData = null; val a54: getCredentialRetrievalData = null; val a55: TYPE_PUBLIC_KEY_CREDENTIAL = null; val a56: TYPE_PASSWORD_CREDENTIAL = null; val a57: TYPE_CUSTOM_CREDENTIAL = null; val a58: CREDENTIAL_TYPE_PUBLIC_KEY = null; val a59: CREDENTIAL_TYPE_PASSWORD = null; val a60: FEATURE_CREDENTIAL_MANAGER = null; val a61: FEATURE_PASSKEY = null; val a62: PROVIDER_TYPE_CREDENTIAL = null; val a63: credential = null; val a64: passkey = null; val a65: password = null; val a66: webauthn = null; val a67: android = null; val a68: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: GetCredentialException = null; val a1: CreateCredentialException = null; val a2: NoCredentialException = null; val a3: CredentialProviderService = null; val a4: ProviderGetCredentialRequest = null; val a5: ProviderCreateCredentialRequest = null; val a6: BeginGetCredentialRequest = null; val a7: BeginCreateCredentialRequest = null; val a8: CallingAppInfo = null; val a9: CredentialEntry = null; val a10: PublicKeyCredentialEntry = null; val a11: ClearCredentialStateRequest = null; val a12: SignalAllAcceptedCredentialsRequest = null; val a13: SignalCurrentUserDetailsRequest = null; val a14: SignalUnknownCredentialRequest = null; val a15: AuthenticatorTransport = null; val a16: AttestationConveyancePreference = null; val a17: UserVerificationRequirement = null; val a18: ResidentKeyRequirement = null; val a19: PublicKeyCredentialDescriptor = null; val a20: PublicKeyCredentialRpEntity = null; val a21: PublicKeyCredentialUserEntity = null; val a22: getCredential = null; val a23: clearCredentialState = null; val a24: prepareGetCredential = null; val a25: signalCredentialState = null; val a26: isSupportedCredential = null; val a27: setCredentialOptions = null; val a28: addCredentialOption = null; val a29: setPreferImmediatelyAvailableCredentials = null; val a30: setRequestJson = null; val a31: setOrigin = null; val a32: setClientDataHash = null; val a33: setIsConditional = null; val a34: isConditionalMediationAvailable = null; val a35: isUserVerifyingPlatformAuthenticatorAvailable = null; val a36: parseCreationOptionsFromJSON = null; val a37: parseRequestOptionsFromJSON = null; val a38: getClientCapabilities = null; val a39: signalAllAcceptedCredentials = null; val a40: signalCurrentUserDetails = null; val a41: signalUnknownCredential = null; val a42: getAuthenticationResponseJson = null; val a43: getRegistrationResponseJson = null; val a44: getClientExtensionResults = null; val a45: getAuthenticatorAttachment = null; val a46: getCredentialEntries = null; val a47: getAuthenticationActions = null; val a48: getCallingAppInfo = null; val a49: getCredentialOptions = null; val a50: getCandidateQueryData = null; val a51: getAllowedProviders = null; val a52: isSystemProviderRequired = null; val a53: getRequestData = null; val a54: getCredentialRetrievalData = null; val a55: TYPE_PUBLIC_KEY_CREDENTIAL = null; val a56: TYPE_PASSWORD_CREDENTIAL = null; val a57: TYPE_CUSTOM_CREDENTIAL = null; val a58: CREDENTIAL_TYPE_PUBLIC_KEY = null; val a59: CREDENTIAL_TYPE_PASSWORD = null; val a60: FEATURE_CREDENTIAL_MANAGER = null; val a61: FEATURE_PASSKEY = null; val a62: PROVIDER_TYPE_CREDENTIAL = null; val a63: credential = null; val a64: passkey = null; val a65: password = null; val a66: webauthn = null; val a67: android = null; val a68: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun passkey394JsSwiftGroovyObjc() {
        // v0.1.394 passkey audit: JS window dyes as before and PasskeyManager stays plain, Swift PasskeyManager stays plain, Groovy PasskeyManager dyes, ObjC PasskeyManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "PublicKeyCredential", "const", "Credential", "const", "PasswordCredential", "const", "WebAuthn", "const", "Passkey", "const", "Authenticator", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = PublicKeyCredential; const a1 = Credential; const a2 = PasswordCredential; const a3 = WebAuthn; const a4 = Passkey; const a5 = Authenticator; const a6 = PasskeyManager; const a7 = Fido2Credential; const a8 = credential; const a9 = passkey; const a10 = password; const a11 = window; const a12 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PublicKeyCredential; const a1 = Credential; const a2 = PasswordCredential; const a3 = WebAuthn; const a4 = Passkey; const a5 = Authenticator; const a6 = PasskeyManager; const a7 = Fido2Credential; const a8 = credential; const a9 = passkey; const a10 = password; const a11 = window; const a12 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "PublicKeyCredential", "const", "Credential", "const", "PasswordCredential", "const", "WebAuthn", "const", "Passkey", "const", "Authenticator", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = PublicKeyCredential; const a1 = Credential; const a2 = PasswordCredential; const a3 = WebAuthn; const a4 = Passkey; const a5 = Authenticator; const a6 = PasskeyManager; const a7 = Fido2Credential; const a8 = credential; const a9 = passkey; const a10 = password; const a11 = window; const a12 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PublicKeyCredential; const a1 = Credential; const a2 = PasswordCredential; const a3 = WebAuthn; const a4 = Passkey; const a5 = Authenticator; const a6 = PasskeyManager; const a7 = Fido2Credential; const a8 = credential; const a9 = passkey; const a10 = password; const a11 = window; const a12 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "PublicKeyCredential", "let", "Credential", "let", "PasswordCredential", "let", "WebAuthn", "let", "Passkey", "let", "Authenticator", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: PublicKeyCredential = x; let a1: Credential = x; let a2: PasswordCredential = x; let a3: WebAuthn = x; let a4: Passkey = x; let a5: Authenticator = x; let a6: PasskeyManager = x; let a7: Fido2Credential = x; let a8: credential = x; let a9: passkey = x; let a10: password = x; let a11: window = x; let a12: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PublicKeyCredential = x; let a1: Credential = x; let a2: PasswordCredential = x; let a3: WebAuthn = x; let a4: Passkey = x; let a5: Authenticator = x; let a6: PasskeyManager = x; let a7: Fido2Credential = x; let a8: credential = x; let a9: passkey = x; let a10: password = x; let a11: window = x; let a12: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "PublicKeyCredential", "let", "Credential", "let", "PasswordCredential", "let", "WebAuthn", "let", "Passkey", "let", "Authenticator", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: PublicKeyCredential = x; let a1: Credential = x; let a2: PasswordCredential = x; let a3: WebAuthn = x; let a4: Passkey = x; let a5: Authenticator = x; let a6: PasskeyManager = x; let a7: Fido2Credential = x; let a8: credential = x; let a9: passkey = x; let a10: password = x; let a11: window = x; let a12: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PublicKeyCredential = x; let a1: Credential = x; let a2: PasswordCredential = x; let a3: WebAuthn = x; let a4: Passkey = x; let a5: Authenticator = x; let a6: PasskeyManager = x; let a7: Fido2Credential = x; let a8: credential = x; let a9: passkey = x; let a10: password = x; let a11: window = x; let a12: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "ASAuthorizationPlatformPublicKeyCredentialProvider", "var", "ASAuthorizationController", "var", "ASPasskeyCredentialIdentity", "var", "LAContext", "var", "Passkey", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: ASAuthorizationPlatformPublicKeyCredentialProvider = x; var a1: ASAuthorizationController = x; var a2: ASPasskeyCredentialIdentity = x; var a3: LAContext = x; var a4: Passkey = x; var a5: PasskeyManager = x; var a6: Fido2Credential = x; var a7: credential = x; var a8: passkey = x; var a9: password = x; var a10: foundation = x; var a11: authenticationservices = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ASAuthorizationPlatformPublicKeyCredentialProvider = x; var a1: ASAuthorizationController = x; var a2: ASPasskeyCredentialIdentity = x; var a3: LAContext = x; var a4: Passkey = x; var a5: PasskeyManager = x; var a6: Fido2Credential = x; var a7: credential = x; var a8: passkey = x; var a9: password = x; var a10: foundation = x; var a11: authenticationservices = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "ASAuthorizationPlatformPublicKeyCredentialProvider", "var", "ASAuthorizationController", "var", "ASPasskeyCredentialIdentity", "var", "LAContext", "var", "Passkey", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: ASAuthorizationPlatformPublicKeyCredentialProvider = x; var a1: ASAuthorizationController = x; var a2: ASPasskeyCredentialIdentity = x; var a3: LAContext = x; var a4: Passkey = x; var a5: PasskeyManager = x; var a6: Fido2Credential = x; var a7: credential = x; var a8: passkey = x; var a9: password = x; var a10: foundation = x; var a11: authenticationservices = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ASAuthorizationPlatformPublicKeyCredentialProvider = x; var a1: ASAuthorizationController = x; var a2: ASPasskeyCredentialIdentity = x; var a3: LAContext = x; var a4: Passkey = x; var a5: PasskeyManager = x; var a6: Fido2Credential = x; var a7: credential = x; var a8: passkey = x; var a9: password = x; var a10: foundation = x; var a11: authenticationservices = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("CredentialManager", "null", "GetCredentialRequest", "null", "GetCredentialResponse", "null", "CreateCredentialRequest", "null", "CreateCredentialResponse", "null", "GetPasswordOption", "null", "GetPublicKeyCredentialOption", "null", "CreatePasswordRequest", "null", "CreatePublicKeyCredentialRequest", "null", "CreatePublicKeyCredentialResponse", "null", "PublicKeyCredential", "null", "PasswordCredential", "null", "CustomCredential", "null", "Credential", "null", "CredentialOption", "null", "Fido2ApiClient", "null", "PublicKeyCredentialCreationOptions", "null", "PublicKeyCredentialRequestOptions", "null", "AuthenticatorAttestationResponse", "null", "AuthenticatorAssertionResponse", "null", "Passkey", "null", "WebAuthn", "null", "PasskeyManager", "null", "PasskeyCredential", "null", "PasskeyProvider", "null", "CredentialStore", "null", "WebAuthnClient", "null", "Fido2Credential", "null", "Fido2PrivilegedApiClient", "null", "Fido2PendingIntent", "null", "COSEAlgorithmIdentifier", "null", "EC2Algorithm", "null", "RSAAlgorithm", "null", "FidoAppIdExtension", "null", "GoogleKeyHandle", "null", "AuthenticationExtensions", "null", "AuthenticationExtensionsLargeBlobInputs", "null", "AuthenticationExtensionsLargeBlobOutputs", "null", "AuthenticationExtensionsPRFInputs", "null", "AuthenticationExtensionsPRFOutputs", "null", "AuthenticationExtensionsPRFValues", "null", "AuthenticationExtensionsCredPropsOutputs", "null", "CredentialPropertiesOutput", "null", "AuthenticationExtensionsAppIDInputs", "null", "AuthenticationExtensionsAppIDExcludeInputs", "null", "PublicKeyCredentialClientCapabilities", "null", "CredentialProviderInfo", "null", "SignalCredentialStateRequest", "null", "DomException", "null", "AbortError", "null", "ConstraintError", "null", "EncodingError", "null", "InvalidStateError", "null", "NetworkError", "null", "NotAllowedError", "null", "NotReadableError", "null", "SecurityError", "null", "UnknownError", "null", "TimeoutError", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("CredentialManager a0 = null; GetCredentialRequest a1 = null; GetCredentialResponse a2 = null; CreateCredentialRequest a3 = null; CreateCredentialResponse a4 = null; GetPasswordOption a5 = null; GetPublicKeyCredentialOption a6 = null; CreatePasswordRequest a7 = null; CreatePublicKeyCredentialRequest a8 = null; CreatePublicKeyCredentialResponse a9 = null; PublicKeyCredential a10 = null; PasswordCredential a11 = null; CustomCredential a12 = null; Credential a13 = null; CredentialOption a14 = null; Fido2ApiClient a15 = null; PublicKeyCredentialCreationOptions a16 = null; PublicKeyCredentialRequestOptions a17 = null; AuthenticatorAttestationResponse a18 = null; AuthenticatorAssertionResponse a19 = null; Passkey a20 = null; WebAuthn a21 = null; PasskeyManager a22 = null; PasskeyCredential a23 = null; PasskeyProvider a24 = null; CredentialStore a25 = null; WebAuthnClient a26 = null; Fido2Credential a27 = null; Fido2PrivilegedApiClient a28 = null; Fido2PendingIntent a29 = null; COSEAlgorithmIdentifier a30 = null; EC2Algorithm a31 = null; RSAAlgorithm a32 = null; FidoAppIdExtension a33 = null; GoogleKeyHandle a34 = null; AuthenticationExtensions a35 = null; AuthenticationExtensionsLargeBlobInputs a36 = null; AuthenticationExtensionsLargeBlobOutputs a37 = null; AuthenticationExtensionsPRFInputs a38 = null; AuthenticationExtensionsPRFOutputs a39 = null; AuthenticationExtensionsPRFValues a40 = null; AuthenticationExtensionsCredPropsOutputs a41 = null; CredentialPropertiesOutput a42 = null; AuthenticationExtensionsAppIDInputs a43 = null; AuthenticationExtensionsAppIDExcludeInputs a44 = null; PublicKeyCredentialClientCapabilities a45 = null; CredentialProviderInfo a46 = null; SignalCredentialStateRequest a47 = null; DomException a48 = null; AbortError a49 = null; ConstraintError a50 = null; EncodingError a51 = null; InvalidStateError a52 = null; NetworkError a53 = null; NotAllowedError a54 = null; NotReadableError a55 = null; SecurityError a56 = null; UnknownError a57 = null; TimeoutError a58 = null; credential a59 = null; passkey a60 = null; password a61 = null; webauthn a62 = null; android a63 = null; androidx a64 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("CredentialManager a0 = null; GetCredentialRequest a1 = null; GetCredentialResponse a2 = null; CreateCredentialRequest a3 = null; CreateCredentialResponse a4 = null; GetPasswordOption a5 = null; GetPublicKeyCredentialOption a6 = null; CreatePasswordRequest a7 = null; CreatePublicKeyCredentialRequest a8 = null; CreatePublicKeyCredentialResponse a9 = null; PublicKeyCredential a10 = null; PasswordCredential a11 = null; CustomCredential a12 = null; Credential a13 = null; CredentialOption a14 = null; Fido2ApiClient a15 = null; PublicKeyCredentialCreationOptions a16 = null; PublicKeyCredentialRequestOptions a17 = null; AuthenticatorAttestationResponse a18 = null; AuthenticatorAssertionResponse a19 = null; Passkey a20 = null; WebAuthn a21 = null; PasskeyManager a22 = null; PasskeyCredential a23 = null; PasskeyProvider a24 = null; CredentialStore a25 = null; WebAuthnClient a26 = null; Fido2Credential a27 = null; Fido2PrivilegedApiClient a28 = null; Fido2PendingIntent a29 = null; COSEAlgorithmIdentifier a30 = null; EC2Algorithm a31 = null; RSAAlgorithm a32 = null; FidoAppIdExtension a33 = null; GoogleKeyHandle a34 = null; AuthenticationExtensions a35 = null; AuthenticationExtensionsLargeBlobInputs a36 = null; AuthenticationExtensionsLargeBlobOutputs a37 = null; AuthenticationExtensionsPRFInputs a38 = null; AuthenticationExtensionsPRFOutputs a39 = null; AuthenticationExtensionsPRFValues a40 = null; AuthenticationExtensionsCredPropsOutputs a41 = null; CredentialPropertiesOutput a42 = null; AuthenticationExtensionsAppIDInputs a43 = null; AuthenticationExtensionsAppIDExcludeInputs a44 = null; PublicKeyCredentialClientCapabilities a45 = null; CredentialProviderInfo a46 = null; SignalCredentialStateRequest a47 = null; DomException a48 = null; AbortError a49 = null; ConstraintError a50 = null; EncodingError a51 = null; InvalidStateError a52 = null; NetworkError a53 = null; NotAllowedError a54 = null; NotReadableError a55 = null; SecurityError a56 = null; UnknownError a57 = null; TimeoutError a58 = null; credential a59 = null; passkey a60 = null; password a61 = null; webauthn a62 = null; android a63 = null; androidx a64 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("GetCredentialException", "null", "CreateCredentialException", "null", "NoCredentialException", "null", "CredentialProviderService", "null", "ProviderGetCredentialRequest", "null", "ProviderCreateCredentialRequest", "null", "BeginGetCredentialRequest", "null", "BeginCreateCredentialRequest", "null", "CallingAppInfo", "null", "CredentialEntry", "null", "PublicKeyCredentialEntry", "null", "ClearCredentialStateRequest", "null", "SignalAllAcceptedCredentialsRequest", "null", "SignalCurrentUserDetailsRequest", "null", "SignalUnknownCredentialRequest", "null", "AuthenticatorTransport", "null", "AttestationConveyancePreference", "null", "UserVerificationRequirement", "null", "ResidentKeyRequirement", "null", "PublicKeyCredentialDescriptor", "null", "PublicKeyCredentialRpEntity", "null", "PublicKeyCredentialUserEntity", "null", "getCredential", "null", "clearCredentialState", "null", "prepareGetCredential", "null", "signalCredentialState", "null", "isSupportedCredential", "null", "setCredentialOptions", "null", "addCredentialOption", "null", "setPreferImmediatelyAvailableCredentials", "null", "setRequestJson", "null", "setOrigin", "null", "setClientDataHash", "null", "setIsConditional", "null", "isConditionalMediationAvailable", "null", "isUserVerifyingPlatformAuthenticatorAvailable", "null", "parseCreationOptionsFromJSON", "null", "parseRequestOptionsFromJSON", "null", "getClientCapabilities", "null", "signalAllAcceptedCredentials", "null", "signalCurrentUserDetails", "null", "signalUnknownCredential", "null", "getAuthenticationResponseJson", "null", "getRegistrationResponseJson", "null", "getClientExtensionResults", "null", "getAuthenticatorAttachment", "null", "getCredentialEntries", "null", "getAuthenticationActions", "null", "getCallingAppInfo", "null", "getCredentialOptions", "null", "getCandidateQueryData", "null", "getAllowedProviders", "null", "isSystemProviderRequired", "null", "getRequestData", "null", "getCredentialRetrievalData", "null", "TYPE_PUBLIC_KEY_CREDENTIAL", "null", "TYPE_PASSWORD_CREDENTIAL", "null", "TYPE_CUSTOM_CREDENTIAL", "null", "CREDENTIAL_TYPE_PUBLIC_KEY", "null", "CREDENTIAL_TYPE_PASSWORD", "null", "FEATURE_CREDENTIAL_MANAGER", "null", "FEATURE_PASSKEY", "null", "PROVIDER_TYPE_CREDENTIAL", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("GetCredentialException a0 = null; CreateCredentialException a1 = null; NoCredentialException a2 = null; CredentialProviderService a3 = null; ProviderGetCredentialRequest a4 = null; ProviderCreateCredentialRequest a5 = null; BeginGetCredentialRequest a6 = null; BeginCreateCredentialRequest a7 = null; CallingAppInfo a8 = null; CredentialEntry a9 = null; PublicKeyCredentialEntry a10 = null; ClearCredentialStateRequest a11 = null; SignalAllAcceptedCredentialsRequest a12 = null; SignalCurrentUserDetailsRequest a13 = null; SignalUnknownCredentialRequest a14 = null; AuthenticatorTransport a15 = null; AttestationConveyancePreference a16 = null; UserVerificationRequirement a17 = null; ResidentKeyRequirement a18 = null; PublicKeyCredentialDescriptor a19 = null; PublicKeyCredentialRpEntity a20 = null; PublicKeyCredentialUserEntity a21 = null; getCredential a22 = null; clearCredentialState a23 = null; prepareGetCredential a24 = null; signalCredentialState a25 = null; isSupportedCredential a26 = null; setCredentialOptions a27 = null; addCredentialOption a28 = null; setPreferImmediatelyAvailableCredentials a29 = null; setRequestJson a30 = null; setOrigin a31 = null; setClientDataHash a32 = null; setIsConditional a33 = null; isConditionalMediationAvailable a34 = null; isUserVerifyingPlatformAuthenticatorAvailable a35 = null; parseCreationOptionsFromJSON a36 = null; parseRequestOptionsFromJSON a37 = null; getClientCapabilities a38 = null; signalAllAcceptedCredentials a39 = null; signalCurrentUserDetails a40 = null; signalUnknownCredential a41 = null; getAuthenticationResponseJson a42 = null; getRegistrationResponseJson a43 = null; getClientExtensionResults a44 = null; getAuthenticatorAttachment a45 = null; getCredentialEntries a46 = null; getAuthenticationActions a47 = null; getCallingAppInfo a48 = null; getCredentialOptions a49 = null; getCandidateQueryData a50 = null; getAllowedProviders a51 = null; isSystemProviderRequired a52 = null; getRequestData a53 = null; getCredentialRetrievalData a54 = null; TYPE_PUBLIC_KEY_CREDENTIAL a55 = null; TYPE_PASSWORD_CREDENTIAL a56 = null; TYPE_CUSTOM_CREDENTIAL a57 = null; CREDENTIAL_TYPE_PUBLIC_KEY a58 = null; CREDENTIAL_TYPE_PASSWORD a59 = null; FEATURE_CREDENTIAL_MANAGER a60 = null; FEATURE_PASSKEY a61 = null; PROVIDER_TYPE_CREDENTIAL a62 = null; credential a63 = null; passkey a64 = null; password a65 = null; webauthn a66 = null; android a67 = null; androidx a68 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("GetCredentialException a0 = null; CreateCredentialException a1 = null; NoCredentialException a2 = null; CredentialProviderService a3 = null; ProviderGetCredentialRequest a4 = null; ProviderCreateCredentialRequest a5 = null; BeginGetCredentialRequest a6 = null; BeginCreateCredentialRequest a7 = null; CallingAppInfo a8 = null; CredentialEntry a9 = null; PublicKeyCredentialEntry a10 = null; ClearCredentialStateRequest a11 = null; SignalAllAcceptedCredentialsRequest a12 = null; SignalCurrentUserDetailsRequest a13 = null; SignalUnknownCredentialRequest a14 = null; AuthenticatorTransport a15 = null; AttestationConveyancePreference a16 = null; UserVerificationRequirement a17 = null; ResidentKeyRequirement a18 = null; PublicKeyCredentialDescriptor a19 = null; PublicKeyCredentialRpEntity a20 = null; PublicKeyCredentialUserEntity a21 = null; getCredential a22 = null; clearCredentialState a23 = null; prepareGetCredential a24 = null; signalCredentialState a25 = null; isSupportedCredential a26 = null; setCredentialOptions a27 = null; addCredentialOption a28 = null; setPreferImmediatelyAvailableCredentials a29 = null; setRequestJson a30 = null; setOrigin a31 = null; setClientDataHash a32 = null; setIsConditional a33 = null; isConditionalMediationAvailable a34 = null; isUserVerifyingPlatformAuthenticatorAvailable a35 = null; parseCreationOptionsFromJSON a36 = null; parseRequestOptionsFromJSON a37 = null; getClientCapabilities a38 = null; signalAllAcceptedCredentials a39 = null; signalCurrentUserDetails a40 = null; signalUnknownCredential a41 = null; getAuthenticationResponseJson a42 = null; getRegistrationResponseJson a43 = null; getClientExtensionResults a44 = null; getAuthenticatorAttachment a45 = null; getCredentialEntries a46 = null; getAuthenticationActions a47 = null; getCallingAppInfo a48 = null; getCredentialOptions a49 = null; getCandidateQueryData a50 = null; getAllowedProviders a51 = null; isSystemProviderRequired a52 = null; getRequestData a53 = null; getCredentialRetrievalData a54 = null; TYPE_PUBLIC_KEY_CREDENTIAL a55 = null; TYPE_PASSWORD_CREDENTIAL a56 = null; TYPE_CUSTOM_CREDENTIAL a57 = null; CREDENTIAL_TYPE_PUBLIC_KEY a58 = null; CREDENTIAL_TYPE_PASSWORD a59 = null; FEATURE_CREDENTIAL_MANAGER a60 = null; FEATURE_PASSKEY a61 = null; PROVIDER_TYPE_CREDENTIAL a62 = null; credential a63 = null; passkey a64 = null; password a65 = null; webauthn a66 = null; android a67 = null; androidx a68 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("ASAuthorizationPlatformPublicKeyCredentialProvider", "nil", "LAContext", "nil", "ASPasskeyCredentialIdentity", "nil", "Passkey", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("ASAuthorizationPlatformPublicKeyCredentialProvider *a0 = nil; LAContext *a1 = nil; ASPasskeyCredentialIdentity *a2 = nil; Passkey *a3 = nil; PasskeyManager *a4 = nil; Fido2Credential *a5 = nil; credential *a6 = nil; passkey *a7 = nil; password *a8 = nil; foundation *a9 = nil; authenticationservices *a10 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("ASAuthorizationPlatformPublicKeyCredentialProvider *a0 = nil; LAContext *a1 = nil; ASPasskeyCredentialIdentity *a2 = nil; Passkey *a3 = nil; PasskeyManager *a4 = nil; Fido2Credential *a5 = nil; credential *a6 = nil; passkey *a7 = nil; password *a8 = nil; foundation *a9 = nil; authenticationservices *a10 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("ASAuthorizationPlatformPublicKeyCredentialProvider", "nil", "LAContext", "nil", "ASPasskeyCredentialIdentity", "nil", "Passkey", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("ASAuthorizationPlatformPublicKeyCredentialProvider *a0 = nil; LAContext *a1 = nil; ASPasskeyCredentialIdentity *a2 = nil; Passkey *a3 = nil; PasskeyManager *a4 = nil; Fido2Credential *a5 = nil; credential *a6 = nil; passkey *a7 = nil; password *a8 = nil; foundation *a9 = nil; authenticationservices *a10 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("ASAuthorizationPlatformPublicKeyCredentialProvider *a0 = nil; LAContext *a1 = nil; ASPasskeyCredentialIdentity *a2 = nil; Passkey *a3 = nil; PasskeyManager *a4 = nil; Fido2Credential *a5 = nil; credential *a6 = nil; passkey *a7 = nil; password *a8 = nil; foundation *a9 = nil; authenticationservices *a10 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun passkey394DartCsHtmlPythonConfirm() {
        // v0.1.394 passkey audit: Dart PasskeyManager stays plain, C# PasskeyManager stays plain and UserConsentVerifier dyes as before; HTML data-passkey and passkey dye as before, Python PasskeyManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "PasskeyAuthenticator", "var", "LocalAuthentication", "var", "PublicKeyCredential", "var", "Credential", "var", "Passkey", "var", "Passkeys", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: PasskeyAuthenticator = x; var a1: LocalAuthentication = x; var a2: PublicKeyCredential = x; var a3: Credential = x; var a4: Passkey = x; var a5: Passkeys = x; var a6: PasskeyManager = x; var a7: Fido2Credential = x; var a8: credential = x; var a9: passkey = x; var a10: password = x; var a11: flutter = x; var a12: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PasskeyAuthenticator = x; var a1: LocalAuthentication = x; var a2: PublicKeyCredential = x; var a3: Credential = x; var a4: Passkey = x; var a5: Passkeys = x; var a6: PasskeyManager = x; var a7: Fido2Credential = x; var a8: credential = x; var a9: passkey = x; var a10: password = x; var a11: flutter = x; var a12: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "PasskeyAuthenticator", "var", "LocalAuthentication", "var", "PublicKeyCredential", "var", "Credential", "var", "Passkey", "var", "Passkeys", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: PasskeyAuthenticator = x; var a1: LocalAuthentication = x; var a2: PublicKeyCredential = x; var a3: Credential = x; var a4: Passkey = x; var a5: Passkeys = x; var a6: PasskeyManager = x; var a7: Fido2Credential = x; var a8: credential = x; var a9: passkey = x; var a10: password = x; var a11: flutter = x; var a12: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PasskeyAuthenticator = x; var a1: LocalAuthentication = x; var a2: PublicKeyCredential = x; var a3: Credential = x; var a4: Passkey = x; var a5: Passkeys = x; var a6: PasskeyManager = x; var a7: Fido2Credential = x; var a8: credential = x; var a9: passkey = x; var a10: password = x; var a11: flutter = x; var a12: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("CredentialManager", "null", "PasswordCredential", "null", "KeyCredentialManager", "null", "UserConsentVerifier", "null", "PublicKeyCredential", "null", "Passkey", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("CredentialManager a0 = null; PasswordCredential a1 = null; KeyCredentialManager a2 = null; UserConsentVerifier a3 = null; PublicKeyCredential a4 = null; Passkey a5 = null; PasskeyManager a6 = null; Fido2Credential a7 = null; credential a8 = null; passkey a9 = null; password a10 = null; windows a11 = null; system a12 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("CredentialManager a0 = null; PasswordCredential a1 = null; KeyCredentialManager a2 = null; UserConsentVerifier a3 = null; PublicKeyCredential a4 = null; Passkey a5 = null; PasskeyManager a6 = null; Fido2Credential a7 = null; credential a8 = null; passkey a9 = null; password a10 = null; windows a11 = null; system a12 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("CredentialManager", "null", "PasswordCredential", "null", "KeyCredentialManager", "null", "UserConsentVerifier", "null", "PublicKeyCredential", "null", "Passkey", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("CredentialManager a0 = null; PasswordCredential a1 = null; KeyCredentialManager a2 = null; UserConsentVerifier a3 = null; PublicKeyCredential a4 = null; Passkey a5 = null; PasskeyManager a6 = null; Fido2Credential a7 = null; credential a8 = null; passkey a9 = null; password a10 = null; windows a11 = null; system a12 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("CredentialManager a0 = null; PasswordCredential a1 = null; KeyCredentialManager a2 = null; UserConsentVerifier a3 = null; PublicKeyCredential a4 = null; Passkey a5 = null; PasskeyManager a6 = null; Fido2Credential a7 = null; credential a8 = null; passkey a9 = null; password a10 = null; windows a11 = null; system a12 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-passkey", "passkey", "</div", "<script", "</script"),
            keywords("<div data-passkey=\"app\" passkey=\"x\"></div><script>const a = credential;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-passkey=\"app\" passkey=\"x\"></div><script>const a = credential;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-passkey", "passkey", "</div", "<script", "</script"),
            keywords("<div data-passkey=\"app\" passkey=\"x\"></div><script>const a = credential;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-passkey=\"app\" passkey=\"x\"></div><script>const a = credential;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = PasskeyManager\nb = PublicKeyCredential\nc = Fido2Credential\nd = credential\ne = passkey\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PasskeyManager\nb = PublicKeyCredential\nc = Fido2Credential\nd = credential\ne = passkey\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = PasskeyManager\nb = PublicKeyCredential\nc = Fido2Credential\nd = credential\ne = passkey\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PasskeyManager\nb = PublicKeyCredential\nc = Fido2Credential\nd = credential\ne = passkey\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: PasskeyManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PasskeyManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 394\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 394\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 394\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 394\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = PasskeyManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PasskeyManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 394; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 394; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 394\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 394\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 394\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 394\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 394; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 394; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 394; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 394; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: PasskeyManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PasskeyManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 394\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 394\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 394\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 394\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = PasskeyManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PasskeyManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 394; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 394; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 394\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 394\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 394\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 394\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 394; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 394; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 394; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 394; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("PasskeyManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PasskeyManager true", SyntaxLanguage.PLAIN)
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
            keywords("PasskeyManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PasskeyManager true", SyntaxLanguage.PLAIN)
        )
    }
}
