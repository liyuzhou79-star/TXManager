package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageNearbyTest: nearby sharing and wifi direct audit tests in
 * v0.1.369 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageNearbyTest {

    @Test
    fun nearby369KotlinJavaSwift() {
        // v0.1.369 nearby audit: Kotlin NearbyConnections and discoverPeers, Java NearbyConnections, Swift MCNearbyServiceAdvertiser, WifiP2pManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "WifiP2pManager", "val", "WifiManager", "val", "NsdManager", "val", "NsdServiceInfo", "val", "Nearby", "val", "NearbyConnections", "val", "ConnectionsClient", "val", "AdvertisingOptions", "val", "DiscoveryOptions", "val", "EndpointDiscoveryCallback", "val", "ConnectionLifecycleCallback", "val", "PayloadCallback", "val", "Payload", "val", "ConnectionInfo", "val", "ConnectionResolution", "val", "DiscoveredEndpointInfo", "val", "PayloadTransferUpdate", "val", "WifiP2pDevice", "val", "WifiP2pConfig", "val", "WifiP2pInfo", "val", "WifiP2pGroup", "val", "WifiP2pDeviceList", "val", "WifiP2pWfdInfo", "val", "WifiInfo", "val", "ScanResult", "val", "WifiConfiguration", "val", "WifiNetworkSpecifier", "val", "WifiNetworkSuggestion", "val", "WifiEnterpriseConfig", "val", "SoftApConfiguration", "val", "LocalOnlyHotspotReservation", "val", "WifiAwareManager", "val", "WifiAwareSession", "val", "PublishDiscoverySession", "val", "SubscribeDiscoverySession", "val", "WifiRttManager", "val", "RangingRequest", "val", "RangingResult", "val", "getConnectionsClient", "val", "discoverPeers", "val", "createGroup", "val", "removeGroup", "val", "requestPeers", "val", "requestConnectionInfo", "val", "requestGroupInfo", "val", "cancelConnect", "val", "stopPeerDiscovery", "val", "setDeviceName", "val", "startAdvertising", "val", "startDiscovery", "val", "stopAdvertising", "val", "stopDiscovery", "val", "requestConnection", "val", "acceptConnection", "val", "rejectConnection", "val", "sendPayload", "val", "disconnectFromEndpoint", "val", "stopAllEndpoints", "val", "registerService", "val", "discoverServices", "val", "resolveService", "val", "unregisterService", "val", "stopServiceDiscovery", "val", "startLocalOnlyHotspot", "val", "isWifiEnabled", "val", "setWifiEnabled", "val", "startScan", "val", "getScanResults", "val", "getConnectionInfo", "val", "addNetworkSuggestions", "val", "removeNetworkSuggestions", "val", "getConfiguredNetworks", "val", "getDhcpInfo", "val", "calculateSignalLevel", "val", "is5GHzBandSupported", "val", "isWifiAwareSupported", "val", "WIFI_P2P_STATE_CHANGED_ACTION", "val", "WIFI_P2P_PEERS_CHANGED_ACTION", "val", "WIFI_P2P_CONNECTION_CHANGED_ACTION", "val", "WIFI_P2P_THIS_DEVICE_CHANGED_ACTION", "val", "EXTRA_WIFI_P2P_INFO", "val", "EXTRA_WIFI_P2P_GROUP", "val", "EXTRA_P2P_DEVICE_LIST", "val", "WIFI_STATE_CHANGED_ACTION", "val", "SCAN_RESULTS_AVAILABLE_ACTION", "val", "NETWORK_STATE_CHANGED_ACTION", "val", "SUPPLICANT_STATE_CHANGED_ACTION", "val", "WIFI_STATE_DISABLED", "val", "WIFI_STATE_DISABLING", "val", "WIFI_STATE_ENABLED", "val", "WIFI_STATE_ENABLING", "val", "WIFI_STATE_UNKNOWN", "val", "ACTION_WIFI_NETWORK_SUGGESTION_POST_CONNECTION", "val", "val", "Channel", "val", "Service", "val", "val", "Endpoint", "val", "Session", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: WifiP2pManager = x; val a1: WifiManager = x; val a2: NsdManager = x; val a3: NsdServiceInfo = x; val a4: Nearby = x; val a5: NearbyConnections = x; val a6: ConnectionsClient = x; val a7: AdvertisingOptions = x; val a8: DiscoveryOptions = x; val a9: EndpointDiscoveryCallback = x; val a10: ConnectionLifecycleCallback = x; val a11: PayloadCallback = x; val a12: Payload = x; val a13: ConnectionInfo = x; val a14: ConnectionResolution = x; val a15: DiscoveredEndpointInfo = x; val a16: PayloadTransferUpdate = x; val a17: WifiP2pDevice = x; val a18: WifiP2pConfig = x; val a19: WifiP2pInfo = x; val a20: WifiP2pGroup = x; val a21: WifiP2pDeviceList = x; val a22: WifiP2pWfdInfo = x; val a23: WifiInfo = x; val a24: ScanResult = x; val a25: WifiConfiguration = x; val a26: WifiNetworkSpecifier = x; val a27: WifiNetworkSuggestion = x; val a28: WifiEnterpriseConfig = x; val a29: SoftApConfiguration = x; val a30: LocalOnlyHotspotReservation = x; val a31: WifiAwareManager = x; val a32: WifiAwareSession = x; val a33: PublishDiscoverySession = x; val a34: SubscribeDiscoverySession = x; val a35: WifiRttManager = x; val a36: RangingRequest = x; val a37: RangingResult = x; val a38: getConnectionsClient = x; val a39: discoverPeers = x; val a40: createGroup = x; val a41: removeGroup = x; val a42: requestPeers = x; val a43: requestConnectionInfo = x; val a44: requestGroupInfo = x; val a45: cancelConnect = x; val a46: stopPeerDiscovery = x; val a47: setDeviceName = x; val a48: startAdvertising = x; val a49: startDiscovery = x; val a50: stopAdvertising = x; val a51: stopDiscovery = x; val a52: requestConnection = x; val a53: acceptConnection = x; val a54: rejectConnection = x; val a55: sendPayload = x; val a56: disconnectFromEndpoint = x; val a57: stopAllEndpoints = x; val a58: registerService = x; val a59: discoverServices = x; val a60: resolveService = x; val a61: unregisterService = x; val a62: stopServiceDiscovery = x; val a63: startLocalOnlyHotspot = x; val a64: isWifiEnabled = x; val a65: setWifiEnabled = x; val a66: startScan = x; val a67: getScanResults = x; val a68: getConnectionInfo = x; val a69: addNetworkSuggestions = x; val a70: removeNetworkSuggestions = x; val a71: getConfiguredNetworks = x; val a72: getDhcpInfo = x; val a73: calculateSignalLevel = x; val a74: is5GHzBandSupported = x; val a75: isWifiAwareSupported = x; val a76: WIFI_P2P_STATE_CHANGED_ACTION = x; val a77: WIFI_P2P_PEERS_CHANGED_ACTION = x; val a78: WIFI_P2P_CONNECTION_CHANGED_ACTION = x; val a79: WIFI_P2P_THIS_DEVICE_CHANGED_ACTION = x; val a80: EXTRA_WIFI_P2P_INFO = x; val a81: EXTRA_WIFI_P2P_GROUP = x; val a82: EXTRA_P2P_DEVICE_LIST = x; val a83: WIFI_STATE_CHANGED_ACTION = x; val a84: SCAN_RESULTS_AVAILABLE_ACTION = x; val a85: NETWORK_STATE_CHANGED_ACTION = x; val a86: SUPPLICANT_STATE_CHANGED_ACTION = x; val a87: WIFI_STATE_DISABLED = x; val a88: WIFI_STATE_DISABLING = x; val a89: WIFI_STATE_ENABLED = x; val a90: WIFI_STATE_ENABLING = x; val a91: WIFI_STATE_UNKNOWN = x; val a92: ACTION_WIFI_NETWORK_SUGGESTION_POST_CONNECTION = x; val a93: Strategy = x; val a94: Channel = x; val a95: Service = x; val a96: Peer = x; val a97: Endpoint = x; val a98: Session = x; val a99: wifi = x; val a100: nearby = x; val a101: hotspot = x; val a102: android = x; val a103: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WifiP2pManager = x; val a1: WifiManager = x; val a2: NsdManager = x; val a3: NsdServiceInfo = x; val a4: Nearby = x; val a5: NearbyConnections = x; val a6: ConnectionsClient = x; val a7: AdvertisingOptions = x; val a8: DiscoveryOptions = x; val a9: EndpointDiscoveryCallback = x; val a10: ConnectionLifecycleCallback = x; val a11: PayloadCallback = x; val a12: Payload = x; val a13: ConnectionInfo = x; val a14: ConnectionResolution = x; val a15: DiscoveredEndpointInfo = x; val a16: PayloadTransferUpdate = x; val a17: WifiP2pDevice = x; val a18: WifiP2pConfig = x; val a19: WifiP2pInfo = x; val a20: WifiP2pGroup = x; val a21: WifiP2pDeviceList = x; val a22: WifiP2pWfdInfo = x; val a23: WifiInfo = x; val a24: ScanResult = x; val a25: WifiConfiguration = x; val a26: WifiNetworkSpecifier = x; val a27: WifiNetworkSuggestion = x; val a28: WifiEnterpriseConfig = x; val a29: SoftApConfiguration = x; val a30: LocalOnlyHotspotReservation = x; val a31: WifiAwareManager = x; val a32: WifiAwareSession = x; val a33: PublishDiscoverySession = x; val a34: SubscribeDiscoverySession = x; val a35: WifiRttManager = x; val a36: RangingRequest = x; val a37: RangingResult = x; val a38: getConnectionsClient = x; val a39: discoverPeers = x; val a40: createGroup = x; val a41: removeGroup = x; val a42: requestPeers = x; val a43: requestConnectionInfo = x; val a44: requestGroupInfo = x; val a45: cancelConnect = x; val a46: stopPeerDiscovery = x; val a47: setDeviceName = x; val a48: startAdvertising = x; val a49: startDiscovery = x; val a50: stopAdvertising = x; val a51: stopDiscovery = x; val a52: requestConnection = x; val a53: acceptConnection = x; val a54: rejectConnection = x; val a55: sendPayload = x; val a56: disconnectFromEndpoint = x; val a57: stopAllEndpoints = x; val a58: registerService = x; val a59: discoverServices = x; val a60: resolveService = x; val a61: unregisterService = x; val a62: stopServiceDiscovery = x; val a63: startLocalOnlyHotspot = x; val a64: isWifiEnabled = x; val a65: setWifiEnabled = x; val a66: startScan = x; val a67: getScanResults = x; val a68: getConnectionInfo = x; val a69: addNetworkSuggestions = x; val a70: removeNetworkSuggestions = x; val a71: getConfiguredNetworks = x; val a72: getDhcpInfo = x; val a73: calculateSignalLevel = x; val a74: is5GHzBandSupported = x; val a75: isWifiAwareSupported = x; val a76: WIFI_P2P_STATE_CHANGED_ACTION = x; val a77: WIFI_P2P_PEERS_CHANGED_ACTION = x; val a78: WIFI_P2P_CONNECTION_CHANGED_ACTION = x; val a79: WIFI_P2P_THIS_DEVICE_CHANGED_ACTION = x; val a80: EXTRA_WIFI_P2P_INFO = x; val a81: EXTRA_WIFI_P2P_GROUP = x; val a82: EXTRA_P2P_DEVICE_LIST = x; val a83: WIFI_STATE_CHANGED_ACTION = x; val a84: SCAN_RESULTS_AVAILABLE_ACTION = x; val a85: NETWORK_STATE_CHANGED_ACTION = x; val a86: SUPPLICANT_STATE_CHANGED_ACTION = x; val a87: WIFI_STATE_DISABLED = x; val a88: WIFI_STATE_DISABLING = x; val a89: WIFI_STATE_ENABLED = x; val a90: WIFI_STATE_ENABLING = x; val a91: WIFI_STATE_UNKNOWN = x; val a92: ACTION_WIFI_NETWORK_SUGGESTION_POST_CONNECTION = x; val a93: Strategy = x; val a94: Channel = x; val a95: Service = x; val a96: Peer = x; val a97: Endpoint = x; val a98: Session = x; val a99: wifi = x; val a100: nearby = x; val a101: hotspot = x; val a102: android = x; val a103: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "WifiP2pManager", "val", "WifiManager", "val", "NsdManager", "val", "NearbyConnections", "val", "ConnectionsClient", "val", "WifiAwareManager", "val", "RangingRequest", "val", "discoverPeers", "val", "startAdvertising", "val", "registerService", "val", "WIFI_P2P_STATE_CHANGED_ACTION", "val", "Payload", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: WifiP2pManager = x; val a1: WifiManager = x; val a2: NsdManager = x; val a3: NearbyConnections = x; val a4: ConnectionsClient = x; val a5: WifiAwareManager = x; val a6: RangingRequest = x; val a7: discoverPeers = x; val a8: startAdvertising = x; val a9: registerService = x; val a10: WIFI_P2P_STATE_CHANGED_ACTION = x; val a11: Payload = x; val a12: Strategy = x; val a13: Peer = x; val a14: wifi = x; val a15: android = x; val a16: androidx = x; val a17: nearby = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WifiP2pManager = x; val a1: WifiManager = x; val a2: NsdManager = x; val a3: NearbyConnections = x; val a4: ConnectionsClient = x; val a5: WifiAwareManager = x; val a6: RangingRequest = x; val a7: discoverPeers = x; val a8: startAdvertising = x; val a9: registerService = x; val a10: WIFI_P2P_STATE_CHANGED_ACTION = x; val a11: Payload = x; val a12: Strategy = x; val a13: Peer = x; val a14: wifi = x; val a15: android = x; val a16: androidx = x; val a17: nearby = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("WifiP2pManager", "null", "WifiManager", "null", "NsdManager", "null", "NsdServiceInfo", "null", "Nearby", "null", "NearbyConnections", "null", "ConnectionsClient", "null", "AdvertisingOptions", "null", "DiscoveryOptions", "null", "EndpointDiscoveryCallback", "null", "ConnectionLifecycleCallback", "null", "PayloadCallback", "null", "Payload", "null", "ConnectionInfo", "null", "ConnectionResolution", "null", "DiscoveredEndpointInfo", "null", "PayloadTransferUpdate", "null", "WifiP2pDevice", "null", "WifiP2pConfig", "null", "WifiP2pInfo", "null", "WifiP2pGroup", "null", "WifiP2pDeviceList", "null", "WifiP2pWfdInfo", "null", "WifiInfo", "null", "ScanResult", "null", "WifiConfiguration", "null", "WifiNetworkSpecifier", "null", "WifiNetworkSuggestion", "null", "WifiEnterpriseConfig", "null", "SoftApConfiguration", "null", "LocalOnlyHotspotReservation", "null", "WifiAwareManager", "null", "WifiAwareSession", "null", "PublishDiscoverySession", "null", "SubscribeDiscoverySession", "null", "WifiRttManager", "null", "RangingRequest", "null", "RangingResult", "null", "getConnectionsClient", "null", "discoverPeers", "null", "createGroup", "null", "removeGroup", "null", "requestPeers", "null", "requestConnectionInfo", "null", "requestGroupInfo", "null", "cancelConnect", "null", "stopPeerDiscovery", "null", "setDeviceName", "null", "startAdvertising", "null", "startDiscovery", "null", "stopAdvertising", "null", "stopDiscovery", "null", "requestConnection", "null", "acceptConnection", "null", "rejectConnection", "null", "sendPayload", "null", "disconnectFromEndpoint", "null", "stopAllEndpoints", "null", "registerService", "null", "discoverServices", "null", "resolveService", "null", "unregisterService", "null", "stopServiceDiscovery", "null", "startLocalOnlyHotspot", "null", "isWifiEnabled", "null", "setWifiEnabled", "null", "startScan", "null", "getScanResults", "null", "getConnectionInfo", "null", "addNetworkSuggestions", "null", "removeNetworkSuggestions", "null", "getConfiguredNetworks", "null", "getDhcpInfo", "null", "calculateSignalLevel", "null", "is5GHzBandSupported", "null", "isWifiAwareSupported", "null", "WIFI_P2P_STATE_CHANGED_ACTION", "null", "WIFI_P2P_PEERS_CHANGED_ACTION", "null", "WIFI_P2P_CONNECTION_CHANGED_ACTION", "null", "WIFI_P2P_THIS_DEVICE_CHANGED_ACTION", "null", "EXTRA_WIFI_P2P_INFO", "null", "EXTRA_WIFI_P2P_GROUP", "null", "EXTRA_P2P_DEVICE_LIST", "null", "WIFI_STATE_CHANGED_ACTION", "null", "SCAN_RESULTS_AVAILABLE_ACTION", "null", "NETWORK_STATE_CHANGED_ACTION", "null", "SUPPLICANT_STATE_CHANGED_ACTION", "null", "WIFI_STATE_DISABLED", "null", "WIFI_STATE_DISABLING", "null", "WIFI_STATE_ENABLED", "null", "WIFI_STATE_ENABLING", "null", "WIFI_STATE_UNKNOWN", "null", "ACTION_WIFI_NETWORK_SUGGESTION_POST_CONNECTION", "null", "null", "Channel", "null", "Service", "null", "null", "Endpoint", "null", "Session", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("WifiP2pManager a0 = null; WifiManager a1 = null; NsdManager a2 = null; NsdServiceInfo a3 = null; Nearby a4 = null; NearbyConnections a5 = null; ConnectionsClient a6 = null; AdvertisingOptions a7 = null; DiscoveryOptions a8 = null; EndpointDiscoveryCallback a9 = null; ConnectionLifecycleCallback a10 = null; PayloadCallback a11 = null; Payload a12 = null; ConnectionInfo a13 = null; ConnectionResolution a14 = null; DiscoveredEndpointInfo a15 = null; PayloadTransferUpdate a16 = null; WifiP2pDevice a17 = null; WifiP2pConfig a18 = null; WifiP2pInfo a19 = null; WifiP2pGroup a20 = null; WifiP2pDeviceList a21 = null; WifiP2pWfdInfo a22 = null; WifiInfo a23 = null; ScanResult a24 = null; WifiConfiguration a25 = null; WifiNetworkSpecifier a26 = null; WifiNetworkSuggestion a27 = null; WifiEnterpriseConfig a28 = null; SoftApConfiguration a29 = null; LocalOnlyHotspotReservation a30 = null; WifiAwareManager a31 = null; WifiAwareSession a32 = null; PublishDiscoverySession a33 = null; SubscribeDiscoverySession a34 = null; WifiRttManager a35 = null; RangingRequest a36 = null; RangingResult a37 = null; getConnectionsClient a38 = null; discoverPeers a39 = null; createGroup a40 = null; removeGroup a41 = null; requestPeers a42 = null; requestConnectionInfo a43 = null; requestGroupInfo a44 = null; cancelConnect a45 = null; stopPeerDiscovery a46 = null; setDeviceName a47 = null; startAdvertising a48 = null; startDiscovery a49 = null; stopAdvertising a50 = null; stopDiscovery a51 = null; requestConnection a52 = null; acceptConnection a53 = null; rejectConnection a54 = null; sendPayload a55 = null; disconnectFromEndpoint a56 = null; stopAllEndpoints a57 = null; registerService a58 = null; discoverServices a59 = null; resolveService a60 = null; unregisterService a61 = null; stopServiceDiscovery a62 = null; startLocalOnlyHotspot a63 = null; isWifiEnabled a64 = null; setWifiEnabled a65 = null; startScan a66 = null; getScanResults a67 = null; getConnectionInfo a68 = null; addNetworkSuggestions a69 = null; removeNetworkSuggestions a70 = null; getConfiguredNetworks a71 = null; getDhcpInfo a72 = null; calculateSignalLevel a73 = null; is5GHzBandSupported a74 = null; isWifiAwareSupported a75 = null; WIFI_P2P_STATE_CHANGED_ACTION a76 = null; WIFI_P2P_PEERS_CHANGED_ACTION a77 = null; WIFI_P2P_CONNECTION_CHANGED_ACTION a78 = null; WIFI_P2P_THIS_DEVICE_CHANGED_ACTION a79 = null; EXTRA_WIFI_P2P_INFO a80 = null; EXTRA_WIFI_P2P_GROUP a81 = null; EXTRA_P2P_DEVICE_LIST a82 = null; WIFI_STATE_CHANGED_ACTION a83 = null; SCAN_RESULTS_AVAILABLE_ACTION a84 = null; NETWORK_STATE_CHANGED_ACTION a85 = null; SUPPLICANT_STATE_CHANGED_ACTION a86 = null; WIFI_STATE_DISABLED a87 = null; WIFI_STATE_DISABLING a88 = null; WIFI_STATE_ENABLED a89 = null; WIFI_STATE_ENABLING a90 = null; WIFI_STATE_UNKNOWN a91 = null; ACTION_WIFI_NETWORK_SUGGESTION_POST_CONNECTION a92 = null; Strategy a93 = null; Channel a94 = null; Service a95 = null; Peer a96 = null; Endpoint a97 = null; Session a98 = null; wifi a99 = null; nearby a100 = null; hotspot a101 = null; android a102 = null; androidx a103 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("WifiP2pManager a0 = null; WifiManager a1 = null; NsdManager a2 = null; NsdServiceInfo a3 = null; Nearby a4 = null; NearbyConnections a5 = null; ConnectionsClient a6 = null; AdvertisingOptions a7 = null; DiscoveryOptions a8 = null; EndpointDiscoveryCallback a9 = null; ConnectionLifecycleCallback a10 = null; PayloadCallback a11 = null; Payload a12 = null; ConnectionInfo a13 = null; ConnectionResolution a14 = null; DiscoveredEndpointInfo a15 = null; PayloadTransferUpdate a16 = null; WifiP2pDevice a17 = null; WifiP2pConfig a18 = null; WifiP2pInfo a19 = null; WifiP2pGroup a20 = null; WifiP2pDeviceList a21 = null; WifiP2pWfdInfo a22 = null; WifiInfo a23 = null; ScanResult a24 = null; WifiConfiguration a25 = null; WifiNetworkSpecifier a26 = null; WifiNetworkSuggestion a27 = null; WifiEnterpriseConfig a28 = null; SoftApConfiguration a29 = null; LocalOnlyHotspotReservation a30 = null; WifiAwareManager a31 = null; WifiAwareSession a32 = null; PublishDiscoverySession a33 = null; SubscribeDiscoverySession a34 = null; WifiRttManager a35 = null; RangingRequest a36 = null; RangingResult a37 = null; getConnectionsClient a38 = null; discoverPeers a39 = null; createGroup a40 = null; removeGroup a41 = null; requestPeers a42 = null; requestConnectionInfo a43 = null; requestGroupInfo a44 = null; cancelConnect a45 = null; stopPeerDiscovery a46 = null; setDeviceName a47 = null; startAdvertising a48 = null; startDiscovery a49 = null; stopAdvertising a50 = null; stopDiscovery a51 = null; requestConnection a52 = null; acceptConnection a53 = null; rejectConnection a54 = null; sendPayload a55 = null; disconnectFromEndpoint a56 = null; stopAllEndpoints a57 = null; registerService a58 = null; discoverServices a59 = null; resolveService a60 = null; unregisterService a61 = null; stopServiceDiscovery a62 = null; startLocalOnlyHotspot a63 = null; isWifiEnabled a64 = null; setWifiEnabled a65 = null; startScan a66 = null; getScanResults a67 = null; getConnectionInfo a68 = null; addNetworkSuggestions a69 = null; removeNetworkSuggestions a70 = null; getConfiguredNetworks a71 = null; getDhcpInfo a72 = null; calculateSignalLevel a73 = null; is5GHzBandSupported a74 = null; isWifiAwareSupported a75 = null; WIFI_P2P_STATE_CHANGED_ACTION a76 = null; WIFI_P2P_PEERS_CHANGED_ACTION a77 = null; WIFI_P2P_CONNECTION_CHANGED_ACTION a78 = null; WIFI_P2P_THIS_DEVICE_CHANGED_ACTION a79 = null; EXTRA_WIFI_P2P_INFO a80 = null; EXTRA_WIFI_P2P_GROUP a81 = null; EXTRA_P2P_DEVICE_LIST a82 = null; WIFI_STATE_CHANGED_ACTION a83 = null; SCAN_RESULTS_AVAILABLE_ACTION a84 = null; NETWORK_STATE_CHANGED_ACTION a85 = null; SUPPLICANT_STATE_CHANGED_ACTION a86 = null; WIFI_STATE_DISABLED a87 = null; WIFI_STATE_DISABLING a88 = null; WIFI_STATE_ENABLED a89 = null; WIFI_STATE_ENABLING a90 = null; WIFI_STATE_UNKNOWN a91 = null; ACTION_WIFI_NETWORK_SUGGESTION_POST_CONNECTION a92 = null; Strategy a93 = null; Channel a94 = null; Service a95 = null; Peer a96 = null; Endpoint a97 = null; Session a98 = null; wifi a99 = null; nearby a100 = null; hotspot a101 = null; android a102 = null; androidx a103 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("WifiP2pManager", "null", "WifiManager", "null", "NsdManager", "null", "NearbyConnections", "null", "ConnectionsClient", "null", "WifiAwareManager", "null", "RangingRequest", "null", "discoverPeers", "null", "startAdvertising", "null", "registerService", "null", "WIFI_P2P_STATE_CHANGED_ACTION", "null", "Payload", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("WifiP2pManager a0 = null; WifiManager a1 = null; NsdManager a2 = null; NearbyConnections a3 = null; ConnectionsClient a4 = null; WifiAwareManager a5 = null; RangingRequest a6 = null; discoverPeers a7 = null; startAdvertising a8 = null; registerService a9 = null; WIFI_P2P_STATE_CHANGED_ACTION a10 = null; Payload a11 = null; Strategy a12 = null; Peer a13 = null; wifi a14 = null; android a15 = null; androidx a16 = null; nearby a17 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("WifiP2pManager a0 = null; WifiManager a1 = null; NsdManager a2 = null; NearbyConnections a3 = null; ConnectionsClient a4 = null; WifiAwareManager a5 = null; RangingRequest a6 = null; discoverPeers a7 = null; startAdvertising a8 = null; registerService a9 = null; WIFI_P2P_STATE_CHANGED_ACTION a10 = null; Payload a11 = null; Strategy a12 = null; Peer a13 = null; wifi a14 = null; android a15 = null; androidx a16 = null; nearby a17 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("var", "MCNearbyServiceAdvertiser", "var", "MCNearbyServiceBrowser", "var", "MCSession", "var", "MCPeerID", "var", "MCSessionState", "var", "MCAdvertiserAssistant", "var", "MCBrowserViewController", "var", "MCEncryptionPreference", "var", "NEHotspotConfigurationManager", "var", "NEHotspotConfiguration", "var", "NEHotspotNetwork", "var", "NEHotspotHelper", "var", "NEHotspotEAPSettings", "var", "NEHotspotHS20Settings", "var", "NEHotspotHelperCommand", "var", "NEHotspotHelperResponse", "var", "NWBrowser", "var", "NWListener", "var", "NWConnection", "var", "NWEndpoint", "var", "NWParameters", "var", "NWInterface", "var", "NWPathMonitor", "var", "startAdvertisingPeer", "var", "stopAdvertisingPeer", "var", "startBrowsingForPeers", "var", "stopBrowsingForPeers", "var", "invitePeer", "var", "connectedPeers", "var", "myPeerID", "var", "discoveryInfo", "var", "maximumNumberOfPeers", "var", "encryptionPreference", "var", "getConfiguredSSIDs", "var", "fetchCurrent", "var", "removeConfiguration", "var", "didReceiveInvitationFromPeer", "var", "foundPeer", "var", "lostPeer", "var", "browserViewControllerDidFinish", "var", "browserViewControllerWasCancelled", "var", "MCSessionStateNotConnected", "var", "MCSessionStateConnecting", "var", "MCSessionStateConnected", "var", "MCEncryptionNone", "var", "MCEncryptionOptional", "var", "MCEncryptionRequired", "var", "var", "var", "var", "var", "Connection", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: MCNearbyServiceAdvertiser = x; var a1: MCNearbyServiceBrowser = x; var a2: MCSession = x; var a3: MCPeerID = x; var a4: MCSessionState = x; var a5: MCAdvertiserAssistant = x; var a6: MCBrowserViewController = x; var a7: MCEncryptionPreference = x; var a8: NEHotspotConfigurationManager = x; var a9: NEHotspotConfiguration = x; var a10: NEHotspotNetwork = x; var a11: NEHotspotHelper = x; var a12: NEHotspotEAPSettings = x; var a13: NEHotspotHS20Settings = x; var a14: NEHotspotHelperCommand = x; var a15: NEHotspotHelperResponse = x; var a16: NWBrowser = x; var a17: NWListener = x; var a18: NWConnection = x; var a19: NWEndpoint = x; var a20: NWParameters = x; var a21: NWInterface = x; var a22: NWPathMonitor = x; var a23: startAdvertisingPeer = x; var a24: stopAdvertisingPeer = x; var a25: startBrowsingForPeers = x; var a26: stopBrowsingForPeers = x; var a27: invitePeer = x; var a28: connectedPeers = x; var a29: myPeerID = x; var a30: discoveryInfo = x; var a31: maximumNumberOfPeers = x; var a32: encryptionPreference = x; var a33: getConfiguredSSIDs = x; var a34: fetchCurrent = x; var a35: removeConfiguration = x; var a36: didReceiveInvitationFromPeer = x; var a37: foundPeer = x; var a38: lostPeer = x; var a39: browserViewControllerDidFinish = x; var a40: browserViewControllerWasCancelled = x; var a41: MCSessionStateNotConnected = x; var a42: MCSessionStateConnecting = x; var a43: MCSessionStateConnected = x; var a44: MCEncryptionNone = x; var a45: MCEncryptionOptional = x; var a46: MCEncryptionRequired = x; var a47: Session = x; var a48: Peer = x; var a49: Browser = x; var a50: Listener = x; var a51: Connection = x; var a52: Endpoint = x; var a53: wifi = x; var a54: nearby = x; var a55: hotspot = x; var a56: multipeer = x; var a57: networkextension = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MCNearbyServiceAdvertiser = x; var a1: MCNearbyServiceBrowser = x; var a2: MCSession = x; var a3: MCPeerID = x; var a4: MCSessionState = x; var a5: MCAdvertiserAssistant = x; var a6: MCBrowserViewController = x; var a7: MCEncryptionPreference = x; var a8: NEHotspotConfigurationManager = x; var a9: NEHotspotConfiguration = x; var a10: NEHotspotNetwork = x; var a11: NEHotspotHelper = x; var a12: NEHotspotEAPSettings = x; var a13: NEHotspotHS20Settings = x; var a14: NEHotspotHelperCommand = x; var a15: NEHotspotHelperResponse = x; var a16: NWBrowser = x; var a17: NWListener = x; var a18: NWConnection = x; var a19: NWEndpoint = x; var a20: NWParameters = x; var a21: NWInterface = x; var a22: NWPathMonitor = x; var a23: startAdvertisingPeer = x; var a24: stopAdvertisingPeer = x; var a25: startBrowsingForPeers = x; var a26: stopBrowsingForPeers = x; var a27: invitePeer = x; var a28: connectedPeers = x; var a29: myPeerID = x; var a30: discoveryInfo = x; var a31: maximumNumberOfPeers = x; var a32: encryptionPreference = x; var a33: getConfiguredSSIDs = x; var a34: fetchCurrent = x; var a35: removeConfiguration = x; var a36: didReceiveInvitationFromPeer = x; var a37: foundPeer = x; var a38: lostPeer = x; var a39: browserViewControllerDidFinish = x; var a40: browserViewControllerWasCancelled = x; var a41: MCSessionStateNotConnected = x; var a42: MCSessionStateConnecting = x; var a43: MCSessionStateConnected = x; var a44: MCEncryptionNone = x; var a45: MCEncryptionOptional = x; var a46: MCEncryptionRequired = x; var a47: Session = x; var a48: Peer = x; var a49: Browser = x; var a50: Listener = x; var a51: Connection = x; var a52: Endpoint = x; var a53: wifi = x; var a54: nearby = x; var a55: hotspot = x; var a56: multipeer = x; var a57: networkextension = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "MCNearbyServiceAdvertiser", "var", "MCNearbyServiceBrowser", "var", "MCSession", "var", "NEHotspotConfigurationManager", "var", "NEHotspotNetwork", "var", "NWBrowser", "var", "startAdvertisingPeer", "var", "getConfiguredSSIDs", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: MCNearbyServiceAdvertiser = x; var a1: MCNearbyServiceBrowser = x; var a2: MCSession = x; var a3: NEHotspotConfigurationManager = x; var a4: NEHotspotNetwork = x; var a5: NWBrowser = x; var a6: startAdvertisingPeer = x; var a7: getConfiguredSSIDs = x; var a8: Session = x; var a9: Peer = x; var a10: wifi = x; var a11: multipeer = x; var a12: networkextension = x; var a13: nearby = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MCNearbyServiceAdvertiser = x; var a1: MCNearbyServiceBrowser = x; var a2: MCSession = x; var a3: NEHotspotConfigurationManager = x; var a4: NEHotspotNetwork = x; var a5: NWBrowser = x; var a6: startAdvertisingPeer = x; var a7: getConfiguredSSIDs = x; var a8: Session = x; var a9: Peer = x; var a10: wifi = x; var a11: multipeer = x; var a12: networkextension = x; var a13: nearby = x; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun nearby369JsScalaGroovyObjc() {
        // v0.1.369 nearby audit: JS RTCPeerConnection dyes as before and WifiP2pManager stays plain, Scala NearbyConnections, Groovy NearbyConnections, ObjC MCNearbyServiceAdvertiser and applyConfiguration.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "const", "RTCPeerConnection", "const", "RTCSessionDescription", "const", "RTCIceCandidate", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = WifiP2pManager; const a1 = WifiManager; const a2 = NsdManager; const a3 = NearbyConnections; const a4 = ConnectionsClient; const a5 = MCNearbyServiceAdvertiser; const a6 = MCSession; const a7 = NEHotspotConfigurationManager; const a8 = RTCPeerConnection; const a9 = RTCSessionDescription; const a10 = RTCIceCandidate; const a11 = wifi; const a12 = nearby; const a13 = hotspot; const a14 = window; const a15 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = WifiP2pManager; const a1 = WifiManager; const a2 = NsdManager; const a3 = NearbyConnections; const a4 = ConnectionsClient; const a5 = MCNearbyServiceAdvertiser; const a6 = MCSession; const a7 = NEHotspotConfigurationManager; const a8 = RTCPeerConnection; const a9 = RTCSessionDescription; const a10 = RTCIceCandidate; const a11 = wifi; const a12 = nearby; const a13 = hotspot; const a14 = window; const a15 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "RTCPeerConnection", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = WifiP2pManager; const a1 = NearbyConnections; const a2 = MCNearbyServiceAdvertiser; const a3 = NEHotspotConfigurationManager; const a4 = RTCPeerConnection; const a5 = wifi; const a6 = nearby; const a7 = hotspot; const a8 = window; const a9 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = WifiP2pManager; const a1 = NearbyConnections; const a2 = MCNearbyServiceAdvertiser; const a3 = NEHotspotConfigurationManager; const a4 = RTCPeerConnection; const a5 = wifi; const a6 = nearby; const a7 = hotspot; const a8 = window; const a9 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "let", "RTCPeerConnection", "let", "RTCSessionDescription", "let", "RTCIceCandidate", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: WifiP2pManager = x; let a1: WifiManager = x; let a2: NsdManager = x; let a3: NearbyConnections = x; let a4: ConnectionsClient = x; let a5: MCNearbyServiceAdvertiser = x; let a6: MCSession = x; let a7: NEHotspotConfigurationManager = x; let a8: RTCPeerConnection = x; let a9: RTCSessionDescription = x; let a10: RTCIceCandidate = x; let a11: wifi = x; let a12: nearby = x; let a13: hotspot = x; let a14: window = x; let a15: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: WifiP2pManager = x; let a1: WifiManager = x; let a2: NsdManager = x; let a3: NearbyConnections = x; let a4: ConnectionsClient = x; let a5: MCNearbyServiceAdvertiser = x; let a6: MCSession = x; let a7: NEHotspotConfigurationManager = x; let a8: RTCPeerConnection = x; let a9: RTCSessionDescription = x; let a10: RTCIceCandidate = x; let a11: wifi = x; let a12: nearby = x; let a13: hotspot = x; let a14: window = x; let a15: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "RTCPeerConnection", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: WifiP2pManager = x; let a1: NearbyConnections = x; let a2: MCNearbyServiceAdvertiser = x; let a3: NEHotspotConfigurationManager = x; let a4: RTCPeerConnection = x; let a5: wifi = x; let a6: nearby = x; let a7: hotspot = x; let a8: window = x; let a9: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: WifiP2pManager = x; let a1: NearbyConnections = x; let a2: MCNearbyServiceAdvertiser = x; let a3: NEHotspotConfigurationManager = x; let a4: RTCPeerConnection = x; let a5: wifi = x; let a6: nearby = x; let a7: hotspot = x; let a8: window = x; let a9: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("val", "WifiP2pManager", "null", "val", "WifiManager", "null", "val", "NsdManager", "null", "val", "NsdServiceInfo", "null", "val", "Nearby", "null", "val", "NearbyConnections", "null", "val", "ConnectionsClient", "null", "val", "AdvertisingOptions", "null", "val", "DiscoveryOptions", "null", "val", "EndpointDiscoveryCallback", "null", "val", "ConnectionLifecycleCallback", "null", "val", "PayloadCallback", "null", "val", "Payload", "null", "val", "ConnectionInfo", "null", "val", "ConnectionResolution", "null", "val", "DiscoveredEndpointInfo", "null", "val", "PayloadTransferUpdate", "null", "val", "WifiP2pDevice", "null", "val", "WifiP2pConfig", "null", "val", "WifiP2pInfo", "null", "val", "WifiP2pGroup", "null", "val", "WifiP2pDeviceList", "null", "val", "WifiP2pWfdInfo", "null", "val", "WifiInfo", "null", "val", "ScanResult", "null", "val", "WifiConfiguration", "null", "val", "WifiNetworkSpecifier", "null", "val", "WifiNetworkSuggestion", "null", "val", "WifiEnterpriseConfig", "null", "val", "SoftApConfiguration", "null", "val", "LocalOnlyHotspotReservation", "null", "val", "WifiAwareManager", "null", "val", "WifiAwareSession", "null", "val", "PublishDiscoverySession", "null", "val", "SubscribeDiscoverySession", "null", "val", "WifiRttManager", "null", "val", "RangingRequest", "null", "val", "RangingResult", "null", "val", "getConnectionsClient", "null", "val", "discoverPeers", "null", "val", "createGroup", "null", "val", "removeGroup", "null", "val", "requestPeers", "null", "val", "requestConnectionInfo", "null", "val", "requestGroupInfo", "null", "val", "cancelConnect", "null", "val", "stopPeerDiscovery", "null", "val", "setDeviceName", "null", "val", "startAdvertising", "null", "val", "startDiscovery", "null", "val", "stopAdvertising", "null", "val", "stopDiscovery", "null", "val", "requestConnection", "null", "val", "acceptConnection", "null", "val", "rejectConnection", "null", "val", "sendPayload", "null", "val", "disconnectFromEndpoint", "null", "val", "stopAllEndpoints", "null", "val", "registerService", "null", "val", "discoverServices", "null", "val", "resolveService", "null", "val", "unregisterService", "null", "val", "stopServiceDiscovery", "null", "val", "startLocalOnlyHotspot", "null", "val", "isWifiEnabled", "null", "val", "setWifiEnabled", "null", "val", "startScan", "null", "val", "getScanResults", "null", "val", "getConnectionInfo", "null", "val", "addNetworkSuggestions", "null", "val", "removeNetworkSuggestions", "null", "val", "getConfiguredNetworks", "null", "val", "getDhcpInfo", "null", "val", "calculateSignalLevel", "null", "val", "is5GHzBandSupported", "null", "val", "isWifiAwareSupported", "null", "val", "WIFI_P2P_STATE_CHANGED_ACTION", "null", "val", "WIFI_P2P_PEERS_CHANGED_ACTION", "null", "val", "WIFI_P2P_CONNECTION_CHANGED_ACTION", "null", "val", "WIFI_P2P_THIS_DEVICE_CHANGED_ACTION", "null", "val", "EXTRA_WIFI_P2P_INFO", "null", "val", "EXTRA_WIFI_P2P_GROUP", "null", "val", "EXTRA_P2P_DEVICE_LIST", "null", "val", "WIFI_STATE_CHANGED_ACTION", "null", "val", "SCAN_RESULTS_AVAILABLE_ACTION", "null", "val", "NETWORK_STATE_CHANGED_ACTION", "null", "val", "SUPPLICANT_STATE_CHANGED_ACTION", "null", "val", "WIFI_STATE_DISABLED", "null", "val", "WIFI_STATE_DISABLING", "null", "val", "WIFI_STATE_ENABLED", "null", "val", "WIFI_STATE_ENABLING", "null", "val", "WIFI_STATE_UNKNOWN", "null", "val", "ACTION_WIFI_NETWORK_SUGGESTION_POST_CONNECTION", "null", "val", "null", "val", "Channel", "null", "val", "Service", "null", "val", "null", "val", "Endpoint", "null", "val", "Session", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: WifiP2pManager = null; val a1: WifiManager = null; val a2: NsdManager = null; val a3: NsdServiceInfo = null; val a4: Nearby = null; val a5: NearbyConnections = null; val a6: ConnectionsClient = null; val a7: AdvertisingOptions = null; val a8: DiscoveryOptions = null; val a9: EndpointDiscoveryCallback = null; val a10: ConnectionLifecycleCallback = null; val a11: PayloadCallback = null; val a12: Payload = null; val a13: ConnectionInfo = null; val a14: ConnectionResolution = null; val a15: DiscoveredEndpointInfo = null; val a16: PayloadTransferUpdate = null; val a17: WifiP2pDevice = null; val a18: WifiP2pConfig = null; val a19: WifiP2pInfo = null; val a20: WifiP2pGroup = null; val a21: WifiP2pDeviceList = null; val a22: WifiP2pWfdInfo = null; val a23: WifiInfo = null; val a24: ScanResult = null; val a25: WifiConfiguration = null; val a26: WifiNetworkSpecifier = null; val a27: WifiNetworkSuggestion = null; val a28: WifiEnterpriseConfig = null; val a29: SoftApConfiguration = null; val a30: LocalOnlyHotspotReservation = null; val a31: WifiAwareManager = null; val a32: WifiAwareSession = null; val a33: PublishDiscoverySession = null; val a34: SubscribeDiscoverySession = null; val a35: WifiRttManager = null; val a36: RangingRequest = null; val a37: RangingResult = null; val a38: getConnectionsClient = null; val a39: discoverPeers = null; val a40: createGroup = null; val a41: removeGroup = null; val a42: requestPeers = null; val a43: requestConnectionInfo = null; val a44: requestGroupInfo = null; val a45: cancelConnect = null; val a46: stopPeerDiscovery = null; val a47: setDeviceName = null; val a48: startAdvertising = null; val a49: startDiscovery = null; val a50: stopAdvertising = null; val a51: stopDiscovery = null; val a52: requestConnection = null; val a53: acceptConnection = null; val a54: rejectConnection = null; val a55: sendPayload = null; val a56: disconnectFromEndpoint = null; val a57: stopAllEndpoints = null; val a58: registerService = null; val a59: discoverServices = null; val a60: resolveService = null; val a61: unregisterService = null; val a62: stopServiceDiscovery = null; val a63: startLocalOnlyHotspot = null; val a64: isWifiEnabled = null; val a65: setWifiEnabled = null; val a66: startScan = null; val a67: getScanResults = null; val a68: getConnectionInfo = null; val a69: addNetworkSuggestions = null; val a70: removeNetworkSuggestions = null; val a71: getConfiguredNetworks = null; val a72: getDhcpInfo = null; val a73: calculateSignalLevel = null; val a74: is5GHzBandSupported = null; val a75: isWifiAwareSupported = null; val a76: WIFI_P2P_STATE_CHANGED_ACTION = null; val a77: WIFI_P2P_PEERS_CHANGED_ACTION = null; val a78: WIFI_P2P_CONNECTION_CHANGED_ACTION = null; val a79: WIFI_P2P_THIS_DEVICE_CHANGED_ACTION = null; val a80: EXTRA_WIFI_P2P_INFO = null; val a81: EXTRA_WIFI_P2P_GROUP = null; val a82: EXTRA_P2P_DEVICE_LIST = null; val a83: WIFI_STATE_CHANGED_ACTION = null; val a84: SCAN_RESULTS_AVAILABLE_ACTION = null; val a85: NETWORK_STATE_CHANGED_ACTION = null; val a86: SUPPLICANT_STATE_CHANGED_ACTION = null; val a87: WIFI_STATE_DISABLED = null; val a88: WIFI_STATE_DISABLING = null; val a89: WIFI_STATE_ENABLED = null; val a90: WIFI_STATE_ENABLING = null; val a91: WIFI_STATE_UNKNOWN = null; val a92: ACTION_WIFI_NETWORK_SUGGESTION_POST_CONNECTION = null; val a93: Strategy = null; val a94: Channel = null; val a95: Service = null; val a96: Peer = null; val a97: Endpoint = null; val a98: Session = null; val a99: wifi = null; val a100: nearby = null; val a101: hotspot = null; val a102: android = null; val a103: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WifiP2pManager = null; val a1: WifiManager = null; val a2: NsdManager = null; val a3: NsdServiceInfo = null; val a4: Nearby = null; val a5: NearbyConnections = null; val a6: ConnectionsClient = null; val a7: AdvertisingOptions = null; val a8: DiscoveryOptions = null; val a9: EndpointDiscoveryCallback = null; val a10: ConnectionLifecycleCallback = null; val a11: PayloadCallback = null; val a12: Payload = null; val a13: ConnectionInfo = null; val a14: ConnectionResolution = null; val a15: DiscoveredEndpointInfo = null; val a16: PayloadTransferUpdate = null; val a17: WifiP2pDevice = null; val a18: WifiP2pConfig = null; val a19: WifiP2pInfo = null; val a20: WifiP2pGroup = null; val a21: WifiP2pDeviceList = null; val a22: WifiP2pWfdInfo = null; val a23: WifiInfo = null; val a24: ScanResult = null; val a25: WifiConfiguration = null; val a26: WifiNetworkSpecifier = null; val a27: WifiNetworkSuggestion = null; val a28: WifiEnterpriseConfig = null; val a29: SoftApConfiguration = null; val a30: LocalOnlyHotspotReservation = null; val a31: WifiAwareManager = null; val a32: WifiAwareSession = null; val a33: PublishDiscoverySession = null; val a34: SubscribeDiscoverySession = null; val a35: WifiRttManager = null; val a36: RangingRequest = null; val a37: RangingResult = null; val a38: getConnectionsClient = null; val a39: discoverPeers = null; val a40: createGroup = null; val a41: removeGroup = null; val a42: requestPeers = null; val a43: requestConnectionInfo = null; val a44: requestGroupInfo = null; val a45: cancelConnect = null; val a46: stopPeerDiscovery = null; val a47: setDeviceName = null; val a48: startAdvertising = null; val a49: startDiscovery = null; val a50: stopAdvertising = null; val a51: stopDiscovery = null; val a52: requestConnection = null; val a53: acceptConnection = null; val a54: rejectConnection = null; val a55: sendPayload = null; val a56: disconnectFromEndpoint = null; val a57: stopAllEndpoints = null; val a58: registerService = null; val a59: discoverServices = null; val a60: resolveService = null; val a61: unregisterService = null; val a62: stopServiceDiscovery = null; val a63: startLocalOnlyHotspot = null; val a64: isWifiEnabled = null; val a65: setWifiEnabled = null; val a66: startScan = null; val a67: getScanResults = null; val a68: getConnectionInfo = null; val a69: addNetworkSuggestions = null; val a70: removeNetworkSuggestions = null; val a71: getConfiguredNetworks = null; val a72: getDhcpInfo = null; val a73: calculateSignalLevel = null; val a74: is5GHzBandSupported = null; val a75: isWifiAwareSupported = null; val a76: WIFI_P2P_STATE_CHANGED_ACTION = null; val a77: WIFI_P2P_PEERS_CHANGED_ACTION = null; val a78: WIFI_P2P_CONNECTION_CHANGED_ACTION = null; val a79: WIFI_P2P_THIS_DEVICE_CHANGED_ACTION = null; val a80: EXTRA_WIFI_P2P_INFO = null; val a81: EXTRA_WIFI_P2P_GROUP = null; val a82: EXTRA_P2P_DEVICE_LIST = null; val a83: WIFI_STATE_CHANGED_ACTION = null; val a84: SCAN_RESULTS_AVAILABLE_ACTION = null; val a85: NETWORK_STATE_CHANGED_ACTION = null; val a86: SUPPLICANT_STATE_CHANGED_ACTION = null; val a87: WIFI_STATE_DISABLED = null; val a88: WIFI_STATE_DISABLING = null; val a89: WIFI_STATE_ENABLED = null; val a90: WIFI_STATE_ENABLING = null; val a91: WIFI_STATE_UNKNOWN = null; val a92: ACTION_WIFI_NETWORK_SUGGESTION_POST_CONNECTION = null; val a93: Strategy = null; val a94: Channel = null; val a95: Service = null; val a96: Peer = null; val a97: Endpoint = null; val a98: Session = null; val a99: wifi = null; val a100: nearby = null; val a101: hotspot = null; val a102: android = null; val a103: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "WifiP2pManager", "null", "val", "WifiManager", "null", "val", "NsdManager", "null", "val", "NearbyConnections", "null", "val", "ConnectionsClient", "null", "val", "WifiAwareManager", "null", "val", "RangingRequest", "null", "val", "discoverPeers", "null", "val", "startAdvertising", "null", "val", "registerService", "null", "val", "WIFI_P2P_STATE_CHANGED_ACTION", "null", "val", "Payload", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: WifiP2pManager = null; val a1: WifiManager = null; val a2: NsdManager = null; val a3: NearbyConnections = null; val a4: ConnectionsClient = null; val a5: WifiAwareManager = null; val a6: RangingRequest = null; val a7: discoverPeers = null; val a8: startAdvertising = null; val a9: registerService = null; val a10: WIFI_P2P_STATE_CHANGED_ACTION = null; val a11: Payload = null; val a12: Strategy = null; val a13: Peer = null; val a14: wifi = null; val a15: android = null; val a16: androidx = null; val a17: nearby = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WifiP2pManager = null; val a1: WifiManager = null; val a2: NsdManager = null; val a3: NearbyConnections = null; val a4: ConnectionsClient = null; val a5: WifiAwareManager = null; val a6: RangingRequest = null; val a7: discoverPeers = null; val a8: startAdvertising = null; val a9: registerService = null; val a10: WIFI_P2P_STATE_CHANGED_ACTION = null; val a11: Payload = null; val a12: Strategy = null; val a13: Peer = null; val a14: wifi = null; val a15: android = null; val a16: androidx = null; val a17: nearby = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("WifiP2pManager", "null", "WifiManager", "null", "NsdManager", "null", "NsdServiceInfo", "null", "Nearby", "null", "NearbyConnections", "null", "ConnectionsClient", "null", "AdvertisingOptions", "null", "DiscoveryOptions", "null", "EndpointDiscoveryCallback", "null", "ConnectionLifecycleCallback", "null", "PayloadCallback", "null", "Payload", "null", "ConnectionInfo", "null", "ConnectionResolution", "null", "DiscoveredEndpointInfo", "null", "PayloadTransferUpdate", "null", "WifiP2pDevice", "null", "WifiP2pConfig", "null", "WifiP2pInfo", "null", "WifiP2pGroup", "null", "WifiP2pDeviceList", "null", "WifiP2pWfdInfo", "null", "WifiInfo", "null", "ScanResult", "null", "WifiConfiguration", "null", "WifiNetworkSpecifier", "null", "WifiNetworkSuggestion", "null", "WifiEnterpriseConfig", "null", "SoftApConfiguration", "null", "LocalOnlyHotspotReservation", "null", "WifiAwareManager", "null", "WifiAwareSession", "null", "PublishDiscoverySession", "null", "SubscribeDiscoverySession", "null", "WifiRttManager", "null", "RangingRequest", "null", "RangingResult", "null", "getConnectionsClient", "null", "discoverPeers", "null", "createGroup", "null", "removeGroup", "null", "requestPeers", "null", "requestConnectionInfo", "null", "requestGroupInfo", "null", "cancelConnect", "null", "stopPeerDiscovery", "null", "setDeviceName", "null", "startAdvertising", "null", "startDiscovery", "null", "stopAdvertising", "null", "stopDiscovery", "null", "requestConnection", "null", "acceptConnection", "null", "rejectConnection", "null", "sendPayload", "null", "disconnectFromEndpoint", "null", "stopAllEndpoints", "null", "registerService", "null", "discoverServices", "null", "resolveService", "null", "unregisterService", "null", "stopServiceDiscovery", "null", "startLocalOnlyHotspot", "null", "isWifiEnabled", "null", "setWifiEnabled", "null", "startScan", "null", "getScanResults", "null", "getConnectionInfo", "null", "addNetworkSuggestions", "null", "removeNetworkSuggestions", "null", "getConfiguredNetworks", "null", "getDhcpInfo", "null", "calculateSignalLevel", "null", "is5GHzBandSupported", "null", "isWifiAwareSupported", "null", "WIFI_P2P_STATE_CHANGED_ACTION", "null", "WIFI_P2P_PEERS_CHANGED_ACTION", "null", "WIFI_P2P_CONNECTION_CHANGED_ACTION", "null", "WIFI_P2P_THIS_DEVICE_CHANGED_ACTION", "null", "EXTRA_WIFI_P2P_INFO", "null", "EXTRA_WIFI_P2P_GROUP", "null", "EXTRA_P2P_DEVICE_LIST", "null", "WIFI_STATE_CHANGED_ACTION", "null", "SCAN_RESULTS_AVAILABLE_ACTION", "null", "NETWORK_STATE_CHANGED_ACTION", "null", "SUPPLICANT_STATE_CHANGED_ACTION", "null", "WIFI_STATE_DISABLED", "null", "WIFI_STATE_DISABLING", "null", "WIFI_STATE_ENABLED", "null", "WIFI_STATE_ENABLING", "null", "WIFI_STATE_UNKNOWN", "null", "ACTION_WIFI_NETWORK_SUGGESTION_POST_CONNECTION", "null", "null", "Channel", "null", "Service", "null", "null", "Endpoint", "null", "Session", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("WifiP2pManager a0 = null; WifiManager a1 = null; NsdManager a2 = null; NsdServiceInfo a3 = null; Nearby a4 = null; NearbyConnections a5 = null; ConnectionsClient a6 = null; AdvertisingOptions a7 = null; DiscoveryOptions a8 = null; EndpointDiscoveryCallback a9 = null; ConnectionLifecycleCallback a10 = null; PayloadCallback a11 = null; Payload a12 = null; ConnectionInfo a13 = null; ConnectionResolution a14 = null; DiscoveredEndpointInfo a15 = null; PayloadTransferUpdate a16 = null; WifiP2pDevice a17 = null; WifiP2pConfig a18 = null; WifiP2pInfo a19 = null; WifiP2pGroup a20 = null; WifiP2pDeviceList a21 = null; WifiP2pWfdInfo a22 = null; WifiInfo a23 = null; ScanResult a24 = null; WifiConfiguration a25 = null; WifiNetworkSpecifier a26 = null; WifiNetworkSuggestion a27 = null; WifiEnterpriseConfig a28 = null; SoftApConfiguration a29 = null; LocalOnlyHotspotReservation a30 = null; WifiAwareManager a31 = null; WifiAwareSession a32 = null; PublishDiscoverySession a33 = null; SubscribeDiscoverySession a34 = null; WifiRttManager a35 = null; RangingRequest a36 = null; RangingResult a37 = null; getConnectionsClient a38 = null; discoverPeers a39 = null; createGroup a40 = null; removeGroup a41 = null; requestPeers a42 = null; requestConnectionInfo a43 = null; requestGroupInfo a44 = null; cancelConnect a45 = null; stopPeerDiscovery a46 = null; setDeviceName a47 = null; startAdvertising a48 = null; startDiscovery a49 = null; stopAdvertising a50 = null; stopDiscovery a51 = null; requestConnection a52 = null; acceptConnection a53 = null; rejectConnection a54 = null; sendPayload a55 = null; disconnectFromEndpoint a56 = null; stopAllEndpoints a57 = null; registerService a58 = null; discoverServices a59 = null; resolveService a60 = null; unregisterService a61 = null; stopServiceDiscovery a62 = null; startLocalOnlyHotspot a63 = null; isWifiEnabled a64 = null; setWifiEnabled a65 = null; startScan a66 = null; getScanResults a67 = null; getConnectionInfo a68 = null; addNetworkSuggestions a69 = null; removeNetworkSuggestions a70 = null; getConfiguredNetworks a71 = null; getDhcpInfo a72 = null; calculateSignalLevel a73 = null; is5GHzBandSupported a74 = null; isWifiAwareSupported a75 = null; WIFI_P2P_STATE_CHANGED_ACTION a76 = null; WIFI_P2P_PEERS_CHANGED_ACTION a77 = null; WIFI_P2P_CONNECTION_CHANGED_ACTION a78 = null; WIFI_P2P_THIS_DEVICE_CHANGED_ACTION a79 = null; EXTRA_WIFI_P2P_INFO a80 = null; EXTRA_WIFI_P2P_GROUP a81 = null; EXTRA_P2P_DEVICE_LIST a82 = null; WIFI_STATE_CHANGED_ACTION a83 = null; SCAN_RESULTS_AVAILABLE_ACTION a84 = null; NETWORK_STATE_CHANGED_ACTION a85 = null; SUPPLICANT_STATE_CHANGED_ACTION a86 = null; WIFI_STATE_DISABLED a87 = null; WIFI_STATE_DISABLING a88 = null; WIFI_STATE_ENABLED a89 = null; WIFI_STATE_ENABLING a90 = null; WIFI_STATE_UNKNOWN a91 = null; ACTION_WIFI_NETWORK_SUGGESTION_POST_CONNECTION a92 = null; Strategy a93 = null; Channel a94 = null; Service a95 = null; Peer a96 = null; Endpoint a97 = null; Session a98 = null; wifi a99 = null; nearby a100 = null; hotspot a101 = null; android a102 = null; androidx a103 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("WifiP2pManager a0 = null; WifiManager a1 = null; NsdManager a2 = null; NsdServiceInfo a3 = null; Nearby a4 = null; NearbyConnections a5 = null; ConnectionsClient a6 = null; AdvertisingOptions a7 = null; DiscoveryOptions a8 = null; EndpointDiscoveryCallback a9 = null; ConnectionLifecycleCallback a10 = null; PayloadCallback a11 = null; Payload a12 = null; ConnectionInfo a13 = null; ConnectionResolution a14 = null; DiscoveredEndpointInfo a15 = null; PayloadTransferUpdate a16 = null; WifiP2pDevice a17 = null; WifiP2pConfig a18 = null; WifiP2pInfo a19 = null; WifiP2pGroup a20 = null; WifiP2pDeviceList a21 = null; WifiP2pWfdInfo a22 = null; WifiInfo a23 = null; ScanResult a24 = null; WifiConfiguration a25 = null; WifiNetworkSpecifier a26 = null; WifiNetworkSuggestion a27 = null; WifiEnterpriseConfig a28 = null; SoftApConfiguration a29 = null; LocalOnlyHotspotReservation a30 = null; WifiAwareManager a31 = null; WifiAwareSession a32 = null; PublishDiscoverySession a33 = null; SubscribeDiscoverySession a34 = null; WifiRttManager a35 = null; RangingRequest a36 = null; RangingResult a37 = null; getConnectionsClient a38 = null; discoverPeers a39 = null; createGroup a40 = null; removeGroup a41 = null; requestPeers a42 = null; requestConnectionInfo a43 = null; requestGroupInfo a44 = null; cancelConnect a45 = null; stopPeerDiscovery a46 = null; setDeviceName a47 = null; startAdvertising a48 = null; startDiscovery a49 = null; stopAdvertising a50 = null; stopDiscovery a51 = null; requestConnection a52 = null; acceptConnection a53 = null; rejectConnection a54 = null; sendPayload a55 = null; disconnectFromEndpoint a56 = null; stopAllEndpoints a57 = null; registerService a58 = null; discoverServices a59 = null; resolveService a60 = null; unregisterService a61 = null; stopServiceDiscovery a62 = null; startLocalOnlyHotspot a63 = null; isWifiEnabled a64 = null; setWifiEnabled a65 = null; startScan a66 = null; getScanResults a67 = null; getConnectionInfo a68 = null; addNetworkSuggestions a69 = null; removeNetworkSuggestions a70 = null; getConfiguredNetworks a71 = null; getDhcpInfo a72 = null; calculateSignalLevel a73 = null; is5GHzBandSupported a74 = null; isWifiAwareSupported a75 = null; WIFI_P2P_STATE_CHANGED_ACTION a76 = null; WIFI_P2P_PEERS_CHANGED_ACTION a77 = null; WIFI_P2P_CONNECTION_CHANGED_ACTION a78 = null; WIFI_P2P_THIS_DEVICE_CHANGED_ACTION a79 = null; EXTRA_WIFI_P2P_INFO a80 = null; EXTRA_WIFI_P2P_GROUP a81 = null; EXTRA_P2P_DEVICE_LIST a82 = null; WIFI_STATE_CHANGED_ACTION a83 = null; SCAN_RESULTS_AVAILABLE_ACTION a84 = null; NETWORK_STATE_CHANGED_ACTION a85 = null; SUPPLICANT_STATE_CHANGED_ACTION a86 = null; WIFI_STATE_DISABLED a87 = null; WIFI_STATE_DISABLING a88 = null; WIFI_STATE_ENABLED a89 = null; WIFI_STATE_ENABLING a90 = null; WIFI_STATE_UNKNOWN a91 = null; ACTION_WIFI_NETWORK_SUGGESTION_POST_CONNECTION a92 = null; Strategy a93 = null; Channel a94 = null; Service a95 = null; Peer a96 = null; Endpoint a97 = null; Session a98 = null; wifi a99 = null; nearby a100 = null; hotspot a101 = null; android a102 = null; androidx a103 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("WifiP2pManager", "null", "WifiManager", "null", "NsdManager", "null", "NearbyConnections", "null", "ConnectionsClient", "null", "WifiAwareManager", "null", "RangingRequest", "null", "discoverPeers", "null", "startAdvertising", "null", "registerService", "null", "WIFI_P2P_STATE_CHANGED_ACTION", "null", "Payload", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("WifiP2pManager a0 = null; WifiManager a1 = null; NsdManager a2 = null; NearbyConnections a3 = null; ConnectionsClient a4 = null; WifiAwareManager a5 = null; RangingRequest a6 = null; discoverPeers a7 = null; startAdvertising a8 = null; registerService a9 = null; WIFI_P2P_STATE_CHANGED_ACTION a10 = null; Payload a11 = null; Strategy a12 = null; Peer a13 = null; wifi a14 = null; android a15 = null; androidx a16 = null; nearby a17 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("WifiP2pManager a0 = null; WifiManager a1 = null; NsdManager a2 = null; NearbyConnections a3 = null; ConnectionsClient a4 = null; WifiAwareManager a5 = null; RangingRequest a6 = null; discoverPeers a7 = null; startAdvertising a8 = null; registerService a9 = null; WIFI_P2P_STATE_CHANGED_ACTION a10 = null; Payload a11 = null; Strategy a12 = null; Peer a13 = null; wifi a14 = null; android a15 = null; androidx a16 = null; nearby a17 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("MCNearbyServiceAdvertiser", "nil", "MCNearbyServiceBrowser", "nil", "MCSession", "nil", "MCPeerID", "nil", "MCSessionState", "nil", "MCAdvertiserAssistant", "nil", "MCBrowserViewController", "nil", "MCEncryptionPreference", "nil", "NEHotspotConfigurationManager", "nil", "NEHotspotConfiguration", "nil", "NEHotspotNetwork", "nil", "NEHotspotHelper", "nil", "NEHotspotEAPSettings", "nil", "NEHotspotHS20Settings", "nil", "NEHotspotHelperCommand", "nil", "NEHotspotHelperResponse", "nil", "startAdvertisingPeer", "nil", "stopAdvertisingPeer", "nil", "startBrowsingForPeers", "nil", "stopBrowsingForPeers", "nil", "invitePeer", "nil", "connectedPeers", "nil", "myPeerID", "nil", "discoveryInfo", "nil", "maximumNumberOfPeers", "nil", "encryptionPreference", "nil", "initWithPeer", "nil", "initWithDisplayName", "nil", "initWithServiceType", "nil", "sendDataToPeers", "nil", "applyConfiguration", "nil", "removeConfigurationForSSID", "nil", "getConfiguredSSIDsWithCompletionHandler", "nil", "fetchCurrentWithCompletionHandler", "nil", "initWithSSID", "nil", "initWithSSIDAndPassphrase", "nil", "initWithEAPSettings", "nil", "initWithHS20Settings", "nil", "didReceiveInvitationFromPeer", "nil", "foundPeer", "nil", "lostPeer", "nil", "browserViewControllerDidFinish", "nil", "browserViewControllerWasCancelled", "nil", "MCSessionStateNotConnected", "nil", "MCSessionStateConnecting", "nil", "MCSessionStateConnected", "nil", "MCEncryptionNone", "nil", "MCEncryptionOptional", "nil", "MCEncryptionRequired", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("MCNearbyServiceAdvertiser *a0 = nil; MCNearbyServiceBrowser *a1 = nil; MCSession *a2 = nil; MCPeerID *a3 = nil; MCSessionState *a4 = nil; MCAdvertiserAssistant *a5 = nil; MCBrowserViewController *a6 = nil; MCEncryptionPreference *a7 = nil; NEHotspotConfigurationManager *a8 = nil; NEHotspotConfiguration *a9 = nil; NEHotspotNetwork *a10 = nil; NEHotspotHelper *a11 = nil; NEHotspotEAPSettings *a12 = nil; NEHotspotHS20Settings *a13 = nil; NEHotspotHelperCommand *a14 = nil; NEHotspotHelperResponse *a15 = nil; startAdvertisingPeer *a16 = nil; stopAdvertisingPeer *a17 = nil; startBrowsingForPeers *a18 = nil; stopBrowsingForPeers *a19 = nil; invitePeer *a20 = nil; connectedPeers *a21 = nil; myPeerID *a22 = nil; discoveryInfo *a23 = nil; maximumNumberOfPeers *a24 = nil; encryptionPreference *a25 = nil; initWithPeer *a26 = nil; initWithDisplayName *a27 = nil; initWithServiceType *a28 = nil; sendDataToPeers *a29 = nil; applyConfiguration *a30 = nil; removeConfigurationForSSID *a31 = nil; getConfiguredSSIDsWithCompletionHandler *a32 = nil; fetchCurrentWithCompletionHandler *a33 = nil; initWithSSID *a34 = nil; initWithSSIDAndPassphrase *a35 = nil; initWithEAPSettings *a36 = nil; initWithHS20Settings *a37 = nil; didReceiveInvitationFromPeer *a38 = nil; foundPeer *a39 = nil; lostPeer *a40 = nil; browserViewControllerDidFinish *a41 = nil; browserViewControllerWasCancelled *a42 = nil; MCSessionStateNotConnected *a43 = nil; MCSessionStateConnecting *a44 = nil; MCSessionStateConnected *a45 = nil; MCEncryptionNone *a46 = nil; MCEncryptionOptional *a47 = nil; MCEncryptionRequired *a48 = nil; Session *a49 = nil; Peer *a50 = nil; Browser *a51 = nil; Listener *a52 = nil; Connection *a53 = nil; Endpoint *a54 = nil; wifi *a55 = nil; nearby *a56 = nil; hotspot *a57 = nil; multipeer *a58 = nil; networkextension *a59 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("MCNearbyServiceAdvertiser *a0 = nil; MCNearbyServiceBrowser *a1 = nil; MCSession *a2 = nil; MCPeerID *a3 = nil; MCSessionState *a4 = nil; MCAdvertiserAssistant *a5 = nil; MCBrowserViewController *a6 = nil; MCEncryptionPreference *a7 = nil; NEHotspotConfigurationManager *a8 = nil; NEHotspotConfiguration *a9 = nil; NEHotspotNetwork *a10 = nil; NEHotspotHelper *a11 = nil; NEHotspotEAPSettings *a12 = nil; NEHotspotHS20Settings *a13 = nil; NEHotspotHelperCommand *a14 = nil; NEHotspotHelperResponse *a15 = nil; startAdvertisingPeer *a16 = nil; stopAdvertisingPeer *a17 = nil; startBrowsingForPeers *a18 = nil; stopBrowsingForPeers *a19 = nil; invitePeer *a20 = nil; connectedPeers *a21 = nil; myPeerID *a22 = nil; discoveryInfo *a23 = nil; maximumNumberOfPeers *a24 = nil; encryptionPreference *a25 = nil; initWithPeer *a26 = nil; initWithDisplayName *a27 = nil; initWithServiceType *a28 = nil; sendDataToPeers *a29 = nil; applyConfiguration *a30 = nil; removeConfigurationForSSID *a31 = nil; getConfiguredSSIDsWithCompletionHandler *a32 = nil; fetchCurrentWithCompletionHandler *a33 = nil; initWithSSID *a34 = nil; initWithSSIDAndPassphrase *a35 = nil; initWithEAPSettings *a36 = nil; initWithHS20Settings *a37 = nil; didReceiveInvitationFromPeer *a38 = nil; foundPeer *a39 = nil; lostPeer *a40 = nil; browserViewControllerDidFinish *a41 = nil; browserViewControllerWasCancelled *a42 = nil; MCSessionStateNotConnected *a43 = nil; MCSessionStateConnecting *a44 = nil; MCSessionStateConnected *a45 = nil; MCEncryptionNone *a46 = nil; MCEncryptionOptional *a47 = nil; MCEncryptionRequired *a48 = nil; Session *a49 = nil; Peer *a50 = nil; Browser *a51 = nil; Listener *a52 = nil; Connection *a53 = nil; Endpoint *a54 = nil; wifi *a55 = nil; nearby *a56 = nil; hotspot *a57 = nil; multipeer *a58 = nil; networkextension *a59 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("MCNearbyServiceAdvertiser", "nil", "MCNearbyServiceBrowser", "nil", "MCSession", "nil", "NEHotspotConfigurationManager", "nil", "NEHotspotNetwork", "nil", "startAdvertisingPeer", "nil", "applyConfiguration", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("MCNearbyServiceAdvertiser *a0 = nil; MCNearbyServiceBrowser *a1 = nil; MCSession *a2 = nil; NEHotspotConfigurationManager *a3 = nil; NEHotspotNetwork *a4 = nil; startAdvertisingPeer *a5 = nil; applyConfiguration *a6 = nil; Session *a7 = nil; Peer *a8 = nil; wifi *a9 = nil; multipeer *a10 = nil; networkextension *a11 = nil; nearby *a12 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("MCNearbyServiceAdvertiser *a0 = nil; MCNearbyServiceBrowser *a1 = nil; MCSession *a2 = nil; NEHotspotConfigurationManager *a3 = nil; NEHotspotNetwork *a4 = nil; startAdvertisingPeer *a5 = nil; applyConfiguration *a6 = nil; Session *a7 = nil; Peer *a8 = nil; wifi *a9 = nil; multipeer *a10 = nil; networkextension *a11 = nil; nearby *a12 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun nearby369DartCsHtmlPythonConfirm() {
        // v0.1.369 nearby audit: Dart WifiP2pManager stays plain, C# WifiP2pManager stays plain; HTML data-nearby and lang dye as before, Python WifiP2pManager stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: WifiP2pManager = x; var a1: WifiManager = x; var a2: NsdManager = x; var a3: NearbyConnections = x; var a4: ConnectionsClient = x; var a5: MCNearbyServiceAdvertiser = x; var a6: MCSession = x; var a7: NEHotspotConfigurationManager = x; var a8: wifi = x; var a9: nearby = x; var a10: hotspot = x; var a11: flutter = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WifiP2pManager = x; var a1: WifiManager = x; var a2: NsdManager = x; var a3: NearbyConnections = x; var a4: ConnectionsClient = x; var a5: MCNearbyServiceAdvertiser = x; var a6: MCSession = x; var a7: NEHotspotConfigurationManager = x; var a8: wifi = x; var a9: nearby = x; var a10: hotspot = x; var a11: flutter = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: WifiP2pManager = x; var a1: NearbyConnections = x; var a2: MCNearbyServiceAdvertiser = x; var a3: NEHotspotConfigurationManager = x; var a4: wifi = x; var a5: nearby = x; var a6: hotspot = x; var a7: flutter = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WifiP2pManager = x; var a1: NearbyConnections = x; var a2: MCNearbyServiceAdvertiser = x; var a3: NEHotspotConfigurationManager = x; var a4: wifi = x; var a5: nearby = x; var a6: hotspot = x; var a7: flutter = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "PeerFinder", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("WifiP2pManager a0 = null; WifiManager a1 = null; NsdManager a2 = null; NearbyConnections a3 = null; ConnectionsClient a4 = null; MCNearbyServiceAdvertiser a5 = null; MCSession a6 = null; NEHotspotConfigurationManager a7 = null; PeerFinder a8 = null; WiFiDirectDevice a9 = null; WiFiDirectAdvertisementPublisher a10 = null; wifi a11 = null; nearby a12 = null; hotspot a13 = null; windows a14 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("WifiP2pManager a0 = null; WifiManager a1 = null; NsdManager a2 = null; NearbyConnections a3 = null; ConnectionsClient a4 = null; MCNearbyServiceAdvertiser a5 = null; MCSession a6 = null; NEHotspotConfigurationManager a7 = null; PeerFinder a8 = null; WiFiDirectDevice a9 = null; WiFiDirectAdvertisementPublisher a10 = null; wifi a11 = null; nearby a12 = null; hotspot a13 = null; windows a14 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "PeerFinder", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("WifiP2pManager a0 = null; NearbyConnections a1 = null; MCNearbyServiceAdvertiser a2 = null; NEHotspotConfigurationManager a3 = null; PeerFinder a4 = null; WiFiDirectDevice a5 = null; windows a6 = null; wifi a7 = null; nearby a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("WifiP2pManager a0 = null; NearbyConnections a1 = null; MCNearbyServiceAdvertiser a2 = null; NEHotspotConfigurationManager a3 = null; PeerFinder a4 = null; WiFiDirectDevice a5 = null; windows a6 = null; wifi a7 = null; nearby a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-nearby", "lang", "</div", "<script", "</script"),
            keywords("<div data-nearby=\"app\" lang=\"en\"></div><script>const a = wifi;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-nearby=\"app\" lang=\"en\"></div><script>const a = wifi;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-nearby", "lang", "</div"),
            keywords("<div data-nearby=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-nearby=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = WifiP2pManager\nb = NearbyConnections\nc = MCNearbyServiceAdvertiser\nd = NEHotspotConfigurationManager\ne = wifi\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WifiP2pManager\nb = NearbyConnections\nc = MCNearbyServiceAdvertiser\nd = NEHotspotConfigurationManager\ne = wifi\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = WifiP2pManager\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WifiP2pManager\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: WifiP2pManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: WifiP2pManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 369\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 369\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 369\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 369\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = WifiP2pManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WifiP2pManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 369; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 369; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 369\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 369\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 369\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 369\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 369; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 369; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 369; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 369; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            listOf("inc", "eax", "ret"),
            keywords("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            strings("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            keywords("WifiP2pManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("WifiP2pManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("WifiP2pManagerManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("WifiP2pManagerManager true", SyntaxLanguage.PLAIN)
        )
    }
}
