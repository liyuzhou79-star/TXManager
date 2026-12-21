package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageReviewTest: review audit tests
 * in v0.1.387 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class). */
class SyntaxLanguageReviewTest {

    @Test
    fun review387KotlinJavaScala() {
        // v0.1.387 review audit: Kotlin ReviewException and IntegrityManager, Java ReviewException, Scala ReviewException, ReviewManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "ReviewManager", "val", "ReviewInfo", "val", "ReviewManagerFactory", "val", "FakeReviewManager", "val", "ReviewException", "val", "ReviewErrorCode", "val", "AppUpdateManager", "val", "AppUpdateManagerFactory", "val", "AppUpdateInfo", "val", "AppUpdateOptions", "val", "AppUpdateType", "val", "UpdateAvailability", "val", "InstallState", "val", "InstallStateUpdatedListener", "val", "InstallStatus", "val", "InstallErrorCode", "val", "FakeAppUpdateManager", "val", "IntegrityManager", "val", "IntegrityManagerFactory", "val", "IntegrityTokenRequest", "val", "IntegrityTokenResponse", "val", "StandardIntegrityManager", "val", "StandardIntegrityTokenProvider", "val", "PrepareIntegrityTokenRequest", "val", "StandardIntegrityTokenRequest", "val", "StandardIntegrityToken", "val", "IntegrityDialogRequest", "val", "IntegrityServiceException", "val", "StandardIntegrityException", "val", "IntegrityErrorCode", "val", "StandardIntegrityErrorCode", "val", "AssetPackManager", "val", "AssetPackManagerFactory", "val", "AssetPackState", "val", "AssetPackLocation", "val", "AssetPackStates", "val", "AssetPackStateUpdateListener", "val", "AssetPackErrorCode", "val", "AssetPackStatus", "val", "FakeAssetPackManager", "val", "SplitInstallManager", "val", "SplitInstallManagerFactory", "val", "SplitInstallSessionState", "val", "SplitInstallStateUpdatedListener", "val", "SplitInstallRequest", "val", "SplitInstallException", "val", "SplitInstallErrorCode", "val", "SplitInstallSessionStatus", "val", "FakeSplitInstallManager", "val", "SplitCompat", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: ReviewManager = x; val a1: ReviewInfo = x; val a2: ReviewManagerFactory = x; val a3: FakeReviewManager = x; val a4: ReviewException = x; val a5: ReviewErrorCode = x; val a6: AppUpdateManager = x; val a7: AppUpdateManagerFactory = x; val a8: AppUpdateInfo = x; val a9: AppUpdateOptions = x; val a10: AppUpdateType = x; val a11: UpdateAvailability = x; val a12: InstallState = x; val a13: InstallStateUpdatedListener = x; val a14: InstallStatus = x; val a15: InstallErrorCode = x; val a16: FakeAppUpdateManager = x; val a17: IntegrityManager = x; val a18: IntegrityManagerFactory = x; val a19: IntegrityTokenRequest = x; val a20: IntegrityTokenResponse = x; val a21: StandardIntegrityManager = x; val a22: StandardIntegrityTokenProvider = x; val a23: PrepareIntegrityTokenRequest = x; val a24: StandardIntegrityTokenRequest = x; val a25: StandardIntegrityToken = x; val a26: IntegrityDialogRequest = x; val a27: IntegrityServiceException = x; val a28: StandardIntegrityException = x; val a29: IntegrityErrorCode = x; val a30: StandardIntegrityErrorCode = x; val a31: AssetPackManager = x; val a32: AssetPackManagerFactory = x; val a33: AssetPackState = x; val a34: AssetPackLocation = x; val a35: AssetPackStates = x; val a36: AssetPackStateUpdateListener = x; val a37: AssetPackErrorCode = x; val a38: AssetPackStatus = x; val a39: FakeAssetPackManager = x; val a40: SplitInstallManager = x; val a41: SplitInstallManagerFactory = x; val a42: SplitInstallSessionState = x; val a43: SplitInstallStateUpdatedListener = x; val a44: SplitInstallRequest = x; val a45: SplitInstallException = x; val a46: SplitInstallErrorCode = x; val a47: SplitInstallSessionStatus = x; val a48: FakeSplitInstallManager = x; val a49: SplitCompat = x; val a50: review = x; val a51: update = x; val a52: android = x; val a53: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ReviewManager = x; val a1: ReviewInfo = x; val a2: ReviewManagerFactory = x; val a3: FakeReviewManager = x; val a4: ReviewException = x; val a5: ReviewErrorCode = x; val a6: AppUpdateManager = x; val a7: AppUpdateManagerFactory = x; val a8: AppUpdateInfo = x; val a9: AppUpdateOptions = x; val a10: AppUpdateType = x; val a11: UpdateAvailability = x; val a12: InstallState = x; val a13: InstallStateUpdatedListener = x; val a14: InstallStatus = x; val a15: InstallErrorCode = x; val a16: FakeAppUpdateManager = x; val a17: IntegrityManager = x; val a18: IntegrityManagerFactory = x; val a19: IntegrityTokenRequest = x; val a20: IntegrityTokenResponse = x; val a21: StandardIntegrityManager = x; val a22: StandardIntegrityTokenProvider = x; val a23: PrepareIntegrityTokenRequest = x; val a24: StandardIntegrityTokenRequest = x; val a25: StandardIntegrityToken = x; val a26: IntegrityDialogRequest = x; val a27: IntegrityServiceException = x; val a28: StandardIntegrityException = x; val a29: IntegrityErrorCode = x; val a30: StandardIntegrityErrorCode = x; val a31: AssetPackManager = x; val a32: AssetPackManagerFactory = x; val a33: AssetPackState = x; val a34: AssetPackLocation = x; val a35: AssetPackStates = x; val a36: AssetPackStateUpdateListener = x; val a37: AssetPackErrorCode = x; val a38: AssetPackStatus = x; val a39: FakeAssetPackManager = x; val a40: SplitInstallManager = x; val a41: SplitInstallManagerFactory = x; val a42: SplitInstallSessionState = x; val a43: SplitInstallStateUpdatedListener = x; val a44: SplitInstallRequest = x; val a45: SplitInstallException = x; val a46: SplitInstallErrorCode = x; val a47: SplitInstallSessionStatus = x; val a48: FakeSplitInstallManager = x; val a49: SplitCompat = x; val a50: review = x; val a51: update = x; val a52: android = x; val a53: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "requestReviewFlow", "val", "launchReviewFlow", "val", "requestReview", "val", "launchReview", "val", "getErrorCode", "val", "getAppUpdateInfo", "val", "startUpdateFlow", "val", "startUpdateFlowForResult", "val", "completeUpdate", "val", "registerListener", "val", "unregisterListener", "val", "updateAvailability", "val", "isUpdateTypeAllowed", "val", "availableVersionCode", "val", "clientVersionStalenessDays", "val", "updatePriority", "val", "installStatus", "val", "bytesDownloaded", "val", "totalBytesToDownload", "val", "onStateUpdate", "val", "requestIntegrityToken", "val", "prepareIntegrityToken", "val", "createStandard", "val", "setCloudProjectNumber", "val", "setNonce", "val", "setRequestHash", "val", "showDialog", "val", "val", "getPackStates", "val", "val", "val", "removePack", "val", "getPackLocation", "val", "showConfirmationDialog", "val", "showCellularDataConfirmation", "val", "transferProgressPercentage", "val", "startInstall", "val", "cancelInstall", "val", "deferredInstall", "val", "deferredUninstall", "val", "getSessionState", "val", "getSessionStates", "val", "getInstalledModules", "val", "sessionId", "val", "moduleNames", "val", "resolutionIntent", "val", "PLAY_STORE_NOT_FOUND", "val", "UPDATE_AVAILABLE", "val", "UPDATE_NOT_AVAILABLE", "val", "DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS", "val", "API_NOT_AVAILABLE", "val", "NETWORK_ERROR", "val", "PLAY_SERVICES_NOT_FOUND", "val", "APP_UID_MISMATCH", "val", "TOO_MANY_REQUESTS", "val", "CANNOT_BIND_TO_SERVICE", "val", "GOOGLE_SERVER_UNAVAILABLE", "val", "INTEGRITY_TOKEN_PROVIDER_INVALID", "val", "REQUIRES_UI_INTENT", "val", "NO_ERROR", "val", "INTERNAL_ERROR", "val", "INVALID_REQUEST", "val", "val", "DOWNLOADED", "val", "DOWNLOADING", "val", "PENDING", "val", "FAILED", "val", "INSTALLED", "val", "INSTALLING", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: requestReviewFlow = x; val a1: launchReviewFlow = x; val a2: requestReview = x; val a3: launchReview = x; val a4: getErrorCode = x; val a5: getAppUpdateInfo = x; val a6: startUpdateFlow = x; val a7: startUpdateFlowForResult = x; val a8: completeUpdate = x; val a9: registerListener = x; val a10: unregisterListener = x; val a11: updateAvailability = x; val a12: isUpdateTypeAllowed = x; val a13: availableVersionCode = x; val a14: clientVersionStalenessDays = x; val a15: updatePriority = x; val a16: installStatus = x; val a17: bytesDownloaded = x; val a18: totalBytesToDownload = x; val a19: onStateUpdate = x; val a20: requestIntegrityToken = x; val a21: prepareIntegrityToken = x; val a22: createStandard = x; val a23: setCloudProjectNumber = x; val a24: setNonce = x; val a25: setRequestHash = x; val a26: showDialog = x; val a27: token = x; val a28: getPackStates = x; val a29: fetch = x; val a30: cancel = x; val a31: removePack = x; val a32: getPackLocation = x; val a33: showConfirmationDialog = x; val a34: showCellularDataConfirmation = x; val a35: transferProgressPercentage = x; val a36: startInstall = x; val a37: cancelInstall = x; val a38: deferredInstall = x; val a39: deferredUninstall = x; val a40: getSessionState = x; val a41: getSessionStates = x; val a42: getInstalledModules = x; val a43: sessionId = x; val a44: moduleNames = x; val a45: resolutionIntent = x; val a46: PLAY_STORE_NOT_FOUND = x; val a47: UPDATE_AVAILABLE = x; val a48: UPDATE_NOT_AVAILABLE = x; val a49: DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS = x; val a50: API_NOT_AVAILABLE = x; val a51: NETWORK_ERROR = x; val a52: PLAY_SERVICES_NOT_FOUND = x; val a53: APP_UID_MISMATCH = x; val a54: TOO_MANY_REQUESTS = x; val a55: CANNOT_BIND_TO_SERVICE = x; val a56: GOOGLE_SERVER_UNAVAILABLE = x; val a57: INTEGRITY_TOKEN_PROVIDER_INVALID = x; val a58: REQUIRES_UI_INTENT = x; val a59: NO_ERROR = x; val a60: INTERNAL_ERROR = x; val a61: INVALID_REQUEST = x; val a62: FLEXIBLE = x; val a63: DOWNLOADED = x; val a64: DOWNLOADING = x; val a65: PENDING = x; val a66: FAILED = x; val a67: INSTALLED = x; val a68: INSTALLING = x; val a69: create = x; val a70: builder = x; val a71: build = x; val a72: getStatusCode = x; val a73: review = x; val a74: update = x; val a75: android = x; val a76: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: requestReviewFlow = x; val a1: launchReviewFlow = x; val a2: requestReview = x; val a3: launchReview = x; val a4: getErrorCode = x; val a5: getAppUpdateInfo = x; val a6: startUpdateFlow = x; val a7: startUpdateFlowForResult = x; val a8: completeUpdate = x; val a9: registerListener = x; val a10: unregisterListener = x; val a11: updateAvailability = x; val a12: isUpdateTypeAllowed = x; val a13: availableVersionCode = x; val a14: clientVersionStalenessDays = x; val a15: updatePriority = x; val a16: installStatus = x; val a17: bytesDownloaded = x; val a18: totalBytesToDownload = x; val a19: onStateUpdate = x; val a20: requestIntegrityToken = x; val a21: prepareIntegrityToken = x; val a22: createStandard = x; val a23: setCloudProjectNumber = x; val a24: setNonce = x; val a25: setRequestHash = x; val a26: showDialog = x; val a27: token = x; val a28: getPackStates = x; val a29: fetch = x; val a30: cancel = x; val a31: removePack = x; val a32: getPackLocation = x; val a33: showConfirmationDialog = x; val a34: showCellularDataConfirmation = x; val a35: transferProgressPercentage = x; val a36: startInstall = x; val a37: cancelInstall = x; val a38: deferredInstall = x; val a39: deferredUninstall = x; val a40: getSessionState = x; val a41: getSessionStates = x; val a42: getInstalledModules = x; val a43: sessionId = x; val a44: moduleNames = x; val a45: resolutionIntent = x; val a46: PLAY_STORE_NOT_FOUND = x; val a47: UPDATE_AVAILABLE = x; val a48: UPDATE_NOT_AVAILABLE = x; val a49: DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS = x; val a50: API_NOT_AVAILABLE = x; val a51: NETWORK_ERROR = x; val a52: PLAY_SERVICES_NOT_FOUND = x; val a53: APP_UID_MISMATCH = x; val a54: TOO_MANY_REQUESTS = x; val a55: CANNOT_BIND_TO_SERVICE = x; val a56: GOOGLE_SERVER_UNAVAILABLE = x; val a57: INTEGRITY_TOKEN_PROVIDER_INVALID = x; val a58: REQUIRES_UI_INTENT = x; val a59: NO_ERROR = x; val a60: INTERNAL_ERROR = x; val a61: INVALID_REQUEST = x; val a62: FLEXIBLE = x; val a63: DOWNLOADED = x; val a64: DOWNLOADING = x; val a65: PENDING = x; val a66: FAILED = x; val a67: INSTALLED = x; val a68: INSTALLING = x; val a69: create = x; val a70: builder = x; val a71: build = x; val a72: getStatusCode = x; val a73: review = x; val a74: update = x; val a75: android = x; val a76: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("ReviewManager", "null", "ReviewInfo", "null", "ReviewManagerFactory", "null", "FakeReviewManager", "null", "ReviewException", "null", "ReviewErrorCode", "null", "AppUpdateManager", "null", "AppUpdateManagerFactory", "null", "AppUpdateInfo", "null", "AppUpdateOptions", "null", "AppUpdateType", "null", "UpdateAvailability", "null", "InstallState", "null", "InstallStateUpdatedListener", "null", "InstallStatus", "null", "InstallErrorCode", "null", "FakeAppUpdateManager", "null", "IntegrityManager", "null", "IntegrityManagerFactory", "null", "IntegrityTokenRequest", "null", "IntegrityTokenResponse", "null", "StandardIntegrityManager", "null", "StandardIntegrityTokenProvider", "null", "PrepareIntegrityTokenRequest", "null", "StandardIntegrityTokenRequest", "null", "StandardIntegrityToken", "null", "IntegrityDialogRequest", "null", "IntegrityServiceException", "null", "StandardIntegrityException", "null", "IntegrityErrorCode", "null", "StandardIntegrityErrorCode", "null", "AssetPackManager", "null", "AssetPackManagerFactory", "null", "AssetPackState", "null", "AssetPackLocation", "null", "AssetPackStates", "null", "AssetPackStateUpdateListener", "null", "AssetPackErrorCode", "null", "AssetPackStatus", "null", "FakeAssetPackManager", "null", "SplitInstallManager", "null", "SplitInstallManagerFactory", "null", "SplitInstallSessionState", "null", "SplitInstallStateUpdatedListener", "null", "SplitInstallRequest", "null", "SplitInstallException", "null", "SplitInstallErrorCode", "null", "SplitInstallSessionStatus", "null", "FakeSplitInstallManager", "null", "SplitCompat", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("ReviewManager a0 = null; ReviewInfo a1 = null; ReviewManagerFactory a2 = null; FakeReviewManager a3 = null; ReviewException a4 = null; ReviewErrorCode a5 = null; AppUpdateManager a6 = null; AppUpdateManagerFactory a7 = null; AppUpdateInfo a8 = null; AppUpdateOptions a9 = null; AppUpdateType a10 = null; UpdateAvailability a11 = null; InstallState a12 = null; InstallStateUpdatedListener a13 = null; InstallStatus a14 = null; InstallErrorCode a15 = null; FakeAppUpdateManager a16 = null; IntegrityManager a17 = null; IntegrityManagerFactory a18 = null; IntegrityTokenRequest a19 = null; IntegrityTokenResponse a20 = null; StandardIntegrityManager a21 = null; StandardIntegrityTokenProvider a22 = null; PrepareIntegrityTokenRequest a23 = null; StandardIntegrityTokenRequest a24 = null; StandardIntegrityToken a25 = null; IntegrityDialogRequest a26 = null; IntegrityServiceException a27 = null; StandardIntegrityException a28 = null; IntegrityErrorCode a29 = null; StandardIntegrityErrorCode a30 = null; AssetPackManager a31 = null; AssetPackManagerFactory a32 = null; AssetPackState a33 = null; AssetPackLocation a34 = null; AssetPackStates a35 = null; AssetPackStateUpdateListener a36 = null; AssetPackErrorCode a37 = null; AssetPackStatus a38 = null; FakeAssetPackManager a39 = null; SplitInstallManager a40 = null; SplitInstallManagerFactory a41 = null; SplitInstallSessionState a42 = null; SplitInstallStateUpdatedListener a43 = null; SplitInstallRequest a44 = null; SplitInstallException a45 = null; SplitInstallErrorCode a46 = null; SplitInstallSessionStatus a47 = null; FakeSplitInstallManager a48 = null; SplitCompat a49 = null; review a50 = null; update a51 = null; android a52 = null; androidx a53 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("ReviewManager a0 = null; ReviewInfo a1 = null; ReviewManagerFactory a2 = null; FakeReviewManager a3 = null; ReviewException a4 = null; ReviewErrorCode a5 = null; AppUpdateManager a6 = null; AppUpdateManagerFactory a7 = null; AppUpdateInfo a8 = null; AppUpdateOptions a9 = null; AppUpdateType a10 = null; UpdateAvailability a11 = null; InstallState a12 = null; InstallStateUpdatedListener a13 = null; InstallStatus a14 = null; InstallErrorCode a15 = null; FakeAppUpdateManager a16 = null; IntegrityManager a17 = null; IntegrityManagerFactory a18 = null; IntegrityTokenRequest a19 = null; IntegrityTokenResponse a20 = null; StandardIntegrityManager a21 = null; StandardIntegrityTokenProvider a22 = null; PrepareIntegrityTokenRequest a23 = null; StandardIntegrityTokenRequest a24 = null; StandardIntegrityToken a25 = null; IntegrityDialogRequest a26 = null; IntegrityServiceException a27 = null; StandardIntegrityException a28 = null; IntegrityErrorCode a29 = null; StandardIntegrityErrorCode a30 = null; AssetPackManager a31 = null; AssetPackManagerFactory a32 = null; AssetPackState a33 = null; AssetPackLocation a34 = null; AssetPackStates a35 = null; AssetPackStateUpdateListener a36 = null; AssetPackErrorCode a37 = null; AssetPackStatus a38 = null; FakeAssetPackManager a39 = null; SplitInstallManager a40 = null; SplitInstallManagerFactory a41 = null; SplitInstallSessionState a42 = null; SplitInstallStateUpdatedListener a43 = null; SplitInstallRequest a44 = null; SplitInstallException a45 = null; SplitInstallErrorCode a46 = null; SplitInstallSessionStatus a47 = null; FakeSplitInstallManager a48 = null; SplitCompat a49 = null; review a50 = null; update a51 = null; android a52 = null; androidx a53 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("requestReviewFlow", "null", "launchReviewFlow", "null", "requestReview", "null", "launchReview", "null", "getErrorCode", "null", "getAppUpdateInfo", "null", "startUpdateFlow", "null", "startUpdateFlowForResult", "null", "completeUpdate", "null", "registerListener", "null", "unregisterListener", "null", "updateAvailability", "null", "isUpdateTypeAllowed", "null", "availableVersionCode", "null", "clientVersionStalenessDays", "null", "updatePriority", "null", "installStatus", "null", "bytesDownloaded", "null", "totalBytesToDownload", "null", "onStateUpdate", "null", "requestIntegrityToken", "null", "prepareIntegrityToken", "null", "createStandard", "null", "setCloudProjectNumber", "null", "setNonce", "null", "setRequestHash", "null", "showDialog", "null", "null", "getPackStates", "null", "null", "null", "removePack", "null", "getPackLocation", "null", "showConfirmationDialog", "null", "showCellularDataConfirmation", "null", "transferProgressPercentage", "null", "startInstall", "null", "cancelInstall", "null", "deferredInstall", "null", "deferredUninstall", "null", "getSessionState", "null", "getSessionStates", "null", "getInstalledModules", "null", "sessionId", "null", "moduleNames", "null", "resolutionIntent", "null", "PLAY_STORE_NOT_FOUND", "null", "UPDATE_AVAILABLE", "null", "UPDATE_NOT_AVAILABLE", "null", "DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS", "null", "API_NOT_AVAILABLE", "null", "NETWORK_ERROR", "null", "PLAY_SERVICES_NOT_FOUND", "null", "APP_UID_MISMATCH", "null", "TOO_MANY_REQUESTS", "null", "CANNOT_BIND_TO_SERVICE", "null", "GOOGLE_SERVER_UNAVAILABLE", "null", "INTEGRITY_TOKEN_PROVIDER_INVALID", "null", "REQUIRES_UI_INTENT", "null", "NO_ERROR", "null", "INTERNAL_ERROR", "null", "INVALID_REQUEST", "null", "null", "DOWNLOADED", "null", "DOWNLOADING", "null", "PENDING", "null", "FAILED", "null", "INSTALLED", "null", "INSTALLING", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("requestReviewFlow a0 = null; launchReviewFlow a1 = null; requestReview a2 = null; launchReview a3 = null; getErrorCode a4 = null; getAppUpdateInfo a5 = null; startUpdateFlow a6 = null; startUpdateFlowForResult a7 = null; completeUpdate a8 = null; registerListener a9 = null; unregisterListener a10 = null; updateAvailability a11 = null; isUpdateTypeAllowed a12 = null; availableVersionCode a13 = null; clientVersionStalenessDays a14 = null; updatePriority a15 = null; installStatus a16 = null; bytesDownloaded a17 = null; totalBytesToDownload a18 = null; onStateUpdate a19 = null; requestIntegrityToken a20 = null; prepareIntegrityToken a21 = null; createStandard a22 = null; setCloudProjectNumber a23 = null; setNonce a24 = null; setRequestHash a25 = null; showDialog a26 = null; token a27 = null; getPackStates a28 = null; fetch a29 = null; cancel a30 = null; removePack a31 = null; getPackLocation a32 = null; showConfirmationDialog a33 = null; showCellularDataConfirmation a34 = null; transferProgressPercentage a35 = null; startInstall a36 = null; cancelInstall a37 = null; deferredInstall a38 = null; deferredUninstall a39 = null; getSessionState a40 = null; getSessionStates a41 = null; getInstalledModules a42 = null; sessionId a43 = null; moduleNames a44 = null; resolutionIntent a45 = null; PLAY_STORE_NOT_FOUND a46 = null; UPDATE_AVAILABLE a47 = null; UPDATE_NOT_AVAILABLE a48 = null; DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS a49 = null; API_NOT_AVAILABLE a50 = null; NETWORK_ERROR a51 = null; PLAY_SERVICES_NOT_FOUND a52 = null; APP_UID_MISMATCH a53 = null; TOO_MANY_REQUESTS a54 = null; CANNOT_BIND_TO_SERVICE a55 = null; GOOGLE_SERVER_UNAVAILABLE a56 = null; INTEGRITY_TOKEN_PROVIDER_INVALID a57 = null; REQUIRES_UI_INTENT a58 = null; NO_ERROR a59 = null; INTERNAL_ERROR a60 = null; INVALID_REQUEST a61 = null; FLEXIBLE a62 = null; DOWNLOADED a63 = null; DOWNLOADING a64 = null; PENDING a65 = null; FAILED a66 = null; INSTALLED a67 = null; INSTALLING a68 = null; create a69 = null; builder a70 = null; build a71 = null; getStatusCode a72 = null; review a73 = null; update a74 = null; android a75 = null; androidx a76 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("requestReviewFlow a0 = null; launchReviewFlow a1 = null; requestReview a2 = null; launchReview a3 = null; getErrorCode a4 = null; getAppUpdateInfo a5 = null; startUpdateFlow a6 = null; startUpdateFlowForResult a7 = null; completeUpdate a8 = null; registerListener a9 = null; unregisterListener a10 = null; updateAvailability a11 = null; isUpdateTypeAllowed a12 = null; availableVersionCode a13 = null; clientVersionStalenessDays a14 = null; updatePriority a15 = null; installStatus a16 = null; bytesDownloaded a17 = null; totalBytesToDownload a18 = null; onStateUpdate a19 = null; requestIntegrityToken a20 = null; prepareIntegrityToken a21 = null; createStandard a22 = null; setCloudProjectNumber a23 = null; setNonce a24 = null; setRequestHash a25 = null; showDialog a26 = null; token a27 = null; getPackStates a28 = null; fetch a29 = null; cancel a30 = null; removePack a31 = null; getPackLocation a32 = null; showConfirmationDialog a33 = null; showCellularDataConfirmation a34 = null; transferProgressPercentage a35 = null; startInstall a36 = null; cancelInstall a37 = null; deferredInstall a38 = null; deferredUninstall a39 = null; getSessionState a40 = null; getSessionStates a41 = null; getInstalledModules a42 = null; sessionId a43 = null; moduleNames a44 = null; resolutionIntent a45 = null; PLAY_STORE_NOT_FOUND a46 = null; UPDATE_AVAILABLE a47 = null; UPDATE_NOT_AVAILABLE a48 = null; DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS a49 = null; API_NOT_AVAILABLE a50 = null; NETWORK_ERROR a51 = null; PLAY_SERVICES_NOT_FOUND a52 = null; APP_UID_MISMATCH a53 = null; TOO_MANY_REQUESTS a54 = null; CANNOT_BIND_TO_SERVICE a55 = null; GOOGLE_SERVER_UNAVAILABLE a56 = null; INTEGRITY_TOKEN_PROVIDER_INVALID a57 = null; REQUIRES_UI_INTENT a58 = null; NO_ERROR a59 = null; INTERNAL_ERROR a60 = null; INVALID_REQUEST a61 = null; FLEXIBLE a62 = null; DOWNLOADED a63 = null; DOWNLOADING a64 = null; PENDING a65 = null; FAILED a66 = null; INSTALLED a67 = null; INSTALLING a68 = null; create a69 = null; builder a70 = null; build a71 = null; getStatusCode a72 = null; review a73 = null; update a74 = null; android a75 = null; androidx a76 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "ReviewManager", "null", "val", "ReviewInfo", "null", "val", "ReviewManagerFactory", "null", "val", "FakeReviewManager", "null", "val", "ReviewException", "null", "val", "ReviewErrorCode", "null", "val", "AppUpdateManager", "null", "val", "AppUpdateManagerFactory", "null", "val", "AppUpdateInfo", "null", "val", "AppUpdateOptions", "null", "val", "AppUpdateType", "null", "val", "UpdateAvailability", "null", "val", "InstallState", "null", "val", "InstallStateUpdatedListener", "null", "val", "InstallStatus", "null", "val", "InstallErrorCode", "null", "val", "FakeAppUpdateManager", "null", "val", "IntegrityManager", "null", "val", "IntegrityManagerFactory", "null", "val", "IntegrityTokenRequest", "null", "val", "IntegrityTokenResponse", "null", "val", "StandardIntegrityManager", "null", "val", "StandardIntegrityTokenProvider", "null", "val", "PrepareIntegrityTokenRequest", "null", "val", "StandardIntegrityTokenRequest", "null", "val", "StandardIntegrityToken", "null", "val", "IntegrityDialogRequest", "null", "val", "IntegrityServiceException", "null", "val", "StandardIntegrityException", "null", "val", "IntegrityErrorCode", "null", "val", "StandardIntegrityErrorCode", "null", "val", "AssetPackManager", "null", "val", "AssetPackManagerFactory", "null", "val", "AssetPackState", "null", "val", "AssetPackLocation", "null", "val", "AssetPackStates", "null", "val", "AssetPackStateUpdateListener", "null", "val", "AssetPackErrorCode", "null", "val", "AssetPackStatus", "null", "val", "FakeAssetPackManager", "null", "val", "SplitInstallManager", "null", "val", "SplitInstallManagerFactory", "null", "val", "SplitInstallSessionState", "null", "val", "SplitInstallStateUpdatedListener", "null", "val", "SplitInstallRequest", "null", "val", "SplitInstallException", "null", "val", "SplitInstallErrorCode", "null", "val", "SplitInstallSessionStatus", "null", "val", "FakeSplitInstallManager", "null", "val", "SplitCompat", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: ReviewManager = null; val a1: ReviewInfo = null; val a2: ReviewManagerFactory = null; val a3: FakeReviewManager = null; val a4: ReviewException = null; val a5: ReviewErrorCode = null; val a6: AppUpdateManager = null; val a7: AppUpdateManagerFactory = null; val a8: AppUpdateInfo = null; val a9: AppUpdateOptions = null; val a10: AppUpdateType = null; val a11: UpdateAvailability = null; val a12: InstallState = null; val a13: InstallStateUpdatedListener = null; val a14: InstallStatus = null; val a15: InstallErrorCode = null; val a16: FakeAppUpdateManager = null; val a17: IntegrityManager = null; val a18: IntegrityManagerFactory = null; val a19: IntegrityTokenRequest = null; val a20: IntegrityTokenResponse = null; val a21: StandardIntegrityManager = null; val a22: StandardIntegrityTokenProvider = null; val a23: PrepareIntegrityTokenRequest = null; val a24: StandardIntegrityTokenRequest = null; val a25: StandardIntegrityToken = null; val a26: IntegrityDialogRequest = null; val a27: IntegrityServiceException = null; val a28: StandardIntegrityException = null; val a29: IntegrityErrorCode = null; val a30: StandardIntegrityErrorCode = null; val a31: AssetPackManager = null; val a32: AssetPackManagerFactory = null; val a33: AssetPackState = null; val a34: AssetPackLocation = null; val a35: AssetPackStates = null; val a36: AssetPackStateUpdateListener = null; val a37: AssetPackErrorCode = null; val a38: AssetPackStatus = null; val a39: FakeAssetPackManager = null; val a40: SplitInstallManager = null; val a41: SplitInstallManagerFactory = null; val a42: SplitInstallSessionState = null; val a43: SplitInstallStateUpdatedListener = null; val a44: SplitInstallRequest = null; val a45: SplitInstallException = null; val a46: SplitInstallErrorCode = null; val a47: SplitInstallSessionStatus = null; val a48: FakeSplitInstallManager = null; val a49: SplitCompat = null; val a50: review = null; val a51: update = null; val a52: android = null; val a53: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ReviewManager = null; val a1: ReviewInfo = null; val a2: ReviewManagerFactory = null; val a3: FakeReviewManager = null; val a4: ReviewException = null; val a5: ReviewErrorCode = null; val a6: AppUpdateManager = null; val a7: AppUpdateManagerFactory = null; val a8: AppUpdateInfo = null; val a9: AppUpdateOptions = null; val a10: AppUpdateType = null; val a11: UpdateAvailability = null; val a12: InstallState = null; val a13: InstallStateUpdatedListener = null; val a14: InstallStatus = null; val a15: InstallErrorCode = null; val a16: FakeAppUpdateManager = null; val a17: IntegrityManager = null; val a18: IntegrityManagerFactory = null; val a19: IntegrityTokenRequest = null; val a20: IntegrityTokenResponse = null; val a21: StandardIntegrityManager = null; val a22: StandardIntegrityTokenProvider = null; val a23: PrepareIntegrityTokenRequest = null; val a24: StandardIntegrityTokenRequest = null; val a25: StandardIntegrityToken = null; val a26: IntegrityDialogRequest = null; val a27: IntegrityServiceException = null; val a28: StandardIntegrityException = null; val a29: IntegrityErrorCode = null; val a30: StandardIntegrityErrorCode = null; val a31: AssetPackManager = null; val a32: AssetPackManagerFactory = null; val a33: AssetPackState = null; val a34: AssetPackLocation = null; val a35: AssetPackStates = null; val a36: AssetPackStateUpdateListener = null; val a37: AssetPackErrorCode = null; val a38: AssetPackStatus = null; val a39: FakeAssetPackManager = null; val a40: SplitInstallManager = null; val a41: SplitInstallManagerFactory = null; val a42: SplitInstallSessionState = null; val a43: SplitInstallStateUpdatedListener = null; val a44: SplitInstallRequest = null; val a45: SplitInstallException = null; val a46: SplitInstallErrorCode = null; val a47: SplitInstallSessionStatus = null; val a48: FakeSplitInstallManager = null; val a49: SplitCompat = null; val a50: review = null; val a51: update = null; val a52: android = null; val a53: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "requestReviewFlow", "null", "val", "launchReviewFlow", "null", "val", "requestReview", "null", "val", "launchReview", "null", "val", "getErrorCode", "null", "val", "getAppUpdateInfo", "null", "val", "startUpdateFlow", "null", "val", "startUpdateFlowForResult", "null", "val", "completeUpdate", "null", "val", "registerListener", "null", "val", "unregisterListener", "null", "val", "updateAvailability", "null", "val", "isUpdateTypeAllowed", "null", "val", "availableVersionCode", "null", "val", "clientVersionStalenessDays", "null", "val", "updatePriority", "null", "val", "installStatus", "null", "val", "bytesDownloaded", "null", "val", "totalBytesToDownload", "null", "val", "onStateUpdate", "null", "val", "requestIntegrityToken", "null", "val", "prepareIntegrityToken", "null", "val", "createStandard", "null", "val", "setCloudProjectNumber", "null", "val", "setNonce", "null", "val", "setRequestHash", "null", "val", "showDialog", "null", "val", "null", "val", "getPackStates", "null", "val", "null", "val", "null", "val", "removePack", "null", "val", "getPackLocation", "null", "val", "showConfirmationDialog", "null", "val", "showCellularDataConfirmation", "null", "val", "transferProgressPercentage", "null", "val", "startInstall", "null", "val", "cancelInstall", "null", "val", "deferredInstall", "null", "val", "deferredUninstall", "null", "val", "getSessionState", "null", "val", "getSessionStates", "null", "val", "getInstalledModules", "null", "val", "sessionId", "null", "val", "moduleNames", "null", "val", "resolutionIntent", "null", "val", "PLAY_STORE_NOT_FOUND", "null", "val", "UPDATE_AVAILABLE", "null", "val", "UPDATE_NOT_AVAILABLE", "null", "val", "DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS", "null", "val", "API_NOT_AVAILABLE", "null", "val", "NETWORK_ERROR", "null", "val", "PLAY_SERVICES_NOT_FOUND", "null", "val", "APP_UID_MISMATCH", "null", "val", "TOO_MANY_REQUESTS", "null", "val", "CANNOT_BIND_TO_SERVICE", "null", "val", "GOOGLE_SERVER_UNAVAILABLE", "null", "val", "INTEGRITY_TOKEN_PROVIDER_INVALID", "null", "val", "REQUIRES_UI_INTENT", "null", "val", "NO_ERROR", "null", "val", "INTERNAL_ERROR", "null", "val", "INVALID_REQUEST", "null", "val", "null", "val", "DOWNLOADED", "null", "val", "DOWNLOADING", "null", "val", "PENDING", "null", "val", "FAILED", "null", "val", "INSTALLED", "null", "val", "INSTALLING", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: requestReviewFlow = null; val a1: launchReviewFlow = null; val a2: requestReview = null; val a3: launchReview = null; val a4: getErrorCode = null; val a5: getAppUpdateInfo = null; val a6: startUpdateFlow = null; val a7: startUpdateFlowForResult = null; val a8: completeUpdate = null; val a9: registerListener = null; val a10: unregisterListener = null; val a11: updateAvailability = null; val a12: isUpdateTypeAllowed = null; val a13: availableVersionCode = null; val a14: clientVersionStalenessDays = null; val a15: updatePriority = null; val a16: installStatus = null; val a17: bytesDownloaded = null; val a18: totalBytesToDownload = null; val a19: onStateUpdate = null; val a20: requestIntegrityToken = null; val a21: prepareIntegrityToken = null; val a22: createStandard = null; val a23: setCloudProjectNumber = null; val a24: setNonce = null; val a25: setRequestHash = null; val a26: showDialog = null; val a27: token = null; val a28: getPackStates = null; val a29: fetch = null; val a30: cancel = null; val a31: removePack = null; val a32: getPackLocation = null; val a33: showConfirmationDialog = null; val a34: showCellularDataConfirmation = null; val a35: transferProgressPercentage = null; val a36: startInstall = null; val a37: cancelInstall = null; val a38: deferredInstall = null; val a39: deferredUninstall = null; val a40: getSessionState = null; val a41: getSessionStates = null; val a42: getInstalledModules = null; val a43: sessionId = null; val a44: moduleNames = null; val a45: resolutionIntent = null; val a46: PLAY_STORE_NOT_FOUND = null; val a47: UPDATE_AVAILABLE = null; val a48: UPDATE_NOT_AVAILABLE = null; val a49: DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS = null; val a50: API_NOT_AVAILABLE = null; val a51: NETWORK_ERROR = null; val a52: PLAY_SERVICES_NOT_FOUND = null; val a53: APP_UID_MISMATCH = null; val a54: TOO_MANY_REQUESTS = null; val a55: CANNOT_BIND_TO_SERVICE = null; val a56: GOOGLE_SERVER_UNAVAILABLE = null; val a57: INTEGRITY_TOKEN_PROVIDER_INVALID = null; val a58: REQUIRES_UI_INTENT = null; val a59: NO_ERROR = null; val a60: INTERNAL_ERROR = null; val a61: INVALID_REQUEST = null; val a62: FLEXIBLE = null; val a63: DOWNLOADED = null; val a64: DOWNLOADING = null; val a65: PENDING = null; val a66: FAILED = null; val a67: INSTALLED = null; val a68: INSTALLING = null; val a69: create = null; val a70: builder = null; val a71: build = null; val a72: getStatusCode = null; val a73: review = null; val a74: update = null; val a75: android = null; val a76: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: requestReviewFlow = null; val a1: launchReviewFlow = null; val a2: requestReview = null; val a3: launchReview = null; val a4: getErrorCode = null; val a5: getAppUpdateInfo = null; val a6: startUpdateFlow = null; val a7: startUpdateFlowForResult = null; val a8: completeUpdate = null; val a9: registerListener = null; val a10: unregisterListener = null; val a11: updateAvailability = null; val a12: isUpdateTypeAllowed = null; val a13: availableVersionCode = null; val a14: clientVersionStalenessDays = null; val a15: updatePriority = null; val a16: installStatus = null; val a17: bytesDownloaded = null; val a18: totalBytesToDownload = null; val a19: onStateUpdate = null; val a20: requestIntegrityToken = null; val a21: prepareIntegrityToken = null; val a22: createStandard = null; val a23: setCloudProjectNumber = null; val a24: setNonce = null; val a25: setRequestHash = null; val a26: showDialog = null; val a27: token = null; val a28: getPackStates = null; val a29: fetch = null; val a30: cancel = null; val a31: removePack = null; val a32: getPackLocation = null; val a33: showConfirmationDialog = null; val a34: showCellularDataConfirmation = null; val a35: transferProgressPercentage = null; val a36: startInstall = null; val a37: cancelInstall = null; val a38: deferredInstall = null; val a39: deferredUninstall = null; val a40: getSessionState = null; val a41: getSessionStates = null; val a42: getInstalledModules = null; val a43: sessionId = null; val a44: moduleNames = null; val a45: resolutionIntent = null; val a46: PLAY_STORE_NOT_FOUND = null; val a47: UPDATE_AVAILABLE = null; val a48: UPDATE_NOT_AVAILABLE = null; val a49: DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS = null; val a50: API_NOT_AVAILABLE = null; val a51: NETWORK_ERROR = null; val a52: PLAY_SERVICES_NOT_FOUND = null; val a53: APP_UID_MISMATCH = null; val a54: TOO_MANY_REQUESTS = null; val a55: CANNOT_BIND_TO_SERVICE = null; val a56: GOOGLE_SERVER_UNAVAILABLE = null; val a57: INTEGRITY_TOKEN_PROVIDER_INVALID = null; val a58: REQUIRES_UI_INTENT = null; val a59: NO_ERROR = null; val a60: INTERNAL_ERROR = null; val a61: INVALID_REQUEST = null; val a62: FLEXIBLE = null; val a63: DOWNLOADED = null; val a64: DOWNLOADING = null; val a65: PENDING = null; val a66: FAILED = null; val a67: INSTALLED = null; val a68: INSTALLING = null; val a69: create = null; val a70: builder = null; val a71: build = null; val a72: getStatusCode = null; val a73: review = null; val a74: update = null; val a75: android = null; val a76: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun review387JsSwiftGroovyObjc() {
        // v0.1.387 review audit: JS window dyes as before and InAppReview stays plain, Swift RequestReviewAction dyes, Groovy ReviewException dyes, ObjC requestReviewInScene dyes.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = InAppReview; const a1 = ReviewManager; const a2 = ReviewInfo; const a3 = requestReview; const a4 = launchReviewFlow; const a5 = SKStoreReviewController; const a6 = StoreReview; const a7 = rateApp; const a8 = review; const a9 = update; const a10 = window; const a11 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = InAppReview; const a1 = ReviewManager; const a2 = ReviewInfo; const a3 = requestReview; const a4 = launchReviewFlow; const a5 = SKStoreReviewController; const a6 = StoreReview; const a7 = rateApp; const a8 = review; const a9 = update; const a10 = window; const a11 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = InAppReview; const a1 = ReviewManager; const a2 = ReviewInfo; const a3 = requestReview; const a4 = launchReviewFlow; const a5 = SKStoreReviewController; const a6 = StoreReview; const a7 = rateApp; const a8 = review; const a9 = update; const a10 = window; const a11 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = InAppReview; const a1 = ReviewManager; const a2 = ReviewInfo; const a3 = requestReview; const a4 = launchReviewFlow; const a5 = SKStoreReviewController; const a6 = StoreReview; const a7 = rateApp; const a8 = review; const a9 = update; const a10 = window; const a11 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: InAppReview = x; let a1: ReviewManager = x; let a2: ReviewInfo = x; let a3: requestReview = x; let a4: launchReviewFlow = x; let a5: SKStoreReviewController = x; let a6: StoreReview = x; let a7: rateApp = x; let a8: review = x; let a9: update = x; let a10: window = x; let a11: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: InAppReview = x; let a1: ReviewManager = x; let a2: ReviewInfo = x; let a3: requestReview = x; let a4: launchReviewFlow = x; let a5: SKStoreReviewController = x; let a6: StoreReview = x; let a7: rateApp = x; let a8: review = x; let a9: update = x; let a10: window = x; let a11: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: InAppReview = x; let a1: ReviewManager = x; let a2: ReviewInfo = x; let a3: requestReview = x; let a4: launchReviewFlow = x; let a5: SKStoreReviewController = x; let a6: StoreReview = x; let a7: rateApp = x; let a8: review = x; let a9: update = x; let a10: window = x; let a11: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: InAppReview = x; let a1: ReviewManager = x; let a2: ReviewInfo = x; let a3: requestReview = x; let a4: launchReviewFlow = x; let a5: SKStoreReviewController = x; let a6: StoreReview = x; let a7: rateApp = x; let a8: review = x; let a9: update = x; let a10: window = x; let a11: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "SKStoreReviewController", "var", "RequestReviewAction", "var", "AppStore", "var", "SKStoreProductViewController", "var", "SKStoreProductViewControllerDelegate", "var", "Storefront", "var", "AppTransaction", "var", "ReviewManager", "var", "InAppReview", "var", "SKProduct", "var", "SKProductsRequest", "var", "SKPaymentQueue", "var", "requestReview", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: SKStoreReviewController = x; var a1: RequestReviewAction = x; var a2: AppStore = x; var a3: SKStoreProductViewController = x; var a4: SKStoreProductViewControllerDelegate = x; var a5: Storefront = x; var a6: AppTransaction = x; var a7: ReviewManager = x; var a8: InAppReview = x; var a9: SKProduct = x; var a10: SKProductsRequest = x; var a11: SKPaymentQueue = x; var a12: requestReview = x; var a13: review = x; var a14: update = x; var a15: storekit = x; var a16: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SKStoreReviewController = x; var a1: RequestReviewAction = x; var a2: AppStore = x; var a3: SKStoreProductViewController = x; var a4: SKStoreProductViewControllerDelegate = x; var a5: Storefront = x; var a6: AppTransaction = x; var a7: ReviewManager = x; var a8: InAppReview = x; var a9: SKProduct = x; var a10: SKProductsRequest = x; var a11: SKPaymentQueue = x; var a12: requestReview = x; var a13: review = x; var a14: update = x; var a15: storekit = x; var a16: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "SKStoreReviewController", "var", "RequestReviewAction", "var", "AppStore", "var", "requestReview", "var", "SKStoreProductViewController", "var", "Storefront", "var", "AppTransaction", "var", "ReviewManager", "var", "InAppReview", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: SKStoreReviewController = x; var a1: RequestReviewAction = x; var a2: AppStore = x; var a3: requestReview = x; var a4: SKStoreProductViewController = x; var a5: Storefront = x; var a6: AppTransaction = x; var a7: ReviewManager = x; var a8: InAppReview = x; var a9: review = x; var a10: update = x; var a11: storekit = x; var a12: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SKStoreReviewController = x; var a1: RequestReviewAction = x; var a2: AppStore = x; var a3: requestReview = x; var a4: SKStoreProductViewController = x; var a5: Storefront = x; var a6: AppTransaction = x; var a7: ReviewManager = x; var a8: InAppReview = x; var a9: review = x; var a10: update = x; var a11: storekit = x; var a12: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("ReviewManager", "null", "ReviewInfo", "null", "ReviewManagerFactory", "null", "FakeReviewManager", "null", "ReviewException", "null", "ReviewErrorCode", "null", "AppUpdateManager", "null", "AppUpdateManagerFactory", "null", "AppUpdateInfo", "null", "AppUpdateOptions", "null", "AppUpdateType", "null", "UpdateAvailability", "null", "InstallState", "null", "InstallStateUpdatedListener", "null", "InstallStatus", "null", "InstallErrorCode", "null", "FakeAppUpdateManager", "null", "IntegrityManager", "null", "IntegrityManagerFactory", "null", "IntegrityTokenRequest", "null", "IntegrityTokenResponse", "null", "StandardIntegrityManager", "null", "StandardIntegrityTokenProvider", "null", "PrepareIntegrityTokenRequest", "null", "StandardIntegrityTokenRequest", "null", "StandardIntegrityToken", "null", "IntegrityDialogRequest", "null", "IntegrityServiceException", "null", "StandardIntegrityException", "null", "IntegrityErrorCode", "null", "StandardIntegrityErrorCode", "null", "AssetPackManager", "null", "AssetPackManagerFactory", "null", "AssetPackState", "null", "AssetPackLocation", "null", "AssetPackStates", "null", "AssetPackStateUpdateListener", "null", "AssetPackErrorCode", "null", "AssetPackStatus", "null", "FakeAssetPackManager", "null", "SplitInstallManager", "null", "SplitInstallManagerFactory", "null", "SplitInstallSessionState", "null", "SplitInstallStateUpdatedListener", "null", "SplitInstallRequest", "null", "SplitInstallException", "null", "SplitInstallErrorCode", "null", "SplitInstallSessionStatus", "null", "FakeSplitInstallManager", "null", "SplitCompat", "null", "null", "null", "null", "null", "def", "true"),
            keywords("ReviewManager a0 = null; ReviewInfo a1 = null; ReviewManagerFactory a2 = null; FakeReviewManager a3 = null; ReviewException a4 = null; ReviewErrorCode a5 = null; AppUpdateManager a6 = null; AppUpdateManagerFactory a7 = null; AppUpdateInfo a8 = null; AppUpdateOptions a9 = null; AppUpdateType a10 = null; UpdateAvailability a11 = null; InstallState a12 = null; InstallStateUpdatedListener a13 = null; InstallStatus a14 = null; InstallErrorCode a15 = null; FakeAppUpdateManager a16 = null; IntegrityManager a17 = null; IntegrityManagerFactory a18 = null; IntegrityTokenRequest a19 = null; IntegrityTokenResponse a20 = null; StandardIntegrityManager a21 = null; StandardIntegrityTokenProvider a22 = null; PrepareIntegrityTokenRequest a23 = null; StandardIntegrityTokenRequest a24 = null; StandardIntegrityToken a25 = null; IntegrityDialogRequest a26 = null; IntegrityServiceException a27 = null; StandardIntegrityException a28 = null; IntegrityErrorCode a29 = null; StandardIntegrityErrorCode a30 = null; AssetPackManager a31 = null; AssetPackManagerFactory a32 = null; AssetPackState a33 = null; AssetPackLocation a34 = null; AssetPackStates a35 = null; AssetPackStateUpdateListener a36 = null; AssetPackErrorCode a37 = null; AssetPackStatus a38 = null; FakeAssetPackManager a39 = null; SplitInstallManager a40 = null; SplitInstallManagerFactory a41 = null; SplitInstallSessionState a42 = null; SplitInstallStateUpdatedListener a43 = null; SplitInstallRequest a44 = null; SplitInstallException a45 = null; SplitInstallErrorCode a46 = null; SplitInstallSessionStatus a47 = null; FakeSplitInstallManager a48 = null; SplitCompat a49 = null; review a50 = null; update a51 = null; android a52 = null; androidx a53 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("ReviewManager a0 = null; ReviewInfo a1 = null; ReviewManagerFactory a2 = null; FakeReviewManager a3 = null; ReviewException a4 = null; ReviewErrorCode a5 = null; AppUpdateManager a6 = null; AppUpdateManagerFactory a7 = null; AppUpdateInfo a8 = null; AppUpdateOptions a9 = null; AppUpdateType a10 = null; UpdateAvailability a11 = null; InstallState a12 = null; InstallStateUpdatedListener a13 = null; InstallStatus a14 = null; InstallErrorCode a15 = null; FakeAppUpdateManager a16 = null; IntegrityManager a17 = null; IntegrityManagerFactory a18 = null; IntegrityTokenRequest a19 = null; IntegrityTokenResponse a20 = null; StandardIntegrityManager a21 = null; StandardIntegrityTokenProvider a22 = null; PrepareIntegrityTokenRequest a23 = null; StandardIntegrityTokenRequest a24 = null; StandardIntegrityToken a25 = null; IntegrityDialogRequest a26 = null; IntegrityServiceException a27 = null; StandardIntegrityException a28 = null; IntegrityErrorCode a29 = null; StandardIntegrityErrorCode a30 = null; AssetPackManager a31 = null; AssetPackManagerFactory a32 = null; AssetPackState a33 = null; AssetPackLocation a34 = null; AssetPackStates a35 = null; AssetPackStateUpdateListener a36 = null; AssetPackErrorCode a37 = null; AssetPackStatus a38 = null; FakeAssetPackManager a39 = null; SplitInstallManager a40 = null; SplitInstallManagerFactory a41 = null; SplitInstallSessionState a42 = null; SplitInstallStateUpdatedListener a43 = null; SplitInstallRequest a44 = null; SplitInstallException a45 = null; SplitInstallErrorCode a46 = null; SplitInstallSessionStatus a47 = null; FakeSplitInstallManager a48 = null; SplitCompat a49 = null; review a50 = null; update a51 = null; android a52 = null; androidx a53 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("requestReviewFlow", "null", "launchReviewFlow", "null", "requestReview", "null", "launchReview", "null", "getErrorCode", "null", "getAppUpdateInfo", "null", "startUpdateFlow", "null", "startUpdateFlowForResult", "null", "completeUpdate", "null", "registerListener", "null", "unregisterListener", "null", "updateAvailability", "null", "isUpdateTypeAllowed", "null", "availableVersionCode", "null", "clientVersionStalenessDays", "null", "updatePriority", "null", "installStatus", "null", "bytesDownloaded", "null", "totalBytesToDownload", "null", "onStateUpdate", "null", "requestIntegrityToken", "null", "prepareIntegrityToken", "null", "createStandard", "null", "setCloudProjectNumber", "null", "setNonce", "null", "setRequestHash", "null", "showDialog", "null", "null", "getPackStates", "null", "null", "null", "removePack", "null", "getPackLocation", "null", "showConfirmationDialog", "null", "showCellularDataConfirmation", "null", "transferProgressPercentage", "null", "startInstall", "null", "cancelInstall", "null", "deferredInstall", "null", "deferredUninstall", "null", "getSessionState", "null", "getSessionStates", "null", "getInstalledModules", "null", "sessionId", "null", "moduleNames", "null", "resolutionIntent", "null", "PLAY_STORE_NOT_FOUND", "null", "UPDATE_AVAILABLE", "null", "UPDATE_NOT_AVAILABLE", "null", "DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS", "null", "API_NOT_AVAILABLE", "null", "NETWORK_ERROR", "null", "PLAY_SERVICES_NOT_FOUND", "null", "APP_UID_MISMATCH", "null", "TOO_MANY_REQUESTS", "null", "CANNOT_BIND_TO_SERVICE", "null", "GOOGLE_SERVER_UNAVAILABLE", "null", "INTEGRITY_TOKEN_PROVIDER_INVALID", "null", "REQUIRES_UI_INTENT", "null", "NO_ERROR", "null", "INTERNAL_ERROR", "null", "INVALID_REQUEST", "null", "null", "DOWNLOADED", "null", "DOWNLOADING", "null", "PENDING", "null", "FAILED", "null", "INSTALLED", "null", "INSTALLING", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("requestReviewFlow a0 = null; launchReviewFlow a1 = null; requestReview a2 = null; launchReview a3 = null; getErrorCode a4 = null; getAppUpdateInfo a5 = null; startUpdateFlow a6 = null; startUpdateFlowForResult a7 = null; completeUpdate a8 = null; registerListener a9 = null; unregisterListener a10 = null; updateAvailability a11 = null; isUpdateTypeAllowed a12 = null; availableVersionCode a13 = null; clientVersionStalenessDays a14 = null; updatePriority a15 = null; installStatus a16 = null; bytesDownloaded a17 = null; totalBytesToDownload a18 = null; onStateUpdate a19 = null; requestIntegrityToken a20 = null; prepareIntegrityToken a21 = null; createStandard a22 = null; setCloudProjectNumber a23 = null; setNonce a24 = null; setRequestHash a25 = null; showDialog a26 = null; token a27 = null; getPackStates a28 = null; fetch a29 = null; cancel a30 = null; removePack a31 = null; getPackLocation a32 = null; showConfirmationDialog a33 = null; showCellularDataConfirmation a34 = null; transferProgressPercentage a35 = null; startInstall a36 = null; cancelInstall a37 = null; deferredInstall a38 = null; deferredUninstall a39 = null; getSessionState a40 = null; getSessionStates a41 = null; getInstalledModules a42 = null; sessionId a43 = null; moduleNames a44 = null; resolutionIntent a45 = null; PLAY_STORE_NOT_FOUND a46 = null; UPDATE_AVAILABLE a47 = null; UPDATE_NOT_AVAILABLE a48 = null; DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS a49 = null; API_NOT_AVAILABLE a50 = null; NETWORK_ERROR a51 = null; PLAY_SERVICES_NOT_FOUND a52 = null; APP_UID_MISMATCH a53 = null; TOO_MANY_REQUESTS a54 = null; CANNOT_BIND_TO_SERVICE a55 = null; GOOGLE_SERVER_UNAVAILABLE a56 = null; INTEGRITY_TOKEN_PROVIDER_INVALID a57 = null; REQUIRES_UI_INTENT a58 = null; NO_ERROR a59 = null; INTERNAL_ERROR a60 = null; INVALID_REQUEST a61 = null; FLEXIBLE a62 = null; DOWNLOADED a63 = null; DOWNLOADING a64 = null; PENDING a65 = null; FAILED a66 = null; INSTALLED a67 = null; INSTALLING a68 = null; create a69 = null; builder a70 = null; build a71 = null; getStatusCode a72 = null; review a73 = null; update a74 = null; android a75 = null; androidx a76 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("requestReviewFlow a0 = null; launchReviewFlow a1 = null; requestReview a2 = null; launchReview a3 = null; getErrorCode a4 = null; getAppUpdateInfo a5 = null; startUpdateFlow a6 = null; startUpdateFlowForResult a7 = null; completeUpdate a8 = null; registerListener a9 = null; unregisterListener a10 = null; updateAvailability a11 = null; isUpdateTypeAllowed a12 = null; availableVersionCode a13 = null; clientVersionStalenessDays a14 = null; updatePriority a15 = null; installStatus a16 = null; bytesDownloaded a17 = null; totalBytesToDownload a18 = null; onStateUpdate a19 = null; requestIntegrityToken a20 = null; prepareIntegrityToken a21 = null; createStandard a22 = null; setCloudProjectNumber a23 = null; setNonce a24 = null; setRequestHash a25 = null; showDialog a26 = null; token a27 = null; getPackStates a28 = null; fetch a29 = null; cancel a30 = null; removePack a31 = null; getPackLocation a32 = null; showConfirmationDialog a33 = null; showCellularDataConfirmation a34 = null; transferProgressPercentage a35 = null; startInstall a36 = null; cancelInstall a37 = null; deferredInstall a38 = null; deferredUninstall a39 = null; getSessionState a40 = null; getSessionStates a41 = null; getInstalledModules a42 = null; sessionId a43 = null; moduleNames a44 = null; resolutionIntent a45 = null; PLAY_STORE_NOT_FOUND a46 = null; UPDATE_AVAILABLE a47 = null; UPDATE_NOT_AVAILABLE a48 = null; DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS a49 = null; API_NOT_AVAILABLE a50 = null; NETWORK_ERROR a51 = null; PLAY_SERVICES_NOT_FOUND a52 = null; APP_UID_MISMATCH a53 = null; TOO_MANY_REQUESTS a54 = null; CANNOT_BIND_TO_SERVICE a55 = null; GOOGLE_SERVER_UNAVAILABLE a56 = null; INTEGRITY_TOKEN_PROVIDER_INVALID a57 = null; REQUIRES_UI_INTENT a58 = null; NO_ERROR a59 = null; INTERNAL_ERROR a60 = null; INVALID_REQUEST a61 = null; FLEXIBLE a62 = null; DOWNLOADED a63 = null; DOWNLOADING a64 = null; PENDING a65 = null; FAILED a66 = null; INSTALLED a67 = null; INSTALLING a68 = null; create a69 = null; builder a70 = null; build a71 = null; getStatusCode a72 = null; review a73 = null; update a74 = null; android a75 = null; androidx a76 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("SKStoreReviewController", "nil", "SKStoreProductViewController", "nil", "SKStoreProductViewControllerDelegate", "nil", "RequestReviewAction", "nil", "AppStore", "nil", "ReviewManager", "nil", "InAppReview", "nil", "iRate", "nil", "Appirater", "nil", "Siren", "nil", "Harpy", "nil", "requestReview", "nil", "requestReviewInScene", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SKStoreReviewController *a0 = nil; SKStoreProductViewController *a1 = nil; SKStoreProductViewControllerDelegate *a2 = nil; RequestReviewAction *a3 = nil; AppStore *a4 = nil; ReviewManager *a5 = nil; InAppReview *a6 = nil; iRate *a7 = nil; Appirater *a8 = nil; Siren *a9 = nil; Harpy *a10 = nil; requestReview *a11 = nil; requestReviewInScene *a12 = nil; review *a13 = nil; update *a14 = nil; storekit *a15 = nil; foundation *a16 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SKStoreReviewController *a0 = nil; SKStoreProductViewController *a1 = nil; SKStoreProductViewControllerDelegate *a2 = nil; RequestReviewAction *a3 = nil; AppStore *a4 = nil; ReviewManager *a5 = nil; InAppReview *a6 = nil; iRate *a7 = nil; Appirater *a8 = nil; Siren *a9 = nil; Harpy *a10 = nil; requestReview *a11 = nil; requestReviewInScene *a12 = nil; review *a13 = nil; update *a14 = nil; storekit *a15 = nil; foundation *a16 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("SKStoreReviewController", "nil", "requestReview", "nil", "requestReviewInScene", "nil", "SKStoreProductViewController", "nil", "ReviewManager", "nil", "InAppReview", "nil", "AppStore", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SKStoreReviewController *a0 = nil; requestReview *a1 = nil; requestReviewInScene *a2 = nil; SKStoreProductViewController *a3 = nil; ReviewManager *a4 = nil; InAppReview *a5 = nil; AppStore *a6 = nil; review *a7 = nil; update *a8 = nil; storekit *a9 = nil; foundation *a10 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SKStoreReviewController *a0 = nil; requestReview *a1 = nil; requestReviewInScene *a2 = nil; SKStoreProductViewController *a3 = nil; ReviewManager *a4 = nil; InAppReview *a5 = nil; AppStore *a6 = nil; review *a7 = nil; update *a8 = nil; storekit *a9 = nil; foundation *a10 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun review387DartCsHtmlPythonConfirm() {
        // v0.1.387 review audit: Dart InAppReview stays plain, C# PlayReviewInfo stays plain; HTML data-review and review dye as before, Python ReviewManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "var", "ReviewManager", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: InAppReview = x; var a1: requestReview = x; var a2: openStoreListing = x; var a3: isAvailable = x; var a4: ReviewManager = x; var a5: ReviewInfo = x; var a6: SKStoreReviewController = x; var a7: review = x; var a8: update = x; var a9: flutter = x; var a10: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: InAppReview = x; var a1: requestReview = x; var a2: openStoreListing = x; var a3: isAvailable = x; var a4: ReviewManager = x; var a5: ReviewInfo = x; var a6: SKStoreReviewController = x; var a7: review = x; var a8: update = x; var a9: flutter = x; var a10: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "ReviewManager", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: InAppReview = x; var a1: requestReview = x; var a2: openStoreListing = x; var a3: isAvailable = x; var a4: ReviewManager = x; var a5: ReviewInfo = x; var a6: SKStoreReviewController = x; var a7: review = x; var a8: update = x; var a9: flutter = x; var a10: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: InAppReview = x; var a1: requestReview = x; var a2: openStoreListing = x; var a3: isAvailable = x; var a4: ReviewManager = x; var a5: ReviewInfo = x; var a6: SKStoreReviewController = x; var a7: review = x; var a8: update = x; var a9: flutter = x; var a10: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("ReviewManager", "null", "null", "null", "null", "null", "null", "SKStoreReviewController", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("ReviewManager a0 = null; PlayReviewInfo a1 = null; ReviewErrorCode a2 = null; LaunchReviewFlow a3 = null; RequestReviewFlow a4 = null; InAppReview a5 = null; SKStoreReviewController a6 = null; review a7 = null; update a8 = null; windows a9 = null; system a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ReviewManager a0 = null; PlayReviewInfo a1 = null; ReviewErrorCode a2 = null; LaunchReviewFlow a3 = null; RequestReviewFlow a4 = null; InAppReview a5 = null; SKStoreReviewController a6 = null; review a7 = null; update a8 = null; windows a9 = null; system a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("ReviewManager", "null", "null", "null", "null", "null", "null", "SKStoreReviewController", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("ReviewManager a0 = null; PlayReviewInfo a1 = null; ReviewErrorCode a2 = null; LaunchReviewFlow a3 = null; RequestReviewFlow a4 = null; InAppReview a5 = null; SKStoreReviewController a6 = null; review a7 = null; update a8 = null; windows a9 = null; system a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ReviewManager a0 = null; PlayReviewInfo a1 = null; ReviewErrorCode a2 = null; LaunchReviewFlow a3 = null; RequestReviewFlow a4 = null; InAppReview a5 = null; SKStoreReviewController a6 = null; review a7 = null; update a8 = null; windows a9 = null; system a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-review", "review", "</div", "<script", "</script"),
            keywords("<div data-review=\"app\" review=\"x\"></div><script>const a = review;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-review=\"app\" review=\"x\"></div><script>const a = review;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-review", "review", "</div", "<script", "</script"),
            keywords("<div data-review=\"app\" review=\"x\"></div><script>const a = review;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-review=\"app\" review=\"x\"></div><script>const a = review;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("update", "Tk", "socket", "True"),
            keywords("a = ReviewManager\nb = SKStoreReviewController\nc = InAppReview\nd = review\ne = update\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ReviewManager\nb = SKStoreReviewController\nc = InAppReview\nd = review\ne = update\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("update", "Tk", "socket", "True"),
            keywords("a = ReviewManager\nb = SKStoreReviewController\nc = InAppReview\nd = review\ne = update\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ReviewManager\nb = SKStoreReviewController\nc = InAppReview\nd = review\ne = update\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: ReviewManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: ReviewManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 387\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 387\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 387\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 387\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = ReviewManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ReviewManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 387; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 387; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 387\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 387\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 387\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 387\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 387; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 387; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 387; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 387; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: ReviewManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: ReviewManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 387\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 387\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 387\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 387\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = ReviewManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ReviewManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 387; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 387; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 387\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 387\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 387\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 387\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 387; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 387; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 387; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 387; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("ReviewManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("ReviewManager true", SyntaxLanguage.PLAIN)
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
            keywords("ReviewManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("ReviewManager true", SyntaxLanguage.PLAIN)
        )
    }
}
