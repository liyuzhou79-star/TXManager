package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageStylusTest: stylus audit tests in
 * v0.1.363 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageStylusTest {

    @Test
    fun stylus363KotlinJavaJs() {
        // v0.1.363 stylus audit: Kotlin InkStrokeModeler and getToolType, Java MotionEventPredictor, JS pointerrawupdate, MotionEvent dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "MotionEvent", "val", "PointerCoords", "val", "PointerProperties", "val", "PointerEvent", "val", "PointerType", "val", "PointerId", "val", "InputDevice", "val", "MotionRange", "val", "DigitalInkRecognizer", "val", "InkStrokeModeler", "val", "StrokeModelerParams", "val", "WobbleSmoother", "val", "PositionModeler", "val", "StylusStateModeler", "val", "StrokeInput", "val", "StrokeInputBatch", "val", "ImmutableStrokeInputBatch", "val", "MutableStrokeInputBatch", "val", "MotionEventPredictor", "val", "InProgressStrokes", "val", "InProgressStroke", "val", "InProgressStrokesView", "val", "InProgressStrokesFinishedListener", "val", "LatencyDataCallback", "val", "BrushFamily", "val", "BrushPaint", "val", "BrushCoat", "val", "StockBrushes", "val", "InputToolType", "val", "SelfOverlap", "val", "CanvasStrokeRenderer", "val", "GlStrokeRenderer", "val", "StrokeRenderer", "val", "FrontBufferRenderer", "val", "CanvasFrontBufferRenderer", "val", "GLFrontBufferRenderer", "val", "MultiBufferInputConsumer", "val", "HandwritingInitiator", "val", "DigitalInkRecognizerOptions", "val", "DigitalInkRecognitionModel", "val", "DigitalInkRecognitionModelIdentifier", "val", "RecognitionCandidate", "val", "StrokeBuilder", "val", "ExperimentalInkCustomShapeWorkflowApi", "val", "BrushBehavior", "val", "TargetNode", "val", "EasingFunction", "val", "ColorFunction", "val", "TextureBitmapStore", "val", "PartitionedMesh", "val", "MeshFormat", "val", "ImmutableVec", "val", "MutableVec", "val", "ImmutableBox", "val", "MutableBox", "val", "AffineTransform", "val", "Parallelogram", "val", "ImmutableParallelogram", "val", "getToolType", "val", "getToolMajor", "val", "getToolMinor", "val", "getHistoricalToolMajor", "val", "getHistoricalToolMinor", "val", "getPressure", "val", "getOrientation", "val", "getAxisValue", "val", "getButtonState", "val", "getMotionRange", "val", "hasSource", "val", "supportsSource", "val", "startStylusHandwriting", "val", "isStylusHandwritingAvailable", "val", "startHandwriting", "val", "setHandwritingBoundsOffsets", "val", "setHandwritingDelegatorCallback", "val", "setHandwritingDelegateFlags", "val", "val", "val", "TOOL_TYPE_STYLUS", "val", "TOOL_TYPE_ERASER", "val", "TOOL_TYPE_FINGER", "val", "TOOL_TYPE_MOUSE", "val", "AXIS_TILT", "val", "AXIS_PRESSURE", "val", "AXIS_ORIENTATION", "val", "AXIS_DISTANCE", "val", "BUTTON_STYLUS_PRIMARY", "val", "BUTTON_STYLUS_SECONDARY", "val", "ACTION_HOVER_ENTER", "val", "ACTION_HOVER_EXIT", "val", "ACTION_HOVER_MOVE", "val", "SOURCE_STYLUS", "val", "SOURCE_BLUETOOTH_STYLUS", "val", "SOURCE_TOUCHSCREEN", "val", "SOURCE_MOUSE", "val", "SOURCE_TOUCHPAD", "val", "HANDWRITING_DELEGATE_FLAG_HOME_DELEGATOR_ALLOWED", "val", "HANDWRITING_DELEGATE_FLAG_NO_IME", "val", "val", "val", "val", "val", "val", "val", "Canvas", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: MotionEvent = x; val a1: PointerCoords = x; val a2: PointerProperties = x; val a3: PointerEvent = x; val a4: PointerType = x; val a5: PointerId = x; val a6: InputDevice = x; val a7: MotionRange = x; val a8: DigitalInkRecognizer = x; val a9: InkStrokeModeler = x; val a10: StrokeModelerParams = x; val a11: WobbleSmoother = x; val a12: PositionModeler = x; val a13: StylusStateModeler = x; val a14: StrokeInput = x; val a15: StrokeInputBatch = x; val a16: ImmutableStrokeInputBatch = x; val a17: MutableStrokeInputBatch = x; val a18: MotionEventPredictor = x; val a19: InProgressStrokes = x; val a20: InProgressStroke = x; val a21: InProgressStrokesView = x; val a22: InProgressStrokesFinishedListener = x; val a23: LatencyDataCallback = x; val a24: BrushFamily = x; val a25: BrushPaint = x; val a26: BrushCoat = x; val a27: StockBrushes = x; val a28: InputToolType = x; val a29: SelfOverlap = x; val a30: CanvasStrokeRenderer = x; val a31: GlStrokeRenderer = x; val a32: StrokeRenderer = x; val a33: FrontBufferRenderer = x; val a34: CanvasFrontBufferRenderer = x; val a35: GLFrontBufferRenderer = x; val a36: MultiBufferInputConsumer = x; val a37: HandwritingInitiator = x; val a38: DigitalInkRecognizerOptions = x; val a39: DigitalInkRecognitionModel = x; val a40: DigitalInkRecognitionModelIdentifier = x; val a41: RecognitionCandidate = x; val a42: StrokeBuilder = x; val a43: ExperimentalInkCustomShapeWorkflowApi = x; val a44: BrushBehavior = x; val a45: TargetNode = x; val a46: EasingFunction = x; val a47: ColorFunction = x; val a48: TextureBitmapStore = x; val a49: PartitionedMesh = x; val a50: MeshFormat = x; val a51: ImmutableVec = x; val a52: MutableVec = x; val a53: ImmutableBox = x; val a54: MutableBox = x; val a55: AffineTransform = x; val a56: Parallelogram = x; val a57: ImmutableParallelogram = x; val a58: getToolType = x; val a59: getToolMajor = x; val a60: getToolMinor = x; val a61: getHistoricalToolMajor = x; val a62: getHistoricalToolMinor = x; val a63: getPressure = x; val a64: getOrientation = x; val a65: getAxisValue = x; val a66: getButtonState = x; val a67: getMotionRange = x; val a68: hasSource = x; val a69: supportsSource = x; val a70: startStylusHandwriting = x; val a71: isStylusHandwritingAvailable = x; val a72: startHandwriting = x; val a73: setHandwritingBoundsOffsets = x; val a74: setHandwritingDelegatorCallback = x; val a75: setHandwritingDelegateFlags = x; val a76: record = x; val a77: predict = x; val a78: TOOL_TYPE_STYLUS = x; val a79: TOOL_TYPE_ERASER = x; val a80: TOOL_TYPE_FINGER = x; val a81: TOOL_TYPE_MOUSE = x; val a82: AXIS_TILT = x; val a83: AXIS_PRESSURE = x; val a84: AXIS_ORIENTATION = x; val a85: AXIS_DISTANCE = x; val a86: BUTTON_STYLUS_PRIMARY = x; val a87: BUTTON_STYLUS_SECONDARY = x; val a88: ACTION_HOVER_ENTER = x; val a89: ACTION_HOVER_EXIT = x; val a90: ACTION_HOVER_MOVE = x; val a91: SOURCE_STYLUS = x; val a92: SOURCE_BLUETOOTH_STYLUS = x; val a93: SOURCE_TOUCHSCREEN = x; val a94: SOURCE_MOUSE = x; val a95: SOURCE_TOUCHPAD = x; val a96: HANDWRITING_DELEGATE_FLAG_HOME_DELEGATOR_ALLOWED = x; val a97: HANDWRITING_DELEGATE_FLAG_NO_IME = x; val a98: Ink = x; val a99: Stroke = x; val a100: Brush = x; val a101: Pencil = x; val a102: Stylus = x; val a103: Eraser = x; val a104: Canvas = x; val a105: pressure = x; val a106: tilt = x; val a107: hover = x; val a108: androidx = x; val a109: ink = x; val a110: stylus = x; val a111: pencil = x; val a112: handwriting = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MotionEvent = x; val a1: PointerCoords = x; val a2: PointerProperties = x; val a3: PointerEvent = x; val a4: PointerType = x; val a5: PointerId = x; val a6: InputDevice = x; val a7: MotionRange = x; val a8: DigitalInkRecognizer = x; val a9: InkStrokeModeler = x; val a10: StrokeModelerParams = x; val a11: WobbleSmoother = x; val a12: PositionModeler = x; val a13: StylusStateModeler = x; val a14: StrokeInput = x; val a15: StrokeInputBatch = x; val a16: ImmutableStrokeInputBatch = x; val a17: MutableStrokeInputBatch = x; val a18: MotionEventPredictor = x; val a19: InProgressStrokes = x; val a20: InProgressStroke = x; val a21: InProgressStrokesView = x; val a22: InProgressStrokesFinishedListener = x; val a23: LatencyDataCallback = x; val a24: BrushFamily = x; val a25: BrushPaint = x; val a26: BrushCoat = x; val a27: StockBrushes = x; val a28: InputToolType = x; val a29: SelfOverlap = x; val a30: CanvasStrokeRenderer = x; val a31: GlStrokeRenderer = x; val a32: StrokeRenderer = x; val a33: FrontBufferRenderer = x; val a34: CanvasFrontBufferRenderer = x; val a35: GLFrontBufferRenderer = x; val a36: MultiBufferInputConsumer = x; val a37: HandwritingInitiator = x; val a38: DigitalInkRecognizerOptions = x; val a39: DigitalInkRecognitionModel = x; val a40: DigitalInkRecognitionModelIdentifier = x; val a41: RecognitionCandidate = x; val a42: StrokeBuilder = x; val a43: ExperimentalInkCustomShapeWorkflowApi = x; val a44: BrushBehavior = x; val a45: TargetNode = x; val a46: EasingFunction = x; val a47: ColorFunction = x; val a48: TextureBitmapStore = x; val a49: PartitionedMesh = x; val a50: MeshFormat = x; val a51: ImmutableVec = x; val a52: MutableVec = x; val a53: ImmutableBox = x; val a54: MutableBox = x; val a55: AffineTransform = x; val a56: Parallelogram = x; val a57: ImmutableParallelogram = x; val a58: getToolType = x; val a59: getToolMajor = x; val a60: getToolMinor = x; val a61: getHistoricalToolMajor = x; val a62: getHistoricalToolMinor = x; val a63: getPressure = x; val a64: getOrientation = x; val a65: getAxisValue = x; val a66: getButtonState = x; val a67: getMotionRange = x; val a68: hasSource = x; val a69: supportsSource = x; val a70: startStylusHandwriting = x; val a71: isStylusHandwritingAvailable = x; val a72: startHandwriting = x; val a73: setHandwritingBoundsOffsets = x; val a74: setHandwritingDelegatorCallback = x; val a75: setHandwritingDelegateFlags = x; val a76: record = x; val a77: predict = x; val a78: TOOL_TYPE_STYLUS = x; val a79: TOOL_TYPE_ERASER = x; val a80: TOOL_TYPE_FINGER = x; val a81: TOOL_TYPE_MOUSE = x; val a82: AXIS_TILT = x; val a83: AXIS_PRESSURE = x; val a84: AXIS_ORIENTATION = x; val a85: AXIS_DISTANCE = x; val a86: BUTTON_STYLUS_PRIMARY = x; val a87: BUTTON_STYLUS_SECONDARY = x; val a88: ACTION_HOVER_ENTER = x; val a89: ACTION_HOVER_EXIT = x; val a90: ACTION_HOVER_MOVE = x; val a91: SOURCE_STYLUS = x; val a92: SOURCE_BLUETOOTH_STYLUS = x; val a93: SOURCE_TOUCHSCREEN = x; val a94: SOURCE_MOUSE = x; val a95: SOURCE_TOUCHPAD = x; val a96: HANDWRITING_DELEGATE_FLAG_HOME_DELEGATOR_ALLOWED = x; val a97: HANDWRITING_DELEGATE_FLAG_NO_IME = x; val a98: Ink = x; val a99: Stroke = x; val a100: Brush = x; val a101: Pencil = x; val a102: Stylus = x; val a103: Eraser = x; val a104: Canvas = x; val a105: pressure = x; val a106: tilt = x; val a107: hover = x; val a108: androidx = x; val a109: ink = x; val a110: stylus = x; val a111: pencil = x; val a112: handwriting = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "MotionEvent", "val", "InkStrokeModeler", "val", "MotionEventPredictor", "val", "InProgressStrokes", "val", "DigitalInkRecognizer", "val", "getToolType", "val", "TOOL_TYPE_STYLUS", "val", "AXIS_TILT", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: MotionEvent = x; val a1: InkStrokeModeler = x; val a2: MotionEventPredictor = x; val a3: InProgressStrokes = x; val a4: DigitalInkRecognizer = x; val a5: getToolType = x; val a6: TOOL_TYPE_STYLUS = x; val a7: AXIS_TILT = x; val a8: Ink = x; val a9: Stroke = x; val a10: Pencil = x; val a11: androidx = x; val a12: ink = x; val a13: stylus = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MotionEvent = x; val a1: InkStrokeModeler = x; val a2: MotionEventPredictor = x; val a3: InProgressStrokes = x; val a4: DigitalInkRecognizer = x; val a5: getToolType = x; val a6: TOOL_TYPE_STYLUS = x; val a7: AXIS_TILT = x; val a8: Ink = x; val a9: Stroke = x; val a10: Pencil = x; val a11: androidx = x; val a12: ink = x; val a13: stylus = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("MotionEvent", "null", "PointerCoords", "null", "PointerProperties", "null", "PointerEvent", "null", "PointerType", "null", "PointerId", "null", "InputDevice", "null", "MotionRange", "null", "DigitalInkRecognizer", "null", "InkStrokeModeler", "null", "StrokeModelerParams", "null", "WobbleSmoother", "null", "PositionModeler", "null", "StylusStateModeler", "null", "StrokeInput", "null", "StrokeInputBatch", "null", "ImmutableStrokeInputBatch", "null", "MutableStrokeInputBatch", "null", "MotionEventPredictor", "null", "InProgressStrokes", "null", "InProgressStroke", "null", "InProgressStrokesView", "null", "InProgressStrokesFinishedListener", "null", "LatencyDataCallback", "null", "BrushFamily", "null", "BrushPaint", "null", "BrushCoat", "null", "StockBrushes", "null", "InputToolType", "null", "SelfOverlap", "null", "CanvasStrokeRenderer", "null", "GlStrokeRenderer", "null", "StrokeRenderer", "null", "FrontBufferRenderer", "null", "CanvasFrontBufferRenderer", "null", "GLFrontBufferRenderer", "null", "MultiBufferInputConsumer", "null", "HandwritingInitiator", "null", "DigitalInkRecognizerOptions", "null", "DigitalInkRecognitionModel", "null", "DigitalInkRecognitionModelIdentifier", "null", "RecognitionCandidate", "null", "StrokeBuilder", "null", "ExperimentalInkCustomShapeWorkflowApi", "null", "BrushBehavior", "null", "TargetNode", "null", "EasingFunction", "null", "ColorFunction", "null", "TextureBitmapStore", "null", "PartitionedMesh", "null", "MeshFormat", "null", "ImmutableVec", "null", "MutableVec", "null", "ImmutableBox", "null", "MutableBox", "null", "AffineTransform", "null", "Parallelogram", "null", "ImmutableParallelogram", "null", "getToolType", "null", "getToolMajor", "null", "getToolMinor", "null", "getHistoricalToolMajor", "null", "getHistoricalToolMinor", "null", "getPressure", "null", "getOrientation", "null", "getAxisValue", "null", "getButtonState", "null", "getMotionRange", "null", "hasSource", "null", "supportsSource", "null", "startStylusHandwriting", "null", "isStylusHandwritingAvailable", "null", "startHandwriting", "null", "setHandwritingBoundsOffsets", "null", "setHandwritingDelegatorCallback", "null", "setHandwritingDelegateFlags", "null", "record", "null", "null", "TOOL_TYPE_STYLUS", "null", "TOOL_TYPE_ERASER", "null", "TOOL_TYPE_FINGER", "null", "TOOL_TYPE_MOUSE", "null", "AXIS_TILT", "null", "AXIS_PRESSURE", "null", "AXIS_ORIENTATION", "null", "AXIS_DISTANCE", "null", "BUTTON_STYLUS_PRIMARY", "null", "BUTTON_STYLUS_SECONDARY", "null", "ACTION_HOVER_ENTER", "null", "ACTION_HOVER_EXIT", "null", "ACTION_HOVER_MOVE", "null", "SOURCE_STYLUS", "null", "SOURCE_BLUETOOTH_STYLUS", "null", "SOURCE_TOUCHSCREEN", "null", "SOURCE_MOUSE", "null", "SOURCE_TOUCHPAD", "null", "HANDWRITING_DELEGATE_FLAG_HOME_DELEGATOR_ALLOWED", "null", "HANDWRITING_DELEGATE_FLAG_NO_IME", "null", "null", "null", "null", "null", "null", "null", "Canvas", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("MotionEvent a0 = null; PointerCoords a1 = null; PointerProperties a2 = null; PointerEvent a3 = null; PointerType a4 = null; PointerId a5 = null; InputDevice a6 = null; MotionRange a7 = null; DigitalInkRecognizer a8 = null; InkStrokeModeler a9 = null; StrokeModelerParams a10 = null; WobbleSmoother a11 = null; PositionModeler a12 = null; StylusStateModeler a13 = null; StrokeInput a14 = null; StrokeInputBatch a15 = null; ImmutableStrokeInputBatch a16 = null; MutableStrokeInputBatch a17 = null; MotionEventPredictor a18 = null; InProgressStrokes a19 = null; InProgressStroke a20 = null; InProgressStrokesView a21 = null; InProgressStrokesFinishedListener a22 = null; LatencyDataCallback a23 = null; BrushFamily a24 = null; BrushPaint a25 = null; BrushCoat a26 = null; StockBrushes a27 = null; InputToolType a28 = null; SelfOverlap a29 = null; CanvasStrokeRenderer a30 = null; GlStrokeRenderer a31 = null; StrokeRenderer a32 = null; FrontBufferRenderer a33 = null; CanvasFrontBufferRenderer a34 = null; GLFrontBufferRenderer a35 = null; MultiBufferInputConsumer a36 = null; HandwritingInitiator a37 = null; DigitalInkRecognizerOptions a38 = null; DigitalInkRecognitionModel a39 = null; DigitalInkRecognitionModelIdentifier a40 = null; RecognitionCandidate a41 = null; StrokeBuilder a42 = null; ExperimentalInkCustomShapeWorkflowApi a43 = null; BrushBehavior a44 = null; TargetNode a45 = null; EasingFunction a46 = null; ColorFunction a47 = null; TextureBitmapStore a48 = null; PartitionedMesh a49 = null; MeshFormat a50 = null; ImmutableVec a51 = null; MutableVec a52 = null; ImmutableBox a53 = null; MutableBox a54 = null; AffineTransform a55 = null; Parallelogram a56 = null; ImmutableParallelogram a57 = null; getToolType a58 = null; getToolMajor a59 = null; getToolMinor a60 = null; getHistoricalToolMajor a61 = null; getHistoricalToolMinor a62 = null; getPressure a63 = null; getOrientation a64 = null; getAxisValue a65 = null; getButtonState a66 = null; getMotionRange a67 = null; hasSource a68 = null; supportsSource a69 = null; startStylusHandwriting a70 = null; isStylusHandwritingAvailable a71 = null; startHandwriting a72 = null; setHandwritingBoundsOffsets a73 = null; setHandwritingDelegatorCallback a74 = null; setHandwritingDelegateFlags a75 = null; record a76 = null; predict a77 = null; TOOL_TYPE_STYLUS a78 = null; TOOL_TYPE_ERASER a79 = null; TOOL_TYPE_FINGER a80 = null; TOOL_TYPE_MOUSE a81 = null; AXIS_TILT a82 = null; AXIS_PRESSURE a83 = null; AXIS_ORIENTATION a84 = null; AXIS_DISTANCE a85 = null; BUTTON_STYLUS_PRIMARY a86 = null; BUTTON_STYLUS_SECONDARY a87 = null; ACTION_HOVER_ENTER a88 = null; ACTION_HOVER_EXIT a89 = null; ACTION_HOVER_MOVE a90 = null; SOURCE_STYLUS a91 = null; SOURCE_BLUETOOTH_STYLUS a92 = null; SOURCE_TOUCHSCREEN a93 = null; SOURCE_MOUSE a94 = null; SOURCE_TOUCHPAD a95 = null; HANDWRITING_DELEGATE_FLAG_HOME_DELEGATOR_ALLOWED a96 = null; HANDWRITING_DELEGATE_FLAG_NO_IME a97 = null; Ink a98 = null; Stroke a99 = null; Brush a100 = null; Pencil a101 = null; Stylus a102 = null; Eraser a103 = null; Canvas a104 = null; pressure a105 = null; tilt a106 = null; hover a107 = null; androidx a108 = null; ink a109 = null; stylus a110 = null; pencil a111 = null; handwriting a112 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("MotionEvent a0 = null; PointerCoords a1 = null; PointerProperties a2 = null; PointerEvent a3 = null; PointerType a4 = null; PointerId a5 = null; InputDevice a6 = null; MotionRange a7 = null; DigitalInkRecognizer a8 = null; InkStrokeModeler a9 = null; StrokeModelerParams a10 = null; WobbleSmoother a11 = null; PositionModeler a12 = null; StylusStateModeler a13 = null; StrokeInput a14 = null; StrokeInputBatch a15 = null; ImmutableStrokeInputBatch a16 = null; MutableStrokeInputBatch a17 = null; MotionEventPredictor a18 = null; InProgressStrokes a19 = null; InProgressStroke a20 = null; InProgressStrokesView a21 = null; InProgressStrokesFinishedListener a22 = null; LatencyDataCallback a23 = null; BrushFamily a24 = null; BrushPaint a25 = null; BrushCoat a26 = null; StockBrushes a27 = null; InputToolType a28 = null; SelfOverlap a29 = null; CanvasStrokeRenderer a30 = null; GlStrokeRenderer a31 = null; StrokeRenderer a32 = null; FrontBufferRenderer a33 = null; CanvasFrontBufferRenderer a34 = null; GLFrontBufferRenderer a35 = null; MultiBufferInputConsumer a36 = null; HandwritingInitiator a37 = null; DigitalInkRecognizerOptions a38 = null; DigitalInkRecognitionModel a39 = null; DigitalInkRecognitionModelIdentifier a40 = null; RecognitionCandidate a41 = null; StrokeBuilder a42 = null; ExperimentalInkCustomShapeWorkflowApi a43 = null; BrushBehavior a44 = null; TargetNode a45 = null; EasingFunction a46 = null; ColorFunction a47 = null; TextureBitmapStore a48 = null; PartitionedMesh a49 = null; MeshFormat a50 = null; ImmutableVec a51 = null; MutableVec a52 = null; ImmutableBox a53 = null; MutableBox a54 = null; AffineTransform a55 = null; Parallelogram a56 = null; ImmutableParallelogram a57 = null; getToolType a58 = null; getToolMajor a59 = null; getToolMinor a60 = null; getHistoricalToolMajor a61 = null; getHistoricalToolMinor a62 = null; getPressure a63 = null; getOrientation a64 = null; getAxisValue a65 = null; getButtonState a66 = null; getMotionRange a67 = null; hasSource a68 = null; supportsSource a69 = null; startStylusHandwriting a70 = null; isStylusHandwritingAvailable a71 = null; startHandwriting a72 = null; setHandwritingBoundsOffsets a73 = null; setHandwritingDelegatorCallback a74 = null; setHandwritingDelegateFlags a75 = null; record a76 = null; predict a77 = null; TOOL_TYPE_STYLUS a78 = null; TOOL_TYPE_ERASER a79 = null; TOOL_TYPE_FINGER a80 = null; TOOL_TYPE_MOUSE a81 = null; AXIS_TILT a82 = null; AXIS_PRESSURE a83 = null; AXIS_ORIENTATION a84 = null; AXIS_DISTANCE a85 = null; BUTTON_STYLUS_PRIMARY a86 = null; BUTTON_STYLUS_SECONDARY a87 = null; ACTION_HOVER_ENTER a88 = null; ACTION_HOVER_EXIT a89 = null; ACTION_HOVER_MOVE a90 = null; SOURCE_STYLUS a91 = null; SOURCE_BLUETOOTH_STYLUS a92 = null; SOURCE_TOUCHSCREEN a93 = null; SOURCE_MOUSE a94 = null; SOURCE_TOUCHPAD a95 = null; HANDWRITING_DELEGATE_FLAG_HOME_DELEGATOR_ALLOWED a96 = null; HANDWRITING_DELEGATE_FLAG_NO_IME a97 = null; Ink a98 = null; Stroke a99 = null; Brush a100 = null; Pencil a101 = null; Stylus a102 = null; Eraser a103 = null; Canvas a104 = null; pressure a105 = null; tilt a106 = null; hover a107 = null; androidx a108 = null; ink a109 = null; stylus a110 = null; pencil a111 = null; handwriting a112 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("MotionEvent", "null", "InkStrokeModeler", "null", "MotionEventPredictor", "null", "InProgressStrokes", "null", "DigitalInkRecognizer", "null", "getToolType", "null", "TOOL_TYPE_STYLUS", "null", "AXIS_TILT", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("MotionEvent a0 = null; InkStrokeModeler a1 = null; MotionEventPredictor a2 = null; InProgressStrokes a3 = null; DigitalInkRecognizer a4 = null; getToolType a5 = null; TOOL_TYPE_STYLUS a6 = null; AXIS_TILT a7 = null; Ink a8 = null; Stroke a9 = null; Pencil a10 = null; androidx a11 = null; ink a12 = null; stylus a13 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("MotionEvent a0 = null; InkStrokeModeler a1 = null; MotionEventPredictor a2 = null; InProgressStrokes a3 = null; DigitalInkRecognizer a4 = null; getToolType a5 = null; TOOL_TYPE_STYLUS a6 = null; AXIS_TILT a7 = null; Ink a8 = null; Stroke a9 = null; Pencil a10 = null; androidx a11 = null; ink a12 = null; stylus a13 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "PointerEvent", "const", "PointerEventInit", "const", "pointerType", "const", "pointerId", "const", "isPrimary", "const", "tangentialPressure", "const", "tiltX", "const", "tiltY", "const", "twist", "const", "altitudeAngle", "const", "azimuthAngle", "const", "getCoalescedEvents", "const", "getPredictedEvents", "const", "setPointerCapture", "const", "releasePointerCapture", "const", "hasPointerCapture", "const", "onpointerdown", "const", "onpointermove", "const", "onpointerup", "const", "onpointercancel", "const", "onpointerenter", "const", "onpointerleave", "const", "onpointerover", "const", "onpointerout", "const", "TouchEvent", "const", "TouchList", "const", "pointerrawupdate", "const", "onpointerrawupdate", "const", "gotpointercapture", "const", "lostpointercapture", "const", "ongotpointercapture", "const", "onlostpointercapture", "const", "DelegatedInkTrailPresenter", "const", "requestPresenter", "const", "updateInkTrailStartPoint", "const", "InkTrailStartPoint", "const", "const", "Touch", "const", "const", "const", "const", "const", "const", "const", "const", "true"),
            keywords("const a0 = PointerEvent; const a1 = PointerEventInit; const a2 = pointerType; const a3 = pointerId; const a4 = isPrimary; const a5 = tangentialPressure; const a6 = tiltX; const a7 = tiltY; const a8 = twist; const a9 = altitudeAngle; const a10 = azimuthAngle; const a11 = getCoalescedEvents; const a12 = getPredictedEvents; const a13 = setPointerCapture; const a14 = releasePointerCapture; const a15 = hasPointerCapture; const a16 = onpointerdown; const a17 = onpointermove; const a18 = onpointerup; const a19 = onpointercancel; const a20 = onpointerenter; const a21 = onpointerleave; const a22 = onpointerover; const a23 = onpointerout; const a24 = TouchEvent; const a25 = TouchList; const a26 = pointerrawupdate; const a27 = onpointerrawupdate; const a28 = gotpointercapture; const a29 = lostpointercapture; const a30 = ongotpointercapture; const a31 = onlostpointercapture; const a32 = DelegatedInkTrailPresenter; const a33 = requestPresenter; const a34 = updateInkTrailStartPoint; const a35 = InkTrailStartPoint; const a36 = Pen; const a37 = Touch; const a38 = Mouse; const a39 = Pressure; const a40 = Stylus; const a41 = Pencil; const a42 = pointer; const a43 = pen; const a44 = stylus; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PointerEvent; const a1 = PointerEventInit; const a2 = pointerType; const a3 = pointerId; const a4 = isPrimary; const a5 = tangentialPressure; const a6 = tiltX; const a7 = tiltY; const a8 = twist; const a9 = altitudeAngle; const a10 = azimuthAngle; const a11 = getCoalescedEvents; const a12 = getPredictedEvents; const a13 = setPointerCapture; const a14 = releasePointerCapture; const a15 = hasPointerCapture; const a16 = onpointerdown; const a17 = onpointermove; const a18 = onpointerup; const a19 = onpointercancel; const a20 = onpointerenter; const a21 = onpointerleave; const a22 = onpointerover; const a23 = onpointerout; const a24 = TouchEvent; const a25 = TouchList; const a26 = pointerrawupdate; const a27 = onpointerrawupdate; const a28 = gotpointercapture; const a29 = lostpointercapture; const a30 = ongotpointercapture; const a31 = onlostpointercapture; const a32 = DelegatedInkTrailPresenter; const a33 = requestPresenter; const a34 = updateInkTrailStartPoint; const a35 = InkTrailStartPoint; const a36 = Pen; const a37 = Touch; const a38 = Mouse; const a39 = Pressure; const a40 = Stylus; const a41 = Pencil; const a42 = pointer; const a43 = pen; const a44 = stylus; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "PointerEvent", "const", "pointerType", "const", "getCoalescedEvents", "const", "pointerrawupdate", "const", "const", "const", "const", "true"),
            keywords("const a0 = PointerEvent; const a1 = pointerType; const a2 = getCoalescedEvents; const a3 = pointerrawupdate; const a4 = pointer; const a5 = pen; const a6 = stylus; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PointerEvent; const a1 = pointerType; const a2 = getCoalescedEvents; const a3 = pointerrawupdate; const a4 = pointer; const a5 = pen; const a6 = stylus; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "PointerEvent", "let", "PointerEventInit", "let", "pointerType", "let", "pointerId", "let", "isPrimary", "let", "tangentialPressure", "let", "tiltX", "let", "tiltY", "let", "twist", "let", "altitudeAngle", "let", "azimuthAngle", "let", "getCoalescedEvents", "let", "getPredictedEvents", "let", "setPointerCapture", "let", "releasePointerCapture", "let", "hasPointerCapture", "let", "onpointerdown", "let", "onpointermove", "let", "onpointerup", "let", "onpointercancel", "let", "onpointerenter", "let", "onpointerleave", "let", "onpointerover", "let", "onpointerout", "let", "TouchEvent", "let", "TouchList", "let", "pointerrawupdate", "let", "onpointerrawupdate", "let", "gotpointercapture", "let", "lostpointercapture", "let", "ongotpointercapture", "let", "onlostpointercapture", "let", "DelegatedInkTrailPresenter", "let", "requestPresenter", "let", "updateInkTrailStartPoint", "let", "InkTrailStartPoint", "let", "let", "Touch", "let", "let", "let", "let", "let", "let", "let", "const", "boolean", "true"),
            keywords("let a0: PointerEvent = x; let a1: PointerEventInit = x; let a2: pointerType = x; let a3: pointerId = x; let a4: isPrimary = x; let a5: tangentialPressure = x; let a6: tiltX = x; let a7: tiltY = x; let a8: twist = x; let a9: altitudeAngle = x; let a10: azimuthAngle = x; let a11: getCoalescedEvents = x; let a12: getPredictedEvents = x; let a13: setPointerCapture = x; let a14: releasePointerCapture = x; let a15: hasPointerCapture = x; let a16: onpointerdown = x; let a17: onpointermove = x; let a18: onpointerup = x; let a19: onpointercancel = x; let a20: onpointerenter = x; let a21: onpointerleave = x; let a22: onpointerover = x; let a23: onpointerout = x; let a24: TouchEvent = x; let a25: TouchList = x; let a26: pointerrawupdate = x; let a27: onpointerrawupdate = x; let a28: gotpointercapture = x; let a29: lostpointercapture = x; let a30: ongotpointercapture = x; let a31: onlostpointercapture = x; let a32: DelegatedInkTrailPresenter = x; let a33: requestPresenter = x; let a34: updateInkTrailStartPoint = x; let a35: InkTrailStartPoint = x; let a36: Pen = x; let a37: Touch = x; let a38: Mouse = x; let a39: Pressure = x; let a40: Stylus = x; let a41: Pencil = x; let a42: pointer = x; let a43: pen = x; let a44: stylus = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PointerEvent = x; let a1: PointerEventInit = x; let a2: pointerType = x; let a3: pointerId = x; let a4: isPrimary = x; let a5: tangentialPressure = x; let a6: tiltX = x; let a7: tiltY = x; let a8: twist = x; let a9: altitudeAngle = x; let a10: azimuthAngle = x; let a11: getCoalescedEvents = x; let a12: getPredictedEvents = x; let a13: setPointerCapture = x; let a14: releasePointerCapture = x; let a15: hasPointerCapture = x; let a16: onpointerdown = x; let a17: onpointermove = x; let a18: onpointerup = x; let a19: onpointercancel = x; let a20: onpointerenter = x; let a21: onpointerleave = x; let a22: onpointerover = x; let a23: onpointerout = x; let a24: TouchEvent = x; let a25: TouchList = x; let a26: pointerrawupdate = x; let a27: onpointerrawupdate = x; let a28: gotpointercapture = x; let a29: lostpointercapture = x; let a30: ongotpointercapture = x; let a31: onlostpointercapture = x; let a32: DelegatedInkTrailPresenter = x; let a33: requestPresenter = x; let a34: updateInkTrailStartPoint = x; let a35: InkTrailStartPoint = x; let a36: Pen = x; let a37: Touch = x; let a38: Mouse = x; let a39: Pressure = x; let a40: Stylus = x; let a41: Pencil = x; let a42: pointer = x; let a43: pen = x; let a44: stylus = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "PointerEvent", "let", "pointerType", "let", "getCoalescedEvents", "let", "pointerrawupdate", "let", "let", "let", "const", "boolean", "true"),
            keywords("let a0: PointerEvent = x; let a1: pointerType = x; let a2: getCoalescedEvents = x; let a3: pointerrawupdate = x; let a4: pointer = x; let a5: pen = x; let a6: stylus = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PointerEvent = x; let a1: pointerType = x; let a2: getCoalescedEvents = x; let a3: pointerrawupdate = x; let a4: pointer = x; let a5: pen = x; let a6: stylus = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
    }

    @Test
    fun stylus363SwiftDartScalaGroovyObjc() {
        // v0.1.363 stylus audit: Swift PKCanvasView and UIPencilInteraction dyes as before, Dart kPrimaryStylusButton stays plain, Scala InkStrokeModeler, Groovy InkStrokeModeler, ObjC PKCanvasView.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "UIPencilInteraction", "var", "UIPencilInteractionDelegate", "var", "PKCanvasView", "var", "PKCanvasViewDelegate", "var", "PKDrawing", "var", "PKStroke", "var", "PKStrokePoint", "var", "PKStrokePath", "var", "PKInkingTool", "var", "PKEraserTool", "var", "PKLassoTool", "var", "PKToolPicker", "var", "PKTool", "var", "PKToolPickerObserver", "var", "PKInk", "var", "PKCanvasDrawingPolicy", "var", "UIPencilPreferredAction", "var", "UIPencilSqueezeAction", "var", "UIPencilInteractionSqueeze", "var", "UIPencilHoverPose", "var", "UITouchType", "var", "UIHoverGestureRecognizer", "var", "pencilInteractionDidTap", "var", "didReceiveSqueeze", "var", "preferredTapAction", "var", "preferredSqueezeAction", "var", "drawingPolicy", "var", "allowsFingerDrawing", "var", "isPencilOnly", "var", "altitudeAngle", "var", "azimuthAngle", "var", "rollAngle", "var", "estimatedProperties", "var", "maximumPossibleForce", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: UIPencilInteraction = x; var a1: UIPencilInteractionDelegate = x; var a2: PKCanvasView = x; var a3: PKCanvasViewDelegate = x; var a4: PKDrawing = x; var a5: PKStroke = x; var a6: PKStrokePoint = x; var a7: PKStrokePath = x; var a8: PKInkingTool = x; var a9: PKEraserTool = x; var a10: PKLassoTool = x; var a11: PKToolPicker = x; var a12: PKTool = x; var a13: PKToolPickerObserver = x; var a14: PKInk = x; var a15: PKCanvasDrawingPolicy = x; var a16: UIPencilPreferredAction = x; var a17: UIPencilSqueezeAction = x; var a18: UIPencilInteractionSqueeze = x; var a19: UIPencilHoverPose = x; var a20: UITouchType = x; var a21: UIHoverGestureRecognizer = x; var a22: pencilInteractionDidTap = x; var a23: didReceiveSqueeze = x; var a24: preferredTapAction = x; var a25: preferredSqueezeAction = x; var a26: drawingPolicy = x; var a27: allowsFingerDrawing = x; var a28: isPencilOnly = x; var a29: altitudeAngle = x; var a30: azimuthAngle = x; var a31: rollAngle = x; var a32: estimatedProperties = x; var a33: maximumPossibleForce = x; var a34: Pencil = x; var a35: Ink = x; var a36: Stroke = x; var a37: Canvas = x; var a38: Eraser = x; var a39: Drawing = x; var a40: force = x; var a41: hover = x; var a42: pencilkit = x; var a43: pencil = x; var a44: stylus = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UIPencilInteraction = x; var a1: UIPencilInteractionDelegate = x; var a2: PKCanvasView = x; var a3: PKCanvasViewDelegate = x; var a4: PKDrawing = x; var a5: PKStroke = x; var a6: PKStrokePoint = x; var a7: PKStrokePath = x; var a8: PKInkingTool = x; var a9: PKEraserTool = x; var a10: PKLassoTool = x; var a11: PKToolPicker = x; var a12: PKTool = x; var a13: PKToolPickerObserver = x; var a14: PKInk = x; var a15: PKCanvasDrawingPolicy = x; var a16: UIPencilPreferredAction = x; var a17: UIPencilSqueezeAction = x; var a18: UIPencilInteractionSqueeze = x; var a19: UIPencilHoverPose = x; var a20: UITouchType = x; var a21: UIHoverGestureRecognizer = x; var a22: pencilInteractionDidTap = x; var a23: didReceiveSqueeze = x; var a24: preferredTapAction = x; var a25: preferredSqueezeAction = x; var a26: drawingPolicy = x; var a27: allowsFingerDrawing = x; var a28: isPencilOnly = x; var a29: altitudeAngle = x; var a30: azimuthAngle = x; var a31: rollAngle = x; var a32: estimatedProperties = x; var a33: maximumPossibleForce = x; var a34: Pencil = x; var a35: Ink = x; var a36: Stroke = x; var a37: Canvas = x; var a38: Eraser = x; var a39: Drawing = x; var a40: force = x; var a41: hover = x; var a42: pencilkit = x; var a43: pencil = x; var a44: stylus = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "UIPencilInteraction", "var", "PKCanvasView", "var", "PKDrawing", "var", "PKInkingTool", "var", "pencilInteractionDidTap", "var", "var", "var", "let", "true"),
            keywords("var a0: UIPencilInteraction = x; var a1: PKCanvasView = x; var a2: PKDrawing = x; var a3: PKInkingTool = x; var a4: pencilInteractionDidTap = x; var a5: pencilkit = x; var a6: pencil = x; var a7: stylus = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UIPencilInteraction = x; var a1: PKCanvasView = x; var a2: PKDrawing = x; var a3: PKInkingTool = x; var a4: pencilInteractionDidTap = x; var a5: pencilkit = x; var a6: pencil = x; var a7: stylus = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "PointerDeviceKind", "var", "PointerEvent", "var", "PointerDownEvent", "var", "PointerHoverEvent", "var", "InkWell", "var", "InkResponse", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: PointerDeviceKind = x; var a1: PointerEvent = x; var a2: PointerDownEvent = x; var a3: PointerHoverEvent = x; var a4: InkWell = x; var a5: InkResponse = x; var a6: kPrimaryStylusButton = x; var a7: kSecondaryStylusButton = x; var a8: flutter = x; var a9: stylus = x; var a10: ink = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PointerDeviceKind = x; var a1: PointerEvent = x; var a2: PointerDownEvent = x; var a3: PointerHoverEvent = x; var a4: InkWell = x; var a5: InkResponse = x; var a6: kPrimaryStylusButton = x; var a7: kSecondaryStylusButton = x; var a8: flutter = x; var a9: stylus = x; var a10: ink = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "PointerDeviceKind", "var", "var", "InkWell", "var", "var", "var", "var", "true"),
            keywords("var a0: PointerDeviceKind = x; var a1: kPrimaryStylusButton = x; var a2: InkWell = x; var a3: flutter = x; var a4: stylus = x; var a5: ink = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PointerDeviceKind = x; var a1: kPrimaryStylusButton = x; var a2: InkWell = x; var a3: flutter = x; var a4: stylus = x; var a5: ink = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "MotionEvent", "null", "val", "PointerCoords", "null", "val", "PointerProperties", "null", "val", "PointerEvent", "null", "val", "PointerType", "null", "val", "PointerId", "null", "val", "InputDevice", "null", "val", "MotionRange", "null", "val", "DigitalInkRecognizer", "null", "val", "InkStrokeModeler", "null", "val", "StrokeModelerParams", "null", "val", "WobbleSmoother", "null", "val", "PositionModeler", "null", "val", "StylusStateModeler", "null", "val", "StrokeInput", "null", "val", "StrokeInputBatch", "null", "val", "ImmutableStrokeInputBatch", "null", "val", "MutableStrokeInputBatch", "null", "val", "MotionEventPredictor", "null", "val", "InProgressStrokes", "null", "val", "InProgressStroke", "null", "val", "InProgressStrokesView", "null", "val", "InProgressStrokesFinishedListener", "null", "val", "LatencyDataCallback", "null", "val", "BrushFamily", "null", "val", "BrushPaint", "null", "val", "BrushCoat", "null", "val", "StockBrushes", "null", "val", "InputToolType", "null", "val", "SelfOverlap", "null", "val", "CanvasStrokeRenderer", "null", "val", "GlStrokeRenderer", "null", "val", "StrokeRenderer", "null", "val", "FrontBufferRenderer", "null", "val", "CanvasFrontBufferRenderer", "null", "val", "GLFrontBufferRenderer", "null", "val", "MultiBufferInputConsumer", "null", "val", "HandwritingInitiator", "null", "val", "DigitalInkRecognizerOptions", "null", "val", "DigitalInkRecognitionModel", "null", "val", "DigitalInkRecognitionModelIdentifier", "null", "val", "RecognitionCandidate", "null", "val", "StrokeBuilder", "null", "val", "ExperimentalInkCustomShapeWorkflowApi", "null", "val", "BrushBehavior", "null", "val", "TargetNode", "null", "val", "EasingFunction", "null", "val", "ColorFunction", "null", "val", "TextureBitmapStore", "null", "val", "PartitionedMesh", "null", "val", "MeshFormat", "null", "val", "ImmutableVec", "null", "val", "MutableVec", "null", "val", "ImmutableBox", "null", "val", "MutableBox", "null", "val", "AffineTransform", "null", "val", "Parallelogram", "null", "val", "ImmutableParallelogram", "null", "val", "getToolType", "null", "val", "getToolMajor", "null", "val", "getToolMinor", "null", "val", "getHistoricalToolMajor", "null", "val", "getHistoricalToolMinor", "null", "val", "getPressure", "null", "val", "getOrientation", "null", "val", "getAxisValue", "null", "val", "getButtonState", "null", "val", "getMotionRange", "null", "val", "hasSource", "null", "val", "supportsSource", "null", "val", "startStylusHandwriting", "null", "val", "isStylusHandwritingAvailable", "null", "val", "startHandwriting", "null", "val", "setHandwritingBoundsOffsets", "null", "val", "setHandwritingDelegatorCallback", "null", "val", "setHandwritingDelegateFlags", "null", "val", "null", "val", "null", "val", "TOOL_TYPE_STYLUS", "null", "val", "TOOL_TYPE_ERASER", "null", "val", "TOOL_TYPE_FINGER", "null", "val", "TOOL_TYPE_MOUSE", "null", "val", "AXIS_TILT", "null", "val", "AXIS_PRESSURE", "null", "val", "AXIS_ORIENTATION", "null", "val", "AXIS_DISTANCE", "null", "val", "BUTTON_STYLUS_PRIMARY", "null", "val", "BUTTON_STYLUS_SECONDARY", "null", "val", "ACTION_HOVER_ENTER", "null", "val", "ACTION_HOVER_EXIT", "null", "val", "ACTION_HOVER_MOVE", "null", "val", "SOURCE_STYLUS", "null", "val", "SOURCE_BLUETOOTH_STYLUS", "null", "val", "SOURCE_TOUCHSCREEN", "null", "val", "SOURCE_MOUSE", "null", "val", "SOURCE_TOUCHPAD", "null", "val", "HANDWRITING_DELEGATE_FLAG_HOME_DELEGATOR_ALLOWED", "null", "val", "HANDWRITING_DELEGATE_FLAG_NO_IME", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: MotionEvent = null; val a1: PointerCoords = null; val a2: PointerProperties = null; val a3: PointerEvent = null; val a4: PointerType = null; val a5: PointerId = null; val a6: InputDevice = null; val a7: MotionRange = null; val a8: DigitalInkRecognizer = null; val a9: InkStrokeModeler = null; val a10: StrokeModelerParams = null; val a11: WobbleSmoother = null; val a12: PositionModeler = null; val a13: StylusStateModeler = null; val a14: StrokeInput = null; val a15: StrokeInputBatch = null; val a16: ImmutableStrokeInputBatch = null; val a17: MutableStrokeInputBatch = null; val a18: MotionEventPredictor = null; val a19: InProgressStrokes = null; val a20: InProgressStroke = null; val a21: InProgressStrokesView = null; val a22: InProgressStrokesFinishedListener = null; val a23: LatencyDataCallback = null; val a24: BrushFamily = null; val a25: BrushPaint = null; val a26: BrushCoat = null; val a27: StockBrushes = null; val a28: InputToolType = null; val a29: SelfOverlap = null; val a30: CanvasStrokeRenderer = null; val a31: GlStrokeRenderer = null; val a32: StrokeRenderer = null; val a33: FrontBufferRenderer = null; val a34: CanvasFrontBufferRenderer = null; val a35: GLFrontBufferRenderer = null; val a36: MultiBufferInputConsumer = null; val a37: HandwritingInitiator = null; val a38: DigitalInkRecognizerOptions = null; val a39: DigitalInkRecognitionModel = null; val a40: DigitalInkRecognitionModelIdentifier = null; val a41: RecognitionCandidate = null; val a42: StrokeBuilder = null; val a43: ExperimentalInkCustomShapeWorkflowApi = null; val a44: BrushBehavior = null; val a45: TargetNode = null; val a46: EasingFunction = null; val a47: ColorFunction = null; val a48: TextureBitmapStore = null; val a49: PartitionedMesh = null; val a50: MeshFormat = null; val a51: ImmutableVec = null; val a52: MutableVec = null; val a53: ImmutableBox = null; val a54: MutableBox = null; val a55: AffineTransform = null; val a56: Parallelogram = null; val a57: ImmutableParallelogram = null; val a58: getToolType = null; val a59: getToolMajor = null; val a60: getToolMinor = null; val a61: getHistoricalToolMajor = null; val a62: getHistoricalToolMinor = null; val a63: getPressure = null; val a64: getOrientation = null; val a65: getAxisValue = null; val a66: getButtonState = null; val a67: getMotionRange = null; val a68: hasSource = null; val a69: supportsSource = null; val a70: startStylusHandwriting = null; val a71: isStylusHandwritingAvailable = null; val a72: startHandwriting = null; val a73: setHandwritingBoundsOffsets = null; val a74: setHandwritingDelegatorCallback = null; val a75: setHandwritingDelegateFlags = null; val a76: record = null; val a77: predict = null; val a78: TOOL_TYPE_STYLUS = null; val a79: TOOL_TYPE_ERASER = null; val a80: TOOL_TYPE_FINGER = null; val a81: TOOL_TYPE_MOUSE = null; val a82: AXIS_TILT = null; val a83: AXIS_PRESSURE = null; val a84: AXIS_ORIENTATION = null; val a85: AXIS_DISTANCE = null; val a86: BUTTON_STYLUS_PRIMARY = null; val a87: BUTTON_STYLUS_SECONDARY = null; val a88: ACTION_HOVER_ENTER = null; val a89: ACTION_HOVER_EXIT = null; val a90: ACTION_HOVER_MOVE = null; val a91: SOURCE_STYLUS = null; val a92: SOURCE_BLUETOOTH_STYLUS = null; val a93: SOURCE_TOUCHSCREEN = null; val a94: SOURCE_MOUSE = null; val a95: SOURCE_TOUCHPAD = null; val a96: HANDWRITING_DELEGATE_FLAG_HOME_DELEGATOR_ALLOWED = null; val a97: HANDWRITING_DELEGATE_FLAG_NO_IME = null; val a98: Ink = null; val a99: Stroke = null; val a100: Brush = null; val a101: Pencil = null; val a102: Stylus = null; val a103: Eraser = null; val a104: Canvas = null; val a105: pressure = null; val a106: tilt = null; val a107: hover = null; val a108: androidx = null; val a109: ink = null; val a110: stylus = null; val a111: pencil = null; val a112: handwriting = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MotionEvent = null; val a1: PointerCoords = null; val a2: PointerProperties = null; val a3: PointerEvent = null; val a4: PointerType = null; val a5: PointerId = null; val a6: InputDevice = null; val a7: MotionRange = null; val a8: DigitalInkRecognizer = null; val a9: InkStrokeModeler = null; val a10: StrokeModelerParams = null; val a11: WobbleSmoother = null; val a12: PositionModeler = null; val a13: StylusStateModeler = null; val a14: StrokeInput = null; val a15: StrokeInputBatch = null; val a16: ImmutableStrokeInputBatch = null; val a17: MutableStrokeInputBatch = null; val a18: MotionEventPredictor = null; val a19: InProgressStrokes = null; val a20: InProgressStroke = null; val a21: InProgressStrokesView = null; val a22: InProgressStrokesFinishedListener = null; val a23: LatencyDataCallback = null; val a24: BrushFamily = null; val a25: BrushPaint = null; val a26: BrushCoat = null; val a27: StockBrushes = null; val a28: InputToolType = null; val a29: SelfOverlap = null; val a30: CanvasStrokeRenderer = null; val a31: GlStrokeRenderer = null; val a32: StrokeRenderer = null; val a33: FrontBufferRenderer = null; val a34: CanvasFrontBufferRenderer = null; val a35: GLFrontBufferRenderer = null; val a36: MultiBufferInputConsumer = null; val a37: HandwritingInitiator = null; val a38: DigitalInkRecognizerOptions = null; val a39: DigitalInkRecognitionModel = null; val a40: DigitalInkRecognitionModelIdentifier = null; val a41: RecognitionCandidate = null; val a42: StrokeBuilder = null; val a43: ExperimentalInkCustomShapeWorkflowApi = null; val a44: BrushBehavior = null; val a45: TargetNode = null; val a46: EasingFunction = null; val a47: ColorFunction = null; val a48: TextureBitmapStore = null; val a49: PartitionedMesh = null; val a50: MeshFormat = null; val a51: ImmutableVec = null; val a52: MutableVec = null; val a53: ImmutableBox = null; val a54: MutableBox = null; val a55: AffineTransform = null; val a56: Parallelogram = null; val a57: ImmutableParallelogram = null; val a58: getToolType = null; val a59: getToolMajor = null; val a60: getToolMinor = null; val a61: getHistoricalToolMajor = null; val a62: getHistoricalToolMinor = null; val a63: getPressure = null; val a64: getOrientation = null; val a65: getAxisValue = null; val a66: getButtonState = null; val a67: getMotionRange = null; val a68: hasSource = null; val a69: supportsSource = null; val a70: startStylusHandwriting = null; val a71: isStylusHandwritingAvailable = null; val a72: startHandwriting = null; val a73: setHandwritingBoundsOffsets = null; val a74: setHandwritingDelegatorCallback = null; val a75: setHandwritingDelegateFlags = null; val a76: record = null; val a77: predict = null; val a78: TOOL_TYPE_STYLUS = null; val a79: TOOL_TYPE_ERASER = null; val a80: TOOL_TYPE_FINGER = null; val a81: TOOL_TYPE_MOUSE = null; val a82: AXIS_TILT = null; val a83: AXIS_PRESSURE = null; val a84: AXIS_ORIENTATION = null; val a85: AXIS_DISTANCE = null; val a86: BUTTON_STYLUS_PRIMARY = null; val a87: BUTTON_STYLUS_SECONDARY = null; val a88: ACTION_HOVER_ENTER = null; val a89: ACTION_HOVER_EXIT = null; val a90: ACTION_HOVER_MOVE = null; val a91: SOURCE_STYLUS = null; val a92: SOURCE_BLUETOOTH_STYLUS = null; val a93: SOURCE_TOUCHSCREEN = null; val a94: SOURCE_MOUSE = null; val a95: SOURCE_TOUCHPAD = null; val a96: HANDWRITING_DELEGATE_FLAG_HOME_DELEGATOR_ALLOWED = null; val a97: HANDWRITING_DELEGATE_FLAG_NO_IME = null; val a98: Ink = null; val a99: Stroke = null; val a100: Brush = null; val a101: Pencil = null; val a102: Stylus = null; val a103: Eraser = null; val a104: Canvas = null; val a105: pressure = null; val a106: tilt = null; val a107: hover = null; val a108: androidx = null; val a109: ink = null; val a110: stylus = null; val a111: pencil = null; val a112: handwriting = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "MotionEvent", "null", "val", "InkStrokeModeler", "null", "val", "MotionEventPredictor", "null", "val", "InProgressStrokes", "null", "val", "DigitalInkRecognizer", "null", "val", "getToolType", "null", "val", "TOOL_TYPE_STYLUS", "null", "val", "AXIS_TILT", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: MotionEvent = null; val a1: InkStrokeModeler = null; val a2: MotionEventPredictor = null; val a3: InProgressStrokes = null; val a4: DigitalInkRecognizer = null; val a5: getToolType = null; val a6: TOOL_TYPE_STYLUS = null; val a7: AXIS_TILT = null; val a8: Ink = null; val a9: Stroke = null; val a10: Pencil = null; val a11: androidx = null; val a12: ink = null; val a13: stylus = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MotionEvent = null; val a1: InkStrokeModeler = null; val a2: MotionEventPredictor = null; val a3: InProgressStrokes = null; val a4: DigitalInkRecognizer = null; val a5: getToolType = null; val a6: TOOL_TYPE_STYLUS = null; val a7: AXIS_TILT = null; val a8: Ink = null; val a9: Stroke = null; val a10: Pencil = null; val a11: androidx = null; val a12: ink = null; val a13: stylus = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("MotionEvent", "null", "PointerCoords", "null", "PointerProperties", "null", "PointerEvent", "null", "PointerType", "null", "PointerId", "null", "InputDevice", "null", "MotionRange", "null", "DigitalInkRecognizer", "null", "InkStrokeModeler", "null", "StrokeModelerParams", "null", "WobbleSmoother", "null", "PositionModeler", "null", "StylusStateModeler", "null", "StrokeInput", "null", "StrokeInputBatch", "null", "ImmutableStrokeInputBatch", "null", "MutableStrokeInputBatch", "null", "MotionEventPredictor", "null", "InProgressStrokes", "null", "InProgressStroke", "null", "InProgressStrokesView", "null", "InProgressStrokesFinishedListener", "null", "LatencyDataCallback", "null", "BrushFamily", "null", "BrushPaint", "null", "BrushCoat", "null", "StockBrushes", "null", "InputToolType", "null", "SelfOverlap", "null", "CanvasStrokeRenderer", "null", "GlStrokeRenderer", "null", "StrokeRenderer", "null", "FrontBufferRenderer", "null", "CanvasFrontBufferRenderer", "null", "GLFrontBufferRenderer", "null", "MultiBufferInputConsumer", "null", "HandwritingInitiator", "null", "DigitalInkRecognizerOptions", "null", "DigitalInkRecognitionModel", "null", "DigitalInkRecognitionModelIdentifier", "null", "RecognitionCandidate", "null", "StrokeBuilder", "null", "ExperimentalInkCustomShapeWorkflowApi", "null", "BrushBehavior", "null", "TargetNode", "null", "EasingFunction", "null", "ColorFunction", "null", "TextureBitmapStore", "null", "PartitionedMesh", "null", "MeshFormat", "null", "ImmutableVec", "null", "MutableVec", "null", "ImmutableBox", "null", "MutableBox", "null", "AffineTransform", "null", "Parallelogram", "null", "ImmutableParallelogram", "null", "getToolType", "null", "getToolMajor", "null", "getToolMinor", "null", "getHistoricalToolMajor", "null", "getHistoricalToolMinor", "null", "getPressure", "null", "getOrientation", "null", "getAxisValue", "null", "getButtonState", "null", "getMotionRange", "null", "hasSource", "null", "supportsSource", "null", "startStylusHandwriting", "null", "isStylusHandwritingAvailable", "null", "startHandwriting", "null", "setHandwritingBoundsOffsets", "null", "setHandwritingDelegatorCallback", "null", "setHandwritingDelegateFlags", "null", "null", "null", "TOOL_TYPE_STYLUS", "null", "TOOL_TYPE_ERASER", "null", "TOOL_TYPE_FINGER", "null", "TOOL_TYPE_MOUSE", "null", "AXIS_TILT", "null", "AXIS_PRESSURE", "null", "AXIS_ORIENTATION", "null", "AXIS_DISTANCE", "null", "BUTTON_STYLUS_PRIMARY", "null", "BUTTON_STYLUS_SECONDARY", "null", "ACTION_HOVER_ENTER", "null", "ACTION_HOVER_EXIT", "null", "ACTION_HOVER_MOVE", "null", "SOURCE_STYLUS", "null", "SOURCE_BLUETOOTH_STYLUS", "null", "SOURCE_TOUCHSCREEN", "null", "SOURCE_MOUSE", "null", "SOURCE_TOUCHPAD", "null", "HANDWRITING_DELEGATE_FLAG_HOME_DELEGATOR_ALLOWED", "null", "HANDWRITING_DELEGATE_FLAG_NO_IME", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("MotionEvent a0 = null; PointerCoords a1 = null; PointerProperties a2 = null; PointerEvent a3 = null; PointerType a4 = null; PointerId a5 = null; InputDevice a6 = null; MotionRange a7 = null; DigitalInkRecognizer a8 = null; InkStrokeModeler a9 = null; StrokeModelerParams a10 = null; WobbleSmoother a11 = null; PositionModeler a12 = null; StylusStateModeler a13 = null; StrokeInput a14 = null; StrokeInputBatch a15 = null; ImmutableStrokeInputBatch a16 = null; MutableStrokeInputBatch a17 = null; MotionEventPredictor a18 = null; InProgressStrokes a19 = null; InProgressStroke a20 = null; InProgressStrokesView a21 = null; InProgressStrokesFinishedListener a22 = null; LatencyDataCallback a23 = null; BrushFamily a24 = null; BrushPaint a25 = null; BrushCoat a26 = null; StockBrushes a27 = null; InputToolType a28 = null; SelfOverlap a29 = null; CanvasStrokeRenderer a30 = null; GlStrokeRenderer a31 = null; StrokeRenderer a32 = null; FrontBufferRenderer a33 = null; CanvasFrontBufferRenderer a34 = null; GLFrontBufferRenderer a35 = null; MultiBufferInputConsumer a36 = null; HandwritingInitiator a37 = null; DigitalInkRecognizerOptions a38 = null; DigitalInkRecognitionModel a39 = null; DigitalInkRecognitionModelIdentifier a40 = null; RecognitionCandidate a41 = null; StrokeBuilder a42 = null; ExperimentalInkCustomShapeWorkflowApi a43 = null; BrushBehavior a44 = null; TargetNode a45 = null; EasingFunction a46 = null; ColorFunction a47 = null; TextureBitmapStore a48 = null; PartitionedMesh a49 = null; MeshFormat a50 = null; ImmutableVec a51 = null; MutableVec a52 = null; ImmutableBox a53 = null; MutableBox a54 = null; AffineTransform a55 = null; Parallelogram a56 = null; ImmutableParallelogram a57 = null; getToolType a58 = null; getToolMajor a59 = null; getToolMinor a60 = null; getHistoricalToolMajor a61 = null; getHistoricalToolMinor a62 = null; getPressure a63 = null; getOrientation a64 = null; getAxisValue a65 = null; getButtonState a66 = null; getMotionRange a67 = null; hasSource a68 = null; supportsSource a69 = null; startStylusHandwriting a70 = null; isStylusHandwritingAvailable a71 = null; startHandwriting a72 = null; setHandwritingBoundsOffsets a73 = null; setHandwritingDelegatorCallback a74 = null; setHandwritingDelegateFlags a75 = null; record a76 = null; predict a77 = null; TOOL_TYPE_STYLUS a78 = null; TOOL_TYPE_ERASER a79 = null; TOOL_TYPE_FINGER a80 = null; TOOL_TYPE_MOUSE a81 = null; AXIS_TILT a82 = null; AXIS_PRESSURE a83 = null; AXIS_ORIENTATION a84 = null; AXIS_DISTANCE a85 = null; BUTTON_STYLUS_PRIMARY a86 = null; BUTTON_STYLUS_SECONDARY a87 = null; ACTION_HOVER_ENTER a88 = null; ACTION_HOVER_EXIT a89 = null; ACTION_HOVER_MOVE a90 = null; SOURCE_STYLUS a91 = null; SOURCE_BLUETOOTH_STYLUS a92 = null; SOURCE_TOUCHSCREEN a93 = null; SOURCE_MOUSE a94 = null; SOURCE_TOUCHPAD a95 = null; HANDWRITING_DELEGATE_FLAG_HOME_DELEGATOR_ALLOWED a96 = null; HANDWRITING_DELEGATE_FLAG_NO_IME a97 = null; Ink a98 = null; Stroke a99 = null; Brush a100 = null; Pencil a101 = null; Stylus a102 = null; Eraser a103 = null; Canvas a104 = null; pressure a105 = null; tilt a106 = null; hover a107 = null; androidx a108 = null; ink a109 = null; stylus a110 = null; pencil a111 = null; handwriting a112 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("MotionEvent a0 = null; PointerCoords a1 = null; PointerProperties a2 = null; PointerEvent a3 = null; PointerType a4 = null; PointerId a5 = null; InputDevice a6 = null; MotionRange a7 = null; DigitalInkRecognizer a8 = null; InkStrokeModeler a9 = null; StrokeModelerParams a10 = null; WobbleSmoother a11 = null; PositionModeler a12 = null; StylusStateModeler a13 = null; StrokeInput a14 = null; StrokeInputBatch a15 = null; ImmutableStrokeInputBatch a16 = null; MutableStrokeInputBatch a17 = null; MotionEventPredictor a18 = null; InProgressStrokes a19 = null; InProgressStroke a20 = null; InProgressStrokesView a21 = null; InProgressStrokesFinishedListener a22 = null; LatencyDataCallback a23 = null; BrushFamily a24 = null; BrushPaint a25 = null; BrushCoat a26 = null; StockBrushes a27 = null; InputToolType a28 = null; SelfOverlap a29 = null; CanvasStrokeRenderer a30 = null; GlStrokeRenderer a31 = null; StrokeRenderer a32 = null; FrontBufferRenderer a33 = null; CanvasFrontBufferRenderer a34 = null; GLFrontBufferRenderer a35 = null; MultiBufferInputConsumer a36 = null; HandwritingInitiator a37 = null; DigitalInkRecognizerOptions a38 = null; DigitalInkRecognitionModel a39 = null; DigitalInkRecognitionModelIdentifier a40 = null; RecognitionCandidate a41 = null; StrokeBuilder a42 = null; ExperimentalInkCustomShapeWorkflowApi a43 = null; BrushBehavior a44 = null; TargetNode a45 = null; EasingFunction a46 = null; ColorFunction a47 = null; TextureBitmapStore a48 = null; PartitionedMesh a49 = null; MeshFormat a50 = null; ImmutableVec a51 = null; MutableVec a52 = null; ImmutableBox a53 = null; MutableBox a54 = null; AffineTransform a55 = null; Parallelogram a56 = null; ImmutableParallelogram a57 = null; getToolType a58 = null; getToolMajor a59 = null; getToolMinor a60 = null; getHistoricalToolMajor a61 = null; getHistoricalToolMinor a62 = null; getPressure a63 = null; getOrientation a64 = null; getAxisValue a65 = null; getButtonState a66 = null; getMotionRange a67 = null; hasSource a68 = null; supportsSource a69 = null; startStylusHandwriting a70 = null; isStylusHandwritingAvailable a71 = null; startHandwriting a72 = null; setHandwritingBoundsOffsets a73 = null; setHandwritingDelegatorCallback a74 = null; setHandwritingDelegateFlags a75 = null; record a76 = null; predict a77 = null; TOOL_TYPE_STYLUS a78 = null; TOOL_TYPE_ERASER a79 = null; TOOL_TYPE_FINGER a80 = null; TOOL_TYPE_MOUSE a81 = null; AXIS_TILT a82 = null; AXIS_PRESSURE a83 = null; AXIS_ORIENTATION a84 = null; AXIS_DISTANCE a85 = null; BUTTON_STYLUS_PRIMARY a86 = null; BUTTON_STYLUS_SECONDARY a87 = null; ACTION_HOVER_ENTER a88 = null; ACTION_HOVER_EXIT a89 = null; ACTION_HOVER_MOVE a90 = null; SOURCE_STYLUS a91 = null; SOURCE_BLUETOOTH_STYLUS a92 = null; SOURCE_TOUCHSCREEN a93 = null; SOURCE_MOUSE a94 = null; SOURCE_TOUCHPAD a95 = null; HANDWRITING_DELEGATE_FLAG_HOME_DELEGATOR_ALLOWED a96 = null; HANDWRITING_DELEGATE_FLAG_NO_IME a97 = null; Ink a98 = null; Stroke a99 = null; Brush a100 = null; Pencil a101 = null; Stylus a102 = null; Eraser a103 = null; Canvas a104 = null; pressure a105 = null; tilt a106 = null; hover a107 = null; androidx a108 = null; ink a109 = null; stylus a110 = null; pencil a111 = null; handwriting a112 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("MotionEvent", "null", "InkStrokeModeler", "null", "MotionEventPredictor", "null", "InProgressStrokes", "null", "DigitalInkRecognizer", "null", "getToolType", "null", "TOOL_TYPE_STYLUS", "null", "AXIS_TILT", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("MotionEvent a0 = null; InkStrokeModeler a1 = null; MotionEventPredictor a2 = null; InProgressStrokes a3 = null; DigitalInkRecognizer a4 = null; getToolType a5 = null; TOOL_TYPE_STYLUS a6 = null; AXIS_TILT a7 = null; Ink a8 = null; Stroke a9 = null; Pencil a10 = null; androidx a11 = null; ink a12 = null; stylus a13 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("MotionEvent a0 = null; InkStrokeModeler a1 = null; MotionEventPredictor a2 = null; InProgressStrokes a3 = null; DigitalInkRecognizer a4 = null; getToolType a5 = null; TOOL_TYPE_STYLUS a6 = null; AXIS_TILT a7 = null; Ink a8 = null; Stroke a9 = null; Pencil a10 = null; androidx a11 = null; ink a12 = null; stylus a13 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("UIPencilInteraction", "nil", "UIPencilInteractionDelegate", "nil", "PKCanvasView", "nil", "PKCanvasViewDelegate", "nil", "PKDrawing", "nil", "PKStroke", "nil", "PKStrokePoint", "nil", "PKStrokePath", "nil", "PKInkingTool", "nil", "PKEraserTool", "nil", "PKLassoTool", "nil", "PKToolPicker", "nil", "PKTool", "nil", "PKToolPickerObserver", "nil", "PKInk", "nil", "UIPencilPreferredActionIgnore", "nil", "UIPencilPreferredActionSwitchPrevious", "nil", "UIPencilPreferredActionSwitchEraser", "nil", "UIPencilPreferredActionShowColorPalette", "nil", "UIPencilPreferredActionShowInkAttributes", "nil", "UIPencilPreferredActionShowContextualPalette", "nil", "UIPencilPreferredActionRunSystemShortcut", "nil", "PKInkTypePen", "nil", "PKInkTypeMarker", "nil", "PKInkTypePencil", "nil", "PKInkTypeMonoline", "nil", "PKInkTypeFountainPen", "nil", "PKInkTypeWatercolor", "nil", "PKInkTypeCrayon", "nil", "PKCanvasDrawingPolicyDefault", "nil", "PKCanvasDrawingPolicyAnyInput", "nil", "PKCanvasDrawingPolicyPencilOnly", "nil", "PKEraserToolTypeBitmap", "nil", "PKEraserToolTypeVector", "nil", "PKEraserToolTypeFixedWidthBitmap", "nil", "UITouchTypePencil", "nil", "altitudeAngle", "nil", "azimuthAngle", "nil", "maximumPossibleForce", "nil", "pencilInteractionDidTap", "nil", "preferredTapAction", "nil", "drawingPolicy", "nil", "allowsFingerDrawing", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UIPencilInteraction *a0 = nil; UIPencilInteractionDelegate *a1 = nil; PKCanvasView *a2 = nil; PKCanvasViewDelegate *a3 = nil; PKDrawing *a4 = nil; PKStroke *a5 = nil; PKStrokePoint *a6 = nil; PKStrokePath *a7 = nil; PKInkingTool *a8 = nil; PKEraserTool *a9 = nil; PKLassoTool *a10 = nil; PKToolPicker *a11 = nil; PKTool *a12 = nil; PKToolPickerObserver *a13 = nil; PKInk *a14 = nil; UIPencilPreferredActionIgnore *a15 = nil; UIPencilPreferredActionSwitchPrevious *a16 = nil; UIPencilPreferredActionSwitchEraser *a17 = nil; UIPencilPreferredActionShowColorPalette *a18 = nil; UIPencilPreferredActionShowInkAttributes *a19 = nil; UIPencilPreferredActionShowContextualPalette *a20 = nil; UIPencilPreferredActionRunSystemShortcut *a21 = nil; PKInkTypePen *a22 = nil; PKInkTypeMarker *a23 = nil; PKInkTypePencil *a24 = nil; PKInkTypeMonoline *a25 = nil; PKInkTypeFountainPen *a26 = nil; PKInkTypeWatercolor *a27 = nil; PKInkTypeCrayon *a28 = nil; PKCanvasDrawingPolicyDefault *a29 = nil; PKCanvasDrawingPolicyAnyInput *a30 = nil; PKCanvasDrawingPolicyPencilOnly *a31 = nil; PKEraserToolTypeBitmap *a32 = nil; PKEraserToolTypeVector *a33 = nil; PKEraserToolTypeFixedWidthBitmap *a34 = nil; UITouchTypePencil *a35 = nil; altitudeAngle *a36 = nil; azimuthAngle *a37 = nil; maximumPossibleForce *a38 = nil; pencilInteractionDidTap *a39 = nil; preferredTapAction *a40 = nil; drawingPolicy *a41 = nil; allowsFingerDrawing *a42 = nil; Pencil *a43 = nil; Ink *a44 = nil; Stroke *a45 = nil; Canvas *a46 = nil; Eraser *a47 = nil; Drawing *a48 = nil; force *a49 = nil; hover *a50 = nil; pencilkit *a51 = nil; pencil *a52 = nil; stylus *a53 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UIPencilInteraction *a0 = nil; UIPencilInteractionDelegate *a1 = nil; PKCanvasView *a2 = nil; PKCanvasViewDelegate *a3 = nil; PKDrawing *a4 = nil; PKStroke *a5 = nil; PKStrokePoint *a6 = nil; PKStrokePath *a7 = nil; PKInkingTool *a8 = nil; PKEraserTool *a9 = nil; PKLassoTool *a10 = nil; PKToolPicker *a11 = nil; PKTool *a12 = nil; PKToolPickerObserver *a13 = nil; PKInk *a14 = nil; UIPencilPreferredActionIgnore *a15 = nil; UIPencilPreferredActionSwitchPrevious *a16 = nil; UIPencilPreferredActionSwitchEraser *a17 = nil; UIPencilPreferredActionShowColorPalette *a18 = nil; UIPencilPreferredActionShowInkAttributes *a19 = nil; UIPencilPreferredActionShowContextualPalette *a20 = nil; UIPencilPreferredActionRunSystemShortcut *a21 = nil; PKInkTypePen *a22 = nil; PKInkTypeMarker *a23 = nil; PKInkTypePencil *a24 = nil; PKInkTypeMonoline *a25 = nil; PKInkTypeFountainPen *a26 = nil; PKInkTypeWatercolor *a27 = nil; PKInkTypeCrayon *a28 = nil; PKCanvasDrawingPolicyDefault *a29 = nil; PKCanvasDrawingPolicyAnyInput *a30 = nil; PKCanvasDrawingPolicyPencilOnly *a31 = nil; PKEraserToolTypeBitmap *a32 = nil; PKEraserToolTypeVector *a33 = nil; PKEraserToolTypeFixedWidthBitmap *a34 = nil; UITouchTypePencil *a35 = nil; altitudeAngle *a36 = nil; azimuthAngle *a37 = nil; maximumPossibleForce *a38 = nil; pencilInteractionDidTap *a39 = nil; preferredTapAction *a40 = nil; drawingPolicy *a41 = nil; allowsFingerDrawing *a42 = nil; Pencil *a43 = nil; Ink *a44 = nil; Stroke *a45 = nil; Canvas *a46 = nil; Eraser *a47 = nil; Drawing *a48 = nil; force *a49 = nil; hover *a50 = nil; pencilkit *a51 = nil; pencil *a52 = nil; stylus *a53 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("UIPencilInteraction", "nil", "PKCanvasView", "nil", "PKDrawing", "nil", "PKInkTypePen", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UIPencilInteraction *a0 = nil; PKCanvasView *a1 = nil; PKDrawing *a2 = nil; PKInkTypePen *a3 = nil; pencilkit *a4 = nil; pencil *a5 = nil; stylus *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UIPencilInteraction *a0 = nil; PKCanvasView *a1 = nil; PKDrawing *a2 = nil; PKInkTypePen *a3 = nil; pencilkit *a4 = nil; pencil *a5 = nil; stylus *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun stylus363CsHtmlPythonConfirm() {
        // v0.1.363 stylus audit: C# InkCanvas and InkPresenter; HTML data-stylus and lang dye as before, Python InkCanvas stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("StylusDevice", "null", "StylusPoint", "null", "StylusPointCollection", "null", "IsPen", "null", "IsEraser", "null", "InkCanvas", "null", "InkPresenter", "null", "InkStroke", "null", "InkStrokeBuilder", "null", "InkDrawingAttributes", "null", "InkToolbar", "null", "InkToolbarBallpointPenButton", "null", "InkToolbarPencilButton", "null", "InkToolbarHighlighterButton", "null", "InkToolbarEraserButton", "null", "InkToolbarRulerButton", "null", "InkToolbarStencilButton", "null", "InkToolbarCustomPenButton", "null", "InkToolbarCustomToolButton", "null", "InkToolbarToggleButton", "null", "InkToolbarFlyoutItem", "null", "InkInputDeviceTypes", "null", "InkInputProcessingMode", "null", "InkManipulationMode", "null", "InkStrokeContainer", "null", "InkStrokeRenderingSegment", "null", "InkPoint", "null", "InkRecognizer", "null", "InkRecognizerContainer", "null", "InkRecognitionResult", "null", "InkAnalysisRoot", "null", "InkAnalyzer", "null", "InkWordNode", "null", "InkLineNode", "null", "InkParagraphNode", "null", "InkDrawingNode", "null", "InkListNode", "null", "InkNodeKind", "null", "StrokeCollection", "null", "DrawingAttributes", "null", "InkCanvasEditingMode", "null", "InkCanvasStrokeCollectedEventArgs", "null", "InkCanvasSelectionChangingEventArgs", "null", "InkCanvasGestureEventArgs", "null", "InkCanvasStrokeErasingEventArgs", "null", "InkPresenterStrokesCollectedEventArgs", "null", "InkPresenterStrokesErasedEventArgs", "null", "InkStrokeInput", "null", "InkUnprocessedInput", "null", "InkInputConfiguration", "null", "InkSynchronizer", "null", "null", "null", "Pen", "null", "null", "null", "Canvas", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("StylusDevice a0 = null; StylusPoint a1 = null; StylusPointCollection a2 = null; IsPen a3 = null; IsEraser a4 = null; InkCanvas a5 = null; InkPresenter a6 = null; InkStroke a7 = null; InkStrokeBuilder a8 = null; InkDrawingAttributes a9 = null; InkToolbar a10 = null; InkToolbarBallpointPenButton a11 = null; InkToolbarPencilButton a12 = null; InkToolbarHighlighterButton a13 = null; InkToolbarEraserButton a14 = null; InkToolbarRulerButton a15 = null; InkToolbarStencilButton a16 = null; InkToolbarCustomPenButton a17 = null; InkToolbarCustomToolButton a18 = null; InkToolbarToggleButton a19 = null; InkToolbarFlyoutItem a20 = null; InkInputDeviceTypes a21 = null; InkInputProcessingMode a22 = null; InkManipulationMode a23 = null; InkStrokeContainer a24 = null; InkStrokeRenderingSegment a25 = null; InkPoint a26 = null; InkRecognizer a27 = null; InkRecognizerContainer a28 = null; InkRecognitionResult a29 = null; InkAnalysisRoot a30 = null; InkAnalyzer a31 = null; InkWordNode a32 = null; InkLineNode a33 = null; InkParagraphNode a34 = null; InkDrawingNode a35 = null; InkListNode a36 = null; InkNodeKind a37 = null; StrokeCollection a38 = null; DrawingAttributes a39 = null; InkCanvasEditingMode a40 = null; InkCanvasStrokeCollectedEventArgs a41 = null; InkCanvasSelectionChangingEventArgs a42 = null; InkCanvasGestureEventArgs a43 = null; InkCanvasStrokeErasingEventArgs a44 = null; InkPresenterStrokesCollectedEventArgs a45 = null; InkPresenterStrokesErasedEventArgs a46 = null; InkStrokeInput a47 = null; InkUnprocessedInput a48 = null; InkInputConfiguration a49 = null; InkSynchronizer a50 = null; Ink a51 = null; Stroke a52 = null; Pen a53 = null; Pencil a54 = null; Eraser a55 = null; Canvas a56 = null; pressure a57 = null; windows a58 = null; ink a59 = null; stylus a60 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("StylusDevice a0 = null; StylusPoint a1 = null; StylusPointCollection a2 = null; IsPen a3 = null; IsEraser a4 = null; InkCanvas a5 = null; InkPresenter a6 = null; InkStroke a7 = null; InkStrokeBuilder a8 = null; InkDrawingAttributes a9 = null; InkToolbar a10 = null; InkToolbarBallpointPenButton a11 = null; InkToolbarPencilButton a12 = null; InkToolbarHighlighterButton a13 = null; InkToolbarEraserButton a14 = null; InkToolbarRulerButton a15 = null; InkToolbarStencilButton a16 = null; InkToolbarCustomPenButton a17 = null; InkToolbarCustomToolButton a18 = null; InkToolbarToggleButton a19 = null; InkToolbarFlyoutItem a20 = null; InkInputDeviceTypes a21 = null; InkInputProcessingMode a22 = null; InkManipulationMode a23 = null; InkStrokeContainer a24 = null; InkStrokeRenderingSegment a25 = null; InkPoint a26 = null; InkRecognizer a27 = null; InkRecognizerContainer a28 = null; InkRecognitionResult a29 = null; InkAnalysisRoot a30 = null; InkAnalyzer a31 = null; InkWordNode a32 = null; InkLineNode a33 = null; InkParagraphNode a34 = null; InkDrawingNode a35 = null; InkListNode a36 = null; InkNodeKind a37 = null; StrokeCollection a38 = null; DrawingAttributes a39 = null; InkCanvasEditingMode a40 = null; InkCanvasStrokeCollectedEventArgs a41 = null; InkCanvasSelectionChangingEventArgs a42 = null; InkCanvasGestureEventArgs a43 = null; InkCanvasStrokeErasingEventArgs a44 = null; InkPresenterStrokesCollectedEventArgs a45 = null; InkPresenterStrokesErasedEventArgs a46 = null; InkStrokeInput a47 = null; InkUnprocessedInput a48 = null; InkInputConfiguration a49 = null; InkSynchronizer a50 = null; Ink a51 = null; Stroke a52 = null; Pen a53 = null; Pencil a54 = null; Eraser a55 = null; Canvas a56 = null; pressure a57 = null; windows a58 = null; ink a59 = null; stylus a60 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("InkCanvas", "null", "InkPresenter", "null", "InkStroke", "null", "StylusDevice", "null", "null", "null", "null", "bool", "true"),
            keywords("InkCanvas a0 = null; InkPresenter a1 = null; InkStroke a2 = null; StylusDevice a3 = null; windows a4 = null; ink a5 = null; stylus a6 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("InkCanvas a0 = null; InkPresenter a1 = null; InkStroke a2 = null; StylusDevice a3 = null; windows a4 = null; ink a5 = null; stylus a6 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-stylus", "lang", "</div", "<script", "</script"),
            keywords("<div data-stylus=\"app\" lang=\"en\"></div><script>const a = stylus;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-stylus=\"app\" lang=\"en\"></div><script>const a = stylus;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-stylus", "lang", "</div"),
            keywords("<div data-stylus=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-stylus=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = InkCanvas\nb = UIPencilInteraction\nc = PKCanvasView\nd = PointerEvent\ne = stylus\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = InkCanvas\nb = UIPencilInteraction\nc = PKCanvasView\nd = PointerEvent\ne = stylus\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = InkCanvas\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = InkCanvas\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: InkCanvas = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: InkCanvas = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 363\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 363\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 363\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 363\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = InkCanvas\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = InkCanvas\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 363; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 363; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 363\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 363\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 363\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 363\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 363; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 363; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 363; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 363; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            listOf("inc", "eax", "ret"),
            keywords("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            strings("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            keywords("InkCanvas true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("InkCanvas true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("InkCanvasManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("InkCanvasManager true", SyntaxLanguage.PLAIN)
        )
    }
}
