package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageShortcutTest: shortcut audit tests in
 * v0.1.354 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageShortcutTest {

    @Test
    fun shortcut354KotlinJavaSwift() {
        // v0.1.354 shortcut audit: Kotlin ShortcutManager and LauncherApps, Java ShortcutInfo, Swift UIApplicationShortcutItem and INShortcut dye; shortcut stays plain, AppWidgetProvider dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "ShortcutManager", "val", "ShortcutInfo", "val", "ShortcutInfoCompat", "val", "ShortcutManagerCompat", "val", "LauncherApps", "val", "LauncherActivityInfo", "val", "LauncherUserInfo", "val", "PinItemRequest", "val", "ShortcutQuery", "val", "ShortcutIconResource", "val", "getManifestShortcuts", "val", "getDynamicShortcuts", "val", "getPinnedShortcuts", "val", "setDynamicShortcuts", "val", "addDynamicShortcuts", "val", "updateShortcuts", "val", "removeDynamicShortcuts", "val", "removeAllDynamicShortcuts", "val", "disableShortcuts", "val", "enableShortcuts", "val", "isRateLimitingActive", "val", "getMaxShortcutCountPerActivity", "val", "getRemainingCallCount", "val", "reportShortcutUsed", "val", "isRequestPinShortcutSupported", "val", "requestPinShortcut", "val", "createShortcutResultIntent", "val", "pushDynamicShortcut", "val", "val", "val", "hasShortcutHostPermission", "val", "getShortcuts", "val", "startShortcut", "val", "getShortcutConfigActivityList", "val", "startShortcutConfigActivity", "val", "val", "val", "val", "val", "onShortcutsChanged", "val", "setShortLabel", "val", "setLongLabel", "val", "setDisabledMessage", "val", "getShortLabel", "val", "getLongLabel", "val", "getDisabledMessage", "val", "val", "val", "isPinned", "val", "isDeclaredInManifest", "val", "hasKeyFieldsOnly", "val", "getIconResourceId", "val", "getLastChangedTimestamp", "val", "setLocusId", "val", "getLocusId", "val", "ACTION_CREATE_SHORTCUT", "val", "ACTION_INSTALL_SHORTCUT", "val", "ACTION_UNINSTALL_SHORTCUT", "val", "EXTRA_SHORTCUT_INTENT", "val", "EXTRA_SHORTCUT_NAME", "val", "EXTRA_SHORTCUT_ICON", "val", "EXTRA_SHORTCUT_ICON_RESOURCE", "val", "EXTRA_SHORTCUT_ID", "val", "EXTRA_SHORTCUT_DUPLICATE", "val", "EXTRA_PIN_ITEM_REQUEST", "val", "REQUEST_TYPE_SHORTCUT", "val", "FLAG_MATCH_ALL", "val", "FLAG_MATCH_DYNAMIC", "val", "FLAG_MATCH_MANIFEST", "val", "FLAG_MATCH_PINNED", "val", "FLAG_MATCH_ALL_WITH_ALL_PINNED", "val", "FLAG_MATCH_CACHED", "val", "FLAG_MATCH_KEY_FIELDS_ONLY", "val", "SHORTCUT_MATCH_DYNAMIC", "val", "SHORTCUT_MATCH_MANIFEST", "val", "SHORTCUT_MATCH_PINNED", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "isValid", "val", "registerCallback", "val", "unregisterCallback", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: ShortcutManager = x; val a1: ShortcutInfo = x; val a2: ShortcutInfoCompat = x; val a3: ShortcutManagerCompat = x; val a4: LauncherApps = x; val a5: LauncherActivityInfo = x; val a6: LauncherUserInfo = x; val a7: PinItemRequest = x; val a8: ShortcutQuery = x; val a9: ShortcutIconResource = x; val a10: getManifestShortcuts = x; val a11: getDynamicShortcuts = x; val a12: getPinnedShortcuts = x; val a13: setDynamicShortcuts = x; val a14: addDynamicShortcuts = x; val a15: updateShortcuts = x; val a16: removeDynamicShortcuts = x; val a17: removeAllDynamicShortcuts = x; val a18: disableShortcuts = x; val a19: enableShortcuts = x; val a20: isRateLimitingActive = x; val a21: getMaxShortcutCountPerActivity = x; val a22: getRemainingCallCount = x; val a23: reportShortcutUsed = x; val a24: isRequestPinShortcutSupported = x; val a25: requestPinShortcut = x; val a26: createShortcutResultIntent = x; val a27: pushDynamicShortcut = x; val a28: getIconMaxWidth = x; val a29: getIconMaxHeight = x; val a30: hasShortcutHostPermission = x; val a31: getShortcuts = x; val a32: startShortcut = x; val a33: getShortcutConfigActivityList = x; val a34: startShortcutConfigActivity = x; val a35: getActivityList = x; val a36: resolveActivity = x; val a37: startMainActivity = x; val a38: startAppDetailsActivity = x; val a39: onShortcutsChanged = x; val a40: setShortLabel = x; val a41: setLongLabel = x; val a42: setDisabledMessage = x; val a43: getShortLabel = x; val a44: getLongLabel = x; val a45: getDisabledMessage = x; val a46: isDynamic = x; val a47: isManifest = x; val a48: isPinned = x; val a49: isDeclaredInManifest = x; val a50: hasKeyFieldsOnly = x; val a51: getIconResourceId = x; val a52: getLastChangedTimestamp = x; val a53: setLocusId = x; val a54: getLocusId = x; val a55: ACTION_CREATE_SHORTCUT = x; val a56: ACTION_INSTALL_SHORTCUT = x; val a57: ACTION_UNINSTALL_SHORTCUT = x; val a58: EXTRA_SHORTCUT_INTENT = x; val a59: EXTRA_SHORTCUT_NAME = x; val a60: EXTRA_SHORTCUT_ICON = x; val a61: EXTRA_SHORTCUT_ICON_RESOURCE = x; val a62: EXTRA_SHORTCUT_ID = x; val a63: EXTRA_SHORTCUT_DUPLICATE = x; val a64: EXTRA_PIN_ITEM_REQUEST = x; val a65: REQUEST_TYPE_SHORTCUT = x; val a66: FLAG_MATCH_ALL = x; val a67: FLAG_MATCH_DYNAMIC = x; val a68: FLAG_MATCH_MANIFEST = x; val a69: FLAG_MATCH_PINNED = x; val a70: FLAG_MATCH_ALL_WITH_ALL_PINNED = x; val a71: FLAG_MATCH_CACHED = x; val a72: FLAG_MATCH_KEY_FIELDS_ONLY = x; val a73: SHORTCUT_MATCH_DYNAMIC = x; val a74: SHORTCUT_MATCH_MANIFEST = x; val a75: SHORTCUT_MATCH_PINNED = x; val a76: getId = x; val a77: getPackage = x; val a78: getActivity = x; val a79: getIntent = x; val a80: setIntent = x; val a81: setIcon = x; val a82: setRank = x; val a83: getRank = x; val a84: isEnabled = x; val a85: accept = x; val a86: isValid = x; val a87: registerCallback = x; val a88: unregisterCallback = x; val a89: getLabel = x; val a90: getIcon = x; val a91: shortcut = x; val a92: launcher = x; val a93: content = x; val a94: pm = x; val a95: app = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ShortcutManager = x; val a1: ShortcutInfo = x; val a2: ShortcutInfoCompat = x; val a3: ShortcutManagerCompat = x; val a4: LauncherApps = x; val a5: LauncherActivityInfo = x; val a6: LauncherUserInfo = x; val a7: PinItemRequest = x; val a8: ShortcutQuery = x; val a9: ShortcutIconResource = x; val a10: getManifestShortcuts = x; val a11: getDynamicShortcuts = x; val a12: getPinnedShortcuts = x; val a13: setDynamicShortcuts = x; val a14: addDynamicShortcuts = x; val a15: updateShortcuts = x; val a16: removeDynamicShortcuts = x; val a17: removeAllDynamicShortcuts = x; val a18: disableShortcuts = x; val a19: enableShortcuts = x; val a20: isRateLimitingActive = x; val a21: getMaxShortcutCountPerActivity = x; val a22: getRemainingCallCount = x; val a23: reportShortcutUsed = x; val a24: isRequestPinShortcutSupported = x; val a25: requestPinShortcut = x; val a26: createShortcutResultIntent = x; val a27: pushDynamicShortcut = x; val a28: getIconMaxWidth = x; val a29: getIconMaxHeight = x; val a30: hasShortcutHostPermission = x; val a31: getShortcuts = x; val a32: startShortcut = x; val a33: getShortcutConfigActivityList = x; val a34: startShortcutConfigActivity = x; val a35: getActivityList = x; val a36: resolveActivity = x; val a37: startMainActivity = x; val a38: startAppDetailsActivity = x; val a39: onShortcutsChanged = x; val a40: setShortLabel = x; val a41: setLongLabel = x; val a42: setDisabledMessage = x; val a43: getShortLabel = x; val a44: getLongLabel = x; val a45: getDisabledMessage = x; val a46: isDynamic = x; val a47: isManifest = x; val a48: isPinned = x; val a49: isDeclaredInManifest = x; val a50: hasKeyFieldsOnly = x; val a51: getIconResourceId = x; val a52: getLastChangedTimestamp = x; val a53: setLocusId = x; val a54: getLocusId = x; val a55: ACTION_CREATE_SHORTCUT = x; val a56: ACTION_INSTALL_SHORTCUT = x; val a57: ACTION_UNINSTALL_SHORTCUT = x; val a58: EXTRA_SHORTCUT_INTENT = x; val a59: EXTRA_SHORTCUT_NAME = x; val a60: EXTRA_SHORTCUT_ICON = x; val a61: EXTRA_SHORTCUT_ICON_RESOURCE = x; val a62: EXTRA_SHORTCUT_ID = x; val a63: EXTRA_SHORTCUT_DUPLICATE = x; val a64: EXTRA_PIN_ITEM_REQUEST = x; val a65: REQUEST_TYPE_SHORTCUT = x; val a66: FLAG_MATCH_ALL = x; val a67: FLAG_MATCH_DYNAMIC = x; val a68: FLAG_MATCH_MANIFEST = x; val a69: FLAG_MATCH_PINNED = x; val a70: FLAG_MATCH_ALL_WITH_ALL_PINNED = x; val a71: FLAG_MATCH_CACHED = x; val a72: FLAG_MATCH_KEY_FIELDS_ONLY = x; val a73: SHORTCUT_MATCH_DYNAMIC = x; val a74: SHORTCUT_MATCH_MANIFEST = x; val a75: SHORTCUT_MATCH_PINNED = x; val a76: getId = x; val a77: getPackage = x; val a78: getActivity = x; val a79: getIntent = x; val a80: setIntent = x; val a81: setIcon = x; val a82: setRank = x; val a83: getRank = x; val a84: isEnabled = x; val a85: accept = x; val a86: isValid = x; val a87: registerCallback = x; val a88: unregisterCallback = x; val a89: getLabel = x; val a90: getIcon = x; val a91: shortcut = x; val a92: launcher = x; val a93: content = x; val a94: pm = x; val a95: app = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "getShortcutIconResId", "val", "getShortcutIconDrawable", "val", "resetThrottling", "val", "setQueryFlags", "val", "setShortcutIds", "val", "setChangedSince", "val", "getRequestType", "val", "getShortcutInfo", "val", "getComponentName", "val", "val", "getBadgedIcon", "val", "IconCompat", "val", "LocusId", "val", "SHORTCUT_MATCH_ALL", "val", "SHORTCUT_MATCH_ALL_WITH_ALL_PINNED", "val", "SHORTCUT_MATCH_CACHED", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: getShortcutIconResId = x; val a1: getShortcutIconDrawable = x; val a2: resetThrottling = x; val a3: setQueryFlags = x; val a4: setShortcutIds = x; val a5: setChangedSince = x; val a6: getRequestType = x; val a7: getShortcutInfo = x; val a8: getComponentName = x; val a9: getFirstInstallTime = x; val a10: getBadgedIcon = x; val a11: IconCompat = x; val a12: LocusId = x; val a13: SHORTCUT_MATCH_ALL = x; val a14: SHORTCUT_MATCH_ALL_WITH_ALL_PINNED = x; val a15: SHORTCUT_MATCH_CACHED = x; val a16: onPackageAdded = x; val a17: onPackageRemoved = x; val a18: onPackageChanged = x; val a19: setPackage = x; val a20: getProfiles = x; val a21: shortcut = x; val a22: launcher = x; val a23: content = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: getShortcutIconResId = x; val a1: getShortcutIconDrawable = x; val a2: resetThrottling = x; val a3: setQueryFlags = x; val a4: setShortcutIds = x; val a5: setChangedSince = x; val a6: getRequestType = x; val a7: getShortcutInfo = x; val a8: getComponentName = x; val a9: getFirstInstallTime = x; val a10: getBadgedIcon = x; val a11: IconCompat = x; val a12: LocusId = x; val a13: SHORTCUT_MATCH_ALL = x; val a14: SHORTCUT_MATCH_ALL_WITH_ALL_PINNED = x; val a15: SHORTCUT_MATCH_CACHED = x; val a16: onPackageAdded = x; val a17: onPackageRemoved = x; val a18: onPackageChanged = x; val a19: setPackage = x; val a20: getProfiles = x; val a21: shortcut = x; val a22: launcher = x; val a23: content = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("ShortcutManager", "null", "ShortcutInfo", "null", "ShortcutInfoCompat", "null", "ShortcutManagerCompat", "null", "LauncherApps", "null", "LauncherActivityInfo", "null", "LauncherUserInfo", "null", "PinItemRequest", "null", "ShortcutQuery", "null", "ShortcutIconResource", "null", "getManifestShortcuts", "null", "getDynamicShortcuts", "null", "getPinnedShortcuts", "null", "setDynamicShortcuts", "null", "addDynamicShortcuts", "null", "updateShortcuts", "null", "removeDynamicShortcuts", "null", "removeAllDynamicShortcuts", "null", "disableShortcuts", "null", "enableShortcuts", "null", "isRateLimitingActive", "null", "getMaxShortcutCountPerActivity", "null", "getRemainingCallCount", "null", "reportShortcutUsed", "null", "isRequestPinShortcutSupported", "null", "requestPinShortcut", "null", "createShortcutResultIntent", "null", "pushDynamicShortcut", "null", "null", "null", "hasShortcutHostPermission", "null", "getShortcuts", "null", "startShortcut", "null", "getShortcutConfigActivityList", "null", "startShortcutConfigActivity", "null", "null", "null", "null", "null", "onShortcutsChanged", "null", "setShortLabel", "null", "setLongLabel", "null", "setDisabledMessage", "null", "getShortLabel", "null", "getLongLabel", "null", "getDisabledMessage", "null", "null", "null", "isPinned", "null", "isDeclaredInManifest", "null", "hasKeyFieldsOnly", "null", "getIconResourceId", "null", "getLastChangedTimestamp", "null", "setLocusId", "null", "getLocusId", "null", "ACTION_CREATE_SHORTCUT", "null", "ACTION_INSTALL_SHORTCUT", "null", "ACTION_UNINSTALL_SHORTCUT", "null", "EXTRA_SHORTCUT_INTENT", "null", "EXTRA_SHORTCUT_NAME", "null", "EXTRA_SHORTCUT_ICON", "null", "EXTRA_SHORTCUT_ICON_RESOURCE", "null", "EXTRA_SHORTCUT_ID", "null", "EXTRA_SHORTCUT_DUPLICATE", "null", "EXTRA_PIN_ITEM_REQUEST", "null", "REQUEST_TYPE_SHORTCUT", "null", "FLAG_MATCH_ALL", "null", "FLAG_MATCH_DYNAMIC", "null", "FLAG_MATCH_MANIFEST", "null", "FLAG_MATCH_PINNED", "null", "FLAG_MATCH_ALL_WITH_ALL_PINNED", "null", "FLAG_MATCH_CACHED", "null", "FLAG_MATCH_KEY_FIELDS_ONLY", "null", "SHORTCUT_MATCH_DYNAMIC", "null", "SHORTCUT_MATCH_MANIFEST", "null", "SHORTCUT_MATCH_PINNED", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "isValid", "null", "registerCallback", "null", "unregisterCallback", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("ShortcutManager a0 = null; ShortcutInfo a1 = null; ShortcutInfoCompat a2 = null; ShortcutManagerCompat a3 = null; LauncherApps a4 = null; LauncherActivityInfo a5 = null; LauncherUserInfo a6 = null; PinItemRequest a7 = null; ShortcutQuery a8 = null; ShortcutIconResource a9 = null; getManifestShortcuts a10 = null; getDynamicShortcuts a11 = null; getPinnedShortcuts a12 = null; setDynamicShortcuts a13 = null; addDynamicShortcuts a14 = null; updateShortcuts a15 = null; removeDynamicShortcuts a16 = null; removeAllDynamicShortcuts a17 = null; disableShortcuts a18 = null; enableShortcuts a19 = null; isRateLimitingActive a20 = null; getMaxShortcutCountPerActivity a21 = null; getRemainingCallCount a22 = null; reportShortcutUsed a23 = null; isRequestPinShortcutSupported a24 = null; requestPinShortcut a25 = null; createShortcutResultIntent a26 = null; pushDynamicShortcut a27 = null; getIconMaxWidth a28 = null; getIconMaxHeight a29 = null; hasShortcutHostPermission a30 = null; getShortcuts a31 = null; startShortcut a32 = null; getShortcutConfigActivityList a33 = null; startShortcutConfigActivity a34 = null; getActivityList a35 = null; resolveActivity a36 = null; startMainActivity a37 = null; startAppDetailsActivity a38 = null; onShortcutsChanged a39 = null; setShortLabel a40 = null; setLongLabel a41 = null; setDisabledMessage a42 = null; getShortLabel a43 = null; getLongLabel a44 = null; getDisabledMessage a45 = null; isDynamic a46 = null; isManifest a47 = null; isPinned a48 = null; isDeclaredInManifest a49 = null; hasKeyFieldsOnly a50 = null; getIconResourceId a51 = null; getLastChangedTimestamp a52 = null; setLocusId a53 = null; getLocusId a54 = null; ACTION_CREATE_SHORTCUT a55 = null; ACTION_INSTALL_SHORTCUT a56 = null; ACTION_UNINSTALL_SHORTCUT a57 = null; EXTRA_SHORTCUT_INTENT a58 = null; EXTRA_SHORTCUT_NAME a59 = null; EXTRA_SHORTCUT_ICON a60 = null; EXTRA_SHORTCUT_ICON_RESOURCE a61 = null; EXTRA_SHORTCUT_ID a62 = null; EXTRA_SHORTCUT_DUPLICATE a63 = null; EXTRA_PIN_ITEM_REQUEST a64 = null; REQUEST_TYPE_SHORTCUT a65 = null; FLAG_MATCH_ALL a66 = null; FLAG_MATCH_DYNAMIC a67 = null; FLAG_MATCH_MANIFEST a68 = null; FLAG_MATCH_PINNED a69 = null; FLAG_MATCH_ALL_WITH_ALL_PINNED a70 = null; FLAG_MATCH_CACHED a71 = null; FLAG_MATCH_KEY_FIELDS_ONLY a72 = null; SHORTCUT_MATCH_DYNAMIC a73 = null; SHORTCUT_MATCH_MANIFEST a74 = null; SHORTCUT_MATCH_PINNED a75 = null; getId a76 = null; getPackage a77 = null; getActivity a78 = null; getIntent a79 = null; setIntent a80 = null; setIcon a81 = null; setRank a82 = null; getRank a83 = null; isEnabled a84 = null; accept a85 = null; isValid a86 = null; registerCallback a87 = null; unregisterCallback a88 = null; getLabel a89 = null; getIcon a90 = null; shortcut a91 = null; launcher a92 = null; content a93 = null; pm a94 = null; app a95 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("ShortcutManager a0 = null; ShortcutInfo a1 = null; ShortcutInfoCompat a2 = null; ShortcutManagerCompat a3 = null; LauncherApps a4 = null; LauncherActivityInfo a5 = null; LauncherUserInfo a6 = null; PinItemRequest a7 = null; ShortcutQuery a8 = null; ShortcutIconResource a9 = null; getManifestShortcuts a10 = null; getDynamicShortcuts a11 = null; getPinnedShortcuts a12 = null; setDynamicShortcuts a13 = null; addDynamicShortcuts a14 = null; updateShortcuts a15 = null; removeDynamicShortcuts a16 = null; removeAllDynamicShortcuts a17 = null; disableShortcuts a18 = null; enableShortcuts a19 = null; isRateLimitingActive a20 = null; getMaxShortcutCountPerActivity a21 = null; getRemainingCallCount a22 = null; reportShortcutUsed a23 = null; isRequestPinShortcutSupported a24 = null; requestPinShortcut a25 = null; createShortcutResultIntent a26 = null; pushDynamicShortcut a27 = null; getIconMaxWidth a28 = null; getIconMaxHeight a29 = null; hasShortcutHostPermission a30 = null; getShortcuts a31 = null; startShortcut a32 = null; getShortcutConfigActivityList a33 = null; startShortcutConfigActivity a34 = null; getActivityList a35 = null; resolveActivity a36 = null; startMainActivity a37 = null; startAppDetailsActivity a38 = null; onShortcutsChanged a39 = null; setShortLabel a40 = null; setLongLabel a41 = null; setDisabledMessage a42 = null; getShortLabel a43 = null; getLongLabel a44 = null; getDisabledMessage a45 = null; isDynamic a46 = null; isManifest a47 = null; isPinned a48 = null; isDeclaredInManifest a49 = null; hasKeyFieldsOnly a50 = null; getIconResourceId a51 = null; getLastChangedTimestamp a52 = null; setLocusId a53 = null; getLocusId a54 = null; ACTION_CREATE_SHORTCUT a55 = null; ACTION_INSTALL_SHORTCUT a56 = null; ACTION_UNINSTALL_SHORTCUT a57 = null; EXTRA_SHORTCUT_INTENT a58 = null; EXTRA_SHORTCUT_NAME a59 = null; EXTRA_SHORTCUT_ICON a60 = null; EXTRA_SHORTCUT_ICON_RESOURCE a61 = null; EXTRA_SHORTCUT_ID a62 = null; EXTRA_SHORTCUT_DUPLICATE a63 = null; EXTRA_PIN_ITEM_REQUEST a64 = null; REQUEST_TYPE_SHORTCUT a65 = null; FLAG_MATCH_ALL a66 = null; FLAG_MATCH_DYNAMIC a67 = null; FLAG_MATCH_MANIFEST a68 = null; FLAG_MATCH_PINNED a69 = null; FLAG_MATCH_ALL_WITH_ALL_PINNED a70 = null; FLAG_MATCH_CACHED a71 = null; FLAG_MATCH_KEY_FIELDS_ONLY a72 = null; SHORTCUT_MATCH_DYNAMIC a73 = null; SHORTCUT_MATCH_MANIFEST a74 = null; SHORTCUT_MATCH_PINNED a75 = null; getId a76 = null; getPackage a77 = null; getActivity a78 = null; getIntent a79 = null; setIntent a80 = null; setIcon a81 = null; setRank a82 = null; getRank a83 = null; isEnabled a84 = null; accept a85 = null; isValid a86 = null; registerCallback a87 = null; unregisterCallback a88 = null; getLabel a89 = null; getIcon a90 = null; shortcut a91 = null; launcher a92 = null; content a93 = null; pm a94 = null; app a95 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("getShortcutIconResId", "null", "getShortcutIconDrawable", "null", "resetThrottling", "null", "setQueryFlags", "null", "setShortcutIds", "null", "setChangedSince", "null", "getRequestType", "null", "getShortcutInfo", "null", "getComponentName", "null", "null", "getBadgedIcon", "null", "IconCompat", "null", "LocusId", "null", "SHORTCUT_MATCH_ALL", "null", "SHORTCUT_MATCH_ALL_WITH_ALL_PINNED", "null", "SHORTCUT_MATCH_CACHED", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("getShortcutIconResId a0 = null; getShortcutIconDrawable a1 = null; resetThrottling a2 = null; setQueryFlags a3 = null; setShortcutIds a4 = null; setChangedSince a5 = null; getRequestType a6 = null; getShortcutInfo a7 = null; getComponentName a8 = null; getFirstInstallTime a9 = null; getBadgedIcon a10 = null; IconCompat a11 = null; LocusId a12 = null; SHORTCUT_MATCH_ALL a13 = null; SHORTCUT_MATCH_ALL_WITH_ALL_PINNED a14 = null; SHORTCUT_MATCH_CACHED a15 = null; onPackageAdded a16 = null; onPackageRemoved a17 = null; onPackageChanged a18 = null; setPackage a19 = null; getProfiles a20 = null; shortcut a21 = null; launcher a22 = null; content a23 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("getShortcutIconResId a0 = null; getShortcutIconDrawable a1 = null; resetThrottling a2 = null; setQueryFlags a3 = null; setShortcutIds a4 = null; setChangedSince a5 = null; getRequestType a6 = null; getShortcutInfo a7 = null; getComponentName a8 = null; getFirstInstallTime a9 = null; getBadgedIcon a10 = null; IconCompat a11 = null; LocusId a12 = null; SHORTCUT_MATCH_ALL a13 = null; SHORTCUT_MATCH_ALL_WITH_ALL_PINNED a14 = null; SHORTCUT_MATCH_CACHED a15 = null; onPackageAdded a16 = null; onPackageRemoved a17 = null; onPackageChanged a18 = null; setPackage a19 = null; getProfiles a20 = null; shortcut a21 = null; launcher a22 = null; content a23 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("var", "UIApplicationShortcutItem", "var", "UIMutableApplicationShortcutItem", "var", "UIApplicationShortcutIcon", "var", "UIApplicationShortcutIconType", "var", "INShortcut", "var", "INVoiceShortcut", "var", "INRelevantShortcut", "var", "INRelevantShortcutStore", "var", "INVoiceShortcutCenter", "var", "INUIAddVoiceShortcutButton", "var", "INUIAddVoiceShortcutViewController", "var", "INUIEditVoiceShortcutViewController", "var", "AppShortcut", "var", "AppShortcutsProvider", "var", "AppShortcutPhrase", "var", "shortcutItems", "var", "localizedTitle", "var", "localizedSubtitle", "var", "templateImageName", "var", "systemImageName", "var", "getAllVoiceShortcuts", "var", "setShortcutSuggestions", "var", "relevantShortcuts", "var", "setRelevantShortcuts", "var", "updateAppShortcutParameters", "var", "appShortcuts", "var", "donateShortcut", "var", "deleteDonatedShortcuts", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: UIApplicationShortcutItem = x; var a1: UIMutableApplicationShortcutItem = x; var a2: UIApplicationShortcutIcon = x; var a3: UIApplicationShortcutIconType = x; var a4: INShortcut = x; var a5: INVoiceShortcut = x; var a6: INRelevantShortcut = x; var a7: INRelevantShortcutStore = x; var a8: INVoiceShortcutCenter = x; var a9: INUIAddVoiceShortcutButton = x; var a10: INUIAddVoiceShortcutViewController = x; var a11: INUIEditVoiceShortcutViewController = x; var a12: AppShortcut = x; var a13: AppShortcutsProvider = x; var a14: AppShortcutPhrase = x; var a15: shortcutItems = x; var a16: localizedTitle = x; var a17: localizedSubtitle = x; var a18: templateImageName = x; var a19: systemImageName = x; var a20: getAllVoiceShortcuts = x; var a21: setShortcutSuggestions = x; var a22: relevantShortcuts = x; var a23: setRelevantShortcuts = x; var a24: updateAppShortcutParameters = x; var a25: appShortcuts = x; var a26: donateShortcut = x; var a27: deleteDonatedShortcuts = x; var a28: type = x; var a29: icon = x; var a30: userInfo = x; var a31: title = x; var a32: subtitle = x; var a33: phrases = x; var a34: shortTitle = x; var a35: uikit = x; var a36: intents = x; var a37: appintents = x; var a38: shortcut = x; var a39: shortcuts = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UIApplicationShortcutItem = x; var a1: UIMutableApplicationShortcutItem = x; var a2: UIApplicationShortcutIcon = x; var a3: UIApplicationShortcutIconType = x; var a4: INShortcut = x; var a5: INVoiceShortcut = x; var a6: INRelevantShortcut = x; var a7: INRelevantShortcutStore = x; var a8: INVoiceShortcutCenter = x; var a9: INUIAddVoiceShortcutButton = x; var a10: INUIAddVoiceShortcutViewController = x; var a11: INUIEditVoiceShortcutViewController = x; var a12: AppShortcut = x; var a13: AppShortcutsProvider = x; var a14: AppShortcutPhrase = x; var a15: shortcutItems = x; var a16: localizedTitle = x; var a17: localizedSubtitle = x; var a18: templateImageName = x; var a19: systemImageName = x; var a20: getAllVoiceShortcuts = x; var a21: setShortcutSuggestions = x; var a22: relevantShortcuts = x; var a23: setRelevantShortcuts = x; var a24: updateAppShortcutParameters = x; var a25: appShortcuts = x; var a26: donateShortcut = x; var a27: deleteDonatedShortcuts = x; var a28: type = x; var a29: icon = x; var a30: userInfo = x; var a31: title = x; var a32: subtitle = x; var a33: phrases = x; var a34: shortTitle = x; var a35: uikit = x; var a36: intents = x; var a37: appintents = x; var a38: shortcut = x; var a39: shortcuts = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "INUIAddVoiceShortcutButtonDelegate", "var", "INUIEditVoiceShortcutViewControllerDelegate", "var", "INRelevantShortcutProvider", "var", "voiceShortcut", "var", "relevantShortcut", "var", "shortcutSuggestions", "var", "deleteDonatedShortcut", "var", "deleteAllDonatedShortcuts", "var", "getAllRelevantShortcuts", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: INUIAddVoiceShortcutButtonDelegate = x; var a1: INUIEditVoiceShortcutViewControllerDelegate = x; var a2: INRelevantShortcutProvider = x; var a3: voiceShortcut = x; var a4: relevantShortcut = x; var a5: shortcutSuggestions = x; var a6: deleteDonatedShortcut = x; var a7: deleteAllDonatedShortcuts = x; var a8: getAllRelevantShortcuts = x; var a9: donate = x; var a10: uikit = x; var a11: intents = x; var a12: shortcut = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: INUIAddVoiceShortcutButtonDelegate = x; var a1: INUIEditVoiceShortcutViewControllerDelegate = x; var a2: INRelevantShortcutProvider = x; var a3: voiceShortcut = x; var a4: relevantShortcut = x; var a5: shortcutSuggestions = x; var a6: deleteDonatedShortcut = x; var a7: deleteAllDonatedShortcuts = x; var a8: getAllRelevantShortcuts = x; var a9: donate = x; var a10: uikit = x; var a11: intents = x; var a12: shortcut = x; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun shortcut354DartScalaGroovyObjc() {
        // v0.1.354 shortcut audit: Dart QuickActions and ShortcutItem, Scala ShortcutManager and LauncherApps, Groovy ShortcutManager and LauncherApps, ObjC UIApplicationShortcutItem and INShortcut dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "QuickActions", "var", "ShortcutItem", "var", "setShortcutItems", "var", "clearShortcutItems", "var", "localizedTitle", "var", "getShortcutType", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: QuickActions = x; var a1: ShortcutItem = x; var a2: setShortcutItems = x; var a3: clearShortcutItems = x; var a4: localizedTitle = x; var a5: getShortcutType = x; var a6: initialize = x; var a7: quickactions = x; var a8: flutter = x; var a9: dart = x; var a10: shortcut = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: QuickActions = x; var a1: ShortcutItem = x; var a2: setShortcutItems = x; var a3: clearShortcutItems = x; var a4: localizedTitle = x; var a5: getShortcutType = x; var a6: initialize = x; var a7: quickactions = x; var a8: flutter = x; var a9: dart = x; var a10: shortcut = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "QuickActions", "var", "ShortcutItem", "var", "var", "var", "var", "true"),
            keywords("var a0: QuickActions = x; var a1: ShortcutItem = x; var a2: quickactions = x; var a3: flutter = x; var a4: shortcut = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: QuickActions = x; var a1: ShortcutItem = x; var a2: quickactions = x; var a3: flutter = x; var a4: shortcut = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "ShortcutManager", "null", "val", "ShortcutInfo", "null", "val", "ShortcutInfoCompat", "null", "val", "ShortcutManagerCompat", "null", "val", "LauncherApps", "null", "val", "LauncherActivityInfo", "null", "val", "LauncherUserInfo", "null", "val", "PinItemRequest", "null", "val", "ShortcutQuery", "null", "val", "ShortcutIconResource", "null", "val", "getManifestShortcuts", "null", "val", "getDynamicShortcuts", "null", "val", "getPinnedShortcuts", "null", "val", "setDynamicShortcuts", "null", "val", "addDynamicShortcuts", "null", "val", "updateShortcuts", "null", "val", "removeDynamicShortcuts", "null", "val", "removeAllDynamicShortcuts", "null", "val", "disableShortcuts", "null", "val", "enableShortcuts", "null", "val", "isRateLimitingActive", "null", "val", "getMaxShortcutCountPerActivity", "null", "val", "getRemainingCallCount", "null", "val", "reportShortcutUsed", "null", "val", "isRequestPinShortcutSupported", "null", "val", "requestPinShortcut", "null", "val", "createShortcutResultIntent", "null", "val", "pushDynamicShortcut", "null", "val", "null", "val", "null", "val", "hasShortcutHostPermission", "null", "val", "getShortcuts", "null", "val", "startShortcut", "null", "val", "getShortcutConfigActivityList", "null", "val", "startShortcutConfigActivity", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "onShortcutsChanged", "null", "val", "setShortLabel", "null", "val", "setLongLabel", "null", "val", "setDisabledMessage", "null", "val", "getShortLabel", "null", "val", "getLongLabel", "null", "val", "getDisabledMessage", "null", "val", "null", "val", "null", "val", "isPinned", "null", "val", "isDeclaredInManifest", "null", "val", "hasKeyFieldsOnly", "null", "val", "getIconResourceId", "null", "val", "getLastChangedTimestamp", "null", "val", "setLocusId", "null", "val", "getLocusId", "null", "val", "ACTION_CREATE_SHORTCUT", "null", "val", "ACTION_INSTALL_SHORTCUT", "null", "val", "ACTION_UNINSTALL_SHORTCUT", "null", "val", "EXTRA_SHORTCUT_INTENT", "null", "val", "EXTRA_SHORTCUT_NAME", "null", "val", "EXTRA_SHORTCUT_ICON", "null", "val", "EXTRA_SHORTCUT_ICON_RESOURCE", "null", "val", "EXTRA_SHORTCUT_ID", "null", "val", "EXTRA_SHORTCUT_DUPLICATE", "null", "val", "EXTRA_PIN_ITEM_REQUEST", "null", "val", "REQUEST_TYPE_SHORTCUT", "null", "val", "FLAG_MATCH_ALL", "null", "val", "FLAG_MATCH_DYNAMIC", "null", "val", "FLAG_MATCH_MANIFEST", "null", "val", "FLAG_MATCH_PINNED", "null", "val", "FLAG_MATCH_ALL_WITH_ALL_PINNED", "null", "val", "FLAG_MATCH_CACHED", "null", "val", "FLAG_MATCH_KEY_FIELDS_ONLY", "null", "val", "SHORTCUT_MATCH_DYNAMIC", "null", "val", "SHORTCUT_MATCH_MANIFEST", "null", "val", "SHORTCUT_MATCH_PINNED", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "isValid", "null", "val", "registerCallback", "null", "val", "unregisterCallback", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: ShortcutManager = null; val a1: ShortcutInfo = null; val a2: ShortcutInfoCompat = null; val a3: ShortcutManagerCompat = null; val a4: LauncherApps = null; val a5: LauncherActivityInfo = null; val a6: LauncherUserInfo = null; val a7: PinItemRequest = null; val a8: ShortcutQuery = null; val a9: ShortcutIconResource = null; val a10: getManifestShortcuts = null; val a11: getDynamicShortcuts = null; val a12: getPinnedShortcuts = null; val a13: setDynamicShortcuts = null; val a14: addDynamicShortcuts = null; val a15: updateShortcuts = null; val a16: removeDynamicShortcuts = null; val a17: removeAllDynamicShortcuts = null; val a18: disableShortcuts = null; val a19: enableShortcuts = null; val a20: isRateLimitingActive = null; val a21: getMaxShortcutCountPerActivity = null; val a22: getRemainingCallCount = null; val a23: reportShortcutUsed = null; val a24: isRequestPinShortcutSupported = null; val a25: requestPinShortcut = null; val a26: createShortcutResultIntent = null; val a27: pushDynamicShortcut = null; val a28: getIconMaxWidth = null; val a29: getIconMaxHeight = null; val a30: hasShortcutHostPermission = null; val a31: getShortcuts = null; val a32: startShortcut = null; val a33: getShortcutConfigActivityList = null; val a34: startShortcutConfigActivity = null; val a35: getActivityList = null; val a36: resolveActivity = null; val a37: startMainActivity = null; val a38: startAppDetailsActivity = null; val a39: onShortcutsChanged = null; val a40: setShortLabel = null; val a41: setLongLabel = null; val a42: setDisabledMessage = null; val a43: getShortLabel = null; val a44: getLongLabel = null; val a45: getDisabledMessage = null; val a46: isDynamic = null; val a47: isManifest = null; val a48: isPinned = null; val a49: isDeclaredInManifest = null; val a50: hasKeyFieldsOnly = null; val a51: getIconResourceId = null; val a52: getLastChangedTimestamp = null; val a53: setLocusId = null; val a54: getLocusId = null; val a55: ACTION_CREATE_SHORTCUT = null; val a56: ACTION_INSTALL_SHORTCUT = null; val a57: ACTION_UNINSTALL_SHORTCUT = null; val a58: EXTRA_SHORTCUT_INTENT = null; val a59: EXTRA_SHORTCUT_NAME = null; val a60: EXTRA_SHORTCUT_ICON = null; val a61: EXTRA_SHORTCUT_ICON_RESOURCE = null; val a62: EXTRA_SHORTCUT_ID = null; val a63: EXTRA_SHORTCUT_DUPLICATE = null; val a64: EXTRA_PIN_ITEM_REQUEST = null; val a65: REQUEST_TYPE_SHORTCUT = null; val a66: FLAG_MATCH_ALL = null; val a67: FLAG_MATCH_DYNAMIC = null; val a68: FLAG_MATCH_MANIFEST = null; val a69: FLAG_MATCH_PINNED = null; val a70: FLAG_MATCH_ALL_WITH_ALL_PINNED = null; val a71: FLAG_MATCH_CACHED = null; val a72: FLAG_MATCH_KEY_FIELDS_ONLY = null; val a73: SHORTCUT_MATCH_DYNAMIC = null; val a74: SHORTCUT_MATCH_MANIFEST = null; val a75: SHORTCUT_MATCH_PINNED = null; val a76: getId = null; val a77: getPackage = null; val a78: getActivity = null; val a79: getIntent = null; val a80: setIntent = null; val a81: setIcon = null; val a82: setRank = null; val a83: getRank = null; val a84: isEnabled = null; val a85: accept = null; val a86: isValid = null; val a87: registerCallback = null; val a88: unregisterCallback = null; val a89: getLabel = null; val a90: getIcon = null; val a91: shortcut = null; val a92: launcher = null; val a93: content = null; val a94: pm = null; val a95: app = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ShortcutManager = null; val a1: ShortcutInfo = null; val a2: ShortcutInfoCompat = null; val a3: ShortcutManagerCompat = null; val a4: LauncherApps = null; val a5: LauncherActivityInfo = null; val a6: LauncherUserInfo = null; val a7: PinItemRequest = null; val a8: ShortcutQuery = null; val a9: ShortcutIconResource = null; val a10: getManifestShortcuts = null; val a11: getDynamicShortcuts = null; val a12: getPinnedShortcuts = null; val a13: setDynamicShortcuts = null; val a14: addDynamicShortcuts = null; val a15: updateShortcuts = null; val a16: removeDynamicShortcuts = null; val a17: removeAllDynamicShortcuts = null; val a18: disableShortcuts = null; val a19: enableShortcuts = null; val a20: isRateLimitingActive = null; val a21: getMaxShortcutCountPerActivity = null; val a22: getRemainingCallCount = null; val a23: reportShortcutUsed = null; val a24: isRequestPinShortcutSupported = null; val a25: requestPinShortcut = null; val a26: createShortcutResultIntent = null; val a27: pushDynamicShortcut = null; val a28: getIconMaxWidth = null; val a29: getIconMaxHeight = null; val a30: hasShortcutHostPermission = null; val a31: getShortcuts = null; val a32: startShortcut = null; val a33: getShortcutConfigActivityList = null; val a34: startShortcutConfigActivity = null; val a35: getActivityList = null; val a36: resolveActivity = null; val a37: startMainActivity = null; val a38: startAppDetailsActivity = null; val a39: onShortcutsChanged = null; val a40: setShortLabel = null; val a41: setLongLabel = null; val a42: setDisabledMessage = null; val a43: getShortLabel = null; val a44: getLongLabel = null; val a45: getDisabledMessage = null; val a46: isDynamic = null; val a47: isManifest = null; val a48: isPinned = null; val a49: isDeclaredInManifest = null; val a50: hasKeyFieldsOnly = null; val a51: getIconResourceId = null; val a52: getLastChangedTimestamp = null; val a53: setLocusId = null; val a54: getLocusId = null; val a55: ACTION_CREATE_SHORTCUT = null; val a56: ACTION_INSTALL_SHORTCUT = null; val a57: ACTION_UNINSTALL_SHORTCUT = null; val a58: EXTRA_SHORTCUT_INTENT = null; val a59: EXTRA_SHORTCUT_NAME = null; val a60: EXTRA_SHORTCUT_ICON = null; val a61: EXTRA_SHORTCUT_ICON_RESOURCE = null; val a62: EXTRA_SHORTCUT_ID = null; val a63: EXTRA_SHORTCUT_DUPLICATE = null; val a64: EXTRA_PIN_ITEM_REQUEST = null; val a65: REQUEST_TYPE_SHORTCUT = null; val a66: FLAG_MATCH_ALL = null; val a67: FLAG_MATCH_DYNAMIC = null; val a68: FLAG_MATCH_MANIFEST = null; val a69: FLAG_MATCH_PINNED = null; val a70: FLAG_MATCH_ALL_WITH_ALL_PINNED = null; val a71: FLAG_MATCH_CACHED = null; val a72: FLAG_MATCH_KEY_FIELDS_ONLY = null; val a73: SHORTCUT_MATCH_DYNAMIC = null; val a74: SHORTCUT_MATCH_MANIFEST = null; val a75: SHORTCUT_MATCH_PINNED = null; val a76: getId = null; val a77: getPackage = null; val a78: getActivity = null; val a79: getIntent = null; val a80: setIntent = null; val a81: setIcon = null; val a82: setRank = null; val a83: getRank = null; val a84: isEnabled = null; val a85: accept = null; val a86: isValid = null; val a87: registerCallback = null; val a88: unregisterCallback = null; val a89: getLabel = null; val a90: getIcon = null; val a91: shortcut = null; val a92: launcher = null; val a93: content = null; val a94: pm = null; val a95: app = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "getShortcutIconResId", "null", "val", "getShortcutIconDrawable", "null", "val", "resetThrottling", "null", "val", "setQueryFlags", "null", "val", "setShortcutIds", "null", "val", "setChangedSince", "null", "val", "getRequestType", "null", "val", "getShortcutInfo", "null", "val", "getComponentName", "null", "val", "null", "val", "getBadgedIcon", "null", "val", "IconCompat", "null", "val", "LocusId", "null", "val", "SHORTCUT_MATCH_ALL", "null", "val", "SHORTCUT_MATCH_ALL_WITH_ALL_PINNED", "null", "val", "SHORTCUT_MATCH_CACHED", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: getShortcutIconResId = null; val a1: getShortcutIconDrawable = null; val a2: resetThrottling = null; val a3: setQueryFlags = null; val a4: setShortcutIds = null; val a5: setChangedSince = null; val a6: getRequestType = null; val a7: getShortcutInfo = null; val a8: getComponentName = null; val a9: getFirstInstallTime = null; val a10: getBadgedIcon = null; val a11: IconCompat = null; val a12: LocusId = null; val a13: SHORTCUT_MATCH_ALL = null; val a14: SHORTCUT_MATCH_ALL_WITH_ALL_PINNED = null; val a15: SHORTCUT_MATCH_CACHED = null; val a16: onPackageAdded = null; val a17: onPackageRemoved = null; val a18: onPackageChanged = null; val a19: setPackage = null; val a20: getProfiles = null; val a21: shortcut = null; val a22: launcher = null; val a23: content = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: getShortcutIconResId = null; val a1: getShortcutIconDrawable = null; val a2: resetThrottling = null; val a3: setQueryFlags = null; val a4: setShortcutIds = null; val a5: setChangedSince = null; val a6: getRequestType = null; val a7: getShortcutInfo = null; val a8: getComponentName = null; val a9: getFirstInstallTime = null; val a10: getBadgedIcon = null; val a11: IconCompat = null; val a12: LocusId = null; val a13: SHORTCUT_MATCH_ALL = null; val a14: SHORTCUT_MATCH_ALL_WITH_ALL_PINNED = null; val a15: SHORTCUT_MATCH_CACHED = null; val a16: onPackageAdded = null; val a17: onPackageRemoved = null; val a18: onPackageChanged = null; val a19: setPackage = null; val a20: getProfiles = null; val a21: shortcut = null; val a22: launcher = null; val a23: content = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("ShortcutManager", "null", "ShortcutInfo", "null", "ShortcutInfoCompat", "null", "ShortcutManagerCompat", "null", "LauncherApps", "null", "LauncherActivityInfo", "null", "LauncherUserInfo", "null", "PinItemRequest", "null", "ShortcutQuery", "null", "ShortcutIconResource", "null", "getManifestShortcuts", "null", "getDynamicShortcuts", "null", "getPinnedShortcuts", "null", "setDynamicShortcuts", "null", "addDynamicShortcuts", "null", "updateShortcuts", "null", "removeDynamicShortcuts", "null", "removeAllDynamicShortcuts", "null", "disableShortcuts", "null", "enableShortcuts", "null", "isRateLimitingActive", "null", "getMaxShortcutCountPerActivity", "null", "getRemainingCallCount", "null", "reportShortcutUsed", "null", "isRequestPinShortcutSupported", "null", "requestPinShortcut", "null", "createShortcutResultIntent", "null", "pushDynamicShortcut", "null", "null", "null", "hasShortcutHostPermission", "null", "getShortcuts", "null", "startShortcut", "null", "getShortcutConfigActivityList", "null", "startShortcutConfigActivity", "null", "null", "null", "null", "null", "onShortcutsChanged", "null", "setShortLabel", "null", "setLongLabel", "null", "setDisabledMessage", "null", "getShortLabel", "null", "getLongLabel", "null", "getDisabledMessage", "null", "null", "null", "isPinned", "null", "isDeclaredInManifest", "null", "hasKeyFieldsOnly", "null", "getIconResourceId", "null", "getLastChangedTimestamp", "null", "setLocusId", "null", "getLocusId", "null", "ACTION_CREATE_SHORTCUT", "null", "ACTION_INSTALL_SHORTCUT", "null", "ACTION_UNINSTALL_SHORTCUT", "null", "EXTRA_SHORTCUT_INTENT", "null", "EXTRA_SHORTCUT_NAME", "null", "EXTRA_SHORTCUT_ICON", "null", "EXTRA_SHORTCUT_ICON_RESOURCE", "null", "EXTRA_SHORTCUT_ID", "null", "EXTRA_SHORTCUT_DUPLICATE", "null", "EXTRA_PIN_ITEM_REQUEST", "null", "REQUEST_TYPE_SHORTCUT", "null", "FLAG_MATCH_ALL", "null", "FLAG_MATCH_DYNAMIC", "null", "FLAG_MATCH_MANIFEST", "null", "FLAG_MATCH_PINNED", "null", "FLAG_MATCH_ALL_WITH_ALL_PINNED", "null", "FLAG_MATCH_CACHED", "null", "FLAG_MATCH_KEY_FIELDS_ONLY", "null", "SHORTCUT_MATCH_DYNAMIC", "null", "SHORTCUT_MATCH_MANIFEST", "null", "SHORTCUT_MATCH_PINNED", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "isValid", "null", "registerCallback", "null", "unregisterCallback", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("ShortcutManager a0 = null; ShortcutInfo a1 = null; ShortcutInfoCompat a2 = null; ShortcutManagerCompat a3 = null; LauncherApps a4 = null; LauncherActivityInfo a5 = null; LauncherUserInfo a6 = null; PinItemRequest a7 = null; ShortcutQuery a8 = null; ShortcutIconResource a9 = null; getManifestShortcuts a10 = null; getDynamicShortcuts a11 = null; getPinnedShortcuts a12 = null; setDynamicShortcuts a13 = null; addDynamicShortcuts a14 = null; updateShortcuts a15 = null; removeDynamicShortcuts a16 = null; removeAllDynamicShortcuts a17 = null; disableShortcuts a18 = null; enableShortcuts a19 = null; isRateLimitingActive a20 = null; getMaxShortcutCountPerActivity a21 = null; getRemainingCallCount a22 = null; reportShortcutUsed a23 = null; isRequestPinShortcutSupported a24 = null; requestPinShortcut a25 = null; createShortcutResultIntent a26 = null; pushDynamicShortcut a27 = null; getIconMaxWidth a28 = null; getIconMaxHeight a29 = null; hasShortcutHostPermission a30 = null; getShortcuts a31 = null; startShortcut a32 = null; getShortcutConfigActivityList a33 = null; startShortcutConfigActivity a34 = null; getActivityList a35 = null; resolveActivity a36 = null; startMainActivity a37 = null; startAppDetailsActivity a38 = null; onShortcutsChanged a39 = null; setShortLabel a40 = null; setLongLabel a41 = null; setDisabledMessage a42 = null; getShortLabel a43 = null; getLongLabel a44 = null; getDisabledMessage a45 = null; isDynamic a46 = null; isManifest a47 = null; isPinned a48 = null; isDeclaredInManifest a49 = null; hasKeyFieldsOnly a50 = null; getIconResourceId a51 = null; getLastChangedTimestamp a52 = null; setLocusId a53 = null; getLocusId a54 = null; ACTION_CREATE_SHORTCUT a55 = null; ACTION_INSTALL_SHORTCUT a56 = null; ACTION_UNINSTALL_SHORTCUT a57 = null; EXTRA_SHORTCUT_INTENT a58 = null; EXTRA_SHORTCUT_NAME a59 = null; EXTRA_SHORTCUT_ICON a60 = null; EXTRA_SHORTCUT_ICON_RESOURCE a61 = null; EXTRA_SHORTCUT_ID a62 = null; EXTRA_SHORTCUT_DUPLICATE a63 = null; EXTRA_PIN_ITEM_REQUEST a64 = null; REQUEST_TYPE_SHORTCUT a65 = null; FLAG_MATCH_ALL a66 = null; FLAG_MATCH_DYNAMIC a67 = null; FLAG_MATCH_MANIFEST a68 = null; FLAG_MATCH_PINNED a69 = null; FLAG_MATCH_ALL_WITH_ALL_PINNED a70 = null; FLAG_MATCH_CACHED a71 = null; FLAG_MATCH_KEY_FIELDS_ONLY a72 = null; SHORTCUT_MATCH_DYNAMIC a73 = null; SHORTCUT_MATCH_MANIFEST a74 = null; SHORTCUT_MATCH_PINNED a75 = null; getId a76 = null; getPackage a77 = null; getActivity a78 = null; getIntent a79 = null; setIntent a80 = null; setIcon a81 = null; setRank a82 = null; getRank a83 = null; isEnabled a84 = null; accept a85 = null; isValid a86 = null; registerCallback a87 = null; unregisterCallback a88 = null; getLabel a89 = null; getIcon a90 = null; shortcut a91 = null; launcher a92 = null; content a93 = null; pm a94 = null; app a95 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("ShortcutManager a0 = null; ShortcutInfo a1 = null; ShortcutInfoCompat a2 = null; ShortcutManagerCompat a3 = null; LauncherApps a4 = null; LauncherActivityInfo a5 = null; LauncherUserInfo a6 = null; PinItemRequest a7 = null; ShortcutQuery a8 = null; ShortcutIconResource a9 = null; getManifestShortcuts a10 = null; getDynamicShortcuts a11 = null; getPinnedShortcuts a12 = null; setDynamicShortcuts a13 = null; addDynamicShortcuts a14 = null; updateShortcuts a15 = null; removeDynamicShortcuts a16 = null; removeAllDynamicShortcuts a17 = null; disableShortcuts a18 = null; enableShortcuts a19 = null; isRateLimitingActive a20 = null; getMaxShortcutCountPerActivity a21 = null; getRemainingCallCount a22 = null; reportShortcutUsed a23 = null; isRequestPinShortcutSupported a24 = null; requestPinShortcut a25 = null; createShortcutResultIntent a26 = null; pushDynamicShortcut a27 = null; getIconMaxWidth a28 = null; getIconMaxHeight a29 = null; hasShortcutHostPermission a30 = null; getShortcuts a31 = null; startShortcut a32 = null; getShortcutConfigActivityList a33 = null; startShortcutConfigActivity a34 = null; getActivityList a35 = null; resolveActivity a36 = null; startMainActivity a37 = null; startAppDetailsActivity a38 = null; onShortcutsChanged a39 = null; setShortLabel a40 = null; setLongLabel a41 = null; setDisabledMessage a42 = null; getShortLabel a43 = null; getLongLabel a44 = null; getDisabledMessage a45 = null; isDynamic a46 = null; isManifest a47 = null; isPinned a48 = null; isDeclaredInManifest a49 = null; hasKeyFieldsOnly a50 = null; getIconResourceId a51 = null; getLastChangedTimestamp a52 = null; setLocusId a53 = null; getLocusId a54 = null; ACTION_CREATE_SHORTCUT a55 = null; ACTION_INSTALL_SHORTCUT a56 = null; ACTION_UNINSTALL_SHORTCUT a57 = null; EXTRA_SHORTCUT_INTENT a58 = null; EXTRA_SHORTCUT_NAME a59 = null; EXTRA_SHORTCUT_ICON a60 = null; EXTRA_SHORTCUT_ICON_RESOURCE a61 = null; EXTRA_SHORTCUT_ID a62 = null; EXTRA_SHORTCUT_DUPLICATE a63 = null; EXTRA_PIN_ITEM_REQUEST a64 = null; REQUEST_TYPE_SHORTCUT a65 = null; FLAG_MATCH_ALL a66 = null; FLAG_MATCH_DYNAMIC a67 = null; FLAG_MATCH_MANIFEST a68 = null; FLAG_MATCH_PINNED a69 = null; FLAG_MATCH_ALL_WITH_ALL_PINNED a70 = null; FLAG_MATCH_CACHED a71 = null; FLAG_MATCH_KEY_FIELDS_ONLY a72 = null; SHORTCUT_MATCH_DYNAMIC a73 = null; SHORTCUT_MATCH_MANIFEST a74 = null; SHORTCUT_MATCH_PINNED a75 = null; getId a76 = null; getPackage a77 = null; getActivity a78 = null; getIntent a79 = null; setIntent a80 = null; setIcon a81 = null; setRank a82 = null; getRank a83 = null; isEnabled a84 = null; accept a85 = null; isValid a86 = null; registerCallback a87 = null; unregisterCallback a88 = null; getLabel a89 = null; getIcon a90 = null; shortcut a91 = null; launcher a92 = null; content a93 = null; pm a94 = null; app a95 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("getShortcutIconResId", "null", "getShortcutIconDrawable", "null", "resetThrottling", "null", "setQueryFlags", "null", "setShortcutIds", "null", "setChangedSince", "null", "getRequestType", "null", "getShortcutInfo", "null", "getComponentName", "null", "null", "getBadgedIcon", "null", "IconCompat", "null", "LocusId", "null", "SHORTCUT_MATCH_ALL", "null", "SHORTCUT_MATCH_ALL_WITH_ALL_PINNED", "null", "SHORTCUT_MATCH_CACHED", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("getShortcutIconResId a0 = null; getShortcutIconDrawable a1 = null; resetThrottling a2 = null; setQueryFlags a3 = null; setShortcutIds a4 = null; setChangedSince a5 = null; getRequestType a6 = null; getShortcutInfo a7 = null; getComponentName a8 = null; getFirstInstallTime a9 = null; getBadgedIcon a10 = null; IconCompat a11 = null; LocusId a12 = null; SHORTCUT_MATCH_ALL a13 = null; SHORTCUT_MATCH_ALL_WITH_ALL_PINNED a14 = null; SHORTCUT_MATCH_CACHED a15 = null; onPackageAdded a16 = null; onPackageRemoved a17 = null; onPackageChanged a18 = null; setPackage a19 = null; getProfiles a20 = null; shortcut a21 = null; launcher a22 = null; content a23 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("getShortcutIconResId a0 = null; getShortcutIconDrawable a1 = null; resetThrottling a2 = null; setQueryFlags a3 = null; setShortcutIds a4 = null; setChangedSince a5 = null; getRequestType a6 = null; getShortcutInfo a7 = null; getComponentName a8 = null; getFirstInstallTime a9 = null; getBadgedIcon a10 = null; IconCompat a11 = null; LocusId a12 = null; SHORTCUT_MATCH_ALL a13 = null; SHORTCUT_MATCH_ALL_WITH_ALL_PINNED a14 = null; SHORTCUT_MATCH_CACHED a15 = null; onPackageAdded a16 = null; onPackageRemoved a17 = null; onPackageChanged a18 = null; setPackage a19 = null; getProfiles a20 = null; shortcut a21 = null; launcher a22 = null; content a23 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("UIApplicationShortcutItem", "nil", "UIMutableApplicationShortcutItem", "nil", "UIApplicationShortcutIcon", "nil", "UIApplicationShortcutIconType", "nil", "INShortcut", "nil", "INVoiceShortcut", "nil", "INRelevantShortcut", "nil", "INRelevantShortcutStore", "nil", "INVoiceShortcutCenter", "nil", "INUIAddVoiceShortcutButton", "nil", "INUIAddVoiceShortcutViewController", "nil", "INUIEditVoiceShortcutViewController", "nil", "shortcutItems", "nil", "localizedTitle", "nil", "localizedSubtitle", "nil", "templateImageName", "nil", "systemImageName", "nil", "performActionForShortcutItem", "nil", "getAllVoiceShortcutsWithCompletion", "nil", "setShortcutSuggestions", "nil", "relevantShortcuts", "nil", "donateShortcutWithCompletion", "nil", "UIApplicationShortcutIconTypeCompose", "nil", "UIApplicationShortcutIconTypePlay", "nil", "UIApplicationShortcutIconTypeSearch", "nil", "UIApplicationShortcutIconTypeShare", "nil", "UIApplicationShortcutIconTypeHome", "nil", "UIApplicationShortcutIconTypeFavorite", "nil", "UIApplicationShortcutIconTypeMail", "nil", "UIApplicationShortcutIconTypeMessage", "nil", "UIApplicationShortcutIconTypeDate", "nil", "UIApplicationShortcutIconTypeTime", "nil", "UIApplicationShortcutIconTypeAlarm", "nil", "UIApplicationShortcutIconTypeBookmark", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UIApplicationShortcutItem *a0 = nil; UIMutableApplicationShortcutItem *a1 = nil; UIApplicationShortcutIcon *a2 = nil; UIApplicationShortcutIconType *a3 = nil; INShortcut *a4 = nil; INVoiceShortcut *a5 = nil; INRelevantShortcut *a6 = nil; INRelevantShortcutStore *a7 = nil; INVoiceShortcutCenter *a8 = nil; INUIAddVoiceShortcutButton *a9 = nil; INUIAddVoiceShortcutViewController *a10 = nil; INUIEditVoiceShortcutViewController *a11 = nil; shortcutItems *a12 = nil; localizedTitle *a13 = nil; localizedSubtitle *a14 = nil; templateImageName *a15 = nil; systemImageName *a16 = nil; performActionForShortcutItem *a17 = nil; getAllVoiceShortcutsWithCompletion *a18 = nil; setShortcutSuggestions *a19 = nil; relevantShortcuts *a20 = nil; donateShortcutWithCompletion *a21 = nil; UIApplicationShortcutIconTypeCompose *a22 = nil; UIApplicationShortcutIconTypePlay *a23 = nil; UIApplicationShortcutIconTypeSearch *a24 = nil; UIApplicationShortcutIconTypeShare *a25 = nil; UIApplicationShortcutIconTypeHome *a26 = nil; UIApplicationShortcutIconTypeFavorite *a27 = nil; UIApplicationShortcutIconTypeMail *a28 = nil; UIApplicationShortcutIconTypeMessage *a29 = nil; UIApplicationShortcutIconTypeDate *a30 = nil; UIApplicationShortcutIconTypeTime *a31 = nil; UIApplicationShortcutIconTypeAlarm *a32 = nil; UIApplicationShortcutIconTypeBookmark *a33 = nil; type *a34 = nil; icon *a35 = nil; userInfo *a36 = nil; uikit *a37 = nil; intents *a38 = nil; shortcut *a39 = nil; shortcuts *a40 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UIApplicationShortcutItem *a0 = nil; UIMutableApplicationShortcutItem *a1 = nil; UIApplicationShortcutIcon *a2 = nil; UIApplicationShortcutIconType *a3 = nil; INShortcut *a4 = nil; INVoiceShortcut *a5 = nil; INRelevantShortcut *a6 = nil; INRelevantShortcutStore *a7 = nil; INVoiceShortcutCenter *a8 = nil; INUIAddVoiceShortcutButton *a9 = nil; INUIAddVoiceShortcutViewController *a10 = nil; INUIEditVoiceShortcutViewController *a11 = nil; shortcutItems *a12 = nil; localizedTitle *a13 = nil; localizedSubtitle *a14 = nil; templateImageName *a15 = nil; systemImageName *a16 = nil; performActionForShortcutItem *a17 = nil; getAllVoiceShortcutsWithCompletion *a18 = nil; setShortcutSuggestions *a19 = nil; relevantShortcuts *a20 = nil; donateShortcutWithCompletion *a21 = nil; UIApplicationShortcutIconTypeCompose *a22 = nil; UIApplicationShortcutIconTypePlay *a23 = nil; UIApplicationShortcutIconTypeSearch *a24 = nil; UIApplicationShortcutIconTypeShare *a25 = nil; UIApplicationShortcutIconTypeHome *a26 = nil; UIApplicationShortcutIconTypeFavorite *a27 = nil; UIApplicationShortcutIconTypeMail *a28 = nil; UIApplicationShortcutIconTypeMessage *a29 = nil; UIApplicationShortcutIconTypeDate *a30 = nil; UIApplicationShortcutIconTypeTime *a31 = nil; UIApplicationShortcutIconTypeAlarm *a32 = nil; UIApplicationShortcutIconTypeBookmark *a33 = nil; type *a34 = nil; icon *a35 = nil; userInfo *a36 = nil; uikit *a37 = nil; intents *a38 = nil; shortcut *a39 = nil; shortcuts *a40 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("UIApplicationShortcutIconTypeAdd", "nil", "UIApplicationShortcutIconTypeLocation", "nil", "UIApplicationShortcutIconTypeProhibit", "nil", "UIApplicationShortcutIconTypeContact", "nil", "UIApplicationShortcutIconTypeMarkLocation", "nil", "UIApplicationShortcutIconTypeLove", "nil", "UIApplicationShortcutIconTypeCloud", "nil", "UIApplicationShortcutIconTypeInvitation", "nil", "UIApplicationShortcutIconTypeConfirmation", "nil", "UIApplicationShortcutIconTypeCapturePhoto", "nil", "UIApplicationShortcutIconTypeCaptureVideo", "nil", "UIApplicationShortcutIconTypeTask", "nil", "UIApplicationShortcutIconTypeTaskCompleted", "nil", "UIApplicationShortcutIconTypeShuffle", "nil", "UIApplicationShortcutIconTypeAudio", "nil", "UIApplicationShortcutIconTypeUpdate", "nil", "UIApplicationShortcutIconTypePause", "nil", "INUIAddVoiceShortcutButtonDelegate", "nil", "INUIEditVoiceShortcutViewControllerDelegate", "nil", "voiceShortcut", "nil", "relevantShortcut", "nil", "shortcutSuggestions", "nil", "deleteDonatedShortcutWithCompletion", "nil", "deleteAllDonatedShortcutsWithCompletion", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("UIApplicationShortcutIconTypeAdd *a0 = nil; UIApplicationShortcutIconTypeLocation *a1 = nil; UIApplicationShortcutIconTypeProhibit *a2 = nil; UIApplicationShortcutIconTypeContact *a3 = nil; UIApplicationShortcutIconTypeMarkLocation *a4 = nil; UIApplicationShortcutIconTypeLove *a5 = nil; UIApplicationShortcutIconTypeCloud *a6 = nil; UIApplicationShortcutIconTypeInvitation *a7 = nil; UIApplicationShortcutIconTypeConfirmation *a8 = nil; UIApplicationShortcutIconTypeCapturePhoto *a9 = nil; UIApplicationShortcutIconTypeCaptureVideo *a10 = nil; UIApplicationShortcutIconTypeTask *a11 = nil; UIApplicationShortcutIconTypeTaskCompleted *a12 = nil; UIApplicationShortcutIconTypeShuffle *a13 = nil; UIApplicationShortcutIconTypeAudio *a14 = nil; UIApplicationShortcutIconTypeUpdate *a15 = nil; UIApplicationShortcutIconTypePause *a16 = nil; INUIAddVoiceShortcutButtonDelegate *a17 = nil; INUIEditVoiceShortcutViewControllerDelegate *a18 = nil; voiceShortcut *a19 = nil; relevantShortcut *a20 = nil; shortcutSuggestions *a21 = nil; deleteDonatedShortcutWithCompletion *a22 = nil; deleteAllDonatedShortcutsWithCompletion *a23 = nil; uikit *a24 = nil; shortcut *a25 = nil; intents *a26 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UIApplicationShortcutIconTypeAdd *a0 = nil; UIApplicationShortcutIconTypeLocation *a1 = nil; UIApplicationShortcutIconTypeProhibit *a2 = nil; UIApplicationShortcutIconTypeContact *a3 = nil; UIApplicationShortcutIconTypeMarkLocation *a4 = nil; UIApplicationShortcutIconTypeLove *a5 = nil; UIApplicationShortcutIconTypeCloud *a6 = nil; UIApplicationShortcutIconTypeInvitation *a7 = nil; UIApplicationShortcutIconTypeConfirmation *a8 = nil; UIApplicationShortcutIconTypeCapturePhoto *a9 = nil; UIApplicationShortcutIconTypeCaptureVideo *a10 = nil; UIApplicationShortcutIconTypeTask *a11 = nil; UIApplicationShortcutIconTypeTaskCompleted *a12 = nil; UIApplicationShortcutIconTypeShuffle *a13 = nil; UIApplicationShortcutIconTypeAudio *a14 = nil; UIApplicationShortcutIconTypeUpdate *a15 = nil; UIApplicationShortcutIconTypePause *a16 = nil; INUIAddVoiceShortcutButtonDelegate *a17 = nil; INUIEditVoiceShortcutViewControllerDelegate *a18 = nil; voiceShortcut *a19 = nil; relevantShortcut *a20 = nil; shortcutSuggestions *a21 = nil; deleteDonatedShortcutWithCompletion *a22 = nil; deleteAllDonatedShortcutsWithCompletion *a23 = nil; uikit *a24 = nil; shortcut *a25 = nil; intents *a26 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun shortcut354JsCsHtmlPythonConfirm() {
        // v0.1.354 shortcut audit: JS LaunchQueue and C# JumpList stay plain; HTML data-shortcut and lang dye as before, Python ShortcutManager stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "navigator", "const", "const", "const", "const", "true"),
            keywords("const a0 = LaunchQueue; const a1 = LaunchParams; const a2 = launchQueue; const a3 = setConsumer; const a4 = BeforeInstallPromptEvent; const a5 = beforeinstallprompt; const a6 = getInstalledRelatedApps; const a7 = appinstalled; const a8 = KeyboardShortcut; const a9 = navigator; const a10 = shortcut; const a11 = shortcuts; const a12 = launch; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = LaunchQueue; const a1 = LaunchParams; const a2 = launchQueue; const a3 = setConsumer; const a4 = BeforeInstallPromptEvent; const a5 = beforeinstallprompt; const a6 = getInstalledRelatedApps; const a7 = appinstalled; const a8 = KeyboardShortcut; const a9 = navigator; const a10 = shortcut; const a11 = shortcuts; const a12 = launch; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = LaunchQueue; const a1 = launchQueue; const a2 = navigator; const a3 = shortcut; const a4 = launch; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = LaunchQueue; const a1 = launchQueue; const a2 = navigator; const a3 = shortcut; const a4 = launch; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "navigator", "let", "let", "let", "const", "boolean", "true"),
            keywords("let a0: LaunchQueue = x; let a1: LaunchParams = x; let a2: launchQueue = x; let a3: setConsumer = x; let a4: BeforeInstallPromptEvent = x; let a5: beforeinstallprompt = x; let a6: getInstalledRelatedApps = x; let a7: appinstalled = x; let a8: KeyboardShortcut = x; let a9: navigator = x; let a10: shortcut = x; let a11: shortcuts = x; let a12: launch = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: LaunchQueue = x; let a1: LaunchParams = x; let a2: launchQueue = x; let a3: setConsumer = x; let a4: BeforeInstallPromptEvent = x; let a5: beforeinstallprompt = x; let a6: getInstalledRelatedApps = x; let a7: appinstalled = x; let a8: KeyboardShortcut = x; let a9: navigator = x; let a10: shortcut = x; let a11: shortcuts = x; let a12: launch = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: LaunchQueue = x; let a1: launchQueue = x; let a2: navigator = x; let a3: shortcut = x; let a4: launch = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: LaunchQueue = x; let a1: launchQueue = x; let a2: navigator = x; let a3: shortcut = x; let a4: launch = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("JumpList a0 = null; JumpListItem a1 = null; JumpTask a2 = null; JumpPath a3 = null; JumpItem a4 = null; SecondaryTile a5 = null; ShellLink a6 = null; IWshShortcut a7 = null; windows a8 = null; ui a9 = null; startscreen a10 = null; shortcut a11 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("JumpList a0 = null; JumpListItem a1 = null; JumpTask a2 = null; JumpPath a3 = null; JumpItem a4 = null; SecondaryTile a5 = null; ShellLink a6 = null; IWshShortcut a7 = null; windows a8 = null; ui a9 = null; startscreen a10 = null; shortcut a11 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "bool", "true"),
            keywords("JumpListItem a0 = null; SecondaryTile a1 = null; windows a2 = null; shortcut a3 = null; startscreen a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("JumpListItem a0 = null; SecondaryTile a1 = null; windows a2 = null; shortcut a3 = null; startscreen a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-shortcut", "lang", "</div", "<script", "</script"),
            keywords("<div data-shortcut=\"app\" lang=\"en\"></div><script>const a = shortcut;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-shortcut=\"app\" lang=\"en\"></div><script>const a = shortcut;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-shortcut", "lang", "</div"),
            keywords("<div data-shortcut=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-shortcut=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = ShortcutManager\nb = UIApplicationShortcutItem\nc = QuickActions\nd = ShortcutItem\ne = shortcutManager\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ShortcutManager\nb = UIApplicationShortcutItem\nc = QuickActions\nd = ShortcutItem\ne = shortcutManager\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = ShortcutManager\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ShortcutManager\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: ShortcutManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: ShortcutManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 354\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 354\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 354\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 354\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = ShortcutManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ShortcutManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 354; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 354; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 354\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 354\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 354\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 354\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 354; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 354; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 354; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 354; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("ShortcutManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("ShortcutManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("ShortcutManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("ShortcutManager true", SyntaxLanguage.PLAIN)
        )
    }
}
