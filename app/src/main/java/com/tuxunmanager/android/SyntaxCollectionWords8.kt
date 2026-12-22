package com.tuxunmanager.android

/** Usermanager words beside the previous audit set. (v0.1.392 usermanager audit). */
internal val KOTLIN_USERMANAGER_WORDS = KOTLIN_STORAGEVOLUME_WORDS + setOf(
    "UserManagerCompat", "UserHandleCompat", "IUserManager", "UserManagerService",
    "UserManagerInternal", "UserLifecycleListener", "UserSwitchObserver", "IUserSwitchObserver",
    "UserIconInfo", "UserTypeDetails", "UserProperties", "getUserProfiles",
    "getUserProfile", "getProfileParent", "isUserUnlockingOrUnlocked", "isUserAGoat",
    "createUser", "createProfileForUser", "getMaxSupportedUsers", "getUsers",
    "getAliveUsers", "getUserInfo", "getUserSerialNumber", "getUserHandleForSerialNumber",
    "getSerialNumberForUser", "hasUserRestriction", "getDefaultUserRestrictions", "setDefaultUserRestrictions",
    "hasBaseUserRestriction", "getUserRestrictionSource", "getUserRestrictionSources", "isAdminUser",
    "isGuestUser", "isSystemUser", "isMainUser", "isDemoUser",
    "isProfile", "removeUserWhenPossible", "markGuestForDeletion", "getUserSwitchability",
    "isSwitchableUser", "requestQuietModeEnabled", "isQuietModeEnabled", "isSameProfileGroup",
    "getUserType", "isUserType", "getMainUser", "isHeadlessSystemUserMode",
    "isVisibleBackgroundUsersEnabled", "getGuestUser", "createGuest", "canAddMoreManagedProfiles",
    "getMaxManagedProfiles", "myUserId", "myUserHandle", "getIdentifier",
    "isEphemeral", "isIsolated", "isSdkSandbox", "isSharedAppGid",
    "getAppId", "getUid", "getUserId", "getSharedAppGid",
    "isAdmin", "isGuest", "isRestricted", "isCloneProfile",
    "isPrivateProfile", "isCommunalProfile", "isSupervisingProfile", "USER_SERVICE",
    "DISALLOW_ADD_USER", "DISALLOW_REMOVE_USER", "DISALLOW_ADD_MANAGED_PROFILE", "DISALLOW_REMOVE_MANAGED_PROFILE",
    "DISALLOW_USER_SWITCH", "DISALLOW_SET_USER_ICON", "ACTION_USER_ADDED", "ACTION_USER_REMOVED",
    "ACTION_USER_SWITCHED", "ACTION_USER_STARTED", "ACTION_USER_STOPPED", "ACTION_USER_PRESENT",
    "ACTION_USER_UNLOCKED", "ACTION_USER_INITIALIZE", "ACTION_USER_INFO_CHANGED", "ACTION_MANAGED_PROFILE_ADDED",
    "ACTION_MANAGED_PROFILE_REMOVED", "ACTION_MANAGED_PROFILE_UNLOCKED", "ACTION_MANAGED_PROFILE_AVAILABLE", "ACTION_MANAGED_PROFILE_UNAVAILABLE",
    "ACTION_PROFILE_ACCESSIBLE", "ACTION_PROFILE_INACCESSIBLE", "ACTION_USER_BACKGROUND", "ACTION_USER_FOREGROUND",
    "ACTION_MAIN_USER_CHANGED", "EXTRA_USER", "EXTRA_USER_HANDLE", "EXTRA_RESTRICTIONS_BUNDLE",
    "FLAG_PRIMARY", "FLAG_ADMIN", "FLAG_GUEST", "FLAG_RESTRICTED",
    "FLAG_INITIALIZED", "FLAG_MANAGED_PROFILE", "FLAG_DISABLED", "FLAG_QUIET_MODE",
    "FLAG_EPHEMERAL", "FLAG_DEMO", "FLAG_FULL", "FLAG_MAIN",
    "FLAG_PROFILE", "FLAG_CLONE_PROFILE", "FLAG_PRIVATE_PROFILE", "FLAG_COMMUNAL_PROFILE",
    "USER_TYPE_FULL_SYSTEM", "USER_TYPE_FULL_SECONDARY", "USER_TYPE_FULL_GUEST", "USER_TYPE_FULL_DEMO",
    "USER_TYPE_PROFILE_MANAGED", "USER_TYPE_PROFILE_CLONE", "USER_TYPE_PROFILE_PRIVATE", "USER_TYPE_PROFILE_COMMUNAL",
    "USER_TYPE_SYSTEM_HEADLESS", "USER_ALL", "USER_CURRENT", "USER_CURRENT_OR_SELF",
    "USER_SYSTEM", "USER_OWNER", "USER_NULL", "SWITCHABILITY_STATUS_OK",
    "SWITCHABILITY_STATUS_USER_SWITCH_DISALLOWED", "SWITCHABILITY_STATUS_SYSTEM_USER_LOCKED", "SWITCHABILITY_STATUS_INSUFFICIENT_PERMISSIONS"
)

/** Usermanager words beside the previous audit set. (v0.1.392 usermanager audit). */
internal val JAVA_USERMANAGER_WORDS = JAVA_STORAGEVOLUME_WORDS + setOf(
    "UserManagerCompat", "UserHandleCompat", "IUserManager", "UserManagerService",
    "UserManagerInternal", "UserLifecycleListener", "UserSwitchObserver", "IUserSwitchObserver",
    "UserIconInfo", "UserTypeDetails", "UserProperties", "getUserProfiles",
    "getUserProfile", "getProfileParent", "isUserUnlockingOrUnlocked", "isUserAGoat",
    "createUser", "createProfileForUser", "getMaxSupportedUsers", "getUsers",
    "getAliveUsers", "getUserInfo", "getUserSerialNumber", "getUserHandleForSerialNumber",
    "getSerialNumberForUser", "hasUserRestriction", "getDefaultUserRestrictions", "setDefaultUserRestrictions",
    "hasBaseUserRestriction", "getUserRestrictionSource", "getUserRestrictionSources", "isAdminUser",
    "isGuestUser", "isSystemUser", "isMainUser", "isDemoUser",
    "isProfile", "removeUserWhenPossible", "markGuestForDeletion", "getUserSwitchability",
    "isSwitchableUser", "requestQuietModeEnabled", "isQuietModeEnabled", "isSameProfileGroup",
    "getUserType", "isUserType", "getMainUser", "isHeadlessSystemUserMode",
    "isVisibleBackgroundUsersEnabled", "getGuestUser", "createGuest", "canAddMoreManagedProfiles",
    "getMaxManagedProfiles", "myUserId", "myUserHandle", "getIdentifier",
    "isEphemeral", "isIsolated", "isSdkSandbox", "isSharedAppGid",
    "getAppId", "getUid", "getUserId", "getSharedAppGid",
    "isAdmin", "isGuest", "isRestricted", "isCloneProfile",
    "isPrivateProfile", "isCommunalProfile", "isSupervisingProfile", "USER_SERVICE",
    "DISALLOW_ADD_USER", "DISALLOW_REMOVE_USER", "DISALLOW_ADD_MANAGED_PROFILE", "DISALLOW_REMOVE_MANAGED_PROFILE",
    "DISALLOW_USER_SWITCH", "DISALLOW_SET_USER_ICON", "ACTION_USER_ADDED", "ACTION_USER_REMOVED",
    "ACTION_USER_SWITCHED", "ACTION_USER_STARTED", "ACTION_USER_STOPPED", "ACTION_USER_PRESENT",
    "ACTION_USER_UNLOCKED", "ACTION_USER_INITIALIZE", "ACTION_USER_INFO_CHANGED", "ACTION_MANAGED_PROFILE_ADDED",
    "ACTION_MANAGED_PROFILE_REMOVED", "ACTION_MANAGED_PROFILE_UNLOCKED", "ACTION_MANAGED_PROFILE_AVAILABLE", "ACTION_MANAGED_PROFILE_UNAVAILABLE",
    "ACTION_PROFILE_ACCESSIBLE", "ACTION_PROFILE_INACCESSIBLE", "ACTION_USER_BACKGROUND", "ACTION_USER_FOREGROUND",
    "ACTION_MAIN_USER_CHANGED", "EXTRA_USER", "EXTRA_USER_HANDLE", "EXTRA_RESTRICTIONS_BUNDLE",
    "FLAG_PRIMARY", "FLAG_ADMIN", "FLAG_GUEST", "FLAG_RESTRICTED",
    "FLAG_INITIALIZED", "FLAG_MANAGED_PROFILE", "FLAG_DISABLED", "FLAG_QUIET_MODE",
    "FLAG_EPHEMERAL", "FLAG_DEMO", "FLAG_FULL", "FLAG_MAIN",
    "FLAG_PROFILE", "FLAG_CLONE_PROFILE", "FLAG_PRIVATE_PROFILE", "FLAG_COMMUNAL_PROFILE",
    "USER_TYPE_FULL_SYSTEM", "USER_TYPE_FULL_SECONDARY", "USER_TYPE_FULL_GUEST", "USER_TYPE_FULL_DEMO",
    "USER_TYPE_PROFILE_MANAGED", "USER_TYPE_PROFILE_CLONE", "USER_TYPE_PROFILE_PRIVATE", "USER_TYPE_PROFILE_COMMUNAL",
    "USER_TYPE_SYSTEM_HEADLESS", "USER_ALL", "USER_CURRENT", "USER_CURRENT_OR_SELF",
    "USER_SYSTEM", "USER_OWNER", "USER_NULL", "SWITCHABILITY_STATUS_OK",
    "SWITCHABILITY_STATUS_USER_SWITCH_DISALLOWED", "SWITCHABILITY_STATUS_SYSTEM_USER_LOCKED", "SWITCHABILITY_STATUS_INSUFFICIENT_PERMISSIONS"
)

/** Usermanager words beside the previous audit set. (v0.1.392 usermanager audit). */
internal val SCALA_USERMANAGER_WORDS = SCALA_STORAGEVOLUME_WORDS + setOf(
    "UserManagerCompat", "UserHandleCompat", "IUserManager", "UserManagerService",
    "UserManagerInternal", "UserLifecycleListener", "UserSwitchObserver", "IUserSwitchObserver",
    "UserIconInfo", "UserTypeDetails", "UserProperties", "getUserProfiles",
    "getUserProfile", "getProfileParent", "isUserUnlockingOrUnlocked", "isUserAGoat",
    "createUser", "createProfileForUser", "getMaxSupportedUsers", "getUsers",
    "getAliveUsers", "getUserInfo", "getUserSerialNumber", "getUserHandleForSerialNumber",
    "getSerialNumberForUser", "hasUserRestriction", "getDefaultUserRestrictions", "setDefaultUserRestrictions",
    "hasBaseUserRestriction", "getUserRestrictionSource", "getUserRestrictionSources", "isAdminUser",
    "isGuestUser", "isSystemUser", "isMainUser", "isDemoUser",
    "isProfile", "removeUserWhenPossible", "markGuestForDeletion", "getUserSwitchability",
    "isSwitchableUser", "requestQuietModeEnabled", "isQuietModeEnabled", "isSameProfileGroup",
    "getUserType", "isUserType", "getMainUser", "isHeadlessSystemUserMode",
    "isVisibleBackgroundUsersEnabled", "getGuestUser", "createGuest", "canAddMoreManagedProfiles",
    "getMaxManagedProfiles", "myUserId", "myUserHandle", "getIdentifier",
    "isEphemeral", "isIsolated", "isSdkSandbox", "isSharedAppGid",
    "getAppId", "getUid", "getUserId", "getSharedAppGid",
    "isAdmin", "isGuest", "isRestricted", "isCloneProfile",
    "isPrivateProfile", "isCommunalProfile", "isSupervisingProfile", "USER_SERVICE",
    "DISALLOW_ADD_USER", "DISALLOW_REMOVE_USER", "DISALLOW_ADD_MANAGED_PROFILE", "DISALLOW_REMOVE_MANAGED_PROFILE",
    "DISALLOW_USER_SWITCH", "DISALLOW_SET_USER_ICON", "ACTION_USER_ADDED", "ACTION_USER_REMOVED",
    "ACTION_USER_SWITCHED", "ACTION_USER_STARTED", "ACTION_USER_STOPPED", "ACTION_USER_PRESENT",
    "ACTION_USER_UNLOCKED", "ACTION_USER_INITIALIZE", "ACTION_USER_INFO_CHANGED", "ACTION_MANAGED_PROFILE_ADDED",
    "ACTION_MANAGED_PROFILE_REMOVED", "ACTION_MANAGED_PROFILE_UNLOCKED", "ACTION_MANAGED_PROFILE_AVAILABLE", "ACTION_MANAGED_PROFILE_UNAVAILABLE",
    "ACTION_PROFILE_ACCESSIBLE", "ACTION_PROFILE_INACCESSIBLE", "ACTION_USER_BACKGROUND", "ACTION_USER_FOREGROUND",
    "ACTION_MAIN_USER_CHANGED", "EXTRA_USER", "EXTRA_USER_HANDLE", "EXTRA_RESTRICTIONS_BUNDLE",
    "FLAG_PRIMARY", "FLAG_ADMIN", "FLAG_GUEST", "FLAG_RESTRICTED",
    "FLAG_INITIALIZED", "FLAG_MANAGED_PROFILE", "FLAG_DISABLED", "FLAG_QUIET_MODE",
    "FLAG_EPHEMERAL", "FLAG_DEMO", "FLAG_FULL", "FLAG_MAIN",
    "FLAG_PROFILE", "FLAG_CLONE_PROFILE", "FLAG_PRIVATE_PROFILE", "FLAG_COMMUNAL_PROFILE",
    "USER_TYPE_FULL_SYSTEM", "USER_TYPE_FULL_SECONDARY", "USER_TYPE_FULL_GUEST", "USER_TYPE_FULL_DEMO",
    "USER_TYPE_PROFILE_MANAGED", "USER_TYPE_PROFILE_CLONE", "USER_TYPE_PROFILE_PRIVATE", "USER_TYPE_PROFILE_COMMUNAL",
    "USER_TYPE_SYSTEM_HEADLESS", "USER_ALL", "USER_CURRENT", "USER_CURRENT_OR_SELF",
    "USER_SYSTEM", "USER_OWNER", "USER_NULL", "SWITCHABILITY_STATUS_OK",
    "SWITCHABILITY_STATUS_USER_SWITCH_DISALLOWED", "SWITCHABILITY_STATUS_SYSTEM_USER_LOCKED", "SWITCHABILITY_STATUS_INSUFFICIENT_PERMISSIONS"
)

/** Usermanager words beside the previous audit set. (v0.1.392 usermanager audit). */
internal val GROOVY_USERMANAGER_WORDS = GROOVY_STORAGEVOLUME_WORDS + setOf(
    "UserManagerCompat", "UserHandleCompat", "IUserManager", "UserManagerService",
    "UserManagerInternal", "UserLifecycleListener", "UserSwitchObserver", "IUserSwitchObserver",
    "UserIconInfo", "UserTypeDetails", "UserProperties", "getUserProfiles",
    "getUserProfile", "getProfileParent", "isUserUnlockingOrUnlocked", "isUserAGoat",
    "createUser", "createProfileForUser", "getMaxSupportedUsers", "getUsers",
    "getAliveUsers", "getUserInfo", "getUserSerialNumber", "getUserHandleForSerialNumber",
    "getSerialNumberForUser", "hasUserRestriction", "getDefaultUserRestrictions", "setDefaultUserRestrictions",
    "hasBaseUserRestriction", "getUserRestrictionSource", "getUserRestrictionSources", "isAdminUser",
    "isGuestUser", "isSystemUser", "isMainUser", "isDemoUser",
    "isProfile", "removeUserWhenPossible", "markGuestForDeletion", "getUserSwitchability",
    "isSwitchableUser", "requestQuietModeEnabled", "isQuietModeEnabled", "isSameProfileGroup",
    "getUserType", "isUserType", "getMainUser", "isHeadlessSystemUserMode",
    "isVisibleBackgroundUsersEnabled", "getGuestUser", "createGuest", "canAddMoreManagedProfiles",
    "getMaxManagedProfiles", "myUserId", "myUserHandle", "getIdentifier",
    "isEphemeral", "isIsolated", "isSdkSandbox", "isSharedAppGid",
    "getAppId", "getUid", "getUserId", "getSharedAppGid",
    "isAdmin", "isGuest", "isRestricted", "isCloneProfile",
    "isPrivateProfile", "isCommunalProfile", "isSupervisingProfile", "USER_SERVICE",
    "DISALLOW_ADD_USER", "DISALLOW_REMOVE_USER", "DISALLOW_ADD_MANAGED_PROFILE", "DISALLOW_REMOVE_MANAGED_PROFILE",
    "DISALLOW_USER_SWITCH", "DISALLOW_SET_USER_ICON", "ACTION_USER_ADDED", "ACTION_USER_REMOVED",
    "ACTION_USER_SWITCHED", "ACTION_USER_STARTED", "ACTION_USER_STOPPED", "ACTION_USER_PRESENT",
    "ACTION_USER_UNLOCKED", "ACTION_USER_INITIALIZE", "ACTION_USER_INFO_CHANGED", "ACTION_MANAGED_PROFILE_ADDED",
    "ACTION_MANAGED_PROFILE_REMOVED", "ACTION_MANAGED_PROFILE_UNLOCKED", "ACTION_MANAGED_PROFILE_AVAILABLE", "ACTION_MANAGED_PROFILE_UNAVAILABLE",
    "ACTION_PROFILE_ACCESSIBLE", "ACTION_PROFILE_INACCESSIBLE", "ACTION_USER_BACKGROUND", "ACTION_USER_FOREGROUND",
    "ACTION_MAIN_USER_CHANGED", "EXTRA_USER", "EXTRA_USER_HANDLE", "EXTRA_RESTRICTIONS_BUNDLE",
    "FLAG_PRIMARY", "FLAG_ADMIN", "FLAG_GUEST", "FLAG_RESTRICTED",
    "FLAG_INITIALIZED", "FLAG_MANAGED_PROFILE", "FLAG_DISABLED", "FLAG_QUIET_MODE",
    "FLAG_EPHEMERAL", "FLAG_DEMO", "FLAG_FULL", "FLAG_MAIN",
    "FLAG_PROFILE", "FLAG_CLONE_PROFILE", "FLAG_PRIVATE_PROFILE", "FLAG_COMMUNAL_PROFILE",
    "USER_TYPE_FULL_SYSTEM", "USER_TYPE_FULL_SECONDARY", "USER_TYPE_FULL_GUEST", "USER_TYPE_FULL_DEMO",
    "USER_TYPE_PROFILE_MANAGED", "USER_TYPE_PROFILE_CLONE", "USER_TYPE_PROFILE_PRIVATE", "USER_TYPE_PROFILE_COMMUNAL",
    "USER_TYPE_SYSTEM_HEADLESS", "USER_ALL", "USER_CURRENT", "USER_CURRENT_OR_SELF",
    "USER_SYSTEM", "USER_OWNER", "USER_NULL", "SWITCHABILITY_STATUS_OK",
    "SWITCHABILITY_STATUS_USER_SWITCH_DISALLOWED", "SWITCHABILITY_STATUS_SYSTEM_USER_LOCKED", "SWITCHABILITY_STATUS_INSUFFICIENT_PERMISSIONS"
)

/** Privatespace words beside the previous audit set. (v0.1.393 privatespace audit). */
internal val KOTLIN_PRIVATESPACE_WORDS = KOTLIN_USERMANAGER_WORDS + setOf(
    "PrivateSpace", "PrivateProfile", "CloneProfile", "AppClone",
    "DualApp", "TwinApp", "SecondSpace", "AppLock",
    "AppLocker", "ApplicationLock", "PrivateSpaceManager", "CloneManager",
    "DualAppManager", "AppLockManager", "ParallelSpace", "DualSpace",
    "AppTwin", "CloneUser", "PrivateUser", "PrivateProfileManager",
    "CloneProfileManager", "AppLockInfo", "CloneAppInfo", "DualAppInfo",
    "PrivateSpaceSettings", "AppLockSettings", "isPrivateSpace", "getPrivateProfile",
    "createPrivateProfile", "createCloneProfile", "getCloneProfile", "isCloneUser",
    "isPrivateUser", "canAddPrivateProfile", "hasPrivateProfile", "hasCloneProfile",
    "canAddCloneProfile", "getLauncherUserInfo", "canAuthenticate", "isAppClone",
    "isClonedApp", "getClonedApps", "cloneApp", "lockApp",
    "unlockApp", "isAppLocked", "setAppLocked", "enableAppLock",
    "disableAppLock", "setQuietModeEnabled", "isPrivateSpaceEnabled", "enablePrivateSpace",
    "disablePrivateSpace", "lockPrivateSpace", "unlockPrivateSpace", "isPrivateSpaceLocked",
    "getCloneUserId", "isCloneApp", "installCloneApp", "uninstallCloneApp",
    "isDualApp", "getDualApps", "setAppLockEnabled", "isAppLockEnabled",
    "getLockedApps", "addLockedApp", "removeLockedApp", "ACTION_PRIVATE_SPACE_SETTINGS",
    "PRIVATE_SPACE_SETTINGS", "DISALLOW_ADD_CLONE_PROFILE", "DISALLOW_ADD_PRIVATE_PROFILE", "ACTION_CLONE_PROFILE_ADDED",
    "ACTION_PRIVATE_PROFILE_ADDED", "EXTRA_PRIVATE_PROFILE", "EXTRA_CLONE_PROFILE"
)

/** Privatespace words beside the previous audit set. (v0.1.393 privatespace audit). */
internal val JAVA_PRIVATESPACE_WORDS = JAVA_USERMANAGER_WORDS + setOf(
    "PrivateSpace", "PrivateProfile", "CloneProfile", "AppClone",
    "DualApp", "TwinApp", "SecondSpace", "AppLock",
    "AppLocker", "ApplicationLock", "PrivateSpaceManager", "CloneManager",
    "DualAppManager", "AppLockManager", "ParallelSpace", "DualSpace",
    "AppTwin", "CloneUser", "PrivateUser", "PrivateProfileManager",
    "CloneProfileManager", "AppLockInfo", "CloneAppInfo", "DualAppInfo",
    "PrivateSpaceSettings", "AppLockSettings", "isPrivateSpace", "getPrivateProfile",
    "createPrivateProfile", "createCloneProfile", "getCloneProfile", "isCloneUser",
    "isPrivateUser", "canAddPrivateProfile", "hasPrivateProfile", "hasCloneProfile",
    "canAddCloneProfile", "getLauncherUserInfo", "canAuthenticate", "isAppClone",
    "isClonedApp", "getClonedApps", "cloneApp", "lockApp",
    "unlockApp", "isAppLocked", "setAppLocked", "enableAppLock",
    "disableAppLock", "setQuietModeEnabled", "isPrivateSpaceEnabled", "enablePrivateSpace",
    "disablePrivateSpace", "lockPrivateSpace", "unlockPrivateSpace", "isPrivateSpaceLocked",
    "getCloneUserId", "isCloneApp", "installCloneApp", "uninstallCloneApp",
    "isDualApp", "getDualApps", "setAppLockEnabled", "isAppLockEnabled",
    "getLockedApps", "addLockedApp", "removeLockedApp", "ACTION_PRIVATE_SPACE_SETTINGS",
    "PRIVATE_SPACE_SETTINGS", "DISALLOW_ADD_CLONE_PROFILE", "DISALLOW_ADD_PRIVATE_PROFILE", "ACTION_CLONE_PROFILE_ADDED",
    "ACTION_PRIVATE_PROFILE_ADDED", "EXTRA_PRIVATE_PROFILE", "EXTRA_CLONE_PROFILE"
)

/** Privatespace words beside the previous audit set. (v0.1.393 privatespace audit). */
internal val SCALA_PRIVATESPACE_WORDS = SCALA_USERMANAGER_WORDS + setOf(
    "PrivateSpace", "PrivateProfile", "CloneProfile", "AppClone",
    "DualApp", "TwinApp", "SecondSpace", "AppLock",
    "AppLocker", "ApplicationLock", "PrivateSpaceManager", "CloneManager",
    "DualAppManager", "AppLockManager", "ParallelSpace", "DualSpace",
    "AppTwin", "CloneUser", "PrivateUser", "PrivateProfileManager",
    "CloneProfileManager", "AppLockInfo", "CloneAppInfo", "DualAppInfo",
    "PrivateSpaceSettings", "AppLockSettings", "isPrivateSpace", "getPrivateProfile",
    "createPrivateProfile", "createCloneProfile", "getCloneProfile", "isCloneUser",
    "isPrivateUser", "canAddPrivateProfile", "hasPrivateProfile", "hasCloneProfile",
    "canAddCloneProfile", "getLauncherUserInfo", "canAuthenticate", "isAppClone",
    "isClonedApp", "getClonedApps", "cloneApp", "lockApp",
    "unlockApp", "isAppLocked", "setAppLocked", "enableAppLock",
    "disableAppLock", "setQuietModeEnabled", "isPrivateSpaceEnabled", "enablePrivateSpace",
    "disablePrivateSpace", "lockPrivateSpace", "unlockPrivateSpace", "isPrivateSpaceLocked",
    "getCloneUserId", "isCloneApp", "installCloneApp", "uninstallCloneApp",
    "isDualApp", "getDualApps", "setAppLockEnabled", "isAppLockEnabled",
    "getLockedApps", "addLockedApp", "removeLockedApp", "ACTION_PRIVATE_SPACE_SETTINGS",
    "PRIVATE_SPACE_SETTINGS", "DISALLOW_ADD_CLONE_PROFILE", "DISALLOW_ADD_PRIVATE_PROFILE", "ACTION_CLONE_PROFILE_ADDED",
    "ACTION_PRIVATE_PROFILE_ADDED", "EXTRA_PRIVATE_PROFILE", "EXTRA_CLONE_PROFILE"
)

/** Privatespace words beside the previous audit set. (v0.1.393 privatespace audit). */
internal val GROOVY_PRIVATESPACE_WORDS = GROOVY_USERMANAGER_WORDS + setOf(
    "PrivateSpace", "PrivateProfile", "CloneProfile", "AppClone",
    "DualApp", "TwinApp", "SecondSpace", "AppLock",
    "AppLocker", "ApplicationLock", "PrivateSpaceManager", "CloneManager",
    "DualAppManager", "AppLockManager", "ParallelSpace", "DualSpace",
    "AppTwin", "CloneUser", "PrivateUser", "PrivateProfileManager",
    "CloneProfileManager", "AppLockInfo", "CloneAppInfo", "DualAppInfo",
    "PrivateSpaceSettings", "AppLockSettings", "isPrivateSpace", "getPrivateProfile",
    "createPrivateProfile", "createCloneProfile", "getCloneProfile", "isCloneUser",
    "isPrivateUser", "canAddPrivateProfile", "hasPrivateProfile", "hasCloneProfile",
    "canAddCloneProfile", "getLauncherUserInfo", "canAuthenticate", "isAppClone",
    "isClonedApp", "getClonedApps", "cloneApp", "lockApp",
    "unlockApp", "isAppLocked", "setAppLocked", "enableAppLock",
    "disableAppLock", "setQuietModeEnabled", "isPrivateSpaceEnabled", "enablePrivateSpace",
    "disablePrivateSpace", "lockPrivateSpace", "unlockPrivateSpace", "isPrivateSpaceLocked",
    "getCloneUserId", "isCloneApp", "installCloneApp", "uninstallCloneApp",
    "isDualApp", "getDualApps", "setAppLockEnabled", "isAppLockEnabled",
    "getLockedApps", "addLockedApp", "removeLockedApp", "ACTION_PRIVATE_SPACE_SETTINGS",
    "PRIVATE_SPACE_SETTINGS", "DISALLOW_ADD_CLONE_PROFILE", "DISALLOW_ADD_PRIVATE_PROFILE", "ACTION_CLONE_PROFILE_ADDED",
    "ACTION_PRIVATE_PROFILE_ADDED", "EXTRA_PRIVATE_PROFILE", "EXTRA_CLONE_PROFILE"
)

/** Passkey words beside the previous audit set. (v0.1.394 passkey audit). */
internal val KOTLIN_PASSKEY_WORDS = KOTLIN_PRIVATESPACE_WORDS + setOf(
    "PasskeyManager", "PasskeyCredential", "PasskeyProvider", "CredentialStore",
    "WebAuthnClient", "Fido2Credential", "Fido2PrivilegedApiClient", "Fido2PendingIntent",
    "COSEAlgorithmIdentifier", "EC2Algorithm", "RSAAlgorithm", "FidoAppIdExtension",
    "GoogleKeyHandle", "AuthenticationExtensions", "AuthenticationExtensionsLargeBlobInputs", "AuthenticationExtensionsLargeBlobOutputs",
    "AuthenticationExtensionsPRFInputs", "AuthenticationExtensionsPRFOutputs", "AuthenticationExtensionsPRFValues", "AuthenticationExtensionsCredPropsOutputs",
    "CredentialPropertiesOutput", "AuthenticationExtensionsAppIDInputs", "AuthenticationExtensionsAppIDExcludeInputs", "PublicKeyCredentialClientCapabilities",
    "CredentialProviderInfo", "SignalCredentialStateRequest", "DomException", "AbortError",
    "ConstraintError", "EncodingError", "InvalidStateError", "NetworkError",
    "NotAllowedError", "NotReadableError", "SecurityError", "UnknownError",
    "TimeoutError", "getCredential", "clearCredentialState", "prepareGetCredential",
    "signalCredentialState", "isSupportedCredential", "setCredentialOptions", "addCredentialOption",
    "setPreferImmediatelyAvailableCredentials", "setRequestJson", "setOrigin", "setClientDataHash",
    "setIsConditional", "isConditionalMediationAvailable", "isUserVerifyingPlatformAuthenticatorAvailable", "parseCreationOptionsFromJSON",
    "parseRequestOptionsFromJSON", "getClientCapabilities", "signalAllAcceptedCredentials", "signalCurrentUserDetails",
    "signalUnknownCredential", "getAuthenticationResponseJson", "getRegistrationResponseJson", "getClientExtensionResults",
    "getAuthenticatorAttachment", "getCredentialEntries", "getAuthenticationActions", "getCallingAppInfo",
    "getCredentialOptions", "getCandidateQueryData", "getAllowedProviders", "isSystemProviderRequired",
    "getRequestData", "getCredentialRetrievalData", "TYPE_PUBLIC_KEY_CREDENTIAL", "TYPE_PASSWORD_CREDENTIAL",
    "TYPE_CUSTOM_CREDENTIAL", "CREDENTIAL_TYPE_PUBLIC_KEY", "CREDENTIAL_TYPE_PASSWORD", "FEATURE_CREDENTIAL_MANAGER",
    "FEATURE_PASSKEY", "PROVIDER_TYPE_CREDENTIAL"
)

/** Passkey words beside the previous audit set. (v0.1.394 passkey audit). */
internal val JAVA_PASSKEY_WORDS = JAVA_PRIVATESPACE_WORDS + setOf(
    "PasskeyManager", "PasskeyCredential", "PasskeyProvider", "CredentialStore",
    "WebAuthnClient", "Fido2Credential", "Fido2PrivilegedApiClient", "Fido2PendingIntent",
    "COSEAlgorithmIdentifier", "EC2Algorithm", "RSAAlgorithm", "FidoAppIdExtension",
    "GoogleKeyHandle", "AuthenticationExtensions", "AuthenticationExtensionsLargeBlobInputs", "AuthenticationExtensionsLargeBlobOutputs",
    "AuthenticationExtensionsPRFInputs", "AuthenticationExtensionsPRFOutputs", "AuthenticationExtensionsPRFValues", "AuthenticationExtensionsCredPropsOutputs",
    "CredentialPropertiesOutput", "AuthenticationExtensionsAppIDInputs", "AuthenticationExtensionsAppIDExcludeInputs", "PublicKeyCredentialClientCapabilities",
    "CredentialProviderInfo", "SignalCredentialStateRequest", "DomException", "AbortError",
    "ConstraintError", "EncodingError", "InvalidStateError", "NetworkError",
    "NotAllowedError", "NotReadableError", "SecurityError", "UnknownError",
    "TimeoutError", "getCredential", "clearCredentialState", "prepareGetCredential",
    "signalCredentialState", "isSupportedCredential", "setCredentialOptions", "addCredentialOption",
    "setPreferImmediatelyAvailableCredentials", "setRequestJson", "setOrigin", "setClientDataHash",
    "setIsConditional", "isConditionalMediationAvailable", "isUserVerifyingPlatformAuthenticatorAvailable", "parseCreationOptionsFromJSON",
    "parseRequestOptionsFromJSON", "getClientCapabilities", "signalAllAcceptedCredentials", "signalCurrentUserDetails",
    "signalUnknownCredential", "getAuthenticationResponseJson", "getRegistrationResponseJson", "getClientExtensionResults",
    "getAuthenticatorAttachment", "getCredentialEntries", "getAuthenticationActions", "getCallingAppInfo",
    "getCredentialOptions", "getCandidateQueryData", "getAllowedProviders", "isSystemProviderRequired",
    "getRequestData", "getCredentialRetrievalData", "TYPE_PUBLIC_KEY_CREDENTIAL", "TYPE_PASSWORD_CREDENTIAL",
    "TYPE_CUSTOM_CREDENTIAL", "CREDENTIAL_TYPE_PUBLIC_KEY", "CREDENTIAL_TYPE_PASSWORD", "FEATURE_CREDENTIAL_MANAGER",
    "FEATURE_PASSKEY", "PROVIDER_TYPE_CREDENTIAL"
)

/** Passkey words beside the previous audit set. (v0.1.394 passkey audit). */
internal val SCALA_PASSKEY_WORDS = SCALA_PRIVATESPACE_WORDS + setOf(
    "PasskeyManager", "PasskeyCredential", "PasskeyProvider", "CredentialStore",
    "WebAuthnClient", "Fido2Credential", "Fido2PrivilegedApiClient", "Fido2PendingIntent",
    "COSEAlgorithmIdentifier", "EC2Algorithm", "RSAAlgorithm", "FidoAppIdExtension",
    "GoogleKeyHandle", "AuthenticationExtensions", "AuthenticationExtensionsLargeBlobInputs", "AuthenticationExtensionsLargeBlobOutputs",
    "AuthenticationExtensionsPRFInputs", "AuthenticationExtensionsPRFOutputs", "AuthenticationExtensionsPRFValues", "AuthenticationExtensionsCredPropsOutputs",
    "CredentialPropertiesOutput", "AuthenticationExtensionsAppIDInputs", "AuthenticationExtensionsAppIDExcludeInputs", "PublicKeyCredentialClientCapabilities",
    "CredentialProviderInfo", "SignalCredentialStateRequest", "DomException", "AbortError",
    "ConstraintError", "EncodingError", "InvalidStateError", "NetworkError",
    "NotAllowedError", "NotReadableError", "SecurityError", "UnknownError",
    "TimeoutError", "getCredential", "clearCredentialState", "prepareGetCredential",
    "signalCredentialState", "isSupportedCredential", "setCredentialOptions", "addCredentialOption",
    "setPreferImmediatelyAvailableCredentials", "setRequestJson", "setOrigin", "setClientDataHash",
    "setIsConditional", "isConditionalMediationAvailable", "isUserVerifyingPlatformAuthenticatorAvailable", "parseCreationOptionsFromJSON",
    "parseRequestOptionsFromJSON", "getClientCapabilities", "signalAllAcceptedCredentials", "signalCurrentUserDetails",
    "signalUnknownCredential", "getAuthenticationResponseJson", "getRegistrationResponseJson", "getClientExtensionResults",
    "getAuthenticatorAttachment", "getCredentialEntries", "getAuthenticationActions", "getCallingAppInfo",
    "getCredentialOptions", "getCandidateQueryData", "getAllowedProviders", "isSystemProviderRequired",
    "getRequestData", "getCredentialRetrievalData", "TYPE_PUBLIC_KEY_CREDENTIAL", "TYPE_PASSWORD_CREDENTIAL",
    "TYPE_CUSTOM_CREDENTIAL", "CREDENTIAL_TYPE_PUBLIC_KEY", "CREDENTIAL_TYPE_PASSWORD", "FEATURE_CREDENTIAL_MANAGER",
    "FEATURE_PASSKEY", "PROVIDER_TYPE_CREDENTIAL"
)

/** Passkey words beside the previous audit set. (v0.1.394 passkey audit). */
internal val GROOVY_PASSKEY_WORDS = GROOVY_PRIVATESPACE_WORDS + setOf(
    "PasskeyManager", "PasskeyCredential", "PasskeyProvider", "CredentialStore",
    "WebAuthnClient", "Fido2Credential", "Fido2PrivilegedApiClient", "Fido2PendingIntent",
    "COSEAlgorithmIdentifier", "EC2Algorithm", "RSAAlgorithm", "FidoAppIdExtension",
    "GoogleKeyHandle", "AuthenticationExtensions", "AuthenticationExtensionsLargeBlobInputs", "AuthenticationExtensionsLargeBlobOutputs",
    "AuthenticationExtensionsPRFInputs", "AuthenticationExtensionsPRFOutputs", "AuthenticationExtensionsPRFValues", "AuthenticationExtensionsCredPropsOutputs",
    "CredentialPropertiesOutput", "AuthenticationExtensionsAppIDInputs", "AuthenticationExtensionsAppIDExcludeInputs", "PublicKeyCredentialClientCapabilities",
    "CredentialProviderInfo", "SignalCredentialStateRequest", "DomException", "AbortError",
    "ConstraintError", "EncodingError", "InvalidStateError", "NetworkError",
    "NotAllowedError", "NotReadableError", "SecurityError", "UnknownError",
    "TimeoutError", "getCredential", "clearCredentialState", "prepareGetCredential",
    "signalCredentialState", "isSupportedCredential", "setCredentialOptions", "addCredentialOption",
    "setPreferImmediatelyAvailableCredentials", "setRequestJson", "setOrigin", "setClientDataHash",
    "setIsConditional", "isConditionalMediationAvailable", "isUserVerifyingPlatformAuthenticatorAvailable", "parseCreationOptionsFromJSON",
    "parseRequestOptionsFromJSON", "getClientCapabilities", "signalAllAcceptedCredentials", "signalCurrentUserDetails",
    "signalUnknownCredential", "getAuthenticationResponseJson", "getRegistrationResponseJson", "getClientExtensionResults",
    "getAuthenticatorAttachment", "getCredentialEntries", "getAuthenticationActions", "getCallingAppInfo",
    "getCredentialOptions", "getCandidateQueryData", "getAllowedProviders", "isSystemProviderRequired",
    "getRequestData", "getCredentialRetrievalData", "TYPE_PUBLIC_KEY_CREDENTIAL", "TYPE_PASSWORD_CREDENTIAL",
    "TYPE_CUSTOM_CREDENTIAL", "CREDENTIAL_TYPE_PUBLIC_KEY", "CREDENTIAL_TYPE_PASSWORD", "FEATURE_CREDENTIAL_MANAGER",
    "FEATURE_PASSKEY", "PROVIDER_TYPE_CREDENTIAL"
)

/** Quicktile words beside the previous audit set. (v0.1.395 quicktile audit). */
internal val KOTLIN_QUICKTILE_WORDS = KOTLIN_PASSKEY_WORDS + setOf(
    "Tile", "Control", "qsTile", "StatusBarManager",
    "StatelessBuilder", "StatefulBuilder", "ControlAction", "BooleanAction",
    "FloatAction", "ModeAction", "CommandAction", "onTileAdded",
    "onTileRemoved", "onStartListening", "onStopListening", "updateTile",
    "startActivityAndCollapse", "unlockAndRun", "getQsTile", "requestAddTileService",
    "requestListeningState", "expandNotificationsPanel", "expandSettingsPanel", "collapsePanels",
    "createPublisherForAllAvailable", "performControlAction", "getSubtitle", "setSubtitle",
    "getStateDescription", "setStateDescription", "setStructure", "setZone",
    "setControlTemplate", "setCustomIcon", "setCustomColor", "setAuthRequired",
    "setDeviceType", "setAppIntent", "getControlId", "getStructure",
    "getZone", "getDeviceType", "getCustomIcon", "getCustomColor",
    "isAuthRequired", "getAppIntent", "getControlTemplate", "getNewState",
    "getNewValue", "getNewMode", "getCommand", "getMinValue",
    "getMaxValue", "getCurrentValue", "getStepValue", "getFormatString",
    "getButton", "getCurrentMode", "getCurrentActiveMode", "getModes",
    "ACTION_QS_TILE", "ACTION_QS_TILE_PREFERENCES", "META_DATA_ACTIVE_TILE", "META_DATA_TOGGLEABLE_TILE",
    "TOGGLEABLE_TILE", "ACTION_ADD_CONTROL", "META_DATA_PANEL_ACTIVITY", "EXTRA_USE_PANEL",
    "STATE_INACTIVE", "STATE_UNAVAILABLE", "STATUS_NOT_FOUND", "STATUS_ERROR",
    "STATUS_DISABLED", "STATUS_UNKNOWN", "RESPONSE_OK", "RESPONSE_FAIL",
    "RESPONSE_UNKNOWN", "TILE_ADD_REQUEST_RESULT_TILE_ADDED", "TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED", "TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED",
    "TILE_ADD_REQUEST_ERROR_NOT_CURRENT_USER", "TILE_ADD_REQUEST_ERROR_BAD_COMPONENT", "TILE_ADD_REQUEST_ERROR_MISMATCHED_PACKAGE", "TILE_ADD_REQUEST_ERROR_REQUEST_IN_PROGRESS",
    "TILE_ADD_REQUEST_ERROR_APP_NOT_IN_FOREGROUND", "TILE_ADD_REQUEST_ERROR_NO_STATUS_BAR_SERVICE", "MODE_UNKNOWN", "MODE_OFF",
    "MODE_HEAT", "MODE_COOL", "MODE_HEAT_COOL", "MODE_ECO",
    "FLAG_MODE_OFF", "FLAG_MODE_HEAT", "FLAG_MODE_COOL", "FLAG_MODE_HEAT_COOL",
    "FLAG_MODE_ECO", "TYPE_GENERIC_ON_OFF", "TYPE_GENERIC_START_STOP", "TYPE_GENERIC_LOCK_UNLOCK",
    "TYPE_GENERIC_OPEN_CLOSE", "TYPE_GENERIC_ARM_DISARM", "TYPE_GENERIC_TEMP_SETTING", "TYPE_GENERIC_RANGE",
    "TYPE_HEATER", "TYPE_DOOR", "DISABLE_EXPAND", "DISABLE_NOTIFICATION_ICONS",
    "DISABLE_NOTIFICATION_ALERTS", "DISABLE_SYSTEM_INFO", "DISABLE_HOME", "DISABLE_BACK",
    "DISABLE_RECENT", "DISABLE_CLOCK", "DISABLE_SEARCH"
)

/** Quicktile words beside the previous audit set. (v0.1.395 quicktile audit). */
internal val JAVA_QUICKTILE_WORDS = JAVA_PASSKEY_WORDS + setOf(
    "Tile", "Control", "qsTile", "StatusBarManager",
    "StatelessBuilder", "StatefulBuilder", "ControlAction", "BooleanAction",
    "FloatAction", "ModeAction", "CommandAction", "onTileAdded",
    "onTileRemoved", "onStartListening", "onStopListening", "updateTile",
    "startActivityAndCollapse", "unlockAndRun", "getQsTile", "requestAddTileService",
    "requestListeningState", "expandNotificationsPanel", "expandSettingsPanel", "collapsePanels",
    "createPublisherForAllAvailable", "performControlAction", "getSubtitle", "setSubtitle",
    "getStateDescription", "setStateDescription", "setStructure", "setZone",
    "setControlTemplate", "setCustomIcon", "setCustomColor", "setAuthRequired",
    "setDeviceType", "setAppIntent", "getControlId", "getStructure",
    "getZone", "getDeviceType", "getCustomIcon", "getCustomColor",
    "isAuthRequired", "getAppIntent", "getControlTemplate", "getNewState",
    "getNewValue", "getNewMode", "getCommand", "getMinValue",
    "getMaxValue", "getCurrentValue", "getStepValue", "getFormatString",
    "getButton", "getCurrentMode", "getCurrentActiveMode", "getModes",
    "ACTION_QS_TILE", "ACTION_QS_TILE_PREFERENCES", "META_DATA_ACTIVE_TILE", "META_DATA_TOGGLEABLE_TILE",
    "TOGGLEABLE_TILE", "ACTION_ADD_CONTROL", "META_DATA_PANEL_ACTIVITY", "EXTRA_USE_PANEL",
    "STATE_INACTIVE", "STATE_UNAVAILABLE", "STATUS_NOT_FOUND", "STATUS_ERROR",
    "STATUS_DISABLED", "STATUS_UNKNOWN", "RESPONSE_OK", "RESPONSE_FAIL",
    "RESPONSE_UNKNOWN", "TILE_ADD_REQUEST_RESULT_TILE_ADDED", "TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED", "TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED",
    "TILE_ADD_REQUEST_ERROR_NOT_CURRENT_USER", "TILE_ADD_REQUEST_ERROR_BAD_COMPONENT", "TILE_ADD_REQUEST_ERROR_MISMATCHED_PACKAGE", "TILE_ADD_REQUEST_ERROR_REQUEST_IN_PROGRESS",
    "TILE_ADD_REQUEST_ERROR_APP_NOT_IN_FOREGROUND", "TILE_ADD_REQUEST_ERROR_NO_STATUS_BAR_SERVICE", "MODE_UNKNOWN", "MODE_OFF",
    "MODE_HEAT", "MODE_COOL", "MODE_HEAT_COOL", "MODE_ECO",
    "FLAG_MODE_OFF", "FLAG_MODE_HEAT", "FLAG_MODE_COOL", "FLAG_MODE_HEAT_COOL",
    "FLAG_MODE_ECO", "TYPE_GENERIC_ON_OFF", "TYPE_GENERIC_START_STOP", "TYPE_GENERIC_LOCK_UNLOCK",
    "TYPE_GENERIC_OPEN_CLOSE", "TYPE_GENERIC_ARM_DISARM", "TYPE_GENERIC_TEMP_SETTING", "TYPE_GENERIC_RANGE",
    "TYPE_HEATER", "TYPE_DOOR", "DISABLE_EXPAND", "DISABLE_NOTIFICATION_ICONS",
    "DISABLE_NOTIFICATION_ALERTS", "DISABLE_SYSTEM_INFO", "DISABLE_HOME", "DISABLE_BACK",
    "DISABLE_RECENT", "DISABLE_CLOCK", "DISABLE_SEARCH"
)

/** Quicktile words beside the previous audit set. (v0.1.395 quicktile audit). */
internal val SCALA_QUICKTILE_WORDS = SCALA_PASSKEY_WORDS + setOf(
    "Tile", "Control", "qsTile", "StatusBarManager",
    "StatelessBuilder", "StatefulBuilder", "ControlAction", "BooleanAction",
    "FloatAction", "ModeAction", "CommandAction", "onTileAdded",
    "onTileRemoved", "onStartListening", "onStopListening", "updateTile",
    "startActivityAndCollapse", "unlockAndRun", "getQsTile", "requestAddTileService",
    "requestListeningState", "expandNotificationsPanel", "expandSettingsPanel", "collapsePanels",
    "createPublisherForAllAvailable", "performControlAction", "getSubtitle", "setSubtitle",
    "getStateDescription", "setStateDescription", "setStructure", "setZone",
    "setControlTemplate", "setCustomIcon", "setCustomColor", "setAuthRequired",
    "setDeviceType", "setAppIntent", "getControlId", "getStructure",
    "getZone", "getDeviceType", "getCustomIcon", "getCustomColor",
    "isAuthRequired", "getAppIntent", "getControlTemplate", "getNewState",
    "getNewValue", "getNewMode", "getCommand", "getMinValue",
    "getMaxValue", "getCurrentValue", "getStepValue", "getFormatString",
    "getButton", "getCurrentMode", "getCurrentActiveMode", "getModes",
    "ACTION_QS_TILE", "ACTION_QS_TILE_PREFERENCES", "META_DATA_ACTIVE_TILE", "META_DATA_TOGGLEABLE_TILE",
    "TOGGLEABLE_TILE", "ACTION_ADD_CONTROL", "META_DATA_PANEL_ACTIVITY", "EXTRA_USE_PANEL",
    "STATE_INACTIVE", "STATE_UNAVAILABLE", "STATUS_NOT_FOUND", "STATUS_ERROR",
    "STATUS_DISABLED", "STATUS_UNKNOWN", "RESPONSE_OK", "RESPONSE_FAIL",
    "RESPONSE_UNKNOWN", "TILE_ADD_REQUEST_RESULT_TILE_ADDED", "TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED", "TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED",
    "TILE_ADD_REQUEST_ERROR_NOT_CURRENT_USER", "TILE_ADD_REQUEST_ERROR_BAD_COMPONENT", "TILE_ADD_REQUEST_ERROR_MISMATCHED_PACKAGE", "TILE_ADD_REQUEST_ERROR_REQUEST_IN_PROGRESS",
    "TILE_ADD_REQUEST_ERROR_APP_NOT_IN_FOREGROUND", "TILE_ADD_REQUEST_ERROR_NO_STATUS_BAR_SERVICE", "MODE_UNKNOWN", "MODE_OFF",
    "MODE_HEAT", "MODE_COOL", "MODE_HEAT_COOL", "MODE_ECO",
    "FLAG_MODE_OFF", "FLAG_MODE_HEAT", "FLAG_MODE_COOL", "FLAG_MODE_HEAT_COOL",
    "FLAG_MODE_ECO", "TYPE_GENERIC_ON_OFF", "TYPE_GENERIC_START_STOP", "TYPE_GENERIC_LOCK_UNLOCK",
    "TYPE_GENERIC_OPEN_CLOSE", "TYPE_GENERIC_ARM_DISARM", "TYPE_GENERIC_TEMP_SETTING", "TYPE_GENERIC_RANGE",
    "TYPE_HEATER", "TYPE_DOOR", "DISABLE_EXPAND", "DISABLE_NOTIFICATION_ICONS",
    "DISABLE_NOTIFICATION_ALERTS", "DISABLE_SYSTEM_INFO", "DISABLE_HOME", "DISABLE_BACK",
    "DISABLE_RECENT", "DISABLE_CLOCK", "DISABLE_SEARCH"
)

/** Quicktile words beside the previous audit set. (v0.1.395 quicktile audit). */
internal val GROOVY_QUICKTILE_WORDS = GROOVY_PASSKEY_WORDS + setOf(
    "Tile", "Control", "qsTile", "StatusBarManager",
    "StatelessBuilder", "StatefulBuilder", "ControlAction", "BooleanAction",
    "FloatAction", "ModeAction", "CommandAction", "onTileAdded",
    "onTileRemoved", "onStartListening", "onStopListening", "updateTile",
    "startActivityAndCollapse", "unlockAndRun", "getQsTile", "requestAddTileService",
    "requestListeningState", "expandNotificationsPanel", "expandSettingsPanel", "collapsePanels",
    "createPublisherForAllAvailable", "performControlAction", "getSubtitle", "setSubtitle",
    "getStateDescription", "setStateDescription", "setStructure", "setZone",
    "setControlTemplate", "setCustomIcon", "setCustomColor", "setAuthRequired",
    "setDeviceType", "setAppIntent", "getControlId", "getStructure",
    "getZone", "getDeviceType", "getCustomIcon", "getCustomColor",
    "isAuthRequired", "getAppIntent", "getControlTemplate", "getNewState",
    "getNewValue", "getNewMode", "getCommand", "getMinValue",
    "getMaxValue", "getCurrentValue", "getStepValue", "getFormatString",
    "getButton", "getCurrentMode", "getCurrentActiveMode", "getModes",
    "ACTION_QS_TILE", "ACTION_QS_TILE_PREFERENCES", "META_DATA_ACTIVE_TILE", "META_DATA_TOGGLEABLE_TILE",
    "TOGGLEABLE_TILE", "ACTION_ADD_CONTROL", "META_DATA_PANEL_ACTIVITY", "EXTRA_USE_PANEL",
    "STATE_INACTIVE", "STATE_UNAVAILABLE", "STATUS_NOT_FOUND", "STATUS_ERROR",
    "STATUS_DISABLED", "STATUS_UNKNOWN", "RESPONSE_OK", "RESPONSE_FAIL",
    "RESPONSE_UNKNOWN", "TILE_ADD_REQUEST_RESULT_TILE_ADDED", "TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED", "TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED",
    "TILE_ADD_REQUEST_ERROR_NOT_CURRENT_USER", "TILE_ADD_REQUEST_ERROR_BAD_COMPONENT", "TILE_ADD_REQUEST_ERROR_MISMATCHED_PACKAGE", "TILE_ADD_REQUEST_ERROR_REQUEST_IN_PROGRESS",
    "TILE_ADD_REQUEST_ERROR_APP_NOT_IN_FOREGROUND", "TILE_ADD_REQUEST_ERROR_NO_STATUS_BAR_SERVICE", "MODE_UNKNOWN", "MODE_OFF",
    "MODE_HEAT", "MODE_COOL", "MODE_HEAT_COOL", "MODE_ECO",
    "FLAG_MODE_OFF", "FLAG_MODE_HEAT", "FLAG_MODE_COOL", "FLAG_MODE_HEAT_COOL",
    "FLAG_MODE_ECO", "TYPE_GENERIC_ON_OFF", "TYPE_GENERIC_START_STOP", "TYPE_GENERIC_LOCK_UNLOCK",
    "TYPE_GENERIC_OPEN_CLOSE", "TYPE_GENERIC_ARM_DISARM", "TYPE_GENERIC_TEMP_SETTING", "TYPE_GENERIC_RANGE",
    "TYPE_HEATER", "TYPE_DOOR", "DISABLE_EXPAND", "DISABLE_NOTIFICATION_ICONS",
    "DISABLE_NOTIFICATION_ALERTS", "DISABLE_SYSTEM_INFO", "DISABLE_HOME", "DISABLE_BACK",
    "DISABLE_RECENT", "DISABLE_CLOCK", "DISABLE_SEARCH"
)

/** Standby words beside the previous audit set. (v0.1.396 standby audit). */
internal val KOTLIN_STANDBY_WORDS = KOTLIN_QUICKTILE_WORDS + setOf(
    "AppStandbyInfo", "StandbyBuckets", "ArchivedPackageInfo", "ArchivedActivityInfo",
    "UnarchivalState", "ArchiveCompatibilityParams", "UnusedAppRestrictionsConstants", "PackageManagerCompat",
    "UnusedAppRestrictionsBackportService", "UnusedAppRestrictionsBackportCallback", "AppHibernationService", "AppHibernationJobService",
    "setAppStandbyBucket", "requestArchive", "requestUnarchive", "installPackageArchived",
    "reportUnarchivalState", "reportUnarchivalStatus", "createGenericErrorState", "createInsufficientStorageState",
    "createNoConnectivityState", "createOkState", "createUserActionRequiredState", "isAppArchivable",
    "getArchivedPackage", "isArchived", "setArchiveCompatibility", "setEnableIconOverlay",
    "setEnableUnarchivalConfirmation", "getLauncherActivities", "setLauncherActivities", "getUnusedAppRestrictionsStatus",
    "createManageUnusedAppRestrictionsIntent", "isAutoRevokeWhitelisted", "setAutoRevokeWhitelisted", "isPermissionRevocationEnabled",
    "STANDBY_BUCKET_EXEMPTED", "ACTION_AUTO_REVOKE_PERMISSIONS", "ACTION_UNARCHIVE_PACKAGE", "EXTRA_UNARCHIVE_ALL_USERS",
    "EXTRA_UNARCHIVE_ID", "EXTRA_UNARCHIVE_PACKAGE_NAME", "EXTRA_UNARCHIVE_STATUS", "UNARCHIVAL_OK",
    "UNARCHIVAL_GENERIC_ERROR", "UNARCHIVAL_ERROR_USER_ACTION_NEEDED", "UNARCHIVAL_ERROR_INSUFFICIENT_STORAGE", "UNARCHIVAL_ERROR_NO_CONNECTIVITY",
    "UNARCHIVAL_ERROR_INSTALLER_DISABLED", "UNARCHIVAL_ERROR_INSTALLER_UNINSTALLED", "MATCH_ARCHIVED_PACKAGES", "DELETE_ARCHIVE",
    "ACTION_PERMISSION_REVOCATION_SETTINGS", "ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION", "FEATURE_NOT_AVAILABLE", "API_30_BACKPORT",
    "WHITELIST_AUTO_REVOKE_PERMISSIONS", "getComponentName", "getMonochromeIcon", "setMonochromeIcon",
    "getDefaultToDeviceProtectedStorage", "setDefaultToDeviceProtectedStorage", "getRequestLegacyExternalStorage", "setRequestLegacyExternalStorage",
    "getUserDataFragile", "setUserDataFragile", "getSigningInfo", "setSigningInfo",
    "getTargetSdkVersion", "setTargetSdkVersion", "getVersionCodeMajor", "setVersionCodeMajor"
)

/** Standby words beside the previous audit set. (v0.1.396 standby audit). */
internal val JAVA_STANDBY_WORDS = JAVA_QUICKTILE_WORDS + setOf(
    "AppStandbyInfo", "StandbyBuckets", "ArchivedPackageInfo", "ArchivedActivityInfo",
    "UnarchivalState", "ArchiveCompatibilityParams", "UnusedAppRestrictionsConstants", "PackageManagerCompat",
    "UnusedAppRestrictionsBackportService", "UnusedAppRestrictionsBackportCallback", "AppHibernationService", "AppHibernationJobService",
    "setAppStandbyBucket", "requestArchive", "requestUnarchive", "installPackageArchived",
    "reportUnarchivalState", "reportUnarchivalStatus", "createGenericErrorState", "createInsufficientStorageState",
    "createNoConnectivityState", "createOkState", "createUserActionRequiredState", "isAppArchivable",
    "getArchivedPackage", "isArchived", "setArchiveCompatibility", "setEnableIconOverlay",
    "setEnableUnarchivalConfirmation", "getLauncherActivities", "setLauncherActivities", "getUnusedAppRestrictionsStatus",
    "createManageUnusedAppRestrictionsIntent", "isAutoRevokeWhitelisted", "setAutoRevokeWhitelisted", "isPermissionRevocationEnabled",
    "STANDBY_BUCKET_EXEMPTED", "ACTION_AUTO_REVOKE_PERMISSIONS", "ACTION_UNARCHIVE_PACKAGE", "EXTRA_UNARCHIVE_ALL_USERS",
    "EXTRA_UNARCHIVE_ID", "EXTRA_UNARCHIVE_PACKAGE_NAME", "EXTRA_UNARCHIVE_STATUS", "UNARCHIVAL_OK",
    "UNARCHIVAL_GENERIC_ERROR", "UNARCHIVAL_ERROR_USER_ACTION_NEEDED", "UNARCHIVAL_ERROR_INSUFFICIENT_STORAGE", "UNARCHIVAL_ERROR_NO_CONNECTIVITY",
    "UNARCHIVAL_ERROR_INSTALLER_DISABLED", "UNARCHIVAL_ERROR_INSTALLER_UNINSTALLED", "MATCH_ARCHIVED_PACKAGES", "DELETE_ARCHIVE",
    "ACTION_PERMISSION_REVOCATION_SETTINGS", "ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION", "FEATURE_NOT_AVAILABLE", "API_30_BACKPORT",
    "WHITELIST_AUTO_REVOKE_PERMISSIONS", "getComponentName", "getMonochromeIcon", "setMonochromeIcon",
    "getDefaultToDeviceProtectedStorage", "setDefaultToDeviceProtectedStorage", "getRequestLegacyExternalStorage", "setRequestLegacyExternalStorage",
    "getUserDataFragile", "setUserDataFragile", "getSigningInfo", "setSigningInfo",
    "getTargetSdkVersion", "setTargetSdkVersion", "getVersionCodeMajor", "setVersionCodeMajor"
)

/** Standby words beside the previous audit set. (v0.1.396 standby audit). */
internal val SCALA_STANDBY_WORDS = SCALA_QUICKTILE_WORDS + setOf(
    "AppStandbyInfo", "StandbyBuckets", "ArchivedPackageInfo", "ArchivedActivityInfo",
    "UnarchivalState", "ArchiveCompatibilityParams", "UnusedAppRestrictionsConstants", "PackageManagerCompat",
    "UnusedAppRestrictionsBackportService", "UnusedAppRestrictionsBackportCallback", "AppHibernationService", "AppHibernationJobService",
    "setAppStandbyBucket", "requestArchive", "requestUnarchive", "installPackageArchived",
    "reportUnarchivalState", "reportUnarchivalStatus", "createGenericErrorState", "createInsufficientStorageState",
    "createNoConnectivityState", "createOkState", "createUserActionRequiredState", "isAppArchivable",
    "getArchivedPackage", "isArchived", "setArchiveCompatibility", "setEnableIconOverlay",
    "setEnableUnarchivalConfirmation", "getLauncherActivities", "setLauncherActivities", "getUnusedAppRestrictionsStatus",
    "createManageUnusedAppRestrictionsIntent", "isAutoRevokeWhitelisted", "setAutoRevokeWhitelisted", "isPermissionRevocationEnabled",
    "STANDBY_BUCKET_EXEMPTED", "ACTION_AUTO_REVOKE_PERMISSIONS", "ACTION_UNARCHIVE_PACKAGE", "EXTRA_UNARCHIVE_ALL_USERS",
    "EXTRA_UNARCHIVE_ID", "EXTRA_UNARCHIVE_PACKAGE_NAME", "EXTRA_UNARCHIVE_STATUS", "UNARCHIVAL_OK",
    "UNARCHIVAL_GENERIC_ERROR", "UNARCHIVAL_ERROR_USER_ACTION_NEEDED", "UNARCHIVAL_ERROR_INSUFFICIENT_STORAGE", "UNARCHIVAL_ERROR_NO_CONNECTIVITY",
    "UNARCHIVAL_ERROR_INSTALLER_DISABLED", "UNARCHIVAL_ERROR_INSTALLER_UNINSTALLED", "MATCH_ARCHIVED_PACKAGES", "DELETE_ARCHIVE",
    "ACTION_PERMISSION_REVOCATION_SETTINGS", "ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION", "FEATURE_NOT_AVAILABLE", "API_30_BACKPORT",
    "WHITELIST_AUTO_REVOKE_PERMISSIONS", "getComponentName", "getMonochromeIcon", "setMonochromeIcon",
    "getDefaultToDeviceProtectedStorage", "setDefaultToDeviceProtectedStorage", "getRequestLegacyExternalStorage", "setRequestLegacyExternalStorage",
    "getUserDataFragile", "setUserDataFragile", "getSigningInfo", "setSigningInfo",
    "getTargetSdkVersion", "setTargetSdkVersion", "getVersionCodeMajor", "setVersionCodeMajor"
)

/** Standby words beside the previous audit set. (v0.1.396 standby audit). */
internal val GROOVY_STANDBY_WORDS = GROOVY_QUICKTILE_WORDS + setOf(
    "AppStandbyInfo", "StandbyBuckets", "ArchivedPackageInfo", "ArchivedActivityInfo",
    "UnarchivalState", "ArchiveCompatibilityParams", "UnusedAppRestrictionsConstants", "PackageManagerCompat",
    "UnusedAppRestrictionsBackportService", "UnusedAppRestrictionsBackportCallback", "AppHibernationService", "AppHibernationJobService",
    "setAppStandbyBucket", "requestArchive", "requestUnarchive", "installPackageArchived",
    "reportUnarchivalState", "reportUnarchivalStatus", "createGenericErrorState", "createInsufficientStorageState",
    "createNoConnectivityState", "createOkState", "createUserActionRequiredState", "isAppArchivable",
    "getArchivedPackage", "isArchived", "setArchiveCompatibility", "setEnableIconOverlay",
    "setEnableUnarchivalConfirmation", "getLauncherActivities", "setLauncherActivities", "getUnusedAppRestrictionsStatus",
    "createManageUnusedAppRestrictionsIntent", "isAutoRevokeWhitelisted", "setAutoRevokeWhitelisted", "isPermissionRevocationEnabled",
    "STANDBY_BUCKET_EXEMPTED", "ACTION_AUTO_REVOKE_PERMISSIONS", "ACTION_UNARCHIVE_PACKAGE", "EXTRA_UNARCHIVE_ALL_USERS",
    "EXTRA_UNARCHIVE_ID", "EXTRA_UNARCHIVE_PACKAGE_NAME", "EXTRA_UNARCHIVE_STATUS", "UNARCHIVAL_OK",
    "UNARCHIVAL_GENERIC_ERROR", "UNARCHIVAL_ERROR_USER_ACTION_NEEDED", "UNARCHIVAL_ERROR_INSUFFICIENT_STORAGE", "UNARCHIVAL_ERROR_NO_CONNECTIVITY",
    "UNARCHIVAL_ERROR_INSTALLER_DISABLED", "UNARCHIVAL_ERROR_INSTALLER_UNINSTALLED", "MATCH_ARCHIVED_PACKAGES", "DELETE_ARCHIVE",
    "ACTION_PERMISSION_REVOCATION_SETTINGS", "ACTION_UNUSED_APP_RESTRICTIONS_BACKPORT_CONNECTION", "FEATURE_NOT_AVAILABLE", "API_30_BACKPORT",
    "WHITELIST_AUTO_REVOKE_PERMISSIONS", "getComponentName", "getMonochromeIcon", "setMonochromeIcon",
    "getDefaultToDeviceProtectedStorage", "setDefaultToDeviceProtectedStorage", "getRequestLegacyExternalStorage", "setRequestLegacyExternalStorage",
    "getUserDataFragile", "setUserDataFragile", "getSigningInfo", "setSigningInfo",
    "getTargetSdkVersion", "setTargetSdkVersion", "getVersionCodeMajor", "setVersionCodeMajor"
)

/** Splash words beside the previous audit set. (v0.1.397 splash audit). */
internal val KOTLIN_SPLASH_WORDS = KOTLIN_STANDBY_WORDS + setOf(
    "SplashScreen", "SplashScreenViewProvider", "KeepOnScreenCondition", "OnExitAnimationListener",
    "Initializer", "FullyDrawnReporter", "FullyDrawnReporterOwner", "BaselineProfileRule",
    "StartupMode", "StartupTimingMetric", "CompilationMode", "MacrobenchmarkScope",
    "ProfileInstaller", "ProfileVerifier", "installSplashScreen", "getSplashScreen",
    "setKeepOnScreenCondition", "setOnExitAnimationListener", "clearOnExitAnimationListener", "onSplashScreenExit",
    "getIconView", "getIconAnimationStartMillis", "getIconAnimationDurationMillis", "getIconAnimationStart",
    "getIconAnimationDuration", "setSplashScreenTheme", "reportFullyDrawn", "discoverAndInitialize",
    "initializeComponent", "isEagerlyInitialized", "writeProfile", "registerForProfileWritten",
    "getCompilationStatus", "splashScreen", "iconView", "iconAnimationStartMillis",
    "iconAnimationDurationMillis", "windowSplashScreenBackground", "windowSplashScreenAnimatedIcon", "windowSplashScreenAnimationDuration",
    "windowSplashScreenIconBackgroundColor", "windowSplashScreenBrandingImage", "windowSplashScreenBehavior", "postSplashScreenTheme",
    "FrameTimingMetric", "MemoryUsageMetric", "PowerMetric", "TraceSectionMetric",
    "addReporter", "removeReporter", "isFullyDrawnReported", "fullyDrawnReported",
    "enableEdgeToEdge"
)

/** Splash words beside the previous audit set. (v0.1.397 splash audit). */
internal val JAVA_SPLASH_WORDS = JAVA_STANDBY_WORDS + setOf(
    "SplashScreen", "SplashScreenViewProvider", "KeepOnScreenCondition", "OnExitAnimationListener",
    "Initializer", "FullyDrawnReporter", "FullyDrawnReporterOwner", "BaselineProfileRule",
    "StartupMode", "StartupTimingMetric", "CompilationMode", "MacrobenchmarkScope",
    "ProfileInstaller", "ProfileVerifier", "installSplashScreen", "getSplashScreen",
    "setKeepOnScreenCondition", "setOnExitAnimationListener", "clearOnExitAnimationListener", "onSplashScreenExit",
    "getIconView", "getIconAnimationStartMillis", "getIconAnimationDurationMillis", "getIconAnimationStart",
    "getIconAnimationDuration", "setSplashScreenTheme", "reportFullyDrawn", "discoverAndInitialize",
    "initializeComponent", "isEagerlyInitialized", "writeProfile", "registerForProfileWritten",
    "getCompilationStatus", "splashScreen", "iconView", "iconAnimationStartMillis",
    "iconAnimationDurationMillis", "windowSplashScreenBackground", "windowSplashScreenAnimatedIcon", "windowSplashScreenAnimationDuration",
    "windowSplashScreenIconBackgroundColor", "windowSplashScreenBrandingImage", "windowSplashScreenBehavior", "postSplashScreenTheme",
    "FrameTimingMetric", "MemoryUsageMetric", "PowerMetric", "TraceSectionMetric",
    "addReporter", "removeReporter", "isFullyDrawnReported", "fullyDrawnReported",
    "enableEdgeToEdge"
)

/** Splash words beside the previous audit set. (v0.1.397 splash audit). */
internal val SCALA_SPLASH_WORDS = SCALA_STANDBY_WORDS + setOf(
    "SplashScreen", "SplashScreenViewProvider", "KeepOnScreenCondition", "OnExitAnimationListener",
    "Initializer", "FullyDrawnReporter", "FullyDrawnReporterOwner", "BaselineProfileRule",
    "StartupMode", "StartupTimingMetric", "CompilationMode", "MacrobenchmarkScope",
    "ProfileInstaller", "ProfileVerifier", "installSplashScreen", "getSplashScreen",
    "setKeepOnScreenCondition", "setOnExitAnimationListener", "clearOnExitAnimationListener", "onSplashScreenExit",
    "getIconView", "getIconAnimationStartMillis", "getIconAnimationDurationMillis", "getIconAnimationStart",
    "getIconAnimationDuration", "setSplashScreenTheme", "reportFullyDrawn", "discoverAndInitialize",
    "initializeComponent", "isEagerlyInitialized", "writeProfile", "registerForProfileWritten",
    "getCompilationStatus", "splashScreen", "iconView", "iconAnimationStartMillis",
    "iconAnimationDurationMillis", "windowSplashScreenBackground", "windowSplashScreenAnimatedIcon", "windowSplashScreenAnimationDuration",
    "windowSplashScreenIconBackgroundColor", "windowSplashScreenBrandingImage", "windowSplashScreenBehavior", "postSplashScreenTheme",
    "FrameTimingMetric", "MemoryUsageMetric", "PowerMetric", "TraceSectionMetric",
    "addReporter", "removeReporter", "isFullyDrawnReported", "fullyDrawnReported",
    "enableEdgeToEdge"
)

/** Splash words beside the previous audit set. (v0.1.397 splash audit). */
internal val GROOVY_SPLASH_WORDS = GROOVY_STANDBY_WORDS + setOf(
    "SplashScreen", "SplashScreenViewProvider", "KeepOnScreenCondition", "OnExitAnimationListener",
    "Initializer", "FullyDrawnReporter", "FullyDrawnReporterOwner", "BaselineProfileRule",
    "StartupMode", "StartupTimingMetric", "CompilationMode", "MacrobenchmarkScope",
    "ProfileInstaller", "ProfileVerifier", "installSplashScreen", "getSplashScreen",
    "setKeepOnScreenCondition", "setOnExitAnimationListener", "clearOnExitAnimationListener", "onSplashScreenExit",
    "getIconView", "getIconAnimationStartMillis", "getIconAnimationDurationMillis", "getIconAnimationStart",
    "getIconAnimationDuration", "setSplashScreenTheme", "reportFullyDrawn", "discoverAndInitialize",
    "initializeComponent", "isEagerlyInitialized", "writeProfile", "registerForProfileWritten",
    "getCompilationStatus", "splashScreen", "iconView", "iconAnimationStartMillis",
    "iconAnimationDurationMillis", "windowSplashScreenBackground", "windowSplashScreenAnimatedIcon", "windowSplashScreenAnimationDuration",
    "windowSplashScreenIconBackgroundColor", "windowSplashScreenBrandingImage", "windowSplashScreenBehavior", "postSplashScreenTheme",
    "FrameTimingMetric", "MemoryUsageMetric", "PowerMetric", "TraceSectionMetric",
    "addReporter", "removeReporter", "isFullyDrawnReported", "fullyDrawnReported",
    "enableEdgeToEdge"
)

/** Back gesture words beside the previous audit set. (v0.1.398 backgesture audit). */
internal val KOTLIN_BACKGESTURE_WORDS = KOTLIN_SPLASH_WORDS + setOf(
    "OnBackInvokedDispatcher", "OnBackPressedDispatcher", "OnBackPressedCallback", "BackEventCompat",
    "BackEvent", "PredictiveBackHandler", "BackHandler", "OnBackPressedDispatcherOwner",
    "ViewTreeOnBackPressedDispatcherOwner", "LocalOnBackPressedDispatcherOwner", "enableOnBackInvokedCallback", "onBackInvoked",
    "onBackStarted", "onBackProgressed", "onBackCancelled", "handleOnBackPressed",
    "getOnBackInvokedDispatcher", "getOnBackPressedDispatcher", "registerOnBackInvokedCallback", "unregisterOnBackInvokedCallback",
    "hasEnabledCallbacks", "PRIORITY_DEFAULT", "PRIORITY_OVERLAY", "getTouchX",
    "getTouchY", "getProgress", "getSwipeEdge", "touchX",
    "touchY", "swipeEdge", "popBackStack", "popBackStackImmediate",
    "getBackStackEntryCount", "BackStackEntry"
)

/** Back gesture words beside the previous audit set. (v0.1.398 backgesture audit). */
internal val JAVA_BACKGESTURE_WORDS = JAVA_SPLASH_WORDS + setOf(
    "OnBackInvokedDispatcher", "OnBackPressedDispatcher", "OnBackPressedCallback", "BackEventCompat",
    "BackEvent", "PredictiveBackHandler", "BackHandler", "OnBackPressedDispatcherOwner",
    "ViewTreeOnBackPressedDispatcherOwner", "LocalOnBackPressedDispatcherOwner", "enableOnBackInvokedCallback", "onBackInvoked",
    "onBackStarted", "onBackProgressed", "onBackCancelled", "handleOnBackPressed",
    "getOnBackInvokedDispatcher", "getOnBackPressedDispatcher", "registerOnBackInvokedCallback", "unregisterOnBackInvokedCallback",
    "hasEnabledCallbacks", "PRIORITY_DEFAULT", "PRIORITY_OVERLAY", "getTouchX",
    "getTouchY", "getProgress", "getSwipeEdge", "touchX",
    "touchY", "swipeEdge", "popBackStack", "popBackStackImmediate",
    "getBackStackEntryCount", "BackStackEntry"
)

/** Back gesture words beside the previous audit set. (v0.1.398 backgesture audit). */
internal val SCALA_BACKGESTURE_WORDS = SCALA_SPLASH_WORDS + setOf(
    "OnBackInvokedDispatcher", "OnBackPressedDispatcher", "OnBackPressedCallback", "BackEventCompat",
    "BackEvent", "PredictiveBackHandler", "BackHandler", "OnBackPressedDispatcherOwner",
    "ViewTreeOnBackPressedDispatcherOwner", "LocalOnBackPressedDispatcherOwner", "enableOnBackInvokedCallback", "onBackInvoked",
    "onBackStarted", "onBackProgressed", "onBackCancelled", "handleOnBackPressed",
    "getOnBackInvokedDispatcher", "getOnBackPressedDispatcher", "registerOnBackInvokedCallback", "unregisterOnBackInvokedCallback",
    "hasEnabledCallbacks", "PRIORITY_DEFAULT", "PRIORITY_OVERLAY", "getTouchX",
    "getTouchY", "getProgress", "getSwipeEdge", "touchX",
    "touchY", "swipeEdge", "popBackStack", "popBackStackImmediate",
    "getBackStackEntryCount", "BackStackEntry"
)

/** Back gesture words beside the previous audit set. (v0.1.398 backgesture audit). */
internal val GROOVY_BACKGESTURE_WORDS = GROOVY_SPLASH_WORDS + setOf(
    "OnBackInvokedDispatcher", "OnBackPressedDispatcher", "OnBackPressedCallback", "BackEventCompat",
    "BackEvent", "PredictiveBackHandler", "BackHandler", "OnBackPressedDispatcherOwner",
    "ViewTreeOnBackPressedDispatcherOwner", "LocalOnBackPressedDispatcherOwner", "enableOnBackInvokedCallback", "onBackInvoked",
    "onBackStarted", "onBackProgressed", "onBackCancelled", "handleOnBackPressed",
    "getOnBackInvokedDispatcher", "getOnBackPressedDispatcher", "registerOnBackInvokedCallback", "unregisterOnBackInvokedCallback",
    "hasEnabledCallbacks", "PRIORITY_DEFAULT", "PRIORITY_OVERLAY", "getTouchX",
    "getTouchY", "getProgress", "getSwipeEdge", "touchX",
    "touchY", "swipeEdge", "popBackStack", "popBackStackImmediate",
    "getBackStackEntryCount", "BackStackEntry"
)

/** App locale words beside the previous audit set. (v0.1.399 applocale audit). */
internal val KOTLIN_APPLOCALE_WORDS = KOTLIN_BACKGESTURE_WORDS + setOf(
    "AppLocalesMetadataHolderService", "getOverrideLocaleConfig", "setOverrideLocaleConfig", "getSupportedLocales",
    "getDefaultLocale", "autoStoreLocales", "localeConfig", "forLanguageTags",
    "toLanguageTags", "getEmptyLocaleList", "getAdjustedDefault", "getFirstMatch",
    "applicationLocales", "systemLocales", "supportedLocales", "defaultLocale",
    "overrideLocaleConfig", "LOCALE_SERVICE", "ACTION_LOCALE_CHANGED", "setLocale"
)

/** App locale words beside the previous audit set. (v0.1.399 applocale audit). */
internal val JAVA_APPLOCALE_WORDS = JAVA_BACKGESTURE_WORDS + setOf(
    "AppLocalesMetadataHolderService", "getOverrideLocaleConfig", "setOverrideLocaleConfig", "getSupportedLocales",
    "getDefaultLocale", "autoStoreLocales", "localeConfig", "forLanguageTags",
    "toLanguageTags", "getEmptyLocaleList", "getAdjustedDefault", "getFirstMatch",
    "applicationLocales", "systemLocales", "supportedLocales", "defaultLocale",
    "overrideLocaleConfig", "LOCALE_SERVICE", "ACTION_LOCALE_CHANGED", "setLocale"
)

/** App locale words beside the previous audit set. (v0.1.399 applocale audit). */
internal val SCALA_APPLOCALE_WORDS = SCALA_BACKGESTURE_WORDS + setOf(
    "AppLocalesMetadataHolderService", "getOverrideLocaleConfig", "setOverrideLocaleConfig", "getSupportedLocales",
    "getDefaultLocale", "autoStoreLocales", "localeConfig", "forLanguageTags",
    "toLanguageTags", "getEmptyLocaleList", "getAdjustedDefault", "getFirstMatch",
    "applicationLocales", "systemLocales", "supportedLocales", "defaultLocale",
    "overrideLocaleConfig", "LOCALE_SERVICE", "ACTION_LOCALE_CHANGED", "setLocale"
)

/** App locale words beside the previous audit set. (v0.1.399 applocale audit). */
internal val GROOVY_APPLOCALE_WORDS = GROOVY_BACKGESTURE_WORDS + setOf(
    "AppLocalesMetadataHolderService", "getOverrideLocaleConfig", "setOverrideLocaleConfig", "getSupportedLocales",
    "getDefaultLocale", "autoStoreLocales", "localeConfig", "forLanguageTags",
    "toLanguageTags", "getEmptyLocaleList", "getAdjustedDefault", "getFirstMatch",
    "applicationLocales", "systemLocales", "supportedLocales", "defaultLocale",
    "overrideLocaleConfig", "LOCALE_SERVICE", "ACTION_LOCALE_CHANGED", "setLocale"
)

/** Photo picker words beside the previous audit set. (v0.1.400 photopicker audit). */
internal val KOTLIN_PHOTOPICKER_WORDS = KOTLIN_APPLOCALE_WORDS + setOf(
    "READ_MEDIA_VISUAL_USER_SELECTED", "READ_MEDIA_IMAGES", "READ_MEDIA_VIDEO", "isPhotoPickerAvailable",
    "ACTION_PICK_IMAGES", "EXTRA_PICK_IMAGES_MAX", "EXTRA_PICK_IMAGES_IN_ORDER", "EXTRA_PICK_IMAGES_LAUNCH_TAB",
    "EXTRA_PICK_IMAGES_ACCENT_COLOR", "PICK_IMAGES_TAB_ALBUMS", "PICK_IMAGES_TAB_IMAGES", "EXTRA_MEDIA_CAPABILITIES",
    "ApplicationMediaCapabilities", "PickerMediaColumns", "getPickImagesMaxLimit", "DefaultTab",
    "PhotosTab", "AlbumsTab", "MediaCapabilities", "setMediaType",
    "setOrderedSelection", "setDefaultTab", "setAccentColor", "getMaxItems",
    "isOrderedSelection", "getMediaType", "getDefaultTab", "ACTION_SYSTEM_FALLBACK_PICK_IMAGES",
    "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_IN_ORDER", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_LAUNCH_TAB", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_ACCENT_COLOR",
    "setMediaCapabilitiesForTranscoding", "getMediaCapabilitiesForTranscoding", "isCustomAccentColorApplied", "getAccentColor",
    "EXTRA_PICKER_PRE_SELECTION_URIS", "EXTRA_PICK_IMAGES_HIGHLIGHT_ALBUM", "HighlightAlbumParams", "setHighlightAlbumParams",
    "QUERY_ARG_LATEST_SELECTION_ONLY"
)

/** Photo picker words beside the previous audit set. (v0.1.400 photopicker audit). */
internal val JAVA_PHOTOPICKER_WORDS = JAVA_APPLOCALE_WORDS + setOf(
    "READ_MEDIA_VISUAL_USER_SELECTED", "READ_MEDIA_IMAGES", "READ_MEDIA_VIDEO", "isPhotoPickerAvailable",
    "ACTION_PICK_IMAGES", "EXTRA_PICK_IMAGES_MAX", "EXTRA_PICK_IMAGES_IN_ORDER", "EXTRA_PICK_IMAGES_LAUNCH_TAB",
    "EXTRA_PICK_IMAGES_ACCENT_COLOR", "PICK_IMAGES_TAB_ALBUMS", "PICK_IMAGES_TAB_IMAGES", "EXTRA_MEDIA_CAPABILITIES",
    "ApplicationMediaCapabilities", "PickerMediaColumns", "getPickImagesMaxLimit", "DefaultTab",
    "PhotosTab", "AlbumsTab", "MediaCapabilities", "setMediaType",
    "setOrderedSelection", "setDefaultTab", "setAccentColor", "getMaxItems",
    "isOrderedSelection", "getMediaType", "getDefaultTab", "ACTION_SYSTEM_FALLBACK_PICK_IMAGES",
    "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_IN_ORDER", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_LAUNCH_TAB", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_ACCENT_COLOR",
    "setMediaCapabilitiesForTranscoding", "getMediaCapabilitiesForTranscoding", "isCustomAccentColorApplied", "getAccentColor",
    "EXTRA_PICKER_PRE_SELECTION_URIS", "EXTRA_PICK_IMAGES_HIGHLIGHT_ALBUM", "HighlightAlbumParams", "setHighlightAlbumParams",
    "QUERY_ARG_LATEST_SELECTION_ONLY"
)

/** Photo picker words beside the previous audit set. (v0.1.400 photopicker audit). */
internal val SCALA_PHOTOPICKER_WORDS = SCALA_APPLOCALE_WORDS + setOf(
    "READ_MEDIA_VISUAL_USER_SELECTED", "READ_MEDIA_IMAGES", "READ_MEDIA_VIDEO", "isPhotoPickerAvailable",
    "ACTION_PICK_IMAGES", "EXTRA_PICK_IMAGES_MAX", "EXTRA_PICK_IMAGES_IN_ORDER", "EXTRA_PICK_IMAGES_LAUNCH_TAB",
    "EXTRA_PICK_IMAGES_ACCENT_COLOR", "PICK_IMAGES_TAB_ALBUMS", "PICK_IMAGES_TAB_IMAGES", "EXTRA_MEDIA_CAPABILITIES",
    "ApplicationMediaCapabilities", "PickerMediaColumns", "getPickImagesMaxLimit", "DefaultTab",
    "PhotosTab", "AlbumsTab", "MediaCapabilities", "setMediaType",
    "setOrderedSelection", "setDefaultTab", "setAccentColor", "getMaxItems",
    "isOrderedSelection", "getMediaType", "getDefaultTab", "ACTION_SYSTEM_FALLBACK_PICK_IMAGES",
    "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_IN_ORDER", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_LAUNCH_TAB", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_ACCENT_COLOR",
    "setMediaCapabilitiesForTranscoding", "getMediaCapabilitiesForTranscoding", "isCustomAccentColorApplied", "getAccentColor",
    "EXTRA_PICKER_PRE_SELECTION_URIS", "EXTRA_PICK_IMAGES_HIGHLIGHT_ALBUM", "HighlightAlbumParams", "setHighlightAlbumParams",
    "QUERY_ARG_LATEST_SELECTION_ONLY"
)

/** Photo picker words beside the previous audit set. (v0.1.400 photopicker audit). */
internal val GROOVY_PHOTOPICKER_WORDS = GROOVY_APPLOCALE_WORDS + setOf(
    "READ_MEDIA_VISUAL_USER_SELECTED", "READ_MEDIA_IMAGES", "READ_MEDIA_VIDEO", "isPhotoPickerAvailable",
    "ACTION_PICK_IMAGES", "EXTRA_PICK_IMAGES_MAX", "EXTRA_PICK_IMAGES_IN_ORDER", "EXTRA_PICK_IMAGES_LAUNCH_TAB",
    "EXTRA_PICK_IMAGES_ACCENT_COLOR", "PICK_IMAGES_TAB_ALBUMS", "PICK_IMAGES_TAB_IMAGES", "EXTRA_MEDIA_CAPABILITIES",
    "ApplicationMediaCapabilities", "PickerMediaColumns", "getPickImagesMaxLimit", "DefaultTab",
    "PhotosTab", "AlbumsTab", "MediaCapabilities", "setMediaType",
    "setOrderedSelection", "setDefaultTab", "setAccentColor", "getMaxItems",
    "isOrderedSelection", "getMediaType", "getDefaultTab", "ACTION_SYSTEM_FALLBACK_PICK_IMAGES",
    "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_MAX", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_IN_ORDER", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_LAUNCH_TAB", "EXTRA_SYSTEM_FALLBACK_PICK_IMAGES_ACCENT_COLOR",
    "setMediaCapabilitiesForTranscoding", "getMediaCapabilitiesForTranscoding", "isCustomAccentColorApplied", "getAccentColor",
    "EXTRA_PICKER_PRE_SELECTION_URIS", "EXTRA_PICK_IMAGES_HIGHLIGHT_ALBUM", "HighlightAlbumParams", "setHighlightAlbumParams",
    "QUERY_ARG_LATEST_SELECTION_ONLY"
)

/** Lock task words beside the previous audit set. (v0.1.401 locktask audit). */
internal val KOTLIN_LOCKTASK_WORDS = KOTLIN_PHOTOPICKER_WORDS + setOf(
    "onLockTaskModeEntering", "onLockTaskModeExiting", "ACTION_LOCK_TASK_ENTERING", "ACTION_LOCK_TASK_EXITING",
    "EXTRA_LOCK_TASK_PACKAGE", "getLockTaskModeState", "lockTaskModeState", "setLockTaskEnabled",
    "getLockTaskMode", "lockTaskMode", "lockTaskLaunchMode", "LOCK_TASK_LAUNCH_MODE_DEFAULT",
    "LOCK_TASK_LAUNCH_MODE_NEVER", "LOCK_TASK_LAUNCH_MODE_ALWAYS", "LOCK_TASK_LAUNCH_MODE_IF_WHITELISTED", "LOCK_TASK_LAUNCH_MODE_IF_ALLOWLISTED",
    "if_whitelisted", "DISALLOW_CREATE_WINDOWS", "DISALLOW_FACTORY_RESET", "DISALLOW_SAFE_BOOT",
    "DISALLOW_MOUNT_PHYSICAL_MEDIA", "DISALLOW_ADJUST_VOLUME", "DISALLOW_SYSTEM_ERROR_DIALOGS", "addUserRestriction",
    "addPersistentPreferredActivity", "clearPackagePersistentPreferredActivities", "DevicePolicyIdentifiers", "LOCK_TASK_POLICY",
    "MANAGE_DEVICE_POLICY_LOCK_TASK"
)

/** Lock task words beside the previous audit set. (v0.1.401 locktask audit). */
internal val JAVA_LOCKTASK_WORDS = JAVA_PHOTOPICKER_WORDS + setOf(
    "onLockTaskModeEntering", "onLockTaskModeExiting", "ACTION_LOCK_TASK_ENTERING", "ACTION_LOCK_TASK_EXITING",
    "EXTRA_LOCK_TASK_PACKAGE", "getLockTaskModeState", "lockTaskModeState", "setLockTaskEnabled",
    "getLockTaskMode", "lockTaskMode", "lockTaskLaunchMode", "LOCK_TASK_LAUNCH_MODE_DEFAULT",
    "LOCK_TASK_LAUNCH_MODE_NEVER", "LOCK_TASK_LAUNCH_MODE_ALWAYS", "LOCK_TASK_LAUNCH_MODE_IF_WHITELISTED", "LOCK_TASK_LAUNCH_MODE_IF_ALLOWLISTED",
    "if_whitelisted", "DISALLOW_CREATE_WINDOWS", "DISALLOW_FACTORY_RESET", "DISALLOW_SAFE_BOOT",
    "DISALLOW_MOUNT_PHYSICAL_MEDIA", "DISALLOW_ADJUST_VOLUME", "DISALLOW_SYSTEM_ERROR_DIALOGS", "addUserRestriction",
    "addPersistentPreferredActivity", "clearPackagePersistentPreferredActivities", "DevicePolicyIdentifiers", "LOCK_TASK_POLICY",
    "MANAGE_DEVICE_POLICY_LOCK_TASK"
)

/** Lock task words beside the previous audit set. (v0.1.401 locktask audit). */
internal val SCALA_LOCKTASK_WORDS = SCALA_PHOTOPICKER_WORDS + setOf(
    "onLockTaskModeEntering", "onLockTaskModeExiting", "ACTION_LOCK_TASK_ENTERING", "ACTION_LOCK_TASK_EXITING",
    "EXTRA_LOCK_TASK_PACKAGE", "getLockTaskModeState", "lockTaskModeState", "setLockTaskEnabled",
    "getLockTaskMode", "lockTaskMode", "lockTaskLaunchMode", "LOCK_TASK_LAUNCH_MODE_DEFAULT",
    "LOCK_TASK_LAUNCH_MODE_NEVER", "LOCK_TASK_LAUNCH_MODE_ALWAYS", "LOCK_TASK_LAUNCH_MODE_IF_WHITELISTED", "LOCK_TASK_LAUNCH_MODE_IF_ALLOWLISTED",
    "if_whitelisted", "DISALLOW_CREATE_WINDOWS", "DISALLOW_FACTORY_RESET", "DISALLOW_SAFE_BOOT",
    "DISALLOW_MOUNT_PHYSICAL_MEDIA", "DISALLOW_ADJUST_VOLUME", "DISALLOW_SYSTEM_ERROR_DIALOGS", "addUserRestriction",
    "addPersistentPreferredActivity", "clearPackagePersistentPreferredActivities", "DevicePolicyIdentifiers", "LOCK_TASK_POLICY",
    "MANAGE_DEVICE_POLICY_LOCK_TASK"
)

/** Lock task words beside the previous audit set. (v0.1.401 locktask audit). */
internal val GROOVY_LOCKTASK_WORDS = GROOVY_PHOTOPICKER_WORDS + setOf(
    "onLockTaskModeEntering", "onLockTaskModeExiting", "ACTION_LOCK_TASK_ENTERING", "ACTION_LOCK_TASK_EXITING",
    "EXTRA_LOCK_TASK_PACKAGE", "getLockTaskModeState", "lockTaskModeState", "setLockTaskEnabled",
    "getLockTaskMode", "lockTaskMode", "lockTaskLaunchMode", "LOCK_TASK_LAUNCH_MODE_DEFAULT",
    "LOCK_TASK_LAUNCH_MODE_NEVER", "LOCK_TASK_LAUNCH_MODE_ALWAYS", "LOCK_TASK_LAUNCH_MODE_IF_WHITELISTED", "LOCK_TASK_LAUNCH_MODE_IF_ALLOWLISTED",
    "if_whitelisted", "DISALLOW_CREATE_WINDOWS", "DISALLOW_FACTORY_RESET", "DISALLOW_SAFE_BOOT",
    "DISALLOW_MOUNT_PHYSICAL_MEDIA", "DISALLOW_ADJUST_VOLUME", "DISALLOW_SYSTEM_ERROR_DIALOGS", "addUserRestriction",
    "addPersistentPreferredActivity", "clearPackagePersistentPreferredActivities", "DevicePolicyIdentifiers", "LOCK_TASK_POLICY",
    "MANAGE_DEVICE_POLICY_LOCK_TASK"
)

/** Uwb words beside the previous audit set. (v0.1.402 uwb audit). */
internal val KOTLIN_UWB_WORDS = KOTLIN_LOCKTASK_WORDS + setOf(
    "UwbManager", "RangingSession", "RangingParameters", "RangingPosition",
    "RangingMeasurement", "RangingResultPosition", "RangingResultPeerDisconnected", "RangingResultFailure",
    "RangingResultInitialized", "RangingCapabilities", "RangingControleeParameters", "UwbAddress",
    "UwbComplexChannel", "UwbDevice", "UwbRangeDataNtfConfig", "UwbClientSessionScope",
    "UwbControleeSessionScope", "UwbControllerSessionScope", "UwbAvailabilityCallback", "SensorFusionParameters",
    "SensorFusionResult", "UwbRangingParams", "RangingManager", "RangingDevice",
    "RangingData", "RangingPreference", "RangingConfig", "SessionConfig",
    "SensorFusionParams", "DataNotificationConfig", "OobInitiatorRangingConfig", "RawInitiatorRangingConfig",
    "UwbRangingCapabilities", "AdapterStateCallback", "RangingCapabilitiesCallback", "UwbRangingParameters",
    "RangingSessionCallback", "UwbAvailabilityObserver", "UwbStatusCodes", "controllerSessionScope",
    "controleeSessionScope", "clientSessionScope", "prepareSession", "localAddress",
    "uwbComplexChannel", "getLocalAddress", "getRangingCapabilities", "reconfigureRangeDataNtf",
    "createForAddress", "createRangingSession", "registerCapabilitiesCallback", "unregisterCapabilitiesCallback",
    "registerAdapterStateCallback", "unregisterAdapterStateCallback", "openRangingSession", "getSpecificationInfo",
    "startRanging", "stopRanging", "rangingResultsFlowable", "CONFIG_UNICAST_DS_TWR",
    "CONFIG_MULTICAST_DS_TWR", "CONFIG_PROVISIONED_UNICAST_DS_TWR", "CONFIG_PROVISIONED_MULTICAST_DS_TWR", "CONFIG_PROVISIONED_INDIVIDUAL_MULTICAST_DS_TWR",
    "CONFIG_PROVISIONED_UNICAST_DS_TWR_VERY_FAST", "RANGING_UPDATE_RATE_AUTOMATIC", "RANGING_UPDATE_RATE_FREQUENT", "RANGING_UPDATE_RATE_INFREQUENT",
    "SESSION_ID_UNSET", "SUB_SESSION_UNDEFINED", "FEATURE_UWB", "UWB_RANGING",
    "UWB_SERVICE", "DEVICE_ROLE_INITIATOR", "DEVICE_ROLE_RESPONDER", "RANGING_SESSION_OOB",
    "RANGING_SESSION_RAW", "uwbConfigType", "sessionKeyInfo", "subSessionKeyInfo",
    "complexChannel", "peerDevices", "updateRateType", "uwbRangeDataNtfConfig",
    "slotDurationMillis", "isAoaDisabled", "preambleIndex"
)

/** Uwb words beside the previous audit set. (v0.1.402 uwb audit). */
internal val JAVA_UWB_WORDS = JAVA_LOCKTASK_WORDS + setOf(
    "UwbManager", "RangingSession", "RangingParameters", "RangingPosition",
    "RangingMeasurement", "RangingResultPosition", "RangingResultPeerDisconnected", "RangingResultFailure",
    "RangingResultInitialized", "RangingCapabilities", "RangingControleeParameters", "UwbAddress",
    "UwbComplexChannel", "UwbDevice", "UwbRangeDataNtfConfig", "UwbClientSessionScope",
    "UwbControleeSessionScope", "UwbControllerSessionScope", "UwbAvailabilityCallback", "SensorFusionParameters",
    "SensorFusionResult", "UwbRangingParams", "RangingManager", "RangingDevice",
    "RangingData", "RangingPreference", "RangingConfig", "SessionConfig",
    "SensorFusionParams", "DataNotificationConfig", "OobInitiatorRangingConfig", "RawInitiatorRangingConfig",
    "UwbRangingCapabilities", "AdapterStateCallback", "RangingCapabilitiesCallback", "UwbRangingParameters",
    "RangingSessionCallback", "UwbAvailabilityObserver", "UwbStatusCodes", "controllerSessionScope",
    "controleeSessionScope", "clientSessionScope", "prepareSession", "localAddress",
    "uwbComplexChannel", "getLocalAddress", "getRangingCapabilities", "reconfigureRangeDataNtf",
    "createForAddress", "createRangingSession", "registerCapabilitiesCallback", "unregisterCapabilitiesCallback",
    "registerAdapterStateCallback", "unregisterAdapterStateCallback", "openRangingSession", "getSpecificationInfo",
    "startRanging", "stopRanging", "rangingResultsFlowable", "CONFIG_UNICAST_DS_TWR",
    "CONFIG_MULTICAST_DS_TWR", "CONFIG_PROVISIONED_UNICAST_DS_TWR", "CONFIG_PROVISIONED_MULTICAST_DS_TWR", "CONFIG_PROVISIONED_INDIVIDUAL_MULTICAST_DS_TWR",
    "CONFIG_PROVISIONED_UNICAST_DS_TWR_VERY_FAST", "RANGING_UPDATE_RATE_AUTOMATIC", "RANGING_UPDATE_RATE_FREQUENT", "RANGING_UPDATE_RATE_INFREQUENT",
    "SESSION_ID_UNSET", "SUB_SESSION_UNDEFINED", "FEATURE_UWB", "UWB_RANGING",
    "UWB_SERVICE", "DEVICE_ROLE_INITIATOR", "DEVICE_ROLE_RESPONDER", "RANGING_SESSION_OOB",
    "RANGING_SESSION_RAW", "uwbConfigType", "sessionKeyInfo", "subSessionKeyInfo",
    "complexChannel", "peerDevices", "updateRateType", "uwbRangeDataNtfConfig",
    "slotDurationMillis", "isAoaDisabled", "preambleIndex"
)

/** Uwb words beside the previous audit set. (v0.1.402 uwb audit). */
internal val SCALA_UWB_WORDS = SCALA_LOCKTASK_WORDS + setOf(
    "UwbManager", "RangingSession", "RangingParameters", "RangingPosition",
    "RangingMeasurement", "RangingResultPosition", "RangingResultPeerDisconnected", "RangingResultFailure",
    "RangingResultInitialized", "RangingCapabilities", "RangingControleeParameters", "UwbAddress",
    "UwbComplexChannel", "UwbDevice", "UwbRangeDataNtfConfig", "UwbClientSessionScope",
    "UwbControleeSessionScope", "UwbControllerSessionScope", "UwbAvailabilityCallback", "SensorFusionParameters",
    "SensorFusionResult", "UwbRangingParams", "RangingManager", "RangingDevice",
    "RangingData", "RangingPreference", "RangingConfig", "SessionConfig",
    "SensorFusionParams", "DataNotificationConfig", "OobInitiatorRangingConfig", "RawInitiatorRangingConfig",
    "UwbRangingCapabilities", "AdapterStateCallback", "RangingCapabilitiesCallback", "UwbRangingParameters",
    "RangingSessionCallback", "UwbAvailabilityObserver", "UwbStatusCodes", "controllerSessionScope",
    "controleeSessionScope", "clientSessionScope", "prepareSession", "localAddress",
    "uwbComplexChannel", "getLocalAddress", "getRangingCapabilities", "reconfigureRangeDataNtf",
    "createForAddress", "createRangingSession", "registerCapabilitiesCallback", "unregisterCapabilitiesCallback",
    "registerAdapterStateCallback", "unregisterAdapterStateCallback", "openRangingSession", "getSpecificationInfo",
    "startRanging", "stopRanging", "rangingResultsFlowable", "CONFIG_UNICAST_DS_TWR",
    "CONFIG_MULTICAST_DS_TWR", "CONFIG_PROVISIONED_UNICAST_DS_TWR", "CONFIG_PROVISIONED_MULTICAST_DS_TWR", "CONFIG_PROVISIONED_INDIVIDUAL_MULTICAST_DS_TWR",
    "CONFIG_PROVISIONED_UNICAST_DS_TWR_VERY_FAST", "RANGING_UPDATE_RATE_AUTOMATIC", "RANGING_UPDATE_RATE_FREQUENT", "RANGING_UPDATE_RATE_INFREQUENT",
    "SESSION_ID_UNSET", "SUB_SESSION_UNDEFINED", "FEATURE_UWB", "UWB_RANGING",
    "UWB_SERVICE", "DEVICE_ROLE_INITIATOR", "DEVICE_ROLE_RESPONDER", "RANGING_SESSION_OOB",
    "RANGING_SESSION_RAW", "uwbConfigType", "sessionKeyInfo", "subSessionKeyInfo",
    "complexChannel", "peerDevices", "updateRateType", "uwbRangeDataNtfConfig",
    "slotDurationMillis", "isAoaDisabled", "preambleIndex"
)

/** Uwb words beside the previous audit set. (v0.1.402 uwb audit). */
internal val GROOVY_UWB_WORDS = GROOVY_LOCKTASK_WORDS + setOf(
    "UwbManager", "RangingSession", "RangingParameters", "RangingPosition",
    "RangingMeasurement", "RangingResultPosition", "RangingResultPeerDisconnected", "RangingResultFailure",
    "RangingResultInitialized", "RangingCapabilities", "RangingControleeParameters", "UwbAddress",
    "UwbComplexChannel", "UwbDevice", "UwbRangeDataNtfConfig", "UwbClientSessionScope",
    "UwbControleeSessionScope", "UwbControllerSessionScope", "UwbAvailabilityCallback", "SensorFusionParameters",
    "SensorFusionResult", "UwbRangingParams", "RangingManager", "RangingDevice",
    "RangingData", "RangingPreference", "RangingConfig", "SessionConfig",
    "SensorFusionParams", "DataNotificationConfig", "OobInitiatorRangingConfig", "RawInitiatorRangingConfig",
    "UwbRangingCapabilities", "AdapterStateCallback", "RangingCapabilitiesCallback", "UwbRangingParameters",
    "RangingSessionCallback", "UwbAvailabilityObserver", "UwbStatusCodes", "controllerSessionScope",
    "controleeSessionScope", "clientSessionScope", "prepareSession", "localAddress",
    "uwbComplexChannel", "getLocalAddress", "getRangingCapabilities", "reconfigureRangeDataNtf",
    "createForAddress", "createRangingSession", "registerCapabilitiesCallback", "unregisterCapabilitiesCallback",
    "registerAdapterStateCallback", "unregisterAdapterStateCallback", "openRangingSession", "getSpecificationInfo",
    "startRanging", "stopRanging", "rangingResultsFlowable", "CONFIG_UNICAST_DS_TWR",
    "CONFIG_MULTICAST_DS_TWR", "CONFIG_PROVISIONED_UNICAST_DS_TWR", "CONFIG_PROVISIONED_MULTICAST_DS_TWR", "CONFIG_PROVISIONED_INDIVIDUAL_MULTICAST_DS_TWR",
    "CONFIG_PROVISIONED_UNICAST_DS_TWR_VERY_FAST", "RANGING_UPDATE_RATE_AUTOMATIC", "RANGING_UPDATE_RATE_FREQUENT", "RANGING_UPDATE_RATE_INFREQUENT",
    "SESSION_ID_UNSET", "SUB_SESSION_UNDEFINED", "FEATURE_UWB", "UWB_RANGING",
    "UWB_SERVICE", "DEVICE_ROLE_INITIATOR", "DEVICE_ROLE_RESPONDER", "RANGING_SESSION_OOB",
    "RANGING_SESSION_RAW", "uwbConfigType", "sessionKeyInfo", "subSessionKeyInfo",
    "complexChannel", "peerDevices", "updateRateType", "uwbRangeDataNtfConfig",
    "slotDurationMillis", "isAoaDisabled", "preambleIndex"
)

/** WifiAware words beside the previous audit set. (v0.1.403 wifiaware audit). */
internal val KOTLIN_WIFIAWARE_WORDS = KOTLIN_UWB_WORDS + setOf(
    "PublishConfig", "SubscribeConfig", "DiscoverySession", "DiscoverySessionCallback",
    "AttachCallback", "IdentityChangedListener", "WifiAwareNetworkSpecifier", "AwareResources",
    "onAttached", "onAttachFailed", "onIdentityChanged", "onPublishStarted",
    "onSubscribeStarted", "onSessionConfigFailed", "onSessionConfigUpdated", "onSessionTerminated",
    "onMessageSendFailed", "onMessageSendSucceeded", "onServiceDiscovered", "onServiceDiscoveredWithinRange",
    "onServiceLost", "updatePublish", "updateSubscribe", "createNetworkSpecifierOpen",
    "createNetworkSpecifierPassphrase", "getAvailableAwareResources", "getCharacteristics", "isDeviceAttached",
    "isInstantCommunicationModeEnabled", "setInstantCommunicationModeEnabled", "setServiceName", "setServiceSpecificInfo",
    "setMatchFilter", "setRangingEnabled", "setTerminateNotificationEnabled", "setMinDistanceMm",
    "setMaxDistanceMm", "setPskPassphrase", "setTransportProtocol", "setChannelFrequencyInMhz",
    "getServiceSpecificInfo", "getMatchFilter", "getMinDistanceMm", "getMaxDistanceMm",
    "createTxtRecordMap", "createTxtRecordTlvBuffer", "initiatePairingRequest", "acceptPairingRequest",
    "getPairedDevices", "removePairedDevice", "resetPairedDevices", "setOpportunisticModeEnabled",
    "isOpportunisticModeEnabled", "isSetChannelOnDataPathSupported", "getMaxServiceNameLength", "getMaxServiceSpecificInfoLength",
    "getMaxMatchFilterLength", "getSupportedCipherSuites", "ACTION_WIFI_AWARE_STATE_CHANGED", "ACTION_WIFI_AWARE_RESOURCE_CHANGED",
    "EXTRA_AWARE_RESOURCES", "WIFI_AWARE_DATA_PATH_ROLE_INITIATOR", "WIFI_AWARE_DATA_PATH_ROLE_RESPONDER", "WIFI_AWARE_DISCOVERY_LOST_REASON_PEER_NOT_VISIBLE",
    "WIFI_AWARE_DISCOVERY_LOST_REASON_UNKNOWN", "FEATURE_WIFI_AWARE", "WIFI_AWARE_SERVICE", "PUBLISH_TYPE_UNSOLICITED",
    "PUBLISH_TYPE_SOLICITED", "SUBSCRIBE_TYPE_PASSIVE", "SUBSCRIBE_TYPE_ACTIVE", "serviceName",
    "serviceSpecificInfo", "matchFilter", "rangingEnabled", "terminateNotificationEnabled",
    "minDistanceMm", "maxDistanceMm", "instantCommunicationModeEnabled"
)

/** WifiAware words beside the previous audit set. (v0.1.403 wifiaware audit). */
internal val JAVA_WIFIAWARE_WORDS = JAVA_UWB_WORDS + setOf(
    "PublishConfig", "SubscribeConfig", "DiscoverySession", "DiscoverySessionCallback",
    "AttachCallback", "IdentityChangedListener", "WifiAwareNetworkSpecifier", "AwareResources",
    "onAttached", "onAttachFailed", "onIdentityChanged", "onPublishStarted",
    "onSubscribeStarted", "onSessionConfigFailed", "onSessionConfigUpdated", "onSessionTerminated",
    "onMessageSendFailed", "onMessageSendSucceeded", "onServiceDiscovered", "onServiceDiscoveredWithinRange",
    "onServiceLost", "updatePublish", "updateSubscribe", "createNetworkSpecifierOpen",
    "createNetworkSpecifierPassphrase", "getAvailableAwareResources", "getCharacteristics", "isDeviceAttached",
    "isInstantCommunicationModeEnabled", "setInstantCommunicationModeEnabled", "setServiceName", "setServiceSpecificInfo",
    "setMatchFilter", "setRangingEnabled", "setTerminateNotificationEnabled", "setMinDistanceMm",
    "setMaxDistanceMm", "setPskPassphrase", "setTransportProtocol", "setChannelFrequencyInMhz",
    "getServiceSpecificInfo", "getMatchFilter", "getMinDistanceMm", "getMaxDistanceMm",
    "createTxtRecordMap", "createTxtRecordTlvBuffer", "initiatePairingRequest", "acceptPairingRequest",
    "getPairedDevices", "removePairedDevice", "resetPairedDevices", "setOpportunisticModeEnabled",
    "isOpportunisticModeEnabled", "isSetChannelOnDataPathSupported", "getMaxServiceNameLength", "getMaxServiceSpecificInfoLength",
    "getMaxMatchFilterLength", "getSupportedCipherSuites", "ACTION_WIFI_AWARE_STATE_CHANGED", "ACTION_WIFI_AWARE_RESOURCE_CHANGED",
    "EXTRA_AWARE_RESOURCES", "WIFI_AWARE_DATA_PATH_ROLE_INITIATOR", "WIFI_AWARE_DATA_PATH_ROLE_RESPONDER", "WIFI_AWARE_DISCOVERY_LOST_REASON_PEER_NOT_VISIBLE",
    "WIFI_AWARE_DISCOVERY_LOST_REASON_UNKNOWN", "FEATURE_WIFI_AWARE", "WIFI_AWARE_SERVICE", "PUBLISH_TYPE_UNSOLICITED",
    "PUBLISH_TYPE_SOLICITED", "SUBSCRIBE_TYPE_PASSIVE", "SUBSCRIBE_TYPE_ACTIVE", "serviceName",
    "serviceSpecificInfo", "matchFilter", "rangingEnabled", "terminateNotificationEnabled",
    "minDistanceMm", "maxDistanceMm", "instantCommunicationModeEnabled"
)

/** WifiAware words beside the previous audit set. (v0.1.403 wifiaware audit). */
internal val SCALA_WIFIAWARE_WORDS = SCALA_UWB_WORDS + setOf(
    "PublishConfig", "SubscribeConfig", "DiscoverySession", "DiscoverySessionCallback",
    "AttachCallback", "IdentityChangedListener", "WifiAwareNetworkSpecifier", "AwareResources",
    "onAttached", "onAttachFailed", "onIdentityChanged", "onPublishStarted",
    "onSubscribeStarted", "onSessionConfigFailed", "onSessionConfigUpdated", "onSessionTerminated",
    "onMessageSendFailed", "onMessageSendSucceeded", "onServiceDiscovered", "onServiceDiscoveredWithinRange",
    "onServiceLost", "updatePublish", "updateSubscribe", "createNetworkSpecifierOpen",
    "createNetworkSpecifierPassphrase", "getAvailableAwareResources", "getCharacteristics", "isDeviceAttached",
    "isInstantCommunicationModeEnabled", "setInstantCommunicationModeEnabled", "setServiceName", "setServiceSpecificInfo",
    "setMatchFilter", "setRangingEnabled", "setTerminateNotificationEnabled", "setMinDistanceMm",
    "setMaxDistanceMm", "setPskPassphrase", "setTransportProtocol", "setChannelFrequencyInMhz",
    "getServiceSpecificInfo", "getMatchFilter", "getMinDistanceMm", "getMaxDistanceMm",
    "createTxtRecordMap", "createTxtRecordTlvBuffer", "initiatePairingRequest", "acceptPairingRequest",
    "getPairedDevices", "removePairedDevice", "resetPairedDevices", "setOpportunisticModeEnabled",
    "isOpportunisticModeEnabled", "isSetChannelOnDataPathSupported", "getMaxServiceNameLength", "getMaxServiceSpecificInfoLength",
    "getMaxMatchFilterLength", "getSupportedCipherSuites", "ACTION_WIFI_AWARE_STATE_CHANGED", "ACTION_WIFI_AWARE_RESOURCE_CHANGED",
    "EXTRA_AWARE_RESOURCES", "WIFI_AWARE_DATA_PATH_ROLE_INITIATOR", "WIFI_AWARE_DATA_PATH_ROLE_RESPONDER", "WIFI_AWARE_DISCOVERY_LOST_REASON_PEER_NOT_VISIBLE",
    "WIFI_AWARE_DISCOVERY_LOST_REASON_UNKNOWN", "FEATURE_WIFI_AWARE", "WIFI_AWARE_SERVICE", "PUBLISH_TYPE_UNSOLICITED",
    "PUBLISH_TYPE_SOLICITED", "SUBSCRIBE_TYPE_PASSIVE", "SUBSCRIBE_TYPE_ACTIVE", "serviceName",
    "serviceSpecificInfo", "matchFilter", "rangingEnabled", "terminateNotificationEnabled",
    "minDistanceMm", "maxDistanceMm", "instantCommunicationModeEnabled"
)

/** WifiAware words beside the previous audit set. (v0.1.403 wifiaware audit). */
internal val GROOVY_WIFIAWARE_WORDS = GROOVY_UWB_WORDS + setOf(
    "PublishConfig", "SubscribeConfig", "DiscoverySession", "DiscoverySessionCallback",
    "AttachCallback", "IdentityChangedListener", "WifiAwareNetworkSpecifier", "AwareResources",
    "onAttached", "onAttachFailed", "onIdentityChanged", "onPublishStarted",
    "onSubscribeStarted", "onSessionConfigFailed", "onSessionConfigUpdated", "onSessionTerminated",
    "onMessageSendFailed", "onMessageSendSucceeded", "onServiceDiscovered", "onServiceDiscoveredWithinRange",
    "onServiceLost", "updatePublish", "updateSubscribe", "createNetworkSpecifierOpen",
    "createNetworkSpecifierPassphrase", "getAvailableAwareResources", "getCharacteristics", "isDeviceAttached",
    "isInstantCommunicationModeEnabled", "setInstantCommunicationModeEnabled", "setServiceName", "setServiceSpecificInfo",
    "setMatchFilter", "setRangingEnabled", "setTerminateNotificationEnabled", "setMinDistanceMm",
    "setMaxDistanceMm", "setPskPassphrase", "setTransportProtocol", "setChannelFrequencyInMhz",
    "getServiceSpecificInfo", "getMatchFilter", "getMinDistanceMm", "getMaxDistanceMm",
    "createTxtRecordMap", "createTxtRecordTlvBuffer", "initiatePairingRequest", "acceptPairingRequest",
    "getPairedDevices", "removePairedDevice", "resetPairedDevices", "setOpportunisticModeEnabled",
    "isOpportunisticModeEnabled", "isSetChannelOnDataPathSupported", "getMaxServiceNameLength", "getMaxServiceSpecificInfoLength",
    "getMaxMatchFilterLength", "getSupportedCipherSuites", "ACTION_WIFI_AWARE_STATE_CHANGED", "ACTION_WIFI_AWARE_RESOURCE_CHANGED",
    "EXTRA_AWARE_RESOURCES", "WIFI_AWARE_DATA_PATH_ROLE_INITIATOR", "WIFI_AWARE_DATA_PATH_ROLE_RESPONDER", "WIFI_AWARE_DISCOVERY_LOST_REASON_PEER_NOT_VISIBLE",
    "WIFI_AWARE_DISCOVERY_LOST_REASON_UNKNOWN", "FEATURE_WIFI_AWARE", "WIFI_AWARE_SERVICE", "PUBLISH_TYPE_UNSOLICITED",
    "PUBLISH_TYPE_SOLICITED", "SUBSCRIBE_TYPE_PASSIVE", "SUBSCRIBE_TYPE_ACTIVE", "serviceName",
    "serviceSpecificInfo", "matchFilter", "rangingEnabled", "terminateNotificationEnabled",
    "minDistanceMm", "maxDistanceMm", "instantCommunicationModeEnabled"
)

/** Esim words beside the previous audit set. (v0.1.404 esim audit). */
internal val KOTLIN_ESIM_WORDS = KOTLIN_WIFIAWARE_WORDS + setOf(
    "DownloadableSubscription", "EuiccService", "EuiccCardManager", "createForCardId",
    "deleteSubscription", "downloadSubscription", "getAvailableMemoryInBytes", "getEid",
    "getEuiccInfo", "isSimPortAvailable", "startResolutionActivity", "switchToSubscription",
    "updateSubscriptionNickname", "forActivationCode", "getEncodedActivationCode", "getConfirmationCode",
    "setConfirmationCode", "setEncodedActivationCode", "getOsVersion", "isEmbedded",
    "isOpportunistic", "getCardId", "getPortIndex", "ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS",
    "ACTION_NOTIFY_CARRIER_SETUP_INCOMPLETE", "ACTION_START_EUICC_ACTIVATION", "ACTION_BIND_CARRIER_PROVISIONING_SERVICE", "EMBEDDED_SUBSCRIPTION_RESULT_ERROR",
    "EMBEDDED_SUBSCRIPTION_RESULT_OK", "EMBEDDED_SUBSCRIPTION_RESULT_RESOLVABLE_ERROR", "ERROR_ADDRESS_MISSING", "ERROR_CARRIER_LOCKED",
    "ERROR_CERTIFICATE_ERROR", "ERROR_CONNECTION_ERROR", "ERROR_DISALLOWED_BY_PPR", "ERROR_EUICC_INSUFFICIENT_MEMORY",
    "ERROR_EUICC_MISSING", "ERROR_INCOMPATIBLE_CARRIER", "ERROR_INSTALL_PROFILE", "ERROR_INVALID_ACTIVATION_CODE",
    "ERROR_INVALID_CONFIRMATION_CODE", "ERROR_INVALID_PORT", "ERROR_INVALID_RESPONSE", "ERROR_NO_PROFILES_AVAILABLE",
    "ERROR_OPERATION_BUSY", "ERROR_SIM_MISSING", "ERROR_TIME_OUT", "ERROR_UNSUPPORTED_VERSION",
    "EUICC_MEMORY_FIELD_UNAVAILABLE", "EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE", "EXTRA_EMBEDDED_SUBSCRIPTION_DOWNLOADABLE_SUBSCRIPTION", "EXTRA_EMBEDDED_SUBSCRIPTION_ERROR_CODE",
    "EXTRA_EMBEDDED_SUBSCRIPTION_OPERATION_CODE", "EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_REASON_CODE", "EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_SUBJECT_CODE", "EXTRA_USE_QR_SCANNER",
    "META_DATA_CARRIER_ICON", "OPERATION_APDU", "OPERATION_DOWNLOAD", "OPERATION_EUICC_CARD",
    "OPERATION_EUICC_GSMA", "OPERATION_HTTP", "OPERATION_METADATA", "OPERATION_SIM_SLOT",
    "OPERATION_SMDX", "OPERATION_SMDX_SUBJECT_REASON_CODE", "OPERATION_SWITCH", "OPERATION_SYSTEM",
    "EUICC_SERVICE", "FEATURE_TELEPHONY_EUICC", "FEATURE_TELEPHONY_EUICC_MEP", "WRITE_EMBEDDED_SUBSCRIPTIONS",
    "encodedActivationCode", "confirmationCode"
)

/** Esim words beside the previous audit set. (v0.1.404 esim audit). */
internal val JAVA_ESIM_WORDS = JAVA_WIFIAWARE_WORDS + setOf(
    "DownloadableSubscription", "EuiccService", "EuiccCardManager", "createForCardId",
    "deleteSubscription", "downloadSubscription", "getAvailableMemoryInBytes", "getEid",
    "getEuiccInfo", "isSimPortAvailable", "startResolutionActivity", "switchToSubscription",
    "updateSubscriptionNickname", "forActivationCode", "getEncodedActivationCode", "getConfirmationCode",
    "setConfirmationCode", "setEncodedActivationCode", "getOsVersion", "isEmbedded",
    "isOpportunistic", "getCardId", "getPortIndex", "ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS",
    "ACTION_NOTIFY_CARRIER_SETUP_INCOMPLETE", "ACTION_START_EUICC_ACTIVATION", "ACTION_BIND_CARRIER_PROVISIONING_SERVICE", "EMBEDDED_SUBSCRIPTION_RESULT_ERROR",
    "EMBEDDED_SUBSCRIPTION_RESULT_OK", "EMBEDDED_SUBSCRIPTION_RESULT_RESOLVABLE_ERROR", "ERROR_ADDRESS_MISSING", "ERROR_CARRIER_LOCKED",
    "ERROR_CERTIFICATE_ERROR", "ERROR_CONNECTION_ERROR", "ERROR_DISALLOWED_BY_PPR", "ERROR_EUICC_INSUFFICIENT_MEMORY",
    "ERROR_EUICC_MISSING", "ERROR_INCOMPATIBLE_CARRIER", "ERROR_INSTALL_PROFILE", "ERROR_INVALID_ACTIVATION_CODE",
    "ERROR_INVALID_CONFIRMATION_CODE", "ERROR_INVALID_PORT", "ERROR_INVALID_RESPONSE", "ERROR_NO_PROFILES_AVAILABLE",
    "ERROR_OPERATION_BUSY", "ERROR_SIM_MISSING", "ERROR_TIME_OUT", "ERROR_UNSUPPORTED_VERSION",
    "EUICC_MEMORY_FIELD_UNAVAILABLE", "EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE", "EXTRA_EMBEDDED_SUBSCRIPTION_DOWNLOADABLE_SUBSCRIPTION", "EXTRA_EMBEDDED_SUBSCRIPTION_ERROR_CODE",
    "EXTRA_EMBEDDED_SUBSCRIPTION_OPERATION_CODE", "EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_REASON_CODE", "EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_SUBJECT_CODE", "EXTRA_USE_QR_SCANNER",
    "META_DATA_CARRIER_ICON", "OPERATION_APDU", "OPERATION_DOWNLOAD", "OPERATION_EUICC_CARD",
    "OPERATION_EUICC_GSMA", "OPERATION_HTTP", "OPERATION_METADATA", "OPERATION_SIM_SLOT",
    "OPERATION_SMDX", "OPERATION_SMDX_SUBJECT_REASON_CODE", "OPERATION_SWITCH", "OPERATION_SYSTEM",
    "EUICC_SERVICE", "FEATURE_TELEPHONY_EUICC", "FEATURE_TELEPHONY_EUICC_MEP", "WRITE_EMBEDDED_SUBSCRIPTIONS",
    "encodedActivationCode", "confirmationCode"
)

/** Esim words beside the previous audit set. (v0.1.404 esim audit). */
internal val SCALA_ESIM_WORDS = SCALA_WIFIAWARE_WORDS + setOf(
    "DownloadableSubscription", "EuiccService", "EuiccCardManager", "createForCardId",
    "deleteSubscription", "downloadSubscription", "getAvailableMemoryInBytes", "getEid",
    "getEuiccInfo", "isSimPortAvailable", "startResolutionActivity", "switchToSubscription",
    "updateSubscriptionNickname", "forActivationCode", "getEncodedActivationCode", "getConfirmationCode",
    "setConfirmationCode", "setEncodedActivationCode", "getOsVersion", "isEmbedded",
    "isOpportunistic", "getCardId", "getPortIndex", "ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS",
    "ACTION_NOTIFY_CARRIER_SETUP_INCOMPLETE", "ACTION_START_EUICC_ACTIVATION", "ACTION_BIND_CARRIER_PROVISIONING_SERVICE", "EMBEDDED_SUBSCRIPTION_RESULT_ERROR",
    "EMBEDDED_SUBSCRIPTION_RESULT_OK", "EMBEDDED_SUBSCRIPTION_RESULT_RESOLVABLE_ERROR", "ERROR_ADDRESS_MISSING", "ERROR_CARRIER_LOCKED",
    "ERROR_CERTIFICATE_ERROR", "ERROR_CONNECTION_ERROR", "ERROR_DISALLOWED_BY_PPR", "ERROR_EUICC_INSUFFICIENT_MEMORY",
    "ERROR_EUICC_MISSING", "ERROR_INCOMPATIBLE_CARRIER", "ERROR_INSTALL_PROFILE", "ERROR_INVALID_ACTIVATION_CODE",
    "ERROR_INVALID_CONFIRMATION_CODE", "ERROR_INVALID_PORT", "ERROR_INVALID_RESPONSE", "ERROR_NO_PROFILES_AVAILABLE",
    "ERROR_OPERATION_BUSY", "ERROR_SIM_MISSING", "ERROR_TIME_OUT", "ERROR_UNSUPPORTED_VERSION",
    "EUICC_MEMORY_FIELD_UNAVAILABLE", "EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE", "EXTRA_EMBEDDED_SUBSCRIPTION_DOWNLOADABLE_SUBSCRIPTION", "EXTRA_EMBEDDED_SUBSCRIPTION_ERROR_CODE",
    "EXTRA_EMBEDDED_SUBSCRIPTION_OPERATION_CODE", "EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_REASON_CODE", "EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_SUBJECT_CODE", "EXTRA_USE_QR_SCANNER",
    "META_DATA_CARRIER_ICON", "OPERATION_APDU", "OPERATION_DOWNLOAD", "OPERATION_EUICC_CARD",
    "OPERATION_EUICC_GSMA", "OPERATION_HTTP", "OPERATION_METADATA", "OPERATION_SIM_SLOT",
    "OPERATION_SMDX", "OPERATION_SMDX_SUBJECT_REASON_CODE", "OPERATION_SWITCH", "OPERATION_SYSTEM",
    "EUICC_SERVICE", "FEATURE_TELEPHONY_EUICC", "FEATURE_TELEPHONY_EUICC_MEP", "WRITE_EMBEDDED_SUBSCRIPTIONS",
    "encodedActivationCode", "confirmationCode"
)

/** Esim words beside the previous audit set. (v0.1.404 esim audit). */
internal val GROOVY_ESIM_WORDS = GROOVY_WIFIAWARE_WORDS + setOf(
    "DownloadableSubscription", "EuiccService", "EuiccCardManager", "createForCardId",
    "deleteSubscription", "downloadSubscription", "getAvailableMemoryInBytes", "getEid",
    "getEuiccInfo", "isSimPortAvailable", "startResolutionActivity", "switchToSubscription",
    "updateSubscriptionNickname", "forActivationCode", "getEncodedActivationCode", "getConfirmationCode",
    "setConfirmationCode", "setEncodedActivationCode", "getOsVersion", "isEmbedded",
    "isOpportunistic", "getCardId", "getPortIndex", "ACTION_MANAGE_EMBEDDED_SUBSCRIPTIONS",
    "ACTION_NOTIFY_CARRIER_SETUP_INCOMPLETE", "ACTION_START_EUICC_ACTIVATION", "ACTION_BIND_CARRIER_PROVISIONING_SERVICE", "EMBEDDED_SUBSCRIPTION_RESULT_ERROR",
    "EMBEDDED_SUBSCRIPTION_RESULT_OK", "EMBEDDED_SUBSCRIPTION_RESULT_RESOLVABLE_ERROR", "ERROR_ADDRESS_MISSING", "ERROR_CARRIER_LOCKED",
    "ERROR_CERTIFICATE_ERROR", "ERROR_CONNECTION_ERROR", "ERROR_DISALLOWED_BY_PPR", "ERROR_EUICC_INSUFFICIENT_MEMORY",
    "ERROR_EUICC_MISSING", "ERROR_INCOMPATIBLE_CARRIER", "ERROR_INSTALL_PROFILE", "ERROR_INVALID_ACTIVATION_CODE",
    "ERROR_INVALID_CONFIRMATION_CODE", "ERROR_INVALID_PORT", "ERROR_INVALID_RESPONSE", "ERROR_NO_PROFILES_AVAILABLE",
    "ERROR_OPERATION_BUSY", "ERROR_SIM_MISSING", "ERROR_TIME_OUT", "ERROR_UNSUPPORTED_VERSION",
    "EUICC_MEMORY_FIELD_UNAVAILABLE", "EXTRA_EMBEDDED_SUBSCRIPTION_DETAILED_CODE", "EXTRA_EMBEDDED_SUBSCRIPTION_DOWNLOADABLE_SUBSCRIPTION", "EXTRA_EMBEDDED_SUBSCRIPTION_ERROR_CODE",
    "EXTRA_EMBEDDED_SUBSCRIPTION_OPERATION_CODE", "EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_REASON_CODE", "EXTRA_EMBEDDED_SUBSCRIPTION_SMDX_SUBJECT_CODE", "EXTRA_USE_QR_SCANNER",
    "META_DATA_CARRIER_ICON", "OPERATION_APDU", "OPERATION_DOWNLOAD", "OPERATION_EUICC_CARD",
    "OPERATION_EUICC_GSMA", "OPERATION_HTTP", "OPERATION_METADATA", "OPERATION_SIM_SLOT",
    "OPERATION_SMDX", "OPERATION_SMDX_SUBJECT_REASON_CODE", "OPERATION_SWITCH", "OPERATION_SYSTEM",
    "EUICC_SERVICE", "FEATURE_TELEPHONY_EUICC", "FEATURE_TELEPHONY_EUICC_MEP", "WRITE_EMBEDDED_SUBSCRIPTIONS",
    "encodedActivationCode", "confirmationCode"
)

/** Satellite words beside the previous audit set. (v0.1.405 satellite audit). */
internal val KOTLIN_SATELLITE_WORDS = KOTLIN_ESIM_WORDS + setOf(
    "SatelliteManager", "SatelliteModemStateCallback", "SatelliteProvisionStateCallback", "SatelliteSupportedStateCallback",
    "SatelliteStateChangeListener", "NtnSignalStrength", "NtnSignalStrengthCallback", "SatelliteException",
    "registerForModemStateChanged", "unregisterForModemStateChanged", "registerForNtnSignalStrengthChanged", "unregisterForNtnSignalStrengthChanged",
    "registerForSupportedStateChanged", "unregisterForSupportedStateChanged", "registerForProvisionStateChanged", "unregisterForProvisionStateChanged",
    "requestIsProvisioned", "isSatelliteAllowedForCurrentLocation", "onSatelliteModemStateChanged", "onNtnSignalStrengthChanged",
    "registerStateChangeListener", "unregisterStateChangeListener", "onEnabledStateChanged", "SATELLITE_SERVICE",
    "FEATURE_TELEPHONY_SATELLITE", "PROPERTY_SATELLITE_DATA_OPTIMIZED", "SATELLITE_RESULT_SUCCESS", "SATELLITE_RESULT_ERROR",
    "SATELLITE_MODEM_STATE_CONNECTED", "SATELLITE_MODEM_STATE_DATAGRAM_RETRYING", "SATELLITE_MODEM_STATE_DATAGRAM_TRANSFERRING", "SATELLITE_MODEM_STATE_IDLE",
    "SATELLITE_MODEM_STATE_LISTENING", "SATELLITE_MODEM_STATE_NOT_CONNECTED", "SATELLITE_MODEM_STATE_OFF", "SATELLITE_MODEM_STATE_UNAVAILABLE",
    "SATELLITE_MODEM_STATE_UNKNOWN", "getEmergencyNumberList", "isEmergencyNumber", "isPotentialEmergencyNumber",
    "isLocalEmergencyNumber", "convertToEmergencyNumber", "getEmergencyCallRouting", "getEmergencyNumberSources",
    "getEmergencyServiceCategories", "getEmergencyUrns", "isInEmergencyServiceCategories", "notifyOtaEmergencyNumberDbInstalled",
    "ACTION_EMERGENCY_ASSISTANCE", "ACTION_CALL_EMERGENCY", "ACTION_EMERGENCY_CALLBACK_MODE_CHANGED", "ACTION_EMERGENCY_CALL_STATE_CHANGED",
    "ACTION_UPDATE_EMERGENCY_NUMBER_DB", "EXTRA_PHONE_IN_ECM_STATE", "EMERGENCY_CALL_ROUTING_EMERGENCY", "EMERGENCY_CALL_ROUTING_NORMAL",
    "EMERGENCY_CALL_ROUTING_UNKNOWN", "EMERGENCY_NUMBER_SOURCE_DATABASE", "EMERGENCY_NUMBER_SOURCE_DEFAULT", "EMERGENCY_NUMBER_SOURCE_MODEM_CONFIG",
    "EMERGENCY_NUMBER_SOURCE_NETWORK_SIGNALING", "EMERGENCY_NUMBER_SOURCE_SIM", "EMERGENCY_SERVICE_CATEGORY_AIEC", "EMERGENCY_SERVICE_CATEGORY_AMBULANCE",
    "EMERGENCY_SERVICE_CATEGORY_FIRE_BRIGADE", "EMERGENCY_SERVICE_CATEGORY_MARINE_GUARD", "EMERGENCY_SERVICE_CATEGORY_MIEC", "EMERGENCY_SERVICE_CATEGORY_MOUNTAIN_RESCUE",
    "EMERGENCY_SERVICE_CATEGORY_POLICE", "EMERGENCY_SERVICE_CATEGORY_UNSPECIFIED", "STATE_EMERGENCY_ONLY"
)

/** Satellite words beside the previous audit set. (v0.1.405 satellite audit). */
internal val JAVA_SATELLITE_WORDS = JAVA_ESIM_WORDS + setOf(
    "SatelliteManager", "SatelliteModemStateCallback", "SatelliteProvisionStateCallback", "SatelliteSupportedStateCallback",
    "SatelliteStateChangeListener", "NtnSignalStrength", "NtnSignalStrengthCallback", "SatelliteException",
    "registerForModemStateChanged", "unregisterForModemStateChanged", "registerForNtnSignalStrengthChanged", "unregisterForNtnSignalStrengthChanged",
    "registerForSupportedStateChanged", "unregisterForSupportedStateChanged", "registerForProvisionStateChanged", "unregisterForProvisionStateChanged",
    "requestIsProvisioned", "isSatelliteAllowedForCurrentLocation", "onSatelliteModemStateChanged", "onNtnSignalStrengthChanged",
    "registerStateChangeListener", "unregisterStateChangeListener", "onEnabledStateChanged", "SATELLITE_SERVICE",
    "FEATURE_TELEPHONY_SATELLITE", "PROPERTY_SATELLITE_DATA_OPTIMIZED", "SATELLITE_RESULT_SUCCESS", "SATELLITE_RESULT_ERROR",
    "SATELLITE_MODEM_STATE_CONNECTED", "SATELLITE_MODEM_STATE_DATAGRAM_RETRYING", "SATELLITE_MODEM_STATE_DATAGRAM_TRANSFERRING", "SATELLITE_MODEM_STATE_IDLE",
    "SATELLITE_MODEM_STATE_LISTENING", "SATELLITE_MODEM_STATE_NOT_CONNECTED", "SATELLITE_MODEM_STATE_OFF", "SATELLITE_MODEM_STATE_UNAVAILABLE",
    "SATELLITE_MODEM_STATE_UNKNOWN", "getEmergencyNumberList", "isEmergencyNumber", "isPotentialEmergencyNumber",
    "isLocalEmergencyNumber", "convertToEmergencyNumber", "getEmergencyCallRouting", "getEmergencyNumberSources",
    "getEmergencyServiceCategories", "getEmergencyUrns", "isInEmergencyServiceCategories", "notifyOtaEmergencyNumberDbInstalled",
    "ACTION_EMERGENCY_ASSISTANCE", "ACTION_CALL_EMERGENCY", "ACTION_EMERGENCY_CALLBACK_MODE_CHANGED", "ACTION_EMERGENCY_CALL_STATE_CHANGED",
    "ACTION_UPDATE_EMERGENCY_NUMBER_DB", "EXTRA_PHONE_IN_ECM_STATE", "EMERGENCY_CALL_ROUTING_EMERGENCY", "EMERGENCY_CALL_ROUTING_NORMAL",
    "EMERGENCY_CALL_ROUTING_UNKNOWN", "EMERGENCY_NUMBER_SOURCE_DATABASE", "EMERGENCY_NUMBER_SOURCE_DEFAULT", "EMERGENCY_NUMBER_SOURCE_MODEM_CONFIG",
    "EMERGENCY_NUMBER_SOURCE_NETWORK_SIGNALING", "EMERGENCY_NUMBER_SOURCE_SIM", "EMERGENCY_SERVICE_CATEGORY_AIEC", "EMERGENCY_SERVICE_CATEGORY_AMBULANCE",
    "EMERGENCY_SERVICE_CATEGORY_FIRE_BRIGADE", "EMERGENCY_SERVICE_CATEGORY_MARINE_GUARD", "EMERGENCY_SERVICE_CATEGORY_MIEC", "EMERGENCY_SERVICE_CATEGORY_MOUNTAIN_RESCUE",
    "EMERGENCY_SERVICE_CATEGORY_POLICE", "EMERGENCY_SERVICE_CATEGORY_UNSPECIFIED", "STATE_EMERGENCY_ONLY"
)

/** Satellite words beside the previous audit set. (v0.1.405 satellite audit). */
internal val SCALA_SATELLITE_WORDS = SCALA_ESIM_WORDS + setOf(
    "SatelliteManager", "SatelliteModemStateCallback", "SatelliteProvisionStateCallback", "SatelliteSupportedStateCallback",
    "SatelliteStateChangeListener", "NtnSignalStrength", "NtnSignalStrengthCallback", "SatelliteException",
    "registerForModemStateChanged", "unregisterForModemStateChanged", "registerForNtnSignalStrengthChanged", "unregisterForNtnSignalStrengthChanged",
    "registerForSupportedStateChanged", "unregisterForSupportedStateChanged", "registerForProvisionStateChanged", "unregisterForProvisionStateChanged",
    "requestIsProvisioned", "isSatelliteAllowedForCurrentLocation", "onSatelliteModemStateChanged", "onNtnSignalStrengthChanged",
    "registerStateChangeListener", "unregisterStateChangeListener", "onEnabledStateChanged", "SATELLITE_SERVICE",
    "FEATURE_TELEPHONY_SATELLITE", "PROPERTY_SATELLITE_DATA_OPTIMIZED", "SATELLITE_RESULT_SUCCESS", "SATELLITE_RESULT_ERROR",
    "SATELLITE_MODEM_STATE_CONNECTED", "SATELLITE_MODEM_STATE_DATAGRAM_RETRYING", "SATELLITE_MODEM_STATE_DATAGRAM_TRANSFERRING", "SATELLITE_MODEM_STATE_IDLE",
    "SATELLITE_MODEM_STATE_LISTENING", "SATELLITE_MODEM_STATE_NOT_CONNECTED", "SATELLITE_MODEM_STATE_OFF", "SATELLITE_MODEM_STATE_UNAVAILABLE",
    "SATELLITE_MODEM_STATE_UNKNOWN", "getEmergencyNumberList", "isEmergencyNumber", "isPotentialEmergencyNumber",
    "isLocalEmergencyNumber", "convertToEmergencyNumber", "getEmergencyCallRouting", "getEmergencyNumberSources",
    "getEmergencyServiceCategories", "getEmergencyUrns", "isInEmergencyServiceCategories", "notifyOtaEmergencyNumberDbInstalled",
    "ACTION_EMERGENCY_ASSISTANCE", "ACTION_CALL_EMERGENCY", "ACTION_EMERGENCY_CALLBACK_MODE_CHANGED", "ACTION_EMERGENCY_CALL_STATE_CHANGED",
    "ACTION_UPDATE_EMERGENCY_NUMBER_DB", "EXTRA_PHONE_IN_ECM_STATE", "EMERGENCY_CALL_ROUTING_EMERGENCY", "EMERGENCY_CALL_ROUTING_NORMAL",
    "EMERGENCY_CALL_ROUTING_UNKNOWN", "EMERGENCY_NUMBER_SOURCE_DATABASE", "EMERGENCY_NUMBER_SOURCE_DEFAULT", "EMERGENCY_NUMBER_SOURCE_MODEM_CONFIG",
    "EMERGENCY_NUMBER_SOURCE_NETWORK_SIGNALING", "EMERGENCY_NUMBER_SOURCE_SIM", "EMERGENCY_SERVICE_CATEGORY_AIEC", "EMERGENCY_SERVICE_CATEGORY_AMBULANCE",
    "EMERGENCY_SERVICE_CATEGORY_FIRE_BRIGADE", "EMERGENCY_SERVICE_CATEGORY_MARINE_GUARD", "EMERGENCY_SERVICE_CATEGORY_MIEC", "EMERGENCY_SERVICE_CATEGORY_MOUNTAIN_RESCUE",
    "EMERGENCY_SERVICE_CATEGORY_POLICE", "EMERGENCY_SERVICE_CATEGORY_UNSPECIFIED", "STATE_EMERGENCY_ONLY"
)

/** Satellite words beside the previous audit set. (v0.1.405 satellite audit). */
internal val GROOVY_SATELLITE_WORDS = GROOVY_ESIM_WORDS + setOf(
    "SatelliteManager", "SatelliteModemStateCallback", "SatelliteProvisionStateCallback", "SatelliteSupportedStateCallback",
    "SatelliteStateChangeListener", "NtnSignalStrength", "NtnSignalStrengthCallback", "SatelliteException",
    "registerForModemStateChanged", "unregisterForModemStateChanged", "registerForNtnSignalStrengthChanged", "unregisterForNtnSignalStrengthChanged",
    "registerForSupportedStateChanged", "unregisterForSupportedStateChanged", "registerForProvisionStateChanged", "unregisterForProvisionStateChanged",
    "requestIsProvisioned", "isSatelliteAllowedForCurrentLocation", "onSatelliteModemStateChanged", "onNtnSignalStrengthChanged",
    "registerStateChangeListener", "unregisterStateChangeListener", "onEnabledStateChanged", "SATELLITE_SERVICE",
    "FEATURE_TELEPHONY_SATELLITE", "PROPERTY_SATELLITE_DATA_OPTIMIZED", "SATELLITE_RESULT_SUCCESS", "SATELLITE_RESULT_ERROR",
    "SATELLITE_MODEM_STATE_CONNECTED", "SATELLITE_MODEM_STATE_DATAGRAM_RETRYING", "SATELLITE_MODEM_STATE_DATAGRAM_TRANSFERRING", "SATELLITE_MODEM_STATE_IDLE",
    "SATELLITE_MODEM_STATE_LISTENING", "SATELLITE_MODEM_STATE_NOT_CONNECTED", "SATELLITE_MODEM_STATE_OFF", "SATELLITE_MODEM_STATE_UNAVAILABLE",
    "SATELLITE_MODEM_STATE_UNKNOWN", "getEmergencyNumberList", "isEmergencyNumber", "isPotentialEmergencyNumber",
    "isLocalEmergencyNumber", "convertToEmergencyNumber", "getEmergencyCallRouting", "getEmergencyNumberSources",
    "getEmergencyServiceCategories", "getEmergencyUrns", "isInEmergencyServiceCategories", "notifyOtaEmergencyNumberDbInstalled",
    "ACTION_EMERGENCY_ASSISTANCE", "ACTION_CALL_EMERGENCY", "ACTION_EMERGENCY_CALLBACK_MODE_CHANGED", "ACTION_EMERGENCY_CALL_STATE_CHANGED",
    "ACTION_UPDATE_EMERGENCY_NUMBER_DB", "EXTRA_PHONE_IN_ECM_STATE", "EMERGENCY_CALL_ROUTING_EMERGENCY", "EMERGENCY_CALL_ROUTING_NORMAL",
    "EMERGENCY_CALL_ROUTING_UNKNOWN", "EMERGENCY_NUMBER_SOURCE_DATABASE", "EMERGENCY_NUMBER_SOURCE_DEFAULT", "EMERGENCY_NUMBER_SOURCE_MODEM_CONFIG",
    "EMERGENCY_NUMBER_SOURCE_NETWORK_SIGNALING", "EMERGENCY_NUMBER_SOURCE_SIM", "EMERGENCY_SERVICE_CATEGORY_AIEC", "EMERGENCY_SERVICE_CATEGORY_AMBULANCE",
    "EMERGENCY_SERVICE_CATEGORY_FIRE_BRIGADE", "EMERGENCY_SERVICE_CATEGORY_MARINE_GUARD", "EMERGENCY_SERVICE_CATEGORY_MIEC", "EMERGENCY_SERVICE_CATEGORY_MOUNTAIN_RESCUE",
    "EMERGENCY_SERVICE_CATEGORY_POLICE", "EMERGENCY_SERVICE_CATEGORY_UNSPECIFIED", "STATE_EMERGENCY_ONLY"
)

/** Find-device words beside the previous audit set. (v0.1.406 find-device audit). */
internal val KOTLIN_FINDDEVICE_WORDS = KOTLIN_SATELLITE_WORDS + setOf(
    "FindMyDevice", "FindHub", "FinderNetwork", "FindMyDeviceNetwork",
    "FindHubNetwork", "OfflineFinding", "TheftDetectionLock", "OfflineDeviceLock",
    "RemoteLock", "LostMode", "TheftProtection", "LostDeviceProtection",
    "StartLostModeParams", "StartLostModeStatus", "StopLostModeStatus", "PersistentDataBlockManager",
    "UnknownTrackerAlert", "UnknownTrackerAlerts", "TrackerAlert", "DeviceFinder",
    "DeviceFinders", "FindMyPhone", "SecureDevice", "MarkAsLost",
    "remoteLock", "theftDetection", "offlineFinding", "findMyDevice",
    "markAsLost", "secureDevice", "eraseDevice", "locateDevice",
    "ringDevice", "isFindMyDeviceEnabled", "setFindMyDeviceEnabled", "isTheftDetectionLockEnabled",
    "setTheftDetectionLockEnabled", "isRemoteLockEnabled", "isOfflineFindingEnabled", "setOfflineFindingEnabled",
    "isLostModeEnabled", "startLostMode", "stopLostMode", "isFactoryResetProtectionActive",
    "isFactoryResetProtectionEnabled", "getFactoryResetProtectionAccounts", "setFactoryResetProtectionAccounts", "setFactoryResetProtectionEnabled",
    "isFactoryResetProtectionPolicySupported", "ACTION_FIND_MY_DEVICE", "ACTION_FIND_HUB", "ACTION_THEFT_DETECTION_LOCK",
    "ACTION_REMOTE_LOCK", "ACTION_OFFLINE_DEVICE_LOCK", "ACTION_LOST_MODE", "START_LOST_MODE",
    "STOP_LOST_MODE", "FEATURE_FIND_MY_DEVICE", "FIND_MY_DEVICE_SERVICE", "ACTION_RESET_PROTECTION_POLICY_CHANGED",
    "MANAGE_FACTORY_RESET_PROTECTION"
)

/** Find-device words beside the previous audit set. (v0.1.406 find-device audit). */
internal val JAVA_FINDDEVICE_WORDS = JAVA_SATELLITE_WORDS + setOf(
    "FindMyDevice", "FindHub", "FinderNetwork", "FindMyDeviceNetwork",
    "FindHubNetwork", "OfflineFinding", "TheftDetectionLock", "OfflineDeviceLock",
    "RemoteLock", "LostMode", "TheftProtection", "LostDeviceProtection",
    "StartLostModeParams", "StartLostModeStatus", "StopLostModeStatus", "PersistentDataBlockManager",
    "UnknownTrackerAlert", "UnknownTrackerAlerts", "TrackerAlert", "DeviceFinder",
    "DeviceFinders", "FindMyPhone", "SecureDevice", "MarkAsLost",
    "remoteLock", "theftDetection", "offlineFinding", "findMyDevice",
    "markAsLost", "secureDevice", "eraseDevice", "locateDevice",
    "ringDevice", "isFindMyDeviceEnabled", "setFindMyDeviceEnabled", "isTheftDetectionLockEnabled",
    "setTheftDetectionLockEnabled", "isRemoteLockEnabled", "isOfflineFindingEnabled", "setOfflineFindingEnabled",
    "isLostModeEnabled", "startLostMode", "stopLostMode", "isFactoryResetProtectionActive",
    "isFactoryResetProtectionEnabled", "getFactoryResetProtectionAccounts", "setFactoryResetProtectionAccounts", "setFactoryResetProtectionEnabled",
    "isFactoryResetProtectionPolicySupported", "ACTION_FIND_MY_DEVICE", "ACTION_FIND_HUB", "ACTION_THEFT_DETECTION_LOCK",
    "ACTION_REMOTE_LOCK", "ACTION_OFFLINE_DEVICE_LOCK", "ACTION_LOST_MODE", "START_LOST_MODE",
    "STOP_LOST_MODE", "FEATURE_FIND_MY_DEVICE", "FIND_MY_DEVICE_SERVICE", "ACTION_RESET_PROTECTION_POLICY_CHANGED",
    "MANAGE_FACTORY_RESET_PROTECTION"
)

/** Find-device words beside the previous audit set. (v0.1.406 find-device audit). */
internal val SCALA_FINDDEVICE_WORDS = SCALA_SATELLITE_WORDS + setOf(
    "FindMyDevice", "FindHub", "FinderNetwork", "FindMyDeviceNetwork",
    "FindHubNetwork", "OfflineFinding", "TheftDetectionLock", "OfflineDeviceLock",
    "RemoteLock", "LostMode", "TheftProtection", "LostDeviceProtection",
    "StartLostModeParams", "StartLostModeStatus", "StopLostModeStatus", "PersistentDataBlockManager",
    "UnknownTrackerAlert", "UnknownTrackerAlerts", "TrackerAlert", "DeviceFinder",
    "DeviceFinders", "FindMyPhone", "SecureDevice", "MarkAsLost",
    "remoteLock", "theftDetection", "offlineFinding", "findMyDevice",
    "markAsLost", "secureDevice", "eraseDevice", "locateDevice",
    "ringDevice", "isFindMyDeviceEnabled", "setFindMyDeviceEnabled", "isTheftDetectionLockEnabled",
    "setTheftDetectionLockEnabled", "isRemoteLockEnabled", "isOfflineFindingEnabled", "setOfflineFindingEnabled",
    "isLostModeEnabled", "startLostMode", "stopLostMode", "isFactoryResetProtectionActive",
    "isFactoryResetProtectionEnabled", "getFactoryResetProtectionAccounts", "setFactoryResetProtectionAccounts", "setFactoryResetProtectionEnabled",
    "isFactoryResetProtectionPolicySupported", "ACTION_FIND_MY_DEVICE", "ACTION_FIND_HUB", "ACTION_THEFT_DETECTION_LOCK",
    "ACTION_REMOTE_LOCK", "ACTION_OFFLINE_DEVICE_LOCK", "ACTION_LOST_MODE", "START_LOST_MODE",
    "STOP_LOST_MODE", "FEATURE_FIND_MY_DEVICE", "FIND_MY_DEVICE_SERVICE", "ACTION_RESET_PROTECTION_POLICY_CHANGED",
    "MANAGE_FACTORY_RESET_PROTECTION"
)

/** Find-device words beside the previous audit set. (v0.1.406 find-device audit). */
internal val GROOVY_FINDDEVICE_WORDS = GROOVY_SATELLITE_WORDS + setOf(
    "FindMyDevice", "FindHub", "FinderNetwork", "FindMyDeviceNetwork",
    "FindHubNetwork", "OfflineFinding", "TheftDetectionLock", "OfflineDeviceLock",
    "RemoteLock", "LostMode", "TheftProtection", "LostDeviceProtection",
    "StartLostModeParams", "StartLostModeStatus", "StopLostModeStatus", "PersistentDataBlockManager",
    "UnknownTrackerAlert", "UnknownTrackerAlerts", "TrackerAlert", "DeviceFinder",
    "DeviceFinders", "FindMyPhone", "SecureDevice", "MarkAsLost",
    "remoteLock", "theftDetection", "offlineFinding", "findMyDevice",
    "markAsLost", "secureDevice", "eraseDevice", "locateDevice",
    "ringDevice", "isFindMyDeviceEnabled", "setFindMyDeviceEnabled", "isTheftDetectionLockEnabled",
    "setTheftDetectionLockEnabled", "isRemoteLockEnabled", "isOfflineFindingEnabled", "setOfflineFindingEnabled",
    "isLostModeEnabled", "startLostMode", "stopLostMode", "isFactoryResetProtectionActive",
    "isFactoryResetProtectionEnabled", "getFactoryResetProtectionAccounts", "setFactoryResetProtectionAccounts", "setFactoryResetProtectionEnabled",
    "isFactoryResetProtectionPolicySupported", "ACTION_FIND_MY_DEVICE", "ACTION_FIND_HUB", "ACTION_THEFT_DETECTION_LOCK",
    "ACTION_REMOTE_LOCK", "ACTION_OFFLINE_DEVICE_LOCK", "ACTION_LOST_MODE", "START_LOST_MODE",
    "STOP_LOST_MODE", "FEATURE_FIND_MY_DEVICE", "FIND_MY_DEVICE_SERVICE", "ACTION_RESET_PROTECTION_POLICY_CHANGED",
    "MANAGE_FACTORY_RESET_PROTECTION"
)

/** Sensitive-notif words beside the previous audit set. (v0.1.407 sensitive-notif audit). */
internal val KOTLIN_SENSITIVENOTIF_WORDS = KOTLIN_FINDDEVICE_WORDS + setOf(
    "SensitiveNotification", "SensitiveNotifications", "NotificationPrivacy", "PrivateNotification",
    "SecretNotification", "NotificationVisibility", "LockscreenNotification", "LockScreenNotification",
    "NotificationRedaction", "SensitiveContent", "RedactedNotification", "NotificationPreview",
    "PrivateNotifications", "SecretNotifications", "PublicNotification", "SensitiveNotificationContent",
    "NotificationSensitiveContent", "LockscreenPrivacy", "LockScreenPrivacy", "NotificationPrivacyManager",
    "setPublicVersion", "publicVersion", "setLockscreenVisibility", "getLockscreenVisibility",
    "lockscreenVisibility", "setSensitiveContent", "sensitiveContent", "isSensitiveContent",
    "sensitiveNotification", "redactSensitive", "redactSensitiveNotifications", "setRedactSensitiveNotifications",
    "isRedactSensitiveNotifications", "hideSensitiveContent", "setNotificationVisibility", "getNotificationVisibility",
    "notificationVisibility", "showOnLockscreen", "setShowOnLockscreen", "hideOnLockscreen",
    "allowPrivateNotifications", "setAllowPrivateNotifications", "hidePrivateNotifications", "markAsSensitive",
    "FLAG_SENSITIVE", "FLAG_SECRET", "FLAG_REDACTED", "VISIBILITY_HIDDEN",
    "LOCK_SCREEN_ALLOW_PRIVATE_NOTIFICATIONS", "LOCK_SCREEN_SHOW_NOTIFICATIONS", "LOCK_SCREEN_SHOW_SENSITIVE_NOTIFICATIONS", "SHOW_SENSITIVE_NOTIFICATIONS",
    "HIDE_SENSITIVE_NOTIFICATIONS", "ACTION_NOTIFICATION_PRIVACY_SETTINGS", "EXTRA_SENSITIVE_NOTIFICATION", "MANAGE_SENSITIVE_NOTIFICATIONS",
    "ACTION_SENSITIVE_NOTIFICATION_SETTINGS", "EXTRA_NOTIFICATION_VISIBILITY", "FEATURE_SENSITIVE_NOTIFICATIONS", "NOTIFICATION_PRIVACY_SERVICE",
    "SENSITIVE_NOTIFICATION_SERVICE"
)

/** Sensitive-notif words beside the previous audit set. (v0.1.407 sensitive-notif audit). */
internal val JAVA_SENSITIVENOTIF_WORDS = JAVA_FINDDEVICE_WORDS + setOf(
    "SensitiveNotification", "SensitiveNotifications", "NotificationPrivacy", "PrivateNotification",
    "SecretNotification", "NotificationVisibility", "LockscreenNotification", "LockScreenNotification",
    "NotificationRedaction", "SensitiveContent", "RedactedNotification", "NotificationPreview",
    "PrivateNotifications", "SecretNotifications", "PublicNotification", "SensitiveNotificationContent",
    "NotificationSensitiveContent", "LockscreenPrivacy", "LockScreenPrivacy", "NotificationPrivacyManager",
    "setPublicVersion", "publicVersion", "setLockscreenVisibility", "getLockscreenVisibility",
    "lockscreenVisibility", "setSensitiveContent", "sensitiveContent", "isSensitiveContent",
    "sensitiveNotification", "redactSensitive", "redactSensitiveNotifications", "setRedactSensitiveNotifications",
    "isRedactSensitiveNotifications", "hideSensitiveContent", "setNotificationVisibility", "getNotificationVisibility",
    "notificationVisibility", "showOnLockscreen", "setShowOnLockscreen", "hideOnLockscreen",
    "allowPrivateNotifications", "setAllowPrivateNotifications", "hidePrivateNotifications", "markAsSensitive",
    "FLAG_SENSITIVE", "FLAG_SECRET", "FLAG_REDACTED", "VISIBILITY_HIDDEN",
    "LOCK_SCREEN_ALLOW_PRIVATE_NOTIFICATIONS", "LOCK_SCREEN_SHOW_NOTIFICATIONS", "LOCK_SCREEN_SHOW_SENSITIVE_NOTIFICATIONS", "SHOW_SENSITIVE_NOTIFICATIONS",
    "HIDE_SENSITIVE_NOTIFICATIONS", "ACTION_NOTIFICATION_PRIVACY_SETTINGS", "EXTRA_SENSITIVE_NOTIFICATION", "MANAGE_SENSITIVE_NOTIFICATIONS",
    "ACTION_SENSITIVE_NOTIFICATION_SETTINGS", "EXTRA_NOTIFICATION_VISIBILITY", "FEATURE_SENSITIVE_NOTIFICATIONS", "NOTIFICATION_PRIVACY_SERVICE",
    "SENSITIVE_NOTIFICATION_SERVICE"
)

/** Sensitive-notif words beside the previous audit set. (v0.1.407 sensitive-notif audit). */
internal val SCALA_SENSITIVENOTIF_WORDS = SCALA_FINDDEVICE_WORDS + setOf(
    "SensitiveNotification", "SensitiveNotifications", "NotificationPrivacy", "PrivateNotification",
    "SecretNotification", "NotificationVisibility", "LockscreenNotification", "LockScreenNotification",
    "NotificationRedaction", "SensitiveContent", "RedactedNotification", "NotificationPreview",
    "PrivateNotifications", "SecretNotifications", "PublicNotification", "SensitiveNotificationContent",
    "NotificationSensitiveContent", "LockscreenPrivacy", "LockScreenPrivacy", "NotificationPrivacyManager",
    "setPublicVersion", "publicVersion", "setLockscreenVisibility", "getLockscreenVisibility",
    "lockscreenVisibility", "setSensitiveContent", "sensitiveContent", "isSensitiveContent",
    "sensitiveNotification", "redactSensitive", "redactSensitiveNotifications", "setRedactSensitiveNotifications",
    "isRedactSensitiveNotifications", "hideSensitiveContent", "setNotificationVisibility", "getNotificationVisibility",
    "notificationVisibility", "showOnLockscreen", "setShowOnLockscreen", "hideOnLockscreen",
    "allowPrivateNotifications", "setAllowPrivateNotifications", "hidePrivateNotifications", "markAsSensitive",
    "FLAG_SENSITIVE", "FLAG_SECRET", "FLAG_REDACTED", "VISIBILITY_HIDDEN",
    "LOCK_SCREEN_ALLOW_PRIVATE_NOTIFICATIONS", "LOCK_SCREEN_SHOW_NOTIFICATIONS", "LOCK_SCREEN_SHOW_SENSITIVE_NOTIFICATIONS", "SHOW_SENSITIVE_NOTIFICATIONS",
    "HIDE_SENSITIVE_NOTIFICATIONS", "ACTION_NOTIFICATION_PRIVACY_SETTINGS", "EXTRA_SENSITIVE_NOTIFICATION", "MANAGE_SENSITIVE_NOTIFICATIONS",
    "ACTION_SENSITIVE_NOTIFICATION_SETTINGS", "EXTRA_NOTIFICATION_VISIBILITY", "FEATURE_SENSITIVE_NOTIFICATIONS", "NOTIFICATION_PRIVACY_SERVICE",
    "SENSITIVE_NOTIFICATION_SERVICE"
)

/** Sensitive-notif words beside the previous audit set. (v0.1.407 sensitive-notif audit). */
internal val GROOVY_SENSITIVENOTIF_WORDS = GROOVY_FINDDEVICE_WORDS + setOf(
    "SensitiveNotification", "SensitiveNotifications", "NotificationPrivacy", "PrivateNotification",
    "SecretNotification", "NotificationVisibility", "LockscreenNotification", "LockScreenNotification",
    "NotificationRedaction", "SensitiveContent", "RedactedNotification", "NotificationPreview",
    "PrivateNotifications", "SecretNotifications", "PublicNotification", "SensitiveNotificationContent",
    "NotificationSensitiveContent", "LockscreenPrivacy", "LockScreenPrivacy", "NotificationPrivacyManager",
    "setPublicVersion", "publicVersion", "setLockscreenVisibility", "getLockscreenVisibility",
    "lockscreenVisibility", "setSensitiveContent", "sensitiveContent", "isSensitiveContent",
    "sensitiveNotification", "redactSensitive", "redactSensitiveNotifications", "setRedactSensitiveNotifications",
    "isRedactSensitiveNotifications", "hideSensitiveContent", "setNotificationVisibility", "getNotificationVisibility",
    "notificationVisibility", "showOnLockscreen", "setShowOnLockscreen", "hideOnLockscreen",
    "allowPrivateNotifications", "setAllowPrivateNotifications", "hidePrivateNotifications", "markAsSensitive",
    "FLAG_SENSITIVE", "FLAG_SECRET", "FLAG_REDACTED", "VISIBILITY_HIDDEN",
    "LOCK_SCREEN_ALLOW_PRIVATE_NOTIFICATIONS", "LOCK_SCREEN_SHOW_NOTIFICATIONS", "LOCK_SCREEN_SHOW_SENSITIVE_NOTIFICATIONS", "SHOW_SENSITIVE_NOTIFICATIONS",
    "HIDE_SENSITIVE_NOTIFICATIONS", "ACTION_NOTIFICATION_PRIVACY_SETTINGS", "EXTRA_SENSITIVE_NOTIFICATION", "MANAGE_SENSITIVE_NOTIFICATIONS",
    "ACTION_SENSITIVE_NOTIFICATION_SETTINGS", "EXTRA_NOTIFICATION_VISIBILITY", "FEATURE_SENSITIVE_NOTIFICATIONS", "NOTIFICATION_PRIVACY_SERVICE",
    "SENSITIVE_NOTIFICATION_SERVICE"
)

/** HCE words beside the previous audit set. (v0.1.408 hce audit). */
internal val KOTLIN_HCE_WORDS = KOTLIN_SENSITIVENOTIF_WORDS + setOf(
    "HostApduService", "OffHostApduService", "CardEmulation", "NfcFCardEmulation",
    "AidGroup", "processCommandApdu", "sendResponseApdu", "notifyUnhandled",
    "isDefaultServiceForCategory", "isDefaultServiceForAid", "setPreferredService", "unsetPreferredService",
    "getAidsForService", "registerAidsForService", "removeAidsForService", "supportsAidPrefixRegistration",
    "setOffHostForService", "getOffHostForService", "getSelectionModeForCategory", "isCategorySupported",
    "getAids", "getCategory", "setCategoryForNextTap", "setNfcid2ForService",
    "getNfcid2ForService", "registerSystemCodeForService", "unregisterSystemCodeForService", "getSystemCodeForService",
    "isDefaultServiceForSystemCode", "FEATURE_NFC_HOST_CARD_EMULATION", "FEATURE_NFC_OFF_HOST_CARD_EMULATION", "FEATURE_NFC_HOST_CARD_EMULATION_NFCF",
    "ACTION_CHANGE_DEFAULT", "ACTION_CHANGE_OFFHOST_DEFAULT", "CATEGORY_PAYMENT", "CATEGORY_OTHER",
    "EXTRA_CATEGORY", "EXTRA_SERVICE_COMPONENT", "SELECTION_MODE_PREFER_DEFAULT", "SELECTION_MODE_ASK_IF_CONFLICT",
    "SELECTION_MODE_ALWAYS_ASK", "DEACTIVATION_LINK_LOSS", "DEACTIVATION_DESELECTED", "HostCardEmulation",
    "HostCardEmulationService", "ApduService", "ApduCommand", "ApduResponse",
    "CommandApdu", "ResponseApdu", "NfcManager", "onDeactivated"
)

/** HCE words beside the previous audit set. (v0.1.408 hce audit). */
internal val JAVA_HCE_WORDS = JAVA_SENSITIVENOTIF_WORDS + setOf(
    "HostApduService", "OffHostApduService", "CardEmulation", "NfcFCardEmulation",
    "AidGroup", "processCommandApdu", "sendResponseApdu", "notifyUnhandled",
    "isDefaultServiceForCategory", "isDefaultServiceForAid", "setPreferredService", "unsetPreferredService",
    "getAidsForService", "registerAidsForService", "removeAidsForService", "supportsAidPrefixRegistration",
    "setOffHostForService", "getOffHostForService", "getSelectionModeForCategory", "isCategorySupported",
    "getAids", "getCategory", "setCategoryForNextTap", "setNfcid2ForService",
    "getNfcid2ForService", "registerSystemCodeForService", "unregisterSystemCodeForService", "getSystemCodeForService",
    "isDefaultServiceForSystemCode", "FEATURE_NFC_HOST_CARD_EMULATION", "FEATURE_NFC_OFF_HOST_CARD_EMULATION", "FEATURE_NFC_HOST_CARD_EMULATION_NFCF",
    "ACTION_CHANGE_DEFAULT", "ACTION_CHANGE_OFFHOST_DEFAULT", "CATEGORY_PAYMENT", "CATEGORY_OTHER",
    "EXTRA_CATEGORY", "EXTRA_SERVICE_COMPONENT", "SELECTION_MODE_PREFER_DEFAULT", "SELECTION_MODE_ASK_IF_CONFLICT",
    "SELECTION_MODE_ALWAYS_ASK", "DEACTIVATION_LINK_LOSS", "DEACTIVATION_DESELECTED", "HostCardEmulation",
    "HostCardEmulationService", "ApduService", "ApduCommand", "ApduResponse",
    "CommandApdu", "ResponseApdu", "NfcManager", "onDeactivated"
)

/** HCE words beside the previous audit set. (v0.1.408 hce audit). */
internal val SCALA_HCE_WORDS = SCALA_SENSITIVENOTIF_WORDS + setOf(
    "HostApduService", "OffHostApduService", "CardEmulation", "NfcFCardEmulation",
    "AidGroup", "processCommandApdu", "sendResponseApdu", "notifyUnhandled",
    "isDefaultServiceForCategory", "isDefaultServiceForAid", "setPreferredService", "unsetPreferredService",
    "getAidsForService", "registerAidsForService", "removeAidsForService", "supportsAidPrefixRegistration",
    "setOffHostForService", "getOffHostForService", "getSelectionModeForCategory", "isCategorySupported",
    "getAids", "getCategory", "setCategoryForNextTap", "setNfcid2ForService",
    "getNfcid2ForService", "registerSystemCodeForService", "unregisterSystemCodeForService", "getSystemCodeForService",
    "isDefaultServiceForSystemCode", "FEATURE_NFC_HOST_CARD_EMULATION", "FEATURE_NFC_OFF_HOST_CARD_EMULATION", "FEATURE_NFC_HOST_CARD_EMULATION_NFCF",
    "ACTION_CHANGE_DEFAULT", "ACTION_CHANGE_OFFHOST_DEFAULT", "CATEGORY_PAYMENT", "CATEGORY_OTHER",
    "EXTRA_CATEGORY", "EXTRA_SERVICE_COMPONENT", "SELECTION_MODE_PREFER_DEFAULT", "SELECTION_MODE_ASK_IF_CONFLICT",
    "SELECTION_MODE_ALWAYS_ASK", "DEACTIVATION_LINK_LOSS", "DEACTIVATION_DESELECTED", "HostCardEmulation",
    "HostCardEmulationService", "ApduService", "ApduCommand", "ApduResponse",
    "CommandApdu", "ResponseApdu", "NfcManager", "onDeactivated"
)

/** HCE words beside the previous audit set. (v0.1.408 hce audit). */
internal val GROOVY_HCE_WORDS = GROOVY_SENSITIVENOTIF_WORDS + setOf(
    "HostApduService", "OffHostApduService", "CardEmulation", "NfcFCardEmulation",
    "AidGroup", "processCommandApdu", "sendResponseApdu", "notifyUnhandled",
    "isDefaultServiceForCategory", "isDefaultServiceForAid", "setPreferredService", "unsetPreferredService",
    "getAidsForService", "registerAidsForService", "removeAidsForService", "supportsAidPrefixRegistration",
    "setOffHostForService", "getOffHostForService", "getSelectionModeForCategory", "isCategorySupported",
    "getAids", "getCategory", "setCategoryForNextTap", "setNfcid2ForService",
    "getNfcid2ForService", "registerSystemCodeForService", "unregisterSystemCodeForService", "getSystemCodeForService",
    "isDefaultServiceForSystemCode", "FEATURE_NFC_HOST_CARD_EMULATION", "FEATURE_NFC_OFF_HOST_CARD_EMULATION", "FEATURE_NFC_HOST_CARD_EMULATION_NFCF",
    "ACTION_CHANGE_DEFAULT", "ACTION_CHANGE_OFFHOST_DEFAULT", "CATEGORY_PAYMENT", "CATEGORY_OTHER",
    "EXTRA_CATEGORY", "EXTRA_SERVICE_COMPONENT", "SELECTION_MODE_PREFER_DEFAULT", "SELECTION_MODE_ASK_IF_CONFLICT",
    "SELECTION_MODE_ALWAYS_ASK", "DEACTIVATION_LINK_LOSS", "DEACTIVATION_DESELECTED", "HostCardEmulation",
    "HostCardEmulationService", "ApduService", "ApduCommand", "ApduResponse",
    "CommandApdu", "ResponseApdu", "NfcManager", "onDeactivated"
)

/** Integrity words beside the previous audit set. (v0.1.409 integrity audit). */
internal val KOTLIN_INTEGRITY_WORDS = KOTLIN_HCE_WORDS + setOf(
    "IntegrityDialogTypeCode", "IntegrityDialogResponseCode", "StandardIntegrityDialogRequest", "SafetyNet",
    "SafetyNetApi", "AttestationResponse", "decodeIntegrityToken", "setIntegrityTokenResponse",
    "setStandardIntegrityResponse", "getDialogResponseCode", "showDialog", "verifyWithRecaptcha",
    "appRecognitionVerdict", "deviceRecognitionVerdict", "appLicensingVerdict", "appAccessRiskVerdict",
    "playProtectVerdict", "certificateSha256Digest", "requestPackageName", "recentDeviceActivity",
    "deviceActivityLevel", "MEETS_DEVICE_INTEGRITY", "MEETS_BASIC_INTEGRITY", "MEETS_STRONG_INTEGRITY",
    "MEETS_VIRTUAL_INTEGRITY", "PLAY_RECOGNIZED", "UNRECOGNIZED_VERSION", "UNLICENSED",
    "API_NOT_AVAILABLE", "NETWORK_ERROR", "PLAY_STORE_ACCOUNT_NOT_FOUND", "APP_NOT_INSTALLED",
    "PLAY_STORE_VERSION_OUTDATED", "PLAY_SERVICES_VERSION_OUTDATED", "CLOUD_PROJECT_NUMBER_IS_INVALID", "NONCE_TOO_SHORT",
    "NONCE_TOO_LONG", "NONCE_IS_NOT_BASE64", "CLIENT_TRANSIENT_ERROR", "REQUEST_HASH_TOO_LONG",
    "GET_LICENSED", "GET_INTEGRITY", "DIALOG_SUCCESSFUL", "DIALOG_CANCELLED",
    "DIALOG_FAILED", "DIALOG_UNAVAILABLE", "KeyAttestation", "DeviceAttestation",
    "appIntegrity", "deviceIntegrity", "accountDetails", "environmentDetails"
)

/** Integrity words beside the previous audit set. (v0.1.409 integrity audit). */
internal val JAVA_INTEGRITY_WORDS = JAVA_HCE_WORDS + setOf(
    "IntegrityDialogTypeCode", "IntegrityDialogResponseCode", "StandardIntegrityDialogRequest", "SafetyNet",
    "SafetyNetApi", "AttestationResponse", "decodeIntegrityToken", "setIntegrityTokenResponse",
    "setStandardIntegrityResponse", "getDialogResponseCode", "showDialog", "verifyWithRecaptcha",
    "appRecognitionVerdict", "deviceRecognitionVerdict", "appLicensingVerdict", "appAccessRiskVerdict",
    "playProtectVerdict", "certificateSha256Digest", "requestPackageName", "recentDeviceActivity",
    "deviceActivityLevel", "MEETS_DEVICE_INTEGRITY", "MEETS_BASIC_INTEGRITY", "MEETS_STRONG_INTEGRITY",
    "MEETS_VIRTUAL_INTEGRITY", "PLAY_RECOGNIZED", "UNRECOGNIZED_VERSION", "UNLICENSED",
    "API_NOT_AVAILABLE", "NETWORK_ERROR", "PLAY_STORE_ACCOUNT_NOT_FOUND", "APP_NOT_INSTALLED",
    "PLAY_STORE_VERSION_OUTDATED", "PLAY_SERVICES_VERSION_OUTDATED", "CLOUD_PROJECT_NUMBER_IS_INVALID", "NONCE_TOO_SHORT",
    "NONCE_TOO_LONG", "NONCE_IS_NOT_BASE64", "CLIENT_TRANSIENT_ERROR", "REQUEST_HASH_TOO_LONG",
    "GET_LICENSED", "GET_INTEGRITY", "DIALOG_SUCCESSFUL", "DIALOG_CANCELLED",
    "DIALOG_FAILED", "DIALOG_UNAVAILABLE", "KeyAttestation", "DeviceAttestation",
    "appIntegrity", "deviceIntegrity", "accountDetails", "environmentDetails"
)

/** Integrity words beside the previous audit set. (v0.1.409 integrity audit). */
internal val SCALA_INTEGRITY_WORDS = SCALA_HCE_WORDS + setOf(
    "IntegrityDialogTypeCode", "IntegrityDialogResponseCode", "StandardIntegrityDialogRequest", "SafetyNet",
    "SafetyNetApi", "AttestationResponse", "decodeIntegrityToken", "setIntegrityTokenResponse",
    "setStandardIntegrityResponse", "getDialogResponseCode", "showDialog", "verifyWithRecaptcha",
    "appRecognitionVerdict", "deviceRecognitionVerdict", "appLicensingVerdict", "appAccessRiskVerdict",
    "playProtectVerdict", "certificateSha256Digest", "requestPackageName", "recentDeviceActivity",
    "deviceActivityLevel", "MEETS_DEVICE_INTEGRITY", "MEETS_BASIC_INTEGRITY", "MEETS_STRONG_INTEGRITY",
    "MEETS_VIRTUAL_INTEGRITY", "PLAY_RECOGNIZED", "UNRECOGNIZED_VERSION", "UNLICENSED",
    "API_NOT_AVAILABLE", "NETWORK_ERROR", "PLAY_STORE_ACCOUNT_NOT_FOUND", "APP_NOT_INSTALLED",
    "PLAY_STORE_VERSION_OUTDATED", "PLAY_SERVICES_VERSION_OUTDATED", "CLOUD_PROJECT_NUMBER_IS_INVALID", "NONCE_TOO_SHORT",
    "NONCE_TOO_LONG", "NONCE_IS_NOT_BASE64", "CLIENT_TRANSIENT_ERROR", "REQUEST_HASH_TOO_LONG",
    "GET_LICENSED", "GET_INTEGRITY", "DIALOG_SUCCESSFUL", "DIALOG_CANCELLED",
    "DIALOG_FAILED", "DIALOG_UNAVAILABLE", "KeyAttestation", "DeviceAttestation",
    "appIntegrity", "deviceIntegrity", "accountDetails", "environmentDetails"
)

/** Integrity words beside the previous audit set. (v0.1.409 integrity audit). */
internal val GROOVY_INTEGRITY_WORDS = GROOVY_HCE_WORDS + setOf(
    "IntegrityDialogTypeCode", "IntegrityDialogResponseCode", "StandardIntegrityDialogRequest", "SafetyNet",
    "SafetyNetApi", "AttestationResponse", "decodeIntegrityToken", "setIntegrityTokenResponse",
    "setStandardIntegrityResponse", "getDialogResponseCode", "showDialog", "verifyWithRecaptcha",
    "appRecognitionVerdict", "deviceRecognitionVerdict", "appLicensingVerdict", "appAccessRiskVerdict",
    "playProtectVerdict", "certificateSha256Digest", "requestPackageName", "recentDeviceActivity",
    "deviceActivityLevel", "MEETS_DEVICE_INTEGRITY", "MEETS_BASIC_INTEGRITY", "MEETS_STRONG_INTEGRITY",
    "MEETS_VIRTUAL_INTEGRITY", "PLAY_RECOGNIZED", "UNRECOGNIZED_VERSION", "UNLICENSED",
    "API_NOT_AVAILABLE", "NETWORK_ERROR", "PLAY_STORE_ACCOUNT_NOT_FOUND", "APP_NOT_INSTALLED",
    "PLAY_STORE_VERSION_OUTDATED", "PLAY_SERVICES_VERSION_OUTDATED", "CLOUD_PROJECT_NUMBER_IS_INVALID", "NONCE_TOO_SHORT",
    "NONCE_TOO_LONG", "NONCE_IS_NOT_BASE64", "CLIENT_TRANSIENT_ERROR", "REQUEST_HASH_TOO_LONG",
    "GET_LICENSED", "GET_INTEGRITY", "DIALOG_SUCCESSFUL", "DIALOG_CANCELLED",
    "DIALOG_FAILED", "DIALOG_UNAVAILABLE", "KeyAttestation", "DeviceAttestation",
    "appIntegrity", "deviceIntegrity", "accountDetails", "environmentDetails"
)

/** Rcs words beside the previous audit set. (v0.1.410 rcs audit). */
internal val KOTLIN_RCS_WORDS = KOTLIN_INTEGRITY_WORDS + setOf(
    "RcsUceAdapter", "ImsManager", "ImsMmTelManager", "ImsRcsManager",
    "SipManager", "SipProfile", "SipAudioCall", "SipSession",
    "SipErrorCode", "SipException", "MmTelFeature", "RcsFeature",
    "ImsFeature", "ImsService", "ProvisioningManager", "RcsContactUceCapability",
    "RcsContactPresenceTuple", "SipDetails", "SipTransport", "FeatureTagState",
    "ImsStateCallback", "ImsRegistrationAttributes", "ImsException", "ImsReasonInfo",
    "ImsCallProfile", "ImsStreamMediaProfile", "CapabilityChangeRequest", "RegistrationManager",
    "getUceAdapter", "registerImsStateCallback", "unregisterImsStateCallback", "isVoWiFiSettingEnabled",
    "setVoWiFiSettingEnabled", "isCrossSimCallingEnabled", "setCrossSimCallingEnabled", "getRegistrationState",
    "requestCapabilities", "publishCapabilities", "makeAudioCall", "takeAudioCall",
    "createSipSession", "isVoipSupported", "isApiSupported", "isSipWifiOnly",
    "isImsRegistered", "getImsRegistrationTech", "isRcsProvisionedOnDevice", "getProvisioningIntValue",
    "FEATURE_TELEPHONY_IMS", "FEATURE_TELEPHONY_SIP", "FEATURE_TELEPHONY_SIP_VOIP", "CAPABILITY_TYPE_VOICE",
    "CAPABILITY_TYPE_VIDEO", "CAPABILITY_TYPE_UT", "CAPABILITY_TYPE_SMS", "CAPABILITY_TYPE_PRESENCE_UCE",
    "CAPABILITY_TYPE_OPTIONS_UCE", "IMS_REGISTRATION_TECH_LTE", "IMS_REGISTRATION_TECH_IWLAN", "IMS_REGISTRATION_TECH_NR",
    "WIFI_MODE_WIFI_ONLY", "WIFI_MODE_CELLULAR_PREFERRED", "WIFI_MODE_WIFI_PREFERRED", "ACTION_SIP_INCOMING_CALL",
    "FEATURE_TAG_MMTEL", "FEATURE_TAG_CHAT_IM", "FEATURE_TAG_FILE_TRANSFER", "FEATURE_TAG_GEOLOCATION_PUSH"
)

/** Rcs words beside the previous audit set. (v0.1.410 rcs audit). */
internal val JAVA_RCS_WORDS = JAVA_INTEGRITY_WORDS + setOf(
    "RcsUceAdapter", "ImsManager", "ImsMmTelManager", "ImsRcsManager",
    "SipManager", "SipProfile", "SipAudioCall", "SipSession",
    "SipErrorCode", "SipException", "MmTelFeature", "RcsFeature",
    "ImsFeature", "ImsService", "ProvisioningManager", "RcsContactUceCapability",
    "RcsContactPresenceTuple", "SipDetails", "SipTransport", "FeatureTagState",
    "ImsStateCallback", "ImsRegistrationAttributes", "ImsException", "ImsReasonInfo",
    "ImsCallProfile", "ImsStreamMediaProfile", "CapabilityChangeRequest", "RegistrationManager",
    "getUceAdapter", "registerImsStateCallback", "unregisterImsStateCallback", "isVoWiFiSettingEnabled",
    "setVoWiFiSettingEnabled", "isCrossSimCallingEnabled", "setCrossSimCallingEnabled", "getRegistrationState",
    "requestCapabilities", "publishCapabilities", "makeAudioCall", "takeAudioCall",
    "createSipSession", "isVoipSupported", "isApiSupported", "isSipWifiOnly",
    "isImsRegistered", "getImsRegistrationTech", "isRcsProvisionedOnDevice", "getProvisioningIntValue",
    "FEATURE_TELEPHONY_IMS", "FEATURE_TELEPHONY_SIP", "FEATURE_TELEPHONY_SIP_VOIP", "CAPABILITY_TYPE_VOICE",
    "CAPABILITY_TYPE_VIDEO", "CAPABILITY_TYPE_UT", "CAPABILITY_TYPE_SMS", "CAPABILITY_TYPE_PRESENCE_UCE",
    "CAPABILITY_TYPE_OPTIONS_UCE", "IMS_REGISTRATION_TECH_LTE", "IMS_REGISTRATION_TECH_IWLAN", "IMS_REGISTRATION_TECH_NR",
    "WIFI_MODE_WIFI_ONLY", "WIFI_MODE_CELLULAR_PREFERRED", "WIFI_MODE_WIFI_PREFERRED", "ACTION_SIP_INCOMING_CALL",
    "FEATURE_TAG_MMTEL", "FEATURE_TAG_CHAT_IM", "FEATURE_TAG_FILE_TRANSFER", "FEATURE_TAG_GEOLOCATION_PUSH"
)

/** Rcs words beside the previous audit set. (v0.1.410 rcs audit). */
internal val SCALA_RCS_WORDS = SCALA_INTEGRITY_WORDS + setOf(
    "RcsUceAdapter", "ImsManager", "ImsMmTelManager", "ImsRcsManager",
    "SipManager", "SipProfile", "SipAudioCall", "SipSession",
    "SipErrorCode", "SipException", "MmTelFeature", "RcsFeature",
    "ImsFeature", "ImsService", "ProvisioningManager", "RcsContactUceCapability",
    "RcsContactPresenceTuple", "SipDetails", "SipTransport", "FeatureTagState",
    "ImsStateCallback", "ImsRegistrationAttributes", "ImsException", "ImsReasonInfo",
    "ImsCallProfile", "ImsStreamMediaProfile", "CapabilityChangeRequest", "RegistrationManager",
    "getUceAdapter", "registerImsStateCallback", "unregisterImsStateCallback", "isVoWiFiSettingEnabled",
    "setVoWiFiSettingEnabled", "isCrossSimCallingEnabled", "setCrossSimCallingEnabled", "getRegistrationState",
    "requestCapabilities", "publishCapabilities", "makeAudioCall", "takeAudioCall",
    "createSipSession", "isVoipSupported", "isApiSupported", "isSipWifiOnly",
    "isImsRegistered", "getImsRegistrationTech", "isRcsProvisionedOnDevice", "getProvisioningIntValue",
    "FEATURE_TELEPHONY_IMS", "FEATURE_TELEPHONY_SIP", "FEATURE_TELEPHONY_SIP_VOIP", "CAPABILITY_TYPE_VOICE",
    "CAPABILITY_TYPE_VIDEO", "CAPABILITY_TYPE_UT", "CAPABILITY_TYPE_SMS", "CAPABILITY_TYPE_PRESENCE_UCE",
    "CAPABILITY_TYPE_OPTIONS_UCE", "IMS_REGISTRATION_TECH_LTE", "IMS_REGISTRATION_TECH_IWLAN", "IMS_REGISTRATION_TECH_NR",
    "WIFI_MODE_WIFI_ONLY", "WIFI_MODE_CELLULAR_PREFERRED", "WIFI_MODE_WIFI_PREFERRED", "ACTION_SIP_INCOMING_CALL",
    "FEATURE_TAG_MMTEL", "FEATURE_TAG_CHAT_IM", "FEATURE_TAG_FILE_TRANSFER", "FEATURE_TAG_GEOLOCATION_PUSH"
)

/** Rcs words beside the previous audit set. (v0.1.410 rcs audit). */
internal val GROOVY_RCS_WORDS = GROOVY_INTEGRITY_WORDS + setOf(
    "RcsUceAdapter", "ImsManager", "ImsMmTelManager", "ImsRcsManager",
    "SipManager", "SipProfile", "SipAudioCall", "SipSession",
    "SipErrorCode", "SipException", "MmTelFeature", "RcsFeature",
    "ImsFeature", "ImsService", "ProvisioningManager", "RcsContactUceCapability",
    "RcsContactPresenceTuple", "SipDetails", "SipTransport", "FeatureTagState",
    "ImsStateCallback", "ImsRegistrationAttributes", "ImsException", "ImsReasonInfo",
    "ImsCallProfile", "ImsStreamMediaProfile", "CapabilityChangeRequest", "RegistrationManager",
    "getUceAdapter", "registerImsStateCallback", "unregisterImsStateCallback", "isVoWiFiSettingEnabled",
    "setVoWiFiSettingEnabled", "isCrossSimCallingEnabled", "setCrossSimCallingEnabled", "getRegistrationState",
    "requestCapabilities", "publishCapabilities", "makeAudioCall", "takeAudioCall",
    "createSipSession", "isVoipSupported", "isApiSupported", "isSipWifiOnly",
    "isImsRegistered", "getImsRegistrationTech", "isRcsProvisionedOnDevice", "getProvisioningIntValue",
    "FEATURE_TELEPHONY_IMS", "FEATURE_TELEPHONY_SIP", "FEATURE_TELEPHONY_SIP_VOIP", "CAPABILITY_TYPE_VOICE",
    "CAPABILITY_TYPE_VIDEO", "CAPABILITY_TYPE_UT", "CAPABILITY_TYPE_SMS", "CAPABILITY_TYPE_PRESENCE_UCE",
    "CAPABILITY_TYPE_OPTIONS_UCE", "IMS_REGISTRATION_TECH_LTE", "IMS_REGISTRATION_TECH_IWLAN", "IMS_REGISTRATION_TECH_NR",
    "WIFI_MODE_WIFI_ONLY", "WIFI_MODE_CELLULAR_PREFERRED", "WIFI_MODE_WIFI_PREFERRED", "ACTION_SIP_INCOMING_CALL",
    "FEATURE_TAG_MMTEL", "FEATURE_TAG_CHAT_IM", "FEATURE_TAG_FILE_TRANSFER", "FEATURE_TAG_GEOLOCATION_PUSH"
)

/** Voicemail words beside the previous audit set. (v0.1.411 voicemail audit). */
internal val KOTLIN_VOICEMAIL_WORDS = KOTLIN_RCS_WORDS + setOf(
    "VisualVoicemailTask", "VisualVoicemailSmsFilterSettings", "Voicemails", "onCellServiceConnected",
    "onSimRemoved", "onSmsReceived", "setVisualVoicemailSmsFilterSettings", "getVisualVoicemailPackageName",
    "sendVisualVoicemailSms", "getVoicemailRingtoneUri", "isVoicemailVibrationEnabled", "setVoicemailRingtoneUri",
    "setVoicemailVibrationEnabled", "ACTION_NEW_VOICEMAIL", "ACTION_FETCH_VOICEMAIL", "ACTION_SYNC_VOICEMAIL",
    "ACTION_CONFIGURE_VOICEMAIL", "PARAM_KEY_SOURCE_PACKAGE", "IS_OMTP_VOICEMAIL", "PHONE_ACCOUNT_COMPONENT_NAME",
    "PHONE_ACCOUNT_ID", "CONFIGURATION_STATE", "CONFIGURATION_STATE_OK", "CONFIGURATION_STATE_NOT_CONFIGURED",
    "CONFIGURATION_STATE_CAN_BE_CONFIGURED", "CONFIGURATION_STATE_CONFIGURING", "CONFIGURATION_STATE_FAILED", "CONFIGURATION_STATE_DISABLED",
    "DATA_CHANNEL_STATE", "DATA_CHANNEL_STATE_OK", "DATA_CHANNEL_STATE_NO_CONNECTION", "DATA_CHANNEL_STATE_BAD_CONFIGURATION",
    "DATA_CHANNEL_STATE_COMMUNICATION_ERROR", "DATA_CHANNEL_STATE_NO_CONNECTION_CELLULAR_REQUIRED", "DATA_CHANNEL_STATE_SERVER_CONNECTION_ERROR", "DATA_CHANNEL_STATE_SERVER_ERROR",
    "NOTIFICATION_CHANNEL_STATE", "NOTIFICATION_CHANNEL_STATE_OK", "NOTIFICATION_CHANNEL_STATE_NO_CONNECTION", "NOTIFICATION_CHANNEL_STATE_MESSAGE_WAITING",
    "QUOTA_OCCUPIED", "QUOTA_TOTAL", "QUOTA_UNAVAILABLE", "VOICEMAIL_ACCESS_URI",
    "BIND_VISUAL_VOICEMAIL_SERVICE", "DESTINATION_PORT_ANY", "DESTINATION_PORT_DATA_SMS"
)

/** Voicemail words beside the previous audit set. (v0.1.411 voicemail audit). */
internal val JAVA_VOICEMAIL_WORDS = JAVA_RCS_WORDS + setOf(
    "VisualVoicemailTask", "VisualVoicemailSmsFilterSettings", "Voicemails", "onCellServiceConnected",
    "onSimRemoved", "onSmsReceived", "setVisualVoicemailSmsFilterSettings", "getVisualVoicemailPackageName",
    "sendVisualVoicemailSms", "getVoicemailRingtoneUri", "isVoicemailVibrationEnabled", "setVoicemailRingtoneUri",
    "setVoicemailVibrationEnabled", "ACTION_NEW_VOICEMAIL", "ACTION_FETCH_VOICEMAIL", "ACTION_SYNC_VOICEMAIL",
    "ACTION_CONFIGURE_VOICEMAIL", "PARAM_KEY_SOURCE_PACKAGE", "IS_OMTP_VOICEMAIL", "PHONE_ACCOUNT_COMPONENT_NAME",
    "PHONE_ACCOUNT_ID", "CONFIGURATION_STATE", "CONFIGURATION_STATE_OK", "CONFIGURATION_STATE_NOT_CONFIGURED",
    "CONFIGURATION_STATE_CAN_BE_CONFIGURED", "CONFIGURATION_STATE_CONFIGURING", "CONFIGURATION_STATE_FAILED", "CONFIGURATION_STATE_DISABLED",
    "DATA_CHANNEL_STATE", "DATA_CHANNEL_STATE_OK", "DATA_CHANNEL_STATE_NO_CONNECTION", "DATA_CHANNEL_STATE_BAD_CONFIGURATION",
    "DATA_CHANNEL_STATE_COMMUNICATION_ERROR", "DATA_CHANNEL_STATE_NO_CONNECTION_CELLULAR_REQUIRED", "DATA_CHANNEL_STATE_SERVER_CONNECTION_ERROR", "DATA_CHANNEL_STATE_SERVER_ERROR",
    "NOTIFICATION_CHANNEL_STATE", "NOTIFICATION_CHANNEL_STATE_OK", "NOTIFICATION_CHANNEL_STATE_NO_CONNECTION", "NOTIFICATION_CHANNEL_STATE_MESSAGE_WAITING",
    "QUOTA_OCCUPIED", "QUOTA_TOTAL", "QUOTA_UNAVAILABLE", "VOICEMAIL_ACCESS_URI",
    "BIND_VISUAL_VOICEMAIL_SERVICE", "DESTINATION_PORT_ANY", "DESTINATION_PORT_DATA_SMS"
)

/** Voicemail words beside the previous audit set. (v0.1.411 voicemail audit). */
internal val SCALA_VOICEMAIL_WORDS = SCALA_RCS_WORDS + setOf(
    "VisualVoicemailTask", "VisualVoicemailSmsFilterSettings", "Voicemails", "onCellServiceConnected",
    "onSimRemoved", "onSmsReceived", "setVisualVoicemailSmsFilterSettings", "getVisualVoicemailPackageName",
    "sendVisualVoicemailSms", "getVoicemailRingtoneUri", "isVoicemailVibrationEnabled", "setVoicemailRingtoneUri",
    "setVoicemailVibrationEnabled", "ACTION_NEW_VOICEMAIL", "ACTION_FETCH_VOICEMAIL", "ACTION_SYNC_VOICEMAIL",
    "ACTION_CONFIGURE_VOICEMAIL", "PARAM_KEY_SOURCE_PACKAGE", "IS_OMTP_VOICEMAIL", "PHONE_ACCOUNT_COMPONENT_NAME",
    "PHONE_ACCOUNT_ID", "CONFIGURATION_STATE", "CONFIGURATION_STATE_OK", "CONFIGURATION_STATE_NOT_CONFIGURED",
    "CONFIGURATION_STATE_CAN_BE_CONFIGURED", "CONFIGURATION_STATE_CONFIGURING", "CONFIGURATION_STATE_FAILED", "CONFIGURATION_STATE_DISABLED",
    "DATA_CHANNEL_STATE", "DATA_CHANNEL_STATE_OK", "DATA_CHANNEL_STATE_NO_CONNECTION", "DATA_CHANNEL_STATE_BAD_CONFIGURATION",
    "DATA_CHANNEL_STATE_COMMUNICATION_ERROR", "DATA_CHANNEL_STATE_NO_CONNECTION_CELLULAR_REQUIRED", "DATA_CHANNEL_STATE_SERVER_CONNECTION_ERROR", "DATA_CHANNEL_STATE_SERVER_ERROR",
    "NOTIFICATION_CHANNEL_STATE", "NOTIFICATION_CHANNEL_STATE_OK", "NOTIFICATION_CHANNEL_STATE_NO_CONNECTION", "NOTIFICATION_CHANNEL_STATE_MESSAGE_WAITING",
    "QUOTA_OCCUPIED", "QUOTA_TOTAL", "QUOTA_UNAVAILABLE", "VOICEMAIL_ACCESS_URI",
    "BIND_VISUAL_VOICEMAIL_SERVICE", "DESTINATION_PORT_ANY", "DESTINATION_PORT_DATA_SMS"
)

/** Voicemail words beside the previous audit set. (v0.1.411 voicemail audit). */
internal val GROOVY_VOICEMAIL_WORDS = GROOVY_RCS_WORDS + setOf(
    "VisualVoicemailTask", "VisualVoicemailSmsFilterSettings", "Voicemails", "onCellServiceConnected",
    "onSimRemoved", "onSmsReceived", "setVisualVoicemailSmsFilterSettings", "getVisualVoicemailPackageName",
    "sendVisualVoicemailSms", "getVoicemailRingtoneUri", "isVoicemailVibrationEnabled", "setVoicemailRingtoneUri",
    "setVoicemailVibrationEnabled", "ACTION_NEW_VOICEMAIL", "ACTION_FETCH_VOICEMAIL", "ACTION_SYNC_VOICEMAIL",
    "ACTION_CONFIGURE_VOICEMAIL", "PARAM_KEY_SOURCE_PACKAGE", "IS_OMTP_VOICEMAIL", "PHONE_ACCOUNT_COMPONENT_NAME",
    "PHONE_ACCOUNT_ID", "CONFIGURATION_STATE", "CONFIGURATION_STATE_OK", "CONFIGURATION_STATE_NOT_CONFIGURED",
    "CONFIGURATION_STATE_CAN_BE_CONFIGURED", "CONFIGURATION_STATE_CONFIGURING", "CONFIGURATION_STATE_FAILED", "CONFIGURATION_STATE_DISABLED",
    "DATA_CHANNEL_STATE", "DATA_CHANNEL_STATE_OK", "DATA_CHANNEL_STATE_NO_CONNECTION", "DATA_CHANNEL_STATE_BAD_CONFIGURATION",
    "DATA_CHANNEL_STATE_COMMUNICATION_ERROR", "DATA_CHANNEL_STATE_NO_CONNECTION_CELLULAR_REQUIRED", "DATA_CHANNEL_STATE_SERVER_CONNECTION_ERROR", "DATA_CHANNEL_STATE_SERVER_ERROR",
    "NOTIFICATION_CHANNEL_STATE", "NOTIFICATION_CHANNEL_STATE_OK", "NOTIFICATION_CHANNEL_STATE_NO_CONNECTION", "NOTIFICATION_CHANNEL_STATE_MESSAGE_WAITING",
    "QUOTA_OCCUPIED", "QUOTA_TOTAL", "QUOTA_UNAVAILABLE", "VOICEMAIL_ACCESS_URI",
    "BIND_VISUAL_VOICEMAIL_SERVICE", "DESTINATION_PORT_ANY", "DESTINATION_PORT_DATA_SMS"
)

/** Call recording words beside the previous audit set. (v0.1.412 call recording audit). */
internal val KOTLIN_CALLRECORD_WORDS = KOTLIN_VOICEMAIL_WORDS + setOf(
    "CallRecording", "CallRecorder", "CallRecordingStartedEvent", "CallRecordingStoppedEvent",
    "CallRecordingReadyEvent", "CallRecordingFailedEvent", "isCallRecordingEnabled", "startRecording",
    "stopRecording", "VOICE_CALL", "VOICE_COMMUNICATION", "VOICE_UPLINK",
    "VOICE_DOWNLINK", "VOICE_RECOGNITION", "VOICE_PERFORMANCE", "REMOTE_SUBMIX",
    "UNPROCESSED", "CAMCORDER", "RECORD_AUDIO", "CAPTURE_AUDIO_HOTWORD",
    "MODIFY_AUDIO_SETTINGS", "MODIFY_AUDIO_ROUTING", "MANAGE_ONGOING_CALLS", "ANSWER_PHONE_CALLS",
    "FOREGROUND_SERVICE_MICROPHONE", "FOREGROUND_SERVICE_PHONE_CALL", "MODE_IN_CALL", "MODE_IN_COMMUNICATION",
    "MODE_RINGTONE", "MODE_CALL_SCREENING", "MODE_CALL_REDIRECT", "USAGE_VOICE_COMMUNICATION",
    "USAGE_VOICE_COMMUNICATION_SIGNALLING", "STREAM_VOICE_CALL", "STREAM_BLUETOOTH_SCO", "CHANNEL_IN_VOICE_UPLINK",
    "CHANNEL_IN_VOICE_DNLINK", "CHANNEL_IN_MONO", "CHANNEL_IN_STEREO", "AudioRecordingCallback",
    "AudioRecordingMonitor", "getActiveRecordingConfigurations", "getActiveRecordingConfiguration", "registerAudioRecordingCallback",
    "unregisterAudioRecordingCallback", "onRecordingConfigChanged", "AudioPlaybackCaptureConfiguration", "ALLOW_CAPTURE_BY_ALL",
    "ALLOW_CAPTURE_BY_SYSTEM", "ALLOW_CAPTURE_BY_NONE", "getRecordingState", "RECORDSTATE_RECORDING",
    "RECORDSTATE_STOPPED", "getMinBufferSize", "OnRecordPositionUpdateListener", "setAudioEncoder",
    "setOutputFormat", "setAudioChannels", "setAudioSamplingRate", "setAudioEncodingBitRate",
    "isMicrophoneMute", "setMicrophoneMute", "isSpeakerphoneOn", "setSpeakerphoneOn",
    "startBluetoothSco", "stopBluetoothSco", "isBluetoothScoOn", "setCommunicationDevice",
    "clearCommunicationDevice", "getAvailableCommunicationDevices"
)

/** Call recording words beside the previous audit set. (v0.1.412 call recording audit). */
internal val JAVA_CALLRECORD_WORDS = JAVA_VOICEMAIL_WORDS + setOf(
    "CallRecording", "CallRecorder", "CallRecordingStartedEvent", "CallRecordingStoppedEvent",
    "CallRecordingReadyEvent", "CallRecordingFailedEvent", "isCallRecordingEnabled", "startRecording",
    "stopRecording", "VOICE_CALL", "VOICE_COMMUNICATION", "VOICE_UPLINK",
    "VOICE_DOWNLINK", "VOICE_RECOGNITION", "VOICE_PERFORMANCE", "REMOTE_SUBMIX",
    "UNPROCESSED", "CAMCORDER", "RECORD_AUDIO", "CAPTURE_AUDIO_HOTWORD",
    "MODIFY_AUDIO_SETTINGS", "MODIFY_AUDIO_ROUTING", "MANAGE_ONGOING_CALLS", "ANSWER_PHONE_CALLS",
    "FOREGROUND_SERVICE_MICROPHONE", "FOREGROUND_SERVICE_PHONE_CALL", "MODE_IN_CALL", "MODE_IN_COMMUNICATION",
    "MODE_RINGTONE", "MODE_CALL_SCREENING", "MODE_CALL_REDIRECT", "USAGE_VOICE_COMMUNICATION",
    "USAGE_VOICE_COMMUNICATION_SIGNALLING", "STREAM_VOICE_CALL", "STREAM_BLUETOOTH_SCO", "CHANNEL_IN_VOICE_UPLINK",
    "CHANNEL_IN_VOICE_DNLINK", "CHANNEL_IN_MONO", "CHANNEL_IN_STEREO", "AudioRecordingCallback",
    "AudioRecordingMonitor", "getActiveRecordingConfigurations", "getActiveRecordingConfiguration", "registerAudioRecordingCallback",
    "unregisterAudioRecordingCallback", "onRecordingConfigChanged", "AudioPlaybackCaptureConfiguration", "ALLOW_CAPTURE_BY_ALL",
    "ALLOW_CAPTURE_BY_SYSTEM", "ALLOW_CAPTURE_BY_NONE", "getRecordingState", "RECORDSTATE_RECORDING",
    "RECORDSTATE_STOPPED", "getMinBufferSize", "OnRecordPositionUpdateListener", "setAudioEncoder",
    "setOutputFormat", "setAudioChannels", "setAudioSamplingRate", "setAudioEncodingBitRate",
    "isMicrophoneMute", "setMicrophoneMute", "isSpeakerphoneOn", "setSpeakerphoneOn",
    "startBluetoothSco", "stopBluetoothSco", "isBluetoothScoOn", "setCommunicationDevice",
    "clearCommunicationDevice", "getAvailableCommunicationDevices"
)

/** Call recording words beside the previous audit set. (v0.1.412 call recording audit). */
internal val SCALA_CALLRECORD_WORDS = SCALA_VOICEMAIL_WORDS + setOf(
    "CallRecording", "CallRecorder", "CallRecordingStartedEvent", "CallRecordingStoppedEvent",
    "CallRecordingReadyEvent", "CallRecordingFailedEvent", "isCallRecordingEnabled", "startRecording",
    "stopRecording", "VOICE_CALL", "VOICE_COMMUNICATION", "VOICE_UPLINK",
    "VOICE_DOWNLINK", "VOICE_RECOGNITION", "VOICE_PERFORMANCE", "REMOTE_SUBMIX",
    "UNPROCESSED", "CAMCORDER", "RECORD_AUDIO", "CAPTURE_AUDIO_HOTWORD",
    "MODIFY_AUDIO_SETTINGS", "MODIFY_AUDIO_ROUTING", "MANAGE_ONGOING_CALLS", "ANSWER_PHONE_CALLS",
    "FOREGROUND_SERVICE_MICROPHONE", "FOREGROUND_SERVICE_PHONE_CALL", "MODE_IN_CALL", "MODE_IN_COMMUNICATION",
    "MODE_RINGTONE", "MODE_CALL_SCREENING", "MODE_CALL_REDIRECT", "USAGE_VOICE_COMMUNICATION",
    "USAGE_VOICE_COMMUNICATION_SIGNALLING", "STREAM_VOICE_CALL", "STREAM_BLUETOOTH_SCO", "CHANNEL_IN_VOICE_UPLINK",
    "CHANNEL_IN_VOICE_DNLINK", "CHANNEL_IN_MONO", "CHANNEL_IN_STEREO", "AudioRecordingCallback",
    "AudioRecordingMonitor", "getActiveRecordingConfigurations", "getActiveRecordingConfiguration", "registerAudioRecordingCallback",
    "unregisterAudioRecordingCallback", "onRecordingConfigChanged", "AudioPlaybackCaptureConfiguration", "ALLOW_CAPTURE_BY_ALL",
    "ALLOW_CAPTURE_BY_SYSTEM", "ALLOW_CAPTURE_BY_NONE", "getRecordingState", "RECORDSTATE_RECORDING",
    "RECORDSTATE_STOPPED", "getMinBufferSize", "OnRecordPositionUpdateListener", "setAudioEncoder",
    "setOutputFormat", "setAudioChannels", "setAudioSamplingRate", "setAudioEncodingBitRate",
    "isMicrophoneMute", "setMicrophoneMute", "isSpeakerphoneOn", "setSpeakerphoneOn",
    "startBluetoothSco", "stopBluetoothSco", "isBluetoothScoOn", "setCommunicationDevice",
    "clearCommunicationDevice", "getAvailableCommunicationDevices"
)

/** Call recording words beside the previous audit set. (v0.1.412 call recording audit). */
internal val GROOVY_CALLRECORD_WORDS = GROOVY_VOICEMAIL_WORDS + setOf(
    "CallRecording", "CallRecorder", "CallRecordingStartedEvent", "CallRecordingStoppedEvent",
    "CallRecordingReadyEvent", "CallRecordingFailedEvent", "isCallRecordingEnabled", "startRecording",
    "stopRecording", "VOICE_CALL", "VOICE_COMMUNICATION", "VOICE_UPLINK",
    "VOICE_DOWNLINK", "VOICE_RECOGNITION", "VOICE_PERFORMANCE", "REMOTE_SUBMIX",
    "UNPROCESSED", "CAMCORDER", "RECORD_AUDIO", "CAPTURE_AUDIO_HOTWORD",
    "MODIFY_AUDIO_SETTINGS", "MODIFY_AUDIO_ROUTING", "MANAGE_ONGOING_CALLS", "ANSWER_PHONE_CALLS",
    "FOREGROUND_SERVICE_MICROPHONE", "FOREGROUND_SERVICE_PHONE_CALL", "MODE_IN_CALL", "MODE_IN_COMMUNICATION",
    "MODE_RINGTONE", "MODE_CALL_SCREENING", "MODE_CALL_REDIRECT", "USAGE_VOICE_COMMUNICATION",
    "USAGE_VOICE_COMMUNICATION_SIGNALLING", "STREAM_VOICE_CALL", "STREAM_BLUETOOTH_SCO", "CHANNEL_IN_VOICE_UPLINK",
    "CHANNEL_IN_VOICE_DNLINK", "CHANNEL_IN_MONO", "CHANNEL_IN_STEREO", "AudioRecordingCallback",
    "AudioRecordingMonitor", "getActiveRecordingConfigurations", "getActiveRecordingConfiguration", "registerAudioRecordingCallback",
    "unregisterAudioRecordingCallback", "onRecordingConfigChanged", "AudioPlaybackCaptureConfiguration", "ALLOW_CAPTURE_BY_ALL",
    "ALLOW_CAPTURE_BY_SYSTEM", "ALLOW_CAPTURE_BY_NONE", "getRecordingState", "RECORDSTATE_RECORDING",
    "RECORDSTATE_STOPPED", "getMinBufferSize", "OnRecordPositionUpdateListener", "setAudioEncoder",
    "setOutputFormat", "setAudioChannels", "setAudioSamplingRate", "setAudioEncodingBitRate",
    "isMicrophoneMute", "setMicrophoneMute", "isSpeakerphoneOn", "setSpeakerphoneOn",
    "startBluetoothSco", "stopBluetoothSco", "isBluetoothScoOn", "setCommunicationDevice",
    "clearCommunicationDevice", "getAvailableCommunicationDevices"
)

/** Split install words beside the previous audit set. (v0.1.413 split install audit). */
internal val KOTLIN_SPLITINSTALL_WORDS = KOTLIN_CALLRECORD_WORDS + setOf(
    "SplitInstallHelper", "SplitCompatApplication", "AssetLocation", "AssetPackException",
    "AssetPackStorageMethod", "MissingSplitsDetectingApplication", "DeferredComponentManager", "PlayStoreDeferredComponentManager",
    "FlutterPlayStoreSplitApplication", "PlayStoreDynamicFeatureManager", "SplitInstallManagerPreLollipopExtensions", "registerListener",
    "unregisterListener", "addModule", "addLanguage", "deferredLanguageInstall",
    "deferredLanguageUninstall", "startConfirmationDialogForResult", "requestInstall", "requestDeferredInstall",
    "requestDeferredLanguageInstall", "requestCancelInstall", "requestSessionState", "requestSessionStates",
    "requestProgressFlow", "loadLibrary", "updateAppInfo", "getSplitApkPath",
    "installActivity", "packStates", "totalBytes", "assetsPath",
    "packSize", "sessionId", "errorCode", "PENDING",
    "DOWNLOADING", "DOWNLOADED", "INSTALLING", "INSTALLED",
    "FAILED", "CANCELED", "CANCELING", "REQUIRES_USER_CONFIRMATION",
    "TRANSFERRING", "COMPLETED", "WAITING_FOR_WIFI", "NOT_INSTALLED",
    "NO_ERROR", "ACTIVE_SESSIONS_LIMIT_EXCEEDED", "MODULE_UNAVAILABLE", "INVALID_REQUEST",
    "SESSION_NOT_FOUND", "ACCESS_DENIED", "INCOMPATIBLE_WITH_EXISTING_SESSION", "SERVICE_DIED",
    "INSUFFICIENT_STORAGE", "SPLITCOMPAT_EMULATION_ERROR", "SPLITCOMPAT_VERIFICATION_ERROR", "SPLITCOMPAT_COPY_ERROR",
    "INTERNAL_ERROR", "APP_UNAVAILABLE", "UNAVAILABLE", "DOWNLOAD_NOT_FOUND",
    "NETWORK_UNRESTRICTED", "APP_NOT_OWNED", "CONFIRMATION_NOT_REQUIRED", "UNRECOGNIZED_INSTALLATION",
    "STORAGE_FILES", "APK_ASSETS"
)

/** Split install words beside the previous audit set. (v0.1.413 split install audit). */
internal val JAVA_SPLITINSTALL_WORDS = JAVA_CALLRECORD_WORDS + setOf(
    "SplitInstallHelper", "SplitCompatApplication", "AssetLocation", "AssetPackException",
    "AssetPackStorageMethod", "MissingSplitsDetectingApplication", "DeferredComponentManager", "PlayStoreDeferredComponentManager",
    "FlutterPlayStoreSplitApplication", "PlayStoreDynamicFeatureManager", "SplitInstallManagerPreLollipopExtensions", "registerListener",
    "unregisterListener", "addModule", "addLanguage", "deferredLanguageInstall",
    "deferredLanguageUninstall", "startConfirmationDialogForResult", "requestInstall", "requestDeferredInstall",
    "requestDeferredLanguageInstall", "requestCancelInstall", "requestSessionState", "requestSessionStates",
    "requestProgressFlow", "loadLibrary", "updateAppInfo", "getSplitApkPath",
    "installActivity", "packStates", "totalBytes", "assetsPath",
    "packSize", "sessionId", "errorCode", "PENDING",
    "DOWNLOADING", "DOWNLOADED", "INSTALLING", "INSTALLED",
    "FAILED", "CANCELED", "CANCELING", "REQUIRES_USER_CONFIRMATION",
    "TRANSFERRING", "COMPLETED", "WAITING_FOR_WIFI", "NOT_INSTALLED",
    "NO_ERROR", "ACTIVE_SESSIONS_LIMIT_EXCEEDED", "MODULE_UNAVAILABLE", "INVALID_REQUEST",
    "SESSION_NOT_FOUND", "ACCESS_DENIED", "INCOMPATIBLE_WITH_EXISTING_SESSION", "SERVICE_DIED",
    "INSUFFICIENT_STORAGE", "SPLITCOMPAT_EMULATION_ERROR", "SPLITCOMPAT_VERIFICATION_ERROR", "SPLITCOMPAT_COPY_ERROR",
    "INTERNAL_ERROR", "APP_UNAVAILABLE", "UNAVAILABLE", "DOWNLOAD_NOT_FOUND",
    "NETWORK_UNRESTRICTED", "APP_NOT_OWNED", "CONFIRMATION_NOT_REQUIRED", "UNRECOGNIZED_INSTALLATION",
    "STORAGE_FILES", "APK_ASSETS"
)

/** Split install words beside the previous audit set. (v0.1.413 split install audit). */
internal val SCALA_SPLITINSTALL_WORDS = SCALA_CALLRECORD_WORDS + setOf(
    "SplitInstallHelper", "SplitCompatApplication", "AssetLocation", "AssetPackException",
    "AssetPackStorageMethod", "MissingSplitsDetectingApplication", "DeferredComponentManager", "PlayStoreDeferredComponentManager",
    "FlutterPlayStoreSplitApplication", "PlayStoreDynamicFeatureManager", "SplitInstallManagerPreLollipopExtensions", "registerListener",
    "unregisterListener", "addModule", "addLanguage", "deferredLanguageInstall",
    "deferredLanguageUninstall", "startConfirmationDialogForResult", "requestInstall", "requestDeferredInstall",
    "requestDeferredLanguageInstall", "requestCancelInstall", "requestSessionState", "requestSessionStates",
    "requestProgressFlow", "loadLibrary", "updateAppInfo", "getSplitApkPath",
    "installActivity", "packStates", "totalBytes", "assetsPath",
    "packSize", "sessionId", "errorCode", "PENDING",
    "DOWNLOADING", "DOWNLOADED", "INSTALLING", "INSTALLED",
    "FAILED", "CANCELED", "CANCELING", "REQUIRES_USER_CONFIRMATION",
    "TRANSFERRING", "COMPLETED", "WAITING_FOR_WIFI", "NOT_INSTALLED",
    "NO_ERROR", "ACTIVE_SESSIONS_LIMIT_EXCEEDED", "MODULE_UNAVAILABLE", "INVALID_REQUEST",
    "SESSION_NOT_FOUND", "ACCESS_DENIED", "INCOMPATIBLE_WITH_EXISTING_SESSION", "SERVICE_DIED",
    "INSUFFICIENT_STORAGE", "SPLITCOMPAT_EMULATION_ERROR", "SPLITCOMPAT_VERIFICATION_ERROR", "SPLITCOMPAT_COPY_ERROR",
    "INTERNAL_ERROR", "APP_UNAVAILABLE", "UNAVAILABLE", "DOWNLOAD_NOT_FOUND",
    "NETWORK_UNRESTRICTED", "APP_NOT_OWNED", "CONFIRMATION_NOT_REQUIRED", "UNRECOGNIZED_INSTALLATION",
    "STORAGE_FILES", "APK_ASSETS"
)

/** Split install words beside the previous audit set. (v0.1.413 split install audit). */
internal val GROOVY_SPLITINSTALL_WORDS = GROOVY_CALLRECORD_WORDS + setOf(
    "SplitInstallHelper", "SplitCompatApplication", "AssetLocation", "AssetPackException",
    "AssetPackStorageMethod", "MissingSplitsDetectingApplication", "DeferredComponentManager", "PlayStoreDeferredComponentManager",
    "FlutterPlayStoreSplitApplication", "PlayStoreDynamicFeatureManager", "SplitInstallManagerPreLollipopExtensions", "registerListener",
    "unregisterListener", "addModule", "addLanguage", "deferredLanguageInstall",
    "deferredLanguageUninstall", "startConfirmationDialogForResult", "requestInstall", "requestDeferredInstall",
    "requestDeferredLanguageInstall", "requestCancelInstall", "requestSessionState", "requestSessionStates",
    "requestProgressFlow", "loadLibrary", "updateAppInfo", "getSplitApkPath",
    "installActivity", "packStates", "totalBytes", "assetsPath",
    "packSize", "sessionId", "errorCode", "PENDING",
    "DOWNLOADING", "DOWNLOADED", "INSTALLING", "INSTALLED",
    "FAILED", "CANCELED", "CANCELING", "REQUIRES_USER_CONFIRMATION",
    "TRANSFERRING", "COMPLETED", "WAITING_FOR_WIFI", "NOT_INSTALLED",
    "NO_ERROR", "ACTIVE_SESSIONS_LIMIT_EXCEEDED", "MODULE_UNAVAILABLE", "INVALID_REQUEST",
    "SESSION_NOT_FOUND", "ACCESS_DENIED", "INCOMPATIBLE_WITH_EXISTING_SESSION", "SERVICE_DIED",
    "INSUFFICIENT_STORAGE", "SPLITCOMPAT_EMULATION_ERROR", "SPLITCOMPAT_VERIFICATION_ERROR", "SPLITCOMPAT_COPY_ERROR",
    "INTERNAL_ERROR", "APP_UNAVAILABLE", "UNAVAILABLE", "DOWNLOAD_NOT_FOUND",
    "NETWORK_UNRESTRICTED", "APP_NOT_OWNED", "CONFIRMATION_NOT_REQUIRED", "UNRECOGNIZED_INSTALLATION",
    "STORAGE_FILES", "APK_ASSETS"
)

/** Digital key words beside the previous audit set. (v0.1.414 digital key audit). */
internal val KOTLIN_DIGITALKEY_WORDS = KOTLIN_SPLITINSTALL_WORDS + setOf(
    "DigitalKey", "CarKey", "DigitalCarKey", "VehicleKey",
    "HomeKey", "HotelKey", "AccessKey", "AccessCard",
    "DoorKey", "KeyFob", "ScooterKey", "CorporateBadge",
    "CampusId", "DigitalKeyProfile", "EntitlementProfile", "OwnerDevice",
    "FriendDevice", "CarAnchor", "DigitalKeyApplet", "AccessCredential",
    "AccessDocument", "RevocationDocument", "CredentialIssuer", "AccessManager",
    "SecureElementPass", "SharingInvitation", "KeyTrackingServer", "PresentmentModel",
    "PresentmentSource", "SimplePresentmentSource", "PresentmentMechanism", "CredentialPresentmentData",
    "CredentialPresentmentSelection", "DocumentStore", "DocumentTypeRepository", "MdocCredential",
    "SdJwtVcCredential", "CredentialManagerPresentmentActivity", "PresentmentCanceled", "PresentmentTimeout",
    "Aliro", "SetAliroReaderConfig", "ClearAliroReaderConfig", "lockVehicle",
    "unlockVehicle", "startVehicle", "shareCarKey", "revokeKey",
    "suspendDigitalKey", "terminateDigitalKey", "provisionDigitalKey", "pairVehicle",
    "ownerPairing", "passiveEntry", "passiveStart", "keySharing",
    "createDigitalKey", "addCarKey", "getDigitalKey", "deleteDigitalKey",
    "isDigitalKeySupported", "hasDigitalKey", "unlockDoor", "lockDoor",
    "openTrunk", "remoteUnlock", "revokeDigitalKey", "presentCredential",
    "startPresentment", "digitalCredentialsPresentment", "DIGITAL_KEY", "CAR_KEY",
    "HOME_KEY", "HOTEL_KEY", "ACCESS_KEY"
)

/** Digital key words beside the previous audit set. (v0.1.414 digital key audit). */
internal val JAVA_DIGITALKEY_WORDS = JAVA_SPLITINSTALL_WORDS + setOf(
    "DigitalKey", "CarKey", "DigitalCarKey", "VehicleKey",
    "HomeKey", "HotelKey", "AccessKey", "AccessCard",
    "DoorKey", "KeyFob", "ScooterKey", "CorporateBadge",
    "CampusId", "DigitalKeyProfile", "EntitlementProfile", "OwnerDevice",
    "FriendDevice", "CarAnchor", "DigitalKeyApplet", "AccessCredential",
    "AccessDocument", "RevocationDocument", "CredentialIssuer", "AccessManager",
    "SecureElementPass", "SharingInvitation", "KeyTrackingServer", "PresentmentModel",
    "PresentmentSource", "SimplePresentmentSource", "PresentmentMechanism", "CredentialPresentmentData",
    "CredentialPresentmentSelection", "DocumentStore", "DocumentTypeRepository", "MdocCredential",
    "SdJwtVcCredential", "CredentialManagerPresentmentActivity", "PresentmentCanceled", "PresentmentTimeout",
    "Aliro", "SetAliroReaderConfig", "ClearAliroReaderConfig", "lockVehicle",
    "unlockVehicle", "startVehicle", "shareCarKey", "revokeKey",
    "suspendDigitalKey", "terminateDigitalKey", "provisionDigitalKey", "pairVehicle",
    "ownerPairing", "passiveEntry", "passiveStart", "keySharing",
    "createDigitalKey", "addCarKey", "getDigitalKey", "deleteDigitalKey",
    "isDigitalKeySupported", "hasDigitalKey", "unlockDoor", "lockDoor",
    "openTrunk", "remoteUnlock", "revokeDigitalKey", "presentCredential",
    "startPresentment", "digitalCredentialsPresentment", "DIGITAL_KEY", "CAR_KEY",
    "HOME_KEY", "HOTEL_KEY", "ACCESS_KEY"
)

/** Digital key words beside the previous audit set. (v0.1.414 digital key audit). */
internal val SCALA_DIGITALKEY_WORDS = SCALA_SPLITINSTALL_WORDS + setOf(
    "DigitalKey", "CarKey", "DigitalCarKey", "VehicleKey",
    "HomeKey", "HotelKey", "AccessKey", "AccessCard",
    "DoorKey", "KeyFob", "ScooterKey", "CorporateBadge",
    "CampusId", "DigitalKeyProfile", "EntitlementProfile", "OwnerDevice",
    "FriendDevice", "CarAnchor", "DigitalKeyApplet", "AccessCredential",
    "AccessDocument", "RevocationDocument", "CredentialIssuer", "AccessManager",
    "SecureElementPass", "SharingInvitation", "KeyTrackingServer", "PresentmentModel",
    "PresentmentSource", "SimplePresentmentSource", "PresentmentMechanism", "CredentialPresentmentData",
    "CredentialPresentmentSelection", "DocumentStore", "DocumentTypeRepository", "MdocCredential",
    "SdJwtVcCredential", "CredentialManagerPresentmentActivity", "PresentmentCanceled", "PresentmentTimeout",
    "Aliro", "SetAliroReaderConfig", "ClearAliroReaderConfig", "lockVehicle",
    "unlockVehicle", "startVehicle", "shareCarKey", "revokeKey",
    "suspendDigitalKey", "terminateDigitalKey", "provisionDigitalKey", "pairVehicle",
    "ownerPairing", "passiveEntry", "passiveStart", "keySharing",
    "createDigitalKey", "addCarKey", "getDigitalKey", "deleteDigitalKey",
    "isDigitalKeySupported", "hasDigitalKey", "unlockDoor", "lockDoor",
    "openTrunk", "remoteUnlock", "revokeDigitalKey", "presentCredential",
    "startPresentment", "digitalCredentialsPresentment", "DIGITAL_KEY", "CAR_KEY",
    "HOME_KEY", "HOTEL_KEY", "ACCESS_KEY"
)

/** Digital key words beside the previous audit set. (v0.1.414 digital key audit). */
internal val GROOVY_DIGITALKEY_WORDS = GROOVY_SPLITINSTALL_WORDS + setOf(
    "DigitalKey", "CarKey", "DigitalCarKey", "VehicleKey",
    "HomeKey", "HotelKey", "AccessKey", "AccessCard",
    "DoorKey", "KeyFob", "ScooterKey", "CorporateBadge",
    "CampusId", "DigitalKeyProfile", "EntitlementProfile", "OwnerDevice",
    "FriendDevice", "CarAnchor", "DigitalKeyApplet", "AccessCredential",
    "AccessDocument", "RevocationDocument", "CredentialIssuer", "AccessManager",
    "SecureElementPass", "SharingInvitation", "KeyTrackingServer", "PresentmentModel",
    "PresentmentSource", "SimplePresentmentSource", "PresentmentMechanism", "CredentialPresentmentData",
    "CredentialPresentmentSelection", "DocumentStore", "DocumentTypeRepository", "MdocCredential",
    "SdJwtVcCredential", "CredentialManagerPresentmentActivity", "PresentmentCanceled", "PresentmentTimeout",
    "Aliro", "SetAliroReaderConfig", "ClearAliroReaderConfig", "lockVehicle",
    "unlockVehicle", "startVehicle", "shareCarKey", "revokeKey",
    "suspendDigitalKey", "terminateDigitalKey", "provisionDigitalKey", "pairVehicle",
    "ownerPairing", "passiveEntry", "passiveStart", "keySharing",
    "createDigitalKey", "addCarKey", "getDigitalKey", "deleteDigitalKey",
    "isDigitalKeySupported", "hasDigitalKey", "unlockDoor", "lockDoor",
    "openTrunk", "remoteUnlock", "revokeDigitalKey", "presentCredential",
    "startPresentment", "digitalCredentialsPresentment", "DIGITAL_KEY", "CAR_KEY",
    "HOME_KEY", "HOTEL_KEY", "ACCESS_KEY"
)

/** Game mode words beside the previous audit set. (v0.1.415 game mode audit). */
internal val KOTLIN_GAMEMODE_WORDS = KOTLIN_DIGITALKEY_WORDS + setOf(
    "GameManager", "GameState", "GameMode", "GameModeInfo",
    "GameModeConfiguration", "GameModeIntervention", "GameDashboard", "GameOverlay",
    "GameTool", "GameTools", "GameSession", "GameService",
    "GamesService", "GameStateListener", "GameModeListener", "GameModeCallback",
    "GameDashboardOverlay", "GameOptimization", "GamePerformance", "GameBatteryMode",
    "GamePerformanceMode", "GameStandardMode", "GameCustomMode", "GameModeConfig",
    "GameInterventionConfig", "GameModeSettings", "GameDashboardSettings", "GameOverlayService",
    "GameManagerService", "AndroidGame", "getGameMode", "setGameMode",
    "setGameState", "getGameModeInfo", "updateGameModeConfiguration", "getGameModeConfiguration",
    "isGameModeEnabled", "setGameModeEnabled", "supportsBatteryGameMode", "supportsPerformanceGameMode",
    "supportsCustomGameMode", "isGame", "gameMode", "gameState",
    "selectedGameMode", "downscaleFactor", "fpsThrottle", "isGameDashboardEnabled",
    "openGameDashboard", "showGameDashboard", "hideGameDashboard", "gameDashboard",
    "gameOverlay", "GAME_MODE_UNSUPPORTED", "GAME_MODE_STANDARD", "GAME_MODE_PERFORMANCE",
    "GAME_MODE_BATTERY", "GAME_MODE_CUSTOM", "GAME_SERVICE", "MANAGE_GAME_MODE",
    "CATEGORY_GAME", "FLAG_IS_GAME", "MODE_NONE", "MODE_CONTENT",
    "MODE_GAMEPLAY_INTERRUPTIBLE", "MODE_GAMEPLAY_UNINTERRUPTIBLE", "GAME_MODE_CONFIG", "GAME_DASHBOARD",
    "GameOptimizationWidget", "GameModeWidget", "GameDashboardWidget", "setGameModeConfig",
    "getGameState", "setGameDashboard", "isGameDashboardSupported"
)

/** Game mode words beside the previous audit set. (v0.1.415 game mode audit). */
internal val JAVA_GAMEMODE_WORDS = JAVA_DIGITALKEY_WORDS + setOf(
    "GameManager", "GameState", "GameMode", "GameModeInfo",
    "GameModeConfiguration", "GameModeIntervention", "GameDashboard", "GameOverlay",
    "GameTool", "GameTools", "GameSession", "GameService",
    "GamesService", "GameStateListener", "GameModeListener", "GameModeCallback",
    "GameDashboardOverlay", "GameOptimization", "GamePerformance", "GameBatteryMode",
    "GamePerformanceMode", "GameStandardMode", "GameCustomMode", "GameModeConfig",
    "GameInterventionConfig", "GameModeSettings", "GameDashboardSettings", "GameOverlayService",
    "GameManagerService", "AndroidGame", "getGameMode", "setGameMode",
    "setGameState", "getGameModeInfo", "updateGameModeConfiguration", "getGameModeConfiguration",
    "isGameModeEnabled", "setGameModeEnabled", "supportsBatteryGameMode", "supportsPerformanceGameMode",
    "supportsCustomGameMode", "isGame", "gameMode", "gameState",
    "selectedGameMode", "downscaleFactor", "fpsThrottle", "isGameDashboardEnabled",
    "openGameDashboard", "showGameDashboard", "hideGameDashboard", "gameDashboard",
    "gameOverlay", "GAME_MODE_UNSUPPORTED", "GAME_MODE_STANDARD", "GAME_MODE_PERFORMANCE",
    "GAME_MODE_BATTERY", "GAME_MODE_CUSTOM", "GAME_SERVICE", "MANAGE_GAME_MODE",
    "CATEGORY_GAME", "FLAG_IS_GAME", "MODE_NONE", "MODE_CONTENT",
    "MODE_GAMEPLAY_INTERRUPTIBLE", "MODE_GAMEPLAY_UNINTERRUPTIBLE", "GAME_MODE_CONFIG", "GAME_DASHBOARD",
    "GameOptimizationWidget", "GameModeWidget", "GameDashboardWidget", "setGameModeConfig",
    "getGameState", "setGameDashboard", "isGameDashboardSupported"
)

/** Game mode words beside the previous audit set. (v0.1.415 game mode audit). */
internal val SCALA_GAMEMODE_WORDS = SCALA_DIGITALKEY_WORDS + setOf(
    "GameManager", "GameState", "GameMode", "GameModeInfo",
    "GameModeConfiguration", "GameModeIntervention", "GameDashboard", "GameOverlay",
    "GameTool", "GameTools", "GameSession", "GameService",
    "GamesService", "GameStateListener", "GameModeListener", "GameModeCallback",
    "GameDashboardOverlay", "GameOptimization", "GamePerformance", "GameBatteryMode",
    "GamePerformanceMode", "GameStandardMode", "GameCustomMode", "GameModeConfig",
    "GameInterventionConfig", "GameModeSettings", "GameDashboardSettings", "GameOverlayService",
    "GameManagerService", "AndroidGame", "getGameMode", "setGameMode",
    "setGameState", "getGameModeInfo", "updateGameModeConfiguration", "getGameModeConfiguration",
    "isGameModeEnabled", "setGameModeEnabled", "supportsBatteryGameMode", "supportsPerformanceGameMode",
    "supportsCustomGameMode", "isGame", "gameMode", "gameState",
    "selectedGameMode", "downscaleFactor", "fpsThrottle", "isGameDashboardEnabled",
    "openGameDashboard", "showGameDashboard", "hideGameDashboard", "gameDashboard",
    "gameOverlay", "GAME_MODE_UNSUPPORTED", "GAME_MODE_STANDARD", "GAME_MODE_PERFORMANCE",
    "GAME_MODE_BATTERY", "GAME_MODE_CUSTOM", "GAME_SERVICE", "MANAGE_GAME_MODE",
    "CATEGORY_GAME", "FLAG_IS_GAME", "MODE_NONE", "MODE_CONTENT",
    "MODE_GAMEPLAY_INTERRUPTIBLE", "MODE_GAMEPLAY_UNINTERRUPTIBLE", "GAME_MODE_CONFIG", "GAME_DASHBOARD",
    "GameOptimizationWidget", "GameModeWidget", "GameDashboardWidget", "setGameModeConfig",
    "getGameState", "setGameDashboard", "isGameDashboardSupported"
)

/** Game mode words beside the previous audit set. (v0.1.415 game mode audit). */
internal val GROOVY_GAMEMODE_WORDS = GROOVY_DIGITALKEY_WORDS + setOf(
    "GameManager", "GameState", "GameMode", "GameModeInfo",
    "GameModeConfiguration", "GameModeIntervention", "GameDashboard", "GameOverlay",
    "GameTool", "GameTools", "GameSession", "GameService",
    "GamesService", "GameStateListener", "GameModeListener", "GameModeCallback",
    "GameDashboardOverlay", "GameOptimization", "GamePerformance", "GameBatteryMode",
    "GamePerformanceMode", "GameStandardMode", "GameCustomMode", "GameModeConfig",
    "GameInterventionConfig", "GameModeSettings", "GameDashboardSettings", "GameOverlayService",
    "GameManagerService", "AndroidGame", "getGameMode", "setGameMode",
    "setGameState", "getGameModeInfo", "updateGameModeConfiguration", "getGameModeConfiguration",
    "isGameModeEnabled", "setGameModeEnabled", "supportsBatteryGameMode", "supportsPerformanceGameMode",
    "supportsCustomGameMode", "isGame", "gameMode", "gameState",
    "selectedGameMode", "downscaleFactor", "fpsThrottle", "isGameDashboardEnabled",
    "openGameDashboard", "showGameDashboard", "hideGameDashboard", "gameDashboard",
    "gameOverlay", "GAME_MODE_UNSUPPORTED", "GAME_MODE_STANDARD", "GAME_MODE_PERFORMANCE",
    "GAME_MODE_BATTERY", "GAME_MODE_CUSTOM", "GAME_SERVICE", "MANAGE_GAME_MODE",
    "CATEGORY_GAME", "FLAG_IS_GAME", "MODE_NONE", "MODE_CONTENT",
    "MODE_GAMEPLAY_INTERRUPTIBLE", "MODE_GAMEPLAY_UNINTERRUPTIBLE", "GAME_MODE_CONFIG", "GAME_DASHBOARD",
    "GameOptimizationWidget", "GameModeWidget", "GameDashboardWidget", "setGameModeConfig",
    "getGameState", "setGameDashboard", "isGameDashboardSupported"
)

/** Picture-in-picture words beside the previous audit set. (v0.1.416 picture-in-picture audit). */
internal val KOTLIN_PIP_WORDS = KOTLIN_GAMEMODE_WORDS + setOf(
    "PictureInPictureParamsCompat", "PictureInPictureDelegate", "BasicPictureInPicture", "VideoPlaybackPictureInPicture",
    "PictureInPictureProvider", "PictureInPictureModeChangedInfo", "OnPictureInPictureModeChangedProvider", "OnPictureInPictureUiStateChangedProvider",
    "OnPictureInPictureEventListener", "OnMultiWindowModeChangedProvider", "addOnPictureInPictureModeChangedListener", "removeOnPictureInPictureModeChangedListener",
    "addOnPictureInPictureUiStateChangedListener", "removeOnPictureInPictureUiStateChangedListener", "addOnMultiWindowModeChangedListener", "removeOnMultiWindowModeChangedListener",
    "addOnPictureInPictureEventListener", "removeOnPictureInPictureEventListener", "onPictureInPictureEvent", "onPictureInPictureUiStateChanged",
    "isStashed", "setActions", "getActions", "getAspectRatio",
    "getCloseAction", "getExpandedAspectRatio", "isAutoEnterEnabled", "isSeamlessResizeEnabled",
    "getSourceRectHint", "config_isDesktopModeSupported", "setShouldShowIcon", "shouldShowIcon",
    "getActionIntent", "getContentDescription", "FEATURE_PICTURE_IN_PICTURE", "FEATURE_FREEFORM_WINDOW_MANAGEMENT",
    "FEATURE_ACTIVITIES_ON_SECONDARY_DISPLAYS", "resizeableActivity", "maxAspectRatio", "minAspectRatio",
    "resizeMode", "RESIZE_MODE_RESIZEABLE", "RESIZE_MODE_UNRESIZEABLE", "RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION",
    "FLAG_ACTIVITY_LAUNCH_ADJACENT", "getLaunchWindowingMode", "setLaunchDisplayId", "getLaunchDisplayId",
    "getMaxNumPictureInPictureActions", "launchDisplayId", "windowConfiguration", "getWindowingMode",
    "setWindowingMode", "windowingMode", "getDisplayWindowingMode", "setDisplayWindowingMode",
    "displayWindowingMode", "WINDOWING_MODE_SPLIT_SCREEN_PRIMARY", "WINDOWING_MODE_SPLIT_SCREEN_SECONDARY", "WINDOWING_MODE_FULLSCREEN_OR_SPLIT_SCREEN_SECONDARY",
    "ACTIVITY_TYPE_UNDEFINED", "ACTIVITY_TYPE_ASSISTANT", "ACTIVITY_TYPE_DREAM", "getAppBounds",
    "setAppBounds", "getMaxBounds", "setMaxBounds", "pictureInPictureParamsBuilder",
    "aspectRatio", "sourceRectHint", "closeAction", "expandedAspectRatio",
    "subTitle", "setOverlayActions", "PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED"
)

/** Picture-in-picture words beside the previous audit set. (v0.1.416 picture-in-picture audit). */
internal val JAVA_PIP_WORDS = JAVA_GAMEMODE_WORDS + setOf(
    "PictureInPictureParamsCompat", "PictureInPictureDelegate", "BasicPictureInPicture", "VideoPlaybackPictureInPicture",
    "PictureInPictureProvider", "PictureInPictureModeChangedInfo", "OnPictureInPictureModeChangedProvider", "OnPictureInPictureUiStateChangedProvider",
    "OnPictureInPictureEventListener", "OnMultiWindowModeChangedProvider", "addOnPictureInPictureModeChangedListener", "removeOnPictureInPictureModeChangedListener",
    "addOnPictureInPictureUiStateChangedListener", "removeOnPictureInPictureUiStateChangedListener", "addOnMultiWindowModeChangedListener", "removeOnMultiWindowModeChangedListener",
    "addOnPictureInPictureEventListener", "removeOnPictureInPictureEventListener", "onPictureInPictureEvent", "onPictureInPictureUiStateChanged",
    "isStashed", "setActions", "getActions", "getAspectRatio",
    "getCloseAction", "getExpandedAspectRatio", "isAutoEnterEnabled", "isSeamlessResizeEnabled",
    "getSourceRectHint", "config_isDesktopModeSupported", "setShouldShowIcon", "shouldShowIcon",
    "getActionIntent", "getContentDescription", "FEATURE_PICTURE_IN_PICTURE", "FEATURE_FREEFORM_WINDOW_MANAGEMENT",
    "FEATURE_ACTIVITIES_ON_SECONDARY_DISPLAYS", "resizeableActivity", "maxAspectRatio", "minAspectRatio",
    "resizeMode", "RESIZE_MODE_RESIZEABLE", "RESIZE_MODE_UNRESIZEABLE", "RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION",
    "FLAG_ACTIVITY_LAUNCH_ADJACENT", "getLaunchWindowingMode", "setLaunchDisplayId", "getLaunchDisplayId",
    "getMaxNumPictureInPictureActions", "launchDisplayId", "windowConfiguration", "getWindowingMode",
    "setWindowingMode", "windowingMode", "getDisplayWindowingMode", "setDisplayWindowingMode",
    "displayWindowingMode", "WINDOWING_MODE_SPLIT_SCREEN_PRIMARY", "WINDOWING_MODE_SPLIT_SCREEN_SECONDARY", "WINDOWING_MODE_FULLSCREEN_OR_SPLIT_SCREEN_SECONDARY",
    "ACTIVITY_TYPE_UNDEFINED", "ACTIVITY_TYPE_ASSISTANT", "ACTIVITY_TYPE_DREAM", "getAppBounds",
    "setAppBounds", "getMaxBounds", "setMaxBounds", "pictureInPictureParamsBuilder",
    "aspectRatio", "sourceRectHint", "closeAction", "expandedAspectRatio",
    "subTitle", "setOverlayActions", "PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED"
)

/** Picture-in-picture words beside the previous audit set. (v0.1.416 picture-in-picture audit). */
internal val SCALA_PIP_WORDS = SCALA_GAMEMODE_WORDS + setOf(
    "PictureInPictureParamsCompat", "PictureInPictureDelegate", "BasicPictureInPicture", "VideoPlaybackPictureInPicture",
    "PictureInPictureProvider", "PictureInPictureModeChangedInfo", "OnPictureInPictureModeChangedProvider", "OnPictureInPictureUiStateChangedProvider",
    "OnPictureInPictureEventListener", "OnMultiWindowModeChangedProvider", "addOnPictureInPictureModeChangedListener", "removeOnPictureInPictureModeChangedListener",
    "addOnPictureInPictureUiStateChangedListener", "removeOnPictureInPictureUiStateChangedListener", "addOnMultiWindowModeChangedListener", "removeOnMultiWindowModeChangedListener",
    "addOnPictureInPictureEventListener", "removeOnPictureInPictureEventListener", "onPictureInPictureEvent", "onPictureInPictureUiStateChanged",
    "isStashed", "setActions", "getActions", "getAspectRatio",
    "getCloseAction", "getExpandedAspectRatio", "isAutoEnterEnabled", "isSeamlessResizeEnabled",
    "getSourceRectHint", "config_isDesktopModeSupported", "setShouldShowIcon", "shouldShowIcon",
    "getActionIntent", "getContentDescription", "FEATURE_PICTURE_IN_PICTURE", "FEATURE_FREEFORM_WINDOW_MANAGEMENT",
    "FEATURE_ACTIVITIES_ON_SECONDARY_DISPLAYS", "resizeableActivity", "maxAspectRatio", "minAspectRatio",
    "resizeMode", "RESIZE_MODE_RESIZEABLE", "RESIZE_MODE_UNRESIZEABLE", "RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION",
    "FLAG_ACTIVITY_LAUNCH_ADJACENT", "getLaunchWindowingMode", "setLaunchDisplayId", "getLaunchDisplayId",
    "getMaxNumPictureInPictureActions", "launchDisplayId", "windowConfiguration", "getWindowingMode",
    "setWindowingMode", "windowingMode", "getDisplayWindowingMode", "setDisplayWindowingMode",
    "displayWindowingMode", "WINDOWING_MODE_SPLIT_SCREEN_PRIMARY", "WINDOWING_MODE_SPLIT_SCREEN_SECONDARY", "WINDOWING_MODE_FULLSCREEN_OR_SPLIT_SCREEN_SECONDARY",
    "ACTIVITY_TYPE_UNDEFINED", "ACTIVITY_TYPE_ASSISTANT", "ACTIVITY_TYPE_DREAM", "getAppBounds",
    "setAppBounds", "getMaxBounds", "setMaxBounds", "pictureInPictureParamsBuilder",
    "aspectRatio", "sourceRectHint", "closeAction", "expandedAspectRatio",
    "subTitle", "setOverlayActions", "PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED"
)

/** Picture-in-picture words beside the previous audit set. (v0.1.416 picture-in-picture audit). */
internal val GROOVY_PIP_WORDS = GROOVY_GAMEMODE_WORDS + setOf(
    "PictureInPictureParamsCompat", "PictureInPictureDelegate", "BasicPictureInPicture", "VideoPlaybackPictureInPicture",
    "PictureInPictureProvider", "PictureInPictureModeChangedInfo", "OnPictureInPictureModeChangedProvider", "OnPictureInPictureUiStateChangedProvider",
    "OnPictureInPictureEventListener", "OnMultiWindowModeChangedProvider", "addOnPictureInPictureModeChangedListener", "removeOnPictureInPictureModeChangedListener",
    "addOnPictureInPictureUiStateChangedListener", "removeOnPictureInPictureUiStateChangedListener", "addOnMultiWindowModeChangedListener", "removeOnMultiWindowModeChangedListener",
    "addOnPictureInPictureEventListener", "removeOnPictureInPictureEventListener", "onPictureInPictureEvent", "onPictureInPictureUiStateChanged",
    "isStashed", "setActions", "getActions", "getAspectRatio",
    "getCloseAction", "getExpandedAspectRatio", "isAutoEnterEnabled", "isSeamlessResizeEnabled",
    "getSourceRectHint", "config_isDesktopModeSupported", "setShouldShowIcon", "shouldShowIcon",
    "getActionIntent", "getContentDescription", "FEATURE_PICTURE_IN_PICTURE", "FEATURE_FREEFORM_WINDOW_MANAGEMENT",
    "FEATURE_ACTIVITIES_ON_SECONDARY_DISPLAYS", "resizeableActivity", "maxAspectRatio", "minAspectRatio",
    "resizeMode", "RESIZE_MODE_RESIZEABLE", "RESIZE_MODE_UNRESIZEABLE", "RESIZE_MODE_RESIZEABLE_VIA_SDK_VERSION",
    "FLAG_ACTIVITY_LAUNCH_ADJACENT", "getLaunchWindowingMode", "setLaunchDisplayId", "getLaunchDisplayId",
    "getMaxNumPictureInPictureActions", "launchDisplayId", "windowConfiguration", "getWindowingMode",
    "setWindowingMode", "windowingMode", "getDisplayWindowingMode", "setDisplayWindowingMode",
    "displayWindowingMode", "WINDOWING_MODE_SPLIT_SCREEN_PRIMARY", "WINDOWING_MODE_SPLIT_SCREEN_SECONDARY", "WINDOWING_MODE_FULLSCREEN_OR_SPLIT_SCREEN_SECONDARY",
    "ACTIVITY_TYPE_UNDEFINED", "ACTIVITY_TYPE_ASSISTANT", "ACTIVITY_TYPE_DREAM", "getAppBounds",
    "setAppBounds", "getMaxBounds", "setMaxBounds", "pictureInPictureParamsBuilder",
    "aspectRatio", "sourceRectHint", "closeAction", "expandedAspectRatio",
    "subTitle", "setOverlayActions", "PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED"
)

/** Baseline profile words beside the previous audit set. (v0.1.417 baseline profile audit). */
internal val KOTLIN_BASELINE_WORDS = KOTLIN_PIP_WORDS + setOf(
    "MacrobenchmarkRule", "BenchmarkRule", "BenchmarkState", "BaselineProfileMode",
    "CompilationStatus", "PerfettoTrace", "PerfettoTraceProcessor", "UiDevice",
    "UiObject", "UiObject2", "UiSelector", "BySelector",
    "Until", "Configurator", "UiWatcher", "UiScrollable",
    "UiCollection", "UiObjectNotFoundException", "PowerCategory", "FrameOverrunMetric",
    "UseIfAvailable", "collectBaselineProfile", "measureRepeated", "measureRepeatedSync",
    "keepRunning", "waitForIdle", "startActivityAndWait", "pressHome",
    "pressBack", "pressRecentApps", "killProcess", "isProfileCompiled",
    "getCompilationStatusAsync", "includeInStartupProfile", "warmupIterations", "stableIterations",
    "maxIterations", "outputFilePrefix", "filterPredicate", "baselineProfileMode",
    "compilationMode", "startupMode", "targetPackageName", "findObject",
    "findObjects", "hasObject", "waitForWindowUpdate", "dumpWindowHierarchy",
    "takeScreenshot", "registerWatcher", "runWatchers", "removeWatcher",
    "setCompressedLayoutHierarchy", "getCurrentPackageName", "freezeRotation", "unfreezeRotation",
    "setOrientationNatural", "setOrientationLeft", "setOrientationRight", "scrollIntoView",
    "waitForExists", "waitUntilGone", "getVisibleBounds", "getVisibleCenter",
    "isCheckable", "isClickable", "isLongClickable", "clearTextField",
    "getResourceName", "textContains", "textStartsWith", "textMatches",
    "scrollUntil", "swipeUntil", "clickAndWait", "setGestureMargins",
    "newWindow", "windowTitle", "scrollStateChanged", "enabledChanged"
)

/** Baseline profile words beside the previous audit set. (v0.1.417 baseline profile audit). */
internal val JAVA_BASELINE_WORDS = JAVA_PIP_WORDS + setOf(
    "MacrobenchmarkRule", "BenchmarkRule", "BenchmarkState", "BaselineProfileMode",
    "CompilationStatus", "PerfettoTrace", "PerfettoTraceProcessor", "UiDevice",
    "UiObject", "UiObject2", "UiSelector", "BySelector",
    "Until", "Configurator", "UiWatcher", "UiScrollable",
    "UiCollection", "UiObjectNotFoundException", "PowerCategory", "FrameOverrunMetric",
    "UseIfAvailable", "collectBaselineProfile", "measureRepeated", "measureRepeatedSync",
    "keepRunning", "waitForIdle", "startActivityAndWait", "pressHome",
    "pressBack", "pressRecentApps", "killProcess", "isProfileCompiled",
    "getCompilationStatusAsync", "includeInStartupProfile", "warmupIterations", "stableIterations",
    "maxIterations", "outputFilePrefix", "filterPredicate", "baselineProfileMode",
    "compilationMode", "startupMode", "targetPackageName", "findObject",
    "findObjects", "hasObject", "waitForWindowUpdate", "dumpWindowHierarchy",
    "takeScreenshot", "registerWatcher", "runWatchers", "removeWatcher",
    "setCompressedLayoutHierarchy", "getCurrentPackageName", "freezeRotation", "unfreezeRotation",
    "setOrientationNatural", "setOrientationLeft", "setOrientationRight", "scrollIntoView",
    "waitForExists", "waitUntilGone", "getVisibleBounds", "getVisibleCenter",
    "isCheckable", "isClickable", "isLongClickable", "clearTextField",
    "getResourceName", "textContains", "textStartsWith", "textMatches",
    "scrollUntil", "swipeUntil", "clickAndWait", "setGestureMargins",
    "newWindow", "windowTitle", "scrollStateChanged", "enabledChanged"
)

/** Baseline profile words beside the previous audit set. (v0.1.417 baseline profile audit). */
internal val SCALA_BASELINE_WORDS = SCALA_PIP_WORDS + setOf(
    "MacrobenchmarkRule", "BenchmarkRule", "BenchmarkState", "BaselineProfileMode",
    "CompilationStatus", "PerfettoTrace", "PerfettoTraceProcessor", "UiDevice",
    "UiObject", "UiObject2", "UiSelector", "BySelector",
    "Until", "Configurator", "UiWatcher", "UiScrollable",
    "UiCollection", "UiObjectNotFoundException", "PowerCategory", "FrameOverrunMetric",
    "UseIfAvailable", "collectBaselineProfile", "measureRepeated", "measureRepeatedSync",
    "keepRunning", "waitForIdle", "startActivityAndWait", "pressHome",
    "pressBack", "pressRecentApps", "killProcess", "isProfileCompiled",
    "getCompilationStatusAsync", "includeInStartupProfile", "warmupIterations", "stableIterations",
    "maxIterations", "outputFilePrefix", "filterPredicate", "baselineProfileMode",
    "compilationMode", "startupMode", "targetPackageName", "findObject",
    "findObjects", "hasObject", "waitForWindowUpdate", "dumpWindowHierarchy",
    "takeScreenshot", "registerWatcher", "runWatchers", "removeWatcher",
    "setCompressedLayoutHierarchy", "getCurrentPackageName", "freezeRotation", "unfreezeRotation",
    "setOrientationNatural", "setOrientationLeft", "setOrientationRight", "scrollIntoView",
    "waitForExists", "waitUntilGone", "getVisibleBounds", "getVisibleCenter",
    "isCheckable", "isClickable", "isLongClickable", "clearTextField",
    "getResourceName", "textContains", "textStartsWith", "textMatches",
    "scrollUntil", "swipeUntil", "clickAndWait", "setGestureMargins",
    "newWindow", "windowTitle", "scrollStateChanged", "enabledChanged"
)

/** Baseline profile words beside the previous audit set. (v0.1.417 baseline profile audit). */
internal val GROOVY_BASELINE_WORDS = GROOVY_PIP_WORDS + setOf(
    "MacrobenchmarkRule", "BenchmarkRule", "BenchmarkState", "BaselineProfileMode",
    "CompilationStatus", "PerfettoTrace", "PerfettoTraceProcessor", "UiDevice",
    "UiObject", "UiObject2", "UiSelector", "BySelector",
    "Until", "Configurator", "UiWatcher", "UiScrollable",
    "UiCollection", "UiObjectNotFoundException", "PowerCategory", "FrameOverrunMetric",
    "UseIfAvailable", "collectBaselineProfile", "measureRepeated", "measureRepeatedSync",
    "keepRunning", "waitForIdle", "startActivityAndWait", "pressHome",
    "pressBack", "pressRecentApps", "killProcess", "isProfileCompiled",
    "getCompilationStatusAsync", "includeInStartupProfile", "warmupIterations", "stableIterations",
    "maxIterations", "outputFilePrefix", "filterPredicate", "baselineProfileMode",
    "compilationMode", "startupMode", "targetPackageName", "findObject",
    "findObjects", "hasObject", "waitForWindowUpdate", "dumpWindowHierarchy",
    "takeScreenshot", "registerWatcher", "runWatchers", "removeWatcher",
    "setCompressedLayoutHierarchy", "getCurrentPackageName", "freezeRotation", "unfreezeRotation",
    "setOrientationNatural", "setOrientationLeft", "setOrientationRight", "scrollIntoView",
    "waitForExists", "waitUntilGone", "getVisibleBounds", "getVisibleCenter",
    "isCheckable", "isClickable", "isLongClickable", "clearTextField",
    "getResourceName", "textContains", "textStartsWith", "textMatches",
    "scrollUntil", "swipeUntil", "clickAndWait", "setGestureMargins",
    "newWindow", "windowTitle", "scrollStateChanged", "enabledChanged"
)

/** MIDI words beside the previous audit set. (v0.1.418 MIDI audit). */
internal val KOTLIN_MIDI_WORDS = KOTLIN_BASELINE_WORDS + setOf(
    "MidiManager", "MidiDevice", "MidiDeviceInfo", "MidiInputPort",
    "MidiOutputPort", "MidiReceiver", "MidiSender", "MidiDeviceService",
    "MidiUmpDeviceService", "MidiDeviceStatus", "MidiConnection", "PortInfo",
    "MidiSystem", "MidiChannel", "MidiEvent", "MidiMessage",
    "ShortMessage", "MetaMessage", "SysexMessage", "Sequencer",
    "Synthesizer", "Soundbank", "SoundbankResource", "MidiFileFormat",
    "MidiUnavailableException", "InvalidMidiDataException", "VoiceStatus", "Instrument",
    "Transmitter", "FEATURE_MIDI", "MIDI_SERVICE", "BIND_MIDI_DEVICE_SERVICE",
    "TRANSPORT_MIDI_BYTE_STREAM", "TRANSPORT_UNIVERSAL_MIDI_PACKETS", "getDevices", "getDevicesForTransport",
    "openDevice", "openBluetoothDevice", "registerDeviceCallback", "unregisterDeviceCallback",
    "onDeviceAdded", "onDeviceRemoved", "onDeviceStatusChanged", "openInputPort",
    "openOutputPort", "connectPorts", "getInputPortCount", "getOutputPortCount",
    "getPortNumber", "isInputPortOpen", "getOutputPortOpenCount", "getInputPortReceivers",
    "onGetInputPortReceivers", "getOutputPortReceivers", "onSend", "getMidiDeviceInfo",
    "getMidiDevice", "getSequencer", "getSynthesizer", "getSoundbank",
    "getDefaultSoundbank", "getMidiFileFormat", "getSequence", "getChannels",
    "loadAllInstruments", "noteOn", "noteOff", "controlChange",
    "programChange", "setPitchBend", "getPitchBend", "allNotesOff",
    "allSoundOff", "resetAllControllers", "setTempoInBPM", "getTempoInBPM",
    "setLoopCount", "getTickPosition", "setTickPosition", "NOTE_ON",
    "NOTE_OFF", "CONTROL_CHANGE", "PROGRAM_CHANGE", "PITCH_BEND",
    "CHANNEL_PRESSURE"
)

/** MIDI words beside the previous audit set. (v0.1.418 MIDI audit). */
internal val JAVA_MIDI_WORDS = JAVA_BASELINE_WORDS + setOf(
    "MidiManager", "MidiDevice", "MidiDeviceInfo", "MidiInputPort",
    "MidiOutputPort", "MidiReceiver", "MidiSender", "MidiDeviceService",
    "MidiUmpDeviceService", "MidiDeviceStatus", "MidiConnection", "PortInfo",
    "MidiSystem", "MidiChannel", "MidiEvent", "MidiMessage",
    "ShortMessage", "MetaMessage", "SysexMessage", "Sequencer",
    "Synthesizer", "Soundbank", "SoundbankResource", "MidiFileFormat",
    "MidiUnavailableException", "InvalidMidiDataException", "VoiceStatus", "Instrument",
    "Transmitter", "FEATURE_MIDI", "MIDI_SERVICE", "BIND_MIDI_DEVICE_SERVICE",
    "TRANSPORT_MIDI_BYTE_STREAM", "TRANSPORT_UNIVERSAL_MIDI_PACKETS", "getDevices", "getDevicesForTransport",
    "openDevice", "openBluetoothDevice", "registerDeviceCallback", "unregisterDeviceCallback",
    "onDeviceAdded", "onDeviceRemoved", "onDeviceStatusChanged", "openInputPort",
    "openOutputPort", "connectPorts", "getInputPortCount", "getOutputPortCount",
    "getPortNumber", "isInputPortOpen", "getOutputPortOpenCount", "getInputPortReceivers",
    "onGetInputPortReceivers", "getOutputPortReceivers", "onSend", "getMidiDeviceInfo",
    "getMidiDevice", "getSequencer", "getSynthesizer", "getSoundbank",
    "getDefaultSoundbank", "getMidiFileFormat", "getSequence", "getChannels",
    "loadAllInstruments", "noteOn", "noteOff", "controlChange",
    "programChange", "setPitchBend", "getPitchBend", "allNotesOff",
    "allSoundOff", "resetAllControllers", "setTempoInBPM", "getTempoInBPM",
    "setLoopCount", "getTickPosition", "setTickPosition", "NOTE_ON",
    "NOTE_OFF", "CONTROL_CHANGE", "PROGRAM_CHANGE", "PITCH_BEND",
    "CHANNEL_PRESSURE"
)

/** MIDI words beside the previous audit set. (v0.1.418 MIDI audit). */
internal val SCALA_MIDI_WORDS = SCALA_BASELINE_WORDS + setOf(
    "MidiManager", "MidiDevice", "MidiDeviceInfo", "MidiInputPort",
    "MidiOutputPort", "MidiReceiver", "MidiSender", "MidiDeviceService",
    "MidiUmpDeviceService", "MidiDeviceStatus", "MidiConnection", "PortInfo",
    "MidiSystem", "MidiChannel", "MidiEvent", "MidiMessage",
    "ShortMessage", "MetaMessage", "SysexMessage", "Sequencer",
    "Synthesizer", "Soundbank", "SoundbankResource", "MidiFileFormat",
    "MidiUnavailableException", "InvalidMidiDataException", "VoiceStatus", "Instrument",
    "Transmitter", "FEATURE_MIDI", "MIDI_SERVICE", "BIND_MIDI_DEVICE_SERVICE",
    "TRANSPORT_MIDI_BYTE_STREAM", "TRANSPORT_UNIVERSAL_MIDI_PACKETS", "getDevices", "getDevicesForTransport",
    "openDevice", "openBluetoothDevice", "registerDeviceCallback", "unregisterDeviceCallback",
    "onDeviceAdded", "onDeviceRemoved", "onDeviceStatusChanged", "openInputPort",
    "openOutputPort", "connectPorts", "getInputPortCount", "getOutputPortCount",
    "getPortNumber", "isInputPortOpen", "getOutputPortOpenCount", "getInputPortReceivers",
    "onGetInputPortReceivers", "getOutputPortReceivers", "onSend", "getMidiDeviceInfo",
    "getMidiDevice", "getSequencer", "getSynthesizer", "getSoundbank",
    "getDefaultSoundbank", "getMidiFileFormat", "getSequence", "getChannels",
    "loadAllInstruments", "noteOn", "noteOff", "controlChange",
    "programChange", "setPitchBend", "getPitchBend", "allNotesOff",
    "allSoundOff", "resetAllControllers", "setTempoInBPM", "getTempoInBPM",
    "setLoopCount", "getTickPosition", "setTickPosition", "NOTE_ON",
    "NOTE_OFF", "CONTROL_CHANGE", "PROGRAM_CHANGE", "PITCH_BEND",
    "CHANNEL_PRESSURE"
)

/** MIDI words beside the previous audit set. (v0.1.418 MIDI audit). */
internal val GROOVY_MIDI_WORDS = GROOVY_BASELINE_WORDS + setOf(
    "MidiManager", "MidiDevice", "MidiDeviceInfo", "MidiInputPort",
    "MidiOutputPort", "MidiReceiver", "MidiSender", "MidiDeviceService",
    "MidiUmpDeviceService", "MidiDeviceStatus", "MidiConnection", "PortInfo",
    "MidiSystem", "MidiChannel", "MidiEvent", "MidiMessage",
    "ShortMessage", "MetaMessage", "SysexMessage", "Sequencer",
    "Synthesizer", "Soundbank", "SoundbankResource", "MidiFileFormat",
    "MidiUnavailableException", "InvalidMidiDataException", "VoiceStatus", "Instrument",
    "Transmitter", "FEATURE_MIDI", "MIDI_SERVICE", "BIND_MIDI_DEVICE_SERVICE",
    "TRANSPORT_MIDI_BYTE_STREAM", "TRANSPORT_UNIVERSAL_MIDI_PACKETS", "getDevices", "getDevicesForTransport",
    "openDevice", "openBluetoothDevice", "registerDeviceCallback", "unregisterDeviceCallback",
    "onDeviceAdded", "onDeviceRemoved", "onDeviceStatusChanged", "openInputPort",
    "openOutputPort", "connectPorts", "getInputPortCount", "getOutputPortCount",
    "getPortNumber", "isInputPortOpen", "getOutputPortOpenCount", "getInputPortReceivers",
    "onGetInputPortReceivers", "getOutputPortReceivers", "onSend", "getMidiDeviceInfo",
    "getMidiDevice", "getSequencer", "getSynthesizer", "getSoundbank",
    "getDefaultSoundbank", "getMidiFileFormat", "getSequence", "getChannels",
    "loadAllInstruments", "noteOn", "noteOff", "controlChange",
    "programChange", "setPitchBend", "getPitchBend", "allNotesOff",
    "allSoundOff", "resetAllControllers", "setTempoInBPM", "getTempoInBPM",
    "setLoopCount", "getTickPosition", "setTickPosition", "NOTE_ON",
    "NOTE_OFF", "CONTROL_CHANGE", "PROGRAM_CHANGE", "PITCH_BEND",
    "CHANNEL_PRESSURE"
)

/** MIDI words beside the previous audit set. (v0.1.418 MIDI audit). */
internal val JAVASCRIPT_MIDI_WORDS = JAVASCRIPT_INPUT_WORDS + setOf(
    "requestMIDIAccess", "MIDIAccess", "MIDIInput", "MIDIOutput",
    "MIDIPort", "MIDIMessageEvent", "MIDIConnectionEvent", "MIDIInputMap",
    "MIDIOutputMap", "MIDIOptions", "onmidimessage", "sysexEnabled"
)

/** LE Audio words beside the previous audit set. (v0.1.419 LE Audio audit). */
internal val KOTLIN_LEAUDIO_WORDS = KOTLIN_MIDI_WORDS + setOf(
    "BluetoothLeAudio", "BluetoothLeAudioCodecConfig", "BluetoothLeAudioCodecStatus", "BluetoothLeBroadcast",
    "BluetoothLeBroadcastAssistant", "BluetoothLeBroadcastMetadata", "BluetoothLeBroadcastReceiveState", "BluetoothLeBroadcastSettings",
    "BluetoothLeBroadcastSubgroup", "BluetoothLeBroadcastSubgroupSettings", "isLeAudioSupported", "isLeAudioBroadcastSourceSupported",
    "isLeAudioBroadcastAssistantSupported", "getConnectedDevices", "getDevicesMatchingConnectionStates", "getConnectionState",
    "setConnectionPolicy", "getConnectionPolicy", "CONNECTION_POLICY_ALLOWED", "CONNECTION_POLICY_FORBIDDEN",
    "CONNECTION_POLICY_UNKNOWN", "LE_AUDIO", "LE_AUDIO_BROADCAST", "LE_AUDIO_BROADCAST_ASSISTANT",
    "FEATURE_BLUETOOTH_LE", "getCodecType", "getCodecPriority", "getSampleRate",
    "getBitsPerSample", "getChannelCount", "getFrameDuration", "getOctetsPerFrame",
    "CODEC_TYPE_LC3", "CODEC_PRIORITY_DISABLED", "CODEC_PRIORITY_DEFAULT", "CODEC_PRIORITY_HIGHEST",
    "SAMPLE_RATE_16000", "SAMPLE_RATE_24000", "SAMPLE_RATE_48000", "BITS_PER_SAMPLE_16",
    "BITS_PER_SAMPLE_24", "CHANNEL_COUNT_1", "CHANNEL_COUNT_2", "FRAME_DURATION_7500",
    "FRAME_DURATION_10000", "getInputCodecConfig", "getOutputCodecConfig", "getCodecsLocalCapabilities",
    "getCodecsSelectableCapabilities", "onCodecConfigChanged", "onGroupStatusChanged", "onGroupNodeAdded",
    "onGroupNodeRemoved", "startBroadcast", "stopBroadcast", "updateBroadcast",
    "getAllBroadcastMetadata", "onBroadcastStarted", "onBroadcastStopped", "onBroadcastUpdated",
    "onBroadcastMetadataChanged", "onPlaybackStarted", "onPlaybackStopped", "addSource",
    "removeSource", "modifySource", "getAllSources", "onSearchStarted",
    "onSearchStopped", "onSourceFound", "onSourceLost", "onSourceAdded",
    "onSourceModified", "onSourceRemoved", "onReceiveStateChanged", "getBroadcastId",
    "getSourceDevice", "getBroadcastName", "getBroadcastCode", "getPublicBroadcastMetadata",
    "getSubgroups", "getPaSyncInterval", "getPresentationDelayMicros", "getSourceId",
    "getPaSyncState", "getBigSyncState", "getBisSyncState", "isPublicBroadcast",
    "getSubgroupSettings", "getContentMetadata", "getCodecSpecificConfig", "getBisIndexes",
    "TYPE_BLE_HEADSET", "TYPE_BLE_SPEAKER", "TYPE_BLE_BROADCAST"
)

/** LE Audio words beside the previous audit set. (v0.1.419 LE Audio audit). */
internal val JAVA_LEAUDIO_WORDS = JAVA_MIDI_WORDS + setOf(
    "BluetoothLeAudio", "BluetoothLeAudioCodecConfig", "BluetoothLeAudioCodecStatus", "BluetoothLeBroadcast",
    "BluetoothLeBroadcastAssistant", "BluetoothLeBroadcastMetadata", "BluetoothLeBroadcastReceiveState", "BluetoothLeBroadcastSettings",
    "BluetoothLeBroadcastSubgroup", "BluetoothLeBroadcastSubgroupSettings", "isLeAudioSupported", "isLeAudioBroadcastSourceSupported",
    "isLeAudioBroadcastAssistantSupported", "getConnectedDevices", "getDevicesMatchingConnectionStates", "getConnectionState",
    "setConnectionPolicy", "getConnectionPolicy", "CONNECTION_POLICY_ALLOWED", "CONNECTION_POLICY_FORBIDDEN",
    "CONNECTION_POLICY_UNKNOWN", "LE_AUDIO", "LE_AUDIO_BROADCAST", "LE_AUDIO_BROADCAST_ASSISTANT",
    "FEATURE_BLUETOOTH_LE", "getCodecType", "getCodecPriority", "getSampleRate",
    "getBitsPerSample", "getChannelCount", "getFrameDuration", "getOctetsPerFrame",
    "CODEC_TYPE_LC3", "CODEC_PRIORITY_DISABLED", "CODEC_PRIORITY_DEFAULT", "CODEC_PRIORITY_HIGHEST",
    "SAMPLE_RATE_16000", "SAMPLE_RATE_24000", "SAMPLE_RATE_48000", "BITS_PER_SAMPLE_16",
    "BITS_PER_SAMPLE_24", "CHANNEL_COUNT_1", "CHANNEL_COUNT_2", "FRAME_DURATION_7500",
    "FRAME_DURATION_10000", "getInputCodecConfig", "getOutputCodecConfig", "getCodecsLocalCapabilities",
    "getCodecsSelectableCapabilities", "onCodecConfigChanged", "onGroupStatusChanged", "onGroupNodeAdded",
    "onGroupNodeRemoved", "startBroadcast", "stopBroadcast", "updateBroadcast",
    "getAllBroadcastMetadata", "onBroadcastStarted", "onBroadcastStopped", "onBroadcastUpdated",
    "onBroadcastMetadataChanged", "onPlaybackStarted", "onPlaybackStopped", "addSource",
    "removeSource", "modifySource", "getAllSources", "onSearchStarted",
    "onSearchStopped", "onSourceFound", "onSourceLost", "onSourceAdded",
    "onSourceModified", "onSourceRemoved", "onReceiveStateChanged", "getBroadcastId",
    "getSourceDevice", "getBroadcastName", "getBroadcastCode", "getPublicBroadcastMetadata",
    "getSubgroups", "getPaSyncInterval", "getPresentationDelayMicros", "getSourceId",
    "getPaSyncState", "getBigSyncState", "getBisSyncState", "isPublicBroadcast",
    "getSubgroupSettings", "getContentMetadata", "getCodecSpecificConfig", "getBisIndexes",
    "TYPE_BLE_HEADSET", "TYPE_BLE_SPEAKER", "TYPE_BLE_BROADCAST"
)

/** LE Audio words beside the previous audit set. (v0.1.419 LE Audio audit). */
internal val SCALA_LEAUDIO_WORDS = SCALA_MIDI_WORDS + setOf(
    "BluetoothLeAudio", "BluetoothLeAudioCodecConfig", "BluetoothLeAudioCodecStatus", "BluetoothLeBroadcast",
    "BluetoothLeBroadcastAssistant", "BluetoothLeBroadcastMetadata", "BluetoothLeBroadcastReceiveState", "BluetoothLeBroadcastSettings",
    "BluetoothLeBroadcastSubgroup", "BluetoothLeBroadcastSubgroupSettings", "isLeAudioSupported", "isLeAudioBroadcastSourceSupported",
    "isLeAudioBroadcastAssistantSupported", "getConnectedDevices", "getDevicesMatchingConnectionStates", "getConnectionState",
    "setConnectionPolicy", "getConnectionPolicy", "CONNECTION_POLICY_ALLOWED", "CONNECTION_POLICY_FORBIDDEN",
    "CONNECTION_POLICY_UNKNOWN", "LE_AUDIO", "LE_AUDIO_BROADCAST", "LE_AUDIO_BROADCAST_ASSISTANT",
    "FEATURE_BLUETOOTH_LE", "getCodecType", "getCodecPriority", "getSampleRate",
    "getBitsPerSample", "getChannelCount", "getFrameDuration", "getOctetsPerFrame",
    "CODEC_TYPE_LC3", "CODEC_PRIORITY_DISABLED", "CODEC_PRIORITY_DEFAULT", "CODEC_PRIORITY_HIGHEST",
    "SAMPLE_RATE_16000", "SAMPLE_RATE_24000", "SAMPLE_RATE_48000", "BITS_PER_SAMPLE_16",
    "BITS_PER_SAMPLE_24", "CHANNEL_COUNT_1", "CHANNEL_COUNT_2", "FRAME_DURATION_7500",
    "FRAME_DURATION_10000", "getInputCodecConfig", "getOutputCodecConfig", "getCodecsLocalCapabilities",
    "getCodecsSelectableCapabilities", "onCodecConfigChanged", "onGroupStatusChanged", "onGroupNodeAdded",
    "onGroupNodeRemoved", "startBroadcast", "stopBroadcast", "updateBroadcast",
    "getAllBroadcastMetadata", "onBroadcastStarted", "onBroadcastStopped", "onBroadcastUpdated",
    "onBroadcastMetadataChanged", "onPlaybackStarted", "onPlaybackStopped", "addSource",
    "removeSource", "modifySource", "getAllSources", "onSearchStarted",
    "onSearchStopped", "onSourceFound", "onSourceLost", "onSourceAdded",
    "onSourceModified", "onSourceRemoved", "onReceiveStateChanged", "getBroadcastId",
    "getSourceDevice", "getBroadcastName", "getBroadcastCode", "getPublicBroadcastMetadata",
    "getSubgroups", "getPaSyncInterval", "getPresentationDelayMicros", "getSourceId",
    "getPaSyncState", "getBigSyncState", "getBisSyncState", "isPublicBroadcast",
    "getSubgroupSettings", "getContentMetadata", "getCodecSpecificConfig", "getBisIndexes",
    "TYPE_BLE_HEADSET", "TYPE_BLE_SPEAKER", "TYPE_BLE_BROADCAST"
)

/** LE Audio words beside the previous audit set. (v0.1.419 LE Audio audit). */
internal val GROOVY_LEAUDIO_WORDS = GROOVY_MIDI_WORDS + setOf(
    "BluetoothLeAudio", "BluetoothLeAudioCodecConfig", "BluetoothLeAudioCodecStatus", "BluetoothLeBroadcast",
    "BluetoothLeBroadcastAssistant", "BluetoothLeBroadcastMetadata", "BluetoothLeBroadcastReceiveState", "BluetoothLeBroadcastSettings",
    "BluetoothLeBroadcastSubgroup", "BluetoothLeBroadcastSubgroupSettings", "isLeAudioSupported", "isLeAudioBroadcastSourceSupported",
    "isLeAudioBroadcastAssistantSupported", "getConnectedDevices", "getDevicesMatchingConnectionStates", "getConnectionState",
    "setConnectionPolicy", "getConnectionPolicy", "CONNECTION_POLICY_ALLOWED", "CONNECTION_POLICY_FORBIDDEN",
    "CONNECTION_POLICY_UNKNOWN", "LE_AUDIO", "LE_AUDIO_BROADCAST", "LE_AUDIO_BROADCAST_ASSISTANT",
    "FEATURE_BLUETOOTH_LE", "getCodecType", "getCodecPriority", "getSampleRate",
    "getBitsPerSample", "getChannelCount", "getFrameDuration", "getOctetsPerFrame",
    "CODEC_TYPE_LC3", "CODEC_PRIORITY_DISABLED", "CODEC_PRIORITY_DEFAULT", "CODEC_PRIORITY_HIGHEST",
    "SAMPLE_RATE_16000", "SAMPLE_RATE_24000", "SAMPLE_RATE_48000", "BITS_PER_SAMPLE_16",
    "BITS_PER_SAMPLE_24", "CHANNEL_COUNT_1", "CHANNEL_COUNT_2", "FRAME_DURATION_7500",
    "FRAME_DURATION_10000", "getInputCodecConfig", "getOutputCodecConfig", "getCodecsLocalCapabilities",
    "getCodecsSelectableCapabilities", "onCodecConfigChanged", "onGroupStatusChanged", "onGroupNodeAdded",
    "onGroupNodeRemoved", "startBroadcast", "stopBroadcast", "updateBroadcast",
    "getAllBroadcastMetadata", "onBroadcastStarted", "onBroadcastStopped", "onBroadcastUpdated",
    "onBroadcastMetadataChanged", "onPlaybackStarted", "onPlaybackStopped", "addSource",
    "removeSource", "modifySource", "getAllSources", "onSearchStarted",
    "onSearchStopped", "onSourceFound", "onSourceLost", "onSourceAdded",
    "onSourceModified", "onSourceRemoved", "onReceiveStateChanged", "getBroadcastId",
    "getSourceDevice", "getBroadcastName", "getBroadcastCode", "getPublicBroadcastMetadata",
    "getSubgroups", "getPaSyncInterval", "getPresentationDelayMicros", "getSourceId",
    "getPaSyncState", "getBigSyncState", "getBisSyncState", "isPublicBroadcast",
    "getSubgroupSettings", "getContentMetadata", "getCodecSpecificConfig", "getBisIndexes",
    "TYPE_BLE_HEADSET", "TYPE_BLE_SPEAKER", "TYPE_BLE_BROADCAST"
)

/** Camera extension words beside the previous audit set. (v0.1.420 camera extension audit). */
internal val KOTLIN_CAMERAEXT_WORDS = KOTLIN_LEAUDIO_WORDS + setOf(
    "ExtensionsManager", "ExtensionManager", "CameraExtensionCharacteristics", "EXTENSION_NIGHT",
    "EXTENSION_BOKEH", "EXTENSION_HDR", "EXTENSION_FACE_RETOUCH", "EXTENSION_AUTO",
    "EXTENSION_NONE", "EXTENSION_MODE_NONE", "EXTENSION_MODE_AUTO", "EXTENSION_MODE_BOKEH",
    "EXTENSION_MODE_HDR", "EXTENSION_MODE_NIGHT", "EXTENSION_MODE_FACE_RETOUCH", "isExtensionAvailable",
    "getExtensionStrengthRange", "setExtensionStrength", "getSupportedExtensions", "getExtensionEnabledCameraSelector",
    "getEstimatedCaptureLatencyRange", "bindToLifecycle", "takePicture", "UltraHdr",
    "Gainmap", "getGainmap", "setGainmap", "hasGainmap",
    "isUltraHdr", "setUltraHdr", "getGainmapContents", "setGainmapContents",
    "getRatioMin", "getRatioMax", "getGamma", "getEpsilonSdr",
    "getEpsilonHdr", "getDisplayRatioForFullHdr", "getMinDisplayRatioForHdrTransition", "DynamicRange",
    "DynamicRangeProfiles", "DYNAMIC_RANGE_SDR", "DYNAMIC_RANGE_HDR10", "DYNAMIC_RANGE_HLG10",
    "DYNAMIC_RANGE_HDR10_PLUS", "DYNAMIC_RANGE_UNSPECIFIED", "getSupportedDynamicRangeProfiles", "setDynamicRangeProfile",
    "getDynamicRangeProfile", "setDynamicRange", "getDynamicRange", "ENCODING_SDR",
    "ENCODING_HLG", "ENCODING_HDR10", "ENCODING_HDR10_PLUS", "ENCODING_DOLBY_VISION",
    "BIT_DEPTH_8_BIT", "BIT_DEPTH_10_BIT", "BIT_DEPTH_UNSPECIFIED", "HLG_10_BIT",
    "HDR10_10_BIT", "HDR10_PLUS_10_BIT", "DOLBY_VISION_10_BIT", "DOLBY_VISION_8_BIT",
    "getEncoding", "getBitDepth", "COLOR_MODE_DEFAULT", "COLOR_MODE_WIDE_COLOR_GAMUT",
    "COLOR_MODE_HDR", "isHdrSdrRatioAvailable", "CONTROL_SCENE_MODE_HDR", "CONTROL_SCENE_MODE_NIGHT",
    "CONTROL_SCENE_MODE_NIGHT_PORTRAIT", "REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES", "MODE_NIGHT_AUTO", "nightMode",
    "ExtensionMode", "setExtensionMode", "getExtensionMode", "OUTPUT_FORMAT_JPEG_ULTRA_HDR",
    "BUFFER_FORMAT_JPEG_ULTRA_HDR", "isJpegUltraHdrSupported", "CAPTURE_MODE_ZERO_SHUTTER_LAG", "OnImageCapturedCallback",
    "OnImageSavedCallback", "ImageProxy", "OutputFileOptions"
)

/** Camera extension words beside the previous audit set. (v0.1.420 camera extension audit). */
internal val JAVA_CAMERAEXT_WORDS = JAVA_LEAUDIO_WORDS + setOf(
    "ExtensionsManager", "ExtensionManager", "CameraExtensionCharacteristics", "EXTENSION_NIGHT",
    "EXTENSION_BOKEH", "EXTENSION_HDR", "EXTENSION_FACE_RETOUCH", "EXTENSION_AUTO",
    "EXTENSION_NONE", "EXTENSION_MODE_NONE", "EXTENSION_MODE_AUTO", "EXTENSION_MODE_BOKEH",
    "EXTENSION_MODE_HDR", "EXTENSION_MODE_NIGHT", "EXTENSION_MODE_FACE_RETOUCH", "isExtensionAvailable",
    "getExtensionStrengthRange", "setExtensionStrength", "getSupportedExtensions", "getExtensionEnabledCameraSelector",
    "getEstimatedCaptureLatencyRange", "bindToLifecycle", "takePicture", "UltraHdr",
    "Gainmap", "getGainmap", "setGainmap", "hasGainmap",
    "isUltraHdr", "setUltraHdr", "getGainmapContents", "setGainmapContents",
    "getRatioMin", "getRatioMax", "getGamma", "getEpsilonSdr",
    "getEpsilonHdr", "getDisplayRatioForFullHdr", "getMinDisplayRatioForHdrTransition", "DynamicRange",
    "DynamicRangeProfiles", "DYNAMIC_RANGE_SDR", "DYNAMIC_RANGE_HDR10", "DYNAMIC_RANGE_HLG10",
    "DYNAMIC_RANGE_HDR10_PLUS", "DYNAMIC_RANGE_UNSPECIFIED", "getSupportedDynamicRangeProfiles", "setDynamicRangeProfile",
    "getDynamicRangeProfile", "setDynamicRange", "getDynamicRange", "ENCODING_SDR",
    "ENCODING_HLG", "ENCODING_HDR10", "ENCODING_HDR10_PLUS", "ENCODING_DOLBY_VISION",
    "BIT_DEPTH_8_BIT", "BIT_DEPTH_10_BIT", "BIT_DEPTH_UNSPECIFIED", "HLG_10_BIT",
    "HDR10_10_BIT", "HDR10_PLUS_10_BIT", "DOLBY_VISION_10_BIT", "DOLBY_VISION_8_BIT",
    "getEncoding", "getBitDepth", "COLOR_MODE_DEFAULT", "COLOR_MODE_WIDE_COLOR_GAMUT",
    "COLOR_MODE_HDR", "isHdrSdrRatioAvailable", "CONTROL_SCENE_MODE_HDR", "CONTROL_SCENE_MODE_NIGHT",
    "CONTROL_SCENE_MODE_NIGHT_PORTRAIT", "REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES", "MODE_NIGHT_AUTO", "nightMode",
    "ExtensionMode", "setExtensionMode", "getExtensionMode", "OUTPUT_FORMAT_JPEG_ULTRA_HDR",
    "BUFFER_FORMAT_JPEG_ULTRA_HDR", "isJpegUltraHdrSupported", "CAPTURE_MODE_ZERO_SHUTTER_LAG", "OnImageCapturedCallback",
    "OnImageSavedCallback", "ImageProxy", "OutputFileOptions"
)

/** Camera extension words beside the previous audit set. (v0.1.420 camera extension audit). */
internal val SCALA_CAMERAEXT_WORDS = SCALA_LEAUDIO_WORDS + setOf(
    "ExtensionsManager", "ExtensionManager", "CameraExtensionCharacteristics", "EXTENSION_NIGHT",
    "EXTENSION_BOKEH", "EXTENSION_HDR", "EXTENSION_FACE_RETOUCH", "EXTENSION_AUTO",
    "EXTENSION_NONE", "EXTENSION_MODE_NONE", "EXTENSION_MODE_AUTO", "EXTENSION_MODE_BOKEH",
    "EXTENSION_MODE_HDR", "EXTENSION_MODE_NIGHT", "EXTENSION_MODE_FACE_RETOUCH", "isExtensionAvailable",
    "getExtensionStrengthRange", "setExtensionStrength", "getSupportedExtensions", "getExtensionEnabledCameraSelector",
    "getEstimatedCaptureLatencyRange", "bindToLifecycle", "takePicture", "UltraHdr",
    "Gainmap", "getGainmap", "setGainmap", "hasGainmap",
    "isUltraHdr", "setUltraHdr", "getGainmapContents", "setGainmapContents",
    "getRatioMin", "getRatioMax", "getGamma", "getEpsilonSdr",
    "getEpsilonHdr", "getDisplayRatioForFullHdr", "getMinDisplayRatioForHdrTransition", "DynamicRange",
    "DynamicRangeProfiles", "DYNAMIC_RANGE_SDR", "DYNAMIC_RANGE_HDR10", "DYNAMIC_RANGE_HLG10",
    "DYNAMIC_RANGE_HDR10_PLUS", "DYNAMIC_RANGE_UNSPECIFIED", "getSupportedDynamicRangeProfiles", "setDynamicRangeProfile",
    "getDynamicRangeProfile", "setDynamicRange", "getDynamicRange", "ENCODING_SDR",
    "ENCODING_HLG", "ENCODING_HDR10", "ENCODING_HDR10_PLUS", "ENCODING_DOLBY_VISION",
    "BIT_DEPTH_8_BIT", "BIT_DEPTH_10_BIT", "BIT_DEPTH_UNSPECIFIED", "HLG_10_BIT",
    "HDR10_10_BIT", "HDR10_PLUS_10_BIT", "DOLBY_VISION_10_BIT", "DOLBY_VISION_8_BIT",
    "getEncoding", "getBitDepth", "COLOR_MODE_DEFAULT", "COLOR_MODE_WIDE_COLOR_GAMUT",
    "COLOR_MODE_HDR", "isHdrSdrRatioAvailable", "CONTROL_SCENE_MODE_HDR", "CONTROL_SCENE_MODE_NIGHT",
    "CONTROL_SCENE_MODE_NIGHT_PORTRAIT", "REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES", "MODE_NIGHT_AUTO", "nightMode",
    "ExtensionMode", "setExtensionMode", "getExtensionMode", "OUTPUT_FORMAT_JPEG_ULTRA_HDR",
    "BUFFER_FORMAT_JPEG_ULTRA_HDR", "isJpegUltraHdrSupported", "CAPTURE_MODE_ZERO_SHUTTER_LAG", "OnImageCapturedCallback",
    "OnImageSavedCallback", "ImageProxy", "OutputFileOptions"
)

/** Camera extension words beside the previous audit set. (v0.1.420 camera extension audit). */
internal val GROOVY_CAMERAEXT_WORDS = GROOVY_LEAUDIO_WORDS + setOf(
    "ExtensionsManager", "ExtensionManager", "CameraExtensionCharacteristics", "EXTENSION_NIGHT",
    "EXTENSION_BOKEH", "EXTENSION_HDR", "EXTENSION_FACE_RETOUCH", "EXTENSION_AUTO",
    "EXTENSION_NONE", "EXTENSION_MODE_NONE", "EXTENSION_MODE_AUTO", "EXTENSION_MODE_BOKEH",
    "EXTENSION_MODE_HDR", "EXTENSION_MODE_NIGHT", "EXTENSION_MODE_FACE_RETOUCH", "isExtensionAvailable",
    "getExtensionStrengthRange", "setExtensionStrength", "getSupportedExtensions", "getExtensionEnabledCameraSelector",
    "getEstimatedCaptureLatencyRange", "bindToLifecycle", "takePicture", "UltraHdr",
    "Gainmap", "getGainmap", "setGainmap", "hasGainmap",
    "isUltraHdr", "setUltraHdr", "getGainmapContents", "setGainmapContents",
    "getRatioMin", "getRatioMax", "getGamma", "getEpsilonSdr",
    "getEpsilonHdr", "getDisplayRatioForFullHdr", "getMinDisplayRatioForHdrTransition", "DynamicRange",
    "DynamicRangeProfiles", "DYNAMIC_RANGE_SDR", "DYNAMIC_RANGE_HDR10", "DYNAMIC_RANGE_HLG10",
    "DYNAMIC_RANGE_HDR10_PLUS", "DYNAMIC_RANGE_UNSPECIFIED", "getSupportedDynamicRangeProfiles", "setDynamicRangeProfile",
    "getDynamicRangeProfile", "setDynamicRange", "getDynamicRange", "ENCODING_SDR",
    "ENCODING_HLG", "ENCODING_HDR10", "ENCODING_HDR10_PLUS", "ENCODING_DOLBY_VISION",
    "BIT_DEPTH_8_BIT", "BIT_DEPTH_10_BIT", "BIT_DEPTH_UNSPECIFIED", "HLG_10_BIT",
    "HDR10_10_BIT", "HDR10_PLUS_10_BIT", "DOLBY_VISION_10_BIT", "DOLBY_VISION_8_BIT",
    "getEncoding", "getBitDepth", "COLOR_MODE_DEFAULT", "COLOR_MODE_WIDE_COLOR_GAMUT",
    "COLOR_MODE_HDR", "isHdrSdrRatioAvailable", "CONTROL_SCENE_MODE_HDR", "CONTROL_SCENE_MODE_NIGHT",
    "CONTROL_SCENE_MODE_NIGHT_PORTRAIT", "REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES", "MODE_NIGHT_AUTO", "nightMode",
    "ExtensionMode", "setExtensionMode", "getExtensionMode", "OUTPUT_FORMAT_JPEG_ULTRA_HDR",
    "BUFFER_FORMAT_JPEG_ULTRA_HDR", "isJpegUltraHdrSupported", "CAPTURE_MODE_ZERO_SHUTTER_LAG", "OnImageCapturedCallback",
    "OnImageSavedCallback", "ImageProxy", "OutputFileOptions"
)

/** Codec words beside the previous audit set. (v0.1.421 codec audit). */
internal val KOTLIN_CODEC_WORDS = KOTLIN_CAMERAEXT_WORDS + setOf(
    "PerformancePoint", "CodecException", "createDecoderByType", "createEncoderByType",
    "createByCodecName", "findDecoderForFormat", "findEncoderForFormat", "getCodecInfoAt",
    "getCodecCount", "getCodecInfos", "isHardwareAccelerated", "isEncoder",
    "isSoftwareOnly", "isVendor", "isAlias", "getCanonicalName",
    "getSupportedTypes", "getCapabilitiesForType", "isFeatureSupported", "isFeatureRequired",
    "getMaxSupportedInstances", "getProfileLevels", "isFormatSupported", "getVideoCapabilities",
    "getAudioCapabilities", "getEncoderCapabilities", "getSupportedColorFormats", "getBitrateRange",
    "getSupportedPerformancePoints", "getComplexityRange", "getQualityRange", "isBitrateModeSupported",
    "getDefaultColorFormat", "getSupportedSampleRates", "isSampleRateSupported", "getMaxInputChannelCount",
    "getSupportedWidths", "getSupportedHeights", "getSupportedFrameRates", "getAchievableFrameRatesFor",
    "MIMETYPE_VIDEO_AV1", "MIMETYPE_VIDEO_HEVC", "MIMETYPE_VIDEO_AVC", "MIMETYPE_VIDEO_VP9",
    "MIMETYPE_VIDEO_VP8", "MIMETYPE_VIDEO_DOLBY_VISION", "MIMETYPE_VIDEO_MPEG2", "MIMETYPE_VIDEO_MPEG4",
    "MIMETYPE_VIDEO_RAW", "MIMETYPE_AUDIO_OPUS", "MIMETYPE_AUDIO_AAC", "MIMETYPE_AUDIO_FLAC",
    "MIMETYPE_AUDIO_MPEG", "MIMETYPE_AUDIO_RAW", "MIMETYPE_AUDIO_VORBIS", "MIMETYPE_AUDIO_AMR_NB",
    "MIMETYPE_AUDIO_AMR_WB", "MIMETYPE_AUDIO_AC3", "MIMETYPE_AUDIO_EAC3", "MIMETYPE_AUDIO_EAC3_JOC",
    "MIMETYPE_AUDIO_DTS", "MIMETYPE_AUDIO_DOLBY_TRUEHD", "AV1ProfileMain8", "AV1ProfileMain10",
    "AV1ProfileMain10HDR10", "AV1ProfileMain10HDR10Plus", "AV1Level21", "AV1Level31",
    "AV1Level41", "AV1Level51", "AV1Level61", "HEVCProfileMain",
    "HEVCProfileMain10", "HEVCProfileMain10HDR10", "HEVCProfileMain10HDR10Plus", "HEVCProfileMainStill",
    "HEVCHighTierLevel41", "HEVCMainTierLevel41", "AVCProfileBaseline", "AVCProfileMain",
    "AVCProfileHigh", "AVCProfileHigh10", "AVCProfileHigh422", "AVCProfileHigh444",
    "AVCProfileConstrainedBaseline", "AVCProfileConstrainedHigh", "AVCLevel41", "VP9Profile0",
    "VP9Profile1", "VP9Profile2", "VP9Profile3", "VP9Profile2HDR",
    "VP9Profile3HDR", "VP9Level41", "DolbyVisionProfileDvheSt", "DolbyVisionProfileDvavPer",
    "FEATURE_SecurePlayback", "FEATURE_TunneledPlayback", "FEATURE_AdaptivePlayback", "FEATURE_PartialFrame",
    "FEATURE_MultipleFrames", "FEATURE_DynamicTimestamp", "FEATURE_FrameParsing", "FEATURE_IntraRefresh",
    "FEATURE_HdrEditing", "FEATURE_HlgEditing", "FEATURE_DetachedSurface", "FEATURE_LowLatency",
    "FEATURE_EncodingStatistics", "FEATURE_QpBounds", "COLOR_FormatSurface", "COLOR_FormatYUV420Flexible",
    "COLOR_FormatYUV420Planar", "COLOR_FormatYUV420SemiPlanar", "COLOR_Format32bitARGB8888", "COLOR_FormatRGBFlexible",
    "BITRATE_MODE_CBR", "BITRATE_MODE_VBR", "BITRATE_MODE_CQ", "BITRATE_MODE_CBR_FD",
    "REGULAR_CODECS", "ALL_CODECS", "VideoDecoder", "VideoEncoder",
    "AudioDecoder", "AudioEncoder"
)

/** Codec words beside the previous audit set. (v0.1.421 codec audit). */
internal val JAVA_CODEC_WORDS = JAVA_CAMERAEXT_WORDS + setOf(
    "PerformancePoint", "CodecException", "createDecoderByType", "createEncoderByType",
    "createByCodecName", "findDecoderForFormat", "findEncoderForFormat", "getCodecInfoAt",
    "getCodecCount", "getCodecInfos", "isHardwareAccelerated", "isEncoder",
    "isSoftwareOnly", "isVendor", "isAlias", "getCanonicalName",
    "getSupportedTypes", "getCapabilitiesForType", "isFeatureSupported", "isFeatureRequired",
    "getMaxSupportedInstances", "getProfileLevels", "isFormatSupported", "getVideoCapabilities",
    "getAudioCapabilities", "getEncoderCapabilities", "getSupportedColorFormats", "getBitrateRange",
    "getSupportedPerformancePoints", "getComplexityRange", "getQualityRange", "isBitrateModeSupported",
    "getDefaultColorFormat", "getSupportedSampleRates", "isSampleRateSupported", "getMaxInputChannelCount",
    "getSupportedWidths", "getSupportedHeights", "getSupportedFrameRates", "getAchievableFrameRatesFor",
    "MIMETYPE_VIDEO_AV1", "MIMETYPE_VIDEO_HEVC", "MIMETYPE_VIDEO_AVC", "MIMETYPE_VIDEO_VP9",
    "MIMETYPE_VIDEO_VP8", "MIMETYPE_VIDEO_DOLBY_VISION", "MIMETYPE_VIDEO_MPEG2", "MIMETYPE_VIDEO_MPEG4",
    "MIMETYPE_VIDEO_RAW", "MIMETYPE_AUDIO_OPUS", "MIMETYPE_AUDIO_AAC", "MIMETYPE_AUDIO_FLAC",
    "MIMETYPE_AUDIO_MPEG", "MIMETYPE_AUDIO_RAW", "MIMETYPE_AUDIO_VORBIS", "MIMETYPE_AUDIO_AMR_NB",
    "MIMETYPE_AUDIO_AMR_WB", "MIMETYPE_AUDIO_AC3", "MIMETYPE_AUDIO_EAC3", "MIMETYPE_AUDIO_EAC3_JOC",
    "MIMETYPE_AUDIO_DTS", "MIMETYPE_AUDIO_DOLBY_TRUEHD", "AV1ProfileMain8", "AV1ProfileMain10",
    "AV1ProfileMain10HDR10", "AV1ProfileMain10HDR10Plus", "AV1Level21", "AV1Level31",
    "AV1Level41", "AV1Level51", "AV1Level61", "HEVCProfileMain",
    "HEVCProfileMain10", "HEVCProfileMain10HDR10", "HEVCProfileMain10HDR10Plus", "HEVCProfileMainStill",
    "HEVCHighTierLevel41", "HEVCMainTierLevel41", "AVCProfileBaseline", "AVCProfileMain",
    "AVCProfileHigh", "AVCProfileHigh10", "AVCProfileHigh422", "AVCProfileHigh444",
    "AVCProfileConstrainedBaseline", "AVCProfileConstrainedHigh", "AVCLevel41", "VP9Profile0",
    "VP9Profile1", "VP9Profile2", "VP9Profile3", "VP9Profile2HDR",
    "VP9Profile3HDR", "VP9Level41", "DolbyVisionProfileDvheSt", "DolbyVisionProfileDvavPer",
    "FEATURE_SecurePlayback", "FEATURE_TunneledPlayback", "FEATURE_AdaptivePlayback", "FEATURE_PartialFrame",
    "FEATURE_MultipleFrames", "FEATURE_DynamicTimestamp", "FEATURE_FrameParsing", "FEATURE_IntraRefresh",
    "FEATURE_HdrEditing", "FEATURE_HlgEditing", "FEATURE_DetachedSurface", "FEATURE_LowLatency",
    "FEATURE_EncodingStatistics", "FEATURE_QpBounds", "COLOR_FormatSurface", "COLOR_FormatYUV420Flexible",
    "COLOR_FormatYUV420Planar", "COLOR_FormatYUV420SemiPlanar", "COLOR_Format32bitARGB8888", "COLOR_FormatRGBFlexible",
    "BITRATE_MODE_CBR", "BITRATE_MODE_VBR", "BITRATE_MODE_CQ", "BITRATE_MODE_CBR_FD",
    "REGULAR_CODECS", "ALL_CODECS", "VideoDecoder", "VideoEncoder",
    "AudioDecoder", "AudioEncoder"
)

/** Codec words beside the previous audit set. (v0.1.421 codec audit). */
internal val SCALA_CODEC_WORDS = SCALA_CAMERAEXT_WORDS + setOf(
    "PerformancePoint", "CodecException", "createDecoderByType", "createEncoderByType",
    "createByCodecName", "findDecoderForFormat", "findEncoderForFormat", "getCodecInfoAt",
    "getCodecCount", "getCodecInfos", "isHardwareAccelerated", "isEncoder",
    "isSoftwareOnly", "isVendor", "isAlias", "getCanonicalName",
    "getSupportedTypes", "getCapabilitiesForType", "isFeatureSupported", "isFeatureRequired",
    "getMaxSupportedInstances", "getProfileLevels", "isFormatSupported", "getVideoCapabilities",
    "getAudioCapabilities", "getEncoderCapabilities", "getSupportedColorFormats", "getBitrateRange",
    "getSupportedPerformancePoints", "getComplexityRange", "getQualityRange", "isBitrateModeSupported",
    "getDefaultColorFormat", "getSupportedSampleRates", "isSampleRateSupported", "getMaxInputChannelCount",
    "getSupportedWidths", "getSupportedHeights", "getSupportedFrameRates", "getAchievableFrameRatesFor",
    "MIMETYPE_VIDEO_AV1", "MIMETYPE_VIDEO_HEVC", "MIMETYPE_VIDEO_AVC", "MIMETYPE_VIDEO_VP9",
    "MIMETYPE_VIDEO_VP8", "MIMETYPE_VIDEO_DOLBY_VISION", "MIMETYPE_VIDEO_MPEG2", "MIMETYPE_VIDEO_MPEG4",
    "MIMETYPE_VIDEO_RAW", "MIMETYPE_AUDIO_OPUS", "MIMETYPE_AUDIO_AAC", "MIMETYPE_AUDIO_FLAC",
    "MIMETYPE_AUDIO_MPEG", "MIMETYPE_AUDIO_RAW", "MIMETYPE_AUDIO_VORBIS", "MIMETYPE_AUDIO_AMR_NB",
    "MIMETYPE_AUDIO_AMR_WB", "MIMETYPE_AUDIO_AC3", "MIMETYPE_AUDIO_EAC3", "MIMETYPE_AUDIO_EAC3_JOC",
    "MIMETYPE_AUDIO_DTS", "MIMETYPE_AUDIO_DOLBY_TRUEHD", "AV1ProfileMain8", "AV1ProfileMain10",
    "AV1ProfileMain10HDR10", "AV1ProfileMain10HDR10Plus", "AV1Level21", "AV1Level31",
    "AV1Level41", "AV1Level51", "AV1Level61", "HEVCProfileMain",
    "HEVCProfileMain10", "HEVCProfileMain10HDR10", "HEVCProfileMain10HDR10Plus", "HEVCProfileMainStill",
    "HEVCHighTierLevel41", "HEVCMainTierLevel41", "AVCProfileBaseline", "AVCProfileMain",
    "AVCProfileHigh", "AVCProfileHigh10", "AVCProfileHigh422", "AVCProfileHigh444",
    "AVCProfileConstrainedBaseline", "AVCProfileConstrainedHigh", "AVCLevel41", "VP9Profile0",
    "VP9Profile1", "VP9Profile2", "VP9Profile3", "VP9Profile2HDR",
    "VP9Profile3HDR", "VP9Level41", "DolbyVisionProfileDvheSt", "DolbyVisionProfileDvavPer",
    "FEATURE_SecurePlayback", "FEATURE_TunneledPlayback", "FEATURE_AdaptivePlayback", "FEATURE_PartialFrame",
    "FEATURE_MultipleFrames", "FEATURE_DynamicTimestamp", "FEATURE_FrameParsing", "FEATURE_IntraRefresh",
    "FEATURE_HdrEditing", "FEATURE_HlgEditing", "FEATURE_DetachedSurface", "FEATURE_LowLatency",
    "FEATURE_EncodingStatistics", "FEATURE_QpBounds", "COLOR_FormatSurface", "COLOR_FormatYUV420Flexible",
    "COLOR_FormatYUV420Planar", "COLOR_FormatYUV420SemiPlanar", "COLOR_Format32bitARGB8888", "COLOR_FormatRGBFlexible",
    "BITRATE_MODE_CBR", "BITRATE_MODE_VBR", "BITRATE_MODE_CQ", "BITRATE_MODE_CBR_FD",
    "REGULAR_CODECS", "ALL_CODECS", "VideoDecoder", "VideoEncoder",
    "AudioDecoder", "AudioEncoder"
)

/** Codec words beside the previous audit set. (v0.1.421 codec audit). */
internal val GROOVY_CODEC_WORDS = GROOVY_CAMERAEXT_WORDS + setOf(
    "PerformancePoint", "CodecException", "createDecoderByType", "createEncoderByType",
    "createByCodecName", "findDecoderForFormat", "findEncoderForFormat", "getCodecInfoAt",
    "getCodecCount", "getCodecInfos", "isHardwareAccelerated", "isEncoder",
    "isSoftwareOnly", "isVendor", "isAlias", "getCanonicalName",
    "getSupportedTypes", "getCapabilitiesForType", "isFeatureSupported", "isFeatureRequired",
    "getMaxSupportedInstances", "getProfileLevels", "isFormatSupported", "getVideoCapabilities",
    "getAudioCapabilities", "getEncoderCapabilities", "getSupportedColorFormats", "getBitrateRange",
    "getSupportedPerformancePoints", "getComplexityRange", "getQualityRange", "isBitrateModeSupported",
    "getDefaultColorFormat", "getSupportedSampleRates", "isSampleRateSupported", "getMaxInputChannelCount",
    "getSupportedWidths", "getSupportedHeights", "getSupportedFrameRates", "getAchievableFrameRatesFor",
    "MIMETYPE_VIDEO_AV1", "MIMETYPE_VIDEO_HEVC", "MIMETYPE_VIDEO_AVC", "MIMETYPE_VIDEO_VP9",
    "MIMETYPE_VIDEO_VP8", "MIMETYPE_VIDEO_DOLBY_VISION", "MIMETYPE_VIDEO_MPEG2", "MIMETYPE_VIDEO_MPEG4",
    "MIMETYPE_VIDEO_RAW", "MIMETYPE_AUDIO_OPUS", "MIMETYPE_AUDIO_AAC", "MIMETYPE_AUDIO_FLAC",
    "MIMETYPE_AUDIO_MPEG", "MIMETYPE_AUDIO_RAW", "MIMETYPE_AUDIO_VORBIS", "MIMETYPE_AUDIO_AMR_NB",
    "MIMETYPE_AUDIO_AMR_WB", "MIMETYPE_AUDIO_AC3", "MIMETYPE_AUDIO_EAC3", "MIMETYPE_AUDIO_EAC3_JOC",
    "MIMETYPE_AUDIO_DTS", "MIMETYPE_AUDIO_DOLBY_TRUEHD", "AV1ProfileMain8", "AV1ProfileMain10",
    "AV1ProfileMain10HDR10", "AV1ProfileMain10HDR10Plus", "AV1Level21", "AV1Level31",
    "AV1Level41", "AV1Level51", "AV1Level61", "HEVCProfileMain",
    "HEVCProfileMain10", "HEVCProfileMain10HDR10", "HEVCProfileMain10HDR10Plus", "HEVCProfileMainStill",
    "HEVCHighTierLevel41", "HEVCMainTierLevel41", "AVCProfileBaseline", "AVCProfileMain",
    "AVCProfileHigh", "AVCProfileHigh10", "AVCProfileHigh422", "AVCProfileHigh444",
    "AVCProfileConstrainedBaseline", "AVCProfileConstrainedHigh", "AVCLevel41", "VP9Profile0",
    "VP9Profile1", "VP9Profile2", "VP9Profile3", "VP9Profile2HDR",
    "VP9Profile3HDR", "VP9Level41", "DolbyVisionProfileDvheSt", "DolbyVisionProfileDvavPer",
    "FEATURE_SecurePlayback", "FEATURE_TunneledPlayback", "FEATURE_AdaptivePlayback", "FEATURE_PartialFrame",
    "FEATURE_MultipleFrames", "FEATURE_DynamicTimestamp", "FEATURE_FrameParsing", "FEATURE_IntraRefresh",
    "FEATURE_HdrEditing", "FEATURE_HlgEditing", "FEATURE_DetachedSurface", "FEATURE_LowLatency",
    "FEATURE_EncodingStatistics", "FEATURE_QpBounds", "COLOR_FormatSurface", "COLOR_FormatYUV420Flexible",
    "COLOR_FormatYUV420Planar", "COLOR_FormatYUV420SemiPlanar", "COLOR_Format32bitARGB8888", "COLOR_FormatRGBFlexible",
    "BITRATE_MODE_CBR", "BITRATE_MODE_VBR", "BITRATE_MODE_CQ", "BITRATE_MODE_CBR_FD",
    "REGULAR_CODECS", "ALL_CODECS", "VideoDecoder", "VideoEncoder",
    "AudioDecoder", "AudioEncoder"
)

/** Spatial audio words beside the previous audit set. (v0.1.422 spatial audit). */
internal val KOTLIN_SPATIAL_WORDS = KOTLIN_CODEC_WORDS + setOf(
    "Spatializer", "getSpatializer", "OnSpatializerStateChangedListener", "OnHeadTrackerAvailableListener",
    "canBeSpatialized", "getImmersiveAudioLevel", "immersiveAudioLevel", "getSpatializedChannelMasks",
    "isHeadTrackerAvailable", "addOnSpatializerStateChangedListener", "removeOnSpatializerStateChangedListener", "addOnHeadTrackerAvailableListener",
    "removeOnHeadTrackerAvailableListener", "onSpatializerAvailableChanged", "onSpatializerEnabledChanged", "onHeadTrackerAvailableChanged",
    "SPATIALIZER_IMMERSIVE_LEVEL_NONE", "SPATIALIZER_IMMERSIVE_LEVEL_MULTICHANNEL", "SPATIALIZER_IMMERSIVE_LEVEL_OTHER", "setSpatializationBehavior",
    "getSpatializationBehavior", "spatializationBehavior", "SPATIALIZATION_BEHAVIOR_AUTO", "SPATIALIZATION_BEHAVIOR_NEVER",
    "setIsContentSpatialized", "isContentSpatialized", "setUsage", "setContentType",
    "setAllowedCapturePolicy", "getAllowedCapturePolicy", "CHANNEL_OUT_MONO", "CHANNEL_OUT_STEREO",
    "CHANNEL_OUT_QUAD", "CHANNEL_OUT_5POINT1", "CHANNEL_OUT_7POINT1_SURROUND", "CHANNEL_OUT_5POINT1POINT2",
    "CHANNEL_OUT_5POINT1POINT4", "CHANNEL_OUT_7POINT1POINT2", "CHANNEL_OUT_7POINT1POINT4", "CHANNEL_OUT_9POINT1POINT4",
    "CHANNEL_OUT_9POINT1POINT6", "CHANNEL_OUT_FRONT_LEFT", "CHANNEL_OUT_FRONT_RIGHT", "CHANNEL_OUT_FRONT_CENTER",
    "CHANNEL_OUT_LOW_FREQUENCY", "CHANNEL_OUT_BACK_LEFT", "CHANNEL_OUT_BACK_RIGHT", "CHANNEL_OUT_BACK_CENTER",
    "CHANNEL_OUT_SIDE_LEFT", "CHANNEL_OUT_SIDE_RIGHT", "CHANNEL_OUT_FRONT_LEFT_OF_CENTER", "CHANNEL_OUT_FRONT_RIGHT_OF_CENTER",
    "CHANNEL_OUT_TOP_FRONT_LEFT", "CHANNEL_OUT_TOP_FRONT_CENTER", "CHANNEL_OUT_TOP_FRONT_RIGHT", "CHANNEL_OUT_TOP_BACK_LEFT",
    "CHANNEL_OUT_TOP_BACK_CENTER", "CHANNEL_OUT_TOP_BACK_RIGHT", "CHANNEL_OUT_TOP_SIDE_LEFT", "CHANNEL_OUT_TOP_SIDE_RIGHT",
    "CHANNEL_OUT_BOTTOM_FRONT_LEFT", "CHANNEL_OUT_BOTTOM_FRONT_CENTER", "CHANNEL_OUT_BOTTOM_FRONT_RIGHT", "CHANNEL_OUT_LOW_FREQUENCY_2",
    "CHANNEL_OUT_FRONT_WIDE_LEFT", "CHANNEL_OUT_FRONT_WIDE_RIGHT", "ENCODING_E_AC3_JOC", "ENCODING_AC4",
    "ENCODING_DOLBY_TRUEHD", "ENCODING_DTS_HD", "ENCODING_DTS_UHD", "ENCODING_IEC61937",
    "setAudioFormat", "setBufferSizeInBytes", "setTransferMode", "setPerformanceMode",
    "setOffloadedPlayback", "PERFORMANCE_MODE_LOW_LATENCY", "PERFORMANCE_MODE_POWER_SAVING", "PERFORMANCE_MODE_NONE",
    "TRANSFER_STREAM", "TRANSFER_STATIC", "AudioProfile", "getAudioProfiles",
    "getDirectPlaybackSupport", "isDirectPlaybackSupported", "USAGE_GAME", "setAudioAttributes"
)

/** Spatial audio words beside the previous audit set. (v0.1.422 spatial audit). */
internal val JAVA_SPATIAL_WORDS = JAVA_CODEC_WORDS + setOf(
    "Spatializer", "getSpatializer", "OnSpatializerStateChangedListener", "OnHeadTrackerAvailableListener",
    "canBeSpatialized", "getImmersiveAudioLevel", "immersiveAudioLevel", "getSpatializedChannelMasks",
    "isHeadTrackerAvailable", "addOnSpatializerStateChangedListener", "removeOnSpatializerStateChangedListener", "addOnHeadTrackerAvailableListener",
    "removeOnHeadTrackerAvailableListener", "onSpatializerAvailableChanged", "onSpatializerEnabledChanged", "onHeadTrackerAvailableChanged",
    "SPATIALIZER_IMMERSIVE_LEVEL_NONE", "SPATIALIZER_IMMERSIVE_LEVEL_MULTICHANNEL", "SPATIALIZER_IMMERSIVE_LEVEL_OTHER", "setSpatializationBehavior",
    "getSpatializationBehavior", "spatializationBehavior", "SPATIALIZATION_BEHAVIOR_AUTO", "SPATIALIZATION_BEHAVIOR_NEVER",
    "setIsContentSpatialized", "isContentSpatialized", "setUsage", "setContentType",
    "setAllowedCapturePolicy", "getAllowedCapturePolicy", "CHANNEL_OUT_MONO", "CHANNEL_OUT_STEREO",
    "CHANNEL_OUT_QUAD", "CHANNEL_OUT_5POINT1", "CHANNEL_OUT_7POINT1_SURROUND", "CHANNEL_OUT_5POINT1POINT2",
    "CHANNEL_OUT_5POINT1POINT4", "CHANNEL_OUT_7POINT1POINT2", "CHANNEL_OUT_7POINT1POINT4", "CHANNEL_OUT_9POINT1POINT4",
    "CHANNEL_OUT_9POINT1POINT6", "CHANNEL_OUT_FRONT_LEFT", "CHANNEL_OUT_FRONT_RIGHT", "CHANNEL_OUT_FRONT_CENTER",
    "CHANNEL_OUT_LOW_FREQUENCY", "CHANNEL_OUT_BACK_LEFT", "CHANNEL_OUT_BACK_RIGHT", "CHANNEL_OUT_BACK_CENTER",
    "CHANNEL_OUT_SIDE_LEFT", "CHANNEL_OUT_SIDE_RIGHT", "CHANNEL_OUT_FRONT_LEFT_OF_CENTER", "CHANNEL_OUT_FRONT_RIGHT_OF_CENTER",
    "CHANNEL_OUT_TOP_FRONT_LEFT", "CHANNEL_OUT_TOP_FRONT_CENTER", "CHANNEL_OUT_TOP_FRONT_RIGHT", "CHANNEL_OUT_TOP_BACK_LEFT",
    "CHANNEL_OUT_TOP_BACK_CENTER", "CHANNEL_OUT_TOP_BACK_RIGHT", "CHANNEL_OUT_TOP_SIDE_LEFT", "CHANNEL_OUT_TOP_SIDE_RIGHT",
    "CHANNEL_OUT_BOTTOM_FRONT_LEFT", "CHANNEL_OUT_BOTTOM_FRONT_CENTER", "CHANNEL_OUT_BOTTOM_FRONT_RIGHT", "CHANNEL_OUT_LOW_FREQUENCY_2",
    "CHANNEL_OUT_FRONT_WIDE_LEFT", "CHANNEL_OUT_FRONT_WIDE_RIGHT", "ENCODING_E_AC3_JOC", "ENCODING_AC4",
    "ENCODING_DOLBY_TRUEHD", "ENCODING_DTS_HD", "ENCODING_DTS_UHD", "ENCODING_IEC61937",
    "setAudioFormat", "setBufferSizeInBytes", "setTransferMode", "setPerformanceMode",
    "setOffloadedPlayback", "PERFORMANCE_MODE_LOW_LATENCY", "PERFORMANCE_MODE_POWER_SAVING", "PERFORMANCE_MODE_NONE",
    "TRANSFER_STREAM", "TRANSFER_STATIC", "AudioProfile", "getAudioProfiles",
    "getDirectPlaybackSupport", "isDirectPlaybackSupported", "USAGE_GAME", "setAudioAttributes"
)

/** Spatial audio words beside the previous audit set. (v0.1.422 spatial audit). */
internal val SCALA_SPATIAL_WORDS = SCALA_CODEC_WORDS + setOf(
    "Spatializer", "getSpatializer", "OnSpatializerStateChangedListener", "OnHeadTrackerAvailableListener",
    "canBeSpatialized", "getImmersiveAudioLevel", "immersiveAudioLevel", "getSpatializedChannelMasks",
    "isHeadTrackerAvailable", "addOnSpatializerStateChangedListener", "removeOnSpatializerStateChangedListener", "addOnHeadTrackerAvailableListener",
    "removeOnHeadTrackerAvailableListener", "onSpatializerAvailableChanged", "onSpatializerEnabledChanged", "onHeadTrackerAvailableChanged",
    "SPATIALIZER_IMMERSIVE_LEVEL_NONE", "SPATIALIZER_IMMERSIVE_LEVEL_MULTICHANNEL", "SPATIALIZER_IMMERSIVE_LEVEL_OTHER", "setSpatializationBehavior",
    "getSpatializationBehavior", "spatializationBehavior", "SPATIALIZATION_BEHAVIOR_AUTO", "SPATIALIZATION_BEHAVIOR_NEVER",
    "setIsContentSpatialized", "isContentSpatialized", "setUsage", "setContentType",
    "setAllowedCapturePolicy", "getAllowedCapturePolicy", "CHANNEL_OUT_MONO", "CHANNEL_OUT_STEREO",
    "CHANNEL_OUT_QUAD", "CHANNEL_OUT_5POINT1", "CHANNEL_OUT_7POINT1_SURROUND", "CHANNEL_OUT_5POINT1POINT2",
    "CHANNEL_OUT_5POINT1POINT4", "CHANNEL_OUT_7POINT1POINT2", "CHANNEL_OUT_7POINT1POINT4", "CHANNEL_OUT_9POINT1POINT4",
    "CHANNEL_OUT_9POINT1POINT6", "CHANNEL_OUT_FRONT_LEFT", "CHANNEL_OUT_FRONT_RIGHT", "CHANNEL_OUT_FRONT_CENTER",
    "CHANNEL_OUT_LOW_FREQUENCY", "CHANNEL_OUT_BACK_LEFT", "CHANNEL_OUT_BACK_RIGHT", "CHANNEL_OUT_BACK_CENTER",
    "CHANNEL_OUT_SIDE_LEFT", "CHANNEL_OUT_SIDE_RIGHT", "CHANNEL_OUT_FRONT_LEFT_OF_CENTER", "CHANNEL_OUT_FRONT_RIGHT_OF_CENTER",
    "CHANNEL_OUT_TOP_FRONT_LEFT", "CHANNEL_OUT_TOP_FRONT_CENTER", "CHANNEL_OUT_TOP_FRONT_RIGHT", "CHANNEL_OUT_TOP_BACK_LEFT",
    "CHANNEL_OUT_TOP_BACK_CENTER", "CHANNEL_OUT_TOP_BACK_RIGHT", "CHANNEL_OUT_TOP_SIDE_LEFT", "CHANNEL_OUT_TOP_SIDE_RIGHT",
    "CHANNEL_OUT_BOTTOM_FRONT_LEFT", "CHANNEL_OUT_BOTTOM_FRONT_CENTER", "CHANNEL_OUT_BOTTOM_FRONT_RIGHT", "CHANNEL_OUT_LOW_FREQUENCY_2",
    "CHANNEL_OUT_FRONT_WIDE_LEFT", "CHANNEL_OUT_FRONT_WIDE_RIGHT", "ENCODING_E_AC3_JOC", "ENCODING_AC4",
    "ENCODING_DOLBY_TRUEHD", "ENCODING_DTS_HD", "ENCODING_DTS_UHD", "ENCODING_IEC61937",
    "setAudioFormat", "setBufferSizeInBytes", "setTransferMode", "setPerformanceMode",
    "setOffloadedPlayback", "PERFORMANCE_MODE_LOW_LATENCY", "PERFORMANCE_MODE_POWER_SAVING", "PERFORMANCE_MODE_NONE",
    "TRANSFER_STREAM", "TRANSFER_STATIC", "AudioProfile", "getAudioProfiles",
    "getDirectPlaybackSupport", "isDirectPlaybackSupported", "USAGE_GAME", "setAudioAttributes"
)

/** Spatial audio words beside the previous audit set. (v0.1.422 spatial audit). */
internal val GROOVY_SPATIAL_WORDS = GROOVY_CODEC_WORDS + setOf(
    "Spatializer", "getSpatializer", "OnSpatializerStateChangedListener", "OnHeadTrackerAvailableListener",
    "canBeSpatialized", "getImmersiveAudioLevel", "immersiveAudioLevel", "getSpatializedChannelMasks",
    "isHeadTrackerAvailable", "addOnSpatializerStateChangedListener", "removeOnSpatializerStateChangedListener", "addOnHeadTrackerAvailableListener",
    "removeOnHeadTrackerAvailableListener", "onSpatializerAvailableChanged", "onSpatializerEnabledChanged", "onHeadTrackerAvailableChanged",
    "SPATIALIZER_IMMERSIVE_LEVEL_NONE", "SPATIALIZER_IMMERSIVE_LEVEL_MULTICHANNEL", "SPATIALIZER_IMMERSIVE_LEVEL_OTHER", "setSpatializationBehavior",
    "getSpatializationBehavior", "spatializationBehavior", "SPATIALIZATION_BEHAVIOR_AUTO", "SPATIALIZATION_BEHAVIOR_NEVER",
    "setIsContentSpatialized", "isContentSpatialized", "setUsage", "setContentType",
    "setAllowedCapturePolicy", "getAllowedCapturePolicy", "CHANNEL_OUT_MONO", "CHANNEL_OUT_STEREO",
    "CHANNEL_OUT_QUAD", "CHANNEL_OUT_5POINT1", "CHANNEL_OUT_7POINT1_SURROUND", "CHANNEL_OUT_5POINT1POINT2",
    "CHANNEL_OUT_5POINT1POINT4", "CHANNEL_OUT_7POINT1POINT2", "CHANNEL_OUT_7POINT1POINT4", "CHANNEL_OUT_9POINT1POINT4",
    "CHANNEL_OUT_9POINT1POINT6", "CHANNEL_OUT_FRONT_LEFT", "CHANNEL_OUT_FRONT_RIGHT", "CHANNEL_OUT_FRONT_CENTER",
    "CHANNEL_OUT_LOW_FREQUENCY", "CHANNEL_OUT_BACK_LEFT", "CHANNEL_OUT_BACK_RIGHT", "CHANNEL_OUT_BACK_CENTER",
    "CHANNEL_OUT_SIDE_LEFT", "CHANNEL_OUT_SIDE_RIGHT", "CHANNEL_OUT_FRONT_LEFT_OF_CENTER", "CHANNEL_OUT_FRONT_RIGHT_OF_CENTER",
    "CHANNEL_OUT_TOP_FRONT_LEFT", "CHANNEL_OUT_TOP_FRONT_CENTER", "CHANNEL_OUT_TOP_FRONT_RIGHT", "CHANNEL_OUT_TOP_BACK_LEFT",
    "CHANNEL_OUT_TOP_BACK_CENTER", "CHANNEL_OUT_TOP_BACK_RIGHT", "CHANNEL_OUT_TOP_SIDE_LEFT", "CHANNEL_OUT_TOP_SIDE_RIGHT",
    "CHANNEL_OUT_BOTTOM_FRONT_LEFT", "CHANNEL_OUT_BOTTOM_FRONT_CENTER", "CHANNEL_OUT_BOTTOM_FRONT_RIGHT", "CHANNEL_OUT_LOW_FREQUENCY_2",
    "CHANNEL_OUT_FRONT_WIDE_LEFT", "CHANNEL_OUT_FRONT_WIDE_RIGHT", "ENCODING_E_AC3_JOC", "ENCODING_AC4",
    "ENCODING_DOLBY_TRUEHD", "ENCODING_DTS_HD", "ENCODING_DTS_UHD", "ENCODING_IEC61937",
    "setAudioFormat", "setBufferSizeInBytes", "setTransferMode", "setPerformanceMode",
    "setOffloadedPlayback", "PERFORMANCE_MODE_LOW_LATENCY", "PERFORMANCE_MODE_POWER_SAVING", "PERFORMANCE_MODE_NONE",
    "TRANSFER_STREAM", "TRANSFER_STATIC", "AudioProfile", "getAudioProfiles",
    "getDirectPlaybackSupport", "isDirectPlaybackSupported", "USAGE_GAME", "setAudioAttributes"
)
