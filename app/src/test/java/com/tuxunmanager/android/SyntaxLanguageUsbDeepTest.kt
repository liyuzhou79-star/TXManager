package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageUsbDeepTest: usbdeep audit tests
 * in v0.1.455 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageUsbDeepTest {

    @Test
    fun usbdeep455KotlinJavaScala() {
        // v0.1.455 usbdeep audit: Kotlin bulkTransfer and USB_DIR_IN, Java bulkTransfer, Scala bulkTransfer, UsbManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "UsbManager", "val", "UsbDevice", "val", "UsbInterface", "val", "UsbEndpoint", "val", "UsbDeviceConnection", "val", "UsbRequest", "val", "UsbAccessory", "val", "UsbConfiguration", "val", "UsbConstants", "val", "UsbPortStatus", "val", "claimInterface", "val", "releaseInterface", "val", "bulkTransfer", "val", "controlTransfer", "val", "getRawDescriptors", "val", "getFileDescriptor", "val", "setConfiguration", "val", "setInterface", "val", "getDeviceList", "val", "getAccessoryList", "val", "openAccessory", "val", "ACTION_USB_DEVICE_ATTACHED", "val", "ACTION_USB_DEVICE_DETACHED", "val", "ACTION_USB_ACCESSORY_ATTACHED", "val", "ACTION_USB_ACCESSORY_DETACHED", "val", "EXTRA_PERMISSION_GRANTED", "val", "EXTRA_ACCESSORY", "val", "getDeviceClass", "val", "getDeviceSubclass", "val", "getDeviceProtocol", "val", "getInterfaceCount", "val", "getConfigurationCount", "val", "getManufacturerName", "val", "getProductName", "val", "getSerialNumber", "val", "getDeviceName", "val", "getAlternateSetting", "val", "getEndpointCount", "val", "getMaxPacketSize", "val", "USB_DIR_IN", "val", "USB_DIR_OUT", "val", "USB_ENDPOINT_XFER_BULK", "val", "USB_ENDPOINT_XFER_CONTROL", "val", "USB_ENDPOINT_XFER_INT", "val", "USB_ENDPOINT_XFER_ISOC", "val", "USB_CLASS_AUDIO", "val", "USB_CLASS_COMM", "val", "USB_CLASS_HID", "val", "USB_CLASS_HUB", "val", "USB_CLASS_MASS_STORAGE", "val", "USB_CLASS_VIDEO", "val", "USB_CLASS_VENDOR_SPEC", "val", "USB_CLASS_PRINTER", "val", "USB_CLASS_IMAGE", "val", "USB_CLASS_PER_INTERFACE", "val", "USB_ENDPOINT_DIR_MASK", "val", "USB_RECIP_DEVICE", "val", "USB_TYPE_STANDARD", "val", "USB_TYPE_CLASS", "val", "USB_TYPE_VENDOR", "val", "getClientData", "val", "setClientData", "val", "requestWait", "val", "getCurrentPowerRole", "val", "getCurrentDataRole", "val", "MODE_DFP", "val", "MODE_UFP", "val", "POWER_ROLE_SOURCE", "val", "POWER_ROLE_SINK", "val", "DATA_ROLE_HOST", "val", "DATA_ROLE_DEVICE", "val", "val", "val", "val", "true"),
            keywords("val a0: UsbManager = x; val a1: UsbDevice = x; val a2: UsbInterface = x; val a3: UsbEndpoint = x; val a4: UsbDeviceConnection = x; val a5: UsbRequest = x; val a6: UsbAccessory = x; val a7: UsbConfiguration = x; val a8: UsbConstants = x; val a9: UsbPortStatus = x; val a10: claimInterface = x; val a11: releaseInterface = x; val a12: bulkTransfer = x; val a13: controlTransfer = x; val a14: getRawDescriptors = x; val a15: getFileDescriptor = x; val a16: setConfiguration = x; val a17: setInterface = x; val a18: getDeviceList = x; val a19: getAccessoryList = x; val a20: openAccessory = x; val a21: ACTION_USB_DEVICE_ATTACHED = x; val a22: ACTION_USB_DEVICE_DETACHED = x; val a23: ACTION_USB_ACCESSORY_ATTACHED = x; val a24: ACTION_USB_ACCESSORY_DETACHED = x; val a25: EXTRA_PERMISSION_GRANTED = x; val a26: EXTRA_ACCESSORY = x; val a27: getDeviceClass = x; val a28: getDeviceSubclass = x; val a29: getDeviceProtocol = x; val a30: getInterfaceCount = x; val a31: getConfigurationCount = x; val a32: getManufacturerName = x; val a33: getProductName = x; val a34: getSerialNumber = x; val a35: getDeviceName = x; val a36: getAlternateSetting = x; val a37: getEndpointCount = x; val a38: getMaxPacketSize = x; val a39: USB_DIR_IN = x; val a40: USB_DIR_OUT = x; val a41: USB_ENDPOINT_XFER_BULK = x; val a42: USB_ENDPOINT_XFER_CONTROL = x; val a43: USB_ENDPOINT_XFER_INT = x; val a44: USB_ENDPOINT_XFER_ISOC = x; val a45: USB_CLASS_AUDIO = x; val a46: USB_CLASS_COMM = x; val a47: USB_CLASS_HID = x; val a48: USB_CLASS_HUB = x; val a49: USB_CLASS_MASS_STORAGE = x; val a50: USB_CLASS_VIDEO = x; val a51: USB_CLASS_VENDOR_SPEC = x; val a52: USB_CLASS_PRINTER = x; val a53: USB_CLASS_IMAGE = x; val a54: USB_CLASS_PER_INTERFACE = x; val a55: USB_ENDPOINT_DIR_MASK = x; val a56: USB_RECIP_DEVICE = x; val a57: USB_TYPE_STANDARD = x; val a58: USB_TYPE_CLASS = x; val a59: USB_TYPE_VENDOR = x; val a60: getClientData = x; val a61: setClientData = x; val a62: requestWait = x; val a63: getCurrentPowerRole = x; val a64: getCurrentDataRole = x; val a65: MODE_DFP = x; val a66: MODE_UFP = x; val a67: POWER_ROLE_SOURCE = x; val a68: POWER_ROLE_SINK = x; val a69: DATA_ROLE_HOST = x; val a70: DATA_ROLE_DEVICE = x; val a71: usb = x; val a72: android = x; val a73: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: UsbManager = x; val a1: UsbDevice = x; val a2: UsbInterface = x; val a3: UsbEndpoint = x; val a4: UsbDeviceConnection = x; val a5: UsbRequest = x; val a6: UsbAccessory = x; val a7: UsbConfiguration = x; val a8: UsbConstants = x; val a9: UsbPortStatus = x; val a10: claimInterface = x; val a11: releaseInterface = x; val a12: bulkTransfer = x; val a13: controlTransfer = x; val a14: getRawDescriptors = x; val a15: getFileDescriptor = x; val a16: setConfiguration = x; val a17: setInterface = x; val a18: getDeviceList = x; val a19: getAccessoryList = x; val a20: openAccessory = x; val a21: ACTION_USB_DEVICE_ATTACHED = x; val a22: ACTION_USB_DEVICE_DETACHED = x; val a23: ACTION_USB_ACCESSORY_ATTACHED = x; val a24: ACTION_USB_ACCESSORY_DETACHED = x; val a25: EXTRA_PERMISSION_GRANTED = x; val a26: EXTRA_ACCESSORY = x; val a27: getDeviceClass = x; val a28: getDeviceSubclass = x; val a29: getDeviceProtocol = x; val a30: getInterfaceCount = x; val a31: getConfigurationCount = x; val a32: getManufacturerName = x; val a33: getProductName = x; val a34: getSerialNumber = x; val a35: getDeviceName = x; val a36: getAlternateSetting = x; val a37: getEndpointCount = x; val a38: getMaxPacketSize = x; val a39: USB_DIR_IN = x; val a40: USB_DIR_OUT = x; val a41: USB_ENDPOINT_XFER_BULK = x; val a42: USB_ENDPOINT_XFER_CONTROL = x; val a43: USB_ENDPOINT_XFER_INT = x; val a44: USB_ENDPOINT_XFER_ISOC = x; val a45: USB_CLASS_AUDIO = x; val a46: USB_CLASS_COMM = x; val a47: USB_CLASS_HID = x; val a48: USB_CLASS_HUB = x; val a49: USB_CLASS_MASS_STORAGE = x; val a50: USB_CLASS_VIDEO = x; val a51: USB_CLASS_VENDOR_SPEC = x; val a52: USB_CLASS_PRINTER = x; val a53: USB_CLASS_IMAGE = x; val a54: USB_CLASS_PER_INTERFACE = x; val a55: USB_ENDPOINT_DIR_MASK = x; val a56: USB_RECIP_DEVICE = x; val a57: USB_TYPE_STANDARD = x; val a58: USB_TYPE_CLASS = x; val a59: USB_TYPE_VENDOR = x; val a60: getClientData = x; val a61: setClientData = x; val a62: requestWait = x; val a63: getCurrentPowerRole = x; val a64: getCurrentDataRole = x; val a65: MODE_DFP = x; val a66: MODE_UFP = x; val a67: POWER_ROLE_SOURCE = x; val a68: POWER_ROLE_SINK = x; val a69: DATA_ROLE_HOST = x; val a70: DATA_ROLE_DEVICE = x; val a71: usb = x; val a72: android = x; val a73: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "interface", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: usb = x; val a1: serial = x; val a2: accessory = x; val a3: endpoint = x; val a4: interface = x; val a5: configuration = x; val a6: descriptor = x; val a7: android = x; val a8: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: usb = x; val a1: serial = x; val a2: accessory = x; val a3: endpoint = x; val a4: interface = x; val a5: configuration = x; val a6: descriptor = x; val a7: android = x; val a8: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("UsbManager", "null", "UsbDevice", "null", "UsbInterface", "null", "UsbEndpoint", "null", "UsbDeviceConnection", "null", "UsbRequest", "null", "UsbAccessory", "null", "UsbConfiguration", "null", "UsbConstants", "null", "UsbPortStatus", "null", "claimInterface", "null", "releaseInterface", "null", "bulkTransfer", "null", "controlTransfer", "null", "getRawDescriptors", "null", "getFileDescriptor", "null", "setConfiguration", "null", "setInterface", "null", "getDeviceList", "null", "getAccessoryList", "null", "openAccessory", "null", "ACTION_USB_DEVICE_ATTACHED", "null", "ACTION_USB_DEVICE_DETACHED", "null", "ACTION_USB_ACCESSORY_ATTACHED", "null", "ACTION_USB_ACCESSORY_DETACHED", "null", "EXTRA_PERMISSION_GRANTED", "null", "EXTRA_ACCESSORY", "null", "getDeviceClass", "null", "getDeviceSubclass", "null", "getDeviceProtocol", "null", "getInterfaceCount", "null", "getConfigurationCount", "null", "getManufacturerName", "null", "getProductName", "null", "getSerialNumber", "null", "getDeviceName", "null", "getAlternateSetting", "null", "getEndpointCount", "null", "getMaxPacketSize", "null", "USB_DIR_IN", "null", "USB_DIR_OUT", "null", "USB_ENDPOINT_XFER_BULK", "null", "USB_ENDPOINT_XFER_CONTROL", "null", "USB_ENDPOINT_XFER_INT", "null", "USB_ENDPOINT_XFER_ISOC", "null", "USB_CLASS_AUDIO", "null", "USB_CLASS_COMM", "null", "USB_CLASS_HID", "null", "USB_CLASS_HUB", "null", "USB_CLASS_MASS_STORAGE", "null", "USB_CLASS_VIDEO", "null", "USB_CLASS_VENDOR_SPEC", "null", "USB_CLASS_PRINTER", "null", "USB_CLASS_IMAGE", "null", "USB_CLASS_PER_INTERFACE", "null", "USB_ENDPOINT_DIR_MASK", "null", "USB_RECIP_DEVICE", "null", "USB_TYPE_STANDARD", "null", "USB_TYPE_CLASS", "null", "USB_TYPE_VENDOR", "null", "getClientData", "null", "setClientData", "null", "requestWait", "null", "getCurrentPowerRole", "null", "getCurrentDataRole", "null", "MODE_DFP", "null", "MODE_UFP", "null", "POWER_ROLE_SOURCE", "null", "POWER_ROLE_SINK", "null", "DATA_ROLE_HOST", "null", "DATA_ROLE_DEVICE", "null", "null", "null", "null", "boolean", "true"),
            keywords("UsbManager a0 = null; UsbDevice a1 = null; UsbInterface a2 = null; UsbEndpoint a3 = null; UsbDeviceConnection a4 = null; UsbRequest a5 = null; UsbAccessory a6 = null; UsbConfiguration a7 = null; UsbConstants a8 = null; UsbPortStatus a9 = null; claimInterface a10 = null; releaseInterface a11 = null; bulkTransfer a12 = null; controlTransfer a13 = null; getRawDescriptors a14 = null; getFileDescriptor a15 = null; setConfiguration a16 = null; setInterface a17 = null; getDeviceList a18 = null; getAccessoryList a19 = null; openAccessory a20 = null; ACTION_USB_DEVICE_ATTACHED a21 = null; ACTION_USB_DEVICE_DETACHED a22 = null; ACTION_USB_ACCESSORY_ATTACHED a23 = null; ACTION_USB_ACCESSORY_DETACHED a24 = null; EXTRA_PERMISSION_GRANTED a25 = null; EXTRA_ACCESSORY a26 = null; getDeviceClass a27 = null; getDeviceSubclass a28 = null; getDeviceProtocol a29 = null; getInterfaceCount a30 = null; getConfigurationCount a31 = null; getManufacturerName a32 = null; getProductName a33 = null; getSerialNumber a34 = null; getDeviceName a35 = null; getAlternateSetting a36 = null; getEndpointCount a37 = null; getMaxPacketSize a38 = null; USB_DIR_IN a39 = null; USB_DIR_OUT a40 = null; USB_ENDPOINT_XFER_BULK a41 = null; USB_ENDPOINT_XFER_CONTROL a42 = null; USB_ENDPOINT_XFER_INT a43 = null; USB_ENDPOINT_XFER_ISOC a44 = null; USB_CLASS_AUDIO a45 = null; USB_CLASS_COMM a46 = null; USB_CLASS_HID a47 = null; USB_CLASS_HUB a48 = null; USB_CLASS_MASS_STORAGE a49 = null; USB_CLASS_VIDEO a50 = null; USB_CLASS_VENDOR_SPEC a51 = null; USB_CLASS_PRINTER a52 = null; USB_CLASS_IMAGE a53 = null; USB_CLASS_PER_INTERFACE a54 = null; USB_ENDPOINT_DIR_MASK a55 = null; USB_RECIP_DEVICE a56 = null; USB_TYPE_STANDARD a57 = null; USB_TYPE_CLASS a58 = null; USB_TYPE_VENDOR a59 = null; getClientData a60 = null; setClientData a61 = null; requestWait a62 = null; getCurrentPowerRole a63 = null; getCurrentDataRole a64 = null; MODE_DFP a65 = null; MODE_UFP a66 = null; POWER_ROLE_SOURCE a67 = null; POWER_ROLE_SINK a68 = null; DATA_ROLE_HOST a69 = null; DATA_ROLE_DEVICE a70 = null; usb a71 = null; android a72 = null; androidx a73 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("UsbManager a0 = null; UsbDevice a1 = null; UsbInterface a2 = null; UsbEndpoint a3 = null; UsbDeviceConnection a4 = null; UsbRequest a5 = null; UsbAccessory a6 = null; UsbConfiguration a7 = null; UsbConstants a8 = null; UsbPortStatus a9 = null; claimInterface a10 = null; releaseInterface a11 = null; bulkTransfer a12 = null; controlTransfer a13 = null; getRawDescriptors a14 = null; getFileDescriptor a15 = null; setConfiguration a16 = null; setInterface a17 = null; getDeviceList a18 = null; getAccessoryList a19 = null; openAccessory a20 = null; ACTION_USB_DEVICE_ATTACHED a21 = null; ACTION_USB_DEVICE_DETACHED a22 = null; ACTION_USB_ACCESSORY_ATTACHED a23 = null; ACTION_USB_ACCESSORY_DETACHED a24 = null; EXTRA_PERMISSION_GRANTED a25 = null; EXTRA_ACCESSORY a26 = null; getDeviceClass a27 = null; getDeviceSubclass a28 = null; getDeviceProtocol a29 = null; getInterfaceCount a30 = null; getConfigurationCount a31 = null; getManufacturerName a32 = null; getProductName a33 = null; getSerialNumber a34 = null; getDeviceName a35 = null; getAlternateSetting a36 = null; getEndpointCount a37 = null; getMaxPacketSize a38 = null; USB_DIR_IN a39 = null; USB_DIR_OUT a40 = null; USB_ENDPOINT_XFER_BULK a41 = null; USB_ENDPOINT_XFER_CONTROL a42 = null; USB_ENDPOINT_XFER_INT a43 = null; USB_ENDPOINT_XFER_ISOC a44 = null; USB_CLASS_AUDIO a45 = null; USB_CLASS_COMM a46 = null; USB_CLASS_HID a47 = null; USB_CLASS_HUB a48 = null; USB_CLASS_MASS_STORAGE a49 = null; USB_CLASS_VIDEO a50 = null; USB_CLASS_VENDOR_SPEC a51 = null; USB_CLASS_PRINTER a52 = null; USB_CLASS_IMAGE a53 = null; USB_CLASS_PER_INTERFACE a54 = null; USB_ENDPOINT_DIR_MASK a55 = null; USB_RECIP_DEVICE a56 = null; USB_TYPE_STANDARD a57 = null; USB_TYPE_CLASS a58 = null; USB_TYPE_VENDOR a59 = null; getClientData a60 = null; setClientData a61 = null; requestWait a62 = null; getCurrentPowerRole a63 = null; getCurrentDataRole a64 = null; MODE_DFP a65 = null; MODE_UFP a66 = null; POWER_ROLE_SOURCE a67 = null; POWER_ROLE_SINK a68 = null; DATA_ROLE_HOST a69 = null; DATA_ROLE_DEVICE a70 = null; usb a71 = null; android a72 = null; androidx a73 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "interface", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("usb a0 = null; serial a1 = null; accessory a2 = null; endpoint a3 = null; interface a4 = null; configuration a5 = null; descriptor a6 = null; android a7 = null; androidx a8 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("usb a0 = null; serial a1 = null; accessory a2 = null; endpoint a3 = null; interface a4 = null; configuration a5 = null; descriptor a6 = null; android a7 = null; androidx a8 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "UsbManager", "null", "val", "UsbDevice", "null", "val", "UsbInterface", "null", "val", "UsbEndpoint", "null", "val", "UsbDeviceConnection", "null", "val", "UsbRequest", "null", "val", "UsbAccessory", "null", "val", "UsbConfiguration", "null", "val", "UsbConstants", "null", "val", "UsbPortStatus", "null", "val", "claimInterface", "null", "val", "releaseInterface", "null", "val", "bulkTransfer", "null", "val", "controlTransfer", "null", "val", "getRawDescriptors", "null", "val", "getFileDescriptor", "null", "val", "setConfiguration", "null", "val", "setInterface", "null", "val", "getDeviceList", "null", "val", "getAccessoryList", "null", "val", "openAccessory", "null", "val", "ACTION_USB_DEVICE_ATTACHED", "null", "val", "ACTION_USB_DEVICE_DETACHED", "null", "val", "ACTION_USB_ACCESSORY_ATTACHED", "null", "val", "ACTION_USB_ACCESSORY_DETACHED", "null", "val", "EXTRA_PERMISSION_GRANTED", "null", "val", "EXTRA_ACCESSORY", "null", "val", "getDeviceClass", "null", "val", "getDeviceSubclass", "null", "val", "getDeviceProtocol", "null", "val", "getInterfaceCount", "null", "val", "getConfigurationCount", "null", "val", "getManufacturerName", "null", "val", "getProductName", "null", "val", "getSerialNumber", "null", "val", "getDeviceName", "null", "val", "getAlternateSetting", "null", "val", "getEndpointCount", "null", "val", "getMaxPacketSize", "null", "val", "USB_DIR_IN", "null", "val", "USB_DIR_OUT", "null", "val", "USB_ENDPOINT_XFER_BULK", "null", "val", "USB_ENDPOINT_XFER_CONTROL", "null", "val", "USB_ENDPOINT_XFER_INT", "null", "val", "USB_ENDPOINT_XFER_ISOC", "null", "val", "USB_CLASS_AUDIO", "null", "val", "USB_CLASS_COMM", "null", "val", "USB_CLASS_HID", "null", "val", "USB_CLASS_HUB", "null", "val", "USB_CLASS_MASS_STORAGE", "null", "val", "USB_CLASS_VIDEO", "null", "val", "USB_CLASS_VENDOR_SPEC", "null", "val", "USB_CLASS_PRINTER", "null", "val", "USB_CLASS_IMAGE", "null", "val", "USB_CLASS_PER_INTERFACE", "null", "val", "USB_ENDPOINT_DIR_MASK", "null", "val", "USB_RECIP_DEVICE", "null", "val", "USB_TYPE_STANDARD", "null", "val", "USB_TYPE_CLASS", "null", "val", "USB_TYPE_VENDOR", "null", "val", "getClientData", "null", "val", "setClientData", "null", "val", "requestWait", "null", "val", "getCurrentPowerRole", "null", "val", "getCurrentDataRole", "null", "val", "MODE_DFP", "null", "val", "MODE_UFP", "null", "val", "POWER_ROLE_SOURCE", "null", "val", "POWER_ROLE_SINK", "null", "val", "DATA_ROLE_HOST", "null", "val", "DATA_ROLE_DEVICE", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: UsbManager = null; val a1: UsbDevice = null; val a2: UsbInterface = null; val a3: UsbEndpoint = null; val a4: UsbDeviceConnection = null; val a5: UsbRequest = null; val a6: UsbAccessory = null; val a7: UsbConfiguration = null; val a8: UsbConstants = null; val a9: UsbPortStatus = null; val a10: claimInterface = null; val a11: releaseInterface = null; val a12: bulkTransfer = null; val a13: controlTransfer = null; val a14: getRawDescriptors = null; val a15: getFileDescriptor = null; val a16: setConfiguration = null; val a17: setInterface = null; val a18: getDeviceList = null; val a19: getAccessoryList = null; val a20: openAccessory = null; val a21: ACTION_USB_DEVICE_ATTACHED = null; val a22: ACTION_USB_DEVICE_DETACHED = null; val a23: ACTION_USB_ACCESSORY_ATTACHED = null; val a24: ACTION_USB_ACCESSORY_DETACHED = null; val a25: EXTRA_PERMISSION_GRANTED = null; val a26: EXTRA_ACCESSORY = null; val a27: getDeviceClass = null; val a28: getDeviceSubclass = null; val a29: getDeviceProtocol = null; val a30: getInterfaceCount = null; val a31: getConfigurationCount = null; val a32: getManufacturerName = null; val a33: getProductName = null; val a34: getSerialNumber = null; val a35: getDeviceName = null; val a36: getAlternateSetting = null; val a37: getEndpointCount = null; val a38: getMaxPacketSize = null; val a39: USB_DIR_IN = null; val a40: USB_DIR_OUT = null; val a41: USB_ENDPOINT_XFER_BULK = null; val a42: USB_ENDPOINT_XFER_CONTROL = null; val a43: USB_ENDPOINT_XFER_INT = null; val a44: USB_ENDPOINT_XFER_ISOC = null; val a45: USB_CLASS_AUDIO = null; val a46: USB_CLASS_COMM = null; val a47: USB_CLASS_HID = null; val a48: USB_CLASS_HUB = null; val a49: USB_CLASS_MASS_STORAGE = null; val a50: USB_CLASS_VIDEO = null; val a51: USB_CLASS_VENDOR_SPEC = null; val a52: USB_CLASS_PRINTER = null; val a53: USB_CLASS_IMAGE = null; val a54: USB_CLASS_PER_INTERFACE = null; val a55: USB_ENDPOINT_DIR_MASK = null; val a56: USB_RECIP_DEVICE = null; val a57: USB_TYPE_STANDARD = null; val a58: USB_TYPE_CLASS = null; val a59: USB_TYPE_VENDOR = null; val a60: getClientData = null; val a61: setClientData = null; val a62: requestWait = null; val a63: getCurrentPowerRole = null; val a64: getCurrentDataRole = null; val a65: MODE_DFP = null; val a66: MODE_UFP = null; val a67: POWER_ROLE_SOURCE = null; val a68: POWER_ROLE_SINK = null; val a69: DATA_ROLE_HOST = null; val a70: DATA_ROLE_DEVICE = null; val a71: usb = null; val a72: android = null; val a73: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: UsbManager = null; val a1: UsbDevice = null; val a2: UsbInterface = null; val a3: UsbEndpoint = null; val a4: UsbDeviceConnection = null; val a5: UsbRequest = null; val a6: UsbAccessory = null; val a7: UsbConfiguration = null; val a8: UsbConstants = null; val a9: UsbPortStatus = null; val a10: claimInterface = null; val a11: releaseInterface = null; val a12: bulkTransfer = null; val a13: controlTransfer = null; val a14: getRawDescriptors = null; val a15: getFileDescriptor = null; val a16: setConfiguration = null; val a17: setInterface = null; val a18: getDeviceList = null; val a19: getAccessoryList = null; val a20: openAccessory = null; val a21: ACTION_USB_DEVICE_ATTACHED = null; val a22: ACTION_USB_DEVICE_DETACHED = null; val a23: ACTION_USB_ACCESSORY_ATTACHED = null; val a24: ACTION_USB_ACCESSORY_DETACHED = null; val a25: EXTRA_PERMISSION_GRANTED = null; val a26: EXTRA_ACCESSORY = null; val a27: getDeviceClass = null; val a28: getDeviceSubclass = null; val a29: getDeviceProtocol = null; val a30: getInterfaceCount = null; val a31: getConfigurationCount = null; val a32: getManufacturerName = null; val a33: getProductName = null; val a34: getSerialNumber = null; val a35: getDeviceName = null; val a36: getAlternateSetting = null; val a37: getEndpointCount = null; val a38: getMaxPacketSize = null; val a39: USB_DIR_IN = null; val a40: USB_DIR_OUT = null; val a41: USB_ENDPOINT_XFER_BULK = null; val a42: USB_ENDPOINT_XFER_CONTROL = null; val a43: USB_ENDPOINT_XFER_INT = null; val a44: USB_ENDPOINT_XFER_ISOC = null; val a45: USB_CLASS_AUDIO = null; val a46: USB_CLASS_COMM = null; val a47: USB_CLASS_HID = null; val a48: USB_CLASS_HUB = null; val a49: USB_CLASS_MASS_STORAGE = null; val a50: USB_CLASS_VIDEO = null; val a51: USB_CLASS_VENDOR_SPEC = null; val a52: USB_CLASS_PRINTER = null; val a53: USB_CLASS_IMAGE = null; val a54: USB_CLASS_PER_INTERFACE = null; val a55: USB_ENDPOINT_DIR_MASK = null; val a56: USB_RECIP_DEVICE = null; val a57: USB_TYPE_STANDARD = null; val a58: USB_TYPE_CLASS = null; val a59: USB_TYPE_VENDOR = null; val a60: getClientData = null; val a61: setClientData = null; val a62: requestWait = null; val a63: getCurrentPowerRole = null; val a64: getCurrentDataRole = null; val a65: MODE_DFP = null; val a66: MODE_UFP = null; val a67: POWER_ROLE_SOURCE = null; val a68: POWER_ROLE_SINK = null; val a69: DATA_ROLE_HOST = null; val a70: DATA_ROLE_DEVICE = null; val a71: usb = null; val a72: android = null; val a73: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: usb = null; val a1: serial = null; val a2: accessory = null; val a3: endpoint = null; val a4: interface = null; val a5: configuration = null; val a6: descriptor = null; val a7: android = null; val a8: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: usb = null; val a1: serial = null; val a2: accessory = null; val a3: endpoint = null; val a4: interface = null; val a5: configuration = null; val a6: descriptor = null; val a7: android = null; val a8: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun usbdeep455JsSwiftGroovyObjc() {
        // v0.1.455 usbdeep audit: JS USBDevice and window dye as before, Swift CBCentralManager dyes as before, Groovy bulkTransfer dyes, ObjC CBCentralManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "USBDevice", "const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = USBDevice; const a1 = usb; const a2 = navigator; const a3 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = USBDevice; const a1 = usb; const a2 = navigator; const a3 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "USBDevice", "const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = USBDevice; const a1 = usb; const a2 = navigator; const a3 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = USBDevice; const a1 = usb; const a2 = navigator; const a3 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "USBDevice", "let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: USBDevice = x; let a1: usb = x; let a2: navigator = x; let a3: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: USBDevice = x; let a1: usb = x; let a2: navigator = x; let a3: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "USBDevice", "let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: USBDevice = x; let a1: usb = x; let a2: navigator = x; let a3: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: USBDevice = x; let a1: usb = x; let a2: navigator = x; let a3: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "CBCentralManager", "var", "var", "let", "true"),
            keywords("var a0: CBCentralManager = x; var a1: foundation = x; var a2: usb = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CBCentralManager = x; var a1: foundation = x; var a2: usb = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "CBCentralManager", "var", "var", "let", "true"),
            keywords("var a0: CBCentralManager = x; var a1: foundation = x; var a2: usb = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CBCentralManager = x; var a1: foundation = x; var a2: usb = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("UsbManager", "null", "UsbDevice", "null", "UsbInterface", "null", "UsbEndpoint", "null", "UsbDeviceConnection", "null", "UsbRequest", "null", "UsbAccessory", "null", "UsbConfiguration", "null", "UsbConstants", "null", "UsbPortStatus", "null", "claimInterface", "null", "releaseInterface", "null", "bulkTransfer", "null", "controlTransfer", "null", "getRawDescriptors", "null", "getFileDescriptor", "null", "setConfiguration", "null", "setInterface", "null", "getDeviceList", "null", "getAccessoryList", "null", "openAccessory", "null", "ACTION_USB_DEVICE_ATTACHED", "null", "ACTION_USB_DEVICE_DETACHED", "null", "ACTION_USB_ACCESSORY_ATTACHED", "null", "ACTION_USB_ACCESSORY_DETACHED", "null", "EXTRA_PERMISSION_GRANTED", "null", "EXTRA_ACCESSORY", "null", "getDeviceClass", "null", "getDeviceSubclass", "null", "getDeviceProtocol", "null", "getInterfaceCount", "null", "getConfigurationCount", "null", "getManufacturerName", "null", "getProductName", "null", "getSerialNumber", "null", "getDeviceName", "null", "getAlternateSetting", "null", "getEndpointCount", "null", "getMaxPacketSize", "null", "USB_DIR_IN", "null", "USB_DIR_OUT", "null", "USB_ENDPOINT_XFER_BULK", "null", "USB_ENDPOINT_XFER_CONTROL", "null", "USB_ENDPOINT_XFER_INT", "null", "USB_ENDPOINT_XFER_ISOC", "null", "USB_CLASS_AUDIO", "null", "USB_CLASS_COMM", "null", "USB_CLASS_HID", "null", "USB_CLASS_HUB", "null", "USB_CLASS_MASS_STORAGE", "null", "USB_CLASS_VIDEO", "null", "USB_CLASS_VENDOR_SPEC", "null", "USB_CLASS_PRINTER", "null", "USB_CLASS_IMAGE", "null", "USB_CLASS_PER_INTERFACE", "null", "USB_ENDPOINT_DIR_MASK", "null", "USB_RECIP_DEVICE", "null", "USB_TYPE_STANDARD", "null", "USB_TYPE_CLASS", "null", "USB_TYPE_VENDOR", "null", "getClientData", "null", "setClientData", "null", "requestWait", "null", "getCurrentPowerRole", "null", "getCurrentDataRole", "null", "MODE_DFP", "null", "MODE_UFP", "null", "POWER_ROLE_SOURCE", "null", "POWER_ROLE_SINK", "null", "DATA_ROLE_HOST", "null", "DATA_ROLE_DEVICE", "null", "null", "null", "null", "def", "true"),
            keywords("UsbManager a0 = null; UsbDevice a1 = null; UsbInterface a2 = null; UsbEndpoint a3 = null; UsbDeviceConnection a4 = null; UsbRequest a5 = null; UsbAccessory a6 = null; UsbConfiguration a7 = null; UsbConstants a8 = null; UsbPortStatus a9 = null; claimInterface a10 = null; releaseInterface a11 = null; bulkTransfer a12 = null; controlTransfer a13 = null; getRawDescriptors a14 = null; getFileDescriptor a15 = null; setConfiguration a16 = null; setInterface a17 = null; getDeviceList a18 = null; getAccessoryList a19 = null; openAccessory a20 = null; ACTION_USB_DEVICE_ATTACHED a21 = null; ACTION_USB_DEVICE_DETACHED a22 = null; ACTION_USB_ACCESSORY_ATTACHED a23 = null; ACTION_USB_ACCESSORY_DETACHED a24 = null; EXTRA_PERMISSION_GRANTED a25 = null; EXTRA_ACCESSORY a26 = null; getDeviceClass a27 = null; getDeviceSubclass a28 = null; getDeviceProtocol a29 = null; getInterfaceCount a30 = null; getConfigurationCount a31 = null; getManufacturerName a32 = null; getProductName a33 = null; getSerialNumber a34 = null; getDeviceName a35 = null; getAlternateSetting a36 = null; getEndpointCount a37 = null; getMaxPacketSize a38 = null; USB_DIR_IN a39 = null; USB_DIR_OUT a40 = null; USB_ENDPOINT_XFER_BULK a41 = null; USB_ENDPOINT_XFER_CONTROL a42 = null; USB_ENDPOINT_XFER_INT a43 = null; USB_ENDPOINT_XFER_ISOC a44 = null; USB_CLASS_AUDIO a45 = null; USB_CLASS_COMM a46 = null; USB_CLASS_HID a47 = null; USB_CLASS_HUB a48 = null; USB_CLASS_MASS_STORAGE a49 = null; USB_CLASS_VIDEO a50 = null; USB_CLASS_VENDOR_SPEC a51 = null; USB_CLASS_PRINTER a52 = null; USB_CLASS_IMAGE a53 = null; USB_CLASS_PER_INTERFACE a54 = null; USB_ENDPOINT_DIR_MASK a55 = null; USB_RECIP_DEVICE a56 = null; USB_TYPE_STANDARD a57 = null; USB_TYPE_CLASS a58 = null; USB_TYPE_VENDOR a59 = null; getClientData a60 = null; setClientData a61 = null; requestWait a62 = null; getCurrentPowerRole a63 = null; getCurrentDataRole a64 = null; MODE_DFP a65 = null; MODE_UFP a66 = null; POWER_ROLE_SOURCE a67 = null; POWER_ROLE_SINK a68 = null; DATA_ROLE_HOST a69 = null; DATA_ROLE_DEVICE a70 = null; usb a71 = null; android a72 = null; androidx a73 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("UsbManager a0 = null; UsbDevice a1 = null; UsbInterface a2 = null; UsbEndpoint a3 = null; UsbDeviceConnection a4 = null; UsbRequest a5 = null; UsbAccessory a6 = null; UsbConfiguration a7 = null; UsbConstants a8 = null; UsbPortStatus a9 = null; claimInterface a10 = null; releaseInterface a11 = null; bulkTransfer a12 = null; controlTransfer a13 = null; getRawDescriptors a14 = null; getFileDescriptor a15 = null; setConfiguration a16 = null; setInterface a17 = null; getDeviceList a18 = null; getAccessoryList a19 = null; openAccessory a20 = null; ACTION_USB_DEVICE_ATTACHED a21 = null; ACTION_USB_DEVICE_DETACHED a22 = null; ACTION_USB_ACCESSORY_ATTACHED a23 = null; ACTION_USB_ACCESSORY_DETACHED a24 = null; EXTRA_PERMISSION_GRANTED a25 = null; EXTRA_ACCESSORY a26 = null; getDeviceClass a27 = null; getDeviceSubclass a28 = null; getDeviceProtocol a29 = null; getInterfaceCount a30 = null; getConfigurationCount a31 = null; getManufacturerName a32 = null; getProductName a33 = null; getSerialNumber a34 = null; getDeviceName a35 = null; getAlternateSetting a36 = null; getEndpointCount a37 = null; getMaxPacketSize a38 = null; USB_DIR_IN a39 = null; USB_DIR_OUT a40 = null; USB_ENDPOINT_XFER_BULK a41 = null; USB_ENDPOINT_XFER_CONTROL a42 = null; USB_ENDPOINT_XFER_INT a43 = null; USB_ENDPOINT_XFER_ISOC a44 = null; USB_CLASS_AUDIO a45 = null; USB_CLASS_COMM a46 = null; USB_CLASS_HID a47 = null; USB_CLASS_HUB a48 = null; USB_CLASS_MASS_STORAGE a49 = null; USB_CLASS_VIDEO a50 = null; USB_CLASS_VENDOR_SPEC a51 = null; USB_CLASS_PRINTER a52 = null; USB_CLASS_IMAGE a53 = null; USB_CLASS_PER_INTERFACE a54 = null; USB_ENDPOINT_DIR_MASK a55 = null; USB_RECIP_DEVICE a56 = null; USB_TYPE_STANDARD a57 = null; USB_TYPE_CLASS a58 = null; USB_TYPE_VENDOR a59 = null; getClientData a60 = null; setClientData a61 = null; requestWait a62 = null; getCurrentPowerRole a63 = null; getCurrentDataRole a64 = null; MODE_DFP a65 = null; MODE_UFP a66 = null; POWER_ROLE_SOURCE a67 = null; POWER_ROLE_SINK a68 = null; DATA_ROLE_HOST a69 = null; DATA_ROLE_DEVICE a70 = null; usb a71 = null; android a72 = null; androidx a73 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "interface", "null", "null", "null", "null", "null", "def", "true"),
            keywords("usb a0 = null; serial a1 = null; accessory a2 = null; endpoint a3 = null; interface a4 = null; configuration a5 = null; descriptor a6 = null; android a7 = null; androidx a8 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("usb a0 = null; serial a1 = null; accessory a2 = null; endpoint a3 = null; interface a4 = null; configuration a5 = null; descriptor a6 = null; android a7 = null; androidx a8 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("CBCentralManager", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CBCentralManager *a0 = nil; foundation *a1 = nil; usb *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CBCentralManager *a0 = nil; foundation *a1 = nil; usb *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("CBCentralManager", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CBCentralManager *a0 = nil; foundation *a1 = nil; usb *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CBCentralManager *a0 = nil; foundation *a1 = nil; usb *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun usbdeep455DartCsHtmlPythonConfirm() {
        // v0.1.455 usbdeep audit: Dart UsbDevice dyes as before, C# UsbDevice dyes as before; HTML data-usb dyes as before, Python usb stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "UsbDevice", "var", "var", "var", "var", "true"),
            keywords("var a0: UsbDevice = x; var a1: usb = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UsbDevice = x; var a1: usb = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "UsbDevice", "var", "var", "var", "var", "true"),
            keywords("var a0: UsbDevice = x; var a1: usb = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UsbDevice = x; var a1: usb = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("UsbDevice", "null", "null", "null", "null", "bool", "true"),
            keywords("UsbDevice a0 = null; windows a1 = null; system a2 = null; usb a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("UsbDevice a0 = null; windows a1 = null; system a2 = null; usb a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("UsbDevice", "null", "null", "null", "null", "bool", "true"),
            keywords("UsbDevice a0 = null; windows a1 = null; system a2 = null; usb a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("UsbDevice a0 = null; windows a1 = null; system a2 = null; usb a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-usb", "job", "</div", "<script", "</script"),
            keywords("<div data-usb=\"secret\" job=\"x\"></div><script>const a = usb;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-usb=\"secret\" job=\"x\"></div><script>const a = usb;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-usb", "job", "</div", "<script", "</script"),
            keywords("<div data-usb=\"secret\" job=\"x\"></div><script>const a = usb;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-usb=\"secret\" job=\"x\"></div><script>const a = usb;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = UsbManager\nb = usb\nc = USB_DIR_IN\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = UsbManager\nb = usb\nc = USB_DIR_IN\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = UsbManager\nb = usb\nc = USB_DIR_IN\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = UsbManager\nb = usb\nc = USB_DIR_IN\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: UsbDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: UsbDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 455\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 455\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 455\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 455\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = UsbDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = UsbDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 455; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 455; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 455\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 455\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 455\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 455\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 455; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 455; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 455; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 455; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: UsbDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: UsbDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 455\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 455\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 455\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 455\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = UsbDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = UsbDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 455; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 455; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 455\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 455\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 455\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 455\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 455; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 455; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 455; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 455; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("UsbDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("UsbDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("UsbDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("UsbDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
