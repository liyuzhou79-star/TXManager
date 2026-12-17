package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageScannerTest: document scanner audit tests in
 * v0.1.365 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageScannerTest {

    @Test
    fun scanner365KotlinJavaSwift() {
        // v0.1.365 scanner audit: Kotlin GmsDocumentScanner and getStartScanIntent, Java DocumentScannerOptions, Swift VNDocumentCameraViewController, PdfDocument dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "GmsDocumentScanner", "val", "GmsDocumentScannerOptions", "val", "GmsDocumentScanning", "val", "GmsDocumentScanningResult", "val", "DocumentScanner", "val", "DocumentScannerOptions", "val", "DocumentScanningResult", "val", "ScannerMode", "val", "ResultFormat", "val", "getStartScanIntent", "val", "setGalleryImportAllowed", "val", "setPageLimit", "val", "setResultFormats", "val", "setScannerMode", "val", "fromActivityResultIntent", "val", "getPages", "val", "getPdf", "val", "getImageUri", "val", "getPageCount", "val", "val", "SCANNER_MODE_FULL", "val", "SCANNER_MODE_BASE", "val", "SCANNER_MODE_BASE_WITH_FILTER", "val", "RESULT_FORMAT_JPEG", "val", "RESULT_FORMAT_PDF", "val", "StartIntentSenderForResult", "val", "IntentSenderRequest", "val", "ActivityResultContracts", "val", "PdfDocument", "val", "ActivityResultLauncher", "val", "val", "Document", "val", "val", "val", "val", "Builder", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: GmsDocumentScanner = x; val a1: GmsDocumentScannerOptions = x; val a2: GmsDocumentScanning = x; val a3: GmsDocumentScanningResult = x; val a4: DocumentScanner = x; val a5: DocumentScannerOptions = x; val a6: DocumentScanningResult = x; val a7: ScannerMode = x; val a8: ResultFormat = x; val a9: getStartScanIntent = x; val a10: setGalleryImportAllowed = x; val a11: setPageLimit = x; val a12: setResultFormats = x; val a13: setScannerMode = x; val a14: fromActivityResultIntent = x; val a15: getPages = x; val a16: getPdf = x; val a17: getImageUri = x; val a18: getPageCount = x; val a19: getUri = x; val a20: SCANNER_MODE_FULL = x; val a21: SCANNER_MODE_BASE = x; val a22: SCANNER_MODE_BASE_WITH_FILTER = x; val a23: RESULT_FORMAT_JPEG = x; val a24: RESULT_FORMAT_PDF = x; val a25: StartIntentSenderForResult = x; val a26: IntentSenderRequest = x; val a27: ActivityResultContracts = x; val a28: PdfDocument = x; val a29: ActivityResultLauncher = x; val a30: Scanner = x; val a31: Document = x; val a32: Page = x; val a33: Pdf = x; val a34: Scan = x; val a35: Builder = x; val a36: getClient = x; val a37: build = x; val a38: android = x; val a39: androidx = x; val a40: documentscanner = x; val a41: mlkit = x; val a42: vision = x; val a43: scanner = x; val a44: document = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: GmsDocumentScanner = x; val a1: GmsDocumentScannerOptions = x; val a2: GmsDocumentScanning = x; val a3: GmsDocumentScanningResult = x; val a4: DocumentScanner = x; val a5: DocumentScannerOptions = x; val a6: DocumentScanningResult = x; val a7: ScannerMode = x; val a8: ResultFormat = x; val a9: getStartScanIntent = x; val a10: setGalleryImportAllowed = x; val a11: setPageLimit = x; val a12: setResultFormats = x; val a13: setScannerMode = x; val a14: fromActivityResultIntent = x; val a15: getPages = x; val a16: getPdf = x; val a17: getImageUri = x; val a18: getPageCount = x; val a19: getUri = x; val a20: SCANNER_MODE_FULL = x; val a21: SCANNER_MODE_BASE = x; val a22: SCANNER_MODE_BASE_WITH_FILTER = x; val a23: RESULT_FORMAT_JPEG = x; val a24: RESULT_FORMAT_PDF = x; val a25: StartIntentSenderForResult = x; val a26: IntentSenderRequest = x; val a27: ActivityResultContracts = x; val a28: PdfDocument = x; val a29: ActivityResultLauncher = x; val a30: Scanner = x; val a31: Document = x; val a32: Page = x; val a33: Pdf = x; val a34: Scan = x; val a35: Builder = x; val a36: getClient = x; val a37: build = x; val a38: android = x; val a39: androidx = x; val a40: documentscanner = x; val a41: mlkit = x; val a42: vision = x; val a43: scanner = x; val a44: document = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "GmsDocumentScanner", "val", "DocumentScannerOptions", "val", "SCANNER_MODE_FULL", "val", "getStartScanIntent", "val", "DocumentScanning", "val", "getScannerMode", "val", "isGalleryImportAllowed", "val", "getResultFormats", "val", "getPageLimit", "val", "val", "Document", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: GmsDocumentScanner = x; val a1: DocumentScannerOptions = x; val a2: SCANNER_MODE_FULL = x; val a3: getStartScanIntent = x; val a4: DocumentScanning = x; val a5: getScannerMode = x; val a6: isGalleryImportAllowed = x; val a7: getResultFormats = x; val a8: getPageLimit = x; val a9: Scanner = x; val a10: Document = x; val a11: Page = x; val a12: android = x; val a13: androidx = x; val a14: documentscanner = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: GmsDocumentScanner = x; val a1: DocumentScannerOptions = x; val a2: SCANNER_MODE_FULL = x; val a3: getStartScanIntent = x; val a4: DocumentScanning = x; val a5: getScannerMode = x; val a6: isGalleryImportAllowed = x; val a7: getResultFormats = x; val a8: getPageLimit = x; val a9: Scanner = x; val a10: Document = x; val a11: Page = x; val a12: android = x; val a13: androidx = x; val a14: documentscanner = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("GmsDocumentScanner", "null", "GmsDocumentScannerOptions", "null", "GmsDocumentScanning", "null", "GmsDocumentScanningResult", "null", "DocumentScanner", "null", "DocumentScannerOptions", "null", "DocumentScanningResult", "null", "ScannerMode", "null", "ResultFormat", "null", "getStartScanIntent", "null", "setGalleryImportAllowed", "null", "setPageLimit", "null", "setResultFormats", "null", "setScannerMode", "null", "fromActivityResultIntent", "null", "getPages", "null", "getPdf", "null", "getImageUri", "null", "getPageCount", "null", "null", "SCANNER_MODE_FULL", "null", "SCANNER_MODE_BASE", "null", "SCANNER_MODE_BASE_WITH_FILTER", "null", "RESULT_FORMAT_JPEG", "null", "RESULT_FORMAT_PDF", "null", "StartIntentSenderForResult", "null", "IntentSenderRequest", "null", "ActivityResultContracts", "null", "PdfDocument", "null", "ActivityResultLauncher", "null", "Scanner", "null", "Document", "null", "null", "null", "null", "Builder", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("GmsDocumentScanner a0 = null; GmsDocumentScannerOptions a1 = null; GmsDocumentScanning a2 = null; GmsDocumentScanningResult a3 = null; DocumentScanner a4 = null; DocumentScannerOptions a5 = null; DocumentScanningResult a6 = null; ScannerMode a7 = null; ResultFormat a8 = null; getStartScanIntent a9 = null; setGalleryImportAllowed a10 = null; setPageLimit a11 = null; setResultFormats a12 = null; setScannerMode a13 = null; fromActivityResultIntent a14 = null; getPages a15 = null; getPdf a16 = null; getImageUri a17 = null; getPageCount a18 = null; getUri a19 = null; SCANNER_MODE_FULL a20 = null; SCANNER_MODE_BASE a21 = null; SCANNER_MODE_BASE_WITH_FILTER a22 = null; RESULT_FORMAT_JPEG a23 = null; RESULT_FORMAT_PDF a24 = null; StartIntentSenderForResult a25 = null; IntentSenderRequest a26 = null; ActivityResultContracts a27 = null; PdfDocument a28 = null; ActivityResultLauncher a29 = null; Scanner a30 = null; Document a31 = null; Page a32 = null; Pdf a33 = null; Scan a34 = null; Builder a35 = null; getClient a36 = null; build a37 = null; android a38 = null; androidx a39 = null; documentscanner a40 = null; mlkit a41 = null; vision a42 = null; scanner a43 = null; document a44 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("GmsDocumentScanner a0 = null; GmsDocumentScannerOptions a1 = null; GmsDocumentScanning a2 = null; GmsDocumentScanningResult a3 = null; DocumentScanner a4 = null; DocumentScannerOptions a5 = null; DocumentScanningResult a6 = null; ScannerMode a7 = null; ResultFormat a8 = null; getStartScanIntent a9 = null; setGalleryImportAllowed a10 = null; setPageLimit a11 = null; setResultFormats a12 = null; setScannerMode a13 = null; fromActivityResultIntent a14 = null; getPages a15 = null; getPdf a16 = null; getImageUri a17 = null; getPageCount a18 = null; getUri a19 = null; SCANNER_MODE_FULL a20 = null; SCANNER_MODE_BASE a21 = null; SCANNER_MODE_BASE_WITH_FILTER a22 = null; RESULT_FORMAT_JPEG a23 = null; RESULT_FORMAT_PDF a24 = null; StartIntentSenderForResult a25 = null; IntentSenderRequest a26 = null; ActivityResultContracts a27 = null; PdfDocument a28 = null; ActivityResultLauncher a29 = null; Scanner a30 = null; Document a31 = null; Page a32 = null; Pdf a33 = null; Scan a34 = null; Builder a35 = null; getClient a36 = null; build a37 = null; android a38 = null; androidx a39 = null; documentscanner a40 = null; mlkit a41 = null; vision a42 = null; scanner a43 = null; document a44 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("GmsDocumentScanner", "null", "DocumentScannerOptions", "null", "SCANNER_MODE_FULL", "null", "getStartScanIntent", "null", "DocumentScanning", "null", "getScannerMode", "null", "isGalleryImportAllowed", "null", "getResultFormats", "null", "getPageLimit", "null", "Scanner", "null", "Document", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("GmsDocumentScanner a0 = null; DocumentScannerOptions a1 = null; SCANNER_MODE_FULL a2 = null; getStartScanIntent a3 = null; DocumentScanning a4 = null; getScannerMode a5 = null; isGalleryImportAllowed a6 = null; getResultFormats a7 = null; getPageLimit a8 = null; Scanner a9 = null; Document a10 = null; Page a11 = null; android a12 = null; androidx a13 = null; documentscanner a14 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("GmsDocumentScanner a0 = null; DocumentScannerOptions a1 = null; SCANNER_MODE_FULL a2 = null; getStartScanIntent a3 = null; DocumentScanning a4 = null; getScannerMode a5 = null; isGalleryImportAllowed a6 = null; getResultFormats a7 = null; getPageLimit a8 = null; Scanner a9 = null; Document a10 = null; Page a11 = null; android a12 = null; androidx a13 = null; documentscanner a14 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("var", "VNDocumentCameraViewController", "var", "VNDocumentCameraScan", "var", "VNDocumentCameraViewControllerDelegate", "var", "VNDetectDocumentSegmentationRequest", "var", "VNDocumentObservation", "var", "DataScannerViewController", "var", "documentCameraViewController", "var", "documentCameraViewControllerDidCancel", "var", "didFinishWith", "var", "didFailWithError", "var", "pageCount", "var", "imageOfPage", "var", "var", "var", "Document", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: VNDocumentCameraViewController = x; var a1: VNDocumentCameraScan = x; var a2: VNDocumentCameraViewControllerDelegate = x; var a3: VNDetectDocumentSegmentationRequest = x; var a4: VNDocumentObservation = x; var a5: DataScannerViewController = x; var a6: documentCameraViewController = x; var a7: documentCameraViewControllerDidCancel = x; var a8: didFinishWith = x; var a9: didFailWithError = x; var a10: pageCount = x; var a11: imageOfPage = x; var a12: isSupported = x; var a13: Scanner = x; var a14: Document = x; var a15: Page = x; var a16: Scan = x; var a17: title = x; var a18: delegate = x; var a19: visionkit = x; var a20: vision = x; var a21: scanner = x; var a22: document = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: VNDocumentCameraViewController = x; var a1: VNDocumentCameraScan = x; var a2: VNDocumentCameraViewControllerDelegate = x; var a3: VNDetectDocumentSegmentationRequest = x; var a4: VNDocumentObservation = x; var a5: DataScannerViewController = x; var a6: documentCameraViewController = x; var a7: documentCameraViewControllerDidCancel = x; var a8: didFinishWith = x; var a9: didFailWithError = x; var a10: pageCount = x; var a11: imageOfPage = x; var a12: isSupported = x; var a13: Scanner = x; var a14: Document = x; var a15: Page = x; var a16: Scan = x; var a17: title = x; var a18: delegate = x; var a19: visionkit = x; var a20: vision = x; var a21: scanner = x; var a22: document = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "VNDocumentCameraViewController", "var", "VNDocumentCameraScan", "var", "DataScannerViewControllerDelegate", "var", "recognizedItems", "var", "isAvailable", "var", "isScanning", "var", "startScanning", "var", "stopScanning", "var", "var", "var", "let", "true"),
            keywords("var a0: VNDocumentCameraViewController = x; var a1: VNDocumentCameraScan = x; var a2: DataScannerViewControllerDelegate = x; var a3: recognizedItems = x; var a4: isAvailable = x; var a5: isScanning = x; var a6: startScanning = x; var a7: stopScanning = x; var a8: visionkit = x; var a9: vision = x; var a10: scanner = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: VNDocumentCameraViewController = x; var a1: VNDocumentCameraScan = x; var a2: DataScannerViewControllerDelegate = x; var a3: recognizedItems = x; var a4: isAvailable = x; var a5: isScanning = x; var a6: startScanning = x; var a7: stopScanning = x; var a8: visionkit = x; var a9: vision = x; var a10: scanner = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "Document", "const", "const", "const", "const", "const", "const", "document", "const", "true"),
            keywords("const a0 = GmsDocumentScanner; const a1 = DocumentScanner; const a2 = VNDocumentCameraViewController; const a3 = ImageScanner; const a4 = scanDocument; const a5 = documentScanner; const a6 = Scanner; const a7 = Document; const a8 = Page; const a9 = Scan; const a10 = visionkit; const a11 = mlkit; const a12 = scanner; const a13 = document; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = GmsDocumentScanner; const a1 = DocumentScanner; const a2 = VNDocumentCameraViewController; const a3 = ImageScanner; const a4 = scanDocument; const a5 = documentScanner; const a6 = Scanner; const a7 = Document; const a8 = Page; const a9 = Scan; const a10 = visionkit; const a11 = mlkit; const a12 = scanner; const a13 = document; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "const", "true"),
            keywords("const a0 = DocumentScanner; const a1 = DocumentScannerOptions; const a2 = VNDocumentCameraScan; const a3 = ImageScannerFormat; const a4 = scanDocuments; const a5 = visionkit; const a6 = mlkit; const a7 = scanner; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = DocumentScanner; const a1 = DocumentScannerOptions; const a2 = VNDocumentCameraScan; const a3 = ImageScannerFormat; const a4 = scanDocuments; const a5 = visionkit; const a6 = mlkit; const a7 = scanner; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "Document", "let", "let", "let", "let", "let", "let", "document", "const", "boolean", "true"),
            keywords("let a0: GmsDocumentScanner = x; let a1: DocumentScanner = x; let a2: VNDocumentCameraViewController = x; let a3: ImageScanner = x; let a4: scanDocument = x; let a5: documentScanner = x; let a6: Scanner = x; let a7: Document = x; let a8: Page = x; let a9: Scan = x; let a10: visionkit = x; let a11: mlkit = x; let a12: scanner = x; let a13: document = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: GmsDocumentScanner = x; let a1: DocumentScanner = x; let a2: VNDocumentCameraViewController = x; let a3: ImageScanner = x; let a4: scanDocument = x; let a5: documentScanner = x; let a6: Scanner = x; let a7: Document = x; let a8: Page = x; let a9: Scan = x; let a10: visionkit = x; let a11: mlkit = x; let a12: scanner = x; let a13: document = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "const", "boolean", "true"),
            keywords("let a0: DocumentScanner = x; let a1: DocumentScannerOptions = x; let a2: VNDocumentCameraScan = x; let a3: ImageScannerFormat = x; let a4: scanDocuments = x; let a5: visionkit = x; let a6: mlkit = x; let a7: scanner = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: DocumentScanner = x; let a1: DocumentScannerOptions = x; let a2: VNDocumentCameraScan = x; let a3: ImageScannerFormat = x; let a4: scanDocuments = x; let a5: visionkit = x; let a6: mlkit = x; let a7: scanner = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
    }

    @Test
    fun scanner365DartScalaGroovyObjc() {
        // v0.1.365 scanner audit: Dart CunningDocumentScanner and getPictures, Scala GmsDocumentScanner, Groovy GmsDocumentScanner, ObjC VNDocumentCameraViewController and didFinishWithScan.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "DocumentScanner", "var", "DocumentScannerOptions", "var", "DocumentScanningResult", "var", "DocumentFormat", "var", "DocumentScannerMode", "var", "CunningDocumentScanner", "var", "CunningDocumentScannerException", "var", "FlutterDocScanner", "var", "ImageScanResult", "var", "PdfScanResult", "var", "DocScanException", "var", "ScannerSource", "var", "AndroidScannerMode", "var", "IosScannerOptions", "var", "IosImageFormat", "var", "ScanOutput", "var", "ScanResult", "var", "scanDocument", "var", "scanDocuments", "var", "getPictures", "var", "getScanDocuments", "var", "getScannedDocumentAsImages", "var", "getScannedDocumentAsPdf", "var", "var", "noOfPages", "var", "isGalleryImportAllowed", "var", "scannerSource", "var", "androidScannerMode", "var", "iosScannerOptions", "var", "asPdf", "var", "discardedPages", "var", "imagesAndPdf", "var", "cameraAndGallery", "var", "documentFormats", "var", "pageLimit", "var", "isGalleryImport", "var", "var", "Document", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: DocumentScanner = x; var a1: DocumentScannerOptions = x; var a2: DocumentScanningResult = x; var a3: DocumentFormat = x; var a4: DocumentScannerMode = x; var a5: CunningDocumentScanner = x; var a6: CunningDocumentScannerException = x; var a7: FlutterDocScanner = x; var a8: ImageScanResult = x; var a9: PdfScanResult = x; var a10: DocScanException = x; var a11: ScannerSource = x; var a12: AndroidScannerMode = x; var a13: IosScannerOptions = x; var a14: IosImageFormat = x; var a15: ScanOutput = x; var a16: ScanResult = x; var a17: scanDocument = x; var a18: scanDocuments = x; var a19: getPictures = x; var a20: getScanDocuments = x; var a21: getScannedDocumentAsImages = x; var a22: getScannedDocumentAsPdf = x; var a23: cleanCache = x; var a24: noOfPages = x; var a25: isGalleryImportAllowed = x; var a26: scannerSource = x; var a27: androidScannerMode = x; var a28: iosScannerOptions = x; var a29: asPdf = x; var a30: discardedPages = x; var a31: imagesAndPdf = x; var a32: cameraAndGallery = x; var a33: documentFormats = x; var a34: pageLimit = x; var a35: isGalleryImport = x; var a36: Scanner = x; var a37: Document = x; var a38: Page = x; var a39: Scan = x; var a40: images = x; var a41: pdf = x; var a42: mode = x; var a43: flutter = x; var a44: documentscanner = x; var a45: scanner = x; var a46: document = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: DocumentScanner = x; var a1: DocumentScannerOptions = x; var a2: DocumentScanningResult = x; var a3: DocumentFormat = x; var a4: DocumentScannerMode = x; var a5: CunningDocumentScanner = x; var a6: CunningDocumentScannerException = x; var a7: FlutterDocScanner = x; var a8: ImageScanResult = x; var a9: PdfScanResult = x; var a10: DocScanException = x; var a11: ScannerSource = x; var a12: AndroidScannerMode = x; var a13: IosScannerOptions = x; var a14: IosImageFormat = x; var a15: ScanOutput = x; var a16: ScanResult = x; var a17: scanDocument = x; var a18: scanDocuments = x; var a19: getPictures = x; var a20: getScanDocuments = x; var a21: getScannedDocumentAsImages = x; var a22: getScannedDocumentAsPdf = x; var a23: cleanCache = x; var a24: noOfPages = x; var a25: isGalleryImportAllowed = x; var a26: scannerSource = x; var a27: androidScannerMode = x; var a28: iosScannerOptions = x; var a29: asPdf = x; var a30: discardedPages = x; var a31: imagesAndPdf = x; var a32: cameraAndGallery = x; var a33: documentFormats = x; var a34: pageLimit = x; var a35: isGalleryImport = x; var a36: Scanner = x; var a37: Document = x; var a38: Page = x; var a39: Scan = x; var a40: images = x; var a41: pdf = x; var a42: mode = x; var a43: flutter = x; var a44: documentscanner = x; var a45: scanner = x; var a46: document = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "DocumentScanner", "var", "CunningDocumentScanner", "var", "FlutterDocScanner", "var", "DocumentScannerController", "var", "DocumentScannerException", "var", "ScannedDocument", "var", "launchDocumentScanner", "var", "var", "var", "var", "true"),
            keywords("var a0: DocumentScanner = x; var a1: CunningDocumentScanner = x; var a2: FlutterDocScanner = x; var a3: DocumentScannerController = x; var a4: DocumentScannerException = x; var a5: ScannedDocument = x; var a6: launchDocumentScanner = x; var a7: flutter = x; var a8: documentscanner = x; var a9: scanner = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: DocumentScanner = x; var a1: CunningDocumentScanner = x; var a2: FlutterDocScanner = x; var a3: DocumentScannerController = x; var a4: DocumentScannerException = x; var a5: ScannedDocument = x; var a6: launchDocumentScanner = x; var a7: flutter = x; var a8: documentscanner = x; var a9: scanner = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "GmsDocumentScanner", "null", "val", "GmsDocumentScannerOptions", "null", "val", "GmsDocumentScanning", "null", "val", "GmsDocumentScanningResult", "null", "val", "DocumentScanner", "null", "val", "DocumentScannerOptions", "null", "val", "DocumentScanningResult", "null", "val", "ScannerMode", "null", "val", "ResultFormat", "null", "val", "getStartScanIntent", "null", "val", "setGalleryImportAllowed", "null", "val", "setPageLimit", "null", "val", "setResultFormats", "null", "val", "setScannerMode", "null", "val", "fromActivityResultIntent", "null", "val", "getPages", "null", "val", "getPdf", "null", "val", "getImageUri", "null", "val", "getPageCount", "null", "val", "null", "val", "SCANNER_MODE_FULL", "null", "val", "SCANNER_MODE_BASE", "null", "val", "SCANNER_MODE_BASE_WITH_FILTER", "null", "val", "RESULT_FORMAT_JPEG", "null", "val", "RESULT_FORMAT_PDF", "null", "val", "StartIntentSenderForResult", "null", "val", "IntentSenderRequest", "null", "val", "ActivityResultContracts", "null", "val", "PdfDocument", "null", "val", "ActivityResultLauncher", "null", "val", "null", "val", "Document", "null", "val", "null", "val", "null", "val", "null", "val", "Builder", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: GmsDocumentScanner = null; val a1: GmsDocumentScannerOptions = null; val a2: GmsDocumentScanning = null; val a3: GmsDocumentScanningResult = null; val a4: DocumentScanner = null; val a5: DocumentScannerOptions = null; val a6: DocumentScanningResult = null; val a7: ScannerMode = null; val a8: ResultFormat = null; val a9: getStartScanIntent = null; val a10: setGalleryImportAllowed = null; val a11: setPageLimit = null; val a12: setResultFormats = null; val a13: setScannerMode = null; val a14: fromActivityResultIntent = null; val a15: getPages = null; val a16: getPdf = null; val a17: getImageUri = null; val a18: getPageCount = null; val a19: getUri = null; val a20: SCANNER_MODE_FULL = null; val a21: SCANNER_MODE_BASE = null; val a22: SCANNER_MODE_BASE_WITH_FILTER = null; val a23: RESULT_FORMAT_JPEG = null; val a24: RESULT_FORMAT_PDF = null; val a25: StartIntentSenderForResult = null; val a26: IntentSenderRequest = null; val a27: ActivityResultContracts = null; val a28: PdfDocument = null; val a29: ActivityResultLauncher = null; val a30: Scanner = null; val a31: Document = null; val a32: Page = null; val a33: Pdf = null; val a34: Scan = null; val a35: Builder = null; val a36: getClient = null; val a37: build = null; val a38: android = null; val a39: androidx = null; val a40: documentscanner = null; val a41: mlkit = null; val a42: vision = null; val a43: scanner = null; val a44: document = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: GmsDocumentScanner = null; val a1: GmsDocumentScannerOptions = null; val a2: GmsDocumentScanning = null; val a3: GmsDocumentScanningResult = null; val a4: DocumentScanner = null; val a5: DocumentScannerOptions = null; val a6: DocumentScanningResult = null; val a7: ScannerMode = null; val a8: ResultFormat = null; val a9: getStartScanIntent = null; val a10: setGalleryImportAllowed = null; val a11: setPageLimit = null; val a12: setResultFormats = null; val a13: setScannerMode = null; val a14: fromActivityResultIntent = null; val a15: getPages = null; val a16: getPdf = null; val a17: getImageUri = null; val a18: getPageCount = null; val a19: getUri = null; val a20: SCANNER_MODE_FULL = null; val a21: SCANNER_MODE_BASE = null; val a22: SCANNER_MODE_BASE_WITH_FILTER = null; val a23: RESULT_FORMAT_JPEG = null; val a24: RESULT_FORMAT_PDF = null; val a25: StartIntentSenderForResult = null; val a26: IntentSenderRequest = null; val a27: ActivityResultContracts = null; val a28: PdfDocument = null; val a29: ActivityResultLauncher = null; val a30: Scanner = null; val a31: Document = null; val a32: Page = null; val a33: Pdf = null; val a34: Scan = null; val a35: Builder = null; val a36: getClient = null; val a37: build = null; val a38: android = null; val a39: androidx = null; val a40: documentscanner = null; val a41: mlkit = null; val a42: vision = null; val a43: scanner = null; val a44: document = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "GmsDocumentScanner", "null", "val", "DocumentScannerOptions", "null", "val", "SCANNER_MODE_FULL", "null", "val", "getStartScanIntent", "null", "val", "DocumentScanning", "null", "val", "getScannerMode", "null", "val", "isGalleryImportAllowed", "null", "val", "getResultFormats", "null", "val", "getPageLimit", "null", "val", "null", "val", "Document", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: GmsDocumentScanner = null; val a1: DocumentScannerOptions = null; val a2: SCANNER_MODE_FULL = null; val a3: getStartScanIntent = null; val a4: DocumentScanning = null; val a5: getScannerMode = null; val a6: isGalleryImportAllowed = null; val a7: getResultFormats = null; val a8: getPageLimit = null; val a9: Scanner = null; val a10: Document = null; val a11: Page = null; val a12: android = null; val a13: androidx = null; val a14: documentscanner = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: GmsDocumentScanner = null; val a1: DocumentScannerOptions = null; val a2: SCANNER_MODE_FULL = null; val a3: getStartScanIntent = null; val a4: DocumentScanning = null; val a5: getScannerMode = null; val a6: isGalleryImportAllowed = null; val a7: getResultFormats = null; val a8: getPageLimit = null; val a9: Scanner = null; val a10: Document = null; val a11: Page = null; val a12: android = null; val a13: androidx = null; val a14: documentscanner = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("GmsDocumentScanner", "null", "GmsDocumentScannerOptions", "null", "GmsDocumentScanning", "null", "GmsDocumentScanningResult", "null", "DocumentScanner", "null", "DocumentScannerOptions", "null", "DocumentScanningResult", "null", "ScannerMode", "null", "ResultFormat", "null", "getStartScanIntent", "null", "setGalleryImportAllowed", "null", "setPageLimit", "null", "setResultFormats", "null", "setScannerMode", "null", "fromActivityResultIntent", "null", "getPages", "null", "getPdf", "null", "getImageUri", "null", "getPageCount", "null", "null", "SCANNER_MODE_FULL", "null", "SCANNER_MODE_BASE", "null", "SCANNER_MODE_BASE_WITH_FILTER", "null", "RESULT_FORMAT_JPEG", "null", "RESULT_FORMAT_PDF", "null", "StartIntentSenderForResult", "null", "IntentSenderRequest", "null", "ActivityResultContracts", "null", "PdfDocument", "null", "ActivityResultLauncher", "null", "null", "Document", "null", "null", "null", "null", "Builder", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("GmsDocumentScanner a0 = null; GmsDocumentScannerOptions a1 = null; GmsDocumentScanning a2 = null; GmsDocumentScanningResult a3 = null; DocumentScanner a4 = null; DocumentScannerOptions a5 = null; DocumentScanningResult a6 = null; ScannerMode a7 = null; ResultFormat a8 = null; getStartScanIntent a9 = null; setGalleryImportAllowed a10 = null; setPageLimit a11 = null; setResultFormats a12 = null; setScannerMode a13 = null; fromActivityResultIntent a14 = null; getPages a15 = null; getPdf a16 = null; getImageUri a17 = null; getPageCount a18 = null; getUri a19 = null; SCANNER_MODE_FULL a20 = null; SCANNER_MODE_BASE a21 = null; SCANNER_MODE_BASE_WITH_FILTER a22 = null; RESULT_FORMAT_JPEG a23 = null; RESULT_FORMAT_PDF a24 = null; StartIntentSenderForResult a25 = null; IntentSenderRequest a26 = null; ActivityResultContracts a27 = null; PdfDocument a28 = null; ActivityResultLauncher a29 = null; Scanner a30 = null; Document a31 = null; Page a32 = null; Pdf a33 = null; Scan a34 = null; Builder a35 = null; getClient a36 = null; build a37 = null; android a38 = null; androidx a39 = null; documentscanner a40 = null; mlkit a41 = null; vision a42 = null; scanner a43 = null; document a44 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("GmsDocumentScanner a0 = null; GmsDocumentScannerOptions a1 = null; GmsDocumentScanning a2 = null; GmsDocumentScanningResult a3 = null; DocumentScanner a4 = null; DocumentScannerOptions a5 = null; DocumentScanningResult a6 = null; ScannerMode a7 = null; ResultFormat a8 = null; getStartScanIntent a9 = null; setGalleryImportAllowed a10 = null; setPageLimit a11 = null; setResultFormats a12 = null; setScannerMode a13 = null; fromActivityResultIntent a14 = null; getPages a15 = null; getPdf a16 = null; getImageUri a17 = null; getPageCount a18 = null; getUri a19 = null; SCANNER_MODE_FULL a20 = null; SCANNER_MODE_BASE a21 = null; SCANNER_MODE_BASE_WITH_FILTER a22 = null; RESULT_FORMAT_JPEG a23 = null; RESULT_FORMAT_PDF a24 = null; StartIntentSenderForResult a25 = null; IntentSenderRequest a26 = null; ActivityResultContracts a27 = null; PdfDocument a28 = null; ActivityResultLauncher a29 = null; Scanner a30 = null; Document a31 = null; Page a32 = null; Pdf a33 = null; Scan a34 = null; Builder a35 = null; getClient a36 = null; build a37 = null; android a38 = null; androidx a39 = null; documentscanner a40 = null; mlkit a41 = null; vision a42 = null; scanner a43 = null; document a44 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("GmsDocumentScanner", "null", "DocumentScannerOptions", "null", "SCANNER_MODE_FULL", "null", "getStartScanIntent", "null", "DocumentScanning", "null", "getScannerMode", "null", "isGalleryImportAllowed", "null", "getResultFormats", "null", "getPageLimit", "null", "null", "Document", "null", "null", "null", "null", "null", "def", "true"),
            keywords("GmsDocumentScanner a0 = null; DocumentScannerOptions a1 = null; SCANNER_MODE_FULL a2 = null; getStartScanIntent a3 = null; DocumentScanning a4 = null; getScannerMode a5 = null; isGalleryImportAllowed a6 = null; getResultFormats a7 = null; getPageLimit a8 = null; Scanner a9 = null; Document a10 = null; Page a11 = null; android a12 = null; androidx a13 = null; documentscanner a14 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("GmsDocumentScanner a0 = null; DocumentScannerOptions a1 = null; SCANNER_MODE_FULL a2 = null; getStartScanIntent a3 = null; DocumentScanning a4 = null; getScannerMode a5 = null; isGalleryImportAllowed a6 = null; getResultFormats a7 = null; getPageLimit a8 = null; Scanner a9 = null; Document a10 = null; Page a11 = null; android a12 = null; androidx a13 = null; documentscanner a14 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("VNDocumentCameraViewController", "nil", "VNDocumentCameraScan", "nil", "VNDocumentCameraViewControllerDelegate", "nil", "VNDetectDocumentSegmentationRequest", "nil", "VNDocumentObservation", "nil", "DataScannerViewController", "nil", "documentCameraViewController", "nil", "documentCameraViewControllerDidCancel", "nil", "didFinishWithScan", "nil", "didFailWithError", "nil", "pageCount", "nil", "imageOfPage", "nil", "nil", "nil", "Document", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("VNDocumentCameraViewController *a0 = nil; VNDocumentCameraScan *a1 = nil; VNDocumentCameraViewControllerDelegate *a2 = nil; VNDetectDocumentSegmentationRequest *a3 = nil; VNDocumentObservation *a4 = nil; DataScannerViewController *a5 = nil; documentCameraViewController *a6 = nil; documentCameraViewControllerDidCancel *a7 = nil; didFinishWithScan *a8 = nil; didFailWithError *a9 = nil; pageCount *a10 = nil; imageOfPage *a11 = nil; isSupported *a12 = nil; Scanner *a13 = nil; Document *a14 = nil; Page *a15 = nil; Scan *a16 = nil; title *a17 = nil; delegate *a18 = nil; visionkit *a19 = nil; vision *a20 = nil; scanner *a21 = nil; document *a22 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("VNDocumentCameraViewController *a0 = nil; VNDocumentCameraScan *a1 = nil; VNDocumentCameraViewControllerDelegate *a2 = nil; VNDetectDocumentSegmentationRequest *a3 = nil; VNDocumentObservation *a4 = nil; DataScannerViewController *a5 = nil; documentCameraViewController *a6 = nil; documentCameraViewControllerDidCancel *a7 = nil; didFinishWithScan *a8 = nil; didFailWithError *a9 = nil; pageCount *a10 = nil; imageOfPage *a11 = nil; isSupported *a12 = nil; Scanner *a13 = nil; Document *a14 = nil; Page *a15 = nil; Scan *a16 = nil; title *a17 = nil; delegate *a18 = nil; visionkit *a19 = nil; vision *a20 = nil; scanner *a21 = nil; document *a22 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("VNDocumentCameraViewController", "nil", "VNDocumentCameraScan", "nil", "DataScannerViewControllerDelegate", "nil", "recognizedItems", "nil", "isAvailable", "nil", "isScanning", "nil", "startScanning", "nil", "stopScanning", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("VNDocumentCameraViewController *a0 = nil; VNDocumentCameraScan *a1 = nil; DataScannerViewControllerDelegate *a2 = nil; recognizedItems *a3 = nil; isAvailable *a4 = nil; isScanning *a5 = nil; startScanning *a6 = nil; stopScanning *a7 = nil; visionkit *a8 = nil; vision *a9 = nil; scanner *a10 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("VNDocumentCameraViewController *a0 = nil; VNDocumentCameraScan *a1 = nil; DataScannerViewControllerDelegate *a2 = nil; recognizedItems *a3 = nil; isAvailable *a4 = nil; isScanning *a5 = nil; startScanning *a6 = nil; stopScanning *a7 = nil; visionkit *a8 = nil; vision *a9 = nil; scanner *a10 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun scanner365CsHtmlPythonConfirm() {
        // v0.1.365 scanner audit: C# ImageScanner and ScanFilesToFolderAsync; HTML data-scanner and lang dye as before, Python DocumentScanner stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("ImageScanner", "null", "ImageScannerFormat", "null", "ImageScannerScanSource", "null", "ImageScannerAutoConfiguration", "null", "ImageScannerFlatbedConfiguration", "null", "ImageScannerFeederConfiguration", "null", "ImageScannerPreviewResult", "null", "ImageScannerScanResult", "null", "ImageScannerResolution", "null", "IImageScannerFormatConfiguration", "null", "IImageScannerSourceConfiguration", "null", "ScannerDeviceContract", "null", "ImageScannerColorMode", "null", "ImageScannerAutoCropMode", "null", "null", "DeviceInformation", "null", "null", "null", "IsPreviewSupported", "null", "IsScanSourceSupported", "null", "ScanFilesToFolderAsync", "null", "ScanPreviewToStreamAsync", "null", "AutoConfiguration", "null", "FlatbedConfiguration", "null", "FeederConfiguration", "null", "DefaultScanSource", "null", "DefaultFormat", "null", "DeviceIndependentBitmap", "null", "AutoConfigured", "null", "null", "null", "null", "null", "null", "null", "Document", "null", "null", "null", "Default", "null", "null", "null", "Format", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("ImageScanner a0 = null; ImageScannerFormat a1 = null; ImageScannerScanSource a2 = null; ImageScannerAutoConfiguration a3 = null; ImageScannerFlatbedConfiguration a4 = null; ImageScannerFeederConfiguration a5 = null; ImageScannerPreviewResult a6 = null; ImageScannerScanResult a7 = null; ImageScannerResolution a8 = null; IImageScannerFormatConfiguration a9 = null; IImageScannerSourceConfiguration a10 = null; ScannerDeviceContract a11 = null; ImageScannerColorMode a12 = null; ImageScannerAutoCropMode a13 = null; DeviceClass a14 = null; DeviceInformation a15 = null; FromIdAsync a16 = null; GetDeviceSelector a17 = null; IsPreviewSupported a18 = null; IsScanSourceSupported a19 = null; ScanFilesToFolderAsync a20 = null; ScanPreviewToStreamAsync a21 = null; AutoConfiguration a22 = null; FlatbedConfiguration a23 = null; FeederConfiguration a24 = null; DefaultScanSource a25 = null; DefaultFormat a26 = null; DeviceIndependentBitmap a27 = null; AutoConfigured a28 = null; Jpeg a29 = null; Pdf a30 = null; Xps a31 = null; Png a32 = null; Tiff a33 = null; Scanner a34 = null; Document a35 = null; Page a36 = null; Scan a37 = null; Default a38 = null; Flatbed a39 = null; Feeder a40 = null; Format a41 = null; windows a42 = null; devices a43 = null; scanners a44 = null; scanner a45 = null; document a46 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ImageScanner a0 = null; ImageScannerFormat a1 = null; ImageScannerScanSource a2 = null; ImageScannerAutoConfiguration a3 = null; ImageScannerFlatbedConfiguration a4 = null; ImageScannerFeederConfiguration a5 = null; ImageScannerPreviewResult a6 = null; ImageScannerScanResult a7 = null; ImageScannerResolution a8 = null; IImageScannerFormatConfiguration a9 = null; IImageScannerSourceConfiguration a10 = null; ScannerDeviceContract a11 = null; ImageScannerColorMode a12 = null; ImageScannerAutoCropMode a13 = null; DeviceClass a14 = null; DeviceInformation a15 = null; FromIdAsync a16 = null; GetDeviceSelector a17 = null; IsPreviewSupported a18 = null; IsScanSourceSupported a19 = null; ScanFilesToFolderAsync a20 = null; ScanPreviewToStreamAsync a21 = null; AutoConfiguration a22 = null; FlatbedConfiguration a23 = null; FeederConfiguration a24 = null; DefaultScanSource a25 = null; DefaultFormat a26 = null; DeviceIndependentBitmap a27 = null; AutoConfigured a28 = null; Jpeg a29 = null; Pdf a30 = null; Xps a31 = null; Png a32 = null; Tiff a33 = null; Scanner a34 = null; Document a35 = null; Page a36 = null; Scan a37 = null; Default a38 = null; Flatbed a39 = null; Feeder a40 = null; Format a41 = null; windows a42 = null; devices a43 = null; scanners a44 = null; scanner a45 = null; document a46 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("ImageScanner", "null", "ImageScannerFormat", "null", "ScanFilesToFolderAsync", "null", "SelectedScanRegion", "null", "OriginalScanRegion", "null", "MaxScanRegion", "null", "MinScanRegion", "null", "MaxNumberOfPages", "null", "ScannedFiles", "null", "null", "null", "null", "Resolution", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("ImageScanner a0 = null; ImageScannerFormat a1 = null; ScanFilesToFolderAsync a2 = null; SelectedScanRegion a3 = null; OriginalScanRegion a4 = null; MaxScanRegion a5 = null; MinScanRegion a6 = null; MaxNumberOfPages a7 = null; ScannedFiles a8 = null; Brightness a9 = null; Contrast a10 = null; ColorMode a11 = null; Resolution a12 = null; ScanRegion a13 = null; PageSize a14 = null; windows a15 = null; devices a16 = null; scanners a17 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ImageScanner a0 = null; ImageScannerFormat a1 = null; ScanFilesToFolderAsync a2 = null; SelectedScanRegion a3 = null; OriginalScanRegion a4 = null; MaxScanRegion a5 = null; MinScanRegion a6 = null; MaxNumberOfPages a7 = null; ScannedFiles a8 = null; Brightness a9 = null; Contrast a10 = null; ColorMode a11 = null; Resolution a12 = null; ScanRegion a13 = null; PageSize a14 = null; windows a15 = null; devices a16 = null; scanners a17 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-scanner", "lang", "</div", "<script", "</script"),
            keywords("<div data-scanner=\"app\" lang=\"en\"></div><script>const a = scanner;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-scanner=\"app\" lang=\"en\"></div><script>const a = scanner;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-scanner", "lang", "</div"),
            keywords("<div data-scanner=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-scanner=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = GmsDocumentScanner\nb = VNDocumentCameraViewController\nc = DocumentScanner\nd = ImageScanner\ne = scanner\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = GmsDocumentScanner\nb = VNDocumentCameraViewController\nc = DocumentScanner\nd = ImageScanner\ne = scanner\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = DocumentScanner\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = DocumentScanner\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: DocumentScanner = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: DocumentScanner = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 365\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 365\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 365\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 365\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = DocumentScanner\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = DocumentScanner\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 365; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 365; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 365\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 365\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 365\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 365\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 365; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 365; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 365; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 365; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("DocumentScanner true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("DocumentScanner true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("DocumentScannerManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("DocumentScannerManager true", SyntaxLanguage.PLAIN)
        )
    }
}
