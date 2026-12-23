package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageWallDeepTest: walldeep audit tests
 * in v0.1.446 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageWallDeepTest {

    @Test
    fun walldeep446KotlinJavaScala() {
        // v0.1.446 walldeep audit: Kotlin setWallpaper and getAllColors, Java setWallpaper, Scala setWallpaper, WallpaperManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "WallpaperManager", "val", "WallpaperService", "val", "WallpaperInfo", "val", "WallpaperColors", "val", "WallpaperDescription", "val", "WallpaperInstance", "val", "OnColorsChangedListener", "val", "FLAG_LOCK", "val", "FLAG_SYSTEM", "val", "setBitmap", "val", "getWallpaperColors", "val", "onCreateEngine", "val", "onVisibilityChanged", "val", "onTouchEvent", "val", "val", "setContent", "val", "getTitle", "val", "setWallpaper", "val", "getAllColors", "val", "setFixedSizeAllowed", "val", "getDisplayContext", "val", "WallpaperPickerActivity", "val", "LiveWallpaperActivity", "val", "SetWallpaperActivity", "val", "loadXmlMetaData", "val", "getXmlMetaData", "val", "setThumbnail", "val", "setContextUri", "val", "setContextDescription", "val", "setShowMetadataInPreview", "val", "getContent", "val", "getThumbnail", "val", "setComponent", "val", "setShowForAllUsers", "val", "getZoom", "val", "getMinimumWidth", "val", "getMinimumHeight", "val", "READ_WALLPAPER_INTERNAL", "val", "MuzeiArtProvider", "val", "MuzeiContract", "val", "IDesktopWallpaper", "val", "SetWallpaper", "val", "GetWallpaper", "val", "GetMonitorDevicePathAt", "val", "GetMonitorDevicePathCount", "val", "GetMonitorRECT", "val", "SetBackgroundColor", "val", "GetBackgroundColor", "val", "SetPosition", "val", "GetPosition", "val", "SetSlideshow", "val", "GetSlideshow", "val", "SetSlideshowOptions", "val", "GetSlideshowOptions", "val", "AdvanceSlideshow", "val", "DESKTOP_WALLPAPER_POSITION", "val", "DWPOS_CENTER", "val", "DWPOS_TILE", "val", "DWPOS_STRETCH", "val", "DWPOS_FIT", "val", "DWPOS_FILL", "val", "DWPOS_SPAN", "val", "DESKTOP_SLIDESHOW_OPTIONS", "val", "DSO_SHUFFLEIMAGES", "val", "DESKTOP_SLIDESHOW_DIRECTION", "val", "DSD_FORWARD", "val", "DSD_BACKWARD", "val", "DESKTOP_SLIDESHOW_STATE", "val", "DSS_ENABLED", "val", "DSS_SLIDESHOW", "val", "DSS_DISABLED_BY_REMOTE_SESSION", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: WallpaperManager = x; val a1: WallpaperService = x; val a2: WallpaperInfo = x; val a3: WallpaperColors = x; val a4: WallpaperDescription = x; val a5: WallpaperInstance = x; val a6: OnColorsChangedListener = x; val a7: FLAG_LOCK = x; val a8: FLAG_SYSTEM = x; val a9: setBitmap = x; val a10: getWallpaperColors = x; val a11: onCreateEngine = x; val a12: onVisibilityChanged = x; val a13: onTouchEvent = x; val a14: getInstance = x; val a15: setContent = x; val a16: getTitle = x; val a17: setWallpaper = x; val a18: getAllColors = x; val a19: setFixedSizeAllowed = x; val a20: getDisplayContext = x; val a21: WallpaperPickerActivity = x; val a22: LiveWallpaperActivity = x; val a23: SetWallpaperActivity = x; val a24: loadXmlMetaData = x; val a25: getXmlMetaData = x; val a26: setThumbnail = x; val a27: setContextUri = x; val a28: setContextDescription = x; val a29: setShowMetadataInPreview = x; val a30: getContent = x; val a31: getThumbnail = x; val a32: setComponent = x; val a33: setShowForAllUsers = x; val a34: getZoom = x; val a35: getMinimumWidth = x; val a36: getMinimumHeight = x; val a37: READ_WALLPAPER_INTERNAL = x; val a38: MuzeiArtProvider = x; val a39: MuzeiContract = x; val a40: IDesktopWallpaper = x; val a41: SetWallpaper = x; val a42: GetWallpaper = x; val a43: GetMonitorDevicePathAt = x; val a44: GetMonitorDevicePathCount = x; val a45: GetMonitorRECT = x; val a46: SetBackgroundColor = x; val a47: GetBackgroundColor = x; val a48: SetPosition = x; val a49: GetPosition = x; val a50: SetSlideshow = x; val a51: GetSlideshow = x; val a52: SetSlideshowOptions = x; val a53: GetSlideshowOptions = x; val a54: AdvanceSlideshow = x; val a55: DESKTOP_WALLPAPER_POSITION = x; val a56: DWPOS_CENTER = x; val a57: DWPOS_TILE = x; val a58: DWPOS_STRETCH = x; val a59: DWPOS_FIT = x; val a60: DWPOS_FILL = x; val a61: DWPOS_SPAN = x; val a62: DESKTOP_SLIDESHOW_OPTIONS = x; val a63: DSO_SHUFFLEIMAGES = x; val a64: DESKTOP_SLIDESHOW_DIRECTION = x; val a65: DSD_FORWARD = x; val a66: DSD_BACKWARD = x; val a67: DESKTOP_SLIDESHOW_STATE = x; val a68: DSS_ENABLED = x; val a69: DSS_SLIDESHOW = x; val a70: DSS_DISABLED_BY_REMOTE_SESSION = x; val a71: wallpaperManager = x; val a72: liveWallpaper = x; val a73: Engine = x; val a74: android = x; val a75: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WallpaperManager = x; val a1: WallpaperService = x; val a2: WallpaperInfo = x; val a3: WallpaperColors = x; val a4: WallpaperDescription = x; val a5: WallpaperInstance = x; val a6: OnColorsChangedListener = x; val a7: FLAG_LOCK = x; val a8: FLAG_SYSTEM = x; val a9: setBitmap = x; val a10: getWallpaperColors = x; val a11: onCreateEngine = x; val a12: onVisibilityChanged = x; val a13: onTouchEvent = x; val a14: getInstance = x; val a15: setContent = x; val a16: getTitle = x; val a17: setWallpaper = x; val a18: getAllColors = x; val a19: setFixedSizeAllowed = x; val a20: getDisplayContext = x; val a21: WallpaperPickerActivity = x; val a22: LiveWallpaperActivity = x; val a23: SetWallpaperActivity = x; val a24: loadXmlMetaData = x; val a25: getXmlMetaData = x; val a26: setThumbnail = x; val a27: setContextUri = x; val a28: setContextDescription = x; val a29: setShowMetadataInPreview = x; val a30: getContent = x; val a31: getThumbnail = x; val a32: setComponent = x; val a33: setShowForAllUsers = x; val a34: getZoom = x; val a35: getMinimumWidth = x; val a36: getMinimumHeight = x; val a37: READ_WALLPAPER_INTERNAL = x; val a38: MuzeiArtProvider = x; val a39: MuzeiContract = x; val a40: IDesktopWallpaper = x; val a41: SetWallpaper = x; val a42: GetWallpaper = x; val a43: GetMonitorDevicePathAt = x; val a44: GetMonitorDevicePathCount = x; val a45: GetMonitorRECT = x; val a46: SetBackgroundColor = x; val a47: GetBackgroundColor = x; val a48: SetPosition = x; val a49: GetPosition = x; val a50: SetSlideshow = x; val a51: GetSlideshow = x; val a52: SetSlideshowOptions = x; val a53: GetSlideshowOptions = x; val a54: AdvanceSlideshow = x; val a55: DESKTOP_WALLPAPER_POSITION = x; val a56: DWPOS_CENTER = x; val a57: DWPOS_TILE = x; val a58: DWPOS_STRETCH = x; val a59: DWPOS_FIT = x; val a60: DWPOS_FILL = x; val a61: DWPOS_SPAN = x; val a62: DESKTOP_SLIDESHOW_OPTIONS = x; val a63: DSO_SHUFFLEIMAGES = x; val a64: DESKTOP_SLIDESHOW_DIRECTION = x; val a65: DSD_FORWARD = x; val a66: DSD_BACKWARD = x; val a67: DESKTOP_SLIDESHOW_STATE = x; val a68: DSS_ENABLED = x; val a69: DSS_SLIDESHOW = x; val a70: DSS_DISABLED_BY_REMOTE_SESSION = x; val a71: wallpaperManager = x; val a72: liveWallpaper = x; val a73: Engine = x; val a74: android = x; val a75: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "clearWallpaper", "val", "getDrawable", "val", "peekDrawable", "val", "loadLabel", "val", "loadIcon", "val", "getComponent", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "getPackageName", "val", "getServiceName", "val", "loadThumbnail", "val", "supportsMultipleDisplays", "val", "val", "val", "true"),
            keywords("val a0: wallpaper = x; val a1: liveWallpaper = x; val a2: Engine = x; val a3: getId = x; val a4: getInfo = x; val a5: setId = x; val a6: thumbnail = x; val a7: author = x; val a8: settingsActivity = x; val a9: getWallpaperInstance = x; val a10: clearWallpaper = x; val a11: getDrawable = x; val a12: peekDrawable = x; val a13: loadLabel = x; val a14: loadIcon = x; val a15: getComponent = x; val a16: CREATOR = x; val a17: describeContents = x; val a18: writeToParcel = x; val a19: android = x; val a20: androidx = x; val a21: Muzei = x; val a22: Artwork = x; val a23: ProviderContract = x; val a24: setDesktopImageURL = x; val a25: desktopImageURL = x; val a26: WallpaperManagerPlus = x; val a27: setLiveWallpaper = x; val a28: NSWorkspace = x; val a29: getPackageName = x; val a30: getServiceName = x; val a31: loadThumbnail = x; val a32: supportsMultipleDisplays = x; val a33: contextDescription = x; val a34: showMetadataInPreview = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: wallpaper = x; val a1: liveWallpaper = x; val a2: Engine = x; val a3: getId = x; val a4: getInfo = x; val a5: setId = x; val a6: thumbnail = x; val a7: author = x; val a8: settingsActivity = x; val a9: getWallpaperInstance = x; val a10: clearWallpaper = x; val a11: getDrawable = x; val a12: peekDrawable = x; val a13: loadLabel = x; val a14: loadIcon = x; val a15: getComponent = x; val a16: CREATOR = x; val a17: describeContents = x; val a18: writeToParcel = x; val a19: android = x; val a20: androidx = x; val a21: Muzei = x; val a22: Artwork = x; val a23: ProviderContract = x; val a24: setDesktopImageURL = x; val a25: desktopImageURL = x; val a26: WallpaperManagerPlus = x; val a27: setLiveWallpaper = x; val a28: NSWorkspace = x; val a29: getPackageName = x; val a30: getServiceName = x; val a31: loadThumbnail = x; val a32: supportsMultipleDisplays = x; val a33: contextDescription = x; val a34: showMetadataInPreview = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("WallpaperManager", "null", "WallpaperService", "null", "WallpaperInfo", "null", "WallpaperColors", "null", "WallpaperDescription", "null", "WallpaperInstance", "null", "OnColorsChangedListener", "null", "FLAG_LOCK", "null", "FLAG_SYSTEM", "null", "setBitmap", "null", "getWallpaperColors", "null", "onCreateEngine", "null", "onVisibilityChanged", "null", "onTouchEvent", "null", "null", "setContent", "null", "getTitle", "null", "setWallpaper", "null", "getAllColors", "null", "setFixedSizeAllowed", "null", "getDisplayContext", "null", "WallpaperPickerActivity", "null", "LiveWallpaperActivity", "null", "SetWallpaperActivity", "null", "loadXmlMetaData", "null", "getXmlMetaData", "null", "setThumbnail", "null", "setContextUri", "null", "setContextDescription", "null", "setShowMetadataInPreview", "null", "getContent", "null", "getThumbnail", "null", "setComponent", "null", "setShowForAllUsers", "null", "getZoom", "null", "getMinimumWidth", "null", "getMinimumHeight", "null", "READ_WALLPAPER_INTERNAL", "null", "MuzeiArtProvider", "null", "MuzeiContract", "null", "IDesktopWallpaper", "null", "SetWallpaper", "null", "GetWallpaper", "null", "GetMonitorDevicePathAt", "null", "GetMonitorDevicePathCount", "null", "GetMonitorRECT", "null", "SetBackgroundColor", "null", "GetBackgroundColor", "null", "SetPosition", "null", "GetPosition", "null", "SetSlideshow", "null", "GetSlideshow", "null", "SetSlideshowOptions", "null", "GetSlideshowOptions", "null", "AdvanceSlideshow", "null", "DESKTOP_WALLPAPER_POSITION", "null", "DWPOS_CENTER", "null", "DWPOS_TILE", "null", "DWPOS_STRETCH", "null", "DWPOS_FIT", "null", "DWPOS_FILL", "null", "DWPOS_SPAN", "null", "DESKTOP_SLIDESHOW_OPTIONS", "null", "DSO_SHUFFLEIMAGES", "null", "DESKTOP_SLIDESHOW_DIRECTION", "null", "DSD_FORWARD", "null", "DSD_BACKWARD", "null", "DESKTOP_SLIDESHOW_STATE", "null", "DSS_ENABLED", "null", "DSS_SLIDESHOW", "null", "DSS_DISABLED_BY_REMOTE_SESSION", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("WallpaperManager a0 = null; WallpaperService a1 = null; WallpaperInfo a2 = null; WallpaperColors a3 = null; WallpaperDescription a4 = null; WallpaperInstance a5 = null; OnColorsChangedListener a6 = null; FLAG_LOCK a7 = null; FLAG_SYSTEM a8 = null; setBitmap a9 = null; getWallpaperColors a10 = null; onCreateEngine a11 = null; onVisibilityChanged a12 = null; onTouchEvent a13 = null; getInstance a14 = null; setContent a15 = null; getTitle a16 = null; setWallpaper a17 = null; getAllColors a18 = null; setFixedSizeAllowed a19 = null; getDisplayContext a20 = null; WallpaperPickerActivity a21 = null; LiveWallpaperActivity a22 = null; SetWallpaperActivity a23 = null; loadXmlMetaData a24 = null; getXmlMetaData a25 = null; setThumbnail a26 = null; setContextUri a27 = null; setContextDescription a28 = null; setShowMetadataInPreview a29 = null; getContent a30 = null; getThumbnail a31 = null; setComponent a32 = null; setShowForAllUsers a33 = null; getZoom a34 = null; getMinimumWidth a35 = null; getMinimumHeight a36 = null; READ_WALLPAPER_INTERNAL a37 = null; MuzeiArtProvider a38 = null; MuzeiContract a39 = null; IDesktopWallpaper a40 = null; SetWallpaper a41 = null; GetWallpaper a42 = null; GetMonitorDevicePathAt a43 = null; GetMonitorDevicePathCount a44 = null; GetMonitorRECT a45 = null; SetBackgroundColor a46 = null; GetBackgroundColor a47 = null; SetPosition a48 = null; GetPosition a49 = null; SetSlideshow a50 = null; GetSlideshow a51 = null; SetSlideshowOptions a52 = null; GetSlideshowOptions a53 = null; AdvanceSlideshow a54 = null; DESKTOP_WALLPAPER_POSITION a55 = null; DWPOS_CENTER a56 = null; DWPOS_TILE a57 = null; DWPOS_STRETCH a58 = null; DWPOS_FIT a59 = null; DWPOS_FILL a60 = null; DWPOS_SPAN a61 = null; DESKTOP_SLIDESHOW_OPTIONS a62 = null; DSO_SHUFFLEIMAGES a63 = null; DESKTOP_SLIDESHOW_DIRECTION a64 = null; DSD_FORWARD a65 = null; DSD_BACKWARD a66 = null; DESKTOP_SLIDESHOW_STATE a67 = null; DSS_ENABLED a68 = null; DSS_SLIDESHOW a69 = null; DSS_DISABLED_BY_REMOTE_SESSION a70 = null; wallpaperManager a71 = null; liveWallpaper a72 = null; Engine a73 = null; android a74 = null; androidx a75 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("WallpaperManager a0 = null; WallpaperService a1 = null; WallpaperInfo a2 = null; WallpaperColors a3 = null; WallpaperDescription a4 = null; WallpaperInstance a5 = null; OnColorsChangedListener a6 = null; FLAG_LOCK a7 = null; FLAG_SYSTEM a8 = null; setBitmap a9 = null; getWallpaperColors a10 = null; onCreateEngine a11 = null; onVisibilityChanged a12 = null; onTouchEvent a13 = null; getInstance a14 = null; setContent a15 = null; getTitle a16 = null; setWallpaper a17 = null; getAllColors a18 = null; setFixedSizeAllowed a19 = null; getDisplayContext a20 = null; WallpaperPickerActivity a21 = null; LiveWallpaperActivity a22 = null; SetWallpaperActivity a23 = null; loadXmlMetaData a24 = null; getXmlMetaData a25 = null; setThumbnail a26 = null; setContextUri a27 = null; setContextDescription a28 = null; setShowMetadataInPreview a29 = null; getContent a30 = null; getThumbnail a31 = null; setComponent a32 = null; setShowForAllUsers a33 = null; getZoom a34 = null; getMinimumWidth a35 = null; getMinimumHeight a36 = null; READ_WALLPAPER_INTERNAL a37 = null; MuzeiArtProvider a38 = null; MuzeiContract a39 = null; IDesktopWallpaper a40 = null; SetWallpaper a41 = null; GetWallpaper a42 = null; GetMonitorDevicePathAt a43 = null; GetMonitorDevicePathCount a44 = null; GetMonitorRECT a45 = null; SetBackgroundColor a46 = null; GetBackgroundColor a47 = null; SetPosition a48 = null; GetPosition a49 = null; SetSlideshow a50 = null; GetSlideshow a51 = null; SetSlideshowOptions a52 = null; GetSlideshowOptions a53 = null; AdvanceSlideshow a54 = null; DESKTOP_WALLPAPER_POSITION a55 = null; DWPOS_CENTER a56 = null; DWPOS_TILE a57 = null; DWPOS_STRETCH a58 = null; DWPOS_FIT a59 = null; DWPOS_FILL a60 = null; DWPOS_SPAN a61 = null; DESKTOP_SLIDESHOW_OPTIONS a62 = null; DSO_SHUFFLEIMAGES a63 = null; DESKTOP_SLIDESHOW_DIRECTION a64 = null; DSD_FORWARD a65 = null; DSD_BACKWARD a66 = null; DESKTOP_SLIDESHOW_STATE a67 = null; DSS_ENABLED a68 = null; DSS_SLIDESHOW a69 = null; DSS_DISABLED_BY_REMOTE_SESSION a70 = null; wallpaperManager a71 = null; liveWallpaper a72 = null; Engine a73 = null; android a74 = null; androidx a75 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "clearWallpaper", "null", "getDrawable", "null", "peekDrawable", "null", "loadLabel", "null", "loadIcon", "null", "getComponent", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "getPackageName", "null", "getServiceName", "null", "loadThumbnail", "null", "supportsMultipleDisplays", "null", "null", "null", "boolean", "true"),
            keywords("wallpaper a0 = null; liveWallpaper a1 = null; Engine a2 = null; getId a3 = null; getInfo a4 = null; setId a5 = null; thumbnail a6 = null; author a7 = null; settingsActivity a8 = null; getWallpaperInstance a9 = null; clearWallpaper a10 = null; getDrawable a11 = null; peekDrawable a12 = null; loadLabel a13 = null; loadIcon a14 = null; getComponent a15 = null; CREATOR a16 = null; describeContents a17 = null; writeToParcel a18 = null; android a19 = null; androidx a20 = null; Muzei a21 = null; Artwork a22 = null; ProviderContract a23 = null; setDesktopImageURL a24 = null; desktopImageURL a25 = null; WallpaperManagerPlus a26 = null; setLiveWallpaper a27 = null; NSWorkspace a28 = null; getPackageName a29 = null; getServiceName a30 = null; loadThumbnail a31 = null; supportsMultipleDisplays a32 = null; contextDescription a33 = null; showMetadataInPreview a34 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("wallpaper a0 = null; liveWallpaper a1 = null; Engine a2 = null; getId a3 = null; getInfo a4 = null; setId a5 = null; thumbnail a6 = null; author a7 = null; settingsActivity a8 = null; getWallpaperInstance a9 = null; clearWallpaper a10 = null; getDrawable a11 = null; peekDrawable a12 = null; loadLabel a13 = null; loadIcon a14 = null; getComponent a15 = null; CREATOR a16 = null; describeContents a17 = null; writeToParcel a18 = null; android a19 = null; androidx a20 = null; Muzei a21 = null; Artwork a22 = null; ProviderContract a23 = null; setDesktopImageURL a24 = null; desktopImageURL a25 = null; WallpaperManagerPlus a26 = null; setLiveWallpaper a27 = null; NSWorkspace a28 = null; getPackageName a29 = null; getServiceName a30 = null; loadThumbnail a31 = null; supportsMultipleDisplays a32 = null; contextDescription a33 = null; showMetadataInPreview a34 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "WallpaperManager", "null", "val", "WallpaperService", "null", "val", "WallpaperInfo", "null", "val", "WallpaperColors", "null", "val", "WallpaperDescription", "null", "val", "WallpaperInstance", "null", "val", "OnColorsChangedListener", "null", "val", "FLAG_LOCK", "null", "val", "FLAG_SYSTEM", "null", "val", "setBitmap", "null", "val", "getWallpaperColors", "null", "val", "onCreateEngine", "null", "val", "onVisibilityChanged", "null", "val", "onTouchEvent", "null", "val", "null", "val", "setContent", "null", "val", "getTitle", "null", "val", "setWallpaper", "null", "val", "getAllColors", "null", "val", "setFixedSizeAllowed", "null", "val", "getDisplayContext", "null", "val", "WallpaperPickerActivity", "null", "val", "LiveWallpaperActivity", "null", "val", "SetWallpaperActivity", "null", "val", "loadXmlMetaData", "null", "val", "getXmlMetaData", "null", "val", "setThumbnail", "null", "val", "setContextUri", "null", "val", "setContextDescription", "null", "val", "setShowMetadataInPreview", "null", "val", "getContent", "null", "val", "getThumbnail", "null", "val", "setComponent", "null", "val", "setShowForAllUsers", "null", "val", "getZoom", "null", "val", "getMinimumWidth", "null", "val", "getMinimumHeight", "null", "val", "READ_WALLPAPER_INTERNAL", "null", "val", "MuzeiArtProvider", "null", "val", "MuzeiContract", "null", "val", "IDesktopWallpaper", "null", "val", "SetWallpaper", "null", "val", "GetWallpaper", "null", "val", "GetMonitorDevicePathAt", "null", "val", "GetMonitorDevicePathCount", "null", "val", "GetMonitorRECT", "null", "val", "SetBackgroundColor", "null", "val", "GetBackgroundColor", "null", "val", "SetPosition", "null", "val", "GetPosition", "null", "val", "SetSlideshow", "null", "val", "GetSlideshow", "null", "val", "SetSlideshowOptions", "null", "val", "GetSlideshowOptions", "null", "val", "AdvanceSlideshow", "null", "val", "DESKTOP_WALLPAPER_POSITION", "null", "val", "DWPOS_CENTER", "null", "val", "DWPOS_TILE", "null", "val", "DWPOS_STRETCH", "null", "val", "DWPOS_FIT", "null", "val", "DWPOS_FILL", "null", "val", "DWPOS_SPAN", "null", "val", "DESKTOP_SLIDESHOW_OPTIONS", "null", "val", "DSO_SHUFFLEIMAGES", "null", "val", "DESKTOP_SLIDESHOW_DIRECTION", "null", "val", "DSD_FORWARD", "null", "val", "DSD_BACKWARD", "null", "val", "DESKTOP_SLIDESHOW_STATE", "null", "val", "DSS_ENABLED", "null", "val", "DSS_SLIDESHOW", "null", "val", "DSS_DISABLED_BY_REMOTE_SESSION", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: WallpaperManager = null; val a1: WallpaperService = null; val a2: WallpaperInfo = null; val a3: WallpaperColors = null; val a4: WallpaperDescription = null; val a5: WallpaperInstance = null; val a6: OnColorsChangedListener = null; val a7: FLAG_LOCK = null; val a8: FLAG_SYSTEM = null; val a9: setBitmap = null; val a10: getWallpaperColors = null; val a11: onCreateEngine = null; val a12: onVisibilityChanged = null; val a13: onTouchEvent = null; val a14: getInstance = null; val a15: setContent = null; val a16: getTitle = null; val a17: setWallpaper = null; val a18: getAllColors = null; val a19: setFixedSizeAllowed = null; val a20: getDisplayContext = null; val a21: WallpaperPickerActivity = null; val a22: LiveWallpaperActivity = null; val a23: SetWallpaperActivity = null; val a24: loadXmlMetaData = null; val a25: getXmlMetaData = null; val a26: setThumbnail = null; val a27: setContextUri = null; val a28: setContextDescription = null; val a29: setShowMetadataInPreview = null; val a30: getContent = null; val a31: getThumbnail = null; val a32: setComponent = null; val a33: setShowForAllUsers = null; val a34: getZoom = null; val a35: getMinimumWidth = null; val a36: getMinimumHeight = null; val a37: READ_WALLPAPER_INTERNAL = null; val a38: MuzeiArtProvider = null; val a39: MuzeiContract = null; val a40: IDesktopWallpaper = null; val a41: SetWallpaper = null; val a42: GetWallpaper = null; val a43: GetMonitorDevicePathAt = null; val a44: GetMonitorDevicePathCount = null; val a45: GetMonitorRECT = null; val a46: SetBackgroundColor = null; val a47: GetBackgroundColor = null; val a48: SetPosition = null; val a49: GetPosition = null; val a50: SetSlideshow = null; val a51: GetSlideshow = null; val a52: SetSlideshowOptions = null; val a53: GetSlideshowOptions = null; val a54: AdvanceSlideshow = null; val a55: DESKTOP_WALLPAPER_POSITION = null; val a56: DWPOS_CENTER = null; val a57: DWPOS_TILE = null; val a58: DWPOS_STRETCH = null; val a59: DWPOS_FIT = null; val a60: DWPOS_FILL = null; val a61: DWPOS_SPAN = null; val a62: DESKTOP_SLIDESHOW_OPTIONS = null; val a63: DSO_SHUFFLEIMAGES = null; val a64: DESKTOP_SLIDESHOW_DIRECTION = null; val a65: DSD_FORWARD = null; val a66: DSD_BACKWARD = null; val a67: DESKTOP_SLIDESHOW_STATE = null; val a68: DSS_ENABLED = null; val a69: DSS_SLIDESHOW = null; val a70: DSS_DISABLED_BY_REMOTE_SESSION = null; val a71: wallpaperManager = null; val a72: liveWallpaper = null; val a73: Engine = null; val a74: android = null; val a75: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WallpaperManager = null; val a1: WallpaperService = null; val a2: WallpaperInfo = null; val a3: WallpaperColors = null; val a4: WallpaperDescription = null; val a5: WallpaperInstance = null; val a6: OnColorsChangedListener = null; val a7: FLAG_LOCK = null; val a8: FLAG_SYSTEM = null; val a9: setBitmap = null; val a10: getWallpaperColors = null; val a11: onCreateEngine = null; val a12: onVisibilityChanged = null; val a13: onTouchEvent = null; val a14: getInstance = null; val a15: setContent = null; val a16: getTitle = null; val a17: setWallpaper = null; val a18: getAllColors = null; val a19: setFixedSizeAllowed = null; val a20: getDisplayContext = null; val a21: WallpaperPickerActivity = null; val a22: LiveWallpaperActivity = null; val a23: SetWallpaperActivity = null; val a24: loadXmlMetaData = null; val a25: getXmlMetaData = null; val a26: setThumbnail = null; val a27: setContextUri = null; val a28: setContextDescription = null; val a29: setShowMetadataInPreview = null; val a30: getContent = null; val a31: getThumbnail = null; val a32: setComponent = null; val a33: setShowForAllUsers = null; val a34: getZoom = null; val a35: getMinimumWidth = null; val a36: getMinimumHeight = null; val a37: READ_WALLPAPER_INTERNAL = null; val a38: MuzeiArtProvider = null; val a39: MuzeiContract = null; val a40: IDesktopWallpaper = null; val a41: SetWallpaper = null; val a42: GetWallpaper = null; val a43: GetMonitorDevicePathAt = null; val a44: GetMonitorDevicePathCount = null; val a45: GetMonitorRECT = null; val a46: SetBackgroundColor = null; val a47: GetBackgroundColor = null; val a48: SetPosition = null; val a49: GetPosition = null; val a50: SetSlideshow = null; val a51: GetSlideshow = null; val a52: SetSlideshowOptions = null; val a53: GetSlideshowOptions = null; val a54: AdvanceSlideshow = null; val a55: DESKTOP_WALLPAPER_POSITION = null; val a56: DWPOS_CENTER = null; val a57: DWPOS_TILE = null; val a58: DWPOS_STRETCH = null; val a59: DWPOS_FIT = null; val a60: DWPOS_FILL = null; val a61: DWPOS_SPAN = null; val a62: DESKTOP_SLIDESHOW_OPTIONS = null; val a63: DSO_SHUFFLEIMAGES = null; val a64: DESKTOP_SLIDESHOW_DIRECTION = null; val a65: DSD_FORWARD = null; val a66: DSD_BACKWARD = null; val a67: DESKTOP_SLIDESHOW_STATE = null; val a68: DSS_ENABLED = null; val a69: DSS_SLIDESHOW = null; val a70: DSS_DISABLED_BY_REMOTE_SESSION = null; val a71: wallpaperManager = null; val a72: liveWallpaper = null; val a73: Engine = null; val a74: android = null; val a75: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "clearWallpaper", "null", "val", "getDrawable", "null", "val", "peekDrawable", "null", "val", "loadLabel", "null", "val", "loadIcon", "null", "val", "getComponent", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "getPackageName", "null", "val", "getServiceName", "null", "val", "loadThumbnail", "null", "val", "supportsMultipleDisplays", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: wallpaper = null; val a1: liveWallpaper = null; val a2: Engine = null; val a3: getId = null; val a4: getInfo = null; val a5: setId = null; val a6: thumbnail = null; val a7: author = null; val a8: settingsActivity = null; val a9: getWallpaperInstance = null; val a10: clearWallpaper = null; val a11: getDrawable = null; val a12: peekDrawable = null; val a13: loadLabel = null; val a14: loadIcon = null; val a15: getComponent = null; val a16: CREATOR = null; val a17: describeContents = null; val a18: writeToParcel = null; val a19: android = null; val a20: androidx = null; val a21: Muzei = null; val a22: Artwork = null; val a23: ProviderContract = null; val a24: setDesktopImageURL = null; val a25: desktopImageURL = null; val a26: WallpaperManagerPlus = null; val a27: setLiveWallpaper = null; val a28: NSWorkspace = null; val a29: getPackageName = null; val a30: getServiceName = null; val a31: loadThumbnail = null; val a32: supportsMultipleDisplays = null; val a33: contextDescription = null; val a34: showMetadataInPreview = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: wallpaper = null; val a1: liveWallpaper = null; val a2: Engine = null; val a3: getId = null; val a4: getInfo = null; val a5: setId = null; val a6: thumbnail = null; val a7: author = null; val a8: settingsActivity = null; val a9: getWallpaperInstance = null; val a10: clearWallpaper = null; val a11: getDrawable = null; val a12: peekDrawable = null; val a13: loadLabel = null; val a14: loadIcon = null; val a15: getComponent = null; val a16: CREATOR = null; val a17: describeContents = null; val a18: writeToParcel = null; val a19: android = null; val a20: androidx = null; val a21: Muzei = null; val a22: Artwork = null; val a23: ProviderContract = null; val a24: setDesktopImageURL = null; val a25: desktopImageURL = null; val a26: WallpaperManagerPlus = null; val a27: setLiveWallpaper = null; val a28: NSWorkspace = null; val a29: getPackageName = null; val a30: getServiceName = null; val a31: loadThumbnail = null; val a32: supportsMultipleDisplays = null; val a33: contextDescription = null; val a34: showMetadataInPreview = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun walldeep446JsSwiftGroovyObjc() {
        // v0.1.446 walldeep audit: JS setWallpaper stays plain and window dyes as before, Swift NSWorkspace stays plain, Groovy setWallpaper dyes, ObjC NSWorkspace stays plain.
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
            keywords("const a0 = setWallpaper; const a1 = WallpaperManager; const a2 = wallpaperManager; const a3 = navigator; const a4 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = setWallpaper; const a1 = WallpaperManager; const a2 = wallpaperManager; const a3 = navigator; const a4 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = setWallpaper; const a1 = WallpaperManager; const a2 = wallpaperManager; const a3 = navigator; const a4 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = setWallpaper; const a1 = WallpaperManager; const a2 = wallpaperManager; const a3 = navigator; const a4 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: setWallpaper = x; let a1: WallpaperManager = x; let a2: wallpaperManager = x; let a3: navigator = x; let a4: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: setWallpaper = x; let a1: WallpaperManager = x; let a2: wallpaperManager = x; let a3: navigator = x; let a4: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: setWallpaper = x; let a1: WallpaperManager = x; let a2: wallpaperManager = x; let a3: navigator = x; let a4: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: setWallpaper = x; let a1: WallpaperManager = x; let a2: wallpaperManager = x; let a3: navigator = x; let a4: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: NSWorkspace = x; var a1: setDesktopImageURL = x; var a2: desktopImageURL = x; var a3: setWallpaper = x; var a4: foundation = x; var a5: wallpaperManager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: NSWorkspace = x; var a1: setDesktopImageURL = x; var a2: desktopImageURL = x; var a3: setWallpaper = x; var a4: foundation = x; var a5: wallpaperManager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: NSWorkspace = x; var a1: setDesktopImageURL = x; var a2: desktopImageURL = x; var a3: setWallpaper = x; var a4: foundation = x; var a5: wallpaperManager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: NSWorkspace = x; var a1: setDesktopImageURL = x; var a2: desktopImageURL = x; var a3: setWallpaper = x; var a4: foundation = x; var a5: wallpaperManager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("WallpaperManager", "null", "WallpaperService", "null", "WallpaperInfo", "null", "WallpaperColors", "null", "WallpaperDescription", "null", "WallpaperInstance", "null", "OnColorsChangedListener", "null", "FLAG_LOCK", "null", "FLAG_SYSTEM", "null", "setBitmap", "null", "getWallpaperColors", "null", "onCreateEngine", "null", "onVisibilityChanged", "null", "onTouchEvent", "null", "null", "setContent", "null", "getTitle", "null", "setWallpaper", "null", "getAllColors", "null", "setFixedSizeAllowed", "null", "getDisplayContext", "null", "WallpaperPickerActivity", "null", "LiveWallpaperActivity", "null", "SetWallpaperActivity", "null", "loadXmlMetaData", "null", "getXmlMetaData", "null", "setThumbnail", "null", "setContextUri", "null", "setContextDescription", "null", "setShowMetadataInPreview", "null", "getContent", "null", "getThumbnail", "null", "setComponent", "null", "setShowForAllUsers", "null", "getZoom", "null", "getMinimumWidth", "null", "getMinimumHeight", "null", "READ_WALLPAPER_INTERNAL", "null", "MuzeiArtProvider", "null", "MuzeiContract", "null", "IDesktopWallpaper", "null", "SetWallpaper", "null", "GetWallpaper", "null", "GetMonitorDevicePathAt", "null", "GetMonitorDevicePathCount", "null", "GetMonitorRECT", "null", "SetBackgroundColor", "null", "GetBackgroundColor", "null", "SetPosition", "null", "GetPosition", "null", "SetSlideshow", "null", "GetSlideshow", "null", "SetSlideshowOptions", "null", "GetSlideshowOptions", "null", "AdvanceSlideshow", "null", "DESKTOP_WALLPAPER_POSITION", "null", "DWPOS_CENTER", "null", "DWPOS_TILE", "null", "DWPOS_STRETCH", "null", "DWPOS_FIT", "null", "DWPOS_FILL", "null", "DWPOS_SPAN", "null", "DESKTOP_SLIDESHOW_OPTIONS", "null", "DSO_SHUFFLEIMAGES", "null", "DESKTOP_SLIDESHOW_DIRECTION", "null", "DSD_FORWARD", "null", "DSD_BACKWARD", "null", "DESKTOP_SLIDESHOW_STATE", "null", "DSS_ENABLED", "null", "DSS_SLIDESHOW", "null", "DSS_DISABLED_BY_REMOTE_SESSION", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("WallpaperManager a0 = null; WallpaperService a1 = null; WallpaperInfo a2 = null; WallpaperColors a3 = null; WallpaperDescription a4 = null; WallpaperInstance a5 = null; OnColorsChangedListener a6 = null; FLAG_LOCK a7 = null; FLAG_SYSTEM a8 = null; setBitmap a9 = null; getWallpaperColors a10 = null; onCreateEngine a11 = null; onVisibilityChanged a12 = null; onTouchEvent a13 = null; getInstance a14 = null; setContent a15 = null; getTitle a16 = null; setWallpaper a17 = null; getAllColors a18 = null; setFixedSizeAllowed a19 = null; getDisplayContext a20 = null; WallpaperPickerActivity a21 = null; LiveWallpaperActivity a22 = null; SetWallpaperActivity a23 = null; loadXmlMetaData a24 = null; getXmlMetaData a25 = null; setThumbnail a26 = null; setContextUri a27 = null; setContextDescription a28 = null; setShowMetadataInPreview a29 = null; getContent a30 = null; getThumbnail a31 = null; setComponent a32 = null; setShowForAllUsers a33 = null; getZoom a34 = null; getMinimumWidth a35 = null; getMinimumHeight a36 = null; READ_WALLPAPER_INTERNAL a37 = null; MuzeiArtProvider a38 = null; MuzeiContract a39 = null; IDesktopWallpaper a40 = null; SetWallpaper a41 = null; GetWallpaper a42 = null; GetMonitorDevicePathAt a43 = null; GetMonitorDevicePathCount a44 = null; GetMonitorRECT a45 = null; SetBackgroundColor a46 = null; GetBackgroundColor a47 = null; SetPosition a48 = null; GetPosition a49 = null; SetSlideshow a50 = null; GetSlideshow a51 = null; SetSlideshowOptions a52 = null; GetSlideshowOptions a53 = null; AdvanceSlideshow a54 = null; DESKTOP_WALLPAPER_POSITION a55 = null; DWPOS_CENTER a56 = null; DWPOS_TILE a57 = null; DWPOS_STRETCH a58 = null; DWPOS_FIT a59 = null; DWPOS_FILL a60 = null; DWPOS_SPAN a61 = null; DESKTOP_SLIDESHOW_OPTIONS a62 = null; DSO_SHUFFLEIMAGES a63 = null; DESKTOP_SLIDESHOW_DIRECTION a64 = null; DSD_FORWARD a65 = null; DSD_BACKWARD a66 = null; DESKTOP_SLIDESHOW_STATE a67 = null; DSS_ENABLED a68 = null; DSS_SLIDESHOW a69 = null; DSS_DISABLED_BY_REMOTE_SESSION a70 = null; wallpaperManager a71 = null; liveWallpaper a72 = null; Engine a73 = null; android a74 = null; androidx a75 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("WallpaperManager a0 = null; WallpaperService a1 = null; WallpaperInfo a2 = null; WallpaperColors a3 = null; WallpaperDescription a4 = null; WallpaperInstance a5 = null; OnColorsChangedListener a6 = null; FLAG_LOCK a7 = null; FLAG_SYSTEM a8 = null; setBitmap a9 = null; getWallpaperColors a10 = null; onCreateEngine a11 = null; onVisibilityChanged a12 = null; onTouchEvent a13 = null; getInstance a14 = null; setContent a15 = null; getTitle a16 = null; setWallpaper a17 = null; getAllColors a18 = null; setFixedSizeAllowed a19 = null; getDisplayContext a20 = null; WallpaperPickerActivity a21 = null; LiveWallpaperActivity a22 = null; SetWallpaperActivity a23 = null; loadXmlMetaData a24 = null; getXmlMetaData a25 = null; setThumbnail a26 = null; setContextUri a27 = null; setContextDescription a28 = null; setShowMetadataInPreview a29 = null; getContent a30 = null; getThumbnail a31 = null; setComponent a32 = null; setShowForAllUsers a33 = null; getZoom a34 = null; getMinimumWidth a35 = null; getMinimumHeight a36 = null; READ_WALLPAPER_INTERNAL a37 = null; MuzeiArtProvider a38 = null; MuzeiContract a39 = null; IDesktopWallpaper a40 = null; SetWallpaper a41 = null; GetWallpaper a42 = null; GetMonitorDevicePathAt a43 = null; GetMonitorDevicePathCount a44 = null; GetMonitorRECT a45 = null; SetBackgroundColor a46 = null; GetBackgroundColor a47 = null; SetPosition a48 = null; GetPosition a49 = null; SetSlideshow a50 = null; GetSlideshow a51 = null; SetSlideshowOptions a52 = null; GetSlideshowOptions a53 = null; AdvanceSlideshow a54 = null; DESKTOP_WALLPAPER_POSITION a55 = null; DWPOS_CENTER a56 = null; DWPOS_TILE a57 = null; DWPOS_STRETCH a58 = null; DWPOS_FIT a59 = null; DWPOS_FILL a60 = null; DWPOS_SPAN a61 = null; DESKTOP_SLIDESHOW_OPTIONS a62 = null; DSO_SHUFFLEIMAGES a63 = null; DESKTOP_SLIDESHOW_DIRECTION a64 = null; DSD_FORWARD a65 = null; DSD_BACKWARD a66 = null; DESKTOP_SLIDESHOW_STATE a67 = null; DSS_ENABLED a68 = null; DSS_SLIDESHOW a69 = null; DSS_DISABLED_BY_REMOTE_SESSION a70 = null; wallpaperManager a71 = null; liveWallpaper a72 = null; Engine a73 = null; android a74 = null; androidx a75 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "clearWallpaper", "null", "getDrawable", "null", "peekDrawable", "null", "loadLabel", "null", "loadIcon", "null", "getComponent", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "getPackageName", "null", "getServiceName", "null", "loadThumbnail", "null", "supportsMultipleDisplays", "null", "null", "null", "def", "true"),
            keywords("wallpaper a0 = null; liveWallpaper a1 = null; Engine a2 = null; getId a3 = null; getInfo a4 = null; setId a5 = null; thumbnail a6 = null; author a7 = null; settingsActivity a8 = null; getWallpaperInstance a9 = null; clearWallpaper a10 = null; getDrawable a11 = null; peekDrawable a12 = null; loadLabel a13 = null; loadIcon a14 = null; getComponent a15 = null; CREATOR a16 = null; describeContents a17 = null; writeToParcel a18 = null; android a19 = null; androidx a20 = null; Muzei a21 = null; Artwork a22 = null; ProviderContract a23 = null; setDesktopImageURL a24 = null; desktopImageURL a25 = null; WallpaperManagerPlus a26 = null; setLiveWallpaper a27 = null; NSWorkspace a28 = null; getPackageName a29 = null; getServiceName a30 = null; loadThumbnail a31 = null; supportsMultipleDisplays a32 = null; contextDescription a33 = null; showMetadataInPreview a34 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("wallpaper a0 = null; liveWallpaper a1 = null; Engine a2 = null; getId a3 = null; getInfo a4 = null; setId a5 = null; thumbnail a6 = null; author a7 = null; settingsActivity a8 = null; getWallpaperInstance a9 = null; clearWallpaper a10 = null; getDrawable a11 = null; peekDrawable a12 = null; loadLabel a13 = null; loadIcon a14 = null; getComponent a15 = null; CREATOR a16 = null; describeContents a17 = null; writeToParcel a18 = null; android a19 = null; androidx a20 = null; Muzei a21 = null; Artwork a22 = null; ProviderContract a23 = null; setDesktopImageURL a24 = null; desktopImageURL a25 = null; WallpaperManagerPlus a26 = null; setLiveWallpaper a27 = null; NSWorkspace a28 = null; getPackageName a29 = null; getServiceName a30 = null; loadThumbnail a31 = null; supportsMultipleDisplays a32 = null; contextDescription a33 = null; showMetadataInPreview a34 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NSWorkspace *a0 = nil; setDesktopImageURL *a1 = nil; desktopImageURL *a2 = nil; setWallpaper *a3 = nil; foundation *a4 = nil; wallpaperManager *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NSWorkspace *a0 = nil; setDesktopImageURL *a1 = nil; desktopImageURL *a2 = nil; setWallpaper *a3 = nil; foundation *a4 = nil; wallpaperManager *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NSWorkspace *a0 = nil; setDesktopImageURL *a1 = nil; desktopImageURL *a2 = nil; setWallpaper *a3 = nil; foundation *a4 = nil; wallpaperManager *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NSWorkspace *a0 = nil; setDesktopImageURL *a1 = nil; desktopImageURL *a2 = nil; setWallpaper *a3 = nil; foundation *a4 = nil; wallpaperManager *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun walldeep446DartCsHtmlPythonConfirm() {
        // v0.1.446 walldeep audit: Dart Clipboard dyes as before and setPrimaryClip stays plain, C# Clipboard dyes as before; HTML data-wallboard dyes as before, Python setPrimaryClip stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: WallpaperManagerPlus = x; var a1: setLiveWallpaper = x; var a2: setWallpaper = x; var a3: flutter = x; var a4: dart = x; var a5: wallpaperManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WallpaperManagerPlus = x; var a1: setLiveWallpaper = x; var a2: setWallpaper = x; var a3: flutter = x; var a4: dart = x; var a5: wallpaperManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: WallpaperManagerPlus = x; var a1: setLiveWallpaper = x; var a2: setWallpaper = x; var a3: flutter = x; var a4: dart = x; var a5: wallpaperManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WallpaperManagerPlus = x; var a1: setLiveWallpaper = x; var a2: setWallpaper = x; var a3: flutter = x; var a4: dart = x; var a5: wallpaperManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("IDesktopWallpaper a0 = null; SetWallpaper a1 = null; setWallpaper a2 = null; windows a3 = null; system a4 = null; wallpaperManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("IDesktopWallpaper a0 = null; SetWallpaper a1 = null; setWallpaper a2 = null; windows a3 = null; system a4 = null; wallpaperManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("IDesktopWallpaper a0 = null; SetWallpaper a1 = null; setWallpaper a2 = null; windows a3 = null; system a4 = null; wallpaperManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("IDesktopWallpaper a0 = null; SetWallpaper a1 = null; setWallpaper a2 = null; windows a3 = null; system a4 = null; wallpaperManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-wallpaper", "wallpaper", "</div", "<script", "</script"),
            keywords("<div data-wallpaper=\"secret\" wallpaper=\"x\"></div><script>const a = wallpaper;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-wallpaper=\"secret\" wallpaper=\"x\"></div><script>const a = wallpaper;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-wallpaper", "wallpaper", "</div", "<script", "</script"),
            keywords("<div data-wallpaper=\"secret\" wallpaper=\"x\"></div><script>const a = wallpaper;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-wallpaper=\"secret\" wallpaper=\"x\"></div><script>const a = wallpaper;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = setWallpaper\nb = wallpaperManager\nc = WallpaperManager\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = setWallpaper\nb = wallpaperManager\nc = WallpaperManager\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = setWallpaper\nb = wallpaperManager\nc = WallpaperManager\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = setWallpaper\nb = wallpaperManager\nc = WallpaperManager\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: WallDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: WallDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 446\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 446\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 446\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 446\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = WallDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WallDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 446; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 446; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 446\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 446\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 446\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 446\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 446; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 446; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 446; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 446; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: WallDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: WallDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 446\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 446\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 446\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 446\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = WallDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WallDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 446; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 446; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 446\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 446\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 446\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 446\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 446; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 446; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 446; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 446; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("WallDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("WallDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("WallDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("WallDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
