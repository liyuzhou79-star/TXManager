package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageFamilyTest: family audit tests
 * in v0.1.424 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageFamilyTest {

    @Test
    fun family424KotlinJavaScala() {
        // v0.1.424 family audit: Kotlin ParentalControls and DISALLOW_INSTALL_APPS, Java FamilyLink, Scala ParentalControls, DevicePolicyManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "DevicePolicyManager", "val", "UserManager", "val", "Builder", "val", "DISALLOW_ADD_USER", "val", "DISALLOW_CREATE_WINDOWS", "val", "DISALLOW_FACTORY_RESET", "val", "DISALLOW_SAFE_BOOT", "val", "DISALLOW_MOUNT_PHYSICAL_MEDIA", "val", "DISALLOW_ADJUST_VOLUME", "val", "DISALLOW_SYSTEM_ERROR_DIALOGS", "val", "addUserRestriction", "val", "clearUserRestriction", "val", "ParentalControls", "val", "FamilyLink", "val", "supervisedUser", "val", "isSupervisedUser", "val", "DISALLOW_INSTALL_APPS", "val", "DISALLOW_UNINSTALL_APPS", "val", "setApplicationRestrictions", "val", "getApplicationRestrictions", "val", "RestrictionEntry", "val", "RestrictionsManager", "val", "TYPE_CHOICE", "val", "TYPE_BOOLEAN", "val", "TYPE_INTEGER", "val", "TYPE_STRING", "val", "TYPE_MULTI_SELECT", "val", "TYPE_BUNDLE", "val", "TYPE_BUNDLE_ARRAY", "val", "setUserRestriction", "val", "hasUserRestriction", "val", "getUserRestrictions", "val", "DISALLOW_REMOVE_USER", "val", "DISALLOW_OUTGOING_CALLS", "val", "DISALLOW_SMS", "val", "DISALLOW_FUN", "val", "DISALLOW_CROSS_PROFILE_COPY_PASTE", "val", "DISALLOW_SHARE_LOCATION", "val", "DISALLOW_AIRPLANE_MODE", "val", "DISALLOW_AMBIENT_DISPLAY", "val", "DISALLOW_AUTOFILL", "val", "DISALLOW_BLUETOOTH", "val", "DISALLOW_CAMERA_TOGGLE", "val", "DISALLOW_CONFIG_BLUETOOTH", "val", "DISALLOW_CONFIG_CELL_BROADCASTS", "val", "DISALLOW_CONFIG_CREDENTIALS", "val", "DISALLOW_CONFIG_MOBILE_NETWORKS", "val", "DISALLOW_CONFIG_TETHERING", "val", "DISALLOW_CONFIG_VPN", "val", "DISALLOW_CONFIG_WIFI", "val", "DISALLOW_CONTENT_CAPTURE", "val", "DISALLOW_CONTENT_SUGGESTIONS", "val", "DISALLOW_DATA_ROAMING", "val", "DISALLOW_DEBUGGING_FEATURES", "val", "DISALLOW_GRANT_ADMIN", "val", "DISALLOW_INSTALL_UNKNOWN_SOURCES", "val", "DISALLOW_MICROPHONE_TOGGLE", "val", "DISALLOW_MODIFY_ACCOUNTS", "val", "DISALLOW_NETWORK_RESET", "val", "DISALLOW_PRINTING", "val", "DISALLOW_SET_USER_ICON", "val", "DISALLOW_SET_WALLPAPER", "val", "DISALLOW_SHARE_INTO_MANAGED_PROFILE", "val", "DISALLOW_UNIFIED_PASSWORD", "val", "DISALLOW_USB_FILE_TRANSFER", "val", "DISALLOW_USER_SWITCH", "val", "DISALLOW_WALLPAPER", "val", "DISALLOW_WIFI_TOGGLE", "val", "ACTION_MANAGE_RESTRICTIONS", "val", "EXTRA_RESTRICTIONS_BUNDLE", "val", "EXTRA_RESTRICTIONS_LIST", "val", "EXTRA_RESTRICTIONS_INTENT", "val", "createBundleEntry", "val", "createChoiceEntry", "val", "createMultiSelectEntry", "val", "createBooleanEntry", "val", "createIntegerEntry", "val", "createStringEntry", "val", "getSelectedString", "val", "getSelectedStrings", "val", "getIntValue", "val", "getBooleanValue", "val", "getChoiceEntries", "val", "getChoiceValues", "val", "setSelectedString", "val", "setSelectedStrings", "val", "setIntValue", "val", "setBooleanValue", "val", "getRestrictionsPendingIntent", "val", "KEY_RESTRICTIONS_PENDING", "val", "USER_RESTRICTION_SOURCE_SYSTEM", "val", "USER_RESTRICTION_SOURCE_PROFILE_OWNER", "val", "USER_RESTRICTION_SOURCE_DEVICE_OWNER", "val", "getUserRestrictionSources", "val", "setRestrictionsProvider", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: DevicePolicyManager = x; val a1: UserManager = x; val a2: Builder = x; val a3: DISALLOW_ADD_USER = x; val a4: DISALLOW_CREATE_WINDOWS = x; val a5: DISALLOW_FACTORY_RESET = x; val a6: DISALLOW_SAFE_BOOT = x; val a7: DISALLOW_MOUNT_PHYSICAL_MEDIA = x; val a8: DISALLOW_ADJUST_VOLUME = x; val a9: DISALLOW_SYSTEM_ERROR_DIALOGS = x; val a10: addUserRestriction = x; val a11: clearUserRestriction = x; val a12: ParentalControls = x; val a13: FamilyLink = x; val a14: supervisedUser = x; val a15: isSupervisedUser = x; val a16: DISALLOW_INSTALL_APPS = x; val a17: DISALLOW_UNINSTALL_APPS = x; val a18: setApplicationRestrictions = x; val a19: getApplicationRestrictions = x; val a20: RestrictionEntry = x; val a21: RestrictionsManager = x; val a22: TYPE_CHOICE = x; val a23: TYPE_BOOLEAN = x; val a24: TYPE_INTEGER = x; val a25: TYPE_STRING = x; val a26: TYPE_MULTI_SELECT = x; val a27: TYPE_BUNDLE = x; val a28: TYPE_BUNDLE_ARRAY = x; val a29: setUserRestriction = x; val a30: hasUserRestriction = x; val a31: getUserRestrictions = x; val a32: DISALLOW_REMOVE_USER = x; val a33: DISALLOW_OUTGOING_CALLS = x; val a34: DISALLOW_SMS = x; val a35: DISALLOW_FUN = x; val a36: DISALLOW_CROSS_PROFILE_COPY_PASTE = x; val a37: DISALLOW_SHARE_LOCATION = x; val a38: DISALLOW_AIRPLANE_MODE = x; val a39: DISALLOW_AMBIENT_DISPLAY = x; val a40: DISALLOW_AUTOFILL = x; val a41: DISALLOW_BLUETOOTH = x; val a42: DISALLOW_CAMERA_TOGGLE = x; val a43: DISALLOW_CONFIG_BLUETOOTH = x; val a44: DISALLOW_CONFIG_CELL_BROADCASTS = x; val a45: DISALLOW_CONFIG_CREDENTIALS = x; val a46: DISALLOW_CONFIG_MOBILE_NETWORKS = x; val a47: DISALLOW_CONFIG_TETHERING = x; val a48: DISALLOW_CONFIG_VPN = x; val a49: DISALLOW_CONFIG_WIFI = x; val a50: DISALLOW_CONTENT_CAPTURE = x; val a51: DISALLOW_CONTENT_SUGGESTIONS = x; val a52: DISALLOW_DATA_ROAMING = x; val a53: DISALLOW_DEBUGGING_FEATURES = x; val a54: DISALLOW_GRANT_ADMIN = x; val a55: DISALLOW_INSTALL_UNKNOWN_SOURCES = x; val a56: DISALLOW_MICROPHONE_TOGGLE = x; val a57: DISALLOW_MODIFY_ACCOUNTS = x; val a58: DISALLOW_NETWORK_RESET = x; val a59: DISALLOW_PRINTING = x; val a60: DISALLOW_SET_USER_ICON = x; val a61: DISALLOW_SET_WALLPAPER = x; val a62: DISALLOW_SHARE_INTO_MANAGED_PROFILE = x; val a63: DISALLOW_UNIFIED_PASSWORD = x; val a64: DISALLOW_USB_FILE_TRANSFER = x; val a65: DISALLOW_USER_SWITCH = x; val a66: DISALLOW_WALLPAPER = x; val a67: DISALLOW_WIFI_TOGGLE = x; val a68: ACTION_MANAGE_RESTRICTIONS = x; val a69: EXTRA_RESTRICTIONS_BUNDLE = x; val a70: EXTRA_RESTRICTIONS_LIST = x; val a71: EXTRA_RESTRICTIONS_INTENT = x; val a72: createBundleEntry = x; val a73: createChoiceEntry = x; val a74: createMultiSelectEntry = x; val a75: createBooleanEntry = x; val a76: createIntegerEntry = x; val a77: createStringEntry = x; val a78: getSelectedString = x; val a79: getSelectedStrings = x; val a80: getIntValue = x; val a81: getBooleanValue = x; val a82: getChoiceEntries = x; val a83: getChoiceValues = x; val a84: setSelectedString = x; val a85: setSelectedStrings = x; val a86: setIntValue = x; val a87: setBooleanValue = x; val a88: getRestrictionsPendingIntent = x; val a89: KEY_RESTRICTIONS_PENDING = x; val a90: USER_RESTRICTION_SOURCE_SYSTEM = x; val a91: USER_RESTRICTION_SOURCE_PROFILE_OWNER = x; val a92: USER_RESTRICTION_SOURCE_DEVICE_OWNER = x; val a93: getUserRestrictionSources = x; val a94: setRestrictionsProvider = x; val a95: family = x; val a96: parent = x; val a97: child = x; val a98: restriction = x; val a99: android = x; val a100: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: DevicePolicyManager = x; val a1: UserManager = x; val a2: Builder = x; val a3: DISALLOW_ADD_USER = x; val a4: DISALLOW_CREATE_WINDOWS = x; val a5: DISALLOW_FACTORY_RESET = x; val a6: DISALLOW_SAFE_BOOT = x; val a7: DISALLOW_MOUNT_PHYSICAL_MEDIA = x; val a8: DISALLOW_ADJUST_VOLUME = x; val a9: DISALLOW_SYSTEM_ERROR_DIALOGS = x; val a10: addUserRestriction = x; val a11: clearUserRestriction = x; val a12: ParentalControls = x; val a13: FamilyLink = x; val a14: supervisedUser = x; val a15: isSupervisedUser = x; val a16: DISALLOW_INSTALL_APPS = x; val a17: DISALLOW_UNINSTALL_APPS = x; val a18: setApplicationRestrictions = x; val a19: getApplicationRestrictions = x; val a20: RestrictionEntry = x; val a21: RestrictionsManager = x; val a22: TYPE_CHOICE = x; val a23: TYPE_BOOLEAN = x; val a24: TYPE_INTEGER = x; val a25: TYPE_STRING = x; val a26: TYPE_MULTI_SELECT = x; val a27: TYPE_BUNDLE = x; val a28: TYPE_BUNDLE_ARRAY = x; val a29: setUserRestriction = x; val a30: hasUserRestriction = x; val a31: getUserRestrictions = x; val a32: DISALLOW_REMOVE_USER = x; val a33: DISALLOW_OUTGOING_CALLS = x; val a34: DISALLOW_SMS = x; val a35: DISALLOW_FUN = x; val a36: DISALLOW_CROSS_PROFILE_COPY_PASTE = x; val a37: DISALLOW_SHARE_LOCATION = x; val a38: DISALLOW_AIRPLANE_MODE = x; val a39: DISALLOW_AMBIENT_DISPLAY = x; val a40: DISALLOW_AUTOFILL = x; val a41: DISALLOW_BLUETOOTH = x; val a42: DISALLOW_CAMERA_TOGGLE = x; val a43: DISALLOW_CONFIG_BLUETOOTH = x; val a44: DISALLOW_CONFIG_CELL_BROADCASTS = x; val a45: DISALLOW_CONFIG_CREDENTIALS = x; val a46: DISALLOW_CONFIG_MOBILE_NETWORKS = x; val a47: DISALLOW_CONFIG_TETHERING = x; val a48: DISALLOW_CONFIG_VPN = x; val a49: DISALLOW_CONFIG_WIFI = x; val a50: DISALLOW_CONTENT_CAPTURE = x; val a51: DISALLOW_CONTENT_SUGGESTIONS = x; val a52: DISALLOW_DATA_ROAMING = x; val a53: DISALLOW_DEBUGGING_FEATURES = x; val a54: DISALLOW_GRANT_ADMIN = x; val a55: DISALLOW_INSTALL_UNKNOWN_SOURCES = x; val a56: DISALLOW_MICROPHONE_TOGGLE = x; val a57: DISALLOW_MODIFY_ACCOUNTS = x; val a58: DISALLOW_NETWORK_RESET = x; val a59: DISALLOW_PRINTING = x; val a60: DISALLOW_SET_USER_ICON = x; val a61: DISALLOW_SET_WALLPAPER = x; val a62: DISALLOW_SHARE_INTO_MANAGED_PROFILE = x; val a63: DISALLOW_UNIFIED_PASSWORD = x; val a64: DISALLOW_USB_FILE_TRANSFER = x; val a65: DISALLOW_USER_SWITCH = x; val a66: DISALLOW_WALLPAPER = x; val a67: DISALLOW_WIFI_TOGGLE = x; val a68: ACTION_MANAGE_RESTRICTIONS = x; val a69: EXTRA_RESTRICTIONS_BUNDLE = x; val a70: EXTRA_RESTRICTIONS_LIST = x; val a71: EXTRA_RESTRICTIONS_INTENT = x; val a72: createBundleEntry = x; val a73: createChoiceEntry = x; val a74: createMultiSelectEntry = x; val a75: createBooleanEntry = x; val a76: createIntegerEntry = x; val a77: createStringEntry = x; val a78: getSelectedString = x; val a79: getSelectedStrings = x; val a80: getIntValue = x; val a81: getBooleanValue = x; val a82: getChoiceEntries = x; val a83: getChoiceValues = x; val a84: setSelectedString = x; val a85: setSelectedStrings = x; val a86: setIntValue = x; val a87: setBooleanValue = x; val a88: getRestrictionsPendingIntent = x; val a89: KEY_RESTRICTIONS_PENDING = x; val a90: USER_RESTRICTION_SOURCE_SYSTEM = x; val a91: USER_RESTRICTION_SOURCE_PROFILE_OWNER = x; val a92: USER_RESTRICTION_SOURCE_DEVICE_OWNER = x; val a93: getUserRestrictionSources = x; val a94: setRestrictionsProvider = x; val a95: family = x; val a96: parent = x; val a97: child = x; val a98: restriction = x; val a99: android = x; val a100: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "isRestricted", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "Builder", "val", "val", "getTitle", "val", "val", "true"),
            keywords("val a0: familyLink = x; val a1: parentalControl = x; val a2: screenTime = x; val a3: appLimits = x; val a4: downtime = x; val a5: guardian = x; val a6: childAccount = x; val a7: familySharing = x; val a8: sharedPurchases = x; val a9: askToBuy = x; val a10: contentRestrictions = x; val a11: managedSettings = x; val a12: deviceActivity = x; val a13: authorizationCenter = x; val a14: FamilyActivitySelection = x; val a15: ManagedSettingsStore = x; val a16: DeviceActivityCenter = x; val a17: ScreenTimeRestrictions = x; val a18: isRestricted = x; val a19: restrictionsBundle = x; val a20: userRestrictions = x; val a21: applicationRestrictions = x; val a22: getRestrictions = x; val a23: setRestrictions = x; val a24: restrictionEntry = x; val a25: family = x; val a26: parent = x; val a27: child = x; val a28: restriction = x; val a29: restrictions = x; val a30: android = x; val a31: androidx = x; val a32: Builder = x; val a33: getKey = x; val a34: getTitle = x; val a35: getType = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: familyLink = x; val a1: parentalControl = x; val a2: screenTime = x; val a3: appLimits = x; val a4: downtime = x; val a5: guardian = x; val a6: childAccount = x; val a7: familySharing = x; val a8: sharedPurchases = x; val a9: askToBuy = x; val a10: contentRestrictions = x; val a11: managedSettings = x; val a12: deviceActivity = x; val a13: authorizationCenter = x; val a14: FamilyActivitySelection = x; val a15: ManagedSettingsStore = x; val a16: DeviceActivityCenter = x; val a17: ScreenTimeRestrictions = x; val a18: isRestricted = x; val a19: restrictionsBundle = x; val a20: userRestrictions = x; val a21: applicationRestrictions = x; val a22: getRestrictions = x; val a23: setRestrictions = x; val a24: restrictionEntry = x; val a25: family = x; val a26: parent = x; val a27: child = x; val a28: restriction = x; val a29: restrictions = x; val a30: android = x; val a31: androidx = x; val a32: Builder = x; val a33: getKey = x; val a34: getTitle = x; val a35: getType = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("DevicePolicyManager", "null", "UserManager", "null", "Builder", "null", "DISALLOW_ADD_USER", "null", "DISALLOW_CREATE_WINDOWS", "null", "DISALLOW_FACTORY_RESET", "null", "DISALLOW_SAFE_BOOT", "null", "DISALLOW_MOUNT_PHYSICAL_MEDIA", "null", "DISALLOW_ADJUST_VOLUME", "null", "DISALLOW_SYSTEM_ERROR_DIALOGS", "null", "addUserRestriction", "null", "clearUserRestriction", "null", "ParentalControls", "null", "FamilyLink", "null", "supervisedUser", "null", "isSupervisedUser", "null", "DISALLOW_INSTALL_APPS", "null", "DISALLOW_UNINSTALL_APPS", "null", "setApplicationRestrictions", "null", "getApplicationRestrictions", "null", "RestrictionEntry", "null", "RestrictionsManager", "null", "TYPE_CHOICE", "null", "TYPE_BOOLEAN", "null", "TYPE_INTEGER", "null", "TYPE_STRING", "null", "TYPE_MULTI_SELECT", "null", "TYPE_BUNDLE", "null", "TYPE_BUNDLE_ARRAY", "null", "setUserRestriction", "null", "hasUserRestriction", "null", "getUserRestrictions", "null", "DISALLOW_REMOVE_USER", "null", "DISALLOW_OUTGOING_CALLS", "null", "DISALLOW_SMS", "null", "DISALLOW_FUN", "null", "DISALLOW_CROSS_PROFILE_COPY_PASTE", "null", "DISALLOW_SHARE_LOCATION", "null", "DISALLOW_AIRPLANE_MODE", "null", "DISALLOW_AMBIENT_DISPLAY", "null", "DISALLOW_AUTOFILL", "null", "DISALLOW_BLUETOOTH", "null", "DISALLOW_CAMERA_TOGGLE", "null", "DISALLOW_CONFIG_BLUETOOTH", "null", "DISALLOW_CONFIG_CELL_BROADCASTS", "null", "DISALLOW_CONFIG_CREDENTIALS", "null", "DISALLOW_CONFIG_MOBILE_NETWORKS", "null", "DISALLOW_CONFIG_TETHERING", "null", "DISALLOW_CONFIG_VPN", "null", "DISALLOW_CONFIG_WIFI", "null", "DISALLOW_CONTENT_CAPTURE", "null", "DISALLOW_CONTENT_SUGGESTIONS", "null", "DISALLOW_DATA_ROAMING", "null", "DISALLOW_DEBUGGING_FEATURES", "null", "DISALLOW_GRANT_ADMIN", "null", "DISALLOW_INSTALL_UNKNOWN_SOURCES", "null", "DISALLOW_MICROPHONE_TOGGLE", "null", "DISALLOW_MODIFY_ACCOUNTS", "null", "DISALLOW_NETWORK_RESET", "null", "DISALLOW_PRINTING", "null", "DISALLOW_SET_USER_ICON", "null", "DISALLOW_SET_WALLPAPER", "null", "DISALLOW_SHARE_INTO_MANAGED_PROFILE", "null", "DISALLOW_UNIFIED_PASSWORD", "null", "DISALLOW_USB_FILE_TRANSFER", "null", "DISALLOW_USER_SWITCH", "null", "DISALLOW_WALLPAPER", "null", "DISALLOW_WIFI_TOGGLE", "null", "ACTION_MANAGE_RESTRICTIONS", "null", "EXTRA_RESTRICTIONS_BUNDLE", "null", "EXTRA_RESTRICTIONS_LIST", "null", "EXTRA_RESTRICTIONS_INTENT", "null", "createBundleEntry", "null", "createChoiceEntry", "null", "createMultiSelectEntry", "null", "createBooleanEntry", "null", "createIntegerEntry", "null", "createStringEntry", "null", "getSelectedString", "null", "getSelectedStrings", "null", "getIntValue", "null", "getBooleanValue", "null", "getChoiceEntries", "null", "getChoiceValues", "null", "setSelectedString", "null", "setSelectedStrings", "null", "setIntValue", "null", "setBooleanValue", "null", "getRestrictionsPendingIntent", "null", "KEY_RESTRICTIONS_PENDING", "null", "USER_RESTRICTION_SOURCE_SYSTEM", "null", "USER_RESTRICTION_SOURCE_PROFILE_OWNER", "null", "USER_RESTRICTION_SOURCE_DEVICE_OWNER", "null", "getUserRestrictionSources", "null", "setRestrictionsProvider", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("DevicePolicyManager a0 = null; UserManager a1 = null; Builder a2 = null; DISALLOW_ADD_USER a3 = null; DISALLOW_CREATE_WINDOWS a4 = null; DISALLOW_FACTORY_RESET a5 = null; DISALLOW_SAFE_BOOT a6 = null; DISALLOW_MOUNT_PHYSICAL_MEDIA a7 = null; DISALLOW_ADJUST_VOLUME a8 = null; DISALLOW_SYSTEM_ERROR_DIALOGS a9 = null; addUserRestriction a10 = null; clearUserRestriction a11 = null; ParentalControls a12 = null; FamilyLink a13 = null; supervisedUser a14 = null; isSupervisedUser a15 = null; DISALLOW_INSTALL_APPS a16 = null; DISALLOW_UNINSTALL_APPS a17 = null; setApplicationRestrictions a18 = null; getApplicationRestrictions a19 = null; RestrictionEntry a20 = null; RestrictionsManager a21 = null; TYPE_CHOICE a22 = null; TYPE_BOOLEAN a23 = null; TYPE_INTEGER a24 = null; TYPE_STRING a25 = null; TYPE_MULTI_SELECT a26 = null; TYPE_BUNDLE a27 = null; TYPE_BUNDLE_ARRAY a28 = null; setUserRestriction a29 = null; hasUserRestriction a30 = null; getUserRestrictions a31 = null; DISALLOW_REMOVE_USER a32 = null; DISALLOW_OUTGOING_CALLS a33 = null; DISALLOW_SMS a34 = null; DISALLOW_FUN a35 = null; DISALLOW_CROSS_PROFILE_COPY_PASTE a36 = null; DISALLOW_SHARE_LOCATION a37 = null; DISALLOW_AIRPLANE_MODE a38 = null; DISALLOW_AMBIENT_DISPLAY a39 = null; DISALLOW_AUTOFILL a40 = null; DISALLOW_BLUETOOTH a41 = null; DISALLOW_CAMERA_TOGGLE a42 = null; DISALLOW_CONFIG_BLUETOOTH a43 = null; DISALLOW_CONFIG_CELL_BROADCASTS a44 = null; DISALLOW_CONFIG_CREDENTIALS a45 = null; DISALLOW_CONFIG_MOBILE_NETWORKS a46 = null; DISALLOW_CONFIG_TETHERING a47 = null; DISALLOW_CONFIG_VPN a48 = null; DISALLOW_CONFIG_WIFI a49 = null; DISALLOW_CONTENT_CAPTURE a50 = null; DISALLOW_CONTENT_SUGGESTIONS a51 = null; DISALLOW_DATA_ROAMING a52 = null; DISALLOW_DEBUGGING_FEATURES a53 = null; DISALLOW_GRANT_ADMIN a54 = null; DISALLOW_INSTALL_UNKNOWN_SOURCES a55 = null; DISALLOW_MICROPHONE_TOGGLE a56 = null; DISALLOW_MODIFY_ACCOUNTS a57 = null; DISALLOW_NETWORK_RESET a58 = null; DISALLOW_PRINTING a59 = null; DISALLOW_SET_USER_ICON a60 = null; DISALLOW_SET_WALLPAPER a61 = null; DISALLOW_SHARE_INTO_MANAGED_PROFILE a62 = null; DISALLOW_UNIFIED_PASSWORD a63 = null; DISALLOW_USB_FILE_TRANSFER a64 = null; DISALLOW_USER_SWITCH a65 = null; DISALLOW_WALLPAPER a66 = null; DISALLOW_WIFI_TOGGLE a67 = null; ACTION_MANAGE_RESTRICTIONS a68 = null; EXTRA_RESTRICTIONS_BUNDLE a69 = null; EXTRA_RESTRICTIONS_LIST a70 = null; EXTRA_RESTRICTIONS_INTENT a71 = null; createBundleEntry a72 = null; createChoiceEntry a73 = null; createMultiSelectEntry a74 = null; createBooleanEntry a75 = null; createIntegerEntry a76 = null; createStringEntry a77 = null; getSelectedString a78 = null; getSelectedStrings a79 = null; getIntValue a80 = null; getBooleanValue a81 = null; getChoiceEntries a82 = null; getChoiceValues a83 = null; setSelectedString a84 = null; setSelectedStrings a85 = null; setIntValue a86 = null; setBooleanValue a87 = null; getRestrictionsPendingIntent a88 = null; KEY_RESTRICTIONS_PENDING a89 = null; USER_RESTRICTION_SOURCE_SYSTEM a90 = null; USER_RESTRICTION_SOURCE_PROFILE_OWNER a91 = null; USER_RESTRICTION_SOURCE_DEVICE_OWNER a92 = null; getUserRestrictionSources a93 = null; setRestrictionsProvider a94 = null; family a95 = null; parent a96 = null; child a97 = null; restriction a98 = null; android a99 = null; androidx a100 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("DevicePolicyManager a0 = null; UserManager a1 = null; Builder a2 = null; DISALLOW_ADD_USER a3 = null; DISALLOW_CREATE_WINDOWS a4 = null; DISALLOW_FACTORY_RESET a5 = null; DISALLOW_SAFE_BOOT a6 = null; DISALLOW_MOUNT_PHYSICAL_MEDIA a7 = null; DISALLOW_ADJUST_VOLUME a8 = null; DISALLOW_SYSTEM_ERROR_DIALOGS a9 = null; addUserRestriction a10 = null; clearUserRestriction a11 = null; ParentalControls a12 = null; FamilyLink a13 = null; supervisedUser a14 = null; isSupervisedUser a15 = null; DISALLOW_INSTALL_APPS a16 = null; DISALLOW_UNINSTALL_APPS a17 = null; setApplicationRestrictions a18 = null; getApplicationRestrictions a19 = null; RestrictionEntry a20 = null; RestrictionsManager a21 = null; TYPE_CHOICE a22 = null; TYPE_BOOLEAN a23 = null; TYPE_INTEGER a24 = null; TYPE_STRING a25 = null; TYPE_MULTI_SELECT a26 = null; TYPE_BUNDLE a27 = null; TYPE_BUNDLE_ARRAY a28 = null; setUserRestriction a29 = null; hasUserRestriction a30 = null; getUserRestrictions a31 = null; DISALLOW_REMOVE_USER a32 = null; DISALLOW_OUTGOING_CALLS a33 = null; DISALLOW_SMS a34 = null; DISALLOW_FUN a35 = null; DISALLOW_CROSS_PROFILE_COPY_PASTE a36 = null; DISALLOW_SHARE_LOCATION a37 = null; DISALLOW_AIRPLANE_MODE a38 = null; DISALLOW_AMBIENT_DISPLAY a39 = null; DISALLOW_AUTOFILL a40 = null; DISALLOW_BLUETOOTH a41 = null; DISALLOW_CAMERA_TOGGLE a42 = null; DISALLOW_CONFIG_BLUETOOTH a43 = null; DISALLOW_CONFIG_CELL_BROADCASTS a44 = null; DISALLOW_CONFIG_CREDENTIALS a45 = null; DISALLOW_CONFIG_MOBILE_NETWORKS a46 = null; DISALLOW_CONFIG_TETHERING a47 = null; DISALLOW_CONFIG_VPN a48 = null; DISALLOW_CONFIG_WIFI a49 = null; DISALLOW_CONTENT_CAPTURE a50 = null; DISALLOW_CONTENT_SUGGESTIONS a51 = null; DISALLOW_DATA_ROAMING a52 = null; DISALLOW_DEBUGGING_FEATURES a53 = null; DISALLOW_GRANT_ADMIN a54 = null; DISALLOW_INSTALL_UNKNOWN_SOURCES a55 = null; DISALLOW_MICROPHONE_TOGGLE a56 = null; DISALLOW_MODIFY_ACCOUNTS a57 = null; DISALLOW_NETWORK_RESET a58 = null; DISALLOW_PRINTING a59 = null; DISALLOW_SET_USER_ICON a60 = null; DISALLOW_SET_WALLPAPER a61 = null; DISALLOW_SHARE_INTO_MANAGED_PROFILE a62 = null; DISALLOW_UNIFIED_PASSWORD a63 = null; DISALLOW_USB_FILE_TRANSFER a64 = null; DISALLOW_USER_SWITCH a65 = null; DISALLOW_WALLPAPER a66 = null; DISALLOW_WIFI_TOGGLE a67 = null; ACTION_MANAGE_RESTRICTIONS a68 = null; EXTRA_RESTRICTIONS_BUNDLE a69 = null; EXTRA_RESTRICTIONS_LIST a70 = null; EXTRA_RESTRICTIONS_INTENT a71 = null; createBundleEntry a72 = null; createChoiceEntry a73 = null; createMultiSelectEntry a74 = null; createBooleanEntry a75 = null; createIntegerEntry a76 = null; createStringEntry a77 = null; getSelectedString a78 = null; getSelectedStrings a79 = null; getIntValue a80 = null; getBooleanValue a81 = null; getChoiceEntries a82 = null; getChoiceValues a83 = null; setSelectedString a84 = null; setSelectedStrings a85 = null; setIntValue a86 = null; setBooleanValue a87 = null; getRestrictionsPendingIntent a88 = null; KEY_RESTRICTIONS_PENDING a89 = null; USER_RESTRICTION_SOURCE_SYSTEM a90 = null; USER_RESTRICTION_SOURCE_PROFILE_OWNER a91 = null; USER_RESTRICTION_SOURCE_DEVICE_OWNER a92 = null; getUserRestrictionSources a93 = null; setRestrictionsProvider a94 = null; family a95 = null; parent a96 = null; child a97 = null; restriction a98 = null; android a99 = null; androidx a100 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "isRestricted", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "Builder", "null", "null", "getTitle", "null", "null", "boolean", "true"),
            keywords("familyLink a0 = null; parentalControl a1 = null; screenTime a2 = null; appLimits a3 = null; downtime a4 = null; guardian a5 = null; childAccount a6 = null; familySharing a7 = null; sharedPurchases a8 = null; askToBuy a9 = null; contentRestrictions a10 = null; managedSettings a11 = null; deviceActivity a12 = null; authorizationCenter a13 = null; FamilyActivitySelection a14 = null; ManagedSettingsStore a15 = null; DeviceActivityCenter a16 = null; ScreenTimeRestrictions a17 = null; isRestricted a18 = null; restrictionsBundle a19 = null; userRestrictions a20 = null; applicationRestrictions a21 = null; getRestrictions a22 = null; setRestrictions a23 = null; restrictionEntry a24 = null; family a25 = null; parent a26 = null; child a27 = null; restriction a28 = null; restrictions a29 = null; android a30 = null; androidx a31 = null; Builder a32 = null; getKey a33 = null; getTitle a34 = null; getType a35 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("familyLink a0 = null; parentalControl a1 = null; screenTime a2 = null; appLimits a3 = null; downtime a4 = null; guardian a5 = null; childAccount a6 = null; familySharing a7 = null; sharedPurchases a8 = null; askToBuy a9 = null; contentRestrictions a10 = null; managedSettings a11 = null; deviceActivity a12 = null; authorizationCenter a13 = null; FamilyActivitySelection a14 = null; ManagedSettingsStore a15 = null; DeviceActivityCenter a16 = null; ScreenTimeRestrictions a17 = null; isRestricted a18 = null; restrictionsBundle a19 = null; userRestrictions a20 = null; applicationRestrictions a21 = null; getRestrictions a22 = null; setRestrictions a23 = null; restrictionEntry a24 = null; family a25 = null; parent a26 = null; child a27 = null; restriction a28 = null; restrictions a29 = null; android a30 = null; androidx a31 = null; Builder a32 = null; getKey a33 = null; getTitle a34 = null; getType a35 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "DevicePolicyManager", "null", "val", "UserManager", "null", "val", "Builder", "null", "val", "DISALLOW_ADD_USER", "null", "val", "DISALLOW_CREATE_WINDOWS", "null", "val", "DISALLOW_FACTORY_RESET", "null", "val", "DISALLOW_SAFE_BOOT", "null", "val", "DISALLOW_MOUNT_PHYSICAL_MEDIA", "null", "val", "DISALLOW_ADJUST_VOLUME", "null", "val", "DISALLOW_SYSTEM_ERROR_DIALOGS", "null", "val", "addUserRestriction", "null", "val", "clearUserRestriction", "null", "val", "ParentalControls", "null", "val", "FamilyLink", "null", "val", "supervisedUser", "null", "val", "isSupervisedUser", "null", "val", "DISALLOW_INSTALL_APPS", "null", "val", "DISALLOW_UNINSTALL_APPS", "null", "val", "setApplicationRestrictions", "null", "val", "getApplicationRestrictions", "null", "val", "RestrictionEntry", "null", "val", "RestrictionsManager", "null", "val", "TYPE_CHOICE", "null", "val", "TYPE_BOOLEAN", "null", "val", "TYPE_INTEGER", "null", "val", "TYPE_STRING", "null", "val", "TYPE_MULTI_SELECT", "null", "val", "TYPE_BUNDLE", "null", "val", "TYPE_BUNDLE_ARRAY", "null", "val", "setUserRestriction", "null", "val", "hasUserRestriction", "null", "val", "getUserRestrictions", "null", "val", "DISALLOW_REMOVE_USER", "null", "val", "DISALLOW_OUTGOING_CALLS", "null", "val", "DISALLOW_SMS", "null", "val", "DISALLOW_FUN", "null", "val", "DISALLOW_CROSS_PROFILE_COPY_PASTE", "null", "val", "DISALLOW_SHARE_LOCATION", "null", "val", "DISALLOW_AIRPLANE_MODE", "null", "val", "DISALLOW_AMBIENT_DISPLAY", "null", "val", "DISALLOW_AUTOFILL", "null", "val", "DISALLOW_BLUETOOTH", "null", "val", "DISALLOW_CAMERA_TOGGLE", "null", "val", "DISALLOW_CONFIG_BLUETOOTH", "null", "val", "DISALLOW_CONFIG_CELL_BROADCASTS", "null", "val", "DISALLOW_CONFIG_CREDENTIALS", "null", "val", "DISALLOW_CONFIG_MOBILE_NETWORKS", "null", "val", "DISALLOW_CONFIG_TETHERING", "null", "val", "DISALLOW_CONFIG_VPN", "null", "val", "DISALLOW_CONFIG_WIFI", "null", "val", "DISALLOW_CONTENT_CAPTURE", "null", "val", "DISALLOW_CONTENT_SUGGESTIONS", "null", "val", "DISALLOW_DATA_ROAMING", "null", "val", "DISALLOW_DEBUGGING_FEATURES", "null", "val", "DISALLOW_GRANT_ADMIN", "null", "val", "DISALLOW_INSTALL_UNKNOWN_SOURCES", "null", "val", "DISALLOW_MICROPHONE_TOGGLE", "null", "val", "DISALLOW_MODIFY_ACCOUNTS", "null", "val", "DISALLOW_NETWORK_RESET", "null", "val", "DISALLOW_PRINTING", "null", "val", "DISALLOW_SET_USER_ICON", "null", "val", "DISALLOW_SET_WALLPAPER", "null", "val", "DISALLOW_SHARE_INTO_MANAGED_PROFILE", "null", "val", "DISALLOW_UNIFIED_PASSWORD", "null", "val", "DISALLOW_USB_FILE_TRANSFER", "null", "val", "DISALLOW_USER_SWITCH", "null", "val", "DISALLOW_WALLPAPER", "null", "val", "DISALLOW_WIFI_TOGGLE", "null", "val", "ACTION_MANAGE_RESTRICTIONS", "null", "val", "EXTRA_RESTRICTIONS_BUNDLE", "null", "val", "EXTRA_RESTRICTIONS_LIST", "null", "val", "EXTRA_RESTRICTIONS_INTENT", "null", "val", "createBundleEntry", "null", "val", "createChoiceEntry", "null", "val", "createMultiSelectEntry", "null", "val", "createBooleanEntry", "null", "val", "createIntegerEntry", "null", "val", "createStringEntry", "null", "val", "getSelectedString", "null", "val", "getSelectedStrings", "null", "val", "getIntValue", "null", "val", "getBooleanValue", "null", "val", "getChoiceEntries", "null", "val", "getChoiceValues", "null", "val", "setSelectedString", "null", "val", "setSelectedStrings", "null", "val", "setIntValue", "null", "val", "setBooleanValue", "null", "val", "getRestrictionsPendingIntent", "null", "val", "KEY_RESTRICTIONS_PENDING", "null", "val", "USER_RESTRICTION_SOURCE_SYSTEM", "null", "val", "USER_RESTRICTION_SOURCE_PROFILE_OWNER", "null", "val", "USER_RESTRICTION_SOURCE_DEVICE_OWNER", "null", "val", "getUserRestrictionSources", "null", "val", "setRestrictionsProvider", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: DevicePolicyManager = null; val a1: UserManager = null; val a2: Builder = null; val a3: DISALLOW_ADD_USER = null; val a4: DISALLOW_CREATE_WINDOWS = null; val a5: DISALLOW_FACTORY_RESET = null; val a6: DISALLOW_SAFE_BOOT = null; val a7: DISALLOW_MOUNT_PHYSICAL_MEDIA = null; val a8: DISALLOW_ADJUST_VOLUME = null; val a9: DISALLOW_SYSTEM_ERROR_DIALOGS = null; val a10: addUserRestriction = null; val a11: clearUserRestriction = null; val a12: ParentalControls = null; val a13: FamilyLink = null; val a14: supervisedUser = null; val a15: isSupervisedUser = null; val a16: DISALLOW_INSTALL_APPS = null; val a17: DISALLOW_UNINSTALL_APPS = null; val a18: setApplicationRestrictions = null; val a19: getApplicationRestrictions = null; val a20: RestrictionEntry = null; val a21: RestrictionsManager = null; val a22: TYPE_CHOICE = null; val a23: TYPE_BOOLEAN = null; val a24: TYPE_INTEGER = null; val a25: TYPE_STRING = null; val a26: TYPE_MULTI_SELECT = null; val a27: TYPE_BUNDLE = null; val a28: TYPE_BUNDLE_ARRAY = null; val a29: setUserRestriction = null; val a30: hasUserRestriction = null; val a31: getUserRestrictions = null; val a32: DISALLOW_REMOVE_USER = null; val a33: DISALLOW_OUTGOING_CALLS = null; val a34: DISALLOW_SMS = null; val a35: DISALLOW_FUN = null; val a36: DISALLOW_CROSS_PROFILE_COPY_PASTE = null; val a37: DISALLOW_SHARE_LOCATION = null; val a38: DISALLOW_AIRPLANE_MODE = null; val a39: DISALLOW_AMBIENT_DISPLAY = null; val a40: DISALLOW_AUTOFILL = null; val a41: DISALLOW_BLUETOOTH = null; val a42: DISALLOW_CAMERA_TOGGLE = null; val a43: DISALLOW_CONFIG_BLUETOOTH = null; val a44: DISALLOW_CONFIG_CELL_BROADCASTS = null; val a45: DISALLOW_CONFIG_CREDENTIALS = null; val a46: DISALLOW_CONFIG_MOBILE_NETWORKS = null; val a47: DISALLOW_CONFIG_TETHERING = null; val a48: DISALLOW_CONFIG_VPN = null; val a49: DISALLOW_CONFIG_WIFI = null; val a50: DISALLOW_CONTENT_CAPTURE = null; val a51: DISALLOW_CONTENT_SUGGESTIONS = null; val a52: DISALLOW_DATA_ROAMING = null; val a53: DISALLOW_DEBUGGING_FEATURES = null; val a54: DISALLOW_GRANT_ADMIN = null; val a55: DISALLOW_INSTALL_UNKNOWN_SOURCES = null; val a56: DISALLOW_MICROPHONE_TOGGLE = null; val a57: DISALLOW_MODIFY_ACCOUNTS = null; val a58: DISALLOW_NETWORK_RESET = null; val a59: DISALLOW_PRINTING = null; val a60: DISALLOW_SET_USER_ICON = null; val a61: DISALLOW_SET_WALLPAPER = null; val a62: DISALLOW_SHARE_INTO_MANAGED_PROFILE = null; val a63: DISALLOW_UNIFIED_PASSWORD = null; val a64: DISALLOW_USB_FILE_TRANSFER = null; val a65: DISALLOW_USER_SWITCH = null; val a66: DISALLOW_WALLPAPER = null; val a67: DISALLOW_WIFI_TOGGLE = null; val a68: ACTION_MANAGE_RESTRICTIONS = null; val a69: EXTRA_RESTRICTIONS_BUNDLE = null; val a70: EXTRA_RESTRICTIONS_LIST = null; val a71: EXTRA_RESTRICTIONS_INTENT = null; val a72: createBundleEntry = null; val a73: createChoiceEntry = null; val a74: createMultiSelectEntry = null; val a75: createBooleanEntry = null; val a76: createIntegerEntry = null; val a77: createStringEntry = null; val a78: getSelectedString = null; val a79: getSelectedStrings = null; val a80: getIntValue = null; val a81: getBooleanValue = null; val a82: getChoiceEntries = null; val a83: getChoiceValues = null; val a84: setSelectedString = null; val a85: setSelectedStrings = null; val a86: setIntValue = null; val a87: setBooleanValue = null; val a88: getRestrictionsPendingIntent = null; val a89: KEY_RESTRICTIONS_PENDING = null; val a90: USER_RESTRICTION_SOURCE_SYSTEM = null; val a91: USER_RESTRICTION_SOURCE_PROFILE_OWNER = null; val a92: USER_RESTRICTION_SOURCE_DEVICE_OWNER = null; val a93: getUserRestrictionSources = null; val a94: setRestrictionsProvider = null; val a95: family = null; val a96: parent = null; val a97: child = null; val a98: restriction = null; val a99: android = null; val a100: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: DevicePolicyManager = null; val a1: UserManager = null; val a2: Builder = null; val a3: DISALLOW_ADD_USER = null; val a4: DISALLOW_CREATE_WINDOWS = null; val a5: DISALLOW_FACTORY_RESET = null; val a6: DISALLOW_SAFE_BOOT = null; val a7: DISALLOW_MOUNT_PHYSICAL_MEDIA = null; val a8: DISALLOW_ADJUST_VOLUME = null; val a9: DISALLOW_SYSTEM_ERROR_DIALOGS = null; val a10: addUserRestriction = null; val a11: clearUserRestriction = null; val a12: ParentalControls = null; val a13: FamilyLink = null; val a14: supervisedUser = null; val a15: isSupervisedUser = null; val a16: DISALLOW_INSTALL_APPS = null; val a17: DISALLOW_UNINSTALL_APPS = null; val a18: setApplicationRestrictions = null; val a19: getApplicationRestrictions = null; val a20: RestrictionEntry = null; val a21: RestrictionsManager = null; val a22: TYPE_CHOICE = null; val a23: TYPE_BOOLEAN = null; val a24: TYPE_INTEGER = null; val a25: TYPE_STRING = null; val a26: TYPE_MULTI_SELECT = null; val a27: TYPE_BUNDLE = null; val a28: TYPE_BUNDLE_ARRAY = null; val a29: setUserRestriction = null; val a30: hasUserRestriction = null; val a31: getUserRestrictions = null; val a32: DISALLOW_REMOVE_USER = null; val a33: DISALLOW_OUTGOING_CALLS = null; val a34: DISALLOW_SMS = null; val a35: DISALLOW_FUN = null; val a36: DISALLOW_CROSS_PROFILE_COPY_PASTE = null; val a37: DISALLOW_SHARE_LOCATION = null; val a38: DISALLOW_AIRPLANE_MODE = null; val a39: DISALLOW_AMBIENT_DISPLAY = null; val a40: DISALLOW_AUTOFILL = null; val a41: DISALLOW_BLUETOOTH = null; val a42: DISALLOW_CAMERA_TOGGLE = null; val a43: DISALLOW_CONFIG_BLUETOOTH = null; val a44: DISALLOW_CONFIG_CELL_BROADCASTS = null; val a45: DISALLOW_CONFIG_CREDENTIALS = null; val a46: DISALLOW_CONFIG_MOBILE_NETWORKS = null; val a47: DISALLOW_CONFIG_TETHERING = null; val a48: DISALLOW_CONFIG_VPN = null; val a49: DISALLOW_CONFIG_WIFI = null; val a50: DISALLOW_CONTENT_CAPTURE = null; val a51: DISALLOW_CONTENT_SUGGESTIONS = null; val a52: DISALLOW_DATA_ROAMING = null; val a53: DISALLOW_DEBUGGING_FEATURES = null; val a54: DISALLOW_GRANT_ADMIN = null; val a55: DISALLOW_INSTALL_UNKNOWN_SOURCES = null; val a56: DISALLOW_MICROPHONE_TOGGLE = null; val a57: DISALLOW_MODIFY_ACCOUNTS = null; val a58: DISALLOW_NETWORK_RESET = null; val a59: DISALLOW_PRINTING = null; val a60: DISALLOW_SET_USER_ICON = null; val a61: DISALLOW_SET_WALLPAPER = null; val a62: DISALLOW_SHARE_INTO_MANAGED_PROFILE = null; val a63: DISALLOW_UNIFIED_PASSWORD = null; val a64: DISALLOW_USB_FILE_TRANSFER = null; val a65: DISALLOW_USER_SWITCH = null; val a66: DISALLOW_WALLPAPER = null; val a67: DISALLOW_WIFI_TOGGLE = null; val a68: ACTION_MANAGE_RESTRICTIONS = null; val a69: EXTRA_RESTRICTIONS_BUNDLE = null; val a70: EXTRA_RESTRICTIONS_LIST = null; val a71: EXTRA_RESTRICTIONS_INTENT = null; val a72: createBundleEntry = null; val a73: createChoiceEntry = null; val a74: createMultiSelectEntry = null; val a75: createBooleanEntry = null; val a76: createIntegerEntry = null; val a77: createStringEntry = null; val a78: getSelectedString = null; val a79: getSelectedStrings = null; val a80: getIntValue = null; val a81: getBooleanValue = null; val a82: getChoiceEntries = null; val a83: getChoiceValues = null; val a84: setSelectedString = null; val a85: setSelectedStrings = null; val a86: setIntValue = null; val a87: setBooleanValue = null; val a88: getRestrictionsPendingIntent = null; val a89: KEY_RESTRICTIONS_PENDING = null; val a90: USER_RESTRICTION_SOURCE_SYSTEM = null; val a91: USER_RESTRICTION_SOURCE_PROFILE_OWNER = null; val a92: USER_RESTRICTION_SOURCE_DEVICE_OWNER = null; val a93: getUserRestrictionSources = null; val a94: setRestrictionsProvider = null; val a95: family = null; val a96: parent = null; val a97: child = null; val a98: restriction = null; val a99: android = null; val a100: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "isRestricted", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "Builder", "null", "val", "null", "val", "getTitle", "null", "val", "null", "val", "true"),
            keywords("val a0: familyLink = null; val a1: parentalControl = null; val a2: screenTime = null; val a3: appLimits = null; val a4: downtime = null; val a5: guardian = null; val a6: childAccount = null; val a7: familySharing = null; val a8: sharedPurchases = null; val a9: askToBuy = null; val a10: contentRestrictions = null; val a11: managedSettings = null; val a12: deviceActivity = null; val a13: authorizationCenter = null; val a14: FamilyActivitySelection = null; val a15: ManagedSettingsStore = null; val a16: DeviceActivityCenter = null; val a17: ScreenTimeRestrictions = null; val a18: isRestricted = null; val a19: restrictionsBundle = null; val a20: userRestrictions = null; val a21: applicationRestrictions = null; val a22: getRestrictions = null; val a23: setRestrictions = null; val a24: restrictionEntry = null; val a25: family = null; val a26: parent = null; val a27: child = null; val a28: restriction = null; val a29: restrictions = null; val a30: android = null; val a31: androidx = null; val a32: Builder = null; val a33: getKey = null; val a34: getTitle = null; val a35: getType = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: familyLink = null; val a1: parentalControl = null; val a2: screenTime = null; val a3: appLimits = null; val a4: downtime = null; val a5: guardian = null; val a6: childAccount = null; val a7: familySharing = null; val a8: sharedPurchases = null; val a9: askToBuy = null; val a10: contentRestrictions = null; val a11: managedSettings = null; val a12: deviceActivity = null; val a13: authorizationCenter = null; val a14: FamilyActivitySelection = null; val a15: ManagedSettingsStore = null; val a16: DeviceActivityCenter = null; val a17: ScreenTimeRestrictions = null; val a18: isRestricted = null; val a19: restrictionsBundle = null; val a20: userRestrictions = null; val a21: applicationRestrictions = null; val a22: getRestrictions = null; val a23: setRestrictions = null; val a24: restrictionEntry = null; val a25: family = null; val a26: parent = null; val a27: child = null; val a28: restriction = null; val a29: restrictions = null; val a30: android = null; val a31: androidx = null; val a32: Builder = null; val a33: getKey = null; val a34: getTitle = null; val a35: getType = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun family424JsSwiftGroovyObjc() {
        // v0.1.424 family audit: JS ParentalControls stays plain and window dyes as before, Swift ParentalControls stays plain, Groovy FamilyLink dyes, ObjC ParentalControls stays plain.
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
            keywords("const a0 = ParentalControls; const a1 = window; const a2 = navigator; const a3 = family; const a4 = parent; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = ParentalControls; const a1 = window; const a2 = navigator; const a3 = family; const a4 = parent; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = ParentalControls; const a1 = window; const a2 = navigator; const a3 = family; const a4 = parent; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = ParentalControls; const a1 = window; const a2 = navigator; const a3 = family; const a4 = parent; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: ParentalControls = x; let a1: window = x; let a2: navigator = x; let a3: family = x; let a4: parent = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: ParentalControls = x; let a1: window = x; let a2: navigator = x; let a3: family = x; let a4: parent = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: ParentalControls = x; let a1: window = x; let a2: navigator = x; let a3: family = x; let a4: parent = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: ParentalControls = x; let a1: window = x; let a2: navigator = x; let a3: family = x; let a4: parent = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "let", "true"),
            keywords("var a0: ParentalControls = x; var a1: FamilyControls = x; var a2: PKSecureElementPass = x; var a3: foundation = x; var a4: family = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ParentalControls = x; var a1: FamilyControls = x; var a2: PKSecureElementPass = x; var a3: foundation = x; var a4: family = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "let", "true"),
            keywords("var a0: ParentalControls = x; var a1: FamilyControls = x; var a2: PKSecureElementPass = x; var a3: foundation = x; var a4: family = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ParentalControls = x; var a1: FamilyControls = x; var a2: PKSecureElementPass = x; var a3: foundation = x; var a4: family = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("DevicePolicyManager", "null", "UserManager", "null", "Builder", "null", "DISALLOW_ADD_USER", "null", "DISALLOW_CREATE_WINDOWS", "null", "DISALLOW_FACTORY_RESET", "null", "DISALLOW_SAFE_BOOT", "null", "DISALLOW_MOUNT_PHYSICAL_MEDIA", "null", "DISALLOW_ADJUST_VOLUME", "null", "DISALLOW_SYSTEM_ERROR_DIALOGS", "null", "addUserRestriction", "null", "clearUserRestriction", "null", "ParentalControls", "null", "FamilyLink", "null", "supervisedUser", "null", "isSupervisedUser", "null", "DISALLOW_INSTALL_APPS", "null", "DISALLOW_UNINSTALL_APPS", "null", "setApplicationRestrictions", "null", "getApplicationRestrictions", "null", "RestrictionEntry", "null", "RestrictionsManager", "null", "TYPE_CHOICE", "null", "TYPE_BOOLEAN", "null", "TYPE_INTEGER", "null", "TYPE_STRING", "null", "TYPE_MULTI_SELECT", "null", "TYPE_BUNDLE", "null", "TYPE_BUNDLE_ARRAY", "null", "setUserRestriction", "null", "hasUserRestriction", "null", "getUserRestrictions", "null", "DISALLOW_REMOVE_USER", "null", "DISALLOW_OUTGOING_CALLS", "null", "DISALLOW_SMS", "null", "DISALLOW_FUN", "null", "DISALLOW_CROSS_PROFILE_COPY_PASTE", "null", "DISALLOW_SHARE_LOCATION", "null", "DISALLOW_AIRPLANE_MODE", "null", "DISALLOW_AMBIENT_DISPLAY", "null", "DISALLOW_AUTOFILL", "null", "DISALLOW_BLUETOOTH", "null", "DISALLOW_CAMERA_TOGGLE", "null", "DISALLOW_CONFIG_BLUETOOTH", "null", "DISALLOW_CONFIG_CELL_BROADCASTS", "null", "DISALLOW_CONFIG_CREDENTIALS", "null", "DISALLOW_CONFIG_MOBILE_NETWORKS", "null", "DISALLOW_CONFIG_TETHERING", "null", "DISALLOW_CONFIG_VPN", "null", "DISALLOW_CONFIG_WIFI", "null", "DISALLOW_CONTENT_CAPTURE", "null", "DISALLOW_CONTENT_SUGGESTIONS", "null", "DISALLOW_DATA_ROAMING", "null", "DISALLOW_DEBUGGING_FEATURES", "null", "DISALLOW_GRANT_ADMIN", "null", "DISALLOW_INSTALL_UNKNOWN_SOURCES", "null", "DISALLOW_MICROPHONE_TOGGLE", "null", "DISALLOW_MODIFY_ACCOUNTS", "null", "DISALLOW_NETWORK_RESET", "null", "DISALLOW_PRINTING", "null", "DISALLOW_SET_USER_ICON", "null", "DISALLOW_SET_WALLPAPER", "null", "DISALLOW_SHARE_INTO_MANAGED_PROFILE", "null", "DISALLOW_UNIFIED_PASSWORD", "null", "DISALLOW_USB_FILE_TRANSFER", "null", "DISALLOW_USER_SWITCH", "null", "DISALLOW_WALLPAPER", "null", "DISALLOW_WIFI_TOGGLE", "null", "ACTION_MANAGE_RESTRICTIONS", "null", "EXTRA_RESTRICTIONS_BUNDLE", "null", "EXTRA_RESTRICTIONS_LIST", "null", "EXTRA_RESTRICTIONS_INTENT", "null", "createBundleEntry", "null", "createChoiceEntry", "null", "createMultiSelectEntry", "null", "createBooleanEntry", "null", "createIntegerEntry", "null", "createStringEntry", "null", "getSelectedString", "null", "getSelectedStrings", "null", "getIntValue", "null", "getBooleanValue", "null", "getChoiceEntries", "null", "getChoiceValues", "null", "setSelectedString", "null", "setSelectedStrings", "null", "setIntValue", "null", "setBooleanValue", "null", "getRestrictionsPendingIntent", "null", "KEY_RESTRICTIONS_PENDING", "null", "USER_RESTRICTION_SOURCE_SYSTEM", "null", "USER_RESTRICTION_SOURCE_PROFILE_OWNER", "null", "USER_RESTRICTION_SOURCE_DEVICE_OWNER", "null", "getUserRestrictionSources", "null", "setRestrictionsProvider", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("DevicePolicyManager a0 = null; UserManager a1 = null; Builder a2 = null; DISALLOW_ADD_USER a3 = null; DISALLOW_CREATE_WINDOWS a4 = null; DISALLOW_FACTORY_RESET a5 = null; DISALLOW_SAFE_BOOT a6 = null; DISALLOW_MOUNT_PHYSICAL_MEDIA a7 = null; DISALLOW_ADJUST_VOLUME a8 = null; DISALLOW_SYSTEM_ERROR_DIALOGS a9 = null; addUserRestriction a10 = null; clearUserRestriction a11 = null; ParentalControls a12 = null; FamilyLink a13 = null; supervisedUser a14 = null; isSupervisedUser a15 = null; DISALLOW_INSTALL_APPS a16 = null; DISALLOW_UNINSTALL_APPS a17 = null; setApplicationRestrictions a18 = null; getApplicationRestrictions a19 = null; RestrictionEntry a20 = null; RestrictionsManager a21 = null; TYPE_CHOICE a22 = null; TYPE_BOOLEAN a23 = null; TYPE_INTEGER a24 = null; TYPE_STRING a25 = null; TYPE_MULTI_SELECT a26 = null; TYPE_BUNDLE a27 = null; TYPE_BUNDLE_ARRAY a28 = null; setUserRestriction a29 = null; hasUserRestriction a30 = null; getUserRestrictions a31 = null; DISALLOW_REMOVE_USER a32 = null; DISALLOW_OUTGOING_CALLS a33 = null; DISALLOW_SMS a34 = null; DISALLOW_FUN a35 = null; DISALLOW_CROSS_PROFILE_COPY_PASTE a36 = null; DISALLOW_SHARE_LOCATION a37 = null; DISALLOW_AIRPLANE_MODE a38 = null; DISALLOW_AMBIENT_DISPLAY a39 = null; DISALLOW_AUTOFILL a40 = null; DISALLOW_BLUETOOTH a41 = null; DISALLOW_CAMERA_TOGGLE a42 = null; DISALLOW_CONFIG_BLUETOOTH a43 = null; DISALLOW_CONFIG_CELL_BROADCASTS a44 = null; DISALLOW_CONFIG_CREDENTIALS a45 = null; DISALLOW_CONFIG_MOBILE_NETWORKS a46 = null; DISALLOW_CONFIG_TETHERING a47 = null; DISALLOW_CONFIG_VPN a48 = null; DISALLOW_CONFIG_WIFI a49 = null; DISALLOW_CONTENT_CAPTURE a50 = null; DISALLOW_CONTENT_SUGGESTIONS a51 = null; DISALLOW_DATA_ROAMING a52 = null; DISALLOW_DEBUGGING_FEATURES a53 = null; DISALLOW_GRANT_ADMIN a54 = null; DISALLOW_INSTALL_UNKNOWN_SOURCES a55 = null; DISALLOW_MICROPHONE_TOGGLE a56 = null; DISALLOW_MODIFY_ACCOUNTS a57 = null; DISALLOW_NETWORK_RESET a58 = null; DISALLOW_PRINTING a59 = null; DISALLOW_SET_USER_ICON a60 = null; DISALLOW_SET_WALLPAPER a61 = null; DISALLOW_SHARE_INTO_MANAGED_PROFILE a62 = null; DISALLOW_UNIFIED_PASSWORD a63 = null; DISALLOW_USB_FILE_TRANSFER a64 = null; DISALLOW_USER_SWITCH a65 = null; DISALLOW_WALLPAPER a66 = null; DISALLOW_WIFI_TOGGLE a67 = null; ACTION_MANAGE_RESTRICTIONS a68 = null; EXTRA_RESTRICTIONS_BUNDLE a69 = null; EXTRA_RESTRICTIONS_LIST a70 = null; EXTRA_RESTRICTIONS_INTENT a71 = null; createBundleEntry a72 = null; createChoiceEntry a73 = null; createMultiSelectEntry a74 = null; createBooleanEntry a75 = null; createIntegerEntry a76 = null; createStringEntry a77 = null; getSelectedString a78 = null; getSelectedStrings a79 = null; getIntValue a80 = null; getBooleanValue a81 = null; getChoiceEntries a82 = null; getChoiceValues a83 = null; setSelectedString a84 = null; setSelectedStrings a85 = null; setIntValue a86 = null; setBooleanValue a87 = null; getRestrictionsPendingIntent a88 = null; KEY_RESTRICTIONS_PENDING a89 = null; USER_RESTRICTION_SOURCE_SYSTEM a90 = null; USER_RESTRICTION_SOURCE_PROFILE_OWNER a91 = null; USER_RESTRICTION_SOURCE_DEVICE_OWNER a92 = null; getUserRestrictionSources a93 = null; setRestrictionsProvider a94 = null; family a95 = null; parent a96 = null; child a97 = null; restriction a98 = null; android a99 = null; androidx a100 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("DevicePolicyManager a0 = null; UserManager a1 = null; Builder a2 = null; DISALLOW_ADD_USER a3 = null; DISALLOW_CREATE_WINDOWS a4 = null; DISALLOW_FACTORY_RESET a5 = null; DISALLOW_SAFE_BOOT a6 = null; DISALLOW_MOUNT_PHYSICAL_MEDIA a7 = null; DISALLOW_ADJUST_VOLUME a8 = null; DISALLOW_SYSTEM_ERROR_DIALOGS a9 = null; addUserRestriction a10 = null; clearUserRestriction a11 = null; ParentalControls a12 = null; FamilyLink a13 = null; supervisedUser a14 = null; isSupervisedUser a15 = null; DISALLOW_INSTALL_APPS a16 = null; DISALLOW_UNINSTALL_APPS a17 = null; setApplicationRestrictions a18 = null; getApplicationRestrictions a19 = null; RestrictionEntry a20 = null; RestrictionsManager a21 = null; TYPE_CHOICE a22 = null; TYPE_BOOLEAN a23 = null; TYPE_INTEGER a24 = null; TYPE_STRING a25 = null; TYPE_MULTI_SELECT a26 = null; TYPE_BUNDLE a27 = null; TYPE_BUNDLE_ARRAY a28 = null; setUserRestriction a29 = null; hasUserRestriction a30 = null; getUserRestrictions a31 = null; DISALLOW_REMOVE_USER a32 = null; DISALLOW_OUTGOING_CALLS a33 = null; DISALLOW_SMS a34 = null; DISALLOW_FUN a35 = null; DISALLOW_CROSS_PROFILE_COPY_PASTE a36 = null; DISALLOW_SHARE_LOCATION a37 = null; DISALLOW_AIRPLANE_MODE a38 = null; DISALLOW_AMBIENT_DISPLAY a39 = null; DISALLOW_AUTOFILL a40 = null; DISALLOW_BLUETOOTH a41 = null; DISALLOW_CAMERA_TOGGLE a42 = null; DISALLOW_CONFIG_BLUETOOTH a43 = null; DISALLOW_CONFIG_CELL_BROADCASTS a44 = null; DISALLOW_CONFIG_CREDENTIALS a45 = null; DISALLOW_CONFIG_MOBILE_NETWORKS a46 = null; DISALLOW_CONFIG_TETHERING a47 = null; DISALLOW_CONFIG_VPN a48 = null; DISALLOW_CONFIG_WIFI a49 = null; DISALLOW_CONTENT_CAPTURE a50 = null; DISALLOW_CONTENT_SUGGESTIONS a51 = null; DISALLOW_DATA_ROAMING a52 = null; DISALLOW_DEBUGGING_FEATURES a53 = null; DISALLOW_GRANT_ADMIN a54 = null; DISALLOW_INSTALL_UNKNOWN_SOURCES a55 = null; DISALLOW_MICROPHONE_TOGGLE a56 = null; DISALLOW_MODIFY_ACCOUNTS a57 = null; DISALLOW_NETWORK_RESET a58 = null; DISALLOW_PRINTING a59 = null; DISALLOW_SET_USER_ICON a60 = null; DISALLOW_SET_WALLPAPER a61 = null; DISALLOW_SHARE_INTO_MANAGED_PROFILE a62 = null; DISALLOW_UNIFIED_PASSWORD a63 = null; DISALLOW_USB_FILE_TRANSFER a64 = null; DISALLOW_USER_SWITCH a65 = null; DISALLOW_WALLPAPER a66 = null; DISALLOW_WIFI_TOGGLE a67 = null; ACTION_MANAGE_RESTRICTIONS a68 = null; EXTRA_RESTRICTIONS_BUNDLE a69 = null; EXTRA_RESTRICTIONS_LIST a70 = null; EXTRA_RESTRICTIONS_INTENT a71 = null; createBundleEntry a72 = null; createChoiceEntry a73 = null; createMultiSelectEntry a74 = null; createBooleanEntry a75 = null; createIntegerEntry a76 = null; createStringEntry a77 = null; getSelectedString a78 = null; getSelectedStrings a79 = null; getIntValue a80 = null; getBooleanValue a81 = null; getChoiceEntries a82 = null; getChoiceValues a83 = null; setSelectedString a84 = null; setSelectedStrings a85 = null; setIntValue a86 = null; setBooleanValue a87 = null; getRestrictionsPendingIntent a88 = null; KEY_RESTRICTIONS_PENDING a89 = null; USER_RESTRICTION_SOURCE_SYSTEM a90 = null; USER_RESTRICTION_SOURCE_PROFILE_OWNER a91 = null; USER_RESTRICTION_SOURCE_DEVICE_OWNER a92 = null; getUserRestrictionSources a93 = null; setRestrictionsProvider a94 = null; family a95 = null; parent a96 = null; child a97 = null; restriction a98 = null; android a99 = null; androidx a100 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "isRestricted", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "Builder", "null", "null", "getTitle", "null", "null", "def", "true"),
            keywords("familyLink a0 = null; parentalControl a1 = null; screenTime a2 = null; appLimits a3 = null; downtime a4 = null; guardian a5 = null; childAccount a6 = null; familySharing a7 = null; sharedPurchases a8 = null; askToBuy a9 = null; contentRestrictions a10 = null; managedSettings a11 = null; deviceActivity a12 = null; authorizationCenter a13 = null; FamilyActivitySelection a14 = null; ManagedSettingsStore a15 = null; DeviceActivityCenter a16 = null; ScreenTimeRestrictions a17 = null; isRestricted a18 = null; restrictionsBundle a19 = null; userRestrictions a20 = null; applicationRestrictions a21 = null; getRestrictions a22 = null; setRestrictions a23 = null; restrictionEntry a24 = null; family a25 = null; parent a26 = null; child a27 = null; restriction a28 = null; restrictions a29 = null; android a30 = null; androidx a31 = null; Builder a32 = null; getKey a33 = null; getTitle a34 = null; getType a35 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("familyLink a0 = null; parentalControl a1 = null; screenTime a2 = null; appLimits a3 = null; downtime a4 = null; guardian a5 = null; childAccount a6 = null; familySharing a7 = null; sharedPurchases a8 = null; askToBuy a9 = null; contentRestrictions a10 = null; managedSettings a11 = null; deviceActivity a12 = null; authorizationCenter a13 = null; FamilyActivitySelection a14 = null; ManagedSettingsStore a15 = null; DeviceActivityCenter a16 = null; ScreenTimeRestrictions a17 = null; isRestricted a18 = null; restrictionsBundle a19 = null; userRestrictions a20 = null; applicationRestrictions a21 = null; getRestrictions a22 = null; setRestrictions a23 = null; restrictionEntry a24 = null; family a25 = null; parent a26 = null; child a27 = null; restriction a28 = null; restrictions a29 = null; android a30 = null; androidx a31 = null; Builder a32 = null; getKey a33 = null; getTitle a34 = null; getType a35 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("ParentalControls *a0 = nil; FamilyControls *a1 = nil; PKSecureElementPass *a2 = nil; foundation *a3 = nil; family *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("ParentalControls *a0 = nil; FamilyControls *a1 = nil; PKSecureElementPass *a2 = nil; foundation *a3 = nil; family *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("ParentalControls *a0 = nil; FamilyControls *a1 = nil; PKSecureElementPass *a2 = nil; foundation *a3 = nil; family *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("ParentalControls *a0 = nil; FamilyControls *a1 = nil; PKSecureElementPass *a2 = nil; foundation *a3 = nil; family *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun family424DartCsHtmlPythonConfirm() {
        // v0.1.424 family audit: Dart ImagePicker dyes as before and ParentalControls stays plain, C# FileOpenPicker dyes as before; HTML data-family and family dye as before, Python ParentalControls stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: ParentalControls = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: family = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ParentalControls = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: family = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: ParentalControls = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: family = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ParentalControls = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: family = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("ParentalControls a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; family a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ParentalControls a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; family a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("ParentalControls a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; family a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ParentalControls a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; family a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-family", "family", "</div", "<script", "</script"),
            keywords("<div data-family=\"secret\" family=\"x\"></div><script>const a = family;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-family=\"secret\" family=\"x\"></div><script>const a = family;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-family", "family", "</div", "<script", "</script"),
            keywords("<div data-family=\"secret\" family=\"x\"></div><script>const a = family;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-family=\"secret\" family=\"x\"></div><script>const a = family;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = ParentalControls\nb = family\nc = parent\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ParentalControls\nb = family\nc = parent\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = ParentalControls\nb = family\nc = parent\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ParentalControls\nb = family\nc = parent\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: FamilyScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: FamilyScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 424\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 424\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 424\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 424\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = FamilyScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = FamilyScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 424; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 424; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 424\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 424\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 424\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 424\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 424; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 424; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 424; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 424; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: FamilyScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: FamilyScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 424\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 424\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 424\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 424\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = FamilyScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = FamilyScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 424; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 424; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 424\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 424\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 424\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 424\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 424; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 424; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 424; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 424; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("FamilyScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("FamilyScreen true", SyntaxLanguage.PLAIN)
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
            keywords("FamilyScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("FamilyScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
