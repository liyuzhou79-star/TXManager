package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguagePhotoPickerTest: photopicker audit tests
 * in v0.1.400 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguagePhotoPickerTest {

    @Test
    fun photopicker400KotlinJavaScala() {
        // v0.1.400 photopicker audit: Kotlin isPhotoPickerAvailable and READ_MEDIA_VISUAL_USER_SELECTED, Java ACTION_PICK_IMAGES, Scala isPhotoPickerAvailable, PickVisualMediaRequest dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "PickVisualMediaRequest", "val", "PickMultipleVisualMedia", "val", "PickVisualMedia", "val", "ActivityResultContracts", "val", "PhotoPicker", "val", "VisualMediaType", "val", "ImageOnly", "val", "VideoOnly", "val", "ImageAndVideo", "val", "SingleMimeType", "val", "MultipleMimeTypes", "val", "MediaStore", "val", "READ_MEDIA_VISUAL_USER_SELECTED", "val", "READ_MEDIA_IMAGES", "val", "READ_MEDIA_VIDEO", "val", "isPhotoPickerAvailable", "val", "ACTION_PICK_IMAGES", "val", "EXTRA_PICK_IMAGES_MAX", "val", "EXTRA_PICK_IMAGES_IN_ORDER", "val", "EXTRA_PICK_IMAGES_LAUNCH_TAB", "val", "EXTRA_PICK_IMAGES_ACCENT_COLOR", "val", "PICK_IMAGES_TAB_ALBUMS", "val", "PICK_IMAGES_TAB_IMAGES", "val", "EXTRA_MEDIA_CAPABILITIES", "val", "ApplicationMediaCapabilities", "val", "PickerMediaColumns", "val", "getPickImagesMaxLimit", "val", "DefaultTab", "val", "PhotosTab", "val", "AlbumsTab", "val", "MediaCapabilities", "val", "setMediaType", "val", "setOrderedSelection", "val", "setDefaultTab", "val", "setAccentColor", "val", "getMaxItems", "val", "isOrderedSelection", "val", "getMediaType", "val", "getDefaultTab", "val", "ACTION_SYSTEM_FALLBACK_PICK_IMAGES", "val", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX", "val", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_IN_ORDER", "val", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_LAUNCH_TAB", "val", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_ACCENT_COLOR", "val", "setMediaCapabilitiesForTranscoding", "val", "getMediaCapabilitiesForTranscoding", "val", "isCustomAccentColorApplied", "val", "getAccentColor", "val", "EXTRA_PICKER_PRE_SELECTION_URIS", "val", "EXTRA_PICK_IMAGES_HIGHLIGHT_ALBUM", "val", "HighlightAlbumParams", "val", "setHighlightAlbumParams", "val", "QUERY_ARG_LATEST_SELECTION_ONLY", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: PickVisualMediaRequest = x; val a1: PickMultipleVisualMedia = x; val a2: PickVisualMedia = x; val a3: ActivityResultContracts = x; val a4: PhotoPicker = x; val a5: VisualMediaType = x; val a6: ImageOnly = x; val a7: VideoOnly = x; val a8: ImageAndVideo = x; val a9: SingleMimeType = x; val a10: MultipleMimeTypes = x; val a11: MediaStore = x; val a12: READ_MEDIA_VISUAL_USER_SELECTED = x; val a13: READ_MEDIA_IMAGES = x; val a14: READ_MEDIA_VIDEO = x; val a15: isPhotoPickerAvailable = x; val a16: ACTION_PICK_IMAGES = x; val a17: EXTRA_PICK_IMAGES_MAX = x; val a18: EXTRA_PICK_IMAGES_IN_ORDER = x; val a19: EXTRA_PICK_IMAGES_LAUNCH_TAB = x; val a20: EXTRA_PICK_IMAGES_ACCENT_COLOR = x; val a21: PICK_IMAGES_TAB_ALBUMS = x; val a22: PICK_IMAGES_TAB_IMAGES = x; val a23: EXTRA_MEDIA_CAPABILITIES = x; val a24: ApplicationMediaCapabilities = x; val a25: PickerMediaColumns = x; val a26: getPickImagesMaxLimit = x; val a27: DefaultTab = x; val a28: PhotosTab = x; val a29: AlbumsTab = x; val a30: MediaCapabilities = x; val a31: setMediaType = x; val a32: setOrderedSelection = x; val a33: setDefaultTab = x; val a34: setAccentColor = x; val a35: getMaxItems = x; val a36: isOrderedSelection = x; val a37: getMediaType = x; val a38: getDefaultTab = x; val a39: ACTION_SYSTEM_FALLBACK_PICK_IMAGES = x; val a40: EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX = x; val a41: EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_IN_ORDER = x; val a42: EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_LAUNCH_TAB = x; val a43: EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_ACCENT_COLOR = x; val a44: setMediaCapabilitiesForTranscoding = x; val a45: getMediaCapabilitiesForTranscoding = x; val a46: isCustomAccentColorApplied = x; val a47: getAccentColor = x; val a48: EXTRA_PICKER_PRE_SELECTION_URIS = x; val a49: EXTRA_PICK_IMAGES_HIGHLIGHT_ALBUM = x; val a50: HighlightAlbumParams = x; val a51: setHighlightAlbumParams = x; val a52: QUERY_ARG_LATEST_SELECTION_ONLY = x; val a53: photo = x; val a54: picker = x; val a55: media = x; val a56: image = x; val a57: video = x; val a58: selected = x; val a59: partial = x; val a60: access = x; val a61: android = x; val a62: androidx = x; val a63: photopicker = x; val a64: maxItems = x; val a65: defaultTab = x; val a66: mediaType = x; val a67: accentColor = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: PickVisualMediaRequest = x; val a1: PickMultipleVisualMedia = x; val a2: PickVisualMedia = x; val a3: ActivityResultContracts = x; val a4: PhotoPicker = x; val a5: VisualMediaType = x; val a6: ImageOnly = x; val a7: VideoOnly = x; val a8: ImageAndVideo = x; val a9: SingleMimeType = x; val a10: MultipleMimeTypes = x; val a11: MediaStore = x; val a12: READ_MEDIA_VISUAL_USER_SELECTED = x; val a13: READ_MEDIA_IMAGES = x; val a14: READ_MEDIA_VIDEO = x; val a15: isPhotoPickerAvailable = x; val a16: ACTION_PICK_IMAGES = x; val a17: EXTRA_PICK_IMAGES_MAX = x; val a18: EXTRA_PICK_IMAGES_IN_ORDER = x; val a19: EXTRA_PICK_IMAGES_LAUNCH_TAB = x; val a20: EXTRA_PICK_IMAGES_ACCENT_COLOR = x; val a21: PICK_IMAGES_TAB_ALBUMS = x; val a22: PICK_IMAGES_TAB_IMAGES = x; val a23: EXTRA_MEDIA_CAPABILITIES = x; val a24: ApplicationMediaCapabilities = x; val a25: PickerMediaColumns = x; val a26: getPickImagesMaxLimit = x; val a27: DefaultTab = x; val a28: PhotosTab = x; val a29: AlbumsTab = x; val a30: MediaCapabilities = x; val a31: setMediaType = x; val a32: setOrderedSelection = x; val a33: setDefaultTab = x; val a34: setAccentColor = x; val a35: getMaxItems = x; val a36: isOrderedSelection = x; val a37: getMediaType = x; val a38: getDefaultTab = x; val a39: ACTION_SYSTEM_FALLBACK_PICK_IMAGES = x; val a40: EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX = x; val a41: EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_IN_ORDER = x; val a42: EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_LAUNCH_TAB = x; val a43: EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_ACCENT_COLOR = x; val a44: setMediaCapabilitiesForTranscoding = x; val a45: getMediaCapabilitiesForTranscoding = x; val a46: isCustomAccentColorApplied = x; val a47: getAccentColor = x; val a48: EXTRA_PICKER_PRE_SELECTION_URIS = x; val a49: EXTRA_PICK_IMAGES_HIGHLIGHT_ALBUM = x; val a50: HighlightAlbumParams = x; val a51: setHighlightAlbumParams = x; val a52: QUERY_ARG_LATEST_SELECTION_ONLY = x; val a53: photo = x; val a54: picker = x; val a55: media = x; val a56: image = x; val a57: video = x; val a58: selected = x; val a59: partial = x; val a60: access = x; val a61: android = x; val a62: androidx = x; val a63: photopicker = x; val a64: maxItems = x; val a65: defaultTab = x; val a66: mediaType = x; val a67: accentColor = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "launch", "val", "registerForActivityResult", "val", "takePersistableUriPermission", "val", "FLAG_GRANT_READ_URI_PERMISSION", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: EmbeddedPhotoPicker = x; val a1: EmbeddedPhotoPickerFeatureInfo = x; val a2: EmbeddedPhotoPickerSession = x; val a3: setMaxItems = x; val a4: setHighlightSearchResultsParams = x; val a5: HighlightSearchResultsParams = x; val a6: getHighlightAlbumParams = x; val a7: SelectedPhotosAccess = x; val a8: PartialPhotoAccess = x; val a9: PhotoPickerAvailable = x; val a10: pickVisualMedia = x; val a11: visualMediaType = x; val a12: orderedSelection = x; val a13: preselectedUris = x; val a14: preSelectionUris = x; val a15: latestSelectionOnly = x; val a16: TAB_ALBUMS = x; val a17: TAB_IMAGES = x; val a18: TAB_UNSET = x; val a19: NAV_TAB_PHOTOS = x; val a20: build = x; val a21: launch = x; val a22: registerForActivityResult = x; val a23: takePersistableUriPermission = x; val a24: FLAG_GRANT_READ_URI_PERMISSION = x; val a25: photo = x; val a26: picker = x; val a27: media = x; val a28: image = x; val a29: video = x; val a30: selected = x; val a31: partial = x; val a32: access = x; val a33: android = x; val a34: androidx = x; val a35: photopicker = x; val a36: maxItems = x; val a37: defaultTab = x; val a38: mediaType = x; val a39: accentColor = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: EmbeddedPhotoPicker = x; val a1: EmbeddedPhotoPickerFeatureInfo = x; val a2: EmbeddedPhotoPickerSession = x; val a3: setMaxItems = x; val a4: setHighlightSearchResultsParams = x; val a5: HighlightSearchResultsParams = x; val a6: getHighlightAlbumParams = x; val a7: SelectedPhotosAccess = x; val a8: PartialPhotoAccess = x; val a9: PhotoPickerAvailable = x; val a10: pickVisualMedia = x; val a11: visualMediaType = x; val a12: orderedSelection = x; val a13: preselectedUris = x; val a14: preSelectionUris = x; val a15: latestSelectionOnly = x; val a16: TAB_ALBUMS = x; val a17: TAB_IMAGES = x; val a18: TAB_UNSET = x; val a19: NAV_TAB_PHOTOS = x; val a20: build = x; val a21: launch = x; val a22: registerForActivityResult = x; val a23: takePersistableUriPermission = x; val a24: FLAG_GRANT_READ_URI_PERMISSION = x; val a25: photo = x; val a26: picker = x; val a27: media = x; val a28: image = x; val a29: video = x; val a30: selected = x; val a31: partial = x; val a32: access = x; val a33: android = x; val a34: androidx = x; val a35: photopicker = x; val a36: maxItems = x; val a37: defaultTab = x; val a38: mediaType = x; val a39: accentColor = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("PickVisualMediaRequest", "null", "PickMultipleVisualMedia", "null", "PickVisualMedia", "null", "ActivityResultContracts", "null", "PhotoPicker", "null", "VisualMediaType", "null", "ImageOnly", "null", "VideoOnly", "null", "ImageAndVideo", "null", "SingleMimeType", "null", "MultipleMimeTypes", "null", "MediaStore", "null", "READ_MEDIA_VISUAL_USER_SELECTED", "null", "READ_MEDIA_IMAGES", "null", "READ_MEDIA_VIDEO", "null", "isPhotoPickerAvailable", "null", "ACTION_PICK_IMAGES", "null", "EXTRA_PICK_IMAGES_MAX", "null", "EXTRA_PICK_IMAGES_IN_ORDER", "null", "EXTRA_PICK_IMAGES_LAUNCH_TAB", "null", "EXTRA_PICK_IMAGES_ACCENT_COLOR", "null", "PICK_IMAGES_TAB_ALBUMS", "null", "PICK_IMAGES_TAB_IMAGES", "null", "EXTRA_MEDIA_CAPABILITIES", "null", "ApplicationMediaCapabilities", "null", "PickerMediaColumns", "null", "getPickImagesMaxLimit", "null", "DefaultTab", "null", "PhotosTab", "null", "AlbumsTab", "null", "MediaCapabilities", "null", "setMediaType", "null", "setOrderedSelection", "null", "setDefaultTab", "null", "setAccentColor", "null", "getMaxItems", "null", "isOrderedSelection", "null", "getMediaType", "null", "getDefaultTab", "null", "ACTION_SYSTEM_FALLBACK_PICK_IMAGES", "null", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX", "null", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_IN_ORDER", "null", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_LAUNCH_TAB", "null", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_ACCENT_COLOR", "null", "setMediaCapabilitiesForTranscoding", "null", "getMediaCapabilitiesForTranscoding", "null", "isCustomAccentColorApplied", "null", "getAccentColor", "null", "EXTRA_PICKER_PRE_SELECTION_URIS", "null", "EXTRA_PICK_IMAGES_HIGHLIGHT_ALBUM", "null", "HighlightAlbumParams", "null", "setHighlightAlbumParams", "null", "QUERY_ARG_LATEST_SELECTION_ONLY", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("PickVisualMediaRequest a0 = null; PickMultipleVisualMedia a1 = null; PickVisualMedia a2 = null; ActivityResultContracts a3 = null; PhotoPicker a4 = null; VisualMediaType a5 = null; ImageOnly a6 = null; VideoOnly a7 = null; ImageAndVideo a8 = null; SingleMimeType a9 = null; MultipleMimeTypes a10 = null; MediaStore a11 = null; READ_MEDIA_VISUAL_USER_SELECTED a12 = null; READ_MEDIA_IMAGES a13 = null; READ_MEDIA_VIDEO a14 = null; isPhotoPickerAvailable a15 = null; ACTION_PICK_IMAGES a16 = null; EXTRA_PICK_IMAGES_MAX a17 = null; EXTRA_PICK_IMAGES_IN_ORDER a18 = null; EXTRA_PICK_IMAGES_LAUNCH_TAB a19 = null; EXTRA_PICK_IMAGES_ACCENT_COLOR a20 = null; PICK_IMAGES_TAB_ALBUMS a21 = null; PICK_IMAGES_TAB_IMAGES a22 = null; EXTRA_MEDIA_CAPABILITIES a23 = null; ApplicationMediaCapabilities a24 = null; PickerMediaColumns a25 = null; getPickImagesMaxLimit a26 = null; DefaultTab a27 = null; PhotosTab a28 = null; AlbumsTab a29 = null; MediaCapabilities a30 = null; setMediaType a31 = null; setOrderedSelection a32 = null; setDefaultTab a33 = null; setAccentColor a34 = null; getMaxItems a35 = null; isOrderedSelection a36 = null; getMediaType a37 = null; getDefaultTab a38 = null; ACTION_SYSTEM_FALLBACK_PICK_IMAGES a39 = null; EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX a40 = null; EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_IN_ORDER a41 = null; EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_LAUNCH_TAB a42 = null; EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_ACCENT_COLOR a43 = null; setMediaCapabilitiesForTranscoding a44 = null; getMediaCapabilitiesForTranscoding a45 = null; isCustomAccentColorApplied a46 = null; getAccentColor a47 = null; EXTRA_PICKER_PRE_SELECTION_URIS a48 = null; EXTRA_PICK_IMAGES_HIGHLIGHT_ALBUM a49 = null; HighlightAlbumParams a50 = null; setHighlightAlbumParams a51 = null; QUERY_ARG_LATEST_SELECTION_ONLY a52 = null; photo a53 = null; picker a54 = null; media a55 = null; image a56 = null; video a57 = null; selected a58 = null; partial a59 = null; access a60 = null; android a61 = null; androidx a62 = null; photopicker a63 = null; maxItems a64 = null; defaultTab a65 = null; mediaType a66 = null; accentColor a67 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("PickVisualMediaRequest a0 = null; PickMultipleVisualMedia a1 = null; PickVisualMedia a2 = null; ActivityResultContracts a3 = null; PhotoPicker a4 = null; VisualMediaType a5 = null; ImageOnly a6 = null; VideoOnly a7 = null; ImageAndVideo a8 = null; SingleMimeType a9 = null; MultipleMimeTypes a10 = null; MediaStore a11 = null; READ_MEDIA_VISUAL_USER_SELECTED a12 = null; READ_MEDIA_IMAGES a13 = null; READ_MEDIA_VIDEO a14 = null; isPhotoPickerAvailable a15 = null; ACTION_PICK_IMAGES a16 = null; EXTRA_PICK_IMAGES_MAX a17 = null; EXTRA_PICK_IMAGES_IN_ORDER a18 = null; EXTRA_PICK_IMAGES_LAUNCH_TAB a19 = null; EXTRA_PICK_IMAGES_ACCENT_COLOR a20 = null; PICK_IMAGES_TAB_ALBUMS a21 = null; PICK_IMAGES_TAB_IMAGES a22 = null; EXTRA_MEDIA_CAPABILITIES a23 = null; ApplicationMediaCapabilities a24 = null; PickerMediaColumns a25 = null; getPickImagesMaxLimit a26 = null; DefaultTab a27 = null; PhotosTab a28 = null; AlbumsTab a29 = null; MediaCapabilities a30 = null; setMediaType a31 = null; setOrderedSelection a32 = null; setDefaultTab a33 = null; setAccentColor a34 = null; getMaxItems a35 = null; isOrderedSelection a36 = null; getMediaType a37 = null; getDefaultTab a38 = null; ACTION_SYSTEM_FALLBACK_PICK_IMAGES a39 = null; EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX a40 = null; EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_IN_ORDER a41 = null; EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_LAUNCH_TAB a42 = null; EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_ACCENT_COLOR a43 = null; setMediaCapabilitiesForTranscoding a44 = null; getMediaCapabilitiesForTranscoding a45 = null; isCustomAccentColorApplied a46 = null; getAccentColor a47 = null; EXTRA_PICKER_PRE_SELECTION_URIS a48 = null; EXTRA_PICK_IMAGES_HIGHLIGHT_ALBUM a49 = null; HighlightAlbumParams a50 = null; setHighlightAlbumParams a51 = null; QUERY_ARG_LATEST_SELECTION_ONLY a52 = null; photo a53 = null; picker a54 = null; media a55 = null; image a56 = null; video a57 = null; selected a58 = null; partial a59 = null; access a60 = null; android a61 = null; androidx a62 = null; photopicker a63 = null; maxItems a64 = null; defaultTab a65 = null; mediaType a66 = null; accentColor a67 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "registerForActivityResult", "null", "takePersistableUriPermission", "null", "FLAG_GRANT_READ_URI_PERMISSION", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("EmbeddedPhotoPicker a0 = null; EmbeddedPhotoPickerFeatureInfo a1 = null; EmbeddedPhotoPickerSession a2 = null; setMaxItems a3 = null; setHighlightSearchResultsParams a4 = null; HighlightSearchResultsParams a5 = null; getHighlightAlbumParams a6 = null; SelectedPhotosAccess a7 = null; PartialPhotoAccess a8 = null; PhotoPickerAvailable a9 = null; pickVisualMedia a10 = null; visualMediaType a11 = null; orderedSelection a12 = null; preselectedUris a13 = null; preSelectionUris a14 = null; latestSelectionOnly a15 = null; TAB_ALBUMS a16 = null; TAB_IMAGES a17 = null; TAB_UNSET a18 = null; NAV_TAB_PHOTOS a19 = null; build a20 = null; launch a21 = null; registerForActivityResult a22 = null; takePersistableUriPermission a23 = null; FLAG_GRANT_READ_URI_PERMISSION a24 = null; photo a25 = null; picker a26 = null; media a27 = null; image a28 = null; video a29 = null; selected a30 = null; partial a31 = null; access a32 = null; android a33 = null; androidx a34 = null; photopicker a35 = null; maxItems a36 = null; defaultTab a37 = null; mediaType a38 = null; accentColor a39 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("EmbeddedPhotoPicker a0 = null; EmbeddedPhotoPickerFeatureInfo a1 = null; EmbeddedPhotoPickerSession a2 = null; setMaxItems a3 = null; setHighlightSearchResultsParams a4 = null; HighlightSearchResultsParams a5 = null; getHighlightAlbumParams a6 = null; SelectedPhotosAccess a7 = null; PartialPhotoAccess a8 = null; PhotoPickerAvailable a9 = null; pickVisualMedia a10 = null; visualMediaType a11 = null; orderedSelection a12 = null; preselectedUris a13 = null; preSelectionUris a14 = null; latestSelectionOnly a15 = null; TAB_ALBUMS a16 = null; TAB_IMAGES a17 = null; TAB_UNSET a18 = null; NAV_TAB_PHOTOS a19 = null; build a20 = null; launch a21 = null; registerForActivityResult a22 = null; takePersistableUriPermission a23 = null; FLAG_GRANT_READ_URI_PERMISSION a24 = null; photo a25 = null; picker a26 = null; media a27 = null; image a28 = null; video a29 = null; selected a30 = null; partial a31 = null; access a32 = null; android a33 = null; androidx a34 = null; photopicker a35 = null; maxItems a36 = null; defaultTab a37 = null; mediaType a38 = null; accentColor a39 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "PickVisualMediaRequest", "null", "val", "PickMultipleVisualMedia", "null", "val", "PickVisualMedia", "null", "val", "ActivityResultContracts", "null", "val", "PhotoPicker", "null", "val", "VisualMediaType", "null", "val", "ImageOnly", "null", "val", "VideoOnly", "null", "val", "ImageAndVideo", "null", "val", "SingleMimeType", "null", "val", "MultipleMimeTypes", "null", "val", "MediaStore", "null", "val", "READ_MEDIA_VISUAL_USER_SELECTED", "null", "val", "READ_MEDIA_IMAGES", "null", "val", "READ_MEDIA_VIDEO", "null", "val", "isPhotoPickerAvailable", "null", "val", "ACTION_PICK_IMAGES", "null", "val", "EXTRA_PICK_IMAGES_MAX", "null", "val", "EXTRA_PICK_IMAGES_IN_ORDER", "null", "val", "EXTRA_PICK_IMAGES_LAUNCH_TAB", "null", "val", "EXTRA_PICK_IMAGES_ACCENT_COLOR", "null", "val", "PICK_IMAGES_TAB_ALBUMS", "null", "val", "PICK_IMAGES_TAB_IMAGES", "null", "val", "EXTRA_MEDIA_CAPABILITIES", "null", "val", "ApplicationMediaCapabilities", "null", "val", "PickerMediaColumns", "null", "val", "getPickImagesMaxLimit", "null", "val", "DefaultTab", "null", "val", "PhotosTab", "null", "val", "AlbumsTab", "null", "val", "MediaCapabilities", "null", "val", "setMediaType", "null", "val", "setOrderedSelection", "null", "val", "setDefaultTab", "null", "val", "setAccentColor", "null", "val", "getMaxItems", "null", "val", "isOrderedSelection", "null", "val", "getMediaType", "null", "val", "getDefaultTab", "null", "val", "ACTION_SYSTEM_FALLBACK_PICK_IMAGES", "null", "val", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX", "null", "val", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_IN_ORDER", "null", "val", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_LAUNCH_TAB", "null", "val", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_ACCENT_COLOR", "null", "val", "setMediaCapabilitiesForTranscoding", "null", "val", "getMediaCapabilitiesForTranscoding", "null", "val", "isCustomAccentColorApplied", "null", "val", "getAccentColor", "null", "val", "EXTRA_PICKER_PRE_SELECTION_URIS", "null", "val", "EXTRA_PICK_IMAGES_HIGHLIGHT_ALBUM", "null", "val", "HighlightAlbumParams", "null", "val", "setHighlightAlbumParams", "null", "val", "QUERY_ARG_LATEST_SELECTION_ONLY", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: PickVisualMediaRequest = null; val a1: PickMultipleVisualMedia = null; val a2: PickVisualMedia = null; val a3: ActivityResultContracts = null; val a4: PhotoPicker = null; val a5: VisualMediaType = null; val a6: ImageOnly = null; val a7: VideoOnly = null; val a8: ImageAndVideo = null; val a9: SingleMimeType = null; val a10: MultipleMimeTypes = null; val a11: MediaStore = null; val a12: READ_MEDIA_VISUAL_USER_SELECTED = null; val a13: READ_MEDIA_IMAGES = null; val a14: READ_MEDIA_VIDEO = null; val a15: isPhotoPickerAvailable = null; val a16: ACTION_PICK_IMAGES = null; val a17: EXTRA_PICK_IMAGES_MAX = null; val a18: EXTRA_PICK_IMAGES_IN_ORDER = null; val a19: EXTRA_PICK_IMAGES_LAUNCH_TAB = null; val a20: EXTRA_PICK_IMAGES_ACCENT_COLOR = null; val a21: PICK_IMAGES_TAB_ALBUMS = null; val a22: PICK_IMAGES_TAB_IMAGES = null; val a23: EXTRA_MEDIA_CAPABILITIES = null; val a24: ApplicationMediaCapabilities = null; val a25: PickerMediaColumns = null; val a26: getPickImagesMaxLimit = null; val a27: DefaultTab = null; val a28: PhotosTab = null; val a29: AlbumsTab = null; val a30: MediaCapabilities = null; val a31: setMediaType = null; val a32: setOrderedSelection = null; val a33: setDefaultTab = null; val a34: setAccentColor = null; val a35: getMaxItems = null; val a36: isOrderedSelection = null; val a37: getMediaType = null; val a38: getDefaultTab = null; val a39: ACTION_SYSTEM_FALLBACK_PICK_IMAGES = null; val a40: EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX = null; val a41: EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_IN_ORDER = null; val a42: EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_LAUNCH_TAB = null; val a43: EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_ACCENT_COLOR = null; val a44: setMediaCapabilitiesForTranscoding = null; val a45: getMediaCapabilitiesForTranscoding = null; val a46: isCustomAccentColorApplied = null; val a47: getAccentColor = null; val a48: EXTRA_PICKER_PRE_SELECTION_URIS = null; val a49: EXTRA_PICK_IMAGES_HIGHLIGHT_ALBUM = null; val a50: HighlightAlbumParams = null; val a51: setHighlightAlbumParams = null; val a52: QUERY_ARG_LATEST_SELECTION_ONLY = null; val a53: photo = null; val a54: picker = null; val a55: media = null; val a56: image = null; val a57: video = null; val a58: selected = null; val a59: partial = null; val a60: access = null; val a61: android = null; val a62: androidx = null; val a63: photopicker = null; val a64: maxItems = null; val a65: defaultTab = null; val a66: mediaType = null; val a67: accentColor = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: PickVisualMediaRequest = null; val a1: PickMultipleVisualMedia = null; val a2: PickVisualMedia = null; val a3: ActivityResultContracts = null; val a4: PhotoPicker = null; val a5: VisualMediaType = null; val a6: ImageOnly = null; val a7: VideoOnly = null; val a8: ImageAndVideo = null; val a9: SingleMimeType = null; val a10: MultipleMimeTypes = null; val a11: MediaStore = null; val a12: READ_MEDIA_VISUAL_USER_SELECTED = null; val a13: READ_MEDIA_IMAGES = null; val a14: READ_MEDIA_VIDEO = null; val a15: isPhotoPickerAvailable = null; val a16: ACTION_PICK_IMAGES = null; val a17: EXTRA_PICK_IMAGES_MAX = null; val a18: EXTRA_PICK_IMAGES_IN_ORDER = null; val a19: EXTRA_PICK_IMAGES_LAUNCH_TAB = null; val a20: EXTRA_PICK_IMAGES_ACCENT_COLOR = null; val a21: PICK_IMAGES_TAB_ALBUMS = null; val a22: PICK_IMAGES_TAB_IMAGES = null; val a23: EXTRA_MEDIA_CAPABILITIES = null; val a24: ApplicationMediaCapabilities = null; val a25: PickerMediaColumns = null; val a26: getPickImagesMaxLimit = null; val a27: DefaultTab = null; val a28: PhotosTab = null; val a29: AlbumsTab = null; val a30: MediaCapabilities = null; val a31: setMediaType = null; val a32: setOrderedSelection = null; val a33: setDefaultTab = null; val a34: setAccentColor = null; val a35: getMaxItems = null; val a36: isOrderedSelection = null; val a37: getMediaType = null; val a38: getDefaultTab = null; val a39: ACTION_SYSTEM_FALLBACK_PICK_IMAGES = null; val a40: EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX = null; val a41: EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_IN_ORDER = null; val a42: EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_LAUNCH_TAB = null; val a43: EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_ACCENT_COLOR = null; val a44: setMediaCapabilitiesForTranscoding = null; val a45: getMediaCapabilitiesForTranscoding = null; val a46: isCustomAccentColorApplied = null; val a47: getAccentColor = null; val a48: EXTRA_PICKER_PRE_SELECTION_URIS = null; val a49: EXTRA_PICK_IMAGES_HIGHLIGHT_ALBUM = null; val a50: HighlightAlbumParams = null; val a51: setHighlightAlbumParams = null; val a52: QUERY_ARG_LATEST_SELECTION_ONLY = null; val a53: photo = null; val a54: picker = null; val a55: media = null; val a56: image = null; val a57: video = null; val a58: selected = null; val a59: partial = null; val a60: access = null; val a61: android = null; val a62: androidx = null; val a63: photopicker = null; val a64: maxItems = null; val a65: defaultTab = null; val a66: mediaType = null; val a67: accentColor = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "registerForActivityResult", "null", "val", "takePersistableUriPermission", "null", "val", "FLAG_GRANT_READ_URI_PERMISSION", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: EmbeddedPhotoPicker = null; val a1: EmbeddedPhotoPickerFeatureInfo = null; val a2: EmbeddedPhotoPickerSession = null; val a3: setMaxItems = null; val a4: setHighlightSearchResultsParams = null; val a5: HighlightSearchResultsParams = null; val a6: getHighlightAlbumParams = null; val a7: SelectedPhotosAccess = null; val a8: PartialPhotoAccess = null; val a9: PhotoPickerAvailable = null; val a10: pickVisualMedia = null; val a11: visualMediaType = null; val a12: orderedSelection = null; val a13: preselectedUris = null; val a14: preSelectionUris = null; val a15: latestSelectionOnly = null; val a16: TAB_ALBUMS = null; val a17: TAB_IMAGES = null; val a18: TAB_UNSET = null; val a19: NAV_TAB_PHOTOS = null; val a20: build = null; val a21: launch = null; val a22: registerForActivityResult = null; val a23: takePersistableUriPermission = null; val a24: FLAG_GRANT_READ_URI_PERMISSION = null; val a25: photo = null; val a26: picker = null; val a27: media = null; val a28: image = null; val a29: video = null; val a30: selected = null; val a31: partial = null; val a32: access = null; val a33: android = null; val a34: androidx = null; val a35: photopicker = null; val a36: maxItems = null; val a37: defaultTab = null; val a38: mediaType = null; val a39: accentColor = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: EmbeddedPhotoPicker = null; val a1: EmbeddedPhotoPickerFeatureInfo = null; val a2: EmbeddedPhotoPickerSession = null; val a3: setMaxItems = null; val a4: setHighlightSearchResultsParams = null; val a5: HighlightSearchResultsParams = null; val a6: getHighlightAlbumParams = null; val a7: SelectedPhotosAccess = null; val a8: PartialPhotoAccess = null; val a9: PhotoPickerAvailable = null; val a10: pickVisualMedia = null; val a11: visualMediaType = null; val a12: orderedSelection = null; val a13: preselectedUris = null; val a14: preSelectionUris = null; val a15: latestSelectionOnly = null; val a16: TAB_ALBUMS = null; val a17: TAB_IMAGES = null; val a18: TAB_UNSET = null; val a19: NAV_TAB_PHOTOS = null; val a20: build = null; val a21: launch = null; val a22: registerForActivityResult = null; val a23: takePersistableUriPermission = null; val a24: FLAG_GRANT_READ_URI_PERMISSION = null; val a25: photo = null; val a26: picker = null; val a27: media = null; val a28: image = null; val a29: video = null; val a30: selected = null; val a31: partial = null; val a32: access = null; val a33: android = null; val a34: androidx = null; val a35: photopicker = null; val a36: maxItems = null; val a37: defaultTab = null; val a38: mediaType = null; val a39: accentColor = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun photopicker400JsSwiftGroovyObjc() {
        // v0.1.400 photopicker audit: JS window dyes as before and PickVisualMediaRequest stays plain, Swift PickVisualMediaRequest stays plain, Groovy ACTION_PICK_IMAGES dyes, ObjC PickVisualMediaRequest stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = PickVisualMediaRequest; const a1 = isPhotoPickerAvailable; const a2 = READ_MEDIA_VISUAL_USER_SELECTED; const a3 = photo; const a4 = picker; const a5 = media; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PickVisualMediaRequest; const a1 = isPhotoPickerAvailable; const a2 = READ_MEDIA_VISUAL_USER_SELECTED; const a3 = photo; const a4 = picker; const a5 = media; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = PickVisualMediaRequest; const a1 = isPhotoPickerAvailable; const a2 = READ_MEDIA_VISUAL_USER_SELECTED; const a3 = photo; const a4 = picker; const a5 = media; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PickVisualMediaRequest; const a1 = isPhotoPickerAvailable; const a2 = READ_MEDIA_VISUAL_USER_SELECTED; const a3 = photo; const a4 = picker; const a5 = media; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: PickVisualMediaRequest = x; let a1: isPhotoPickerAvailable = x; let a2: READ_MEDIA_VISUAL_USER_SELECTED = x; let a3: photo = x; let a4: picker = x; let a5: media = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PickVisualMediaRequest = x; let a1: isPhotoPickerAvailable = x; let a2: READ_MEDIA_VISUAL_USER_SELECTED = x; let a3: photo = x; let a4: picker = x; let a5: media = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: PickVisualMediaRequest = x; let a1: isPhotoPickerAvailable = x; let a2: READ_MEDIA_VISUAL_USER_SELECTED = x; let a3: photo = x; let a4: picker = x; let a5: media = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PickVisualMediaRequest = x; let a1: isPhotoPickerAvailable = x; let a2: READ_MEDIA_VISUAL_USER_SELECTED = x; let a3: photo = x; let a4: picker = x; let a5: media = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "PHPickerConfiguration", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: PickVisualMediaRequest = x; var a1: isPhotoPickerAvailable = x; var a2: PHPickerViewController = x; var a3: PHPickerConfiguration = x; var a4: photo = x; var a5: picker = x; var a6: media = x; var a7: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PickVisualMediaRequest = x; var a1: isPhotoPickerAvailable = x; var a2: PHPickerViewController = x; var a3: PHPickerConfiguration = x; var a4: photo = x; var a5: picker = x; var a6: media = x; var a7: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "PHPickerConfiguration", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: PickVisualMediaRequest = x; var a1: isPhotoPickerAvailable = x; var a2: PHPickerViewController = x; var a3: PHPickerConfiguration = x; var a4: photo = x; var a5: picker = x; var a6: media = x; var a7: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PickVisualMediaRequest = x; var a1: isPhotoPickerAvailable = x; var a2: PHPickerViewController = x; var a3: PHPickerConfiguration = x; var a4: photo = x; var a5: picker = x; var a6: media = x; var a7: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("PickVisualMediaRequest", "null", "PickMultipleVisualMedia", "null", "PickVisualMedia", "null", "ActivityResultContracts", "null", "PhotoPicker", "null", "VisualMediaType", "null", "ImageOnly", "null", "VideoOnly", "null", "ImageAndVideo", "null", "SingleMimeType", "null", "MultipleMimeTypes", "null", "MediaStore", "null", "READ_MEDIA_VISUAL_USER_SELECTED", "null", "READ_MEDIA_IMAGES", "null", "READ_MEDIA_VIDEO", "null", "isPhotoPickerAvailable", "null", "ACTION_PICK_IMAGES", "null", "EXTRA_PICK_IMAGES_MAX", "null", "EXTRA_PICK_IMAGES_IN_ORDER", "null", "EXTRA_PICK_IMAGES_LAUNCH_TAB", "null", "EXTRA_PICK_IMAGES_ACCENT_COLOR", "null", "PICK_IMAGES_TAB_ALBUMS", "null", "PICK_IMAGES_TAB_IMAGES", "null", "EXTRA_MEDIA_CAPABILITIES", "null", "ApplicationMediaCapabilities", "null", "PickerMediaColumns", "null", "getPickImagesMaxLimit", "null", "DefaultTab", "null", "PhotosTab", "null", "AlbumsTab", "null", "MediaCapabilities", "null", "setMediaType", "null", "setOrderedSelection", "null", "setDefaultTab", "null", "setAccentColor", "null", "getMaxItems", "null", "isOrderedSelection", "null", "getMediaType", "null", "getDefaultTab", "null", "ACTION_SYSTEM_FALLBACK_PICK_IMAGES", "null", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX", "null", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_IN_ORDER", "null", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_LAUNCH_TAB", "null", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_ACCENT_COLOR", "null", "setMediaCapabilitiesForTranscoding", "null", "getMediaCapabilitiesForTranscoding", "null", "isCustomAccentColorApplied", "null", "getAccentColor", "null", "EXTRA_PICKER_PRE_SELECTION_URIS", "null", "EXTRA_PICK_IMAGES_HIGHLIGHT_ALBUM", "null", "HighlightAlbumParams", "null", "setHighlightAlbumParams", "null", "QUERY_ARG_LATEST_SELECTION_ONLY", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("PickVisualMediaRequest a0 = null; PickMultipleVisualMedia a1 = null; PickVisualMedia a2 = null; ActivityResultContracts a3 = null; PhotoPicker a4 = null; VisualMediaType a5 = null; ImageOnly a6 = null; VideoOnly a7 = null; ImageAndVideo a8 = null; SingleMimeType a9 = null; MultipleMimeTypes a10 = null; MediaStore a11 = null; READ_MEDIA_VISUAL_USER_SELECTED a12 = null; READ_MEDIA_IMAGES a13 = null; READ_MEDIA_VIDEO a14 = null; isPhotoPickerAvailable a15 = null; ACTION_PICK_IMAGES a16 = null; EXTRA_PICK_IMAGES_MAX a17 = null; EXTRA_PICK_IMAGES_IN_ORDER a18 = null; EXTRA_PICK_IMAGES_LAUNCH_TAB a19 = null; EXTRA_PICK_IMAGES_ACCENT_COLOR a20 = null; PICK_IMAGES_TAB_ALBUMS a21 = null; PICK_IMAGES_TAB_IMAGES a22 = null; EXTRA_MEDIA_CAPABILITIES a23 = null; ApplicationMediaCapabilities a24 = null; PickerMediaColumns a25 = null; getPickImagesMaxLimit a26 = null; DefaultTab a27 = null; PhotosTab a28 = null; AlbumsTab a29 = null; MediaCapabilities a30 = null; setMediaType a31 = null; setOrderedSelection a32 = null; setDefaultTab a33 = null; setAccentColor a34 = null; getMaxItems a35 = null; isOrderedSelection a36 = null; getMediaType a37 = null; getDefaultTab a38 = null; ACTION_SYSTEM_FALLBACK_PICK_IMAGES a39 = null; EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX a40 = null; EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_IN_ORDER a41 = null; EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_LAUNCH_TAB a42 = null; EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_ACCENT_COLOR a43 = null; setMediaCapabilitiesForTranscoding a44 = null; getMediaCapabilitiesForTranscoding a45 = null; isCustomAccentColorApplied a46 = null; getAccentColor a47 = null; EXTRA_PICKER_PRE_SELECTION_URIS a48 = null; EXTRA_PICK_IMAGES_HIGHLIGHT_ALBUM a49 = null; HighlightAlbumParams a50 = null; setHighlightAlbumParams a51 = null; QUERY_ARG_LATEST_SELECTION_ONLY a52 = null; photo a53 = null; picker a54 = null; media a55 = null; image a56 = null; video a57 = null; selected a58 = null; partial a59 = null; access a60 = null; android a61 = null; androidx a62 = null; photopicker a63 = null; maxItems a64 = null; defaultTab a65 = null; mediaType a66 = null; accentColor a67 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("PickVisualMediaRequest a0 = null; PickMultipleVisualMedia a1 = null; PickVisualMedia a2 = null; ActivityResultContracts a3 = null; PhotoPicker a4 = null; VisualMediaType a5 = null; ImageOnly a6 = null; VideoOnly a7 = null; ImageAndVideo a8 = null; SingleMimeType a9 = null; MultipleMimeTypes a10 = null; MediaStore a11 = null; READ_MEDIA_VISUAL_USER_SELECTED a12 = null; READ_MEDIA_IMAGES a13 = null; READ_MEDIA_VIDEO a14 = null; isPhotoPickerAvailable a15 = null; ACTION_PICK_IMAGES a16 = null; EXTRA_PICK_IMAGES_MAX a17 = null; EXTRA_PICK_IMAGES_IN_ORDER a18 = null; EXTRA_PICK_IMAGES_LAUNCH_TAB a19 = null; EXTRA_PICK_IMAGES_ACCENT_COLOR a20 = null; PICK_IMAGES_TAB_ALBUMS a21 = null; PICK_IMAGES_TAB_IMAGES a22 = null; EXTRA_MEDIA_CAPABILITIES a23 = null; ApplicationMediaCapabilities a24 = null; PickerMediaColumns a25 = null; getPickImagesMaxLimit a26 = null; DefaultTab a27 = null; PhotosTab a28 = null; AlbumsTab a29 = null; MediaCapabilities a30 = null; setMediaType a31 = null; setOrderedSelection a32 = null; setDefaultTab a33 = null; setAccentColor a34 = null; getMaxItems a35 = null; isOrderedSelection a36 = null; getMediaType a37 = null; getDefaultTab a38 = null; ACTION_SYSTEM_FALLBACK_PICK_IMAGES a39 = null; EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX a40 = null; EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_IN_ORDER a41 = null; EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_LAUNCH_TAB a42 = null; EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_ACCENT_COLOR a43 = null; setMediaCapabilitiesForTranscoding a44 = null; getMediaCapabilitiesForTranscoding a45 = null; isCustomAccentColorApplied a46 = null; getAccentColor a47 = null; EXTRA_PICKER_PRE_SELECTION_URIS a48 = null; EXTRA_PICK_IMAGES_HIGHLIGHT_ALBUM a49 = null; HighlightAlbumParams a50 = null; setHighlightAlbumParams a51 = null; QUERY_ARG_LATEST_SELECTION_ONLY a52 = null; photo a53 = null; picker a54 = null; media a55 = null; image a56 = null; video a57 = null; selected a58 = null; partial a59 = null; access a60 = null; android a61 = null; androidx a62 = null; photopicker a63 = null; maxItems a64 = null; defaultTab a65 = null; mediaType a66 = null; accentColor a67 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "registerForActivityResult", "null", "takePersistableUriPermission", "null", "FLAG_GRANT_READ_URI_PERMISSION", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("EmbeddedPhotoPicker a0 = null; EmbeddedPhotoPickerFeatureInfo a1 = null; EmbeddedPhotoPickerSession a2 = null; setMaxItems a3 = null; setHighlightSearchResultsParams a4 = null; HighlightSearchResultsParams a5 = null; getHighlightAlbumParams a6 = null; SelectedPhotosAccess a7 = null; PartialPhotoAccess a8 = null; PhotoPickerAvailable a9 = null; pickVisualMedia a10 = null; visualMediaType a11 = null; orderedSelection a12 = null; preselectedUris a13 = null; preSelectionUris a14 = null; latestSelectionOnly a15 = null; TAB_ALBUMS a16 = null; TAB_IMAGES a17 = null; TAB_UNSET a18 = null; NAV_TAB_PHOTOS a19 = null; build a20 = null; launch a21 = null; registerForActivityResult a22 = null; takePersistableUriPermission a23 = null; FLAG_GRANT_READ_URI_PERMISSION a24 = null; photo a25 = null; picker a26 = null; media a27 = null; image a28 = null; video a29 = null; selected a30 = null; partial a31 = null; access a32 = null; android a33 = null; androidx a34 = null; photopicker a35 = null; maxItems a36 = null; defaultTab a37 = null; mediaType a38 = null; accentColor a39 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("EmbeddedPhotoPicker a0 = null; EmbeddedPhotoPickerFeatureInfo a1 = null; EmbeddedPhotoPickerSession a2 = null; setMaxItems a3 = null; setHighlightSearchResultsParams a4 = null; HighlightSearchResultsParams a5 = null; getHighlightAlbumParams a6 = null; SelectedPhotosAccess a7 = null; PartialPhotoAccess a8 = null; PhotoPickerAvailable a9 = null; pickVisualMedia a10 = null; visualMediaType a11 = null; orderedSelection a12 = null; preselectedUris a13 = null; preSelectionUris a14 = null; latestSelectionOnly a15 = null; TAB_ALBUMS a16 = null; TAB_IMAGES a17 = null; TAB_UNSET a18 = null; NAV_TAB_PHOTOS a19 = null; build a20 = null; launch a21 = null; registerForActivityResult a22 = null; takePersistableUriPermission a23 = null; FLAG_GRANT_READ_URI_PERMISSION a24 = null; photo a25 = null; picker a26 = null; media a27 = null; image a28 = null; video a29 = null; selected a30 = null; partial a31 = null; access a32 = null; android a33 = null; androidx a34 = null; photopicker a35 = null; maxItems a36 = null; defaultTab a37 = null; mediaType a38 = null; accentColor a39 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "PHPickerConfiguration", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("PickVisualMediaRequest *a0 = nil; isPhotoPickerAvailable *a1 = nil; PHPickerViewController *a2 = nil; PHPickerConfiguration *a3 = nil; photo *a4 = nil; picker *a5 = nil; media *a6 = nil; foundation *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("PickVisualMediaRequest *a0 = nil; isPhotoPickerAvailable *a1 = nil; PHPickerViewController *a2 = nil; PHPickerConfiguration *a3 = nil; photo *a4 = nil; picker *a5 = nil; media *a6 = nil; foundation *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "PHPickerConfiguration", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("PickVisualMediaRequest *a0 = nil; isPhotoPickerAvailable *a1 = nil; PHPickerViewController *a2 = nil; PHPickerConfiguration *a3 = nil; photo *a4 = nil; picker *a5 = nil; media *a6 = nil; foundation *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("PickVisualMediaRequest *a0 = nil; isPhotoPickerAvailable *a1 = nil; PHPickerViewController *a2 = nil; PHPickerConfiguration *a3 = nil; photo *a4 = nil; picker *a5 = nil; media *a6 = nil; foundation *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun photopicker400DartCsHtmlPythonConfirm() {
        // v0.1.400 photopicker audit: Dart ImagePicker dyes as before and PickVisualMediaRequest stays plain, C# FileOpenPicker dyes as before; HTML data-photopicker and photopicker dye as before, Python PickVisualMediaRequest stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "ImagePicker", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: PickVisualMediaRequest = x; var a1: isPhotoPickerAvailable = x; var a2: ImagePicker = x; var a3: photo = x; var a4: picker = x; var a5: media = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PickVisualMediaRequest = x; var a1: isPhotoPickerAvailable = x; var a2: ImagePicker = x; var a3: photo = x; var a4: picker = x; var a5: media = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "ImagePicker", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: PickVisualMediaRequest = x; var a1: isPhotoPickerAvailable = x; var a2: ImagePicker = x; var a3: photo = x; var a4: picker = x; var a5: media = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PickVisualMediaRequest = x; var a1: isPhotoPickerAvailable = x; var a2: ImagePicker = x; var a3: photo = x; var a4: picker = x; var a5: media = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("PickVisualMediaRequest a0 = null; isPhotoPickerAvailable a1 = null; FileOpenPicker a2 = null; photo a3 = null; picker a4 = null; media a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PickVisualMediaRequest a0 = null; isPhotoPickerAvailable a1 = null; FileOpenPicker a2 = null; photo a3 = null; picker a4 = null; media a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("PickVisualMediaRequest a0 = null; isPhotoPickerAvailable a1 = null; FileOpenPicker a2 = null; photo a3 = null; picker a4 = null; media a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PickVisualMediaRequest a0 = null; isPhotoPickerAvailable a1 = null; FileOpenPicker a2 = null; photo a3 = null; picker a4 = null; media a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-photopicker", "photopicker", "</div", "<script", "</script"),
            keywords("<div data-photopicker=\"photo\" photopicker=\"x\"></div><script>const a = photopicker;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"photo\"", "\"x\""),
            strings("<div data-photopicker=\"photo\" photopicker=\"x\"></div><script>const a = photopicker;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-photopicker", "photopicker", "</div", "<script", "</script"),
            keywords("<div data-photopicker=\"photo\" photopicker=\"x\"></div><script>const a = photopicker;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"photo\"", "\"x\""),
            strings("<div data-photopicker=\"photo\" photopicker=\"x\"></div><script>const a = photopicker;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = PickVisualMediaRequest\nb = isPhotoPickerAvailable\nc = photo\nd = picker\ne = media\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PickVisualMediaRequest\nb = isPhotoPickerAvailable\nc = photo\nd = picker\ne = media\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = PickVisualMediaRequest\nb = isPhotoPickerAvailable\nc = photo\nd = picker\ne = media\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PickVisualMediaRequest\nb = isPhotoPickerAvailable\nc = photo\nd = picker\ne = media\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: PhotoPickerScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PhotoPickerScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 400\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 400\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 400\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 400\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = PhotoPickerScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PhotoPickerScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 400; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 400; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 400\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 400\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 400\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 400\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 400; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 400; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 400; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 400; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: PhotoPickerScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PhotoPickerScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 400\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 400\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 400\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 400\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = PhotoPickerScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PhotoPickerScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 400; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 400; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 400\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 400\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 400\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 400\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 400; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 400; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 400; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 400; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("PhotoPickerScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PhotoPickerScreen true", SyntaxLanguage.PLAIN)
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
            keywords("PhotoPickerScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PhotoPickerScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
