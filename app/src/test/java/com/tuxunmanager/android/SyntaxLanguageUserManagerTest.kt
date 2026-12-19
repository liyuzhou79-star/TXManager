package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageUserManagerTest: usermanager audit tests
 * in v0.1.392 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class). */
class SyntaxLanguageUserManagerTest {

    @Test
    fun usermanager392KotlinJavaScala() {
        // v0.1.392 usermanager audit: Kotlin UserManagerCompat and getUserProfiles, Java UserManagerCompat, Scala UserManagerCompat, UserManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "UserManager", "val", "UserHandle", "val", "UserInfo", "val", "val", "val", "UserManagerCompat", "val", "UserHandleCompat", "val", "IUserManager", "val", "UserManagerService", "val", "UserManagerInternal", "val", "UserLifecycleListener", "val", "UserSwitchObserver", "val", "IUserSwitchObserver", "val", "LauncherUserInfo", "val", "UserIconInfo", "val", "UserTypeDetails", "val", "UserProperties", "val", "CrossProfileApps", "val", "RestrictionsManager", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: UserManager = x; val a1: UserHandle = x; val a2: UserInfo = x; val a3: User = x; val a4: Profile = x; val a5: UserManagerCompat = x; val a6: UserHandleCompat = x; val a7: IUserManager = x; val a8: UserManagerService = x; val a9: UserManagerInternal = x; val a10: UserLifecycleListener = x; val a11: UserSwitchObserver = x; val a12: IUserSwitchObserver = x; val a13: LauncherUserInfo = x; val a14: UserIconInfo = x; val a15: UserTypeDetails = x; val a16: UserProperties = x; val a17: CrossProfileApps = x; val a18: RestrictionsManager = x; val a19: EnforcingUser = x; val a20: user = x; val a21: profile = x; val a22: guest = x; val a23: admin = x; val a24: android = x; val a25: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: UserManager = x; val a1: UserHandle = x; val a2: UserInfo = x; val a3: User = x; val a4: Profile = x; val a5: UserManagerCompat = x; val a6: UserHandleCompat = x; val a7: IUserManager = x; val a8: UserManagerService = x; val a9: UserManagerInternal = x; val a10: UserLifecycleListener = x; val a11: UserSwitchObserver = x; val a12: IUserSwitchObserver = x; val a13: LauncherUserInfo = x; val a14: UserIconInfo = x; val a15: UserTypeDetails = x; val a16: UserProperties = x; val a17: CrossProfileApps = x; val a18: RestrictionsManager = x; val a19: EnforcingUser = x; val a20: user = x; val a21: profile = x; val a22: guest = x; val a23: admin = x; val a24: android = x; val a25: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "getUserProfiles", "val", "getUserProfile", "val", "getProfileParent", "val", "isUserUnlocked", "val", "isUserRunning", "val", "isUserUnlockingOrUnlocked", "val", "isUserAGoat", "val", "getUserName", "val", "createUser", "val", "createProfileForUser", "val", "removeUser", "val", "getUserCount", "val", "getMaxSupportedUsers", "val", "supportsMultipleUsers", "val", "getUsers", "val", "getAliveUsers", "val", "getUserInfo", "val", "getUserSerialNumber", "val", "getUserHandleForSerialNumber", "val", "getSerialNumberForUser", "val", "hasUserRestriction", "val", "setUserRestriction", "val", "getUserRestrictions", "val", "getDefaultUserRestrictions", "val", "setDefaultUserRestrictions", "val", "hasBaseUserRestriction", "val", "getUserRestrictionSource", "val", "getUserRestrictionSources", "val", "isAdminUser", "val", "isManagedProfile", "val", "isGuestUser", "val", "isSystemUser", "val", "isMainUser", "val", "isDemoUser", "val", "isProfile", "val", "removeUserWhenPossible", "val", "markGuestForDeletion", "val", "getUserSwitchability", "val", "isSwitchableUser", "val", "requestQuietModeEnabled", "val", "isQuietModeEnabled", "val", "isSameProfileGroup", "val", "getApplicationRestrictions", "val", "setApplicationRestrictions", "val", "setApplicationRestrictionsManagingPackage", "val", "getApplicationRestrictionsManagingPackage", "val", "getUserType", "val", "isUserType", "val", "getMainUser", "val", "isHeadlessSystemUserMode", "val", "isVisibleBackgroundUsersEnabled", "val", "getGuestUser", "val", "createGuest", "val", "canAddMoreManagedProfiles", "val", "getMaxManagedProfiles", "val", "myUserId", "val", "myUserHandle", "val", "getIdentifier", "val", "isEphemeral", "val", "val", "isIsolated", "val", "isSdkSandbox", "val", "isSharedAppGid", "val", "getAppId", "val", "getUid", "val", "getUserId", "val", "getSharedAppGid", "val", "isAdmin", "val", "isGuest", "val", "isPrimary", "val", "isRestricted", "val", "val", "val", "isCloneProfile", "val", "isPrivateProfile", "val", "isCommunalProfile", "val", "isSupervisingProfile", "val", "USER_SERVICE", "val", "DISALLOW_ADD_USER", "val", "DISALLOW_REMOVE_USER", "val", "DISALLOW_ADD_MANAGED_PROFILE", "val", "DISALLOW_REMOVE_MANAGED_PROFILE", "val", "DISALLOW_USER_SWITCH", "val", "DISALLOW_SET_USER_ICON", "val", "ACTION_USER_ADDED", "val", "ACTION_USER_REMOVED", "val", "ACTION_USER_SWITCHED", "val", "ACTION_USER_STARTED", "val", "ACTION_USER_STOPPED", "val", "ACTION_USER_PRESENT", "val", "ACTION_USER_UNLOCKED", "val", "ACTION_USER_INITIALIZE", "val", "ACTION_USER_INFO_CHANGED", "val", "ACTION_MANAGED_PROFILE_ADDED", "val", "ACTION_MANAGED_PROFILE_REMOVED", "val", "ACTION_MANAGED_PROFILE_UNLOCKED", "val", "ACTION_MANAGED_PROFILE_AVAILABLE", "val", "ACTION_MANAGED_PROFILE_UNAVAILABLE", "val", "ACTION_PROFILE_ACCESSIBLE", "val", "ACTION_PROFILE_INACCESSIBLE", "val", "ACTION_USER_BACKGROUND", "val", "ACTION_USER_FOREGROUND", "val", "ACTION_MAIN_USER_CHANGED", "val", "EXTRA_USER", "val", "EXTRA_USER_HANDLE", "val", "EXTRA_RESTRICTIONS_BUNDLE", "val", "FLAG_PRIMARY", "val", "FLAG_ADMIN", "val", "FLAG_GUEST", "val", "FLAG_RESTRICTED", "val", "FLAG_INITIALIZED", "val", "FLAG_MANAGED_PROFILE", "val", "FLAG_DISABLED", "val", "FLAG_QUIET_MODE", "val", "FLAG_EPHEMERAL", "val", "FLAG_DEMO", "val", "FLAG_FULL", "val", "FLAG_SYSTEM", "val", "FLAG_MAIN", "val", "FLAG_PROFILE", "val", "FLAG_CLONE_PROFILE", "val", "FLAG_PRIVATE_PROFILE", "val", "FLAG_COMMUNAL_PROFILE", "val", "USER_TYPE_FULL_SYSTEM", "val", "USER_TYPE_FULL_SECONDARY", "val", "USER_TYPE_FULL_GUEST", "val", "USER_TYPE_FULL_DEMO", "val", "USER_TYPE_PROFILE_MANAGED", "val", "USER_TYPE_PROFILE_CLONE", "val", "USER_TYPE_PROFILE_PRIVATE", "val", "USER_TYPE_PROFILE_COMMUNAL", "val", "USER_TYPE_SYSTEM_HEADLESS", "val", "USER_ALL", "val", "USER_CURRENT", "val", "USER_CURRENT_OR_SELF", "val", "USER_SYSTEM", "val", "USER_OWNER", "val", "USER_NULL", "val", "SWITCHABILITY_STATUS_OK", "val", "SWITCHABILITY_STATUS_USER_SWITCH_DISALLOWED", "val", "SWITCHABILITY_STATUS_SYSTEM_USER_LOCKED", "val", "SWITCHABILITY_STATUS_INSUFFICIENT_PERMISSIONS", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: getUserProfiles = x; val a1: getUserProfile = x; val a2: getProfileParent = x; val a3: isUserUnlocked = x; val a4: isUserRunning = x; val a5: isUserUnlockingOrUnlocked = x; val a6: isUserAGoat = x; val a7: getUserName = x; val a8: createUser = x; val a9: createProfileForUser = x; val a10: removeUser = x; val a11: getUserCount = x; val a12: getMaxSupportedUsers = x; val a13: supportsMultipleUsers = x; val a14: getUsers = x; val a15: getAliveUsers = x; val a16: getUserInfo = x; val a17: getUserSerialNumber = x; val a18: getUserHandleForSerialNumber = x; val a19: getSerialNumberForUser = x; val a20: hasUserRestriction = x; val a21: setUserRestriction = x; val a22: getUserRestrictions = x; val a23: getDefaultUserRestrictions = x; val a24: setDefaultUserRestrictions = x; val a25: hasBaseUserRestriction = x; val a26: getUserRestrictionSource = x; val a27: getUserRestrictionSources = x; val a28: isAdminUser = x; val a29: isManagedProfile = x; val a30: isGuestUser = x; val a31: isSystemUser = x; val a32: isMainUser = x; val a33: isDemoUser = x; val a34: isProfile = x; val a35: removeUserWhenPossible = x; val a36: markGuestForDeletion = x; val a37: getUserSwitchability = x; val a38: isSwitchableUser = x; val a39: requestQuietModeEnabled = x; val a40: isQuietModeEnabled = x; val a41: isSameProfileGroup = x; val a42: getApplicationRestrictions = x; val a43: setApplicationRestrictions = x; val a44: setApplicationRestrictionsManagingPackage = x; val a45: getApplicationRestrictionsManagingPackage = x; val a46: getUserType = x; val a47: isUserType = x; val a48: getMainUser = x; val a49: isHeadlessSystemUserMode = x; val a50: isVisibleBackgroundUsersEnabled = x; val a51: getGuestUser = x; val a52: createGuest = x; val a53: canAddMoreManagedProfiles = x; val a54: getMaxManagedProfiles = x; val a55: myUserId = x; val a56: myUserHandle = x; val a57: getIdentifier = x; val a58: isEphemeral = x; val a59: isApp = x; val a60: isIsolated = x; val a61: isSdkSandbox = x; val a62: isSharedAppGid = x; val a63: getAppId = x; val a64: getUid = x; val a65: getUserId = x; val a66: getSharedAppGid = x; val a67: isAdmin = x; val a68: isGuest = x; val a69: isPrimary = x; val a70: isRestricted = x; val a71: isEnabled = x; val a72: isFull = x; val a73: isCloneProfile = x; val a74: isPrivateProfile = x; val a75: isCommunalProfile = x; val a76: isSupervisingProfile = x; val a77: USER_SERVICE = x; val a78: DISALLOW_ADD_USER = x; val a79: DISALLOW_REMOVE_USER = x; val a80: DISALLOW_ADD_MANAGED_PROFILE = x; val a81: DISALLOW_REMOVE_MANAGED_PROFILE = x; val a82: DISALLOW_USER_SWITCH = x; val a83: DISALLOW_SET_USER_ICON = x; val a84: ACTION_USER_ADDED = x; val a85: ACTION_USER_REMOVED = x; val a86: ACTION_USER_SWITCHED = x; val a87: ACTION_USER_STARTED = x; val a88: ACTION_USER_STOPPED = x; val a89: ACTION_USER_PRESENT = x; val a90: ACTION_USER_UNLOCKED = x; val a91: ACTION_USER_INITIALIZE = x; val a92: ACTION_USER_INFO_CHANGED = x; val a93: ACTION_MANAGED_PROFILE_ADDED = x; val a94: ACTION_MANAGED_PROFILE_REMOVED = x; val a95: ACTION_MANAGED_PROFILE_UNLOCKED = x; val a96: ACTION_MANAGED_PROFILE_AVAILABLE = x; val a97: ACTION_MANAGED_PROFILE_UNAVAILABLE = x; val a98: ACTION_PROFILE_ACCESSIBLE = x; val a99: ACTION_PROFILE_INACCESSIBLE = x; val a100: ACTION_USER_BACKGROUND = x; val a101: ACTION_USER_FOREGROUND = x; val a102: ACTION_MAIN_USER_CHANGED = x; val a103: EXTRA_USER = x; val a104: EXTRA_USER_HANDLE = x; val a105: EXTRA_RESTRICTIONS_BUNDLE = x; val a106: FLAG_PRIMARY = x; val a107: FLAG_ADMIN = x; val a108: FLAG_GUEST = x; val a109: FLAG_RESTRICTED = x; val a110: FLAG_INITIALIZED = x; val a111: FLAG_MANAGED_PROFILE = x; val a112: FLAG_DISABLED = x; val a113: FLAG_QUIET_MODE = x; val a114: FLAG_EPHEMERAL = x; val a115: FLAG_DEMO = x; val a116: FLAG_FULL = x; val a117: FLAG_SYSTEM = x; val a118: FLAG_MAIN = x; val a119: FLAG_PROFILE = x; val a120: FLAG_CLONE_PROFILE = x; val a121: FLAG_PRIVATE_PROFILE = x; val a122: FLAG_COMMUNAL_PROFILE = x; val a123: USER_TYPE_FULL_SYSTEM = x; val a124: USER_TYPE_FULL_SECONDARY = x; val a125: USER_TYPE_FULL_GUEST = x; val a126: USER_TYPE_FULL_DEMO = x; val a127: USER_TYPE_PROFILE_MANAGED = x; val a128: USER_TYPE_PROFILE_CLONE = x; val a129: USER_TYPE_PROFILE_PRIVATE = x; val a130: USER_TYPE_PROFILE_COMMUNAL = x; val a131: USER_TYPE_SYSTEM_HEADLESS = x; val a132: USER_ALL = x; val a133: USER_CURRENT = x; val a134: USER_CURRENT_OR_SELF = x; val a135: USER_SYSTEM = x; val a136: USER_OWNER = x; val a137: USER_NULL = x; val a138: SWITCHABILITY_STATUS_OK = x; val a139: SWITCHABILITY_STATUS_USER_SWITCH_DISALLOWED = x; val a140: SWITCHABILITY_STATUS_SYSTEM_USER_LOCKED = x; val a141: SWITCHABILITY_STATUS_INSUFFICIENT_PERMISSIONS = x; val a142: user = x; val a143: profile = x; val a144: guest = x; val a145: admin = x; val a146: android = x; val a147: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: getUserProfiles = x; val a1: getUserProfile = x; val a2: getProfileParent = x; val a3: isUserUnlocked = x; val a4: isUserRunning = x; val a5: isUserUnlockingOrUnlocked = x; val a6: isUserAGoat = x; val a7: getUserName = x; val a8: createUser = x; val a9: createProfileForUser = x; val a10: removeUser = x; val a11: getUserCount = x; val a12: getMaxSupportedUsers = x; val a13: supportsMultipleUsers = x; val a14: getUsers = x; val a15: getAliveUsers = x; val a16: getUserInfo = x; val a17: getUserSerialNumber = x; val a18: getUserHandleForSerialNumber = x; val a19: getSerialNumberForUser = x; val a20: hasUserRestriction = x; val a21: setUserRestriction = x; val a22: getUserRestrictions = x; val a23: getDefaultUserRestrictions = x; val a24: setDefaultUserRestrictions = x; val a25: hasBaseUserRestriction = x; val a26: getUserRestrictionSource = x; val a27: getUserRestrictionSources = x; val a28: isAdminUser = x; val a29: isManagedProfile = x; val a30: isGuestUser = x; val a31: isSystemUser = x; val a32: isMainUser = x; val a33: isDemoUser = x; val a34: isProfile = x; val a35: removeUserWhenPossible = x; val a36: markGuestForDeletion = x; val a37: getUserSwitchability = x; val a38: isSwitchableUser = x; val a39: requestQuietModeEnabled = x; val a40: isQuietModeEnabled = x; val a41: isSameProfileGroup = x; val a42: getApplicationRestrictions = x; val a43: setApplicationRestrictions = x; val a44: setApplicationRestrictionsManagingPackage = x; val a45: getApplicationRestrictionsManagingPackage = x; val a46: getUserType = x; val a47: isUserType = x; val a48: getMainUser = x; val a49: isHeadlessSystemUserMode = x; val a50: isVisibleBackgroundUsersEnabled = x; val a51: getGuestUser = x; val a52: createGuest = x; val a53: canAddMoreManagedProfiles = x; val a54: getMaxManagedProfiles = x; val a55: myUserId = x; val a56: myUserHandle = x; val a57: getIdentifier = x; val a58: isEphemeral = x; val a59: isApp = x; val a60: isIsolated = x; val a61: isSdkSandbox = x; val a62: isSharedAppGid = x; val a63: getAppId = x; val a64: getUid = x; val a65: getUserId = x; val a66: getSharedAppGid = x; val a67: isAdmin = x; val a68: isGuest = x; val a69: isPrimary = x; val a70: isRestricted = x; val a71: isEnabled = x; val a72: isFull = x; val a73: isCloneProfile = x; val a74: isPrivateProfile = x; val a75: isCommunalProfile = x; val a76: isSupervisingProfile = x; val a77: USER_SERVICE = x; val a78: DISALLOW_ADD_USER = x; val a79: DISALLOW_REMOVE_USER = x; val a80: DISALLOW_ADD_MANAGED_PROFILE = x; val a81: DISALLOW_REMOVE_MANAGED_PROFILE = x; val a82: DISALLOW_USER_SWITCH = x; val a83: DISALLOW_SET_USER_ICON = x; val a84: ACTION_USER_ADDED = x; val a85: ACTION_USER_REMOVED = x; val a86: ACTION_USER_SWITCHED = x; val a87: ACTION_USER_STARTED = x; val a88: ACTION_USER_STOPPED = x; val a89: ACTION_USER_PRESENT = x; val a90: ACTION_USER_UNLOCKED = x; val a91: ACTION_USER_INITIALIZE = x; val a92: ACTION_USER_INFO_CHANGED = x; val a93: ACTION_MANAGED_PROFILE_ADDED = x; val a94: ACTION_MANAGED_PROFILE_REMOVED = x; val a95: ACTION_MANAGED_PROFILE_UNLOCKED = x; val a96: ACTION_MANAGED_PROFILE_AVAILABLE = x; val a97: ACTION_MANAGED_PROFILE_UNAVAILABLE = x; val a98: ACTION_PROFILE_ACCESSIBLE = x; val a99: ACTION_PROFILE_INACCESSIBLE = x; val a100: ACTION_USER_BACKGROUND = x; val a101: ACTION_USER_FOREGROUND = x; val a102: ACTION_MAIN_USER_CHANGED = x; val a103: EXTRA_USER = x; val a104: EXTRA_USER_HANDLE = x; val a105: EXTRA_RESTRICTIONS_BUNDLE = x; val a106: FLAG_PRIMARY = x; val a107: FLAG_ADMIN = x; val a108: FLAG_GUEST = x; val a109: FLAG_RESTRICTED = x; val a110: FLAG_INITIALIZED = x; val a111: FLAG_MANAGED_PROFILE = x; val a112: FLAG_DISABLED = x; val a113: FLAG_QUIET_MODE = x; val a114: FLAG_EPHEMERAL = x; val a115: FLAG_DEMO = x; val a116: FLAG_FULL = x; val a117: FLAG_SYSTEM = x; val a118: FLAG_MAIN = x; val a119: FLAG_PROFILE = x; val a120: FLAG_CLONE_PROFILE = x; val a121: FLAG_PRIVATE_PROFILE = x; val a122: FLAG_COMMUNAL_PROFILE = x; val a123: USER_TYPE_FULL_SYSTEM = x; val a124: USER_TYPE_FULL_SECONDARY = x; val a125: USER_TYPE_FULL_GUEST = x; val a126: USER_TYPE_FULL_DEMO = x; val a127: USER_TYPE_PROFILE_MANAGED = x; val a128: USER_TYPE_PROFILE_CLONE = x; val a129: USER_TYPE_PROFILE_PRIVATE = x; val a130: USER_TYPE_PROFILE_COMMUNAL = x; val a131: USER_TYPE_SYSTEM_HEADLESS = x; val a132: USER_ALL = x; val a133: USER_CURRENT = x; val a134: USER_CURRENT_OR_SELF = x; val a135: USER_SYSTEM = x; val a136: USER_OWNER = x; val a137: USER_NULL = x; val a138: SWITCHABILITY_STATUS_OK = x; val a139: SWITCHABILITY_STATUS_USER_SWITCH_DISALLOWED = x; val a140: SWITCHABILITY_STATUS_SYSTEM_USER_LOCKED = x; val a141: SWITCHABILITY_STATUS_INSUFFICIENT_PERMISSIONS = x; val a142: user = x; val a143: profile = x; val a144: guest = x; val a145: admin = x; val a146: android = x; val a147: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("UserManager", "null", "UserHandle", "null", "UserInfo", "null", "null", "Profile", "null", "UserManagerCompat", "null", "UserHandleCompat", "null", "IUserManager", "null", "UserManagerService", "null", "UserManagerInternal", "null", "UserLifecycleListener", "null", "UserSwitchObserver", "null", "IUserSwitchObserver", "null", "LauncherUserInfo", "null", "UserIconInfo", "null", "UserTypeDetails", "null", "UserProperties", "null", "CrossProfileApps", "null", "RestrictionsManager", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("UserManager a0 = null; UserHandle a1 = null; UserInfo a2 = null; User a3 = null; Profile a4 = null; UserManagerCompat a5 = null; UserHandleCompat a6 = null; IUserManager a7 = null; UserManagerService a8 = null; UserManagerInternal a9 = null; UserLifecycleListener a10 = null; UserSwitchObserver a11 = null; IUserSwitchObserver a12 = null; LauncherUserInfo a13 = null; UserIconInfo a14 = null; UserTypeDetails a15 = null; UserProperties a16 = null; CrossProfileApps a17 = null; RestrictionsManager a18 = null; EnforcingUser a19 = null; user a20 = null; profile a21 = null; guest a22 = null; admin a23 = null; android a24 = null; androidx a25 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("UserManager a0 = null; UserHandle a1 = null; UserInfo a2 = null; User a3 = null; Profile a4 = null; UserManagerCompat a5 = null; UserHandleCompat a6 = null; IUserManager a7 = null; UserManagerService a8 = null; UserManagerInternal a9 = null; UserLifecycleListener a10 = null; UserSwitchObserver a11 = null; IUserSwitchObserver a12 = null; LauncherUserInfo a13 = null; UserIconInfo a14 = null; UserTypeDetails a15 = null; UserProperties a16 = null; CrossProfileApps a17 = null; RestrictionsManager a18 = null; EnforcingUser a19 = null; user a20 = null; profile a21 = null; guest a22 = null; admin a23 = null; android a24 = null; androidx a25 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("getUserProfiles", "null", "getUserProfile", "null", "getProfileParent", "null", "isUserUnlocked", "null", "isUserRunning", "null", "isUserUnlockingOrUnlocked", "null", "isUserAGoat", "null", "getUserName", "null", "createUser", "null", "createProfileForUser", "null", "removeUser", "null", "getUserCount", "null", "getMaxSupportedUsers", "null", "supportsMultipleUsers", "null", "getUsers", "null", "getAliveUsers", "null", "getUserInfo", "null", "getUserSerialNumber", "null", "getUserHandleForSerialNumber", "null", "getSerialNumberForUser", "null", "hasUserRestriction", "null", "setUserRestriction", "null", "getUserRestrictions", "null", "getDefaultUserRestrictions", "null", "setDefaultUserRestrictions", "null", "hasBaseUserRestriction", "null", "getUserRestrictionSource", "null", "getUserRestrictionSources", "null", "isAdminUser", "null", "isManagedProfile", "null", "isGuestUser", "null", "isSystemUser", "null", "isMainUser", "null", "isDemoUser", "null", "isProfile", "null", "removeUserWhenPossible", "null", "markGuestForDeletion", "null", "getUserSwitchability", "null", "isSwitchableUser", "null", "requestQuietModeEnabled", "null", "isQuietModeEnabled", "null", "isSameProfileGroup", "null", "getApplicationRestrictions", "null", "setApplicationRestrictions", "null", "setApplicationRestrictionsManagingPackage", "null", "getApplicationRestrictionsManagingPackage", "null", "getUserType", "null", "isUserType", "null", "getMainUser", "null", "isHeadlessSystemUserMode", "null", "isVisibleBackgroundUsersEnabled", "null", "getGuestUser", "null", "createGuest", "null", "canAddMoreManagedProfiles", "null", "getMaxManagedProfiles", "null", "myUserId", "null", "myUserHandle", "null", "getIdentifier", "null", "isEphemeral", "null", "null", "isIsolated", "null", "isSdkSandbox", "null", "isSharedAppGid", "null", "getAppId", "null", "getUid", "null", "getUserId", "null", "getSharedAppGid", "null", "isAdmin", "null", "isGuest", "null", "isPrimary", "null", "isRestricted", "null", "null", "null", "isCloneProfile", "null", "isPrivateProfile", "null", "isCommunalProfile", "null", "isSupervisingProfile", "null", "USER_SERVICE", "null", "DISALLOW_ADD_USER", "null", "DISALLOW_REMOVE_USER", "null", "DISALLOW_ADD_MANAGED_PROFILE", "null", "DISALLOW_REMOVE_MANAGED_PROFILE", "null", "DISALLOW_USER_SWITCH", "null", "DISALLOW_SET_USER_ICON", "null", "ACTION_USER_ADDED", "null", "ACTION_USER_REMOVED", "null", "ACTION_USER_SWITCHED", "null", "ACTION_USER_STARTED", "null", "ACTION_USER_STOPPED", "null", "ACTION_USER_PRESENT", "null", "ACTION_USER_UNLOCKED", "null", "ACTION_USER_INITIALIZE", "null", "ACTION_USER_INFO_CHANGED", "null", "ACTION_MANAGED_PROFILE_ADDED", "null", "ACTION_MANAGED_PROFILE_REMOVED", "null", "ACTION_MANAGED_PROFILE_UNLOCKED", "null", "ACTION_MANAGED_PROFILE_AVAILABLE", "null", "ACTION_MANAGED_PROFILE_UNAVAILABLE", "null", "ACTION_PROFILE_ACCESSIBLE", "null", "ACTION_PROFILE_INACCESSIBLE", "null", "ACTION_USER_BACKGROUND", "null", "ACTION_USER_FOREGROUND", "null", "ACTION_MAIN_USER_CHANGED", "null", "EXTRA_USER", "null", "EXTRA_USER_HANDLE", "null", "EXTRA_RESTRICTIONS_BUNDLE", "null", "FLAG_PRIMARY", "null", "FLAG_ADMIN", "null", "FLAG_GUEST", "null", "FLAG_RESTRICTED", "null", "FLAG_INITIALIZED", "null", "FLAG_MANAGED_PROFILE", "null", "FLAG_DISABLED", "null", "FLAG_QUIET_MODE", "null", "FLAG_EPHEMERAL", "null", "FLAG_DEMO", "null", "FLAG_FULL", "null", "FLAG_SYSTEM", "null", "FLAG_MAIN", "null", "FLAG_PROFILE", "null", "FLAG_CLONE_PROFILE", "null", "FLAG_PRIVATE_PROFILE", "null", "FLAG_COMMUNAL_PROFILE", "null", "USER_TYPE_FULL_SYSTEM", "null", "USER_TYPE_FULL_SECONDARY", "null", "USER_TYPE_FULL_GUEST", "null", "USER_TYPE_FULL_DEMO", "null", "USER_TYPE_PROFILE_MANAGED", "null", "USER_TYPE_PROFILE_CLONE", "null", "USER_TYPE_PROFILE_PRIVATE", "null", "USER_TYPE_PROFILE_COMMUNAL", "null", "USER_TYPE_SYSTEM_HEADLESS", "null", "USER_ALL", "null", "USER_CURRENT", "null", "USER_CURRENT_OR_SELF", "null", "USER_SYSTEM", "null", "USER_OWNER", "null", "USER_NULL", "null", "SWITCHABILITY_STATUS_OK", "null", "SWITCHABILITY_STATUS_USER_SWITCH_DISALLOWED", "null", "SWITCHABILITY_STATUS_SYSTEM_USER_LOCKED", "null", "SWITCHABILITY_STATUS_INSUFFICIENT_PERMISSIONS", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("getUserProfiles a0 = null; getUserProfile a1 = null; getProfileParent a2 = null; isUserUnlocked a3 = null; isUserRunning a4 = null; isUserUnlockingOrUnlocked a5 = null; isUserAGoat a6 = null; getUserName a7 = null; createUser a8 = null; createProfileForUser a9 = null; removeUser a10 = null; getUserCount a11 = null; getMaxSupportedUsers a12 = null; supportsMultipleUsers a13 = null; getUsers a14 = null; getAliveUsers a15 = null; getUserInfo a16 = null; getUserSerialNumber a17 = null; getUserHandleForSerialNumber a18 = null; getSerialNumberForUser a19 = null; hasUserRestriction a20 = null; setUserRestriction a21 = null; getUserRestrictions a22 = null; getDefaultUserRestrictions a23 = null; setDefaultUserRestrictions a24 = null; hasBaseUserRestriction a25 = null; getUserRestrictionSource a26 = null; getUserRestrictionSources a27 = null; isAdminUser a28 = null; isManagedProfile a29 = null; isGuestUser a30 = null; isSystemUser a31 = null; isMainUser a32 = null; isDemoUser a33 = null; isProfile a34 = null; removeUserWhenPossible a35 = null; markGuestForDeletion a36 = null; getUserSwitchability a37 = null; isSwitchableUser a38 = null; requestQuietModeEnabled a39 = null; isQuietModeEnabled a40 = null; isSameProfileGroup a41 = null; getApplicationRestrictions a42 = null; setApplicationRestrictions a43 = null; setApplicationRestrictionsManagingPackage a44 = null; getApplicationRestrictionsManagingPackage a45 = null; getUserType a46 = null; isUserType a47 = null; getMainUser a48 = null; isHeadlessSystemUserMode a49 = null; isVisibleBackgroundUsersEnabled a50 = null; getGuestUser a51 = null; createGuest a52 = null; canAddMoreManagedProfiles a53 = null; getMaxManagedProfiles a54 = null; myUserId a55 = null; myUserHandle a56 = null; getIdentifier a57 = null; isEphemeral a58 = null; isApp a59 = null; isIsolated a60 = null; isSdkSandbox a61 = null; isSharedAppGid a62 = null; getAppId a63 = null; getUid a64 = null; getUserId a65 = null; getSharedAppGid a66 = null; isAdmin a67 = null; isGuest a68 = null; isPrimary a69 = null; isRestricted a70 = null; isEnabled a71 = null; isFull a72 = null; isCloneProfile a73 = null; isPrivateProfile a74 = null; isCommunalProfile a75 = null; isSupervisingProfile a76 = null; USER_SERVICE a77 = null; DISALLOW_ADD_USER a78 = null; DISALLOW_REMOVE_USER a79 = null; DISALLOW_ADD_MANAGED_PROFILE a80 = null; DISALLOW_REMOVE_MANAGED_PROFILE a81 = null; DISALLOW_USER_SWITCH a82 = null; DISALLOW_SET_USER_ICON a83 = null; ACTION_USER_ADDED a84 = null; ACTION_USER_REMOVED a85 = null; ACTION_USER_SWITCHED a86 = null; ACTION_USER_STARTED a87 = null; ACTION_USER_STOPPED a88 = null; ACTION_USER_PRESENT a89 = null; ACTION_USER_UNLOCKED a90 = null; ACTION_USER_INITIALIZE a91 = null; ACTION_USER_INFO_CHANGED a92 = null; ACTION_MANAGED_PROFILE_ADDED a93 = null; ACTION_MANAGED_PROFILE_REMOVED a94 = null; ACTION_MANAGED_PROFILE_UNLOCKED a95 = null; ACTION_MANAGED_PROFILE_AVAILABLE a96 = null; ACTION_MANAGED_PROFILE_UNAVAILABLE a97 = null; ACTION_PROFILE_ACCESSIBLE a98 = null; ACTION_PROFILE_INACCESSIBLE a99 = null; ACTION_USER_BACKGROUND a100 = null; ACTION_USER_FOREGROUND a101 = null; ACTION_MAIN_USER_CHANGED a102 = null; EXTRA_USER a103 = null; EXTRA_USER_HANDLE a104 = null; EXTRA_RESTRICTIONS_BUNDLE a105 = null; FLAG_PRIMARY a106 = null; FLAG_ADMIN a107 = null; FLAG_GUEST a108 = null; FLAG_RESTRICTED a109 = null; FLAG_INITIALIZED a110 = null; FLAG_MANAGED_PROFILE a111 = null; FLAG_DISABLED a112 = null; FLAG_QUIET_MODE a113 = null; FLAG_EPHEMERAL a114 = null; FLAG_DEMO a115 = null; FLAG_FULL a116 = null; FLAG_SYSTEM a117 = null; FLAG_MAIN a118 = null; FLAG_PROFILE a119 = null; FLAG_CLONE_PROFILE a120 = null; FLAG_PRIVATE_PROFILE a121 = null; FLAG_COMMUNAL_PROFILE a122 = null; USER_TYPE_FULL_SYSTEM a123 = null; USER_TYPE_FULL_SECONDARY a124 = null; USER_TYPE_FULL_GUEST a125 = null; USER_TYPE_FULL_DEMO a126 = null; USER_TYPE_PROFILE_MANAGED a127 = null; USER_TYPE_PROFILE_CLONE a128 = null; USER_TYPE_PROFILE_PRIVATE a129 = null; USER_TYPE_PROFILE_COMMUNAL a130 = null; USER_TYPE_SYSTEM_HEADLESS a131 = null; USER_ALL a132 = null; USER_CURRENT a133 = null; USER_CURRENT_OR_SELF a134 = null; USER_SYSTEM a135 = null; USER_OWNER a136 = null; USER_NULL a137 = null; SWITCHABILITY_STATUS_OK a138 = null; SWITCHABILITY_STATUS_USER_SWITCH_DISALLOWED a139 = null; SWITCHABILITY_STATUS_SYSTEM_USER_LOCKED a140 = null; SWITCHABILITY_STATUS_INSUFFICIENT_PERMISSIONS a141 = null; user a142 = null; profile a143 = null; guest a144 = null; admin a145 = null; android a146 = null; androidx a147 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("getUserProfiles a0 = null; getUserProfile a1 = null; getProfileParent a2 = null; isUserUnlocked a3 = null; isUserRunning a4 = null; isUserUnlockingOrUnlocked a5 = null; isUserAGoat a6 = null; getUserName a7 = null; createUser a8 = null; createProfileForUser a9 = null; removeUser a10 = null; getUserCount a11 = null; getMaxSupportedUsers a12 = null; supportsMultipleUsers a13 = null; getUsers a14 = null; getAliveUsers a15 = null; getUserInfo a16 = null; getUserSerialNumber a17 = null; getUserHandleForSerialNumber a18 = null; getSerialNumberForUser a19 = null; hasUserRestriction a20 = null; setUserRestriction a21 = null; getUserRestrictions a22 = null; getDefaultUserRestrictions a23 = null; setDefaultUserRestrictions a24 = null; hasBaseUserRestriction a25 = null; getUserRestrictionSource a26 = null; getUserRestrictionSources a27 = null; isAdminUser a28 = null; isManagedProfile a29 = null; isGuestUser a30 = null; isSystemUser a31 = null; isMainUser a32 = null; isDemoUser a33 = null; isProfile a34 = null; removeUserWhenPossible a35 = null; markGuestForDeletion a36 = null; getUserSwitchability a37 = null; isSwitchableUser a38 = null; requestQuietModeEnabled a39 = null; isQuietModeEnabled a40 = null; isSameProfileGroup a41 = null; getApplicationRestrictions a42 = null; setApplicationRestrictions a43 = null; setApplicationRestrictionsManagingPackage a44 = null; getApplicationRestrictionsManagingPackage a45 = null; getUserType a46 = null; isUserType a47 = null; getMainUser a48 = null; isHeadlessSystemUserMode a49 = null; isVisibleBackgroundUsersEnabled a50 = null; getGuestUser a51 = null; createGuest a52 = null; canAddMoreManagedProfiles a53 = null; getMaxManagedProfiles a54 = null; myUserId a55 = null; myUserHandle a56 = null; getIdentifier a57 = null; isEphemeral a58 = null; isApp a59 = null; isIsolated a60 = null; isSdkSandbox a61 = null; isSharedAppGid a62 = null; getAppId a63 = null; getUid a64 = null; getUserId a65 = null; getSharedAppGid a66 = null; isAdmin a67 = null; isGuest a68 = null; isPrimary a69 = null; isRestricted a70 = null; isEnabled a71 = null; isFull a72 = null; isCloneProfile a73 = null; isPrivateProfile a74 = null; isCommunalProfile a75 = null; isSupervisingProfile a76 = null; USER_SERVICE a77 = null; DISALLOW_ADD_USER a78 = null; DISALLOW_REMOVE_USER a79 = null; DISALLOW_ADD_MANAGED_PROFILE a80 = null; DISALLOW_REMOVE_MANAGED_PROFILE a81 = null; DISALLOW_USER_SWITCH a82 = null; DISALLOW_SET_USER_ICON a83 = null; ACTION_USER_ADDED a84 = null; ACTION_USER_REMOVED a85 = null; ACTION_USER_SWITCHED a86 = null; ACTION_USER_STARTED a87 = null; ACTION_USER_STOPPED a88 = null; ACTION_USER_PRESENT a89 = null; ACTION_USER_UNLOCKED a90 = null; ACTION_USER_INITIALIZE a91 = null; ACTION_USER_INFO_CHANGED a92 = null; ACTION_MANAGED_PROFILE_ADDED a93 = null; ACTION_MANAGED_PROFILE_REMOVED a94 = null; ACTION_MANAGED_PROFILE_UNLOCKED a95 = null; ACTION_MANAGED_PROFILE_AVAILABLE a96 = null; ACTION_MANAGED_PROFILE_UNAVAILABLE a97 = null; ACTION_PROFILE_ACCESSIBLE a98 = null; ACTION_PROFILE_INACCESSIBLE a99 = null; ACTION_USER_BACKGROUND a100 = null; ACTION_USER_FOREGROUND a101 = null; ACTION_MAIN_USER_CHANGED a102 = null; EXTRA_USER a103 = null; EXTRA_USER_HANDLE a104 = null; EXTRA_RESTRICTIONS_BUNDLE a105 = null; FLAG_PRIMARY a106 = null; FLAG_ADMIN a107 = null; FLAG_GUEST a108 = null; FLAG_RESTRICTED a109 = null; FLAG_INITIALIZED a110 = null; FLAG_MANAGED_PROFILE a111 = null; FLAG_DISABLED a112 = null; FLAG_QUIET_MODE a113 = null; FLAG_EPHEMERAL a114 = null; FLAG_DEMO a115 = null; FLAG_FULL a116 = null; FLAG_SYSTEM a117 = null; FLAG_MAIN a118 = null; FLAG_PROFILE a119 = null; FLAG_CLONE_PROFILE a120 = null; FLAG_PRIVATE_PROFILE a121 = null; FLAG_COMMUNAL_PROFILE a122 = null; USER_TYPE_FULL_SYSTEM a123 = null; USER_TYPE_FULL_SECONDARY a124 = null; USER_TYPE_FULL_GUEST a125 = null; USER_TYPE_FULL_DEMO a126 = null; USER_TYPE_PROFILE_MANAGED a127 = null; USER_TYPE_PROFILE_CLONE a128 = null; USER_TYPE_PROFILE_PRIVATE a129 = null; USER_TYPE_PROFILE_COMMUNAL a130 = null; USER_TYPE_SYSTEM_HEADLESS a131 = null; USER_ALL a132 = null; USER_CURRENT a133 = null; USER_CURRENT_OR_SELF a134 = null; USER_SYSTEM a135 = null; USER_OWNER a136 = null; USER_NULL a137 = null; SWITCHABILITY_STATUS_OK a138 = null; SWITCHABILITY_STATUS_USER_SWITCH_DISALLOWED a139 = null; SWITCHABILITY_STATUS_SYSTEM_USER_LOCKED a140 = null; SWITCHABILITY_STATUS_INSUFFICIENT_PERMISSIONS a141 = null; user a142 = null; profile a143 = null; guest a144 = null; admin a145 = null; android a146 = null; androidx a147 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "UserManager", "null", "val", "UserHandle", "null", "val", "UserInfo", "null", "val", "null", "val", "Profile", "null", "val", "UserManagerCompat", "null", "val", "UserHandleCompat", "null", "val", "IUserManager", "null", "val", "UserManagerService", "null", "val", "UserManagerInternal", "null", "val", "UserLifecycleListener", "null", "val", "UserSwitchObserver", "null", "val", "IUserSwitchObserver", "null", "val", "LauncherUserInfo", "null", "val", "UserIconInfo", "null", "val", "UserTypeDetails", "null", "val", "UserProperties", "null", "val", "CrossProfileApps", "null", "val", "RestrictionsManager", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: UserManager = null; val a1: UserHandle = null; val a2: UserInfo = null; val a3: User = null; val a4: Profile = null; val a5: UserManagerCompat = null; val a6: UserHandleCompat = null; val a7: IUserManager = null; val a8: UserManagerService = null; val a9: UserManagerInternal = null; val a10: UserLifecycleListener = null; val a11: UserSwitchObserver = null; val a12: IUserSwitchObserver = null; val a13: LauncherUserInfo = null; val a14: UserIconInfo = null; val a15: UserTypeDetails = null; val a16: UserProperties = null; val a17: CrossProfileApps = null; val a18: RestrictionsManager = null; val a19: EnforcingUser = null; val a20: user = null; val a21: profile = null; val a22: guest = null; val a23: admin = null; val a24: android = null; val a25: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: UserManager = null; val a1: UserHandle = null; val a2: UserInfo = null; val a3: User = null; val a4: Profile = null; val a5: UserManagerCompat = null; val a6: UserHandleCompat = null; val a7: IUserManager = null; val a8: UserManagerService = null; val a9: UserManagerInternal = null; val a10: UserLifecycleListener = null; val a11: UserSwitchObserver = null; val a12: IUserSwitchObserver = null; val a13: LauncherUserInfo = null; val a14: UserIconInfo = null; val a15: UserTypeDetails = null; val a16: UserProperties = null; val a17: CrossProfileApps = null; val a18: RestrictionsManager = null; val a19: EnforcingUser = null; val a20: user = null; val a21: profile = null; val a22: guest = null; val a23: admin = null; val a24: android = null; val a25: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "getUserProfiles", "null", "val", "getUserProfile", "null", "val", "getProfileParent", "null", "val", "isUserUnlocked", "null", "val", "isUserRunning", "null", "val", "isUserUnlockingOrUnlocked", "null", "val", "isUserAGoat", "null", "val", "getUserName", "null", "val", "createUser", "null", "val", "createProfileForUser", "null", "val", "removeUser", "null", "val", "getUserCount", "null", "val", "getMaxSupportedUsers", "null", "val", "supportsMultipleUsers", "null", "val", "getUsers", "null", "val", "getAliveUsers", "null", "val", "getUserInfo", "null", "val", "getUserSerialNumber", "null", "val", "getUserHandleForSerialNumber", "null", "val", "getSerialNumberForUser", "null", "val", "hasUserRestriction", "null", "val", "setUserRestriction", "null", "val", "getUserRestrictions", "null", "val", "getDefaultUserRestrictions", "null", "val", "setDefaultUserRestrictions", "null", "val", "hasBaseUserRestriction", "null", "val", "getUserRestrictionSource", "null", "val", "getUserRestrictionSources", "null", "val", "isAdminUser", "null", "val", "isManagedProfile", "null", "val", "isGuestUser", "null", "val", "isSystemUser", "null", "val", "isMainUser", "null", "val", "isDemoUser", "null", "val", "isProfile", "null", "val", "removeUserWhenPossible", "null", "val", "markGuestForDeletion", "null", "val", "getUserSwitchability", "null", "val", "isSwitchableUser", "null", "val", "requestQuietModeEnabled", "null", "val", "isQuietModeEnabled", "null", "val", "isSameProfileGroup", "null", "val", "getApplicationRestrictions", "null", "val", "setApplicationRestrictions", "null", "val", "setApplicationRestrictionsManagingPackage", "null", "val", "getApplicationRestrictionsManagingPackage", "null", "val", "getUserType", "null", "val", "isUserType", "null", "val", "getMainUser", "null", "val", "isHeadlessSystemUserMode", "null", "val", "isVisibleBackgroundUsersEnabled", "null", "val", "getGuestUser", "null", "val", "createGuest", "null", "val", "canAddMoreManagedProfiles", "null", "val", "getMaxManagedProfiles", "null", "val", "myUserId", "null", "val", "myUserHandle", "null", "val", "getIdentifier", "null", "val", "isEphemeral", "null", "val", "null", "val", "isIsolated", "null", "val", "isSdkSandbox", "null", "val", "isSharedAppGid", "null", "val", "getAppId", "null", "val", "getUid", "null", "val", "getUserId", "null", "val", "getSharedAppGid", "null", "val", "isAdmin", "null", "val", "isGuest", "null", "val", "isPrimary", "null", "val", "isRestricted", "null", "val", "null", "val", "null", "val", "isCloneProfile", "null", "val", "isPrivateProfile", "null", "val", "isCommunalProfile", "null", "val", "isSupervisingProfile", "null", "val", "USER_SERVICE", "null", "val", "DISALLOW_ADD_USER", "null", "val", "DISALLOW_REMOVE_USER", "null", "val", "DISALLOW_ADD_MANAGED_PROFILE", "null", "val", "DISALLOW_REMOVE_MANAGED_PROFILE", "null", "val", "DISALLOW_USER_SWITCH", "null", "val", "DISALLOW_SET_USER_ICON", "null", "val", "ACTION_USER_ADDED", "null", "val", "ACTION_USER_REMOVED", "null", "val", "ACTION_USER_SWITCHED", "null", "val", "ACTION_USER_STARTED", "null", "val", "ACTION_USER_STOPPED", "null", "val", "ACTION_USER_PRESENT", "null", "val", "ACTION_USER_UNLOCKED", "null", "val", "ACTION_USER_INITIALIZE", "null", "val", "ACTION_USER_INFO_CHANGED", "null", "val", "ACTION_MANAGED_PROFILE_ADDED", "null", "val", "ACTION_MANAGED_PROFILE_REMOVED", "null", "val", "ACTION_MANAGED_PROFILE_UNLOCKED", "null", "val", "ACTION_MANAGED_PROFILE_AVAILABLE", "null", "val", "ACTION_MANAGED_PROFILE_UNAVAILABLE", "null", "val", "ACTION_PROFILE_ACCESSIBLE", "null", "val", "ACTION_PROFILE_INACCESSIBLE", "null", "val", "ACTION_USER_BACKGROUND", "null", "val", "ACTION_USER_FOREGROUND", "null", "val", "ACTION_MAIN_USER_CHANGED", "null", "val", "EXTRA_USER", "null", "val", "EXTRA_USER_HANDLE", "null", "val", "EXTRA_RESTRICTIONS_BUNDLE", "null", "val", "FLAG_PRIMARY", "null", "val", "FLAG_ADMIN", "null", "val", "FLAG_GUEST", "null", "val", "FLAG_RESTRICTED", "null", "val", "FLAG_INITIALIZED", "null", "val", "FLAG_MANAGED_PROFILE", "null", "val", "FLAG_DISABLED", "null", "val", "FLAG_QUIET_MODE", "null", "val", "FLAG_EPHEMERAL", "null", "val", "FLAG_DEMO", "null", "val", "FLAG_FULL", "null", "val", "FLAG_SYSTEM", "null", "val", "FLAG_MAIN", "null", "val", "FLAG_PROFILE", "null", "val", "FLAG_CLONE_PROFILE", "null", "val", "FLAG_PRIVATE_PROFILE", "null", "val", "FLAG_COMMUNAL_PROFILE", "null", "val", "USER_TYPE_FULL_SYSTEM", "null", "val", "USER_TYPE_FULL_SECONDARY", "null", "val", "USER_TYPE_FULL_GUEST", "null", "val", "USER_TYPE_FULL_DEMO", "null", "val", "USER_TYPE_PROFILE_MANAGED", "null", "val", "USER_TYPE_PROFILE_CLONE", "null", "val", "USER_TYPE_PROFILE_PRIVATE", "null", "val", "USER_TYPE_PROFILE_COMMUNAL", "null", "val", "USER_TYPE_SYSTEM_HEADLESS", "null", "val", "USER_ALL", "null", "val", "USER_CURRENT", "null", "val", "USER_CURRENT_OR_SELF", "null", "val", "USER_SYSTEM", "null", "val", "USER_OWNER", "null", "val", "USER_NULL", "null", "val", "SWITCHABILITY_STATUS_OK", "null", "val", "SWITCHABILITY_STATUS_USER_SWITCH_DISALLOWED", "null", "val", "SWITCHABILITY_STATUS_SYSTEM_USER_LOCKED", "null", "val", "SWITCHABILITY_STATUS_INSUFFICIENT_PERMISSIONS", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: getUserProfiles = null; val a1: getUserProfile = null; val a2: getProfileParent = null; val a3: isUserUnlocked = null; val a4: isUserRunning = null; val a5: isUserUnlockingOrUnlocked = null; val a6: isUserAGoat = null; val a7: getUserName = null; val a8: createUser = null; val a9: createProfileForUser = null; val a10: removeUser = null; val a11: getUserCount = null; val a12: getMaxSupportedUsers = null; val a13: supportsMultipleUsers = null; val a14: getUsers = null; val a15: getAliveUsers = null; val a16: getUserInfo = null; val a17: getUserSerialNumber = null; val a18: getUserHandleForSerialNumber = null; val a19: getSerialNumberForUser = null; val a20: hasUserRestriction = null; val a21: setUserRestriction = null; val a22: getUserRestrictions = null; val a23: getDefaultUserRestrictions = null; val a24: setDefaultUserRestrictions = null; val a25: hasBaseUserRestriction = null; val a26: getUserRestrictionSource = null; val a27: getUserRestrictionSources = null; val a28: isAdminUser = null; val a29: isManagedProfile = null; val a30: isGuestUser = null; val a31: isSystemUser = null; val a32: isMainUser = null; val a33: isDemoUser = null; val a34: isProfile = null; val a35: removeUserWhenPossible = null; val a36: markGuestForDeletion = null; val a37: getUserSwitchability = null; val a38: isSwitchableUser = null; val a39: requestQuietModeEnabled = null; val a40: isQuietModeEnabled = null; val a41: isSameProfileGroup = null; val a42: getApplicationRestrictions = null; val a43: setApplicationRestrictions = null; val a44: setApplicationRestrictionsManagingPackage = null; val a45: getApplicationRestrictionsManagingPackage = null; val a46: getUserType = null; val a47: isUserType = null; val a48: getMainUser = null; val a49: isHeadlessSystemUserMode = null; val a50: isVisibleBackgroundUsersEnabled = null; val a51: getGuestUser = null; val a52: createGuest = null; val a53: canAddMoreManagedProfiles = null; val a54: getMaxManagedProfiles = null; val a55: myUserId = null; val a56: myUserHandle = null; val a57: getIdentifier = null; val a58: isEphemeral = null; val a59: isApp = null; val a60: isIsolated = null; val a61: isSdkSandbox = null; val a62: isSharedAppGid = null; val a63: getAppId = null; val a64: getUid = null; val a65: getUserId = null; val a66: getSharedAppGid = null; val a67: isAdmin = null; val a68: isGuest = null; val a69: isPrimary = null; val a70: isRestricted = null; val a71: isEnabled = null; val a72: isFull = null; val a73: isCloneProfile = null; val a74: isPrivateProfile = null; val a75: isCommunalProfile = null; val a76: isSupervisingProfile = null; val a77: USER_SERVICE = null; val a78: DISALLOW_ADD_USER = null; val a79: DISALLOW_REMOVE_USER = null; val a80: DISALLOW_ADD_MANAGED_PROFILE = null; val a81: DISALLOW_REMOVE_MANAGED_PROFILE = null; val a82: DISALLOW_USER_SWITCH = null; val a83: DISALLOW_SET_USER_ICON = null; val a84: ACTION_USER_ADDED = null; val a85: ACTION_USER_REMOVED = null; val a86: ACTION_USER_SWITCHED = null; val a87: ACTION_USER_STARTED = null; val a88: ACTION_USER_STOPPED = null; val a89: ACTION_USER_PRESENT = null; val a90: ACTION_USER_UNLOCKED = null; val a91: ACTION_USER_INITIALIZE = null; val a92: ACTION_USER_INFO_CHANGED = null; val a93: ACTION_MANAGED_PROFILE_ADDED = null; val a94: ACTION_MANAGED_PROFILE_REMOVED = null; val a95: ACTION_MANAGED_PROFILE_UNLOCKED = null; val a96: ACTION_MANAGED_PROFILE_AVAILABLE = null; val a97: ACTION_MANAGED_PROFILE_UNAVAILABLE = null; val a98: ACTION_PROFILE_ACCESSIBLE = null; val a99: ACTION_PROFILE_INACCESSIBLE = null; val a100: ACTION_USER_BACKGROUND = null; val a101: ACTION_USER_FOREGROUND = null; val a102: ACTION_MAIN_USER_CHANGED = null; val a103: EXTRA_USER = null; val a104: EXTRA_USER_HANDLE = null; val a105: EXTRA_RESTRICTIONS_BUNDLE = null; val a106: FLAG_PRIMARY = null; val a107: FLAG_ADMIN = null; val a108: FLAG_GUEST = null; val a109: FLAG_RESTRICTED = null; val a110: FLAG_INITIALIZED = null; val a111: FLAG_MANAGED_PROFILE = null; val a112: FLAG_DISABLED = null; val a113: FLAG_QUIET_MODE = null; val a114: FLAG_EPHEMERAL = null; val a115: FLAG_DEMO = null; val a116: FLAG_FULL = null; val a117: FLAG_SYSTEM = null; val a118: FLAG_MAIN = null; val a119: FLAG_PROFILE = null; val a120: FLAG_CLONE_PROFILE = null; val a121: FLAG_PRIVATE_PROFILE = null; val a122: FLAG_COMMUNAL_PROFILE = null; val a123: USER_TYPE_FULL_SYSTEM = null; val a124: USER_TYPE_FULL_SECONDARY = null; val a125: USER_TYPE_FULL_GUEST = null; val a126: USER_TYPE_FULL_DEMO = null; val a127: USER_TYPE_PROFILE_MANAGED = null; val a128: USER_TYPE_PROFILE_CLONE = null; val a129: USER_TYPE_PROFILE_PRIVATE = null; val a130: USER_TYPE_PROFILE_COMMUNAL = null; val a131: USER_TYPE_SYSTEM_HEADLESS = null; val a132: USER_ALL = null; val a133: USER_CURRENT = null; val a134: USER_CURRENT_OR_SELF = null; val a135: USER_SYSTEM = null; val a136: USER_OWNER = null; val a137: USER_NULL = null; val a138: SWITCHABILITY_STATUS_OK = null; val a139: SWITCHABILITY_STATUS_USER_SWITCH_DISALLOWED = null; val a140: SWITCHABILITY_STATUS_SYSTEM_USER_LOCKED = null; val a141: SWITCHABILITY_STATUS_INSUFFICIENT_PERMISSIONS = null; val a142: user = null; val a143: profile = null; val a144: guest = null; val a145: admin = null; val a146: android = null; val a147: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: getUserProfiles = null; val a1: getUserProfile = null; val a2: getProfileParent = null; val a3: isUserUnlocked = null; val a4: isUserRunning = null; val a5: isUserUnlockingOrUnlocked = null; val a6: isUserAGoat = null; val a7: getUserName = null; val a8: createUser = null; val a9: createProfileForUser = null; val a10: removeUser = null; val a11: getUserCount = null; val a12: getMaxSupportedUsers = null; val a13: supportsMultipleUsers = null; val a14: getUsers = null; val a15: getAliveUsers = null; val a16: getUserInfo = null; val a17: getUserSerialNumber = null; val a18: getUserHandleForSerialNumber = null; val a19: getSerialNumberForUser = null; val a20: hasUserRestriction = null; val a21: setUserRestriction = null; val a22: getUserRestrictions = null; val a23: getDefaultUserRestrictions = null; val a24: setDefaultUserRestrictions = null; val a25: hasBaseUserRestriction = null; val a26: getUserRestrictionSource = null; val a27: getUserRestrictionSources = null; val a28: isAdminUser = null; val a29: isManagedProfile = null; val a30: isGuestUser = null; val a31: isSystemUser = null; val a32: isMainUser = null; val a33: isDemoUser = null; val a34: isProfile = null; val a35: removeUserWhenPossible = null; val a36: markGuestForDeletion = null; val a37: getUserSwitchability = null; val a38: isSwitchableUser = null; val a39: requestQuietModeEnabled = null; val a40: isQuietModeEnabled = null; val a41: isSameProfileGroup = null; val a42: getApplicationRestrictions = null; val a43: setApplicationRestrictions = null; val a44: setApplicationRestrictionsManagingPackage = null; val a45: getApplicationRestrictionsManagingPackage = null; val a46: getUserType = null; val a47: isUserType = null; val a48: getMainUser = null; val a49: isHeadlessSystemUserMode = null; val a50: isVisibleBackgroundUsersEnabled = null; val a51: getGuestUser = null; val a52: createGuest = null; val a53: canAddMoreManagedProfiles = null; val a54: getMaxManagedProfiles = null; val a55: myUserId = null; val a56: myUserHandle = null; val a57: getIdentifier = null; val a58: isEphemeral = null; val a59: isApp = null; val a60: isIsolated = null; val a61: isSdkSandbox = null; val a62: isSharedAppGid = null; val a63: getAppId = null; val a64: getUid = null; val a65: getUserId = null; val a66: getSharedAppGid = null; val a67: isAdmin = null; val a68: isGuest = null; val a69: isPrimary = null; val a70: isRestricted = null; val a71: isEnabled = null; val a72: isFull = null; val a73: isCloneProfile = null; val a74: isPrivateProfile = null; val a75: isCommunalProfile = null; val a76: isSupervisingProfile = null; val a77: USER_SERVICE = null; val a78: DISALLOW_ADD_USER = null; val a79: DISALLOW_REMOVE_USER = null; val a80: DISALLOW_ADD_MANAGED_PROFILE = null; val a81: DISALLOW_REMOVE_MANAGED_PROFILE = null; val a82: DISALLOW_USER_SWITCH = null; val a83: DISALLOW_SET_USER_ICON = null; val a84: ACTION_USER_ADDED = null; val a85: ACTION_USER_REMOVED = null; val a86: ACTION_USER_SWITCHED = null; val a87: ACTION_USER_STARTED = null; val a88: ACTION_USER_STOPPED = null; val a89: ACTION_USER_PRESENT = null; val a90: ACTION_USER_UNLOCKED = null; val a91: ACTION_USER_INITIALIZE = null; val a92: ACTION_USER_INFO_CHANGED = null; val a93: ACTION_MANAGED_PROFILE_ADDED = null; val a94: ACTION_MANAGED_PROFILE_REMOVED = null; val a95: ACTION_MANAGED_PROFILE_UNLOCKED = null; val a96: ACTION_MANAGED_PROFILE_AVAILABLE = null; val a97: ACTION_MANAGED_PROFILE_UNAVAILABLE = null; val a98: ACTION_PROFILE_ACCESSIBLE = null; val a99: ACTION_PROFILE_INACCESSIBLE = null; val a100: ACTION_USER_BACKGROUND = null; val a101: ACTION_USER_FOREGROUND = null; val a102: ACTION_MAIN_USER_CHANGED = null; val a103: EXTRA_USER = null; val a104: EXTRA_USER_HANDLE = null; val a105: EXTRA_RESTRICTIONS_BUNDLE = null; val a106: FLAG_PRIMARY = null; val a107: FLAG_ADMIN = null; val a108: FLAG_GUEST = null; val a109: FLAG_RESTRICTED = null; val a110: FLAG_INITIALIZED = null; val a111: FLAG_MANAGED_PROFILE = null; val a112: FLAG_DISABLED = null; val a113: FLAG_QUIET_MODE = null; val a114: FLAG_EPHEMERAL = null; val a115: FLAG_DEMO = null; val a116: FLAG_FULL = null; val a117: FLAG_SYSTEM = null; val a118: FLAG_MAIN = null; val a119: FLAG_PROFILE = null; val a120: FLAG_CLONE_PROFILE = null; val a121: FLAG_PRIVATE_PROFILE = null; val a122: FLAG_COMMUNAL_PROFILE = null; val a123: USER_TYPE_FULL_SYSTEM = null; val a124: USER_TYPE_FULL_SECONDARY = null; val a125: USER_TYPE_FULL_GUEST = null; val a126: USER_TYPE_FULL_DEMO = null; val a127: USER_TYPE_PROFILE_MANAGED = null; val a128: USER_TYPE_PROFILE_CLONE = null; val a129: USER_TYPE_PROFILE_PRIVATE = null; val a130: USER_TYPE_PROFILE_COMMUNAL = null; val a131: USER_TYPE_SYSTEM_HEADLESS = null; val a132: USER_ALL = null; val a133: USER_CURRENT = null; val a134: USER_CURRENT_OR_SELF = null; val a135: USER_SYSTEM = null; val a136: USER_OWNER = null; val a137: USER_NULL = null; val a138: SWITCHABILITY_STATUS_OK = null; val a139: SWITCHABILITY_STATUS_USER_SWITCH_DISALLOWED = null; val a140: SWITCHABILITY_STATUS_SYSTEM_USER_LOCKED = null; val a141: SWITCHABILITY_STATUS_INSUFFICIENT_PERMISSIONS = null; val a142: user = null; val a143: profile = null; val a144: guest = null; val a145: admin = null; val a146: android = null; val a147: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun usermanager392JsSwiftGroovyObjc() {
        // v0.1.392 usermanager audit: JS window and UserManager dye as before, Swift UserManager stays plain, Groovy UserManagerCompat dyes, ObjC UserManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "UserManager", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = UserManager; const a1 = UserHandle; const a2 = UserInfo; const a3 = User; const a4 = user; const a5 = profile; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = UserManager; const a1 = UserHandle; const a2 = UserInfo; const a3 = User; const a4 = user; const a5 = profile; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "UserManager", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = UserManager; const a1 = UserHandle; const a2 = UserInfo; const a3 = User; const a4 = user; const a5 = profile; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = UserManager; const a1 = UserHandle; const a2 = UserInfo; const a3 = User; const a4 = user; const a5 = profile; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "UserManager", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: UserManager = x; let a1: UserHandle = x; let a2: UserInfo = x; let a3: User = x; let a4: user = x; let a5: profile = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: UserManager = x; let a1: UserHandle = x; let a2: UserInfo = x; let a3: User = x; let a4: user = x; let a5: profile = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "UserManager", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: UserManager = x; let a1: UserHandle = x; let a2: UserInfo = x; let a3: User = x; let a4: user = x; let a5: profile = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: UserManager = x; let a1: UserHandle = x; let a2: UserInfo = x; let a3: User = x; let a4: user = x; let a5: profile = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "UserInfo", "var", "UserDefaults", "var", "NSUserActivity", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: UserManager = x; var a1: UserHandle = x; var a2: UserInfo = x; var a3: UserDefaults = x; var a4: NSUserActivity = x; var a5: user = x; var a6: profile = x; var a7: foundation = x; var a8: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UserManager = x; var a1: UserHandle = x; var a2: UserInfo = x; var a3: UserDefaults = x; var a4: NSUserActivity = x; var a5: user = x; var a6: profile = x; var a7: foundation = x; var a8: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "UserInfo", "var", "UserDefaults", "var", "NSUserActivity", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: UserManager = x; var a1: UserHandle = x; var a2: UserInfo = x; var a3: UserDefaults = x; var a4: NSUserActivity = x; var a5: user = x; var a6: profile = x; var a7: foundation = x; var a8: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UserManager = x; var a1: UserHandle = x; var a2: UserInfo = x; var a3: UserDefaults = x; var a4: NSUserActivity = x; var a5: user = x; var a6: profile = x; var a7: foundation = x; var a8: uikit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("UserManager", "null", "UserHandle", "null", "UserInfo", "null", "null", "Profile", "null", "UserManagerCompat", "null", "UserHandleCompat", "null", "IUserManager", "null", "UserManagerService", "null", "UserManagerInternal", "null", "UserLifecycleListener", "null", "UserSwitchObserver", "null", "IUserSwitchObserver", "null", "LauncherUserInfo", "null", "UserIconInfo", "null", "UserTypeDetails", "null", "UserProperties", "null", "CrossProfileApps", "null", "RestrictionsManager", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("UserManager a0 = null; UserHandle a1 = null; UserInfo a2 = null; User a3 = null; Profile a4 = null; UserManagerCompat a5 = null; UserHandleCompat a6 = null; IUserManager a7 = null; UserManagerService a8 = null; UserManagerInternal a9 = null; UserLifecycleListener a10 = null; UserSwitchObserver a11 = null; IUserSwitchObserver a12 = null; LauncherUserInfo a13 = null; UserIconInfo a14 = null; UserTypeDetails a15 = null; UserProperties a16 = null; CrossProfileApps a17 = null; RestrictionsManager a18 = null; EnforcingUser a19 = null; user a20 = null; profile a21 = null; guest a22 = null; admin a23 = null; android a24 = null; androidx a25 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("UserManager a0 = null; UserHandle a1 = null; UserInfo a2 = null; User a3 = null; Profile a4 = null; UserManagerCompat a5 = null; UserHandleCompat a6 = null; IUserManager a7 = null; UserManagerService a8 = null; UserManagerInternal a9 = null; UserLifecycleListener a10 = null; UserSwitchObserver a11 = null; IUserSwitchObserver a12 = null; LauncherUserInfo a13 = null; UserIconInfo a14 = null; UserTypeDetails a15 = null; UserProperties a16 = null; CrossProfileApps a17 = null; RestrictionsManager a18 = null; EnforcingUser a19 = null; user a20 = null; profile a21 = null; guest a22 = null; admin a23 = null; android a24 = null; androidx a25 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("getUserProfiles", "null", "getUserProfile", "null", "getProfileParent", "null", "isUserUnlocked", "null", "isUserRunning", "null", "isUserUnlockingOrUnlocked", "null", "isUserAGoat", "null", "getUserName", "null", "createUser", "null", "createProfileForUser", "null", "removeUser", "null", "getUserCount", "null", "getMaxSupportedUsers", "null", "supportsMultipleUsers", "null", "getUsers", "null", "getAliveUsers", "null", "getUserInfo", "null", "getUserSerialNumber", "null", "getUserHandleForSerialNumber", "null", "getSerialNumberForUser", "null", "hasUserRestriction", "null", "setUserRestriction", "null", "getUserRestrictions", "null", "getDefaultUserRestrictions", "null", "setDefaultUserRestrictions", "null", "hasBaseUserRestriction", "null", "getUserRestrictionSource", "null", "getUserRestrictionSources", "null", "isAdminUser", "null", "isManagedProfile", "null", "isGuestUser", "null", "isSystemUser", "null", "isMainUser", "null", "isDemoUser", "null", "isProfile", "null", "removeUserWhenPossible", "null", "markGuestForDeletion", "null", "getUserSwitchability", "null", "isSwitchableUser", "null", "requestQuietModeEnabled", "null", "isQuietModeEnabled", "null", "isSameProfileGroup", "null", "getApplicationRestrictions", "null", "setApplicationRestrictions", "null", "setApplicationRestrictionsManagingPackage", "null", "getApplicationRestrictionsManagingPackage", "null", "getUserType", "null", "isUserType", "null", "getMainUser", "null", "isHeadlessSystemUserMode", "null", "isVisibleBackgroundUsersEnabled", "null", "getGuestUser", "null", "createGuest", "null", "canAddMoreManagedProfiles", "null", "getMaxManagedProfiles", "null", "myUserId", "null", "myUserHandle", "null", "getIdentifier", "null", "isEphemeral", "null", "null", "isIsolated", "null", "isSdkSandbox", "null", "isSharedAppGid", "null", "getAppId", "null", "getUid", "null", "getUserId", "null", "getSharedAppGid", "null", "isAdmin", "null", "isGuest", "null", "isPrimary", "null", "isRestricted", "null", "null", "null", "isCloneProfile", "null", "isPrivateProfile", "null", "isCommunalProfile", "null", "isSupervisingProfile", "null", "USER_SERVICE", "null", "DISALLOW_ADD_USER", "null", "DISALLOW_REMOVE_USER", "null", "DISALLOW_ADD_MANAGED_PROFILE", "null", "DISALLOW_REMOVE_MANAGED_PROFILE", "null", "DISALLOW_USER_SWITCH", "null", "DISALLOW_SET_USER_ICON", "null", "ACTION_USER_ADDED", "null", "ACTION_USER_REMOVED", "null", "ACTION_USER_SWITCHED", "null", "ACTION_USER_STARTED", "null", "ACTION_USER_STOPPED", "null", "ACTION_USER_PRESENT", "null", "ACTION_USER_UNLOCKED", "null", "ACTION_USER_INITIALIZE", "null", "ACTION_USER_INFO_CHANGED", "null", "ACTION_MANAGED_PROFILE_ADDED", "null", "ACTION_MANAGED_PROFILE_REMOVED", "null", "ACTION_MANAGED_PROFILE_UNLOCKED", "null", "ACTION_MANAGED_PROFILE_AVAILABLE", "null", "ACTION_MANAGED_PROFILE_UNAVAILABLE", "null", "ACTION_PROFILE_ACCESSIBLE", "null", "ACTION_PROFILE_INACCESSIBLE", "null", "ACTION_USER_BACKGROUND", "null", "ACTION_USER_FOREGROUND", "null", "ACTION_MAIN_USER_CHANGED", "null", "EXTRA_USER", "null", "EXTRA_USER_HANDLE", "null", "EXTRA_RESTRICTIONS_BUNDLE", "null", "FLAG_PRIMARY", "null", "FLAG_ADMIN", "null", "FLAG_GUEST", "null", "FLAG_RESTRICTED", "null", "FLAG_INITIALIZED", "null", "FLAG_MANAGED_PROFILE", "null", "FLAG_DISABLED", "null", "FLAG_QUIET_MODE", "null", "FLAG_EPHEMERAL", "null", "FLAG_DEMO", "null", "FLAG_FULL", "null", "FLAG_SYSTEM", "null", "FLAG_MAIN", "null", "FLAG_PROFILE", "null", "FLAG_CLONE_PROFILE", "null", "FLAG_PRIVATE_PROFILE", "null", "FLAG_COMMUNAL_PROFILE", "null", "USER_TYPE_FULL_SYSTEM", "null", "USER_TYPE_FULL_SECONDARY", "null", "USER_TYPE_FULL_GUEST", "null", "USER_TYPE_FULL_DEMO", "null", "USER_TYPE_PROFILE_MANAGED", "null", "USER_TYPE_PROFILE_CLONE", "null", "USER_TYPE_PROFILE_PRIVATE", "null", "USER_TYPE_PROFILE_COMMUNAL", "null", "USER_TYPE_SYSTEM_HEADLESS", "null", "USER_ALL", "null", "USER_CURRENT", "null", "USER_CURRENT_OR_SELF", "null", "USER_SYSTEM", "null", "USER_OWNER", "null", "USER_NULL", "null", "SWITCHABILITY_STATUS_OK", "null", "SWITCHABILITY_STATUS_USER_SWITCH_DISALLOWED", "null", "SWITCHABILITY_STATUS_SYSTEM_USER_LOCKED", "null", "SWITCHABILITY_STATUS_INSUFFICIENT_PERMISSIONS", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("getUserProfiles a0 = null; getUserProfile a1 = null; getProfileParent a2 = null; isUserUnlocked a3 = null; isUserRunning a4 = null; isUserUnlockingOrUnlocked a5 = null; isUserAGoat a6 = null; getUserName a7 = null; createUser a8 = null; createProfileForUser a9 = null; removeUser a10 = null; getUserCount a11 = null; getMaxSupportedUsers a12 = null; supportsMultipleUsers a13 = null; getUsers a14 = null; getAliveUsers a15 = null; getUserInfo a16 = null; getUserSerialNumber a17 = null; getUserHandleForSerialNumber a18 = null; getSerialNumberForUser a19 = null; hasUserRestriction a20 = null; setUserRestriction a21 = null; getUserRestrictions a22 = null; getDefaultUserRestrictions a23 = null; setDefaultUserRestrictions a24 = null; hasBaseUserRestriction a25 = null; getUserRestrictionSource a26 = null; getUserRestrictionSources a27 = null; isAdminUser a28 = null; isManagedProfile a29 = null; isGuestUser a30 = null; isSystemUser a31 = null; isMainUser a32 = null; isDemoUser a33 = null; isProfile a34 = null; removeUserWhenPossible a35 = null; markGuestForDeletion a36 = null; getUserSwitchability a37 = null; isSwitchableUser a38 = null; requestQuietModeEnabled a39 = null; isQuietModeEnabled a40 = null; isSameProfileGroup a41 = null; getApplicationRestrictions a42 = null; setApplicationRestrictions a43 = null; setApplicationRestrictionsManagingPackage a44 = null; getApplicationRestrictionsManagingPackage a45 = null; getUserType a46 = null; isUserType a47 = null; getMainUser a48 = null; isHeadlessSystemUserMode a49 = null; isVisibleBackgroundUsersEnabled a50 = null; getGuestUser a51 = null; createGuest a52 = null; canAddMoreManagedProfiles a53 = null; getMaxManagedProfiles a54 = null; myUserId a55 = null; myUserHandle a56 = null; getIdentifier a57 = null; isEphemeral a58 = null; isApp a59 = null; isIsolated a60 = null; isSdkSandbox a61 = null; isSharedAppGid a62 = null; getAppId a63 = null; getUid a64 = null; getUserId a65 = null; getSharedAppGid a66 = null; isAdmin a67 = null; isGuest a68 = null; isPrimary a69 = null; isRestricted a70 = null; isEnabled a71 = null; isFull a72 = null; isCloneProfile a73 = null; isPrivateProfile a74 = null; isCommunalProfile a75 = null; isSupervisingProfile a76 = null; USER_SERVICE a77 = null; DISALLOW_ADD_USER a78 = null; DISALLOW_REMOVE_USER a79 = null; DISALLOW_ADD_MANAGED_PROFILE a80 = null; DISALLOW_REMOVE_MANAGED_PROFILE a81 = null; DISALLOW_USER_SWITCH a82 = null; DISALLOW_SET_USER_ICON a83 = null; ACTION_USER_ADDED a84 = null; ACTION_USER_REMOVED a85 = null; ACTION_USER_SWITCHED a86 = null; ACTION_USER_STARTED a87 = null; ACTION_USER_STOPPED a88 = null; ACTION_USER_PRESENT a89 = null; ACTION_USER_UNLOCKED a90 = null; ACTION_USER_INITIALIZE a91 = null; ACTION_USER_INFO_CHANGED a92 = null; ACTION_MANAGED_PROFILE_ADDED a93 = null; ACTION_MANAGED_PROFILE_REMOVED a94 = null; ACTION_MANAGED_PROFILE_UNLOCKED a95 = null; ACTION_MANAGED_PROFILE_AVAILABLE a96 = null; ACTION_MANAGED_PROFILE_UNAVAILABLE a97 = null; ACTION_PROFILE_ACCESSIBLE a98 = null; ACTION_PROFILE_INACCESSIBLE a99 = null; ACTION_USER_BACKGROUND a100 = null; ACTION_USER_FOREGROUND a101 = null; ACTION_MAIN_USER_CHANGED a102 = null; EXTRA_USER a103 = null; EXTRA_USER_HANDLE a104 = null; EXTRA_RESTRICTIONS_BUNDLE a105 = null; FLAG_PRIMARY a106 = null; FLAG_ADMIN a107 = null; FLAG_GUEST a108 = null; FLAG_RESTRICTED a109 = null; FLAG_INITIALIZED a110 = null; FLAG_MANAGED_PROFILE a111 = null; FLAG_DISABLED a112 = null; FLAG_QUIET_MODE a113 = null; FLAG_EPHEMERAL a114 = null; FLAG_DEMO a115 = null; FLAG_FULL a116 = null; FLAG_SYSTEM a117 = null; FLAG_MAIN a118 = null; FLAG_PROFILE a119 = null; FLAG_CLONE_PROFILE a120 = null; FLAG_PRIVATE_PROFILE a121 = null; FLAG_COMMUNAL_PROFILE a122 = null; USER_TYPE_FULL_SYSTEM a123 = null; USER_TYPE_FULL_SECONDARY a124 = null; USER_TYPE_FULL_GUEST a125 = null; USER_TYPE_FULL_DEMO a126 = null; USER_TYPE_PROFILE_MANAGED a127 = null; USER_TYPE_PROFILE_CLONE a128 = null; USER_TYPE_PROFILE_PRIVATE a129 = null; USER_TYPE_PROFILE_COMMUNAL a130 = null; USER_TYPE_SYSTEM_HEADLESS a131 = null; USER_ALL a132 = null; USER_CURRENT a133 = null; USER_CURRENT_OR_SELF a134 = null; USER_SYSTEM a135 = null; USER_OWNER a136 = null; USER_NULL a137 = null; SWITCHABILITY_STATUS_OK a138 = null; SWITCHABILITY_STATUS_USER_SWITCH_DISALLOWED a139 = null; SWITCHABILITY_STATUS_SYSTEM_USER_LOCKED a140 = null; SWITCHABILITY_STATUS_INSUFFICIENT_PERMISSIONS a141 = null; user a142 = null; profile a143 = null; guest a144 = null; admin a145 = null; android a146 = null; androidx a147 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("getUserProfiles a0 = null; getUserProfile a1 = null; getProfileParent a2 = null; isUserUnlocked a3 = null; isUserRunning a4 = null; isUserUnlockingOrUnlocked a5 = null; isUserAGoat a6 = null; getUserName a7 = null; createUser a8 = null; createProfileForUser a9 = null; removeUser a10 = null; getUserCount a11 = null; getMaxSupportedUsers a12 = null; supportsMultipleUsers a13 = null; getUsers a14 = null; getAliveUsers a15 = null; getUserInfo a16 = null; getUserSerialNumber a17 = null; getUserHandleForSerialNumber a18 = null; getSerialNumberForUser a19 = null; hasUserRestriction a20 = null; setUserRestriction a21 = null; getUserRestrictions a22 = null; getDefaultUserRestrictions a23 = null; setDefaultUserRestrictions a24 = null; hasBaseUserRestriction a25 = null; getUserRestrictionSource a26 = null; getUserRestrictionSources a27 = null; isAdminUser a28 = null; isManagedProfile a29 = null; isGuestUser a30 = null; isSystemUser a31 = null; isMainUser a32 = null; isDemoUser a33 = null; isProfile a34 = null; removeUserWhenPossible a35 = null; markGuestForDeletion a36 = null; getUserSwitchability a37 = null; isSwitchableUser a38 = null; requestQuietModeEnabled a39 = null; isQuietModeEnabled a40 = null; isSameProfileGroup a41 = null; getApplicationRestrictions a42 = null; setApplicationRestrictions a43 = null; setApplicationRestrictionsManagingPackage a44 = null; getApplicationRestrictionsManagingPackage a45 = null; getUserType a46 = null; isUserType a47 = null; getMainUser a48 = null; isHeadlessSystemUserMode a49 = null; isVisibleBackgroundUsersEnabled a50 = null; getGuestUser a51 = null; createGuest a52 = null; canAddMoreManagedProfiles a53 = null; getMaxManagedProfiles a54 = null; myUserId a55 = null; myUserHandle a56 = null; getIdentifier a57 = null; isEphemeral a58 = null; isApp a59 = null; isIsolated a60 = null; isSdkSandbox a61 = null; isSharedAppGid a62 = null; getAppId a63 = null; getUid a64 = null; getUserId a65 = null; getSharedAppGid a66 = null; isAdmin a67 = null; isGuest a68 = null; isPrimary a69 = null; isRestricted a70 = null; isEnabled a71 = null; isFull a72 = null; isCloneProfile a73 = null; isPrivateProfile a74 = null; isCommunalProfile a75 = null; isSupervisingProfile a76 = null; USER_SERVICE a77 = null; DISALLOW_ADD_USER a78 = null; DISALLOW_REMOVE_USER a79 = null; DISALLOW_ADD_MANAGED_PROFILE a80 = null; DISALLOW_REMOVE_MANAGED_PROFILE a81 = null; DISALLOW_USER_SWITCH a82 = null; DISALLOW_SET_USER_ICON a83 = null; ACTION_USER_ADDED a84 = null; ACTION_USER_REMOVED a85 = null; ACTION_USER_SWITCHED a86 = null; ACTION_USER_STARTED a87 = null; ACTION_USER_STOPPED a88 = null; ACTION_USER_PRESENT a89 = null; ACTION_USER_UNLOCKED a90 = null; ACTION_USER_INITIALIZE a91 = null; ACTION_USER_INFO_CHANGED a92 = null; ACTION_MANAGED_PROFILE_ADDED a93 = null; ACTION_MANAGED_PROFILE_REMOVED a94 = null; ACTION_MANAGED_PROFILE_UNLOCKED a95 = null; ACTION_MANAGED_PROFILE_AVAILABLE a96 = null; ACTION_MANAGED_PROFILE_UNAVAILABLE a97 = null; ACTION_PROFILE_ACCESSIBLE a98 = null; ACTION_PROFILE_INACCESSIBLE a99 = null; ACTION_USER_BACKGROUND a100 = null; ACTION_USER_FOREGROUND a101 = null; ACTION_MAIN_USER_CHANGED a102 = null; EXTRA_USER a103 = null; EXTRA_USER_HANDLE a104 = null; EXTRA_RESTRICTIONS_BUNDLE a105 = null; FLAG_PRIMARY a106 = null; FLAG_ADMIN a107 = null; FLAG_GUEST a108 = null; FLAG_RESTRICTED a109 = null; FLAG_INITIALIZED a110 = null; FLAG_MANAGED_PROFILE a111 = null; FLAG_DISABLED a112 = null; FLAG_QUIET_MODE a113 = null; FLAG_EPHEMERAL a114 = null; FLAG_DEMO a115 = null; FLAG_FULL a116 = null; FLAG_SYSTEM a117 = null; FLAG_MAIN a118 = null; FLAG_PROFILE a119 = null; FLAG_CLONE_PROFILE a120 = null; FLAG_PRIVATE_PROFILE a121 = null; FLAG_COMMUNAL_PROFILE a122 = null; USER_TYPE_FULL_SYSTEM a123 = null; USER_TYPE_FULL_SECONDARY a124 = null; USER_TYPE_FULL_GUEST a125 = null; USER_TYPE_FULL_DEMO a126 = null; USER_TYPE_PROFILE_MANAGED a127 = null; USER_TYPE_PROFILE_CLONE a128 = null; USER_TYPE_PROFILE_PRIVATE a129 = null; USER_TYPE_PROFILE_COMMUNAL a130 = null; USER_TYPE_SYSTEM_HEADLESS a131 = null; USER_ALL a132 = null; USER_CURRENT a133 = null; USER_CURRENT_OR_SELF a134 = null; USER_SYSTEM a135 = null; USER_OWNER a136 = null; USER_NULL a137 = null; SWITCHABILITY_STATUS_OK a138 = null; SWITCHABILITY_STATUS_USER_SWITCH_DISALLOWED a139 = null; SWITCHABILITY_STATUS_SYSTEM_USER_LOCKED a140 = null; SWITCHABILITY_STATUS_INSUFFICIENT_PERMISSIONS a141 = null; user a142 = null; profile a143 = null; guest a144 = null; admin a145 = null; android a146 = null; androidx a147 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "NSUserDefaults", "nil", "NSUserActivity", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UserManager *a0 = nil; UserHandle *a1 = nil; UserInfo *a2 = nil; NSUserDefaults *a3 = nil; NSUserActivity *a4 = nil; user *a5 = nil; profile *a6 = nil; foundation *a7 = nil; uikit *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UserManager *a0 = nil; UserHandle *a1 = nil; UserInfo *a2 = nil; NSUserDefaults *a3 = nil; NSUserActivity *a4 = nil; user *a5 = nil; profile *a6 = nil; foundation *a7 = nil; uikit *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "NSUserDefaults", "nil", "NSUserActivity", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UserManager *a0 = nil; UserHandle *a1 = nil; UserInfo *a2 = nil; NSUserDefaults *a3 = nil; NSUserActivity *a4 = nil; user *a5 = nil; profile *a6 = nil; foundation *a7 = nil; uikit *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UserManager *a0 = nil; UserHandle *a1 = nil; UserInfo *a2 = nil; NSUserDefaults *a3 = nil; NSUserActivity *a4 = nil; user *a5 = nil; profile *a6 = nil; foundation *a7 = nil; uikit *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun usermanager392DartCsHtmlPythonConfirm() {
        // v0.1.392 usermanager audit: Dart UserManager stays plain, C# UserHandle stays plain and UserManager dyes as before; HTML data-user and usermanager dye as before, Python UserManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "UserInfo", "var", "User", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: UserManager = x; var a1: UserHandle = x; var a2: UserInfo = x; var a3: User = x; var a4: user = x; var a5: profile = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UserManager = x; var a1: UserHandle = x; var a2: UserInfo = x; var a3: User = x; var a4: user = x; var a5: profile = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "UserInfo", "var", "User", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: UserManager = x; var a1: UserHandle = x; var a2: UserInfo = x; var a3: User = x; var a4: user = x; var a5: profile = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UserManager = x; var a1: UserHandle = x; var a2: UserInfo = x; var a3: User = x; var a4: user = x; var a5: profile = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("UserManager", "null", "null", "UserInfo", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("UserManager a0 = null; UserHandle a1 = null; UserInfo a2 = null; UserPrincipal a3 = null; user a4 = null; profile a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("UserManager a0 = null; UserHandle a1 = null; UserInfo a2 = null; UserPrincipal a3 = null; user a4 = null; profile a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("UserManager", "null", "null", "UserInfo", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("UserManager a0 = null; UserHandle a1 = null; UserInfo a2 = null; UserPrincipal a3 = null; user a4 = null; profile a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("UserManager a0 = null; UserHandle a1 = null; UserInfo a2 = null; UserPrincipal a3 = null; user a4 = null; profile a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-user", "usermanager", "</div", "<script", "</script"),
            keywords("<div data-user=\"app\" usermanager=\"x\"></div><script>const a = user;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-user=\"app\" usermanager=\"x\"></div><script>const a = user;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-user", "usermanager", "</div", "<script", "</script"),
            keywords("<div data-user=\"app\" usermanager=\"x\"></div><script>const a = user;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-user=\"app\" usermanager=\"x\"></div><script>const a = user;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = UserManager\nb = UserHandle\nc = UserInfo\nd = user\ne = profile\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = UserManager\nb = UserHandle\nc = UserInfo\nd = user\ne = profile\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = UserManager\nb = UserHandle\nc = UserInfo\nd = user\ne = profile\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = UserManager\nb = UserHandle\nc = UserInfo\nd = user\ne = profile\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: UserManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: UserManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 392\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 392\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 392\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 392\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = UserManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = UserManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 392; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 392; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 392\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 392\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 392\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 392\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 392; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 392; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 392; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 392; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: UserManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: UserManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 392\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 392\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 392\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 392\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = UserManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = UserManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 392; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 392; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 392\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 392\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 392\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 392\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 392; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 392; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 392; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 392; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("UserManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("UserManager true", SyntaxLanguage.PLAIN)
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
            keywords("UserManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("UserManager true", SyntaxLanguage.PLAIN)
        )
    }
}
