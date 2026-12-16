package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageQrTest: QR and barcode audit tests in
 * v0.1.325 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageQrTest {

    @Test
    fun qr325KotlinJavaJsSwift() {
        // v0.1.325 QR and barcode audit: Kotlin BarcodeScanner and QRCodeWriter, Java BarcodeScanner and MultiFormatWriter, JS BrowserMultiFormatReader and QRCode, Swift AVCaptureMetadataOutput and CodeScannerView dye; AppBarcode and AVFoundation stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "BarcodeScanner", "val", "BarcodeScannerOptions", "val", "BarcodeScanning", "val", "Barcode", "val", "BarcodeFormat", "val", "BarcodeDetector", "val", "MultiFormatWriter", "val", "MultiFormatReader", "val", "QRCodeWriter", "val", "QRCodeReader", "val", "Code128Writer", "val", "Code39Writer", "val", "Code93Writer", "val", "EAN13Writer", "val", "EAN8Writer", "val", "UPCAWriter", "val", "UPCEWriter", "val", "ITFWriter", "val", "PDF417Writer", "val", "DataMatrixWriter", "val", "AztecWriter", "val", "CodaBarWriter", "val", "Result", "val", "ResultPoint", "val", "ResultMetadataType", "val", "BinaryBitmap", "val", "LuminanceSource", "val", "RGBLuminanceSource", "val", "PlanarYUVLuminanceSource", "val", "HybridBinarizer", "val", "GlobalHistogramBinarizer", "val", "Binarizer", "val", "BitMatrix", "val", "BitArray", "val", "EncodeHintType", "val", "DecodeHintType", "val", "Writer", "val", "Reader", "val", "MultiFormatOneDReader", "val", "OneDReader", "val", "Detector", "val", "Decoder", "val", "GenericGF", "val", "ReedSolomonEncoder", "val", "ReedSolomonDecoder", "val", "ScanOptions", "val", "ScanContract", "val", "IntentIntegrator", "val", "IntentResult", "val", "DecoratedBarcodeView", "val", "BarcodeView", "val", "BarcodeCallback", "val", "BarcodeResult", "val", "CompoundBarcodeView", "val", "CameraPreview", "val", "InputImage", "val", "rememberQrCodePainter", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: BarcodeScanner = x; val a1: BarcodeScannerOptions = x; val a2: BarcodeScanning = x; val a3: Barcode = x; val a4: BarcodeFormat = x; val a5: BarcodeDetector = x; val a6: MultiFormatWriter = x; val a7: MultiFormatReader = x; val a8: QRCodeWriter = x; val a9: QRCodeReader = x; val a10: Code128Writer = x; val a11: Code39Writer = x; val a12: Code93Writer = x; val a13: EAN13Writer = x; val a14: EAN8Writer = x; val a15: UPCAWriter = x; val a16: UPCEWriter = x; val a17: ITFWriter = x; val a18: PDF417Writer = x; val a19: DataMatrixWriter = x; val a20: AztecWriter = x; val a21: CodaBarWriter = x; val a22: Result = x; val a23: ResultPoint = x; val a24: ResultMetadataType = x; val a25: BinaryBitmap = x; val a26: LuminanceSource = x; val a27: RGBLuminanceSource = x; val a28: PlanarYUVLuminanceSource = x; val a29: HybridBinarizer = x; val a30: GlobalHistogramBinarizer = x; val a31: Binarizer = x; val a32: BitMatrix = x; val a33: BitArray = x; val a34: EncodeHintType = x; val a35: DecodeHintType = x; val a36: Writer = x; val a37: Reader = x; val a38: MultiFormatOneDReader = x; val a39: OneDReader = x; val a40: Detector = x; val a41: Decoder = x; val a42: GenericGF = x; val a43: ReedSolomonEncoder = x; val a44: ReedSolomonDecoder = x; val a45: ScanOptions = x; val a46: ScanContract = x; val a47: IntentIntegrator = x; val a48: IntentResult = x; val a49: DecoratedBarcodeView = x; val a50: BarcodeView = x; val a51: BarcodeCallback = x; val a52: BarcodeResult = x; val a53: CompoundBarcodeView = x; val a54: CameraPreview = x; val a55: InputImage = x; val a56: rememberQrCodePainter = x; val a57: AppBarcode = x; val a58: zxing = x; val a59: mlkit = x; val a60: barcode = x; val a61: qrcode = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BarcodeScanner = x; val a1: BarcodeScannerOptions = x; val a2: BarcodeScanning = x; val a3: Barcode = x; val a4: BarcodeFormat = x; val a5: BarcodeDetector = x; val a6: MultiFormatWriter = x; val a7: MultiFormatReader = x; val a8: QRCodeWriter = x; val a9: QRCodeReader = x; val a10: Code128Writer = x; val a11: Code39Writer = x; val a12: Code93Writer = x; val a13: EAN13Writer = x; val a14: EAN8Writer = x; val a15: UPCAWriter = x; val a16: UPCEWriter = x; val a17: ITFWriter = x; val a18: PDF417Writer = x; val a19: DataMatrixWriter = x; val a20: AztecWriter = x; val a21: CodaBarWriter = x; val a22: Result = x; val a23: ResultPoint = x; val a24: ResultMetadataType = x; val a25: BinaryBitmap = x; val a26: LuminanceSource = x; val a27: RGBLuminanceSource = x; val a28: PlanarYUVLuminanceSource = x; val a29: HybridBinarizer = x; val a30: GlobalHistogramBinarizer = x; val a31: Binarizer = x; val a32: BitMatrix = x; val a33: BitArray = x; val a34: EncodeHintType = x; val a35: DecodeHintType = x; val a36: Writer = x; val a37: Reader = x; val a38: MultiFormatOneDReader = x; val a39: OneDReader = x; val a40: Detector = x; val a41: Decoder = x; val a42: GenericGF = x; val a43: ReedSolomonEncoder = x; val a44: ReedSolomonDecoder = x; val a45: ScanOptions = x; val a46: ScanContract = x; val a47: IntentIntegrator = x; val a48: IntentResult = x; val a49: DecoratedBarcodeView = x; val a50: BarcodeView = x; val a51: BarcodeCallback = x; val a52: BarcodeResult = x; val a53: CompoundBarcodeView = x; val a54: CameraPreview = x; val a55: InputImage = x; val a56: rememberQrCodePainter = x; val a57: AppBarcode = x; val a58: zxing = x; val a59: mlkit = x; val a60: barcode = x; val a61: qrcode = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "BarcodeScanner", "val", "QRCodeWriter", "val", "val", "BarcodeFormat", "val", "true"),
            keywords("val a: BarcodeScanner = f; val b: QRCodeWriter = s; val c: AppBarcode = v; val d: BarcodeFormat = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: BarcodeScanner = f; val b: QRCodeWriter = s; val c: AppBarcode = v; val d: BarcodeFormat = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("BarcodeScanner", "null", "BarcodeScannerOptions", "null", "BarcodeScanning", "null", "Barcode", "null", "BarcodeFormat", "null", "BarcodeDetector", "null", "MultiFormatWriter", "null", "MultiFormatReader", "null", "QRCodeWriter", "null", "QRCodeReader", "null", "Code128Writer", "null", "Code39Writer", "null", "Code93Writer", "null", "EAN13Writer", "null", "EAN8Writer", "null", "UPCAWriter", "null", "UPCEWriter", "null", "ITFWriter", "null", "PDF417Writer", "null", "DataMatrixWriter", "null", "AztecWriter", "null", "CodaBarWriter", "null", "Result", "null", "ResultPoint", "null", "ResultMetadataType", "null", "BinaryBitmap", "null", "LuminanceSource", "null", "RGBLuminanceSource", "null", "PlanarYUVLuminanceSource", "null", "HybridBinarizer", "null", "GlobalHistogramBinarizer", "null", "Binarizer", "null", "BitMatrix", "null", "BitArray", "null", "EncodeHintType", "null", "DecodeHintType", "null", "Writer", "null", "Reader", "null", "MultiFormatOneDReader", "null", "OneDReader", "null", "Detector", "null", "Decoder", "null", "GenericGF", "null", "ReedSolomonEncoder", "null", "ReedSolomonDecoder", "null", "ScanOptions", "null", "ScanContract", "null", "IntentIntegrator", "null", "IntentResult", "null", "DecoratedBarcodeView", "null", "BarcodeView", "null", "BarcodeCallback", "null", "BarcodeResult", "null", "CompoundBarcodeView", "null", "CameraPreview", "null", "InputImage", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("BarcodeScanner a0 = null; BarcodeScannerOptions a1 = null; BarcodeScanning a2 = null; Barcode a3 = null; BarcodeFormat a4 = null; BarcodeDetector a5 = null; MultiFormatWriter a6 = null; MultiFormatReader a7 = null; QRCodeWriter a8 = null; QRCodeReader a9 = null; Code128Writer a10 = null; Code39Writer a11 = null; Code93Writer a12 = null; EAN13Writer a13 = null; EAN8Writer a14 = null; UPCAWriter a15 = null; UPCEWriter a16 = null; ITFWriter a17 = null; PDF417Writer a18 = null; DataMatrixWriter a19 = null; AztecWriter a20 = null; CodaBarWriter a21 = null; Result a22 = null; ResultPoint a23 = null; ResultMetadataType a24 = null; BinaryBitmap a25 = null; LuminanceSource a26 = null; RGBLuminanceSource a27 = null; PlanarYUVLuminanceSource a28 = null; HybridBinarizer a29 = null; GlobalHistogramBinarizer a30 = null; Binarizer a31 = null; BitMatrix a32 = null; BitArray a33 = null; EncodeHintType a34 = null; DecodeHintType a35 = null; Writer a36 = null; Reader a37 = null; MultiFormatOneDReader a38 = null; OneDReader a39 = null; Detector a40 = null; Decoder a41 = null; GenericGF a42 = null; ReedSolomonEncoder a43 = null; ReedSolomonDecoder a44 = null; ScanOptions a45 = null; ScanContract a46 = null; IntentIntegrator a47 = null; IntentResult a48 = null; DecoratedBarcodeView a49 = null; BarcodeView a50 = null; BarcodeCallback a51 = null; BarcodeResult a52 = null; CompoundBarcodeView a53 = null; CameraPreview a54 = null; InputImage a55 = null; AppBarcode a56 = null; zxing a57 = null; mlkit a58 = null; vision a59 = null; barcode a60 = null; qrcode a61 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("BarcodeScanner a0 = null; BarcodeScannerOptions a1 = null; BarcodeScanning a2 = null; Barcode a3 = null; BarcodeFormat a4 = null; BarcodeDetector a5 = null; MultiFormatWriter a6 = null; MultiFormatReader a7 = null; QRCodeWriter a8 = null; QRCodeReader a9 = null; Code128Writer a10 = null; Code39Writer a11 = null; Code93Writer a12 = null; EAN13Writer a13 = null; EAN8Writer a14 = null; UPCAWriter a15 = null; UPCEWriter a16 = null; ITFWriter a17 = null; PDF417Writer a18 = null; DataMatrixWriter a19 = null; AztecWriter a20 = null; CodaBarWriter a21 = null; Result a22 = null; ResultPoint a23 = null; ResultMetadataType a24 = null; BinaryBitmap a25 = null; LuminanceSource a26 = null; RGBLuminanceSource a27 = null; PlanarYUVLuminanceSource a28 = null; HybridBinarizer a29 = null; GlobalHistogramBinarizer a30 = null; Binarizer a31 = null; BitMatrix a32 = null; BitArray a33 = null; EncodeHintType a34 = null; DecodeHintType a35 = null; Writer a36 = null; Reader a37 = null; MultiFormatOneDReader a38 = null; OneDReader a39 = null; Detector a40 = null; Decoder a41 = null; GenericGF a42 = null; ReedSolomonEncoder a43 = null; ReedSolomonDecoder a44 = null; ScanOptions a45 = null; ScanContract a46 = null; IntentIntegrator a47 = null; IntentResult a48 = null; DecoratedBarcodeView a49 = null; BarcodeView a50 = null; BarcodeCallback a51 = null; BarcodeResult a52 = null; CompoundBarcodeView a53 = null; CameraPreview a54 = null; InputImage a55 = null; AppBarcode a56 = null; zxing a57 = null; mlkit a58 = null; vision a59 = null; barcode a60 = null; qrcode a61 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("BarcodeScanner", "null", "MultiFormatWriter", "null", "boolean", "true"),
            keywords("BarcodeScanner a = null; MultiFormatWriter b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("BarcodeScanner a = null; MultiFormatWriter b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "BrowserMultiFormatReader", "const", "BrowserQRCodeReader", "const", "BrowserBarcodeReader", "const", "BrowserCodeReader", "const", "BrowserAztecCodeReader", "const", "BrowserDatamatrixCodeReader", "const", "BrowserPDF417Reader", "const", "MultiFormatReader", "const", "MultiFormatWriter", "const", "QRCodeReader", "const", "QRCodeWriter", "const", "BarcodeFormat", "const", "DecodeHintType", "const", "EncodeHintType", "const", "Result", "const", "ResultPoint", "const", "ResultMetadataType", "const", "BinaryBitmap", "const", "HybridBinarizer", "const", "GlobalHistogramBinarizer", "const", "LuminanceSource", "const", "RGBLuminanceSource", "const", "HTMLCanvasElementLuminanceSource", "const", "BitMatrix", "const", "BitArray", "const", "AztecCodeReader", "const", "DataMatrixReader", "const", "PDF417Reader", "const", "Code128Reader", "const", "Code39Reader", "const", "Code93Reader", "const", "EAN13Reader", "const", "EAN8Reader", "const", "UPCAReader", "const", "UPCEReader", "const", "ITFReader", "const", "OneDReader", "const", "Html5Qrcode", "const", "Html5QrcodeScanner", "const", "Html5QrcodeSupportedFormats", "const", "Html5QrcodeScannerState", "const", "BarcodeDetector", "const", "DetectedBarcode", "const", "jsQR", "const", "QRCode", "const", "Quagga", "const", "const", "const", "const", "decode", "const", "const", "true"),
            keywords("const a0 = BrowserMultiFormatReader; const a1 = BrowserQRCodeReader; const a2 = BrowserBarcodeReader; const a3 = BrowserCodeReader; const a4 = BrowserAztecCodeReader; const a5 = BrowserDatamatrixCodeReader; const a6 = BrowserPDF417Reader; const a7 = MultiFormatReader; const a8 = MultiFormatWriter; const a9 = QRCodeReader; const a10 = QRCodeWriter; const a11 = BarcodeFormat; const a12 = DecodeHintType; const a13 = EncodeHintType; const a14 = Result; const a15 = ResultPoint; const a16 = ResultMetadataType; const a17 = BinaryBitmap; const a18 = HybridBinarizer; const a19 = GlobalHistogramBinarizer; const a20 = LuminanceSource; const a21 = RGBLuminanceSource; const a22 = HTMLCanvasElementLuminanceSource; const a23 = BitMatrix; const a24 = BitArray; const a25 = AztecCodeReader; const a26 = DataMatrixReader; const a27 = PDF417Reader; const a28 = Code128Reader; const a29 = Code39Reader; const a30 = Code93Reader; const a31 = EAN13Reader; const a32 = EAN8Reader; const a33 = UPCAReader; const a34 = UPCEReader; const a35 = ITFReader; const a36 = OneDReader; const a37 = Html5Qrcode; const a38 = Html5QrcodeScanner; const a39 = Html5QrcodeSupportedFormats; const a40 = Html5QrcodeScannerState; const a41 = BarcodeDetector; const a42 = DetectedBarcode; const a43 = jsQR; const a44 = QRCode; const a45 = Quagga; const a46 = AppBarcode; const a47 = qrcode; const a48 = zxing; const a49 = decode; const a50 = scan; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = BrowserMultiFormatReader; const a1 = BrowserQRCodeReader; const a2 = BrowserBarcodeReader; const a3 = BrowserCodeReader; const a4 = BrowserAztecCodeReader; const a5 = BrowserDatamatrixCodeReader; const a6 = BrowserPDF417Reader; const a7 = MultiFormatReader; const a8 = MultiFormatWriter; const a9 = QRCodeReader; const a10 = QRCodeWriter; const a11 = BarcodeFormat; const a12 = DecodeHintType; const a13 = EncodeHintType; const a14 = Result; const a15 = ResultPoint; const a16 = ResultMetadataType; const a17 = BinaryBitmap; const a18 = HybridBinarizer; const a19 = GlobalHistogramBinarizer; const a20 = LuminanceSource; const a21 = RGBLuminanceSource; const a22 = HTMLCanvasElementLuminanceSource; const a23 = BitMatrix; const a24 = BitArray; const a25 = AztecCodeReader; const a26 = DataMatrixReader; const a27 = PDF417Reader; const a28 = Code128Reader; const a29 = Code39Reader; const a30 = Code93Reader; const a31 = EAN13Reader; const a32 = EAN8Reader; const a33 = UPCAReader; const a34 = UPCEReader; const a35 = ITFReader; const a36 = OneDReader; const a37 = Html5Qrcode; const a38 = Html5QrcodeScanner; const a39 = Html5QrcodeSupportedFormats; const a40 = Html5QrcodeScannerState; const a41 = BarcodeDetector; const a42 = DetectedBarcode; const a43 = jsQR; const a44 = QRCode; const a45 = Quagga; const a46 = AppBarcode; const a47 = qrcode; const a48 = zxing; const a49 = decode; const a50 = scan; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "BrowserMultiFormatReader", "const", "QRCode", "const", "BarcodeDetector", "const", "true"),
            keywords("const a = BrowserMultiFormatReader; const n = QRCode; const e = BarcodeDetector; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a = BrowserMultiFormatReader; const n = QRCode; const e = BarcodeDetector; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "BrowserMultiFormatReader", "let", "BrowserQRCodeReader", "let", "BrowserBarcodeReader", "let", "BrowserCodeReader", "let", "BrowserAztecCodeReader", "let", "BrowserDatamatrixCodeReader", "let", "BrowserPDF417Reader", "let", "MultiFormatReader", "let", "MultiFormatWriter", "let", "QRCodeReader", "let", "QRCodeWriter", "let", "BarcodeFormat", "let", "DecodeHintType", "let", "EncodeHintType", "let", "Result", "let", "ResultPoint", "let", "ResultMetadataType", "let", "BinaryBitmap", "let", "HybridBinarizer", "let", "GlobalHistogramBinarizer", "let", "LuminanceSource", "let", "RGBLuminanceSource", "let", "HTMLCanvasElementLuminanceSource", "let", "BitMatrix", "let", "BitArray", "let", "AztecCodeReader", "let", "DataMatrixReader", "let", "PDF417Reader", "let", "Code128Reader", "let", "Code39Reader", "let", "Code93Reader", "let", "EAN13Reader", "let", "EAN8Reader", "let", "UPCAReader", "let", "UPCEReader", "let", "ITFReader", "let", "OneDReader", "let", "Html5Qrcode", "let", "Html5QrcodeScanner", "let", "Html5QrcodeSupportedFormats", "let", "Html5QrcodeScannerState", "let", "BarcodeDetector", "let", "DetectedBarcode", "let", "jsQR", "let", "QRCode", "let", "Quagga", "let", "let", "let", "let", "decode", "let", "const", "boolean", "true"),
            keywords("let a0: BrowserMultiFormatReader = x; let a1: BrowserQRCodeReader = x; let a2: BrowserBarcodeReader = x; let a3: BrowserCodeReader = x; let a4: BrowserAztecCodeReader = x; let a5: BrowserDatamatrixCodeReader = x; let a6: BrowserPDF417Reader = x; let a7: MultiFormatReader = x; let a8: MultiFormatWriter = x; let a9: QRCodeReader = x; let a10: QRCodeWriter = x; let a11: BarcodeFormat = x; let a12: DecodeHintType = x; let a13: EncodeHintType = x; let a14: Result = x; let a15: ResultPoint = x; let a16: ResultMetadataType = x; let a17: BinaryBitmap = x; let a18: HybridBinarizer = x; let a19: GlobalHistogramBinarizer = x; let a20: LuminanceSource = x; let a21: RGBLuminanceSource = x; let a22: HTMLCanvasElementLuminanceSource = x; let a23: BitMatrix = x; let a24: BitArray = x; let a25: AztecCodeReader = x; let a26: DataMatrixReader = x; let a27: PDF417Reader = x; let a28: Code128Reader = x; let a29: Code39Reader = x; let a30: Code93Reader = x; let a31: EAN13Reader = x; let a32: EAN8Reader = x; let a33: UPCAReader = x; let a34: UPCEReader = x; let a35: ITFReader = x; let a36: OneDReader = x; let a37: Html5Qrcode = x; let a38: Html5QrcodeScanner = x; let a39: Html5QrcodeSupportedFormats = x; let a40: Html5QrcodeScannerState = x; let a41: BarcodeDetector = x; let a42: DetectedBarcode = x; let a43: jsQR = x; let a44: QRCode = x; let a45: Quagga = x; let a46: AppBarcode = x; let a47: qrcode = x; let a48: zxing = x; let a49: decode = x; let a50: scan = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: BrowserMultiFormatReader = x; let a1: BrowserQRCodeReader = x; let a2: BrowserBarcodeReader = x; let a3: BrowserCodeReader = x; let a4: BrowserAztecCodeReader = x; let a5: BrowserDatamatrixCodeReader = x; let a6: BrowserPDF417Reader = x; let a7: MultiFormatReader = x; let a8: MultiFormatWriter = x; let a9: QRCodeReader = x; let a10: QRCodeWriter = x; let a11: BarcodeFormat = x; let a12: DecodeHintType = x; let a13: EncodeHintType = x; let a14: Result = x; let a15: ResultPoint = x; let a16: ResultMetadataType = x; let a17: BinaryBitmap = x; let a18: HybridBinarizer = x; let a19: GlobalHistogramBinarizer = x; let a20: LuminanceSource = x; let a21: RGBLuminanceSource = x; let a22: HTMLCanvasElementLuminanceSource = x; let a23: BitMatrix = x; let a24: BitArray = x; let a25: AztecCodeReader = x; let a26: DataMatrixReader = x; let a27: PDF417Reader = x; let a28: Code128Reader = x; let a29: Code39Reader = x; let a30: Code93Reader = x; let a31: EAN13Reader = x; let a32: EAN8Reader = x; let a33: UPCAReader = x; let a34: UPCEReader = x; let a35: ITFReader = x; let a36: OneDReader = x; let a37: Html5Qrcode = x; let a38: Html5QrcodeScanner = x; let a39: Html5QrcodeSupportedFormats = x; let a40: Html5QrcodeScannerState = x; let a41: BarcodeDetector = x; let a42: DetectedBarcode = x; let a43: jsQR = x; let a44: QRCode = x; let a45: Quagga = x; let a46: AppBarcode = x; let a47: qrcode = x; let a48: zxing = x; let a49: decode = x; let a50: scan = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "BrowserMultiFormatReader", "const", "true"),
            keywords("let a: BrowserMultiFormatReader = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: BrowserMultiFormatReader = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "AVCaptureMetadataOutput", "var", "AVCaptureMetadataOutputObjectsDelegate", "var", "AVMetadataObject", "var", "AVMetadataMachineReadableCodeObject", "var", "CIFilter", "var", "CIQRCodeGenerator", "var", "CodeScanner", "var", "CodeScannerView", "var", "ScanResult", "var", "VNDetectBarcodesRequest", "var", "VNBarcodeObservation", "var", "VNBarcodeSymbology", "var", "EFQRCode", "var", "QRCode", "var", "QRCodeGenerator", "var", "BarcodeScanner", "var", "AVCaptureSession", "var", "AVCaptureDevice", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: AVCaptureMetadataOutput = x; var a1: AVCaptureMetadataOutputObjectsDelegate = x; var a2: AVMetadataObject = x; var a3: AVMetadataMachineReadableCodeObject = x; var a4: CIFilter = x; var a5: CIQRCodeGenerator = x; var a6: CodeScanner = x; var a7: CodeScannerView = x; var a8: ScanResult = x; var a9: VNDetectBarcodesRequest = x; var a10: VNBarcodeObservation = x; var a11: VNBarcodeSymbology = x; var a12: EFQRCode = x; var a13: QRCode = x; var a14: QRCodeGenerator = x; var a15: BarcodeScanner = x; var a16: AVCaptureSession = x; var a17: AVCaptureDevice = x; var a18: AppBarcode = x; var a19: AVFoundation = x; var a20: CoreImage = x; var a21: Vision = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AVCaptureMetadataOutput = x; var a1: AVCaptureMetadataOutputObjectsDelegate = x; var a2: AVMetadataObject = x; var a3: AVMetadataMachineReadableCodeObject = x; var a4: CIFilter = x; var a5: CIQRCodeGenerator = x; var a6: CodeScanner = x; var a7: CodeScannerView = x; var a8: ScanResult = x; var a9: VNDetectBarcodesRequest = x; var a10: VNBarcodeObservation = x; var a11: VNBarcodeSymbology = x; var a12: EFQRCode = x; var a13: QRCode = x; var a14: QRCodeGenerator = x; var a15: BarcodeScanner = x; var a16: AVCaptureSession = x; var a17: AVCaptureDevice = x; var a18: AppBarcode = x; var a19: AVFoundation = x; var a20: CoreImage = x; var a21: Vision = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "AVCaptureMetadataOutput", "var", "CodeScannerView", "var", "var", "CIFilter", "let", "true"),
            keywords("var a: AVCaptureMetadataOutput = c; var b: CodeScannerView = m; var c: AVFoundation = k; var d: CIFilter = q; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: AVCaptureMetadataOutput = c; var b: CodeScannerView = m; var c: AVFoundation = k; var d: CIFilter = q; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun qr325DartScalaCsGroovy() {
        // v0.1.325 QR and barcode audit: Dart MobileScanner and QrImageView, Scala BarcodeScanner and QRCodeWriter, C# BarcodeReader and BarcodeWriter, Groovy BarcodeScanner and QRCodeWriter dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "MobileScanner", "var", "MobileScannerController", "var", "BarcodeCapture", "var", "Barcode", "var", "BarcodeFormat", "var", "BarcodeType", "var", "QrImageView", "var", "QrPainter", "var", "QrCode", "var", "QrImage", "var", "QrValidator", "var", "QrValidationResult", "var", "QrError", "var", "QrEyeStyle", "var", "QrDataModuleStyle", "var", "QrEmbeddedImageStyle", "var", "QrEyeShape", "var", "QrDataModuleShape", "var", "QRView", "var", "QRViewController", "var", "AiBarcodeScanner", "var", "BarcodeScanner", "var", "ScanResult", "var", "ScanOptions", "var", "AndroidOptions", "var", "IosOptions", "var", "FlutterBarcodeScanner", "var", "PrettyQrView", "var", "PrettyQrDecoration", "var", "PrettyQrShape", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: MobileScanner = x; var a1: MobileScannerController = x; var a2: BarcodeCapture = x; var a3: Barcode = x; var a4: BarcodeFormat = x; var a5: BarcodeType = x; var a6: QrImageView = x; var a7: QrPainter = x; var a8: QrCode = x; var a9: QrImage = x; var a10: QrValidator = x; var a11: QrValidationResult = x; var a12: QrError = x; var a13: QrEyeStyle = x; var a14: QrDataModuleStyle = x; var a15: QrEmbeddedImageStyle = x; var a16: QrEyeShape = x; var a17: QrDataModuleShape = x; var a18: QRView = x; var a19: QRViewController = x; var a20: AiBarcodeScanner = x; var a21: BarcodeScanner = x; var a22: ScanResult = x; var a23: ScanOptions = x; var a24: AndroidOptions = x; var a25: IosOptions = x; var a26: FlutterBarcodeScanner = x; var a27: PrettyQrView = x; var a28: PrettyQrDecoration = x; var a29: PrettyQrShape = x; var a30: AppBarcode = x; var a31: mobile_scanner = x; var a32: qr_flutter = x; var a33: barcode = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MobileScanner = x; var a1: MobileScannerController = x; var a2: BarcodeCapture = x; var a3: Barcode = x; var a4: BarcodeFormat = x; var a5: BarcodeType = x; var a6: QrImageView = x; var a7: QrPainter = x; var a8: QrCode = x; var a9: QrImage = x; var a10: QrValidator = x; var a11: QrValidationResult = x; var a12: QrError = x; var a13: QrEyeStyle = x; var a14: QrDataModuleStyle = x; var a15: QrEmbeddedImageStyle = x; var a16: QrEyeShape = x; var a17: QrDataModuleShape = x; var a18: QRView = x; var a19: QRViewController = x; var a20: AiBarcodeScanner = x; var a21: BarcodeScanner = x; var a22: ScanResult = x; var a23: ScanOptions = x; var a24: AndroidOptions = x; var a25: IosOptions = x; var a26: FlutterBarcodeScanner = x; var a27: PrettyQrView = x; var a28: PrettyQrDecoration = x; var a29: PrettyQrShape = x; var a30: AppBarcode = x; var a31: mobile_scanner = x; var a32: qr_flutter = x; var a33: barcode = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "MobileScanner", "var", "QrImageView", "var", "var", "true"),
            keywords("var a: MobileScanner = f; var b: QrImageView = c; var c: AppBarcode = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: MobileScanner = f; var b: QrImageView = c; var c: AppBarcode = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "BarcodeScanner", "null", "val", "BarcodeScannerOptions", "null", "val", "BarcodeScanning", "null", "val", "Barcode", "null", "val", "BarcodeFormat", "null", "val", "BarcodeDetector", "null", "val", "MultiFormatWriter", "null", "val", "MultiFormatReader", "null", "val", "QRCodeWriter", "null", "val", "QRCodeReader", "null", "val", "Code128Writer", "null", "val", "Code39Writer", "null", "val", "Code93Writer", "null", "val", "EAN13Writer", "null", "val", "EAN8Writer", "null", "val", "UPCAWriter", "null", "val", "UPCEWriter", "null", "val", "ITFWriter", "null", "val", "PDF417Writer", "null", "val", "DataMatrixWriter", "null", "val", "AztecWriter", "null", "val", "CodaBarWriter", "null", "val", "Result", "null", "val", "ResultPoint", "null", "val", "ResultMetadataType", "null", "val", "BinaryBitmap", "null", "val", "LuminanceSource", "null", "val", "RGBLuminanceSource", "null", "val", "PlanarYUVLuminanceSource", "null", "val", "HybridBinarizer", "null", "val", "GlobalHistogramBinarizer", "null", "val", "Binarizer", "null", "val", "BitMatrix", "null", "val", "BitArray", "null", "val", "EncodeHintType", "null", "val", "DecodeHintType", "null", "val", "Writer", "null", "val", "Reader", "null", "val", "MultiFormatOneDReader", "null", "val", "OneDReader", "null", "val", "Detector", "null", "val", "Decoder", "null", "val", "GenericGF", "null", "val", "ReedSolomonEncoder", "null", "val", "ReedSolomonDecoder", "null", "val", "ScanOptions", "null", "val", "ScanContract", "null", "val", "IntentIntegrator", "null", "val", "IntentResult", "null", "val", "DecoratedBarcodeView", "null", "val", "BarcodeView", "null", "val", "BarcodeCallback", "null", "val", "BarcodeResult", "null", "val", "CompoundBarcodeView", "null", "val", "CameraPreview", "null", "val", "InputImage", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: BarcodeScanner = null; val a1: BarcodeScannerOptions = null; val a2: BarcodeScanning = null; val a3: Barcode = null; val a4: BarcodeFormat = null; val a5: BarcodeDetector = null; val a6: MultiFormatWriter = null; val a7: MultiFormatReader = null; val a8: QRCodeWriter = null; val a9: QRCodeReader = null; val a10: Code128Writer = null; val a11: Code39Writer = null; val a12: Code93Writer = null; val a13: EAN13Writer = null; val a14: EAN8Writer = null; val a15: UPCAWriter = null; val a16: UPCEWriter = null; val a17: ITFWriter = null; val a18: PDF417Writer = null; val a19: DataMatrixWriter = null; val a20: AztecWriter = null; val a21: CodaBarWriter = null; val a22: Result = null; val a23: ResultPoint = null; val a24: ResultMetadataType = null; val a25: BinaryBitmap = null; val a26: LuminanceSource = null; val a27: RGBLuminanceSource = null; val a28: PlanarYUVLuminanceSource = null; val a29: HybridBinarizer = null; val a30: GlobalHistogramBinarizer = null; val a31: Binarizer = null; val a32: BitMatrix = null; val a33: BitArray = null; val a34: EncodeHintType = null; val a35: DecodeHintType = null; val a36: Writer = null; val a37: Reader = null; val a38: MultiFormatOneDReader = null; val a39: OneDReader = null; val a40: Detector = null; val a41: Decoder = null; val a42: GenericGF = null; val a43: ReedSolomonEncoder = null; val a44: ReedSolomonDecoder = null; val a45: ScanOptions = null; val a46: ScanContract = null; val a47: IntentIntegrator = null; val a48: IntentResult = null; val a49: DecoratedBarcodeView = null; val a50: BarcodeView = null; val a51: BarcodeCallback = null; val a52: BarcodeResult = null; val a53: CompoundBarcodeView = null; val a54: CameraPreview = null; val a55: InputImage = null; val a56: AppBarcode = null; val a57: zxing = null; val a58: mlkit = null; val a59: barcode = null; val a60: qrcode = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BarcodeScanner = null; val a1: BarcodeScannerOptions = null; val a2: BarcodeScanning = null; val a3: Barcode = null; val a4: BarcodeFormat = null; val a5: BarcodeDetector = null; val a6: MultiFormatWriter = null; val a7: MultiFormatReader = null; val a8: QRCodeWriter = null; val a9: QRCodeReader = null; val a10: Code128Writer = null; val a11: Code39Writer = null; val a12: Code93Writer = null; val a13: EAN13Writer = null; val a14: EAN8Writer = null; val a15: UPCAWriter = null; val a16: UPCEWriter = null; val a17: ITFWriter = null; val a18: PDF417Writer = null; val a19: DataMatrixWriter = null; val a20: AztecWriter = null; val a21: CodaBarWriter = null; val a22: Result = null; val a23: ResultPoint = null; val a24: ResultMetadataType = null; val a25: BinaryBitmap = null; val a26: LuminanceSource = null; val a27: RGBLuminanceSource = null; val a28: PlanarYUVLuminanceSource = null; val a29: HybridBinarizer = null; val a30: GlobalHistogramBinarizer = null; val a31: Binarizer = null; val a32: BitMatrix = null; val a33: BitArray = null; val a34: EncodeHintType = null; val a35: DecodeHintType = null; val a36: Writer = null; val a37: Reader = null; val a38: MultiFormatOneDReader = null; val a39: OneDReader = null; val a40: Detector = null; val a41: Decoder = null; val a42: GenericGF = null; val a43: ReedSolomonEncoder = null; val a44: ReedSolomonDecoder = null; val a45: ScanOptions = null; val a46: ScanContract = null; val a47: IntentIntegrator = null; val a48: IntentResult = null; val a49: DecoratedBarcodeView = null; val a50: BarcodeView = null; val a51: BarcodeCallback = null; val a52: BarcodeResult = null; val a53: CompoundBarcodeView = null; val a54: CameraPreview = null; val a55: InputImage = null; val a56: AppBarcode = null; val a57: zxing = null; val a58: mlkit = null; val a59: barcode = null; val a60: qrcode = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "BarcodeScanner", "null", "val", "QRCodeWriter", "null", "val", "true"),
            keywords("val a: BarcodeScanner = null; val b: QRCodeWriter = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: BarcodeScanner = null; val b: QRCodeWriter = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("BarcodeReader", "null", "BarcodeWriter", "null", "BarcodeFormat", "null", "Result", "null", "ResultPoint", "null", "BinaryBitmap", "null", "HybridBinarizer", "null", "GlobalHistogramBinarizer", "null", "LuminanceSource", "null", "RGBLuminanceSource", "null", "BitMatrix", "null", "MultiFormatWriter", "null", "MultiFormatReader", "null", "QRCodeWriter", "null", "QRCodeReader", "null", "DecodeHintType", "null", "EncodeHintType", "null", "ZXingScannerPage", "null", "ZXingScannerView", "null", "ZXingBarcodeImageView", "null", "IBarcodeReader", "null", "IBarcodeWriter", "null", "BarcodeReaderGeneric", "null", "BarcodeWriterGeneric", "null", "QRCodeGenerator", "null", "QRCodeData", "null", "QRCode", "null", "PayloadGenerator", "null", "MobileBarcodeScanner", "null", "MobileBarcodeScanningOptions", "null", "ZXingDefaultOverlay", "null", "ZXingOverlay", "null", "BarcodeGeneratorView", "null", "BarcodeDetectionEventArgs", "null", "BarcodeResult", "null", "CameraBarcodeReaderView", "null", "CameraBarcodeReaderViewOptions", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("BarcodeReader a0 = null; BarcodeWriter a1 = null; BarcodeFormat a2 = null; Result a3 = null; ResultPoint a4 = null; BinaryBitmap a5 = null; HybridBinarizer a6 = null; GlobalHistogramBinarizer a7 = null; LuminanceSource a8 = null; RGBLuminanceSource a9 = null; BitMatrix a10 = null; MultiFormatWriter a11 = null; MultiFormatReader a12 = null; QRCodeWriter a13 = null; QRCodeReader a14 = null; DecodeHintType a15 = null; EncodeHintType a16 = null; ZXingScannerPage a17 = null; ZXingScannerView a18 = null; ZXingBarcodeImageView a19 = null; IBarcodeReader a20 = null; IBarcodeWriter a21 = null; BarcodeReaderGeneric a22 = null; BarcodeWriterGeneric a23 = null; QRCodeGenerator a24 = null; QRCodeData a25 = null; QRCode a26 = null; PayloadGenerator a27 = null; MobileBarcodeScanner a28 = null; MobileBarcodeScanningOptions a29 = null; ZXingDefaultOverlay a30 = null; ZXingOverlay a31 = null; BarcodeGeneratorView a32 = null; BarcodeDetectionEventArgs a33 = null; BarcodeResult a34 = null; CameraBarcodeReaderView a35 = null; CameraBarcodeReaderViewOptions a36 = null; AppBarcode a37 = null; ZXing a38 = null; QRCoder a39 = null; barcode a40 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("BarcodeReader a0 = null; BarcodeWriter a1 = null; BarcodeFormat a2 = null; Result a3 = null; ResultPoint a4 = null; BinaryBitmap a5 = null; HybridBinarizer a6 = null; GlobalHistogramBinarizer a7 = null; LuminanceSource a8 = null; RGBLuminanceSource a9 = null; BitMatrix a10 = null; MultiFormatWriter a11 = null; MultiFormatReader a12 = null; QRCodeWriter a13 = null; QRCodeReader a14 = null; DecodeHintType a15 = null; EncodeHintType a16 = null; ZXingScannerPage a17 = null; ZXingScannerView a18 = null; ZXingBarcodeImageView a19 = null; IBarcodeReader a20 = null; IBarcodeWriter a21 = null; BarcodeReaderGeneric a22 = null; BarcodeWriterGeneric a23 = null; QRCodeGenerator a24 = null; QRCodeData a25 = null; QRCode a26 = null; PayloadGenerator a27 = null; MobileBarcodeScanner a28 = null; MobileBarcodeScanningOptions a29 = null; ZXingDefaultOverlay a30 = null; ZXingOverlay a31 = null; BarcodeGeneratorView a32 = null; BarcodeDetectionEventArgs a33 = null; BarcodeResult a34 = null; CameraBarcodeReaderView a35 = null; CameraBarcodeReaderViewOptions a36 = null; AppBarcode a37 = null; ZXing a38 = null; QRCoder a39 = null; barcode a40 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("BarcodeReader", "null", "BarcodeWriter", "null", "bool", "true"),
            keywords("BarcodeReader a = null; BarcodeWriter b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("BarcodeReader a = null; BarcodeWriter b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("BarcodeScanner", "null", "BarcodeScannerOptions", "null", "BarcodeScanning", "null", "Barcode", "null", "BarcodeFormat", "null", "BarcodeDetector", "null", "MultiFormatWriter", "null", "MultiFormatReader", "null", "QRCodeWriter", "null", "QRCodeReader", "null", "Code128Writer", "null", "Code39Writer", "null", "Code93Writer", "null", "EAN13Writer", "null", "EAN8Writer", "null", "UPCAWriter", "null", "UPCEWriter", "null", "ITFWriter", "null", "PDF417Writer", "null", "DataMatrixWriter", "null", "AztecWriter", "null", "CodaBarWriter", "null", "Result", "null", "ResultPoint", "null", "ResultMetadataType", "null", "BinaryBitmap", "null", "LuminanceSource", "null", "RGBLuminanceSource", "null", "PlanarYUVLuminanceSource", "null", "HybridBinarizer", "null", "GlobalHistogramBinarizer", "null", "Binarizer", "null", "BitMatrix", "null", "BitArray", "null", "EncodeHintType", "null", "DecodeHintType", "null", "Writer", "null", "Reader", "null", "MultiFormatOneDReader", "null", "OneDReader", "null", "Detector", "null", "Decoder", "null", "GenericGF", "null", "ReedSolomonEncoder", "null", "ReedSolomonDecoder", "null", "ScanOptions", "null", "ScanContract", "null", "IntentIntegrator", "null", "IntentResult", "null", "DecoratedBarcodeView", "null", "BarcodeView", "null", "BarcodeCallback", "null", "BarcodeResult", "null", "CompoundBarcodeView", "null", "CameraPreview", "null", "InputImage", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("BarcodeScanner a0 = null; BarcodeScannerOptions a1 = null; BarcodeScanning a2 = null; Barcode a3 = null; BarcodeFormat a4 = null; BarcodeDetector a5 = null; MultiFormatWriter a6 = null; MultiFormatReader a7 = null; QRCodeWriter a8 = null; QRCodeReader a9 = null; Code128Writer a10 = null; Code39Writer a11 = null; Code93Writer a12 = null; EAN13Writer a13 = null; EAN8Writer a14 = null; UPCAWriter a15 = null; UPCEWriter a16 = null; ITFWriter a17 = null; PDF417Writer a18 = null; DataMatrixWriter a19 = null; AztecWriter a20 = null; CodaBarWriter a21 = null; Result a22 = null; ResultPoint a23 = null; ResultMetadataType a24 = null; BinaryBitmap a25 = null; LuminanceSource a26 = null; RGBLuminanceSource a27 = null; PlanarYUVLuminanceSource a28 = null; HybridBinarizer a29 = null; GlobalHistogramBinarizer a30 = null; Binarizer a31 = null; BitMatrix a32 = null; BitArray a33 = null; EncodeHintType a34 = null; DecodeHintType a35 = null; Writer a36 = null; Reader a37 = null; MultiFormatOneDReader a38 = null; OneDReader a39 = null; Detector a40 = null; Decoder a41 = null; GenericGF a42 = null; ReedSolomonEncoder a43 = null; ReedSolomonDecoder a44 = null; ScanOptions a45 = null; ScanContract a46 = null; IntentIntegrator a47 = null; IntentResult a48 = null; DecoratedBarcodeView a49 = null; BarcodeView a50 = null; BarcodeCallback a51 = null; BarcodeResult a52 = null; CompoundBarcodeView a53 = null; CameraPreview a54 = null; InputImage a55 = null; AppBarcode a56 = null; zxing a57 = null; mlkit a58 = null; barcode a59 = null; qrcode a60 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("BarcodeScanner a0 = null; BarcodeScannerOptions a1 = null; BarcodeScanning a2 = null; Barcode a3 = null; BarcodeFormat a4 = null; BarcodeDetector a5 = null; MultiFormatWriter a6 = null; MultiFormatReader a7 = null; QRCodeWriter a8 = null; QRCodeReader a9 = null; Code128Writer a10 = null; Code39Writer a11 = null; Code93Writer a12 = null; EAN13Writer a13 = null; EAN8Writer a14 = null; UPCAWriter a15 = null; UPCEWriter a16 = null; ITFWriter a17 = null; PDF417Writer a18 = null; DataMatrixWriter a19 = null; AztecWriter a20 = null; CodaBarWriter a21 = null; Result a22 = null; ResultPoint a23 = null; ResultMetadataType a24 = null; BinaryBitmap a25 = null; LuminanceSource a26 = null; RGBLuminanceSource a27 = null; PlanarYUVLuminanceSource a28 = null; HybridBinarizer a29 = null; GlobalHistogramBinarizer a30 = null; Binarizer a31 = null; BitMatrix a32 = null; BitArray a33 = null; EncodeHintType a34 = null; DecodeHintType a35 = null; Writer a36 = null; Reader a37 = null; MultiFormatOneDReader a38 = null; OneDReader a39 = null; Detector a40 = null; Decoder a41 = null; GenericGF a42 = null; ReedSolomonEncoder a43 = null; ReedSolomonDecoder a44 = null; ScanOptions a45 = null; ScanContract a46 = null; IntentIntegrator a47 = null; IntentResult a48 = null; DecoratedBarcodeView a49 = null; BarcodeView a50 = null; BarcodeCallback a51 = null; BarcodeResult a52 = null; CompoundBarcodeView a53 = null; CameraPreview a54 = null; InputImage a55 = null; AppBarcode a56 = null; zxing a57 = null; mlkit a58 = null; barcode a59 = null; qrcode a60 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("BarcodeScanner", "null", "QRCodeWriter", "null", "def", "true"),
            keywords("BarcodeScanner a = null; QRCodeWriter b = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("BarcodeScanner a = null; QRCodeWriter b = null; def y = true", SyntaxLanguage.GROOVY)
        )
    }

    @Test
    fun qr325ObjcHtmlPythonConfirm() {
        // v0.1.325 QR and barcode audit: ObjC AVCaptureMetadataOutput and CIFilter dye; HTML embed and object and type dye as before, Python QRCode stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("AVCaptureMetadataOutput", "nil", "AVCaptureMetadataOutputObjectsDelegate", "nil", "AVMetadataObject", "nil", "AVMetadataMachineReadableCodeObject", "nil", "AVMetadataObjectType", "nil", "CIFilter", "nil", "CIQRCodeGenerator", "nil", "CIQRCodeFeature", "nil", "CIDetector", "nil", "CIFeature", "nil", "AVCaptureSession", "nil", "AVCaptureDevice", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("AVCaptureMetadataOutput *a0 = nil; AVCaptureMetadataOutputObjectsDelegate *a1 = nil; AVMetadataObject *a2 = nil; AVMetadataMachineReadableCodeObject *a3 = nil; AVMetadataObjectType *a4 = nil; CIFilter *a5 = nil; CIQRCodeGenerator *a6 = nil; CIQRCodeFeature *a7 = nil; CIDetector *a8 = nil; CIFeature *a9 = nil; AVCaptureSession *a10 = nil; AVCaptureDevice *a11 = nil; AppBarcode *a12 = nil; AVFoundation *a13 = nil; CoreImage *a14 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("AVCaptureMetadataOutput *a0 = nil; AVCaptureMetadataOutputObjectsDelegate *a1 = nil; AVMetadataObject *a2 = nil; AVMetadataMachineReadableCodeObject *a3 = nil; AVMetadataObjectType *a4 = nil; CIFilter *a5 = nil; CIQRCodeGenerator *a6 = nil; CIQRCodeFeature *a7 = nil; CIDetector *a8 = nil; CIFeature *a9 = nil; AVCaptureSession *a10 = nil; AVCaptureDevice *a11 = nil; AppBarcode *a12 = nil; AVFoundation *a13 = nil; CoreImage *a14 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("AVCaptureMetadataOutput", "nil", "CIFilter", "nil", "BOOL", "YES"),
            keywords("AVCaptureMetadataOutput *a = nil; CIFilter *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("AVCaptureMetadataOutput *a = nil; CIFilter *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("<embed", "type", "<object", "data", "</object", "<script", "</script"),
            keywords("<embed type=\"application/pdf\"><object data=\"x.pdf\"></object><script>const a = window;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"application/pdf\"", "\"x.pdf\""),
            strings("<embed type=\"application/pdf\"><object data=\"x.pdf\"></object><script>const a = window;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<embed", "type"),
            keywords("<embed type=\"application/pdf\">", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"application/pdf\""),
            strings("<embed type=\"application/pdf\">", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("import", "from", "import", "decode", "True"),
            keywords("import qrcode\nfrom pyzbar.pyzbar import decode\nqr = QRCode\nsym = ZBarSymbol\ndec = Decoded\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("import qrcode\nfrom pyzbar.pyzbar import decode\nqr = QRCode\nsym = ZBarSymbol\ndec = Decoded\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("qr = QRCode\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("qr = QRCode\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: Barcode = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: Barcode = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 325\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 325\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 325\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 325\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = Barcode\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Barcode\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 325; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 325; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 325\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 325\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 325\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 325\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 325; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 325; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 325; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 325; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            listOf("a", "color"),
            keywords("a { color: black; }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf<String>(),
            strings("a { color: black; }", SyntaxLanguage.CSS)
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
            keywords("Barcode true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("Barcode true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("Barcode true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("Barcode true", SyntaxLanguage.PLAIN)
        )
    }
}
