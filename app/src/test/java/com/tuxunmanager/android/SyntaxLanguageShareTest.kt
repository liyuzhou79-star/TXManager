package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageShareTest: file share and Intent audit tests in
 * v0.1.329 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageShareTest {

    @Test
    fun share329KotlinJavaJsSwift() {
        // v0.1.329 share audit: Kotlin ShareCompat and FileProvider, Java FileProvider and IntentFilter, JS ShareData and Share, Swift UIActivityViewController and ShareLink dye; AppShare and UIKit stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "Intent", "val", "PendingIntent", "val", "ShareCompat", "val", "IntentBuilder", "val", "FileProvider", "val", "ClipData", "val", "ClipDescription", "val", "IntentFilter", "val", "IntentSender", "val", "IntentService", "val", "JobIntentService", "val", "LabeledIntent", "val", "ComponentName", "val", "Parcelable", "val", "Bundle", "val", "Uri", "val", "ChooserTarget", "val", "ChooserTargetService", "val", "DirectShare", "val", "SharingShortcut", "val", "ShortcutInfo", "val", "ShortcutManager", "val", "AuthorityEntry", "val", "MalformedMimeTypeException", "val", "PatternMatcher", "val", "SendIntentException", "val", "CanceledException", "val", "RemoteInput", "val", "FileUriExposedException", "val", "DocumentsProvider", "val", "DocumentFile", "val", "OpenableColumns", "val", "ActivityOptions", "val", "ActivityResult", "val", "ActivityResultLauncher", "val", "ActivityResultCallback", "val", "ActivityResultRegistry", "val", "ActivityResultContract", "val", "StartActivityForResult", "val", "GetContent", "val", "OpenDocument", "val", "CreateDocument", "val", "OpenMultipleDocuments", "val", "TakePicture", "val", "CaptureVideo", "val", "PickContact", "val", "RequestPermission", "val", "RequestMultiplePermissions", "val", "ShareTarget", "val", "IntentCompat", "val", "NavDeepLinkBuilder", "val", "DeepLinkBuilder", "val", "TaskStackBuilder", "val", "PendingIntentCompat", "val", "BroadcastReceiver", "val", "ContextCompat", "val", "ContentResolver", "val", "MimeTypeMap", "val", "IntentCategory", "val", "IntentAction", "val", "ShareSheet", "val", "Chooser", "val", "ShareActionProvider", "val", "MenuItemCompat", "val", "ShareMenuItem", "val", "ShareDialog", "val", "ShareContent", "val", "ShareLinkContent", "val", "SharePhotoContent", "val", "ShareVideoContent", "val", "ShareMediaContent", "val", "ShareHashtag", "val", "ShareMedia", "val", "SharePhoto", "val", "ShareVideo", "val", "ShareOpenGraphContent", "val", "ShareOpenGraphObject", "val", "ShareOpenGraphAction", "val", "ShareOpenGraphValueContainer", "val", "AppLinkData", "val", "AppInviteContent", "val", "GameRequestContent", "val", "MessageDialog", "val", "SendButton", "val", "ShareButton", "val", "LikeView", "val", "LoginButton", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: Intent = x; val a1: PendingIntent = x; val a2: ShareCompat = x; val a3: IntentBuilder = x; val a4: FileProvider = x; val a5: ClipData = x; val a6: ClipDescription = x; val a7: IntentFilter = x; val a8: IntentSender = x; val a9: IntentService = x; val a10: JobIntentService = x; val a11: LabeledIntent = x; val a12: ComponentName = x; val a13: Parcelable = x; val a14: Bundle = x; val a15: Uri = x; val a16: ChooserTarget = x; val a17: ChooserTargetService = x; val a18: DirectShare = x; val a19: SharingShortcut = x; val a20: ShortcutInfo = x; val a21: ShortcutManager = x; val a22: AuthorityEntry = x; val a23: MalformedMimeTypeException = x; val a24: PatternMatcher = x; val a25: SendIntentException = x; val a26: CanceledException = x; val a27: RemoteInput = x; val a28: FileUriExposedException = x; val a29: DocumentsProvider = x; val a30: DocumentFile = x; val a31: OpenableColumns = x; val a32: ActivityOptions = x; val a33: ActivityResult = x; val a34: ActivityResultLauncher = x; val a35: ActivityResultCallback = x; val a36: ActivityResultRegistry = x; val a37: ActivityResultContract = x; val a38: StartActivityForResult = x; val a39: GetContent = x; val a40: OpenDocument = x; val a41: CreateDocument = x; val a42: OpenMultipleDocuments = x; val a43: TakePicture = x; val a44: CaptureVideo = x; val a45: PickContact = x; val a46: RequestPermission = x; val a47: RequestMultiplePermissions = x; val a48: ShareTarget = x; val a49: IntentCompat = x; val a50: NavDeepLinkBuilder = x; val a51: DeepLinkBuilder = x; val a52: TaskStackBuilder = x; val a53: PendingIntentCompat = x; val a54: BroadcastReceiver = x; val a55: ContextCompat = x; val a56: ContentResolver = x; val a57: MimeTypeMap = x; val a58: IntentCategory = x; val a59: IntentAction = x; val a60: ShareSheet = x; val a61: Chooser = x; val a62: ShareActionProvider = x; val a63: MenuItemCompat = x; val a64: ShareMenuItem = x; val a65: ShareDialog = x; val a66: ShareContent = x; val a67: ShareLinkContent = x; val a68: SharePhotoContent = x; val a69: ShareVideoContent = x; val a70: ShareMediaContent = x; val a71: ShareHashtag = x; val a72: ShareMedia = x; val a73: SharePhoto = x; val a74: ShareVideo = x; val a75: ShareOpenGraphContent = x; val a76: ShareOpenGraphObject = x; val a77: ShareOpenGraphAction = x; val a78: ShareOpenGraphValueContainer = x; val a79: AppLinkData = x; val a80: AppInviteContent = x; val a81: GameRequestContent = x; val a82: MessageDialog = x; val a83: SendButton = x; val a84: ShareButton = x; val a85: LikeView = x; val a86: LoginButton = x; val a87: AppShare = x; val a88: android = x; val a89: androidx = x; val a90: content = x; val a91: share = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: Intent = x; val a1: PendingIntent = x; val a2: ShareCompat = x; val a3: IntentBuilder = x; val a4: FileProvider = x; val a5: ClipData = x; val a6: ClipDescription = x; val a7: IntentFilter = x; val a8: IntentSender = x; val a9: IntentService = x; val a10: JobIntentService = x; val a11: LabeledIntent = x; val a12: ComponentName = x; val a13: Parcelable = x; val a14: Bundle = x; val a15: Uri = x; val a16: ChooserTarget = x; val a17: ChooserTargetService = x; val a18: DirectShare = x; val a19: SharingShortcut = x; val a20: ShortcutInfo = x; val a21: ShortcutManager = x; val a22: AuthorityEntry = x; val a23: MalformedMimeTypeException = x; val a24: PatternMatcher = x; val a25: SendIntentException = x; val a26: CanceledException = x; val a27: RemoteInput = x; val a28: FileUriExposedException = x; val a29: DocumentsProvider = x; val a30: DocumentFile = x; val a31: OpenableColumns = x; val a32: ActivityOptions = x; val a33: ActivityResult = x; val a34: ActivityResultLauncher = x; val a35: ActivityResultCallback = x; val a36: ActivityResultRegistry = x; val a37: ActivityResultContract = x; val a38: StartActivityForResult = x; val a39: GetContent = x; val a40: OpenDocument = x; val a41: CreateDocument = x; val a42: OpenMultipleDocuments = x; val a43: TakePicture = x; val a44: CaptureVideo = x; val a45: PickContact = x; val a46: RequestPermission = x; val a47: RequestMultiplePermissions = x; val a48: ShareTarget = x; val a49: IntentCompat = x; val a50: NavDeepLinkBuilder = x; val a51: DeepLinkBuilder = x; val a52: TaskStackBuilder = x; val a53: PendingIntentCompat = x; val a54: BroadcastReceiver = x; val a55: ContextCompat = x; val a56: ContentResolver = x; val a57: MimeTypeMap = x; val a58: IntentCategory = x; val a59: IntentAction = x; val a60: ShareSheet = x; val a61: Chooser = x; val a62: ShareActionProvider = x; val a63: MenuItemCompat = x; val a64: ShareMenuItem = x; val a65: ShareDialog = x; val a66: ShareContent = x; val a67: ShareLinkContent = x; val a68: SharePhotoContent = x; val a69: ShareVideoContent = x; val a70: ShareMediaContent = x; val a71: ShareHashtag = x; val a72: ShareMedia = x; val a73: SharePhoto = x; val a74: ShareVideo = x; val a75: ShareOpenGraphContent = x; val a76: ShareOpenGraphObject = x; val a77: ShareOpenGraphAction = x; val a78: ShareOpenGraphValueContainer = x; val a79: AppLinkData = x; val a80: AppInviteContent = x; val a81: GameRequestContent = x; val a82: MessageDialog = x; val a83: SendButton = x; val a84: ShareButton = x; val a85: LikeView = x; val a86: LoginButton = x; val a87: AppShare = x; val a88: android = x; val a89: androidx = x; val a90: content = x; val a91: share = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "Intent", "val", "PendingIntent", "val", "val", "ShareCompat", "val", "true"),
            keywords("val a: Intent = f; val b: PendingIntent = s; val c: AppShare = v; val d: ShareCompat = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: Intent = f; val b: PendingIntent = s; val c: AppShare = v; val d: ShareCompat = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("Intent", "null", "PendingIntent", "null", "ShareCompat", "null", "IntentBuilder", "null", "FileProvider", "null", "ClipData", "null", "ClipDescription", "null", "IntentFilter", "null", "IntentSender", "null", "IntentService", "null", "JobIntentService", "null", "LabeledIntent", "null", "ComponentName", "null", "Parcelable", "null", "Bundle", "null", "Uri", "null", "ChooserTarget", "null", "ChooserTargetService", "null", "DirectShare", "null", "SharingShortcut", "null", "ShortcutInfo", "null", "ShortcutManager", "null", "AuthorityEntry", "null", "MalformedMimeTypeException", "null", "PatternMatcher", "null", "SendIntentException", "null", "CanceledException", "null", "RemoteInput", "null", "FileUriExposedException", "null", "DocumentsProvider", "null", "DocumentFile", "null", "OpenableColumns", "null", "ActivityOptions", "null", "ActivityResult", "null", "ActivityResultLauncher", "null", "ActivityResultCallback", "null", "ActivityResultRegistry", "null", "ActivityResultContract", "null", "StartActivityForResult", "null", "GetContent", "null", "OpenDocument", "null", "CreateDocument", "null", "OpenMultipleDocuments", "null", "TakePicture", "null", "CaptureVideo", "null", "PickContact", "null", "RequestPermission", "null", "RequestMultiplePermissions", "null", "ShareTarget", "null", "IntentCompat", "null", "NavDeepLinkBuilder", "null", "DeepLinkBuilder", "null", "TaskStackBuilder", "null", "PendingIntentCompat", "null", "BroadcastReceiver", "null", "ContextCompat", "null", "ContentResolver", "null", "MimeTypeMap", "null", "IntentCategory", "null", "IntentAction", "null", "ShareSheet", "null", "Chooser", "null", "ShareActionProvider", "null", "MenuItemCompat", "null", "ShareMenuItem", "null", "ShareDialog", "null", "ShareContent", "null", "ShareLinkContent", "null", "SharePhotoContent", "null", "ShareVideoContent", "null", "ShareMediaContent", "null", "ShareHashtag", "null", "ShareMedia", "null", "SharePhoto", "null", "ShareVideo", "null", "ShareOpenGraphContent", "null", "ShareOpenGraphObject", "null", "ShareOpenGraphAction", "null", "ShareOpenGraphValueContainer", "null", "AppLinkData", "null", "AppInviteContent", "null", "GameRequestContent", "null", "MessageDialog", "null", "SendButton", "null", "ShareButton", "null", "LikeView", "null", "LoginButton", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("Intent a0 = null; PendingIntent a1 = null; ShareCompat a2 = null; IntentBuilder a3 = null; FileProvider a4 = null; ClipData a5 = null; ClipDescription a6 = null; IntentFilter a7 = null; IntentSender a8 = null; IntentService a9 = null; JobIntentService a10 = null; LabeledIntent a11 = null; ComponentName a12 = null; Parcelable a13 = null; Bundle a14 = null; Uri a15 = null; ChooserTarget a16 = null; ChooserTargetService a17 = null; DirectShare a18 = null; SharingShortcut a19 = null; ShortcutInfo a20 = null; ShortcutManager a21 = null; AuthorityEntry a22 = null; MalformedMimeTypeException a23 = null; PatternMatcher a24 = null; SendIntentException a25 = null; CanceledException a26 = null; RemoteInput a27 = null; FileUriExposedException a28 = null; DocumentsProvider a29 = null; DocumentFile a30 = null; OpenableColumns a31 = null; ActivityOptions a32 = null; ActivityResult a33 = null; ActivityResultLauncher a34 = null; ActivityResultCallback a35 = null; ActivityResultRegistry a36 = null; ActivityResultContract a37 = null; StartActivityForResult a38 = null; GetContent a39 = null; OpenDocument a40 = null; CreateDocument a41 = null; OpenMultipleDocuments a42 = null; TakePicture a43 = null; CaptureVideo a44 = null; PickContact a45 = null; RequestPermission a46 = null; RequestMultiplePermissions a47 = null; ShareTarget a48 = null; IntentCompat a49 = null; NavDeepLinkBuilder a50 = null; DeepLinkBuilder a51 = null; TaskStackBuilder a52 = null; PendingIntentCompat a53 = null; BroadcastReceiver a54 = null; ContextCompat a55 = null; ContentResolver a56 = null; MimeTypeMap a57 = null; IntentCategory a58 = null; IntentAction a59 = null; ShareSheet a60 = null; Chooser a61 = null; ShareActionProvider a62 = null; MenuItemCompat a63 = null; ShareMenuItem a64 = null; ShareDialog a65 = null; ShareContent a66 = null; ShareLinkContent a67 = null; SharePhotoContent a68 = null; ShareVideoContent a69 = null; ShareMediaContent a70 = null; ShareHashtag a71 = null; ShareMedia a72 = null; SharePhoto a73 = null; ShareVideo a74 = null; ShareOpenGraphContent a75 = null; ShareOpenGraphObject a76 = null; ShareOpenGraphAction a77 = null; ShareOpenGraphValueContainer a78 = null; AppLinkData a79 = null; AppInviteContent a80 = null; GameRequestContent a81 = null; MessageDialog a82 = null; SendButton a83 = null; ShareButton a84 = null; LikeView a85 = null; LoginButton a86 = null; AppShare a87 = null; android a88 = null; androidx a89 = null; content a90 = null; intent a91 = null; share a92 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("Intent a0 = null; PendingIntent a1 = null; ShareCompat a2 = null; IntentBuilder a3 = null; FileProvider a4 = null; ClipData a5 = null; ClipDescription a6 = null; IntentFilter a7 = null; IntentSender a8 = null; IntentService a9 = null; JobIntentService a10 = null; LabeledIntent a11 = null; ComponentName a12 = null; Parcelable a13 = null; Bundle a14 = null; Uri a15 = null; ChooserTarget a16 = null; ChooserTargetService a17 = null; DirectShare a18 = null; SharingShortcut a19 = null; ShortcutInfo a20 = null; ShortcutManager a21 = null; AuthorityEntry a22 = null; MalformedMimeTypeException a23 = null; PatternMatcher a24 = null; SendIntentException a25 = null; CanceledException a26 = null; RemoteInput a27 = null; FileUriExposedException a28 = null; DocumentsProvider a29 = null; DocumentFile a30 = null; OpenableColumns a31 = null; ActivityOptions a32 = null; ActivityResult a33 = null; ActivityResultLauncher a34 = null; ActivityResultCallback a35 = null; ActivityResultRegistry a36 = null; ActivityResultContract a37 = null; StartActivityForResult a38 = null; GetContent a39 = null; OpenDocument a40 = null; CreateDocument a41 = null; OpenMultipleDocuments a42 = null; TakePicture a43 = null; CaptureVideo a44 = null; PickContact a45 = null; RequestPermission a46 = null; RequestMultiplePermissions a47 = null; ShareTarget a48 = null; IntentCompat a49 = null; NavDeepLinkBuilder a50 = null; DeepLinkBuilder a51 = null; TaskStackBuilder a52 = null; PendingIntentCompat a53 = null; BroadcastReceiver a54 = null; ContextCompat a55 = null; ContentResolver a56 = null; MimeTypeMap a57 = null; IntentCategory a58 = null; IntentAction a59 = null; ShareSheet a60 = null; Chooser a61 = null; ShareActionProvider a62 = null; MenuItemCompat a63 = null; ShareMenuItem a64 = null; ShareDialog a65 = null; ShareContent a66 = null; ShareLinkContent a67 = null; SharePhotoContent a68 = null; ShareVideoContent a69 = null; ShareMediaContent a70 = null; ShareHashtag a71 = null; ShareMedia a72 = null; SharePhoto a73 = null; ShareVideo a74 = null; ShareOpenGraphContent a75 = null; ShareOpenGraphObject a76 = null; ShareOpenGraphAction a77 = null; ShareOpenGraphValueContainer a78 = null; AppLinkData a79 = null; AppInviteContent a80 = null; GameRequestContent a81 = null; MessageDialog a82 = null; SendButton a83 = null; ShareButton a84 = null; LikeView a85 = null; LoginButton a86 = null; AppShare a87 = null; android a88 = null; androidx a89 = null; content a90 = null; intent a91 = null; share a92 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("Intent", "null", "FileProvider", "null", "boolean", "true"),
            keywords("Intent a = null; FileProvider b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("Intent a = null; FileProvider b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "ShareData", "const", "Share", "const", "ShareOptions", "const", "ShareContent", "const", "ShareAction", "const", "ShareTarget", "const", "WebShare", "const", "ShareEvent", "const", "ShareSheet", "const", "ShareDialog", "const", "ShareButton", "const", "ShareLink", "const", "ShareFile", "const", "ShareResult", "const", "ShareParams", "const", "ShareInfo", "const", "ShareConfig", "const", "ShareMetadata", "const", "NavigatorShare", "const", "CanShare", "const", "FileShare", "const", "ShareService", "const", "ShareModule", "const", "SharePlugin", "const", "SocialSharing", "const", "ShareExtension", "const", "ShareIntent", "const", "Intent", "const", "PendingIntent", "const", "FileProvider", "const", "ClipData", "const", "ClipboardItem", "const", "Blob", "const", "File", "const", "const", "navigator", "const", "document", "const", "const", "const", "true"),
            keywords("const a0 = ShareData; const a1 = Share; const a2 = ShareOptions; const a3 = ShareContent; const a4 = ShareAction; const a5 = ShareTarget; const a6 = WebShare; const a7 = ShareEvent; const a8 = ShareSheet; const a9 = ShareDialog; const a10 = ShareButton; const a11 = ShareLink; const a12 = ShareFile; const a13 = ShareResult; const a14 = ShareParams; const a15 = ShareInfo; const a16 = ShareConfig; const a17 = ShareMetadata; const a18 = NavigatorShare; const a19 = CanShare; const a20 = FileShare; const a21 = ShareService; const a22 = ShareModule; const a23 = SharePlugin; const a24 = SocialSharing; const a25 = ShareExtension; const a26 = ShareIntent; const a27 = Intent; const a28 = PendingIntent; const a29 = FileProvider; const a30 = ClipData; const a31 = ClipboardItem; const a32 = Blob; const a33 = File; const a34 = AppShare; const a35 = navigator; const a36 = document; const a37 = share; const a38 = canShare; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = ShareData; const a1 = Share; const a2 = ShareOptions; const a3 = ShareContent; const a4 = ShareAction; const a5 = ShareTarget; const a6 = WebShare; const a7 = ShareEvent; const a8 = ShareSheet; const a9 = ShareDialog; const a10 = ShareButton; const a11 = ShareLink; const a12 = ShareFile; const a13 = ShareResult; const a14 = ShareParams; const a15 = ShareInfo; const a16 = ShareConfig; const a17 = ShareMetadata; const a18 = NavigatorShare; const a19 = CanShare; const a20 = FileShare; const a21 = ShareService; const a22 = ShareModule; const a23 = SharePlugin; const a24 = SocialSharing; const a25 = ShareExtension; const a26 = ShareIntent; const a27 = Intent; const a28 = PendingIntent; const a29 = FileProvider; const a30 = ClipData; const a31 = ClipboardItem; const a32 = Blob; const a33 = File; const a34 = AppShare; const a35 = navigator; const a36 = document; const a37 = share; const a38 = canShare; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "ShareData", "const", "Share", "const", "navigator", "const", "true"),
            keywords("const a = ShareData; const n = Share; const e = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a = ShareData; const n = Share; const e = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "ShareData", "let", "Share", "let", "ShareOptions", "let", "ShareContent", "let", "ShareAction", "let", "ShareTarget", "let", "WebShare", "let", "ShareEvent", "let", "ShareSheet", "let", "ShareDialog", "let", "ShareButton", "let", "ShareLink", "let", "ShareFile", "let", "ShareResult", "let", "ShareParams", "let", "ShareInfo", "let", "ShareConfig", "let", "ShareMetadata", "let", "NavigatorShare", "let", "CanShare", "let", "FileShare", "let", "ShareService", "let", "ShareModule", "let", "SharePlugin", "let", "SocialSharing", "let", "ShareExtension", "let", "ShareIntent", "let", "Intent", "let", "PendingIntent", "let", "FileProvider", "let", "ClipData", "let", "ClipboardItem", "let", "Blob", "let", "File", "let", "let", "navigator", "let", "document", "let", "let", "const", "boolean", "true"),
            keywords("let a0: ShareData = x; let a1: Share = x; let a2: ShareOptions = x; let a3: ShareContent = x; let a4: ShareAction = x; let a5: ShareTarget = x; let a6: WebShare = x; let a7: ShareEvent = x; let a8: ShareSheet = x; let a9: ShareDialog = x; let a10: ShareButton = x; let a11: ShareLink = x; let a12: ShareFile = x; let a13: ShareResult = x; let a14: ShareParams = x; let a15: ShareInfo = x; let a16: ShareConfig = x; let a17: ShareMetadata = x; let a18: NavigatorShare = x; let a19: CanShare = x; let a20: FileShare = x; let a21: ShareService = x; let a22: ShareModule = x; let a23: SharePlugin = x; let a24: SocialSharing = x; let a25: ShareExtension = x; let a26: ShareIntent = x; let a27: Intent = x; let a28: PendingIntent = x; let a29: FileProvider = x; let a30: ClipData = x; let a31: ClipboardItem = x; let a32: Blob = x; let a33: File = x; let a34: AppShare = x; let a35: navigator = x; let a36: document = x; let a37: share = x; let a38: canShare = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: ShareData = x; let a1: Share = x; let a2: ShareOptions = x; let a3: ShareContent = x; let a4: ShareAction = x; let a5: ShareTarget = x; let a6: WebShare = x; let a7: ShareEvent = x; let a8: ShareSheet = x; let a9: ShareDialog = x; let a10: ShareButton = x; let a11: ShareLink = x; let a12: ShareFile = x; let a13: ShareResult = x; let a14: ShareParams = x; let a15: ShareInfo = x; let a16: ShareConfig = x; let a17: ShareMetadata = x; let a18: NavigatorShare = x; let a19: CanShare = x; let a20: FileShare = x; let a21: ShareService = x; let a22: ShareModule = x; let a23: SharePlugin = x; let a24: SocialSharing = x; let a25: ShareExtension = x; let a26: ShareIntent = x; let a27: Intent = x; let a28: PendingIntent = x; let a29: FileProvider = x; let a30: ClipData = x; let a31: ClipboardItem = x; let a32: Blob = x; let a33: File = x; let a34: AppShare = x; let a35: navigator = x; let a36: document = x; let a37: share = x; let a38: canShare = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "ShareData", "const", "true"),
            keywords("let a: ShareData = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: ShareData = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "UIActivityViewController", "var", "UIActivity", "var", "UIActivityItemProvider", "var", "UIActivityItemSource", "var", "ShareLink", "var", "Transferable", "var", "SharePreview", "var", "UIActivityType", "var", "UIPopoverPresentationController", "var", "LPLinkMetadata", "var", "LPLinkView", "var", "NSItemProvider", "var", "UIActivityItemsConfiguration", "var", "UIActivityItemsConfigurationReading", "var", "ShareSheet", "var", "UIDocumentInteractionController", "var", "UIDocumentInteractionControllerDelegate", "var", "UIPrintInteractionController", "var", "Share", "var", "ActivityView", "var", "ShareItem", "var", "ShareContent", "var", "ShareResult", "var", "ShareExtension", "var", "NSExtensionContext", "var", "NSExtensionItem", "var", "SLComposeViewController", "var", "SLComposeSheetConfigurationItem", "var", "SLRequest", "var", "Social", "var", "Sharing", "var", "ShareService", "var", "ShareConfiguration", "var", "ShareMetadata", "var", "LinkMetadata", "var", "ItemProvider", "var", "ActivityItem", "var", "ActivityType", "var", "ShareAction", "var", "ShareOptions", "var", "ShareParams", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: UIActivityViewController = x; var a1: UIActivity = x; var a2: UIActivityItemProvider = x; var a3: UIActivityItemSource = x; var a4: ShareLink = x; var a5: Transferable = x; var a6: SharePreview = x; var a7: UIActivityType = x; var a8: UIPopoverPresentationController = x; var a9: LPLinkMetadata = x; var a10: LPLinkView = x; var a11: NSItemProvider = x; var a12: UIActivityItemsConfiguration = x; var a13: UIActivityItemsConfigurationReading = x; var a14: ShareSheet = x; var a15: UIDocumentInteractionController = x; var a16: UIDocumentInteractionControllerDelegate = x; var a17: UIPrintInteractionController = x; var a18: Share = x; var a19: ActivityView = x; var a20: ShareItem = x; var a21: ShareContent = x; var a22: ShareResult = x; var a23: ShareExtension = x; var a24: NSExtensionContext = x; var a25: NSExtensionItem = x; var a26: SLComposeViewController = x; var a27: SLComposeSheetConfigurationItem = x; var a28: SLRequest = x; var a29: Social = x; var a30: Sharing = x; var a31: ShareService = x; var a32: ShareConfiguration = x; var a33: ShareMetadata = x; var a34: LinkMetadata = x; var a35: ItemProvider = x; var a36: ActivityItem = x; var a37: ActivityType = x; var a38: ShareAction = x; var a39: ShareOptions = x; var a40: ShareParams = x; var a41: AppShare = x; var a42: UIKit = x; var a43: LinkPresentation = x; var a44: SwiftUI = x; var a45: share = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UIActivityViewController = x; var a1: UIActivity = x; var a2: UIActivityItemProvider = x; var a3: UIActivityItemSource = x; var a4: ShareLink = x; var a5: Transferable = x; var a6: SharePreview = x; var a7: UIActivityType = x; var a8: UIPopoverPresentationController = x; var a9: LPLinkMetadata = x; var a10: LPLinkView = x; var a11: NSItemProvider = x; var a12: UIActivityItemsConfiguration = x; var a13: UIActivityItemsConfigurationReading = x; var a14: ShareSheet = x; var a15: UIDocumentInteractionController = x; var a16: UIDocumentInteractionControllerDelegate = x; var a17: UIPrintInteractionController = x; var a18: Share = x; var a19: ActivityView = x; var a20: ShareItem = x; var a21: ShareContent = x; var a22: ShareResult = x; var a23: ShareExtension = x; var a24: NSExtensionContext = x; var a25: NSExtensionItem = x; var a26: SLComposeViewController = x; var a27: SLComposeSheetConfigurationItem = x; var a28: SLRequest = x; var a29: Social = x; var a30: Sharing = x; var a31: ShareService = x; var a32: ShareConfiguration = x; var a33: ShareMetadata = x; var a34: LinkMetadata = x; var a35: ItemProvider = x; var a36: ActivityItem = x; var a37: ActivityType = x; var a38: ShareAction = x; var a39: ShareOptions = x; var a40: ShareParams = x; var a41: AppShare = x; var a42: UIKit = x; var a43: LinkPresentation = x; var a44: SwiftUI = x; var a45: share = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "UIActivityViewController", "var", "ShareLink", "var", "var", "UIActivity", "let", "true"),
            keywords("var a: UIActivityViewController = c; var b: ShareLink = m; var c: UIKit = k; var d: UIActivity = q; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: UIActivityViewController = c; var b: ShareLink = m; var c: UIKit = k; var d: UIActivity = q; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun share329DartScalaCsGroovy() {
        // v0.1.329 share audit: Dart SharePlus and ShareResult, Scala Intent and ShareCompat, C# Share and DataTransferManager, Groovy Intent and ShareCompat dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "Share", "var", "SharePlus", "var", "ShareResult", "var", "ShareResultStatus", "var", "ShareParams", "var", "XFile", "var", "SharedMediaFile", "var", "SharingIntent", "var", "SharePositionOrigin", "var", "ShareFile", "var", "ShareText", "var", "ShareContent", "var", "ShareOptions", "var", "ShareAction", "var", "ShareInfo", "var", "ShareConfig", "var", "ShareService", "var", "SharePlugin", "var", "ShareExtension", "var", "SocialShare", "var", "FlutterShare", "var", "ShareDialog", "var", "ShareSheet", "var", "ShareButton", "var", "ShareLink", "var", "ShareTarget", "var", "Intent", "var", "PendingIntent", "var", "FileProvider", "var", "ClipData", "var", "IntentFilter", "var", "ReceiveSharingIntent", "var", "SharedMediaType", "var", "ShareResultType", "var", "ShareStatus", "var", "ShareException", "var", "ShareError", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Share = x; var a1: SharePlus = x; var a2: ShareResult = x; var a3: ShareResultStatus = x; var a4: ShareParams = x; var a5: XFile = x; var a6: SharedMediaFile = x; var a7: SharingIntent = x; var a8: SharePositionOrigin = x; var a9: ShareFile = x; var a10: ShareText = x; var a11: ShareContent = x; var a12: ShareOptions = x; var a13: ShareAction = x; var a14: ShareInfo = x; var a15: ShareConfig = x; var a16: ShareService = x; var a17: SharePlugin = x; var a18: ShareExtension = x; var a19: SocialShare = x; var a20: FlutterShare = x; var a21: ShareDialog = x; var a22: ShareSheet = x; var a23: ShareButton = x; var a24: ShareLink = x; var a25: ShareTarget = x; var a26: Intent = x; var a27: PendingIntent = x; var a28: FileProvider = x; var a29: ClipData = x; var a30: IntentFilter = x; var a31: ReceiveSharingIntent = x; var a32: SharedMediaType = x; var a33: ShareResultType = x; var a34: ShareStatus = x; var a35: ShareException = x; var a36: ShareError = x; var a37: AppShare = x; var a38: share_plus = x; var a39: cross_file = x; var a40: share = x; var a41: sharing = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Share = x; var a1: SharePlus = x; var a2: ShareResult = x; var a3: ShareResultStatus = x; var a4: ShareParams = x; var a5: XFile = x; var a6: SharedMediaFile = x; var a7: SharingIntent = x; var a8: SharePositionOrigin = x; var a9: ShareFile = x; var a10: ShareText = x; var a11: ShareContent = x; var a12: ShareOptions = x; var a13: ShareAction = x; var a14: ShareInfo = x; var a15: ShareConfig = x; var a16: ShareService = x; var a17: SharePlugin = x; var a18: ShareExtension = x; var a19: SocialShare = x; var a20: FlutterShare = x; var a21: ShareDialog = x; var a22: ShareSheet = x; var a23: ShareButton = x; var a24: ShareLink = x; var a25: ShareTarget = x; var a26: Intent = x; var a27: PendingIntent = x; var a28: FileProvider = x; var a29: ClipData = x; var a30: IntentFilter = x; var a31: ReceiveSharingIntent = x; var a32: SharedMediaType = x; var a33: ShareResultType = x; var a34: ShareStatus = x; var a35: ShareException = x; var a36: ShareError = x; var a37: AppShare = x; var a38: share_plus = x; var a39: cross_file = x; var a40: share = x; var a41: sharing = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "SharePlus", "var", "ShareResult", "var", "var", "true"),
            keywords("var a: SharePlus = f; var b: ShareResult = c; var c: AppShare = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: SharePlus = f; var b: ShareResult = c; var c: AppShare = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "Intent", "null", "val", "PendingIntent", "null", "val", "ShareCompat", "null", "val", "IntentBuilder", "null", "val", "FileProvider", "null", "val", "ClipData", "null", "val", "ClipDescription", "null", "val", "IntentFilter", "null", "val", "IntentSender", "null", "val", "IntentService", "null", "val", "JobIntentService", "null", "val", "LabeledIntent", "null", "val", "ComponentName", "null", "val", "Parcelable", "null", "val", "Bundle", "null", "val", "Uri", "null", "val", "ChooserTarget", "null", "val", "ChooserTargetService", "null", "val", "DirectShare", "null", "val", "SharingShortcut", "null", "val", "ShortcutInfo", "null", "val", "ShortcutManager", "null", "val", "AuthorityEntry", "null", "val", "MalformedMimeTypeException", "null", "val", "PatternMatcher", "null", "val", "SendIntentException", "null", "val", "CanceledException", "null", "val", "RemoteInput", "null", "val", "FileUriExposedException", "null", "val", "DocumentsProvider", "null", "val", "DocumentFile", "null", "val", "OpenableColumns", "null", "val", "ActivityOptions", "null", "val", "ActivityResult", "null", "val", "ActivityResultLauncher", "null", "val", "ActivityResultCallback", "null", "val", "ActivityResultRegistry", "null", "val", "ActivityResultContract", "null", "val", "StartActivityForResult", "null", "val", "GetContent", "null", "val", "OpenDocument", "null", "val", "CreateDocument", "null", "val", "OpenMultipleDocuments", "null", "val", "TakePicture", "null", "val", "CaptureVideo", "null", "val", "PickContact", "null", "val", "RequestPermission", "null", "val", "RequestMultiplePermissions", "null", "val", "ShareTarget", "null", "val", "IntentCompat", "null", "val", "NavDeepLinkBuilder", "null", "val", "DeepLinkBuilder", "null", "val", "TaskStackBuilder", "null", "val", "PendingIntentCompat", "null", "val", "BroadcastReceiver", "null", "val", "ContextCompat", "null", "val", "ContentResolver", "null", "val", "MimeTypeMap", "null", "val", "IntentCategory", "null", "val", "IntentAction", "null", "val", "ShareSheet", "null", "val", "Chooser", "null", "val", "ShareActionProvider", "null", "val", "MenuItemCompat", "null", "val", "ShareMenuItem", "null", "val", "ShareDialog", "null", "val", "ShareContent", "null", "val", "ShareLinkContent", "null", "val", "SharePhotoContent", "null", "val", "ShareVideoContent", "null", "val", "ShareMediaContent", "null", "val", "ShareHashtag", "null", "val", "ShareMedia", "null", "val", "SharePhoto", "null", "val", "ShareVideo", "null", "val", "ShareOpenGraphContent", "null", "val", "ShareOpenGraphObject", "null", "val", "ShareOpenGraphAction", "null", "val", "ShareOpenGraphValueContainer", "null", "val", "AppLinkData", "null", "val", "AppInviteContent", "null", "val", "GameRequestContent", "null", "val", "MessageDialog", "null", "val", "SendButton", "null", "val", "ShareButton", "null", "val", "LikeView", "null", "val", "LoginButton", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: Intent = null; val a1: PendingIntent = null; val a2: ShareCompat = null; val a3: IntentBuilder = null; val a4: FileProvider = null; val a5: ClipData = null; val a6: ClipDescription = null; val a7: IntentFilter = null; val a8: IntentSender = null; val a9: IntentService = null; val a10: JobIntentService = null; val a11: LabeledIntent = null; val a12: ComponentName = null; val a13: Parcelable = null; val a14: Bundle = null; val a15: Uri = null; val a16: ChooserTarget = null; val a17: ChooserTargetService = null; val a18: DirectShare = null; val a19: SharingShortcut = null; val a20: ShortcutInfo = null; val a21: ShortcutManager = null; val a22: AuthorityEntry = null; val a23: MalformedMimeTypeException = null; val a24: PatternMatcher = null; val a25: SendIntentException = null; val a26: CanceledException = null; val a27: RemoteInput = null; val a28: FileUriExposedException = null; val a29: DocumentsProvider = null; val a30: DocumentFile = null; val a31: OpenableColumns = null; val a32: ActivityOptions = null; val a33: ActivityResult = null; val a34: ActivityResultLauncher = null; val a35: ActivityResultCallback = null; val a36: ActivityResultRegistry = null; val a37: ActivityResultContract = null; val a38: StartActivityForResult = null; val a39: GetContent = null; val a40: OpenDocument = null; val a41: CreateDocument = null; val a42: OpenMultipleDocuments = null; val a43: TakePicture = null; val a44: CaptureVideo = null; val a45: PickContact = null; val a46: RequestPermission = null; val a47: RequestMultiplePermissions = null; val a48: ShareTarget = null; val a49: IntentCompat = null; val a50: NavDeepLinkBuilder = null; val a51: DeepLinkBuilder = null; val a52: TaskStackBuilder = null; val a53: PendingIntentCompat = null; val a54: BroadcastReceiver = null; val a55: ContextCompat = null; val a56: ContentResolver = null; val a57: MimeTypeMap = null; val a58: IntentCategory = null; val a59: IntentAction = null; val a60: ShareSheet = null; val a61: Chooser = null; val a62: ShareActionProvider = null; val a63: MenuItemCompat = null; val a64: ShareMenuItem = null; val a65: ShareDialog = null; val a66: ShareContent = null; val a67: ShareLinkContent = null; val a68: SharePhotoContent = null; val a69: ShareVideoContent = null; val a70: ShareMediaContent = null; val a71: ShareHashtag = null; val a72: ShareMedia = null; val a73: SharePhoto = null; val a74: ShareVideo = null; val a75: ShareOpenGraphContent = null; val a76: ShareOpenGraphObject = null; val a77: ShareOpenGraphAction = null; val a78: ShareOpenGraphValueContainer = null; val a79: AppLinkData = null; val a80: AppInviteContent = null; val a81: GameRequestContent = null; val a82: MessageDialog = null; val a83: SendButton = null; val a84: ShareButton = null; val a85: LikeView = null; val a86: LoginButton = null; val a87: AppShare = null; val a88: android = null; val a89: androidx = null; val a90: content = null; val a91: share = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: Intent = null; val a1: PendingIntent = null; val a2: ShareCompat = null; val a3: IntentBuilder = null; val a4: FileProvider = null; val a5: ClipData = null; val a6: ClipDescription = null; val a7: IntentFilter = null; val a8: IntentSender = null; val a9: IntentService = null; val a10: JobIntentService = null; val a11: LabeledIntent = null; val a12: ComponentName = null; val a13: Parcelable = null; val a14: Bundle = null; val a15: Uri = null; val a16: ChooserTarget = null; val a17: ChooserTargetService = null; val a18: DirectShare = null; val a19: SharingShortcut = null; val a20: ShortcutInfo = null; val a21: ShortcutManager = null; val a22: AuthorityEntry = null; val a23: MalformedMimeTypeException = null; val a24: PatternMatcher = null; val a25: SendIntentException = null; val a26: CanceledException = null; val a27: RemoteInput = null; val a28: FileUriExposedException = null; val a29: DocumentsProvider = null; val a30: DocumentFile = null; val a31: OpenableColumns = null; val a32: ActivityOptions = null; val a33: ActivityResult = null; val a34: ActivityResultLauncher = null; val a35: ActivityResultCallback = null; val a36: ActivityResultRegistry = null; val a37: ActivityResultContract = null; val a38: StartActivityForResult = null; val a39: GetContent = null; val a40: OpenDocument = null; val a41: CreateDocument = null; val a42: OpenMultipleDocuments = null; val a43: TakePicture = null; val a44: CaptureVideo = null; val a45: PickContact = null; val a46: RequestPermission = null; val a47: RequestMultiplePermissions = null; val a48: ShareTarget = null; val a49: IntentCompat = null; val a50: NavDeepLinkBuilder = null; val a51: DeepLinkBuilder = null; val a52: TaskStackBuilder = null; val a53: PendingIntentCompat = null; val a54: BroadcastReceiver = null; val a55: ContextCompat = null; val a56: ContentResolver = null; val a57: MimeTypeMap = null; val a58: IntentCategory = null; val a59: IntentAction = null; val a60: ShareSheet = null; val a61: Chooser = null; val a62: ShareActionProvider = null; val a63: MenuItemCompat = null; val a64: ShareMenuItem = null; val a65: ShareDialog = null; val a66: ShareContent = null; val a67: ShareLinkContent = null; val a68: SharePhotoContent = null; val a69: ShareVideoContent = null; val a70: ShareMediaContent = null; val a71: ShareHashtag = null; val a72: ShareMedia = null; val a73: SharePhoto = null; val a74: ShareVideo = null; val a75: ShareOpenGraphContent = null; val a76: ShareOpenGraphObject = null; val a77: ShareOpenGraphAction = null; val a78: ShareOpenGraphValueContainer = null; val a79: AppLinkData = null; val a80: AppInviteContent = null; val a81: GameRequestContent = null; val a82: MessageDialog = null; val a83: SendButton = null; val a84: ShareButton = null; val a85: LikeView = null; val a86: LoginButton = null; val a87: AppShare = null; val a88: android = null; val a89: androidx = null; val a90: content = null; val a91: share = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "Intent", "null", "val", "PendingIntent", "null", "val", "true"),
            keywords("val a: Intent = null; val b: PendingIntent = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: Intent = null; val b: PendingIntent = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("Share", "null", "ShareFile", "null", "ShareTextRequest", "null", "ShareFileRequest", "null", "ShareMultipleFilesRequest", "null", "IShare", "null", "DataTransferManager", "null", "DataRequest", "null", "DataPackage", "null", "DataPackageView", "null", "StandardDataFormats", "null", "DataTransferOperation", "null", "DataRequestedEventArgs", "null", "ShareUIOptions", "null", "ShareCompletedEventArgs", "null", "ShareTargetSelectedEventArgs", "null", "ShareProvidersRequestedEventArgs", "null", "ShareTarget", "null", "ShareContent", "null", "ShareOptions", "null", "ShareAction", "null", "ShareResult", "null", "ShareInfo", "null", "ShareService", "null", "SharePlugin", "null", "ShareExtension", "null", "ShareDialog", "null", "ShareSheet", "null", "ShareButton", "null", "ShareLink", "null", "Intent", "null", "PendingIntent", "null", "FileProvider", "null", "ClipData", "null", "IntentFilter", "null", "DataPackagePropertySet", "null", "DataPackagePropertySetView", "null", "RandomAccessStreamReference", "null", "DataRequestedDeferral", "null", "ShareProvider", "null", "ShareProvidersRequestedDeferral", "null", "DataTransferManagerInterop", "null", "ShareContract", "null", "Sharing", "null", "ShareException", "null", "null", "null", "Windows", "null", "null", "null", "bool", "true"),
            keywords("Share a0 = null; ShareFile a1 = null; ShareTextRequest a2 = null; ShareFileRequest a3 = null; ShareMultipleFilesRequest a4 = null; IShare a5 = null; DataTransferManager a6 = null; DataRequest a7 = null; DataPackage a8 = null; DataPackageView a9 = null; StandardDataFormats a10 = null; DataTransferOperation a11 = null; DataRequestedEventArgs a12 = null; ShareUIOptions a13 = null; ShareCompletedEventArgs a14 = null; ShareTargetSelectedEventArgs a15 = null; ShareProvidersRequestedEventArgs a16 = null; ShareTarget a17 = null; ShareContent a18 = null; ShareOptions a19 = null; ShareAction a20 = null; ShareResult a21 = null; ShareInfo a22 = null; ShareService a23 = null; SharePlugin a24 = null; ShareExtension a25 = null; ShareDialog a26 = null; ShareSheet a27 = null; ShareButton a28 = null; ShareLink a29 = null; Intent a30 = null; PendingIntent a31 = null; FileProvider a32 = null; ClipData a33 = null; IntentFilter a34 = null; DataPackagePropertySet a35 = null; DataPackagePropertySetView a36 = null; RandomAccessStreamReference a37 = null; DataRequestedDeferral a38 = null; ShareProvider a39 = null; ShareProvidersRequestedDeferral a40 = null; DataTransferManagerInterop a41 = null; ShareContract a42 = null; Sharing a43 = null; ShareException a44 = null; AppShare a45 = null; Microsoft a46 = null; Windows a47 = null; Maui a48 = null; Essentials a49 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Share a0 = null; ShareFile a1 = null; ShareTextRequest a2 = null; ShareFileRequest a3 = null; ShareMultipleFilesRequest a4 = null; IShare a5 = null; DataTransferManager a6 = null; DataRequest a7 = null; DataPackage a8 = null; DataPackageView a9 = null; StandardDataFormats a10 = null; DataTransferOperation a11 = null; DataRequestedEventArgs a12 = null; ShareUIOptions a13 = null; ShareCompletedEventArgs a14 = null; ShareTargetSelectedEventArgs a15 = null; ShareProvidersRequestedEventArgs a16 = null; ShareTarget a17 = null; ShareContent a18 = null; ShareOptions a19 = null; ShareAction a20 = null; ShareResult a21 = null; ShareInfo a22 = null; ShareService a23 = null; SharePlugin a24 = null; ShareExtension a25 = null; ShareDialog a26 = null; ShareSheet a27 = null; ShareButton a28 = null; ShareLink a29 = null; Intent a30 = null; PendingIntent a31 = null; FileProvider a32 = null; ClipData a33 = null; IntentFilter a34 = null; DataPackagePropertySet a35 = null; DataPackagePropertySetView a36 = null; RandomAccessStreamReference a37 = null; DataRequestedDeferral a38 = null; ShareProvider a39 = null; ShareProvidersRequestedDeferral a40 = null; DataTransferManagerInterop a41 = null; ShareContract a42 = null; Sharing a43 = null; ShareException a44 = null; AppShare a45 = null; Microsoft a46 = null; Windows a47 = null; Maui a48 = null; Essentials a49 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("Share", "null", "DataTransferManager", "null", "bool", "true"),
            keywords("Share a = null; DataTransferManager b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Share a = null; DataTransferManager b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("Intent", "null", "PendingIntent", "null", "ShareCompat", "null", "IntentBuilder", "null", "FileProvider", "null", "ClipData", "null", "ClipDescription", "null", "IntentFilter", "null", "IntentSender", "null", "IntentService", "null", "JobIntentService", "null", "LabeledIntent", "null", "ComponentName", "null", "Parcelable", "null", "Bundle", "null", "Uri", "null", "ChooserTarget", "null", "ChooserTargetService", "null", "DirectShare", "null", "SharingShortcut", "null", "ShortcutInfo", "null", "ShortcutManager", "null", "AuthorityEntry", "null", "MalformedMimeTypeException", "null", "PatternMatcher", "null", "SendIntentException", "null", "CanceledException", "null", "RemoteInput", "null", "FileUriExposedException", "null", "DocumentsProvider", "null", "DocumentFile", "null", "OpenableColumns", "null", "ActivityOptions", "null", "ActivityResult", "null", "ActivityResultLauncher", "null", "ActivityResultCallback", "null", "ActivityResultRegistry", "null", "ActivityResultContract", "null", "StartActivityForResult", "null", "GetContent", "null", "OpenDocument", "null", "CreateDocument", "null", "OpenMultipleDocuments", "null", "TakePicture", "null", "CaptureVideo", "null", "PickContact", "null", "RequestPermission", "null", "RequestMultiplePermissions", "null", "ShareTarget", "null", "IntentCompat", "null", "NavDeepLinkBuilder", "null", "DeepLinkBuilder", "null", "TaskStackBuilder", "null", "PendingIntentCompat", "null", "BroadcastReceiver", "null", "ContextCompat", "null", "ContentResolver", "null", "MimeTypeMap", "null", "IntentCategory", "null", "IntentAction", "null", "ShareSheet", "null", "Chooser", "null", "ShareActionProvider", "null", "MenuItemCompat", "null", "ShareMenuItem", "null", "ShareDialog", "null", "ShareContent", "null", "ShareLinkContent", "null", "SharePhotoContent", "null", "ShareVideoContent", "null", "ShareMediaContent", "null", "ShareHashtag", "null", "ShareMedia", "null", "SharePhoto", "null", "ShareVideo", "null", "ShareOpenGraphContent", "null", "ShareOpenGraphObject", "null", "ShareOpenGraphAction", "null", "ShareOpenGraphValueContainer", "null", "AppLinkData", "null", "AppInviteContent", "null", "GameRequestContent", "null", "MessageDialog", "null", "SendButton", "null", "ShareButton", "null", "LikeView", "null", "LoginButton", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("Intent a0 = null; PendingIntent a1 = null; ShareCompat a2 = null; IntentBuilder a3 = null; FileProvider a4 = null; ClipData a5 = null; ClipDescription a6 = null; IntentFilter a7 = null; IntentSender a8 = null; IntentService a9 = null; JobIntentService a10 = null; LabeledIntent a11 = null; ComponentName a12 = null; Parcelable a13 = null; Bundle a14 = null; Uri a15 = null; ChooserTarget a16 = null; ChooserTargetService a17 = null; DirectShare a18 = null; SharingShortcut a19 = null; ShortcutInfo a20 = null; ShortcutManager a21 = null; AuthorityEntry a22 = null; MalformedMimeTypeException a23 = null; PatternMatcher a24 = null; SendIntentException a25 = null; CanceledException a26 = null; RemoteInput a27 = null; FileUriExposedException a28 = null; DocumentsProvider a29 = null; DocumentFile a30 = null; OpenableColumns a31 = null; ActivityOptions a32 = null; ActivityResult a33 = null; ActivityResultLauncher a34 = null; ActivityResultCallback a35 = null; ActivityResultRegistry a36 = null; ActivityResultContract a37 = null; StartActivityForResult a38 = null; GetContent a39 = null; OpenDocument a40 = null; CreateDocument a41 = null; OpenMultipleDocuments a42 = null; TakePicture a43 = null; CaptureVideo a44 = null; PickContact a45 = null; RequestPermission a46 = null; RequestMultiplePermissions a47 = null; ShareTarget a48 = null; IntentCompat a49 = null; NavDeepLinkBuilder a50 = null; DeepLinkBuilder a51 = null; TaskStackBuilder a52 = null; PendingIntentCompat a53 = null; BroadcastReceiver a54 = null; ContextCompat a55 = null; ContentResolver a56 = null; MimeTypeMap a57 = null; IntentCategory a58 = null; IntentAction a59 = null; ShareSheet a60 = null; Chooser a61 = null; ShareActionProvider a62 = null; MenuItemCompat a63 = null; ShareMenuItem a64 = null; ShareDialog a65 = null; ShareContent a66 = null; ShareLinkContent a67 = null; SharePhotoContent a68 = null; ShareVideoContent a69 = null; ShareMediaContent a70 = null; ShareHashtag a71 = null; ShareMedia a72 = null; SharePhoto a73 = null; ShareVideo a74 = null; ShareOpenGraphContent a75 = null; ShareOpenGraphObject a76 = null; ShareOpenGraphAction a77 = null; ShareOpenGraphValueContainer a78 = null; AppLinkData a79 = null; AppInviteContent a80 = null; GameRequestContent a81 = null; MessageDialog a82 = null; SendButton a83 = null; ShareButton a84 = null; LikeView a85 = null; LoginButton a86 = null; AppShare a87 = null; android a88 = null; androidx a89 = null; content a90 = null; share a91 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("Intent a0 = null; PendingIntent a1 = null; ShareCompat a2 = null; IntentBuilder a3 = null; FileProvider a4 = null; ClipData a5 = null; ClipDescription a6 = null; IntentFilter a7 = null; IntentSender a8 = null; IntentService a9 = null; JobIntentService a10 = null; LabeledIntent a11 = null; ComponentName a12 = null; Parcelable a13 = null; Bundle a14 = null; Uri a15 = null; ChooserTarget a16 = null; ChooserTargetService a17 = null; DirectShare a18 = null; SharingShortcut a19 = null; ShortcutInfo a20 = null; ShortcutManager a21 = null; AuthorityEntry a22 = null; MalformedMimeTypeException a23 = null; PatternMatcher a24 = null; SendIntentException a25 = null; CanceledException a26 = null; RemoteInput a27 = null; FileUriExposedException a28 = null; DocumentsProvider a29 = null; DocumentFile a30 = null; OpenableColumns a31 = null; ActivityOptions a32 = null; ActivityResult a33 = null; ActivityResultLauncher a34 = null; ActivityResultCallback a35 = null; ActivityResultRegistry a36 = null; ActivityResultContract a37 = null; StartActivityForResult a38 = null; GetContent a39 = null; OpenDocument a40 = null; CreateDocument a41 = null; OpenMultipleDocuments a42 = null; TakePicture a43 = null; CaptureVideo a44 = null; PickContact a45 = null; RequestPermission a46 = null; RequestMultiplePermissions a47 = null; ShareTarget a48 = null; IntentCompat a49 = null; NavDeepLinkBuilder a50 = null; DeepLinkBuilder a51 = null; TaskStackBuilder a52 = null; PendingIntentCompat a53 = null; BroadcastReceiver a54 = null; ContextCompat a55 = null; ContentResolver a56 = null; MimeTypeMap a57 = null; IntentCategory a58 = null; IntentAction a59 = null; ShareSheet a60 = null; Chooser a61 = null; ShareActionProvider a62 = null; MenuItemCompat a63 = null; ShareMenuItem a64 = null; ShareDialog a65 = null; ShareContent a66 = null; ShareLinkContent a67 = null; SharePhotoContent a68 = null; ShareVideoContent a69 = null; ShareMediaContent a70 = null; ShareHashtag a71 = null; ShareMedia a72 = null; SharePhoto a73 = null; ShareVideo a74 = null; ShareOpenGraphContent a75 = null; ShareOpenGraphObject a76 = null; ShareOpenGraphAction a77 = null; ShareOpenGraphValueContainer a78 = null; AppLinkData a79 = null; AppInviteContent a80 = null; GameRequestContent a81 = null; MessageDialog a82 = null; SendButton a83 = null; ShareButton a84 = null; LikeView a85 = null; LoginButton a86 = null; AppShare a87 = null; android a88 = null; androidx a89 = null; content a90 = null; share a91 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("Intent", "null", "PendingIntent", "null", "def", "true"),
            keywords("Intent a = null; PendingIntent b = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("Intent a = null; PendingIntent b = null; def y = true", SyntaxLanguage.GROOVY)
        )
    }

    @Test
    fun share329ObjcHtmlPythonConfirm() {
        // v0.1.329 share audit: ObjC UIActivityViewController and UIActivity dye; HTML input and type dye as before, Python Share stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("UIActivityViewController", "nil", "UIActivity", "nil", "UIActivityItemProvider", "nil", "UIActivityItemSource", "nil", "UIDocumentInteractionController", "nil", "UIDocumentInteractionControllerDelegate", "nil", "LPLinkMetadata", "nil", "LPLinkView", "nil", "NSItemProvider", "nil", "UIPopoverPresentationController", "nil", "UIPrintInteractionController", "nil", "Share", "nil", "ShareSheet", "nil", "ShareItem", "nil", "ShareContent", "nil", "ShareExtension", "nil", "NSExtensionContext", "nil", "NSExtensionItem", "nil", "SLComposeViewController", "nil", "SLComposeSheetConfigurationItem", "nil", "SLRequest", "nil", "UIActivityType", "nil", "ShareResult", "nil", "ShareAction", "nil", "ShareOptions", "nil", "ActivityView", "nil", "ItemProvider", "nil", "LinkMetadata", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UIActivityViewController *a0 = nil; UIActivity *a1 = nil; UIActivityItemProvider *a2 = nil; UIActivityItemSource *a3 = nil; UIDocumentInteractionController *a4 = nil; UIDocumentInteractionControllerDelegate *a5 = nil; LPLinkMetadata *a6 = nil; LPLinkView *a7 = nil; NSItemProvider *a8 = nil; UIPopoverPresentationController *a9 = nil; UIPrintInteractionController *a10 = nil; Share *a11 = nil; ShareSheet *a12 = nil; ShareItem *a13 = nil; ShareContent *a14 = nil; ShareExtension *a15 = nil; NSExtensionContext *a16 = nil; NSExtensionItem *a17 = nil; SLComposeViewController *a18 = nil; SLComposeSheetConfigurationItem *a19 = nil; SLRequest *a20 = nil; UIActivityType *a21 = nil; ShareResult *a22 = nil; ShareAction *a23 = nil; ShareOptions *a24 = nil; ActivityView *a25 = nil; ItemProvider *a26 = nil; LinkMetadata *a27 = nil; AppShare *a28 = nil; UIKit *a29 = nil; LinkPresentation *a30 = nil; share *a31 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UIActivityViewController *a0 = nil; UIActivity *a1 = nil; UIActivityItemProvider *a2 = nil; UIActivityItemSource *a3 = nil; UIDocumentInteractionController *a4 = nil; UIDocumentInteractionControllerDelegate *a5 = nil; LPLinkMetadata *a6 = nil; LPLinkView *a7 = nil; NSItemProvider *a8 = nil; UIPopoverPresentationController *a9 = nil; UIPrintInteractionController *a10 = nil; Share *a11 = nil; ShareSheet *a12 = nil; ShareItem *a13 = nil; ShareContent *a14 = nil; ShareExtension *a15 = nil; NSExtensionContext *a16 = nil; NSExtensionItem *a17 = nil; SLComposeViewController *a18 = nil; SLComposeSheetConfigurationItem *a19 = nil; SLRequest *a20 = nil; UIActivityType *a21 = nil; ShareResult *a22 = nil; ShareAction *a23 = nil; ShareOptions *a24 = nil; ActivityView *a25 = nil; ItemProvider *a26 = nil; LinkMetadata *a27 = nil; AppShare *a28 = nil; UIKit *a29 = nil; LinkPresentation *a30 = nil; share *a31 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("UIActivityViewController", "nil", "UIActivity", "nil", "BOOL", "YES"),
            keywords("UIActivityViewController *a = nil; UIActivity *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UIActivityViewController *a = nil; UIActivity *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("<input", "type", "<script", "</script"),
            keywords("<input type=\"file\"><script>const a = window;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"file\""),
            strings("<input type=\"file\"><script>const a = window;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<input", "type"),
            keywords("<input type=\"file\">", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"file\""),
            strings("<input type=\"file\">", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("True"),
            keywords("a = Share\nb = Intent\nc = FileProvider\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Share\nb = Intent\nc = FileProvider\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = Share\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Share\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: Share = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: Share = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 329\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 329\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 329\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 329\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = Share\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Share\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 329; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 329; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 329\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 329\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 329\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 329\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 329; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 329; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 329; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 329; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("Share true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("Share true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("Share true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("Share true", SyntaxLanguage.PLAIN)
        )
    }
}
