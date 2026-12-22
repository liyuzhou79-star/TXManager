package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageCodecTest: codec audit tests
 * in v0.1.421 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageCodecTest {

    @Test
    fun codec421KotlinJavaScala() {
        // v0.1.421 codec audit: Kotlin createDecoderByType and MIMETYPE_VIDEO_AV1, Java isHardwareAccelerated, Scala createDecoderByType, MediaCodec dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "MediaCodec", "val", "MediaCodecList", "val", "MediaCodecInfo", "val", "CodecCapabilities", "val", "CodecProfileLevel", "val", "MediaFormat", "val", "MediaPlayer", "val", "VideoDecoder", "val", "VideoEncoder", "val", "AudioEncoder", "val", "AudioDecoder", "val", "MediaCapabilities", "val", "VideoCapabilities", "val", "AudioCapabilities", "val", "EncoderCapabilities", "val", "PerformancePoint", "val", "CodecException", "val", "createDecoderByType", "val", "createEncoderByType", "val", "createByCodecName", "val", "findDecoderForFormat", "val", "findEncoderForFormat", "val", "getCodecInfoAt", "val", "getCodecCount", "val", "getCodecInfos", "val", "isHardwareAccelerated", "val", "isEncoder", "val", "isSoftwareOnly", "val", "isVendor", "val", "isAlias", "val", "getCanonicalName", "val", "getSupportedTypes", "val", "getCapabilitiesForType", "val", "isFeatureSupported", "val", "isFeatureRequired", "val", "getMaxSupportedInstances", "val", "getProfileLevels", "val", "isFormatSupported", "val", "getVideoCapabilities", "val", "getAudioCapabilities", "val", "getEncoderCapabilities", "val", "getSupportedColorFormats", "val", "getBitrateRange", "val", "getSupportedPerformancePoints", "val", "getComplexityRange", "val", "getQualityRange", "val", "isBitrateModeSupported", "val", "getDefaultColorFormat", "val", "getSupportedSampleRates", "val", "isSampleRateSupported", "val", "getMaxInputChannelCount", "val", "getSupportedWidths", "val", "getSupportedHeights", "val", "getSupportedFrameRates", "val", "getAchievableFrameRatesFor", "val", "MIMETYPE_VIDEO_AV1", "val", "MIMETYPE_VIDEO_HEVC", "val", "MIMETYPE_VIDEO_AVC", "val", "MIMETYPE_VIDEO_VP9", "val", "MIMETYPE_VIDEO_VP8", "val", "MIMETYPE_VIDEO_DOLBY_VISION", "val", "MIMETYPE_VIDEO_MPEG2", "val", "MIMETYPE_VIDEO_MPEG4", "val", "MIMETYPE_VIDEO_RAW", "val", "MIMETYPE_AUDIO_OPUS", "val", "MIMETYPE_AUDIO_AAC", "val", "MIMETYPE_AUDIO_FLAC", "val", "MIMETYPE_AUDIO_MPEG", "val", "MIMETYPE_AUDIO_RAW", "val", "MIMETYPE_AUDIO_VORBIS", "val", "MIMETYPE_AUDIO_AMR_NB", "val", "MIMETYPE_AUDIO_AMR_WB", "val", "MIMETYPE_AUDIO_AC3", "val", "MIMETYPE_AUDIO_EAC3", "val", "MIMETYPE_AUDIO_EAC3_JOC", "val", "MIMETYPE_AUDIO_DTS", "val", "MIMETYPE_AUDIO_DOLBY_TRUEHD", "val", "AV1ProfileMain8", "val", "AV1ProfileMain10", "val", "AV1ProfileMain10HDR10", "val", "AV1ProfileMain10HDR10Plus", "val", "AV1Level21", "val", "AV1Level31", "val", "AV1Level41", "val", "AV1Level51", "val", "AV1Level61", "val", "HEVCProfileMain", "val", "HEVCProfileMain10", "val", "HEVCProfileMain10HDR10", "val", "HEVCProfileMain10HDR10Plus", "val", "HEVCProfileMainStill", "val", "HEVCHighTierLevel41", "val", "HEVCMainTierLevel41", "val", "AVCProfileBaseline", "val", "AVCProfileMain", "val", "AVCProfileHigh", "val", "AVCProfileHigh10", "val", "AVCProfileHigh422", "val", "AVCProfileHigh444", "val", "AVCProfileConstrainedBaseline", "val", "AVCProfileConstrainedHigh", "val", "AVCLevel41", "val", "VP9Profile0", "val", "VP9Profile1", "val", "VP9Profile2", "val", "VP9Profile3", "val", "VP9Profile2HDR", "val", "VP9Profile3HDR", "val", "VP9Level41", "val", "DolbyVisionProfileDvheSt", "val", "DolbyVisionProfileDvavPer", "val", "FEATURE_SecurePlayback", "val", "FEATURE_TunneledPlayback", "val", "FEATURE_AdaptivePlayback", "val", "FEATURE_PartialFrame", "val", "FEATURE_MultipleFrames", "val", "FEATURE_DynamicTimestamp", "val", "FEATURE_FrameParsing", "val", "FEATURE_IntraRefresh", "val", "FEATURE_HdrEditing", "val", "FEATURE_HlgEditing", "val", "FEATURE_DetachedSurface", "val", "FEATURE_LowLatency", "val", "FEATURE_EncodingStatistics", "val", "FEATURE_QpBounds", "val", "COLOR_FormatSurface", "val", "COLOR_FormatYUV420Flexible", "val", "COLOR_FormatYUV420Planar", "val", "COLOR_FormatYUV420SemiPlanar", "val", "COLOR_Format32bitARGB8888", "val", "COLOR_FormatRGBFlexible", "val", "BITRATE_MODE_CBR", "val", "BITRATE_MODE_VBR", "val", "BITRATE_MODE_CQ", "val", "BITRATE_MODE_CBR_FD", "val", "REGULAR_CODECS", "val", "ALL_CODECS", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: MediaCodec = x; val a1: MediaCodecList = x; val a2: MediaCodecInfo = x; val a3: CodecCapabilities = x; val a4: CodecProfileLevel = x; val a5: MediaFormat = x; val a6: MediaPlayer = x; val a7: VideoDecoder = x; val a8: VideoEncoder = x; val a9: AudioEncoder = x; val a10: AudioDecoder = x; val a11: MediaCapabilities = x; val a12: VideoCapabilities = x; val a13: AudioCapabilities = x; val a14: EncoderCapabilities = x; val a15: PerformancePoint = x; val a16: CodecException = x; val a17: createDecoderByType = x; val a18: createEncoderByType = x; val a19: createByCodecName = x; val a20: findDecoderForFormat = x; val a21: findEncoderForFormat = x; val a22: getCodecInfoAt = x; val a23: getCodecCount = x; val a24: getCodecInfos = x; val a25: isHardwareAccelerated = x; val a26: isEncoder = x; val a27: isSoftwareOnly = x; val a28: isVendor = x; val a29: isAlias = x; val a30: getCanonicalName = x; val a31: getSupportedTypes = x; val a32: getCapabilitiesForType = x; val a33: isFeatureSupported = x; val a34: isFeatureRequired = x; val a35: getMaxSupportedInstances = x; val a36: getProfileLevels = x; val a37: isFormatSupported = x; val a38: getVideoCapabilities = x; val a39: getAudioCapabilities = x; val a40: getEncoderCapabilities = x; val a41: getSupportedColorFormats = x; val a42: getBitrateRange = x; val a43: getSupportedPerformancePoints = x; val a44: getComplexityRange = x; val a45: getQualityRange = x; val a46: isBitrateModeSupported = x; val a47: getDefaultColorFormat = x; val a48: getSupportedSampleRates = x; val a49: isSampleRateSupported = x; val a50: getMaxInputChannelCount = x; val a51: getSupportedWidths = x; val a52: getSupportedHeights = x; val a53: getSupportedFrameRates = x; val a54: getAchievableFrameRatesFor = x; val a55: MIMETYPE_VIDEO_AV1 = x; val a56: MIMETYPE_VIDEO_HEVC = x; val a57: MIMETYPE_VIDEO_AVC = x; val a58: MIMETYPE_VIDEO_VP9 = x; val a59: MIMETYPE_VIDEO_VP8 = x; val a60: MIMETYPE_VIDEO_DOLBY_VISION = x; val a61: MIMETYPE_VIDEO_MPEG2 = x; val a62: MIMETYPE_VIDEO_MPEG4 = x; val a63: MIMETYPE_VIDEO_RAW = x; val a64: MIMETYPE_AUDIO_OPUS = x; val a65: MIMETYPE_AUDIO_AAC = x; val a66: MIMETYPE_AUDIO_FLAC = x; val a67: MIMETYPE_AUDIO_MPEG = x; val a68: MIMETYPE_AUDIO_RAW = x; val a69: MIMETYPE_AUDIO_VORBIS = x; val a70: MIMETYPE_AUDIO_AMR_NB = x; val a71: MIMETYPE_AUDIO_AMR_WB = x; val a72: MIMETYPE_AUDIO_AC3 = x; val a73: MIMETYPE_AUDIO_EAC3 = x; val a74: MIMETYPE_AUDIO_EAC3_JOC = x; val a75: MIMETYPE_AUDIO_DTS = x; val a76: MIMETYPE_AUDIO_DOLBY_TRUEHD = x; val a77: AV1ProfileMain8 = x; val a78: AV1ProfileMain10 = x; val a79: AV1ProfileMain10HDR10 = x; val a80: AV1ProfileMain10HDR10Plus = x; val a81: AV1Level21 = x; val a82: AV1Level31 = x; val a83: AV1Level41 = x; val a84: AV1Level51 = x; val a85: AV1Level61 = x; val a86: HEVCProfileMain = x; val a87: HEVCProfileMain10 = x; val a88: HEVCProfileMain10HDR10 = x; val a89: HEVCProfileMain10HDR10Plus = x; val a90: HEVCProfileMainStill = x; val a91: HEVCHighTierLevel41 = x; val a92: HEVCMainTierLevel41 = x; val a93: AVCProfileBaseline = x; val a94: AVCProfileMain = x; val a95: AVCProfileHigh = x; val a96: AVCProfileHigh10 = x; val a97: AVCProfileHigh422 = x; val a98: AVCProfileHigh444 = x; val a99: AVCProfileConstrainedBaseline = x; val a100: AVCProfileConstrainedHigh = x; val a101: AVCLevel41 = x; val a102: VP9Profile0 = x; val a103: VP9Profile1 = x; val a104: VP9Profile2 = x; val a105: VP9Profile3 = x; val a106: VP9Profile2HDR = x; val a107: VP9Profile3HDR = x; val a108: VP9Level41 = x; val a109: DolbyVisionProfileDvheSt = x; val a110: DolbyVisionProfileDvavPer = x; val a111: FEATURE_SecurePlayback = x; val a112: FEATURE_TunneledPlayback = x; val a113: FEATURE_AdaptivePlayback = x; val a114: FEATURE_PartialFrame = x; val a115: FEATURE_MultipleFrames = x; val a116: FEATURE_DynamicTimestamp = x; val a117: FEATURE_FrameParsing = x; val a118: FEATURE_IntraRefresh = x; val a119: FEATURE_HdrEditing = x; val a120: FEATURE_HlgEditing = x; val a121: FEATURE_DetachedSurface = x; val a122: FEATURE_LowLatency = x; val a123: FEATURE_EncodingStatistics = x; val a124: FEATURE_QpBounds = x; val a125: COLOR_FormatSurface = x; val a126: COLOR_FormatYUV420Flexible = x; val a127: COLOR_FormatYUV420Planar = x; val a128: COLOR_FormatYUV420SemiPlanar = x; val a129: COLOR_Format32bitARGB8888 = x; val a130: COLOR_FormatRGBFlexible = x; val a131: BITRATE_MODE_CBR = x; val a132: BITRATE_MODE_VBR = x; val a133: BITRATE_MODE_CQ = x; val a134: BITRATE_MODE_CBR_FD = x; val a135: REGULAR_CODECS = x; val a136: ALL_CODECS = x; val a137: codec = x; val a138: video = x; val a139: audio = x; val a140: profile = x; val a141: level = x; val a142: android = x; val a143: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MediaCodec = x; val a1: MediaCodecList = x; val a2: MediaCodecInfo = x; val a3: CodecCapabilities = x; val a4: CodecProfileLevel = x; val a5: MediaFormat = x; val a6: MediaPlayer = x; val a7: VideoDecoder = x; val a8: VideoEncoder = x; val a9: AudioEncoder = x; val a10: AudioDecoder = x; val a11: MediaCapabilities = x; val a12: VideoCapabilities = x; val a13: AudioCapabilities = x; val a14: EncoderCapabilities = x; val a15: PerformancePoint = x; val a16: CodecException = x; val a17: createDecoderByType = x; val a18: createEncoderByType = x; val a19: createByCodecName = x; val a20: findDecoderForFormat = x; val a21: findEncoderForFormat = x; val a22: getCodecInfoAt = x; val a23: getCodecCount = x; val a24: getCodecInfos = x; val a25: isHardwareAccelerated = x; val a26: isEncoder = x; val a27: isSoftwareOnly = x; val a28: isVendor = x; val a29: isAlias = x; val a30: getCanonicalName = x; val a31: getSupportedTypes = x; val a32: getCapabilitiesForType = x; val a33: isFeatureSupported = x; val a34: isFeatureRequired = x; val a35: getMaxSupportedInstances = x; val a36: getProfileLevels = x; val a37: isFormatSupported = x; val a38: getVideoCapabilities = x; val a39: getAudioCapabilities = x; val a40: getEncoderCapabilities = x; val a41: getSupportedColorFormats = x; val a42: getBitrateRange = x; val a43: getSupportedPerformancePoints = x; val a44: getComplexityRange = x; val a45: getQualityRange = x; val a46: isBitrateModeSupported = x; val a47: getDefaultColorFormat = x; val a48: getSupportedSampleRates = x; val a49: isSampleRateSupported = x; val a50: getMaxInputChannelCount = x; val a51: getSupportedWidths = x; val a52: getSupportedHeights = x; val a53: getSupportedFrameRates = x; val a54: getAchievableFrameRatesFor = x; val a55: MIMETYPE_VIDEO_AV1 = x; val a56: MIMETYPE_VIDEO_HEVC = x; val a57: MIMETYPE_VIDEO_AVC = x; val a58: MIMETYPE_VIDEO_VP9 = x; val a59: MIMETYPE_VIDEO_VP8 = x; val a60: MIMETYPE_VIDEO_DOLBY_VISION = x; val a61: MIMETYPE_VIDEO_MPEG2 = x; val a62: MIMETYPE_VIDEO_MPEG4 = x; val a63: MIMETYPE_VIDEO_RAW = x; val a64: MIMETYPE_AUDIO_OPUS = x; val a65: MIMETYPE_AUDIO_AAC = x; val a66: MIMETYPE_AUDIO_FLAC = x; val a67: MIMETYPE_AUDIO_MPEG = x; val a68: MIMETYPE_AUDIO_RAW = x; val a69: MIMETYPE_AUDIO_VORBIS = x; val a70: MIMETYPE_AUDIO_AMR_NB = x; val a71: MIMETYPE_AUDIO_AMR_WB = x; val a72: MIMETYPE_AUDIO_AC3 = x; val a73: MIMETYPE_AUDIO_EAC3 = x; val a74: MIMETYPE_AUDIO_EAC3_JOC = x; val a75: MIMETYPE_AUDIO_DTS = x; val a76: MIMETYPE_AUDIO_DOLBY_TRUEHD = x; val a77: AV1ProfileMain8 = x; val a78: AV1ProfileMain10 = x; val a79: AV1ProfileMain10HDR10 = x; val a80: AV1ProfileMain10HDR10Plus = x; val a81: AV1Level21 = x; val a82: AV1Level31 = x; val a83: AV1Level41 = x; val a84: AV1Level51 = x; val a85: AV1Level61 = x; val a86: HEVCProfileMain = x; val a87: HEVCProfileMain10 = x; val a88: HEVCProfileMain10HDR10 = x; val a89: HEVCProfileMain10HDR10Plus = x; val a90: HEVCProfileMainStill = x; val a91: HEVCHighTierLevel41 = x; val a92: HEVCMainTierLevel41 = x; val a93: AVCProfileBaseline = x; val a94: AVCProfileMain = x; val a95: AVCProfileHigh = x; val a96: AVCProfileHigh10 = x; val a97: AVCProfileHigh422 = x; val a98: AVCProfileHigh444 = x; val a99: AVCProfileConstrainedBaseline = x; val a100: AVCProfileConstrainedHigh = x; val a101: AVCLevel41 = x; val a102: VP9Profile0 = x; val a103: VP9Profile1 = x; val a104: VP9Profile2 = x; val a105: VP9Profile3 = x; val a106: VP9Profile2HDR = x; val a107: VP9Profile3HDR = x; val a108: VP9Level41 = x; val a109: DolbyVisionProfileDvheSt = x; val a110: DolbyVisionProfileDvavPer = x; val a111: FEATURE_SecurePlayback = x; val a112: FEATURE_TunneledPlayback = x; val a113: FEATURE_AdaptivePlayback = x; val a114: FEATURE_PartialFrame = x; val a115: FEATURE_MultipleFrames = x; val a116: FEATURE_DynamicTimestamp = x; val a117: FEATURE_FrameParsing = x; val a118: FEATURE_IntraRefresh = x; val a119: FEATURE_HdrEditing = x; val a120: FEATURE_HlgEditing = x; val a121: FEATURE_DetachedSurface = x; val a122: FEATURE_LowLatency = x; val a123: FEATURE_EncodingStatistics = x; val a124: FEATURE_QpBounds = x; val a125: COLOR_FormatSurface = x; val a126: COLOR_FormatYUV420Flexible = x; val a127: COLOR_FormatYUV420Planar = x; val a128: COLOR_FormatYUV420SemiPlanar = x; val a129: COLOR_Format32bitARGB8888 = x; val a130: COLOR_FormatRGBFlexible = x; val a131: BITRATE_MODE_CBR = x; val a132: BITRATE_MODE_VBR = x; val a133: BITRATE_MODE_CQ = x; val a134: BITRATE_MODE_CBR_FD = x; val a135: REGULAR_CODECS = x; val a136: ALL_CODECS = x; val a137: codec = x; val a138: video = x; val a139: audio = x; val a140: profile = x; val a141: level = x; val a142: android = x; val a143: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: codec = x; val a1: video = x; val a2: audio = x; val a3: profile = x; val a4: level = x; val a5: encoder = x; val a6: decoder = x; val a7: mimeType = x; val a8: av1 = x; val a9: hevc = x; val a10: opus = x; val a11: VideoCodec = x; val a12: AudioCodec = x; val a13: isConfigSupported = x; val a14: decodingInfo = x; val a15: encodingInfo = x; val a16: VP8ProfileMain = x; val a17: DolbyVisionLevelUhd60 = x; val a18: DolbyVisionProfileDvheDtr = x; val a19: KEY_MIME = x; val a20: KEY_WIDTH = x; val a21: KEY_HEIGHT = x; val a22: KEY_BIT_RATE = x; val a23: KEY_FRAME_RATE = x; val a24: KEY_COLOR_FORMAT = x; val a25: android = x; val a26: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: codec = x; val a1: video = x; val a2: audio = x; val a3: profile = x; val a4: level = x; val a5: encoder = x; val a6: decoder = x; val a7: mimeType = x; val a8: av1 = x; val a9: hevc = x; val a10: opus = x; val a11: VideoCodec = x; val a12: AudioCodec = x; val a13: isConfigSupported = x; val a14: decodingInfo = x; val a15: encodingInfo = x; val a16: VP8ProfileMain = x; val a17: DolbyVisionLevelUhd60 = x; val a18: DolbyVisionProfileDvheDtr = x; val a19: KEY_MIME = x; val a20: KEY_WIDTH = x; val a21: KEY_HEIGHT = x; val a22: KEY_BIT_RATE = x; val a23: KEY_FRAME_RATE = x; val a24: KEY_COLOR_FORMAT = x; val a25: android = x; val a26: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("MediaCodec", "null", "MediaCodecList", "null", "MediaCodecInfo", "null", "CodecCapabilities", "null", "CodecProfileLevel", "null", "MediaFormat", "null", "MediaPlayer", "null", "VideoDecoder", "null", "VideoEncoder", "null", "AudioEncoder", "null", "AudioDecoder", "null", "MediaCapabilities", "null", "VideoCapabilities", "null", "AudioCapabilities", "null", "EncoderCapabilities", "null", "PerformancePoint", "null", "CodecException", "null", "createDecoderByType", "null", "createEncoderByType", "null", "createByCodecName", "null", "findDecoderForFormat", "null", "findEncoderForFormat", "null", "getCodecInfoAt", "null", "getCodecCount", "null", "getCodecInfos", "null", "isHardwareAccelerated", "null", "isEncoder", "null", "isSoftwareOnly", "null", "isVendor", "null", "isAlias", "null", "getCanonicalName", "null", "getSupportedTypes", "null", "getCapabilitiesForType", "null", "isFeatureSupported", "null", "isFeatureRequired", "null", "getMaxSupportedInstances", "null", "getProfileLevels", "null", "isFormatSupported", "null", "getVideoCapabilities", "null", "getAudioCapabilities", "null", "getEncoderCapabilities", "null", "getSupportedColorFormats", "null", "getBitrateRange", "null", "getSupportedPerformancePoints", "null", "getComplexityRange", "null", "getQualityRange", "null", "isBitrateModeSupported", "null", "getDefaultColorFormat", "null", "getSupportedSampleRates", "null", "isSampleRateSupported", "null", "getMaxInputChannelCount", "null", "getSupportedWidths", "null", "getSupportedHeights", "null", "getSupportedFrameRates", "null", "getAchievableFrameRatesFor", "null", "MIMETYPE_VIDEO_AV1", "null", "MIMETYPE_VIDEO_HEVC", "null", "MIMETYPE_VIDEO_AVC", "null", "MIMETYPE_VIDEO_VP9", "null", "MIMETYPE_VIDEO_VP8", "null", "MIMETYPE_VIDEO_DOLBY_VISION", "null", "MIMETYPE_VIDEO_MPEG2", "null", "MIMETYPE_VIDEO_MPEG4", "null", "MIMETYPE_VIDEO_RAW", "null", "MIMETYPE_AUDIO_OPUS", "null", "MIMETYPE_AUDIO_AAC", "null", "MIMETYPE_AUDIO_FLAC", "null", "MIMETYPE_AUDIO_MPEG", "null", "MIMETYPE_AUDIO_RAW", "null", "MIMETYPE_AUDIO_VORBIS", "null", "MIMETYPE_AUDIO_AMR_NB", "null", "MIMETYPE_AUDIO_AMR_WB", "null", "MIMETYPE_AUDIO_AC3", "null", "MIMETYPE_AUDIO_EAC3", "null", "MIMETYPE_AUDIO_EAC3_JOC", "null", "MIMETYPE_AUDIO_DTS", "null", "MIMETYPE_AUDIO_DOLBY_TRUEHD", "null", "AV1ProfileMain8", "null", "AV1ProfileMain10", "null", "AV1ProfileMain10HDR10", "null", "AV1ProfileMain10HDR10Plus", "null", "AV1Level21", "null", "AV1Level31", "null", "AV1Level41", "null", "AV1Level51", "null", "AV1Level61", "null", "HEVCProfileMain", "null", "HEVCProfileMain10", "null", "HEVCProfileMain10HDR10", "null", "HEVCProfileMain10HDR10Plus", "null", "HEVCProfileMainStill", "null", "HEVCHighTierLevel41", "null", "HEVCMainTierLevel41", "null", "AVCProfileBaseline", "null", "AVCProfileMain", "null", "AVCProfileHigh", "null", "AVCProfileHigh10", "null", "AVCProfileHigh422", "null", "AVCProfileHigh444", "null", "AVCProfileConstrainedBaseline", "null", "AVCProfileConstrainedHigh", "null", "AVCLevel41", "null", "VP9Profile0", "null", "VP9Profile1", "null", "VP9Profile2", "null", "VP9Profile3", "null", "VP9Profile2HDR", "null", "VP9Profile3HDR", "null", "VP9Level41", "null", "DolbyVisionProfileDvheSt", "null", "DolbyVisionProfileDvavPer", "null", "FEATURE_SecurePlayback", "null", "FEATURE_TunneledPlayback", "null", "FEATURE_AdaptivePlayback", "null", "FEATURE_PartialFrame", "null", "FEATURE_MultipleFrames", "null", "FEATURE_DynamicTimestamp", "null", "FEATURE_FrameParsing", "null", "FEATURE_IntraRefresh", "null", "FEATURE_HdrEditing", "null", "FEATURE_HlgEditing", "null", "FEATURE_DetachedSurface", "null", "FEATURE_LowLatency", "null", "FEATURE_EncodingStatistics", "null", "FEATURE_QpBounds", "null", "COLOR_FormatSurface", "null", "COLOR_FormatYUV420Flexible", "null", "COLOR_FormatYUV420Planar", "null", "COLOR_FormatYUV420SemiPlanar", "null", "COLOR_Format32bitARGB8888", "null", "COLOR_FormatRGBFlexible", "null", "BITRATE_MODE_CBR", "null", "BITRATE_MODE_VBR", "null", "BITRATE_MODE_CQ", "null", "BITRATE_MODE_CBR_FD", "null", "REGULAR_CODECS", "null", "ALL_CODECS", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("MediaCodec a0 = null; MediaCodecList a1 = null; MediaCodecInfo a2 = null; CodecCapabilities a3 = null; CodecProfileLevel a4 = null; MediaFormat a5 = null; MediaPlayer a6 = null; VideoDecoder a7 = null; VideoEncoder a8 = null; AudioEncoder a9 = null; AudioDecoder a10 = null; MediaCapabilities a11 = null; VideoCapabilities a12 = null; AudioCapabilities a13 = null; EncoderCapabilities a14 = null; PerformancePoint a15 = null; CodecException a16 = null; createDecoderByType a17 = null; createEncoderByType a18 = null; createByCodecName a19 = null; findDecoderForFormat a20 = null; findEncoderForFormat a21 = null; getCodecInfoAt a22 = null; getCodecCount a23 = null; getCodecInfos a24 = null; isHardwareAccelerated a25 = null; isEncoder a26 = null; isSoftwareOnly a27 = null; isVendor a28 = null; isAlias a29 = null; getCanonicalName a30 = null; getSupportedTypes a31 = null; getCapabilitiesForType a32 = null; isFeatureSupported a33 = null; isFeatureRequired a34 = null; getMaxSupportedInstances a35 = null; getProfileLevels a36 = null; isFormatSupported a37 = null; getVideoCapabilities a38 = null; getAudioCapabilities a39 = null; getEncoderCapabilities a40 = null; getSupportedColorFormats a41 = null; getBitrateRange a42 = null; getSupportedPerformancePoints a43 = null; getComplexityRange a44 = null; getQualityRange a45 = null; isBitrateModeSupported a46 = null; getDefaultColorFormat a47 = null; getSupportedSampleRates a48 = null; isSampleRateSupported a49 = null; getMaxInputChannelCount a50 = null; getSupportedWidths a51 = null; getSupportedHeights a52 = null; getSupportedFrameRates a53 = null; getAchievableFrameRatesFor a54 = null; MIMETYPE_VIDEO_AV1 a55 = null; MIMETYPE_VIDEO_HEVC a56 = null; MIMETYPE_VIDEO_AVC a57 = null; MIMETYPE_VIDEO_VP9 a58 = null; MIMETYPE_VIDEO_VP8 a59 = null; MIMETYPE_VIDEO_DOLBY_VISION a60 = null; MIMETYPE_VIDEO_MPEG2 a61 = null; MIMETYPE_VIDEO_MPEG4 a62 = null; MIMETYPE_VIDEO_RAW a63 = null; MIMETYPE_AUDIO_OPUS a64 = null; MIMETYPE_AUDIO_AAC a65 = null; MIMETYPE_AUDIO_FLAC a66 = null; MIMETYPE_AUDIO_MPEG a67 = null; MIMETYPE_AUDIO_RAW a68 = null; MIMETYPE_AUDIO_VORBIS a69 = null; MIMETYPE_AUDIO_AMR_NB a70 = null; MIMETYPE_AUDIO_AMR_WB a71 = null; MIMETYPE_AUDIO_AC3 a72 = null; MIMETYPE_AUDIO_EAC3 a73 = null; MIMETYPE_AUDIO_EAC3_JOC a74 = null; MIMETYPE_AUDIO_DTS a75 = null; MIMETYPE_AUDIO_DOLBY_TRUEHD a76 = null; AV1ProfileMain8 a77 = null; AV1ProfileMain10 a78 = null; AV1ProfileMain10HDR10 a79 = null; AV1ProfileMain10HDR10Plus a80 = null; AV1Level21 a81 = null; AV1Level31 a82 = null; AV1Level41 a83 = null; AV1Level51 a84 = null; AV1Level61 a85 = null; HEVCProfileMain a86 = null; HEVCProfileMain10 a87 = null; HEVCProfileMain10HDR10 a88 = null; HEVCProfileMain10HDR10Plus a89 = null; HEVCProfileMainStill a90 = null; HEVCHighTierLevel41 a91 = null; HEVCMainTierLevel41 a92 = null; AVCProfileBaseline a93 = null; AVCProfileMain a94 = null; AVCProfileHigh a95 = null; AVCProfileHigh10 a96 = null; AVCProfileHigh422 a97 = null; AVCProfileHigh444 a98 = null; AVCProfileConstrainedBaseline a99 = null; AVCProfileConstrainedHigh a100 = null; AVCLevel41 a101 = null; VP9Profile0 a102 = null; VP9Profile1 a103 = null; VP9Profile2 a104 = null; VP9Profile3 a105 = null; VP9Profile2HDR a106 = null; VP9Profile3HDR a107 = null; VP9Level41 a108 = null; DolbyVisionProfileDvheSt a109 = null; DolbyVisionProfileDvavPer a110 = null; FEATURE_SecurePlayback a111 = null; FEATURE_TunneledPlayback a112 = null; FEATURE_AdaptivePlayback a113 = null; FEATURE_PartialFrame a114 = null; FEATURE_MultipleFrames a115 = null; FEATURE_DynamicTimestamp a116 = null; FEATURE_FrameParsing a117 = null; FEATURE_IntraRefresh a118 = null; FEATURE_HdrEditing a119 = null; FEATURE_HlgEditing a120 = null; FEATURE_DetachedSurface a121 = null; FEATURE_LowLatency a122 = null; FEATURE_EncodingStatistics a123 = null; FEATURE_QpBounds a124 = null; COLOR_FormatSurface a125 = null; COLOR_FormatYUV420Flexible a126 = null; COLOR_FormatYUV420Planar a127 = null; COLOR_FormatYUV420SemiPlanar a128 = null; COLOR_Format32bitARGB8888 a129 = null; COLOR_FormatRGBFlexible a130 = null; BITRATE_MODE_CBR a131 = null; BITRATE_MODE_VBR a132 = null; BITRATE_MODE_CQ a133 = null; BITRATE_MODE_CBR_FD a134 = null; REGULAR_CODECS a135 = null; ALL_CODECS a136 = null; codec a137 = null; video a138 = null; audio a139 = null; profile a140 = null; level a141 = null; android a142 = null; androidx a143 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaCodec a0 = null; MediaCodecList a1 = null; MediaCodecInfo a2 = null; CodecCapabilities a3 = null; CodecProfileLevel a4 = null; MediaFormat a5 = null; MediaPlayer a6 = null; VideoDecoder a7 = null; VideoEncoder a8 = null; AudioEncoder a9 = null; AudioDecoder a10 = null; MediaCapabilities a11 = null; VideoCapabilities a12 = null; AudioCapabilities a13 = null; EncoderCapabilities a14 = null; PerformancePoint a15 = null; CodecException a16 = null; createDecoderByType a17 = null; createEncoderByType a18 = null; createByCodecName a19 = null; findDecoderForFormat a20 = null; findEncoderForFormat a21 = null; getCodecInfoAt a22 = null; getCodecCount a23 = null; getCodecInfos a24 = null; isHardwareAccelerated a25 = null; isEncoder a26 = null; isSoftwareOnly a27 = null; isVendor a28 = null; isAlias a29 = null; getCanonicalName a30 = null; getSupportedTypes a31 = null; getCapabilitiesForType a32 = null; isFeatureSupported a33 = null; isFeatureRequired a34 = null; getMaxSupportedInstances a35 = null; getProfileLevels a36 = null; isFormatSupported a37 = null; getVideoCapabilities a38 = null; getAudioCapabilities a39 = null; getEncoderCapabilities a40 = null; getSupportedColorFormats a41 = null; getBitrateRange a42 = null; getSupportedPerformancePoints a43 = null; getComplexityRange a44 = null; getQualityRange a45 = null; isBitrateModeSupported a46 = null; getDefaultColorFormat a47 = null; getSupportedSampleRates a48 = null; isSampleRateSupported a49 = null; getMaxInputChannelCount a50 = null; getSupportedWidths a51 = null; getSupportedHeights a52 = null; getSupportedFrameRates a53 = null; getAchievableFrameRatesFor a54 = null; MIMETYPE_VIDEO_AV1 a55 = null; MIMETYPE_VIDEO_HEVC a56 = null; MIMETYPE_VIDEO_AVC a57 = null; MIMETYPE_VIDEO_VP9 a58 = null; MIMETYPE_VIDEO_VP8 a59 = null; MIMETYPE_VIDEO_DOLBY_VISION a60 = null; MIMETYPE_VIDEO_MPEG2 a61 = null; MIMETYPE_VIDEO_MPEG4 a62 = null; MIMETYPE_VIDEO_RAW a63 = null; MIMETYPE_AUDIO_OPUS a64 = null; MIMETYPE_AUDIO_AAC a65 = null; MIMETYPE_AUDIO_FLAC a66 = null; MIMETYPE_AUDIO_MPEG a67 = null; MIMETYPE_AUDIO_RAW a68 = null; MIMETYPE_AUDIO_VORBIS a69 = null; MIMETYPE_AUDIO_AMR_NB a70 = null; MIMETYPE_AUDIO_AMR_WB a71 = null; MIMETYPE_AUDIO_AC3 a72 = null; MIMETYPE_AUDIO_EAC3 a73 = null; MIMETYPE_AUDIO_EAC3_JOC a74 = null; MIMETYPE_AUDIO_DTS a75 = null; MIMETYPE_AUDIO_DOLBY_TRUEHD a76 = null; AV1ProfileMain8 a77 = null; AV1ProfileMain10 a78 = null; AV1ProfileMain10HDR10 a79 = null; AV1ProfileMain10HDR10Plus a80 = null; AV1Level21 a81 = null; AV1Level31 a82 = null; AV1Level41 a83 = null; AV1Level51 a84 = null; AV1Level61 a85 = null; HEVCProfileMain a86 = null; HEVCProfileMain10 a87 = null; HEVCProfileMain10HDR10 a88 = null; HEVCProfileMain10HDR10Plus a89 = null; HEVCProfileMainStill a90 = null; HEVCHighTierLevel41 a91 = null; HEVCMainTierLevel41 a92 = null; AVCProfileBaseline a93 = null; AVCProfileMain a94 = null; AVCProfileHigh a95 = null; AVCProfileHigh10 a96 = null; AVCProfileHigh422 a97 = null; AVCProfileHigh444 a98 = null; AVCProfileConstrainedBaseline a99 = null; AVCProfileConstrainedHigh a100 = null; AVCLevel41 a101 = null; VP9Profile0 a102 = null; VP9Profile1 a103 = null; VP9Profile2 a104 = null; VP9Profile3 a105 = null; VP9Profile2HDR a106 = null; VP9Profile3HDR a107 = null; VP9Level41 a108 = null; DolbyVisionProfileDvheSt a109 = null; DolbyVisionProfileDvavPer a110 = null; FEATURE_SecurePlayback a111 = null; FEATURE_TunneledPlayback a112 = null; FEATURE_AdaptivePlayback a113 = null; FEATURE_PartialFrame a114 = null; FEATURE_MultipleFrames a115 = null; FEATURE_DynamicTimestamp a116 = null; FEATURE_FrameParsing a117 = null; FEATURE_IntraRefresh a118 = null; FEATURE_HdrEditing a119 = null; FEATURE_HlgEditing a120 = null; FEATURE_DetachedSurface a121 = null; FEATURE_LowLatency a122 = null; FEATURE_EncodingStatistics a123 = null; FEATURE_QpBounds a124 = null; COLOR_FormatSurface a125 = null; COLOR_FormatYUV420Flexible a126 = null; COLOR_FormatYUV420Planar a127 = null; COLOR_FormatYUV420SemiPlanar a128 = null; COLOR_Format32bitARGB8888 a129 = null; COLOR_FormatRGBFlexible a130 = null; BITRATE_MODE_CBR a131 = null; BITRATE_MODE_VBR a132 = null; BITRATE_MODE_CQ a133 = null; BITRATE_MODE_CBR_FD a134 = null; REGULAR_CODECS a135 = null; ALL_CODECS a136 = null; codec a137 = null; video a138 = null; audio a139 = null; profile a140 = null; level a141 = null; android a142 = null; androidx a143 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("codec a0 = null; video a1 = null; audio a2 = null; profile a3 = null; level a4 = null; encoder a5 = null; decoder a6 = null; mimeType a7 = null; av1 a8 = null; hevc a9 = null; opus a10 = null; VideoCodec a11 = null; AudioCodec a12 = null; isConfigSupported a13 = null; decodingInfo a14 = null; encodingInfo a15 = null; VP8ProfileMain a16 = null; DolbyVisionLevelUhd60 a17 = null; DolbyVisionProfileDvheDtr a18 = null; KEY_MIME a19 = null; KEY_WIDTH a20 = null; KEY_HEIGHT a21 = null; KEY_BIT_RATE a22 = null; KEY_FRAME_RATE a23 = null; KEY_COLOR_FORMAT a24 = null; android a25 = null; androidx a26 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("codec a0 = null; video a1 = null; audio a2 = null; profile a3 = null; level a4 = null; encoder a5 = null; decoder a6 = null; mimeType a7 = null; av1 a8 = null; hevc a9 = null; opus a10 = null; VideoCodec a11 = null; AudioCodec a12 = null; isConfigSupported a13 = null; decodingInfo a14 = null; encodingInfo a15 = null; VP8ProfileMain a16 = null; DolbyVisionLevelUhd60 a17 = null; DolbyVisionProfileDvheDtr a18 = null; KEY_MIME a19 = null; KEY_WIDTH a20 = null; KEY_HEIGHT a21 = null; KEY_BIT_RATE a22 = null; KEY_FRAME_RATE a23 = null; KEY_COLOR_FORMAT a24 = null; android a25 = null; androidx a26 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "MediaCodec", "null", "val", "MediaCodecList", "null", "val", "MediaCodecInfo", "null", "val", "CodecCapabilities", "null", "val", "CodecProfileLevel", "null", "val", "MediaFormat", "null", "val", "MediaPlayer", "null", "val", "VideoDecoder", "null", "val", "VideoEncoder", "null", "val", "AudioEncoder", "null", "val", "AudioDecoder", "null", "val", "MediaCapabilities", "null", "val", "VideoCapabilities", "null", "val", "AudioCapabilities", "null", "val", "EncoderCapabilities", "null", "val", "PerformancePoint", "null", "val", "CodecException", "null", "val", "createDecoderByType", "null", "val", "createEncoderByType", "null", "val", "createByCodecName", "null", "val", "findDecoderForFormat", "null", "val", "findEncoderForFormat", "null", "val", "getCodecInfoAt", "null", "val", "getCodecCount", "null", "val", "getCodecInfos", "null", "val", "isHardwareAccelerated", "null", "val", "isEncoder", "null", "val", "isSoftwareOnly", "null", "val", "isVendor", "null", "val", "isAlias", "null", "val", "getCanonicalName", "null", "val", "getSupportedTypes", "null", "val", "getCapabilitiesForType", "null", "val", "isFeatureSupported", "null", "val", "isFeatureRequired", "null", "val", "getMaxSupportedInstances", "null", "val", "getProfileLevels", "null", "val", "isFormatSupported", "null", "val", "getVideoCapabilities", "null", "val", "getAudioCapabilities", "null", "val", "getEncoderCapabilities", "null", "val", "getSupportedColorFormats", "null", "val", "getBitrateRange", "null", "val", "getSupportedPerformancePoints", "null", "val", "getComplexityRange", "null", "val", "getQualityRange", "null", "val", "isBitrateModeSupported", "null", "val", "getDefaultColorFormat", "null", "val", "getSupportedSampleRates", "null", "val", "isSampleRateSupported", "null", "val", "getMaxInputChannelCount", "null", "val", "getSupportedWidths", "null", "val", "getSupportedHeights", "null", "val", "getSupportedFrameRates", "null", "val", "getAchievableFrameRatesFor", "null", "val", "MIMETYPE_VIDEO_AV1", "null", "val", "MIMETYPE_VIDEO_HEVC", "null", "val", "MIMETYPE_VIDEO_AVC", "null", "val", "MIMETYPE_VIDEO_VP9", "null", "val", "MIMETYPE_VIDEO_VP8", "null", "val", "MIMETYPE_VIDEO_DOLBY_VISION", "null", "val", "MIMETYPE_VIDEO_MPEG2", "null", "val", "MIMETYPE_VIDEO_MPEG4", "null", "val", "MIMETYPE_VIDEO_RAW", "null", "val", "MIMETYPE_AUDIO_OPUS", "null", "val", "MIMETYPE_AUDIO_AAC", "null", "val", "MIMETYPE_AUDIO_FLAC", "null", "val", "MIMETYPE_AUDIO_MPEG", "null", "val", "MIMETYPE_AUDIO_RAW", "null", "val", "MIMETYPE_AUDIO_VORBIS", "null", "val", "MIMETYPE_AUDIO_AMR_NB", "null", "val", "MIMETYPE_AUDIO_AMR_WB", "null", "val", "MIMETYPE_AUDIO_AC3", "null", "val", "MIMETYPE_AUDIO_EAC3", "null", "val", "MIMETYPE_AUDIO_EAC3_JOC", "null", "val", "MIMETYPE_AUDIO_DTS", "null", "val", "MIMETYPE_AUDIO_DOLBY_TRUEHD", "null", "val", "AV1ProfileMain8", "null", "val", "AV1ProfileMain10", "null", "val", "AV1ProfileMain10HDR10", "null", "val", "AV1ProfileMain10HDR10Plus", "null", "val", "AV1Level21", "null", "val", "AV1Level31", "null", "val", "AV1Level41", "null", "val", "AV1Level51", "null", "val", "AV1Level61", "null", "val", "HEVCProfileMain", "null", "val", "HEVCProfileMain10", "null", "val", "HEVCProfileMain10HDR10", "null", "val", "HEVCProfileMain10HDR10Plus", "null", "val", "HEVCProfileMainStill", "null", "val", "HEVCHighTierLevel41", "null", "val", "HEVCMainTierLevel41", "null", "val", "AVCProfileBaseline", "null", "val", "AVCProfileMain", "null", "val", "AVCProfileHigh", "null", "val", "AVCProfileHigh10", "null", "val", "AVCProfileHigh422", "null", "val", "AVCProfileHigh444", "null", "val", "AVCProfileConstrainedBaseline", "null", "val", "AVCProfileConstrainedHigh", "null", "val", "AVCLevel41", "null", "val", "VP9Profile0", "null", "val", "VP9Profile1", "null", "val", "VP9Profile2", "null", "val", "VP9Profile3", "null", "val", "VP9Profile2HDR", "null", "val", "VP9Profile3HDR", "null", "val", "VP9Level41", "null", "val", "DolbyVisionProfileDvheSt", "null", "val", "DolbyVisionProfileDvavPer", "null", "val", "FEATURE_SecurePlayback", "null", "val", "FEATURE_TunneledPlayback", "null", "val", "FEATURE_AdaptivePlayback", "null", "val", "FEATURE_PartialFrame", "null", "val", "FEATURE_MultipleFrames", "null", "val", "FEATURE_DynamicTimestamp", "null", "val", "FEATURE_FrameParsing", "null", "val", "FEATURE_IntraRefresh", "null", "val", "FEATURE_HdrEditing", "null", "val", "FEATURE_HlgEditing", "null", "val", "FEATURE_DetachedSurface", "null", "val", "FEATURE_LowLatency", "null", "val", "FEATURE_EncodingStatistics", "null", "val", "FEATURE_QpBounds", "null", "val", "COLOR_FormatSurface", "null", "val", "COLOR_FormatYUV420Flexible", "null", "val", "COLOR_FormatYUV420Planar", "null", "val", "COLOR_FormatYUV420SemiPlanar", "null", "val", "COLOR_Format32bitARGB8888", "null", "val", "COLOR_FormatRGBFlexible", "null", "val", "BITRATE_MODE_CBR", "null", "val", "BITRATE_MODE_VBR", "null", "val", "BITRATE_MODE_CQ", "null", "val", "BITRATE_MODE_CBR_FD", "null", "val", "REGULAR_CODECS", "null", "val", "ALL_CODECS", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: MediaCodec = null; val a1: MediaCodecList = null; val a2: MediaCodecInfo = null; val a3: CodecCapabilities = null; val a4: CodecProfileLevel = null; val a5: MediaFormat = null; val a6: MediaPlayer = null; val a7: VideoDecoder = null; val a8: VideoEncoder = null; val a9: AudioEncoder = null; val a10: AudioDecoder = null; val a11: MediaCapabilities = null; val a12: VideoCapabilities = null; val a13: AudioCapabilities = null; val a14: EncoderCapabilities = null; val a15: PerformancePoint = null; val a16: CodecException = null; val a17: createDecoderByType = null; val a18: createEncoderByType = null; val a19: createByCodecName = null; val a20: findDecoderForFormat = null; val a21: findEncoderForFormat = null; val a22: getCodecInfoAt = null; val a23: getCodecCount = null; val a24: getCodecInfos = null; val a25: isHardwareAccelerated = null; val a26: isEncoder = null; val a27: isSoftwareOnly = null; val a28: isVendor = null; val a29: isAlias = null; val a30: getCanonicalName = null; val a31: getSupportedTypes = null; val a32: getCapabilitiesForType = null; val a33: isFeatureSupported = null; val a34: isFeatureRequired = null; val a35: getMaxSupportedInstances = null; val a36: getProfileLevels = null; val a37: isFormatSupported = null; val a38: getVideoCapabilities = null; val a39: getAudioCapabilities = null; val a40: getEncoderCapabilities = null; val a41: getSupportedColorFormats = null; val a42: getBitrateRange = null; val a43: getSupportedPerformancePoints = null; val a44: getComplexityRange = null; val a45: getQualityRange = null; val a46: isBitrateModeSupported = null; val a47: getDefaultColorFormat = null; val a48: getSupportedSampleRates = null; val a49: isSampleRateSupported = null; val a50: getMaxInputChannelCount = null; val a51: getSupportedWidths = null; val a52: getSupportedHeights = null; val a53: getSupportedFrameRates = null; val a54: getAchievableFrameRatesFor = null; val a55: MIMETYPE_VIDEO_AV1 = null; val a56: MIMETYPE_VIDEO_HEVC = null; val a57: MIMETYPE_VIDEO_AVC = null; val a58: MIMETYPE_VIDEO_VP9 = null; val a59: MIMETYPE_VIDEO_VP8 = null; val a60: MIMETYPE_VIDEO_DOLBY_VISION = null; val a61: MIMETYPE_VIDEO_MPEG2 = null; val a62: MIMETYPE_VIDEO_MPEG4 = null; val a63: MIMETYPE_VIDEO_RAW = null; val a64: MIMETYPE_AUDIO_OPUS = null; val a65: MIMETYPE_AUDIO_AAC = null; val a66: MIMETYPE_AUDIO_FLAC = null; val a67: MIMETYPE_AUDIO_MPEG = null; val a68: MIMETYPE_AUDIO_RAW = null; val a69: MIMETYPE_AUDIO_VORBIS = null; val a70: MIMETYPE_AUDIO_AMR_NB = null; val a71: MIMETYPE_AUDIO_AMR_WB = null; val a72: MIMETYPE_AUDIO_AC3 = null; val a73: MIMETYPE_AUDIO_EAC3 = null; val a74: MIMETYPE_AUDIO_EAC3_JOC = null; val a75: MIMETYPE_AUDIO_DTS = null; val a76: MIMETYPE_AUDIO_DOLBY_TRUEHD = null; val a77: AV1ProfileMain8 = null; val a78: AV1ProfileMain10 = null; val a79: AV1ProfileMain10HDR10 = null; val a80: AV1ProfileMain10HDR10Plus = null; val a81: AV1Level21 = null; val a82: AV1Level31 = null; val a83: AV1Level41 = null; val a84: AV1Level51 = null; val a85: AV1Level61 = null; val a86: HEVCProfileMain = null; val a87: HEVCProfileMain10 = null; val a88: HEVCProfileMain10HDR10 = null; val a89: HEVCProfileMain10HDR10Plus = null; val a90: HEVCProfileMainStill = null; val a91: HEVCHighTierLevel41 = null; val a92: HEVCMainTierLevel41 = null; val a93: AVCProfileBaseline = null; val a94: AVCProfileMain = null; val a95: AVCProfileHigh = null; val a96: AVCProfileHigh10 = null; val a97: AVCProfileHigh422 = null; val a98: AVCProfileHigh444 = null; val a99: AVCProfileConstrainedBaseline = null; val a100: AVCProfileConstrainedHigh = null; val a101: AVCLevel41 = null; val a102: VP9Profile0 = null; val a103: VP9Profile1 = null; val a104: VP9Profile2 = null; val a105: VP9Profile3 = null; val a106: VP9Profile2HDR = null; val a107: VP9Profile3HDR = null; val a108: VP9Level41 = null; val a109: DolbyVisionProfileDvheSt = null; val a110: DolbyVisionProfileDvavPer = null; val a111: FEATURE_SecurePlayback = null; val a112: FEATURE_TunneledPlayback = null; val a113: FEATURE_AdaptivePlayback = null; val a114: FEATURE_PartialFrame = null; val a115: FEATURE_MultipleFrames = null; val a116: FEATURE_DynamicTimestamp = null; val a117: FEATURE_FrameParsing = null; val a118: FEATURE_IntraRefresh = null; val a119: FEATURE_HdrEditing = null; val a120: FEATURE_HlgEditing = null; val a121: FEATURE_DetachedSurface = null; val a122: FEATURE_LowLatency = null; val a123: FEATURE_EncodingStatistics = null; val a124: FEATURE_QpBounds = null; val a125: COLOR_FormatSurface = null; val a126: COLOR_FormatYUV420Flexible = null; val a127: COLOR_FormatYUV420Planar = null; val a128: COLOR_FormatYUV420SemiPlanar = null; val a129: COLOR_Format32bitARGB8888 = null; val a130: COLOR_FormatRGBFlexible = null; val a131: BITRATE_MODE_CBR = null; val a132: BITRATE_MODE_VBR = null; val a133: BITRATE_MODE_CQ = null; val a134: BITRATE_MODE_CBR_FD = null; val a135: REGULAR_CODECS = null; val a136: ALL_CODECS = null; val a137: codec = null; val a138: video = null; val a139: audio = null; val a140: profile = null; val a141: level = null; val a142: android = null; val a143: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MediaCodec = null; val a1: MediaCodecList = null; val a2: MediaCodecInfo = null; val a3: CodecCapabilities = null; val a4: CodecProfileLevel = null; val a5: MediaFormat = null; val a6: MediaPlayer = null; val a7: VideoDecoder = null; val a8: VideoEncoder = null; val a9: AudioEncoder = null; val a10: AudioDecoder = null; val a11: MediaCapabilities = null; val a12: VideoCapabilities = null; val a13: AudioCapabilities = null; val a14: EncoderCapabilities = null; val a15: PerformancePoint = null; val a16: CodecException = null; val a17: createDecoderByType = null; val a18: createEncoderByType = null; val a19: createByCodecName = null; val a20: findDecoderForFormat = null; val a21: findEncoderForFormat = null; val a22: getCodecInfoAt = null; val a23: getCodecCount = null; val a24: getCodecInfos = null; val a25: isHardwareAccelerated = null; val a26: isEncoder = null; val a27: isSoftwareOnly = null; val a28: isVendor = null; val a29: isAlias = null; val a30: getCanonicalName = null; val a31: getSupportedTypes = null; val a32: getCapabilitiesForType = null; val a33: isFeatureSupported = null; val a34: isFeatureRequired = null; val a35: getMaxSupportedInstances = null; val a36: getProfileLevels = null; val a37: isFormatSupported = null; val a38: getVideoCapabilities = null; val a39: getAudioCapabilities = null; val a40: getEncoderCapabilities = null; val a41: getSupportedColorFormats = null; val a42: getBitrateRange = null; val a43: getSupportedPerformancePoints = null; val a44: getComplexityRange = null; val a45: getQualityRange = null; val a46: isBitrateModeSupported = null; val a47: getDefaultColorFormat = null; val a48: getSupportedSampleRates = null; val a49: isSampleRateSupported = null; val a50: getMaxInputChannelCount = null; val a51: getSupportedWidths = null; val a52: getSupportedHeights = null; val a53: getSupportedFrameRates = null; val a54: getAchievableFrameRatesFor = null; val a55: MIMETYPE_VIDEO_AV1 = null; val a56: MIMETYPE_VIDEO_HEVC = null; val a57: MIMETYPE_VIDEO_AVC = null; val a58: MIMETYPE_VIDEO_VP9 = null; val a59: MIMETYPE_VIDEO_VP8 = null; val a60: MIMETYPE_VIDEO_DOLBY_VISION = null; val a61: MIMETYPE_VIDEO_MPEG2 = null; val a62: MIMETYPE_VIDEO_MPEG4 = null; val a63: MIMETYPE_VIDEO_RAW = null; val a64: MIMETYPE_AUDIO_OPUS = null; val a65: MIMETYPE_AUDIO_AAC = null; val a66: MIMETYPE_AUDIO_FLAC = null; val a67: MIMETYPE_AUDIO_MPEG = null; val a68: MIMETYPE_AUDIO_RAW = null; val a69: MIMETYPE_AUDIO_VORBIS = null; val a70: MIMETYPE_AUDIO_AMR_NB = null; val a71: MIMETYPE_AUDIO_AMR_WB = null; val a72: MIMETYPE_AUDIO_AC3 = null; val a73: MIMETYPE_AUDIO_EAC3 = null; val a74: MIMETYPE_AUDIO_EAC3_JOC = null; val a75: MIMETYPE_AUDIO_DTS = null; val a76: MIMETYPE_AUDIO_DOLBY_TRUEHD = null; val a77: AV1ProfileMain8 = null; val a78: AV1ProfileMain10 = null; val a79: AV1ProfileMain10HDR10 = null; val a80: AV1ProfileMain10HDR10Plus = null; val a81: AV1Level21 = null; val a82: AV1Level31 = null; val a83: AV1Level41 = null; val a84: AV1Level51 = null; val a85: AV1Level61 = null; val a86: HEVCProfileMain = null; val a87: HEVCProfileMain10 = null; val a88: HEVCProfileMain10HDR10 = null; val a89: HEVCProfileMain10HDR10Plus = null; val a90: HEVCProfileMainStill = null; val a91: HEVCHighTierLevel41 = null; val a92: HEVCMainTierLevel41 = null; val a93: AVCProfileBaseline = null; val a94: AVCProfileMain = null; val a95: AVCProfileHigh = null; val a96: AVCProfileHigh10 = null; val a97: AVCProfileHigh422 = null; val a98: AVCProfileHigh444 = null; val a99: AVCProfileConstrainedBaseline = null; val a100: AVCProfileConstrainedHigh = null; val a101: AVCLevel41 = null; val a102: VP9Profile0 = null; val a103: VP9Profile1 = null; val a104: VP9Profile2 = null; val a105: VP9Profile3 = null; val a106: VP9Profile2HDR = null; val a107: VP9Profile3HDR = null; val a108: VP9Level41 = null; val a109: DolbyVisionProfileDvheSt = null; val a110: DolbyVisionProfileDvavPer = null; val a111: FEATURE_SecurePlayback = null; val a112: FEATURE_TunneledPlayback = null; val a113: FEATURE_AdaptivePlayback = null; val a114: FEATURE_PartialFrame = null; val a115: FEATURE_MultipleFrames = null; val a116: FEATURE_DynamicTimestamp = null; val a117: FEATURE_FrameParsing = null; val a118: FEATURE_IntraRefresh = null; val a119: FEATURE_HdrEditing = null; val a120: FEATURE_HlgEditing = null; val a121: FEATURE_DetachedSurface = null; val a122: FEATURE_LowLatency = null; val a123: FEATURE_EncodingStatistics = null; val a124: FEATURE_QpBounds = null; val a125: COLOR_FormatSurface = null; val a126: COLOR_FormatYUV420Flexible = null; val a127: COLOR_FormatYUV420Planar = null; val a128: COLOR_FormatYUV420SemiPlanar = null; val a129: COLOR_Format32bitARGB8888 = null; val a130: COLOR_FormatRGBFlexible = null; val a131: BITRATE_MODE_CBR = null; val a132: BITRATE_MODE_VBR = null; val a133: BITRATE_MODE_CQ = null; val a134: BITRATE_MODE_CBR_FD = null; val a135: REGULAR_CODECS = null; val a136: ALL_CODECS = null; val a137: codec = null; val a138: video = null; val a139: audio = null; val a140: profile = null; val a141: level = null; val a142: android = null; val a143: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: codec = null; val a1: video = null; val a2: audio = null; val a3: profile = null; val a4: level = null; val a5: encoder = null; val a6: decoder = null; val a7: mimeType = null; val a8: av1 = null; val a9: hevc = null; val a10: opus = null; val a11: VideoCodec = null; val a12: AudioCodec = null; val a13: isConfigSupported = null; val a14: decodingInfo = null; val a15: encodingInfo = null; val a16: VP8ProfileMain = null; val a17: DolbyVisionLevelUhd60 = null; val a18: DolbyVisionProfileDvheDtr = null; val a19: KEY_MIME = null; val a20: KEY_WIDTH = null; val a21: KEY_HEIGHT = null; val a22: KEY_BIT_RATE = null; val a23: KEY_FRAME_RATE = null; val a24: KEY_COLOR_FORMAT = null; val a25: android = null; val a26: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: codec = null; val a1: video = null; val a2: audio = null; val a3: profile = null; val a4: level = null; val a5: encoder = null; val a6: decoder = null; val a7: mimeType = null; val a8: av1 = null; val a9: hevc = null; val a10: opus = null; val a11: VideoCodec = null; val a12: AudioCodec = null; val a13: isConfigSupported = null; val a14: decodingInfo = null; val a15: encodingInfo = null; val a16: VP8ProfileMain = null; val a17: DolbyVisionLevelUhd60 = null; val a18: DolbyVisionProfileDvheDtr = null; val a19: KEY_MIME = null; val a20: KEY_WIDTH = null; val a21: KEY_HEIGHT = null; val a22: KEY_BIT_RATE = null; val a23: KEY_FRAME_RATE = null; val a24: KEY_COLOR_FORMAT = null; val a25: android = null; val a26: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun codec421JsSwiftGroovyObjc() {
        // v0.1.421 codec audit: JS createDecoderByType and AV1ProfileMain8 stay plain and window dyes as before, Swift createDecoderByType stays plain, Groovy isHardwareAccelerated dyes, ObjC createDecoderByType stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "VideoDecoder", "const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = MediaCodec; const a1 = VideoDecoder; const a2 = decodingInfo; const a3 = window; const a4 = navigator; const a5 = codec; const a6 = video; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = MediaCodec; const a1 = VideoDecoder; const a2 = decodingInfo; const a3 = window; const a4 = navigator; const a5 = codec; const a6 = video; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "VideoDecoder", "const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = MediaCodec; const a1 = VideoDecoder; const a2 = decodingInfo; const a3 = window; const a4 = navigator; const a5 = codec; const a6 = video; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = MediaCodec; const a1 = VideoDecoder; const a2 = decodingInfo; const a3 = window; const a4 = navigator; const a5 = codec; const a6 = video; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "VideoDecoder", "let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: MediaCodec = x; let a1: VideoDecoder = x; let a2: decodingInfo = x; let a3: window = x; let a4: navigator = x; let a5: codec = x; let a6: video = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: MediaCodec = x; let a1: VideoDecoder = x; let a2: decodingInfo = x; let a3: window = x; let a4: navigator = x; let a5: codec = x; let a6: video = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "VideoDecoder", "let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: MediaCodec = x; let a1: VideoDecoder = x; let a2: decodingInfo = x; let a3: window = x; let a4: navigator = x; let a5: codec = x; let a6: video = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: MediaCodec = x; let a1: VideoDecoder = x; let a2: decodingInfo = x; let a3: window = x; let a4: navigator = x; let a5: codec = x; let a6: video = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: MediaCodec = x; var a1: VideoDecoder = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: codec = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MediaCodec = x; var a1: VideoDecoder = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: codec = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: MediaCodec = x; var a1: VideoDecoder = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: codec = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MediaCodec = x; var a1: VideoDecoder = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: codec = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("MediaCodec", "null", "MediaCodecList", "null", "MediaCodecInfo", "null", "CodecCapabilities", "null", "CodecProfileLevel", "null", "MediaFormat", "null", "MediaPlayer", "null", "VideoDecoder", "null", "VideoEncoder", "null", "AudioEncoder", "null", "AudioDecoder", "null", "MediaCapabilities", "null", "VideoCapabilities", "null", "AudioCapabilities", "null", "EncoderCapabilities", "null", "PerformancePoint", "null", "CodecException", "null", "createDecoderByType", "null", "createEncoderByType", "null", "createByCodecName", "null", "findDecoderForFormat", "null", "findEncoderForFormat", "null", "getCodecInfoAt", "null", "getCodecCount", "null", "getCodecInfos", "null", "isHardwareAccelerated", "null", "isEncoder", "null", "isSoftwareOnly", "null", "isVendor", "null", "isAlias", "null", "getCanonicalName", "null", "getSupportedTypes", "null", "getCapabilitiesForType", "null", "isFeatureSupported", "null", "isFeatureRequired", "null", "getMaxSupportedInstances", "null", "getProfileLevels", "null", "isFormatSupported", "null", "getVideoCapabilities", "null", "getAudioCapabilities", "null", "getEncoderCapabilities", "null", "getSupportedColorFormats", "null", "getBitrateRange", "null", "getSupportedPerformancePoints", "null", "getComplexityRange", "null", "getQualityRange", "null", "isBitrateModeSupported", "null", "getDefaultColorFormat", "null", "getSupportedSampleRates", "null", "isSampleRateSupported", "null", "getMaxInputChannelCount", "null", "getSupportedWidths", "null", "getSupportedHeights", "null", "getSupportedFrameRates", "null", "getAchievableFrameRatesFor", "null", "MIMETYPE_VIDEO_AV1", "null", "MIMETYPE_VIDEO_HEVC", "null", "MIMETYPE_VIDEO_AVC", "null", "MIMETYPE_VIDEO_VP9", "null", "MIMETYPE_VIDEO_VP8", "null", "MIMETYPE_VIDEO_DOLBY_VISION", "null", "MIMETYPE_VIDEO_MPEG2", "null", "MIMETYPE_VIDEO_MPEG4", "null", "MIMETYPE_VIDEO_RAW", "null", "MIMETYPE_AUDIO_OPUS", "null", "MIMETYPE_AUDIO_AAC", "null", "MIMETYPE_AUDIO_FLAC", "null", "MIMETYPE_AUDIO_MPEG", "null", "MIMETYPE_AUDIO_RAW", "null", "MIMETYPE_AUDIO_VORBIS", "null", "MIMETYPE_AUDIO_AMR_NB", "null", "MIMETYPE_AUDIO_AMR_WB", "null", "MIMETYPE_AUDIO_AC3", "null", "MIMETYPE_AUDIO_EAC3", "null", "MIMETYPE_AUDIO_EAC3_JOC", "null", "MIMETYPE_AUDIO_DTS", "null", "MIMETYPE_AUDIO_DOLBY_TRUEHD", "null", "AV1ProfileMain8", "null", "AV1ProfileMain10", "null", "AV1ProfileMain10HDR10", "null", "AV1ProfileMain10HDR10Plus", "null", "AV1Level21", "null", "AV1Level31", "null", "AV1Level41", "null", "AV1Level51", "null", "AV1Level61", "null", "HEVCProfileMain", "null", "HEVCProfileMain10", "null", "HEVCProfileMain10HDR10", "null", "HEVCProfileMain10HDR10Plus", "null", "HEVCProfileMainStill", "null", "HEVCHighTierLevel41", "null", "HEVCMainTierLevel41", "null", "AVCProfileBaseline", "null", "AVCProfileMain", "null", "AVCProfileHigh", "null", "AVCProfileHigh10", "null", "AVCProfileHigh422", "null", "AVCProfileHigh444", "null", "AVCProfileConstrainedBaseline", "null", "AVCProfileConstrainedHigh", "null", "AVCLevel41", "null", "VP9Profile0", "null", "VP9Profile1", "null", "VP9Profile2", "null", "VP9Profile3", "null", "VP9Profile2HDR", "null", "VP9Profile3HDR", "null", "VP9Level41", "null", "DolbyVisionProfileDvheSt", "null", "DolbyVisionProfileDvavPer", "null", "FEATURE_SecurePlayback", "null", "FEATURE_TunneledPlayback", "null", "FEATURE_AdaptivePlayback", "null", "FEATURE_PartialFrame", "null", "FEATURE_MultipleFrames", "null", "FEATURE_DynamicTimestamp", "null", "FEATURE_FrameParsing", "null", "FEATURE_IntraRefresh", "null", "FEATURE_HdrEditing", "null", "FEATURE_HlgEditing", "null", "FEATURE_DetachedSurface", "null", "FEATURE_LowLatency", "null", "FEATURE_EncodingStatistics", "null", "FEATURE_QpBounds", "null", "COLOR_FormatSurface", "null", "COLOR_FormatYUV420Flexible", "null", "COLOR_FormatYUV420Planar", "null", "COLOR_FormatYUV420SemiPlanar", "null", "COLOR_Format32bitARGB8888", "null", "COLOR_FormatRGBFlexible", "null", "BITRATE_MODE_CBR", "null", "BITRATE_MODE_VBR", "null", "BITRATE_MODE_CQ", "null", "BITRATE_MODE_CBR_FD", "null", "REGULAR_CODECS", "null", "ALL_CODECS", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("MediaCodec a0 = null; MediaCodecList a1 = null; MediaCodecInfo a2 = null; CodecCapabilities a3 = null; CodecProfileLevel a4 = null; MediaFormat a5 = null; MediaPlayer a6 = null; VideoDecoder a7 = null; VideoEncoder a8 = null; AudioEncoder a9 = null; AudioDecoder a10 = null; MediaCapabilities a11 = null; VideoCapabilities a12 = null; AudioCapabilities a13 = null; EncoderCapabilities a14 = null; PerformancePoint a15 = null; CodecException a16 = null; createDecoderByType a17 = null; createEncoderByType a18 = null; createByCodecName a19 = null; findDecoderForFormat a20 = null; findEncoderForFormat a21 = null; getCodecInfoAt a22 = null; getCodecCount a23 = null; getCodecInfos a24 = null; isHardwareAccelerated a25 = null; isEncoder a26 = null; isSoftwareOnly a27 = null; isVendor a28 = null; isAlias a29 = null; getCanonicalName a30 = null; getSupportedTypes a31 = null; getCapabilitiesForType a32 = null; isFeatureSupported a33 = null; isFeatureRequired a34 = null; getMaxSupportedInstances a35 = null; getProfileLevels a36 = null; isFormatSupported a37 = null; getVideoCapabilities a38 = null; getAudioCapabilities a39 = null; getEncoderCapabilities a40 = null; getSupportedColorFormats a41 = null; getBitrateRange a42 = null; getSupportedPerformancePoints a43 = null; getComplexityRange a44 = null; getQualityRange a45 = null; isBitrateModeSupported a46 = null; getDefaultColorFormat a47 = null; getSupportedSampleRates a48 = null; isSampleRateSupported a49 = null; getMaxInputChannelCount a50 = null; getSupportedWidths a51 = null; getSupportedHeights a52 = null; getSupportedFrameRates a53 = null; getAchievableFrameRatesFor a54 = null; MIMETYPE_VIDEO_AV1 a55 = null; MIMETYPE_VIDEO_HEVC a56 = null; MIMETYPE_VIDEO_AVC a57 = null; MIMETYPE_VIDEO_VP9 a58 = null; MIMETYPE_VIDEO_VP8 a59 = null; MIMETYPE_VIDEO_DOLBY_VISION a60 = null; MIMETYPE_VIDEO_MPEG2 a61 = null; MIMETYPE_VIDEO_MPEG4 a62 = null; MIMETYPE_VIDEO_RAW a63 = null; MIMETYPE_AUDIO_OPUS a64 = null; MIMETYPE_AUDIO_AAC a65 = null; MIMETYPE_AUDIO_FLAC a66 = null; MIMETYPE_AUDIO_MPEG a67 = null; MIMETYPE_AUDIO_RAW a68 = null; MIMETYPE_AUDIO_VORBIS a69 = null; MIMETYPE_AUDIO_AMR_NB a70 = null; MIMETYPE_AUDIO_AMR_WB a71 = null; MIMETYPE_AUDIO_AC3 a72 = null; MIMETYPE_AUDIO_EAC3 a73 = null; MIMETYPE_AUDIO_EAC3_JOC a74 = null; MIMETYPE_AUDIO_DTS a75 = null; MIMETYPE_AUDIO_DOLBY_TRUEHD a76 = null; AV1ProfileMain8 a77 = null; AV1ProfileMain10 a78 = null; AV1ProfileMain10HDR10 a79 = null; AV1ProfileMain10HDR10Plus a80 = null; AV1Level21 a81 = null; AV1Level31 a82 = null; AV1Level41 a83 = null; AV1Level51 a84 = null; AV1Level61 a85 = null; HEVCProfileMain a86 = null; HEVCProfileMain10 a87 = null; HEVCProfileMain10HDR10 a88 = null; HEVCProfileMain10HDR10Plus a89 = null; HEVCProfileMainStill a90 = null; HEVCHighTierLevel41 a91 = null; HEVCMainTierLevel41 a92 = null; AVCProfileBaseline a93 = null; AVCProfileMain a94 = null; AVCProfileHigh a95 = null; AVCProfileHigh10 a96 = null; AVCProfileHigh422 a97 = null; AVCProfileHigh444 a98 = null; AVCProfileConstrainedBaseline a99 = null; AVCProfileConstrainedHigh a100 = null; AVCLevel41 a101 = null; VP9Profile0 a102 = null; VP9Profile1 a103 = null; VP9Profile2 a104 = null; VP9Profile3 a105 = null; VP9Profile2HDR a106 = null; VP9Profile3HDR a107 = null; VP9Level41 a108 = null; DolbyVisionProfileDvheSt a109 = null; DolbyVisionProfileDvavPer a110 = null; FEATURE_SecurePlayback a111 = null; FEATURE_TunneledPlayback a112 = null; FEATURE_AdaptivePlayback a113 = null; FEATURE_PartialFrame a114 = null; FEATURE_MultipleFrames a115 = null; FEATURE_DynamicTimestamp a116 = null; FEATURE_FrameParsing a117 = null; FEATURE_IntraRefresh a118 = null; FEATURE_HdrEditing a119 = null; FEATURE_HlgEditing a120 = null; FEATURE_DetachedSurface a121 = null; FEATURE_LowLatency a122 = null; FEATURE_EncodingStatistics a123 = null; FEATURE_QpBounds a124 = null; COLOR_FormatSurface a125 = null; COLOR_FormatYUV420Flexible a126 = null; COLOR_FormatYUV420Planar a127 = null; COLOR_FormatYUV420SemiPlanar a128 = null; COLOR_Format32bitARGB8888 a129 = null; COLOR_FormatRGBFlexible a130 = null; BITRATE_MODE_CBR a131 = null; BITRATE_MODE_VBR a132 = null; BITRATE_MODE_CQ a133 = null; BITRATE_MODE_CBR_FD a134 = null; REGULAR_CODECS a135 = null; ALL_CODECS a136 = null; codec a137 = null; video a138 = null; audio a139 = null; profile a140 = null; level a141 = null; android a142 = null; androidx a143 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaCodec a0 = null; MediaCodecList a1 = null; MediaCodecInfo a2 = null; CodecCapabilities a3 = null; CodecProfileLevel a4 = null; MediaFormat a5 = null; MediaPlayer a6 = null; VideoDecoder a7 = null; VideoEncoder a8 = null; AudioEncoder a9 = null; AudioDecoder a10 = null; MediaCapabilities a11 = null; VideoCapabilities a12 = null; AudioCapabilities a13 = null; EncoderCapabilities a14 = null; PerformancePoint a15 = null; CodecException a16 = null; createDecoderByType a17 = null; createEncoderByType a18 = null; createByCodecName a19 = null; findDecoderForFormat a20 = null; findEncoderForFormat a21 = null; getCodecInfoAt a22 = null; getCodecCount a23 = null; getCodecInfos a24 = null; isHardwareAccelerated a25 = null; isEncoder a26 = null; isSoftwareOnly a27 = null; isVendor a28 = null; isAlias a29 = null; getCanonicalName a30 = null; getSupportedTypes a31 = null; getCapabilitiesForType a32 = null; isFeatureSupported a33 = null; isFeatureRequired a34 = null; getMaxSupportedInstances a35 = null; getProfileLevels a36 = null; isFormatSupported a37 = null; getVideoCapabilities a38 = null; getAudioCapabilities a39 = null; getEncoderCapabilities a40 = null; getSupportedColorFormats a41 = null; getBitrateRange a42 = null; getSupportedPerformancePoints a43 = null; getComplexityRange a44 = null; getQualityRange a45 = null; isBitrateModeSupported a46 = null; getDefaultColorFormat a47 = null; getSupportedSampleRates a48 = null; isSampleRateSupported a49 = null; getMaxInputChannelCount a50 = null; getSupportedWidths a51 = null; getSupportedHeights a52 = null; getSupportedFrameRates a53 = null; getAchievableFrameRatesFor a54 = null; MIMETYPE_VIDEO_AV1 a55 = null; MIMETYPE_VIDEO_HEVC a56 = null; MIMETYPE_VIDEO_AVC a57 = null; MIMETYPE_VIDEO_VP9 a58 = null; MIMETYPE_VIDEO_VP8 a59 = null; MIMETYPE_VIDEO_DOLBY_VISION a60 = null; MIMETYPE_VIDEO_MPEG2 a61 = null; MIMETYPE_VIDEO_MPEG4 a62 = null; MIMETYPE_VIDEO_RAW a63 = null; MIMETYPE_AUDIO_OPUS a64 = null; MIMETYPE_AUDIO_AAC a65 = null; MIMETYPE_AUDIO_FLAC a66 = null; MIMETYPE_AUDIO_MPEG a67 = null; MIMETYPE_AUDIO_RAW a68 = null; MIMETYPE_AUDIO_VORBIS a69 = null; MIMETYPE_AUDIO_AMR_NB a70 = null; MIMETYPE_AUDIO_AMR_WB a71 = null; MIMETYPE_AUDIO_AC3 a72 = null; MIMETYPE_AUDIO_EAC3 a73 = null; MIMETYPE_AUDIO_EAC3_JOC a74 = null; MIMETYPE_AUDIO_DTS a75 = null; MIMETYPE_AUDIO_DOLBY_TRUEHD a76 = null; AV1ProfileMain8 a77 = null; AV1ProfileMain10 a78 = null; AV1ProfileMain10HDR10 a79 = null; AV1ProfileMain10HDR10Plus a80 = null; AV1Level21 a81 = null; AV1Level31 a82 = null; AV1Level41 a83 = null; AV1Level51 a84 = null; AV1Level61 a85 = null; HEVCProfileMain a86 = null; HEVCProfileMain10 a87 = null; HEVCProfileMain10HDR10 a88 = null; HEVCProfileMain10HDR10Plus a89 = null; HEVCProfileMainStill a90 = null; HEVCHighTierLevel41 a91 = null; HEVCMainTierLevel41 a92 = null; AVCProfileBaseline a93 = null; AVCProfileMain a94 = null; AVCProfileHigh a95 = null; AVCProfileHigh10 a96 = null; AVCProfileHigh422 a97 = null; AVCProfileHigh444 a98 = null; AVCProfileConstrainedBaseline a99 = null; AVCProfileConstrainedHigh a100 = null; AVCLevel41 a101 = null; VP9Profile0 a102 = null; VP9Profile1 a103 = null; VP9Profile2 a104 = null; VP9Profile3 a105 = null; VP9Profile2HDR a106 = null; VP9Profile3HDR a107 = null; VP9Level41 a108 = null; DolbyVisionProfileDvheSt a109 = null; DolbyVisionProfileDvavPer a110 = null; FEATURE_SecurePlayback a111 = null; FEATURE_TunneledPlayback a112 = null; FEATURE_AdaptivePlayback a113 = null; FEATURE_PartialFrame a114 = null; FEATURE_MultipleFrames a115 = null; FEATURE_DynamicTimestamp a116 = null; FEATURE_FrameParsing a117 = null; FEATURE_IntraRefresh a118 = null; FEATURE_HdrEditing a119 = null; FEATURE_HlgEditing a120 = null; FEATURE_DetachedSurface a121 = null; FEATURE_LowLatency a122 = null; FEATURE_EncodingStatistics a123 = null; FEATURE_QpBounds a124 = null; COLOR_FormatSurface a125 = null; COLOR_FormatYUV420Flexible a126 = null; COLOR_FormatYUV420Planar a127 = null; COLOR_FormatYUV420SemiPlanar a128 = null; COLOR_Format32bitARGB8888 a129 = null; COLOR_FormatRGBFlexible a130 = null; BITRATE_MODE_CBR a131 = null; BITRATE_MODE_VBR a132 = null; BITRATE_MODE_CQ a133 = null; BITRATE_MODE_CBR_FD a134 = null; REGULAR_CODECS a135 = null; ALL_CODECS a136 = null; codec a137 = null; video a138 = null; audio a139 = null; profile a140 = null; level a141 = null; android a142 = null; androidx a143 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("codec a0 = null; video a1 = null; audio a2 = null; profile a3 = null; level a4 = null; encoder a5 = null; decoder a6 = null; mimeType a7 = null; av1 a8 = null; hevc a9 = null; opus a10 = null; VideoCodec a11 = null; AudioCodec a12 = null; isConfigSupported a13 = null; decodingInfo a14 = null; encodingInfo a15 = null; VP8ProfileMain a16 = null; DolbyVisionLevelUhd60 a17 = null; DolbyVisionProfileDvheDtr a18 = null; KEY_MIME a19 = null; KEY_WIDTH a20 = null; KEY_HEIGHT a21 = null; KEY_BIT_RATE a22 = null; KEY_FRAME_RATE a23 = null; KEY_COLOR_FORMAT a24 = null; android a25 = null; androidx a26 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("codec a0 = null; video a1 = null; audio a2 = null; profile a3 = null; level a4 = null; encoder a5 = null; decoder a6 = null; mimeType a7 = null; av1 a8 = null; hevc a9 = null; opus a10 = null; VideoCodec a11 = null; AudioCodec a12 = null; isConfigSupported a13 = null; decodingInfo a14 = null; encodingInfo a15 = null; VP8ProfileMain a16 = null; DolbyVisionLevelUhd60 a17 = null; DolbyVisionProfileDvheDtr a18 = null; KEY_MIME a19 = null; KEY_WIDTH a20 = null; KEY_HEIGHT a21 = null; KEY_BIT_RATE a22 = null; KEY_FRAME_RATE a23 = null; KEY_COLOR_FORMAT a24 = null; android a25 = null; androidx a26 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("MediaCodec *a0 = nil; VideoDecoder *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; codec *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaCodec *a0 = nil; VideoDecoder *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; codec *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("MediaCodec *a0 = nil; VideoDecoder *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; codec *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaCodec *a0 = nil; VideoDecoder *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; codec *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun codec421DartCsHtmlPythonConfirm() {
        // v0.1.421 codec audit: Dart ImagePicker dyes as before and createDecoderByType stays plain, C# FileOpenPicker dyes as before; HTML data-codec and codec dye as before, Python createDecoderByType stays plain and Tk dyes as before.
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
            keywords("var a0: MediaCodec = x; var a1: VideoDecoder = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: codec = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MediaCodec = x; var a1: VideoDecoder = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: codec = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: MediaCodec = x; var a1: VideoDecoder = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: codec = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MediaCodec = x; var a1: VideoDecoder = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: codec = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("MediaCodec a0 = null; VideoDecoder a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; codec a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaCodec a0 = null; VideoDecoder a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; codec a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("MediaCodec a0 = null; VideoDecoder a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; codec a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaCodec a0 = null; VideoDecoder a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; codec a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-codec", "codec", "</div", "<script", "</script"),
            keywords("<div data-codec=\"secret\" codec=\"x\"></div><script>const a = codec;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-codec=\"secret\" codec=\"x\"></div><script>const a = codec;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-codec", "codec", "</div", "<script", "</script"),
            keywords("<div data-codec=\"secret\" codec=\"x\"></div><script>const a = codec;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-codec=\"secret\" codec=\"x\"></div><script>const a = codec;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = MediaCodec\nb = VideoDecoder\nc = codec\nd = video\ne = MediaPlayer\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MediaCodec\nb = VideoDecoder\nc = codec\nd = video\ne = MediaPlayer\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = MediaCodec\nb = VideoDecoder\nc = codec\nd = video\ne = MediaPlayer\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MediaCodec\nb = VideoDecoder\nc = codec\nd = video\ne = MediaPlayer\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: CodecScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: CodecScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 421\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 421\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 421\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 421\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = CodecScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CodecScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 421; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 421; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 421\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 421\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 421\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 421\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 421; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 421; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 421; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 421; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: CodecScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: CodecScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 421\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 421\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 421\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 421\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = CodecScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CodecScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 421; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 421; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 421\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 421\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 421\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 421\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 421; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 421; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 421; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 421; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("CodecScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("CodecScreen true", SyntaxLanguage.PLAIN)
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
            keywords("CodecScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("CodecScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
