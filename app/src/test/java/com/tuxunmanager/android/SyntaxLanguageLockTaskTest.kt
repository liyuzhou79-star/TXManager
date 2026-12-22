package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageLockTaskTest: locktask audit tests
 * in v0.1.401 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageLockTaskTest {

    @Test
    fun locktask401KotlinJavaScala() {
        // v0.1.401 locktask audit: Kotlin onLockTaskModeEntering and ACTION_LOCK_TASK_ENTERING, Java getLockTaskModeState, Scala onLockTaskModeEntering, startLockTask dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "startLockTask", "val", "stopLockTask", "val", "isInLockTaskMode", "val", "setLockTaskPackages", "val", "getLockTaskPackages", "val", "isLockTaskPermitted", "val", "setLockTaskFeatures", "val", "getLockTaskFeatures", "val", "LOCK_TASK_MODE_NONE", "val", "LOCK_TASK_MODE_LOCKED", "val", "LOCK_TASK_MODE_PINNED", "val", "LOCK_TASK_FEATURE_NONE", "val", "LOCK_TASK_FEATURE_SYSTEM_INFO", "val", "LOCK_TASK_FEATURE_NOTIFICATIONS", "val", "LOCK_TASK_FEATURE_HOME", "val", "LOCK_TASK_FEATURE_OVERVIEW", "val", "LOCK_TASK_FEATURE_GLOBAL_ACTIONS", "val", "LOCK_TASK_FEATURE_KEYGUARD", "val", "LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK", "val", "LOCK_TASK_FEATURE_IN_CALL", "val", "DevicePolicyManager", "val", "ActivityManager", "val", "DeviceAdminReceiver", "val", "ActivityOptions", "val", "ActivityInfo", "val", "UserManager", "val", "DISALLOW_ADD_USER", "val", "clearUserRestriction", "val", "FLAG_KEEP_SCREEN_ON", "val", "setKeyguardDisabled", "val", "setStatusBarDisabled", "val", "onLockTaskModeEntering", "val", "onLockTaskModeExiting", "val", "ACTION_LOCK_TASK_ENTERING", "val", "ACTION_LOCK_TASK_EXITING", "val", "EXTRA_LOCK_TASK_PACKAGE", "val", "getLockTaskModeState", "val", "lockTaskModeState", "val", "setLockTaskEnabled", "val", "getLockTaskMode", "val", "lockTaskMode", "val", "lockTaskLaunchMode", "val", "LOCK_TASK_LAUNCH_MODE_DEFAULT", "val", "LOCK_TASK_LAUNCH_MODE_NEVER", "val", "LOCK_TASK_LAUNCH_MODE_ALWAYS", "val", "LOCK_TASK_LAUNCH_MODE_IF_WHITELISTED", "val", "LOCK_TASK_LAUNCH_MODE_IF_ALLOWLISTED", "val", "if_whitelisted", "val", "DISALLOW_CREATE_WINDOWS", "val", "DISALLOW_FACTORY_RESET", "val", "DISALLOW_SAFE_BOOT", "val", "DISALLOW_MOUNT_PHYSICAL_MEDIA", "val", "DISALLOW_ADJUST_VOLUME", "val", "DISALLOW_SYSTEM_ERROR_DIALOGS", "val", "addUserRestriction", "val", "addPersistentPreferredActivity", "val", "clearPackagePersistentPreferredActivities", "val", "DevicePolicyIdentifiers", "val", "LOCK_TASK_POLICY", "val", "MANAGE_DEVICE_POLICY_LOCK_TASK", "val", "val", "val", "val", "val", "unlock", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: startLockTask = x; val a1: stopLockTask = x; val a2: isInLockTaskMode = x; val a3: setLockTaskPackages = x; val a4: getLockTaskPackages = x; val a5: isLockTaskPermitted = x; val a6: setLockTaskFeatures = x; val a7: getLockTaskFeatures = x; val a8: LOCK_TASK_MODE_NONE = x; val a9: LOCK_TASK_MODE_LOCKED = x; val a10: LOCK_TASK_MODE_PINNED = x; val a11: LOCK_TASK_FEATURE_NONE = x; val a12: LOCK_TASK_FEATURE_SYSTEM_INFO = x; val a13: LOCK_TASK_FEATURE_NOTIFICATIONS = x; val a14: LOCK_TASK_FEATURE_HOME = x; val a15: LOCK_TASK_FEATURE_OVERVIEW = x; val a16: LOCK_TASK_FEATURE_GLOBAL_ACTIONS = x; val a17: LOCK_TASK_FEATURE_KEYGUARD = x; val a18: LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK = x; val a19: LOCK_TASK_FEATURE_IN_CALL = x; val a20: DevicePolicyManager = x; val a21: ActivityManager = x; val a22: DeviceAdminReceiver = x; val a23: ActivityOptions = x; val a24: ActivityInfo = x; val a25: UserManager = x; val a26: DISALLOW_ADD_USER = x; val a27: clearUserRestriction = x; val a28: FLAG_KEEP_SCREEN_ON = x; val a29: setKeyguardDisabled = x; val a30: setStatusBarDisabled = x; val a31: onLockTaskModeEntering = x; val a32: onLockTaskModeExiting = x; val a33: ACTION_LOCK_TASK_ENTERING = x; val a34: ACTION_LOCK_TASK_EXITING = x; val a35: EXTRA_LOCK_TASK_PACKAGE = x; val a36: getLockTaskModeState = x; val a37: lockTaskModeState = x; val a38: setLockTaskEnabled = x; val a39: getLockTaskMode = x; val a40: lockTaskMode = x; val a41: lockTaskLaunchMode = x; val a42: LOCK_TASK_LAUNCH_MODE_DEFAULT = x; val a43: LOCK_TASK_LAUNCH_MODE_NEVER = x; val a44: LOCK_TASK_LAUNCH_MODE_ALWAYS = x; val a45: LOCK_TASK_LAUNCH_MODE_IF_WHITELISTED = x; val a46: LOCK_TASK_LAUNCH_MODE_IF_ALLOWLISTED = x; val a47: if_whitelisted = x; val a48: DISALLOW_CREATE_WINDOWS = x; val a49: DISALLOW_FACTORY_RESET = x; val a50: DISALLOW_SAFE_BOOT = x; val a51: DISALLOW_MOUNT_PHYSICAL_MEDIA = x; val a52: DISALLOW_ADJUST_VOLUME = x; val a53: DISALLOW_SYSTEM_ERROR_DIALOGS = x; val a54: addUserRestriction = x; val a55: addPersistentPreferredActivity = x; val a56: clearPackagePersistentPreferredActivities = x; val a57: DevicePolicyIdentifiers = x; val a58: LOCK_TASK_POLICY = x; val a59: MANAGE_DEVICE_POLICY_LOCK_TASK = x; val a60: pin = x; val a61: pinned = x; val a62: lock = x; val a63: locked = x; val a64: unlock = x; val a65: kiosk = x; val a66: Kiosk = x; val a67: screenPinning = x; val a68: ScreenPinning = x; val a69: lockTask = x; val a70: android = x; val a71: androidx = x; val a72: activity = x; val a73: admin = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: startLockTask = x; val a1: stopLockTask = x; val a2: isInLockTaskMode = x; val a3: setLockTaskPackages = x; val a4: getLockTaskPackages = x; val a5: isLockTaskPermitted = x; val a6: setLockTaskFeatures = x; val a7: getLockTaskFeatures = x; val a8: LOCK_TASK_MODE_NONE = x; val a9: LOCK_TASK_MODE_LOCKED = x; val a10: LOCK_TASK_MODE_PINNED = x; val a11: LOCK_TASK_FEATURE_NONE = x; val a12: LOCK_TASK_FEATURE_SYSTEM_INFO = x; val a13: LOCK_TASK_FEATURE_NOTIFICATIONS = x; val a14: LOCK_TASK_FEATURE_HOME = x; val a15: LOCK_TASK_FEATURE_OVERVIEW = x; val a16: LOCK_TASK_FEATURE_GLOBAL_ACTIONS = x; val a17: LOCK_TASK_FEATURE_KEYGUARD = x; val a18: LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK = x; val a19: LOCK_TASK_FEATURE_IN_CALL = x; val a20: DevicePolicyManager = x; val a21: ActivityManager = x; val a22: DeviceAdminReceiver = x; val a23: ActivityOptions = x; val a24: ActivityInfo = x; val a25: UserManager = x; val a26: DISALLOW_ADD_USER = x; val a27: clearUserRestriction = x; val a28: FLAG_KEEP_SCREEN_ON = x; val a29: setKeyguardDisabled = x; val a30: setStatusBarDisabled = x; val a31: onLockTaskModeEntering = x; val a32: onLockTaskModeExiting = x; val a33: ACTION_LOCK_TASK_ENTERING = x; val a34: ACTION_LOCK_TASK_EXITING = x; val a35: EXTRA_LOCK_TASK_PACKAGE = x; val a36: getLockTaskModeState = x; val a37: lockTaskModeState = x; val a38: setLockTaskEnabled = x; val a39: getLockTaskMode = x; val a40: lockTaskMode = x; val a41: lockTaskLaunchMode = x; val a42: LOCK_TASK_LAUNCH_MODE_DEFAULT = x; val a43: LOCK_TASK_LAUNCH_MODE_NEVER = x; val a44: LOCK_TASK_LAUNCH_MODE_ALWAYS = x; val a45: LOCK_TASK_LAUNCH_MODE_IF_WHITELISTED = x; val a46: LOCK_TASK_LAUNCH_MODE_IF_ALLOWLISTED = x; val a47: if_whitelisted = x; val a48: DISALLOW_CREATE_WINDOWS = x; val a49: DISALLOW_FACTORY_RESET = x; val a50: DISALLOW_SAFE_BOOT = x; val a51: DISALLOW_MOUNT_PHYSICAL_MEDIA = x; val a52: DISALLOW_ADJUST_VOLUME = x; val a53: DISALLOW_SYSTEM_ERROR_DIALOGS = x; val a54: addUserRestriction = x; val a55: addPersistentPreferredActivity = x; val a56: clearPackagePersistentPreferredActivities = x; val a57: DevicePolicyIdentifiers = x; val a58: LOCK_TASK_POLICY = x; val a59: MANAGE_DEVICE_POLICY_LOCK_TASK = x; val a60: pin = x; val a61: pinned = x; val a62: lock = x; val a63: locked = x; val a64: unlock = x; val a65: kiosk = x; val a66: Kiosk = x; val a67: screenPinning = x; val a68: ScreenPinning = x; val a69: lockTask = x; val a70: android = x; val a71: androidx = x; val a72: activity = x; val a73: admin = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "unlock", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: LockTaskFeature = x; val a1: LockTaskMode = x; val a2: isLockTaskEnabled = x; val a3: if_allowlisted = x; val a4: lock_to_app_enabled = x; val a5: LOCK_TO_APP_ENABLED = x; val a6: KioskCustomization = x; val a7: kioskCustomization = x; val a8: STAY_ON_WHILE_PLUGGED_IN = x; val a9: ACTION_MAIN = x; val a10: CATEGORY_HOME = x; val a11: CATEGORY_DEFAULT = x; val a12: setHomeActivity = x; val a13: KioskModeActivity = x; val a14: GuidedAccess = x; val a15: isGuidedAccessEnabled = x; val a16: AssignedAccess = x; val a17: pin = x; val a18: pinned = x; val a19: lock = x; val a20: locked = x; val a21: unlock = x; val a22: kiosk = x; val a23: Kiosk = x; val a24: screenPinning = x; val a25: ScreenPinning = x; val a26: lockTask = x; val a27: android = x; val a28: androidx = x; val a29: activity = x; val a30: admin = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: LockTaskFeature = x; val a1: LockTaskMode = x; val a2: isLockTaskEnabled = x; val a3: if_allowlisted = x; val a4: lock_to_app_enabled = x; val a5: LOCK_TO_APP_ENABLED = x; val a6: KioskCustomization = x; val a7: kioskCustomization = x; val a8: STAY_ON_WHILE_PLUGGED_IN = x; val a9: ACTION_MAIN = x; val a10: CATEGORY_HOME = x; val a11: CATEGORY_DEFAULT = x; val a12: setHomeActivity = x; val a13: KioskModeActivity = x; val a14: GuidedAccess = x; val a15: isGuidedAccessEnabled = x; val a16: AssignedAccess = x; val a17: pin = x; val a18: pinned = x; val a19: lock = x; val a20: locked = x; val a21: unlock = x; val a22: kiosk = x; val a23: Kiosk = x; val a24: screenPinning = x; val a25: ScreenPinning = x; val a26: lockTask = x; val a27: android = x; val a28: androidx = x; val a29: activity = x; val a30: admin = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("startLockTask", "null", "stopLockTask", "null", "isInLockTaskMode", "null", "setLockTaskPackages", "null", "getLockTaskPackages", "null", "isLockTaskPermitted", "null", "setLockTaskFeatures", "null", "getLockTaskFeatures", "null", "LOCK_TASK_MODE_NONE", "null", "LOCK_TASK_MODE_LOCKED", "null", "LOCK_TASK_MODE_PINNED", "null", "LOCK_TASK_FEATURE_NONE", "null", "LOCK_TASK_FEATURE_SYSTEM_INFO", "null", "LOCK_TASK_FEATURE_NOTIFICATIONS", "null", "LOCK_TASK_FEATURE_HOME", "null", "LOCK_TASK_FEATURE_OVERVIEW", "null", "LOCK_TASK_FEATURE_GLOBAL_ACTIONS", "null", "LOCK_TASK_FEATURE_KEYGUARD", "null", "LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK", "null", "LOCK_TASK_FEATURE_IN_CALL", "null", "DevicePolicyManager", "null", "ActivityManager", "null", "DeviceAdminReceiver", "null", "ActivityOptions", "null", "ActivityInfo", "null", "UserManager", "null", "DISALLOW_ADD_USER", "null", "clearUserRestriction", "null", "FLAG_KEEP_SCREEN_ON", "null", "setKeyguardDisabled", "null", "setStatusBarDisabled", "null", "onLockTaskModeEntering", "null", "onLockTaskModeExiting", "null", "ACTION_LOCK_TASK_ENTERING", "null", "ACTION_LOCK_TASK_EXITING", "null", "EXTRA_LOCK_TASK_PACKAGE", "null", "getLockTaskModeState", "null", "lockTaskModeState", "null", "setLockTaskEnabled", "null", "getLockTaskMode", "null", "lockTaskMode", "null", "lockTaskLaunchMode", "null", "LOCK_TASK_LAUNCH_MODE_DEFAULT", "null", "LOCK_TASK_LAUNCH_MODE_NEVER", "null", "LOCK_TASK_LAUNCH_MODE_ALWAYS", "null", "LOCK_TASK_LAUNCH_MODE_IF_WHITELISTED", "null", "LOCK_TASK_LAUNCH_MODE_IF_ALLOWLISTED", "null", "if_whitelisted", "null", "DISALLOW_CREATE_WINDOWS", "null", "DISALLOW_FACTORY_RESET", "null", "DISALLOW_SAFE_BOOT", "null", "DISALLOW_MOUNT_PHYSICAL_MEDIA", "null", "DISALLOW_ADJUST_VOLUME", "null", "DISALLOW_SYSTEM_ERROR_DIALOGS", "null", "addUserRestriction", "null", "addPersistentPreferredActivity", "null", "clearPackagePersistentPreferredActivities", "null", "DevicePolicyIdentifiers", "null", "LOCK_TASK_POLICY", "null", "MANAGE_DEVICE_POLICY_LOCK_TASK", "null", "null", "null", "null", "null", "unlock", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("startLockTask a0 = null; stopLockTask a1 = null; isInLockTaskMode a2 = null; setLockTaskPackages a3 = null; getLockTaskPackages a4 = null; isLockTaskPermitted a5 = null; setLockTaskFeatures a6 = null; getLockTaskFeatures a7 = null; LOCK_TASK_MODE_NONE a8 = null; LOCK_TASK_MODE_LOCKED a9 = null; LOCK_TASK_MODE_PINNED a10 = null; LOCK_TASK_FEATURE_NONE a11 = null; LOCK_TASK_FEATURE_SYSTEM_INFO a12 = null; LOCK_TASK_FEATURE_NOTIFICATIONS a13 = null; LOCK_TASK_FEATURE_HOME a14 = null; LOCK_TASK_FEATURE_OVERVIEW a15 = null; LOCK_TASK_FEATURE_GLOBAL_ACTIONS a16 = null; LOCK_TASK_FEATURE_KEYGUARD a17 = null; LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK a18 = null; LOCK_TASK_FEATURE_IN_CALL a19 = null; DevicePolicyManager a20 = null; ActivityManager a21 = null; DeviceAdminReceiver a22 = null; ActivityOptions a23 = null; ActivityInfo a24 = null; UserManager a25 = null; DISALLOW_ADD_USER a26 = null; clearUserRestriction a27 = null; FLAG_KEEP_SCREEN_ON a28 = null; setKeyguardDisabled a29 = null; setStatusBarDisabled a30 = null; onLockTaskModeEntering a31 = null; onLockTaskModeExiting a32 = null; ACTION_LOCK_TASK_ENTERING a33 = null; ACTION_LOCK_TASK_EXITING a34 = null; EXTRA_LOCK_TASK_PACKAGE a35 = null; getLockTaskModeState a36 = null; lockTaskModeState a37 = null; setLockTaskEnabled a38 = null; getLockTaskMode a39 = null; lockTaskMode a40 = null; lockTaskLaunchMode a41 = null; LOCK_TASK_LAUNCH_MODE_DEFAULT a42 = null; LOCK_TASK_LAUNCH_MODE_NEVER a43 = null; LOCK_TASK_LAUNCH_MODE_ALWAYS a44 = null; LOCK_TASK_LAUNCH_MODE_IF_WHITELISTED a45 = null; LOCK_TASK_LAUNCH_MODE_IF_ALLOWLISTED a46 = null; if_whitelisted a47 = null; DISALLOW_CREATE_WINDOWS a48 = null; DISALLOW_FACTORY_RESET a49 = null; DISALLOW_SAFE_BOOT a50 = null; DISALLOW_MOUNT_PHYSICAL_MEDIA a51 = null; DISALLOW_ADJUST_VOLUME a52 = null; DISALLOW_SYSTEM_ERROR_DIALOGS a53 = null; addUserRestriction a54 = null; addPersistentPreferredActivity a55 = null; clearPackagePersistentPreferredActivities a56 = null; DevicePolicyIdentifiers a57 = null; LOCK_TASK_POLICY a58 = null; MANAGE_DEVICE_POLICY_LOCK_TASK a59 = null; pin a60 = null; pinned a61 = null; lock a62 = null; locked a63 = null; unlock a64 = null; kiosk a65 = null; Kiosk a66 = null; screenPinning a67 = null; ScreenPinning a68 = null; lockTask a69 = null; android a70 = null; androidx a71 = null; activity a72 = null; admin a73 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("startLockTask a0 = null; stopLockTask a1 = null; isInLockTaskMode a2 = null; setLockTaskPackages a3 = null; getLockTaskPackages a4 = null; isLockTaskPermitted a5 = null; setLockTaskFeatures a6 = null; getLockTaskFeatures a7 = null; LOCK_TASK_MODE_NONE a8 = null; LOCK_TASK_MODE_LOCKED a9 = null; LOCK_TASK_MODE_PINNED a10 = null; LOCK_TASK_FEATURE_NONE a11 = null; LOCK_TASK_FEATURE_SYSTEM_INFO a12 = null; LOCK_TASK_FEATURE_NOTIFICATIONS a13 = null; LOCK_TASK_FEATURE_HOME a14 = null; LOCK_TASK_FEATURE_OVERVIEW a15 = null; LOCK_TASK_FEATURE_GLOBAL_ACTIONS a16 = null; LOCK_TASK_FEATURE_KEYGUARD a17 = null; LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK a18 = null; LOCK_TASK_FEATURE_IN_CALL a19 = null; DevicePolicyManager a20 = null; ActivityManager a21 = null; DeviceAdminReceiver a22 = null; ActivityOptions a23 = null; ActivityInfo a24 = null; UserManager a25 = null; DISALLOW_ADD_USER a26 = null; clearUserRestriction a27 = null; FLAG_KEEP_SCREEN_ON a28 = null; setKeyguardDisabled a29 = null; setStatusBarDisabled a30 = null; onLockTaskModeEntering a31 = null; onLockTaskModeExiting a32 = null; ACTION_LOCK_TASK_ENTERING a33 = null; ACTION_LOCK_TASK_EXITING a34 = null; EXTRA_LOCK_TASK_PACKAGE a35 = null; getLockTaskModeState a36 = null; lockTaskModeState a37 = null; setLockTaskEnabled a38 = null; getLockTaskMode a39 = null; lockTaskMode a40 = null; lockTaskLaunchMode a41 = null; LOCK_TASK_LAUNCH_MODE_DEFAULT a42 = null; LOCK_TASK_LAUNCH_MODE_NEVER a43 = null; LOCK_TASK_LAUNCH_MODE_ALWAYS a44 = null; LOCK_TASK_LAUNCH_MODE_IF_WHITELISTED a45 = null; LOCK_TASK_LAUNCH_MODE_IF_ALLOWLISTED a46 = null; if_whitelisted a47 = null; DISALLOW_CREATE_WINDOWS a48 = null; DISALLOW_FACTORY_RESET a49 = null; DISALLOW_SAFE_BOOT a50 = null; DISALLOW_MOUNT_PHYSICAL_MEDIA a51 = null; DISALLOW_ADJUST_VOLUME a52 = null; DISALLOW_SYSTEM_ERROR_DIALOGS a53 = null; addUserRestriction a54 = null; addPersistentPreferredActivity a55 = null; clearPackagePersistentPreferredActivities a56 = null; DevicePolicyIdentifiers a57 = null; LOCK_TASK_POLICY a58 = null; MANAGE_DEVICE_POLICY_LOCK_TASK a59 = null; pin a60 = null; pinned a61 = null; lock a62 = null; locked a63 = null; unlock a64 = null; kiosk a65 = null; Kiosk a66 = null; screenPinning a67 = null; ScreenPinning a68 = null; lockTask a69 = null; android a70 = null; androidx a71 = null; activity a72 = null; admin a73 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "unlock", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("LockTaskFeature a0 = null; LockTaskMode a1 = null; isLockTaskEnabled a2 = null; if_allowlisted a3 = null; lock_to_app_enabled a4 = null; LOCK_TO_APP_ENABLED a5 = null; KioskCustomization a6 = null; kioskCustomization a7 = null; STAY_ON_WHILE_PLUGGED_IN a8 = null; ACTION_MAIN a9 = null; CATEGORY_HOME a10 = null; CATEGORY_DEFAULT a11 = null; setHomeActivity a12 = null; KioskModeActivity a13 = null; GuidedAccess a14 = null; isGuidedAccessEnabled a15 = null; AssignedAccess a16 = null; pin a17 = null; pinned a18 = null; lock a19 = null; locked a20 = null; unlock a21 = null; kiosk a22 = null; Kiosk a23 = null; screenPinning a24 = null; ScreenPinning a25 = null; lockTask a26 = null; android a27 = null; androidx a28 = null; activity a29 = null; admin a30 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("LockTaskFeature a0 = null; LockTaskMode a1 = null; isLockTaskEnabled a2 = null; if_allowlisted a3 = null; lock_to_app_enabled a4 = null; LOCK_TO_APP_ENABLED a5 = null; KioskCustomization a6 = null; kioskCustomization a7 = null; STAY_ON_WHILE_PLUGGED_IN a8 = null; ACTION_MAIN a9 = null; CATEGORY_HOME a10 = null; CATEGORY_DEFAULT a11 = null; setHomeActivity a12 = null; KioskModeActivity a13 = null; GuidedAccess a14 = null; isGuidedAccessEnabled a15 = null; AssignedAccess a16 = null; pin a17 = null; pinned a18 = null; lock a19 = null; locked a20 = null; unlock a21 = null; kiosk a22 = null; Kiosk a23 = null; screenPinning a24 = null; ScreenPinning a25 = null; lockTask a26 = null; android a27 = null; androidx a28 = null; activity a29 = null; admin a30 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "startLockTask", "null", "val", "stopLockTask", "null", "val", "isInLockTaskMode", "null", "val", "setLockTaskPackages", "null", "val", "getLockTaskPackages", "null", "val", "isLockTaskPermitted", "null", "val", "setLockTaskFeatures", "null", "val", "getLockTaskFeatures", "null", "val", "LOCK_TASK_MODE_NONE", "null", "val", "LOCK_TASK_MODE_LOCKED", "null", "val", "LOCK_TASK_MODE_PINNED", "null", "val", "LOCK_TASK_FEATURE_NONE", "null", "val", "LOCK_TASK_FEATURE_SYSTEM_INFO", "null", "val", "LOCK_TASK_FEATURE_NOTIFICATIONS", "null", "val", "LOCK_TASK_FEATURE_HOME", "null", "val", "LOCK_TASK_FEATURE_OVERVIEW", "null", "val", "LOCK_TASK_FEATURE_GLOBAL_ACTIONS", "null", "val", "LOCK_TASK_FEATURE_KEYGUARD", "null", "val", "LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK", "null", "val", "LOCK_TASK_FEATURE_IN_CALL", "null", "val", "DevicePolicyManager", "null", "val", "ActivityManager", "null", "val", "DeviceAdminReceiver", "null", "val", "ActivityOptions", "null", "val", "ActivityInfo", "null", "val", "UserManager", "null", "val", "DISALLOW_ADD_USER", "null", "val", "clearUserRestriction", "null", "val", "FLAG_KEEP_SCREEN_ON", "null", "val", "setKeyguardDisabled", "null", "val", "setStatusBarDisabled", "null", "val", "onLockTaskModeEntering", "null", "val", "onLockTaskModeExiting", "null", "val", "ACTION_LOCK_TASK_ENTERING", "null", "val", "ACTION_LOCK_TASK_EXITING", "null", "val", "EXTRA_LOCK_TASK_PACKAGE", "null", "val", "getLockTaskModeState", "null", "val", "lockTaskModeState", "null", "val", "setLockTaskEnabled", "null", "val", "getLockTaskMode", "null", "val", "lockTaskMode", "null", "val", "lockTaskLaunchMode", "null", "val", "LOCK_TASK_LAUNCH_MODE_DEFAULT", "null", "val", "LOCK_TASK_LAUNCH_MODE_NEVER", "null", "val", "LOCK_TASK_LAUNCH_MODE_ALWAYS", "null", "val", "LOCK_TASK_LAUNCH_MODE_IF_WHITELISTED", "null", "val", "LOCK_TASK_LAUNCH_MODE_IF_ALLOWLISTED", "null", "val", "if_whitelisted", "null", "val", "DISALLOW_CREATE_WINDOWS", "null", "val", "DISALLOW_FACTORY_RESET", "null", "val", "DISALLOW_SAFE_BOOT", "null", "val", "DISALLOW_MOUNT_PHYSICAL_MEDIA", "null", "val", "DISALLOW_ADJUST_VOLUME", "null", "val", "DISALLOW_SYSTEM_ERROR_DIALOGS", "null", "val", "addUserRestriction", "null", "val", "addPersistentPreferredActivity", "null", "val", "clearPackagePersistentPreferredActivities", "null", "val", "DevicePolicyIdentifiers", "null", "val", "LOCK_TASK_POLICY", "null", "val", "MANAGE_DEVICE_POLICY_LOCK_TASK", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "unlock", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: startLockTask = null; val a1: stopLockTask = null; val a2: isInLockTaskMode = null; val a3: setLockTaskPackages = null; val a4: getLockTaskPackages = null; val a5: isLockTaskPermitted = null; val a6: setLockTaskFeatures = null; val a7: getLockTaskFeatures = null; val a8: LOCK_TASK_MODE_NONE = null; val a9: LOCK_TASK_MODE_LOCKED = null; val a10: LOCK_TASK_MODE_PINNED = null; val a11: LOCK_TASK_FEATURE_NONE = null; val a12: LOCK_TASK_FEATURE_SYSTEM_INFO = null; val a13: LOCK_TASK_FEATURE_NOTIFICATIONS = null; val a14: LOCK_TASK_FEATURE_HOME = null; val a15: LOCK_TASK_FEATURE_OVERVIEW = null; val a16: LOCK_TASK_FEATURE_GLOBAL_ACTIONS = null; val a17: LOCK_TASK_FEATURE_KEYGUARD = null; val a18: LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK = null; val a19: LOCK_TASK_FEATURE_IN_CALL = null; val a20: DevicePolicyManager = null; val a21: ActivityManager = null; val a22: DeviceAdminReceiver = null; val a23: ActivityOptions = null; val a24: ActivityInfo = null; val a25: UserManager = null; val a26: DISALLOW_ADD_USER = null; val a27: clearUserRestriction = null; val a28: FLAG_KEEP_SCREEN_ON = null; val a29: setKeyguardDisabled = null; val a30: setStatusBarDisabled = null; val a31: onLockTaskModeEntering = null; val a32: onLockTaskModeExiting = null; val a33: ACTION_LOCK_TASK_ENTERING = null; val a34: ACTION_LOCK_TASK_EXITING = null; val a35: EXTRA_LOCK_TASK_PACKAGE = null; val a36: getLockTaskModeState = null; val a37: lockTaskModeState = null; val a38: setLockTaskEnabled = null; val a39: getLockTaskMode = null; val a40: lockTaskMode = null; val a41: lockTaskLaunchMode = null; val a42: LOCK_TASK_LAUNCH_MODE_DEFAULT = null; val a43: LOCK_TASK_LAUNCH_MODE_NEVER = null; val a44: LOCK_TASK_LAUNCH_MODE_ALWAYS = null; val a45: LOCK_TASK_LAUNCH_MODE_IF_WHITELISTED = null; val a46: LOCK_TASK_LAUNCH_MODE_IF_ALLOWLISTED = null; val a47: if_whitelisted = null; val a48: DISALLOW_CREATE_WINDOWS = null; val a49: DISALLOW_FACTORY_RESET = null; val a50: DISALLOW_SAFE_BOOT = null; val a51: DISALLOW_MOUNT_PHYSICAL_MEDIA = null; val a52: DISALLOW_ADJUST_VOLUME = null; val a53: DISALLOW_SYSTEM_ERROR_DIALOGS = null; val a54: addUserRestriction = null; val a55: addPersistentPreferredActivity = null; val a56: clearPackagePersistentPreferredActivities = null; val a57: DevicePolicyIdentifiers = null; val a58: LOCK_TASK_POLICY = null; val a59: MANAGE_DEVICE_POLICY_LOCK_TASK = null; val a60: pin = null; val a61: pinned = null; val a62: lock = null; val a63: locked = null; val a64: unlock = null; val a65: kiosk = null; val a66: Kiosk = null; val a67: screenPinning = null; val a68: ScreenPinning = null; val a69: lockTask = null; val a70: android = null; val a71: androidx = null; val a72: activity = null; val a73: admin = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: startLockTask = null; val a1: stopLockTask = null; val a2: isInLockTaskMode = null; val a3: setLockTaskPackages = null; val a4: getLockTaskPackages = null; val a5: isLockTaskPermitted = null; val a6: setLockTaskFeatures = null; val a7: getLockTaskFeatures = null; val a8: LOCK_TASK_MODE_NONE = null; val a9: LOCK_TASK_MODE_LOCKED = null; val a10: LOCK_TASK_MODE_PINNED = null; val a11: LOCK_TASK_FEATURE_NONE = null; val a12: LOCK_TASK_FEATURE_SYSTEM_INFO = null; val a13: LOCK_TASK_FEATURE_NOTIFICATIONS = null; val a14: LOCK_TASK_FEATURE_HOME = null; val a15: LOCK_TASK_FEATURE_OVERVIEW = null; val a16: LOCK_TASK_FEATURE_GLOBAL_ACTIONS = null; val a17: LOCK_TASK_FEATURE_KEYGUARD = null; val a18: LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK = null; val a19: LOCK_TASK_FEATURE_IN_CALL = null; val a20: DevicePolicyManager = null; val a21: ActivityManager = null; val a22: DeviceAdminReceiver = null; val a23: ActivityOptions = null; val a24: ActivityInfo = null; val a25: UserManager = null; val a26: DISALLOW_ADD_USER = null; val a27: clearUserRestriction = null; val a28: FLAG_KEEP_SCREEN_ON = null; val a29: setKeyguardDisabled = null; val a30: setStatusBarDisabled = null; val a31: onLockTaskModeEntering = null; val a32: onLockTaskModeExiting = null; val a33: ACTION_LOCK_TASK_ENTERING = null; val a34: ACTION_LOCK_TASK_EXITING = null; val a35: EXTRA_LOCK_TASK_PACKAGE = null; val a36: getLockTaskModeState = null; val a37: lockTaskModeState = null; val a38: setLockTaskEnabled = null; val a39: getLockTaskMode = null; val a40: lockTaskMode = null; val a41: lockTaskLaunchMode = null; val a42: LOCK_TASK_LAUNCH_MODE_DEFAULT = null; val a43: LOCK_TASK_LAUNCH_MODE_NEVER = null; val a44: LOCK_TASK_LAUNCH_MODE_ALWAYS = null; val a45: LOCK_TASK_LAUNCH_MODE_IF_WHITELISTED = null; val a46: LOCK_TASK_LAUNCH_MODE_IF_ALLOWLISTED = null; val a47: if_whitelisted = null; val a48: DISALLOW_CREATE_WINDOWS = null; val a49: DISALLOW_FACTORY_RESET = null; val a50: DISALLOW_SAFE_BOOT = null; val a51: DISALLOW_MOUNT_PHYSICAL_MEDIA = null; val a52: DISALLOW_ADJUST_VOLUME = null; val a53: DISALLOW_SYSTEM_ERROR_DIALOGS = null; val a54: addUserRestriction = null; val a55: addPersistentPreferredActivity = null; val a56: clearPackagePersistentPreferredActivities = null; val a57: DevicePolicyIdentifiers = null; val a58: LOCK_TASK_POLICY = null; val a59: MANAGE_DEVICE_POLICY_LOCK_TASK = null; val a60: pin = null; val a61: pinned = null; val a62: lock = null; val a63: locked = null; val a64: unlock = null; val a65: kiosk = null; val a66: Kiosk = null; val a67: screenPinning = null; val a68: ScreenPinning = null; val a69: lockTask = null; val a70: android = null; val a71: androidx = null; val a72: activity = null; val a73: admin = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "unlock", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: LockTaskFeature = null; val a1: LockTaskMode = null; val a2: isLockTaskEnabled = null; val a3: if_allowlisted = null; val a4: lock_to_app_enabled = null; val a5: LOCK_TO_APP_ENABLED = null; val a6: KioskCustomization = null; val a7: kioskCustomization = null; val a8: STAY_ON_WHILE_PLUGGED_IN = null; val a9: ACTION_MAIN = null; val a10: CATEGORY_HOME = null; val a11: CATEGORY_DEFAULT = null; val a12: setHomeActivity = null; val a13: KioskModeActivity = null; val a14: GuidedAccess = null; val a15: isGuidedAccessEnabled = null; val a16: AssignedAccess = null; val a17: pin = null; val a18: pinned = null; val a19: lock = null; val a20: locked = null; val a21: unlock = null; val a22: kiosk = null; val a23: Kiosk = null; val a24: screenPinning = null; val a25: ScreenPinning = null; val a26: lockTask = null; val a27: android = null; val a28: androidx = null; val a29: activity = null; val a30: admin = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: LockTaskFeature = null; val a1: LockTaskMode = null; val a2: isLockTaskEnabled = null; val a3: if_allowlisted = null; val a4: lock_to_app_enabled = null; val a5: LOCK_TO_APP_ENABLED = null; val a6: KioskCustomization = null; val a7: kioskCustomization = null; val a8: STAY_ON_WHILE_PLUGGED_IN = null; val a9: ACTION_MAIN = null; val a10: CATEGORY_HOME = null; val a11: CATEGORY_DEFAULT = null; val a12: setHomeActivity = null; val a13: KioskModeActivity = null; val a14: GuidedAccess = null; val a15: isGuidedAccessEnabled = null; val a16: AssignedAccess = null; val a17: pin = null; val a18: pinned = null; val a19: lock = null; val a20: locked = null; val a21: unlock = null; val a22: kiosk = null; val a23: Kiosk = null; val a24: screenPinning = null; val a25: ScreenPinning = null; val a26: lockTask = null; val a27: android = null; val a28: androidx = null; val a29: activity = null; val a30: admin = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun locktask401JsSwiftGroovyObjc() {
        // v0.1.401 locktask audit: JS window dyes as before and startLockTask stays plain, Swift startLockTask stays plain, Groovy getLockTaskModeState dyes, ObjC startLockTask stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = startLockTask; const a1 = onLockTaskModeEntering; const a2 = LOCK_TASK_MODE_PINNED; const a3 = pin; const a4 = lock; const a5 = kiosk; const a6 = window; const a7 = navigator; const a8 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = startLockTask; const a1 = onLockTaskModeEntering; const a2 = LOCK_TASK_MODE_PINNED; const a3 = pin; const a4 = lock; const a5 = kiosk; const a6 = window; const a7 = navigator; const a8 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = startLockTask; const a1 = onLockTaskModeEntering; const a2 = LOCK_TASK_MODE_PINNED; const a3 = pin; const a4 = lock; const a5 = kiosk; const a6 = window; const a7 = navigator; const a8 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = startLockTask; const a1 = onLockTaskModeEntering; const a2 = LOCK_TASK_MODE_PINNED; const a3 = pin; const a4 = lock; const a5 = kiosk; const a6 = window; const a7 = navigator; const a8 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: startLockTask = x; let a1: onLockTaskModeEntering = x; let a2: LOCK_TASK_MODE_PINNED = x; let a3: pin = x; let a4: lock = x; let a5: kiosk = x; let a6: window = x; let a7: navigator = x; let a8: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: startLockTask = x; let a1: onLockTaskModeEntering = x; let a2: LOCK_TASK_MODE_PINNED = x; let a3: pin = x; let a4: lock = x; let a5: kiosk = x; let a6: window = x; let a7: navigator = x; let a8: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: startLockTask = x; let a1: onLockTaskModeEntering = x; let a2: LOCK_TASK_MODE_PINNED = x; let a3: pin = x; let a4: lock = x; let a5: kiosk = x; let a6: window = x; let a7: navigator = x; let a8: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: startLockTask = x; let a1: onLockTaskModeEntering = x; let a2: LOCK_TASK_MODE_PINNED = x; let a3: pin = x; let a4: lock = x; let a5: kiosk = x; let a6: window = x; let a7: navigator = x; let a8: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: startLockTask = x; var a1: onLockTaskModeEntering = x; var a2: isGuidedAccessEnabled = x; var a3: UIAccessibilityRequestGuidedAccessSession = x; var a4: PHPickerViewController = x; var a5: pin = x; var a6: kiosk = x; var a7: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: startLockTask = x; var a1: onLockTaskModeEntering = x; var a2: isGuidedAccessEnabled = x; var a3: UIAccessibilityRequestGuidedAccessSession = x; var a4: PHPickerViewController = x; var a5: pin = x; var a6: kiosk = x; var a7: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: startLockTask = x; var a1: onLockTaskModeEntering = x; var a2: isGuidedAccessEnabled = x; var a3: UIAccessibilityRequestGuidedAccessSession = x; var a4: PHPickerViewController = x; var a5: pin = x; var a6: kiosk = x; var a7: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: startLockTask = x; var a1: onLockTaskModeEntering = x; var a2: isGuidedAccessEnabled = x; var a3: UIAccessibilityRequestGuidedAccessSession = x; var a4: PHPickerViewController = x; var a5: pin = x; var a6: kiosk = x; var a7: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("startLockTask", "null", "stopLockTask", "null", "isInLockTaskMode", "null", "setLockTaskPackages", "null", "getLockTaskPackages", "null", "isLockTaskPermitted", "null", "setLockTaskFeatures", "null", "getLockTaskFeatures", "null", "LOCK_TASK_MODE_NONE", "null", "LOCK_TASK_MODE_LOCKED", "null", "LOCK_TASK_MODE_PINNED", "null", "LOCK_TASK_FEATURE_NONE", "null", "LOCK_TASK_FEATURE_SYSTEM_INFO", "null", "LOCK_TASK_FEATURE_NOTIFICATIONS", "null", "LOCK_TASK_FEATURE_HOME", "null", "LOCK_TASK_FEATURE_OVERVIEW", "null", "LOCK_TASK_FEATURE_GLOBAL_ACTIONS", "null", "LOCK_TASK_FEATURE_KEYGUARD", "null", "LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK", "null", "LOCK_TASK_FEATURE_IN_CALL", "null", "DevicePolicyManager", "null", "ActivityManager", "null", "DeviceAdminReceiver", "null", "ActivityOptions", "null", "ActivityInfo", "null", "UserManager", "null", "DISALLOW_ADD_USER", "null", "clearUserRestriction", "null", "FLAG_KEEP_SCREEN_ON", "null", "setKeyguardDisabled", "null", "setStatusBarDisabled", "null", "onLockTaskModeEntering", "null", "onLockTaskModeExiting", "null", "ACTION_LOCK_TASK_ENTERING", "null", "ACTION_LOCK_TASK_EXITING", "null", "EXTRA_LOCK_TASK_PACKAGE", "null", "getLockTaskModeState", "null", "lockTaskModeState", "null", "setLockTaskEnabled", "null", "getLockTaskMode", "null", "lockTaskMode", "null", "lockTaskLaunchMode", "null", "LOCK_TASK_LAUNCH_MODE_DEFAULT", "null", "LOCK_TASK_LAUNCH_MODE_NEVER", "null", "LOCK_TASK_LAUNCH_MODE_ALWAYS", "null", "LOCK_TASK_LAUNCH_MODE_IF_WHITELISTED", "null", "LOCK_TASK_LAUNCH_MODE_IF_ALLOWLISTED", "null", "if_whitelisted", "null", "DISALLOW_CREATE_WINDOWS", "null", "DISALLOW_FACTORY_RESET", "null", "DISALLOW_SAFE_BOOT", "null", "DISALLOW_MOUNT_PHYSICAL_MEDIA", "null", "DISALLOW_ADJUST_VOLUME", "null", "DISALLOW_SYSTEM_ERROR_DIALOGS", "null", "addUserRestriction", "null", "addPersistentPreferredActivity", "null", "clearPackagePersistentPreferredActivities", "null", "DevicePolicyIdentifiers", "null", "LOCK_TASK_POLICY", "null", "MANAGE_DEVICE_POLICY_LOCK_TASK", "null", "null", "null", "null", "null", "unlock", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("startLockTask a0 = null; stopLockTask a1 = null; isInLockTaskMode a2 = null; setLockTaskPackages a3 = null; getLockTaskPackages a4 = null; isLockTaskPermitted a5 = null; setLockTaskFeatures a6 = null; getLockTaskFeatures a7 = null; LOCK_TASK_MODE_NONE a8 = null; LOCK_TASK_MODE_LOCKED a9 = null; LOCK_TASK_MODE_PINNED a10 = null; LOCK_TASK_FEATURE_NONE a11 = null; LOCK_TASK_FEATURE_SYSTEM_INFO a12 = null; LOCK_TASK_FEATURE_NOTIFICATIONS a13 = null; LOCK_TASK_FEATURE_HOME a14 = null; LOCK_TASK_FEATURE_OVERVIEW a15 = null; LOCK_TASK_FEATURE_GLOBAL_ACTIONS a16 = null; LOCK_TASK_FEATURE_KEYGUARD a17 = null; LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK a18 = null; LOCK_TASK_FEATURE_IN_CALL a19 = null; DevicePolicyManager a20 = null; ActivityManager a21 = null; DeviceAdminReceiver a22 = null; ActivityOptions a23 = null; ActivityInfo a24 = null; UserManager a25 = null; DISALLOW_ADD_USER a26 = null; clearUserRestriction a27 = null; FLAG_KEEP_SCREEN_ON a28 = null; setKeyguardDisabled a29 = null; setStatusBarDisabled a30 = null; onLockTaskModeEntering a31 = null; onLockTaskModeExiting a32 = null; ACTION_LOCK_TASK_ENTERING a33 = null; ACTION_LOCK_TASK_EXITING a34 = null; EXTRA_LOCK_TASK_PACKAGE a35 = null; getLockTaskModeState a36 = null; lockTaskModeState a37 = null; setLockTaskEnabled a38 = null; getLockTaskMode a39 = null; lockTaskMode a40 = null; lockTaskLaunchMode a41 = null; LOCK_TASK_LAUNCH_MODE_DEFAULT a42 = null; LOCK_TASK_LAUNCH_MODE_NEVER a43 = null; LOCK_TASK_LAUNCH_MODE_ALWAYS a44 = null; LOCK_TASK_LAUNCH_MODE_IF_WHITELISTED a45 = null; LOCK_TASK_LAUNCH_MODE_IF_ALLOWLISTED a46 = null; if_whitelisted a47 = null; DISALLOW_CREATE_WINDOWS a48 = null; DISALLOW_FACTORY_RESET a49 = null; DISALLOW_SAFE_BOOT a50 = null; DISALLOW_MOUNT_PHYSICAL_MEDIA a51 = null; DISALLOW_ADJUST_VOLUME a52 = null; DISALLOW_SYSTEM_ERROR_DIALOGS a53 = null; addUserRestriction a54 = null; addPersistentPreferredActivity a55 = null; clearPackagePersistentPreferredActivities a56 = null; DevicePolicyIdentifiers a57 = null; LOCK_TASK_POLICY a58 = null; MANAGE_DEVICE_POLICY_LOCK_TASK a59 = null; pin a60 = null; pinned a61 = null; lock a62 = null; locked a63 = null; unlock a64 = null; kiosk a65 = null; Kiosk a66 = null; screenPinning a67 = null; ScreenPinning a68 = null; lockTask a69 = null; android a70 = null; androidx a71 = null; activity a72 = null; admin a73 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("startLockTask a0 = null; stopLockTask a1 = null; isInLockTaskMode a2 = null; setLockTaskPackages a3 = null; getLockTaskPackages a4 = null; isLockTaskPermitted a5 = null; setLockTaskFeatures a6 = null; getLockTaskFeatures a7 = null; LOCK_TASK_MODE_NONE a8 = null; LOCK_TASK_MODE_LOCKED a9 = null; LOCK_TASK_MODE_PINNED a10 = null; LOCK_TASK_FEATURE_NONE a11 = null; LOCK_TASK_FEATURE_SYSTEM_INFO a12 = null; LOCK_TASK_FEATURE_NOTIFICATIONS a13 = null; LOCK_TASK_FEATURE_HOME a14 = null; LOCK_TASK_FEATURE_OVERVIEW a15 = null; LOCK_TASK_FEATURE_GLOBAL_ACTIONS a16 = null; LOCK_TASK_FEATURE_KEYGUARD a17 = null; LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK a18 = null; LOCK_TASK_FEATURE_IN_CALL a19 = null; DevicePolicyManager a20 = null; ActivityManager a21 = null; DeviceAdminReceiver a22 = null; ActivityOptions a23 = null; ActivityInfo a24 = null; UserManager a25 = null; DISALLOW_ADD_USER a26 = null; clearUserRestriction a27 = null; FLAG_KEEP_SCREEN_ON a28 = null; setKeyguardDisabled a29 = null; setStatusBarDisabled a30 = null; onLockTaskModeEntering a31 = null; onLockTaskModeExiting a32 = null; ACTION_LOCK_TASK_ENTERING a33 = null; ACTION_LOCK_TASK_EXITING a34 = null; EXTRA_LOCK_TASK_PACKAGE a35 = null; getLockTaskModeState a36 = null; lockTaskModeState a37 = null; setLockTaskEnabled a38 = null; getLockTaskMode a39 = null; lockTaskMode a40 = null; lockTaskLaunchMode a41 = null; LOCK_TASK_LAUNCH_MODE_DEFAULT a42 = null; LOCK_TASK_LAUNCH_MODE_NEVER a43 = null; LOCK_TASK_LAUNCH_MODE_ALWAYS a44 = null; LOCK_TASK_LAUNCH_MODE_IF_WHITELISTED a45 = null; LOCK_TASK_LAUNCH_MODE_IF_ALLOWLISTED a46 = null; if_whitelisted a47 = null; DISALLOW_CREATE_WINDOWS a48 = null; DISALLOW_FACTORY_RESET a49 = null; DISALLOW_SAFE_BOOT a50 = null; DISALLOW_MOUNT_PHYSICAL_MEDIA a51 = null; DISALLOW_ADJUST_VOLUME a52 = null; DISALLOW_SYSTEM_ERROR_DIALOGS a53 = null; addUserRestriction a54 = null; addPersistentPreferredActivity a55 = null; clearPackagePersistentPreferredActivities a56 = null; DevicePolicyIdentifiers a57 = null; LOCK_TASK_POLICY a58 = null; MANAGE_DEVICE_POLICY_LOCK_TASK a59 = null; pin a60 = null; pinned a61 = null; lock a62 = null; locked a63 = null; unlock a64 = null; kiosk a65 = null; Kiosk a66 = null; screenPinning a67 = null; ScreenPinning a68 = null; lockTask a69 = null; android a70 = null; androidx a71 = null; activity a72 = null; admin a73 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "unlock", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("LockTaskFeature a0 = null; LockTaskMode a1 = null; isLockTaskEnabled a2 = null; if_allowlisted a3 = null; lock_to_app_enabled a4 = null; LOCK_TO_APP_ENABLED a5 = null; KioskCustomization a6 = null; kioskCustomization a7 = null; STAY_ON_WHILE_PLUGGED_IN a8 = null; ACTION_MAIN a9 = null; CATEGORY_HOME a10 = null; CATEGORY_DEFAULT a11 = null; setHomeActivity a12 = null; KioskModeActivity a13 = null; GuidedAccess a14 = null; isGuidedAccessEnabled a15 = null; AssignedAccess a16 = null; pin a17 = null; pinned a18 = null; lock a19 = null; locked a20 = null; unlock a21 = null; kiosk a22 = null; Kiosk a23 = null; screenPinning a24 = null; ScreenPinning a25 = null; lockTask a26 = null; android a27 = null; androidx a28 = null; activity a29 = null; admin a30 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("LockTaskFeature a0 = null; LockTaskMode a1 = null; isLockTaskEnabled a2 = null; if_allowlisted a3 = null; lock_to_app_enabled a4 = null; LOCK_TO_APP_ENABLED a5 = null; KioskCustomization a6 = null; kioskCustomization a7 = null; STAY_ON_WHILE_PLUGGED_IN a8 = null; ACTION_MAIN a9 = null; CATEGORY_HOME a10 = null; CATEGORY_DEFAULT a11 = null; setHomeActivity a12 = null; KioskModeActivity a13 = null; GuidedAccess a14 = null; isGuidedAccessEnabled a15 = null; AssignedAccess a16 = null; pin a17 = null; pinned a18 = null; lock a19 = null; locked a20 = null; unlock a21 = null; kiosk a22 = null; Kiosk a23 = null; screenPinning a24 = null; ScreenPinning a25 = null; lockTask a26 = null; android a27 = null; androidx a28 = null; activity a29 = null; admin a30 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("startLockTask *a0 = nil; onLockTaskModeEntering *a1 = nil; isGuidedAccessEnabled *a2 = nil; UIAccessibilityRequestGuidedAccessSession *a3 = nil; PHPickerViewController *a4 = nil; pin *a5 = nil; kiosk *a6 = nil; foundation *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("startLockTask *a0 = nil; onLockTaskModeEntering *a1 = nil; isGuidedAccessEnabled *a2 = nil; UIAccessibilityRequestGuidedAccessSession *a3 = nil; PHPickerViewController *a4 = nil; pin *a5 = nil; kiosk *a6 = nil; foundation *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("startLockTask *a0 = nil; onLockTaskModeEntering *a1 = nil; isGuidedAccessEnabled *a2 = nil; UIAccessibilityRequestGuidedAccessSession *a3 = nil; PHPickerViewController *a4 = nil; pin *a5 = nil; kiosk *a6 = nil; foundation *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("startLockTask *a0 = nil; onLockTaskModeEntering *a1 = nil; isGuidedAccessEnabled *a2 = nil; UIAccessibilityRequestGuidedAccessSession *a3 = nil; PHPickerViewController *a4 = nil; pin *a5 = nil; kiosk *a6 = nil; foundation *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun locktask401DartCsHtmlPythonConfirm() {
        // v0.1.401 locktask audit: Dart ImagePicker dyes as before and startLockTask stays plain, C# FileOpenPicker dyes as before; HTML data-locktask and locktask dye as before, Python startLockTask stays plain and Tk dyes as before.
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
            keywords("var a0: startLockTask = x; var a1: onLockTaskModeEntering = x; var a2: KioskMode = x; var a3: ImagePicker = x; var a4: pin = x; var a5: kiosk = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: startLockTask = x; var a1: onLockTaskModeEntering = x; var a2: KioskMode = x; var a3: ImagePicker = x; var a4: pin = x; var a5: kiosk = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: startLockTask = x; var a1: onLockTaskModeEntering = x; var a2: KioskMode = x; var a3: ImagePicker = x; var a4: pin = x; var a5: kiosk = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: startLockTask = x; var a1: onLockTaskModeEntering = x; var a2: KioskMode = x; var a3: ImagePicker = x; var a4: pin = x; var a5: kiosk = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("StartLockTask a0 = null; SetLockTaskPackages a1 = null; AssignedAccess a2 = null; FileOpenPicker a3 = null; pin a4 = null; kiosk a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("StartLockTask a0 = null; SetLockTaskPackages a1 = null; AssignedAccess a2 = null; FileOpenPicker a3 = null; pin a4 = null; kiosk a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("StartLockTask a0 = null; SetLockTaskPackages a1 = null; AssignedAccess a2 = null; FileOpenPicker a3 = null; pin a4 = null; kiosk a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("StartLockTask a0 = null; SetLockTaskPackages a1 = null; AssignedAccess a2 = null; FileOpenPicker a3 = null; pin a4 = null; kiosk a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-locktask", "locktask", "</div", "<script", "</script"),
            keywords("<div data-locktask=\"pin\" locktask=\"x\"></div><script>const a = locktask;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"pin\"", "\"x\""),
            strings("<div data-locktask=\"pin\" locktask=\"x\"></div><script>const a = locktask;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-locktask", "locktask", "</div", "<script", "</script"),
            keywords("<div data-locktask=\"pin\" locktask=\"x\"></div><script>const a = locktask;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"pin\"", "\"x\""),
            strings("<div data-locktask=\"pin\" locktask=\"x\"></div><script>const a = locktask;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = startLockTask\nb = onLockTaskModeEntering\nc = pin\nd = lock\ne = kiosk\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = startLockTask\nb = onLockTaskModeEntering\nc = pin\nd = lock\ne = kiosk\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = startLockTask\nb = onLockTaskModeEntering\nc = pin\nd = lock\ne = kiosk\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = startLockTask\nb = onLockTaskModeEntering\nc = pin\nd = lock\ne = kiosk\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: LockTaskScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: LockTaskScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 401\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 401\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 401\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 401\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = LockTaskScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = LockTaskScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 401; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 401; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 401\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 401\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 401\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 401\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 401; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 401; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 401; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 401; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: LockTaskScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: LockTaskScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 401\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 401\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 401\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 401\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = LockTaskScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = LockTaskScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 401; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 401; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 401\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 401\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 401\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 401\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 401; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 401; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 401; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 401; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("LockTaskScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("LockTaskScreen true", SyntaxLanguage.PLAIN)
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
            keywords("LockTaskScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("LockTaskScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
