package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageRoleTest: role-management audit tests
 * in v0.1.381 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class). */
class SyntaxLanguageRoleTest {

    @Test
    fun role381KotlinJavaScala() {
        // v0.1.381 role audit: Kotlin ROLE_BROWSER and isRoleHeld, Java ROLE_HOME and createRequestRoleIntent, Scala ROLE_BROWSER, RoleManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "RoleManager", "val", "RoleManagerCompat", "val", "OnRoleHoldersChangedListener", "val", "IRoleManager", "val", "IOnRoleHoldersChangedListener", "val", "RoleControllerService", "val", "RoleControllerManager", "val", "IRoleController", "val", "ROLE_ASSISTANT", "val", "ROLE_BROWSER", "val", "ROLE_CALL_REDIRECTION", "val", "ROLE_CALL_SCREENING", "val", "ROLE_DIALER", "val", "ROLE_EMERGENCY", "val", "ROLE_HOME", "val", "ROLE_SMS", "val", "ROLE_WALLET", "val", "ROLE_NOTES", "val", "isRoleAvailable", "val", "isRoleHeld", "val", "createRequestRoleIntent", "val", "getRoleHolders", "val", "addOnRoleHoldersChangedListener", "val", "removeOnRoleHoldersChangedListener", "val", "onRoleHoldersChanged", "val", "EXTRA_ROLE_NAME", "val", "ROLE_SERVICE", "val", "MANAGE_ROLE_HOLDERS", "val", "OBSERVE_ROLE_HOLDERS", "val", "val", "val", "val", "val", "Role", "val", "val", "val", "true"),
            keywords("val a0: RoleManager = x; val a1: RoleManagerCompat = x; val a2: OnRoleHoldersChangedListener = x; val a3: IRoleManager = x; val a4: IOnRoleHoldersChangedListener = x; val a5: RoleControllerService = x; val a6: RoleControllerManager = x; val a7: IRoleController = x; val a8: ROLE_ASSISTANT = x; val a9: ROLE_BROWSER = x; val a10: ROLE_CALL_REDIRECTION = x; val a11: ROLE_CALL_SCREENING = x; val a12: ROLE_DIALER = x; val a13: ROLE_EMERGENCY = x; val a14: ROLE_HOME = x; val a15: ROLE_SMS = x; val a16: ROLE_WALLET = x; val a17: ROLE_NOTES = x; val a18: isRoleAvailable = x; val a19: isRoleHeld = x; val a20: createRequestRoleIntent = x; val a21: getRoleHolders = x; val a22: addOnRoleHoldersChangedListener = x; val a23: removeOnRoleHoldersChangedListener = x; val a24: onRoleHoldersChanged = x; val a25: EXTRA_ROLE_NAME = x; val a26: ROLE_SERVICE = x; val a27: MANAGE_ROLE_HOLDERS = x; val a28: OBSERVE_ROLE_HOLDERS = x; val a29: role = x; val a30: holder = x; val a31: roles = x; val a32: manager = x; val a33: Role = x; val a34: android = x; val a35: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: RoleManager = x; val a1: RoleManagerCompat = x; val a2: OnRoleHoldersChangedListener = x; val a3: IRoleManager = x; val a4: IOnRoleHoldersChangedListener = x; val a5: RoleControllerService = x; val a6: RoleControllerManager = x; val a7: IRoleController = x; val a8: ROLE_ASSISTANT = x; val a9: ROLE_BROWSER = x; val a10: ROLE_CALL_REDIRECTION = x; val a11: ROLE_CALL_SCREENING = x; val a12: ROLE_DIALER = x; val a13: ROLE_EMERGENCY = x; val a14: ROLE_HOME = x; val a15: ROLE_SMS = x; val a16: ROLE_WALLET = x; val a17: ROLE_NOTES = x; val a18: isRoleAvailable = x; val a19: isRoleHeld = x; val a20: createRequestRoleIntent = x; val a21: getRoleHolders = x; val a22: addOnRoleHoldersChangedListener = x; val a23: removeOnRoleHoldersChangedListener = x; val a24: onRoleHoldersChanged = x; val a25: EXTRA_ROLE_NAME = x; val a26: ROLE_SERVICE = x; val a27: MANAGE_ROLE_HOLDERS = x; val a28: OBSERVE_ROLE_HOLDERS = x; val a29: role = x; val a30: holder = x; val a31: roles = x; val a32: manager = x; val a33: Role = x; val a34: android = x; val a35: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "RoleManager", "val", "ROLE_BROWSER", "val", "val", "val", "ROLE_CONTENT_SAFETY", "val", "val", "val", "getRoleHoldersAsUser", "val", "addRoleHolderAsUser", "val", "removeRoleHolderAsUser", "val", "clearRoleHoldersAsUser", "val", "addOnRoleHoldersChangedListenerAsUser", "val", "removeOnRoleHoldersChangedListenerAsUser", "val", "MANAGE_ROLES_FROM_CONTROLLER", "val", "BIND_ROLE_CONTROLLER_SERVICE", "val", "MANAGE_HOLDERS_FLAG_DONT_KILL_APP", "val", "ManageHoldersFlags", "val", "isApplicationVisibleForRole", "val", "isRoleVisible", "val", "grantDefaultRoles", "val", "onAddRoleHolder", "val", "onRemoveRoleHolder", "val", "onClearRoleHolders", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: RoleManager = x; val a1: ROLE_BROWSER = x; val a2: ROLE_SYSTEM_WELLBEING = x; val a3: ROLE_SYSTEM_SUPERVISION = x; val a4: ROLE_CONTENT_SAFETY = x; val a5: ROLE_SEARCH_ENGINE = x; val a6: ROLE_REGISTERED_APP_STORE = x; val a7: getRoleHoldersAsUser = x; val a8: addRoleHolderAsUser = x; val a9: removeRoleHolderAsUser = x; val a10: clearRoleHoldersAsUser = x; val a11: addOnRoleHoldersChangedListenerAsUser = x; val a12: removeOnRoleHoldersChangedListenerAsUser = x; val a13: MANAGE_ROLES_FROM_CONTROLLER = x; val a14: BIND_ROLE_CONTROLLER_SERVICE = x; val a15: MANAGE_HOLDERS_FLAG_DONT_KILL_APP = x; val a16: ManageHoldersFlags = x; val a17: isApplicationVisibleForRole = x; val a18: isRoleVisible = x; val a19: grantDefaultRoles = x; val a20: onAddRoleHolder = x; val a21: onRemoveRoleHolder = x; val a22: onClearRoleHolders = x; val a23: RoleService = x; val a24: RoleParser = x; val a25: Roles = x; val a26: DefaultRoles = x; val a27: ACTION_MANAGE_DEFAULT_APPS = x; val a28: getDefaultBrowserPackage = x; val a29: role = x; val a30: holder = x; val a31: android = x; val a32: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: RoleManager = x; val a1: ROLE_BROWSER = x; val a2: ROLE_SYSTEM_WELLBEING = x; val a3: ROLE_SYSTEM_SUPERVISION = x; val a4: ROLE_CONTENT_SAFETY = x; val a5: ROLE_SEARCH_ENGINE = x; val a6: ROLE_REGISTERED_APP_STORE = x; val a7: getRoleHoldersAsUser = x; val a8: addRoleHolderAsUser = x; val a9: removeRoleHolderAsUser = x; val a10: clearRoleHoldersAsUser = x; val a11: addOnRoleHoldersChangedListenerAsUser = x; val a12: removeOnRoleHoldersChangedListenerAsUser = x; val a13: MANAGE_ROLES_FROM_CONTROLLER = x; val a14: BIND_ROLE_CONTROLLER_SERVICE = x; val a15: MANAGE_HOLDERS_FLAG_DONT_KILL_APP = x; val a16: ManageHoldersFlags = x; val a17: isApplicationVisibleForRole = x; val a18: isRoleVisible = x; val a19: grantDefaultRoles = x; val a20: onAddRoleHolder = x; val a21: onRemoveRoleHolder = x; val a22: onClearRoleHolders = x; val a23: RoleService = x; val a24: RoleParser = x; val a25: Roles = x; val a26: DefaultRoles = x; val a27: ACTION_MANAGE_DEFAULT_APPS = x; val a28: getDefaultBrowserPackage = x; val a29: role = x; val a30: holder = x; val a31: android = x; val a32: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("RoleManager", "null", "RoleManagerCompat", "null", "OnRoleHoldersChangedListener", "null", "IRoleManager", "null", "IOnRoleHoldersChangedListener", "null", "RoleControllerService", "null", "RoleControllerManager", "null", "IRoleController", "null", "ROLE_ASSISTANT", "null", "ROLE_BROWSER", "null", "ROLE_CALL_REDIRECTION", "null", "ROLE_CALL_SCREENING", "null", "ROLE_DIALER", "null", "ROLE_EMERGENCY", "null", "ROLE_HOME", "null", "ROLE_SMS", "null", "ROLE_WALLET", "null", "ROLE_NOTES", "null", "isRoleAvailable", "null", "isRoleHeld", "null", "createRequestRoleIntent", "null", "getRoleHolders", "null", "addOnRoleHoldersChangedListener", "null", "removeOnRoleHoldersChangedListener", "null", "onRoleHoldersChanged", "null", "EXTRA_ROLE_NAME", "null", "ROLE_SERVICE", "null", "MANAGE_ROLE_HOLDERS", "null", "OBSERVE_ROLE_HOLDERS", "null", "null", "null", "null", "null", "Role", "null", "null", "null", "boolean", "true"),
            keywords("RoleManager a0 = null; RoleManagerCompat a1 = null; OnRoleHoldersChangedListener a2 = null; IRoleManager a3 = null; IOnRoleHoldersChangedListener a4 = null; RoleControllerService a5 = null; RoleControllerManager a6 = null; IRoleController a7 = null; ROLE_ASSISTANT a8 = null; ROLE_BROWSER a9 = null; ROLE_CALL_REDIRECTION a10 = null; ROLE_CALL_SCREENING a11 = null; ROLE_DIALER a12 = null; ROLE_EMERGENCY a13 = null; ROLE_HOME a14 = null; ROLE_SMS a15 = null; ROLE_WALLET a16 = null; ROLE_NOTES a17 = null; isRoleAvailable a18 = null; isRoleHeld a19 = null; createRequestRoleIntent a20 = null; getRoleHolders a21 = null; addOnRoleHoldersChangedListener a22 = null; removeOnRoleHoldersChangedListener a23 = null; onRoleHoldersChanged a24 = null; EXTRA_ROLE_NAME a25 = null; ROLE_SERVICE a26 = null; MANAGE_ROLE_HOLDERS a27 = null; OBSERVE_ROLE_HOLDERS a28 = null; role a29 = null; holder a30 = null; roles a31 = null; manager a32 = null; Role a33 = null; android a34 = null; androidx a35 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("RoleManager a0 = null; RoleManagerCompat a1 = null; OnRoleHoldersChangedListener a2 = null; IRoleManager a3 = null; IOnRoleHoldersChangedListener a4 = null; RoleControllerService a5 = null; RoleControllerManager a6 = null; IRoleController a7 = null; ROLE_ASSISTANT a8 = null; ROLE_BROWSER a9 = null; ROLE_CALL_REDIRECTION a10 = null; ROLE_CALL_SCREENING a11 = null; ROLE_DIALER a12 = null; ROLE_EMERGENCY a13 = null; ROLE_HOME a14 = null; ROLE_SMS a15 = null; ROLE_WALLET a16 = null; ROLE_NOTES a17 = null; isRoleAvailable a18 = null; isRoleHeld a19 = null; createRequestRoleIntent a20 = null; getRoleHolders a21 = null; addOnRoleHoldersChangedListener a22 = null; removeOnRoleHoldersChangedListener a23 = null; onRoleHoldersChanged a24 = null; EXTRA_ROLE_NAME a25 = null; ROLE_SERVICE a26 = null; MANAGE_ROLE_HOLDERS a27 = null; OBSERVE_ROLE_HOLDERS a28 = null; role a29 = null; holder a30 = null; roles a31 = null; manager a32 = null; Role a33 = null; android a34 = null; androidx a35 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("RoleManager", "null", "ROLE_BROWSER", "null", "null", "null", "ROLE_CONTENT_SAFETY", "null", "null", "null", "getRoleHoldersAsUser", "null", "addRoleHolderAsUser", "null", "removeRoleHolderAsUser", "null", "clearRoleHoldersAsUser", "null", "addOnRoleHoldersChangedListenerAsUser", "null", "removeOnRoleHoldersChangedListenerAsUser", "null", "MANAGE_ROLES_FROM_CONTROLLER", "null", "BIND_ROLE_CONTROLLER_SERVICE", "null", "MANAGE_HOLDERS_FLAG_DONT_KILL_APP", "null", "ManageHoldersFlags", "null", "isApplicationVisibleForRole", "null", "isRoleVisible", "null", "grantDefaultRoles", "null", "onAddRoleHolder", "null", "onRemoveRoleHolder", "null", "onClearRoleHolders", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("RoleManager a0 = null; ROLE_BROWSER a1 = null; ROLE_SYSTEM_WELLBEING a2 = null; ROLE_SYSTEM_SUPERVISION a3 = null; ROLE_CONTENT_SAFETY a4 = null; ROLE_SEARCH_ENGINE a5 = null; ROLE_REGISTERED_APP_STORE a6 = null; getRoleHoldersAsUser a7 = null; addRoleHolderAsUser a8 = null; removeRoleHolderAsUser a9 = null; clearRoleHoldersAsUser a10 = null; addOnRoleHoldersChangedListenerAsUser a11 = null; removeOnRoleHoldersChangedListenerAsUser a12 = null; MANAGE_ROLES_FROM_CONTROLLER a13 = null; BIND_ROLE_CONTROLLER_SERVICE a14 = null; MANAGE_HOLDERS_FLAG_DONT_KILL_APP a15 = null; ManageHoldersFlags a16 = null; isApplicationVisibleForRole a17 = null; isRoleVisible a18 = null; grantDefaultRoles a19 = null; onAddRoleHolder a20 = null; onRemoveRoleHolder a21 = null; onClearRoleHolders a22 = null; RoleService a23 = null; RoleParser a24 = null; Roles a25 = null; DefaultRoles a26 = null; ACTION_MANAGE_DEFAULT_APPS a27 = null; getDefaultBrowserPackage a28 = null; role a29 = null; holder a30 = null; android a31 = null; androidx a32 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("RoleManager a0 = null; ROLE_BROWSER a1 = null; ROLE_SYSTEM_WELLBEING a2 = null; ROLE_SYSTEM_SUPERVISION a3 = null; ROLE_CONTENT_SAFETY a4 = null; ROLE_SEARCH_ENGINE a5 = null; ROLE_REGISTERED_APP_STORE a6 = null; getRoleHoldersAsUser a7 = null; addRoleHolderAsUser a8 = null; removeRoleHolderAsUser a9 = null; clearRoleHoldersAsUser a10 = null; addOnRoleHoldersChangedListenerAsUser a11 = null; removeOnRoleHoldersChangedListenerAsUser a12 = null; MANAGE_ROLES_FROM_CONTROLLER a13 = null; BIND_ROLE_CONTROLLER_SERVICE a14 = null; MANAGE_HOLDERS_FLAG_DONT_KILL_APP a15 = null; ManageHoldersFlags a16 = null; isApplicationVisibleForRole a17 = null; isRoleVisible a18 = null; grantDefaultRoles a19 = null; onAddRoleHolder a20 = null; onRemoveRoleHolder a21 = null; onClearRoleHolders a22 = null; RoleService a23 = null; RoleParser a24 = null; Roles a25 = null; DefaultRoles a26 = null; ACTION_MANAGE_DEFAULT_APPS a27 = null; getDefaultBrowserPackage a28 = null; role a29 = null; holder a30 = null; android a31 = null; androidx a32 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "RoleManager", "null", "val", "RoleManagerCompat", "null", "val", "OnRoleHoldersChangedListener", "null", "val", "IRoleManager", "null", "val", "IOnRoleHoldersChangedListener", "null", "val", "RoleControllerService", "null", "val", "RoleControllerManager", "null", "val", "IRoleController", "null", "val", "ROLE_ASSISTANT", "null", "val", "ROLE_BROWSER", "null", "val", "ROLE_CALL_REDIRECTION", "null", "val", "ROLE_CALL_SCREENING", "null", "val", "ROLE_DIALER", "null", "val", "ROLE_EMERGENCY", "null", "val", "ROLE_HOME", "null", "val", "ROLE_SMS", "null", "val", "ROLE_WALLET", "null", "val", "ROLE_NOTES", "null", "val", "isRoleAvailable", "null", "val", "isRoleHeld", "null", "val", "createRequestRoleIntent", "null", "val", "getRoleHolders", "null", "val", "addOnRoleHoldersChangedListener", "null", "val", "removeOnRoleHoldersChangedListener", "null", "val", "onRoleHoldersChanged", "null", "val", "EXTRA_ROLE_NAME", "null", "val", "ROLE_SERVICE", "null", "val", "MANAGE_ROLE_HOLDERS", "null", "val", "OBSERVE_ROLE_HOLDERS", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "Role", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: RoleManager = null; val a1: RoleManagerCompat = null; val a2: OnRoleHoldersChangedListener = null; val a3: IRoleManager = null; val a4: IOnRoleHoldersChangedListener = null; val a5: RoleControllerService = null; val a6: RoleControllerManager = null; val a7: IRoleController = null; val a8: ROLE_ASSISTANT = null; val a9: ROLE_BROWSER = null; val a10: ROLE_CALL_REDIRECTION = null; val a11: ROLE_CALL_SCREENING = null; val a12: ROLE_DIALER = null; val a13: ROLE_EMERGENCY = null; val a14: ROLE_HOME = null; val a15: ROLE_SMS = null; val a16: ROLE_WALLET = null; val a17: ROLE_NOTES = null; val a18: isRoleAvailable = null; val a19: isRoleHeld = null; val a20: createRequestRoleIntent = null; val a21: getRoleHolders = null; val a22: addOnRoleHoldersChangedListener = null; val a23: removeOnRoleHoldersChangedListener = null; val a24: onRoleHoldersChanged = null; val a25: EXTRA_ROLE_NAME = null; val a26: ROLE_SERVICE = null; val a27: MANAGE_ROLE_HOLDERS = null; val a28: OBSERVE_ROLE_HOLDERS = null; val a29: role = null; val a30: holder = null; val a31: roles = null; val a32: manager = null; val a33: Role = null; val a34: android = null; val a35: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: RoleManager = null; val a1: RoleManagerCompat = null; val a2: OnRoleHoldersChangedListener = null; val a3: IRoleManager = null; val a4: IOnRoleHoldersChangedListener = null; val a5: RoleControllerService = null; val a6: RoleControllerManager = null; val a7: IRoleController = null; val a8: ROLE_ASSISTANT = null; val a9: ROLE_BROWSER = null; val a10: ROLE_CALL_REDIRECTION = null; val a11: ROLE_CALL_SCREENING = null; val a12: ROLE_DIALER = null; val a13: ROLE_EMERGENCY = null; val a14: ROLE_HOME = null; val a15: ROLE_SMS = null; val a16: ROLE_WALLET = null; val a17: ROLE_NOTES = null; val a18: isRoleAvailable = null; val a19: isRoleHeld = null; val a20: createRequestRoleIntent = null; val a21: getRoleHolders = null; val a22: addOnRoleHoldersChangedListener = null; val a23: removeOnRoleHoldersChangedListener = null; val a24: onRoleHoldersChanged = null; val a25: EXTRA_ROLE_NAME = null; val a26: ROLE_SERVICE = null; val a27: MANAGE_ROLE_HOLDERS = null; val a28: OBSERVE_ROLE_HOLDERS = null; val a29: role = null; val a30: holder = null; val a31: roles = null; val a32: manager = null; val a33: Role = null; val a34: android = null; val a35: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "RoleManager", "null", "val", "ROLE_BROWSER", "null", "val", "null", "val", "null", "val", "ROLE_CONTENT_SAFETY", "null", "val", "null", "val", "null", "val", "getRoleHoldersAsUser", "null", "val", "addRoleHolderAsUser", "null", "val", "removeRoleHolderAsUser", "null", "val", "clearRoleHoldersAsUser", "null", "val", "addOnRoleHoldersChangedListenerAsUser", "null", "val", "removeOnRoleHoldersChangedListenerAsUser", "null", "val", "MANAGE_ROLES_FROM_CONTROLLER", "null", "val", "BIND_ROLE_CONTROLLER_SERVICE", "null", "val", "MANAGE_HOLDERS_FLAG_DONT_KILL_APP", "null", "val", "ManageHoldersFlags", "null", "val", "isApplicationVisibleForRole", "null", "val", "isRoleVisible", "null", "val", "grantDefaultRoles", "null", "val", "onAddRoleHolder", "null", "val", "onRemoveRoleHolder", "null", "val", "onClearRoleHolders", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: RoleManager = null; val a1: ROLE_BROWSER = null; val a2: ROLE_SYSTEM_WELLBEING = null; val a3: ROLE_SYSTEM_SUPERVISION = null; val a4: ROLE_CONTENT_SAFETY = null; val a5: ROLE_SEARCH_ENGINE = null; val a6: ROLE_REGISTERED_APP_STORE = null; val a7: getRoleHoldersAsUser = null; val a8: addRoleHolderAsUser = null; val a9: removeRoleHolderAsUser = null; val a10: clearRoleHoldersAsUser = null; val a11: addOnRoleHoldersChangedListenerAsUser = null; val a12: removeOnRoleHoldersChangedListenerAsUser = null; val a13: MANAGE_ROLES_FROM_CONTROLLER = null; val a14: BIND_ROLE_CONTROLLER_SERVICE = null; val a15: MANAGE_HOLDERS_FLAG_DONT_KILL_APP = null; val a16: ManageHoldersFlags = null; val a17: isApplicationVisibleForRole = null; val a18: isRoleVisible = null; val a19: grantDefaultRoles = null; val a20: onAddRoleHolder = null; val a21: onRemoveRoleHolder = null; val a22: onClearRoleHolders = null; val a23: RoleService = null; val a24: RoleParser = null; val a25: Roles = null; val a26: DefaultRoles = null; val a27: ACTION_MANAGE_DEFAULT_APPS = null; val a28: getDefaultBrowserPackage = null; val a29: role = null; val a30: holder = null; val a31: android = null; val a32: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: RoleManager = null; val a1: ROLE_BROWSER = null; val a2: ROLE_SYSTEM_WELLBEING = null; val a3: ROLE_SYSTEM_SUPERVISION = null; val a4: ROLE_CONTENT_SAFETY = null; val a5: ROLE_SEARCH_ENGINE = null; val a6: ROLE_REGISTERED_APP_STORE = null; val a7: getRoleHoldersAsUser = null; val a8: addRoleHolderAsUser = null; val a9: removeRoleHolderAsUser = null; val a10: clearRoleHoldersAsUser = null; val a11: addOnRoleHoldersChangedListenerAsUser = null; val a12: removeOnRoleHoldersChangedListenerAsUser = null; val a13: MANAGE_ROLES_FROM_CONTROLLER = null; val a14: BIND_ROLE_CONTROLLER_SERVICE = null; val a15: MANAGE_HOLDERS_FLAG_DONT_KILL_APP = null; val a16: ManageHoldersFlags = null; val a17: isApplicationVisibleForRole = null; val a18: isRoleVisible = null; val a19: grantDefaultRoles = null; val a20: onAddRoleHolder = null; val a21: onRemoveRoleHolder = null; val a22: onClearRoleHolders = null; val a23: RoleService = null; val a24: RoleParser = null; val a25: Roles = null; val a26: DefaultRoles = null; val a27: ACTION_MANAGE_DEFAULT_APPS = null; val a28: getDefaultBrowserPackage = null; val a29: role = null; val a30: holder = null; val a31: android = null; val a32: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun role381JsSwiftGroovyObjc() {
        // v0.1.381 role audit: JS RoleManager stays plain, Swift RoleManager stays plain, Groovy ROLE_BROWSER dyes, ObjC RoleManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = RoleManager; const a1 = ROLE_BROWSER; const a2 = isRoleHeld; const a3 = createRequestRoleIntent; const a4 = role; const a5 = holder; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = RoleManager; const a1 = ROLE_BROWSER; const a2 = isRoleHeld; const a3 = createRequestRoleIntent; const a4 = role; const a5 = holder; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = RoleManager; const a1 = ROLE_BROWSER; const a2 = isRoleHeld; const a3 = role; const a4 = holder; const a5 = window; const a6 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = RoleManager; const a1 = ROLE_BROWSER; const a2 = isRoleHeld; const a3 = role; const a4 = holder; const a5 = window; const a6 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: RoleManager = x; let a1: ROLE_BROWSER = x; let a2: isRoleHeld = x; let a3: createRequestRoleIntent = x; let a4: role = x; let a5: holder = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: RoleManager = x; let a1: ROLE_BROWSER = x; let a2: isRoleHeld = x; let a3: createRequestRoleIntent = x; let a4: role = x; let a5: holder = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: RoleManager = x; let a1: ROLE_BROWSER = x; let a2: isRoleHeld = x; let a3: role = x; let a4: holder = x; let a5: window = x; let a6: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: RoleManager = x; let a1: ROLE_BROWSER = x; let a2: isRoleHeld = x; let a3: role = x; let a4: holder = x; let a5: window = x; let a6: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: RoleManager = x; var a1: ROLE_BROWSER = x; var a2: isRoleHeld = x; var a3: role = x; var a4: holder = x; var a5: uikit = x; var a6: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: RoleManager = x; var a1: ROLE_BROWSER = x; var a2: isRoleHeld = x; var a3: role = x; var a4: holder = x; var a5: uikit = x; var a6: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: RoleManager = x; var a1: ROLE_BROWSER = x; var a2: isRoleHeld = x; var a3: role = x; var a4: holder = x; var a5: uikit = x; var a6: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: RoleManager = x; var a1: ROLE_BROWSER = x; var a2: isRoleHeld = x; var a3: role = x; var a4: holder = x; var a5: uikit = x; var a6: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("RoleManager", "null", "RoleManagerCompat", "null", "OnRoleHoldersChangedListener", "null", "IRoleManager", "null", "IOnRoleHoldersChangedListener", "null", "RoleControllerService", "null", "RoleControllerManager", "null", "IRoleController", "null", "ROLE_ASSISTANT", "null", "ROLE_BROWSER", "null", "ROLE_CALL_REDIRECTION", "null", "ROLE_CALL_SCREENING", "null", "ROLE_DIALER", "null", "ROLE_EMERGENCY", "null", "ROLE_HOME", "null", "ROLE_SMS", "null", "ROLE_WALLET", "null", "ROLE_NOTES", "null", "isRoleAvailable", "null", "isRoleHeld", "null", "createRequestRoleIntent", "null", "getRoleHolders", "null", "addOnRoleHoldersChangedListener", "null", "removeOnRoleHoldersChangedListener", "null", "onRoleHoldersChanged", "null", "EXTRA_ROLE_NAME", "null", "ROLE_SERVICE", "null", "MANAGE_ROLE_HOLDERS", "null", "OBSERVE_ROLE_HOLDERS", "null", "null", "null", "null", "null", "Role", "null", "null", "null", "def", "true"),
            keywords("RoleManager a0 = null; RoleManagerCompat a1 = null; OnRoleHoldersChangedListener a2 = null; IRoleManager a3 = null; IOnRoleHoldersChangedListener a4 = null; RoleControllerService a5 = null; RoleControllerManager a6 = null; IRoleController a7 = null; ROLE_ASSISTANT a8 = null; ROLE_BROWSER a9 = null; ROLE_CALL_REDIRECTION a10 = null; ROLE_CALL_SCREENING a11 = null; ROLE_DIALER a12 = null; ROLE_EMERGENCY a13 = null; ROLE_HOME a14 = null; ROLE_SMS a15 = null; ROLE_WALLET a16 = null; ROLE_NOTES a17 = null; isRoleAvailable a18 = null; isRoleHeld a19 = null; createRequestRoleIntent a20 = null; getRoleHolders a21 = null; addOnRoleHoldersChangedListener a22 = null; removeOnRoleHoldersChangedListener a23 = null; onRoleHoldersChanged a24 = null; EXTRA_ROLE_NAME a25 = null; ROLE_SERVICE a26 = null; MANAGE_ROLE_HOLDERS a27 = null; OBSERVE_ROLE_HOLDERS a28 = null; role a29 = null; holder a30 = null; roles a31 = null; manager a32 = null; Role a33 = null; android a34 = null; androidx a35 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("RoleManager a0 = null; RoleManagerCompat a1 = null; OnRoleHoldersChangedListener a2 = null; IRoleManager a3 = null; IOnRoleHoldersChangedListener a4 = null; RoleControllerService a5 = null; RoleControllerManager a6 = null; IRoleController a7 = null; ROLE_ASSISTANT a8 = null; ROLE_BROWSER a9 = null; ROLE_CALL_REDIRECTION a10 = null; ROLE_CALL_SCREENING a11 = null; ROLE_DIALER a12 = null; ROLE_EMERGENCY a13 = null; ROLE_HOME a14 = null; ROLE_SMS a15 = null; ROLE_WALLET a16 = null; ROLE_NOTES a17 = null; isRoleAvailable a18 = null; isRoleHeld a19 = null; createRequestRoleIntent a20 = null; getRoleHolders a21 = null; addOnRoleHoldersChangedListener a22 = null; removeOnRoleHoldersChangedListener a23 = null; onRoleHoldersChanged a24 = null; EXTRA_ROLE_NAME a25 = null; ROLE_SERVICE a26 = null; MANAGE_ROLE_HOLDERS a27 = null; OBSERVE_ROLE_HOLDERS a28 = null; role a29 = null; holder a30 = null; roles a31 = null; manager a32 = null; Role a33 = null; android a34 = null; androidx a35 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("RoleManager", "null", "ROLE_BROWSER", "null", "null", "null", "ROLE_CONTENT_SAFETY", "null", "null", "null", "getRoleHoldersAsUser", "null", "addRoleHolderAsUser", "null", "removeRoleHolderAsUser", "null", "clearRoleHoldersAsUser", "null", "addOnRoleHoldersChangedListenerAsUser", "null", "removeOnRoleHoldersChangedListenerAsUser", "null", "MANAGE_ROLES_FROM_CONTROLLER", "null", "BIND_ROLE_CONTROLLER_SERVICE", "null", "MANAGE_HOLDERS_FLAG_DONT_KILL_APP", "null", "ManageHoldersFlags", "null", "isApplicationVisibleForRole", "null", "isRoleVisible", "null", "grantDefaultRoles", "null", "onAddRoleHolder", "null", "onRemoveRoleHolder", "null", "onClearRoleHolders", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("RoleManager a0 = null; ROLE_BROWSER a1 = null; ROLE_SYSTEM_WELLBEING a2 = null; ROLE_SYSTEM_SUPERVISION a3 = null; ROLE_CONTENT_SAFETY a4 = null; ROLE_SEARCH_ENGINE a5 = null; ROLE_REGISTERED_APP_STORE a6 = null; getRoleHoldersAsUser a7 = null; addRoleHolderAsUser a8 = null; removeRoleHolderAsUser a9 = null; clearRoleHoldersAsUser a10 = null; addOnRoleHoldersChangedListenerAsUser a11 = null; removeOnRoleHoldersChangedListenerAsUser a12 = null; MANAGE_ROLES_FROM_CONTROLLER a13 = null; BIND_ROLE_CONTROLLER_SERVICE a14 = null; MANAGE_HOLDERS_FLAG_DONT_KILL_APP a15 = null; ManageHoldersFlags a16 = null; isApplicationVisibleForRole a17 = null; isRoleVisible a18 = null; grantDefaultRoles a19 = null; onAddRoleHolder a20 = null; onRemoveRoleHolder a21 = null; onClearRoleHolders a22 = null; RoleService a23 = null; RoleParser a24 = null; Roles a25 = null; DefaultRoles a26 = null; ACTION_MANAGE_DEFAULT_APPS a27 = null; getDefaultBrowserPackage a28 = null; role a29 = null; holder a30 = null; android a31 = null; androidx a32 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("RoleManager a0 = null; ROLE_BROWSER a1 = null; ROLE_SYSTEM_WELLBEING a2 = null; ROLE_SYSTEM_SUPERVISION a3 = null; ROLE_CONTENT_SAFETY a4 = null; ROLE_SEARCH_ENGINE a5 = null; ROLE_REGISTERED_APP_STORE a6 = null; getRoleHoldersAsUser a7 = null; addRoleHolderAsUser a8 = null; removeRoleHolderAsUser a9 = null; clearRoleHoldersAsUser a10 = null; addOnRoleHoldersChangedListenerAsUser a11 = null; removeOnRoleHoldersChangedListenerAsUser a12 = null; MANAGE_ROLES_FROM_CONTROLLER a13 = null; BIND_ROLE_CONTROLLER_SERVICE a14 = null; MANAGE_HOLDERS_FLAG_DONT_KILL_APP a15 = null; ManageHoldersFlags a16 = null; isApplicationVisibleForRole a17 = null; isRoleVisible a18 = null; grantDefaultRoles a19 = null; onAddRoleHolder a20 = null; onRemoveRoleHolder a21 = null; onClearRoleHolders a22 = null; RoleService a23 = null; RoleParser a24 = null; Roles a25 = null; DefaultRoles a26 = null; ACTION_MANAGE_DEFAULT_APPS a27 = null; getDefaultBrowserPackage a28 = null; role a29 = null; holder a30 = null; android a31 = null; androidx a32 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("RoleManager *a0 = nil; ROLE_BROWSER *a1 = nil; isRoleHeld *a2 = nil; role *a3 = nil; holder *a4 = nil; foundation *a5 = nil; uikit *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("RoleManager *a0 = nil; ROLE_BROWSER *a1 = nil; isRoleHeld *a2 = nil; role *a3 = nil; holder *a4 = nil; foundation *a5 = nil; uikit *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("RoleManager *a0 = nil; ROLE_BROWSER *a1 = nil; isRoleHeld *a2 = nil; role *a3 = nil; holder *a4 = nil; foundation *a5 = nil; uikit *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("RoleManager *a0 = nil; ROLE_BROWSER *a1 = nil; isRoleHeld *a2 = nil; role *a3 = nil; holder *a4 = nil; foundation *a5 = nil; uikit *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun role381DartCsHtmlPythonConfirm() {
        // v0.1.381 role audit: Dart RoleManager stays plain, C# RoleManager dyes as before and RoleBrowser stays plain; HTML data-role and role dye as before, Python RoleManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: RoleManager = x; var a1: ROLE_BROWSER = x; var a2: isRoleHeld = x; var a3: role = x; var a4: holder = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: RoleManager = x; var a1: ROLE_BROWSER = x; var a2: isRoleHeld = x; var a3: role = x; var a4: holder = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: RoleManager = x; var a1: ROLE_BROWSER = x; var a2: isRoleHeld = x; var a3: role = x; var a4: holder = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: RoleManager = x; var a1: ROLE_BROWSER = x; var a2: isRoleHeld = x; var a3: role = x; var a4: holder = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("RoleManager", "null", "null", "null", "null", "IdentityRole", "null", "RoleStore", "null", "null", "null", "null", "bool", "true"),
            keywords("RoleManager a0 = null; RoleBrowser a1 = null; IsRoleHeld a2 = null; CreateRequestRoleIntent a3 = null; IdentityRole a4 = null; RoleStore a5 = null; role a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("RoleManager a0 = null; RoleBrowser a1 = null; IsRoleHeld a2 = null; CreateRequestRoleIntent a3 = null; IdentityRole a4 = null; RoleStore a5 = null; role a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("RoleManager", "null", "null", "null", "IdentityRole", "null", "null", "null", "null", "bool", "true"),
            keywords("RoleManager a0 = null; RoleBrowser a1 = null; IsRoleHeld a2 = null; IdentityRole a3 = null; role a4 = null; windows a5 = null; system a6 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("RoleManager a0 = null; RoleBrowser a1 = null; IsRoleHeld a2 = null; IdentityRole a3 = null; role a4 = null; windows a5 = null; system a6 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-role", "role", "</div", "<script", "</script"),
            keywords("<div data-role=\"app\" role=\"button\"></div><script>const a = role;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"button\""),
            strings("<div data-role=\"app\" role=\"button\"></div><script>const a = role;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-role", "role", "</div", "<script", "</script"),
            keywords("<div data-role=\"app\" role=\"button\"></div><script>const a = role;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"button\""),
            strings("<div data-role=\"app\" role=\"button\"></div><script>const a = role;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = RoleManager\nb = ROLE_BROWSER\nc = isRoleHeld\nd = role\ne = holder\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = RoleManager\nb = ROLE_BROWSER\nc = isRoleHeld\nd = role\ne = holder\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = RoleManager\nb = ROLE_BROWSER\nc = isRoleHeld\nd = role\ne = holder\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = RoleManager\nb = ROLE_BROWSER\nc = isRoleHeld\nd = role\ne = holder\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: RoleManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: RoleManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 381\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 381\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 381\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 381\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = RoleManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = RoleManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 381; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 381; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 381\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 381\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 381\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 381\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 381; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 381; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 381; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 381; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: RoleManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: RoleManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 381\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 381\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 381\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 381\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = RoleManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = RoleManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 381; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 381; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 381\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 381\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 381\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 381\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 381; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 381; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 381; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 381; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("RoleManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("RoleManager true", SyntaxLanguage.PLAIN)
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
            keywords("RoleManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("RoleManager true", SyntaxLanguage.PLAIN)
        )
    }
}
