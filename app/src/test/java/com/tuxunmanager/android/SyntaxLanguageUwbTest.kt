package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageUwbTest: uwb audit tests
 * in v0.1.402 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageUwbTest {

    @Test
    fun uwb402KotlinJavaScala() {
        // v0.1.402 uwb audit: Kotlin UwbManager and CONFIG_UNICAST_DS_TWR, Java RangingSession, Scala UwbManager, RangingResult dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "RangingResult", "val", "WifiRttManager", "val", "RangingRequest", "val", "PackageManager", "val", "BluetoothGatt", "val", "hasSystemFeature", "val", "isAvailable", "val", "val", "UwbManager", "val", "RangingSession", "val", "RangingParameters", "val", "RangingPosition", "val", "RangingMeasurement", "val", "RangingResultPosition", "val", "RangingResultPeerDisconnected", "val", "RangingResultFailure", "val", "RangingResultInitialized", "val", "RangingCapabilities", "val", "RangingControleeParameters", "val", "UwbAddress", "val", "UwbComplexChannel", "val", "UwbDevice", "val", "UwbRangeDataNtfConfig", "val", "UwbClientSessionScope", "val", "UwbControleeSessionScope", "val", "UwbControllerSessionScope", "val", "UwbAvailabilityCallback", "val", "SensorFusionParameters", "val", "SensorFusionResult", "val", "UwbRangingParams", "val", "RangingManager", "val", "RangingDevice", "val", "RangingData", "val", "RangingPreference", "val", "RangingConfig", "val", "SessionConfig", "val", "SensorFusionParams", "val", "DataNotificationConfig", "val", "OobInitiatorRangingConfig", "val", "RawInitiatorRangingConfig", "val", "UwbRangingCapabilities", "val", "AdapterStateCallback", "val", "RangingCapabilitiesCallback", "val", "UwbRangingParameters", "val", "RangingSessionCallback", "val", "UwbAvailabilityObserver", "val", "UwbStatusCodes", "val", "controllerSessionScope", "val", "controleeSessionScope", "val", "clientSessionScope", "val", "prepareSession", "val", "localAddress", "val", "uwbComplexChannel", "val", "getLocalAddress", "val", "getRangingCapabilities", "val", "reconfigureRangeDataNtf", "val", "createForAddress", "val", "createRangingSession", "val", "registerCapabilitiesCallback", "val", "unregisterCapabilitiesCallback", "val", "registerAdapterStateCallback", "val", "unregisterAdapterStateCallback", "val", "openRangingSession", "val", "getSpecificationInfo", "val", "startRanging", "val", "stopRanging", "val", "rangingResultsFlowable", "val", "CONFIG_UNICAST_DS_TWR", "val", "CONFIG_MULTICAST_DS_TWR", "val", "CONFIG_PROVISIONED_UNICAST_DS_TWR", "val", "CONFIG_PROVISIONED_MULTICAST_DS_TWR", "val", "CONFIG_PROVISIONED_INDIVIDUAL_MULTICAST_DS_TWR", "val", "CONFIG_PROVISIONED_UNICAST_DS_TWR_VERY_FAST", "val", "RANGING_UPDATE_RATE_AUTOMATIC", "val", "RANGING_UPDATE_RATE_FREQUENT", "val", "RANGING_UPDATE_RATE_INFREQUENT", "val", "SESSION_ID_UNSET", "val", "SUB_SESSION_UNDEFINED", "val", "FEATURE_UWB", "val", "UWB_RANGING", "val", "UWB_SERVICE", "val", "DEVICE_ROLE_INITIATOR", "val", "DEVICE_ROLE_RESPONDER", "val", "RANGING_SESSION_OOB", "val", "RANGING_SESSION_RAW", "val", "uwbConfigType", "val", "sessionKeyInfo", "val", "subSessionKeyInfo", "val", "complexChannel", "val", "peerDevices", "val", "updateRateType", "val", "uwbRangeDataNtfConfig", "val", "slotDurationMillis", "val", "isAoaDisabled", "val", "preambleIndex", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: RangingResult = x; val a1: WifiRttManager = x; val a2: RangingRequest = x; val a3: PackageManager = x; val a4: BluetoothGatt = x; val a5: hasSystemFeature = x; val a6: isAvailable = x; val a7: createInstance = x; val a8: UwbManager = x; val a9: RangingSession = x; val a10: RangingParameters = x; val a11: RangingPosition = x; val a12: RangingMeasurement = x; val a13: RangingResultPosition = x; val a14: RangingResultPeerDisconnected = x; val a15: RangingResultFailure = x; val a16: RangingResultInitialized = x; val a17: RangingCapabilities = x; val a18: RangingControleeParameters = x; val a19: UwbAddress = x; val a20: UwbComplexChannel = x; val a21: UwbDevice = x; val a22: UwbRangeDataNtfConfig = x; val a23: UwbClientSessionScope = x; val a24: UwbControleeSessionScope = x; val a25: UwbControllerSessionScope = x; val a26: UwbAvailabilityCallback = x; val a27: SensorFusionParameters = x; val a28: SensorFusionResult = x; val a29: UwbRangingParams = x; val a30: RangingManager = x; val a31: RangingDevice = x; val a32: RangingData = x; val a33: RangingPreference = x; val a34: RangingConfig = x; val a35: SessionConfig = x; val a36: SensorFusionParams = x; val a37: DataNotificationConfig = x; val a38: OobInitiatorRangingConfig = x; val a39: RawInitiatorRangingConfig = x; val a40: UwbRangingCapabilities = x; val a41: AdapterStateCallback = x; val a42: RangingCapabilitiesCallback = x; val a43: UwbRangingParameters = x; val a44: RangingSessionCallback = x; val a45: UwbAvailabilityObserver = x; val a46: UwbStatusCodes = x; val a47: controllerSessionScope = x; val a48: controleeSessionScope = x; val a49: clientSessionScope = x; val a50: prepareSession = x; val a51: localAddress = x; val a52: uwbComplexChannel = x; val a53: getLocalAddress = x; val a54: getRangingCapabilities = x; val a55: reconfigureRangeDataNtf = x; val a56: createForAddress = x; val a57: createRangingSession = x; val a58: registerCapabilitiesCallback = x; val a59: unregisterCapabilitiesCallback = x; val a60: registerAdapterStateCallback = x; val a61: unregisterAdapterStateCallback = x; val a62: openRangingSession = x; val a63: getSpecificationInfo = x; val a64: startRanging = x; val a65: stopRanging = x; val a66: rangingResultsFlowable = x; val a67: CONFIG_UNICAST_DS_TWR = x; val a68: CONFIG_MULTICAST_DS_TWR = x; val a69: CONFIG_PROVISIONED_UNICAST_DS_TWR = x; val a70: CONFIG_PROVISIONED_MULTICAST_DS_TWR = x; val a71: CONFIG_PROVISIONED_INDIVIDUAL_MULTICAST_DS_TWR = x; val a72: CONFIG_PROVISIONED_UNICAST_DS_TWR_VERY_FAST = x; val a73: RANGING_UPDATE_RATE_AUTOMATIC = x; val a74: RANGING_UPDATE_RATE_FREQUENT = x; val a75: RANGING_UPDATE_RATE_INFREQUENT = x; val a76: SESSION_ID_UNSET = x; val a77: SUB_SESSION_UNDEFINED = x; val a78: FEATURE_UWB = x; val a79: UWB_RANGING = x; val a80: UWB_SERVICE = x; val a81: DEVICE_ROLE_INITIATOR = x; val a82: DEVICE_ROLE_RESPONDER = x; val a83: RANGING_SESSION_OOB = x; val a84: RANGING_SESSION_RAW = x; val a85: uwbConfigType = x; val a86: sessionKeyInfo = x; val a87: subSessionKeyInfo = x; val a88: complexChannel = x; val a89: peerDevices = x; val a90: updateRateType = x; val a91: uwbRangeDataNtfConfig = x; val a92: slotDurationMillis = x; val a93: isAoaDisabled = x; val a94: preambleIndex = x; val a95: ranging = x; val a96: distance = x; val a97: angle = x; val a98: azimuth = x; val a99: elevation = x; val a100: confidence = x; val a101: uwb = x; val a102: UWB = x; val a103: android = x; val a104: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: RangingResult = x; val a1: WifiRttManager = x; val a2: RangingRequest = x; val a3: PackageManager = x; val a4: BluetoothGatt = x; val a5: hasSystemFeature = x; val a6: isAvailable = x; val a7: createInstance = x; val a8: UwbManager = x; val a9: RangingSession = x; val a10: RangingParameters = x; val a11: RangingPosition = x; val a12: RangingMeasurement = x; val a13: RangingResultPosition = x; val a14: RangingResultPeerDisconnected = x; val a15: RangingResultFailure = x; val a16: RangingResultInitialized = x; val a17: RangingCapabilities = x; val a18: RangingControleeParameters = x; val a19: UwbAddress = x; val a20: UwbComplexChannel = x; val a21: UwbDevice = x; val a22: UwbRangeDataNtfConfig = x; val a23: UwbClientSessionScope = x; val a24: UwbControleeSessionScope = x; val a25: UwbControllerSessionScope = x; val a26: UwbAvailabilityCallback = x; val a27: SensorFusionParameters = x; val a28: SensorFusionResult = x; val a29: UwbRangingParams = x; val a30: RangingManager = x; val a31: RangingDevice = x; val a32: RangingData = x; val a33: RangingPreference = x; val a34: RangingConfig = x; val a35: SessionConfig = x; val a36: SensorFusionParams = x; val a37: DataNotificationConfig = x; val a38: OobInitiatorRangingConfig = x; val a39: RawInitiatorRangingConfig = x; val a40: UwbRangingCapabilities = x; val a41: AdapterStateCallback = x; val a42: RangingCapabilitiesCallback = x; val a43: UwbRangingParameters = x; val a44: RangingSessionCallback = x; val a45: UwbAvailabilityObserver = x; val a46: UwbStatusCodes = x; val a47: controllerSessionScope = x; val a48: controleeSessionScope = x; val a49: clientSessionScope = x; val a50: prepareSession = x; val a51: localAddress = x; val a52: uwbComplexChannel = x; val a53: getLocalAddress = x; val a54: getRangingCapabilities = x; val a55: reconfigureRangeDataNtf = x; val a56: createForAddress = x; val a57: createRangingSession = x; val a58: registerCapabilitiesCallback = x; val a59: unregisterCapabilitiesCallback = x; val a60: registerAdapterStateCallback = x; val a61: unregisterAdapterStateCallback = x; val a62: openRangingSession = x; val a63: getSpecificationInfo = x; val a64: startRanging = x; val a65: stopRanging = x; val a66: rangingResultsFlowable = x; val a67: CONFIG_UNICAST_DS_TWR = x; val a68: CONFIG_MULTICAST_DS_TWR = x; val a69: CONFIG_PROVISIONED_UNICAST_DS_TWR = x; val a70: CONFIG_PROVISIONED_MULTICAST_DS_TWR = x; val a71: CONFIG_PROVISIONED_INDIVIDUAL_MULTICAST_DS_TWR = x; val a72: CONFIG_PROVISIONED_UNICAST_DS_TWR_VERY_FAST = x; val a73: RANGING_UPDATE_RATE_AUTOMATIC = x; val a74: RANGING_UPDATE_RATE_FREQUENT = x; val a75: RANGING_UPDATE_RATE_INFREQUENT = x; val a76: SESSION_ID_UNSET = x; val a77: SUB_SESSION_UNDEFINED = x; val a78: FEATURE_UWB = x; val a79: UWB_RANGING = x; val a80: UWB_SERVICE = x; val a81: DEVICE_ROLE_INITIATOR = x; val a82: DEVICE_ROLE_RESPONDER = x; val a83: RANGING_SESSION_OOB = x; val a84: RANGING_SESSION_RAW = x; val a85: uwbConfigType = x; val a86: sessionKeyInfo = x; val a87: subSessionKeyInfo = x; val a88: complexChannel = x; val a89: peerDevices = x; val a90: updateRateType = x; val a91: uwbRangeDataNtfConfig = x; val a92: slotDurationMillis = x; val a93: isAoaDisabled = x; val a94: preambleIndex = x; val a95: ranging = x; val a96: distance = x; val a97: angle = x; val a98: azimuth = x; val a99: elevation = x; val a100: confidence = x; val a101: uwb = x; val a102: UWB = x; val a103: android = x; val a104: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "sessionId", "val", "val", "val", "true"),
            keywords("val a0: createControllerSessionScope = x; val a1: createControleeSessionScope = x; val a2: isUwbEnabled = x; val a3: setUwbEnabled = x; val a4: ExperimentalUwbApi = x; val a5: FEATURE_UWB_RANGING = x; val a6: UwbRangingCallback = x; val a7: PreciseEstimateInfo = x; val a8: DlTdoaMeasurement = x; val a9: MotionState = x; val a10: ranging = x; val a11: distance = x; val a12: angle = x; val a13: azimuth = x; val a14: elevation = x; val a15: confidence = x; val a16: uwb = x; val a17: UWB = x; val a18: android = x; val a19: androidx = x; val a20: sessionId = x; val a21: channel = x; val a22: address = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: createControllerSessionScope = x; val a1: createControleeSessionScope = x; val a2: isUwbEnabled = x; val a3: setUwbEnabled = x; val a4: ExperimentalUwbApi = x; val a5: FEATURE_UWB_RANGING = x; val a6: UwbRangingCallback = x; val a7: PreciseEstimateInfo = x; val a8: DlTdoaMeasurement = x; val a9: MotionState = x; val a10: ranging = x; val a11: distance = x; val a12: angle = x; val a13: azimuth = x; val a14: elevation = x; val a15: confidence = x; val a16: uwb = x; val a17: UWB = x; val a18: android = x; val a19: androidx = x; val a20: sessionId = x; val a21: channel = x; val a22: address = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("RangingResult", "null", "WifiRttManager", "null", "RangingRequest", "null", "PackageManager", "null", "BluetoothGatt", "null", "hasSystemFeature", "null", "isAvailable", "null", "null", "UwbManager", "null", "RangingSession", "null", "RangingParameters", "null", "RangingPosition", "null", "RangingMeasurement", "null", "RangingResultPosition", "null", "RangingResultPeerDisconnected", "null", "RangingResultFailure", "null", "RangingResultInitialized", "null", "RangingCapabilities", "null", "RangingControleeParameters", "null", "UwbAddress", "null", "UwbComplexChannel", "null", "UwbDevice", "null", "UwbRangeDataNtfConfig", "null", "UwbClientSessionScope", "null", "UwbControleeSessionScope", "null", "UwbControllerSessionScope", "null", "UwbAvailabilityCallback", "null", "SensorFusionParameters", "null", "SensorFusionResult", "null", "UwbRangingParams", "null", "RangingManager", "null", "RangingDevice", "null", "RangingData", "null", "RangingPreference", "null", "RangingConfig", "null", "SessionConfig", "null", "SensorFusionParams", "null", "DataNotificationConfig", "null", "OobInitiatorRangingConfig", "null", "RawInitiatorRangingConfig", "null", "UwbRangingCapabilities", "null", "AdapterStateCallback", "null", "RangingCapabilitiesCallback", "null", "UwbRangingParameters", "null", "RangingSessionCallback", "null", "UwbAvailabilityObserver", "null", "UwbStatusCodes", "null", "controllerSessionScope", "null", "controleeSessionScope", "null", "clientSessionScope", "null", "prepareSession", "null", "localAddress", "null", "uwbComplexChannel", "null", "getLocalAddress", "null", "getRangingCapabilities", "null", "reconfigureRangeDataNtf", "null", "createForAddress", "null", "createRangingSession", "null", "registerCapabilitiesCallback", "null", "unregisterCapabilitiesCallback", "null", "registerAdapterStateCallback", "null", "unregisterAdapterStateCallback", "null", "openRangingSession", "null", "getSpecificationInfo", "null", "startRanging", "null", "stopRanging", "null", "rangingResultsFlowable", "null", "CONFIG_UNICAST_DS_TWR", "null", "CONFIG_MULTICAST_DS_TWR", "null", "CONFIG_PROVISIONED_UNICAST_DS_TWR", "null", "CONFIG_PROVISIONED_MULTICAST_DS_TWR", "null", "CONFIG_PROVISIONED_INDIVIDUAL_MULTICAST_DS_TWR", "null", "CONFIG_PROVISIONED_UNICAST_DS_TWR_VERY_FAST", "null", "RANGING_UPDATE_RATE_AUTOMATIC", "null", "RANGING_UPDATE_RATE_FREQUENT", "null", "RANGING_UPDATE_RATE_INFREQUENT", "null", "SESSION_ID_UNSET", "null", "SUB_SESSION_UNDEFINED", "null", "FEATURE_UWB", "null", "UWB_RANGING", "null", "UWB_SERVICE", "null", "DEVICE_ROLE_INITIATOR", "null", "DEVICE_ROLE_RESPONDER", "null", "RANGING_SESSION_OOB", "null", "RANGING_SESSION_RAW", "null", "uwbConfigType", "null", "sessionKeyInfo", "null", "subSessionKeyInfo", "null", "complexChannel", "null", "peerDevices", "null", "updateRateType", "null", "uwbRangeDataNtfConfig", "null", "slotDurationMillis", "null", "isAoaDisabled", "null", "preambleIndex", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("RangingResult a0 = null; WifiRttManager a1 = null; RangingRequest a2 = null; PackageManager a3 = null; BluetoothGatt a4 = null; hasSystemFeature a5 = null; isAvailable a6 = null; createInstance a7 = null; UwbManager a8 = null; RangingSession a9 = null; RangingParameters a10 = null; RangingPosition a11 = null; RangingMeasurement a12 = null; RangingResultPosition a13 = null; RangingResultPeerDisconnected a14 = null; RangingResultFailure a15 = null; RangingResultInitialized a16 = null; RangingCapabilities a17 = null; RangingControleeParameters a18 = null; UwbAddress a19 = null; UwbComplexChannel a20 = null; UwbDevice a21 = null; UwbRangeDataNtfConfig a22 = null; UwbClientSessionScope a23 = null; UwbControleeSessionScope a24 = null; UwbControllerSessionScope a25 = null; UwbAvailabilityCallback a26 = null; SensorFusionParameters a27 = null; SensorFusionResult a28 = null; UwbRangingParams a29 = null; RangingManager a30 = null; RangingDevice a31 = null; RangingData a32 = null; RangingPreference a33 = null; RangingConfig a34 = null; SessionConfig a35 = null; SensorFusionParams a36 = null; DataNotificationConfig a37 = null; OobInitiatorRangingConfig a38 = null; RawInitiatorRangingConfig a39 = null; UwbRangingCapabilities a40 = null; AdapterStateCallback a41 = null; RangingCapabilitiesCallback a42 = null; UwbRangingParameters a43 = null; RangingSessionCallback a44 = null; UwbAvailabilityObserver a45 = null; UwbStatusCodes a46 = null; controllerSessionScope a47 = null; controleeSessionScope a48 = null; clientSessionScope a49 = null; prepareSession a50 = null; localAddress a51 = null; uwbComplexChannel a52 = null; getLocalAddress a53 = null; getRangingCapabilities a54 = null; reconfigureRangeDataNtf a55 = null; createForAddress a56 = null; createRangingSession a57 = null; registerCapabilitiesCallback a58 = null; unregisterCapabilitiesCallback a59 = null; registerAdapterStateCallback a60 = null; unregisterAdapterStateCallback a61 = null; openRangingSession a62 = null; getSpecificationInfo a63 = null; startRanging a64 = null; stopRanging a65 = null; rangingResultsFlowable a66 = null; CONFIG_UNICAST_DS_TWR a67 = null; CONFIG_MULTICAST_DS_TWR a68 = null; CONFIG_PROVISIONED_UNICAST_DS_TWR a69 = null; CONFIG_PROVISIONED_MULTICAST_DS_TWR a70 = null; CONFIG_PROVISIONED_INDIVIDUAL_MULTICAST_DS_TWR a71 = null; CONFIG_PROVISIONED_UNICAST_DS_TWR_VERY_FAST a72 = null; RANGING_UPDATE_RATE_AUTOMATIC a73 = null; RANGING_UPDATE_RATE_FREQUENT a74 = null; RANGING_UPDATE_RATE_INFREQUENT a75 = null; SESSION_ID_UNSET a76 = null; SUB_SESSION_UNDEFINED a77 = null; FEATURE_UWB a78 = null; UWB_RANGING a79 = null; UWB_SERVICE a80 = null; DEVICE_ROLE_INITIATOR a81 = null; DEVICE_ROLE_RESPONDER a82 = null; RANGING_SESSION_OOB a83 = null; RANGING_SESSION_RAW a84 = null; uwbConfigType a85 = null; sessionKeyInfo a86 = null; subSessionKeyInfo a87 = null; complexChannel a88 = null; peerDevices a89 = null; updateRateType a90 = null; uwbRangeDataNtfConfig a91 = null; slotDurationMillis a92 = null; isAoaDisabled a93 = null; preambleIndex a94 = null; ranging a95 = null; distance a96 = null; angle a97 = null; azimuth a98 = null; elevation a99 = null; confidence a100 = null; uwb a101 = null; UWB a102 = null; android a103 = null; androidx a104 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("RangingResult a0 = null; WifiRttManager a1 = null; RangingRequest a2 = null; PackageManager a3 = null; BluetoothGatt a4 = null; hasSystemFeature a5 = null; isAvailable a6 = null; createInstance a7 = null; UwbManager a8 = null; RangingSession a9 = null; RangingParameters a10 = null; RangingPosition a11 = null; RangingMeasurement a12 = null; RangingResultPosition a13 = null; RangingResultPeerDisconnected a14 = null; RangingResultFailure a15 = null; RangingResultInitialized a16 = null; RangingCapabilities a17 = null; RangingControleeParameters a18 = null; UwbAddress a19 = null; UwbComplexChannel a20 = null; UwbDevice a21 = null; UwbRangeDataNtfConfig a22 = null; UwbClientSessionScope a23 = null; UwbControleeSessionScope a24 = null; UwbControllerSessionScope a25 = null; UwbAvailabilityCallback a26 = null; SensorFusionParameters a27 = null; SensorFusionResult a28 = null; UwbRangingParams a29 = null; RangingManager a30 = null; RangingDevice a31 = null; RangingData a32 = null; RangingPreference a33 = null; RangingConfig a34 = null; SessionConfig a35 = null; SensorFusionParams a36 = null; DataNotificationConfig a37 = null; OobInitiatorRangingConfig a38 = null; RawInitiatorRangingConfig a39 = null; UwbRangingCapabilities a40 = null; AdapterStateCallback a41 = null; RangingCapabilitiesCallback a42 = null; UwbRangingParameters a43 = null; RangingSessionCallback a44 = null; UwbAvailabilityObserver a45 = null; UwbStatusCodes a46 = null; controllerSessionScope a47 = null; controleeSessionScope a48 = null; clientSessionScope a49 = null; prepareSession a50 = null; localAddress a51 = null; uwbComplexChannel a52 = null; getLocalAddress a53 = null; getRangingCapabilities a54 = null; reconfigureRangeDataNtf a55 = null; createForAddress a56 = null; createRangingSession a57 = null; registerCapabilitiesCallback a58 = null; unregisterCapabilitiesCallback a59 = null; registerAdapterStateCallback a60 = null; unregisterAdapterStateCallback a61 = null; openRangingSession a62 = null; getSpecificationInfo a63 = null; startRanging a64 = null; stopRanging a65 = null; rangingResultsFlowable a66 = null; CONFIG_UNICAST_DS_TWR a67 = null; CONFIG_MULTICAST_DS_TWR a68 = null; CONFIG_PROVISIONED_UNICAST_DS_TWR a69 = null; CONFIG_PROVISIONED_MULTICAST_DS_TWR a70 = null; CONFIG_PROVISIONED_INDIVIDUAL_MULTICAST_DS_TWR a71 = null; CONFIG_PROVISIONED_UNICAST_DS_TWR_VERY_FAST a72 = null; RANGING_UPDATE_RATE_AUTOMATIC a73 = null; RANGING_UPDATE_RATE_FREQUENT a74 = null; RANGING_UPDATE_RATE_INFREQUENT a75 = null; SESSION_ID_UNSET a76 = null; SUB_SESSION_UNDEFINED a77 = null; FEATURE_UWB a78 = null; UWB_RANGING a79 = null; UWB_SERVICE a80 = null; DEVICE_ROLE_INITIATOR a81 = null; DEVICE_ROLE_RESPONDER a82 = null; RANGING_SESSION_OOB a83 = null; RANGING_SESSION_RAW a84 = null; uwbConfigType a85 = null; sessionKeyInfo a86 = null; subSessionKeyInfo a87 = null; complexChannel a88 = null; peerDevices a89 = null; updateRateType a90 = null; uwbRangeDataNtfConfig a91 = null; slotDurationMillis a92 = null; isAoaDisabled a93 = null; preambleIndex a94 = null; ranging a95 = null; distance a96 = null; angle a97 = null; azimuth a98 = null; elevation a99 = null; confidence a100 = null; uwb a101 = null; UWB a102 = null; android a103 = null; androidx a104 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "sessionId", "null", "null", "null", "boolean", "true"),
            keywords("createControllerSessionScope a0 = null; createControleeSessionScope a1 = null; isUwbEnabled a2 = null; setUwbEnabled a3 = null; ExperimentalUwbApi a4 = null; FEATURE_UWB_RANGING a5 = null; UwbRangingCallback a6 = null; PreciseEstimateInfo a7 = null; DlTdoaMeasurement a8 = null; MotionState a9 = null; ranging a10 = null; distance a11 = null; angle a12 = null; azimuth a13 = null; elevation a14 = null; confidence a15 = null; uwb a16 = null; UWB a17 = null; android a18 = null; androidx a19 = null; sessionId a20 = null; channel a21 = null; address a22 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("createControllerSessionScope a0 = null; createControleeSessionScope a1 = null; isUwbEnabled a2 = null; setUwbEnabled a3 = null; ExperimentalUwbApi a4 = null; FEATURE_UWB_RANGING a5 = null; UwbRangingCallback a6 = null; PreciseEstimateInfo a7 = null; DlTdoaMeasurement a8 = null; MotionState a9 = null; ranging a10 = null; distance a11 = null; angle a12 = null; azimuth a13 = null; elevation a14 = null; confidence a15 = null; uwb a16 = null; UWB a17 = null; android a18 = null; androidx a19 = null; sessionId a20 = null; channel a21 = null; address a22 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "RangingResult", "null", "val", "WifiRttManager", "null", "val", "RangingRequest", "null", "val", "PackageManager", "null", "val", "BluetoothGatt", "null", "val", "hasSystemFeature", "null", "val", "isAvailable", "null", "val", "null", "val", "UwbManager", "null", "val", "RangingSession", "null", "val", "RangingParameters", "null", "val", "RangingPosition", "null", "val", "RangingMeasurement", "null", "val", "RangingResultPosition", "null", "val", "RangingResultPeerDisconnected", "null", "val", "RangingResultFailure", "null", "val", "RangingResultInitialized", "null", "val", "RangingCapabilities", "null", "val", "RangingControleeParameters", "null", "val", "UwbAddress", "null", "val", "UwbComplexChannel", "null", "val", "UwbDevice", "null", "val", "UwbRangeDataNtfConfig", "null", "val", "UwbClientSessionScope", "null", "val", "UwbControleeSessionScope", "null", "val", "UwbControllerSessionScope", "null", "val", "UwbAvailabilityCallback", "null", "val", "SensorFusionParameters", "null", "val", "SensorFusionResult", "null", "val", "UwbRangingParams", "null", "val", "RangingManager", "null", "val", "RangingDevice", "null", "val", "RangingData", "null", "val", "RangingPreference", "null", "val", "RangingConfig", "null", "val", "SessionConfig", "null", "val", "SensorFusionParams", "null", "val", "DataNotificationConfig", "null", "val", "OobInitiatorRangingConfig", "null", "val", "RawInitiatorRangingConfig", "null", "val", "UwbRangingCapabilities", "null", "val", "AdapterStateCallback", "null", "val", "RangingCapabilitiesCallback", "null", "val", "UwbRangingParameters", "null", "val", "RangingSessionCallback", "null", "val", "UwbAvailabilityObserver", "null", "val", "UwbStatusCodes", "null", "val", "controllerSessionScope", "null", "val", "controleeSessionScope", "null", "val", "clientSessionScope", "null", "val", "prepareSession", "null", "val", "localAddress", "null", "val", "uwbComplexChannel", "null", "val", "getLocalAddress", "null", "val", "getRangingCapabilities", "null", "val", "reconfigureRangeDataNtf", "null", "val", "createForAddress", "null", "val", "createRangingSession", "null", "val", "registerCapabilitiesCallback", "null", "val", "unregisterCapabilitiesCallback", "null", "val", "registerAdapterStateCallback", "null", "val", "unregisterAdapterStateCallback", "null", "val", "openRangingSession", "null", "val", "getSpecificationInfo", "null", "val", "startRanging", "null", "val", "stopRanging", "null", "val", "rangingResultsFlowable", "null", "val", "CONFIG_UNICAST_DS_TWR", "null", "val", "CONFIG_MULTICAST_DS_TWR", "null", "val", "CONFIG_PROVISIONED_UNICAST_DS_TWR", "null", "val", "CONFIG_PROVISIONED_MULTICAST_DS_TWR", "null", "val", "CONFIG_PROVISIONED_INDIVIDUAL_MULTICAST_DS_TWR", "null", "val", "CONFIG_PROVISIONED_UNICAST_DS_TWR_VERY_FAST", "null", "val", "RANGING_UPDATE_RATE_AUTOMATIC", "null", "val", "RANGING_UPDATE_RATE_FREQUENT", "null", "val", "RANGING_UPDATE_RATE_INFREQUENT", "null", "val", "SESSION_ID_UNSET", "null", "val", "SUB_SESSION_UNDEFINED", "null", "val", "FEATURE_UWB", "null", "val", "UWB_RANGING", "null", "val", "UWB_SERVICE", "null", "val", "DEVICE_ROLE_INITIATOR", "null", "val", "DEVICE_ROLE_RESPONDER", "null", "val", "RANGING_SESSION_OOB", "null", "val", "RANGING_SESSION_RAW", "null", "val", "uwbConfigType", "null", "val", "sessionKeyInfo", "null", "val", "subSessionKeyInfo", "null", "val", "complexChannel", "null", "val", "peerDevices", "null", "val", "updateRateType", "null", "val", "uwbRangeDataNtfConfig", "null", "val", "slotDurationMillis", "null", "val", "isAoaDisabled", "null", "val", "preambleIndex", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: RangingResult = null; val a1: WifiRttManager = null; val a2: RangingRequest = null; val a3: PackageManager = null; val a4: BluetoothGatt = null; val a5: hasSystemFeature = null; val a6: isAvailable = null; val a7: createInstance = null; val a8: UwbManager = null; val a9: RangingSession = null; val a10: RangingParameters = null; val a11: RangingPosition = null; val a12: RangingMeasurement = null; val a13: RangingResultPosition = null; val a14: RangingResultPeerDisconnected = null; val a15: RangingResultFailure = null; val a16: RangingResultInitialized = null; val a17: RangingCapabilities = null; val a18: RangingControleeParameters = null; val a19: UwbAddress = null; val a20: UwbComplexChannel = null; val a21: UwbDevice = null; val a22: UwbRangeDataNtfConfig = null; val a23: UwbClientSessionScope = null; val a24: UwbControleeSessionScope = null; val a25: UwbControllerSessionScope = null; val a26: UwbAvailabilityCallback = null; val a27: SensorFusionParameters = null; val a28: SensorFusionResult = null; val a29: UwbRangingParams = null; val a30: RangingManager = null; val a31: RangingDevice = null; val a32: RangingData = null; val a33: RangingPreference = null; val a34: RangingConfig = null; val a35: SessionConfig = null; val a36: SensorFusionParams = null; val a37: DataNotificationConfig = null; val a38: OobInitiatorRangingConfig = null; val a39: RawInitiatorRangingConfig = null; val a40: UwbRangingCapabilities = null; val a41: AdapterStateCallback = null; val a42: RangingCapabilitiesCallback = null; val a43: UwbRangingParameters = null; val a44: RangingSessionCallback = null; val a45: UwbAvailabilityObserver = null; val a46: UwbStatusCodes = null; val a47: controllerSessionScope = null; val a48: controleeSessionScope = null; val a49: clientSessionScope = null; val a50: prepareSession = null; val a51: localAddress = null; val a52: uwbComplexChannel = null; val a53: getLocalAddress = null; val a54: getRangingCapabilities = null; val a55: reconfigureRangeDataNtf = null; val a56: createForAddress = null; val a57: createRangingSession = null; val a58: registerCapabilitiesCallback = null; val a59: unregisterCapabilitiesCallback = null; val a60: registerAdapterStateCallback = null; val a61: unregisterAdapterStateCallback = null; val a62: openRangingSession = null; val a63: getSpecificationInfo = null; val a64: startRanging = null; val a65: stopRanging = null; val a66: rangingResultsFlowable = null; val a67: CONFIG_UNICAST_DS_TWR = null; val a68: CONFIG_MULTICAST_DS_TWR = null; val a69: CONFIG_PROVISIONED_UNICAST_DS_TWR = null; val a70: CONFIG_PROVISIONED_MULTICAST_DS_TWR = null; val a71: CONFIG_PROVISIONED_INDIVIDUAL_MULTICAST_DS_TWR = null; val a72: CONFIG_PROVISIONED_UNICAST_DS_TWR_VERY_FAST = null; val a73: RANGING_UPDATE_RATE_AUTOMATIC = null; val a74: RANGING_UPDATE_RATE_FREQUENT = null; val a75: RANGING_UPDATE_RATE_INFREQUENT = null; val a76: SESSION_ID_UNSET = null; val a77: SUB_SESSION_UNDEFINED = null; val a78: FEATURE_UWB = null; val a79: UWB_RANGING = null; val a80: UWB_SERVICE = null; val a81: DEVICE_ROLE_INITIATOR = null; val a82: DEVICE_ROLE_RESPONDER = null; val a83: RANGING_SESSION_OOB = null; val a84: RANGING_SESSION_RAW = null; val a85: uwbConfigType = null; val a86: sessionKeyInfo = null; val a87: subSessionKeyInfo = null; val a88: complexChannel = null; val a89: peerDevices = null; val a90: updateRateType = null; val a91: uwbRangeDataNtfConfig = null; val a92: slotDurationMillis = null; val a93: isAoaDisabled = null; val a94: preambleIndex = null; val a95: ranging = null; val a96: distance = null; val a97: angle = null; val a98: azimuth = null; val a99: elevation = null; val a100: confidence = null; val a101: uwb = null; val a102: UWB = null; val a103: android = null; val a104: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: RangingResult = null; val a1: WifiRttManager = null; val a2: RangingRequest = null; val a3: PackageManager = null; val a4: BluetoothGatt = null; val a5: hasSystemFeature = null; val a6: isAvailable = null; val a7: createInstance = null; val a8: UwbManager = null; val a9: RangingSession = null; val a10: RangingParameters = null; val a11: RangingPosition = null; val a12: RangingMeasurement = null; val a13: RangingResultPosition = null; val a14: RangingResultPeerDisconnected = null; val a15: RangingResultFailure = null; val a16: RangingResultInitialized = null; val a17: RangingCapabilities = null; val a18: RangingControleeParameters = null; val a19: UwbAddress = null; val a20: UwbComplexChannel = null; val a21: UwbDevice = null; val a22: UwbRangeDataNtfConfig = null; val a23: UwbClientSessionScope = null; val a24: UwbControleeSessionScope = null; val a25: UwbControllerSessionScope = null; val a26: UwbAvailabilityCallback = null; val a27: SensorFusionParameters = null; val a28: SensorFusionResult = null; val a29: UwbRangingParams = null; val a30: RangingManager = null; val a31: RangingDevice = null; val a32: RangingData = null; val a33: RangingPreference = null; val a34: RangingConfig = null; val a35: SessionConfig = null; val a36: SensorFusionParams = null; val a37: DataNotificationConfig = null; val a38: OobInitiatorRangingConfig = null; val a39: RawInitiatorRangingConfig = null; val a40: UwbRangingCapabilities = null; val a41: AdapterStateCallback = null; val a42: RangingCapabilitiesCallback = null; val a43: UwbRangingParameters = null; val a44: RangingSessionCallback = null; val a45: UwbAvailabilityObserver = null; val a46: UwbStatusCodes = null; val a47: controllerSessionScope = null; val a48: controleeSessionScope = null; val a49: clientSessionScope = null; val a50: prepareSession = null; val a51: localAddress = null; val a52: uwbComplexChannel = null; val a53: getLocalAddress = null; val a54: getRangingCapabilities = null; val a55: reconfigureRangeDataNtf = null; val a56: createForAddress = null; val a57: createRangingSession = null; val a58: registerCapabilitiesCallback = null; val a59: unregisterCapabilitiesCallback = null; val a60: registerAdapterStateCallback = null; val a61: unregisterAdapterStateCallback = null; val a62: openRangingSession = null; val a63: getSpecificationInfo = null; val a64: startRanging = null; val a65: stopRanging = null; val a66: rangingResultsFlowable = null; val a67: CONFIG_UNICAST_DS_TWR = null; val a68: CONFIG_MULTICAST_DS_TWR = null; val a69: CONFIG_PROVISIONED_UNICAST_DS_TWR = null; val a70: CONFIG_PROVISIONED_MULTICAST_DS_TWR = null; val a71: CONFIG_PROVISIONED_INDIVIDUAL_MULTICAST_DS_TWR = null; val a72: CONFIG_PROVISIONED_UNICAST_DS_TWR_VERY_FAST = null; val a73: RANGING_UPDATE_RATE_AUTOMATIC = null; val a74: RANGING_UPDATE_RATE_FREQUENT = null; val a75: RANGING_UPDATE_RATE_INFREQUENT = null; val a76: SESSION_ID_UNSET = null; val a77: SUB_SESSION_UNDEFINED = null; val a78: FEATURE_UWB = null; val a79: UWB_RANGING = null; val a80: UWB_SERVICE = null; val a81: DEVICE_ROLE_INITIATOR = null; val a82: DEVICE_ROLE_RESPONDER = null; val a83: RANGING_SESSION_OOB = null; val a84: RANGING_SESSION_RAW = null; val a85: uwbConfigType = null; val a86: sessionKeyInfo = null; val a87: subSessionKeyInfo = null; val a88: complexChannel = null; val a89: peerDevices = null; val a90: updateRateType = null; val a91: uwbRangeDataNtfConfig = null; val a92: slotDurationMillis = null; val a93: isAoaDisabled = null; val a94: preambleIndex = null; val a95: ranging = null; val a96: distance = null; val a97: angle = null; val a98: azimuth = null; val a99: elevation = null; val a100: confidence = null; val a101: uwb = null; val a102: UWB = null; val a103: android = null; val a104: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "sessionId", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: createControllerSessionScope = null; val a1: createControleeSessionScope = null; val a2: isUwbEnabled = null; val a3: setUwbEnabled = null; val a4: ExperimentalUwbApi = null; val a5: FEATURE_UWB_RANGING = null; val a6: UwbRangingCallback = null; val a7: PreciseEstimateInfo = null; val a8: DlTdoaMeasurement = null; val a9: MotionState = null; val a10: ranging = null; val a11: distance = null; val a12: angle = null; val a13: azimuth = null; val a14: elevation = null; val a15: confidence = null; val a16: uwb = null; val a17: UWB = null; val a18: android = null; val a19: androidx = null; val a20: sessionId = null; val a21: channel = null; val a22: address = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: createControllerSessionScope = null; val a1: createControleeSessionScope = null; val a2: isUwbEnabled = null; val a3: setUwbEnabled = null; val a4: ExperimentalUwbApi = null; val a5: FEATURE_UWB_RANGING = null; val a6: UwbRangingCallback = null; val a7: PreciseEstimateInfo = null; val a8: DlTdoaMeasurement = null; val a9: MotionState = null; val a10: ranging = null; val a11: distance = null; val a12: angle = null; val a13: azimuth = null; val a14: elevation = null; val a15: confidence = null; val a16: uwb = null; val a17: UWB = null; val a18: android = null; val a19: androidx = null; val a20: sessionId = null; val a21: channel = null; val a22: address = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun uwb402JsSwiftGroovyObjc() {
        // v0.1.402 uwb audit: JS window dyes as before and UwbManager stays plain, Swift NISession stays plain, Groovy RangingSession dyes, ObjC NISession stays plain.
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
            keywords("const a0 = UwbManager; const a1 = RangingSession; const a2 = CONFIG_UNICAST_DS_TWR; const a3 = ranging; const a4 = uwb; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = UwbManager; const a1 = RangingSession; const a2 = CONFIG_UNICAST_DS_TWR; const a3 = ranging; const a4 = uwb; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = UwbManager; const a1 = RangingSession; const a2 = CONFIG_UNICAST_DS_TWR; const a3 = ranging; const a4 = uwb; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = UwbManager; const a1 = RangingSession; const a2 = CONFIG_UNICAST_DS_TWR; const a3 = ranging; const a4 = uwb; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: UwbManager = x; let a1: RangingSession = x; let a2: CONFIG_UNICAST_DS_TWR = x; let a3: ranging = x; let a4: uwb = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: UwbManager = x; let a1: RangingSession = x; let a2: CONFIG_UNICAST_DS_TWR = x; let a3: ranging = x; let a4: uwb = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: UwbManager = x; let a1: RangingSession = x; let a2: CONFIG_UNICAST_DS_TWR = x; let a3: ranging = x; let a4: uwb = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: UwbManager = x; let a1: RangingSession = x; let a2: CONFIG_UNICAST_DS_TWR = x; let a3: ranging = x; let a4: uwb = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "PHPickerViewController", "var", "var", "let", "true"),
            keywords("var a0: NISession = x; var a1: NINearbyObject = x; var a2: NIConfiguration = x; var a3: NIDiscoveryToken = x; var a4: NINearbyPeerConfiguration = x; var a5: NINearbyAccessoryConfiguration = x; var a6: UwbManager = x; var a7: PHPickerViewController = x; var a8: ranging = x; var a9: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: NISession = x; var a1: NINearbyObject = x; var a2: NIConfiguration = x; var a3: NIDiscoveryToken = x; var a4: NINearbyPeerConfiguration = x; var a5: NINearbyAccessoryConfiguration = x; var a6: UwbManager = x; var a7: PHPickerViewController = x; var a8: ranging = x; var a9: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "PHPickerViewController", "var", "var", "let", "true"),
            keywords("var a0: NISession = x; var a1: NINearbyObject = x; var a2: NIConfiguration = x; var a3: NIDiscoveryToken = x; var a4: NINearbyPeerConfiguration = x; var a5: NINearbyAccessoryConfiguration = x; var a6: UwbManager = x; var a7: PHPickerViewController = x; var a8: ranging = x; var a9: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: NISession = x; var a1: NINearbyObject = x; var a2: NIConfiguration = x; var a3: NIDiscoveryToken = x; var a4: NINearbyPeerConfiguration = x; var a5: NINearbyAccessoryConfiguration = x; var a6: UwbManager = x; var a7: PHPickerViewController = x; var a8: ranging = x; var a9: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("RangingResult", "null", "WifiRttManager", "null", "RangingRequest", "null", "PackageManager", "null", "BluetoothGatt", "null", "hasSystemFeature", "null", "isAvailable", "null", "null", "UwbManager", "null", "RangingSession", "null", "RangingParameters", "null", "RangingPosition", "null", "RangingMeasurement", "null", "RangingResultPosition", "null", "RangingResultPeerDisconnected", "null", "RangingResultFailure", "null", "RangingResultInitialized", "null", "RangingCapabilities", "null", "RangingControleeParameters", "null", "UwbAddress", "null", "UwbComplexChannel", "null", "UwbDevice", "null", "UwbRangeDataNtfConfig", "null", "UwbClientSessionScope", "null", "UwbControleeSessionScope", "null", "UwbControllerSessionScope", "null", "UwbAvailabilityCallback", "null", "SensorFusionParameters", "null", "SensorFusionResult", "null", "UwbRangingParams", "null", "RangingManager", "null", "RangingDevice", "null", "RangingData", "null", "RangingPreference", "null", "RangingConfig", "null", "SessionConfig", "null", "SensorFusionParams", "null", "DataNotificationConfig", "null", "OobInitiatorRangingConfig", "null", "RawInitiatorRangingConfig", "null", "UwbRangingCapabilities", "null", "AdapterStateCallback", "null", "RangingCapabilitiesCallback", "null", "UwbRangingParameters", "null", "RangingSessionCallback", "null", "UwbAvailabilityObserver", "null", "UwbStatusCodes", "null", "controllerSessionScope", "null", "controleeSessionScope", "null", "clientSessionScope", "null", "prepareSession", "null", "localAddress", "null", "uwbComplexChannel", "null", "getLocalAddress", "null", "getRangingCapabilities", "null", "reconfigureRangeDataNtf", "null", "createForAddress", "null", "createRangingSession", "null", "registerCapabilitiesCallback", "null", "unregisterCapabilitiesCallback", "null", "registerAdapterStateCallback", "null", "unregisterAdapterStateCallback", "null", "openRangingSession", "null", "getSpecificationInfo", "null", "startRanging", "null", "stopRanging", "null", "rangingResultsFlowable", "null", "CONFIG_UNICAST_DS_TWR", "null", "CONFIG_MULTICAST_DS_TWR", "null", "CONFIG_PROVISIONED_UNICAST_DS_TWR", "null", "CONFIG_PROVISIONED_MULTICAST_DS_TWR", "null", "CONFIG_PROVISIONED_INDIVIDUAL_MULTICAST_DS_TWR", "null", "CONFIG_PROVISIONED_UNICAST_DS_TWR_VERY_FAST", "null", "RANGING_UPDATE_RATE_AUTOMATIC", "null", "RANGING_UPDATE_RATE_FREQUENT", "null", "RANGING_UPDATE_RATE_INFREQUENT", "null", "SESSION_ID_UNSET", "null", "SUB_SESSION_UNDEFINED", "null", "FEATURE_UWB", "null", "UWB_RANGING", "null", "UWB_SERVICE", "null", "DEVICE_ROLE_INITIATOR", "null", "DEVICE_ROLE_RESPONDER", "null", "RANGING_SESSION_OOB", "null", "RANGING_SESSION_RAW", "null", "uwbConfigType", "null", "sessionKeyInfo", "null", "subSessionKeyInfo", "null", "complexChannel", "null", "peerDevices", "null", "updateRateType", "null", "uwbRangeDataNtfConfig", "null", "slotDurationMillis", "null", "isAoaDisabled", "null", "preambleIndex", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("RangingResult a0 = null; WifiRttManager a1 = null; RangingRequest a2 = null; PackageManager a3 = null; BluetoothGatt a4 = null; hasSystemFeature a5 = null; isAvailable a6 = null; createInstance a7 = null; UwbManager a8 = null; RangingSession a9 = null; RangingParameters a10 = null; RangingPosition a11 = null; RangingMeasurement a12 = null; RangingResultPosition a13 = null; RangingResultPeerDisconnected a14 = null; RangingResultFailure a15 = null; RangingResultInitialized a16 = null; RangingCapabilities a17 = null; RangingControleeParameters a18 = null; UwbAddress a19 = null; UwbComplexChannel a20 = null; UwbDevice a21 = null; UwbRangeDataNtfConfig a22 = null; UwbClientSessionScope a23 = null; UwbControleeSessionScope a24 = null; UwbControllerSessionScope a25 = null; UwbAvailabilityCallback a26 = null; SensorFusionParameters a27 = null; SensorFusionResult a28 = null; UwbRangingParams a29 = null; RangingManager a30 = null; RangingDevice a31 = null; RangingData a32 = null; RangingPreference a33 = null; RangingConfig a34 = null; SessionConfig a35 = null; SensorFusionParams a36 = null; DataNotificationConfig a37 = null; OobInitiatorRangingConfig a38 = null; RawInitiatorRangingConfig a39 = null; UwbRangingCapabilities a40 = null; AdapterStateCallback a41 = null; RangingCapabilitiesCallback a42 = null; UwbRangingParameters a43 = null; RangingSessionCallback a44 = null; UwbAvailabilityObserver a45 = null; UwbStatusCodes a46 = null; controllerSessionScope a47 = null; controleeSessionScope a48 = null; clientSessionScope a49 = null; prepareSession a50 = null; localAddress a51 = null; uwbComplexChannel a52 = null; getLocalAddress a53 = null; getRangingCapabilities a54 = null; reconfigureRangeDataNtf a55 = null; createForAddress a56 = null; createRangingSession a57 = null; registerCapabilitiesCallback a58 = null; unregisterCapabilitiesCallback a59 = null; registerAdapterStateCallback a60 = null; unregisterAdapterStateCallback a61 = null; openRangingSession a62 = null; getSpecificationInfo a63 = null; startRanging a64 = null; stopRanging a65 = null; rangingResultsFlowable a66 = null; CONFIG_UNICAST_DS_TWR a67 = null; CONFIG_MULTICAST_DS_TWR a68 = null; CONFIG_PROVISIONED_UNICAST_DS_TWR a69 = null; CONFIG_PROVISIONED_MULTICAST_DS_TWR a70 = null; CONFIG_PROVISIONED_INDIVIDUAL_MULTICAST_DS_TWR a71 = null; CONFIG_PROVISIONED_UNICAST_DS_TWR_VERY_FAST a72 = null; RANGING_UPDATE_RATE_AUTOMATIC a73 = null; RANGING_UPDATE_RATE_FREQUENT a74 = null; RANGING_UPDATE_RATE_INFREQUENT a75 = null; SESSION_ID_UNSET a76 = null; SUB_SESSION_UNDEFINED a77 = null; FEATURE_UWB a78 = null; UWB_RANGING a79 = null; UWB_SERVICE a80 = null; DEVICE_ROLE_INITIATOR a81 = null; DEVICE_ROLE_RESPONDER a82 = null; RANGING_SESSION_OOB a83 = null; RANGING_SESSION_RAW a84 = null; uwbConfigType a85 = null; sessionKeyInfo a86 = null; subSessionKeyInfo a87 = null; complexChannel a88 = null; peerDevices a89 = null; updateRateType a90 = null; uwbRangeDataNtfConfig a91 = null; slotDurationMillis a92 = null; isAoaDisabled a93 = null; preambleIndex a94 = null; ranging a95 = null; distance a96 = null; angle a97 = null; azimuth a98 = null; elevation a99 = null; confidence a100 = null; uwb a101 = null; UWB a102 = null; android a103 = null; androidx a104 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("RangingResult a0 = null; WifiRttManager a1 = null; RangingRequest a2 = null; PackageManager a3 = null; BluetoothGatt a4 = null; hasSystemFeature a5 = null; isAvailable a6 = null; createInstance a7 = null; UwbManager a8 = null; RangingSession a9 = null; RangingParameters a10 = null; RangingPosition a11 = null; RangingMeasurement a12 = null; RangingResultPosition a13 = null; RangingResultPeerDisconnected a14 = null; RangingResultFailure a15 = null; RangingResultInitialized a16 = null; RangingCapabilities a17 = null; RangingControleeParameters a18 = null; UwbAddress a19 = null; UwbComplexChannel a20 = null; UwbDevice a21 = null; UwbRangeDataNtfConfig a22 = null; UwbClientSessionScope a23 = null; UwbControleeSessionScope a24 = null; UwbControllerSessionScope a25 = null; UwbAvailabilityCallback a26 = null; SensorFusionParameters a27 = null; SensorFusionResult a28 = null; UwbRangingParams a29 = null; RangingManager a30 = null; RangingDevice a31 = null; RangingData a32 = null; RangingPreference a33 = null; RangingConfig a34 = null; SessionConfig a35 = null; SensorFusionParams a36 = null; DataNotificationConfig a37 = null; OobInitiatorRangingConfig a38 = null; RawInitiatorRangingConfig a39 = null; UwbRangingCapabilities a40 = null; AdapterStateCallback a41 = null; RangingCapabilitiesCallback a42 = null; UwbRangingParameters a43 = null; RangingSessionCallback a44 = null; UwbAvailabilityObserver a45 = null; UwbStatusCodes a46 = null; controllerSessionScope a47 = null; controleeSessionScope a48 = null; clientSessionScope a49 = null; prepareSession a50 = null; localAddress a51 = null; uwbComplexChannel a52 = null; getLocalAddress a53 = null; getRangingCapabilities a54 = null; reconfigureRangeDataNtf a55 = null; createForAddress a56 = null; createRangingSession a57 = null; registerCapabilitiesCallback a58 = null; unregisterCapabilitiesCallback a59 = null; registerAdapterStateCallback a60 = null; unregisterAdapterStateCallback a61 = null; openRangingSession a62 = null; getSpecificationInfo a63 = null; startRanging a64 = null; stopRanging a65 = null; rangingResultsFlowable a66 = null; CONFIG_UNICAST_DS_TWR a67 = null; CONFIG_MULTICAST_DS_TWR a68 = null; CONFIG_PROVISIONED_UNICAST_DS_TWR a69 = null; CONFIG_PROVISIONED_MULTICAST_DS_TWR a70 = null; CONFIG_PROVISIONED_INDIVIDUAL_MULTICAST_DS_TWR a71 = null; CONFIG_PROVISIONED_UNICAST_DS_TWR_VERY_FAST a72 = null; RANGING_UPDATE_RATE_AUTOMATIC a73 = null; RANGING_UPDATE_RATE_FREQUENT a74 = null; RANGING_UPDATE_RATE_INFREQUENT a75 = null; SESSION_ID_UNSET a76 = null; SUB_SESSION_UNDEFINED a77 = null; FEATURE_UWB a78 = null; UWB_RANGING a79 = null; UWB_SERVICE a80 = null; DEVICE_ROLE_INITIATOR a81 = null; DEVICE_ROLE_RESPONDER a82 = null; RANGING_SESSION_OOB a83 = null; RANGING_SESSION_RAW a84 = null; uwbConfigType a85 = null; sessionKeyInfo a86 = null; subSessionKeyInfo a87 = null; complexChannel a88 = null; peerDevices a89 = null; updateRateType a90 = null; uwbRangeDataNtfConfig a91 = null; slotDurationMillis a92 = null; isAoaDisabled a93 = null; preambleIndex a94 = null; ranging a95 = null; distance a96 = null; angle a97 = null; azimuth a98 = null; elevation a99 = null; confidence a100 = null; uwb a101 = null; UWB a102 = null; android a103 = null; androidx a104 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "sessionId", "null", "null", "null", "def", "true"),
            keywords("createControllerSessionScope a0 = null; createControleeSessionScope a1 = null; isUwbEnabled a2 = null; setUwbEnabled a3 = null; ExperimentalUwbApi a4 = null; FEATURE_UWB_RANGING a5 = null; UwbRangingCallback a6 = null; PreciseEstimateInfo a7 = null; DlTdoaMeasurement a8 = null; MotionState a9 = null; ranging a10 = null; distance a11 = null; angle a12 = null; azimuth a13 = null; elevation a14 = null; confidence a15 = null; uwb a16 = null; UWB a17 = null; android a18 = null; androidx a19 = null; sessionId a20 = null; channel a21 = null; address a22 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("createControllerSessionScope a0 = null; createControleeSessionScope a1 = null; isUwbEnabled a2 = null; setUwbEnabled a3 = null; ExperimentalUwbApi a4 = null; FEATURE_UWB_RANGING a5 = null; UwbRangingCallback a6 = null; PreciseEstimateInfo a7 = null; DlTdoaMeasurement a8 = null; MotionState a9 = null; ranging a10 = null; distance a11 = null; angle a12 = null; azimuth a13 = null; elevation a14 = null; confidence a15 = null; uwb a16 = null; UWB a17 = null; android a18 = null; androidx a19 = null; sessionId a20 = null; channel a21 = null; address a22 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NISession *a0 = nil; NINearbyObject *a1 = nil; NIConfiguration *a2 = nil; UwbManager *a3 = nil; PHPickerViewController *a4 = nil; ranging *a5 = nil; foundation *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NISession *a0 = nil; NINearbyObject *a1 = nil; NIConfiguration *a2 = nil; UwbManager *a3 = nil; PHPickerViewController *a4 = nil; ranging *a5 = nil; foundation *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NISession *a0 = nil; NINearbyObject *a1 = nil; NIConfiguration *a2 = nil; UwbManager *a3 = nil; PHPickerViewController *a4 = nil; ranging *a5 = nil; foundation *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NISession *a0 = nil; NINearbyObject *a1 = nil; NIConfiguration *a2 = nil; UwbManager *a3 = nil; PHPickerViewController *a4 = nil; ranging *a5 = nil; foundation *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun uwb402DartCsHtmlPythonConfirm() {
        // v0.1.402 uwb audit: Dart ImagePicker dyes as before and UwbManager stays plain, C# FileOpenPicker dyes as before; HTML data-uwb and uwb dye as before, Python UwbManager stays plain and Tk dyes as before.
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
            keywords("var a0: UwbManager = x; var a1: RangingSession = x; var a2: startRanging = x; var a3: ImagePicker = x; var a4: ranging = x; var a5: uwb = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UwbManager = x; var a1: RangingSession = x; var a2: startRanging = x; var a3: ImagePicker = x; var a4: ranging = x; var a5: uwb = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: UwbManager = x; var a1: RangingSession = x; var a2: startRanging = x; var a3: ImagePicker = x; var a4: ranging = x; var a5: uwb = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UwbManager = x; var a1: RangingSession = x; var a2: startRanging = x; var a3: ImagePicker = x; var a4: ranging = x; var a5: uwb = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("UwbManager a0 = null; RangingSession a1 = null; UwbRanging a2 = null; FileOpenPicker a3 = null; ranging a4 = null; uwb a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("UwbManager a0 = null; RangingSession a1 = null; UwbRanging a2 = null; FileOpenPicker a3 = null; ranging a4 = null; uwb a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("UwbManager a0 = null; RangingSession a1 = null; UwbRanging a2 = null; FileOpenPicker a3 = null; ranging a4 = null; uwb a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("UwbManager a0 = null; RangingSession a1 = null; UwbRanging a2 = null; FileOpenPicker a3 = null; ranging a4 = null; uwb a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-uwb", "uwb", "</div", "<script", "</script"),
            keywords("<div data-uwb=\"ranging\" uwb=\"x\"></div><script>const a = uwb;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"ranging\"", "\"x\""),
            strings("<div data-uwb=\"ranging\" uwb=\"x\"></div><script>const a = uwb;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-uwb", "uwb", "</div", "<script", "</script"),
            keywords("<div data-uwb=\"ranging\" uwb=\"x\"></div><script>const a = uwb;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"ranging\"", "\"x\""),
            strings("<div data-uwb=\"ranging\" uwb=\"x\"></div><script>const a = uwb;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = UwbManager\nb = RangingSession\nc = ranging\nd = uwb\ne = CONFIG_UNICAST_DS_TWR\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = UwbManager\nb = RangingSession\nc = ranging\nd = uwb\ne = CONFIG_UNICAST_DS_TWR\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = UwbManager\nb = RangingSession\nc = ranging\nd = uwb\ne = CONFIG_UNICAST_DS_TWR\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = UwbManager\nb = RangingSession\nc = ranging\nd = uwb\ne = CONFIG_UNICAST_DS_TWR\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: UwbScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: UwbScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 402\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 402\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 402\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 402\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = UwbScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = UwbScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 402; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 402; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 402\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 402\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 402\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 402\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 402; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 402; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 402; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 402; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: UwbScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: UwbScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 402\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 402\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 402\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 402\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = UwbScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = UwbScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 402; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 402; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 402\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 402\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 402\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 402\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 402; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 402; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 402; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 402; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("UwbScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("UwbScreen true", SyntaxLanguage.PLAIN)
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
            keywords("UwbScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("UwbScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
