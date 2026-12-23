package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageNotifDeepTest: notifdeep audit tests
 * in v0.1.432 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageNotifDeepTest {

    @Test
    fun notifdeep432KotlinJavaScala() {
        // v0.1.432 notifdeep audit: Kotlin MessagingStyle and setBubbleMetadata, Java MessagingStyle, Scala MessagingStyle, NotificationCompat dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "NotificationManager", "val", "Notification", "val", "NotificationChannel", "val", "NotificationChannelGroup", "val", "NotificationCompat", "val", "NotificationManagerCompat", "val", "RemoteViews", "val", "PendingIntent", "val", "StatusBarNotification", "val", "NotificationListenerService", "val", "MediaStyle", "val", "RemoteInput", "val", "ShortcutInfoCompat", "val", "setPublicVersion", "val", "setChronometerCountDown", "val", "setLocusId", "val", "VISIBILITY_PUBLIC", "val", "MessagingStyle", "val", "BubbleMetadata", "val", "BigTextStyle", "val", "BigPictureStyle", "val", "InboxStyle", "val", "DecoratedCustomViewStyle", "val", "CallStyle", "val", "CarExtender", "val", "TvExtender", "val", "FLAG_LOCAL_ONLY", "val", "setBubbleMetadata", "val", "setStyle", "val", "addAction", "val", "setContentTitle", "val", "setContentText", "val", "setSmallIcon", "val", "setLargeIcon", "val", "setAutoCancel", "val", "setOngoing", "val", "setPriority", "val", "setCategory", "val", "setVisibility", "val", "setGroupSummary", "val", "setSortKey", "val", "setTimeoutAfter", "val", "setShowWhen", "val", "setBadgeIconType", "val", "setColorized", "val", "setForegroundServiceBehavior", "val", "setSilent", "val", "setOnlyAlertOnce", "val", "setLocalOnly", "val", "setUsesChronometer", "val", "setProgress", "val", "setFullScreenIntent", "val", "setContentIntent", "val", "setDeleteIntent", "val", "setSubText", "val", "setTicker", "val", "setChannelId", "val", "setShortcutId", "val", "addPerson", "val", "setRemoteInputHistory", "val", "setAllowSystemGeneratedContextualActions", "val", "IMPORTANCE_HIGH", "val", "IMPORTANCE_DEFAULT", "val", "IMPORTANCE_LOW", "val", "IMPORTANCE_MIN", "val", "IMPORTANCE_NONE", "val", "IMPORTANCE_UNSPECIFIED", "val", "CATEGORY_MESSAGE", "val", "CATEGORY_CALL", "val", "CATEGORY_EMAIL", "val", "CATEGORY_SOCIAL", "val", "CATEGORY_EVENT", "val", "CATEGORY_PROMO", "val", "CATEGORY_PROGRESS", "val", "CATEGORY_RECOMMENDATION", "val", "CATEGORY_REMINDER", "val", "CATEGORY_MISSED_CALL", "val", "CATEGORY_NAVIGATION", "val", "CATEGORY_WORKOUT", "val", "PRIORITY_MAX", "val", "PRIORITY_HIGH", "val", "PRIORITY_LOW", "val", "PRIORITY_MIN", "val", "FLAG_AUTO_CANCEL", "val", "FLAG_ONGOING_EVENT", "val", "FLAG_NO_CLEAR", "val", "FLAG_FOREGROUND_SERVICE", "val", "FLAG_GROUP_SUMMARY", "val", "FLAG_ONLY_ALERT_ONCE", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: NotificationManager = x; val a1: Notification = x; val a2: NotificationChannel = x; val a3: NotificationChannelGroup = x; val a4: NotificationCompat = x; val a5: NotificationManagerCompat = x; val a6: RemoteViews = x; val a7: PendingIntent = x; val a8: StatusBarNotification = x; val a9: NotificationListenerService = x; val a10: MediaStyle = x; val a11: RemoteInput = x; val a12: ShortcutInfoCompat = x; val a13: setPublicVersion = x; val a14: setChronometerCountDown = x; val a15: setLocusId = x; val a16: VISIBILITY_PUBLIC = x; val a17: MessagingStyle = x; val a18: BubbleMetadata = x; val a19: BigTextStyle = x; val a20: BigPictureStyle = x; val a21: InboxStyle = x; val a22: DecoratedCustomViewStyle = x; val a23: CallStyle = x; val a24: CarExtender = x; val a25: TvExtender = x; val a26: FLAG_LOCAL_ONLY = x; val a27: setBubbleMetadata = x; val a28: setStyle = x; val a29: addAction = x; val a30: setContentTitle = x; val a31: setContentText = x; val a32: setSmallIcon = x; val a33: setLargeIcon = x; val a34: setAutoCancel = x; val a35: setOngoing = x; val a36: setPriority = x; val a37: setCategory = x; val a38: setVisibility = x; val a39: setGroupSummary = x; val a40: setSortKey = x; val a41: setTimeoutAfter = x; val a42: setShowWhen = x; val a43: setBadgeIconType = x; val a44: setColorized = x; val a45: setForegroundServiceBehavior = x; val a46: setSilent = x; val a47: setOnlyAlertOnce = x; val a48: setLocalOnly = x; val a49: setUsesChronometer = x; val a50: setProgress = x; val a51: setFullScreenIntent = x; val a52: setContentIntent = x; val a53: setDeleteIntent = x; val a54: setSubText = x; val a55: setTicker = x; val a56: setChannelId = x; val a57: setShortcutId = x; val a58: addPerson = x; val a59: setRemoteInputHistory = x; val a60: setAllowSystemGeneratedContextualActions = x; val a61: IMPORTANCE_HIGH = x; val a62: IMPORTANCE_DEFAULT = x; val a63: IMPORTANCE_LOW = x; val a64: IMPORTANCE_MIN = x; val a65: IMPORTANCE_NONE = x; val a66: IMPORTANCE_UNSPECIFIED = x; val a67: CATEGORY_MESSAGE = x; val a68: CATEGORY_CALL = x; val a69: CATEGORY_EMAIL = x; val a70: CATEGORY_SOCIAL = x; val a71: CATEGORY_EVENT = x; val a72: CATEGORY_PROMO = x; val a73: CATEGORY_PROGRESS = x; val a74: CATEGORY_RECOMMENDATION = x; val a75: CATEGORY_REMINDER = x; val a76: CATEGORY_MISSED_CALL = x; val a77: CATEGORY_NAVIGATION = x; val a78: CATEGORY_WORKOUT = x; val a79: PRIORITY_MAX = x; val a80: PRIORITY_HIGH = x; val a81: PRIORITY_LOW = x; val a82: PRIORITY_MIN = x; val a83: FLAG_AUTO_CANCEL = x; val a84: FLAG_ONGOING_EVENT = x; val a85: FLAG_NO_CLEAR = x; val a86: FLAG_FOREGROUND_SERVICE = x; val a87: FLAG_GROUP_SUMMARY = x; val a88: FLAG_ONLY_ALERT_ONCE = x; val a89: notification = x; val a90: bubble = x; val a91: messaging = x; val a92: style = x; val a93: android = x; val a94: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: NotificationManager = x; val a1: Notification = x; val a2: NotificationChannel = x; val a3: NotificationChannelGroup = x; val a4: NotificationCompat = x; val a5: NotificationManagerCompat = x; val a6: RemoteViews = x; val a7: PendingIntent = x; val a8: StatusBarNotification = x; val a9: NotificationListenerService = x; val a10: MediaStyle = x; val a11: RemoteInput = x; val a12: ShortcutInfoCompat = x; val a13: setPublicVersion = x; val a14: setChronometerCountDown = x; val a15: setLocusId = x; val a16: VISIBILITY_PUBLIC = x; val a17: MessagingStyle = x; val a18: BubbleMetadata = x; val a19: BigTextStyle = x; val a20: BigPictureStyle = x; val a21: InboxStyle = x; val a22: DecoratedCustomViewStyle = x; val a23: CallStyle = x; val a24: CarExtender = x; val a25: TvExtender = x; val a26: FLAG_LOCAL_ONLY = x; val a27: setBubbleMetadata = x; val a28: setStyle = x; val a29: addAction = x; val a30: setContentTitle = x; val a31: setContentText = x; val a32: setSmallIcon = x; val a33: setLargeIcon = x; val a34: setAutoCancel = x; val a35: setOngoing = x; val a36: setPriority = x; val a37: setCategory = x; val a38: setVisibility = x; val a39: setGroupSummary = x; val a40: setSortKey = x; val a41: setTimeoutAfter = x; val a42: setShowWhen = x; val a43: setBadgeIconType = x; val a44: setColorized = x; val a45: setForegroundServiceBehavior = x; val a46: setSilent = x; val a47: setOnlyAlertOnce = x; val a48: setLocalOnly = x; val a49: setUsesChronometer = x; val a50: setProgress = x; val a51: setFullScreenIntent = x; val a52: setContentIntent = x; val a53: setDeleteIntent = x; val a54: setSubText = x; val a55: setTicker = x; val a56: setChannelId = x; val a57: setShortcutId = x; val a58: addPerson = x; val a59: setRemoteInputHistory = x; val a60: setAllowSystemGeneratedContextualActions = x; val a61: IMPORTANCE_HIGH = x; val a62: IMPORTANCE_DEFAULT = x; val a63: IMPORTANCE_LOW = x; val a64: IMPORTANCE_MIN = x; val a65: IMPORTANCE_NONE = x; val a66: IMPORTANCE_UNSPECIFIED = x; val a67: CATEGORY_MESSAGE = x; val a68: CATEGORY_CALL = x; val a69: CATEGORY_EMAIL = x; val a70: CATEGORY_SOCIAL = x; val a71: CATEGORY_EVENT = x; val a72: CATEGORY_PROMO = x; val a73: CATEGORY_PROGRESS = x; val a74: CATEGORY_RECOMMENDATION = x; val a75: CATEGORY_REMINDER = x; val a76: CATEGORY_MISSED_CALL = x; val a77: CATEGORY_NAVIGATION = x; val a78: CATEGORY_WORKOUT = x; val a79: PRIORITY_MAX = x; val a80: PRIORITY_HIGH = x; val a81: PRIORITY_LOW = x; val a82: PRIORITY_MIN = x; val a83: FLAG_AUTO_CANCEL = x; val a84: FLAG_ONGOING_EVENT = x; val a85: FLAG_NO_CLEAR = x; val a86: FLAG_FOREGROUND_SERVICE = x; val a87: FLAG_GROUP_SUMMARY = x; val a88: FLAG_ONLY_ALERT_ONCE = x; val a89: notification = x; val a90: bubble = x; val a91: messaging = x; val a92: style = x; val a93: android = x; val a94: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "PENDING", "val", "val", "val", "val", "true"),
            keywords("val a0: notification = x; val a1: bubble = x; val a2: messaging = x; val a3: style = x; val a4: person = x; val a5: action = x; val a6: channel = x; val a7: importance = x; val a8: priority = x; val a9: category = x; val a10: badge = x; val a11: alert = x; val a12: ongoing = x; val a13: silent = x; val a14: ticker = x; val a15: OK = x; val a16: ERROR = x; val a17: PENDING = x; val a18: ACTIVE = x; val a19: android = x; val a20: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: notification = x; val a1: bubble = x; val a2: messaging = x; val a3: style = x; val a4: person = x; val a5: action = x; val a6: channel = x; val a7: importance = x; val a8: priority = x; val a9: category = x; val a10: badge = x; val a11: alert = x; val a12: ongoing = x; val a13: silent = x; val a14: ticker = x; val a15: OK = x; val a16: ERROR = x; val a17: PENDING = x; val a18: ACTIVE = x; val a19: android = x; val a20: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("NotificationManager", "null", "Notification", "null", "NotificationChannel", "null", "NotificationChannelGroup", "null", "NotificationCompat", "null", "NotificationManagerCompat", "null", "RemoteViews", "null", "PendingIntent", "null", "StatusBarNotification", "null", "NotificationListenerService", "null", "MediaStyle", "null", "RemoteInput", "null", "ShortcutInfoCompat", "null", "setPublicVersion", "null", "setChronometerCountDown", "null", "setLocusId", "null", "VISIBILITY_PUBLIC", "null", "MessagingStyle", "null", "BubbleMetadata", "null", "BigTextStyle", "null", "BigPictureStyle", "null", "InboxStyle", "null", "DecoratedCustomViewStyle", "null", "CallStyle", "null", "CarExtender", "null", "TvExtender", "null", "FLAG_LOCAL_ONLY", "null", "setBubbleMetadata", "null", "setStyle", "null", "addAction", "null", "setContentTitle", "null", "setContentText", "null", "setSmallIcon", "null", "setLargeIcon", "null", "setAutoCancel", "null", "setOngoing", "null", "setPriority", "null", "setCategory", "null", "setVisibility", "null", "setGroupSummary", "null", "setSortKey", "null", "setTimeoutAfter", "null", "setShowWhen", "null", "setBadgeIconType", "null", "setColorized", "null", "setForegroundServiceBehavior", "null", "setSilent", "null", "setOnlyAlertOnce", "null", "setLocalOnly", "null", "setUsesChronometer", "null", "setProgress", "null", "setFullScreenIntent", "null", "setContentIntent", "null", "setDeleteIntent", "null", "setSubText", "null", "setTicker", "null", "setChannelId", "null", "setShortcutId", "null", "addPerson", "null", "setRemoteInputHistory", "null", "setAllowSystemGeneratedContextualActions", "null", "IMPORTANCE_HIGH", "null", "IMPORTANCE_DEFAULT", "null", "IMPORTANCE_LOW", "null", "IMPORTANCE_MIN", "null", "IMPORTANCE_NONE", "null", "IMPORTANCE_UNSPECIFIED", "null", "CATEGORY_MESSAGE", "null", "CATEGORY_CALL", "null", "CATEGORY_EMAIL", "null", "CATEGORY_SOCIAL", "null", "CATEGORY_EVENT", "null", "CATEGORY_PROMO", "null", "CATEGORY_PROGRESS", "null", "CATEGORY_RECOMMENDATION", "null", "CATEGORY_REMINDER", "null", "CATEGORY_MISSED_CALL", "null", "CATEGORY_NAVIGATION", "null", "CATEGORY_WORKOUT", "null", "PRIORITY_MAX", "null", "PRIORITY_HIGH", "null", "PRIORITY_LOW", "null", "PRIORITY_MIN", "null", "FLAG_AUTO_CANCEL", "null", "FLAG_ONGOING_EVENT", "null", "FLAG_NO_CLEAR", "null", "FLAG_FOREGROUND_SERVICE", "null", "FLAG_GROUP_SUMMARY", "null", "FLAG_ONLY_ALERT_ONCE", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("NotificationManager a0 = null; Notification a1 = null; NotificationChannel a2 = null; NotificationChannelGroup a3 = null; NotificationCompat a4 = null; NotificationManagerCompat a5 = null; RemoteViews a6 = null; PendingIntent a7 = null; StatusBarNotification a8 = null; NotificationListenerService a9 = null; MediaStyle a10 = null; RemoteInput a11 = null; ShortcutInfoCompat a12 = null; setPublicVersion a13 = null; setChronometerCountDown a14 = null; setLocusId a15 = null; VISIBILITY_PUBLIC a16 = null; MessagingStyle a17 = null; BubbleMetadata a18 = null; BigTextStyle a19 = null; BigPictureStyle a20 = null; InboxStyle a21 = null; DecoratedCustomViewStyle a22 = null; CallStyle a23 = null; CarExtender a24 = null; TvExtender a25 = null; FLAG_LOCAL_ONLY a26 = null; setBubbleMetadata a27 = null; setStyle a28 = null; addAction a29 = null; setContentTitle a30 = null; setContentText a31 = null; setSmallIcon a32 = null; setLargeIcon a33 = null; setAutoCancel a34 = null; setOngoing a35 = null; setPriority a36 = null; setCategory a37 = null; setVisibility a38 = null; setGroupSummary a39 = null; setSortKey a40 = null; setTimeoutAfter a41 = null; setShowWhen a42 = null; setBadgeIconType a43 = null; setColorized a44 = null; setForegroundServiceBehavior a45 = null; setSilent a46 = null; setOnlyAlertOnce a47 = null; setLocalOnly a48 = null; setUsesChronometer a49 = null; setProgress a50 = null; setFullScreenIntent a51 = null; setContentIntent a52 = null; setDeleteIntent a53 = null; setSubText a54 = null; setTicker a55 = null; setChannelId a56 = null; setShortcutId a57 = null; addPerson a58 = null; setRemoteInputHistory a59 = null; setAllowSystemGeneratedContextualActions a60 = null; IMPORTANCE_HIGH a61 = null; IMPORTANCE_DEFAULT a62 = null; IMPORTANCE_LOW a63 = null; IMPORTANCE_MIN a64 = null; IMPORTANCE_NONE a65 = null; IMPORTANCE_UNSPECIFIED a66 = null; CATEGORY_MESSAGE a67 = null; CATEGORY_CALL a68 = null; CATEGORY_EMAIL a69 = null; CATEGORY_SOCIAL a70 = null; CATEGORY_EVENT a71 = null; CATEGORY_PROMO a72 = null; CATEGORY_PROGRESS a73 = null; CATEGORY_RECOMMENDATION a74 = null; CATEGORY_REMINDER a75 = null; CATEGORY_MISSED_CALL a76 = null; CATEGORY_NAVIGATION a77 = null; CATEGORY_WORKOUT a78 = null; PRIORITY_MAX a79 = null; PRIORITY_HIGH a80 = null; PRIORITY_LOW a81 = null; PRIORITY_MIN a82 = null; FLAG_AUTO_CANCEL a83 = null; FLAG_ONGOING_EVENT a84 = null; FLAG_NO_CLEAR a85 = null; FLAG_FOREGROUND_SERVICE a86 = null; FLAG_GROUP_SUMMARY a87 = null; FLAG_ONLY_ALERT_ONCE a88 = null; notification a89 = null; bubble a90 = null; messaging a91 = null; style a92 = null; android a93 = null; androidx a94 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("NotificationManager a0 = null; Notification a1 = null; NotificationChannel a2 = null; NotificationChannelGroup a3 = null; NotificationCompat a4 = null; NotificationManagerCompat a5 = null; RemoteViews a6 = null; PendingIntent a7 = null; StatusBarNotification a8 = null; NotificationListenerService a9 = null; MediaStyle a10 = null; RemoteInput a11 = null; ShortcutInfoCompat a12 = null; setPublicVersion a13 = null; setChronometerCountDown a14 = null; setLocusId a15 = null; VISIBILITY_PUBLIC a16 = null; MessagingStyle a17 = null; BubbleMetadata a18 = null; BigTextStyle a19 = null; BigPictureStyle a20 = null; InboxStyle a21 = null; DecoratedCustomViewStyle a22 = null; CallStyle a23 = null; CarExtender a24 = null; TvExtender a25 = null; FLAG_LOCAL_ONLY a26 = null; setBubbleMetadata a27 = null; setStyle a28 = null; addAction a29 = null; setContentTitle a30 = null; setContentText a31 = null; setSmallIcon a32 = null; setLargeIcon a33 = null; setAutoCancel a34 = null; setOngoing a35 = null; setPriority a36 = null; setCategory a37 = null; setVisibility a38 = null; setGroupSummary a39 = null; setSortKey a40 = null; setTimeoutAfter a41 = null; setShowWhen a42 = null; setBadgeIconType a43 = null; setColorized a44 = null; setForegroundServiceBehavior a45 = null; setSilent a46 = null; setOnlyAlertOnce a47 = null; setLocalOnly a48 = null; setUsesChronometer a49 = null; setProgress a50 = null; setFullScreenIntent a51 = null; setContentIntent a52 = null; setDeleteIntent a53 = null; setSubText a54 = null; setTicker a55 = null; setChannelId a56 = null; setShortcutId a57 = null; addPerson a58 = null; setRemoteInputHistory a59 = null; setAllowSystemGeneratedContextualActions a60 = null; IMPORTANCE_HIGH a61 = null; IMPORTANCE_DEFAULT a62 = null; IMPORTANCE_LOW a63 = null; IMPORTANCE_MIN a64 = null; IMPORTANCE_NONE a65 = null; IMPORTANCE_UNSPECIFIED a66 = null; CATEGORY_MESSAGE a67 = null; CATEGORY_CALL a68 = null; CATEGORY_EMAIL a69 = null; CATEGORY_SOCIAL a70 = null; CATEGORY_EVENT a71 = null; CATEGORY_PROMO a72 = null; CATEGORY_PROGRESS a73 = null; CATEGORY_RECOMMENDATION a74 = null; CATEGORY_REMINDER a75 = null; CATEGORY_MISSED_CALL a76 = null; CATEGORY_NAVIGATION a77 = null; CATEGORY_WORKOUT a78 = null; PRIORITY_MAX a79 = null; PRIORITY_HIGH a80 = null; PRIORITY_LOW a81 = null; PRIORITY_MIN a82 = null; FLAG_AUTO_CANCEL a83 = null; FLAG_ONGOING_EVENT a84 = null; FLAG_NO_CLEAR a85 = null; FLAG_FOREGROUND_SERVICE a86 = null; FLAG_GROUP_SUMMARY a87 = null; FLAG_ONLY_ALERT_ONCE a88 = null; notification a89 = null; bubble a90 = null; messaging a91 = null; style a92 = null; android a93 = null; androidx a94 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "boolean", "true"),
            keywords("notification a0 = null; bubble a1 = null; messaging a2 = null; style a3 = null; person a4 = null; action a5 = null; channel a6 = null; importance a7 = null; priority a8 = null; category a9 = null; badge a10 = null; alert a11 = null; ongoing a12 = null; silent a13 = null; ticker a14 = null; OK a15 = null; ERROR a16 = null; PENDING a17 = null; ACTIVE a18 = null; android a19 = null; androidx a20 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("notification a0 = null; bubble a1 = null; messaging a2 = null; style a3 = null; person a4 = null; action a5 = null; channel a6 = null; importance a7 = null; priority a8 = null; category a9 = null; badge a10 = null; alert a11 = null; ongoing a12 = null; silent a13 = null; ticker a14 = null; OK a15 = null; ERROR a16 = null; PENDING a17 = null; ACTIVE a18 = null; android a19 = null; androidx a20 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "NotificationManager", "null", "val", "Notification", "null", "val", "NotificationChannel", "null", "val", "NotificationChannelGroup", "null", "val", "NotificationCompat", "null", "val", "NotificationManagerCompat", "null", "val", "RemoteViews", "null", "val", "PendingIntent", "null", "val", "StatusBarNotification", "null", "val", "NotificationListenerService", "null", "val", "MediaStyle", "null", "val", "RemoteInput", "null", "val", "ShortcutInfoCompat", "null", "val", "setPublicVersion", "null", "val", "setChronometerCountDown", "null", "val", "setLocusId", "null", "val", "VISIBILITY_PUBLIC", "null", "val", "MessagingStyle", "null", "val", "BubbleMetadata", "null", "val", "BigTextStyle", "null", "val", "BigPictureStyle", "null", "val", "InboxStyle", "null", "val", "DecoratedCustomViewStyle", "null", "val", "CallStyle", "null", "val", "CarExtender", "null", "val", "TvExtender", "null", "val", "FLAG_LOCAL_ONLY", "null", "val", "setBubbleMetadata", "null", "val", "setStyle", "null", "val", "addAction", "null", "val", "setContentTitle", "null", "val", "setContentText", "null", "val", "setSmallIcon", "null", "val", "setLargeIcon", "null", "val", "setAutoCancel", "null", "val", "setOngoing", "null", "val", "setPriority", "null", "val", "setCategory", "null", "val", "setVisibility", "null", "val", "setGroupSummary", "null", "val", "setSortKey", "null", "val", "setTimeoutAfter", "null", "val", "setShowWhen", "null", "val", "setBadgeIconType", "null", "val", "setColorized", "null", "val", "setForegroundServiceBehavior", "null", "val", "setSilent", "null", "val", "setOnlyAlertOnce", "null", "val", "setLocalOnly", "null", "val", "setUsesChronometer", "null", "val", "setProgress", "null", "val", "setFullScreenIntent", "null", "val", "setContentIntent", "null", "val", "setDeleteIntent", "null", "val", "setSubText", "null", "val", "setTicker", "null", "val", "setChannelId", "null", "val", "setShortcutId", "null", "val", "addPerson", "null", "val", "setRemoteInputHistory", "null", "val", "setAllowSystemGeneratedContextualActions", "null", "val", "IMPORTANCE_HIGH", "null", "val", "IMPORTANCE_DEFAULT", "null", "val", "IMPORTANCE_LOW", "null", "val", "IMPORTANCE_MIN", "null", "val", "IMPORTANCE_NONE", "null", "val", "IMPORTANCE_UNSPECIFIED", "null", "val", "CATEGORY_MESSAGE", "null", "val", "CATEGORY_CALL", "null", "val", "CATEGORY_EMAIL", "null", "val", "CATEGORY_SOCIAL", "null", "val", "CATEGORY_EVENT", "null", "val", "CATEGORY_PROMO", "null", "val", "CATEGORY_PROGRESS", "null", "val", "CATEGORY_RECOMMENDATION", "null", "val", "CATEGORY_REMINDER", "null", "val", "CATEGORY_MISSED_CALL", "null", "val", "CATEGORY_NAVIGATION", "null", "val", "CATEGORY_WORKOUT", "null", "val", "PRIORITY_MAX", "null", "val", "PRIORITY_HIGH", "null", "val", "PRIORITY_LOW", "null", "val", "PRIORITY_MIN", "null", "val", "FLAG_AUTO_CANCEL", "null", "val", "FLAG_ONGOING_EVENT", "null", "val", "FLAG_NO_CLEAR", "null", "val", "FLAG_FOREGROUND_SERVICE", "null", "val", "FLAG_GROUP_SUMMARY", "null", "val", "FLAG_ONLY_ALERT_ONCE", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: NotificationManager = null; val a1: Notification = null; val a2: NotificationChannel = null; val a3: NotificationChannelGroup = null; val a4: NotificationCompat = null; val a5: NotificationManagerCompat = null; val a6: RemoteViews = null; val a7: PendingIntent = null; val a8: StatusBarNotification = null; val a9: NotificationListenerService = null; val a10: MediaStyle = null; val a11: RemoteInput = null; val a12: ShortcutInfoCompat = null; val a13: setPublicVersion = null; val a14: setChronometerCountDown = null; val a15: setLocusId = null; val a16: VISIBILITY_PUBLIC = null; val a17: MessagingStyle = null; val a18: BubbleMetadata = null; val a19: BigTextStyle = null; val a20: BigPictureStyle = null; val a21: InboxStyle = null; val a22: DecoratedCustomViewStyle = null; val a23: CallStyle = null; val a24: CarExtender = null; val a25: TvExtender = null; val a26: FLAG_LOCAL_ONLY = null; val a27: setBubbleMetadata = null; val a28: setStyle = null; val a29: addAction = null; val a30: setContentTitle = null; val a31: setContentText = null; val a32: setSmallIcon = null; val a33: setLargeIcon = null; val a34: setAutoCancel = null; val a35: setOngoing = null; val a36: setPriority = null; val a37: setCategory = null; val a38: setVisibility = null; val a39: setGroupSummary = null; val a40: setSortKey = null; val a41: setTimeoutAfter = null; val a42: setShowWhen = null; val a43: setBadgeIconType = null; val a44: setColorized = null; val a45: setForegroundServiceBehavior = null; val a46: setSilent = null; val a47: setOnlyAlertOnce = null; val a48: setLocalOnly = null; val a49: setUsesChronometer = null; val a50: setProgress = null; val a51: setFullScreenIntent = null; val a52: setContentIntent = null; val a53: setDeleteIntent = null; val a54: setSubText = null; val a55: setTicker = null; val a56: setChannelId = null; val a57: setShortcutId = null; val a58: addPerson = null; val a59: setRemoteInputHistory = null; val a60: setAllowSystemGeneratedContextualActions = null; val a61: IMPORTANCE_HIGH = null; val a62: IMPORTANCE_DEFAULT = null; val a63: IMPORTANCE_LOW = null; val a64: IMPORTANCE_MIN = null; val a65: IMPORTANCE_NONE = null; val a66: IMPORTANCE_UNSPECIFIED = null; val a67: CATEGORY_MESSAGE = null; val a68: CATEGORY_CALL = null; val a69: CATEGORY_EMAIL = null; val a70: CATEGORY_SOCIAL = null; val a71: CATEGORY_EVENT = null; val a72: CATEGORY_PROMO = null; val a73: CATEGORY_PROGRESS = null; val a74: CATEGORY_RECOMMENDATION = null; val a75: CATEGORY_REMINDER = null; val a76: CATEGORY_MISSED_CALL = null; val a77: CATEGORY_NAVIGATION = null; val a78: CATEGORY_WORKOUT = null; val a79: PRIORITY_MAX = null; val a80: PRIORITY_HIGH = null; val a81: PRIORITY_LOW = null; val a82: PRIORITY_MIN = null; val a83: FLAG_AUTO_CANCEL = null; val a84: FLAG_ONGOING_EVENT = null; val a85: FLAG_NO_CLEAR = null; val a86: FLAG_FOREGROUND_SERVICE = null; val a87: FLAG_GROUP_SUMMARY = null; val a88: FLAG_ONLY_ALERT_ONCE = null; val a89: notification = null; val a90: bubble = null; val a91: messaging = null; val a92: style = null; val a93: android = null; val a94: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: NotificationManager = null; val a1: Notification = null; val a2: NotificationChannel = null; val a3: NotificationChannelGroup = null; val a4: NotificationCompat = null; val a5: NotificationManagerCompat = null; val a6: RemoteViews = null; val a7: PendingIntent = null; val a8: StatusBarNotification = null; val a9: NotificationListenerService = null; val a10: MediaStyle = null; val a11: RemoteInput = null; val a12: ShortcutInfoCompat = null; val a13: setPublicVersion = null; val a14: setChronometerCountDown = null; val a15: setLocusId = null; val a16: VISIBILITY_PUBLIC = null; val a17: MessagingStyle = null; val a18: BubbleMetadata = null; val a19: BigTextStyle = null; val a20: BigPictureStyle = null; val a21: InboxStyle = null; val a22: DecoratedCustomViewStyle = null; val a23: CallStyle = null; val a24: CarExtender = null; val a25: TvExtender = null; val a26: FLAG_LOCAL_ONLY = null; val a27: setBubbleMetadata = null; val a28: setStyle = null; val a29: addAction = null; val a30: setContentTitle = null; val a31: setContentText = null; val a32: setSmallIcon = null; val a33: setLargeIcon = null; val a34: setAutoCancel = null; val a35: setOngoing = null; val a36: setPriority = null; val a37: setCategory = null; val a38: setVisibility = null; val a39: setGroupSummary = null; val a40: setSortKey = null; val a41: setTimeoutAfter = null; val a42: setShowWhen = null; val a43: setBadgeIconType = null; val a44: setColorized = null; val a45: setForegroundServiceBehavior = null; val a46: setSilent = null; val a47: setOnlyAlertOnce = null; val a48: setLocalOnly = null; val a49: setUsesChronometer = null; val a50: setProgress = null; val a51: setFullScreenIntent = null; val a52: setContentIntent = null; val a53: setDeleteIntent = null; val a54: setSubText = null; val a55: setTicker = null; val a56: setChannelId = null; val a57: setShortcutId = null; val a58: addPerson = null; val a59: setRemoteInputHistory = null; val a60: setAllowSystemGeneratedContextualActions = null; val a61: IMPORTANCE_HIGH = null; val a62: IMPORTANCE_DEFAULT = null; val a63: IMPORTANCE_LOW = null; val a64: IMPORTANCE_MIN = null; val a65: IMPORTANCE_NONE = null; val a66: IMPORTANCE_UNSPECIFIED = null; val a67: CATEGORY_MESSAGE = null; val a68: CATEGORY_CALL = null; val a69: CATEGORY_EMAIL = null; val a70: CATEGORY_SOCIAL = null; val a71: CATEGORY_EVENT = null; val a72: CATEGORY_PROMO = null; val a73: CATEGORY_PROGRESS = null; val a74: CATEGORY_RECOMMENDATION = null; val a75: CATEGORY_REMINDER = null; val a76: CATEGORY_MISSED_CALL = null; val a77: CATEGORY_NAVIGATION = null; val a78: CATEGORY_WORKOUT = null; val a79: PRIORITY_MAX = null; val a80: PRIORITY_HIGH = null; val a81: PRIORITY_LOW = null; val a82: PRIORITY_MIN = null; val a83: FLAG_AUTO_CANCEL = null; val a84: FLAG_ONGOING_EVENT = null; val a85: FLAG_NO_CLEAR = null; val a86: FLAG_FOREGROUND_SERVICE = null; val a87: FLAG_GROUP_SUMMARY = null; val a88: FLAG_ONLY_ALERT_ONCE = null; val a89: notification = null; val a90: bubble = null; val a91: messaging = null; val a92: style = null; val a93: android = null; val a94: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "PENDING", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: notification = null; val a1: bubble = null; val a2: messaging = null; val a3: style = null; val a4: person = null; val a5: action = null; val a6: channel = null; val a7: importance = null; val a8: priority = null; val a9: category = null; val a10: badge = null; val a11: alert = null; val a12: ongoing = null; val a13: silent = null; val a14: ticker = null; val a15: OK = null; val a16: ERROR = null; val a17: PENDING = null; val a18: ACTIVE = null; val a19: android = null; val a20: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: notification = null; val a1: bubble = null; val a2: messaging = null; val a3: style = null; val a4: person = null; val a5: action = null; val a6: channel = null; val a7: importance = null; val a8: priority = null; val a9: category = null; val a10: badge = null; val a11: alert = null; val a12: ongoing = null; val a13: silent = null; val a14: ticker = null; val a15: OK = null; val a16: ERROR = null; val a17: PENDING = null; val a18: ACTIVE = null; val a19: android = null; val a20: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun notifdeep432JsSwiftGroovyObjc() {
        // v0.1.432 notifdeep audit: JS MessagingStyle stays plain and window dyes as before, Swift UNUserNotificationCenter dyes as before, Groovy MessagingStyle dyes, ObjC UNUserNotificationCenter dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = MessagingStyle; const a1 = window; const a2 = navigator; const a3 = notification; const a4 = bubble; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = MessagingStyle; const a1 = window; const a2 = navigator; const a3 = notification; const a4 = bubble; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = MessagingStyle; const a1 = window; const a2 = navigator; const a3 = notification; const a4 = bubble; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = MessagingStyle; const a1 = window; const a2 = navigator; const a3 = notification; const a4 = bubble; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: MessagingStyle = x; let a1: window = x; let a2: navigator = x; let a3: notification = x; let a4: bubble = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: MessagingStyle = x; let a1: window = x; let a2: navigator = x; let a3: notification = x; let a4: bubble = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: MessagingStyle = x; let a1: window = x; let a2: navigator = x; let a3: notification = x; let a4: bubble = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: MessagingStyle = x; let a1: window = x; let a2: navigator = x; let a3: notification = x; let a4: bubble = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "UNUserNotificationCenter", "var", "UNNotificationRequest", "var", "var", "var", "let", "true"),
            keywords("var a0: UNUserNotificationCenter = x; var a1: UNNotificationRequest = x; var a2: MessagingStyle = x; var a3: foundation = x; var a4: notification = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UNUserNotificationCenter = x; var a1: UNNotificationRequest = x; var a2: MessagingStyle = x; var a3: foundation = x; var a4: notification = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "UNUserNotificationCenter", "var", "UNNotificationRequest", "var", "var", "var", "let", "true"),
            keywords("var a0: UNUserNotificationCenter = x; var a1: UNNotificationRequest = x; var a2: MessagingStyle = x; var a3: foundation = x; var a4: notification = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UNUserNotificationCenter = x; var a1: UNNotificationRequest = x; var a2: MessagingStyle = x; var a3: foundation = x; var a4: notification = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("NotificationManager", "null", "Notification", "null", "NotificationChannel", "null", "NotificationChannelGroup", "null", "NotificationCompat", "null", "NotificationManagerCompat", "null", "RemoteViews", "null", "PendingIntent", "null", "StatusBarNotification", "null", "NotificationListenerService", "null", "MediaStyle", "null", "RemoteInput", "null", "ShortcutInfoCompat", "null", "setPublicVersion", "null", "setChronometerCountDown", "null", "setLocusId", "null", "VISIBILITY_PUBLIC", "null", "MessagingStyle", "null", "BubbleMetadata", "null", "BigTextStyle", "null", "BigPictureStyle", "null", "InboxStyle", "null", "DecoratedCustomViewStyle", "null", "CallStyle", "null", "CarExtender", "null", "TvExtender", "null", "FLAG_LOCAL_ONLY", "null", "setBubbleMetadata", "null", "setStyle", "null", "addAction", "null", "setContentTitle", "null", "setContentText", "null", "setSmallIcon", "null", "setLargeIcon", "null", "setAutoCancel", "null", "setOngoing", "null", "setPriority", "null", "setCategory", "null", "setVisibility", "null", "setGroupSummary", "null", "setSortKey", "null", "setTimeoutAfter", "null", "setShowWhen", "null", "setBadgeIconType", "null", "setColorized", "null", "setForegroundServiceBehavior", "null", "setSilent", "null", "setOnlyAlertOnce", "null", "setLocalOnly", "null", "setUsesChronometer", "null", "setProgress", "null", "setFullScreenIntent", "null", "setContentIntent", "null", "setDeleteIntent", "null", "setSubText", "null", "setTicker", "null", "setChannelId", "null", "setShortcutId", "null", "addPerson", "null", "setRemoteInputHistory", "null", "setAllowSystemGeneratedContextualActions", "null", "IMPORTANCE_HIGH", "null", "IMPORTANCE_DEFAULT", "null", "IMPORTANCE_LOW", "null", "IMPORTANCE_MIN", "null", "IMPORTANCE_NONE", "null", "IMPORTANCE_UNSPECIFIED", "null", "CATEGORY_MESSAGE", "null", "CATEGORY_CALL", "null", "CATEGORY_EMAIL", "null", "CATEGORY_SOCIAL", "null", "CATEGORY_EVENT", "null", "CATEGORY_PROMO", "null", "CATEGORY_PROGRESS", "null", "CATEGORY_RECOMMENDATION", "null", "CATEGORY_REMINDER", "null", "CATEGORY_MISSED_CALL", "null", "CATEGORY_NAVIGATION", "null", "CATEGORY_WORKOUT", "null", "PRIORITY_MAX", "null", "PRIORITY_HIGH", "null", "PRIORITY_LOW", "null", "PRIORITY_MIN", "null", "FLAG_AUTO_CANCEL", "null", "FLAG_ONGOING_EVENT", "null", "FLAG_NO_CLEAR", "null", "FLAG_FOREGROUND_SERVICE", "null", "FLAG_GROUP_SUMMARY", "null", "FLAG_ONLY_ALERT_ONCE", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("NotificationManager a0 = null; Notification a1 = null; NotificationChannel a2 = null; NotificationChannelGroup a3 = null; NotificationCompat a4 = null; NotificationManagerCompat a5 = null; RemoteViews a6 = null; PendingIntent a7 = null; StatusBarNotification a8 = null; NotificationListenerService a9 = null; MediaStyle a10 = null; RemoteInput a11 = null; ShortcutInfoCompat a12 = null; setPublicVersion a13 = null; setChronometerCountDown a14 = null; setLocusId a15 = null; VISIBILITY_PUBLIC a16 = null; MessagingStyle a17 = null; BubbleMetadata a18 = null; BigTextStyle a19 = null; BigPictureStyle a20 = null; InboxStyle a21 = null; DecoratedCustomViewStyle a22 = null; CallStyle a23 = null; CarExtender a24 = null; TvExtender a25 = null; FLAG_LOCAL_ONLY a26 = null; setBubbleMetadata a27 = null; setStyle a28 = null; addAction a29 = null; setContentTitle a30 = null; setContentText a31 = null; setSmallIcon a32 = null; setLargeIcon a33 = null; setAutoCancel a34 = null; setOngoing a35 = null; setPriority a36 = null; setCategory a37 = null; setVisibility a38 = null; setGroupSummary a39 = null; setSortKey a40 = null; setTimeoutAfter a41 = null; setShowWhen a42 = null; setBadgeIconType a43 = null; setColorized a44 = null; setForegroundServiceBehavior a45 = null; setSilent a46 = null; setOnlyAlertOnce a47 = null; setLocalOnly a48 = null; setUsesChronometer a49 = null; setProgress a50 = null; setFullScreenIntent a51 = null; setContentIntent a52 = null; setDeleteIntent a53 = null; setSubText a54 = null; setTicker a55 = null; setChannelId a56 = null; setShortcutId a57 = null; addPerson a58 = null; setRemoteInputHistory a59 = null; setAllowSystemGeneratedContextualActions a60 = null; IMPORTANCE_HIGH a61 = null; IMPORTANCE_DEFAULT a62 = null; IMPORTANCE_LOW a63 = null; IMPORTANCE_MIN a64 = null; IMPORTANCE_NONE a65 = null; IMPORTANCE_UNSPECIFIED a66 = null; CATEGORY_MESSAGE a67 = null; CATEGORY_CALL a68 = null; CATEGORY_EMAIL a69 = null; CATEGORY_SOCIAL a70 = null; CATEGORY_EVENT a71 = null; CATEGORY_PROMO a72 = null; CATEGORY_PROGRESS a73 = null; CATEGORY_RECOMMENDATION a74 = null; CATEGORY_REMINDER a75 = null; CATEGORY_MISSED_CALL a76 = null; CATEGORY_NAVIGATION a77 = null; CATEGORY_WORKOUT a78 = null; PRIORITY_MAX a79 = null; PRIORITY_HIGH a80 = null; PRIORITY_LOW a81 = null; PRIORITY_MIN a82 = null; FLAG_AUTO_CANCEL a83 = null; FLAG_ONGOING_EVENT a84 = null; FLAG_NO_CLEAR a85 = null; FLAG_FOREGROUND_SERVICE a86 = null; FLAG_GROUP_SUMMARY a87 = null; FLAG_ONLY_ALERT_ONCE a88 = null; notification a89 = null; bubble a90 = null; messaging a91 = null; style a92 = null; android a93 = null; androidx a94 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("NotificationManager a0 = null; Notification a1 = null; NotificationChannel a2 = null; NotificationChannelGroup a3 = null; NotificationCompat a4 = null; NotificationManagerCompat a5 = null; RemoteViews a6 = null; PendingIntent a7 = null; StatusBarNotification a8 = null; NotificationListenerService a9 = null; MediaStyle a10 = null; RemoteInput a11 = null; ShortcutInfoCompat a12 = null; setPublicVersion a13 = null; setChronometerCountDown a14 = null; setLocusId a15 = null; VISIBILITY_PUBLIC a16 = null; MessagingStyle a17 = null; BubbleMetadata a18 = null; BigTextStyle a19 = null; BigPictureStyle a20 = null; InboxStyle a21 = null; DecoratedCustomViewStyle a22 = null; CallStyle a23 = null; CarExtender a24 = null; TvExtender a25 = null; FLAG_LOCAL_ONLY a26 = null; setBubbleMetadata a27 = null; setStyle a28 = null; addAction a29 = null; setContentTitle a30 = null; setContentText a31 = null; setSmallIcon a32 = null; setLargeIcon a33 = null; setAutoCancel a34 = null; setOngoing a35 = null; setPriority a36 = null; setCategory a37 = null; setVisibility a38 = null; setGroupSummary a39 = null; setSortKey a40 = null; setTimeoutAfter a41 = null; setShowWhen a42 = null; setBadgeIconType a43 = null; setColorized a44 = null; setForegroundServiceBehavior a45 = null; setSilent a46 = null; setOnlyAlertOnce a47 = null; setLocalOnly a48 = null; setUsesChronometer a49 = null; setProgress a50 = null; setFullScreenIntent a51 = null; setContentIntent a52 = null; setDeleteIntent a53 = null; setSubText a54 = null; setTicker a55 = null; setChannelId a56 = null; setShortcutId a57 = null; addPerson a58 = null; setRemoteInputHistory a59 = null; setAllowSystemGeneratedContextualActions a60 = null; IMPORTANCE_HIGH a61 = null; IMPORTANCE_DEFAULT a62 = null; IMPORTANCE_LOW a63 = null; IMPORTANCE_MIN a64 = null; IMPORTANCE_NONE a65 = null; IMPORTANCE_UNSPECIFIED a66 = null; CATEGORY_MESSAGE a67 = null; CATEGORY_CALL a68 = null; CATEGORY_EMAIL a69 = null; CATEGORY_SOCIAL a70 = null; CATEGORY_EVENT a71 = null; CATEGORY_PROMO a72 = null; CATEGORY_PROGRESS a73 = null; CATEGORY_RECOMMENDATION a74 = null; CATEGORY_REMINDER a75 = null; CATEGORY_MISSED_CALL a76 = null; CATEGORY_NAVIGATION a77 = null; CATEGORY_WORKOUT a78 = null; PRIORITY_MAX a79 = null; PRIORITY_HIGH a80 = null; PRIORITY_LOW a81 = null; PRIORITY_MIN a82 = null; FLAG_AUTO_CANCEL a83 = null; FLAG_ONGOING_EVENT a84 = null; FLAG_NO_CLEAR a85 = null; FLAG_FOREGROUND_SERVICE a86 = null; FLAG_GROUP_SUMMARY a87 = null; FLAG_ONLY_ALERT_ONCE a88 = null; notification a89 = null; bubble a90 = null; messaging a91 = null; style a92 = null; android a93 = null; androidx a94 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "def", "true"),
            keywords("notification a0 = null; bubble a1 = null; messaging a2 = null; style a3 = null; person a4 = null; action a5 = null; channel a6 = null; importance a7 = null; priority a8 = null; category a9 = null; badge a10 = null; alert a11 = null; ongoing a12 = null; silent a13 = null; ticker a14 = null; OK a15 = null; ERROR a16 = null; PENDING a17 = null; ACTIVE a18 = null; android a19 = null; androidx a20 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("notification a0 = null; bubble a1 = null; messaging a2 = null; style a3 = null; person a4 = null; action a5 = null; channel a6 = null; importance a7 = null; priority a8 = null; category a9 = null; badge a10 = null; alert a11 = null; ongoing a12 = null; silent a13 = null; ticker a14 = null; OK a15 = null; ERROR a16 = null; PENDING a17 = null; ACTIVE a18 = null; android a19 = null; androidx a20 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("UNUserNotificationCenter", "nil", "UNNotificationRequest", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UNUserNotificationCenter *a0 = nil; UNNotificationRequest *a1 = nil; MessagingStyle *a2 = nil; foundation *a3 = nil; notification *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UNUserNotificationCenter *a0 = nil; UNNotificationRequest *a1 = nil; MessagingStyle *a2 = nil; foundation *a3 = nil; notification *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("UNUserNotificationCenter", "nil", "UNNotificationRequest", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UNUserNotificationCenter *a0 = nil; UNNotificationRequest *a1 = nil; MessagingStyle *a2 = nil; foundation *a3 = nil; notification *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UNUserNotificationCenter *a0 = nil; UNNotificationRequest *a1 = nil; MessagingStyle *a2 = nil; foundation *a3 = nil; notification *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun notifdeep432DartCsHtmlPythonConfirm() {
        // v0.1.432 notifdeep audit: Dart FlutterLocalNotificationsPlugin dyes as before and MessagingStyle stays plain, C# ToastNotificationManager dyes as before; HTML data-notification dyes as before, Python MessagingStyle stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "FlutterLocalNotificationsPlugin", "var", "NotificationDetails", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: FlutterLocalNotificationsPlugin = x; var a1: NotificationDetails = x; var a2: MessagingStyle = x; var a3: flutter = x; var a4: dart = x; var a5: notification = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: FlutterLocalNotificationsPlugin = x; var a1: NotificationDetails = x; var a2: MessagingStyle = x; var a3: flutter = x; var a4: dart = x; var a5: notification = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "FlutterLocalNotificationsPlugin", "var", "NotificationDetails", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: FlutterLocalNotificationsPlugin = x; var a1: NotificationDetails = x; var a2: MessagingStyle = x; var a3: flutter = x; var a4: dart = x; var a5: notification = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: FlutterLocalNotificationsPlugin = x; var a1: NotificationDetails = x; var a2: MessagingStyle = x; var a3: flutter = x; var a4: dart = x; var a5: notification = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("ToastNotificationManager", "null", "ToastNotification", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("ToastNotificationManager a0 = null; ToastNotification a1 = null; MessagingStyle a2 = null; windows a3 = null; system a4 = null; notification a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ToastNotificationManager a0 = null; ToastNotification a1 = null; MessagingStyle a2 = null; windows a3 = null; system a4 = null; notification a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("ToastNotificationManager", "null", "ToastNotification", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("ToastNotificationManager a0 = null; ToastNotification a1 = null; MessagingStyle a2 = null; windows a3 = null; system a4 = null; notification a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ToastNotificationManager a0 = null; ToastNotification a1 = null; MessagingStyle a2 = null; windows a3 = null; system a4 = null; notification a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-notification", "notification", "</div", "<script", "</script"),
            keywords("<div data-notification=\"secret\" notification=\"x\"></div><script>const a = notification;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-notification=\"secret\" notification=\"x\"></div><script>const a = notification;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-notification", "notification", "</div", "<script", "</script"),
            keywords("<div data-notification=\"secret\" notification=\"x\"></div><script>const a = notification;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-notification=\"secret\" notification=\"x\"></div><script>const a = notification;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = MessagingStyle\nb = notification\nc = bubble\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MessagingStyle\nb = notification\nc = bubble\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = MessagingStyle\nb = notification\nc = bubble\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MessagingStyle\nb = notification\nc = bubble\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: NotifDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: NotifDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 432\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 432\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 432\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 432\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = NotifDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = NotifDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 432; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 432; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 432\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 432\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 432\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 432\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 432; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 432; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 432; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 432; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: NotifDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: NotifDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 432\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 432\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 432\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 432\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = NotifDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = NotifDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 432; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 432; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 432\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 432\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 432\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 432\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 432; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 432; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 432; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 432; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("NotifDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("NotifDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("NotifDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("NotifDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
