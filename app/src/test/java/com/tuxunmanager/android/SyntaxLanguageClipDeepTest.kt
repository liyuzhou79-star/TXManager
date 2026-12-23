package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageClipDeepTest: clipdeep audit tests
 * in v0.1.445 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageClipDeepTest {

    @Test
    fun clipdeep445KotlinJavaScala() {
        // v0.1.445 clipdeep audit: Kotlin setPrimaryClip and MIMETYPE_TEXT_PLAIN, Java setPrimaryClip, Scala setPrimaryClip, ClipboardManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "ClipboardManager", "val", "ClipData", "val", "ClipDescription", "val", "Clipboard", "val", "ClipEntry", "val", "LocalClipboardManager", "val", "LocalClipboard", "val", "OnClipboardChangedListener", "val", "Transferable", "val", "DataFlavor", "val", "StringSelection", "val", "ClipboardOwner", "val", "DragEvent", "val", "DragShadowBuilder", "val", "OnDragListener", "val", "CLIPBOARD_SERVICE", "val", "getPrimaryClip", "val", "setPrimaryClip", "val", "getPrimaryClipDescription", "val", "hasPrimaryClip", "val", "addPrimaryClipChangedListener", "val", "removePrimaryClipChangedListener", "val", "OnPrimaryClipChangedListener", "val", "onPrimaryClipChanged", "val", "clearPrimaryClip", "val", "newPlainText", "val", "newHtmlText", "val", "newRawUri", "val", "newUri", "val", "newIntent", "val", "getItemAt", "val", "getItemCount", "val", "addItem", "val", "coerceToText", "val", "coerceToHtmlText", "val", "getHtmlText", "val", "MIMETYPE_TEXT_PLAIN", "val", "MIMETYPE_TEXT_HTML", "val", "MIMETYPE_TEXT_INTENT", "val", "MIMETYPE_TEXT_URILIST", "val", "hasMimeType", "val", "getMimeType", "val", "getMimeTypeCount", "val", "filterMimeTypes", "val", "compareMimeTypes", "val", "EXTRA_IS_SENSITIVE", "val", "isStyledText", "val", "ClipMetadata", "val", "clipMetadata", "val", "toClipEntry", "val", "getClipEntry", "val", "setClipEntry", "val", "getSystemClipboard", "val", "lostOwnership", "val", "getTransferData", "val", "stringFlavor", "val", "imageFlavor", "val", "javaFileListFlavor", "val", "selectionHtmlFlavor", "val", "fragmentHtmlFlavor", "val", "allHtmlFlavor", "val", "plainTextFlavor", "val", "FlavorListener", "val", "FlavorEvent", "val", "addFlavorListener", "val", "removeFlavorListener", "val", "getAvailableDataFlavors", "val", "isDataFlavorSupported", "val", "getTransferDataFlavors", "val", "setContents", "val", "SystemFlavorMap", "val", "FlavorMap", "val", "getNativesForFlavor", "val", "getFlavorsForNative", "val", "addUnencodedNativeForFlavor", "val", "addFlavorForUnencodedNative", "val", "setNativesForFlavor", "val", "setFlavorsForNative", "val", "UnsupportedFlavorException", "val", "getHumanPresentableName", "val", "isMimeTypeEqual", "val", "val", "val", "val", "true"),
            keywords("val a0: ClipboardManager = x; val a1: ClipData = x; val a2: ClipDescription = x; val a3: Clipboard = x; val a4: ClipEntry = x; val a5: LocalClipboardManager = x; val a6: LocalClipboard = x; val a7: OnClipboardChangedListener = x; val a8: Transferable = x; val a9: DataFlavor = x; val a10: StringSelection = x; val a11: ClipboardOwner = x; val a12: DragEvent = x; val a13: DragShadowBuilder = x; val a14: OnDragListener = x; val a15: CLIPBOARD_SERVICE = x; val a16: getPrimaryClip = x; val a17: setPrimaryClip = x; val a18: getPrimaryClipDescription = x; val a19: hasPrimaryClip = x; val a20: addPrimaryClipChangedListener = x; val a21: removePrimaryClipChangedListener = x; val a22: OnPrimaryClipChangedListener = x; val a23: onPrimaryClipChanged = x; val a24: clearPrimaryClip = x; val a25: newPlainText = x; val a26: newHtmlText = x; val a27: newRawUri = x; val a28: newUri = x; val a29: newIntent = x; val a30: getItemAt = x; val a31: getItemCount = x; val a32: addItem = x; val a33: coerceToText = x; val a34: coerceToHtmlText = x; val a35: getHtmlText = x; val a36: MIMETYPE_TEXT_PLAIN = x; val a37: MIMETYPE_TEXT_HTML = x; val a38: MIMETYPE_TEXT_INTENT = x; val a39: MIMETYPE_TEXT_URILIST = x; val a40: hasMimeType = x; val a41: getMimeType = x; val a42: getMimeTypeCount = x; val a43: filterMimeTypes = x; val a44: compareMimeTypes = x; val a45: EXTRA_IS_SENSITIVE = x; val a46: isStyledText = x; val a47: ClipMetadata = x; val a48: clipMetadata = x; val a49: toClipEntry = x; val a50: getClipEntry = x; val a51: setClipEntry = x; val a52: getSystemClipboard = x; val a53: lostOwnership = x; val a54: getTransferData = x; val a55: stringFlavor = x; val a56: imageFlavor = x; val a57: javaFileListFlavor = x; val a58: selectionHtmlFlavor = x; val a59: fragmentHtmlFlavor = x; val a60: allHtmlFlavor = x; val a61: plainTextFlavor = x; val a62: FlavorListener = x; val a63: FlavorEvent = x; val a64: addFlavorListener = x; val a65: removeFlavorListener = x; val a66: getAvailableDataFlavors = x; val a67: isDataFlavorSupported = x; val a68: getTransferDataFlavors = x; val a69: setContents = x; val a70: SystemFlavorMap = x; val a71: FlavorMap = x; val a72: getNativesForFlavor = x; val a73: getFlavorsForNative = x; val a74: addUnencodedNativeForFlavor = x; val a75: addFlavorForUnencodedNative = x; val a76: setNativesForFlavor = x; val a77: setFlavorsForNative = x; val a78: UnsupportedFlavorException = x; val a79: getHumanPresentableName = x; val a80: isMimeTypeEqual = x; val a81: clipboardManager = x; val a82: android = x; val a83: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ClipboardManager = x; val a1: ClipData = x; val a2: ClipDescription = x; val a3: Clipboard = x; val a4: ClipEntry = x; val a5: LocalClipboardManager = x; val a6: LocalClipboard = x; val a7: OnClipboardChangedListener = x; val a8: Transferable = x; val a9: DataFlavor = x; val a10: StringSelection = x; val a11: ClipboardOwner = x; val a12: DragEvent = x; val a13: DragShadowBuilder = x; val a14: OnDragListener = x; val a15: CLIPBOARD_SERVICE = x; val a16: getPrimaryClip = x; val a17: setPrimaryClip = x; val a18: getPrimaryClipDescription = x; val a19: hasPrimaryClip = x; val a20: addPrimaryClipChangedListener = x; val a21: removePrimaryClipChangedListener = x; val a22: OnPrimaryClipChangedListener = x; val a23: onPrimaryClipChanged = x; val a24: clearPrimaryClip = x; val a25: newPlainText = x; val a26: newHtmlText = x; val a27: newRawUri = x; val a28: newUri = x; val a29: newIntent = x; val a30: getItemAt = x; val a31: getItemCount = x; val a32: addItem = x; val a33: coerceToText = x; val a34: coerceToHtmlText = x; val a35: getHtmlText = x; val a36: MIMETYPE_TEXT_PLAIN = x; val a37: MIMETYPE_TEXT_HTML = x; val a38: MIMETYPE_TEXT_INTENT = x; val a39: MIMETYPE_TEXT_URILIST = x; val a40: hasMimeType = x; val a41: getMimeType = x; val a42: getMimeTypeCount = x; val a43: filterMimeTypes = x; val a44: compareMimeTypes = x; val a45: EXTRA_IS_SENSITIVE = x; val a46: isStyledText = x; val a47: ClipMetadata = x; val a48: clipMetadata = x; val a49: toClipEntry = x; val a50: getClipEntry = x; val a51: setClipEntry = x; val a52: getSystemClipboard = x; val a53: lostOwnership = x; val a54: getTransferData = x; val a55: stringFlavor = x; val a56: imageFlavor = x; val a57: javaFileListFlavor = x; val a58: selectionHtmlFlavor = x; val a59: fragmentHtmlFlavor = x; val a60: allHtmlFlavor = x; val a61: plainTextFlavor = x; val a62: FlavorListener = x; val a63: FlavorEvent = x; val a64: addFlavorListener = x; val a65: removeFlavorListener = x; val a66: getAvailableDataFlavors = x; val a67: isDataFlavorSupported = x; val a68: getTransferDataFlavors = x; val a69: setContents = x; val a70: SystemFlavorMap = x; val a71: FlavorMap = x; val a72: getNativesForFlavor = x; val a73: getFlavorsForNative = x; val a74: addUnencodedNativeForFlavor = x; val a75: addFlavorForUnencodedNative = x; val a76: setNativesForFlavor = x; val a77: setFlavorsForNative = x; val a78: UnsupportedFlavorException = x; val a79: getHumanPresentableName = x; val a80: isMimeTypeEqual = x; val a81: clipboardManager = x; val a82: android = x; val a83: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "getDescription", "val", "getText", "val", "val", "PersistableBundle", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: getUri = x; val a1: getIntent = x; val a2: getLabel = x; val a3: getExtras = x; val a4: setExtras = x; val a5: setText = x; val a6: clipData = x; val a7: primaryClip = x; val a8: primaryClipDescription = x; val a9: getPrimaryType = x; val a10: getSubType = x; val a11: clipboard = x; val a12: clip = x; val a13: paste = x; val a14: copy = x; val a15: cut = x; val a16: mimeType = x; val a17: label = x; val a18: text = x; val a19: uri = x; val a20: intent = x; val a21: android = x; val a22: androidx = x; val a23: content = x; val a24: datatransfer = x; val a25: awt = x; val a26: getContents = x; val a27: getDescription = x; val a28: getText = x; val a29: hasText = x; val a30: PersistableBundle = x; val a31: CREATOR = x; val a32: Item = x; val a33: ClipboardManagerCompat = x; val a34: NativeClipboard = x; val a35: ClipboardEntry = x; val a36: Pasteboard = x; val a37: getGeneralPasteboard = x; val a38: clearContents = x; val a39: flushClipboard = x; val a40: getName = x; val a41: isDataFlavorAvailable = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: getUri = x; val a1: getIntent = x; val a2: getLabel = x; val a3: getExtras = x; val a4: setExtras = x; val a5: setText = x; val a6: clipData = x; val a7: primaryClip = x; val a8: primaryClipDescription = x; val a9: getPrimaryType = x; val a10: getSubType = x; val a11: clipboard = x; val a12: clip = x; val a13: paste = x; val a14: copy = x; val a15: cut = x; val a16: mimeType = x; val a17: label = x; val a18: text = x; val a19: uri = x; val a20: intent = x; val a21: android = x; val a22: androidx = x; val a23: content = x; val a24: datatransfer = x; val a25: awt = x; val a26: getContents = x; val a27: getDescription = x; val a28: getText = x; val a29: hasText = x; val a30: PersistableBundle = x; val a31: CREATOR = x; val a32: Item = x; val a33: ClipboardManagerCompat = x; val a34: NativeClipboard = x; val a35: ClipboardEntry = x; val a36: Pasteboard = x; val a37: getGeneralPasteboard = x; val a38: clearContents = x; val a39: flushClipboard = x; val a40: getName = x; val a41: isDataFlavorAvailable = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("ClipboardManager", "null", "ClipData", "null", "ClipDescription", "null", "Clipboard", "null", "null", "null", "null", "OnClipboardChangedListener", "null", "Transferable", "null", "DataFlavor", "null", "StringSelection", "null", "ClipboardOwner", "null", "DragEvent", "null", "DragShadowBuilder", "null", "OnDragListener", "null", "CLIPBOARD_SERVICE", "null", "getPrimaryClip", "null", "setPrimaryClip", "null", "getPrimaryClipDescription", "null", "hasPrimaryClip", "null", "addPrimaryClipChangedListener", "null", "removePrimaryClipChangedListener", "null", "OnPrimaryClipChangedListener", "null", "onPrimaryClipChanged", "null", "clearPrimaryClip", "null", "newPlainText", "null", "newHtmlText", "null", "newRawUri", "null", "newUri", "null", "newIntent", "null", "getItemAt", "null", "getItemCount", "null", "addItem", "null", "coerceToText", "null", "coerceToHtmlText", "null", "getHtmlText", "null", "MIMETYPE_TEXT_PLAIN", "null", "MIMETYPE_TEXT_HTML", "null", "MIMETYPE_TEXT_INTENT", "null", "MIMETYPE_TEXT_URILIST", "null", "hasMimeType", "null", "getMimeType", "null", "getMimeTypeCount", "null", "filterMimeTypes", "null", "compareMimeTypes", "null", "EXTRA_IS_SENSITIVE", "null", "isStyledText", "null", "ClipMetadata", "null", "clipMetadata", "null", "toClipEntry", "null", "getClipEntry", "null", "setClipEntry", "null", "getSystemClipboard", "null", "lostOwnership", "null", "getTransferData", "null", "stringFlavor", "null", "imageFlavor", "null", "javaFileListFlavor", "null", "selectionHtmlFlavor", "null", "fragmentHtmlFlavor", "null", "allHtmlFlavor", "null", "plainTextFlavor", "null", "FlavorListener", "null", "FlavorEvent", "null", "addFlavorListener", "null", "removeFlavorListener", "null", "getAvailableDataFlavors", "null", "isDataFlavorSupported", "null", "getTransferDataFlavors", "null", "setContents", "null", "SystemFlavorMap", "null", "FlavorMap", "null", "getNativesForFlavor", "null", "getFlavorsForNative", "null", "addUnencodedNativeForFlavor", "null", "addFlavorForUnencodedNative", "null", "setNativesForFlavor", "null", "setFlavorsForNative", "null", "UnsupportedFlavorException", "null", "getHumanPresentableName", "null", "isMimeTypeEqual", "null", "null", "null", "null", "boolean", "true"),
            keywords("ClipboardManager a0 = null; ClipData a1 = null; ClipDescription a2 = null; Clipboard a3 = null; ClipEntry a4 = null; LocalClipboardManager a5 = null; LocalClipboard a6 = null; OnClipboardChangedListener a7 = null; Transferable a8 = null; DataFlavor a9 = null; StringSelection a10 = null; ClipboardOwner a11 = null; DragEvent a12 = null; DragShadowBuilder a13 = null; OnDragListener a14 = null; CLIPBOARD_SERVICE a15 = null; getPrimaryClip a16 = null; setPrimaryClip a17 = null; getPrimaryClipDescription a18 = null; hasPrimaryClip a19 = null; addPrimaryClipChangedListener a20 = null; removePrimaryClipChangedListener a21 = null; OnPrimaryClipChangedListener a22 = null; onPrimaryClipChanged a23 = null; clearPrimaryClip a24 = null; newPlainText a25 = null; newHtmlText a26 = null; newRawUri a27 = null; newUri a28 = null; newIntent a29 = null; getItemAt a30 = null; getItemCount a31 = null; addItem a32 = null; coerceToText a33 = null; coerceToHtmlText a34 = null; getHtmlText a35 = null; MIMETYPE_TEXT_PLAIN a36 = null; MIMETYPE_TEXT_HTML a37 = null; MIMETYPE_TEXT_INTENT a38 = null; MIMETYPE_TEXT_URILIST a39 = null; hasMimeType a40 = null; getMimeType a41 = null; getMimeTypeCount a42 = null; filterMimeTypes a43 = null; compareMimeTypes a44 = null; EXTRA_IS_SENSITIVE a45 = null; isStyledText a46 = null; ClipMetadata a47 = null; clipMetadata a48 = null; toClipEntry a49 = null; getClipEntry a50 = null; setClipEntry a51 = null; getSystemClipboard a52 = null; lostOwnership a53 = null; getTransferData a54 = null; stringFlavor a55 = null; imageFlavor a56 = null; javaFileListFlavor a57 = null; selectionHtmlFlavor a58 = null; fragmentHtmlFlavor a59 = null; allHtmlFlavor a60 = null; plainTextFlavor a61 = null; FlavorListener a62 = null; FlavorEvent a63 = null; addFlavorListener a64 = null; removeFlavorListener a65 = null; getAvailableDataFlavors a66 = null; isDataFlavorSupported a67 = null; getTransferDataFlavors a68 = null; setContents a69 = null; SystemFlavorMap a70 = null; FlavorMap a71 = null; getNativesForFlavor a72 = null; getFlavorsForNative a73 = null; addUnencodedNativeForFlavor a74 = null; addFlavorForUnencodedNative a75 = null; setNativesForFlavor a76 = null; setFlavorsForNative a77 = null; UnsupportedFlavorException a78 = null; getHumanPresentableName a79 = null; isMimeTypeEqual a80 = null; clipboardManager a81 = null; android a82 = null; androidx a83 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("ClipboardManager a0 = null; ClipData a1 = null; ClipDescription a2 = null; Clipboard a3 = null; ClipEntry a4 = null; LocalClipboardManager a5 = null; LocalClipboard a6 = null; OnClipboardChangedListener a7 = null; Transferable a8 = null; DataFlavor a9 = null; StringSelection a10 = null; ClipboardOwner a11 = null; DragEvent a12 = null; DragShadowBuilder a13 = null; OnDragListener a14 = null; CLIPBOARD_SERVICE a15 = null; getPrimaryClip a16 = null; setPrimaryClip a17 = null; getPrimaryClipDescription a18 = null; hasPrimaryClip a19 = null; addPrimaryClipChangedListener a20 = null; removePrimaryClipChangedListener a21 = null; OnPrimaryClipChangedListener a22 = null; onPrimaryClipChanged a23 = null; clearPrimaryClip a24 = null; newPlainText a25 = null; newHtmlText a26 = null; newRawUri a27 = null; newUri a28 = null; newIntent a29 = null; getItemAt a30 = null; getItemCount a31 = null; addItem a32 = null; coerceToText a33 = null; coerceToHtmlText a34 = null; getHtmlText a35 = null; MIMETYPE_TEXT_PLAIN a36 = null; MIMETYPE_TEXT_HTML a37 = null; MIMETYPE_TEXT_INTENT a38 = null; MIMETYPE_TEXT_URILIST a39 = null; hasMimeType a40 = null; getMimeType a41 = null; getMimeTypeCount a42 = null; filterMimeTypes a43 = null; compareMimeTypes a44 = null; EXTRA_IS_SENSITIVE a45 = null; isStyledText a46 = null; ClipMetadata a47 = null; clipMetadata a48 = null; toClipEntry a49 = null; getClipEntry a50 = null; setClipEntry a51 = null; getSystemClipboard a52 = null; lostOwnership a53 = null; getTransferData a54 = null; stringFlavor a55 = null; imageFlavor a56 = null; javaFileListFlavor a57 = null; selectionHtmlFlavor a58 = null; fragmentHtmlFlavor a59 = null; allHtmlFlavor a60 = null; plainTextFlavor a61 = null; FlavorListener a62 = null; FlavorEvent a63 = null; addFlavorListener a64 = null; removeFlavorListener a65 = null; getAvailableDataFlavors a66 = null; isDataFlavorSupported a67 = null; getTransferDataFlavors a68 = null; setContents a69 = null; SystemFlavorMap a70 = null; FlavorMap a71 = null; getNativesForFlavor a72 = null; getFlavorsForNative a73 = null; addUnencodedNativeForFlavor a74 = null; addFlavorForUnencodedNative a75 = null; setNativesForFlavor a76 = null; setFlavorsForNative a77 = null; UnsupportedFlavorException a78 = null; getHumanPresentableName a79 = null; isMimeTypeEqual a80 = null; clipboardManager a81 = null; android a82 = null; androidx a83 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "getDescription", "null", "getText", "null", "null", "PersistableBundle", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("getUri a0 = null; getIntent a1 = null; getLabel a2 = null; getExtras a3 = null; setExtras a4 = null; setText a5 = null; clipData a6 = null; primaryClip a7 = null; primaryClipDescription a8 = null; getPrimaryType a9 = null; getSubType a10 = null; clipboard a11 = null; clip a12 = null; paste a13 = null; copy a14 = null; cut a15 = null; mimeType a16 = null; label a17 = null; text a18 = null; uri a19 = null; intent a20 = null; android a21 = null; androidx a22 = null; content a23 = null; datatransfer a24 = null; awt a25 = null; getContents a26 = null; getDescription a27 = null; getText a28 = null; hasText a29 = null; PersistableBundle a30 = null; CREATOR a31 = null; Item a32 = null; ClipboardManagerCompat a33 = null; NativeClipboard a34 = null; ClipboardEntry a35 = null; Pasteboard a36 = null; getGeneralPasteboard a37 = null; clearContents a38 = null; flushClipboard a39 = null; getName a40 = null; isDataFlavorAvailable a41 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("getUri a0 = null; getIntent a1 = null; getLabel a2 = null; getExtras a3 = null; setExtras a4 = null; setText a5 = null; clipData a6 = null; primaryClip a7 = null; primaryClipDescription a8 = null; getPrimaryType a9 = null; getSubType a10 = null; clipboard a11 = null; clip a12 = null; paste a13 = null; copy a14 = null; cut a15 = null; mimeType a16 = null; label a17 = null; text a18 = null; uri a19 = null; intent a20 = null; android a21 = null; androidx a22 = null; content a23 = null; datatransfer a24 = null; awt a25 = null; getContents a26 = null; getDescription a27 = null; getText a28 = null; hasText a29 = null; PersistableBundle a30 = null; CREATOR a31 = null; Item a32 = null; ClipboardManagerCompat a33 = null; NativeClipboard a34 = null; ClipboardEntry a35 = null; Pasteboard a36 = null; getGeneralPasteboard a37 = null; clearContents a38 = null; flushClipboard a39 = null; getName a40 = null; isDataFlavorAvailable a41 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "ClipboardManager", "null", "val", "ClipData", "null", "val", "ClipDescription", "null", "val", "Clipboard", "null", "val", "null", "val", "null", "val", "null", "val", "OnClipboardChangedListener", "null", "val", "Transferable", "null", "val", "DataFlavor", "null", "val", "StringSelection", "null", "val", "ClipboardOwner", "null", "val", "DragEvent", "null", "val", "DragShadowBuilder", "null", "val", "OnDragListener", "null", "val", "CLIPBOARD_SERVICE", "null", "val", "getPrimaryClip", "null", "val", "setPrimaryClip", "null", "val", "getPrimaryClipDescription", "null", "val", "hasPrimaryClip", "null", "val", "addPrimaryClipChangedListener", "null", "val", "removePrimaryClipChangedListener", "null", "val", "OnPrimaryClipChangedListener", "null", "val", "onPrimaryClipChanged", "null", "val", "clearPrimaryClip", "null", "val", "newPlainText", "null", "val", "newHtmlText", "null", "val", "newRawUri", "null", "val", "newUri", "null", "val", "newIntent", "null", "val", "getItemAt", "null", "val", "getItemCount", "null", "val", "addItem", "null", "val", "coerceToText", "null", "val", "coerceToHtmlText", "null", "val", "getHtmlText", "null", "val", "MIMETYPE_TEXT_PLAIN", "null", "val", "MIMETYPE_TEXT_HTML", "null", "val", "MIMETYPE_TEXT_INTENT", "null", "val", "MIMETYPE_TEXT_URILIST", "null", "val", "hasMimeType", "null", "val", "getMimeType", "null", "val", "getMimeTypeCount", "null", "val", "filterMimeTypes", "null", "val", "compareMimeTypes", "null", "val", "EXTRA_IS_SENSITIVE", "null", "val", "isStyledText", "null", "val", "ClipMetadata", "null", "val", "clipMetadata", "null", "val", "toClipEntry", "null", "val", "getClipEntry", "null", "val", "setClipEntry", "null", "val", "getSystemClipboard", "null", "val", "lostOwnership", "null", "val", "getTransferData", "null", "val", "stringFlavor", "null", "val", "imageFlavor", "null", "val", "javaFileListFlavor", "null", "val", "selectionHtmlFlavor", "null", "val", "fragmentHtmlFlavor", "null", "val", "allHtmlFlavor", "null", "val", "plainTextFlavor", "null", "val", "FlavorListener", "null", "val", "FlavorEvent", "null", "val", "addFlavorListener", "null", "val", "removeFlavorListener", "null", "val", "getAvailableDataFlavors", "null", "val", "isDataFlavorSupported", "null", "val", "getTransferDataFlavors", "null", "val", "setContents", "null", "val", "SystemFlavorMap", "null", "val", "FlavorMap", "null", "val", "getNativesForFlavor", "null", "val", "getFlavorsForNative", "null", "val", "addUnencodedNativeForFlavor", "null", "val", "addFlavorForUnencodedNative", "null", "val", "setNativesForFlavor", "null", "val", "setFlavorsForNative", "null", "val", "UnsupportedFlavorException", "null", "val", "getHumanPresentableName", "null", "val", "isMimeTypeEqual", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: ClipboardManager = null; val a1: ClipData = null; val a2: ClipDescription = null; val a3: Clipboard = null; val a4: ClipEntry = null; val a5: LocalClipboardManager = null; val a6: LocalClipboard = null; val a7: OnClipboardChangedListener = null; val a8: Transferable = null; val a9: DataFlavor = null; val a10: StringSelection = null; val a11: ClipboardOwner = null; val a12: DragEvent = null; val a13: DragShadowBuilder = null; val a14: OnDragListener = null; val a15: CLIPBOARD_SERVICE = null; val a16: getPrimaryClip = null; val a17: setPrimaryClip = null; val a18: getPrimaryClipDescription = null; val a19: hasPrimaryClip = null; val a20: addPrimaryClipChangedListener = null; val a21: removePrimaryClipChangedListener = null; val a22: OnPrimaryClipChangedListener = null; val a23: onPrimaryClipChanged = null; val a24: clearPrimaryClip = null; val a25: newPlainText = null; val a26: newHtmlText = null; val a27: newRawUri = null; val a28: newUri = null; val a29: newIntent = null; val a30: getItemAt = null; val a31: getItemCount = null; val a32: addItem = null; val a33: coerceToText = null; val a34: coerceToHtmlText = null; val a35: getHtmlText = null; val a36: MIMETYPE_TEXT_PLAIN = null; val a37: MIMETYPE_TEXT_HTML = null; val a38: MIMETYPE_TEXT_INTENT = null; val a39: MIMETYPE_TEXT_URILIST = null; val a40: hasMimeType = null; val a41: getMimeType = null; val a42: getMimeTypeCount = null; val a43: filterMimeTypes = null; val a44: compareMimeTypes = null; val a45: EXTRA_IS_SENSITIVE = null; val a46: isStyledText = null; val a47: ClipMetadata = null; val a48: clipMetadata = null; val a49: toClipEntry = null; val a50: getClipEntry = null; val a51: setClipEntry = null; val a52: getSystemClipboard = null; val a53: lostOwnership = null; val a54: getTransferData = null; val a55: stringFlavor = null; val a56: imageFlavor = null; val a57: javaFileListFlavor = null; val a58: selectionHtmlFlavor = null; val a59: fragmentHtmlFlavor = null; val a60: allHtmlFlavor = null; val a61: plainTextFlavor = null; val a62: FlavorListener = null; val a63: FlavorEvent = null; val a64: addFlavorListener = null; val a65: removeFlavorListener = null; val a66: getAvailableDataFlavors = null; val a67: isDataFlavorSupported = null; val a68: getTransferDataFlavors = null; val a69: setContents = null; val a70: SystemFlavorMap = null; val a71: FlavorMap = null; val a72: getNativesForFlavor = null; val a73: getFlavorsForNative = null; val a74: addUnencodedNativeForFlavor = null; val a75: addFlavorForUnencodedNative = null; val a76: setNativesForFlavor = null; val a77: setFlavorsForNative = null; val a78: UnsupportedFlavorException = null; val a79: getHumanPresentableName = null; val a80: isMimeTypeEqual = null; val a81: clipboardManager = null; val a82: android = null; val a83: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ClipboardManager = null; val a1: ClipData = null; val a2: ClipDescription = null; val a3: Clipboard = null; val a4: ClipEntry = null; val a5: LocalClipboardManager = null; val a6: LocalClipboard = null; val a7: OnClipboardChangedListener = null; val a8: Transferable = null; val a9: DataFlavor = null; val a10: StringSelection = null; val a11: ClipboardOwner = null; val a12: DragEvent = null; val a13: DragShadowBuilder = null; val a14: OnDragListener = null; val a15: CLIPBOARD_SERVICE = null; val a16: getPrimaryClip = null; val a17: setPrimaryClip = null; val a18: getPrimaryClipDescription = null; val a19: hasPrimaryClip = null; val a20: addPrimaryClipChangedListener = null; val a21: removePrimaryClipChangedListener = null; val a22: OnPrimaryClipChangedListener = null; val a23: onPrimaryClipChanged = null; val a24: clearPrimaryClip = null; val a25: newPlainText = null; val a26: newHtmlText = null; val a27: newRawUri = null; val a28: newUri = null; val a29: newIntent = null; val a30: getItemAt = null; val a31: getItemCount = null; val a32: addItem = null; val a33: coerceToText = null; val a34: coerceToHtmlText = null; val a35: getHtmlText = null; val a36: MIMETYPE_TEXT_PLAIN = null; val a37: MIMETYPE_TEXT_HTML = null; val a38: MIMETYPE_TEXT_INTENT = null; val a39: MIMETYPE_TEXT_URILIST = null; val a40: hasMimeType = null; val a41: getMimeType = null; val a42: getMimeTypeCount = null; val a43: filterMimeTypes = null; val a44: compareMimeTypes = null; val a45: EXTRA_IS_SENSITIVE = null; val a46: isStyledText = null; val a47: ClipMetadata = null; val a48: clipMetadata = null; val a49: toClipEntry = null; val a50: getClipEntry = null; val a51: setClipEntry = null; val a52: getSystemClipboard = null; val a53: lostOwnership = null; val a54: getTransferData = null; val a55: stringFlavor = null; val a56: imageFlavor = null; val a57: javaFileListFlavor = null; val a58: selectionHtmlFlavor = null; val a59: fragmentHtmlFlavor = null; val a60: allHtmlFlavor = null; val a61: plainTextFlavor = null; val a62: FlavorListener = null; val a63: FlavorEvent = null; val a64: addFlavorListener = null; val a65: removeFlavorListener = null; val a66: getAvailableDataFlavors = null; val a67: isDataFlavorSupported = null; val a68: getTransferDataFlavors = null; val a69: setContents = null; val a70: SystemFlavorMap = null; val a71: FlavorMap = null; val a72: getNativesForFlavor = null; val a73: getFlavorsForNative = null; val a74: addUnencodedNativeForFlavor = null; val a75: addFlavorForUnencodedNative = null; val a76: setNativesForFlavor = null; val a77: setFlavorsForNative = null; val a78: UnsupportedFlavorException = null; val a79: getHumanPresentableName = null; val a80: isMimeTypeEqual = null; val a81: clipboardManager = null; val a82: android = null; val a83: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "getDescription", "null", "val", "getText", "null", "val", "null", "val", "PersistableBundle", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: getUri = null; val a1: getIntent = null; val a2: getLabel = null; val a3: getExtras = null; val a4: setExtras = null; val a5: setText = null; val a6: clipData = null; val a7: primaryClip = null; val a8: primaryClipDescription = null; val a9: getPrimaryType = null; val a10: getSubType = null; val a11: clipboard = null; val a12: clip = null; val a13: paste = null; val a14: copy = null; val a15: cut = null; val a16: mimeType = null; val a17: label = null; val a18: text = null; val a19: uri = null; val a20: intent = null; val a21: android = null; val a22: androidx = null; val a23: content = null; val a24: datatransfer = null; val a25: awt = null; val a26: getContents = null; val a27: getDescription = null; val a28: getText = null; val a29: hasText = null; val a30: PersistableBundle = null; val a31: CREATOR = null; val a32: Item = null; val a33: ClipboardManagerCompat = null; val a34: NativeClipboard = null; val a35: ClipboardEntry = null; val a36: Pasteboard = null; val a37: getGeneralPasteboard = null; val a38: clearContents = null; val a39: flushClipboard = null; val a40: getName = null; val a41: isDataFlavorAvailable = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: getUri = null; val a1: getIntent = null; val a2: getLabel = null; val a3: getExtras = null; val a4: setExtras = null; val a5: setText = null; val a6: clipData = null; val a7: primaryClip = null; val a8: primaryClipDescription = null; val a9: getPrimaryType = null; val a10: getSubType = null; val a11: clipboard = null; val a12: clip = null; val a13: paste = null; val a14: copy = null; val a15: cut = null; val a16: mimeType = null; val a17: label = null; val a18: text = null; val a19: uri = null; val a20: intent = null; val a21: android = null; val a22: androidx = null; val a23: content = null; val a24: datatransfer = null; val a25: awt = null; val a26: getContents = null; val a27: getDescription = null; val a28: getText = null; val a29: hasText = null; val a30: PersistableBundle = null; val a31: CREATOR = null; val a32: Item = null; val a33: ClipboardManagerCompat = null; val a34: NativeClipboard = null; val a35: ClipboardEntry = null; val a36: Pasteboard = null; val a37: getGeneralPasteboard = null; val a38: clearContents = null; val a39: flushClipboard = null; val a40: getName = null; val a41: isDataFlavorAvailable = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun clipdeep445JsSwiftGroovyObjc() {
        // v0.1.445 clipdeep audit: JS setPrimaryClip stays plain and Clipboard and window dye as before, Swift UIPasteboard dyes as before, Groovy setPrimaryClip dyes, ObjC UIPasteboard dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "Clipboard", "const", "ClipboardItem", "const", "ClipboardEvent", "const", "DataTransfer", "const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = setPrimaryClip; const a1 = Clipboard; const a2 = ClipboardItem; const a3 = ClipboardEvent; const a4 = DataTransfer; const a5 = clipboardManager; const a6 = navigator; const a7 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = setPrimaryClip; const a1 = Clipboard; const a2 = ClipboardItem; const a3 = ClipboardEvent; const a4 = DataTransfer; const a5 = clipboardManager; const a6 = navigator; const a7 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "Clipboard", "const", "ClipboardItem", "const", "ClipboardEvent", "const", "DataTransfer", "const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = setPrimaryClip; const a1 = Clipboard; const a2 = ClipboardItem; const a3 = ClipboardEvent; const a4 = DataTransfer; const a5 = clipboardManager; const a6 = navigator; const a7 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = setPrimaryClip; const a1 = Clipboard; const a2 = ClipboardItem; const a3 = ClipboardEvent; const a4 = DataTransfer; const a5 = clipboardManager; const a6 = navigator; const a7 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "Clipboard", "let", "ClipboardItem", "let", "ClipboardEvent", "let", "DataTransfer", "let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: setPrimaryClip = x; let a1: Clipboard = x; let a2: ClipboardItem = x; let a3: ClipboardEvent = x; let a4: DataTransfer = x; let a5: clipboardManager = x; let a6: navigator = x; let a7: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: setPrimaryClip = x; let a1: Clipboard = x; let a2: ClipboardItem = x; let a3: ClipboardEvent = x; let a4: DataTransfer = x; let a5: clipboardManager = x; let a6: navigator = x; let a7: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "Clipboard", "let", "ClipboardItem", "let", "ClipboardEvent", "let", "DataTransfer", "let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: setPrimaryClip = x; let a1: Clipboard = x; let a2: ClipboardItem = x; let a3: ClipboardEvent = x; let a4: DataTransfer = x; let a5: clipboardManager = x; let a6: navigator = x; let a7: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: setPrimaryClip = x; let a1: Clipboard = x; let a2: ClipboardItem = x; let a3: ClipboardEvent = x; let a4: DataTransfer = x; let a5: clipboardManager = x; let a6: navigator = x; let a7: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "UIPasteboard", "var", "NSPasteboard", "var", "var", "var", "let", "true"),
            keywords("var a0: UIPasteboard = x; var a1: NSPasteboard = x; var a2: setPrimaryClip = x; var a3: foundation = x; var a4: clipboardManager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UIPasteboard = x; var a1: NSPasteboard = x; var a2: setPrimaryClip = x; var a3: foundation = x; var a4: clipboardManager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "UIPasteboard", "var", "NSPasteboard", "var", "var", "var", "let", "true"),
            keywords("var a0: UIPasteboard = x; var a1: NSPasteboard = x; var a2: setPrimaryClip = x; var a3: foundation = x; var a4: clipboardManager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UIPasteboard = x; var a1: NSPasteboard = x; var a2: setPrimaryClip = x; var a3: foundation = x; var a4: clipboardManager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("ClipboardManager", "null", "ClipData", "null", "ClipDescription", "null", "Clipboard", "null", "null", "null", "null", "OnClipboardChangedListener", "null", "Transferable", "null", "DataFlavor", "null", "StringSelection", "null", "ClipboardOwner", "null", "DragEvent", "null", "DragShadowBuilder", "null", "OnDragListener", "null", "CLIPBOARD_SERVICE", "null", "getPrimaryClip", "null", "setPrimaryClip", "null", "getPrimaryClipDescription", "null", "hasPrimaryClip", "null", "addPrimaryClipChangedListener", "null", "removePrimaryClipChangedListener", "null", "OnPrimaryClipChangedListener", "null", "onPrimaryClipChanged", "null", "clearPrimaryClip", "null", "newPlainText", "null", "newHtmlText", "null", "newRawUri", "null", "newUri", "null", "newIntent", "null", "getItemAt", "null", "getItemCount", "null", "addItem", "null", "coerceToText", "null", "coerceToHtmlText", "null", "getHtmlText", "null", "MIMETYPE_TEXT_PLAIN", "null", "MIMETYPE_TEXT_HTML", "null", "MIMETYPE_TEXT_INTENT", "null", "MIMETYPE_TEXT_URILIST", "null", "hasMimeType", "null", "getMimeType", "null", "getMimeTypeCount", "null", "filterMimeTypes", "null", "compareMimeTypes", "null", "EXTRA_IS_SENSITIVE", "null", "isStyledText", "null", "ClipMetadata", "null", "clipMetadata", "null", "toClipEntry", "null", "getClipEntry", "null", "setClipEntry", "null", "getSystemClipboard", "null", "lostOwnership", "null", "getTransferData", "null", "stringFlavor", "null", "imageFlavor", "null", "javaFileListFlavor", "null", "selectionHtmlFlavor", "null", "fragmentHtmlFlavor", "null", "allHtmlFlavor", "null", "plainTextFlavor", "null", "FlavorListener", "null", "FlavorEvent", "null", "addFlavorListener", "null", "removeFlavorListener", "null", "getAvailableDataFlavors", "null", "isDataFlavorSupported", "null", "getTransferDataFlavors", "null", "setContents", "null", "SystemFlavorMap", "null", "FlavorMap", "null", "getNativesForFlavor", "null", "getFlavorsForNative", "null", "addUnencodedNativeForFlavor", "null", "addFlavorForUnencodedNative", "null", "setNativesForFlavor", "null", "setFlavorsForNative", "null", "UnsupportedFlavorException", "null", "getHumanPresentableName", "null", "isMimeTypeEqual", "null", "null", "null", "null", "def", "true"),
            keywords("ClipboardManager a0 = null; ClipData a1 = null; ClipDescription a2 = null; Clipboard a3 = null; ClipEntry a4 = null; LocalClipboardManager a5 = null; LocalClipboard a6 = null; OnClipboardChangedListener a7 = null; Transferable a8 = null; DataFlavor a9 = null; StringSelection a10 = null; ClipboardOwner a11 = null; DragEvent a12 = null; DragShadowBuilder a13 = null; OnDragListener a14 = null; CLIPBOARD_SERVICE a15 = null; getPrimaryClip a16 = null; setPrimaryClip a17 = null; getPrimaryClipDescription a18 = null; hasPrimaryClip a19 = null; addPrimaryClipChangedListener a20 = null; removePrimaryClipChangedListener a21 = null; OnPrimaryClipChangedListener a22 = null; onPrimaryClipChanged a23 = null; clearPrimaryClip a24 = null; newPlainText a25 = null; newHtmlText a26 = null; newRawUri a27 = null; newUri a28 = null; newIntent a29 = null; getItemAt a30 = null; getItemCount a31 = null; addItem a32 = null; coerceToText a33 = null; coerceToHtmlText a34 = null; getHtmlText a35 = null; MIMETYPE_TEXT_PLAIN a36 = null; MIMETYPE_TEXT_HTML a37 = null; MIMETYPE_TEXT_INTENT a38 = null; MIMETYPE_TEXT_URILIST a39 = null; hasMimeType a40 = null; getMimeType a41 = null; getMimeTypeCount a42 = null; filterMimeTypes a43 = null; compareMimeTypes a44 = null; EXTRA_IS_SENSITIVE a45 = null; isStyledText a46 = null; ClipMetadata a47 = null; clipMetadata a48 = null; toClipEntry a49 = null; getClipEntry a50 = null; setClipEntry a51 = null; getSystemClipboard a52 = null; lostOwnership a53 = null; getTransferData a54 = null; stringFlavor a55 = null; imageFlavor a56 = null; javaFileListFlavor a57 = null; selectionHtmlFlavor a58 = null; fragmentHtmlFlavor a59 = null; allHtmlFlavor a60 = null; plainTextFlavor a61 = null; FlavorListener a62 = null; FlavorEvent a63 = null; addFlavorListener a64 = null; removeFlavorListener a65 = null; getAvailableDataFlavors a66 = null; isDataFlavorSupported a67 = null; getTransferDataFlavors a68 = null; setContents a69 = null; SystemFlavorMap a70 = null; FlavorMap a71 = null; getNativesForFlavor a72 = null; getFlavorsForNative a73 = null; addUnencodedNativeForFlavor a74 = null; addFlavorForUnencodedNative a75 = null; setNativesForFlavor a76 = null; setFlavorsForNative a77 = null; UnsupportedFlavorException a78 = null; getHumanPresentableName a79 = null; isMimeTypeEqual a80 = null; clipboardManager a81 = null; android a82 = null; androidx a83 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("ClipboardManager a0 = null; ClipData a1 = null; ClipDescription a2 = null; Clipboard a3 = null; ClipEntry a4 = null; LocalClipboardManager a5 = null; LocalClipboard a6 = null; OnClipboardChangedListener a7 = null; Transferable a8 = null; DataFlavor a9 = null; StringSelection a10 = null; ClipboardOwner a11 = null; DragEvent a12 = null; DragShadowBuilder a13 = null; OnDragListener a14 = null; CLIPBOARD_SERVICE a15 = null; getPrimaryClip a16 = null; setPrimaryClip a17 = null; getPrimaryClipDescription a18 = null; hasPrimaryClip a19 = null; addPrimaryClipChangedListener a20 = null; removePrimaryClipChangedListener a21 = null; OnPrimaryClipChangedListener a22 = null; onPrimaryClipChanged a23 = null; clearPrimaryClip a24 = null; newPlainText a25 = null; newHtmlText a26 = null; newRawUri a27 = null; newUri a28 = null; newIntent a29 = null; getItemAt a30 = null; getItemCount a31 = null; addItem a32 = null; coerceToText a33 = null; coerceToHtmlText a34 = null; getHtmlText a35 = null; MIMETYPE_TEXT_PLAIN a36 = null; MIMETYPE_TEXT_HTML a37 = null; MIMETYPE_TEXT_INTENT a38 = null; MIMETYPE_TEXT_URILIST a39 = null; hasMimeType a40 = null; getMimeType a41 = null; getMimeTypeCount a42 = null; filterMimeTypes a43 = null; compareMimeTypes a44 = null; EXTRA_IS_SENSITIVE a45 = null; isStyledText a46 = null; ClipMetadata a47 = null; clipMetadata a48 = null; toClipEntry a49 = null; getClipEntry a50 = null; setClipEntry a51 = null; getSystemClipboard a52 = null; lostOwnership a53 = null; getTransferData a54 = null; stringFlavor a55 = null; imageFlavor a56 = null; javaFileListFlavor a57 = null; selectionHtmlFlavor a58 = null; fragmentHtmlFlavor a59 = null; allHtmlFlavor a60 = null; plainTextFlavor a61 = null; FlavorListener a62 = null; FlavorEvent a63 = null; addFlavorListener a64 = null; removeFlavorListener a65 = null; getAvailableDataFlavors a66 = null; isDataFlavorSupported a67 = null; getTransferDataFlavors a68 = null; setContents a69 = null; SystemFlavorMap a70 = null; FlavorMap a71 = null; getNativesForFlavor a72 = null; getFlavorsForNative a73 = null; addUnencodedNativeForFlavor a74 = null; addFlavorForUnencodedNative a75 = null; setNativesForFlavor a76 = null; setFlavorsForNative a77 = null; UnsupportedFlavorException a78 = null; getHumanPresentableName a79 = null; isMimeTypeEqual a80 = null; clipboardManager a81 = null; android a82 = null; androidx a83 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "getDescription", "null", "getText", "null", "null", "PersistableBundle", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("getUri a0 = null; getIntent a1 = null; getLabel a2 = null; getExtras a3 = null; setExtras a4 = null; setText a5 = null; clipData a6 = null; primaryClip a7 = null; primaryClipDescription a8 = null; getPrimaryType a9 = null; getSubType a10 = null; clipboard a11 = null; clip a12 = null; paste a13 = null; copy a14 = null; cut a15 = null; mimeType a16 = null; label a17 = null; text a18 = null; uri a19 = null; intent a20 = null; android a21 = null; androidx a22 = null; content a23 = null; datatransfer a24 = null; awt a25 = null; getContents a26 = null; getDescription a27 = null; getText a28 = null; hasText a29 = null; PersistableBundle a30 = null; CREATOR a31 = null; Item a32 = null; ClipboardManagerCompat a33 = null; NativeClipboard a34 = null; ClipboardEntry a35 = null; Pasteboard a36 = null; getGeneralPasteboard a37 = null; clearContents a38 = null; flushClipboard a39 = null; getName a40 = null; isDataFlavorAvailable a41 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("getUri a0 = null; getIntent a1 = null; getLabel a2 = null; getExtras a3 = null; setExtras a4 = null; setText a5 = null; clipData a6 = null; primaryClip a7 = null; primaryClipDescription a8 = null; getPrimaryType a9 = null; getSubType a10 = null; clipboard a11 = null; clip a12 = null; paste a13 = null; copy a14 = null; cut a15 = null; mimeType a16 = null; label a17 = null; text a18 = null; uri a19 = null; intent a20 = null; android a21 = null; androidx a22 = null; content a23 = null; datatransfer a24 = null; awt a25 = null; getContents a26 = null; getDescription a27 = null; getText a28 = null; hasText a29 = null; PersistableBundle a30 = null; CREATOR a31 = null; Item a32 = null; ClipboardManagerCompat a33 = null; NativeClipboard a34 = null; ClipboardEntry a35 = null; Pasteboard a36 = null; getGeneralPasteboard a37 = null; clearContents a38 = null; flushClipboard a39 = null; getName a40 = null; isDataFlavorAvailable a41 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("UIPasteboard", "nil", "NSPasteboard", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UIPasteboard *a0 = nil; NSPasteboard *a1 = nil; setPrimaryClip *a2 = nil; foundation *a3 = nil; clipboardManager *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UIPasteboard *a0 = nil; NSPasteboard *a1 = nil; setPrimaryClip *a2 = nil; foundation *a3 = nil; clipboardManager *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("UIPasteboard", "nil", "NSPasteboard", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UIPasteboard *a0 = nil; NSPasteboard *a1 = nil; setPrimaryClip *a2 = nil; foundation *a3 = nil; clipboardManager *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UIPasteboard *a0 = nil; NSPasteboard *a1 = nil; setPrimaryClip *a2 = nil; foundation *a3 = nil; clipboardManager *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun clipdeep445DartCsHtmlPythonConfirm() {
        // v0.1.445 clipdeep audit: Dart Clipboard dyes as before and setPrimaryClip stays plain, C# Clipboard dyes as before; HTML data-clipboard dyes as before, Python setPrimaryClip stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "Clipboard", "var", "ClipboardData", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Clipboard = x; var a1: ClipboardData = x; var a2: setPrimaryClip = x; var a3: flutter = x; var a4: dart = x; var a5: clipboardManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Clipboard = x; var a1: ClipboardData = x; var a2: setPrimaryClip = x; var a3: flutter = x; var a4: dart = x; var a5: clipboardManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "Clipboard", "var", "ClipboardData", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Clipboard = x; var a1: ClipboardData = x; var a2: setPrimaryClip = x; var a3: flutter = x; var a4: dart = x; var a5: clipboardManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Clipboard = x; var a1: ClipboardData = x; var a2: setPrimaryClip = x; var a3: flutter = x; var a4: dart = x; var a5: clipboardManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("Clipboard", "null", "DataObject", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Clipboard a0 = null; DataObject a1 = null; setPrimaryClip a2 = null; windows a3 = null; system a4 = null; clipboardManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Clipboard a0 = null; DataObject a1 = null; setPrimaryClip a2 = null; windows a3 = null; system a4 = null; clipboardManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("Clipboard", "null", "DataObject", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Clipboard a0 = null; DataObject a1 = null; setPrimaryClip a2 = null; windows a3 = null; system a4 = null; clipboardManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Clipboard a0 = null; DataObject a1 = null; setPrimaryClip a2 = null; windows a3 = null; system a4 = null; clipboardManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-clipboard", "clipboard", "</div", "<script", "</script"),
            keywords("<div data-clipboard=\"secret\" clipboard=\"x\"></div><script>const a = clipboard;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-clipboard=\"secret\" clipboard=\"x\"></div><script>const a = clipboard;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-clipboard", "clipboard", "</div", "<script", "</script"),
            keywords("<div data-clipboard=\"secret\" clipboard=\"x\"></div><script>const a = clipboard;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-clipboard=\"secret\" clipboard=\"x\"></div><script>const a = clipboard;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = setPrimaryClip\nb = clipboardManager\nc = ClipboardManager\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = setPrimaryClip\nb = clipboardManager\nc = ClipboardManager\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = setPrimaryClip\nb = clipboardManager\nc = ClipboardManager\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = setPrimaryClip\nb = clipboardManager\nc = ClipboardManager\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: ClipDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: ClipDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 445\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 445\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 445\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 445\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = ClipDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ClipDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 445; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 445; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 445\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 445\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 445\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 445\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 445; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 445; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 445; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 445; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: ClipDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: ClipDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 445\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 445\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 445\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 445\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = ClipDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ClipDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 445; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 445; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 445\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 445\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 445\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 445\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 445; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 445; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 445; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 445; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("ClipDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("ClipDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("ClipDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("ClipDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
