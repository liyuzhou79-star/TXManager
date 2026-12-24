package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageAccountDeepTest: accountdeep audit tests
 * in v0.1.453 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageAccountDeepTest {

    @Test
    fun accountdeep453KotlinJavaScala() {
        // v0.1.453 accountdeep audit: Kotlin getAccounts and KEY_AUTHTOKEN, Java getAccounts, Scala getAccounts, AccountManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "AccountManager", "val", "AccountAuthenticatorResponse", "val", "AccountManagerCallback", "val", "AccountManagerFuture", "val", "AbstractAccountAuthenticator", "val", "AuthenticatorDescription", "val", "Account", "val", "AccountAuthenticatorActivity", "val", "AuthenticatorException", "val", "OperationCanceledException", "val", "NetworkErrorException", "val", "OnAccountsUpdatedListener", "val", "getAccounts", "val", "getAccountsByType", "val", "getAccountsByTypeAndFeatures", "val", "addAccount", "val", "addAccountExplicitly", "val", "removeAccount", "val", "removeAccountExplicitly", "val", "clearPassword", "val", "setPassword", "val", "setUserData", "val", "getUserData", "val", "getPassword", "val", "peekAuthToken", "val", "invalidateAuthToken", "val", "setAuthToken", "val", "getAuthToken", "val", "getAuthTokenByFeatures", "val", "confirmCredentials", "val", "updateCredentials", "val", "editProperties", "val", "getAuthenticatorTypes", "val", "hasFeatures", "val", "renameAccount", "val", "getPreviousName", "val", "startAddAccountSession", "val", "startUpdateCredentialsSession", "val", "isAccountRemovalAllowed", "val", "addOnAccountsUpdatedListener", "val", "removeOnAccountsUpdatedListener", "val", "newChooseAccountIntent", "val", "getAccountVisibility", "val", "setAccountVisibility", "val", "setAccountVisibilityForPackage", "val", "getAccountsAndVisibilityForPackage", "val", "getPackagesAndVisibilityForAccount", "val", "getAuthTokenLabel", "val", "KEY_ACCOUNT_NAME", "val", "KEY_ACCOUNT_TYPE", "val", "KEY_AUTHTOKEN", "val", "KEY_PASSWORD", "val", "KEY_BOOLEAN_RESULT", "val", "KEY_ERROR_CODE", "val", "KEY_ERROR_MESSAGE", "val", "KEY_INTENT", "val", "KEY_AUTHENTICATOR_TYPES", "val", "KEY_ACCOUNT_AUTHENTICATOR_RESPONSE", "val", "KEY_CALLER_PID", "val", "KEY_CALLER_UID", "val", "KEY_CUSTOM_TOKEN", "val", "KEY_AUTH_FAILED_MESSAGE", "val", "LOGIN_ACCOUNTS_CHANGED_ACTION", "val", "ACTION_ACCOUNT_REMOVED", "val", "EXTRA_ACCOUNT", "val", "ERROR_CODE_BAD_ARGUMENTS", "val", "ERROR_CODE_BAD_AUTHENTICATION", "val", "ERROR_CODE_BAD_REQUEST", "val", "ERROR_CODE_CANCELED", "val", "ERROR_CODE_INVALID_RESPONSE", "val", "ERROR_CODE_NETWORK_ERROR", "val", "ERROR_CODE_REMOTE_EXCEPTION", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: AccountManager = x; val a1: AccountAuthenticatorResponse = x; val a2: AccountManagerCallback = x; val a3: AccountManagerFuture = x; val a4: AbstractAccountAuthenticator = x; val a5: AuthenticatorDescription = x; val a6: Account = x; val a7: AccountAuthenticatorActivity = x; val a8: AuthenticatorException = x; val a9: OperationCanceledException = x; val a10: NetworkErrorException = x; val a11: OnAccountsUpdatedListener = x; val a12: getAccounts = x; val a13: getAccountsByType = x; val a14: getAccountsByTypeAndFeatures = x; val a15: addAccount = x; val a16: addAccountExplicitly = x; val a17: removeAccount = x; val a18: removeAccountExplicitly = x; val a19: clearPassword = x; val a20: setPassword = x; val a21: setUserData = x; val a22: getUserData = x; val a23: getPassword = x; val a24: peekAuthToken = x; val a25: invalidateAuthToken = x; val a26: setAuthToken = x; val a27: getAuthToken = x; val a28: getAuthTokenByFeatures = x; val a29: confirmCredentials = x; val a30: updateCredentials = x; val a31: editProperties = x; val a32: getAuthenticatorTypes = x; val a33: hasFeatures = x; val a34: renameAccount = x; val a35: getPreviousName = x; val a36: startAddAccountSession = x; val a37: startUpdateCredentialsSession = x; val a38: isAccountRemovalAllowed = x; val a39: addOnAccountsUpdatedListener = x; val a40: removeOnAccountsUpdatedListener = x; val a41: newChooseAccountIntent = x; val a42: getAccountVisibility = x; val a43: setAccountVisibility = x; val a44: setAccountVisibilityForPackage = x; val a45: getAccountsAndVisibilityForPackage = x; val a46: getPackagesAndVisibilityForAccount = x; val a47: getAuthTokenLabel = x; val a48: KEY_ACCOUNT_NAME = x; val a49: KEY_ACCOUNT_TYPE = x; val a50: KEY_AUTHTOKEN = x; val a51: KEY_PASSWORD = x; val a52: KEY_BOOLEAN_RESULT = x; val a53: KEY_ERROR_CODE = x; val a54: KEY_ERROR_MESSAGE = x; val a55: KEY_INTENT = x; val a56: KEY_AUTHENTICATOR_TYPES = x; val a57: KEY_ACCOUNT_AUTHENTICATOR_RESPONSE = x; val a58: KEY_CALLER_PID = x; val a59: KEY_CALLER_UID = x; val a60: KEY_CUSTOM_TOKEN = x; val a61: KEY_AUTH_FAILED_MESSAGE = x; val a62: LOGIN_ACCOUNTS_CHANGED_ACTION = x; val a63: ACTION_ACCOUNT_REMOVED = x; val a64: EXTRA_ACCOUNT = x; val a65: ERROR_CODE_BAD_ARGUMENTS = x; val a66: ERROR_CODE_BAD_AUTHENTICATION = x; val a67: ERROR_CODE_BAD_REQUEST = x; val a68: ERROR_CODE_CANCELED = x; val a69: ERROR_CODE_INVALID_RESPONSE = x; val a70: ERROR_CODE_NETWORK_ERROR = x; val a71: ERROR_CODE_REMOTE_EXCEPTION = x; val a72: account = x; val a73: user = x; val a74: android = x; val a75: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AccountManager = x; val a1: AccountAuthenticatorResponse = x; val a2: AccountManagerCallback = x; val a3: AccountManagerFuture = x; val a4: AbstractAccountAuthenticator = x; val a5: AuthenticatorDescription = x; val a6: Account = x; val a7: AccountAuthenticatorActivity = x; val a8: AuthenticatorException = x; val a9: OperationCanceledException = x; val a10: NetworkErrorException = x; val a11: OnAccountsUpdatedListener = x; val a12: getAccounts = x; val a13: getAccountsByType = x; val a14: getAccountsByTypeAndFeatures = x; val a15: addAccount = x; val a16: addAccountExplicitly = x; val a17: removeAccount = x; val a18: removeAccountExplicitly = x; val a19: clearPassword = x; val a20: setPassword = x; val a21: setUserData = x; val a22: getUserData = x; val a23: getPassword = x; val a24: peekAuthToken = x; val a25: invalidateAuthToken = x; val a26: setAuthToken = x; val a27: getAuthToken = x; val a28: getAuthTokenByFeatures = x; val a29: confirmCredentials = x; val a30: updateCredentials = x; val a31: editProperties = x; val a32: getAuthenticatorTypes = x; val a33: hasFeatures = x; val a34: renameAccount = x; val a35: getPreviousName = x; val a36: startAddAccountSession = x; val a37: startUpdateCredentialsSession = x; val a38: isAccountRemovalAllowed = x; val a39: addOnAccountsUpdatedListener = x; val a40: removeOnAccountsUpdatedListener = x; val a41: newChooseAccountIntent = x; val a42: getAccountVisibility = x; val a43: setAccountVisibility = x; val a44: setAccountVisibilityForPackage = x; val a45: getAccountsAndVisibilityForPackage = x; val a46: getPackagesAndVisibilityForAccount = x; val a47: getAuthTokenLabel = x; val a48: KEY_ACCOUNT_NAME = x; val a49: KEY_ACCOUNT_TYPE = x; val a50: KEY_AUTHTOKEN = x; val a51: KEY_PASSWORD = x; val a52: KEY_BOOLEAN_RESULT = x; val a53: KEY_ERROR_CODE = x; val a54: KEY_ERROR_MESSAGE = x; val a55: KEY_INTENT = x; val a56: KEY_AUTHENTICATOR_TYPES = x; val a57: KEY_ACCOUNT_AUTHENTICATOR_RESPONSE = x; val a58: KEY_CALLER_PID = x; val a59: KEY_CALLER_UID = x; val a60: KEY_CUSTOM_TOKEN = x; val a61: KEY_AUTH_FAILED_MESSAGE = x; val a62: LOGIN_ACCOUNTS_CHANGED_ACTION = x; val a63: ACTION_ACCOUNT_REMOVED = x; val a64: EXTRA_ACCOUNT = x; val a65: ERROR_CODE_BAD_ARGUMENTS = x; val a66: ERROR_CODE_BAD_AUTHENTICATION = x; val a67: ERROR_CODE_BAD_REQUEST = x; val a68: ERROR_CODE_CANCELED = x; val a69: ERROR_CODE_INVALID_RESPONSE = x; val a70: ERROR_CODE_NETWORK_ERROR = x; val a71: ERROR_CODE_REMOTE_EXCEPTION = x; val a72: account = x; val a73: user = x; val a74: android = x; val a75: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: account = x; val a1: user = x; val a2: password = x; val a3: token = x; val a4: auth = x; val a5: login = x; val a6: credential = x; val a7: users = x; val a8: accounts = x; val a9: android = x; val a10: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: account = x; val a1: user = x; val a2: password = x; val a3: token = x; val a4: auth = x; val a5: login = x; val a6: credential = x; val a7: users = x; val a8: accounts = x; val a9: android = x; val a10: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("AccountManager", "null", "AccountAuthenticatorResponse", "null", "AccountManagerCallback", "null", "AccountManagerFuture", "null", "AbstractAccountAuthenticator", "null", "AuthenticatorDescription", "null", "Account", "null", "AccountAuthenticatorActivity", "null", "AuthenticatorException", "null", "OperationCanceledException", "null", "NetworkErrorException", "null", "OnAccountsUpdatedListener", "null", "getAccounts", "null", "getAccountsByType", "null", "getAccountsByTypeAndFeatures", "null", "addAccount", "null", "addAccountExplicitly", "null", "removeAccount", "null", "removeAccountExplicitly", "null", "clearPassword", "null", "setPassword", "null", "setUserData", "null", "getUserData", "null", "getPassword", "null", "peekAuthToken", "null", "invalidateAuthToken", "null", "setAuthToken", "null", "getAuthToken", "null", "getAuthTokenByFeatures", "null", "confirmCredentials", "null", "updateCredentials", "null", "editProperties", "null", "getAuthenticatorTypes", "null", "hasFeatures", "null", "renameAccount", "null", "getPreviousName", "null", "startAddAccountSession", "null", "startUpdateCredentialsSession", "null", "isAccountRemovalAllowed", "null", "addOnAccountsUpdatedListener", "null", "removeOnAccountsUpdatedListener", "null", "newChooseAccountIntent", "null", "getAccountVisibility", "null", "setAccountVisibility", "null", "setAccountVisibilityForPackage", "null", "getAccountsAndVisibilityForPackage", "null", "getPackagesAndVisibilityForAccount", "null", "getAuthTokenLabel", "null", "KEY_ACCOUNT_NAME", "null", "KEY_ACCOUNT_TYPE", "null", "KEY_AUTHTOKEN", "null", "KEY_PASSWORD", "null", "KEY_BOOLEAN_RESULT", "null", "KEY_ERROR_CODE", "null", "KEY_ERROR_MESSAGE", "null", "KEY_INTENT", "null", "KEY_AUTHENTICATOR_TYPES", "null", "KEY_ACCOUNT_AUTHENTICATOR_RESPONSE", "null", "KEY_CALLER_PID", "null", "KEY_CALLER_UID", "null", "KEY_CUSTOM_TOKEN", "null", "KEY_AUTH_FAILED_MESSAGE", "null", "LOGIN_ACCOUNTS_CHANGED_ACTION", "null", "ACTION_ACCOUNT_REMOVED", "null", "EXTRA_ACCOUNT", "null", "ERROR_CODE_BAD_ARGUMENTS", "null", "ERROR_CODE_BAD_AUTHENTICATION", "null", "ERROR_CODE_BAD_REQUEST", "null", "ERROR_CODE_CANCELED", "null", "ERROR_CODE_INVALID_RESPONSE", "null", "ERROR_CODE_NETWORK_ERROR", "null", "ERROR_CODE_REMOTE_EXCEPTION", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("AccountManager a0 = null; AccountAuthenticatorResponse a1 = null; AccountManagerCallback a2 = null; AccountManagerFuture a3 = null; AbstractAccountAuthenticator a4 = null; AuthenticatorDescription a5 = null; Account a6 = null; AccountAuthenticatorActivity a7 = null; AuthenticatorException a8 = null; OperationCanceledException a9 = null; NetworkErrorException a10 = null; OnAccountsUpdatedListener a11 = null; getAccounts a12 = null; getAccountsByType a13 = null; getAccountsByTypeAndFeatures a14 = null; addAccount a15 = null; addAccountExplicitly a16 = null; removeAccount a17 = null; removeAccountExplicitly a18 = null; clearPassword a19 = null; setPassword a20 = null; setUserData a21 = null; getUserData a22 = null; getPassword a23 = null; peekAuthToken a24 = null; invalidateAuthToken a25 = null; setAuthToken a26 = null; getAuthToken a27 = null; getAuthTokenByFeatures a28 = null; confirmCredentials a29 = null; updateCredentials a30 = null; editProperties a31 = null; getAuthenticatorTypes a32 = null; hasFeatures a33 = null; renameAccount a34 = null; getPreviousName a35 = null; startAddAccountSession a36 = null; startUpdateCredentialsSession a37 = null; isAccountRemovalAllowed a38 = null; addOnAccountsUpdatedListener a39 = null; removeOnAccountsUpdatedListener a40 = null; newChooseAccountIntent a41 = null; getAccountVisibility a42 = null; setAccountVisibility a43 = null; setAccountVisibilityForPackage a44 = null; getAccountsAndVisibilityForPackage a45 = null; getPackagesAndVisibilityForAccount a46 = null; getAuthTokenLabel a47 = null; KEY_ACCOUNT_NAME a48 = null; KEY_ACCOUNT_TYPE a49 = null; KEY_AUTHTOKEN a50 = null; KEY_PASSWORD a51 = null; KEY_BOOLEAN_RESULT a52 = null; KEY_ERROR_CODE a53 = null; KEY_ERROR_MESSAGE a54 = null; KEY_INTENT a55 = null; KEY_AUTHENTICATOR_TYPES a56 = null; KEY_ACCOUNT_AUTHENTICATOR_RESPONSE a57 = null; KEY_CALLER_PID a58 = null; KEY_CALLER_UID a59 = null; KEY_CUSTOM_TOKEN a60 = null; KEY_AUTH_FAILED_MESSAGE a61 = null; LOGIN_ACCOUNTS_CHANGED_ACTION a62 = null; ACTION_ACCOUNT_REMOVED a63 = null; EXTRA_ACCOUNT a64 = null; ERROR_CODE_BAD_ARGUMENTS a65 = null; ERROR_CODE_BAD_AUTHENTICATION a66 = null; ERROR_CODE_BAD_REQUEST a67 = null; ERROR_CODE_CANCELED a68 = null; ERROR_CODE_INVALID_RESPONSE a69 = null; ERROR_CODE_NETWORK_ERROR a70 = null; ERROR_CODE_REMOTE_EXCEPTION a71 = null; account a72 = null; user a73 = null; android a74 = null; androidx a75 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("AccountManager a0 = null; AccountAuthenticatorResponse a1 = null; AccountManagerCallback a2 = null; AccountManagerFuture a3 = null; AbstractAccountAuthenticator a4 = null; AuthenticatorDescription a5 = null; Account a6 = null; AccountAuthenticatorActivity a7 = null; AuthenticatorException a8 = null; OperationCanceledException a9 = null; NetworkErrorException a10 = null; OnAccountsUpdatedListener a11 = null; getAccounts a12 = null; getAccountsByType a13 = null; getAccountsByTypeAndFeatures a14 = null; addAccount a15 = null; addAccountExplicitly a16 = null; removeAccount a17 = null; removeAccountExplicitly a18 = null; clearPassword a19 = null; setPassword a20 = null; setUserData a21 = null; getUserData a22 = null; getPassword a23 = null; peekAuthToken a24 = null; invalidateAuthToken a25 = null; setAuthToken a26 = null; getAuthToken a27 = null; getAuthTokenByFeatures a28 = null; confirmCredentials a29 = null; updateCredentials a30 = null; editProperties a31 = null; getAuthenticatorTypes a32 = null; hasFeatures a33 = null; renameAccount a34 = null; getPreviousName a35 = null; startAddAccountSession a36 = null; startUpdateCredentialsSession a37 = null; isAccountRemovalAllowed a38 = null; addOnAccountsUpdatedListener a39 = null; removeOnAccountsUpdatedListener a40 = null; newChooseAccountIntent a41 = null; getAccountVisibility a42 = null; setAccountVisibility a43 = null; setAccountVisibilityForPackage a44 = null; getAccountsAndVisibilityForPackage a45 = null; getPackagesAndVisibilityForAccount a46 = null; getAuthTokenLabel a47 = null; KEY_ACCOUNT_NAME a48 = null; KEY_ACCOUNT_TYPE a49 = null; KEY_AUTHTOKEN a50 = null; KEY_PASSWORD a51 = null; KEY_BOOLEAN_RESULT a52 = null; KEY_ERROR_CODE a53 = null; KEY_ERROR_MESSAGE a54 = null; KEY_INTENT a55 = null; KEY_AUTHENTICATOR_TYPES a56 = null; KEY_ACCOUNT_AUTHENTICATOR_RESPONSE a57 = null; KEY_CALLER_PID a58 = null; KEY_CALLER_UID a59 = null; KEY_CUSTOM_TOKEN a60 = null; KEY_AUTH_FAILED_MESSAGE a61 = null; LOGIN_ACCOUNTS_CHANGED_ACTION a62 = null; ACTION_ACCOUNT_REMOVED a63 = null; EXTRA_ACCOUNT a64 = null; ERROR_CODE_BAD_ARGUMENTS a65 = null; ERROR_CODE_BAD_AUTHENTICATION a66 = null; ERROR_CODE_BAD_REQUEST a67 = null; ERROR_CODE_CANCELED a68 = null; ERROR_CODE_INVALID_RESPONSE a69 = null; ERROR_CODE_NETWORK_ERROR a70 = null; ERROR_CODE_REMOTE_EXCEPTION a71 = null; account a72 = null; user a73 = null; android a74 = null; androidx a75 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("account a0 = null; user a1 = null; password a2 = null; token a3 = null; auth a4 = null; login a5 = null; credential a6 = null; users a7 = null; accounts a8 = null; android a9 = null; androidx a10 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("account a0 = null; user a1 = null; password a2 = null; token a3 = null; auth a4 = null; login a5 = null; credential a6 = null; users a7 = null; accounts a8 = null; android a9 = null; androidx a10 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "AccountManager", "null", "val", "AccountAuthenticatorResponse", "null", "val", "AccountManagerCallback", "null", "val", "AccountManagerFuture", "null", "val", "AbstractAccountAuthenticator", "null", "val", "AuthenticatorDescription", "null", "val", "Account", "null", "val", "AccountAuthenticatorActivity", "null", "val", "AuthenticatorException", "null", "val", "OperationCanceledException", "null", "val", "NetworkErrorException", "null", "val", "OnAccountsUpdatedListener", "null", "val", "getAccounts", "null", "val", "getAccountsByType", "null", "val", "getAccountsByTypeAndFeatures", "null", "val", "addAccount", "null", "val", "addAccountExplicitly", "null", "val", "removeAccount", "null", "val", "removeAccountExplicitly", "null", "val", "clearPassword", "null", "val", "setPassword", "null", "val", "setUserData", "null", "val", "getUserData", "null", "val", "getPassword", "null", "val", "peekAuthToken", "null", "val", "invalidateAuthToken", "null", "val", "setAuthToken", "null", "val", "getAuthToken", "null", "val", "getAuthTokenByFeatures", "null", "val", "confirmCredentials", "null", "val", "updateCredentials", "null", "val", "editProperties", "null", "val", "getAuthenticatorTypes", "null", "val", "hasFeatures", "null", "val", "renameAccount", "null", "val", "getPreviousName", "null", "val", "startAddAccountSession", "null", "val", "startUpdateCredentialsSession", "null", "val", "isAccountRemovalAllowed", "null", "val", "addOnAccountsUpdatedListener", "null", "val", "removeOnAccountsUpdatedListener", "null", "val", "newChooseAccountIntent", "null", "val", "getAccountVisibility", "null", "val", "setAccountVisibility", "null", "val", "setAccountVisibilityForPackage", "null", "val", "getAccountsAndVisibilityForPackage", "null", "val", "getPackagesAndVisibilityForAccount", "null", "val", "getAuthTokenLabel", "null", "val", "KEY_ACCOUNT_NAME", "null", "val", "KEY_ACCOUNT_TYPE", "null", "val", "KEY_AUTHTOKEN", "null", "val", "KEY_PASSWORD", "null", "val", "KEY_BOOLEAN_RESULT", "null", "val", "KEY_ERROR_CODE", "null", "val", "KEY_ERROR_MESSAGE", "null", "val", "KEY_INTENT", "null", "val", "KEY_AUTHENTICATOR_TYPES", "null", "val", "KEY_ACCOUNT_AUTHENTICATOR_RESPONSE", "null", "val", "KEY_CALLER_PID", "null", "val", "KEY_CALLER_UID", "null", "val", "KEY_CUSTOM_TOKEN", "null", "val", "KEY_AUTH_FAILED_MESSAGE", "null", "val", "LOGIN_ACCOUNTS_CHANGED_ACTION", "null", "val", "ACTION_ACCOUNT_REMOVED", "null", "val", "EXTRA_ACCOUNT", "null", "val", "ERROR_CODE_BAD_ARGUMENTS", "null", "val", "ERROR_CODE_BAD_AUTHENTICATION", "null", "val", "ERROR_CODE_BAD_REQUEST", "null", "val", "ERROR_CODE_CANCELED", "null", "val", "ERROR_CODE_INVALID_RESPONSE", "null", "val", "ERROR_CODE_NETWORK_ERROR", "null", "val", "ERROR_CODE_REMOTE_EXCEPTION", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: AccountManager = null; val a1: AccountAuthenticatorResponse = null; val a2: AccountManagerCallback = null; val a3: AccountManagerFuture = null; val a4: AbstractAccountAuthenticator = null; val a5: AuthenticatorDescription = null; val a6: Account = null; val a7: AccountAuthenticatorActivity = null; val a8: AuthenticatorException = null; val a9: OperationCanceledException = null; val a10: NetworkErrorException = null; val a11: OnAccountsUpdatedListener = null; val a12: getAccounts = null; val a13: getAccountsByType = null; val a14: getAccountsByTypeAndFeatures = null; val a15: addAccount = null; val a16: addAccountExplicitly = null; val a17: removeAccount = null; val a18: removeAccountExplicitly = null; val a19: clearPassword = null; val a20: setPassword = null; val a21: setUserData = null; val a22: getUserData = null; val a23: getPassword = null; val a24: peekAuthToken = null; val a25: invalidateAuthToken = null; val a26: setAuthToken = null; val a27: getAuthToken = null; val a28: getAuthTokenByFeatures = null; val a29: confirmCredentials = null; val a30: updateCredentials = null; val a31: editProperties = null; val a32: getAuthenticatorTypes = null; val a33: hasFeatures = null; val a34: renameAccount = null; val a35: getPreviousName = null; val a36: startAddAccountSession = null; val a37: startUpdateCredentialsSession = null; val a38: isAccountRemovalAllowed = null; val a39: addOnAccountsUpdatedListener = null; val a40: removeOnAccountsUpdatedListener = null; val a41: newChooseAccountIntent = null; val a42: getAccountVisibility = null; val a43: setAccountVisibility = null; val a44: setAccountVisibilityForPackage = null; val a45: getAccountsAndVisibilityForPackage = null; val a46: getPackagesAndVisibilityForAccount = null; val a47: getAuthTokenLabel = null; val a48: KEY_ACCOUNT_NAME = null; val a49: KEY_ACCOUNT_TYPE = null; val a50: KEY_AUTHTOKEN = null; val a51: KEY_PASSWORD = null; val a52: KEY_BOOLEAN_RESULT = null; val a53: KEY_ERROR_CODE = null; val a54: KEY_ERROR_MESSAGE = null; val a55: KEY_INTENT = null; val a56: KEY_AUTHENTICATOR_TYPES = null; val a57: KEY_ACCOUNT_AUTHENTICATOR_RESPONSE = null; val a58: KEY_CALLER_PID = null; val a59: KEY_CALLER_UID = null; val a60: KEY_CUSTOM_TOKEN = null; val a61: KEY_AUTH_FAILED_MESSAGE = null; val a62: LOGIN_ACCOUNTS_CHANGED_ACTION = null; val a63: ACTION_ACCOUNT_REMOVED = null; val a64: EXTRA_ACCOUNT = null; val a65: ERROR_CODE_BAD_ARGUMENTS = null; val a66: ERROR_CODE_BAD_AUTHENTICATION = null; val a67: ERROR_CODE_BAD_REQUEST = null; val a68: ERROR_CODE_CANCELED = null; val a69: ERROR_CODE_INVALID_RESPONSE = null; val a70: ERROR_CODE_NETWORK_ERROR = null; val a71: ERROR_CODE_REMOTE_EXCEPTION = null; val a72: account = null; val a73: user = null; val a74: android = null; val a75: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AccountManager = null; val a1: AccountAuthenticatorResponse = null; val a2: AccountManagerCallback = null; val a3: AccountManagerFuture = null; val a4: AbstractAccountAuthenticator = null; val a5: AuthenticatorDescription = null; val a6: Account = null; val a7: AccountAuthenticatorActivity = null; val a8: AuthenticatorException = null; val a9: OperationCanceledException = null; val a10: NetworkErrorException = null; val a11: OnAccountsUpdatedListener = null; val a12: getAccounts = null; val a13: getAccountsByType = null; val a14: getAccountsByTypeAndFeatures = null; val a15: addAccount = null; val a16: addAccountExplicitly = null; val a17: removeAccount = null; val a18: removeAccountExplicitly = null; val a19: clearPassword = null; val a20: setPassword = null; val a21: setUserData = null; val a22: getUserData = null; val a23: getPassword = null; val a24: peekAuthToken = null; val a25: invalidateAuthToken = null; val a26: setAuthToken = null; val a27: getAuthToken = null; val a28: getAuthTokenByFeatures = null; val a29: confirmCredentials = null; val a30: updateCredentials = null; val a31: editProperties = null; val a32: getAuthenticatorTypes = null; val a33: hasFeatures = null; val a34: renameAccount = null; val a35: getPreviousName = null; val a36: startAddAccountSession = null; val a37: startUpdateCredentialsSession = null; val a38: isAccountRemovalAllowed = null; val a39: addOnAccountsUpdatedListener = null; val a40: removeOnAccountsUpdatedListener = null; val a41: newChooseAccountIntent = null; val a42: getAccountVisibility = null; val a43: setAccountVisibility = null; val a44: setAccountVisibilityForPackage = null; val a45: getAccountsAndVisibilityForPackage = null; val a46: getPackagesAndVisibilityForAccount = null; val a47: getAuthTokenLabel = null; val a48: KEY_ACCOUNT_NAME = null; val a49: KEY_ACCOUNT_TYPE = null; val a50: KEY_AUTHTOKEN = null; val a51: KEY_PASSWORD = null; val a52: KEY_BOOLEAN_RESULT = null; val a53: KEY_ERROR_CODE = null; val a54: KEY_ERROR_MESSAGE = null; val a55: KEY_INTENT = null; val a56: KEY_AUTHENTICATOR_TYPES = null; val a57: KEY_ACCOUNT_AUTHENTICATOR_RESPONSE = null; val a58: KEY_CALLER_PID = null; val a59: KEY_CALLER_UID = null; val a60: KEY_CUSTOM_TOKEN = null; val a61: KEY_AUTH_FAILED_MESSAGE = null; val a62: LOGIN_ACCOUNTS_CHANGED_ACTION = null; val a63: ACTION_ACCOUNT_REMOVED = null; val a64: EXTRA_ACCOUNT = null; val a65: ERROR_CODE_BAD_ARGUMENTS = null; val a66: ERROR_CODE_BAD_AUTHENTICATION = null; val a67: ERROR_CODE_BAD_REQUEST = null; val a68: ERROR_CODE_CANCELED = null; val a69: ERROR_CODE_INVALID_RESPONSE = null; val a70: ERROR_CODE_NETWORK_ERROR = null; val a71: ERROR_CODE_REMOTE_EXCEPTION = null; val a72: account = null; val a73: user = null; val a74: android = null; val a75: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: account = null; val a1: user = null; val a2: password = null; val a3: token = null; val a4: auth = null; val a5: login = null; val a6: credential = null; val a7: users = null; val a8: accounts = null; val a9: android = null; val a10: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: account = null; val a1: user = null; val a2: password = null; val a3: token = null; val a4: auth = null; val a5: login = null; val a6: credential = null; val a7: users = null; val a8: accounts = null; val a9: android = null; val a10: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun accountdeep453JsSwiftGroovyObjc() {
        // v0.1.453 accountdeep audit: JS navigator and window dye as before, Swift ASAuthorizationAppleIDProvider dyes as before, Groovy getAccounts dyes, ObjC ASAuthorizationAppleIDProvider dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = account; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = account; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = account; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = account; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: account = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: account = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: account = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: account = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "ASAuthorizationAppleIDProvider", "var", "var", "let", "true"),
            keywords("var a0: ASAuthorizationAppleIDProvider = x; var a1: foundation = x; var a2: account = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ASAuthorizationAppleIDProvider = x; var a1: foundation = x; var a2: account = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "ASAuthorizationAppleIDProvider", "var", "var", "let", "true"),
            keywords("var a0: ASAuthorizationAppleIDProvider = x; var a1: foundation = x; var a2: account = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ASAuthorizationAppleIDProvider = x; var a1: foundation = x; var a2: account = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("AccountManager", "null", "AccountAuthenticatorResponse", "null", "AccountManagerCallback", "null", "AccountManagerFuture", "null", "AbstractAccountAuthenticator", "null", "AuthenticatorDescription", "null", "Account", "null", "AccountAuthenticatorActivity", "null", "AuthenticatorException", "null", "OperationCanceledException", "null", "NetworkErrorException", "null", "OnAccountsUpdatedListener", "null", "getAccounts", "null", "getAccountsByType", "null", "getAccountsByTypeAndFeatures", "null", "addAccount", "null", "addAccountExplicitly", "null", "removeAccount", "null", "removeAccountExplicitly", "null", "clearPassword", "null", "setPassword", "null", "setUserData", "null", "getUserData", "null", "getPassword", "null", "peekAuthToken", "null", "invalidateAuthToken", "null", "setAuthToken", "null", "getAuthToken", "null", "getAuthTokenByFeatures", "null", "confirmCredentials", "null", "updateCredentials", "null", "editProperties", "null", "getAuthenticatorTypes", "null", "hasFeatures", "null", "renameAccount", "null", "getPreviousName", "null", "startAddAccountSession", "null", "startUpdateCredentialsSession", "null", "isAccountRemovalAllowed", "null", "addOnAccountsUpdatedListener", "null", "removeOnAccountsUpdatedListener", "null", "newChooseAccountIntent", "null", "getAccountVisibility", "null", "setAccountVisibility", "null", "setAccountVisibilityForPackage", "null", "getAccountsAndVisibilityForPackage", "null", "getPackagesAndVisibilityForAccount", "null", "getAuthTokenLabel", "null", "KEY_ACCOUNT_NAME", "null", "KEY_ACCOUNT_TYPE", "null", "KEY_AUTHTOKEN", "null", "KEY_PASSWORD", "null", "KEY_BOOLEAN_RESULT", "null", "KEY_ERROR_CODE", "null", "KEY_ERROR_MESSAGE", "null", "KEY_INTENT", "null", "KEY_AUTHENTICATOR_TYPES", "null", "KEY_ACCOUNT_AUTHENTICATOR_RESPONSE", "null", "KEY_CALLER_PID", "null", "KEY_CALLER_UID", "null", "KEY_CUSTOM_TOKEN", "null", "KEY_AUTH_FAILED_MESSAGE", "null", "LOGIN_ACCOUNTS_CHANGED_ACTION", "null", "ACTION_ACCOUNT_REMOVED", "null", "EXTRA_ACCOUNT", "null", "ERROR_CODE_BAD_ARGUMENTS", "null", "ERROR_CODE_BAD_AUTHENTICATION", "null", "ERROR_CODE_BAD_REQUEST", "null", "ERROR_CODE_CANCELED", "null", "ERROR_CODE_INVALID_RESPONSE", "null", "ERROR_CODE_NETWORK_ERROR", "null", "ERROR_CODE_REMOTE_EXCEPTION", "null", "null", "null", "null", "null", "def", "true"),
            keywords("AccountManager a0 = null; AccountAuthenticatorResponse a1 = null; AccountManagerCallback a2 = null; AccountManagerFuture a3 = null; AbstractAccountAuthenticator a4 = null; AuthenticatorDescription a5 = null; Account a6 = null; AccountAuthenticatorActivity a7 = null; AuthenticatorException a8 = null; OperationCanceledException a9 = null; NetworkErrorException a10 = null; OnAccountsUpdatedListener a11 = null; getAccounts a12 = null; getAccountsByType a13 = null; getAccountsByTypeAndFeatures a14 = null; addAccount a15 = null; addAccountExplicitly a16 = null; removeAccount a17 = null; removeAccountExplicitly a18 = null; clearPassword a19 = null; setPassword a20 = null; setUserData a21 = null; getUserData a22 = null; getPassword a23 = null; peekAuthToken a24 = null; invalidateAuthToken a25 = null; setAuthToken a26 = null; getAuthToken a27 = null; getAuthTokenByFeatures a28 = null; confirmCredentials a29 = null; updateCredentials a30 = null; editProperties a31 = null; getAuthenticatorTypes a32 = null; hasFeatures a33 = null; renameAccount a34 = null; getPreviousName a35 = null; startAddAccountSession a36 = null; startUpdateCredentialsSession a37 = null; isAccountRemovalAllowed a38 = null; addOnAccountsUpdatedListener a39 = null; removeOnAccountsUpdatedListener a40 = null; newChooseAccountIntent a41 = null; getAccountVisibility a42 = null; setAccountVisibility a43 = null; setAccountVisibilityForPackage a44 = null; getAccountsAndVisibilityForPackage a45 = null; getPackagesAndVisibilityForAccount a46 = null; getAuthTokenLabel a47 = null; KEY_ACCOUNT_NAME a48 = null; KEY_ACCOUNT_TYPE a49 = null; KEY_AUTHTOKEN a50 = null; KEY_PASSWORD a51 = null; KEY_BOOLEAN_RESULT a52 = null; KEY_ERROR_CODE a53 = null; KEY_ERROR_MESSAGE a54 = null; KEY_INTENT a55 = null; KEY_AUTHENTICATOR_TYPES a56 = null; KEY_ACCOUNT_AUTHENTICATOR_RESPONSE a57 = null; KEY_CALLER_PID a58 = null; KEY_CALLER_UID a59 = null; KEY_CUSTOM_TOKEN a60 = null; KEY_AUTH_FAILED_MESSAGE a61 = null; LOGIN_ACCOUNTS_CHANGED_ACTION a62 = null; ACTION_ACCOUNT_REMOVED a63 = null; EXTRA_ACCOUNT a64 = null; ERROR_CODE_BAD_ARGUMENTS a65 = null; ERROR_CODE_BAD_AUTHENTICATION a66 = null; ERROR_CODE_BAD_REQUEST a67 = null; ERROR_CODE_CANCELED a68 = null; ERROR_CODE_INVALID_RESPONSE a69 = null; ERROR_CODE_NETWORK_ERROR a70 = null; ERROR_CODE_REMOTE_EXCEPTION a71 = null; account a72 = null; user a73 = null; android a74 = null; androidx a75 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("AccountManager a0 = null; AccountAuthenticatorResponse a1 = null; AccountManagerCallback a2 = null; AccountManagerFuture a3 = null; AbstractAccountAuthenticator a4 = null; AuthenticatorDescription a5 = null; Account a6 = null; AccountAuthenticatorActivity a7 = null; AuthenticatorException a8 = null; OperationCanceledException a9 = null; NetworkErrorException a10 = null; OnAccountsUpdatedListener a11 = null; getAccounts a12 = null; getAccountsByType a13 = null; getAccountsByTypeAndFeatures a14 = null; addAccount a15 = null; addAccountExplicitly a16 = null; removeAccount a17 = null; removeAccountExplicitly a18 = null; clearPassword a19 = null; setPassword a20 = null; setUserData a21 = null; getUserData a22 = null; getPassword a23 = null; peekAuthToken a24 = null; invalidateAuthToken a25 = null; setAuthToken a26 = null; getAuthToken a27 = null; getAuthTokenByFeatures a28 = null; confirmCredentials a29 = null; updateCredentials a30 = null; editProperties a31 = null; getAuthenticatorTypes a32 = null; hasFeatures a33 = null; renameAccount a34 = null; getPreviousName a35 = null; startAddAccountSession a36 = null; startUpdateCredentialsSession a37 = null; isAccountRemovalAllowed a38 = null; addOnAccountsUpdatedListener a39 = null; removeOnAccountsUpdatedListener a40 = null; newChooseAccountIntent a41 = null; getAccountVisibility a42 = null; setAccountVisibility a43 = null; setAccountVisibilityForPackage a44 = null; getAccountsAndVisibilityForPackage a45 = null; getPackagesAndVisibilityForAccount a46 = null; getAuthTokenLabel a47 = null; KEY_ACCOUNT_NAME a48 = null; KEY_ACCOUNT_TYPE a49 = null; KEY_AUTHTOKEN a50 = null; KEY_PASSWORD a51 = null; KEY_BOOLEAN_RESULT a52 = null; KEY_ERROR_CODE a53 = null; KEY_ERROR_MESSAGE a54 = null; KEY_INTENT a55 = null; KEY_AUTHENTICATOR_TYPES a56 = null; KEY_ACCOUNT_AUTHENTICATOR_RESPONSE a57 = null; KEY_CALLER_PID a58 = null; KEY_CALLER_UID a59 = null; KEY_CUSTOM_TOKEN a60 = null; KEY_AUTH_FAILED_MESSAGE a61 = null; LOGIN_ACCOUNTS_CHANGED_ACTION a62 = null; ACTION_ACCOUNT_REMOVED a63 = null; EXTRA_ACCOUNT a64 = null; ERROR_CODE_BAD_ARGUMENTS a65 = null; ERROR_CODE_BAD_AUTHENTICATION a66 = null; ERROR_CODE_BAD_REQUEST a67 = null; ERROR_CODE_CANCELED a68 = null; ERROR_CODE_INVALID_RESPONSE a69 = null; ERROR_CODE_NETWORK_ERROR a70 = null; ERROR_CODE_REMOTE_EXCEPTION a71 = null; account a72 = null; user a73 = null; android a74 = null; androidx a75 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("account a0 = null; user a1 = null; password a2 = null; token a3 = null; auth a4 = null; login a5 = null; credential a6 = null; users a7 = null; accounts a8 = null; android a9 = null; androidx a10 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("account a0 = null; user a1 = null; password a2 = null; token a3 = null; auth a4 = null; login a5 = null; credential a6 = null; users a7 = null; accounts a8 = null; android a9 = null; androidx a10 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("ASAuthorizationAppleIDProvider", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("ASAuthorizationAppleIDProvider *a0 = nil; foundation *a1 = nil; account *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("ASAuthorizationAppleIDProvider *a0 = nil; foundation *a1 = nil; account *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("ASAuthorizationAppleIDProvider", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("ASAuthorizationAppleIDProvider *a0 = nil; foundation *a1 = nil; account *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("ASAuthorizationAppleIDProvider *a0 = nil; foundation *a1 = nil; account *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun accountdeep453DartCsHtmlPythonConfirm() {
        // v0.1.453 accountdeep audit: Dart LocalAuthentication dyes as before, C# CredentialManager dyes as before; HTML data-account dyes as before, Python account stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "LocalAuthentication", "var", "var", "var", "var", "true"),
            keywords("var a0: LocalAuthentication = x; var a1: account = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: LocalAuthentication = x; var a1: account = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "LocalAuthentication", "var", "var", "var", "var", "true"),
            keywords("var a0: LocalAuthentication = x; var a1: account = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: LocalAuthentication = x; var a1: account = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("CredentialManager", "null", "null", "null", "null", "bool", "true"),
            keywords("CredentialManager a0 = null; windows a1 = null; system a2 = null; account a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("CredentialManager a0 = null; windows a1 = null; system a2 = null; account a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("CredentialManager", "null", "null", "null", "null", "bool", "true"),
            keywords("CredentialManager a0 = null; windows a1 = null; system a2 = null; account a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("CredentialManager a0 = null; windows a1 = null; system a2 = null; account a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-account", "job", "</div", "<script", "</script"),
            keywords("<div data-account=\"secret\" job=\"x\"></div><script>const a = account;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-account=\"secret\" job=\"x\"></div><script>const a = account;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-account", "job", "</div", "<script", "</script"),
            keywords("<div data-account=\"secret\" job=\"x\"></div><script>const a = account;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-account=\"secret\" job=\"x\"></div><script>const a = account;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = AccountManager\nb = account\nc = KEY_AUTHTOKEN\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AccountManager\nb = account\nc = KEY_AUTHTOKEN\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = AccountManager\nb = account\nc = KEY_AUTHTOKEN\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AccountManager\nb = account\nc = KEY_AUTHTOKEN\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: AccountDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: AccountDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 453\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 453\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 453\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 453\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = AccountDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AccountDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 453; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 453; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 453\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 453\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 453\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 453\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 453; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 453; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 453; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 453; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("a { color: black; } @media print { a { color: black; } }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf<String>(),
            strings("a { color: black; } @media print { a { color: black; } }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: AccountDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: AccountDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 453\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 453\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 453\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 453\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = AccountDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AccountDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 453; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 453; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 453\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 453\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 453\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 453\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 453; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 453; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 453; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 453; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("a { color: black; } @media print { a { color: black; } }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf<String>(),
            strings("a { color: black; } @media print { a { color: black; } }", SyntaxLanguage.CSS)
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
            keywords("AccountDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AccountDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("AccountDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AccountDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
