package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageNotifListenerTest: notification-listener
 * and ranking audit tests in v0.1.379 (SyntaxLanguageTest
 * hit the JVM class-size limit in CI in v0.1.319, so new
 * audit tests live in their own class). */
class SyntaxLanguageNotifListenerTest {

    @Test
    fun notiflistener379KotlinJavaScala() {
        // v0.1.379 notiflistener audit: Kotlin RankingMap and onNotificationPosted, Java RankingMap and BIND_NOTIFICATION_LISTENER_SERVICE, Scala RankingMap, NotificationListenerService dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "NotificationListenerService", "val", "StatusBarNotification", "val", "RankingMap", "val", "NotificationManager", "val", "Notification", "val", "NotificationChannel", "val", "NotificationChannelGroup", "val", "NotificationCompat", "val", "NotificationManagerCompat", "val", "val", "onNotificationPosted", "val", "onNotificationRemoved", "val", "onNotificationRankingUpdate", "val", "onListenerConnected", "val", "onListenerDisconnected", "val", "onNotificationChannelModified", "val", "onNotificationChannelGroupModified", "val", "onInterruptionFilterChanged", "val", "onListenerHintsChanged", "val", "getActiveNotifications", "val", "getSnoozedNotifications", "val", "getCurrentRanking", "val", "cancelNotification", "val", "cancelAllNotifications", "val", "snoozeNotification", "val", "requestListenerHints", "val", "requestRebind", "val", "requestUnbind", "val", "getNotificationChannel", "val", "getNotificationChannels", "val", "getNotificationChannelGroups", "val", "updateNotificationChannelFromPrivilegedListener", "val", "val", "BIND_NOTIFICATION_LISTENER_SERVICE", "val", "ACTION_NOTIFICATION_LISTENER_SETTINGS", "val", "ACTION_NOTIFICATION_LISTENER_DETAIL_SETTINGS", "val", "val", "val", "SERVICE_INTERFACE", "val", "HINT_HOST_DISABLE_EFFECTS", "val", "HINT_HOST_DISABLE_CALL_EFFECTS", "val", "HINT_HOST_DISABLE_NOTIFICATION_EFFECTS", "val", "val", "REASON_CLICK", "val", "REASON_CANCEL", "val", "REASON_CANCEL_ALL", "val", "REASON_ERROR", "val", "REASON_PACKAGE_CHANGED", "val", "REASON_USER_STOPPED", "val", "REASON_PACKAGE_BANNED", "val", "REASON_APP_CANCEL", "val", "REASON_APP_CANCEL_ALL", "val", "REASON_LISTENER_CANCEL", "val", "REASON_LISTENER_CANCEL_ALL", "val", "REASON_GROUP_SUMMARY_CANCELED", "val", "REASON_GROUP_OPTIMIZATION", "val", "REASON_PACKAGE_SUSPENDED", "val", "REASON_PROFILE_TURNED_OFF", "val", "REASON_UNAUTOBUNDLED", "val", "REASON_CHANNEL_BANNED", "val", "REASON_SNOOZED", "val", "REASON_TIMEOUT", "val", "REASON_CHANNEL_REMOVED", "val", "REASON_CLEAR_DATA", "val", "REASON_ASSISTANT_CANCEL", "val", "SUPPRESSED_EFFECT_SCREEN_OFF", "val", "SUPPRESSED_EFFECT_SCREEN_ON", "val", "SUPPRESSED_EFFECT_STATUS_BAR", "val", "SUPPRESSED_EFFECT_PEEK", "val", "SUPPRESSED_EFFECT_AMBIENT", "val", "SUPPRESSED_EFFECT_NOTIFICATION_LIST", "val", "SUPPRESSED_EFFECT_BADGE", "val", "SUPPRESSED_EFFECT_LIGHTS", "val", "SUPPRESSED_EFFECTS_ALL", "val", "INTERRUPTION_FILTER_NONE", "val", "INTERRUPTION_FILTER_PRIORITY", "val", "INTERRUPTION_FILTER_ALL", "val", "INTERRUPTION_FILTER_ALARMS", "val", "INTERRUPTION_FILTER_UNKNOWN", "val", "val", "getImportance", "val", "getImportanceExplanation", "val", "val", "getOverrideGroupKey", "val", "getVisibilityOverride", "val", "getSuppressedVisualEffects", "val", "getLastAudiblyAlertedMillis", "val", "getUserSentiment", "val", "isAmbient", "val", "getRankingAdjustment", "val", "canShowBadge", "val", "getSmartActions", "val", "getPackageName", "val", "val", "val", "getPostTime", "val", "isClearable", "val", "val", "val", "getUid", "val", "getInitialPid", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: NotificationListenerService = x; val a1: StatusBarNotification = x; val a2: RankingMap = x; val a3: NotificationManager = x; val a4: Notification = x; val a5: NotificationChannel = x; val a6: NotificationChannelGroup = x; val a7: NotificationCompat = x; val a8: NotificationManagerCompat = x; val a9: Ranking = x; val a10: onNotificationPosted = x; val a11: onNotificationRemoved = x; val a12: onNotificationRankingUpdate = x; val a13: onListenerConnected = x; val a14: onListenerDisconnected = x; val a15: onNotificationChannelModified = x; val a16: onNotificationChannelGroupModified = x; val a17: onInterruptionFilterChanged = x; val a18: onListenerHintsChanged = x; val a19: getActiveNotifications = x; val a20: getSnoozedNotifications = x; val a21: getCurrentRanking = x; val a22: cancelNotification = x; val a23: cancelAllNotifications = x; val a24: snoozeNotification = x; val a25: requestListenerHints = x; val a26: requestRebind = x; val a27: requestUnbind = x; val a28: getNotificationChannel = x; val a29: getNotificationChannels = x; val a30: getNotificationChannelGroups = x; val a31: updateNotificationChannelFromPrivilegedListener = x; val a32: migrateNotificationFilter = x; val a33: BIND_NOTIFICATION_LISTENER_SERVICE = x; val a34: ACTION_NOTIFICATION_LISTENER_SETTINGS = x; val a35: ACTION_NOTIFICATION_LISTENER_DETAIL_SETTINGS = x; val a36: ACTION_NOTIFICATION_POLICY_ACCESS_DETAIL_SETTINGS = x; val a37: EXTRA_NOTIFICATION_LISTENER_FILTER_TYPES = x; val a38: SERVICE_INTERFACE = x; val a39: HINT_HOST_DISABLE_EFFECTS = x; val a40: HINT_HOST_DISABLE_CALL_EFFECTS = x; val a41: HINT_HOST_DISABLE_NOTIFICATION_EFFECTS = x; val a42: HINT_HOST_DISABLE_THUMBNAIL_EFFECTS = x; val a43: REASON_CLICK = x; val a44: REASON_CANCEL = x; val a45: REASON_CANCEL_ALL = x; val a46: REASON_ERROR = x; val a47: REASON_PACKAGE_CHANGED = x; val a48: REASON_USER_STOPPED = x; val a49: REASON_PACKAGE_BANNED = x; val a50: REASON_APP_CANCEL = x; val a51: REASON_APP_CANCEL_ALL = x; val a52: REASON_LISTENER_CANCEL = x; val a53: REASON_LISTENER_CANCEL_ALL = x; val a54: REASON_GROUP_SUMMARY_CANCELED = x; val a55: REASON_GROUP_OPTIMIZATION = x; val a56: REASON_PACKAGE_SUSPENDED = x; val a57: REASON_PROFILE_TURNED_OFF = x; val a58: REASON_UNAUTOBUNDLED = x; val a59: REASON_CHANNEL_BANNED = x; val a60: REASON_SNOOZED = x; val a61: REASON_TIMEOUT = x; val a62: REASON_CHANNEL_REMOVED = x; val a63: REASON_CLEAR_DATA = x; val a64: REASON_ASSISTANT_CANCEL = x; val a65: SUPPRESSED_EFFECT_SCREEN_OFF = x; val a66: SUPPRESSED_EFFECT_SCREEN_ON = x; val a67: SUPPRESSED_EFFECT_STATUS_BAR = x; val a68: SUPPRESSED_EFFECT_PEEK = x; val a69: SUPPRESSED_EFFECT_AMBIENT = x; val a70: SUPPRESSED_EFFECT_NOTIFICATION_LIST = x; val a71: SUPPRESSED_EFFECT_BADGE = x; val a72: SUPPRESSED_EFFECT_LIGHTS = x; val a73: SUPPRESSED_EFFECTS_ALL = x; val a74: INTERRUPTION_FILTER_NONE = x; val a75: INTERRUPTION_FILTER_PRIORITY = x; val a76: INTERRUPTION_FILTER_ALL = x; val a77: INTERRUPTION_FILTER_ALARMS = x; val a78: INTERRUPTION_FILTER_UNKNOWN = x; val a79: getRank = x; val a80: getImportance = x; val a81: getImportanceExplanation = x; val a82: getChannel = x; val a83: getOverrideGroupKey = x; val a84: getVisibilityOverride = x; val a85: getSuppressedVisualEffects = x; val a86: getLastAudiblyAlertedMillis = x; val a87: getUserSentiment = x; val a88: isAmbient = x; val a89: getRankingAdjustment = x; val a90: canShowBadge = x; val a91: getSmartActions = x; val a92: getPackageName = x; val a93: getKey = x; val a94: getGroupKey = x; val a95: getPostTime = x; val a96: isClearable = x; val a97: isOngoing = x; val a98: getUser = x; val a99: getUid = x; val a100: getInitialPid = x; val a101: isGroup = x; val a102: getNotification = x; val a103: getId = x; val a104: getTag = x; val a105: notification = x; val a106: ranking = x; val a107: listener = x; val a108: statusBar = x; val a109: NotificationListener = x; val a110: RankingListener = x; val a111: android = x; val a112: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: NotificationListenerService = x; val a1: StatusBarNotification = x; val a2: RankingMap = x; val a3: NotificationManager = x; val a4: Notification = x; val a5: NotificationChannel = x; val a6: NotificationChannelGroup = x; val a7: NotificationCompat = x; val a8: NotificationManagerCompat = x; val a9: Ranking = x; val a10: onNotificationPosted = x; val a11: onNotificationRemoved = x; val a12: onNotificationRankingUpdate = x; val a13: onListenerConnected = x; val a14: onListenerDisconnected = x; val a15: onNotificationChannelModified = x; val a16: onNotificationChannelGroupModified = x; val a17: onInterruptionFilterChanged = x; val a18: onListenerHintsChanged = x; val a19: getActiveNotifications = x; val a20: getSnoozedNotifications = x; val a21: getCurrentRanking = x; val a22: cancelNotification = x; val a23: cancelAllNotifications = x; val a24: snoozeNotification = x; val a25: requestListenerHints = x; val a26: requestRebind = x; val a27: requestUnbind = x; val a28: getNotificationChannel = x; val a29: getNotificationChannels = x; val a30: getNotificationChannelGroups = x; val a31: updateNotificationChannelFromPrivilegedListener = x; val a32: migrateNotificationFilter = x; val a33: BIND_NOTIFICATION_LISTENER_SERVICE = x; val a34: ACTION_NOTIFICATION_LISTENER_SETTINGS = x; val a35: ACTION_NOTIFICATION_LISTENER_DETAIL_SETTINGS = x; val a36: ACTION_NOTIFICATION_POLICY_ACCESS_DETAIL_SETTINGS = x; val a37: EXTRA_NOTIFICATION_LISTENER_FILTER_TYPES = x; val a38: SERVICE_INTERFACE = x; val a39: HINT_HOST_DISABLE_EFFECTS = x; val a40: HINT_HOST_DISABLE_CALL_EFFECTS = x; val a41: HINT_HOST_DISABLE_NOTIFICATION_EFFECTS = x; val a42: HINT_HOST_DISABLE_THUMBNAIL_EFFECTS = x; val a43: REASON_CLICK = x; val a44: REASON_CANCEL = x; val a45: REASON_CANCEL_ALL = x; val a46: REASON_ERROR = x; val a47: REASON_PACKAGE_CHANGED = x; val a48: REASON_USER_STOPPED = x; val a49: REASON_PACKAGE_BANNED = x; val a50: REASON_APP_CANCEL = x; val a51: REASON_APP_CANCEL_ALL = x; val a52: REASON_LISTENER_CANCEL = x; val a53: REASON_LISTENER_CANCEL_ALL = x; val a54: REASON_GROUP_SUMMARY_CANCELED = x; val a55: REASON_GROUP_OPTIMIZATION = x; val a56: REASON_PACKAGE_SUSPENDED = x; val a57: REASON_PROFILE_TURNED_OFF = x; val a58: REASON_UNAUTOBUNDLED = x; val a59: REASON_CHANNEL_BANNED = x; val a60: REASON_SNOOZED = x; val a61: REASON_TIMEOUT = x; val a62: REASON_CHANNEL_REMOVED = x; val a63: REASON_CLEAR_DATA = x; val a64: REASON_ASSISTANT_CANCEL = x; val a65: SUPPRESSED_EFFECT_SCREEN_OFF = x; val a66: SUPPRESSED_EFFECT_SCREEN_ON = x; val a67: SUPPRESSED_EFFECT_STATUS_BAR = x; val a68: SUPPRESSED_EFFECT_PEEK = x; val a69: SUPPRESSED_EFFECT_AMBIENT = x; val a70: SUPPRESSED_EFFECT_NOTIFICATION_LIST = x; val a71: SUPPRESSED_EFFECT_BADGE = x; val a72: SUPPRESSED_EFFECT_LIGHTS = x; val a73: SUPPRESSED_EFFECTS_ALL = x; val a74: INTERRUPTION_FILTER_NONE = x; val a75: INTERRUPTION_FILTER_PRIORITY = x; val a76: INTERRUPTION_FILTER_ALL = x; val a77: INTERRUPTION_FILTER_ALARMS = x; val a78: INTERRUPTION_FILTER_UNKNOWN = x; val a79: getRank = x; val a80: getImportance = x; val a81: getImportanceExplanation = x; val a82: getChannel = x; val a83: getOverrideGroupKey = x; val a84: getVisibilityOverride = x; val a85: getSuppressedVisualEffects = x; val a86: getLastAudiblyAlertedMillis = x; val a87: getUserSentiment = x; val a88: isAmbient = x; val a89: getRankingAdjustment = x; val a90: canShowBadge = x; val a91: getSmartActions = x; val a92: getPackageName = x; val a93: getKey = x; val a94: getGroupKey = x; val a95: getPostTime = x; val a96: isClearable = x; val a97: isOngoing = x; val a98: getUser = x; val a99: getUid = x; val a100: getInitialPid = x; val a101: isGroup = x; val a102: getNotification = x; val a103: getId = x; val a104: getTag = x; val a105: notification = x; val a106: ranking = x; val a107: listener = x; val a108: statusBar = x; val a109: NotificationListener = x; val a110: RankingListener = x; val a111: android = x; val a112: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "NotificationListenerService", "val", "StatusBarNotification", "val", "RankingMap", "val", "ConditionProviderService", "val", "NotificationAssistantService", "val", "INotificationManager", "val", "INotificationListener", "val", "NotificationManagerService", "val", "NotificationListeners", "val", "NotificationEntry", "val", "NotificationRecord", "val", "NotificationHistory", "val", "NotificationStats", "val", "val", "val", "val", "val", "val", "val", "val", "setInterruptionFilter", "val", "getNotificationPolicy", "val", "setNotificationPolicy", "val", "isNotificationPolicyAccessGranted", "val", "ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS", "val", "val", "val", "onNotificationPosted", "val", "onNotificationRemoved", "val", "getCurrentRanking", "val", "val", "getImportance", "val", "canShowBadge", "val", "getSmartActions", "val", "val", "val", "val", "val", "REASON_CLICK", "val", "REASON_SNOOZED", "val", "REASON_TIMEOUT", "val", "HINT_HOST_DISABLE_EFFECTS", "val", "BIND_NOTIFICATION_LISTENER_SERVICE", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: NotificationListenerService = x; val a1: StatusBarNotification = x; val a2: RankingMap = x; val a3: ConditionProviderService = x; val a4: NotificationAssistantService = x; val a5: INotificationManager = x; val a6: INotificationListener = x; val a7: NotificationManagerService = x; val a8: NotificationListeners = x; val a9: NotificationEntry = x; val a10: NotificationRecord = x; val a11: NotificationHistory = x; val a12: NotificationStats = x; val a13: getHistoricalNotifications = x; val a14: getActiveNotificationKeys = x; val a15: getSnoozedNotificationKeys = x; val a16: unsnoozeNotification = x; val a17: clearAllNotifications = x; val a18: getListenerHints = x; val a19: getInterruptionFilter = x; val a20: setInterruptionFilter = x; val a21: getNotificationPolicy = x; val a22: setNotificationPolicy = x; val a23: isNotificationPolicyAccessGranted = x; val a24: ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS = x; val a25: isNotificationListenerAccessGranted = x; val a26: getNotificationListenerAccess = x; val a27: onNotificationPosted = x; val a28: onNotificationRemoved = x; val a29: getCurrentRanking = x; val a30: getRank = x; val a31: getImportance = x; val a32: canShowBadge = x; val a33: getSmartActions = x; val a34: cloneLight = x; val a35: getOpPkg = x; val a36: isDismissable = x; val a37: getShelfIcon = x; val a38: REASON_CLICK = x; val a39: REASON_SNOOZED = x; val a40: REASON_TIMEOUT = x; val a41: HINT_HOST_DISABLE_EFFECTS = x; val a42: BIND_NOTIFICATION_LISTENER_SERVICE = x; val a43: notification = x; val a44: ranking = x; val a45: listener = x; val a46: statusBar = x; val a47: NotificationListener = x; val a48: RankingListener = x; val a49: android = x; val a50: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: NotificationListenerService = x; val a1: StatusBarNotification = x; val a2: RankingMap = x; val a3: ConditionProviderService = x; val a4: NotificationAssistantService = x; val a5: INotificationManager = x; val a6: INotificationListener = x; val a7: NotificationManagerService = x; val a8: NotificationListeners = x; val a9: NotificationEntry = x; val a10: NotificationRecord = x; val a11: NotificationHistory = x; val a12: NotificationStats = x; val a13: getHistoricalNotifications = x; val a14: getActiveNotificationKeys = x; val a15: getSnoozedNotificationKeys = x; val a16: unsnoozeNotification = x; val a17: clearAllNotifications = x; val a18: getListenerHints = x; val a19: getInterruptionFilter = x; val a20: setInterruptionFilter = x; val a21: getNotificationPolicy = x; val a22: setNotificationPolicy = x; val a23: isNotificationPolicyAccessGranted = x; val a24: ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS = x; val a25: isNotificationListenerAccessGranted = x; val a26: getNotificationListenerAccess = x; val a27: onNotificationPosted = x; val a28: onNotificationRemoved = x; val a29: getCurrentRanking = x; val a30: getRank = x; val a31: getImportance = x; val a32: canShowBadge = x; val a33: getSmartActions = x; val a34: cloneLight = x; val a35: getOpPkg = x; val a36: isDismissable = x; val a37: getShelfIcon = x; val a38: REASON_CLICK = x; val a39: REASON_SNOOZED = x; val a40: REASON_TIMEOUT = x; val a41: HINT_HOST_DISABLE_EFFECTS = x; val a42: BIND_NOTIFICATION_LISTENER_SERVICE = x; val a43: notification = x; val a44: ranking = x; val a45: listener = x; val a46: statusBar = x; val a47: NotificationListener = x; val a48: RankingListener = x; val a49: android = x; val a50: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("NotificationListenerService", "null", "StatusBarNotification", "null", "RankingMap", "null", "NotificationManager", "null", "Notification", "null", "NotificationChannel", "null", "NotificationChannelGroup", "null", "NotificationCompat", "null", "NotificationManagerCompat", "null", "null", "onNotificationPosted", "null", "onNotificationRemoved", "null", "onNotificationRankingUpdate", "null", "onListenerConnected", "null", "onListenerDisconnected", "null", "onNotificationChannelModified", "null", "onNotificationChannelGroupModified", "null", "onInterruptionFilterChanged", "null", "onListenerHintsChanged", "null", "getActiveNotifications", "null", "getSnoozedNotifications", "null", "getCurrentRanking", "null", "cancelNotification", "null", "cancelAllNotifications", "null", "snoozeNotification", "null", "requestListenerHints", "null", "requestRebind", "null", "requestUnbind", "null", "getNotificationChannel", "null", "getNotificationChannels", "null", "getNotificationChannelGroups", "null", "updateNotificationChannelFromPrivilegedListener", "null", "null", "BIND_NOTIFICATION_LISTENER_SERVICE", "null", "ACTION_NOTIFICATION_LISTENER_SETTINGS", "null", "ACTION_NOTIFICATION_LISTENER_DETAIL_SETTINGS", "null", "null", "null", "SERVICE_INTERFACE", "null", "HINT_HOST_DISABLE_EFFECTS", "null", "HINT_HOST_DISABLE_CALL_EFFECTS", "null", "HINT_HOST_DISABLE_NOTIFICATION_EFFECTS", "null", "null", "REASON_CLICK", "null", "REASON_CANCEL", "null", "REASON_CANCEL_ALL", "null", "REASON_ERROR", "null", "REASON_PACKAGE_CHANGED", "null", "REASON_USER_STOPPED", "null", "REASON_PACKAGE_BANNED", "null", "REASON_APP_CANCEL", "null", "REASON_APP_CANCEL_ALL", "null", "REASON_LISTENER_CANCEL", "null", "REASON_LISTENER_CANCEL_ALL", "null", "REASON_GROUP_SUMMARY_CANCELED", "null", "REASON_GROUP_OPTIMIZATION", "null", "REASON_PACKAGE_SUSPENDED", "null", "REASON_PROFILE_TURNED_OFF", "null", "REASON_UNAUTOBUNDLED", "null", "REASON_CHANNEL_BANNED", "null", "REASON_SNOOZED", "null", "REASON_TIMEOUT", "null", "REASON_CHANNEL_REMOVED", "null", "REASON_CLEAR_DATA", "null", "REASON_ASSISTANT_CANCEL", "null", "SUPPRESSED_EFFECT_SCREEN_OFF", "null", "SUPPRESSED_EFFECT_SCREEN_ON", "null", "SUPPRESSED_EFFECT_STATUS_BAR", "null", "SUPPRESSED_EFFECT_PEEK", "null", "SUPPRESSED_EFFECT_AMBIENT", "null", "SUPPRESSED_EFFECT_NOTIFICATION_LIST", "null", "SUPPRESSED_EFFECT_BADGE", "null", "SUPPRESSED_EFFECT_LIGHTS", "null", "SUPPRESSED_EFFECTS_ALL", "null", "INTERRUPTION_FILTER_NONE", "null", "INTERRUPTION_FILTER_PRIORITY", "null", "INTERRUPTION_FILTER_ALL", "null", "INTERRUPTION_FILTER_ALARMS", "null", "INTERRUPTION_FILTER_UNKNOWN", "null", "null", "getImportance", "null", "getImportanceExplanation", "null", "null", "getOverrideGroupKey", "null", "getVisibilityOverride", "null", "getSuppressedVisualEffects", "null", "getLastAudiblyAlertedMillis", "null", "getUserSentiment", "null", "isAmbient", "null", "getRankingAdjustment", "null", "canShowBadge", "null", "getSmartActions", "null", "getPackageName", "null", "null", "null", "getPostTime", "null", "isClearable", "null", "null", "null", "getUid", "null", "getInitialPid", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("NotificationListenerService a0 = null; StatusBarNotification a1 = null; RankingMap a2 = null; NotificationManager a3 = null; Notification a4 = null; NotificationChannel a5 = null; NotificationChannelGroup a6 = null; NotificationCompat a7 = null; NotificationManagerCompat a8 = null; Ranking a9 = null; onNotificationPosted a10 = null; onNotificationRemoved a11 = null; onNotificationRankingUpdate a12 = null; onListenerConnected a13 = null; onListenerDisconnected a14 = null; onNotificationChannelModified a15 = null; onNotificationChannelGroupModified a16 = null; onInterruptionFilterChanged a17 = null; onListenerHintsChanged a18 = null; getActiveNotifications a19 = null; getSnoozedNotifications a20 = null; getCurrentRanking a21 = null; cancelNotification a22 = null; cancelAllNotifications a23 = null; snoozeNotification a24 = null; requestListenerHints a25 = null; requestRebind a26 = null; requestUnbind a27 = null; getNotificationChannel a28 = null; getNotificationChannels a29 = null; getNotificationChannelGroups a30 = null; updateNotificationChannelFromPrivilegedListener a31 = null; migrateNotificationFilter a32 = null; BIND_NOTIFICATION_LISTENER_SERVICE a33 = null; ACTION_NOTIFICATION_LISTENER_SETTINGS a34 = null; ACTION_NOTIFICATION_LISTENER_DETAIL_SETTINGS a35 = null; ACTION_NOTIFICATION_POLICY_ACCESS_DETAIL_SETTINGS a36 = null; EXTRA_NOTIFICATION_LISTENER_FILTER_TYPES a37 = null; SERVICE_INTERFACE a38 = null; HINT_HOST_DISABLE_EFFECTS a39 = null; HINT_HOST_DISABLE_CALL_EFFECTS a40 = null; HINT_HOST_DISABLE_NOTIFICATION_EFFECTS a41 = null; HINT_HOST_DISABLE_THUMBNAIL_EFFECTS a42 = null; REASON_CLICK a43 = null; REASON_CANCEL a44 = null; REASON_CANCEL_ALL a45 = null; REASON_ERROR a46 = null; REASON_PACKAGE_CHANGED a47 = null; REASON_USER_STOPPED a48 = null; REASON_PACKAGE_BANNED a49 = null; REASON_APP_CANCEL a50 = null; REASON_APP_CANCEL_ALL a51 = null; REASON_LISTENER_CANCEL a52 = null; REASON_LISTENER_CANCEL_ALL a53 = null; REASON_GROUP_SUMMARY_CANCELED a54 = null; REASON_GROUP_OPTIMIZATION a55 = null; REASON_PACKAGE_SUSPENDED a56 = null; REASON_PROFILE_TURNED_OFF a57 = null; REASON_UNAUTOBUNDLED a58 = null; REASON_CHANNEL_BANNED a59 = null; REASON_SNOOZED a60 = null; REASON_TIMEOUT a61 = null; REASON_CHANNEL_REMOVED a62 = null; REASON_CLEAR_DATA a63 = null; REASON_ASSISTANT_CANCEL a64 = null; SUPPRESSED_EFFECT_SCREEN_OFF a65 = null; SUPPRESSED_EFFECT_SCREEN_ON a66 = null; SUPPRESSED_EFFECT_STATUS_BAR a67 = null; SUPPRESSED_EFFECT_PEEK a68 = null; SUPPRESSED_EFFECT_AMBIENT a69 = null; SUPPRESSED_EFFECT_NOTIFICATION_LIST a70 = null; SUPPRESSED_EFFECT_BADGE a71 = null; SUPPRESSED_EFFECT_LIGHTS a72 = null; SUPPRESSED_EFFECTS_ALL a73 = null; INTERRUPTION_FILTER_NONE a74 = null; INTERRUPTION_FILTER_PRIORITY a75 = null; INTERRUPTION_FILTER_ALL a76 = null; INTERRUPTION_FILTER_ALARMS a77 = null; INTERRUPTION_FILTER_UNKNOWN a78 = null; getRank a79 = null; getImportance a80 = null; getImportanceExplanation a81 = null; getChannel a82 = null; getOverrideGroupKey a83 = null; getVisibilityOverride a84 = null; getSuppressedVisualEffects a85 = null; getLastAudiblyAlertedMillis a86 = null; getUserSentiment a87 = null; isAmbient a88 = null; getRankingAdjustment a89 = null; canShowBadge a90 = null; getSmartActions a91 = null; getPackageName a92 = null; getKey a93 = null; getGroupKey a94 = null; getPostTime a95 = null; isClearable a96 = null; isOngoing a97 = null; getUser a98 = null; getUid a99 = null; getInitialPid a100 = null; isGroup a101 = null; getNotification a102 = null; getId a103 = null; getTag a104 = null; notification a105 = null; ranking a106 = null; listener a107 = null; statusBar a108 = null; NotificationListener a109 = null; RankingListener a110 = null; android a111 = null; androidx a112 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("NotificationListenerService a0 = null; StatusBarNotification a1 = null; RankingMap a2 = null; NotificationManager a3 = null; Notification a4 = null; NotificationChannel a5 = null; NotificationChannelGroup a6 = null; NotificationCompat a7 = null; NotificationManagerCompat a8 = null; Ranking a9 = null; onNotificationPosted a10 = null; onNotificationRemoved a11 = null; onNotificationRankingUpdate a12 = null; onListenerConnected a13 = null; onListenerDisconnected a14 = null; onNotificationChannelModified a15 = null; onNotificationChannelGroupModified a16 = null; onInterruptionFilterChanged a17 = null; onListenerHintsChanged a18 = null; getActiveNotifications a19 = null; getSnoozedNotifications a20 = null; getCurrentRanking a21 = null; cancelNotification a22 = null; cancelAllNotifications a23 = null; snoozeNotification a24 = null; requestListenerHints a25 = null; requestRebind a26 = null; requestUnbind a27 = null; getNotificationChannel a28 = null; getNotificationChannels a29 = null; getNotificationChannelGroups a30 = null; updateNotificationChannelFromPrivilegedListener a31 = null; migrateNotificationFilter a32 = null; BIND_NOTIFICATION_LISTENER_SERVICE a33 = null; ACTION_NOTIFICATION_LISTENER_SETTINGS a34 = null; ACTION_NOTIFICATION_LISTENER_DETAIL_SETTINGS a35 = null; ACTION_NOTIFICATION_POLICY_ACCESS_DETAIL_SETTINGS a36 = null; EXTRA_NOTIFICATION_LISTENER_FILTER_TYPES a37 = null; SERVICE_INTERFACE a38 = null; HINT_HOST_DISABLE_EFFECTS a39 = null; HINT_HOST_DISABLE_CALL_EFFECTS a40 = null; HINT_HOST_DISABLE_NOTIFICATION_EFFECTS a41 = null; HINT_HOST_DISABLE_THUMBNAIL_EFFECTS a42 = null; REASON_CLICK a43 = null; REASON_CANCEL a44 = null; REASON_CANCEL_ALL a45 = null; REASON_ERROR a46 = null; REASON_PACKAGE_CHANGED a47 = null; REASON_USER_STOPPED a48 = null; REASON_PACKAGE_BANNED a49 = null; REASON_APP_CANCEL a50 = null; REASON_APP_CANCEL_ALL a51 = null; REASON_LISTENER_CANCEL a52 = null; REASON_LISTENER_CANCEL_ALL a53 = null; REASON_GROUP_SUMMARY_CANCELED a54 = null; REASON_GROUP_OPTIMIZATION a55 = null; REASON_PACKAGE_SUSPENDED a56 = null; REASON_PROFILE_TURNED_OFF a57 = null; REASON_UNAUTOBUNDLED a58 = null; REASON_CHANNEL_BANNED a59 = null; REASON_SNOOZED a60 = null; REASON_TIMEOUT a61 = null; REASON_CHANNEL_REMOVED a62 = null; REASON_CLEAR_DATA a63 = null; REASON_ASSISTANT_CANCEL a64 = null; SUPPRESSED_EFFECT_SCREEN_OFF a65 = null; SUPPRESSED_EFFECT_SCREEN_ON a66 = null; SUPPRESSED_EFFECT_STATUS_BAR a67 = null; SUPPRESSED_EFFECT_PEEK a68 = null; SUPPRESSED_EFFECT_AMBIENT a69 = null; SUPPRESSED_EFFECT_NOTIFICATION_LIST a70 = null; SUPPRESSED_EFFECT_BADGE a71 = null; SUPPRESSED_EFFECT_LIGHTS a72 = null; SUPPRESSED_EFFECTS_ALL a73 = null; INTERRUPTION_FILTER_NONE a74 = null; INTERRUPTION_FILTER_PRIORITY a75 = null; INTERRUPTION_FILTER_ALL a76 = null; INTERRUPTION_FILTER_ALARMS a77 = null; INTERRUPTION_FILTER_UNKNOWN a78 = null; getRank a79 = null; getImportance a80 = null; getImportanceExplanation a81 = null; getChannel a82 = null; getOverrideGroupKey a83 = null; getVisibilityOverride a84 = null; getSuppressedVisualEffects a85 = null; getLastAudiblyAlertedMillis a86 = null; getUserSentiment a87 = null; isAmbient a88 = null; getRankingAdjustment a89 = null; canShowBadge a90 = null; getSmartActions a91 = null; getPackageName a92 = null; getKey a93 = null; getGroupKey a94 = null; getPostTime a95 = null; isClearable a96 = null; isOngoing a97 = null; getUser a98 = null; getUid a99 = null; getInitialPid a100 = null; isGroup a101 = null; getNotification a102 = null; getId a103 = null; getTag a104 = null; notification a105 = null; ranking a106 = null; listener a107 = null; statusBar a108 = null; NotificationListener a109 = null; RankingListener a110 = null; android a111 = null; androidx a112 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("NotificationListenerService", "null", "StatusBarNotification", "null", "RankingMap", "null", "ConditionProviderService", "null", "NotificationAssistantService", "null", "INotificationManager", "null", "INotificationListener", "null", "NotificationManagerService", "null", "NotificationListeners", "null", "NotificationEntry", "null", "NotificationRecord", "null", "NotificationHistory", "null", "NotificationStats", "null", "null", "null", "null", "null", "null", "null", "null", "setInterruptionFilter", "null", "getNotificationPolicy", "null", "setNotificationPolicy", "null", "isNotificationPolicyAccessGranted", "null", "ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS", "null", "null", "null", "onNotificationPosted", "null", "onNotificationRemoved", "null", "getCurrentRanking", "null", "null", "getImportance", "null", "canShowBadge", "null", "getSmartActions", "null", "null", "null", "null", "null", "REASON_CLICK", "null", "REASON_SNOOZED", "null", "REASON_TIMEOUT", "null", "HINT_HOST_DISABLE_EFFECTS", "null", "BIND_NOTIFICATION_LISTENER_SERVICE", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("NotificationListenerService a0 = null; StatusBarNotification a1 = null; RankingMap a2 = null; ConditionProviderService a3 = null; NotificationAssistantService a4 = null; INotificationManager a5 = null; INotificationListener a6 = null; NotificationManagerService a7 = null; NotificationListeners a8 = null; NotificationEntry a9 = null; NotificationRecord a10 = null; NotificationHistory a11 = null; NotificationStats a12 = null; getHistoricalNotifications a13 = null; getActiveNotificationKeys a14 = null; getSnoozedNotificationKeys a15 = null; unsnoozeNotification a16 = null; clearAllNotifications a17 = null; getListenerHints a18 = null; getInterruptionFilter a19 = null; setInterruptionFilter a20 = null; getNotificationPolicy a21 = null; setNotificationPolicy a22 = null; isNotificationPolicyAccessGranted a23 = null; ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS a24 = null; isNotificationListenerAccessGranted a25 = null; getNotificationListenerAccess a26 = null; onNotificationPosted a27 = null; onNotificationRemoved a28 = null; getCurrentRanking a29 = null; getRank a30 = null; getImportance a31 = null; canShowBadge a32 = null; getSmartActions a33 = null; cloneLight a34 = null; getOpPkg a35 = null; isDismissable a36 = null; getShelfIcon a37 = null; REASON_CLICK a38 = null; REASON_SNOOZED a39 = null; REASON_TIMEOUT a40 = null; HINT_HOST_DISABLE_EFFECTS a41 = null; BIND_NOTIFICATION_LISTENER_SERVICE a42 = null; notification a43 = null; ranking a44 = null; listener a45 = null; statusBar a46 = null; NotificationListener a47 = null; RankingListener a48 = null; android a49 = null; androidx a50 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("NotificationListenerService a0 = null; StatusBarNotification a1 = null; RankingMap a2 = null; ConditionProviderService a3 = null; NotificationAssistantService a4 = null; INotificationManager a5 = null; INotificationListener a6 = null; NotificationManagerService a7 = null; NotificationListeners a8 = null; NotificationEntry a9 = null; NotificationRecord a10 = null; NotificationHistory a11 = null; NotificationStats a12 = null; getHistoricalNotifications a13 = null; getActiveNotificationKeys a14 = null; getSnoozedNotificationKeys a15 = null; unsnoozeNotification a16 = null; clearAllNotifications a17 = null; getListenerHints a18 = null; getInterruptionFilter a19 = null; setInterruptionFilter a20 = null; getNotificationPolicy a21 = null; setNotificationPolicy a22 = null; isNotificationPolicyAccessGranted a23 = null; ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS a24 = null; isNotificationListenerAccessGranted a25 = null; getNotificationListenerAccess a26 = null; onNotificationPosted a27 = null; onNotificationRemoved a28 = null; getCurrentRanking a29 = null; getRank a30 = null; getImportance a31 = null; canShowBadge a32 = null; getSmartActions a33 = null; cloneLight a34 = null; getOpPkg a35 = null; isDismissable a36 = null; getShelfIcon a37 = null; REASON_CLICK a38 = null; REASON_SNOOZED a39 = null; REASON_TIMEOUT a40 = null; HINT_HOST_DISABLE_EFFECTS a41 = null; BIND_NOTIFICATION_LISTENER_SERVICE a42 = null; notification a43 = null; ranking a44 = null; listener a45 = null; statusBar a46 = null; NotificationListener a47 = null; RankingListener a48 = null; android a49 = null; androidx a50 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "NotificationListenerService", "null", "val", "StatusBarNotification", "null", "val", "RankingMap", "null", "val", "NotificationManager", "null", "val", "Notification", "null", "val", "NotificationChannel", "null", "val", "NotificationChannelGroup", "null", "val", "NotificationCompat", "null", "val", "NotificationManagerCompat", "null", "val", "null", "val", "onNotificationPosted", "null", "val", "onNotificationRemoved", "null", "val", "onNotificationRankingUpdate", "null", "val", "onListenerConnected", "null", "val", "onListenerDisconnected", "null", "val", "onNotificationChannelModified", "null", "val", "onNotificationChannelGroupModified", "null", "val", "onInterruptionFilterChanged", "null", "val", "onListenerHintsChanged", "null", "val", "getActiveNotifications", "null", "val", "getSnoozedNotifications", "null", "val", "getCurrentRanking", "null", "val", "cancelNotification", "null", "val", "cancelAllNotifications", "null", "val", "snoozeNotification", "null", "val", "requestListenerHints", "null", "val", "requestRebind", "null", "val", "requestUnbind", "null", "val", "getNotificationChannel", "null", "val", "getNotificationChannels", "null", "val", "getNotificationChannelGroups", "null", "val", "updateNotificationChannelFromPrivilegedListener", "null", "val", "null", "val", "BIND_NOTIFICATION_LISTENER_SERVICE", "null", "val", "ACTION_NOTIFICATION_LISTENER_SETTINGS", "null", "val", "ACTION_NOTIFICATION_LISTENER_DETAIL_SETTINGS", "null", "val", "null", "val", "null", "val", "SERVICE_INTERFACE", "null", "val", "HINT_HOST_DISABLE_EFFECTS", "null", "val", "HINT_HOST_DISABLE_CALL_EFFECTS", "null", "val", "HINT_HOST_DISABLE_NOTIFICATION_EFFECTS", "null", "val", "null", "val", "REASON_CLICK", "null", "val", "REASON_CANCEL", "null", "val", "REASON_CANCEL_ALL", "null", "val", "REASON_ERROR", "null", "val", "REASON_PACKAGE_CHANGED", "null", "val", "REASON_USER_STOPPED", "null", "val", "REASON_PACKAGE_BANNED", "null", "val", "REASON_APP_CANCEL", "null", "val", "REASON_APP_CANCEL_ALL", "null", "val", "REASON_LISTENER_CANCEL", "null", "val", "REASON_LISTENER_CANCEL_ALL", "null", "val", "REASON_GROUP_SUMMARY_CANCELED", "null", "val", "REASON_GROUP_OPTIMIZATION", "null", "val", "REASON_PACKAGE_SUSPENDED", "null", "val", "REASON_PROFILE_TURNED_OFF", "null", "val", "REASON_UNAUTOBUNDLED", "null", "val", "REASON_CHANNEL_BANNED", "null", "val", "REASON_SNOOZED", "null", "val", "REASON_TIMEOUT", "null", "val", "REASON_CHANNEL_REMOVED", "null", "val", "REASON_CLEAR_DATA", "null", "val", "REASON_ASSISTANT_CANCEL", "null", "val", "SUPPRESSED_EFFECT_SCREEN_OFF", "null", "val", "SUPPRESSED_EFFECT_SCREEN_ON", "null", "val", "SUPPRESSED_EFFECT_STATUS_BAR", "null", "val", "SUPPRESSED_EFFECT_PEEK", "null", "val", "SUPPRESSED_EFFECT_AMBIENT", "null", "val", "SUPPRESSED_EFFECT_NOTIFICATION_LIST", "null", "val", "SUPPRESSED_EFFECT_BADGE", "null", "val", "SUPPRESSED_EFFECT_LIGHTS", "null", "val", "SUPPRESSED_EFFECTS_ALL", "null", "val", "INTERRUPTION_FILTER_NONE", "null", "val", "INTERRUPTION_FILTER_PRIORITY", "null", "val", "INTERRUPTION_FILTER_ALL", "null", "val", "INTERRUPTION_FILTER_ALARMS", "null", "val", "INTERRUPTION_FILTER_UNKNOWN", "null", "val", "null", "val", "getImportance", "null", "val", "getImportanceExplanation", "null", "val", "null", "val", "getOverrideGroupKey", "null", "val", "getVisibilityOverride", "null", "val", "getSuppressedVisualEffects", "null", "val", "getLastAudiblyAlertedMillis", "null", "val", "getUserSentiment", "null", "val", "isAmbient", "null", "val", "getRankingAdjustment", "null", "val", "canShowBadge", "null", "val", "getSmartActions", "null", "val", "getPackageName", "null", "val", "null", "val", "null", "val", "getPostTime", "null", "val", "isClearable", "null", "val", "null", "val", "null", "val", "getUid", "null", "val", "getInitialPid", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: NotificationListenerService = null; val a1: StatusBarNotification = null; val a2: RankingMap = null; val a3: NotificationManager = null; val a4: Notification = null; val a5: NotificationChannel = null; val a6: NotificationChannelGroup = null; val a7: NotificationCompat = null; val a8: NotificationManagerCompat = null; val a9: Ranking = null; val a10: onNotificationPosted = null; val a11: onNotificationRemoved = null; val a12: onNotificationRankingUpdate = null; val a13: onListenerConnected = null; val a14: onListenerDisconnected = null; val a15: onNotificationChannelModified = null; val a16: onNotificationChannelGroupModified = null; val a17: onInterruptionFilterChanged = null; val a18: onListenerHintsChanged = null; val a19: getActiveNotifications = null; val a20: getSnoozedNotifications = null; val a21: getCurrentRanking = null; val a22: cancelNotification = null; val a23: cancelAllNotifications = null; val a24: snoozeNotification = null; val a25: requestListenerHints = null; val a26: requestRebind = null; val a27: requestUnbind = null; val a28: getNotificationChannel = null; val a29: getNotificationChannels = null; val a30: getNotificationChannelGroups = null; val a31: updateNotificationChannelFromPrivilegedListener = null; val a32: migrateNotificationFilter = null; val a33: BIND_NOTIFICATION_LISTENER_SERVICE = null; val a34: ACTION_NOTIFICATION_LISTENER_SETTINGS = null; val a35: ACTION_NOTIFICATION_LISTENER_DETAIL_SETTINGS = null; val a36: ACTION_NOTIFICATION_POLICY_ACCESS_DETAIL_SETTINGS = null; val a37: EXTRA_NOTIFICATION_LISTENER_FILTER_TYPES = null; val a38: SERVICE_INTERFACE = null; val a39: HINT_HOST_DISABLE_EFFECTS = null; val a40: HINT_HOST_DISABLE_CALL_EFFECTS = null; val a41: HINT_HOST_DISABLE_NOTIFICATION_EFFECTS = null; val a42: HINT_HOST_DISABLE_THUMBNAIL_EFFECTS = null; val a43: REASON_CLICK = null; val a44: REASON_CANCEL = null; val a45: REASON_CANCEL_ALL = null; val a46: REASON_ERROR = null; val a47: REASON_PACKAGE_CHANGED = null; val a48: REASON_USER_STOPPED = null; val a49: REASON_PACKAGE_BANNED = null; val a50: REASON_APP_CANCEL = null; val a51: REASON_APP_CANCEL_ALL = null; val a52: REASON_LISTENER_CANCEL = null; val a53: REASON_LISTENER_CANCEL_ALL = null; val a54: REASON_GROUP_SUMMARY_CANCELED = null; val a55: REASON_GROUP_OPTIMIZATION = null; val a56: REASON_PACKAGE_SUSPENDED = null; val a57: REASON_PROFILE_TURNED_OFF = null; val a58: REASON_UNAUTOBUNDLED = null; val a59: REASON_CHANNEL_BANNED = null; val a60: REASON_SNOOZED = null; val a61: REASON_TIMEOUT = null; val a62: REASON_CHANNEL_REMOVED = null; val a63: REASON_CLEAR_DATA = null; val a64: REASON_ASSISTANT_CANCEL = null; val a65: SUPPRESSED_EFFECT_SCREEN_OFF = null; val a66: SUPPRESSED_EFFECT_SCREEN_ON = null; val a67: SUPPRESSED_EFFECT_STATUS_BAR = null; val a68: SUPPRESSED_EFFECT_PEEK = null; val a69: SUPPRESSED_EFFECT_AMBIENT = null; val a70: SUPPRESSED_EFFECT_NOTIFICATION_LIST = null; val a71: SUPPRESSED_EFFECT_BADGE = null; val a72: SUPPRESSED_EFFECT_LIGHTS = null; val a73: SUPPRESSED_EFFECTS_ALL = null; val a74: INTERRUPTION_FILTER_NONE = null; val a75: INTERRUPTION_FILTER_PRIORITY = null; val a76: INTERRUPTION_FILTER_ALL = null; val a77: INTERRUPTION_FILTER_ALARMS = null; val a78: INTERRUPTION_FILTER_UNKNOWN = null; val a79: getRank = null; val a80: getImportance = null; val a81: getImportanceExplanation = null; val a82: getChannel = null; val a83: getOverrideGroupKey = null; val a84: getVisibilityOverride = null; val a85: getSuppressedVisualEffects = null; val a86: getLastAudiblyAlertedMillis = null; val a87: getUserSentiment = null; val a88: isAmbient = null; val a89: getRankingAdjustment = null; val a90: canShowBadge = null; val a91: getSmartActions = null; val a92: getPackageName = null; val a93: getKey = null; val a94: getGroupKey = null; val a95: getPostTime = null; val a96: isClearable = null; val a97: isOngoing = null; val a98: getUser = null; val a99: getUid = null; val a100: getInitialPid = null; val a101: isGroup = null; val a102: getNotification = null; val a103: getId = null; val a104: getTag = null; val a105: notification = null; val a106: ranking = null; val a107: listener = null; val a108: statusBar = null; val a109: NotificationListener = null; val a110: RankingListener = null; val a111: android = null; val a112: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: NotificationListenerService = null; val a1: StatusBarNotification = null; val a2: RankingMap = null; val a3: NotificationManager = null; val a4: Notification = null; val a5: NotificationChannel = null; val a6: NotificationChannelGroup = null; val a7: NotificationCompat = null; val a8: NotificationManagerCompat = null; val a9: Ranking = null; val a10: onNotificationPosted = null; val a11: onNotificationRemoved = null; val a12: onNotificationRankingUpdate = null; val a13: onListenerConnected = null; val a14: onListenerDisconnected = null; val a15: onNotificationChannelModified = null; val a16: onNotificationChannelGroupModified = null; val a17: onInterruptionFilterChanged = null; val a18: onListenerHintsChanged = null; val a19: getActiveNotifications = null; val a20: getSnoozedNotifications = null; val a21: getCurrentRanking = null; val a22: cancelNotification = null; val a23: cancelAllNotifications = null; val a24: snoozeNotification = null; val a25: requestListenerHints = null; val a26: requestRebind = null; val a27: requestUnbind = null; val a28: getNotificationChannel = null; val a29: getNotificationChannels = null; val a30: getNotificationChannelGroups = null; val a31: updateNotificationChannelFromPrivilegedListener = null; val a32: migrateNotificationFilter = null; val a33: BIND_NOTIFICATION_LISTENER_SERVICE = null; val a34: ACTION_NOTIFICATION_LISTENER_SETTINGS = null; val a35: ACTION_NOTIFICATION_LISTENER_DETAIL_SETTINGS = null; val a36: ACTION_NOTIFICATION_POLICY_ACCESS_DETAIL_SETTINGS = null; val a37: EXTRA_NOTIFICATION_LISTENER_FILTER_TYPES = null; val a38: SERVICE_INTERFACE = null; val a39: HINT_HOST_DISABLE_EFFECTS = null; val a40: HINT_HOST_DISABLE_CALL_EFFECTS = null; val a41: HINT_HOST_DISABLE_NOTIFICATION_EFFECTS = null; val a42: HINT_HOST_DISABLE_THUMBNAIL_EFFECTS = null; val a43: REASON_CLICK = null; val a44: REASON_CANCEL = null; val a45: REASON_CANCEL_ALL = null; val a46: REASON_ERROR = null; val a47: REASON_PACKAGE_CHANGED = null; val a48: REASON_USER_STOPPED = null; val a49: REASON_PACKAGE_BANNED = null; val a50: REASON_APP_CANCEL = null; val a51: REASON_APP_CANCEL_ALL = null; val a52: REASON_LISTENER_CANCEL = null; val a53: REASON_LISTENER_CANCEL_ALL = null; val a54: REASON_GROUP_SUMMARY_CANCELED = null; val a55: REASON_GROUP_OPTIMIZATION = null; val a56: REASON_PACKAGE_SUSPENDED = null; val a57: REASON_PROFILE_TURNED_OFF = null; val a58: REASON_UNAUTOBUNDLED = null; val a59: REASON_CHANNEL_BANNED = null; val a60: REASON_SNOOZED = null; val a61: REASON_TIMEOUT = null; val a62: REASON_CHANNEL_REMOVED = null; val a63: REASON_CLEAR_DATA = null; val a64: REASON_ASSISTANT_CANCEL = null; val a65: SUPPRESSED_EFFECT_SCREEN_OFF = null; val a66: SUPPRESSED_EFFECT_SCREEN_ON = null; val a67: SUPPRESSED_EFFECT_STATUS_BAR = null; val a68: SUPPRESSED_EFFECT_PEEK = null; val a69: SUPPRESSED_EFFECT_AMBIENT = null; val a70: SUPPRESSED_EFFECT_NOTIFICATION_LIST = null; val a71: SUPPRESSED_EFFECT_BADGE = null; val a72: SUPPRESSED_EFFECT_LIGHTS = null; val a73: SUPPRESSED_EFFECTS_ALL = null; val a74: INTERRUPTION_FILTER_NONE = null; val a75: INTERRUPTION_FILTER_PRIORITY = null; val a76: INTERRUPTION_FILTER_ALL = null; val a77: INTERRUPTION_FILTER_ALARMS = null; val a78: INTERRUPTION_FILTER_UNKNOWN = null; val a79: getRank = null; val a80: getImportance = null; val a81: getImportanceExplanation = null; val a82: getChannel = null; val a83: getOverrideGroupKey = null; val a84: getVisibilityOverride = null; val a85: getSuppressedVisualEffects = null; val a86: getLastAudiblyAlertedMillis = null; val a87: getUserSentiment = null; val a88: isAmbient = null; val a89: getRankingAdjustment = null; val a90: canShowBadge = null; val a91: getSmartActions = null; val a92: getPackageName = null; val a93: getKey = null; val a94: getGroupKey = null; val a95: getPostTime = null; val a96: isClearable = null; val a97: isOngoing = null; val a98: getUser = null; val a99: getUid = null; val a100: getInitialPid = null; val a101: isGroup = null; val a102: getNotification = null; val a103: getId = null; val a104: getTag = null; val a105: notification = null; val a106: ranking = null; val a107: listener = null; val a108: statusBar = null; val a109: NotificationListener = null; val a110: RankingListener = null; val a111: android = null; val a112: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "NotificationListenerService", "null", "val", "StatusBarNotification", "null", "val", "RankingMap", "null", "val", "ConditionProviderService", "null", "val", "NotificationAssistantService", "null", "val", "INotificationManager", "null", "val", "INotificationListener", "null", "val", "NotificationManagerService", "null", "val", "NotificationListeners", "null", "val", "NotificationEntry", "null", "val", "NotificationRecord", "null", "val", "NotificationHistory", "null", "val", "NotificationStats", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "setInterruptionFilter", "null", "val", "getNotificationPolicy", "null", "val", "setNotificationPolicy", "null", "val", "isNotificationPolicyAccessGranted", "null", "val", "ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS", "null", "val", "null", "val", "null", "val", "onNotificationPosted", "null", "val", "onNotificationRemoved", "null", "val", "getCurrentRanking", "null", "val", "null", "val", "getImportance", "null", "val", "canShowBadge", "null", "val", "getSmartActions", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "REASON_CLICK", "null", "val", "REASON_SNOOZED", "null", "val", "REASON_TIMEOUT", "null", "val", "HINT_HOST_DISABLE_EFFECTS", "null", "val", "BIND_NOTIFICATION_LISTENER_SERVICE", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: NotificationListenerService = null; val a1: StatusBarNotification = null; val a2: RankingMap = null; val a3: ConditionProviderService = null; val a4: NotificationAssistantService = null; val a5: INotificationManager = null; val a6: INotificationListener = null; val a7: NotificationManagerService = null; val a8: NotificationListeners = null; val a9: NotificationEntry = null; val a10: NotificationRecord = null; val a11: NotificationHistory = null; val a12: NotificationStats = null; val a13: getHistoricalNotifications = null; val a14: getActiveNotificationKeys = null; val a15: getSnoozedNotificationKeys = null; val a16: unsnoozeNotification = null; val a17: clearAllNotifications = null; val a18: getListenerHints = null; val a19: getInterruptionFilter = null; val a20: setInterruptionFilter = null; val a21: getNotificationPolicy = null; val a22: setNotificationPolicy = null; val a23: isNotificationPolicyAccessGranted = null; val a24: ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS = null; val a25: isNotificationListenerAccessGranted = null; val a26: getNotificationListenerAccess = null; val a27: onNotificationPosted = null; val a28: onNotificationRemoved = null; val a29: getCurrentRanking = null; val a30: getRank = null; val a31: getImportance = null; val a32: canShowBadge = null; val a33: getSmartActions = null; val a34: cloneLight = null; val a35: getOpPkg = null; val a36: isDismissable = null; val a37: getShelfIcon = null; val a38: REASON_CLICK = null; val a39: REASON_SNOOZED = null; val a40: REASON_TIMEOUT = null; val a41: HINT_HOST_DISABLE_EFFECTS = null; val a42: BIND_NOTIFICATION_LISTENER_SERVICE = null; val a43: notification = null; val a44: ranking = null; val a45: listener = null; val a46: statusBar = null; val a47: NotificationListener = null; val a48: RankingListener = null; val a49: android = null; val a50: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: NotificationListenerService = null; val a1: StatusBarNotification = null; val a2: RankingMap = null; val a3: ConditionProviderService = null; val a4: NotificationAssistantService = null; val a5: INotificationManager = null; val a6: INotificationListener = null; val a7: NotificationManagerService = null; val a8: NotificationListeners = null; val a9: NotificationEntry = null; val a10: NotificationRecord = null; val a11: NotificationHistory = null; val a12: NotificationStats = null; val a13: getHistoricalNotifications = null; val a14: getActiveNotificationKeys = null; val a15: getSnoozedNotificationKeys = null; val a16: unsnoozeNotification = null; val a17: clearAllNotifications = null; val a18: getListenerHints = null; val a19: getInterruptionFilter = null; val a20: setInterruptionFilter = null; val a21: getNotificationPolicy = null; val a22: setNotificationPolicy = null; val a23: isNotificationPolicyAccessGranted = null; val a24: ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS = null; val a25: isNotificationListenerAccessGranted = null; val a26: getNotificationListenerAccess = null; val a27: onNotificationPosted = null; val a28: onNotificationRemoved = null; val a29: getCurrentRanking = null; val a30: getRank = null; val a31: getImportance = null; val a32: canShowBadge = null; val a33: getSmartActions = null; val a34: cloneLight = null; val a35: getOpPkg = null; val a36: isDismissable = null; val a37: getShelfIcon = null; val a38: REASON_CLICK = null; val a39: REASON_SNOOZED = null; val a40: REASON_TIMEOUT = null; val a41: HINT_HOST_DISABLE_EFFECTS = null; val a42: BIND_NOTIFICATION_LISTENER_SERVICE = null; val a43: notification = null; val a44: ranking = null; val a45: listener = null; val a46: statusBar = null; val a47: NotificationListener = null; val a48: RankingListener = null; val a49: android = null; val a50: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun notiflistener379JsSwiftGroovyObjc() {
        // v0.1.379 notiflistener audit: JS Notification dyes as before and NotificationListenerService stays plain, Swift UNUserNotificationCenter dyes as before, Groovy RankingMap, ObjC UNUserNotificationCenter dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "Notification", "const", "NotificationPermission", "const", "requestPermission", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "ServiceWorkerRegistration", "const", "PushManager", "const", "PushSubscription", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = Notification; const a1 = NotificationPermission; const a2 = requestPermission; const a3 = permission; const a4 = onclick; const a5 = onclose; const a6 = onerror; const a7 = onshow; const a8 = maxActions; const a9 = actions; const a10 = badge; const a11 = body; const a12 = data; const a13 = dir; const a14 = icon; const a15 = image; const a16 = lang; const a17 = renotify; const a18 = requireInteraction; const a19 = silent; const a20 = tag; const a21 = timestamp; const a22 = title; const a23 = vibrate; const a24 = getNotifications; const a25 = showNotification; const a26 = ServiceWorkerRegistration; const a27 = PushManager; const a28 = PushSubscription; const a29 = NotificationListenerService; const a30 = StatusBarNotification; const a31 = RankingMap; const a32 = notification; const a33 = ranking; const a34 = window; const a35 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = Notification; const a1 = NotificationPermission; const a2 = requestPermission; const a3 = permission; const a4 = onclick; const a5 = onclose; const a6 = onerror; const a7 = onshow; const a8 = maxActions; const a9 = actions; const a10 = badge; const a11 = body; const a12 = data; const a13 = dir; const a14 = icon; const a15 = image; const a16 = lang; const a17 = renotify; const a18 = requireInteraction; const a19 = silent; const a20 = tag; const a21 = timestamp; const a22 = title; const a23 = vibrate; const a24 = getNotifications; const a25 = showNotification; const a26 = ServiceWorkerRegistration; const a27 = PushManager; const a28 = PushSubscription; const a29 = NotificationListenerService; const a30 = StatusBarNotification; const a31 = RankingMap; const a32 = notification; const a33 = ranking; const a34 = window; const a35 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "Notification", "const", "requestPermission", "const", "const", "const", "const", "PushManager", "const", "PushSubscription", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = Notification; const a1 = requestPermission; const a2 = permission; const a3 = getNotifications; const a4 = showNotification; const a5 = PushManager; const a6 = PushSubscription; const a7 = NotificationListenerService; const a8 = notification; const a9 = ranking; const a10 = window; const a11 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = Notification; const a1 = requestPermission; const a2 = permission; const a3 = getNotifications; const a4 = showNotification; const a5 = PushManager; const a6 = PushSubscription; const a7 = NotificationListenerService; const a8 = notification; const a9 = ranking; const a10 = window; const a11 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "Notification", "let", "NotificationPermission", "let", "requestPermission", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "ServiceWorkerRegistration", "let", "PushManager", "let", "PushSubscription", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: Notification = x; let a1: NotificationPermission = x; let a2: requestPermission = x; let a3: permission = x; let a4: onclick = x; let a5: onclose = x; let a6: onerror = x; let a7: onshow = x; let a8: maxActions = x; let a9: actions = x; let a10: badge = x; let a11: body = x; let a12: data = x; let a13: dir = x; let a14: icon = x; let a15: image = x; let a16: lang = x; let a17: renotify = x; let a18: requireInteraction = x; let a19: silent = x; let a20: tag = x; let a21: timestamp = x; let a22: title = x; let a23: vibrate = x; let a24: getNotifications = x; let a25: showNotification = x; let a26: ServiceWorkerRegistration = x; let a27: PushManager = x; let a28: PushSubscription = x; let a29: NotificationListenerService = x; let a30: StatusBarNotification = x; let a31: RankingMap = x; let a32: notification = x; let a33: ranking = x; let a34: window = x; let a35: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: Notification = x; let a1: NotificationPermission = x; let a2: requestPermission = x; let a3: permission = x; let a4: onclick = x; let a5: onclose = x; let a6: onerror = x; let a7: onshow = x; let a8: maxActions = x; let a9: actions = x; let a10: badge = x; let a11: body = x; let a12: data = x; let a13: dir = x; let a14: icon = x; let a15: image = x; let a16: lang = x; let a17: renotify = x; let a18: requireInteraction = x; let a19: silent = x; let a20: tag = x; let a21: timestamp = x; let a22: title = x; let a23: vibrate = x; let a24: getNotifications = x; let a25: showNotification = x; let a26: ServiceWorkerRegistration = x; let a27: PushManager = x; let a28: PushSubscription = x; let a29: NotificationListenerService = x; let a30: StatusBarNotification = x; let a31: RankingMap = x; let a32: notification = x; let a33: ranking = x; let a34: window = x; let a35: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "Notification", "let", "requestPermission", "let", "let", "let", "let", "PushManager", "let", "PushSubscription", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: Notification = x; let a1: requestPermission = x; let a2: permission = x; let a3: getNotifications = x; let a4: showNotification = x; let a5: PushManager = x; let a6: PushSubscription = x; let a7: NotificationListenerService = x; let a8: notification = x; let a9: ranking = x; let a10: window = x; let a11: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: Notification = x; let a1: requestPermission = x; let a2: permission = x; let a3: getNotifications = x; let a4: showNotification = x; let a5: PushManager = x; let a6: PushSubscription = x; let a7: NotificationListenerService = x; let a8: notification = x; let a9: ranking = x; let a10: window = x; let a11: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "UNUserNotificationCenter", "var", "UNNotificationRequest", "var", "UNNotificationContent", "var", "UNMutableNotificationContent", "var", "UNNotificationTrigger", "var", "UNNotificationSettings", "var", "UNAuthorizationStatus", "var", "UNNotificationCategory", "var", "UNNotificationAction", "var", "requestAuthorization", "var", "getNotificationSettings", "var", "var", "removePendingNotificationRequests", "var", "removeAllPendingNotificationRequests", "var", "getPendingNotificationRequests", "var", "getDeliveredNotifications", "var", "removeDeliveredNotifications", "var", "removeAllDeliveredNotifications", "var", "setNotificationCategories", "var", "getNotificationCategories", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: UNUserNotificationCenter = x; var a1: UNNotificationRequest = x; var a2: UNNotificationContent = x; var a3: UNMutableNotificationContent = x; var a4: UNNotificationTrigger = x; var a5: UNNotificationSettings = x; var a6: UNAuthorizationStatus = x; var a7: UNNotificationCategory = x; var a8: UNNotificationAction = x; var a9: requestAuthorization = x; var a10: getNotificationSettings = x; var a11: add = x; var a12: removePendingNotificationRequests = x; var a13: removeAllPendingNotificationRequests = x; var a14: getPendingNotificationRequests = x; var a15: getDeliveredNotifications = x; var a16: removeDeliveredNotifications = x; var a17: removeAllDeliveredNotifications = x; var a18: setNotificationCategories = x; var a19: getNotificationCategories = x; var a20: current = x; var a21: delegate = x; var a22: NotificationListenerService = x; var a23: notification = x; var a24: ranking = x; var a25: listener = x; var a26: uikit = x; var a27: usernotifications = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UNUserNotificationCenter = x; var a1: UNNotificationRequest = x; var a2: UNNotificationContent = x; var a3: UNMutableNotificationContent = x; var a4: UNNotificationTrigger = x; var a5: UNNotificationSettings = x; var a6: UNAuthorizationStatus = x; var a7: UNNotificationCategory = x; var a8: UNNotificationAction = x; var a9: requestAuthorization = x; var a10: getNotificationSettings = x; var a11: add = x; var a12: removePendingNotificationRequests = x; var a13: removeAllPendingNotificationRequests = x; var a14: getPendingNotificationRequests = x; var a15: getDeliveredNotifications = x; var a16: removeDeliveredNotifications = x; var a17: removeAllDeliveredNotifications = x; var a18: setNotificationCategories = x; var a19: getNotificationCategories = x; var a20: current = x; var a21: delegate = x; var a22: NotificationListenerService = x; var a23: notification = x; var a24: ranking = x; var a25: listener = x; var a26: uikit = x; var a27: usernotifications = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "UNUserNotificationCenter", "var", "UNNotificationRequest", "var", "UNMutableNotificationContent", "var", "requestAuthorization", "var", "getNotificationSettings", "var", "removePendingNotificationRequests", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: UNUserNotificationCenter = x; var a1: UNNotificationRequest = x; var a2: UNMutableNotificationContent = x; var a3: requestAuthorization = x; var a4: getNotificationSettings = x; var a5: removePendingNotificationRequests = x; var a6: NotificationListenerService = x; var a7: notification = x; var a8: ranking = x; var a9: uikit = x; var a10: usernotifications = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UNUserNotificationCenter = x; var a1: UNNotificationRequest = x; var a2: UNMutableNotificationContent = x; var a3: requestAuthorization = x; var a4: getNotificationSettings = x; var a5: removePendingNotificationRequests = x; var a6: NotificationListenerService = x; var a7: notification = x; var a8: ranking = x; var a9: uikit = x; var a10: usernotifications = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("NotificationListenerService", "null", "StatusBarNotification", "null", "RankingMap", "null", "NotificationManager", "null", "Notification", "null", "NotificationChannel", "null", "NotificationChannelGroup", "null", "NotificationCompat", "null", "NotificationManagerCompat", "null", "null", "onNotificationPosted", "null", "onNotificationRemoved", "null", "onNotificationRankingUpdate", "null", "onListenerConnected", "null", "onListenerDisconnected", "null", "onNotificationChannelModified", "null", "onNotificationChannelGroupModified", "null", "onInterruptionFilterChanged", "null", "onListenerHintsChanged", "null", "getActiveNotifications", "null", "getSnoozedNotifications", "null", "getCurrentRanking", "null", "cancelNotification", "null", "cancelAllNotifications", "null", "snoozeNotification", "null", "requestListenerHints", "null", "requestRebind", "null", "requestUnbind", "null", "getNotificationChannel", "null", "getNotificationChannels", "null", "getNotificationChannelGroups", "null", "updateNotificationChannelFromPrivilegedListener", "null", "null", "BIND_NOTIFICATION_LISTENER_SERVICE", "null", "ACTION_NOTIFICATION_LISTENER_SETTINGS", "null", "ACTION_NOTIFICATION_LISTENER_DETAIL_SETTINGS", "null", "null", "null", "SERVICE_INTERFACE", "null", "HINT_HOST_DISABLE_EFFECTS", "null", "HINT_HOST_DISABLE_CALL_EFFECTS", "null", "HINT_HOST_DISABLE_NOTIFICATION_EFFECTS", "null", "null", "REASON_CLICK", "null", "REASON_CANCEL", "null", "REASON_CANCEL_ALL", "null", "REASON_ERROR", "null", "REASON_PACKAGE_CHANGED", "null", "REASON_USER_STOPPED", "null", "REASON_PACKAGE_BANNED", "null", "REASON_APP_CANCEL", "null", "REASON_APP_CANCEL_ALL", "null", "REASON_LISTENER_CANCEL", "null", "REASON_LISTENER_CANCEL_ALL", "null", "REASON_GROUP_SUMMARY_CANCELED", "null", "REASON_GROUP_OPTIMIZATION", "null", "REASON_PACKAGE_SUSPENDED", "null", "REASON_PROFILE_TURNED_OFF", "null", "REASON_UNAUTOBUNDLED", "null", "REASON_CHANNEL_BANNED", "null", "REASON_SNOOZED", "null", "REASON_TIMEOUT", "null", "REASON_CHANNEL_REMOVED", "null", "REASON_CLEAR_DATA", "null", "REASON_ASSISTANT_CANCEL", "null", "SUPPRESSED_EFFECT_SCREEN_OFF", "null", "SUPPRESSED_EFFECT_SCREEN_ON", "null", "SUPPRESSED_EFFECT_STATUS_BAR", "null", "SUPPRESSED_EFFECT_PEEK", "null", "SUPPRESSED_EFFECT_AMBIENT", "null", "SUPPRESSED_EFFECT_NOTIFICATION_LIST", "null", "SUPPRESSED_EFFECT_BADGE", "null", "SUPPRESSED_EFFECT_LIGHTS", "null", "SUPPRESSED_EFFECTS_ALL", "null", "INTERRUPTION_FILTER_NONE", "null", "INTERRUPTION_FILTER_PRIORITY", "null", "INTERRUPTION_FILTER_ALL", "null", "INTERRUPTION_FILTER_ALARMS", "null", "INTERRUPTION_FILTER_UNKNOWN", "null", "null", "getImportance", "null", "getImportanceExplanation", "null", "null", "getOverrideGroupKey", "null", "getVisibilityOverride", "null", "getSuppressedVisualEffects", "null", "getLastAudiblyAlertedMillis", "null", "getUserSentiment", "null", "isAmbient", "null", "getRankingAdjustment", "null", "canShowBadge", "null", "getSmartActions", "null", "getPackageName", "null", "null", "null", "getPostTime", "null", "isClearable", "null", "null", "null", "getUid", "null", "getInitialPid", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("NotificationListenerService a0 = null; StatusBarNotification a1 = null; RankingMap a2 = null; NotificationManager a3 = null; Notification a4 = null; NotificationChannel a5 = null; NotificationChannelGroup a6 = null; NotificationCompat a7 = null; NotificationManagerCompat a8 = null; Ranking a9 = null; onNotificationPosted a10 = null; onNotificationRemoved a11 = null; onNotificationRankingUpdate a12 = null; onListenerConnected a13 = null; onListenerDisconnected a14 = null; onNotificationChannelModified a15 = null; onNotificationChannelGroupModified a16 = null; onInterruptionFilterChanged a17 = null; onListenerHintsChanged a18 = null; getActiveNotifications a19 = null; getSnoozedNotifications a20 = null; getCurrentRanking a21 = null; cancelNotification a22 = null; cancelAllNotifications a23 = null; snoozeNotification a24 = null; requestListenerHints a25 = null; requestRebind a26 = null; requestUnbind a27 = null; getNotificationChannel a28 = null; getNotificationChannels a29 = null; getNotificationChannelGroups a30 = null; updateNotificationChannelFromPrivilegedListener a31 = null; migrateNotificationFilter a32 = null; BIND_NOTIFICATION_LISTENER_SERVICE a33 = null; ACTION_NOTIFICATION_LISTENER_SETTINGS a34 = null; ACTION_NOTIFICATION_LISTENER_DETAIL_SETTINGS a35 = null; ACTION_NOTIFICATION_POLICY_ACCESS_DETAIL_SETTINGS a36 = null; EXTRA_NOTIFICATION_LISTENER_FILTER_TYPES a37 = null; SERVICE_INTERFACE a38 = null; HINT_HOST_DISABLE_EFFECTS a39 = null; HINT_HOST_DISABLE_CALL_EFFECTS a40 = null; HINT_HOST_DISABLE_NOTIFICATION_EFFECTS a41 = null; HINT_HOST_DISABLE_THUMBNAIL_EFFECTS a42 = null; REASON_CLICK a43 = null; REASON_CANCEL a44 = null; REASON_CANCEL_ALL a45 = null; REASON_ERROR a46 = null; REASON_PACKAGE_CHANGED a47 = null; REASON_USER_STOPPED a48 = null; REASON_PACKAGE_BANNED a49 = null; REASON_APP_CANCEL a50 = null; REASON_APP_CANCEL_ALL a51 = null; REASON_LISTENER_CANCEL a52 = null; REASON_LISTENER_CANCEL_ALL a53 = null; REASON_GROUP_SUMMARY_CANCELED a54 = null; REASON_GROUP_OPTIMIZATION a55 = null; REASON_PACKAGE_SUSPENDED a56 = null; REASON_PROFILE_TURNED_OFF a57 = null; REASON_UNAUTOBUNDLED a58 = null; REASON_CHANNEL_BANNED a59 = null; REASON_SNOOZED a60 = null; REASON_TIMEOUT a61 = null; REASON_CHANNEL_REMOVED a62 = null; REASON_CLEAR_DATA a63 = null; REASON_ASSISTANT_CANCEL a64 = null; SUPPRESSED_EFFECT_SCREEN_OFF a65 = null; SUPPRESSED_EFFECT_SCREEN_ON a66 = null; SUPPRESSED_EFFECT_STATUS_BAR a67 = null; SUPPRESSED_EFFECT_PEEK a68 = null; SUPPRESSED_EFFECT_AMBIENT a69 = null; SUPPRESSED_EFFECT_NOTIFICATION_LIST a70 = null; SUPPRESSED_EFFECT_BADGE a71 = null; SUPPRESSED_EFFECT_LIGHTS a72 = null; SUPPRESSED_EFFECTS_ALL a73 = null; INTERRUPTION_FILTER_NONE a74 = null; INTERRUPTION_FILTER_PRIORITY a75 = null; INTERRUPTION_FILTER_ALL a76 = null; INTERRUPTION_FILTER_ALARMS a77 = null; INTERRUPTION_FILTER_UNKNOWN a78 = null; getRank a79 = null; getImportance a80 = null; getImportanceExplanation a81 = null; getChannel a82 = null; getOverrideGroupKey a83 = null; getVisibilityOverride a84 = null; getSuppressedVisualEffects a85 = null; getLastAudiblyAlertedMillis a86 = null; getUserSentiment a87 = null; isAmbient a88 = null; getRankingAdjustment a89 = null; canShowBadge a90 = null; getSmartActions a91 = null; getPackageName a92 = null; getKey a93 = null; getGroupKey a94 = null; getPostTime a95 = null; isClearable a96 = null; isOngoing a97 = null; getUser a98 = null; getUid a99 = null; getInitialPid a100 = null; isGroup a101 = null; getNotification a102 = null; getId a103 = null; getTag a104 = null; notification a105 = null; ranking a106 = null; listener a107 = null; statusBar a108 = null; NotificationListener a109 = null; RankingListener a110 = null; android a111 = null; androidx a112 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("NotificationListenerService a0 = null; StatusBarNotification a1 = null; RankingMap a2 = null; NotificationManager a3 = null; Notification a4 = null; NotificationChannel a5 = null; NotificationChannelGroup a6 = null; NotificationCompat a7 = null; NotificationManagerCompat a8 = null; Ranking a9 = null; onNotificationPosted a10 = null; onNotificationRemoved a11 = null; onNotificationRankingUpdate a12 = null; onListenerConnected a13 = null; onListenerDisconnected a14 = null; onNotificationChannelModified a15 = null; onNotificationChannelGroupModified a16 = null; onInterruptionFilterChanged a17 = null; onListenerHintsChanged a18 = null; getActiveNotifications a19 = null; getSnoozedNotifications a20 = null; getCurrentRanking a21 = null; cancelNotification a22 = null; cancelAllNotifications a23 = null; snoozeNotification a24 = null; requestListenerHints a25 = null; requestRebind a26 = null; requestUnbind a27 = null; getNotificationChannel a28 = null; getNotificationChannels a29 = null; getNotificationChannelGroups a30 = null; updateNotificationChannelFromPrivilegedListener a31 = null; migrateNotificationFilter a32 = null; BIND_NOTIFICATION_LISTENER_SERVICE a33 = null; ACTION_NOTIFICATION_LISTENER_SETTINGS a34 = null; ACTION_NOTIFICATION_LISTENER_DETAIL_SETTINGS a35 = null; ACTION_NOTIFICATION_POLICY_ACCESS_DETAIL_SETTINGS a36 = null; EXTRA_NOTIFICATION_LISTENER_FILTER_TYPES a37 = null; SERVICE_INTERFACE a38 = null; HINT_HOST_DISABLE_EFFECTS a39 = null; HINT_HOST_DISABLE_CALL_EFFECTS a40 = null; HINT_HOST_DISABLE_NOTIFICATION_EFFECTS a41 = null; HINT_HOST_DISABLE_THUMBNAIL_EFFECTS a42 = null; REASON_CLICK a43 = null; REASON_CANCEL a44 = null; REASON_CANCEL_ALL a45 = null; REASON_ERROR a46 = null; REASON_PACKAGE_CHANGED a47 = null; REASON_USER_STOPPED a48 = null; REASON_PACKAGE_BANNED a49 = null; REASON_APP_CANCEL a50 = null; REASON_APP_CANCEL_ALL a51 = null; REASON_LISTENER_CANCEL a52 = null; REASON_LISTENER_CANCEL_ALL a53 = null; REASON_GROUP_SUMMARY_CANCELED a54 = null; REASON_GROUP_OPTIMIZATION a55 = null; REASON_PACKAGE_SUSPENDED a56 = null; REASON_PROFILE_TURNED_OFF a57 = null; REASON_UNAUTOBUNDLED a58 = null; REASON_CHANNEL_BANNED a59 = null; REASON_SNOOZED a60 = null; REASON_TIMEOUT a61 = null; REASON_CHANNEL_REMOVED a62 = null; REASON_CLEAR_DATA a63 = null; REASON_ASSISTANT_CANCEL a64 = null; SUPPRESSED_EFFECT_SCREEN_OFF a65 = null; SUPPRESSED_EFFECT_SCREEN_ON a66 = null; SUPPRESSED_EFFECT_STATUS_BAR a67 = null; SUPPRESSED_EFFECT_PEEK a68 = null; SUPPRESSED_EFFECT_AMBIENT a69 = null; SUPPRESSED_EFFECT_NOTIFICATION_LIST a70 = null; SUPPRESSED_EFFECT_BADGE a71 = null; SUPPRESSED_EFFECT_LIGHTS a72 = null; SUPPRESSED_EFFECTS_ALL a73 = null; INTERRUPTION_FILTER_NONE a74 = null; INTERRUPTION_FILTER_PRIORITY a75 = null; INTERRUPTION_FILTER_ALL a76 = null; INTERRUPTION_FILTER_ALARMS a77 = null; INTERRUPTION_FILTER_UNKNOWN a78 = null; getRank a79 = null; getImportance a80 = null; getImportanceExplanation a81 = null; getChannel a82 = null; getOverrideGroupKey a83 = null; getVisibilityOverride a84 = null; getSuppressedVisualEffects a85 = null; getLastAudiblyAlertedMillis a86 = null; getUserSentiment a87 = null; isAmbient a88 = null; getRankingAdjustment a89 = null; canShowBadge a90 = null; getSmartActions a91 = null; getPackageName a92 = null; getKey a93 = null; getGroupKey a94 = null; getPostTime a95 = null; isClearable a96 = null; isOngoing a97 = null; getUser a98 = null; getUid a99 = null; getInitialPid a100 = null; isGroup a101 = null; getNotification a102 = null; getId a103 = null; getTag a104 = null; notification a105 = null; ranking a106 = null; listener a107 = null; statusBar a108 = null; NotificationListener a109 = null; RankingListener a110 = null; android a111 = null; androidx a112 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("NotificationListenerService", "null", "StatusBarNotification", "null", "RankingMap", "null", "ConditionProviderService", "null", "NotificationAssistantService", "null", "INotificationManager", "null", "INotificationListener", "null", "NotificationManagerService", "null", "NotificationListeners", "null", "NotificationEntry", "null", "NotificationRecord", "null", "NotificationHistory", "null", "NotificationStats", "null", "null", "null", "null", "null", "null", "null", "null", "setInterruptionFilter", "null", "getNotificationPolicy", "null", "setNotificationPolicy", "null", "isNotificationPolicyAccessGranted", "null", "ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS", "null", "null", "null", "onNotificationPosted", "null", "onNotificationRemoved", "null", "getCurrentRanking", "null", "null", "getImportance", "null", "canShowBadge", "null", "getSmartActions", "null", "null", "null", "null", "null", "REASON_CLICK", "null", "REASON_SNOOZED", "null", "REASON_TIMEOUT", "null", "HINT_HOST_DISABLE_EFFECTS", "null", "BIND_NOTIFICATION_LISTENER_SERVICE", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("NotificationListenerService a0 = null; StatusBarNotification a1 = null; RankingMap a2 = null; ConditionProviderService a3 = null; NotificationAssistantService a4 = null; INotificationManager a5 = null; INotificationListener a6 = null; NotificationManagerService a7 = null; NotificationListeners a8 = null; NotificationEntry a9 = null; NotificationRecord a10 = null; NotificationHistory a11 = null; NotificationStats a12 = null; getHistoricalNotifications a13 = null; getActiveNotificationKeys a14 = null; getSnoozedNotificationKeys a15 = null; unsnoozeNotification a16 = null; clearAllNotifications a17 = null; getListenerHints a18 = null; getInterruptionFilter a19 = null; setInterruptionFilter a20 = null; getNotificationPolicy a21 = null; setNotificationPolicy a22 = null; isNotificationPolicyAccessGranted a23 = null; ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS a24 = null; isNotificationListenerAccessGranted a25 = null; getNotificationListenerAccess a26 = null; onNotificationPosted a27 = null; onNotificationRemoved a28 = null; getCurrentRanking a29 = null; getRank a30 = null; getImportance a31 = null; canShowBadge a32 = null; getSmartActions a33 = null; cloneLight a34 = null; getOpPkg a35 = null; isDismissable a36 = null; getShelfIcon a37 = null; REASON_CLICK a38 = null; REASON_SNOOZED a39 = null; REASON_TIMEOUT a40 = null; HINT_HOST_DISABLE_EFFECTS a41 = null; BIND_NOTIFICATION_LISTENER_SERVICE a42 = null; notification a43 = null; ranking a44 = null; listener a45 = null; statusBar a46 = null; NotificationListener a47 = null; RankingListener a48 = null; android a49 = null; androidx a50 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("NotificationListenerService a0 = null; StatusBarNotification a1 = null; RankingMap a2 = null; ConditionProviderService a3 = null; NotificationAssistantService a4 = null; INotificationManager a5 = null; INotificationListener a6 = null; NotificationManagerService a7 = null; NotificationListeners a8 = null; NotificationEntry a9 = null; NotificationRecord a10 = null; NotificationHistory a11 = null; NotificationStats a12 = null; getHistoricalNotifications a13 = null; getActiveNotificationKeys a14 = null; getSnoozedNotificationKeys a15 = null; unsnoozeNotification a16 = null; clearAllNotifications a17 = null; getListenerHints a18 = null; getInterruptionFilter a19 = null; setInterruptionFilter a20 = null; getNotificationPolicy a21 = null; setNotificationPolicy a22 = null; isNotificationPolicyAccessGranted a23 = null; ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS a24 = null; isNotificationListenerAccessGranted a25 = null; getNotificationListenerAccess a26 = null; onNotificationPosted a27 = null; onNotificationRemoved a28 = null; getCurrentRanking a29 = null; getRank a30 = null; getImportance a31 = null; canShowBadge a32 = null; getSmartActions a33 = null; cloneLight a34 = null; getOpPkg a35 = null; isDismissable a36 = null; getShelfIcon a37 = null; REASON_CLICK a38 = null; REASON_SNOOZED a39 = null; REASON_TIMEOUT a40 = null; HINT_HOST_DISABLE_EFFECTS a41 = null; BIND_NOTIFICATION_LISTENER_SERVICE a42 = null; notification a43 = null; ranking a44 = null; listener a45 = null; statusBar a46 = null; NotificationListener a47 = null; RankingListener a48 = null; android a49 = null; androidx a50 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("UNUserNotificationCenter", "nil", "UNNotificationRequest", "nil", "UNMutableNotificationContent", "nil", "UNNotificationTrigger", "nil", "currentNotificationCenter", "nil", "requestAuthorizationWithOptions", "nil", "getNotificationSettingsWithCompletionHandler", "nil", "nil", "getPendingNotificationRequestsWithCompletionHandler", "nil", "removePendingNotificationRequestsWithIdentifiers", "nil", "getDeliveredNotificationsWithCompletionHandler", "nil", "removeDeliveredNotificationsWithIdentifiers", "nil", "setNotificationCategories", "nil", "getNotificationCategoriesWithCompletionHandler", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UNUserNotificationCenter *a0 = nil; UNNotificationRequest *a1 = nil; UNMutableNotificationContent *a2 = nil; UNNotificationTrigger *a3 = nil; currentNotificationCenter *a4 = nil; requestAuthorizationWithOptions *a5 = nil; getNotificationSettingsWithCompletionHandler *a6 = nil; addNotificationRequest *a7 = nil; getPendingNotificationRequestsWithCompletionHandler *a8 = nil; removePendingNotificationRequestsWithIdentifiers *a9 = nil; getDeliveredNotificationsWithCompletionHandler *a10 = nil; removeDeliveredNotificationsWithIdentifiers *a11 = nil; setNotificationCategories *a12 = nil; getNotificationCategoriesWithCompletionHandler *a13 = nil; NotificationListenerService *a14 = nil; notification *a15 = nil; ranking *a16 = nil; foundation *a17 = nil; usernotifications *a18 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UNUserNotificationCenter *a0 = nil; UNNotificationRequest *a1 = nil; UNMutableNotificationContent *a2 = nil; UNNotificationTrigger *a3 = nil; currentNotificationCenter *a4 = nil; requestAuthorizationWithOptions *a5 = nil; getNotificationSettingsWithCompletionHandler *a6 = nil; addNotificationRequest *a7 = nil; getPendingNotificationRequestsWithCompletionHandler *a8 = nil; removePendingNotificationRequestsWithIdentifiers *a9 = nil; getDeliveredNotificationsWithCompletionHandler *a10 = nil; removeDeliveredNotificationsWithIdentifiers *a11 = nil; setNotificationCategories *a12 = nil; getNotificationCategoriesWithCompletionHandler *a13 = nil; NotificationListenerService *a14 = nil; notification *a15 = nil; ranking *a16 = nil; foundation *a17 = nil; usernotifications *a18 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("UNUserNotificationCenter", "nil", "UNNotificationRequest", "nil", "UNMutableNotificationContent", "nil", "currentNotificationCenter", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UNUserNotificationCenter *a0 = nil; UNNotificationRequest *a1 = nil; UNMutableNotificationContent *a2 = nil; currentNotificationCenter *a3 = nil; addNotificationRequest *a4 = nil; NotificationListenerService *a5 = nil; notification *a6 = nil; ranking *a7 = nil; foundation *a8 = nil; usernotifications *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UNUserNotificationCenter *a0 = nil; UNNotificationRequest *a1 = nil; UNMutableNotificationContent *a2 = nil; currentNotificationCenter *a3 = nil; addNotificationRequest *a4 = nil; NotificationListenerService *a5 = nil; notification *a6 = nil; ranking *a7 = nil; foundation *a8 = nil; usernotifications *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun notiflistener379DartCsHtmlPythonConfirm() {
        // v0.1.379 notiflistener audit: Dart NotificationListenerService stays plain and FlutterLocalNotificationsPlugin dyes as before, C# ToastNotificationManager dyes as before; HTML data-notification and lang dye as before, Python NotificationListenerService stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "FlutterLocalNotificationsPlugin", "var", "AndroidNotificationDetails", "var", "DarwinNotificationDetails", "var", "IOSNotificationDetails", "var", "NotificationDetails", "var", "show", "var", "zonedSchedule", "var", "periodicallyShow", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: FlutterLocalNotificationsPlugin = x; var a1: AndroidNotificationDetails = x; var a2: DarwinNotificationDetails = x; var a3: IOSNotificationDetails = x; var a4: NotificationDetails = x; var a5: show = x; var a6: zonedSchedule = x; var a7: periodicallyShow = x; var a8: cancel = x; var a9: cancelAll = x; var a10: getNotificationAppLaunchDetails = x; var a11: initialize = x; var a12: requestNotificationsPermission = x; var a13: NotificationListenerService = x; var a14: StatusBarNotification = x; var a15: RankingMap = x; var a16: notification = x; var a17: ranking = x; var a18: flutter = x; var a19: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: FlutterLocalNotificationsPlugin = x; var a1: AndroidNotificationDetails = x; var a2: DarwinNotificationDetails = x; var a3: IOSNotificationDetails = x; var a4: NotificationDetails = x; var a5: show = x; var a6: zonedSchedule = x; var a7: periodicallyShow = x; var a8: cancel = x; var a9: cancelAll = x; var a10: getNotificationAppLaunchDetails = x; var a11: initialize = x; var a12: requestNotificationsPermission = x; var a13: NotificationListenerService = x; var a14: StatusBarNotification = x; var a15: RankingMap = x; var a16: notification = x; var a17: ranking = x; var a18: flutter = x; var a19: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "FlutterLocalNotificationsPlugin", "var", "AndroidNotificationDetails", "var", "NotificationDetails", "var", "show", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: FlutterLocalNotificationsPlugin = x; var a1: AndroidNotificationDetails = x; var a2: NotificationDetails = x; var a3: show = x; var a4: cancelAll = x; var a5: NotificationListenerService = x; var a6: notification = x; var a7: ranking = x; var a8: flutter = x; var a9: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: FlutterLocalNotificationsPlugin = x; var a1: AndroidNotificationDetails = x; var a2: NotificationDetails = x; var a3: show = x; var a4: cancelAll = x; var a5: NotificationListenerService = x; var a6: notification = x; var a7: ranking = x; var a8: flutter = x; var a9: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("ToastNotificationManager", "null", "ToastNotifier", "null", "ToastNotification", "null", "ScheduledToastNotification", "null", "CreateToastNotifier", "null", "GetScheduledToastNotifications", "null", "null", "null", "null", "UNUserNotificationCenter", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("ToastNotificationManager a0 = null; ToastNotifier a1 = null; ToastNotification a2 = null; ScheduledToastNotification a3 = null; CreateToastNotifier a4 = null; GetScheduledToastNotifications a5 = null; NotificationListenerService a6 = null; StatusBarNotification a7 = null; RankingMap a8 = null; UNUserNotificationCenter a9 = null; notification a10 = null; ranking a11 = null; windows a12 = null; system a13 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ToastNotificationManager a0 = null; ToastNotifier a1 = null; ToastNotification a2 = null; ScheduledToastNotification a3 = null; CreateToastNotifier a4 = null; GetScheduledToastNotifications a5 = null; NotificationListenerService a6 = null; StatusBarNotification a7 = null; RankingMap a8 = null; UNUserNotificationCenter a9 = null; notification a10 = null; ranking a11 = null; windows a12 = null; system a13 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("ToastNotificationManager", "null", "ToastNotifier", "null", "ToastNotification", "null", "CreateToastNotifier", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("ToastNotificationManager a0 = null; ToastNotifier a1 = null; ToastNotification a2 = null; CreateToastNotifier a3 = null; NotificationListenerService a4 = null; notification a5 = null; ranking a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ToastNotificationManager a0 = null; ToastNotifier a1 = null; ToastNotification a2 = null; CreateToastNotifier a3 = null; NotificationListenerService a4 = null; notification a5 = null; ranking a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-notification", "lang", "</div", "<script", "</script"),
            keywords("<div data-notification=\"app\" lang=\"en\"></div><script>const a = notification;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-notification=\"app\" lang=\"en\"></div><script>const a = notification;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-notification", "lang", "</div", "<script", "</script"),
            keywords("<div data-notification=\"app\" lang=\"en\"></div><script>const a = notification;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-notification=\"app\" lang=\"en\"></div><script>const a = notification;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = NotificationListenerService\nb = StatusBarNotification\nc = RankingMap\nd = UNUserNotificationCenter\ne = notification\nf = ranking\ng = listener\nh = Tk\ni = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = NotificationListenerService\nb = StatusBarNotification\nc = RankingMap\nd = UNUserNotificationCenter\ne = notification\nf = ranking\ng = listener\nh = Tk\ni = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = NotificationListenerService\nb = StatusBarNotification\nc = RankingMap\nd = UNUserNotificationCenter\ne = notification\nf = ranking\ng = listener\nh = Tk\ni = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = NotificationListenerService\nb = StatusBarNotification\nc = RankingMap\nd = UNUserNotificationCenter\ne = notification\nf = ranking\ng = listener\nh = Tk\ni = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: NotificationListenerService = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: NotificationListenerService = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 379\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 379\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 379\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 379\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = NotificationListenerService\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = NotificationListenerService\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 379; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 379; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 379\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 379\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 379\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 379\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 379; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 379; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 379; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 379; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: NotificationListenerService = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: NotificationListenerService = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 379\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 379\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 379\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 379\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = NotificationListenerService\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = NotificationListenerService\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 379; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 379; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 379\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 379\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 379\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 379\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 379; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 379; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 379; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 379; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("NotificationManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("NotificationManager true", SyntaxLanguage.PLAIN)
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
            keywords("NotificationManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("NotificationManager true", SyntaxLanguage.PLAIN)
        )
    }
}
