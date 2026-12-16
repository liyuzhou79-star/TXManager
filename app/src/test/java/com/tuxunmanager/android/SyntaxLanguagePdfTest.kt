package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguagePdfTest: PDF and document audit tests in
 * v0.1.322 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguagePdfTest {

    @Test
    fun pdf322KotlinJavaJsSwift() {
        // v0.1.322 PDF and document audit: Kotlin PdfRenderer and PDDocument, Java PDDocument and PdfReader, JS PDFDocumentProxy and navigator, Swift PDFView and PDFDocument dye; AppPdfViewer and PDFKit stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "PdfRenderer", "val", "PdfDocument", "val", "PrintedPdfDocument", "val", "PageInfo", "val", "PDFView", "val", "OnPageChangeListener", "val", "OnLoadCompleteListener", "val", "OnErrorListener", "val", "OnPageErrorListener", "val", "OnPageScrollListener", "val", "OnRenderListener", "val", "OnTapListener", "val", "OnDrawListener", "val", "OnLongPressListener", "val", "LinkHandler", "val", "DefaultLinkHandler", "val", "ScrollHandle", "val", "DefaultScrollHandle", "val", "FitPolicy", "val", "PdfiumCore", "val", "PdfPasswordException", "val", "PDDocument", "val", "PDPage", "val", "PDPageContentStream", "val", "PDType1Font", "val", "PDFTextStripper", "val", "Loader", "val", "MemoryUsageSetting", "val", "PdfReader", "val", "PdfWriter", "val", "PdfCanvas", "val", "PdfPage", "val", "PdfFont", "val", "PdfFontFactory", "val", "PdfAcroForm", "val", "PdfAnnotation", "val", "PdfDictionary", "val", "PdfName", "val", "PdfArray", "val", "PdfString", "val", "PdfNumber", "val", "PdfBoolean", "val", "PdfStream", "val", "PdfObject", "val", "PdfResources", "val", "PdfXObject", "val", "PdfFormXObject", "val", "PdfImageXObject", "val", "PdfOutline", "val", "PdfDestination", "val", "PdfAction", "val", "PdfLinkAnnotation", "val", "PdfTextAnnotation", "val", "PdfFreeTextAnnotation", "val", "PdfFileAttachmentAnnotation", "val", "PdfSignature", "val", "PdfSigner", "val", "Document", "val", "Paragraph", "val", "Table", "val", "Cell", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: PdfRenderer = x; val a1: PdfDocument = x; val a2: PrintedPdfDocument = x; val a3: PageInfo = x; val a4: PDFView = x; val a5: OnPageChangeListener = x; val a6: OnLoadCompleteListener = x; val a7: OnErrorListener = x; val a8: OnPageErrorListener = x; val a9: OnPageScrollListener = x; val a10: OnRenderListener = x; val a11: OnTapListener = x; val a12: OnDrawListener = x; val a13: OnLongPressListener = x; val a14: LinkHandler = x; val a15: DefaultLinkHandler = x; val a16: ScrollHandle = x; val a17: DefaultScrollHandle = x; val a18: FitPolicy = x; val a19: PdfiumCore = x; val a20: PdfPasswordException = x; val a21: PDDocument = x; val a22: PDPage = x; val a23: PDPageContentStream = x; val a24: PDType1Font = x; val a25: PDFTextStripper = x; val a26: Loader = x; val a27: MemoryUsageSetting = x; val a28: PdfReader = x; val a29: PdfWriter = x; val a30: PdfCanvas = x; val a31: PdfPage = x; val a32: PdfFont = x; val a33: PdfFontFactory = x; val a34: PdfAcroForm = x; val a35: PdfAnnotation = x; val a36: PdfDictionary = x; val a37: PdfName = x; val a38: PdfArray = x; val a39: PdfString = x; val a40: PdfNumber = x; val a41: PdfBoolean = x; val a42: PdfStream = x; val a43: PdfObject = x; val a44: PdfResources = x; val a45: PdfXObject = x; val a46: PdfFormXObject = x; val a47: PdfImageXObject = x; val a48: PdfOutline = x; val a49: PdfDestination = x; val a50: PdfAction = x; val a51: PdfLinkAnnotation = x; val a52: PdfTextAnnotation = x; val a53: PdfFreeTextAnnotation = x; val a54: PdfFileAttachmentAnnotation = x; val a55: PdfSignature = x; val a56: PdfSigner = x; val a57: Document = x; val a58: Paragraph = x; val a59: Table = x; val a60: Cell = x; val a61: AppPdfViewer = x; val a62: pdfviewer = x; val a63: pdfbox = x; val a64: itext = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: PdfRenderer = x; val a1: PdfDocument = x; val a2: PrintedPdfDocument = x; val a3: PageInfo = x; val a4: PDFView = x; val a5: OnPageChangeListener = x; val a6: OnLoadCompleteListener = x; val a7: OnErrorListener = x; val a8: OnPageErrorListener = x; val a9: OnPageScrollListener = x; val a10: OnRenderListener = x; val a11: OnTapListener = x; val a12: OnDrawListener = x; val a13: OnLongPressListener = x; val a14: LinkHandler = x; val a15: DefaultLinkHandler = x; val a16: ScrollHandle = x; val a17: DefaultScrollHandle = x; val a18: FitPolicy = x; val a19: PdfiumCore = x; val a20: PdfPasswordException = x; val a21: PDDocument = x; val a22: PDPage = x; val a23: PDPageContentStream = x; val a24: PDType1Font = x; val a25: PDFTextStripper = x; val a26: Loader = x; val a27: MemoryUsageSetting = x; val a28: PdfReader = x; val a29: PdfWriter = x; val a30: PdfCanvas = x; val a31: PdfPage = x; val a32: PdfFont = x; val a33: PdfFontFactory = x; val a34: PdfAcroForm = x; val a35: PdfAnnotation = x; val a36: PdfDictionary = x; val a37: PdfName = x; val a38: PdfArray = x; val a39: PdfString = x; val a40: PdfNumber = x; val a41: PdfBoolean = x; val a42: PdfStream = x; val a43: PdfObject = x; val a44: PdfResources = x; val a45: PdfXObject = x; val a46: PdfFormXObject = x; val a47: PdfImageXObject = x; val a48: PdfOutline = x; val a49: PdfDestination = x; val a50: PdfAction = x; val a51: PdfLinkAnnotation = x; val a52: PdfTextAnnotation = x; val a53: PdfFreeTextAnnotation = x; val a54: PdfFileAttachmentAnnotation = x; val a55: PdfSignature = x; val a56: PdfSigner = x; val a57: Document = x; val a58: Paragraph = x; val a59: Table = x; val a60: Cell = x; val a61: AppPdfViewer = x; val a62: pdfviewer = x; val a63: pdfbox = x; val a64: itext = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "PdfRenderer", "val", "PDDocument", "val", "val", "PdfReader", "val", "true"),
            keywords("val a: PdfRenderer = r; val b: PDDocument = d; val c: AppPdfViewer = v; val d: PdfReader = w; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: PdfRenderer = r; val b: PDDocument = d; val c: AppPdfViewer = v; val d: PdfReader = w; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("PdfRenderer", "null", "PdfDocument", "null", "PrintedPdfDocument", "null", "PDDocument", "null", "PDDocumentCatalog", "null", "PDDocumentInformation", "null", "PDPage", "null", "PDPageTree", "null", "PDPageContentStream", "null", "PDResources", "null", "PDAnnotation", "null", "PDAnnotationLink", "null", "PDAction", "null", "PDActionURI", "null", "PDAcroForm", "null", "PDField", "null", "PDTextField", "null", "PDCheckBox", "null", "PDRadioButton", "null", "PDComboBox", "null", "PDListBox", "null", "PDSignature", "null", "PDImageXObject", "null", "PDFormXObject", "null", "PDType1Font", "null", "PDType0Font", "null", "PDTrueTypeFont", "null", "PDType1CFont", "null", "PDFont", "null", "PDFontDescriptor", "null", "PDFRenderer", "null", "PDFTextStripper", "null", "PDFTextStripperByArea", "null", "PDFMarkedContentExtractor", "null", "PDFMergerUtility", "null", "Splitter", "null", "PageExtractor", "null", "Overlay", "null", "Loader", "null", "MemoryUsageSetting", "null", "FDFDocument", "null", "PdfReader", "null", "PdfWriter", "null", "PdfCanvas", "null", "PdfPage", "null", "PdfFont", "null", "PdfFontFactory", "null", "StandardFonts", "null", "PdfAcroForm", "null", "PdfFormField", "null", "PdfTextFormField", "null", "PdfButtonFormField", "null", "PdfChoiceFormField", "null", "PdfSignatureFormField", "null", "PdfAnnotation", "null", "PdfLinkAnnotation", "null", "PdfTextAnnotation", "null", "PdfFreeTextAnnotation", "null", "PdfSquareAnnotation", "null", "PdfCircleAnnotation", "null", "PdfPolygonAnnotation", "null", "PdfPolylineAnnotation", "null", "PdfHighlightAnnotation", "null", "PdfUnderlineAnnotation", "null", "PdfStrikeOutAnnotation", "null", "PdfSquigglyAnnotation", "null", "PdfStampAnnotation", "null", "PdfInkAnnotation", "null", "PdfFileAttachmentAnnotation", "null", "PdfWidgetAnnotation", "null", "PdfDictionary", "null", "PdfName", "null", "PdfArray", "null", "PdfString", "null", "PdfNumber", "null", "PdfBoolean", "null", "PdfStream", "null", "PdfObject", "null", "PdfIndirectReference", "null", "PdfResources", "null", "PdfXObject", "null", "PdfFormXObject", "null", "PdfImageXObject", "null", "PdfOutline", "null", "PdfDestination", "null", "PdfExplicitDestination", "null", "PdfAction", "null", "PdfGoToAction", "null", "PdfUriAction", "null", "PdfSignature", "null", "PdfSigner", "null", "SignatureUtil", "null", "Document", "null", "Paragraph", "null", "Table", "null", "Cell", "null", "AreaBreak", "null", "XWPFDocument", "null", "XWPFParagraph", "null", "XWPFRun", "null", "XWPFTable", "null", "XWPFTableRow", "null", "XWPFTableCell", "null", "HWPFDocument", "null", "POIFSFileSystem", "null", "OPCPackage", "null", "XSSFWorkbook", "null", "HSSFWorkbook", "null", "Workbook", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("PdfRenderer a0 = null; PdfDocument a1 = null; PrintedPdfDocument a2 = null; PDDocument a3 = null; PDDocumentCatalog a4 = null; PDDocumentInformation a5 = null; PDPage a6 = null; PDPageTree a7 = null; PDPageContentStream a8 = null; PDResources a9 = null; PDAnnotation a10 = null; PDAnnotationLink a11 = null; PDAction a12 = null; PDActionURI a13 = null; PDAcroForm a14 = null; PDField a15 = null; PDTextField a16 = null; PDCheckBox a17 = null; PDRadioButton a18 = null; PDComboBox a19 = null; PDListBox a20 = null; PDSignature a21 = null; PDImageXObject a22 = null; PDFormXObject a23 = null; PDType1Font a24 = null; PDType0Font a25 = null; PDTrueTypeFont a26 = null; PDType1CFont a27 = null; PDFont a28 = null; PDFontDescriptor a29 = null; PDFRenderer a30 = null; PDFTextStripper a31 = null; PDFTextStripperByArea a32 = null; PDFMarkedContentExtractor a33 = null; PDFMergerUtility a34 = null; Splitter a35 = null; PageExtractor a36 = null; Overlay a37 = null; Loader a38 = null; MemoryUsageSetting a39 = null; FDFDocument a40 = null; PdfReader a41 = null; PdfWriter a42 = null; PdfCanvas a43 = null; PdfPage a44 = null; PdfFont a45 = null; PdfFontFactory a46 = null; StandardFonts a47 = null; PdfAcroForm a48 = null; PdfFormField a49 = null; PdfTextFormField a50 = null; PdfButtonFormField a51 = null; PdfChoiceFormField a52 = null; PdfSignatureFormField a53 = null; PdfAnnotation a54 = null; PdfLinkAnnotation a55 = null; PdfTextAnnotation a56 = null; PdfFreeTextAnnotation a57 = null; PdfSquareAnnotation a58 = null; PdfCircleAnnotation a59 = null; PdfPolygonAnnotation a60 = null; PdfPolylineAnnotation a61 = null; PdfHighlightAnnotation a62 = null; PdfUnderlineAnnotation a63 = null; PdfStrikeOutAnnotation a64 = null; PdfSquigglyAnnotation a65 = null; PdfStampAnnotation a66 = null; PdfInkAnnotation a67 = null; PdfFileAttachmentAnnotation a68 = null; PdfWidgetAnnotation a69 = null; PdfDictionary a70 = null; PdfName a71 = null; PdfArray a72 = null; PdfString a73 = null; PdfNumber a74 = null; PdfBoolean a75 = null; PdfStream a76 = null; PdfObject a77 = null; PdfIndirectReference a78 = null; PdfResources a79 = null; PdfXObject a80 = null; PdfFormXObject a81 = null; PdfImageXObject a82 = null; PdfOutline a83 = null; PdfDestination a84 = null; PdfExplicitDestination a85 = null; PdfAction a86 = null; PdfGoToAction a87 = null; PdfUriAction a88 = null; PdfSignature a89 = null; PdfSigner a90 = null; SignatureUtil a91 = null; Document a92 = null; Paragraph a93 = null; Table a94 = null; Cell a95 = null; AreaBreak a96 = null; XWPFDocument a97 = null; XWPFParagraph a98 = null; XWPFRun a99 = null; XWPFTable a100 = null; XWPFTableRow a101 = null; XWPFTableCell a102 = null; HWPFDocument a103 = null; POIFSFileSystem a104 = null; OPCPackage a105 = null; XSSFWorkbook a106 = null; HSSFWorkbook a107 = null; Workbook a108 = null; AppPdfViewer a109 = null; pdfbox a110 = null; itext a111 = null; poi a112 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("PdfRenderer a0 = null; PdfDocument a1 = null; PrintedPdfDocument a2 = null; PDDocument a3 = null; PDDocumentCatalog a4 = null; PDDocumentInformation a5 = null; PDPage a6 = null; PDPageTree a7 = null; PDPageContentStream a8 = null; PDResources a9 = null; PDAnnotation a10 = null; PDAnnotationLink a11 = null; PDAction a12 = null; PDActionURI a13 = null; PDAcroForm a14 = null; PDField a15 = null; PDTextField a16 = null; PDCheckBox a17 = null; PDRadioButton a18 = null; PDComboBox a19 = null; PDListBox a20 = null; PDSignature a21 = null; PDImageXObject a22 = null; PDFormXObject a23 = null; PDType1Font a24 = null; PDType0Font a25 = null; PDTrueTypeFont a26 = null; PDType1CFont a27 = null; PDFont a28 = null; PDFontDescriptor a29 = null; PDFRenderer a30 = null; PDFTextStripper a31 = null; PDFTextStripperByArea a32 = null; PDFMarkedContentExtractor a33 = null; PDFMergerUtility a34 = null; Splitter a35 = null; PageExtractor a36 = null; Overlay a37 = null; Loader a38 = null; MemoryUsageSetting a39 = null; FDFDocument a40 = null; PdfReader a41 = null; PdfWriter a42 = null; PdfCanvas a43 = null; PdfPage a44 = null; PdfFont a45 = null; PdfFontFactory a46 = null; StandardFonts a47 = null; PdfAcroForm a48 = null; PdfFormField a49 = null; PdfTextFormField a50 = null; PdfButtonFormField a51 = null; PdfChoiceFormField a52 = null; PdfSignatureFormField a53 = null; PdfAnnotation a54 = null; PdfLinkAnnotation a55 = null; PdfTextAnnotation a56 = null; PdfFreeTextAnnotation a57 = null; PdfSquareAnnotation a58 = null; PdfCircleAnnotation a59 = null; PdfPolygonAnnotation a60 = null; PdfPolylineAnnotation a61 = null; PdfHighlightAnnotation a62 = null; PdfUnderlineAnnotation a63 = null; PdfStrikeOutAnnotation a64 = null; PdfSquigglyAnnotation a65 = null; PdfStampAnnotation a66 = null; PdfInkAnnotation a67 = null; PdfFileAttachmentAnnotation a68 = null; PdfWidgetAnnotation a69 = null; PdfDictionary a70 = null; PdfName a71 = null; PdfArray a72 = null; PdfString a73 = null; PdfNumber a74 = null; PdfBoolean a75 = null; PdfStream a76 = null; PdfObject a77 = null; PdfIndirectReference a78 = null; PdfResources a79 = null; PdfXObject a80 = null; PdfFormXObject a81 = null; PdfImageXObject a82 = null; PdfOutline a83 = null; PdfDestination a84 = null; PdfExplicitDestination a85 = null; PdfAction a86 = null; PdfGoToAction a87 = null; PdfUriAction a88 = null; PdfSignature a89 = null; PdfSigner a90 = null; SignatureUtil a91 = null; Document a92 = null; Paragraph a93 = null; Table a94 = null; Cell a95 = null; AreaBreak a96 = null; XWPFDocument a97 = null; XWPFParagraph a98 = null; XWPFRun a99 = null; XWPFTable a100 = null; XWPFTableRow a101 = null; XWPFTableCell a102 = null; HWPFDocument a103 = null; POIFSFileSystem a104 = null; OPCPackage a105 = null; XSSFWorkbook a106 = null; HSSFWorkbook a107 = null; Workbook a108 = null; AppPdfViewer a109 = null; pdfbox a110 = null; itext a111 = null; poi a112 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("PDDocument", "null", "PdfReader", "null", "boolean", "true"),
            keywords("PDDocument a = null; PdfReader b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("PDDocument a = null; PdfReader b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "PDFDocumentProxy", "const", "PDFPageProxy", "const", "PDFDocumentLoadingTask", "const", "PDFWorker", "const", "PDFDataRangeTransport", "const", "PageViewport", "const", "RenderTask", "const", "PDFDocument", "const", "PDFPage", "const", "PDFFont", "const", "PDFImage", "const", "PDFForm", "const", "PDFTextField", "const", "PDFCheckBox", "const", "PDFDropdown", "const", "PDFOptionList", "const", "PDFRadioGroup", "const", "PDFButton", "const", "PDFSignature", "const", "StandardFonts", "const", "navigator", "const", "const", "const", "const", "true"),
            keywords("const a0 = PDFDocumentProxy; const a1 = PDFPageProxy; const a2 = PDFDocumentLoadingTask; const a3 = PDFWorker; const a4 = PDFDataRangeTransport; const a5 = PageViewport; const a6 = RenderTask; const a7 = PDFDocument; const a8 = PDFPage; const a9 = PDFFont; const a10 = PDFImage; const a11 = PDFForm; const a12 = PDFTextField; const a13 = PDFCheckBox; const a14 = PDFDropdown; const a15 = PDFOptionList; const a16 = PDFRadioGroup; const a17 = PDFButton; const a18 = PDFSignature; const a19 = StandardFonts; const a20 = navigator; const a21 = pdfjsLib; const a22 = pdfLib; const a23 = getDocument; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PDFDocumentProxy; const a1 = PDFPageProxy; const a2 = PDFDocumentLoadingTask; const a3 = PDFWorker; const a4 = PDFDataRangeTransport; const a5 = PageViewport; const a6 = RenderTask; const a7 = PDFDocument; const a8 = PDFPage; const a9 = PDFFont; const a10 = PDFImage; const a11 = PDFForm; const a12 = PDFTextField; const a13 = PDFCheckBox; const a14 = PDFDropdown; const a15 = PDFOptionList; const a16 = PDFRadioGroup; const a17 = PDFButton; const a18 = PDFSignature; const a19 = StandardFonts; const a20 = navigator; const a21 = pdfjsLib; const a22 = pdfLib; const a23 = getDocument; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "PDFDocumentProxy", "const", "navigator", "const", "true"),
            keywords("const a = PDFDocumentProxy; const n = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a = PDFDocumentProxy; const n = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "PDFDocumentProxy", "let", "PDFPageProxy", "let", "PDFDocumentLoadingTask", "let", "PDFWorker", "let", "PDFDataRangeTransport", "let", "PageViewport", "let", "RenderTask", "let", "PDFDocument", "let", "PDFPage", "let", "PDFFont", "let", "PDFImage", "let", "PDFForm", "let", "PDFTextField", "let", "PDFCheckBox", "let", "PDFDropdown", "let", "PDFOptionList", "let", "PDFRadioGroup", "let", "PDFButton", "let", "PDFSignature", "let", "StandardFonts", "let", "navigator", "let", "let", "let", "const", "boolean", "true"),
            keywords("let a0: PDFDocumentProxy = x; let a1: PDFPageProxy = x; let a2: PDFDocumentLoadingTask = x; let a3: PDFWorker = x; let a4: PDFDataRangeTransport = x; let a5: PageViewport = x; let a6: RenderTask = x; let a7: PDFDocument = x; let a8: PDFPage = x; let a9: PDFFont = x; let a10: PDFImage = x; let a11: PDFForm = x; let a12: PDFTextField = x; let a13: PDFCheckBox = x; let a14: PDFDropdown = x; let a15: PDFOptionList = x; let a16: PDFRadioGroup = x; let a17: PDFButton = x; let a18: PDFSignature = x; let a19: StandardFonts = x; let a20: navigator = x; let a21: pdfjsLib = x; let a22: pdfLib = x; let a23: getDocument = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PDFDocumentProxy = x; let a1: PDFPageProxy = x; let a2: PDFDocumentLoadingTask = x; let a3: PDFWorker = x; let a4: PDFDataRangeTransport = x; let a5: PageViewport = x; let a6: RenderTask = x; let a7: PDFDocument = x; let a8: PDFPage = x; let a9: PDFFont = x; let a10: PDFImage = x; let a11: PDFForm = x; let a12: PDFTextField = x; let a13: PDFCheckBox = x; let a14: PDFDropdown = x; let a15: PDFOptionList = x; let a16: PDFRadioGroup = x; let a17: PDFButton = x; let a18: PDFSignature = x; let a19: StandardFonts = x; let a20: navigator = x; let a21: pdfjsLib = x; let a22: pdfLib = x; let a23: getDocument = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "PDFDocumentProxy", "const", "true"),
            keywords("let a: PDFDocumentProxy = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PDFDocumentProxy = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "PDFView", "var", "PDFDocument", "var", "PDFPage", "var", "PDFAnnotation", "var", "PDFOutline", "var", "PDFDestination", "var", "PDFSelection", "var", "PDFThumbnailView", "var", "PDFViewDelegate", "var", "PDFDocumentDelegate", "var", "PDFAction", "var", "PDFActionGoTo", "var", "PDFActionNamed", "var", "PDFActionRemoteGoTo", "var", "PDFActionResetForm", "var", "PDFActionURL", "var", "PDFBorder", "var", "UIDocument", "var", "UIDocumentBrowserViewController", "var", "UIDocumentPickerViewController", "var", "QLPreviewController", "var", "QLPreviewItem", "var", "var", "var", "let", "true"),
            keywords("var a0: PDFView = x; var a1: PDFDocument = x; var a2: PDFPage = x; var a3: PDFAnnotation = x; var a4: PDFOutline = x; var a5: PDFDestination = x; var a6: PDFSelection = x; var a7: PDFThumbnailView = x; var a8: PDFViewDelegate = x; var a9: PDFDocumentDelegate = x; var a10: PDFAction = x; var a11: PDFActionGoTo = x; var a12: PDFActionNamed = x; var a13: PDFActionRemoteGoTo = x; var a14: PDFActionResetForm = x; var a15: PDFActionURL = x; var a16: PDFBorder = x; var a17: UIDocument = x; var a18: UIDocumentBrowserViewController = x; var a19: UIDocumentPickerViewController = x; var a20: QLPreviewController = x; var a21: QLPreviewItem = x; var a22: PDFKit = x; var a23: AppPdfViewer = x; var a24: QuickLook = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PDFView = x; var a1: PDFDocument = x; var a2: PDFPage = x; var a3: PDFAnnotation = x; var a4: PDFOutline = x; var a5: PDFDestination = x; var a6: PDFSelection = x; var a7: PDFThumbnailView = x; var a8: PDFViewDelegate = x; var a9: PDFDocumentDelegate = x; var a10: PDFAction = x; var a11: PDFActionGoTo = x; var a12: PDFActionNamed = x; var a13: PDFActionRemoteGoTo = x; var a14: PDFActionResetForm = x; var a15: PDFActionURL = x; var a16: PDFBorder = x; var a17: UIDocument = x; var a18: UIDocumentBrowserViewController = x; var a19: UIDocumentPickerViewController = x; var a20: QLPreviewController = x; var a21: QLPreviewItem = x; var a22: PDFKit = x; var a23: AppPdfViewer = x; var a24: QuickLook = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "PDFView", "var", "PDFDocument", "var", "var", "PDFPage", "let", "true"),
            keywords("var a: PDFView = c; var b: PDFDocument = m; var c: PDFKit = k; var d: PDFPage = q; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: PDFView = c; var b: PDFDocument = m; var c: PDFKit = k; var d: PDFPage = q; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun pdf322DartScalaCsGroovy() {
        // v0.1.322 PDF and document audit: Dart SfPdfViewer and PdfController, Scala PDDocument and PdfReader, C# PdfDocument and SfPdfViewer, Groovy PDDocument and PdfReader dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "SfPdfViewer", "var", "PdfViewerController", "var", "PdfTextSelectionChangedDetails", "var", "PdfPageChangedDetails", "var", "PdfDocumentLoadedDetails", "var", "PdfDocumentLoadFailedDetails", "var", "PdfZoomDetails", "var", "PdfTextSearchResult", "var", "PdfDocument", "var", "PdfPage", "var", "PdfGraphics", "var", "PdfFont", "var", "PdfStandardFont", "var", "PdfTrueTypeFont", "var", "PdfBrush", "var", "PdfPen", "var", "PdfColor", "var", "PdfBitmap", "var", "PdfTemplate", "var", "PdfSection", "var", "PdfPageSettings", "var", "PdfMargins", "var", "PdfPageSize", "var", "PdfPageOrientation", "var", "PdfTextElement", "var", "PdfLayoutResult", "var", "PdfStringFormat", "var", "PdfTextAlignment", "var", "PdfVerticalAlignment", "var", "PdfAnnotation", "var", "PdfTextWebLink", "var", "PdfDocumentLinkAnnotation", "var", "PdfUriAnnotation", "var", "PdfFileLinkAnnotation", "var", "PdfTextMarkupAnnotation", "var", "PdfRectangleAnnotation", "var", "PdfLineAnnotation", "var", "PdfEllipseAnnotation", "var", "PdfPolygonAnnotation", "var", "PdfPolylineAnnotation", "var", "PdfInkAnnotation", "var", "PdfPopupAnnotation", "var", "PdfWatermarkAnnotation", "var", "PdfForm", "var", "PdfTextBoxField", "var", "PdfCheckBoxField", "var", "PdfComboBoxField", "var", "PdfListBoxField", "var", "PdfRadioButtonListField", "var", "PdfSignatureField", "var", "PdfButtonField", "var", "PdfSecurity", "var", "PdfEncryptionOptions", "var", "PdfPermissionsFlags", "var", "PdfDocumentInformation", "var", "PdfBookmark", "var", "PdfDestination", "var", "PdfNamedDestination", "var", "PdfPageTemplateElement", "var", "PdfGrid", "var", "PdfGridRow", "var", "PdfGridCell", "var", "PdfGridColumn", "var", "PdfOrderedList", "var", "PdfUnorderedList", "var", "PdfListItem", "var", "PdfView", "var", "PdfController", "var", "PdfViewPinch", "var", "PdfControllerPinch", "var", "PdfPageImage", "var", "PDFView", "var", "PDFViewController", "var", "PdfPreview", "var", "PdfPageFormat", "var", "Printing", "var", "var", "var", "var", "true"),
            keywords("var a0: SfPdfViewer = x; var a1: PdfViewerController = x; var a2: PdfTextSelectionChangedDetails = x; var a3: PdfPageChangedDetails = x; var a4: PdfDocumentLoadedDetails = x; var a5: PdfDocumentLoadFailedDetails = x; var a6: PdfZoomDetails = x; var a7: PdfTextSearchResult = x; var a8: PdfDocument = x; var a9: PdfPage = x; var a10: PdfGraphics = x; var a11: PdfFont = x; var a12: PdfStandardFont = x; var a13: PdfTrueTypeFont = x; var a14: PdfBrush = x; var a15: PdfPen = x; var a16: PdfColor = x; var a17: PdfBitmap = x; var a18: PdfTemplate = x; var a19: PdfSection = x; var a20: PdfPageSettings = x; var a21: PdfMargins = x; var a22: PdfPageSize = x; var a23: PdfPageOrientation = x; var a24: PdfTextElement = x; var a25: PdfLayoutResult = x; var a26: PdfStringFormat = x; var a27: PdfTextAlignment = x; var a28: PdfVerticalAlignment = x; var a29: PdfAnnotation = x; var a30: PdfTextWebLink = x; var a31: PdfDocumentLinkAnnotation = x; var a32: PdfUriAnnotation = x; var a33: PdfFileLinkAnnotation = x; var a34: PdfTextMarkupAnnotation = x; var a35: PdfRectangleAnnotation = x; var a36: PdfLineAnnotation = x; var a37: PdfEllipseAnnotation = x; var a38: PdfPolygonAnnotation = x; var a39: PdfPolylineAnnotation = x; var a40: PdfInkAnnotation = x; var a41: PdfPopupAnnotation = x; var a42: PdfWatermarkAnnotation = x; var a43: PdfForm = x; var a44: PdfTextBoxField = x; var a45: PdfCheckBoxField = x; var a46: PdfComboBoxField = x; var a47: PdfListBoxField = x; var a48: PdfRadioButtonListField = x; var a49: PdfSignatureField = x; var a50: PdfButtonField = x; var a51: PdfSecurity = x; var a52: PdfEncryptionOptions = x; var a53: PdfPermissionsFlags = x; var a54: PdfDocumentInformation = x; var a55: PdfBookmark = x; var a56: PdfDestination = x; var a57: PdfNamedDestination = x; var a58: PdfPageTemplateElement = x; var a59: PdfGrid = x; var a60: PdfGridRow = x; var a61: PdfGridCell = x; var a62: PdfGridColumn = x; var a63: PdfOrderedList = x; var a64: PdfUnorderedList = x; var a65: PdfListItem = x; var a66: PdfView = x; var a67: PdfController = x; var a68: PdfViewPinch = x; var a69: PdfControllerPinch = x; var a70: PdfPageImage = x; var a71: PDFView = x; var a72: PDFViewController = x; var a73: PdfPreview = x; var a74: PdfPageFormat = x; var a75: Printing = x; var a76: syncfusion_flutter_pdfviewer = x; var a77: pdfx = x; var a78: AppPdfViewer = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SfPdfViewer = x; var a1: PdfViewerController = x; var a2: PdfTextSelectionChangedDetails = x; var a3: PdfPageChangedDetails = x; var a4: PdfDocumentLoadedDetails = x; var a5: PdfDocumentLoadFailedDetails = x; var a6: PdfZoomDetails = x; var a7: PdfTextSearchResult = x; var a8: PdfDocument = x; var a9: PdfPage = x; var a10: PdfGraphics = x; var a11: PdfFont = x; var a12: PdfStandardFont = x; var a13: PdfTrueTypeFont = x; var a14: PdfBrush = x; var a15: PdfPen = x; var a16: PdfColor = x; var a17: PdfBitmap = x; var a18: PdfTemplate = x; var a19: PdfSection = x; var a20: PdfPageSettings = x; var a21: PdfMargins = x; var a22: PdfPageSize = x; var a23: PdfPageOrientation = x; var a24: PdfTextElement = x; var a25: PdfLayoutResult = x; var a26: PdfStringFormat = x; var a27: PdfTextAlignment = x; var a28: PdfVerticalAlignment = x; var a29: PdfAnnotation = x; var a30: PdfTextWebLink = x; var a31: PdfDocumentLinkAnnotation = x; var a32: PdfUriAnnotation = x; var a33: PdfFileLinkAnnotation = x; var a34: PdfTextMarkupAnnotation = x; var a35: PdfRectangleAnnotation = x; var a36: PdfLineAnnotation = x; var a37: PdfEllipseAnnotation = x; var a38: PdfPolygonAnnotation = x; var a39: PdfPolylineAnnotation = x; var a40: PdfInkAnnotation = x; var a41: PdfPopupAnnotation = x; var a42: PdfWatermarkAnnotation = x; var a43: PdfForm = x; var a44: PdfTextBoxField = x; var a45: PdfCheckBoxField = x; var a46: PdfComboBoxField = x; var a47: PdfListBoxField = x; var a48: PdfRadioButtonListField = x; var a49: PdfSignatureField = x; var a50: PdfButtonField = x; var a51: PdfSecurity = x; var a52: PdfEncryptionOptions = x; var a53: PdfPermissionsFlags = x; var a54: PdfDocumentInformation = x; var a55: PdfBookmark = x; var a56: PdfDestination = x; var a57: PdfNamedDestination = x; var a58: PdfPageTemplateElement = x; var a59: PdfGrid = x; var a60: PdfGridRow = x; var a61: PdfGridCell = x; var a62: PdfGridColumn = x; var a63: PdfOrderedList = x; var a64: PdfUnorderedList = x; var a65: PdfListItem = x; var a66: PdfView = x; var a67: PdfController = x; var a68: PdfViewPinch = x; var a69: PdfControllerPinch = x; var a70: PdfPageImage = x; var a71: PDFView = x; var a72: PDFViewController = x; var a73: PdfPreview = x; var a74: PdfPageFormat = x; var a75: Printing = x; var a76: syncfusion_flutter_pdfviewer = x; var a77: pdfx = x; var a78: AppPdfViewer = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "SfPdfViewer", "var", "PdfController", "var", "var", "true"),
            keywords("var a: SfPdfViewer = f; var b: PdfController = c; var c: AppPdfViewer = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: SfPdfViewer = f; var b: PdfController = c; var c: AppPdfViewer = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "PdfRenderer", "null", "val", "PdfDocument", "null", "val", "PrintedPdfDocument", "null", "val", "PDDocument", "null", "val", "PDDocumentCatalog", "null", "val", "PDDocumentInformation", "null", "val", "PDPage", "null", "val", "PDPageTree", "null", "val", "PDPageContentStream", "null", "val", "PDResources", "null", "val", "PDAnnotation", "null", "val", "PDAnnotationLink", "null", "val", "PDAction", "null", "val", "PDActionURI", "null", "val", "PDAcroForm", "null", "val", "PDField", "null", "val", "PDTextField", "null", "val", "PDCheckBox", "null", "val", "PDRadioButton", "null", "val", "PDComboBox", "null", "val", "PDListBox", "null", "val", "PDSignature", "null", "val", "PDImageXObject", "null", "val", "PDFormXObject", "null", "val", "PDType1Font", "null", "val", "PDType0Font", "null", "val", "PDTrueTypeFont", "null", "val", "PDType1CFont", "null", "val", "PDFont", "null", "val", "PDFontDescriptor", "null", "val", "PDFRenderer", "null", "val", "PDFTextStripper", "null", "val", "PDFTextStripperByArea", "null", "val", "PDFMarkedContentExtractor", "null", "val", "PDFMergerUtility", "null", "val", "Splitter", "null", "val", "PageExtractor", "null", "val", "Overlay", "null", "val", "Loader", "null", "val", "MemoryUsageSetting", "null", "val", "FDFDocument", "null", "val", "PdfReader", "null", "val", "PdfWriter", "null", "val", "PdfCanvas", "null", "val", "PdfPage", "null", "val", "PdfFont", "null", "val", "PdfFontFactory", "null", "val", "StandardFonts", "null", "val", "PdfAcroForm", "null", "val", "PdfFormField", "null", "val", "PdfTextFormField", "null", "val", "PdfButtonFormField", "null", "val", "PdfChoiceFormField", "null", "val", "PdfSignatureFormField", "null", "val", "PdfAnnotation", "null", "val", "PdfLinkAnnotation", "null", "val", "PdfTextAnnotation", "null", "val", "PdfFreeTextAnnotation", "null", "val", "PdfSquareAnnotation", "null", "val", "PdfCircleAnnotation", "null", "val", "PdfPolygonAnnotation", "null", "val", "PdfPolylineAnnotation", "null", "val", "PdfHighlightAnnotation", "null", "val", "PdfUnderlineAnnotation", "null", "val", "PdfStrikeOutAnnotation", "null", "val", "PdfSquigglyAnnotation", "null", "val", "PdfStampAnnotation", "null", "val", "PdfInkAnnotation", "null", "val", "PdfFileAttachmentAnnotation", "null", "val", "PdfWidgetAnnotation", "null", "val", "PdfDictionary", "null", "val", "PdfName", "null", "val", "PdfArray", "null", "val", "PdfString", "null", "val", "PdfNumber", "null", "val", "PdfBoolean", "null", "val", "PdfStream", "null", "val", "PdfObject", "null", "val", "PdfIndirectReference", "null", "val", "PdfResources", "null", "val", "PdfXObject", "null", "val", "PdfFormXObject", "null", "val", "PdfImageXObject", "null", "val", "PdfOutline", "null", "val", "PdfDestination", "null", "val", "PdfExplicitDestination", "null", "val", "PdfAction", "null", "val", "PdfGoToAction", "null", "val", "PdfUriAction", "null", "val", "PdfSignature", "null", "val", "PdfSigner", "null", "val", "SignatureUtil", "null", "val", "Document", "null", "val", "Paragraph", "null", "val", "Table", "null", "val", "Cell", "null", "val", "AreaBreak", "null", "val", "XWPFDocument", "null", "val", "XWPFParagraph", "null", "val", "XWPFRun", "null", "val", "XWPFTable", "null", "val", "XWPFTableRow", "null", "val", "XWPFTableCell", "null", "val", "HWPFDocument", "null", "val", "POIFSFileSystem", "null", "val", "OPCPackage", "null", "val", "XSSFWorkbook", "null", "val", "HSSFWorkbook", "null", "val", "Workbook", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: PdfRenderer = null; val a1: PdfDocument = null; val a2: PrintedPdfDocument = null; val a3: PDDocument = null; val a4: PDDocumentCatalog = null; val a5: PDDocumentInformation = null; val a6: PDPage = null; val a7: PDPageTree = null; val a8: PDPageContentStream = null; val a9: PDResources = null; val a10: PDAnnotation = null; val a11: PDAnnotationLink = null; val a12: PDAction = null; val a13: PDActionURI = null; val a14: PDAcroForm = null; val a15: PDField = null; val a16: PDTextField = null; val a17: PDCheckBox = null; val a18: PDRadioButton = null; val a19: PDComboBox = null; val a20: PDListBox = null; val a21: PDSignature = null; val a22: PDImageXObject = null; val a23: PDFormXObject = null; val a24: PDType1Font = null; val a25: PDType0Font = null; val a26: PDTrueTypeFont = null; val a27: PDType1CFont = null; val a28: PDFont = null; val a29: PDFontDescriptor = null; val a30: PDFRenderer = null; val a31: PDFTextStripper = null; val a32: PDFTextStripperByArea = null; val a33: PDFMarkedContentExtractor = null; val a34: PDFMergerUtility = null; val a35: Splitter = null; val a36: PageExtractor = null; val a37: Overlay = null; val a38: Loader = null; val a39: MemoryUsageSetting = null; val a40: FDFDocument = null; val a41: PdfReader = null; val a42: PdfWriter = null; val a43: PdfCanvas = null; val a44: PdfPage = null; val a45: PdfFont = null; val a46: PdfFontFactory = null; val a47: StandardFonts = null; val a48: PdfAcroForm = null; val a49: PdfFormField = null; val a50: PdfTextFormField = null; val a51: PdfButtonFormField = null; val a52: PdfChoiceFormField = null; val a53: PdfSignatureFormField = null; val a54: PdfAnnotation = null; val a55: PdfLinkAnnotation = null; val a56: PdfTextAnnotation = null; val a57: PdfFreeTextAnnotation = null; val a58: PdfSquareAnnotation = null; val a59: PdfCircleAnnotation = null; val a60: PdfPolygonAnnotation = null; val a61: PdfPolylineAnnotation = null; val a62: PdfHighlightAnnotation = null; val a63: PdfUnderlineAnnotation = null; val a64: PdfStrikeOutAnnotation = null; val a65: PdfSquigglyAnnotation = null; val a66: PdfStampAnnotation = null; val a67: PdfInkAnnotation = null; val a68: PdfFileAttachmentAnnotation = null; val a69: PdfWidgetAnnotation = null; val a70: PdfDictionary = null; val a71: PdfName = null; val a72: PdfArray = null; val a73: PdfString = null; val a74: PdfNumber = null; val a75: PdfBoolean = null; val a76: PdfStream = null; val a77: PdfObject = null; val a78: PdfIndirectReference = null; val a79: PdfResources = null; val a80: PdfXObject = null; val a81: PdfFormXObject = null; val a82: PdfImageXObject = null; val a83: PdfOutline = null; val a84: PdfDestination = null; val a85: PdfExplicitDestination = null; val a86: PdfAction = null; val a87: PdfGoToAction = null; val a88: PdfUriAction = null; val a89: PdfSignature = null; val a90: PdfSigner = null; val a91: SignatureUtil = null; val a92: Document = null; val a93: Paragraph = null; val a94: Table = null; val a95: Cell = null; val a96: AreaBreak = null; val a97: XWPFDocument = null; val a98: XWPFParagraph = null; val a99: XWPFRun = null; val a100: XWPFTable = null; val a101: XWPFTableRow = null; val a102: XWPFTableCell = null; val a103: HWPFDocument = null; val a104: POIFSFileSystem = null; val a105: OPCPackage = null; val a106: XSSFWorkbook = null; val a107: HSSFWorkbook = null; val a108: Workbook = null; val a109: AppPdfViewer = null; val a110: pdfbox = null; val a111: itext = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: PdfRenderer = null; val a1: PdfDocument = null; val a2: PrintedPdfDocument = null; val a3: PDDocument = null; val a4: PDDocumentCatalog = null; val a5: PDDocumentInformation = null; val a6: PDPage = null; val a7: PDPageTree = null; val a8: PDPageContentStream = null; val a9: PDResources = null; val a10: PDAnnotation = null; val a11: PDAnnotationLink = null; val a12: PDAction = null; val a13: PDActionURI = null; val a14: PDAcroForm = null; val a15: PDField = null; val a16: PDTextField = null; val a17: PDCheckBox = null; val a18: PDRadioButton = null; val a19: PDComboBox = null; val a20: PDListBox = null; val a21: PDSignature = null; val a22: PDImageXObject = null; val a23: PDFormXObject = null; val a24: PDType1Font = null; val a25: PDType0Font = null; val a26: PDTrueTypeFont = null; val a27: PDType1CFont = null; val a28: PDFont = null; val a29: PDFontDescriptor = null; val a30: PDFRenderer = null; val a31: PDFTextStripper = null; val a32: PDFTextStripperByArea = null; val a33: PDFMarkedContentExtractor = null; val a34: PDFMergerUtility = null; val a35: Splitter = null; val a36: PageExtractor = null; val a37: Overlay = null; val a38: Loader = null; val a39: MemoryUsageSetting = null; val a40: FDFDocument = null; val a41: PdfReader = null; val a42: PdfWriter = null; val a43: PdfCanvas = null; val a44: PdfPage = null; val a45: PdfFont = null; val a46: PdfFontFactory = null; val a47: StandardFonts = null; val a48: PdfAcroForm = null; val a49: PdfFormField = null; val a50: PdfTextFormField = null; val a51: PdfButtonFormField = null; val a52: PdfChoiceFormField = null; val a53: PdfSignatureFormField = null; val a54: PdfAnnotation = null; val a55: PdfLinkAnnotation = null; val a56: PdfTextAnnotation = null; val a57: PdfFreeTextAnnotation = null; val a58: PdfSquareAnnotation = null; val a59: PdfCircleAnnotation = null; val a60: PdfPolygonAnnotation = null; val a61: PdfPolylineAnnotation = null; val a62: PdfHighlightAnnotation = null; val a63: PdfUnderlineAnnotation = null; val a64: PdfStrikeOutAnnotation = null; val a65: PdfSquigglyAnnotation = null; val a66: PdfStampAnnotation = null; val a67: PdfInkAnnotation = null; val a68: PdfFileAttachmentAnnotation = null; val a69: PdfWidgetAnnotation = null; val a70: PdfDictionary = null; val a71: PdfName = null; val a72: PdfArray = null; val a73: PdfString = null; val a74: PdfNumber = null; val a75: PdfBoolean = null; val a76: PdfStream = null; val a77: PdfObject = null; val a78: PdfIndirectReference = null; val a79: PdfResources = null; val a80: PdfXObject = null; val a81: PdfFormXObject = null; val a82: PdfImageXObject = null; val a83: PdfOutline = null; val a84: PdfDestination = null; val a85: PdfExplicitDestination = null; val a86: PdfAction = null; val a87: PdfGoToAction = null; val a88: PdfUriAction = null; val a89: PdfSignature = null; val a90: PdfSigner = null; val a91: SignatureUtil = null; val a92: Document = null; val a93: Paragraph = null; val a94: Table = null; val a95: Cell = null; val a96: AreaBreak = null; val a97: XWPFDocument = null; val a98: XWPFParagraph = null; val a99: XWPFRun = null; val a100: XWPFTable = null; val a101: XWPFTableRow = null; val a102: XWPFTableCell = null; val a103: HWPFDocument = null; val a104: POIFSFileSystem = null; val a105: OPCPackage = null; val a106: XSSFWorkbook = null; val a107: HSSFWorkbook = null; val a108: Workbook = null; val a109: AppPdfViewer = null; val a110: pdfbox = null; val a111: itext = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "PDDocument", "null", "val", "PdfReader", "null", "val", "true"),
            keywords("val a: PDDocument = null; val b: PdfReader = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: PDDocument = null; val b: PdfReader = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("PdfDocument", "null", "PdfPage", "null", "PdfPageRenderOptions", "null", "PdfPageDimensions", "null", "PdfGraphics", "null", "PdfFont", "null", "PdfStandardFont", "null", "PdfTrueTypeFont", "null", "PdfBrush", "null", "PdfSolidBrush", "null", "PdfPen", "null", "PdfColor", "null", "PdfBitmap", "null", "PdfTemplate", "null", "PdfSection", "null", "PdfPageSettings", "null", "PdfMargins", "null", "PdfPageSize", "null", "PdfPageOrientation", "null", "PdfTextElement", "null", "PdfLayoutResult", "null", "PdfStringFormat", "null", "PdfAnnotation", "null", "PdfReader", "null", "PdfWriter", "null", "PdfCanvas", "null", "PdfAcroForm", "null", "PdfFormField", "null", "PdfLinkAnnotation", "null", "PdfTextAnnotation", "null", "PdfDictionary", "null", "PdfName", "null", "PdfArray", "null", "PdfString", "null", "PdfStream", "null", "PdfObject", "null", "PdfOutline", "null", "PdfDestination", "null", "PdfAction", "null", "PdfSignature", "null", "PdfSigner", "null", "XGraphics", "null", "XFont", "null", "XBrush", "null", "XPen", "null", "XColor", "null", "XImage", "null", "XRect", "null", "SfPdfViewer", "null", "PdfViewer", "null", "PdfViewerControl", "null", "WordDocument", "null", "ExcelEngine", "null", "IWorkbook", "null", "IWorksheet", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("PdfDocument a0 = null; PdfPage a1 = null; PdfPageRenderOptions a2 = null; PdfPageDimensions a3 = null; PdfGraphics a4 = null; PdfFont a5 = null; PdfStandardFont a6 = null; PdfTrueTypeFont a7 = null; PdfBrush a8 = null; PdfSolidBrush a9 = null; PdfPen a10 = null; PdfColor a11 = null; PdfBitmap a12 = null; PdfTemplate a13 = null; PdfSection a14 = null; PdfPageSettings a15 = null; PdfMargins a16 = null; PdfPageSize a17 = null; PdfPageOrientation a18 = null; PdfTextElement a19 = null; PdfLayoutResult a20 = null; PdfStringFormat a21 = null; PdfAnnotation a22 = null; PdfReader a23 = null; PdfWriter a24 = null; PdfCanvas a25 = null; PdfAcroForm a26 = null; PdfFormField a27 = null; PdfLinkAnnotation a28 = null; PdfTextAnnotation a29 = null; PdfDictionary a30 = null; PdfName a31 = null; PdfArray a32 = null; PdfString a33 = null; PdfStream a34 = null; PdfObject a35 = null; PdfOutline a36 = null; PdfDestination a37 = null; PdfAction a38 = null; PdfSignature a39 = null; PdfSigner a40 = null; XGraphics a41 = null; XFont a42 = null; XBrush a43 = null; XPen a44 = null; XColor a45 = null; XImage a46 = null; XRect a47 = null; SfPdfViewer a48 = null; PdfViewer a49 = null; PdfViewerControl a50 = null; WordDocument a51 = null; ExcelEngine a52 = null; IWorkbook a53 = null; IWorksheet a54 = null; Syncfusion a55 = null; PdfSharp a56 = null; iText a57 = null; AppPdfViewer a58 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PdfDocument a0 = null; PdfPage a1 = null; PdfPageRenderOptions a2 = null; PdfPageDimensions a3 = null; PdfGraphics a4 = null; PdfFont a5 = null; PdfStandardFont a6 = null; PdfTrueTypeFont a7 = null; PdfBrush a8 = null; PdfSolidBrush a9 = null; PdfPen a10 = null; PdfColor a11 = null; PdfBitmap a12 = null; PdfTemplate a13 = null; PdfSection a14 = null; PdfPageSettings a15 = null; PdfMargins a16 = null; PdfPageSize a17 = null; PdfPageOrientation a18 = null; PdfTextElement a19 = null; PdfLayoutResult a20 = null; PdfStringFormat a21 = null; PdfAnnotation a22 = null; PdfReader a23 = null; PdfWriter a24 = null; PdfCanvas a25 = null; PdfAcroForm a26 = null; PdfFormField a27 = null; PdfLinkAnnotation a28 = null; PdfTextAnnotation a29 = null; PdfDictionary a30 = null; PdfName a31 = null; PdfArray a32 = null; PdfString a33 = null; PdfStream a34 = null; PdfObject a35 = null; PdfOutline a36 = null; PdfDestination a37 = null; PdfAction a38 = null; PdfSignature a39 = null; PdfSigner a40 = null; XGraphics a41 = null; XFont a42 = null; XBrush a43 = null; XPen a44 = null; XColor a45 = null; XImage a46 = null; XRect a47 = null; SfPdfViewer a48 = null; PdfViewer a49 = null; PdfViewerControl a50 = null; WordDocument a51 = null; ExcelEngine a52 = null; IWorkbook a53 = null; IWorksheet a54 = null; Syncfusion a55 = null; PdfSharp a56 = null; iText a57 = null; AppPdfViewer a58 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("PdfDocument", "null", "SfPdfViewer", "null", "bool", "true"),
            keywords("PdfDocument a = null; SfPdfViewer b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PdfDocument a = null; SfPdfViewer b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("PdfRenderer", "null", "PdfDocument", "null", "PrintedPdfDocument", "null", "PDDocument", "null", "PDDocumentCatalog", "null", "PDDocumentInformation", "null", "PDPage", "null", "PDPageTree", "null", "PDPageContentStream", "null", "PDResources", "null", "PDAnnotation", "null", "PDAnnotationLink", "null", "PDAction", "null", "PDActionURI", "null", "PDAcroForm", "null", "PDField", "null", "PDTextField", "null", "PDCheckBox", "null", "PDRadioButton", "null", "PDComboBox", "null", "PDListBox", "null", "PDSignature", "null", "PDImageXObject", "null", "PDFormXObject", "null", "PDType1Font", "null", "PDType0Font", "null", "PDTrueTypeFont", "null", "PDType1CFont", "null", "PDFont", "null", "PDFontDescriptor", "null", "PDFRenderer", "null", "PDFTextStripper", "null", "PDFTextStripperByArea", "null", "PDFMarkedContentExtractor", "null", "PDFMergerUtility", "null", "Splitter", "null", "PageExtractor", "null", "Overlay", "null", "Loader", "null", "MemoryUsageSetting", "null", "FDFDocument", "null", "PdfReader", "null", "PdfWriter", "null", "PdfCanvas", "null", "PdfPage", "null", "PdfFont", "null", "PdfFontFactory", "null", "StandardFonts", "null", "PdfAcroForm", "null", "PdfFormField", "null", "PdfTextFormField", "null", "PdfButtonFormField", "null", "PdfChoiceFormField", "null", "PdfSignatureFormField", "null", "PdfAnnotation", "null", "PdfLinkAnnotation", "null", "PdfTextAnnotation", "null", "PdfFreeTextAnnotation", "null", "PdfSquareAnnotation", "null", "PdfCircleAnnotation", "null", "PdfPolygonAnnotation", "null", "PdfPolylineAnnotation", "null", "PdfHighlightAnnotation", "null", "PdfUnderlineAnnotation", "null", "PdfStrikeOutAnnotation", "null", "PdfSquigglyAnnotation", "null", "PdfStampAnnotation", "null", "PdfInkAnnotation", "null", "PdfFileAttachmentAnnotation", "null", "PdfWidgetAnnotation", "null", "PdfDictionary", "null", "PdfName", "null", "PdfArray", "null", "PdfString", "null", "PdfNumber", "null", "PdfBoolean", "null", "PdfStream", "null", "PdfObject", "null", "PdfIndirectReference", "null", "PdfResources", "null", "PdfXObject", "null", "PdfFormXObject", "null", "PdfImageXObject", "null", "PdfOutline", "null", "PdfDestination", "null", "PdfExplicitDestination", "null", "PdfAction", "null", "PdfGoToAction", "null", "PdfUriAction", "null", "PdfSignature", "null", "PdfSigner", "null", "SignatureUtil", "null", "Document", "null", "Paragraph", "null", "Table", "null", "Cell", "null", "AreaBreak", "null", "XWPFDocument", "null", "XWPFParagraph", "null", "XWPFRun", "null", "XWPFTable", "null", "XWPFTableRow", "null", "XWPFTableCell", "null", "HWPFDocument", "null", "POIFSFileSystem", "null", "OPCPackage", "null", "XSSFWorkbook", "null", "HSSFWorkbook", "null", "Workbook", "null", "null", "null", "null", "def", "true"),
            keywords("PdfRenderer a0 = null; PdfDocument a1 = null; PrintedPdfDocument a2 = null; PDDocument a3 = null; PDDocumentCatalog a4 = null; PDDocumentInformation a5 = null; PDPage a6 = null; PDPageTree a7 = null; PDPageContentStream a8 = null; PDResources a9 = null; PDAnnotation a10 = null; PDAnnotationLink a11 = null; PDAction a12 = null; PDActionURI a13 = null; PDAcroForm a14 = null; PDField a15 = null; PDTextField a16 = null; PDCheckBox a17 = null; PDRadioButton a18 = null; PDComboBox a19 = null; PDListBox a20 = null; PDSignature a21 = null; PDImageXObject a22 = null; PDFormXObject a23 = null; PDType1Font a24 = null; PDType0Font a25 = null; PDTrueTypeFont a26 = null; PDType1CFont a27 = null; PDFont a28 = null; PDFontDescriptor a29 = null; PDFRenderer a30 = null; PDFTextStripper a31 = null; PDFTextStripperByArea a32 = null; PDFMarkedContentExtractor a33 = null; PDFMergerUtility a34 = null; Splitter a35 = null; PageExtractor a36 = null; Overlay a37 = null; Loader a38 = null; MemoryUsageSetting a39 = null; FDFDocument a40 = null; PdfReader a41 = null; PdfWriter a42 = null; PdfCanvas a43 = null; PdfPage a44 = null; PdfFont a45 = null; PdfFontFactory a46 = null; StandardFonts a47 = null; PdfAcroForm a48 = null; PdfFormField a49 = null; PdfTextFormField a50 = null; PdfButtonFormField a51 = null; PdfChoiceFormField a52 = null; PdfSignatureFormField a53 = null; PdfAnnotation a54 = null; PdfLinkAnnotation a55 = null; PdfTextAnnotation a56 = null; PdfFreeTextAnnotation a57 = null; PdfSquareAnnotation a58 = null; PdfCircleAnnotation a59 = null; PdfPolygonAnnotation a60 = null; PdfPolylineAnnotation a61 = null; PdfHighlightAnnotation a62 = null; PdfUnderlineAnnotation a63 = null; PdfStrikeOutAnnotation a64 = null; PdfSquigglyAnnotation a65 = null; PdfStampAnnotation a66 = null; PdfInkAnnotation a67 = null; PdfFileAttachmentAnnotation a68 = null; PdfWidgetAnnotation a69 = null; PdfDictionary a70 = null; PdfName a71 = null; PdfArray a72 = null; PdfString a73 = null; PdfNumber a74 = null; PdfBoolean a75 = null; PdfStream a76 = null; PdfObject a77 = null; PdfIndirectReference a78 = null; PdfResources a79 = null; PdfXObject a80 = null; PdfFormXObject a81 = null; PdfImageXObject a82 = null; PdfOutline a83 = null; PdfDestination a84 = null; PdfExplicitDestination a85 = null; PdfAction a86 = null; PdfGoToAction a87 = null; PdfUriAction a88 = null; PdfSignature a89 = null; PdfSigner a90 = null; SignatureUtil a91 = null; Document a92 = null; Paragraph a93 = null; Table a94 = null; Cell a95 = null; AreaBreak a96 = null; XWPFDocument a97 = null; XWPFParagraph a98 = null; XWPFRun a99 = null; XWPFTable a100 = null; XWPFTableRow a101 = null; XWPFTableCell a102 = null; HWPFDocument a103 = null; POIFSFileSystem a104 = null; OPCPackage a105 = null; XSSFWorkbook a106 = null; HSSFWorkbook a107 = null; Workbook a108 = null; AppPdfViewer a109 = null; pdfbox a110 = null; itext a111 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("PdfRenderer a0 = null; PdfDocument a1 = null; PrintedPdfDocument a2 = null; PDDocument a3 = null; PDDocumentCatalog a4 = null; PDDocumentInformation a5 = null; PDPage a6 = null; PDPageTree a7 = null; PDPageContentStream a8 = null; PDResources a9 = null; PDAnnotation a10 = null; PDAnnotationLink a11 = null; PDAction a12 = null; PDActionURI a13 = null; PDAcroForm a14 = null; PDField a15 = null; PDTextField a16 = null; PDCheckBox a17 = null; PDRadioButton a18 = null; PDComboBox a19 = null; PDListBox a20 = null; PDSignature a21 = null; PDImageXObject a22 = null; PDFormXObject a23 = null; PDType1Font a24 = null; PDType0Font a25 = null; PDTrueTypeFont a26 = null; PDType1CFont a27 = null; PDFont a28 = null; PDFontDescriptor a29 = null; PDFRenderer a30 = null; PDFTextStripper a31 = null; PDFTextStripperByArea a32 = null; PDFMarkedContentExtractor a33 = null; PDFMergerUtility a34 = null; Splitter a35 = null; PageExtractor a36 = null; Overlay a37 = null; Loader a38 = null; MemoryUsageSetting a39 = null; FDFDocument a40 = null; PdfReader a41 = null; PdfWriter a42 = null; PdfCanvas a43 = null; PdfPage a44 = null; PdfFont a45 = null; PdfFontFactory a46 = null; StandardFonts a47 = null; PdfAcroForm a48 = null; PdfFormField a49 = null; PdfTextFormField a50 = null; PdfButtonFormField a51 = null; PdfChoiceFormField a52 = null; PdfSignatureFormField a53 = null; PdfAnnotation a54 = null; PdfLinkAnnotation a55 = null; PdfTextAnnotation a56 = null; PdfFreeTextAnnotation a57 = null; PdfSquareAnnotation a58 = null; PdfCircleAnnotation a59 = null; PdfPolygonAnnotation a60 = null; PdfPolylineAnnotation a61 = null; PdfHighlightAnnotation a62 = null; PdfUnderlineAnnotation a63 = null; PdfStrikeOutAnnotation a64 = null; PdfSquigglyAnnotation a65 = null; PdfStampAnnotation a66 = null; PdfInkAnnotation a67 = null; PdfFileAttachmentAnnotation a68 = null; PdfWidgetAnnotation a69 = null; PdfDictionary a70 = null; PdfName a71 = null; PdfArray a72 = null; PdfString a73 = null; PdfNumber a74 = null; PdfBoolean a75 = null; PdfStream a76 = null; PdfObject a77 = null; PdfIndirectReference a78 = null; PdfResources a79 = null; PdfXObject a80 = null; PdfFormXObject a81 = null; PdfImageXObject a82 = null; PdfOutline a83 = null; PdfDestination a84 = null; PdfExplicitDestination a85 = null; PdfAction a86 = null; PdfGoToAction a87 = null; PdfUriAction a88 = null; PdfSignature a89 = null; PdfSigner a90 = null; SignatureUtil a91 = null; Document a92 = null; Paragraph a93 = null; Table a94 = null; Cell a95 = null; AreaBreak a96 = null; XWPFDocument a97 = null; XWPFParagraph a98 = null; XWPFRun a99 = null; XWPFTable a100 = null; XWPFTableRow a101 = null; XWPFTableCell a102 = null; HWPFDocument a103 = null; POIFSFileSystem a104 = null; OPCPackage a105 = null; XSSFWorkbook a106 = null; HSSFWorkbook a107 = null; Workbook a108 = null; AppPdfViewer a109 = null; pdfbox a110 = null; itext a111 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("PDDocument", "null", "PdfReader", "null", "def", "true"),
            keywords("PDDocument a = null; PdfReader b = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("PDDocument a = null; PdfReader b = null; def y = true", SyntaxLanguage.GROOVY)
        )
    }

    @Test
    fun pdf322ObjcHtmlPythonConfirm() {
        // v0.1.322 PDF and document audit: ObjC PDFView and PDFDocument dye; HTML embed and object and type dye as before, Python PdfReader stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("PDFView", "nil", "PDFDocument", "nil", "PDFPage", "nil", "PDFAnnotation", "nil", "PDFOutline", "nil", "PDFDestination", "nil", "PDFSelection", "nil", "PDFThumbnailView", "nil", "PDFViewDelegate", "nil", "PDFDocumentDelegate", "nil", "PDFAction", "nil", "PDFActionGoTo", "nil", "PDFActionNamed", "nil", "PDFActionRemoteGoTo", "nil", "PDFActionResetForm", "nil", "PDFActionURL", "nil", "PDFBorder", "nil", "UIDocument", "nil", "UIDocumentBrowserViewController", "nil", "UIDocumentPickerViewController", "nil", "QLPreviewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("PDFView *a0 = nil; PDFDocument *a1 = nil; PDFPage *a2 = nil; PDFAnnotation *a3 = nil; PDFOutline *a4 = nil; PDFDestination *a5 = nil; PDFSelection *a6 = nil; PDFThumbnailView *a7 = nil; PDFViewDelegate *a8 = nil; PDFDocumentDelegate *a9 = nil; PDFAction *a10 = nil; PDFActionGoTo *a11 = nil; PDFActionNamed *a12 = nil; PDFActionRemoteGoTo *a13 = nil; PDFActionResetForm *a14 = nil; PDFActionURL *a15 = nil; PDFBorder *a16 = nil; UIDocument *a17 = nil; UIDocumentBrowserViewController *a18 = nil; UIDocumentPickerViewController *a19 = nil; QLPreviewController *a20 = nil; PDFKit *a21 = nil; AppPdfViewer *a22 = nil; QuickLook *a23 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("PDFView *a0 = nil; PDFDocument *a1 = nil; PDFPage *a2 = nil; PDFAnnotation *a3 = nil; PDFOutline *a4 = nil; PDFDestination *a5 = nil; PDFSelection *a6 = nil; PDFThumbnailView *a7 = nil; PDFViewDelegate *a8 = nil; PDFDocumentDelegate *a9 = nil; PDFAction *a10 = nil; PDFActionGoTo *a11 = nil; PDFActionNamed *a12 = nil; PDFActionRemoteGoTo *a13 = nil; PDFActionResetForm *a14 = nil; PDFActionURL *a15 = nil; PDFBorder *a16 = nil; UIDocument *a17 = nil; UIDocumentBrowserViewController *a18 = nil; UIDocumentPickerViewController *a19 = nil; QLPreviewController *a20 = nil; PDFKit *a21 = nil; AppPdfViewer *a22 = nil; QuickLook *a23 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("PDFView", "nil", "PDFDocument", "nil", "BOOL", "YES"),
            keywords("PDFView *a = nil; PDFDocument *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("PDFView *a = nil; PDFDocument *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("<embed", "type", "<object", "data", "</object"),
            keywords("<embed type=\"application/pdf\"><object data=\"x.pdf\"></object>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"application/pdf\"", "\"x.pdf\""),
            strings("<embed type=\"application/pdf\"><object data=\"x.pdf\"></object>", SyntaxLanguage.HTML)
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
            listOf("from", "import", "import", "True"),
            keywords("from pypdf import PdfReader, PdfWriter\nimport fitz\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("from pypdf import PdfReader, PdfWriter\nimport fitz\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("from", "import", "True"),
            keywords("from pypdf import PdfReader\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("from pypdf import PdfReader\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a = 322; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a = 322; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 322\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 322\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 322\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 322\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 322\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 322\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 322; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 322; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 322\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 322\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 322\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 322\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 322; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 322; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 322; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 322; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("PdfRenderer true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PdfRenderer true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("PdfRenderer true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PdfRenderer true", SyntaxLanguage.PLAIN)
        )
    }
}
