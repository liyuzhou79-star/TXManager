package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageRcsTest: rcs audit tests
 * in v0.1.410 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageRcsTest {

    @Test
    fun rcs410KotlinJavaScala() {
        // v0.1.410 rcs audit: Kotlin RcsUceAdapter and FEATURE_TELEPHONY_IMS, Java getUceAdapter, Scala RcsUceAdapter, TelephonyManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "TelephonyManager", "val", "SmsManager", "val", "SubscriptionManager", "val", "EuiccManager", "val", "CallScreeningService", "val", "TelecomManager", "val", "RcsUceAdapter", "val", "ImsManager", "val", "ImsMmTelManager", "val", "ImsRcsManager", "val", "SipManager", "val", "SipProfile", "val", "SipAudioCall", "val", "SipSession", "val", "SipErrorCode", "val", "SipException", "val", "MmTelFeature", "val", "RcsFeature", "val", "ImsFeature", "val", "ImsService", "val", "ProvisioningManager", "val", "RcsContactUceCapability", "val", "RcsContactPresenceTuple", "val", "SipDetails", "val", "SipTransport", "val", "FeatureTagState", "val", "ImsStateCallback", "val", "ImsRegistrationAttributes", "val", "ImsException", "val", "ImsReasonInfo", "val", "ImsCallProfile", "val", "ImsStreamMediaProfile", "val", "CapabilityChangeRequest", "val", "RegistrationManager", "val", "getUceAdapter", "val", "registerImsStateCallback", "val", "unregisterImsStateCallback", "val", "isVoWiFiSettingEnabled", "val", "setVoWiFiSettingEnabled", "val", "isCrossSimCallingEnabled", "val", "setCrossSimCallingEnabled", "val", "getRegistrationState", "val", "requestCapabilities", "val", "publishCapabilities", "val", "makeAudioCall", "val", "takeAudioCall", "val", "createSipSession", "val", "isVoipSupported", "val", "isApiSupported", "val", "isSipWifiOnly", "val", "isImsRegistered", "val", "getImsRegistrationTech", "val", "isRcsProvisionedOnDevice", "val", "getProvisioningIntValue", "val", "FEATURE_TELEPHONY_IMS", "val", "FEATURE_TELEPHONY_SIP", "val", "FEATURE_TELEPHONY_SIP_VOIP", "val", "CAPABILITY_TYPE_VOICE", "val", "CAPABILITY_TYPE_VIDEO", "val", "CAPABILITY_TYPE_UT", "val", "CAPABILITY_TYPE_SMS", "val", "CAPABILITY_TYPE_PRESENCE_UCE", "val", "CAPABILITY_TYPE_OPTIONS_UCE", "val", "IMS_REGISTRATION_TECH_LTE", "val", "IMS_REGISTRATION_TECH_IWLAN", "val", "IMS_REGISTRATION_TECH_NR", "val", "WIFI_MODE_WIFI_ONLY", "val", "WIFI_MODE_CELLULAR_PREFERRED", "val", "WIFI_MODE_WIFI_PREFERRED", "val", "ACTION_SIP_INCOMING_CALL", "val", "FEATURE_TAG_MMTEL", "val", "FEATURE_TAG_CHAT_IM", "val", "FEATURE_TAG_FILE_TRANSFER", "val", "FEATURE_TAG_GEOLOCATION_PUSH", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: TelephonyManager = x; val a1: SmsManager = x; val a2: SubscriptionManager = x; val a3: EuiccManager = x; val a4: CallScreeningService = x; val a5: TelecomManager = x; val a6: RcsUceAdapter = x; val a7: ImsManager = x; val a8: ImsMmTelManager = x; val a9: ImsRcsManager = x; val a10: SipManager = x; val a11: SipProfile = x; val a12: SipAudioCall = x; val a13: SipSession = x; val a14: SipErrorCode = x; val a15: SipException = x; val a16: MmTelFeature = x; val a17: RcsFeature = x; val a18: ImsFeature = x; val a19: ImsService = x; val a20: ProvisioningManager = x; val a21: RcsContactUceCapability = x; val a22: RcsContactPresenceTuple = x; val a23: SipDetails = x; val a24: SipTransport = x; val a25: FeatureTagState = x; val a26: ImsStateCallback = x; val a27: ImsRegistrationAttributes = x; val a28: ImsException = x; val a29: ImsReasonInfo = x; val a30: ImsCallProfile = x; val a31: ImsStreamMediaProfile = x; val a32: CapabilityChangeRequest = x; val a33: RegistrationManager = x; val a34: getUceAdapter = x; val a35: registerImsStateCallback = x; val a36: unregisterImsStateCallback = x; val a37: isVoWiFiSettingEnabled = x; val a38: setVoWiFiSettingEnabled = x; val a39: isCrossSimCallingEnabled = x; val a40: setCrossSimCallingEnabled = x; val a41: getRegistrationState = x; val a42: requestCapabilities = x; val a43: publishCapabilities = x; val a44: makeAudioCall = x; val a45: takeAudioCall = x; val a46: createSipSession = x; val a47: isVoipSupported = x; val a48: isApiSupported = x; val a49: isSipWifiOnly = x; val a50: isImsRegistered = x; val a51: getImsRegistrationTech = x; val a52: isRcsProvisionedOnDevice = x; val a53: getProvisioningIntValue = x; val a54: FEATURE_TELEPHONY_IMS = x; val a55: FEATURE_TELEPHONY_SIP = x; val a56: FEATURE_TELEPHONY_SIP_VOIP = x; val a57: CAPABILITY_TYPE_VOICE = x; val a58: CAPABILITY_TYPE_VIDEO = x; val a59: CAPABILITY_TYPE_UT = x; val a60: CAPABILITY_TYPE_SMS = x; val a61: CAPABILITY_TYPE_PRESENCE_UCE = x; val a62: CAPABILITY_TYPE_OPTIONS_UCE = x; val a63: IMS_REGISTRATION_TECH_LTE = x; val a64: IMS_REGISTRATION_TECH_IWLAN = x; val a65: IMS_REGISTRATION_TECH_NR = x; val a66: WIFI_MODE_WIFI_ONLY = x; val a67: WIFI_MODE_CELLULAR_PREFERRED = x; val a68: WIFI_MODE_WIFI_PREFERRED = x; val a69: ACTION_SIP_INCOMING_CALL = x; val a70: FEATURE_TAG_MMTEL = x; val a71: FEATURE_TAG_CHAT_IM = x; val a72: FEATURE_TAG_FILE_TRANSFER = x; val a73: FEATURE_TAG_GEOLOCATION_PUSH = x; val a74: rcs = x; val a75: ims = x; val a76: sip = x; val a77: volte = x; val a78: vowifi = x; val a79: presence = x; val a80: uce = x; val a81: telephony = x; val a82: registration = x; val a83: capability = x; val a84: publish = x; val a85: android = x; val a86: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: TelephonyManager = x; val a1: SmsManager = x; val a2: SubscriptionManager = x; val a3: EuiccManager = x; val a4: CallScreeningService = x; val a5: TelecomManager = x; val a6: RcsUceAdapter = x; val a7: ImsManager = x; val a8: ImsMmTelManager = x; val a9: ImsRcsManager = x; val a10: SipManager = x; val a11: SipProfile = x; val a12: SipAudioCall = x; val a13: SipSession = x; val a14: SipErrorCode = x; val a15: SipException = x; val a16: MmTelFeature = x; val a17: RcsFeature = x; val a18: ImsFeature = x; val a19: ImsService = x; val a20: ProvisioningManager = x; val a21: RcsContactUceCapability = x; val a22: RcsContactPresenceTuple = x; val a23: SipDetails = x; val a24: SipTransport = x; val a25: FeatureTagState = x; val a26: ImsStateCallback = x; val a27: ImsRegistrationAttributes = x; val a28: ImsException = x; val a29: ImsReasonInfo = x; val a30: ImsCallProfile = x; val a31: ImsStreamMediaProfile = x; val a32: CapabilityChangeRequest = x; val a33: RegistrationManager = x; val a34: getUceAdapter = x; val a35: registerImsStateCallback = x; val a36: unregisterImsStateCallback = x; val a37: isVoWiFiSettingEnabled = x; val a38: setVoWiFiSettingEnabled = x; val a39: isCrossSimCallingEnabled = x; val a40: setCrossSimCallingEnabled = x; val a41: getRegistrationState = x; val a42: requestCapabilities = x; val a43: publishCapabilities = x; val a44: makeAudioCall = x; val a45: takeAudioCall = x; val a46: createSipSession = x; val a47: isVoipSupported = x; val a48: isApiSupported = x; val a49: isSipWifiOnly = x; val a50: isImsRegistered = x; val a51: getImsRegistrationTech = x; val a52: isRcsProvisionedOnDevice = x; val a53: getProvisioningIntValue = x; val a54: FEATURE_TELEPHONY_IMS = x; val a55: FEATURE_TELEPHONY_SIP = x; val a56: FEATURE_TELEPHONY_SIP_VOIP = x; val a57: CAPABILITY_TYPE_VOICE = x; val a58: CAPABILITY_TYPE_VIDEO = x; val a59: CAPABILITY_TYPE_UT = x; val a60: CAPABILITY_TYPE_SMS = x; val a61: CAPABILITY_TYPE_PRESENCE_UCE = x; val a62: CAPABILITY_TYPE_OPTIONS_UCE = x; val a63: IMS_REGISTRATION_TECH_LTE = x; val a64: IMS_REGISTRATION_TECH_IWLAN = x; val a65: IMS_REGISTRATION_TECH_NR = x; val a66: WIFI_MODE_WIFI_ONLY = x; val a67: WIFI_MODE_CELLULAR_PREFERRED = x; val a68: WIFI_MODE_WIFI_PREFERRED = x; val a69: ACTION_SIP_INCOMING_CALL = x; val a70: FEATURE_TAG_MMTEL = x; val a71: FEATURE_TAG_CHAT_IM = x; val a72: FEATURE_TAG_FILE_TRANSFER = x; val a73: FEATURE_TAG_GEOLOCATION_PUSH = x; val a74: rcs = x; val a75: ims = x; val a76: sip = x; val a77: volte = x; val a78: vowifi = x; val a79: presence = x; val a80: uce = x; val a81: telephony = x; val a82: registration = x; val a83: capability = x; val a84: publish = x; val a85: android = x; val a86: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: RcsMessageStore = x; val a1: RcsMessage = x; val a2: RcsIncomingMessage = x; val a3: RcsOutgoingMessage = x; val a4: RcsParticipant = x; val a5: RcsGroupThread = x; val a6: PresenceTuple = x; val a7: ImsCallSession = x; val a8: RcsManager = x; val a9: VolteManager = x; val a10: WifiCallingManager = x; val a11: getRcsManager = x; val a12: setRcsSetting = x; val a13: REGISTRATION_STATE_REGISTERED = x; val a14: PUBLISH_STATE_OK = x; val a15: UCE_PUBLISH_STATE_OK = x; val a16: MmTelCapabilities = x; val a17: RcsImsCapabilities = x; val a18: rcs = x; val a19: ims = x; val a20: sip = x; val a21: volte = x; val a22: vowifi = x; val a23: presence = x; val a24: uce = x; val a25: telephony = x; val a26: registration = x; val a27: capability = x; val a28: publish = x; val a29: android = x; val a30: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: RcsMessageStore = x; val a1: RcsMessage = x; val a2: RcsIncomingMessage = x; val a3: RcsOutgoingMessage = x; val a4: RcsParticipant = x; val a5: RcsGroupThread = x; val a6: PresenceTuple = x; val a7: ImsCallSession = x; val a8: RcsManager = x; val a9: VolteManager = x; val a10: WifiCallingManager = x; val a11: getRcsManager = x; val a12: setRcsSetting = x; val a13: REGISTRATION_STATE_REGISTERED = x; val a14: PUBLISH_STATE_OK = x; val a15: UCE_PUBLISH_STATE_OK = x; val a16: MmTelCapabilities = x; val a17: RcsImsCapabilities = x; val a18: rcs = x; val a19: ims = x; val a20: sip = x; val a21: volte = x; val a22: vowifi = x; val a23: presence = x; val a24: uce = x; val a25: telephony = x; val a26: registration = x; val a27: capability = x; val a28: publish = x; val a29: android = x; val a30: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("TelephonyManager", "null", "SmsManager", "null", "SubscriptionManager", "null", "EuiccManager", "null", "CallScreeningService", "null", "TelecomManager", "null", "RcsUceAdapter", "null", "ImsManager", "null", "ImsMmTelManager", "null", "ImsRcsManager", "null", "SipManager", "null", "SipProfile", "null", "SipAudioCall", "null", "SipSession", "null", "SipErrorCode", "null", "SipException", "null", "MmTelFeature", "null", "RcsFeature", "null", "ImsFeature", "null", "ImsService", "null", "ProvisioningManager", "null", "RcsContactUceCapability", "null", "RcsContactPresenceTuple", "null", "SipDetails", "null", "SipTransport", "null", "FeatureTagState", "null", "ImsStateCallback", "null", "ImsRegistrationAttributes", "null", "ImsException", "null", "ImsReasonInfo", "null", "ImsCallProfile", "null", "ImsStreamMediaProfile", "null", "CapabilityChangeRequest", "null", "RegistrationManager", "null", "getUceAdapter", "null", "registerImsStateCallback", "null", "unregisterImsStateCallback", "null", "isVoWiFiSettingEnabled", "null", "setVoWiFiSettingEnabled", "null", "isCrossSimCallingEnabled", "null", "setCrossSimCallingEnabled", "null", "getRegistrationState", "null", "requestCapabilities", "null", "publishCapabilities", "null", "makeAudioCall", "null", "takeAudioCall", "null", "createSipSession", "null", "isVoipSupported", "null", "isApiSupported", "null", "isSipWifiOnly", "null", "isImsRegistered", "null", "getImsRegistrationTech", "null", "isRcsProvisionedOnDevice", "null", "getProvisioningIntValue", "null", "FEATURE_TELEPHONY_IMS", "null", "FEATURE_TELEPHONY_SIP", "null", "FEATURE_TELEPHONY_SIP_VOIP", "null", "CAPABILITY_TYPE_VOICE", "null", "CAPABILITY_TYPE_VIDEO", "null", "CAPABILITY_TYPE_UT", "null", "CAPABILITY_TYPE_SMS", "null", "CAPABILITY_TYPE_PRESENCE_UCE", "null", "CAPABILITY_TYPE_OPTIONS_UCE", "null", "IMS_REGISTRATION_TECH_LTE", "null", "IMS_REGISTRATION_TECH_IWLAN", "null", "IMS_REGISTRATION_TECH_NR", "null", "WIFI_MODE_WIFI_ONLY", "null", "WIFI_MODE_CELLULAR_PREFERRED", "null", "WIFI_MODE_WIFI_PREFERRED", "null", "ACTION_SIP_INCOMING_CALL", "null", "FEATURE_TAG_MMTEL", "null", "FEATURE_TAG_CHAT_IM", "null", "FEATURE_TAG_FILE_TRANSFER", "null", "FEATURE_TAG_GEOLOCATION_PUSH", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("TelephonyManager a0 = null; SmsManager a1 = null; SubscriptionManager a2 = null; EuiccManager a3 = null; CallScreeningService a4 = null; TelecomManager a5 = null; RcsUceAdapter a6 = null; ImsManager a7 = null; ImsMmTelManager a8 = null; ImsRcsManager a9 = null; SipManager a10 = null; SipProfile a11 = null; SipAudioCall a12 = null; SipSession a13 = null; SipErrorCode a14 = null; SipException a15 = null; MmTelFeature a16 = null; RcsFeature a17 = null; ImsFeature a18 = null; ImsService a19 = null; ProvisioningManager a20 = null; RcsContactUceCapability a21 = null; RcsContactPresenceTuple a22 = null; SipDetails a23 = null; SipTransport a24 = null; FeatureTagState a25 = null; ImsStateCallback a26 = null; ImsRegistrationAttributes a27 = null; ImsException a28 = null; ImsReasonInfo a29 = null; ImsCallProfile a30 = null; ImsStreamMediaProfile a31 = null; CapabilityChangeRequest a32 = null; RegistrationManager a33 = null; getUceAdapter a34 = null; registerImsStateCallback a35 = null; unregisterImsStateCallback a36 = null; isVoWiFiSettingEnabled a37 = null; setVoWiFiSettingEnabled a38 = null; isCrossSimCallingEnabled a39 = null; setCrossSimCallingEnabled a40 = null; getRegistrationState a41 = null; requestCapabilities a42 = null; publishCapabilities a43 = null; makeAudioCall a44 = null; takeAudioCall a45 = null; createSipSession a46 = null; isVoipSupported a47 = null; isApiSupported a48 = null; isSipWifiOnly a49 = null; isImsRegistered a50 = null; getImsRegistrationTech a51 = null; isRcsProvisionedOnDevice a52 = null; getProvisioningIntValue a53 = null; FEATURE_TELEPHONY_IMS a54 = null; FEATURE_TELEPHONY_SIP a55 = null; FEATURE_TELEPHONY_SIP_VOIP a56 = null; CAPABILITY_TYPE_VOICE a57 = null; CAPABILITY_TYPE_VIDEO a58 = null; CAPABILITY_TYPE_UT a59 = null; CAPABILITY_TYPE_SMS a60 = null; CAPABILITY_TYPE_PRESENCE_UCE a61 = null; CAPABILITY_TYPE_OPTIONS_UCE a62 = null; IMS_REGISTRATION_TECH_LTE a63 = null; IMS_REGISTRATION_TECH_IWLAN a64 = null; IMS_REGISTRATION_TECH_NR a65 = null; WIFI_MODE_WIFI_ONLY a66 = null; WIFI_MODE_CELLULAR_PREFERRED a67 = null; WIFI_MODE_WIFI_PREFERRED a68 = null; ACTION_SIP_INCOMING_CALL a69 = null; FEATURE_TAG_MMTEL a70 = null; FEATURE_TAG_CHAT_IM a71 = null; FEATURE_TAG_FILE_TRANSFER a72 = null; FEATURE_TAG_GEOLOCATION_PUSH a73 = null; rcs a74 = null; ims a75 = null; sip a76 = null; volte a77 = null; vowifi a78 = null; presence a79 = null; uce a80 = null; telephony a81 = null; registration a82 = null; capability a83 = null; publish a84 = null; android a85 = null; androidx a86 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("TelephonyManager a0 = null; SmsManager a1 = null; SubscriptionManager a2 = null; EuiccManager a3 = null; CallScreeningService a4 = null; TelecomManager a5 = null; RcsUceAdapter a6 = null; ImsManager a7 = null; ImsMmTelManager a8 = null; ImsRcsManager a9 = null; SipManager a10 = null; SipProfile a11 = null; SipAudioCall a12 = null; SipSession a13 = null; SipErrorCode a14 = null; SipException a15 = null; MmTelFeature a16 = null; RcsFeature a17 = null; ImsFeature a18 = null; ImsService a19 = null; ProvisioningManager a20 = null; RcsContactUceCapability a21 = null; RcsContactPresenceTuple a22 = null; SipDetails a23 = null; SipTransport a24 = null; FeatureTagState a25 = null; ImsStateCallback a26 = null; ImsRegistrationAttributes a27 = null; ImsException a28 = null; ImsReasonInfo a29 = null; ImsCallProfile a30 = null; ImsStreamMediaProfile a31 = null; CapabilityChangeRequest a32 = null; RegistrationManager a33 = null; getUceAdapter a34 = null; registerImsStateCallback a35 = null; unregisterImsStateCallback a36 = null; isVoWiFiSettingEnabled a37 = null; setVoWiFiSettingEnabled a38 = null; isCrossSimCallingEnabled a39 = null; setCrossSimCallingEnabled a40 = null; getRegistrationState a41 = null; requestCapabilities a42 = null; publishCapabilities a43 = null; makeAudioCall a44 = null; takeAudioCall a45 = null; createSipSession a46 = null; isVoipSupported a47 = null; isApiSupported a48 = null; isSipWifiOnly a49 = null; isImsRegistered a50 = null; getImsRegistrationTech a51 = null; isRcsProvisionedOnDevice a52 = null; getProvisioningIntValue a53 = null; FEATURE_TELEPHONY_IMS a54 = null; FEATURE_TELEPHONY_SIP a55 = null; FEATURE_TELEPHONY_SIP_VOIP a56 = null; CAPABILITY_TYPE_VOICE a57 = null; CAPABILITY_TYPE_VIDEO a58 = null; CAPABILITY_TYPE_UT a59 = null; CAPABILITY_TYPE_SMS a60 = null; CAPABILITY_TYPE_PRESENCE_UCE a61 = null; CAPABILITY_TYPE_OPTIONS_UCE a62 = null; IMS_REGISTRATION_TECH_LTE a63 = null; IMS_REGISTRATION_TECH_IWLAN a64 = null; IMS_REGISTRATION_TECH_NR a65 = null; WIFI_MODE_WIFI_ONLY a66 = null; WIFI_MODE_CELLULAR_PREFERRED a67 = null; WIFI_MODE_WIFI_PREFERRED a68 = null; ACTION_SIP_INCOMING_CALL a69 = null; FEATURE_TAG_MMTEL a70 = null; FEATURE_TAG_CHAT_IM a71 = null; FEATURE_TAG_FILE_TRANSFER a72 = null; FEATURE_TAG_GEOLOCATION_PUSH a73 = null; rcs a74 = null; ims a75 = null; sip a76 = null; volte a77 = null; vowifi a78 = null; presence a79 = null; uce a80 = null; telephony a81 = null; registration a82 = null; capability a83 = null; publish a84 = null; android a85 = null; androidx a86 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("RcsMessageStore a0 = null; RcsMessage a1 = null; RcsIncomingMessage a2 = null; RcsOutgoingMessage a3 = null; RcsParticipant a4 = null; RcsGroupThread a5 = null; PresenceTuple a6 = null; ImsCallSession a7 = null; RcsManager a8 = null; VolteManager a9 = null; WifiCallingManager a10 = null; getRcsManager a11 = null; setRcsSetting a12 = null; REGISTRATION_STATE_REGISTERED a13 = null; PUBLISH_STATE_OK a14 = null; UCE_PUBLISH_STATE_OK a15 = null; MmTelCapabilities a16 = null; RcsImsCapabilities a17 = null; rcs a18 = null; ims a19 = null; sip a20 = null; volte a21 = null; vowifi a22 = null; presence a23 = null; uce a24 = null; telephony a25 = null; registration a26 = null; capability a27 = null; publish a28 = null; android a29 = null; androidx a30 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("RcsMessageStore a0 = null; RcsMessage a1 = null; RcsIncomingMessage a2 = null; RcsOutgoingMessage a3 = null; RcsParticipant a4 = null; RcsGroupThread a5 = null; PresenceTuple a6 = null; ImsCallSession a7 = null; RcsManager a8 = null; VolteManager a9 = null; WifiCallingManager a10 = null; getRcsManager a11 = null; setRcsSetting a12 = null; REGISTRATION_STATE_REGISTERED a13 = null; PUBLISH_STATE_OK a14 = null; UCE_PUBLISH_STATE_OK a15 = null; MmTelCapabilities a16 = null; RcsImsCapabilities a17 = null; rcs a18 = null; ims a19 = null; sip a20 = null; volte a21 = null; vowifi a22 = null; presence a23 = null; uce a24 = null; telephony a25 = null; registration a26 = null; capability a27 = null; publish a28 = null; android a29 = null; androidx a30 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "TelephonyManager", "null", "val", "SmsManager", "null", "val", "SubscriptionManager", "null", "val", "EuiccManager", "null", "val", "CallScreeningService", "null", "val", "TelecomManager", "null", "val", "RcsUceAdapter", "null", "val", "ImsManager", "null", "val", "ImsMmTelManager", "null", "val", "ImsRcsManager", "null", "val", "SipManager", "null", "val", "SipProfile", "null", "val", "SipAudioCall", "null", "val", "SipSession", "null", "val", "SipErrorCode", "null", "val", "SipException", "null", "val", "MmTelFeature", "null", "val", "RcsFeature", "null", "val", "ImsFeature", "null", "val", "ImsService", "null", "val", "ProvisioningManager", "null", "val", "RcsContactUceCapability", "null", "val", "RcsContactPresenceTuple", "null", "val", "SipDetails", "null", "val", "SipTransport", "null", "val", "FeatureTagState", "null", "val", "ImsStateCallback", "null", "val", "ImsRegistrationAttributes", "null", "val", "ImsException", "null", "val", "ImsReasonInfo", "null", "val", "ImsCallProfile", "null", "val", "ImsStreamMediaProfile", "null", "val", "CapabilityChangeRequest", "null", "val", "RegistrationManager", "null", "val", "getUceAdapter", "null", "val", "registerImsStateCallback", "null", "val", "unregisterImsStateCallback", "null", "val", "isVoWiFiSettingEnabled", "null", "val", "setVoWiFiSettingEnabled", "null", "val", "isCrossSimCallingEnabled", "null", "val", "setCrossSimCallingEnabled", "null", "val", "getRegistrationState", "null", "val", "requestCapabilities", "null", "val", "publishCapabilities", "null", "val", "makeAudioCall", "null", "val", "takeAudioCall", "null", "val", "createSipSession", "null", "val", "isVoipSupported", "null", "val", "isApiSupported", "null", "val", "isSipWifiOnly", "null", "val", "isImsRegistered", "null", "val", "getImsRegistrationTech", "null", "val", "isRcsProvisionedOnDevice", "null", "val", "getProvisioningIntValue", "null", "val", "FEATURE_TELEPHONY_IMS", "null", "val", "FEATURE_TELEPHONY_SIP", "null", "val", "FEATURE_TELEPHONY_SIP_VOIP", "null", "val", "CAPABILITY_TYPE_VOICE", "null", "val", "CAPABILITY_TYPE_VIDEO", "null", "val", "CAPABILITY_TYPE_UT", "null", "val", "CAPABILITY_TYPE_SMS", "null", "val", "CAPABILITY_TYPE_PRESENCE_UCE", "null", "val", "CAPABILITY_TYPE_OPTIONS_UCE", "null", "val", "IMS_REGISTRATION_TECH_LTE", "null", "val", "IMS_REGISTRATION_TECH_IWLAN", "null", "val", "IMS_REGISTRATION_TECH_NR", "null", "val", "WIFI_MODE_WIFI_ONLY", "null", "val", "WIFI_MODE_CELLULAR_PREFERRED", "null", "val", "WIFI_MODE_WIFI_PREFERRED", "null", "val", "ACTION_SIP_INCOMING_CALL", "null", "val", "FEATURE_TAG_MMTEL", "null", "val", "FEATURE_TAG_CHAT_IM", "null", "val", "FEATURE_TAG_FILE_TRANSFER", "null", "val", "FEATURE_TAG_GEOLOCATION_PUSH", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: TelephonyManager = null; val a1: SmsManager = null; val a2: SubscriptionManager = null; val a3: EuiccManager = null; val a4: CallScreeningService = null; val a5: TelecomManager = null; val a6: RcsUceAdapter = null; val a7: ImsManager = null; val a8: ImsMmTelManager = null; val a9: ImsRcsManager = null; val a10: SipManager = null; val a11: SipProfile = null; val a12: SipAudioCall = null; val a13: SipSession = null; val a14: SipErrorCode = null; val a15: SipException = null; val a16: MmTelFeature = null; val a17: RcsFeature = null; val a18: ImsFeature = null; val a19: ImsService = null; val a20: ProvisioningManager = null; val a21: RcsContactUceCapability = null; val a22: RcsContactPresenceTuple = null; val a23: SipDetails = null; val a24: SipTransport = null; val a25: FeatureTagState = null; val a26: ImsStateCallback = null; val a27: ImsRegistrationAttributes = null; val a28: ImsException = null; val a29: ImsReasonInfo = null; val a30: ImsCallProfile = null; val a31: ImsStreamMediaProfile = null; val a32: CapabilityChangeRequest = null; val a33: RegistrationManager = null; val a34: getUceAdapter = null; val a35: registerImsStateCallback = null; val a36: unregisterImsStateCallback = null; val a37: isVoWiFiSettingEnabled = null; val a38: setVoWiFiSettingEnabled = null; val a39: isCrossSimCallingEnabled = null; val a40: setCrossSimCallingEnabled = null; val a41: getRegistrationState = null; val a42: requestCapabilities = null; val a43: publishCapabilities = null; val a44: makeAudioCall = null; val a45: takeAudioCall = null; val a46: createSipSession = null; val a47: isVoipSupported = null; val a48: isApiSupported = null; val a49: isSipWifiOnly = null; val a50: isImsRegistered = null; val a51: getImsRegistrationTech = null; val a52: isRcsProvisionedOnDevice = null; val a53: getProvisioningIntValue = null; val a54: FEATURE_TELEPHONY_IMS = null; val a55: FEATURE_TELEPHONY_SIP = null; val a56: FEATURE_TELEPHONY_SIP_VOIP = null; val a57: CAPABILITY_TYPE_VOICE = null; val a58: CAPABILITY_TYPE_VIDEO = null; val a59: CAPABILITY_TYPE_UT = null; val a60: CAPABILITY_TYPE_SMS = null; val a61: CAPABILITY_TYPE_PRESENCE_UCE = null; val a62: CAPABILITY_TYPE_OPTIONS_UCE = null; val a63: IMS_REGISTRATION_TECH_LTE = null; val a64: IMS_REGISTRATION_TECH_IWLAN = null; val a65: IMS_REGISTRATION_TECH_NR = null; val a66: WIFI_MODE_WIFI_ONLY = null; val a67: WIFI_MODE_CELLULAR_PREFERRED = null; val a68: WIFI_MODE_WIFI_PREFERRED = null; val a69: ACTION_SIP_INCOMING_CALL = null; val a70: FEATURE_TAG_MMTEL = null; val a71: FEATURE_TAG_CHAT_IM = null; val a72: FEATURE_TAG_FILE_TRANSFER = null; val a73: FEATURE_TAG_GEOLOCATION_PUSH = null; val a74: rcs = null; val a75: ims = null; val a76: sip = null; val a77: volte = null; val a78: vowifi = null; val a79: presence = null; val a80: uce = null; val a81: telephony = null; val a82: registration = null; val a83: capability = null; val a84: publish = null; val a85: android = null; val a86: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: TelephonyManager = null; val a1: SmsManager = null; val a2: SubscriptionManager = null; val a3: EuiccManager = null; val a4: CallScreeningService = null; val a5: TelecomManager = null; val a6: RcsUceAdapter = null; val a7: ImsManager = null; val a8: ImsMmTelManager = null; val a9: ImsRcsManager = null; val a10: SipManager = null; val a11: SipProfile = null; val a12: SipAudioCall = null; val a13: SipSession = null; val a14: SipErrorCode = null; val a15: SipException = null; val a16: MmTelFeature = null; val a17: RcsFeature = null; val a18: ImsFeature = null; val a19: ImsService = null; val a20: ProvisioningManager = null; val a21: RcsContactUceCapability = null; val a22: RcsContactPresenceTuple = null; val a23: SipDetails = null; val a24: SipTransport = null; val a25: FeatureTagState = null; val a26: ImsStateCallback = null; val a27: ImsRegistrationAttributes = null; val a28: ImsException = null; val a29: ImsReasonInfo = null; val a30: ImsCallProfile = null; val a31: ImsStreamMediaProfile = null; val a32: CapabilityChangeRequest = null; val a33: RegistrationManager = null; val a34: getUceAdapter = null; val a35: registerImsStateCallback = null; val a36: unregisterImsStateCallback = null; val a37: isVoWiFiSettingEnabled = null; val a38: setVoWiFiSettingEnabled = null; val a39: isCrossSimCallingEnabled = null; val a40: setCrossSimCallingEnabled = null; val a41: getRegistrationState = null; val a42: requestCapabilities = null; val a43: publishCapabilities = null; val a44: makeAudioCall = null; val a45: takeAudioCall = null; val a46: createSipSession = null; val a47: isVoipSupported = null; val a48: isApiSupported = null; val a49: isSipWifiOnly = null; val a50: isImsRegistered = null; val a51: getImsRegistrationTech = null; val a52: isRcsProvisionedOnDevice = null; val a53: getProvisioningIntValue = null; val a54: FEATURE_TELEPHONY_IMS = null; val a55: FEATURE_TELEPHONY_SIP = null; val a56: FEATURE_TELEPHONY_SIP_VOIP = null; val a57: CAPABILITY_TYPE_VOICE = null; val a58: CAPABILITY_TYPE_VIDEO = null; val a59: CAPABILITY_TYPE_UT = null; val a60: CAPABILITY_TYPE_SMS = null; val a61: CAPABILITY_TYPE_PRESENCE_UCE = null; val a62: CAPABILITY_TYPE_OPTIONS_UCE = null; val a63: IMS_REGISTRATION_TECH_LTE = null; val a64: IMS_REGISTRATION_TECH_IWLAN = null; val a65: IMS_REGISTRATION_TECH_NR = null; val a66: WIFI_MODE_WIFI_ONLY = null; val a67: WIFI_MODE_CELLULAR_PREFERRED = null; val a68: WIFI_MODE_WIFI_PREFERRED = null; val a69: ACTION_SIP_INCOMING_CALL = null; val a70: FEATURE_TAG_MMTEL = null; val a71: FEATURE_TAG_CHAT_IM = null; val a72: FEATURE_TAG_FILE_TRANSFER = null; val a73: FEATURE_TAG_GEOLOCATION_PUSH = null; val a74: rcs = null; val a75: ims = null; val a76: sip = null; val a77: volte = null; val a78: vowifi = null; val a79: presence = null; val a80: uce = null; val a81: telephony = null; val a82: registration = null; val a83: capability = null; val a84: publish = null; val a85: android = null; val a86: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: RcsMessageStore = null; val a1: RcsMessage = null; val a2: RcsIncomingMessage = null; val a3: RcsOutgoingMessage = null; val a4: RcsParticipant = null; val a5: RcsGroupThread = null; val a6: PresenceTuple = null; val a7: ImsCallSession = null; val a8: RcsManager = null; val a9: VolteManager = null; val a10: WifiCallingManager = null; val a11: getRcsManager = null; val a12: setRcsSetting = null; val a13: REGISTRATION_STATE_REGISTERED = null; val a14: PUBLISH_STATE_OK = null; val a15: UCE_PUBLISH_STATE_OK = null; val a16: MmTelCapabilities = null; val a17: RcsImsCapabilities = null; val a18: rcs = null; val a19: ims = null; val a20: sip = null; val a21: volte = null; val a22: vowifi = null; val a23: presence = null; val a24: uce = null; val a25: telephony = null; val a26: registration = null; val a27: capability = null; val a28: publish = null; val a29: android = null; val a30: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: RcsMessageStore = null; val a1: RcsMessage = null; val a2: RcsIncomingMessage = null; val a3: RcsOutgoingMessage = null; val a4: RcsParticipant = null; val a5: RcsGroupThread = null; val a6: PresenceTuple = null; val a7: ImsCallSession = null; val a8: RcsManager = null; val a9: VolteManager = null; val a10: WifiCallingManager = null; val a11: getRcsManager = null; val a12: setRcsSetting = null; val a13: REGISTRATION_STATE_REGISTERED = null; val a14: PUBLISH_STATE_OK = null; val a15: UCE_PUBLISH_STATE_OK = null; val a16: MmTelCapabilities = null; val a17: RcsImsCapabilities = null; val a18: rcs = null; val a19: ims = null; val a20: sip = null; val a21: volte = null; val a22: vowifi = null; val a23: presence = null; val a24: uce = null; val a25: telephony = null; val a26: registration = null; val a27: capability = null; val a28: publish = null; val a29: android = null; val a30: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun rcs410JsSwiftGroovyObjc() {
        // v0.1.410 rcs audit: JS window dyes as before and RcsUceAdapter stays plain, Swift RcsUceAdapter stays plain, Groovy getUceAdapter dyes, ObjC RcsUceAdapter stays plain.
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
            keywords("const a0 = RcsUceAdapter; const a1 = FEATURE_TELEPHONY_IMS; const a2 = rcs; const a3 = ims; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = RcsUceAdapter; const a1 = FEATURE_TELEPHONY_IMS; const a2 = rcs; const a3 = ims; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = RcsUceAdapter; const a1 = FEATURE_TELEPHONY_IMS; const a2 = rcs; const a3 = ims; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = RcsUceAdapter; const a1 = FEATURE_TELEPHONY_IMS; const a2 = rcs; const a3 = ims; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: RcsUceAdapter = x; let a1: FEATURE_TELEPHONY_IMS = x; let a2: rcs = x; let a3: ims = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: RcsUceAdapter = x; let a1: FEATURE_TELEPHONY_IMS = x; let a2: rcs = x; let a3: ims = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: RcsUceAdapter = x; let a1: FEATURE_TELEPHONY_IMS = x; let a2: rcs = x; let a3: ims = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: RcsUceAdapter = x; let a1: FEATURE_TELEPHONY_IMS = x; let a2: rcs = x; let a3: ims = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: RcsUceAdapter = x; var a1: FEATURE_TELEPHONY_IMS = x; var a2: PHPickerViewController = x; var a3: rcs = x; var a4: ims = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: RcsUceAdapter = x; var a1: FEATURE_TELEPHONY_IMS = x; var a2: PHPickerViewController = x; var a3: rcs = x; var a4: ims = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: RcsUceAdapter = x; var a1: FEATURE_TELEPHONY_IMS = x; var a2: PHPickerViewController = x; var a3: rcs = x; var a4: ims = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: RcsUceAdapter = x; var a1: FEATURE_TELEPHONY_IMS = x; var a2: PHPickerViewController = x; var a3: rcs = x; var a4: ims = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("TelephonyManager", "null", "SmsManager", "null", "SubscriptionManager", "null", "EuiccManager", "null", "CallScreeningService", "null", "TelecomManager", "null", "RcsUceAdapter", "null", "ImsManager", "null", "ImsMmTelManager", "null", "ImsRcsManager", "null", "SipManager", "null", "SipProfile", "null", "SipAudioCall", "null", "SipSession", "null", "SipErrorCode", "null", "SipException", "null", "MmTelFeature", "null", "RcsFeature", "null", "ImsFeature", "null", "ImsService", "null", "ProvisioningManager", "null", "RcsContactUceCapability", "null", "RcsContactPresenceTuple", "null", "SipDetails", "null", "SipTransport", "null", "FeatureTagState", "null", "ImsStateCallback", "null", "ImsRegistrationAttributes", "null", "ImsException", "null", "ImsReasonInfo", "null", "ImsCallProfile", "null", "ImsStreamMediaProfile", "null", "CapabilityChangeRequest", "null", "RegistrationManager", "null", "getUceAdapter", "null", "registerImsStateCallback", "null", "unregisterImsStateCallback", "null", "isVoWiFiSettingEnabled", "null", "setVoWiFiSettingEnabled", "null", "isCrossSimCallingEnabled", "null", "setCrossSimCallingEnabled", "null", "getRegistrationState", "null", "requestCapabilities", "null", "publishCapabilities", "null", "makeAudioCall", "null", "takeAudioCall", "null", "createSipSession", "null", "isVoipSupported", "null", "isApiSupported", "null", "isSipWifiOnly", "null", "isImsRegistered", "null", "getImsRegistrationTech", "null", "isRcsProvisionedOnDevice", "null", "getProvisioningIntValue", "null", "FEATURE_TELEPHONY_IMS", "null", "FEATURE_TELEPHONY_SIP", "null", "FEATURE_TELEPHONY_SIP_VOIP", "null", "CAPABILITY_TYPE_VOICE", "null", "CAPABILITY_TYPE_VIDEO", "null", "CAPABILITY_TYPE_UT", "null", "CAPABILITY_TYPE_SMS", "null", "CAPABILITY_TYPE_PRESENCE_UCE", "null", "CAPABILITY_TYPE_OPTIONS_UCE", "null", "IMS_REGISTRATION_TECH_LTE", "null", "IMS_REGISTRATION_TECH_IWLAN", "null", "IMS_REGISTRATION_TECH_NR", "null", "WIFI_MODE_WIFI_ONLY", "null", "WIFI_MODE_CELLULAR_PREFERRED", "null", "WIFI_MODE_WIFI_PREFERRED", "null", "ACTION_SIP_INCOMING_CALL", "null", "FEATURE_TAG_MMTEL", "null", "FEATURE_TAG_CHAT_IM", "null", "FEATURE_TAG_FILE_TRANSFER", "null", "FEATURE_TAG_GEOLOCATION_PUSH", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("TelephonyManager a0 = null; SmsManager a1 = null; SubscriptionManager a2 = null; EuiccManager a3 = null; CallScreeningService a4 = null; TelecomManager a5 = null; RcsUceAdapter a6 = null; ImsManager a7 = null; ImsMmTelManager a8 = null; ImsRcsManager a9 = null; SipManager a10 = null; SipProfile a11 = null; SipAudioCall a12 = null; SipSession a13 = null; SipErrorCode a14 = null; SipException a15 = null; MmTelFeature a16 = null; RcsFeature a17 = null; ImsFeature a18 = null; ImsService a19 = null; ProvisioningManager a20 = null; RcsContactUceCapability a21 = null; RcsContactPresenceTuple a22 = null; SipDetails a23 = null; SipTransport a24 = null; FeatureTagState a25 = null; ImsStateCallback a26 = null; ImsRegistrationAttributes a27 = null; ImsException a28 = null; ImsReasonInfo a29 = null; ImsCallProfile a30 = null; ImsStreamMediaProfile a31 = null; CapabilityChangeRequest a32 = null; RegistrationManager a33 = null; getUceAdapter a34 = null; registerImsStateCallback a35 = null; unregisterImsStateCallback a36 = null; isVoWiFiSettingEnabled a37 = null; setVoWiFiSettingEnabled a38 = null; isCrossSimCallingEnabled a39 = null; setCrossSimCallingEnabled a40 = null; getRegistrationState a41 = null; requestCapabilities a42 = null; publishCapabilities a43 = null; makeAudioCall a44 = null; takeAudioCall a45 = null; createSipSession a46 = null; isVoipSupported a47 = null; isApiSupported a48 = null; isSipWifiOnly a49 = null; isImsRegistered a50 = null; getImsRegistrationTech a51 = null; isRcsProvisionedOnDevice a52 = null; getProvisioningIntValue a53 = null; FEATURE_TELEPHONY_IMS a54 = null; FEATURE_TELEPHONY_SIP a55 = null; FEATURE_TELEPHONY_SIP_VOIP a56 = null; CAPABILITY_TYPE_VOICE a57 = null; CAPABILITY_TYPE_VIDEO a58 = null; CAPABILITY_TYPE_UT a59 = null; CAPABILITY_TYPE_SMS a60 = null; CAPABILITY_TYPE_PRESENCE_UCE a61 = null; CAPABILITY_TYPE_OPTIONS_UCE a62 = null; IMS_REGISTRATION_TECH_LTE a63 = null; IMS_REGISTRATION_TECH_IWLAN a64 = null; IMS_REGISTRATION_TECH_NR a65 = null; WIFI_MODE_WIFI_ONLY a66 = null; WIFI_MODE_CELLULAR_PREFERRED a67 = null; WIFI_MODE_WIFI_PREFERRED a68 = null; ACTION_SIP_INCOMING_CALL a69 = null; FEATURE_TAG_MMTEL a70 = null; FEATURE_TAG_CHAT_IM a71 = null; FEATURE_TAG_FILE_TRANSFER a72 = null; FEATURE_TAG_GEOLOCATION_PUSH a73 = null; rcs a74 = null; ims a75 = null; sip a76 = null; volte a77 = null; vowifi a78 = null; presence a79 = null; uce a80 = null; telephony a81 = null; registration a82 = null; capability a83 = null; publish a84 = null; android a85 = null; androidx a86 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("TelephonyManager a0 = null; SmsManager a1 = null; SubscriptionManager a2 = null; EuiccManager a3 = null; CallScreeningService a4 = null; TelecomManager a5 = null; RcsUceAdapter a6 = null; ImsManager a7 = null; ImsMmTelManager a8 = null; ImsRcsManager a9 = null; SipManager a10 = null; SipProfile a11 = null; SipAudioCall a12 = null; SipSession a13 = null; SipErrorCode a14 = null; SipException a15 = null; MmTelFeature a16 = null; RcsFeature a17 = null; ImsFeature a18 = null; ImsService a19 = null; ProvisioningManager a20 = null; RcsContactUceCapability a21 = null; RcsContactPresenceTuple a22 = null; SipDetails a23 = null; SipTransport a24 = null; FeatureTagState a25 = null; ImsStateCallback a26 = null; ImsRegistrationAttributes a27 = null; ImsException a28 = null; ImsReasonInfo a29 = null; ImsCallProfile a30 = null; ImsStreamMediaProfile a31 = null; CapabilityChangeRequest a32 = null; RegistrationManager a33 = null; getUceAdapter a34 = null; registerImsStateCallback a35 = null; unregisterImsStateCallback a36 = null; isVoWiFiSettingEnabled a37 = null; setVoWiFiSettingEnabled a38 = null; isCrossSimCallingEnabled a39 = null; setCrossSimCallingEnabled a40 = null; getRegistrationState a41 = null; requestCapabilities a42 = null; publishCapabilities a43 = null; makeAudioCall a44 = null; takeAudioCall a45 = null; createSipSession a46 = null; isVoipSupported a47 = null; isApiSupported a48 = null; isSipWifiOnly a49 = null; isImsRegistered a50 = null; getImsRegistrationTech a51 = null; isRcsProvisionedOnDevice a52 = null; getProvisioningIntValue a53 = null; FEATURE_TELEPHONY_IMS a54 = null; FEATURE_TELEPHONY_SIP a55 = null; FEATURE_TELEPHONY_SIP_VOIP a56 = null; CAPABILITY_TYPE_VOICE a57 = null; CAPABILITY_TYPE_VIDEO a58 = null; CAPABILITY_TYPE_UT a59 = null; CAPABILITY_TYPE_SMS a60 = null; CAPABILITY_TYPE_PRESENCE_UCE a61 = null; CAPABILITY_TYPE_OPTIONS_UCE a62 = null; IMS_REGISTRATION_TECH_LTE a63 = null; IMS_REGISTRATION_TECH_IWLAN a64 = null; IMS_REGISTRATION_TECH_NR a65 = null; WIFI_MODE_WIFI_ONLY a66 = null; WIFI_MODE_CELLULAR_PREFERRED a67 = null; WIFI_MODE_WIFI_PREFERRED a68 = null; ACTION_SIP_INCOMING_CALL a69 = null; FEATURE_TAG_MMTEL a70 = null; FEATURE_TAG_CHAT_IM a71 = null; FEATURE_TAG_FILE_TRANSFER a72 = null; FEATURE_TAG_GEOLOCATION_PUSH a73 = null; rcs a74 = null; ims a75 = null; sip a76 = null; volte a77 = null; vowifi a78 = null; presence a79 = null; uce a80 = null; telephony a81 = null; registration a82 = null; capability a83 = null; publish a84 = null; android a85 = null; androidx a86 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("RcsMessageStore a0 = null; RcsMessage a1 = null; RcsIncomingMessage a2 = null; RcsOutgoingMessage a3 = null; RcsParticipant a4 = null; RcsGroupThread a5 = null; PresenceTuple a6 = null; ImsCallSession a7 = null; RcsManager a8 = null; VolteManager a9 = null; WifiCallingManager a10 = null; getRcsManager a11 = null; setRcsSetting a12 = null; REGISTRATION_STATE_REGISTERED a13 = null; PUBLISH_STATE_OK a14 = null; UCE_PUBLISH_STATE_OK a15 = null; MmTelCapabilities a16 = null; RcsImsCapabilities a17 = null; rcs a18 = null; ims a19 = null; sip a20 = null; volte a21 = null; vowifi a22 = null; presence a23 = null; uce a24 = null; telephony a25 = null; registration a26 = null; capability a27 = null; publish a28 = null; android a29 = null; androidx a30 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("RcsMessageStore a0 = null; RcsMessage a1 = null; RcsIncomingMessage a2 = null; RcsOutgoingMessage a3 = null; RcsParticipant a4 = null; RcsGroupThread a5 = null; PresenceTuple a6 = null; ImsCallSession a7 = null; RcsManager a8 = null; VolteManager a9 = null; WifiCallingManager a10 = null; getRcsManager a11 = null; setRcsSetting a12 = null; REGISTRATION_STATE_REGISTERED a13 = null; PUBLISH_STATE_OK a14 = null; UCE_PUBLISH_STATE_OK a15 = null; MmTelCapabilities a16 = null; RcsImsCapabilities a17 = null; rcs a18 = null; ims a19 = null; sip a20 = null; volte a21 = null; vowifi a22 = null; presence a23 = null; uce a24 = null; telephony a25 = null; registration a26 = null; capability a27 = null; publish a28 = null; android a29 = null; androidx a30 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("RcsUceAdapter *a0 = nil; FEATURE_TELEPHONY_IMS *a1 = nil; PHPickerViewController *a2 = nil; rcs *a3 = nil; ims *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("RcsUceAdapter *a0 = nil; FEATURE_TELEPHONY_IMS *a1 = nil; PHPickerViewController *a2 = nil; rcs *a3 = nil; ims *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("RcsUceAdapter *a0 = nil; FEATURE_TELEPHONY_IMS *a1 = nil; PHPickerViewController *a2 = nil; rcs *a3 = nil; ims *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("RcsUceAdapter *a0 = nil; FEATURE_TELEPHONY_IMS *a1 = nil; PHPickerViewController *a2 = nil; rcs *a3 = nil; ims *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun rcs410DartCsHtmlPythonConfirm() {
        // v0.1.410 rcs audit: Dart ImagePicker dyes as before and RcsUceAdapter stays plain, C# FileOpenPicker dyes as before; HTML data-rcs and ims dye as before, Python RcsUceAdapter stays plain and Tk dyes as before.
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
            keywords("var a0: RcsUceAdapter = x; var a1: FEATURE_TELEPHONY_IMS = x; var a2: getUceAdapter = x; var a3: ImagePicker = x; var a4: rcs = x; var a5: ims = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: RcsUceAdapter = x; var a1: FEATURE_TELEPHONY_IMS = x; var a2: getUceAdapter = x; var a3: ImagePicker = x; var a4: rcs = x; var a5: ims = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: RcsUceAdapter = x; var a1: FEATURE_TELEPHONY_IMS = x; var a2: getUceAdapter = x; var a3: ImagePicker = x; var a4: rcs = x; var a5: ims = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: RcsUceAdapter = x; var a1: FEATURE_TELEPHONY_IMS = x; var a2: getUceAdapter = x; var a3: ImagePicker = x; var a4: rcs = x; var a5: ims = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("RcsUceAdapter a0 = null; FEATURE_TELEPHONY_IMS a1 = null; ImsMmTelManager a2 = null; FileOpenPicker a3 = null; rcs a4 = null; ims a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("RcsUceAdapter a0 = null; FEATURE_TELEPHONY_IMS a1 = null; ImsMmTelManager a2 = null; FileOpenPicker a3 = null; rcs a4 = null; ims a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("RcsUceAdapter a0 = null; FEATURE_TELEPHONY_IMS a1 = null; ImsMmTelManager a2 = null; FileOpenPicker a3 = null; rcs a4 = null; ims a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("RcsUceAdapter a0 = null; FEATURE_TELEPHONY_IMS a1 = null; ImsMmTelManager a2 = null; FileOpenPicker a3 = null; rcs a4 = null; ims a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-rcs", "ims", "</div", "<script", "</script"),
            keywords("<div data-rcs=\"secret\" ims=\"x\"></div><script>const a = rcs;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-rcs=\"secret\" ims=\"x\"></div><script>const a = rcs;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-rcs", "ims", "</div", "<script", "</script"),
            keywords("<div data-rcs=\"secret\" ims=\"x\"></div><script>const a = rcs;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-rcs=\"secret\" ims=\"x\"></div><script>const a = rcs;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = RcsUceAdapter\nb = FEATURE_TELEPHONY_IMS\nc = rcs\nd = ims\ne = getUceAdapter\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = RcsUceAdapter\nb = FEATURE_TELEPHONY_IMS\nc = rcs\nd = ims\ne = getUceAdapter\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = RcsUceAdapter\nb = FEATURE_TELEPHONY_IMS\nc = rcs\nd = ims\ne = getUceAdapter\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = RcsUceAdapter\nb = FEATURE_TELEPHONY_IMS\nc = rcs\nd = ims\ne = getUceAdapter\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: RcsScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: RcsScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 410\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 410\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 410\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 410\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = RcsScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = RcsScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 410; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 410; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 410\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 410\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 410\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 410\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 410; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 410; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 410; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 410; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: RcsScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: RcsScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 410\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 410\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 410\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 410\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = RcsScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = RcsScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 410; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 410; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 410\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 410\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 410\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 410\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 410; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 410; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 410; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 410; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("RcsScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("RcsScreen true", SyntaxLanguage.PLAIN)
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
            keywords("RcsScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("RcsScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
