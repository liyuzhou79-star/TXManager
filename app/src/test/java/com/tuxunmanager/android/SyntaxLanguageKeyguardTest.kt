package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageKeyguardTest: keyguard audit tests
 * in v0.1.390 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class). */
class SyntaxLanguageKeyguardTest {

    @Test
    fun keyguard390KotlinJavaScala() {
        // v0.1.390 keyguard audit: Kotlin DeviceLockManager and isKeyguardLocked, Java DeviceLockManager, Scala DeviceLockManager, KeyguardManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "KeyguardManager", "val", "DeviceLockManager", "val", "KeyguardDismissCallback", "val", "OnKeyguardExitResult", "val", "KeyguardLock", "val", "DevicePolicyManager", "val", "TrustAgentService", "val", "KeyguardLockedStateListener", "val", "DeviceLockedStateListener", "val", "val", "val", "val", "unlock", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: KeyguardManager = x; val a1: DeviceLockManager = x; val a2: KeyguardDismissCallback = x; val a3: OnKeyguardExitResult = x; val a4: KeyguardLock = x; val a5: DevicePolicyManager = x; val a6: TrustAgentService = x; val a7: KeyguardLockedStateListener = x; val a8: DeviceLockedStateListener = x; val a9: lock = x; val a10: keyguard = x; val a11: locked = x; val a12: unlock = x; val a13: secure = x; val a14: dismiss = x; val a15: android = x; val a16: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: KeyguardManager = x; val a1: DeviceLockManager = x; val a2: KeyguardDismissCallback = x; val a3: OnKeyguardExitResult = x; val a4: KeyguardLock = x; val a5: DevicePolicyManager = x; val a6: TrustAgentService = x; val a7: KeyguardLockedStateListener = x; val a8: DeviceLockedStateListener = x; val a9: lock = x; val a10: keyguard = x; val a11: locked = x; val a12: unlock = x; val a13: secure = x; val a14: dismiss = x; val a15: android = x; val a16: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "isKeyguardLocked", "val", "isKeyguardSecure", "val", "isDeviceLocked", "val", "isDeviceSecure", "val", "createConfirmDeviceCredentialIntent", "val", "requestDismissKeyguard", "val", "exitKeyguardSecurely", "val", "inKeyguardRestrictedInputMode", "val", "onDismissSucceeded", "val", "onDismissError", "val", "onDismissCancelled", "val", "onKeyguardExitResult", "val", "setShowWhenLocked", "val", "setTurnScreenOn", "val", "startLockTask", "val", "stopLockTask", "val", "isInLockTaskMode", "val", "lockNow", "val", "setKeyguardDisabled", "val", "setKeyguardDisabledFeatures", "val", "getKeyguardDisabledFeatures", "val", "setLockTaskPackages", "val", "getLockTaskPackages", "val", "setLockTaskFeatures", "val", "getLockTaskFeatures", "val", "isLockTaskPermitted", "val", "setDeviceOwnerLockScreenInfo", "val", "getDeviceOwnerLockScreenInfo", "val", "addKeyguardLockedStateListener", "val", "removeKeyguardLockedStateListener", "val", "addDeviceLockedStateListener", "val", "removeDeviceLockedStateListener", "val", "onKeyguardLockedStateChanged", "val", "onDeviceLockedStateChanged", "val", "newKeyguardLock", "val", "disableKeyguard", "val", "reenableKeyguard", "val", "showWhenLocked", "val", "turnScreenOn", "val", "KEYGUARD_SERVICE", "val", "FLAG_SHOW_WHEN_LOCKED", "val", "FLAG_DISMISS_KEYGUARD", "val", "FLAG_TURN_SCREEN_ON", "val", "FLAG_KEEP_SCREEN_ON", "val", "FLAG_ALLOW_LOCK_WHILE_SCREEN_ON", "val", "KEYGUARD_DISABLE_FEATURES_NONE", "val", "KEYGUARD_DISABLE_SECURE_CAMERA", "val", "KEYGUARD_DISABLE_SECURE_NOTIFICATIONS", "val", "KEYGUARD_DISABLE_UNREDACTED_NOTIFICATIONS", "val", "KEYGUARD_DISABLE_TRUST_AGENTS", "val", "KEYGUARD_DISABLE_FINGERPRINT", "val", "KEYGUARD_DISABLE_REMOTE_INPUT", "val", "KEYGUARD_DISABLE_FACE", "val", "KEYGUARD_DISABLE_IRIS", "val", "KEYGUARD_DISABLE_BIOMETRICS", "val", "KEYGUARD_DISABLE_SHORTCUTS_ALL", "val", "LOCK_TASK_FEATURE_NONE", "val", "LOCK_TASK_FEATURE_SYSTEM_INFO", "val", "LOCK_TASK_FEATURE_NOTIFICATIONS", "val", "LOCK_TASK_FEATURE_HOME", "val", "LOCK_TASK_FEATURE_OVERVIEW", "val", "LOCK_TASK_FEATURE_GLOBAL_ACTIONS", "val", "LOCK_TASK_FEATURE_KEYGUARD", "val", "LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK", "val", "LOCK_TASK_FEATURE_IN_CALL", "val", "LOCK_TASK_MODE_NONE", "val", "LOCK_TASK_MODE_LOCKED", "val", "LOCK_TASK_MODE_PINNED", "val", "SUBSCRIBE_TO_KEYGUARD_LOCKED_STATE", "val", "val", "unlock", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: isKeyguardLocked = x; val a1: isKeyguardSecure = x; val a2: isDeviceLocked = x; val a3: isDeviceSecure = x; val a4: createConfirmDeviceCredentialIntent = x; val a5: requestDismissKeyguard = x; val a6: exitKeyguardSecurely = x; val a7: inKeyguardRestrictedInputMode = x; val a8: onDismissSucceeded = x; val a9: onDismissError = x; val a10: onDismissCancelled = x; val a11: onKeyguardExitResult = x; val a12: setShowWhenLocked = x; val a13: setTurnScreenOn = x; val a14: startLockTask = x; val a15: stopLockTask = x; val a16: isInLockTaskMode = x; val a17: lockNow = x; val a18: setKeyguardDisabled = x; val a19: setKeyguardDisabledFeatures = x; val a20: getKeyguardDisabledFeatures = x; val a21: setLockTaskPackages = x; val a22: getLockTaskPackages = x; val a23: setLockTaskFeatures = x; val a24: getLockTaskFeatures = x; val a25: isLockTaskPermitted = x; val a26: setDeviceOwnerLockScreenInfo = x; val a27: getDeviceOwnerLockScreenInfo = x; val a28: addKeyguardLockedStateListener = x; val a29: removeKeyguardLockedStateListener = x; val a30: addDeviceLockedStateListener = x; val a31: removeDeviceLockedStateListener = x; val a32: onKeyguardLockedStateChanged = x; val a33: onDeviceLockedStateChanged = x; val a34: newKeyguardLock = x; val a35: disableKeyguard = x; val a36: reenableKeyguard = x; val a37: showWhenLocked = x; val a38: turnScreenOn = x; val a39: KEYGUARD_SERVICE = x; val a40: FLAG_SHOW_WHEN_LOCKED = x; val a41: FLAG_DISMISS_KEYGUARD = x; val a42: FLAG_TURN_SCREEN_ON = x; val a43: FLAG_KEEP_SCREEN_ON = x; val a44: FLAG_ALLOW_LOCK_WHILE_SCREEN_ON = x; val a45: KEYGUARD_DISABLE_FEATURES_NONE = x; val a46: KEYGUARD_DISABLE_SECURE_CAMERA = x; val a47: KEYGUARD_DISABLE_SECURE_NOTIFICATIONS = x; val a48: KEYGUARD_DISABLE_UNREDACTED_NOTIFICATIONS = x; val a49: KEYGUARD_DISABLE_TRUST_AGENTS = x; val a50: KEYGUARD_DISABLE_FINGERPRINT = x; val a51: KEYGUARD_DISABLE_REMOTE_INPUT = x; val a52: KEYGUARD_DISABLE_FACE = x; val a53: KEYGUARD_DISABLE_IRIS = x; val a54: KEYGUARD_DISABLE_BIOMETRICS = x; val a55: KEYGUARD_DISABLE_SHORTCUTS_ALL = x; val a56: LOCK_TASK_FEATURE_NONE = x; val a57: LOCK_TASK_FEATURE_SYSTEM_INFO = x; val a58: LOCK_TASK_FEATURE_NOTIFICATIONS = x; val a59: LOCK_TASK_FEATURE_HOME = x; val a60: LOCK_TASK_FEATURE_OVERVIEW = x; val a61: LOCK_TASK_FEATURE_GLOBAL_ACTIONS = x; val a62: LOCK_TASK_FEATURE_KEYGUARD = x; val a63: LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK = x; val a64: LOCK_TASK_FEATURE_IN_CALL = x; val a65: LOCK_TASK_MODE_NONE = x; val a66: LOCK_TASK_MODE_LOCKED = x; val a67: LOCK_TASK_MODE_PINNED = x; val a68: SUBSCRIBE_TO_KEYGUARD_LOCKED_STATE = x; val a69: lock = x; val a70: unlock = x; val a71: locked = x; val a72: secure = x; val a73: dismiss = x; val a74: enable = x; val a75: disable = x; val a76: android = x; val a77: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: isKeyguardLocked = x; val a1: isKeyguardSecure = x; val a2: isDeviceLocked = x; val a3: isDeviceSecure = x; val a4: createConfirmDeviceCredentialIntent = x; val a5: requestDismissKeyguard = x; val a6: exitKeyguardSecurely = x; val a7: inKeyguardRestrictedInputMode = x; val a8: onDismissSucceeded = x; val a9: onDismissError = x; val a10: onDismissCancelled = x; val a11: onKeyguardExitResult = x; val a12: setShowWhenLocked = x; val a13: setTurnScreenOn = x; val a14: startLockTask = x; val a15: stopLockTask = x; val a16: isInLockTaskMode = x; val a17: lockNow = x; val a18: setKeyguardDisabled = x; val a19: setKeyguardDisabledFeatures = x; val a20: getKeyguardDisabledFeatures = x; val a21: setLockTaskPackages = x; val a22: getLockTaskPackages = x; val a23: setLockTaskFeatures = x; val a24: getLockTaskFeatures = x; val a25: isLockTaskPermitted = x; val a26: setDeviceOwnerLockScreenInfo = x; val a27: getDeviceOwnerLockScreenInfo = x; val a28: addKeyguardLockedStateListener = x; val a29: removeKeyguardLockedStateListener = x; val a30: addDeviceLockedStateListener = x; val a31: removeDeviceLockedStateListener = x; val a32: onKeyguardLockedStateChanged = x; val a33: onDeviceLockedStateChanged = x; val a34: newKeyguardLock = x; val a35: disableKeyguard = x; val a36: reenableKeyguard = x; val a37: showWhenLocked = x; val a38: turnScreenOn = x; val a39: KEYGUARD_SERVICE = x; val a40: FLAG_SHOW_WHEN_LOCKED = x; val a41: FLAG_DISMISS_KEYGUARD = x; val a42: FLAG_TURN_SCREEN_ON = x; val a43: FLAG_KEEP_SCREEN_ON = x; val a44: FLAG_ALLOW_LOCK_WHILE_SCREEN_ON = x; val a45: KEYGUARD_DISABLE_FEATURES_NONE = x; val a46: KEYGUARD_DISABLE_SECURE_CAMERA = x; val a47: KEYGUARD_DISABLE_SECURE_NOTIFICATIONS = x; val a48: KEYGUARD_DISABLE_UNREDACTED_NOTIFICATIONS = x; val a49: KEYGUARD_DISABLE_TRUST_AGENTS = x; val a50: KEYGUARD_DISABLE_FINGERPRINT = x; val a51: KEYGUARD_DISABLE_REMOTE_INPUT = x; val a52: KEYGUARD_DISABLE_FACE = x; val a53: KEYGUARD_DISABLE_IRIS = x; val a54: KEYGUARD_DISABLE_BIOMETRICS = x; val a55: KEYGUARD_DISABLE_SHORTCUTS_ALL = x; val a56: LOCK_TASK_FEATURE_NONE = x; val a57: LOCK_TASK_FEATURE_SYSTEM_INFO = x; val a58: LOCK_TASK_FEATURE_NOTIFICATIONS = x; val a59: LOCK_TASK_FEATURE_HOME = x; val a60: LOCK_TASK_FEATURE_OVERVIEW = x; val a61: LOCK_TASK_FEATURE_GLOBAL_ACTIONS = x; val a62: LOCK_TASK_FEATURE_KEYGUARD = x; val a63: LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK = x; val a64: LOCK_TASK_FEATURE_IN_CALL = x; val a65: LOCK_TASK_MODE_NONE = x; val a66: LOCK_TASK_MODE_LOCKED = x; val a67: LOCK_TASK_MODE_PINNED = x; val a68: SUBSCRIBE_TO_KEYGUARD_LOCKED_STATE = x; val a69: lock = x; val a70: unlock = x; val a71: locked = x; val a72: secure = x; val a73: dismiss = x; val a74: enable = x; val a75: disable = x; val a76: android = x; val a77: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("KeyguardManager", "null", "DeviceLockManager", "null", "KeyguardDismissCallback", "null", "OnKeyguardExitResult", "null", "KeyguardLock", "null", "DevicePolicyManager", "null", "TrustAgentService", "null", "KeyguardLockedStateListener", "null", "DeviceLockedStateListener", "null", "null", "null", "null", "unlock", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("KeyguardManager a0 = null; DeviceLockManager a1 = null; KeyguardDismissCallback a2 = null; OnKeyguardExitResult a3 = null; KeyguardLock a4 = null; DevicePolicyManager a5 = null; TrustAgentService a6 = null; KeyguardLockedStateListener a7 = null; DeviceLockedStateListener a8 = null; lock a9 = null; keyguard a10 = null; locked a11 = null; unlock a12 = null; secure a13 = null; dismiss a14 = null; android a15 = null; androidx a16 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("KeyguardManager a0 = null; DeviceLockManager a1 = null; KeyguardDismissCallback a2 = null; OnKeyguardExitResult a3 = null; KeyguardLock a4 = null; DevicePolicyManager a5 = null; TrustAgentService a6 = null; KeyguardLockedStateListener a7 = null; DeviceLockedStateListener a8 = null; lock a9 = null; keyguard a10 = null; locked a11 = null; unlock a12 = null; secure a13 = null; dismiss a14 = null; android a15 = null; androidx a16 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("isKeyguardLocked", "null", "isKeyguardSecure", "null", "isDeviceLocked", "null", "isDeviceSecure", "null", "createConfirmDeviceCredentialIntent", "null", "requestDismissKeyguard", "null", "exitKeyguardSecurely", "null", "inKeyguardRestrictedInputMode", "null", "onDismissSucceeded", "null", "onDismissError", "null", "onDismissCancelled", "null", "onKeyguardExitResult", "null", "setShowWhenLocked", "null", "setTurnScreenOn", "null", "startLockTask", "null", "stopLockTask", "null", "isInLockTaskMode", "null", "lockNow", "null", "setKeyguardDisabled", "null", "setKeyguardDisabledFeatures", "null", "getKeyguardDisabledFeatures", "null", "setLockTaskPackages", "null", "getLockTaskPackages", "null", "setLockTaskFeatures", "null", "getLockTaskFeatures", "null", "isLockTaskPermitted", "null", "setDeviceOwnerLockScreenInfo", "null", "getDeviceOwnerLockScreenInfo", "null", "addKeyguardLockedStateListener", "null", "removeKeyguardLockedStateListener", "null", "addDeviceLockedStateListener", "null", "removeDeviceLockedStateListener", "null", "onKeyguardLockedStateChanged", "null", "onDeviceLockedStateChanged", "null", "newKeyguardLock", "null", "disableKeyguard", "null", "reenableKeyguard", "null", "showWhenLocked", "null", "turnScreenOn", "null", "KEYGUARD_SERVICE", "null", "FLAG_SHOW_WHEN_LOCKED", "null", "FLAG_DISMISS_KEYGUARD", "null", "FLAG_TURN_SCREEN_ON", "null", "FLAG_KEEP_SCREEN_ON", "null", "FLAG_ALLOW_LOCK_WHILE_SCREEN_ON", "null", "KEYGUARD_DISABLE_FEATURES_NONE", "null", "KEYGUARD_DISABLE_SECURE_CAMERA", "null", "KEYGUARD_DISABLE_SECURE_NOTIFICATIONS", "null", "KEYGUARD_DISABLE_UNREDACTED_NOTIFICATIONS", "null", "KEYGUARD_DISABLE_TRUST_AGENTS", "null", "KEYGUARD_DISABLE_FINGERPRINT", "null", "KEYGUARD_DISABLE_REMOTE_INPUT", "null", "KEYGUARD_DISABLE_FACE", "null", "KEYGUARD_DISABLE_IRIS", "null", "KEYGUARD_DISABLE_BIOMETRICS", "null", "KEYGUARD_DISABLE_SHORTCUTS_ALL", "null", "LOCK_TASK_FEATURE_NONE", "null", "LOCK_TASK_FEATURE_SYSTEM_INFO", "null", "LOCK_TASK_FEATURE_NOTIFICATIONS", "null", "LOCK_TASK_FEATURE_HOME", "null", "LOCK_TASK_FEATURE_OVERVIEW", "null", "LOCK_TASK_FEATURE_GLOBAL_ACTIONS", "null", "LOCK_TASK_FEATURE_KEYGUARD", "null", "LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK", "null", "LOCK_TASK_FEATURE_IN_CALL", "null", "LOCK_TASK_MODE_NONE", "null", "LOCK_TASK_MODE_LOCKED", "null", "LOCK_TASK_MODE_PINNED", "null", "SUBSCRIBE_TO_KEYGUARD_LOCKED_STATE", "null", "null", "unlock", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("isKeyguardLocked a0 = null; isKeyguardSecure a1 = null; isDeviceLocked a2 = null; isDeviceSecure a3 = null; createConfirmDeviceCredentialIntent a4 = null; requestDismissKeyguard a5 = null; exitKeyguardSecurely a6 = null; inKeyguardRestrictedInputMode a7 = null; onDismissSucceeded a8 = null; onDismissError a9 = null; onDismissCancelled a10 = null; onKeyguardExitResult a11 = null; setShowWhenLocked a12 = null; setTurnScreenOn a13 = null; startLockTask a14 = null; stopLockTask a15 = null; isInLockTaskMode a16 = null; lockNow a17 = null; setKeyguardDisabled a18 = null; setKeyguardDisabledFeatures a19 = null; getKeyguardDisabledFeatures a20 = null; setLockTaskPackages a21 = null; getLockTaskPackages a22 = null; setLockTaskFeatures a23 = null; getLockTaskFeatures a24 = null; isLockTaskPermitted a25 = null; setDeviceOwnerLockScreenInfo a26 = null; getDeviceOwnerLockScreenInfo a27 = null; addKeyguardLockedStateListener a28 = null; removeKeyguardLockedStateListener a29 = null; addDeviceLockedStateListener a30 = null; removeDeviceLockedStateListener a31 = null; onKeyguardLockedStateChanged a32 = null; onDeviceLockedStateChanged a33 = null; newKeyguardLock a34 = null; disableKeyguard a35 = null; reenableKeyguard a36 = null; showWhenLocked a37 = null; turnScreenOn a38 = null; KEYGUARD_SERVICE a39 = null; FLAG_SHOW_WHEN_LOCKED a40 = null; FLAG_DISMISS_KEYGUARD a41 = null; FLAG_TURN_SCREEN_ON a42 = null; FLAG_KEEP_SCREEN_ON a43 = null; FLAG_ALLOW_LOCK_WHILE_SCREEN_ON a44 = null; KEYGUARD_DISABLE_FEATURES_NONE a45 = null; KEYGUARD_DISABLE_SECURE_CAMERA a46 = null; KEYGUARD_DISABLE_SECURE_NOTIFICATIONS a47 = null; KEYGUARD_DISABLE_UNREDACTED_NOTIFICATIONS a48 = null; KEYGUARD_DISABLE_TRUST_AGENTS a49 = null; KEYGUARD_DISABLE_FINGERPRINT a50 = null; KEYGUARD_DISABLE_REMOTE_INPUT a51 = null; KEYGUARD_DISABLE_FACE a52 = null; KEYGUARD_DISABLE_IRIS a53 = null; KEYGUARD_DISABLE_BIOMETRICS a54 = null; KEYGUARD_DISABLE_SHORTCUTS_ALL a55 = null; LOCK_TASK_FEATURE_NONE a56 = null; LOCK_TASK_FEATURE_SYSTEM_INFO a57 = null; LOCK_TASK_FEATURE_NOTIFICATIONS a58 = null; LOCK_TASK_FEATURE_HOME a59 = null; LOCK_TASK_FEATURE_OVERVIEW a60 = null; LOCK_TASK_FEATURE_GLOBAL_ACTIONS a61 = null; LOCK_TASK_FEATURE_KEYGUARD a62 = null; LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK a63 = null; LOCK_TASK_FEATURE_IN_CALL a64 = null; LOCK_TASK_MODE_NONE a65 = null; LOCK_TASK_MODE_LOCKED a66 = null; LOCK_TASK_MODE_PINNED a67 = null; SUBSCRIBE_TO_KEYGUARD_LOCKED_STATE a68 = null; lock a69 = null; unlock a70 = null; locked a71 = null; secure a72 = null; dismiss a73 = null; enable a74 = null; disable a75 = null; android a76 = null; androidx a77 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("isKeyguardLocked a0 = null; isKeyguardSecure a1 = null; isDeviceLocked a2 = null; isDeviceSecure a3 = null; createConfirmDeviceCredentialIntent a4 = null; requestDismissKeyguard a5 = null; exitKeyguardSecurely a6 = null; inKeyguardRestrictedInputMode a7 = null; onDismissSucceeded a8 = null; onDismissError a9 = null; onDismissCancelled a10 = null; onKeyguardExitResult a11 = null; setShowWhenLocked a12 = null; setTurnScreenOn a13 = null; startLockTask a14 = null; stopLockTask a15 = null; isInLockTaskMode a16 = null; lockNow a17 = null; setKeyguardDisabled a18 = null; setKeyguardDisabledFeatures a19 = null; getKeyguardDisabledFeatures a20 = null; setLockTaskPackages a21 = null; getLockTaskPackages a22 = null; setLockTaskFeatures a23 = null; getLockTaskFeatures a24 = null; isLockTaskPermitted a25 = null; setDeviceOwnerLockScreenInfo a26 = null; getDeviceOwnerLockScreenInfo a27 = null; addKeyguardLockedStateListener a28 = null; removeKeyguardLockedStateListener a29 = null; addDeviceLockedStateListener a30 = null; removeDeviceLockedStateListener a31 = null; onKeyguardLockedStateChanged a32 = null; onDeviceLockedStateChanged a33 = null; newKeyguardLock a34 = null; disableKeyguard a35 = null; reenableKeyguard a36 = null; showWhenLocked a37 = null; turnScreenOn a38 = null; KEYGUARD_SERVICE a39 = null; FLAG_SHOW_WHEN_LOCKED a40 = null; FLAG_DISMISS_KEYGUARD a41 = null; FLAG_TURN_SCREEN_ON a42 = null; FLAG_KEEP_SCREEN_ON a43 = null; FLAG_ALLOW_LOCK_WHILE_SCREEN_ON a44 = null; KEYGUARD_DISABLE_FEATURES_NONE a45 = null; KEYGUARD_DISABLE_SECURE_CAMERA a46 = null; KEYGUARD_DISABLE_SECURE_NOTIFICATIONS a47 = null; KEYGUARD_DISABLE_UNREDACTED_NOTIFICATIONS a48 = null; KEYGUARD_DISABLE_TRUST_AGENTS a49 = null; KEYGUARD_DISABLE_FINGERPRINT a50 = null; KEYGUARD_DISABLE_REMOTE_INPUT a51 = null; KEYGUARD_DISABLE_FACE a52 = null; KEYGUARD_DISABLE_IRIS a53 = null; KEYGUARD_DISABLE_BIOMETRICS a54 = null; KEYGUARD_DISABLE_SHORTCUTS_ALL a55 = null; LOCK_TASK_FEATURE_NONE a56 = null; LOCK_TASK_FEATURE_SYSTEM_INFO a57 = null; LOCK_TASK_FEATURE_NOTIFICATIONS a58 = null; LOCK_TASK_FEATURE_HOME a59 = null; LOCK_TASK_FEATURE_OVERVIEW a60 = null; LOCK_TASK_FEATURE_GLOBAL_ACTIONS a61 = null; LOCK_TASK_FEATURE_KEYGUARD a62 = null; LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK a63 = null; LOCK_TASK_FEATURE_IN_CALL a64 = null; LOCK_TASK_MODE_NONE a65 = null; LOCK_TASK_MODE_LOCKED a66 = null; LOCK_TASK_MODE_PINNED a67 = null; SUBSCRIBE_TO_KEYGUARD_LOCKED_STATE a68 = null; lock a69 = null; unlock a70 = null; locked a71 = null; secure a72 = null; dismiss a73 = null; enable a74 = null; disable a75 = null; android a76 = null; androidx a77 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "KeyguardManager", "null", "val", "DeviceLockManager", "null", "val", "KeyguardDismissCallback", "null", "val", "OnKeyguardExitResult", "null", "val", "KeyguardLock", "null", "val", "DevicePolicyManager", "null", "val", "TrustAgentService", "null", "val", "KeyguardLockedStateListener", "null", "val", "DeviceLockedStateListener", "null", "val", "null", "val", "null", "val", "null", "val", "unlock", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: KeyguardManager = null; val a1: DeviceLockManager = null; val a2: KeyguardDismissCallback = null; val a3: OnKeyguardExitResult = null; val a4: KeyguardLock = null; val a5: DevicePolicyManager = null; val a6: TrustAgentService = null; val a7: KeyguardLockedStateListener = null; val a8: DeviceLockedStateListener = null; val a9: lock = null; val a10: keyguard = null; val a11: locked = null; val a12: unlock = null; val a13: secure = null; val a14: dismiss = null; val a15: android = null; val a16: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: KeyguardManager = null; val a1: DeviceLockManager = null; val a2: KeyguardDismissCallback = null; val a3: OnKeyguardExitResult = null; val a4: KeyguardLock = null; val a5: DevicePolicyManager = null; val a6: TrustAgentService = null; val a7: KeyguardLockedStateListener = null; val a8: DeviceLockedStateListener = null; val a9: lock = null; val a10: keyguard = null; val a11: locked = null; val a12: unlock = null; val a13: secure = null; val a14: dismiss = null; val a15: android = null; val a16: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "isKeyguardLocked", "null", "val", "isKeyguardSecure", "null", "val", "isDeviceLocked", "null", "val", "isDeviceSecure", "null", "val", "createConfirmDeviceCredentialIntent", "null", "val", "requestDismissKeyguard", "null", "val", "exitKeyguardSecurely", "null", "val", "inKeyguardRestrictedInputMode", "null", "val", "onDismissSucceeded", "null", "val", "onDismissError", "null", "val", "onDismissCancelled", "null", "val", "onKeyguardExitResult", "null", "val", "setShowWhenLocked", "null", "val", "setTurnScreenOn", "null", "val", "startLockTask", "null", "val", "stopLockTask", "null", "val", "isInLockTaskMode", "null", "val", "lockNow", "null", "val", "setKeyguardDisabled", "null", "val", "setKeyguardDisabledFeatures", "null", "val", "getKeyguardDisabledFeatures", "null", "val", "setLockTaskPackages", "null", "val", "getLockTaskPackages", "null", "val", "setLockTaskFeatures", "null", "val", "getLockTaskFeatures", "null", "val", "isLockTaskPermitted", "null", "val", "setDeviceOwnerLockScreenInfo", "null", "val", "getDeviceOwnerLockScreenInfo", "null", "val", "addKeyguardLockedStateListener", "null", "val", "removeKeyguardLockedStateListener", "null", "val", "addDeviceLockedStateListener", "null", "val", "removeDeviceLockedStateListener", "null", "val", "onKeyguardLockedStateChanged", "null", "val", "onDeviceLockedStateChanged", "null", "val", "newKeyguardLock", "null", "val", "disableKeyguard", "null", "val", "reenableKeyguard", "null", "val", "showWhenLocked", "null", "val", "turnScreenOn", "null", "val", "KEYGUARD_SERVICE", "null", "val", "FLAG_SHOW_WHEN_LOCKED", "null", "val", "FLAG_DISMISS_KEYGUARD", "null", "val", "FLAG_TURN_SCREEN_ON", "null", "val", "FLAG_KEEP_SCREEN_ON", "null", "val", "FLAG_ALLOW_LOCK_WHILE_SCREEN_ON", "null", "val", "KEYGUARD_DISABLE_FEATURES_NONE", "null", "val", "KEYGUARD_DISABLE_SECURE_CAMERA", "null", "val", "KEYGUARD_DISABLE_SECURE_NOTIFICATIONS", "null", "val", "KEYGUARD_DISABLE_UNREDACTED_NOTIFICATIONS", "null", "val", "KEYGUARD_DISABLE_TRUST_AGENTS", "null", "val", "KEYGUARD_DISABLE_FINGERPRINT", "null", "val", "KEYGUARD_DISABLE_REMOTE_INPUT", "null", "val", "KEYGUARD_DISABLE_FACE", "null", "val", "KEYGUARD_DISABLE_IRIS", "null", "val", "KEYGUARD_DISABLE_BIOMETRICS", "null", "val", "KEYGUARD_DISABLE_SHORTCUTS_ALL", "null", "val", "LOCK_TASK_FEATURE_NONE", "null", "val", "LOCK_TASK_FEATURE_SYSTEM_INFO", "null", "val", "LOCK_TASK_FEATURE_NOTIFICATIONS", "null", "val", "LOCK_TASK_FEATURE_HOME", "null", "val", "LOCK_TASK_FEATURE_OVERVIEW", "null", "val", "LOCK_TASK_FEATURE_GLOBAL_ACTIONS", "null", "val", "LOCK_TASK_FEATURE_KEYGUARD", "null", "val", "LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK", "null", "val", "LOCK_TASK_FEATURE_IN_CALL", "null", "val", "LOCK_TASK_MODE_NONE", "null", "val", "LOCK_TASK_MODE_LOCKED", "null", "val", "LOCK_TASK_MODE_PINNED", "null", "val", "SUBSCRIBE_TO_KEYGUARD_LOCKED_STATE", "null", "val", "null", "val", "unlock", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: isKeyguardLocked = null; val a1: isKeyguardSecure = null; val a2: isDeviceLocked = null; val a3: isDeviceSecure = null; val a4: createConfirmDeviceCredentialIntent = null; val a5: requestDismissKeyguard = null; val a6: exitKeyguardSecurely = null; val a7: inKeyguardRestrictedInputMode = null; val a8: onDismissSucceeded = null; val a9: onDismissError = null; val a10: onDismissCancelled = null; val a11: onKeyguardExitResult = null; val a12: setShowWhenLocked = null; val a13: setTurnScreenOn = null; val a14: startLockTask = null; val a15: stopLockTask = null; val a16: isInLockTaskMode = null; val a17: lockNow = null; val a18: setKeyguardDisabled = null; val a19: setKeyguardDisabledFeatures = null; val a20: getKeyguardDisabledFeatures = null; val a21: setLockTaskPackages = null; val a22: getLockTaskPackages = null; val a23: setLockTaskFeatures = null; val a24: getLockTaskFeatures = null; val a25: isLockTaskPermitted = null; val a26: setDeviceOwnerLockScreenInfo = null; val a27: getDeviceOwnerLockScreenInfo = null; val a28: addKeyguardLockedStateListener = null; val a29: removeKeyguardLockedStateListener = null; val a30: addDeviceLockedStateListener = null; val a31: removeDeviceLockedStateListener = null; val a32: onKeyguardLockedStateChanged = null; val a33: onDeviceLockedStateChanged = null; val a34: newKeyguardLock = null; val a35: disableKeyguard = null; val a36: reenableKeyguard = null; val a37: showWhenLocked = null; val a38: turnScreenOn = null; val a39: KEYGUARD_SERVICE = null; val a40: FLAG_SHOW_WHEN_LOCKED = null; val a41: FLAG_DISMISS_KEYGUARD = null; val a42: FLAG_TURN_SCREEN_ON = null; val a43: FLAG_KEEP_SCREEN_ON = null; val a44: FLAG_ALLOW_LOCK_WHILE_SCREEN_ON = null; val a45: KEYGUARD_DISABLE_FEATURES_NONE = null; val a46: KEYGUARD_DISABLE_SECURE_CAMERA = null; val a47: KEYGUARD_DISABLE_SECURE_NOTIFICATIONS = null; val a48: KEYGUARD_DISABLE_UNREDACTED_NOTIFICATIONS = null; val a49: KEYGUARD_DISABLE_TRUST_AGENTS = null; val a50: KEYGUARD_DISABLE_FINGERPRINT = null; val a51: KEYGUARD_DISABLE_REMOTE_INPUT = null; val a52: KEYGUARD_DISABLE_FACE = null; val a53: KEYGUARD_DISABLE_IRIS = null; val a54: KEYGUARD_DISABLE_BIOMETRICS = null; val a55: KEYGUARD_DISABLE_SHORTCUTS_ALL = null; val a56: LOCK_TASK_FEATURE_NONE = null; val a57: LOCK_TASK_FEATURE_SYSTEM_INFO = null; val a58: LOCK_TASK_FEATURE_NOTIFICATIONS = null; val a59: LOCK_TASK_FEATURE_HOME = null; val a60: LOCK_TASK_FEATURE_OVERVIEW = null; val a61: LOCK_TASK_FEATURE_GLOBAL_ACTIONS = null; val a62: LOCK_TASK_FEATURE_KEYGUARD = null; val a63: LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK = null; val a64: LOCK_TASK_FEATURE_IN_CALL = null; val a65: LOCK_TASK_MODE_NONE = null; val a66: LOCK_TASK_MODE_LOCKED = null; val a67: LOCK_TASK_MODE_PINNED = null; val a68: SUBSCRIBE_TO_KEYGUARD_LOCKED_STATE = null; val a69: lock = null; val a70: unlock = null; val a71: locked = null; val a72: secure = null; val a73: dismiss = null; val a74: enable = null; val a75: disable = null; val a76: android = null; val a77: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: isKeyguardLocked = null; val a1: isKeyguardSecure = null; val a2: isDeviceLocked = null; val a3: isDeviceSecure = null; val a4: createConfirmDeviceCredentialIntent = null; val a5: requestDismissKeyguard = null; val a6: exitKeyguardSecurely = null; val a7: inKeyguardRestrictedInputMode = null; val a8: onDismissSucceeded = null; val a9: onDismissError = null; val a10: onDismissCancelled = null; val a11: onKeyguardExitResult = null; val a12: setShowWhenLocked = null; val a13: setTurnScreenOn = null; val a14: startLockTask = null; val a15: stopLockTask = null; val a16: isInLockTaskMode = null; val a17: lockNow = null; val a18: setKeyguardDisabled = null; val a19: setKeyguardDisabledFeatures = null; val a20: getKeyguardDisabledFeatures = null; val a21: setLockTaskPackages = null; val a22: getLockTaskPackages = null; val a23: setLockTaskFeatures = null; val a24: getLockTaskFeatures = null; val a25: isLockTaskPermitted = null; val a26: setDeviceOwnerLockScreenInfo = null; val a27: getDeviceOwnerLockScreenInfo = null; val a28: addKeyguardLockedStateListener = null; val a29: removeKeyguardLockedStateListener = null; val a30: addDeviceLockedStateListener = null; val a31: removeDeviceLockedStateListener = null; val a32: onKeyguardLockedStateChanged = null; val a33: onDeviceLockedStateChanged = null; val a34: newKeyguardLock = null; val a35: disableKeyguard = null; val a36: reenableKeyguard = null; val a37: showWhenLocked = null; val a38: turnScreenOn = null; val a39: KEYGUARD_SERVICE = null; val a40: FLAG_SHOW_WHEN_LOCKED = null; val a41: FLAG_DISMISS_KEYGUARD = null; val a42: FLAG_TURN_SCREEN_ON = null; val a43: FLAG_KEEP_SCREEN_ON = null; val a44: FLAG_ALLOW_LOCK_WHILE_SCREEN_ON = null; val a45: KEYGUARD_DISABLE_FEATURES_NONE = null; val a46: KEYGUARD_DISABLE_SECURE_CAMERA = null; val a47: KEYGUARD_DISABLE_SECURE_NOTIFICATIONS = null; val a48: KEYGUARD_DISABLE_UNREDACTED_NOTIFICATIONS = null; val a49: KEYGUARD_DISABLE_TRUST_AGENTS = null; val a50: KEYGUARD_DISABLE_FINGERPRINT = null; val a51: KEYGUARD_DISABLE_REMOTE_INPUT = null; val a52: KEYGUARD_DISABLE_FACE = null; val a53: KEYGUARD_DISABLE_IRIS = null; val a54: KEYGUARD_DISABLE_BIOMETRICS = null; val a55: KEYGUARD_DISABLE_SHORTCUTS_ALL = null; val a56: LOCK_TASK_FEATURE_NONE = null; val a57: LOCK_TASK_FEATURE_SYSTEM_INFO = null; val a58: LOCK_TASK_FEATURE_NOTIFICATIONS = null; val a59: LOCK_TASK_FEATURE_HOME = null; val a60: LOCK_TASK_FEATURE_OVERVIEW = null; val a61: LOCK_TASK_FEATURE_GLOBAL_ACTIONS = null; val a62: LOCK_TASK_FEATURE_KEYGUARD = null; val a63: LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK = null; val a64: LOCK_TASK_FEATURE_IN_CALL = null; val a65: LOCK_TASK_MODE_NONE = null; val a66: LOCK_TASK_MODE_LOCKED = null; val a67: LOCK_TASK_MODE_PINNED = null; val a68: SUBSCRIBE_TO_KEYGUARD_LOCKED_STATE = null; val a69: lock = null; val a70: unlock = null; val a71: locked = null; val a72: secure = null; val a73: dismiss = null; val a74: enable = null; val a75: disable = null; val a76: android = null; val a77: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun keyguard390JsSwiftGroovyObjc() {
        // v0.1.390 keyguard audit: JS window dyes as before and KeyguardManager stays plain, Swift KeyguardManager stays plain, Groovy DeviceLockManager dyes, ObjC KeyguardManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "WakeLock", "const", "WakeLockSentinel", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = KeyguardManager; const a1 = DeviceLockManager; const a2 = WakeLock; const a3 = WakeLockSentinel; const a4 = lock; const a5 = keyguard; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = KeyguardManager; const a1 = DeviceLockManager; const a2 = WakeLock; const a3 = WakeLockSentinel; const a4 = lock; const a5 = keyguard; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "WakeLock", "const", "WakeLockSentinel", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = KeyguardManager; const a1 = DeviceLockManager; const a2 = WakeLock; const a3 = WakeLockSentinel; const a4 = lock; const a5 = keyguard; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = KeyguardManager; const a1 = DeviceLockManager; const a2 = WakeLock; const a3 = WakeLockSentinel; const a4 = lock; const a5 = keyguard; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "WakeLock", "let", "WakeLockSentinel", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: KeyguardManager = x; let a1: DeviceLockManager = x; let a2: WakeLock = x; let a3: WakeLockSentinel = x; let a4: lock = x; let a5: keyguard = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: KeyguardManager = x; let a1: DeviceLockManager = x; let a2: WakeLock = x; let a3: WakeLockSentinel = x; let a4: lock = x; let a5: keyguard = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "WakeLock", "let", "WakeLockSentinel", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: KeyguardManager = x; let a1: DeviceLockManager = x; let a2: WakeLock = x; let a3: WakeLockSentinel = x; let a4: lock = x; let a5: keyguard = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: KeyguardManager = x; let a1: DeviceLockManager = x; let a2: WakeLock = x; let a3: WakeLockSentinel = x; let a4: lock = x; let a5: keyguard = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: KeyguardManager = x; var a1: DeviceLockManager = x; var a2: protectedDataAvailable = x; var a3: isProtectedDataAvailable = x; var a4: applicationProtectedDataDidBecomeAvailable = x; var a5: applicationProtectedDataWillBecomeUnavailable = x; var a6: lock = x; var a7: keyguard = x; var a8: foundation = x; var a9: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: KeyguardManager = x; var a1: DeviceLockManager = x; var a2: protectedDataAvailable = x; var a3: isProtectedDataAvailable = x; var a4: applicationProtectedDataDidBecomeAvailable = x; var a5: applicationProtectedDataWillBecomeUnavailable = x; var a6: lock = x; var a7: keyguard = x; var a8: foundation = x; var a9: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: KeyguardManager = x; var a1: DeviceLockManager = x; var a2: protectedDataAvailable = x; var a3: isProtectedDataAvailable = x; var a4: applicationProtectedDataDidBecomeAvailable = x; var a5: applicationProtectedDataWillBecomeUnavailable = x; var a6: lock = x; var a7: keyguard = x; var a8: foundation = x; var a9: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: KeyguardManager = x; var a1: DeviceLockManager = x; var a2: protectedDataAvailable = x; var a3: isProtectedDataAvailable = x; var a4: applicationProtectedDataDidBecomeAvailable = x; var a5: applicationProtectedDataWillBecomeUnavailable = x; var a6: lock = x; var a7: keyguard = x; var a8: foundation = x; var a9: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("KeyguardManager", "null", "DeviceLockManager", "null", "KeyguardDismissCallback", "null", "OnKeyguardExitResult", "null", "KeyguardLock", "null", "DevicePolicyManager", "null", "TrustAgentService", "null", "KeyguardLockedStateListener", "null", "DeviceLockedStateListener", "null", "null", "null", "null", "unlock", "null", "null", "null", "null", "null", "def", "true"),
            keywords("KeyguardManager a0 = null; DeviceLockManager a1 = null; KeyguardDismissCallback a2 = null; OnKeyguardExitResult a3 = null; KeyguardLock a4 = null; DevicePolicyManager a5 = null; TrustAgentService a6 = null; KeyguardLockedStateListener a7 = null; DeviceLockedStateListener a8 = null; lock a9 = null; keyguard a10 = null; locked a11 = null; unlock a12 = null; secure a13 = null; dismiss a14 = null; android a15 = null; androidx a16 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("KeyguardManager a0 = null; DeviceLockManager a1 = null; KeyguardDismissCallback a2 = null; OnKeyguardExitResult a3 = null; KeyguardLock a4 = null; DevicePolicyManager a5 = null; TrustAgentService a6 = null; KeyguardLockedStateListener a7 = null; DeviceLockedStateListener a8 = null; lock a9 = null; keyguard a10 = null; locked a11 = null; unlock a12 = null; secure a13 = null; dismiss a14 = null; android a15 = null; androidx a16 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("isKeyguardLocked", "null", "isKeyguardSecure", "null", "isDeviceLocked", "null", "isDeviceSecure", "null", "createConfirmDeviceCredentialIntent", "null", "requestDismissKeyguard", "null", "exitKeyguardSecurely", "null", "inKeyguardRestrictedInputMode", "null", "onDismissSucceeded", "null", "onDismissError", "null", "onDismissCancelled", "null", "onKeyguardExitResult", "null", "setShowWhenLocked", "null", "setTurnScreenOn", "null", "startLockTask", "null", "stopLockTask", "null", "isInLockTaskMode", "null", "lockNow", "null", "setKeyguardDisabled", "null", "setKeyguardDisabledFeatures", "null", "getKeyguardDisabledFeatures", "null", "setLockTaskPackages", "null", "getLockTaskPackages", "null", "setLockTaskFeatures", "null", "getLockTaskFeatures", "null", "isLockTaskPermitted", "null", "setDeviceOwnerLockScreenInfo", "null", "getDeviceOwnerLockScreenInfo", "null", "addKeyguardLockedStateListener", "null", "removeKeyguardLockedStateListener", "null", "addDeviceLockedStateListener", "null", "removeDeviceLockedStateListener", "null", "onKeyguardLockedStateChanged", "null", "onDeviceLockedStateChanged", "null", "newKeyguardLock", "null", "disableKeyguard", "null", "reenableKeyguard", "null", "showWhenLocked", "null", "turnScreenOn", "null", "KEYGUARD_SERVICE", "null", "FLAG_SHOW_WHEN_LOCKED", "null", "FLAG_DISMISS_KEYGUARD", "null", "FLAG_TURN_SCREEN_ON", "null", "FLAG_KEEP_SCREEN_ON", "null", "FLAG_ALLOW_LOCK_WHILE_SCREEN_ON", "null", "KEYGUARD_DISABLE_FEATURES_NONE", "null", "KEYGUARD_DISABLE_SECURE_CAMERA", "null", "KEYGUARD_DISABLE_SECURE_NOTIFICATIONS", "null", "KEYGUARD_DISABLE_UNREDACTED_NOTIFICATIONS", "null", "KEYGUARD_DISABLE_TRUST_AGENTS", "null", "KEYGUARD_DISABLE_FINGERPRINT", "null", "KEYGUARD_DISABLE_REMOTE_INPUT", "null", "KEYGUARD_DISABLE_FACE", "null", "KEYGUARD_DISABLE_IRIS", "null", "KEYGUARD_DISABLE_BIOMETRICS", "null", "KEYGUARD_DISABLE_SHORTCUTS_ALL", "null", "LOCK_TASK_FEATURE_NONE", "null", "LOCK_TASK_FEATURE_SYSTEM_INFO", "null", "LOCK_TASK_FEATURE_NOTIFICATIONS", "null", "LOCK_TASK_FEATURE_HOME", "null", "LOCK_TASK_FEATURE_OVERVIEW", "null", "LOCK_TASK_FEATURE_GLOBAL_ACTIONS", "null", "LOCK_TASK_FEATURE_KEYGUARD", "null", "LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK", "null", "LOCK_TASK_FEATURE_IN_CALL", "null", "LOCK_TASK_MODE_NONE", "null", "LOCK_TASK_MODE_LOCKED", "null", "LOCK_TASK_MODE_PINNED", "null", "SUBSCRIBE_TO_KEYGUARD_LOCKED_STATE", "null", "null", "unlock", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("isKeyguardLocked a0 = null; isKeyguardSecure a1 = null; isDeviceLocked a2 = null; isDeviceSecure a3 = null; createConfirmDeviceCredentialIntent a4 = null; requestDismissKeyguard a5 = null; exitKeyguardSecurely a6 = null; inKeyguardRestrictedInputMode a7 = null; onDismissSucceeded a8 = null; onDismissError a9 = null; onDismissCancelled a10 = null; onKeyguardExitResult a11 = null; setShowWhenLocked a12 = null; setTurnScreenOn a13 = null; startLockTask a14 = null; stopLockTask a15 = null; isInLockTaskMode a16 = null; lockNow a17 = null; setKeyguardDisabled a18 = null; setKeyguardDisabledFeatures a19 = null; getKeyguardDisabledFeatures a20 = null; setLockTaskPackages a21 = null; getLockTaskPackages a22 = null; setLockTaskFeatures a23 = null; getLockTaskFeatures a24 = null; isLockTaskPermitted a25 = null; setDeviceOwnerLockScreenInfo a26 = null; getDeviceOwnerLockScreenInfo a27 = null; addKeyguardLockedStateListener a28 = null; removeKeyguardLockedStateListener a29 = null; addDeviceLockedStateListener a30 = null; removeDeviceLockedStateListener a31 = null; onKeyguardLockedStateChanged a32 = null; onDeviceLockedStateChanged a33 = null; newKeyguardLock a34 = null; disableKeyguard a35 = null; reenableKeyguard a36 = null; showWhenLocked a37 = null; turnScreenOn a38 = null; KEYGUARD_SERVICE a39 = null; FLAG_SHOW_WHEN_LOCKED a40 = null; FLAG_DISMISS_KEYGUARD a41 = null; FLAG_TURN_SCREEN_ON a42 = null; FLAG_KEEP_SCREEN_ON a43 = null; FLAG_ALLOW_LOCK_WHILE_SCREEN_ON a44 = null; KEYGUARD_DISABLE_FEATURES_NONE a45 = null; KEYGUARD_DISABLE_SECURE_CAMERA a46 = null; KEYGUARD_DISABLE_SECURE_NOTIFICATIONS a47 = null; KEYGUARD_DISABLE_UNREDACTED_NOTIFICATIONS a48 = null; KEYGUARD_DISABLE_TRUST_AGENTS a49 = null; KEYGUARD_DISABLE_FINGERPRINT a50 = null; KEYGUARD_DISABLE_REMOTE_INPUT a51 = null; KEYGUARD_DISABLE_FACE a52 = null; KEYGUARD_DISABLE_IRIS a53 = null; KEYGUARD_DISABLE_BIOMETRICS a54 = null; KEYGUARD_DISABLE_SHORTCUTS_ALL a55 = null; LOCK_TASK_FEATURE_NONE a56 = null; LOCK_TASK_FEATURE_SYSTEM_INFO a57 = null; LOCK_TASK_FEATURE_NOTIFICATIONS a58 = null; LOCK_TASK_FEATURE_HOME a59 = null; LOCK_TASK_FEATURE_OVERVIEW a60 = null; LOCK_TASK_FEATURE_GLOBAL_ACTIONS a61 = null; LOCK_TASK_FEATURE_KEYGUARD a62 = null; LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK a63 = null; LOCK_TASK_FEATURE_IN_CALL a64 = null; LOCK_TASK_MODE_NONE a65 = null; LOCK_TASK_MODE_LOCKED a66 = null; LOCK_TASK_MODE_PINNED a67 = null; SUBSCRIBE_TO_KEYGUARD_LOCKED_STATE a68 = null; lock a69 = null; unlock a70 = null; locked a71 = null; secure a72 = null; dismiss a73 = null; enable a74 = null; disable a75 = null; android a76 = null; androidx a77 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("isKeyguardLocked a0 = null; isKeyguardSecure a1 = null; isDeviceLocked a2 = null; isDeviceSecure a3 = null; createConfirmDeviceCredentialIntent a4 = null; requestDismissKeyguard a5 = null; exitKeyguardSecurely a6 = null; inKeyguardRestrictedInputMode a7 = null; onDismissSucceeded a8 = null; onDismissError a9 = null; onDismissCancelled a10 = null; onKeyguardExitResult a11 = null; setShowWhenLocked a12 = null; setTurnScreenOn a13 = null; startLockTask a14 = null; stopLockTask a15 = null; isInLockTaskMode a16 = null; lockNow a17 = null; setKeyguardDisabled a18 = null; setKeyguardDisabledFeatures a19 = null; getKeyguardDisabledFeatures a20 = null; setLockTaskPackages a21 = null; getLockTaskPackages a22 = null; setLockTaskFeatures a23 = null; getLockTaskFeatures a24 = null; isLockTaskPermitted a25 = null; setDeviceOwnerLockScreenInfo a26 = null; getDeviceOwnerLockScreenInfo a27 = null; addKeyguardLockedStateListener a28 = null; removeKeyguardLockedStateListener a29 = null; addDeviceLockedStateListener a30 = null; removeDeviceLockedStateListener a31 = null; onKeyguardLockedStateChanged a32 = null; onDeviceLockedStateChanged a33 = null; newKeyguardLock a34 = null; disableKeyguard a35 = null; reenableKeyguard a36 = null; showWhenLocked a37 = null; turnScreenOn a38 = null; KEYGUARD_SERVICE a39 = null; FLAG_SHOW_WHEN_LOCKED a40 = null; FLAG_DISMISS_KEYGUARD a41 = null; FLAG_TURN_SCREEN_ON a42 = null; FLAG_KEEP_SCREEN_ON a43 = null; FLAG_ALLOW_LOCK_WHILE_SCREEN_ON a44 = null; KEYGUARD_DISABLE_FEATURES_NONE a45 = null; KEYGUARD_DISABLE_SECURE_CAMERA a46 = null; KEYGUARD_DISABLE_SECURE_NOTIFICATIONS a47 = null; KEYGUARD_DISABLE_UNREDACTED_NOTIFICATIONS a48 = null; KEYGUARD_DISABLE_TRUST_AGENTS a49 = null; KEYGUARD_DISABLE_FINGERPRINT a50 = null; KEYGUARD_DISABLE_REMOTE_INPUT a51 = null; KEYGUARD_DISABLE_FACE a52 = null; KEYGUARD_DISABLE_IRIS a53 = null; KEYGUARD_DISABLE_BIOMETRICS a54 = null; KEYGUARD_DISABLE_SHORTCUTS_ALL a55 = null; LOCK_TASK_FEATURE_NONE a56 = null; LOCK_TASK_FEATURE_SYSTEM_INFO a57 = null; LOCK_TASK_FEATURE_NOTIFICATIONS a58 = null; LOCK_TASK_FEATURE_HOME a59 = null; LOCK_TASK_FEATURE_OVERVIEW a60 = null; LOCK_TASK_FEATURE_GLOBAL_ACTIONS a61 = null; LOCK_TASK_FEATURE_KEYGUARD a62 = null; LOCK_TASK_FEATURE_BLOCK_ACTIVITY_START_IN_TASK a63 = null; LOCK_TASK_FEATURE_IN_CALL a64 = null; LOCK_TASK_MODE_NONE a65 = null; LOCK_TASK_MODE_LOCKED a66 = null; LOCK_TASK_MODE_PINNED a67 = null; SUBSCRIBE_TO_KEYGUARD_LOCKED_STATE a68 = null; lock a69 = null; unlock a70 = null; locked a71 = null; secure a72 = null; dismiss a73 = null; enable a74 = null; disable a75 = null; android a76 = null; androidx a77 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("KeyguardManager *a0 = nil; DeviceLockManager *a1 = nil; protectedDataAvailable *a2 = nil; isProtectedDataAvailable *a3 = nil; applicationProtectedDataDidBecomeAvailable *a4 = nil; applicationProtectedDataWillBecomeUnavailable *a5 = nil; lock *a6 = nil; keyguard *a7 = nil; foundation *a8 = nil; uikit *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("KeyguardManager *a0 = nil; DeviceLockManager *a1 = nil; protectedDataAvailable *a2 = nil; isProtectedDataAvailable *a3 = nil; applicationProtectedDataDidBecomeAvailable *a4 = nil; applicationProtectedDataWillBecomeUnavailable *a5 = nil; lock *a6 = nil; keyguard *a7 = nil; foundation *a8 = nil; uikit *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("KeyguardManager *a0 = nil; DeviceLockManager *a1 = nil; protectedDataAvailable *a2 = nil; isProtectedDataAvailable *a3 = nil; applicationProtectedDataDidBecomeAvailable *a4 = nil; applicationProtectedDataWillBecomeUnavailable *a5 = nil; lock *a6 = nil; keyguard *a7 = nil; foundation *a8 = nil; uikit *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("KeyguardManager *a0 = nil; DeviceLockManager *a1 = nil; protectedDataAvailable *a2 = nil; isProtectedDataAvailable *a3 = nil; applicationProtectedDataDidBecomeAvailable *a4 = nil; applicationProtectedDataWillBecomeUnavailable *a5 = nil; lock *a6 = nil; keyguard *a7 = nil; foundation *a8 = nil; uikit *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun keyguard390DartCsHtmlPythonConfirm() {
        // v0.1.390 keyguard audit: Dart KeyguardManager stays plain and WakelockPlus dyes as before, C# KeyguardManager stays plain; HTML data-keyguard and keyguard dye as before, Python KeyguardManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "WakelockPlus", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: KeyguardManager = x; var a1: DeviceLockManager = x; var a2: WakelockPlus = x; var a3: lock = x; var a4: keyguard = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: KeyguardManager = x; var a1: DeviceLockManager = x; var a2: WakelockPlus = x; var a3: lock = x; var a4: keyguard = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "WakelockPlus", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: KeyguardManager = x; var a1: DeviceLockManager = x; var a2: WakelockPlus = x; var a3: lock = x; var a4: keyguard = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: KeyguardManager = x; var a1: DeviceLockManager = x; var a2: WakelockPlus = x; var a3: lock = x; var a4: keyguard = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "lock", "null", "null", "null", "null", "bool", "true"),
            keywords("KeyguardManager a0 = null; DeviceLockManager a1 = null; LockApplicationAsync a2 = null; lock a3 = null; keyguard a4 = null; windows a5 = null; system a6 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("KeyguardManager a0 = null; DeviceLockManager a1 = null; LockApplicationAsync a2 = null; lock a3 = null; keyguard a4 = null; windows a5 = null; system a6 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "lock", "null", "null", "null", "null", "bool", "true"),
            keywords("KeyguardManager a0 = null; DeviceLockManager a1 = null; LockApplicationAsync a2 = null; lock a3 = null; keyguard a4 = null; windows a5 = null; system a6 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("KeyguardManager a0 = null; DeviceLockManager a1 = null; LockApplicationAsync a2 = null; lock a3 = null; keyguard a4 = null; windows a5 = null; system a6 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-keyguard", "keyguard", "</div", "<script", "</script"),
            keywords("<div data-keyguard=\"app\" keyguard=\"x\"></div><script>const a = keyguard;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-keyguard=\"app\" keyguard=\"x\"></div><script>const a = keyguard;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-keyguard", "keyguard", "</div", "<script", "</script"),
            keywords("<div data-keyguard=\"app\" keyguard=\"x\"></div><script>const a = keyguard;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-keyguard=\"app\" keyguard=\"x\"></div><script>const a = keyguard;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = KeyguardManager\nb = DeviceLockManager\nc = KeyguardDismissCallback\nd = lock\ne = keyguard\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = KeyguardManager\nb = DeviceLockManager\nc = KeyguardDismissCallback\nd = lock\ne = keyguard\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = KeyguardManager\nb = DeviceLockManager\nc = KeyguardDismissCallback\nd = lock\ne = keyguard\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = KeyguardManager\nb = DeviceLockManager\nc = KeyguardDismissCallback\nd = lock\ne = keyguard\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: KeyguardManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: KeyguardManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 390\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 390\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 390\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 390\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = KeyguardManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = KeyguardManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 390; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 390; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 390\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 390\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 390\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 390\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 390; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 390; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 390; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 390; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: KeyguardManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: KeyguardManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 390\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 390\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 390\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 390\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = KeyguardManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = KeyguardManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 390; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 390; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 390\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 390\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 390\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 390\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 390; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 390; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 390; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 390; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("LockManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("LockManager true", SyntaxLanguage.PLAIN)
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
            keywords("LockManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("LockManager true", SyntaxLanguage.PLAIN)
        )
    }
}
