package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageBackupTest: backup and restore audit tests in
 * v0.1.367 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageBackupTest {

    @Test
    fun backup367KotlinJavaSwift() {
        // v0.1.367 backup audit: Kotlin BackupTransport and requestBackup, Java BackupTransport, Swift CKSyncEngine, BackupManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "BackupManager", "val", "BackupAgent", "val", "BackupAgentHelper", "val", "BackupHelper", "val", "BackupDataInput", "val", "BackupDataOutput", "val", "BackupDataInputStream", "val", "BackupDataOutputStream", "val", "FullBackupDataOutput", "val", "BackupTransport", "val", "BackupQuotaExceededException", "val", "BackupManagerMonitor", "val", "BackupRestoreEventLogger", "val", "FileBackupHelper", "val", "SharedPreferencesBackupHelper", "val", "RestoreObserver", "val", "RestoreSet", "val", "DataMigration", "val", "SharedPreferencesMigration", "val", "AutoMigration", "val", "AutoMigrationSpec", "val", "MigrationContainer", "val", "dataChanged", "val", "requestBackup", "val", "requestRestore", "val", "getAvailableRestoreToken", "val", "getCurrentTransport", "val", "selectBackupTransport", "val", "beginRestoreSession", "val", "getAvailableRestoreSets", "val", "restoreAll", "val", "restorePackage", "val", "restorePackages", "val", "restoreSome", "val", "onBackup", "val", "onRestore", "val", "onFullBackup", "val", "onRestoreFile", "val", "onQuotaExceeded", "val", "onRestoreFinished", "val", "restoreStarting", "val", "restoreProgress", "val", "restoreFinished", "val", "addHelper", "val", "readNextHeader", "val", "readEntityData", "val", "writeEntityHeader", "val", "writeEntityData", "val", "val", "getDataSize", "val", "TRANSPORT_OK", "val", "TRANSPORT_ERROR", "val", "TRANSPORT_PACKAGE_REJECTED", "val", "TRANSPORT_NOT_INITIALIZED", "val", "TRANSPORT_QUOTA_EXCEEDED", "val", "FLAG_NON_INCREMENTAL", "val", "FLAG_CLIENT_SIDE_ENCRYPTION_ENABLED", "val", "FLAG_DEVICE_TO_DEVICE_TRANSFER", "val", "FLAG_USER_INITIATED", "val", "ERROR_BACKUP_NOT_ALLOWED", "val", "ERROR_TRANSPORT_ABORTED", "val", "ERROR_PACKAGE_NOT_FOUND", "val", "ERROR_AGENT_FAILURE", "val", "ERROR_TRANSPORT_QUOTA_EXCEEDED", "val", "ERROR_TRANSPORT_PACKAGE_REJECTED", "val", "val", "val", "val", "Migration", "val", "val", "Data", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: BackupManager = x; val a1: BackupAgent = x; val a2: BackupAgentHelper = x; val a3: BackupHelper = x; val a4: BackupDataInput = x; val a5: BackupDataOutput = x; val a6: BackupDataInputStream = x; val a7: BackupDataOutputStream = x; val a8: FullBackupDataOutput = x; val a9: BackupTransport = x; val a10: BackupQuotaExceededException = x; val a11: BackupManagerMonitor = x; val a12: BackupRestoreEventLogger = x; val a13: FileBackupHelper = x; val a14: SharedPreferencesBackupHelper = x; val a15: RestoreObserver = x; val a16: RestoreSet = x; val a17: DataMigration = x; val a18: SharedPreferencesMigration = x; val a19: AutoMigration = x; val a20: AutoMigrationSpec = x; val a21: MigrationContainer = x; val a22: dataChanged = x; val a23: requestBackup = x; val a24: requestRestore = x; val a25: getAvailableRestoreToken = x; val a26: getCurrentTransport = x; val a27: selectBackupTransport = x; val a28: beginRestoreSession = x; val a29: getAvailableRestoreSets = x; val a30: restoreAll = x; val a31: restorePackage = x; val a32: restorePackages = x; val a33: restoreSome = x; val a34: onBackup = x; val a35: onRestore = x; val a36: onFullBackup = x; val a37: onRestoreFile = x; val a38: onQuotaExceeded = x; val a39: onRestoreFinished = x; val a40: restoreStarting = x; val a41: restoreProgress = x; val a42: restoreFinished = x; val a43: addHelper = x; val a44: readNextHeader = x; val a45: readEntityData = x; val a46: writeEntityHeader = x; val a47: writeEntityData = x; val a48: getKey = x; val a49: getDataSize = x; val a50: TRANSPORT_OK = x; val a51: TRANSPORT_ERROR = x; val a52: TRANSPORT_PACKAGE_REJECTED = x; val a53: TRANSPORT_NOT_INITIALIZED = x; val a54: TRANSPORT_QUOTA_EXCEEDED = x; val a55: FLAG_NON_INCREMENTAL = x; val a56: FLAG_CLIENT_SIDE_ENCRYPTION_ENABLED = x; val a57: FLAG_DEVICE_TO_DEVICE_TRANSFER = x; val a58: FLAG_USER_INITIATED = x; val a59: ERROR_BACKUP_NOT_ALLOWED = x; val a60: ERROR_TRANSPORT_ABORTED = x; val a61: ERROR_PACKAGE_NOT_FOUND = x; val a62: ERROR_AGENT_FAILURE = x; val a63: ERROR_TRANSPORT_QUOTA_EXCEEDED = x; val a64: ERROR_TRANSPORT_PACKAGE_REJECTED = x; val a65: Backup = x; val a66: Restore = x; val a67: Sync = x; val a68: Migration = x; val a69: Migrate = x; val a70: Data = x; val a71: backup = x; val a72: restore = x; val a73: sync = x; val a74: migrate = x; val a75: android = x; val a76: androidx = x; val a77: cloud = x; val a78: storage = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BackupManager = x; val a1: BackupAgent = x; val a2: BackupAgentHelper = x; val a3: BackupHelper = x; val a4: BackupDataInput = x; val a5: BackupDataOutput = x; val a6: BackupDataInputStream = x; val a7: BackupDataOutputStream = x; val a8: FullBackupDataOutput = x; val a9: BackupTransport = x; val a10: BackupQuotaExceededException = x; val a11: BackupManagerMonitor = x; val a12: BackupRestoreEventLogger = x; val a13: FileBackupHelper = x; val a14: SharedPreferencesBackupHelper = x; val a15: RestoreObserver = x; val a16: RestoreSet = x; val a17: DataMigration = x; val a18: SharedPreferencesMigration = x; val a19: AutoMigration = x; val a20: AutoMigrationSpec = x; val a21: MigrationContainer = x; val a22: dataChanged = x; val a23: requestBackup = x; val a24: requestRestore = x; val a25: getAvailableRestoreToken = x; val a26: getCurrentTransport = x; val a27: selectBackupTransport = x; val a28: beginRestoreSession = x; val a29: getAvailableRestoreSets = x; val a30: restoreAll = x; val a31: restorePackage = x; val a32: restorePackages = x; val a33: restoreSome = x; val a34: onBackup = x; val a35: onRestore = x; val a36: onFullBackup = x; val a37: onRestoreFile = x; val a38: onQuotaExceeded = x; val a39: onRestoreFinished = x; val a40: restoreStarting = x; val a41: restoreProgress = x; val a42: restoreFinished = x; val a43: addHelper = x; val a44: readNextHeader = x; val a45: readEntityData = x; val a46: writeEntityHeader = x; val a47: writeEntityData = x; val a48: getKey = x; val a49: getDataSize = x; val a50: TRANSPORT_OK = x; val a51: TRANSPORT_ERROR = x; val a52: TRANSPORT_PACKAGE_REJECTED = x; val a53: TRANSPORT_NOT_INITIALIZED = x; val a54: TRANSPORT_QUOTA_EXCEEDED = x; val a55: FLAG_NON_INCREMENTAL = x; val a56: FLAG_CLIENT_SIDE_ENCRYPTION_ENABLED = x; val a57: FLAG_DEVICE_TO_DEVICE_TRANSFER = x; val a58: FLAG_USER_INITIATED = x; val a59: ERROR_BACKUP_NOT_ALLOWED = x; val a60: ERROR_TRANSPORT_ABORTED = x; val a61: ERROR_PACKAGE_NOT_FOUND = x; val a62: ERROR_AGENT_FAILURE = x; val a63: ERROR_TRANSPORT_QUOTA_EXCEEDED = x; val a64: ERROR_TRANSPORT_PACKAGE_REJECTED = x; val a65: Backup = x; val a66: Restore = x; val a67: Sync = x; val a68: Migration = x; val a69: Migrate = x; val a70: Data = x; val a71: backup = x; val a72: restore = x; val a73: sync = x; val a74: migrate = x; val a75: android = x; val a76: androidx = x; val a77: cloud = x; val a78: storage = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "BackupManager", "val", "BackupAgent", "val", "RestoreObserver", "val", "BackupDataInputStream", "val", "BackupDataOutputStream", "val", "BackupTransport", "val", "BackupQuotaExceededException", "val", "BackupRestoreEventLogger", "val", "DataMigration", "val", "SharedPreferencesMigration", "val", "AutoMigration", "val", "AutoMigrationSpec", "val", "MigrationContainer", "val", "requestBackup", "val", "dataChanged", "val", "onRestoreFile", "val", "FLAG_DEVICE_TO_DEVICE_TRANSFER", "val", "TRANSPORT_QUOTA_EXCEEDED", "val", "val", "val", "Migration", "val", "val", "val", "val", "true"),
            keywords("val a0: BackupManager = x; val a1: BackupAgent = x; val a2: RestoreObserver = x; val a3: BackupDataInputStream = x; val a4: BackupDataOutputStream = x; val a5: BackupTransport = x; val a6: BackupQuotaExceededException = x; val a7: BackupRestoreEventLogger = x; val a8: DataMigration = x; val a9: SharedPreferencesMigration = x; val a10: AutoMigration = x; val a11: AutoMigrationSpec = x; val a12: MigrationContainer = x; val a13: requestBackup = x; val a14: dataChanged = x; val a15: onRestoreFile = x; val a16: FLAG_DEVICE_TO_DEVICE_TRANSFER = x; val a17: TRANSPORT_QUOTA_EXCEEDED = x; val a18: Backup = x; val a19: Restore = x; val a20: Migration = x; val a21: android = x; val a22: androidx = x; val a23: backup = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BackupManager = x; val a1: BackupAgent = x; val a2: RestoreObserver = x; val a3: BackupDataInputStream = x; val a4: BackupDataOutputStream = x; val a5: BackupTransport = x; val a6: BackupQuotaExceededException = x; val a7: BackupRestoreEventLogger = x; val a8: DataMigration = x; val a9: SharedPreferencesMigration = x; val a10: AutoMigration = x; val a11: AutoMigrationSpec = x; val a12: MigrationContainer = x; val a13: requestBackup = x; val a14: dataChanged = x; val a15: onRestoreFile = x; val a16: FLAG_DEVICE_TO_DEVICE_TRANSFER = x; val a17: TRANSPORT_QUOTA_EXCEEDED = x; val a18: Backup = x; val a19: Restore = x; val a20: Migration = x; val a21: android = x; val a22: androidx = x; val a23: backup = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("BackupManager", "null", "BackupAgent", "null", "BackupAgentHelper", "null", "BackupHelper", "null", "BackupDataInput", "null", "BackupDataOutput", "null", "BackupDataInputStream", "null", "BackupDataOutputStream", "null", "FullBackupDataOutput", "null", "BackupTransport", "null", "BackupQuotaExceededException", "null", "BackupManagerMonitor", "null", "BackupRestoreEventLogger", "null", "FileBackupHelper", "null", "SharedPreferencesBackupHelper", "null", "RestoreObserver", "null", "RestoreSet", "null", "DataMigration", "null", "SharedPreferencesMigration", "null", "AutoMigration", "null", "AutoMigrationSpec", "null", "MigrationContainer", "null", "dataChanged", "null", "requestBackup", "null", "requestRestore", "null", "getAvailableRestoreToken", "null", "getCurrentTransport", "null", "selectBackupTransport", "null", "beginRestoreSession", "null", "getAvailableRestoreSets", "null", "restoreAll", "null", "restorePackage", "null", "restorePackages", "null", "restoreSome", "null", "onBackup", "null", "onRestore", "null", "onFullBackup", "null", "onRestoreFile", "null", "onQuotaExceeded", "null", "onRestoreFinished", "null", "restoreStarting", "null", "restoreProgress", "null", "restoreFinished", "null", "addHelper", "null", "readNextHeader", "null", "readEntityData", "null", "writeEntityHeader", "null", "writeEntityData", "null", "null", "getDataSize", "null", "TRANSPORT_OK", "null", "TRANSPORT_ERROR", "null", "TRANSPORT_PACKAGE_REJECTED", "null", "TRANSPORT_NOT_INITIALIZED", "null", "TRANSPORT_QUOTA_EXCEEDED", "null", "FLAG_NON_INCREMENTAL", "null", "FLAG_CLIENT_SIDE_ENCRYPTION_ENABLED", "null", "FLAG_DEVICE_TO_DEVICE_TRANSFER", "null", "FLAG_USER_INITIATED", "null", "ERROR_BACKUP_NOT_ALLOWED", "null", "ERROR_TRANSPORT_ABORTED", "null", "ERROR_PACKAGE_NOT_FOUND", "null", "ERROR_AGENT_FAILURE", "null", "ERROR_TRANSPORT_QUOTA_EXCEEDED", "null", "ERROR_TRANSPORT_PACKAGE_REJECTED", "null", "null", "null", "null", "Migration", "null", "null", "Data", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("BackupManager a0 = null; BackupAgent a1 = null; BackupAgentHelper a2 = null; BackupHelper a3 = null; BackupDataInput a4 = null; BackupDataOutput a5 = null; BackupDataInputStream a6 = null; BackupDataOutputStream a7 = null; FullBackupDataOutput a8 = null; BackupTransport a9 = null; BackupQuotaExceededException a10 = null; BackupManagerMonitor a11 = null; BackupRestoreEventLogger a12 = null; FileBackupHelper a13 = null; SharedPreferencesBackupHelper a14 = null; RestoreObserver a15 = null; RestoreSet a16 = null; DataMigration a17 = null; SharedPreferencesMigration a18 = null; AutoMigration a19 = null; AutoMigrationSpec a20 = null; MigrationContainer a21 = null; dataChanged a22 = null; requestBackup a23 = null; requestRestore a24 = null; getAvailableRestoreToken a25 = null; getCurrentTransport a26 = null; selectBackupTransport a27 = null; beginRestoreSession a28 = null; getAvailableRestoreSets a29 = null; restoreAll a30 = null; restorePackage a31 = null; restorePackages a32 = null; restoreSome a33 = null; onBackup a34 = null; onRestore a35 = null; onFullBackup a36 = null; onRestoreFile a37 = null; onQuotaExceeded a38 = null; onRestoreFinished a39 = null; restoreStarting a40 = null; restoreProgress a41 = null; restoreFinished a42 = null; addHelper a43 = null; readNextHeader a44 = null; readEntityData a45 = null; writeEntityHeader a46 = null; writeEntityData a47 = null; getKey a48 = null; getDataSize a49 = null; TRANSPORT_OK a50 = null; TRANSPORT_ERROR a51 = null; TRANSPORT_PACKAGE_REJECTED a52 = null; TRANSPORT_NOT_INITIALIZED a53 = null; TRANSPORT_QUOTA_EXCEEDED a54 = null; FLAG_NON_INCREMENTAL a55 = null; FLAG_CLIENT_SIDE_ENCRYPTION_ENABLED a56 = null; FLAG_DEVICE_TO_DEVICE_TRANSFER a57 = null; FLAG_USER_INITIATED a58 = null; ERROR_BACKUP_NOT_ALLOWED a59 = null; ERROR_TRANSPORT_ABORTED a60 = null; ERROR_PACKAGE_NOT_FOUND a61 = null; ERROR_AGENT_FAILURE a62 = null; ERROR_TRANSPORT_QUOTA_EXCEEDED a63 = null; ERROR_TRANSPORT_PACKAGE_REJECTED a64 = null; Backup a65 = null; Restore a66 = null; Sync a67 = null; Migration a68 = null; Migrate a69 = null; Data a70 = null; backup a71 = null; restore a72 = null; sync a73 = null; migrate a74 = null; android a75 = null; androidx a76 = null; cloud a77 = null; storage a78 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("BackupManager a0 = null; BackupAgent a1 = null; BackupAgentHelper a2 = null; BackupHelper a3 = null; BackupDataInput a4 = null; BackupDataOutput a5 = null; BackupDataInputStream a6 = null; BackupDataOutputStream a7 = null; FullBackupDataOutput a8 = null; BackupTransport a9 = null; BackupQuotaExceededException a10 = null; BackupManagerMonitor a11 = null; BackupRestoreEventLogger a12 = null; FileBackupHelper a13 = null; SharedPreferencesBackupHelper a14 = null; RestoreObserver a15 = null; RestoreSet a16 = null; DataMigration a17 = null; SharedPreferencesMigration a18 = null; AutoMigration a19 = null; AutoMigrationSpec a20 = null; MigrationContainer a21 = null; dataChanged a22 = null; requestBackup a23 = null; requestRestore a24 = null; getAvailableRestoreToken a25 = null; getCurrentTransport a26 = null; selectBackupTransport a27 = null; beginRestoreSession a28 = null; getAvailableRestoreSets a29 = null; restoreAll a30 = null; restorePackage a31 = null; restorePackages a32 = null; restoreSome a33 = null; onBackup a34 = null; onRestore a35 = null; onFullBackup a36 = null; onRestoreFile a37 = null; onQuotaExceeded a38 = null; onRestoreFinished a39 = null; restoreStarting a40 = null; restoreProgress a41 = null; restoreFinished a42 = null; addHelper a43 = null; readNextHeader a44 = null; readEntityData a45 = null; writeEntityHeader a46 = null; writeEntityData a47 = null; getKey a48 = null; getDataSize a49 = null; TRANSPORT_OK a50 = null; TRANSPORT_ERROR a51 = null; TRANSPORT_PACKAGE_REJECTED a52 = null; TRANSPORT_NOT_INITIALIZED a53 = null; TRANSPORT_QUOTA_EXCEEDED a54 = null; FLAG_NON_INCREMENTAL a55 = null; FLAG_CLIENT_SIDE_ENCRYPTION_ENABLED a56 = null; FLAG_DEVICE_TO_DEVICE_TRANSFER a57 = null; FLAG_USER_INITIATED a58 = null; ERROR_BACKUP_NOT_ALLOWED a59 = null; ERROR_TRANSPORT_ABORTED a60 = null; ERROR_PACKAGE_NOT_FOUND a61 = null; ERROR_AGENT_FAILURE a62 = null; ERROR_TRANSPORT_QUOTA_EXCEEDED a63 = null; ERROR_TRANSPORT_PACKAGE_REJECTED a64 = null; Backup a65 = null; Restore a66 = null; Sync a67 = null; Migration a68 = null; Migrate a69 = null; Data a70 = null; backup a71 = null; restore a72 = null; sync a73 = null; migrate a74 = null; android a75 = null; androidx a76 = null; cloud a77 = null; storage a78 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("BackupManager", "null", "BackupAgent", "null", "RestoreObserver", "null", "BackupDataInputStream", "null", "BackupDataOutputStream", "null", "BackupTransport", "null", "BackupQuotaExceededException", "null", "BackupRestoreEventLogger", "null", "DataMigration", "null", "SharedPreferencesMigration", "null", "AutoMigration", "null", "AutoMigrationSpec", "null", "MigrationContainer", "null", "requestBackup", "null", "dataChanged", "null", "onRestoreFile", "null", "FLAG_DEVICE_TO_DEVICE_TRANSFER", "null", "TRANSPORT_QUOTA_EXCEEDED", "null", "null", "null", "Migration", "null", "null", "null", "null", "boolean", "true"),
            keywords("BackupManager a0 = null; BackupAgent a1 = null; RestoreObserver a2 = null; BackupDataInputStream a3 = null; BackupDataOutputStream a4 = null; BackupTransport a5 = null; BackupQuotaExceededException a6 = null; BackupRestoreEventLogger a7 = null; DataMigration a8 = null; SharedPreferencesMigration a9 = null; AutoMigration a10 = null; AutoMigrationSpec a11 = null; MigrationContainer a12 = null; requestBackup a13 = null; dataChanged a14 = null; onRestoreFile a15 = null; FLAG_DEVICE_TO_DEVICE_TRANSFER a16 = null; TRANSPORT_QUOTA_EXCEEDED a17 = null; Backup a18 = null; Restore a19 = null; Migration a20 = null; android a21 = null; androidx a22 = null; backup a23 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("BackupManager a0 = null; BackupAgent a1 = null; RestoreObserver a2 = null; BackupDataInputStream a3 = null; BackupDataOutputStream a4 = null; BackupTransport a5 = null; BackupQuotaExceededException a6 = null; BackupRestoreEventLogger a7 = null; DataMigration a8 = null; SharedPreferencesMigration a9 = null; AutoMigration a10 = null; AutoMigrationSpec a11 = null; MigrationContainer a12 = null; requestBackup a13 = null; dataChanged a14 = null; onRestoreFile a15 = null; FLAG_DEVICE_TO_DEVICE_TRANSFER a16 = null; TRANSPORT_QUOTA_EXCEEDED a17 = null; Backup a18 = null; Restore a19 = null; Migration a20 = null; android a21 = null; androidx a22 = null; backup a23 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("var", "NSUbiquitousKeyValueStore", "var", "CKContainer", "var", "CKDatabase", "var", "CKRecord", "var", "CKQuery", "var", "CKSubscription", "var", "CKRecordZone", "var", "CKRecordID", "var", "CKReference", "var", "CKAsset", "var", "CKSyncEngine", "var", "CKFetchRecordsOperation", "var", "CKModifyRecordsOperation", "var", "CKFetchRecordZoneChangesOperation", "var", "CKModifyRecordZonesOperation", "var", "CKFetchSubscriptionsOperation", "var", "CKModifySubscriptionsOperation", "var", "CKQueryOperation", "var", "CKRecordZoneSubscription", "var", "CKDatabaseSubscription", "var", "CKQuerySubscription", "var", "CKShare", "var", "CKParticipant", "var", "CKUserIdentity", "var", "CKNotification", "var", "CKQueryNotification", "var", "CKRecordZoneNotification", "var", "CKDatabaseNotification", "var", "CKError", "var", "CKOperation", "var", "NSMetadataQuery", "var", "NSMetadataItem", "var", "FileManager", "var", "ubiquityIdentityToken", "var", "urlForUbiquityContainerIdentifier", "var", "setUbiquitous", "var", "isUbiquitousItem", "var", "startDownloadingUbiquitousItem", "var", "evictUbiquitousItem", "var", "isExcludedFromBackupKey", "var", "privateCloudDatabase", "var", "publicCloudDatabase", "var", "sharedCloudDatabase", "var", "accountStatus", "var", "fetchUserRecordID", "var", "recordType", "var", "recordID", "var", "subscriptionID", "var", "desiredKeys", "var", "resultsLimit", "var", "NSUbiquitousKeyValueStoreDidChangeExternallyNotification", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: NSUbiquitousKeyValueStore = x; var a1: CKContainer = x; var a2: CKDatabase = x; var a3: CKRecord = x; var a4: CKQuery = x; var a5: CKSubscription = x; var a6: CKRecordZone = x; var a7: CKRecordID = x; var a8: CKReference = x; var a9: CKAsset = x; var a10: CKSyncEngine = x; var a11: CKFetchRecordsOperation = x; var a12: CKModifyRecordsOperation = x; var a13: CKFetchRecordZoneChangesOperation = x; var a14: CKModifyRecordZonesOperation = x; var a15: CKFetchSubscriptionsOperation = x; var a16: CKModifySubscriptionsOperation = x; var a17: CKQueryOperation = x; var a18: CKRecordZoneSubscription = x; var a19: CKDatabaseSubscription = x; var a20: CKQuerySubscription = x; var a21: CKShare = x; var a22: CKParticipant = x; var a23: CKUserIdentity = x; var a24: CKNotification = x; var a25: CKQueryNotification = x; var a26: CKRecordZoneNotification = x; var a27: CKDatabaseNotification = x; var a28: CKError = x; var a29: CKOperation = x; var a30: NSMetadataQuery = x; var a31: NSMetadataItem = x; var a32: FileManager = x; var a33: ubiquityIdentityToken = x; var a34: urlForUbiquityContainerIdentifier = x; var a35: setUbiquitous = x; var a36: isUbiquitousItem = x; var a37: startDownloadingUbiquitousItem = x; var a38: evictUbiquitousItem = x; var a39: isExcludedFromBackupKey = x; var a40: privateCloudDatabase = x; var a41: publicCloudDatabase = x; var a42: sharedCloudDatabase = x; var a43: accountStatus = x; var a44: fetchUserRecordID = x; var a45: recordType = x; var a46: recordID = x; var a47: subscriptionID = x; var a48: desiredKeys = x; var a49: resultsLimit = x; var a50: NSUbiquitousKeyValueStoreDidChangeExternallyNotification = x; var a51: Backup = x; var a52: Restore = x; var a53: Sync = x; var a54: Migration = x; var a55: Cloud = x; var a56: synchronize = x; var a57: backup = x; var a58: restore = x; var a59: sync = x; var a60: cloudkit = x; var a61: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: NSUbiquitousKeyValueStore = x; var a1: CKContainer = x; var a2: CKDatabase = x; var a3: CKRecord = x; var a4: CKQuery = x; var a5: CKSubscription = x; var a6: CKRecordZone = x; var a7: CKRecordID = x; var a8: CKReference = x; var a9: CKAsset = x; var a10: CKSyncEngine = x; var a11: CKFetchRecordsOperation = x; var a12: CKModifyRecordsOperation = x; var a13: CKFetchRecordZoneChangesOperation = x; var a14: CKModifyRecordZonesOperation = x; var a15: CKFetchSubscriptionsOperation = x; var a16: CKModifySubscriptionsOperation = x; var a17: CKQueryOperation = x; var a18: CKRecordZoneSubscription = x; var a19: CKDatabaseSubscription = x; var a20: CKQuerySubscription = x; var a21: CKShare = x; var a22: CKParticipant = x; var a23: CKUserIdentity = x; var a24: CKNotification = x; var a25: CKQueryNotification = x; var a26: CKRecordZoneNotification = x; var a27: CKDatabaseNotification = x; var a28: CKError = x; var a29: CKOperation = x; var a30: NSMetadataQuery = x; var a31: NSMetadataItem = x; var a32: FileManager = x; var a33: ubiquityIdentityToken = x; var a34: urlForUbiquityContainerIdentifier = x; var a35: setUbiquitous = x; var a36: isUbiquitousItem = x; var a37: startDownloadingUbiquitousItem = x; var a38: evictUbiquitousItem = x; var a39: isExcludedFromBackupKey = x; var a40: privateCloudDatabase = x; var a41: publicCloudDatabase = x; var a42: sharedCloudDatabase = x; var a43: accountStatus = x; var a44: fetchUserRecordID = x; var a45: recordType = x; var a46: recordID = x; var a47: subscriptionID = x; var a48: desiredKeys = x; var a49: resultsLimit = x; var a50: NSUbiquitousKeyValueStoreDidChangeExternallyNotification = x; var a51: Backup = x; var a52: Restore = x; var a53: Sync = x; var a54: Migration = x; var a55: Cloud = x; var a56: synchronize = x; var a57: backup = x; var a58: restore = x; var a59: sync = x; var a60: cloudkit = x; var a61: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "NSUbiquitousKeyValueStore", "var", "CKContainer", "var", "CKSyncEngine", "var", "CKRecordZoneSubscription", "var", "CKDatabaseSubscription", "var", "CKShare", "var", "CKParticipant", "var", "NSMetadataQuery", "var", "ubiquityIdentityToken", "var", "privateCloudDatabase", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: NSUbiquitousKeyValueStore = x; var a1: CKContainer = x; var a2: CKSyncEngine = x; var a3: CKRecordZoneSubscription = x; var a4: CKDatabaseSubscription = x; var a5: CKShare = x; var a6: CKParticipant = x; var a7: NSMetadataQuery = x; var a8: ubiquityIdentityToken = x; var a9: privateCloudDatabase = x; var a10: Backup = x; var a11: Restore = x; var a12: Cloud = x; var a13: cloudkit = x; var a14: foundation = x; var a15: backup = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: NSUbiquitousKeyValueStore = x; var a1: CKContainer = x; var a2: CKSyncEngine = x; var a3: CKRecordZoneSubscription = x; var a4: CKDatabaseSubscription = x; var a5: CKShare = x; var a6: CKParticipant = x; var a7: NSMetadataQuery = x; var a8: ubiquityIdentityToken = x; var a9: privateCloudDatabase = x; var a10: Backup = x; var a11: Restore = x; var a12: Cloud = x; var a13: cloudkit = x; var a14: foundation = x; var a15: backup = x; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun backup367JsScalaGroovyObjc() {
        // v0.1.367 backup audit: JS StorageManager dyes as before and persist stays plain, Scala BackupTransport, Groovy BackupTransport, ObjC defaultStore and ubiquityIdentityToken.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "StorageManager", "const", "StorageEstimate", "const", "const", "const", "const", "FileSystemHandle", "const", "FileSystemFileHandle", "const", "FileSystemDirectoryHandle", "const", "showSaveFilePicker", "const", "showOpenFilePicker", "const", "showDirectoryPicker", "const", "createWritable", "const", "getFileHandle", "const", "getDirectoryHandle", "const", "indexedDB", "const", "IDBFactory", "const", "IDBDatabase", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = StorageManager; const a1 = StorageEstimate; const a2 = persist; const a3 = persisted; const a4 = estimate; const a5 = FileSystemHandle; const a6 = FileSystemFileHandle; const a7 = FileSystemDirectoryHandle; const a8 = showSaveFilePicker; const a9 = showOpenFilePicker; const a10 = showDirectoryPicker; const a11 = createWritable; const a12 = getFileHandle; const a13 = getDirectoryHandle; const a14 = indexedDB; const a15 = IDBFactory; const a16 = IDBDatabase; const a17 = BackupManager; const a18 = NSUbiquitousKeyValueStore; const a19 = CKContainer; const a20 = Backup; const a21 = Restore; const a22 = Sync; const a23 = backup; const a24 = restore; const a25 = sync; const a26 = migrate; const a27 = window; const a28 = navigator; const a29 = storage; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = StorageManager; const a1 = StorageEstimate; const a2 = persist; const a3 = persisted; const a4 = estimate; const a5 = FileSystemHandle; const a6 = FileSystemFileHandle; const a7 = FileSystemDirectoryHandle; const a8 = showSaveFilePicker; const a9 = showOpenFilePicker; const a10 = showDirectoryPicker; const a11 = createWritable; const a12 = getFileHandle; const a13 = getDirectoryHandle; const a14 = indexedDB; const a15 = IDBFactory; const a16 = IDBDatabase; const a17 = BackupManager; const a18 = NSUbiquitousKeyValueStore; const a19 = CKContainer; const a20 = Backup; const a21 = Restore; const a22 = Sync; const a23 = backup; const a24 = restore; const a25 = sync; const a26 = migrate; const a27 = window; const a28 = navigator; const a29 = storage; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "StorageManager", "const", "StorageEstimate", "const", "const", "const", "FileSystemFileHandle", "const", "showSaveFilePicker", "const", "indexedDB", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = StorageManager; const a1 = StorageEstimate; const a2 = persist; const a3 = persisted; const a4 = FileSystemFileHandle; const a5 = showSaveFilePicker; const a6 = indexedDB; const a7 = Backup; const a8 = Restore; const a9 = Sync; const a10 = window; const a11 = navigator; const a12 = storage; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = StorageManager; const a1 = StorageEstimate; const a2 = persist; const a3 = persisted; const a4 = FileSystemFileHandle; const a5 = showSaveFilePicker; const a6 = indexedDB; const a7 = Backup; const a8 = Restore; const a9 = Sync; const a10 = window; const a11 = navigator; const a12 = storage; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "StorageManager", "let", "StorageEstimate", "let", "let", "let", "let", "FileSystemHandle", "let", "FileSystemFileHandle", "let", "FileSystemDirectoryHandle", "let", "showSaveFilePicker", "let", "showOpenFilePicker", "let", "showDirectoryPicker", "let", "createWritable", "let", "getFileHandle", "let", "getDirectoryHandle", "let", "indexedDB", "let", "IDBFactory", "let", "IDBDatabase", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: StorageManager = x; let a1: StorageEstimate = x; let a2: persist = x; let a3: persisted = x; let a4: estimate = x; let a5: FileSystemHandle = x; let a6: FileSystemFileHandle = x; let a7: FileSystemDirectoryHandle = x; let a8: showSaveFilePicker = x; let a9: showOpenFilePicker = x; let a10: showDirectoryPicker = x; let a11: createWritable = x; let a12: getFileHandle = x; let a13: getDirectoryHandle = x; let a14: indexedDB = x; let a15: IDBFactory = x; let a16: IDBDatabase = x; let a17: BackupManager = x; let a18: NSUbiquitousKeyValueStore = x; let a19: CKContainer = x; let a20: Backup = x; let a21: Restore = x; let a22: Sync = x; let a23: backup = x; let a24: restore = x; let a25: sync = x; let a26: migrate = x; let a27: window = x; let a28: navigator = x; let a29: storage = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: StorageManager = x; let a1: StorageEstimate = x; let a2: persist = x; let a3: persisted = x; let a4: estimate = x; let a5: FileSystemHandle = x; let a6: FileSystemFileHandle = x; let a7: FileSystemDirectoryHandle = x; let a8: showSaveFilePicker = x; let a9: showOpenFilePicker = x; let a10: showDirectoryPicker = x; let a11: createWritable = x; let a12: getFileHandle = x; let a13: getDirectoryHandle = x; let a14: indexedDB = x; let a15: IDBFactory = x; let a16: IDBDatabase = x; let a17: BackupManager = x; let a18: NSUbiquitousKeyValueStore = x; let a19: CKContainer = x; let a20: Backup = x; let a21: Restore = x; let a22: Sync = x; let a23: backup = x; let a24: restore = x; let a25: sync = x; let a26: migrate = x; let a27: window = x; let a28: navigator = x; let a29: storage = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "StorageManager", "let", "StorageEstimate", "let", "let", "let", "FileSystemFileHandle", "let", "showSaveFilePicker", "let", "indexedDB", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: StorageManager = x; let a1: StorageEstimate = x; let a2: persist = x; let a3: persisted = x; let a4: FileSystemFileHandle = x; let a5: showSaveFilePicker = x; let a6: indexedDB = x; let a7: Backup = x; let a8: Restore = x; let a9: Sync = x; let a10: window = x; let a11: navigator = x; let a12: storage = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: StorageManager = x; let a1: StorageEstimate = x; let a2: persist = x; let a3: persisted = x; let a4: FileSystemFileHandle = x; let a5: showSaveFilePicker = x; let a6: indexedDB = x; let a7: Backup = x; let a8: Restore = x; let a9: Sync = x; let a10: window = x; let a11: navigator = x; let a12: storage = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("val", "BackupManager", "null", "val", "BackupAgent", "null", "val", "BackupAgentHelper", "null", "val", "BackupHelper", "null", "val", "BackupDataInput", "null", "val", "BackupDataOutput", "null", "val", "BackupDataInputStream", "null", "val", "BackupDataOutputStream", "null", "val", "FullBackupDataOutput", "null", "val", "BackupTransport", "null", "val", "BackupQuotaExceededException", "null", "val", "BackupManagerMonitor", "null", "val", "BackupRestoreEventLogger", "null", "val", "FileBackupHelper", "null", "val", "SharedPreferencesBackupHelper", "null", "val", "RestoreObserver", "null", "val", "RestoreSet", "null", "val", "DataMigration", "null", "val", "SharedPreferencesMigration", "null", "val", "AutoMigration", "null", "val", "AutoMigrationSpec", "null", "val", "MigrationContainer", "null", "val", "dataChanged", "null", "val", "requestBackup", "null", "val", "requestRestore", "null", "val", "getAvailableRestoreToken", "null", "val", "getCurrentTransport", "null", "val", "selectBackupTransport", "null", "val", "beginRestoreSession", "null", "val", "getAvailableRestoreSets", "null", "val", "restoreAll", "null", "val", "restorePackage", "null", "val", "restorePackages", "null", "val", "restoreSome", "null", "val", "onBackup", "null", "val", "onRestore", "null", "val", "onFullBackup", "null", "val", "onRestoreFile", "null", "val", "onQuotaExceeded", "null", "val", "onRestoreFinished", "null", "val", "restoreStarting", "null", "val", "restoreProgress", "null", "val", "restoreFinished", "null", "val", "addHelper", "null", "val", "readNextHeader", "null", "val", "readEntityData", "null", "val", "writeEntityHeader", "null", "val", "writeEntityData", "null", "val", "null", "val", "getDataSize", "null", "val", "TRANSPORT_OK", "null", "val", "TRANSPORT_ERROR", "null", "val", "TRANSPORT_PACKAGE_REJECTED", "null", "val", "TRANSPORT_NOT_INITIALIZED", "null", "val", "TRANSPORT_QUOTA_EXCEEDED", "null", "val", "FLAG_NON_INCREMENTAL", "null", "val", "FLAG_CLIENT_SIDE_ENCRYPTION_ENABLED", "null", "val", "FLAG_DEVICE_TO_DEVICE_TRANSFER", "null", "val", "FLAG_USER_INITIATED", "null", "val", "ERROR_BACKUP_NOT_ALLOWED", "null", "val", "ERROR_TRANSPORT_ABORTED", "null", "val", "ERROR_PACKAGE_NOT_FOUND", "null", "val", "ERROR_AGENT_FAILURE", "null", "val", "ERROR_TRANSPORT_QUOTA_EXCEEDED", "null", "val", "ERROR_TRANSPORT_PACKAGE_REJECTED", "null", "val", "null", "val", "null", "val", "null", "val", "Migration", "null", "val", "null", "val", "Data", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: BackupManager = null; val a1: BackupAgent = null; val a2: BackupAgentHelper = null; val a3: BackupHelper = null; val a4: BackupDataInput = null; val a5: BackupDataOutput = null; val a6: BackupDataInputStream = null; val a7: BackupDataOutputStream = null; val a8: FullBackupDataOutput = null; val a9: BackupTransport = null; val a10: BackupQuotaExceededException = null; val a11: BackupManagerMonitor = null; val a12: BackupRestoreEventLogger = null; val a13: FileBackupHelper = null; val a14: SharedPreferencesBackupHelper = null; val a15: RestoreObserver = null; val a16: RestoreSet = null; val a17: DataMigration = null; val a18: SharedPreferencesMigration = null; val a19: AutoMigration = null; val a20: AutoMigrationSpec = null; val a21: MigrationContainer = null; val a22: dataChanged = null; val a23: requestBackup = null; val a24: requestRestore = null; val a25: getAvailableRestoreToken = null; val a26: getCurrentTransport = null; val a27: selectBackupTransport = null; val a28: beginRestoreSession = null; val a29: getAvailableRestoreSets = null; val a30: restoreAll = null; val a31: restorePackage = null; val a32: restorePackages = null; val a33: restoreSome = null; val a34: onBackup = null; val a35: onRestore = null; val a36: onFullBackup = null; val a37: onRestoreFile = null; val a38: onQuotaExceeded = null; val a39: onRestoreFinished = null; val a40: restoreStarting = null; val a41: restoreProgress = null; val a42: restoreFinished = null; val a43: addHelper = null; val a44: readNextHeader = null; val a45: readEntityData = null; val a46: writeEntityHeader = null; val a47: writeEntityData = null; val a48: getKey = null; val a49: getDataSize = null; val a50: TRANSPORT_OK = null; val a51: TRANSPORT_ERROR = null; val a52: TRANSPORT_PACKAGE_REJECTED = null; val a53: TRANSPORT_NOT_INITIALIZED = null; val a54: TRANSPORT_QUOTA_EXCEEDED = null; val a55: FLAG_NON_INCREMENTAL = null; val a56: FLAG_CLIENT_SIDE_ENCRYPTION_ENABLED = null; val a57: FLAG_DEVICE_TO_DEVICE_TRANSFER = null; val a58: FLAG_USER_INITIATED = null; val a59: ERROR_BACKUP_NOT_ALLOWED = null; val a60: ERROR_TRANSPORT_ABORTED = null; val a61: ERROR_PACKAGE_NOT_FOUND = null; val a62: ERROR_AGENT_FAILURE = null; val a63: ERROR_TRANSPORT_QUOTA_EXCEEDED = null; val a64: ERROR_TRANSPORT_PACKAGE_REJECTED = null; val a65: Backup = null; val a66: Restore = null; val a67: Sync = null; val a68: Migration = null; val a69: Migrate = null; val a70: Data = null; val a71: backup = null; val a72: restore = null; val a73: sync = null; val a74: migrate = null; val a75: android = null; val a76: androidx = null; val a77: cloud = null; val a78: storage = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BackupManager = null; val a1: BackupAgent = null; val a2: BackupAgentHelper = null; val a3: BackupHelper = null; val a4: BackupDataInput = null; val a5: BackupDataOutput = null; val a6: BackupDataInputStream = null; val a7: BackupDataOutputStream = null; val a8: FullBackupDataOutput = null; val a9: BackupTransport = null; val a10: BackupQuotaExceededException = null; val a11: BackupManagerMonitor = null; val a12: BackupRestoreEventLogger = null; val a13: FileBackupHelper = null; val a14: SharedPreferencesBackupHelper = null; val a15: RestoreObserver = null; val a16: RestoreSet = null; val a17: DataMigration = null; val a18: SharedPreferencesMigration = null; val a19: AutoMigration = null; val a20: AutoMigrationSpec = null; val a21: MigrationContainer = null; val a22: dataChanged = null; val a23: requestBackup = null; val a24: requestRestore = null; val a25: getAvailableRestoreToken = null; val a26: getCurrentTransport = null; val a27: selectBackupTransport = null; val a28: beginRestoreSession = null; val a29: getAvailableRestoreSets = null; val a30: restoreAll = null; val a31: restorePackage = null; val a32: restorePackages = null; val a33: restoreSome = null; val a34: onBackup = null; val a35: onRestore = null; val a36: onFullBackup = null; val a37: onRestoreFile = null; val a38: onQuotaExceeded = null; val a39: onRestoreFinished = null; val a40: restoreStarting = null; val a41: restoreProgress = null; val a42: restoreFinished = null; val a43: addHelper = null; val a44: readNextHeader = null; val a45: readEntityData = null; val a46: writeEntityHeader = null; val a47: writeEntityData = null; val a48: getKey = null; val a49: getDataSize = null; val a50: TRANSPORT_OK = null; val a51: TRANSPORT_ERROR = null; val a52: TRANSPORT_PACKAGE_REJECTED = null; val a53: TRANSPORT_NOT_INITIALIZED = null; val a54: TRANSPORT_QUOTA_EXCEEDED = null; val a55: FLAG_NON_INCREMENTAL = null; val a56: FLAG_CLIENT_SIDE_ENCRYPTION_ENABLED = null; val a57: FLAG_DEVICE_TO_DEVICE_TRANSFER = null; val a58: FLAG_USER_INITIATED = null; val a59: ERROR_BACKUP_NOT_ALLOWED = null; val a60: ERROR_TRANSPORT_ABORTED = null; val a61: ERROR_PACKAGE_NOT_FOUND = null; val a62: ERROR_AGENT_FAILURE = null; val a63: ERROR_TRANSPORT_QUOTA_EXCEEDED = null; val a64: ERROR_TRANSPORT_PACKAGE_REJECTED = null; val a65: Backup = null; val a66: Restore = null; val a67: Sync = null; val a68: Migration = null; val a69: Migrate = null; val a70: Data = null; val a71: backup = null; val a72: restore = null; val a73: sync = null; val a74: migrate = null; val a75: android = null; val a76: androidx = null; val a77: cloud = null; val a78: storage = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "BackupManager", "null", "val", "BackupAgent", "null", "val", "RestoreObserver", "null", "val", "BackupDataInputStream", "null", "val", "BackupDataOutputStream", "null", "val", "BackupTransport", "null", "val", "BackupQuotaExceededException", "null", "val", "BackupRestoreEventLogger", "null", "val", "DataMigration", "null", "val", "SharedPreferencesMigration", "null", "val", "AutoMigration", "null", "val", "AutoMigrationSpec", "null", "val", "MigrationContainer", "null", "val", "requestBackup", "null", "val", "dataChanged", "null", "val", "onRestoreFile", "null", "val", "FLAG_DEVICE_TO_DEVICE_TRANSFER", "null", "val", "TRANSPORT_QUOTA_EXCEEDED", "null", "val", "null", "val", "null", "val", "Migration", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: BackupManager = null; val a1: BackupAgent = null; val a2: RestoreObserver = null; val a3: BackupDataInputStream = null; val a4: BackupDataOutputStream = null; val a5: BackupTransport = null; val a6: BackupQuotaExceededException = null; val a7: BackupRestoreEventLogger = null; val a8: DataMigration = null; val a9: SharedPreferencesMigration = null; val a10: AutoMigration = null; val a11: AutoMigrationSpec = null; val a12: MigrationContainer = null; val a13: requestBackup = null; val a14: dataChanged = null; val a15: onRestoreFile = null; val a16: FLAG_DEVICE_TO_DEVICE_TRANSFER = null; val a17: TRANSPORT_QUOTA_EXCEEDED = null; val a18: Backup = null; val a19: Restore = null; val a20: Migration = null; val a21: android = null; val a22: androidx = null; val a23: backup = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BackupManager = null; val a1: BackupAgent = null; val a2: RestoreObserver = null; val a3: BackupDataInputStream = null; val a4: BackupDataOutputStream = null; val a5: BackupTransport = null; val a6: BackupQuotaExceededException = null; val a7: BackupRestoreEventLogger = null; val a8: DataMigration = null; val a9: SharedPreferencesMigration = null; val a10: AutoMigration = null; val a11: AutoMigrationSpec = null; val a12: MigrationContainer = null; val a13: requestBackup = null; val a14: dataChanged = null; val a15: onRestoreFile = null; val a16: FLAG_DEVICE_TO_DEVICE_TRANSFER = null; val a17: TRANSPORT_QUOTA_EXCEEDED = null; val a18: Backup = null; val a19: Restore = null; val a20: Migration = null; val a21: android = null; val a22: androidx = null; val a23: backup = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("BackupManager", "null", "BackupAgent", "null", "BackupAgentHelper", "null", "BackupHelper", "null", "BackupDataInput", "null", "BackupDataOutput", "null", "BackupDataInputStream", "null", "BackupDataOutputStream", "null", "FullBackupDataOutput", "null", "BackupTransport", "null", "BackupQuotaExceededException", "null", "BackupManagerMonitor", "null", "BackupRestoreEventLogger", "null", "FileBackupHelper", "null", "SharedPreferencesBackupHelper", "null", "RestoreObserver", "null", "RestoreSet", "null", "DataMigration", "null", "SharedPreferencesMigration", "null", "AutoMigration", "null", "AutoMigrationSpec", "null", "MigrationContainer", "null", "dataChanged", "null", "requestBackup", "null", "requestRestore", "null", "getAvailableRestoreToken", "null", "getCurrentTransport", "null", "selectBackupTransport", "null", "beginRestoreSession", "null", "getAvailableRestoreSets", "null", "restoreAll", "null", "restorePackage", "null", "restorePackages", "null", "restoreSome", "null", "onBackup", "null", "onRestore", "null", "onFullBackup", "null", "onRestoreFile", "null", "onQuotaExceeded", "null", "onRestoreFinished", "null", "restoreStarting", "null", "restoreProgress", "null", "restoreFinished", "null", "addHelper", "null", "readNextHeader", "null", "readEntityData", "null", "writeEntityHeader", "null", "writeEntityData", "null", "null", "getDataSize", "null", "TRANSPORT_OK", "null", "TRANSPORT_ERROR", "null", "TRANSPORT_PACKAGE_REJECTED", "null", "TRANSPORT_NOT_INITIALIZED", "null", "TRANSPORT_QUOTA_EXCEEDED", "null", "FLAG_NON_INCREMENTAL", "null", "FLAG_CLIENT_SIDE_ENCRYPTION_ENABLED", "null", "FLAG_DEVICE_TO_DEVICE_TRANSFER", "null", "FLAG_USER_INITIATED", "null", "ERROR_BACKUP_NOT_ALLOWED", "null", "ERROR_TRANSPORT_ABORTED", "null", "ERROR_PACKAGE_NOT_FOUND", "null", "ERROR_AGENT_FAILURE", "null", "ERROR_TRANSPORT_QUOTA_EXCEEDED", "null", "ERROR_TRANSPORT_PACKAGE_REJECTED", "null", "null", "null", "null", "Migration", "null", "null", "Data", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("BackupManager a0 = null; BackupAgent a1 = null; BackupAgentHelper a2 = null; BackupHelper a3 = null; BackupDataInput a4 = null; BackupDataOutput a5 = null; BackupDataInputStream a6 = null; BackupDataOutputStream a7 = null; FullBackupDataOutput a8 = null; BackupTransport a9 = null; BackupQuotaExceededException a10 = null; BackupManagerMonitor a11 = null; BackupRestoreEventLogger a12 = null; FileBackupHelper a13 = null; SharedPreferencesBackupHelper a14 = null; RestoreObserver a15 = null; RestoreSet a16 = null; DataMigration a17 = null; SharedPreferencesMigration a18 = null; AutoMigration a19 = null; AutoMigrationSpec a20 = null; MigrationContainer a21 = null; dataChanged a22 = null; requestBackup a23 = null; requestRestore a24 = null; getAvailableRestoreToken a25 = null; getCurrentTransport a26 = null; selectBackupTransport a27 = null; beginRestoreSession a28 = null; getAvailableRestoreSets a29 = null; restoreAll a30 = null; restorePackage a31 = null; restorePackages a32 = null; restoreSome a33 = null; onBackup a34 = null; onRestore a35 = null; onFullBackup a36 = null; onRestoreFile a37 = null; onQuotaExceeded a38 = null; onRestoreFinished a39 = null; restoreStarting a40 = null; restoreProgress a41 = null; restoreFinished a42 = null; addHelper a43 = null; readNextHeader a44 = null; readEntityData a45 = null; writeEntityHeader a46 = null; writeEntityData a47 = null; getKey a48 = null; getDataSize a49 = null; TRANSPORT_OK a50 = null; TRANSPORT_ERROR a51 = null; TRANSPORT_PACKAGE_REJECTED a52 = null; TRANSPORT_NOT_INITIALIZED a53 = null; TRANSPORT_QUOTA_EXCEEDED a54 = null; FLAG_NON_INCREMENTAL a55 = null; FLAG_CLIENT_SIDE_ENCRYPTION_ENABLED a56 = null; FLAG_DEVICE_TO_DEVICE_TRANSFER a57 = null; FLAG_USER_INITIATED a58 = null; ERROR_BACKUP_NOT_ALLOWED a59 = null; ERROR_TRANSPORT_ABORTED a60 = null; ERROR_PACKAGE_NOT_FOUND a61 = null; ERROR_AGENT_FAILURE a62 = null; ERROR_TRANSPORT_QUOTA_EXCEEDED a63 = null; ERROR_TRANSPORT_PACKAGE_REJECTED a64 = null; Backup a65 = null; Restore a66 = null; Sync a67 = null; Migration a68 = null; Migrate a69 = null; Data a70 = null; backup a71 = null; restore a72 = null; sync a73 = null; migrate a74 = null; android a75 = null; androidx a76 = null; cloud a77 = null; storage a78 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("BackupManager a0 = null; BackupAgent a1 = null; BackupAgentHelper a2 = null; BackupHelper a3 = null; BackupDataInput a4 = null; BackupDataOutput a5 = null; BackupDataInputStream a6 = null; BackupDataOutputStream a7 = null; FullBackupDataOutput a8 = null; BackupTransport a9 = null; BackupQuotaExceededException a10 = null; BackupManagerMonitor a11 = null; BackupRestoreEventLogger a12 = null; FileBackupHelper a13 = null; SharedPreferencesBackupHelper a14 = null; RestoreObserver a15 = null; RestoreSet a16 = null; DataMigration a17 = null; SharedPreferencesMigration a18 = null; AutoMigration a19 = null; AutoMigrationSpec a20 = null; MigrationContainer a21 = null; dataChanged a22 = null; requestBackup a23 = null; requestRestore a24 = null; getAvailableRestoreToken a25 = null; getCurrentTransport a26 = null; selectBackupTransport a27 = null; beginRestoreSession a28 = null; getAvailableRestoreSets a29 = null; restoreAll a30 = null; restorePackage a31 = null; restorePackages a32 = null; restoreSome a33 = null; onBackup a34 = null; onRestore a35 = null; onFullBackup a36 = null; onRestoreFile a37 = null; onQuotaExceeded a38 = null; onRestoreFinished a39 = null; restoreStarting a40 = null; restoreProgress a41 = null; restoreFinished a42 = null; addHelper a43 = null; readNextHeader a44 = null; readEntityData a45 = null; writeEntityHeader a46 = null; writeEntityData a47 = null; getKey a48 = null; getDataSize a49 = null; TRANSPORT_OK a50 = null; TRANSPORT_ERROR a51 = null; TRANSPORT_PACKAGE_REJECTED a52 = null; TRANSPORT_NOT_INITIALIZED a53 = null; TRANSPORT_QUOTA_EXCEEDED a54 = null; FLAG_NON_INCREMENTAL a55 = null; FLAG_CLIENT_SIDE_ENCRYPTION_ENABLED a56 = null; FLAG_DEVICE_TO_DEVICE_TRANSFER a57 = null; FLAG_USER_INITIATED a58 = null; ERROR_BACKUP_NOT_ALLOWED a59 = null; ERROR_TRANSPORT_ABORTED a60 = null; ERROR_PACKAGE_NOT_FOUND a61 = null; ERROR_AGENT_FAILURE a62 = null; ERROR_TRANSPORT_QUOTA_EXCEEDED a63 = null; ERROR_TRANSPORT_PACKAGE_REJECTED a64 = null; Backup a65 = null; Restore a66 = null; Sync a67 = null; Migration a68 = null; Migrate a69 = null; Data a70 = null; backup a71 = null; restore a72 = null; sync a73 = null; migrate a74 = null; android a75 = null; androidx a76 = null; cloud a77 = null; storage a78 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("BackupManager", "null", "BackupAgent", "null", "RestoreObserver", "null", "BackupDataInputStream", "null", "BackupDataOutputStream", "null", "BackupTransport", "null", "BackupQuotaExceededException", "null", "BackupRestoreEventLogger", "null", "DataMigration", "null", "SharedPreferencesMigration", "null", "AutoMigration", "null", "AutoMigrationSpec", "null", "MigrationContainer", "null", "requestBackup", "null", "dataChanged", "null", "onRestoreFile", "null", "FLAG_DEVICE_TO_DEVICE_TRANSFER", "null", "TRANSPORT_QUOTA_EXCEEDED", "null", "null", "null", "Migration", "null", "null", "null", "null", "def", "true"),
            keywords("BackupManager a0 = null; BackupAgent a1 = null; RestoreObserver a2 = null; BackupDataInputStream a3 = null; BackupDataOutputStream a4 = null; BackupTransport a5 = null; BackupQuotaExceededException a6 = null; BackupRestoreEventLogger a7 = null; DataMigration a8 = null; SharedPreferencesMigration a9 = null; AutoMigration a10 = null; AutoMigrationSpec a11 = null; MigrationContainer a12 = null; requestBackup a13 = null; dataChanged a14 = null; onRestoreFile a15 = null; FLAG_DEVICE_TO_DEVICE_TRANSFER a16 = null; TRANSPORT_QUOTA_EXCEEDED a17 = null; Backup a18 = null; Restore a19 = null; Migration a20 = null; android a21 = null; androidx a22 = null; backup a23 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("BackupManager a0 = null; BackupAgent a1 = null; RestoreObserver a2 = null; BackupDataInputStream a3 = null; BackupDataOutputStream a4 = null; BackupTransport a5 = null; BackupQuotaExceededException a6 = null; BackupRestoreEventLogger a7 = null; DataMigration a8 = null; SharedPreferencesMigration a9 = null; AutoMigration a10 = null; AutoMigrationSpec a11 = null; MigrationContainer a12 = null; requestBackup a13 = null; dataChanged a14 = null; onRestoreFile a15 = null; FLAG_DEVICE_TO_DEVICE_TRANSFER a16 = null; TRANSPORT_QUOTA_EXCEEDED a17 = null; Backup a18 = null; Restore a19 = null; Migration a20 = null; android a21 = null; androidx a22 = null; backup a23 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("NSUbiquitousKeyValueStore", "nil", "NSFileManager", "nil", "CKContainer", "nil", "CKDatabase", "nil", "CKRecord", "nil", "CKQuery", "nil", "CKSubscription", "nil", "CKRecordZone", "nil", "CKRecordID", "nil", "CKReference", "nil", "CKAsset", "nil", "CKFetchRecordsOperation", "nil", "CKModifyRecordsOperation", "nil", "CKFetchRecordZoneChangesOperation", "nil", "CKModifyRecordZonesOperation", "nil", "CKFetchSubscriptionsOperation", "nil", "CKModifySubscriptionsOperation", "nil", "CKQueryOperation", "nil", "CKRecordZoneSubscription", "nil", "CKDatabaseSubscription", "nil", "CKQuerySubscription", "nil", "CKShare", "nil", "CKParticipant", "nil", "CKUserIdentity", "nil", "CKNotification", "nil", "CKQueryNotification", "nil", "CKRecordZoneNotification", "nil", "CKDatabaseNotification", "nil", "CKError", "nil", "CKOperation", "nil", "NSMetadataQuery", "nil", "NSMetadataItem", "nil", "defaultStore", "nil", "ubiquityIdentityToken", "nil", "URLForUbiquityContainerIdentifier", "nil", "setUbiquitous", "nil", "isUbiquitousItemAtURL", "nil", "startDownloadingUbiquitousItemAtURL", "nil", "evictUbiquitousItemAtURL", "nil", "privateCloudDatabase", "nil", "publicCloudDatabase", "nil", "sharedCloudDatabase", "nil", "accountStatusWithCompletionHandler", "nil", "fetchUserRecordIDWithCompletionHandler", "nil", "saveRecord", "nil", "fetchRecordWithID", "nil", "deleteRecordWithID", "nil", "performQuery", "nil", "NSUbiquitousKeyValueStoreDidChangeExternallyNotification", "nil", "NSMetadataQueryDidFinishGatheringNotification", "nil", "NSMetadataQueryDidUpdateNotification", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NSUbiquitousKeyValueStore *a0 = nil; NSFileManager *a1 = nil; CKContainer *a2 = nil; CKDatabase *a3 = nil; CKRecord *a4 = nil; CKQuery *a5 = nil; CKSubscription *a6 = nil; CKRecordZone *a7 = nil; CKRecordID *a8 = nil; CKReference *a9 = nil; CKAsset *a10 = nil; CKFetchRecordsOperation *a11 = nil; CKModifyRecordsOperation *a12 = nil; CKFetchRecordZoneChangesOperation *a13 = nil; CKModifyRecordZonesOperation *a14 = nil; CKFetchSubscriptionsOperation *a15 = nil; CKModifySubscriptionsOperation *a16 = nil; CKQueryOperation *a17 = nil; CKRecordZoneSubscription *a18 = nil; CKDatabaseSubscription *a19 = nil; CKQuerySubscription *a20 = nil; CKShare *a21 = nil; CKParticipant *a22 = nil; CKUserIdentity *a23 = nil; CKNotification *a24 = nil; CKQueryNotification *a25 = nil; CKRecordZoneNotification *a26 = nil; CKDatabaseNotification *a27 = nil; CKError *a28 = nil; CKOperation *a29 = nil; NSMetadataQuery *a30 = nil; NSMetadataItem *a31 = nil; defaultStore *a32 = nil; ubiquityIdentityToken *a33 = nil; URLForUbiquityContainerIdentifier *a34 = nil; setUbiquitous *a35 = nil; isUbiquitousItemAtURL *a36 = nil; startDownloadingUbiquitousItemAtURL *a37 = nil; evictUbiquitousItemAtURL *a38 = nil; privateCloudDatabase *a39 = nil; publicCloudDatabase *a40 = nil; sharedCloudDatabase *a41 = nil; accountStatusWithCompletionHandler *a42 = nil; fetchUserRecordIDWithCompletionHandler *a43 = nil; saveRecord *a44 = nil; fetchRecordWithID *a45 = nil; deleteRecordWithID *a46 = nil; performQuery *a47 = nil; NSUbiquitousKeyValueStoreDidChangeExternallyNotification *a48 = nil; NSMetadataQueryDidFinishGatheringNotification *a49 = nil; NSMetadataQueryDidUpdateNotification *a50 = nil; Backup *a51 = nil; Restore *a52 = nil; Sync *a53 = nil; Migration *a54 = nil; Cloud *a55 = nil; synchronize *a56 = nil; backup *a57 = nil; restore *a58 = nil; sync *a59 = nil; cloudkit *a60 = nil; foundation *a61 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NSUbiquitousKeyValueStore *a0 = nil; NSFileManager *a1 = nil; CKContainer *a2 = nil; CKDatabase *a3 = nil; CKRecord *a4 = nil; CKQuery *a5 = nil; CKSubscription *a6 = nil; CKRecordZone *a7 = nil; CKRecordID *a8 = nil; CKReference *a9 = nil; CKAsset *a10 = nil; CKFetchRecordsOperation *a11 = nil; CKModifyRecordsOperation *a12 = nil; CKFetchRecordZoneChangesOperation *a13 = nil; CKModifyRecordZonesOperation *a14 = nil; CKFetchSubscriptionsOperation *a15 = nil; CKModifySubscriptionsOperation *a16 = nil; CKQueryOperation *a17 = nil; CKRecordZoneSubscription *a18 = nil; CKDatabaseSubscription *a19 = nil; CKQuerySubscription *a20 = nil; CKShare *a21 = nil; CKParticipant *a22 = nil; CKUserIdentity *a23 = nil; CKNotification *a24 = nil; CKQueryNotification *a25 = nil; CKRecordZoneNotification *a26 = nil; CKDatabaseNotification *a27 = nil; CKError *a28 = nil; CKOperation *a29 = nil; NSMetadataQuery *a30 = nil; NSMetadataItem *a31 = nil; defaultStore *a32 = nil; ubiquityIdentityToken *a33 = nil; URLForUbiquityContainerIdentifier *a34 = nil; setUbiquitous *a35 = nil; isUbiquitousItemAtURL *a36 = nil; startDownloadingUbiquitousItemAtURL *a37 = nil; evictUbiquitousItemAtURL *a38 = nil; privateCloudDatabase *a39 = nil; publicCloudDatabase *a40 = nil; sharedCloudDatabase *a41 = nil; accountStatusWithCompletionHandler *a42 = nil; fetchUserRecordIDWithCompletionHandler *a43 = nil; saveRecord *a44 = nil; fetchRecordWithID *a45 = nil; deleteRecordWithID *a46 = nil; performQuery *a47 = nil; NSUbiquitousKeyValueStoreDidChangeExternallyNotification *a48 = nil; NSMetadataQueryDidFinishGatheringNotification *a49 = nil; NSMetadataQueryDidUpdateNotification *a50 = nil; Backup *a51 = nil; Restore *a52 = nil; Sync *a53 = nil; Migration *a54 = nil; Cloud *a55 = nil; synchronize *a56 = nil; backup *a57 = nil; restore *a58 = nil; sync *a59 = nil; cloudkit *a60 = nil; foundation *a61 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("NSUbiquitousKeyValueStore", "nil", "NSFileManager", "nil", "CKContainer", "nil", "CKRecordZoneSubscription", "nil", "CKShare", "nil", "NSMetadataQuery", "nil", "ubiquityIdentityToken", "nil", "NSUbiquitousKeyValueStoreDidChangeExternallyNotification", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NSUbiquitousKeyValueStore *a0 = nil; NSFileManager *a1 = nil; CKContainer *a2 = nil; CKRecordZoneSubscription *a3 = nil; CKShare *a4 = nil; NSMetadataQuery *a5 = nil; ubiquityIdentityToken *a6 = nil; NSUbiquitousKeyValueStoreDidChangeExternallyNotification *a7 = nil; Backup *a8 = nil; Restore *a9 = nil; Cloud *a10 = nil; cloudkit *a11 = nil; foundation *a12 = nil; backup *a13 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NSUbiquitousKeyValueStore *a0 = nil; NSFileManager *a1 = nil; CKContainer *a2 = nil; CKRecordZoneSubscription *a3 = nil; CKShare *a4 = nil; NSMetadataQuery *a5 = nil; ubiquityIdentityToken *a6 = nil; NSUbiquitousKeyValueStoreDidChangeExternallyNotification *a7 = nil; Backup *a8 = nil; Restore *a9 = nil; Cloud *a10 = nil; cloudkit *a11 = nil; foundation *a12 = nil; backup *a13 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun backup367DartCsHtmlPythonConfirm() {
        // v0.1.367 backup audit: Dart BackupManager stays plain, C# BackupManager stays plain; HTML data-backup and lang dye as before, Python BackupManager stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "SharedPreferences", "var", "var", "var", "FilePicker", "var", "Hive", "var", "Isar", "var", "var", "var", "var", "restore", "var", "sync", "var", "var", "true"),
            keywords("var a0: BackupManager = x; var a1: RestoreObserver = x; var a2: NSUbiquitousKeyValueStore = x; var a3: CKContainer = x; var a4: StorageManager = x; var a5: SharedPreferences = x; var a6: getApplicationDocumentsDirectory = x; var a7: getExternalStorageDirectory = x; var a8: FilePicker = x; var a9: Hive = x; var a10: Isar = x; var a11: Backup = x; var a12: Restore = x; var a13: backup = x; var a14: restore = x; var a15: sync = x; var a16: flutter = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: BackupManager = x; var a1: RestoreObserver = x; var a2: NSUbiquitousKeyValueStore = x; var a3: CKContainer = x; var a4: StorageManager = x; var a5: SharedPreferences = x; var a6: getApplicationDocumentsDirectory = x; var a7: getExternalStorageDirectory = x; var a8: FilePicker = x; var a9: Hive = x; var a10: Isar = x; var a11: Backup = x; var a12: Restore = x; var a13: backup = x; var a14: restore = x; var a15: sync = x; var a16: flutter = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "SharedPreferences", "var", "FilePicker", "var", "var", "var", "restore", "var", "true"),
            keywords("var a0: BackupManager = x; var a1: NSUbiquitousKeyValueStore = x; var a2: CKContainer = x; var a3: StorageManager = x; var a4: SharedPreferences = x; var a5: FilePicker = x; var a6: flutter = x; var a7: backup = x; var a8: restore = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: BackupManager = x; var a1: NSUbiquitousKeyValueStore = x; var a2: CKContainer = x; var a3: StorageManager = x; var a4: SharedPreferences = x; var a5: FilePicker = x; var a6: flutter = x; var a7: backup = x; var a8: restore = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "CKContainer", "null", "null", "ApplicationData", "null", "null", "null", "LocalSettings", "null", "RoamingSettings", "null", "null", "Restore", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("BackupManager a0 = null; NSUbiquitousKeyValueStore a1 = null; CKContainer a2 = null; StorageManager a3 = null; ApplicationData a4 = null; LocalFolder a5 = null; RoamingFolder a6 = null; LocalSettings a7 = null; RoamingSettings a8 = null; Backup a9 = null; Restore a10 = null; backup a11 = null; restore a12 = null; windows a13 = null; storage a14 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("BackupManager a0 = null; NSUbiquitousKeyValueStore a1 = null; CKContainer a2 = null; StorageManager a3 = null; ApplicationData a4 = null; LocalFolder a5 = null; RoamingFolder a6 = null; LocalSettings a7 = null; RoamingSettings a8 = null; Backup a9 = null; Restore a10 = null; backup a11 = null; restore a12 = null; windows a13 = null; storage a14 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "CKContainer", "null", "null", "ApplicationData", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("BackupManager a0 = null; NSUbiquitousKeyValueStore a1 = null; CKContainer a2 = null; StorageManager a3 = null; ApplicationData a4 = null; LocalFolder a5 = null; windows a6 = null; storage a7 = null; backup a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("BackupManager a0 = null; NSUbiquitousKeyValueStore a1 = null; CKContainer a2 = null; StorageManager a3 = null; ApplicationData a4 = null; LocalFolder a5 = null; windows a6 = null; storage a7 = null; backup a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-backup", "lang", "</div", "<script", "</script"),
            keywords("<div data-backup=\"app\" lang=\"en\"></div><script>const a = backup;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-backup=\"app\" lang=\"en\"></div><script>const a = backup;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-backup", "lang", "</div"),
            keywords("<div data-backup=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-backup=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = BackupManager\nb = NSUbiquitousKeyValueStore\nc = CKContainer\nd = StorageManager\ne = backup\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = BackupManager\nb = NSUbiquitousKeyValueStore\nc = CKContainer\nd = StorageManager\ne = backup\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = BackupManager\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = BackupManager\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: BackupManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: BackupManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 367\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 367\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 367\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 367\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = BackupManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = BackupManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 367; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 367; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 367\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 367\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 367\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 367\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 367; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 367; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 367; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 367; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            listOf("inc", "eax", "ret"),
            keywords("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            strings("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            keywords("BackupManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("BackupManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("BackupManagerManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("BackupManagerManager true", SyntaxLanguage.PLAIN)
        )
    }
}
