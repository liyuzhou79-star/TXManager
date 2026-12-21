package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageSplitInstallTest: split install audit tests
 * in v0.1.413 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageSplitInstallTest {

    @Test
    fun splitinstall413KotlinJavaScala() {
        // v0.1.413 split install audit: Kotlin SplitInstallHelper and PENDING, Java registerListener, Scala SplitInstallHelper, SplitInstallManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "SplitInstallManager", "val", "SplitInstallRequest", "val", "SplitInstallSessionState", "val", "deferredInstall", "val", "SplitCompat", "val", "AssetPackManager", "val", "startInstall", "val", "cancelInstall", "val", "getInstalledModules", "val", "getPackStates", "val", "SplitInstallHelper", "val", "SplitCompatApplication", "val", "AssetLocation", "val", "AssetPackException", "val", "AssetPackStorageMethod", "val", "MissingSplitsDetectingApplication", "val", "DeferredComponentManager", "val", "PlayStoreDeferredComponentManager", "val", "FlutterPlayStoreSplitApplication", "val", "PlayStoreDynamicFeatureManager", "val", "SplitInstallManagerPreLollipopExtensions", "val", "registerListener", "val", "unregisterListener", "val", "addModule", "val", "addLanguage", "val", "deferredLanguageInstall", "val", "deferredLanguageUninstall", "val", "startConfirmationDialogForResult", "val", "requestInstall", "val", "requestDeferredInstall", "val", "requestDeferredLanguageInstall", "val", "requestCancelInstall", "val", "requestSessionState", "val", "requestSessionStates", "val", "requestProgressFlow", "val", "loadLibrary", "val", "updateAppInfo", "val", "getSplitApkPath", "val", "installActivity", "val", "packStates", "val", "totalBytes", "val", "assetsPath", "val", "packSize", "val", "sessionId", "val", "errorCode", "val", "PENDING", "val", "DOWNLOADING", "val", "DOWNLOADED", "val", "INSTALLING", "val", "INSTALLED", "val", "FAILED", "val", "CANCELED", "val", "CANCELING", "val", "REQUIRES_USER_CONFIRMATION", "val", "TRANSFERRING", "val", "COMPLETED", "val", "WAITING_FOR_WIFI", "val", "NOT_INSTALLED", "val", "NO_ERROR", "val", "ACTIVE_SESSIONS_LIMIT_EXCEEDED", "val", "MODULE_UNAVAILABLE", "val", "INVALID_REQUEST", "val", "SESSION_NOT_FOUND", "val", "ACCESS_DENIED", "val", "INCOMPATIBLE_WITH_EXISTING_SESSION", "val", "SERVICE_DIED", "val", "INSUFFICIENT_STORAGE", "val", "SPLITCOMPAT_EMULATION_ERROR", "val", "SPLITCOMPAT_VERIFICATION_ERROR", "val", "SPLITCOMPAT_COPY_ERROR", "val", "INTERNAL_ERROR", "val", "APP_UNAVAILABLE", "val", "UNAVAILABLE", "val", "DOWNLOAD_NOT_FOUND", "val", "NETWORK_UNRESTRICTED", "val", "APP_NOT_OWNED", "val", "CONFIRMATION_NOT_REQUIRED", "val", "UNRECOGNIZED_INSTALLATION", "val", "STORAGE_FILES", "val", "APK_ASSETS", "val", "split", "val", "val", "val", "val", "dynamic", "val", "val", "val", "val", "true"),
            keywords("val a0: SplitInstallManager = x; val a1: SplitInstallRequest = x; val a2: SplitInstallSessionState = x; val a3: deferredInstall = x; val a4: SplitCompat = x; val a5: AssetPackManager = x; val a6: startInstall = x; val a7: cancelInstall = x; val a8: getInstalledModules = x; val a9: getPackStates = x; val a10: SplitInstallHelper = x; val a11: SplitCompatApplication = x; val a12: AssetLocation = x; val a13: AssetPackException = x; val a14: AssetPackStorageMethod = x; val a15: MissingSplitsDetectingApplication = x; val a16: DeferredComponentManager = x; val a17: PlayStoreDeferredComponentManager = x; val a18: FlutterPlayStoreSplitApplication = x; val a19: PlayStoreDynamicFeatureManager = x; val a20: SplitInstallManagerPreLollipopExtensions = x; val a21: registerListener = x; val a22: unregisterListener = x; val a23: addModule = x; val a24: addLanguage = x; val a25: deferredLanguageInstall = x; val a26: deferredLanguageUninstall = x; val a27: startConfirmationDialogForResult = x; val a28: requestInstall = x; val a29: requestDeferredInstall = x; val a30: requestDeferredLanguageInstall = x; val a31: requestCancelInstall = x; val a32: requestSessionState = x; val a33: requestSessionStates = x; val a34: requestProgressFlow = x; val a35: loadLibrary = x; val a36: updateAppInfo = x; val a37: getSplitApkPath = x; val a38: installActivity = x; val a39: packStates = x; val a40: totalBytes = x; val a41: assetsPath = x; val a42: packSize = x; val a43: sessionId = x; val a44: errorCode = x; val a45: PENDING = x; val a46: DOWNLOADING = x; val a47: DOWNLOADED = x; val a48: INSTALLING = x; val a49: INSTALLED = x; val a50: FAILED = x; val a51: CANCELED = x; val a52: CANCELING = x; val a53: REQUIRES_USER_CONFIRMATION = x; val a54: TRANSFERRING = x; val a55: COMPLETED = x; val a56: WAITING_FOR_WIFI = x; val a57: NOT_INSTALLED = x; val a58: NO_ERROR = x; val a59: ACTIVE_SESSIONS_LIMIT_EXCEEDED = x; val a60: MODULE_UNAVAILABLE = x; val a61: INVALID_REQUEST = x; val a62: SESSION_NOT_FOUND = x; val a63: ACCESS_DENIED = x; val a64: INCOMPATIBLE_WITH_EXISTING_SESSION = x; val a65: SERVICE_DIED = x; val a66: INSUFFICIENT_STORAGE = x; val a67: SPLITCOMPAT_EMULATION_ERROR = x; val a68: SPLITCOMPAT_VERIFICATION_ERROR = x; val a69: SPLITCOMPAT_COPY_ERROR = x; val a70: INTERNAL_ERROR = x; val a71: APP_UNAVAILABLE = x; val a72: UNAVAILABLE = x; val a73: DOWNLOAD_NOT_FOUND = x; val a74: NETWORK_UNRESTRICTED = x; val a75: APP_NOT_OWNED = x; val a76: CONFIRMATION_NOT_REQUIRED = x; val a77: UNRECOGNIZED_INSTALLATION = x; val a78: STORAGE_FILES = x; val a79: APK_ASSETS = x; val a80: split = x; val a81: module = x; val a82: install = x; val a83: deferred = x; val a84: dynamic = x; val a85: feature = x; val a86: android = x; val a87: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: SplitInstallManager = x; val a1: SplitInstallRequest = x; val a2: SplitInstallSessionState = x; val a3: deferredInstall = x; val a4: SplitCompat = x; val a5: AssetPackManager = x; val a6: startInstall = x; val a7: cancelInstall = x; val a8: getInstalledModules = x; val a9: getPackStates = x; val a10: SplitInstallHelper = x; val a11: SplitCompatApplication = x; val a12: AssetLocation = x; val a13: AssetPackException = x; val a14: AssetPackStorageMethod = x; val a15: MissingSplitsDetectingApplication = x; val a16: DeferredComponentManager = x; val a17: PlayStoreDeferredComponentManager = x; val a18: FlutterPlayStoreSplitApplication = x; val a19: PlayStoreDynamicFeatureManager = x; val a20: SplitInstallManagerPreLollipopExtensions = x; val a21: registerListener = x; val a22: unregisterListener = x; val a23: addModule = x; val a24: addLanguage = x; val a25: deferredLanguageInstall = x; val a26: deferredLanguageUninstall = x; val a27: startConfirmationDialogForResult = x; val a28: requestInstall = x; val a29: requestDeferredInstall = x; val a30: requestDeferredLanguageInstall = x; val a31: requestCancelInstall = x; val a32: requestSessionState = x; val a33: requestSessionStates = x; val a34: requestProgressFlow = x; val a35: loadLibrary = x; val a36: updateAppInfo = x; val a37: getSplitApkPath = x; val a38: installActivity = x; val a39: packStates = x; val a40: totalBytes = x; val a41: assetsPath = x; val a42: packSize = x; val a43: sessionId = x; val a44: errorCode = x; val a45: PENDING = x; val a46: DOWNLOADING = x; val a47: DOWNLOADED = x; val a48: INSTALLING = x; val a49: INSTALLED = x; val a50: FAILED = x; val a51: CANCELED = x; val a52: CANCELING = x; val a53: REQUIRES_USER_CONFIRMATION = x; val a54: TRANSFERRING = x; val a55: COMPLETED = x; val a56: WAITING_FOR_WIFI = x; val a57: NOT_INSTALLED = x; val a58: NO_ERROR = x; val a59: ACTIVE_SESSIONS_LIMIT_EXCEEDED = x; val a60: MODULE_UNAVAILABLE = x; val a61: INVALID_REQUEST = x; val a62: SESSION_NOT_FOUND = x; val a63: ACCESS_DENIED = x; val a64: INCOMPATIBLE_WITH_EXISTING_SESSION = x; val a65: SERVICE_DIED = x; val a66: INSUFFICIENT_STORAGE = x; val a67: SPLITCOMPAT_EMULATION_ERROR = x; val a68: SPLITCOMPAT_VERIFICATION_ERROR = x; val a69: SPLITCOMPAT_COPY_ERROR = x; val a70: INTERNAL_ERROR = x; val a71: APP_UNAVAILABLE = x; val a72: UNAVAILABLE = x; val a73: DOWNLOAD_NOT_FOUND = x; val a74: NETWORK_UNRESTRICTED = x; val a75: APP_NOT_OWNED = x; val a76: CONFIRMATION_NOT_REQUIRED = x; val a77: UNRECOGNIZED_INSTALLATION = x; val a78: STORAGE_FILES = x; val a79: APK_ASSETS = x; val a80: split = x; val a81: module = x; val a82: install = x; val a83: deferred = x; val a84: dynamic = x; val a85: feature = x; val a86: android = x; val a87: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "split", "val", "val", "val", "val", "dynamic", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: SplitInstalls = x; val a1: DynamicFeatureModule = x; val a2: FeatureDelivery = x; val a3: PlayFeatureDelivery = x; val a4: OnDemandModule = x; val a5: AssetPack = x; val a6: SplitInstallService = x; val a7: SplitInstallActivity = x; val a8: installService = x; val a9: installProvider = x; val a10: createPackageContext = x; val a11: emulateSplitInstall = x; val a12: newBuilder = x; val a13: setShouldGenerateError = x; val a14: DynamicFeatureNavEntryDecorator = x; val a15: rememberSplitInstallManager = x; val a16: INCOMPATIBLE_DEVICE = x; val a17: CONFIRMATION_INTERRUPTED = x; val a18: split = x; val a19: module = x; val a20: install = x; val a21: deferred = x; val a22: dynamic = x; val a23: feature = x; val a24: onDemand = x; val a25: fastFollow = x; val a26: android = x; val a27: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: SplitInstalls = x; val a1: DynamicFeatureModule = x; val a2: FeatureDelivery = x; val a3: PlayFeatureDelivery = x; val a4: OnDemandModule = x; val a5: AssetPack = x; val a6: SplitInstallService = x; val a7: SplitInstallActivity = x; val a8: installService = x; val a9: installProvider = x; val a10: createPackageContext = x; val a11: emulateSplitInstall = x; val a12: newBuilder = x; val a13: setShouldGenerateError = x; val a14: DynamicFeatureNavEntryDecorator = x; val a15: rememberSplitInstallManager = x; val a16: INCOMPATIBLE_DEVICE = x; val a17: CONFIRMATION_INTERRUPTED = x; val a18: split = x; val a19: module = x; val a20: install = x; val a21: deferred = x; val a22: dynamic = x; val a23: feature = x; val a24: onDemand = x; val a25: fastFollow = x; val a26: android = x; val a27: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("SplitInstallManager", "null", "SplitInstallRequest", "null", "SplitInstallSessionState", "null", "deferredInstall", "null", "SplitCompat", "null", "AssetPackManager", "null", "startInstall", "null", "cancelInstall", "null", "getInstalledModules", "null", "getPackStates", "null", "SplitInstallHelper", "null", "SplitCompatApplication", "null", "AssetLocation", "null", "AssetPackException", "null", "AssetPackStorageMethod", "null", "MissingSplitsDetectingApplication", "null", "DeferredComponentManager", "null", "PlayStoreDeferredComponentManager", "null", "FlutterPlayStoreSplitApplication", "null", "PlayStoreDynamicFeatureManager", "null", "SplitInstallManagerPreLollipopExtensions", "null", "registerListener", "null", "unregisterListener", "null", "addModule", "null", "addLanguage", "null", "deferredLanguageInstall", "null", "deferredLanguageUninstall", "null", "startConfirmationDialogForResult", "null", "requestInstall", "null", "requestDeferredInstall", "null", "requestDeferredLanguageInstall", "null", "requestCancelInstall", "null", "requestSessionState", "null", "requestSessionStates", "null", "requestProgressFlow", "null", "loadLibrary", "null", "updateAppInfo", "null", "getSplitApkPath", "null", "installActivity", "null", "packStates", "null", "totalBytes", "null", "assetsPath", "null", "packSize", "null", "sessionId", "null", "errorCode", "null", "PENDING", "null", "DOWNLOADING", "null", "DOWNLOADED", "null", "INSTALLING", "null", "INSTALLED", "null", "FAILED", "null", "CANCELED", "null", "CANCELING", "null", "REQUIRES_USER_CONFIRMATION", "null", "TRANSFERRING", "null", "COMPLETED", "null", "WAITING_FOR_WIFI", "null", "NOT_INSTALLED", "null", "NO_ERROR", "null", "ACTIVE_SESSIONS_LIMIT_EXCEEDED", "null", "MODULE_UNAVAILABLE", "null", "INVALID_REQUEST", "null", "SESSION_NOT_FOUND", "null", "ACCESS_DENIED", "null", "INCOMPATIBLE_WITH_EXISTING_SESSION", "null", "SERVICE_DIED", "null", "INSUFFICIENT_STORAGE", "null", "SPLITCOMPAT_EMULATION_ERROR", "null", "SPLITCOMPAT_VERIFICATION_ERROR", "null", "SPLITCOMPAT_COPY_ERROR", "null", "INTERNAL_ERROR", "null", "APP_UNAVAILABLE", "null", "UNAVAILABLE", "null", "DOWNLOAD_NOT_FOUND", "null", "NETWORK_UNRESTRICTED", "null", "APP_NOT_OWNED", "null", "CONFIRMATION_NOT_REQUIRED", "null", "UNRECOGNIZED_INSTALLATION", "null", "STORAGE_FILES", "null", "APK_ASSETS", "null", "split", "null", "module", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("SplitInstallManager a0 = null; SplitInstallRequest a1 = null; SplitInstallSessionState a2 = null; deferredInstall a3 = null; SplitCompat a4 = null; AssetPackManager a5 = null; startInstall a6 = null; cancelInstall a7 = null; getInstalledModules a8 = null; getPackStates a9 = null; SplitInstallHelper a10 = null; SplitCompatApplication a11 = null; AssetLocation a12 = null; AssetPackException a13 = null; AssetPackStorageMethod a14 = null; MissingSplitsDetectingApplication a15 = null; DeferredComponentManager a16 = null; PlayStoreDeferredComponentManager a17 = null; FlutterPlayStoreSplitApplication a18 = null; PlayStoreDynamicFeatureManager a19 = null; SplitInstallManagerPreLollipopExtensions a20 = null; registerListener a21 = null; unregisterListener a22 = null; addModule a23 = null; addLanguage a24 = null; deferredLanguageInstall a25 = null; deferredLanguageUninstall a26 = null; startConfirmationDialogForResult a27 = null; requestInstall a28 = null; requestDeferredInstall a29 = null; requestDeferredLanguageInstall a30 = null; requestCancelInstall a31 = null; requestSessionState a32 = null; requestSessionStates a33 = null; requestProgressFlow a34 = null; loadLibrary a35 = null; updateAppInfo a36 = null; getSplitApkPath a37 = null; installActivity a38 = null; packStates a39 = null; totalBytes a40 = null; assetsPath a41 = null; packSize a42 = null; sessionId a43 = null; errorCode a44 = null; PENDING a45 = null; DOWNLOADING a46 = null; DOWNLOADED a47 = null; INSTALLING a48 = null; INSTALLED a49 = null; FAILED a50 = null; CANCELED a51 = null; CANCELING a52 = null; REQUIRES_USER_CONFIRMATION a53 = null; TRANSFERRING a54 = null; COMPLETED a55 = null; WAITING_FOR_WIFI a56 = null; NOT_INSTALLED a57 = null; NO_ERROR a58 = null; ACTIVE_SESSIONS_LIMIT_EXCEEDED a59 = null; MODULE_UNAVAILABLE a60 = null; INVALID_REQUEST a61 = null; SESSION_NOT_FOUND a62 = null; ACCESS_DENIED a63 = null; INCOMPATIBLE_WITH_EXISTING_SESSION a64 = null; SERVICE_DIED a65 = null; INSUFFICIENT_STORAGE a66 = null; SPLITCOMPAT_EMULATION_ERROR a67 = null; SPLITCOMPAT_VERIFICATION_ERROR a68 = null; SPLITCOMPAT_COPY_ERROR a69 = null; INTERNAL_ERROR a70 = null; APP_UNAVAILABLE a71 = null; UNAVAILABLE a72 = null; DOWNLOAD_NOT_FOUND a73 = null; NETWORK_UNRESTRICTED a74 = null; APP_NOT_OWNED a75 = null; CONFIRMATION_NOT_REQUIRED a76 = null; UNRECOGNIZED_INSTALLATION a77 = null; STORAGE_FILES a78 = null; APK_ASSETS a79 = null; split a80 = null; module a81 = null; install a82 = null; deferred a83 = null; dynamic a84 = null; feature a85 = null; android a86 = null; androidx a87 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("SplitInstallManager a0 = null; SplitInstallRequest a1 = null; SplitInstallSessionState a2 = null; deferredInstall a3 = null; SplitCompat a4 = null; AssetPackManager a5 = null; startInstall a6 = null; cancelInstall a7 = null; getInstalledModules a8 = null; getPackStates a9 = null; SplitInstallHelper a10 = null; SplitCompatApplication a11 = null; AssetLocation a12 = null; AssetPackException a13 = null; AssetPackStorageMethod a14 = null; MissingSplitsDetectingApplication a15 = null; DeferredComponentManager a16 = null; PlayStoreDeferredComponentManager a17 = null; FlutterPlayStoreSplitApplication a18 = null; PlayStoreDynamicFeatureManager a19 = null; SplitInstallManagerPreLollipopExtensions a20 = null; registerListener a21 = null; unregisterListener a22 = null; addModule a23 = null; addLanguage a24 = null; deferredLanguageInstall a25 = null; deferredLanguageUninstall a26 = null; startConfirmationDialogForResult a27 = null; requestInstall a28 = null; requestDeferredInstall a29 = null; requestDeferredLanguageInstall a30 = null; requestCancelInstall a31 = null; requestSessionState a32 = null; requestSessionStates a33 = null; requestProgressFlow a34 = null; loadLibrary a35 = null; updateAppInfo a36 = null; getSplitApkPath a37 = null; installActivity a38 = null; packStates a39 = null; totalBytes a40 = null; assetsPath a41 = null; packSize a42 = null; sessionId a43 = null; errorCode a44 = null; PENDING a45 = null; DOWNLOADING a46 = null; DOWNLOADED a47 = null; INSTALLING a48 = null; INSTALLED a49 = null; FAILED a50 = null; CANCELED a51 = null; CANCELING a52 = null; REQUIRES_USER_CONFIRMATION a53 = null; TRANSFERRING a54 = null; COMPLETED a55 = null; WAITING_FOR_WIFI a56 = null; NOT_INSTALLED a57 = null; NO_ERROR a58 = null; ACTIVE_SESSIONS_LIMIT_EXCEEDED a59 = null; MODULE_UNAVAILABLE a60 = null; INVALID_REQUEST a61 = null; SESSION_NOT_FOUND a62 = null; ACCESS_DENIED a63 = null; INCOMPATIBLE_WITH_EXISTING_SESSION a64 = null; SERVICE_DIED a65 = null; INSUFFICIENT_STORAGE a66 = null; SPLITCOMPAT_EMULATION_ERROR a67 = null; SPLITCOMPAT_VERIFICATION_ERROR a68 = null; SPLITCOMPAT_COPY_ERROR a69 = null; INTERNAL_ERROR a70 = null; APP_UNAVAILABLE a71 = null; UNAVAILABLE a72 = null; DOWNLOAD_NOT_FOUND a73 = null; NETWORK_UNRESTRICTED a74 = null; APP_NOT_OWNED a75 = null; CONFIRMATION_NOT_REQUIRED a76 = null; UNRECOGNIZED_INSTALLATION a77 = null; STORAGE_FILES a78 = null; APK_ASSETS a79 = null; split a80 = null; module a81 = null; install a82 = null; deferred a83 = null; dynamic a84 = null; feature a85 = null; android a86 = null; androidx a87 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "split", "null", "module", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("SplitInstalls a0 = null; DynamicFeatureModule a1 = null; FeatureDelivery a2 = null; PlayFeatureDelivery a3 = null; OnDemandModule a4 = null; AssetPack a5 = null; SplitInstallService a6 = null; SplitInstallActivity a7 = null; installService a8 = null; installProvider a9 = null; createPackageContext a10 = null; emulateSplitInstall a11 = null; newBuilder a12 = null; setShouldGenerateError a13 = null; DynamicFeatureNavEntryDecorator a14 = null; rememberSplitInstallManager a15 = null; INCOMPATIBLE_DEVICE a16 = null; CONFIRMATION_INTERRUPTED a17 = null; split a18 = null; module a19 = null; install a20 = null; deferred a21 = null; dynamic a22 = null; feature a23 = null; onDemand a24 = null; fastFollow a25 = null; android a26 = null; androidx a27 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("SplitInstalls a0 = null; DynamicFeatureModule a1 = null; FeatureDelivery a2 = null; PlayFeatureDelivery a3 = null; OnDemandModule a4 = null; AssetPack a5 = null; SplitInstallService a6 = null; SplitInstallActivity a7 = null; installService a8 = null; installProvider a9 = null; createPackageContext a10 = null; emulateSplitInstall a11 = null; newBuilder a12 = null; setShouldGenerateError a13 = null; DynamicFeatureNavEntryDecorator a14 = null; rememberSplitInstallManager a15 = null; INCOMPATIBLE_DEVICE a16 = null; CONFIRMATION_INTERRUPTED a17 = null; split a18 = null; module a19 = null; install a20 = null; deferred a21 = null; dynamic a22 = null; feature a23 = null; onDemand a24 = null; fastFollow a25 = null; android a26 = null; androidx a27 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "SplitInstallManager", "null", "val", "SplitInstallRequest", "null", "val", "SplitInstallSessionState", "null", "val", "deferredInstall", "null", "val", "SplitCompat", "null", "val", "AssetPackManager", "null", "val", "startInstall", "null", "val", "cancelInstall", "null", "val", "getInstalledModules", "null", "val", "getPackStates", "null", "val", "SplitInstallHelper", "null", "val", "SplitCompatApplication", "null", "val", "AssetLocation", "null", "val", "AssetPackException", "null", "val", "AssetPackStorageMethod", "null", "val", "MissingSplitsDetectingApplication", "null", "val", "DeferredComponentManager", "null", "val", "PlayStoreDeferredComponentManager", "null", "val", "FlutterPlayStoreSplitApplication", "null", "val", "PlayStoreDynamicFeatureManager", "null", "val", "SplitInstallManagerPreLollipopExtensions", "null", "val", "registerListener", "null", "val", "unregisterListener", "null", "val", "addModule", "null", "val", "addLanguage", "null", "val", "deferredLanguageInstall", "null", "val", "deferredLanguageUninstall", "null", "val", "startConfirmationDialogForResult", "null", "val", "requestInstall", "null", "val", "requestDeferredInstall", "null", "val", "requestDeferredLanguageInstall", "null", "val", "requestCancelInstall", "null", "val", "requestSessionState", "null", "val", "requestSessionStates", "null", "val", "requestProgressFlow", "null", "val", "loadLibrary", "null", "val", "updateAppInfo", "null", "val", "getSplitApkPath", "null", "val", "installActivity", "null", "val", "packStates", "null", "val", "totalBytes", "null", "val", "assetsPath", "null", "val", "packSize", "null", "val", "sessionId", "null", "val", "errorCode", "null", "val", "PENDING", "null", "val", "DOWNLOADING", "null", "val", "DOWNLOADED", "null", "val", "INSTALLING", "null", "val", "INSTALLED", "null", "val", "FAILED", "null", "val", "CANCELED", "null", "val", "CANCELING", "null", "val", "REQUIRES_USER_CONFIRMATION", "null", "val", "TRANSFERRING", "null", "val", "COMPLETED", "null", "val", "WAITING_FOR_WIFI", "null", "val", "NOT_INSTALLED", "null", "val", "NO_ERROR", "null", "val", "ACTIVE_SESSIONS_LIMIT_EXCEEDED", "null", "val", "MODULE_UNAVAILABLE", "null", "val", "INVALID_REQUEST", "null", "val", "SESSION_NOT_FOUND", "null", "val", "ACCESS_DENIED", "null", "val", "INCOMPATIBLE_WITH_EXISTING_SESSION", "null", "val", "SERVICE_DIED", "null", "val", "INSUFFICIENT_STORAGE", "null", "val", "SPLITCOMPAT_EMULATION_ERROR", "null", "val", "SPLITCOMPAT_VERIFICATION_ERROR", "null", "val", "SPLITCOMPAT_COPY_ERROR", "null", "val", "INTERNAL_ERROR", "null", "val", "APP_UNAVAILABLE", "null", "val", "UNAVAILABLE", "null", "val", "DOWNLOAD_NOT_FOUND", "null", "val", "NETWORK_UNRESTRICTED", "null", "val", "APP_NOT_OWNED", "null", "val", "CONFIRMATION_NOT_REQUIRED", "null", "val", "UNRECOGNIZED_INSTALLATION", "null", "val", "STORAGE_FILES", "null", "val", "APK_ASSETS", "null", "val", "split", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: SplitInstallManager = null; val a1: SplitInstallRequest = null; val a2: SplitInstallSessionState = null; val a3: deferredInstall = null; val a4: SplitCompat = null; val a5: AssetPackManager = null; val a6: startInstall = null; val a7: cancelInstall = null; val a8: getInstalledModules = null; val a9: getPackStates = null; val a10: SplitInstallHelper = null; val a11: SplitCompatApplication = null; val a12: AssetLocation = null; val a13: AssetPackException = null; val a14: AssetPackStorageMethod = null; val a15: MissingSplitsDetectingApplication = null; val a16: DeferredComponentManager = null; val a17: PlayStoreDeferredComponentManager = null; val a18: FlutterPlayStoreSplitApplication = null; val a19: PlayStoreDynamicFeatureManager = null; val a20: SplitInstallManagerPreLollipopExtensions = null; val a21: registerListener = null; val a22: unregisterListener = null; val a23: addModule = null; val a24: addLanguage = null; val a25: deferredLanguageInstall = null; val a26: deferredLanguageUninstall = null; val a27: startConfirmationDialogForResult = null; val a28: requestInstall = null; val a29: requestDeferredInstall = null; val a30: requestDeferredLanguageInstall = null; val a31: requestCancelInstall = null; val a32: requestSessionState = null; val a33: requestSessionStates = null; val a34: requestProgressFlow = null; val a35: loadLibrary = null; val a36: updateAppInfo = null; val a37: getSplitApkPath = null; val a38: installActivity = null; val a39: packStates = null; val a40: totalBytes = null; val a41: assetsPath = null; val a42: packSize = null; val a43: sessionId = null; val a44: errorCode = null; val a45: PENDING = null; val a46: DOWNLOADING = null; val a47: DOWNLOADED = null; val a48: INSTALLING = null; val a49: INSTALLED = null; val a50: FAILED = null; val a51: CANCELED = null; val a52: CANCELING = null; val a53: REQUIRES_USER_CONFIRMATION = null; val a54: TRANSFERRING = null; val a55: COMPLETED = null; val a56: WAITING_FOR_WIFI = null; val a57: NOT_INSTALLED = null; val a58: NO_ERROR = null; val a59: ACTIVE_SESSIONS_LIMIT_EXCEEDED = null; val a60: MODULE_UNAVAILABLE = null; val a61: INVALID_REQUEST = null; val a62: SESSION_NOT_FOUND = null; val a63: ACCESS_DENIED = null; val a64: INCOMPATIBLE_WITH_EXISTING_SESSION = null; val a65: SERVICE_DIED = null; val a66: INSUFFICIENT_STORAGE = null; val a67: SPLITCOMPAT_EMULATION_ERROR = null; val a68: SPLITCOMPAT_VERIFICATION_ERROR = null; val a69: SPLITCOMPAT_COPY_ERROR = null; val a70: INTERNAL_ERROR = null; val a71: APP_UNAVAILABLE = null; val a72: UNAVAILABLE = null; val a73: DOWNLOAD_NOT_FOUND = null; val a74: NETWORK_UNRESTRICTED = null; val a75: APP_NOT_OWNED = null; val a76: CONFIRMATION_NOT_REQUIRED = null; val a77: UNRECOGNIZED_INSTALLATION = null; val a78: STORAGE_FILES = null; val a79: APK_ASSETS = null; val a80: split = null; val a81: module = null; val a82: install = null; val a83: deferred = null; val a84: dynamic = null; val a85: feature = null; val a86: android = null; val a87: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: SplitInstallManager = null; val a1: SplitInstallRequest = null; val a2: SplitInstallSessionState = null; val a3: deferredInstall = null; val a4: SplitCompat = null; val a5: AssetPackManager = null; val a6: startInstall = null; val a7: cancelInstall = null; val a8: getInstalledModules = null; val a9: getPackStates = null; val a10: SplitInstallHelper = null; val a11: SplitCompatApplication = null; val a12: AssetLocation = null; val a13: AssetPackException = null; val a14: AssetPackStorageMethod = null; val a15: MissingSplitsDetectingApplication = null; val a16: DeferredComponentManager = null; val a17: PlayStoreDeferredComponentManager = null; val a18: FlutterPlayStoreSplitApplication = null; val a19: PlayStoreDynamicFeatureManager = null; val a20: SplitInstallManagerPreLollipopExtensions = null; val a21: registerListener = null; val a22: unregisterListener = null; val a23: addModule = null; val a24: addLanguage = null; val a25: deferredLanguageInstall = null; val a26: deferredLanguageUninstall = null; val a27: startConfirmationDialogForResult = null; val a28: requestInstall = null; val a29: requestDeferredInstall = null; val a30: requestDeferredLanguageInstall = null; val a31: requestCancelInstall = null; val a32: requestSessionState = null; val a33: requestSessionStates = null; val a34: requestProgressFlow = null; val a35: loadLibrary = null; val a36: updateAppInfo = null; val a37: getSplitApkPath = null; val a38: installActivity = null; val a39: packStates = null; val a40: totalBytes = null; val a41: assetsPath = null; val a42: packSize = null; val a43: sessionId = null; val a44: errorCode = null; val a45: PENDING = null; val a46: DOWNLOADING = null; val a47: DOWNLOADED = null; val a48: INSTALLING = null; val a49: INSTALLED = null; val a50: FAILED = null; val a51: CANCELED = null; val a52: CANCELING = null; val a53: REQUIRES_USER_CONFIRMATION = null; val a54: TRANSFERRING = null; val a55: COMPLETED = null; val a56: WAITING_FOR_WIFI = null; val a57: NOT_INSTALLED = null; val a58: NO_ERROR = null; val a59: ACTIVE_SESSIONS_LIMIT_EXCEEDED = null; val a60: MODULE_UNAVAILABLE = null; val a61: INVALID_REQUEST = null; val a62: SESSION_NOT_FOUND = null; val a63: ACCESS_DENIED = null; val a64: INCOMPATIBLE_WITH_EXISTING_SESSION = null; val a65: SERVICE_DIED = null; val a66: INSUFFICIENT_STORAGE = null; val a67: SPLITCOMPAT_EMULATION_ERROR = null; val a68: SPLITCOMPAT_VERIFICATION_ERROR = null; val a69: SPLITCOMPAT_COPY_ERROR = null; val a70: INTERNAL_ERROR = null; val a71: APP_UNAVAILABLE = null; val a72: UNAVAILABLE = null; val a73: DOWNLOAD_NOT_FOUND = null; val a74: NETWORK_UNRESTRICTED = null; val a75: APP_NOT_OWNED = null; val a76: CONFIRMATION_NOT_REQUIRED = null; val a77: UNRECOGNIZED_INSTALLATION = null; val a78: STORAGE_FILES = null; val a79: APK_ASSETS = null; val a80: split = null; val a81: module = null; val a82: install = null; val a83: deferred = null; val a84: dynamic = null; val a85: feature = null; val a86: android = null; val a87: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "split", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: SplitInstalls = null; val a1: DynamicFeatureModule = null; val a2: FeatureDelivery = null; val a3: PlayFeatureDelivery = null; val a4: OnDemandModule = null; val a5: AssetPack = null; val a6: SplitInstallService = null; val a7: SplitInstallActivity = null; val a8: installService = null; val a9: installProvider = null; val a10: createPackageContext = null; val a11: emulateSplitInstall = null; val a12: newBuilder = null; val a13: setShouldGenerateError = null; val a14: DynamicFeatureNavEntryDecorator = null; val a15: rememberSplitInstallManager = null; val a16: INCOMPATIBLE_DEVICE = null; val a17: CONFIRMATION_INTERRUPTED = null; val a18: split = null; val a19: module = null; val a20: install = null; val a21: deferred = null; val a22: dynamic = null; val a23: feature = null; val a24: onDemand = null; val a25: fastFollow = null; val a26: android = null; val a27: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: SplitInstalls = null; val a1: DynamicFeatureModule = null; val a2: FeatureDelivery = null; val a3: PlayFeatureDelivery = null; val a4: OnDemandModule = null; val a5: AssetPack = null; val a6: SplitInstallService = null; val a7: SplitInstallActivity = null; val a8: installService = null; val a9: installProvider = null; val a10: createPackageContext = null; val a11: emulateSplitInstall = null; val a12: newBuilder = null; val a13: setShouldGenerateError = null; val a14: DynamicFeatureNavEntryDecorator = null; val a15: rememberSplitInstallManager = null; val a16: INCOMPATIBLE_DEVICE = null; val a17: CONFIRMATION_INTERRUPTED = null; val a18: split = null; val a19: module = null; val a20: install = null; val a21: deferred = null; val a22: dynamic = null; val a23: feature = null; val a24: onDemand = null; val a25: fastFollow = null; val a26: android = null; val a27: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun splitinstall413JsSwiftGroovyObjc() {
        // v0.1.413 split install audit: JS window dyes as before and SplitInstallHelper stays plain, Swift SplitInstallHelper stays plain, Groovy registerListener dyes, ObjC SplitInstallHelper stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "split", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = SplitInstallHelper; const a1 = PENDING; const a2 = split; const a3 = module; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = SplitInstallHelper; const a1 = PENDING; const a2 = split; const a3 = module; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "split", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = SplitInstallHelper; const a1 = PENDING; const a2 = split; const a3 = module; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = SplitInstallHelper; const a1 = PENDING; const a2 = split; const a3 = module; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "split", "let", "module", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: SplitInstallHelper = x; let a1: PENDING = x; let a2: split = x; let a3: module = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: SplitInstallHelper = x; let a1: PENDING = x; let a2: split = x; let a3: module = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "split", "let", "module", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: SplitInstallHelper = x; let a1: PENDING = x; let a2: split = x; let a3: module = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: SplitInstallHelper = x; let a1: PENDING = x; let a2: split = x; let a3: module = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "split", "var", "var", "let", "true"),
            keywords("var a0: SplitInstallHelper = x; var a1: PENDING = x; var a2: PHPickerViewController = x; var a3: split = x; var a4: module = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SplitInstallHelper = x; var a1: PENDING = x; var a2: PHPickerViewController = x; var a3: split = x; var a4: module = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "split", "var", "var", "let", "true"),
            keywords("var a0: SplitInstallHelper = x; var a1: PENDING = x; var a2: PHPickerViewController = x; var a3: split = x; var a4: module = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SplitInstallHelper = x; var a1: PENDING = x; var a2: PHPickerViewController = x; var a3: split = x; var a4: module = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("SplitInstallManager", "null", "SplitInstallRequest", "null", "SplitInstallSessionState", "null", "deferredInstall", "null", "SplitCompat", "null", "AssetPackManager", "null", "startInstall", "null", "cancelInstall", "null", "getInstalledModules", "null", "getPackStates", "null", "SplitInstallHelper", "null", "SplitCompatApplication", "null", "AssetLocation", "null", "AssetPackException", "null", "AssetPackStorageMethod", "null", "MissingSplitsDetectingApplication", "null", "DeferredComponentManager", "null", "PlayStoreDeferredComponentManager", "null", "FlutterPlayStoreSplitApplication", "null", "PlayStoreDynamicFeatureManager", "null", "SplitInstallManagerPreLollipopExtensions", "null", "registerListener", "null", "unregisterListener", "null", "addModule", "null", "addLanguage", "null", "deferredLanguageInstall", "null", "deferredLanguageUninstall", "null", "startConfirmationDialogForResult", "null", "requestInstall", "null", "requestDeferredInstall", "null", "requestDeferredLanguageInstall", "null", "requestCancelInstall", "null", "requestSessionState", "null", "requestSessionStates", "null", "requestProgressFlow", "null", "loadLibrary", "null", "updateAppInfo", "null", "getSplitApkPath", "null", "installActivity", "null", "packStates", "null", "totalBytes", "null", "assetsPath", "null", "packSize", "null", "sessionId", "null", "errorCode", "null", "PENDING", "null", "DOWNLOADING", "null", "DOWNLOADED", "null", "INSTALLING", "null", "INSTALLED", "null", "FAILED", "null", "CANCELED", "null", "CANCELING", "null", "REQUIRES_USER_CONFIRMATION", "null", "TRANSFERRING", "null", "COMPLETED", "null", "WAITING_FOR_WIFI", "null", "NOT_INSTALLED", "null", "NO_ERROR", "null", "ACTIVE_SESSIONS_LIMIT_EXCEEDED", "null", "MODULE_UNAVAILABLE", "null", "INVALID_REQUEST", "null", "SESSION_NOT_FOUND", "null", "ACCESS_DENIED", "null", "INCOMPATIBLE_WITH_EXISTING_SESSION", "null", "SERVICE_DIED", "null", "INSUFFICIENT_STORAGE", "null", "SPLITCOMPAT_EMULATION_ERROR", "null", "SPLITCOMPAT_VERIFICATION_ERROR", "null", "SPLITCOMPAT_COPY_ERROR", "null", "INTERNAL_ERROR", "null", "APP_UNAVAILABLE", "null", "UNAVAILABLE", "null", "DOWNLOAD_NOT_FOUND", "null", "NETWORK_UNRESTRICTED", "null", "APP_NOT_OWNED", "null", "CONFIRMATION_NOT_REQUIRED", "null", "UNRECOGNIZED_INSTALLATION", "null", "STORAGE_FILES", "null", "APK_ASSETS", "null", "split", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("SplitInstallManager a0 = null; SplitInstallRequest a1 = null; SplitInstallSessionState a2 = null; deferredInstall a3 = null; SplitCompat a4 = null; AssetPackManager a5 = null; startInstall a6 = null; cancelInstall a7 = null; getInstalledModules a8 = null; getPackStates a9 = null; SplitInstallHelper a10 = null; SplitCompatApplication a11 = null; AssetLocation a12 = null; AssetPackException a13 = null; AssetPackStorageMethod a14 = null; MissingSplitsDetectingApplication a15 = null; DeferredComponentManager a16 = null; PlayStoreDeferredComponentManager a17 = null; FlutterPlayStoreSplitApplication a18 = null; PlayStoreDynamicFeatureManager a19 = null; SplitInstallManagerPreLollipopExtensions a20 = null; registerListener a21 = null; unregisterListener a22 = null; addModule a23 = null; addLanguage a24 = null; deferredLanguageInstall a25 = null; deferredLanguageUninstall a26 = null; startConfirmationDialogForResult a27 = null; requestInstall a28 = null; requestDeferredInstall a29 = null; requestDeferredLanguageInstall a30 = null; requestCancelInstall a31 = null; requestSessionState a32 = null; requestSessionStates a33 = null; requestProgressFlow a34 = null; loadLibrary a35 = null; updateAppInfo a36 = null; getSplitApkPath a37 = null; installActivity a38 = null; packStates a39 = null; totalBytes a40 = null; assetsPath a41 = null; packSize a42 = null; sessionId a43 = null; errorCode a44 = null; PENDING a45 = null; DOWNLOADING a46 = null; DOWNLOADED a47 = null; INSTALLING a48 = null; INSTALLED a49 = null; FAILED a50 = null; CANCELED a51 = null; CANCELING a52 = null; REQUIRES_USER_CONFIRMATION a53 = null; TRANSFERRING a54 = null; COMPLETED a55 = null; WAITING_FOR_WIFI a56 = null; NOT_INSTALLED a57 = null; NO_ERROR a58 = null; ACTIVE_SESSIONS_LIMIT_EXCEEDED a59 = null; MODULE_UNAVAILABLE a60 = null; INVALID_REQUEST a61 = null; SESSION_NOT_FOUND a62 = null; ACCESS_DENIED a63 = null; INCOMPATIBLE_WITH_EXISTING_SESSION a64 = null; SERVICE_DIED a65 = null; INSUFFICIENT_STORAGE a66 = null; SPLITCOMPAT_EMULATION_ERROR a67 = null; SPLITCOMPAT_VERIFICATION_ERROR a68 = null; SPLITCOMPAT_COPY_ERROR a69 = null; INTERNAL_ERROR a70 = null; APP_UNAVAILABLE a71 = null; UNAVAILABLE a72 = null; DOWNLOAD_NOT_FOUND a73 = null; NETWORK_UNRESTRICTED a74 = null; APP_NOT_OWNED a75 = null; CONFIRMATION_NOT_REQUIRED a76 = null; UNRECOGNIZED_INSTALLATION a77 = null; STORAGE_FILES a78 = null; APK_ASSETS a79 = null; split a80 = null; module a81 = null; install a82 = null; deferred a83 = null; dynamic a84 = null; feature a85 = null; android a86 = null; androidx a87 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("SplitInstallManager a0 = null; SplitInstallRequest a1 = null; SplitInstallSessionState a2 = null; deferredInstall a3 = null; SplitCompat a4 = null; AssetPackManager a5 = null; startInstall a6 = null; cancelInstall a7 = null; getInstalledModules a8 = null; getPackStates a9 = null; SplitInstallHelper a10 = null; SplitCompatApplication a11 = null; AssetLocation a12 = null; AssetPackException a13 = null; AssetPackStorageMethod a14 = null; MissingSplitsDetectingApplication a15 = null; DeferredComponentManager a16 = null; PlayStoreDeferredComponentManager a17 = null; FlutterPlayStoreSplitApplication a18 = null; PlayStoreDynamicFeatureManager a19 = null; SplitInstallManagerPreLollipopExtensions a20 = null; registerListener a21 = null; unregisterListener a22 = null; addModule a23 = null; addLanguage a24 = null; deferredLanguageInstall a25 = null; deferredLanguageUninstall a26 = null; startConfirmationDialogForResult a27 = null; requestInstall a28 = null; requestDeferredInstall a29 = null; requestDeferredLanguageInstall a30 = null; requestCancelInstall a31 = null; requestSessionState a32 = null; requestSessionStates a33 = null; requestProgressFlow a34 = null; loadLibrary a35 = null; updateAppInfo a36 = null; getSplitApkPath a37 = null; installActivity a38 = null; packStates a39 = null; totalBytes a40 = null; assetsPath a41 = null; packSize a42 = null; sessionId a43 = null; errorCode a44 = null; PENDING a45 = null; DOWNLOADING a46 = null; DOWNLOADED a47 = null; INSTALLING a48 = null; INSTALLED a49 = null; FAILED a50 = null; CANCELED a51 = null; CANCELING a52 = null; REQUIRES_USER_CONFIRMATION a53 = null; TRANSFERRING a54 = null; COMPLETED a55 = null; WAITING_FOR_WIFI a56 = null; NOT_INSTALLED a57 = null; NO_ERROR a58 = null; ACTIVE_SESSIONS_LIMIT_EXCEEDED a59 = null; MODULE_UNAVAILABLE a60 = null; INVALID_REQUEST a61 = null; SESSION_NOT_FOUND a62 = null; ACCESS_DENIED a63 = null; INCOMPATIBLE_WITH_EXISTING_SESSION a64 = null; SERVICE_DIED a65 = null; INSUFFICIENT_STORAGE a66 = null; SPLITCOMPAT_EMULATION_ERROR a67 = null; SPLITCOMPAT_VERIFICATION_ERROR a68 = null; SPLITCOMPAT_COPY_ERROR a69 = null; INTERNAL_ERROR a70 = null; APP_UNAVAILABLE a71 = null; UNAVAILABLE a72 = null; DOWNLOAD_NOT_FOUND a73 = null; NETWORK_UNRESTRICTED a74 = null; APP_NOT_OWNED a75 = null; CONFIRMATION_NOT_REQUIRED a76 = null; UNRECOGNIZED_INSTALLATION a77 = null; STORAGE_FILES a78 = null; APK_ASSETS a79 = null; split a80 = null; module a81 = null; install a82 = null; deferred a83 = null; dynamic a84 = null; feature a85 = null; android a86 = null; androidx a87 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "split", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("SplitInstalls a0 = null; DynamicFeatureModule a1 = null; FeatureDelivery a2 = null; PlayFeatureDelivery a3 = null; OnDemandModule a4 = null; AssetPack a5 = null; SplitInstallService a6 = null; SplitInstallActivity a7 = null; installService a8 = null; installProvider a9 = null; createPackageContext a10 = null; emulateSplitInstall a11 = null; newBuilder a12 = null; setShouldGenerateError a13 = null; DynamicFeatureNavEntryDecorator a14 = null; rememberSplitInstallManager a15 = null; INCOMPATIBLE_DEVICE a16 = null; CONFIRMATION_INTERRUPTED a17 = null; split a18 = null; module a19 = null; install a20 = null; deferred a21 = null; dynamic a22 = null; feature a23 = null; onDemand a24 = null; fastFollow a25 = null; android a26 = null; androidx a27 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("SplitInstalls a0 = null; DynamicFeatureModule a1 = null; FeatureDelivery a2 = null; PlayFeatureDelivery a3 = null; OnDemandModule a4 = null; AssetPack a5 = null; SplitInstallService a6 = null; SplitInstallActivity a7 = null; installService a8 = null; installProvider a9 = null; createPackageContext a10 = null; emulateSplitInstall a11 = null; newBuilder a12 = null; setShouldGenerateError a13 = null; DynamicFeatureNavEntryDecorator a14 = null; rememberSplitInstallManager a15 = null; INCOMPATIBLE_DEVICE a16 = null; CONFIRMATION_INTERRUPTED a17 = null; split a18 = null; module a19 = null; install a20 = null; deferred a21 = null; dynamic a22 = null; feature a23 = null; onDemand a24 = null; fastFollow a25 = null; android a26 = null; androidx a27 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SplitInstallHelper *a0 = nil; PENDING *a1 = nil; PHPickerViewController *a2 = nil; split *a3 = nil; module *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SplitInstallHelper *a0 = nil; PENDING *a1 = nil; PHPickerViewController *a2 = nil; split *a3 = nil; module *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SplitInstallHelper *a0 = nil; PENDING *a1 = nil; PHPickerViewController *a2 = nil; split *a3 = nil; module *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SplitInstallHelper *a0 = nil; PENDING *a1 = nil; PHPickerViewController *a2 = nil; split *a3 = nil; module *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun splitinstall413DartCsHtmlPythonConfirm() {
        // v0.1.413 split install audit: Dart ImagePicker dyes as before and SplitInstallHelper stays plain, C# FileOpenPicker dyes as before; HTML data-splitinstall and split dye as before, Python SplitInstallHelper stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "ImagePicker", "var", "split", "var", "var", "var", "var", "true"),
            keywords("var a0: SplitInstallHelper = x; var a1: deferredInstall = x; var a2: ImagePicker = x; var a3: split = x; var a4: module = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SplitInstallHelper = x; var a1: deferredInstall = x; var a2: ImagePicker = x; var a3: split = x; var a4: module = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "ImagePicker", "var", "split", "var", "var", "var", "var", "true"),
            keywords("var a0: SplitInstallHelper = x; var a1: deferredInstall = x; var a2: ImagePicker = x; var a3: split = x; var a4: module = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SplitInstallHelper = x; var a1: deferredInstall = x; var a2: ImagePicker = x; var a3: split = x; var a4: module = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("SplitInstallHelper a0 = null; PENDING a1 = null; FileOpenPicker a2 = null; split a3 = null; module a4 = null; windows a5 = null; system a6 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("SplitInstallHelper a0 = null; PENDING a1 = null; FileOpenPicker a2 = null; split a3 = null; module a4 = null; windows a5 = null; system a6 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("SplitInstallHelper a0 = null; PENDING a1 = null; FileOpenPicker a2 = null; split a3 = null; module a4 = null; windows a5 = null; system a6 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("SplitInstallHelper a0 = null; PENDING a1 = null; FileOpenPicker a2 = null; split a3 = null; module a4 = null; windows a5 = null; system a6 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-splitinstall", "split", "</div", "<script", "</script"),
            keywords("<div data-splitinstall=\"secret\" split=\"x\"></div><script>const a = split;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-splitinstall=\"secret\" split=\"x\"></div><script>const a = split;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-splitinstall", "split", "</div", "<script", "</script"),
            keywords("<div data-splitinstall=\"secret\" split=\"x\"></div><script>const a = split;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-splitinstall=\"secret\" split=\"x\"></div><script>const a = split;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("split", "Tk", "socket", "True"),
            keywords("a = SplitInstallHelper\nb = PENDING\nc = split\nd = module\ne = deferredInstall\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SplitInstallHelper\nb = PENDING\nc = split\nd = module\ne = deferredInstall\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("split", "Tk", "socket", "True"),
            keywords("a = SplitInstallHelper\nb = PENDING\nc = split\nd = module\ne = deferredInstall\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SplitInstallHelper\nb = PENDING\nc = split\nd = module\ne = deferredInstall\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: SplitInstallScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SplitInstallScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 413\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 413\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 413\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 413\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SplitInstallScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SplitInstallScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 413; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 413; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 413\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 413\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 413\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 413\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 413; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 413; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 413; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 413; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: SplitInstallScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SplitInstallScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 413\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 413\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 413\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 413\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SplitInstallScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SplitInstallScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 413; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 413; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 413\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 413\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 413\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 413\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 413; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 413; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 413; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 413; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("SplitInstallScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SplitInstallScreen true", SyntaxLanguage.PLAIN)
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
            keywords("SplitInstallScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SplitInstallScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
