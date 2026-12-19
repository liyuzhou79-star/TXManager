package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageStorageVolumeTest: storagevolume audit tests
 * in v0.1.391 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class). */
class SyntaxLanguageStorageVolumeTest {

    @Test
    fun storagevolume391KotlinJavaScala() {
        // v0.1.391 storagevolume audit: Kotlin DiskInfo and getStorageVolume, Java DiskInfo, Scala DiskInfo, StorageManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "StorageManager", "val", "StorageVolume", "val", "StorageStatsManager", "val", "StorageStats", "val", "ExternalStorageStats", "val", "DiskInfo", "val", "VolumeInfo", "val", "VolumeRecord", "val", "StorageVolumeCallback", "val", "StorageStatsCallback", "val", "OnObbStateChangeListener", "val", "ObbInfo", "val", "IStorageManager", "val", "IStorageStatsManager", "val", "StorageManagerService", "val", "ExternalStorageService", "val", "StorageEventListener", "val", "MountService", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: StorageManager = x; val a1: StorageVolume = x; val a2: StorageStatsManager = x; val a3: StorageStats = x; val a4: ExternalStorageStats = x; val a5: DiskInfo = x; val a6: VolumeInfo = x; val a7: VolumeRecord = x; val a8: StorageVolumeCallback = x; val a9: StorageStatsCallback = x; val a10: OnObbStateChangeListener = x; val a11: ObbInfo = x; val a12: IStorageManager = x; val a13: IStorageStatsManager = x; val a14: StorageManagerService = x; val a15: ExternalStorageService = x; val a16: StorageEventListener = x; val a17: MountService = x; val a18: storage = x; val a19: volume = x; val a20: disk = x; val a21: quota = x; val a22: android = x; val a23: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: StorageManager = x; val a1: StorageVolume = x; val a2: StorageStatsManager = x; val a3: StorageStats = x; val a4: ExternalStorageStats = x; val a5: DiskInfo = x; val a6: VolumeInfo = x; val a7: VolumeRecord = x; val a8: StorageVolumeCallback = x; val a9: StorageStatsCallback = x; val a10: OnObbStateChangeListener = x; val a11: ObbInfo = x; val a12: IStorageManager = x; val a13: IStorageStatsManager = x; val a14: StorageManagerService = x; val a15: ExternalStorageService = x; val a16: StorageEventListener = x; val a17: MountService = x; val a18: storage = x; val a19: volume = x; val a20: disk = x; val a21: quota = x; val a22: android = x; val a23: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "getStorageVolumes", "val", "getPrimaryStorageVolume", "val", "getStorageVolume", "val", "getAllocatableBytes", "val", "allocateBytes", "val", "isQuotaSupported", "val", "getCacheQuotaBytes", "val", "getCacheSizeBytes", "val", "registerStorageVolumeCallback", "val", "unregisterStorageVolumeCallback", "val", "getUuidForPath", "val", "isEncrypted", "val", "isFileEncrypted", "val", "mountObb", "val", "unmountObb", "val", "isObbMounted", "val", "getMountedObbPath", "val", "findPathForUuid", "val", "findUuidForPath", "val", "getBestVolumeDescription", "val", "getVolumeState", "val", "getPathFile", "val", "getFsUuid", "val", "getFsLabel", "val", "getMediaStoreVolumeName", "val", "createAccessIntent", "val", "createOpenDocumentTreeIntent", "val", "isPrimary", "val", "isRemovable", "val", "isEmulated", "val", "allowMassStorage", "val", "getMaxFileSize", "val", "getUserLabel", "val", "isVisibleForWrite", "val", "queryStatsForUid", "val", "queryStatsForPackage", "val", "queryExternalStatsForUser", "val", "queryStatsForUser", "val", "queryFreeBytes", "val", "queryTotalBytes", "val", "registerStorageStatsCallback", "val", "unregisterStorageStatsCallback", "val", "getAppBytes", "val", "getDataBytes", "val", "getCacheBytes", "val", "getTotalBytes", "val", "getAudioBytes", "val", "getVideoBytes", "val", "getImageBytes", "val", "val", "val", "isDefaultPrimary", "val", "getSysPath", "val", "getMountFlags", "val", "getMountUserId", "val", "isMountedReadable", "val", "isMountedWritable", "val", "STORAGE_SERVICE", "val", "STORAGE_STATS_SERVICE", "val", "ACTION_MANAGE_STORAGE", "val", "ACTION_CLEAR_APP_CACHE", "val", "ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", "val", "MEDIA_MOUNTED", "val", "MEDIA_UNMOUNTED", "val", "MEDIA_CHECKING", "val", "MEDIA_REMOVED", "val", "MEDIA_BAD_REMOVAL", "val", "MEDIA_SHARED", "val", "MEDIA_UNMOUNTABLE", "val", "MEDIA_EJECTING", "val", "MEDIA_MOUNTED_READ_ONLY", "val", "MEDIA_NOFS", "val", "TYPE_PUBLIC", "val", "TYPE_PRIVATE", "val", "TYPE_EMULATED", "val", "TYPE_ASEC", "val", "STATE_UNMOUNTED", "val", "STATE_CHECKING", "val", "STATE_MOUNTED", "val", "STATE_MOUNTED_READ_ONLY", "val", "STATE_FORMATTING", "val", "STATE_EJECTING", "val", "STATE_UNMOUNTABLE", "val", "STATE_REMOVED", "val", "STATE_BAD_REMOVAL", "val", "val", "val", "val", "val", "val", "val", "val", "format", "val", "val", "val", "true"),
            keywords("val a0: getStorageVolumes = x; val a1: getPrimaryStorageVolume = x; val a2: getStorageVolume = x; val a3: getAllocatableBytes = x; val a4: allocateBytes = x; val a5: isQuotaSupported = x; val a6: getCacheQuotaBytes = x; val a7: getCacheSizeBytes = x; val a8: registerStorageVolumeCallback = x; val a9: unregisterStorageVolumeCallback = x; val a10: getUuidForPath = x; val a11: isEncrypted = x; val a12: isFileEncrypted = x; val a13: mountObb = x; val a14: unmountObb = x; val a15: isObbMounted = x; val a16: getMountedObbPath = x; val a17: findPathForUuid = x; val a18: findUuidForPath = x; val a19: getBestVolumeDescription = x; val a20: getVolumeState = x; val a21: getPathFile = x; val a22: getFsUuid = x; val a23: getFsLabel = x; val a24: getMediaStoreVolumeName = x; val a25: createAccessIntent = x; val a26: createOpenDocumentTreeIntent = x; val a27: isPrimary = x; val a28: isRemovable = x; val a29: isEmulated = x; val a30: allowMassStorage = x; val a31: getMaxFileSize = x; val a32: getUserLabel = x; val a33: isVisibleForWrite = x; val a34: queryStatsForUid = x; val a35: queryStatsForPackage = x; val a36: queryExternalStatsForUser = x; val a37: queryStatsForUser = x; val a38: queryFreeBytes = x; val a39: queryTotalBytes = x; val a40: registerStorageStatsCallback = x; val a41: unregisterStorageStatsCallback = x; val a42: getAppBytes = x; val a43: getDataBytes = x; val a44: getCacheBytes = x; val a45: getTotalBytes = x; val a46: getAudioBytes = x; val a47: getVideoBytes = x; val a48: getImageBytes = x; val a49: isSd = x; val a50: isUsb = x; val a51: isDefaultPrimary = x; val a52: getSysPath = x; val a53: getMountFlags = x; val a54: getMountUserId = x; val a55: isMountedReadable = x; val a56: isMountedWritable = x; val a57: STORAGE_SERVICE = x; val a58: STORAGE_STATS_SERVICE = x; val a59: ACTION_MANAGE_STORAGE = x; val a60: ACTION_CLEAR_APP_CACHE = x; val a61: ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION = x; val a62: MEDIA_MOUNTED = x; val a63: MEDIA_UNMOUNTED = x; val a64: MEDIA_CHECKING = x; val a65: MEDIA_REMOVED = x; val a66: MEDIA_BAD_REMOVAL = x; val a67: MEDIA_SHARED = x; val a68: MEDIA_UNMOUNTABLE = x; val a69: MEDIA_EJECTING = x; val a70: MEDIA_MOUNTED_READ_ONLY = x; val a71: MEDIA_NOFS = x; val a72: TYPE_PUBLIC = x; val a73: TYPE_PRIVATE = x; val a74: TYPE_EMULATED = x; val a75: TYPE_ASEC = x; val a76: STATE_UNMOUNTED = x; val a77: STATE_CHECKING = x; val a78: STATE_MOUNTED = x; val a79: STATE_MOUNTED_READ_ONLY = x; val a80: STATE_FORMATTING = x; val a81: STATE_EJECTING = x; val a82: STATE_UNMOUNTABLE = x; val a83: STATE_REMOVED = x; val a84: STATE_BAD_REMOVAL = x; val a85: storage = x; val a86: volume = x; val a87: disk = x; val a88: quota = x; val a89: mount = x; val a90: unmount = x; val a91: eject = x; val a92: format = x; val a93: android = x; val a94: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: getStorageVolumes = x; val a1: getPrimaryStorageVolume = x; val a2: getStorageVolume = x; val a3: getAllocatableBytes = x; val a4: allocateBytes = x; val a5: isQuotaSupported = x; val a6: getCacheQuotaBytes = x; val a7: getCacheSizeBytes = x; val a8: registerStorageVolumeCallback = x; val a9: unregisterStorageVolumeCallback = x; val a10: getUuidForPath = x; val a11: isEncrypted = x; val a12: isFileEncrypted = x; val a13: mountObb = x; val a14: unmountObb = x; val a15: isObbMounted = x; val a16: getMountedObbPath = x; val a17: findPathForUuid = x; val a18: findUuidForPath = x; val a19: getBestVolumeDescription = x; val a20: getVolumeState = x; val a21: getPathFile = x; val a22: getFsUuid = x; val a23: getFsLabel = x; val a24: getMediaStoreVolumeName = x; val a25: createAccessIntent = x; val a26: createOpenDocumentTreeIntent = x; val a27: isPrimary = x; val a28: isRemovable = x; val a29: isEmulated = x; val a30: allowMassStorage = x; val a31: getMaxFileSize = x; val a32: getUserLabel = x; val a33: isVisibleForWrite = x; val a34: queryStatsForUid = x; val a35: queryStatsForPackage = x; val a36: queryExternalStatsForUser = x; val a37: queryStatsForUser = x; val a38: queryFreeBytes = x; val a39: queryTotalBytes = x; val a40: registerStorageStatsCallback = x; val a41: unregisterStorageStatsCallback = x; val a42: getAppBytes = x; val a43: getDataBytes = x; val a44: getCacheBytes = x; val a45: getTotalBytes = x; val a46: getAudioBytes = x; val a47: getVideoBytes = x; val a48: getImageBytes = x; val a49: isSd = x; val a50: isUsb = x; val a51: isDefaultPrimary = x; val a52: getSysPath = x; val a53: getMountFlags = x; val a54: getMountUserId = x; val a55: isMountedReadable = x; val a56: isMountedWritable = x; val a57: STORAGE_SERVICE = x; val a58: STORAGE_STATS_SERVICE = x; val a59: ACTION_MANAGE_STORAGE = x; val a60: ACTION_CLEAR_APP_CACHE = x; val a61: ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION = x; val a62: MEDIA_MOUNTED = x; val a63: MEDIA_UNMOUNTED = x; val a64: MEDIA_CHECKING = x; val a65: MEDIA_REMOVED = x; val a66: MEDIA_BAD_REMOVAL = x; val a67: MEDIA_SHARED = x; val a68: MEDIA_UNMOUNTABLE = x; val a69: MEDIA_EJECTING = x; val a70: MEDIA_MOUNTED_READ_ONLY = x; val a71: MEDIA_NOFS = x; val a72: TYPE_PUBLIC = x; val a73: TYPE_PRIVATE = x; val a74: TYPE_EMULATED = x; val a75: TYPE_ASEC = x; val a76: STATE_UNMOUNTED = x; val a77: STATE_CHECKING = x; val a78: STATE_MOUNTED = x; val a79: STATE_MOUNTED_READ_ONLY = x; val a80: STATE_FORMATTING = x; val a81: STATE_EJECTING = x; val a82: STATE_UNMOUNTABLE = x; val a83: STATE_REMOVED = x; val a84: STATE_BAD_REMOVAL = x; val a85: storage = x; val a86: volume = x; val a87: disk = x; val a88: quota = x; val a89: mount = x; val a90: unmount = x; val a91: eject = x; val a92: format = x; val a93: android = x; val a94: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("StorageManager", "null", "StorageVolume", "null", "StorageStatsManager", "null", "StorageStats", "null", "ExternalStorageStats", "null", "DiskInfo", "null", "VolumeInfo", "null", "VolumeRecord", "null", "StorageVolumeCallback", "null", "StorageStatsCallback", "null", "OnObbStateChangeListener", "null", "ObbInfo", "null", "IStorageManager", "null", "IStorageStatsManager", "null", "StorageManagerService", "null", "ExternalStorageService", "null", "StorageEventListener", "null", "MountService", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("StorageManager a0 = null; StorageVolume a1 = null; StorageStatsManager a2 = null; StorageStats a3 = null; ExternalStorageStats a4 = null; DiskInfo a5 = null; VolumeInfo a6 = null; VolumeRecord a7 = null; StorageVolumeCallback a8 = null; StorageStatsCallback a9 = null; OnObbStateChangeListener a10 = null; ObbInfo a11 = null; IStorageManager a12 = null; IStorageStatsManager a13 = null; StorageManagerService a14 = null; ExternalStorageService a15 = null; StorageEventListener a16 = null; MountService a17 = null; storage a18 = null; volume a19 = null; disk a20 = null; quota a21 = null; android a22 = null; androidx a23 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("StorageManager a0 = null; StorageVolume a1 = null; StorageStatsManager a2 = null; StorageStats a3 = null; ExternalStorageStats a4 = null; DiskInfo a5 = null; VolumeInfo a6 = null; VolumeRecord a7 = null; StorageVolumeCallback a8 = null; StorageStatsCallback a9 = null; OnObbStateChangeListener a10 = null; ObbInfo a11 = null; IStorageManager a12 = null; IStorageStatsManager a13 = null; StorageManagerService a14 = null; ExternalStorageService a15 = null; StorageEventListener a16 = null; MountService a17 = null; storage a18 = null; volume a19 = null; disk a20 = null; quota a21 = null; android a22 = null; androidx a23 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("getStorageVolumes", "null", "getPrimaryStorageVolume", "null", "getStorageVolume", "null", "getAllocatableBytes", "null", "allocateBytes", "null", "isQuotaSupported", "null", "getCacheQuotaBytes", "null", "getCacheSizeBytes", "null", "registerStorageVolumeCallback", "null", "unregisterStorageVolumeCallback", "null", "getUuidForPath", "null", "isEncrypted", "null", "isFileEncrypted", "null", "mountObb", "null", "unmountObb", "null", "isObbMounted", "null", "getMountedObbPath", "null", "findPathForUuid", "null", "findUuidForPath", "null", "getBestVolumeDescription", "null", "getVolumeState", "null", "getPathFile", "null", "getFsUuid", "null", "getFsLabel", "null", "getMediaStoreVolumeName", "null", "createAccessIntent", "null", "createOpenDocumentTreeIntent", "null", "isPrimary", "null", "isRemovable", "null", "isEmulated", "null", "allowMassStorage", "null", "getMaxFileSize", "null", "getUserLabel", "null", "isVisibleForWrite", "null", "queryStatsForUid", "null", "queryStatsForPackage", "null", "queryExternalStatsForUser", "null", "queryStatsForUser", "null", "queryFreeBytes", "null", "queryTotalBytes", "null", "registerStorageStatsCallback", "null", "unregisterStorageStatsCallback", "null", "getAppBytes", "null", "getDataBytes", "null", "getCacheBytes", "null", "getTotalBytes", "null", "getAudioBytes", "null", "getVideoBytes", "null", "getImageBytes", "null", "null", "null", "isDefaultPrimary", "null", "getSysPath", "null", "getMountFlags", "null", "getMountUserId", "null", "isMountedReadable", "null", "isMountedWritable", "null", "STORAGE_SERVICE", "null", "STORAGE_STATS_SERVICE", "null", "ACTION_MANAGE_STORAGE", "null", "ACTION_CLEAR_APP_CACHE", "null", "ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", "null", "MEDIA_MOUNTED", "null", "MEDIA_UNMOUNTED", "null", "MEDIA_CHECKING", "null", "MEDIA_REMOVED", "null", "MEDIA_BAD_REMOVAL", "null", "MEDIA_SHARED", "null", "MEDIA_UNMOUNTABLE", "null", "MEDIA_EJECTING", "null", "MEDIA_MOUNTED_READ_ONLY", "null", "MEDIA_NOFS", "null", "TYPE_PUBLIC", "null", "TYPE_PRIVATE", "null", "TYPE_EMULATED", "null", "TYPE_ASEC", "null", "STATE_UNMOUNTED", "null", "STATE_CHECKING", "null", "STATE_MOUNTED", "null", "STATE_MOUNTED_READ_ONLY", "null", "STATE_FORMATTING", "null", "STATE_EJECTING", "null", "STATE_UNMOUNTABLE", "null", "STATE_REMOVED", "null", "STATE_BAD_REMOVAL", "null", "null", "null", "null", "null", "null", "null", "null", "format", "null", "null", "null", "boolean", "true"),
            keywords("getStorageVolumes a0 = null; getPrimaryStorageVolume a1 = null; getStorageVolume a2 = null; getAllocatableBytes a3 = null; allocateBytes a4 = null; isQuotaSupported a5 = null; getCacheQuotaBytes a6 = null; getCacheSizeBytes a7 = null; registerStorageVolumeCallback a8 = null; unregisterStorageVolumeCallback a9 = null; getUuidForPath a10 = null; isEncrypted a11 = null; isFileEncrypted a12 = null; mountObb a13 = null; unmountObb a14 = null; isObbMounted a15 = null; getMountedObbPath a16 = null; findPathForUuid a17 = null; findUuidForPath a18 = null; getBestVolumeDescription a19 = null; getVolumeState a20 = null; getPathFile a21 = null; getFsUuid a22 = null; getFsLabel a23 = null; getMediaStoreVolumeName a24 = null; createAccessIntent a25 = null; createOpenDocumentTreeIntent a26 = null; isPrimary a27 = null; isRemovable a28 = null; isEmulated a29 = null; allowMassStorage a30 = null; getMaxFileSize a31 = null; getUserLabel a32 = null; isVisibleForWrite a33 = null; queryStatsForUid a34 = null; queryStatsForPackage a35 = null; queryExternalStatsForUser a36 = null; queryStatsForUser a37 = null; queryFreeBytes a38 = null; queryTotalBytes a39 = null; registerStorageStatsCallback a40 = null; unregisterStorageStatsCallback a41 = null; getAppBytes a42 = null; getDataBytes a43 = null; getCacheBytes a44 = null; getTotalBytes a45 = null; getAudioBytes a46 = null; getVideoBytes a47 = null; getImageBytes a48 = null; isSd a49 = null; isUsb a50 = null; isDefaultPrimary a51 = null; getSysPath a52 = null; getMountFlags a53 = null; getMountUserId a54 = null; isMountedReadable a55 = null; isMountedWritable a56 = null; STORAGE_SERVICE a57 = null; STORAGE_STATS_SERVICE a58 = null; ACTION_MANAGE_STORAGE a59 = null; ACTION_CLEAR_APP_CACHE a60 = null; ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION a61 = null; MEDIA_MOUNTED a62 = null; MEDIA_UNMOUNTED a63 = null; MEDIA_CHECKING a64 = null; MEDIA_REMOVED a65 = null; MEDIA_BAD_REMOVAL a66 = null; MEDIA_SHARED a67 = null; MEDIA_UNMOUNTABLE a68 = null; MEDIA_EJECTING a69 = null; MEDIA_MOUNTED_READ_ONLY a70 = null; MEDIA_NOFS a71 = null; TYPE_PUBLIC a72 = null; TYPE_PRIVATE a73 = null; TYPE_EMULATED a74 = null; TYPE_ASEC a75 = null; STATE_UNMOUNTED a76 = null; STATE_CHECKING a77 = null; STATE_MOUNTED a78 = null; STATE_MOUNTED_READ_ONLY a79 = null; STATE_FORMATTING a80 = null; STATE_EJECTING a81 = null; STATE_UNMOUNTABLE a82 = null; STATE_REMOVED a83 = null; STATE_BAD_REMOVAL a84 = null; storage a85 = null; volume a86 = null; disk a87 = null; quota a88 = null; mount a89 = null; unmount a90 = null; eject a91 = null; format a92 = null; android a93 = null; androidx a94 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("getStorageVolumes a0 = null; getPrimaryStorageVolume a1 = null; getStorageVolume a2 = null; getAllocatableBytes a3 = null; allocateBytes a4 = null; isQuotaSupported a5 = null; getCacheQuotaBytes a6 = null; getCacheSizeBytes a7 = null; registerStorageVolumeCallback a8 = null; unregisterStorageVolumeCallback a9 = null; getUuidForPath a10 = null; isEncrypted a11 = null; isFileEncrypted a12 = null; mountObb a13 = null; unmountObb a14 = null; isObbMounted a15 = null; getMountedObbPath a16 = null; findPathForUuid a17 = null; findUuidForPath a18 = null; getBestVolumeDescription a19 = null; getVolumeState a20 = null; getPathFile a21 = null; getFsUuid a22 = null; getFsLabel a23 = null; getMediaStoreVolumeName a24 = null; createAccessIntent a25 = null; createOpenDocumentTreeIntent a26 = null; isPrimary a27 = null; isRemovable a28 = null; isEmulated a29 = null; allowMassStorage a30 = null; getMaxFileSize a31 = null; getUserLabel a32 = null; isVisibleForWrite a33 = null; queryStatsForUid a34 = null; queryStatsForPackage a35 = null; queryExternalStatsForUser a36 = null; queryStatsForUser a37 = null; queryFreeBytes a38 = null; queryTotalBytes a39 = null; registerStorageStatsCallback a40 = null; unregisterStorageStatsCallback a41 = null; getAppBytes a42 = null; getDataBytes a43 = null; getCacheBytes a44 = null; getTotalBytes a45 = null; getAudioBytes a46 = null; getVideoBytes a47 = null; getImageBytes a48 = null; isSd a49 = null; isUsb a50 = null; isDefaultPrimary a51 = null; getSysPath a52 = null; getMountFlags a53 = null; getMountUserId a54 = null; isMountedReadable a55 = null; isMountedWritable a56 = null; STORAGE_SERVICE a57 = null; STORAGE_STATS_SERVICE a58 = null; ACTION_MANAGE_STORAGE a59 = null; ACTION_CLEAR_APP_CACHE a60 = null; ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION a61 = null; MEDIA_MOUNTED a62 = null; MEDIA_UNMOUNTED a63 = null; MEDIA_CHECKING a64 = null; MEDIA_REMOVED a65 = null; MEDIA_BAD_REMOVAL a66 = null; MEDIA_SHARED a67 = null; MEDIA_UNMOUNTABLE a68 = null; MEDIA_EJECTING a69 = null; MEDIA_MOUNTED_READ_ONLY a70 = null; MEDIA_NOFS a71 = null; TYPE_PUBLIC a72 = null; TYPE_PRIVATE a73 = null; TYPE_EMULATED a74 = null; TYPE_ASEC a75 = null; STATE_UNMOUNTED a76 = null; STATE_CHECKING a77 = null; STATE_MOUNTED a78 = null; STATE_MOUNTED_READ_ONLY a79 = null; STATE_FORMATTING a80 = null; STATE_EJECTING a81 = null; STATE_UNMOUNTABLE a82 = null; STATE_REMOVED a83 = null; STATE_BAD_REMOVAL a84 = null; storage a85 = null; volume a86 = null; disk a87 = null; quota a88 = null; mount a89 = null; unmount a90 = null; eject a91 = null; format a92 = null; android a93 = null; androidx a94 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "StorageManager", "null", "val", "StorageVolume", "null", "val", "StorageStatsManager", "null", "val", "StorageStats", "null", "val", "ExternalStorageStats", "null", "val", "DiskInfo", "null", "val", "VolumeInfo", "null", "val", "VolumeRecord", "null", "val", "StorageVolumeCallback", "null", "val", "StorageStatsCallback", "null", "val", "OnObbStateChangeListener", "null", "val", "ObbInfo", "null", "val", "IStorageManager", "null", "val", "IStorageStatsManager", "null", "val", "StorageManagerService", "null", "val", "ExternalStorageService", "null", "val", "StorageEventListener", "null", "val", "MountService", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: StorageManager = null; val a1: StorageVolume = null; val a2: StorageStatsManager = null; val a3: StorageStats = null; val a4: ExternalStorageStats = null; val a5: DiskInfo = null; val a6: VolumeInfo = null; val a7: VolumeRecord = null; val a8: StorageVolumeCallback = null; val a9: StorageStatsCallback = null; val a10: OnObbStateChangeListener = null; val a11: ObbInfo = null; val a12: IStorageManager = null; val a13: IStorageStatsManager = null; val a14: StorageManagerService = null; val a15: ExternalStorageService = null; val a16: StorageEventListener = null; val a17: MountService = null; val a18: storage = null; val a19: volume = null; val a20: disk = null; val a21: quota = null; val a22: android = null; val a23: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: StorageManager = null; val a1: StorageVolume = null; val a2: StorageStatsManager = null; val a3: StorageStats = null; val a4: ExternalStorageStats = null; val a5: DiskInfo = null; val a6: VolumeInfo = null; val a7: VolumeRecord = null; val a8: StorageVolumeCallback = null; val a9: StorageStatsCallback = null; val a10: OnObbStateChangeListener = null; val a11: ObbInfo = null; val a12: IStorageManager = null; val a13: IStorageStatsManager = null; val a14: StorageManagerService = null; val a15: ExternalStorageService = null; val a16: StorageEventListener = null; val a17: MountService = null; val a18: storage = null; val a19: volume = null; val a20: disk = null; val a21: quota = null; val a22: android = null; val a23: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "getStorageVolumes", "null", "val", "getPrimaryStorageVolume", "null", "val", "getStorageVolume", "null", "val", "getAllocatableBytes", "null", "val", "allocateBytes", "null", "val", "isQuotaSupported", "null", "val", "getCacheQuotaBytes", "null", "val", "getCacheSizeBytes", "null", "val", "registerStorageVolumeCallback", "null", "val", "unregisterStorageVolumeCallback", "null", "val", "getUuidForPath", "null", "val", "isEncrypted", "null", "val", "isFileEncrypted", "null", "val", "mountObb", "null", "val", "unmountObb", "null", "val", "isObbMounted", "null", "val", "getMountedObbPath", "null", "val", "findPathForUuid", "null", "val", "findUuidForPath", "null", "val", "getBestVolumeDescription", "null", "val", "getVolumeState", "null", "val", "getPathFile", "null", "val", "getFsUuid", "null", "val", "getFsLabel", "null", "val", "getMediaStoreVolumeName", "null", "val", "createAccessIntent", "null", "val", "createOpenDocumentTreeIntent", "null", "val", "isPrimary", "null", "val", "isRemovable", "null", "val", "isEmulated", "null", "val", "allowMassStorage", "null", "val", "getMaxFileSize", "null", "val", "getUserLabel", "null", "val", "isVisibleForWrite", "null", "val", "queryStatsForUid", "null", "val", "queryStatsForPackage", "null", "val", "queryExternalStatsForUser", "null", "val", "queryStatsForUser", "null", "val", "queryFreeBytes", "null", "val", "queryTotalBytes", "null", "val", "registerStorageStatsCallback", "null", "val", "unregisterStorageStatsCallback", "null", "val", "getAppBytes", "null", "val", "getDataBytes", "null", "val", "getCacheBytes", "null", "val", "getTotalBytes", "null", "val", "getAudioBytes", "null", "val", "getVideoBytes", "null", "val", "getImageBytes", "null", "val", "null", "val", "null", "val", "isDefaultPrimary", "null", "val", "getSysPath", "null", "val", "getMountFlags", "null", "val", "getMountUserId", "null", "val", "isMountedReadable", "null", "val", "isMountedWritable", "null", "val", "STORAGE_SERVICE", "null", "val", "STORAGE_STATS_SERVICE", "null", "val", "ACTION_MANAGE_STORAGE", "null", "val", "ACTION_CLEAR_APP_CACHE", "null", "val", "ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", "null", "val", "MEDIA_MOUNTED", "null", "val", "MEDIA_UNMOUNTED", "null", "val", "MEDIA_CHECKING", "null", "val", "MEDIA_REMOVED", "null", "val", "MEDIA_BAD_REMOVAL", "null", "val", "MEDIA_SHARED", "null", "val", "MEDIA_UNMOUNTABLE", "null", "val", "MEDIA_EJECTING", "null", "val", "MEDIA_MOUNTED_READ_ONLY", "null", "val", "MEDIA_NOFS", "null", "val", "TYPE_PUBLIC", "null", "val", "TYPE_PRIVATE", "null", "val", "TYPE_EMULATED", "null", "val", "TYPE_ASEC", "null", "val", "STATE_UNMOUNTED", "null", "val", "STATE_CHECKING", "null", "val", "STATE_MOUNTED", "null", "val", "STATE_MOUNTED_READ_ONLY", "null", "val", "STATE_FORMATTING", "null", "val", "STATE_EJECTING", "null", "val", "STATE_UNMOUNTABLE", "null", "val", "STATE_REMOVED", "null", "val", "STATE_BAD_REMOVAL", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "format", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: getStorageVolumes = null; val a1: getPrimaryStorageVolume = null; val a2: getStorageVolume = null; val a3: getAllocatableBytes = null; val a4: allocateBytes = null; val a5: isQuotaSupported = null; val a6: getCacheQuotaBytes = null; val a7: getCacheSizeBytes = null; val a8: registerStorageVolumeCallback = null; val a9: unregisterStorageVolumeCallback = null; val a10: getUuidForPath = null; val a11: isEncrypted = null; val a12: isFileEncrypted = null; val a13: mountObb = null; val a14: unmountObb = null; val a15: isObbMounted = null; val a16: getMountedObbPath = null; val a17: findPathForUuid = null; val a18: findUuidForPath = null; val a19: getBestVolumeDescription = null; val a20: getVolumeState = null; val a21: getPathFile = null; val a22: getFsUuid = null; val a23: getFsLabel = null; val a24: getMediaStoreVolumeName = null; val a25: createAccessIntent = null; val a26: createOpenDocumentTreeIntent = null; val a27: isPrimary = null; val a28: isRemovable = null; val a29: isEmulated = null; val a30: allowMassStorage = null; val a31: getMaxFileSize = null; val a32: getUserLabel = null; val a33: isVisibleForWrite = null; val a34: queryStatsForUid = null; val a35: queryStatsForPackage = null; val a36: queryExternalStatsForUser = null; val a37: queryStatsForUser = null; val a38: queryFreeBytes = null; val a39: queryTotalBytes = null; val a40: registerStorageStatsCallback = null; val a41: unregisterStorageStatsCallback = null; val a42: getAppBytes = null; val a43: getDataBytes = null; val a44: getCacheBytes = null; val a45: getTotalBytes = null; val a46: getAudioBytes = null; val a47: getVideoBytes = null; val a48: getImageBytes = null; val a49: isSd = null; val a50: isUsb = null; val a51: isDefaultPrimary = null; val a52: getSysPath = null; val a53: getMountFlags = null; val a54: getMountUserId = null; val a55: isMountedReadable = null; val a56: isMountedWritable = null; val a57: STORAGE_SERVICE = null; val a58: STORAGE_STATS_SERVICE = null; val a59: ACTION_MANAGE_STORAGE = null; val a60: ACTION_CLEAR_APP_CACHE = null; val a61: ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION = null; val a62: MEDIA_MOUNTED = null; val a63: MEDIA_UNMOUNTED = null; val a64: MEDIA_CHECKING = null; val a65: MEDIA_REMOVED = null; val a66: MEDIA_BAD_REMOVAL = null; val a67: MEDIA_SHARED = null; val a68: MEDIA_UNMOUNTABLE = null; val a69: MEDIA_EJECTING = null; val a70: MEDIA_MOUNTED_READ_ONLY = null; val a71: MEDIA_NOFS = null; val a72: TYPE_PUBLIC = null; val a73: TYPE_PRIVATE = null; val a74: TYPE_EMULATED = null; val a75: TYPE_ASEC = null; val a76: STATE_UNMOUNTED = null; val a77: STATE_CHECKING = null; val a78: STATE_MOUNTED = null; val a79: STATE_MOUNTED_READ_ONLY = null; val a80: STATE_FORMATTING = null; val a81: STATE_EJECTING = null; val a82: STATE_UNMOUNTABLE = null; val a83: STATE_REMOVED = null; val a84: STATE_BAD_REMOVAL = null; val a85: storage = null; val a86: volume = null; val a87: disk = null; val a88: quota = null; val a89: mount = null; val a90: unmount = null; val a91: eject = null; val a92: format = null; val a93: android = null; val a94: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: getStorageVolumes = null; val a1: getPrimaryStorageVolume = null; val a2: getStorageVolume = null; val a3: getAllocatableBytes = null; val a4: allocateBytes = null; val a5: isQuotaSupported = null; val a6: getCacheQuotaBytes = null; val a7: getCacheSizeBytes = null; val a8: registerStorageVolumeCallback = null; val a9: unregisterStorageVolumeCallback = null; val a10: getUuidForPath = null; val a11: isEncrypted = null; val a12: isFileEncrypted = null; val a13: mountObb = null; val a14: unmountObb = null; val a15: isObbMounted = null; val a16: getMountedObbPath = null; val a17: findPathForUuid = null; val a18: findUuidForPath = null; val a19: getBestVolumeDescription = null; val a20: getVolumeState = null; val a21: getPathFile = null; val a22: getFsUuid = null; val a23: getFsLabel = null; val a24: getMediaStoreVolumeName = null; val a25: createAccessIntent = null; val a26: createOpenDocumentTreeIntent = null; val a27: isPrimary = null; val a28: isRemovable = null; val a29: isEmulated = null; val a30: allowMassStorage = null; val a31: getMaxFileSize = null; val a32: getUserLabel = null; val a33: isVisibleForWrite = null; val a34: queryStatsForUid = null; val a35: queryStatsForPackage = null; val a36: queryExternalStatsForUser = null; val a37: queryStatsForUser = null; val a38: queryFreeBytes = null; val a39: queryTotalBytes = null; val a40: registerStorageStatsCallback = null; val a41: unregisterStorageStatsCallback = null; val a42: getAppBytes = null; val a43: getDataBytes = null; val a44: getCacheBytes = null; val a45: getTotalBytes = null; val a46: getAudioBytes = null; val a47: getVideoBytes = null; val a48: getImageBytes = null; val a49: isSd = null; val a50: isUsb = null; val a51: isDefaultPrimary = null; val a52: getSysPath = null; val a53: getMountFlags = null; val a54: getMountUserId = null; val a55: isMountedReadable = null; val a56: isMountedWritable = null; val a57: STORAGE_SERVICE = null; val a58: STORAGE_STATS_SERVICE = null; val a59: ACTION_MANAGE_STORAGE = null; val a60: ACTION_CLEAR_APP_CACHE = null; val a61: ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION = null; val a62: MEDIA_MOUNTED = null; val a63: MEDIA_UNMOUNTED = null; val a64: MEDIA_CHECKING = null; val a65: MEDIA_REMOVED = null; val a66: MEDIA_BAD_REMOVAL = null; val a67: MEDIA_SHARED = null; val a68: MEDIA_UNMOUNTABLE = null; val a69: MEDIA_EJECTING = null; val a70: MEDIA_MOUNTED_READ_ONLY = null; val a71: MEDIA_NOFS = null; val a72: TYPE_PUBLIC = null; val a73: TYPE_PRIVATE = null; val a74: TYPE_EMULATED = null; val a75: TYPE_ASEC = null; val a76: STATE_UNMOUNTED = null; val a77: STATE_CHECKING = null; val a78: STATE_MOUNTED = null; val a79: STATE_MOUNTED_READ_ONLY = null; val a80: STATE_FORMATTING = null; val a81: STATE_EJECTING = null; val a82: STATE_UNMOUNTABLE = null; val a83: STATE_REMOVED = null; val a84: STATE_BAD_REMOVAL = null; val a85: storage = null; val a86: volume = null; val a87: disk = null; val a88: quota = null; val a89: mount = null; val a90: unmount = null; val a91: eject = null; val a92: format = null; val a93: android = null; val a94: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun storagevolume391JsSwiftGroovyObjc() {
        // v0.1.391 storagevolume audit: JS window and StorageManager dye as before, Swift StorageManager stays plain, Groovy DiskInfo dyes, ObjC StorageManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "StorageManager", "const", "StorageEstimate", "const", "FileSystemDirectoryHandle", "const", "FileSystemFileHandle", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = StorageManager; const a1 = StorageEstimate; const a2 = FileSystemDirectoryHandle; const a3 = FileSystemFileHandle; const a4 = storage; const a5 = volume; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = StorageManager; const a1 = StorageEstimate; const a2 = FileSystemDirectoryHandle; const a3 = FileSystemFileHandle; const a4 = storage; const a5 = volume; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "StorageManager", "const", "StorageEstimate", "const", "FileSystemDirectoryHandle", "const", "FileSystemFileHandle", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = StorageManager; const a1 = StorageEstimate; const a2 = FileSystemDirectoryHandle; const a3 = FileSystemFileHandle; const a4 = storage; const a5 = volume; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = StorageManager; const a1 = StorageEstimate; const a2 = FileSystemDirectoryHandle; const a3 = FileSystemFileHandle; const a4 = storage; const a5 = volume; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "StorageManager", "let", "StorageEstimate", "let", "FileSystemDirectoryHandle", "let", "FileSystemFileHandle", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: StorageManager = x; let a1: StorageEstimate = x; let a2: FileSystemDirectoryHandle = x; let a3: FileSystemFileHandle = x; let a4: storage = x; let a5: volume = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: StorageManager = x; let a1: StorageEstimate = x; let a2: FileSystemDirectoryHandle = x; let a3: FileSystemFileHandle = x; let a4: storage = x; let a5: volume = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "StorageManager", "let", "StorageEstimate", "let", "FileSystemDirectoryHandle", "let", "FileSystemFileHandle", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: StorageManager = x; let a1: StorageEstimate = x; let a2: FileSystemDirectoryHandle = x; let a3: FileSystemFileHandle = x; let a4: storage = x; let a5: volume = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: StorageManager = x; let a1: StorageEstimate = x; let a2: FileSystemDirectoryHandle = x; let a3: FileSystemFileHandle = x; let a4: storage = x; let a5: volume = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "FileManager", "var", "URLResourceValues", "var", "volumeAvailableCapacity", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: StorageManager = x; var a1: StorageVolume = x; var a2: FileManager = x; var a3: URLResourceValues = x; var a4: volumeAvailableCapacity = x; var a5: storage = x; var a6: volume = x; var a7: foundation = x; var a8: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: StorageManager = x; var a1: StorageVolume = x; var a2: FileManager = x; var a3: URLResourceValues = x; var a4: volumeAvailableCapacity = x; var a5: storage = x; var a6: volume = x; var a7: foundation = x; var a8: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "FileManager", "var", "URLResourceValues", "var", "volumeAvailableCapacity", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: StorageManager = x; var a1: StorageVolume = x; var a2: FileManager = x; var a3: URLResourceValues = x; var a4: volumeAvailableCapacity = x; var a5: storage = x; var a6: volume = x; var a7: foundation = x; var a8: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: StorageManager = x; var a1: StorageVolume = x; var a2: FileManager = x; var a3: URLResourceValues = x; var a4: volumeAvailableCapacity = x; var a5: storage = x; var a6: volume = x; var a7: foundation = x; var a8: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("StorageManager", "null", "StorageVolume", "null", "StorageStatsManager", "null", "StorageStats", "null", "ExternalStorageStats", "null", "DiskInfo", "null", "VolumeInfo", "null", "VolumeRecord", "null", "StorageVolumeCallback", "null", "StorageStatsCallback", "null", "OnObbStateChangeListener", "null", "ObbInfo", "null", "IStorageManager", "null", "IStorageStatsManager", "null", "StorageManagerService", "null", "ExternalStorageService", "null", "StorageEventListener", "null", "MountService", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("StorageManager a0 = null; StorageVolume a1 = null; StorageStatsManager a2 = null; StorageStats a3 = null; ExternalStorageStats a4 = null; DiskInfo a5 = null; VolumeInfo a6 = null; VolumeRecord a7 = null; StorageVolumeCallback a8 = null; StorageStatsCallback a9 = null; OnObbStateChangeListener a10 = null; ObbInfo a11 = null; IStorageManager a12 = null; IStorageStatsManager a13 = null; StorageManagerService a14 = null; ExternalStorageService a15 = null; StorageEventListener a16 = null; MountService a17 = null; storage a18 = null; volume a19 = null; disk a20 = null; quota a21 = null; android a22 = null; androidx a23 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("StorageManager a0 = null; StorageVolume a1 = null; StorageStatsManager a2 = null; StorageStats a3 = null; ExternalStorageStats a4 = null; DiskInfo a5 = null; VolumeInfo a6 = null; VolumeRecord a7 = null; StorageVolumeCallback a8 = null; StorageStatsCallback a9 = null; OnObbStateChangeListener a10 = null; ObbInfo a11 = null; IStorageManager a12 = null; IStorageStatsManager a13 = null; StorageManagerService a14 = null; ExternalStorageService a15 = null; StorageEventListener a16 = null; MountService a17 = null; storage a18 = null; volume a19 = null; disk a20 = null; quota a21 = null; android a22 = null; androidx a23 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("getStorageVolumes", "null", "getPrimaryStorageVolume", "null", "getStorageVolume", "null", "getAllocatableBytes", "null", "allocateBytes", "null", "isQuotaSupported", "null", "getCacheQuotaBytes", "null", "getCacheSizeBytes", "null", "registerStorageVolumeCallback", "null", "unregisterStorageVolumeCallback", "null", "getUuidForPath", "null", "isEncrypted", "null", "isFileEncrypted", "null", "mountObb", "null", "unmountObb", "null", "isObbMounted", "null", "getMountedObbPath", "null", "findPathForUuid", "null", "findUuidForPath", "null", "getBestVolumeDescription", "null", "getVolumeState", "null", "getPathFile", "null", "getFsUuid", "null", "getFsLabel", "null", "getMediaStoreVolumeName", "null", "createAccessIntent", "null", "createOpenDocumentTreeIntent", "null", "isPrimary", "null", "isRemovable", "null", "isEmulated", "null", "allowMassStorage", "null", "getMaxFileSize", "null", "getUserLabel", "null", "isVisibleForWrite", "null", "queryStatsForUid", "null", "queryStatsForPackage", "null", "queryExternalStatsForUser", "null", "queryStatsForUser", "null", "queryFreeBytes", "null", "queryTotalBytes", "null", "registerStorageStatsCallback", "null", "unregisterStorageStatsCallback", "null", "getAppBytes", "null", "getDataBytes", "null", "getCacheBytes", "null", "getTotalBytes", "null", "getAudioBytes", "null", "getVideoBytes", "null", "getImageBytes", "null", "null", "null", "isDefaultPrimary", "null", "getSysPath", "null", "getMountFlags", "null", "getMountUserId", "null", "isMountedReadable", "null", "isMountedWritable", "null", "STORAGE_SERVICE", "null", "STORAGE_STATS_SERVICE", "null", "ACTION_MANAGE_STORAGE", "null", "ACTION_CLEAR_APP_CACHE", "null", "ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", "null", "MEDIA_MOUNTED", "null", "MEDIA_UNMOUNTED", "null", "MEDIA_CHECKING", "null", "MEDIA_REMOVED", "null", "MEDIA_BAD_REMOVAL", "null", "MEDIA_SHARED", "null", "MEDIA_UNMOUNTABLE", "null", "MEDIA_EJECTING", "null", "MEDIA_MOUNTED_READ_ONLY", "null", "MEDIA_NOFS", "null", "TYPE_PUBLIC", "null", "TYPE_PRIVATE", "null", "TYPE_EMULATED", "null", "TYPE_ASEC", "null", "STATE_UNMOUNTED", "null", "STATE_CHECKING", "null", "STATE_MOUNTED", "null", "STATE_MOUNTED_READ_ONLY", "null", "STATE_FORMATTING", "null", "STATE_EJECTING", "null", "STATE_UNMOUNTABLE", "null", "STATE_REMOVED", "null", "STATE_BAD_REMOVAL", "null", "null", "null", "null", "null", "null", "null", "null", "format", "null", "null", "null", "def", "true"),
            keywords("getStorageVolumes a0 = null; getPrimaryStorageVolume a1 = null; getStorageVolume a2 = null; getAllocatableBytes a3 = null; allocateBytes a4 = null; isQuotaSupported a5 = null; getCacheQuotaBytes a6 = null; getCacheSizeBytes a7 = null; registerStorageVolumeCallback a8 = null; unregisterStorageVolumeCallback a9 = null; getUuidForPath a10 = null; isEncrypted a11 = null; isFileEncrypted a12 = null; mountObb a13 = null; unmountObb a14 = null; isObbMounted a15 = null; getMountedObbPath a16 = null; findPathForUuid a17 = null; findUuidForPath a18 = null; getBestVolumeDescription a19 = null; getVolumeState a20 = null; getPathFile a21 = null; getFsUuid a22 = null; getFsLabel a23 = null; getMediaStoreVolumeName a24 = null; createAccessIntent a25 = null; createOpenDocumentTreeIntent a26 = null; isPrimary a27 = null; isRemovable a28 = null; isEmulated a29 = null; allowMassStorage a30 = null; getMaxFileSize a31 = null; getUserLabel a32 = null; isVisibleForWrite a33 = null; queryStatsForUid a34 = null; queryStatsForPackage a35 = null; queryExternalStatsForUser a36 = null; queryStatsForUser a37 = null; queryFreeBytes a38 = null; queryTotalBytes a39 = null; registerStorageStatsCallback a40 = null; unregisterStorageStatsCallback a41 = null; getAppBytes a42 = null; getDataBytes a43 = null; getCacheBytes a44 = null; getTotalBytes a45 = null; getAudioBytes a46 = null; getVideoBytes a47 = null; getImageBytes a48 = null; isSd a49 = null; isUsb a50 = null; isDefaultPrimary a51 = null; getSysPath a52 = null; getMountFlags a53 = null; getMountUserId a54 = null; isMountedReadable a55 = null; isMountedWritable a56 = null; STORAGE_SERVICE a57 = null; STORAGE_STATS_SERVICE a58 = null; ACTION_MANAGE_STORAGE a59 = null; ACTION_CLEAR_APP_CACHE a60 = null; ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION a61 = null; MEDIA_MOUNTED a62 = null; MEDIA_UNMOUNTED a63 = null; MEDIA_CHECKING a64 = null; MEDIA_REMOVED a65 = null; MEDIA_BAD_REMOVAL a66 = null; MEDIA_SHARED a67 = null; MEDIA_UNMOUNTABLE a68 = null; MEDIA_EJECTING a69 = null; MEDIA_MOUNTED_READ_ONLY a70 = null; MEDIA_NOFS a71 = null; TYPE_PUBLIC a72 = null; TYPE_PRIVATE a73 = null; TYPE_EMULATED a74 = null; TYPE_ASEC a75 = null; STATE_UNMOUNTED a76 = null; STATE_CHECKING a77 = null; STATE_MOUNTED a78 = null; STATE_MOUNTED_READ_ONLY a79 = null; STATE_FORMATTING a80 = null; STATE_EJECTING a81 = null; STATE_UNMOUNTABLE a82 = null; STATE_REMOVED a83 = null; STATE_BAD_REMOVAL a84 = null; storage a85 = null; volume a86 = null; disk a87 = null; quota a88 = null; mount a89 = null; unmount a90 = null; eject a91 = null; format a92 = null; android a93 = null; androidx a94 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("getStorageVolumes a0 = null; getPrimaryStorageVolume a1 = null; getStorageVolume a2 = null; getAllocatableBytes a3 = null; allocateBytes a4 = null; isQuotaSupported a5 = null; getCacheQuotaBytes a6 = null; getCacheSizeBytes a7 = null; registerStorageVolumeCallback a8 = null; unregisterStorageVolumeCallback a9 = null; getUuidForPath a10 = null; isEncrypted a11 = null; isFileEncrypted a12 = null; mountObb a13 = null; unmountObb a14 = null; isObbMounted a15 = null; getMountedObbPath a16 = null; findPathForUuid a17 = null; findUuidForPath a18 = null; getBestVolumeDescription a19 = null; getVolumeState a20 = null; getPathFile a21 = null; getFsUuid a22 = null; getFsLabel a23 = null; getMediaStoreVolumeName a24 = null; createAccessIntent a25 = null; createOpenDocumentTreeIntent a26 = null; isPrimary a27 = null; isRemovable a28 = null; isEmulated a29 = null; allowMassStorage a30 = null; getMaxFileSize a31 = null; getUserLabel a32 = null; isVisibleForWrite a33 = null; queryStatsForUid a34 = null; queryStatsForPackage a35 = null; queryExternalStatsForUser a36 = null; queryStatsForUser a37 = null; queryFreeBytes a38 = null; queryTotalBytes a39 = null; registerStorageStatsCallback a40 = null; unregisterStorageStatsCallback a41 = null; getAppBytes a42 = null; getDataBytes a43 = null; getCacheBytes a44 = null; getTotalBytes a45 = null; getAudioBytes a46 = null; getVideoBytes a47 = null; getImageBytes a48 = null; isSd a49 = null; isUsb a50 = null; isDefaultPrimary a51 = null; getSysPath a52 = null; getMountFlags a53 = null; getMountUserId a54 = null; isMountedReadable a55 = null; isMountedWritable a56 = null; STORAGE_SERVICE a57 = null; STORAGE_STATS_SERVICE a58 = null; ACTION_MANAGE_STORAGE a59 = null; ACTION_CLEAR_APP_CACHE a60 = null; ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION a61 = null; MEDIA_MOUNTED a62 = null; MEDIA_UNMOUNTED a63 = null; MEDIA_CHECKING a64 = null; MEDIA_REMOVED a65 = null; MEDIA_BAD_REMOVAL a66 = null; MEDIA_SHARED a67 = null; MEDIA_UNMOUNTABLE a68 = null; MEDIA_EJECTING a69 = null; MEDIA_MOUNTED_READ_ONLY a70 = null; MEDIA_NOFS a71 = null; TYPE_PUBLIC a72 = null; TYPE_PRIVATE a73 = null; TYPE_EMULATED a74 = null; TYPE_ASEC a75 = null; STATE_UNMOUNTED a76 = null; STATE_CHECKING a77 = null; STATE_MOUNTED a78 = null; STATE_MOUNTED_READ_ONLY a79 = null; STATE_FORMATTING a80 = null; STATE_EJECTING a81 = null; STATE_UNMOUNTABLE a82 = null; STATE_REMOVED a83 = null; STATE_BAD_REMOVAL a84 = null; storage a85 = null; volume a86 = null; disk a87 = null; quota a88 = null; mount a89 = null; unmount a90 = null; eject a91 = null; format a92 = null; android a93 = null; androidx a94 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "NSFileManager", "nil", "NSURL", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("StorageManager *a0 = nil; StorageVolume *a1 = nil; NSFileManager *a2 = nil; NSURL *a3 = nil; storage *a4 = nil; volume *a5 = nil; foundation *a6 = nil; uikit *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("StorageManager *a0 = nil; StorageVolume *a1 = nil; NSFileManager *a2 = nil; NSURL *a3 = nil; storage *a4 = nil; volume *a5 = nil; foundation *a6 = nil; uikit *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "NSFileManager", "nil", "NSURL", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("StorageManager *a0 = nil; StorageVolume *a1 = nil; NSFileManager *a2 = nil; NSURL *a3 = nil; storage *a4 = nil; volume *a5 = nil; foundation *a6 = nil; uikit *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("StorageManager *a0 = nil; StorageVolume *a1 = nil; NSFileManager *a2 = nil; NSURL *a3 = nil; storage *a4 = nil; volume *a5 = nil; foundation *a6 = nil; uikit *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun storagevolume391DartCsHtmlPythonConfirm() {
        // v0.1.391 storagevolume audit: Dart StorageManager stays plain, C# StorageManager stays plain and StorageFolder dyes as before; HTML data-storage and storagevolume dye as before, Python StorageManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: StorageManager = x; var a1: StorageVolume = x; var a2: getExternalStorageDirectory = x; var a3: getApplicationDocumentsDirectory = x; var a4: storage = x; var a5: volume = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: StorageManager = x; var a1: StorageVolume = x; var a2: getExternalStorageDirectory = x; var a3: getApplicationDocumentsDirectory = x; var a4: storage = x; var a5: volume = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: StorageManager = x; var a1: StorageVolume = x; var a2: getExternalStorageDirectory = x; var a3: getApplicationDocumentsDirectory = x; var a4: storage = x; var a5: volume = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: StorageManager = x; var a1: StorageVolume = x; var a2: getExternalStorageDirectory = x; var a3: getApplicationDocumentsDirectory = x; var a4: storage = x; var a5: volume = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "StorageFolder", "null", "StorageFile", "null", "ApplicationData", "null", "KnownFolders", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("StorageManager a0 = null; StorageFolder a1 = null; StorageFile a2 = null; ApplicationData a3 = null; KnownFolders a4 = null; storage a5 = null; volume a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("StorageManager a0 = null; StorageFolder a1 = null; StorageFile a2 = null; ApplicationData a3 = null; KnownFolders a4 = null; storage a5 = null; volume a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "StorageFolder", "null", "StorageFile", "null", "ApplicationData", "null", "KnownFolders", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("StorageManager a0 = null; StorageFolder a1 = null; StorageFile a2 = null; ApplicationData a3 = null; KnownFolders a4 = null; storage a5 = null; volume a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("StorageManager a0 = null; StorageFolder a1 = null; StorageFile a2 = null; ApplicationData a3 = null; KnownFolders a4 = null; storage a5 = null; volume a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-storage", "storagevolume", "</div", "<script", "</script"),
            keywords("<div data-storage=\"app\" storagevolume=\"x\"></div><script>const a = storage;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-storage=\"app\" storagevolume=\"x\"></div><script>const a = storage;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-storage", "storagevolume", "</div", "<script", "</script"),
            keywords("<div data-storage=\"app\" storagevolume=\"x\"></div><script>const a = storage;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-storage=\"app\" storagevolume=\"x\"></div><script>const a = storage;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = StorageManager\nb = StorageVolume\nc = StorageStatsManager\nd = storage\ne = volume\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = StorageManager\nb = StorageVolume\nc = StorageStatsManager\nd = storage\ne = volume\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = StorageManager\nb = StorageVolume\nc = StorageStatsManager\nd = storage\ne = volume\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = StorageManager\nb = StorageVolume\nc = StorageStatsManager\nd = storage\ne = volume\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: StorageManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: StorageManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 391\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 391\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 391\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 391\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = StorageManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = StorageManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 391; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 391; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 391\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 391\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 391\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 391\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 391; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 391; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 391; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 391; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: StorageManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: StorageManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 391\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 391\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 391\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 391\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = StorageManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = StorageManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 391; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 391; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 391\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 391\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 391\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 391\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 391; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 391; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 391; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 391; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("StorageManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("StorageManager true", SyntaxLanguage.PLAIN)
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
            keywords("StorageManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("StorageManager true", SyntaxLanguage.PLAIN)
        )
    }
}
