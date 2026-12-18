package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageVpnTest: VPN service audit
 * tests in v0.1.374 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in their own
 * class). */
class SyntaxLanguageVpnTest {

    @Test
    fun vpn374KotlinJavaScala() {
        // v0.1.374 vpn audit: Kotlin VpnManager and addRoute, Java VpnProfileState, Scala VpnManager, VpnService dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "VpnService", "val", "VpnManager", "val", "Builder", "val", "VpnProfileState", "val", "PlatformVpnProfile", "val", "Ikev2VpnProfile", "val", "val", "val", "setUnderlyingNetworks", "val", "isAlwaysOn", "val", "isLockdownEnabled", "val", "getAlwaysOnVpnPackage", "val", "onRevoke", "val", "setSession", "val", "setMtu", "val", "addAddress", "val", "addRoute", "val", "addDnsServer", "val", "addSearchDomain", "val", "addAllowedApplication", "val", "addDisallowedApplication", "val", "allowFamily", "val", "allowBypass", "val", "setBlocking", "val", "setConfigureIntent", "val", "val", "setMetered", "val", "excludeRoute", "val", "startVpnProfile", "val", "stopVpnProfile", "val", "provisionVpnProfile", "val", "deleteVpnProfile", "val", "getProvisionedVpnProfileState", "val", "setAppExclusionList", "val", "getAppExclusionList", "val", "SERVICE_INTERFACE", "val", "BIND_VPN_SERVICE", "val", "TRANSPORT_VPN", "val", "NET_CAPABILITY_NOT_VPN", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: VpnService = x; val a1: VpnManager = x; val a2: Builder = x; val a3: VpnProfileState = x; val a4: PlatformVpnProfile = x; val a5: Ikev2VpnProfile = x; val a6: prepare = x; val a7: protect = x; val a8: setUnderlyingNetworks = x; val a9: isAlwaysOn = x; val a10: isLockdownEnabled = x; val a11: getAlwaysOnVpnPackage = x; val a12: onRevoke = x; val a13: setSession = x; val a14: setMtu = x; val a15: addAddress = x; val a16: addRoute = x; val a17: addDnsServer = x; val a18: addSearchDomain = x; val a19: addAllowedApplication = x; val a20: addDisallowedApplication = x; val a21: allowFamily = x; val a22: allowBypass = x; val a23: setBlocking = x; val a24: setConfigureIntent = x; val a25: establish = x; val a26: setMetered = x; val a27: excludeRoute = x; val a28: startVpnProfile = x; val a29: stopVpnProfile = x; val a30: provisionVpnProfile = x; val a31: deleteVpnProfile = x; val a32: getProvisionedVpnProfileState = x; val a33: setAppExclusionList = x; val a34: getAppExclusionList = x; val a35: SERVICE_INTERFACE = x; val a36: BIND_VPN_SERVICE = x; val a37: TRANSPORT_VPN = x; val a38: NET_CAPABILITY_NOT_VPN = x; val a39: vpn = x; val a40: tunnel = x; val a41: android = x; val a42: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: VpnService = x; val a1: VpnManager = x; val a2: Builder = x; val a3: VpnProfileState = x; val a4: PlatformVpnProfile = x; val a5: Ikev2VpnProfile = x; val a6: prepare = x; val a7: protect = x; val a8: setUnderlyingNetworks = x; val a9: isAlwaysOn = x; val a10: isLockdownEnabled = x; val a11: getAlwaysOnVpnPackage = x; val a12: onRevoke = x; val a13: setSession = x; val a14: setMtu = x; val a15: addAddress = x; val a16: addRoute = x; val a17: addDnsServer = x; val a18: addSearchDomain = x; val a19: addAllowedApplication = x; val a20: addDisallowedApplication = x; val a21: allowFamily = x; val a22: allowBypass = x; val a23: setBlocking = x; val a24: setConfigureIntent = x; val a25: establish = x; val a26: setMetered = x; val a27: excludeRoute = x; val a28: startVpnProfile = x; val a29: stopVpnProfile = x; val a30: provisionVpnProfile = x; val a31: deleteVpnProfile = x; val a32: getProvisionedVpnProfileState = x; val a33: setAppExclusionList = x; val a34: getAppExclusionList = x; val a35: SERVICE_INTERFACE = x; val a36: BIND_VPN_SERVICE = x; val a37: TRANSPORT_VPN = x; val a38: NET_CAPABILITY_NOT_VPN = x; val a39: vpn = x; val a40: tunnel = x; val a41: android = x; val a42: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "VpnService", "val", "VpnManager", "val", "ConnectivityManager", "val", "NetworkCapabilities", "val", "LinkProperties", "val", "IpPrefix", "val", "RouteInfo", "val", "TYPE_VPN", "val", "TYPE_IKEV2_IPSEC_USER_PASS", "val", "TYPE_IKEV2_IPSEC_PSK", "val", "TYPE_IKEV2_IPSEC_RSA", "val", "EXTRA_VPN_PROFILE_NAME", "val", "getActiveVpnInfo", "val", "VpnInfo", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: VpnService = x; val a1: VpnManager = x; val a2: ConnectivityManager = x; val a3: NetworkCapabilities = x; val a4: LinkProperties = x; val a5: IpPrefix = x; val a6: RouteInfo = x; val a7: TYPE_VPN = x; val a8: TYPE_IKEV2_IPSEC_USER_PASS = x; val a9: TYPE_IKEV2_IPSEC_PSK = x; val a10: TYPE_IKEV2_IPSEC_RSA = x; val a11: EXTRA_VPN_PROFILE_NAME = x; val a12: getActiveVpnInfo = x; val a13: VpnInfo = x; val a14: vpn = x; val a15: tunnel = x; val a16: android = x; val a17: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: VpnService = x; val a1: VpnManager = x; val a2: ConnectivityManager = x; val a3: NetworkCapabilities = x; val a4: LinkProperties = x; val a5: IpPrefix = x; val a6: RouteInfo = x; val a7: TYPE_VPN = x; val a8: TYPE_IKEV2_IPSEC_USER_PASS = x; val a9: TYPE_IKEV2_IPSEC_PSK = x; val a10: TYPE_IKEV2_IPSEC_RSA = x; val a11: EXTRA_VPN_PROFILE_NAME = x; val a12: getActiveVpnInfo = x; val a13: VpnInfo = x; val a14: vpn = x; val a15: tunnel = x; val a16: android = x; val a17: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("VpnService", "null", "VpnManager", "null", "Builder", "null", "VpnProfileState", "null", "PlatformVpnProfile", "null", "Ikev2VpnProfile", "null", "null", "null", "setUnderlyingNetworks", "null", "isAlwaysOn", "null", "isLockdownEnabled", "null", "getAlwaysOnVpnPackage", "null", "onRevoke", "null", "setSession", "null", "setMtu", "null", "addAddress", "null", "addRoute", "null", "addDnsServer", "null", "addSearchDomain", "null", "addAllowedApplication", "null", "addDisallowedApplication", "null", "allowFamily", "null", "allowBypass", "null", "setBlocking", "null", "setConfigureIntent", "null", "null", "setMetered", "null", "excludeRoute", "null", "startVpnProfile", "null", "stopVpnProfile", "null", "provisionVpnProfile", "null", "deleteVpnProfile", "null", "getProvisionedVpnProfileState", "null", "setAppExclusionList", "null", "getAppExclusionList", "null", "SERVICE_INTERFACE", "null", "BIND_VPN_SERVICE", "null", "TRANSPORT_VPN", "null", "NET_CAPABILITY_NOT_VPN", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("VpnService a0 = null; VpnManager a1 = null; Builder a2 = null; VpnProfileState a3 = null; PlatformVpnProfile a4 = null; Ikev2VpnProfile a5 = null; prepare a6 = null; protect a7 = null; setUnderlyingNetworks a8 = null; isAlwaysOn a9 = null; isLockdownEnabled a10 = null; getAlwaysOnVpnPackage a11 = null; onRevoke a12 = null; setSession a13 = null; setMtu a14 = null; addAddress a15 = null; addRoute a16 = null; addDnsServer a17 = null; addSearchDomain a18 = null; addAllowedApplication a19 = null; addDisallowedApplication a20 = null; allowFamily a21 = null; allowBypass a22 = null; setBlocking a23 = null; setConfigureIntent a24 = null; establish a25 = null; setMetered a26 = null; excludeRoute a27 = null; startVpnProfile a28 = null; stopVpnProfile a29 = null; provisionVpnProfile a30 = null; deleteVpnProfile a31 = null; getProvisionedVpnProfileState a32 = null; setAppExclusionList a33 = null; getAppExclusionList a34 = null; SERVICE_INTERFACE a35 = null; BIND_VPN_SERVICE a36 = null; TRANSPORT_VPN a37 = null; NET_CAPABILITY_NOT_VPN a38 = null; vpn a39 = null; tunnel a40 = null; android a41 = null; androidx a42 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("VpnService a0 = null; VpnManager a1 = null; Builder a2 = null; VpnProfileState a3 = null; PlatformVpnProfile a4 = null; Ikev2VpnProfile a5 = null; prepare a6 = null; protect a7 = null; setUnderlyingNetworks a8 = null; isAlwaysOn a9 = null; isLockdownEnabled a10 = null; getAlwaysOnVpnPackage a11 = null; onRevoke a12 = null; setSession a13 = null; setMtu a14 = null; addAddress a15 = null; addRoute a16 = null; addDnsServer a17 = null; addSearchDomain a18 = null; addAllowedApplication a19 = null; addDisallowedApplication a20 = null; allowFamily a21 = null; allowBypass a22 = null; setBlocking a23 = null; setConfigureIntent a24 = null; establish a25 = null; setMetered a26 = null; excludeRoute a27 = null; startVpnProfile a28 = null; stopVpnProfile a29 = null; provisionVpnProfile a30 = null; deleteVpnProfile a31 = null; getProvisionedVpnProfileState a32 = null; setAppExclusionList a33 = null; getAppExclusionList a34 = null; SERVICE_INTERFACE a35 = null; BIND_VPN_SERVICE a36 = null; TRANSPORT_VPN a37 = null; NET_CAPABILITY_NOT_VPN a38 = null; vpn a39 = null; tunnel a40 = null; android a41 = null; androidx a42 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("VpnService", "null", "VpnManager", "null", "ConnectivityManager", "null", "NetworkCapabilities", "null", "LinkProperties", "null", "IpPrefix", "null", "RouteInfo", "null", "TYPE_VPN", "null", "TYPE_IKEV2_IPSEC_USER_PASS", "null", "TYPE_IKEV2_IPSEC_PSK", "null", "TYPE_IKEV2_IPSEC_RSA", "null", "EXTRA_VPN_PROFILE_NAME", "null", "getActiveVpnInfo", "null", "VpnInfo", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("VpnService a0 = null; VpnManager a1 = null; ConnectivityManager a2 = null; NetworkCapabilities a3 = null; LinkProperties a4 = null; IpPrefix a5 = null; RouteInfo a6 = null; TYPE_VPN a7 = null; TYPE_IKEV2_IPSEC_USER_PASS a8 = null; TYPE_IKEV2_IPSEC_PSK a9 = null; TYPE_IKEV2_IPSEC_RSA a10 = null; EXTRA_VPN_PROFILE_NAME a11 = null; getActiveVpnInfo a12 = null; VpnInfo a13 = null; vpn a14 = null; tunnel a15 = null; android a16 = null; androidx a17 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("VpnService a0 = null; VpnManager a1 = null; ConnectivityManager a2 = null; NetworkCapabilities a3 = null; LinkProperties a4 = null; IpPrefix a5 = null; RouteInfo a6 = null; TYPE_VPN a7 = null; TYPE_IKEV2_IPSEC_USER_PASS a8 = null; TYPE_IKEV2_IPSEC_PSK a9 = null; TYPE_IKEV2_IPSEC_RSA a10 = null; EXTRA_VPN_PROFILE_NAME a11 = null; getActiveVpnInfo a12 = null; VpnInfo a13 = null; vpn a14 = null; tunnel a15 = null; android a16 = null; androidx a17 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "VpnService", "null", "val", "VpnManager", "null", "val", "Builder", "null", "val", "VpnProfileState", "null", "val", "PlatformVpnProfile", "null", "val", "Ikev2VpnProfile", "null", "val", "null", "val", "null", "val", "setUnderlyingNetworks", "null", "val", "isAlwaysOn", "null", "val", "isLockdownEnabled", "null", "val", "getAlwaysOnVpnPackage", "null", "val", "onRevoke", "null", "val", "setSession", "null", "val", "setMtu", "null", "val", "addAddress", "null", "val", "addRoute", "null", "val", "addDnsServer", "null", "val", "addSearchDomain", "null", "val", "addAllowedApplication", "null", "val", "addDisallowedApplication", "null", "val", "allowFamily", "null", "val", "allowBypass", "null", "val", "setBlocking", "null", "val", "setConfigureIntent", "null", "val", "null", "val", "setMetered", "null", "val", "excludeRoute", "null", "val", "startVpnProfile", "null", "val", "stopVpnProfile", "null", "val", "provisionVpnProfile", "null", "val", "deleteVpnProfile", "null", "val", "getProvisionedVpnProfileState", "null", "val", "setAppExclusionList", "null", "val", "getAppExclusionList", "null", "val", "SERVICE_INTERFACE", "null", "val", "BIND_VPN_SERVICE", "null", "val", "TRANSPORT_VPN", "null", "val", "NET_CAPABILITY_NOT_VPN", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: VpnService = null; val a1: VpnManager = null; val a2: Builder = null; val a3: VpnProfileState = null; val a4: PlatformVpnProfile = null; val a5: Ikev2VpnProfile = null; val a6: prepare = null; val a7: protect = null; val a8: setUnderlyingNetworks = null; val a9: isAlwaysOn = null; val a10: isLockdownEnabled = null; val a11: getAlwaysOnVpnPackage = null; val a12: onRevoke = null; val a13: setSession = null; val a14: setMtu = null; val a15: addAddress = null; val a16: addRoute = null; val a17: addDnsServer = null; val a18: addSearchDomain = null; val a19: addAllowedApplication = null; val a20: addDisallowedApplication = null; val a21: allowFamily = null; val a22: allowBypass = null; val a23: setBlocking = null; val a24: setConfigureIntent = null; val a25: establish = null; val a26: setMetered = null; val a27: excludeRoute = null; val a28: startVpnProfile = null; val a29: stopVpnProfile = null; val a30: provisionVpnProfile = null; val a31: deleteVpnProfile = null; val a32: getProvisionedVpnProfileState = null; val a33: setAppExclusionList = null; val a34: getAppExclusionList = null; val a35: SERVICE_INTERFACE = null; val a36: BIND_VPN_SERVICE = null; val a37: TRANSPORT_VPN = null; val a38: NET_CAPABILITY_NOT_VPN = null; val a39: vpn = null; val a40: tunnel = null; val a41: android = null; val a42: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: VpnService = null; val a1: VpnManager = null; val a2: Builder = null; val a3: VpnProfileState = null; val a4: PlatformVpnProfile = null; val a5: Ikev2VpnProfile = null; val a6: prepare = null; val a7: protect = null; val a8: setUnderlyingNetworks = null; val a9: isAlwaysOn = null; val a10: isLockdownEnabled = null; val a11: getAlwaysOnVpnPackage = null; val a12: onRevoke = null; val a13: setSession = null; val a14: setMtu = null; val a15: addAddress = null; val a16: addRoute = null; val a17: addDnsServer = null; val a18: addSearchDomain = null; val a19: addAllowedApplication = null; val a20: addDisallowedApplication = null; val a21: allowFamily = null; val a22: allowBypass = null; val a23: setBlocking = null; val a24: setConfigureIntent = null; val a25: establish = null; val a26: setMetered = null; val a27: excludeRoute = null; val a28: startVpnProfile = null; val a29: stopVpnProfile = null; val a30: provisionVpnProfile = null; val a31: deleteVpnProfile = null; val a32: getProvisionedVpnProfileState = null; val a33: setAppExclusionList = null; val a34: getAppExclusionList = null; val a35: SERVICE_INTERFACE = null; val a36: BIND_VPN_SERVICE = null; val a37: TRANSPORT_VPN = null; val a38: NET_CAPABILITY_NOT_VPN = null; val a39: vpn = null; val a40: tunnel = null; val a41: android = null; val a42: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "VpnService", "null", "val", "VpnManager", "null", "val", "ConnectivityManager", "null", "val", "NetworkCapabilities", "null", "val", "LinkProperties", "null", "val", "IpPrefix", "null", "val", "RouteInfo", "null", "val", "TYPE_VPN", "null", "val", "TYPE_IKEV2_IPSEC_USER_PASS", "null", "val", "TYPE_IKEV2_IPSEC_PSK", "null", "val", "TYPE_IKEV2_IPSEC_RSA", "null", "val", "EXTRA_VPN_PROFILE_NAME", "null", "val", "getActiveVpnInfo", "null", "val", "VpnInfo", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: VpnService = null; val a1: VpnManager = null; val a2: ConnectivityManager = null; val a3: NetworkCapabilities = null; val a4: LinkProperties = null; val a5: IpPrefix = null; val a6: RouteInfo = null; val a7: TYPE_VPN = null; val a8: TYPE_IKEV2_IPSEC_USER_PASS = null; val a9: TYPE_IKEV2_IPSEC_PSK = null; val a10: TYPE_IKEV2_IPSEC_RSA = null; val a11: EXTRA_VPN_PROFILE_NAME = null; val a12: getActiveVpnInfo = null; val a13: VpnInfo = null; val a14: vpn = null; val a15: tunnel = null; val a16: android = null; val a17: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: VpnService = null; val a1: VpnManager = null; val a2: ConnectivityManager = null; val a3: NetworkCapabilities = null; val a4: LinkProperties = null; val a5: IpPrefix = null; val a6: RouteInfo = null; val a7: TYPE_VPN = null; val a8: TYPE_IKEV2_IPSEC_USER_PASS = null; val a9: TYPE_IKEV2_IPSEC_PSK = null; val a10: TYPE_IKEV2_IPSEC_RSA = null; val a11: EXTRA_VPN_PROFILE_NAME = null; val a12: getActiveVpnInfo = null; val a13: VpnInfo = null; val a14: vpn = null; val a15: tunnel = null; val a16: android = null; val a17: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun vpn374JsSwiftGroovyObjc() {
        // v0.1.374 vpn audit: JS RTCPeerConnection dyes as before and VpnService stays plain, Swift NEVPNManager and startVPNTunnel, Groovy VpnManager, ObjC NEVPNManager and startVPNTunnelWithOptions.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "RTCPeerConnection", "const", "RTCDataChannel", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = VpnService; const a1 = NEVPNManager; const a2 = NETunnelProviderManager; const a3 = RTCPeerConnection; const a4 = RTCDataChannel; const a5 = vpn; const a6 = tunnel; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = VpnService; const a1 = NEVPNManager; const a2 = NETunnelProviderManager; const a3 = RTCPeerConnection; const a4 = RTCDataChannel; const a5 = vpn; const a6 = tunnel; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "RTCPeerConnection", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = VpnService; const a1 = NEVPNManager; const a2 = RTCPeerConnection; const a3 = vpn; const a4 = tunnel; const a5 = window; const a6 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = VpnService; const a1 = NEVPNManager; const a2 = RTCPeerConnection; const a3 = vpn; const a4 = tunnel; const a5 = window; const a6 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "RTCPeerConnection", "let", "RTCDataChannel", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: VpnService = x; let a1: NEVPNManager = x; let a2: NETunnelProviderManager = x; let a3: RTCPeerConnection = x; let a4: RTCDataChannel = x; let a5: vpn = x; let a6: tunnel = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: VpnService = x; let a1: NEVPNManager = x; let a2: NETunnelProviderManager = x; let a3: RTCPeerConnection = x; let a4: RTCDataChannel = x; let a5: vpn = x; let a6: tunnel = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "RTCPeerConnection", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: VpnService = x; let a1: NEVPNManager = x; let a2: RTCPeerConnection = x; let a3: vpn = x; let a4: tunnel = x; let a5: window = x; let a6: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: VpnService = x; let a1: NEVPNManager = x; let a2: RTCPeerConnection = x; let a3: vpn = x; let a4: tunnel = x; let a5: window = x; let a6: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "NEVPNManager", "var", "NETunnelProviderManager", "var", "NEPacketTunnelProvider", "var", "NEAppProxyProvider", "var", "NEFilterDataProvider", "var", "NEDNSProxyProvider", "var", "NEVPNProtocol", "var", "NEVPNProtocolIKEv2", "var", "NEVPNProtocolIPSec", "var", "NETunnelProviderProtocol", "var", "NEAppProxyProviderManager", "var", "NEDNSProxyManager", "var", "NEFilterManager", "var", "NEVPNConnection", "var", "NEVPNStatus", "var", "NEOnDemandRule", "var", "NEOnDemandRuleConnect", "var", "NEOnDemandRuleDisconnect", "var", "NEOnDemandRuleIgnore", "var", "NEOnDemandRuleEvaluateConnection", "var", "NEVPNError", "var", "NEPacketTunnelFlow", "var", "NEPacketTunnelNetworkSettings", "var", "NEIPv4Settings", "var", "NEIPv6Settings", "var", "NEDNSSettings", "var", "NEProxySettings", "var", "NETunnelNetworkSettings", "var", "NEProvider", "var", "NEProviderStopReason", "var", "NETunnelProvider", "var", "NEAppProxyFlow", "var", "NEFilterFlow", "var", "NEFilterProvider", "var", "loadFromPreferences", "var", "saveToPreferences", "var", "removeFromPreferences", "var", "loadAllFromPreferences", "var", "var", "startVPNTunnel", "var", "stopVPNTunnel", "var", "sendProviderMessage", "var", "setTunnelNetworkSettings", "var", "readPackets", "var", "writePackets", "var", "handleAppMessage", "var", "startTunnel", "var", "stopTunnel", "var", "var", "var", "protocolConfiguration", "var", "localizedDescription", "var", "onDemandRules", "var", "isOnDemandEnabled", "var", "connectedDate", "var", "lastDisconnectError", "var", "providerBundleIdentifier", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: NEVPNManager = x; var a1: NETunnelProviderManager = x; var a2: NEPacketTunnelProvider = x; var a3: NEAppProxyProvider = x; var a4: NEFilterDataProvider = x; var a5: NEDNSProxyProvider = x; var a6: NEVPNProtocol = x; var a7: NEVPNProtocolIKEv2 = x; var a8: NEVPNProtocolIPSec = x; var a9: NETunnelProviderProtocol = x; var a10: NEAppProxyProviderManager = x; var a11: NEDNSProxyManager = x; var a12: NEFilterManager = x; var a13: NEVPNConnection = x; var a14: NEVPNStatus = x; var a15: NEOnDemandRule = x; var a16: NEOnDemandRuleConnect = x; var a17: NEOnDemandRuleDisconnect = x; var a18: NEOnDemandRuleIgnore = x; var a19: NEOnDemandRuleEvaluateConnection = x; var a20: NEVPNError = x; var a21: NEPacketTunnelFlow = x; var a22: NEPacketTunnelNetworkSettings = x; var a23: NEIPv4Settings = x; var a24: NEIPv6Settings = x; var a25: NEDNSSettings = x; var a26: NEProxySettings = x; var a27: NETunnelNetworkSettings = x; var a28: NEProvider = x; var a29: NEProviderStopReason = x; var a30: NETunnelProvider = x; var a31: NEAppProxyFlow = x; var a32: NEFilterFlow = x; var a33: NEFilterProvider = x; var a34: loadFromPreferences = x; var a35: saveToPreferences = x; var a36: removeFromPreferences = x; var a37: loadAllFromPreferences = x; var a38: sharedManager = x; var a39: startVPNTunnel = x; var a40: stopVPNTunnel = x; var a41: sendProviderMessage = x; var a42: setTunnelNetworkSettings = x; var a43: readPackets = x; var a44: writePackets = x; var a45: handleAppMessage = x; var a46: startTunnel = x; var a47: stopTunnel = x; var a48: sleep = x; var a49: wake = x; var a50: protocolConfiguration = x; var a51: localizedDescription = x; var a52: onDemandRules = x; var a53: isOnDemandEnabled = x; var a54: connectedDate = x; var a55: lastDisconnectError = x; var a56: providerBundleIdentifier = x; var a57: vpn = x; var a58: tunnel = x; var a59: networkextension = x; var a60: system = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: NEVPNManager = x; var a1: NETunnelProviderManager = x; var a2: NEPacketTunnelProvider = x; var a3: NEAppProxyProvider = x; var a4: NEFilterDataProvider = x; var a5: NEDNSProxyProvider = x; var a6: NEVPNProtocol = x; var a7: NEVPNProtocolIKEv2 = x; var a8: NEVPNProtocolIPSec = x; var a9: NETunnelProviderProtocol = x; var a10: NEAppProxyProviderManager = x; var a11: NEDNSProxyManager = x; var a12: NEFilterManager = x; var a13: NEVPNConnection = x; var a14: NEVPNStatus = x; var a15: NEOnDemandRule = x; var a16: NEOnDemandRuleConnect = x; var a17: NEOnDemandRuleDisconnect = x; var a18: NEOnDemandRuleIgnore = x; var a19: NEOnDemandRuleEvaluateConnection = x; var a20: NEVPNError = x; var a21: NEPacketTunnelFlow = x; var a22: NEPacketTunnelNetworkSettings = x; var a23: NEIPv4Settings = x; var a24: NEIPv6Settings = x; var a25: NEDNSSettings = x; var a26: NEProxySettings = x; var a27: NETunnelNetworkSettings = x; var a28: NEProvider = x; var a29: NEProviderStopReason = x; var a30: NETunnelProvider = x; var a31: NEAppProxyFlow = x; var a32: NEFilterFlow = x; var a33: NEFilterProvider = x; var a34: loadFromPreferences = x; var a35: saveToPreferences = x; var a36: removeFromPreferences = x; var a37: loadAllFromPreferences = x; var a38: sharedManager = x; var a39: startVPNTunnel = x; var a40: stopVPNTunnel = x; var a41: sendProviderMessage = x; var a42: setTunnelNetworkSettings = x; var a43: readPackets = x; var a44: writePackets = x; var a45: handleAppMessage = x; var a46: startTunnel = x; var a47: stopTunnel = x; var a48: sleep = x; var a49: wake = x; var a50: protocolConfiguration = x; var a51: localizedDescription = x; var a52: onDemandRules = x; var a53: isOnDemandEnabled = x; var a54: connectedDate = x; var a55: lastDisconnectError = x; var a56: providerBundleIdentifier = x; var a57: vpn = x; var a58: tunnel = x; var a59: networkextension = x; var a60: system = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "NEVPNManager", "var", "NETunnelProviderManager", "var", "NEPacketTunnelProvider", "var", "NEOnDemandRuleEvaluateConnectionMatch", "var", "NEAppRule", "var", "NETrafficRule", "var", "NEFilterPacketProvider", "var", "NEFilterSocketFlow", "var", "NEAppProxyTCPFlow", "var", "NEAppProxyUDPFlow", "var", "NEPacket", "var", "NEFlowMetaData", "var", "NEVPNIKEv2SecurityAssociationParameters", "var", "NEVPNIKEv2EncryptionAlgorithm", "var", "NEVPNIKEv2IntegrityAlgorithm", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: NEVPNManager = x; var a1: NETunnelProviderManager = x; var a2: NEPacketTunnelProvider = x; var a3: NEOnDemandRuleEvaluateConnectionMatch = x; var a4: NEAppRule = x; var a5: NETrafficRule = x; var a6: NEFilterPacketProvider = x; var a7: NEFilterSocketFlow = x; var a8: NEAppProxyTCPFlow = x; var a9: NEAppProxyUDPFlow = x; var a10: NEPacket = x; var a11: NEFlowMetaData = x; var a12: NEVPNIKEv2SecurityAssociationParameters = x; var a13: NEVPNIKEv2EncryptionAlgorithm = x; var a14: NEVPNIKEv2IntegrityAlgorithm = x; var a15: vpn = x; var a16: tunnel = x; var a17: networkextension = x; var a18: system = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: NEVPNManager = x; var a1: NETunnelProviderManager = x; var a2: NEPacketTunnelProvider = x; var a3: NEOnDemandRuleEvaluateConnectionMatch = x; var a4: NEAppRule = x; var a5: NETrafficRule = x; var a6: NEFilterPacketProvider = x; var a7: NEFilterSocketFlow = x; var a8: NEAppProxyTCPFlow = x; var a9: NEAppProxyUDPFlow = x; var a10: NEPacket = x; var a11: NEFlowMetaData = x; var a12: NEVPNIKEv2SecurityAssociationParameters = x; var a13: NEVPNIKEv2EncryptionAlgorithm = x; var a14: NEVPNIKEv2IntegrityAlgorithm = x; var a15: vpn = x; var a16: tunnel = x; var a17: networkextension = x; var a18: system = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("VpnService", "null", "VpnManager", "null", "Builder", "null", "VpnProfileState", "null", "PlatformVpnProfile", "null", "Ikev2VpnProfile", "null", "null", "null", "setUnderlyingNetworks", "null", "isAlwaysOn", "null", "isLockdownEnabled", "null", "getAlwaysOnVpnPackage", "null", "onRevoke", "null", "setSession", "null", "setMtu", "null", "addAddress", "null", "addRoute", "null", "addDnsServer", "null", "addSearchDomain", "null", "addAllowedApplication", "null", "addDisallowedApplication", "null", "allowFamily", "null", "allowBypass", "null", "setBlocking", "null", "setConfigureIntent", "null", "null", "setMetered", "null", "excludeRoute", "null", "startVpnProfile", "null", "stopVpnProfile", "null", "provisionVpnProfile", "null", "deleteVpnProfile", "null", "getProvisionedVpnProfileState", "null", "setAppExclusionList", "null", "getAppExclusionList", "null", "SERVICE_INTERFACE", "null", "BIND_VPN_SERVICE", "null", "TRANSPORT_VPN", "null", "NET_CAPABILITY_NOT_VPN", "null", "null", "null", "null", "null", "def", "true"),
            keywords("VpnService a0 = null; VpnManager a1 = null; Builder a2 = null; VpnProfileState a3 = null; PlatformVpnProfile a4 = null; Ikev2VpnProfile a5 = null; prepare a6 = null; protect a7 = null; setUnderlyingNetworks a8 = null; isAlwaysOn a9 = null; isLockdownEnabled a10 = null; getAlwaysOnVpnPackage a11 = null; onRevoke a12 = null; setSession a13 = null; setMtu a14 = null; addAddress a15 = null; addRoute a16 = null; addDnsServer a17 = null; addSearchDomain a18 = null; addAllowedApplication a19 = null; addDisallowedApplication a20 = null; allowFamily a21 = null; allowBypass a22 = null; setBlocking a23 = null; setConfigureIntent a24 = null; establish a25 = null; setMetered a26 = null; excludeRoute a27 = null; startVpnProfile a28 = null; stopVpnProfile a29 = null; provisionVpnProfile a30 = null; deleteVpnProfile a31 = null; getProvisionedVpnProfileState a32 = null; setAppExclusionList a33 = null; getAppExclusionList a34 = null; SERVICE_INTERFACE a35 = null; BIND_VPN_SERVICE a36 = null; TRANSPORT_VPN a37 = null; NET_CAPABILITY_NOT_VPN a38 = null; vpn a39 = null; tunnel a40 = null; android a41 = null; androidx a42 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("VpnService a0 = null; VpnManager a1 = null; Builder a2 = null; VpnProfileState a3 = null; PlatformVpnProfile a4 = null; Ikev2VpnProfile a5 = null; prepare a6 = null; protect a7 = null; setUnderlyingNetworks a8 = null; isAlwaysOn a9 = null; isLockdownEnabled a10 = null; getAlwaysOnVpnPackage a11 = null; onRevoke a12 = null; setSession a13 = null; setMtu a14 = null; addAddress a15 = null; addRoute a16 = null; addDnsServer a17 = null; addSearchDomain a18 = null; addAllowedApplication a19 = null; addDisallowedApplication a20 = null; allowFamily a21 = null; allowBypass a22 = null; setBlocking a23 = null; setConfigureIntent a24 = null; establish a25 = null; setMetered a26 = null; excludeRoute a27 = null; startVpnProfile a28 = null; stopVpnProfile a29 = null; provisionVpnProfile a30 = null; deleteVpnProfile a31 = null; getProvisionedVpnProfileState a32 = null; setAppExclusionList a33 = null; getAppExclusionList a34 = null; SERVICE_INTERFACE a35 = null; BIND_VPN_SERVICE a36 = null; TRANSPORT_VPN a37 = null; NET_CAPABILITY_NOT_VPN a38 = null; vpn a39 = null; tunnel a40 = null; android a41 = null; androidx a42 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("VpnService", "null", "VpnManager", "null", "ConnectivityManager", "null", "NetworkCapabilities", "null", "LinkProperties", "null", "IpPrefix", "null", "RouteInfo", "null", "TYPE_VPN", "null", "TYPE_IKEV2_IPSEC_USER_PASS", "null", "TYPE_IKEV2_IPSEC_PSK", "null", "TYPE_IKEV2_IPSEC_RSA", "null", "EXTRA_VPN_PROFILE_NAME", "null", "getActiveVpnInfo", "null", "VpnInfo", "null", "null", "null", "null", "null", "def", "true"),
            keywords("VpnService a0 = null; VpnManager a1 = null; ConnectivityManager a2 = null; NetworkCapabilities a3 = null; LinkProperties a4 = null; IpPrefix a5 = null; RouteInfo a6 = null; TYPE_VPN a7 = null; TYPE_IKEV2_IPSEC_USER_PASS a8 = null; TYPE_IKEV2_IPSEC_PSK a9 = null; TYPE_IKEV2_IPSEC_RSA a10 = null; EXTRA_VPN_PROFILE_NAME a11 = null; getActiveVpnInfo a12 = null; VpnInfo a13 = null; vpn a14 = null; tunnel a15 = null; android a16 = null; androidx a17 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("VpnService a0 = null; VpnManager a1 = null; ConnectivityManager a2 = null; NetworkCapabilities a3 = null; LinkProperties a4 = null; IpPrefix a5 = null; RouteInfo a6 = null; TYPE_VPN a7 = null; TYPE_IKEV2_IPSEC_USER_PASS a8 = null; TYPE_IKEV2_IPSEC_PSK a9 = null; TYPE_IKEV2_IPSEC_RSA a10 = null; EXTRA_VPN_PROFILE_NAME a11 = null; getActiveVpnInfo a12 = null; VpnInfo a13 = null; vpn a14 = null; tunnel a15 = null; android a16 = null; androidx a17 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("NEVPNManager", "nil", "NETunnelProviderManager", "nil", "NEPacketTunnelProvider", "nil", "NEAppProxyProvider", "nil", "NEFilterDataProvider", "nil", "NEDNSProxyProvider", "nil", "NEVPNProtocol", "nil", "NEVPNProtocolIKEv2", "nil", "NEVPNProtocolIPSec", "nil", "NETunnelProviderProtocol", "nil", "NEAppProxyProviderManager", "nil", "NEDNSProxyManager", "nil", "NEFilterManager", "nil", "NEVPNConnection", "nil", "NEVPNStatus", "nil", "NEOnDemandRule", "nil", "NEOnDemandRuleConnect", "nil", "NEOnDemandRuleDisconnect", "nil", "NEOnDemandRuleIgnore", "nil", "NEOnDemandRuleEvaluateConnection", "nil", "NEVPNError", "nil", "NEPacketTunnelFlow", "nil", "NEPacketTunnelNetworkSettings", "nil", "NEIPv4Settings", "nil", "NEIPv6Settings", "nil", "NEDNSSettings", "nil", "NEProxySettings", "nil", "NETunnelNetworkSettings", "nil", "NEProvider", "nil", "NEProviderStopReason", "nil", "NETunnelProvider", "nil", "NEAppProxyFlow", "nil", "NEFilterFlow", "nil", "NEFilterProvider", "nil", "loadFromPreferencesWithCompletionHandler", "nil", "saveToPreferencesWithCompletionHandler", "nil", "removeFromPreferencesWithCompletionHandler", "nil", "loadAllFromPreferencesWithCompletionHandler", "nil", "nil", "startVPNTunnelWithOptions", "nil", "stopVPNTunnel", "nil", "sendProviderMessage", "nil", "setTunnelNetworkSettings", "nil", "readPacketsWithCompletionHandler", "nil", "writePackets", "nil", "handleAppMessage", "nil", "startTunnelWithOptions", "nil", "stopTunnelWithReason", "nil", "sleepWithCompletionHandler", "nil", "nil", "protocolConfiguration", "nil", "localizedDescription", "nil", "onDemandRules", "nil", "isOnDemandEnabled", "nil", "connectedDate", "nil", "lastDisconnectError", "nil", "providerBundleIdentifier", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NEVPNManager *a0 = nil; NETunnelProviderManager *a1 = nil; NEPacketTunnelProvider *a2 = nil; NEAppProxyProvider *a3 = nil; NEFilterDataProvider *a4 = nil; NEDNSProxyProvider *a5 = nil; NEVPNProtocol *a6 = nil; NEVPNProtocolIKEv2 *a7 = nil; NEVPNProtocolIPSec *a8 = nil; NETunnelProviderProtocol *a9 = nil; NEAppProxyProviderManager *a10 = nil; NEDNSProxyManager *a11 = nil; NEFilterManager *a12 = nil; NEVPNConnection *a13 = nil; NEVPNStatus *a14 = nil; NEOnDemandRule *a15 = nil; NEOnDemandRuleConnect *a16 = nil; NEOnDemandRuleDisconnect *a17 = nil; NEOnDemandRuleIgnore *a18 = nil; NEOnDemandRuleEvaluateConnection *a19 = nil; NEVPNError *a20 = nil; NEPacketTunnelFlow *a21 = nil; NEPacketTunnelNetworkSettings *a22 = nil; NEIPv4Settings *a23 = nil; NEIPv6Settings *a24 = nil; NEDNSSettings *a25 = nil; NEProxySettings *a26 = nil; NETunnelNetworkSettings *a27 = nil; NEProvider *a28 = nil; NEProviderStopReason *a29 = nil; NETunnelProvider *a30 = nil; NEAppProxyFlow *a31 = nil; NEFilterFlow *a32 = nil; NEFilterProvider *a33 = nil; loadFromPreferencesWithCompletionHandler *a34 = nil; saveToPreferencesWithCompletionHandler *a35 = nil; removeFromPreferencesWithCompletionHandler *a36 = nil; loadAllFromPreferencesWithCompletionHandler *a37 = nil; sharedManager *a38 = nil; startVPNTunnelWithOptions *a39 = nil; stopVPNTunnel *a40 = nil; sendProviderMessage *a41 = nil; setTunnelNetworkSettings *a42 = nil; readPacketsWithCompletionHandler *a43 = nil; writePackets *a44 = nil; handleAppMessage *a45 = nil; startTunnelWithOptions *a46 = nil; stopTunnelWithReason *a47 = nil; sleepWithCompletionHandler *a48 = nil; wake *a49 = nil; protocolConfiguration *a50 = nil; localizedDescription *a51 = nil; onDemandRules *a52 = nil; isOnDemandEnabled *a53 = nil; connectedDate *a54 = nil; lastDisconnectError *a55 = nil; providerBundleIdentifier *a56 = nil; vpn *a57 = nil; tunnel *a58 = nil; networkextension *a59 = nil; foundation *a60 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NEVPNManager *a0 = nil; NETunnelProviderManager *a1 = nil; NEPacketTunnelProvider *a2 = nil; NEAppProxyProvider *a3 = nil; NEFilterDataProvider *a4 = nil; NEDNSProxyProvider *a5 = nil; NEVPNProtocol *a6 = nil; NEVPNProtocolIKEv2 *a7 = nil; NEVPNProtocolIPSec *a8 = nil; NETunnelProviderProtocol *a9 = nil; NEAppProxyProviderManager *a10 = nil; NEDNSProxyManager *a11 = nil; NEFilterManager *a12 = nil; NEVPNConnection *a13 = nil; NEVPNStatus *a14 = nil; NEOnDemandRule *a15 = nil; NEOnDemandRuleConnect *a16 = nil; NEOnDemandRuleDisconnect *a17 = nil; NEOnDemandRuleIgnore *a18 = nil; NEOnDemandRuleEvaluateConnection *a19 = nil; NEVPNError *a20 = nil; NEPacketTunnelFlow *a21 = nil; NEPacketTunnelNetworkSettings *a22 = nil; NEIPv4Settings *a23 = nil; NEIPv6Settings *a24 = nil; NEDNSSettings *a25 = nil; NEProxySettings *a26 = nil; NETunnelNetworkSettings *a27 = nil; NEProvider *a28 = nil; NEProviderStopReason *a29 = nil; NETunnelProvider *a30 = nil; NEAppProxyFlow *a31 = nil; NEFilterFlow *a32 = nil; NEFilterProvider *a33 = nil; loadFromPreferencesWithCompletionHandler *a34 = nil; saveToPreferencesWithCompletionHandler *a35 = nil; removeFromPreferencesWithCompletionHandler *a36 = nil; loadAllFromPreferencesWithCompletionHandler *a37 = nil; sharedManager *a38 = nil; startVPNTunnelWithOptions *a39 = nil; stopVPNTunnel *a40 = nil; sendProviderMessage *a41 = nil; setTunnelNetworkSettings *a42 = nil; readPacketsWithCompletionHandler *a43 = nil; writePackets *a44 = nil; handleAppMessage *a45 = nil; startTunnelWithOptions *a46 = nil; stopTunnelWithReason *a47 = nil; sleepWithCompletionHandler *a48 = nil; wake *a49 = nil; protocolConfiguration *a50 = nil; localizedDescription *a51 = nil; onDemandRules *a52 = nil; isOnDemandEnabled *a53 = nil; connectedDate *a54 = nil; lastDisconnectError *a55 = nil; providerBundleIdentifier *a56 = nil; vpn *a57 = nil; tunnel *a58 = nil; networkextension *a59 = nil; foundation *a60 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("NEVPNManager", "nil", "NETunnelProviderManager", "nil", "NEPacketTunnelProvider", "nil", "NEOnDemandRuleEvaluateConnectionMatch", "nil", "NEAppRule", "nil", "NETrafficRule", "nil", "NEFilterPacketProvider", "nil", "NEFilterSocketFlow", "nil", "NEAppProxyTCPFlow", "nil", "NEAppProxyUDPFlow", "nil", "NEPacket", "nil", "NEFlowMetaData", "nil", "NEVPNIKEv2SecurityAssociationParameters", "nil", "NEVPNStatusInvalid", "nil", "NEVPNStatusDisconnected", "nil", "NEVPNStatusConnecting", "nil", "NEVPNStatusConnected", "nil", "NEVPNStatusReasserting", "nil", "NEVPNStatusDisconnecting", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NEVPNManager *a0 = nil; NETunnelProviderManager *a1 = nil; NEPacketTunnelProvider *a2 = nil; NEOnDemandRuleEvaluateConnectionMatch *a3 = nil; NEAppRule *a4 = nil; NETrafficRule *a5 = nil; NEFilterPacketProvider *a6 = nil; NEFilterSocketFlow *a7 = nil; NEAppProxyTCPFlow *a8 = nil; NEAppProxyUDPFlow *a9 = nil; NEPacket *a10 = nil; NEFlowMetaData *a11 = nil; NEVPNIKEv2SecurityAssociationParameters *a12 = nil; NEVPNStatusInvalid *a13 = nil; NEVPNStatusDisconnected *a14 = nil; NEVPNStatusConnecting *a15 = nil; NEVPNStatusConnected *a16 = nil; NEVPNStatusReasserting *a17 = nil; NEVPNStatusDisconnecting *a18 = nil; vpn *a19 = nil; tunnel *a20 = nil; networkextension *a21 = nil; foundation *a22 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NEVPNManager *a0 = nil; NETunnelProviderManager *a1 = nil; NEPacketTunnelProvider *a2 = nil; NEOnDemandRuleEvaluateConnectionMatch *a3 = nil; NEAppRule *a4 = nil; NETrafficRule *a5 = nil; NEFilterPacketProvider *a6 = nil; NEFilterSocketFlow *a7 = nil; NEAppProxyTCPFlow *a8 = nil; NEAppProxyUDPFlow *a9 = nil; NEPacket *a10 = nil; NEFlowMetaData *a11 = nil; NEVPNIKEv2SecurityAssociationParameters *a12 = nil; NEVPNStatusInvalid *a13 = nil; NEVPNStatusDisconnected *a14 = nil; NEVPNStatusConnecting *a15 = nil; NEVPNStatusConnected *a16 = nil; NEVPNStatusReasserting *a17 = nil; NEVPNStatusDisconnecting *a18 = nil; vpn *a19 = nil; tunnel *a20 = nil; networkextension *a21 = nil; foundation *a22 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun vpn374DartCsHtmlPythonConfirm() {
        // v0.1.374 vpn audit: Dart VpnService stays plain, C# VpnChannel stays plain; HTML data-vpn and lang dye as before, Python VpnService stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: VpnService = x; var a1: NEVPNManager = x; var a2: NETunnelProviderManager = x; var a3: OpenVPN = x; var a4: vpn = x; var a5: tunnel = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: VpnService = x; var a1: NEVPNManager = x; var a2: NETunnelProviderManager = x; var a3: OpenVPN = x; var a4: vpn = x; var a5: tunnel = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: VpnService = x; var a1: NEVPNManager = x; var a2: OpenVPN = x; var a3: vpn = x; var a4: tunnel = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: VpnService = x; var a1: NEVPNManager = x; var a2: OpenVPN = x; var a3: vpn = x; var a4: tunnel = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("VpnChannel a0 = null; VpnNativeProfile a1 = null; VpnPlugInProfile a2 = null; VpnRoute a3 = null; VpnDomainNameAssignment a4 = null; VpnCredential a5 = null; VpnCustomPrompt a6 = null; vpn a7 = null; tunnel a8 = null; windows a9 = null; system a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("VpnChannel a0 = null; VpnNativeProfile a1 = null; VpnPlugInProfile a2 = null; VpnRoute a3 = null; VpnDomainNameAssignment a4 = null; VpnCredential a5 = null; VpnCustomPrompt a6 = null; vpn a7 = null; tunnel a8 = null; windows a9 = null; system a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("VpnChannel a0 = null; VpnNativeProfile a1 = null; VpnRoute a2 = null; vpn a3 = null; tunnel a4 = null; windows a5 = null; system a6 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("VpnChannel a0 = null; VpnNativeProfile a1 = null; VpnRoute a2 = null; vpn a3 = null; tunnel a4 = null; windows a5 = null; system a6 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-vpn", "lang", "</div", "<script", "</script"),
            keywords("<div data-vpn=\"app\" lang=\"en\"></div><script>const a = vpn;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-vpn=\"app\" lang=\"en\"></div><script>const a = vpn;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-vpn", "lang", "</div", "<script", "</script"),
            keywords("<div data-vpn=\"app\" lang=\"en\"></div><script>const a = vpn;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-vpn=\"app\" lang=\"en\"></div><script>const a = vpn;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = VpnService\nb = NEVPNManager\nc = vpn\nd = tunnel\ne = Tk\nf = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = VpnService\nb = NEVPNManager\nc = vpn\nd = tunnel\ne = Tk\nf = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = VpnService\nb = NEVPNManager\nc = vpn\nd = tunnel\ne = Tk\nf = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = VpnService\nb = NEVPNManager\nc = vpn\nd = tunnel\ne = Tk\nf = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: VpnService = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: VpnService = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 374\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 374\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 374\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 374\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = VpnService\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = VpnService\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 374; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 374; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 374\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 374\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 374\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 374\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 374; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 374; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 374; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 374; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("VpnService true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("VpnService true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("VpnService true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("VpnService true", SyntaxLanguage.PLAIN)
        )
    }
}
