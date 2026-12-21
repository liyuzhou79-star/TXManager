package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageFindDeviceTest: find-device audit tests
 * in v0.1.406 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageFindDeviceTest {

    @Test
    fun finddevice406KotlinJavaScala() {
        // v0.1.406 find-device audit: Kotlin FindMyDevice and ACTION_FIND_MY_DEVICE, Java TheftDetectionLock, Scala FindMyDevice, DevicePolicyManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "DevicePolicyManager", "val", "FactoryResetProtectionPolicy", "val", "lockNow", "val", "FindMyDevice", "val", "FindHub", "val", "FinderNetwork", "val", "FindMyDeviceNetwork", "val", "FindHubNetwork", "val", "OfflineFinding", "val", "TheftDetectionLock", "val", "OfflineDeviceLock", "val", "RemoteLock", "val", "LostMode", "val", "TheftProtection", "val", "LostDeviceProtection", "val", "StartLostModeParams", "val", "StartLostModeStatus", "val", "StopLostModeStatus", "val", "PersistentDataBlockManager", "val", "UnknownTrackerAlert", "val", "UnknownTrackerAlerts", "val", "TrackerAlert", "val", "DeviceFinder", "val", "DeviceFinders", "val", "FindMyPhone", "val", "SecureDevice", "val", "MarkAsLost", "val", "remoteLock", "val", "theftDetection", "val", "offlineFinding", "val", "findMyDevice", "val", "markAsLost", "val", "secureDevice", "val", "eraseDevice", "val", "locateDevice", "val", "ringDevice", "val", "isFindMyDeviceEnabled", "val", "setFindMyDeviceEnabled", "val", "isTheftDetectionLockEnabled", "val", "setTheftDetectionLockEnabled", "val", "isRemoteLockEnabled", "val", "isOfflineFindingEnabled", "val", "setOfflineFindingEnabled", "val", "isLostModeEnabled", "val", "startLostMode", "val", "stopLostMode", "val", "isFactoryResetProtectionActive", "val", "isFactoryResetProtectionEnabled", "val", "getFactoryResetProtectionAccounts", "val", "setFactoryResetProtectionAccounts", "val", "setFactoryResetProtectionEnabled", "val", "isFactoryResetProtectionPolicySupported", "val", "ACTION_FIND_MY_DEVICE", "val", "ACTION_FIND_HUB", "val", "ACTION_THEFT_DETECTION_LOCK", "val", "ACTION_REMOTE_LOCK", "val", "ACTION_OFFLINE_DEVICE_LOCK", "val", "ACTION_LOST_MODE", "val", "START_LOST_MODE", "val", "STOP_LOST_MODE", "val", "FEATURE_FIND_MY_DEVICE", "val", "FIND_MY_DEVICE_SERVICE", "val", "ACTION_RESET_PROTECTION_POLICY_CHANGED", "val", "MANAGE_FACTORY_RESET_PROTECTION", "val", "find", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: DevicePolicyManager = x; val a1: FactoryResetProtectionPolicy = x; val a2: lockNow = x; val a3: FindMyDevice = x; val a4: FindHub = x; val a5: FinderNetwork = x; val a6: FindMyDeviceNetwork = x; val a7: FindHubNetwork = x; val a8: OfflineFinding = x; val a9: TheftDetectionLock = x; val a10: OfflineDeviceLock = x; val a11: RemoteLock = x; val a12: LostMode = x; val a13: TheftProtection = x; val a14: LostDeviceProtection = x; val a15: StartLostModeParams = x; val a16: StartLostModeStatus = x; val a17: StopLostModeStatus = x; val a18: PersistentDataBlockManager = x; val a19: UnknownTrackerAlert = x; val a20: UnknownTrackerAlerts = x; val a21: TrackerAlert = x; val a22: DeviceFinder = x; val a23: DeviceFinders = x; val a24: FindMyPhone = x; val a25: SecureDevice = x; val a26: MarkAsLost = x; val a27: remoteLock = x; val a28: theftDetection = x; val a29: offlineFinding = x; val a30: findMyDevice = x; val a31: markAsLost = x; val a32: secureDevice = x; val a33: eraseDevice = x; val a34: locateDevice = x; val a35: ringDevice = x; val a36: isFindMyDeviceEnabled = x; val a37: setFindMyDeviceEnabled = x; val a38: isTheftDetectionLockEnabled = x; val a39: setTheftDetectionLockEnabled = x; val a40: isRemoteLockEnabled = x; val a41: isOfflineFindingEnabled = x; val a42: setOfflineFindingEnabled = x; val a43: isLostModeEnabled = x; val a44: startLostMode = x; val a45: stopLostMode = x; val a46: isFactoryResetProtectionActive = x; val a47: isFactoryResetProtectionEnabled = x; val a48: getFactoryResetProtectionAccounts = x; val a49: setFactoryResetProtectionAccounts = x; val a50: setFactoryResetProtectionEnabled = x; val a51: isFactoryResetProtectionPolicySupported = x; val a52: ACTION_FIND_MY_DEVICE = x; val a53: ACTION_FIND_HUB = x; val a54: ACTION_THEFT_DETECTION_LOCK = x; val a55: ACTION_REMOTE_LOCK = x; val a56: ACTION_OFFLINE_DEVICE_LOCK = x; val a57: ACTION_LOST_MODE = x; val a58: START_LOST_MODE = x; val a59: STOP_LOST_MODE = x; val a60: FEATURE_FIND_MY_DEVICE = x; val a61: FIND_MY_DEVICE_SERVICE = x; val a62: ACTION_RESET_PROTECTION_POLICY_CHANGED = x; val a63: MANAGE_FACTORY_RESET_PROTECTION = x; val a64: find = x; val a65: lost = x; val a66: theft = x; val a67: remote = x; val a68: finder = x; val a69: offline = x; val a70: android = x; val a71: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: DevicePolicyManager = x; val a1: FactoryResetProtectionPolicy = x; val a2: lockNow = x; val a3: FindMyDevice = x; val a4: FindHub = x; val a5: FinderNetwork = x; val a6: FindMyDeviceNetwork = x; val a7: FindHubNetwork = x; val a8: OfflineFinding = x; val a9: TheftDetectionLock = x; val a10: OfflineDeviceLock = x; val a11: RemoteLock = x; val a12: LostMode = x; val a13: TheftProtection = x; val a14: LostDeviceProtection = x; val a15: StartLostModeParams = x; val a16: StartLostModeStatus = x; val a17: StopLostModeStatus = x; val a18: PersistentDataBlockManager = x; val a19: UnknownTrackerAlert = x; val a20: UnknownTrackerAlerts = x; val a21: TrackerAlert = x; val a22: DeviceFinder = x; val a23: DeviceFinders = x; val a24: FindMyPhone = x; val a25: SecureDevice = x; val a26: MarkAsLost = x; val a27: remoteLock = x; val a28: theftDetection = x; val a29: offlineFinding = x; val a30: findMyDevice = x; val a31: markAsLost = x; val a32: secureDevice = x; val a33: eraseDevice = x; val a34: locateDevice = x; val a35: ringDevice = x; val a36: isFindMyDeviceEnabled = x; val a37: setFindMyDeviceEnabled = x; val a38: isTheftDetectionLockEnabled = x; val a39: setTheftDetectionLockEnabled = x; val a40: isRemoteLockEnabled = x; val a41: isOfflineFindingEnabled = x; val a42: setOfflineFindingEnabled = x; val a43: isLostModeEnabled = x; val a44: startLostMode = x; val a45: stopLostMode = x; val a46: isFactoryResetProtectionActive = x; val a47: isFactoryResetProtectionEnabled = x; val a48: getFactoryResetProtectionAccounts = x; val a49: setFactoryResetProtectionAccounts = x; val a50: setFactoryResetProtectionEnabled = x; val a51: isFactoryResetProtectionPolicySupported = x; val a52: ACTION_FIND_MY_DEVICE = x; val a53: ACTION_FIND_HUB = x; val a54: ACTION_THEFT_DETECTION_LOCK = x; val a55: ACTION_REMOTE_LOCK = x; val a56: ACTION_OFFLINE_DEVICE_LOCK = x; val a57: ACTION_LOST_MODE = x; val a58: START_LOST_MODE = x; val a59: STOP_LOST_MODE = x; val a60: FEATURE_FIND_MY_DEVICE = x; val a61: FIND_MY_DEVICE_SERVICE = x; val a62: ACTION_RESET_PROTECTION_POLICY_CHANGED = x; val a63: MANAGE_FACTORY_RESET_PROTECTION = x; val a64: find = x; val a65: lost = x; val a66: theft = x; val a67: remote = x; val a68: finder = x; val a69: offline = x; val a70: android = x; val a71: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "find", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: FindMyDeviceManager = x; val a1: TheftDetectionManager = x; val a2: RemoteLockManager = x; val a3: OfflineFindingManager = x; val a4: FinderNetworkManager = x; val a5: isTheftProtectionEnabled = x; val a6: setRemoteLockEnabled = x; val a7: playSound = x; val a8: FindDevice = x; val a9: LostDevice = x; val a10: TheftLock = x; val a11: ACTION_FIND_DEVICE = x; val a12: FEATURE_THEFT_PROTECTION = x; val a13: find = x; val a14: lost = x; val a15: theft = x; val a16: remote = x; val a17: finder = x; val a18: offline = x; val a19: android = x; val a20: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: FindMyDeviceManager = x; val a1: TheftDetectionManager = x; val a2: RemoteLockManager = x; val a3: OfflineFindingManager = x; val a4: FinderNetworkManager = x; val a5: isTheftProtectionEnabled = x; val a6: setRemoteLockEnabled = x; val a7: playSound = x; val a8: FindDevice = x; val a9: LostDevice = x; val a10: TheftLock = x; val a11: ACTION_FIND_DEVICE = x; val a12: FEATURE_THEFT_PROTECTION = x; val a13: find = x; val a14: lost = x; val a15: theft = x; val a16: remote = x; val a17: finder = x; val a18: offline = x; val a19: android = x; val a20: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("DevicePolicyManager", "null", "FactoryResetProtectionPolicy", "null", "lockNow", "null", "FindMyDevice", "null", "FindHub", "null", "FinderNetwork", "null", "FindMyDeviceNetwork", "null", "FindHubNetwork", "null", "OfflineFinding", "null", "TheftDetectionLock", "null", "OfflineDeviceLock", "null", "RemoteLock", "null", "LostMode", "null", "TheftProtection", "null", "LostDeviceProtection", "null", "StartLostModeParams", "null", "StartLostModeStatus", "null", "StopLostModeStatus", "null", "PersistentDataBlockManager", "null", "UnknownTrackerAlert", "null", "UnknownTrackerAlerts", "null", "TrackerAlert", "null", "DeviceFinder", "null", "DeviceFinders", "null", "FindMyPhone", "null", "SecureDevice", "null", "MarkAsLost", "null", "remoteLock", "null", "theftDetection", "null", "offlineFinding", "null", "findMyDevice", "null", "markAsLost", "null", "secureDevice", "null", "eraseDevice", "null", "locateDevice", "null", "ringDevice", "null", "isFindMyDeviceEnabled", "null", "setFindMyDeviceEnabled", "null", "isTheftDetectionLockEnabled", "null", "setTheftDetectionLockEnabled", "null", "isRemoteLockEnabled", "null", "isOfflineFindingEnabled", "null", "setOfflineFindingEnabled", "null", "isLostModeEnabled", "null", "startLostMode", "null", "stopLostMode", "null", "isFactoryResetProtectionActive", "null", "isFactoryResetProtectionEnabled", "null", "getFactoryResetProtectionAccounts", "null", "setFactoryResetProtectionAccounts", "null", "setFactoryResetProtectionEnabled", "null", "isFactoryResetProtectionPolicySupported", "null", "ACTION_FIND_MY_DEVICE", "null", "ACTION_FIND_HUB", "null", "ACTION_THEFT_DETECTION_LOCK", "null", "ACTION_REMOTE_LOCK", "null", "ACTION_OFFLINE_DEVICE_LOCK", "null", "ACTION_LOST_MODE", "null", "START_LOST_MODE", "null", "STOP_LOST_MODE", "null", "FEATURE_FIND_MY_DEVICE", "null", "FIND_MY_DEVICE_SERVICE", "null", "ACTION_RESET_PROTECTION_POLICY_CHANGED", "null", "MANAGE_FACTORY_RESET_PROTECTION", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("DevicePolicyManager a0 = null; FactoryResetProtectionPolicy a1 = null; lockNow a2 = null; FindMyDevice a3 = null; FindHub a4 = null; FinderNetwork a5 = null; FindMyDeviceNetwork a6 = null; FindHubNetwork a7 = null; OfflineFinding a8 = null; TheftDetectionLock a9 = null; OfflineDeviceLock a10 = null; RemoteLock a11 = null; LostMode a12 = null; TheftProtection a13 = null; LostDeviceProtection a14 = null; StartLostModeParams a15 = null; StartLostModeStatus a16 = null; StopLostModeStatus a17 = null; PersistentDataBlockManager a18 = null; UnknownTrackerAlert a19 = null; UnknownTrackerAlerts a20 = null; TrackerAlert a21 = null; DeviceFinder a22 = null; DeviceFinders a23 = null; FindMyPhone a24 = null; SecureDevice a25 = null; MarkAsLost a26 = null; remoteLock a27 = null; theftDetection a28 = null; offlineFinding a29 = null; findMyDevice a30 = null; markAsLost a31 = null; secureDevice a32 = null; eraseDevice a33 = null; locateDevice a34 = null; ringDevice a35 = null; isFindMyDeviceEnabled a36 = null; setFindMyDeviceEnabled a37 = null; isTheftDetectionLockEnabled a38 = null; setTheftDetectionLockEnabled a39 = null; isRemoteLockEnabled a40 = null; isOfflineFindingEnabled a41 = null; setOfflineFindingEnabled a42 = null; isLostModeEnabled a43 = null; startLostMode a44 = null; stopLostMode a45 = null; isFactoryResetProtectionActive a46 = null; isFactoryResetProtectionEnabled a47 = null; getFactoryResetProtectionAccounts a48 = null; setFactoryResetProtectionAccounts a49 = null; setFactoryResetProtectionEnabled a50 = null; isFactoryResetProtectionPolicySupported a51 = null; ACTION_FIND_MY_DEVICE a52 = null; ACTION_FIND_HUB a53 = null; ACTION_THEFT_DETECTION_LOCK a54 = null; ACTION_REMOTE_LOCK a55 = null; ACTION_OFFLINE_DEVICE_LOCK a56 = null; ACTION_LOST_MODE a57 = null; START_LOST_MODE a58 = null; STOP_LOST_MODE a59 = null; FEATURE_FIND_MY_DEVICE a60 = null; FIND_MY_DEVICE_SERVICE a61 = null; ACTION_RESET_PROTECTION_POLICY_CHANGED a62 = null; MANAGE_FACTORY_RESET_PROTECTION a63 = null; find a64 = null; lost a65 = null; theft a66 = null; remote a67 = null; finder a68 = null; offline a69 = null; android a70 = null; androidx a71 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("DevicePolicyManager a0 = null; FactoryResetProtectionPolicy a1 = null; lockNow a2 = null; FindMyDevice a3 = null; FindHub a4 = null; FinderNetwork a5 = null; FindMyDeviceNetwork a6 = null; FindHubNetwork a7 = null; OfflineFinding a8 = null; TheftDetectionLock a9 = null; OfflineDeviceLock a10 = null; RemoteLock a11 = null; LostMode a12 = null; TheftProtection a13 = null; LostDeviceProtection a14 = null; StartLostModeParams a15 = null; StartLostModeStatus a16 = null; StopLostModeStatus a17 = null; PersistentDataBlockManager a18 = null; UnknownTrackerAlert a19 = null; UnknownTrackerAlerts a20 = null; TrackerAlert a21 = null; DeviceFinder a22 = null; DeviceFinders a23 = null; FindMyPhone a24 = null; SecureDevice a25 = null; MarkAsLost a26 = null; remoteLock a27 = null; theftDetection a28 = null; offlineFinding a29 = null; findMyDevice a30 = null; markAsLost a31 = null; secureDevice a32 = null; eraseDevice a33 = null; locateDevice a34 = null; ringDevice a35 = null; isFindMyDeviceEnabled a36 = null; setFindMyDeviceEnabled a37 = null; isTheftDetectionLockEnabled a38 = null; setTheftDetectionLockEnabled a39 = null; isRemoteLockEnabled a40 = null; isOfflineFindingEnabled a41 = null; setOfflineFindingEnabled a42 = null; isLostModeEnabled a43 = null; startLostMode a44 = null; stopLostMode a45 = null; isFactoryResetProtectionActive a46 = null; isFactoryResetProtectionEnabled a47 = null; getFactoryResetProtectionAccounts a48 = null; setFactoryResetProtectionAccounts a49 = null; setFactoryResetProtectionEnabled a50 = null; isFactoryResetProtectionPolicySupported a51 = null; ACTION_FIND_MY_DEVICE a52 = null; ACTION_FIND_HUB a53 = null; ACTION_THEFT_DETECTION_LOCK a54 = null; ACTION_REMOTE_LOCK a55 = null; ACTION_OFFLINE_DEVICE_LOCK a56 = null; ACTION_LOST_MODE a57 = null; START_LOST_MODE a58 = null; STOP_LOST_MODE a59 = null; FEATURE_FIND_MY_DEVICE a60 = null; FIND_MY_DEVICE_SERVICE a61 = null; ACTION_RESET_PROTECTION_POLICY_CHANGED a62 = null; MANAGE_FACTORY_RESET_PROTECTION a63 = null; find a64 = null; lost a65 = null; theft a66 = null; remote a67 = null; finder a68 = null; offline a69 = null; android a70 = null; androidx a71 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("FindMyDeviceManager a0 = null; TheftDetectionManager a1 = null; RemoteLockManager a2 = null; OfflineFindingManager a3 = null; FinderNetworkManager a4 = null; isTheftProtectionEnabled a5 = null; setRemoteLockEnabled a6 = null; playSound a7 = null; FindDevice a8 = null; LostDevice a9 = null; TheftLock a10 = null; ACTION_FIND_DEVICE a11 = null; FEATURE_THEFT_PROTECTION a12 = null; find a13 = null; lost a14 = null; theft a15 = null; remote a16 = null; finder a17 = null; offline a18 = null; android a19 = null; androidx a20 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("FindMyDeviceManager a0 = null; TheftDetectionManager a1 = null; RemoteLockManager a2 = null; OfflineFindingManager a3 = null; FinderNetworkManager a4 = null; isTheftProtectionEnabled a5 = null; setRemoteLockEnabled a6 = null; playSound a7 = null; FindDevice a8 = null; LostDevice a9 = null; TheftLock a10 = null; ACTION_FIND_DEVICE a11 = null; FEATURE_THEFT_PROTECTION a12 = null; find a13 = null; lost a14 = null; theft a15 = null; remote a16 = null; finder a17 = null; offline a18 = null; android a19 = null; androidx a20 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "DevicePolicyManager", "null", "val", "FactoryResetProtectionPolicy", "null", "val", "lockNow", "null", "val", "FindMyDevice", "null", "val", "FindHub", "null", "val", "FinderNetwork", "null", "val", "FindMyDeviceNetwork", "null", "val", "FindHubNetwork", "null", "val", "OfflineFinding", "null", "val", "TheftDetectionLock", "null", "val", "OfflineDeviceLock", "null", "val", "RemoteLock", "null", "val", "LostMode", "null", "val", "TheftProtection", "null", "val", "LostDeviceProtection", "null", "val", "StartLostModeParams", "null", "val", "StartLostModeStatus", "null", "val", "StopLostModeStatus", "null", "val", "PersistentDataBlockManager", "null", "val", "UnknownTrackerAlert", "null", "val", "UnknownTrackerAlerts", "null", "val", "TrackerAlert", "null", "val", "DeviceFinder", "null", "val", "DeviceFinders", "null", "val", "FindMyPhone", "null", "val", "SecureDevice", "null", "val", "MarkAsLost", "null", "val", "remoteLock", "null", "val", "theftDetection", "null", "val", "offlineFinding", "null", "val", "findMyDevice", "null", "val", "markAsLost", "null", "val", "secureDevice", "null", "val", "eraseDevice", "null", "val", "locateDevice", "null", "val", "ringDevice", "null", "val", "isFindMyDeviceEnabled", "null", "val", "setFindMyDeviceEnabled", "null", "val", "isTheftDetectionLockEnabled", "null", "val", "setTheftDetectionLockEnabled", "null", "val", "isRemoteLockEnabled", "null", "val", "isOfflineFindingEnabled", "null", "val", "setOfflineFindingEnabled", "null", "val", "isLostModeEnabled", "null", "val", "startLostMode", "null", "val", "stopLostMode", "null", "val", "isFactoryResetProtectionActive", "null", "val", "isFactoryResetProtectionEnabled", "null", "val", "getFactoryResetProtectionAccounts", "null", "val", "setFactoryResetProtectionAccounts", "null", "val", "setFactoryResetProtectionEnabled", "null", "val", "isFactoryResetProtectionPolicySupported", "null", "val", "ACTION_FIND_MY_DEVICE", "null", "val", "ACTION_FIND_HUB", "null", "val", "ACTION_THEFT_DETECTION_LOCK", "null", "val", "ACTION_REMOTE_LOCK", "null", "val", "ACTION_OFFLINE_DEVICE_LOCK", "null", "val", "ACTION_LOST_MODE", "null", "val", "START_LOST_MODE", "null", "val", "STOP_LOST_MODE", "null", "val", "FEATURE_FIND_MY_DEVICE", "null", "val", "FIND_MY_DEVICE_SERVICE", "null", "val", "ACTION_RESET_PROTECTION_POLICY_CHANGED", "null", "val", "MANAGE_FACTORY_RESET_PROTECTION", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: DevicePolicyManager = null; val a1: FactoryResetProtectionPolicy = null; val a2: lockNow = null; val a3: FindMyDevice = null; val a4: FindHub = null; val a5: FinderNetwork = null; val a6: FindMyDeviceNetwork = null; val a7: FindHubNetwork = null; val a8: OfflineFinding = null; val a9: TheftDetectionLock = null; val a10: OfflineDeviceLock = null; val a11: RemoteLock = null; val a12: LostMode = null; val a13: TheftProtection = null; val a14: LostDeviceProtection = null; val a15: StartLostModeParams = null; val a16: StartLostModeStatus = null; val a17: StopLostModeStatus = null; val a18: PersistentDataBlockManager = null; val a19: UnknownTrackerAlert = null; val a20: UnknownTrackerAlerts = null; val a21: TrackerAlert = null; val a22: DeviceFinder = null; val a23: DeviceFinders = null; val a24: FindMyPhone = null; val a25: SecureDevice = null; val a26: MarkAsLost = null; val a27: remoteLock = null; val a28: theftDetection = null; val a29: offlineFinding = null; val a30: findMyDevice = null; val a31: markAsLost = null; val a32: secureDevice = null; val a33: eraseDevice = null; val a34: locateDevice = null; val a35: ringDevice = null; val a36: isFindMyDeviceEnabled = null; val a37: setFindMyDeviceEnabled = null; val a38: isTheftDetectionLockEnabled = null; val a39: setTheftDetectionLockEnabled = null; val a40: isRemoteLockEnabled = null; val a41: isOfflineFindingEnabled = null; val a42: setOfflineFindingEnabled = null; val a43: isLostModeEnabled = null; val a44: startLostMode = null; val a45: stopLostMode = null; val a46: isFactoryResetProtectionActive = null; val a47: isFactoryResetProtectionEnabled = null; val a48: getFactoryResetProtectionAccounts = null; val a49: setFactoryResetProtectionAccounts = null; val a50: setFactoryResetProtectionEnabled = null; val a51: isFactoryResetProtectionPolicySupported = null; val a52: ACTION_FIND_MY_DEVICE = null; val a53: ACTION_FIND_HUB = null; val a54: ACTION_THEFT_DETECTION_LOCK = null; val a55: ACTION_REMOTE_LOCK = null; val a56: ACTION_OFFLINE_DEVICE_LOCK = null; val a57: ACTION_LOST_MODE = null; val a58: START_LOST_MODE = null; val a59: STOP_LOST_MODE = null; val a60: FEATURE_FIND_MY_DEVICE = null; val a61: FIND_MY_DEVICE_SERVICE = null; val a62: ACTION_RESET_PROTECTION_POLICY_CHANGED = null; val a63: MANAGE_FACTORY_RESET_PROTECTION = null; val a64: find = null; val a65: lost = null; val a66: theft = null; val a67: remote = null; val a68: finder = null; val a69: offline = null; val a70: android = null; val a71: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: DevicePolicyManager = null; val a1: FactoryResetProtectionPolicy = null; val a2: lockNow = null; val a3: FindMyDevice = null; val a4: FindHub = null; val a5: FinderNetwork = null; val a6: FindMyDeviceNetwork = null; val a7: FindHubNetwork = null; val a8: OfflineFinding = null; val a9: TheftDetectionLock = null; val a10: OfflineDeviceLock = null; val a11: RemoteLock = null; val a12: LostMode = null; val a13: TheftProtection = null; val a14: LostDeviceProtection = null; val a15: StartLostModeParams = null; val a16: StartLostModeStatus = null; val a17: StopLostModeStatus = null; val a18: PersistentDataBlockManager = null; val a19: UnknownTrackerAlert = null; val a20: UnknownTrackerAlerts = null; val a21: TrackerAlert = null; val a22: DeviceFinder = null; val a23: DeviceFinders = null; val a24: FindMyPhone = null; val a25: SecureDevice = null; val a26: MarkAsLost = null; val a27: remoteLock = null; val a28: theftDetection = null; val a29: offlineFinding = null; val a30: findMyDevice = null; val a31: markAsLost = null; val a32: secureDevice = null; val a33: eraseDevice = null; val a34: locateDevice = null; val a35: ringDevice = null; val a36: isFindMyDeviceEnabled = null; val a37: setFindMyDeviceEnabled = null; val a38: isTheftDetectionLockEnabled = null; val a39: setTheftDetectionLockEnabled = null; val a40: isRemoteLockEnabled = null; val a41: isOfflineFindingEnabled = null; val a42: setOfflineFindingEnabled = null; val a43: isLostModeEnabled = null; val a44: startLostMode = null; val a45: stopLostMode = null; val a46: isFactoryResetProtectionActive = null; val a47: isFactoryResetProtectionEnabled = null; val a48: getFactoryResetProtectionAccounts = null; val a49: setFactoryResetProtectionAccounts = null; val a50: setFactoryResetProtectionEnabled = null; val a51: isFactoryResetProtectionPolicySupported = null; val a52: ACTION_FIND_MY_DEVICE = null; val a53: ACTION_FIND_HUB = null; val a54: ACTION_THEFT_DETECTION_LOCK = null; val a55: ACTION_REMOTE_LOCK = null; val a56: ACTION_OFFLINE_DEVICE_LOCK = null; val a57: ACTION_LOST_MODE = null; val a58: START_LOST_MODE = null; val a59: STOP_LOST_MODE = null; val a60: FEATURE_FIND_MY_DEVICE = null; val a61: FIND_MY_DEVICE_SERVICE = null; val a62: ACTION_RESET_PROTECTION_POLICY_CHANGED = null; val a63: MANAGE_FACTORY_RESET_PROTECTION = null; val a64: find = null; val a65: lost = null; val a66: theft = null; val a67: remote = null; val a68: finder = null; val a69: offline = null; val a70: android = null; val a71: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: FindMyDeviceManager = null; val a1: TheftDetectionManager = null; val a2: RemoteLockManager = null; val a3: OfflineFindingManager = null; val a4: FinderNetworkManager = null; val a5: isTheftProtectionEnabled = null; val a6: setRemoteLockEnabled = null; val a7: playSound = null; val a8: FindDevice = null; val a9: LostDevice = null; val a10: TheftLock = null; val a11: ACTION_FIND_DEVICE = null; val a12: FEATURE_THEFT_PROTECTION = null; val a13: find = null; val a14: lost = null; val a15: theft = null; val a16: remote = null; val a17: finder = null; val a18: offline = null; val a19: android = null; val a20: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: FindMyDeviceManager = null; val a1: TheftDetectionManager = null; val a2: RemoteLockManager = null; val a3: OfflineFindingManager = null; val a4: FinderNetworkManager = null; val a5: isTheftProtectionEnabled = null; val a6: setRemoteLockEnabled = null; val a7: playSound = null; val a8: FindDevice = null; val a9: LostDevice = null; val a10: TheftLock = null; val a11: ACTION_FIND_DEVICE = null; val a12: FEATURE_THEFT_PROTECTION = null; val a13: find = null; val a14: lost = null; val a15: theft = null; val a16: remote = null; val a17: finder = null; val a18: offline = null; val a19: android = null; val a20: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun finddevice406JsSwiftGroovyObjc() {
        // v0.1.406 find-device audit: JS window dyes as before and FindMyDevice stays plain, Swift FindMyDevice stays plain, Groovy TheftDetectionLock dyes, ObjC FindMyDevice stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "find", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = FindMyDevice; const a1 = ACTION_FIND_MY_DEVICE; const a2 = find; const a3 = theft; const a4 = lost; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = FindMyDevice; const a1 = ACTION_FIND_MY_DEVICE; const a2 = find; const a3 = theft; const a4 = lost; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "find", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = FindMyDevice; const a1 = ACTION_FIND_MY_DEVICE; const a2 = find; const a3 = theft; const a4 = lost; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = FindMyDevice; const a1 = ACTION_FIND_MY_DEVICE; const a2 = find; const a3 = theft; const a4 = lost; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "find", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: FindMyDevice = x; let a1: ACTION_FIND_MY_DEVICE = x; let a2: find = x; let a3: theft = x; let a4: lost = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: FindMyDevice = x; let a1: ACTION_FIND_MY_DEVICE = x; let a2: find = x; let a3: theft = x; let a4: lost = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "find", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: FindMyDevice = x; let a1: ACTION_FIND_MY_DEVICE = x; let a2: find = x; let a3: theft = x; let a4: lost = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: FindMyDevice = x; let a1: ACTION_FIND_MY_DEVICE = x; let a2: find = x; let a3: theft = x; let a4: lost = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: FindMyDevice = x; var a1: ACTION_FIND_MY_DEVICE = x; var a2: PHPickerViewController = x; var a3: find = x; var a4: theft = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: FindMyDevice = x; var a1: ACTION_FIND_MY_DEVICE = x; var a2: PHPickerViewController = x; var a3: find = x; var a4: theft = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: FindMyDevice = x; var a1: ACTION_FIND_MY_DEVICE = x; var a2: PHPickerViewController = x; var a3: find = x; var a4: theft = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: FindMyDevice = x; var a1: ACTION_FIND_MY_DEVICE = x; var a2: PHPickerViewController = x; var a3: find = x; var a4: theft = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("DevicePolicyManager", "null", "FactoryResetProtectionPolicy", "null", "lockNow", "null", "FindMyDevice", "null", "FindHub", "null", "FinderNetwork", "null", "FindMyDeviceNetwork", "null", "FindHubNetwork", "null", "OfflineFinding", "null", "TheftDetectionLock", "null", "OfflineDeviceLock", "null", "RemoteLock", "null", "LostMode", "null", "TheftProtection", "null", "LostDeviceProtection", "null", "StartLostModeParams", "null", "StartLostModeStatus", "null", "StopLostModeStatus", "null", "PersistentDataBlockManager", "null", "UnknownTrackerAlert", "null", "UnknownTrackerAlerts", "null", "TrackerAlert", "null", "DeviceFinder", "null", "DeviceFinders", "null", "FindMyPhone", "null", "SecureDevice", "null", "MarkAsLost", "null", "remoteLock", "null", "theftDetection", "null", "offlineFinding", "null", "findMyDevice", "null", "markAsLost", "null", "secureDevice", "null", "eraseDevice", "null", "locateDevice", "null", "ringDevice", "null", "isFindMyDeviceEnabled", "null", "setFindMyDeviceEnabled", "null", "isTheftDetectionLockEnabled", "null", "setTheftDetectionLockEnabled", "null", "isRemoteLockEnabled", "null", "isOfflineFindingEnabled", "null", "setOfflineFindingEnabled", "null", "isLostModeEnabled", "null", "startLostMode", "null", "stopLostMode", "null", "isFactoryResetProtectionActive", "null", "isFactoryResetProtectionEnabled", "null", "getFactoryResetProtectionAccounts", "null", "setFactoryResetProtectionAccounts", "null", "setFactoryResetProtectionEnabled", "null", "isFactoryResetProtectionPolicySupported", "null", "ACTION_FIND_MY_DEVICE", "null", "ACTION_FIND_HUB", "null", "ACTION_THEFT_DETECTION_LOCK", "null", "ACTION_REMOTE_LOCK", "null", "ACTION_OFFLINE_DEVICE_LOCK", "null", "ACTION_LOST_MODE", "null", "START_LOST_MODE", "null", "STOP_LOST_MODE", "null", "FEATURE_FIND_MY_DEVICE", "null", "FIND_MY_DEVICE_SERVICE", "null", "ACTION_RESET_PROTECTION_POLICY_CHANGED", "null", "MANAGE_FACTORY_RESET_PROTECTION", "null", "find", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("DevicePolicyManager a0 = null; FactoryResetProtectionPolicy a1 = null; lockNow a2 = null; FindMyDevice a3 = null; FindHub a4 = null; FinderNetwork a5 = null; FindMyDeviceNetwork a6 = null; FindHubNetwork a7 = null; OfflineFinding a8 = null; TheftDetectionLock a9 = null; OfflineDeviceLock a10 = null; RemoteLock a11 = null; LostMode a12 = null; TheftProtection a13 = null; LostDeviceProtection a14 = null; StartLostModeParams a15 = null; StartLostModeStatus a16 = null; StopLostModeStatus a17 = null; PersistentDataBlockManager a18 = null; UnknownTrackerAlert a19 = null; UnknownTrackerAlerts a20 = null; TrackerAlert a21 = null; DeviceFinder a22 = null; DeviceFinders a23 = null; FindMyPhone a24 = null; SecureDevice a25 = null; MarkAsLost a26 = null; remoteLock a27 = null; theftDetection a28 = null; offlineFinding a29 = null; findMyDevice a30 = null; markAsLost a31 = null; secureDevice a32 = null; eraseDevice a33 = null; locateDevice a34 = null; ringDevice a35 = null; isFindMyDeviceEnabled a36 = null; setFindMyDeviceEnabled a37 = null; isTheftDetectionLockEnabled a38 = null; setTheftDetectionLockEnabled a39 = null; isRemoteLockEnabled a40 = null; isOfflineFindingEnabled a41 = null; setOfflineFindingEnabled a42 = null; isLostModeEnabled a43 = null; startLostMode a44 = null; stopLostMode a45 = null; isFactoryResetProtectionActive a46 = null; isFactoryResetProtectionEnabled a47 = null; getFactoryResetProtectionAccounts a48 = null; setFactoryResetProtectionAccounts a49 = null; setFactoryResetProtectionEnabled a50 = null; isFactoryResetProtectionPolicySupported a51 = null; ACTION_FIND_MY_DEVICE a52 = null; ACTION_FIND_HUB a53 = null; ACTION_THEFT_DETECTION_LOCK a54 = null; ACTION_REMOTE_LOCK a55 = null; ACTION_OFFLINE_DEVICE_LOCK a56 = null; ACTION_LOST_MODE a57 = null; START_LOST_MODE a58 = null; STOP_LOST_MODE a59 = null; FEATURE_FIND_MY_DEVICE a60 = null; FIND_MY_DEVICE_SERVICE a61 = null; ACTION_RESET_PROTECTION_POLICY_CHANGED a62 = null; MANAGE_FACTORY_RESET_PROTECTION a63 = null; find a64 = null; lost a65 = null; theft a66 = null; remote a67 = null; finder a68 = null; offline a69 = null; android a70 = null; androidx a71 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("DevicePolicyManager a0 = null; FactoryResetProtectionPolicy a1 = null; lockNow a2 = null; FindMyDevice a3 = null; FindHub a4 = null; FinderNetwork a5 = null; FindMyDeviceNetwork a6 = null; FindHubNetwork a7 = null; OfflineFinding a8 = null; TheftDetectionLock a9 = null; OfflineDeviceLock a10 = null; RemoteLock a11 = null; LostMode a12 = null; TheftProtection a13 = null; LostDeviceProtection a14 = null; StartLostModeParams a15 = null; StartLostModeStatus a16 = null; StopLostModeStatus a17 = null; PersistentDataBlockManager a18 = null; UnknownTrackerAlert a19 = null; UnknownTrackerAlerts a20 = null; TrackerAlert a21 = null; DeviceFinder a22 = null; DeviceFinders a23 = null; FindMyPhone a24 = null; SecureDevice a25 = null; MarkAsLost a26 = null; remoteLock a27 = null; theftDetection a28 = null; offlineFinding a29 = null; findMyDevice a30 = null; markAsLost a31 = null; secureDevice a32 = null; eraseDevice a33 = null; locateDevice a34 = null; ringDevice a35 = null; isFindMyDeviceEnabled a36 = null; setFindMyDeviceEnabled a37 = null; isTheftDetectionLockEnabled a38 = null; setTheftDetectionLockEnabled a39 = null; isRemoteLockEnabled a40 = null; isOfflineFindingEnabled a41 = null; setOfflineFindingEnabled a42 = null; isLostModeEnabled a43 = null; startLostMode a44 = null; stopLostMode a45 = null; isFactoryResetProtectionActive a46 = null; isFactoryResetProtectionEnabled a47 = null; getFactoryResetProtectionAccounts a48 = null; setFactoryResetProtectionAccounts a49 = null; setFactoryResetProtectionEnabled a50 = null; isFactoryResetProtectionPolicySupported a51 = null; ACTION_FIND_MY_DEVICE a52 = null; ACTION_FIND_HUB a53 = null; ACTION_THEFT_DETECTION_LOCK a54 = null; ACTION_REMOTE_LOCK a55 = null; ACTION_OFFLINE_DEVICE_LOCK a56 = null; ACTION_LOST_MODE a57 = null; START_LOST_MODE a58 = null; STOP_LOST_MODE a59 = null; FEATURE_FIND_MY_DEVICE a60 = null; FIND_MY_DEVICE_SERVICE a61 = null; ACTION_RESET_PROTECTION_POLICY_CHANGED a62 = null; MANAGE_FACTORY_RESET_PROTECTION a63 = null; find a64 = null; lost a65 = null; theft a66 = null; remote a67 = null; finder a68 = null; offline a69 = null; android a70 = null; androidx a71 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "find", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("FindMyDeviceManager a0 = null; TheftDetectionManager a1 = null; RemoteLockManager a2 = null; OfflineFindingManager a3 = null; FinderNetworkManager a4 = null; isTheftProtectionEnabled a5 = null; setRemoteLockEnabled a6 = null; playSound a7 = null; FindDevice a8 = null; LostDevice a9 = null; TheftLock a10 = null; ACTION_FIND_DEVICE a11 = null; FEATURE_THEFT_PROTECTION a12 = null; find a13 = null; lost a14 = null; theft a15 = null; remote a16 = null; finder a17 = null; offline a18 = null; android a19 = null; androidx a20 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("FindMyDeviceManager a0 = null; TheftDetectionManager a1 = null; RemoteLockManager a2 = null; OfflineFindingManager a3 = null; FinderNetworkManager a4 = null; isTheftProtectionEnabled a5 = null; setRemoteLockEnabled a6 = null; playSound a7 = null; FindDevice a8 = null; LostDevice a9 = null; TheftLock a10 = null; ACTION_FIND_DEVICE a11 = null; FEATURE_THEFT_PROTECTION a12 = null; find a13 = null; lost a14 = null; theft a15 = null; remote a16 = null; finder a17 = null; offline a18 = null; android a19 = null; androidx a20 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("FindMyDevice *a0 = nil; ACTION_FIND_MY_DEVICE *a1 = nil; PHPickerViewController *a2 = nil; find *a3 = nil; theft *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("FindMyDevice *a0 = nil; ACTION_FIND_MY_DEVICE *a1 = nil; PHPickerViewController *a2 = nil; find *a3 = nil; theft *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("FindMyDevice *a0 = nil; ACTION_FIND_MY_DEVICE *a1 = nil; PHPickerViewController *a2 = nil; find *a3 = nil; theft *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("FindMyDevice *a0 = nil; ACTION_FIND_MY_DEVICE *a1 = nil; PHPickerViewController *a2 = nil; find *a3 = nil; theft *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun finddevice406DartCsHtmlPythonConfirm() {
        // v0.1.406 find-device audit: Dart ImagePicker dyes as before and FindMyDevice stays plain, C# FileOpenPicker dyes as before; HTML data-finddevice and finddevice dye as before, Python FindMyDevice stays plain and Tk dyes as before.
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
            keywords("var a0: FindMyDevice = x; var a1: ACTION_FIND_MY_DEVICE = x; var a2: remoteLock = x; var a3: ImagePicker = x; var a4: find = x; var a5: theft = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: FindMyDevice = x; var a1: ACTION_FIND_MY_DEVICE = x; var a2: remoteLock = x; var a3: ImagePicker = x; var a4: find = x; var a5: theft = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: FindMyDevice = x; var a1: ACTION_FIND_MY_DEVICE = x; var a2: remoteLock = x; var a3: ImagePicker = x; var a4: find = x; var a5: theft = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: FindMyDevice = x; var a1: ACTION_FIND_MY_DEVICE = x; var a2: remoteLock = x; var a3: ImagePicker = x; var a4: find = x; var a5: theft = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("FindMyDevice a0 = null; ACTION_FIND_MY_DEVICE a1 = null; FindHub a2 = null; FileOpenPicker a3 = null; find a4 = null; theft a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("FindMyDevice a0 = null; ACTION_FIND_MY_DEVICE a1 = null; FindHub a2 = null; FileOpenPicker a3 = null; find a4 = null; theft a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("FindMyDevice a0 = null; ACTION_FIND_MY_DEVICE a1 = null; FindHub a2 = null; FileOpenPicker a3 = null; find a4 = null; theft a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("FindMyDevice a0 = null; ACTION_FIND_MY_DEVICE a1 = null; FindHub a2 = null; FileOpenPicker a3 = null; find a4 = null; theft a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-finddevice", "finddevice", "</div", "<script", "</script"),
            keywords("<div data-finddevice=\"lost\" finddevice=\"x\"></div><script>const a = finddevice;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"lost\"", "\"x\""),
            strings("<div data-finddevice=\"lost\" finddevice=\"x\"></div><script>const a = finddevice;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-finddevice", "finddevice", "</div", "<script", "</script"),
            keywords("<div data-finddevice=\"lost\" finddevice=\"x\"></div><script>const a = finddevice;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"lost\"", "\"x\""),
            strings("<div data-finddevice=\"lost\" finddevice=\"x\"></div><script>const a = finddevice;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("find", "Tk", "socket", "True"),
            keywords("a = FindMyDevice\nb = ACTION_FIND_MY_DEVICE\nc = find\nd = theft\ne = remoteLock\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = FindMyDevice\nb = ACTION_FIND_MY_DEVICE\nc = find\nd = theft\ne = remoteLock\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("find", "Tk", "socket", "True"),
            keywords("a = FindMyDevice\nb = ACTION_FIND_MY_DEVICE\nc = find\nd = theft\ne = remoteLock\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = FindMyDevice\nb = ACTION_FIND_MY_DEVICE\nc = find\nd = theft\ne = remoteLock\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: FindDeviceScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: FindDeviceScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 406\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 406\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 406\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 406\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = FindDeviceScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = FindDeviceScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 406; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 406; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 406\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 406\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 406\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 406\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 406; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 406; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 406; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 406; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: FindDeviceScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: FindDeviceScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 406\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 406\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 406\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 406\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = FindDeviceScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = FindDeviceScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 406; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 406; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 406\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 406\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 406\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 406\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 406; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 406; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 406; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 406; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("FindDeviceScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("FindDeviceScreen true", SyntaxLanguage.PLAIN)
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
            keywords("FindDeviceScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("FindDeviceScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
