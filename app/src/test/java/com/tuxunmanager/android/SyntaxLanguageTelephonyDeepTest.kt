package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageTelephonyDeepTest: telephonydeep audit tests
 * in v0.1.454 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageTelephonyDeepTest {

    @Test
    fun telephonydeep454KotlinJavaScala() {
        // v0.1.454 telephonydeep audit: Kotlin getAllCellInfo and NETWORK_TYPE_IWLAN, Java getAllCellInfo, Scala getAllCellInfo, TelephonyManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "TelephonyManager", "val", "SubscriptionManager", "val", "SubscriptionInfo", "val", "CellInfo", "val", "SignalStrength", "val", "ServiceState", "val", "PhoneStateListener", "val", "TelephonyCallback", "val", "CellIdentity", "val", "CellSignalStrengthGsm", "val", "CellSignalStrengthLte", "val", "CellSignalStrengthNr", "val", "CellSignalStrengthCdma", "val", "CellSignalStrengthWcdma", "val", "CellSignalStrengthTdscdma", "val", "PhysicalChannelConfig", "val", "BarringInfo", "val", "PreciseDataConnectionState", "val", "ImsCallDisconnectCause", "val", "RegistrationFailedInfo", "val", "CallStateListener", "val", "CellInfoListener", "val", "SignalStrengthsListener", "val", "ServiceStateListener", "val", "DisplayInfoListener", "val", "DataConnectionStateListener", "val", "CallForwardingIndicatorListener", "val", "MessageWaitingIndicatorListener", "val", "EmergencyNumberListListener", "val", "BarringInfoListener", "val", "PhysicalChannelConfigListener", "val", "ActiveDataSubscriptionIdListener", "val", "DataActivationStateListener", "val", "CarrierNetworkListener", "val", "OutgoingEmergencyCallListener", "val", "PreciseDataConnectionStateListener", "val", "getAllCellInfo", "val", "requestCellInfoUpdate", "val", "getNeighboringCellInfo", "val", "getSimCountryIso", "val", "getNetworkCountryIso", "val", "getSimOperator", "val", "isDataEnabled", "val", "getDataActivity", "val", "getDataState", "val", "getForbiddenPlmns", "val", "getNetworkSelectionMode", "val", "setNetworkSelectionModeAutomatic", "val", "onDisplayInfoChanged", "val", "onEmergencyNumberListChanged", "val", "onBarringInfoChanged", "val", "onPhysicalChannelConfigChanged", "val", "PHONE_TYPE_NONE", "val", "DATA_ACTIVITY_IN", "val", "DATA_ACTIVITY_OUT", "val", "DATA_ACTIVITY_INOUT", "val", "DATA_ACTIVITY_DORMANT", "val", "DATA_ACTIVITY_NONE", "val", "SIM_STATE_UNKNOWN", "val", "SIM_STATE_PIN_REQUIRED", "val", "SIM_STATE_PUK_REQUIRED", "val", "SIM_STATE_NETWORK_LOCKED", "val", "SIM_STATE_NOT_READY", "val", "SIM_STATE_PERM_DISABLED", "val", "SIM_STATE_CARD_IO_ERROR", "val", "SIM_STATE_CARD_RESTRICTED", "val", "NETWORK_TYPE_UNKNOWN", "val", "NETWORK_TYPE_HSDPA", "val", "NETWORK_TYPE_HSUPA", "val", "NETWORK_TYPE_EHRPD", "val", "NETWORK_TYPE_IWLAN", "val", "NETWORK_TYPE_TD_SCDMA", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: TelephonyManager = x; val a1: SubscriptionManager = x; val a2: SubscriptionInfo = x; val a3: CellInfo = x; val a4: SignalStrength = x; val a5: ServiceState = x; val a6: PhoneStateListener = x; val a7: TelephonyCallback = x; val a8: CellIdentity = x; val a9: CellSignalStrengthGsm = x; val a10: CellSignalStrengthLte = x; val a11: CellSignalStrengthNr = x; val a12: CellSignalStrengthCdma = x; val a13: CellSignalStrengthWcdma = x; val a14: CellSignalStrengthTdscdma = x; val a15: PhysicalChannelConfig = x; val a16: BarringInfo = x; val a17: PreciseDataConnectionState = x; val a18: ImsCallDisconnectCause = x; val a19: RegistrationFailedInfo = x; val a20: CallStateListener = x; val a21: CellInfoListener = x; val a22: SignalStrengthsListener = x; val a23: ServiceStateListener = x; val a24: DisplayInfoListener = x; val a25: DataConnectionStateListener = x; val a26: CallForwardingIndicatorListener = x; val a27: MessageWaitingIndicatorListener = x; val a28: EmergencyNumberListListener = x; val a29: BarringInfoListener = x; val a30: PhysicalChannelConfigListener = x; val a31: ActiveDataSubscriptionIdListener = x; val a32: DataActivationStateListener = x; val a33: CarrierNetworkListener = x; val a34: OutgoingEmergencyCallListener = x; val a35: PreciseDataConnectionStateListener = x; val a36: getAllCellInfo = x; val a37: requestCellInfoUpdate = x; val a38: getNeighboringCellInfo = x; val a39: getSimCountryIso = x; val a40: getNetworkCountryIso = x; val a41: getSimOperator = x; val a42: isDataEnabled = x; val a43: getDataActivity = x; val a44: getDataState = x; val a45: getForbiddenPlmns = x; val a46: getNetworkSelectionMode = x; val a47: setNetworkSelectionModeAutomatic = x; val a48: onDisplayInfoChanged = x; val a49: onEmergencyNumberListChanged = x; val a50: onBarringInfoChanged = x; val a51: onPhysicalChannelConfigChanged = x; val a52: PHONE_TYPE_NONE = x; val a53: DATA_ACTIVITY_IN = x; val a54: DATA_ACTIVITY_OUT = x; val a55: DATA_ACTIVITY_INOUT = x; val a56: DATA_ACTIVITY_DORMANT = x; val a57: DATA_ACTIVITY_NONE = x; val a58: SIM_STATE_UNKNOWN = x; val a59: SIM_STATE_PIN_REQUIRED = x; val a60: SIM_STATE_PUK_REQUIRED = x; val a61: SIM_STATE_NETWORK_LOCKED = x; val a62: SIM_STATE_NOT_READY = x; val a63: SIM_STATE_PERM_DISABLED = x; val a64: SIM_STATE_CARD_IO_ERROR = x; val a65: SIM_STATE_CARD_RESTRICTED = x; val a66: NETWORK_TYPE_UNKNOWN = x; val a67: NETWORK_TYPE_HSDPA = x; val a68: NETWORK_TYPE_HSUPA = x; val a69: NETWORK_TYPE_EHRPD = x; val a70: NETWORK_TYPE_IWLAN = x; val a71: NETWORK_TYPE_TD_SCDMA = x; val a72: phone = x; val a73: sim = x; val a74: android = x; val a75: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: TelephonyManager = x; val a1: SubscriptionManager = x; val a2: SubscriptionInfo = x; val a3: CellInfo = x; val a4: SignalStrength = x; val a5: ServiceState = x; val a6: PhoneStateListener = x; val a7: TelephonyCallback = x; val a8: CellIdentity = x; val a9: CellSignalStrengthGsm = x; val a10: CellSignalStrengthLte = x; val a11: CellSignalStrengthNr = x; val a12: CellSignalStrengthCdma = x; val a13: CellSignalStrengthWcdma = x; val a14: CellSignalStrengthTdscdma = x; val a15: PhysicalChannelConfig = x; val a16: BarringInfo = x; val a17: PreciseDataConnectionState = x; val a18: ImsCallDisconnectCause = x; val a19: RegistrationFailedInfo = x; val a20: CallStateListener = x; val a21: CellInfoListener = x; val a22: SignalStrengthsListener = x; val a23: ServiceStateListener = x; val a24: DisplayInfoListener = x; val a25: DataConnectionStateListener = x; val a26: CallForwardingIndicatorListener = x; val a27: MessageWaitingIndicatorListener = x; val a28: EmergencyNumberListListener = x; val a29: BarringInfoListener = x; val a30: PhysicalChannelConfigListener = x; val a31: ActiveDataSubscriptionIdListener = x; val a32: DataActivationStateListener = x; val a33: CarrierNetworkListener = x; val a34: OutgoingEmergencyCallListener = x; val a35: PreciseDataConnectionStateListener = x; val a36: getAllCellInfo = x; val a37: requestCellInfoUpdate = x; val a38: getNeighboringCellInfo = x; val a39: getSimCountryIso = x; val a40: getNetworkCountryIso = x; val a41: getSimOperator = x; val a42: isDataEnabled = x; val a43: getDataActivity = x; val a44: getDataState = x; val a45: getForbiddenPlmns = x; val a46: getNetworkSelectionMode = x; val a47: setNetworkSelectionModeAutomatic = x; val a48: onDisplayInfoChanged = x; val a49: onEmergencyNumberListChanged = x; val a50: onBarringInfoChanged = x; val a51: onPhysicalChannelConfigChanged = x; val a52: PHONE_TYPE_NONE = x; val a53: DATA_ACTIVITY_IN = x; val a54: DATA_ACTIVITY_OUT = x; val a55: DATA_ACTIVITY_INOUT = x; val a56: DATA_ACTIVITY_DORMANT = x; val a57: DATA_ACTIVITY_NONE = x; val a58: SIM_STATE_UNKNOWN = x; val a59: SIM_STATE_PIN_REQUIRED = x; val a60: SIM_STATE_PUK_REQUIRED = x; val a61: SIM_STATE_NETWORK_LOCKED = x; val a62: SIM_STATE_NOT_READY = x; val a63: SIM_STATE_PERM_DISABLED = x; val a64: SIM_STATE_CARD_IO_ERROR = x; val a65: SIM_STATE_CARD_RESTRICTED = x; val a66: NETWORK_TYPE_UNKNOWN = x; val a67: NETWORK_TYPE_HSDPA = x; val a68: NETWORK_TYPE_HSUPA = x; val a69: NETWORK_TYPE_EHRPD = x; val a70: NETWORK_TYPE_IWLAN = x; val a71: NETWORK_TYPE_TD_SCDMA = x; val a72: phone = x; val a73: sim = x; val a74: android = x; val a75: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: phone = x; val a1: sim = x; val a2: carrier = x; val a3: cellular = x; val a4: telephony = x; val a5: modem = x; val a6: signal = x; val a7: network = x; val a8: android = x; val a9: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: phone = x; val a1: sim = x; val a2: carrier = x; val a3: cellular = x; val a4: telephony = x; val a5: modem = x; val a6: signal = x; val a7: network = x; val a8: android = x; val a9: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("TelephonyManager", "null", "SubscriptionManager", "null", "SubscriptionInfo", "null", "CellInfo", "null", "SignalStrength", "null", "ServiceState", "null", "PhoneStateListener", "null", "TelephonyCallback", "null", "CellIdentity", "null", "CellSignalStrengthGsm", "null", "CellSignalStrengthLte", "null", "CellSignalStrengthNr", "null", "CellSignalStrengthCdma", "null", "CellSignalStrengthWcdma", "null", "CellSignalStrengthTdscdma", "null", "PhysicalChannelConfig", "null", "BarringInfo", "null", "PreciseDataConnectionState", "null", "ImsCallDisconnectCause", "null", "RegistrationFailedInfo", "null", "CallStateListener", "null", "CellInfoListener", "null", "SignalStrengthsListener", "null", "ServiceStateListener", "null", "DisplayInfoListener", "null", "DataConnectionStateListener", "null", "CallForwardingIndicatorListener", "null", "MessageWaitingIndicatorListener", "null", "EmergencyNumberListListener", "null", "BarringInfoListener", "null", "PhysicalChannelConfigListener", "null", "ActiveDataSubscriptionIdListener", "null", "DataActivationStateListener", "null", "CarrierNetworkListener", "null", "OutgoingEmergencyCallListener", "null", "PreciseDataConnectionStateListener", "null", "getAllCellInfo", "null", "requestCellInfoUpdate", "null", "getNeighboringCellInfo", "null", "getSimCountryIso", "null", "getNetworkCountryIso", "null", "getSimOperator", "null", "isDataEnabled", "null", "getDataActivity", "null", "getDataState", "null", "getForbiddenPlmns", "null", "getNetworkSelectionMode", "null", "setNetworkSelectionModeAutomatic", "null", "onDisplayInfoChanged", "null", "onEmergencyNumberListChanged", "null", "onBarringInfoChanged", "null", "onPhysicalChannelConfigChanged", "null", "PHONE_TYPE_NONE", "null", "DATA_ACTIVITY_IN", "null", "DATA_ACTIVITY_OUT", "null", "DATA_ACTIVITY_INOUT", "null", "DATA_ACTIVITY_DORMANT", "null", "DATA_ACTIVITY_NONE", "null", "SIM_STATE_UNKNOWN", "null", "SIM_STATE_PIN_REQUIRED", "null", "SIM_STATE_PUK_REQUIRED", "null", "SIM_STATE_NETWORK_LOCKED", "null", "SIM_STATE_NOT_READY", "null", "SIM_STATE_PERM_DISABLED", "null", "SIM_STATE_CARD_IO_ERROR", "null", "SIM_STATE_CARD_RESTRICTED", "null", "NETWORK_TYPE_UNKNOWN", "null", "NETWORK_TYPE_HSDPA", "null", "NETWORK_TYPE_HSUPA", "null", "NETWORK_TYPE_EHRPD", "null", "NETWORK_TYPE_IWLAN", "null", "NETWORK_TYPE_TD_SCDMA", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("TelephonyManager a0 = null; SubscriptionManager a1 = null; SubscriptionInfo a2 = null; CellInfo a3 = null; SignalStrength a4 = null; ServiceState a5 = null; PhoneStateListener a6 = null; TelephonyCallback a7 = null; CellIdentity a8 = null; CellSignalStrengthGsm a9 = null; CellSignalStrengthLte a10 = null; CellSignalStrengthNr a11 = null; CellSignalStrengthCdma a12 = null; CellSignalStrengthWcdma a13 = null; CellSignalStrengthTdscdma a14 = null; PhysicalChannelConfig a15 = null; BarringInfo a16 = null; PreciseDataConnectionState a17 = null; ImsCallDisconnectCause a18 = null; RegistrationFailedInfo a19 = null; CallStateListener a20 = null; CellInfoListener a21 = null; SignalStrengthsListener a22 = null; ServiceStateListener a23 = null; DisplayInfoListener a24 = null; DataConnectionStateListener a25 = null; CallForwardingIndicatorListener a26 = null; MessageWaitingIndicatorListener a27 = null; EmergencyNumberListListener a28 = null; BarringInfoListener a29 = null; PhysicalChannelConfigListener a30 = null; ActiveDataSubscriptionIdListener a31 = null; DataActivationStateListener a32 = null; CarrierNetworkListener a33 = null; OutgoingEmergencyCallListener a34 = null; PreciseDataConnectionStateListener a35 = null; getAllCellInfo a36 = null; requestCellInfoUpdate a37 = null; getNeighboringCellInfo a38 = null; getSimCountryIso a39 = null; getNetworkCountryIso a40 = null; getSimOperator a41 = null; isDataEnabled a42 = null; getDataActivity a43 = null; getDataState a44 = null; getForbiddenPlmns a45 = null; getNetworkSelectionMode a46 = null; setNetworkSelectionModeAutomatic a47 = null; onDisplayInfoChanged a48 = null; onEmergencyNumberListChanged a49 = null; onBarringInfoChanged a50 = null; onPhysicalChannelConfigChanged a51 = null; PHONE_TYPE_NONE a52 = null; DATA_ACTIVITY_IN a53 = null; DATA_ACTIVITY_OUT a54 = null; DATA_ACTIVITY_INOUT a55 = null; DATA_ACTIVITY_DORMANT a56 = null; DATA_ACTIVITY_NONE a57 = null; SIM_STATE_UNKNOWN a58 = null; SIM_STATE_PIN_REQUIRED a59 = null; SIM_STATE_PUK_REQUIRED a60 = null; SIM_STATE_NETWORK_LOCKED a61 = null; SIM_STATE_NOT_READY a62 = null; SIM_STATE_PERM_DISABLED a63 = null; SIM_STATE_CARD_IO_ERROR a64 = null; SIM_STATE_CARD_RESTRICTED a65 = null; NETWORK_TYPE_UNKNOWN a66 = null; NETWORK_TYPE_HSDPA a67 = null; NETWORK_TYPE_HSUPA a68 = null; NETWORK_TYPE_EHRPD a69 = null; NETWORK_TYPE_IWLAN a70 = null; NETWORK_TYPE_TD_SCDMA a71 = null; phone a72 = null; sim a73 = null; android a74 = null; androidx a75 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("TelephonyManager a0 = null; SubscriptionManager a1 = null; SubscriptionInfo a2 = null; CellInfo a3 = null; SignalStrength a4 = null; ServiceState a5 = null; PhoneStateListener a6 = null; TelephonyCallback a7 = null; CellIdentity a8 = null; CellSignalStrengthGsm a9 = null; CellSignalStrengthLte a10 = null; CellSignalStrengthNr a11 = null; CellSignalStrengthCdma a12 = null; CellSignalStrengthWcdma a13 = null; CellSignalStrengthTdscdma a14 = null; PhysicalChannelConfig a15 = null; BarringInfo a16 = null; PreciseDataConnectionState a17 = null; ImsCallDisconnectCause a18 = null; RegistrationFailedInfo a19 = null; CallStateListener a20 = null; CellInfoListener a21 = null; SignalStrengthsListener a22 = null; ServiceStateListener a23 = null; DisplayInfoListener a24 = null; DataConnectionStateListener a25 = null; CallForwardingIndicatorListener a26 = null; MessageWaitingIndicatorListener a27 = null; EmergencyNumberListListener a28 = null; BarringInfoListener a29 = null; PhysicalChannelConfigListener a30 = null; ActiveDataSubscriptionIdListener a31 = null; DataActivationStateListener a32 = null; CarrierNetworkListener a33 = null; OutgoingEmergencyCallListener a34 = null; PreciseDataConnectionStateListener a35 = null; getAllCellInfo a36 = null; requestCellInfoUpdate a37 = null; getNeighboringCellInfo a38 = null; getSimCountryIso a39 = null; getNetworkCountryIso a40 = null; getSimOperator a41 = null; isDataEnabled a42 = null; getDataActivity a43 = null; getDataState a44 = null; getForbiddenPlmns a45 = null; getNetworkSelectionMode a46 = null; setNetworkSelectionModeAutomatic a47 = null; onDisplayInfoChanged a48 = null; onEmergencyNumberListChanged a49 = null; onBarringInfoChanged a50 = null; onPhysicalChannelConfigChanged a51 = null; PHONE_TYPE_NONE a52 = null; DATA_ACTIVITY_IN a53 = null; DATA_ACTIVITY_OUT a54 = null; DATA_ACTIVITY_INOUT a55 = null; DATA_ACTIVITY_DORMANT a56 = null; DATA_ACTIVITY_NONE a57 = null; SIM_STATE_UNKNOWN a58 = null; SIM_STATE_PIN_REQUIRED a59 = null; SIM_STATE_PUK_REQUIRED a60 = null; SIM_STATE_NETWORK_LOCKED a61 = null; SIM_STATE_NOT_READY a62 = null; SIM_STATE_PERM_DISABLED a63 = null; SIM_STATE_CARD_IO_ERROR a64 = null; SIM_STATE_CARD_RESTRICTED a65 = null; NETWORK_TYPE_UNKNOWN a66 = null; NETWORK_TYPE_HSDPA a67 = null; NETWORK_TYPE_HSUPA a68 = null; NETWORK_TYPE_EHRPD a69 = null; NETWORK_TYPE_IWLAN a70 = null; NETWORK_TYPE_TD_SCDMA a71 = null; phone a72 = null; sim a73 = null; android a74 = null; androidx a75 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("phone a0 = null; sim a1 = null; carrier a2 = null; cellular a3 = null; telephony a4 = null; modem a5 = null; signal a6 = null; network a7 = null; android a8 = null; androidx a9 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("phone a0 = null; sim a1 = null; carrier a2 = null; cellular a3 = null; telephony a4 = null; modem a5 = null; signal a6 = null; network a7 = null; android a8 = null; androidx a9 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "TelephonyManager", "null", "val", "SubscriptionManager", "null", "val", "SubscriptionInfo", "null", "val", "CellInfo", "null", "val", "SignalStrength", "null", "val", "ServiceState", "null", "val", "PhoneStateListener", "null", "val", "TelephonyCallback", "null", "val", "CellIdentity", "null", "val", "CellSignalStrengthGsm", "null", "val", "CellSignalStrengthLte", "null", "val", "CellSignalStrengthNr", "null", "val", "CellSignalStrengthCdma", "null", "val", "CellSignalStrengthWcdma", "null", "val", "CellSignalStrengthTdscdma", "null", "val", "PhysicalChannelConfig", "null", "val", "BarringInfo", "null", "val", "PreciseDataConnectionState", "null", "val", "ImsCallDisconnectCause", "null", "val", "RegistrationFailedInfo", "null", "val", "CallStateListener", "null", "val", "CellInfoListener", "null", "val", "SignalStrengthsListener", "null", "val", "ServiceStateListener", "null", "val", "DisplayInfoListener", "null", "val", "DataConnectionStateListener", "null", "val", "CallForwardingIndicatorListener", "null", "val", "MessageWaitingIndicatorListener", "null", "val", "EmergencyNumberListListener", "null", "val", "BarringInfoListener", "null", "val", "PhysicalChannelConfigListener", "null", "val", "ActiveDataSubscriptionIdListener", "null", "val", "DataActivationStateListener", "null", "val", "CarrierNetworkListener", "null", "val", "OutgoingEmergencyCallListener", "null", "val", "PreciseDataConnectionStateListener", "null", "val", "getAllCellInfo", "null", "val", "requestCellInfoUpdate", "null", "val", "getNeighboringCellInfo", "null", "val", "getSimCountryIso", "null", "val", "getNetworkCountryIso", "null", "val", "getSimOperator", "null", "val", "isDataEnabled", "null", "val", "getDataActivity", "null", "val", "getDataState", "null", "val", "getForbiddenPlmns", "null", "val", "getNetworkSelectionMode", "null", "val", "setNetworkSelectionModeAutomatic", "null", "val", "onDisplayInfoChanged", "null", "val", "onEmergencyNumberListChanged", "null", "val", "onBarringInfoChanged", "null", "val", "onPhysicalChannelConfigChanged", "null", "val", "PHONE_TYPE_NONE", "null", "val", "DATA_ACTIVITY_IN", "null", "val", "DATA_ACTIVITY_OUT", "null", "val", "DATA_ACTIVITY_INOUT", "null", "val", "DATA_ACTIVITY_DORMANT", "null", "val", "DATA_ACTIVITY_NONE", "null", "val", "SIM_STATE_UNKNOWN", "null", "val", "SIM_STATE_PIN_REQUIRED", "null", "val", "SIM_STATE_PUK_REQUIRED", "null", "val", "SIM_STATE_NETWORK_LOCKED", "null", "val", "SIM_STATE_NOT_READY", "null", "val", "SIM_STATE_PERM_DISABLED", "null", "val", "SIM_STATE_CARD_IO_ERROR", "null", "val", "SIM_STATE_CARD_RESTRICTED", "null", "val", "NETWORK_TYPE_UNKNOWN", "null", "val", "NETWORK_TYPE_HSDPA", "null", "val", "NETWORK_TYPE_HSUPA", "null", "val", "NETWORK_TYPE_EHRPD", "null", "val", "NETWORK_TYPE_IWLAN", "null", "val", "NETWORK_TYPE_TD_SCDMA", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: TelephonyManager = null; val a1: SubscriptionManager = null; val a2: SubscriptionInfo = null; val a3: CellInfo = null; val a4: SignalStrength = null; val a5: ServiceState = null; val a6: PhoneStateListener = null; val a7: TelephonyCallback = null; val a8: CellIdentity = null; val a9: CellSignalStrengthGsm = null; val a10: CellSignalStrengthLte = null; val a11: CellSignalStrengthNr = null; val a12: CellSignalStrengthCdma = null; val a13: CellSignalStrengthWcdma = null; val a14: CellSignalStrengthTdscdma = null; val a15: PhysicalChannelConfig = null; val a16: BarringInfo = null; val a17: PreciseDataConnectionState = null; val a18: ImsCallDisconnectCause = null; val a19: RegistrationFailedInfo = null; val a20: CallStateListener = null; val a21: CellInfoListener = null; val a22: SignalStrengthsListener = null; val a23: ServiceStateListener = null; val a24: DisplayInfoListener = null; val a25: DataConnectionStateListener = null; val a26: CallForwardingIndicatorListener = null; val a27: MessageWaitingIndicatorListener = null; val a28: EmergencyNumberListListener = null; val a29: BarringInfoListener = null; val a30: PhysicalChannelConfigListener = null; val a31: ActiveDataSubscriptionIdListener = null; val a32: DataActivationStateListener = null; val a33: CarrierNetworkListener = null; val a34: OutgoingEmergencyCallListener = null; val a35: PreciseDataConnectionStateListener = null; val a36: getAllCellInfo = null; val a37: requestCellInfoUpdate = null; val a38: getNeighboringCellInfo = null; val a39: getSimCountryIso = null; val a40: getNetworkCountryIso = null; val a41: getSimOperator = null; val a42: isDataEnabled = null; val a43: getDataActivity = null; val a44: getDataState = null; val a45: getForbiddenPlmns = null; val a46: getNetworkSelectionMode = null; val a47: setNetworkSelectionModeAutomatic = null; val a48: onDisplayInfoChanged = null; val a49: onEmergencyNumberListChanged = null; val a50: onBarringInfoChanged = null; val a51: onPhysicalChannelConfigChanged = null; val a52: PHONE_TYPE_NONE = null; val a53: DATA_ACTIVITY_IN = null; val a54: DATA_ACTIVITY_OUT = null; val a55: DATA_ACTIVITY_INOUT = null; val a56: DATA_ACTIVITY_DORMANT = null; val a57: DATA_ACTIVITY_NONE = null; val a58: SIM_STATE_UNKNOWN = null; val a59: SIM_STATE_PIN_REQUIRED = null; val a60: SIM_STATE_PUK_REQUIRED = null; val a61: SIM_STATE_NETWORK_LOCKED = null; val a62: SIM_STATE_NOT_READY = null; val a63: SIM_STATE_PERM_DISABLED = null; val a64: SIM_STATE_CARD_IO_ERROR = null; val a65: SIM_STATE_CARD_RESTRICTED = null; val a66: NETWORK_TYPE_UNKNOWN = null; val a67: NETWORK_TYPE_HSDPA = null; val a68: NETWORK_TYPE_HSUPA = null; val a69: NETWORK_TYPE_EHRPD = null; val a70: NETWORK_TYPE_IWLAN = null; val a71: NETWORK_TYPE_TD_SCDMA = null; val a72: phone = null; val a73: sim = null; val a74: android = null; val a75: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: TelephonyManager = null; val a1: SubscriptionManager = null; val a2: SubscriptionInfo = null; val a3: CellInfo = null; val a4: SignalStrength = null; val a5: ServiceState = null; val a6: PhoneStateListener = null; val a7: TelephonyCallback = null; val a8: CellIdentity = null; val a9: CellSignalStrengthGsm = null; val a10: CellSignalStrengthLte = null; val a11: CellSignalStrengthNr = null; val a12: CellSignalStrengthCdma = null; val a13: CellSignalStrengthWcdma = null; val a14: CellSignalStrengthTdscdma = null; val a15: PhysicalChannelConfig = null; val a16: BarringInfo = null; val a17: PreciseDataConnectionState = null; val a18: ImsCallDisconnectCause = null; val a19: RegistrationFailedInfo = null; val a20: CallStateListener = null; val a21: CellInfoListener = null; val a22: SignalStrengthsListener = null; val a23: ServiceStateListener = null; val a24: DisplayInfoListener = null; val a25: DataConnectionStateListener = null; val a26: CallForwardingIndicatorListener = null; val a27: MessageWaitingIndicatorListener = null; val a28: EmergencyNumberListListener = null; val a29: BarringInfoListener = null; val a30: PhysicalChannelConfigListener = null; val a31: ActiveDataSubscriptionIdListener = null; val a32: DataActivationStateListener = null; val a33: CarrierNetworkListener = null; val a34: OutgoingEmergencyCallListener = null; val a35: PreciseDataConnectionStateListener = null; val a36: getAllCellInfo = null; val a37: requestCellInfoUpdate = null; val a38: getNeighboringCellInfo = null; val a39: getSimCountryIso = null; val a40: getNetworkCountryIso = null; val a41: getSimOperator = null; val a42: isDataEnabled = null; val a43: getDataActivity = null; val a44: getDataState = null; val a45: getForbiddenPlmns = null; val a46: getNetworkSelectionMode = null; val a47: setNetworkSelectionModeAutomatic = null; val a48: onDisplayInfoChanged = null; val a49: onEmergencyNumberListChanged = null; val a50: onBarringInfoChanged = null; val a51: onPhysicalChannelConfigChanged = null; val a52: PHONE_TYPE_NONE = null; val a53: DATA_ACTIVITY_IN = null; val a54: DATA_ACTIVITY_OUT = null; val a55: DATA_ACTIVITY_INOUT = null; val a56: DATA_ACTIVITY_DORMANT = null; val a57: DATA_ACTIVITY_NONE = null; val a58: SIM_STATE_UNKNOWN = null; val a59: SIM_STATE_PIN_REQUIRED = null; val a60: SIM_STATE_PUK_REQUIRED = null; val a61: SIM_STATE_NETWORK_LOCKED = null; val a62: SIM_STATE_NOT_READY = null; val a63: SIM_STATE_PERM_DISABLED = null; val a64: SIM_STATE_CARD_IO_ERROR = null; val a65: SIM_STATE_CARD_RESTRICTED = null; val a66: NETWORK_TYPE_UNKNOWN = null; val a67: NETWORK_TYPE_HSDPA = null; val a68: NETWORK_TYPE_HSUPA = null; val a69: NETWORK_TYPE_EHRPD = null; val a70: NETWORK_TYPE_IWLAN = null; val a71: NETWORK_TYPE_TD_SCDMA = null; val a72: phone = null; val a73: sim = null; val a74: android = null; val a75: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: phone = null; val a1: sim = null; val a2: carrier = null; val a3: cellular = null; val a4: telephony = null; val a5: modem = null; val a6: signal = null; val a7: network = null; val a8: android = null; val a9: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: phone = null; val a1: sim = null; val a2: carrier = null; val a3: cellular = null; val a4: telephony = null; val a5: modem = null; val a6: signal = null; val a7: network = null; val a8: android = null; val a9: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun telephonydeep454JsSwiftGroovyObjc() {
        // v0.1.454 telephonydeep audit: JS navigator and window dye as before, Swift CTTelephonyNetworkInfo dyes as before, Groovy getAllCellInfo dyes, ObjC CTTelephonyNetworkInfo dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = phone; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = phone; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = phone; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = phone; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: phone = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: phone = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: phone = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: phone = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "CTTelephonyNetworkInfo", "var", "var", "let", "true"),
            keywords("var a0: CTTelephonyNetworkInfo = x; var a1: foundation = x; var a2: phone = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CTTelephonyNetworkInfo = x; var a1: foundation = x; var a2: phone = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "CTTelephonyNetworkInfo", "var", "var", "let", "true"),
            keywords("var a0: CTTelephonyNetworkInfo = x; var a1: foundation = x; var a2: phone = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CTTelephonyNetworkInfo = x; var a1: foundation = x; var a2: phone = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("TelephonyManager", "null", "SubscriptionManager", "null", "SubscriptionInfo", "null", "CellInfo", "null", "SignalStrength", "null", "ServiceState", "null", "PhoneStateListener", "null", "TelephonyCallback", "null", "CellIdentity", "null", "CellSignalStrengthGsm", "null", "CellSignalStrengthLte", "null", "CellSignalStrengthNr", "null", "CellSignalStrengthCdma", "null", "CellSignalStrengthWcdma", "null", "CellSignalStrengthTdscdma", "null", "PhysicalChannelConfig", "null", "BarringInfo", "null", "PreciseDataConnectionState", "null", "ImsCallDisconnectCause", "null", "RegistrationFailedInfo", "null", "CallStateListener", "null", "CellInfoListener", "null", "SignalStrengthsListener", "null", "ServiceStateListener", "null", "DisplayInfoListener", "null", "DataConnectionStateListener", "null", "CallForwardingIndicatorListener", "null", "MessageWaitingIndicatorListener", "null", "EmergencyNumberListListener", "null", "BarringInfoListener", "null", "PhysicalChannelConfigListener", "null", "ActiveDataSubscriptionIdListener", "null", "DataActivationStateListener", "null", "CarrierNetworkListener", "null", "OutgoingEmergencyCallListener", "null", "PreciseDataConnectionStateListener", "null", "getAllCellInfo", "null", "requestCellInfoUpdate", "null", "getNeighboringCellInfo", "null", "getSimCountryIso", "null", "getNetworkCountryIso", "null", "getSimOperator", "null", "isDataEnabled", "null", "getDataActivity", "null", "getDataState", "null", "getForbiddenPlmns", "null", "getNetworkSelectionMode", "null", "setNetworkSelectionModeAutomatic", "null", "onDisplayInfoChanged", "null", "onEmergencyNumberListChanged", "null", "onBarringInfoChanged", "null", "onPhysicalChannelConfigChanged", "null", "PHONE_TYPE_NONE", "null", "DATA_ACTIVITY_IN", "null", "DATA_ACTIVITY_OUT", "null", "DATA_ACTIVITY_INOUT", "null", "DATA_ACTIVITY_DORMANT", "null", "DATA_ACTIVITY_NONE", "null", "SIM_STATE_UNKNOWN", "null", "SIM_STATE_PIN_REQUIRED", "null", "SIM_STATE_PUK_REQUIRED", "null", "SIM_STATE_NETWORK_LOCKED", "null", "SIM_STATE_NOT_READY", "null", "SIM_STATE_PERM_DISABLED", "null", "SIM_STATE_CARD_IO_ERROR", "null", "SIM_STATE_CARD_RESTRICTED", "null", "NETWORK_TYPE_UNKNOWN", "null", "NETWORK_TYPE_HSDPA", "null", "NETWORK_TYPE_HSUPA", "null", "NETWORK_TYPE_EHRPD", "null", "NETWORK_TYPE_IWLAN", "null", "NETWORK_TYPE_TD_SCDMA", "null", "null", "null", "null", "null", "def", "true"),
            keywords("TelephonyManager a0 = null; SubscriptionManager a1 = null; SubscriptionInfo a2 = null; CellInfo a3 = null; SignalStrength a4 = null; ServiceState a5 = null; PhoneStateListener a6 = null; TelephonyCallback a7 = null; CellIdentity a8 = null; CellSignalStrengthGsm a9 = null; CellSignalStrengthLte a10 = null; CellSignalStrengthNr a11 = null; CellSignalStrengthCdma a12 = null; CellSignalStrengthWcdma a13 = null; CellSignalStrengthTdscdma a14 = null; PhysicalChannelConfig a15 = null; BarringInfo a16 = null; PreciseDataConnectionState a17 = null; ImsCallDisconnectCause a18 = null; RegistrationFailedInfo a19 = null; CallStateListener a20 = null; CellInfoListener a21 = null; SignalStrengthsListener a22 = null; ServiceStateListener a23 = null; DisplayInfoListener a24 = null; DataConnectionStateListener a25 = null; CallForwardingIndicatorListener a26 = null; MessageWaitingIndicatorListener a27 = null; EmergencyNumberListListener a28 = null; BarringInfoListener a29 = null; PhysicalChannelConfigListener a30 = null; ActiveDataSubscriptionIdListener a31 = null; DataActivationStateListener a32 = null; CarrierNetworkListener a33 = null; OutgoingEmergencyCallListener a34 = null; PreciseDataConnectionStateListener a35 = null; getAllCellInfo a36 = null; requestCellInfoUpdate a37 = null; getNeighboringCellInfo a38 = null; getSimCountryIso a39 = null; getNetworkCountryIso a40 = null; getSimOperator a41 = null; isDataEnabled a42 = null; getDataActivity a43 = null; getDataState a44 = null; getForbiddenPlmns a45 = null; getNetworkSelectionMode a46 = null; setNetworkSelectionModeAutomatic a47 = null; onDisplayInfoChanged a48 = null; onEmergencyNumberListChanged a49 = null; onBarringInfoChanged a50 = null; onPhysicalChannelConfigChanged a51 = null; PHONE_TYPE_NONE a52 = null; DATA_ACTIVITY_IN a53 = null; DATA_ACTIVITY_OUT a54 = null; DATA_ACTIVITY_INOUT a55 = null; DATA_ACTIVITY_DORMANT a56 = null; DATA_ACTIVITY_NONE a57 = null; SIM_STATE_UNKNOWN a58 = null; SIM_STATE_PIN_REQUIRED a59 = null; SIM_STATE_PUK_REQUIRED a60 = null; SIM_STATE_NETWORK_LOCKED a61 = null; SIM_STATE_NOT_READY a62 = null; SIM_STATE_PERM_DISABLED a63 = null; SIM_STATE_CARD_IO_ERROR a64 = null; SIM_STATE_CARD_RESTRICTED a65 = null; NETWORK_TYPE_UNKNOWN a66 = null; NETWORK_TYPE_HSDPA a67 = null; NETWORK_TYPE_HSUPA a68 = null; NETWORK_TYPE_EHRPD a69 = null; NETWORK_TYPE_IWLAN a70 = null; NETWORK_TYPE_TD_SCDMA a71 = null; phone a72 = null; sim a73 = null; android a74 = null; androidx a75 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("TelephonyManager a0 = null; SubscriptionManager a1 = null; SubscriptionInfo a2 = null; CellInfo a3 = null; SignalStrength a4 = null; ServiceState a5 = null; PhoneStateListener a6 = null; TelephonyCallback a7 = null; CellIdentity a8 = null; CellSignalStrengthGsm a9 = null; CellSignalStrengthLte a10 = null; CellSignalStrengthNr a11 = null; CellSignalStrengthCdma a12 = null; CellSignalStrengthWcdma a13 = null; CellSignalStrengthTdscdma a14 = null; PhysicalChannelConfig a15 = null; BarringInfo a16 = null; PreciseDataConnectionState a17 = null; ImsCallDisconnectCause a18 = null; RegistrationFailedInfo a19 = null; CallStateListener a20 = null; CellInfoListener a21 = null; SignalStrengthsListener a22 = null; ServiceStateListener a23 = null; DisplayInfoListener a24 = null; DataConnectionStateListener a25 = null; CallForwardingIndicatorListener a26 = null; MessageWaitingIndicatorListener a27 = null; EmergencyNumberListListener a28 = null; BarringInfoListener a29 = null; PhysicalChannelConfigListener a30 = null; ActiveDataSubscriptionIdListener a31 = null; DataActivationStateListener a32 = null; CarrierNetworkListener a33 = null; OutgoingEmergencyCallListener a34 = null; PreciseDataConnectionStateListener a35 = null; getAllCellInfo a36 = null; requestCellInfoUpdate a37 = null; getNeighboringCellInfo a38 = null; getSimCountryIso a39 = null; getNetworkCountryIso a40 = null; getSimOperator a41 = null; isDataEnabled a42 = null; getDataActivity a43 = null; getDataState a44 = null; getForbiddenPlmns a45 = null; getNetworkSelectionMode a46 = null; setNetworkSelectionModeAutomatic a47 = null; onDisplayInfoChanged a48 = null; onEmergencyNumberListChanged a49 = null; onBarringInfoChanged a50 = null; onPhysicalChannelConfigChanged a51 = null; PHONE_TYPE_NONE a52 = null; DATA_ACTIVITY_IN a53 = null; DATA_ACTIVITY_OUT a54 = null; DATA_ACTIVITY_INOUT a55 = null; DATA_ACTIVITY_DORMANT a56 = null; DATA_ACTIVITY_NONE a57 = null; SIM_STATE_UNKNOWN a58 = null; SIM_STATE_PIN_REQUIRED a59 = null; SIM_STATE_PUK_REQUIRED a60 = null; SIM_STATE_NETWORK_LOCKED a61 = null; SIM_STATE_NOT_READY a62 = null; SIM_STATE_PERM_DISABLED a63 = null; SIM_STATE_CARD_IO_ERROR a64 = null; SIM_STATE_CARD_RESTRICTED a65 = null; NETWORK_TYPE_UNKNOWN a66 = null; NETWORK_TYPE_HSDPA a67 = null; NETWORK_TYPE_HSUPA a68 = null; NETWORK_TYPE_EHRPD a69 = null; NETWORK_TYPE_IWLAN a70 = null; NETWORK_TYPE_TD_SCDMA a71 = null; phone a72 = null; sim a73 = null; android a74 = null; androidx a75 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("phone a0 = null; sim a1 = null; carrier a2 = null; cellular a3 = null; telephony a4 = null; modem a5 = null; signal a6 = null; network a7 = null; android a8 = null; androidx a9 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("phone a0 = null; sim a1 = null; carrier a2 = null; cellular a3 = null; telephony a4 = null; modem a5 = null; signal a6 = null; network a7 = null; android a8 = null; androidx a9 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("CTTelephonyNetworkInfo", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CTTelephonyNetworkInfo *a0 = nil; foundation *a1 = nil; phone *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CTTelephonyNetworkInfo *a0 = nil; foundation *a1 = nil; phone *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("CTTelephonyNetworkInfo", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CTTelephonyNetworkInfo *a0 = nil; foundation *a1 = nil; phone *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CTTelephonyNetworkInfo *a0 = nil; foundation *a1 = nil; phone *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun telephonydeep454DartCsHtmlPythonConfirm() {
        // v0.1.454 telephonydeep audit: Dart Phone dyes as before, C# ContactPhone dyes as before; HTML data-phone dyes as before, Python phone stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "Phone", "var", "var", "var", "var", "true"),
            keywords("var a0: Phone = x; var a1: phone = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Phone = x; var a1: phone = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "Phone", "var", "var", "var", "var", "true"),
            keywords("var a0: Phone = x; var a1: phone = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Phone = x; var a1: phone = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("ContactPhone", "null", "null", "null", "null", "bool", "true"),
            keywords("ContactPhone a0 = null; windows a1 = null; system a2 = null; phone a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ContactPhone a0 = null; windows a1 = null; system a2 = null; phone a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("ContactPhone", "null", "null", "null", "null", "bool", "true"),
            keywords("ContactPhone a0 = null; windows a1 = null; system a2 = null; phone a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ContactPhone a0 = null; windows a1 = null; system a2 = null; phone a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-phone", "job", "</div", "<script", "</script"),
            keywords("<div data-phone=\"secret\" job=\"x\"></div><script>const a = phone;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-phone=\"secret\" job=\"x\"></div><script>const a = phone;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-phone", "job", "</div", "<script", "</script"),
            keywords("<div data-phone=\"secret\" job=\"x\"></div><script>const a = phone;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-phone=\"secret\" job=\"x\"></div><script>const a = phone;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = TelephonyManager\nb = phone\nc = NETWORK_TYPE_IWLAN\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = TelephonyManager\nb = phone\nc = NETWORK_TYPE_IWLAN\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = TelephonyManager\nb = phone\nc = NETWORK_TYPE_IWLAN\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = TelephonyManager\nb = phone\nc = NETWORK_TYPE_IWLAN\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: TelephonyDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: TelephonyDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 454\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 454\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 454\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 454\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = TelephonyDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = TelephonyDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 454; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 454; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 454\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 454\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 454\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 454\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 454; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 454; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 454; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 454; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("a { color: black; } @media print { a { color: black; } }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf<String>(),
            strings("a { color: black; } @media print { a { color: black; } }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: TelephonyDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: TelephonyDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 454\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 454\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 454\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 454\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = TelephonyDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = TelephonyDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 454; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 454; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 454\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 454\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 454\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 454\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 454; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 454; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 454; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 454; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("a { color: black; } @media print { a { color: black; } }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf<String>(),
            strings("a { color: black; } @media print { a { color: black; } }", SyntaxLanguage.CSS)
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
            keywords("TelephonyDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("TelephonyDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("TelephonyDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("TelephonyDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
