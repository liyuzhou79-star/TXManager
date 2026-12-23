package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageBtDeepTest: btdeep audit tests
 * in v0.1.433 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageBtDeepTest {

    @Test
    fun btdeep433KotlinJavaScala() {
        // v0.1.433 btdeep audit: Kotlin getDefaultAdapter and createBond, Java getDefaultAdapter, Scala getDefaultAdapter, BluetoothAdapter dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "BluetoothAdapter", "val", "BluetoothDevice", "val", "BluetoothManager", "val", "BluetoothGatt", "val", "BluetoothGattCharacteristic", "val", "BluetoothLeScanner", "val", "ScanCallback", "val", "ScanSettings", "val", "AdvertiseSettings", "val", "CompanionDeviceManager", "val", "BluetoothDeviceFilter", "val", "startDiscovery", "val", "discoverServices", "val", "startScan", "val", "startAdvertising", "val", "AssociationRequest", "val", "AssociationInfo", "val", "getDefaultAdapter", "val", "cancelDiscovery", "val", "getBondedDevices", "val", "isDiscovering", "val", "getRemoteDevice", "val", "checkBluetoothAddress", "val", "listenUsingRfcommWithServiceRecord", "val", "listenUsingInsecureRfcommWithServiceRecord", "val", "ACTION_STATE_CHANGED", "val", "ACTION_DISCOVERY_STARTED", "val", "ACTION_DISCOVERY_FINISHED", "val", "ACTION_REQUEST_ENABLE", "val", "ACTION_REQUEST_DISCOVERABLE", "val", "STATE_TURNING_ON", "val", "STATE_TURNING_OFF", "val", "SCAN_MODE_CONNECTABLE_DISCOVERABLE", "val", "ACTION_BOND_STATE_CHANGED", "val", "ACTION_ACL_CONNECTED", "val", "ACTION_ACL_DISCONNECTED", "val", "BOND_NONE", "val", "BOND_BONDING", "val", "BOND_BONDED", "val", "DEVICE_TYPE_CLASSIC", "val", "DEVICE_TYPE_LE", "val", "createBond", "val", "removeBond", "val", "getUuids", "val", "fetchUuidsWithSdp", "val", "createRfcommSocketToServiceRecord", "val", "createInsecureRfcommSocketToServiceRecord", "val", "createL2capChannel", "val", "connectGatt", "val", "getBondState", "val", "getBluetoothClass", "val", "GATT_SUCCESS", "val", "GATT_FAILURE", "val", "GATT_READ_NOT_PERMITTED", "val", "GATT_WRITE_NOT_PERMITTED", "val", "readCharacteristic", "val", "writeCharacteristic", "val", "readDescriptor", "val", "writeDescriptor", "val", "setCharacteristicNotification", "val", "requestMtu", "val", "requestConnectionPriority", "val", "notifyCharacteristicChanged", "val", "SCAN_MODE_LOW_POWER", "val", "SCAN_MODE_BALANCED", "val", "SCAN_MODE_LOW_LATENCY", "val", "CALLBACK_TYPE_ALL_MATCHES", "val", "CALLBACK_TYPE_FIRST_MATCH", "val", "CALLBACK_TYPE_MATCH_LOST", "val", "MATCH_MODE_AGGRESSIVE", "val", "MATCH_MODE_STICKY", "val", "ADVERTISE_MODE_LOW_POWER", "val", "ADVERTISE_MODE_LOW_LATENCY", "val", "ADVERTISE_TX_POWER_HIGH", "val", "ADVERTISE_TX_POWER_ULTRA_LOW", "val", "onStartSuccess", "val", "onStartFailure", "val", "onScanResult", "val", "onBatchScanResults", "val", "onScanFailed", "val", "BluetoothHearingAid", "val", "BluetoothCsipSetCoordinator", "val", "BluetoothVolumeControl", "val", "BluetoothStatusCodes", "val", "ERROR_BLUETOOTH_NOT_ENABLED", "val", "ERROR_BLUETOOTH_NOT_ALLOWED", "val", "ERROR_DEVICE_NOT_BONDED", "val", "getProfileProxy", "val", "closeProfileProxy", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: BluetoothAdapter = x; val a1: BluetoothDevice = x; val a2: BluetoothManager = x; val a3: BluetoothGatt = x; val a4: BluetoothGattCharacteristic = x; val a5: BluetoothLeScanner = x; val a6: ScanCallback = x; val a7: ScanSettings = x; val a8: AdvertiseSettings = x; val a9: CompanionDeviceManager = x; val a10: BluetoothDeviceFilter = x; val a11: startDiscovery = x; val a12: discoverServices = x; val a13: startScan = x; val a14: startAdvertising = x; val a15: AssociationRequest = x; val a16: AssociationInfo = x; val a17: getDefaultAdapter = x; val a18: cancelDiscovery = x; val a19: getBondedDevices = x; val a20: isDiscovering = x; val a21: getRemoteDevice = x; val a22: checkBluetoothAddress = x; val a23: listenUsingRfcommWithServiceRecord = x; val a24: listenUsingInsecureRfcommWithServiceRecord = x; val a25: ACTION_STATE_CHANGED = x; val a26: ACTION_DISCOVERY_STARTED = x; val a27: ACTION_DISCOVERY_FINISHED = x; val a28: ACTION_REQUEST_ENABLE = x; val a29: ACTION_REQUEST_DISCOVERABLE = x; val a30: STATE_TURNING_ON = x; val a31: STATE_TURNING_OFF = x; val a32: SCAN_MODE_CONNECTABLE_DISCOVERABLE = x; val a33: ACTION_BOND_STATE_CHANGED = x; val a34: ACTION_ACL_CONNECTED = x; val a35: ACTION_ACL_DISCONNECTED = x; val a36: BOND_NONE = x; val a37: BOND_BONDING = x; val a38: BOND_BONDED = x; val a39: DEVICE_TYPE_CLASSIC = x; val a40: DEVICE_TYPE_LE = x; val a41: createBond = x; val a42: removeBond = x; val a43: getUuids = x; val a44: fetchUuidsWithSdp = x; val a45: createRfcommSocketToServiceRecord = x; val a46: createInsecureRfcommSocketToServiceRecord = x; val a47: createL2capChannel = x; val a48: connectGatt = x; val a49: getBondState = x; val a50: getBluetoothClass = x; val a51: GATT_SUCCESS = x; val a52: GATT_FAILURE = x; val a53: GATT_READ_NOT_PERMITTED = x; val a54: GATT_WRITE_NOT_PERMITTED = x; val a55: readCharacteristic = x; val a56: writeCharacteristic = x; val a57: readDescriptor = x; val a58: writeDescriptor = x; val a59: setCharacteristicNotification = x; val a60: requestMtu = x; val a61: requestConnectionPriority = x; val a62: notifyCharacteristicChanged = x; val a63: SCAN_MODE_LOW_POWER = x; val a64: SCAN_MODE_BALANCED = x; val a65: SCAN_MODE_LOW_LATENCY = x; val a66: CALLBACK_TYPE_ALL_MATCHES = x; val a67: CALLBACK_TYPE_FIRST_MATCH = x; val a68: CALLBACK_TYPE_MATCH_LOST = x; val a69: MATCH_MODE_AGGRESSIVE = x; val a70: MATCH_MODE_STICKY = x; val a71: ADVERTISE_MODE_LOW_POWER = x; val a72: ADVERTISE_MODE_LOW_LATENCY = x; val a73: ADVERTISE_TX_POWER_HIGH = x; val a74: ADVERTISE_TX_POWER_ULTRA_LOW = x; val a75: onStartSuccess = x; val a76: onStartFailure = x; val a77: onScanResult = x; val a78: onBatchScanResults = x; val a79: onScanFailed = x; val a80: BluetoothHearingAid = x; val a81: BluetoothCsipSetCoordinator = x; val a82: BluetoothVolumeControl = x; val a83: BluetoothStatusCodes = x; val a84: ERROR_BLUETOOTH_NOT_ENABLED = x; val a85: ERROR_BLUETOOTH_NOT_ALLOWED = x; val a86: ERROR_DEVICE_NOT_BONDED = x; val a87: getProfileProxy = x; val a88: closeProfileProxy = x; val a89: bluetooth = x; val a90: ble = x; val a91: gatt = x; val a92: android = x; val a93: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BluetoothAdapter = x; val a1: BluetoothDevice = x; val a2: BluetoothManager = x; val a3: BluetoothGatt = x; val a4: BluetoothGattCharacteristic = x; val a5: BluetoothLeScanner = x; val a6: ScanCallback = x; val a7: ScanSettings = x; val a8: AdvertiseSettings = x; val a9: CompanionDeviceManager = x; val a10: BluetoothDeviceFilter = x; val a11: startDiscovery = x; val a12: discoverServices = x; val a13: startScan = x; val a14: startAdvertising = x; val a15: AssociationRequest = x; val a16: AssociationInfo = x; val a17: getDefaultAdapter = x; val a18: cancelDiscovery = x; val a19: getBondedDevices = x; val a20: isDiscovering = x; val a21: getRemoteDevice = x; val a22: checkBluetoothAddress = x; val a23: listenUsingRfcommWithServiceRecord = x; val a24: listenUsingInsecureRfcommWithServiceRecord = x; val a25: ACTION_STATE_CHANGED = x; val a26: ACTION_DISCOVERY_STARTED = x; val a27: ACTION_DISCOVERY_FINISHED = x; val a28: ACTION_REQUEST_ENABLE = x; val a29: ACTION_REQUEST_DISCOVERABLE = x; val a30: STATE_TURNING_ON = x; val a31: STATE_TURNING_OFF = x; val a32: SCAN_MODE_CONNECTABLE_DISCOVERABLE = x; val a33: ACTION_BOND_STATE_CHANGED = x; val a34: ACTION_ACL_CONNECTED = x; val a35: ACTION_ACL_DISCONNECTED = x; val a36: BOND_NONE = x; val a37: BOND_BONDING = x; val a38: BOND_BONDED = x; val a39: DEVICE_TYPE_CLASSIC = x; val a40: DEVICE_TYPE_LE = x; val a41: createBond = x; val a42: removeBond = x; val a43: getUuids = x; val a44: fetchUuidsWithSdp = x; val a45: createRfcommSocketToServiceRecord = x; val a46: createInsecureRfcommSocketToServiceRecord = x; val a47: createL2capChannel = x; val a48: connectGatt = x; val a49: getBondState = x; val a50: getBluetoothClass = x; val a51: GATT_SUCCESS = x; val a52: GATT_FAILURE = x; val a53: GATT_READ_NOT_PERMITTED = x; val a54: GATT_WRITE_NOT_PERMITTED = x; val a55: readCharacteristic = x; val a56: writeCharacteristic = x; val a57: readDescriptor = x; val a58: writeDescriptor = x; val a59: setCharacteristicNotification = x; val a60: requestMtu = x; val a61: requestConnectionPriority = x; val a62: notifyCharacteristicChanged = x; val a63: SCAN_MODE_LOW_POWER = x; val a64: SCAN_MODE_BALANCED = x; val a65: SCAN_MODE_LOW_LATENCY = x; val a66: CALLBACK_TYPE_ALL_MATCHES = x; val a67: CALLBACK_TYPE_FIRST_MATCH = x; val a68: CALLBACK_TYPE_MATCH_LOST = x; val a69: MATCH_MODE_AGGRESSIVE = x; val a70: MATCH_MODE_STICKY = x; val a71: ADVERTISE_MODE_LOW_POWER = x; val a72: ADVERTISE_MODE_LOW_LATENCY = x; val a73: ADVERTISE_TX_POWER_HIGH = x; val a74: ADVERTISE_TX_POWER_ULTRA_LOW = x; val a75: onStartSuccess = x; val a76: onStartFailure = x; val a77: onScanResult = x; val a78: onBatchScanResults = x; val a79: onScanFailed = x; val a80: BluetoothHearingAid = x; val a81: BluetoothCsipSetCoordinator = x; val a82: BluetoothVolumeControl = x; val a83: BluetoothStatusCodes = x; val a84: ERROR_BLUETOOTH_NOT_ENABLED = x; val a85: ERROR_BLUETOOTH_NOT_ALLOWED = x; val a86: ERROR_DEVICE_NOT_BONDED = x; val a87: getProfileProxy = x; val a88: closeProfileProxy = x; val a89: bluetooth = x; val a90: ble = x; val a91: gatt = x; val a92: android = x; val a93: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "companion", "val", "val", "val", "PENDING", "val", "val", "val", "val", "true"),
            keywords("val a0: bluetooth = x; val a1: ble = x; val a2: gatt = x; val a3: scan = x; val a4: bond = x; val a5: pairing = x; val a6: advertise = x; val a7: characteristic = x; val a8: descriptor = x; val a9: mtu = x; val a10: rfcomm = x; val a11: companion = x; val a12: OK = x; val a13: ERROR = x; val a14: PENDING = x; val a15: ACTIVE = x; val a16: android = x; val a17: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: bluetooth = x; val a1: ble = x; val a2: gatt = x; val a3: scan = x; val a4: bond = x; val a5: pairing = x; val a6: advertise = x; val a7: characteristic = x; val a8: descriptor = x; val a9: mtu = x; val a10: rfcomm = x; val a11: companion = x; val a12: OK = x; val a13: ERROR = x; val a14: PENDING = x; val a15: ACTIVE = x; val a16: android = x; val a17: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("BluetoothAdapter", "null", "BluetoothDevice", "null", "BluetoothManager", "null", "BluetoothGatt", "null", "BluetoothGattCharacteristic", "null", "BluetoothLeScanner", "null", "ScanCallback", "null", "ScanSettings", "null", "AdvertiseSettings", "null", "CompanionDeviceManager", "null", "BluetoothDeviceFilter", "null", "startDiscovery", "null", "discoverServices", "null", "startScan", "null", "startAdvertising", "null", "AssociationRequest", "null", "AssociationInfo", "null", "getDefaultAdapter", "null", "cancelDiscovery", "null", "getBondedDevices", "null", "isDiscovering", "null", "getRemoteDevice", "null", "checkBluetoothAddress", "null", "listenUsingRfcommWithServiceRecord", "null", "listenUsingInsecureRfcommWithServiceRecord", "null", "ACTION_STATE_CHANGED", "null", "ACTION_DISCOVERY_STARTED", "null", "ACTION_DISCOVERY_FINISHED", "null", "ACTION_REQUEST_ENABLE", "null", "ACTION_REQUEST_DISCOVERABLE", "null", "STATE_TURNING_ON", "null", "STATE_TURNING_OFF", "null", "SCAN_MODE_CONNECTABLE_DISCOVERABLE", "null", "ACTION_BOND_STATE_CHANGED", "null", "ACTION_ACL_CONNECTED", "null", "ACTION_ACL_DISCONNECTED", "null", "BOND_NONE", "null", "BOND_BONDING", "null", "BOND_BONDED", "null", "DEVICE_TYPE_CLASSIC", "null", "DEVICE_TYPE_LE", "null", "createBond", "null", "removeBond", "null", "getUuids", "null", "fetchUuidsWithSdp", "null", "createRfcommSocketToServiceRecord", "null", "createInsecureRfcommSocketToServiceRecord", "null", "createL2capChannel", "null", "connectGatt", "null", "getBondState", "null", "getBluetoothClass", "null", "GATT_SUCCESS", "null", "GATT_FAILURE", "null", "GATT_READ_NOT_PERMITTED", "null", "GATT_WRITE_NOT_PERMITTED", "null", "readCharacteristic", "null", "writeCharacteristic", "null", "readDescriptor", "null", "writeDescriptor", "null", "setCharacteristicNotification", "null", "requestMtu", "null", "requestConnectionPriority", "null", "notifyCharacteristicChanged", "null", "SCAN_MODE_LOW_POWER", "null", "SCAN_MODE_BALANCED", "null", "SCAN_MODE_LOW_LATENCY", "null", "CALLBACK_TYPE_ALL_MATCHES", "null", "CALLBACK_TYPE_FIRST_MATCH", "null", "CALLBACK_TYPE_MATCH_LOST", "null", "MATCH_MODE_AGGRESSIVE", "null", "MATCH_MODE_STICKY", "null", "ADVERTISE_MODE_LOW_POWER", "null", "ADVERTISE_MODE_LOW_LATENCY", "null", "ADVERTISE_TX_POWER_HIGH", "null", "ADVERTISE_TX_POWER_ULTRA_LOW", "null", "onStartSuccess", "null", "onStartFailure", "null", "onScanResult", "null", "onBatchScanResults", "null", "onScanFailed", "null", "BluetoothHearingAid", "null", "BluetoothCsipSetCoordinator", "null", "BluetoothVolumeControl", "null", "BluetoothStatusCodes", "null", "ERROR_BLUETOOTH_NOT_ENABLED", "null", "ERROR_BLUETOOTH_NOT_ALLOWED", "null", "ERROR_DEVICE_NOT_BONDED", "null", "getProfileProxy", "null", "closeProfileProxy", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("BluetoothAdapter a0 = null; BluetoothDevice a1 = null; BluetoothManager a2 = null; BluetoothGatt a3 = null; BluetoothGattCharacteristic a4 = null; BluetoothLeScanner a5 = null; ScanCallback a6 = null; ScanSettings a7 = null; AdvertiseSettings a8 = null; CompanionDeviceManager a9 = null; BluetoothDeviceFilter a10 = null; startDiscovery a11 = null; discoverServices a12 = null; startScan a13 = null; startAdvertising a14 = null; AssociationRequest a15 = null; AssociationInfo a16 = null; getDefaultAdapter a17 = null; cancelDiscovery a18 = null; getBondedDevices a19 = null; isDiscovering a20 = null; getRemoteDevice a21 = null; checkBluetoothAddress a22 = null; listenUsingRfcommWithServiceRecord a23 = null; listenUsingInsecureRfcommWithServiceRecord a24 = null; ACTION_STATE_CHANGED a25 = null; ACTION_DISCOVERY_STARTED a26 = null; ACTION_DISCOVERY_FINISHED a27 = null; ACTION_REQUEST_ENABLE a28 = null; ACTION_REQUEST_DISCOVERABLE a29 = null; STATE_TURNING_ON a30 = null; STATE_TURNING_OFF a31 = null; SCAN_MODE_CONNECTABLE_DISCOVERABLE a32 = null; ACTION_BOND_STATE_CHANGED a33 = null; ACTION_ACL_CONNECTED a34 = null; ACTION_ACL_DISCONNECTED a35 = null; BOND_NONE a36 = null; BOND_BONDING a37 = null; BOND_BONDED a38 = null; DEVICE_TYPE_CLASSIC a39 = null; DEVICE_TYPE_LE a40 = null; createBond a41 = null; removeBond a42 = null; getUuids a43 = null; fetchUuidsWithSdp a44 = null; createRfcommSocketToServiceRecord a45 = null; createInsecureRfcommSocketToServiceRecord a46 = null; createL2capChannel a47 = null; connectGatt a48 = null; getBondState a49 = null; getBluetoothClass a50 = null; GATT_SUCCESS a51 = null; GATT_FAILURE a52 = null; GATT_READ_NOT_PERMITTED a53 = null; GATT_WRITE_NOT_PERMITTED a54 = null; readCharacteristic a55 = null; writeCharacteristic a56 = null; readDescriptor a57 = null; writeDescriptor a58 = null; setCharacteristicNotification a59 = null; requestMtu a60 = null; requestConnectionPriority a61 = null; notifyCharacteristicChanged a62 = null; SCAN_MODE_LOW_POWER a63 = null; SCAN_MODE_BALANCED a64 = null; SCAN_MODE_LOW_LATENCY a65 = null; CALLBACK_TYPE_ALL_MATCHES a66 = null; CALLBACK_TYPE_FIRST_MATCH a67 = null; CALLBACK_TYPE_MATCH_LOST a68 = null; MATCH_MODE_AGGRESSIVE a69 = null; MATCH_MODE_STICKY a70 = null; ADVERTISE_MODE_LOW_POWER a71 = null; ADVERTISE_MODE_LOW_LATENCY a72 = null; ADVERTISE_TX_POWER_HIGH a73 = null; ADVERTISE_TX_POWER_ULTRA_LOW a74 = null; onStartSuccess a75 = null; onStartFailure a76 = null; onScanResult a77 = null; onBatchScanResults a78 = null; onScanFailed a79 = null; BluetoothHearingAid a80 = null; BluetoothCsipSetCoordinator a81 = null; BluetoothVolumeControl a82 = null; BluetoothStatusCodes a83 = null; ERROR_BLUETOOTH_NOT_ENABLED a84 = null; ERROR_BLUETOOTH_NOT_ALLOWED a85 = null; ERROR_DEVICE_NOT_BONDED a86 = null; getProfileProxy a87 = null; closeProfileProxy a88 = null; bluetooth a89 = null; ble a90 = null; gatt a91 = null; android a92 = null; androidx a93 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("BluetoothAdapter a0 = null; BluetoothDevice a1 = null; BluetoothManager a2 = null; BluetoothGatt a3 = null; BluetoothGattCharacteristic a4 = null; BluetoothLeScanner a5 = null; ScanCallback a6 = null; ScanSettings a7 = null; AdvertiseSettings a8 = null; CompanionDeviceManager a9 = null; BluetoothDeviceFilter a10 = null; startDiscovery a11 = null; discoverServices a12 = null; startScan a13 = null; startAdvertising a14 = null; AssociationRequest a15 = null; AssociationInfo a16 = null; getDefaultAdapter a17 = null; cancelDiscovery a18 = null; getBondedDevices a19 = null; isDiscovering a20 = null; getRemoteDevice a21 = null; checkBluetoothAddress a22 = null; listenUsingRfcommWithServiceRecord a23 = null; listenUsingInsecureRfcommWithServiceRecord a24 = null; ACTION_STATE_CHANGED a25 = null; ACTION_DISCOVERY_STARTED a26 = null; ACTION_DISCOVERY_FINISHED a27 = null; ACTION_REQUEST_ENABLE a28 = null; ACTION_REQUEST_DISCOVERABLE a29 = null; STATE_TURNING_ON a30 = null; STATE_TURNING_OFF a31 = null; SCAN_MODE_CONNECTABLE_DISCOVERABLE a32 = null; ACTION_BOND_STATE_CHANGED a33 = null; ACTION_ACL_CONNECTED a34 = null; ACTION_ACL_DISCONNECTED a35 = null; BOND_NONE a36 = null; BOND_BONDING a37 = null; BOND_BONDED a38 = null; DEVICE_TYPE_CLASSIC a39 = null; DEVICE_TYPE_LE a40 = null; createBond a41 = null; removeBond a42 = null; getUuids a43 = null; fetchUuidsWithSdp a44 = null; createRfcommSocketToServiceRecord a45 = null; createInsecureRfcommSocketToServiceRecord a46 = null; createL2capChannel a47 = null; connectGatt a48 = null; getBondState a49 = null; getBluetoothClass a50 = null; GATT_SUCCESS a51 = null; GATT_FAILURE a52 = null; GATT_READ_NOT_PERMITTED a53 = null; GATT_WRITE_NOT_PERMITTED a54 = null; readCharacteristic a55 = null; writeCharacteristic a56 = null; readDescriptor a57 = null; writeDescriptor a58 = null; setCharacteristicNotification a59 = null; requestMtu a60 = null; requestConnectionPriority a61 = null; notifyCharacteristicChanged a62 = null; SCAN_MODE_LOW_POWER a63 = null; SCAN_MODE_BALANCED a64 = null; SCAN_MODE_LOW_LATENCY a65 = null; CALLBACK_TYPE_ALL_MATCHES a66 = null; CALLBACK_TYPE_FIRST_MATCH a67 = null; CALLBACK_TYPE_MATCH_LOST a68 = null; MATCH_MODE_AGGRESSIVE a69 = null; MATCH_MODE_STICKY a70 = null; ADVERTISE_MODE_LOW_POWER a71 = null; ADVERTISE_MODE_LOW_LATENCY a72 = null; ADVERTISE_TX_POWER_HIGH a73 = null; ADVERTISE_TX_POWER_ULTRA_LOW a74 = null; onStartSuccess a75 = null; onStartFailure a76 = null; onScanResult a77 = null; onBatchScanResults a78 = null; onScanFailed a79 = null; BluetoothHearingAid a80 = null; BluetoothCsipSetCoordinator a81 = null; BluetoothVolumeControl a82 = null; BluetoothStatusCodes a83 = null; ERROR_BLUETOOTH_NOT_ENABLED a84 = null; ERROR_BLUETOOTH_NOT_ALLOWED a85 = null; ERROR_DEVICE_NOT_BONDED a86 = null; getProfileProxy a87 = null; closeProfileProxy a88 = null; bluetooth a89 = null; ble a90 = null; gatt a91 = null; android a92 = null; androidx a93 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "boolean", "true"),
            keywords("bluetooth a0 = null; ble a1 = null; gatt a2 = null; scan a3 = null; bond a4 = null; pairing a5 = null; advertise a6 = null; characteristic a7 = null; descriptor a8 = null; mtu a9 = null; rfcomm a10 = null; companion a11 = null; OK a12 = null; ERROR a13 = null; PENDING a14 = null; ACTIVE a15 = null; android a16 = null; androidx a17 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("bluetooth a0 = null; ble a1 = null; gatt a2 = null; scan a3 = null; bond a4 = null; pairing a5 = null; advertise a6 = null; characteristic a7 = null; descriptor a8 = null; mtu a9 = null; rfcomm a10 = null; companion a11 = null; OK a12 = null; ERROR a13 = null; PENDING a14 = null; ACTIVE a15 = null; android a16 = null; androidx a17 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "BluetoothAdapter", "null", "val", "BluetoothDevice", "null", "val", "BluetoothManager", "null", "val", "BluetoothGatt", "null", "val", "BluetoothGattCharacteristic", "null", "val", "BluetoothLeScanner", "null", "val", "ScanCallback", "null", "val", "ScanSettings", "null", "val", "AdvertiseSettings", "null", "val", "CompanionDeviceManager", "null", "val", "BluetoothDeviceFilter", "null", "val", "startDiscovery", "null", "val", "discoverServices", "null", "val", "startScan", "null", "val", "startAdvertising", "null", "val", "AssociationRequest", "null", "val", "AssociationInfo", "null", "val", "getDefaultAdapter", "null", "val", "cancelDiscovery", "null", "val", "getBondedDevices", "null", "val", "isDiscovering", "null", "val", "getRemoteDevice", "null", "val", "checkBluetoothAddress", "null", "val", "listenUsingRfcommWithServiceRecord", "null", "val", "listenUsingInsecureRfcommWithServiceRecord", "null", "val", "ACTION_STATE_CHANGED", "null", "val", "ACTION_DISCOVERY_STARTED", "null", "val", "ACTION_DISCOVERY_FINISHED", "null", "val", "ACTION_REQUEST_ENABLE", "null", "val", "ACTION_REQUEST_DISCOVERABLE", "null", "val", "STATE_TURNING_ON", "null", "val", "STATE_TURNING_OFF", "null", "val", "SCAN_MODE_CONNECTABLE_DISCOVERABLE", "null", "val", "ACTION_BOND_STATE_CHANGED", "null", "val", "ACTION_ACL_CONNECTED", "null", "val", "ACTION_ACL_DISCONNECTED", "null", "val", "BOND_NONE", "null", "val", "BOND_BONDING", "null", "val", "BOND_BONDED", "null", "val", "DEVICE_TYPE_CLASSIC", "null", "val", "DEVICE_TYPE_LE", "null", "val", "createBond", "null", "val", "removeBond", "null", "val", "getUuids", "null", "val", "fetchUuidsWithSdp", "null", "val", "createRfcommSocketToServiceRecord", "null", "val", "createInsecureRfcommSocketToServiceRecord", "null", "val", "createL2capChannel", "null", "val", "connectGatt", "null", "val", "getBondState", "null", "val", "getBluetoothClass", "null", "val", "GATT_SUCCESS", "null", "val", "GATT_FAILURE", "null", "val", "GATT_READ_NOT_PERMITTED", "null", "val", "GATT_WRITE_NOT_PERMITTED", "null", "val", "readCharacteristic", "null", "val", "writeCharacteristic", "null", "val", "readDescriptor", "null", "val", "writeDescriptor", "null", "val", "setCharacteristicNotification", "null", "val", "requestMtu", "null", "val", "requestConnectionPriority", "null", "val", "notifyCharacteristicChanged", "null", "val", "SCAN_MODE_LOW_POWER", "null", "val", "SCAN_MODE_BALANCED", "null", "val", "SCAN_MODE_LOW_LATENCY", "null", "val", "CALLBACK_TYPE_ALL_MATCHES", "null", "val", "CALLBACK_TYPE_FIRST_MATCH", "null", "val", "CALLBACK_TYPE_MATCH_LOST", "null", "val", "MATCH_MODE_AGGRESSIVE", "null", "val", "MATCH_MODE_STICKY", "null", "val", "ADVERTISE_MODE_LOW_POWER", "null", "val", "ADVERTISE_MODE_LOW_LATENCY", "null", "val", "ADVERTISE_TX_POWER_HIGH", "null", "val", "ADVERTISE_TX_POWER_ULTRA_LOW", "null", "val", "onStartSuccess", "null", "val", "onStartFailure", "null", "val", "onScanResult", "null", "val", "onBatchScanResults", "null", "val", "onScanFailed", "null", "val", "BluetoothHearingAid", "null", "val", "BluetoothCsipSetCoordinator", "null", "val", "BluetoothVolumeControl", "null", "val", "BluetoothStatusCodes", "null", "val", "ERROR_BLUETOOTH_NOT_ENABLED", "null", "val", "ERROR_BLUETOOTH_NOT_ALLOWED", "null", "val", "ERROR_DEVICE_NOT_BONDED", "null", "val", "getProfileProxy", "null", "val", "closeProfileProxy", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: BluetoothAdapter = null; val a1: BluetoothDevice = null; val a2: BluetoothManager = null; val a3: BluetoothGatt = null; val a4: BluetoothGattCharacteristic = null; val a5: BluetoothLeScanner = null; val a6: ScanCallback = null; val a7: ScanSettings = null; val a8: AdvertiseSettings = null; val a9: CompanionDeviceManager = null; val a10: BluetoothDeviceFilter = null; val a11: startDiscovery = null; val a12: discoverServices = null; val a13: startScan = null; val a14: startAdvertising = null; val a15: AssociationRequest = null; val a16: AssociationInfo = null; val a17: getDefaultAdapter = null; val a18: cancelDiscovery = null; val a19: getBondedDevices = null; val a20: isDiscovering = null; val a21: getRemoteDevice = null; val a22: checkBluetoothAddress = null; val a23: listenUsingRfcommWithServiceRecord = null; val a24: listenUsingInsecureRfcommWithServiceRecord = null; val a25: ACTION_STATE_CHANGED = null; val a26: ACTION_DISCOVERY_STARTED = null; val a27: ACTION_DISCOVERY_FINISHED = null; val a28: ACTION_REQUEST_ENABLE = null; val a29: ACTION_REQUEST_DISCOVERABLE = null; val a30: STATE_TURNING_ON = null; val a31: STATE_TURNING_OFF = null; val a32: SCAN_MODE_CONNECTABLE_DISCOVERABLE = null; val a33: ACTION_BOND_STATE_CHANGED = null; val a34: ACTION_ACL_CONNECTED = null; val a35: ACTION_ACL_DISCONNECTED = null; val a36: BOND_NONE = null; val a37: BOND_BONDING = null; val a38: BOND_BONDED = null; val a39: DEVICE_TYPE_CLASSIC = null; val a40: DEVICE_TYPE_LE = null; val a41: createBond = null; val a42: removeBond = null; val a43: getUuids = null; val a44: fetchUuidsWithSdp = null; val a45: createRfcommSocketToServiceRecord = null; val a46: createInsecureRfcommSocketToServiceRecord = null; val a47: createL2capChannel = null; val a48: connectGatt = null; val a49: getBondState = null; val a50: getBluetoothClass = null; val a51: GATT_SUCCESS = null; val a52: GATT_FAILURE = null; val a53: GATT_READ_NOT_PERMITTED = null; val a54: GATT_WRITE_NOT_PERMITTED = null; val a55: readCharacteristic = null; val a56: writeCharacteristic = null; val a57: readDescriptor = null; val a58: writeDescriptor = null; val a59: setCharacteristicNotification = null; val a60: requestMtu = null; val a61: requestConnectionPriority = null; val a62: notifyCharacteristicChanged = null; val a63: SCAN_MODE_LOW_POWER = null; val a64: SCAN_MODE_BALANCED = null; val a65: SCAN_MODE_LOW_LATENCY = null; val a66: CALLBACK_TYPE_ALL_MATCHES = null; val a67: CALLBACK_TYPE_FIRST_MATCH = null; val a68: CALLBACK_TYPE_MATCH_LOST = null; val a69: MATCH_MODE_AGGRESSIVE = null; val a70: MATCH_MODE_STICKY = null; val a71: ADVERTISE_MODE_LOW_POWER = null; val a72: ADVERTISE_MODE_LOW_LATENCY = null; val a73: ADVERTISE_TX_POWER_HIGH = null; val a74: ADVERTISE_TX_POWER_ULTRA_LOW = null; val a75: onStartSuccess = null; val a76: onStartFailure = null; val a77: onScanResult = null; val a78: onBatchScanResults = null; val a79: onScanFailed = null; val a80: BluetoothHearingAid = null; val a81: BluetoothCsipSetCoordinator = null; val a82: BluetoothVolumeControl = null; val a83: BluetoothStatusCodes = null; val a84: ERROR_BLUETOOTH_NOT_ENABLED = null; val a85: ERROR_BLUETOOTH_NOT_ALLOWED = null; val a86: ERROR_DEVICE_NOT_BONDED = null; val a87: getProfileProxy = null; val a88: closeProfileProxy = null; val a89: bluetooth = null; val a90: ble = null; val a91: gatt = null; val a92: android = null; val a93: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BluetoothAdapter = null; val a1: BluetoothDevice = null; val a2: BluetoothManager = null; val a3: BluetoothGatt = null; val a4: BluetoothGattCharacteristic = null; val a5: BluetoothLeScanner = null; val a6: ScanCallback = null; val a7: ScanSettings = null; val a8: AdvertiseSettings = null; val a9: CompanionDeviceManager = null; val a10: BluetoothDeviceFilter = null; val a11: startDiscovery = null; val a12: discoverServices = null; val a13: startScan = null; val a14: startAdvertising = null; val a15: AssociationRequest = null; val a16: AssociationInfo = null; val a17: getDefaultAdapter = null; val a18: cancelDiscovery = null; val a19: getBondedDevices = null; val a20: isDiscovering = null; val a21: getRemoteDevice = null; val a22: checkBluetoothAddress = null; val a23: listenUsingRfcommWithServiceRecord = null; val a24: listenUsingInsecureRfcommWithServiceRecord = null; val a25: ACTION_STATE_CHANGED = null; val a26: ACTION_DISCOVERY_STARTED = null; val a27: ACTION_DISCOVERY_FINISHED = null; val a28: ACTION_REQUEST_ENABLE = null; val a29: ACTION_REQUEST_DISCOVERABLE = null; val a30: STATE_TURNING_ON = null; val a31: STATE_TURNING_OFF = null; val a32: SCAN_MODE_CONNECTABLE_DISCOVERABLE = null; val a33: ACTION_BOND_STATE_CHANGED = null; val a34: ACTION_ACL_CONNECTED = null; val a35: ACTION_ACL_DISCONNECTED = null; val a36: BOND_NONE = null; val a37: BOND_BONDING = null; val a38: BOND_BONDED = null; val a39: DEVICE_TYPE_CLASSIC = null; val a40: DEVICE_TYPE_LE = null; val a41: createBond = null; val a42: removeBond = null; val a43: getUuids = null; val a44: fetchUuidsWithSdp = null; val a45: createRfcommSocketToServiceRecord = null; val a46: createInsecureRfcommSocketToServiceRecord = null; val a47: createL2capChannel = null; val a48: connectGatt = null; val a49: getBondState = null; val a50: getBluetoothClass = null; val a51: GATT_SUCCESS = null; val a52: GATT_FAILURE = null; val a53: GATT_READ_NOT_PERMITTED = null; val a54: GATT_WRITE_NOT_PERMITTED = null; val a55: readCharacteristic = null; val a56: writeCharacteristic = null; val a57: readDescriptor = null; val a58: writeDescriptor = null; val a59: setCharacteristicNotification = null; val a60: requestMtu = null; val a61: requestConnectionPriority = null; val a62: notifyCharacteristicChanged = null; val a63: SCAN_MODE_LOW_POWER = null; val a64: SCAN_MODE_BALANCED = null; val a65: SCAN_MODE_LOW_LATENCY = null; val a66: CALLBACK_TYPE_ALL_MATCHES = null; val a67: CALLBACK_TYPE_FIRST_MATCH = null; val a68: CALLBACK_TYPE_MATCH_LOST = null; val a69: MATCH_MODE_AGGRESSIVE = null; val a70: MATCH_MODE_STICKY = null; val a71: ADVERTISE_MODE_LOW_POWER = null; val a72: ADVERTISE_MODE_LOW_LATENCY = null; val a73: ADVERTISE_TX_POWER_HIGH = null; val a74: ADVERTISE_TX_POWER_ULTRA_LOW = null; val a75: onStartSuccess = null; val a76: onStartFailure = null; val a77: onScanResult = null; val a78: onBatchScanResults = null; val a79: onScanFailed = null; val a80: BluetoothHearingAid = null; val a81: BluetoothCsipSetCoordinator = null; val a82: BluetoothVolumeControl = null; val a83: BluetoothStatusCodes = null; val a84: ERROR_BLUETOOTH_NOT_ENABLED = null; val a85: ERROR_BLUETOOTH_NOT_ALLOWED = null; val a86: ERROR_DEVICE_NOT_BONDED = null; val a87: getProfileProxy = null; val a88: closeProfileProxy = null; val a89: bluetooth = null; val a90: ble = null; val a91: gatt = null; val a92: android = null; val a93: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "PENDING", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: bluetooth = null; val a1: ble = null; val a2: gatt = null; val a3: scan = null; val a4: bond = null; val a5: pairing = null; val a6: advertise = null; val a7: characteristic = null; val a8: descriptor = null; val a9: mtu = null; val a10: rfcomm = null; val a11: companion = null; val a12: OK = null; val a13: ERROR = null; val a14: PENDING = null; val a15: ACTIVE = null; val a16: android = null; val a17: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: bluetooth = null; val a1: ble = null; val a2: gatt = null; val a3: scan = null; val a4: bond = null; val a5: pairing = null; val a6: advertise = null; val a7: characteristic = null; val a8: descriptor = null; val a9: mtu = null; val a10: rfcomm = null; val a11: companion = null; val a12: OK = null; val a13: ERROR = null; val a14: PENDING = null; val a15: ACTIVE = null; val a16: android = null; val a17: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun btdeep433JsSwiftGroovyObjc() {
        // v0.1.433 btdeep audit: JS getDefaultAdapter stays plain and window dyes as before, Swift CBCentralManager dyes as before, Groovy getDefaultAdapter dyes, ObjC CBCentralManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = getDefaultAdapter; const a1 = window; const a2 = navigator; const a3 = bluetooth; const a4 = ble; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = getDefaultAdapter; const a1 = window; const a2 = navigator; const a3 = bluetooth; const a4 = ble; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = getDefaultAdapter; const a1 = window; const a2 = navigator; const a3 = bluetooth; const a4 = ble; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = getDefaultAdapter; const a1 = window; const a2 = navigator; const a3 = bluetooth; const a4 = ble; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: getDefaultAdapter = x; let a1: window = x; let a2: navigator = x; let a3: bluetooth = x; let a4: ble = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: getDefaultAdapter = x; let a1: window = x; let a2: navigator = x; let a3: bluetooth = x; let a4: ble = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: getDefaultAdapter = x; let a1: window = x; let a2: navigator = x; let a3: bluetooth = x; let a4: ble = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: getDefaultAdapter = x; let a1: window = x; let a2: navigator = x; let a3: bluetooth = x; let a4: ble = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "CBCentralManager", "var", "CBPeripheral", "var", "var", "var", "let", "true"),
            keywords("var a0: CBCentralManager = x; var a1: CBPeripheral = x; var a2: getDefaultAdapter = x; var a3: foundation = x; var a4: bluetooth = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CBCentralManager = x; var a1: CBPeripheral = x; var a2: getDefaultAdapter = x; var a3: foundation = x; var a4: bluetooth = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "CBCentralManager", "var", "CBPeripheral", "var", "var", "var", "let", "true"),
            keywords("var a0: CBCentralManager = x; var a1: CBPeripheral = x; var a2: getDefaultAdapter = x; var a3: foundation = x; var a4: bluetooth = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CBCentralManager = x; var a1: CBPeripheral = x; var a2: getDefaultAdapter = x; var a3: foundation = x; var a4: bluetooth = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("BluetoothAdapter", "null", "BluetoothDevice", "null", "BluetoothManager", "null", "BluetoothGatt", "null", "BluetoothGattCharacteristic", "null", "BluetoothLeScanner", "null", "ScanCallback", "null", "ScanSettings", "null", "AdvertiseSettings", "null", "CompanionDeviceManager", "null", "BluetoothDeviceFilter", "null", "startDiscovery", "null", "discoverServices", "null", "startScan", "null", "startAdvertising", "null", "AssociationRequest", "null", "AssociationInfo", "null", "getDefaultAdapter", "null", "cancelDiscovery", "null", "getBondedDevices", "null", "isDiscovering", "null", "getRemoteDevice", "null", "checkBluetoothAddress", "null", "listenUsingRfcommWithServiceRecord", "null", "listenUsingInsecureRfcommWithServiceRecord", "null", "ACTION_STATE_CHANGED", "null", "ACTION_DISCOVERY_STARTED", "null", "ACTION_DISCOVERY_FINISHED", "null", "ACTION_REQUEST_ENABLE", "null", "ACTION_REQUEST_DISCOVERABLE", "null", "STATE_TURNING_ON", "null", "STATE_TURNING_OFF", "null", "SCAN_MODE_CONNECTABLE_DISCOVERABLE", "null", "ACTION_BOND_STATE_CHANGED", "null", "ACTION_ACL_CONNECTED", "null", "ACTION_ACL_DISCONNECTED", "null", "BOND_NONE", "null", "BOND_BONDING", "null", "BOND_BONDED", "null", "DEVICE_TYPE_CLASSIC", "null", "DEVICE_TYPE_LE", "null", "createBond", "null", "removeBond", "null", "getUuids", "null", "fetchUuidsWithSdp", "null", "createRfcommSocketToServiceRecord", "null", "createInsecureRfcommSocketToServiceRecord", "null", "createL2capChannel", "null", "connectGatt", "null", "getBondState", "null", "getBluetoothClass", "null", "GATT_SUCCESS", "null", "GATT_FAILURE", "null", "GATT_READ_NOT_PERMITTED", "null", "GATT_WRITE_NOT_PERMITTED", "null", "readCharacteristic", "null", "writeCharacteristic", "null", "readDescriptor", "null", "writeDescriptor", "null", "setCharacteristicNotification", "null", "requestMtu", "null", "requestConnectionPriority", "null", "notifyCharacteristicChanged", "null", "SCAN_MODE_LOW_POWER", "null", "SCAN_MODE_BALANCED", "null", "SCAN_MODE_LOW_LATENCY", "null", "CALLBACK_TYPE_ALL_MATCHES", "null", "CALLBACK_TYPE_FIRST_MATCH", "null", "CALLBACK_TYPE_MATCH_LOST", "null", "MATCH_MODE_AGGRESSIVE", "null", "MATCH_MODE_STICKY", "null", "ADVERTISE_MODE_LOW_POWER", "null", "ADVERTISE_MODE_LOW_LATENCY", "null", "ADVERTISE_TX_POWER_HIGH", "null", "ADVERTISE_TX_POWER_ULTRA_LOW", "null", "onStartSuccess", "null", "onStartFailure", "null", "onScanResult", "null", "onBatchScanResults", "null", "onScanFailed", "null", "BluetoothHearingAid", "null", "BluetoothCsipSetCoordinator", "null", "BluetoothVolumeControl", "null", "BluetoothStatusCodes", "null", "ERROR_BLUETOOTH_NOT_ENABLED", "null", "ERROR_BLUETOOTH_NOT_ALLOWED", "null", "ERROR_DEVICE_NOT_BONDED", "null", "getProfileProxy", "null", "closeProfileProxy", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("BluetoothAdapter a0 = null; BluetoothDevice a1 = null; BluetoothManager a2 = null; BluetoothGatt a3 = null; BluetoothGattCharacteristic a4 = null; BluetoothLeScanner a5 = null; ScanCallback a6 = null; ScanSettings a7 = null; AdvertiseSettings a8 = null; CompanionDeviceManager a9 = null; BluetoothDeviceFilter a10 = null; startDiscovery a11 = null; discoverServices a12 = null; startScan a13 = null; startAdvertising a14 = null; AssociationRequest a15 = null; AssociationInfo a16 = null; getDefaultAdapter a17 = null; cancelDiscovery a18 = null; getBondedDevices a19 = null; isDiscovering a20 = null; getRemoteDevice a21 = null; checkBluetoothAddress a22 = null; listenUsingRfcommWithServiceRecord a23 = null; listenUsingInsecureRfcommWithServiceRecord a24 = null; ACTION_STATE_CHANGED a25 = null; ACTION_DISCOVERY_STARTED a26 = null; ACTION_DISCOVERY_FINISHED a27 = null; ACTION_REQUEST_ENABLE a28 = null; ACTION_REQUEST_DISCOVERABLE a29 = null; STATE_TURNING_ON a30 = null; STATE_TURNING_OFF a31 = null; SCAN_MODE_CONNECTABLE_DISCOVERABLE a32 = null; ACTION_BOND_STATE_CHANGED a33 = null; ACTION_ACL_CONNECTED a34 = null; ACTION_ACL_DISCONNECTED a35 = null; BOND_NONE a36 = null; BOND_BONDING a37 = null; BOND_BONDED a38 = null; DEVICE_TYPE_CLASSIC a39 = null; DEVICE_TYPE_LE a40 = null; createBond a41 = null; removeBond a42 = null; getUuids a43 = null; fetchUuidsWithSdp a44 = null; createRfcommSocketToServiceRecord a45 = null; createInsecureRfcommSocketToServiceRecord a46 = null; createL2capChannel a47 = null; connectGatt a48 = null; getBondState a49 = null; getBluetoothClass a50 = null; GATT_SUCCESS a51 = null; GATT_FAILURE a52 = null; GATT_READ_NOT_PERMITTED a53 = null; GATT_WRITE_NOT_PERMITTED a54 = null; readCharacteristic a55 = null; writeCharacteristic a56 = null; readDescriptor a57 = null; writeDescriptor a58 = null; setCharacteristicNotification a59 = null; requestMtu a60 = null; requestConnectionPriority a61 = null; notifyCharacteristicChanged a62 = null; SCAN_MODE_LOW_POWER a63 = null; SCAN_MODE_BALANCED a64 = null; SCAN_MODE_LOW_LATENCY a65 = null; CALLBACK_TYPE_ALL_MATCHES a66 = null; CALLBACK_TYPE_FIRST_MATCH a67 = null; CALLBACK_TYPE_MATCH_LOST a68 = null; MATCH_MODE_AGGRESSIVE a69 = null; MATCH_MODE_STICKY a70 = null; ADVERTISE_MODE_LOW_POWER a71 = null; ADVERTISE_MODE_LOW_LATENCY a72 = null; ADVERTISE_TX_POWER_HIGH a73 = null; ADVERTISE_TX_POWER_ULTRA_LOW a74 = null; onStartSuccess a75 = null; onStartFailure a76 = null; onScanResult a77 = null; onBatchScanResults a78 = null; onScanFailed a79 = null; BluetoothHearingAid a80 = null; BluetoothCsipSetCoordinator a81 = null; BluetoothVolumeControl a82 = null; BluetoothStatusCodes a83 = null; ERROR_BLUETOOTH_NOT_ENABLED a84 = null; ERROR_BLUETOOTH_NOT_ALLOWED a85 = null; ERROR_DEVICE_NOT_BONDED a86 = null; getProfileProxy a87 = null; closeProfileProxy a88 = null; bluetooth a89 = null; ble a90 = null; gatt a91 = null; android a92 = null; androidx a93 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("BluetoothAdapter a0 = null; BluetoothDevice a1 = null; BluetoothManager a2 = null; BluetoothGatt a3 = null; BluetoothGattCharacteristic a4 = null; BluetoothLeScanner a5 = null; ScanCallback a6 = null; ScanSettings a7 = null; AdvertiseSettings a8 = null; CompanionDeviceManager a9 = null; BluetoothDeviceFilter a10 = null; startDiscovery a11 = null; discoverServices a12 = null; startScan a13 = null; startAdvertising a14 = null; AssociationRequest a15 = null; AssociationInfo a16 = null; getDefaultAdapter a17 = null; cancelDiscovery a18 = null; getBondedDevices a19 = null; isDiscovering a20 = null; getRemoteDevice a21 = null; checkBluetoothAddress a22 = null; listenUsingRfcommWithServiceRecord a23 = null; listenUsingInsecureRfcommWithServiceRecord a24 = null; ACTION_STATE_CHANGED a25 = null; ACTION_DISCOVERY_STARTED a26 = null; ACTION_DISCOVERY_FINISHED a27 = null; ACTION_REQUEST_ENABLE a28 = null; ACTION_REQUEST_DISCOVERABLE a29 = null; STATE_TURNING_ON a30 = null; STATE_TURNING_OFF a31 = null; SCAN_MODE_CONNECTABLE_DISCOVERABLE a32 = null; ACTION_BOND_STATE_CHANGED a33 = null; ACTION_ACL_CONNECTED a34 = null; ACTION_ACL_DISCONNECTED a35 = null; BOND_NONE a36 = null; BOND_BONDING a37 = null; BOND_BONDED a38 = null; DEVICE_TYPE_CLASSIC a39 = null; DEVICE_TYPE_LE a40 = null; createBond a41 = null; removeBond a42 = null; getUuids a43 = null; fetchUuidsWithSdp a44 = null; createRfcommSocketToServiceRecord a45 = null; createInsecureRfcommSocketToServiceRecord a46 = null; createL2capChannel a47 = null; connectGatt a48 = null; getBondState a49 = null; getBluetoothClass a50 = null; GATT_SUCCESS a51 = null; GATT_FAILURE a52 = null; GATT_READ_NOT_PERMITTED a53 = null; GATT_WRITE_NOT_PERMITTED a54 = null; readCharacteristic a55 = null; writeCharacteristic a56 = null; readDescriptor a57 = null; writeDescriptor a58 = null; setCharacteristicNotification a59 = null; requestMtu a60 = null; requestConnectionPriority a61 = null; notifyCharacteristicChanged a62 = null; SCAN_MODE_LOW_POWER a63 = null; SCAN_MODE_BALANCED a64 = null; SCAN_MODE_LOW_LATENCY a65 = null; CALLBACK_TYPE_ALL_MATCHES a66 = null; CALLBACK_TYPE_FIRST_MATCH a67 = null; CALLBACK_TYPE_MATCH_LOST a68 = null; MATCH_MODE_AGGRESSIVE a69 = null; MATCH_MODE_STICKY a70 = null; ADVERTISE_MODE_LOW_POWER a71 = null; ADVERTISE_MODE_LOW_LATENCY a72 = null; ADVERTISE_TX_POWER_HIGH a73 = null; ADVERTISE_TX_POWER_ULTRA_LOW a74 = null; onStartSuccess a75 = null; onStartFailure a76 = null; onScanResult a77 = null; onBatchScanResults a78 = null; onScanFailed a79 = null; BluetoothHearingAid a80 = null; BluetoothCsipSetCoordinator a81 = null; BluetoothVolumeControl a82 = null; BluetoothStatusCodes a83 = null; ERROR_BLUETOOTH_NOT_ENABLED a84 = null; ERROR_BLUETOOTH_NOT_ALLOWED a85 = null; ERROR_DEVICE_NOT_BONDED a86 = null; getProfileProxy a87 = null; closeProfileProxy a88 = null; bluetooth a89 = null; ble a90 = null; gatt a91 = null; android a92 = null; androidx a93 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "def", "true"),
            keywords("bluetooth a0 = null; ble a1 = null; gatt a2 = null; scan a3 = null; bond a4 = null; pairing a5 = null; advertise a6 = null; characteristic a7 = null; descriptor a8 = null; mtu a9 = null; rfcomm a10 = null; companion a11 = null; OK a12 = null; ERROR a13 = null; PENDING a14 = null; ACTIVE a15 = null; android a16 = null; androidx a17 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("bluetooth a0 = null; ble a1 = null; gatt a2 = null; scan a3 = null; bond a4 = null; pairing a5 = null; advertise a6 = null; characteristic a7 = null; descriptor a8 = null; mtu a9 = null; rfcomm a10 = null; companion a11 = null; OK a12 = null; ERROR a13 = null; PENDING a14 = null; ACTIVE a15 = null; android a16 = null; androidx a17 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("CBCentralManager", "nil", "CBPeripheral", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CBCentralManager *a0 = nil; CBPeripheral *a1 = nil; getDefaultAdapter *a2 = nil; foundation *a3 = nil; bluetooth *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CBCentralManager *a0 = nil; CBPeripheral *a1 = nil; getDefaultAdapter *a2 = nil; foundation *a3 = nil; bluetooth *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("CBCentralManager", "nil", "CBPeripheral", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CBCentralManager *a0 = nil; CBPeripheral *a1 = nil; getDefaultAdapter *a2 = nil; foundation *a3 = nil; bluetooth *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CBCentralManager *a0 = nil; CBPeripheral *a1 = nil; getDefaultAdapter *a2 = nil; foundation *a3 = nil; bluetooth *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun btdeep433DartCsHtmlPythonConfirm() {
        // v0.1.433 btdeep audit: Dart FlutterLocalNotificationsPlugin dyes as before and MessagingStyle stays plain, C# ToastNotificationManager dyes as before; HTML data-bluetooth dyes as before, Python MessagingStyle stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "FlutterBluePlus", "var", "BluetoothDevice", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: FlutterBluePlus = x; var a1: BluetoothDevice = x; var a2: getDefaultAdapter = x; var a3: flutter = x; var a4: dart = x; var a5: bluetooth = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: FlutterBluePlus = x; var a1: BluetoothDevice = x; var a2: getDefaultAdapter = x; var a3: flutter = x; var a4: dart = x; var a5: bluetooth = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "FlutterBluePlus", "var", "BluetoothDevice", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: FlutterBluePlus = x; var a1: BluetoothDevice = x; var a2: getDefaultAdapter = x; var a3: flutter = x; var a4: dart = x; var a5: bluetooth = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: FlutterBluePlus = x; var a1: BluetoothDevice = x; var a2: getDefaultAdapter = x; var a3: flutter = x; var a4: dart = x; var a5: bluetooth = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("BluetoothLEDevice", "null", "GattCharacteristic", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("BluetoothLEDevice a0 = null; GattCharacteristic a1 = null; getDefaultAdapter a2 = null; windows a3 = null; system a4 = null; bluetooth a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("BluetoothLEDevice a0 = null; GattCharacteristic a1 = null; getDefaultAdapter a2 = null; windows a3 = null; system a4 = null; bluetooth a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("BluetoothLEDevice", "null", "GattCharacteristic", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("BluetoothLEDevice a0 = null; GattCharacteristic a1 = null; getDefaultAdapter a2 = null; windows a3 = null; system a4 = null; bluetooth a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("BluetoothLEDevice a0 = null; GattCharacteristic a1 = null; getDefaultAdapter a2 = null; windows a3 = null; system a4 = null; bluetooth a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-bluetooth", "bluetooth", "</div", "<script", "</script"),
            keywords("<div data-bluetooth=\"secret\" bluetooth=\"x\"></div><script>const a = bluetooth;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-bluetooth=\"secret\" bluetooth=\"x\"></div><script>const a = bluetooth;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-bluetooth", "bluetooth", "</div", "<script", "</script"),
            keywords("<div data-bluetooth=\"secret\" bluetooth=\"x\"></div><script>const a = bluetooth;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-bluetooth=\"secret\" bluetooth=\"x\"></div><script>const a = bluetooth;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = getDefaultAdapter\nb = bluetooth\nc = ble\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = getDefaultAdapter\nb = bluetooth\nc = ble\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = getDefaultAdapter\nb = bluetooth\nc = ble\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = getDefaultAdapter\nb = bluetooth\nc = ble\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: BtDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: BtDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 433\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 433\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 433\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 433\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = BtDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = BtDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 433; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 433; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 433\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 433\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 433\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 433\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 433; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 433; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 433; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 433; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: BtDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: BtDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 433\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 433\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 433\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 433\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = BtDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = BtDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 433; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 433; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 433\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 433\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 433\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 433\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 433; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 433; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 433; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 433; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("BtDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("BtDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("BtDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("BtDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
