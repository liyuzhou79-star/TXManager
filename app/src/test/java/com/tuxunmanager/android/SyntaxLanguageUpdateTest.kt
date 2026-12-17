package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageUpdateTest: in-app update audit tests in
 * v0.1.333 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageUpdateTest {

    @Test
    fun update333KotlinJavaJsSwift() {
        // v0.1.333 update audit: Kotlin AppUpdateManager and InstallState, Java AppUpdateManager, JS CodePush stays plain, Swift SKStoreProductViewController and SKStoreReviewController dye; AppUpdate and StoreKit stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "AppUpdateManager", "val", "AppUpdateManagerFactory", "val", "AppUpdateInfo", "val", "AppUpdateOptions", "val", "AppUpdateType", "val", "UpdateAvailability", "val", "InstallState", "val", "InstallStateUpdatedListener", "val", "InstallStatus", "val", "InstallErrorCode", "val", "FakeAppUpdateManager", "val", "ReviewManager", "val", "ReviewManagerFactory", "val", "ReviewInfo", "val", "FakeReviewManager", "val", "PackageInstaller", "val", "SessionInfo", "val", "SessionParams", "val", "VersionedPackage", "val", "PackageInfo", "val", "ApplicationInfo", "val", "InstallSourceInfo", "val", "SplitInstallManager", "val", "SplitInstallManagerFactory", "val", "SplitInstallSessionState", "val", "SplitInstallStateUpdatedListener", "val", "SplitInstallRequest", "val", "SplitInstallException", "val", "SplitInstallErrorCode", "val", "SplitInstallSessionStatus", "val", "FakeSplitInstallManager", "val", "SplitCompat", "val", "AssetPackManager", "val", "AssetPackManagerFactory", "val", "AssetPackState", "val", "AssetPackLocation", "val", "AssetPackStates", "val", "AssetPackStateUpdateListener", "val", "AssetPackErrorCode", "val", "AssetPackStatus", "val", "FakeAssetPackManager", "val", "AppUpdateClient", "val", "CheckUpdateCallBack", "val", "ApkUpgradeInfo", "val", "UpgradeInfo", "val", "JosAppsClient", "val", "AppUpdater", "val", "UpdateChecker", "val", "AppUpdateChecker", "val", "VersionChecker", "val", "UpdateManager", "val", "UpdateInfo", "val", "UpdateListener", "val", "UpdateCallback", "val", "UpdateConfig", "val", "UpdateDialog", "val", "UpdateService", "val", "UpdateNotification", "val", "UpdateDownloadListener", "val", "UpdateAppManager", "val", "UpdateAppBean", "val", "UpdateAppUtils", "val", "ForceUpdateManager", "val", "InAppUpdate", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: AppUpdateManager = x; val a1: AppUpdateManagerFactory = x; val a2: AppUpdateInfo = x; val a3: AppUpdateOptions = x; val a4: AppUpdateType = x; val a5: UpdateAvailability = x; val a6: InstallState = x; val a7: InstallStateUpdatedListener = x; val a8: InstallStatus = x; val a9: InstallErrorCode = x; val a10: FakeAppUpdateManager = x; val a11: ReviewManager = x; val a12: ReviewManagerFactory = x; val a13: ReviewInfo = x; val a14: FakeReviewManager = x; val a15: PackageInstaller = x; val a16: SessionInfo = x; val a17: SessionParams = x; val a18: VersionedPackage = x; val a19: PackageInfo = x; val a20: ApplicationInfo = x; val a21: InstallSourceInfo = x; val a22: SplitInstallManager = x; val a23: SplitInstallManagerFactory = x; val a24: SplitInstallSessionState = x; val a25: SplitInstallStateUpdatedListener = x; val a26: SplitInstallRequest = x; val a27: SplitInstallException = x; val a28: SplitInstallErrorCode = x; val a29: SplitInstallSessionStatus = x; val a30: FakeSplitInstallManager = x; val a31: SplitCompat = x; val a32: AssetPackManager = x; val a33: AssetPackManagerFactory = x; val a34: AssetPackState = x; val a35: AssetPackLocation = x; val a36: AssetPackStates = x; val a37: AssetPackStateUpdateListener = x; val a38: AssetPackErrorCode = x; val a39: AssetPackStatus = x; val a40: FakeAssetPackManager = x; val a41: AppUpdateClient = x; val a42: CheckUpdateCallBack = x; val a43: ApkUpgradeInfo = x; val a44: UpgradeInfo = x; val a45: JosAppsClient = x; val a46: AppUpdater = x; val a47: UpdateChecker = x; val a48: AppUpdateChecker = x; val a49: VersionChecker = x; val a50: UpdateManager = x; val a51: UpdateInfo = x; val a52: UpdateListener = x; val a53: UpdateCallback = x; val a54: UpdateConfig = x; val a55: UpdateDialog = x; val a56: UpdateService = x; val a57: UpdateNotification = x; val a58: UpdateDownloadListener = x; val a59: UpdateAppManager = x; val a60: UpdateAppBean = x; val a61: UpdateAppUtils = x; val a62: ForceUpdateManager = x; val a63: InAppUpdate = x; val a64: AppUpdate = x; val a65: android = x; val a66: com = x; val a67: google = x; val a68: update = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AppUpdateManager = x; val a1: AppUpdateManagerFactory = x; val a2: AppUpdateInfo = x; val a3: AppUpdateOptions = x; val a4: AppUpdateType = x; val a5: UpdateAvailability = x; val a6: InstallState = x; val a7: InstallStateUpdatedListener = x; val a8: InstallStatus = x; val a9: InstallErrorCode = x; val a10: FakeAppUpdateManager = x; val a11: ReviewManager = x; val a12: ReviewManagerFactory = x; val a13: ReviewInfo = x; val a14: FakeReviewManager = x; val a15: PackageInstaller = x; val a16: SessionInfo = x; val a17: SessionParams = x; val a18: VersionedPackage = x; val a19: PackageInfo = x; val a20: ApplicationInfo = x; val a21: InstallSourceInfo = x; val a22: SplitInstallManager = x; val a23: SplitInstallManagerFactory = x; val a24: SplitInstallSessionState = x; val a25: SplitInstallStateUpdatedListener = x; val a26: SplitInstallRequest = x; val a27: SplitInstallException = x; val a28: SplitInstallErrorCode = x; val a29: SplitInstallSessionStatus = x; val a30: FakeSplitInstallManager = x; val a31: SplitCompat = x; val a32: AssetPackManager = x; val a33: AssetPackManagerFactory = x; val a34: AssetPackState = x; val a35: AssetPackLocation = x; val a36: AssetPackStates = x; val a37: AssetPackStateUpdateListener = x; val a38: AssetPackErrorCode = x; val a39: AssetPackStatus = x; val a40: FakeAssetPackManager = x; val a41: AppUpdateClient = x; val a42: CheckUpdateCallBack = x; val a43: ApkUpgradeInfo = x; val a44: UpgradeInfo = x; val a45: JosAppsClient = x; val a46: AppUpdater = x; val a47: UpdateChecker = x; val a48: AppUpdateChecker = x; val a49: VersionChecker = x; val a50: UpdateManager = x; val a51: UpdateInfo = x; val a52: UpdateListener = x; val a53: UpdateCallback = x; val a54: UpdateConfig = x; val a55: UpdateDialog = x; val a56: UpdateService = x; val a57: UpdateNotification = x; val a58: UpdateDownloadListener = x; val a59: UpdateAppManager = x; val a60: UpdateAppBean = x; val a61: UpdateAppUtils = x; val a62: ForceUpdateManager = x; val a63: InAppUpdate = x; val a64: AppUpdate = x; val a65: android = x; val a66: com = x; val a67: google = x; val a68: update = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "AppUpdateManager", "val", "InstallState", "val", "val", "ReviewManager", "val", "true"),
            keywords("val a: AppUpdateManager = f; val b: InstallState = s; val c: AppUpdate = v; val d: ReviewManager = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: AppUpdateManager = f; val b: InstallState = s; val c: AppUpdate = v; val d: ReviewManager = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("AppUpdateManager", "null", "AppUpdateManagerFactory", "null", "AppUpdateInfo", "null", "AppUpdateOptions", "null", "AppUpdateType", "null", "UpdateAvailability", "null", "InstallState", "null", "InstallStateUpdatedListener", "null", "InstallStatus", "null", "InstallErrorCode", "null", "FakeAppUpdateManager", "null", "ReviewManager", "null", "ReviewManagerFactory", "null", "ReviewInfo", "null", "FakeReviewManager", "null", "PackageInstaller", "null", "SessionInfo", "null", "SessionParams", "null", "VersionedPackage", "null", "PackageInfo", "null", "ApplicationInfo", "null", "InstallSourceInfo", "null", "SplitInstallManager", "null", "SplitInstallManagerFactory", "null", "SplitInstallSessionState", "null", "SplitInstallStateUpdatedListener", "null", "SplitInstallRequest", "null", "SplitInstallException", "null", "SplitInstallErrorCode", "null", "SplitInstallSessionStatus", "null", "FakeSplitInstallManager", "null", "SplitCompat", "null", "AssetPackManager", "null", "AssetPackManagerFactory", "null", "AssetPackState", "null", "AssetPackLocation", "null", "AssetPackStates", "null", "AssetPackStateUpdateListener", "null", "AssetPackErrorCode", "null", "AssetPackStatus", "null", "FakeAssetPackManager", "null", "AppUpdateClient", "null", "CheckUpdateCallBack", "null", "ApkUpgradeInfo", "null", "UpgradeInfo", "null", "JosAppsClient", "null", "AppUpdater", "null", "UpdateChecker", "null", "AppUpdateChecker", "null", "VersionChecker", "null", "UpdateManager", "null", "UpdateInfo", "null", "UpdateListener", "null", "UpdateCallback", "null", "UpdateConfig", "null", "UpdateDialog", "null", "UpdateService", "null", "UpdateNotification", "null", "UpdateDownloadListener", "null", "UpdateAppManager", "null", "UpdateAppBean", "null", "UpdateAppUtils", "null", "ForceUpdateManager", "null", "InAppUpdate", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("AppUpdateManager a0 = null; AppUpdateManagerFactory a1 = null; AppUpdateInfo a2 = null; AppUpdateOptions a3 = null; AppUpdateType a4 = null; UpdateAvailability a5 = null; InstallState a6 = null; InstallStateUpdatedListener a7 = null; InstallStatus a8 = null; InstallErrorCode a9 = null; FakeAppUpdateManager a10 = null; ReviewManager a11 = null; ReviewManagerFactory a12 = null; ReviewInfo a13 = null; FakeReviewManager a14 = null; PackageInstaller a15 = null; SessionInfo a16 = null; SessionParams a17 = null; VersionedPackage a18 = null; PackageInfo a19 = null; ApplicationInfo a20 = null; InstallSourceInfo a21 = null; SplitInstallManager a22 = null; SplitInstallManagerFactory a23 = null; SplitInstallSessionState a24 = null; SplitInstallStateUpdatedListener a25 = null; SplitInstallRequest a26 = null; SplitInstallException a27 = null; SplitInstallErrorCode a28 = null; SplitInstallSessionStatus a29 = null; FakeSplitInstallManager a30 = null; SplitCompat a31 = null; AssetPackManager a32 = null; AssetPackManagerFactory a33 = null; AssetPackState a34 = null; AssetPackLocation a35 = null; AssetPackStates a36 = null; AssetPackStateUpdateListener a37 = null; AssetPackErrorCode a38 = null; AssetPackStatus a39 = null; FakeAssetPackManager a40 = null; AppUpdateClient a41 = null; CheckUpdateCallBack a42 = null; ApkUpgradeInfo a43 = null; UpgradeInfo a44 = null; JosAppsClient a45 = null; AppUpdater a46 = null; UpdateChecker a47 = null; AppUpdateChecker a48 = null; VersionChecker a49 = null; UpdateManager a50 = null; UpdateInfo a51 = null; UpdateListener a52 = null; UpdateCallback a53 = null; UpdateConfig a54 = null; UpdateDialog a55 = null; UpdateService a56 = null; UpdateNotification a57 = null; UpdateDownloadListener a58 = null; UpdateAppManager a59 = null; UpdateAppBean a60 = null; UpdateAppUtils a61 = null; ForceUpdateManager a62 = null; InAppUpdate a63 = null; AppUpdate a64 = null; android a65 = null; com a66 = null; google a67 = null; update a68 = null; appupdate a69 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("AppUpdateManager a0 = null; AppUpdateManagerFactory a1 = null; AppUpdateInfo a2 = null; AppUpdateOptions a3 = null; AppUpdateType a4 = null; UpdateAvailability a5 = null; InstallState a6 = null; InstallStateUpdatedListener a7 = null; InstallStatus a8 = null; InstallErrorCode a9 = null; FakeAppUpdateManager a10 = null; ReviewManager a11 = null; ReviewManagerFactory a12 = null; ReviewInfo a13 = null; FakeReviewManager a14 = null; PackageInstaller a15 = null; SessionInfo a16 = null; SessionParams a17 = null; VersionedPackage a18 = null; PackageInfo a19 = null; ApplicationInfo a20 = null; InstallSourceInfo a21 = null; SplitInstallManager a22 = null; SplitInstallManagerFactory a23 = null; SplitInstallSessionState a24 = null; SplitInstallStateUpdatedListener a25 = null; SplitInstallRequest a26 = null; SplitInstallException a27 = null; SplitInstallErrorCode a28 = null; SplitInstallSessionStatus a29 = null; FakeSplitInstallManager a30 = null; SplitCompat a31 = null; AssetPackManager a32 = null; AssetPackManagerFactory a33 = null; AssetPackState a34 = null; AssetPackLocation a35 = null; AssetPackStates a36 = null; AssetPackStateUpdateListener a37 = null; AssetPackErrorCode a38 = null; AssetPackStatus a39 = null; FakeAssetPackManager a40 = null; AppUpdateClient a41 = null; CheckUpdateCallBack a42 = null; ApkUpgradeInfo a43 = null; UpgradeInfo a44 = null; JosAppsClient a45 = null; AppUpdater a46 = null; UpdateChecker a47 = null; AppUpdateChecker a48 = null; VersionChecker a49 = null; UpdateManager a50 = null; UpdateInfo a51 = null; UpdateListener a52 = null; UpdateCallback a53 = null; UpdateConfig a54 = null; UpdateDialog a55 = null; UpdateService a56 = null; UpdateNotification a57 = null; UpdateDownloadListener a58 = null; UpdateAppManager a59 = null; UpdateAppBean a60 = null; UpdateAppUtils a61 = null; ForceUpdateManager a62 = null; InAppUpdate a63 = null; AppUpdate a64 = null; android a65 = null; com a66 = null; google a67 = null; update a68 = null; appupdate a69 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("AppUpdateManager", "null", "InstallState", "null", "boolean", "true"),
            keywords("AppUpdateManager a = null; InstallState b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("AppUpdateManager a = null; InstallState b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "navigator", "const", "const", "const", "const", "const", "true"),
            keywords("const a0 = CodePush; const a1 = Updates; const a2 = UpdateManager; const a3 = AppUpdateManager; const a4 = InAppUpdate; const a5 = AppUpdater; const a6 = navigator; const a7 = AppUpdate; const a8 = update; const a9 = expo; const a10 = codepush; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = CodePush; const a1 = Updates; const a2 = UpdateManager; const a3 = AppUpdateManager; const a4 = InAppUpdate; const a5 = AppUpdater; const a6 = navigator; const a7 = AppUpdate; const a8 = update; const a9 = expo; const a10 = codepush; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "navigator", "const", "true"),
            keywords("const a = CodePush; const n = AppUpdateManager; const e = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a = CodePush; const n = AppUpdateManager; const e = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "navigator", "let", "let", "let", "let", "const", "boolean", "true"),
            keywords("let a0: CodePush = x; let a1: Updates = x; let a2: UpdateManager = x; let a3: AppUpdateManager = x; let a4: InAppUpdate = x; let a5: AppUpdater = x; let a6: navigator = x; let a7: AppUpdate = x; let a8: update = x; let a9: expo = x; let a10: codepush = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: CodePush = x; let a1: Updates = x; let a2: UpdateManager = x; let a3: AppUpdateManager = x; let a4: InAppUpdate = x; let a5: AppUpdater = x; let a6: navigator = x; let a7: AppUpdate = x; let a8: update = x; let a9: expo = x; let a10: codepush = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "const", "true"),
            keywords("let a: AppUpdateManager = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: AppUpdateManager = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "SKStoreProductViewController", "var", "SKStoreProductViewControllerDelegate", "var", "SKStoreReviewController", "var", "SKStorefront", "var", "SKProduct", "var", "SKProductsRequest", "var", "SKProductsResponse", "var", "AppStore", "var", "AppTransaction", "var", "Storefront", "var", "Siren", "var", "SirenAlertType", "var", "SirenDelegate", "var", "SirenUpdateType", "var", "SirenVersionCheckType", "var", "SirenRules", "var", "SirenPromptFrequency", "var", "SirenPresentationManager", "var", "Harpy", "var", "HarpyDelegate", "var", "HarpyAlertType", "var", "AppVersion", "var", "VersionUpdateManager", "var", "UpdateManager", "var", "UpdateChecker", "var", "AppUpdateChecker", "var", "UpdateInfo", "var", "UpdateAlert", "var", "ForceUpdateManager", "var", "AppUpdater", "var", "AppUpdateManager", "var", "AppUpdateInfo", "var", "InAppUpdate", "var", "ReviewManager", "var", "UIApplication", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: SKStoreProductViewController = x; var a1: SKStoreProductViewControllerDelegate = x; var a2: SKStoreReviewController = x; var a3: SKStorefront = x; var a4: SKProduct = x; var a5: SKProductsRequest = x; var a6: SKProductsResponse = x; var a7: AppStore = x; var a8: AppTransaction = x; var a9: Storefront = x; var a10: Siren = x; var a11: SirenAlertType = x; var a12: SirenDelegate = x; var a13: SirenUpdateType = x; var a14: SirenVersionCheckType = x; var a15: SirenRules = x; var a16: SirenPromptFrequency = x; var a17: SirenPresentationManager = x; var a18: Harpy = x; var a19: HarpyDelegate = x; var a20: HarpyAlertType = x; var a21: AppVersion = x; var a22: VersionUpdateManager = x; var a23: UpdateManager = x; var a24: UpdateChecker = x; var a25: AppUpdateChecker = x; var a26: UpdateInfo = x; var a27: UpdateAlert = x; var a28: ForceUpdateManager = x; var a29: AppUpdater = x; var a30: AppUpdateManager = x; var a31: AppUpdateInfo = x; var a32: InAppUpdate = x; var a33: ReviewManager = x; var a34: UIApplication = x; var a35: AppUpdate = x; var a36: StoreKit = x; var a37: UIKit = x; var a38: update = x; var a39: appStore = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SKStoreProductViewController = x; var a1: SKStoreProductViewControllerDelegate = x; var a2: SKStoreReviewController = x; var a3: SKStorefront = x; var a4: SKProduct = x; var a5: SKProductsRequest = x; var a6: SKProductsResponse = x; var a7: AppStore = x; var a8: AppTransaction = x; var a9: Storefront = x; var a10: Siren = x; var a11: SirenAlertType = x; var a12: SirenDelegate = x; var a13: SirenUpdateType = x; var a14: SirenVersionCheckType = x; var a15: SirenRules = x; var a16: SirenPromptFrequency = x; var a17: SirenPresentationManager = x; var a18: Harpy = x; var a19: HarpyDelegate = x; var a20: HarpyAlertType = x; var a21: AppVersion = x; var a22: VersionUpdateManager = x; var a23: UpdateManager = x; var a24: UpdateChecker = x; var a25: AppUpdateChecker = x; var a26: UpdateInfo = x; var a27: UpdateAlert = x; var a28: ForceUpdateManager = x; var a29: AppUpdater = x; var a30: AppUpdateManager = x; var a31: AppUpdateInfo = x; var a32: InAppUpdate = x; var a33: ReviewManager = x; var a34: UIApplication = x; var a35: AppUpdate = x; var a36: StoreKit = x; var a37: UIKit = x; var a38: update = x; var a39: appStore = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "SKStoreProductViewController", "var", "SKStoreReviewController", "var", "var", "AppUpdater", "let", "true"),
            keywords("var a: SKStoreProductViewController = c; var b: SKStoreReviewController = m; var c: StoreKit = k; var d: AppUpdater = q; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: SKStoreProductViewController = c; var b: SKStoreReviewController = m; var c: StoreKit = k; var d: AppUpdater = q; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun update333DartScalaCsGroovy() {
        // v0.1.333 update audit: Dart InAppUpdate and AppUpdateInfo, Scala AppUpdateManager, C# AppUpdater and UpdateManager, Groovy AppUpdateManager dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "InAppUpdate", "var", "AppUpdateInfo", "var", "AppUpdateResult", "var", "UpdateAvailability", "var", "InstallStatus", "var", "Upgrader", "var", "UpgraderAlert", "var", "UpgraderMessages", "var", "UpgraderStoreController", "var", "UpgraderVersionInfo", "var", "Appcast", "var", "AppcastItem", "var", "VersionInfo", "var", "UpgraderOS", "var", "UpgraderState", "var", "UpgraderDialogStyle", "var", "UpgraderCupertinoStoreController", "var", "UpgraderPlayStoreController", "var", "UpgraderMacOSStoreController", "var", "UpgraderWindowsStoreController", "var", "UpgraderLinuxStoreController", "var", "UpgraderFuchsiaStoreController", "var", "NewVersionPlus", "var", "VersionStatus", "var", "ShorebirdCodePush", "var", "ShorebirdUpdater", "var", "UpdateStatus", "var", "Patch", "var", "UpdateTrack", "var", "PatchInfo", "var", "OtaUpdate", "var", "OtaEvent", "var", "OtaStatus", "var", "AppUpdateManager", "var", "InstallState", "var", "ReviewManager", "var", "UpdateManager", "var", "UpdateChecker", "var", "VersionChecker", "var", "AppUpdater", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: InAppUpdate = x; var a1: AppUpdateInfo = x; var a2: AppUpdateResult = x; var a3: UpdateAvailability = x; var a4: InstallStatus = x; var a5: Upgrader = x; var a6: UpgraderAlert = x; var a7: UpgraderMessages = x; var a8: UpgraderStoreController = x; var a9: UpgraderVersionInfo = x; var a10: Appcast = x; var a11: AppcastItem = x; var a12: VersionInfo = x; var a13: UpgraderOS = x; var a14: UpgraderState = x; var a15: UpgraderDialogStyle = x; var a16: UpgraderCupertinoStoreController = x; var a17: UpgraderPlayStoreController = x; var a18: UpgraderMacOSStoreController = x; var a19: UpgraderWindowsStoreController = x; var a20: UpgraderLinuxStoreController = x; var a21: UpgraderFuchsiaStoreController = x; var a22: NewVersionPlus = x; var a23: VersionStatus = x; var a24: ShorebirdCodePush = x; var a25: ShorebirdUpdater = x; var a26: UpdateStatus = x; var a27: Patch = x; var a28: UpdateTrack = x; var a29: PatchInfo = x; var a30: OtaUpdate = x; var a31: OtaEvent = x; var a32: OtaStatus = x; var a33: AppUpdateManager = x; var a34: InstallState = x; var a35: ReviewManager = x; var a36: UpdateManager = x; var a37: UpdateChecker = x; var a38: VersionChecker = x; var a39: AppUpdater = x; var a40: AppUpdate = x; var a41: in_app_update = x; var a42: upgrader = x; var a43: update = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: InAppUpdate = x; var a1: AppUpdateInfo = x; var a2: AppUpdateResult = x; var a3: UpdateAvailability = x; var a4: InstallStatus = x; var a5: Upgrader = x; var a6: UpgraderAlert = x; var a7: UpgraderMessages = x; var a8: UpgraderStoreController = x; var a9: UpgraderVersionInfo = x; var a10: Appcast = x; var a11: AppcastItem = x; var a12: VersionInfo = x; var a13: UpgraderOS = x; var a14: UpgraderState = x; var a15: UpgraderDialogStyle = x; var a16: UpgraderCupertinoStoreController = x; var a17: UpgraderPlayStoreController = x; var a18: UpgraderMacOSStoreController = x; var a19: UpgraderWindowsStoreController = x; var a20: UpgraderLinuxStoreController = x; var a21: UpgraderFuchsiaStoreController = x; var a22: NewVersionPlus = x; var a23: VersionStatus = x; var a24: ShorebirdCodePush = x; var a25: ShorebirdUpdater = x; var a26: UpdateStatus = x; var a27: Patch = x; var a28: UpdateTrack = x; var a29: PatchInfo = x; var a30: OtaUpdate = x; var a31: OtaEvent = x; var a32: OtaStatus = x; var a33: AppUpdateManager = x; var a34: InstallState = x; var a35: ReviewManager = x; var a36: UpdateManager = x; var a37: UpdateChecker = x; var a38: VersionChecker = x; var a39: AppUpdater = x; var a40: AppUpdate = x; var a41: in_app_update = x; var a42: upgrader = x; var a43: update = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "InAppUpdate", "var", "AppUpdateInfo", "var", "var", "true"),
            keywords("var a: InAppUpdate = f; var b: AppUpdateInfo = c; var c: AppUpdate = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: InAppUpdate = f; var b: AppUpdateInfo = c; var c: AppUpdate = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "AppUpdateManager", "null", "val", "AppUpdateManagerFactory", "null", "val", "AppUpdateInfo", "null", "val", "AppUpdateOptions", "null", "val", "AppUpdateType", "null", "val", "UpdateAvailability", "null", "val", "InstallState", "null", "val", "InstallStateUpdatedListener", "null", "val", "InstallStatus", "null", "val", "InstallErrorCode", "null", "val", "FakeAppUpdateManager", "null", "val", "ReviewManager", "null", "val", "ReviewManagerFactory", "null", "val", "ReviewInfo", "null", "val", "FakeReviewManager", "null", "val", "PackageInstaller", "null", "val", "SessionInfo", "null", "val", "SessionParams", "null", "val", "VersionedPackage", "null", "val", "PackageInfo", "null", "val", "ApplicationInfo", "null", "val", "InstallSourceInfo", "null", "val", "SplitInstallManager", "null", "val", "SplitInstallManagerFactory", "null", "val", "SplitInstallSessionState", "null", "val", "SplitInstallStateUpdatedListener", "null", "val", "SplitInstallRequest", "null", "val", "SplitInstallException", "null", "val", "SplitInstallErrorCode", "null", "val", "SplitInstallSessionStatus", "null", "val", "FakeSplitInstallManager", "null", "val", "SplitCompat", "null", "val", "AssetPackManager", "null", "val", "AssetPackManagerFactory", "null", "val", "AssetPackState", "null", "val", "AssetPackLocation", "null", "val", "AssetPackStates", "null", "val", "AssetPackStateUpdateListener", "null", "val", "AssetPackErrorCode", "null", "val", "AssetPackStatus", "null", "val", "FakeAssetPackManager", "null", "val", "AppUpdateClient", "null", "val", "CheckUpdateCallBack", "null", "val", "ApkUpgradeInfo", "null", "val", "UpgradeInfo", "null", "val", "JosAppsClient", "null", "val", "AppUpdater", "null", "val", "UpdateChecker", "null", "val", "AppUpdateChecker", "null", "val", "VersionChecker", "null", "val", "UpdateManager", "null", "val", "UpdateInfo", "null", "val", "UpdateListener", "null", "val", "UpdateCallback", "null", "val", "UpdateConfig", "null", "val", "UpdateDialog", "null", "val", "UpdateService", "null", "val", "UpdateNotification", "null", "val", "UpdateDownloadListener", "null", "val", "UpdateAppManager", "null", "val", "UpdateAppBean", "null", "val", "UpdateAppUtils", "null", "val", "ForceUpdateManager", "null", "val", "InAppUpdate", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: AppUpdateManager = null; val a1: AppUpdateManagerFactory = null; val a2: AppUpdateInfo = null; val a3: AppUpdateOptions = null; val a4: AppUpdateType = null; val a5: UpdateAvailability = null; val a6: InstallState = null; val a7: InstallStateUpdatedListener = null; val a8: InstallStatus = null; val a9: InstallErrorCode = null; val a10: FakeAppUpdateManager = null; val a11: ReviewManager = null; val a12: ReviewManagerFactory = null; val a13: ReviewInfo = null; val a14: FakeReviewManager = null; val a15: PackageInstaller = null; val a16: SessionInfo = null; val a17: SessionParams = null; val a18: VersionedPackage = null; val a19: PackageInfo = null; val a20: ApplicationInfo = null; val a21: InstallSourceInfo = null; val a22: SplitInstallManager = null; val a23: SplitInstallManagerFactory = null; val a24: SplitInstallSessionState = null; val a25: SplitInstallStateUpdatedListener = null; val a26: SplitInstallRequest = null; val a27: SplitInstallException = null; val a28: SplitInstallErrorCode = null; val a29: SplitInstallSessionStatus = null; val a30: FakeSplitInstallManager = null; val a31: SplitCompat = null; val a32: AssetPackManager = null; val a33: AssetPackManagerFactory = null; val a34: AssetPackState = null; val a35: AssetPackLocation = null; val a36: AssetPackStates = null; val a37: AssetPackStateUpdateListener = null; val a38: AssetPackErrorCode = null; val a39: AssetPackStatus = null; val a40: FakeAssetPackManager = null; val a41: AppUpdateClient = null; val a42: CheckUpdateCallBack = null; val a43: ApkUpgradeInfo = null; val a44: UpgradeInfo = null; val a45: JosAppsClient = null; val a46: AppUpdater = null; val a47: UpdateChecker = null; val a48: AppUpdateChecker = null; val a49: VersionChecker = null; val a50: UpdateManager = null; val a51: UpdateInfo = null; val a52: UpdateListener = null; val a53: UpdateCallback = null; val a54: UpdateConfig = null; val a55: UpdateDialog = null; val a56: UpdateService = null; val a57: UpdateNotification = null; val a58: UpdateDownloadListener = null; val a59: UpdateAppManager = null; val a60: UpdateAppBean = null; val a61: UpdateAppUtils = null; val a62: ForceUpdateManager = null; val a63: InAppUpdate = null; val a64: AppUpdate = null; val a65: android = null; val a66: com = null; val a67: google = null; val a68: update = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AppUpdateManager = null; val a1: AppUpdateManagerFactory = null; val a2: AppUpdateInfo = null; val a3: AppUpdateOptions = null; val a4: AppUpdateType = null; val a5: UpdateAvailability = null; val a6: InstallState = null; val a7: InstallStateUpdatedListener = null; val a8: InstallStatus = null; val a9: InstallErrorCode = null; val a10: FakeAppUpdateManager = null; val a11: ReviewManager = null; val a12: ReviewManagerFactory = null; val a13: ReviewInfo = null; val a14: FakeReviewManager = null; val a15: PackageInstaller = null; val a16: SessionInfo = null; val a17: SessionParams = null; val a18: VersionedPackage = null; val a19: PackageInfo = null; val a20: ApplicationInfo = null; val a21: InstallSourceInfo = null; val a22: SplitInstallManager = null; val a23: SplitInstallManagerFactory = null; val a24: SplitInstallSessionState = null; val a25: SplitInstallStateUpdatedListener = null; val a26: SplitInstallRequest = null; val a27: SplitInstallException = null; val a28: SplitInstallErrorCode = null; val a29: SplitInstallSessionStatus = null; val a30: FakeSplitInstallManager = null; val a31: SplitCompat = null; val a32: AssetPackManager = null; val a33: AssetPackManagerFactory = null; val a34: AssetPackState = null; val a35: AssetPackLocation = null; val a36: AssetPackStates = null; val a37: AssetPackStateUpdateListener = null; val a38: AssetPackErrorCode = null; val a39: AssetPackStatus = null; val a40: FakeAssetPackManager = null; val a41: AppUpdateClient = null; val a42: CheckUpdateCallBack = null; val a43: ApkUpgradeInfo = null; val a44: UpgradeInfo = null; val a45: JosAppsClient = null; val a46: AppUpdater = null; val a47: UpdateChecker = null; val a48: AppUpdateChecker = null; val a49: VersionChecker = null; val a50: UpdateManager = null; val a51: UpdateInfo = null; val a52: UpdateListener = null; val a53: UpdateCallback = null; val a54: UpdateConfig = null; val a55: UpdateDialog = null; val a56: UpdateService = null; val a57: UpdateNotification = null; val a58: UpdateDownloadListener = null; val a59: UpdateAppManager = null; val a60: UpdateAppBean = null; val a61: UpdateAppUtils = null; val a62: ForceUpdateManager = null; val a63: InAppUpdate = null; val a64: AppUpdate = null; val a65: android = null; val a66: com = null; val a67: google = null; val a68: update = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "AppUpdateManager", "null", "val", "InstallState", "null", "val", "true"),
            keywords("val a: AppUpdateManager = null; val b: InstallState = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: AppUpdateManager = null; val b: InstallState = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("AppUpdater", "null", "AutoUpdater", "null", "UpdateInfoEventArgs", "null", "DownloadUpdateDialog", "null", "UpdateManager", "null", "UpdateInfo", "null", "ReleaseEntry", "null", "VelopackApp", "null", "VelopackAsset", "null", "GithubSource", "null", "SimpleWebSource", "null", "SparkleUpdater", "null", "AppCastItem", "null", "AppCast", "null", "NetSparkleUpdater", "null", "StoreContext", "null", "StoreProduct", "null", "StorePackageUpdate", "null", "StorePackageUpdateResult", "null", "StorePackageUpdateStatus", "null", "StoreAppLicense", "null", "StoreLicense", "null", "StoreProductQueryResult", "null", "StorePurchaseResult", "null", "StorePurchaseStatus", "null", "VersionTracking", "null", "AppInfo", "null", "AppUpdateManager", "null", "AppUpdateInfo", "null", "InstallState", "null", "ReviewManager", "null", "SKStoreProductViewController", "null", "SKStoreReviewController", "null", "InAppUpdate", "null", "UpdateChecker", "null", "VersionChecker", "null", "UpdateService", "null", "UpdateDialog", "null", "UpdateNotification", "null", "UpdateConfig", "null", "UpdateListener", "null", "UpdateCallback", "null", "ForceUpdateManager", "null", "AppUpdateChecker", "null", "PackageInstaller", "null", "SessionInfo", "null", "SessionParams", "null", "null", "null", "Windows", "null", "null", "null", "bool", "true"),
            keywords("AppUpdater a0 = null; AutoUpdater a1 = null; UpdateInfoEventArgs a2 = null; DownloadUpdateDialog a3 = null; UpdateManager a4 = null; UpdateInfo a5 = null; ReleaseEntry a6 = null; VelopackApp a7 = null; VelopackAsset a8 = null; GithubSource a9 = null; SimpleWebSource a10 = null; SparkleUpdater a11 = null; AppCastItem a12 = null; AppCast a13 = null; NetSparkleUpdater a14 = null; StoreContext a15 = null; StoreProduct a16 = null; StorePackageUpdate a17 = null; StorePackageUpdateResult a18 = null; StorePackageUpdateStatus a19 = null; StoreAppLicense a20 = null; StoreLicense a21 = null; StoreProductQueryResult a22 = null; StorePurchaseResult a23 = null; StorePurchaseStatus a24 = null; VersionTracking a25 = null; AppInfo a26 = null; AppUpdateManager a27 = null; AppUpdateInfo a28 = null; InstallState a29 = null; ReviewManager a30 = null; SKStoreProductViewController a31 = null; SKStoreReviewController a32 = null; InAppUpdate a33 = null; UpdateChecker a34 = null; VersionChecker a35 = null; UpdateService a36 = null; UpdateDialog a37 = null; UpdateNotification a38 = null; UpdateConfig a39 = null; UpdateListener a40 = null; UpdateCallback a41 = null; ForceUpdateManager a42 = null; AppUpdateChecker a43 = null; PackageInstaller a44 = null; SessionInfo a45 = null; SessionParams a46 = null; AppUpdate a47 = null; Microsoft a48 = null; Windows a49 = null; Velopack a50 = null; update a51 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("AppUpdater a0 = null; AutoUpdater a1 = null; UpdateInfoEventArgs a2 = null; DownloadUpdateDialog a3 = null; UpdateManager a4 = null; UpdateInfo a5 = null; ReleaseEntry a6 = null; VelopackApp a7 = null; VelopackAsset a8 = null; GithubSource a9 = null; SimpleWebSource a10 = null; SparkleUpdater a11 = null; AppCastItem a12 = null; AppCast a13 = null; NetSparkleUpdater a14 = null; StoreContext a15 = null; StoreProduct a16 = null; StorePackageUpdate a17 = null; StorePackageUpdateResult a18 = null; StorePackageUpdateStatus a19 = null; StoreAppLicense a20 = null; StoreLicense a21 = null; StoreProductQueryResult a22 = null; StorePurchaseResult a23 = null; StorePurchaseStatus a24 = null; VersionTracking a25 = null; AppInfo a26 = null; AppUpdateManager a27 = null; AppUpdateInfo a28 = null; InstallState a29 = null; ReviewManager a30 = null; SKStoreProductViewController a31 = null; SKStoreReviewController a32 = null; InAppUpdate a33 = null; UpdateChecker a34 = null; VersionChecker a35 = null; UpdateService a36 = null; UpdateDialog a37 = null; UpdateNotification a38 = null; UpdateConfig a39 = null; UpdateListener a40 = null; UpdateCallback a41 = null; ForceUpdateManager a42 = null; AppUpdateChecker a43 = null; PackageInstaller a44 = null; SessionInfo a45 = null; SessionParams a46 = null; AppUpdate a47 = null; Microsoft a48 = null; Windows a49 = null; Velopack a50 = null; update a51 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("AppUpdater", "null", "UpdateManager", "null", "bool", "true"),
            keywords("AppUpdater a = null; UpdateManager b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("AppUpdater a = null; UpdateManager b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("AppUpdateManager", "null", "AppUpdateManagerFactory", "null", "AppUpdateInfo", "null", "AppUpdateOptions", "null", "AppUpdateType", "null", "UpdateAvailability", "null", "InstallState", "null", "InstallStateUpdatedListener", "null", "InstallStatus", "null", "InstallErrorCode", "null", "FakeAppUpdateManager", "null", "ReviewManager", "null", "ReviewManagerFactory", "null", "ReviewInfo", "null", "FakeReviewManager", "null", "PackageInstaller", "null", "SessionInfo", "null", "SessionParams", "null", "VersionedPackage", "null", "PackageInfo", "null", "ApplicationInfo", "null", "InstallSourceInfo", "null", "SplitInstallManager", "null", "SplitInstallManagerFactory", "null", "SplitInstallSessionState", "null", "SplitInstallStateUpdatedListener", "null", "SplitInstallRequest", "null", "SplitInstallException", "null", "SplitInstallErrorCode", "null", "SplitInstallSessionStatus", "null", "FakeSplitInstallManager", "null", "SplitCompat", "null", "AssetPackManager", "null", "AssetPackManagerFactory", "null", "AssetPackState", "null", "AssetPackLocation", "null", "AssetPackStates", "null", "AssetPackStateUpdateListener", "null", "AssetPackErrorCode", "null", "AssetPackStatus", "null", "FakeAssetPackManager", "null", "AppUpdateClient", "null", "CheckUpdateCallBack", "null", "ApkUpgradeInfo", "null", "UpgradeInfo", "null", "JosAppsClient", "null", "AppUpdater", "null", "UpdateChecker", "null", "AppUpdateChecker", "null", "VersionChecker", "null", "UpdateManager", "null", "UpdateInfo", "null", "UpdateListener", "null", "UpdateCallback", "null", "UpdateConfig", "null", "UpdateDialog", "null", "UpdateService", "null", "UpdateNotification", "null", "UpdateDownloadListener", "null", "UpdateAppManager", "null", "UpdateAppBean", "null", "UpdateAppUtils", "null", "ForceUpdateManager", "null", "InAppUpdate", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("AppUpdateManager a0 = null; AppUpdateManagerFactory a1 = null; AppUpdateInfo a2 = null; AppUpdateOptions a3 = null; AppUpdateType a4 = null; UpdateAvailability a5 = null; InstallState a6 = null; InstallStateUpdatedListener a7 = null; InstallStatus a8 = null; InstallErrorCode a9 = null; FakeAppUpdateManager a10 = null; ReviewManager a11 = null; ReviewManagerFactory a12 = null; ReviewInfo a13 = null; FakeReviewManager a14 = null; PackageInstaller a15 = null; SessionInfo a16 = null; SessionParams a17 = null; VersionedPackage a18 = null; PackageInfo a19 = null; ApplicationInfo a20 = null; InstallSourceInfo a21 = null; SplitInstallManager a22 = null; SplitInstallManagerFactory a23 = null; SplitInstallSessionState a24 = null; SplitInstallStateUpdatedListener a25 = null; SplitInstallRequest a26 = null; SplitInstallException a27 = null; SplitInstallErrorCode a28 = null; SplitInstallSessionStatus a29 = null; FakeSplitInstallManager a30 = null; SplitCompat a31 = null; AssetPackManager a32 = null; AssetPackManagerFactory a33 = null; AssetPackState a34 = null; AssetPackLocation a35 = null; AssetPackStates a36 = null; AssetPackStateUpdateListener a37 = null; AssetPackErrorCode a38 = null; AssetPackStatus a39 = null; FakeAssetPackManager a40 = null; AppUpdateClient a41 = null; CheckUpdateCallBack a42 = null; ApkUpgradeInfo a43 = null; UpgradeInfo a44 = null; JosAppsClient a45 = null; AppUpdater a46 = null; UpdateChecker a47 = null; AppUpdateChecker a48 = null; VersionChecker a49 = null; UpdateManager a50 = null; UpdateInfo a51 = null; UpdateListener a52 = null; UpdateCallback a53 = null; UpdateConfig a54 = null; UpdateDialog a55 = null; UpdateService a56 = null; UpdateNotification a57 = null; UpdateDownloadListener a58 = null; UpdateAppManager a59 = null; UpdateAppBean a60 = null; UpdateAppUtils a61 = null; ForceUpdateManager a62 = null; InAppUpdate a63 = null; AppUpdate a64 = null; android a65 = null; com a66 = null; google a67 = null; update a68 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("AppUpdateManager a0 = null; AppUpdateManagerFactory a1 = null; AppUpdateInfo a2 = null; AppUpdateOptions a3 = null; AppUpdateType a4 = null; UpdateAvailability a5 = null; InstallState a6 = null; InstallStateUpdatedListener a7 = null; InstallStatus a8 = null; InstallErrorCode a9 = null; FakeAppUpdateManager a10 = null; ReviewManager a11 = null; ReviewManagerFactory a12 = null; ReviewInfo a13 = null; FakeReviewManager a14 = null; PackageInstaller a15 = null; SessionInfo a16 = null; SessionParams a17 = null; VersionedPackage a18 = null; PackageInfo a19 = null; ApplicationInfo a20 = null; InstallSourceInfo a21 = null; SplitInstallManager a22 = null; SplitInstallManagerFactory a23 = null; SplitInstallSessionState a24 = null; SplitInstallStateUpdatedListener a25 = null; SplitInstallRequest a26 = null; SplitInstallException a27 = null; SplitInstallErrorCode a28 = null; SplitInstallSessionStatus a29 = null; FakeSplitInstallManager a30 = null; SplitCompat a31 = null; AssetPackManager a32 = null; AssetPackManagerFactory a33 = null; AssetPackState a34 = null; AssetPackLocation a35 = null; AssetPackStates a36 = null; AssetPackStateUpdateListener a37 = null; AssetPackErrorCode a38 = null; AssetPackStatus a39 = null; FakeAssetPackManager a40 = null; AppUpdateClient a41 = null; CheckUpdateCallBack a42 = null; ApkUpgradeInfo a43 = null; UpgradeInfo a44 = null; JosAppsClient a45 = null; AppUpdater a46 = null; UpdateChecker a47 = null; AppUpdateChecker a48 = null; VersionChecker a49 = null; UpdateManager a50 = null; UpdateInfo a51 = null; UpdateListener a52 = null; UpdateCallback a53 = null; UpdateConfig a54 = null; UpdateDialog a55 = null; UpdateService a56 = null; UpdateNotification a57 = null; UpdateDownloadListener a58 = null; UpdateAppManager a59 = null; UpdateAppBean a60 = null; UpdateAppUtils a61 = null; ForceUpdateManager a62 = null; InAppUpdate a63 = null; AppUpdate a64 = null; android a65 = null; com a66 = null; google a67 = null; update a68 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("AppUpdateManager", "null", "InstallState", "null", "def", "true"),
            keywords("AppUpdateManager a = null; InstallState b = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("AppUpdateManager a = null; InstallState b = null; def y = true", SyntaxLanguage.GROOVY)
        )
    }

    @Test
    fun update333ObjcHtmlPythonConfirm() {
        // v0.1.333 update audit: ObjC SKStoreProductViewController and AppUpdater dye; HTML input and type dye as before, Python AppUpdater stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("SKStoreProductViewController", "nil", "SKStoreProductViewControllerDelegate", "nil", "SKStoreReviewController", "nil", "SKStorefront", "nil", "SKProduct", "nil", "SKProductsRequest", "nil", "SKProductsResponse", "nil", "SKPaymentQueue", "nil", "iVersion", "nil", "iRate", "nil", "Appirater", "nil", "Siren", "nil", "Harpy", "nil", "UpdateManager", "nil", "UpdateChecker", "nil", "AppUpdater", "nil", "VersionChecker", "nil", "ForceUpdateManager", "nil", "AppUpdateManager", "nil", "AppUpdateInfo", "nil", "InstallState", "nil", "ReviewManager", "nil", "InAppUpdate", "nil", "UIApplication", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SKStoreProductViewController *a0 = nil; SKStoreProductViewControllerDelegate *a1 = nil; SKStoreReviewController *a2 = nil; SKStorefront *a3 = nil; SKProduct *a4 = nil; SKProductsRequest *a5 = nil; SKProductsResponse *a6 = nil; SKPaymentQueue *a7 = nil; iVersion *a8 = nil; iRate *a9 = nil; Appirater *a10 = nil; Siren *a11 = nil; Harpy *a12 = nil; UpdateManager *a13 = nil; UpdateChecker *a14 = nil; AppUpdater *a15 = nil; VersionChecker *a16 = nil; ForceUpdateManager *a17 = nil; AppUpdateManager *a18 = nil; AppUpdateInfo *a19 = nil; InstallState *a20 = nil; ReviewManager *a21 = nil; InAppUpdate *a22 = nil; UIApplication *a23 = nil; AppUpdate *a24 = nil; StoreKit *a25 = nil; UIKit *a26 = nil; update *a27 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SKStoreProductViewController *a0 = nil; SKStoreProductViewControllerDelegate *a1 = nil; SKStoreReviewController *a2 = nil; SKStorefront *a3 = nil; SKProduct *a4 = nil; SKProductsRequest *a5 = nil; SKProductsResponse *a6 = nil; SKPaymentQueue *a7 = nil; iVersion *a8 = nil; iRate *a9 = nil; Appirater *a10 = nil; Siren *a11 = nil; Harpy *a12 = nil; UpdateManager *a13 = nil; UpdateChecker *a14 = nil; AppUpdater *a15 = nil; VersionChecker *a16 = nil; ForceUpdateManager *a17 = nil; AppUpdateManager *a18 = nil; AppUpdateInfo *a19 = nil; InstallState *a20 = nil; ReviewManager *a21 = nil; InAppUpdate *a22 = nil; UIApplication *a23 = nil; AppUpdate *a24 = nil; StoreKit *a25 = nil; UIKit *a26 = nil; update *a27 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("SKStoreProductViewController", "nil", "AppUpdater", "nil", "BOOL", "YES"),
            keywords("SKStoreProductViewController *a = nil; AppUpdater *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SKStoreProductViewController *a = nil; AppUpdater *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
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
            keywords("a = AppUpdater\nb = UpdateManager\nc = AppUpdate\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AppUpdater\nb = UpdateManager\nc = AppUpdate\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = AppUpdater\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AppUpdater\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: AppUpdater = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: AppUpdater = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 333\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 333\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 333\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 333\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = AppUpdater\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AppUpdater\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 333; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 333; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 333\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 333\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 333\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 333\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 333; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 333; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 333; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 333; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("AppUpdateManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AppUpdateManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("AppUpdateManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AppUpdateManager true", SyntaxLanguage.PLAIN)
        )
    }
}
