package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageDownloadDeepTest: downloaddeep audit tests
 * in v0.1.451 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageDownloadDeepTest {

    @Test
    fun downloaddeep451KotlinJavaScala() {
        // v0.1.451 downloaddeep audit: Kotlin setAllowedNetworkTypes and STATUS_SUCCESSFUL, Java setAllowedNetworkTypes, Scala setAllowedNetworkTypes, DownloadManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "DownloadManager", "val", "DownloadService", "val", "Download", "val", "setNotificationVisibility", "val", "VISIBILITY_HIDDEN", "val", "setRequiresCharging", "val", "setRequiresDeviceIdle", "val", "ACTION_DOWNLOAD_COMPLETE", "val", "ACTION_NOTIFICATION_CLICKED", "val", "ACTION_VIEW_DOWNLOADS", "val", "EXTRA_DOWNLOAD_ID", "val", "EXTRA_NOTIFICATION_CLICK_DOWNLOAD_IDS", "val", "INTENT_EXTRAS_SORT_BY_SIZE", "val", "setAllowedNetworkTypes", "val", "setAllowedOverMetered", "val", "setAllowedOverRoaming", "val", "setDestinationInExternalFilesDir", "val", "setDestinationInExternalPublicDir", "val", "setDestinationUri", "val", "setMimeType", "val", "addRequestHeader", "val", "setVisibleInDownloadsUi", "val", "setShowRunningNotification", "val", "allowScanningByMediaScanner", "val", "NETWORK_MOBILE", "val", "NETWORK_WIFI", "val", "VISIBILITY_VISIBLE", "val", "VISIBILITY_VISIBLE_NOTIFY_COMPLETED", "val", "VISIBILITY_VISIBLE_NOTIFY_ONLY_COMPLETION", "val", "setFilterById", "val", "setFilterByStatus", "val", "COLUMN_ID", "val", "COLUMN_TITLE", "val", "COLUMN_DESCRIPTION", "val", "COLUMN_URI", "val", "COLUMN_LOCAL_URI", "val", "COLUMN_LOCAL_FILENAME", "val", "COLUMN_MEDIA_TYPE", "val", "COLUMN_TOTAL_SIZE_BYTES", "val", "COLUMN_BYTES_DOWNLOADED_SO_FAR", "val", "COLUMN_LAST_MODIFIED_TIMESTAMP", "val", "COLUMN_STATUS", "val", "COLUMN_REASON", "val", "COLUMN_MEDIAPROVIDER_URI", "val", "getUriForDownloadedFile", "val", "getMimeTypeForDownloadedFile", "val", "openDownloadedFile", "val", "addCompletedDownload", "val", "getMaxBytesOverMobile", "val", "getRecommendedMaxBytesOverMobile", "val", "STATUS_PENDING", "val", "STATUS_RUNNING", "val", "STATUS_PAUSED", "val", "STATUS_SUCCESSFUL", "val", "STATUS_FAILED", "val", "ERROR_CANNOT_RESUME", "val", "ERROR_DEVICE_NOT_FOUND", "val", "ERROR_FILE_ALREADY_EXISTS", "val", "ERROR_FILE_ERROR", "val", "ERROR_HTTP_DATA_ERROR", "val", "ERROR_INSUFFICIENT_SPACE", "val", "ERROR_TOO_MANY_REDIRECTS", "val", "ERROR_UNHANDLED_HTTP_CODE", "val", "ERROR_UNKNOWN", "val", "PAUSED_QUEUED_FOR_WIFI", "val", "PAUSED_UNKNOWN", "val", "PAUSED_WAITING_FOR_NETWORK", "val", "PAUSED_WAITING_TO_RETRY", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: DownloadManager = x; val a1: DownloadService = x; val a2: Download = x; val a3: setNotificationVisibility = x; val a4: VISIBILITY_HIDDEN = x; val a5: setRequiresCharging = x; val a6: setRequiresDeviceIdle = x; val a7: ACTION_DOWNLOAD_COMPLETE = x; val a8: ACTION_NOTIFICATION_CLICKED = x; val a9: ACTION_VIEW_DOWNLOADS = x; val a10: EXTRA_DOWNLOAD_ID = x; val a11: EXTRA_NOTIFICATION_CLICK_DOWNLOAD_IDS = x; val a12: INTENT_EXTRAS_SORT_BY_SIZE = x; val a13: setAllowedNetworkTypes = x; val a14: setAllowedOverMetered = x; val a15: setAllowedOverRoaming = x; val a16: setDestinationInExternalFilesDir = x; val a17: setDestinationInExternalPublicDir = x; val a18: setDestinationUri = x; val a19: setMimeType = x; val a20: addRequestHeader = x; val a21: setVisibleInDownloadsUi = x; val a22: setShowRunningNotification = x; val a23: allowScanningByMediaScanner = x; val a24: NETWORK_MOBILE = x; val a25: NETWORK_WIFI = x; val a26: VISIBILITY_VISIBLE = x; val a27: VISIBILITY_VISIBLE_NOTIFY_COMPLETED = x; val a28: VISIBILITY_VISIBLE_NOTIFY_ONLY_COMPLETION = x; val a29: setFilterById = x; val a30: setFilterByStatus = x; val a31: COLUMN_ID = x; val a32: COLUMN_TITLE = x; val a33: COLUMN_DESCRIPTION = x; val a34: COLUMN_URI = x; val a35: COLUMN_LOCAL_URI = x; val a36: COLUMN_LOCAL_FILENAME = x; val a37: COLUMN_MEDIA_TYPE = x; val a38: COLUMN_TOTAL_SIZE_BYTES = x; val a39: COLUMN_BYTES_DOWNLOADED_SO_FAR = x; val a40: COLUMN_LAST_MODIFIED_TIMESTAMP = x; val a41: COLUMN_STATUS = x; val a42: COLUMN_REASON = x; val a43: COLUMN_MEDIAPROVIDER_URI = x; val a44: getUriForDownloadedFile = x; val a45: getMimeTypeForDownloadedFile = x; val a46: openDownloadedFile = x; val a47: addCompletedDownload = x; val a48: getMaxBytesOverMobile = x; val a49: getRecommendedMaxBytesOverMobile = x; val a50: STATUS_PENDING = x; val a51: STATUS_RUNNING = x; val a52: STATUS_PAUSED = x; val a53: STATUS_SUCCESSFUL = x; val a54: STATUS_FAILED = x; val a55: ERROR_CANNOT_RESUME = x; val a56: ERROR_DEVICE_NOT_FOUND = x; val a57: ERROR_FILE_ALREADY_EXISTS = x; val a58: ERROR_FILE_ERROR = x; val a59: ERROR_HTTP_DATA_ERROR = x; val a60: ERROR_INSUFFICIENT_SPACE = x; val a61: ERROR_TOO_MANY_REDIRECTS = x; val a62: ERROR_UNHANDLED_HTTP_CODE = x; val a63: ERROR_UNKNOWN = x; val a64: PAUSED_QUEUED_FOR_WIFI = x; val a65: PAUSED_UNKNOWN = x; val a66: PAUSED_WAITING_FOR_NETWORK = x; val a67: PAUSED_WAITING_TO_RETRY = x; val a68: download = x; val a69: downloads = x; val a70: android = x; val a71: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: DownloadManager = x; val a1: DownloadService = x; val a2: Download = x; val a3: setNotificationVisibility = x; val a4: VISIBILITY_HIDDEN = x; val a5: setRequiresCharging = x; val a6: setRequiresDeviceIdle = x; val a7: ACTION_DOWNLOAD_COMPLETE = x; val a8: ACTION_NOTIFICATION_CLICKED = x; val a9: ACTION_VIEW_DOWNLOADS = x; val a10: EXTRA_DOWNLOAD_ID = x; val a11: EXTRA_NOTIFICATION_CLICK_DOWNLOAD_IDS = x; val a12: INTENT_EXTRAS_SORT_BY_SIZE = x; val a13: setAllowedNetworkTypes = x; val a14: setAllowedOverMetered = x; val a15: setAllowedOverRoaming = x; val a16: setDestinationInExternalFilesDir = x; val a17: setDestinationInExternalPublicDir = x; val a18: setDestinationUri = x; val a19: setMimeType = x; val a20: addRequestHeader = x; val a21: setVisibleInDownloadsUi = x; val a22: setShowRunningNotification = x; val a23: allowScanningByMediaScanner = x; val a24: NETWORK_MOBILE = x; val a25: NETWORK_WIFI = x; val a26: VISIBILITY_VISIBLE = x; val a27: VISIBILITY_VISIBLE_NOTIFY_COMPLETED = x; val a28: VISIBILITY_VISIBLE_NOTIFY_ONLY_COMPLETION = x; val a29: setFilterById = x; val a30: setFilterByStatus = x; val a31: COLUMN_ID = x; val a32: COLUMN_TITLE = x; val a33: COLUMN_DESCRIPTION = x; val a34: COLUMN_URI = x; val a35: COLUMN_LOCAL_URI = x; val a36: COLUMN_LOCAL_FILENAME = x; val a37: COLUMN_MEDIA_TYPE = x; val a38: COLUMN_TOTAL_SIZE_BYTES = x; val a39: COLUMN_BYTES_DOWNLOADED_SO_FAR = x; val a40: COLUMN_LAST_MODIFIED_TIMESTAMP = x; val a41: COLUMN_STATUS = x; val a42: COLUMN_REASON = x; val a43: COLUMN_MEDIAPROVIDER_URI = x; val a44: getUriForDownloadedFile = x; val a45: getMimeTypeForDownloadedFile = x; val a46: openDownloadedFile = x; val a47: addCompletedDownload = x; val a48: getMaxBytesOverMobile = x; val a49: getRecommendedMaxBytesOverMobile = x; val a50: STATUS_PENDING = x; val a51: STATUS_RUNNING = x; val a52: STATUS_PAUSED = x; val a53: STATUS_SUCCESSFUL = x; val a54: STATUS_FAILED = x; val a55: ERROR_CANNOT_RESUME = x; val a56: ERROR_DEVICE_NOT_FOUND = x; val a57: ERROR_FILE_ALREADY_EXISTS = x; val a58: ERROR_FILE_ERROR = x; val a59: ERROR_HTTP_DATA_ERROR = x; val a60: ERROR_INSUFFICIENT_SPACE = x; val a61: ERROR_TOO_MANY_REDIRECTS = x; val a62: ERROR_UNHANDLED_HTTP_CODE = x; val a63: ERROR_UNKNOWN = x; val a64: PAUSED_QUEUED_FOR_WIFI = x; val a65: PAUSED_UNKNOWN = x; val a66: PAUSED_WAITING_FOR_NETWORK = x; val a67: PAUSED_WAITING_TO_RETRY = x; val a68: download = x; val a69: downloads = x; val a70: android = x; val a71: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: download = x; val a1: downloads = x; val a2: enqueue = x; val a3: remove = x; val a4: query = x; val a5: request = x; val a6: title = x; val a7: description = x; val a8: mimeType = x; val a9: cursor = x; val a10: android = x; val a11: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: download = x; val a1: downloads = x; val a2: enqueue = x; val a3: remove = x; val a4: query = x; val a5: request = x; val a6: title = x; val a7: description = x; val a8: mimeType = x; val a9: cursor = x; val a10: android = x; val a11: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("DownloadManager", "null", "DownloadService", "null", "Download", "null", "setNotificationVisibility", "null", "VISIBILITY_HIDDEN", "null", "setRequiresCharging", "null", "setRequiresDeviceIdle", "null", "ACTION_DOWNLOAD_COMPLETE", "null", "ACTION_NOTIFICATION_CLICKED", "null", "ACTION_VIEW_DOWNLOADS", "null", "EXTRA_DOWNLOAD_ID", "null", "EXTRA_NOTIFICATION_CLICK_DOWNLOAD_IDS", "null", "INTENT_EXTRAS_SORT_BY_SIZE", "null", "setAllowedNetworkTypes", "null", "setAllowedOverMetered", "null", "setAllowedOverRoaming", "null", "setDestinationInExternalFilesDir", "null", "setDestinationInExternalPublicDir", "null", "setDestinationUri", "null", "setMimeType", "null", "addRequestHeader", "null", "setVisibleInDownloadsUi", "null", "setShowRunningNotification", "null", "allowScanningByMediaScanner", "null", "NETWORK_MOBILE", "null", "NETWORK_WIFI", "null", "VISIBILITY_VISIBLE", "null", "VISIBILITY_VISIBLE_NOTIFY_COMPLETED", "null", "VISIBILITY_VISIBLE_NOTIFY_ONLY_COMPLETION", "null", "setFilterById", "null", "setFilterByStatus", "null", "COLUMN_ID", "null", "COLUMN_TITLE", "null", "COLUMN_DESCRIPTION", "null", "COLUMN_URI", "null", "COLUMN_LOCAL_URI", "null", "COLUMN_LOCAL_FILENAME", "null", "COLUMN_MEDIA_TYPE", "null", "COLUMN_TOTAL_SIZE_BYTES", "null", "COLUMN_BYTES_DOWNLOADED_SO_FAR", "null", "COLUMN_LAST_MODIFIED_TIMESTAMP", "null", "COLUMN_STATUS", "null", "COLUMN_REASON", "null", "COLUMN_MEDIAPROVIDER_URI", "null", "getUriForDownloadedFile", "null", "getMimeTypeForDownloadedFile", "null", "openDownloadedFile", "null", "addCompletedDownload", "null", "getMaxBytesOverMobile", "null", "getRecommendedMaxBytesOverMobile", "null", "STATUS_PENDING", "null", "STATUS_RUNNING", "null", "STATUS_PAUSED", "null", "STATUS_SUCCESSFUL", "null", "STATUS_FAILED", "null", "ERROR_CANNOT_RESUME", "null", "ERROR_DEVICE_NOT_FOUND", "null", "ERROR_FILE_ALREADY_EXISTS", "null", "ERROR_FILE_ERROR", "null", "ERROR_HTTP_DATA_ERROR", "null", "ERROR_INSUFFICIENT_SPACE", "null", "ERROR_TOO_MANY_REDIRECTS", "null", "ERROR_UNHANDLED_HTTP_CODE", "null", "ERROR_UNKNOWN", "null", "PAUSED_QUEUED_FOR_WIFI", "null", "PAUSED_UNKNOWN", "null", "PAUSED_WAITING_FOR_NETWORK", "null", "PAUSED_WAITING_TO_RETRY", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("DownloadManager a0 = null; DownloadService a1 = null; Download a2 = null; setNotificationVisibility a3 = null; VISIBILITY_HIDDEN a4 = null; setRequiresCharging a5 = null; setRequiresDeviceIdle a6 = null; ACTION_DOWNLOAD_COMPLETE a7 = null; ACTION_NOTIFICATION_CLICKED a8 = null; ACTION_VIEW_DOWNLOADS a9 = null; EXTRA_DOWNLOAD_ID a10 = null; EXTRA_NOTIFICATION_CLICK_DOWNLOAD_IDS a11 = null; INTENT_EXTRAS_SORT_BY_SIZE a12 = null; setAllowedNetworkTypes a13 = null; setAllowedOverMetered a14 = null; setAllowedOverRoaming a15 = null; setDestinationInExternalFilesDir a16 = null; setDestinationInExternalPublicDir a17 = null; setDestinationUri a18 = null; setMimeType a19 = null; addRequestHeader a20 = null; setVisibleInDownloadsUi a21 = null; setShowRunningNotification a22 = null; allowScanningByMediaScanner a23 = null; NETWORK_MOBILE a24 = null; NETWORK_WIFI a25 = null; VISIBILITY_VISIBLE a26 = null; VISIBILITY_VISIBLE_NOTIFY_COMPLETED a27 = null; VISIBILITY_VISIBLE_NOTIFY_ONLY_COMPLETION a28 = null; setFilterById a29 = null; setFilterByStatus a30 = null; COLUMN_ID a31 = null; COLUMN_TITLE a32 = null; COLUMN_DESCRIPTION a33 = null; COLUMN_URI a34 = null; COLUMN_LOCAL_URI a35 = null; COLUMN_LOCAL_FILENAME a36 = null; COLUMN_MEDIA_TYPE a37 = null; COLUMN_TOTAL_SIZE_BYTES a38 = null; COLUMN_BYTES_DOWNLOADED_SO_FAR a39 = null; COLUMN_LAST_MODIFIED_TIMESTAMP a40 = null; COLUMN_STATUS a41 = null; COLUMN_REASON a42 = null; COLUMN_MEDIAPROVIDER_URI a43 = null; getUriForDownloadedFile a44 = null; getMimeTypeForDownloadedFile a45 = null; openDownloadedFile a46 = null; addCompletedDownload a47 = null; getMaxBytesOverMobile a48 = null; getRecommendedMaxBytesOverMobile a49 = null; STATUS_PENDING a50 = null; STATUS_RUNNING a51 = null; STATUS_PAUSED a52 = null; STATUS_SUCCESSFUL a53 = null; STATUS_FAILED a54 = null; ERROR_CANNOT_RESUME a55 = null; ERROR_DEVICE_NOT_FOUND a56 = null; ERROR_FILE_ALREADY_EXISTS a57 = null; ERROR_FILE_ERROR a58 = null; ERROR_HTTP_DATA_ERROR a59 = null; ERROR_INSUFFICIENT_SPACE a60 = null; ERROR_TOO_MANY_REDIRECTS a61 = null; ERROR_UNHANDLED_HTTP_CODE a62 = null; ERROR_UNKNOWN a63 = null; PAUSED_QUEUED_FOR_WIFI a64 = null; PAUSED_UNKNOWN a65 = null; PAUSED_WAITING_FOR_NETWORK a66 = null; PAUSED_WAITING_TO_RETRY a67 = null; download a68 = null; downloads a69 = null; android a70 = null; androidx a71 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("DownloadManager a0 = null; DownloadService a1 = null; Download a2 = null; setNotificationVisibility a3 = null; VISIBILITY_HIDDEN a4 = null; setRequiresCharging a5 = null; setRequiresDeviceIdle a6 = null; ACTION_DOWNLOAD_COMPLETE a7 = null; ACTION_NOTIFICATION_CLICKED a8 = null; ACTION_VIEW_DOWNLOADS a9 = null; EXTRA_DOWNLOAD_ID a10 = null; EXTRA_NOTIFICATION_CLICK_DOWNLOAD_IDS a11 = null; INTENT_EXTRAS_SORT_BY_SIZE a12 = null; setAllowedNetworkTypes a13 = null; setAllowedOverMetered a14 = null; setAllowedOverRoaming a15 = null; setDestinationInExternalFilesDir a16 = null; setDestinationInExternalPublicDir a17 = null; setDestinationUri a18 = null; setMimeType a19 = null; addRequestHeader a20 = null; setVisibleInDownloadsUi a21 = null; setShowRunningNotification a22 = null; allowScanningByMediaScanner a23 = null; NETWORK_MOBILE a24 = null; NETWORK_WIFI a25 = null; VISIBILITY_VISIBLE a26 = null; VISIBILITY_VISIBLE_NOTIFY_COMPLETED a27 = null; VISIBILITY_VISIBLE_NOTIFY_ONLY_COMPLETION a28 = null; setFilterById a29 = null; setFilterByStatus a30 = null; COLUMN_ID a31 = null; COLUMN_TITLE a32 = null; COLUMN_DESCRIPTION a33 = null; COLUMN_URI a34 = null; COLUMN_LOCAL_URI a35 = null; COLUMN_LOCAL_FILENAME a36 = null; COLUMN_MEDIA_TYPE a37 = null; COLUMN_TOTAL_SIZE_BYTES a38 = null; COLUMN_BYTES_DOWNLOADED_SO_FAR a39 = null; COLUMN_LAST_MODIFIED_TIMESTAMP a40 = null; COLUMN_STATUS a41 = null; COLUMN_REASON a42 = null; COLUMN_MEDIAPROVIDER_URI a43 = null; getUriForDownloadedFile a44 = null; getMimeTypeForDownloadedFile a45 = null; openDownloadedFile a46 = null; addCompletedDownload a47 = null; getMaxBytesOverMobile a48 = null; getRecommendedMaxBytesOverMobile a49 = null; STATUS_PENDING a50 = null; STATUS_RUNNING a51 = null; STATUS_PAUSED a52 = null; STATUS_SUCCESSFUL a53 = null; STATUS_FAILED a54 = null; ERROR_CANNOT_RESUME a55 = null; ERROR_DEVICE_NOT_FOUND a56 = null; ERROR_FILE_ALREADY_EXISTS a57 = null; ERROR_FILE_ERROR a58 = null; ERROR_HTTP_DATA_ERROR a59 = null; ERROR_INSUFFICIENT_SPACE a60 = null; ERROR_TOO_MANY_REDIRECTS a61 = null; ERROR_UNHANDLED_HTTP_CODE a62 = null; ERROR_UNKNOWN a63 = null; PAUSED_QUEUED_FOR_WIFI a64 = null; PAUSED_UNKNOWN a65 = null; PAUSED_WAITING_FOR_NETWORK a66 = null; PAUSED_WAITING_TO_RETRY a67 = null; download a68 = null; downloads a69 = null; android a70 = null; androidx a71 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("download a0 = null; downloads a1 = null; enqueue a2 = null; remove a3 = null; query a4 = null; request a5 = null; title a6 = null; description a7 = null; mimeType a8 = null; cursor a9 = null; android a10 = null; androidx a11 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("download a0 = null; downloads a1 = null; enqueue a2 = null; remove a3 = null; query a4 = null; request a5 = null; title a6 = null; description a7 = null; mimeType a8 = null; cursor a9 = null; android a10 = null; androidx a11 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "DownloadManager", "null", "val", "DownloadService", "null", "val", "Download", "null", "val", "setNotificationVisibility", "null", "val", "VISIBILITY_HIDDEN", "null", "val", "setRequiresCharging", "null", "val", "setRequiresDeviceIdle", "null", "val", "ACTION_DOWNLOAD_COMPLETE", "null", "val", "ACTION_NOTIFICATION_CLICKED", "null", "val", "ACTION_VIEW_DOWNLOADS", "null", "val", "EXTRA_DOWNLOAD_ID", "null", "val", "EXTRA_NOTIFICATION_CLICK_DOWNLOAD_IDS", "null", "val", "INTENT_EXTRAS_SORT_BY_SIZE", "null", "val", "setAllowedNetworkTypes", "null", "val", "setAllowedOverMetered", "null", "val", "setAllowedOverRoaming", "null", "val", "setDestinationInExternalFilesDir", "null", "val", "setDestinationInExternalPublicDir", "null", "val", "setDestinationUri", "null", "val", "setMimeType", "null", "val", "addRequestHeader", "null", "val", "setVisibleInDownloadsUi", "null", "val", "setShowRunningNotification", "null", "val", "allowScanningByMediaScanner", "null", "val", "NETWORK_MOBILE", "null", "val", "NETWORK_WIFI", "null", "val", "VISIBILITY_VISIBLE", "null", "val", "VISIBILITY_VISIBLE_NOTIFY_COMPLETED", "null", "val", "VISIBILITY_VISIBLE_NOTIFY_ONLY_COMPLETION", "null", "val", "setFilterById", "null", "val", "setFilterByStatus", "null", "val", "COLUMN_ID", "null", "val", "COLUMN_TITLE", "null", "val", "COLUMN_DESCRIPTION", "null", "val", "COLUMN_URI", "null", "val", "COLUMN_LOCAL_URI", "null", "val", "COLUMN_LOCAL_FILENAME", "null", "val", "COLUMN_MEDIA_TYPE", "null", "val", "COLUMN_TOTAL_SIZE_BYTES", "null", "val", "COLUMN_BYTES_DOWNLOADED_SO_FAR", "null", "val", "COLUMN_LAST_MODIFIED_TIMESTAMP", "null", "val", "COLUMN_STATUS", "null", "val", "COLUMN_REASON", "null", "val", "COLUMN_MEDIAPROVIDER_URI", "null", "val", "getUriForDownloadedFile", "null", "val", "getMimeTypeForDownloadedFile", "null", "val", "openDownloadedFile", "null", "val", "addCompletedDownload", "null", "val", "getMaxBytesOverMobile", "null", "val", "getRecommendedMaxBytesOverMobile", "null", "val", "STATUS_PENDING", "null", "val", "STATUS_RUNNING", "null", "val", "STATUS_PAUSED", "null", "val", "STATUS_SUCCESSFUL", "null", "val", "STATUS_FAILED", "null", "val", "ERROR_CANNOT_RESUME", "null", "val", "ERROR_DEVICE_NOT_FOUND", "null", "val", "ERROR_FILE_ALREADY_EXISTS", "null", "val", "ERROR_FILE_ERROR", "null", "val", "ERROR_HTTP_DATA_ERROR", "null", "val", "ERROR_INSUFFICIENT_SPACE", "null", "val", "ERROR_TOO_MANY_REDIRECTS", "null", "val", "ERROR_UNHANDLED_HTTP_CODE", "null", "val", "ERROR_UNKNOWN", "null", "val", "PAUSED_QUEUED_FOR_WIFI", "null", "val", "PAUSED_UNKNOWN", "null", "val", "PAUSED_WAITING_FOR_NETWORK", "null", "val", "PAUSED_WAITING_TO_RETRY", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: DownloadManager = null; val a1: DownloadService = null; val a2: Download = null; val a3: setNotificationVisibility = null; val a4: VISIBILITY_HIDDEN = null; val a5: setRequiresCharging = null; val a6: setRequiresDeviceIdle = null; val a7: ACTION_DOWNLOAD_COMPLETE = null; val a8: ACTION_NOTIFICATION_CLICKED = null; val a9: ACTION_VIEW_DOWNLOADS = null; val a10: EXTRA_DOWNLOAD_ID = null; val a11: EXTRA_NOTIFICATION_CLICK_DOWNLOAD_IDS = null; val a12: INTENT_EXTRAS_SORT_BY_SIZE = null; val a13: setAllowedNetworkTypes = null; val a14: setAllowedOverMetered = null; val a15: setAllowedOverRoaming = null; val a16: setDestinationInExternalFilesDir = null; val a17: setDestinationInExternalPublicDir = null; val a18: setDestinationUri = null; val a19: setMimeType = null; val a20: addRequestHeader = null; val a21: setVisibleInDownloadsUi = null; val a22: setShowRunningNotification = null; val a23: allowScanningByMediaScanner = null; val a24: NETWORK_MOBILE = null; val a25: NETWORK_WIFI = null; val a26: VISIBILITY_VISIBLE = null; val a27: VISIBILITY_VISIBLE_NOTIFY_COMPLETED = null; val a28: VISIBILITY_VISIBLE_NOTIFY_ONLY_COMPLETION = null; val a29: setFilterById = null; val a30: setFilterByStatus = null; val a31: COLUMN_ID = null; val a32: COLUMN_TITLE = null; val a33: COLUMN_DESCRIPTION = null; val a34: COLUMN_URI = null; val a35: COLUMN_LOCAL_URI = null; val a36: COLUMN_LOCAL_FILENAME = null; val a37: COLUMN_MEDIA_TYPE = null; val a38: COLUMN_TOTAL_SIZE_BYTES = null; val a39: COLUMN_BYTES_DOWNLOADED_SO_FAR = null; val a40: COLUMN_LAST_MODIFIED_TIMESTAMP = null; val a41: COLUMN_STATUS = null; val a42: COLUMN_REASON = null; val a43: COLUMN_MEDIAPROVIDER_URI = null; val a44: getUriForDownloadedFile = null; val a45: getMimeTypeForDownloadedFile = null; val a46: openDownloadedFile = null; val a47: addCompletedDownload = null; val a48: getMaxBytesOverMobile = null; val a49: getRecommendedMaxBytesOverMobile = null; val a50: STATUS_PENDING = null; val a51: STATUS_RUNNING = null; val a52: STATUS_PAUSED = null; val a53: STATUS_SUCCESSFUL = null; val a54: STATUS_FAILED = null; val a55: ERROR_CANNOT_RESUME = null; val a56: ERROR_DEVICE_NOT_FOUND = null; val a57: ERROR_FILE_ALREADY_EXISTS = null; val a58: ERROR_FILE_ERROR = null; val a59: ERROR_HTTP_DATA_ERROR = null; val a60: ERROR_INSUFFICIENT_SPACE = null; val a61: ERROR_TOO_MANY_REDIRECTS = null; val a62: ERROR_UNHANDLED_HTTP_CODE = null; val a63: ERROR_UNKNOWN = null; val a64: PAUSED_QUEUED_FOR_WIFI = null; val a65: PAUSED_UNKNOWN = null; val a66: PAUSED_WAITING_FOR_NETWORK = null; val a67: PAUSED_WAITING_TO_RETRY = null; val a68: download = null; val a69: downloads = null; val a70: android = null; val a71: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: DownloadManager = null; val a1: DownloadService = null; val a2: Download = null; val a3: setNotificationVisibility = null; val a4: VISIBILITY_HIDDEN = null; val a5: setRequiresCharging = null; val a6: setRequiresDeviceIdle = null; val a7: ACTION_DOWNLOAD_COMPLETE = null; val a8: ACTION_NOTIFICATION_CLICKED = null; val a9: ACTION_VIEW_DOWNLOADS = null; val a10: EXTRA_DOWNLOAD_ID = null; val a11: EXTRA_NOTIFICATION_CLICK_DOWNLOAD_IDS = null; val a12: INTENT_EXTRAS_SORT_BY_SIZE = null; val a13: setAllowedNetworkTypes = null; val a14: setAllowedOverMetered = null; val a15: setAllowedOverRoaming = null; val a16: setDestinationInExternalFilesDir = null; val a17: setDestinationInExternalPublicDir = null; val a18: setDestinationUri = null; val a19: setMimeType = null; val a20: addRequestHeader = null; val a21: setVisibleInDownloadsUi = null; val a22: setShowRunningNotification = null; val a23: allowScanningByMediaScanner = null; val a24: NETWORK_MOBILE = null; val a25: NETWORK_WIFI = null; val a26: VISIBILITY_VISIBLE = null; val a27: VISIBILITY_VISIBLE_NOTIFY_COMPLETED = null; val a28: VISIBILITY_VISIBLE_NOTIFY_ONLY_COMPLETION = null; val a29: setFilterById = null; val a30: setFilterByStatus = null; val a31: COLUMN_ID = null; val a32: COLUMN_TITLE = null; val a33: COLUMN_DESCRIPTION = null; val a34: COLUMN_URI = null; val a35: COLUMN_LOCAL_URI = null; val a36: COLUMN_LOCAL_FILENAME = null; val a37: COLUMN_MEDIA_TYPE = null; val a38: COLUMN_TOTAL_SIZE_BYTES = null; val a39: COLUMN_BYTES_DOWNLOADED_SO_FAR = null; val a40: COLUMN_LAST_MODIFIED_TIMESTAMP = null; val a41: COLUMN_STATUS = null; val a42: COLUMN_REASON = null; val a43: COLUMN_MEDIAPROVIDER_URI = null; val a44: getUriForDownloadedFile = null; val a45: getMimeTypeForDownloadedFile = null; val a46: openDownloadedFile = null; val a47: addCompletedDownload = null; val a48: getMaxBytesOverMobile = null; val a49: getRecommendedMaxBytesOverMobile = null; val a50: STATUS_PENDING = null; val a51: STATUS_RUNNING = null; val a52: STATUS_PAUSED = null; val a53: STATUS_SUCCESSFUL = null; val a54: STATUS_FAILED = null; val a55: ERROR_CANNOT_RESUME = null; val a56: ERROR_DEVICE_NOT_FOUND = null; val a57: ERROR_FILE_ALREADY_EXISTS = null; val a58: ERROR_FILE_ERROR = null; val a59: ERROR_HTTP_DATA_ERROR = null; val a60: ERROR_INSUFFICIENT_SPACE = null; val a61: ERROR_TOO_MANY_REDIRECTS = null; val a62: ERROR_UNHANDLED_HTTP_CODE = null; val a63: ERROR_UNKNOWN = null; val a64: PAUSED_QUEUED_FOR_WIFI = null; val a65: PAUSED_UNKNOWN = null; val a66: PAUSED_WAITING_FOR_NETWORK = null; val a67: PAUSED_WAITING_TO_RETRY = null; val a68: download = null; val a69: downloads = null; val a70: android = null; val a71: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: download = null; val a1: downloads = null; val a2: enqueue = null; val a3: remove = null; val a4: query = null; val a5: request = null; val a6: title = null; val a7: description = null; val a8: mimeType = null; val a9: cursor = null; val a10: android = null; val a11: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: download = null; val a1: downloads = null; val a2: enqueue = null; val a3: remove = null; val a4: query = null; val a5: request = null; val a6: title = null; val a7: description = null; val a8: mimeType = null; val a9: cursor = null; val a10: android = null; val a11: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun downloaddeep451JsSwiftGroovyObjc() {
        // v0.1.451 downloaddeep audit: JS navigator and window dye as before, Swift URLSession dyes as before, Groovy setAllowedNetworkTypes dyes, ObjC NSURLSessionDownloadTask dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = download; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = download; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = download; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = download; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: download = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: download = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: download = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: download = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "URLSession", "var", "var", "var", "let", "true"),
            keywords("var a0: URLSession = x; var a1: URLSessionDownloadTask = x; var a2: foundation = x; var a3: download = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: URLSession = x; var a1: URLSessionDownloadTask = x; var a2: foundation = x; var a3: download = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "URLSession", "var", "var", "var", "let", "true"),
            keywords("var a0: URLSession = x; var a1: URLSessionDownloadTask = x; var a2: foundation = x; var a3: download = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: URLSession = x; var a1: URLSessionDownloadTask = x; var a2: foundation = x; var a3: download = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("DownloadManager", "null", "DownloadService", "null", "Download", "null", "setNotificationVisibility", "null", "VISIBILITY_HIDDEN", "null", "setRequiresCharging", "null", "setRequiresDeviceIdle", "null", "ACTION_DOWNLOAD_COMPLETE", "null", "ACTION_NOTIFICATION_CLICKED", "null", "ACTION_VIEW_DOWNLOADS", "null", "EXTRA_DOWNLOAD_ID", "null", "EXTRA_NOTIFICATION_CLICK_DOWNLOAD_IDS", "null", "INTENT_EXTRAS_SORT_BY_SIZE", "null", "setAllowedNetworkTypes", "null", "setAllowedOverMetered", "null", "setAllowedOverRoaming", "null", "setDestinationInExternalFilesDir", "null", "setDestinationInExternalPublicDir", "null", "setDestinationUri", "null", "setMimeType", "null", "addRequestHeader", "null", "setVisibleInDownloadsUi", "null", "setShowRunningNotification", "null", "allowScanningByMediaScanner", "null", "NETWORK_MOBILE", "null", "NETWORK_WIFI", "null", "VISIBILITY_VISIBLE", "null", "VISIBILITY_VISIBLE_NOTIFY_COMPLETED", "null", "VISIBILITY_VISIBLE_NOTIFY_ONLY_COMPLETION", "null", "setFilterById", "null", "setFilterByStatus", "null", "COLUMN_ID", "null", "COLUMN_TITLE", "null", "COLUMN_DESCRIPTION", "null", "COLUMN_URI", "null", "COLUMN_LOCAL_URI", "null", "COLUMN_LOCAL_FILENAME", "null", "COLUMN_MEDIA_TYPE", "null", "COLUMN_TOTAL_SIZE_BYTES", "null", "COLUMN_BYTES_DOWNLOADED_SO_FAR", "null", "COLUMN_LAST_MODIFIED_TIMESTAMP", "null", "COLUMN_STATUS", "null", "COLUMN_REASON", "null", "COLUMN_MEDIAPROVIDER_URI", "null", "getUriForDownloadedFile", "null", "getMimeTypeForDownloadedFile", "null", "openDownloadedFile", "null", "addCompletedDownload", "null", "getMaxBytesOverMobile", "null", "getRecommendedMaxBytesOverMobile", "null", "STATUS_PENDING", "null", "STATUS_RUNNING", "null", "STATUS_PAUSED", "null", "STATUS_SUCCESSFUL", "null", "STATUS_FAILED", "null", "ERROR_CANNOT_RESUME", "null", "ERROR_DEVICE_NOT_FOUND", "null", "ERROR_FILE_ALREADY_EXISTS", "null", "ERROR_FILE_ERROR", "null", "ERROR_HTTP_DATA_ERROR", "null", "ERROR_INSUFFICIENT_SPACE", "null", "ERROR_TOO_MANY_REDIRECTS", "null", "ERROR_UNHANDLED_HTTP_CODE", "null", "ERROR_UNKNOWN", "null", "PAUSED_QUEUED_FOR_WIFI", "null", "PAUSED_UNKNOWN", "null", "PAUSED_WAITING_FOR_NETWORK", "null", "PAUSED_WAITING_TO_RETRY", "null", "null", "null", "null", "null", "def", "true"),
            keywords("DownloadManager a0 = null; DownloadService a1 = null; Download a2 = null; setNotificationVisibility a3 = null; VISIBILITY_HIDDEN a4 = null; setRequiresCharging a5 = null; setRequiresDeviceIdle a6 = null; ACTION_DOWNLOAD_COMPLETE a7 = null; ACTION_NOTIFICATION_CLICKED a8 = null; ACTION_VIEW_DOWNLOADS a9 = null; EXTRA_DOWNLOAD_ID a10 = null; EXTRA_NOTIFICATION_CLICK_DOWNLOAD_IDS a11 = null; INTENT_EXTRAS_SORT_BY_SIZE a12 = null; setAllowedNetworkTypes a13 = null; setAllowedOverMetered a14 = null; setAllowedOverRoaming a15 = null; setDestinationInExternalFilesDir a16 = null; setDestinationInExternalPublicDir a17 = null; setDestinationUri a18 = null; setMimeType a19 = null; addRequestHeader a20 = null; setVisibleInDownloadsUi a21 = null; setShowRunningNotification a22 = null; allowScanningByMediaScanner a23 = null; NETWORK_MOBILE a24 = null; NETWORK_WIFI a25 = null; VISIBILITY_VISIBLE a26 = null; VISIBILITY_VISIBLE_NOTIFY_COMPLETED a27 = null; VISIBILITY_VISIBLE_NOTIFY_ONLY_COMPLETION a28 = null; setFilterById a29 = null; setFilterByStatus a30 = null; COLUMN_ID a31 = null; COLUMN_TITLE a32 = null; COLUMN_DESCRIPTION a33 = null; COLUMN_URI a34 = null; COLUMN_LOCAL_URI a35 = null; COLUMN_LOCAL_FILENAME a36 = null; COLUMN_MEDIA_TYPE a37 = null; COLUMN_TOTAL_SIZE_BYTES a38 = null; COLUMN_BYTES_DOWNLOADED_SO_FAR a39 = null; COLUMN_LAST_MODIFIED_TIMESTAMP a40 = null; COLUMN_STATUS a41 = null; COLUMN_REASON a42 = null; COLUMN_MEDIAPROVIDER_URI a43 = null; getUriForDownloadedFile a44 = null; getMimeTypeForDownloadedFile a45 = null; openDownloadedFile a46 = null; addCompletedDownload a47 = null; getMaxBytesOverMobile a48 = null; getRecommendedMaxBytesOverMobile a49 = null; STATUS_PENDING a50 = null; STATUS_RUNNING a51 = null; STATUS_PAUSED a52 = null; STATUS_SUCCESSFUL a53 = null; STATUS_FAILED a54 = null; ERROR_CANNOT_RESUME a55 = null; ERROR_DEVICE_NOT_FOUND a56 = null; ERROR_FILE_ALREADY_EXISTS a57 = null; ERROR_FILE_ERROR a58 = null; ERROR_HTTP_DATA_ERROR a59 = null; ERROR_INSUFFICIENT_SPACE a60 = null; ERROR_TOO_MANY_REDIRECTS a61 = null; ERROR_UNHANDLED_HTTP_CODE a62 = null; ERROR_UNKNOWN a63 = null; PAUSED_QUEUED_FOR_WIFI a64 = null; PAUSED_UNKNOWN a65 = null; PAUSED_WAITING_FOR_NETWORK a66 = null; PAUSED_WAITING_TO_RETRY a67 = null; download a68 = null; downloads a69 = null; android a70 = null; androidx a71 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("DownloadManager a0 = null; DownloadService a1 = null; Download a2 = null; setNotificationVisibility a3 = null; VISIBILITY_HIDDEN a4 = null; setRequiresCharging a5 = null; setRequiresDeviceIdle a6 = null; ACTION_DOWNLOAD_COMPLETE a7 = null; ACTION_NOTIFICATION_CLICKED a8 = null; ACTION_VIEW_DOWNLOADS a9 = null; EXTRA_DOWNLOAD_ID a10 = null; EXTRA_NOTIFICATION_CLICK_DOWNLOAD_IDS a11 = null; INTENT_EXTRAS_SORT_BY_SIZE a12 = null; setAllowedNetworkTypes a13 = null; setAllowedOverMetered a14 = null; setAllowedOverRoaming a15 = null; setDestinationInExternalFilesDir a16 = null; setDestinationInExternalPublicDir a17 = null; setDestinationUri a18 = null; setMimeType a19 = null; addRequestHeader a20 = null; setVisibleInDownloadsUi a21 = null; setShowRunningNotification a22 = null; allowScanningByMediaScanner a23 = null; NETWORK_MOBILE a24 = null; NETWORK_WIFI a25 = null; VISIBILITY_VISIBLE a26 = null; VISIBILITY_VISIBLE_NOTIFY_COMPLETED a27 = null; VISIBILITY_VISIBLE_NOTIFY_ONLY_COMPLETION a28 = null; setFilterById a29 = null; setFilterByStatus a30 = null; COLUMN_ID a31 = null; COLUMN_TITLE a32 = null; COLUMN_DESCRIPTION a33 = null; COLUMN_URI a34 = null; COLUMN_LOCAL_URI a35 = null; COLUMN_LOCAL_FILENAME a36 = null; COLUMN_MEDIA_TYPE a37 = null; COLUMN_TOTAL_SIZE_BYTES a38 = null; COLUMN_BYTES_DOWNLOADED_SO_FAR a39 = null; COLUMN_LAST_MODIFIED_TIMESTAMP a40 = null; COLUMN_STATUS a41 = null; COLUMN_REASON a42 = null; COLUMN_MEDIAPROVIDER_URI a43 = null; getUriForDownloadedFile a44 = null; getMimeTypeForDownloadedFile a45 = null; openDownloadedFile a46 = null; addCompletedDownload a47 = null; getMaxBytesOverMobile a48 = null; getRecommendedMaxBytesOverMobile a49 = null; STATUS_PENDING a50 = null; STATUS_RUNNING a51 = null; STATUS_PAUSED a52 = null; STATUS_SUCCESSFUL a53 = null; STATUS_FAILED a54 = null; ERROR_CANNOT_RESUME a55 = null; ERROR_DEVICE_NOT_FOUND a56 = null; ERROR_FILE_ALREADY_EXISTS a57 = null; ERROR_FILE_ERROR a58 = null; ERROR_HTTP_DATA_ERROR a59 = null; ERROR_INSUFFICIENT_SPACE a60 = null; ERROR_TOO_MANY_REDIRECTS a61 = null; ERROR_UNHANDLED_HTTP_CODE a62 = null; ERROR_UNKNOWN a63 = null; PAUSED_QUEUED_FOR_WIFI a64 = null; PAUSED_UNKNOWN a65 = null; PAUSED_WAITING_FOR_NETWORK a66 = null; PAUSED_WAITING_TO_RETRY a67 = null; download a68 = null; downloads a69 = null; android a70 = null; androidx a71 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("download a0 = null; downloads a1 = null; enqueue a2 = null; remove a3 = null; query a4 = null; request a5 = null; title a6 = null; description a7 = null; mimeType a8 = null; cursor a9 = null; android a10 = null; androidx a11 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("download a0 = null; downloads a1 = null; enqueue a2 = null; remove a3 = null; query a4 = null; request a5 = null; title a6 = null; description a7 = null; mimeType a8 = null; cursor a9 = null; android a10 = null; androidx a11 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("NSURLSessionDownloadTask", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NSURLSessionDownloadTask *a0 = nil; foundation *a1 = nil; download *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NSURLSessionDownloadTask *a0 = nil; foundation *a1 = nil; download *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("NSURLSessionDownloadTask", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NSURLSessionDownloadTask *a0 = nil; foundation *a1 = nil; download *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NSURLSessionDownloadTask *a0 = nil; foundation *a1 = nil; download *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun downloaddeep451DartCsHtmlPythonConfirm() {
        // v0.1.450 flashdeep audit: Dart ImagePicker dyes as before, C# FileOpenPicker dyes as before; HTML data-download dyes as before, Python torch stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "var", "true"),
            keywords("var a0: FlutterDownloader = x; var a1: download = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: FlutterDownloader = x; var a1: download = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "true"),
            keywords("var a0: FlutterDownloader = x; var a1: download = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: FlutterDownloader = x; var a1: download = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("BackgroundDownloader", "null", "null", "null", "null", "bool", "true"),
            keywords("BackgroundDownloader a0 = null; windows a1 = null; system a2 = null; download a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("BackgroundDownloader a0 = null; windows a1 = null; system a2 = null; download a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("BackgroundDownloader", "null", "null", "null", "null", "bool", "true"),
            keywords("BackgroundDownloader a0 = null; windows a1 = null; system a2 = null; download a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("BackgroundDownloader a0 = null; windows a1 = null; system a2 = null; download a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-download", "download", "</div", "<script", "</script"),
            keywords("<div data-download=\"secret\" download=\"x\"></div><script>const a = download;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-download=\"secret\" download=\"x\"></div><script>const a = download;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-download", "download", "</div", "<script", "</script"),
            keywords("<div data-download=\"secret\" download=\"x\"></div><script>const a = download;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-download=\"secret\" download=\"x\"></div><script>const a = download;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = DownloadManager\nb = download\nc = STATUS_SUCCESSFUL\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = DownloadManager\nb = download\nc = STATUS_SUCCESSFUL\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = DownloadManager\nb = download\nc = STATUS_SUCCESSFUL\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = DownloadManager\nb = download\nc = STATUS_SUCCESSFUL\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: DownloadDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: DownloadDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 451\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 451\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 451\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 451\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = DownloadDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = DownloadDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 451; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 451; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 451\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 451\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 451\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 451\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 451; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 451; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 451; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 451; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: DownloadDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: DownloadDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 451\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 451\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 451\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 451\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = DownloadDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = DownloadDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 451; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 451; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 451\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 451\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 451\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 451\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 451; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 451; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 451; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 451; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("DownloadDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("DownloadDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("DownloadDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("DownloadDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
