package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageSafDeepTest: safdeep audit tests
 * in v0.1.447 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageSafDeepTest {

    @Test
    fun safdeep447KotlinJavaScala() {
        // v0.1.447 safdeep audit: Kotlin getContentUri and createTrashRequest, Java getContentUri, Scala getContentUri, MediaStore dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "DocumentsContract", "val", "DocumentsProvider", "val", "MediaStore", "val", "OpenableColumns", "val", "ACTION_OPEN_DOCUMENT", "val", "ACTION_CREATE_DOCUMENT", "val", "ACTION_OPEN_DOCUMENT_TREE", "val", "ACTION_GET_CONTENT", "val", "CATEGORY_OPENABLE", "val", "EXTRA_INITIAL_URI", "val", "takePersistableUriPermission", "val", "releasePersistableUriPermission", "val", "getPersistedUriPermissions", "val", "isDocumentUri", "val", "getDocumentId", "val", "getTreeDocumentId", "val", "buildDocumentUri", "val", "createDocument", "val", "deleteDocument", "val", "renameDocument", "val", "DocumentFile", "val", "fromTreeUri", "val", "fromSingleUri", "val", "StorageManager", "val", "StorageVolume", "val", "MediaScannerConnection", "val", "Environment", "val", "DIRECTORY_DOWNLOADS", "val", "READ_MEDIA_IMAGES", "val", "EXTRA_LOCAL_ONLY", "val", "EXTRA_ALLOW_MULTIPLE", "val", "MediaColumns", "val", "ImageColumns", "val", "AudioColumns", "val", "VideoColumns", "val", "DownloadColumns", "val", "getContentUri", "val", "setRequireOriginal", "val", "getOriginalMediaFormatUri", "val", "createWriteRequest", "val", "createTrashRequest", "val", "createDeleteRequest", "val", "createFavoriteRequest", "val", "createPendingSession", "val", "EXTERNAL_CONTENT_URI", "val", "INTERNAL_CONTENT_URI", "val", "getVolumeNames", "val", "getExternalVolumeNames", "val", "VOLUME_EXTERNAL", "val", "VOLUME_EXTERNAL_PRIMARY", "val", "VOLUME_INTERNAL", "val", "RELATIVE_PATH", "val", "IS_PENDING", "val", "IS_TRASHED", "val", "IS_FAVORITE", "val", "DATE_TAKEN", "val", "BUCKET_ID", "val", "BUCKET_DISPLAY_NAME", "val", "MEDIA_TYPE_IMAGE", "val", "MEDIA_TYPE_VIDEO", "val", "MEDIA_TYPE_AUDIO", "val", "MIME_TYPE", "val", "DISPLAY_NAME", "val", "isExternalStorageManager", "val", "MANAGE_EXTERNAL_STORAGE", "val", "READ_EXTERNAL_STORAGE", "val", "WRITE_EXTERNAL_STORAGE", "val", "READ_MEDIA_AUDIO", "val", "COLUMN_ROOT_ID", "val", "COLUMN_DOCUMENT_ID", "val", "COLUMN_MIME_TYPES", "val", "FLAG_SUPPORTS_CREATE", "val", "FLAG_SUPPORTS_RECENTS", "val", "FLAG_SUPPORTS_SEARCH", "val", "FLAG_SUPPORTS_IS_CHILD", "val", "FLAG_SUPPORTS_EJECT", "val", "FLAG_REMOVABLE_USB", "val", "FLAG_REMOVABLE_SD", "val", "FLAG_SUPPORTS_COPY", "val", "FLAG_SUPPORTS_MOVE", "val", "FLAG_SUPPORTS_REMOVE", "val", "FLAG_SUPPORTS_DELETE", "val", "FLAG_SUPPORTS_WRITE", "val", "FLAG_SUPPORTS_RENAME", "val", "FLAG_SUPPORTS_THUMBNAIL", "val", "FLAG_VIRTUAL_DOCUMENT", "val", "FLAG_SUPPORTS_METADATA", "val", "FLAG_WEB_LINKABLE", "val", "scanFile", "val", "OnScanCompletedListener", "val", "getExternalFilesDir", "val", "getExternalCacheDir", "val", "getExternalMediaDirs", "val", "DIRECTORY_SCREENSHOTS", "val", "DocumentCallback", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: DocumentsContract = x; val a1: DocumentsProvider = x; val a2: MediaStore = x; val a3: OpenableColumns = x; val a4: ACTION_OPEN_DOCUMENT = x; val a5: ACTION_CREATE_DOCUMENT = x; val a6: ACTION_OPEN_DOCUMENT_TREE = x; val a7: ACTION_GET_CONTENT = x; val a8: CATEGORY_OPENABLE = x; val a9: EXTRA_INITIAL_URI = x; val a10: takePersistableUriPermission = x; val a11: releasePersistableUriPermission = x; val a12: getPersistedUriPermissions = x; val a13: isDocumentUri = x; val a14: getDocumentId = x; val a15: getTreeDocumentId = x; val a16: buildDocumentUri = x; val a17: createDocument = x; val a18: deleteDocument = x; val a19: renameDocument = x; val a20: DocumentFile = x; val a21: fromTreeUri = x; val a22: fromSingleUri = x; val a23: StorageManager = x; val a24: StorageVolume = x; val a25: MediaScannerConnection = x; val a26: Environment = x; val a27: DIRECTORY_DOWNLOADS = x; val a28: READ_MEDIA_IMAGES = x; val a29: EXTRA_LOCAL_ONLY = x; val a30: EXTRA_ALLOW_MULTIPLE = x; val a31: MediaColumns = x; val a32: ImageColumns = x; val a33: AudioColumns = x; val a34: VideoColumns = x; val a35: DownloadColumns = x; val a36: getContentUri = x; val a37: setRequireOriginal = x; val a38: getOriginalMediaFormatUri = x; val a39: createWriteRequest = x; val a40: createTrashRequest = x; val a41: createDeleteRequest = x; val a42: createFavoriteRequest = x; val a43: createPendingSession = x; val a44: EXTERNAL_CONTENT_URI = x; val a45: INTERNAL_CONTENT_URI = x; val a46: getVolumeNames = x; val a47: getExternalVolumeNames = x; val a48: VOLUME_EXTERNAL = x; val a49: VOLUME_EXTERNAL_PRIMARY = x; val a50: VOLUME_INTERNAL = x; val a51: RELATIVE_PATH = x; val a52: IS_PENDING = x; val a53: IS_TRASHED = x; val a54: IS_FAVORITE = x; val a55: DATE_TAKEN = x; val a56: BUCKET_ID = x; val a57: BUCKET_DISPLAY_NAME = x; val a58: MEDIA_TYPE_IMAGE = x; val a59: MEDIA_TYPE_VIDEO = x; val a60: MEDIA_TYPE_AUDIO = x; val a61: MIME_TYPE = x; val a62: DISPLAY_NAME = x; val a63: isExternalStorageManager = x; val a64: MANAGE_EXTERNAL_STORAGE = x; val a65: READ_EXTERNAL_STORAGE = x; val a66: WRITE_EXTERNAL_STORAGE = x; val a67: READ_MEDIA_AUDIO = x; val a68: COLUMN_ROOT_ID = x; val a69: COLUMN_DOCUMENT_ID = x; val a70: COLUMN_MIME_TYPES = x; val a71: FLAG_SUPPORTS_CREATE = x; val a72: FLAG_SUPPORTS_RECENTS = x; val a73: FLAG_SUPPORTS_SEARCH = x; val a74: FLAG_SUPPORTS_IS_CHILD = x; val a75: FLAG_SUPPORTS_EJECT = x; val a76: FLAG_REMOVABLE_USB = x; val a77: FLAG_REMOVABLE_SD = x; val a78: FLAG_SUPPORTS_COPY = x; val a79: FLAG_SUPPORTS_MOVE = x; val a80: FLAG_SUPPORTS_REMOVE = x; val a81: FLAG_SUPPORTS_DELETE = x; val a82: FLAG_SUPPORTS_WRITE = x; val a83: FLAG_SUPPORTS_RENAME = x; val a84: FLAG_SUPPORTS_THUMBNAIL = x; val a85: FLAG_VIRTUAL_DOCUMENT = x; val a86: FLAG_SUPPORTS_METADATA = x; val a87: FLAG_WEB_LINKABLE = x; val a88: scanFile = x; val a89: OnScanCompletedListener = x; val a90: getExternalFilesDir = x; val a91: getExternalCacheDir = x; val a92: getExternalMediaDirs = x; val a93: DIRECTORY_SCREENSHOTS = x; val a94: DocumentCallback = x; val a95: storage = x; val a96: mediaStore = x; val a97: documentFile = x; val a98: android = x; val a99: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: DocumentsContract = x; val a1: DocumentsProvider = x; val a2: MediaStore = x; val a3: OpenableColumns = x; val a4: ACTION_OPEN_DOCUMENT = x; val a5: ACTION_CREATE_DOCUMENT = x; val a6: ACTION_OPEN_DOCUMENT_TREE = x; val a7: ACTION_GET_CONTENT = x; val a8: CATEGORY_OPENABLE = x; val a9: EXTRA_INITIAL_URI = x; val a10: takePersistableUriPermission = x; val a11: releasePersistableUriPermission = x; val a12: getPersistedUriPermissions = x; val a13: isDocumentUri = x; val a14: getDocumentId = x; val a15: getTreeDocumentId = x; val a16: buildDocumentUri = x; val a17: createDocument = x; val a18: deleteDocument = x; val a19: renameDocument = x; val a20: DocumentFile = x; val a21: fromTreeUri = x; val a22: fromSingleUri = x; val a23: StorageManager = x; val a24: StorageVolume = x; val a25: MediaScannerConnection = x; val a26: Environment = x; val a27: DIRECTORY_DOWNLOADS = x; val a28: READ_MEDIA_IMAGES = x; val a29: EXTRA_LOCAL_ONLY = x; val a30: EXTRA_ALLOW_MULTIPLE = x; val a31: MediaColumns = x; val a32: ImageColumns = x; val a33: AudioColumns = x; val a34: VideoColumns = x; val a35: DownloadColumns = x; val a36: getContentUri = x; val a37: setRequireOriginal = x; val a38: getOriginalMediaFormatUri = x; val a39: createWriteRequest = x; val a40: createTrashRequest = x; val a41: createDeleteRequest = x; val a42: createFavoriteRequest = x; val a43: createPendingSession = x; val a44: EXTERNAL_CONTENT_URI = x; val a45: INTERNAL_CONTENT_URI = x; val a46: getVolumeNames = x; val a47: getExternalVolumeNames = x; val a48: VOLUME_EXTERNAL = x; val a49: VOLUME_EXTERNAL_PRIMARY = x; val a50: VOLUME_INTERNAL = x; val a51: RELATIVE_PATH = x; val a52: IS_PENDING = x; val a53: IS_TRASHED = x; val a54: IS_FAVORITE = x; val a55: DATE_TAKEN = x; val a56: BUCKET_ID = x; val a57: BUCKET_DISPLAY_NAME = x; val a58: MEDIA_TYPE_IMAGE = x; val a59: MEDIA_TYPE_VIDEO = x; val a60: MEDIA_TYPE_AUDIO = x; val a61: MIME_TYPE = x; val a62: DISPLAY_NAME = x; val a63: isExternalStorageManager = x; val a64: MANAGE_EXTERNAL_STORAGE = x; val a65: READ_EXTERNAL_STORAGE = x; val a66: WRITE_EXTERNAL_STORAGE = x; val a67: READ_MEDIA_AUDIO = x; val a68: COLUMN_ROOT_ID = x; val a69: COLUMN_DOCUMENT_ID = x; val a70: COLUMN_MIME_TYPES = x; val a71: FLAG_SUPPORTS_CREATE = x; val a72: FLAG_SUPPORTS_RECENTS = x; val a73: FLAG_SUPPORTS_SEARCH = x; val a74: FLAG_SUPPORTS_IS_CHILD = x; val a75: FLAG_SUPPORTS_EJECT = x; val a76: FLAG_REMOVABLE_USB = x; val a77: FLAG_REMOVABLE_SD = x; val a78: FLAG_SUPPORTS_COPY = x; val a79: FLAG_SUPPORTS_MOVE = x; val a80: FLAG_SUPPORTS_REMOVE = x; val a81: FLAG_SUPPORTS_DELETE = x; val a82: FLAG_SUPPORTS_WRITE = x; val a83: FLAG_SUPPORTS_RENAME = x; val a84: FLAG_SUPPORTS_THUMBNAIL = x; val a85: FLAG_VIRTUAL_DOCUMENT = x; val a86: FLAG_SUPPORTS_METADATA = x; val a87: FLAG_WEB_LINKABLE = x; val a88: scanFile = x; val a89: OnScanCompletedListener = x; val a90: getExternalFilesDir = x; val a91: getExternalCacheDir = x; val a92: getExternalMediaDirs = x; val a93: DIRECTORY_SCREENSHOTS = x; val a94: DocumentCallback = x; val a95: storage = x; val a96: mediaStore = x; val a97: documentFile = x; val a98: android = x; val a99: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: storage = x; val a1: mediaStore = x; val a2: documentFile = x; val a3: uri = x; val a4: contentResolver = x; val a5: getContentResolver = x; val a6: openInputStream = x; val a7: openOutputStream = x; val a8: query = x; val a9: insert = x; val a10: update = x; val a11: delete = x; val a12: Images = x; val a13: Audio = x; val a14: Video = x; val a15: Root = x; val a16: COLUMN_FLAGS = x; val a17: FLAG_ADVANCED = x; val a18: FLAG_EMPTY = x; val a19: FLAG_VISIBLE = x; val a20: FLAG_CHILDREN = x; val a21: SIZE = x; val a22: DATA = x; val a23: WIDTH = x; val a24: HEIGHT = x; val a25: DURATION = x; val a26: ORIENTATION = x; val a27: getUri = x; val a28: android = x; val a29: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: storage = x; val a1: mediaStore = x; val a2: documentFile = x; val a3: uri = x; val a4: contentResolver = x; val a5: getContentResolver = x; val a6: openInputStream = x; val a7: openOutputStream = x; val a8: query = x; val a9: insert = x; val a10: update = x; val a11: delete = x; val a12: Images = x; val a13: Audio = x; val a14: Video = x; val a15: Root = x; val a16: COLUMN_FLAGS = x; val a17: FLAG_ADVANCED = x; val a18: FLAG_EMPTY = x; val a19: FLAG_VISIBLE = x; val a20: FLAG_CHILDREN = x; val a21: SIZE = x; val a22: DATA = x; val a23: WIDTH = x; val a24: HEIGHT = x; val a25: DURATION = x; val a26: ORIENTATION = x; val a27: getUri = x; val a28: android = x; val a29: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("DocumentsContract", "null", "DocumentsProvider", "null", "MediaStore", "null", "OpenableColumns", "null", "ACTION_OPEN_DOCUMENT", "null", "ACTION_CREATE_DOCUMENT", "null", "ACTION_OPEN_DOCUMENT_TREE", "null", "ACTION_GET_CONTENT", "null", "CATEGORY_OPENABLE", "null", "EXTRA_INITIAL_URI", "null", "takePersistableUriPermission", "null", "releasePersistableUriPermission", "null", "getPersistedUriPermissions", "null", "isDocumentUri", "null", "getDocumentId", "null", "getTreeDocumentId", "null", "buildDocumentUri", "null", "createDocument", "null", "deleteDocument", "null", "renameDocument", "null", "DocumentFile", "null", "fromTreeUri", "null", "fromSingleUri", "null", "StorageManager", "null", "StorageVolume", "null", "MediaScannerConnection", "null", "Environment", "null", "DIRECTORY_DOWNLOADS", "null", "READ_MEDIA_IMAGES", "null", "EXTRA_LOCAL_ONLY", "null", "EXTRA_ALLOW_MULTIPLE", "null", "MediaColumns", "null", "ImageColumns", "null", "AudioColumns", "null", "VideoColumns", "null", "DownloadColumns", "null", "getContentUri", "null", "setRequireOriginal", "null", "getOriginalMediaFormatUri", "null", "createWriteRequest", "null", "createTrashRequest", "null", "createDeleteRequest", "null", "createFavoriteRequest", "null", "createPendingSession", "null", "EXTERNAL_CONTENT_URI", "null", "INTERNAL_CONTENT_URI", "null", "getVolumeNames", "null", "getExternalVolumeNames", "null", "VOLUME_EXTERNAL", "null", "VOLUME_EXTERNAL_PRIMARY", "null", "VOLUME_INTERNAL", "null", "RELATIVE_PATH", "null", "IS_PENDING", "null", "IS_TRASHED", "null", "IS_FAVORITE", "null", "DATE_TAKEN", "null", "BUCKET_ID", "null", "BUCKET_DISPLAY_NAME", "null", "MEDIA_TYPE_IMAGE", "null", "MEDIA_TYPE_VIDEO", "null", "MEDIA_TYPE_AUDIO", "null", "MIME_TYPE", "null", "DISPLAY_NAME", "null", "isExternalStorageManager", "null", "MANAGE_EXTERNAL_STORAGE", "null", "READ_EXTERNAL_STORAGE", "null", "WRITE_EXTERNAL_STORAGE", "null", "READ_MEDIA_AUDIO", "null", "COLUMN_ROOT_ID", "null", "COLUMN_DOCUMENT_ID", "null", "COLUMN_MIME_TYPES", "null", "FLAG_SUPPORTS_CREATE", "null", "FLAG_SUPPORTS_RECENTS", "null", "FLAG_SUPPORTS_SEARCH", "null", "FLAG_SUPPORTS_IS_CHILD", "null", "FLAG_SUPPORTS_EJECT", "null", "FLAG_REMOVABLE_USB", "null", "FLAG_REMOVABLE_SD", "null", "FLAG_SUPPORTS_COPY", "null", "FLAG_SUPPORTS_MOVE", "null", "FLAG_SUPPORTS_REMOVE", "null", "FLAG_SUPPORTS_DELETE", "null", "FLAG_SUPPORTS_WRITE", "null", "FLAG_SUPPORTS_RENAME", "null", "FLAG_SUPPORTS_THUMBNAIL", "null", "FLAG_VIRTUAL_DOCUMENT", "null", "FLAG_SUPPORTS_METADATA", "null", "FLAG_WEB_LINKABLE", "null", "scanFile", "null", "OnScanCompletedListener", "null", "getExternalFilesDir", "null", "getExternalCacheDir", "null", "getExternalMediaDirs", "null", "DIRECTORY_SCREENSHOTS", "null", "DocumentCallback", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("DocumentsContract a0 = null; DocumentsProvider a1 = null; MediaStore a2 = null; OpenableColumns a3 = null; ACTION_OPEN_DOCUMENT a4 = null; ACTION_CREATE_DOCUMENT a5 = null; ACTION_OPEN_DOCUMENT_TREE a6 = null; ACTION_GET_CONTENT a7 = null; CATEGORY_OPENABLE a8 = null; EXTRA_INITIAL_URI a9 = null; takePersistableUriPermission a10 = null; releasePersistableUriPermission a11 = null; getPersistedUriPermissions a12 = null; isDocumentUri a13 = null; getDocumentId a14 = null; getTreeDocumentId a15 = null; buildDocumentUri a16 = null; createDocument a17 = null; deleteDocument a18 = null; renameDocument a19 = null; DocumentFile a20 = null; fromTreeUri a21 = null; fromSingleUri a22 = null; StorageManager a23 = null; StorageVolume a24 = null; MediaScannerConnection a25 = null; Environment a26 = null; DIRECTORY_DOWNLOADS a27 = null; READ_MEDIA_IMAGES a28 = null; EXTRA_LOCAL_ONLY a29 = null; EXTRA_ALLOW_MULTIPLE a30 = null; MediaColumns a31 = null; ImageColumns a32 = null; AudioColumns a33 = null; VideoColumns a34 = null; DownloadColumns a35 = null; getContentUri a36 = null; setRequireOriginal a37 = null; getOriginalMediaFormatUri a38 = null; createWriteRequest a39 = null; createTrashRequest a40 = null; createDeleteRequest a41 = null; createFavoriteRequest a42 = null; createPendingSession a43 = null; EXTERNAL_CONTENT_URI a44 = null; INTERNAL_CONTENT_URI a45 = null; getVolumeNames a46 = null; getExternalVolumeNames a47 = null; VOLUME_EXTERNAL a48 = null; VOLUME_EXTERNAL_PRIMARY a49 = null; VOLUME_INTERNAL a50 = null; RELATIVE_PATH a51 = null; IS_PENDING a52 = null; IS_TRASHED a53 = null; IS_FAVORITE a54 = null; DATE_TAKEN a55 = null; BUCKET_ID a56 = null; BUCKET_DISPLAY_NAME a57 = null; MEDIA_TYPE_IMAGE a58 = null; MEDIA_TYPE_VIDEO a59 = null; MEDIA_TYPE_AUDIO a60 = null; MIME_TYPE a61 = null; DISPLAY_NAME a62 = null; isExternalStorageManager a63 = null; MANAGE_EXTERNAL_STORAGE a64 = null; READ_EXTERNAL_STORAGE a65 = null; WRITE_EXTERNAL_STORAGE a66 = null; READ_MEDIA_AUDIO a67 = null; COLUMN_ROOT_ID a68 = null; COLUMN_DOCUMENT_ID a69 = null; COLUMN_MIME_TYPES a70 = null; FLAG_SUPPORTS_CREATE a71 = null; FLAG_SUPPORTS_RECENTS a72 = null; FLAG_SUPPORTS_SEARCH a73 = null; FLAG_SUPPORTS_IS_CHILD a74 = null; FLAG_SUPPORTS_EJECT a75 = null; FLAG_REMOVABLE_USB a76 = null; FLAG_REMOVABLE_SD a77 = null; FLAG_SUPPORTS_COPY a78 = null; FLAG_SUPPORTS_MOVE a79 = null; FLAG_SUPPORTS_REMOVE a80 = null; FLAG_SUPPORTS_DELETE a81 = null; FLAG_SUPPORTS_WRITE a82 = null; FLAG_SUPPORTS_RENAME a83 = null; FLAG_SUPPORTS_THUMBNAIL a84 = null; FLAG_VIRTUAL_DOCUMENT a85 = null; FLAG_SUPPORTS_METADATA a86 = null; FLAG_WEB_LINKABLE a87 = null; scanFile a88 = null; OnScanCompletedListener a89 = null; getExternalFilesDir a90 = null; getExternalCacheDir a91 = null; getExternalMediaDirs a92 = null; DIRECTORY_SCREENSHOTS a93 = null; DocumentCallback a94 = null; storage a95 = null; mediaStore a96 = null; documentFile a97 = null; android a98 = null; androidx a99 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("DocumentsContract a0 = null; DocumentsProvider a1 = null; MediaStore a2 = null; OpenableColumns a3 = null; ACTION_OPEN_DOCUMENT a4 = null; ACTION_CREATE_DOCUMENT a5 = null; ACTION_OPEN_DOCUMENT_TREE a6 = null; ACTION_GET_CONTENT a7 = null; CATEGORY_OPENABLE a8 = null; EXTRA_INITIAL_URI a9 = null; takePersistableUriPermission a10 = null; releasePersistableUriPermission a11 = null; getPersistedUriPermissions a12 = null; isDocumentUri a13 = null; getDocumentId a14 = null; getTreeDocumentId a15 = null; buildDocumentUri a16 = null; createDocument a17 = null; deleteDocument a18 = null; renameDocument a19 = null; DocumentFile a20 = null; fromTreeUri a21 = null; fromSingleUri a22 = null; StorageManager a23 = null; StorageVolume a24 = null; MediaScannerConnection a25 = null; Environment a26 = null; DIRECTORY_DOWNLOADS a27 = null; READ_MEDIA_IMAGES a28 = null; EXTRA_LOCAL_ONLY a29 = null; EXTRA_ALLOW_MULTIPLE a30 = null; MediaColumns a31 = null; ImageColumns a32 = null; AudioColumns a33 = null; VideoColumns a34 = null; DownloadColumns a35 = null; getContentUri a36 = null; setRequireOriginal a37 = null; getOriginalMediaFormatUri a38 = null; createWriteRequest a39 = null; createTrashRequest a40 = null; createDeleteRequest a41 = null; createFavoriteRequest a42 = null; createPendingSession a43 = null; EXTERNAL_CONTENT_URI a44 = null; INTERNAL_CONTENT_URI a45 = null; getVolumeNames a46 = null; getExternalVolumeNames a47 = null; VOLUME_EXTERNAL a48 = null; VOLUME_EXTERNAL_PRIMARY a49 = null; VOLUME_INTERNAL a50 = null; RELATIVE_PATH a51 = null; IS_PENDING a52 = null; IS_TRASHED a53 = null; IS_FAVORITE a54 = null; DATE_TAKEN a55 = null; BUCKET_ID a56 = null; BUCKET_DISPLAY_NAME a57 = null; MEDIA_TYPE_IMAGE a58 = null; MEDIA_TYPE_VIDEO a59 = null; MEDIA_TYPE_AUDIO a60 = null; MIME_TYPE a61 = null; DISPLAY_NAME a62 = null; isExternalStorageManager a63 = null; MANAGE_EXTERNAL_STORAGE a64 = null; READ_EXTERNAL_STORAGE a65 = null; WRITE_EXTERNAL_STORAGE a66 = null; READ_MEDIA_AUDIO a67 = null; COLUMN_ROOT_ID a68 = null; COLUMN_DOCUMENT_ID a69 = null; COLUMN_MIME_TYPES a70 = null; FLAG_SUPPORTS_CREATE a71 = null; FLAG_SUPPORTS_RECENTS a72 = null; FLAG_SUPPORTS_SEARCH a73 = null; FLAG_SUPPORTS_IS_CHILD a74 = null; FLAG_SUPPORTS_EJECT a75 = null; FLAG_REMOVABLE_USB a76 = null; FLAG_REMOVABLE_SD a77 = null; FLAG_SUPPORTS_COPY a78 = null; FLAG_SUPPORTS_MOVE a79 = null; FLAG_SUPPORTS_REMOVE a80 = null; FLAG_SUPPORTS_DELETE a81 = null; FLAG_SUPPORTS_WRITE a82 = null; FLAG_SUPPORTS_RENAME a83 = null; FLAG_SUPPORTS_THUMBNAIL a84 = null; FLAG_VIRTUAL_DOCUMENT a85 = null; FLAG_SUPPORTS_METADATA a86 = null; FLAG_WEB_LINKABLE a87 = null; scanFile a88 = null; OnScanCompletedListener a89 = null; getExternalFilesDir a90 = null; getExternalCacheDir a91 = null; getExternalMediaDirs a92 = null; DIRECTORY_SCREENSHOTS a93 = null; DocumentCallback a94 = null; storage a95 = null; mediaStore a96 = null; documentFile a97 = null; android a98 = null; androidx a99 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("storage a0 = null; mediaStore a1 = null; documentFile a2 = null; uri a3 = null; contentResolver a4 = null; getContentResolver a5 = null; openInputStream a6 = null; openOutputStream a7 = null; query a8 = null; insert a9 = null; update a10 = null; delete a11 = null; Images a12 = null; Audio a13 = null; Video a14 = null; Root a15 = null; COLUMN_FLAGS a16 = null; FLAG_ADVANCED a17 = null; FLAG_EMPTY a18 = null; FLAG_VISIBLE a19 = null; FLAG_CHILDREN a20 = null; SIZE a21 = null; DATA a22 = null; WIDTH a23 = null; HEIGHT a24 = null; DURATION a25 = null; ORIENTATION a26 = null; getUri a27 = null; android a28 = null; androidx a29 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("storage a0 = null; mediaStore a1 = null; documentFile a2 = null; uri a3 = null; contentResolver a4 = null; getContentResolver a5 = null; openInputStream a6 = null; openOutputStream a7 = null; query a8 = null; insert a9 = null; update a10 = null; delete a11 = null; Images a12 = null; Audio a13 = null; Video a14 = null; Root a15 = null; COLUMN_FLAGS a16 = null; FLAG_ADVANCED a17 = null; FLAG_EMPTY a18 = null; FLAG_VISIBLE a19 = null; FLAG_CHILDREN a20 = null; SIZE a21 = null; DATA a22 = null; WIDTH a23 = null; HEIGHT a24 = null; DURATION a25 = null; ORIENTATION a26 = null; getUri a27 = null; android a28 = null; androidx a29 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "DocumentsContract", "null", "val", "DocumentsProvider", "null", "val", "MediaStore", "null", "val", "OpenableColumns", "null", "val", "ACTION_OPEN_DOCUMENT", "null", "val", "ACTION_CREATE_DOCUMENT", "null", "val", "ACTION_OPEN_DOCUMENT_TREE", "null", "val", "ACTION_GET_CONTENT", "null", "val", "CATEGORY_OPENABLE", "null", "val", "EXTRA_INITIAL_URI", "null", "val", "takePersistableUriPermission", "null", "val", "releasePersistableUriPermission", "null", "val", "getPersistedUriPermissions", "null", "val", "isDocumentUri", "null", "val", "getDocumentId", "null", "val", "getTreeDocumentId", "null", "val", "buildDocumentUri", "null", "val", "createDocument", "null", "val", "deleteDocument", "null", "val", "renameDocument", "null", "val", "DocumentFile", "null", "val", "fromTreeUri", "null", "val", "fromSingleUri", "null", "val", "StorageManager", "null", "val", "StorageVolume", "null", "val", "MediaScannerConnection", "null", "val", "Environment", "null", "val", "DIRECTORY_DOWNLOADS", "null", "val", "READ_MEDIA_IMAGES", "null", "val", "EXTRA_LOCAL_ONLY", "null", "val", "EXTRA_ALLOW_MULTIPLE", "null", "val", "MediaColumns", "null", "val", "ImageColumns", "null", "val", "AudioColumns", "null", "val", "VideoColumns", "null", "val", "DownloadColumns", "null", "val", "getContentUri", "null", "val", "setRequireOriginal", "null", "val", "getOriginalMediaFormatUri", "null", "val", "createWriteRequest", "null", "val", "createTrashRequest", "null", "val", "createDeleteRequest", "null", "val", "createFavoriteRequest", "null", "val", "createPendingSession", "null", "val", "EXTERNAL_CONTENT_URI", "null", "val", "INTERNAL_CONTENT_URI", "null", "val", "getVolumeNames", "null", "val", "getExternalVolumeNames", "null", "val", "VOLUME_EXTERNAL", "null", "val", "VOLUME_EXTERNAL_PRIMARY", "null", "val", "VOLUME_INTERNAL", "null", "val", "RELATIVE_PATH", "null", "val", "IS_PENDING", "null", "val", "IS_TRASHED", "null", "val", "IS_FAVORITE", "null", "val", "DATE_TAKEN", "null", "val", "BUCKET_ID", "null", "val", "BUCKET_DISPLAY_NAME", "null", "val", "MEDIA_TYPE_IMAGE", "null", "val", "MEDIA_TYPE_VIDEO", "null", "val", "MEDIA_TYPE_AUDIO", "null", "val", "MIME_TYPE", "null", "val", "DISPLAY_NAME", "null", "val", "isExternalStorageManager", "null", "val", "MANAGE_EXTERNAL_STORAGE", "null", "val", "READ_EXTERNAL_STORAGE", "null", "val", "WRITE_EXTERNAL_STORAGE", "null", "val", "READ_MEDIA_AUDIO", "null", "val", "COLUMN_ROOT_ID", "null", "val", "COLUMN_DOCUMENT_ID", "null", "val", "COLUMN_MIME_TYPES", "null", "val", "FLAG_SUPPORTS_CREATE", "null", "val", "FLAG_SUPPORTS_RECENTS", "null", "val", "FLAG_SUPPORTS_SEARCH", "null", "val", "FLAG_SUPPORTS_IS_CHILD", "null", "val", "FLAG_SUPPORTS_EJECT", "null", "val", "FLAG_REMOVABLE_USB", "null", "val", "FLAG_REMOVABLE_SD", "null", "val", "FLAG_SUPPORTS_COPY", "null", "val", "FLAG_SUPPORTS_MOVE", "null", "val", "FLAG_SUPPORTS_REMOVE", "null", "val", "FLAG_SUPPORTS_DELETE", "null", "val", "FLAG_SUPPORTS_WRITE", "null", "val", "FLAG_SUPPORTS_RENAME", "null", "val", "FLAG_SUPPORTS_THUMBNAIL", "null", "val", "FLAG_VIRTUAL_DOCUMENT", "null", "val", "FLAG_SUPPORTS_METADATA", "null", "val", "FLAG_WEB_LINKABLE", "null", "val", "scanFile", "null", "val", "OnScanCompletedListener", "null", "val", "getExternalFilesDir", "null", "val", "getExternalCacheDir", "null", "val", "getExternalMediaDirs", "null", "val", "DIRECTORY_SCREENSHOTS", "null", "val", "DocumentCallback", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: DocumentsContract = null; val a1: DocumentsProvider = null; val a2: MediaStore = null; val a3: OpenableColumns = null; val a4: ACTION_OPEN_DOCUMENT = null; val a5: ACTION_CREATE_DOCUMENT = null; val a6: ACTION_OPEN_DOCUMENT_TREE = null; val a7: ACTION_GET_CONTENT = null; val a8: CATEGORY_OPENABLE = null; val a9: EXTRA_INITIAL_URI = null; val a10: takePersistableUriPermission = null; val a11: releasePersistableUriPermission = null; val a12: getPersistedUriPermissions = null; val a13: isDocumentUri = null; val a14: getDocumentId = null; val a15: getTreeDocumentId = null; val a16: buildDocumentUri = null; val a17: createDocument = null; val a18: deleteDocument = null; val a19: renameDocument = null; val a20: DocumentFile = null; val a21: fromTreeUri = null; val a22: fromSingleUri = null; val a23: StorageManager = null; val a24: StorageVolume = null; val a25: MediaScannerConnection = null; val a26: Environment = null; val a27: DIRECTORY_DOWNLOADS = null; val a28: READ_MEDIA_IMAGES = null; val a29: EXTRA_LOCAL_ONLY = null; val a30: EXTRA_ALLOW_MULTIPLE = null; val a31: MediaColumns = null; val a32: ImageColumns = null; val a33: AudioColumns = null; val a34: VideoColumns = null; val a35: DownloadColumns = null; val a36: getContentUri = null; val a37: setRequireOriginal = null; val a38: getOriginalMediaFormatUri = null; val a39: createWriteRequest = null; val a40: createTrashRequest = null; val a41: createDeleteRequest = null; val a42: createFavoriteRequest = null; val a43: createPendingSession = null; val a44: EXTERNAL_CONTENT_URI = null; val a45: INTERNAL_CONTENT_URI = null; val a46: getVolumeNames = null; val a47: getExternalVolumeNames = null; val a48: VOLUME_EXTERNAL = null; val a49: VOLUME_EXTERNAL_PRIMARY = null; val a50: VOLUME_INTERNAL = null; val a51: RELATIVE_PATH = null; val a52: IS_PENDING = null; val a53: IS_TRASHED = null; val a54: IS_FAVORITE = null; val a55: DATE_TAKEN = null; val a56: BUCKET_ID = null; val a57: BUCKET_DISPLAY_NAME = null; val a58: MEDIA_TYPE_IMAGE = null; val a59: MEDIA_TYPE_VIDEO = null; val a60: MEDIA_TYPE_AUDIO = null; val a61: MIME_TYPE = null; val a62: DISPLAY_NAME = null; val a63: isExternalStorageManager = null; val a64: MANAGE_EXTERNAL_STORAGE = null; val a65: READ_EXTERNAL_STORAGE = null; val a66: WRITE_EXTERNAL_STORAGE = null; val a67: READ_MEDIA_AUDIO = null; val a68: COLUMN_ROOT_ID = null; val a69: COLUMN_DOCUMENT_ID = null; val a70: COLUMN_MIME_TYPES = null; val a71: FLAG_SUPPORTS_CREATE = null; val a72: FLAG_SUPPORTS_RECENTS = null; val a73: FLAG_SUPPORTS_SEARCH = null; val a74: FLAG_SUPPORTS_IS_CHILD = null; val a75: FLAG_SUPPORTS_EJECT = null; val a76: FLAG_REMOVABLE_USB = null; val a77: FLAG_REMOVABLE_SD = null; val a78: FLAG_SUPPORTS_COPY = null; val a79: FLAG_SUPPORTS_MOVE = null; val a80: FLAG_SUPPORTS_REMOVE = null; val a81: FLAG_SUPPORTS_DELETE = null; val a82: FLAG_SUPPORTS_WRITE = null; val a83: FLAG_SUPPORTS_RENAME = null; val a84: FLAG_SUPPORTS_THUMBNAIL = null; val a85: FLAG_VIRTUAL_DOCUMENT = null; val a86: FLAG_SUPPORTS_METADATA = null; val a87: FLAG_WEB_LINKABLE = null; val a88: scanFile = null; val a89: OnScanCompletedListener = null; val a90: getExternalFilesDir = null; val a91: getExternalCacheDir = null; val a92: getExternalMediaDirs = null; val a93: DIRECTORY_SCREENSHOTS = null; val a94: DocumentCallback = null; val a95: storage = null; val a96: mediaStore = null; val a97: documentFile = null; val a98: android = null; val a99: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: DocumentsContract = null; val a1: DocumentsProvider = null; val a2: MediaStore = null; val a3: OpenableColumns = null; val a4: ACTION_OPEN_DOCUMENT = null; val a5: ACTION_CREATE_DOCUMENT = null; val a6: ACTION_OPEN_DOCUMENT_TREE = null; val a7: ACTION_GET_CONTENT = null; val a8: CATEGORY_OPENABLE = null; val a9: EXTRA_INITIAL_URI = null; val a10: takePersistableUriPermission = null; val a11: releasePersistableUriPermission = null; val a12: getPersistedUriPermissions = null; val a13: isDocumentUri = null; val a14: getDocumentId = null; val a15: getTreeDocumentId = null; val a16: buildDocumentUri = null; val a17: createDocument = null; val a18: deleteDocument = null; val a19: renameDocument = null; val a20: DocumentFile = null; val a21: fromTreeUri = null; val a22: fromSingleUri = null; val a23: StorageManager = null; val a24: StorageVolume = null; val a25: MediaScannerConnection = null; val a26: Environment = null; val a27: DIRECTORY_DOWNLOADS = null; val a28: READ_MEDIA_IMAGES = null; val a29: EXTRA_LOCAL_ONLY = null; val a30: EXTRA_ALLOW_MULTIPLE = null; val a31: MediaColumns = null; val a32: ImageColumns = null; val a33: AudioColumns = null; val a34: VideoColumns = null; val a35: DownloadColumns = null; val a36: getContentUri = null; val a37: setRequireOriginal = null; val a38: getOriginalMediaFormatUri = null; val a39: createWriteRequest = null; val a40: createTrashRequest = null; val a41: createDeleteRequest = null; val a42: createFavoriteRequest = null; val a43: createPendingSession = null; val a44: EXTERNAL_CONTENT_URI = null; val a45: INTERNAL_CONTENT_URI = null; val a46: getVolumeNames = null; val a47: getExternalVolumeNames = null; val a48: VOLUME_EXTERNAL = null; val a49: VOLUME_EXTERNAL_PRIMARY = null; val a50: VOLUME_INTERNAL = null; val a51: RELATIVE_PATH = null; val a52: IS_PENDING = null; val a53: IS_TRASHED = null; val a54: IS_FAVORITE = null; val a55: DATE_TAKEN = null; val a56: BUCKET_ID = null; val a57: BUCKET_DISPLAY_NAME = null; val a58: MEDIA_TYPE_IMAGE = null; val a59: MEDIA_TYPE_VIDEO = null; val a60: MEDIA_TYPE_AUDIO = null; val a61: MIME_TYPE = null; val a62: DISPLAY_NAME = null; val a63: isExternalStorageManager = null; val a64: MANAGE_EXTERNAL_STORAGE = null; val a65: READ_EXTERNAL_STORAGE = null; val a66: WRITE_EXTERNAL_STORAGE = null; val a67: READ_MEDIA_AUDIO = null; val a68: COLUMN_ROOT_ID = null; val a69: COLUMN_DOCUMENT_ID = null; val a70: COLUMN_MIME_TYPES = null; val a71: FLAG_SUPPORTS_CREATE = null; val a72: FLAG_SUPPORTS_RECENTS = null; val a73: FLAG_SUPPORTS_SEARCH = null; val a74: FLAG_SUPPORTS_IS_CHILD = null; val a75: FLAG_SUPPORTS_EJECT = null; val a76: FLAG_REMOVABLE_USB = null; val a77: FLAG_REMOVABLE_SD = null; val a78: FLAG_SUPPORTS_COPY = null; val a79: FLAG_SUPPORTS_MOVE = null; val a80: FLAG_SUPPORTS_REMOVE = null; val a81: FLAG_SUPPORTS_DELETE = null; val a82: FLAG_SUPPORTS_WRITE = null; val a83: FLAG_SUPPORTS_RENAME = null; val a84: FLAG_SUPPORTS_THUMBNAIL = null; val a85: FLAG_VIRTUAL_DOCUMENT = null; val a86: FLAG_SUPPORTS_METADATA = null; val a87: FLAG_WEB_LINKABLE = null; val a88: scanFile = null; val a89: OnScanCompletedListener = null; val a90: getExternalFilesDir = null; val a91: getExternalCacheDir = null; val a92: getExternalMediaDirs = null; val a93: DIRECTORY_SCREENSHOTS = null; val a94: DocumentCallback = null; val a95: storage = null; val a96: mediaStore = null; val a97: documentFile = null; val a98: android = null; val a99: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: storage = null; val a1: mediaStore = null; val a2: documentFile = null; val a3: uri = null; val a4: contentResolver = null; val a5: getContentResolver = null; val a6: openInputStream = null; val a7: openOutputStream = null; val a8: query = null; val a9: insert = null; val a10: update = null; val a11: delete = null; val a12: Images = null; val a13: Audio = null; val a14: Video = null; val a15: Root = null; val a16: COLUMN_FLAGS = null; val a17: FLAG_ADVANCED = null; val a18: FLAG_EMPTY = null; val a19: FLAG_VISIBLE = null; val a20: FLAG_CHILDREN = null; val a21: SIZE = null; val a22: DATA = null; val a23: WIDTH = null; val a24: HEIGHT = null; val a25: DURATION = null; val a26: ORIENTATION = null; val a27: getUri = null; val a28: android = null; val a29: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: storage = null; val a1: mediaStore = null; val a2: documentFile = null; val a3: uri = null; val a4: contentResolver = null; val a5: getContentResolver = null; val a6: openInputStream = null; val a7: openOutputStream = null; val a8: query = null; val a9: insert = null; val a10: update = null; val a11: delete = null; val a12: Images = null; val a13: Audio = null; val a14: Video = null; val a15: Root = null; val a16: COLUMN_FLAGS = null; val a17: FLAG_ADVANCED = null; val a18: FLAG_EMPTY = null; val a19: FLAG_VISIBLE = null; val a20: FLAG_CHILDREN = null; val a21: SIZE = null; val a22: DATA = null; val a23: WIDTH = null; val a24: HEIGHT = null; val a25: DURATION = null; val a26: ORIENTATION = null; val a27: getUri = null; val a28: android = null; val a29: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun safdeep447JsSwiftGroovyObjc() {
        // v0.1.447 safdeep audit: JS MediaStore stays plain and window dyes as before, Swift FileManager dyes as before, Groovy getContentUri dyes, ObjC NSFileManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = MediaStore; const a1 = DocumentsContract; const a2 = mediaStore; const a3 = navigator; const a4 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = MediaStore; const a1 = DocumentsContract; const a2 = mediaStore; const a3 = navigator; const a4 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = MediaStore; const a1 = DocumentsContract; const a2 = mediaStore; const a3 = navigator; const a4 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = MediaStore; const a1 = DocumentsContract; const a2 = mediaStore; const a3 = navigator; const a4 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: MediaStore = x; let a1: DocumentsContract = x; let a2: mediaStore = x; let a3: navigator = x; let a4: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: MediaStore = x; let a1: DocumentsContract = x; let a2: mediaStore = x; let a3: navigator = x; let a4: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: MediaStore = x; let a1: DocumentsContract = x; let a2: mediaStore = x; let a3: navigator = x; let a4: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: MediaStore = x; let a1: DocumentsContract = x; let a2: mediaStore = x; let a3: navigator = x; let a4: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "FileManager", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: FileManager = x; var a1: NSDocumentDirectory = x; var a2: MediaStore = x; var a3: foundation = x; var a4: mediaStore = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: FileManager = x; var a1: NSDocumentDirectory = x; var a2: MediaStore = x; var a3: foundation = x; var a4: mediaStore = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "FileManager", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: FileManager = x; var a1: NSDocumentDirectory = x; var a2: MediaStore = x; var a3: foundation = x; var a4: mediaStore = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: FileManager = x; var a1: NSDocumentDirectory = x; var a2: MediaStore = x; var a3: foundation = x; var a4: mediaStore = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("DocumentsContract", "null", "DocumentsProvider", "null", "MediaStore", "null", "OpenableColumns", "null", "ACTION_OPEN_DOCUMENT", "null", "ACTION_CREATE_DOCUMENT", "null", "ACTION_OPEN_DOCUMENT_TREE", "null", "ACTION_GET_CONTENT", "null", "CATEGORY_OPENABLE", "null", "EXTRA_INITIAL_URI", "null", "takePersistableUriPermission", "null", "releasePersistableUriPermission", "null", "getPersistedUriPermissions", "null", "isDocumentUri", "null", "getDocumentId", "null", "getTreeDocumentId", "null", "buildDocumentUri", "null", "createDocument", "null", "deleteDocument", "null", "renameDocument", "null", "DocumentFile", "null", "fromTreeUri", "null", "fromSingleUri", "null", "StorageManager", "null", "StorageVolume", "null", "MediaScannerConnection", "null", "Environment", "null", "DIRECTORY_DOWNLOADS", "null", "READ_MEDIA_IMAGES", "null", "EXTRA_LOCAL_ONLY", "null", "EXTRA_ALLOW_MULTIPLE", "null", "MediaColumns", "null", "ImageColumns", "null", "AudioColumns", "null", "VideoColumns", "null", "DownloadColumns", "null", "getContentUri", "null", "setRequireOriginal", "null", "getOriginalMediaFormatUri", "null", "createWriteRequest", "null", "createTrashRequest", "null", "createDeleteRequest", "null", "createFavoriteRequest", "null", "createPendingSession", "null", "EXTERNAL_CONTENT_URI", "null", "INTERNAL_CONTENT_URI", "null", "getVolumeNames", "null", "getExternalVolumeNames", "null", "VOLUME_EXTERNAL", "null", "VOLUME_EXTERNAL_PRIMARY", "null", "VOLUME_INTERNAL", "null", "RELATIVE_PATH", "null", "IS_PENDING", "null", "IS_TRASHED", "null", "IS_FAVORITE", "null", "DATE_TAKEN", "null", "BUCKET_ID", "null", "BUCKET_DISPLAY_NAME", "null", "MEDIA_TYPE_IMAGE", "null", "MEDIA_TYPE_VIDEO", "null", "MEDIA_TYPE_AUDIO", "null", "MIME_TYPE", "null", "DISPLAY_NAME", "null", "isExternalStorageManager", "null", "MANAGE_EXTERNAL_STORAGE", "null", "READ_EXTERNAL_STORAGE", "null", "WRITE_EXTERNAL_STORAGE", "null", "READ_MEDIA_AUDIO", "null", "COLUMN_ROOT_ID", "null", "COLUMN_DOCUMENT_ID", "null", "COLUMN_MIME_TYPES", "null", "FLAG_SUPPORTS_CREATE", "null", "FLAG_SUPPORTS_RECENTS", "null", "FLAG_SUPPORTS_SEARCH", "null", "FLAG_SUPPORTS_IS_CHILD", "null", "FLAG_SUPPORTS_EJECT", "null", "FLAG_REMOVABLE_USB", "null", "FLAG_REMOVABLE_SD", "null", "FLAG_SUPPORTS_COPY", "null", "FLAG_SUPPORTS_MOVE", "null", "FLAG_SUPPORTS_REMOVE", "null", "FLAG_SUPPORTS_DELETE", "null", "FLAG_SUPPORTS_WRITE", "null", "FLAG_SUPPORTS_RENAME", "null", "FLAG_SUPPORTS_THUMBNAIL", "null", "FLAG_VIRTUAL_DOCUMENT", "null", "FLAG_SUPPORTS_METADATA", "null", "FLAG_WEB_LINKABLE", "null", "scanFile", "null", "OnScanCompletedListener", "null", "getExternalFilesDir", "null", "getExternalCacheDir", "null", "getExternalMediaDirs", "null", "DIRECTORY_SCREENSHOTS", "null", "DocumentCallback", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("DocumentsContract a0 = null; DocumentsProvider a1 = null; MediaStore a2 = null; OpenableColumns a3 = null; ACTION_OPEN_DOCUMENT a4 = null; ACTION_CREATE_DOCUMENT a5 = null; ACTION_OPEN_DOCUMENT_TREE a6 = null; ACTION_GET_CONTENT a7 = null; CATEGORY_OPENABLE a8 = null; EXTRA_INITIAL_URI a9 = null; takePersistableUriPermission a10 = null; releasePersistableUriPermission a11 = null; getPersistedUriPermissions a12 = null; isDocumentUri a13 = null; getDocumentId a14 = null; getTreeDocumentId a15 = null; buildDocumentUri a16 = null; createDocument a17 = null; deleteDocument a18 = null; renameDocument a19 = null; DocumentFile a20 = null; fromTreeUri a21 = null; fromSingleUri a22 = null; StorageManager a23 = null; StorageVolume a24 = null; MediaScannerConnection a25 = null; Environment a26 = null; DIRECTORY_DOWNLOADS a27 = null; READ_MEDIA_IMAGES a28 = null; EXTRA_LOCAL_ONLY a29 = null; EXTRA_ALLOW_MULTIPLE a30 = null; MediaColumns a31 = null; ImageColumns a32 = null; AudioColumns a33 = null; VideoColumns a34 = null; DownloadColumns a35 = null; getContentUri a36 = null; setRequireOriginal a37 = null; getOriginalMediaFormatUri a38 = null; createWriteRequest a39 = null; createTrashRequest a40 = null; createDeleteRequest a41 = null; createFavoriteRequest a42 = null; createPendingSession a43 = null; EXTERNAL_CONTENT_URI a44 = null; INTERNAL_CONTENT_URI a45 = null; getVolumeNames a46 = null; getExternalVolumeNames a47 = null; VOLUME_EXTERNAL a48 = null; VOLUME_EXTERNAL_PRIMARY a49 = null; VOLUME_INTERNAL a50 = null; RELATIVE_PATH a51 = null; IS_PENDING a52 = null; IS_TRASHED a53 = null; IS_FAVORITE a54 = null; DATE_TAKEN a55 = null; BUCKET_ID a56 = null; BUCKET_DISPLAY_NAME a57 = null; MEDIA_TYPE_IMAGE a58 = null; MEDIA_TYPE_VIDEO a59 = null; MEDIA_TYPE_AUDIO a60 = null; MIME_TYPE a61 = null; DISPLAY_NAME a62 = null; isExternalStorageManager a63 = null; MANAGE_EXTERNAL_STORAGE a64 = null; READ_EXTERNAL_STORAGE a65 = null; WRITE_EXTERNAL_STORAGE a66 = null; READ_MEDIA_AUDIO a67 = null; COLUMN_ROOT_ID a68 = null; COLUMN_DOCUMENT_ID a69 = null; COLUMN_MIME_TYPES a70 = null; FLAG_SUPPORTS_CREATE a71 = null; FLAG_SUPPORTS_RECENTS a72 = null; FLAG_SUPPORTS_SEARCH a73 = null; FLAG_SUPPORTS_IS_CHILD a74 = null; FLAG_SUPPORTS_EJECT a75 = null; FLAG_REMOVABLE_USB a76 = null; FLAG_REMOVABLE_SD a77 = null; FLAG_SUPPORTS_COPY a78 = null; FLAG_SUPPORTS_MOVE a79 = null; FLAG_SUPPORTS_REMOVE a80 = null; FLAG_SUPPORTS_DELETE a81 = null; FLAG_SUPPORTS_WRITE a82 = null; FLAG_SUPPORTS_RENAME a83 = null; FLAG_SUPPORTS_THUMBNAIL a84 = null; FLAG_VIRTUAL_DOCUMENT a85 = null; FLAG_SUPPORTS_METADATA a86 = null; FLAG_WEB_LINKABLE a87 = null; scanFile a88 = null; OnScanCompletedListener a89 = null; getExternalFilesDir a90 = null; getExternalCacheDir a91 = null; getExternalMediaDirs a92 = null; DIRECTORY_SCREENSHOTS a93 = null; DocumentCallback a94 = null; storage a95 = null; mediaStore a96 = null; documentFile a97 = null; android a98 = null; androidx a99 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("DocumentsContract a0 = null; DocumentsProvider a1 = null; MediaStore a2 = null; OpenableColumns a3 = null; ACTION_OPEN_DOCUMENT a4 = null; ACTION_CREATE_DOCUMENT a5 = null; ACTION_OPEN_DOCUMENT_TREE a6 = null; ACTION_GET_CONTENT a7 = null; CATEGORY_OPENABLE a8 = null; EXTRA_INITIAL_URI a9 = null; takePersistableUriPermission a10 = null; releasePersistableUriPermission a11 = null; getPersistedUriPermissions a12 = null; isDocumentUri a13 = null; getDocumentId a14 = null; getTreeDocumentId a15 = null; buildDocumentUri a16 = null; createDocument a17 = null; deleteDocument a18 = null; renameDocument a19 = null; DocumentFile a20 = null; fromTreeUri a21 = null; fromSingleUri a22 = null; StorageManager a23 = null; StorageVolume a24 = null; MediaScannerConnection a25 = null; Environment a26 = null; DIRECTORY_DOWNLOADS a27 = null; READ_MEDIA_IMAGES a28 = null; EXTRA_LOCAL_ONLY a29 = null; EXTRA_ALLOW_MULTIPLE a30 = null; MediaColumns a31 = null; ImageColumns a32 = null; AudioColumns a33 = null; VideoColumns a34 = null; DownloadColumns a35 = null; getContentUri a36 = null; setRequireOriginal a37 = null; getOriginalMediaFormatUri a38 = null; createWriteRequest a39 = null; createTrashRequest a40 = null; createDeleteRequest a41 = null; createFavoriteRequest a42 = null; createPendingSession a43 = null; EXTERNAL_CONTENT_URI a44 = null; INTERNAL_CONTENT_URI a45 = null; getVolumeNames a46 = null; getExternalVolumeNames a47 = null; VOLUME_EXTERNAL a48 = null; VOLUME_EXTERNAL_PRIMARY a49 = null; VOLUME_INTERNAL a50 = null; RELATIVE_PATH a51 = null; IS_PENDING a52 = null; IS_TRASHED a53 = null; IS_FAVORITE a54 = null; DATE_TAKEN a55 = null; BUCKET_ID a56 = null; BUCKET_DISPLAY_NAME a57 = null; MEDIA_TYPE_IMAGE a58 = null; MEDIA_TYPE_VIDEO a59 = null; MEDIA_TYPE_AUDIO a60 = null; MIME_TYPE a61 = null; DISPLAY_NAME a62 = null; isExternalStorageManager a63 = null; MANAGE_EXTERNAL_STORAGE a64 = null; READ_EXTERNAL_STORAGE a65 = null; WRITE_EXTERNAL_STORAGE a66 = null; READ_MEDIA_AUDIO a67 = null; COLUMN_ROOT_ID a68 = null; COLUMN_DOCUMENT_ID a69 = null; COLUMN_MIME_TYPES a70 = null; FLAG_SUPPORTS_CREATE a71 = null; FLAG_SUPPORTS_RECENTS a72 = null; FLAG_SUPPORTS_SEARCH a73 = null; FLAG_SUPPORTS_IS_CHILD a74 = null; FLAG_SUPPORTS_EJECT a75 = null; FLAG_REMOVABLE_USB a76 = null; FLAG_REMOVABLE_SD a77 = null; FLAG_SUPPORTS_COPY a78 = null; FLAG_SUPPORTS_MOVE a79 = null; FLAG_SUPPORTS_REMOVE a80 = null; FLAG_SUPPORTS_DELETE a81 = null; FLAG_SUPPORTS_WRITE a82 = null; FLAG_SUPPORTS_RENAME a83 = null; FLAG_SUPPORTS_THUMBNAIL a84 = null; FLAG_VIRTUAL_DOCUMENT a85 = null; FLAG_SUPPORTS_METADATA a86 = null; FLAG_WEB_LINKABLE a87 = null; scanFile a88 = null; OnScanCompletedListener a89 = null; getExternalFilesDir a90 = null; getExternalCacheDir a91 = null; getExternalMediaDirs a92 = null; DIRECTORY_SCREENSHOTS a93 = null; DocumentCallback a94 = null; storage a95 = null; mediaStore a96 = null; documentFile a97 = null; android a98 = null; androidx a99 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("storage a0 = null; mediaStore a1 = null; documentFile a2 = null; uri a3 = null; contentResolver a4 = null; getContentResolver a5 = null; openInputStream a6 = null; openOutputStream a7 = null; query a8 = null; insert a9 = null; update a10 = null; delete a11 = null; Images a12 = null; Audio a13 = null; Video a14 = null; Root a15 = null; COLUMN_FLAGS a16 = null; FLAG_ADVANCED a17 = null; FLAG_EMPTY a18 = null; FLAG_VISIBLE a19 = null; FLAG_CHILDREN a20 = null; SIZE a21 = null; DATA a22 = null; WIDTH a23 = null; HEIGHT a24 = null; DURATION a25 = null; ORIENTATION a26 = null; getUri a27 = null; android a28 = null; androidx a29 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("storage a0 = null; mediaStore a1 = null; documentFile a2 = null; uri a3 = null; contentResolver a4 = null; getContentResolver a5 = null; openInputStream a6 = null; openOutputStream a7 = null; query a8 = null; insert a9 = null; update a10 = null; delete a11 = null; Images a12 = null; Audio a13 = null; Video a14 = null; Root a15 = null; COLUMN_FLAGS a16 = null; FLAG_ADVANCED a17 = null; FLAG_EMPTY a18 = null; FLAG_VISIBLE a19 = null; FLAG_CHILDREN a20 = null; SIZE a21 = null; DATA a22 = null; WIDTH a23 = null; HEIGHT a24 = null; DURATION a25 = null; ORIENTATION a26 = null; getUri a27 = null; android a28 = null; androidx a29 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("NSFileManager", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NSFileManager *a0 = nil; NSDocumentDirectory *a1 = nil; MediaStore *a2 = nil; foundation *a3 = nil; mediaStore *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NSFileManager *a0 = nil; NSDocumentDirectory *a1 = nil; MediaStore *a2 = nil; foundation *a3 = nil; mediaStore *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("NSFileManager", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NSFileManager *a0 = nil; NSDocumentDirectory *a1 = nil; MediaStore *a2 = nil; foundation *a3 = nil; mediaStore *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NSFileManager *a0 = nil; NSDocumentDirectory *a1 = nil; MediaStore *a2 = nil; foundation *a3 = nil; mediaStore *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun safdeep447DartCsHtmlPythonConfirm() {
        // v0.1.447 safdeep audit: Dart Clipboard dyes as before and setPrimaryClip stays plain, C# Clipboard dyes as before; HTML data-safboard dyes as before, Python setPrimaryClip stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "DocumentFile", "var", "var", "var", "var", "true"),
            keywords("var a0: MediaStore = x; var a1: DocumentFile = x; var a2: flutter = x; var a3: dart = x; var a4: mediaStore = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MediaStore = x; var a1: DocumentFile = x; var a2: flutter = x; var a3: dart = x; var a4: mediaStore = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "DocumentFile", "var", "var", "var", "var", "true"),
            keywords("var a0: MediaStore = x; var a1: DocumentFile = x; var a2: flutter = x; var a3: dart = x; var a4: mediaStore = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MediaStore = x; var a1: DocumentFile = x; var a2: flutter = x; var a3: dart = x; var a4: mediaStore = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("StorageFile", "null", "StorageFolder", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("StorageFile a0 = null; StorageFolder a1 = null; MediaStore a2 = null; windows a3 = null; system a4 = null; mediaStore a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("StorageFile a0 = null; StorageFolder a1 = null; MediaStore a2 = null; windows a3 = null; system a4 = null; mediaStore a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("StorageFile", "null", "StorageFolder", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("StorageFile a0 = null; StorageFolder a1 = null; MediaStore a2 = null; windows a3 = null; system a4 = null; mediaStore a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("StorageFile a0 = null; StorageFolder a1 = null; MediaStore a2 = null; windows a3 = null; system a4 = null; mediaStore a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-storage", "storage", "</div", "<script", "</script"),
            keywords("<div data-storage=\"secret\" storage=\"x\"></div><script>const a = storage;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-storage=\"secret\" storage=\"x\"></div><script>const a = storage;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-storage", "storage", "</div", "<script", "</script"),
            keywords("<div data-storage=\"secret\" storage=\"x\"></div><script>const a = storage;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-storage=\"secret\" storage=\"x\"></div><script>const a = storage;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = MediaStore\nb = mediaStore\nc = DocumentsContract\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MediaStore\nb = mediaStore\nc = DocumentsContract\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = MediaStore\nb = mediaStore\nc = DocumentsContract\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MediaStore\nb = mediaStore\nc = DocumentsContract\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: SafDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SafDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 447\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 447\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 447\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 447\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SafDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SafDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 447; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 447; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 447\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 447\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 447\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 447\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 447; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 447; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 447; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 447; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: SafDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SafDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 447\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 447\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 447\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 447\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SafDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SafDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 447; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 447; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 447\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 447\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 447\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 447\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 447; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 447; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 447; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 447; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("SafDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SafDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("SafDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SafDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
