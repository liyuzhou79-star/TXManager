package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageCompanionTest: companion-device audit tests
 * in v0.1.382 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class). */
class SyntaxLanguageCompanionTest {

    @Test
    fun companion382KotlinJavaScala() {
        // v0.1.382 companion audit: Kotlin BluetoothLeDeviceFilter and getAssociations, Java DEVICE_PROFILE_WATCH and isSelfManaged, Scala BluetoothLeDeviceFilter, CompanionDeviceManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "CompanionDeviceManager", "val", "AssociationRequest", "val", "AssociationInfo", "val", "AssociatedDevice", "val", "CompanionDeviceService", "val", "BluetoothDeviceFilter", "val", "BluetoothLeDeviceFilter", "val", "WifiDeviceFilter", "val", "DeviceFilter", "val", "associate", "val", "getAssociations", "val", "getMyAssociations", "val", "disassociate", "val", "hasNotificationAccess", "val", "requestNotificationAccess", "val", "startObservingDevicePresence", "val", "stopObservingDevicePresence", "val", "onDeviceAppeared", "val", "onDeviceDisappeared", "val", "onAssociationCreated", "val", "onAssociationPending", "val", "onAssociationRemoved", "val", "val", "onDeviceFound", "val", "DEVICE_PROFILE_WATCH", "val", "DEVICE_PROFILE_APP_STREAMING", "val", "DEVICE_PROFILE_AUTOMOTIVE_PROJECTION", "val", "DEVICE_PROFILE_COMPUTER", "val", "COMPANION_DEVICE_SERVICE", "val", "EXTRA_DEVICE", "val", "EXTRA_ASSOCIATION", "val", "REQUEST_COMPANION_PROFILE_WATCH", "val", "REQUEST_COMPANION_RUN_IN_BACKGROUND", "val", "REQUEST_COMPANION_USE_DATA_IN_BACKGROUND", "val", "REQUEST_COMPANION_SELF_MANAGED", "val", "FEATURE_COMPANION_DEVICE_SETUP", "val", "setDeviceFilter", "val", "setSingleDevice", "val", "setDisplayName", "val", "setDeviceProfile", "val", "getDisplayName", "val", "getDeviceMacAddress", "val", "isSelfManaged", "val", "getAssociatedDevice", "val", "getDeviceProfile", "val", "companion", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: CompanionDeviceManager = x; val a1: AssociationRequest = x; val a2: AssociationInfo = x; val a3: AssociatedDevice = x; val a4: CompanionDeviceService = x; val a5: BluetoothDeviceFilter = x; val a6: BluetoothLeDeviceFilter = x; val a7: WifiDeviceFilter = x; val a8: DeviceFilter = x; val a9: associate = x; val a10: getAssociations = x; val a11: getMyAssociations = x; val a12: disassociate = x; val a13: hasNotificationAccess = x; val a14: requestNotificationAccess = x; val a15: startObservingDevicePresence = x; val a16: stopObservingDevicePresence = x; val a17: onDeviceAppeared = x; val a18: onDeviceDisappeared = x; val a19: onAssociationCreated = x; val a20: onAssociationPending = x; val a21: onAssociationRemoved = x; val a22: onFailure = x; val a23: onDeviceFound = x; val a24: DEVICE_PROFILE_WATCH = x; val a25: DEVICE_PROFILE_APP_STREAMING = x; val a26: DEVICE_PROFILE_AUTOMOTIVE_PROJECTION = x; val a27: DEVICE_PROFILE_COMPUTER = x; val a28: COMPANION_DEVICE_SERVICE = x; val a29: EXTRA_DEVICE = x; val a30: EXTRA_ASSOCIATION = x; val a31: REQUEST_COMPANION_PROFILE_WATCH = x; val a32: REQUEST_COMPANION_RUN_IN_BACKGROUND = x; val a33: REQUEST_COMPANION_USE_DATA_IN_BACKGROUND = x; val a34: REQUEST_COMPANION_SELF_MANAGED = x; val a35: FEATURE_COMPANION_DEVICE_SETUP = x; val a36: setDeviceFilter = x; val a37: setSingleDevice = x; val a38: setDisplayName = x; val a39: setDeviceProfile = x; val a40: getDisplayName = x; val a41: getDeviceMacAddress = x; val a42: isSelfManaged = x; val a43: getAssociatedDevice = x; val a44: getDeviceProfile = x; val a45: companion = x; val a46: association = x; val a47: device = x; val a48: android = x; val a49: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: CompanionDeviceManager = x; val a1: AssociationRequest = x; val a2: AssociationInfo = x; val a3: AssociatedDevice = x; val a4: CompanionDeviceService = x; val a5: BluetoothDeviceFilter = x; val a6: BluetoothLeDeviceFilter = x; val a7: WifiDeviceFilter = x; val a8: DeviceFilter = x; val a9: associate = x; val a10: getAssociations = x; val a11: getMyAssociations = x; val a12: disassociate = x; val a13: hasNotificationAccess = x; val a14: requestNotificationAccess = x; val a15: startObservingDevicePresence = x; val a16: stopObservingDevicePresence = x; val a17: onDeviceAppeared = x; val a18: onDeviceDisappeared = x; val a19: onAssociationCreated = x; val a20: onAssociationPending = x; val a21: onAssociationRemoved = x; val a22: onFailure = x; val a23: onDeviceFound = x; val a24: DEVICE_PROFILE_WATCH = x; val a25: DEVICE_PROFILE_APP_STREAMING = x; val a26: DEVICE_PROFILE_AUTOMOTIVE_PROJECTION = x; val a27: DEVICE_PROFILE_COMPUTER = x; val a28: COMPANION_DEVICE_SERVICE = x; val a29: EXTRA_DEVICE = x; val a30: EXTRA_ASSOCIATION = x; val a31: REQUEST_COMPANION_PROFILE_WATCH = x; val a32: REQUEST_COMPANION_RUN_IN_BACKGROUND = x; val a33: REQUEST_COMPANION_USE_DATA_IN_BACKGROUND = x; val a34: REQUEST_COMPANION_SELF_MANAGED = x; val a35: FEATURE_COMPANION_DEVICE_SETUP = x; val a36: setDeviceFilter = x; val a37: setSingleDevice = x; val a38: setDisplayName = x; val a39: setDeviceProfile = x; val a40: getDisplayName = x; val a41: getDeviceMacAddress = x; val a42: isSelfManaged = x; val a43: getAssociatedDevice = x; val a44: getDeviceProfile = x; val a45: companion = x; val a46: association = x; val a47: device = x; val a48: android = x; val a49: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "CompanionDeviceManager", "val", "AssociationInfo", "val", "REQUEST_COMPANION_PROFILE_APP_STREAMING", "val", "REQUEST_COMPANION_PROFILE_AUTOMOTIVE_PROJECTION", "val", "REQUEST_COMPANION_PROFILE_COMPUTER", "val", "REQUEST_COMPANION_PROFILE_GLASSES", "val", "REQUEST_COMPANION_START_FOREGROUND_SERVICES_FROM_BACKGROUND", "val", "MANAGE_COMPANION_DEVICES", "val", "OBSERVE_COMPANION_DEVICE_PRESENCE", "val", "BIND_COMPANION_DEVICE_SERVICE", "val", "DEVICE_PROFILE_GLASSES", "val", "setNamePattern", "val", "addServiceUuid", "val", "setDeviceClass", "val", "setMajorDeviceClass", "val", "setScanFilter", "val", "setBssid", "val", "getLastTimeConnectedMs", "val", "getSystemDataSyncFlags", "val", "isNotifyOnDeviceNearby", "val", "getBleDevice", "val", "getBluetoothDevice", "val", "getWifiDevice", "val", "notifyDeviceAppeared", "val", "notifyDeviceDisappeared", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "getUserId", "val", "getPackageName", "val", "val", "companion", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: CompanionDeviceManager = x; val a1: AssociationInfo = x; val a2: REQUEST_COMPANION_PROFILE_APP_STREAMING = x; val a3: REQUEST_COMPANION_PROFILE_AUTOMOTIVE_PROJECTION = x; val a4: REQUEST_COMPANION_PROFILE_COMPUTER = x; val a5: REQUEST_COMPANION_PROFILE_GLASSES = x; val a6: REQUEST_COMPANION_START_FOREGROUND_SERVICES_FROM_BACKGROUND = x; val a7: MANAGE_COMPANION_DEVICES = x; val a8: OBSERVE_COMPANION_DEVICE_PRESENCE = x; val a9: BIND_COMPANION_DEVICE_SERVICE = x; val a10: DEVICE_PROFILE_GLASSES = x; val a11: setNamePattern = x; val a12: addServiceUuid = x; val a13: setDeviceClass = x; val a14: setMajorDeviceClass = x; val a15: setScanFilter = x; val a16: setBssid = x; val a17: getLastTimeConnectedMs = x; val a18: getSystemDataSyncFlags = x; val a19: isNotifyOnDeviceNearby = x; val a20: getBleDevice = x; val a21: getBluetoothDevice = x; val a22: getWifiDevice = x; val a23: notifyDeviceAppeared = x; val a24: notifyDeviceDisappeared = x; val a25: DevicePresenceEvent = x; val a26: EVENT_BLE_APPEARED = x; val a27: EVENT_BLE_DISAPPEARED = x; val a28: EVENT_BT_CONNECTED = x; val a29: EVENT_BT_DISCONNECTED = x; val a30: ObservingDevicePresenceCallback = x; val a31: onDevicePresenceEvent = x; val a32: DEVICE_PROFILE_NEARBY_DEVICE_STREAMING = x; val a33: REQUEST_COMPANION_PROFILE_NEARBY_DEVICE_STREAMING = x; val a34: setForceConfirmation = x; val a35: setTag = x; val a36: getSelfManaged = x; val a37: getAssociationInfo = x; val a38: createAssociation = x; val a39: removeAssociation = x; val a40: ACTION_MANAGE_COMPANION_DEVICES = x; val a41: EXTRA_ASSOCIATION_ID = x; val a42: isDevicePresenceObservationEnabled = x; val a43: getId = x; val a44: getUserId = x; val a45: getPackageName = x; val a46: getTag = x; val a47: companion = x; val a48: association = x; val a49: device = x; val a50: android = x; val a51: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: CompanionDeviceManager = x; val a1: AssociationInfo = x; val a2: REQUEST_COMPANION_PROFILE_APP_STREAMING = x; val a3: REQUEST_COMPANION_PROFILE_AUTOMOTIVE_PROJECTION = x; val a4: REQUEST_COMPANION_PROFILE_COMPUTER = x; val a5: REQUEST_COMPANION_PROFILE_GLASSES = x; val a6: REQUEST_COMPANION_START_FOREGROUND_SERVICES_FROM_BACKGROUND = x; val a7: MANAGE_COMPANION_DEVICES = x; val a8: OBSERVE_COMPANION_DEVICE_PRESENCE = x; val a9: BIND_COMPANION_DEVICE_SERVICE = x; val a10: DEVICE_PROFILE_GLASSES = x; val a11: setNamePattern = x; val a12: addServiceUuid = x; val a13: setDeviceClass = x; val a14: setMajorDeviceClass = x; val a15: setScanFilter = x; val a16: setBssid = x; val a17: getLastTimeConnectedMs = x; val a18: getSystemDataSyncFlags = x; val a19: isNotifyOnDeviceNearby = x; val a20: getBleDevice = x; val a21: getBluetoothDevice = x; val a22: getWifiDevice = x; val a23: notifyDeviceAppeared = x; val a24: notifyDeviceDisappeared = x; val a25: DevicePresenceEvent = x; val a26: EVENT_BLE_APPEARED = x; val a27: EVENT_BLE_DISAPPEARED = x; val a28: EVENT_BT_CONNECTED = x; val a29: EVENT_BT_DISCONNECTED = x; val a30: ObservingDevicePresenceCallback = x; val a31: onDevicePresenceEvent = x; val a32: DEVICE_PROFILE_NEARBY_DEVICE_STREAMING = x; val a33: REQUEST_COMPANION_PROFILE_NEARBY_DEVICE_STREAMING = x; val a34: setForceConfirmation = x; val a35: setTag = x; val a36: getSelfManaged = x; val a37: getAssociationInfo = x; val a38: createAssociation = x; val a39: removeAssociation = x; val a40: ACTION_MANAGE_COMPANION_DEVICES = x; val a41: EXTRA_ASSOCIATION_ID = x; val a42: isDevicePresenceObservationEnabled = x; val a43: getId = x; val a44: getUserId = x; val a45: getPackageName = x; val a46: getTag = x; val a47: companion = x; val a48: association = x; val a49: device = x; val a50: android = x; val a51: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("CompanionDeviceManager", "null", "AssociationRequest", "null", "AssociationInfo", "null", "AssociatedDevice", "null", "CompanionDeviceService", "null", "BluetoothDeviceFilter", "null", "BluetoothLeDeviceFilter", "null", "WifiDeviceFilter", "null", "DeviceFilter", "null", "null", "getAssociations", "null", "getMyAssociations", "null", "disassociate", "null", "hasNotificationAccess", "null", "requestNotificationAccess", "null", "startObservingDevicePresence", "null", "stopObservingDevicePresence", "null", "onDeviceAppeared", "null", "onDeviceDisappeared", "null", "onAssociationCreated", "null", "onAssociationPending", "null", "onAssociationRemoved", "null", "null", "onDeviceFound", "null", "DEVICE_PROFILE_WATCH", "null", "DEVICE_PROFILE_APP_STREAMING", "null", "DEVICE_PROFILE_AUTOMOTIVE_PROJECTION", "null", "DEVICE_PROFILE_COMPUTER", "null", "COMPANION_DEVICE_SERVICE", "null", "EXTRA_DEVICE", "null", "EXTRA_ASSOCIATION", "null", "REQUEST_COMPANION_PROFILE_WATCH", "null", "REQUEST_COMPANION_RUN_IN_BACKGROUND", "null", "REQUEST_COMPANION_USE_DATA_IN_BACKGROUND", "null", "REQUEST_COMPANION_SELF_MANAGED", "null", "FEATURE_COMPANION_DEVICE_SETUP", "null", "setDeviceFilter", "null", "setSingleDevice", "null", "setDisplayName", "null", "setDeviceProfile", "null", "getDisplayName", "null", "getDeviceMacAddress", "null", "isSelfManaged", "null", "getAssociatedDevice", "null", "getDeviceProfile", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("CompanionDeviceManager a0 = null; AssociationRequest a1 = null; AssociationInfo a2 = null; AssociatedDevice a3 = null; CompanionDeviceService a4 = null; BluetoothDeviceFilter a5 = null; BluetoothLeDeviceFilter a6 = null; WifiDeviceFilter a7 = null; DeviceFilter a8 = null; associate a9 = null; getAssociations a10 = null; getMyAssociations a11 = null; disassociate a12 = null; hasNotificationAccess a13 = null; requestNotificationAccess a14 = null; startObservingDevicePresence a15 = null; stopObservingDevicePresence a16 = null; onDeviceAppeared a17 = null; onDeviceDisappeared a18 = null; onAssociationCreated a19 = null; onAssociationPending a20 = null; onAssociationRemoved a21 = null; onFailure a22 = null; onDeviceFound a23 = null; DEVICE_PROFILE_WATCH a24 = null; DEVICE_PROFILE_APP_STREAMING a25 = null; DEVICE_PROFILE_AUTOMOTIVE_PROJECTION a26 = null; DEVICE_PROFILE_COMPUTER a27 = null; COMPANION_DEVICE_SERVICE a28 = null; EXTRA_DEVICE a29 = null; EXTRA_ASSOCIATION a30 = null; REQUEST_COMPANION_PROFILE_WATCH a31 = null; REQUEST_COMPANION_RUN_IN_BACKGROUND a32 = null; REQUEST_COMPANION_USE_DATA_IN_BACKGROUND a33 = null; REQUEST_COMPANION_SELF_MANAGED a34 = null; FEATURE_COMPANION_DEVICE_SETUP a35 = null; setDeviceFilter a36 = null; setSingleDevice a37 = null; setDisplayName a38 = null; setDeviceProfile a39 = null; getDisplayName a40 = null; getDeviceMacAddress a41 = null; isSelfManaged a42 = null; getAssociatedDevice a43 = null; getDeviceProfile a44 = null; companion a45 = null; association a46 = null; device a47 = null; android a48 = null; androidx a49 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("CompanionDeviceManager a0 = null; AssociationRequest a1 = null; AssociationInfo a2 = null; AssociatedDevice a3 = null; CompanionDeviceService a4 = null; BluetoothDeviceFilter a5 = null; BluetoothLeDeviceFilter a6 = null; WifiDeviceFilter a7 = null; DeviceFilter a8 = null; associate a9 = null; getAssociations a10 = null; getMyAssociations a11 = null; disassociate a12 = null; hasNotificationAccess a13 = null; requestNotificationAccess a14 = null; startObservingDevicePresence a15 = null; stopObservingDevicePresence a16 = null; onDeviceAppeared a17 = null; onDeviceDisappeared a18 = null; onAssociationCreated a19 = null; onAssociationPending a20 = null; onAssociationRemoved a21 = null; onFailure a22 = null; onDeviceFound a23 = null; DEVICE_PROFILE_WATCH a24 = null; DEVICE_PROFILE_APP_STREAMING a25 = null; DEVICE_PROFILE_AUTOMOTIVE_PROJECTION a26 = null; DEVICE_PROFILE_COMPUTER a27 = null; COMPANION_DEVICE_SERVICE a28 = null; EXTRA_DEVICE a29 = null; EXTRA_ASSOCIATION a30 = null; REQUEST_COMPANION_PROFILE_WATCH a31 = null; REQUEST_COMPANION_RUN_IN_BACKGROUND a32 = null; REQUEST_COMPANION_USE_DATA_IN_BACKGROUND a33 = null; REQUEST_COMPANION_SELF_MANAGED a34 = null; FEATURE_COMPANION_DEVICE_SETUP a35 = null; setDeviceFilter a36 = null; setSingleDevice a37 = null; setDisplayName a38 = null; setDeviceProfile a39 = null; getDisplayName a40 = null; getDeviceMacAddress a41 = null; isSelfManaged a42 = null; getAssociatedDevice a43 = null; getDeviceProfile a44 = null; companion a45 = null; association a46 = null; device a47 = null; android a48 = null; androidx a49 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("CompanionDeviceManager", "null", "AssociationInfo", "null", "REQUEST_COMPANION_PROFILE_APP_STREAMING", "null", "REQUEST_COMPANION_PROFILE_AUTOMOTIVE_PROJECTION", "null", "REQUEST_COMPANION_PROFILE_COMPUTER", "null", "REQUEST_COMPANION_PROFILE_GLASSES", "null", "REQUEST_COMPANION_START_FOREGROUND_SERVICES_FROM_BACKGROUND", "null", "MANAGE_COMPANION_DEVICES", "null", "OBSERVE_COMPANION_DEVICE_PRESENCE", "null", "BIND_COMPANION_DEVICE_SERVICE", "null", "DEVICE_PROFILE_GLASSES", "null", "setNamePattern", "null", "addServiceUuid", "null", "setDeviceClass", "null", "setMajorDeviceClass", "null", "setScanFilter", "null", "setBssid", "null", "getLastTimeConnectedMs", "null", "getSystemDataSyncFlags", "null", "isNotifyOnDeviceNearby", "null", "getBleDevice", "null", "getBluetoothDevice", "null", "getWifiDevice", "null", "notifyDeviceAppeared", "null", "notifyDeviceDisappeared", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "getUserId", "null", "getPackageName", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("CompanionDeviceManager a0 = null; AssociationInfo a1 = null; REQUEST_COMPANION_PROFILE_APP_STREAMING a2 = null; REQUEST_COMPANION_PROFILE_AUTOMOTIVE_PROJECTION a3 = null; REQUEST_COMPANION_PROFILE_COMPUTER a4 = null; REQUEST_COMPANION_PROFILE_GLASSES a5 = null; REQUEST_COMPANION_START_FOREGROUND_SERVICES_FROM_BACKGROUND a6 = null; MANAGE_COMPANION_DEVICES a7 = null; OBSERVE_COMPANION_DEVICE_PRESENCE a8 = null; BIND_COMPANION_DEVICE_SERVICE a9 = null; DEVICE_PROFILE_GLASSES a10 = null; setNamePattern a11 = null; addServiceUuid a12 = null; setDeviceClass a13 = null; setMajorDeviceClass a14 = null; setScanFilter a15 = null; setBssid a16 = null; getLastTimeConnectedMs a17 = null; getSystemDataSyncFlags a18 = null; isNotifyOnDeviceNearby a19 = null; getBleDevice a20 = null; getBluetoothDevice a21 = null; getWifiDevice a22 = null; notifyDeviceAppeared a23 = null; notifyDeviceDisappeared a24 = null; DevicePresenceEvent a25 = null; EVENT_BLE_APPEARED a26 = null; EVENT_BLE_DISAPPEARED a27 = null; EVENT_BT_CONNECTED a28 = null; EVENT_BT_DISCONNECTED a29 = null; ObservingDevicePresenceCallback a30 = null; onDevicePresenceEvent a31 = null; DEVICE_PROFILE_NEARBY_DEVICE_STREAMING a32 = null; REQUEST_COMPANION_PROFILE_NEARBY_DEVICE_STREAMING a33 = null; setForceConfirmation a34 = null; setTag a35 = null; getSelfManaged a36 = null; getAssociationInfo a37 = null; createAssociation a38 = null; removeAssociation a39 = null; ACTION_MANAGE_COMPANION_DEVICES a40 = null; EXTRA_ASSOCIATION_ID a41 = null; isDevicePresenceObservationEnabled a42 = null; getId a43 = null; getUserId a44 = null; getPackageName a45 = null; getTag a46 = null; companion a47 = null; association a48 = null; device a49 = null; android a50 = null; androidx a51 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("CompanionDeviceManager a0 = null; AssociationInfo a1 = null; REQUEST_COMPANION_PROFILE_APP_STREAMING a2 = null; REQUEST_COMPANION_PROFILE_AUTOMOTIVE_PROJECTION a3 = null; REQUEST_COMPANION_PROFILE_COMPUTER a4 = null; REQUEST_COMPANION_PROFILE_GLASSES a5 = null; REQUEST_COMPANION_START_FOREGROUND_SERVICES_FROM_BACKGROUND a6 = null; MANAGE_COMPANION_DEVICES a7 = null; OBSERVE_COMPANION_DEVICE_PRESENCE a8 = null; BIND_COMPANION_DEVICE_SERVICE a9 = null; DEVICE_PROFILE_GLASSES a10 = null; setNamePattern a11 = null; addServiceUuid a12 = null; setDeviceClass a13 = null; setMajorDeviceClass a14 = null; setScanFilter a15 = null; setBssid a16 = null; getLastTimeConnectedMs a17 = null; getSystemDataSyncFlags a18 = null; isNotifyOnDeviceNearby a19 = null; getBleDevice a20 = null; getBluetoothDevice a21 = null; getWifiDevice a22 = null; notifyDeviceAppeared a23 = null; notifyDeviceDisappeared a24 = null; DevicePresenceEvent a25 = null; EVENT_BLE_APPEARED a26 = null; EVENT_BLE_DISAPPEARED a27 = null; EVENT_BT_CONNECTED a28 = null; EVENT_BT_DISCONNECTED a29 = null; ObservingDevicePresenceCallback a30 = null; onDevicePresenceEvent a31 = null; DEVICE_PROFILE_NEARBY_DEVICE_STREAMING a32 = null; REQUEST_COMPANION_PROFILE_NEARBY_DEVICE_STREAMING a33 = null; setForceConfirmation a34 = null; setTag a35 = null; getSelfManaged a36 = null; getAssociationInfo a37 = null; createAssociation a38 = null; removeAssociation a39 = null; ACTION_MANAGE_COMPANION_DEVICES a40 = null; EXTRA_ASSOCIATION_ID a41 = null; isDevicePresenceObservationEnabled a42 = null; getId a43 = null; getUserId a44 = null; getPackageName a45 = null; getTag a46 = null; companion a47 = null; association a48 = null; device a49 = null; android a50 = null; androidx a51 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "CompanionDeviceManager", "null", "val", "AssociationRequest", "null", "val", "AssociationInfo", "null", "val", "AssociatedDevice", "null", "val", "CompanionDeviceService", "null", "val", "BluetoothDeviceFilter", "null", "val", "BluetoothLeDeviceFilter", "null", "val", "WifiDeviceFilter", "null", "val", "DeviceFilter", "null", "val", "null", "val", "getAssociations", "null", "val", "getMyAssociations", "null", "val", "disassociate", "null", "val", "hasNotificationAccess", "null", "val", "requestNotificationAccess", "null", "val", "startObservingDevicePresence", "null", "val", "stopObservingDevicePresence", "null", "val", "onDeviceAppeared", "null", "val", "onDeviceDisappeared", "null", "val", "onAssociationCreated", "null", "val", "onAssociationPending", "null", "val", "onAssociationRemoved", "null", "val", "null", "val", "onDeviceFound", "null", "val", "DEVICE_PROFILE_WATCH", "null", "val", "DEVICE_PROFILE_APP_STREAMING", "null", "val", "DEVICE_PROFILE_AUTOMOTIVE_PROJECTION", "null", "val", "DEVICE_PROFILE_COMPUTER", "null", "val", "COMPANION_DEVICE_SERVICE", "null", "val", "EXTRA_DEVICE", "null", "val", "EXTRA_ASSOCIATION", "null", "val", "REQUEST_COMPANION_PROFILE_WATCH", "null", "val", "REQUEST_COMPANION_RUN_IN_BACKGROUND", "null", "val", "REQUEST_COMPANION_USE_DATA_IN_BACKGROUND", "null", "val", "REQUEST_COMPANION_SELF_MANAGED", "null", "val", "FEATURE_COMPANION_DEVICE_SETUP", "null", "val", "setDeviceFilter", "null", "val", "setSingleDevice", "null", "val", "setDisplayName", "null", "val", "setDeviceProfile", "null", "val", "getDisplayName", "null", "val", "getDeviceMacAddress", "null", "val", "isSelfManaged", "null", "val", "getAssociatedDevice", "null", "val", "getDeviceProfile", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: CompanionDeviceManager = null; val a1: AssociationRequest = null; val a2: AssociationInfo = null; val a3: AssociatedDevice = null; val a4: CompanionDeviceService = null; val a5: BluetoothDeviceFilter = null; val a6: BluetoothLeDeviceFilter = null; val a7: WifiDeviceFilter = null; val a8: DeviceFilter = null; val a9: associate = null; val a10: getAssociations = null; val a11: getMyAssociations = null; val a12: disassociate = null; val a13: hasNotificationAccess = null; val a14: requestNotificationAccess = null; val a15: startObservingDevicePresence = null; val a16: stopObservingDevicePresence = null; val a17: onDeviceAppeared = null; val a18: onDeviceDisappeared = null; val a19: onAssociationCreated = null; val a20: onAssociationPending = null; val a21: onAssociationRemoved = null; val a22: onFailure = null; val a23: onDeviceFound = null; val a24: DEVICE_PROFILE_WATCH = null; val a25: DEVICE_PROFILE_APP_STREAMING = null; val a26: DEVICE_PROFILE_AUTOMOTIVE_PROJECTION = null; val a27: DEVICE_PROFILE_COMPUTER = null; val a28: COMPANION_DEVICE_SERVICE = null; val a29: EXTRA_DEVICE = null; val a30: EXTRA_ASSOCIATION = null; val a31: REQUEST_COMPANION_PROFILE_WATCH = null; val a32: REQUEST_COMPANION_RUN_IN_BACKGROUND = null; val a33: REQUEST_COMPANION_USE_DATA_IN_BACKGROUND = null; val a34: REQUEST_COMPANION_SELF_MANAGED = null; val a35: FEATURE_COMPANION_DEVICE_SETUP = null; val a36: setDeviceFilter = null; val a37: setSingleDevice = null; val a38: setDisplayName = null; val a39: setDeviceProfile = null; val a40: getDisplayName = null; val a41: getDeviceMacAddress = null; val a42: isSelfManaged = null; val a43: getAssociatedDevice = null; val a44: getDeviceProfile = null; val a45: companion = null; val a46: association = null; val a47: device = null; val a48: android = null; val a49: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: CompanionDeviceManager = null; val a1: AssociationRequest = null; val a2: AssociationInfo = null; val a3: AssociatedDevice = null; val a4: CompanionDeviceService = null; val a5: BluetoothDeviceFilter = null; val a6: BluetoothLeDeviceFilter = null; val a7: WifiDeviceFilter = null; val a8: DeviceFilter = null; val a9: associate = null; val a10: getAssociations = null; val a11: getMyAssociations = null; val a12: disassociate = null; val a13: hasNotificationAccess = null; val a14: requestNotificationAccess = null; val a15: startObservingDevicePresence = null; val a16: stopObservingDevicePresence = null; val a17: onDeviceAppeared = null; val a18: onDeviceDisappeared = null; val a19: onAssociationCreated = null; val a20: onAssociationPending = null; val a21: onAssociationRemoved = null; val a22: onFailure = null; val a23: onDeviceFound = null; val a24: DEVICE_PROFILE_WATCH = null; val a25: DEVICE_PROFILE_APP_STREAMING = null; val a26: DEVICE_PROFILE_AUTOMOTIVE_PROJECTION = null; val a27: DEVICE_PROFILE_COMPUTER = null; val a28: COMPANION_DEVICE_SERVICE = null; val a29: EXTRA_DEVICE = null; val a30: EXTRA_ASSOCIATION = null; val a31: REQUEST_COMPANION_PROFILE_WATCH = null; val a32: REQUEST_COMPANION_RUN_IN_BACKGROUND = null; val a33: REQUEST_COMPANION_USE_DATA_IN_BACKGROUND = null; val a34: REQUEST_COMPANION_SELF_MANAGED = null; val a35: FEATURE_COMPANION_DEVICE_SETUP = null; val a36: setDeviceFilter = null; val a37: setSingleDevice = null; val a38: setDisplayName = null; val a39: setDeviceProfile = null; val a40: getDisplayName = null; val a41: getDeviceMacAddress = null; val a42: isSelfManaged = null; val a43: getAssociatedDevice = null; val a44: getDeviceProfile = null; val a45: companion = null; val a46: association = null; val a47: device = null; val a48: android = null; val a49: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "CompanionDeviceManager", "null", "val", "AssociationInfo", "null", "val", "REQUEST_COMPANION_PROFILE_APP_STREAMING", "null", "val", "REQUEST_COMPANION_PROFILE_AUTOMOTIVE_PROJECTION", "null", "val", "REQUEST_COMPANION_PROFILE_COMPUTER", "null", "val", "REQUEST_COMPANION_PROFILE_GLASSES", "null", "val", "REQUEST_COMPANION_START_FOREGROUND_SERVICES_FROM_BACKGROUND", "null", "val", "MANAGE_COMPANION_DEVICES", "null", "val", "OBSERVE_COMPANION_DEVICE_PRESENCE", "null", "val", "BIND_COMPANION_DEVICE_SERVICE", "null", "val", "DEVICE_PROFILE_GLASSES", "null", "val", "setNamePattern", "null", "val", "addServiceUuid", "null", "val", "setDeviceClass", "null", "val", "setMajorDeviceClass", "null", "val", "setScanFilter", "null", "val", "setBssid", "null", "val", "getLastTimeConnectedMs", "null", "val", "getSystemDataSyncFlags", "null", "val", "isNotifyOnDeviceNearby", "null", "val", "getBleDevice", "null", "val", "getBluetoothDevice", "null", "val", "getWifiDevice", "null", "val", "notifyDeviceAppeared", "null", "val", "notifyDeviceDisappeared", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "getUserId", "null", "val", "getPackageName", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: CompanionDeviceManager = null; val a1: AssociationInfo = null; val a2: REQUEST_COMPANION_PROFILE_APP_STREAMING = null; val a3: REQUEST_COMPANION_PROFILE_AUTOMOTIVE_PROJECTION = null; val a4: REQUEST_COMPANION_PROFILE_COMPUTER = null; val a5: REQUEST_COMPANION_PROFILE_GLASSES = null; val a6: REQUEST_COMPANION_START_FOREGROUND_SERVICES_FROM_BACKGROUND = null; val a7: MANAGE_COMPANION_DEVICES = null; val a8: OBSERVE_COMPANION_DEVICE_PRESENCE = null; val a9: BIND_COMPANION_DEVICE_SERVICE = null; val a10: DEVICE_PROFILE_GLASSES = null; val a11: setNamePattern = null; val a12: addServiceUuid = null; val a13: setDeviceClass = null; val a14: setMajorDeviceClass = null; val a15: setScanFilter = null; val a16: setBssid = null; val a17: getLastTimeConnectedMs = null; val a18: getSystemDataSyncFlags = null; val a19: isNotifyOnDeviceNearby = null; val a20: getBleDevice = null; val a21: getBluetoothDevice = null; val a22: getWifiDevice = null; val a23: notifyDeviceAppeared = null; val a24: notifyDeviceDisappeared = null; val a25: DevicePresenceEvent = null; val a26: EVENT_BLE_APPEARED = null; val a27: EVENT_BLE_DISAPPEARED = null; val a28: EVENT_BT_CONNECTED = null; val a29: EVENT_BT_DISCONNECTED = null; val a30: ObservingDevicePresenceCallback = null; val a31: onDevicePresenceEvent = null; val a32: DEVICE_PROFILE_NEARBY_DEVICE_STREAMING = null; val a33: REQUEST_COMPANION_PROFILE_NEARBY_DEVICE_STREAMING = null; val a34: setForceConfirmation = null; val a35: setTag = null; val a36: getSelfManaged = null; val a37: getAssociationInfo = null; val a38: createAssociation = null; val a39: removeAssociation = null; val a40: ACTION_MANAGE_COMPANION_DEVICES = null; val a41: EXTRA_ASSOCIATION_ID = null; val a42: isDevicePresenceObservationEnabled = null; val a43: getId = null; val a44: getUserId = null; val a45: getPackageName = null; val a46: getTag = null; val a47: companion = null; val a48: association = null; val a49: device = null; val a50: android = null; val a51: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: CompanionDeviceManager = null; val a1: AssociationInfo = null; val a2: REQUEST_COMPANION_PROFILE_APP_STREAMING = null; val a3: REQUEST_COMPANION_PROFILE_AUTOMOTIVE_PROJECTION = null; val a4: REQUEST_COMPANION_PROFILE_COMPUTER = null; val a5: REQUEST_COMPANION_PROFILE_GLASSES = null; val a6: REQUEST_COMPANION_START_FOREGROUND_SERVICES_FROM_BACKGROUND = null; val a7: MANAGE_COMPANION_DEVICES = null; val a8: OBSERVE_COMPANION_DEVICE_PRESENCE = null; val a9: BIND_COMPANION_DEVICE_SERVICE = null; val a10: DEVICE_PROFILE_GLASSES = null; val a11: setNamePattern = null; val a12: addServiceUuid = null; val a13: setDeviceClass = null; val a14: setMajorDeviceClass = null; val a15: setScanFilter = null; val a16: setBssid = null; val a17: getLastTimeConnectedMs = null; val a18: getSystemDataSyncFlags = null; val a19: isNotifyOnDeviceNearby = null; val a20: getBleDevice = null; val a21: getBluetoothDevice = null; val a22: getWifiDevice = null; val a23: notifyDeviceAppeared = null; val a24: notifyDeviceDisappeared = null; val a25: DevicePresenceEvent = null; val a26: EVENT_BLE_APPEARED = null; val a27: EVENT_BLE_DISAPPEARED = null; val a28: EVENT_BT_CONNECTED = null; val a29: EVENT_BT_DISCONNECTED = null; val a30: ObservingDevicePresenceCallback = null; val a31: onDevicePresenceEvent = null; val a32: DEVICE_PROFILE_NEARBY_DEVICE_STREAMING = null; val a33: REQUEST_COMPANION_PROFILE_NEARBY_DEVICE_STREAMING = null; val a34: setForceConfirmation = null; val a35: setTag = null; val a36: getSelfManaged = null; val a37: getAssociationInfo = null; val a38: createAssociation = null; val a39: removeAssociation = null; val a40: ACTION_MANAGE_COMPANION_DEVICES = null; val a41: EXTRA_ASSOCIATION_ID = null; val a42: isDevicePresenceObservationEnabled = null; val a43: getId = null; val a44: getUserId = null; val a45: getPackageName = null; val a46: getTag = null; val a47: companion = null; val a48: association = null; val a49: device = null; val a50: android = null; val a51: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun companion382JsSwiftGroovyObjc() {
        // v0.1.382 companion audit: JS CompanionDeviceManager stays plain, Swift CompanionDeviceManager stays plain, Groovy BluetoothLeDeviceFilter dyes, ObjC CompanionDeviceManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = CompanionDeviceManager; const a1 = AssociationRequest; const a2 = AssociationInfo; const a3 = associate; const a4 = companion; const a5 = association; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = CompanionDeviceManager; const a1 = AssociationRequest; const a2 = AssociationInfo; const a3 = associate; const a4 = companion; const a5 = association; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = CompanionDeviceManager; const a1 = AssociationRequest; const a2 = AssociationInfo; const a3 = associate; const a4 = companion; const a5 = association; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = CompanionDeviceManager; const a1 = AssociationRequest; const a2 = AssociationInfo; const a3 = associate; const a4 = companion; const a5 = association; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: CompanionDeviceManager = x; let a1: AssociationRequest = x; let a2: AssociationInfo = x; let a3: associate = x; let a4: companion = x; let a5: association = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: CompanionDeviceManager = x; let a1: AssociationRequest = x; let a2: AssociationInfo = x; let a3: associate = x; let a4: companion = x; let a5: association = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: CompanionDeviceManager = x; let a1: AssociationRequest = x; let a2: AssociationInfo = x; let a3: associate = x; let a4: companion = x; let a5: association = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: CompanionDeviceManager = x; let a1: AssociationRequest = x; let a2: AssociationInfo = x; let a3: associate = x; let a4: companion = x; let a5: association = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: CompanionDeviceManager = x; var a1: AssociationRequest = x; var a2: AssociationInfo = x; var a3: companion = x; var a4: association = x; var a5: uikit = x; var a6: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CompanionDeviceManager = x; var a1: AssociationRequest = x; var a2: AssociationInfo = x; var a3: companion = x; var a4: association = x; var a5: uikit = x; var a6: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: CompanionDeviceManager = x; var a1: AssociationRequest = x; var a2: AssociationInfo = x; var a3: companion = x; var a4: association = x; var a5: uikit = x; var a6: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CompanionDeviceManager = x; var a1: AssociationRequest = x; var a2: AssociationInfo = x; var a3: companion = x; var a4: association = x; var a5: uikit = x; var a6: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("CompanionDeviceManager", "null", "AssociationRequest", "null", "AssociationInfo", "null", "AssociatedDevice", "null", "CompanionDeviceService", "null", "BluetoothDeviceFilter", "null", "BluetoothLeDeviceFilter", "null", "WifiDeviceFilter", "null", "DeviceFilter", "null", "null", "getAssociations", "null", "getMyAssociations", "null", "disassociate", "null", "hasNotificationAccess", "null", "requestNotificationAccess", "null", "startObservingDevicePresence", "null", "stopObservingDevicePresence", "null", "onDeviceAppeared", "null", "onDeviceDisappeared", "null", "onAssociationCreated", "null", "onAssociationPending", "null", "onAssociationRemoved", "null", "null", "onDeviceFound", "null", "DEVICE_PROFILE_WATCH", "null", "DEVICE_PROFILE_APP_STREAMING", "null", "DEVICE_PROFILE_AUTOMOTIVE_PROJECTION", "null", "DEVICE_PROFILE_COMPUTER", "null", "COMPANION_DEVICE_SERVICE", "null", "EXTRA_DEVICE", "null", "EXTRA_ASSOCIATION", "null", "REQUEST_COMPANION_PROFILE_WATCH", "null", "REQUEST_COMPANION_RUN_IN_BACKGROUND", "null", "REQUEST_COMPANION_USE_DATA_IN_BACKGROUND", "null", "REQUEST_COMPANION_SELF_MANAGED", "null", "FEATURE_COMPANION_DEVICE_SETUP", "null", "setDeviceFilter", "null", "setSingleDevice", "null", "setDisplayName", "null", "setDeviceProfile", "null", "getDisplayName", "null", "getDeviceMacAddress", "null", "isSelfManaged", "null", "getAssociatedDevice", "null", "getDeviceProfile", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("CompanionDeviceManager a0 = null; AssociationRequest a1 = null; AssociationInfo a2 = null; AssociatedDevice a3 = null; CompanionDeviceService a4 = null; BluetoothDeviceFilter a5 = null; BluetoothLeDeviceFilter a6 = null; WifiDeviceFilter a7 = null; DeviceFilter a8 = null; associate a9 = null; getAssociations a10 = null; getMyAssociations a11 = null; disassociate a12 = null; hasNotificationAccess a13 = null; requestNotificationAccess a14 = null; startObservingDevicePresence a15 = null; stopObservingDevicePresence a16 = null; onDeviceAppeared a17 = null; onDeviceDisappeared a18 = null; onAssociationCreated a19 = null; onAssociationPending a20 = null; onAssociationRemoved a21 = null; onFailure a22 = null; onDeviceFound a23 = null; DEVICE_PROFILE_WATCH a24 = null; DEVICE_PROFILE_APP_STREAMING a25 = null; DEVICE_PROFILE_AUTOMOTIVE_PROJECTION a26 = null; DEVICE_PROFILE_COMPUTER a27 = null; COMPANION_DEVICE_SERVICE a28 = null; EXTRA_DEVICE a29 = null; EXTRA_ASSOCIATION a30 = null; REQUEST_COMPANION_PROFILE_WATCH a31 = null; REQUEST_COMPANION_RUN_IN_BACKGROUND a32 = null; REQUEST_COMPANION_USE_DATA_IN_BACKGROUND a33 = null; REQUEST_COMPANION_SELF_MANAGED a34 = null; FEATURE_COMPANION_DEVICE_SETUP a35 = null; setDeviceFilter a36 = null; setSingleDevice a37 = null; setDisplayName a38 = null; setDeviceProfile a39 = null; getDisplayName a40 = null; getDeviceMacAddress a41 = null; isSelfManaged a42 = null; getAssociatedDevice a43 = null; getDeviceProfile a44 = null; companion a45 = null; association a46 = null; device a47 = null; android a48 = null; androidx a49 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("CompanionDeviceManager a0 = null; AssociationRequest a1 = null; AssociationInfo a2 = null; AssociatedDevice a3 = null; CompanionDeviceService a4 = null; BluetoothDeviceFilter a5 = null; BluetoothLeDeviceFilter a6 = null; WifiDeviceFilter a7 = null; DeviceFilter a8 = null; associate a9 = null; getAssociations a10 = null; getMyAssociations a11 = null; disassociate a12 = null; hasNotificationAccess a13 = null; requestNotificationAccess a14 = null; startObservingDevicePresence a15 = null; stopObservingDevicePresence a16 = null; onDeviceAppeared a17 = null; onDeviceDisappeared a18 = null; onAssociationCreated a19 = null; onAssociationPending a20 = null; onAssociationRemoved a21 = null; onFailure a22 = null; onDeviceFound a23 = null; DEVICE_PROFILE_WATCH a24 = null; DEVICE_PROFILE_APP_STREAMING a25 = null; DEVICE_PROFILE_AUTOMOTIVE_PROJECTION a26 = null; DEVICE_PROFILE_COMPUTER a27 = null; COMPANION_DEVICE_SERVICE a28 = null; EXTRA_DEVICE a29 = null; EXTRA_ASSOCIATION a30 = null; REQUEST_COMPANION_PROFILE_WATCH a31 = null; REQUEST_COMPANION_RUN_IN_BACKGROUND a32 = null; REQUEST_COMPANION_USE_DATA_IN_BACKGROUND a33 = null; REQUEST_COMPANION_SELF_MANAGED a34 = null; FEATURE_COMPANION_DEVICE_SETUP a35 = null; setDeviceFilter a36 = null; setSingleDevice a37 = null; setDisplayName a38 = null; setDeviceProfile a39 = null; getDisplayName a40 = null; getDeviceMacAddress a41 = null; isSelfManaged a42 = null; getAssociatedDevice a43 = null; getDeviceProfile a44 = null; companion a45 = null; association a46 = null; device a47 = null; android a48 = null; androidx a49 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("CompanionDeviceManager", "null", "AssociationInfo", "null", "REQUEST_COMPANION_PROFILE_APP_STREAMING", "null", "REQUEST_COMPANION_PROFILE_AUTOMOTIVE_PROJECTION", "null", "REQUEST_COMPANION_PROFILE_COMPUTER", "null", "REQUEST_COMPANION_PROFILE_GLASSES", "null", "REQUEST_COMPANION_START_FOREGROUND_SERVICES_FROM_BACKGROUND", "null", "MANAGE_COMPANION_DEVICES", "null", "OBSERVE_COMPANION_DEVICE_PRESENCE", "null", "BIND_COMPANION_DEVICE_SERVICE", "null", "DEVICE_PROFILE_GLASSES", "null", "setNamePattern", "null", "addServiceUuid", "null", "setDeviceClass", "null", "setMajorDeviceClass", "null", "setScanFilter", "null", "setBssid", "null", "getLastTimeConnectedMs", "null", "getSystemDataSyncFlags", "null", "isNotifyOnDeviceNearby", "null", "getBleDevice", "null", "getBluetoothDevice", "null", "getWifiDevice", "null", "notifyDeviceAppeared", "null", "notifyDeviceDisappeared", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "getUserId", "null", "getPackageName", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("CompanionDeviceManager a0 = null; AssociationInfo a1 = null; REQUEST_COMPANION_PROFILE_APP_STREAMING a2 = null; REQUEST_COMPANION_PROFILE_AUTOMOTIVE_PROJECTION a3 = null; REQUEST_COMPANION_PROFILE_COMPUTER a4 = null; REQUEST_COMPANION_PROFILE_GLASSES a5 = null; REQUEST_COMPANION_START_FOREGROUND_SERVICES_FROM_BACKGROUND a6 = null; MANAGE_COMPANION_DEVICES a7 = null; OBSERVE_COMPANION_DEVICE_PRESENCE a8 = null; BIND_COMPANION_DEVICE_SERVICE a9 = null; DEVICE_PROFILE_GLASSES a10 = null; setNamePattern a11 = null; addServiceUuid a12 = null; setDeviceClass a13 = null; setMajorDeviceClass a14 = null; setScanFilter a15 = null; setBssid a16 = null; getLastTimeConnectedMs a17 = null; getSystemDataSyncFlags a18 = null; isNotifyOnDeviceNearby a19 = null; getBleDevice a20 = null; getBluetoothDevice a21 = null; getWifiDevice a22 = null; notifyDeviceAppeared a23 = null; notifyDeviceDisappeared a24 = null; DevicePresenceEvent a25 = null; EVENT_BLE_APPEARED a26 = null; EVENT_BLE_DISAPPEARED a27 = null; EVENT_BT_CONNECTED a28 = null; EVENT_BT_DISCONNECTED a29 = null; ObservingDevicePresenceCallback a30 = null; onDevicePresenceEvent a31 = null; DEVICE_PROFILE_NEARBY_DEVICE_STREAMING a32 = null; REQUEST_COMPANION_PROFILE_NEARBY_DEVICE_STREAMING a33 = null; setForceConfirmation a34 = null; setTag a35 = null; getSelfManaged a36 = null; getAssociationInfo a37 = null; createAssociation a38 = null; removeAssociation a39 = null; ACTION_MANAGE_COMPANION_DEVICES a40 = null; EXTRA_ASSOCIATION_ID a41 = null; isDevicePresenceObservationEnabled a42 = null; getId a43 = null; getUserId a44 = null; getPackageName a45 = null; getTag a46 = null; companion a47 = null; association a48 = null; device a49 = null; android a50 = null; androidx a51 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("CompanionDeviceManager a0 = null; AssociationInfo a1 = null; REQUEST_COMPANION_PROFILE_APP_STREAMING a2 = null; REQUEST_COMPANION_PROFILE_AUTOMOTIVE_PROJECTION a3 = null; REQUEST_COMPANION_PROFILE_COMPUTER a4 = null; REQUEST_COMPANION_PROFILE_GLASSES a5 = null; REQUEST_COMPANION_START_FOREGROUND_SERVICES_FROM_BACKGROUND a6 = null; MANAGE_COMPANION_DEVICES a7 = null; OBSERVE_COMPANION_DEVICE_PRESENCE a8 = null; BIND_COMPANION_DEVICE_SERVICE a9 = null; DEVICE_PROFILE_GLASSES a10 = null; setNamePattern a11 = null; addServiceUuid a12 = null; setDeviceClass a13 = null; setMajorDeviceClass a14 = null; setScanFilter a15 = null; setBssid a16 = null; getLastTimeConnectedMs a17 = null; getSystemDataSyncFlags a18 = null; isNotifyOnDeviceNearby a19 = null; getBleDevice a20 = null; getBluetoothDevice a21 = null; getWifiDevice a22 = null; notifyDeviceAppeared a23 = null; notifyDeviceDisappeared a24 = null; DevicePresenceEvent a25 = null; EVENT_BLE_APPEARED a26 = null; EVENT_BLE_DISAPPEARED a27 = null; EVENT_BT_CONNECTED a28 = null; EVENT_BT_DISCONNECTED a29 = null; ObservingDevicePresenceCallback a30 = null; onDevicePresenceEvent a31 = null; DEVICE_PROFILE_NEARBY_DEVICE_STREAMING a32 = null; REQUEST_COMPANION_PROFILE_NEARBY_DEVICE_STREAMING a33 = null; setForceConfirmation a34 = null; setTag a35 = null; getSelfManaged a36 = null; getAssociationInfo a37 = null; createAssociation a38 = null; removeAssociation a39 = null; ACTION_MANAGE_COMPANION_DEVICES a40 = null; EXTRA_ASSOCIATION_ID a41 = null; isDevicePresenceObservationEnabled a42 = null; getId a43 = null; getUserId a44 = null; getPackageName a45 = null; getTag a46 = null; companion a47 = null; association a48 = null; device a49 = null; android a50 = null; androidx a51 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CompanionDeviceManager *a0 = nil; AssociationRequest *a1 = nil; AssociationInfo *a2 = nil; companion *a3 = nil; association *a4 = nil; foundation *a5 = nil; uikit *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CompanionDeviceManager *a0 = nil; AssociationRequest *a1 = nil; AssociationInfo *a2 = nil; companion *a3 = nil; association *a4 = nil; foundation *a5 = nil; uikit *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CompanionDeviceManager *a0 = nil; AssociationRequest *a1 = nil; AssociationInfo *a2 = nil; companion *a3 = nil; association *a4 = nil; foundation *a5 = nil; uikit *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CompanionDeviceManager *a0 = nil; AssociationRequest *a1 = nil; AssociationInfo *a2 = nil; companion *a3 = nil; association *a4 = nil; foundation *a5 = nil; uikit *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun companion382DartCsHtmlPythonConfirm() {
        // v0.1.382 companion audit: Dart CompanionDeviceManager stays plain, C# CompanionDeviceManager stays plain; HTML data-companion and companion dye as before, Python CompanionDeviceManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: CompanionDeviceManager = x; var a1: AssociationRequest = x; var a2: AssociationInfo = x; var a3: companion = x; var a4: association = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CompanionDeviceManager = x; var a1: AssociationRequest = x; var a2: AssociationInfo = x; var a3: companion = x; var a4: association = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: CompanionDeviceManager = x; var a1: AssociationRequest = x; var a2: AssociationInfo = x; var a3: companion = x; var a4: association = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CompanionDeviceManager = x; var a1: AssociationRequest = x; var a2: AssociationInfo = x; var a3: companion = x; var a4: association = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("CompanionDeviceManager a0 = null; AssociationRequest a1 = null; AssociationInfo a2 = null; IsSelfManaged a3 = null; GetAssociations a4 = null; companion a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("CompanionDeviceManager a0 = null; AssociationRequest a1 = null; AssociationInfo a2 = null; IsSelfManaged a3 = null; GetAssociations a4 = null; companion a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("CompanionDeviceManager a0 = null; AssociationRequest a1 = null; AssociationInfo a2 = null; IsSelfManaged a3 = null; GetAssociations a4 = null; companion a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("CompanionDeviceManager a0 = null; AssociationRequest a1 = null; AssociationInfo a2 = null; IsSelfManaged a3 = null; GetAssociations a4 = null; companion a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-companion", "companion", "</div", "<script", "</script"),
            keywords("<div data-companion=\"app\" companion=\"x\"></div><script>const a = companion;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-companion=\"app\" companion=\"x\"></div><script>const a = companion;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-companion", "companion", "</div", "<script", "</script"),
            keywords("<div data-companion=\"app\" companion=\"x\"></div><script>const a = companion;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-companion=\"app\" companion=\"x\"></div><script>const a = companion;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = CompanionDeviceManager\nb = AssociationRequest\nc = AssociationInfo\nd = companion\ne = association\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CompanionDeviceManager\nb = AssociationRequest\nc = AssociationInfo\nd = companion\ne = association\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = CompanionDeviceManager\nb = AssociationRequest\nc = AssociationInfo\nd = companion\ne = association\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CompanionDeviceManager\nb = AssociationRequest\nc = AssociationInfo\nd = companion\ne = association\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: CompanionManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: CompanionManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 382\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 382\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 382\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 382\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = CompanionManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CompanionManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 382; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 382; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 382\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 382\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 382\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 382\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 382; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 382; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 382; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 382; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: CompanionManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: CompanionManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 382\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 382\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 382\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 382\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = CompanionManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CompanionManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 382; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 382; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 382\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 382\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 382\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 382\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 382; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 382; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 382; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 382; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("CompanionManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("CompanionManager true", SyntaxLanguage.PLAIN)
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
            keywords("CompanionManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("CompanionManager true", SyntaxLanguage.PLAIN)
        )
    }
}
