package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageFlashDeepTest: flashdeep audit tests
 * in v0.1.450 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageFlashDeepTest {

    @Test
    fun flashdeep450KotlinJavaScala() {
        // v0.1.450 flashdeep audit: Kotlin setTorchMode and FLASH_MODE_TORCH, Java setTorchMode, Scala setTorchMode, CameraManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "CameraManager", "val", "CameraCharacteristics", "val", "CaptureRequest", "val", "CaptureResult", "val", "TorchState", "val", "enableTorch", "val", "getTorchState", "val", "ImageCapture", "val", "CameraControl", "val", "CameraInfo", "val", "FEATURE_CAMERA", "val", "setTorchMode", "val", "registerTorchCallback", "val", "unregisterTorchCallback", "val", "TorchCallback", "val", "onTorchModeChanged", "val", "onTorchModeUnavailable", "val", "onTorchStrengthLevelChanged", "val", "turnOnTorchWithStrengthLevel", "val", "getTorchStrengthLevel", "val", "FLASH_INFO_AVAILABLE", "val", "FLASH_INFO_STRENGTH_MAXIMUM_LEVEL", "val", "FLASH_INFO_STRENGTH_DEFAULT_LEVEL", "val", "FLASH_MODE", "val", "FLASH_MODE_OFF", "val", "FLASH_MODE_SINGLE", "val", "FLASH_MODE_TORCH", "val", "FLASH_MODE_AUTO", "val", "FLASH_MODE_ON", "val", "FLASH_MODE_RED_EYE", "val", "FLASH_MODE_SCREEN", "val", "FLASH_STATE", "val", "FLASH_STATE_UNAVAILABLE", "val", "FLASH_STATE_CHARGING", "val", "FLASH_STATE_READY", "val", "FLASH_STATE_FIRED", "val", "FLASH_STATE_PARTIAL", "val", "getFlashMode", "val", "setFlashMode", "val", "getSupportedFlashModes", "val", "hasFlashUnit", "val", "ScreenFlash", "val", "ScreenFlashListener", "val", "setScreenFlash", "val", "getScreenFlash", "val", "CONTROL_AE_MODE", "val", "CONTROL_AE_AVAILABLE_MODES", "val", "CONTROL_AE_MODE_ON_AUTO_FLASH", "val", "CONTROL_AE_MODE_ON_ALWAYS_FLASH", "val", "CONTROL_AE_MODE_ON_AUTO_FLASH_REDEYE", "val", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH", "val", "CONTROL_AE_STATE_FLASH_REQUIRED", "val", "FEATURE_CAMERA_FLASH", "val", "FLASHLIGHT", "val", "getCameraIdList", "val", "getCameraCharacteristics", "val", "CameraAccessException", "val", "LENS_FACING", "val", "LENS_FACING_BACK", "val", "LENS_FACING_FRONT", "val", "LENS_FACING_EXTERNAL", "val", "AvailabilityCallback", "val", "registerAvailabilityCallback", "val", "unregisterAvailabilityCallback", "val", "onCameraAvailable", "val", "onCameraUnavailable", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: CameraManager = x; val a1: CameraCharacteristics = x; val a2: CaptureRequest = x; val a3: CaptureResult = x; val a4: TorchState = x; val a5: enableTorch = x; val a6: getTorchState = x; val a7: ImageCapture = x; val a8: CameraControl = x; val a9: CameraInfo = x; val a10: FEATURE_CAMERA = x; val a11: setTorchMode = x; val a12: registerTorchCallback = x; val a13: unregisterTorchCallback = x; val a14: TorchCallback = x; val a15: onTorchModeChanged = x; val a16: onTorchModeUnavailable = x; val a17: onTorchStrengthLevelChanged = x; val a18: turnOnTorchWithStrengthLevel = x; val a19: getTorchStrengthLevel = x; val a20: FLASH_INFO_AVAILABLE = x; val a21: FLASH_INFO_STRENGTH_MAXIMUM_LEVEL = x; val a22: FLASH_INFO_STRENGTH_DEFAULT_LEVEL = x; val a23: FLASH_MODE = x; val a24: FLASH_MODE_OFF = x; val a25: FLASH_MODE_SINGLE = x; val a26: FLASH_MODE_TORCH = x; val a27: FLASH_MODE_AUTO = x; val a28: FLASH_MODE_ON = x; val a29: FLASH_MODE_RED_EYE = x; val a30: FLASH_MODE_SCREEN = x; val a31: FLASH_STATE = x; val a32: FLASH_STATE_UNAVAILABLE = x; val a33: FLASH_STATE_CHARGING = x; val a34: FLASH_STATE_READY = x; val a35: FLASH_STATE_FIRED = x; val a36: FLASH_STATE_PARTIAL = x; val a37: getFlashMode = x; val a38: setFlashMode = x; val a39: getSupportedFlashModes = x; val a40: hasFlashUnit = x; val a41: ScreenFlash = x; val a42: ScreenFlashListener = x; val a43: setScreenFlash = x; val a44: getScreenFlash = x; val a45: CONTROL_AE_MODE = x; val a46: CONTROL_AE_AVAILABLE_MODES = x; val a47: CONTROL_AE_MODE_ON_AUTO_FLASH = x; val a48: CONTROL_AE_MODE_ON_ALWAYS_FLASH = x; val a49: CONTROL_AE_MODE_ON_AUTO_FLASH_REDEYE = x; val a50: CONTROL_AE_MODE_ON_EXTERNAL_FLASH = x; val a51: CONTROL_AE_STATE_FLASH_REQUIRED = x; val a52: FEATURE_CAMERA_FLASH = x; val a53: FLASHLIGHT = x; val a54: getCameraIdList = x; val a55: getCameraCharacteristics = x; val a56: CameraAccessException = x; val a57: LENS_FACING = x; val a58: LENS_FACING_BACK = x; val a59: LENS_FACING_FRONT = x; val a60: LENS_FACING_EXTERNAL = x; val a61: AvailabilityCallback = x; val a62: registerAvailabilityCallback = x; val a63: unregisterAvailabilityCallback = x; val a64: onCameraAvailable = x; val a65: onCameraUnavailable = x; val a66: torch = x; val a67: flash = x; val a68: flashlight = x; val a69: android = x; val a70: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: CameraManager = x; val a1: CameraCharacteristics = x; val a2: CaptureRequest = x; val a3: CaptureResult = x; val a4: TorchState = x; val a5: enableTorch = x; val a6: getTorchState = x; val a7: ImageCapture = x; val a8: CameraControl = x; val a9: CameraInfo = x; val a10: FEATURE_CAMERA = x; val a11: setTorchMode = x; val a12: registerTorchCallback = x; val a13: unregisterTorchCallback = x; val a14: TorchCallback = x; val a15: onTorchModeChanged = x; val a16: onTorchModeUnavailable = x; val a17: onTorchStrengthLevelChanged = x; val a18: turnOnTorchWithStrengthLevel = x; val a19: getTorchStrengthLevel = x; val a20: FLASH_INFO_AVAILABLE = x; val a21: FLASH_INFO_STRENGTH_MAXIMUM_LEVEL = x; val a22: FLASH_INFO_STRENGTH_DEFAULT_LEVEL = x; val a23: FLASH_MODE = x; val a24: FLASH_MODE_OFF = x; val a25: FLASH_MODE_SINGLE = x; val a26: FLASH_MODE_TORCH = x; val a27: FLASH_MODE_AUTO = x; val a28: FLASH_MODE_ON = x; val a29: FLASH_MODE_RED_EYE = x; val a30: FLASH_MODE_SCREEN = x; val a31: FLASH_STATE = x; val a32: FLASH_STATE_UNAVAILABLE = x; val a33: FLASH_STATE_CHARGING = x; val a34: FLASH_STATE_READY = x; val a35: FLASH_STATE_FIRED = x; val a36: FLASH_STATE_PARTIAL = x; val a37: getFlashMode = x; val a38: setFlashMode = x; val a39: getSupportedFlashModes = x; val a40: hasFlashUnit = x; val a41: ScreenFlash = x; val a42: ScreenFlashListener = x; val a43: setScreenFlash = x; val a44: getScreenFlash = x; val a45: CONTROL_AE_MODE = x; val a46: CONTROL_AE_AVAILABLE_MODES = x; val a47: CONTROL_AE_MODE_ON_AUTO_FLASH = x; val a48: CONTROL_AE_MODE_ON_ALWAYS_FLASH = x; val a49: CONTROL_AE_MODE_ON_AUTO_FLASH_REDEYE = x; val a50: CONTROL_AE_MODE_ON_EXTERNAL_FLASH = x; val a51: CONTROL_AE_STATE_FLASH_REQUIRED = x; val a52: FEATURE_CAMERA_FLASH = x; val a53: FLASHLIGHT = x; val a54: getCameraIdList = x; val a55: getCameraCharacteristics = x; val a56: CameraAccessException = x; val a57: LENS_FACING = x; val a58: LENS_FACING_BACK = x; val a59: LENS_FACING_FRONT = x; val a60: LENS_FACING_EXTERNAL = x; val a61: AvailabilityCallback = x; val a62: registerAvailabilityCallback = x; val a63: unregisterAvailabilityCallback = x; val a64: onCameraAvailable = x; val a65: onCameraUnavailable = x; val a66: torch = x; val a67: flash = x; val a68: flashlight = x; val a69: android = x; val a70: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: torch = x; val a1: flash = x; val a2: flashlight = x; val a3: cameraId = x; val a4: enabled = x; val a5: strengthLevel = x; val a6: apply = x; val a7: clear = x; val a8: onCompleted = x; val a9: android = x; val a10: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: torch = x; val a1: flash = x; val a2: flashlight = x; val a3: cameraId = x; val a4: enabled = x; val a5: strengthLevel = x; val a6: apply = x; val a7: clear = x; val a8: onCompleted = x; val a9: android = x; val a10: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("CameraManager", "null", "CameraCharacteristics", "null", "CaptureRequest", "null", "CaptureResult", "null", "TorchState", "null", "enableTorch", "null", "getTorchState", "null", "ImageCapture", "null", "CameraControl", "null", "CameraInfo", "null", "FEATURE_CAMERA", "null", "setTorchMode", "null", "registerTorchCallback", "null", "unregisterTorchCallback", "null", "TorchCallback", "null", "onTorchModeChanged", "null", "onTorchModeUnavailable", "null", "onTorchStrengthLevelChanged", "null", "turnOnTorchWithStrengthLevel", "null", "getTorchStrengthLevel", "null", "FLASH_INFO_AVAILABLE", "null", "FLASH_INFO_STRENGTH_MAXIMUM_LEVEL", "null", "FLASH_INFO_STRENGTH_DEFAULT_LEVEL", "null", "FLASH_MODE", "null", "FLASH_MODE_OFF", "null", "FLASH_MODE_SINGLE", "null", "FLASH_MODE_TORCH", "null", "FLASH_MODE_AUTO", "null", "FLASH_MODE_ON", "null", "FLASH_MODE_RED_EYE", "null", "FLASH_MODE_SCREEN", "null", "FLASH_STATE", "null", "FLASH_STATE_UNAVAILABLE", "null", "FLASH_STATE_CHARGING", "null", "FLASH_STATE_READY", "null", "FLASH_STATE_FIRED", "null", "FLASH_STATE_PARTIAL", "null", "getFlashMode", "null", "setFlashMode", "null", "getSupportedFlashModes", "null", "hasFlashUnit", "null", "ScreenFlash", "null", "ScreenFlashListener", "null", "setScreenFlash", "null", "getScreenFlash", "null", "CONTROL_AE_MODE", "null", "CONTROL_AE_AVAILABLE_MODES", "null", "CONTROL_AE_MODE_ON_AUTO_FLASH", "null", "CONTROL_AE_MODE_ON_ALWAYS_FLASH", "null", "CONTROL_AE_MODE_ON_AUTO_FLASH_REDEYE", "null", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH", "null", "CONTROL_AE_STATE_FLASH_REQUIRED", "null", "FEATURE_CAMERA_FLASH", "null", "FLASHLIGHT", "null", "getCameraIdList", "null", "getCameraCharacteristics", "null", "CameraAccessException", "null", "LENS_FACING", "null", "LENS_FACING_BACK", "null", "LENS_FACING_FRONT", "null", "LENS_FACING_EXTERNAL", "null", "AvailabilityCallback", "null", "registerAvailabilityCallback", "null", "unregisterAvailabilityCallback", "null", "onCameraAvailable", "null", "onCameraUnavailable", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("CameraManager a0 = null; CameraCharacteristics a1 = null; CaptureRequest a2 = null; CaptureResult a3 = null; TorchState a4 = null; enableTorch a5 = null; getTorchState a6 = null; ImageCapture a7 = null; CameraControl a8 = null; CameraInfo a9 = null; FEATURE_CAMERA a10 = null; setTorchMode a11 = null; registerTorchCallback a12 = null; unregisterTorchCallback a13 = null; TorchCallback a14 = null; onTorchModeChanged a15 = null; onTorchModeUnavailable a16 = null; onTorchStrengthLevelChanged a17 = null; turnOnTorchWithStrengthLevel a18 = null; getTorchStrengthLevel a19 = null; FLASH_INFO_AVAILABLE a20 = null; FLASH_INFO_STRENGTH_MAXIMUM_LEVEL a21 = null; FLASH_INFO_STRENGTH_DEFAULT_LEVEL a22 = null; FLASH_MODE a23 = null; FLASH_MODE_OFF a24 = null; FLASH_MODE_SINGLE a25 = null; FLASH_MODE_TORCH a26 = null; FLASH_MODE_AUTO a27 = null; FLASH_MODE_ON a28 = null; FLASH_MODE_RED_EYE a29 = null; FLASH_MODE_SCREEN a30 = null; FLASH_STATE a31 = null; FLASH_STATE_UNAVAILABLE a32 = null; FLASH_STATE_CHARGING a33 = null; FLASH_STATE_READY a34 = null; FLASH_STATE_FIRED a35 = null; FLASH_STATE_PARTIAL a36 = null; getFlashMode a37 = null; setFlashMode a38 = null; getSupportedFlashModes a39 = null; hasFlashUnit a40 = null; ScreenFlash a41 = null; ScreenFlashListener a42 = null; setScreenFlash a43 = null; getScreenFlash a44 = null; CONTROL_AE_MODE a45 = null; CONTROL_AE_AVAILABLE_MODES a46 = null; CONTROL_AE_MODE_ON_AUTO_FLASH a47 = null; CONTROL_AE_MODE_ON_ALWAYS_FLASH a48 = null; CONTROL_AE_MODE_ON_AUTO_FLASH_REDEYE a49 = null; CONTROL_AE_MODE_ON_EXTERNAL_FLASH a50 = null; CONTROL_AE_STATE_FLASH_REQUIRED a51 = null; FEATURE_CAMERA_FLASH a52 = null; FLASHLIGHT a53 = null; getCameraIdList a54 = null; getCameraCharacteristics a55 = null; CameraAccessException a56 = null; LENS_FACING a57 = null; LENS_FACING_BACK a58 = null; LENS_FACING_FRONT a59 = null; LENS_FACING_EXTERNAL a60 = null; AvailabilityCallback a61 = null; registerAvailabilityCallback a62 = null; unregisterAvailabilityCallback a63 = null; onCameraAvailable a64 = null; onCameraUnavailable a65 = null; torch a66 = null; flash a67 = null; flashlight a68 = null; android a69 = null; androidx a70 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("CameraManager a0 = null; CameraCharacteristics a1 = null; CaptureRequest a2 = null; CaptureResult a3 = null; TorchState a4 = null; enableTorch a5 = null; getTorchState a6 = null; ImageCapture a7 = null; CameraControl a8 = null; CameraInfo a9 = null; FEATURE_CAMERA a10 = null; setTorchMode a11 = null; registerTorchCallback a12 = null; unregisterTorchCallback a13 = null; TorchCallback a14 = null; onTorchModeChanged a15 = null; onTorchModeUnavailable a16 = null; onTorchStrengthLevelChanged a17 = null; turnOnTorchWithStrengthLevel a18 = null; getTorchStrengthLevel a19 = null; FLASH_INFO_AVAILABLE a20 = null; FLASH_INFO_STRENGTH_MAXIMUM_LEVEL a21 = null; FLASH_INFO_STRENGTH_DEFAULT_LEVEL a22 = null; FLASH_MODE a23 = null; FLASH_MODE_OFF a24 = null; FLASH_MODE_SINGLE a25 = null; FLASH_MODE_TORCH a26 = null; FLASH_MODE_AUTO a27 = null; FLASH_MODE_ON a28 = null; FLASH_MODE_RED_EYE a29 = null; FLASH_MODE_SCREEN a30 = null; FLASH_STATE a31 = null; FLASH_STATE_UNAVAILABLE a32 = null; FLASH_STATE_CHARGING a33 = null; FLASH_STATE_READY a34 = null; FLASH_STATE_FIRED a35 = null; FLASH_STATE_PARTIAL a36 = null; getFlashMode a37 = null; setFlashMode a38 = null; getSupportedFlashModes a39 = null; hasFlashUnit a40 = null; ScreenFlash a41 = null; ScreenFlashListener a42 = null; setScreenFlash a43 = null; getScreenFlash a44 = null; CONTROL_AE_MODE a45 = null; CONTROL_AE_AVAILABLE_MODES a46 = null; CONTROL_AE_MODE_ON_AUTO_FLASH a47 = null; CONTROL_AE_MODE_ON_ALWAYS_FLASH a48 = null; CONTROL_AE_MODE_ON_AUTO_FLASH_REDEYE a49 = null; CONTROL_AE_MODE_ON_EXTERNAL_FLASH a50 = null; CONTROL_AE_STATE_FLASH_REQUIRED a51 = null; FEATURE_CAMERA_FLASH a52 = null; FLASHLIGHT a53 = null; getCameraIdList a54 = null; getCameraCharacteristics a55 = null; CameraAccessException a56 = null; LENS_FACING a57 = null; LENS_FACING_BACK a58 = null; LENS_FACING_FRONT a59 = null; LENS_FACING_EXTERNAL a60 = null; AvailabilityCallback a61 = null; registerAvailabilityCallback a62 = null; unregisterAvailabilityCallback a63 = null; onCameraAvailable a64 = null; onCameraUnavailable a65 = null; torch a66 = null; flash a67 = null; flashlight a68 = null; android a69 = null; androidx a70 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("torch a0 = null; flash a1 = null; flashlight a2 = null; cameraId a3 = null; enabled a4 = null; strengthLevel a5 = null; apply a6 = null; clear a7 = null; onCompleted a8 = null; android a9 = null; androidx a10 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("torch a0 = null; flash a1 = null; flashlight a2 = null; cameraId a3 = null; enabled a4 = null; strengthLevel a5 = null; apply a6 = null; clear a7 = null; onCompleted a8 = null; android a9 = null; androidx a10 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "CameraManager", "null", "val", "CameraCharacteristics", "null", "val", "CaptureRequest", "null", "val", "CaptureResult", "null", "val", "TorchState", "null", "val", "enableTorch", "null", "val", "getTorchState", "null", "val", "ImageCapture", "null", "val", "CameraControl", "null", "val", "CameraInfo", "null", "val", "FEATURE_CAMERA", "null", "val", "setTorchMode", "null", "val", "registerTorchCallback", "null", "val", "unregisterTorchCallback", "null", "val", "TorchCallback", "null", "val", "onTorchModeChanged", "null", "val", "onTorchModeUnavailable", "null", "val", "onTorchStrengthLevelChanged", "null", "val", "turnOnTorchWithStrengthLevel", "null", "val", "getTorchStrengthLevel", "null", "val", "FLASH_INFO_AVAILABLE", "null", "val", "FLASH_INFO_STRENGTH_MAXIMUM_LEVEL", "null", "val", "FLASH_INFO_STRENGTH_DEFAULT_LEVEL", "null", "val", "FLASH_MODE", "null", "val", "FLASH_MODE_OFF", "null", "val", "FLASH_MODE_SINGLE", "null", "val", "FLASH_MODE_TORCH", "null", "val", "FLASH_MODE_AUTO", "null", "val", "FLASH_MODE_ON", "null", "val", "FLASH_MODE_RED_EYE", "null", "val", "FLASH_MODE_SCREEN", "null", "val", "FLASH_STATE", "null", "val", "FLASH_STATE_UNAVAILABLE", "null", "val", "FLASH_STATE_CHARGING", "null", "val", "FLASH_STATE_READY", "null", "val", "FLASH_STATE_FIRED", "null", "val", "FLASH_STATE_PARTIAL", "null", "val", "getFlashMode", "null", "val", "setFlashMode", "null", "val", "getSupportedFlashModes", "null", "val", "hasFlashUnit", "null", "val", "ScreenFlash", "null", "val", "ScreenFlashListener", "null", "val", "setScreenFlash", "null", "val", "getScreenFlash", "null", "val", "CONTROL_AE_MODE", "null", "val", "CONTROL_AE_AVAILABLE_MODES", "null", "val", "CONTROL_AE_MODE_ON_AUTO_FLASH", "null", "val", "CONTROL_AE_MODE_ON_ALWAYS_FLASH", "null", "val", "CONTROL_AE_MODE_ON_AUTO_FLASH_REDEYE", "null", "val", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH", "null", "val", "CONTROL_AE_STATE_FLASH_REQUIRED", "null", "val", "FEATURE_CAMERA_FLASH", "null", "val", "FLASHLIGHT", "null", "val", "getCameraIdList", "null", "val", "getCameraCharacteristics", "null", "val", "CameraAccessException", "null", "val", "LENS_FACING", "null", "val", "LENS_FACING_BACK", "null", "val", "LENS_FACING_FRONT", "null", "val", "LENS_FACING_EXTERNAL", "null", "val", "AvailabilityCallback", "null", "val", "registerAvailabilityCallback", "null", "val", "unregisterAvailabilityCallback", "null", "val", "onCameraAvailable", "null", "val", "onCameraUnavailable", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: CameraManager = null; val a1: CameraCharacteristics = null; val a2: CaptureRequest = null; val a3: CaptureResult = null; val a4: TorchState = null; val a5: enableTorch = null; val a6: getTorchState = null; val a7: ImageCapture = null; val a8: CameraControl = null; val a9: CameraInfo = null; val a10: FEATURE_CAMERA = null; val a11: setTorchMode = null; val a12: registerTorchCallback = null; val a13: unregisterTorchCallback = null; val a14: TorchCallback = null; val a15: onTorchModeChanged = null; val a16: onTorchModeUnavailable = null; val a17: onTorchStrengthLevelChanged = null; val a18: turnOnTorchWithStrengthLevel = null; val a19: getTorchStrengthLevel = null; val a20: FLASH_INFO_AVAILABLE = null; val a21: FLASH_INFO_STRENGTH_MAXIMUM_LEVEL = null; val a22: FLASH_INFO_STRENGTH_DEFAULT_LEVEL = null; val a23: FLASH_MODE = null; val a24: FLASH_MODE_OFF = null; val a25: FLASH_MODE_SINGLE = null; val a26: FLASH_MODE_TORCH = null; val a27: FLASH_MODE_AUTO = null; val a28: FLASH_MODE_ON = null; val a29: FLASH_MODE_RED_EYE = null; val a30: FLASH_MODE_SCREEN = null; val a31: FLASH_STATE = null; val a32: FLASH_STATE_UNAVAILABLE = null; val a33: FLASH_STATE_CHARGING = null; val a34: FLASH_STATE_READY = null; val a35: FLASH_STATE_FIRED = null; val a36: FLASH_STATE_PARTIAL = null; val a37: getFlashMode = null; val a38: setFlashMode = null; val a39: getSupportedFlashModes = null; val a40: hasFlashUnit = null; val a41: ScreenFlash = null; val a42: ScreenFlashListener = null; val a43: setScreenFlash = null; val a44: getScreenFlash = null; val a45: CONTROL_AE_MODE = null; val a46: CONTROL_AE_AVAILABLE_MODES = null; val a47: CONTROL_AE_MODE_ON_AUTO_FLASH = null; val a48: CONTROL_AE_MODE_ON_ALWAYS_FLASH = null; val a49: CONTROL_AE_MODE_ON_AUTO_FLASH_REDEYE = null; val a50: CONTROL_AE_MODE_ON_EXTERNAL_FLASH = null; val a51: CONTROL_AE_STATE_FLASH_REQUIRED = null; val a52: FEATURE_CAMERA_FLASH = null; val a53: FLASHLIGHT = null; val a54: getCameraIdList = null; val a55: getCameraCharacteristics = null; val a56: CameraAccessException = null; val a57: LENS_FACING = null; val a58: LENS_FACING_BACK = null; val a59: LENS_FACING_FRONT = null; val a60: LENS_FACING_EXTERNAL = null; val a61: AvailabilityCallback = null; val a62: registerAvailabilityCallback = null; val a63: unregisterAvailabilityCallback = null; val a64: onCameraAvailable = null; val a65: onCameraUnavailable = null; val a66: torch = null; val a67: flash = null; val a68: flashlight = null; val a69: android = null; val a70: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: CameraManager = null; val a1: CameraCharacteristics = null; val a2: CaptureRequest = null; val a3: CaptureResult = null; val a4: TorchState = null; val a5: enableTorch = null; val a6: getTorchState = null; val a7: ImageCapture = null; val a8: CameraControl = null; val a9: CameraInfo = null; val a10: FEATURE_CAMERA = null; val a11: setTorchMode = null; val a12: registerTorchCallback = null; val a13: unregisterTorchCallback = null; val a14: TorchCallback = null; val a15: onTorchModeChanged = null; val a16: onTorchModeUnavailable = null; val a17: onTorchStrengthLevelChanged = null; val a18: turnOnTorchWithStrengthLevel = null; val a19: getTorchStrengthLevel = null; val a20: FLASH_INFO_AVAILABLE = null; val a21: FLASH_INFO_STRENGTH_MAXIMUM_LEVEL = null; val a22: FLASH_INFO_STRENGTH_DEFAULT_LEVEL = null; val a23: FLASH_MODE = null; val a24: FLASH_MODE_OFF = null; val a25: FLASH_MODE_SINGLE = null; val a26: FLASH_MODE_TORCH = null; val a27: FLASH_MODE_AUTO = null; val a28: FLASH_MODE_ON = null; val a29: FLASH_MODE_RED_EYE = null; val a30: FLASH_MODE_SCREEN = null; val a31: FLASH_STATE = null; val a32: FLASH_STATE_UNAVAILABLE = null; val a33: FLASH_STATE_CHARGING = null; val a34: FLASH_STATE_READY = null; val a35: FLASH_STATE_FIRED = null; val a36: FLASH_STATE_PARTIAL = null; val a37: getFlashMode = null; val a38: setFlashMode = null; val a39: getSupportedFlashModes = null; val a40: hasFlashUnit = null; val a41: ScreenFlash = null; val a42: ScreenFlashListener = null; val a43: setScreenFlash = null; val a44: getScreenFlash = null; val a45: CONTROL_AE_MODE = null; val a46: CONTROL_AE_AVAILABLE_MODES = null; val a47: CONTROL_AE_MODE_ON_AUTO_FLASH = null; val a48: CONTROL_AE_MODE_ON_ALWAYS_FLASH = null; val a49: CONTROL_AE_MODE_ON_AUTO_FLASH_REDEYE = null; val a50: CONTROL_AE_MODE_ON_EXTERNAL_FLASH = null; val a51: CONTROL_AE_STATE_FLASH_REQUIRED = null; val a52: FEATURE_CAMERA_FLASH = null; val a53: FLASHLIGHT = null; val a54: getCameraIdList = null; val a55: getCameraCharacteristics = null; val a56: CameraAccessException = null; val a57: LENS_FACING = null; val a58: LENS_FACING_BACK = null; val a59: LENS_FACING_FRONT = null; val a60: LENS_FACING_EXTERNAL = null; val a61: AvailabilityCallback = null; val a62: registerAvailabilityCallback = null; val a63: unregisterAvailabilityCallback = null; val a64: onCameraAvailable = null; val a65: onCameraUnavailable = null; val a66: torch = null; val a67: flash = null; val a68: flashlight = null; val a69: android = null; val a70: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: torch = null; val a1: flash = null; val a2: flashlight = null; val a3: cameraId = null; val a4: enabled = null; val a5: strengthLevel = null; val a6: apply = null; val a7: clear = null; val a8: onCompleted = null; val a9: android = null; val a10: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: torch = null; val a1: flash = null; val a2: flashlight = null; val a3: cameraId = null; val a4: enabled = null; val a5: strengthLevel = null; val a6: apply = null; val a7: clear = null; val a8: onCompleted = null; val a9: android = null; val a10: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun flashdeep450JsSwiftGroovyObjc() {
        // v0.1.450 flashdeep audit: JS navigator and window dye as before, Swift AVCaptureDevice dyes as before, Groovy setTorchMode dyes, ObjC AVCaptureDevice dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = torch; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = torch; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = torch; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = torch; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: torch = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: torch = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: torch = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: torch = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "AVCaptureDevice", "var", "var", "var", "let", "true"),
            keywords("var a0: AVCaptureDevice = x; var a1: hasTorch = x; var a2: foundation = x; var a3: torch = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AVCaptureDevice = x; var a1: hasTorch = x; var a2: foundation = x; var a3: torch = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "AVCaptureDevice", "var", "var", "var", "let", "true"),
            keywords("var a0: AVCaptureDevice = x; var a1: hasTorch = x; var a2: foundation = x; var a3: torch = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AVCaptureDevice = x; var a1: hasTorch = x; var a2: foundation = x; var a3: torch = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("CameraManager", "null", "CameraCharacteristics", "null", "CaptureRequest", "null", "CaptureResult", "null", "TorchState", "null", "enableTorch", "null", "getTorchState", "null", "ImageCapture", "null", "CameraControl", "null", "CameraInfo", "null", "FEATURE_CAMERA", "null", "setTorchMode", "null", "registerTorchCallback", "null", "unregisterTorchCallback", "null", "TorchCallback", "null", "onTorchModeChanged", "null", "onTorchModeUnavailable", "null", "onTorchStrengthLevelChanged", "null", "turnOnTorchWithStrengthLevel", "null", "getTorchStrengthLevel", "null", "FLASH_INFO_AVAILABLE", "null", "FLASH_INFO_STRENGTH_MAXIMUM_LEVEL", "null", "FLASH_INFO_STRENGTH_DEFAULT_LEVEL", "null", "FLASH_MODE", "null", "FLASH_MODE_OFF", "null", "FLASH_MODE_SINGLE", "null", "FLASH_MODE_TORCH", "null", "FLASH_MODE_AUTO", "null", "FLASH_MODE_ON", "null", "FLASH_MODE_RED_EYE", "null", "FLASH_MODE_SCREEN", "null", "FLASH_STATE", "null", "FLASH_STATE_UNAVAILABLE", "null", "FLASH_STATE_CHARGING", "null", "FLASH_STATE_READY", "null", "FLASH_STATE_FIRED", "null", "FLASH_STATE_PARTIAL", "null", "getFlashMode", "null", "setFlashMode", "null", "getSupportedFlashModes", "null", "hasFlashUnit", "null", "ScreenFlash", "null", "ScreenFlashListener", "null", "setScreenFlash", "null", "getScreenFlash", "null", "CONTROL_AE_MODE", "null", "CONTROL_AE_AVAILABLE_MODES", "null", "CONTROL_AE_MODE_ON_AUTO_FLASH", "null", "CONTROL_AE_MODE_ON_ALWAYS_FLASH", "null", "CONTROL_AE_MODE_ON_AUTO_FLASH_REDEYE", "null", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH", "null", "CONTROL_AE_STATE_FLASH_REQUIRED", "null", "FEATURE_CAMERA_FLASH", "null", "FLASHLIGHT", "null", "getCameraIdList", "null", "getCameraCharacteristics", "null", "CameraAccessException", "null", "LENS_FACING", "null", "LENS_FACING_BACK", "null", "LENS_FACING_FRONT", "null", "LENS_FACING_EXTERNAL", "null", "AvailabilityCallback", "null", "registerAvailabilityCallback", "null", "unregisterAvailabilityCallback", "null", "onCameraAvailable", "null", "onCameraUnavailable", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("CameraManager a0 = null; CameraCharacteristics a1 = null; CaptureRequest a2 = null; CaptureResult a3 = null; TorchState a4 = null; enableTorch a5 = null; getTorchState a6 = null; ImageCapture a7 = null; CameraControl a8 = null; CameraInfo a9 = null; FEATURE_CAMERA a10 = null; setTorchMode a11 = null; registerTorchCallback a12 = null; unregisterTorchCallback a13 = null; TorchCallback a14 = null; onTorchModeChanged a15 = null; onTorchModeUnavailable a16 = null; onTorchStrengthLevelChanged a17 = null; turnOnTorchWithStrengthLevel a18 = null; getTorchStrengthLevel a19 = null; FLASH_INFO_AVAILABLE a20 = null; FLASH_INFO_STRENGTH_MAXIMUM_LEVEL a21 = null; FLASH_INFO_STRENGTH_DEFAULT_LEVEL a22 = null; FLASH_MODE a23 = null; FLASH_MODE_OFF a24 = null; FLASH_MODE_SINGLE a25 = null; FLASH_MODE_TORCH a26 = null; FLASH_MODE_AUTO a27 = null; FLASH_MODE_ON a28 = null; FLASH_MODE_RED_EYE a29 = null; FLASH_MODE_SCREEN a30 = null; FLASH_STATE a31 = null; FLASH_STATE_UNAVAILABLE a32 = null; FLASH_STATE_CHARGING a33 = null; FLASH_STATE_READY a34 = null; FLASH_STATE_FIRED a35 = null; FLASH_STATE_PARTIAL a36 = null; getFlashMode a37 = null; setFlashMode a38 = null; getSupportedFlashModes a39 = null; hasFlashUnit a40 = null; ScreenFlash a41 = null; ScreenFlashListener a42 = null; setScreenFlash a43 = null; getScreenFlash a44 = null; CONTROL_AE_MODE a45 = null; CONTROL_AE_AVAILABLE_MODES a46 = null; CONTROL_AE_MODE_ON_AUTO_FLASH a47 = null; CONTROL_AE_MODE_ON_ALWAYS_FLASH a48 = null; CONTROL_AE_MODE_ON_AUTO_FLASH_REDEYE a49 = null; CONTROL_AE_MODE_ON_EXTERNAL_FLASH a50 = null; CONTROL_AE_STATE_FLASH_REQUIRED a51 = null; FEATURE_CAMERA_FLASH a52 = null; FLASHLIGHT a53 = null; getCameraIdList a54 = null; getCameraCharacteristics a55 = null; CameraAccessException a56 = null; LENS_FACING a57 = null; LENS_FACING_BACK a58 = null; LENS_FACING_FRONT a59 = null; LENS_FACING_EXTERNAL a60 = null; AvailabilityCallback a61 = null; registerAvailabilityCallback a62 = null; unregisterAvailabilityCallback a63 = null; onCameraAvailable a64 = null; onCameraUnavailable a65 = null; torch a66 = null; flash a67 = null; flashlight a68 = null; android a69 = null; androidx a70 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("CameraManager a0 = null; CameraCharacteristics a1 = null; CaptureRequest a2 = null; CaptureResult a3 = null; TorchState a4 = null; enableTorch a5 = null; getTorchState a6 = null; ImageCapture a7 = null; CameraControl a8 = null; CameraInfo a9 = null; FEATURE_CAMERA a10 = null; setTorchMode a11 = null; registerTorchCallback a12 = null; unregisterTorchCallback a13 = null; TorchCallback a14 = null; onTorchModeChanged a15 = null; onTorchModeUnavailable a16 = null; onTorchStrengthLevelChanged a17 = null; turnOnTorchWithStrengthLevel a18 = null; getTorchStrengthLevel a19 = null; FLASH_INFO_AVAILABLE a20 = null; FLASH_INFO_STRENGTH_MAXIMUM_LEVEL a21 = null; FLASH_INFO_STRENGTH_DEFAULT_LEVEL a22 = null; FLASH_MODE a23 = null; FLASH_MODE_OFF a24 = null; FLASH_MODE_SINGLE a25 = null; FLASH_MODE_TORCH a26 = null; FLASH_MODE_AUTO a27 = null; FLASH_MODE_ON a28 = null; FLASH_MODE_RED_EYE a29 = null; FLASH_MODE_SCREEN a30 = null; FLASH_STATE a31 = null; FLASH_STATE_UNAVAILABLE a32 = null; FLASH_STATE_CHARGING a33 = null; FLASH_STATE_READY a34 = null; FLASH_STATE_FIRED a35 = null; FLASH_STATE_PARTIAL a36 = null; getFlashMode a37 = null; setFlashMode a38 = null; getSupportedFlashModes a39 = null; hasFlashUnit a40 = null; ScreenFlash a41 = null; ScreenFlashListener a42 = null; setScreenFlash a43 = null; getScreenFlash a44 = null; CONTROL_AE_MODE a45 = null; CONTROL_AE_AVAILABLE_MODES a46 = null; CONTROL_AE_MODE_ON_AUTO_FLASH a47 = null; CONTROL_AE_MODE_ON_ALWAYS_FLASH a48 = null; CONTROL_AE_MODE_ON_AUTO_FLASH_REDEYE a49 = null; CONTROL_AE_MODE_ON_EXTERNAL_FLASH a50 = null; CONTROL_AE_STATE_FLASH_REQUIRED a51 = null; FEATURE_CAMERA_FLASH a52 = null; FLASHLIGHT a53 = null; getCameraIdList a54 = null; getCameraCharacteristics a55 = null; CameraAccessException a56 = null; LENS_FACING a57 = null; LENS_FACING_BACK a58 = null; LENS_FACING_FRONT a59 = null; LENS_FACING_EXTERNAL a60 = null; AvailabilityCallback a61 = null; registerAvailabilityCallback a62 = null; unregisterAvailabilityCallback a63 = null; onCameraAvailable a64 = null; onCameraUnavailable a65 = null; torch a66 = null; flash a67 = null; flashlight a68 = null; android a69 = null; androidx a70 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("torch a0 = null; flash a1 = null; flashlight a2 = null; cameraId a3 = null; enabled a4 = null; strengthLevel a5 = null; apply a6 = null; clear a7 = null; onCompleted a8 = null; android a9 = null; androidx a10 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("torch a0 = null; flash a1 = null; flashlight a2 = null; cameraId a3 = null; enabled a4 = null; strengthLevel a5 = null; apply a6 = null; clear a7 = null; onCompleted a8 = null; android a9 = null; androidx a10 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("AVCaptureDevice", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("AVCaptureDevice *a0 = nil; hasTorch *a1 = nil; foundation *a2 = nil; torch *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("AVCaptureDevice *a0 = nil; hasTorch *a1 = nil; foundation *a2 = nil; torch *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("AVCaptureDevice", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("AVCaptureDevice *a0 = nil; hasTorch *a1 = nil; foundation *a2 = nil; torch *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("AVCaptureDevice *a0 = nil; hasTorch *a1 = nil; foundation *a2 = nil; torch *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun flashdeep450DartCsHtmlPythonConfirm() {
        // v0.1.450 flashdeep audit: Dart ImagePicker dyes as before, C# FileOpenPicker dyes as before; HTML data-flash dyes as before, Python torch stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: ImagePicker = x; var a1: torch = x; var a2: flutter = x; var a3: dart = x; var a4: flash = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ImagePicker = x; var a1: torch = x; var a2: flutter = x; var a3: dart = x; var a4: flash = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: ImagePicker = x; var a1: torch = x; var a2: flutter = x; var a3: dart = x; var a4: flash = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ImagePicker = x; var a1: torch = x; var a2: flutter = x; var a3: dart = x; var a4: flash = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("FileOpenPicker a0 = null; windows a1 = null; system a2 = null; torch a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("FileOpenPicker a0 = null; windows a1 = null; system a2 = null; torch a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("FileOpenPicker a0 = null; windows a1 = null; system a2 = null; torch a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("FileOpenPicker a0 = null; windows a1 = null; system a2 = null; torch a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-flash", "flash", "</div", "<script", "</script"),
            keywords("<div data-flash=\"secret\" flash=\"x\"></div><script>const a = torch;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-flash=\"secret\" flash=\"x\"></div><script>const a = torch;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-flash", "flash", "</div", "<script", "</script"),
            keywords("<div data-flash=\"secret\" flash=\"x\"></div><script>const a = torch;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-flash=\"secret\" flash=\"x\"></div><script>const a = torch;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = CameraManager\nb = torch\nc = CaptureRequest\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CameraManager\nb = torch\nc = CaptureRequest\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = CameraManager\nb = torch\nc = CaptureRequest\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CameraManager\nb = torch\nc = CaptureRequest\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: FlashDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: FlashDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 450\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 450\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 450\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 450\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = FlashDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = FlashDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 450; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 450; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 450\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 450\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 450\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 450\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 450; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 450; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 450; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 450; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: FlashDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: FlashDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 450\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 450\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 450\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 450\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = FlashDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = FlashDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 450; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 450; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 450\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 450\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 450\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 450\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 450; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 450; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 450; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 450; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("FlashDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("FlashDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("FlashDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("FlashDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
