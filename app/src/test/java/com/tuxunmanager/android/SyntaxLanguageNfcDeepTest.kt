package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageNfcDeepTest: nfcdeep audit tests
 * in v0.1.434 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageNfcDeepTest {

    @Test
    fun nfcdeep434KotlinJavaScala() {
        // v0.1.434 nfcdeep audit: Kotlin enableReaderMode and ACTION_TAG_DISCOVERED, Java enableReaderMode, Scala enableReaderMode, NfcAdapter dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "NfcAdapter", "val", "NdefMessage", "val", "NdefRecord", "val", "Tag", "val", "IsoDep", "val", "MifareClassic", "val", "MifareUltralight", "val", "NfcA", "val", "NfcB", "val", "NfcF", "val", "NfcV", "val", "UwbManager", "val", "RangingSession", "val", "RangingParameters", "val", "RangingPosition", "val", "HostApduService", "val", "CardEmulation", "val", "FEATURE_NFC", "val", "enableReaderMode", "val", "disableReaderMode", "val", "enableForegroundDispatch", "val", "disableForegroundDispatch", "val", "setNdefPushMessage", "val", "setNdefPushMessageCallback", "val", "isNdefPushEnabled", "val", "NfcAntennaInfo", "val", "AvailableNfcAntenna", "val", "ReaderCallback", "val", "CreateNdefMessageCallback", "val", "OnNdefPushCompleteCallback", "val", "NfcEvent", "val", "ACTION_TAG_DISCOVERED", "val", "ACTION_TECH_DISCOVERED", "val", "ACTION_NDEF_DISCOVERED", "val", "ACTION_TRANSACTION_DETECTED", "val", "ACTION_ADAPTER_STATE_CHANGED", "val", "EXTRA_TAG", "val", "EXTRA_NDEF_MESSAGES", "val", "FLAG_READER_NFC_A", "val", "FLAG_READER_NFC_B", "val", "FLAG_READER_NFC_F", "val", "FLAG_READER_NFC_V", "val", "FLAG_READER_NFC_BARCODE", "val", "FLAG_READER_SKIP_NDEF_CHECK", "val", "FLAG_READER_NO_PLATFORM_SOUNDS", "val", "TNF_EMPTY", "val", "TNF_WELL_KNOWN", "val", "TNF_MIME_MEDIA", "val", "TNF_ABSOLUTE_URI", "val", "TNF_EXTERNAL_TYPE", "val", "TNF_UNKNOWN", "val", "TNF_UNCHANGED", "val", "RTD_TEXT", "val", "RTD_URI", "val", "RTD_SMART_POSTER", "val", "RTD_HANDOVER_REQUEST", "val", "RTD_HANDOVER_SELECT", "val", "createUri", "val", "createMime", "val", "createExternal", "val", "createApplicationRecord", "val", "createTextRecord", "val", "NdefFormatable", "val", "NfcBarcode", "val", "TagTechnology", "val", "getTechList", "val", "TYPE_CLASSIC", "val", "TYPE_PLUS", "val", "KEY_MIFARE_APPLICATION_DIRECTORY", "val", "KEY_NFC_FORUM", "val", "authenticateSectorWithKeyA", "val", "authenticateSectorWithKeyB", "val", "readBlock", "val", "writeBlock", "val", "getSectorCount", "val", "sectorToBlock", "val", "getHiLayerResponse", "val", "getHistoricalBytes", "val", "getMaxTransceiveLength", "val", "transceive", "val", "getAtqa", "val", "getCachedNdefMessage", "val", "UwbRangingCallbacks", "val", "rangingResults", "val", "uwbChannels", "val", "minRangingInterval", "val", "isDistanceSupported", "val", "isAzimuthalAngleSupported", "val", "isElevationAngleSupported", "val", "CONFIG_UNICAST_DS_TWR_NO_AOA", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: NfcAdapter = x; val a1: NdefMessage = x; val a2: NdefRecord = x; val a3: Tag = x; val a4: IsoDep = x; val a5: MifareClassic = x; val a6: MifareUltralight = x; val a7: NfcA = x; val a8: NfcB = x; val a9: NfcF = x; val a10: NfcV = x; val a11: UwbManager = x; val a12: RangingSession = x; val a13: RangingParameters = x; val a14: RangingPosition = x; val a15: HostApduService = x; val a16: CardEmulation = x; val a17: FEATURE_NFC = x; val a18: enableReaderMode = x; val a19: disableReaderMode = x; val a20: enableForegroundDispatch = x; val a21: disableForegroundDispatch = x; val a22: setNdefPushMessage = x; val a23: setNdefPushMessageCallback = x; val a24: isNdefPushEnabled = x; val a25: NfcAntennaInfo = x; val a26: AvailableNfcAntenna = x; val a27: ReaderCallback = x; val a28: CreateNdefMessageCallback = x; val a29: OnNdefPushCompleteCallback = x; val a30: NfcEvent = x; val a31: ACTION_TAG_DISCOVERED = x; val a32: ACTION_TECH_DISCOVERED = x; val a33: ACTION_NDEF_DISCOVERED = x; val a34: ACTION_TRANSACTION_DETECTED = x; val a35: ACTION_ADAPTER_STATE_CHANGED = x; val a36: EXTRA_TAG = x; val a37: EXTRA_NDEF_MESSAGES = x; val a38: FLAG_READER_NFC_A = x; val a39: FLAG_READER_NFC_B = x; val a40: FLAG_READER_NFC_F = x; val a41: FLAG_READER_NFC_V = x; val a42: FLAG_READER_NFC_BARCODE = x; val a43: FLAG_READER_SKIP_NDEF_CHECK = x; val a44: FLAG_READER_NO_PLATFORM_SOUNDS = x; val a45: TNF_EMPTY = x; val a46: TNF_WELL_KNOWN = x; val a47: TNF_MIME_MEDIA = x; val a48: TNF_ABSOLUTE_URI = x; val a49: TNF_EXTERNAL_TYPE = x; val a50: TNF_UNKNOWN = x; val a51: TNF_UNCHANGED = x; val a52: RTD_TEXT = x; val a53: RTD_URI = x; val a54: RTD_SMART_POSTER = x; val a55: RTD_HANDOVER_REQUEST = x; val a56: RTD_HANDOVER_SELECT = x; val a57: createUri = x; val a58: createMime = x; val a59: createExternal = x; val a60: createApplicationRecord = x; val a61: createTextRecord = x; val a62: NdefFormatable = x; val a63: NfcBarcode = x; val a64: TagTechnology = x; val a65: getTechList = x; val a66: TYPE_CLASSIC = x; val a67: TYPE_PLUS = x; val a68: KEY_MIFARE_APPLICATION_DIRECTORY = x; val a69: KEY_NFC_FORUM = x; val a70: authenticateSectorWithKeyA = x; val a71: authenticateSectorWithKeyB = x; val a72: readBlock = x; val a73: writeBlock = x; val a74: getSectorCount = x; val a75: sectorToBlock = x; val a76: getHiLayerResponse = x; val a77: getHistoricalBytes = x; val a78: getMaxTransceiveLength = x; val a79: transceive = x; val a80: getAtqa = x; val a81: getCachedNdefMessage = x; val a82: UwbRangingCallbacks = x; val a83: rangingResults = x; val a84: uwbChannels = x; val a85: minRangingInterval = x; val a86: isDistanceSupported = x; val a87: isAzimuthalAngleSupported = x; val a88: isElevationAngleSupported = x; val a89: CONFIG_UNICAST_DS_TWR_NO_AOA = x; val a90: nfc = x; val a91: uwb = x; val a92: ndef = x; val a93: android = x; val a94: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: NfcAdapter = x; val a1: NdefMessage = x; val a2: NdefRecord = x; val a3: Tag = x; val a4: IsoDep = x; val a5: MifareClassic = x; val a6: MifareUltralight = x; val a7: NfcA = x; val a8: NfcB = x; val a9: NfcF = x; val a10: NfcV = x; val a11: UwbManager = x; val a12: RangingSession = x; val a13: RangingParameters = x; val a14: RangingPosition = x; val a15: HostApduService = x; val a16: CardEmulation = x; val a17: FEATURE_NFC = x; val a18: enableReaderMode = x; val a19: disableReaderMode = x; val a20: enableForegroundDispatch = x; val a21: disableForegroundDispatch = x; val a22: setNdefPushMessage = x; val a23: setNdefPushMessageCallback = x; val a24: isNdefPushEnabled = x; val a25: NfcAntennaInfo = x; val a26: AvailableNfcAntenna = x; val a27: ReaderCallback = x; val a28: CreateNdefMessageCallback = x; val a29: OnNdefPushCompleteCallback = x; val a30: NfcEvent = x; val a31: ACTION_TAG_DISCOVERED = x; val a32: ACTION_TECH_DISCOVERED = x; val a33: ACTION_NDEF_DISCOVERED = x; val a34: ACTION_TRANSACTION_DETECTED = x; val a35: ACTION_ADAPTER_STATE_CHANGED = x; val a36: EXTRA_TAG = x; val a37: EXTRA_NDEF_MESSAGES = x; val a38: FLAG_READER_NFC_A = x; val a39: FLAG_READER_NFC_B = x; val a40: FLAG_READER_NFC_F = x; val a41: FLAG_READER_NFC_V = x; val a42: FLAG_READER_NFC_BARCODE = x; val a43: FLAG_READER_SKIP_NDEF_CHECK = x; val a44: FLAG_READER_NO_PLATFORM_SOUNDS = x; val a45: TNF_EMPTY = x; val a46: TNF_WELL_KNOWN = x; val a47: TNF_MIME_MEDIA = x; val a48: TNF_ABSOLUTE_URI = x; val a49: TNF_EXTERNAL_TYPE = x; val a50: TNF_UNKNOWN = x; val a51: TNF_UNCHANGED = x; val a52: RTD_TEXT = x; val a53: RTD_URI = x; val a54: RTD_SMART_POSTER = x; val a55: RTD_HANDOVER_REQUEST = x; val a56: RTD_HANDOVER_SELECT = x; val a57: createUri = x; val a58: createMime = x; val a59: createExternal = x; val a60: createApplicationRecord = x; val a61: createTextRecord = x; val a62: NdefFormatable = x; val a63: NfcBarcode = x; val a64: TagTechnology = x; val a65: getTechList = x; val a66: TYPE_CLASSIC = x; val a67: TYPE_PLUS = x; val a68: KEY_MIFARE_APPLICATION_DIRECTORY = x; val a69: KEY_NFC_FORUM = x; val a70: authenticateSectorWithKeyA = x; val a71: authenticateSectorWithKeyB = x; val a72: readBlock = x; val a73: writeBlock = x; val a74: getSectorCount = x; val a75: sectorToBlock = x; val a76: getHiLayerResponse = x; val a77: getHistoricalBytes = x; val a78: getMaxTransceiveLength = x; val a79: transceive = x; val a80: getAtqa = x; val a81: getCachedNdefMessage = x; val a82: UwbRangingCallbacks = x; val a83: rangingResults = x; val a84: uwbChannels = x; val a85: minRangingInterval = x; val a86: isDistanceSupported = x; val a87: isAzimuthalAngleSupported = x; val a88: isElevationAngleSupported = x; val a89: CONFIG_UNICAST_DS_TWR_NO_AOA = x; val a90: nfc = x; val a91: uwb = x; val a92: ndef = x; val a93: android = x; val a94: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "PENDING", "val", "val", "val", "val", "true"),
            keywords("val a0: nfc = x; val a1: uwb = x; val a2: ndef = x; val a3: tag = x; val a4: aid = x; val a5: apdu = x; val a6: mifare = x; val a7: antenna = x; val a8: ranging = x; val a9: proximity = x; val a10: OK = x; val a11: ERROR = x; val a12: PENDING = x; val a13: ACTIVE = x; val a14: android = x; val a15: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: nfc = x; val a1: uwb = x; val a2: ndef = x; val a3: tag = x; val a4: aid = x; val a5: apdu = x; val a6: mifare = x; val a7: antenna = x; val a8: ranging = x; val a9: proximity = x; val a10: OK = x; val a11: ERROR = x; val a12: PENDING = x; val a13: ACTIVE = x; val a14: android = x; val a15: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("NfcAdapter", "null", "NdefMessage", "null", "NdefRecord", "null", "Tag", "null", "IsoDep", "null", "MifareClassic", "null", "MifareUltralight", "null", "NfcA", "null", "NfcB", "null", "NfcF", "null", "NfcV", "null", "UwbManager", "null", "RangingSession", "null", "RangingParameters", "null", "RangingPosition", "null", "HostApduService", "null", "CardEmulation", "null", "FEATURE_NFC", "null", "enableReaderMode", "null", "disableReaderMode", "null", "enableForegroundDispatch", "null", "disableForegroundDispatch", "null", "setNdefPushMessage", "null", "setNdefPushMessageCallback", "null", "isNdefPushEnabled", "null", "NfcAntennaInfo", "null", "AvailableNfcAntenna", "null", "ReaderCallback", "null", "CreateNdefMessageCallback", "null", "OnNdefPushCompleteCallback", "null", "NfcEvent", "null", "ACTION_TAG_DISCOVERED", "null", "ACTION_TECH_DISCOVERED", "null", "ACTION_NDEF_DISCOVERED", "null", "ACTION_TRANSACTION_DETECTED", "null", "ACTION_ADAPTER_STATE_CHANGED", "null", "EXTRA_TAG", "null", "EXTRA_NDEF_MESSAGES", "null", "FLAG_READER_NFC_A", "null", "FLAG_READER_NFC_B", "null", "FLAG_READER_NFC_F", "null", "FLAG_READER_NFC_V", "null", "FLAG_READER_NFC_BARCODE", "null", "FLAG_READER_SKIP_NDEF_CHECK", "null", "FLAG_READER_NO_PLATFORM_SOUNDS", "null", "TNF_EMPTY", "null", "TNF_WELL_KNOWN", "null", "TNF_MIME_MEDIA", "null", "TNF_ABSOLUTE_URI", "null", "TNF_EXTERNAL_TYPE", "null", "TNF_UNKNOWN", "null", "TNF_UNCHANGED", "null", "RTD_TEXT", "null", "RTD_URI", "null", "RTD_SMART_POSTER", "null", "RTD_HANDOVER_REQUEST", "null", "RTD_HANDOVER_SELECT", "null", "createUri", "null", "createMime", "null", "createExternal", "null", "createApplicationRecord", "null", "createTextRecord", "null", "NdefFormatable", "null", "NfcBarcode", "null", "TagTechnology", "null", "getTechList", "null", "TYPE_CLASSIC", "null", "TYPE_PLUS", "null", "KEY_MIFARE_APPLICATION_DIRECTORY", "null", "KEY_NFC_FORUM", "null", "authenticateSectorWithKeyA", "null", "authenticateSectorWithKeyB", "null", "readBlock", "null", "writeBlock", "null", "getSectorCount", "null", "sectorToBlock", "null", "getHiLayerResponse", "null", "getHistoricalBytes", "null", "getMaxTransceiveLength", "null", "transceive", "null", "getAtqa", "null", "getCachedNdefMessage", "null", "UwbRangingCallbacks", "null", "rangingResults", "null", "uwbChannels", "null", "minRangingInterval", "null", "isDistanceSupported", "null", "isAzimuthalAngleSupported", "null", "isElevationAngleSupported", "null", "CONFIG_UNICAST_DS_TWR_NO_AOA", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("NfcAdapter a0 = null; NdefMessage a1 = null; NdefRecord a2 = null; Tag a3 = null; IsoDep a4 = null; MifareClassic a5 = null; MifareUltralight a6 = null; NfcA a7 = null; NfcB a8 = null; NfcF a9 = null; NfcV a10 = null; UwbManager a11 = null; RangingSession a12 = null; RangingParameters a13 = null; RangingPosition a14 = null; HostApduService a15 = null; CardEmulation a16 = null; FEATURE_NFC a17 = null; enableReaderMode a18 = null; disableReaderMode a19 = null; enableForegroundDispatch a20 = null; disableForegroundDispatch a21 = null; setNdefPushMessage a22 = null; setNdefPushMessageCallback a23 = null; isNdefPushEnabled a24 = null; NfcAntennaInfo a25 = null; AvailableNfcAntenna a26 = null; ReaderCallback a27 = null; CreateNdefMessageCallback a28 = null; OnNdefPushCompleteCallback a29 = null; NfcEvent a30 = null; ACTION_TAG_DISCOVERED a31 = null; ACTION_TECH_DISCOVERED a32 = null; ACTION_NDEF_DISCOVERED a33 = null; ACTION_TRANSACTION_DETECTED a34 = null; ACTION_ADAPTER_STATE_CHANGED a35 = null; EXTRA_TAG a36 = null; EXTRA_NDEF_MESSAGES a37 = null; FLAG_READER_NFC_A a38 = null; FLAG_READER_NFC_B a39 = null; FLAG_READER_NFC_F a40 = null; FLAG_READER_NFC_V a41 = null; FLAG_READER_NFC_BARCODE a42 = null; FLAG_READER_SKIP_NDEF_CHECK a43 = null; FLAG_READER_NO_PLATFORM_SOUNDS a44 = null; TNF_EMPTY a45 = null; TNF_WELL_KNOWN a46 = null; TNF_MIME_MEDIA a47 = null; TNF_ABSOLUTE_URI a48 = null; TNF_EXTERNAL_TYPE a49 = null; TNF_UNKNOWN a50 = null; TNF_UNCHANGED a51 = null; RTD_TEXT a52 = null; RTD_URI a53 = null; RTD_SMART_POSTER a54 = null; RTD_HANDOVER_REQUEST a55 = null; RTD_HANDOVER_SELECT a56 = null; createUri a57 = null; createMime a58 = null; createExternal a59 = null; createApplicationRecord a60 = null; createTextRecord a61 = null; NdefFormatable a62 = null; NfcBarcode a63 = null; TagTechnology a64 = null; getTechList a65 = null; TYPE_CLASSIC a66 = null; TYPE_PLUS a67 = null; KEY_MIFARE_APPLICATION_DIRECTORY a68 = null; KEY_NFC_FORUM a69 = null; authenticateSectorWithKeyA a70 = null; authenticateSectorWithKeyB a71 = null; readBlock a72 = null; writeBlock a73 = null; getSectorCount a74 = null; sectorToBlock a75 = null; getHiLayerResponse a76 = null; getHistoricalBytes a77 = null; getMaxTransceiveLength a78 = null; transceive a79 = null; getAtqa a80 = null; getCachedNdefMessage a81 = null; UwbRangingCallbacks a82 = null; rangingResults a83 = null; uwbChannels a84 = null; minRangingInterval a85 = null; isDistanceSupported a86 = null; isAzimuthalAngleSupported a87 = null; isElevationAngleSupported a88 = null; CONFIG_UNICAST_DS_TWR_NO_AOA a89 = null; nfc a90 = null; uwb a91 = null; ndef a92 = null; android a93 = null; androidx a94 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("NfcAdapter a0 = null; NdefMessage a1 = null; NdefRecord a2 = null; Tag a3 = null; IsoDep a4 = null; MifareClassic a5 = null; MifareUltralight a6 = null; NfcA a7 = null; NfcB a8 = null; NfcF a9 = null; NfcV a10 = null; UwbManager a11 = null; RangingSession a12 = null; RangingParameters a13 = null; RangingPosition a14 = null; HostApduService a15 = null; CardEmulation a16 = null; FEATURE_NFC a17 = null; enableReaderMode a18 = null; disableReaderMode a19 = null; enableForegroundDispatch a20 = null; disableForegroundDispatch a21 = null; setNdefPushMessage a22 = null; setNdefPushMessageCallback a23 = null; isNdefPushEnabled a24 = null; NfcAntennaInfo a25 = null; AvailableNfcAntenna a26 = null; ReaderCallback a27 = null; CreateNdefMessageCallback a28 = null; OnNdefPushCompleteCallback a29 = null; NfcEvent a30 = null; ACTION_TAG_DISCOVERED a31 = null; ACTION_TECH_DISCOVERED a32 = null; ACTION_NDEF_DISCOVERED a33 = null; ACTION_TRANSACTION_DETECTED a34 = null; ACTION_ADAPTER_STATE_CHANGED a35 = null; EXTRA_TAG a36 = null; EXTRA_NDEF_MESSAGES a37 = null; FLAG_READER_NFC_A a38 = null; FLAG_READER_NFC_B a39 = null; FLAG_READER_NFC_F a40 = null; FLAG_READER_NFC_V a41 = null; FLAG_READER_NFC_BARCODE a42 = null; FLAG_READER_SKIP_NDEF_CHECK a43 = null; FLAG_READER_NO_PLATFORM_SOUNDS a44 = null; TNF_EMPTY a45 = null; TNF_WELL_KNOWN a46 = null; TNF_MIME_MEDIA a47 = null; TNF_ABSOLUTE_URI a48 = null; TNF_EXTERNAL_TYPE a49 = null; TNF_UNKNOWN a50 = null; TNF_UNCHANGED a51 = null; RTD_TEXT a52 = null; RTD_URI a53 = null; RTD_SMART_POSTER a54 = null; RTD_HANDOVER_REQUEST a55 = null; RTD_HANDOVER_SELECT a56 = null; createUri a57 = null; createMime a58 = null; createExternal a59 = null; createApplicationRecord a60 = null; createTextRecord a61 = null; NdefFormatable a62 = null; NfcBarcode a63 = null; TagTechnology a64 = null; getTechList a65 = null; TYPE_CLASSIC a66 = null; TYPE_PLUS a67 = null; KEY_MIFARE_APPLICATION_DIRECTORY a68 = null; KEY_NFC_FORUM a69 = null; authenticateSectorWithKeyA a70 = null; authenticateSectorWithKeyB a71 = null; readBlock a72 = null; writeBlock a73 = null; getSectorCount a74 = null; sectorToBlock a75 = null; getHiLayerResponse a76 = null; getHistoricalBytes a77 = null; getMaxTransceiveLength a78 = null; transceive a79 = null; getAtqa a80 = null; getCachedNdefMessage a81 = null; UwbRangingCallbacks a82 = null; rangingResults a83 = null; uwbChannels a84 = null; minRangingInterval a85 = null; isDistanceSupported a86 = null; isAzimuthalAngleSupported a87 = null; isElevationAngleSupported a88 = null; CONFIG_UNICAST_DS_TWR_NO_AOA a89 = null; nfc a90 = null; uwb a91 = null; ndef a92 = null; android a93 = null; androidx a94 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "boolean", "true"),
            keywords("nfc a0 = null; uwb a1 = null; ndef a2 = null; tag a3 = null; aid a4 = null; apdu a5 = null; mifare a6 = null; antenna a7 = null; ranging a8 = null; proximity a9 = null; OK a10 = null; ERROR a11 = null; PENDING a12 = null; ACTIVE a13 = null; android a14 = null; androidx a15 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("nfc a0 = null; uwb a1 = null; ndef a2 = null; tag a3 = null; aid a4 = null; apdu a5 = null; mifare a6 = null; antenna a7 = null; ranging a8 = null; proximity a9 = null; OK a10 = null; ERROR a11 = null; PENDING a12 = null; ACTIVE a13 = null; android a14 = null; androidx a15 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "NfcAdapter", "null", "val", "NdefMessage", "null", "val", "NdefRecord", "null", "val", "Tag", "null", "val", "IsoDep", "null", "val", "MifareClassic", "null", "val", "MifareUltralight", "null", "val", "NfcA", "null", "val", "NfcB", "null", "val", "NfcF", "null", "val", "NfcV", "null", "val", "UwbManager", "null", "val", "RangingSession", "null", "val", "RangingParameters", "null", "val", "RangingPosition", "null", "val", "HostApduService", "null", "val", "CardEmulation", "null", "val", "FEATURE_NFC", "null", "val", "enableReaderMode", "null", "val", "disableReaderMode", "null", "val", "enableForegroundDispatch", "null", "val", "disableForegroundDispatch", "null", "val", "setNdefPushMessage", "null", "val", "setNdefPushMessageCallback", "null", "val", "isNdefPushEnabled", "null", "val", "NfcAntennaInfo", "null", "val", "AvailableNfcAntenna", "null", "val", "ReaderCallback", "null", "val", "CreateNdefMessageCallback", "null", "val", "OnNdefPushCompleteCallback", "null", "val", "NfcEvent", "null", "val", "ACTION_TAG_DISCOVERED", "null", "val", "ACTION_TECH_DISCOVERED", "null", "val", "ACTION_NDEF_DISCOVERED", "null", "val", "ACTION_TRANSACTION_DETECTED", "null", "val", "ACTION_ADAPTER_STATE_CHANGED", "null", "val", "EXTRA_TAG", "null", "val", "EXTRA_NDEF_MESSAGES", "null", "val", "FLAG_READER_NFC_A", "null", "val", "FLAG_READER_NFC_B", "null", "val", "FLAG_READER_NFC_F", "null", "val", "FLAG_READER_NFC_V", "null", "val", "FLAG_READER_NFC_BARCODE", "null", "val", "FLAG_READER_SKIP_NDEF_CHECK", "null", "val", "FLAG_READER_NO_PLATFORM_SOUNDS", "null", "val", "TNF_EMPTY", "null", "val", "TNF_WELL_KNOWN", "null", "val", "TNF_MIME_MEDIA", "null", "val", "TNF_ABSOLUTE_URI", "null", "val", "TNF_EXTERNAL_TYPE", "null", "val", "TNF_UNKNOWN", "null", "val", "TNF_UNCHANGED", "null", "val", "RTD_TEXT", "null", "val", "RTD_URI", "null", "val", "RTD_SMART_POSTER", "null", "val", "RTD_HANDOVER_REQUEST", "null", "val", "RTD_HANDOVER_SELECT", "null", "val", "createUri", "null", "val", "createMime", "null", "val", "createExternal", "null", "val", "createApplicationRecord", "null", "val", "createTextRecord", "null", "val", "NdefFormatable", "null", "val", "NfcBarcode", "null", "val", "TagTechnology", "null", "val", "getTechList", "null", "val", "TYPE_CLASSIC", "null", "val", "TYPE_PLUS", "null", "val", "KEY_MIFARE_APPLICATION_DIRECTORY", "null", "val", "KEY_NFC_FORUM", "null", "val", "authenticateSectorWithKeyA", "null", "val", "authenticateSectorWithKeyB", "null", "val", "readBlock", "null", "val", "writeBlock", "null", "val", "getSectorCount", "null", "val", "sectorToBlock", "null", "val", "getHiLayerResponse", "null", "val", "getHistoricalBytes", "null", "val", "getMaxTransceiveLength", "null", "val", "transceive", "null", "val", "getAtqa", "null", "val", "getCachedNdefMessage", "null", "val", "UwbRangingCallbacks", "null", "val", "rangingResults", "null", "val", "uwbChannels", "null", "val", "minRangingInterval", "null", "val", "isDistanceSupported", "null", "val", "isAzimuthalAngleSupported", "null", "val", "isElevationAngleSupported", "null", "val", "CONFIG_UNICAST_DS_TWR_NO_AOA", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: NfcAdapter = null; val a1: NdefMessage = null; val a2: NdefRecord = null; val a3: Tag = null; val a4: IsoDep = null; val a5: MifareClassic = null; val a6: MifareUltralight = null; val a7: NfcA = null; val a8: NfcB = null; val a9: NfcF = null; val a10: NfcV = null; val a11: UwbManager = null; val a12: RangingSession = null; val a13: RangingParameters = null; val a14: RangingPosition = null; val a15: HostApduService = null; val a16: CardEmulation = null; val a17: FEATURE_NFC = null; val a18: enableReaderMode = null; val a19: disableReaderMode = null; val a20: enableForegroundDispatch = null; val a21: disableForegroundDispatch = null; val a22: setNdefPushMessage = null; val a23: setNdefPushMessageCallback = null; val a24: isNdefPushEnabled = null; val a25: NfcAntennaInfo = null; val a26: AvailableNfcAntenna = null; val a27: ReaderCallback = null; val a28: CreateNdefMessageCallback = null; val a29: OnNdefPushCompleteCallback = null; val a30: NfcEvent = null; val a31: ACTION_TAG_DISCOVERED = null; val a32: ACTION_TECH_DISCOVERED = null; val a33: ACTION_NDEF_DISCOVERED = null; val a34: ACTION_TRANSACTION_DETECTED = null; val a35: ACTION_ADAPTER_STATE_CHANGED = null; val a36: EXTRA_TAG = null; val a37: EXTRA_NDEF_MESSAGES = null; val a38: FLAG_READER_NFC_A = null; val a39: FLAG_READER_NFC_B = null; val a40: FLAG_READER_NFC_F = null; val a41: FLAG_READER_NFC_V = null; val a42: FLAG_READER_NFC_BARCODE = null; val a43: FLAG_READER_SKIP_NDEF_CHECK = null; val a44: FLAG_READER_NO_PLATFORM_SOUNDS = null; val a45: TNF_EMPTY = null; val a46: TNF_WELL_KNOWN = null; val a47: TNF_MIME_MEDIA = null; val a48: TNF_ABSOLUTE_URI = null; val a49: TNF_EXTERNAL_TYPE = null; val a50: TNF_UNKNOWN = null; val a51: TNF_UNCHANGED = null; val a52: RTD_TEXT = null; val a53: RTD_URI = null; val a54: RTD_SMART_POSTER = null; val a55: RTD_HANDOVER_REQUEST = null; val a56: RTD_HANDOVER_SELECT = null; val a57: createUri = null; val a58: createMime = null; val a59: createExternal = null; val a60: createApplicationRecord = null; val a61: createTextRecord = null; val a62: NdefFormatable = null; val a63: NfcBarcode = null; val a64: TagTechnology = null; val a65: getTechList = null; val a66: TYPE_CLASSIC = null; val a67: TYPE_PLUS = null; val a68: KEY_MIFARE_APPLICATION_DIRECTORY = null; val a69: KEY_NFC_FORUM = null; val a70: authenticateSectorWithKeyA = null; val a71: authenticateSectorWithKeyB = null; val a72: readBlock = null; val a73: writeBlock = null; val a74: getSectorCount = null; val a75: sectorToBlock = null; val a76: getHiLayerResponse = null; val a77: getHistoricalBytes = null; val a78: getMaxTransceiveLength = null; val a79: transceive = null; val a80: getAtqa = null; val a81: getCachedNdefMessage = null; val a82: UwbRangingCallbacks = null; val a83: rangingResults = null; val a84: uwbChannels = null; val a85: minRangingInterval = null; val a86: isDistanceSupported = null; val a87: isAzimuthalAngleSupported = null; val a88: isElevationAngleSupported = null; val a89: CONFIG_UNICAST_DS_TWR_NO_AOA = null; val a90: nfc = null; val a91: uwb = null; val a92: ndef = null; val a93: android = null; val a94: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: NfcAdapter = null; val a1: NdefMessage = null; val a2: NdefRecord = null; val a3: Tag = null; val a4: IsoDep = null; val a5: MifareClassic = null; val a6: MifareUltralight = null; val a7: NfcA = null; val a8: NfcB = null; val a9: NfcF = null; val a10: NfcV = null; val a11: UwbManager = null; val a12: RangingSession = null; val a13: RangingParameters = null; val a14: RangingPosition = null; val a15: HostApduService = null; val a16: CardEmulation = null; val a17: FEATURE_NFC = null; val a18: enableReaderMode = null; val a19: disableReaderMode = null; val a20: enableForegroundDispatch = null; val a21: disableForegroundDispatch = null; val a22: setNdefPushMessage = null; val a23: setNdefPushMessageCallback = null; val a24: isNdefPushEnabled = null; val a25: NfcAntennaInfo = null; val a26: AvailableNfcAntenna = null; val a27: ReaderCallback = null; val a28: CreateNdefMessageCallback = null; val a29: OnNdefPushCompleteCallback = null; val a30: NfcEvent = null; val a31: ACTION_TAG_DISCOVERED = null; val a32: ACTION_TECH_DISCOVERED = null; val a33: ACTION_NDEF_DISCOVERED = null; val a34: ACTION_TRANSACTION_DETECTED = null; val a35: ACTION_ADAPTER_STATE_CHANGED = null; val a36: EXTRA_TAG = null; val a37: EXTRA_NDEF_MESSAGES = null; val a38: FLAG_READER_NFC_A = null; val a39: FLAG_READER_NFC_B = null; val a40: FLAG_READER_NFC_F = null; val a41: FLAG_READER_NFC_V = null; val a42: FLAG_READER_NFC_BARCODE = null; val a43: FLAG_READER_SKIP_NDEF_CHECK = null; val a44: FLAG_READER_NO_PLATFORM_SOUNDS = null; val a45: TNF_EMPTY = null; val a46: TNF_WELL_KNOWN = null; val a47: TNF_MIME_MEDIA = null; val a48: TNF_ABSOLUTE_URI = null; val a49: TNF_EXTERNAL_TYPE = null; val a50: TNF_UNKNOWN = null; val a51: TNF_UNCHANGED = null; val a52: RTD_TEXT = null; val a53: RTD_URI = null; val a54: RTD_SMART_POSTER = null; val a55: RTD_HANDOVER_REQUEST = null; val a56: RTD_HANDOVER_SELECT = null; val a57: createUri = null; val a58: createMime = null; val a59: createExternal = null; val a60: createApplicationRecord = null; val a61: createTextRecord = null; val a62: NdefFormatable = null; val a63: NfcBarcode = null; val a64: TagTechnology = null; val a65: getTechList = null; val a66: TYPE_CLASSIC = null; val a67: TYPE_PLUS = null; val a68: KEY_MIFARE_APPLICATION_DIRECTORY = null; val a69: KEY_NFC_FORUM = null; val a70: authenticateSectorWithKeyA = null; val a71: authenticateSectorWithKeyB = null; val a72: readBlock = null; val a73: writeBlock = null; val a74: getSectorCount = null; val a75: sectorToBlock = null; val a76: getHiLayerResponse = null; val a77: getHistoricalBytes = null; val a78: getMaxTransceiveLength = null; val a79: transceive = null; val a80: getAtqa = null; val a81: getCachedNdefMessage = null; val a82: UwbRangingCallbacks = null; val a83: rangingResults = null; val a84: uwbChannels = null; val a85: minRangingInterval = null; val a86: isDistanceSupported = null; val a87: isAzimuthalAngleSupported = null; val a88: isElevationAngleSupported = null; val a89: CONFIG_UNICAST_DS_TWR_NO_AOA = null; val a90: nfc = null; val a91: uwb = null; val a92: ndef = null; val a93: android = null; val a94: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "PENDING", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: nfc = null; val a1: uwb = null; val a2: ndef = null; val a3: tag = null; val a4: aid = null; val a5: apdu = null; val a6: mifare = null; val a7: antenna = null; val a8: ranging = null; val a9: proximity = null; val a10: OK = null; val a11: ERROR = null; val a12: PENDING = null; val a13: ACTIVE = null; val a14: android = null; val a15: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: nfc = null; val a1: uwb = null; val a2: ndef = null; val a3: tag = null; val a4: aid = null; val a5: apdu = null; val a6: mifare = null; val a7: antenna = null; val a8: ranging = null; val a9: proximity = null; val a10: OK = null; val a11: ERROR = null; val a12: PENDING = null; val a13: ACTIVE = null; val a14: android = null; val a15: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun nfcdeep434JsSwiftGroovyObjc() {
        // v0.1.434 nfcdeep audit: JS enableReaderMode stays plain and NDEFReader and window dye as before, Swift NFCNDEFReaderSession dyes as before, Groovy enableReaderMode dyes, ObjC NFCNDEFReaderSession dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "NDEFReader", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = enableReaderMode; const a1 = NDEFReader; const a2 = window; const a3 = navigator; const a4 = nfc; const a5 = uwb; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = enableReaderMode; const a1 = NDEFReader; const a2 = window; const a3 = navigator; const a4 = nfc; const a5 = uwb; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "NDEFReader", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = enableReaderMode; const a1 = NDEFReader; const a2 = window; const a3 = navigator; const a4 = nfc; const a5 = uwb; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = enableReaderMode; const a1 = NDEFReader; const a2 = window; const a3 = navigator; const a4 = nfc; const a5 = uwb; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "NDEFReader", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: enableReaderMode = x; let a1: NDEFReader = x; let a2: window = x; let a3: navigator = x; let a4: nfc = x; let a5: uwb = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: enableReaderMode = x; let a1: NDEFReader = x; let a2: window = x; let a3: navigator = x; let a4: nfc = x; let a5: uwb = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "NDEFReader", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: enableReaderMode = x; let a1: NDEFReader = x; let a2: window = x; let a3: navigator = x; let a4: nfc = x; let a5: uwb = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: enableReaderMode = x; let a1: NDEFReader = x; let a2: window = x; let a3: navigator = x; let a4: nfc = x; let a5: uwb = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "NFCNDEFReaderSession", "var", "NFCTagReaderSession", "var", "var", "var", "let", "true"),
            keywords("var a0: NFCNDEFReaderSession = x; var a1: NFCTagReaderSession = x; var a2: enableReaderMode = x; var a3: foundation = x; var a4: nfc = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: NFCNDEFReaderSession = x; var a1: NFCTagReaderSession = x; var a2: enableReaderMode = x; var a3: foundation = x; var a4: nfc = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "NFCNDEFReaderSession", "var", "NFCTagReaderSession", "var", "var", "var", "let", "true"),
            keywords("var a0: NFCNDEFReaderSession = x; var a1: NFCTagReaderSession = x; var a2: enableReaderMode = x; var a3: foundation = x; var a4: nfc = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: NFCNDEFReaderSession = x; var a1: NFCTagReaderSession = x; var a2: enableReaderMode = x; var a3: foundation = x; var a4: nfc = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("NfcAdapter", "null", "NdefMessage", "null", "NdefRecord", "null", "Tag", "null", "IsoDep", "null", "MifareClassic", "null", "MifareUltralight", "null", "NfcA", "null", "NfcB", "null", "NfcF", "null", "NfcV", "null", "UwbManager", "null", "RangingSession", "null", "RangingParameters", "null", "RangingPosition", "null", "HostApduService", "null", "CardEmulation", "null", "FEATURE_NFC", "null", "enableReaderMode", "null", "disableReaderMode", "null", "enableForegroundDispatch", "null", "disableForegroundDispatch", "null", "setNdefPushMessage", "null", "setNdefPushMessageCallback", "null", "isNdefPushEnabled", "null", "NfcAntennaInfo", "null", "AvailableNfcAntenna", "null", "ReaderCallback", "null", "CreateNdefMessageCallback", "null", "OnNdefPushCompleteCallback", "null", "NfcEvent", "null", "ACTION_TAG_DISCOVERED", "null", "ACTION_TECH_DISCOVERED", "null", "ACTION_NDEF_DISCOVERED", "null", "ACTION_TRANSACTION_DETECTED", "null", "ACTION_ADAPTER_STATE_CHANGED", "null", "EXTRA_TAG", "null", "EXTRA_NDEF_MESSAGES", "null", "FLAG_READER_NFC_A", "null", "FLAG_READER_NFC_B", "null", "FLAG_READER_NFC_F", "null", "FLAG_READER_NFC_V", "null", "FLAG_READER_NFC_BARCODE", "null", "FLAG_READER_SKIP_NDEF_CHECK", "null", "FLAG_READER_NO_PLATFORM_SOUNDS", "null", "TNF_EMPTY", "null", "TNF_WELL_KNOWN", "null", "TNF_MIME_MEDIA", "null", "TNF_ABSOLUTE_URI", "null", "TNF_EXTERNAL_TYPE", "null", "TNF_UNKNOWN", "null", "TNF_UNCHANGED", "null", "RTD_TEXT", "null", "RTD_URI", "null", "RTD_SMART_POSTER", "null", "RTD_HANDOVER_REQUEST", "null", "RTD_HANDOVER_SELECT", "null", "createUri", "null", "createMime", "null", "createExternal", "null", "createApplicationRecord", "null", "createTextRecord", "null", "NdefFormatable", "null", "NfcBarcode", "null", "TagTechnology", "null", "getTechList", "null", "TYPE_CLASSIC", "null", "TYPE_PLUS", "null", "KEY_MIFARE_APPLICATION_DIRECTORY", "null", "KEY_NFC_FORUM", "null", "authenticateSectorWithKeyA", "null", "authenticateSectorWithKeyB", "null", "readBlock", "null", "writeBlock", "null", "getSectorCount", "null", "sectorToBlock", "null", "getHiLayerResponse", "null", "getHistoricalBytes", "null", "getMaxTransceiveLength", "null", "transceive", "null", "getAtqa", "null", "getCachedNdefMessage", "null", "UwbRangingCallbacks", "null", "rangingResults", "null", "uwbChannels", "null", "minRangingInterval", "null", "isDistanceSupported", "null", "isAzimuthalAngleSupported", "null", "isElevationAngleSupported", "null", "CONFIG_UNICAST_DS_TWR_NO_AOA", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("NfcAdapter a0 = null; NdefMessage a1 = null; NdefRecord a2 = null; Tag a3 = null; IsoDep a4 = null; MifareClassic a5 = null; MifareUltralight a6 = null; NfcA a7 = null; NfcB a8 = null; NfcF a9 = null; NfcV a10 = null; UwbManager a11 = null; RangingSession a12 = null; RangingParameters a13 = null; RangingPosition a14 = null; HostApduService a15 = null; CardEmulation a16 = null; FEATURE_NFC a17 = null; enableReaderMode a18 = null; disableReaderMode a19 = null; enableForegroundDispatch a20 = null; disableForegroundDispatch a21 = null; setNdefPushMessage a22 = null; setNdefPushMessageCallback a23 = null; isNdefPushEnabled a24 = null; NfcAntennaInfo a25 = null; AvailableNfcAntenna a26 = null; ReaderCallback a27 = null; CreateNdefMessageCallback a28 = null; OnNdefPushCompleteCallback a29 = null; NfcEvent a30 = null; ACTION_TAG_DISCOVERED a31 = null; ACTION_TECH_DISCOVERED a32 = null; ACTION_NDEF_DISCOVERED a33 = null; ACTION_TRANSACTION_DETECTED a34 = null; ACTION_ADAPTER_STATE_CHANGED a35 = null; EXTRA_TAG a36 = null; EXTRA_NDEF_MESSAGES a37 = null; FLAG_READER_NFC_A a38 = null; FLAG_READER_NFC_B a39 = null; FLAG_READER_NFC_F a40 = null; FLAG_READER_NFC_V a41 = null; FLAG_READER_NFC_BARCODE a42 = null; FLAG_READER_SKIP_NDEF_CHECK a43 = null; FLAG_READER_NO_PLATFORM_SOUNDS a44 = null; TNF_EMPTY a45 = null; TNF_WELL_KNOWN a46 = null; TNF_MIME_MEDIA a47 = null; TNF_ABSOLUTE_URI a48 = null; TNF_EXTERNAL_TYPE a49 = null; TNF_UNKNOWN a50 = null; TNF_UNCHANGED a51 = null; RTD_TEXT a52 = null; RTD_URI a53 = null; RTD_SMART_POSTER a54 = null; RTD_HANDOVER_REQUEST a55 = null; RTD_HANDOVER_SELECT a56 = null; createUri a57 = null; createMime a58 = null; createExternal a59 = null; createApplicationRecord a60 = null; createTextRecord a61 = null; NdefFormatable a62 = null; NfcBarcode a63 = null; TagTechnology a64 = null; getTechList a65 = null; TYPE_CLASSIC a66 = null; TYPE_PLUS a67 = null; KEY_MIFARE_APPLICATION_DIRECTORY a68 = null; KEY_NFC_FORUM a69 = null; authenticateSectorWithKeyA a70 = null; authenticateSectorWithKeyB a71 = null; readBlock a72 = null; writeBlock a73 = null; getSectorCount a74 = null; sectorToBlock a75 = null; getHiLayerResponse a76 = null; getHistoricalBytes a77 = null; getMaxTransceiveLength a78 = null; transceive a79 = null; getAtqa a80 = null; getCachedNdefMessage a81 = null; UwbRangingCallbacks a82 = null; rangingResults a83 = null; uwbChannels a84 = null; minRangingInterval a85 = null; isDistanceSupported a86 = null; isAzimuthalAngleSupported a87 = null; isElevationAngleSupported a88 = null; CONFIG_UNICAST_DS_TWR_NO_AOA a89 = null; nfc a90 = null; uwb a91 = null; ndef a92 = null; android a93 = null; androidx a94 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("NfcAdapter a0 = null; NdefMessage a1 = null; NdefRecord a2 = null; Tag a3 = null; IsoDep a4 = null; MifareClassic a5 = null; MifareUltralight a6 = null; NfcA a7 = null; NfcB a8 = null; NfcF a9 = null; NfcV a10 = null; UwbManager a11 = null; RangingSession a12 = null; RangingParameters a13 = null; RangingPosition a14 = null; HostApduService a15 = null; CardEmulation a16 = null; FEATURE_NFC a17 = null; enableReaderMode a18 = null; disableReaderMode a19 = null; enableForegroundDispatch a20 = null; disableForegroundDispatch a21 = null; setNdefPushMessage a22 = null; setNdefPushMessageCallback a23 = null; isNdefPushEnabled a24 = null; NfcAntennaInfo a25 = null; AvailableNfcAntenna a26 = null; ReaderCallback a27 = null; CreateNdefMessageCallback a28 = null; OnNdefPushCompleteCallback a29 = null; NfcEvent a30 = null; ACTION_TAG_DISCOVERED a31 = null; ACTION_TECH_DISCOVERED a32 = null; ACTION_NDEF_DISCOVERED a33 = null; ACTION_TRANSACTION_DETECTED a34 = null; ACTION_ADAPTER_STATE_CHANGED a35 = null; EXTRA_TAG a36 = null; EXTRA_NDEF_MESSAGES a37 = null; FLAG_READER_NFC_A a38 = null; FLAG_READER_NFC_B a39 = null; FLAG_READER_NFC_F a40 = null; FLAG_READER_NFC_V a41 = null; FLAG_READER_NFC_BARCODE a42 = null; FLAG_READER_SKIP_NDEF_CHECK a43 = null; FLAG_READER_NO_PLATFORM_SOUNDS a44 = null; TNF_EMPTY a45 = null; TNF_WELL_KNOWN a46 = null; TNF_MIME_MEDIA a47 = null; TNF_ABSOLUTE_URI a48 = null; TNF_EXTERNAL_TYPE a49 = null; TNF_UNKNOWN a50 = null; TNF_UNCHANGED a51 = null; RTD_TEXT a52 = null; RTD_URI a53 = null; RTD_SMART_POSTER a54 = null; RTD_HANDOVER_REQUEST a55 = null; RTD_HANDOVER_SELECT a56 = null; createUri a57 = null; createMime a58 = null; createExternal a59 = null; createApplicationRecord a60 = null; createTextRecord a61 = null; NdefFormatable a62 = null; NfcBarcode a63 = null; TagTechnology a64 = null; getTechList a65 = null; TYPE_CLASSIC a66 = null; TYPE_PLUS a67 = null; KEY_MIFARE_APPLICATION_DIRECTORY a68 = null; KEY_NFC_FORUM a69 = null; authenticateSectorWithKeyA a70 = null; authenticateSectorWithKeyB a71 = null; readBlock a72 = null; writeBlock a73 = null; getSectorCount a74 = null; sectorToBlock a75 = null; getHiLayerResponse a76 = null; getHistoricalBytes a77 = null; getMaxTransceiveLength a78 = null; transceive a79 = null; getAtqa a80 = null; getCachedNdefMessage a81 = null; UwbRangingCallbacks a82 = null; rangingResults a83 = null; uwbChannels a84 = null; minRangingInterval a85 = null; isDistanceSupported a86 = null; isAzimuthalAngleSupported a87 = null; isElevationAngleSupported a88 = null; CONFIG_UNICAST_DS_TWR_NO_AOA a89 = null; nfc a90 = null; uwb a91 = null; ndef a92 = null; android a93 = null; androidx a94 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "def", "true"),
            keywords("nfc a0 = null; uwb a1 = null; ndef a2 = null; tag a3 = null; aid a4 = null; apdu a5 = null; mifare a6 = null; antenna a7 = null; ranging a8 = null; proximity a9 = null; OK a10 = null; ERROR a11 = null; PENDING a12 = null; ACTIVE a13 = null; android a14 = null; androidx a15 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("nfc a0 = null; uwb a1 = null; ndef a2 = null; tag a3 = null; aid a4 = null; apdu a5 = null; mifare a6 = null; antenna a7 = null; ranging a8 = null; proximity a9 = null; OK a10 = null; ERROR a11 = null; PENDING a12 = null; ACTIVE a13 = null; android a14 = null; androidx a15 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("NFCNDEFReaderSession", "nil", "NFCTagReaderSession", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NFCNDEFReaderSession *a0 = nil; NFCTagReaderSession *a1 = nil; enableReaderMode *a2 = nil; foundation *a3 = nil; nfc *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NFCNDEFReaderSession *a0 = nil; NFCTagReaderSession *a1 = nil; enableReaderMode *a2 = nil; foundation *a3 = nil; nfc *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("NFCNDEFReaderSession", "nil", "NFCTagReaderSession", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NFCNDEFReaderSession *a0 = nil; NFCTagReaderSession *a1 = nil; enableReaderMode *a2 = nil; foundation *a3 = nil; nfc *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NFCNDEFReaderSession *a0 = nil; NFCTagReaderSession *a1 = nil; enableReaderMode *a2 = nil; foundation *a3 = nil; nfc *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun nfcdeep434DartCsHtmlPythonConfirm() {
        // v0.1.434 nfcdeep audit: Dart NfcManager dyes as before and enableReaderMode stays plain, C# ProximityDevice dyes as before; HTML data-nfc dyes as before, Python enableReaderMode stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "NfcManager", "var", "NdefMessage", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: NfcManager = x; var a1: NdefMessage = x; var a2: enableReaderMode = x; var a3: flutter = x; var a4: dart = x; var a5: nfc = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: NfcManager = x; var a1: NdefMessage = x; var a2: enableReaderMode = x; var a3: flutter = x; var a4: dart = x; var a5: nfc = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "NfcManager", "var", "NdefMessage", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: NfcManager = x; var a1: NdefMessage = x; var a2: enableReaderMode = x; var a3: flutter = x; var a4: dart = x; var a5: nfc = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: NfcManager = x; var a1: NdefMessage = x; var a2: enableReaderMode = x; var a3: flutter = x; var a4: dart = x; var a5: nfc = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("ProximityDevice", "null", "PeerFinder", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("ProximityDevice a0 = null; PeerFinder a1 = null; enableReaderMode a2 = null; windows a3 = null; system a4 = null; nfc a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ProximityDevice a0 = null; PeerFinder a1 = null; enableReaderMode a2 = null; windows a3 = null; system a4 = null; nfc a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("ProximityDevice", "null", "PeerFinder", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("ProximityDevice a0 = null; PeerFinder a1 = null; enableReaderMode a2 = null; windows a3 = null; system a4 = null; nfc a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ProximityDevice a0 = null; PeerFinder a1 = null; enableReaderMode a2 = null; windows a3 = null; system a4 = null; nfc a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-nfc", "nfc", "</div", "<script", "</script"),
            keywords("<div data-nfc=\"secret\" nfc=\"x\"></div><script>const a = nfc;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-nfc=\"secret\" nfc=\"x\"></div><script>const a = nfc;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-nfc", "nfc", "</div", "<script", "</script"),
            keywords("<div data-nfc=\"secret\" nfc=\"x\"></div><script>const a = nfc;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-nfc=\"secret\" nfc=\"x\"></div><script>const a = nfc;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = enableReaderMode\nb = nfc\nc = uwb\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = enableReaderMode\nb = nfc\nc = uwb\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = enableReaderMode\nb = nfc\nc = uwb\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = enableReaderMode\nb = nfc\nc = uwb\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: NfcDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: NfcDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 434\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 434\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 434\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 434\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = NfcDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = NfcDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 434; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 434; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 434\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 434\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 434\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 434\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 434; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 434; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 434; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 434; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: NfcDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: NfcDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 434\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 434\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 434\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 434\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = NfcDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = NfcDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 434; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 434; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 434\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 434\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 434\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 434\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 434; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 434; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 434; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 434; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("NfcDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("NfcDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("NfcDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("NfcDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
