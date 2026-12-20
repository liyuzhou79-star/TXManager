package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageWifiAwareTest: wifiaware audit tests
 * in v0.1.403 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageWifiAwareTest {

    @Test
    fun wifiaware403KotlinJavaScala() {
        // v0.1.403 wifiaware audit: Kotlin PublishConfig and ACTION_WIFI_AWARE_STATE_CHANGED, Java DiscoverySession, Scala PublishConfig, WifiAwareManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "WifiAwareManager", "val", "WifiAwareSession", "val", "PublishDiscoverySession", "val", "SubscribeDiscoverySession", "val", "PeerHandle", "val", "WifiManager", "val", "WifiP2pManager", "val", "isAvailable", "val", "sendMessage", "val", "TRANSPORT_WIFI_AWARE", "val", "onMessageReceived", "val", "getServiceName", "val", "PublishConfig", "val", "SubscribeConfig", "val", "DiscoverySession", "val", "DiscoverySessionCallback", "val", "AttachCallback", "val", "IdentityChangedListener", "val", "WifiAwareNetworkSpecifier", "val", "AwareResources", "val", "onAttached", "val", "onAttachFailed", "val", "onIdentityChanged", "val", "onPublishStarted", "val", "onSubscribeStarted", "val", "onSessionConfigFailed", "val", "onSessionConfigUpdated", "val", "onSessionTerminated", "val", "onMessageSendFailed", "val", "onMessageSendSucceeded", "val", "onServiceDiscovered", "val", "onServiceDiscoveredWithinRange", "val", "onServiceLost", "val", "updatePublish", "val", "updateSubscribe", "val", "createNetworkSpecifierOpen", "val", "createNetworkSpecifierPassphrase", "val", "getAvailableAwareResources", "val", "getCharacteristics", "val", "isDeviceAttached", "val", "isInstantCommunicationModeEnabled", "val", "setInstantCommunicationModeEnabled", "val", "setServiceName", "val", "setServiceSpecificInfo", "val", "setMatchFilter", "val", "setRangingEnabled", "val", "setTerminateNotificationEnabled", "val", "setMinDistanceMm", "val", "setMaxDistanceMm", "val", "setPskPassphrase", "val", "setTransportProtocol", "val", "setChannelFrequencyInMhz", "val", "getServiceSpecificInfo", "val", "getMatchFilter", "val", "getMinDistanceMm", "val", "getMaxDistanceMm", "val", "createTxtRecordMap", "val", "createTxtRecordTlvBuffer", "val", "initiatePairingRequest", "val", "acceptPairingRequest", "val", "getPairedDevices", "val", "removePairedDevice", "val", "resetPairedDevices", "val", "setOpportunisticModeEnabled", "val", "isOpportunisticModeEnabled", "val", "isSetChannelOnDataPathSupported", "val", "getMaxServiceNameLength", "val", "getMaxServiceSpecificInfoLength", "val", "getMaxMatchFilterLength", "val", "getSupportedCipherSuites", "val", "ACTION_WIFI_AWARE_STATE_CHANGED", "val", "ACTION_WIFI_AWARE_RESOURCE_CHANGED", "val", "EXTRA_AWARE_RESOURCES", "val", "WIFI_AWARE_DATA_PATH_ROLE_INITIATOR", "val", "WIFI_AWARE_DATA_PATH_ROLE_RESPONDER", "val", "WIFI_AWARE_DISCOVERY_LOST_REASON_PEER_NOT_VISIBLE", "val", "WIFI_AWARE_DISCOVERY_LOST_REASON_UNKNOWN", "val", "FEATURE_WIFI_AWARE", "val", "WIFI_AWARE_SERVICE", "val", "PUBLISH_TYPE_UNSOLICITED", "val", "PUBLISH_TYPE_SOLICITED", "val", "SUBSCRIBE_TYPE_PASSIVE", "val", "SUBSCRIBE_TYPE_ACTIVE", "val", "serviceName", "val", "serviceSpecificInfo", "val", "matchFilter", "val", "rangingEnabled", "val", "terminateNotificationEnabled", "val", "minDistanceMm", "val", "maxDistanceMm", "val", "instantCommunicationModeEnabled", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: WifiAwareManager = x; val a1: WifiAwareSession = x; val a2: PublishDiscoverySession = x; val a3: SubscribeDiscoverySession = x; val a4: PeerHandle = x; val a5: WifiManager = x; val a6: WifiP2pManager = x; val a7: isAvailable = x; val a8: sendMessage = x; val a9: TRANSPORT_WIFI_AWARE = x; val a10: onMessageReceived = x; val a11: getServiceName = x; val a12: PublishConfig = x; val a13: SubscribeConfig = x; val a14: DiscoverySession = x; val a15: DiscoverySessionCallback = x; val a16: AttachCallback = x; val a17: IdentityChangedListener = x; val a18: WifiAwareNetworkSpecifier = x; val a19: AwareResources = x; val a20: onAttached = x; val a21: onAttachFailed = x; val a22: onIdentityChanged = x; val a23: onPublishStarted = x; val a24: onSubscribeStarted = x; val a25: onSessionConfigFailed = x; val a26: onSessionConfigUpdated = x; val a27: onSessionTerminated = x; val a28: onMessageSendFailed = x; val a29: onMessageSendSucceeded = x; val a30: onServiceDiscovered = x; val a31: onServiceDiscoveredWithinRange = x; val a32: onServiceLost = x; val a33: updatePublish = x; val a34: updateSubscribe = x; val a35: createNetworkSpecifierOpen = x; val a36: createNetworkSpecifierPassphrase = x; val a37: getAvailableAwareResources = x; val a38: getCharacteristics = x; val a39: isDeviceAttached = x; val a40: isInstantCommunicationModeEnabled = x; val a41: setInstantCommunicationModeEnabled = x; val a42: setServiceName = x; val a43: setServiceSpecificInfo = x; val a44: setMatchFilter = x; val a45: setRangingEnabled = x; val a46: setTerminateNotificationEnabled = x; val a47: setMinDistanceMm = x; val a48: setMaxDistanceMm = x; val a49: setPskPassphrase = x; val a50: setTransportProtocol = x; val a51: setChannelFrequencyInMhz = x; val a52: getServiceSpecificInfo = x; val a53: getMatchFilter = x; val a54: getMinDistanceMm = x; val a55: getMaxDistanceMm = x; val a56: createTxtRecordMap = x; val a57: createTxtRecordTlvBuffer = x; val a58: initiatePairingRequest = x; val a59: acceptPairingRequest = x; val a60: getPairedDevices = x; val a61: removePairedDevice = x; val a62: resetPairedDevices = x; val a63: setOpportunisticModeEnabled = x; val a64: isOpportunisticModeEnabled = x; val a65: isSetChannelOnDataPathSupported = x; val a66: getMaxServiceNameLength = x; val a67: getMaxServiceSpecificInfoLength = x; val a68: getMaxMatchFilterLength = x; val a69: getSupportedCipherSuites = x; val a70: ACTION_WIFI_AWARE_STATE_CHANGED = x; val a71: ACTION_WIFI_AWARE_RESOURCE_CHANGED = x; val a72: EXTRA_AWARE_RESOURCES = x; val a73: WIFI_AWARE_DATA_PATH_ROLE_INITIATOR = x; val a74: WIFI_AWARE_DATA_PATH_ROLE_RESPONDER = x; val a75: WIFI_AWARE_DISCOVERY_LOST_REASON_PEER_NOT_VISIBLE = x; val a76: WIFI_AWARE_DISCOVERY_LOST_REASON_UNKNOWN = x; val a77: FEATURE_WIFI_AWARE = x; val a78: WIFI_AWARE_SERVICE = x; val a79: PUBLISH_TYPE_UNSOLICITED = x; val a80: PUBLISH_TYPE_SOLICITED = x; val a81: SUBSCRIBE_TYPE_PASSIVE = x; val a82: SUBSCRIBE_TYPE_ACTIVE = x; val a83: serviceName = x; val a84: serviceSpecificInfo = x; val a85: matchFilter = x; val a86: rangingEnabled = x; val a87: terminateNotificationEnabled = x; val a88: minDistanceMm = x; val a89: maxDistanceMm = x; val a90: instantCommunicationModeEnabled = x; val a91: publish = x; val a92: subscribe = x; val a93: discovery = x; val a94: aware = x; val a95: nan = x; val a96: wifi = x; val a97: android = x; val a98: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WifiAwareManager = x; val a1: WifiAwareSession = x; val a2: PublishDiscoverySession = x; val a3: SubscribeDiscoverySession = x; val a4: PeerHandle = x; val a5: WifiManager = x; val a6: WifiP2pManager = x; val a7: isAvailable = x; val a8: sendMessage = x; val a9: TRANSPORT_WIFI_AWARE = x; val a10: onMessageReceived = x; val a11: getServiceName = x; val a12: PublishConfig = x; val a13: SubscribeConfig = x; val a14: DiscoverySession = x; val a15: DiscoverySessionCallback = x; val a16: AttachCallback = x; val a17: IdentityChangedListener = x; val a18: WifiAwareNetworkSpecifier = x; val a19: AwareResources = x; val a20: onAttached = x; val a21: onAttachFailed = x; val a22: onIdentityChanged = x; val a23: onPublishStarted = x; val a24: onSubscribeStarted = x; val a25: onSessionConfigFailed = x; val a26: onSessionConfigUpdated = x; val a27: onSessionTerminated = x; val a28: onMessageSendFailed = x; val a29: onMessageSendSucceeded = x; val a30: onServiceDiscovered = x; val a31: onServiceDiscoveredWithinRange = x; val a32: onServiceLost = x; val a33: updatePublish = x; val a34: updateSubscribe = x; val a35: createNetworkSpecifierOpen = x; val a36: createNetworkSpecifierPassphrase = x; val a37: getAvailableAwareResources = x; val a38: getCharacteristics = x; val a39: isDeviceAttached = x; val a40: isInstantCommunicationModeEnabled = x; val a41: setInstantCommunicationModeEnabled = x; val a42: setServiceName = x; val a43: setServiceSpecificInfo = x; val a44: setMatchFilter = x; val a45: setRangingEnabled = x; val a46: setTerminateNotificationEnabled = x; val a47: setMinDistanceMm = x; val a48: setMaxDistanceMm = x; val a49: setPskPassphrase = x; val a50: setTransportProtocol = x; val a51: setChannelFrequencyInMhz = x; val a52: getServiceSpecificInfo = x; val a53: getMatchFilter = x; val a54: getMinDistanceMm = x; val a55: getMaxDistanceMm = x; val a56: createTxtRecordMap = x; val a57: createTxtRecordTlvBuffer = x; val a58: initiatePairingRequest = x; val a59: acceptPairingRequest = x; val a60: getPairedDevices = x; val a61: removePairedDevice = x; val a62: resetPairedDevices = x; val a63: setOpportunisticModeEnabled = x; val a64: isOpportunisticModeEnabled = x; val a65: isSetChannelOnDataPathSupported = x; val a66: getMaxServiceNameLength = x; val a67: getMaxServiceSpecificInfoLength = x; val a68: getMaxMatchFilterLength = x; val a69: getSupportedCipherSuites = x; val a70: ACTION_WIFI_AWARE_STATE_CHANGED = x; val a71: ACTION_WIFI_AWARE_RESOURCE_CHANGED = x; val a72: EXTRA_AWARE_RESOURCES = x; val a73: WIFI_AWARE_DATA_PATH_ROLE_INITIATOR = x; val a74: WIFI_AWARE_DATA_PATH_ROLE_RESPONDER = x; val a75: WIFI_AWARE_DISCOVERY_LOST_REASON_PEER_NOT_VISIBLE = x; val a76: WIFI_AWARE_DISCOVERY_LOST_REASON_UNKNOWN = x; val a77: FEATURE_WIFI_AWARE = x; val a78: WIFI_AWARE_SERVICE = x; val a79: PUBLISH_TYPE_UNSOLICITED = x; val a80: PUBLISH_TYPE_SOLICITED = x; val a81: SUBSCRIBE_TYPE_PASSIVE = x; val a82: SUBSCRIBE_TYPE_ACTIVE = x; val a83: serviceName = x; val a84: serviceSpecificInfo = x; val a85: matchFilter = x; val a86: rangingEnabled = x; val a87: terminateNotificationEnabled = x; val a88: minDistanceMm = x; val a89: maxDistanceMm = x; val a90: instantCommunicationModeEnabled = x; val a91: publish = x; val a92: subscribe = x; val a93: discovery = x; val a94: aware = x; val a95: nan = x; val a96: wifi = x; val a97: android = x; val a98: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: Characteristics = x; val a1: AwarePairingConfig = x; val a2: DataPathSecurityConfig = x; val a3: getAvailablePublishSessionsCount = x; val a4: getAvailableSubscribeSessionsCount = x; val a5: getAvailableDataPathsCount = x; val a6: WIFI_AWARE_CIPHER_SUITE_NCS_SK_128 = x; val a7: setDataPathSecurityConfig = x; val a8: setPmk = x; val a9: getPskPassphrase = x; val a10: publish = x; val a11: subscribe = x; val a12: attach = x; val a13: discovery = x; val a14: aware = x; val a15: nan = x; val a16: wifi = x; val a17: android = x; val a18: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: Characteristics = x; val a1: AwarePairingConfig = x; val a2: DataPathSecurityConfig = x; val a3: getAvailablePublishSessionsCount = x; val a4: getAvailableSubscribeSessionsCount = x; val a5: getAvailableDataPathsCount = x; val a6: WIFI_AWARE_CIPHER_SUITE_NCS_SK_128 = x; val a7: setDataPathSecurityConfig = x; val a8: setPmk = x; val a9: getPskPassphrase = x; val a10: publish = x; val a11: subscribe = x; val a12: attach = x; val a13: discovery = x; val a14: aware = x; val a15: nan = x; val a16: wifi = x; val a17: android = x; val a18: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("WifiAwareManager", "null", "WifiAwareSession", "null", "PublishDiscoverySession", "null", "SubscribeDiscoverySession", "null", "PeerHandle", "null", "WifiManager", "null", "WifiP2pManager", "null", "isAvailable", "null", "sendMessage", "null", "TRANSPORT_WIFI_AWARE", "null", "onMessageReceived", "null", "getServiceName", "null", "PublishConfig", "null", "SubscribeConfig", "null", "DiscoverySession", "null", "DiscoverySessionCallback", "null", "AttachCallback", "null", "IdentityChangedListener", "null", "WifiAwareNetworkSpecifier", "null", "AwareResources", "null", "onAttached", "null", "onAttachFailed", "null", "onIdentityChanged", "null", "onPublishStarted", "null", "onSubscribeStarted", "null", "onSessionConfigFailed", "null", "onSessionConfigUpdated", "null", "onSessionTerminated", "null", "onMessageSendFailed", "null", "onMessageSendSucceeded", "null", "onServiceDiscovered", "null", "onServiceDiscoveredWithinRange", "null", "onServiceLost", "null", "updatePublish", "null", "updateSubscribe", "null", "createNetworkSpecifierOpen", "null", "createNetworkSpecifierPassphrase", "null", "getAvailableAwareResources", "null", "getCharacteristics", "null", "isDeviceAttached", "null", "isInstantCommunicationModeEnabled", "null", "setInstantCommunicationModeEnabled", "null", "setServiceName", "null", "setServiceSpecificInfo", "null", "setMatchFilter", "null", "setRangingEnabled", "null", "setTerminateNotificationEnabled", "null", "setMinDistanceMm", "null", "setMaxDistanceMm", "null", "setPskPassphrase", "null", "setTransportProtocol", "null", "setChannelFrequencyInMhz", "null", "getServiceSpecificInfo", "null", "getMatchFilter", "null", "getMinDistanceMm", "null", "getMaxDistanceMm", "null", "createTxtRecordMap", "null", "createTxtRecordTlvBuffer", "null", "initiatePairingRequest", "null", "acceptPairingRequest", "null", "getPairedDevices", "null", "removePairedDevice", "null", "resetPairedDevices", "null", "setOpportunisticModeEnabled", "null", "isOpportunisticModeEnabled", "null", "isSetChannelOnDataPathSupported", "null", "getMaxServiceNameLength", "null", "getMaxServiceSpecificInfoLength", "null", "getMaxMatchFilterLength", "null", "getSupportedCipherSuites", "null", "ACTION_WIFI_AWARE_STATE_CHANGED", "null", "ACTION_WIFI_AWARE_RESOURCE_CHANGED", "null", "EXTRA_AWARE_RESOURCES", "null", "WIFI_AWARE_DATA_PATH_ROLE_INITIATOR", "null", "WIFI_AWARE_DATA_PATH_ROLE_RESPONDER", "null", "WIFI_AWARE_DISCOVERY_LOST_REASON_PEER_NOT_VISIBLE", "null", "WIFI_AWARE_DISCOVERY_LOST_REASON_UNKNOWN", "null", "FEATURE_WIFI_AWARE", "null", "WIFI_AWARE_SERVICE", "null", "PUBLISH_TYPE_UNSOLICITED", "null", "PUBLISH_TYPE_SOLICITED", "null", "SUBSCRIBE_TYPE_PASSIVE", "null", "SUBSCRIBE_TYPE_ACTIVE", "null", "serviceName", "null", "serviceSpecificInfo", "null", "matchFilter", "null", "rangingEnabled", "null", "terminateNotificationEnabled", "null", "minDistanceMm", "null", "maxDistanceMm", "null", "instantCommunicationModeEnabled", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("WifiAwareManager a0 = null; WifiAwareSession a1 = null; PublishDiscoverySession a2 = null; SubscribeDiscoverySession a3 = null; PeerHandle a4 = null; WifiManager a5 = null; WifiP2pManager a6 = null; isAvailable a7 = null; sendMessage a8 = null; TRANSPORT_WIFI_AWARE a9 = null; onMessageReceived a10 = null; getServiceName a11 = null; PublishConfig a12 = null; SubscribeConfig a13 = null; DiscoverySession a14 = null; DiscoverySessionCallback a15 = null; AttachCallback a16 = null; IdentityChangedListener a17 = null; WifiAwareNetworkSpecifier a18 = null; AwareResources a19 = null; onAttached a20 = null; onAttachFailed a21 = null; onIdentityChanged a22 = null; onPublishStarted a23 = null; onSubscribeStarted a24 = null; onSessionConfigFailed a25 = null; onSessionConfigUpdated a26 = null; onSessionTerminated a27 = null; onMessageSendFailed a28 = null; onMessageSendSucceeded a29 = null; onServiceDiscovered a30 = null; onServiceDiscoveredWithinRange a31 = null; onServiceLost a32 = null; updatePublish a33 = null; updateSubscribe a34 = null; createNetworkSpecifierOpen a35 = null; createNetworkSpecifierPassphrase a36 = null; getAvailableAwareResources a37 = null; getCharacteristics a38 = null; isDeviceAttached a39 = null; isInstantCommunicationModeEnabled a40 = null; setInstantCommunicationModeEnabled a41 = null; setServiceName a42 = null; setServiceSpecificInfo a43 = null; setMatchFilter a44 = null; setRangingEnabled a45 = null; setTerminateNotificationEnabled a46 = null; setMinDistanceMm a47 = null; setMaxDistanceMm a48 = null; setPskPassphrase a49 = null; setTransportProtocol a50 = null; setChannelFrequencyInMhz a51 = null; getServiceSpecificInfo a52 = null; getMatchFilter a53 = null; getMinDistanceMm a54 = null; getMaxDistanceMm a55 = null; createTxtRecordMap a56 = null; createTxtRecordTlvBuffer a57 = null; initiatePairingRequest a58 = null; acceptPairingRequest a59 = null; getPairedDevices a60 = null; removePairedDevice a61 = null; resetPairedDevices a62 = null; setOpportunisticModeEnabled a63 = null; isOpportunisticModeEnabled a64 = null; isSetChannelOnDataPathSupported a65 = null; getMaxServiceNameLength a66 = null; getMaxServiceSpecificInfoLength a67 = null; getMaxMatchFilterLength a68 = null; getSupportedCipherSuites a69 = null; ACTION_WIFI_AWARE_STATE_CHANGED a70 = null; ACTION_WIFI_AWARE_RESOURCE_CHANGED a71 = null; EXTRA_AWARE_RESOURCES a72 = null; WIFI_AWARE_DATA_PATH_ROLE_INITIATOR a73 = null; WIFI_AWARE_DATA_PATH_ROLE_RESPONDER a74 = null; WIFI_AWARE_DISCOVERY_LOST_REASON_PEER_NOT_VISIBLE a75 = null; WIFI_AWARE_DISCOVERY_LOST_REASON_UNKNOWN a76 = null; FEATURE_WIFI_AWARE a77 = null; WIFI_AWARE_SERVICE a78 = null; PUBLISH_TYPE_UNSOLICITED a79 = null; PUBLISH_TYPE_SOLICITED a80 = null; SUBSCRIBE_TYPE_PASSIVE a81 = null; SUBSCRIBE_TYPE_ACTIVE a82 = null; serviceName a83 = null; serviceSpecificInfo a84 = null; matchFilter a85 = null; rangingEnabled a86 = null; terminateNotificationEnabled a87 = null; minDistanceMm a88 = null; maxDistanceMm a89 = null; instantCommunicationModeEnabled a90 = null; publish a91 = null; subscribe a92 = null; discovery a93 = null; aware a94 = null; nan a95 = null; wifi a96 = null; android a97 = null; androidx a98 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("WifiAwareManager a0 = null; WifiAwareSession a1 = null; PublishDiscoverySession a2 = null; SubscribeDiscoverySession a3 = null; PeerHandle a4 = null; WifiManager a5 = null; WifiP2pManager a6 = null; isAvailable a7 = null; sendMessage a8 = null; TRANSPORT_WIFI_AWARE a9 = null; onMessageReceived a10 = null; getServiceName a11 = null; PublishConfig a12 = null; SubscribeConfig a13 = null; DiscoverySession a14 = null; DiscoverySessionCallback a15 = null; AttachCallback a16 = null; IdentityChangedListener a17 = null; WifiAwareNetworkSpecifier a18 = null; AwareResources a19 = null; onAttached a20 = null; onAttachFailed a21 = null; onIdentityChanged a22 = null; onPublishStarted a23 = null; onSubscribeStarted a24 = null; onSessionConfigFailed a25 = null; onSessionConfigUpdated a26 = null; onSessionTerminated a27 = null; onMessageSendFailed a28 = null; onMessageSendSucceeded a29 = null; onServiceDiscovered a30 = null; onServiceDiscoveredWithinRange a31 = null; onServiceLost a32 = null; updatePublish a33 = null; updateSubscribe a34 = null; createNetworkSpecifierOpen a35 = null; createNetworkSpecifierPassphrase a36 = null; getAvailableAwareResources a37 = null; getCharacteristics a38 = null; isDeviceAttached a39 = null; isInstantCommunicationModeEnabled a40 = null; setInstantCommunicationModeEnabled a41 = null; setServiceName a42 = null; setServiceSpecificInfo a43 = null; setMatchFilter a44 = null; setRangingEnabled a45 = null; setTerminateNotificationEnabled a46 = null; setMinDistanceMm a47 = null; setMaxDistanceMm a48 = null; setPskPassphrase a49 = null; setTransportProtocol a50 = null; setChannelFrequencyInMhz a51 = null; getServiceSpecificInfo a52 = null; getMatchFilter a53 = null; getMinDistanceMm a54 = null; getMaxDistanceMm a55 = null; createTxtRecordMap a56 = null; createTxtRecordTlvBuffer a57 = null; initiatePairingRequest a58 = null; acceptPairingRequest a59 = null; getPairedDevices a60 = null; removePairedDevice a61 = null; resetPairedDevices a62 = null; setOpportunisticModeEnabled a63 = null; isOpportunisticModeEnabled a64 = null; isSetChannelOnDataPathSupported a65 = null; getMaxServiceNameLength a66 = null; getMaxServiceSpecificInfoLength a67 = null; getMaxMatchFilterLength a68 = null; getSupportedCipherSuites a69 = null; ACTION_WIFI_AWARE_STATE_CHANGED a70 = null; ACTION_WIFI_AWARE_RESOURCE_CHANGED a71 = null; EXTRA_AWARE_RESOURCES a72 = null; WIFI_AWARE_DATA_PATH_ROLE_INITIATOR a73 = null; WIFI_AWARE_DATA_PATH_ROLE_RESPONDER a74 = null; WIFI_AWARE_DISCOVERY_LOST_REASON_PEER_NOT_VISIBLE a75 = null; WIFI_AWARE_DISCOVERY_LOST_REASON_UNKNOWN a76 = null; FEATURE_WIFI_AWARE a77 = null; WIFI_AWARE_SERVICE a78 = null; PUBLISH_TYPE_UNSOLICITED a79 = null; PUBLISH_TYPE_SOLICITED a80 = null; SUBSCRIBE_TYPE_PASSIVE a81 = null; SUBSCRIBE_TYPE_ACTIVE a82 = null; serviceName a83 = null; serviceSpecificInfo a84 = null; matchFilter a85 = null; rangingEnabled a86 = null; terminateNotificationEnabled a87 = null; minDistanceMm a88 = null; maxDistanceMm a89 = null; instantCommunicationModeEnabled a90 = null; publish a91 = null; subscribe a92 = null; discovery a93 = null; aware a94 = null; nan a95 = null; wifi a96 = null; android a97 = null; androidx a98 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("Characteristics a0 = null; AwarePairingConfig a1 = null; DataPathSecurityConfig a2 = null; getAvailablePublishSessionsCount a3 = null; getAvailableSubscribeSessionsCount a4 = null; getAvailableDataPathsCount a5 = null; WIFI_AWARE_CIPHER_SUITE_NCS_SK_128 a6 = null; setDataPathSecurityConfig a7 = null; setPmk a8 = null; getPskPassphrase a9 = null; publish a10 = null; subscribe a11 = null; attach a12 = null; discovery a13 = null; aware a14 = null; nan a15 = null; wifi a16 = null; android a17 = null; androidx a18 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("Characteristics a0 = null; AwarePairingConfig a1 = null; DataPathSecurityConfig a2 = null; getAvailablePublishSessionsCount a3 = null; getAvailableSubscribeSessionsCount a4 = null; getAvailableDataPathsCount a5 = null; WIFI_AWARE_CIPHER_SUITE_NCS_SK_128 a6 = null; setDataPathSecurityConfig a7 = null; setPmk a8 = null; getPskPassphrase a9 = null; publish a10 = null; subscribe a11 = null; attach a12 = null; discovery a13 = null; aware a14 = null; nan a15 = null; wifi a16 = null; android a17 = null; androidx a18 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "WifiAwareManager", "null", "val", "WifiAwareSession", "null", "val", "PublishDiscoverySession", "null", "val", "SubscribeDiscoverySession", "null", "val", "PeerHandle", "null", "val", "WifiManager", "null", "val", "WifiP2pManager", "null", "val", "isAvailable", "null", "val", "sendMessage", "null", "val", "TRANSPORT_WIFI_AWARE", "null", "val", "onMessageReceived", "null", "val", "getServiceName", "null", "val", "PublishConfig", "null", "val", "SubscribeConfig", "null", "val", "DiscoverySession", "null", "val", "DiscoverySessionCallback", "null", "val", "AttachCallback", "null", "val", "IdentityChangedListener", "null", "val", "WifiAwareNetworkSpecifier", "null", "val", "AwareResources", "null", "val", "onAttached", "null", "val", "onAttachFailed", "null", "val", "onIdentityChanged", "null", "val", "onPublishStarted", "null", "val", "onSubscribeStarted", "null", "val", "onSessionConfigFailed", "null", "val", "onSessionConfigUpdated", "null", "val", "onSessionTerminated", "null", "val", "onMessageSendFailed", "null", "val", "onMessageSendSucceeded", "null", "val", "onServiceDiscovered", "null", "val", "onServiceDiscoveredWithinRange", "null", "val", "onServiceLost", "null", "val", "updatePublish", "null", "val", "updateSubscribe", "null", "val", "createNetworkSpecifierOpen", "null", "val", "createNetworkSpecifierPassphrase", "null", "val", "getAvailableAwareResources", "null", "val", "getCharacteristics", "null", "val", "isDeviceAttached", "null", "val", "isInstantCommunicationModeEnabled", "null", "val", "setInstantCommunicationModeEnabled", "null", "val", "setServiceName", "null", "val", "setServiceSpecificInfo", "null", "val", "setMatchFilter", "null", "val", "setRangingEnabled", "null", "val", "setTerminateNotificationEnabled", "null", "val", "setMinDistanceMm", "null", "val", "setMaxDistanceMm", "null", "val", "setPskPassphrase", "null", "val", "setTransportProtocol", "null", "val", "setChannelFrequencyInMhz", "null", "val", "getServiceSpecificInfo", "null", "val", "getMatchFilter", "null", "val", "getMinDistanceMm", "null", "val", "getMaxDistanceMm", "null", "val", "createTxtRecordMap", "null", "val", "createTxtRecordTlvBuffer", "null", "val", "initiatePairingRequest", "null", "val", "acceptPairingRequest", "null", "val", "getPairedDevices", "null", "val", "removePairedDevice", "null", "val", "resetPairedDevices", "null", "val", "setOpportunisticModeEnabled", "null", "val", "isOpportunisticModeEnabled", "null", "val", "isSetChannelOnDataPathSupported", "null", "val", "getMaxServiceNameLength", "null", "val", "getMaxServiceSpecificInfoLength", "null", "val", "getMaxMatchFilterLength", "null", "val", "getSupportedCipherSuites", "null", "val", "ACTION_WIFI_AWARE_STATE_CHANGED", "null", "val", "ACTION_WIFI_AWARE_RESOURCE_CHANGED", "null", "val", "EXTRA_AWARE_RESOURCES", "null", "val", "WIFI_AWARE_DATA_PATH_ROLE_INITIATOR", "null", "val", "WIFI_AWARE_DATA_PATH_ROLE_RESPONDER", "null", "val", "WIFI_AWARE_DISCOVERY_LOST_REASON_PEER_NOT_VISIBLE", "null", "val", "WIFI_AWARE_DISCOVERY_LOST_REASON_UNKNOWN", "null", "val", "FEATURE_WIFI_AWARE", "null", "val", "WIFI_AWARE_SERVICE", "null", "val", "PUBLISH_TYPE_UNSOLICITED", "null", "val", "PUBLISH_TYPE_SOLICITED", "null", "val", "SUBSCRIBE_TYPE_PASSIVE", "null", "val", "SUBSCRIBE_TYPE_ACTIVE", "null", "val", "serviceName", "null", "val", "serviceSpecificInfo", "null", "val", "matchFilter", "null", "val", "rangingEnabled", "null", "val", "terminateNotificationEnabled", "null", "val", "minDistanceMm", "null", "val", "maxDistanceMm", "null", "val", "instantCommunicationModeEnabled", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: WifiAwareManager = null; val a1: WifiAwareSession = null; val a2: PublishDiscoverySession = null; val a3: SubscribeDiscoverySession = null; val a4: PeerHandle = null; val a5: WifiManager = null; val a6: WifiP2pManager = null; val a7: isAvailable = null; val a8: sendMessage = null; val a9: TRANSPORT_WIFI_AWARE = null; val a10: onMessageReceived = null; val a11: getServiceName = null; val a12: PublishConfig = null; val a13: SubscribeConfig = null; val a14: DiscoverySession = null; val a15: DiscoverySessionCallback = null; val a16: AttachCallback = null; val a17: IdentityChangedListener = null; val a18: WifiAwareNetworkSpecifier = null; val a19: AwareResources = null; val a20: onAttached = null; val a21: onAttachFailed = null; val a22: onIdentityChanged = null; val a23: onPublishStarted = null; val a24: onSubscribeStarted = null; val a25: onSessionConfigFailed = null; val a26: onSessionConfigUpdated = null; val a27: onSessionTerminated = null; val a28: onMessageSendFailed = null; val a29: onMessageSendSucceeded = null; val a30: onServiceDiscovered = null; val a31: onServiceDiscoveredWithinRange = null; val a32: onServiceLost = null; val a33: updatePublish = null; val a34: updateSubscribe = null; val a35: createNetworkSpecifierOpen = null; val a36: createNetworkSpecifierPassphrase = null; val a37: getAvailableAwareResources = null; val a38: getCharacteristics = null; val a39: isDeviceAttached = null; val a40: isInstantCommunicationModeEnabled = null; val a41: setInstantCommunicationModeEnabled = null; val a42: setServiceName = null; val a43: setServiceSpecificInfo = null; val a44: setMatchFilter = null; val a45: setRangingEnabled = null; val a46: setTerminateNotificationEnabled = null; val a47: setMinDistanceMm = null; val a48: setMaxDistanceMm = null; val a49: setPskPassphrase = null; val a50: setTransportProtocol = null; val a51: setChannelFrequencyInMhz = null; val a52: getServiceSpecificInfo = null; val a53: getMatchFilter = null; val a54: getMinDistanceMm = null; val a55: getMaxDistanceMm = null; val a56: createTxtRecordMap = null; val a57: createTxtRecordTlvBuffer = null; val a58: initiatePairingRequest = null; val a59: acceptPairingRequest = null; val a60: getPairedDevices = null; val a61: removePairedDevice = null; val a62: resetPairedDevices = null; val a63: setOpportunisticModeEnabled = null; val a64: isOpportunisticModeEnabled = null; val a65: isSetChannelOnDataPathSupported = null; val a66: getMaxServiceNameLength = null; val a67: getMaxServiceSpecificInfoLength = null; val a68: getMaxMatchFilterLength = null; val a69: getSupportedCipherSuites = null; val a70: ACTION_WIFI_AWARE_STATE_CHANGED = null; val a71: ACTION_WIFI_AWARE_RESOURCE_CHANGED = null; val a72: EXTRA_AWARE_RESOURCES = null; val a73: WIFI_AWARE_DATA_PATH_ROLE_INITIATOR = null; val a74: WIFI_AWARE_DATA_PATH_ROLE_RESPONDER = null; val a75: WIFI_AWARE_DISCOVERY_LOST_REASON_PEER_NOT_VISIBLE = null; val a76: WIFI_AWARE_DISCOVERY_LOST_REASON_UNKNOWN = null; val a77: FEATURE_WIFI_AWARE = null; val a78: WIFI_AWARE_SERVICE = null; val a79: PUBLISH_TYPE_UNSOLICITED = null; val a80: PUBLISH_TYPE_SOLICITED = null; val a81: SUBSCRIBE_TYPE_PASSIVE = null; val a82: SUBSCRIBE_TYPE_ACTIVE = null; val a83: serviceName = null; val a84: serviceSpecificInfo = null; val a85: matchFilter = null; val a86: rangingEnabled = null; val a87: terminateNotificationEnabled = null; val a88: minDistanceMm = null; val a89: maxDistanceMm = null; val a90: instantCommunicationModeEnabled = null; val a91: publish = null; val a92: subscribe = null; val a93: discovery = null; val a94: aware = null; val a95: nan = null; val a96: wifi = null; val a97: android = null; val a98: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WifiAwareManager = null; val a1: WifiAwareSession = null; val a2: PublishDiscoverySession = null; val a3: SubscribeDiscoverySession = null; val a4: PeerHandle = null; val a5: WifiManager = null; val a6: WifiP2pManager = null; val a7: isAvailable = null; val a8: sendMessage = null; val a9: TRANSPORT_WIFI_AWARE = null; val a10: onMessageReceived = null; val a11: getServiceName = null; val a12: PublishConfig = null; val a13: SubscribeConfig = null; val a14: DiscoverySession = null; val a15: DiscoverySessionCallback = null; val a16: AttachCallback = null; val a17: IdentityChangedListener = null; val a18: WifiAwareNetworkSpecifier = null; val a19: AwareResources = null; val a20: onAttached = null; val a21: onAttachFailed = null; val a22: onIdentityChanged = null; val a23: onPublishStarted = null; val a24: onSubscribeStarted = null; val a25: onSessionConfigFailed = null; val a26: onSessionConfigUpdated = null; val a27: onSessionTerminated = null; val a28: onMessageSendFailed = null; val a29: onMessageSendSucceeded = null; val a30: onServiceDiscovered = null; val a31: onServiceDiscoveredWithinRange = null; val a32: onServiceLost = null; val a33: updatePublish = null; val a34: updateSubscribe = null; val a35: createNetworkSpecifierOpen = null; val a36: createNetworkSpecifierPassphrase = null; val a37: getAvailableAwareResources = null; val a38: getCharacteristics = null; val a39: isDeviceAttached = null; val a40: isInstantCommunicationModeEnabled = null; val a41: setInstantCommunicationModeEnabled = null; val a42: setServiceName = null; val a43: setServiceSpecificInfo = null; val a44: setMatchFilter = null; val a45: setRangingEnabled = null; val a46: setTerminateNotificationEnabled = null; val a47: setMinDistanceMm = null; val a48: setMaxDistanceMm = null; val a49: setPskPassphrase = null; val a50: setTransportProtocol = null; val a51: setChannelFrequencyInMhz = null; val a52: getServiceSpecificInfo = null; val a53: getMatchFilter = null; val a54: getMinDistanceMm = null; val a55: getMaxDistanceMm = null; val a56: createTxtRecordMap = null; val a57: createTxtRecordTlvBuffer = null; val a58: initiatePairingRequest = null; val a59: acceptPairingRequest = null; val a60: getPairedDevices = null; val a61: removePairedDevice = null; val a62: resetPairedDevices = null; val a63: setOpportunisticModeEnabled = null; val a64: isOpportunisticModeEnabled = null; val a65: isSetChannelOnDataPathSupported = null; val a66: getMaxServiceNameLength = null; val a67: getMaxServiceSpecificInfoLength = null; val a68: getMaxMatchFilterLength = null; val a69: getSupportedCipherSuites = null; val a70: ACTION_WIFI_AWARE_STATE_CHANGED = null; val a71: ACTION_WIFI_AWARE_RESOURCE_CHANGED = null; val a72: EXTRA_AWARE_RESOURCES = null; val a73: WIFI_AWARE_DATA_PATH_ROLE_INITIATOR = null; val a74: WIFI_AWARE_DATA_PATH_ROLE_RESPONDER = null; val a75: WIFI_AWARE_DISCOVERY_LOST_REASON_PEER_NOT_VISIBLE = null; val a76: WIFI_AWARE_DISCOVERY_LOST_REASON_UNKNOWN = null; val a77: FEATURE_WIFI_AWARE = null; val a78: WIFI_AWARE_SERVICE = null; val a79: PUBLISH_TYPE_UNSOLICITED = null; val a80: PUBLISH_TYPE_SOLICITED = null; val a81: SUBSCRIBE_TYPE_PASSIVE = null; val a82: SUBSCRIBE_TYPE_ACTIVE = null; val a83: serviceName = null; val a84: serviceSpecificInfo = null; val a85: matchFilter = null; val a86: rangingEnabled = null; val a87: terminateNotificationEnabled = null; val a88: minDistanceMm = null; val a89: maxDistanceMm = null; val a90: instantCommunicationModeEnabled = null; val a91: publish = null; val a92: subscribe = null; val a93: discovery = null; val a94: aware = null; val a95: nan = null; val a96: wifi = null; val a97: android = null; val a98: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: Characteristics = null; val a1: AwarePairingConfig = null; val a2: DataPathSecurityConfig = null; val a3: getAvailablePublishSessionsCount = null; val a4: getAvailableSubscribeSessionsCount = null; val a5: getAvailableDataPathsCount = null; val a6: WIFI_AWARE_CIPHER_SUITE_NCS_SK_128 = null; val a7: setDataPathSecurityConfig = null; val a8: setPmk = null; val a9: getPskPassphrase = null; val a10: publish = null; val a11: subscribe = null; val a12: attach = null; val a13: discovery = null; val a14: aware = null; val a15: nan = null; val a16: wifi = null; val a17: android = null; val a18: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: Characteristics = null; val a1: AwarePairingConfig = null; val a2: DataPathSecurityConfig = null; val a3: getAvailablePublishSessionsCount = null; val a4: getAvailableSubscribeSessionsCount = null; val a5: getAvailableDataPathsCount = null; val a6: WIFI_AWARE_CIPHER_SUITE_NCS_SK_128 = null; val a7: setDataPathSecurityConfig = null; val a8: setPmk = null; val a9: getPskPassphrase = null; val a10: publish = null; val a11: subscribe = null; val a12: attach = null; val a13: discovery = null; val a14: aware = null; val a15: nan = null; val a16: wifi = null; val a17: android = null; val a18: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun wifiaware403JsSwiftGroovyObjc() {
        // v0.1.403 wifiaware audit: JS window dyes as before and WifiAwareManager stays plain, Swift WifiAwareManager stays plain, Groovy DiscoverySession dyes, ObjC WifiAwareManager stays plain.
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
            keywords("const a0 = WifiAwareManager; const a1 = PublishConfig; const a2 = ACTION_WIFI_AWARE_STATE_CHANGED; const a3 = publish; const a4 = aware; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = WifiAwareManager; const a1 = PublishConfig; const a2 = ACTION_WIFI_AWARE_STATE_CHANGED; const a3 = publish; const a4 = aware; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = WifiAwareManager; const a1 = PublishConfig; const a2 = ACTION_WIFI_AWARE_STATE_CHANGED; const a3 = publish; const a4 = aware; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = WifiAwareManager; const a1 = PublishConfig; const a2 = ACTION_WIFI_AWARE_STATE_CHANGED; const a3 = publish; const a4 = aware; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: WifiAwareManager = x; let a1: PublishConfig = x; let a2: ACTION_WIFI_AWARE_STATE_CHANGED = x; let a3: publish = x; let a4: aware = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: WifiAwareManager = x; let a1: PublishConfig = x; let a2: ACTION_WIFI_AWARE_STATE_CHANGED = x; let a3: publish = x; let a4: aware = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: WifiAwareManager = x; let a1: PublishConfig = x; let a2: ACTION_WIFI_AWARE_STATE_CHANGED = x; let a3: publish = x; let a4: aware = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: WifiAwareManager = x; let a1: PublishConfig = x; let a2: ACTION_WIFI_AWARE_STATE_CHANGED = x; let a3: publish = x; let a4: aware = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: WifiAwareManager = x; var a1: PublishConfig = x; var a2: PHPickerViewController = x; var a3: publish = x; var a4: aware = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WifiAwareManager = x; var a1: PublishConfig = x; var a2: PHPickerViewController = x; var a3: publish = x; var a4: aware = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: WifiAwareManager = x; var a1: PublishConfig = x; var a2: PHPickerViewController = x; var a3: publish = x; var a4: aware = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WifiAwareManager = x; var a1: PublishConfig = x; var a2: PHPickerViewController = x; var a3: publish = x; var a4: aware = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("WifiAwareManager", "null", "WifiAwareSession", "null", "PublishDiscoverySession", "null", "SubscribeDiscoverySession", "null", "PeerHandle", "null", "WifiManager", "null", "WifiP2pManager", "null", "isAvailable", "null", "sendMessage", "null", "TRANSPORT_WIFI_AWARE", "null", "onMessageReceived", "null", "getServiceName", "null", "PublishConfig", "null", "SubscribeConfig", "null", "DiscoverySession", "null", "DiscoverySessionCallback", "null", "AttachCallback", "null", "IdentityChangedListener", "null", "WifiAwareNetworkSpecifier", "null", "AwareResources", "null", "onAttached", "null", "onAttachFailed", "null", "onIdentityChanged", "null", "onPublishStarted", "null", "onSubscribeStarted", "null", "onSessionConfigFailed", "null", "onSessionConfigUpdated", "null", "onSessionTerminated", "null", "onMessageSendFailed", "null", "onMessageSendSucceeded", "null", "onServiceDiscovered", "null", "onServiceDiscoveredWithinRange", "null", "onServiceLost", "null", "updatePublish", "null", "updateSubscribe", "null", "createNetworkSpecifierOpen", "null", "createNetworkSpecifierPassphrase", "null", "getAvailableAwareResources", "null", "getCharacteristics", "null", "isDeviceAttached", "null", "isInstantCommunicationModeEnabled", "null", "setInstantCommunicationModeEnabled", "null", "setServiceName", "null", "setServiceSpecificInfo", "null", "setMatchFilter", "null", "setRangingEnabled", "null", "setTerminateNotificationEnabled", "null", "setMinDistanceMm", "null", "setMaxDistanceMm", "null", "setPskPassphrase", "null", "setTransportProtocol", "null", "setChannelFrequencyInMhz", "null", "getServiceSpecificInfo", "null", "getMatchFilter", "null", "getMinDistanceMm", "null", "getMaxDistanceMm", "null", "createTxtRecordMap", "null", "createTxtRecordTlvBuffer", "null", "initiatePairingRequest", "null", "acceptPairingRequest", "null", "getPairedDevices", "null", "removePairedDevice", "null", "resetPairedDevices", "null", "setOpportunisticModeEnabled", "null", "isOpportunisticModeEnabled", "null", "isSetChannelOnDataPathSupported", "null", "getMaxServiceNameLength", "null", "getMaxServiceSpecificInfoLength", "null", "getMaxMatchFilterLength", "null", "getSupportedCipherSuites", "null", "ACTION_WIFI_AWARE_STATE_CHANGED", "null", "ACTION_WIFI_AWARE_RESOURCE_CHANGED", "null", "EXTRA_AWARE_RESOURCES", "null", "WIFI_AWARE_DATA_PATH_ROLE_INITIATOR", "null", "WIFI_AWARE_DATA_PATH_ROLE_RESPONDER", "null", "WIFI_AWARE_DISCOVERY_LOST_REASON_PEER_NOT_VISIBLE", "null", "WIFI_AWARE_DISCOVERY_LOST_REASON_UNKNOWN", "null", "FEATURE_WIFI_AWARE", "null", "WIFI_AWARE_SERVICE", "null", "PUBLISH_TYPE_UNSOLICITED", "null", "PUBLISH_TYPE_SOLICITED", "null", "SUBSCRIBE_TYPE_PASSIVE", "null", "SUBSCRIBE_TYPE_ACTIVE", "null", "serviceName", "null", "serviceSpecificInfo", "null", "matchFilter", "null", "rangingEnabled", "null", "terminateNotificationEnabled", "null", "minDistanceMm", "null", "maxDistanceMm", "null", "instantCommunicationModeEnabled", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("WifiAwareManager a0 = null; WifiAwareSession a1 = null; PublishDiscoverySession a2 = null; SubscribeDiscoverySession a3 = null; PeerHandle a4 = null; WifiManager a5 = null; WifiP2pManager a6 = null; isAvailable a7 = null; sendMessage a8 = null; TRANSPORT_WIFI_AWARE a9 = null; onMessageReceived a10 = null; getServiceName a11 = null; PublishConfig a12 = null; SubscribeConfig a13 = null; DiscoverySession a14 = null; DiscoverySessionCallback a15 = null; AttachCallback a16 = null; IdentityChangedListener a17 = null; WifiAwareNetworkSpecifier a18 = null; AwareResources a19 = null; onAttached a20 = null; onAttachFailed a21 = null; onIdentityChanged a22 = null; onPublishStarted a23 = null; onSubscribeStarted a24 = null; onSessionConfigFailed a25 = null; onSessionConfigUpdated a26 = null; onSessionTerminated a27 = null; onMessageSendFailed a28 = null; onMessageSendSucceeded a29 = null; onServiceDiscovered a30 = null; onServiceDiscoveredWithinRange a31 = null; onServiceLost a32 = null; updatePublish a33 = null; updateSubscribe a34 = null; createNetworkSpecifierOpen a35 = null; createNetworkSpecifierPassphrase a36 = null; getAvailableAwareResources a37 = null; getCharacteristics a38 = null; isDeviceAttached a39 = null; isInstantCommunicationModeEnabled a40 = null; setInstantCommunicationModeEnabled a41 = null; setServiceName a42 = null; setServiceSpecificInfo a43 = null; setMatchFilter a44 = null; setRangingEnabled a45 = null; setTerminateNotificationEnabled a46 = null; setMinDistanceMm a47 = null; setMaxDistanceMm a48 = null; setPskPassphrase a49 = null; setTransportProtocol a50 = null; setChannelFrequencyInMhz a51 = null; getServiceSpecificInfo a52 = null; getMatchFilter a53 = null; getMinDistanceMm a54 = null; getMaxDistanceMm a55 = null; createTxtRecordMap a56 = null; createTxtRecordTlvBuffer a57 = null; initiatePairingRequest a58 = null; acceptPairingRequest a59 = null; getPairedDevices a60 = null; removePairedDevice a61 = null; resetPairedDevices a62 = null; setOpportunisticModeEnabled a63 = null; isOpportunisticModeEnabled a64 = null; isSetChannelOnDataPathSupported a65 = null; getMaxServiceNameLength a66 = null; getMaxServiceSpecificInfoLength a67 = null; getMaxMatchFilterLength a68 = null; getSupportedCipherSuites a69 = null; ACTION_WIFI_AWARE_STATE_CHANGED a70 = null; ACTION_WIFI_AWARE_RESOURCE_CHANGED a71 = null; EXTRA_AWARE_RESOURCES a72 = null; WIFI_AWARE_DATA_PATH_ROLE_INITIATOR a73 = null; WIFI_AWARE_DATA_PATH_ROLE_RESPONDER a74 = null; WIFI_AWARE_DISCOVERY_LOST_REASON_PEER_NOT_VISIBLE a75 = null; WIFI_AWARE_DISCOVERY_LOST_REASON_UNKNOWN a76 = null; FEATURE_WIFI_AWARE a77 = null; WIFI_AWARE_SERVICE a78 = null; PUBLISH_TYPE_UNSOLICITED a79 = null; PUBLISH_TYPE_SOLICITED a80 = null; SUBSCRIBE_TYPE_PASSIVE a81 = null; SUBSCRIBE_TYPE_ACTIVE a82 = null; serviceName a83 = null; serviceSpecificInfo a84 = null; matchFilter a85 = null; rangingEnabled a86 = null; terminateNotificationEnabled a87 = null; minDistanceMm a88 = null; maxDistanceMm a89 = null; instantCommunicationModeEnabled a90 = null; publish a91 = null; subscribe a92 = null; discovery a93 = null; aware a94 = null; nan a95 = null; wifi a96 = null; android a97 = null; androidx a98 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("WifiAwareManager a0 = null; WifiAwareSession a1 = null; PublishDiscoverySession a2 = null; SubscribeDiscoverySession a3 = null; PeerHandle a4 = null; WifiManager a5 = null; WifiP2pManager a6 = null; isAvailable a7 = null; sendMessage a8 = null; TRANSPORT_WIFI_AWARE a9 = null; onMessageReceived a10 = null; getServiceName a11 = null; PublishConfig a12 = null; SubscribeConfig a13 = null; DiscoverySession a14 = null; DiscoverySessionCallback a15 = null; AttachCallback a16 = null; IdentityChangedListener a17 = null; WifiAwareNetworkSpecifier a18 = null; AwareResources a19 = null; onAttached a20 = null; onAttachFailed a21 = null; onIdentityChanged a22 = null; onPublishStarted a23 = null; onSubscribeStarted a24 = null; onSessionConfigFailed a25 = null; onSessionConfigUpdated a26 = null; onSessionTerminated a27 = null; onMessageSendFailed a28 = null; onMessageSendSucceeded a29 = null; onServiceDiscovered a30 = null; onServiceDiscoveredWithinRange a31 = null; onServiceLost a32 = null; updatePublish a33 = null; updateSubscribe a34 = null; createNetworkSpecifierOpen a35 = null; createNetworkSpecifierPassphrase a36 = null; getAvailableAwareResources a37 = null; getCharacteristics a38 = null; isDeviceAttached a39 = null; isInstantCommunicationModeEnabled a40 = null; setInstantCommunicationModeEnabled a41 = null; setServiceName a42 = null; setServiceSpecificInfo a43 = null; setMatchFilter a44 = null; setRangingEnabled a45 = null; setTerminateNotificationEnabled a46 = null; setMinDistanceMm a47 = null; setMaxDistanceMm a48 = null; setPskPassphrase a49 = null; setTransportProtocol a50 = null; setChannelFrequencyInMhz a51 = null; getServiceSpecificInfo a52 = null; getMatchFilter a53 = null; getMinDistanceMm a54 = null; getMaxDistanceMm a55 = null; createTxtRecordMap a56 = null; createTxtRecordTlvBuffer a57 = null; initiatePairingRequest a58 = null; acceptPairingRequest a59 = null; getPairedDevices a60 = null; removePairedDevice a61 = null; resetPairedDevices a62 = null; setOpportunisticModeEnabled a63 = null; isOpportunisticModeEnabled a64 = null; isSetChannelOnDataPathSupported a65 = null; getMaxServiceNameLength a66 = null; getMaxServiceSpecificInfoLength a67 = null; getMaxMatchFilterLength a68 = null; getSupportedCipherSuites a69 = null; ACTION_WIFI_AWARE_STATE_CHANGED a70 = null; ACTION_WIFI_AWARE_RESOURCE_CHANGED a71 = null; EXTRA_AWARE_RESOURCES a72 = null; WIFI_AWARE_DATA_PATH_ROLE_INITIATOR a73 = null; WIFI_AWARE_DATA_PATH_ROLE_RESPONDER a74 = null; WIFI_AWARE_DISCOVERY_LOST_REASON_PEER_NOT_VISIBLE a75 = null; WIFI_AWARE_DISCOVERY_LOST_REASON_UNKNOWN a76 = null; FEATURE_WIFI_AWARE a77 = null; WIFI_AWARE_SERVICE a78 = null; PUBLISH_TYPE_UNSOLICITED a79 = null; PUBLISH_TYPE_SOLICITED a80 = null; SUBSCRIBE_TYPE_PASSIVE a81 = null; SUBSCRIBE_TYPE_ACTIVE a82 = null; serviceName a83 = null; serviceSpecificInfo a84 = null; matchFilter a85 = null; rangingEnabled a86 = null; terminateNotificationEnabled a87 = null; minDistanceMm a88 = null; maxDistanceMm a89 = null; instantCommunicationModeEnabled a90 = null; publish a91 = null; subscribe a92 = null; discovery a93 = null; aware a94 = null; nan a95 = null; wifi a96 = null; android a97 = null; androidx a98 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("Characteristics a0 = null; AwarePairingConfig a1 = null; DataPathSecurityConfig a2 = null; getAvailablePublishSessionsCount a3 = null; getAvailableSubscribeSessionsCount a4 = null; getAvailableDataPathsCount a5 = null; WIFI_AWARE_CIPHER_SUITE_NCS_SK_128 a6 = null; setDataPathSecurityConfig a7 = null; setPmk a8 = null; getPskPassphrase a9 = null; publish a10 = null; subscribe a11 = null; attach a12 = null; discovery a13 = null; aware a14 = null; nan a15 = null; wifi a16 = null; android a17 = null; androidx a18 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("Characteristics a0 = null; AwarePairingConfig a1 = null; DataPathSecurityConfig a2 = null; getAvailablePublishSessionsCount a3 = null; getAvailableSubscribeSessionsCount a4 = null; getAvailableDataPathsCount a5 = null; WIFI_AWARE_CIPHER_SUITE_NCS_SK_128 a6 = null; setDataPathSecurityConfig a7 = null; setPmk a8 = null; getPskPassphrase a9 = null; publish a10 = null; subscribe a11 = null; attach a12 = null; discovery a13 = null; aware a14 = null; nan a15 = null; wifi a16 = null; android a17 = null; androidx a18 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("WifiAwareManager *a0 = nil; PublishConfig *a1 = nil; PHPickerViewController *a2 = nil; publish *a3 = nil; aware *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("WifiAwareManager *a0 = nil; PublishConfig *a1 = nil; PHPickerViewController *a2 = nil; publish *a3 = nil; aware *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("WifiAwareManager *a0 = nil; PublishConfig *a1 = nil; PHPickerViewController *a2 = nil; publish *a3 = nil; aware *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("WifiAwareManager *a0 = nil; PublishConfig *a1 = nil; PHPickerViewController *a2 = nil; publish *a3 = nil; aware *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun wifiaware403DartCsHtmlPythonConfirm() {
        // v0.1.402 uwb audit: Dart ImagePicker dyes as before and UwbManager stays plain, C# FileOpenPicker dyes as before; HTML data-wifiaware and uwb dye as before, Python UwbManager stays plain and Tk dyes as before.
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
            keywords("var a0: WifiAwareManager = x; var a1: PublishConfig = x; var a2: onServiceDiscovered = x; var a3: ImagePicker = x; var a4: publish = x; var a5: aware = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WifiAwareManager = x; var a1: PublishConfig = x; var a2: onServiceDiscovered = x; var a3: ImagePicker = x; var a4: publish = x; var a5: aware = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: WifiAwareManager = x; var a1: PublishConfig = x; var a2: onServiceDiscovered = x; var a3: ImagePicker = x; var a4: publish = x; var a5: aware = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WifiAwareManager = x; var a1: PublishConfig = x; var a2: onServiceDiscovered = x; var a3: ImagePicker = x; var a4: publish = x; var a5: aware = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("WifiAwareManager a0 = null; PublishConfig a1 = null; WifiAware a2 = null; FileOpenPicker a3 = null; publish a4 = null; aware a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("WifiAwareManager a0 = null; PublishConfig a1 = null; WifiAware a2 = null; FileOpenPicker a3 = null; publish a4 = null; aware a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("WifiAwareManager a0 = null; PublishConfig a1 = null; WifiAware a2 = null; FileOpenPicker a3 = null; publish a4 = null; aware a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("WifiAwareManager a0 = null; PublishConfig a1 = null; WifiAware a2 = null; FileOpenPicker a3 = null; publish a4 = null; aware a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-aware", "aware", "</div", "<script", "</script"),
            keywords("<div data-aware=\"publish\" aware=\"x\"></div><script>const a = aware;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"publish\"", "\"x\""),
            strings("<div data-aware=\"publish\" aware=\"x\"></div><script>const a = aware;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-aware", "aware", "</div", "<script", "</script"),
            keywords("<div data-aware=\"publish\" aware=\"x\"></div><script>const a = aware;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"publish\"", "\"x\""),
            strings("<div data-aware=\"publish\" aware=\"x\"></div><script>const a = aware;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = WifiAwareManager\nb = PublishConfig\nc = publish\nd = aware\ne = ACTION_WIFI_AWARE_STATE_CHANGED\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WifiAwareManager\nb = PublishConfig\nc = publish\nd = aware\ne = ACTION_WIFI_AWARE_STATE_CHANGED\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = WifiAwareManager\nb = PublishConfig\nc = publish\nd = aware\ne = ACTION_WIFI_AWARE_STATE_CHANGED\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WifiAwareManager\nb = PublishConfig\nc = publish\nd = aware\ne = ACTION_WIFI_AWARE_STATE_CHANGED\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: AwareScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: AwareScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 403\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 403\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 403\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 403\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = AwareScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AwareScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 403; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 403; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 403\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 403\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 403\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 403\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 403; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 403; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 403; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 403; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: AwareScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: AwareScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 403\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 403\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 403\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 403\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = AwareScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AwareScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 403; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 403; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 403\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 403\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 403\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 403\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 403; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 403; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 403; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 403; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("AwareScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AwareScreen true", SyntaxLanguage.PLAIN)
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
            keywords("AwareScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AwareScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
