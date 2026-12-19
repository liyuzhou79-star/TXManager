package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguagePrivateSpaceTest: privatespace audit tests
 * in v0.1.393 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class). */
class SyntaxLanguagePrivateSpaceTest {

    @Test
    fun privatespace393KotlinJavaScala() {
        // v0.1.393 privatespace audit: Kotlin PrivateSpace and isPrivateSpace, Java PrivateSpace, Scala PrivateSpace, UserManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "UserManager", "val", "CrossProfileApps", "val", "LauncherApps", "val", "BiometricPrompt", "val", "BiometricManager", "val", "KeyguardManager", "val", "isPrivateProfile", "val", "isCloneProfile", "val", "PrivateSpace", "val", "PrivateProfile", "val", "CloneProfile", "val", "AppClone", "val", "DualApp", "val", "TwinApp", "val", "SecondSpace", "val", "AppLock", "val", "AppLocker", "val", "ApplicationLock", "val", "PrivateSpaceManager", "val", "CloneManager", "val", "DualAppManager", "val", "AppLockManager", "val", "ParallelSpace", "val", "DualSpace", "val", "AppTwin", "val", "CloneUser", "val", "PrivateUser", "val", "PrivateProfileManager", "val", "CloneProfileManager", "val", "AppLockInfo", "val", "CloneAppInfo", "val", "DualAppInfo", "val", "PrivateSpaceSettings", "val", "AppLockSettings", "val", "val", "val", "private", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: UserManager = x; val a1: CrossProfileApps = x; val a2: LauncherApps = x; val a3: BiometricPrompt = x; val a4: BiometricManager = x; val a5: KeyguardManager = x; val a6: isPrivateProfile = x; val a7: isCloneProfile = x; val a8: PrivateSpace = x; val a9: PrivateProfile = x; val a10: CloneProfile = x; val a11: AppClone = x; val a12: DualApp = x; val a13: TwinApp = x; val a14: SecondSpace = x; val a15: AppLock = x; val a16: AppLocker = x; val a17: ApplicationLock = x; val a18: PrivateSpaceManager = x; val a19: CloneManager = x; val a20: DualAppManager = x; val a21: AppLockManager = x; val a22: ParallelSpace = x; val a23: DualSpace = x; val a24: AppTwin = x; val a25: CloneUser = x; val a26: PrivateUser = x; val a27: PrivateProfileManager = x; val a28: CloneProfileManager = x; val a29: AppLockInfo = x; val a30: CloneAppInfo = x; val a31: DualAppInfo = x; val a32: PrivateSpaceSettings = x; val a33: AppLockSettings = x; val a34: lock = x; val a35: clone = x; val a36: private = x; val a37: applock = x; val a38: dualapp = x; val a39: android = x; val a40: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: UserManager = x; val a1: CrossProfileApps = x; val a2: LauncherApps = x; val a3: BiometricPrompt = x; val a4: BiometricManager = x; val a5: KeyguardManager = x; val a6: isPrivateProfile = x; val a7: isCloneProfile = x; val a8: PrivateSpace = x; val a9: PrivateProfile = x; val a10: CloneProfile = x; val a11: AppClone = x; val a12: DualApp = x; val a13: TwinApp = x; val a14: SecondSpace = x; val a15: AppLock = x; val a16: AppLocker = x; val a17: ApplicationLock = x; val a18: PrivateSpaceManager = x; val a19: CloneManager = x; val a20: DualAppManager = x; val a21: AppLockManager = x; val a22: ParallelSpace = x; val a23: DualSpace = x; val a24: AppTwin = x; val a25: CloneUser = x; val a26: PrivateUser = x; val a27: PrivateProfileManager = x; val a28: CloneProfileManager = x; val a29: AppLockInfo = x; val a30: CloneAppInfo = x; val a31: DualAppInfo = x; val a32: PrivateSpaceSettings = x; val a33: AppLockSettings = x; val a34: lock = x; val a35: clone = x; val a36: private = x; val a37: applock = x; val a38: dualapp = x; val a39: android = x; val a40: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "canInteractAcrossProfiles", "val", "canRequestInteractAcrossProfiles", "val", "createRequestInteractAcrossProfilesIntent", "val", "getTargetUserProfiles", "val", "isQuietModeEnabled", "val", "requestQuietModeEnabled", "val", "FLAG_PRIVATE_PROFILE", "val", "FLAG_CLONE_PROFILE", "val", "USER_TYPE_PROFILE_PRIVATE", "val", "USER_TYPE_PROFILE_CLONE", "val", "isDeviceLocked", "val", "isKeyguardLocked", "val", "isPrivateSpace", "val", "getPrivateProfile", "val", "createPrivateProfile", "val", "createCloneProfile", "val", "getCloneProfile", "val", "isCloneUser", "val", "isPrivateUser", "val", "canAddPrivateProfile", "val", "hasPrivateProfile", "val", "hasCloneProfile", "val", "canAddCloneProfile", "val", "getLauncherUserInfo", "val", "canAuthenticate", "val", "isAppClone", "val", "isClonedApp", "val", "getClonedApps", "val", "cloneApp", "val", "lockApp", "val", "unlockApp", "val", "isAppLocked", "val", "setAppLocked", "val", "enableAppLock", "val", "disableAppLock", "val", "setQuietModeEnabled", "val", "isPrivateSpaceEnabled", "val", "enablePrivateSpace", "val", "disablePrivateSpace", "val", "lockPrivateSpace", "val", "unlockPrivateSpace", "val", "isPrivateSpaceLocked", "val", "getCloneUserId", "val", "isCloneApp", "val", "installCloneApp", "val", "uninstallCloneApp", "val", "isDualApp", "val", "getDualApps", "val", "setAppLockEnabled", "val", "isAppLockEnabled", "val", "getLockedApps", "val", "addLockedApp", "val", "removeLockedApp", "val", "ACTION_PRIVATE_SPACE_SETTINGS", "val", "PRIVATE_SPACE_SETTINGS", "val", "DISALLOW_ADD_CLONE_PROFILE", "val", "DISALLOW_ADD_PRIVATE_PROFILE", "val", "ACTION_CLONE_PROFILE_ADDED", "val", "ACTION_PRIVATE_PROFILE_ADDED", "val", "EXTRA_PRIVATE_PROFILE", "val", "EXTRA_CLONE_PROFILE", "val", "val", "val", "private", "val", "val", "val", "true"),
            keywords("val a0: canInteractAcrossProfiles = x; val a1: canRequestInteractAcrossProfiles = x; val a2: createRequestInteractAcrossProfilesIntent = x; val a3: getTargetUserProfiles = x; val a4: isQuietModeEnabled = x; val a5: requestQuietModeEnabled = x; val a6: FLAG_PRIVATE_PROFILE = x; val a7: FLAG_CLONE_PROFILE = x; val a8: USER_TYPE_PROFILE_PRIVATE = x; val a9: USER_TYPE_PROFILE_CLONE = x; val a10: isDeviceLocked = x; val a11: isKeyguardLocked = x; val a12: isPrivateSpace = x; val a13: getPrivateProfile = x; val a14: createPrivateProfile = x; val a15: createCloneProfile = x; val a16: getCloneProfile = x; val a17: isCloneUser = x; val a18: isPrivateUser = x; val a19: canAddPrivateProfile = x; val a20: hasPrivateProfile = x; val a21: hasCloneProfile = x; val a22: canAddCloneProfile = x; val a23: getLauncherUserInfo = x; val a24: canAuthenticate = x; val a25: isAppClone = x; val a26: isClonedApp = x; val a27: getClonedApps = x; val a28: cloneApp = x; val a29: lockApp = x; val a30: unlockApp = x; val a31: isAppLocked = x; val a32: setAppLocked = x; val a33: enableAppLock = x; val a34: disableAppLock = x; val a35: setQuietModeEnabled = x; val a36: isPrivateSpaceEnabled = x; val a37: enablePrivateSpace = x; val a38: disablePrivateSpace = x; val a39: lockPrivateSpace = x; val a40: unlockPrivateSpace = x; val a41: isPrivateSpaceLocked = x; val a42: getCloneUserId = x; val a43: isCloneApp = x; val a44: installCloneApp = x; val a45: uninstallCloneApp = x; val a46: isDualApp = x; val a47: getDualApps = x; val a48: setAppLockEnabled = x; val a49: isAppLockEnabled = x; val a50: getLockedApps = x; val a51: addLockedApp = x; val a52: removeLockedApp = x; val a53: ACTION_PRIVATE_SPACE_SETTINGS = x; val a54: PRIVATE_SPACE_SETTINGS = x; val a55: DISALLOW_ADD_CLONE_PROFILE = x; val a56: DISALLOW_ADD_PRIVATE_PROFILE = x; val a57: ACTION_CLONE_PROFILE_ADDED = x; val a58: ACTION_PRIVATE_PROFILE_ADDED = x; val a59: EXTRA_PRIVATE_PROFILE = x; val a60: EXTRA_CLONE_PROFILE = x; val a61: lock = x; val a62: clone = x; val a63: private = x; val a64: android = x; val a65: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: canInteractAcrossProfiles = x; val a1: canRequestInteractAcrossProfiles = x; val a2: createRequestInteractAcrossProfilesIntent = x; val a3: getTargetUserProfiles = x; val a4: isQuietModeEnabled = x; val a5: requestQuietModeEnabled = x; val a6: FLAG_PRIVATE_PROFILE = x; val a7: FLAG_CLONE_PROFILE = x; val a8: USER_TYPE_PROFILE_PRIVATE = x; val a9: USER_TYPE_PROFILE_CLONE = x; val a10: isDeviceLocked = x; val a11: isKeyguardLocked = x; val a12: isPrivateSpace = x; val a13: getPrivateProfile = x; val a14: createPrivateProfile = x; val a15: createCloneProfile = x; val a16: getCloneProfile = x; val a17: isCloneUser = x; val a18: isPrivateUser = x; val a19: canAddPrivateProfile = x; val a20: hasPrivateProfile = x; val a21: hasCloneProfile = x; val a22: canAddCloneProfile = x; val a23: getLauncherUserInfo = x; val a24: canAuthenticate = x; val a25: isAppClone = x; val a26: isClonedApp = x; val a27: getClonedApps = x; val a28: cloneApp = x; val a29: lockApp = x; val a30: unlockApp = x; val a31: isAppLocked = x; val a32: setAppLocked = x; val a33: enableAppLock = x; val a34: disableAppLock = x; val a35: setQuietModeEnabled = x; val a36: isPrivateSpaceEnabled = x; val a37: enablePrivateSpace = x; val a38: disablePrivateSpace = x; val a39: lockPrivateSpace = x; val a40: unlockPrivateSpace = x; val a41: isPrivateSpaceLocked = x; val a42: getCloneUserId = x; val a43: isCloneApp = x; val a44: installCloneApp = x; val a45: uninstallCloneApp = x; val a46: isDualApp = x; val a47: getDualApps = x; val a48: setAppLockEnabled = x; val a49: isAppLockEnabled = x; val a50: getLockedApps = x; val a51: addLockedApp = x; val a52: removeLockedApp = x; val a53: ACTION_PRIVATE_SPACE_SETTINGS = x; val a54: PRIVATE_SPACE_SETTINGS = x; val a55: DISALLOW_ADD_CLONE_PROFILE = x; val a56: DISALLOW_ADD_PRIVATE_PROFILE = x; val a57: ACTION_CLONE_PROFILE_ADDED = x; val a58: ACTION_PRIVATE_PROFILE_ADDED = x; val a59: EXTRA_PRIVATE_PROFILE = x; val a60: EXTRA_CLONE_PROFILE = x; val a61: lock = x; val a62: clone = x; val a63: private = x; val a64: android = x; val a65: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("UserManager", "null", "CrossProfileApps", "null", "LauncherApps", "null", "BiometricPrompt", "null", "BiometricManager", "null", "KeyguardManager", "null", "isPrivateProfile", "null", "isCloneProfile", "null", "PrivateSpace", "null", "PrivateProfile", "null", "CloneProfile", "null", "AppClone", "null", "DualApp", "null", "TwinApp", "null", "SecondSpace", "null", "AppLock", "null", "AppLocker", "null", "ApplicationLock", "null", "PrivateSpaceManager", "null", "CloneManager", "null", "DualAppManager", "null", "AppLockManager", "null", "ParallelSpace", "null", "DualSpace", "null", "AppTwin", "null", "CloneUser", "null", "PrivateUser", "null", "PrivateProfileManager", "null", "CloneProfileManager", "null", "AppLockInfo", "null", "CloneAppInfo", "null", "DualAppInfo", "null", "PrivateSpaceSettings", "null", "AppLockSettings", "null", "null", "null", "private", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("UserManager a0 = null; CrossProfileApps a1 = null; LauncherApps a2 = null; BiometricPrompt a3 = null; BiometricManager a4 = null; KeyguardManager a5 = null; isPrivateProfile a6 = null; isCloneProfile a7 = null; PrivateSpace a8 = null; PrivateProfile a9 = null; CloneProfile a10 = null; AppClone a11 = null; DualApp a12 = null; TwinApp a13 = null; SecondSpace a14 = null; AppLock a15 = null; AppLocker a16 = null; ApplicationLock a17 = null; PrivateSpaceManager a18 = null; CloneManager a19 = null; DualAppManager a20 = null; AppLockManager a21 = null; ParallelSpace a22 = null; DualSpace a23 = null; AppTwin a24 = null; CloneUser a25 = null; PrivateUser a26 = null; PrivateProfileManager a27 = null; CloneProfileManager a28 = null; AppLockInfo a29 = null; CloneAppInfo a30 = null; DualAppInfo a31 = null; PrivateSpaceSettings a32 = null; AppLockSettings a33 = null; lock a34 = null; clone a35 = null; private a36 = null; applock a37 = null; dualapp a38 = null; android a39 = null; androidx a40 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("UserManager a0 = null; CrossProfileApps a1 = null; LauncherApps a2 = null; BiometricPrompt a3 = null; BiometricManager a4 = null; KeyguardManager a5 = null; isPrivateProfile a6 = null; isCloneProfile a7 = null; PrivateSpace a8 = null; PrivateProfile a9 = null; CloneProfile a10 = null; AppClone a11 = null; DualApp a12 = null; TwinApp a13 = null; SecondSpace a14 = null; AppLock a15 = null; AppLocker a16 = null; ApplicationLock a17 = null; PrivateSpaceManager a18 = null; CloneManager a19 = null; DualAppManager a20 = null; AppLockManager a21 = null; ParallelSpace a22 = null; DualSpace a23 = null; AppTwin a24 = null; CloneUser a25 = null; PrivateUser a26 = null; PrivateProfileManager a27 = null; CloneProfileManager a28 = null; AppLockInfo a29 = null; CloneAppInfo a30 = null; DualAppInfo a31 = null; PrivateSpaceSettings a32 = null; AppLockSettings a33 = null; lock a34 = null; clone a35 = null; private a36 = null; applock a37 = null; dualapp a38 = null; android a39 = null; androidx a40 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("canInteractAcrossProfiles", "null", "canRequestInteractAcrossProfiles", "null", "createRequestInteractAcrossProfilesIntent", "null", "getTargetUserProfiles", "null", "isQuietModeEnabled", "null", "requestQuietModeEnabled", "null", "FLAG_PRIVATE_PROFILE", "null", "FLAG_CLONE_PROFILE", "null", "USER_TYPE_PROFILE_PRIVATE", "null", "USER_TYPE_PROFILE_CLONE", "null", "isDeviceLocked", "null", "isKeyguardLocked", "null", "isPrivateSpace", "null", "getPrivateProfile", "null", "createPrivateProfile", "null", "createCloneProfile", "null", "getCloneProfile", "null", "isCloneUser", "null", "isPrivateUser", "null", "canAddPrivateProfile", "null", "hasPrivateProfile", "null", "hasCloneProfile", "null", "canAddCloneProfile", "null", "getLauncherUserInfo", "null", "canAuthenticate", "null", "isAppClone", "null", "isClonedApp", "null", "getClonedApps", "null", "cloneApp", "null", "lockApp", "null", "unlockApp", "null", "isAppLocked", "null", "setAppLocked", "null", "enableAppLock", "null", "disableAppLock", "null", "setQuietModeEnabled", "null", "isPrivateSpaceEnabled", "null", "enablePrivateSpace", "null", "disablePrivateSpace", "null", "lockPrivateSpace", "null", "unlockPrivateSpace", "null", "isPrivateSpaceLocked", "null", "getCloneUserId", "null", "isCloneApp", "null", "installCloneApp", "null", "uninstallCloneApp", "null", "isDualApp", "null", "getDualApps", "null", "setAppLockEnabled", "null", "isAppLockEnabled", "null", "getLockedApps", "null", "addLockedApp", "null", "removeLockedApp", "null", "ACTION_PRIVATE_SPACE_SETTINGS", "null", "PRIVATE_SPACE_SETTINGS", "null", "DISALLOW_ADD_CLONE_PROFILE", "null", "DISALLOW_ADD_PRIVATE_PROFILE", "null", "ACTION_CLONE_PROFILE_ADDED", "null", "ACTION_PRIVATE_PROFILE_ADDED", "null", "EXTRA_PRIVATE_PROFILE", "null", "EXTRA_CLONE_PROFILE", "null", "null", "null", "private", "null", "null", "null", "boolean", "true"),
            keywords("canInteractAcrossProfiles a0 = null; canRequestInteractAcrossProfiles a1 = null; createRequestInteractAcrossProfilesIntent a2 = null; getTargetUserProfiles a3 = null; isQuietModeEnabled a4 = null; requestQuietModeEnabled a5 = null; FLAG_PRIVATE_PROFILE a6 = null; FLAG_CLONE_PROFILE a7 = null; USER_TYPE_PROFILE_PRIVATE a8 = null; USER_TYPE_PROFILE_CLONE a9 = null; isDeviceLocked a10 = null; isKeyguardLocked a11 = null; isPrivateSpace a12 = null; getPrivateProfile a13 = null; createPrivateProfile a14 = null; createCloneProfile a15 = null; getCloneProfile a16 = null; isCloneUser a17 = null; isPrivateUser a18 = null; canAddPrivateProfile a19 = null; hasPrivateProfile a20 = null; hasCloneProfile a21 = null; canAddCloneProfile a22 = null; getLauncherUserInfo a23 = null; canAuthenticate a24 = null; isAppClone a25 = null; isClonedApp a26 = null; getClonedApps a27 = null; cloneApp a28 = null; lockApp a29 = null; unlockApp a30 = null; isAppLocked a31 = null; setAppLocked a32 = null; enableAppLock a33 = null; disableAppLock a34 = null; setQuietModeEnabled a35 = null; isPrivateSpaceEnabled a36 = null; enablePrivateSpace a37 = null; disablePrivateSpace a38 = null; lockPrivateSpace a39 = null; unlockPrivateSpace a40 = null; isPrivateSpaceLocked a41 = null; getCloneUserId a42 = null; isCloneApp a43 = null; installCloneApp a44 = null; uninstallCloneApp a45 = null; isDualApp a46 = null; getDualApps a47 = null; setAppLockEnabled a48 = null; isAppLockEnabled a49 = null; getLockedApps a50 = null; addLockedApp a51 = null; removeLockedApp a52 = null; ACTION_PRIVATE_SPACE_SETTINGS a53 = null; PRIVATE_SPACE_SETTINGS a54 = null; DISALLOW_ADD_CLONE_PROFILE a55 = null; DISALLOW_ADD_PRIVATE_PROFILE a56 = null; ACTION_CLONE_PROFILE_ADDED a57 = null; ACTION_PRIVATE_PROFILE_ADDED a58 = null; EXTRA_PRIVATE_PROFILE a59 = null; EXTRA_CLONE_PROFILE a60 = null; lock a61 = null; clone a62 = null; private a63 = null; android a64 = null; androidx a65 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("canInteractAcrossProfiles a0 = null; canRequestInteractAcrossProfiles a1 = null; createRequestInteractAcrossProfilesIntent a2 = null; getTargetUserProfiles a3 = null; isQuietModeEnabled a4 = null; requestQuietModeEnabled a5 = null; FLAG_PRIVATE_PROFILE a6 = null; FLAG_CLONE_PROFILE a7 = null; USER_TYPE_PROFILE_PRIVATE a8 = null; USER_TYPE_PROFILE_CLONE a9 = null; isDeviceLocked a10 = null; isKeyguardLocked a11 = null; isPrivateSpace a12 = null; getPrivateProfile a13 = null; createPrivateProfile a14 = null; createCloneProfile a15 = null; getCloneProfile a16 = null; isCloneUser a17 = null; isPrivateUser a18 = null; canAddPrivateProfile a19 = null; hasPrivateProfile a20 = null; hasCloneProfile a21 = null; canAddCloneProfile a22 = null; getLauncherUserInfo a23 = null; canAuthenticate a24 = null; isAppClone a25 = null; isClonedApp a26 = null; getClonedApps a27 = null; cloneApp a28 = null; lockApp a29 = null; unlockApp a30 = null; isAppLocked a31 = null; setAppLocked a32 = null; enableAppLock a33 = null; disableAppLock a34 = null; setQuietModeEnabled a35 = null; isPrivateSpaceEnabled a36 = null; enablePrivateSpace a37 = null; disablePrivateSpace a38 = null; lockPrivateSpace a39 = null; unlockPrivateSpace a40 = null; isPrivateSpaceLocked a41 = null; getCloneUserId a42 = null; isCloneApp a43 = null; installCloneApp a44 = null; uninstallCloneApp a45 = null; isDualApp a46 = null; getDualApps a47 = null; setAppLockEnabled a48 = null; isAppLockEnabled a49 = null; getLockedApps a50 = null; addLockedApp a51 = null; removeLockedApp a52 = null; ACTION_PRIVATE_SPACE_SETTINGS a53 = null; PRIVATE_SPACE_SETTINGS a54 = null; DISALLOW_ADD_CLONE_PROFILE a55 = null; DISALLOW_ADD_PRIVATE_PROFILE a56 = null; ACTION_CLONE_PROFILE_ADDED a57 = null; ACTION_PRIVATE_PROFILE_ADDED a58 = null; EXTRA_PRIVATE_PROFILE a59 = null; EXTRA_CLONE_PROFILE a60 = null; lock a61 = null; clone a62 = null; private a63 = null; android a64 = null; androidx a65 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "UserManager", "null", "val", "CrossProfileApps", "null", "val", "LauncherApps", "null", "val", "BiometricPrompt", "null", "val", "BiometricManager", "null", "val", "KeyguardManager", "null", "val", "isPrivateProfile", "null", "val", "isCloneProfile", "null", "val", "PrivateSpace", "null", "val", "PrivateProfile", "null", "val", "CloneProfile", "null", "val", "AppClone", "null", "val", "DualApp", "null", "val", "TwinApp", "null", "val", "SecondSpace", "null", "val", "AppLock", "null", "val", "AppLocker", "null", "val", "ApplicationLock", "null", "val", "PrivateSpaceManager", "null", "val", "CloneManager", "null", "val", "DualAppManager", "null", "val", "AppLockManager", "null", "val", "ParallelSpace", "null", "val", "DualSpace", "null", "val", "AppTwin", "null", "val", "CloneUser", "null", "val", "PrivateUser", "null", "val", "PrivateProfileManager", "null", "val", "CloneProfileManager", "null", "val", "AppLockInfo", "null", "val", "CloneAppInfo", "null", "val", "DualAppInfo", "null", "val", "PrivateSpaceSettings", "null", "val", "AppLockSettings", "null", "val", "null", "val", "null", "val", "private", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: UserManager = null; val a1: CrossProfileApps = null; val a2: LauncherApps = null; val a3: BiometricPrompt = null; val a4: BiometricManager = null; val a5: KeyguardManager = null; val a6: isPrivateProfile = null; val a7: isCloneProfile = null; val a8: PrivateSpace = null; val a9: PrivateProfile = null; val a10: CloneProfile = null; val a11: AppClone = null; val a12: DualApp = null; val a13: TwinApp = null; val a14: SecondSpace = null; val a15: AppLock = null; val a16: AppLocker = null; val a17: ApplicationLock = null; val a18: PrivateSpaceManager = null; val a19: CloneManager = null; val a20: DualAppManager = null; val a21: AppLockManager = null; val a22: ParallelSpace = null; val a23: DualSpace = null; val a24: AppTwin = null; val a25: CloneUser = null; val a26: PrivateUser = null; val a27: PrivateProfileManager = null; val a28: CloneProfileManager = null; val a29: AppLockInfo = null; val a30: CloneAppInfo = null; val a31: DualAppInfo = null; val a32: PrivateSpaceSettings = null; val a33: AppLockSettings = null; val a34: lock = null; val a35: clone = null; val a36: private = null; val a37: applock = null; val a38: dualapp = null; val a39: android = null; val a40: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: UserManager = null; val a1: CrossProfileApps = null; val a2: LauncherApps = null; val a3: BiometricPrompt = null; val a4: BiometricManager = null; val a5: KeyguardManager = null; val a6: isPrivateProfile = null; val a7: isCloneProfile = null; val a8: PrivateSpace = null; val a9: PrivateProfile = null; val a10: CloneProfile = null; val a11: AppClone = null; val a12: DualApp = null; val a13: TwinApp = null; val a14: SecondSpace = null; val a15: AppLock = null; val a16: AppLocker = null; val a17: ApplicationLock = null; val a18: PrivateSpaceManager = null; val a19: CloneManager = null; val a20: DualAppManager = null; val a21: AppLockManager = null; val a22: ParallelSpace = null; val a23: DualSpace = null; val a24: AppTwin = null; val a25: CloneUser = null; val a26: PrivateUser = null; val a27: PrivateProfileManager = null; val a28: CloneProfileManager = null; val a29: AppLockInfo = null; val a30: CloneAppInfo = null; val a31: DualAppInfo = null; val a32: PrivateSpaceSettings = null; val a33: AppLockSettings = null; val a34: lock = null; val a35: clone = null; val a36: private = null; val a37: applock = null; val a38: dualapp = null; val a39: android = null; val a40: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "canInteractAcrossProfiles", "null", "val", "canRequestInteractAcrossProfiles", "null", "val", "createRequestInteractAcrossProfilesIntent", "null", "val", "getTargetUserProfiles", "null", "val", "isQuietModeEnabled", "null", "val", "requestQuietModeEnabled", "null", "val", "FLAG_PRIVATE_PROFILE", "null", "val", "FLAG_CLONE_PROFILE", "null", "val", "USER_TYPE_PROFILE_PRIVATE", "null", "val", "USER_TYPE_PROFILE_CLONE", "null", "val", "isDeviceLocked", "null", "val", "isKeyguardLocked", "null", "val", "isPrivateSpace", "null", "val", "getPrivateProfile", "null", "val", "createPrivateProfile", "null", "val", "createCloneProfile", "null", "val", "getCloneProfile", "null", "val", "isCloneUser", "null", "val", "isPrivateUser", "null", "val", "canAddPrivateProfile", "null", "val", "hasPrivateProfile", "null", "val", "hasCloneProfile", "null", "val", "canAddCloneProfile", "null", "val", "getLauncherUserInfo", "null", "val", "canAuthenticate", "null", "val", "isAppClone", "null", "val", "isClonedApp", "null", "val", "getClonedApps", "null", "val", "cloneApp", "null", "val", "lockApp", "null", "val", "unlockApp", "null", "val", "isAppLocked", "null", "val", "setAppLocked", "null", "val", "enableAppLock", "null", "val", "disableAppLock", "null", "val", "setQuietModeEnabled", "null", "val", "isPrivateSpaceEnabled", "null", "val", "enablePrivateSpace", "null", "val", "disablePrivateSpace", "null", "val", "lockPrivateSpace", "null", "val", "unlockPrivateSpace", "null", "val", "isPrivateSpaceLocked", "null", "val", "getCloneUserId", "null", "val", "isCloneApp", "null", "val", "installCloneApp", "null", "val", "uninstallCloneApp", "null", "val", "isDualApp", "null", "val", "getDualApps", "null", "val", "setAppLockEnabled", "null", "val", "isAppLockEnabled", "null", "val", "getLockedApps", "null", "val", "addLockedApp", "null", "val", "removeLockedApp", "null", "val", "ACTION_PRIVATE_SPACE_SETTINGS", "null", "val", "PRIVATE_SPACE_SETTINGS", "null", "val", "DISALLOW_ADD_CLONE_PROFILE", "null", "val", "DISALLOW_ADD_PRIVATE_PROFILE", "null", "val", "ACTION_CLONE_PROFILE_ADDED", "null", "val", "ACTION_PRIVATE_PROFILE_ADDED", "null", "val", "EXTRA_PRIVATE_PROFILE", "null", "val", "EXTRA_CLONE_PROFILE", "null", "val", "null", "val", "null", "val", "private", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: canInteractAcrossProfiles = null; val a1: canRequestInteractAcrossProfiles = null; val a2: createRequestInteractAcrossProfilesIntent = null; val a3: getTargetUserProfiles = null; val a4: isQuietModeEnabled = null; val a5: requestQuietModeEnabled = null; val a6: FLAG_PRIVATE_PROFILE = null; val a7: FLAG_CLONE_PROFILE = null; val a8: USER_TYPE_PROFILE_PRIVATE = null; val a9: USER_TYPE_PROFILE_CLONE = null; val a10: isDeviceLocked = null; val a11: isKeyguardLocked = null; val a12: isPrivateSpace = null; val a13: getPrivateProfile = null; val a14: createPrivateProfile = null; val a15: createCloneProfile = null; val a16: getCloneProfile = null; val a17: isCloneUser = null; val a18: isPrivateUser = null; val a19: canAddPrivateProfile = null; val a20: hasPrivateProfile = null; val a21: hasCloneProfile = null; val a22: canAddCloneProfile = null; val a23: getLauncherUserInfo = null; val a24: canAuthenticate = null; val a25: isAppClone = null; val a26: isClonedApp = null; val a27: getClonedApps = null; val a28: cloneApp = null; val a29: lockApp = null; val a30: unlockApp = null; val a31: isAppLocked = null; val a32: setAppLocked = null; val a33: enableAppLock = null; val a34: disableAppLock = null; val a35: setQuietModeEnabled = null; val a36: isPrivateSpaceEnabled = null; val a37: enablePrivateSpace = null; val a38: disablePrivateSpace = null; val a39: lockPrivateSpace = null; val a40: unlockPrivateSpace = null; val a41: isPrivateSpaceLocked = null; val a42: getCloneUserId = null; val a43: isCloneApp = null; val a44: installCloneApp = null; val a45: uninstallCloneApp = null; val a46: isDualApp = null; val a47: getDualApps = null; val a48: setAppLockEnabled = null; val a49: isAppLockEnabled = null; val a50: getLockedApps = null; val a51: addLockedApp = null; val a52: removeLockedApp = null; val a53: ACTION_PRIVATE_SPACE_SETTINGS = null; val a54: PRIVATE_SPACE_SETTINGS = null; val a55: DISALLOW_ADD_CLONE_PROFILE = null; val a56: DISALLOW_ADD_PRIVATE_PROFILE = null; val a57: ACTION_CLONE_PROFILE_ADDED = null; val a58: ACTION_PRIVATE_PROFILE_ADDED = null; val a59: EXTRA_PRIVATE_PROFILE = null; val a60: EXTRA_CLONE_PROFILE = null; val a61: lock = null; val a62: clone = null; val a63: private = null; val a64: android = null; val a65: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: canInteractAcrossProfiles = null; val a1: canRequestInteractAcrossProfiles = null; val a2: createRequestInteractAcrossProfilesIntent = null; val a3: getTargetUserProfiles = null; val a4: isQuietModeEnabled = null; val a5: requestQuietModeEnabled = null; val a6: FLAG_PRIVATE_PROFILE = null; val a7: FLAG_CLONE_PROFILE = null; val a8: USER_TYPE_PROFILE_PRIVATE = null; val a9: USER_TYPE_PROFILE_CLONE = null; val a10: isDeviceLocked = null; val a11: isKeyguardLocked = null; val a12: isPrivateSpace = null; val a13: getPrivateProfile = null; val a14: createPrivateProfile = null; val a15: createCloneProfile = null; val a16: getCloneProfile = null; val a17: isCloneUser = null; val a18: isPrivateUser = null; val a19: canAddPrivateProfile = null; val a20: hasPrivateProfile = null; val a21: hasCloneProfile = null; val a22: canAddCloneProfile = null; val a23: getLauncherUserInfo = null; val a24: canAuthenticate = null; val a25: isAppClone = null; val a26: isClonedApp = null; val a27: getClonedApps = null; val a28: cloneApp = null; val a29: lockApp = null; val a30: unlockApp = null; val a31: isAppLocked = null; val a32: setAppLocked = null; val a33: enableAppLock = null; val a34: disableAppLock = null; val a35: setQuietModeEnabled = null; val a36: isPrivateSpaceEnabled = null; val a37: enablePrivateSpace = null; val a38: disablePrivateSpace = null; val a39: lockPrivateSpace = null; val a40: unlockPrivateSpace = null; val a41: isPrivateSpaceLocked = null; val a42: getCloneUserId = null; val a43: isCloneApp = null; val a44: installCloneApp = null; val a45: uninstallCloneApp = null; val a46: isDualApp = null; val a47: getDualApps = null; val a48: setAppLockEnabled = null; val a49: isAppLockEnabled = null; val a50: getLockedApps = null; val a51: addLockedApp = null; val a52: removeLockedApp = null; val a53: ACTION_PRIVATE_SPACE_SETTINGS = null; val a54: PRIVATE_SPACE_SETTINGS = null; val a55: DISALLOW_ADD_CLONE_PROFILE = null; val a56: DISALLOW_ADD_PRIVATE_PROFILE = null; val a57: ACTION_CLONE_PROFILE_ADDED = null; val a58: ACTION_PRIVATE_PROFILE_ADDED = null; val a59: EXTRA_PRIVATE_PROFILE = null; val a60: EXTRA_CLONE_PROFILE = null; val a61: lock = null; val a62: clone = null; val a63: private = null; val a64: android = null; val a65: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun privatespace393JsSwiftGroovyObjc() {
        // v0.1.393 privatespace audit: JS window dyes as before and PrivateSpace stays plain, Swift PrivateSpace stays plain, Groovy PrivateSpace dyes, ObjC PrivateSpace stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "private", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = PrivateSpace; const a1 = AppLock; const a2 = DualApp; const a3 = CloneProfile; const a4 = lock; const a5 = clone; const a6 = private; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PrivateSpace; const a1 = AppLock; const a2 = DualApp; const a3 = CloneProfile; const a4 = lock; const a5 = clone; const a6 = private; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "private", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = PrivateSpace; const a1 = AppLock; const a2 = DualApp; const a3 = CloneProfile; const a4 = lock; const a5 = clone; const a6 = private; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PrivateSpace; const a1 = AppLock; const a2 = DualApp; const a3 = CloneProfile; const a4 = lock; const a5 = clone; const a6 = private; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "private", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: PrivateSpace = x; let a1: AppLock = x; let a2: DualApp = x; let a3: CloneProfile = x; let a4: lock = x; let a5: clone = x; let a6: private = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PrivateSpace = x; let a1: AppLock = x; let a2: DualApp = x; let a3: CloneProfile = x; let a4: lock = x; let a5: clone = x; let a6: private = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "private", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: PrivateSpace = x; let a1: AppLock = x; let a2: DualApp = x; let a3: CloneProfile = x; let a4: lock = x; let a5: clone = x; let a6: private = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PrivateSpace = x; let a1: AppLock = x; let a2: DualApp = x; let a3: CloneProfile = x; let a4: lock = x; let a5: clone = x; let a6: private = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "LAContext", "var", "var", "var", "var", "var", "private", "var", "var", "let", "true"),
            keywords("var a0: PrivateSpace = x; var a1: AppLock = x; var a2: LAContext = x; var a3: LocalAuthentication = x; var a4: evaluatePolicy = x; var a5: lock = x; var a6: clone = x; var a7: private = x; var a8: foundation = x; var a9: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PrivateSpace = x; var a1: AppLock = x; var a2: LAContext = x; var a3: LocalAuthentication = x; var a4: evaluatePolicy = x; var a5: lock = x; var a6: clone = x; var a7: private = x; var a8: foundation = x; var a9: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "LAContext", "var", "var", "var", "var", "var", "private", "var", "var", "let", "true"),
            keywords("var a0: PrivateSpace = x; var a1: AppLock = x; var a2: LAContext = x; var a3: LocalAuthentication = x; var a4: evaluatePolicy = x; var a5: lock = x; var a6: clone = x; var a7: private = x; var a8: foundation = x; var a9: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PrivateSpace = x; var a1: AppLock = x; var a2: LAContext = x; var a3: LocalAuthentication = x; var a4: evaluatePolicy = x; var a5: lock = x; var a6: clone = x; var a7: private = x; var a8: foundation = x; var a9: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("UserManager", "null", "CrossProfileApps", "null", "LauncherApps", "null", "BiometricPrompt", "null", "BiometricManager", "null", "KeyguardManager", "null", "isPrivateProfile", "null", "isCloneProfile", "null", "PrivateSpace", "null", "PrivateProfile", "null", "CloneProfile", "null", "AppClone", "null", "DualApp", "null", "TwinApp", "null", "SecondSpace", "null", "AppLock", "null", "AppLocker", "null", "ApplicationLock", "null", "PrivateSpaceManager", "null", "CloneManager", "null", "DualAppManager", "null", "AppLockManager", "null", "ParallelSpace", "null", "DualSpace", "null", "AppTwin", "null", "CloneUser", "null", "PrivateUser", "null", "PrivateProfileManager", "null", "CloneProfileManager", "null", "AppLockInfo", "null", "CloneAppInfo", "null", "DualAppInfo", "null", "PrivateSpaceSettings", "null", "AppLockSettings", "null", "null", "null", "private", "null", "null", "null", "null", "null", "def", "true"),
            keywords("UserManager a0 = null; CrossProfileApps a1 = null; LauncherApps a2 = null; BiometricPrompt a3 = null; BiometricManager a4 = null; KeyguardManager a5 = null; isPrivateProfile a6 = null; isCloneProfile a7 = null; PrivateSpace a8 = null; PrivateProfile a9 = null; CloneProfile a10 = null; AppClone a11 = null; DualApp a12 = null; TwinApp a13 = null; SecondSpace a14 = null; AppLock a15 = null; AppLocker a16 = null; ApplicationLock a17 = null; PrivateSpaceManager a18 = null; CloneManager a19 = null; DualAppManager a20 = null; AppLockManager a21 = null; ParallelSpace a22 = null; DualSpace a23 = null; AppTwin a24 = null; CloneUser a25 = null; PrivateUser a26 = null; PrivateProfileManager a27 = null; CloneProfileManager a28 = null; AppLockInfo a29 = null; CloneAppInfo a30 = null; DualAppInfo a31 = null; PrivateSpaceSettings a32 = null; AppLockSettings a33 = null; lock a34 = null; clone a35 = null; private a36 = null; applock a37 = null; dualapp a38 = null; android a39 = null; androidx a40 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("UserManager a0 = null; CrossProfileApps a1 = null; LauncherApps a2 = null; BiometricPrompt a3 = null; BiometricManager a4 = null; KeyguardManager a5 = null; isPrivateProfile a6 = null; isCloneProfile a7 = null; PrivateSpace a8 = null; PrivateProfile a9 = null; CloneProfile a10 = null; AppClone a11 = null; DualApp a12 = null; TwinApp a13 = null; SecondSpace a14 = null; AppLock a15 = null; AppLocker a16 = null; ApplicationLock a17 = null; PrivateSpaceManager a18 = null; CloneManager a19 = null; DualAppManager a20 = null; AppLockManager a21 = null; ParallelSpace a22 = null; DualSpace a23 = null; AppTwin a24 = null; CloneUser a25 = null; PrivateUser a26 = null; PrivateProfileManager a27 = null; CloneProfileManager a28 = null; AppLockInfo a29 = null; CloneAppInfo a30 = null; DualAppInfo a31 = null; PrivateSpaceSettings a32 = null; AppLockSettings a33 = null; lock a34 = null; clone a35 = null; private a36 = null; applock a37 = null; dualapp a38 = null; android a39 = null; androidx a40 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("canInteractAcrossProfiles", "null", "canRequestInteractAcrossProfiles", "null", "createRequestInteractAcrossProfilesIntent", "null", "getTargetUserProfiles", "null", "isQuietModeEnabled", "null", "requestQuietModeEnabled", "null", "FLAG_PRIVATE_PROFILE", "null", "FLAG_CLONE_PROFILE", "null", "USER_TYPE_PROFILE_PRIVATE", "null", "USER_TYPE_PROFILE_CLONE", "null", "isDeviceLocked", "null", "isKeyguardLocked", "null", "isPrivateSpace", "null", "getPrivateProfile", "null", "createPrivateProfile", "null", "createCloneProfile", "null", "getCloneProfile", "null", "isCloneUser", "null", "isPrivateUser", "null", "canAddPrivateProfile", "null", "hasPrivateProfile", "null", "hasCloneProfile", "null", "canAddCloneProfile", "null", "getLauncherUserInfo", "null", "canAuthenticate", "null", "isAppClone", "null", "isClonedApp", "null", "getClonedApps", "null", "cloneApp", "null", "lockApp", "null", "unlockApp", "null", "isAppLocked", "null", "setAppLocked", "null", "enableAppLock", "null", "disableAppLock", "null", "setQuietModeEnabled", "null", "isPrivateSpaceEnabled", "null", "enablePrivateSpace", "null", "disablePrivateSpace", "null", "lockPrivateSpace", "null", "unlockPrivateSpace", "null", "isPrivateSpaceLocked", "null", "getCloneUserId", "null", "isCloneApp", "null", "installCloneApp", "null", "uninstallCloneApp", "null", "isDualApp", "null", "getDualApps", "null", "setAppLockEnabled", "null", "isAppLockEnabled", "null", "getLockedApps", "null", "addLockedApp", "null", "removeLockedApp", "null", "ACTION_PRIVATE_SPACE_SETTINGS", "null", "PRIVATE_SPACE_SETTINGS", "null", "DISALLOW_ADD_CLONE_PROFILE", "null", "DISALLOW_ADD_PRIVATE_PROFILE", "null", "ACTION_CLONE_PROFILE_ADDED", "null", "ACTION_PRIVATE_PROFILE_ADDED", "null", "EXTRA_PRIVATE_PROFILE", "null", "EXTRA_CLONE_PROFILE", "null", "null", "null", "private", "null", "null", "null", "def", "true"),
            keywords("canInteractAcrossProfiles a0 = null; canRequestInteractAcrossProfiles a1 = null; createRequestInteractAcrossProfilesIntent a2 = null; getTargetUserProfiles a3 = null; isQuietModeEnabled a4 = null; requestQuietModeEnabled a5 = null; FLAG_PRIVATE_PROFILE a6 = null; FLAG_CLONE_PROFILE a7 = null; USER_TYPE_PROFILE_PRIVATE a8 = null; USER_TYPE_PROFILE_CLONE a9 = null; isDeviceLocked a10 = null; isKeyguardLocked a11 = null; isPrivateSpace a12 = null; getPrivateProfile a13 = null; createPrivateProfile a14 = null; createCloneProfile a15 = null; getCloneProfile a16 = null; isCloneUser a17 = null; isPrivateUser a18 = null; canAddPrivateProfile a19 = null; hasPrivateProfile a20 = null; hasCloneProfile a21 = null; canAddCloneProfile a22 = null; getLauncherUserInfo a23 = null; canAuthenticate a24 = null; isAppClone a25 = null; isClonedApp a26 = null; getClonedApps a27 = null; cloneApp a28 = null; lockApp a29 = null; unlockApp a30 = null; isAppLocked a31 = null; setAppLocked a32 = null; enableAppLock a33 = null; disableAppLock a34 = null; setQuietModeEnabled a35 = null; isPrivateSpaceEnabled a36 = null; enablePrivateSpace a37 = null; disablePrivateSpace a38 = null; lockPrivateSpace a39 = null; unlockPrivateSpace a40 = null; isPrivateSpaceLocked a41 = null; getCloneUserId a42 = null; isCloneApp a43 = null; installCloneApp a44 = null; uninstallCloneApp a45 = null; isDualApp a46 = null; getDualApps a47 = null; setAppLockEnabled a48 = null; isAppLockEnabled a49 = null; getLockedApps a50 = null; addLockedApp a51 = null; removeLockedApp a52 = null; ACTION_PRIVATE_SPACE_SETTINGS a53 = null; PRIVATE_SPACE_SETTINGS a54 = null; DISALLOW_ADD_CLONE_PROFILE a55 = null; DISALLOW_ADD_PRIVATE_PROFILE a56 = null; ACTION_CLONE_PROFILE_ADDED a57 = null; ACTION_PRIVATE_PROFILE_ADDED a58 = null; EXTRA_PRIVATE_PROFILE a59 = null; EXTRA_CLONE_PROFILE a60 = null; lock a61 = null; clone a62 = null; private a63 = null; android a64 = null; androidx a65 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("canInteractAcrossProfiles a0 = null; canRequestInteractAcrossProfiles a1 = null; createRequestInteractAcrossProfilesIntent a2 = null; getTargetUserProfiles a3 = null; isQuietModeEnabled a4 = null; requestQuietModeEnabled a5 = null; FLAG_PRIVATE_PROFILE a6 = null; FLAG_CLONE_PROFILE a7 = null; USER_TYPE_PROFILE_PRIVATE a8 = null; USER_TYPE_PROFILE_CLONE a9 = null; isDeviceLocked a10 = null; isKeyguardLocked a11 = null; isPrivateSpace a12 = null; getPrivateProfile a13 = null; createPrivateProfile a14 = null; createCloneProfile a15 = null; getCloneProfile a16 = null; isCloneUser a17 = null; isPrivateUser a18 = null; canAddPrivateProfile a19 = null; hasPrivateProfile a20 = null; hasCloneProfile a21 = null; canAddCloneProfile a22 = null; getLauncherUserInfo a23 = null; canAuthenticate a24 = null; isAppClone a25 = null; isClonedApp a26 = null; getClonedApps a27 = null; cloneApp a28 = null; lockApp a29 = null; unlockApp a30 = null; isAppLocked a31 = null; setAppLocked a32 = null; enableAppLock a33 = null; disableAppLock a34 = null; setQuietModeEnabled a35 = null; isPrivateSpaceEnabled a36 = null; enablePrivateSpace a37 = null; disablePrivateSpace a38 = null; lockPrivateSpace a39 = null; unlockPrivateSpace a40 = null; isPrivateSpaceLocked a41 = null; getCloneUserId a42 = null; isCloneApp a43 = null; installCloneApp a44 = null; uninstallCloneApp a45 = null; isDualApp a46 = null; getDualApps a47 = null; setAppLockEnabled a48 = null; isAppLockEnabled a49 = null; getLockedApps a50 = null; addLockedApp a51 = null; removeLockedApp a52 = null; ACTION_PRIVATE_SPACE_SETTINGS a53 = null; PRIVATE_SPACE_SETTINGS a54 = null; DISALLOW_ADD_CLONE_PROFILE a55 = null; DISALLOW_ADD_PRIVATE_PROFILE a56 = null; ACTION_CLONE_PROFILE_ADDED a57 = null; ACTION_PRIVATE_PROFILE_ADDED a58 = null; EXTRA_PRIVATE_PROFILE a59 = null; EXTRA_CLONE_PROFILE a60 = null; lock a61 = null; clone a62 = null; private a63 = null; android a64 = null; androidx a65 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "LAContext", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("PrivateSpace *a0 = nil; AppLock *a1 = nil; LAContext *a2 = nil; evaluatePolicy *a3 = nil; lock *a4 = nil; clone *a5 = nil; private *a6 = nil; foundation *a7 = nil; uikit *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("PrivateSpace *a0 = nil; AppLock *a1 = nil; LAContext *a2 = nil; evaluatePolicy *a3 = nil; lock *a4 = nil; clone *a5 = nil; private *a6 = nil; foundation *a7 = nil; uikit *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "LAContext", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("PrivateSpace *a0 = nil; AppLock *a1 = nil; LAContext *a2 = nil; evaluatePolicy *a3 = nil; lock *a4 = nil; clone *a5 = nil; private *a6 = nil; foundation *a7 = nil; uikit *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("PrivateSpace *a0 = nil; AppLock *a1 = nil; LAContext *a2 = nil; evaluatePolicy *a3 = nil; lock *a4 = nil; clone *a5 = nil; private *a6 = nil; foundation *a7 = nil; uikit *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun privatespace393DartCsHtmlPythonConfirm() {
        // v0.1.393 privatespace audit: Dart PrivateSpace stays plain, C# PrivateSpace stays plain and UserConsentVerifier dyes as before; HTML data-private and privatespace dye as before, Python PrivateSpace stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "LocalAuthentication", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: PrivateSpace = x; var a1: AppLock = x; var a2: LocalAuthentication = x; var a3: authenticate = x; var a4: biometricOnly = x; var a5: lock = x; var a6: clone = x; var a7: private = x; var a8: flutter = x; var a9: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PrivateSpace = x; var a1: AppLock = x; var a2: LocalAuthentication = x; var a3: authenticate = x; var a4: biometricOnly = x; var a5: lock = x; var a6: clone = x; var a7: private = x; var a8: flutter = x; var a9: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "LocalAuthentication", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: PrivateSpace = x; var a1: AppLock = x; var a2: LocalAuthentication = x; var a3: authenticate = x; var a4: biometricOnly = x; var a5: lock = x; var a6: clone = x; var a7: private = x; var a8: flutter = x; var a9: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PrivateSpace = x; var a1: AppLock = x; var a2: LocalAuthentication = x; var a3: authenticate = x; var a4: biometricOnly = x; var a5: lock = x; var a6: clone = x; var a7: private = x; var a8: flutter = x; var a9: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "UserConsentVerifier", "null", "null", "lock", "null", "null", "private", "null", "null", "null", "bool", "true"),
            keywords("PrivateSpace a0 = null; AppLock a1 = null; UserConsentVerifier a2 = null; RequestVerificationAsync a3 = null; lock a4 = null; clone a5 = null; private a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PrivateSpace a0 = null; AppLock a1 = null; UserConsentVerifier a2 = null; RequestVerificationAsync a3 = null; lock a4 = null; clone a5 = null; private a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "UserConsentVerifier", "null", "null", "lock", "null", "null", "private", "null", "null", "null", "bool", "true"),
            keywords("PrivateSpace a0 = null; AppLock a1 = null; UserConsentVerifier a2 = null; RequestVerificationAsync a3 = null; lock a4 = null; clone a5 = null; private a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PrivateSpace a0 = null; AppLock a1 = null; UserConsentVerifier a2 = null; RequestVerificationAsync a3 = null; lock a4 = null; clone a5 = null; private a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-private", "privatespace", "</div", "<script", "</script"),
            keywords("<div data-private=\"app\" privatespace=\"x\"></div><script>const a = lock;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-private=\"app\" privatespace=\"x\"></div><script>const a = lock;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-private", "privatespace", "</div", "<script", "</script"),
            keywords("<div data-private=\"app\" privatespace=\"x\"></div><script>const a = lock;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-private=\"app\" privatespace=\"x\"></div><script>const a = lock;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = PrivateSpace\nb = AppLock\nc = DualApp\nd = lock\ne = clone\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PrivateSpace\nb = AppLock\nc = DualApp\nd = lock\ne = clone\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = PrivateSpace\nb = AppLock\nc = DualApp\nd = lock\ne = clone\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PrivateSpace\nb = AppLock\nc = DualApp\nd = lock\ne = clone\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: PrivateSpace = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PrivateSpace = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 393\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 393\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 393\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 393\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = PrivateSpace\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PrivateSpace\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 393; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 393; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 393\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 393\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 393\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 393\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 393; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 393; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 393; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 393; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: PrivateSpace = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PrivateSpace = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 393\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 393\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 393\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 393\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = PrivateSpace\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PrivateSpace\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 393; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 393; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 393\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 393\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 393\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 393\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 393; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 393; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 393; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 393; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("PrivateSpace true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PrivateSpace true", SyntaxLanguage.PLAIN)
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
            keywords("PrivateSpace true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PrivateSpace true", SyntaxLanguage.PLAIN)
        )
    }
}
