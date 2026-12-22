package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageCameraXTest: camerax audit tests
 * in v0.1.430 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageCameraXTest {
    @Test
    fun camerax430KotlinJavaScala() {
        // v0.1.430 camerax audit: Kotlin CameraControl and setAnalyzer, Java CameraControl, Scala CameraControl, ImageCapture dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "ImageCapture", "val", "Preview", "val", "VideoCapture", "val", "ImageAnalysis", "val", "CameraSelector", "val", "ProcessCameraProvider", "val", "PreviewView", "val", "ExtensionsManager", "val", "ImageProxy", "val", "Analyzer", "val", "Recorder", "val", "Recording", "val", "OutputFileOptions", "val", "OnImageSavedCallback", "val", "DynamicRange", "val", "CameraInfo", "val", "SessionConfig", "val", "CameraX", "val", "bindToLifecycle", "val", "isExtensionAvailable", "val", "takePicture", "val", "CameraControl", "val", "Camera2CameraInfo", "val", "Camera2CameraControl", "val", "Camera2Interop", "val", "MlKitAnalyzer", "val", "ResolutionSelector", "val", "ResolutionStrategy", "val", "AspectRatioStrategy", "val", "ViewPort", "val", "UseCaseGroup", "val", "CaptureConfig", "val", "ImageOutputConfig", "val", "CameraState", "val", "ZoomState", "val", "TorchState", "val", "FocusMeteringAction", "val", "MeteringPointFactory", "val", "SurfaceOrientedMeteringPointFactory", "val", "DisplayOrientedMeteringPointFactory", "val", "PendingRecording", "val", "QualitySelector", "val", "FallbackStrategy", "val", "VideoEncoderConfig", "val", "AudioConfig", "val", "StreamState", "val", "LifecycleCamera", "val", "CameraEffect", "val", "SurfaceProcessor", "val", "SurfaceOutput", "val", "SurfaceRequest", "val", "Camera2Config", "val", "CameraXConfig", "val", "LifecycleCameraController", "val", "CaptureRequestOptions", "val", "MeteringPoint", "val", "FocusMeteringResult", "val", "TagBundle", "val", "ResolutionFilter", "val", "CameraFilter", "val", "SurfaceProvider", "val", "RecordingStats", "val", "AudioStats", "val", "OutputResults", "val", "ImageCaptureException", "val", "unbindAll", "val", "getAvailableCameraInfos", "val", "setAnalyzer", "val", "clearAnalyzer", "val", "setTargetRotation", "val", "setBackpressureStrategy", "val", "setOutputImageFormat", "val", "setResolutionSelector", "val", "setQualitySelector", "val", "enableTorch", "val", "setZoomRatio", "val", "setLinearZoom", "val", "startFocusAndMetering", "val", "cancelFocusAndMetering", "val", "getCameraControl", "val", "getZoomState", "val", "getTorchState", "val", "setCaptureRequestOption", "val", "clearCaptureRequestOptions", "val", "setSessionCaptureCallback", "val", "setDeviceStateCallback", "val", "requireLensFacing", "val", "addCameraFilter", "val", "createSurfaceProvider", "val", "getMeteringPointFactory", "val", "withAudioEnabled", "val", "withEventListener", "val", "StreamInfo", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: ImageCapture = x; val a1: Preview = x; val a2: VideoCapture = x; val a3: ImageAnalysis = x; val a4: CameraSelector = x; val a5: ProcessCameraProvider = x; val a6: PreviewView = x; val a7: ExtensionsManager = x; val a8: ImageProxy = x; val a9: Analyzer = x; val a10: Recorder = x; val a11: Recording = x; val a12: OutputFileOptions = x; val a13: OnImageSavedCallback = x; val a14: DynamicRange = x; val a15: CameraInfo = x; val a16: SessionConfig = x; val a17: CameraX = x; val a18: bindToLifecycle = x; val a19: isExtensionAvailable = x; val a20: takePicture = x; val a21: CameraControl = x; val a22: Camera2CameraInfo = x; val a23: Camera2CameraControl = x; val a24: Camera2Interop = x; val a25: MlKitAnalyzer = x; val a26: ResolutionSelector = x; val a27: ResolutionStrategy = x; val a28: AspectRatioStrategy = x; val a29: ViewPort = x; val a30: UseCaseGroup = x; val a31: CaptureConfig = x; val a32: ImageOutputConfig = x; val a33: CameraState = x; val a34: ZoomState = x; val a35: TorchState = x; val a36: FocusMeteringAction = x; val a37: MeteringPointFactory = x; val a38: SurfaceOrientedMeteringPointFactory = x; val a39: DisplayOrientedMeteringPointFactory = x; val a40: PendingRecording = x; val a41: QualitySelector = x; val a42: FallbackStrategy = x; val a43: VideoEncoderConfig = x; val a44: AudioConfig = x; val a45: StreamState = x; val a46: LifecycleCamera = x; val a47: CameraEffect = x; val a48: SurfaceProcessor = x; val a49: SurfaceOutput = x; val a50: SurfaceRequest = x; val a51: Camera2Config = x; val a52: CameraXConfig = x; val a53: LifecycleCameraController = x; val a54: CaptureRequestOptions = x; val a55: MeteringPoint = x; val a56: FocusMeteringResult = x; val a57: TagBundle = x; val a58: ResolutionFilter = x; val a59: CameraFilter = x; val a60: SurfaceProvider = x; val a61: RecordingStats = x; val a62: AudioStats = x; val a63: OutputResults = x; val a64: ImageCaptureException = x; val a65: unbindAll = x; val a66: getAvailableCameraInfos = x; val a67: setAnalyzer = x; val a68: clearAnalyzer = x; val a69: setTargetRotation = x; val a70: setBackpressureStrategy = x; val a71: setOutputImageFormat = x; val a72: setResolutionSelector = x; val a73: setQualitySelector = x; val a74: enableTorch = x; val a75: setZoomRatio = x; val a76: setLinearZoom = x; val a77: startFocusAndMetering = x; val a78: cancelFocusAndMetering = x; val a79: getCameraControl = x; val a80: getZoomState = x; val a81: getTorchState = x; val a82: setCaptureRequestOption = x; val a83: clearCaptureRequestOptions = x; val a84: setSessionCaptureCallback = x; val a85: setDeviceStateCallback = x; val a86: requireLensFacing = x; val a87: addCameraFilter = x; val a88: createSurfaceProvider = x; val a89: getMeteringPointFactory = x; val a90: withAudioEnabled = x; val a91: withEventListener = x; val a92: StreamInfo = x; val a93: camera = x; val a94: preview = x; val a95: camerax = x; val a96: android = x; val a97: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ImageCapture = x; val a1: Preview = x; val a2: VideoCapture = x; val a3: ImageAnalysis = x; val a4: CameraSelector = x; val a5: ProcessCameraProvider = x; val a6: PreviewView = x; val a7: ExtensionsManager = x; val a8: ImageProxy = x; val a9: Analyzer = x; val a10: Recorder = x; val a11: Recording = x; val a12: OutputFileOptions = x; val a13: OnImageSavedCallback = x; val a14: DynamicRange = x; val a15: CameraInfo = x; val a16: SessionConfig = x; val a17: CameraX = x; val a18: bindToLifecycle = x; val a19: isExtensionAvailable = x; val a20: takePicture = x; val a21: CameraControl = x; val a22: Camera2CameraInfo = x; val a23: Camera2CameraControl = x; val a24: Camera2Interop = x; val a25: MlKitAnalyzer = x; val a26: ResolutionSelector = x; val a27: ResolutionStrategy = x; val a28: AspectRatioStrategy = x; val a29: ViewPort = x; val a30: UseCaseGroup = x; val a31: CaptureConfig = x; val a32: ImageOutputConfig = x; val a33: CameraState = x; val a34: ZoomState = x; val a35: TorchState = x; val a36: FocusMeteringAction = x; val a37: MeteringPointFactory = x; val a38: SurfaceOrientedMeteringPointFactory = x; val a39: DisplayOrientedMeteringPointFactory = x; val a40: PendingRecording = x; val a41: QualitySelector = x; val a42: FallbackStrategy = x; val a43: VideoEncoderConfig = x; val a44: AudioConfig = x; val a45: StreamState = x; val a46: LifecycleCamera = x; val a47: CameraEffect = x; val a48: SurfaceProcessor = x; val a49: SurfaceOutput = x; val a50: SurfaceRequest = x; val a51: Camera2Config = x; val a52: CameraXConfig = x; val a53: LifecycleCameraController = x; val a54: CaptureRequestOptions = x; val a55: MeteringPoint = x; val a56: FocusMeteringResult = x; val a57: TagBundle = x; val a58: ResolutionFilter = x; val a59: CameraFilter = x; val a60: SurfaceProvider = x; val a61: RecordingStats = x; val a62: AudioStats = x; val a63: OutputResults = x; val a64: ImageCaptureException = x; val a65: unbindAll = x; val a66: getAvailableCameraInfos = x; val a67: setAnalyzer = x; val a68: clearAnalyzer = x; val a69: setTargetRotation = x; val a70: setBackpressureStrategy = x; val a71: setOutputImageFormat = x; val a72: setResolutionSelector = x; val a73: setQualitySelector = x; val a74: enableTorch = x; val a75: setZoomRatio = x; val a76: setLinearZoom = x; val a77: startFocusAndMetering = x; val a78: cancelFocusAndMetering = x; val a79: getCameraControl = x; val a80: getZoomState = x; val a81: getTorchState = x; val a82: setCaptureRequestOption = x; val a83: clearCaptureRequestOptions = x; val a84: setSessionCaptureCallback = x; val a85: setDeviceStateCallback = x; val a86: requireLensFacing = x; val a87: addCameraFilter = x; val a88: createSurfaceProvider = x; val a89: getMeteringPointFactory = x; val a90: withAudioEnabled = x; val a91: withEventListener = x; val a92: StreamInfo = x; val a93: camera = x; val a94: preview = x; val a95: camerax = x; val a96: android = x; val a97: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "nightMode", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "PENDING", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: cameraControl = x; val a1: zoomRatio = x; val a2: linearZoom = x; val a3: torchEnabled = x; val a4: focusMetering = x; val a5: meteringPoint = x; val a6: resolution = x; val a7: quality = x; val a8: fallback = x; val a9: dynamicRange = x; val a10: streamState = x; val a11: cameraState = x; val a12: surfaceRequest = x; val a13: outputResults = x; val a14: recordingStats = x; val a15: audioStats = x; val a16: extensionMode = x; val a17: nightMode = x; val a18: hdrMode = x; val a19: ultraHdr = x; val a20: bokeh = x; val a21: faceRetouch = x; val a22: previewView = x; val a23: imageCapture = x; val a24: videoCapture = x; val a25: imageAnalysis = x; val a26: cameraSelector = x; val a27: OK = x; val a28: ERROR = x; val a29: PENDING = x; val a30: ACTIVE = x; val a31: INACTIVE = x; val a32: OPEN = x; val a33: CLOSED = x; val a34: camera = x; val a35: preview = x; val a36: camerax = x; val a37: android = x; val a38: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: cameraControl = x; val a1: zoomRatio = x; val a2: linearZoom = x; val a3: torchEnabled = x; val a4: focusMetering = x; val a5: meteringPoint = x; val a6: resolution = x; val a7: quality = x; val a8: fallback = x; val a9: dynamicRange = x; val a10: streamState = x; val a11: cameraState = x; val a12: surfaceRequest = x; val a13: outputResults = x; val a14: recordingStats = x; val a15: audioStats = x; val a16: extensionMode = x; val a17: nightMode = x; val a18: hdrMode = x; val a19: ultraHdr = x; val a20: bokeh = x; val a21: faceRetouch = x; val a22: previewView = x; val a23: imageCapture = x; val a24: videoCapture = x; val a25: imageAnalysis = x; val a26: cameraSelector = x; val a27: OK = x; val a28: ERROR = x; val a29: PENDING = x; val a30: ACTIVE = x; val a31: INACTIVE = x; val a32: OPEN = x; val a33: CLOSED = x; val a34: camera = x; val a35: preview = x; val a36: camerax = x; val a37: android = x; val a38: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("ImageCapture", "null", "Preview", "null", "VideoCapture", "null", "ImageAnalysis", "null", "CameraSelector", "null", "ProcessCameraProvider", "null", "PreviewView", "null", "ExtensionsManager", "null", "ImageProxy", "null", "Analyzer", "null", "Recorder", "null", "Recording", "null", "OutputFileOptions", "null", "OnImageSavedCallback", "null", "DynamicRange", "null", "CameraInfo", "null", "SessionConfig", "null", "CameraX", "null", "bindToLifecycle", "null", "isExtensionAvailable", "null", "takePicture", "null", "CameraControl", "null", "Camera2CameraInfo", "null", "Camera2CameraControl", "null", "Camera2Interop", "null", "MlKitAnalyzer", "null", "ResolutionSelector", "null", "ResolutionStrategy", "null", "AspectRatioStrategy", "null", "ViewPort", "null", "UseCaseGroup", "null", "CaptureConfig", "null", "ImageOutputConfig", "null", "CameraState", "null", "ZoomState", "null", "TorchState", "null", "FocusMeteringAction", "null", "MeteringPointFactory", "null", "SurfaceOrientedMeteringPointFactory", "null", "DisplayOrientedMeteringPointFactory", "null", "PendingRecording", "null", "QualitySelector", "null", "FallbackStrategy", "null", "VideoEncoderConfig", "null", "AudioConfig", "null", "StreamState", "null", "LifecycleCamera", "null", "CameraEffect", "null", "SurfaceProcessor", "null", "SurfaceOutput", "null", "SurfaceRequest", "null", "Camera2Config", "null", "CameraXConfig", "null", "LifecycleCameraController", "null", "CaptureRequestOptions", "null", "MeteringPoint", "null", "FocusMeteringResult", "null", "TagBundle", "null", "ResolutionFilter", "null", "CameraFilter", "null", "SurfaceProvider", "null", "RecordingStats", "null", "AudioStats", "null", "OutputResults", "null", "ImageCaptureException", "null", "unbindAll", "null", "getAvailableCameraInfos", "null", "setAnalyzer", "null", "clearAnalyzer", "null", "setTargetRotation", "null", "setBackpressureStrategy", "null", "setOutputImageFormat", "null", "setResolutionSelector", "null", "setQualitySelector", "null", "enableTorch", "null", "setZoomRatio", "null", "setLinearZoom", "null", "startFocusAndMetering", "null", "cancelFocusAndMetering", "null", "getCameraControl", "null", "getZoomState", "null", "getTorchState", "null", "setCaptureRequestOption", "null", "clearCaptureRequestOptions", "null", "setSessionCaptureCallback", "null", "setDeviceStateCallback", "null", "requireLensFacing", "null", "addCameraFilter", "null", "createSurfaceProvider", "null", "getMeteringPointFactory", "null", "withAudioEnabled", "null", "withEventListener", "null", "StreamInfo", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("ImageCapture a0 = null; Preview a1 = null; VideoCapture a2 = null; ImageAnalysis a3 = null; CameraSelector a4 = null; ProcessCameraProvider a5 = null; PreviewView a6 = null; ExtensionsManager a7 = null; ImageProxy a8 = null; Analyzer a9 = null; Recorder a10 = null; Recording a11 = null; OutputFileOptions a12 = null; OnImageSavedCallback a13 = null; DynamicRange a14 = null; CameraInfo a15 = null; SessionConfig a16 = null; CameraX a17 = null; bindToLifecycle a18 = null; isExtensionAvailable a19 = null; takePicture a20 = null; CameraControl a21 = null; Camera2CameraInfo a22 = null; Camera2CameraControl a23 = null; Camera2Interop a24 = null; MlKitAnalyzer a25 = null; ResolutionSelector a26 = null; ResolutionStrategy a27 = null; AspectRatioStrategy a28 = null; ViewPort a29 = null; UseCaseGroup a30 = null; CaptureConfig a31 = null; ImageOutputConfig a32 = null; CameraState a33 = null; ZoomState a34 = null; TorchState a35 = null; FocusMeteringAction a36 = null; MeteringPointFactory a37 = null; SurfaceOrientedMeteringPointFactory a38 = null; DisplayOrientedMeteringPointFactory a39 = null; PendingRecording a40 = null; QualitySelector a41 = null; FallbackStrategy a42 = null; VideoEncoderConfig a43 = null; AudioConfig a44 = null; StreamState a45 = null; LifecycleCamera a46 = null; CameraEffect a47 = null; SurfaceProcessor a48 = null; SurfaceOutput a49 = null; SurfaceRequest a50 = null; Camera2Config a51 = null; CameraXConfig a52 = null; LifecycleCameraController a53 = null; CaptureRequestOptions a54 = null; MeteringPoint a55 = null; FocusMeteringResult a56 = null; TagBundle a57 = null; ResolutionFilter a58 = null; CameraFilter a59 = null; SurfaceProvider a60 = null; RecordingStats a61 = null; AudioStats a62 = null; OutputResults a63 = null; ImageCaptureException a64 = null; unbindAll a65 = null; getAvailableCameraInfos a66 = null; setAnalyzer a67 = null; clearAnalyzer a68 = null; setTargetRotation a69 = null; setBackpressureStrategy a70 = null; setOutputImageFormat a71 = null; setResolutionSelector a72 = null; setQualitySelector a73 = null; enableTorch a74 = null; setZoomRatio a75 = null; setLinearZoom a76 = null; startFocusAndMetering a77 = null; cancelFocusAndMetering a78 = null; getCameraControl a79 = null; getZoomState a80 = null; getTorchState a81 = null; setCaptureRequestOption a82 = null; clearCaptureRequestOptions a83 = null; setSessionCaptureCallback a84 = null; setDeviceStateCallback a85 = null; requireLensFacing a86 = null; addCameraFilter a87 = null; createSurfaceProvider a88 = null; getMeteringPointFactory a89 = null; withAudioEnabled a90 = null; withEventListener a91 = null; StreamInfo a92 = null; camera a93 = null; preview a94 = null; camerax a95 = null; android a96 = null; androidx a97 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("ImageCapture a0 = null; Preview a1 = null; VideoCapture a2 = null; ImageAnalysis a3 = null; CameraSelector a4 = null; ProcessCameraProvider a5 = null; PreviewView a6 = null; ExtensionsManager a7 = null; ImageProxy a8 = null; Analyzer a9 = null; Recorder a10 = null; Recording a11 = null; OutputFileOptions a12 = null; OnImageSavedCallback a13 = null; DynamicRange a14 = null; CameraInfo a15 = null; SessionConfig a16 = null; CameraX a17 = null; bindToLifecycle a18 = null; isExtensionAvailable a19 = null; takePicture a20 = null; CameraControl a21 = null; Camera2CameraInfo a22 = null; Camera2CameraControl a23 = null; Camera2Interop a24 = null; MlKitAnalyzer a25 = null; ResolutionSelector a26 = null; ResolutionStrategy a27 = null; AspectRatioStrategy a28 = null; ViewPort a29 = null; UseCaseGroup a30 = null; CaptureConfig a31 = null; ImageOutputConfig a32 = null; CameraState a33 = null; ZoomState a34 = null; TorchState a35 = null; FocusMeteringAction a36 = null; MeteringPointFactory a37 = null; SurfaceOrientedMeteringPointFactory a38 = null; DisplayOrientedMeteringPointFactory a39 = null; PendingRecording a40 = null; QualitySelector a41 = null; FallbackStrategy a42 = null; VideoEncoderConfig a43 = null; AudioConfig a44 = null; StreamState a45 = null; LifecycleCamera a46 = null; CameraEffect a47 = null; SurfaceProcessor a48 = null; SurfaceOutput a49 = null; SurfaceRequest a50 = null; Camera2Config a51 = null; CameraXConfig a52 = null; LifecycleCameraController a53 = null; CaptureRequestOptions a54 = null; MeteringPoint a55 = null; FocusMeteringResult a56 = null; TagBundle a57 = null; ResolutionFilter a58 = null; CameraFilter a59 = null; SurfaceProvider a60 = null; RecordingStats a61 = null; AudioStats a62 = null; OutputResults a63 = null; ImageCaptureException a64 = null; unbindAll a65 = null; getAvailableCameraInfos a66 = null; setAnalyzer a67 = null; clearAnalyzer a68 = null; setTargetRotation a69 = null; setBackpressureStrategy a70 = null; setOutputImageFormat a71 = null; setResolutionSelector a72 = null; setQualitySelector a73 = null; enableTorch a74 = null; setZoomRatio a75 = null; setLinearZoom a76 = null; startFocusAndMetering a77 = null; cancelFocusAndMetering a78 = null; getCameraControl a79 = null; getZoomState a80 = null; getTorchState a81 = null; setCaptureRequestOption a82 = null; clearCaptureRequestOptions a83 = null; setSessionCaptureCallback a84 = null; setDeviceStateCallback a85 = null; requireLensFacing a86 = null; addCameraFilter a87 = null; createSurfaceProvider a88 = null; getMeteringPointFactory a89 = null; withAudioEnabled a90 = null; withEventListener a91 = null; StreamInfo a92 = null; camera a93 = null; preview a94 = null; camerax a95 = null; android a96 = null; androidx a97 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "nightMode", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("cameraControl a0 = null; zoomRatio a1 = null; linearZoom a2 = null; torchEnabled a3 = null; focusMetering a4 = null; meteringPoint a5 = null; resolution a6 = null; quality a7 = null; fallback a8 = null; dynamicRange a9 = null; streamState a10 = null; cameraState a11 = null; surfaceRequest a12 = null; outputResults a13 = null; recordingStats a14 = null; audioStats a15 = null; extensionMode a16 = null; nightMode a17 = null; hdrMode a18 = null; ultraHdr a19 = null; bokeh a20 = null; faceRetouch a21 = null; previewView a22 = null; imageCapture a23 = null; videoCapture a24 = null; imageAnalysis a25 = null; cameraSelector a26 = null; OK a27 = null; ERROR a28 = null; PENDING a29 = null; ACTIVE a30 = null; INACTIVE a31 = null; OPEN a32 = null; CLOSED a33 = null; camera a34 = null; preview a35 = null; camerax a36 = null; android a37 = null; androidx a38 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("cameraControl a0 = null; zoomRatio a1 = null; linearZoom a2 = null; torchEnabled a3 = null; focusMetering a4 = null; meteringPoint a5 = null; resolution a6 = null; quality a7 = null; fallback a8 = null; dynamicRange a9 = null; streamState a10 = null; cameraState a11 = null; surfaceRequest a12 = null; outputResults a13 = null; recordingStats a14 = null; audioStats a15 = null; extensionMode a16 = null; nightMode a17 = null; hdrMode a18 = null; ultraHdr a19 = null; bokeh a20 = null; faceRetouch a21 = null; previewView a22 = null; imageCapture a23 = null; videoCapture a24 = null; imageAnalysis a25 = null; cameraSelector a26 = null; OK a27 = null; ERROR a28 = null; PENDING a29 = null; ACTIVE a30 = null; INACTIVE a31 = null; OPEN a32 = null; CLOSED a33 = null; camera a34 = null; preview a35 = null; camerax a36 = null; android a37 = null; androidx a38 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "ImageCapture", "null", "val", "Preview", "null", "val", "VideoCapture", "null", "val", "ImageAnalysis", "null", "val", "CameraSelector", "null", "val", "ProcessCameraProvider", "null", "val", "PreviewView", "null", "val", "ExtensionsManager", "null", "val", "ImageProxy", "null", "val", "Analyzer", "null", "val", "Recorder", "null", "val", "Recording", "null", "val", "OutputFileOptions", "null", "val", "OnImageSavedCallback", "null", "val", "DynamicRange", "null", "val", "CameraInfo", "null", "val", "SessionConfig", "null", "val", "CameraX", "null", "val", "bindToLifecycle", "null", "val", "isExtensionAvailable", "null", "val", "takePicture", "null", "val", "CameraControl", "null", "val", "Camera2CameraInfo", "null", "val", "Camera2CameraControl", "null", "val", "Camera2Interop", "null", "val", "MlKitAnalyzer", "null", "val", "ResolutionSelector", "null", "val", "ResolutionStrategy", "null", "val", "AspectRatioStrategy", "null", "val", "ViewPort", "null", "val", "UseCaseGroup", "null", "val", "CaptureConfig", "null", "val", "ImageOutputConfig", "null", "val", "CameraState", "null", "val", "ZoomState", "null", "val", "TorchState", "null", "val", "FocusMeteringAction", "null", "val", "MeteringPointFactory", "null", "val", "SurfaceOrientedMeteringPointFactory", "null", "val", "DisplayOrientedMeteringPointFactory", "null", "val", "PendingRecording", "null", "val", "QualitySelector", "null", "val", "FallbackStrategy", "null", "val", "VideoEncoderConfig", "null", "val", "AudioConfig", "null", "val", "StreamState", "null", "val", "LifecycleCamera", "null", "val", "CameraEffect", "null", "val", "SurfaceProcessor", "null", "val", "SurfaceOutput", "null", "val", "SurfaceRequest", "null", "val", "Camera2Config", "null", "val", "CameraXConfig", "null", "val", "LifecycleCameraController", "null", "val", "CaptureRequestOptions", "null", "val", "MeteringPoint", "null", "val", "FocusMeteringResult", "null", "val", "TagBundle", "null", "val", "ResolutionFilter", "null", "val", "CameraFilter", "null", "val", "SurfaceProvider", "null", "val", "RecordingStats", "null", "val", "AudioStats", "null", "val", "OutputResults", "null", "val", "ImageCaptureException", "null", "val", "unbindAll", "null", "val", "getAvailableCameraInfos", "null", "val", "setAnalyzer", "null", "val", "clearAnalyzer", "null", "val", "setTargetRotation", "null", "val", "setBackpressureStrategy", "null", "val", "setOutputImageFormat", "null", "val", "setResolutionSelector", "null", "val", "setQualitySelector", "null", "val", "enableTorch", "null", "val", "setZoomRatio", "null", "val", "setLinearZoom", "null", "val", "startFocusAndMetering", "null", "val", "cancelFocusAndMetering", "null", "val", "getCameraControl", "null", "val", "getZoomState", "null", "val", "getTorchState", "null", "val", "setCaptureRequestOption", "null", "val", "clearCaptureRequestOptions", "null", "val", "setSessionCaptureCallback", "null", "val", "setDeviceStateCallback", "null", "val", "requireLensFacing", "null", "val", "addCameraFilter", "null", "val", "createSurfaceProvider", "null", "val", "getMeteringPointFactory", "null", "val", "withAudioEnabled", "null", "val", "withEventListener", "null", "val", "StreamInfo", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: ImageCapture = null; val a1: Preview = null; val a2: VideoCapture = null; val a3: ImageAnalysis = null; val a4: CameraSelector = null; val a5: ProcessCameraProvider = null; val a6: PreviewView = null; val a7: ExtensionsManager = null; val a8: ImageProxy = null; val a9: Analyzer = null; val a10: Recorder = null; val a11: Recording = null; val a12: OutputFileOptions = null; val a13: OnImageSavedCallback = null; val a14: DynamicRange = null; val a15: CameraInfo = null; val a16: SessionConfig = null; val a17: CameraX = null; val a18: bindToLifecycle = null; val a19: isExtensionAvailable = null; val a20: takePicture = null; val a21: CameraControl = null; val a22: Camera2CameraInfo = null; val a23: Camera2CameraControl = null; val a24: Camera2Interop = null; val a25: MlKitAnalyzer = null; val a26: ResolutionSelector = null; val a27: ResolutionStrategy = null; val a28: AspectRatioStrategy = null; val a29: ViewPort = null; val a30: UseCaseGroup = null; val a31: CaptureConfig = null; val a32: ImageOutputConfig = null; val a33: CameraState = null; val a34: ZoomState = null; val a35: TorchState = null; val a36: FocusMeteringAction = null; val a37: MeteringPointFactory = null; val a38: SurfaceOrientedMeteringPointFactory = null; val a39: DisplayOrientedMeteringPointFactory = null; val a40: PendingRecording = null; val a41: QualitySelector = null; val a42: FallbackStrategy = null; val a43: VideoEncoderConfig = null; val a44: AudioConfig = null; val a45: StreamState = null; val a46: LifecycleCamera = null; val a47: CameraEffect = null; val a48: SurfaceProcessor = null; val a49: SurfaceOutput = null; val a50: SurfaceRequest = null; val a51: Camera2Config = null; val a52: CameraXConfig = null; val a53: LifecycleCameraController = null; val a54: CaptureRequestOptions = null; val a55: MeteringPoint = null; val a56: FocusMeteringResult = null; val a57: TagBundle = null; val a58: ResolutionFilter = null; val a59: CameraFilter = null; val a60: SurfaceProvider = null; val a61: RecordingStats = null; val a62: AudioStats = null; val a63: OutputResults = null; val a64: ImageCaptureException = null; val a65: unbindAll = null; val a66: getAvailableCameraInfos = null; val a67: setAnalyzer = null; val a68: clearAnalyzer = null; val a69: setTargetRotation = null; val a70: setBackpressureStrategy = null; val a71: setOutputImageFormat = null; val a72: setResolutionSelector = null; val a73: setQualitySelector = null; val a74: enableTorch = null; val a75: setZoomRatio = null; val a76: setLinearZoom = null; val a77: startFocusAndMetering = null; val a78: cancelFocusAndMetering = null; val a79: getCameraControl = null; val a80: getZoomState = null; val a81: getTorchState = null; val a82: setCaptureRequestOption = null; val a83: clearCaptureRequestOptions = null; val a84: setSessionCaptureCallback = null; val a85: setDeviceStateCallback = null; val a86: requireLensFacing = null; val a87: addCameraFilter = null; val a88: createSurfaceProvider = null; val a89: getMeteringPointFactory = null; val a90: withAudioEnabled = null; val a91: withEventListener = null; val a92: StreamInfo = null; val a93: camera = null; val a94: preview = null; val a95: camerax = null; val a96: android = null; val a97: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ImageCapture = null; val a1: Preview = null; val a2: VideoCapture = null; val a3: ImageAnalysis = null; val a4: CameraSelector = null; val a5: ProcessCameraProvider = null; val a6: PreviewView = null; val a7: ExtensionsManager = null; val a8: ImageProxy = null; val a9: Analyzer = null; val a10: Recorder = null; val a11: Recording = null; val a12: OutputFileOptions = null; val a13: OnImageSavedCallback = null; val a14: DynamicRange = null; val a15: CameraInfo = null; val a16: SessionConfig = null; val a17: CameraX = null; val a18: bindToLifecycle = null; val a19: isExtensionAvailable = null; val a20: takePicture = null; val a21: CameraControl = null; val a22: Camera2CameraInfo = null; val a23: Camera2CameraControl = null; val a24: Camera2Interop = null; val a25: MlKitAnalyzer = null; val a26: ResolutionSelector = null; val a27: ResolutionStrategy = null; val a28: AspectRatioStrategy = null; val a29: ViewPort = null; val a30: UseCaseGroup = null; val a31: CaptureConfig = null; val a32: ImageOutputConfig = null; val a33: CameraState = null; val a34: ZoomState = null; val a35: TorchState = null; val a36: FocusMeteringAction = null; val a37: MeteringPointFactory = null; val a38: SurfaceOrientedMeteringPointFactory = null; val a39: DisplayOrientedMeteringPointFactory = null; val a40: PendingRecording = null; val a41: QualitySelector = null; val a42: FallbackStrategy = null; val a43: VideoEncoderConfig = null; val a44: AudioConfig = null; val a45: StreamState = null; val a46: LifecycleCamera = null; val a47: CameraEffect = null; val a48: SurfaceProcessor = null; val a49: SurfaceOutput = null; val a50: SurfaceRequest = null; val a51: Camera2Config = null; val a52: CameraXConfig = null; val a53: LifecycleCameraController = null; val a54: CaptureRequestOptions = null; val a55: MeteringPoint = null; val a56: FocusMeteringResult = null; val a57: TagBundle = null; val a58: ResolutionFilter = null; val a59: CameraFilter = null; val a60: SurfaceProvider = null; val a61: RecordingStats = null; val a62: AudioStats = null; val a63: OutputResults = null; val a64: ImageCaptureException = null; val a65: unbindAll = null; val a66: getAvailableCameraInfos = null; val a67: setAnalyzer = null; val a68: clearAnalyzer = null; val a69: setTargetRotation = null; val a70: setBackpressureStrategy = null; val a71: setOutputImageFormat = null; val a72: setResolutionSelector = null; val a73: setQualitySelector = null; val a74: enableTorch = null; val a75: setZoomRatio = null; val a76: setLinearZoom = null; val a77: startFocusAndMetering = null; val a78: cancelFocusAndMetering = null; val a79: getCameraControl = null; val a80: getZoomState = null; val a81: getTorchState = null; val a82: setCaptureRequestOption = null; val a83: clearCaptureRequestOptions = null; val a84: setSessionCaptureCallback = null; val a85: setDeviceStateCallback = null; val a86: requireLensFacing = null; val a87: addCameraFilter = null; val a88: createSurfaceProvider = null; val a89: getMeteringPointFactory = null; val a90: withAudioEnabled = null; val a91: withEventListener = null; val a92: StreamInfo = null; val a93: camera = null; val a94: preview = null; val a95: camerax = null; val a96: android = null; val a97: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "nightMode", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "PENDING", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: cameraControl = null; val a1: zoomRatio = null; val a2: linearZoom = null; val a3: torchEnabled = null; val a4: focusMetering = null; val a5: meteringPoint = null; val a6: resolution = null; val a7: quality = null; val a8: fallback = null; val a9: dynamicRange = null; val a10: streamState = null; val a11: cameraState = null; val a12: surfaceRequest = null; val a13: outputResults = null; val a14: recordingStats = null; val a15: audioStats = null; val a16: extensionMode = null; val a17: nightMode = null; val a18: hdrMode = null; val a19: ultraHdr = null; val a20: bokeh = null; val a21: faceRetouch = null; val a22: previewView = null; val a23: imageCapture = null; val a24: videoCapture = null; val a25: imageAnalysis = null; val a26: cameraSelector = null; val a27: OK = null; val a28: ERROR = null; val a29: PENDING = null; val a30: ACTIVE = null; val a31: INACTIVE = null; val a32: OPEN = null; val a33: CLOSED = null; val a34: camera = null; val a35: preview = null; val a36: camerax = null; val a37: android = null; val a38: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: cameraControl = null; val a1: zoomRatio = null; val a2: linearZoom = null; val a3: torchEnabled = null; val a4: focusMetering = null; val a5: meteringPoint = null; val a6: resolution = null; val a7: quality = null; val a8: fallback = null; val a9: dynamicRange = null; val a10: streamState = null; val a11: cameraState = null; val a12: surfaceRequest = null; val a13: outputResults = null; val a14: recordingStats = null; val a15: audioStats = null; val a16: extensionMode = null; val a17: nightMode = null; val a18: hdrMode = null; val a19: ultraHdr = null; val a20: bokeh = null; val a21: faceRetouch = null; val a22: previewView = null; val a23: imageCapture = null; val a24: videoCapture = null; val a25: imageAnalysis = null; val a26: cameraSelector = null; val a27: OK = null; val a28: ERROR = null; val a29: PENDING = null; val a30: ACTIVE = null; val a31: INACTIVE = null; val a32: OPEN = null; val a33: CLOSED = null; val a34: camera = null; val a35: preview = null; val a36: camerax = null; val a37: android = null; val a38: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun camerax430JsSwiftGroovyObjc() {
        // v0.1.430 camerax audit: JS CameraControl stays plain and window dyes as before, Swift SKProduct dyes as before, Groovy CameraControl dyes, ObjC SKProduct dyes as before.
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
            keywords("const a0 = CameraControl; const a1 = window; const a2 = navigator; const a3 = camera; const a4 = camerax; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = CameraControl; const a1 = window; const a2 = navigator; const a3 = camera; const a4 = camerax; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = CameraControl; const a1 = window; const a2 = navigator; const a3 = camera; const a4 = camerax; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = CameraControl; const a1 = window; const a2 = navigator; const a3 = camera; const a4 = camerax; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: CameraControl = x; let a1: window = x; let a2: navigator = x; let a3: camera = x; let a4: camerax = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: CameraControl = x; let a1: window = x; let a2: navigator = x; let a3: camera = x; let a4: camerax = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: CameraControl = x; let a1: window = x; let a2: navigator = x; let a3: camera = x; let a4: camerax = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: CameraControl = x; let a1: window = x; let a2: navigator = x; let a3: camera = x; let a4: camerax = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "SKProduct", "var", "SKPaymentQueue", "var", "var", "var", "let", "true"),
            keywords("var a0: SKProduct = x; var a1: SKPaymentQueue = x; var a2: CameraControl = x; var a3: foundation = x; var a4: camera = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SKProduct = x; var a1: SKPaymentQueue = x; var a2: CameraControl = x; var a3: foundation = x; var a4: camera = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "SKProduct", "var", "SKPaymentQueue", "var", "var", "var", "let", "true"),
            keywords("var a0: SKProduct = x; var a1: SKPaymentQueue = x; var a2: CameraControl = x; var a3: foundation = x; var a4: camera = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SKProduct = x; var a1: SKPaymentQueue = x; var a2: CameraControl = x; var a3: foundation = x; var a4: camera = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("ImageCapture", "null", "Preview", "null", "VideoCapture", "null", "ImageAnalysis", "null", "CameraSelector", "null", "ProcessCameraProvider", "null", "PreviewView", "null", "ExtensionsManager", "null", "ImageProxy", "null", "Analyzer", "null", "Recorder", "null", "Recording", "null", "OutputFileOptions", "null", "OnImageSavedCallback", "null", "DynamicRange", "null", "CameraInfo", "null", "SessionConfig", "null", "CameraX", "null", "bindToLifecycle", "null", "isExtensionAvailable", "null", "takePicture", "null", "CameraControl", "null", "Camera2CameraInfo", "null", "Camera2CameraControl", "null", "Camera2Interop", "null", "MlKitAnalyzer", "null", "ResolutionSelector", "null", "ResolutionStrategy", "null", "AspectRatioStrategy", "null", "ViewPort", "null", "UseCaseGroup", "null", "CaptureConfig", "null", "ImageOutputConfig", "null", "CameraState", "null", "ZoomState", "null", "TorchState", "null", "FocusMeteringAction", "null", "MeteringPointFactory", "null", "SurfaceOrientedMeteringPointFactory", "null", "DisplayOrientedMeteringPointFactory", "null", "PendingRecording", "null", "QualitySelector", "null", "FallbackStrategy", "null", "VideoEncoderConfig", "null", "AudioConfig", "null", "StreamState", "null", "LifecycleCamera", "null", "CameraEffect", "null", "SurfaceProcessor", "null", "SurfaceOutput", "null", "SurfaceRequest", "null", "Camera2Config", "null", "CameraXConfig", "null", "LifecycleCameraController", "null", "CaptureRequestOptions", "null", "MeteringPoint", "null", "FocusMeteringResult", "null", "TagBundle", "null", "ResolutionFilter", "null", "CameraFilter", "null", "SurfaceProvider", "null", "RecordingStats", "null", "AudioStats", "null", "OutputResults", "null", "ImageCaptureException", "null", "unbindAll", "null", "getAvailableCameraInfos", "null", "setAnalyzer", "null", "clearAnalyzer", "null", "setTargetRotation", "null", "setBackpressureStrategy", "null", "setOutputImageFormat", "null", "setResolutionSelector", "null", "setQualitySelector", "null", "enableTorch", "null", "setZoomRatio", "null", "setLinearZoom", "null", "startFocusAndMetering", "null", "cancelFocusAndMetering", "null", "getCameraControl", "null", "getZoomState", "null", "getTorchState", "null", "setCaptureRequestOption", "null", "clearCaptureRequestOptions", "null", "setSessionCaptureCallback", "null", "setDeviceStateCallback", "null", "requireLensFacing", "null", "addCameraFilter", "null", "createSurfaceProvider", "null", "getMeteringPointFactory", "null", "withAudioEnabled", "null", "withEventListener", "null", "StreamInfo", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("ImageCapture a0 = null; Preview a1 = null; VideoCapture a2 = null; ImageAnalysis a3 = null; CameraSelector a4 = null; ProcessCameraProvider a5 = null; PreviewView a6 = null; ExtensionsManager a7 = null; ImageProxy a8 = null; Analyzer a9 = null; Recorder a10 = null; Recording a11 = null; OutputFileOptions a12 = null; OnImageSavedCallback a13 = null; DynamicRange a14 = null; CameraInfo a15 = null; SessionConfig a16 = null; CameraX a17 = null; bindToLifecycle a18 = null; isExtensionAvailable a19 = null; takePicture a20 = null; CameraControl a21 = null; Camera2CameraInfo a22 = null; Camera2CameraControl a23 = null; Camera2Interop a24 = null; MlKitAnalyzer a25 = null; ResolutionSelector a26 = null; ResolutionStrategy a27 = null; AspectRatioStrategy a28 = null; ViewPort a29 = null; UseCaseGroup a30 = null; CaptureConfig a31 = null; ImageOutputConfig a32 = null; CameraState a33 = null; ZoomState a34 = null; TorchState a35 = null; FocusMeteringAction a36 = null; MeteringPointFactory a37 = null; SurfaceOrientedMeteringPointFactory a38 = null; DisplayOrientedMeteringPointFactory a39 = null; PendingRecording a40 = null; QualitySelector a41 = null; FallbackStrategy a42 = null; VideoEncoderConfig a43 = null; AudioConfig a44 = null; StreamState a45 = null; LifecycleCamera a46 = null; CameraEffect a47 = null; SurfaceProcessor a48 = null; SurfaceOutput a49 = null; SurfaceRequest a50 = null; Camera2Config a51 = null; CameraXConfig a52 = null; LifecycleCameraController a53 = null; CaptureRequestOptions a54 = null; MeteringPoint a55 = null; FocusMeteringResult a56 = null; TagBundle a57 = null; ResolutionFilter a58 = null; CameraFilter a59 = null; SurfaceProvider a60 = null; RecordingStats a61 = null; AudioStats a62 = null; OutputResults a63 = null; ImageCaptureException a64 = null; unbindAll a65 = null; getAvailableCameraInfos a66 = null; setAnalyzer a67 = null; clearAnalyzer a68 = null; setTargetRotation a69 = null; setBackpressureStrategy a70 = null; setOutputImageFormat a71 = null; setResolutionSelector a72 = null; setQualitySelector a73 = null; enableTorch a74 = null; setZoomRatio a75 = null; setLinearZoom a76 = null; startFocusAndMetering a77 = null; cancelFocusAndMetering a78 = null; getCameraControl a79 = null; getZoomState a80 = null; getTorchState a81 = null; setCaptureRequestOption a82 = null; clearCaptureRequestOptions a83 = null; setSessionCaptureCallback a84 = null; setDeviceStateCallback a85 = null; requireLensFacing a86 = null; addCameraFilter a87 = null; createSurfaceProvider a88 = null; getMeteringPointFactory a89 = null; withAudioEnabled a90 = null; withEventListener a91 = null; StreamInfo a92 = null; camera a93 = null; preview a94 = null; camerax a95 = null; android a96 = null; androidx a97 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("ImageCapture a0 = null; Preview a1 = null; VideoCapture a2 = null; ImageAnalysis a3 = null; CameraSelector a4 = null; ProcessCameraProvider a5 = null; PreviewView a6 = null; ExtensionsManager a7 = null; ImageProxy a8 = null; Analyzer a9 = null; Recorder a10 = null; Recording a11 = null; OutputFileOptions a12 = null; OnImageSavedCallback a13 = null; DynamicRange a14 = null; CameraInfo a15 = null; SessionConfig a16 = null; CameraX a17 = null; bindToLifecycle a18 = null; isExtensionAvailable a19 = null; takePicture a20 = null; CameraControl a21 = null; Camera2CameraInfo a22 = null; Camera2CameraControl a23 = null; Camera2Interop a24 = null; MlKitAnalyzer a25 = null; ResolutionSelector a26 = null; ResolutionStrategy a27 = null; AspectRatioStrategy a28 = null; ViewPort a29 = null; UseCaseGroup a30 = null; CaptureConfig a31 = null; ImageOutputConfig a32 = null; CameraState a33 = null; ZoomState a34 = null; TorchState a35 = null; FocusMeteringAction a36 = null; MeteringPointFactory a37 = null; SurfaceOrientedMeteringPointFactory a38 = null; DisplayOrientedMeteringPointFactory a39 = null; PendingRecording a40 = null; QualitySelector a41 = null; FallbackStrategy a42 = null; VideoEncoderConfig a43 = null; AudioConfig a44 = null; StreamState a45 = null; LifecycleCamera a46 = null; CameraEffect a47 = null; SurfaceProcessor a48 = null; SurfaceOutput a49 = null; SurfaceRequest a50 = null; Camera2Config a51 = null; CameraXConfig a52 = null; LifecycleCameraController a53 = null; CaptureRequestOptions a54 = null; MeteringPoint a55 = null; FocusMeteringResult a56 = null; TagBundle a57 = null; ResolutionFilter a58 = null; CameraFilter a59 = null; SurfaceProvider a60 = null; RecordingStats a61 = null; AudioStats a62 = null; OutputResults a63 = null; ImageCaptureException a64 = null; unbindAll a65 = null; getAvailableCameraInfos a66 = null; setAnalyzer a67 = null; clearAnalyzer a68 = null; setTargetRotation a69 = null; setBackpressureStrategy a70 = null; setOutputImageFormat a71 = null; setResolutionSelector a72 = null; setQualitySelector a73 = null; enableTorch a74 = null; setZoomRatio a75 = null; setLinearZoom a76 = null; startFocusAndMetering a77 = null; cancelFocusAndMetering a78 = null; getCameraControl a79 = null; getZoomState a80 = null; getTorchState a81 = null; setCaptureRequestOption a82 = null; clearCaptureRequestOptions a83 = null; setSessionCaptureCallback a84 = null; setDeviceStateCallback a85 = null; requireLensFacing a86 = null; addCameraFilter a87 = null; createSurfaceProvider a88 = null; getMeteringPointFactory a89 = null; withAudioEnabled a90 = null; withEventListener a91 = null; StreamInfo a92 = null; camera a93 = null; preview a94 = null; camerax a95 = null; android a96 = null; androidx a97 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "nightMode", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("cameraControl a0 = null; zoomRatio a1 = null; linearZoom a2 = null; torchEnabled a3 = null; focusMetering a4 = null; meteringPoint a5 = null; resolution a6 = null; quality a7 = null; fallback a8 = null; dynamicRange a9 = null; streamState a10 = null; cameraState a11 = null; surfaceRequest a12 = null; outputResults a13 = null; recordingStats a14 = null; audioStats a15 = null; extensionMode a16 = null; nightMode a17 = null; hdrMode a18 = null; ultraHdr a19 = null; bokeh a20 = null; faceRetouch a21 = null; previewView a22 = null; imageCapture a23 = null; videoCapture a24 = null; imageAnalysis a25 = null; cameraSelector a26 = null; OK a27 = null; ERROR a28 = null; PENDING a29 = null; ACTIVE a30 = null; INACTIVE a31 = null; OPEN a32 = null; CLOSED a33 = null; camera a34 = null; preview a35 = null; camerax a36 = null; android a37 = null; androidx a38 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("cameraControl a0 = null; zoomRatio a1 = null; linearZoom a2 = null; torchEnabled a3 = null; focusMetering a4 = null; meteringPoint a5 = null; resolution a6 = null; quality a7 = null; fallback a8 = null; dynamicRange a9 = null; streamState a10 = null; cameraState a11 = null; surfaceRequest a12 = null; outputResults a13 = null; recordingStats a14 = null; audioStats a15 = null; extensionMode a16 = null; nightMode a17 = null; hdrMode a18 = null; ultraHdr a19 = null; bokeh a20 = null; faceRetouch a21 = null; previewView a22 = null; imageCapture a23 = null; videoCapture a24 = null; imageAnalysis a25 = null; cameraSelector a26 = null; OK a27 = null; ERROR a28 = null; PENDING a29 = null; ACTIVE a30 = null; INACTIVE a31 = null; OPEN a32 = null; CLOSED a33 = null; camera a34 = null; preview a35 = null; camerax a36 = null; android a37 = null; androidx a38 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("SKProduct", "nil", "SKPaymentQueue", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SKProduct *a0 = nil; SKPaymentQueue *a1 = nil; CameraControl *a2 = nil; foundation *a3 = nil; camera *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SKProduct *a0 = nil; SKPaymentQueue *a1 = nil; CameraControl *a2 = nil; foundation *a3 = nil; camera *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("SKProduct", "nil", "SKPaymentQueue", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SKProduct *a0 = nil; SKPaymentQueue *a1 = nil; CameraControl *a2 = nil; foundation *a3 = nil; camera *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SKProduct *a0 = nil; SKPaymentQueue *a1 = nil; CameraControl *a2 = nil; foundation *a3 = nil; camera *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun camerax430DartCsHtmlPythonConfirm() {
        // v0.1.430 camerax audit: Dart InAppPurchase dyes as before and CameraControl stays plain, C# Fitness dyes as before; HTML data-camerax and firebase dye as before, Python CameraControl stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "InAppPurchase", "var", "PurchaseDetails", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: InAppPurchase = x; var a1: PurchaseDetails = x; var a2: CameraControl = x; var a3: flutter = x; var a4: dart = x; var a5: camera = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: InAppPurchase = x; var a1: PurchaseDetails = x; var a2: CameraControl = x; var a3: flutter = x; var a4: dart = x; var a5: camera = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "InAppPurchase", "var", "PurchaseDetails", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: InAppPurchase = x; var a1: PurchaseDetails = x; var a2: CameraControl = x; var a3: flutter = x; var a4: dart = x; var a5: camera = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: InAppPurchase = x; var a1: PurchaseDetails = x; var a2: CameraControl = x; var a3: flutter = x; var a4: dart = x; var a5: camera = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("Fitness", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Fitness a0 = null; FileOpenPicker a1 = null; CameraControl a2 = null; windows a3 = null; system a4 = null; camera a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Fitness a0 = null; FileOpenPicker a1 = null; CameraControl a2 = null; windows a3 = null; system a4 = null; camera a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("Fitness", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Fitness a0 = null; FileOpenPicker a1 = null; CameraControl a2 = null; windows a3 = null; system a4 = null; camera a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Fitness a0 = null; FileOpenPicker a1 = null; CameraControl a2 = null; windows a3 = null; system a4 = null; camera a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-camerax", "camerax", "</div", "<script", "</script"),
            keywords("<div data-camerax=\"secret\" camerax=\"x\"></div><script>const a = camerax;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-camerax=\"secret\" camerax=\"x\"></div><script>const a = camerax;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-camerax", "camerax", "</div", "<script", "</script"),
            keywords("<div data-camerax=\"secret\" camerax=\"x\"></div><script>const a = camerax;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-camerax=\"secret\" camerax=\"x\"></div><script>const a = camerax;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = CameraControl\nb = camerax\nc = camera\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CameraControl\nb = camerax\nc = camera\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = CameraControl\nb = camerax\nc = camera\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CameraControl\nb = camerax\nc = camera\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: CameraScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: CameraScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 430\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 430\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 430\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 430\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = CameraScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CameraScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 430; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 430; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 430\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 430\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 430\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 430\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 430; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 430; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 430; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 430; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: CameraScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: CameraScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 430\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 430\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 430\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 430\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = CameraScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CameraScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 430; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 430; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 430\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 430\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 430\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 430\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 430; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 430; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 430; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 430; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("CameraScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("CameraScreen true", SyntaxLanguage.PLAIN)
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
            keywords("CameraScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("CameraScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
