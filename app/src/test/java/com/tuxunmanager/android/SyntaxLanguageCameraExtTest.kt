package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageCameraExtTest: camera extension audit tests
 * in v0.1.420 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageCameraExtTest {

    @Test
    fun cameraext420KotlinJavaScala() {
        // v0.1.420 camera extension audit: Kotlin ExtensionsManager and EXTENSION_NIGHT, Java isExtensionAvailable, Scala ExtensionsManager, ImageCapture dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "ImageCapture", "val", "Preview", "val", "CameraSelector", "val", "ProcessCameraProvider", "val", "ColorSpace", "val", "isHdr", "val", "isWideColorGamut", "val", "getColorMode", "val", "NightMode", "val", "CameraManager", "val", "CameraCharacteristics", "val", "ImageAnalysis", "val", "VideoCapture", "val", "HdrCapabilities", "val", "HDR_TYPE_HDR10", "val", "getSupportedHdrTypes", "val", "MODE_NIGHT_YES", "val", "setDefaultNightMode", "val", "ExtensionsManager", "val", "ExtensionManager", "val", "CameraExtensionCharacteristics", "val", "EXTENSION_NIGHT", "val", "EXTENSION_BOKEH", "val", "EXTENSION_HDR", "val", "EXTENSION_FACE_RETOUCH", "val", "EXTENSION_AUTO", "val", "EXTENSION_NONE", "val", "EXTENSION_MODE_NONE", "val", "EXTENSION_MODE_AUTO", "val", "EXTENSION_MODE_BOKEH", "val", "EXTENSION_MODE_HDR", "val", "EXTENSION_MODE_NIGHT", "val", "EXTENSION_MODE_FACE_RETOUCH", "val", "isExtensionAvailable", "val", "getExtensionStrengthRange", "val", "setExtensionStrength", "val", "getSupportedExtensions", "val", "getExtensionEnabledCameraSelector", "val", "getEstimatedCaptureLatencyRange", "val", "bindToLifecycle", "val", "takePicture", "val", "UltraHdr", "val", "Gainmap", "val", "getGainmap", "val", "setGainmap", "val", "hasGainmap", "val", "isUltraHdr", "val", "setUltraHdr", "val", "getGainmapContents", "val", "setGainmapContents", "val", "getRatioMin", "val", "getRatioMax", "val", "getGamma", "val", "getEpsilonSdr", "val", "getEpsilonHdr", "val", "getDisplayRatioForFullHdr", "val", "getMinDisplayRatioForHdrTransition", "val", "DynamicRange", "val", "DynamicRangeProfiles", "val", "DYNAMIC_RANGE_SDR", "val", "DYNAMIC_RANGE_HDR10", "val", "DYNAMIC_RANGE_HLG10", "val", "DYNAMIC_RANGE_HDR10_PLUS", "val", "DYNAMIC_RANGE_UNSPECIFIED", "val", "getSupportedDynamicRangeProfiles", "val", "setDynamicRangeProfile", "val", "getDynamicRangeProfile", "val", "setDynamicRange", "val", "getDynamicRange", "val", "ENCODING_SDR", "val", "ENCODING_HLG", "val", "ENCODING_HDR10", "val", "ENCODING_HDR10_PLUS", "val", "ENCODING_DOLBY_VISION", "val", "BIT_DEPTH_8_BIT", "val", "BIT_DEPTH_10_BIT", "val", "BIT_DEPTH_UNSPECIFIED", "val", "HLG_10_BIT", "val", "HDR10_10_BIT", "val", "HDR10_PLUS_10_BIT", "val", "DOLBY_VISION_10_BIT", "val", "DOLBY_VISION_8_BIT", "val", "getEncoding", "val", "getBitDepth", "val", "COLOR_MODE_DEFAULT", "val", "COLOR_MODE_WIDE_COLOR_GAMUT", "val", "COLOR_MODE_HDR", "val", "isHdrSdrRatioAvailable", "val", "CONTROL_SCENE_MODE_HDR", "val", "CONTROL_SCENE_MODE_NIGHT", "val", "CONTROL_SCENE_MODE_NIGHT_PORTRAIT", "val", "REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES", "val", "MODE_NIGHT_AUTO", "val", "nightMode", "val", "ExtensionMode", "val", "setExtensionMode", "val", "getExtensionMode", "val", "OUTPUT_FORMAT_JPEG_ULTRA_HDR", "val", "BUFFER_FORMAT_JPEG_ULTRA_HDR", "val", "isJpegUltraHdrSupported", "val", "CAPTURE_MODE_ZERO_SHUTTER_LAG", "val", "OnImageCapturedCallback", "val", "OnImageSavedCallback", "val", "ImageProxy", "val", "OutputFileOptions", "val", "val", "val", "val", "val", "extension", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: ImageCapture = x; val a1: Preview = x; val a2: CameraSelector = x; val a3: ProcessCameraProvider = x; val a4: ColorSpace = x; val a5: isHdr = x; val a6: isWideColorGamut = x; val a7: getColorMode = x; val a8: NightMode = x; val a9: CameraManager = x; val a10: CameraCharacteristics = x; val a11: ImageAnalysis = x; val a12: VideoCapture = x; val a13: HdrCapabilities = x; val a14: HDR_TYPE_HDR10 = x; val a15: getSupportedHdrTypes = x; val a16: MODE_NIGHT_YES = x; val a17: setDefaultNightMode = x; val a18: ExtensionsManager = x; val a19: ExtensionManager = x; val a20: CameraExtensionCharacteristics = x; val a21: EXTENSION_NIGHT = x; val a22: EXTENSION_BOKEH = x; val a23: EXTENSION_HDR = x; val a24: EXTENSION_FACE_RETOUCH = x; val a25: EXTENSION_AUTO = x; val a26: EXTENSION_NONE = x; val a27: EXTENSION_MODE_NONE = x; val a28: EXTENSION_MODE_AUTO = x; val a29: EXTENSION_MODE_BOKEH = x; val a30: EXTENSION_MODE_HDR = x; val a31: EXTENSION_MODE_NIGHT = x; val a32: EXTENSION_MODE_FACE_RETOUCH = x; val a33: isExtensionAvailable = x; val a34: getExtensionStrengthRange = x; val a35: setExtensionStrength = x; val a36: getSupportedExtensions = x; val a37: getExtensionEnabledCameraSelector = x; val a38: getEstimatedCaptureLatencyRange = x; val a39: bindToLifecycle = x; val a40: takePicture = x; val a41: UltraHdr = x; val a42: Gainmap = x; val a43: getGainmap = x; val a44: setGainmap = x; val a45: hasGainmap = x; val a46: isUltraHdr = x; val a47: setUltraHdr = x; val a48: getGainmapContents = x; val a49: setGainmapContents = x; val a50: getRatioMin = x; val a51: getRatioMax = x; val a52: getGamma = x; val a53: getEpsilonSdr = x; val a54: getEpsilonHdr = x; val a55: getDisplayRatioForFullHdr = x; val a56: getMinDisplayRatioForHdrTransition = x; val a57: DynamicRange = x; val a58: DynamicRangeProfiles = x; val a59: DYNAMIC_RANGE_SDR = x; val a60: DYNAMIC_RANGE_HDR10 = x; val a61: DYNAMIC_RANGE_HLG10 = x; val a62: DYNAMIC_RANGE_HDR10_PLUS = x; val a63: DYNAMIC_RANGE_UNSPECIFIED = x; val a64: getSupportedDynamicRangeProfiles = x; val a65: setDynamicRangeProfile = x; val a66: getDynamicRangeProfile = x; val a67: setDynamicRange = x; val a68: getDynamicRange = x; val a69: ENCODING_SDR = x; val a70: ENCODING_HLG = x; val a71: ENCODING_HDR10 = x; val a72: ENCODING_HDR10_PLUS = x; val a73: ENCODING_DOLBY_VISION = x; val a74: BIT_DEPTH_8_BIT = x; val a75: BIT_DEPTH_10_BIT = x; val a76: BIT_DEPTH_UNSPECIFIED = x; val a77: HLG_10_BIT = x; val a78: HDR10_10_BIT = x; val a79: HDR10_PLUS_10_BIT = x; val a80: DOLBY_VISION_10_BIT = x; val a81: DOLBY_VISION_8_BIT = x; val a82: getEncoding = x; val a83: getBitDepth = x; val a84: COLOR_MODE_DEFAULT = x; val a85: COLOR_MODE_WIDE_COLOR_GAMUT = x; val a86: COLOR_MODE_HDR = x; val a87: isHdrSdrRatioAvailable = x; val a88: CONTROL_SCENE_MODE_HDR = x; val a89: CONTROL_SCENE_MODE_NIGHT = x; val a90: CONTROL_SCENE_MODE_NIGHT_PORTRAIT = x; val a91: REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES = x; val a92: MODE_NIGHT_AUTO = x; val a93: nightMode = x; val a94: ExtensionMode = x; val a95: setExtensionMode = x; val a96: getExtensionMode = x; val a97: OUTPUT_FORMAT_JPEG_ULTRA_HDR = x; val a98: BUFFER_FORMAT_JPEG_ULTRA_HDR = x; val a99: isJpegUltraHdrSupported = x; val a100: CAPTURE_MODE_ZERO_SHUTTER_LAG = x; val a101: OnImageCapturedCallback = x; val a102: OnImageSavedCallback = x; val a103: ImageProxy = x; val a104: OutputFileOptions = x; val a105: camera = x; val a106: hdr = x; val a107: night = x; val a108: preview = x; val a109: extension = x; val a110: gainmap = x; val a111: ultraHdr = x; val a112: dynamicRange = x; val a113: colorMode = x; val a114: android = x; val a115: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ImageCapture = x; val a1: Preview = x; val a2: CameraSelector = x; val a3: ProcessCameraProvider = x; val a4: ColorSpace = x; val a5: isHdr = x; val a6: isWideColorGamut = x; val a7: getColorMode = x; val a8: NightMode = x; val a9: CameraManager = x; val a10: CameraCharacteristics = x; val a11: ImageAnalysis = x; val a12: VideoCapture = x; val a13: HdrCapabilities = x; val a14: HDR_TYPE_HDR10 = x; val a15: getSupportedHdrTypes = x; val a16: MODE_NIGHT_YES = x; val a17: setDefaultNightMode = x; val a18: ExtensionsManager = x; val a19: ExtensionManager = x; val a20: CameraExtensionCharacteristics = x; val a21: EXTENSION_NIGHT = x; val a22: EXTENSION_BOKEH = x; val a23: EXTENSION_HDR = x; val a24: EXTENSION_FACE_RETOUCH = x; val a25: EXTENSION_AUTO = x; val a26: EXTENSION_NONE = x; val a27: EXTENSION_MODE_NONE = x; val a28: EXTENSION_MODE_AUTO = x; val a29: EXTENSION_MODE_BOKEH = x; val a30: EXTENSION_MODE_HDR = x; val a31: EXTENSION_MODE_NIGHT = x; val a32: EXTENSION_MODE_FACE_RETOUCH = x; val a33: isExtensionAvailable = x; val a34: getExtensionStrengthRange = x; val a35: setExtensionStrength = x; val a36: getSupportedExtensions = x; val a37: getExtensionEnabledCameraSelector = x; val a38: getEstimatedCaptureLatencyRange = x; val a39: bindToLifecycle = x; val a40: takePicture = x; val a41: UltraHdr = x; val a42: Gainmap = x; val a43: getGainmap = x; val a44: setGainmap = x; val a45: hasGainmap = x; val a46: isUltraHdr = x; val a47: setUltraHdr = x; val a48: getGainmapContents = x; val a49: setGainmapContents = x; val a50: getRatioMin = x; val a51: getRatioMax = x; val a52: getGamma = x; val a53: getEpsilonSdr = x; val a54: getEpsilonHdr = x; val a55: getDisplayRatioForFullHdr = x; val a56: getMinDisplayRatioForHdrTransition = x; val a57: DynamicRange = x; val a58: DynamicRangeProfiles = x; val a59: DYNAMIC_RANGE_SDR = x; val a60: DYNAMIC_RANGE_HDR10 = x; val a61: DYNAMIC_RANGE_HLG10 = x; val a62: DYNAMIC_RANGE_HDR10_PLUS = x; val a63: DYNAMIC_RANGE_UNSPECIFIED = x; val a64: getSupportedDynamicRangeProfiles = x; val a65: setDynamicRangeProfile = x; val a66: getDynamicRangeProfile = x; val a67: setDynamicRange = x; val a68: getDynamicRange = x; val a69: ENCODING_SDR = x; val a70: ENCODING_HLG = x; val a71: ENCODING_HDR10 = x; val a72: ENCODING_HDR10_PLUS = x; val a73: ENCODING_DOLBY_VISION = x; val a74: BIT_DEPTH_8_BIT = x; val a75: BIT_DEPTH_10_BIT = x; val a76: BIT_DEPTH_UNSPECIFIED = x; val a77: HLG_10_BIT = x; val a78: HDR10_10_BIT = x; val a79: HDR10_PLUS_10_BIT = x; val a80: DOLBY_VISION_10_BIT = x; val a81: DOLBY_VISION_8_BIT = x; val a82: getEncoding = x; val a83: getBitDepth = x; val a84: COLOR_MODE_DEFAULT = x; val a85: COLOR_MODE_WIDE_COLOR_GAMUT = x; val a86: COLOR_MODE_HDR = x; val a87: isHdrSdrRatioAvailable = x; val a88: CONTROL_SCENE_MODE_HDR = x; val a89: CONTROL_SCENE_MODE_NIGHT = x; val a90: CONTROL_SCENE_MODE_NIGHT_PORTRAIT = x; val a91: REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES = x; val a92: MODE_NIGHT_AUTO = x; val a93: nightMode = x; val a94: ExtensionMode = x; val a95: setExtensionMode = x; val a96: getExtensionMode = x; val a97: OUTPUT_FORMAT_JPEG_ULTRA_HDR = x; val a98: BUFFER_FORMAT_JPEG_ULTRA_HDR = x; val a99: isJpegUltraHdrSupported = x; val a100: CAPTURE_MODE_ZERO_SHUTTER_LAG = x; val a101: OnImageCapturedCallback = x; val a102: OnImageSavedCallback = x; val a103: ImageProxy = x; val a104: OutputFileOptions = x; val a105: camera = x; val a106: hdr = x; val a107: night = x; val a108: preview = x; val a109: extension = x; val a110: gainmap = x; val a111: ultraHdr = x; val a112: dynamicRange = x; val a113: colorMode = x; val a114: android = x; val a115: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "extension", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: camera = x; val a1: hdr = x; val a2: night = x; val a3: preview = x; val a4: extension = x; val a5: gainmap = x; val a6: ultraHdr = x; val a7: dynamicRange = x; val a8: colorMode = x; val a9: HDR10 = x; val a10: HLG10 = x; val a11: ExtensionSessionConfig = x; val a12: CameraExtensionSession = x; val a13: getExtensionSessionConfig = x; val a14: EXTENSION_STRENGTH = x; val a15: CONTROL_EXTENSION_STRENGTH = x; val a16: setUltraHdrMode = x; val a17: isNightModeSupported = x; val a18: nightPortrait = x; val a19: bokeh = x; val a20: faceRetouch = x; val a21: extensionStrength = x; val a22: dynamicRangeProfile = x; val a23: android = x; val a24: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: camera = x; val a1: hdr = x; val a2: night = x; val a3: preview = x; val a4: extension = x; val a5: gainmap = x; val a6: ultraHdr = x; val a7: dynamicRange = x; val a8: colorMode = x; val a9: HDR10 = x; val a10: HLG10 = x; val a11: ExtensionSessionConfig = x; val a12: CameraExtensionSession = x; val a13: getExtensionSessionConfig = x; val a14: EXTENSION_STRENGTH = x; val a15: CONTROL_EXTENSION_STRENGTH = x; val a16: setUltraHdrMode = x; val a17: isNightModeSupported = x; val a18: nightPortrait = x; val a19: bokeh = x; val a20: faceRetouch = x; val a21: extensionStrength = x; val a22: dynamicRangeProfile = x; val a23: android = x; val a24: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("ImageCapture", "null", "Preview", "null", "CameraSelector", "null", "ProcessCameraProvider", "null", "ColorSpace", "null", "isHdr", "null", "isWideColorGamut", "null", "getColorMode", "null", "NightMode", "null", "CameraManager", "null", "CameraCharacteristics", "null", "ImageAnalysis", "null", "VideoCapture", "null", "HdrCapabilities", "null", "HDR_TYPE_HDR10", "null", "getSupportedHdrTypes", "null", "MODE_NIGHT_YES", "null", "setDefaultNightMode", "null", "ExtensionsManager", "null", "ExtensionManager", "null", "CameraExtensionCharacteristics", "null", "EXTENSION_NIGHT", "null", "EXTENSION_BOKEH", "null", "EXTENSION_HDR", "null", "EXTENSION_FACE_RETOUCH", "null", "EXTENSION_AUTO", "null", "EXTENSION_NONE", "null", "EXTENSION_MODE_NONE", "null", "EXTENSION_MODE_AUTO", "null", "EXTENSION_MODE_BOKEH", "null", "EXTENSION_MODE_HDR", "null", "EXTENSION_MODE_NIGHT", "null", "EXTENSION_MODE_FACE_RETOUCH", "null", "isExtensionAvailable", "null", "getExtensionStrengthRange", "null", "setExtensionStrength", "null", "getSupportedExtensions", "null", "getExtensionEnabledCameraSelector", "null", "getEstimatedCaptureLatencyRange", "null", "bindToLifecycle", "null", "takePicture", "null", "UltraHdr", "null", "Gainmap", "null", "getGainmap", "null", "setGainmap", "null", "hasGainmap", "null", "isUltraHdr", "null", "setUltraHdr", "null", "getGainmapContents", "null", "setGainmapContents", "null", "getRatioMin", "null", "getRatioMax", "null", "getGamma", "null", "getEpsilonSdr", "null", "getEpsilonHdr", "null", "getDisplayRatioForFullHdr", "null", "getMinDisplayRatioForHdrTransition", "null", "DynamicRange", "null", "DynamicRangeProfiles", "null", "DYNAMIC_RANGE_SDR", "null", "DYNAMIC_RANGE_HDR10", "null", "DYNAMIC_RANGE_HLG10", "null", "DYNAMIC_RANGE_HDR10_PLUS", "null", "DYNAMIC_RANGE_UNSPECIFIED", "null", "getSupportedDynamicRangeProfiles", "null", "setDynamicRangeProfile", "null", "getDynamicRangeProfile", "null", "setDynamicRange", "null", "getDynamicRange", "null", "ENCODING_SDR", "null", "ENCODING_HLG", "null", "ENCODING_HDR10", "null", "ENCODING_HDR10_PLUS", "null", "ENCODING_DOLBY_VISION", "null", "BIT_DEPTH_8_BIT", "null", "BIT_DEPTH_10_BIT", "null", "BIT_DEPTH_UNSPECIFIED", "null", "HLG_10_BIT", "null", "HDR10_10_BIT", "null", "HDR10_PLUS_10_BIT", "null", "DOLBY_VISION_10_BIT", "null", "DOLBY_VISION_8_BIT", "null", "getEncoding", "null", "getBitDepth", "null", "COLOR_MODE_DEFAULT", "null", "COLOR_MODE_WIDE_COLOR_GAMUT", "null", "COLOR_MODE_HDR", "null", "isHdrSdrRatioAvailable", "null", "CONTROL_SCENE_MODE_HDR", "null", "CONTROL_SCENE_MODE_NIGHT", "null", "CONTROL_SCENE_MODE_NIGHT_PORTRAIT", "null", "REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES", "null", "MODE_NIGHT_AUTO", "null", "nightMode", "null", "ExtensionMode", "null", "setExtensionMode", "null", "getExtensionMode", "null", "OUTPUT_FORMAT_JPEG_ULTRA_HDR", "null", "BUFFER_FORMAT_JPEG_ULTRA_HDR", "null", "isJpegUltraHdrSupported", "null", "CAPTURE_MODE_ZERO_SHUTTER_LAG", "null", "OnImageCapturedCallback", "null", "OnImageSavedCallback", "null", "ImageProxy", "null", "OutputFileOptions", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("ImageCapture a0 = null; Preview a1 = null; CameraSelector a2 = null; ProcessCameraProvider a3 = null; ColorSpace a4 = null; isHdr a5 = null; isWideColorGamut a6 = null; getColorMode a7 = null; NightMode a8 = null; CameraManager a9 = null; CameraCharacteristics a10 = null; ImageAnalysis a11 = null; VideoCapture a12 = null; HdrCapabilities a13 = null; HDR_TYPE_HDR10 a14 = null; getSupportedHdrTypes a15 = null; MODE_NIGHT_YES a16 = null; setDefaultNightMode a17 = null; ExtensionsManager a18 = null; ExtensionManager a19 = null; CameraExtensionCharacteristics a20 = null; EXTENSION_NIGHT a21 = null; EXTENSION_BOKEH a22 = null; EXTENSION_HDR a23 = null; EXTENSION_FACE_RETOUCH a24 = null; EXTENSION_AUTO a25 = null; EXTENSION_NONE a26 = null; EXTENSION_MODE_NONE a27 = null; EXTENSION_MODE_AUTO a28 = null; EXTENSION_MODE_BOKEH a29 = null; EXTENSION_MODE_HDR a30 = null; EXTENSION_MODE_NIGHT a31 = null; EXTENSION_MODE_FACE_RETOUCH a32 = null; isExtensionAvailable a33 = null; getExtensionStrengthRange a34 = null; setExtensionStrength a35 = null; getSupportedExtensions a36 = null; getExtensionEnabledCameraSelector a37 = null; getEstimatedCaptureLatencyRange a38 = null; bindToLifecycle a39 = null; takePicture a40 = null; UltraHdr a41 = null; Gainmap a42 = null; getGainmap a43 = null; setGainmap a44 = null; hasGainmap a45 = null; isUltraHdr a46 = null; setUltraHdr a47 = null; getGainmapContents a48 = null; setGainmapContents a49 = null; getRatioMin a50 = null; getRatioMax a51 = null; getGamma a52 = null; getEpsilonSdr a53 = null; getEpsilonHdr a54 = null; getDisplayRatioForFullHdr a55 = null; getMinDisplayRatioForHdrTransition a56 = null; DynamicRange a57 = null; DynamicRangeProfiles a58 = null; DYNAMIC_RANGE_SDR a59 = null; DYNAMIC_RANGE_HDR10 a60 = null; DYNAMIC_RANGE_HLG10 a61 = null; DYNAMIC_RANGE_HDR10_PLUS a62 = null; DYNAMIC_RANGE_UNSPECIFIED a63 = null; getSupportedDynamicRangeProfiles a64 = null; setDynamicRangeProfile a65 = null; getDynamicRangeProfile a66 = null; setDynamicRange a67 = null; getDynamicRange a68 = null; ENCODING_SDR a69 = null; ENCODING_HLG a70 = null; ENCODING_HDR10 a71 = null; ENCODING_HDR10_PLUS a72 = null; ENCODING_DOLBY_VISION a73 = null; BIT_DEPTH_8_BIT a74 = null; BIT_DEPTH_10_BIT a75 = null; BIT_DEPTH_UNSPECIFIED a76 = null; HLG_10_BIT a77 = null; HDR10_10_BIT a78 = null; HDR10_PLUS_10_BIT a79 = null; DOLBY_VISION_10_BIT a80 = null; DOLBY_VISION_8_BIT a81 = null; getEncoding a82 = null; getBitDepth a83 = null; COLOR_MODE_DEFAULT a84 = null; COLOR_MODE_WIDE_COLOR_GAMUT a85 = null; COLOR_MODE_HDR a86 = null; isHdrSdrRatioAvailable a87 = null; CONTROL_SCENE_MODE_HDR a88 = null; CONTROL_SCENE_MODE_NIGHT a89 = null; CONTROL_SCENE_MODE_NIGHT_PORTRAIT a90 = null; REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES a91 = null; MODE_NIGHT_AUTO a92 = null; nightMode a93 = null; ExtensionMode a94 = null; setExtensionMode a95 = null; getExtensionMode a96 = null; OUTPUT_FORMAT_JPEG_ULTRA_HDR a97 = null; BUFFER_FORMAT_JPEG_ULTRA_HDR a98 = null; isJpegUltraHdrSupported a99 = null; CAPTURE_MODE_ZERO_SHUTTER_LAG a100 = null; OnImageCapturedCallback a101 = null; OnImageSavedCallback a102 = null; ImageProxy a103 = null; OutputFileOptions a104 = null; camera a105 = null; hdr a106 = null; night a107 = null; preview a108 = null; extension a109 = null; gainmap a110 = null; ultraHdr a111 = null; dynamicRange a112 = null; colorMode a113 = null; android a114 = null; androidx a115 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("ImageCapture a0 = null; Preview a1 = null; CameraSelector a2 = null; ProcessCameraProvider a3 = null; ColorSpace a4 = null; isHdr a5 = null; isWideColorGamut a6 = null; getColorMode a7 = null; NightMode a8 = null; CameraManager a9 = null; CameraCharacteristics a10 = null; ImageAnalysis a11 = null; VideoCapture a12 = null; HdrCapabilities a13 = null; HDR_TYPE_HDR10 a14 = null; getSupportedHdrTypes a15 = null; MODE_NIGHT_YES a16 = null; setDefaultNightMode a17 = null; ExtensionsManager a18 = null; ExtensionManager a19 = null; CameraExtensionCharacteristics a20 = null; EXTENSION_NIGHT a21 = null; EXTENSION_BOKEH a22 = null; EXTENSION_HDR a23 = null; EXTENSION_FACE_RETOUCH a24 = null; EXTENSION_AUTO a25 = null; EXTENSION_NONE a26 = null; EXTENSION_MODE_NONE a27 = null; EXTENSION_MODE_AUTO a28 = null; EXTENSION_MODE_BOKEH a29 = null; EXTENSION_MODE_HDR a30 = null; EXTENSION_MODE_NIGHT a31 = null; EXTENSION_MODE_FACE_RETOUCH a32 = null; isExtensionAvailable a33 = null; getExtensionStrengthRange a34 = null; setExtensionStrength a35 = null; getSupportedExtensions a36 = null; getExtensionEnabledCameraSelector a37 = null; getEstimatedCaptureLatencyRange a38 = null; bindToLifecycle a39 = null; takePicture a40 = null; UltraHdr a41 = null; Gainmap a42 = null; getGainmap a43 = null; setGainmap a44 = null; hasGainmap a45 = null; isUltraHdr a46 = null; setUltraHdr a47 = null; getGainmapContents a48 = null; setGainmapContents a49 = null; getRatioMin a50 = null; getRatioMax a51 = null; getGamma a52 = null; getEpsilonSdr a53 = null; getEpsilonHdr a54 = null; getDisplayRatioForFullHdr a55 = null; getMinDisplayRatioForHdrTransition a56 = null; DynamicRange a57 = null; DynamicRangeProfiles a58 = null; DYNAMIC_RANGE_SDR a59 = null; DYNAMIC_RANGE_HDR10 a60 = null; DYNAMIC_RANGE_HLG10 a61 = null; DYNAMIC_RANGE_HDR10_PLUS a62 = null; DYNAMIC_RANGE_UNSPECIFIED a63 = null; getSupportedDynamicRangeProfiles a64 = null; setDynamicRangeProfile a65 = null; getDynamicRangeProfile a66 = null; setDynamicRange a67 = null; getDynamicRange a68 = null; ENCODING_SDR a69 = null; ENCODING_HLG a70 = null; ENCODING_HDR10 a71 = null; ENCODING_HDR10_PLUS a72 = null; ENCODING_DOLBY_VISION a73 = null; BIT_DEPTH_8_BIT a74 = null; BIT_DEPTH_10_BIT a75 = null; BIT_DEPTH_UNSPECIFIED a76 = null; HLG_10_BIT a77 = null; HDR10_10_BIT a78 = null; HDR10_PLUS_10_BIT a79 = null; DOLBY_VISION_10_BIT a80 = null; DOLBY_VISION_8_BIT a81 = null; getEncoding a82 = null; getBitDepth a83 = null; COLOR_MODE_DEFAULT a84 = null; COLOR_MODE_WIDE_COLOR_GAMUT a85 = null; COLOR_MODE_HDR a86 = null; isHdrSdrRatioAvailable a87 = null; CONTROL_SCENE_MODE_HDR a88 = null; CONTROL_SCENE_MODE_NIGHT a89 = null; CONTROL_SCENE_MODE_NIGHT_PORTRAIT a90 = null; REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES a91 = null; MODE_NIGHT_AUTO a92 = null; nightMode a93 = null; ExtensionMode a94 = null; setExtensionMode a95 = null; getExtensionMode a96 = null; OUTPUT_FORMAT_JPEG_ULTRA_HDR a97 = null; BUFFER_FORMAT_JPEG_ULTRA_HDR a98 = null; isJpegUltraHdrSupported a99 = null; CAPTURE_MODE_ZERO_SHUTTER_LAG a100 = null; OnImageCapturedCallback a101 = null; OnImageSavedCallback a102 = null; ImageProxy a103 = null; OutputFileOptions a104 = null; camera a105 = null; hdr a106 = null; night a107 = null; preview a108 = null; extension a109 = null; gainmap a110 = null; ultraHdr a111 = null; dynamicRange a112 = null; colorMode a113 = null; android a114 = null; androidx a115 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("camera a0 = null; hdr a1 = null; night a2 = null; preview a3 = null; extension a4 = null; gainmap a5 = null; ultraHdr a6 = null; dynamicRange a7 = null; colorMode a8 = null; HDR10 a9 = null; HLG10 a10 = null; ExtensionSessionConfig a11 = null; CameraExtensionSession a12 = null; getExtensionSessionConfig a13 = null; EXTENSION_STRENGTH a14 = null; CONTROL_EXTENSION_STRENGTH a15 = null; setUltraHdrMode a16 = null; isNightModeSupported a17 = null; nightPortrait a18 = null; bokeh a19 = null; faceRetouch a20 = null; extensionStrength a21 = null; dynamicRangeProfile a22 = null; android a23 = null; androidx a24 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("camera a0 = null; hdr a1 = null; night a2 = null; preview a3 = null; extension a4 = null; gainmap a5 = null; ultraHdr a6 = null; dynamicRange a7 = null; colorMode a8 = null; HDR10 a9 = null; HLG10 a10 = null; ExtensionSessionConfig a11 = null; CameraExtensionSession a12 = null; getExtensionSessionConfig a13 = null; EXTENSION_STRENGTH a14 = null; CONTROL_EXTENSION_STRENGTH a15 = null; setUltraHdrMode a16 = null; isNightModeSupported a17 = null; nightPortrait a18 = null; bokeh a19 = null; faceRetouch a20 = null; extensionStrength a21 = null; dynamicRangeProfile a22 = null; android a23 = null; androidx a24 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "ImageCapture", "null", "val", "Preview", "null", "val", "CameraSelector", "null", "val", "ProcessCameraProvider", "null", "val", "ColorSpace", "null", "val", "isHdr", "null", "val", "isWideColorGamut", "null", "val", "getColorMode", "null", "val", "NightMode", "null", "val", "CameraManager", "null", "val", "CameraCharacteristics", "null", "val", "ImageAnalysis", "null", "val", "VideoCapture", "null", "val", "HdrCapabilities", "null", "val", "HDR_TYPE_HDR10", "null", "val", "getSupportedHdrTypes", "null", "val", "MODE_NIGHT_YES", "null", "val", "setDefaultNightMode", "null", "val", "ExtensionsManager", "null", "val", "ExtensionManager", "null", "val", "CameraExtensionCharacteristics", "null", "val", "EXTENSION_NIGHT", "null", "val", "EXTENSION_BOKEH", "null", "val", "EXTENSION_HDR", "null", "val", "EXTENSION_FACE_RETOUCH", "null", "val", "EXTENSION_AUTO", "null", "val", "EXTENSION_NONE", "null", "val", "EXTENSION_MODE_NONE", "null", "val", "EXTENSION_MODE_AUTO", "null", "val", "EXTENSION_MODE_BOKEH", "null", "val", "EXTENSION_MODE_HDR", "null", "val", "EXTENSION_MODE_NIGHT", "null", "val", "EXTENSION_MODE_FACE_RETOUCH", "null", "val", "isExtensionAvailable", "null", "val", "getExtensionStrengthRange", "null", "val", "setExtensionStrength", "null", "val", "getSupportedExtensions", "null", "val", "getExtensionEnabledCameraSelector", "null", "val", "getEstimatedCaptureLatencyRange", "null", "val", "bindToLifecycle", "null", "val", "takePicture", "null", "val", "UltraHdr", "null", "val", "Gainmap", "null", "val", "getGainmap", "null", "val", "setGainmap", "null", "val", "hasGainmap", "null", "val", "isUltraHdr", "null", "val", "setUltraHdr", "null", "val", "getGainmapContents", "null", "val", "setGainmapContents", "null", "val", "getRatioMin", "null", "val", "getRatioMax", "null", "val", "getGamma", "null", "val", "getEpsilonSdr", "null", "val", "getEpsilonHdr", "null", "val", "getDisplayRatioForFullHdr", "null", "val", "getMinDisplayRatioForHdrTransition", "null", "val", "DynamicRange", "null", "val", "DynamicRangeProfiles", "null", "val", "DYNAMIC_RANGE_SDR", "null", "val", "DYNAMIC_RANGE_HDR10", "null", "val", "DYNAMIC_RANGE_HLG10", "null", "val", "DYNAMIC_RANGE_HDR10_PLUS", "null", "val", "DYNAMIC_RANGE_UNSPECIFIED", "null", "val", "getSupportedDynamicRangeProfiles", "null", "val", "setDynamicRangeProfile", "null", "val", "getDynamicRangeProfile", "null", "val", "setDynamicRange", "null", "val", "getDynamicRange", "null", "val", "ENCODING_SDR", "null", "val", "ENCODING_HLG", "null", "val", "ENCODING_HDR10", "null", "val", "ENCODING_HDR10_PLUS", "null", "val", "ENCODING_DOLBY_VISION", "null", "val", "BIT_DEPTH_8_BIT", "null", "val", "BIT_DEPTH_10_BIT", "null", "val", "BIT_DEPTH_UNSPECIFIED", "null", "val", "HLG_10_BIT", "null", "val", "HDR10_10_BIT", "null", "val", "HDR10_PLUS_10_BIT", "null", "val", "DOLBY_VISION_10_BIT", "null", "val", "DOLBY_VISION_8_BIT", "null", "val", "getEncoding", "null", "val", "getBitDepth", "null", "val", "COLOR_MODE_DEFAULT", "null", "val", "COLOR_MODE_WIDE_COLOR_GAMUT", "null", "val", "COLOR_MODE_HDR", "null", "val", "isHdrSdrRatioAvailable", "null", "val", "CONTROL_SCENE_MODE_HDR", "null", "val", "CONTROL_SCENE_MODE_NIGHT", "null", "val", "CONTROL_SCENE_MODE_NIGHT_PORTRAIT", "null", "val", "REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES", "null", "val", "MODE_NIGHT_AUTO", "null", "val", "nightMode", "null", "val", "ExtensionMode", "null", "val", "setExtensionMode", "null", "val", "getExtensionMode", "null", "val", "OUTPUT_FORMAT_JPEG_ULTRA_HDR", "null", "val", "BUFFER_FORMAT_JPEG_ULTRA_HDR", "null", "val", "isJpegUltraHdrSupported", "null", "val", "CAPTURE_MODE_ZERO_SHUTTER_LAG", "null", "val", "OnImageCapturedCallback", "null", "val", "OnImageSavedCallback", "null", "val", "ImageProxy", "null", "val", "OutputFileOptions", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: ImageCapture = null; val a1: Preview = null; val a2: CameraSelector = null; val a3: ProcessCameraProvider = null; val a4: ColorSpace = null; val a5: isHdr = null; val a6: isWideColorGamut = null; val a7: getColorMode = null; val a8: NightMode = null; val a9: CameraManager = null; val a10: CameraCharacteristics = null; val a11: ImageAnalysis = null; val a12: VideoCapture = null; val a13: HdrCapabilities = null; val a14: HDR_TYPE_HDR10 = null; val a15: getSupportedHdrTypes = null; val a16: MODE_NIGHT_YES = null; val a17: setDefaultNightMode = null; val a18: ExtensionsManager = null; val a19: ExtensionManager = null; val a20: CameraExtensionCharacteristics = null; val a21: EXTENSION_NIGHT = null; val a22: EXTENSION_BOKEH = null; val a23: EXTENSION_HDR = null; val a24: EXTENSION_FACE_RETOUCH = null; val a25: EXTENSION_AUTO = null; val a26: EXTENSION_NONE = null; val a27: EXTENSION_MODE_NONE = null; val a28: EXTENSION_MODE_AUTO = null; val a29: EXTENSION_MODE_BOKEH = null; val a30: EXTENSION_MODE_HDR = null; val a31: EXTENSION_MODE_NIGHT = null; val a32: EXTENSION_MODE_FACE_RETOUCH = null; val a33: isExtensionAvailable = null; val a34: getExtensionStrengthRange = null; val a35: setExtensionStrength = null; val a36: getSupportedExtensions = null; val a37: getExtensionEnabledCameraSelector = null; val a38: getEstimatedCaptureLatencyRange = null; val a39: bindToLifecycle = null; val a40: takePicture = null; val a41: UltraHdr = null; val a42: Gainmap = null; val a43: getGainmap = null; val a44: setGainmap = null; val a45: hasGainmap = null; val a46: isUltraHdr = null; val a47: setUltraHdr = null; val a48: getGainmapContents = null; val a49: setGainmapContents = null; val a50: getRatioMin = null; val a51: getRatioMax = null; val a52: getGamma = null; val a53: getEpsilonSdr = null; val a54: getEpsilonHdr = null; val a55: getDisplayRatioForFullHdr = null; val a56: getMinDisplayRatioForHdrTransition = null; val a57: DynamicRange = null; val a58: DynamicRangeProfiles = null; val a59: DYNAMIC_RANGE_SDR = null; val a60: DYNAMIC_RANGE_HDR10 = null; val a61: DYNAMIC_RANGE_HLG10 = null; val a62: DYNAMIC_RANGE_HDR10_PLUS = null; val a63: DYNAMIC_RANGE_UNSPECIFIED = null; val a64: getSupportedDynamicRangeProfiles = null; val a65: setDynamicRangeProfile = null; val a66: getDynamicRangeProfile = null; val a67: setDynamicRange = null; val a68: getDynamicRange = null; val a69: ENCODING_SDR = null; val a70: ENCODING_HLG = null; val a71: ENCODING_HDR10 = null; val a72: ENCODING_HDR10_PLUS = null; val a73: ENCODING_DOLBY_VISION = null; val a74: BIT_DEPTH_8_BIT = null; val a75: BIT_DEPTH_10_BIT = null; val a76: BIT_DEPTH_UNSPECIFIED = null; val a77: HLG_10_BIT = null; val a78: HDR10_10_BIT = null; val a79: HDR10_PLUS_10_BIT = null; val a80: DOLBY_VISION_10_BIT = null; val a81: DOLBY_VISION_8_BIT = null; val a82: getEncoding = null; val a83: getBitDepth = null; val a84: COLOR_MODE_DEFAULT = null; val a85: COLOR_MODE_WIDE_COLOR_GAMUT = null; val a86: COLOR_MODE_HDR = null; val a87: isHdrSdrRatioAvailable = null; val a88: CONTROL_SCENE_MODE_HDR = null; val a89: CONTROL_SCENE_MODE_NIGHT = null; val a90: CONTROL_SCENE_MODE_NIGHT_PORTRAIT = null; val a91: REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES = null; val a92: MODE_NIGHT_AUTO = null; val a93: nightMode = null; val a94: ExtensionMode = null; val a95: setExtensionMode = null; val a96: getExtensionMode = null; val a97: OUTPUT_FORMAT_JPEG_ULTRA_HDR = null; val a98: BUFFER_FORMAT_JPEG_ULTRA_HDR = null; val a99: isJpegUltraHdrSupported = null; val a100: CAPTURE_MODE_ZERO_SHUTTER_LAG = null; val a101: OnImageCapturedCallback = null; val a102: OnImageSavedCallback = null; val a103: ImageProxy = null; val a104: OutputFileOptions = null; val a105: camera = null; val a106: hdr = null; val a107: night = null; val a108: preview = null; val a109: extension = null; val a110: gainmap = null; val a111: ultraHdr = null; val a112: dynamicRange = null; val a113: colorMode = null; val a114: android = null; val a115: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ImageCapture = null; val a1: Preview = null; val a2: CameraSelector = null; val a3: ProcessCameraProvider = null; val a4: ColorSpace = null; val a5: isHdr = null; val a6: isWideColorGamut = null; val a7: getColorMode = null; val a8: NightMode = null; val a9: CameraManager = null; val a10: CameraCharacteristics = null; val a11: ImageAnalysis = null; val a12: VideoCapture = null; val a13: HdrCapabilities = null; val a14: HDR_TYPE_HDR10 = null; val a15: getSupportedHdrTypes = null; val a16: MODE_NIGHT_YES = null; val a17: setDefaultNightMode = null; val a18: ExtensionsManager = null; val a19: ExtensionManager = null; val a20: CameraExtensionCharacteristics = null; val a21: EXTENSION_NIGHT = null; val a22: EXTENSION_BOKEH = null; val a23: EXTENSION_HDR = null; val a24: EXTENSION_FACE_RETOUCH = null; val a25: EXTENSION_AUTO = null; val a26: EXTENSION_NONE = null; val a27: EXTENSION_MODE_NONE = null; val a28: EXTENSION_MODE_AUTO = null; val a29: EXTENSION_MODE_BOKEH = null; val a30: EXTENSION_MODE_HDR = null; val a31: EXTENSION_MODE_NIGHT = null; val a32: EXTENSION_MODE_FACE_RETOUCH = null; val a33: isExtensionAvailable = null; val a34: getExtensionStrengthRange = null; val a35: setExtensionStrength = null; val a36: getSupportedExtensions = null; val a37: getExtensionEnabledCameraSelector = null; val a38: getEstimatedCaptureLatencyRange = null; val a39: bindToLifecycle = null; val a40: takePicture = null; val a41: UltraHdr = null; val a42: Gainmap = null; val a43: getGainmap = null; val a44: setGainmap = null; val a45: hasGainmap = null; val a46: isUltraHdr = null; val a47: setUltraHdr = null; val a48: getGainmapContents = null; val a49: setGainmapContents = null; val a50: getRatioMin = null; val a51: getRatioMax = null; val a52: getGamma = null; val a53: getEpsilonSdr = null; val a54: getEpsilonHdr = null; val a55: getDisplayRatioForFullHdr = null; val a56: getMinDisplayRatioForHdrTransition = null; val a57: DynamicRange = null; val a58: DynamicRangeProfiles = null; val a59: DYNAMIC_RANGE_SDR = null; val a60: DYNAMIC_RANGE_HDR10 = null; val a61: DYNAMIC_RANGE_HLG10 = null; val a62: DYNAMIC_RANGE_HDR10_PLUS = null; val a63: DYNAMIC_RANGE_UNSPECIFIED = null; val a64: getSupportedDynamicRangeProfiles = null; val a65: setDynamicRangeProfile = null; val a66: getDynamicRangeProfile = null; val a67: setDynamicRange = null; val a68: getDynamicRange = null; val a69: ENCODING_SDR = null; val a70: ENCODING_HLG = null; val a71: ENCODING_HDR10 = null; val a72: ENCODING_HDR10_PLUS = null; val a73: ENCODING_DOLBY_VISION = null; val a74: BIT_DEPTH_8_BIT = null; val a75: BIT_DEPTH_10_BIT = null; val a76: BIT_DEPTH_UNSPECIFIED = null; val a77: HLG_10_BIT = null; val a78: HDR10_10_BIT = null; val a79: HDR10_PLUS_10_BIT = null; val a80: DOLBY_VISION_10_BIT = null; val a81: DOLBY_VISION_8_BIT = null; val a82: getEncoding = null; val a83: getBitDepth = null; val a84: COLOR_MODE_DEFAULT = null; val a85: COLOR_MODE_WIDE_COLOR_GAMUT = null; val a86: COLOR_MODE_HDR = null; val a87: isHdrSdrRatioAvailable = null; val a88: CONTROL_SCENE_MODE_HDR = null; val a89: CONTROL_SCENE_MODE_NIGHT = null; val a90: CONTROL_SCENE_MODE_NIGHT_PORTRAIT = null; val a91: REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES = null; val a92: MODE_NIGHT_AUTO = null; val a93: nightMode = null; val a94: ExtensionMode = null; val a95: setExtensionMode = null; val a96: getExtensionMode = null; val a97: OUTPUT_FORMAT_JPEG_ULTRA_HDR = null; val a98: BUFFER_FORMAT_JPEG_ULTRA_HDR = null; val a99: isJpegUltraHdrSupported = null; val a100: CAPTURE_MODE_ZERO_SHUTTER_LAG = null; val a101: OnImageCapturedCallback = null; val a102: OnImageSavedCallback = null; val a103: ImageProxy = null; val a104: OutputFileOptions = null; val a105: camera = null; val a106: hdr = null; val a107: night = null; val a108: preview = null; val a109: extension = null; val a110: gainmap = null; val a111: ultraHdr = null; val a112: dynamicRange = null; val a113: colorMode = null; val a114: android = null; val a115: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: camera = null; val a1: hdr = null; val a2: night = null; val a3: preview = null; val a4: extension = null; val a5: gainmap = null; val a6: ultraHdr = null; val a7: dynamicRange = null; val a8: colorMode = null; val a9: HDR10 = null; val a10: HLG10 = null; val a11: ExtensionSessionConfig = null; val a12: CameraExtensionSession = null; val a13: getExtensionSessionConfig = null; val a14: EXTENSION_STRENGTH = null; val a15: CONTROL_EXTENSION_STRENGTH = null; val a16: setUltraHdrMode = null; val a17: isNightModeSupported = null; val a18: nightPortrait = null; val a19: bokeh = null; val a20: faceRetouch = null; val a21: extensionStrength = null; val a22: dynamicRangeProfile = null; val a23: android = null; val a24: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: camera = null; val a1: hdr = null; val a2: night = null; val a3: preview = null; val a4: extension = null; val a5: gainmap = null; val a6: ultraHdr = null; val a7: dynamicRange = null; val a8: colorMode = null; val a9: HDR10 = null; val a10: HLG10 = null; val a11: ExtensionSessionConfig = null; val a12: CameraExtensionSession = null; val a13: getExtensionSessionConfig = null; val a14: EXTENSION_STRENGTH = null; val a15: CONTROL_EXTENSION_STRENGTH = null; val a16: setUltraHdrMode = null; val a17: isNightModeSupported = null; val a18: nightPortrait = null; val a19: bokeh = null; val a20: faceRetouch = null; val a21: extensionStrength = null; val a22: dynamicRangeProfile = null; val a23: android = null; val a24: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun cameraext420JsSwiftGroovyObjc() {
        // v0.1.420 camera extension audit: JS ExtensionsManager and UltraHdr stay plain and window dyes as before, Swift ExtensionsManager stays plain, Groovy isExtensionAvailable dyes, ObjC ExtensionsManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = ExtensionsManager; const a1 = UltraHdr; const a2 = window; const a3 = navigator; const a4 = camera; const a5 = hdr; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = ExtensionsManager; const a1 = UltraHdr; const a2 = window; const a3 = navigator; const a4 = camera; const a5 = hdr; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = ExtensionsManager; const a1 = UltraHdr; const a2 = window; const a3 = navigator; const a4 = camera; const a5 = hdr; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = ExtensionsManager; const a1 = UltraHdr; const a2 = window; const a3 = navigator; const a4 = camera; const a5 = hdr; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: ExtensionsManager = x; let a1: UltraHdr = x; let a2: window = x; let a3: navigator = x; let a4: camera = x; let a5: hdr = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: ExtensionsManager = x; let a1: UltraHdr = x; let a2: window = x; let a3: navigator = x; let a4: camera = x; let a5: hdr = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: ExtensionsManager = x; let a1: UltraHdr = x; let a2: window = x; let a3: navigator = x; let a4: camera = x; let a5: hdr = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: ExtensionsManager = x; let a1: UltraHdr = x; let a2: window = x; let a3: navigator = x; let a4: camera = x; let a5: hdr = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: ExtensionsManager = x; var a1: UltraHdr = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: camera = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ExtensionsManager = x; var a1: UltraHdr = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: camera = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: ExtensionsManager = x; var a1: UltraHdr = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: camera = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ExtensionsManager = x; var a1: UltraHdr = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: camera = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("ImageCapture", "null", "Preview", "null", "CameraSelector", "null", "ProcessCameraProvider", "null", "ColorSpace", "null", "isHdr", "null", "isWideColorGamut", "null", "getColorMode", "null", "NightMode", "null", "CameraManager", "null", "CameraCharacteristics", "null", "ImageAnalysis", "null", "VideoCapture", "null", "HdrCapabilities", "null", "HDR_TYPE_HDR10", "null", "getSupportedHdrTypes", "null", "MODE_NIGHT_YES", "null", "setDefaultNightMode", "null", "ExtensionsManager", "null", "ExtensionManager", "null", "CameraExtensionCharacteristics", "null", "EXTENSION_NIGHT", "null", "EXTENSION_BOKEH", "null", "EXTENSION_HDR", "null", "EXTENSION_FACE_RETOUCH", "null", "EXTENSION_AUTO", "null", "EXTENSION_NONE", "null", "EXTENSION_MODE_NONE", "null", "EXTENSION_MODE_AUTO", "null", "EXTENSION_MODE_BOKEH", "null", "EXTENSION_MODE_HDR", "null", "EXTENSION_MODE_NIGHT", "null", "EXTENSION_MODE_FACE_RETOUCH", "null", "isExtensionAvailable", "null", "getExtensionStrengthRange", "null", "setExtensionStrength", "null", "getSupportedExtensions", "null", "getExtensionEnabledCameraSelector", "null", "getEstimatedCaptureLatencyRange", "null", "bindToLifecycle", "null", "takePicture", "null", "UltraHdr", "null", "Gainmap", "null", "getGainmap", "null", "setGainmap", "null", "hasGainmap", "null", "isUltraHdr", "null", "setUltraHdr", "null", "getGainmapContents", "null", "setGainmapContents", "null", "getRatioMin", "null", "getRatioMax", "null", "getGamma", "null", "getEpsilonSdr", "null", "getEpsilonHdr", "null", "getDisplayRatioForFullHdr", "null", "getMinDisplayRatioForHdrTransition", "null", "DynamicRange", "null", "DynamicRangeProfiles", "null", "DYNAMIC_RANGE_SDR", "null", "DYNAMIC_RANGE_HDR10", "null", "DYNAMIC_RANGE_HLG10", "null", "DYNAMIC_RANGE_HDR10_PLUS", "null", "DYNAMIC_RANGE_UNSPECIFIED", "null", "getSupportedDynamicRangeProfiles", "null", "setDynamicRangeProfile", "null", "getDynamicRangeProfile", "null", "setDynamicRange", "null", "getDynamicRange", "null", "ENCODING_SDR", "null", "ENCODING_HLG", "null", "ENCODING_HDR10", "null", "ENCODING_HDR10_PLUS", "null", "ENCODING_DOLBY_VISION", "null", "BIT_DEPTH_8_BIT", "null", "BIT_DEPTH_10_BIT", "null", "BIT_DEPTH_UNSPECIFIED", "null", "HLG_10_BIT", "null", "HDR10_10_BIT", "null", "HDR10_PLUS_10_BIT", "null", "DOLBY_VISION_10_BIT", "null", "DOLBY_VISION_8_BIT", "null", "getEncoding", "null", "getBitDepth", "null", "COLOR_MODE_DEFAULT", "null", "COLOR_MODE_WIDE_COLOR_GAMUT", "null", "COLOR_MODE_HDR", "null", "isHdrSdrRatioAvailable", "null", "CONTROL_SCENE_MODE_HDR", "null", "CONTROL_SCENE_MODE_NIGHT", "null", "CONTROL_SCENE_MODE_NIGHT_PORTRAIT", "null", "REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES", "null", "MODE_NIGHT_AUTO", "null", "nightMode", "null", "ExtensionMode", "null", "setExtensionMode", "null", "getExtensionMode", "null", "OUTPUT_FORMAT_JPEG_ULTRA_HDR", "null", "BUFFER_FORMAT_JPEG_ULTRA_HDR", "null", "isJpegUltraHdrSupported", "null", "CAPTURE_MODE_ZERO_SHUTTER_LAG", "null", "OnImageCapturedCallback", "null", "OnImageSavedCallback", "null", "ImageProxy", "null", "OutputFileOptions", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("ImageCapture a0 = null; Preview a1 = null; CameraSelector a2 = null; ProcessCameraProvider a3 = null; ColorSpace a4 = null; isHdr a5 = null; isWideColorGamut a6 = null; getColorMode a7 = null; NightMode a8 = null; CameraManager a9 = null; CameraCharacteristics a10 = null; ImageAnalysis a11 = null; VideoCapture a12 = null; HdrCapabilities a13 = null; HDR_TYPE_HDR10 a14 = null; getSupportedHdrTypes a15 = null; MODE_NIGHT_YES a16 = null; setDefaultNightMode a17 = null; ExtensionsManager a18 = null; ExtensionManager a19 = null; CameraExtensionCharacteristics a20 = null; EXTENSION_NIGHT a21 = null; EXTENSION_BOKEH a22 = null; EXTENSION_HDR a23 = null; EXTENSION_FACE_RETOUCH a24 = null; EXTENSION_AUTO a25 = null; EXTENSION_NONE a26 = null; EXTENSION_MODE_NONE a27 = null; EXTENSION_MODE_AUTO a28 = null; EXTENSION_MODE_BOKEH a29 = null; EXTENSION_MODE_HDR a30 = null; EXTENSION_MODE_NIGHT a31 = null; EXTENSION_MODE_FACE_RETOUCH a32 = null; isExtensionAvailable a33 = null; getExtensionStrengthRange a34 = null; setExtensionStrength a35 = null; getSupportedExtensions a36 = null; getExtensionEnabledCameraSelector a37 = null; getEstimatedCaptureLatencyRange a38 = null; bindToLifecycle a39 = null; takePicture a40 = null; UltraHdr a41 = null; Gainmap a42 = null; getGainmap a43 = null; setGainmap a44 = null; hasGainmap a45 = null; isUltraHdr a46 = null; setUltraHdr a47 = null; getGainmapContents a48 = null; setGainmapContents a49 = null; getRatioMin a50 = null; getRatioMax a51 = null; getGamma a52 = null; getEpsilonSdr a53 = null; getEpsilonHdr a54 = null; getDisplayRatioForFullHdr a55 = null; getMinDisplayRatioForHdrTransition a56 = null; DynamicRange a57 = null; DynamicRangeProfiles a58 = null; DYNAMIC_RANGE_SDR a59 = null; DYNAMIC_RANGE_HDR10 a60 = null; DYNAMIC_RANGE_HLG10 a61 = null; DYNAMIC_RANGE_HDR10_PLUS a62 = null; DYNAMIC_RANGE_UNSPECIFIED a63 = null; getSupportedDynamicRangeProfiles a64 = null; setDynamicRangeProfile a65 = null; getDynamicRangeProfile a66 = null; setDynamicRange a67 = null; getDynamicRange a68 = null; ENCODING_SDR a69 = null; ENCODING_HLG a70 = null; ENCODING_HDR10 a71 = null; ENCODING_HDR10_PLUS a72 = null; ENCODING_DOLBY_VISION a73 = null; BIT_DEPTH_8_BIT a74 = null; BIT_DEPTH_10_BIT a75 = null; BIT_DEPTH_UNSPECIFIED a76 = null; HLG_10_BIT a77 = null; HDR10_10_BIT a78 = null; HDR10_PLUS_10_BIT a79 = null; DOLBY_VISION_10_BIT a80 = null; DOLBY_VISION_8_BIT a81 = null; getEncoding a82 = null; getBitDepth a83 = null; COLOR_MODE_DEFAULT a84 = null; COLOR_MODE_WIDE_COLOR_GAMUT a85 = null; COLOR_MODE_HDR a86 = null; isHdrSdrRatioAvailable a87 = null; CONTROL_SCENE_MODE_HDR a88 = null; CONTROL_SCENE_MODE_NIGHT a89 = null; CONTROL_SCENE_MODE_NIGHT_PORTRAIT a90 = null; REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES a91 = null; MODE_NIGHT_AUTO a92 = null; nightMode a93 = null; ExtensionMode a94 = null; setExtensionMode a95 = null; getExtensionMode a96 = null; OUTPUT_FORMAT_JPEG_ULTRA_HDR a97 = null; BUFFER_FORMAT_JPEG_ULTRA_HDR a98 = null; isJpegUltraHdrSupported a99 = null; CAPTURE_MODE_ZERO_SHUTTER_LAG a100 = null; OnImageCapturedCallback a101 = null; OnImageSavedCallback a102 = null; ImageProxy a103 = null; OutputFileOptions a104 = null; camera a105 = null; hdr a106 = null; night a107 = null; preview a108 = null; extension a109 = null; gainmap a110 = null; ultraHdr a111 = null; dynamicRange a112 = null; colorMode a113 = null; android a114 = null; androidx a115 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("ImageCapture a0 = null; Preview a1 = null; CameraSelector a2 = null; ProcessCameraProvider a3 = null; ColorSpace a4 = null; isHdr a5 = null; isWideColorGamut a6 = null; getColorMode a7 = null; NightMode a8 = null; CameraManager a9 = null; CameraCharacteristics a10 = null; ImageAnalysis a11 = null; VideoCapture a12 = null; HdrCapabilities a13 = null; HDR_TYPE_HDR10 a14 = null; getSupportedHdrTypes a15 = null; MODE_NIGHT_YES a16 = null; setDefaultNightMode a17 = null; ExtensionsManager a18 = null; ExtensionManager a19 = null; CameraExtensionCharacteristics a20 = null; EXTENSION_NIGHT a21 = null; EXTENSION_BOKEH a22 = null; EXTENSION_HDR a23 = null; EXTENSION_FACE_RETOUCH a24 = null; EXTENSION_AUTO a25 = null; EXTENSION_NONE a26 = null; EXTENSION_MODE_NONE a27 = null; EXTENSION_MODE_AUTO a28 = null; EXTENSION_MODE_BOKEH a29 = null; EXTENSION_MODE_HDR a30 = null; EXTENSION_MODE_NIGHT a31 = null; EXTENSION_MODE_FACE_RETOUCH a32 = null; isExtensionAvailable a33 = null; getExtensionStrengthRange a34 = null; setExtensionStrength a35 = null; getSupportedExtensions a36 = null; getExtensionEnabledCameraSelector a37 = null; getEstimatedCaptureLatencyRange a38 = null; bindToLifecycle a39 = null; takePicture a40 = null; UltraHdr a41 = null; Gainmap a42 = null; getGainmap a43 = null; setGainmap a44 = null; hasGainmap a45 = null; isUltraHdr a46 = null; setUltraHdr a47 = null; getGainmapContents a48 = null; setGainmapContents a49 = null; getRatioMin a50 = null; getRatioMax a51 = null; getGamma a52 = null; getEpsilonSdr a53 = null; getEpsilonHdr a54 = null; getDisplayRatioForFullHdr a55 = null; getMinDisplayRatioForHdrTransition a56 = null; DynamicRange a57 = null; DynamicRangeProfiles a58 = null; DYNAMIC_RANGE_SDR a59 = null; DYNAMIC_RANGE_HDR10 a60 = null; DYNAMIC_RANGE_HLG10 a61 = null; DYNAMIC_RANGE_HDR10_PLUS a62 = null; DYNAMIC_RANGE_UNSPECIFIED a63 = null; getSupportedDynamicRangeProfiles a64 = null; setDynamicRangeProfile a65 = null; getDynamicRangeProfile a66 = null; setDynamicRange a67 = null; getDynamicRange a68 = null; ENCODING_SDR a69 = null; ENCODING_HLG a70 = null; ENCODING_HDR10 a71 = null; ENCODING_HDR10_PLUS a72 = null; ENCODING_DOLBY_VISION a73 = null; BIT_DEPTH_8_BIT a74 = null; BIT_DEPTH_10_BIT a75 = null; BIT_DEPTH_UNSPECIFIED a76 = null; HLG_10_BIT a77 = null; HDR10_10_BIT a78 = null; HDR10_PLUS_10_BIT a79 = null; DOLBY_VISION_10_BIT a80 = null; DOLBY_VISION_8_BIT a81 = null; getEncoding a82 = null; getBitDepth a83 = null; COLOR_MODE_DEFAULT a84 = null; COLOR_MODE_WIDE_COLOR_GAMUT a85 = null; COLOR_MODE_HDR a86 = null; isHdrSdrRatioAvailable a87 = null; CONTROL_SCENE_MODE_HDR a88 = null; CONTROL_SCENE_MODE_NIGHT a89 = null; CONTROL_SCENE_MODE_NIGHT_PORTRAIT a90 = null; REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES a91 = null; MODE_NIGHT_AUTO a92 = null; nightMode a93 = null; ExtensionMode a94 = null; setExtensionMode a95 = null; getExtensionMode a96 = null; OUTPUT_FORMAT_JPEG_ULTRA_HDR a97 = null; BUFFER_FORMAT_JPEG_ULTRA_HDR a98 = null; isJpegUltraHdrSupported a99 = null; CAPTURE_MODE_ZERO_SHUTTER_LAG a100 = null; OnImageCapturedCallback a101 = null; OnImageSavedCallback a102 = null; ImageProxy a103 = null; OutputFileOptions a104 = null; camera a105 = null; hdr a106 = null; night a107 = null; preview a108 = null; extension a109 = null; gainmap a110 = null; ultraHdr a111 = null; dynamicRange a112 = null; colorMode a113 = null; android a114 = null; androidx a115 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("camera a0 = null; hdr a1 = null; night a2 = null; preview a3 = null; extension a4 = null; gainmap a5 = null; ultraHdr a6 = null; dynamicRange a7 = null; colorMode a8 = null; HDR10 a9 = null; HLG10 a10 = null; ExtensionSessionConfig a11 = null; CameraExtensionSession a12 = null; getExtensionSessionConfig a13 = null; EXTENSION_STRENGTH a14 = null; CONTROL_EXTENSION_STRENGTH a15 = null; setUltraHdrMode a16 = null; isNightModeSupported a17 = null; nightPortrait a18 = null; bokeh a19 = null; faceRetouch a20 = null; extensionStrength a21 = null; dynamicRangeProfile a22 = null; android a23 = null; androidx a24 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("camera a0 = null; hdr a1 = null; night a2 = null; preview a3 = null; extension a4 = null; gainmap a5 = null; ultraHdr a6 = null; dynamicRange a7 = null; colorMode a8 = null; HDR10 a9 = null; HLG10 a10 = null; ExtensionSessionConfig a11 = null; CameraExtensionSession a12 = null; getExtensionSessionConfig a13 = null; EXTENSION_STRENGTH a14 = null; CONTROL_EXTENSION_STRENGTH a15 = null; setUltraHdrMode a16 = null; isNightModeSupported a17 = null; nightPortrait a18 = null; bokeh a19 = null; faceRetouch a20 = null; extensionStrength a21 = null; dynamicRangeProfile a22 = null; android a23 = null; androidx a24 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("ExtensionsManager *a0 = nil; UltraHdr *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; camera *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("ExtensionsManager *a0 = nil; UltraHdr *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; camera *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("ExtensionsManager *a0 = nil; UltraHdr *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; camera *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("ExtensionsManager *a0 = nil; UltraHdr *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; camera *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun cameraext420DartCsHtmlPythonConfirm() {
        // v0.1.420 camera extension audit: Dart ImagePicker dyes as before and ExtensionsManager stays plain, C# FileOpenPicker dyes as before; HTML data-cameraext and camera extension dye as before, Python ExtensionsManager stays plain and Tk dyes as before.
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
            keywords("var a0: ExtensionsManager = x; var a1: UltraHdr = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: camera = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ExtensionsManager = x; var a1: UltraHdr = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: camera = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: ExtensionsManager = x; var a1: UltraHdr = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: camera = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ExtensionsManager = x; var a1: UltraHdr = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: camera = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("ExtensionsManager a0 = null; UltraHdr a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; camera a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ExtensionsManager a0 = null; UltraHdr a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; camera a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("ExtensionsManager a0 = null; UltraHdr a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; camera a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ExtensionsManager a0 = null; UltraHdr a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; camera a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-cameraext", "cameraext", "</div", "<script", "</script"),
            keywords("<div data-cameraext=\"secret\" cameraext=\"x\"></div><script>const a = cameraext;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-cameraext=\"secret\" cameraext=\"x\"></div><script>const a = cameraext;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-cameraext", "cameraext", "</div", "<script", "</script"),
            keywords("<div data-cameraext=\"secret\" cameraext=\"x\"></div><script>const a = cameraext;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-cameraext=\"secret\" cameraext=\"x\"></div><script>const a = cameraext;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = ExtensionsManager\nb = UltraHdr\nc = camera\nd = hdr\ne = ImageCapture\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ExtensionsManager\nb = UltraHdr\nc = camera\nd = hdr\ne = ImageCapture\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = ExtensionsManager\nb = UltraHdr\nc = camera\nd = hdr\ne = ImageCapture\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ExtensionsManager\nb = UltraHdr\nc = camera\nd = hdr\ne = ImageCapture\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: CameraExtScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: CameraExtScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 420\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 420\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 420\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 420\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = CameraExtScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CameraExtScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 420; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 420; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 420\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 420\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 420\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 420\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 420; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 420; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 420; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 420; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: CameraExtScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: CameraExtScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 420\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 420\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 420\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 420\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = CameraExtScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CameraExtScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 420; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 420; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 420\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 420\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 420\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 420\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 420; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 420; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 420; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 420; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("CameraExtScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("CameraExtScreen true", SyntaxLanguage.PLAIN)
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
            keywords("CameraExtScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("CameraExtScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
