package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageLeAudioTest: LE Audio audit tests
 * in v0.1.419 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageLeAudioTest {

    @Test
    fun leaudio419KotlinJavaScala() {
        // v0.1.419 LE Audio audit: Kotlin BluetoothLeAudio and LE_AUDIO, Java getConnectedDevices, Scala BluetoothLeAudio, BluetoothAdapter dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "BluetoothAdapter", "val", "BluetoothManager", "val", "AudioManager", "val", "AudioDeviceInfo", "val", "registerCallback", "val", "unregisterCallback", "val", "startRecording", "val", "BluetoothLeAudio", "val", "BluetoothLeAudioCodecConfig", "val", "BluetoothLeAudioCodecStatus", "val", "BluetoothLeBroadcast", "val", "BluetoothLeBroadcastAssistant", "val", "BluetoothLeBroadcastMetadata", "val", "BluetoothLeBroadcastReceiveState", "val", "BluetoothLeBroadcastSettings", "val", "BluetoothLeBroadcastSubgroup", "val", "BluetoothLeBroadcastSubgroupSettings", "val", "isLeAudioSupported", "val", "isLeAudioBroadcastSourceSupported", "val", "isLeAudioBroadcastAssistantSupported", "val", "getConnectedDevices", "val", "getDevicesMatchingConnectionStates", "val", "getConnectionState", "val", "setConnectionPolicy", "val", "getConnectionPolicy", "val", "CONNECTION_POLICY_ALLOWED", "val", "CONNECTION_POLICY_FORBIDDEN", "val", "CONNECTION_POLICY_UNKNOWN", "val", "LE_AUDIO", "val", "LE_AUDIO_BROADCAST", "val", "LE_AUDIO_BROADCAST_ASSISTANT", "val", "FEATURE_BLUETOOTH_LE", "val", "getCodecType", "val", "getCodecPriority", "val", "getSampleRate", "val", "getBitsPerSample", "val", "getChannelCount", "val", "getFrameDuration", "val", "getOctetsPerFrame", "val", "CODEC_TYPE_LC3", "val", "CODEC_PRIORITY_DISABLED", "val", "CODEC_PRIORITY_DEFAULT", "val", "CODEC_PRIORITY_HIGHEST", "val", "SAMPLE_RATE_16000", "val", "SAMPLE_RATE_24000", "val", "SAMPLE_RATE_48000", "val", "BITS_PER_SAMPLE_16", "val", "BITS_PER_SAMPLE_24", "val", "CHANNEL_COUNT_1", "val", "CHANNEL_COUNT_2", "val", "FRAME_DURATION_7500", "val", "FRAME_DURATION_10000", "val", "getInputCodecConfig", "val", "getOutputCodecConfig", "val", "getCodecsLocalCapabilities", "val", "getCodecsSelectableCapabilities", "val", "onCodecConfigChanged", "val", "onGroupStatusChanged", "val", "onGroupNodeAdded", "val", "onGroupNodeRemoved", "val", "startBroadcast", "val", "stopBroadcast", "val", "updateBroadcast", "val", "getAllBroadcastMetadata", "val", "onBroadcastStarted", "val", "onBroadcastStopped", "val", "onBroadcastUpdated", "val", "onBroadcastMetadataChanged", "val", "onPlaybackStarted", "val", "onPlaybackStopped", "val", "addSource", "val", "removeSource", "val", "modifySource", "val", "getAllSources", "val", "onSearchStarted", "val", "onSearchStopped", "val", "onSourceFound", "val", "onSourceLost", "val", "onSourceAdded", "val", "onSourceModified", "val", "onSourceRemoved", "val", "onReceiveStateChanged", "val", "getBroadcastId", "val", "getSourceDevice", "val", "getBroadcastName", "val", "getBroadcastCode", "val", "getPublicBroadcastMetadata", "val", "getSubgroups", "val", "getPaSyncInterval", "val", "getPresentationDelayMicros", "val", "getSourceId", "val", "getPaSyncState", "val", "getBigSyncState", "val", "getBisSyncState", "val", "isPublicBroadcast", "val", "getSubgroupSettings", "val", "getContentMetadata", "val", "getCodecSpecificConfig", "val", "getBisIndexes", "val", "TYPE_BLE_HEADSET", "val", "TYPE_BLE_SPEAKER", "val", "TYPE_BLE_BROADCAST", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: BluetoothAdapter = x; val a1: BluetoothManager = x; val a2: AudioManager = x; val a3: AudioDeviceInfo = x; val a4: registerCallback = x; val a5: unregisterCallback = x; val a6: startRecording = x; val a7: BluetoothLeAudio = x; val a8: BluetoothLeAudioCodecConfig = x; val a9: BluetoothLeAudioCodecStatus = x; val a10: BluetoothLeBroadcast = x; val a11: BluetoothLeBroadcastAssistant = x; val a12: BluetoothLeBroadcastMetadata = x; val a13: BluetoothLeBroadcastReceiveState = x; val a14: BluetoothLeBroadcastSettings = x; val a15: BluetoothLeBroadcastSubgroup = x; val a16: BluetoothLeBroadcastSubgroupSettings = x; val a17: isLeAudioSupported = x; val a18: isLeAudioBroadcastSourceSupported = x; val a19: isLeAudioBroadcastAssistantSupported = x; val a20: getConnectedDevices = x; val a21: getDevicesMatchingConnectionStates = x; val a22: getConnectionState = x; val a23: setConnectionPolicy = x; val a24: getConnectionPolicy = x; val a25: CONNECTION_POLICY_ALLOWED = x; val a26: CONNECTION_POLICY_FORBIDDEN = x; val a27: CONNECTION_POLICY_UNKNOWN = x; val a28: LE_AUDIO = x; val a29: LE_AUDIO_BROADCAST = x; val a30: LE_AUDIO_BROADCAST_ASSISTANT = x; val a31: FEATURE_BLUETOOTH_LE = x; val a32: getCodecType = x; val a33: getCodecPriority = x; val a34: getSampleRate = x; val a35: getBitsPerSample = x; val a36: getChannelCount = x; val a37: getFrameDuration = x; val a38: getOctetsPerFrame = x; val a39: CODEC_TYPE_LC3 = x; val a40: CODEC_PRIORITY_DISABLED = x; val a41: CODEC_PRIORITY_DEFAULT = x; val a42: CODEC_PRIORITY_HIGHEST = x; val a43: SAMPLE_RATE_16000 = x; val a44: SAMPLE_RATE_24000 = x; val a45: SAMPLE_RATE_48000 = x; val a46: BITS_PER_SAMPLE_16 = x; val a47: BITS_PER_SAMPLE_24 = x; val a48: CHANNEL_COUNT_1 = x; val a49: CHANNEL_COUNT_2 = x; val a50: FRAME_DURATION_7500 = x; val a51: FRAME_DURATION_10000 = x; val a52: getInputCodecConfig = x; val a53: getOutputCodecConfig = x; val a54: getCodecsLocalCapabilities = x; val a55: getCodecsSelectableCapabilities = x; val a56: onCodecConfigChanged = x; val a57: onGroupStatusChanged = x; val a58: onGroupNodeAdded = x; val a59: onGroupNodeRemoved = x; val a60: startBroadcast = x; val a61: stopBroadcast = x; val a62: updateBroadcast = x; val a63: getAllBroadcastMetadata = x; val a64: onBroadcastStarted = x; val a65: onBroadcastStopped = x; val a66: onBroadcastUpdated = x; val a67: onBroadcastMetadataChanged = x; val a68: onPlaybackStarted = x; val a69: onPlaybackStopped = x; val a70: addSource = x; val a71: removeSource = x; val a72: modifySource = x; val a73: getAllSources = x; val a74: onSearchStarted = x; val a75: onSearchStopped = x; val a76: onSourceFound = x; val a77: onSourceLost = x; val a78: onSourceAdded = x; val a79: onSourceModified = x; val a80: onSourceRemoved = x; val a81: onReceiveStateChanged = x; val a82: getBroadcastId = x; val a83: getSourceDevice = x; val a84: getBroadcastName = x; val a85: getBroadcastCode = x; val a86: getPublicBroadcastMetadata = x; val a87: getSubgroups = x; val a88: getPaSyncInterval = x; val a89: getPresentationDelayMicros = x; val a90: getSourceId = x; val a91: getPaSyncState = x; val a92: getBigSyncState = x; val a93: getBisSyncState = x; val a94: isPublicBroadcast = x; val a95: getSubgroupSettings = x; val a96: getContentMetadata = x; val a97: getCodecSpecificConfig = x; val a98: getBisIndexes = x; val a99: TYPE_BLE_HEADSET = x; val a100: TYPE_BLE_SPEAKER = x; val a101: TYPE_BLE_BROADCAST = x; val a102: audio = x; val a103: broadcast = x; val a104: source = x; val a105: sink = x; val a106: leAudio = x; val a107: auracast = x; val a108: android = x; val a109: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BluetoothAdapter = x; val a1: BluetoothManager = x; val a2: AudioManager = x; val a3: AudioDeviceInfo = x; val a4: registerCallback = x; val a5: unregisterCallback = x; val a6: startRecording = x; val a7: BluetoothLeAudio = x; val a8: BluetoothLeAudioCodecConfig = x; val a9: BluetoothLeAudioCodecStatus = x; val a10: BluetoothLeBroadcast = x; val a11: BluetoothLeBroadcastAssistant = x; val a12: BluetoothLeBroadcastMetadata = x; val a13: BluetoothLeBroadcastReceiveState = x; val a14: BluetoothLeBroadcastSettings = x; val a15: BluetoothLeBroadcastSubgroup = x; val a16: BluetoothLeBroadcastSubgroupSettings = x; val a17: isLeAudioSupported = x; val a18: isLeAudioBroadcastSourceSupported = x; val a19: isLeAudioBroadcastAssistantSupported = x; val a20: getConnectedDevices = x; val a21: getDevicesMatchingConnectionStates = x; val a22: getConnectionState = x; val a23: setConnectionPolicy = x; val a24: getConnectionPolicy = x; val a25: CONNECTION_POLICY_ALLOWED = x; val a26: CONNECTION_POLICY_FORBIDDEN = x; val a27: CONNECTION_POLICY_UNKNOWN = x; val a28: LE_AUDIO = x; val a29: LE_AUDIO_BROADCAST = x; val a30: LE_AUDIO_BROADCAST_ASSISTANT = x; val a31: FEATURE_BLUETOOTH_LE = x; val a32: getCodecType = x; val a33: getCodecPriority = x; val a34: getSampleRate = x; val a35: getBitsPerSample = x; val a36: getChannelCount = x; val a37: getFrameDuration = x; val a38: getOctetsPerFrame = x; val a39: CODEC_TYPE_LC3 = x; val a40: CODEC_PRIORITY_DISABLED = x; val a41: CODEC_PRIORITY_DEFAULT = x; val a42: CODEC_PRIORITY_HIGHEST = x; val a43: SAMPLE_RATE_16000 = x; val a44: SAMPLE_RATE_24000 = x; val a45: SAMPLE_RATE_48000 = x; val a46: BITS_PER_SAMPLE_16 = x; val a47: BITS_PER_SAMPLE_24 = x; val a48: CHANNEL_COUNT_1 = x; val a49: CHANNEL_COUNT_2 = x; val a50: FRAME_DURATION_7500 = x; val a51: FRAME_DURATION_10000 = x; val a52: getInputCodecConfig = x; val a53: getOutputCodecConfig = x; val a54: getCodecsLocalCapabilities = x; val a55: getCodecsSelectableCapabilities = x; val a56: onCodecConfigChanged = x; val a57: onGroupStatusChanged = x; val a58: onGroupNodeAdded = x; val a59: onGroupNodeRemoved = x; val a60: startBroadcast = x; val a61: stopBroadcast = x; val a62: updateBroadcast = x; val a63: getAllBroadcastMetadata = x; val a64: onBroadcastStarted = x; val a65: onBroadcastStopped = x; val a66: onBroadcastUpdated = x; val a67: onBroadcastMetadataChanged = x; val a68: onPlaybackStarted = x; val a69: onPlaybackStopped = x; val a70: addSource = x; val a71: removeSource = x; val a72: modifySource = x; val a73: getAllSources = x; val a74: onSearchStarted = x; val a75: onSearchStopped = x; val a76: onSourceFound = x; val a77: onSourceLost = x; val a78: onSourceAdded = x; val a79: onSourceModified = x; val a80: onSourceRemoved = x; val a81: onReceiveStateChanged = x; val a82: getBroadcastId = x; val a83: getSourceDevice = x; val a84: getBroadcastName = x; val a85: getBroadcastCode = x; val a86: getPublicBroadcastMetadata = x; val a87: getSubgroups = x; val a88: getPaSyncInterval = x; val a89: getPresentationDelayMicros = x; val a90: getSourceId = x; val a91: getPaSyncState = x; val a92: getBigSyncState = x; val a93: getBisSyncState = x; val a94: isPublicBroadcast = x; val a95: getSubgroupSettings = x; val a96: getContentMetadata = x; val a97: getCodecSpecificConfig = x; val a98: getBisIndexes = x; val a99: TYPE_BLE_HEADSET = x; val a100: TYPE_BLE_SPEAKER = x; val a101: TYPE_BLE_BROADCAST = x; val a102: audio = x; val a103: broadcast = x; val a104: source = x; val a105: sink = x; val a106: leAudio = x; val a107: auracast = x; val a108: android = x; val a109: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "isEncrypted", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: audio = x; val a1: broadcast = x; val a2: source = x; val a3: sink = x; val a4: leAudio = x; val a5: auracast = x; val a6: Auracast = x; val a7: BluetoothAudioDeviceManager = x; val a8: syncWithSource = x; val a9: broadcastCode = x; val a10: sourceId = x; val a11: FEATURE_BLUETOOTH_LE_AUDIO = x; val a12: CODEC_TYPE_OPUS = x; val a13: getPreferredQuality = x; val a14: getAudioConfigQuality = x; val a15: getSourceAddressType = x; val a16: isEncrypted = x; val a17: PA_SYNC_STATE_IDLE = x; val a18: PA_SYNC_STATE_SYNCHRONIZED = x; val a19: BIG_SYNC_STATE_IDLE = x; val a20: BIG_SYNC_STATE_SYNCHRONIZED = x; val a21: SAMPLE_RATE_8000 = x; val a22: SAMPLE_RATE_32000 = x; val a23: SAMPLE_RATE_44100 = x; val a24: BITS_PER_SAMPLE_32 = x; val a25: codec = x; val a26: subgroup = x; val a27: broadcastId = x; val a28: presentationDelay = x; val a29: android = x; val a30: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: audio = x; val a1: broadcast = x; val a2: source = x; val a3: sink = x; val a4: leAudio = x; val a5: auracast = x; val a6: Auracast = x; val a7: BluetoothAudioDeviceManager = x; val a8: syncWithSource = x; val a9: broadcastCode = x; val a10: sourceId = x; val a11: FEATURE_BLUETOOTH_LE_AUDIO = x; val a12: CODEC_TYPE_OPUS = x; val a13: getPreferredQuality = x; val a14: getAudioConfigQuality = x; val a15: getSourceAddressType = x; val a16: isEncrypted = x; val a17: PA_SYNC_STATE_IDLE = x; val a18: PA_SYNC_STATE_SYNCHRONIZED = x; val a19: BIG_SYNC_STATE_IDLE = x; val a20: BIG_SYNC_STATE_SYNCHRONIZED = x; val a21: SAMPLE_RATE_8000 = x; val a22: SAMPLE_RATE_32000 = x; val a23: SAMPLE_RATE_44100 = x; val a24: BITS_PER_SAMPLE_32 = x; val a25: codec = x; val a26: subgroup = x; val a27: broadcastId = x; val a28: presentationDelay = x; val a29: android = x; val a30: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("BluetoothAdapter", "null", "BluetoothManager", "null", "AudioManager", "null", "AudioDeviceInfo", "null", "registerCallback", "null", "unregisterCallback", "null", "startRecording", "null", "BluetoothLeAudio", "null", "BluetoothLeAudioCodecConfig", "null", "BluetoothLeAudioCodecStatus", "null", "BluetoothLeBroadcast", "null", "BluetoothLeBroadcastAssistant", "null", "BluetoothLeBroadcastMetadata", "null", "BluetoothLeBroadcastReceiveState", "null", "BluetoothLeBroadcastSettings", "null", "BluetoothLeBroadcastSubgroup", "null", "BluetoothLeBroadcastSubgroupSettings", "null", "isLeAudioSupported", "null", "isLeAudioBroadcastSourceSupported", "null", "isLeAudioBroadcastAssistantSupported", "null", "getConnectedDevices", "null", "getDevicesMatchingConnectionStates", "null", "getConnectionState", "null", "setConnectionPolicy", "null", "getConnectionPolicy", "null", "CONNECTION_POLICY_ALLOWED", "null", "CONNECTION_POLICY_FORBIDDEN", "null", "CONNECTION_POLICY_UNKNOWN", "null", "LE_AUDIO", "null", "LE_AUDIO_BROADCAST", "null", "LE_AUDIO_BROADCAST_ASSISTANT", "null", "FEATURE_BLUETOOTH_LE", "null", "getCodecType", "null", "getCodecPriority", "null", "getSampleRate", "null", "getBitsPerSample", "null", "getChannelCount", "null", "getFrameDuration", "null", "getOctetsPerFrame", "null", "CODEC_TYPE_LC3", "null", "CODEC_PRIORITY_DISABLED", "null", "CODEC_PRIORITY_DEFAULT", "null", "CODEC_PRIORITY_HIGHEST", "null", "SAMPLE_RATE_16000", "null", "SAMPLE_RATE_24000", "null", "SAMPLE_RATE_48000", "null", "BITS_PER_SAMPLE_16", "null", "BITS_PER_SAMPLE_24", "null", "CHANNEL_COUNT_1", "null", "CHANNEL_COUNT_2", "null", "FRAME_DURATION_7500", "null", "FRAME_DURATION_10000", "null", "getInputCodecConfig", "null", "getOutputCodecConfig", "null", "getCodecsLocalCapabilities", "null", "getCodecsSelectableCapabilities", "null", "onCodecConfigChanged", "null", "onGroupStatusChanged", "null", "onGroupNodeAdded", "null", "onGroupNodeRemoved", "null", "startBroadcast", "null", "stopBroadcast", "null", "updateBroadcast", "null", "getAllBroadcastMetadata", "null", "onBroadcastStarted", "null", "onBroadcastStopped", "null", "onBroadcastUpdated", "null", "onBroadcastMetadataChanged", "null", "onPlaybackStarted", "null", "onPlaybackStopped", "null", "addSource", "null", "removeSource", "null", "modifySource", "null", "getAllSources", "null", "onSearchStarted", "null", "onSearchStopped", "null", "onSourceFound", "null", "onSourceLost", "null", "onSourceAdded", "null", "onSourceModified", "null", "onSourceRemoved", "null", "onReceiveStateChanged", "null", "getBroadcastId", "null", "getSourceDevice", "null", "getBroadcastName", "null", "getBroadcastCode", "null", "getPublicBroadcastMetadata", "null", "getSubgroups", "null", "getPaSyncInterval", "null", "getPresentationDelayMicros", "null", "getSourceId", "null", "getPaSyncState", "null", "getBigSyncState", "null", "getBisSyncState", "null", "isPublicBroadcast", "null", "getSubgroupSettings", "null", "getContentMetadata", "null", "getCodecSpecificConfig", "null", "getBisIndexes", "null", "TYPE_BLE_HEADSET", "null", "TYPE_BLE_SPEAKER", "null", "TYPE_BLE_BROADCAST", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("BluetoothAdapter a0 = null; BluetoothManager a1 = null; AudioManager a2 = null; AudioDeviceInfo a3 = null; registerCallback a4 = null; unregisterCallback a5 = null; startRecording a6 = null; BluetoothLeAudio a7 = null; BluetoothLeAudioCodecConfig a8 = null; BluetoothLeAudioCodecStatus a9 = null; BluetoothLeBroadcast a10 = null; BluetoothLeBroadcastAssistant a11 = null; BluetoothLeBroadcastMetadata a12 = null; BluetoothLeBroadcastReceiveState a13 = null; BluetoothLeBroadcastSettings a14 = null; BluetoothLeBroadcastSubgroup a15 = null; BluetoothLeBroadcastSubgroupSettings a16 = null; isLeAudioSupported a17 = null; isLeAudioBroadcastSourceSupported a18 = null; isLeAudioBroadcastAssistantSupported a19 = null; getConnectedDevices a20 = null; getDevicesMatchingConnectionStates a21 = null; getConnectionState a22 = null; setConnectionPolicy a23 = null; getConnectionPolicy a24 = null; CONNECTION_POLICY_ALLOWED a25 = null; CONNECTION_POLICY_FORBIDDEN a26 = null; CONNECTION_POLICY_UNKNOWN a27 = null; LE_AUDIO a28 = null; LE_AUDIO_BROADCAST a29 = null; LE_AUDIO_BROADCAST_ASSISTANT a30 = null; FEATURE_BLUETOOTH_LE a31 = null; getCodecType a32 = null; getCodecPriority a33 = null; getSampleRate a34 = null; getBitsPerSample a35 = null; getChannelCount a36 = null; getFrameDuration a37 = null; getOctetsPerFrame a38 = null; CODEC_TYPE_LC3 a39 = null; CODEC_PRIORITY_DISABLED a40 = null; CODEC_PRIORITY_DEFAULT a41 = null; CODEC_PRIORITY_HIGHEST a42 = null; SAMPLE_RATE_16000 a43 = null; SAMPLE_RATE_24000 a44 = null; SAMPLE_RATE_48000 a45 = null; BITS_PER_SAMPLE_16 a46 = null; BITS_PER_SAMPLE_24 a47 = null; CHANNEL_COUNT_1 a48 = null; CHANNEL_COUNT_2 a49 = null; FRAME_DURATION_7500 a50 = null; FRAME_DURATION_10000 a51 = null; getInputCodecConfig a52 = null; getOutputCodecConfig a53 = null; getCodecsLocalCapabilities a54 = null; getCodecsSelectableCapabilities a55 = null; onCodecConfigChanged a56 = null; onGroupStatusChanged a57 = null; onGroupNodeAdded a58 = null; onGroupNodeRemoved a59 = null; startBroadcast a60 = null; stopBroadcast a61 = null; updateBroadcast a62 = null; getAllBroadcastMetadata a63 = null; onBroadcastStarted a64 = null; onBroadcastStopped a65 = null; onBroadcastUpdated a66 = null; onBroadcastMetadataChanged a67 = null; onPlaybackStarted a68 = null; onPlaybackStopped a69 = null; addSource a70 = null; removeSource a71 = null; modifySource a72 = null; getAllSources a73 = null; onSearchStarted a74 = null; onSearchStopped a75 = null; onSourceFound a76 = null; onSourceLost a77 = null; onSourceAdded a78 = null; onSourceModified a79 = null; onSourceRemoved a80 = null; onReceiveStateChanged a81 = null; getBroadcastId a82 = null; getSourceDevice a83 = null; getBroadcastName a84 = null; getBroadcastCode a85 = null; getPublicBroadcastMetadata a86 = null; getSubgroups a87 = null; getPaSyncInterval a88 = null; getPresentationDelayMicros a89 = null; getSourceId a90 = null; getPaSyncState a91 = null; getBigSyncState a92 = null; getBisSyncState a93 = null; isPublicBroadcast a94 = null; getSubgroupSettings a95 = null; getContentMetadata a96 = null; getCodecSpecificConfig a97 = null; getBisIndexes a98 = null; TYPE_BLE_HEADSET a99 = null; TYPE_BLE_SPEAKER a100 = null; TYPE_BLE_BROADCAST a101 = null; audio a102 = null; broadcast a103 = null; source a104 = null; sink a105 = null; leAudio a106 = null; auracast a107 = null; android a108 = null; androidx a109 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("BluetoothAdapter a0 = null; BluetoothManager a1 = null; AudioManager a2 = null; AudioDeviceInfo a3 = null; registerCallback a4 = null; unregisterCallback a5 = null; startRecording a6 = null; BluetoothLeAudio a7 = null; BluetoothLeAudioCodecConfig a8 = null; BluetoothLeAudioCodecStatus a9 = null; BluetoothLeBroadcast a10 = null; BluetoothLeBroadcastAssistant a11 = null; BluetoothLeBroadcastMetadata a12 = null; BluetoothLeBroadcastReceiveState a13 = null; BluetoothLeBroadcastSettings a14 = null; BluetoothLeBroadcastSubgroup a15 = null; BluetoothLeBroadcastSubgroupSettings a16 = null; isLeAudioSupported a17 = null; isLeAudioBroadcastSourceSupported a18 = null; isLeAudioBroadcastAssistantSupported a19 = null; getConnectedDevices a20 = null; getDevicesMatchingConnectionStates a21 = null; getConnectionState a22 = null; setConnectionPolicy a23 = null; getConnectionPolicy a24 = null; CONNECTION_POLICY_ALLOWED a25 = null; CONNECTION_POLICY_FORBIDDEN a26 = null; CONNECTION_POLICY_UNKNOWN a27 = null; LE_AUDIO a28 = null; LE_AUDIO_BROADCAST a29 = null; LE_AUDIO_BROADCAST_ASSISTANT a30 = null; FEATURE_BLUETOOTH_LE a31 = null; getCodecType a32 = null; getCodecPriority a33 = null; getSampleRate a34 = null; getBitsPerSample a35 = null; getChannelCount a36 = null; getFrameDuration a37 = null; getOctetsPerFrame a38 = null; CODEC_TYPE_LC3 a39 = null; CODEC_PRIORITY_DISABLED a40 = null; CODEC_PRIORITY_DEFAULT a41 = null; CODEC_PRIORITY_HIGHEST a42 = null; SAMPLE_RATE_16000 a43 = null; SAMPLE_RATE_24000 a44 = null; SAMPLE_RATE_48000 a45 = null; BITS_PER_SAMPLE_16 a46 = null; BITS_PER_SAMPLE_24 a47 = null; CHANNEL_COUNT_1 a48 = null; CHANNEL_COUNT_2 a49 = null; FRAME_DURATION_7500 a50 = null; FRAME_DURATION_10000 a51 = null; getInputCodecConfig a52 = null; getOutputCodecConfig a53 = null; getCodecsLocalCapabilities a54 = null; getCodecsSelectableCapabilities a55 = null; onCodecConfigChanged a56 = null; onGroupStatusChanged a57 = null; onGroupNodeAdded a58 = null; onGroupNodeRemoved a59 = null; startBroadcast a60 = null; stopBroadcast a61 = null; updateBroadcast a62 = null; getAllBroadcastMetadata a63 = null; onBroadcastStarted a64 = null; onBroadcastStopped a65 = null; onBroadcastUpdated a66 = null; onBroadcastMetadataChanged a67 = null; onPlaybackStarted a68 = null; onPlaybackStopped a69 = null; addSource a70 = null; removeSource a71 = null; modifySource a72 = null; getAllSources a73 = null; onSearchStarted a74 = null; onSearchStopped a75 = null; onSourceFound a76 = null; onSourceLost a77 = null; onSourceAdded a78 = null; onSourceModified a79 = null; onSourceRemoved a80 = null; onReceiveStateChanged a81 = null; getBroadcastId a82 = null; getSourceDevice a83 = null; getBroadcastName a84 = null; getBroadcastCode a85 = null; getPublicBroadcastMetadata a86 = null; getSubgroups a87 = null; getPaSyncInterval a88 = null; getPresentationDelayMicros a89 = null; getSourceId a90 = null; getPaSyncState a91 = null; getBigSyncState a92 = null; getBisSyncState a93 = null; isPublicBroadcast a94 = null; getSubgroupSettings a95 = null; getContentMetadata a96 = null; getCodecSpecificConfig a97 = null; getBisIndexes a98 = null; TYPE_BLE_HEADSET a99 = null; TYPE_BLE_SPEAKER a100 = null; TYPE_BLE_BROADCAST a101 = null; audio a102 = null; broadcast a103 = null; source a104 = null; sink a105 = null; leAudio a106 = null; auracast a107 = null; android a108 = null; androidx a109 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "isEncrypted", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("audio a0 = null; broadcast a1 = null; source a2 = null; sink a3 = null; leAudio a4 = null; auracast a5 = null; Auracast a6 = null; BluetoothAudioDeviceManager a7 = null; syncWithSource a8 = null; broadcastCode a9 = null; sourceId a10 = null; FEATURE_BLUETOOTH_LE_AUDIO a11 = null; CODEC_TYPE_OPUS a12 = null; getPreferredQuality a13 = null; getAudioConfigQuality a14 = null; getSourceAddressType a15 = null; isEncrypted a16 = null; PA_SYNC_STATE_IDLE a17 = null; PA_SYNC_STATE_SYNCHRONIZED a18 = null; BIG_SYNC_STATE_IDLE a19 = null; BIG_SYNC_STATE_SYNCHRONIZED a20 = null; SAMPLE_RATE_8000 a21 = null; SAMPLE_RATE_32000 a22 = null; SAMPLE_RATE_44100 a23 = null; BITS_PER_SAMPLE_32 a24 = null; codec a25 = null; subgroup a26 = null; broadcastId a27 = null; presentationDelay a28 = null; android a29 = null; androidx a30 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("audio a0 = null; broadcast a1 = null; source a2 = null; sink a3 = null; leAudio a4 = null; auracast a5 = null; Auracast a6 = null; BluetoothAudioDeviceManager a7 = null; syncWithSource a8 = null; broadcastCode a9 = null; sourceId a10 = null; FEATURE_BLUETOOTH_LE_AUDIO a11 = null; CODEC_TYPE_OPUS a12 = null; getPreferredQuality a13 = null; getAudioConfigQuality a14 = null; getSourceAddressType a15 = null; isEncrypted a16 = null; PA_SYNC_STATE_IDLE a17 = null; PA_SYNC_STATE_SYNCHRONIZED a18 = null; BIG_SYNC_STATE_IDLE a19 = null; BIG_SYNC_STATE_SYNCHRONIZED a20 = null; SAMPLE_RATE_8000 a21 = null; SAMPLE_RATE_32000 a22 = null; SAMPLE_RATE_44100 a23 = null; BITS_PER_SAMPLE_32 a24 = null; codec a25 = null; subgroup a26 = null; broadcastId a27 = null; presentationDelay a28 = null; android a29 = null; androidx a30 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "BluetoothAdapter", "null", "val", "BluetoothManager", "null", "val", "AudioManager", "null", "val", "AudioDeviceInfo", "null", "val", "registerCallback", "null", "val", "unregisterCallback", "null", "val", "startRecording", "null", "val", "BluetoothLeAudio", "null", "val", "BluetoothLeAudioCodecConfig", "null", "val", "BluetoothLeAudioCodecStatus", "null", "val", "BluetoothLeBroadcast", "null", "val", "BluetoothLeBroadcastAssistant", "null", "val", "BluetoothLeBroadcastMetadata", "null", "val", "BluetoothLeBroadcastReceiveState", "null", "val", "BluetoothLeBroadcastSettings", "null", "val", "BluetoothLeBroadcastSubgroup", "null", "val", "BluetoothLeBroadcastSubgroupSettings", "null", "val", "isLeAudioSupported", "null", "val", "isLeAudioBroadcastSourceSupported", "null", "val", "isLeAudioBroadcastAssistantSupported", "null", "val", "getConnectedDevices", "null", "val", "getDevicesMatchingConnectionStates", "null", "val", "getConnectionState", "null", "val", "setConnectionPolicy", "null", "val", "getConnectionPolicy", "null", "val", "CONNECTION_POLICY_ALLOWED", "null", "val", "CONNECTION_POLICY_FORBIDDEN", "null", "val", "CONNECTION_POLICY_UNKNOWN", "null", "val", "LE_AUDIO", "null", "val", "LE_AUDIO_BROADCAST", "null", "val", "LE_AUDIO_BROADCAST_ASSISTANT", "null", "val", "FEATURE_BLUETOOTH_LE", "null", "val", "getCodecType", "null", "val", "getCodecPriority", "null", "val", "getSampleRate", "null", "val", "getBitsPerSample", "null", "val", "getChannelCount", "null", "val", "getFrameDuration", "null", "val", "getOctetsPerFrame", "null", "val", "CODEC_TYPE_LC3", "null", "val", "CODEC_PRIORITY_DISABLED", "null", "val", "CODEC_PRIORITY_DEFAULT", "null", "val", "CODEC_PRIORITY_HIGHEST", "null", "val", "SAMPLE_RATE_16000", "null", "val", "SAMPLE_RATE_24000", "null", "val", "SAMPLE_RATE_48000", "null", "val", "BITS_PER_SAMPLE_16", "null", "val", "BITS_PER_SAMPLE_24", "null", "val", "CHANNEL_COUNT_1", "null", "val", "CHANNEL_COUNT_2", "null", "val", "FRAME_DURATION_7500", "null", "val", "FRAME_DURATION_10000", "null", "val", "getInputCodecConfig", "null", "val", "getOutputCodecConfig", "null", "val", "getCodecsLocalCapabilities", "null", "val", "getCodecsSelectableCapabilities", "null", "val", "onCodecConfigChanged", "null", "val", "onGroupStatusChanged", "null", "val", "onGroupNodeAdded", "null", "val", "onGroupNodeRemoved", "null", "val", "startBroadcast", "null", "val", "stopBroadcast", "null", "val", "updateBroadcast", "null", "val", "getAllBroadcastMetadata", "null", "val", "onBroadcastStarted", "null", "val", "onBroadcastStopped", "null", "val", "onBroadcastUpdated", "null", "val", "onBroadcastMetadataChanged", "null", "val", "onPlaybackStarted", "null", "val", "onPlaybackStopped", "null", "val", "addSource", "null", "val", "removeSource", "null", "val", "modifySource", "null", "val", "getAllSources", "null", "val", "onSearchStarted", "null", "val", "onSearchStopped", "null", "val", "onSourceFound", "null", "val", "onSourceLost", "null", "val", "onSourceAdded", "null", "val", "onSourceModified", "null", "val", "onSourceRemoved", "null", "val", "onReceiveStateChanged", "null", "val", "getBroadcastId", "null", "val", "getSourceDevice", "null", "val", "getBroadcastName", "null", "val", "getBroadcastCode", "null", "val", "getPublicBroadcastMetadata", "null", "val", "getSubgroups", "null", "val", "getPaSyncInterval", "null", "val", "getPresentationDelayMicros", "null", "val", "getSourceId", "null", "val", "getPaSyncState", "null", "val", "getBigSyncState", "null", "val", "getBisSyncState", "null", "val", "isPublicBroadcast", "null", "val", "getSubgroupSettings", "null", "val", "getContentMetadata", "null", "val", "getCodecSpecificConfig", "null", "val", "getBisIndexes", "null", "val", "TYPE_BLE_HEADSET", "null", "val", "TYPE_BLE_SPEAKER", "null", "val", "TYPE_BLE_BROADCAST", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: BluetoothAdapter = null; val a1: BluetoothManager = null; val a2: AudioManager = null; val a3: AudioDeviceInfo = null; val a4: registerCallback = null; val a5: unregisterCallback = null; val a6: startRecording = null; val a7: BluetoothLeAudio = null; val a8: BluetoothLeAudioCodecConfig = null; val a9: BluetoothLeAudioCodecStatus = null; val a10: BluetoothLeBroadcast = null; val a11: BluetoothLeBroadcastAssistant = null; val a12: BluetoothLeBroadcastMetadata = null; val a13: BluetoothLeBroadcastReceiveState = null; val a14: BluetoothLeBroadcastSettings = null; val a15: BluetoothLeBroadcastSubgroup = null; val a16: BluetoothLeBroadcastSubgroupSettings = null; val a17: isLeAudioSupported = null; val a18: isLeAudioBroadcastSourceSupported = null; val a19: isLeAudioBroadcastAssistantSupported = null; val a20: getConnectedDevices = null; val a21: getDevicesMatchingConnectionStates = null; val a22: getConnectionState = null; val a23: setConnectionPolicy = null; val a24: getConnectionPolicy = null; val a25: CONNECTION_POLICY_ALLOWED = null; val a26: CONNECTION_POLICY_FORBIDDEN = null; val a27: CONNECTION_POLICY_UNKNOWN = null; val a28: LE_AUDIO = null; val a29: LE_AUDIO_BROADCAST = null; val a30: LE_AUDIO_BROADCAST_ASSISTANT = null; val a31: FEATURE_BLUETOOTH_LE = null; val a32: getCodecType = null; val a33: getCodecPriority = null; val a34: getSampleRate = null; val a35: getBitsPerSample = null; val a36: getChannelCount = null; val a37: getFrameDuration = null; val a38: getOctetsPerFrame = null; val a39: CODEC_TYPE_LC3 = null; val a40: CODEC_PRIORITY_DISABLED = null; val a41: CODEC_PRIORITY_DEFAULT = null; val a42: CODEC_PRIORITY_HIGHEST = null; val a43: SAMPLE_RATE_16000 = null; val a44: SAMPLE_RATE_24000 = null; val a45: SAMPLE_RATE_48000 = null; val a46: BITS_PER_SAMPLE_16 = null; val a47: BITS_PER_SAMPLE_24 = null; val a48: CHANNEL_COUNT_1 = null; val a49: CHANNEL_COUNT_2 = null; val a50: FRAME_DURATION_7500 = null; val a51: FRAME_DURATION_10000 = null; val a52: getInputCodecConfig = null; val a53: getOutputCodecConfig = null; val a54: getCodecsLocalCapabilities = null; val a55: getCodecsSelectableCapabilities = null; val a56: onCodecConfigChanged = null; val a57: onGroupStatusChanged = null; val a58: onGroupNodeAdded = null; val a59: onGroupNodeRemoved = null; val a60: startBroadcast = null; val a61: stopBroadcast = null; val a62: updateBroadcast = null; val a63: getAllBroadcastMetadata = null; val a64: onBroadcastStarted = null; val a65: onBroadcastStopped = null; val a66: onBroadcastUpdated = null; val a67: onBroadcastMetadataChanged = null; val a68: onPlaybackStarted = null; val a69: onPlaybackStopped = null; val a70: addSource = null; val a71: removeSource = null; val a72: modifySource = null; val a73: getAllSources = null; val a74: onSearchStarted = null; val a75: onSearchStopped = null; val a76: onSourceFound = null; val a77: onSourceLost = null; val a78: onSourceAdded = null; val a79: onSourceModified = null; val a80: onSourceRemoved = null; val a81: onReceiveStateChanged = null; val a82: getBroadcastId = null; val a83: getSourceDevice = null; val a84: getBroadcastName = null; val a85: getBroadcastCode = null; val a86: getPublicBroadcastMetadata = null; val a87: getSubgroups = null; val a88: getPaSyncInterval = null; val a89: getPresentationDelayMicros = null; val a90: getSourceId = null; val a91: getPaSyncState = null; val a92: getBigSyncState = null; val a93: getBisSyncState = null; val a94: isPublicBroadcast = null; val a95: getSubgroupSettings = null; val a96: getContentMetadata = null; val a97: getCodecSpecificConfig = null; val a98: getBisIndexes = null; val a99: TYPE_BLE_HEADSET = null; val a100: TYPE_BLE_SPEAKER = null; val a101: TYPE_BLE_BROADCAST = null; val a102: audio = null; val a103: broadcast = null; val a104: source = null; val a105: sink = null; val a106: leAudio = null; val a107: auracast = null; val a108: android = null; val a109: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BluetoothAdapter = null; val a1: BluetoothManager = null; val a2: AudioManager = null; val a3: AudioDeviceInfo = null; val a4: registerCallback = null; val a5: unregisterCallback = null; val a6: startRecording = null; val a7: BluetoothLeAudio = null; val a8: BluetoothLeAudioCodecConfig = null; val a9: BluetoothLeAudioCodecStatus = null; val a10: BluetoothLeBroadcast = null; val a11: BluetoothLeBroadcastAssistant = null; val a12: BluetoothLeBroadcastMetadata = null; val a13: BluetoothLeBroadcastReceiveState = null; val a14: BluetoothLeBroadcastSettings = null; val a15: BluetoothLeBroadcastSubgroup = null; val a16: BluetoothLeBroadcastSubgroupSettings = null; val a17: isLeAudioSupported = null; val a18: isLeAudioBroadcastSourceSupported = null; val a19: isLeAudioBroadcastAssistantSupported = null; val a20: getConnectedDevices = null; val a21: getDevicesMatchingConnectionStates = null; val a22: getConnectionState = null; val a23: setConnectionPolicy = null; val a24: getConnectionPolicy = null; val a25: CONNECTION_POLICY_ALLOWED = null; val a26: CONNECTION_POLICY_FORBIDDEN = null; val a27: CONNECTION_POLICY_UNKNOWN = null; val a28: LE_AUDIO = null; val a29: LE_AUDIO_BROADCAST = null; val a30: LE_AUDIO_BROADCAST_ASSISTANT = null; val a31: FEATURE_BLUETOOTH_LE = null; val a32: getCodecType = null; val a33: getCodecPriority = null; val a34: getSampleRate = null; val a35: getBitsPerSample = null; val a36: getChannelCount = null; val a37: getFrameDuration = null; val a38: getOctetsPerFrame = null; val a39: CODEC_TYPE_LC3 = null; val a40: CODEC_PRIORITY_DISABLED = null; val a41: CODEC_PRIORITY_DEFAULT = null; val a42: CODEC_PRIORITY_HIGHEST = null; val a43: SAMPLE_RATE_16000 = null; val a44: SAMPLE_RATE_24000 = null; val a45: SAMPLE_RATE_48000 = null; val a46: BITS_PER_SAMPLE_16 = null; val a47: BITS_PER_SAMPLE_24 = null; val a48: CHANNEL_COUNT_1 = null; val a49: CHANNEL_COUNT_2 = null; val a50: FRAME_DURATION_7500 = null; val a51: FRAME_DURATION_10000 = null; val a52: getInputCodecConfig = null; val a53: getOutputCodecConfig = null; val a54: getCodecsLocalCapabilities = null; val a55: getCodecsSelectableCapabilities = null; val a56: onCodecConfigChanged = null; val a57: onGroupStatusChanged = null; val a58: onGroupNodeAdded = null; val a59: onGroupNodeRemoved = null; val a60: startBroadcast = null; val a61: stopBroadcast = null; val a62: updateBroadcast = null; val a63: getAllBroadcastMetadata = null; val a64: onBroadcastStarted = null; val a65: onBroadcastStopped = null; val a66: onBroadcastUpdated = null; val a67: onBroadcastMetadataChanged = null; val a68: onPlaybackStarted = null; val a69: onPlaybackStopped = null; val a70: addSource = null; val a71: removeSource = null; val a72: modifySource = null; val a73: getAllSources = null; val a74: onSearchStarted = null; val a75: onSearchStopped = null; val a76: onSourceFound = null; val a77: onSourceLost = null; val a78: onSourceAdded = null; val a79: onSourceModified = null; val a80: onSourceRemoved = null; val a81: onReceiveStateChanged = null; val a82: getBroadcastId = null; val a83: getSourceDevice = null; val a84: getBroadcastName = null; val a85: getBroadcastCode = null; val a86: getPublicBroadcastMetadata = null; val a87: getSubgroups = null; val a88: getPaSyncInterval = null; val a89: getPresentationDelayMicros = null; val a90: getSourceId = null; val a91: getPaSyncState = null; val a92: getBigSyncState = null; val a93: getBisSyncState = null; val a94: isPublicBroadcast = null; val a95: getSubgroupSettings = null; val a96: getContentMetadata = null; val a97: getCodecSpecificConfig = null; val a98: getBisIndexes = null; val a99: TYPE_BLE_HEADSET = null; val a100: TYPE_BLE_SPEAKER = null; val a101: TYPE_BLE_BROADCAST = null; val a102: audio = null; val a103: broadcast = null; val a104: source = null; val a105: sink = null; val a106: leAudio = null; val a107: auracast = null; val a108: android = null; val a109: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "isEncrypted", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: audio = null; val a1: broadcast = null; val a2: source = null; val a3: sink = null; val a4: leAudio = null; val a5: auracast = null; val a6: Auracast = null; val a7: BluetoothAudioDeviceManager = null; val a8: syncWithSource = null; val a9: broadcastCode = null; val a10: sourceId = null; val a11: FEATURE_BLUETOOTH_LE_AUDIO = null; val a12: CODEC_TYPE_OPUS = null; val a13: getPreferredQuality = null; val a14: getAudioConfigQuality = null; val a15: getSourceAddressType = null; val a16: isEncrypted = null; val a17: PA_SYNC_STATE_IDLE = null; val a18: PA_SYNC_STATE_SYNCHRONIZED = null; val a19: BIG_SYNC_STATE_IDLE = null; val a20: BIG_SYNC_STATE_SYNCHRONIZED = null; val a21: SAMPLE_RATE_8000 = null; val a22: SAMPLE_RATE_32000 = null; val a23: SAMPLE_RATE_44100 = null; val a24: BITS_PER_SAMPLE_32 = null; val a25: codec = null; val a26: subgroup = null; val a27: broadcastId = null; val a28: presentationDelay = null; val a29: android = null; val a30: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: audio = null; val a1: broadcast = null; val a2: source = null; val a3: sink = null; val a4: leAudio = null; val a5: auracast = null; val a6: Auracast = null; val a7: BluetoothAudioDeviceManager = null; val a8: syncWithSource = null; val a9: broadcastCode = null; val a10: sourceId = null; val a11: FEATURE_BLUETOOTH_LE_AUDIO = null; val a12: CODEC_TYPE_OPUS = null; val a13: getPreferredQuality = null; val a14: getAudioConfigQuality = null; val a15: getSourceAddressType = null; val a16: isEncrypted = null; val a17: PA_SYNC_STATE_IDLE = null; val a18: PA_SYNC_STATE_SYNCHRONIZED = null; val a19: BIG_SYNC_STATE_IDLE = null; val a20: BIG_SYNC_STATE_SYNCHRONIZED = null; val a21: SAMPLE_RATE_8000 = null; val a22: SAMPLE_RATE_32000 = null; val a23: SAMPLE_RATE_44100 = null; val a24: BITS_PER_SAMPLE_32 = null; val a25: codec = null; val a26: subgroup = null; val a27: broadcastId = null; val a28: presentationDelay = null; val a29: android = null; val a30: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun leaudio419JsSwiftGroovyObjc() {
        // v0.1.419 LE Audio audit: JS BluetoothLeAudio and Auracast stay plain and window dyes as before, Swift BluetoothLeAudio stays plain, Groovy getConnectedDevices dyes, ObjC BluetoothLeAudio stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "window", "const", "navigator", "const", "const", "const", "const", "true"),
            keywords("const a0 = BluetoothLeAudio; const a1 = Auracast; const a2 = window; const a3 = navigator; const a4 = bluetooth; const a5 = audio; const a6 = broadcast; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = BluetoothLeAudio; const a1 = Auracast; const a2 = window; const a3 = navigator; const a4 = bluetooth; const a5 = audio; const a6 = broadcast; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "window", "const", "navigator", "const", "const", "const", "const", "true"),
            keywords("const a0 = BluetoothLeAudio; const a1 = Auracast; const a2 = window; const a3 = navigator; const a4 = bluetooth; const a5 = audio; const a6 = broadcast; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = BluetoothLeAudio; const a1 = Auracast; const a2 = window; const a3 = navigator; const a4 = bluetooth; const a5 = audio; const a6 = broadcast; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "window", "let", "navigator", "let", "let", "let", "const", "boolean", "true"),
            keywords("let a0: BluetoothLeAudio = x; let a1: Auracast = x; let a2: window = x; let a3: navigator = x; let a4: bluetooth = x; let a5: audio = x; let a6: broadcast = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: BluetoothLeAudio = x; let a1: Auracast = x; let a2: window = x; let a3: navigator = x; let a4: bluetooth = x; let a5: audio = x; let a6: broadcast = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "window", "let", "navigator", "let", "let", "let", "const", "boolean", "true"),
            keywords("let a0: BluetoothLeAudio = x; let a1: Auracast = x; let a2: window = x; let a3: navigator = x; let a4: bluetooth = x; let a5: audio = x; let a6: broadcast = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: BluetoothLeAudio = x; let a1: Auracast = x; let a2: window = x; let a3: navigator = x; let a4: bluetooth = x; let a5: audio = x; let a6: broadcast = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: BluetoothLeAudio = x; var a1: Auracast = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: audio = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: BluetoothLeAudio = x; var a1: Auracast = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: audio = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: BluetoothLeAudio = x; var a1: Auracast = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: audio = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: BluetoothLeAudio = x; var a1: Auracast = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: audio = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("BluetoothAdapter", "null", "BluetoothManager", "null", "AudioManager", "null", "AudioDeviceInfo", "null", "registerCallback", "null", "unregisterCallback", "null", "startRecording", "null", "BluetoothLeAudio", "null", "BluetoothLeAudioCodecConfig", "null", "BluetoothLeAudioCodecStatus", "null", "BluetoothLeBroadcast", "null", "BluetoothLeBroadcastAssistant", "null", "BluetoothLeBroadcastMetadata", "null", "BluetoothLeBroadcastReceiveState", "null", "BluetoothLeBroadcastSettings", "null", "BluetoothLeBroadcastSubgroup", "null", "BluetoothLeBroadcastSubgroupSettings", "null", "isLeAudioSupported", "null", "isLeAudioBroadcastSourceSupported", "null", "isLeAudioBroadcastAssistantSupported", "null", "getConnectedDevices", "null", "getDevicesMatchingConnectionStates", "null", "getConnectionState", "null", "setConnectionPolicy", "null", "getConnectionPolicy", "null", "CONNECTION_POLICY_ALLOWED", "null", "CONNECTION_POLICY_FORBIDDEN", "null", "CONNECTION_POLICY_UNKNOWN", "null", "LE_AUDIO", "null", "LE_AUDIO_BROADCAST", "null", "LE_AUDIO_BROADCAST_ASSISTANT", "null", "FEATURE_BLUETOOTH_LE", "null", "getCodecType", "null", "getCodecPriority", "null", "getSampleRate", "null", "getBitsPerSample", "null", "getChannelCount", "null", "getFrameDuration", "null", "getOctetsPerFrame", "null", "CODEC_TYPE_LC3", "null", "CODEC_PRIORITY_DISABLED", "null", "CODEC_PRIORITY_DEFAULT", "null", "CODEC_PRIORITY_HIGHEST", "null", "SAMPLE_RATE_16000", "null", "SAMPLE_RATE_24000", "null", "SAMPLE_RATE_48000", "null", "BITS_PER_SAMPLE_16", "null", "BITS_PER_SAMPLE_24", "null", "CHANNEL_COUNT_1", "null", "CHANNEL_COUNT_2", "null", "FRAME_DURATION_7500", "null", "FRAME_DURATION_10000", "null", "getInputCodecConfig", "null", "getOutputCodecConfig", "null", "getCodecsLocalCapabilities", "null", "getCodecsSelectableCapabilities", "null", "onCodecConfigChanged", "null", "onGroupStatusChanged", "null", "onGroupNodeAdded", "null", "onGroupNodeRemoved", "null", "startBroadcast", "null", "stopBroadcast", "null", "updateBroadcast", "null", "getAllBroadcastMetadata", "null", "onBroadcastStarted", "null", "onBroadcastStopped", "null", "onBroadcastUpdated", "null", "onBroadcastMetadataChanged", "null", "onPlaybackStarted", "null", "onPlaybackStopped", "null", "addSource", "null", "removeSource", "null", "modifySource", "null", "getAllSources", "null", "onSearchStarted", "null", "onSearchStopped", "null", "onSourceFound", "null", "onSourceLost", "null", "onSourceAdded", "null", "onSourceModified", "null", "onSourceRemoved", "null", "onReceiveStateChanged", "null", "getBroadcastId", "null", "getSourceDevice", "null", "getBroadcastName", "null", "getBroadcastCode", "null", "getPublicBroadcastMetadata", "null", "getSubgroups", "null", "getPaSyncInterval", "null", "getPresentationDelayMicros", "null", "getSourceId", "null", "getPaSyncState", "null", "getBigSyncState", "null", "getBisSyncState", "null", "isPublicBroadcast", "null", "getSubgroupSettings", "null", "getContentMetadata", "null", "getCodecSpecificConfig", "null", "getBisIndexes", "null", "TYPE_BLE_HEADSET", "null", "TYPE_BLE_SPEAKER", "null", "TYPE_BLE_BROADCAST", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("BluetoothAdapter a0 = null; BluetoothManager a1 = null; AudioManager a2 = null; AudioDeviceInfo a3 = null; registerCallback a4 = null; unregisterCallback a5 = null; startRecording a6 = null; BluetoothLeAudio a7 = null; BluetoothLeAudioCodecConfig a8 = null; BluetoothLeAudioCodecStatus a9 = null; BluetoothLeBroadcast a10 = null; BluetoothLeBroadcastAssistant a11 = null; BluetoothLeBroadcastMetadata a12 = null; BluetoothLeBroadcastReceiveState a13 = null; BluetoothLeBroadcastSettings a14 = null; BluetoothLeBroadcastSubgroup a15 = null; BluetoothLeBroadcastSubgroupSettings a16 = null; isLeAudioSupported a17 = null; isLeAudioBroadcastSourceSupported a18 = null; isLeAudioBroadcastAssistantSupported a19 = null; getConnectedDevices a20 = null; getDevicesMatchingConnectionStates a21 = null; getConnectionState a22 = null; setConnectionPolicy a23 = null; getConnectionPolicy a24 = null; CONNECTION_POLICY_ALLOWED a25 = null; CONNECTION_POLICY_FORBIDDEN a26 = null; CONNECTION_POLICY_UNKNOWN a27 = null; LE_AUDIO a28 = null; LE_AUDIO_BROADCAST a29 = null; LE_AUDIO_BROADCAST_ASSISTANT a30 = null; FEATURE_BLUETOOTH_LE a31 = null; getCodecType a32 = null; getCodecPriority a33 = null; getSampleRate a34 = null; getBitsPerSample a35 = null; getChannelCount a36 = null; getFrameDuration a37 = null; getOctetsPerFrame a38 = null; CODEC_TYPE_LC3 a39 = null; CODEC_PRIORITY_DISABLED a40 = null; CODEC_PRIORITY_DEFAULT a41 = null; CODEC_PRIORITY_HIGHEST a42 = null; SAMPLE_RATE_16000 a43 = null; SAMPLE_RATE_24000 a44 = null; SAMPLE_RATE_48000 a45 = null; BITS_PER_SAMPLE_16 a46 = null; BITS_PER_SAMPLE_24 a47 = null; CHANNEL_COUNT_1 a48 = null; CHANNEL_COUNT_2 a49 = null; FRAME_DURATION_7500 a50 = null; FRAME_DURATION_10000 a51 = null; getInputCodecConfig a52 = null; getOutputCodecConfig a53 = null; getCodecsLocalCapabilities a54 = null; getCodecsSelectableCapabilities a55 = null; onCodecConfigChanged a56 = null; onGroupStatusChanged a57 = null; onGroupNodeAdded a58 = null; onGroupNodeRemoved a59 = null; startBroadcast a60 = null; stopBroadcast a61 = null; updateBroadcast a62 = null; getAllBroadcastMetadata a63 = null; onBroadcastStarted a64 = null; onBroadcastStopped a65 = null; onBroadcastUpdated a66 = null; onBroadcastMetadataChanged a67 = null; onPlaybackStarted a68 = null; onPlaybackStopped a69 = null; addSource a70 = null; removeSource a71 = null; modifySource a72 = null; getAllSources a73 = null; onSearchStarted a74 = null; onSearchStopped a75 = null; onSourceFound a76 = null; onSourceLost a77 = null; onSourceAdded a78 = null; onSourceModified a79 = null; onSourceRemoved a80 = null; onReceiveStateChanged a81 = null; getBroadcastId a82 = null; getSourceDevice a83 = null; getBroadcastName a84 = null; getBroadcastCode a85 = null; getPublicBroadcastMetadata a86 = null; getSubgroups a87 = null; getPaSyncInterval a88 = null; getPresentationDelayMicros a89 = null; getSourceId a90 = null; getPaSyncState a91 = null; getBigSyncState a92 = null; getBisSyncState a93 = null; isPublicBroadcast a94 = null; getSubgroupSettings a95 = null; getContentMetadata a96 = null; getCodecSpecificConfig a97 = null; getBisIndexes a98 = null; TYPE_BLE_HEADSET a99 = null; TYPE_BLE_SPEAKER a100 = null; TYPE_BLE_BROADCAST a101 = null; audio a102 = null; broadcast a103 = null; source a104 = null; sink a105 = null; leAudio a106 = null; auracast a107 = null; android a108 = null; androidx a109 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("BluetoothAdapter a0 = null; BluetoothManager a1 = null; AudioManager a2 = null; AudioDeviceInfo a3 = null; registerCallback a4 = null; unregisterCallback a5 = null; startRecording a6 = null; BluetoothLeAudio a7 = null; BluetoothLeAudioCodecConfig a8 = null; BluetoothLeAudioCodecStatus a9 = null; BluetoothLeBroadcast a10 = null; BluetoothLeBroadcastAssistant a11 = null; BluetoothLeBroadcastMetadata a12 = null; BluetoothLeBroadcastReceiveState a13 = null; BluetoothLeBroadcastSettings a14 = null; BluetoothLeBroadcastSubgroup a15 = null; BluetoothLeBroadcastSubgroupSettings a16 = null; isLeAudioSupported a17 = null; isLeAudioBroadcastSourceSupported a18 = null; isLeAudioBroadcastAssistantSupported a19 = null; getConnectedDevices a20 = null; getDevicesMatchingConnectionStates a21 = null; getConnectionState a22 = null; setConnectionPolicy a23 = null; getConnectionPolicy a24 = null; CONNECTION_POLICY_ALLOWED a25 = null; CONNECTION_POLICY_FORBIDDEN a26 = null; CONNECTION_POLICY_UNKNOWN a27 = null; LE_AUDIO a28 = null; LE_AUDIO_BROADCAST a29 = null; LE_AUDIO_BROADCAST_ASSISTANT a30 = null; FEATURE_BLUETOOTH_LE a31 = null; getCodecType a32 = null; getCodecPriority a33 = null; getSampleRate a34 = null; getBitsPerSample a35 = null; getChannelCount a36 = null; getFrameDuration a37 = null; getOctetsPerFrame a38 = null; CODEC_TYPE_LC3 a39 = null; CODEC_PRIORITY_DISABLED a40 = null; CODEC_PRIORITY_DEFAULT a41 = null; CODEC_PRIORITY_HIGHEST a42 = null; SAMPLE_RATE_16000 a43 = null; SAMPLE_RATE_24000 a44 = null; SAMPLE_RATE_48000 a45 = null; BITS_PER_SAMPLE_16 a46 = null; BITS_PER_SAMPLE_24 a47 = null; CHANNEL_COUNT_1 a48 = null; CHANNEL_COUNT_2 a49 = null; FRAME_DURATION_7500 a50 = null; FRAME_DURATION_10000 a51 = null; getInputCodecConfig a52 = null; getOutputCodecConfig a53 = null; getCodecsLocalCapabilities a54 = null; getCodecsSelectableCapabilities a55 = null; onCodecConfigChanged a56 = null; onGroupStatusChanged a57 = null; onGroupNodeAdded a58 = null; onGroupNodeRemoved a59 = null; startBroadcast a60 = null; stopBroadcast a61 = null; updateBroadcast a62 = null; getAllBroadcastMetadata a63 = null; onBroadcastStarted a64 = null; onBroadcastStopped a65 = null; onBroadcastUpdated a66 = null; onBroadcastMetadataChanged a67 = null; onPlaybackStarted a68 = null; onPlaybackStopped a69 = null; addSource a70 = null; removeSource a71 = null; modifySource a72 = null; getAllSources a73 = null; onSearchStarted a74 = null; onSearchStopped a75 = null; onSourceFound a76 = null; onSourceLost a77 = null; onSourceAdded a78 = null; onSourceModified a79 = null; onSourceRemoved a80 = null; onReceiveStateChanged a81 = null; getBroadcastId a82 = null; getSourceDevice a83 = null; getBroadcastName a84 = null; getBroadcastCode a85 = null; getPublicBroadcastMetadata a86 = null; getSubgroups a87 = null; getPaSyncInterval a88 = null; getPresentationDelayMicros a89 = null; getSourceId a90 = null; getPaSyncState a91 = null; getBigSyncState a92 = null; getBisSyncState a93 = null; isPublicBroadcast a94 = null; getSubgroupSettings a95 = null; getContentMetadata a96 = null; getCodecSpecificConfig a97 = null; getBisIndexes a98 = null; TYPE_BLE_HEADSET a99 = null; TYPE_BLE_SPEAKER a100 = null; TYPE_BLE_BROADCAST a101 = null; audio a102 = null; broadcast a103 = null; source a104 = null; sink a105 = null; leAudio a106 = null; auracast a107 = null; android a108 = null; androidx a109 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "isEncrypted", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("audio a0 = null; broadcast a1 = null; source a2 = null; sink a3 = null; leAudio a4 = null; auracast a5 = null; Auracast a6 = null; BluetoothAudioDeviceManager a7 = null; syncWithSource a8 = null; broadcastCode a9 = null; sourceId a10 = null; FEATURE_BLUETOOTH_LE_AUDIO a11 = null; CODEC_TYPE_OPUS a12 = null; getPreferredQuality a13 = null; getAudioConfigQuality a14 = null; getSourceAddressType a15 = null; isEncrypted a16 = null; PA_SYNC_STATE_IDLE a17 = null; PA_SYNC_STATE_SYNCHRONIZED a18 = null; BIG_SYNC_STATE_IDLE a19 = null; BIG_SYNC_STATE_SYNCHRONIZED a20 = null; SAMPLE_RATE_8000 a21 = null; SAMPLE_RATE_32000 a22 = null; SAMPLE_RATE_44100 a23 = null; BITS_PER_SAMPLE_32 a24 = null; codec a25 = null; subgroup a26 = null; broadcastId a27 = null; presentationDelay a28 = null; android a29 = null; androidx a30 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("audio a0 = null; broadcast a1 = null; source a2 = null; sink a3 = null; leAudio a4 = null; auracast a5 = null; Auracast a6 = null; BluetoothAudioDeviceManager a7 = null; syncWithSource a8 = null; broadcastCode a9 = null; sourceId a10 = null; FEATURE_BLUETOOTH_LE_AUDIO a11 = null; CODEC_TYPE_OPUS a12 = null; getPreferredQuality a13 = null; getAudioConfigQuality a14 = null; getSourceAddressType a15 = null; isEncrypted a16 = null; PA_SYNC_STATE_IDLE a17 = null; PA_SYNC_STATE_SYNCHRONIZED a18 = null; BIG_SYNC_STATE_IDLE a19 = null; BIG_SYNC_STATE_SYNCHRONIZED a20 = null; SAMPLE_RATE_8000 a21 = null; SAMPLE_RATE_32000 a22 = null; SAMPLE_RATE_44100 a23 = null; BITS_PER_SAMPLE_32 a24 = null; codec a25 = null; subgroup a26 = null; broadcastId a27 = null; presentationDelay a28 = null; android a29 = null; androidx a30 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("BluetoothLeAudio *a0 = nil; Auracast *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; audio *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("BluetoothLeAudio *a0 = nil; Auracast *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; audio *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("BluetoothLeAudio *a0 = nil; Auracast *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; audio *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("BluetoothLeAudio *a0 = nil; Auracast *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; audio *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun leaudio419DartCsHtmlPythonConfirm() {
        // v0.1.419 LE Audio audit: Dart ImagePicker dyes as before and BluetoothLeAudio stays plain, C# FileOpenPicker dyes as before; HTML data-leaudio and LE Audio dye as before, Python BluetoothLeAudio stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: BluetoothLeAudio = x; var a1: Auracast = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: audio = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: BluetoothLeAudio = x; var a1: Auracast = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: audio = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: BluetoothLeAudio = x; var a1: Auracast = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: audio = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: BluetoothLeAudio = x; var a1: Auracast = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: audio = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("BluetoothLeAudio a0 = null; Auracast a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; audio a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("BluetoothLeAudio a0 = null; Auracast a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; audio a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("BluetoothLeAudio a0 = null; Auracast a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; audio a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("BluetoothLeAudio a0 = null; Auracast a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; audio a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-leaudio", "leaudio", "</div", "<script", "</script"),
            keywords("<div data-leaudio=\"secret\" leaudio=\"x\"></div><script>const a = leaudio;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-leaudio=\"secret\" leaudio=\"x\"></div><script>const a = leaudio;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-leaudio", "leaudio", "</div", "<script", "</script"),
            keywords("<div data-leaudio=\"secret\" leaudio=\"x\"></div><script>const a = leaudio;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-leaudio=\"secret\" leaudio=\"x\"></div><script>const a = leaudio;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = BluetoothLeAudio\nb = Auracast\nc = audio\nd = broadcast\ne = BluetoothAdapter\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = BluetoothLeAudio\nb = Auracast\nc = audio\nd = broadcast\ne = BluetoothAdapter\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = BluetoothLeAudio\nb = Auracast\nc = audio\nd = broadcast\ne = BluetoothAdapter\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = BluetoothLeAudio\nb = Auracast\nc = audio\nd = broadcast\ne = BluetoothAdapter\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: LeAudioScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: LeAudioScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 419\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 419\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 419\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 419\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = LeAudioScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = LeAudioScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 419; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 419; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 419\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 419\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 419\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 419\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 419; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 419; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 419; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 419; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: LeAudioScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: LeAudioScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 419\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 419\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 419\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 419\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = LeAudioScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = LeAudioScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 419; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 419; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 419\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 419\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 419\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 419\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 419; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 419; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 419; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 419; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("LeAudioScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("LeAudioScreen true", SyntaxLanguage.PLAIN)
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
            keywords("LeAudioScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("LeAudioScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
