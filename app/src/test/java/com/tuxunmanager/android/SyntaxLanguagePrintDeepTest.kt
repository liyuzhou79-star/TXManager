package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguagePrintDeepTest: printdeep audit tests
 * in v0.1.442 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguagePrintDeepTest {

    @Test
    fun printdeep442KotlinJavaScala() {
        // v0.1.442 printdeep audit: Kotlin onWrite and onPrintJobQueued, Java onWrite, Scala onWrite, PrintManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "PrintManager", "val", "PrintDocumentAdapter", "val", "PrintAttributes", "val", "PrintJob", "val", "PrinterId", "val", "PrinterInfo", "val", "PrinterCapabilitiesInfo", "val", "PrintService", "val", "PrintJobInfo", "val", "PrintDocumentInfo", "val", "PrintedPdfDocument", "val", "PdfDocument", "val", "PdfRenderer", "val", "PrinterDiscoverySession", "val", "MediaSize", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "onLayout", "val", "getServiceName", "val", "getResolution", "val", "getColorMode", "val", "getPageCount", "val", "ORIENTATION_LANDSCAPE", "val", "ORIENTATION_PORTRAIT", "val", "getPrintJobs", "val", "isQueued", "val", "isCancelled", "val", "PrintJobId", "val", "isCancelling", "val", "STATE_QUEUED", "val", "STATE_COMPLETED", "val", "STATE_FAILED", "val", "STATE_CANCELLED", "val", "onWrite", "val", "LayoutResultCallback", "val", "WriteResultCallback", "val", "onLayoutFinished", "val", "onLayoutFailed", "val", "onLayoutCancelled", "val", "onWriteFinished", "val", "onWriteFailed", "val", "onWriteCancelled", "val", "EXTRA_PRINT_PREVIEW", "val", "CONTENT_TYPE_DOCUMENT", "val", "CONTENT_TYPE_PHOTO", "val", "PAGE_COUNT_UNKNOWN", "val", "onPrintJobQueued", "val", "onRequestCancelPrintJob", "val", "onCreatePrinterDiscoverySession", "val", "onCustomPrinterIconLoaded", "val", "onStartPrinterDiscovery", "val", "onStopPrinterDiscovery", "val", "onValidatePrinters", "val", "onStartPrinterStateTracking", "val", "onStopPrinterStateTracking", "val", "addPrinters", "val", "getTrackedPrinters", "val", "STATUS_IDLE", "val", "STATUS_UNAVAILABLE", "val", "getPrinterId", "val", "hasCustomPrinterIcon", "val", "loadCustomPrinterIcon", "val", "getMediaSizes", "val", "COLOR_MODE_COLOR", "val", "COLOR_MODE_MONOCHROME", "val", "DUPLEX_MODE_NONE", "val", "DUPLEX_MODE_LONG_EDGE", "val", "DUPLEX_MODE_SHORT_EDGE", "val", "getMediaSize", "val", "getMinMargins", "val", "getDuplexMode", "val", "Resolution", "val", "Margins", "val", "NO_MARGINS", "val", "getWidthMils", "val", "getHeightMils", "val", "getHorizontalDpi", "val", "getVerticalDpi", "val", "asLandscape", "val", "ISO_A4", "val", "NA_LETTER", "val", "UNKNOWN_LANDSCAPE", "val", "PageRange", "val", "ALL_PAGES", "val", "startPage", "val", "finishPage", "val", "openPage", "val", "RENDER_MODE_FOR_DISPLAY", "val", "RENDER_MODE_FOR_PRINT", "val", "PrintHelper", "val", "printBitmap", "val", "setScaleMode", "val", "SCALE_MODE_FIT", "val", "SCALE_MODE_FILL", "val", "systemSupportsPrint", "val", "OnPrintFinishCallback", "val", "val", "val", "val", "true"),
            keywords("val a0: PrintManager = x; val a1: PrintDocumentAdapter = x; val a2: PrintAttributes = x; val a3: PrintJob = x; val a4: PrinterId = x; val a5: PrinterInfo = x; val a6: PrinterCapabilitiesInfo = x; val a7: PrintService = x; val a8: PrintJobInfo = x; val a9: PrintDocumentInfo = x; val a10: PrintedPdfDocument = x; val a11: PdfDocument = x; val a12: PdfRenderer = x; val a13: PrinterDiscoverySession = x; val a14: MediaSize = x; val a15: PrinterJob = x; val a16: Printable = x; val a17: Pageable = x; val a18: PageFormat = x; val a19: Paper = x; val a20: PrintServiceLookup = x; val a21: DocPrintJob = x; val a22: Doc = x; val a23: DocFlavor = x; val a24: SimpleDoc = x; val a25: PrintRequestAttributeSet = x; val a26: HashPrintRequestAttributeSet = x; val a27: PrintServiceAttributeSet = x; val a28: StreamPrintService = x; val a29: StreamPrintServiceFactory = x; val a30: onLayout = x; val a31: getServiceName = x; val a32: getResolution = x; val a33: getColorMode = x; val a34: getPageCount = x; val a35: ORIENTATION_LANDSCAPE = x; val a36: ORIENTATION_PORTRAIT = x; val a37: getPrintJobs = x; val a38: isQueued = x; val a39: isCancelled = x; val a40: PrintJobId = x; val a41: isCancelling = x; val a42: STATE_QUEUED = x; val a43: STATE_COMPLETED = x; val a44: STATE_FAILED = x; val a45: STATE_CANCELLED = x; val a46: onWrite = x; val a47: LayoutResultCallback = x; val a48: WriteResultCallback = x; val a49: onLayoutFinished = x; val a50: onLayoutFailed = x; val a51: onLayoutCancelled = x; val a52: onWriteFinished = x; val a53: onWriteFailed = x; val a54: onWriteCancelled = x; val a55: EXTRA_PRINT_PREVIEW = x; val a56: CONTENT_TYPE_DOCUMENT = x; val a57: CONTENT_TYPE_PHOTO = x; val a58: PAGE_COUNT_UNKNOWN = x; val a59: onPrintJobQueued = x; val a60: onRequestCancelPrintJob = x; val a61: onCreatePrinterDiscoverySession = x; val a62: onCustomPrinterIconLoaded = x; val a63: onStartPrinterDiscovery = x; val a64: onStopPrinterDiscovery = x; val a65: onValidatePrinters = x; val a66: onStartPrinterStateTracking = x; val a67: onStopPrinterStateTracking = x; val a68: addPrinters = x; val a69: getTrackedPrinters = x; val a70: STATUS_IDLE = x; val a71: STATUS_UNAVAILABLE = x; val a72: getPrinterId = x; val a73: hasCustomPrinterIcon = x; val a74: loadCustomPrinterIcon = x; val a75: getMediaSizes = x; val a76: COLOR_MODE_COLOR = x; val a77: COLOR_MODE_MONOCHROME = x; val a78: DUPLEX_MODE_NONE = x; val a79: DUPLEX_MODE_LONG_EDGE = x; val a80: DUPLEX_MODE_SHORT_EDGE = x; val a81: getMediaSize = x; val a82: getMinMargins = x; val a83: getDuplexMode = x; val a84: Resolution = x; val a85: Margins = x; val a86: NO_MARGINS = x; val a87: getWidthMils = x; val a88: getHeightMils = x; val a89: getHorizontalDpi = x; val a90: getVerticalDpi = x; val a91: asLandscape = x; val a92: ISO_A4 = x; val a93: NA_LETTER = x; val a94: UNKNOWN_LANDSCAPE = x; val a95: PageRange = x; val a96: ALL_PAGES = x; val a97: startPage = x; val a98: finishPage = x; val a99: openPage = x; val a100: RENDER_MODE_FOR_DISPLAY = x; val a101: RENDER_MODE_FOR_PRINT = x; val a102: PrintHelper = x; val a103: printBitmap = x; val a104: setScaleMode = x; val a105: SCALE_MODE_FIT = x; val a106: SCALE_MODE_FILL = x; val a107: systemSupportsPrint = x; val a108: OnPrintFinishCallback = x; val a109: printManager = x; val a110: android = x; val a111: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: PrintManager = x; val a1: PrintDocumentAdapter = x; val a2: PrintAttributes = x; val a3: PrintJob = x; val a4: PrinterId = x; val a5: PrinterInfo = x; val a6: PrinterCapabilitiesInfo = x; val a7: PrintService = x; val a8: PrintJobInfo = x; val a9: PrintDocumentInfo = x; val a10: PrintedPdfDocument = x; val a11: PdfDocument = x; val a12: PdfRenderer = x; val a13: PrinterDiscoverySession = x; val a14: MediaSize = x; val a15: PrinterJob = x; val a16: Printable = x; val a17: Pageable = x; val a18: PageFormat = x; val a19: Paper = x; val a20: PrintServiceLookup = x; val a21: DocPrintJob = x; val a22: Doc = x; val a23: DocFlavor = x; val a24: SimpleDoc = x; val a25: PrintRequestAttributeSet = x; val a26: HashPrintRequestAttributeSet = x; val a27: PrintServiceAttributeSet = x; val a28: StreamPrintService = x; val a29: StreamPrintServiceFactory = x; val a30: onLayout = x; val a31: getServiceName = x; val a32: getResolution = x; val a33: getColorMode = x; val a34: getPageCount = x; val a35: ORIENTATION_LANDSCAPE = x; val a36: ORIENTATION_PORTRAIT = x; val a37: getPrintJobs = x; val a38: isQueued = x; val a39: isCancelled = x; val a40: PrintJobId = x; val a41: isCancelling = x; val a42: STATE_QUEUED = x; val a43: STATE_COMPLETED = x; val a44: STATE_FAILED = x; val a45: STATE_CANCELLED = x; val a46: onWrite = x; val a47: LayoutResultCallback = x; val a48: WriteResultCallback = x; val a49: onLayoutFinished = x; val a50: onLayoutFailed = x; val a51: onLayoutCancelled = x; val a52: onWriteFinished = x; val a53: onWriteFailed = x; val a54: onWriteCancelled = x; val a55: EXTRA_PRINT_PREVIEW = x; val a56: CONTENT_TYPE_DOCUMENT = x; val a57: CONTENT_TYPE_PHOTO = x; val a58: PAGE_COUNT_UNKNOWN = x; val a59: onPrintJobQueued = x; val a60: onRequestCancelPrintJob = x; val a61: onCreatePrinterDiscoverySession = x; val a62: onCustomPrinterIconLoaded = x; val a63: onStartPrinterDiscovery = x; val a64: onStopPrinterDiscovery = x; val a65: onValidatePrinters = x; val a66: onStartPrinterStateTracking = x; val a67: onStopPrinterStateTracking = x; val a68: addPrinters = x; val a69: getTrackedPrinters = x; val a70: STATUS_IDLE = x; val a71: STATUS_UNAVAILABLE = x; val a72: getPrinterId = x; val a73: hasCustomPrinterIcon = x; val a74: loadCustomPrinterIcon = x; val a75: getMediaSizes = x; val a76: COLOR_MODE_COLOR = x; val a77: COLOR_MODE_MONOCHROME = x; val a78: DUPLEX_MODE_NONE = x; val a79: DUPLEX_MODE_LONG_EDGE = x; val a80: DUPLEX_MODE_SHORT_EDGE = x; val a81: getMediaSize = x; val a82: getMinMargins = x; val a83: getDuplexMode = x; val a84: Resolution = x; val a85: Margins = x; val a86: NO_MARGINS = x; val a87: getWidthMils = x; val a88: getHeightMils = x; val a89: getHorizontalDpi = x; val a90: getVerticalDpi = x; val a91: asLandscape = x; val a92: ISO_A4 = x; val a93: NA_LETTER = x; val a94: UNKNOWN_LANDSCAPE = x; val a95: PageRange = x; val a96: ALL_PAGES = x; val a97: startPage = x; val a98: finishPage = x; val a99: openPage = x; val a100: RENDER_MODE_FOR_DISPLAY = x; val a101: RENDER_MODE_FOR_PRINT = x; val a102: PrintHelper = x; val a103: printBitmap = x; val a104: setScaleMode = x; val a105: SCALE_MODE_FIT = x; val a106: SCALE_MODE_FILL = x; val a107: systemSupportsPrint = x; val a108: OnPrintFinishCallback = x; val a109: printManager = x; val a110: android = x; val a111: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "print", "val", "val", "val", "val", "val", "val", "val", "val", "val", "getStatus", "val", "getState", "val", "onStart", "val", "val", "val", "val", "val", "val", "getDescription", "val", "getProgress", "val", "Builder", "val", "val", "PageInfo", "val", "val", "true"),
            keywords("val a0: isStarted = x; val a1: isBlocked = x; val a2: isCompleted = x; val a3: isFailed = x; val a4: STATE_CREATED = x; val a5: STATE_STARTED = x; val a6: STATE_BLOCKED = x; val a7: getContentType = x; val a8: getPrinters = x; val a9: getCapabilities = x; val a10: getLocalId = x; val a11: ALL_MARGINS = x; val a12: getLeftMils = x; val a13: getTopMils = x; val a14: getRightMils = x; val a15: getBottomMils = x; val a16: ISO_A3 = x; val a17: NA_LEGAL = x; val a18: UNKNOWN_PORTRAIT = x; val a19: isPortrait = x; val a20: asPortrait = x; val a21: getResolutions = x; val a22: getColorModes = x; val a23: getDuplexModes = x; val a24: STATUS_BUSY = x; val a25: CONTENT_TYPE_UNKNOWN = x; val a26: getCreationTime = x; val a27: removePrinters = x; val a28: printManager = x; val a29: android = x; val a30: androidx = x; val a31: print = x; val a32: printer = x; val a33: cancel = x; val a34: restart = x; val a35: close = x; val a36: build = x; val a37: getId = x; val a38: getLabel = x; val a39: getName = x; val a40: getStatus = x; val a41: getState = x; val a42: onStart = x; val a43: onFinish = x; val a44: render = x; val a45: writeTo = x; val a46: getWidth = x; val a47: getHeight = x; val a48: getDescription = x; val a49: getProgress = x; val a50: Builder = x; val a51: Page = x; val a52: PageInfo = x; val a53: getInfo = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: isStarted = x; val a1: isBlocked = x; val a2: isCompleted = x; val a3: isFailed = x; val a4: STATE_CREATED = x; val a5: STATE_STARTED = x; val a6: STATE_BLOCKED = x; val a7: getContentType = x; val a8: getPrinters = x; val a9: getCapabilities = x; val a10: getLocalId = x; val a11: ALL_MARGINS = x; val a12: getLeftMils = x; val a13: getTopMils = x; val a14: getRightMils = x; val a15: getBottomMils = x; val a16: ISO_A3 = x; val a17: NA_LEGAL = x; val a18: UNKNOWN_PORTRAIT = x; val a19: isPortrait = x; val a20: asPortrait = x; val a21: getResolutions = x; val a22: getColorModes = x; val a23: getDuplexModes = x; val a24: STATUS_BUSY = x; val a25: CONTENT_TYPE_UNKNOWN = x; val a26: getCreationTime = x; val a27: removePrinters = x; val a28: printManager = x; val a29: android = x; val a30: androidx = x; val a31: print = x; val a32: printer = x; val a33: cancel = x; val a34: restart = x; val a35: close = x; val a36: build = x; val a37: getId = x; val a38: getLabel = x; val a39: getName = x; val a40: getStatus = x; val a41: getState = x; val a42: onStart = x; val a43: onFinish = x; val a44: render = x; val a45: writeTo = x; val a46: getWidth = x; val a47: getHeight = x; val a48: getDescription = x; val a49: getProgress = x; val a50: Builder = x; val a51: Page = x; val a52: PageInfo = x; val a53: getInfo = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("PrintManager", "null", "PrintDocumentAdapter", "null", "PrintAttributes", "null", "PrintJob", "null", "PrinterId", "null", "PrinterInfo", "null", "PrinterCapabilitiesInfo", "null", "PrintService", "null", "PrintJobInfo", "null", "PrintDocumentInfo", "null", "PrintedPdfDocument", "null", "PdfDocument", "null", "PdfRenderer", "null", "PrinterDiscoverySession", "null", "MediaSize", "null", "PrinterJob", "null", "Printable", "null", "Pageable", "null", "PageFormat", "null", "Paper", "null", "PrintServiceLookup", "null", "DocPrintJob", "null", "Doc", "null", "DocFlavor", "null", "SimpleDoc", "null", "PrintRequestAttributeSet", "null", "HashPrintRequestAttributeSet", "null", "PrintServiceAttributeSet", "null", "StreamPrintService", "null", "StreamPrintServiceFactory", "null", "onLayout", "null", "getServiceName", "null", "getResolution", "null", "getColorMode", "null", "getPageCount", "null", "ORIENTATION_LANDSCAPE", "null", "ORIENTATION_PORTRAIT", "null", "getPrintJobs", "null", "isQueued", "null", "isCancelled", "null", "PrintJobId", "null", "isCancelling", "null", "STATE_QUEUED", "null", "STATE_COMPLETED", "null", "STATE_FAILED", "null", "STATE_CANCELLED", "null", "onWrite", "null", "LayoutResultCallback", "null", "WriteResultCallback", "null", "onLayoutFinished", "null", "onLayoutFailed", "null", "onLayoutCancelled", "null", "onWriteFinished", "null", "onWriteFailed", "null", "onWriteCancelled", "null", "EXTRA_PRINT_PREVIEW", "null", "CONTENT_TYPE_DOCUMENT", "null", "CONTENT_TYPE_PHOTO", "null", "PAGE_COUNT_UNKNOWN", "null", "onPrintJobQueued", "null", "onRequestCancelPrintJob", "null", "onCreatePrinterDiscoverySession", "null", "onCustomPrinterIconLoaded", "null", "onStartPrinterDiscovery", "null", "onStopPrinterDiscovery", "null", "onValidatePrinters", "null", "onStartPrinterStateTracking", "null", "onStopPrinterStateTracking", "null", "addPrinters", "null", "getTrackedPrinters", "null", "STATUS_IDLE", "null", "STATUS_UNAVAILABLE", "null", "getPrinterId", "null", "hasCustomPrinterIcon", "null", "loadCustomPrinterIcon", "null", "getMediaSizes", "null", "COLOR_MODE_COLOR", "null", "COLOR_MODE_MONOCHROME", "null", "DUPLEX_MODE_NONE", "null", "DUPLEX_MODE_LONG_EDGE", "null", "DUPLEX_MODE_SHORT_EDGE", "null", "getMediaSize", "null", "getMinMargins", "null", "getDuplexMode", "null", "Resolution", "null", "Margins", "null", "NO_MARGINS", "null", "getWidthMils", "null", "getHeightMils", "null", "getHorizontalDpi", "null", "getVerticalDpi", "null", "asLandscape", "null", "ISO_A4", "null", "NA_LETTER", "null", "UNKNOWN_LANDSCAPE", "null", "PageRange", "null", "ALL_PAGES", "null", "startPage", "null", "finishPage", "null", "openPage", "null", "RENDER_MODE_FOR_DISPLAY", "null", "RENDER_MODE_FOR_PRINT", "null", "PrintHelper", "null", "printBitmap", "null", "setScaleMode", "null", "SCALE_MODE_FIT", "null", "SCALE_MODE_FILL", "null", "systemSupportsPrint", "null", "OnPrintFinishCallback", "null", "null", "null", "null", "boolean", "true"),
            keywords("PrintManager a0 = null; PrintDocumentAdapter a1 = null; PrintAttributes a2 = null; PrintJob a3 = null; PrinterId a4 = null; PrinterInfo a5 = null; PrinterCapabilitiesInfo a6 = null; PrintService a7 = null; PrintJobInfo a8 = null; PrintDocumentInfo a9 = null; PrintedPdfDocument a10 = null; PdfDocument a11 = null; PdfRenderer a12 = null; PrinterDiscoverySession a13 = null; MediaSize a14 = null; PrinterJob a15 = null; Printable a16 = null; Pageable a17 = null; PageFormat a18 = null; Paper a19 = null; PrintServiceLookup a20 = null; DocPrintJob a21 = null; Doc a22 = null; DocFlavor a23 = null; SimpleDoc a24 = null; PrintRequestAttributeSet a25 = null; HashPrintRequestAttributeSet a26 = null; PrintServiceAttributeSet a27 = null; StreamPrintService a28 = null; StreamPrintServiceFactory a29 = null; onLayout a30 = null; getServiceName a31 = null; getResolution a32 = null; getColorMode a33 = null; getPageCount a34 = null; ORIENTATION_LANDSCAPE a35 = null; ORIENTATION_PORTRAIT a36 = null; getPrintJobs a37 = null; isQueued a38 = null; isCancelled a39 = null; PrintJobId a40 = null; isCancelling a41 = null; STATE_QUEUED a42 = null; STATE_COMPLETED a43 = null; STATE_FAILED a44 = null; STATE_CANCELLED a45 = null; onWrite a46 = null; LayoutResultCallback a47 = null; WriteResultCallback a48 = null; onLayoutFinished a49 = null; onLayoutFailed a50 = null; onLayoutCancelled a51 = null; onWriteFinished a52 = null; onWriteFailed a53 = null; onWriteCancelled a54 = null; EXTRA_PRINT_PREVIEW a55 = null; CONTENT_TYPE_DOCUMENT a56 = null; CONTENT_TYPE_PHOTO a57 = null; PAGE_COUNT_UNKNOWN a58 = null; onPrintJobQueued a59 = null; onRequestCancelPrintJob a60 = null; onCreatePrinterDiscoverySession a61 = null; onCustomPrinterIconLoaded a62 = null; onStartPrinterDiscovery a63 = null; onStopPrinterDiscovery a64 = null; onValidatePrinters a65 = null; onStartPrinterStateTracking a66 = null; onStopPrinterStateTracking a67 = null; addPrinters a68 = null; getTrackedPrinters a69 = null; STATUS_IDLE a70 = null; STATUS_UNAVAILABLE a71 = null; getPrinterId a72 = null; hasCustomPrinterIcon a73 = null; loadCustomPrinterIcon a74 = null; getMediaSizes a75 = null; COLOR_MODE_COLOR a76 = null; COLOR_MODE_MONOCHROME a77 = null; DUPLEX_MODE_NONE a78 = null; DUPLEX_MODE_LONG_EDGE a79 = null; DUPLEX_MODE_SHORT_EDGE a80 = null; getMediaSize a81 = null; getMinMargins a82 = null; getDuplexMode a83 = null; Resolution a84 = null; Margins a85 = null; NO_MARGINS a86 = null; getWidthMils a87 = null; getHeightMils a88 = null; getHorizontalDpi a89 = null; getVerticalDpi a90 = null; asLandscape a91 = null; ISO_A4 a92 = null; NA_LETTER a93 = null; UNKNOWN_LANDSCAPE a94 = null; PageRange a95 = null; ALL_PAGES a96 = null; startPage a97 = null; finishPage a98 = null; openPage a99 = null; RENDER_MODE_FOR_DISPLAY a100 = null; RENDER_MODE_FOR_PRINT a101 = null; PrintHelper a102 = null; printBitmap a103 = null; setScaleMode a104 = null; SCALE_MODE_FIT a105 = null; SCALE_MODE_FILL a106 = null; systemSupportsPrint a107 = null; OnPrintFinishCallback a108 = null; printManager a109 = null; android a110 = null; androidx a111 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("PrintManager a0 = null; PrintDocumentAdapter a1 = null; PrintAttributes a2 = null; PrintJob a3 = null; PrinterId a4 = null; PrinterInfo a5 = null; PrinterCapabilitiesInfo a6 = null; PrintService a7 = null; PrintJobInfo a8 = null; PrintDocumentInfo a9 = null; PrintedPdfDocument a10 = null; PdfDocument a11 = null; PdfRenderer a12 = null; PrinterDiscoverySession a13 = null; MediaSize a14 = null; PrinterJob a15 = null; Printable a16 = null; Pageable a17 = null; PageFormat a18 = null; Paper a19 = null; PrintServiceLookup a20 = null; DocPrintJob a21 = null; Doc a22 = null; DocFlavor a23 = null; SimpleDoc a24 = null; PrintRequestAttributeSet a25 = null; HashPrintRequestAttributeSet a26 = null; PrintServiceAttributeSet a27 = null; StreamPrintService a28 = null; StreamPrintServiceFactory a29 = null; onLayout a30 = null; getServiceName a31 = null; getResolution a32 = null; getColorMode a33 = null; getPageCount a34 = null; ORIENTATION_LANDSCAPE a35 = null; ORIENTATION_PORTRAIT a36 = null; getPrintJobs a37 = null; isQueued a38 = null; isCancelled a39 = null; PrintJobId a40 = null; isCancelling a41 = null; STATE_QUEUED a42 = null; STATE_COMPLETED a43 = null; STATE_FAILED a44 = null; STATE_CANCELLED a45 = null; onWrite a46 = null; LayoutResultCallback a47 = null; WriteResultCallback a48 = null; onLayoutFinished a49 = null; onLayoutFailed a50 = null; onLayoutCancelled a51 = null; onWriteFinished a52 = null; onWriteFailed a53 = null; onWriteCancelled a54 = null; EXTRA_PRINT_PREVIEW a55 = null; CONTENT_TYPE_DOCUMENT a56 = null; CONTENT_TYPE_PHOTO a57 = null; PAGE_COUNT_UNKNOWN a58 = null; onPrintJobQueued a59 = null; onRequestCancelPrintJob a60 = null; onCreatePrinterDiscoverySession a61 = null; onCustomPrinterIconLoaded a62 = null; onStartPrinterDiscovery a63 = null; onStopPrinterDiscovery a64 = null; onValidatePrinters a65 = null; onStartPrinterStateTracking a66 = null; onStopPrinterStateTracking a67 = null; addPrinters a68 = null; getTrackedPrinters a69 = null; STATUS_IDLE a70 = null; STATUS_UNAVAILABLE a71 = null; getPrinterId a72 = null; hasCustomPrinterIcon a73 = null; loadCustomPrinterIcon a74 = null; getMediaSizes a75 = null; COLOR_MODE_COLOR a76 = null; COLOR_MODE_MONOCHROME a77 = null; DUPLEX_MODE_NONE a78 = null; DUPLEX_MODE_LONG_EDGE a79 = null; DUPLEX_MODE_SHORT_EDGE a80 = null; getMediaSize a81 = null; getMinMargins a82 = null; getDuplexMode a83 = null; Resolution a84 = null; Margins a85 = null; NO_MARGINS a86 = null; getWidthMils a87 = null; getHeightMils a88 = null; getHorizontalDpi a89 = null; getVerticalDpi a90 = null; asLandscape a91 = null; ISO_A4 a92 = null; NA_LETTER a93 = null; UNKNOWN_LANDSCAPE a94 = null; PageRange a95 = null; ALL_PAGES a96 = null; startPage a97 = null; finishPage a98 = null; openPage a99 = null; RENDER_MODE_FOR_DISPLAY a100 = null; RENDER_MODE_FOR_PRINT a101 = null; PrintHelper a102 = null; printBitmap a103 = null; setScaleMode a104 = null; SCALE_MODE_FIT a105 = null; SCALE_MODE_FILL a106 = null; systemSupportsPrint a107 = null; OnPrintFinishCallback a108 = null; printManager a109 = null; android a110 = null; androidx a111 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "print", "null", "null", "null", "null", "null", "null", "null", "null", "null", "getStatus", "null", "getState", "null", "onStart", "null", "null", "null", "null", "null", "null", "getDescription", "null", "getProgress", "null", "Builder", "null", "null", "null", "null", "boolean", "true"),
            keywords("isStarted a0 = null; isBlocked a1 = null; isCompleted a2 = null; isFailed a3 = null; STATE_CREATED a4 = null; STATE_STARTED a5 = null; STATE_BLOCKED a6 = null; getContentType a7 = null; getPrinters a8 = null; getCapabilities a9 = null; getLocalId a10 = null; ALL_MARGINS a11 = null; getLeftMils a12 = null; getTopMils a13 = null; getRightMils a14 = null; getBottomMils a15 = null; ISO_A3 a16 = null; NA_LEGAL a17 = null; UNKNOWN_PORTRAIT a18 = null; isPortrait a19 = null; asPortrait a20 = null; getResolutions a21 = null; getColorModes a22 = null; getDuplexModes a23 = null; STATUS_BUSY a24 = null; CONTENT_TYPE_UNKNOWN a25 = null; getCreationTime a26 = null; removePrinters a27 = null; printManager a28 = null; android a29 = null; androidx a30 = null; print a31 = null; printer a32 = null; cancel a33 = null; restart a34 = null; close a35 = null; build a36 = null; getId a37 = null; getLabel a38 = null; getName a39 = null; getStatus a40 = null; getState a41 = null; onStart a42 = null; onFinish a43 = null; render a44 = null; writeTo a45 = null; getWidth a46 = null; getHeight a47 = null; getDescription a48 = null; getProgress a49 = null; Builder a50 = null; Page a51 = null; PageInfo a52 = null; getInfo a53 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("isStarted a0 = null; isBlocked a1 = null; isCompleted a2 = null; isFailed a3 = null; STATE_CREATED a4 = null; STATE_STARTED a5 = null; STATE_BLOCKED a6 = null; getContentType a7 = null; getPrinters a8 = null; getCapabilities a9 = null; getLocalId a10 = null; ALL_MARGINS a11 = null; getLeftMils a12 = null; getTopMils a13 = null; getRightMils a14 = null; getBottomMils a15 = null; ISO_A3 a16 = null; NA_LEGAL a17 = null; UNKNOWN_PORTRAIT a18 = null; isPortrait a19 = null; asPortrait a20 = null; getResolutions a21 = null; getColorModes a22 = null; getDuplexModes a23 = null; STATUS_BUSY a24 = null; CONTENT_TYPE_UNKNOWN a25 = null; getCreationTime a26 = null; removePrinters a27 = null; printManager a28 = null; android a29 = null; androidx a30 = null; print a31 = null; printer a32 = null; cancel a33 = null; restart a34 = null; close a35 = null; build a36 = null; getId a37 = null; getLabel a38 = null; getName a39 = null; getStatus a40 = null; getState a41 = null; onStart a42 = null; onFinish a43 = null; render a44 = null; writeTo a45 = null; getWidth a46 = null; getHeight a47 = null; getDescription a48 = null; getProgress a49 = null; Builder a50 = null; Page a51 = null; PageInfo a52 = null; getInfo a53 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "PrintManager", "null", "val", "PrintDocumentAdapter", "null", "val", "PrintAttributes", "null", "val", "PrintJob", "null", "val", "PrinterId", "null", "val", "PrinterInfo", "null", "val", "PrinterCapabilitiesInfo", "null", "val", "PrintService", "null", "val", "PrintJobInfo", "null", "val", "PrintDocumentInfo", "null", "val", "PrintedPdfDocument", "null", "val", "PdfDocument", "null", "val", "PdfRenderer", "null", "val", "PrinterDiscoverySession", "null", "val", "MediaSize", "null", "val", "PrinterJob", "null", "val", "Printable", "null", "val", "Pageable", "null", "val", "PageFormat", "null", "val", "Paper", "null", "val", "PrintServiceLookup", "null", "val", "DocPrintJob", "null", "val", "Doc", "null", "val", "DocFlavor", "null", "val", "SimpleDoc", "null", "val", "PrintRequestAttributeSet", "null", "val", "HashPrintRequestAttributeSet", "null", "val", "PrintServiceAttributeSet", "null", "val", "StreamPrintService", "null", "val", "StreamPrintServiceFactory", "null", "val", "onLayout", "null", "val", "getServiceName", "null", "val", "getResolution", "null", "val", "getColorMode", "null", "val", "getPageCount", "null", "val", "ORIENTATION_LANDSCAPE", "null", "val", "ORIENTATION_PORTRAIT", "null", "val", "getPrintJobs", "null", "val", "isQueued", "null", "val", "isCancelled", "null", "val", "PrintJobId", "null", "val", "isCancelling", "null", "val", "STATE_QUEUED", "null", "val", "STATE_COMPLETED", "null", "val", "STATE_FAILED", "null", "val", "STATE_CANCELLED", "null", "val", "onWrite", "null", "val", "LayoutResultCallback", "null", "val", "WriteResultCallback", "null", "val", "onLayoutFinished", "null", "val", "onLayoutFailed", "null", "val", "onLayoutCancelled", "null", "val", "onWriteFinished", "null", "val", "onWriteFailed", "null", "val", "onWriteCancelled", "null", "val", "EXTRA_PRINT_PREVIEW", "null", "val", "CONTENT_TYPE_DOCUMENT", "null", "val", "CONTENT_TYPE_PHOTO", "null", "val", "PAGE_COUNT_UNKNOWN", "null", "val", "onPrintJobQueued", "null", "val", "onRequestCancelPrintJob", "null", "val", "onCreatePrinterDiscoverySession", "null", "val", "onCustomPrinterIconLoaded", "null", "val", "onStartPrinterDiscovery", "null", "val", "onStopPrinterDiscovery", "null", "val", "onValidatePrinters", "null", "val", "onStartPrinterStateTracking", "null", "val", "onStopPrinterStateTracking", "null", "val", "addPrinters", "null", "val", "getTrackedPrinters", "null", "val", "STATUS_IDLE", "null", "val", "STATUS_UNAVAILABLE", "null", "val", "getPrinterId", "null", "val", "hasCustomPrinterIcon", "null", "val", "loadCustomPrinterIcon", "null", "val", "getMediaSizes", "null", "val", "COLOR_MODE_COLOR", "null", "val", "COLOR_MODE_MONOCHROME", "null", "val", "DUPLEX_MODE_NONE", "null", "val", "DUPLEX_MODE_LONG_EDGE", "null", "val", "DUPLEX_MODE_SHORT_EDGE", "null", "val", "getMediaSize", "null", "val", "getMinMargins", "null", "val", "getDuplexMode", "null", "val", "Resolution", "null", "val", "Margins", "null", "val", "NO_MARGINS", "null", "val", "getWidthMils", "null", "val", "getHeightMils", "null", "val", "getHorizontalDpi", "null", "val", "getVerticalDpi", "null", "val", "asLandscape", "null", "val", "ISO_A4", "null", "val", "NA_LETTER", "null", "val", "UNKNOWN_LANDSCAPE", "null", "val", "PageRange", "null", "val", "ALL_PAGES", "null", "val", "startPage", "null", "val", "finishPage", "null", "val", "openPage", "null", "val", "RENDER_MODE_FOR_DISPLAY", "null", "val", "RENDER_MODE_FOR_PRINT", "null", "val", "PrintHelper", "null", "val", "printBitmap", "null", "val", "setScaleMode", "null", "val", "SCALE_MODE_FIT", "null", "val", "SCALE_MODE_FILL", "null", "val", "systemSupportsPrint", "null", "val", "OnPrintFinishCallback", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: PrintManager = null; val a1: PrintDocumentAdapter = null; val a2: PrintAttributes = null; val a3: PrintJob = null; val a4: PrinterId = null; val a5: PrinterInfo = null; val a6: PrinterCapabilitiesInfo = null; val a7: PrintService = null; val a8: PrintJobInfo = null; val a9: PrintDocumentInfo = null; val a10: PrintedPdfDocument = null; val a11: PdfDocument = null; val a12: PdfRenderer = null; val a13: PrinterDiscoverySession = null; val a14: MediaSize = null; val a15: PrinterJob = null; val a16: Printable = null; val a17: Pageable = null; val a18: PageFormat = null; val a19: Paper = null; val a20: PrintServiceLookup = null; val a21: DocPrintJob = null; val a22: Doc = null; val a23: DocFlavor = null; val a24: SimpleDoc = null; val a25: PrintRequestAttributeSet = null; val a26: HashPrintRequestAttributeSet = null; val a27: PrintServiceAttributeSet = null; val a28: StreamPrintService = null; val a29: StreamPrintServiceFactory = null; val a30: onLayout = null; val a31: getServiceName = null; val a32: getResolution = null; val a33: getColorMode = null; val a34: getPageCount = null; val a35: ORIENTATION_LANDSCAPE = null; val a36: ORIENTATION_PORTRAIT = null; val a37: getPrintJobs = null; val a38: isQueued = null; val a39: isCancelled = null; val a40: PrintJobId = null; val a41: isCancelling = null; val a42: STATE_QUEUED = null; val a43: STATE_COMPLETED = null; val a44: STATE_FAILED = null; val a45: STATE_CANCELLED = null; val a46: onWrite = null; val a47: LayoutResultCallback = null; val a48: WriteResultCallback = null; val a49: onLayoutFinished = null; val a50: onLayoutFailed = null; val a51: onLayoutCancelled = null; val a52: onWriteFinished = null; val a53: onWriteFailed = null; val a54: onWriteCancelled = null; val a55: EXTRA_PRINT_PREVIEW = null; val a56: CONTENT_TYPE_DOCUMENT = null; val a57: CONTENT_TYPE_PHOTO = null; val a58: PAGE_COUNT_UNKNOWN = null; val a59: onPrintJobQueued = null; val a60: onRequestCancelPrintJob = null; val a61: onCreatePrinterDiscoverySession = null; val a62: onCustomPrinterIconLoaded = null; val a63: onStartPrinterDiscovery = null; val a64: onStopPrinterDiscovery = null; val a65: onValidatePrinters = null; val a66: onStartPrinterStateTracking = null; val a67: onStopPrinterStateTracking = null; val a68: addPrinters = null; val a69: getTrackedPrinters = null; val a70: STATUS_IDLE = null; val a71: STATUS_UNAVAILABLE = null; val a72: getPrinterId = null; val a73: hasCustomPrinterIcon = null; val a74: loadCustomPrinterIcon = null; val a75: getMediaSizes = null; val a76: COLOR_MODE_COLOR = null; val a77: COLOR_MODE_MONOCHROME = null; val a78: DUPLEX_MODE_NONE = null; val a79: DUPLEX_MODE_LONG_EDGE = null; val a80: DUPLEX_MODE_SHORT_EDGE = null; val a81: getMediaSize = null; val a82: getMinMargins = null; val a83: getDuplexMode = null; val a84: Resolution = null; val a85: Margins = null; val a86: NO_MARGINS = null; val a87: getWidthMils = null; val a88: getHeightMils = null; val a89: getHorizontalDpi = null; val a90: getVerticalDpi = null; val a91: asLandscape = null; val a92: ISO_A4 = null; val a93: NA_LETTER = null; val a94: UNKNOWN_LANDSCAPE = null; val a95: PageRange = null; val a96: ALL_PAGES = null; val a97: startPage = null; val a98: finishPage = null; val a99: openPage = null; val a100: RENDER_MODE_FOR_DISPLAY = null; val a101: RENDER_MODE_FOR_PRINT = null; val a102: PrintHelper = null; val a103: printBitmap = null; val a104: setScaleMode = null; val a105: SCALE_MODE_FIT = null; val a106: SCALE_MODE_FILL = null; val a107: systemSupportsPrint = null; val a108: OnPrintFinishCallback = null; val a109: printManager = null; val a110: android = null; val a111: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: PrintManager = null; val a1: PrintDocumentAdapter = null; val a2: PrintAttributes = null; val a3: PrintJob = null; val a4: PrinterId = null; val a5: PrinterInfo = null; val a6: PrinterCapabilitiesInfo = null; val a7: PrintService = null; val a8: PrintJobInfo = null; val a9: PrintDocumentInfo = null; val a10: PrintedPdfDocument = null; val a11: PdfDocument = null; val a12: PdfRenderer = null; val a13: PrinterDiscoverySession = null; val a14: MediaSize = null; val a15: PrinterJob = null; val a16: Printable = null; val a17: Pageable = null; val a18: PageFormat = null; val a19: Paper = null; val a20: PrintServiceLookup = null; val a21: DocPrintJob = null; val a22: Doc = null; val a23: DocFlavor = null; val a24: SimpleDoc = null; val a25: PrintRequestAttributeSet = null; val a26: HashPrintRequestAttributeSet = null; val a27: PrintServiceAttributeSet = null; val a28: StreamPrintService = null; val a29: StreamPrintServiceFactory = null; val a30: onLayout = null; val a31: getServiceName = null; val a32: getResolution = null; val a33: getColorMode = null; val a34: getPageCount = null; val a35: ORIENTATION_LANDSCAPE = null; val a36: ORIENTATION_PORTRAIT = null; val a37: getPrintJobs = null; val a38: isQueued = null; val a39: isCancelled = null; val a40: PrintJobId = null; val a41: isCancelling = null; val a42: STATE_QUEUED = null; val a43: STATE_COMPLETED = null; val a44: STATE_FAILED = null; val a45: STATE_CANCELLED = null; val a46: onWrite = null; val a47: LayoutResultCallback = null; val a48: WriteResultCallback = null; val a49: onLayoutFinished = null; val a50: onLayoutFailed = null; val a51: onLayoutCancelled = null; val a52: onWriteFinished = null; val a53: onWriteFailed = null; val a54: onWriteCancelled = null; val a55: EXTRA_PRINT_PREVIEW = null; val a56: CONTENT_TYPE_DOCUMENT = null; val a57: CONTENT_TYPE_PHOTO = null; val a58: PAGE_COUNT_UNKNOWN = null; val a59: onPrintJobQueued = null; val a60: onRequestCancelPrintJob = null; val a61: onCreatePrinterDiscoverySession = null; val a62: onCustomPrinterIconLoaded = null; val a63: onStartPrinterDiscovery = null; val a64: onStopPrinterDiscovery = null; val a65: onValidatePrinters = null; val a66: onStartPrinterStateTracking = null; val a67: onStopPrinterStateTracking = null; val a68: addPrinters = null; val a69: getTrackedPrinters = null; val a70: STATUS_IDLE = null; val a71: STATUS_UNAVAILABLE = null; val a72: getPrinterId = null; val a73: hasCustomPrinterIcon = null; val a74: loadCustomPrinterIcon = null; val a75: getMediaSizes = null; val a76: COLOR_MODE_COLOR = null; val a77: COLOR_MODE_MONOCHROME = null; val a78: DUPLEX_MODE_NONE = null; val a79: DUPLEX_MODE_LONG_EDGE = null; val a80: DUPLEX_MODE_SHORT_EDGE = null; val a81: getMediaSize = null; val a82: getMinMargins = null; val a83: getDuplexMode = null; val a84: Resolution = null; val a85: Margins = null; val a86: NO_MARGINS = null; val a87: getWidthMils = null; val a88: getHeightMils = null; val a89: getHorizontalDpi = null; val a90: getVerticalDpi = null; val a91: asLandscape = null; val a92: ISO_A4 = null; val a93: NA_LETTER = null; val a94: UNKNOWN_LANDSCAPE = null; val a95: PageRange = null; val a96: ALL_PAGES = null; val a97: startPage = null; val a98: finishPage = null; val a99: openPage = null; val a100: RENDER_MODE_FOR_DISPLAY = null; val a101: RENDER_MODE_FOR_PRINT = null; val a102: PrintHelper = null; val a103: printBitmap = null; val a104: setScaleMode = null; val a105: SCALE_MODE_FIT = null; val a106: SCALE_MODE_FILL = null; val a107: systemSupportsPrint = null; val a108: OnPrintFinishCallback = null; val a109: printManager = null; val a110: android = null; val a111: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "print", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "getStatus", "null", "val", "getState", "null", "val", "onStart", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "getDescription", "null", "val", "getProgress", "null", "val", "Builder", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: isStarted = null; val a1: isBlocked = null; val a2: isCompleted = null; val a3: isFailed = null; val a4: STATE_CREATED = null; val a5: STATE_STARTED = null; val a6: STATE_BLOCKED = null; val a7: getContentType = null; val a8: getPrinters = null; val a9: getCapabilities = null; val a10: getLocalId = null; val a11: ALL_MARGINS = null; val a12: getLeftMils = null; val a13: getTopMils = null; val a14: getRightMils = null; val a15: getBottomMils = null; val a16: ISO_A3 = null; val a17: NA_LEGAL = null; val a18: UNKNOWN_PORTRAIT = null; val a19: isPortrait = null; val a20: asPortrait = null; val a21: getResolutions = null; val a22: getColorModes = null; val a23: getDuplexModes = null; val a24: STATUS_BUSY = null; val a25: CONTENT_TYPE_UNKNOWN = null; val a26: getCreationTime = null; val a27: removePrinters = null; val a28: printManager = null; val a29: android = null; val a30: androidx = null; val a31: print = null; val a32: printer = null; val a33: cancel = null; val a34: restart = null; val a35: close = null; val a36: build = null; val a37: getId = null; val a38: getLabel = null; val a39: getName = null; val a40: getStatus = null; val a41: getState = null; val a42: onStart = null; val a43: onFinish = null; val a44: render = null; val a45: writeTo = null; val a46: getWidth = null; val a47: getHeight = null; val a48: getDescription = null; val a49: getProgress = null; val a50: Builder = null; val a51: Page = null; val a52: PageInfo = null; val a53: getInfo = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: isStarted = null; val a1: isBlocked = null; val a2: isCompleted = null; val a3: isFailed = null; val a4: STATE_CREATED = null; val a5: STATE_STARTED = null; val a6: STATE_BLOCKED = null; val a7: getContentType = null; val a8: getPrinters = null; val a9: getCapabilities = null; val a10: getLocalId = null; val a11: ALL_MARGINS = null; val a12: getLeftMils = null; val a13: getTopMils = null; val a14: getRightMils = null; val a15: getBottomMils = null; val a16: ISO_A3 = null; val a17: NA_LEGAL = null; val a18: UNKNOWN_PORTRAIT = null; val a19: isPortrait = null; val a20: asPortrait = null; val a21: getResolutions = null; val a22: getColorModes = null; val a23: getDuplexModes = null; val a24: STATUS_BUSY = null; val a25: CONTENT_TYPE_UNKNOWN = null; val a26: getCreationTime = null; val a27: removePrinters = null; val a28: printManager = null; val a29: android = null; val a30: androidx = null; val a31: print = null; val a32: printer = null; val a33: cancel = null; val a34: restart = null; val a35: close = null; val a36: build = null; val a37: getId = null; val a38: getLabel = null; val a39: getName = null; val a40: getStatus = null; val a41: getState = null; val a42: onStart = null; val a43: onFinish = null; val a44: render = null; val a45: writeTo = null; val a46: getWidth = null; val a47: getHeight = null; val a48: getDescription = null; val a49: getProgress = null; val a50: Builder = null; val a51: Page = null; val a52: PageInfo = null; val a53: getInfo = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun printdeep442JsSwiftGroovyObjc() {
        // v0.1.442 printdeep audit: JS onWrite and PrintManager stay plain and window dyes as before, Swift UIPrintInteractionController dyes as before, Groovy onWrite dyes, ObjC UIPrintInteractionController dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = onLayout; const a1 = PrintManager; const a2 = window; const a3 = navigator; const a4 = printManager; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = onLayout; const a1 = PrintManager; const a2 = window; const a3 = navigator; const a4 = printManager; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = onLayout; const a1 = PrintManager; const a2 = window; const a3 = navigator; const a4 = printManager; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = onLayout; const a1 = PrintManager; const a2 = window; const a3 = navigator; const a4 = printManager; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: onLayout = x; let a1: PrintManager = x; let a2: window = x; let a3: navigator = x; let a4: printManager = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: onLayout = x; let a1: PrintManager = x; let a2: window = x; let a3: navigator = x; let a4: printManager = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: onLayout = x; let a1: PrintManager = x; let a2: window = x; let a3: navigator = x; let a4: printManager = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: onLayout = x; let a1: PrintManager = x; let a2: window = x; let a3: navigator = x; let a4: printManager = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "UIPrintInteractionController", "var", "NSPrintOperation", "var", "var", "var", "let", "true"),
            keywords("var a0: UIPrintInteractionController = x; var a1: NSPrintOperation = x; var a2: onLayout = x; var a3: foundation = x; var a4: printManager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UIPrintInteractionController = x; var a1: NSPrintOperation = x; var a2: onLayout = x; var a3: foundation = x; var a4: printManager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "UIPrintInteractionController", "var", "NSPrintOperation", "var", "var", "var", "let", "true"),
            keywords("var a0: UIPrintInteractionController = x; var a1: NSPrintOperation = x; var a2: onLayout = x; var a3: foundation = x; var a4: printManager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UIPrintInteractionController = x; var a1: NSPrintOperation = x; var a2: onLayout = x; var a3: foundation = x; var a4: printManager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("PrintManager", "null", "PrintDocumentAdapter", "null", "PrintAttributes", "null", "PrintJob", "null", "PrinterId", "null", "PrinterInfo", "null", "PrinterCapabilitiesInfo", "null", "PrintService", "null", "PrintJobInfo", "null", "PrintDocumentInfo", "null", "PrintedPdfDocument", "null", "PdfDocument", "null", "PdfRenderer", "null", "PrinterDiscoverySession", "null", "MediaSize", "null", "PrinterJob", "null", "Printable", "null", "Pageable", "null", "PageFormat", "null", "Paper", "null", "PrintServiceLookup", "null", "DocPrintJob", "null", "Doc", "null", "DocFlavor", "null", "SimpleDoc", "null", "PrintRequestAttributeSet", "null", "HashPrintRequestAttributeSet", "null", "PrintServiceAttributeSet", "null", "StreamPrintService", "null", "StreamPrintServiceFactory", "null", "onLayout", "null", "getServiceName", "null", "getResolution", "null", "getColorMode", "null", "getPageCount", "null", "ORIENTATION_LANDSCAPE", "null", "ORIENTATION_PORTRAIT", "null", "getPrintJobs", "null", "isQueued", "null", "isCancelled", "null", "PrintJobId", "null", "isCancelling", "null", "STATE_QUEUED", "null", "STATE_COMPLETED", "null", "STATE_FAILED", "null", "STATE_CANCELLED", "null", "onWrite", "null", "LayoutResultCallback", "null", "WriteResultCallback", "null", "onLayoutFinished", "null", "onLayoutFailed", "null", "onLayoutCancelled", "null", "onWriteFinished", "null", "onWriteFailed", "null", "onWriteCancelled", "null", "EXTRA_PRINT_PREVIEW", "null", "CONTENT_TYPE_DOCUMENT", "null", "CONTENT_TYPE_PHOTO", "null", "PAGE_COUNT_UNKNOWN", "null", "onPrintJobQueued", "null", "onRequestCancelPrintJob", "null", "onCreatePrinterDiscoverySession", "null", "onCustomPrinterIconLoaded", "null", "onStartPrinterDiscovery", "null", "onStopPrinterDiscovery", "null", "onValidatePrinters", "null", "onStartPrinterStateTracking", "null", "onStopPrinterStateTracking", "null", "addPrinters", "null", "getTrackedPrinters", "null", "STATUS_IDLE", "null", "STATUS_UNAVAILABLE", "null", "getPrinterId", "null", "hasCustomPrinterIcon", "null", "loadCustomPrinterIcon", "null", "getMediaSizes", "null", "COLOR_MODE_COLOR", "null", "COLOR_MODE_MONOCHROME", "null", "DUPLEX_MODE_NONE", "null", "DUPLEX_MODE_LONG_EDGE", "null", "DUPLEX_MODE_SHORT_EDGE", "null", "getMediaSize", "null", "getMinMargins", "null", "getDuplexMode", "null", "Resolution", "null", "Margins", "null", "NO_MARGINS", "null", "getWidthMils", "null", "getHeightMils", "null", "getHorizontalDpi", "null", "getVerticalDpi", "null", "asLandscape", "null", "ISO_A4", "null", "NA_LETTER", "null", "UNKNOWN_LANDSCAPE", "null", "PageRange", "null", "ALL_PAGES", "null", "startPage", "null", "finishPage", "null", "openPage", "null", "RENDER_MODE_FOR_DISPLAY", "null", "RENDER_MODE_FOR_PRINT", "null", "PrintHelper", "null", "printBitmap", "null", "setScaleMode", "null", "SCALE_MODE_FIT", "null", "SCALE_MODE_FILL", "null", "systemSupportsPrint", "null", "OnPrintFinishCallback", "null", "null", "null", "null", "def", "true"),
            keywords("PrintManager a0 = null; PrintDocumentAdapter a1 = null; PrintAttributes a2 = null; PrintJob a3 = null; PrinterId a4 = null; PrinterInfo a5 = null; PrinterCapabilitiesInfo a6 = null; PrintService a7 = null; PrintJobInfo a8 = null; PrintDocumentInfo a9 = null; PrintedPdfDocument a10 = null; PdfDocument a11 = null; PdfRenderer a12 = null; PrinterDiscoverySession a13 = null; MediaSize a14 = null; PrinterJob a15 = null; Printable a16 = null; Pageable a17 = null; PageFormat a18 = null; Paper a19 = null; PrintServiceLookup a20 = null; DocPrintJob a21 = null; Doc a22 = null; DocFlavor a23 = null; SimpleDoc a24 = null; PrintRequestAttributeSet a25 = null; HashPrintRequestAttributeSet a26 = null; PrintServiceAttributeSet a27 = null; StreamPrintService a28 = null; StreamPrintServiceFactory a29 = null; onLayout a30 = null; getServiceName a31 = null; getResolution a32 = null; getColorMode a33 = null; getPageCount a34 = null; ORIENTATION_LANDSCAPE a35 = null; ORIENTATION_PORTRAIT a36 = null; getPrintJobs a37 = null; isQueued a38 = null; isCancelled a39 = null; PrintJobId a40 = null; isCancelling a41 = null; STATE_QUEUED a42 = null; STATE_COMPLETED a43 = null; STATE_FAILED a44 = null; STATE_CANCELLED a45 = null; onWrite a46 = null; LayoutResultCallback a47 = null; WriteResultCallback a48 = null; onLayoutFinished a49 = null; onLayoutFailed a50 = null; onLayoutCancelled a51 = null; onWriteFinished a52 = null; onWriteFailed a53 = null; onWriteCancelled a54 = null; EXTRA_PRINT_PREVIEW a55 = null; CONTENT_TYPE_DOCUMENT a56 = null; CONTENT_TYPE_PHOTO a57 = null; PAGE_COUNT_UNKNOWN a58 = null; onPrintJobQueued a59 = null; onRequestCancelPrintJob a60 = null; onCreatePrinterDiscoverySession a61 = null; onCustomPrinterIconLoaded a62 = null; onStartPrinterDiscovery a63 = null; onStopPrinterDiscovery a64 = null; onValidatePrinters a65 = null; onStartPrinterStateTracking a66 = null; onStopPrinterStateTracking a67 = null; addPrinters a68 = null; getTrackedPrinters a69 = null; STATUS_IDLE a70 = null; STATUS_UNAVAILABLE a71 = null; getPrinterId a72 = null; hasCustomPrinterIcon a73 = null; loadCustomPrinterIcon a74 = null; getMediaSizes a75 = null; COLOR_MODE_COLOR a76 = null; COLOR_MODE_MONOCHROME a77 = null; DUPLEX_MODE_NONE a78 = null; DUPLEX_MODE_LONG_EDGE a79 = null; DUPLEX_MODE_SHORT_EDGE a80 = null; getMediaSize a81 = null; getMinMargins a82 = null; getDuplexMode a83 = null; Resolution a84 = null; Margins a85 = null; NO_MARGINS a86 = null; getWidthMils a87 = null; getHeightMils a88 = null; getHorizontalDpi a89 = null; getVerticalDpi a90 = null; asLandscape a91 = null; ISO_A4 a92 = null; NA_LETTER a93 = null; UNKNOWN_LANDSCAPE a94 = null; PageRange a95 = null; ALL_PAGES a96 = null; startPage a97 = null; finishPage a98 = null; openPage a99 = null; RENDER_MODE_FOR_DISPLAY a100 = null; RENDER_MODE_FOR_PRINT a101 = null; PrintHelper a102 = null; printBitmap a103 = null; setScaleMode a104 = null; SCALE_MODE_FIT a105 = null; SCALE_MODE_FILL a106 = null; systemSupportsPrint a107 = null; OnPrintFinishCallback a108 = null; printManager a109 = null; android a110 = null; androidx a111 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("PrintManager a0 = null; PrintDocumentAdapter a1 = null; PrintAttributes a2 = null; PrintJob a3 = null; PrinterId a4 = null; PrinterInfo a5 = null; PrinterCapabilitiesInfo a6 = null; PrintService a7 = null; PrintJobInfo a8 = null; PrintDocumentInfo a9 = null; PrintedPdfDocument a10 = null; PdfDocument a11 = null; PdfRenderer a12 = null; PrinterDiscoverySession a13 = null; MediaSize a14 = null; PrinterJob a15 = null; Printable a16 = null; Pageable a17 = null; PageFormat a18 = null; Paper a19 = null; PrintServiceLookup a20 = null; DocPrintJob a21 = null; Doc a22 = null; DocFlavor a23 = null; SimpleDoc a24 = null; PrintRequestAttributeSet a25 = null; HashPrintRequestAttributeSet a26 = null; PrintServiceAttributeSet a27 = null; StreamPrintService a28 = null; StreamPrintServiceFactory a29 = null; onLayout a30 = null; getServiceName a31 = null; getResolution a32 = null; getColorMode a33 = null; getPageCount a34 = null; ORIENTATION_LANDSCAPE a35 = null; ORIENTATION_PORTRAIT a36 = null; getPrintJobs a37 = null; isQueued a38 = null; isCancelled a39 = null; PrintJobId a40 = null; isCancelling a41 = null; STATE_QUEUED a42 = null; STATE_COMPLETED a43 = null; STATE_FAILED a44 = null; STATE_CANCELLED a45 = null; onWrite a46 = null; LayoutResultCallback a47 = null; WriteResultCallback a48 = null; onLayoutFinished a49 = null; onLayoutFailed a50 = null; onLayoutCancelled a51 = null; onWriteFinished a52 = null; onWriteFailed a53 = null; onWriteCancelled a54 = null; EXTRA_PRINT_PREVIEW a55 = null; CONTENT_TYPE_DOCUMENT a56 = null; CONTENT_TYPE_PHOTO a57 = null; PAGE_COUNT_UNKNOWN a58 = null; onPrintJobQueued a59 = null; onRequestCancelPrintJob a60 = null; onCreatePrinterDiscoverySession a61 = null; onCustomPrinterIconLoaded a62 = null; onStartPrinterDiscovery a63 = null; onStopPrinterDiscovery a64 = null; onValidatePrinters a65 = null; onStartPrinterStateTracking a66 = null; onStopPrinterStateTracking a67 = null; addPrinters a68 = null; getTrackedPrinters a69 = null; STATUS_IDLE a70 = null; STATUS_UNAVAILABLE a71 = null; getPrinterId a72 = null; hasCustomPrinterIcon a73 = null; loadCustomPrinterIcon a74 = null; getMediaSizes a75 = null; COLOR_MODE_COLOR a76 = null; COLOR_MODE_MONOCHROME a77 = null; DUPLEX_MODE_NONE a78 = null; DUPLEX_MODE_LONG_EDGE a79 = null; DUPLEX_MODE_SHORT_EDGE a80 = null; getMediaSize a81 = null; getMinMargins a82 = null; getDuplexMode a83 = null; Resolution a84 = null; Margins a85 = null; NO_MARGINS a86 = null; getWidthMils a87 = null; getHeightMils a88 = null; getHorizontalDpi a89 = null; getVerticalDpi a90 = null; asLandscape a91 = null; ISO_A4 a92 = null; NA_LETTER a93 = null; UNKNOWN_LANDSCAPE a94 = null; PageRange a95 = null; ALL_PAGES a96 = null; startPage a97 = null; finishPage a98 = null; openPage a99 = null; RENDER_MODE_FOR_DISPLAY a100 = null; RENDER_MODE_FOR_PRINT a101 = null; PrintHelper a102 = null; printBitmap a103 = null; setScaleMode a104 = null; SCALE_MODE_FIT a105 = null; SCALE_MODE_FILL a106 = null; systemSupportsPrint a107 = null; OnPrintFinishCallback a108 = null; printManager a109 = null; android a110 = null; androidx a111 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "print", "null", "null", "null", "null", "null", "null", "null", "null", "null", "getStatus", "null", "getState", "null", "onStart", "null", "null", "null", "null", "null", "null", "getDescription", "null", "getProgress", "null", "Builder", "null", "null", "null", "null", "def", "true"),
            keywords("isStarted a0 = null; isBlocked a1 = null; isCompleted a2 = null; isFailed a3 = null; STATE_CREATED a4 = null; STATE_STARTED a5 = null; STATE_BLOCKED a6 = null; getContentType a7 = null; getPrinters a8 = null; getCapabilities a9 = null; getLocalId a10 = null; ALL_MARGINS a11 = null; getLeftMils a12 = null; getTopMils a13 = null; getRightMils a14 = null; getBottomMils a15 = null; ISO_A3 a16 = null; NA_LEGAL a17 = null; UNKNOWN_PORTRAIT a18 = null; isPortrait a19 = null; asPortrait a20 = null; getResolutions a21 = null; getColorModes a22 = null; getDuplexModes a23 = null; STATUS_BUSY a24 = null; CONTENT_TYPE_UNKNOWN a25 = null; getCreationTime a26 = null; removePrinters a27 = null; printManager a28 = null; android a29 = null; androidx a30 = null; print a31 = null; printer a32 = null; cancel a33 = null; restart a34 = null; close a35 = null; build a36 = null; getId a37 = null; getLabel a38 = null; getName a39 = null; getStatus a40 = null; getState a41 = null; onStart a42 = null; onFinish a43 = null; render a44 = null; writeTo a45 = null; getWidth a46 = null; getHeight a47 = null; getDescription a48 = null; getProgress a49 = null; Builder a50 = null; Page a51 = null; PageInfo a52 = null; getInfo a53 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("isStarted a0 = null; isBlocked a1 = null; isCompleted a2 = null; isFailed a3 = null; STATE_CREATED a4 = null; STATE_STARTED a5 = null; STATE_BLOCKED a6 = null; getContentType a7 = null; getPrinters a8 = null; getCapabilities a9 = null; getLocalId a10 = null; ALL_MARGINS a11 = null; getLeftMils a12 = null; getTopMils a13 = null; getRightMils a14 = null; getBottomMils a15 = null; ISO_A3 a16 = null; NA_LEGAL a17 = null; UNKNOWN_PORTRAIT a18 = null; isPortrait a19 = null; asPortrait a20 = null; getResolutions a21 = null; getColorModes a22 = null; getDuplexModes a23 = null; STATUS_BUSY a24 = null; CONTENT_TYPE_UNKNOWN a25 = null; getCreationTime a26 = null; removePrinters a27 = null; printManager a28 = null; android a29 = null; androidx a30 = null; print a31 = null; printer a32 = null; cancel a33 = null; restart a34 = null; close a35 = null; build a36 = null; getId a37 = null; getLabel a38 = null; getName a39 = null; getStatus a40 = null; getState a41 = null; onStart a42 = null; onFinish a43 = null; render a44 = null; writeTo a45 = null; getWidth a46 = null; getHeight a47 = null; getDescription a48 = null; getProgress a49 = null; Builder a50 = null; Page a51 = null; PageInfo a52 = null; getInfo a53 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("UIPrintInteractionController", "nil", "NSPrintOperation", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UIPrintInteractionController *a0 = nil; NSPrintOperation *a1 = nil; onLayout *a2 = nil; foundation *a3 = nil; printManager *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UIPrintInteractionController *a0 = nil; NSPrintOperation *a1 = nil; onLayout *a2 = nil; foundation *a3 = nil; printManager *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("UIPrintInteractionController", "nil", "NSPrintOperation", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UIPrintInteractionController *a0 = nil; NSPrintOperation *a1 = nil; onLayout *a2 = nil; foundation *a3 = nil; printManager *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UIPrintInteractionController *a0 = nil; NSPrintOperation *a1 = nil; onLayout *a2 = nil; foundation *a3 = nil; printManager *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun printdeep442DartCsHtmlPythonConfirm() {
        // v0.1.442 printdeep audit: Dart Printing dyes as before and onWrite stays plain, C# PrintDocument dyes as before; HTML data-print dyes as before, Python onWrite stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "Printing", "var", "PdfPreview", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Printing = x; var a1: PdfPreview = x; var a2: onLayout = x; var a3: flutter = x; var a4: dart = x; var a5: printManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Printing = x; var a1: PdfPreview = x; var a2: onLayout = x; var a3: flutter = x; var a4: dart = x; var a5: printManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "Printing", "var", "PdfPreview", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Printing = x; var a1: PdfPreview = x; var a2: onLayout = x; var a3: flutter = x; var a4: dart = x; var a5: printManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Printing = x; var a1: PdfPreview = x; var a2: onLayout = x; var a3: flutter = x; var a4: dart = x; var a5: printManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("PrintDocument", "null", "PrintDialog", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("PrintDocument a0 = null; PrintDialog a1 = null; onLayout a2 = null; windows a3 = null; system a4 = null; printManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PrintDocument a0 = null; PrintDialog a1 = null; onLayout a2 = null; windows a3 = null; system a4 = null; printManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("PrintDocument", "null", "PrintDialog", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("PrintDocument a0 = null; PrintDialog a1 = null; onLayout a2 = null; windows a3 = null; system a4 = null; printManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PrintDocument a0 = null; PrintDialog a1 = null; onLayout a2 = null; windows a3 = null; system a4 = null; printManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-print", "print", "</div", "<script", "</script"),
            keywords("<div data-print=\"secret\" print=\"x\"></div><script>const a = print;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-print=\"secret\" print=\"x\"></div><script>const a = print;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-print", "print", "</div", "<script", "</script"),
            keywords("<div data-print=\"secret\" print=\"x\"></div><script>const a = print;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-print=\"secret\" print=\"x\"></div><script>const a = print;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = onLayout\nb = printManager\nc = win32print\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = onLayout\nb = printManager\nc = win32print\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = onLayout\nb = printManager\nc = win32print\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = onLayout\nb = printManager\nc = win32print\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: PrintDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PrintDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 442\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 442\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 442\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 442\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = PrintDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PrintDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 442; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 442; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 442\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 442\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 442\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 442\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 442; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 442; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 442; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 442; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: PrintDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PrintDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 442\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 442\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 442\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 442\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = PrintDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PrintDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 442; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 442; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 442\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 442\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 442\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 442\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 442; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 442; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 442; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 442; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("PrintDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PrintDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("PrintDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PrintDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
