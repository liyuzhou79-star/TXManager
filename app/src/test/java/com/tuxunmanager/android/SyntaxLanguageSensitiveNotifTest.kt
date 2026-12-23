package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageSensitiveNotifTest: sensitive-notif audit tests
 * in v0.1.407 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageSensitiveNotifTest {

    @Test
    fun sensitivenotif407KotlinJavaScala() {
        // v0.1.407 sensitive-notif audit: Kotlin SensitiveNotification and FLAG_SENSITIVE, Java setPublicVersion, Scala SensitiveNotification, NotificationManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "Notification", "val", "NotificationManager", "val", "NotificationChannel", "val", "VISIBILITY_PUBLIC", "val", "VISIBILITY_PRIVATE", "val", "VISIBILITY_SECRET", "val", "SensitiveNotification", "val", "SensitiveNotifications", "val", "NotificationPrivacy", "val", "PrivateNotification", "val", "SecretNotification", "val", "NotificationVisibility", "val", "LockscreenNotification", "val", "LockScreenNotification", "val", "NotificationRedaction", "val", "SensitiveContent", "val", "RedactedNotification", "val", "NotificationPreview", "val", "PrivateNotifications", "val", "SecretNotifications", "val", "PublicNotification", "val", "SensitiveNotificationContent", "val", "NotificationSensitiveContent", "val", "LockscreenPrivacy", "val", "LockScreenPrivacy", "val", "NotificationPrivacyManager", "val", "setPublicVersion", "val", "publicVersion", "val", "setLockscreenVisibility", "val", "getLockscreenVisibility", "val", "lockscreenVisibility", "val", "setSensitiveContent", "val", "sensitiveContent", "val", "isSensitiveContent", "val", "sensitiveNotification", "val", "redactSensitive", "val", "redactSensitiveNotifications", "val", "setRedactSensitiveNotifications", "val", "isRedactSensitiveNotifications", "val", "hideSensitiveContent", "val", "setNotificationVisibility", "val", "getNotificationVisibility", "val", "notificationVisibility", "val", "showOnLockscreen", "val", "setShowOnLockscreen", "val", "hideOnLockscreen", "val", "allowPrivateNotifications", "val", "setAllowPrivateNotifications", "val", "hidePrivateNotifications", "val", "markAsSensitive", "val", "FLAG_SENSITIVE", "val", "FLAG_SECRET", "val", "FLAG_REDACTED", "val", "VISIBILITY_HIDDEN", "val", "LOCK_SCREEN_ALLOW_PRIVATE_NOTIFICATIONS", "val", "LOCK_SCREEN_SHOW_NOTIFICATIONS", "val", "LOCK_SCREEN_SHOW_SENSITIVE_NOTIFICATIONS", "val", "SHOW_SENSITIVE_NOTIFICATIONS", "val", "HIDE_SENSITIVE_NOTIFICATIONS", "val", "ACTION_NOTIFICATION_PRIVACY_SETTINGS", "val", "EXTRA_SENSITIVE_NOTIFICATION", "val", "MANAGE_SENSITIVE_NOTIFICATIONS", "val", "ACTION_SENSITIVE_NOTIFICATION_SETTINGS", "val", "EXTRA_NOTIFICATION_VISIBILITY", "val", "FEATURE_SENSITIVE_NOTIFICATIONS", "val", "NOTIFICATION_PRIVACY_SERVICE", "val", "SENSITIVE_NOTIFICATION_SERVICE", "val", "val", "private", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: Notification = x; val a1: NotificationManager = x; val a2: NotificationChannel = x; val a3: VISIBILITY_PUBLIC = x; val a4: VISIBILITY_PRIVATE = x; val a5: VISIBILITY_SECRET = x; val a6: SensitiveNotification = x; val a7: SensitiveNotifications = x; val a8: NotificationPrivacy = x; val a9: PrivateNotification = x; val a10: SecretNotification = x; val a11: NotificationVisibility = x; val a12: LockscreenNotification = x; val a13: LockScreenNotification = x; val a14: NotificationRedaction = x; val a15: SensitiveContent = x; val a16: RedactedNotification = x; val a17: NotificationPreview = x; val a18: PrivateNotifications = x; val a19: SecretNotifications = x; val a20: PublicNotification = x; val a21: SensitiveNotificationContent = x; val a22: NotificationSensitiveContent = x; val a23: LockscreenPrivacy = x; val a24: LockScreenPrivacy = x; val a25: NotificationPrivacyManager = x; val a26: setPublicVersion = x; val a27: publicVersion = x; val a28: setLockscreenVisibility = x; val a29: getLockscreenVisibility = x; val a30: lockscreenVisibility = x; val a31: setSensitiveContent = x; val a32: sensitiveContent = x; val a33: isSensitiveContent = x; val a34: sensitiveNotification = x; val a35: redactSensitive = x; val a36: redactSensitiveNotifications = x; val a37: setRedactSensitiveNotifications = x; val a38: isRedactSensitiveNotifications = x; val a39: hideSensitiveContent = x; val a40: setNotificationVisibility = x; val a41: getNotificationVisibility = x; val a42: notificationVisibility = x; val a43: showOnLockscreen = x; val a44: setShowOnLockscreen = x; val a45: hideOnLockscreen = x; val a46: allowPrivateNotifications = x; val a47: setAllowPrivateNotifications = x; val a48: hidePrivateNotifications = x; val a49: markAsSensitive = x; val a50: FLAG_SENSITIVE = x; val a51: FLAG_SECRET = x; val a52: FLAG_REDACTED = x; val a53: VISIBILITY_HIDDEN = x; val a54: LOCK_SCREEN_ALLOW_PRIVATE_NOTIFICATIONS = x; val a55: LOCK_SCREEN_SHOW_NOTIFICATIONS = x; val a56: LOCK_SCREEN_SHOW_SENSITIVE_NOTIFICATIONS = x; val a57: SHOW_SENSITIVE_NOTIFICATIONS = x; val a58: HIDE_SENSITIVE_NOTIFICATIONS = x; val a59: ACTION_NOTIFICATION_PRIVACY_SETTINGS = x; val a60: EXTRA_SENSITIVE_NOTIFICATION = x; val a61: MANAGE_SENSITIVE_NOTIFICATIONS = x; val a62: ACTION_SENSITIVE_NOTIFICATION_SETTINGS = x; val a63: EXTRA_NOTIFICATION_VISIBILITY = x; val a64: FEATURE_SENSITIVE_NOTIFICATIONS = x; val a65: NOTIFICATION_PRIVACY_SERVICE = x; val a66: SENSITIVE_NOTIFICATION_SERVICE = x; val a67: sensitive = x; val a68: private = x; val a69: redact = x; val a70: visibility = x; val a71: lockscreen = x; val a72: preview = x; val a73: hidden = x; val a74: secret = x; val a75: android = x; val a76: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: Notification = x; val a1: NotificationManager = x; val a2: NotificationChannel = x; val a3: VISIBILITY_PUBLIC = x; val a4: VISIBILITY_PRIVATE = x; val a5: VISIBILITY_SECRET = x; val a6: SensitiveNotification = x; val a7: SensitiveNotifications = x; val a8: NotificationPrivacy = x; val a9: PrivateNotification = x; val a10: SecretNotification = x; val a11: NotificationVisibility = x; val a12: LockscreenNotification = x; val a13: LockScreenNotification = x; val a14: NotificationRedaction = x; val a15: SensitiveContent = x; val a16: RedactedNotification = x; val a17: NotificationPreview = x; val a18: PrivateNotifications = x; val a19: SecretNotifications = x; val a20: PublicNotification = x; val a21: SensitiveNotificationContent = x; val a22: NotificationSensitiveContent = x; val a23: LockscreenPrivacy = x; val a24: LockScreenPrivacy = x; val a25: NotificationPrivacyManager = x; val a26: setPublicVersion = x; val a27: publicVersion = x; val a28: setLockscreenVisibility = x; val a29: getLockscreenVisibility = x; val a30: lockscreenVisibility = x; val a31: setSensitiveContent = x; val a32: sensitiveContent = x; val a33: isSensitiveContent = x; val a34: sensitiveNotification = x; val a35: redactSensitive = x; val a36: redactSensitiveNotifications = x; val a37: setRedactSensitiveNotifications = x; val a38: isRedactSensitiveNotifications = x; val a39: hideSensitiveContent = x; val a40: setNotificationVisibility = x; val a41: getNotificationVisibility = x; val a42: notificationVisibility = x; val a43: showOnLockscreen = x; val a44: setShowOnLockscreen = x; val a45: hideOnLockscreen = x; val a46: allowPrivateNotifications = x; val a47: setAllowPrivateNotifications = x; val a48: hidePrivateNotifications = x; val a49: markAsSensitive = x; val a50: FLAG_SENSITIVE = x; val a51: FLAG_SECRET = x; val a52: FLAG_REDACTED = x; val a53: VISIBILITY_HIDDEN = x; val a54: LOCK_SCREEN_ALLOW_PRIVATE_NOTIFICATIONS = x; val a55: LOCK_SCREEN_SHOW_NOTIFICATIONS = x; val a56: LOCK_SCREEN_SHOW_SENSITIVE_NOTIFICATIONS = x; val a57: SHOW_SENSITIVE_NOTIFICATIONS = x; val a58: HIDE_SENSITIVE_NOTIFICATIONS = x; val a59: ACTION_NOTIFICATION_PRIVACY_SETTINGS = x; val a60: EXTRA_SENSITIVE_NOTIFICATION = x; val a61: MANAGE_SENSITIVE_NOTIFICATIONS = x; val a62: ACTION_SENSITIVE_NOTIFICATION_SETTINGS = x; val a63: EXTRA_NOTIFICATION_VISIBILITY = x; val a64: FEATURE_SENSITIVE_NOTIFICATIONS = x; val a65: NOTIFICATION_PRIVACY_SERVICE = x; val a66: SENSITIVE_NOTIFICATION_SERVICE = x; val a67: sensitive = x; val a68: private = x; val a69: redact = x; val a70: visibility = x; val a71: lockscreen = x; val a72: preview = x; val a73: hidden = x; val a74: secret = x; val a75: android = x; val a76: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "setVisibility", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "private", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: SensitiveNotificationManager = x; val a1: NotificationPrivacySettings = x; val a2: PrivateNotificationManager = x; val a3: RedactedContent = x; val a4: SensitiveContentNotification = x; val a5: SensitiveContentManager = x; val a6: setSensitive = x; val a7: isSensitive = x; val a8: setVisibility = x; val a9: getVisibility = x; val a10: setRedactSensitive = x; val a11: showSensitiveContent = x; val a12: setPrivateNotification = x; val a13: isPrivateNotification = x; val a14: markNotificationAsSensitive = x; val a15: isNotificationSensitive = x; val a16: setNotificationSensitive = x; val a17: SensitiveNotif = x; val a18: FLAG_PRIVATE_NOTIFICATION = x; val a19: sensitive = x; val a20: private = x; val a21: redact = x; val a22: visibility = x; val a23: lockscreen = x; val a24: preview = x; val a25: hidden = x; val a26: secret = x; val a27: android = x; val a28: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: SensitiveNotificationManager = x; val a1: NotificationPrivacySettings = x; val a2: PrivateNotificationManager = x; val a3: RedactedContent = x; val a4: SensitiveContentNotification = x; val a5: SensitiveContentManager = x; val a6: setSensitive = x; val a7: isSensitive = x; val a8: setVisibility = x; val a9: getVisibility = x; val a10: setRedactSensitive = x; val a11: showSensitiveContent = x; val a12: setPrivateNotification = x; val a13: isPrivateNotification = x; val a14: markNotificationAsSensitive = x; val a15: isNotificationSensitive = x; val a16: setNotificationSensitive = x; val a17: SensitiveNotif = x; val a18: FLAG_PRIVATE_NOTIFICATION = x; val a19: sensitive = x; val a20: private = x; val a21: redact = x; val a22: visibility = x; val a23: lockscreen = x; val a24: preview = x; val a25: hidden = x; val a26: secret = x; val a27: android = x; val a28: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("Notification", "null", "NotificationManager", "null", "NotificationChannel", "null", "VISIBILITY_PUBLIC", "null", "VISIBILITY_PRIVATE", "null", "VISIBILITY_SECRET", "null", "SensitiveNotification", "null", "SensitiveNotifications", "null", "NotificationPrivacy", "null", "PrivateNotification", "null", "SecretNotification", "null", "NotificationVisibility", "null", "LockscreenNotification", "null", "LockScreenNotification", "null", "NotificationRedaction", "null", "SensitiveContent", "null", "RedactedNotification", "null", "NotificationPreview", "null", "PrivateNotifications", "null", "SecretNotifications", "null", "PublicNotification", "null", "SensitiveNotificationContent", "null", "NotificationSensitiveContent", "null", "LockscreenPrivacy", "null", "LockScreenPrivacy", "null", "NotificationPrivacyManager", "null", "setPublicVersion", "null", "publicVersion", "null", "setLockscreenVisibility", "null", "getLockscreenVisibility", "null", "lockscreenVisibility", "null", "setSensitiveContent", "null", "sensitiveContent", "null", "isSensitiveContent", "null", "sensitiveNotification", "null", "redactSensitive", "null", "redactSensitiveNotifications", "null", "setRedactSensitiveNotifications", "null", "isRedactSensitiveNotifications", "null", "hideSensitiveContent", "null", "setNotificationVisibility", "null", "getNotificationVisibility", "null", "notificationVisibility", "null", "showOnLockscreen", "null", "setShowOnLockscreen", "null", "hideOnLockscreen", "null", "allowPrivateNotifications", "null", "setAllowPrivateNotifications", "null", "hidePrivateNotifications", "null", "markAsSensitive", "null", "FLAG_SENSITIVE", "null", "FLAG_SECRET", "null", "FLAG_REDACTED", "null", "VISIBILITY_HIDDEN", "null", "LOCK_SCREEN_ALLOW_PRIVATE_NOTIFICATIONS", "null", "LOCK_SCREEN_SHOW_NOTIFICATIONS", "null", "LOCK_SCREEN_SHOW_SENSITIVE_NOTIFICATIONS", "null", "SHOW_SENSITIVE_NOTIFICATIONS", "null", "HIDE_SENSITIVE_NOTIFICATIONS", "null", "ACTION_NOTIFICATION_PRIVACY_SETTINGS", "null", "EXTRA_SENSITIVE_NOTIFICATION", "null", "MANAGE_SENSITIVE_NOTIFICATIONS", "null", "ACTION_SENSITIVE_NOTIFICATION_SETTINGS", "null", "EXTRA_NOTIFICATION_VISIBILITY", "null", "FEATURE_SENSITIVE_NOTIFICATIONS", "null", "NOTIFICATION_PRIVACY_SERVICE", "null", "SENSITIVE_NOTIFICATION_SERVICE", "null", "null", "private", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("Notification a0 = null; NotificationManager a1 = null; NotificationChannel a2 = null; VISIBILITY_PUBLIC a3 = null; VISIBILITY_PRIVATE a4 = null; VISIBILITY_SECRET a5 = null; SensitiveNotification a6 = null; SensitiveNotifications a7 = null; NotificationPrivacy a8 = null; PrivateNotification a9 = null; SecretNotification a10 = null; NotificationVisibility a11 = null; LockscreenNotification a12 = null; LockScreenNotification a13 = null; NotificationRedaction a14 = null; SensitiveContent a15 = null; RedactedNotification a16 = null; NotificationPreview a17 = null; PrivateNotifications a18 = null; SecretNotifications a19 = null; PublicNotification a20 = null; SensitiveNotificationContent a21 = null; NotificationSensitiveContent a22 = null; LockscreenPrivacy a23 = null; LockScreenPrivacy a24 = null; NotificationPrivacyManager a25 = null; setPublicVersion a26 = null; publicVersion a27 = null; setLockscreenVisibility a28 = null; getLockscreenVisibility a29 = null; lockscreenVisibility a30 = null; setSensitiveContent a31 = null; sensitiveContent a32 = null; isSensitiveContent a33 = null; sensitiveNotification a34 = null; redactSensitive a35 = null; redactSensitiveNotifications a36 = null; setRedactSensitiveNotifications a37 = null; isRedactSensitiveNotifications a38 = null; hideSensitiveContent a39 = null; setNotificationVisibility a40 = null; getNotificationVisibility a41 = null; notificationVisibility a42 = null; showOnLockscreen a43 = null; setShowOnLockscreen a44 = null; hideOnLockscreen a45 = null; allowPrivateNotifications a46 = null; setAllowPrivateNotifications a47 = null; hidePrivateNotifications a48 = null; markAsSensitive a49 = null; FLAG_SENSITIVE a50 = null; FLAG_SECRET a51 = null; FLAG_REDACTED a52 = null; VISIBILITY_HIDDEN a53 = null; LOCK_SCREEN_ALLOW_PRIVATE_NOTIFICATIONS a54 = null; LOCK_SCREEN_SHOW_NOTIFICATIONS a55 = null; LOCK_SCREEN_SHOW_SENSITIVE_NOTIFICATIONS a56 = null; SHOW_SENSITIVE_NOTIFICATIONS a57 = null; HIDE_SENSITIVE_NOTIFICATIONS a58 = null; ACTION_NOTIFICATION_PRIVACY_SETTINGS a59 = null; EXTRA_SENSITIVE_NOTIFICATION a60 = null; MANAGE_SENSITIVE_NOTIFICATIONS a61 = null; ACTION_SENSITIVE_NOTIFICATION_SETTINGS a62 = null; EXTRA_NOTIFICATION_VISIBILITY a63 = null; FEATURE_SENSITIVE_NOTIFICATIONS a64 = null; NOTIFICATION_PRIVACY_SERVICE a65 = null; SENSITIVE_NOTIFICATION_SERVICE a66 = null; sensitive a67 = null; private a68 = null; redact a69 = null; visibility a70 = null; lockscreen a71 = null; preview a72 = null; hidden a73 = null; secret a74 = null; android a75 = null; androidx a76 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("Notification a0 = null; NotificationManager a1 = null; NotificationChannel a2 = null; VISIBILITY_PUBLIC a3 = null; VISIBILITY_PRIVATE a4 = null; VISIBILITY_SECRET a5 = null; SensitiveNotification a6 = null; SensitiveNotifications a7 = null; NotificationPrivacy a8 = null; PrivateNotification a9 = null; SecretNotification a10 = null; NotificationVisibility a11 = null; LockscreenNotification a12 = null; LockScreenNotification a13 = null; NotificationRedaction a14 = null; SensitiveContent a15 = null; RedactedNotification a16 = null; NotificationPreview a17 = null; PrivateNotifications a18 = null; SecretNotifications a19 = null; PublicNotification a20 = null; SensitiveNotificationContent a21 = null; NotificationSensitiveContent a22 = null; LockscreenPrivacy a23 = null; LockScreenPrivacy a24 = null; NotificationPrivacyManager a25 = null; setPublicVersion a26 = null; publicVersion a27 = null; setLockscreenVisibility a28 = null; getLockscreenVisibility a29 = null; lockscreenVisibility a30 = null; setSensitiveContent a31 = null; sensitiveContent a32 = null; isSensitiveContent a33 = null; sensitiveNotification a34 = null; redactSensitive a35 = null; redactSensitiveNotifications a36 = null; setRedactSensitiveNotifications a37 = null; isRedactSensitiveNotifications a38 = null; hideSensitiveContent a39 = null; setNotificationVisibility a40 = null; getNotificationVisibility a41 = null; notificationVisibility a42 = null; showOnLockscreen a43 = null; setShowOnLockscreen a44 = null; hideOnLockscreen a45 = null; allowPrivateNotifications a46 = null; setAllowPrivateNotifications a47 = null; hidePrivateNotifications a48 = null; markAsSensitive a49 = null; FLAG_SENSITIVE a50 = null; FLAG_SECRET a51 = null; FLAG_REDACTED a52 = null; VISIBILITY_HIDDEN a53 = null; LOCK_SCREEN_ALLOW_PRIVATE_NOTIFICATIONS a54 = null; LOCK_SCREEN_SHOW_NOTIFICATIONS a55 = null; LOCK_SCREEN_SHOW_SENSITIVE_NOTIFICATIONS a56 = null; SHOW_SENSITIVE_NOTIFICATIONS a57 = null; HIDE_SENSITIVE_NOTIFICATIONS a58 = null; ACTION_NOTIFICATION_PRIVACY_SETTINGS a59 = null; EXTRA_SENSITIVE_NOTIFICATION a60 = null; MANAGE_SENSITIVE_NOTIFICATIONS a61 = null; ACTION_SENSITIVE_NOTIFICATION_SETTINGS a62 = null; EXTRA_NOTIFICATION_VISIBILITY a63 = null; FEATURE_SENSITIVE_NOTIFICATIONS a64 = null; NOTIFICATION_PRIVACY_SERVICE a65 = null; SENSITIVE_NOTIFICATION_SERVICE a66 = null; sensitive a67 = null; private a68 = null; redact a69 = null; visibility a70 = null; lockscreen a71 = null; preview a72 = null; hidden a73 = null; secret a74 = null; android a75 = null; androidx a76 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "setVisibility", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "private", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("SensitiveNotificationManager a0 = null; NotificationPrivacySettings a1 = null; PrivateNotificationManager a2 = null; RedactedContent a3 = null; SensitiveContentNotification a4 = null; SensitiveContentManager a5 = null; setSensitive a6 = null; isSensitive a7 = null; setVisibility a8 = null; getVisibility a9 = null; setRedactSensitive a10 = null; showSensitiveContent a11 = null; setPrivateNotification a12 = null; isPrivateNotification a13 = null; markNotificationAsSensitive a14 = null; isNotificationSensitive a15 = null; setNotificationSensitive a16 = null; SensitiveNotif a17 = null; FLAG_PRIVATE_NOTIFICATION a18 = null; sensitive a19 = null; private a20 = null; redact a21 = null; visibility a22 = null; lockscreen a23 = null; preview a24 = null; hidden a25 = null; secret a26 = null; android a27 = null; androidx a28 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("SensitiveNotificationManager a0 = null; NotificationPrivacySettings a1 = null; PrivateNotificationManager a2 = null; RedactedContent a3 = null; SensitiveContentNotification a4 = null; SensitiveContentManager a5 = null; setSensitive a6 = null; isSensitive a7 = null; setVisibility a8 = null; getVisibility a9 = null; setRedactSensitive a10 = null; showSensitiveContent a11 = null; setPrivateNotification a12 = null; isPrivateNotification a13 = null; markNotificationAsSensitive a14 = null; isNotificationSensitive a15 = null; setNotificationSensitive a16 = null; SensitiveNotif a17 = null; FLAG_PRIVATE_NOTIFICATION a18 = null; sensitive a19 = null; private a20 = null; redact a21 = null; visibility a22 = null; lockscreen a23 = null; preview a24 = null; hidden a25 = null; secret a26 = null; android a27 = null; androidx a28 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "Notification", "null", "val", "NotificationManager", "null", "val", "NotificationChannel", "null", "val", "VISIBILITY_PUBLIC", "null", "val", "VISIBILITY_PRIVATE", "null", "val", "VISIBILITY_SECRET", "null", "val", "SensitiveNotification", "null", "val", "SensitiveNotifications", "null", "val", "NotificationPrivacy", "null", "val", "PrivateNotification", "null", "val", "SecretNotification", "null", "val", "NotificationVisibility", "null", "val", "LockscreenNotification", "null", "val", "LockScreenNotification", "null", "val", "NotificationRedaction", "null", "val", "SensitiveContent", "null", "val", "RedactedNotification", "null", "val", "NotificationPreview", "null", "val", "PrivateNotifications", "null", "val", "SecretNotifications", "null", "val", "PublicNotification", "null", "val", "SensitiveNotificationContent", "null", "val", "NotificationSensitiveContent", "null", "val", "LockscreenPrivacy", "null", "val", "LockScreenPrivacy", "null", "val", "NotificationPrivacyManager", "null", "val", "setPublicVersion", "null", "val", "publicVersion", "null", "val", "setLockscreenVisibility", "null", "val", "getLockscreenVisibility", "null", "val", "lockscreenVisibility", "null", "val", "setSensitiveContent", "null", "val", "sensitiveContent", "null", "val", "isSensitiveContent", "null", "val", "sensitiveNotification", "null", "val", "redactSensitive", "null", "val", "redactSensitiveNotifications", "null", "val", "setRedactSensitiveNotifications", "null", "val", "isRedactSensitiveNotifications", "null", "val", "hideSensitiveContent", "null", "val", "setNotificationVisibility", "null", "val", "getNotificationVisibility", "null", "val", "notificationVisibility", "null", "val", "showOnLockscreen", "null", "val", "setShowOnLockscreen", "null", "val", "hideOnLockscreen", "null", "val", "allowPrivateNotifications", "null", "val", "setAllowPrivateNotifications", "null", "val", "hidePrivateNotifications", "null", "val", "markAsSensitive", "null", "val", "FLAG_SENSITIVE", "null", "val", "FLAG_SECRET", "null", "val", "FLAG_REDACTED", "null", "val", "VISIBILITY_HIDDEN", "null", "val", "LOCK_SCREEN_ALLOW_PRIVATE_NOTIFICATIONS", "null", "val", "LOCK_SCREEN_SHOW_NOTIFICATIONS", "null", "val", "LOCK_SCREEN_SHOW_SENSITIVE_NOTIFICATIONS", "null", "val", "SHOW_SENSITIVE_NOTIFICATIONS", "null", "val", "HIDE_SENSITIVE_NOTIFICATIONS", "null", "val", "ACTION_NOTIFICATION_PRIVACY_SETTINGS", "null", "val", "EXTRA_SENSITIVE_NOTIFICATION", "null", "val", "MANAGE_SENSITIVE_NOTIFICATIONS", "null", "val", "ACTION_SENSITIVE_NOTIFICATION_SETTINGS", "null", "val", "EXTRA_NOTIFICATION_VISIBILITY", "null", "val", "FEATURE_SENSITIVE_NOTIFICATIONS", "null", "val", "NOTIFICATION_PRIVACY_SERVICE", "null", "val", "SENSITIVE_NOTIFICATION_SERVICE", "null", "val", "null", "val", "private", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: Notification = null; val a1: NotificationManager = null; val a2: NotificationChannel = null; val a3: VISIBILITY_PUBLIC = null; val a4: VISIBILITY_PRIVATE = null; val a5: VISIBILITY_SECRET = null; val a6: SensitiveNotification = null; val a7: SensitiveNotifications = null; val a8: NotificationPrivacy = null; val a9: PrivateNotification = null; val a10: SecretNotification = null; val a11: NotificationVisibility = null; val a12: LockscreenNotification = null; val a13: LockScreenNotification = null; val a14: NotificationRedaction = null; val a15: SensitiveContent = null; val a16: RedactedNotification = null; val a17: NotificationPreview = null; val a18: PrivateNotifications = null; val a19: SecretNotifications = null; val a20: PublicNotification = null; val a21: SensitiveNotificationContent = null; val a22: NotificationSensitiveContent = null; val a23: LockscreenPrivacy = null; val a24: LockScreenPrivacy = null; val a25: NotificationPrivacyManager = null; val a26: setPublicVersion = null; val a27: publicVersion = null; val a28: setLockscreenVisibility = null; val a29: getLockscreenVisibility = null; val a30: lockscreenVisibility = null; val a31: setSensitiveContent = null; val a32: sensitiveContent = null; val a33: isSensitiveContent = null; val a34: sensitiveNotification = null; val a35: redactSensitive = null; val a36: redactSensitiveNotifications = null; val a37: setRedactSensitiveNotifications = null; val a38: isRedactSensitiveNotifications = null; val a39: hideSensitiveContent = null; val a40: setNotificationVisibility = null; val a41: getNotificationVisibility = null; val a42: notificationVisibility = null; val a43: showOnLockscreen = null; val a44: setShowOnLockscreen = null; val a45: hideOnLockscreen = null; val a46: allowPrivateNotifications = null; val a47: setAllowPrivateNotifications = null; val a48: hidePrivateNotifications = null; val a49: markAsSensitive = null; val a50: FLAG_SENSITIVE = null; val a51: FLAG_SECRET = null; val a52: FLAG_REDACTED = null; val a53: VISIBILITY_HIDDEN = null; val a54: LOCK_SCREEN_ALLOW_PRIVATE_NOTIFICATIONS = null; val a55: LOCK_SCREEN_SHOW_NOTIFICATIONS = null; val a56: LOCK_SCREEN_SHOW_SENSITIVE_NOTIFICATIONS = null; val a57: SHOW_SENSITIVE_NOTIFICATIONS = null; val a58: HIDE_SENSITIVE_NOTIFICATIONS = null; val a59: ACTION_NOTIFICATION_PRIVACY_SETTINGS = null; val a60: EXTRA_SENSITIVE_NOTIFICATION = null; val a61: MANAGE_SENSITIVE_NOTIFICATIONS = null; val a62: ACTION_SENSITIVE_NOTIFICATION_SETTINGS = null; val a63: EXTRA_NOTIFICATION_VISIBILITY = null; val a64: FEATURE_SENSITIVE_NOTIFICATIONS = null; val a65: NOTIFICATION_PRIVACY_SERVICE = null; val a66: SENSITIVE_NOTIFICATION_SERVICE = null; val a67: sensitive = null; val a68: private = null; val a69: redact = null; val a70: visibility = null; val a71: lockscreen = null; val a72: preview = null; val a73: hidden = null; val a74: secret = null; val a75: android = null; val a76: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: Notification = null; val a1: NotificationManager = null; val a2: NotificationChannel = null; val a3: VISIBILITY_PUBLIC = null; val a4: VISIBILITY_PRIVATE = null; val a5: VISIBILITY_SECRET = null; val a6: SensitiveNotification = null; val a7: SensitiveNotifications = null; val a8: NotificationPrivacy = null; val a9: PrivateNotification = null; val a10: SecretNotification = null; val a11: NotificationVisibility = null; val a12: LockscreenNotification = null; val a13: LockScreenNotification = null; val a14: NotificationRedaction = null; val a15: SensitiveContent = null; val a16: RedactedNotification = null; val a17: NotificationPreview = null; val a18: PrivateNotifications = null; val a19: SecretNotifications = null; val a20: PublicNotification = null; val a21: SensitiveNotificationContent = null; val a22: NotificationSensitiveContent = null; val a23: LockscreenPrivacy = null; val a24: LockScreenPrivacy = null; val a25: NotificationPrivacyManager = null; val a26: setPublicVersion = null; val a27: publicVersion = null; val a28: setLockscreenVisibility = null; val a29: getLockscreenVisibility = null; val a30: lockscreenVisibility = null; val a31: setSensitiveContent = null; val a32: sensitiveContent = null; val a33: isSensitiveContent = null; val a34: sensitiveNotification = null; val a35: redactSensitive = null; val a36: redactSensitiveNotifications = null; val a37: setRedactSensitiveNotifications = null; val a38: isRedactSensitiveNotifications = null; val a39: hideSensitiveContent = null; val a40: setNotificationVisibility = null; val a41: getNotificationVisibility = null; val a42: notificationVisibility = null; val a43: showOnLockscreen = null; val a44: setShowOnLockscreen = null; val a45: hideOnLockscreen = null; val a46: allowPrivateNotifications = null; val a47: setAllowPrivateNotifications = null; val a48: hidePrivateNotifications = null; val a49: markAsSensitive = null; val a50: FLAG_SENSITIVE = null; val a51: FLAG_SECRET = null; val a52: FLAG_REDACTED = null; val a53: VISIBILITY_HIDDEN = null; val a54: LOCK_SCREEN_ALLOW_PRIVATE_NOTIFICATIONS = null; val a55: LOCK_SCREEN_SHOW_NOTIFICATIONS = null; val a56: LOCK_SCREEN_SHOW_SENSITIVE_NOTIFICATIONS = null; val a57: SHOW_SENSITIVE_NOTIFICATIONS = null; val a58: HIDE_SENSITIVE_NOTIFICATIONS = null; val a59: ACTION_NOTIFICATION_PRIVACY_SETTINGS = null; val a60: EXTRA_SENSITIVE_NOTIFICATION = null; val a61: MANAGE_SENSITIVE_NOTIFICATIONS = null; val a62: ACTION_SENSITIVE_NOTIFICATION_SETTINGS = null; val a63: EXTRA_NOTIFICATION_VISIBILITY = null; val a64: FEATURE_SENSITIVE_NOTIFICATIONS = null; val a65: NOTIFICATION_PRIVACY_SERVICE = null; val a66: SENSITIVE_NOTIFICATION_SERVICE = null; val a67: sensitive = null; val a68: private = null; val a69: redact = null; val a70: visibility = null; val a71: lockscreen = null; val a72: preview = null; val a73: hidden = null; val a74: secret = null; val a75: android = null; val a76: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "setVisibility", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "private", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: SensitiveNotificationManager = null; val a1: NotificationPrivacySettings = null; val a2: PrivateNotificationManager = null; val a3: RedactedContent = null; val a4: SensitiveContentNotification = null; val a5: SensitiveContentManager = null; val a6: setSensitive = null; val a7: isSensitive = null; val a8: setVisibility = null; val a9: getVisibility = null; val a10: setRedactSensitive = null; val a11: showSensitiveContent = null; val a12: setPrivateNotification = null; val a13: isPrivateNotification = null; val a14: markNotificationAsSensitive = null; val a15: isNotificationSensitive = null; val a16: setNotificationSensitive = null; val a17: SensitiveNotif = null; val a18: FLAG_PRIVATE_NOTIFICATION = null; val a19: sensitive = null; val a20: private = null; val a21: redact = null; val a22: visibility = null; val a23: lockscreen = null; val a24: preview = null; val a25: hidden = null; val a26: secret = null; val a27: android = null; val a28: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: SensitiveNotificationManager = null; val a1: NotificationPrivacySettings = null; val a2: PrivateNotificationManager = null; val a3: RedactedContent = null; val a4: SensitiveContentNotification = null; val a5: SensitiveContentManager = null; val a6: setSensitive = null; val a7: isSensitive = null; val a8: setVisibility = null; val a9: getVisibility = null; val a10: setRedactSensitive = null; val a11: showSensitiveContent = null; val a12: setPrivateNotification = null; val a13: isPrivateNotification = null; val a14: markNotificationAsSensitive = null; val a15: isNotificationSensitive = null; val a16: setNotificationSensitive = null; val a17: SensitiveNotif = null; val a18: FLAG_PRIVATE_NOTIFICATION = null; val a19: sensitive = null; val a20: private = null; val a21: redact = null; val a22: visibility = null; val a23: lockscreen = null; val a24: preview = null; val a25: hidden = null; val a26: secret = null; val a27: android = null; val a28: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun sensitivenotif407JsSwiftGroovyObjc() {
        // v0.1.407 sensitive-notif audit: JS window dyes as before and SensitiveNotification stays plain, Swift SensitiveNotification stays plain, Groovy setPublicVersion dyes, ObjC SensitiveNotification stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = SensitiveNotification; const a1 = FLAG_SENSITIVE; const a2 = sensitive; const a3 = redact; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = SensitiveNotification; const a1 = FLAG_SENSITIVE; const a2 = sensitive; const a3 = redact; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = SensitiveNotification; const a1 = FLAG_SENSITIVE; const a2 = sensitive; const a3 = redact; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = SensitiveNotification; const a1 = FLAG_SENSITIVE; const a2 = sensitive; const a3 = redact; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: SensitiveNotification = x; let a1: FLAG_SENSITIVE = x; let a2: sensitive = x; let a3: redact = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: SensitiveNotification = x; let a1: FLAG_SENSITIVE = x; let a2: sensitive = x; let a3: redact = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: SensitiveNotification = x; let a1: FLAG_SENSITIVE = x; let a2: sensitive = x; let a3: redact = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: SensitiveNotification = x; let a1: FLAG_SENSITIVE = x; let a2: sensitive = x; let a3: redact = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: SensitiveNotification = x; var a1: FLAG_SENSITIVE = x; var a2: PHPickerViewController = x; var a3: sensitive = x; var a4: redact = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SensitiveNotification = x; var a1: FLAG_SENSITIVE = x; var a2: PHPickerViewController = x; var a3: sensitive = x; var a4: redact = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: SensitiveNotification = x; var a1: FLAG_SENSITIVE = x; var a2: PHPickerViewController = x; var a3: sensitive = x; var a4: redact = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SensitiveNotification = x; var a1: FLAG_SENSITIVE = x; var a2: PHPickerViewController = x; var a3: sensitive = x; var a4: redact = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("Notification", "null", "NotificationManager", "null", "NotificationChannel", "null", "VISIBILITY_PUBLIC", "null", "VISIBILITY_PRIVATE", "null", "VISIBILITY_SECRET", "null", "SensitiveNotification", "null", "SensitiveNotifications", "null", "NotificationPrivacy", "null", "PrivateNotification", "null", "SecretNotification", "null", "NotificationVisibility", "null", "LockscreenNotification", "null", "LockScreenNotification", "null", "NotificationRedaction", "null", "SensitiveContent", "null", "RedactedNotification", "null", "NotificationPreview", "null", "PrivateNotifications", "null", "SecretNotifications", "null", "PublicNotification", "null", "SensitiveNotificationContent", "null", "NotificationSensitiveContent", "null", "LockscreenPrivacy", "null", "LockScreenPrivacy", "null", "NotificationPrivacyManager", "null", "setPublicVersion", "null", "publicVersion", "null", "setLockscreenVisibility", "null", "getLockscreenVisibility", "null", "lockscreenVisibility", "null", "setSensitiveContent", "null", "sensitiveContent", "null", "isSensitiveContent", "null", "sensitiveNotification", "null", "redactSensitive", "null", "redactSensitiveNotifications", "null", "setRedactSensitiveNotifications", "null", "isRedactSensitiveNotifications", "null", "hideSensitiveContent", "null", "setNotificationVisibility", "null", "getNotificationVisibility", "null", "notificationVisibility", "null", "showOnLockscreen", "null", "setShowOnLockscreen", "null", "hideOnLockscreen", "null", "allowPrivateNotifications", "null", "setAllowPrivateNotifications", "null", "hidePrivateNotifications", "null", "markAsSensitive", "null", "FLAG_SENSITIVE", "null", "FLAG_SECRET", "null", "FLAG_REDACTED", "null", "VISIBILITY_HIDDEN", "null", "LOCK_SCREEN_ALLOW_PRIVATE_NOTIFICATIONS", "null", "LOCK_SCREEN_SHOW_NOTIFICATIONS", "null", "LOCK_SCREEN_SHOW_SENSITIVE_NOTIFICATIONS", "null", "SHOW_SENSITIVE_NOTIFICATIONS", "null", "HIDE_SENSITIVE_NOTIFICATIONS", "null", "ACTION_NOTIFICATION_PRIVACY_SETTINGS", "null", "EXTRA_SENSITIVE_NOTIFICATION", "null", "MANAGE_SENSITIVE_NOTIFICATIONS", "null", "ACTION_SENSITIVE_NOTIFICATION_SETTINGS", "null", "EXTRA_NOTIFICATION_VISIBILITY", "null", "FEATURE_SENSITIVE_NOTIFICATIONS", "null", "NOTIFICATION_PRIVACY_SERVICE", "null", "SENSITIVE_NOTIFICATION_SERVICE", "null", "null", "private", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("Notification a0 = null; NotificationManager a1 = null; NotificationChannel a2 = null; VISIBILITY_PUBLIC a3 = null; VISIBILITY_PRIVATE a4 = null; VISIBILITY_SECRET a5 = null; SensitiveNotification a6 = null; SensitiveNotifications a7 = null; NotificationPrivacy a8 = null; PrivateNotification a9 = null; SecretNotification a10 = null; NotificationVisibility a11 = null; LockscreenNotification a12 = null; LockScreenNotification a13 = null; NotificationRedaction a14 = null; SensitiveContent a15 = null; RedactedNotification a16 = null; NotificationPreview a17 = null; PrivateNotifications a18 = null; SecretNotifications a19 = null; PublicNotification a20 = null; SensitiveNotificationContent a21 = null; NotificationSensitiveContent a22 = null; LockscreenPrivacy a23 = null; LockScreenPrivacy a24 = null; NotificationPrivacyManager a25 = null; setPublicVersion a26 = null; publicVersion a27 = null; setLockscreenVisibility a28 = null; getLockscreenVisibility a29 = null; lockscreenVisibility a30 = null; setSensitiveContent a31 = null; sensitiveContent a32 = null; isSensitiveContent a33 = null; sensitiveNotification a34 = null; redactSensitive a35 = null; redactSensitiveNotifications a36 = null; setRedactSensitiveNotifications a37 = null; isRedactSensitiveNotifications a38 = null; hideSensitiveContent a39 = null; setNotificationVisibility a40 = null; getNotificationVisibility a41 = null; notificationVisibility a42 = null; showOnLockscreen a43 = null; setShowOnLockscreen a44 = null; hideOnLockscreen a45 = null; allowPrivateNotifications a46 = null; setAllowPrivateNotifications a47 = null; hidePrivateNotifications a48 = null; markAsSensitive a49 = null; FLAG_SENSITIVE a50 = null; FLAG_SECRET a51 = null; FLAG_REDACTED a52 = null; VISIBILITY_HIDDEN a53 = null; LOCK_SCREEN_ALLOW_PRIVATE_NOTIFICATIONS a54 = null; LOCK_SCREEN_SHOW_NOTIFICATIONS a55 = null; LOCK_SCREEN_SHOW_SENSITIVE_NOTIFICATIONS a56 = null; SHOW_SENSITIVE_NOTIFICATIONS a57 = null; HIDE_SENSITIVE_NOTIFICATIONS a58 = null; ACTION_NOTIFICATION_PRIVACY_SETTINGS a59 = null; EXTRA_SENSITIVE_NOTIFICATION a60 = null; MANAGE_SENSITIVE_NOTIFICATIONS a61 = null; ACTION_SENSITIVE_NOTIFICATION_SETTINGS a62 = null; EXTRA_NOTIFICATION_VISIBILITY a63 = null; FEATURE_SENSITIVE_NOTIFICATIONS a64 = null; NOTIFICATION_PRIVACY_SERVICE a65 = null; SENSITIVE_NOTIFICATION_SERVICE a66 = null; sensitive a67 = null; private a68 = null; redact a69 = null; visibility a70 = null; lockscreen a71 = null; preview a72 = null; hidden a73 = null; secret a74 = null; android a75 = null; androidx a76 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("Notification a0 = null; NotificationManager a1 = null; NotificationChannel a2 = null; VISIBILITY_PUBLIC a3 = null; VISIBILITY_PRIVATE a4 = null; VISIBILITY_SECRET a5 = null; SensitiveNotification a6 = null; SensitiveNotifications a7 = null; NotificationPrivacy a8 = null; PrivateNotification a9 = null; SecretNotification a10 = null; NotificationVisibility a11 = null; LockscreenNotification a12 = null; LockScreenNotification a13 = null; NotificationRedaction a14 = null; SensitiveContent a15 = null; RedactedNotification a16 = null; NotificationPreview a17 = null; PrivateNotifications a18 = null; SecretNotifications a19 = null; PublicNotification a20 = null; SensitiveNotificationContent a21 = null; NotificationSensitiveContent a22 = null; LockscreenPrivacy a23 = null; LockScreenPrivacy a24 = null; NotificationPrivacyManager a25 = null; setPublicVersion a26 = null; publicVersion a27 = null; setLockscreenVisibility a28 = null; getLockscreenVisibility a29 = null; lockscreenVisibility a30 = null; setSensitiveContent a31 = null; sensitiveContent a32 = null; isSensitiveContent a33 = null; sensitiveNotification a34 = null; redactSensitive a35 = null; redactSensitiveNotifications a36 = null; setRedactSensitiveNotifications a37 = null; isRedactSensitiveNotifications a38 = null; hideSensitiveContent a39 = null; setNotificationVisibility a40 = null; getNotificationVisibility a41 = null; notificationVisibility a42 = null; showOnLockscreen a43 = null; setShowOnLockscreen a44 = null; hideOnLockscreen a45 = null; allowPrivateNotifications a46 = null; setAllowPrivateNotifications a47 = null; hidePrivateNotifications a48 = null; markAsSensitive a49 = null; FLAG_SENSITIVE a50 = null; FLAG_SECRET a51 = null; FLAG_REDACTED a52 = null; VISIBILITY_HIDDEN a53 = null; LOCK_SCREEN_ALLOW_PRIVATE_NOTIFICATIONS a54 = null; LOCK_SCREEN_SHOW_NOTIFICATIONS a55 = null; LOCK_SCREEN_SHOW_SENSITIVE_NOTIFICATIONS a56 = null; SHOW_SENSITIVE_NOTIFICATIONS a57 = null; HIDE_SENSITIVE_NOTIFICATIONS a58 = null; ACTION_NOTIFICATION_PRIVACY_SETTINGS a59 = null; EXTRA_SENSITIVE_NOTIFICATION a60 = null; MANAGE_SENSITIVE_NOTIFICATIONS a61 = null; ACTION_SENSITIVE_NOTIFICATION_SETTINGS a62 = null; EXTRA_NOTIFICATION_VISIBILITY a63 = null; FEATURE_SENSITIVE_NOTIFICATIONS a64 = null; NOTIFICATION_PRIVACY_SERVICE a65 = null; SENSITIVE_NOTIFICATION_SERVICE a66 = null; sensitive a67 = null; private a68 = null; redact a69 = null; visibility a70 = null; lockscreen a71 = null; preview a72 = null; hidden a73 = null; secret a74 = null; android a75 = null; androidx a76 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "setVisibility", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "private", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("SensitiveNotificationManager a0 = null; NotificationPrivacySettings a1 = null; PrivateNotificationManager a2 = null; RedactedContent a3 = null; SensitiveContentNotification a4 = null; SensitiveContentManager a5 = null; setSensitive a6 = null; isSensitive a7 = null; setVisibility a8 = null; getVisibility a9 = null; setRedactSensitive a10 = null; showSensitiveContent a11 = null; setPrivateNotification a12 = null; isPrivateNotification a13 = null; markNotificationAsSensitive a14 = null; isNotificationSensitive a15 = null; setNotificationSensitive a16 = null; SensitiveNotif a17 = null; FLAG_PRIVATE_NOTIFICATION a18 = null; sensitive a19 = null; private a20 = null; redact a21 = null; visibility a22 = null; lockscreen a23 = null; preview a24 = null; hidden a25 = null; secret a26 = null; android a27 = null; androidx a28 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("SensitiveNotificationManager a0 = null; NotificationPrivacySettings a1 = null; PrivateNotificationManager a2 = null; RedactedContent a3 = null; SensitiveContentNotification a4 = null; SensitiveContentManager a5 = null; setSensitive a6 = null; isSensitive a7 = null; setVisibility a8 = null; getVisibility a9 = null; setRedactSensitive a10 = null; showSensitiveContent a11 = null; setPrivateNotification a12 = null; isPrivateNotification a13 = null; markNotificationAsSensitive a14 = null; isNotificationSensitive a15 = null; setNotificationSensitive a16 = null; SensitiveNotif a17 = null; FLAG_PRIVATE_NOTIFICATION a18 = null; sensitive a19 = null; private a20 = null; redact a21 = null; visibility a22 = null; lockscreen a23 = null; preview a24 = null; hidden a25 = null; secret a26 = null; android a27 = null; androidx a28 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SensitiveNotification *a0 = nil; FLAG_SENSITIVE *a1 = nil; PHPickerViewController *a2 = nil; sensitive *a3 = nil; redact *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SensitiveNotification *a0 = nil; FLAG_SENSITIVE *a1 = nil; PHPickerViewController *a2 = nil; sensitive *a3 = nil; redact *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SensitiveNotification *a0 = nil; FLAG_SENSITIVE *a1 = nil; PHPickerViewController *a2 = nil; sensitive *a3 = nil; redact *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SensitiveNotification *a0 = nil; FLAG_SENSITIVE *a1 = nil; PHPickerViewController *a2 = nil; sensitive *a3 = nil; redact *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun sensitivenotif407DartCsHtmlPythonConfirm() {
        // v0.1.407 sensitive-notif audit: Dart ImagePicker dyes as before and SensitiveNotification stays plain, C# FileOpenPicker dyes as before; HTML data-sensitivenotif and sensitivenotif dye as before, Python SensitiveNotification stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: SensitiveNotification = x; var a1: FLAG_SENSITIVE = x; var a2: setPublicVersion = x; var a3: ImagePicker = x; var a4: sensitive = x; var a5: redact = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SensitiveNotification = x; var a1: FLAG_SENSITIVE = x; var a2: setPublicVersion = x; var a3: ImagePicker = x; var a4: sensitive = x; var a5: redact = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: SensitiveNotification = x; var a1: FLAG_SENSITIVE = x; var a2: setPublicVersion = x; var a3: ImagePicker = x; var a4: sensitive = x; var a5: redact = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SensitiveNotification = x; var a1: FLAG_SENSITIVE = x; var a2: setPublicVersion = x; var a3: ImagePicker = x; var a4: sensitive = x; var a5: redact = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("SensitiveNotification a0 = null; FLAG_SENSITIVE a1 = null; NotificationPrivacy a2 = null; FileOpenPicker a3 = null; sensitive a4 = null; redact a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("SensitiveNotification a0 = null; FLAG_SENSITIVE a1 = null; NotificationPrivacy a2 = null; FileOpenPicker a3 = null; sensitive a4 = null; redact a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("SensitiveNotification a0 = null; FLAG_SENSITIVE a1 = null; NotificationPrivacy a2 = null; FileOpenPicker a3 = null; sensitive a4 = null; redact a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("SensitiveNotification a0 = null; FLAG_SENSITIVE a1 = null; NotificationPrivacy a2 = null; FileOpenPicker a3 = null; sensitive a4 = null; redact a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-sensitivenotif", "sensitivenotif", "</div", "<script", "</script"),
            keywords("<div data-sensitivenotif=\"secret\" sensitivenotif=\"x\"></div><script>const a = sensitivenotif;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-sensitivenotif=\"secret\" sensitivenotif=\"x\"></div><script>const a = sensitivenotif;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-sensitivenotif", "sensitivenotif", "</div", "<script", "</script"),
            keywords("<div data-sensitivenotif=\"secret\" sensitivenotif=\"x\"></div><script>const a = sensitivenotif;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-sensitivenotif=\"secret\" sensitivenotif=\"x\"></div><script>const a = sensitivenotif;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = SensitiveNotification\nb = FLAG_SENSITIVE\nc = sensitive\nd = redact\ne = setPublicVersion\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SensitiveNotification\nb = FLAG_SENSITIVE\nc = sensitive\nd = redact\ne = setPublicVersion\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = SensitiveNotification\nb = FLAG_SENSITIVE\nc = sensitive\nd = redact\ne = setPublicVersion\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SensitiveNotification\nb = FLAG_SENSITIVE\nc = sensitive\nd = redact\ne = setPublicVersion\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: SensitiveNotifScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SensitiveNotifScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 407\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 407\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 407\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 407\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SensitiveNotifScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SensitiveNotifScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 407; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 407; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 407\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 407\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 407\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 407\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 407; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 407; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 407; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 407; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: SensitiveNotifScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SensitiveNotifScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 407\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 407\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 407\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 407\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SensitiveNotifScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SensitiveNotifScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 407; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 407; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 407\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 407\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 407\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 407\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 407; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 407; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 407; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 407; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("SensitiveNotifScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SensitiveNotifScreen true", SyntaxLanguage.PLAIN)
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
            keywords("SensitiveNotifScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SensitiveNotifScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
