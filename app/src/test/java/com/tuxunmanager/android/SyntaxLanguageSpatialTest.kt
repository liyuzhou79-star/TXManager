package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageSpatialTest: spatial audit tests
 * in v0.1.422 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageSpatialTest {

    @Test
    fun spatial422KotlinJavaScala() {
        // v0.1.422 spatial audit: Kotlin Spatializer and canBeSpatialized, Java isHeadTrackerAvailable, Scala Spatializer, AudioAttributes dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "AudioAttributes", "val", "AudioTrack", "val", "AudioManager", "val", "AudioFormat", "val", "CONTENT_TYPE_MUSIC", "val", "CONTENT_TYPE_MOVIE", "val", "USAGE_MEDIA", "val", "USAGE_GAME", "val", "Builder", "val", "setAudioAttributes", "val", "Spatializer", "val", "getSpatializer", "val", "OnSpatializerStateChangedListener", "val", "OnHeadTrackerAvailableListener", "val", "canBeSpatialized", "val", "getImmersiveAudioLevel", "val", "immersiveAudioLevel", "val", "getSpatializedChannelMasks", "val", "isHeadTrackerAvailable", "val", "addOnSpatializerStateChangedListener", "val", "removeOnSpatializerStateChangedListener", "val", "addOnHeadTrackerAvailableListener", "val", "removeOnHeadTrackerAvailableListener", "val", "onSpatializerAvailableChanged", "val", "onSpatializerEnabledChanged", "val", "onHeadTrackerAvailableChanged", "val", "SPATIALIZER_IMMERSIVE_LEVEL_NONE", "val", "SPATIALIZER_IMMERSIVE_LEVEL_MULTICHANNEL", "val", "SPATIALIZER_IMMERSIVE_LEVEL_OTHER", "val", "setSpatializationBehavior", "val", "getSpatializationBehavior", "val", "spatializationBehavior", "val", "SPATIALIZATION_BEHAVIOR_AUTO", "val", "SPATIALIZATION_BEHAVIOR_NEVER", "val", "setIsContentSpatialized", "val", "isContentSpatialized", "val", "setUsage", "val", "setContentType", "val", "setAllowedCapturePolicy", "val", "getAllowedCapturePolicy", "val", "CHANNEL_OUT_MONO", "val", "CHANNEL_OUT_STEREO", "val", "CHANNEL_OUT_QUAD", "val", "CHANNEL_OUT_5POINT1", "val", "CHANNEL_OUT_7POINT1_SURROUND", "val", "CHANNEL_OUT_5POINT1POINT2", "val", "CHANNEL_OUT_5POINT1POINT4", "val", "CHANNEL_OUT_7POINT1POINT2", "val", "CHANNEL_OUT_7POINT1POINT4", "val", "CHANNEL_OUT_9POINT1POINT4", "val", "CHANNEL_OUT_9POINT1POINT6", "val", "CHANNEL_OUT_FRONT_LEFT", "val", "CHANNEL_OUT_FRONT_RIGHT", "val", "CHANNEL_OUT_FRONT_CENTER", "val", "CHANNEL_OUT_LOW_FREQUENCY", "val", "CHANNEL_OUT_BACK_LEFT", "val", "CHANNEL_OUT_BACK_RIGHT", "val", "CHANNEL_OUT_BACK_CENTER", "val", "CHANNEL_OUT_SIDE_LEFT", "val", "CHANNEL_OUT_SIDE_RIGHT", "val", "CHANNEL_OUT_FRONT_LEFT_OF_CENTER", "val", "CHANNEL_OUT_FRONT_RIGHT_OF_CENTER", "val", "CHANNEL_OUT_TOP_FRONT_LEFT", "val", "CHANNEL_OUT_TOP_FRONT_CENTER", "val", "CHANNEL_OUT_TOP_FRONT_RIGHT", "val", "CHANNEL_OUT_TOP_BACK_LEFT", "val", "CHANNEL_OUT_TOP_BACK_CENTER", "val", "CHANNEL_OUT_TOP_BACK_RIGHT", "val", "CHANNEL_OUT_TOP_SIDE_LEFT", "val", "CHANNEL_OUT_TOP_SIDE_RIGHT", "val", "CHANNEL_OUT_BOTTOM_FRONT_LEFT", "val", "CHANNEL_OUT_BOTTOM_FRONT_CENTER", "val", "CHANNEL_OUT_BOTTOM_FRONT_RIGHT", "val", "CHANNEL_OUT_LOW_FREQUENCY_2", "val", "CHANNEL_OUT_FRONT_WIDE_LEFT", "val", "CHANNEL_OUT_FRONT_WIDE_RIGHT", "val", "ENCODING_E_AC3_JOC", "val", "ENCODING_AC4", "val", "ENCODING_DOLBY_TRUEHD", "val", "ENCODING_DTS_HD", "val", "ENCODING_DTS_UHD", "val", "ENCODING_IEC61937", "val", "setAudioFormat", "val", "setBufferSizeInBytes", "val", "setTransferMode", "val", "setPerformanceMode", "val", "setOffloadedPlayback", "val", "PERFORMANCE_MODE_LOW_LATENCY", "val", "PERFORMANCE_MODE_POWER_SAVING", "val", "PERFORMANCE_MODE_NONE", "val", "TRANSFER_STREAM", "val", "TRANSFER_STATIC", "val", "AudioProfile", "val", "getAudioProfiles", "val", "getDirectPlaybackSupport", "val", "isDirectPlaybackSupported", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: AudioAttributes = x; val a1: AudioTrack = x; val a2: AudioManager = x; val a3: AudioFormat = x; val a4: CONTENT_TYPE_MUSIC = x; val a5: CONTENT_TYPE_MOVIE = x; val a6: USAGE_MEDIA = x; val a7: USAGE_GAME = x; val a8: Builder = x; val a9: setAudioAttributes = x; val a10: Spatializer = x; val a11: getSpatializer = x; val a12: OnSpatializerStateChangedListener = x; val a13: OnHeadTrackerAvailableListener = x; val a14: canBeSpatialized = x; val a15: getImmersiveAudioLevel = x; val a16: immersiveAudioLevel = x; val a17: getSpatializedChannelMasks = x; val a18: isHeadTrackerAvailable = x; val a19: addOnSpatializerStateChangedListener = x; val a20: removeOnSpatializerStateChangedListener = x; val a21: addOnHeadTrackerAvailableListener = x; val a22: removeOnHeadTrackerAvailableListener = x; val a23: onSpatializerAvailableChanged = x; val a24: onSpatializerEnabledChanged = x; val a25: onHeadTrackerAvailableChanged = x; val a26: SPATIALIZER_IMMERSIVE_LEVEL_NONE = x; val a27: SPATIALIZER_IMMERSIVE_LEVEL_MULTICHANNEL = x; val a28: SPATIALIZER_IMMERSIVE_LEVEL_OTHER = x; val a29: setSpatializationBehavior = x; val a30: getSpatializationBehavior = x; val a31: spatializationBehavior = x; val a32: SPATIALIZATION_BEHAVIOR_AUTO = x; val a33: SPATIALIZATION_BEHAVIOR_NEVER = x; val a34: setIsContentSpatialized = x; val a35: isContentSpatialized = x; val a36: setUsage = x; val a37: setContentType = x; val a38: setAllowedCapturePolicy = x; val a39: getAllowedCapturePolicy = x; val a40: CHANNEL_OUT_MONO = x; val a41: CHANNEL_OUT_STEREO = x; val a42: CHANNEL_OUT_QUAD = x; val a43: CHANNEL_OUT_5POINT1 = x; val a44: CHANNEL_OUT_7POINT1_SURROUND = x; val a45: CHANNEL_OUT_5POINT1POINT2 = x; val a46: CHANNEL_OUT_5POINT1POINT4 = x; val a47: CHANNEL_OUT_7POINT1POINT2 = x; val a48: CHANNEL_OUT_7POINT1POINT4 = x; val a49: CHANNEL_OUT_9POINT1POINT4 = x; val a50: CHANNEL_OUT_9POINT1POINT6 = x; val a51: CHANNEL_OUT_FRONT_LEFT = x; val a52: CHANNEL_OUT_FRONT_RIGHT = x; val a53: CHANNEL_OUT_FRONT_CENTER = x; val a54: CHANNEL_OUT_LOW_FREQUENCY = x; val a55: CHANNEL_OUT_BACK_LEFT = x; val a56: CHANNEL_OUT_BACK_RIGHT = x; val a57: CHANNEL_OUT_BACK_CENTER = x; val a58: CHANNEL_OUT_SIDE_LEFT = x; val a59: CHANNEL_OUT_SIDE_RIGHT = x; val a60: CHANNEL_OUT_FRONT_LEFT_OF_CENTER = x; val a61: CHANNEL_OUT_FRONT_RIGHT_OF_CENTER = x; val a62: CHANNEL_OUT_TOP_FRONT_LEFT = x; val a63: CHANNEL_OUT_TOP_FRONT_CENTER = x; val a64: CHANNEL_OUT_TOP_FRONT_RIGHT = x; val a65: CHANNEL_OUT_TOP_BACK_LEFT = x; val a66: CHANNEL_OUT_TOP_BACK_CENTER = x; val a67: CHANNEL_OUT_TOP_BACK_RIGHT = x; val a68: CHANNEL_OUT_TOP_SIDE_LEFT = x; val a69: CHANNEL_OUT_TOP_SIDE_RIGHT = x; val a70: CHANNEL_OUT_BOTTOM_FRONT_LEFT = x; val a71: CHANNEL_OUT_BOTTOM_FRONT_CENTER = x; val a72: CHANNEL_OUT_BOTTOM_FRONT_RIGHT = x; val a73: CHANNEL_OUT_LOW_FREQUENCY_2 = x; val a74: CHANNEL_OUT_FRONT_WIDE_LEFT = x; val a75: CHANNEL_OUT_FRONT_WIDE_RIGHT = x; val a76: ENCODING_E_AC3_JOC = x; val a77: ENCODING_AC4 = x; val a78: ENCODING_DOLBY_TRUEHD = x; val a79: ENCODING_DTS_HD = x; val a80: ENCODING_DTS_UHD = x; val a81: ENCODING_IEC61937 = x; val a82: setAudioFormat = x; val a83: setBufferSizeInBytes = x; val a84: setTransferMode = x; val a85: setPerformanceMode = x; val a86: setOffloadedPlayback = x; val a87: PERFORMANCE_MODE_LOW_LATENCY = x; val a88: PERFORMANCE_MODE_POWER_SAVING = x; val a89: PERFORMANCE_MODE_NONE = x; val a90: TRANSFER_STREAM = x; val a91: TRANSFER_STATIC = x; val a92: AudioProfile = x; val a93: getAudioProfiles = x; val a94: getDirectPlaybackSupport = x; val a95: isDirectPlaybackSupported = x; val a96: spatial = x; val a97: audio = x; val a98: head = x; val a99: tracker = x; val a100: android = x; val a101: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AudioAttributes = x; val a1: AudioTrack = x; val a2: AudioManager = x; val a3: AudioFormat = x; val a4: CONTENT_TYPE_MUSIC = x; val a5: CONTENT_TYPE_MOVIE = x; val a6: USAGE_MEDIA = x; val a7: USAGE_GAME = x; val a8: Builder = x; val a9: setAudioAttributes = x; val a10: Spatializer = x; val a11: getSpatializer = x; val a12: OnSpatializerStateChangedListener = x; val a13: OnHeadTrackerAvailableListener = x; val a14: canBeSpatialized = x; val a15: getImmersiveAudioLevel = x; val a16: immersiveAudioLevel = x; val a17: getSpatializedChannelMasks = x; val a18: isHeadTrackerAvailable = x; val a19: addOnSpatializerStateChangedListener = x; val a20: removeOnSpatializerStateChangedListener = x; val a21: addOnHeadTrackerAvailableListener = x; val a22: removeOnHeadTrackerAvailableListener = x; val a23: onSpatializerAvailableChanged = x; val a24: onSpatializerEnabledChanged = x; val a25: onHeadTrackerAvailableChanged = x; val a26: SPATIALIZER_IMMERSIVE_LEVEL_NONE = x; val a27: SPATIALIZER_IMMERSIVE_LEVEL_MULTICHANNEL = x; val a28: SPATIALIZER_IMMERSIVE_LEVEL_OTHER = x; val a29: setSpatializationBehavior = x; val a30: getSpatializationBehavior = x; val a31: spatializationBehavior = x; val a32: SPATIALIZATION_BEHAVIOR_AUTO = x; val a33: SPATIALIZATION_BEHAVIOR_NEVER = x; val a34: setIsContentSpatialized = x; val a35: isContentSpatialized = x; val a36: setUsage = x; val a37: setContentType = x; val a38: setAllowedCapturePolicy = x; val a39: getAllowedCapturePolicy = x; val a40: CHANNEL_OUT_MONO = x; val a41: CHANNEL_OUT_STEREO = x; val a42: CHANNEL_OUT_QUAD = x; val a43: CHANNEL_OUT_5POINT1 = x; val a44: CHANNEL_OUT_7POINT1_SURROUND = x; val a45: CHANNEL_OUT_5POINT1POINT2 = x; val a46: CHANNEL_OUT_5POINT1POINT4 = x; val a47: CHANNEL_OUT_7POINT1POINT2 = x; val a48: CHANNEL_OUT_7POINT1POINT4 = x; val a49: CHANNEL_OUT_9POINT1POINT4 = x; val a50: CHANNEL_OUT_9POINT1POINT6 = x; val a51: CHANNEL_OUT_FRONT_LEFT = x; val a52: CHANNEL_OUT_FRONT_RIGHT = x; val a53: CHANNEL_OUT_FRONT_CENTER = x; val a54: CHANNEL_OUT_LOW_FREQUENCY = x; val a55: CHANNEL_OUT_BACK_LEFT = x; val a56: CHANNEL_OUT_BACK_RIGHT = x; val a57: CHANNEL_OUT_BACK_CENTER = x; val a58: CHANNEL_OUT_SIDE_LEFT = x; val a59: CHANNEL_OUT_SIDE_RIGHT = x; val a60: CHANNEL_OUT_FRONT_LEFT_OF_CENTER = x; val a61: CHANNEL_OUT_FRONT_RIGHT_OF_CENTER = x; val a62: CHANNEL_OUT_TOP_FRONT_LEFT = x; val a63: CHANNEL_OUT_TOP_FRONT_CENTER = x; val a64: CHANNEL_OUT_TOP_FRONT_RIGHT = x; val a65: CHANNEL_OUT_TOP_BACK_LEFT = x; val a66: CHANNEL_OUT_TOP_BACK_CENTER = x; val a67: CHANNEL_OUT_TOP_BACK_RIGHT = x; val a68: CHANNEL_OUT_TOP_SIDE_LEFT = x; val a69: CHANNEL_OUT_TOP_SIDE_RIGHT = x; val a70: CHANNEL_OUT_BOTTOM_FRONT_LEFT = x; val a71: CHANNEL_OUT_BOTTOM_FRONT_CENTER = x; val a72: CHANNEL_OUT_BOTTOM_FRONT_RIGHT = x; val a73: CHANNEL_OUT_LOW_FREQUENCY_2 = x; val a74: CHANNEL_OUT_FRONT_WIDE_LEFT = x; val a75: CHANNEL_OUT_FRONT_WIDE_RIGHT = x; val a76: ENCODING_E_AC3_JOC = x; val a77: ENCODING_AC4 = x; val a78: ENCODING_DOLBY_TRUEHD = x; val a79: ENCODING_DTS_HD = x; val a80: ENCODING_DTS_UHD = x; val a81: ENCODING_IEC61937 = x; val a82: setAudioFormat = x; val a83: setBufferSizeInBytes = x; val a84: setTransferMode = x; val a85: setPerformanceMode = x; val a86: setOffloadedPlayback = x; val a87: PERFORMANCE_MODE_LOW_LATENCY = x; val a88: PERFORMANCE_MODE_POWER_SAVING = x; val a89: PERFORMANCE_MODE_NONE = x; val a90: TRANSFER_STREAM = x; val a91: TRANSFER_STATIC = x; val a92: AudioProfile = x; val a93: getAudioProfiles = x; val a94: getDirectPlaybackSupport = x; val a95: isDirectPlaybackSupported = x; val a96: spatial = x; val a97: audio = x; val a98: head = x; val a99: tracker = x; val a100: android = x; val a101: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "isAvailable", "val", "val", "Builder", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: isSpatializerAvailable = x; val a1: isSpatializerEnabled = x; val a2: isHeadTrackerEnabled = x; val a3: setHeadTrackerEnabled = x; val a4: addOnHeadTrackerEnabledChangedListener = x; val a5: removeOnHeadTrackerEnabledChangedListener = x; val a6: OnHeadTrackerEnabledChangedListener = x; val a7: SpatializerState = x; val a8: HeadTrackingMode = x; val a9: HeadTracker = x; val a10: SPATIALIZER_IMMERSIVE_LEVEL_3D = x; val a11: IMMERSIVE_AUDIO_LEVEL_NONE = x; val a12: IMMERSIVE_AUDIO_LEVEL_MULTICHANNEL = x; val a13: IMMERSIVE_AUDIO_LEVEL_3D = x; val a14: isSpatializationBehaviorSupported = x; val a15: DolbyAtmos = x; val a16: spatialAudio = x; val a17: headTracking = x; val a18: spatializer = x; val a19: isAvailable = x; val a20: isEnabled = x; val a21: Builder = x; val a22: ENCODING_MPEGH_BL_L3 = x; val a23: ENCODING_DOLBY_MAT = x; val a24: spatial = x; val a25: audio = x; val a26: head = x; val a27: tracker = x; val a28: android = x; val a29: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: isSpatializerAvailable = x; val a1: isSpatializerEnabled = x; val a2: isHeadTrackerEnabled = x; val a3: setHeadTrackerEnabled = x; val a4: addOnHeadTrackerEnabledChangedListener = x; val a5: removeOnHeadTrackerEnabledChangedListener = x; val a6: OnHeadTrackerEnabledChangedListener = x; val a7: SpatializerState = x; val a8: HeadTrackingMode = x; val a9: HeadTracker = x; val a10: SPATIALIZER_IMMERSIVE_LEVEL_3D = x; val a11: IMMERSIVE_AUDIO_LEVEL_NONE = x; val a12: IMMERSIVE_AUDIO_LEVEL_MULTICHANNEL = x; val a13: IMMERSIVE_AUDIO_LEVEL_3D = x; val a14: isSpatializationBehaviorSupported = x; val a15: DolbyAtmos = x; val a16: spatialAudio = x; val a17: headTracking = x; val a18: spatializer = x; val a19: isAvailable = x; val a20: isEnabled = x; val a21: Builder = x; val a22: ENCODING_MPEGH_BL_L3 = x; val a23: ENCODING_DOLBY_MAT = x; val a24: spatial = x; val a25: audio = x; val a26: head = x; val a27: tracker = x; val a28: android = x; val a29: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("AudioAttributes", "null", "AudioTrack", "null", "AudioManager", "null", "AudioFormat", "null", "CONTENT_TYPE_MUSIC", "null", "CONTENT_TYPE_MOVIE", "null", "USAGE_MEDIA", "null", "USAGE_GAME", "null", "Builder", "null", "setAudioAttributes", "null", "Spatializer", "null", "getSpatializer", "null", "OnSpatializerStateChangedListener", "null", "OnHeadTrackerAvailableListener", "null", "canBeSpatialized", "null", "getImmersiveAudioLevel", "null", "immersiveAudioLevel", "null", "getSpatializedChannelMasks", "null", "isHeadTrackerAvailable", "null", "addOnSpatializerStateChangedListener", "null", "removeOnSpatializerStateChangedListener", "null", "addOnHeadTrackerAvailableListener", "null", "removeOnHeadTrackerAvailableListener", "null", "onSpatializerAvailableChanged", "null", "onSpatializerEnabledChanged", "null", "onHeadTrackerAvailableChanged", "null", "SPATIALIZER_IMMERSIVE_LEVEL_NONE", "null", "SPATIALIZER_IMMERSIVE_LEVEL_MULTICHANNEL", "null", "SPATIALIZER_IMMERSIVE_LEVEL_OTHER", "null", "setSpatializationBehavior", "null", "getSpatializationBehavior", "null", "spatializationBehavior", "null", "SPATIALIZATION_BEHAVIOR_AUTO", "null", "SPATIALIZATION_BEHAVIOR_NEVER", "null", "setIsContentSpatialized", "null", "isContentSpatialized", "null", "setUsage", "null", "setContentType", "null", "setAllowedCapturePolicy", "null", "getAllowedCapturePolicy", "null", "CHANNEL_OUT_MONO", "null", "CHANNEL_OUT_STEREO", "null", "CHANNEL_OUT_QUAD", "null", "CHANNEL_OUT_5POINT1", "null", "CHANNEL_OUT_7POINT1_SURROUND", "null", "CHANNEL_OUT_5POINT1POINT2", "null", "CHANNEL_OUT_5POINT1POINT4", "null", "CHANNEL_OUT_7POINT1POINT2", "null", "CHANNEL_OUT_7POINT1POINT4", "null", "CHANNEL_OUT_9POINT1POINT4", "null", "CHANNEL_OUT_9POINT1POINT6", "null", "CHANNEL_OUT_FRONT_LEFT", "null", "CHANNEL_OUT_FRONT_RIGHT", "null", "CHANNEL_OUT_FRONT_CENTER", "null", "CHANNEL_OUT_LOW_FREQUENCY", "null", "CHANNEL_OUT_BACK_LEFT", "null", "CHANNEL_OUT_BACK_RIGHT", "null", "CHANNEL_OUT_BACK_CENTER", "null", "CHANNEL_OUT_SIDE_LEFT", "null", "CHANNEL_OUT_SIDE_RIGHT", "null", "CHANNEL_OUT_FRONT_LEFT_OF_CENTER", "null", "CHANNEL_OUT_FRONT_RIGHT_OF_CENTER", "null", "CHANNEL_OUT_TOP_FRONT_LEFT", "null", "CHANNEL_OUT_TOP_FRONT_CENTER", "null", "CHANNEL_OUT_TOP_FRONT_RIGHT", "null", "CHANNEL_OUT_TOP_BACK_LEFT", "null", "CHANNEL_OUT_TOP_BACK_CENTER", "null", "CHANNEL_OUT_TOP_BACK_RIGHT", "null", "CHANNEL_OUT_TOP_SIDE_LEFT", "null", "CHANNEL_OUT_TOP_SIDE_RIGHT", "null", "CHANNEL_OUT_BOTTOM_FRONT_LEFT", "null", "CHANNEL_OUT_BOTTOM_FRONT_CENTER", "null", "CHANNEL_OUT_BOTTOM_FRONT_RIGHT", "null", "CHANNEL_OUT_LOW_FREQUENCY_2", "null", "CHANNEL_OUT_FRONT_WIDE_LEFT", "null", "CHANNEL_OUT_FRONT_WIDE_RIGHT", "null", "ENCODING_E_AC3_JOC", "null", "ENCODING_AC4", "null", "ENCODING_DOLBY_TRUEHD", "null", "ENCODING_DTS_HD", "null", "ENCODING_DTS_UHD", "null", "ENCODING_IEC61937", "null", "setAudioFormat", "null", "setBufferSizeInBytes", "null", "setTransferMode", "null", "setPerformanceMode", "null", "setOffloadedPlayback", "null", "PERFORMANCE_MODE_LOW_LATENCY", "null", "PERFORMANCE_MODE_POWER_SAVING", "null", "PERFORMANCE_MODE_NONE", "null", "TRANSFER_STREAM", "null", "TRANSFER_STATIC", "null", "AudioProfile", "null", "getAudioProfiles", "null", "getDirectPlaybackSupport", "null", "isDirectPlaybackSupported", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("AudioAttributes a0 = null; AudioTrack a1 = null; AudioManager a2 = null; AudioFormat a3 = null; CONTENT_TYPE_MUSIC a4 = null; CONTENT_TYPE_MOVIE a5 = null; USAGE_MEDIA a6 = null; USAGE_GAME a7 = null; Builder a8 = null; setAudioAttributes a9 = null; Spatializer a10 = null; getSpatializer a11 = null; OnSpatializerStateChangedListener a12 = null; OnHeadTrackerAvailableListener a13 = null; canBeSpatialized a14 = null; getImmersiveAudioLevel a15 = null; immersiveAudioLevel a16 = null; getSpatializedChannelMasks a17 = null; isHeadTrackerAvailable a18 = null; addOnSpatializerStateChangedListener a19 = null; removeOnSpatializerStateChangedListener a20 = null; addOnHeadTrackerAvailableListener a21 = null; removeOnHeadTrackerAvailableListener a22 = null; onSpatializerAvailableChanged a23 = null; onSpatializerEnabledChanged a24 = null; onHeadTrackerAvailableChanged a25 = null; SPATIALIZER_IMMERSIVE_LEVEL_NONE a26 = null; SPATIALIZER_IMMERSIVE_LEVEL_MULTICHANNEL a27 = null; SPATIALIZER_IMMERSIVE_LEVEL_OTHER a28 = null; setSpatializationBehavior a29 = null; getSpatializationBehavior a30 = null; spatializationBehavior a31 = null; SPATIALIZATION_BEHAVIOR_AUTO a32 = null; SPATIALIZATION_BEHAVIOR_NEVER a33 = null; setIsContentSpatialized a34 = null; isContentSpatialized a35 = null; setUsage a36 = null; setContentType a37 = null; setAllowedCapturePolicy a38 = null; getAllowedCapturePolicy a39 = null; CHANNEL_OUT_MONO a40 = null; CHANNEL_OUT_STEREO a41 = null; CHANNEL_OUT_QUAD a42 = null; CHANNEL_OUT_5POINT1 a43 = null; CHANNEL_OUT_7POINT1_SURROUND a44 = null; CHANNEL_OUT_5POINT1POINT2 a45 = null; CHANNEL_OUT_5POINT1POINT4 a46 = null; CHANNEL_OUT_7POINT1POINT2 a47 = null; CHANNEL_OUT_7POINT1POINT4 a48 = null; CHANNEL_OUT_9POINT1POINT4 a49 = null; CHANNEL_OUT_9POINT1POINT6 a50 = null; CHANNEL_OUT_FRONT_LEFT a51 = null; CHANNEL_OUT_FRONT_RIGHT a52 = null; CHANNEL_OUT_FRONT_CENTER a53 = null; CHANNEL_OUT_LOW_FREQUENCY a54 = null; CHANNEL_OUT_BACK_LEFT a55 = null; CHANNEL_OUT_BACK_RIGHT a56 = null; CHANNEL_OUT_BACK_CENTER a57 = null; CHANNEL_OUT_SIDE_LEFT a58 = null; CHANNEL_OUT_SIDE_RIGHT a59 = null; CHANNEL_OUT_FRONT_LEFT_OF_CENTER a60 = null; CHANNEL_OUT_FRONT_RIGHT_OF_CENTER a61 = null; CHANNEL_OUT_TOP_FRONT_LEFT a62 = null; CHANNEL_OUT_TOP_FRONT_CENTER a63 = null; CHANNEL_OUT_TOP_FRONT_RIGHT a64 = null; CHANNEL_OUT_TOP_BACK_LEFT a65 = null; CHANNEL_OUT_TOP_BACK_CENTER a66 = null; CHANNEL_OUT_TOP_BACK_RIGHT a67 = null; CHANNEL_OUT_TOP_SIDE_LEFT a68 = null; CHANNEL_OUT_TOP_SIDE_RIGHT a69 = null; CHANNEL_OUT_BOTTOM_FRONT_LEFT a70 = null; CHANNEL_OUT_BOTTOM_FRONT_CENTER a71 = null; CHANNEL_OUT_BOTTOM_FRONT_RIGHT a72 = null; CHANNEL_OUT_LOW_FREQUENCY_2 a73 = null; CHANNEL_OUT_FRONT_WIDE_LEFT a74 = null; CHANNEL_OUT_FRONT_WIDE_RIGHT a75 = null; ENCODING_E_AC3_JOC a76 = null; ENCODING_AC4 a77 = null; ENCODING_DOLBY_TRUEHD a78 = null; ENCODING_DTS_HD a79 = null; ENCODING_DTS_UHD a80 = null; ENCODING_IEC61937 a81 = null; setAudioFormat a82 = null; setBufferSizeInBytes a83 = null; setTransferMode a84 = null; setPerformanceMode a85 = null; setOffloadedPlayback a86 = null; PERFORMANCE_MODE_LOW_LATENCY a87 = null; PERFORMANCE_MODE_POWER_SAVING a88 = null; PERFORMANCE_MODE_NONE a89 = null; TRANSFER_STREAM a90 = null; TRANSFER_STATIC a91 = null; AudioProfile a92 = null; getAudioProfiles a93 = null; getDirectPlaybackSupport a94 = null; isDirectPlaybackSupported a95 = null; spatial a96 = null; audio a97 = null; head a98 = null; tracker a99 = null; android a100 = null; androidx a101 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("AudioAttributes a0 = null; AudioTrack a1 = null; AudioManager a2 = null; AudioFormat a3 = null; CONTENT_TYPE_MUSIC a4 = null; CONTENT_TYPE_MOVIE a5 = null; USAGE_MEDIA a6 = null; USAGE_GAME a7 = null; Builder a8 = null; setAudioAttributes a9 = null; Spatializer a10 = null; getSpatializer a11 = null; OnSpatializerStateChangedListener a12 = null; OnHeadTrackerAvailableListener a13 = null; canBeSpatialized a14 = null; getImmersiveAudioLevel a15 = null; immersiveAudioLevel a16 = null; getSpatializedChannelMasks a17 = null; isHeadTrackerAvailable a18 = null; addOnSpatializerStateChangedListener a19 = null; removeOnSpatializerStateChangedListener a20 = null; addOnHeadTrackerAvailableListener a21 = null; removeOnHeadTrackerAvailableListener a22 = null; onSpatializerAvailableChanged a23 = null; onSpatializerEnabledChanged a24 = null; onHeadTrackerAvailableChanged a25 = null; SPATIALIZER_IMMERSIVE_LEVEL_NONE a26 = null; SPATIALIZER_IMMERSIVE_LEVEL_MULTICHANNEL a27 = null; SPATIALIZER_IMMERSIVE_LEVEL_OTHER a28 = null; setSpatializationBehavior a29 = null; getSpatializationBehavior a30 = null; spatializationBehavior a31 = null; SPATIALIZATION_BEHAVIOR_AUTO a32 = null; SPATIALIZATION_BEHAVIOR_NEVER a33 = null; setIsContentSpatialized a34 = null; isContentSpatialized a35 = null; setUsage a36 = null; setContentType a37 = null; setAllowedCapturePolicy a38 = null; getAllowedCapturePolicy a39 = null; CHANNEL_OUT_MONO a40 = null; CHANNEL_OUT_STEREO a41 = null; CHANNEL_OUT_QUAD a42 = null; CHANNEL_OUT_5POINT1 a43 = null; CHANNEL_OUT_7POINT1_SURROUND a44 = null; CHANNEL_OUT_5POINT1POINT2 a45 = null; CHANNEL_OUT_5POINT1POINT4 a46 = null; CHANNEL_OUT_7POINT1POINT2 a47 = null; CHANNEL_OUT_7POINT1POINT4 a48 = null; CHANNEL_OUT_9POINT1POINT4 a49 = null; CHANNEL_OUT_9POINT1POINT6 a50 = null; CHANNEL_OUT_FRONT_LEFT a51 = null; CHANNEL_OUT_FRONT_RIGHT a52 = null; CHANNEL_OUT_FRONT_CENTER a53 = null; CHANNEL_OUT_LOW_FREQUENCY a54 = null; CHANNEL_OUT_BACK_LEFT a55 = null; CHANNEL_OUT_BACK_RIGHT a56 = null; CHANNEL_OUT_BACK_CENTER a57 = null; CHANNEL_OUT_SIDE_LEFT a58 = null; CHANNEL_OUT_SIDE_RIGHT a59 = null; CHANNEL_OUT_FRONT_LEFT_OF_CENTER a60 = null; CHANNEL_OUT_FRONT_RIGHT_OF_CENTER a61 = null; CHANNEL_OUT_TOP_FRONT_LEFT a62 = null; CHANNEL_OUT_TOP_FRONT_CENTER a63 = null; CHANNEL_OUT_TOP_FRONT_RIGHT a64 = null; CHANNEL_OUT_TOP_BACK_LEFT a65 = null; CHANNEL_OUT_TOP_BACK_CENTER a66 = null; CHANNEL_OUT_TOP_BACK_RIGHT a67 = null; CHANNEL_OUT_TOP_SIDE_LEFT a68 = null; CHANNEL_OUT_TOP_SIDE_RIGHT a69 = null; CHANNEL_OUT_BOTTOM_FRONT_LEFT a70 = null; CHANNEL_OUT_BOTTOM_FRONT_CENTER a71 = null; CHANNEL_OUT_BOTTOM_FRONT_RIGHT a72 = null; CHANNEL_OUT_LOW_FREQUENCY_2 a73 = null; CHANNEL_OUT_FRONT_WIDE_LEFT a74 = null; CHANNEL_OUT_FRONT_WIDE_RIGHT a75 = null; ENCODING_E_AC3_JOC a76 = null; ENCODING_AC4 a77 = null; ENCODING_DOLBY_TRUEHD a78 = null; ENCODING_DTS_HD a79 = null; ENCODING_DTS_UHD a80 = null; ENCODING_IEC61937 a81 = null; setAudioFormat a82 = null; setBufferSizeInBytes a83 = null; setTransferMode a84 = null; setPerformanceMode a85 = null; setOffloadedPlayback a86 = null; PERFORMANCE_MODE_LOW_LATENCY a87 = null; PERFORMANCE_MODE_POWER_SAVING a88 = null; PERFORMANCE_MODE_NONE a89 = null; TRANSFER_STREAM a90 = null; TRANSFER_STATIC a91 = null; AudioProfile a92 = null; getAudioProfiles a93 = null; getDirectPlaybackSupport a94 = null; isDirectPlaybackSupported a95 = null; spatial a96 = null; audio a97 = null; head a98 = null; tracker a99 = null; android a100 = null; androidx a101 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "isAvailable", "null", "null", "Builder", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("isSpatializerAvailable a0 = null; isSpatializerEnabled a1 = null; isHeadTrackerEnabled a2 = null; setHeadTrackerEnabled a3 = null; addOnHeadTrackerEnabledChangedListener a4 = null; removeOnHeadTrackerEnabledChangedListener a5 = null; OnHeadTrackerEnabledChangedListener a6 = null; SpatializerState a7 = null; HeadTrackingMode a8 = null; HeadTracker a9 = null; SPATIALIZER_IMMERSIVE_LEVEL_3D a10 = null; IMMERSIVE_AUDIO_LEVEL_NONE a11 = null; IMMERSIVE_AUDIO_LEVEL_MULTICHANNEL a12 = null; IMMERSIVE_AUDIO_LEVEL_3D a13 = null; isSpatializationBehaviorSupported a14 = null; DolbyAtmos a15 = null; spatialAudio a16 = null; headTracking a17 = null; spatializer a18 = null; isAvailable a19 = null; isEnabled a20 = null; Builder a21 = null; ENCODING_MPEGH_BL_L3 a22 = null; ENCODING_DOLBY_MAT a23 = null; spatial a24 = null; audio a25 = null; head a26 = null; tracker a27 = null; android a28 = null; androidx a29 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("isSpatializerAvailable a0 = null; isSpatializerEnabled a1 = null; isHeadTrackerEnabled a2 = null; setHeadTrackerEnabled a3 = null; addOnHeadTrackerEnabledChangedListener a4 = null; removeOnHeadTrackerEnabledChangedListener a5 = null; OnHeadTrackerEnabledChangedListener a6 = null; SpatializerState a7 = null; HeadTrackingMode a8 = null; HeadTracker a9 = null; SPATIALIZER_IMMERSIVE_LEVEL_3D a10 = null; IMMERSIVE_AUDIO_LEVEL_NONE a11 = null; IMMERSIVE_AUDIO_LEVEL_MULTICHANNEL a12 = null; IMMERSIVE_AUDIO_LEVEL_3D a13 = null; isSpatializationBehaviorSupported a14 = null; DolbyAtmos a15 = null; spatialAudio a16 = null; headTracking a17 = null; spatializer a18 = null; isAvailable a19 = null; isEnabled a20 = null; Builder a21 = null; ENCODING_MPEGH_BL_L3 a22 = null; ENCODING_DOLBY_MAT a23 = null; spatial a24 = null; audio a25 = null; head a26 = null; tracker a27 = null; android a28 = null; androidx a29 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "AudioAttributes", "null", "val", "AudioTrack", "null", "val", "AudioManager", "null", "val", "AudioFormat", "null", "val", "CONTENT_TYPE_MUSIC", "null", "val", "CONTENT_TYPE_MOVIE", "null", "val", "USAGE_MEDIA", "null", "val", "USAGE_GAME", "null", "val", "Builder", "null", "val", "setAudioAttributes", "null", "val", "Spatializer", "null", "val", "getSpatializer", "null", "val", "OnSpatializerStateChangedListener", "null", "val", "OnHeadTrackerAvailableListener", "null", "val", "canBeSpatialized", "null", "val", "getImmersiveAudioLevel", "null", "val", "immersiveAudioLevel", "null", "val", "getSpatializedChannelMasks", "null", "val", "isHeadTrackerAvailable", "null", "val", "addOnSpatializerStateChangedListener", "null", "val", "removeOnSpatializerStateChangedListener", "null", "val", "addOnHeadTrackerAvailableListener", "null", "val", "removeOnHeadTrackerAvailableListener", "null", "val", "onSpatializerAvailableChanged", "null", "val", "onSpatializerEnabledChanged", "null", "val", "onHeadTrackerAvailableChanged", "null", "val", "SPATIALIZER_IMMERSIVE_LEVEL_NONE", "null", "val", "SPATIALIZER_IMMERSIVE_LEVEL_MULTICHANNEL", "null", "val", "SPATIALIZER_IMMERSIVE_LEVEL_OTHER", "null", "val", "setSpatializationBehavior", "null", "val", "getSpatializationBehavior", "null", "val", "spatializationBehavior", "null", "val", "SPATIALIZATION_BEHAVIOR_AUTO", "null", "val", "SPATIALIZATION_BEHAVIOR_NEVER", "null", "val", "setIsContentSpatialized", "null", "val", "isContentSpatialized", "null", "val", "setUsage", "null", "val", "setContentType", "null", "val", "setAllowedCapturePolicy", "null", "val", "getAllowedCapturePolicy", "null", "val", "CHANNEL_OUT_MONO", "null", "val", "CHANNEL_OUT_STEREO", "null", "val", "CHANNEL_OUT_QUAD", "null", "val", "CHANNEL_OUT_5POINT1", "null", "val", "CHANNEL_OUT_7POINT1_SURROUND", "null", "val", "CHANNEL_OUT_5POINT1POINT2", "null", "val", "CHANNEL_OUT_5POINT1POINT4", "null", "val", "CHANNEL_OUT_7POINT1POINT2", "null", "val", "CHANNEL_OUT_7POINT1POINT4", "null", "val", "CHANNEL_OUT_9POINT1POINT4", "null", "val", "CHANNEL_OUT_9POINT1POINT6", "null", "val", "CHANNEL_OUT_FRONT_LEFT", "null", "val", "CHANNEL_OUT_FRONT_RIGHT", "null", "val", "CHANNEL_OUT_FRONT_CENTER", "null", "val", "CHANNEL_OUT_LOW_FREQUENCY", "null", "val", "CHANNEL_OUT_BACK_LEFT", "null", "val", "CHANNEL_OUT_BACK_RIGHT", "null", "val", "CHANNEL_OUT_BACK_CENTER", "null", "val", "CHANNEL_OUT_SIDE_LEFT", "null", "val", "CHANNEL_OUT_SIDE_RIGHT", "null", "val", "CHANNEL_OUT_FRONT_LEFT_OF_CENTER", "null", "val", "CHANNEL_OUT_FRONT_RIGHT_OF_CENTER", "null", "val", "CHANNEL_OUT_TOP_FRONT_LEFT", "null", "val", "CHANNEL_OUT_TOP_FRONT_CENTER", "null", "val", "CHANNEL_OUT_TOP_FRONT_RIGHT", "null", "val", "CHANNEL_OUT_TOP_BACK_LEFT", "null", "val", "CHANNEL_OUT_TOP_BACK_CENTER", "null", "val", "CHANNEL_OUT_TOP_BACK_RIGHT", "null", "val", "CHANNEL_OUT_TOP_SIDE_LEFT", "null", "val", "CHANNEL_OUT_TOP_SIDE_RIGHT", "null", "val", "CHANNEL_OUT_BOTTOM_FRONT_LEFT", "null", "val", "CHANNEL_OUT_BOTTOM_FRONT_CENTER", "null", "val", "CHANNEL_OUT_BOTTOM_FRONT_RIGHT", "null", "val", "CHANNEL_OUT_LOW_FREQUENCY_2", "null", "val", "CHANNEL_OUT_FRONT_WIDE_LEFT", "null", "val", "CHANNEL_OUT_FRONT_WIDE_RIGHT", "null", "val", "ENCODING_E_AC3_JOC", "null", "val", "ENCODING_AC4", "null", "val", "ENCODING_DOLBY_TRUEHD", "null", "val", "ENCODING_DTS_HD", "null", "val", "ENCODING_DTS_UHD", "null", "val", "ENCODING_IEC61937", "null", "val", "setAudioFormat", "null", "val", "setBufferSizeInBytes", "null", "val", "setTransferMode", "null", "val", "setPerformanceMode", "null", "val", "setOffloadedPlayback", "null", "val", "PERFORMANCE_MODE_LOW_LATENCY", "null", "val", "PERFORMANCE_MODE_POWER_SAVING", "null", "val", "PERFORMANCE_MODE_NONE", "null", "val", "TRANSFER_STREAM", "null", "val", "TRANSFER_STATIC", "null", "val", "AudioProfile", "null", "val", "getAudioProfiles", "null", "val", "getDirectPlaybackSupport", "null", "val", "isDirectPlaybackSupported", "null", "val", "null", "val", "null", "val", "head", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: AudioAttributes = null; val a1: AudioTrack = null; val a2: AudioManager = null; val a3: AudioFormat = null; val a4: CONTENT_TYPE_MUSIC = null; val a5: CONTENT_TYPE_MOVIE = null; val a6: USAGE_MEDIA = null; val a7: USAGE_GAME = null; val a8: Builder = null; val a9: setAudioAttributes = null; val a10: Spatializer = null; val a11: getSpatializer = null; val a12: OnSpatializerStateChangedListener = null; val a13: OnHeadTrackerAvailableListener = null; val a14: canBeSpatialized = null; val a15: getImmersiveAudioLevel = null; val a16: immersiveAudioLevel = null; val a17: getSpatializedChannelMasks = null; val a18: isHeadTrackerAvailable = null; val a19: addOnSpatializerStateChangedListener = null; val a20: removeOnSpatializerStateChangedListener = null; val a21: addOnHeadTrackerAvailableListener = null; val a22: removeOnHeadTrackerAvailableListener = null; val a23: onSpatializerAvailableChanged = null; val a24: onSpatializerEnabledChanged = null; val a25: onHeadTrackerAvailableChanged = null; val a26: SPATIALIZER_IMMERSIVE_LEVEL_NONE = null; val a27: SPATIALIZER_IMMERSIVE_LEVEL_MULTICHANNEL = null; val a28: SPATIALIZER_IMMERSIVE_LEVEL_OTHER = null; val a29: setSpatializationBehavior = null; val a30: getSpatializationBehavior = null; val a31: spatializationBehavior = null; val a32: SPATIALIZATION_BEHAVIOR_AUTO = null; val a33: SPATIALIZATION_BEHAVIOR_NEVER = null; val a34: setIsContentSpatialized = null; val a35: isContentSpatialized = null; val a36: setUsage = null; val a37: setContentType = null; val a38: setAllowedCapturePolicy = null; val a39: getAllowedCapturePolicy = null; val a40: CHANNEL_OUT_MONO = null; val a41: CHANNEL_OUT_STEREO = null; val a42: CHANNEL_OUT_QUAD = null; val a43: CHANNEL_OUT_5POINT1 = null; val a44: CHANNEL_OUT_7POINT1_SURROUND = null; val a45: CHANNEL_OUT_5POINT1POINT2 = null; val a46: CHANNEL_OUT_5POINT1POINT4 = null; val a47: CHANNEL_OUT_7POINT1POINT2 = null; val a48: CHANNEL_OUT_7POINT1POINT4 = null; val a49: CHANNEL_OUT_9POINT1POINT4 = null; val a50: CHANNEL_OUT_9POINT1POINT6 = null; val a51: CHANNEL_OUT_FRONT_LEFT = null; val a52: CHANNEL_OUT_FRONT_RIGHT = null; val a53: CHANNEL_OUT_FRONT_CENTER = null; val a54: CHANNEL_OUT_LOW_FREQUENCY = null; val a55: CHANNEL_OUT_BACK_LEFT = null; val a56: CHANNEL_OUT_BACK_RIGHT = null; val a57: CHANNEL_OUT_BACK_CENTER = null; val a58: CHANNEL_OUT_SIDE_LEFT = null; val a59: CHANNEL_OUT_SIDE_RIGHT = null; val a60: CHANNEL_OUT_FRONT_LEFT_OF_CENTER = null; val a61: CHANNEL_OUT_FRONT_RIGHT_OF_CENTER = null; val a62: CHANNEL_OUT_TOP_FRONT_LEFT = null; val a63: CHANNEL_OUT_TOP_FRONT_CENTER = null; val a64: CHANNEL_OUT_TOP_FRONT_RIGHT = null; val a65: CHANNEL_OUT_TOP_BACK_LEFT = null; val a66: CHANNEL_OUT_TOP_BACK_CENTER = null; val a67: CHANNEL_OUT_TOP_BACK_RIGHT = null; val a68: CHANNEL_OUT_TOP_SIDE_LEFT = null; val a69: CHANNEL_OUT_TOP_SIDE_RIGHT = null; val a70: CHANNEL_OUT_BOTTOM_FRONT_LEFT = null; val a71: CHANNEL_OUT_BOTTOM_FRONT_CENTER = null; val a72: CHANNEL_OUT_BOTTOM_FRONT_RIGHT = null; val a73: CHANNEL_OUT_LOW_FREQUENCY_2 = null; val a74: CHANNEL_OUT_FRONT_WIDE_LEFT = null; val a75: CHANNEL_OUT_FRONT_WIDE_RIGHT = null; val a76: ENCODING_E_AC3_JOC = null; val a77: ENCODING_AC4 = null; val a78: ENCODING_DOLBY_TRUEHD = null; val a79: ENCODING_DTS_HD = null; val a80: ENCODING_DTS_UHD = null; val a81: ENCODING_IEC61937 = null; val a82: setAudioFormat = null; val a83: setBufferSizeInBytes = null; val a84: setTransferMode = null; val a85: setPerformanceMode = null; val a86: setOffloadedPlayback = null; val a87: PERFORMANCE_MODE_LOW_LATENCY = null; val a88: PERFORMANCE_MODE_POWER_SAVING = null; val a89: PERFORMANCE_MODE_NONE = null; val a90: TRANSFER_STREAM = null; val a91: TRANSFER_STATIC = null; val a92: AudioProfile = null; val a93: getAudioProfiles = null; val a94: getDirectPlaybackSupport = null; val a95: isDirectPlaybackSupported = null; val a96: spatial = null; val a97: audio = null; val a98: head = null; val a99: tracker = null; val a100: android = null; val a101: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AudioAttributes = null; val a1: AudioTrack = null; val a2: AudioManager = null; val a3: AudioFormat = null; val a4: CONTENT_TYPE_MUSIC = null; val a5: CONTENT_TYPE_MOVIE = null; val a6: USAGE_MEDIA = null; val a7: USAGE_GAME = null; val a8: Builder = null; val a9: setAudioAttributes = null; val a10: Spatializer = null; val a11: getSpatializer = null; val a12: OnSpatializerStateChangedListener = null; val a13: OnHeadTrackerAvailableListener = null; val a14: canBeSpatialized = null; val a15: getImmersiveAudioLevel = null; val a16: immersiveAudioLevel = null; val a17: getSpatializedChannelMasks = null; val a18: isHeadTrackerAvailable = null; val a19: addOnSpatializerStateChangedListener = null; val a20: removeOnSpatializerStateChangedListener = null; val a21: addOnHeadTrackerAvailableListener = null; val a22: removeOnHeadTrackerAvailableListener = null; val a23: onSpatializerAvailableChanged = null; val a24: onSpatializerEnabledChanged = null; val a25: onHeadTrackerAvailableChanged = null; val a26: SPATIALIZER_IMMERSIVE_LEVEL_NONE = null; val a27: SPATIALIZER_IMMERSIVE_LEVEL_MULTICHANNEL = null; val a28: SPATIALIZER_IMMERSIVE_LEVEL_OTHER = null; val a29: setSpatializationBehavior = null; val a30: getSpatializationBehavior = null; val a31: spatializationBehavior = null; val a32: SPATIALIZATION_BEHAVIOR_AUTO = null; val a33: SPATIALIZATION_BEHAVIOR_NEVER = null; val a34: setIsContentSpatialized = null; val a35: isContentSpatialized = null; val a36: setUsage = null; val a37: setContentType = null; val a38: setAllowedCapturePolicy = null; val a39: getAllowedCapturePolicy = null; val a40: CHANNEL_OUT_MONO = null; val a41: CHANNEL_OUT_STEREO = null; val a42: CHANNEL_OUT_QUAD = null; val a43: CHANNEL_OUT_5POINT1 = null; val a44: CHANNEL_OUT_7POINT1_SURROUND = null; val a45: CHANNEL_OUT_5POINT1POINT2 = null; val a46: CHANNEL_OUT_5POINT1POINT4 = null; val a47: CHANNEL_OUT_7POINT1POINT2 = null; val a48: CHANNEL_OUT_7POINT1POINT4 = null; val a49: CHANNEL_OUT_9POINT1POINT4 = null; val a50: CHANNEL_OUT_9POINT1POINT6 = null; val a51: CHANNEL_OUT_FRONT_LEFT = null; val a52: CHANNEL_OUT_FRONT_RIGHT = null; val a53: CHANNEL_OUT_FRONT_CENTER = null; val a54: CHANNEL_OUT_LOW_FREQUENCY = null; val a55: CHANNEL_OUT_BACK_LEFT = null; val a56: CHANNEL_OUT_BACK_RIGHT = null; val a57: CHANNEL_OUT_BACK_CENTER = null; val a58: CHANNEL_OUT_SIDE_LEFT = null; val a59: CHANNEL_OUT_SIDE_RIGHT = null; val a60: CHANNEL_OUT_FRONT_LEFT_OF_CENTER = null; val a61: CHANNEL_OUT_FRONT_RIGHT_OF_CENTER = null; val a62: CHANNEL_OUT_TOP_FRONT_LEFT = null; val a63: CHANNEL_OUT_TOP_FRONT_CENTER = null; val a64: CHANNEL_OUT_TOP_FRONT_RIGHT = null; val a65: CHANNEL_OUT_TOP_BACK_LEFT = null; val a66: CHANNEL_OUT_TOP_BACK_CENTER = null; val a67: CHANNEL_OUT_TOP_BACK_RIGHT = null; val a68: CHANNEL_OUT_TOP_SIDE_LEFT = null; val a69: CHANNEL_OUT_TOP_SIDE_RIGHT = null; val a70: CHANNEL_OUT_BOTTOM_FRONT_LEFT = null; val a71: CHANNEL_OUT_BOTTOM_FRONT_CENTER = null; val a72: CHANNEL_OUT_BOTTOM_FRONT_RIGHT = null; val a73: CHANNEL_OUT_LOW_FREQUENCY_2 = null; val a74: CHANNEL_OUT_FRONT_WIDE_LEFT = null; val a75: CHANNEL_OUT_FRONT_WIDE_RIGHT = null; val a76: ENCODING_E_AC3_JOC = null; val a77: ENCODING_AC4 = null; val a78: ENCODING_DOLBY_TRUEHD = null; val a79: ENCODING_DTS_HD = null; val a80: ENCODING_DTS_UHD = null; val a81: ENCODING_IEC61937 = null; val a82: setAudioFormat = null; val a83: setBufferSizeInBytes = null; val a84: setTransferMode = null; val a85: setPerformanceMode = null; val a86: setOffloadedPlayback = null; val a87: PERFORMANCE_MODE_LOW_LATENCY = null; val a88: PERFORMANCE_MODE_POWER_SAVING = null; val a89: PERFORMANCE_MODE_NONE = null; val a90: TRANSFER_STREAM = null; val a91: TRANSFER_STATIC = null; val a92: AudioProfile = null; val a93: getAudioProfiles = null; val a94: getDirectPlaybackSupport = null; val a95: isDirectPlaybackSupported = null; val a96: spatial = null; val a97: audio = null; val a98: head = null; val a99: tracker = null; val a100: android = null; val a101: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "isAvailable", "null", "val", "null", "val", "Builder", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "head", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: isSpatializerAvailable = null; val a1: isSpatializerEnabled = null; val a2: isHeadTrackerEnabled = null; val a3: setHeadTrackerEnabled = null; val a4: addOnHeadTrackerEnabledChangedListener = null; val a5: removeOnHeadTrackerEnabledChangedListener = null; val a6: OnHeadTrackerEnabledChangedListener = null; val a7: SpatializerState = null; val a8: HeadTrackingMode = null; val a9: HeadTracker = null; val a10: SPATIALIZER_IMMERSIVE_LEVEL_3D = null; val a11: IMMERSIVE_AUDIO_LEVEL_NONE = null; val a12: IMMERSIVE_AUDIO_LEVEL_MULTICHANNEL = null; val a13: IMMERSIVE_AUDIO_LEVEL_3D = null; val a14: isSpatializationBehaviorSupported = null; val a15: DolbyAtmos = null; val a16: spatialAudio = null; val a17: headTracking = null; val a18: spatializer = null; val a19: isAvailable = null; val a20: isEnabled = null; val a21: Builder = null; val a22: ENCODING_MPEGH_BL_L3 = null; val a23: ENCODING_DOLBY_MAT = null; val a24: spatial = null; val a25: audio = null; val a26: head = null; val a27: tracker = null; val a28: android = null; val a29: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: isSpatializerAvailable = null; val a1: isSpatializerEnabled = null; val a2: isHeadTrackerEnabled = null; val a3: setHeadTrackerEnabled = null; val a4: addOnHeadTrackerEnabledChangedListener = null; val a5: removeOnHeadTrackerEnabledChangedListener = null; val a6: OnHeadTrackerEnabledChangedListener = null; val a7: SpatializerState = null; val a8: HeadTrackingMode = null; val a9: HeadTracker = null; val a10: SPATIALIZER_IMMERSIVE_LEVEL_3D = null; val a11: IMMERSIVE_AUDIO_LEVEL_NONE = null; val a12: IMMERSIVE_AUDIO_LEVEL_MULTICHANNEL = null; val a13: IMMERSIVE_AUDIO_LEVEL_3D = null; val a14: isSpatializationBehaviorSupported = null; val a15: DolbyAtmos = null; val a16: spatialAudio = null; val a17: headTracking = null; val a18: spatializer = null; val a19: isAvailable = null; val a20: isEnabled = null; val a21: Builder = null; val a22: ENCODING_MPEGH_BL_L3 = null; val a23: ENCODING_DOLBY_MAT = null; val a24: spatial = null; val a25: audio = null; val a26: head = null; val a27: tracker = null; val a28: android = null; val a29: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun spatial422JsSwiftGroovyObjc() {
        // v0.1.422 spatial audit: JS Spatializer stays plain and window dyes as before, Swift Spatializer stays plain, Groovy isHeadTrackerAvailable dyes, ObjC Spatializer stays plain.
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
            keywords("const a0 = Spatializer; const a1 = window; const a2 = navigator; const a3 = spatial; const a4 = audio; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = Spatializer; const a1 = window; const a2 = navigator; const a3 = spatial; const a4 = audio; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = Spatializer; const a1 = window; const a2 = navigator; const a3 = spatial; const a4 = audio; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = Spatializer; const a1 = window; const a2 = navigator; const a3 = spatial; const a4 = audio; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: Spatializer = x; let a1: window = x; let a2: navigator = x; let a3: spatial = x; let a4: audio = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: Spatializer = x; let a1: window = x; let a2: navigator = x; let a3: spatial = x; let a4: audio = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: Spatializer = x; let a1: window = x; let a2: navigator = x; let a3: spatial = x; let a4: audio = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: Spatializer = x; let a1: window = x; let a2: navigator = x; let a3: spatial = x; let a4: audio = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "PKSecureElementPass", "var", "var", "let", "true"),
            keywords("var a0: Spatializer = x; var a1: PKSecureElementPass = x; var a2: foundation = x; var a3: spatial = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Spatializer = x; var a1: PKSecureElementPass = x; var a2: foundation = x; var a3: spatial = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "PKSecureElementPass", "var", "var", "let", "true"),
            keywords("var a0: Spatializer = x; var a1: PKSecureElementPass = x; var a2: foundation = x; var a3: spatial = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Spatializer = x; var a1: PKSecureElementPass = x; var a2: foundation = x; var a3: spatial = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("AudioAttributes", "null", "AudioTrack", "null", "AudioManager", "null", "AudioFormat", "null", "CONTENT_TYPE_MUSIC", "null", "CONTENT_TYPE_MOVIE", "null", "USAGE_MEDIA", "null", "USAGE_GAME", "null", "Builder", "null", "setAudioAttributes", "null", "Spatializer", "null", "getSpatializer", "null", "OnSpatializerStateChangedListener", "null", "OnHeadTrackerAvailableListener", "null", "canBeSpatialized", "null", "getImmersiveAudioLevel", "null", "immersiveAudioLevel", "null", "getSpatializedChannelMasks", "null", "isHeadTrackerAvailable", "null", "addOnSpatializerStateChangedListener", "null", "removeOnSpatializerStateChangedListener", "null", "addOnHeadTrackerAvailableListener", "null", "removeOnHeadTrackerAvailableListener", "null", "onSpatializerAvailableChanged", "null", "onSpatializerEnabledChanged", "null", "onHeadTrackerAvailableChanged", "null", "SPATIALIZER_IMMERSIVE_LEVEL_NONE", "null", "SPATIALIZER_IMMERSIVE_LEVEL_MULTICHANNEL", "null", "SPATIALIZER_IMMERSIVE_LEVEL_OTHER", "null", "setSpatializationBehavior", "null", "getSpatializationBehavior", "null", "spatializationBehavior", "null", "SPATIALIZATION_BEHAVIOR_AUTO", "null", "SPATIALIZATION_BEHAVIOR_NEVER", "null", "setIsContentSpatialized", "null", "isContentSpatialized", "null", "setUsage", "null", "setContentType", "null", "setAllowedCapturePolicy", "null", "getAllowedCapturePolicy", "null", "CHANNEL_OUT_MONO", "null", "CHANNEL_OUT_STEREO", "null", "CHANNEL_OUT_QUAD", "null", "CHANNEL_OUT_5POINT1", "null", "CHANNEL_OUT_7POINT1_SURROUND", "null", "CHANNEL_OUT_5POINT1POINT2", "null", "CHANNEL_OUT_5POINT1POINT4", "null", "CHANNEL_OUT_7POINT1POINT2", "null", "CHANNEL_OUT_7POINT1POINT4", "null", "CHANNEL_OUT_9POINT1POINT4", "null", "CHANNEL_OUT_9POINT1POINT6", "null", "CHANNEL_OUT_FRONT_LEFT", "null", "CHANNEL_OUT_FRONT_RIGHT", "null", "CHANNEL_OUT_FRONT_CENTER", "null", "CHANNEL_OUT_LOW_FREQUENCY", "null", "CHANNEL_OUT_BACK_LEFT", "null", "CHANNEL_OUT_BACK_RIGHT", "null", "CHANNEL_OUT_BACK_CENTER", "null", "CHANNEL_OUT_SIDE_LEFT", "null", "CHANNEL_OUT_SIDE_RIGHT", "null", "CHANNEL_OUT_FRONT_LEFT_OF_CENTER", "null", "CHANNEL_OUT_FRONT_RIGHT_OF_CENTER", "null", "CHANNEL_OUT_TOP_FRONT_LEFT", "null", "CHANNEL_OUT_TOP_FRONT_CENTER", "null", "CHANNEL_OUT_TOP_FRONT_RIGHT", "null", "CHANNEL_OUT_TOP_BACK_LEFT", "null", "CHANNEL_OUT_TOP_BACK_CENTER", "null", "CHANNEL_OUT_TOP_BACK_RIGHT", "null", "CHANNEL_OUT_TOP_SIDE_LEFT", "null", "CHANNEL_OUT_TOP_SIDE_RIGHT", "null", "CHANNEL_OUT_BOTTOM_FRONT_LEFT", "null", "CHANNEL_OUT_BOTTOM_FRONT_CENTER", "null", "CHANNEL_OUT_BOTTOM_FRONT_RIGHT", "null", "CHANNEL_OUT_LOW_FREQUENCY_2", "null", "CHANNEL_OUT_FRONT_WIDE_LEFT", "null", "CHANNEL_OUT_FRONT_WIDE_RIGHT", "null", "ENCODING_E_AC3_JOC", "null", "ENCODING_AC4", "null", "ENCODING_DOLBY_TRUEHD", "null", "ENCODING_DTS_HD", "null", "ENCODING_DTS_UHD", "null", "ENCODING_IEC61937", "null", "setAudioFormat", "null", "setBufferSizeInBytes", "null", "setTransferMode", "null", "setPerformanceMode", "null", "setOffloadedPlayback", "null", "PERFORMANCE_MODE_LOW_LATENCY", "null", "PERFORMANCE_MODE_POWER_SAVING", "null", "PERFORMANCE_MODE_NONE", "null", "TRANSFER_STREAM", "null", "TRANSFER_STATIC", "null", "AudioProfile", "null", "getAudioProfiles", "null", "getDirectPlaybackSupport", "null", "isDirectPlaybackSupported", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("AudioAttributes a0 = null; AudioTrack a1 = null; AudioManager a2 = null; AudioFormat a3 = null; CONTENT_TYPE_MUSIC a4 = null; CONTENT_TYPE_MOVIE a5 = null; USAGE_MEDIA a6 = null; USAGE_GAME a7 = null; Builder a8 = null; setAudioAttributes a9 = null; Spatializer a10 = null; getSpatializer a11 = null; OnSpatializerStateChangedListener a12 = null; OnHeadTrackerAvailableListener a13 = null; canBeSpatialized a14 = null; getImmersiveAudioLevel a15 = null; immersiveAudioLevel a16 = null; getSpatializedChannelMasks a17 = null; isHeadTrackerAvailable a18 = null; addOnSpatializerStateChangedListener a19 = null; removeOnSpatializerStateChangedListener a20 = null; addOnHeadTrackerAvailableListener a21 = null; removeOnHeadTrackerAvailableListener a22 = null; onSpatializerAvailableChanged a23 = null; onSpatializerEnabledChanged a24 = null; onHeadTrackerAvailableChanged a25 = null; SPATIALIZER_IMMERSIVE_LEVEL_NONE a26 = null; SPATIALIZER_IMMERSIVE_LEVEL_MULTICHANNEL a27 = null; SPATIALIZER_IMMERSIVE_LEVEL_OTHER a28 = null; setSpatializationBehavior a29 = null; getSpatializationBehavior a30 = null; spatializationBehavior a31 = null; SPATIALIZATION_BEHAVIOR_AUTO a32 = null; SPATIALIZATION_BEHAVIOR_NEVER a33 = null; setIsContentSpatialized a34 = null; isContentSpatialized a35 = null; setUsage a36 = null; setContentType a37 = null; setAllowedCapturePolicy a38 = null; getAllowedCapturePolicy a39 = null; CHANNEL_OUT_MONO a40 = null; CHANNEL_OUT_STEREO a41 = null; CHANNEL_OUT_QUAD a42 = null; CHANNEL_OUT_5POINT1 a43 = null; CHANNEL_OUT_7POINT1_SURROUND a44 = null; CHANNEL_OUT_5POINT1POINT2 a45 = null; CHANNEL_OUT_5POINT1POINT4 a46 = null; CHANNEL_OUT_7POINT1POINT2 a47 = null; CHANNEL_OUT_7POINT1POINT4 a48 = null; CHANNEL_OUT_9POINT1POINT4 a49 = null; CHANNEL_OUT_9POINT1POINT6 a50 = null; CHANNEL_OUT_FRONT_LEFT a51 = null; CHANNEL_OUT_FRONT_RIGHT a52 = null; CHANNEL_OUT_FRONT_CENTER a53 = null; CHANNEL_OUT_LOW_FREQUENCY a54 = null; CHANNEL_OUT_BACK_LEFT a55 = null; CHANNEL_OUT_BACK_RIGHT a56 = null; CHANNEL_OUT_BACK_CENTER a57 = null; CHANNEL_OUT_SIDE_LEFT a58 = null; CHANNEL_OUT_SIDE_RIGHT a59 = null; CHANNEL_OUT_FRONT_LEFT_OF_CENTER a60 = null; CHANNEL_OUT_FRONT_RIGHT_OF_CENTER a61 = null; CHANNEL_OUT_TOP_FRONT_LEFT a62 = null; CHANNEL_OUT_TOP_FRONT_CENTER a63 = null; CHANNEL_OUT_TOP_FRONT_RIGHT a64 = null; CHANNEL_OUT_TOP_BACK_LEFT a65 = null; CHANNEL_OUT_TOP_BACK_CENTER a66 = null; CHANNEL_OUT_TOP_BACK_RIGHT a67 = null; CHANNEL_OUT_TOP_SIDE_LEFT a68 = null; CHANNEL_OUT_TOP_SIDE_RIGHT a69 = null; CHANNEL_OUT_BOTTOM_FRONT_LEFT a70 = null; CHANNEL_OUT_BOTTOM_FRONT_CENTER a71 = null; CHANNEL_OUT_BOTTOM_FRONT_RIGHT a72 = null; CHANNEL_OUT_LOW_FREQUENCY_2 a73 = null; CHANNEL_OUT_FRONT_WIDE_LEFT a74 = null; CHANNEL_OUT_FRONT_WIDE_RIGHT a75 = null; ENCODING_E_AC3_JOC a76 = null; ENCODING_AC4 a77 = null; ENCODING_DOLBY_TRUEHD a78 = null; ENCODING_DTS_HD a79 = null; ENCODING_DTS_UHD a80 = null; ENCODING_IEC61937 a81 = null; setAudioFormat a82 = null; setBufferSizeInBytes a83 = null; setTransferMode a84 = null; setPerformanceMode a85 = null; setOffloadedPlayback a86 = null; PERFORMANCE_MODE_LOW_LATENCY a87 = null; PERFORMANCE_MODE_POWER_SAVING a88 = null; PERFORMANCE_MODE_NONE a89 = null; TRANSFER_STREAM a90 = null; TRANSFER_STATIC a91 = null; AudioProfile a92 = null; getAudioProfiles a93 = null; getDirectPlaybackSupport a94 = null; isDirectPlaybackSupported a95 = null; spatial a96 = null; audio a97 = null; head a98 = null; tracker a99 = null; android a100 = null; androidx a101 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("AudioAttributes a0 = null; AudioTrack a1 = null; AudioManager a2 = null; AudioFormat a3 = null; CONTENT_TYPE_MUSIC a4 = null; CONTENT_TYPE_MOVIE a5 = null; USAGE_MEDIA a6 = null; USAGE_GAME a7 = null; Builder a8 = null; setAudioAttributes a9 = null; Spatializer a10 = null; getSpatializer a11 = null; OnSpatializerStateChangedListener a12 = null; OnHeadTrackerAvailableListener a13 = null; canBeSpatialized a14 = null; getImmersiveAudioLevel a15 = null; immersiveAudioLevel a16 = null; getSpatializedChannelMasks a17 = null; isHeadTrackerAvailable a18 = null; addOnSpatializerStateChangedListener a19 = null; removeOnSpatializerStateChangedListener a20 = null; addOnHeadTrackerAvailableListener a21 = null; removeOnHeadTrackerAvailableListener a22 = null; onSpatializerAvailableChanged a23 = null; onSpatializerEnabledChanged a24 = null; onHeadTrackerAvailableChanged a25 = null; SPATIALIZER_IMMERSIVE_LEVEL_NONE a26 = null; SPATIALIZER_IMMERSIVE_LEVEL_MULTICHANNEL a27 = null; SPATIALIZER_IMMERSIVE_LEVEL_OTHER a28 = null; setSpatializationBehavior a29 = null; getSpatializationBehavior a30 = null; spatializationBehavior a31 = null; SPATIALIZATION_BEHAVIOR_AUTO a32 = null; SPATIALIZATION_BEHAVIOR_NEVER a33 = null; setIsContentSpatialized a34 = null; isContentSpatialized a35 = null; setUsage a36 = null; setContentType a37 = null; setAllowedCapturePolicy a38 = null; getAllowedCapturePolicy a39 = null; CHANNEL_OUT_MONO a40 = null; CHANNEL_OUT_STEREO a41 = null; CHANNEL_OUT_QUAD a42 = null; CHANNEL_OUT_5POINT1 a43 = null; CHANNEL_OUT_7POINT1_SURROUND a44 = null; CHANNEL_OUT_5POINT1POINT2 a45 = null; CHANNEL_OUT_5POINT1POINT4 a46 = null; CHANNEL_OUT_7POINT1POINT2 a47 = null; CHANNEL_OUT_7POINT1POINT4 a48 = null; CHANNEL_OUT_9POINT1POINT4 a49 = null; CHANNEL_OUT_9POINT1POINT6 a50 = null; CHANNEL_OUT_FRONT_LEFT a51 = null; CHANNEL_OUT_FRONT_RIGHT a52 = null; CHANNEL_OUT_FRONT_CENTER a53 = null; CHANNEL_OUT_LOW_FREQUENCY a54 = null; CHANNEL_OUT_BACK_LEFT a55 = null; CHANNEL_OUT_BACK_RIGHT a56 = null; CHANNEL_OUT_BACK_CENTER a57 = null; CHANNEL_OUT_SIDE_LEFT a58 = null; CHANNEL_OUT_SIDE_RIGHT a59 = null; CHANNEL_OUT_FRONT_LEFT_OF_CENTER a60 = null; CHANNEL_OUT_FRONT_RIGHT_OF_CENTER a61 = null; CHANNEL_OUT_TOP_FRONT_LEFT a62 = null; CHANNEL_OUT_TOP_FRONT_CENTER a63 = null; CHANNEL_OUT_TOP_FRONT_RIGHT a64 = null; CHANNEL_OUT_TOP_BACK_LEFT a65 = null; CHANNEL_OUT_TOP_BACK_CENTER a66 = null; CHANNEL_OUT_TOP_BACK_RIGHT a67 = null; CHANNEL_OUT_TOP_SIDE_LEFT a68 = null; CHANNEL_OUT_TOP_SIDE_RIGHT a69 = null; CHANNEL_OUT_BOTTOM_FRONT_LEFT a70 = null; CHANNEL_OUT_BOTTOM_FRONT_CENTER a71 = null; CHANNEL_OUT_BOTTOM_FRONT_RIGHT a72 = null; CHANNEL_OUT_LOW_FREQUENCY_2 a73 = null; CHANNEL_OUT_FRONT_WIDE_LEFT a74 = null; CHANNEL_OUT_FRONT_WIDE_RIGHT a75 = null; ENCODING_E_AC3_JOC a76 = null; ENCODING_AC4 a77 = null; ENCODING_DOLBY_TRUEHD a78 = null; ENCODING_DTS_HD a79 = null; ENCODING_DTS_UHD a80 = null; ENCODING_IEC61937 a81 = null; setAudioFormat a82 = null; setBufferSizeInBytes a83 = null; setTransferMode a84 = null; setPerformanceMode a85 = null; setOffloadedPlayback a86 = null; PERFORMANCE_MODE_LOW_LATENCY a87 = null; PERFORMANCE_MODE_POWER_SAVING a88 = null; PERFORMANCE_MODE_NONE a89 = null; TRANSFER_STREAM a90 = null; TRANSFER_STATIC a91 = null; AudioProfile a92 = null; getAudioProfiles a93 = null; getDirectPlaybackSupport a94 = null; isDirectPlaybackSupported a95 = null; spatial a96 = null; audio a97 = null; head a98 = null; tracker a99 = null; android a100 = null; androidx a101 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "isAvailable", "null", "null", "Builder", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("isSpatializerAvailable a0 = null; isSpatializerEnabled a1 = null; isHeadTrackerEnabled a2 = null; setHeadTrackerEnabled a3 = null; addOnHeadTrackerEnabledChangedListener a4 = null; removeOnHeadTrackerEnabledChangedListener a5 = null; OnHeadTrackerEnabledChangedListener a6 = null; SpatializerState a7 = null; HeadTrackingMode a8 = null; HeadTracker a9 = null; SPATIALIZER_IMMERSIVE_LEVEL_3D a10 = null; IMMERSIVE_AUDIO_LEVEL_NONE a11 = null; IMMERSIVE_AUDIO_LEVEL_MULTICHANNEL a12 = null; IMMERSIVE_AUDIO_LEVEL_3D a13 = null; isSpatializationBehaviorSupported a14 = null; DolbyAtmos a15 = null; spatialAudio a16 = null; headTracking a17 = null; spatializer a18 = null; isAvailable a19 = null; isEnabled a20 = null; Builder a21 = null; ENCODING_MPEGH_BL_L3 a22 = null; ENCODING_DOLBY_MAT a23 = null; spatial a24 = null; audio a25 = null; head a26 = null; tracker a27 = null; android a28 = null; androidx a29 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("isSpatializerAvailable a0 = null; isSpatializerEnabled a1 = null; isHeadTrackerEnabled a2 = null; setHeadTrackerEnabled a3 = null; addOnHeadTrackerEnabledChangedListener a4 = null; removeOnHeadTrackerEnabledChangedListener a5 = null; OnHeadTrackerEnabledChangedListener a6 = null; SpatializerState a7 = null; HeadTrackingMode a8 = null; HeadTracker a9 = null; SPATIALIZER_IMMERSIVE_LEVEL_3D a10 = null; IMMERSIVE_AUDIO_LEVEL_NONE a11 = null; IMMERSIVE_AUDIO_LEVEL_MULTICHANNEL a12 = null; IMMERSIVE_AUDIO_LEVEL_3D a13 = null; isSpatializationBehaviorSupported a14 = null; DolbyAtmos a15 = null; spatialAudio a16 = null; headTracking a17 = null; spatializer a18 = null; isAvailable a19 = null; isEnabled a20 = null; Builder a21 = null; ENCODING_MPEGH_BL_L3 a22 = null; ENCODING_DOLBY_MAT a23 = null; spatial a24 = null; audio a25 = null; head a26 = null; tracker a27 = null; android a28 = null; androidx a29 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "PKSecureElementPass", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("Spatializer *a0 = nil; PKSecureElementPass *a1 = nil; foundation *a2 = nil; spatial *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("Spatializer *a0 = nil; PKSecureElementPass *a1 = nil; foundation *a2 = nil; spatial *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "PKSecureElementPass", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("Spatializer *a0 = nil; PKSecureElementPass *a1 = nil; foundation *a2 = nil; spatial *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("Spatializer *a0 = nil; PKSecureElementPass *a1 = nil; foundation *a2 = nil; spatial *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun spatial422DartCsHtmlPythonConfirm() {
        // v0.1.422 spatial audit: Dart ImagePicker dyes as before and Spatializer stays plain, C# FileOpenPicker dyes as before; HTML data-spatial and spatial dye as before, Python Spatializer stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: Spatializer = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: spatial = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Spatializer = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: spatial = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: Spatializer = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: spatial = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Spatializer = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: spatial = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("Spatializer a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; spatial a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Spatializer a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; spatial a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("Spatializer a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; spatial a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Spatializer a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; spatial a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-spatial", "spatial", "</div", "<script", "</script"),
            keywords("<div data-spatial=\"secret\" spatial=\"x\"></div><script>const a = spatial;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-spatial=\"secret\" spatial=\"x\"></div><script>const a = spatial;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-spatial", "spatial", "</div", "<script", "</script"),
            keywords("<div data-spatial=\"secret\" spatial=\"x\"></div><script>const a = spatial;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-spatial=\"secret\" spatial=\"x\"></div><script>const a = spatial;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = Spatializer\nb = spatial\nc = audio\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Spatializer\nb = spatial\nc = audio\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = Spatializer\nb = spatial\nc = audio\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Spatializer\nb = spatial\nc = audio\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: SpatialScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SpatialScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 422\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 422\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 422\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 422\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SpatialScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SpatialScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 422; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 422; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 422\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 422\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 422\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 422\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 422; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 422; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 422; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 422; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: SpatialScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SpatialScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 422\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 422\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 422\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 422\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SpatialScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SpatialScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 422; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 422; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 422\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 422\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 422\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 422\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 422; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 422; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 422; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 422; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("SpatialScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SpatialScreen true", SyntaxLanguage.PLAIN)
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
            keywords("SpatialScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SpatialScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
