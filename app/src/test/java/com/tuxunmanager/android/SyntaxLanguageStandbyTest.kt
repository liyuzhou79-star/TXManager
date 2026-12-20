package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageStandbyTest: standby audit tests
 * in v0.1.396 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageStandbyTest {

    @Test
    fun standby396KotlinJavaScala() {
        // v0.1.396 standby audit: Kotlin requestUnarchive and ACTION_AUTO_REVOKE_PERMISSIONS, Java ArchivedPackageInfo, Scala requestUnarchive, getAppStandbyBucket dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "UsageStatsManager", "val", "AppStandbyInfo", "val", "StandbyBuckets", "val", "PackageManager", "val", "PackageInstaller", "val", "ArchivedPackageInfo", "val", "ArchivedActivityInfo", "val", "UnarchivalState", "val", "ArchiveCompatibilityParams", "val", "UnusedAppRestrictionsConstants", "val", "PackageManagerCompat", "val", "IntentCompat", "val", "UnusedAppRestrictionsBackportService", "val", "UnusedAppRestrictionsBackportCallback", "val", "AppHibernationService", "val", "AppHibernationJobService", "val", "getAppStandbyBucket", "val", "getAppStandbyBuckets", "val", "setAppStandbyBucket", "val", "getStandbyBucket", "val", "isAppInactive", "val", "setAppInactive", "val", "requestArchive", "val", "requestUnarchive", "val", "installPackageArchived", "val", "reportUnarchivalState", "val", "reportUnarchivalStatus", "val", "createGenericErrorState", "val", "createInsufficientStorageState", "val", "createNoConnectivityState", "val", "createOkState", "val", "createUserActionRequiredState", "val", "isAppArchivable", "val", "getArchivedPackage", "val", "isArchived", "val", "setArchiveCompatibility", "val", "setEnableIconOverlay", "val", "setEnableUnarchivalConfirmation", "val", "getLauncherActivities", "val", "setLauncherActivities", "val", "getUnusedAppRestrictionsStatus", "val", "createManageUnusedAppRestrictionsIntent", "val", "isAutoRevokeWhitelisted", "val", "setAutoRevokeWhitelisted", "val", "isPermissionRevocationEnabled", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: UsageStatsManager = x; val a1: AppStandbyInfo = x; val a2: StandbyBuckets = x; val a3: PackageManager = x; val a4: PackageInstaller = x; val a5: ArchivedPackageInfo = x; val a6: ArchivedActivityInfo = x; val a7: UnarchivalState = x; val a8: ArchiveCompatibilityParams = x; val a9: UnusedAppRestrictionsConstants = x; val a10: PackageManagerCompat = x; val a11: IntentCompat = x; val a12: UnusedAppRestrictionsBackportService = x; val a13: UnusedAppRestrictionsBackportCallback = x; val a14: AppHibernationService = x; val a15: AppHibernationJobService = x; val a16: getAppStandbyBucket = x; val a17: getAppStandbyBuckets = x; val a18: setAppStandbyBucket = x; val a19: getStandbyBucket = x; val a20: isAppInactive = x; val a21: setAppInactive = x; val a22: requestArchive = x; val a23: requestUnarchive = x; val a24: installPackageArchived = x; val a25: reportUnarchivalState = x; val a26: reportUnarchivalStatus = x; val a27: createGenericErrorState = x; val a28: createInsufficientStorageState = x; val a29: createNoConnectivityState = x; val a30: createOkState = x; val a31: createUserActionRequiredState = x; val a32: isAppArchivable = x; val a33: getArchivedPackage = x; val a34: isArchived = x; val a35: setArchiveCompatibility = x; val a36: setEnableIconOverlay = x; val a37: setEnableUnarchivalConfirmation = x; val a38: getLauncherActivities = x; val a39: setLauncherActivities = x; val a40: getUnusedAppRestrictionsStatus = x; val a41: createManageUnusedAppRestrictionsIntent = x; val a42: isAutoRevokeWhitelisted = x; val a43: setAutoRevokeWhitelisted = x; val a44: isPermissionRevocationEnabled = x; val a45: isAppArchived = x; val a46: AppHibernationManager = x; val a47: PROPERTY_ALLOW_ARCHIVING = x; val a48: FLAG_PERMISSION_AUTO_REVOKED = x; val a49: bucket = x; val a50: archive = x; val a51: standby = x; val a52: hibernation = x; val a53: unused = x; val a54: android = x; val a55: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: UsageStatsManager = x; val a1: AppStandbyInfo = x; val a2: StandbyBuckets = x; val a3: PackageManager = x; val a4: PackageInstaller = x; val a5: ArchivedPackageInfo = x; val a6: ArchivedActivityInfo = x; val a7: UnarchivalState = x; val a8: ArchiveCompatibilityParams = x; val a9: UnusedAppRestrictionsConstants = x; val a10: PackageManagerCompat = x; val a11: IntentCompat = x; val a12: UnusedAppRestrictionsBackportService = x; val a13: UnusedAppRestrictionsBackportCallback = x; val a14: AppHibernationService = x; val a15: AppHibernationJobService = x; val a16: getAppStandbyBucket = x; val a17: getAppStandbyBuckets = x; val a18: setAppStandbyBucket = x; val a19: getStandbyBucket = x; val a20: isAppInactive = x; val a21: setAppInactive = x; val a22: requestArchive = x; val a23: requestUnarchive = x; val a24: installPackageArchived = x; val a25: reportUnarchivalState = x; val a26: reportUnarchivalStatus = x; val a27: createGenericErrorState = x; val a28: createInsufficientStorageState = x; val a29: createNoConnectivityState = x; val a30: createOkState = x; val a31: createUserActionRequiredState = x; val a32: isAppArchivable = x; val a33: getArchivedPackage = x; val a34: isArchived = x; val a35: setArchiveCompatibility = x; val a36: setEnableIconOverlay = x; val a37: setEnableUnarchivalConfirmation = x; val a38: getLauncherActivities = x; val a39: setLauncherActivities = x; val a40: getUnusedAppRestrictionsStatus = x; val a41: createManageUnusedAppRestrictionsIntent = x; val a42: isAutoRevokeWhitelisted = x; val a43: setAutoRevokeWhitelisted = x; val a44: isPermissionRevocationEnabled = x; val a45: isAppArchived = x; val a46: AppHibernationManager = x; val a47: PROPERTY_ALLOW_ARCHIVING = x; val a48: FLAG_PERMISSION_AUTO_REVOKED = x; val a49: bucket = x; val a50: archive = x; val a51: standby = x; val a52: hibernation = x; val a53: unused = x; val a54: android = x; val a55: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "STANDBY_BUCKET_EXEMPTED", "val", "STANDBY_BUCKET_ACTIVE", "val", "STANDBY_BUCKET_WORKING_SET", "val", "STANDBY_BUCKET_FREQUENT", "val", "STANDBY_BUCKET_RARE", "val", "STANDBY_BUCKET_RESTRICTED", "val", "STANDBY_BUCKET_NEVER", "val", "STANDBY_BUCKET_CHANGED", "val", "ACTION_AUTO_REVOKE_PERMISSIONS", "val", "ACTION_MANAGE_UNUSED_APPS", "val", "ACTION_UNARCHIVE_PACKAGE", "val", "EXTRA_UNARCHIVE_ALL_USERS", "val", "EXTRA_UNARCHIVE_ID", "val", "EXTRA_UNARCHIVE_PACKAGE_NAME", "val", "EXTRA_UNARCHIVE_STATUS", "val", "UNARCHIVAL_OK", "val", "UNARCHIVAL_GENERIC_ERROR", "val", "UNARCHIVAL_ERROR_USER_ACTION_NEEDED", "val", "UNARCHIVAL_ERROR_INSUFFICIENT_STORAGE", "val", "UNARCHIVAL_ERROR_NO_CONNECTIVITY", "val", "UNARCHIVAL_ERROR_INSTALLER_DISABLED", "val", "UNARCHIVAL_ERROR_INSTALLER_UNINSTALLED", "val", "MATCH_ARCHIVED_PACKAGES", "val", "DELETE_ARCHIVE", "val", "ACTION_PERMISSION_REVOCATION_SETTINGS", "val", "ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION", "val", "FEATURE_NOT_AVAILABLE", "val", "val", "API_30_BACKPORT", "val", "val", "val", "val", "WHITELIST_AUTO_REVOKE_PERMISSIONS", "val", "OP_AUTO_REVOKE_PERMISSIONS_IF_UNUSED", "val", "OP_AUTO_REVOKE_MANAGED_BY_INSTALLER", "val", "getComponentName", "val", "getMonochromeIcon", "val", "setMonochromeIcon", "val", "getDefaultToDeviceProtectedStorage", "val", "setDefaultToDeviceProtectedStorage", "val", "getRequestLegacyExternalStorage", "val", "setRequestLegacyExternalStorage", "val", "getUserDataFragile", "val", "setUserDataFragile", "val", "getSigningInfo", "val", "setSigningInfo", "val", "getTargetSdkVersion", "val", "setTargetSdkVersion", "val", "getVersionCodeMajor", "val", "setVersionCodeMajor", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: STANDBY_BUCKET_EXEMPTED = x; val a1: STANDBY_BUCKET_ACTIVE = x; val a2: STANDBY_BUCKET_WORKING_SET = x; val a3: STANDBY_BUCKET_FREQUENT = x; val a4: STANDBY_BUCKET_RARE = x; val a5: STANDBY_BUCKET_RESTRICTED = x; val a6: STANDBY_BUCKET_NEVER = x; val a7: STANDBY_BUCKET_CHANGED = x; val a8: ACTION_AUTO_REVOKE_PERMISSIONS = x; val a9: ACTION_MANAGE_UNUSED_APPS = x; val a10: ACTION_UNARCHIVE_PACKAGE = x; val a11: EXTRA_UNARCHIVE_ALL_USERS = x; val a12: EXTRA_UNARCHIVE_ID = x; val a13: EXTRA_UNARCHIVE_PACKAGE_NAME = x; val a14: EXTRA_UNARCHIVE_STATUS = x; val a15: UNARCHIVAL_OK = x; val a16: UNARCHIVAL_GENERIC_ERROR = x; val a17: UNARCHIVAL_ERROR_USER_ACTION_NEEDED = x; val a18: UNARCHIVAL_ERROR_INSUFFICIENT_STORAGE = x; val a19: UNARCHIVAL_ERROR_NO_CONNECTIVITY = x; val a20: UNARCHIVAL_ERROR_INSTALLER_DISABLED = x; val a21: UNARCHIVAL_ERROR_INSTALLER_UNINSTALLED = x; val a22: MATCH_ARCHIVED_PACKAGES = x; val a23: DELETE_ARCHIVE = x; val a24: ACTION_PERMISSION_REVOCATION_SETTINGS = x; val a25: ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION = x; val a26: FEATURE_NOT_AVAILABLE = x; val a27: API_30 = x; val a28: API_30_BACKPORT = x; val a29: API_31 = x; val a30: DISABLED = x; val a31: ERROR = x; val a32: WHITELIST_AUTO_REVOKE_PERMISSIONS = x; val a33: OP_AUTO_REVOKE_PERMISSIONS_IF_UNUSED = x; val a34: OP_AUTO_REVOKE_MANAGED_BY_INSTALLER = x; val a35: getComponentName = x; val a36: getMonochromeIcon = x; val a37: setMonochromeIcon = x; val a38: getDefaultToDeviceProtectedStorage = x; val a39: setDefaultToDeviceProtectedStorage = x; val a40: getRequestLegacyExternalStorage = x; val a41: setRequestLegacyExternalStorage = x; val a42: getUserDataFragile = x; val a43: setUserDataFragile = x; val a44: getSigningInfo = x; val a45: setSigningInfo = x; val a46: getTargetSdkVersion = x; val a47: setTargetSdkVersion = x; val a48: getVersionCodeMajor = x; val a49: setVersionCodeMajor = x; val a50: bucket = x; val a51: archive = x; val a52: standby = x; val a53: hibernation = x; val a54: unused = x; val a55: android = x; val a56: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: STANDBY_BUCKET_EXEMPTED = x; val a1: STANDBY_BUCKET_ACTIVE = x; val a2: STANDBY_BUCKET_WORKING_SET = x; val a3: STANDBY_BUCKET_FREQUENT = x; val a4: STANDBY_BUCKET_RARE = x; val a5: STANDBY_BUCKET_RESTRICTED = x; val a6: STANDBY_BUCKET_NEVER = x; val a7: STANDBY_BUCKET_CHANGED = x; val a8: ACTION_AUTO_REVOKE_PERMISSIONS = x; val a9: ACTION_MANAGE_UNUSED_APPS = x; val a10: ACTION_UNARCHIVE_PACKAGE = x; val a11: EXTRA_UNARCHIVE_ALL_USERS = x; val a12: EXTRA_UNARCHIVE_ID = x; val a13: EXTRA_UNARCHIVE_PACKAGE_NAME = x; val a14: EXTRA_UNARCHIVE_STATUS = x; val a15: UNARCHIVAL_OK = x; val a16: UNARCHIVAL_GENERIC_ERROR = x; val a17: UNARCHIVAL_ERROR_USER_ACTION_NEEDED = x; val a18: UNARCHIVAL_ERROR_INSUFFICIENT_STORAGE = x; val a19: UNARCHIVAL_ERROR_NO_CONNECTIVITY = x; val a20: UNARCHIVAL_ERROR_INSTALLER_DISABLED = x; val a21: UNARCHIVAL_ERROR_INSTALLER_UNINSTALLED = x; val a22: MATCH_ARCHIVED_PACKAGES = x; val a23: DELETE_ARCHIVE = x; val a24: ACTION_PERMISSION_REVOCATION_SETTINGS = x; val a25: ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION = x; val a26: FEATURE_NOT_AVAILABLE = x; val a27: API_30 = x; val a28: API_30_BACKPORT = x; val a29: API_31 = x; val a30: DISABLED = x; val a31: ERROR = x; val a32: WHITELIST_AUTO_REVOKE_PERMISSIONS = x; val a33: OP_AUTO_REVOKE_PERMISSIONS_IF_UNUSED = x; val a34: OP_AUTO_REVOKE_MANAGED_BY_INSTALLER = x; val a35: getComponentName = x; val a36: getMonochromeIcon = x; val a37: setMonochromeIcon = x; val a38: getDefaultToDeviceProtectedStorage = x; val a39: setDefaultToDeviceProtectedStorage = x; val a40: getRequestLegacyExternalStorage = x; val a41: setRequestLegacyExternalStorage = x; val a42: getUserDataFragile = x; val a43: setUserDataFragile = x; val a44: getSigningInfo = x; val a45: setSigningInfo = x; val a46: getTargetSdkVersion = x; val a47: setTargetSdkVersion = x; val a48: getVersionCodeMajor = x; val a49: setVersionCodeMajor = x; val a50: bucket = x; val a51: archive = x; val a52: standby = x; val a53: hibernation = x; val a54: unused = x; val a55: android = x; val a56: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("UsageStatsManager", "null", "AppStandbyInfo", "null", "StandbyBuckets", "null", "PackageManager", "null", "PackageInstaller", "null", "ArchivedPackageInfo", "null", "ArchivedActivityInfo", "null", "UnarchivalState", "null", "ArchiveCompatibilityParams", "null", "UnusedAppRestrictionsConstants", "null", "PackageManagerCompat", "null", "IntentCompat", "null", "UnusedAppRestrictionsBackportService", "null", "UnusedAppRestrictionsBackportCallback", "null", "AppHibernationService", "null", "AppHibernationJobService", "null", "getAppStandbyBucket", "null", "getAppStandbyBuckets", "null", "setAppStandbyBucket", "null", "getStandbyBucket", "null", "isAppInactive", "null", "setAppInactive", "null", "requestArchive", "null", "requestUnarchive", "null", "installPackageArchived", "null", "reportUnarchivalState", "null", "reportUnarchivalStatus", "null", "createGenericErrorState", "null", "createInsufficientStorageState", "null", "createNoConnectivityState", "null", "createOkState", "null", "createUserActionRequiredState", "null", "isAppArchivable", "null", "getArchivedPackage", "null", "isArchived", "null", "setArchiveCompatibility", "null", "setEnableIconOverlay", "null", "setEnableUnarchivalConfirmation", "null", "getLauncherActivities", "null", "setLauncherActivities", "null", "getUnusedAppRestrictionsStatus", "null", "createManageUnusedAppRestrictionsIntent", "null", "isAutoRevokeWhitelisted", "null", "setAutoRevokeWhitelisted", "null", "isPermissionRevocationEnabled", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("UsageStatsManager a0 = null; AppStandbyInfo a1 = null; StandbyBuckets a2 = null; PackageManager a3 = null; PackageInstaller a4 = null; ArchivedPackageInfo a5 = null; ArchivedActivityInfo a6 = null; UnarchivalState a7 = null; ArchiveCompatibilityParams a8 = null; UnusedAppRestrictionsConstants a9 = null; PackageManagerCompat a10 = null; IntentCompat a11 = null; UnusedAppRestrictionsBackportService a12 = null; UnusedAppRestrictionsBackportCallback a13 = null; AppHibernationService a14 = null; AppHibernationJobService a15 = null; getAppStandbyBucket a16 = null; getAppStandbyBuckets a17 = null; setAppStandbyBucket a18 = null; getStandbyBucket a19 = null; isAppInactive a20 = null; setAppInactive a21 = null; requestArchive a22 = null; requestUnarchive a23 = null; installPackageArchived a24 = null; reportUnarchivalState a25 = null; reportUnarchivalStatus a26 = null; createGenericErrorState a27 = null; createInsufficientStorageState a28 = null; createNoConnectivityState a29 = null; createOkState a30 = null; createUserActionRequiredState a31 = null; isAppArchivable a32 = null; getArchivedPackage a33 = null; isArchived a34 = null; setArchiveCompatibility a35 = null; setEnableIconOverlay a36 = null; setEnableUnarchivalConfirmation a37 = null; getLauncherActivities a38 = null; setLauncherActivities a39 = null; getUnusedAppRestrictionsStatus a40 = null; createManageUnusedAppRestrictionsIntent a41 = null; isAutoRevokeWhitelisted a42 = null; setAutoRevokeWhitelisted a43 = null; isPermissionRevocationEnabled a44 = null; isAppArchived a45 = null; AppHibernationManager a46 = null; PROPERTY_ALLOW_ARCHIVING a47 = null; FLAG_PERMISSION_AUTO_REVOKED a48 = null; bucket a49 = null; archive a50 = null; standby a51 = null; hibernation a52 = null; unused a53 = null; android a54 = null; androidx a55 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("UsageStatsManager a0 = null; AppStandbyInfo a1 = null; StandbyBuckets a2 = null; PackageManager a3 = null; PackageInstaller a4 = null; ArchivedPackageInfo a5 = null; ArchivedActivityInfo a6 = null; UnarchivalState a7 = null; ArchiveCompatibilityParams a8 = null; UnusedAppRestrictionsConstants a9 = null; PackageManagerCompat a10 = null; IntentCompat a11 = null; UnusedAppRestrictionsBackportService a12 = null; UnusedAppRestrictionsBackportCallback a13 = null; AppHibernationService a14 = null; AppHibernationJobService a15 = null; getAppStandbyBucket a16 = null; getAppStandbyBuckets a17 = null; setAppStandbyBucket a18 = null; getStandbyBucket a19 = null; isAppInactive a20 = null; setAppInactive a21 = null; requestArchive a22 = null; requestUnarchive a23 = null; installPackageArchived a24 = null; reportUnarchivalState a25 = null; reportUnarchivalStatus a26 = null; createGenericErrorState a27 = null; createInsufficientStorageState a28 = null; createNoConnectivityState a29 = null; createOkState a30 = null; createUserActionRequiredState a31 = null; isAppArchivable a32 = null; getArchivedPackage a33 = null; isArchived a34 = null; setArchiveCompatibility a35 = null; setEnableIconOverlay a36 = null; setEnableUnarchivalConfirmation a37 = null; getLauncherActivities a38 = null; setLauncherActivities a39 = null; getUnusedAppRestrictionsStatus a40 = null; createManageUnusedAppRestrictionsIntent a41 = null; isAutoRevokeWhitelisted a42 = null; setAutoRevokeWhitelisted a43 = null; isPermissionRevocationEnabled a44 = null; isAppArchived a45 = null; AppHibernationManager a46 = null; PROPERTY_ALLOW_ARCHIVING a47 = null; FLAG_PERMISSION_AUTO_REVOKED a48 = null; bucket a49 = null; archive a50 = null; standby a51 = null; hibernation a52 = null; unused a53 = null; android a54 = null; androidx a55 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("STANDBY_BUCKET_EXEMPTED", "null", "STANDBY_BUCKET_ACTIVE", "null", "STANDBY_BUCKET_WORKING_SET", "null", "STANDBY_BUCKET_FREQUENT", "null", "STANDBY_BUCKET_RARE", "null", "STANDBY_BUCKET_RESTRICTED", "null", "STANDBY_BUCKET_NEVER", "null", "STANDBY_BUCKET_CHANGED", "null", "ACTION_AUTO_REVOKE_PERMISSIONS", "null", "ACTION_MANAGE_UNUSED_APPS", "null", "ACTION_UNARCHIVE_PACKAGE", "null", "EXTRA_UNARCHIVE_ALL_USERS", "null", "EXTRA_UNARCHIVE_ID", "null", "EXTRA_UNARCHIVE_PACKAGE_NAME", "null", "EXTRA_UNARCHIVE_STATUS", "null", "UNARCHIVAL_OK", "null", "UNARCHIVAL_GENERIC_ERROR", "null", "UNARCHIVAL_ERROR_USER_ACTION_NEEDED", "null", "UNARCHIVAL_ERROR_INSUFFICIENT_STORAGE", "null", "UNARCHIVAL_ERROR_NO_CONNECTIVITY", "null", "UNARCHIVAL_ERROR_INSTALLER_DISABLED", "null", "UNARCHIVAL_ERROR_INSTALLER_UNINSTALLED", "null", "MATCH_ARCHIVED_PACKAGES", "null", "DELETE_ARCHIVE", "null", "ACTION_PERMISSION_REVOCATION_SETTINGS", "null", "ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION", "null", "FEATURE_NOT_AVAILABLE", "null", "null", "API_30_BACKPORT", "null", "null", "null", "null", "WHITELIST_AUTO_REVOKE_PERMISSIONS", "null", "OP_AUTO_REVOKE_PERMISSIONS_IF_UNUSED", "null", "OP_AUTO_REVOKE_MANAGED_BY_INSTALLER", "null", "getComponentName", "null", "getMonochromeIcon", "null", "setMonochromeIcon", "null", "getDefaultToDeviceProtectedStorage", "null", "setDefaultToDeviceProtectedStorage", "null", "getRequestLegacyExternalStorage", "null", "setRequestLegacyExternalStorage", "null", "getUserDataFragile", "null", "setUserDataFragile", "null", "getSigningInfo", "null", "setSigningInfo", "null", "getTargetSdkVersion", "null", "setTargetSdkVersion", "null", "getVersionCodeMajor", "null", "setVersionCodeMajor", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("STANDBY_BUCKET_EXEMPTED a0 = null; STANDBY_BUCKET_ACTIVE a1 = null; STANDBY_BUCKET_WORKING_SET a2 = null; STANDBY_BUCKET_FREQUENT a3 = null; STANDBY_BUCKET_RARE a4 = null; STANDBY_BUCKET_RESTRICTED a5 = null; STANDBY_BUCKET_NEVER a6 = null; STANDBY_BUCKET_CHANGED a7 = null; ACTION_AUTO_REVOKE_PERMISSIONS a8 = null; ACTION_MANAGE_UNUSED_APPS a9 = null; ACTION_UNARCHIVE_PACKAGE a10 = null; EXTRA_UNARCHIVE_ALL_USERS a11 = null; EXTRA_UNARCHIVE_ID a12 = null; EXTRA_UNARCHIVE_PACKAGE_NAME a13 = null; EXTRA_UNARCHIVE_STATUS a14 = null; UNARCHIVAL_OK a15 = null; UNARCHIVAL_GENERIC_ERROR a16 = null; UNARCHIVAL_ERROR_USER_ACTION_NEEDED a17 = null; UNARCHIVAL_ERROR_INSUFFICIENT_STORAGE a18 = null; UNARCHIVAL_ERROR_NO_CONNECTIVITY a19 = null; UNARCHIVAL_ERROR_INSTALLER_DISABLED a20 = null; UNARCHIVAL_ERROR_INSTALLER_UNINSTALLED a21 = null; MATCH_ARCHIVED_PACKAGES a22 = null; DELETE_ARCHIVE a23 = null; ACTION_PERMISSION_REVOCATION_SETTINGS a24 = null; ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION a25 = null; FEATURE_NOT_AVAILABLE a26 = null; API_30 a27 = null; API_30_BACKPORT a28 = null; API_31 a29 = null; DISABLED a30 = null; ERROR a31 = null; WHITELIST_AUTO_REVOKE_PERMISSIONS a32 = null; OP_AUTO_REVOKE_PERMISSIONS_IF_UNUSED a33 = null; OP_AUTO_REVOKE_MANAGED_BY_INSTALLER a34 = null; getComponentName a35 = null; getMonochromeIcon a36 = null; setMonochromeIcon a37 = null; getDefaultToDeviceProtectedStorage a38 = null; setDefaultToDeviceProtectedStorage a39 = null; getRequestLegacyExternalStorage a40 = null; setRequestLegacyExternalStorage a41 = null; getUserDataFragile a42 = null; setUserDataFragile a43 = null; getSigningInfo a44 = null; setSigningInfo a45 = null; getTargetSdkVersion a46 = null; setTargetSdkVersion a47 = null; getVersionCodeMajor a48 = null; setVersionCodeMajor a49 = null; bucket a50 = null; archive a51 = null; standby a52 = null; hibernation a53 = null; unused a54 = null; android a55 = null; androidx a56 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("STANDBY_BUCKET_EXEMPTED a0 = null; STANDBY_BUCKET_ACTIVE a1 = null; STANDBY_BUCKET_WORKING_SET a2 = null; STANDBY_BUCKET_FREQUENT a3 = null; STANDBY_BUCKET_RARE a4 = null; STANDBY_BUCKET_RESTRICTED a5 = null; STANDBY_BUCKET_NEVER a6 = null; STANDBY_BUCKET_CHANGED a7 = null; ACTION_AUTO_REVOKE_PERMISSIONS a8 = null; ACTION_MANAGE_UNUSED_APPS a9 = null; ACTION_UNARCHIVE_PACKAGE a10 = null; EXTRA_UNARCHIVE_ALL_USERS a11 = null; EXTRA_UNARCHIVE_ID a12 = null; EXTRA_UNARCHIVE_PACKAGE_NAME a13 = null; EXTRA_UNARCHIVE_STATUS a14 = null; UNARCHIVAL_OK a15 = null; UNARCHIVAL_GENERIC_ERROR a16 = null; UNARCHIVAL_ERROR_USER_ACTION_NEEDED a17 = null; UNARCHIVAL_ERROR_INSUFFICIENT_STORAGE a18 = null; UNARCHIVAL_ERROR_NO_CONNECTIVITY a19 = null; UNARCHIVAL_ERROR_INSTALLER_DISABLED a20 = null; UNARCHIVAL_ERROR_INSTALLER_UNINSTALLED a21 = null; MATCH_ARCHIVED_PACKAGES a22 = null; DELETE_ARCHIVE a23 = null; ACTION_PERMISSION_REVOCATION_SETTINGS a24 = null; ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION a25 = null; FEATURE_NOT_AVAILABLE a26 = null; API_30 a27 = null; API_30_BACKPORT a28 = null; API_31 a29 = null; DISABLED a30 = null; ERROR a31 = null; WHITELIST_AUTO_REVOKE_PERMISSIONS a32 = null; OP_AUTO_REVOKE_PERMISSIONS_IF_UNUSED a33 = null; OP_AUTO_REVOKE_MANAGED_BY_INSTALLER a34 = null; getComponentName a35 = null; getMonochromeIcon a36 = null; setMonochromeIcon a37 = null; getDefaultToDeviceProtectedStorage a38 = null; setDefaultToDeviceProtectedStorage a39 = null; getRequestLegacyExternalStorage a40 = null; setRequestLegacyExternalStorage a41 = null; getUserDataFragile a42 = null; setUserDataFragile a43 = null; getSigningInfo a44 = null; setSigningInfo a45 = null; getTargetSdkVersion a46 = null; setTargetSdkVersion a47 = null; getVersionCodeMajor a48 = null; setVersionCodeMajor a49 = null; bucket a50 = null; archive a51 = null; standby a52 = null; hibernation a53 = null; unused a54 = null; android a55 = null; androidx a56 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "UsageStatsManager", "null", "val", "AppStandbyInfo", "null", "val", "StandbyBuckets", "null", "val", "PackageManager", "null", "val", "PackageInstaller", "null", "val", "ArchivedPackageInfo", "null", "val", "ArchivedActivityInfo", "null", "val", "UnarchivalState", "null", "val", "ArchiveCompatibilityParams", "null", "val", "UnusedAppRestrictionsConstants", "null", "val", "PackageManagerCompat", "null", "val", "IntentCompat", "null", "val", "UnusedAppRestrictionsBackportService", "null", "val", "UnusedAppRestrictionsBackportCallback", "null", "val", "AppHibernationService", "null", "val", "AppHibernationJobService", "null", "val", "getAppStandbyBucket", "null", "val", "getAppStandbyBuckets", "null", "val", "setAppStandbyBucket", "null", "val", "getStandbyBucket", "null", "val", "isAppInactive", "null", "val", "setAppInactive", "null", "val", "requestArchive", "null", "val", "requestUnarchive", "null", "val", "installPackageArchived", "null", "val", "reportUnarchivalState", "null", "val", "reportUnarchivalStatus", "null", "val", "createGenericErrorState", "null", "val", "createInsufficientStorageState", "null", "val", "createNoConnectivityState", "null", "val", "createOkState", "null", "val", "createUserActionRequiredState", "null", "val", "isAppArchivable", "null", "val", "getArchivedPackage", "null", "val", "isArchived", "null", "val", "setArchiveCompatibility", "null", "val", "setEnableIconOverlay", "null", "val", "setEnableUnarchivalConfirmation", "null", "val", "getLauncherActivities", "null", "val", "setLauncherActivities", "null", "val", "getUnusedAppRestrictionsStatus", "null", "val", "createManageUnusedAppRestrictionsIntent", "null", "val", "isAutoRevokeWhitelisted", "null", "val", "setAutoRevokeWhitelisted", "null", "val", "isPermissionRevocationEnabled", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: UsageStatsManager = null; val a1: AppStandbyInfo = null; val a2: StandbyBuckets = null; val a3: PackageManager = null; val a4: PackageInstaller = null; val a5: ArchivedPackageInfo = null; val a6: ArchivedActivityInfo = null; val a7: UnarchivalState = null; val a8: ArchiveCompatibilityParams = null; val a9: UnusedAppRestrictionsConstants = null; val a10: PackageManagerCompat = null; val a11: IntentCompat = null; val a12: UnusedAppRestrictionsBackportService = null; val a13: UnusedAppRestrictionsBackportCallback = null; val a14: AppHibernationService = null; val a15: AppHibernationJobService = null; val a16: getAppStandbyBucket = null; val a17: getAppStandbyBuckets = null; val a18: setAppStandbyBucket = null; val a19: getStandbyBucket = null; val a20: isAppInactive = null; val a21: setAppInactive = null; val a22: requestArchive = null; val a23: requestUnarchive = null; val a24: installPackageArchived = null; val a25: reportUnarchivalState = null; val a26: reportUnarchivalStatus = null; val a27: createGenericErrorState = null; val a28: createInsufficientStorageState = null; val a29: createNoConnectivityState = null; val a30: createOkState = null; val a31: createUserActionRequiredState = null; val a32: isAppArchivable = null; val a33: getArchivedPackage = null; val a34: isArchived = null; val a35: setArchiveCompatibility = null; val a36: setEnableIconOverlay = null; val a37: setEnableUnarchivalConfirmation = null; val a38: getLauncherActivities = null; val a39: setLauncherActivities = null; val a40: getUnusedAppRestrictionsStatus = null; val a41: createManageUnusedAppRestrictionsIntent = null; val a42: isAutoRevokeWhitelisted = null; val a43: setAutoRevokeWhitelisted = null; val a44: isPermissionRevocationEnabled = null; val a45: isAppArchived = null; val a46: AppHibernationManager = null; val a47: PROPERTY_ALLOW_ARCHIVING = null; val a48: FLAG_PERMISSION_AUTO_REVOKED = null; val a49: bucket = null; val a50: archive = null; val a51: standby = null; val a52: hibernation = null; val a53: unused = null; val a54: android = null; val a55: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: UsageStatsManager = null; val a1: AppStandbyInfo = null; val a2: StandbyBuckets = null; val a3: PackageManager = null; val a4: PackageInstaller = null; val a5: ArchivedPackageInfo = null; val a6: ArchivedActivityInfo = null; val a7: UnarchivalState = null; val a8: ArchiveCompatibilityParams = null; val a9: UnusedAppRestrictionsConstants = null; val a10: PackageManagerCompat = null; val a11: IntentCompat = null; val a12: UnusedAppRestrictionsBackportService = null; val a13: UnusedAppRestrictionsBackportCallback = null; val a14: AppHibernationService = null; val a15: AppHibernationJobService = null; val a16: getAppStandbyBucket = null; val a17: getAppStandbyBuckets = null; val a18: setAppStandbyBucket = null; val a19: getStandbyBucket = null; val a20: isAppInactive = null; val a21: setAppInactive = null; val a22: requestArchive = null; val a23: requestUnarchive = null; val a24: installPackageArchived = null; val a25: reportUnarchivalState = null; val a26: reportUnarchivalStatus = null; val a27: createGenericErrorState = null; val a28: createInsufficientStorageState = null; val a29: createNoConnectivityState = null; val a30: createOkState = null; val a31: createUserActionRequiredState = null; val a32: isAppArchivable = null; val a33: getArchivedPackage = null; val a34: isArchived = null; val a35: setArchiveCompatibility = null; val a36: setEnableIconOverlay = null; val a37: setEnableUnarchivalConfirmation = null; val a38: getLauncherActivities = null; val a39: setLauncherActivities = null; val a40: getUnusedAppRestrictionsStatus = null; val a41: createManageUnusedAppRestrictionsIntent = null; val a42: isAutoRevokeWhitelisted = null; val a43: setAutoRevokeWhitelisted = null; val a44: isPermissionRevocationEnabled = null; val a45: isAppArchived = null; val a46: AppHibernationManager = null; val a47: PROPERTY_ALLOW_ARCHIVING = null; val a48: FLAG_PERMISSION_AUTO_REVOKED = null; val a49: bucket = null; val a50: archive = null; val a51: standby = null; val a52: hibernation = null; val a53: unused = null; val a54: android = null; val a55: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "STANDBY_BUCKET_EXEMPTED", "null", "val", "STANDBY_BUCKET_ACTIVE", "null", "val", "STANDBY_BUCKET_WORKING_SET", "null", "val", "STANDBY_BUCKET_FREQUENT", "null", "val", "STANDBY_BUCKET_RARE", "null", "val", "STANDBY_BUCKET_RESTRICTED", "null", "val", "STANDBY_BUCKET_NEVER", "null", "val", "STANDBY_BUCKET_CHANGED", "null", "val", "ACTION_AUTO_REVOKE_PERMISSIONS", "null", "val", "ACTION_MANAGE_UNUSED_APPS", "null", "val", "ACTION_UNARCHIVE_PACKAGE", "null", "val", "EXTRA_UNARCHIVE_ALL_USERS", "null", "val", "EXTRA_UNARCHIVE_ID", "null", "val", "EXTRA_UNARCHIVE_PACKAGE_NAME", "null", "val", "EXTRA_UNARCHIVE_STATUS", "null", "val", "UNARCHIVAL_OK", "null", "val", "UNARCHIVAL_GENERIC_ERROR", "null", "val", "UNARCHIVAL_ERROR_USER_ACTION_NEEDED", "null", "val", "UNARCHIVAL_ERROR_INSUFFICIENT_STORAGE", "null", "val", "UNARCHIVAL_ERROR_NO_CONNECTIVITY", "null", "val", "UNARCHIVAL_ERROR_INSTALLER_DISABLED", "null", "val", "UNARCHIVAL_ERROR_INSTALLER_UNINSTALLED", "null", "val", "MATCH_ARCHIVED_PACKAGES", "null", "val", "DELETE_ARCHIVE", "null", "val", "ACTION_PERMISSION_REVOCATION_SETTINGS", "null", "val", "ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION", "null", "val", "FEATURE_NOT_AVAILABLE", "null", "val", "null", "val", "API_30_BACKPORT", "null", "val", "null", "val", "null", "val", "null", "val", "WHITELIST_AUTO_REVOKE_PERMISSIONS", "null", "val", "OP_AUTO_REVOKE_PERMISSIONS_IF_UNUSED", "null", "val", "OP_AUTO_REVOKE_MANAGED_BY_INSTALLER", "null", "val", "getComponentName", "null", "val", "getMonochromeIcon", "null", "val", "setMonochromeIcon", "null", "val", "getDefaultToDeviceProtectedStorage", "null", "val", "setDefaultToDeviceProtectedStorage", "null", "val", "getRequestLegacyExternalStorage", "null", "val", "setRequestLegacyExternalStorage", "null", "val", "getUserDataFragile", "null", "val", "setUserDataFragile", "null", "val", "getSigningInfo", "null", "val", "setSigningInfo", "null", "val", "getTargetSdkVersion", "null", "val", "setTargetSdkVersion", "null", "val", "getVersionCodeMajor", "null", "val", "setVersionCodeMajor", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: STANDBY_BUCKET_EXEMPTED = null; val a1: STANDBY_BUCKET_ACTIVE = null; val a2: STANDBY_BUCKET_WORKING_SET = null; val a3: STANDBY_BUCKET_FREQUENT = null; val a4: STANDBY_BUCKET_RARE = null; val a5: STANDBY_BUCKET_RESTRICTED = null; val a6: STANDBY_BUCKET_NEVER = null; val a7: STANDBY_BUCKET_CHANGED = null; val a8: ACTION_AUTO_REVOKE_PERMISSIONS = null; val a9: ACTION_MANAGE_UNUSED_APPS = null; val a10: ACTION_UNARCHIVE_PACKAGE = null; val a11: EXTRA_UNARCHIVE_ALL_USERS = null; val a12: EXTRA_UNARCHIVE_ID = null; val a13: EXTRA_UNARCHIVE_PACKAGE_NAME = null; val a14: EXTRA_UNARCHIVE_STATUS = null; val a15: UNARCHIVAL_OK = null; val a16: UNARCHIVAL_GENERIC_ERROR = null; val a17: UNARCHIVAL_ERROR_USER_ACTION_NEEDED = null; val a18: UNARCHIVAL_ERROR_INSUFFICIENT_STORAGE = null; val a19: UNARCHIVAL_ERROR_NO_CONNECTIVITY = null; val a20: UNARCHIVAL_ERROR_INSTALLER_DISABLED = null; val a21: UNARCHIVAL_ERROR_INSTALLER_UNINSTALLED = null; val a22: MATCH_ARCHIVED_PACKAGES = null; val a23: DELETE_ARCHIVE = null; val a24: ACTION_PERMISSION_REVOCATION_SETTINGS = null; val a25: ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION = null; val a26: FEATURE_NOT_AVAILABLE = null; val a27: API_30 = null; val a28: API_30_BACKPORT = null; val a29: API_31 = null; val a30: DISABLED = null; val a31: ERROR = null; val a32: WHITELIST_AUTO_REVOKE_PERMISSIONS = null; val a33: OP_AUTO_REVOKE_PERMISSIONS_IF_UNUSED = null; val a34: OP_AUTO_REVOKE_MANAGED_BY_INSTALLER = null; val a35: getComponentName = null; val a36: getMonochromeIcon = null; val a37: setMonochromeIcon = null; val a38: getDefaultToDeviceProtectedStorage = null; val a39: setDefaultToDeviceProtectedStorage = null; val a40: getRequestLegacyExternalStorage = null; val a41: setRequestLegacyExternalStorage = null; val a42: getUserDataFragile = null; val a43: setUserDataFragile = null; val a44: getSigningInfo = null; val a45: setSigningInfo = null; val a46: getTargetSdkVersion = null; val a47: setTargetSdkVersion = null; val a48: getVersionCodeMajor = null; val a49: setVersionCodeMajor = null; val a50: bucket = null; val a51: archive = null; val a52: standby = null; val a53: hibernation = null; val a54: unused = null; val a55: android = null; val a56: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: STANDBY_BUCKET_EXEMPTED = null; val a1: STANDBY_BUCKET_ACTIVE = null; val a2: STANDBY_BUCKET_WORKING_SET = null; val a3: STANDBY_BUCKET_FREQUENT = null; val a4: STANDBY_BUCKET_RARE = null; val a5: STANDBY_BUCKET_RESTRICTED = null; val a6: STANDBY_BUCKET_NEVER = null; val a7: STANDBY_BUCKET_CHANGED = null; val a8: ACTION_AUTO_REVOKE_PERMISSIONS = null; val a9: ACTION_MANAGE_UNUSED_APPS = null; val a10: ACTION_UNARCHIVE_PACKAGE = null; val a11: EXTRA_UNARCHIVE_ALL_USERS = null; val a12: EXTRA_UNARCHIVE_ID = null; val a13: EXTRA_UNARCHIVE_PACKAGE_NAME = null; val a14: EXTRA_UNARCHIVE_STATUS = null; val a15: UNARCHIVAL_OK = null; val a16: UNARCHIVAL_GENERIC_ERROR = null; val a17: UNARCHIVAL_ERROR_USER_ACTION_NEEDED = null; val a18: UNARCHIVAL_ERROR_INSUFFICIENT_STORAGE = null; val a19: UNARCHIVAL_ERROR_NO_CONNECTIVITY = null; val a20: UNARCHIVAL_ERROR_INSTALLER_DISABLED = null; val a21: UNARCHIVAL_ERROR_INSTALLER_UNINSTALLED = null; val a22: MATCH_ARCHIVED_PACKAGES = null; val a23: DELETE_ARCHIVE = null; val a24: ACTION_PERMISSION_REVOCATION_SETTINGS = null; val a25: ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION = null; val a26: FEATURE_NOT_AVAILABLE = null; val a27: API_30 = null; val a28: API_30_BACKPORT = null; val a29: API_31 = null; val a30: DISABLED = null; val a31: ERROR = null; val a32: WHITELIST_AUTO_REVOKE_PERMISSIONS = null; val a33: OP_AUTO_REVOKE_PERMISSIONS_IF_UNUSED = null; val a34: OP_AUTO_REVOKE_MANAGED_BY_INSTALLER = null; val a35: getComponentName = null; val a36: getMonochromeIcon = null; val a37: setMonochromeIcon = null; val a38: getDefaultToDeviceProtectedStorage = null; val a39: setDefaultToDeviceProtectedStorage = null; val a40: getRequestLegacyExternalStorage = null; val a41: setRequestLegacyExternalStorage = null; val a42: getUserDataFragile = null; val a43: setUserDataFragile = null; val a44: getSigningInfo = null; val a45: setSigningInfo = null; val a46: getTargetSdkVersion = null; val a47: setTargetSdkVersion = null; val a48: getVersionCodeMajor = null; val a49: setVersionCodeMajor = null; val a50: bucket = null; val a51: archive = null; val a52: standby = null; val a53: hibernation = null; val a54: unused = null; val a55: android = null; val a56: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun standby396JsSwiftGroovyObjc() {
        // v0.1.396 standby audit: JS window dyes as before and requestUnarchive stays plain, Swift requestUnarchive stays plain and ControlWidget dyes as before, Groovy ArchivedPackageInfo dyes, ObjC requestUnarchive stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = requestUnarchive; const a1 = ArchivedPackageInfo; const a2 = ACTION_AUTO_REVOKE_PERMISSIONS; const a3 = getAppStandbyBucket; const a4 = bucket; const a5 = archive; const a6 = standby; const a7 = hibernation; const a8 = unused; const a9 = window; const a10 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = requestUnarchive; const a1 = ArchivedPackageInfo; const a2 = ACTION_AUTO_REVOKE_PERMISSIONS; const a3 = getAppStandbyBucket; const a4 = bucket; const a5 = archive; const a6 = standby; const a7 = hibernation; const a8 = unused; const a9 = window; const a10 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = requestUnarchive; const a1 = ArchivedPackageInfo; const a2 = ACTION_AUTO_REVOKE_PERMISSIONS; const a3 = getAppStandbyBucket; const a4 = bucket; const a5 = archive; const a6 = standby; const a7 = hibernation; const a8 = unused; const a9 = window; const a10 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = requestUnarchive; const a1 = ArchivedPackageInfo; const a2 = ACTION_AUTO_REVOKE_PERMISSIONS; const a3 = getAppStandbyBucket; const a4 = bucket; const a5 = archive; const a6 = standby; const a7 = hibernation; const a8 = unused; const a9 = window; const a10 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: requestUnarchive = x; let a1: ArchivedPackageInfo = x; let a2: ACTION_AUTO_REVOKE_PERMISSIONS = x; let a3: getAppStandbyBucket = x; let a4: bucket = x; let a5: archive = x; let a6: standby = x; let a7: hibernation = x; let a8: unused = x; let a9: window = x; let a10: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: requestUnarchive = x; let a1: ArchivedPackageInfo = x; let a2: ACTION_AUTO_REVOKE_PERMISSIONS = x; let a3: getAppStandbyBucket = x; let a4: bucket = x; let a5: archive = x; let a6: standby = x; let a7: hibernation = x; let a8: unused = x; let a9: window = x; let a10: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: requestUnarchive = x; let a1: ArchivedPackageInfo = x; let a2: ACTION_AUTO_REVOKE_PERMISSIONS = x; let a3: getAppStandbyBucket = x; let a4: bucket = x; let a5: archive = x; let a6: standby = x; let a7: hibernation = x; let a8: unused = x; let a9: window = x; let a10: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: requestUnarchive = x; let a1: ArchivedPackageInfo = x; let a2: ACTION_AUTO_REVOKE_PERMISSIONS = x; let a3: getAppStandbyBucket = x; let a4: bucket = x; let a5: archive = x; let a6: standby = x; let a7: hibernation = x; let a8: unused = x; let a9: window = x; let a10: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "ControlWidget", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: ControlWidget = x; var a1: requestUnarchive = x; var a2: ArchivedPackageInfo = x; var a3: ACTION_AUTO_REVOKE_PERMISSIONS = x; var a4: bucket = x; var a5: archive = x; var a6: standby = x; var a7: hibernation = x; var a8: unused = x; var a9: foundation = x; var a10: widgetkit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ControlWidget = x; var a1: requestUnarchive = x; var a2: ArchivedPackageInfo = x; var a3: ACTION_AUTO_REVOKE_PERMISSIONS = x; var a4: bucket = x; var a5: archive = x; var a6: standby = x; var a7: hibernation = x; var a8: unused = x; var a9: foundation = x; var a10: widgetkit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "ControlWidget", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: ControlWidget = x; var a1: requestUnarchive = x; var a2: ArchivedPackageInfo = x; var a3: ACTION_AUTO_REVOKE_PERMISSIONS = x; var a4: bucket = x; var a5: archive = x; var a6: standby = x; var a7: hibernation = x; var a8: unused = x; var a9: foundation = x; var a10: widgetkit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ControlWidget = x; var a1: requestUnarchive = x; var a2: ArchivedPackageInfo = x; var a3: ACTION_AUTO_REVOKE_PERMISSIONS = x; var a4: bucket = x; var a5: archive = x; var a6: standby = x; var a7: hibernation = x; var a8: unused = x; var a9: foundation = x; var a10: widgetkit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("UsageStatsManager", "null", "AppStandbyInfo", "null", "StandbyBuckets", "null", "PackageManager", "null", "PackageInstaller", "null", "ArchivedPackageInfo", "null", "ArchivedActivityInfo", "null", "UnarchivalState", "null", "ArchiveCompatibilityParams", "null", "UnusedAppRestrictionsConstants", "null", "PackageManagerCompat", "null", "IntentCompat", "null", "UnusedAppRestrictionsBackportService", "null", "UnusedAppRestrictionsBackportCallback", "null", "AppHibernationService", "null", "AppHibernationJobService", "null", "getAppStandbyBucket", "null", "getAppStandbyBuckets", "null", "setAppStandbyBucket", "null", "getStandbyBucket", "null", "isAppInactive", "null", "setAppInactive", "null", "requestArchive", "null", "requestUnarchive", "null", "installPackageArchived", "null", "reportUnarchivalState", "null", "reportUnarchivalStatus", "null", "createGenericErrorState", "null", "createInsufficientStorageState", "null", "createNoConnectivityState", "null", "createOkState", "null", "createUserActionRequiredState", "null", "isAppArchivable", "null", "getArchivedPackage", "null", "isArchived", "null", "setArchiveCompatibility", "null", "setEnableIconOverlay", "null", "setEnableUnarchivalConfirmation", "null", "getLauncherActivities", "null", "setLauncherActivities", "null", "getUnusedAppRestrictionsStatus", "null", "createManageUnusedAppRestrictionsIntent", "null", "isAutoRevokeWhitelisted", "null", "setAutoRevokeWhitelisted", "null", "isPermissionRevocationEnabled", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("UsageStatsManager a0 = null; AppStandbyInfo a1 = null; StandbyBuckets a2 = null; PackageManager a3 = null; PackageInstaller a4 = null; ArchivedPackageInfo a5 = null; ArchivedActivityInfo a6 = null; UnarchivalState a7 = null; ArchiveCompatibilityParams a8 = null; UnusedAppRestrictionsConstants a9 = null; PackageManagerCompat a10 = null; IntentCompat a11 = null; UnusedAppRestrictionsBackportService a12 = null; UnusedAppRestrictionsBackportCallback a13 = null; AppHibernationService a14 = null; AppHibernationJobService a15 = null; getAppStandbyBucket a16 = null; getAppStandbyBuckets a17 = null; setAppStandbyBucket a18 = null; getStandbyBucket a19 = null; isAppInactive a20 = null; setAppInactive a21 = null; requestArchive a22 = null; requestUnarchive a23 = null; installPackageArchived a24 = null; reportUnarchivalState a25 = null; reportUnarchivalStatus a26 = null; createGenericErrorState a27 = null; createInsufficientStorageState a28 = null; createNoConnectivityState a29 = null; createOkState a30 = null; createUserActionRequiredState a31 = null; isAppArchivable a32 = null; getArchivedPackage a33 = null; isArchived a34 = null; setArchiveCompatibility a35 = null; setEnableIconOverlay a36 = null; setEnableUnarchivalConfirmation a37 = null; getLauncherActivities a38 = null; setLauncherActivities a39 = null; getUnusedAppRestrictionsStatus a40 = null; createManageUnusedAppRestrictionsIntent a41 = null; isAutoRevokeWhitelisted a42 = null; setAutoRevokeWhitelisted a43 = null; isPermissionRevocationEnabled a44 = null; isAppArchived a45 = null; AppHibernationManager a46 = null; PROPERTY_ALLOW_ARCHIVING a47 = null; FLAG_PERMISSION_AUTO_REVOKED a48 = null; bucket a49 = null; archive a50 = null; standby a51 = null; hibernation a52 = null; unused a53 = null; android a54 = null; androidx a55 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("UsageStatsManager a0 = null; AppStandbyInfo a1 = null; StandbyBuckets a2 = null; PackageManager a3 = null; PackageInstaller a4 = null; ArchivedPackageInfo a5 = null; ArchivedActivityInfo a6 = null; UnarchivalState a7 = null; ArchiveCompatibilityParams a8 = null; UnusedAppRestrictionsConstants a9 = null; PackageManagerCompat a10 = null; IntentCompat a11 = null; UnusedAppRestrictionsBackportService a12 = null; UnusedAppRestrictionsBackportCallback a13 = null; AppHibernationService a14 = null; AppHibernationJobService a15 = null; getAppStandbyBucket a16 = null; getAppStandbyBuckets a17 = null; setAppStandbyBucket a18 = null; getStandbyBucket a19 = null; isAppInactive a20 = null; setAppInactive a21 = null; requestArchive a22 = null; requestUnarchive a23 = null; installPackageArchived a24 = null; reportUnarchivalState a25 = null; reportUnarchivalStatus a26 = null; createGenericErrorState a27 = null; createInsufficientStorageState a28 = null; createNoConnectivityState a29 = null; createOkState a30 = null; createUserActionRequiredState a31 = null; isAppArchivable a32 = null; getArchivedPackage a33 = null; isArchived a34 = null; setArchiveCompatibility a35 = null; setEnableIconOverlay a36 = null; setEnableUnarchivalConfirmation a37 = null; getLauncherActivities a38 = null; setLauncherActivities a39 = null; getUnusedAppRestrictionsStatus a40 = null; createManageUnusedAppRestrictionsIntent a41 = null; isAutoRevokeWhitelisted a42 = null; setAutoRevokeWhitelisted a43 = null; isPermissionRevocationEnabled a44 = null; isAppArchived a45 = null; AppHibernationManager a46 = null; PROPERTY_ALLOW_ARCHIVING a47 = null; FLAG_PERMISSION_AUTO_REVOKED a48 = null; bucket a49 = null; archive a50 = null; standby a51 = null; hibernation a52 = null; unused a53 = null; android a54 = null; androidx a55 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("STANDBY_BUCKET_EXEMPTED", "null", "STANDBY_BUCKET_ACTIVE", "null", "STANDBY_BUCKET_WORKING_SET", "null", "STANDBY_BUCKET_FREQUENT", "null", "STANDBY_BUCKET_RARE", "null", "STANDBY_BUCKET_RESTRICTED", "null", "STANDBY_BUCKET_NEVER", "null", "STANDBY_BUCKET_CHANGED", "null", "ACTION_AUTO_REVOKE_PERMISSIONS", "null", "ACTION_MANAGE_UNUSED_APPS", "null", "ACTION_UNARCHIVE_PACKAGE", "null", "EXTRA_UNARCHIVE_ALL_USERS", "null", "EXTRA_UNARCHIVE_ID", "null", "EXTRA_UNARCHIVE_PACKAGE_NAME", "null", "EXTRA_UNARCHIVE_STATUS", "null", "UNARCHIVAL_OK", "null", "UNARCHIVAL_GENERIC_ERROR", "null", "UNARCHIVAL_ERROR_USER_ACTION_NEEDED", "null", "UNARCHIVAL_ERROR_INSUFFICIENT_STORAGE", "null", "UNARCHIVAL_ERROR_NO_CONNECTIVITY", "null", "UNARCHIVAL_ERROR_INSTALLER_DISABLED", "null", "UNARCHIVAL_ERROR_INSTALLER_UNINSTALLED", "null", "MATCH_ARCHIVED_PACKAGES", "null", "DELETE_ARCHIVE", "null", "ACTION_PERMISSION_REVOCATION_SETTINGS", "null", "ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION", "null", "FEATURE_NOT_AVAILABLE", "null", "null", "API_30_BACKPORT", "null", "null", "null", "null", "WHITELIST_AUTO_REVOKE_PERMISSIONS", "null", "OP_AUTO_REVOKE_PERMISSIONS_IF_UNUSED", "null", "OP_AUTO_REVOKE_MANAGED_BY_INSTALLER", "null", "getComponentName", "null", "getMonochromeIcon", "null", "setMonochromeIcon", "null", "getDefaultToDeviceProtectedStorage", "null", "setDefaultToDeviceProtectedStorage", "null", "getRequestLegacyExternalStorage", "null", "setRequestLegacyExternalStorage", "null", "getUserDataFragile", "null", "setUserDataFragile", "null", "getSigningInfo", "null", "setSigningInfo", "null", "getTargetSdkVersion", "null", "setTargetSdkVersion", "null", "getVersionCodeMajor", "null", "setVersionCodeMajor", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("STANDBY_BUCKET_EXEMPTED a0 = null; STANDBY_BUCKET_ACTIVE a1 = null; STANDBY_BUCKET_WORKING_SET a2 = null; STANDBY_BUCKET_FREQUENT a3 = null; STANDBY_BUCKET_RARE a4 = null; STANDBY_BUCKET_RESTRICTED a5 = null; STANDBY_BUCKET_NEVER a6 = null; STANDBY_BUCKET_CHANGED a7 = null; ACTION_AUTO_REVOKE_PERMISSIONS a8 = null; ACTION_MANAGE_UNUSED_APPS a9 = null; ACTION_UNARCHIVE_PACKAGE a10 = null; EXTRA_UNARCHIVE_ALL_USERS a11 = null; EXTRA_UNARCHIVE_ID a12 = null; EXTRA_UNARCHIVE_PACKAGE_NAME a13 = null; EXTRA_UNARCHIVE_STATUS a14 = null; UNARCHIVAL_OK a15 = null; UNARCHIVAL_GENERIC_ERROR a16 = null; UNARCHIVAL_ERROR_USER_ACTION_NEEDED a17 = null; UNARCHIVAL_ERROR_INSUFFICIENT_STORAGE a18 = null; UNARCHIVAL_ERROR_NO_CONNECTIVITY a19 = null; UNARCHIVAL_ERROR_INSTALLER_DISABLED a20 = null; UNARCHIVAL_ERROR_INSTALLER_UNINSTALLED a21 = null; MATCH_ARCHIVED_PACKAGES a22 = null; DELETE_ARCHIVE a23 = null; ACTION_PERMISSION_REVOCATION_SETTINGS a24 = null; ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION a25 = null; FEATURE_NOT_AVAILABLE a26 = null; API_30 a27 = null; API_30_BACKPORT a28 = null; API_31 a29 = null; DISABLED a30 = null; ERROR a31 = null; WHITELIST_AUTO_REVOKE_PERMISSIONS a32 = null; OP_AUTO_REVOKE_PERMISSIONS_IF_UNUSED a33 = null; OP_AUTO_REVOKE_MANAGED_BY_INSTALLER a34 = null; getComponentName a35 = null; getMonochromeIcon a36 = null; setMonochromeIcon a37 = null; getDefaultToDeviceProtectedStorage a38 = null; setDefaultToDeviceProtectedStorage a39 = null; getRequestLegacyExternalStorage a40 = null; setRequestLegacyExternalStorage a41 = null; getUserDataFragile a42 = null; setUserDataFragile a43 = null; getSigningInfo a44 = null; setSigningInfo a45 = null; getTargetSdkVersion a46 = null; setTargetSdkVersion a47 = null; getVersionCodeMajor a48 = null; setVersionCodeMajor a49 = null; bucket a50 = null; archive a51 = null; standby a52 = null; hibernation a53 = null; unused a54 = null; android a55 = null; androidx a56 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("STANDBY_BUCKET_EXEMPTED a0 = null; STANDBY_BUCKET_ACTIVE a1 = null; STANDBY_BUCKET_WORKING_SET a2 = null; STANDBY_BUCKET_FREQUENT a3 = null; STANDBY_BUCKET_RARE a4 = null; STANDBY_BUCKET_RESTRICTED a5 = null; STANDBY_BUCKET_NEVER a6 = null; STANDBY_BUCKET_CHANGED a7 = null; ACTION_AUTO_REVOKE_PERMISSIONS a8 = null; ACTION_MANAGE_UNUSED_APPS a9 = null; ACTION_UNARCHIVE_PACKAGE a10 = null; EXTRA_UNARCHIVE_ALL_USERS a11 = null; EXTRA_UNARCHIVE_ID a12 = null; EXTRA_UNARCHIVE_PACKAGE_NAME a13 = null; EXTRA_UNARCHIVE_STATUS a14 = null; UNARCHIVAL_OK a15 = null; UNARCHIVAL_GENERIC_ERROR a16 = null; UNARCHIVAL_ERROR_USER_ACTION_NEEDED a17 = null; UNARCHIVAL_ERROR_INSUFFICIENT_STORAGE a18 = null; UNARCHIVAL_ERROR_NO_CONNECTIVITY a19 = null; UNARCHIVAL_ERROR_INSTALLER_DISABLED a20 = null; UNARCHIVAL_ERROR_INSTALLER_UNINSTALLED a21 = null; MATCH_ARCHIVED_PACKAGES a22 = null; DELETE_ARCHIVE a23 = null; ACTION_PERMISSION_REVOCATION_SETTINGS a24 = null; ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION a25 = null; FEATURE_NOT_AVAILABLE a26 = null; API_30 a27 = null; API_30_BACKPORT a28 = null; API_31 a29 = null; DISABLED a30 = null; ERROR a31 = null; WHITELIST_AUTO_REVOKE_PERMISSIONS a32 = null; OP_AUTO_REVOKE_PERMISSIONS_IF_UNUSED a33 = null; OP_AUTO_REVOKE_MANAGED_BY_INSTALLER a34 = null; getComponentName a35 = null; getMonochromeIcon a36 = null; setMonochromeIcon a37 = null; getDefaultToDeviceProtectedStorage a38 = null; setDefaultToDeviceProtectedStorage a39 = null; getRequestLegacyExternalStorage a40 = null; setRequestLegacyExternalStorage a41 = null; getUserDataFragile a42 = null; setUserDataFragile a43 = null; getSigningInfo a44 = null; setSigningInfo a45 = null; getTargetSdkVersion a46 = null; setTargetSdkVersion a47 = null; getVersionCodeMajor a48 = null; setVersionCodeMajor a49 = null; bucket a50 = null; archive a51 = null; standby a52 = null; hibernation a53 = null; unused a54 = null; android a55 = null; androidx a56 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("requestUnarchive *a0 = nil; ArchivedPackageInfo *a1 = nil; ACTION_AUTO_REVOKE_PERMISSIONS *a2 = nil; bucket *a3 = nil; archive *a4 = nil; standby *a5 = nil; hibernation *a6 = nil; unused *a7 = nil; foundation *a8 = nil; widgetkit *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("requestUnarchive *a0 = nil; ArchivedPackageInfo *a1 = nil; ACTION_AUTO_REVOKE_PERMISSIONS *a2 = nil; bucket *a3 = nil; archive *a4 = nil; standby *a5 = nil; hibernation *a6 = nil; unused *a7 = nil; foundation *a8 = nil; widgetkit *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("requestUnarchive *a0 = nil; ArchivedPackageInfo *a1 = nil; ACTION_AUTO_REVOKE_PERMISSIONS *a2 = nil; bucket *a3 = nil; archive *a4 = nil; standby *a5 = nil; hibernation *a6 = nil; unused *a7 = nil; foundation *a8 = nil; widgetkit *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("requestUnarchive *a0 = nil; ArchivedPackageInfo *a1 = nil; ACTION_AUTO_REVOKE_PERMISSIONS *a2 = nil; bucket *a3 = nil; archive *a4 = nil; standby *a5 = nil; hibernation *a6 = nil; unused *a7 = nil; foundation *a8 = nil; widgetkit *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun standby396DartCsHtmlPythonConfirm() {
        // v0.1.396 standby audit: Dart requestUnarchive stays plain, C# requestUnarchive stays plain; HTML data-archive and archive dye as before, Python requestUnarchive stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: requestUnarchive = x; var a1: ArchivedPackageInfo = x; var a2: ACTION_AUTO_REVOKE_PERMISSIONS = x; var a3: getAppStandbyBucket = x; var a4: bucket = x; var a5: archive = x; var a6: standby = x; var a7: hibernation = x; var a8: unused = x; var a9: flutter = x; var a10: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: requestUnarchive = x; var a1: ArchivedPackageInfo = x; var a2: ACTION_AUTO_REVOKE_PERMISSIONS = x; var a3: getAppStandbyBucket = x; var a4: bucket = x; var a5: archive = x; var a6: standby = x; var a7: hibernation = x; var a8: unused = x; var a9: flutter = x; var a10: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: requestUnarchive = x; var a1: ArchivedPackageInfo = x; var a2: ACTION_AUTO_REVOKE_PERMISSIONS = x; var a3: getAppStandbyBucket = x; var a4: bucket = x; var a5: archive = x; var a6: standby = x; var a7: hibernation = x; var a8: unused = x; var a9: flutter = x; var a10: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: requestUnarchive = x; var a1: ArchivedPackageInfo = x; var a2: ACTION_AUTO_REVOKE_PERMISSIONS = x; var a3: getAppStandbyBucket = x; var a4: bucket = x; var a5: archive = x; var a6: standby = x; var a7: hibernation = x; var a8: unused = x; var a9: flutter = x; var a10: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("requestUnarchive a0 = null; ArchivedPackageInfo a1 = null; ACTION_AUTO_REVOKE_PERMISSIONS a2 = null; getAppStandbyBucket a3 = null; bucket a4 = null; archive a5 = null; standby a6 = null; hibernation a7 = null; unused a8 = null; windows a9 = null; system a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("requestUnarchive a0 = null; ArchivedPackageInfo a1 = null; ACTION_AUTO_REVOKE_PERMISSIONS a2 = null; getAppStandbyBucket a3 = null; bucket a4 = null; archive a5 = null; standby a6 = null; hibernation a7 = null; unused a8 = null; windows a9 = null; system a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("requestUnarchive a0 = null; ArchivedPackageInfo a1 = null; ACTION_AUTO_REVOKE_PERMISSIONS a2 = null; getAppStandbyBucket a3 = null; bucket a4 = null; archive a5 = null; standby a6 = null; hibernation a7 = null; unused a8 = null; windows a9 = null; system a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("requestUnarchive a0 = null; ArchivedPackageInfo a1 = null; ACTION_AUTO_REVOKE_PERMISSIONS a2 = null; getAppStandbyBucket a3 = null; bucket a4 = null; archive a5 = null; standby a6 = null; hibernation a7 = null; unused a8 = null; windows a9 = null; system a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-archive", "archive", "</div", "<script", "</script"),
            keywords("<div data-archive=\"app\" archive=\"x\"></div><script>const a = archive;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-archive=\"app\" archive=\"x\"></div><script>const a = archive;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-archive", "archive", "</div", "<script", "</script"),
            keywords("<div data-archive=\"app\" archive=\"x\"></div><script>const a = archive;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-archive=\"app\" archive=\"x\"></div><script>const a = archive;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = requestUnarchive\nb = getAppStandbyBucket\nc = bucket\nd = archive\ne = standby\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = requestUnarchive\nb = getAppStandbyBucket\nc = bucket\nd = archive\ne = standby\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = requestUnarchive\nb = getAppStandbyBucket\nc = bucket\nd = archive\ne = standby\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = requestUnarchive\nb = getAppStandbyBucket\nc = bucket\nd = archive\ne = standby\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: ArchivedPackageInfo = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: ArchivedPackageInfo = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 396\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 396\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 396\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 396\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = ArchivedPackageInfo\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ArchivedPackageInfo\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 396; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 396; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 396\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 396\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 396\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 396\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 396; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 396; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 396; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 396; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: ArchivedPackageInfo = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: ArchivedPackageInfo = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 396\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 396\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 396\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 396\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = ArchivedPackageInfo\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ArchivedPackageInfo\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 396; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 396; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 396\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 396\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 396\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 396\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 396; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 396; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 396; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 396; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("ArchivedPackageInfo true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("ArchivedPackageInfo true", SyntaxLanguage.PLAIN)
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
            keywords("ArchivedPackageInfo true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("ArchivedPackageInfo true", SyntaxLanguage.PLAIN)
        )
    }
}
