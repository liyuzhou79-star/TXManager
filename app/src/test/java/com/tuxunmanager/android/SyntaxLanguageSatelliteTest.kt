package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageSatelliteTest: satellite audit tests
 * in v0.1.405 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageSatelliteTest {

    @Test
    fun satellite405KotlinJavaScala() {
        // v0.1.405 satellite audit: Kotlin SatelliteManager and ACTION_EMERGENCY_ASSISTANCE, Java SatelliteModemStateCallback, Scala SatelliteManager, EmergencyNumber dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "EmergencyNumber", "val", "TelephonyManager", "val", "ROLE_EMERGENCY", "val", "SatelliteManager", "val", "SatelliteModemStateCallback", "val", "SatelliteProvisionStateCallback", "val", "SatelliteSupportedStateCallback", "val", "SatelliteStateChangeListener", "val", "NtnSignalStrength", "val", "NtnSignalStrengthCallback", "val", "SatelliteException", "val", "registerForModemStateChanged", "val", "unregisterForModemStateChanged", "val", "registerForNtnSignalStrengthChanged", "val", "unregisterForNtnSignalStrengthChanged", "val", "registerForSupportedStateChanged", "val", "unregisterForSupportedStateChanged", "val", "registerForProvisionStateChanged", "val", "unregisterForProvisionStateChanged", "val", "requestIsProvisioned", "val", "isSatelliteAllowedForCurrentLocation", "val", "onSatelliteModemStateChanged", "val", "onNtnSignalStrengthChanged", "val", "registerStateChangeListener", "val", "unregisterStateChangeListener", "val", "onEnabledStateChanged", "val", "SATELLITE_SERVICE", "val", "FEATURE_TELEPHONY_SATELLITE", "val", "PROPERTY_SATELLITE_DATA_OPTIMIZED", "val", "SATELLITE_RESULT_SUCCESS", "val", "SATELLITE_RESULT_ERROR", "val", "SATELLITE_MODEM_STATE_CONNECTED", "val", "SATELLITE_MODEM_STATE_DATAGRAM_RETRYING", "val", "SATELLITE_MODEM_STATE_DATAGRAM_TRANSFERRING", "val", "SATELLITE_MODEM_STATE_IDLE", "val", "SATELLITE_MODEM_STATE_LISTENING", "val", "SATELLITE_MODEM_STATE_NOT_CONNECTED", "val", "SATELLITE_MODEM_STATE_OFF", "val", "SATELLITE_MODEM_STATE_UNAVAILABLE", "val", "SATELLITE_MODEM_STATE_UNKNOWN", "val", "getEmergencyNumberList", "val", "isEmergencyNumber", "val", "isPotentialEmergencyNumber", "val", "isLocalEmergencyNumber", "val", "convertToEmergencyNumber", "val", "getEmergencyCallRouting", "val", "getEmergencyNumberSources", "val", "getEmergencyServiceCategories", "val", "getEmergencyUrns", "val", "isInEmergencyServiceCategories", "val", "notifyOtaEmergencyNumberDbInstalled", "val", "ACTION_EMERGENCY_ASSISTANCE", "val", "ACTION_CALL_EMERGENCY", "val", "ACTION_EMERGENCY_CALLBACK_MODE_CHANGED", "val", "ACTION_EMERGENCY_CALL_STATE_CHANGED", "val", "ACTION_UPDATE_EMERGENCY_NUMBER_DB", "val", "EXTRA_PHONE_IN_ECM_STATE", "val", "EMERGENCY_CALL_ROUTING_EMERGENCY", "val", "EMERGENCY_CALL_ROUTING_NORMAL", "val", "EMERGENCY_CALL_ROUTING_UNKNOWN", "val", "EMERGENCY_NUMBER_SOURCE_DATABASE", "val", "EMERGENCY_NUMBER_SOURCE_DEFAULT", "val", "EMERGENCY_NUMBER_SOURCE_MODEM_CONFIG", "val", "EMERGENCY_NUMBER_SOURCE_NETWORK_SIGNALING", "val", "EMERGENCY_NUMBER_SOURCE_SIM", "val", "EMERGENCY_SERVICE_CATEGORY_AIEC", "val", "EMERGENCY_SERVICE_CATEGORY_AMBULANCE", "val", "EMERGENCY_SERVICE_CATEGORY_FIRE_BRIGADE", "val", "EMERGENCY_SERVICE_CATEGORY_MARINE_GUARD", "val", "EMERGENCY_SERVICE_CATEGORY_MIEC", "val", "EMERGENCY_SERVICE_CATEGORY_MOUNTAIN_RESCUE", "val", "EMERGENCY_SERVICE_CATEGORY_POLICE", "val", "EMERGENCY_SERVICE_CATEGORY_UNSPECIFIED", "val", "STATE_EMERGENCY_ONLY", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: EmergencyNumber = x; val a1: TelephonyManager = x; val a2: ROLE_EMERGENCY = x; val a3: SatelliteManager = x; val a4: SatelliteModemStateCallback = x; val a5: SatelliteProvisionStateCallback = x; val a6: SatelliteSupportedStateCallback = x; val a7: SatelliteStateChangeListener = x; val a8: NtnSignalStrength = x; val a9: NtnSignalStrengthCallback = x; val a10: SatelliteException = x; val a11: registerForModemStateChanged = x; val a12: unregisterForModemStateChanged = x; val a13: registerForNtnSignalStrengthChanged = x; val a14: unregisterForNtnSignalStrengthChanged = x; val a15: registerForSupportedStateChanged = x; val a16: unregisterForSupportedStateChanged = x; val a17: registerForProvisionStateChanged = x; val a18: unregisterForProvisionStateChanged = x; val a19: requestIsProvisioned = x; val a20: isSatelliteAllowedForCurrentLocation = x; val a21: onSatelliteModemStateChanged = x; val a22: onNtnSignalStrengthChanged = x; val a23: registerStateChangeListener = x; val a24: unregisterStateChangeListener = x; val a25: onEnabledStateChanged = x; val a26: SATELLITE_SERVICE = x; val a27: FEATURE_TELEPHONY_SATELLITE = x; val a28: PROPERTY_SATELLITE_DATA_OPTIMIZED = x; val a29: SATELLITE_RESULT_SUCCESS = x; val a30: SATELLITE_RESULT_ERROR = x; val a31: SATELLITE_MODEM_STATE_CONNECTED = x; val a32: SATELLITE_MODEM_STATE_DATAGRAM_RETRYING = x; val a33: SATELLITE_MODEM_STATE_DATAGRAM_TRANSFERRING = x; val a34: SATELLITE_MODEM_STATE_IDLE = x; val a35: SATELLITE_MODEM_STATE_LISTENING = x; val a36: SATELLITE_MODEM_STATE_NOT_CONNECTED = x; val a37: SATELLITE_MODEM_STATE_OFF = x; val a38: SATELLITE_MODEM_STATE_UNAVAILABLE = x; val a39: SATELLITE_MODEM_STATE_UNKNOWN = x; val a40: getEmergencyNumberList = x; val a41: isEmergencyNumber = x; val a42: isPotentialEmergencyNumber = x; val a43: isLocalEmergencyNumber = x; val a44: convertToEmergencyNumber = x; val a45: getEmergencyCallRouting = x; val a46: getEmergencyNumberSources = x; val a47: getEmergencyServiceCategories = x; val a48: getEmergencyUrns = x; val a49: isInEmergencyServiceCategories = x; val a50: notifyOtaEmergencyNumberDbInstalled = x; val a51: ACTION_EMERGENCY_ASSISTANCE = x; val a52: ACTION_CALL_EMERGENCY = x; val a53: ACTION_EMERGENCY_CALLBACK_MODE_CHANGED = x; val a54: ACTION_EMERGENCY_CALL_STATE_CHANGED = x; val a55: ACTION_UPDATE_EMERGENCY_NUMBER_DB = x; val a56: EXTRA_PHONE_IN_ECM_STATE = x; val a57: EMERGENCY_CALL_ROUTING_EMERGENCY = x; val a58: EMERGENCY_CALL_ROUTING_NORMAL = x; val a59: EMERGENCY_CALL_ROUTING_UNKNOWN = x; val a60: EMERGENCY_NUMBER_SOURCE_DATABASE = x; val a61: EMERGENCY_NUMBER_SOURCE_DEFAULT = x; val a62: EMERGENCY_NUMBER_SOURCE_MODEM_CONFIG = x; val a63: EMERGENCY_NUMBER_SOURCE_NETWORK_SIGNALING = x; val a64: EMERGENCY_NUMBER_SOURCE_SIM = x; val a65: EMERGENCY_SERVICE_CATEGORY_AIEC = x; val a66: EMERGENCY_SERVICE_CATEGORY_AMBULANCE = x; val a67: EMERGENCY_SERVICE_CATEGORY_FIRE_BRIGADE = x; val a68: EMERGENCY_SERVICE_CATEGORY_MARINE_GUARD = x; val a69: EMERGENCY_SERVICE_CATEGORY_MIEC = x; val a70: EMERGENCY_SERVICE_CATEGORY_MOUNTAIN_RESCUE = x; val a71: EMERGENCY_SERVICE_CATEGORY_POLICE = x; val a72: EMERGENCY_SERVICE_CATEGORY_UNSPECIFIED = x; val a73: STATE_EMERGENCY_ONLY = x; val a74: satellite = x; val a75: emergency = x; val a76: sos = x; val a77: ntn = x; val a78: modem = x; val a79: android = x; val a80: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: EmergencyNumber = x; val a1: TelephonyManager = x; val a2: ROLE_EMERGENCY = x; val a3: SatelliteManager = x; val a4: SatelliteModemStateCallback = x; val a5: SatelliteProvisionStateCallback = x; val a6: SatelliteSupportedStateCallback = x; val a7: SatelliteStateChangeListener = x; val a8: NtnSignalStrength = x; val a9: NtnSignalStrengthCallback = x; val a10: SatelliteException = x; val a11: registerForModemStateChanged = x; val a12: unregisterForModemStateChanged = x; val a13: registerForNtnSignalStrengthChanged = x; val a14: unregisterForNtnSignalStrengthChanged = x; val a15: registerForSupportedStateChanged = x; val a16: unregisterForSupportedStateChanged = x; val a17: registerForProvisionStateChanged = x; val a18: unregisterForProvisionStateChanged = x; val a19: requestIsProvisioned = x; val a20: isSatelliteAllowedForCurrentLocation = x; val a21: onSatelliteModemStateChanged = x; val a22: onNtnSignalStrengthChanged = x; val a23: registerStateChangeListener = x; val a24: unregisterStateChangeListener = x; val a25: onEnabledStateChanged = x; val a26: SATELLITE_SERVICE = x; val a27: FEATURE_TELEPHONY_SATELLITE = x; val a28: PROPERTY_SATELLITE_DATA_OPTIMIZED = x; val a29: SATELLITE_RESULT_SUCCESS = x; val a30: SATELLITE_RESULT_ERROR = x; val a31: SATELLITE_MODEM_STATE_CONNECTED = x; val a32: SATELLITE_MODEM_STATE_DATAGRAM_RETRYING = x; val a33: SATELLITE_MODEM_STATE_DATAGRAM_TRANSFERRING = x; val a34: SATELLITE_MODEM_STATE_IDLE = x; val a35: SATELLITE_MODEM_STATE_LISTENING = x; val a36: SATELLITE_MODEM_STATE_NOT_CONNECTED = x; val a37: SATELLITE_MODEM_STATE_OFF = x; val a38: SATELLITE_MODEM_STATE_UNAVAILABLE = x; val a39: SATELLITE_MODEM_STATE_UNKNOWN = x; val a40: getEmergencyNumberList = x; val a41: isEmergencyNumber = x; val a42: isPotentialEmergencyNumber = x; val a43: isLocalEmergencyNumber = x; val a44: convertToEmergencyNumber = x; val a45: getEmergencyCallRouting = x; val a46: getEmergencyNumberSources = x; val a47: getEmergencyServiceCategories = x; val a48: getEmergencyUrns = x; val a49: isInEmergencyServiceCategories = x; val a50: notifyOtaEmergencyNumberDbInstalled = x; val a51: ACTION_EMERGENCY_ASSISTANCE = x; val a52: ACTION_CALL_EMERGENCY = x; val a53: ACTION_EMERGENCY_CALLBACK_MODE_CHANGED = x; val a54: ACTION_EMERGENCY_CALL_STATE_CHANGED = x; val a55: ACTION_UPDATE_EMERGENCY_NUMBER_DB = x; val a56: EXTRA_PHONE_IN_ECM_STATE = x; val a57: EMERGENCY_CALL_ROUTING_EMERGENCY = x; val a58: EMERGENCY_CALL_ROUTING_NORMAL = x; val a59: EMERGENCY_CALL_ROUTING_UNKNOWN = x; val a60: EMERGENCY_NUMBER_SOURCE_DATABASE = x; val a61: EMERGENCY_NUMBER_SOURCE_DEFAULT = x; val a62: EMERGENCY_NUMBER_SOURCE_MODEM_CONFIG = x; val a63: EMERGENCY_NUMBER_SOURCE_NETWORK_SIGNALING = x; val a64: EMERGENCY_NUMBER_SOURCE_SIM = x; val a65: EMERGENCY_SERVICE_CATEGORY_AIEC = x; val a66: EMERGENCY_SERVICE_CATEGORY_AMBULANCE = x; val a67: EMERGENCY_SERVICE_CATEGORY_FIRE_BRIGADE = x; val a68: EMERGENCY_SERVICE_CATEGORY_MARINE_GUARD = x; val a69: EMERGENCY_SERVICE_CATEGORY_MIEC = x; val a70: EMERGENCY_SERVICE_CATEGORY_MOUNTAIN_RESCUE = x; val a71: EMERGENCY_SERVICE_CATEGORY_POLICE = x; val a72: EMERGENCY_SERVICE_CATEGORY_UNSPECIFIED = x; val a73: STATE_EMERGENCY_ONLY = x; val a74: satellite = x; val a75: emergency = x; val a76: sos = x; val a77: ntn = x; val a78: modem = x; val a79: android = x; val a80: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: SatelliteDatagramCallback = x; val a1: SatellitePointingInfo = x; val a2: SatelliteSubscriberInfo = x; val a3: requestIsSupported = x; val a4: isSatelliteSupported = x; val a5: getSatelliteModemState = x; val a6: sendDatagram = x; val a7: startSatelliteProvisioning = x; val a8: ACTION_SATELLITE_STATE_CHANGED = x; val a9: isInEmergencyCallbackMode = x; val a10: getEmergencyCallbackModeTimeout = x; val a11: KEY_EMERGENCY_CALLBACK_MODE_SUPPORTED_BOOL = x; val a12: ImsEmergency = x; val a13: satellite = x; val a14: emergency = x; val a15: sos = x; val a16: ntn = x; val a17: modem = x; val a18: android = x; val a19: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: SatelliteDatagramCallback = x; val a1: SatellitePointingInfo = x; val a2: SatelliteSubscriberInfo = x; val a3: requestIsSupported = x; val a4: isSatelliteSupported = x; val a5: getSatelliteModemState = x; val a6: sendDatagram = x; val a7: startSatelliteProvisioning = x; val a8: ACTION_SATELLITE_STATE_CHANGED = x; val a9: isInEmergencyCallbackMode = x; val a10: getEmergencyCallbackModeTimeout = x; val a11: KEY_EMERGENCY_CALLBACK_MODE_SUPPORTED_BOOL = x; val a12: ImsEmergency = x; val a13: satellite = x; val a14: emergency = x; val a15: sos = x; val a16: ntn = x; val a17: modem = x; val a18: android = x; val a19: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("EmergencyNumber", "null", "TelephonyManager", "null", "ROLE_EMERGENCY", "null", "SatelliteManager", "null", "SatelliteModemStateCallback", "null", "SatelliteProvisionStateCallback", "null", "SatelliteSupportedStateCallback", "null", "SatelliteStateChangeListener", "null", "NtnSignalStrength", "null", "NtnSignalStrengthCallback", "null", "SatelliteException", "null", "registerForModemStateChanged", "null", "unregisterForModemStateChanged", "null", "registerForNtnSignalStrengthChanged", "null", "unregisterForNtnSignalStrengthChanged", "null", "registerForSupportedStateChanged", "null", "unregisterForSupportedStateChanged", "null", "registerForProvisionStateChanged", "null", "unregisterForProvisionStateChanged", "null", "requestIsProvisioned", "null", "isSatelliteAllowedForCurrentLocation", "null", "onSatelliteModemStateChanged", "null", "onNtnSignalStrengthChanged", "null", "registerStateChangeListener", "null", "unregisterStateChangeListener", "null", "onEnabledStateChanged", "null", "SATELLITE_SERVICE", "null", "FEATURE_TELEPHONY_SATELLITE", "null", "PROPERTY_SATELLITE_DATA_OPTIMIZED", "null", "SATELLITE_RESULT_SUCCESS", "null", "SATELLITE_RESULT_ERROR", "null", "SATELLITE_MODEM_STATE_CONNECTED", "null", "SATELLITE_MODEM_STATE_DATAGRAM_RETRYING", "null", "SATELLITE_MODEM_STATE_DATAGRAM_TRANSFERRING", "null", "SATELLITE_MODEM_STATE_IDLE", "null", "SATELLITE_MODEM_STATE_LISTENING", "null", "SATELLITE_MODEM_STATE_NOT_CONNECTED", "null", "SATELLITE_MODEM_STATE_OFF", "null", "SATELLITE_MODEM_STATE_UNAVAILABLE", "null", "SATELLITE_MODEM_STATE_UNKNOWN", "null", "getEmergencyNumberList", "null", "isEmergencyNumber", "null", "isPotentialEmergencyNumber", "null", "isLocalEmergencyNumber", "null", "convertToEmergencyNumber", "null", "getEmergencyCallRouting", "null", "getEmergencyNumberSources", "null", "getEmergencyServiceCategories", "null", "getEmergencyUrns", "null", "isInEmergencyServiceCategories", "null", "notifyOtaEmergencyNumberDbInstalled", "null", "ACTION_EMERGENCY_ASSISTANCE", "null", "ACTION_CALL_EMERGENCY", "null", "ACTION_EMERGENCY_CALLBACK_MODE_CHANGED", "null", "ACTION_EMERGENCY_CALL_STATE_CHANGED", "null", "ACTION_UPDATE_EMERGENCY_NUMBER_DB", "null", "EXTRA_PHONE_IN_ECM_STATE", "null", "EMERGENCY_CALL_ROUTING_EMERGENCY", "null", "EMERGENCY_CALL_ROUTING_NORMAL", "null", "EMERGENCY_CALL_ROUTING_UNKNOWN", "null", "EMERGENCY_NUMBER_SOURCE_DATABASE", "null", "EMERGENCY_NUMBER_SOURCE_DEFAULT", "null", "EMERGENCY_NUMBER_SOURCE_MODEM_CONFIG", "null", "EMERGENCY_NUMBER_SOURCE_NETWORK_SIGNALING", "null", "EMERGENCY_NUMBER_SOURCE_SIM", "null", "EMERGENCY_SERVICE_CATEGORY_AIEC", "null", "EMERGENCY_SERVICE_CATEGORY_AMBULANCE", "null", "EMERGENCY_SERVICE_CATEGORY_FIRE_BRIGADE", "null", "EMERGENCY_SERVICE_CATEGORY_MARINE_GUARD", "null", "EMERGENCY_SERVICE_CATEGORY_MIEC", "null", "EMERGENCY_SERVICE_CATEGORY_MOUNTAIN_RESCUE", "null", "EMERGENCY_SERVICE_CATEGORY_POLICE", "null", "EMERGENCY_SERVICE_CATEGORY_UNSPECIFIED", "null", "STATE_EMERGENCY_ONLY", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("EmergencyNumber a0 = null; TelephonyManager a1 = null; ROLE_EMERGENCY a2 = null; SatelliteManager a3 = null; SatelliteModemStateCallback a4 = null; SatelliteProvisionStateCallback a5 = null; SatelliteSupportedStateCallback a6 = null; SatelliteStateChangeListener a7 = null; NtnSignalStrength a8 = null; NtnSignalStrengthCallback a9 = null; SatelliteException a10 = null; registerForModemStateChanged a11 = null; unregisterForModemStateChanged a12 = null; registerForNtnSignalStrengthChanged a13 = null; unregisterForNtnSignalStrengthChanged a14 = null; registerForSupportedStateChanged a15 = null; unregisterForSupportedStateChanged a16 = null; registerForProvisionStateChanged a17 = null; unregisterForProvisionStateChanged a18 = null; requestIsProvisioned a19 = null; isSatelliteAllowedForCurrentLocation a20 = null; onSatelliteModemStateChanged a21 = null; onNtnSignalStrengthChanged a22 = null; registerStateChangeListener a23 = null; unregisterStateChangeListener a24 = null; onEnabledStateChanged a25 = null; SATELLITE_SERVICE a26 = null; FEATURE_TELEPHONY_SATELLITE a27 = null; PROPERTY_SATELLITE_DATA_OPTIMIZED a28 = null; SATELLITE_RESULT_SUCCESS a29 = null; SATELLITE_RESULT_ERROR a30 = null; SATELLITE_MODEM_STATE_CONNECTED a31 = null; SATELLITE_MODEM_STATE_DATAGRAM_RETRYING a32 = null; SATELLITE_MODEM_STATE_DATAGRAM_TRANSFERRING a33 = null; SATELLITE_MODEM_STATE_IDLE a34 = null; SATELLITE_MODEM_STATE_LISTENING a35 = null; SATELLITE_MODEM_STATE_NOT_CONNECTED a36 = null; SATELLITE_MODEM_STATE_OFF a37 = null; SATELLITE_MODEM_STATE_UNAVAILABLE a38 = null; SATELLITE_MODEM_STATE_UNKNOWN a39 = null; getEmergencyNumberList a40 = null; isEmergencyNumber a41 = null; isPotentialEmergencyNumber a42 = null; isLocalEmergencyNumber a43 = null; convertToEmergencyNumber a44 = null; getEmergencyCallRouting a45 = null; getEmergencyNumberSources a46 = null; getEmergencyServiceCategories a47 = null; getEmergencyUrns a48 = null; isInEmergencyServiceCategories a49 = null; notifyOtaEmergencyNumberDbInstalled a50 = null; ACTION_EMERGENCY_ASSISTANCE a51 = null; ACTION_CALL_EMERGENCY a52 = null; ACTION_EMERGENCY_CALLBACK_MODE_CHANGED a53 = null; ACTION_EMERGENCY_CALL_STATE_CHANGED a54 = null; ACTION_UPDATE_EMERGENCY_NUMBER_DB a55 = null; EXTRA_PHONE_IN_ECM_STATE a56 = null; EMERGENCY_CALL_ROUTING_EMERGENCY a57 = null; EMERGENCY_CALL_ROUTING_NORMAL a58 = null; EMERGENCY_CALL_ROUTING_UNKNOWN a59 = null; EMERGENCY_NUMBER_SOURCE_DATABASE a60 = null; EMERGENCY_NUMBER_SOURCE_DEFAULT a61 = null; EMERGENCY_NUMBER_SOURCE_MODEM_CONFIG a62 = null; EMERGENCY_NUMBER_SOURCE_NETWORK_SIGNALING a63 = null; EMERGENCY_NUMBER_SOURCE_SIM a64 = null; EMERGENCY_SERVICE_CATEGORY_AIEC a65 = null; EMERGENCY_SERVICE_CATEGORY_AMBULANCE a66 = null; EMERGENCY_SERVICE_CATEGORY_FIRE_BRIGADE a67 = null; EMERGENCY_SERVICE_CATEGORY_MARINE_GUARD a68 = null; EMERGENCY_SERVICE_CATEGORY_MIEC a69 = null; EMERGENCY_SERVICE_CATEGORY_MOUNTAIN_RESCUE a70 = null; EMERGENCY_SERVICE_CATEGORY_POLICE a71 = null; EMERGENCY_SERVICE_CATEGORY_UNSPECIFIED a72 = null; STATE_EMERGENCY_ONLY a73 = null; satellite a74 = null; emergency a75 = null; sos a76 = null; ntn a77 = null; modem a78 = null; android a79 = null; androidx a80 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("EmergencyNumber a0 = null; TelephonyManager a1 = null; ROLE_EMERGENCY a2 = null; SatelliteManager a3 = null; SatelliteModemStateCallback a4 = null; SatelliteProvisionStateCallback a5 = null; SatelliteSupportedStateCallback a6 = null; SatelliteStateChangeListener a7 = null; NtnSignalStrength a8 = null; NtnSignalStrengthCallback a9 = null; SatelliteException a10 = null; registerForModemStateChanged a11 = null; unregisterForModemStateChanged a12 = null; registerForNtnSignalStrengthChanged a13 = null; unregisterForNtnSignalStrengthChanged a14 = null; registerForSupportedStateChanged a15 = null; unregisterForSupportedStateChanged a16 = null; registerForProvisionStateChanged a17 = null; unregisterForProvisionStateChanged a18 = null; requestIsProvisioned a19 = null; isSatelliteAllowedForCurrentLocation a20 = null; onSatelliteModemStateChanged a21 = null; onNtnSignalStrengthChanged a22 = null; registerStateChangeListener a23 = null; unregisterStateChangeListener a24 = null; onEnabledStateChanged a25 = null; SATELLITE_SERVICE a26 = null; FEATURE_TELEPHONY_SATELLITE a27 = null; PROPERTY_SATELLITE_DATA_OPTIMIZED a28 = null; SATELLITE_RESULT_SUCCESS a29 = null; SATELLITE_RESULT_ERROR a30 = null; SATELLITE_MODEM_STATE_CONNECTED a31 = null; SATELLITE_MODEM_STATE_DATAGRAM_RETRYING a32 = null; SATELLITE_MODEM_STATE_DATAGRAM_TRANSFERRING a33 = null; SATELLITE_MODEM_STATE_IDLE a34 = null; SATELLITE_MODEM_STATE_LISTENING a35 = null; SATELLITE_MODEM_STATE_NOT_CONNECTED a36 = null; SATELLITE_MODEM_STATE_OFF a37 = null; SATELLITE_MODEM_STATE_UNAVAILABLE a38 = null; SATELLITE_MODEM_STATE_UNKNOWN a39 = null; getEmergencyNumberList a40 = null; isEmergencyNumber a41 = null; isPotentialEmergencyNumber a42 = null; isLocalEmergencyNumber a43 = null; convertToEmergencyNumber a44 = null; getEmergencyCallRouting a45 = null; getEmergencyNumberSources a46 = null; getEmergencyServiceCategories a47 = null; getEmergencyUrns a48 = null; isInEmergencyServiceCategories a49 = null; notifyOtaEmergencyNumberDbInstalled a50 = null; ACTION_EMERGENCY_ASSISTANCE a51 = null; ACTION_CALL_EMERGENCY a52 = null; ACTION_EMERGENCY_CALLBACK_MODE_CHANGED a53 = null; ACTION_EMERGENCY_CALL_STATE_CHANGED a54 = null; ACTION_UPDATE_EMERGENCY_NUMBER_DB a55 = null; EXTRA_PHONE_IN_ECM_STATE a56 = null; EMERGENCY_CALL_ROUTING_EMERGENCY a57 = null; EMERGENCY_CALL_ROUTING_NORMAL a58 = null; EMERGENCY_CALL_ROUTING_UNKNOWN a59 = null; EMERGENCY_NUMBER_SOURCE_DATABASE a60 = null; EMERGENCY_NUMBER_SOURCE_DEFAULT a61 = null; EMERGENCY_NUMBER_SOURCE_MODEM_CONFIG a62 = null; EMERGENCY_NUMBER_SOURCE_NETWORK_SIGNALING a63 = null; EMERGENCY_NUMBER_SOURCE_SIM a64 = null; EMERGENCY_SERVICE_CATEGORY_AIEC a65 = null; EMERGENCY_SERVICE_CATEGORY_AMBULANCE a66 = null; EMERGENCY_SERVICE_CATEGORY_FIRE_BRIGADE a67 = null; EMERGENCY_SERVICE_CATEGORY_MARINE_GUARD a68 = null; EMERGENCY_SERVICE_CATEGORY_MIEC a69 = null; EMERGENCY_SERVICE_CATEGORY_MOUNTAIN_RESCUE a70 = null; EMERGENCY_SERVICE_CATEGORY_POLICE a71 = null; EMERGENCY_SERVICE_CATEGORY_UNSPECIFIED a72 = null; STATE_EMERGENCY_ONLY a73 = null; satellite a74 = null; emergency a75 = null; sos a76 = null; ntn a77 = null; modem a78 = null; android a79 = null; androidx a80 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("SatelliteDatagramCallback a0 = null; SatellitePointingInfo a1 = null; SatelliteSubscriberInfo a2 = null; requestIsSupported a3 = null; isSatelliteSupported a4 = null; getSatelliteModemState a5 = null; sendDatagram a6 = null; startSatelliteProvisioning a7 = null; ACTION_SATELLITE_STATE_CHANGED a8 = null; isInEmergencyCallbackMode a9 = null; getEmergencyCallbackModeTimeout a10 = null; KEY_EMERGENCY_CALLBACK_MODE_SUPPORTED_BOOL a11 = null; ImsEmergency a12 = null; satellite a13 = null; emergency a14 = null; sos a15 = null; ntn a16 = null; modem a17 = null; android a18 = null; androidx a19 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("SatelliteDatagramCallback a0 = null; SatellitePointingInfo a1 = null; SatelliteSubscriberInfo a2 = null; requestIsSupported a3 = null; isSatelliteSupported a4 = null; getSatelliteModemState a5 = null; sendDatagram a6 = null; startSatelliteProvisioning a7 = null; ACTION_SATELLITE_STATE_CHANGED a8 = null; isInEmergencyCallbackMode a9 = null; getEmergencyCallbackModeTimeout a10 = null; KEY_EMERGENCY_CALLBACK_MODE_SUPPORTED_BOOL a11 = null; ImsEmergency a12 = null; satellite a13 = null; emergency a14 = null; sos a15 = null; ntn a16 = null; modem a17 = null; android a18 = null; androidx a19 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "EmergencyNumber", "null", "val", "TelephonyManager", "null", "val", "ROLE_EMERGENCY", "null", "val", "SatelliteManager", "null", "val", "SatelliteModemStateCallback", "null", "val", "SatelliteProvisionStateCallback", "null", "val", "SatelliteSupportedStateCallback", "null", "val", "SatelliteStateChangeListener", "null", "val", "NtnSignalStrength", "null", "val", "NtnSignalStrengthCallback", "null", "val", "SatelliteException", "null", "val", "registerForModemStateChanged", "null", "val", "unregisterForModemStateChanged", "null", "val", "registerForNtnSignalStrengthChanged", "null", "val", "unregisterForNtnSignalStrengthChanged", "null", "val", "registerForSupportedStateChanged", "null", "val", "unregisterForSupportedStateChanged", "null", "val", "registerForProvisionStateChanged", "null", "val", "unregisterForProvisionStateChanged", "null", "val", "requestIsProvisioned", "null", "val", "isSatelliteAllowedForCurrentLocation", "null", "val", "onSatelliteModemStateChanged", "null", "val", "onNtnSignalStrengthChanged", "null", "val", "registerStateChangeListener", "null", "val", "unregisterStateChangeListener", "null", "val", "onEnabledStateChanged", "null", "val", "SATELLITE_SERVICE", "null", "val", "FEATURE_TELEPHONY_SATELLITE", "null", "val", "PROPERTY_SATELLITE_DATA_OPTIMIZED", "null", "val", "SATELLITE_RESULT_SUCCESS", "null", "val", "SATELLITE_RESULT_ERROR", "null", "val", "SATELLITE_MODEM_STATE_CONNECTED", "null", "val", "SATELLITE_MODEM_STATE_DATAGRAM_RETRYING", "null", "val", "SATELLITE_MODEM_STATE_DATAGRAM_TRANSFERRING", "null", "val", "SATELLITE_MODEM_STATE_IDLE", "null", "val", "SATELLITE_MODEM_STATE_LISTENING", "null", "val", "SATELLITE_MODEM_STATE_NOT_CONNECTED", "null", "val", "SATELLITE_MODEM_STATE_OFF", "null", "val", "SATELLITE_MODEM_STATE_UNAVAILABLE", "null", "val", "SATELLITE_MODEM_STATE_UNKNOWN", "null", "val", "getEmergencyNumberList", "null", "val", "isEmergencyNumber", "null", "val", "isPotentialEmergencyNumber", "null", "val", "isLocalEmergencyNumber", "null", "val", "convertToEmergencyNumber", "null", "val", "getEmergencyCallRouting", "null", "val", "getEmergencyNumberSources", "null", "val", "getEmergencyServiceCategories", "null", "val", "getEmergencyUrns", "null", "val", "isInEmergencyServiceCategories", "null", "val", "notifyOtaEmergencyNumberDbInstalled", "null", "val", "ACTION_EMERGENCY_ASSISTANCE", "null", "val", "ACTION_CALL_EMERGENCY", "null", "val", "ACTION_EMERGENCY_CALLBACK_MODE_CHANGED", "null", "val", "ACTION_EMERGENCY_CALL_STATE_CHANGED", "null", "val", "ACTION_UPDATE_EMERGENCY_NUMBER_DB", "null", "val", "EXTRA_PHONE_IN_ECM_STATE", "null", "val", "EMERGENCY_CALL_ROUTING_EMERGENCY", "null", "val", "EMERGENCY_CALL_ROUTING_NORMAL", "null", "val", "EMERGENCY_CALL_ROUTING_UNKNOWN", "null", "val", "EMERGENCY_NUMBER_SOURCE_DATABASE", "null", "val", "EMERGENCY_NUMBER_SOURCE_DEFAULT", "null", "val", "EMERGENCY_NUMBER_SOURCE_MODEM_CONFIG", "null", "val", "EMERGENCY_NUMBER_SOURCE_NETWORK_SIGNALING", "null", "val", "EMERGENCY_NUMBER_SOURCE_SIM", "null", "val", "EMERGENCY_SERVICE_CATEGORY_AIEC", "null", "val", "EMERGENCY_SERVICE_CATEGORY_AMBULANCE", "null", "val", "EMERGENCY_SERVICE_CATEGORY_FIRE_BRIGADE", "null", "val", "EMERGENCY_SERVICE_CATEGORY_MARINE_GUARD", "null", "val", "EMERGENCY_SERVICE_CATEGORY_MIEC", "null", "val", "EMERGENCY_SERVICE_CATEGORY_MOUNTAIN_RESCUE", "null", "val", "EMERGENCY_SERVICE_CATEGORY_POLICE", "null", "val", "EMERGENCY_SERVICE_CATEGORY_UNSPECIFIED", "null", "val", "STATE_EMERGENCY_ONLY", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: EmergencyNumber = null; val a1: TelephonyManager = null; val a2: ROLE_EMERGENCY = null; val a3: SatelliteManager = null; val a4: SatelliteModemStateCallback = null; val a5: SatelliteProvisionStateCallback = null; val a6: SatelliteSupportedStateCallback = null; val a7: SatelliteStateChangeListener = null; val a8: NtnSignalStrength = null; val a9: NtnSignalStrengthCallback = null; val a10: SatelliteException = null; val a11: registerForModemStateChanged = null; val a12: unregisterForModemStateChanged = null; val a13: registerForNtnSignalStrengthChanged = null; val a14: unregisterForNtnSignalStrengthChanged = null; val a15: registerForSupportedStateChanged = null; val a16: unregisterForSupportedStateChanged = null; val a17: registerForProvisionStateChanged = null; val a18: unregisterForProvisionStateChanged = null; val a19: requestIsProvisioned = null; val a20: isSatelliteAllowedForCurrentLocation = null; val a21: onSatelliteModemStateChanged = null; val a22: onNtnSignalStrengthChanged = null; val a23: registerStateChangeListener = null; val a24: unregisterStateChangeListener = null; val a25: onEnabledStateChanged = null; val a26: SATELLITE_SERVICE = null; val a27: FEATURE_TELEPHONY_SATELLITE = null; val a28: PROPERTY_SATELLITE_DATA_OPTIMIZED = null; val a29: SATELLITE_RESULT_SUCCESS = null; val a30: SATELLITE_RESULT_ERROR = null; val a31: SATELLITE_MODEM_STATE_CONNECTED = null; val a32: SATELLITE_MODEM_STATE_DATAGRAM_RETRYING = null; val a33: SATELLITE_MODEM_STATE_DATAGRAM_TRANSFERRING = null; val a34: SATELLITE_MODEM_STATE_IDLE = null; val a35: SATELLITE_MODEM_STATE_LISTENING = null; val a36: SATELLITE_MODEM_STATE_NOT_CONNECTED = null; val a37: SATELLITE_MODEM_STATE_OFF = null; val a38: SATELLITE_MODEM_STATE_UNAVAILABLE = null; val a39: SATELLITE_MODEM_STATE_UNKNOWN = null; val a40: getEmergencyNumberList = null; val a41: isEmergencyNumber = null; val a42: isPotentialEmergencyNumber = null; val a43: isLocalEmergencyNumber = null; val a44: convertToEmergencyNumber = null; val a45: getEmergencyCallRouting = null; val a46: getEmergencyNumberSources = null; val a47: getEmergencyServiceCategories = null; val a48: getEmergencyUrns = null; val a49: isInEmergencyServiceCategories = null; val a50: notifyOtaEmergencyNumberDbInstalled = null; val a51: ACTION_EMERGENCY_ASSISTANCE = null; val a52: ACTION_CALL_EMERGENCY = null; val a53: ACTION_EMERGENCY_CALLBACK_MODE_CHANGED = null; val a54: ACTION_EMERGENCY_CALL_STATE_CHANGED = null; val a55: ACTION_UPDATE_EMERGENCY_NUMBER_DB = null; val a56: EXTRA_PHONE_IN_ECM_STATE = null; val a57: EMERGENCY_CALL_ROUTING_EMERGENCY = null; val a58: EMERGENCY_CALL_ROUTING_NORMAL = null; val a59: EMERGENCY_CALL_ROUTING_UNKNOWN = null; val a60: EMERGENCY_NUMBER_SOURCE_DATABASE = null; val a61: EMERGENCY_NUMBER_SOURCE_DEFAULT = null; val a62: EMERGENCY_NUMBER_SOURCE_MODEM_CONFIG = null; val a63: EMERGENCY_NUMBER_SOURCE_NETWORK_SIGNALING = null; val a64: EMERGENCY_NUMBER_SOURCE_SIM = null; val a65: EMERGENCY_SERVICE_CATEGORY_AIEC = null; val a66: EMERGENCY_SERVICE_CATEGORY_AMBULANCE = null; val a67: EMERGENCY_SERVICE_CATEGORY_FIRE_BRIGADE = null; val a68: EMERGENCY_SERVICE_CATEGORY_MARINE_GUARD = null; val a69: EMERGENCY_SERVICE_CATEGORY_MIEC = null; val a70: EMERGENCY_SERVICE_CATEGORY_MOUNTAIN_RESCUE = null; val a71: EMERGENCY_SERVICE_CATEGORY_POLICE = null; val a72: EMERGENCY_SERVICE_CATEGORY_UNSPECIFIED = null; val a73: STATE_EMERGENCY_ONLY = null; val a74: satellite = null; val a75: emergency = null; val a76: sos = null; val a77: ntn = null; val a78: modem = null; val a79: android = null; val a80: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: EmergencyNumber = null; val a1: TelephonyManager = null; val a2: ROLE_EMERGENCY = null; val a3: SatelliteManager = null; val a4: SatelliteModemStateCallback = null; val a5: SatelliteProvisionStateCallback = null; val a6: SatelliteSupportedStateCallback = null; val a7: SatelliteStateChangeListener = null; val a8: NtnSignalStrength = null; val a9: NtnSignalStrengthCallback = null; val a10: SatelliteException = null; val a11: registerForModemStateChanged = null; val a12: unregisterForModemStateChanged = null; val a13: registerForNtnSignalStrengthChanged = null; val a14: unregisterForNtnSignalStrengthChanged = null; val a15: registerForSupportedStateChanged = null; val a16: unregisterForSupportedStateChanged = null; val a17: registerForProvisionStateChanged = null; val a18: unregisterForProvisionStateChanged = null; val a19: requestIsProvisioned = null; val a20: isSatelliteAllowedForCurrentLocation = null; val a21: onSatelliteModemStateChanged = null; val a22: onNtnSignalStrengthChanged = null; val a23: registerStateChangeListener = null; val a24: unregisterStateChangeListener = null; val a25: onEnabledStateChanged = null; val a26: SATELLITE_SERVICE = null; val a27: FEATURE_TELEPHONY_SATELLITE = null; val a28: PROPERTY_SATELLITE_DATA_OPTIMIZED = null; val a29: SATELLITE_RESULT_SUCCESS = null; val a30: SATELLITE_RESULT_ERROR = null; val a31: SATELLITE_MODEM_STATE_CONNECTED = null; val a32: SATELLITE_MODEM_STATE_DATAGRAM_RETRYING = null; val a33: SATELLITE_MODEM_STATE_DATAGRAM_TRANSFERRING = null; val a34: SATELLITE_MODEM_STATE_IDLE = null; val a35: SATELLITE_MODEM_STATE_LISTENING = null; val a36: SATELLITE_MODEM_STATE_NOT_CONNECTED = null; val a37: SATELLITE_MODEM_STATE_OFF = null; val a38: SATELLITE_MODEM_STATE_UNAVAILABLE = null; val a39: SATELLITE_MODEM_STATE_UNKNOWN = null; val a40: getEmergencyNumberList = null; val a41: isEmergencyNumber = null; val a42: isPotentialEmergencyNumber = null; val a43: isLocalEmergencyNumber = null; val a44: convertToEmergencyNumber = null; val a45: getEmergencyCallRouting = null; val a46: getEmergencyNumberSources = null; val a47: getEmergencyServiceCategories = null; val a48: getEmergencyUrns = null; val a49: isInEmergencyServiceCategories = null; val a50: notifyOtaEmergencyNumberDbInstalled = null; val a51: ACTION_EMERGENCY_ASSISTANCE = null; val a52: ACTION_CALL_EMERGENCY = null; val a53: ACTION_EMERGENCY_CALLBACK_MODE_CHANGED = null; val a54: ACTION_EMERGENCY_CALL_STATE_CHANGED = null; val a55: ACTION_UPDATE_EMERGENCY_NUMBER_DB = null; val a56: EXTRA_PHONE_IN_ECM_STATE = null; val a57: EMERGENCY_CALL_ROUTING_EMERGENCY = null; val a58: EMERGENCY_CALL_ROUTING_NORMAL = null; val a59: EMERGENCY_CALL_ROUTING_UNKNOWN = null; val a60: EMERGENCY_NUMBER_SOURCE_DATABASE = null; val a61: EMERGENCY_NUMBER_SOURCE_DEFAULT = null; val a62: EMERGENCY_NUMBER_SOURCE_MODEM_CONFIG = null; val a63: EMERGENCY_NUMBER_SOURCE_NETWORK_SIGNALING = null; val a64: EMERGENCY_NUMBER_SOURCE_SIM = null; val a65: EMERGENCY_SERVICE_CATEGORY_AIEC = null; val a66: EMERGENCY_SERVICE_CATEGORY_AMBULANCE = null; val a67: EMERGENCY_SERVICE_CATEGORY_FIRE_BRIGADE = null; val a68: EMERGENCY_SERVICE_CATEGORY_MARINE_GUARD = null; val a69: EMERGENCY_SERVICE_CATEGORY_MIEC = null; val a70: EMERGENCY_SERVICE_CATEGORY_MOUNTAIN_RESCUE = null; val a71: EMERGENCY_SERVICE_CATEGORY_POLICE = null; val a72: EMERGENCY_SERVICE_CATEGORY_UNSPECIFIED = null; val a73: STATE_EMERGENCY_ONLY = null; val a74: satellite = null; val a75: emergency = null; val a76: sos = null; val a77: ntn = null; val a78: modem = null; val a79: android = null; val a80: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: SatelliteDatagramCallback = null; val a1: SatellitePointingInfo = null; val a2: SatelliteSubscriberInfo = null; val a3: requestIsSupported = null; val a4: isSatelliteSupported = null; val a5: getSatelliteModemState = null; val a6: sendDatagram = null; val a7: startSatelliteProvisioning = null; val a8: ACTION_SATELLITE_STATE_CHANGED = null; val a9: isInEmergencyCallbackMode = null; val a10: getEmergencyCallbackModeTimeout = null; val a11: KEY_EMERGENCY_CALLBACK_MODE_SUPPORTED_BOOL = null; val a12: ImsEmergency = null; val a13: satellite = null; val a14: emergency = null; val a15: sos = null; val a16: ntn = null; val a17: modem = null; val a18: android = null; val a19: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: SatelliteDatagramCallback = null; val a1: SatellitePointingInfo = null; val a2: SatelliteSubscriberInfo = null; val a3: requestIsSupported = null; val a4: isSatelliteSupported = null; val a5: getSatelliteModemState = null; val a6: sendDatagram = null; val a7: startSatelliteProvisioning = null; val a8: ACTION_SATELLITE_STATE_CHANGED = null; val a9: isInEmergencyCallbackMode = null; val a10: getEmergencyCallbackModeTimeout = null; val a11: KEY_EMERGENCY_CALLBACK_MODE_SUPPORTED_BOOL = null; val a12: ImsEmergency = null; val a13: satellite = null; val a14: emergency = null; val a15: sos = null; val a16: ntn = null; val a17: modem = null; val a18: android = null; val a19: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun satellite405JsSwiftGroovyObjc() {
        // v0.1.405 satellite audit: JS window dyes as before and SatelliteManager stays plain, Swift SatelliteManager stays plain, Groovy SatelliteModemStateCallback dyes, ObjC SatelliteManager stays plain.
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
            keywords("const a0 = SatelliteManager; const a1 = ACTION_EMERGENCY_ASSISTANCE; const a2 = satellite; const a3 = emergency; const a4 = sos; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = SatelliteManager; const a1 = ACTION_EMERGENCY_ASSISTANCE; const a2 = satellite; const a3 = emergency; const a4 = sos; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = SatelliteManager; const a1 = ACTION_EMERGENCY_ASSISTANCE; const a2 = satellite; const a3 = emergency; const a4 = sos; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = SatelliteManager; const a1 = ACTION_EMERGENCY_ASSISTANCE; const a2 = satellite; const a3 = emergency; const a4 = sos; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: SatelliteManager = x; let a1: ACTION_EMERGENCY_ASSISTANCE = x; let a2: satellite = x; let a3: emergency = x; let a4: sos = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: SatelliteManager = x; let a1: ACTION_EMERGENCY_ASSISTANCE = x; let a2: satellite = x; let a3: emergency = x; let a4: sos = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: SatelliteManager = x; let a1: ACTION_EMERGENCY_ASSISTANCE = x; let a2: satellite = x; let a3: emergency = x; let a4: sos = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: SatelliteManager = x; let a1: ACTION_EMERGENCY_ASSISTANCE = x; let a2: satellite = x; let a3: emergency = x; let a4: sos = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: SatelliteManager = x; var a1: ACTION_EMERGENCY_ASSISTANCE = x; var a2: PHPickerViewController = x; var a3: satellite = x; var a4: emergency = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SatelliteManager = x; var a1: ACTION_EMERGENCY_ASSISTANCE = x; var a2: PHPickerViewController = x; var a3: satellite = x; var a4: emergency = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: SatelliteManager = x; var a1: ACTION_EMERGENCY_ASSISTANCE = x; var a2: PHPickerViewController = x; var a3: satellite = x; var a4: emergency = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SatelliteManager = x; var a1: ACTION_EMERGENCY_ASSISTANCE = x; var a2: PHPickerViewController = x; var a3: satellite = x; var a4: emergency = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("EmergencyNumber", "null", "TelephonyManager", "null", "ROLE_EMERGENCY", "null", "SatelliteManager", "null", "SatelliteModemStateCallback", "null", "SatelliteProvisionStateCallback", "null", "SatelliteSupportedStateCallback", "null", "SatelliteStateChangeListener", "null", "NtnSignalStrength", "null", "NtnSignalStrengthCallback", "null", "SatelliteException", "null", "registerForModemStateChanged", "null", "unregisterForModemStateChanged", "null", "registerForNtnSignalStrengthChanged", "null", "unregisterForNtnSignalStrengthChanged", "null", "registerForSupportedStateChanged", "null", "unregisterForSupportedStateChanged", "null", "registerForProvisionStateChanged", "null", "unregisterForProvisionStateChanged", "null", "requestIsProvisioned", "null", "isSatelliteAllowedForCurrentLocation", "null", "onSatelliteModemStateChanged", "null", "onNtnSignalStrengthChanged", "null", "registerStateChangeListener", "null", "unregisterStateChangeListener", "null", "onEnabledStateChanged", "null", "SATELLITE_SERVICE", "null", "FEATURE_TELEPHONY_SATELLITE", "null", "PROPERTY_SATELLITE_DATA_OPTIMIZED", "null", "SATELLITE_RESULT_SUCCESS", "null", "SATELLITE_RESULT_ERROR", "null", "SATELLITE_MODEM_STATE_CONNECTED", "null", "SATELLITE_MODEM_STATE_DATAGRAM_RETRYING", "null", "SATELLITE_MODEM_STATE_DATAGRAM_TRANSFERRING", "null", "SATELLITE_MODEM_STATE_IDLE", "null", "SATELLITE_MODEM_STATE_LISTENING", "null", "SATELLITE_MODEM_STATE_NOT_CONNECTED", "null", "SATELLITE_MODEM_STATE_OFF", "null", "SATELLITE_MODEM_STATE_UNAVAILABLE", "null", "SATELLITE_MODEM_STATE_UNKNOWN", "null", "getEmergencyNumberList", "null", "isEmergencyNumber", "null", "isPotentialEmergencyNumber", "null", "isLocalEmergencyNumber", "null", "convertToEmergencyNumber", "null", "getEmergencyCallRouting", "null", "getEmergencyNumberSources", "null", "getEmergencyServiceCategories", "null", "getEmergencyUrns", "null", "isInEmergencyServiceCategories", "null", "notifyOtaEmergencyNumberDbInstalled", "null", "ACTION_EMERGENCY_ASSISTANCE", "null", "ACTION_CALL_EMERGENCY", "null", "ACTION_EMERGENCY_CALLBACK_MODE_CHANGED", "null", "ACTION_EMERGENCY_CALL_STATE_CHANGED", "null", "ACTION_UPDATE_EMERGENCY_NUMBER_DB", "null", "EXTRA_PHONE_IN_ECM_STATE", "null", "EMERGENCY_CALL_ROUTING_EMERGENCY", "null", "EMERGENCY_CALL_ROUTING_NORMAL", "null", "EMERGENCY_CALL_ROUTING_UNKNOWN", "null", "EMERGENCY_NUMBER_SOURCE_DATABASE", "null", "EMERGENCY_NUMBER_SOURCE_DEFAULT", "null", "EMERGENCY_NUMBER_SOURCE_MODEM_CONFIG", "null", "EMERGENCY_NUMBER_SOURCE_NETWORK_SIGNALING", "null", "EMERGENCY_NUMBER_SOURCE_SIM", "null", "EMERGENCY_SERVICE_CATEGORY_AIEC", "null", "EMERGENCY_SERVICE_CATEGORY_AMBULANCE", "null", "EMERGENCY_SERVICE_CATEGORY_FIRE_BRIGADE", "null", "EMERGENCY_SERVICE_CATEGORY_MARINE_GUARD", "null", "EMERGENCY_SERVICE_CATEGORY_MIEC", "null", "EMERGENCY_SERVICE_CATEGORY_MOUNTAIN_RESCUE", "null", "EMERGENCY_SERVICE_CATEGORY_POLICE", "null", "EMERGENCY_SERVICE_CATEGORY_UNSPECIFIED", "null", "STATE_EMERGENCY_ONLY", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("EmergencyNumber a0 = null; TelephonyManager a1 = null; ROLE_EMERGENCY a2 = null; SatelliteManager a3 = null; SatelliteModemStateCallback a4 = null; SatelliteProvisionStateCallback a5 = null; SatelliteSupportedStateCallback a6 = null; SatelliteStateChangeListener a7 = null; NtnSignalStrength a8 = null; NtnSignalStrengthCallback a9 = null; SatelliteException a10 = null; registerForModemStateChanged a11 = null; unregisterForModemStateChanged a12 = null; registerForNtnSignalStrengthChanged a13 = null; unregisterForNtnSignalStrengthChanged a14 = null; registerForSupportedStateChanged a15 = null; unregisterForSupportedStateChanged a16 = null; registerForProvisionStateChanged a17 = null; unregisterForProvisionStateChanged a18 = null; requestIsProvisioned a19 = null; isSatelliteAllowedForCurrentLocation a20 = null; onSatelliteModemStateChanged a21 = null; onNtnSignalStrengthChanged a22 = null; registerStateChangeListener a23 = null; unregisterStateChangeListener a24 = null; onEnabledStateChanged a25 = null; SATELLITE_SERVICE a26 = null; FEATURE_TELEPHONY_SATELLITE a27 = null; PROPERTY_SATELLITE_DATA_OPTIMIZED a28 = null; SATELLITE_RESULT_SUCCESS a29 = null; SATELLITE_RESULT_ERROR a30 = null; SATELLITE_MODEM_STATE_CONNECTED a31 = null; SATELLITE_MODEM_STATE_DATAGRAM_RETRYING a32 = null; SATELLITE_MODEM_STATE_DATAGRAM_TRANSFERRING a33 = null; SATELLITE_MODEM_STATE_IDLE a34 = null; SATELLITE_MODEM_STATE_LISTENING a35 = null; SATELLITE_MODEM_STATE_NOT_CONNECTED a36 = null; SATELLITE_MODEM_STATE_OFF a37 = null; SATELLITE_MODEM_STATE_UNAVAILABLE a38 = null; SATELLITE_MODEM_STATE_UNKNOWN a39 = null; getEmergencyNumberList a40 = null; isEmergencyNumber a41 = null; isPotentialEmergencyNumber a42 = null; isLocalEmergencyNumber a43 = null; convertToEmergencyNumber a44 = null; getEmergencyCallRouting a45 = null; getEmergencyNumberSources a46 = null; getEmergencyServiceCategories a47 = null; getEmergencyUrns a48 = null; isInEmergencyServiceCategories a49 = null; notifyOtaEmergencyNumberDbInstalled a50 = null; ACTION_EMERGENCY_ASSISTANCE a51 = null; ACTION_CALL_EMERGENCY a52 = null; ACTION_EMERGENCY_CALLBACK_MODE_CHANGED a53 = null; ACTION_EMERGENCY_CALL_STATE_CHANGED a54 = null; ACTION_UPDATE_EMERGENCY_NUMBER_DB a55 = null; EXTRA_PHONE_IN_ECM_STATE a56 = null; EMERGENCY_CALL_ROUTING_EMERGENCY a57 = null; EMERGENCY_CALL_ROUTING_NORMAL a58 = null; EMERGENCY_CALL_ROUTING_UNKNOWN a59 = null; EMERGENCY_NUMBER_SOURCE_DATABASE a60 = null; EMERGENCY_NUMBER_SOURCE_DEFAULT a61 = null; EMERGENCY_NUMBER_SOURCE_MODEM_CONFIG a62 = null; EMERGENCY_NUMBER_SOURCE_NETWORK_SIGNALING a63 = null; EMERGENCY_NUMBER_SOURCE_SIM a64 = null; EMERGENCY_SERVICE_CATEGORY_AIEC a65 = null; EMERGENCY_SERVICE_CATEGORY_AMBULANCE a66 = null; EMERGENCY_SERVICE_CATEGORY_FIRE_BRIGADE a67 = null; EMERGENCY_SERVICE_CATEGORY_MARINE_GUARD a68 = null; EMERGENCY_SERVICE_CATEGORY_MIEC a69 = null; EMERGENCY_SERVICE_CATEGORY_MOUNTAIN_RESCUE a70 = null; EMERGENCY_SERVICE_CATEGORY_POLICE a71 = null; EMERGENCY_SERVICE_CATEGORY_UNSPECIFIED a72 = null; STATE_EMERGENCY_ONLY a73 = null; satellite a74 = null; emergency a75 = null; sos a76 = null; ntn a77 = null; modem a78 = null; android a79 = null; androidx a80 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("EmergencyNumber a0 = null; TelephonyManager a1 = null; ROLE_EMERGENCY a2 = null; SatelliteManager a3 = null; SatelliteModemStateCallback a4 = null; SatelliteProvisionStateCallback a5 = null; SatelliteSupportedStateCallback a6 = null; SatelliteStateChangeListener a7 = null; NtnSignalStrength a8 = null; NtnSignalStrengthCallback a9 = null; SatelliteException a10 = null; registerForModemStateChanged a11 = null; unregisterForModemStateChanged a12 = null; registerForNtnSignalStrengthChanged a13 = null; unregisterForNtnSignalStrengthChanged a14 = null; registerForSupportedStateChanged a15 = null; unregisterForSupportedStateChanged a16 = null; registerForProvisionStateChanged a17 = null; unregisterForProvisionStateChanged a18 = null; requestIsProvisioned a19 = null; isSatelliteAllowedForCurrentLocation a20 = null; onSatelliteModemStateChanged a21 = null; onNtnSignalStrengthChanged a22 = null; registerStateChangeListener a23 = null; unregisterStateChangeListener a24 = null; onEnabledStateChanged a25 = null; SATELLITE_SERVICE a26 = null; FEATURE_TELEPHONY_SATELLITE a27 = null; PROPERTY_SATELLITE_DATA_OPTIMIZED a28 = null; SATELLITE_RESULT_SUCCESS a29 = null; SATELLITE_RESULT_ERROR a30 = null; SATELLITE_MODEM_STATE_CONNECTED a31 = null; SATELLITE_MODEM_STATE_DATAGRAM_RETRYING a32 = null; SATELLITE_MODEM_STATE_DATAGRAM_TRANSFERRING a33 = null; SATELLITE_MODEM_STATE_IDLE a34 = null; SATELLITE_MODEM_STATE_LISTENING a35 = null; SATELLITE_MODEM_STATE_NOT_CONNECTED a36 = null; SATELLITE_MODEM_STATE_OFF a37 = null; SATELLITE_MODEM_STATE_UNAVAILABLE a38 = null; SATELLITE_MODEM_STATE_UNKNOWN a39 = null; getEmergencyNumberList a40 = null; isEmergencyNumber a41 = null; isPotentialEmergencyNumber a42 = null; isLocalEmergencyNumber a43 = null; convertToEmergencyNumber a44 = null; getEmergencyCallRouting a45 = null; getEmergencyNumberSources a46 = null; getEmergencyServiceCategories a47 = null; getEmergencyUrns a48 = null; isInEmergencyServiceCategories a49 = null; notifyOtaEmergencyNumberDbInstalled a50 = null; ACTION_EMERGENCY_ASSISTANCE a51 = null; ACTION_CALL_EMERGENCY a52 = null; ACTION_EMERGENCY_CALLBACK_MODE_CHANGED a53 = null; ACTION_EMERGENCY_CALL_STATE_CHANGED a54 = null; ACTION_UPDATE_EMERGENCY_NUMBER_DB a55 = null; EXTRA_PHONE_IN_ECM_STATE a56 = null; EMERGENCY_CALL_ROUTING_EMERGENCY a57 = null; EMERGENCY_CALL_ROUTING_NORMAL a58 = null; EMERGENCY_CALL_ROUTING_UNKNOWN a59 = null; EMERGENCY_NUMBER_SOURCE_DATABASE a60 = null; EMERGENCY_NUMBER_SOURCE_DEFAULT a61 = null; EMERGENCY_NUMBER_SOURCE_MODEM_CONFIG a62 = null; EMERGENCY_NUMBER_SOURCE_NETWORK_SIGNALING a63 = null; EMERGENCY_NUMBER_SOURCE_SIM a64 = null; EMERGENCY_SERVICE_CATEGORY_AIEC a65 = null; EMERGENCY_SERVICE_CATEGORY_AMBULANCE a66 = null; EMERGENCY_SERVICE_CATEGORY_FIRE_BRIGADE a67 = null; EMERGENCY_SERVICE_CATEGORY_MARINE_GUARD a68 = null; EMERGENCY_SERVICE_CATEGORY_MIEC a69 = null; EMERGENCY_SERVICE_CATEGORY_MOUNTAIN_RESCUE a70 = null; EMERGENCY_SERVICE_CATEGORY_POLICE a71 = null; EMERGENCY_SERVICE_CATEGORY_UNSPECIFIED a72 = null; STATE_EMERGENCY_ONLY a73 = null; satellite a74 = null; emergency a75 = null; sos a76 = null; ntn a77 = null; modem a78 = null; android a79 = null; androidx a80 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("SatelliteDatagramCallback a0 = null; SatellitePointingInfo a1 = null; SatelliteSubscriberInfo a2 = null; requestIsSupported a3 = null; isSatelliteSupported a4 = null; getSatelliteModemState a5 = null; sendDatagram a6 = null; startSatelliteProvisioning a7 = null; ACTION_SATELLITE_STATE_CHANGED a8 = null; isInEmergencyCallbackMode a9 = null; getEmergencyCallbackModeTimeout a10 = null; KEY_EMERGENCY_CALLBACK_MODE_SUPPORTED_BOOL a11 = null; ImsEmergency a12 = null; satellite a13 = null; emergency a14 = null; sos a15 = null; ntn a16 = null; modem a17 = null; android a18 = null; androidx a19 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("SatelliteDatagramCallback a0 = null; SatellitePointingInfo a1 = null; SatelliteSubscriberInfo a2 = null; requestIsSupported a3 = null; isSatelliteSupported a4 = null; getSatelliteModemState a5 = null; sendDatagram a6 = null; startSatelliteProvisioning a7 = null; ACTION_SATELLITE_STATE_CHANGED a8 = null; isInEmergencyCallbackMode a9 = null; getEmergencyCallbackModeTimeout a10 = null; KEY_EMERGENCY_CALLBACK_MODE_SUPPORTED_BOOL a11 = null; ImsEmergency a12 = null; satellite a13 = null; emergency a14 = null; sos a15 = null; ntn a16 = null; modem a17 = null; android a18 = null; androidx a19 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SatelliteManager *a0 = nil; ACTION_EMERGENCY_ASSISTANCE *a1 = nil; PHPickerViewController *a2 = nil; satellite *a3 = nil; emergency *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SatelliteManager *a0 = nil; ACTION_EMERGENCY_ASSISTANCE *a1 = nil; PHPickerViewController *a2 = nil; satellite *a3 = nil; emergency *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SatelliteManager *a0 = nil; ACTION_EMERGENCY_ASSISTANCE *a1 = nil; PHPickerViewController *a2 = nil; satellite *a3 = nil; emergency *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SatelliteManager *a0 = nil; ACTION_EMERGENCY_ASSISTANCE *a1 = nil; PHPickerViewController *a2 = nil; satellite *a3 = nil; emergency *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun satellite405DartCsHtmlPythonConfirm() {
        // v0.1.405 satellite audit: Dart ImagePicker dyes as before and SatelliteManager stays plain, C# FileOpenPicker dyes as before; HTML data-satellite and satellite dye as before, Python SatelliteManager stays plain and Tk dyes as before.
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
            keywords("var a0: SatelliteManager = x; var a1: ACTION_EMERGENCY_ASSISTANCE = x; var a2: isEmergencyNumber = x; var a3: ImagePicker = x; var a4: satellite = x; var a5: emergency = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SatelliteManager = x; var a1: ACTION_EMERGENCY_ASSISTANCE = x; var a2: isEmergencyNumber = x; var a3: ImagePicker = x; var a4: satellite = x; var a5: emergency = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: SatelliteManager = x; var a1: ACTION_EMERGENCY_ASSISTANCE = x; var a2: isEmergencyNumber = x; var a3: ImagePicker = x; var a4: satellite = x; var a5: emergency = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SatelliteManager = x; var a1: ACTION_EMERGENCY_ASSISTANCE = x; var a2: isEmergencyNumber = x; var a3: ImagePicker = x; var a4: satellite = x; var a5: emergency = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("SatelliteManager a0 = null; ACTION_EMERGENCY_ASSISTANCE a1 = null; Satellite a2 = null; FileOpenPicker a3 = null; satellite a4 = null; emergency a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("SatelliteManager a0 = null; ACTION_EMERGENCY_ASSISTANCE a1 = null; Satellite a2 = null; FileOpenPicker a3 = null; satellite a4 = null; emergency a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("SatelliteManager a0 = null; ACTION_EMERGENCY_ASSISTANCE a1 = null; Satellite a2 = null; FileOpenPicker a3 = null; satellite a4 = null; emergency a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("SatelliteManager a0 = null; ACTION_EMERGENCY_ASSISTANCE a1 = null; Satellite a2 = null; FileOpenPicker a3 = null; satellite a4 = null; emergency a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-satellite", "satellite", "</div", "<script", "</script"),
            keywords("<div data-satellite=\"sos\" satellite=\"x\"></div><script>const a = satellite;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"sos\"", "\"x\""),
            strings("<div data-satellite=\"sos\" satellite=\"x\"></div><script>const a = satellite;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-satellite", "satellite", "</div", "<script", "</script"),
            keywords("<div data-satellite=\"sos\" satellite=\"x\"></div><script>const a = satellite;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"sos\"", "\"x\""),
            strings("<div data-satellite=\"sos\" satellite=\"x\"></div><script>const a = satellite;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = SatelliteManager\nb = ACTION_EMERGENCY_ASSISTANCE\nc = satellite\nd = emergency\ne = isEmergencyNumber\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SatelliteManager\nb = ACTION_EMERGENCY_ASSISTANCE\nc = satellite\nd = emergency\ne = isEmergencyNumber\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = SatelliteManager\nb = ACTION_EMERGENCY_ASSISTANCE\nc = satellite\nd = emergency\ne = isEmergencyNumber\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SatelliteManager\nb = ACTION_EMERGENCY_ASSISTANCE\nc = satellite\nd = emergency\ne = isEmergencyNumber\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: SatelliteScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SatelliteScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 405\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 405\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 405\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 405\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SatelliteScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SatelliteScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 405; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 405; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 405\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 405\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 405\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 405\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 405; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 405; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 405; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 405; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: SatelliteScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SatelliteScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 405\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 405\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 405\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 405\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SatelliteScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SatelliteScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 405; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 405; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 405\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 405\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 405\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 405\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 405; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 405; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 405; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 405; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("SatelliteScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SatelliteScreen true", SyntaxLanguage.PLAIN)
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
            keywords("SatelliteScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SatelliteScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
