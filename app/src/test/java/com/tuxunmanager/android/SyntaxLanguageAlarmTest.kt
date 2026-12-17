package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageAlarmTest: alarm audit tests in
 * v0.1.355 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageAlarmTest {

    @Test
    fun alarm355KotlinJavaSwift() {
        // v0.1.355 alarm audit: Kotlin AlarmManager and setExact, Java AlarmClockInfo, Swift UNCalendarNotificationTrigger and UNTimeIntervalNotificationTrigger dye; alarm stays plain, ShortcutManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "AlarmManager", "val", "AlarmClockInfo", "val", "PendingIntent", "val", "OnAlarmListener", "val", "AlarmClock", "val", "setExact", "val", "setExactAndAllowWhileIdle", "val", "setAndAllowWhileIdle", "val", "setInexactRepeating", "val", "setRepeating", "val", "setWindow", "val", "setAlarmClock", "val", "getNextAlarmClock", "val", "canScheduleExactAlarms", "val", "getTriggerTime", "val", "getShowIntent", "val", "RTC", "val", "RTC_WAKEUP", "val", "ELAPSED_REALTIME", "val", "ELAPSED_REALTIME_WAKEUP", "val", "INTERVAL_FIFTEEN_MINUTES", "val", "INTERVAL_HALF_HOUR", "val", "INTERVAL_HOUR", "val", "INTERVAL_HALF_DAY", "val", "INTERVAL_DAY", "val", "ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED", "val", "ACTION_NEXT_ALARM_CLOCK_CHANGED", "val", "ACTION_SET_ALARM", "val", "ACTION_SET_TIMER", "val", "ACTION_SHOW_ALARMS", "val", "ACTION_DISMISS_ALARM", "val", "ACTION_SNOOZE_ALARM", "val", "ACTION_SHOW_TIMERS", "val", "EXTRA_HOUR", "val", "EXTRA_MINUTES", "val", "EXTRA_MESSAGE", "val", "EXTRA_SKIP_UI", "val", "EXTRA_LENGTH", "val", "EXTRA_RINGTONE", "val", "EXTRA_VIBRATE", "val", "EXTRA_ALARM_SEARCH_MODE", "val", "EXTRA_ALARM_SEARCH_TIME", "val", "EXTRA_ALARM_SEARCH_LABEL", "val", "VALUE_RINGTONE_SILENT", "val", "VALUE_RINGTONE_DEFAULT", "val", "FLAG_IMMUTABLE", "val", "FLAG_MUTABLE", "val", "FLAG_UPDATE_CURRENT", "val", "FLAG_CANCEL_CURRENT", "val", "FLAG_NO_CREATE", "val", "FLAG_ONE_SHOT", "val", "CountDownTimer", "val", "Chronometer", "val", "SystemClock", "val", "elapsedRealtime", "val", "uptimeMillis", "val", "currentThreadTimeMillis", "val", "Timer", "val", "TimerTask", "val", "ScheduledExecutorService", "val", "ScheduledFuture", "val", "scheduleAtFixedRate", "val", "scheduleWithFixedDelay", "val", "val", "setTimeZone", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: AlarmManager = x; val a1: AlarmClockInfo = x; val a2: PendingIntent = x; val a3: OnAlarmListener = x; val a4: AlarmClock = x; val a5: setExact = x; val a6: setExactAndAllowWhileIdle = x; val a7: setAndAllowWhileIdle = x; val a8: setInexactRepeating = x; val a9: setRepeating = x; val a10: setWindow = x; val a11: setAlarmClock = x; val a12: getNextAlarmClock = x; val a13: canScheduleExactAlarms = x; val a14: getTriggerTime = x; val a15: getShowIntent = x; val a16: RTC = x; val a17: RTC_WAKEUP = x; val a18: ELAPSED_REALTIME = x; val a19: ELAPSED_REALTIME_WAKEUP = x; val a20: INTERVAL_FIFTEEN_MINUTES = x; val a21: INTERVAL_HALF_HOUR = x; val a22: INTERVAL_HOUR = x; val a23: INTERVAL_HALF_DAY = x; val a24: INTERVAL_DAY = x; val a25: ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED = x; val a26: ACTION_NEXT_ALARM_CLOCK_CHANGED = x; val a27: ACTION_SET_ALARM = x; val a28: ACTION_SET_TIMER = x; val a29: ACTION_SHOW_ALARMS = x; val a30: ACTION_DISMISS_ALARM = x; val a31: ACTION_SNOOZE_ALARM = x; val a32: ACTION_SHOW_TIMERS = x; val a33: EXTRA_HOUR = x; val a34: EXTRA_MINUTES = x; val a35: EXTRA_MESSAGE = x; val a36: EXTRA_SKIP_UI = x; val a37: EXTRA_LENGTH = x; val a38: EXTRA_RINGTONE = x; val a39: EXTRA_VIBRATE = x; val a40: EXTRA_ALARM_SEARCH_MODE = x; val a41: EXTRA_ALARM_SEARCH_TIME = x; val a42: EXTRA_ALARM_SEARCH_LABEL = x; val a43: VALUE_RINGTONE_SILENT = x; val a44: VALUE_RINGTONE_DEFAULT = x; val a45: FLAG_IMMUTABLE = x; val a46: FLAG_MUTABLE = x; val a47: FLAG_UPDATE_CURRENT = x; val a48: FLAG_CANCEL_CURRENT = x; val a49: FLAG_NO_CREATE = x; val a50: FLAG_ONE_SHOT = x; val a51: CountDownTimer = x; val a52: Chronometer = x; val a53: SystemClock = x; val a54: elapsedRealtime = x; val a55: uptimeMillis = x; val a56: currentThreadTimeMillis = x; val a57: Timer = x; val a58: TimerTask = x; val a59: ScheduledExecutorService = x; val a60: ScheduledFuture = x; val a61: scheduleAtFixedRate = x; val a62: scheduleWithFixedDelay = x; val a63: setTime = x; val a64: setTimeZone = x; val a65: cancel = x; val a66: send = x; val a67: getActivity = x; val a68: alarm = x; val a69: timer = x; val a70: app = x; val a71: android = x; val a72: content = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AlarmManager = x; val a1: AlarmClockInfo = x; val a2: PendingIntent = x; val a3: OnAlarmListener = x; val a4: AlarmClock = x; val a5: setExact = x; val a6: setExactAndAllowWhileIdle = x; val a7: setAndAllowWhileIdle = x; val a8: setInexactRepeating = x; val a9: setRepeating = x; val a10: setWindow = x; val a11: setAlarmClock = x; val a12: getNextAlarmClock = x; val a13: canScheduleExactAlarms = x; val a14: getTriggerTime = x; val a15: getShowIntent = x; val a16: RTC = x; val a17: RTC_WAKEUP = x; val a18: ELAPSED_REALTIME = x; val a19: ELAPSED_REALTIME_WAKEUP = x; val a20: INTERVAL_FIFTEEN_MINUTES = x; val a21: INTERVAL_HALF_HOUR = x; val a22: INTERVAL_HOUR = x; val a23: INTERVAL_HALF_DAY = x; val a24: INTERVAL_DAY = x; val a25: ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED = x; val a26: ACTION_NEXT_ALARM_CLOCK_CHANGED = x; val a27: ACTION_SET_ALARM = x; val a28: ACTION_SET_TIMER = x; val a29: ACTION_SHOW_ALARMS = x; val a30: ACTION_DISMISS_ALARM = x; val a31: ACTION_SNOOZE_ALARM = x; val a32: ACTION_SHOW_TIMERS = x; val a33: EXTRA_HOUR = x; val a34: EXTRA_MINUTES = x; val a35: EXTRA_MESSAGE = x; val a36: EXTRA_SKIP_UI = x; val a37: EXTRA_LENGTH = x; val a38: EXTRA_RINGTONE = x; val a39: EXTRA_VIBRATE = x; val a40: EXTRA_ALARM_SEARCH_MODE = x; val a41: EXTRA_ALARM_SEARCH_TIME = x; val a42: EXTRA_ALARM_SEARCH_LABEL = x; val a43: VALUE_RINGTONE_SILENT = x; val a44: VALUE_RINGTONE_DEFAULT = x; val a45: FLAG_IMMUTABLE = x; val a46: FLAG_MUTABLE = x; val a47: FLAG_UPDATE_CURRENT = x; val a48: FLAG_CANCEL_CURRENT = x; val a49: FLAG_NO_CREATE = x; val a50: FLAG_ONE_SHOT = x; val a51: CountDownTimer = x; val a52: Chronometer = x; val a53: SystemClock = x; val a54: elapsedRealtime = x; val a55: uptimeMillis = x; val a56: currentThreadTimeMillis = x; val a57: Timer = x; val a58: TimerTask = x; val a59: ScheduledExecutorService = x; val a60: ScheduledFuture = x; val a61: scheduleAtFixedRate = x; val a62: scheduleWithFixedDelay = x; val a63: setTime = x; val a64: setTimeZone = x; val a65: cancel = x; val a66: send = x; val a67: getActivity = x; val a68: alarm = x; val a69: timer = x; val a70: app = x; val a71: android = x; val a72: content = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "getForegroundService", "val", "getBroadcast", "val", "getService", "val", "getActivities", "val", "IntentSender", "val", "getIntentSender", "val", "SCHEDULE_EXACT_ALARM", "val", "USE_EXACT_ALARM", "val", "AlarmManagerCompat", "val", "PendingIntentCompat", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: getForegroundService = x; val a1: getBroadcast = x; val a2: getService = x; val a3: getActivities = x; val a4: IntentSender = x; val a5: getIntentSender = x; val a6: SCHEDULE_EXACT_ALARM = x; val a7: USE_EXACT_ALARM = x; val a8: AlarmManagerCompat = x; val a9: PendingIntentCompat = x; val a10: onTick = x; val a11: onFinish = x; val a12: setBase = x; val a13: setCountDown = x; val a14: postDelayed = x; val a15: removeCallbacks = x; val a16: sleep = x; val a17: setCurrentTimeMillis = x; val a18: alarm = x; val a19: timer = x; val a20: content = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: getForegroundService = x; val a1: getBroadcast = x; val a2: getService = x; val a3: getActivities = x; val a4: IntentSender = x; val a5: getIntentSender = x; val a6: SCHEDULE_EXACT_ALARM = x; val a7: USE_EXACT_ALARM = x; val a8: AlarmManagerCompat = x; val a9: PendingIntentCompat = x; val a10: onTick = x; val a11: onFinish = x; val a12: setBase = x; val a13: setCountDown = x; val a14: postDelayed = x; val a15: removeCallbacks = x; val a16: sleep = x; val a17: setCurrentTimeMillis = x; val a18: alarm = x; val a19: timer = x; val a20: content = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("AlarmManager", "null", "AlarmClockInfo", "null", "PendingIntent", "null", "OnAlarmListener", "null", "AlarmClock", "null", "setExact", "null", "setExactAndAllowWhileIdle", "null", "setAndAllowWhileIdle", "null", "setInexactRepeating", "null", "setRepeating", "null", "setWindow", "null", "setAlarmClock", "null", "getNextAlarmClock", "null", "canScheduleExactAlarms", "null", "getTriggerTime", "null", "getShowIntent", "null", "RTC", "null", "RTC_WAKEUP", "null", "ELAPSED_REALTIME", "null", "ELAPSED_REALTIME_WAKEUP", "null", "INTERVAL_FIFTEEN_MINUTES", "null", "INTERVAL_HALF_HOUR", "null", "INTERVAL_HOUR", "null", "INTERVAL_HALF_DAY", "null", "INTERVAL_DAY", "null", "ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED", "null", "ACTION_NEXT_ALARM_CLOCK_CHANGED", "null", "ACTION_SET_ALARM", "null", "ACTION_SET_TIMER", "null", "ACTION_SHOW_ALARMS", "null", "ACTION_DISMISS_ALARM", "null", "ACTION_SNOOZE_ALARM", "null", "ACTION_SHOW_TIMERS", "null", "EXTRA_HOUR", "null", "EXTRA_MINUTES", "null", "EXTRA_MESSAGE", "null", "EXTRA_SKIP_UI", "null", "EXTRA_LENGTH", "null", "EXTRA_RINGTONE", "null", "EXTRA_VIBRATE", "null", "EXTRA_ALARM_SEARCH_MODE", "null", "EXTRA_ALARM_SEARCH_TIME", "null", "EXTRA_ALARM_SEARCH_LABEL", "null", "VALUE_RINGTONE_SILENT", "null", "VALUE_RINGTONE_DEFAULT", "null", "FLAG_IMMUTABLE", "null", "FLAG_MUTABLE", "null", "FLAG_UPDATE_CURRENT", "null", "FLAG_CANCEL_CURRENT", "null", "FLAG_NO_CREATE", "null", "FLAG_ONE_SHOT", "null", "CountDownTimer", "null", "Chronometer", "null", "SystemClock", "null", "elapsedRealtime", "null", "uptimeMillis", "null", "currentThreadTimeMillis", "null", "Timer", "null", "TimerTask", "null", "ScheduledExecutorService", "null", "ScheduledFuture", "null", "scheduleAtFixedRate", "null", "scheduleWithFixedDelay", "null", "null", "setTimeZone", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("AlarmManager a0 = null; AlarmClockInfo a1 = null; PendingIntent a2 = null; OnAlarmListener a3 = null; AlarmClock a4 = null; setExact a5 = null; setExactAndAllowWhileIdle a6 = null; setAndAllowWhileIdle a7 = null; setInexactRepeating a8 = null; setRepeating a9 = null; setWindow a10 = null; setAlarmClock a11 = null; getNextAlarmClock a12 = null; canScheduleExactAlarms a13 = null; getTriggerTime a14 = null; getShowIntent a15 = null; RTC a16 = null; RTC_WAKEUP a17 = null; ELAPSED_REALTIME a18 = null; ELAPSED_REALTIME_WAKEUP a19 = null; INTERVAL_FIFTEEN_MINUTES a20 = null; INTERVAL_HALF_HOUR a21 = null; INTERVAL_HOUR a22 = null; INTERVAL_HALF_DAY a23 = null; INTERVAL_DAY a24 = null; ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED a25 = null; ACTION_NEXT_ALARM_CLOCK_CHANGED a26 = null; ACTION_SET_ALARM a27 = null; ACTION_SET_TIMER a28 = null; ACTION_SHOW_ALARMS a29 = null; ACTION_DISMISS_ALARM a30 = null; ACTION_SNOOZE_ALARM a31 = null; ACTION_SHOW_TIMERS a32 = null; EXTRA_HOUR a33 = null; EXTRA_MINUTES a34 = null; EXTRA_MESSAGE a35 = null; EXTRA_SKIP_UI a36 = null; EXTRA_LENGTH a37 = null; EXTRA_RINGTONE a38 = null; EXTRA_VIBRATE a39 = null; EXTRA_ALARM_SEARCH_MODE a40 = null; EXTRA_ALARM_SEARCH_TIME a41 = null; EXTRA_ALARM_SEARCH_LABEL a42 = null; VALUE_RINGTONE_SILENT a43 = null; VALUE_RINGTONE_DEFAULT a44 = null; FLAG_IMMUTABLE a45 = null; FLAG_MUTABLE a46 = null; FLAG_UPDATE_CURRENT a47 = null; FLAG_CANCEL_CURRENT a48 = null; FLAG_NO_CREATE a49 = null; FLAG_ONE_SHOT a50 = null; CountDownTimer a51 = null; Chronometer a52 = null; SystemClock a53 = null; elapsedRealtime a54 = null; uptimeMillis a55 = null; currentThreadTimeMillis a56 = null; Timer a57 = null; TimerTask a58 = null; ScheduledExecutorService a59 = null; ScheduledFuture a60 = null; scheduleAtFixedRate a61 = null; scheduleWithFixedDelay a62 = null; setTime a63 = null; setTimeZone a64 = null; cancel a65 = null; send a66 = null; getActivity a67 = null; alarm a68 = null; timer a69 = null; app a70 = null; android a71 = null; content a72 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("AlarmManager a0 = null; AlarmClockInfo a1 = null; PendingIntent a2 = null; OnAlarmListener a3 = null; AlarmClock a4 = null; setExact a5 = null; setExactAndAllowWhileIdle a6 = null; setAndAllowWhileIdle a7 = null; setInexactRepeating a8 = null; setRepeating a9 = null; setWindow a10 = null; setAlarmClock a11 = null; getNextAlarmClock a12 = null; canScheduleExactAlarms a13 = null; getTriggerTime a14 = null; getShowIntent a15 = null; RTC a16 = null; RTC_WAKEUP a17 = null; ELAPSED_REALTIME a18 = null; ELAPSED_REALTIME_WAKEUP a19 = null; INTERVAL_FIFTEEN_MINUTES a20 = null; INTERVAL_HALF_HOUR a21 = null; INTERVAL_HOUR a22 = null; INTERVAL_HALF_DAY a23 = null; INTERVAL_DAY a24 = null; ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED a25 = null; ACTION_NEXT_ALARM_CLOCK_CHANGED a26 = null; ACTION_SET_ALARM a27 = null; ACTION_SET_TIMER a28 = null; ACTION_SHOW_ALARMS a29 = null; ACTION_DISMISS_ALARM a30 = null; ACTION_SNOOZE_ALARM a31 = null; ACTION_SHOW_TIMERS a32 = null; EXTRA_HOUR a33 = null; EXTRA_MINUTES a34 = null; EXTRA_MESSAGE a35 = null; EXTRA_SKIP_UI a36 = null; EXTRA_LENGTH a37 = null; EXTRA_RINGTONE a38 = null; EXTRA_VIBRATE a39 = null; EXTRA_ALARM_SEARCH_MODE a40 = null; EXTRA_ALARM_SEARCH_TIME a41 = null; EXTRA_ALARM_SEARCH_LABEL a42 = null; VALUE_RINGTONE_SILENT a43 = null; VALUE_RINGTONE_DEFAULT a44 = null; FLAG_IMMUTABLE a45 = null; FLAG_MUTABLE a46 = null; FLAG_UPDATE_CURRENT a47 = null; FLAG_CANCEL_CURRENT a48 = null; FLAG_NO_CREATE a49 = null; FLAG_ONE_SHOT a50 = null; CountDownTimer a51 = null; Chronometer a52 = null; SystemClock a53 = null; elapsedRealtime a54 = null; uptimeMillis a55 = null; currentThreadTimeMillis a56 = null; Timer a57 = null; TimerTask a58 = null; ScheduledExecutorService a59 = null; ScheduledFuture a60 = null; scheduleAtFixedRate a61 = null; scheduleWithFixedDelay a62 = null; setTime a63 = null; setTimeZone a64 = null; cancel a65 = null; send a66 = null; getActivity a67 = null; alarm a68 = null; timer a69 = null; app a70 = null; android a71 = null; content a72 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("getForegroundService", "null", "getBroadcast", "null", "getService", "null", "getActivities", "null", "IntentSender", "null", "getIntentSender", "null", "SCHEDULE_EXACT_ALARM", "null", "USE_EXACT_ALARM", "null", "AlarmManagerCompat", "null", "PendingIntentCompat", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("getForegroundService a0 = null; getBroadcast a1 = null; getService a2 = null; getActivities a3 = null; IntentSender a4 = null; getIntentSender a5 = null; SCHEDULE_EXACT_ALARM a6 = null; USE_EXACT_ALARM a7 = null; AlarmManagerCompat a8 = null; PendingIntentCompat a9 = null; onTick a10 = null; onFinish a11 = null; setBase a12 = null; setCountDown a13 = null; postDelayed a14 = null; removeCallbacks a15 = null; sleep a16 = null; setCurrentTimeMillis a17 = null; alarm a18 = null; timer a19 = null; content a20 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("getForegroundService a0 = null; getBroadcast a1 = null; getService a2 = null; getActivities a3 = null; IntentSender a4 = null; getIntentSender a5 = null; SCHEDULE_EXACT_ALARM a6 = null; USE_EXACT_ALARM a7 = null; AlarmManagerCompat a8 = null; PendingIntentCompat a9 = null; onTick a10 = null; onFinish a11 = null; setBase a12 = null; setCountDown a13 = null; postDelayed a14 = null; removeCallbacks a15 = null; sleep a16 = null; setCurrentTimeMillis a17 = null; alarm a18 = null; timer a19 = null; content a20 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("var", "UNCalendarNotificationTrigger", "var", "UNTimeIntervalNotificationTrigger", "var", "UNLocationNotificationTrigger", "var", "UNPushNotificationTrigger", "var", "UNNotificationTrigger", "var", "UNNotificationRequest", "var", "UNMutableNotificationContent", "var", "UNNotificationContent", "var", "UNNotification", "var", "UNNotificationResponse", "var", "UNUserNotificationCenter", "var", "UNNotificationSettings", "var", "UNNotificationCategory", "var", "UNNotificationAction", "var", "UNTextInputNotificationAction", "var", "UNNotificationAttachment", "var", "UNNotificationSound", "var", "UNAuthorizationStatus", "var", "UNAuthorizationOptions", "var", "UNNotificationPresentationOptions", "var", "UNNotificationInterruptionLevel", "var", "dateComponents", "var", "repeats", "var", "timeInterval", "var", "nextTriggerDate", "var", "getPendingNotificationRequests", "var", "removePendingNotificationRequests", "var", "removeAllPendingNotificationRequests", "var", "getDeliveredNotifications", "var", "removeDeliveredNotifications", "var", "removeAllDeliveredNotifications", "var", "requestAuthorization", "var", "getNotificationSettings", "var", "setNotificationCategories", "var", "getNotificationCategories", "var", "authorizationStatus", "var", "alertSetting", "var", "badgeSetting", "var", "soundSetting", "var", "notificationCenterSettings", "var", "lockScreenSetting", "var", "carPlaySetting", "var", "criticalAlertSetting", "var", "timeSensitiveSetting", "var", "scheduledDeliverySetting", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: UNCalendarNotificationTrigger = x; var a1: UNTimeIntervalNotificationTrigger = x; var a2: UNLocationNotificationTrigger = x; var a3: UNPushNotificationTrigger = x; var a4: UNNotificationTrigger = x; var a5: UNNotificationRequest = x; var a6: UNMutableNotificationContent = x; var a7: UNNotificationContent = x; var a8: UNNotification = x; var a9: UNNotificationResponse = x; var a10: UNUserNotificationCenter = x; var a11: UNNotificationSettings = x; var a12: UNNotificationCategory = x; var a13: UNNotificationAction = x; var a14: UNTextInputNotificationAction = x; var a15: UNNotificationAttachment = x; var a16: UNNotificationSound = x; var a17: UNAuthorizationStatus = x; var a18: UNAuthorizationOptions = x; var a19: UNNotificationPresentationOptions = x; var a20: UNNotificationInterruptionLevel = x; var a21: dateComponents = x; var a22: repeats = x; var a23: timeInterval = x; var a24: nextTriggerDate = x; var a25: getPendingNotificationRequests = x; var a26: removePendingNotificationRequests = x; var a27: removeAllPendingNotificationRequests = x; var a28: getDeliveredNotifications = x; var a29: removeDeliveredNotifications = x; var a30: removeAllDeliveredNotifications = x; var a31: requestAuthorization = x; var a32: getNotificationSettings = x; var a33: setNotificationCategories = x; var a34: getNotificationCategories = x; var a35: authorizationStatus = x; var a36: alertSetting = x; var a37: badgeSetting = x; var a38: soundSetting = x; var a39: notificationCenterSettings = x; var a40: lockScreenSetting = x; var a41: carPlaySetting = x; var a42: criticalAlertSetting = x; var a43: timeSensitiveSetting = x; var a44: scheduledDeliverySetting = x; var a45: trigger = x; var a46: content = x; var a47: identifier = x; var a48: title = x; var a49: body = x; var a50: subtitle = x; var a51: usernotifications = x; var a52: notification = x; var a53: alarm = x; var a54: calendar = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UNCalendarNotificationTrigger = x; var a1: UNTimeIntervalNotificationTrigger = x; var a2: UNLocationNotificationTrigger = x; var a3: UNPushNotificationTrigger = x; var a4: UNNotificationTrigger = x; var a5: UNNotificationRequest = x; var a6: UNMutableNotificationContent = x; var a7: UNNotificationContent = x; var a8: UNNotification = x; var a9: UNNotificationResponse = x; var a10: UNUserNotificationCenter = x; var a11: UNNotificationSettings = x; var a12: UNNotificationCategory = x; var a13: UNNotificationAction = x; var a14: UNTextInputNotificationAction = x; var a15: UNNotificationAttachment = x; var a16: UNNotificationSound = x; var a17: UNAuthorizationStatus = x; var a18: UNAuthorizationOptions = x; var a19: UNNotificationPresentationOptions = x; var a20: UNNotificationInterruptionLevel = x; var a21: dateComponents = x; var a22: repeats = x; var a23: timeInterval = x; var a24: nextTriggerDate = x; var a25: getPendingNotificationRequests = x; var a26: removePendingNotificationRequests = x; var a27: removeAllPendingNotificationRequests = x; var a28: getDeliveredNotifications = x; var a29: removeDeliveredNotifications = x; var a30: removeAllDeliveredNotifications = x; var a31: requestAuthorization = x; var a32: getNotificationSettings = x; var a33: setNotificationCategories = x; var a34: getNotificationCategories = x; var a35: authorizationStatus = x; var a36: alertSetting = x; var a37: badgeSetting = x; var a38: soundSetting = x; var a39: notificationCenterSettings = x; var a40: lockScreenSetting = x; var a41: carPlaySetting = x; var a42: criticalAlertSetting = x; var a43: timeSensitiveSetting = x; var a44: scheduledDeliverySetting = x; var a45: trigger = x; var a46: content = x; var a47: identifier = x; var a48: title = x; var a49: body = x; var a50: subtitle = x; var a51: usernotifications = x; var a52: notification = x; var a53: alarm = x; var a54: calendar = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "UNNotificationSoundName", "var", "defaultCriticalSound", "var", "criticalSoundNamed", "var", "soundNamed", "var", "UNNotificationCategoryOptions", "var", "UNNotificationActionOptions", "var", "UNTextInputNotificationResponse", "var", "var", "defaultActionIdentifier", "var", "dismissActionIdentifier", "var", "UNNotificationDismissActionIdentifier", "var", "UNNotificationDefaultActionIdentifier", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: UNNotificationSoundName = x; var a1: defaultCriticalSound = x; var a2: criticalSoundNamed = x; var a3: soundNamed = x; var a4: UNNotificationCategoryOptions = x; var a5: UNNotificationActionOptions = x; var a6: UNTextInputNotificationResponse = x; var a7: userText = x; var a8: defaultActionIdentifier = x; var a9: dismissActionIdentifier = x; var a10: UNNotificationDismissActionIdentifier = x; var a11: UNNotificationDefaultActionIdentifier = x; var a12: willPresent = x; var a13: didReceive = x; var a14: usernotifications = x; var a15: alarm = x; var a16: notification = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UNNotificationSoundName = x; var a1: defaultCriticalSound = x; var a2: criticalSoundNamed = x; var a3: soundNamed = x; var a4: UNNotificationCategoryOptions = x; var a5: UNNotificationActionOptions = x; var a6: UNTextInputNotificationResponse = x; var a7: userText = x; var a8: defaultActionIdentifier = x; var a9: dismissActionIdentifier = x; var a10: UNNotificationDismissActionIdentifier = x; var a11: UNNotificationDefaultActionIdentifier = x; var a12: willPresent = x; var a13: didReceive = x; var a14: usernotifications = x; var a15: alarm = x; var a16: notification = x; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun alarm355DartCsScalaGroovyObjc() {
        // v0.1.355 alarm audit: Dart AndroidAlarmManager and oneShot, C# ScheduledToastNotification and ToastNotifier, Scala AlarmManager and setExact, Groovy AlarmManager and setExact, ObjC UNCalendarNotificationTrigger dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "AndroidAlarmManager", "var", "oneShot", "var", "oneShotAt", "var", "periodic", "var", "alarmClock", "var", "allowWhileIdle", "var", "wakeup", "var", "rescheduleOnReboot", "var", "FlutterLocalNotificationsPlugin", "var", "zonedSchedule", "var", "periodicallyShow", "var", "periodicallyShowWithDuration", "var", "matchDateTimeComponents", "var", "DateTimeComponents", "var", "pendingNotificationRequests", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: AndroidAlarmManager = x; var a1: oneShot = x; var a2: oneShotAt = x; var a3: periodic = x; var a4: alarmClock = x; var a5: allowWhileIdle = x; var a6: wakeup = x; var a7: rescheduleOnReboot = x; var a8: FlutterLocalNotificationsPlugin = x; var a9: zonedSchedule = x; var a10: periodicallyShow = x; var a11: periodicallyShowWithDuration = x; var a12: matchDateTimeComponents = x; var a13: DateTimeComponents = x; var a14: pendingNotificationRequests = x; var a15: initialize = x; var a16: cancel = x; var a17: exact = x; var a18: androidalarmmanager = x; var a19: flutter = x; var a20: dart = x; var a21: alarm = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AndroidAlarmManager = x; var a1: oneShot = x; var a2: oneShotAt = x; var a3: periodic = x; var a4: alarmClock = x; var a5: allowWhileIdle = x; var a6: wakeup = x; var a7: rescheduleOnReboot = x; var a8: FlutterLocalNotificationsPlugin = x; var a9: zonedSchedule = x; var a10: periodicallyShow = x; var a11: periodicallyShowWithDuration = x; var a12: matchDateTimeComponents = x; var a13: DateTimeComponents = x; var a14: pendingNotificationRequests = x; var a15: initialize = x; var a16: cancel = x; var a17: exact = x; var a18: androidalarmmanager = x; var a19: flutter = x; var a20: dart = x; var a21: alarm = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "AndroidAlarmManager", "var", "oneShot", "var", "periodic", "var", "canScheduleExactAlarms", "var", "var", "show", "var", "var", "var", "var", "true"),
            keywords("var a0: AndroidAlarmManager = x; var a1: oneShot = x; var a2: periodic = x; var a3: canScheduleExactAlarms = x; var a4: cancelAll = x; var a5: show = x; var a6: flutter = x; var a7: alarm = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AndroidAlarmManager = x; var a1: oneShot = x; var a2: periodic = x; var a3: canScheduleExactAlarms = x; var a4: cancelAll = x; var a5: show = x; var a6: flutter = x; var a7: alarm = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("ScheduledToastNotification", "null", "ScheduledTileNotification", "null", "ToastNotifier", "null", "ToastNotificationManager", "null", "ToastNotification", "null", "TileNotification", "null", "BadgeNotification", "null", "PushNotificationChannel", "null", "AddToSchedule", "null", "RemoveFromSchedule", "null", "GetScheduledToastNotifications", "null", "CreateToastNotifier", "null", "DeliveryTime", "null", "SnoozeInterval", "null", "MaximumSnoozeCount", "null", "SuppressPopup", "null", "ExpirationTime", "null", "ScheduledActionService", "null", "PeriodicTask", "null", "ResourceIntensiveTask", "null", "RecurrenceInterval", "null", "ScheduledAction", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("ScheduledToastNotification a0 = null; ScheduledTileNotification a1 = null; ToastNotifier a2 = null; ToastNotificationManager a3 = null; ToastNotification a4 = null; TileNotification a5 = null; BadgeNotification a6 = null; PushNotificationChannel a7 = null; AddToSchedule a8 = null; RemoveFromSchedule a9 = null; GetScheduledToastNotifications a10 = null; CreateToastNotifier a11 = null; DeliveryTime a12 = null; SnoozeInterval a13 = null; MaximumSnoozeCount a14 = null; SuppressPopup a15 = null; ExpirationTime a16 = null; ScheduledActionService a17 = null; PeriodicTask a18 = null; ResourceIntensiveTask a19 = null; RecurrenceInterval a20 = null; ScheduledAction a21 = null; windows a22 = null; notifications a23 = null; alarm a24 = null; toast a25 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ScheduledToastNotification a0 = null; ScheduledTileNotification a1 = null; ToastNotifier a2 = null; ToastNotificationManager a3 = null; ToastNotification a4 = null; TileNotification a5 = null; BadgeNotification a6 = null; PushNotificationChannel a7 = null; AddToSchedule a8 = null; RemoveFromSchedule a9 = null; GetScheduledToastNotifications a10 = null; CreateToastNotifier a11 = null; DeliveryTime a12 = null; SnoozeInterval a13 = null; MaximumSnoozeCount a14 = null; SuppressPopup a15 = null; ExpirationTime a16 = null; ScheduledActionService a17 = null; PeriodicTask a18 = null; ResourceIntensiveTask a19 = null; RecurrenceInterval a20 = null; ScheduledAction a21 = null; windows a22 = null; notifications a23 = null; alarm a24 = null; toast a25 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("ScheduledToastNotification", "null", "ToastNotificationHistory", "null", "Alarm", "null", "null", "ToastNotificationActivatedEventArgs", "null", "null", "null", "null", "bool", "true"),
            keywords("ScheduledToastNotification a0 = null; ToastNotificationHistory a1 = null; Alarm a2 = null; Reminder a3 = null; ToastNotificationActivatedEventArgs a4 = null; windows a5 = null; alarm a6 = null; toast a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ScheduledToastNotification a0 = null; ToastNotificationHistory a1 = null; Alarm a2 = null; Reminder a3 = null; ToastNotificationActivatedEventArgs a4 = null; windows a5 = null; alarm a6 = null; toast a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("val", "AlarmManager", "null", "val", "AlarmClockInfo", "null", "val", "PendingIntent", "null", "val", "OnAlarmListener", "null", "val", "AlarmClock", "null", "val", "setExact", "null", "val", "setExactAndAllowWhileIdle", "null", "val", "setAndAllowWhileIdle", "null", "val", "setInexactRepeating", "null", "val", "setRepeating", "null", "val", "setWindow", "null", "val", "setAlarmClock", "null", "val", "getNextAlarmClock", "null", "val", "canScheduleExactAlarms", "null", "val", "getTriggerTime", "null", "val", "getShowIntent", "null", "val", "RTC", "null", "val", "RTC_WAKEUP", "null", "val", "ELAPSED_REALTIME", "null", "val", "ELAPSED_REALTIME_WAKEUP", "null", "val", "INTERVAL_FIFTEEN_MINUTES", "null", "val", "INTERVAL_HALF_HOUR", "null", "val", "INTERVAL_HOUR", "null", "val", "INTERVAL_HALF_DAY", "null", "val", "INTERVAL_DAY", "null", "val", "ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED", "null", "val", "ACTION_NEXT_ALARM_CLOCK_CHANGED", "null", "val", "ACTION_SET_ALARM", "null", "val", "ACTION_SET_TIMER", "null", "val", "ACTION_SHOW_ALARMS", "null", "val", "ACTION_DISMISS_ALARM", "null", "val", "ACTION_SNOOZE_ALARM", "null", "val", "ACTION_SHOW_TIMERS", "null", "val", "EXTRA_HOUR", "null", "val", "EXTRA_MINUTES", "null", "val", "EXTRA_MESSAGE", "null", "val", "EXTRA_SKIP_UI", "null", "val", "EXTRA_LENGTH", "null", "val", "EXTRA_RINGTONE", "null", "val", "EXTRA_VIBRATE", "null", "val", "EXTRA_ALARM_SEARCH_MODE", "null", "val", "EXTRA_ALARM_SEARCH_TIME", "null", "val", "EXTRA_ALARM_SEARCH_LABEL", "null", "val", "VALUE_RINGTONE_SILENT", "null", "val", "VALUE_RINGTONE_DEFAULT", "null", "val", "FLAG_IMMUTABLE", "null", "val", "FLAG_MUTABLE", "null", "val", "FLAG_UPDATE_CURRENT", "null", "val", "FLAG_CANCEL_CURRENT", "null", "val", "FLAG_NO_CREATE", "null", "val", "FLAG_ONE_SHOT", "null", "val", "CountDownTimer", "null", "val", "Chronometer", "null", "val", "SystemClock", "null", "val", "elapsedRealtime", "null", "val", "uptimeMillis", "null", "val", "currentThreadTimeMillis", "null", "val", "Timer", "null", "val", "TimerTask", "null", "val", "ScheduledExecutorService", "null", "val", "ScheduledFuture", "null", "val", "scheduleAtFixedRate", "null", "val", "scheduleWithFixedDelay", "null", "val", "null", "val", "setTimeZone", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: AlarmManager = null; val a1: AlarmClockInfo = null; val a2: PendingIntent = null; val a3: OnAlarmListener = null; val a4: AlarmClock = null; val a5: setExact = null; val a6: setExactAndAllowWhileIdle = null; val a7: setAndAllowWhileIdle = null; val a8: setInexactRepeating = null; val a9: setRepeating = null; val a10: setWindow = null; val a11: setAlarmClock = null; val a12: getNextAlarmClock = null; val a13: canScheduleExactAlarms = null; val a14: getTriggerTime = null; val a15: getShowIntent = null; val a16: RTC = null; val a17: RTC_WAKEUP = null; val a18: ELAPSED_REALTIME = null; val a19: ELAPSED_REALTIME_WAKEUP = null; val a20: INTERVAL_FIFTEEN_MINUTES = null; val a21: INTERVAL_HALF_HOUR = null; val a22: INTERVAL_HOUR = null; val a23: INTERVAL_HALF_DAY = null; val a24: INTERVAL_DAY = null; val a25: ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED = null; val a26: ACTION_NEXT_ALARM_CLOCK_CHANGED = null; val a27: ACTION_SET_ALARM = null; val a28: ACTION_SET_TIMER = null; val a29: ACTION_SHOW_ALARMS = null; val a30: ACTION_DISMISS_ALARM = null; val a31: ACTION_SNOOZE_ALARM = null; val a32: ACTION_SHOW_TIMERS = null; val a33: EXTRA_HOUR = null; val a34: EXTRA_MINUTES = null; val a35: EXTRA_MESSAGE = null; val a36: EXTRA_SKIP_UI = null; val a37: EXTRA_LENGTH = null; val a38: EXTRA_RINGTONE = null; val a39: EXTRA_VIBRATE = null; val a40: EXTRA_ALARM_SEARCH_MODE = null; val a41: EXTRA_ALARM_SEARCH_TIME = null; val a42: EXTRA_ALARM_SEARCH_LABEL = null; val a43: VALUE_RINGTONE_SILENT = null; val a44: VALUE_RINGTONE_DEFAULT = null; val a45: FLAG_IMMUTABLE = null; val a46: FLAG_MUTABLE = null; val a47: FLAG_UPDATE_CURRENT = null; val a48: FLAG_CANCEL_CURRENT = null; val a49: FLAG_NO_CREATE = null; val a50: FLAG_ONE_SHOT = null; val a51: CountDownTimer = null; val a52: Chronometer = null; val a53: SystemClock = null; val a54: elapsedRealtime = null; val a55: uptimeMillis = null; val a56: currentThreadTimeMillis = null; val a57: Timer = null; val a58: TimerTask = null; val a59: ScheduledExecutorService = null; val a60: ScheduledFuture = null; val a61: scheduleAtFixedRate = null; val a62: scheduleWithFixedDelay = null; val a63: setTime = null; val a64: setTimeZone = null; val a65: cancel = null; val a66: send = null; val a67: getActivity = null; val a68: alarm = null; val a69: timer = null; val a70: app = null; val a71: android = null; val a72: content = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AlarmManager = null; val a1: AlarmClockInfo = null; val a2: PendingIntent = null; val a3: OnAlarmListener = null; val a4: AlarmClock = null; val a5: setExact = null; val a6: setExactAndAllowWhileIdle = null; val a7: setAndAllowWhileIdle = null; val a8: setInexactRepeating = null; val a9: setRepeating = null; val a10: setWindow = null; val a11: setAlarmClock = null; val a12: getNextAlarmClock = null; val a13: canScheduleExactAlarms = null; val a14: getTriggerTime = null; val a15: getShowIntent = null; val a16: RTC = null; val a17: RTC_WAKEUP = null; val a18: ELAPSED_REALTIME = null; val a19: ELAPSED_REALTIME_WAKEUP = null; val a20: INTERVAL_FIFTEEN_MINUTES = null; val a21: INTERVAL_HALF_HOUR = null; val a22: INTERVAL_HOUR = null; val a23: INTERVAL_HALF_DAY = null; val a24: INTERVAL_DAY = null; val a25: ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED = null; val a26: ACTION_NEXT_ALARM_CLOCK_CHANGED = null; val a27: ACTION_SET_ALARM = null; val a28: ACTION_SET_TIMER = null; val a29: ACTION_SHOW_ALARMS = null; val a30: ACTION_DISMISS_ALARM = null; val a31: ACTION_SNOOZE_ALARM = null; val a32: ACTION_SHOW_TIMERS = null; val a33: EXTRA_HOUR = null; val a34: EXTRA_MINUTES = null; val a35: EXTRA_MESSAGE = null; val a36: EXTRA_SKIP_UI = null; val a37: EXTRA_LENGTH = null; val a38: EXTRA_RINGTONE = null; val a39: EXTRA_VIBRATE = null; val a40: EXTRA_ALARM_SEARCH_MODE = null; val a41: EXTRA_ALARM_SEARCH_TIME = null; val a42: EXTRA_ALARM_SEARCH_LABEL = null; val a43: VALUE_RINGTONE_SILENT = null; val a44: VALUE_RINGTONE_DEFAULT = null; val a45: FLAG_IMMUTABLE = null; val a46: FLAG_MUTABLE = null; val a47: FLAG_UPDATE_CURRENT = null; val a48: FLAG_CANCEL_CURRENT = null; val a49: FLAG_NO_CREATE = null; val a50: FLAG_ONE_SHOT = null; val a51: CountDownTimer = null; val a52: Chronometer = null; val a53: SystemClock = null; val a54: elapsedRealtime = null; val a55: uptimeMillis = null; val a56: currentThreadTimeMillis = null; val a57: Timer = null; val a58: TimerTask = null; val a59: ScheduledExecutorService = null; val a60: ScheduledFuture = null; val a61: scheduleAtFixedRate = null; val a62: scheduleWithFixedDelay = null; val a63: setTime = null; val a64: setTimeZone = null; val a65: cancel = null; val a66: send = null; val a67: getActivity = null; val a68: alarm = null; val a69: timer = null; val a70: app = null; val a71: android = null; val a72: content = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "getForegroundService", "null", "val", "getBroadcast", "null", "val", "getService", "null", "val", "getActivities", "null", "val", "IntentSender", "null", "val", "getIntentSender", "null", "val", "SCHEDULE_EXACT_ALARM", "null", "val", "USE_EXACT_ALARM", "null", "val", "AlarmManagerCompat", "null", "val", "PendingIntentCompat", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: getForegroundService = null; val a1: getBroadcast = null; val a2: getService = null; val a3: getActivities = null; val a4: IntentSender = null; val a5: getIntentSender = null; val a6: SCHEDULE_EXACT_ALARM = null; val a7: USE_EXACT_ALARM = null; val a8: AlarmManagerCompat = null; val a9: PendingIntentCompat = null; val a10: onTick = null; val a11: onFinish = null; val a12: setBase = null; val a13: setCountDown = null; val a14: postDelayed = null; val a15: removeCallbacks = null; val a16: sleep = null; val a17: setCurrentTimeMillis = null; val a18: alarm = null; val a19: timer = null; val a20: content = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: getForegroundService = null; val a1: getBroadcast = null; val a2: getService = null; val a3: getActivities = null; val a4: IntentSender = null; val a5: getIntentSender = null; val a6: SCHEDULE_EXACT_ALARM = null; val a7: USE_EXACT_ALARM = null; val a8: AlarmManagerCompat = null; val a9: PendingIntentCompat = null; val a10: onTick = null; val a11: onFinish = null; val a12: setBase = null; val a13: setCountDown = null; val a14: postDelayed = null; val a15: removeCallbacks = null; val a16: sleep = null; val a17: setCurrentTimeMillis = null; val a18: alarm = null; val a19: timer = null; val a20: content = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("AlarmManager", "null", "AlarmClockInfo", "null", "PendingIntent", "null", "OnAlarmListener", "null", "AlarmClock", "null", "setExact", "null", "setExactAndAllowWhileIdle", "null", "setAndAllowWhileIdle", "null", "setInexactRepeating", "null", "setRepeating", "null", "setWindow", "null", "setAlarmClock", "null", "getNextAlarmClock", "null", "canScheduleExactAlarms", "null", "getTriggerTime", "null", "getShowIntent", "null", "RTC", "null", "RTC_WAKEUP", "null", "ELAPSED_REALTIME", "null", "ELAPSED_REALTIME_WAKEUP", "null", "INTERVAL_FIFTEEN_MINUTES", "null", "INTERVAL_HALF_HOUR", "null", "INTERVAL_HOUR", "null", "INTERVAL_HALF_DAY", "null", "INTERVAL_DAY", "null", "ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED", "null", "ACTION_NEXT_ALARM_CLOCK_CHANGED", "null", "ACTION_SET_ALARM", "null", "ACTION_SET_TIMER", "null", "ACTION_SHOW_ALARMS", "null", "ACTION_DISMISS_ALARM", "null", "ACTION_SNOOZE_ALARM", "null", "ACTION_SHOW_TIMERS", "null", "EXTRA_HOUR", "null", "EXTRA_MINUTES", "null", "EXTRA_MESSAGE", "null", "EXTRA_SKIP_UI", "null", "EXTRA_LENGTH", "null", "EXTRA_RINGTONE", "null", "EXTRA_VIBRATE", "null", "EXTRA_ALARM_SEARCH_MODE", "null", "EXTRA_ALARM_SEARCH_TIME", "null", "EXTRA_ALARM_SEARCH_LABEL", "null", "VALUE_RINGTONE_SILENT", "null", "VALUE_RINGTONE_DEFAULT", "null", "FLAG_IMMUTABLE", "null", "FLAG_MUTABLE", "null", "FLAG_UPDATE_CURRENT", "null", "FLAG_CANCEL_CURRENT", "null", "FLAG_NO_CREATE", "null", "FLAG_ONE_SHOT", "null", "CountDownTimer", "null", "Chronometer", "null", "SystemClock", "null", "elapsedRealtime", "null", "uptimeMillis", "null", "currentThreadTimeMillis", "null", "Timer", "null", "TimerTask", "null", "ScheduledExecutorService", "null", "ScheduledFuture", "null", "scheduleAtFixedRate", "null", "scheduleWithFixedDelay", "null", "null", "setTimeZone", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("AlarmManager a0 = null; AlarmClockInfo a1 = null; PendingIntent a2 = null; OnAlarmListener a3 = null; AlarmClock a4 = null; setExact a5 = null; setExactAndAllowWhileIdle a6 = null; setAndAllowWhileIdle a7 = null; setInexactRepeating a8 = null; setRepeating a9 = null; setWindow a10 = null; setAlarmClock a11 = null; getNextAlarmClock a12 = null; canScheduleExactAlarms a13 = null; getTriggerTime a14 = null; getShowIntent a15 = null; RTC a16 = null; RTC_WAKEUP a17 = null; ELAPSED_REALTIME a18 = null; ELAPSED_REALTIME_WAKEUP a19 = null; INTERVAL_FIFTEEN_MINUTES a20 = null; INTERVAL_HALF_HOUR a21 = null; INTERVAL_HOUR a22 = null; INTERVAL_HALF_DAY a23 = null; INTERVAL_DAY a24 = null; ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED a25 = null; ACTION_NEXT_ALARM_CLOCK_CHANGED a26 = null; ACTION_SET_ALARM a27 = null; ACTION_SET_TIMER a28 = null; ACTION_SHOW_ALARMS a29 = null; ACTION_DISMISS_ALARM a30 = null; ACTION_SNOOZE_ALARM a31 = null; ACTION_SHOW_TIMERS a32 = null; EXTRA_HOUR a33 = null; EXTRA_MINUTES a34 = null; EXTRA_MESSAGE a35 = null; EXTRA_SKIP_UI a36 = null; EXTRA_LENGTH a37 = null; EXTRA_RINGTONE a38 = null; EXTRA_VIBRATE a39 = null; EXTRA_ALARM_SEARCH_MODE a40 = null; EXTRA_ALARM_SEARCH_TIME a41 = null; EXTRA_ALARM_SEARCH_LABEL a42 = null; VALUE_RINGTONE_SILENT a43 = null; VALUE_RINGTONE_DEFAULT a44 = null; FLAG_IMMUTABLE a45 = null; FLAG_MUTABLE a46 = null; FLAG_UPDATE_CURRENT a47 = null; FLAG_CANCEL_CURRENT a48 = null; FLAG_NO_CREATE a49 = null; FLAG_ONE_SHOT a50 = null; CountDownTimer a51 = null; Chronometer a52 = null; SystemClock a53 = null; elapsedRealtime a54 = null; uptimeMillis a55 = null; currentThreadTimeMillis a56 = null; Timer a57 = null; TimerTask a58 = null; ScheduledExecutorService a59 = null; ScheduledFuture a60 = null; scheduleAtFixedRate a61 = null; scheduleWithFixedDelay a62 = null; setTime a63 = null; setTimeZone a64 = null; cancel a65 = null; send a66 = null; getActivity a67 = null; alarm a68 = null; timer a69 = null; app a70 = null; android a71 = null; content a72 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("AlarmManager a0 = null; AlarmClockInfo a1 = null; PendingIntent a2 = null; OnAlarmListener a3 = null; AlarmClock a4 = null; setExact a5 = null; setExactAndAllowWhileIdle a6 = null; setAndAllowWhileIdle a7 = null; setInexactRepeating a8 = null; setRepeating a9 = null; setWindow a10 = null; setAlarmClock a11 = null; getNextAlarmClock a12 = null; canScheduleExactAlarms a13 = null; getTriggerTime a14 = null; getShowIntent a15 = null; RTC a16 = null; RTC_WAKEUP a17 = null; ELAPSED_REALTIME a18 = null; ELAPSED_REALTIME_WAKEUP a19 = null; INTERVAL_FIFTEEN_MINUTES a20 = null; INTERVAL_HALF_HOUR a21 = null; INTERVAL_HOUR a22 = null; INTERVAL_HALF_DAY a23 = null; INTERVAL_DAY a24 = null; ACTION_SCHEDULE_EXACT_ALARM_PERMISSION_STATE_CHANGED a25 = null; ACTION_NEXT_ALARM_CLOCK_CHANGED a26 = null; ACTION_SET_ALARM a27 = null; ACTION_SET_TIMER a28 = null; ACTION_SHOW_ALARMS a29 = null; ACTION_DISMISS_ALARM a30 = null; ACTION_SNOOZE_ALARM a31 = null; ACTION_SHOW_TIMERS a32 = null; EXTRA_HOUR a33 = null; EXTRA_MINUTES a34 = null; EXTRA_MESSAGE a35 = null; EXTRA_SKIP_UI a36 = null; EXTRA_LENGTH a37 = null; EXTRA_RINGTONE a38 = null; EXTRA_VIBRATE a39 = null; EXTRA_ALARM_SEARCH_MODE a40 = null; EXTRA_ALARM_SEARCH_TIME a41 = null; EXTRA_ALARM_SEARCH_LABEL a42 = null; VALUE_RINGTONE_SILENT a43 = null; VALUE_RINGTONE_DEFAULT a44 = null; FLAG_IMMUTABLE a45 = null; FLAG_MUTABLE a46 = null; FLAG_UPDATE_CURRENT a47 = null; FLAG_CANCEL_CURRENT a48 = null; FLAG_NO_CREATE a49 = null; FLAG_ONE_SHOT a50 = null; CountDownTimer a51 = null; Chronometer a52 = null; SystemClock a53 = null; elapsedRealtime a54 = null; uptimeMillis a55 = null; currentThreadTimeMillis a56 = null; Timer a57 = null; TimerTask a58 = null; ScheduledExecutorService a59 = null; ScheduledFuture a60 = null; scheduleAtFixedRate a61 = null; scheduleWithFixedDelay a62 = null; setTime a63 = null; setTimeZone a64 = null; cancel a65 = null; send a66 = null; getActivity a67 = null; alarm a68 = null; timer a69 = null; app a70 = null; android a71 = null; content a72 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("getForegroundService", "null", "getBroadcast", "null", "getService", "null", "getActivities", "null", "IntentSender", "null", "getIntentSender", "null", "SCHEDULE_EXACT_ALARM", "null", "USE_EXACT_ALARM", "null", "AlarmManagerCompat", "null", "PendingIntentCompat", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("getForegroundService a0 = null; getBroadcast a1 = null; getService a2 = null; getActivities a3 = null; IntentSender a4 = null; getIntentSender a5 = null; SCHEDULE_EXACT_ALARM a6 = null; USE_EXACT_ALARM a7 = null; AlarmManagerCompat a8 = null; PendingIntentCompat a9 = null; onTick a10 = null; onFinish a11 = null; setBase a12 = null; setCountDown a13 = null; postDelayed a14 = null; removeCallbacks a15 = null; sleep a16 = null; setCurrentTimeMillis a17 = null; alarm a18 = null; timer a19 = null; content a20 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("getForegroundService a0 = null; getBroadcast a1 = null; getService a2 = null; getActivities a3 = null; IntentSender a4 = null; getIntentSender a5 = null; SCHEDULE_EXACT_ALARM a6 = null; USE_EXACT_ALARM a7 = null; AlarmManagerCompat a8 = null; PendingIntentCompat a9 = null; onTick a10 = null; onFinish a11 = null; setBase a12 = null; setCountDown a13 = null; postDelayed a14 = null; removeCallbacks a15 = null; sleep a16 = null; setCurrentTimeMillis a17 = null; alarm a18 = null; timer a19 = null; content a20 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("UNCalendarNotificationTrigger", "nil", "UNTimeIntervalNotificationTrigger", "nil", "UNLocationNotificationTrigger", "nil", "UNPushNotificationTrigger", "nil", "UNNotificationTrigger", "nil", "UNNotificationRequest", "nil", "UNMutableNotificationContent", "nil", "UNNotificationContent", "nil", "UNNotification", "nil", "UNNotificationResponse", "nil", "UNUserNotificationCenter", "nil", "UNNotificationSettings", "nil", "UNNotificationCategory", "nil", "UNNotificationAction", "nil", "UNTextInputNotificationAction", "nil", "UNNotificationAttachment", "nil", "UNNotificationSound", "nil", "triggerWithDateMatchingComponents", "nil", "triggerWithTimeInterval", "nil", "dateComponents", "nil", "repeats", "nil", "timeInterval", "nil", "nextTriggerDate", "nil", "requestWithIdentifier", "nil", "getPendingNotificationRequestsWithCompletionHandler", "nil", "removePendingNotificationRequestsWithIdentifiers", "nil", "removeAllPendingNotificationRequests", "nil", "getDeliveredNotificationsWithCompletionHandler", "nil", "removeDeliveredNotificationsWithIdentifiers", "nil", "removeAllDeliveredNotifications", "nil", "requestAuthorizationWithOptions", "nil", "getNotificationSettingsWithCompletionHandler", "nil", "setNotificationCategories", "nil", "getNotificationCategoriesWithCompletionHandler", "nil", "currentNotificationCenter", "nil", "UNAuthorizationStatusAuthorized", "nil", "UNAuthorizationOptionAlert", "nil", "UNNotificationPresentationOptionBanner", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UNCalendarNotificationTrigger *a0 = nil; UNTimeIntervalNotificationTrigger *a1 = nil; UNLocationNotificationTrigger *a2 = nil; UNPushNotificationTrigger *a3 = nil; UNNotificationTrigger *a4 = nil; UNNotificationRequest *a5 = nil; UNMutableNotificationContent *a6 = nil; UNNotificationContent *a7 = nil; UNNotification *a8 = nil; UNNotificationResponse *a9 = nil; UNUserNotificationCenter *a10 = nil; UNNotificationSettings *a11 = nil; UNNotificationCategory *a12 = nil; UNNotificationAction *a13 = nil; UNTextInputNotificationAction *a14 = nil; UNNotificationAttachment *a15 = nil; UNNotificationSound *a16 = nil; triggerWithDateMatchingComponents *a17 = nil; triggerWithTimeInterval *a18 = nil; dateComponents *a19 = nil; repeats *a20 = nil; timeInterval *a21 = nil; nextTriggerDate *a22 = nil; requestWithIdentifier *a23 = nil; getPendingNotificationRequestsWithCompletionHandler *a24 = nil; removePendingNotificationRequestsWithIdentifiers *a25 = nil; removeAllPendingNotificationRequests *a26 = nil; getDeliveredNotificationsWithCompletionHandler *a27 = nil; removeDeliveredNotificationsWithIdentifiers *a28 = nil; removeAllDeliveredNotifications *a29 = nil; requestAuthorizationWithOptions *a30 = nil; getNotificationSettingsWithCompletionHandler *a31 = nil; setNotificationCategories *a32 = nil; getNotificationCategoriesWithCompletionHandler *a33 = nil; currentNotificationCenter *a34 = nil; UNAuthorizationStatusAuthorized *a35 = nil; UNAuthorizationOptionAlert *a36 = nil; UNNotificationPresentationOptionBanner *a37 = nil; trigger *a38 = nil; content *a39 = nil; identifier *a40 = nil; usernotifications *a41 = nil; notification *a42 = nil; alarm *a43 = nil; calendar *a44 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UNCalendarNotificationTrigger *a0 = nil; UNTimeIntervalNotificationTrigger *a1 = nil; UNLocationNotificationTrigger *a2 = nil; UNPushNotificationTrigger *a3 = nil; UNNotificationTrigger *a4 = nil; UNNotificationRequest *a5 = nil; UNMutableNotificationContent *a6 = nil; UNNotificationContent *a7 = nil; UNNotification *a8 = nil; UNNotificationResponse *a9 = nil; UNUserNotificationCenter *a10 = nil; UNNotificationSettings *a11 = nil; UNNotificationCategory *a12 = nil; UNNotificationAction *a13 = nil; UNTextInputNotificationAction *a14 = nil; UNNotificationAttachment *a15 = nil; UNNotificationSound *a16 = nil; triggerWithDateMatchingComponents *a17 = nil; triggerWithTimeInterval *a18 = nil; dateComponents *a19 = nil; repeats *a20 = nil; timeInterval *a21 = nil; nextTriggerDate *a22 = nil; requestWithIdentifier *a23 = nil; getPendingNotificationRequestsWithCompletionHandler *a24 = nil; removePendingNotificationRequestsWithIdentifiers *a25 = nil; removeAllPendingNotificationRequests *a26 = nil; getDeliveredNotificationsWithCompletionHandler *a27 = nil; removeDeliveredNotificationsWithIdentifiers *a28 = nil; removeAllDeliveredNotifications *a29 = nil; requestAuthorizationWithOptions *a30 = nil; getNotificationSettingsWithCompletionHandler *a31 = nil; setNotificationCategories *a32 = nil; getNotificationCategoriesWithCompletionHandler *a33 = nil; currentNotificationCenter *a34 = nil; UNAuthorizationStatusAuthorized *a35 = nil; UNAuthorizationOptionAlert *a36 = nil; UNNotificationPresentationOptionBanner *a37 = nil; trigger *a38 = nil; content *a39 = nil; identifier *a40 = nil; usernotifications *a41 = nil; notification *a42 = nil; alarm *a43 = nil; calendar *a44 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("UNNotificationSoundName", "nil", "defaultCriticalSound", "nil", "criticalSoundNamed", "nil", "soundNamed", "nil", "UNTextInputNotificationResponse", "nil", "nil", "defaultActionIdentifier", "nil", "dismissActionIdentifier", "nil", "UNNotificationDismissActionIdentifier", "nil", "UNNotificationDefaultActionIdentifier", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UNNotificationSoundName *a0 = nil; defaultCriticalSound *a1 = nil; criticalSoundNamed *a2 = nil; soundNamed *a3 = nil; UNTextInputNotificationResponse *a4 = nil; userText *a5 = nil; defaultActionIdentifier *a6 = nil; dismissActionIdentifier *a7 = nil; UNNotificationDismissActionIdentifier *a8 = nil; UNNotificationDefaultActionIdentifier *a9 = nil; usernotifications *a10 = nil; alarm *a11 = nil; notification *a12 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UNNotificationSoundName *a0 = nil; defaultCriticalSound *a1 = nil; criticalSoundNamed *a2 = nil; soundNamed *a3 = nil; UNTextInputNotificationResponse *a4 = nil; userText *a5 = nil; defaultActionIdentifier *a6 = nil; dismissActionIdentifier *a7 = nil; UNNotificationDismissActionIdentifier *a8 = nil; UNNotificationDefaultActionIdentifier *a9 = nil; usernotifications *a10 = nil; alarm *a11 = nil; notification *a12 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun alarm355JsHtmlPythonConfirm() {
        // v0.1.355 alarm audit: JS TimestampTrigger stays plain, navigator dyes as before; HTML data-alarm and lang dye as before, Python AlarmManager stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "PeriodicSyncManager", "const", "const", "const", "navigator", "const", "const", "const", "window", "const", "true"),
            keywords("const a0 = TimestampTrigger; const a1 = NotificationTrigger; const a2 = showNotification; const a3 = getNotifications; const a4 = PeriodicSyncManager; const a5 = periodicSync; const a6 = onAlarm; const a7 = navigator; const a8 = alarm; const a9 = notification; const a10 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = TimestampTrigger; const a1 = NotificationTrigger; const a2 = showNotification; const a3 = getNotifications; const a4 = PeriodicSyncManager; const a5 = periodicSync; const a6 = onAlarm; const a7 = navigator; const a8 = alarm; const a9 = notification; const a10 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = TimestampTrigger; const a1 = showNotification; const a2 = navigator; const a3 = alarm; const a4 = notification; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = TimestampTrigger; const a1 = showNotification; const a2 = navigator; const a3 = alarm; const a4 = notification; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "PeriodicSyncManager", "let", "let", "let", "navigator", "let", "let", "let", "window", "const", "boolean", "true"),
            keywords("let a0: TimestampTrigger = x; let a1: NotificationTrigger = x; let a2: showNotification = x; let a3: getNotifications = x; let a4: PeriodicSyncManager = x; let a5: periodicSync = x; let a6: onAlarm = x; let a7: navigator = x; let a8: alarm = x; let a9: notification = x; let a10: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: TimestampTrigger = x; let a1: NotificationTrigger = x; let a2: showNotification = x; let a3: getNotifications = x; let a4: PeriodicSyncManager = x; let a5: periodicSync = x; let a6: onAlarm = x; let a7: navigator = x; let a8: alarm = x; let a9: notification = x; let a10: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: TimestampTrigger = x; let a1: showNotification = x; let a2: navigator = x; let a3: alarm = x; let a4: notification = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: TimestampTrigger = x; let a1: showNotification = x; let a2: navigator = x; let a3: alarm = x; let a4: notification = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("<div", "data-alarm", "lang", "</div", "<script", "</script"),
            keywords("<div data-alarm=\"app\" lang=\"en\"></div><script>const a = alarm;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-alarm=\"app\" lang=\"en\"></div><script>const a = alarm;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-alarm", "lang", "</div"),
            keywords("<div data-alarm=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-alarm=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = AlarmManager\nb = UNCalendarNotificationTrigger\nc = AndroidAlarmManager\nd = ScheduledToastNotification\ne = alarmManager\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AlarmManager\nb = UNCalendarNotificationTrigger\nc = AndroidAlarmManager\nd = ScheduledToastNotification\ne = alarmManager\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = AlarmManager\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AlarmManager\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: AlarmManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: AlarmManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 355\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 355\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 355\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 355\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = AlarmManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AlarmManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 355; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 355; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 355\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 355\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 355\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 355\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 355; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 355; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 355; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 355; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("AlarmManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AlarmManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("AlarmManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AlarmManager true", SyntaxLanguage.PLAIN)
        )
    }
}
