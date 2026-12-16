package com.tuxunmanager.android

/**
 * v0.1.331 permission audit word additions, kept in their own
 * file: SyntaxCollectionWords2.kt has grown so many word
 * groups that its class initializer hit the JVM method size
 * limit (Method too large, probe compile), so new word groups
 * land here and the tables in SyntaxHighlight.kt union them
 * in. Same colors, same lookup — only the storage moved.
 */

/** Permission words beside the previous audit set. (v0.1.331 perm audit). */
internal val KOTLIN_PERM_WORDS = KOTLIN_WORK_WORDS + setOf(
    "PackageManager", "Manifest", "PermissionChecker", "AppOpsManager",
    "AppOpsManagerCompat", "PermissionManager", "PermissionInfo", "PermissionGroupInfo",
    "Permission", "Permissions", "PermissionCollection", "BasicPermission",
    "AllPermission", "FilePermission", "SocketPermission", "NetPermission",
    "ReflectPermission", "RuntimePermission", "SecurityPermission", "PropertyPermission",
    "SerializablePermission", "SQLPermission", "AudioPermission", "AuthPermission",
    "DelegationPermission", "AWTPermission", "AccessController", "ProtectionDomain",
    "PermissionEvaluator", "GrantedAuthority", "SimpleGrantedAuthority", "WildcardPermission",
    "PermissionToken", "PermissionListener", "MultiplePermissionsListener", "PermissionDeniedResponse",
    "PermissionGrantedResponse", "PermissionRequest", "MultiplePermissionsReport", "EasyPermissions",
    "PermissionCallbacks", "RationaleCallbacks", "AppSettingsDialog", "NeedsPermission",
    "OnShowRationale", "OnPermissionDenied", "OnNeverAskAgain", "RuntimePermissions",
    "Dexter", "PermissionState", "MultiplePermissionsState", "PermissionStatus",
    "ExperimentalPermissionsApi", "OnRequestPermissionsResultCallback", "ActivityCompat", "PermissionCompat",
    "PermissionGroup", "PermissionGroups", "OpEntry", "PackageOps",
    "PermissionCallback", "PermissionResult", "PermissionDeniedException", "PermissionException",
    "PermissionRationale", "PermissionHandler", "PermissionControllerManager", "RoleManager",
    "PermissionAttribution", "AttributionSource"
)

/** Permission words beside the previous audit set. (v0.1.331 perm audit). */
internal val JAVA_PERM_WORDS = JAVA_WORK_WORDS + setOf(
    "PackageManager", "Manifest", "PermissionChecker", "AppOpsManager",
    "AppOpsManagerCompat", "PermissionManager", "PermissionInfo", "PermissionGroupInfo",
    "Permission", "Permissions", "PermissionCollection", "BasicPermission",
    "AllPermission", "FilePermission", "SocketPermission", "NetPermission",
    "ReflectPermission", "RuntimePermission", "SecurityPermission", "PropertyPermission",
    "SerializablePermission", "SQLPermission", "AudioPermission", "AuthPermission",
    "DelegationPermission", "AWTPermission", "AccessController", "ProtectionDomain",
    "PermissionEvaluator", "GrantedAuthority", "SimpleGrantedAuthority", "WildcardPermission",
    "PermissionToken", "PermissionListener", "MultiplePermissionsListener", "PermissionDeniedResponse",
    "PermissionGrantedResponse", "PermissionRequest", "MultiplePermissionsReport", "EasyPermissions",
    "PermissionCallbacks", "RationaleCallbacks", "AppSettingsDialog", "NeedsPermission",
    "OnShowRationale", "OnPermissionDenied", "OnNeverAskAgain", "RuntimePermissions",
    "Dexter", "PermissionState", "MultiplePermissionsState", "PermissionStatus",
    "ExperimentalPermissionsApi", "OnRequestPermissionsResultCallback", "ActivityCompat", "PermissionCompat",
    "PermissionGroup", "PermissionGroups", "OpEntry", "PackageOps",
    "PermissionCallback", "PermissionResult", "PermissionDeniedException", "PermissionException",
    "PermissionRationale", "PermissionHandler", "PermissionControllerManager", "RoleManager",
    "PermissionAttribution", "AttributionSource"
)

/** Permission words beside the previous audit set. (v0.1.331 perm audit). */
internal val JAVASCRIPT_PERM_WORDS = JAVASCRIPT_WORK_WORDS + setOf(
    "PermissionStatus", "PermissionDescriptor", "Permissions", "PermissionName",
    "PermissionState", "PermissionsAndroid", "Permission", "PermissionRationale",
    "PermissionResponse", "PermissionHookOptions", "PermissionExpiration", "PermissionMap",
    "PermissionInfo", "PermissionManager", "PermissionPolicy", "PermissionsPolicy",
    "PermissionQuery", "PermissionRequest", "PermissionResult", "PermissionOptions",
    "PermissionPlugin", "PermissionHandler", "PermissionService", "PermissionModule",
    "PermissionConfig", "PermissionType", "PermissionKind", "PermissionGroup",
    "PermissionException", "PermissionDeniedException", "GeolocationPermission", "CameraPermission",
    "MicrophonePermission", "LocationPermission", "MediaPermission", "ClipboardPermission",
    "StoragePermission", "BluetoothPermission", "ContactsPermission", "CalendarPermission",
    "PhotoPermission", "AudioPermission", "VideoPermission", "SensorPermission",
    "MotionPermission", "OrientationPermission", "DeviceMotionPermission", "DeviceOrientationPermission",
    "PushPermission", "BackgroundSyncPermission", "PersistentStoragePermission", "MidiPermission",
    "UsbPermission", "SerialPermission", "HidPermission", "NfcPermission",
    "WakeLockPermission", "IdleDetectionPermission", "WindowManagementPermission", "LocalFontsPermission",
    "StorageAccessPermission", "TopLevelStorageAccessPermission"
)

/** Permission words beside the previous audit set. (v0.1.331 perm audit). */
internal val SWIFT_PERM_WORDS = SWIFT_WORK_WORDS + setOf(
    "CLAuthorizationStatus", "CLLocationManagerDelegate", "AVMediaType", "AVAuthorizationStatus",
    "UNAuthorizationStatus", "PHPhotoLibrary", "PHAuthorizationStatus", "PHAccessLevel",
    "CMMotionActivityManager", "CMAuthorizationStatus", "CBManager", "CBManagerAuthorization",
    "ATTrackingManager", "MPMediaLibrary", "MPMediaLibraryAuthorizationStatus", "SFSpeechRecognizerAuthorizationStatus",
    "INPreferences", "INSiriAuthorizationStatus", "Permission", "PermissionStatus",
    "PermissionKind", "PermissionState", "PermissionManager", "PermissionHandler",
    "PermissionService", "PermissionType", "PermissionGroup", "PermissionException",
    "LocationPermission", "CameraPermission", "MicrophonePermission", "PhotoPermission",
    "NotificationPermission", "ContactsPermission", "CalendarPermission", "HealthPermission",
    "BluetoothPermission", "MotionPermission", "TrackingPermission", "SpeechPermission",
    "MediaPermission"
)

/** Permission words beside the previous audit set. (v0.1.331 perm audit). */
internal val DART_PERM_WORDS = DART_WORK_WORDS + setOf(
    "Permission", "PermissionStatus", "PermissionWithService", "ServiceStatus",
    "PermissionGroup", "PermissionHandler", "PermissionHandlerPlatformInterface", "MethodChannelPermissionHandler",
    "PermissionState", "PermissionType", "PermissionException", "PermissionDeniedException",
    "PermissionPermanentlyDeniedException", "PermissionRestrictedException", "PermissionLimitedException", "LocationPermission",
    "NotificationPermission", "CameraPermission", "MicrophonePermission", "StoragePermission",
    "PhotosPermission", "ContactsPermission", "CalendarPermission", "BluetoothPermission",
    "SensorPermission", "PermissionManager", "PermissionService", "PermissionConfig",
    "PermissionInfo", "PermissionResult", "PermissionActions", "PermissionStatusGetters",
    "PermissionWithServiceGetters", "GeolocatorPlatform", "LocationAccuracyStatus", "PermissionPlugin",
    "AppSettings", "PermissionSettings", "PermissionCallback"
)

/** Permission words beside the previous audit set. (v0.1.331 perm audit). */
internal val SCALA_PERM_WORDS = SCALA_WORK_WORDS + setOf(
    "PackageManager", "Manifest", "PermissionChecker", "AppOpsManager",
    "AppOpsManagerCompat", "PermissionManager", "PermissionInfo", "PermissionGroupInfo",
    "Permission", "Permissions", "PermissionCollection", "BasicPermission",
    "AllPermission", "FilePermission", "SocketPermission", "NetPermission",
    "ReflectPermission", "RuntimePermission", "SecurityPermission", "PropertyPermission",
    "SerializablePermission", "SQLPermission", "AudioPermission", "AuthPermission",
    "DelegationPermission", "AWTPermission", "AccessController", "ProtectionDomain",
    "PermissionEvaluator", "GrantedAuthority", "SimpleGrantedAuthority", "WildcardPermission",
    "PermissionToken", "PermissionListener", "MultiplePermissionsListener", "PermissionDeniedResponse",
    "PermissionGrantedResponse", "PermissionRequest", "MultiplePermissionsReport", "EasyPermissions",
    "PermissionCallbacks", "RationaleCallbacks", "AppSettingsDialog", "NeedsPermission",
    "OnShowRationale", "OnPermissionDenied", "OnNeverAskAgain", "RuntimePermissions",
    "Dexter", "PermissionState", "MultiplePermissionsState", "PermissionStatus",
    "ExperimentalPermissionsApi", "OnRequestPermissionsResultCallback", "ActivityCompat", "PermissionCompat",
    "PermissionGroup", "PermissionGroups", "OpEntry", "PackageOps",
    "PermissionCallback", "PermissionResult", "PermissionDeniedException", "PermissionException",
    "PermissionRationale", "PermissionHandler", "PermissionControllerManager", "RoleManager",
    "PermissionAttribution", "AttributionSource"
)

/** Permission words beside the previous audit set. (v0.1.331 perm audit). */
internal val CSHARP_PERM_WORDS = CSHARP_WORK_WORDS + setOf(
    "Permissions", "PermissionStatus", "BasePermission", "BasePlatformPermission",
    "Permission", "PermissionInfo", "PermissionManager", "IPermissionManager",
    "PermissionDefinition", "PermissionDefinitionProvider", "PermissionGrant", "AppCapability",
    "AppCapabilityAccessStatus", "DeviceAccessInformation", "DeviceAccessStatus", "GeolocationAccessStatus",
    "PermissionChecker", "AppOpsManager", "ActivityCompat", "ContextCompat",
    "CLLocationManager", "AVCaptureDevice", "UNUserNotificationCenter", "PHPhotoLibrary",
    "PermissionState", "PermissionType", "PermissionException", "PermissionDeniedException",
    "PermissionHandler", "PermissionService", "PermissionRequirement", "PermissionEvaluator",
    "GrantedAuthority", "WildcardPermission", "LocationPermission", "CameraPermission",
    "MicrophonePermission", "NotificationPermission", "StoragePermission", "ContactsPermission",
    "CalendarPermission", "BluetoothPermission", "PermissionGroup", "PermissionResult",
    "PermissionRequest", "PermissionCallback", "PermissionRationale", "PermissionsAndroid"
)

/** Permission words beside the previous audit set. (v0.1.331 perm audit). */
internal val GROOVY_PERM_WORDS = GROOVY_WORK_WORDS + setOf(
    "PackageManager", "Manifest", "PermissionChecker", "AppOpsManager",
    "AppOpsManagerCompat", "PermissionManager", "PermissionInfo", "PermissionGroupInfo",
    "Permission", "Permissions", "PermissionCollection", "BasicPermission",
    "AllPermission", "FilePermission", "SocketPermission", "NetPermission",
    "ReflectPermission", "RuntimePermission", "SecurityPermission", "PropertyPermission",
    "SerializablePermission", "SQLPermission", "AudioPermission", "AuthPermission",
    "DelegationPermission", "AWTPermission", "AccessController", "ProtectionDomain",
    "PermissionEvaluator", "GrantedAuthority", "SimpleGrantedAuthority", "WildcardPermission",
    "PermissionToken", "PermissionListener", "MultiplePermissionsListener", "PermissionDeniedResponse",
    "PermissionGrantedResponse", "PermissionRequest", "MultiplePermissionsReport", "EasyPermissions",
    "PermissionCallbacks", "RationaleCallbacks", "AppSettingsDialog", "NeedsPermission",
    "OnShowRationale", "OnPermissionDenied", "OnNeverAskAgain", "RuntimePermissions",
    "Dexter", "PermissionState", "MultiplePermissionsState", "PermissionStatus",
    "ExperimentalPermissionsApi", "OnRequestPermissionsResultCallback", "ActivityCompat", "PermissionCompat",
    "PermissionGroup", "PermissionGroups", "OpEntry", "PackageOps",
    "PermissionCallback", "PermissionResult", "PermissionDeniedException", "PermissionException",
    "PermissionRationale", "PermissionHandler", "PermissionControllerManager", "RoleManager",
    "PermissionAttribution", "AttributionSource"
)

/** Permission words beside the previous audit set. (v0.1.331 perm audit). */
internal val OBJECTIVE_C_PERM_WORDS = OBJECTIVE_C_WORK_WORDS + setOf(
    "CLAuthorizationStatus", "CLLocationManagerDelegate", "AVMediaType", "AVAuthorizationStatus",
    "UNAuthorizationOptions", "UNAuthorizationStatus", "PHPhotoLibrary", "PHAuthorizationStatus",
    "PHAccessLevel", "CNAuthorizationStatus", "EKAuthorizationStatus", "EKEntityType",
    "HKAuthorizationStatus", "CMMotionActivityManager", "CMAuthorizationStatus", "CBManager",
    "CBManagerAuthorization", "ATTrackingManager", "MPMediaLibrary", "MPMediaLibraryAuthorizationStatus",
    "SFSpeechRecognizerAuthorizationStatus", "INPreferences", "INSiriAuthorizationStatus", "Permission",
    "PermissionStatus", "PermissionManager", "LocationPermission", "CameraPermission",
    "NotificationPermission"
)

/** Deep-link words beside the previous audit set. (v0.1.332 link audit). */
internal val KOTLIN_LINK_WORDS = KOTLIN_PERM_WORDS + setOf(
    "NavDirections", "NavArgs", "NavHostFragment", "DeepLink",
    "DeepLinks", "DeepLinkEntry", "DeepLinkHandler", "DeepLinkMethodResult",
    "DeepLinkParamType", "DeepLinkDelegate", "DeepLinkActivity", "DeepLinkUri",
    "DeepLinkConfig", "DeepLinkHandlerResult", "DeepLinkResult", "DeepLinkManager",
    "DeepLinkRequest", "DeepLinkCallback", "DeepLinkListener", "DeepLinkParser",
    "DeepLinkRouter", "DeepLinkRegistry", "DeepLinker", "AppLink",
    "AppLinks", "AppLinkResolver", "AppLinkNavigation", "AppLinksManager",
    "UniversalLink", "UniversalLinks", "FirebaseDynamicLinks", "DynamicLink",
    "DynamicLinkParameters", "DynamicLinkComponents", "ShortDynamicLink", "PendingDynamicLinkData",
    "Branch", "BranchUniversalObject", "BranchLinkProperties", "BranchEvent",
    "AppsFlyerLib", "UriMatcher"
)

/** Deep-link words beside the previous audit set. (v0.1.332 link audit). */
internal val JAVA_LINK_WORDS = JAVA_PERM_WORDS + setOf(
    "NavHostController", "NavOptionsBuilder", "NavDirections", "NavArgs",
    "NavGraphBuilder", "DeepLink", "DeepLinks", "DeepLinkEntry",
    "DeepLinkHandler", "DeepLinkMethodResult", "DeepLinkParamType", "DeepLinkDelegate",
    "DeepLinkActivity", "DeepLinkUri", "DeepLinkConfig", "DeepLinkHandlerResult",
    "DeepLinkResult", "DeepLinkManager", "DeepLinkRequest", "DeepLinkCallback",
    "DeepLinkListener", "DeepLinkParser", "DeepLinkRouter", "DeepLinkRegistry",
    "DeepLinker", "AppLink", "AppLinks", "AppLinkResolver",
    "AppLinkNavigation", "AppLinksManager", "UniversalLink", "UniversalLinks",
    "FirebaseDynamicLinks", "DynamicLink", "DynamicLinkParameters", "DynamicLinkComponents",
    "ShortDynamicLink", "PendingDynamicLinkData", "Branch", "BranchUniversalObject",
    "BranchLinkProperties", "BranchEvent", "AppsFlyerLib", "UriMatcher"
)

/** Deep-link words beside the previous audit set. (v0.1.332 link audit). */
internal val SWIFT_LINK_WORDS = SWIFT_PERM_WORDS + setOf(
    "NSUserActivity", "UIApplication", "UIApplicationDelegate", "UIScene",
    "UISceneSession", "UISceneConnectionOptions", "UIOpenURLContext", "UIWindowScene",
    "UIWindowSceneDelegate", "UISceneDelegate", "CSSearchableItem", "CSSearchableItemAttributeSet",
    "INInteraction", "INIntent", "UniversalLink", "UniversalLinks",
    "DeepLink", "DeepLinks", "DeepLinkHandler", "DeepLinkManager",
    "DeepLinkRouter", "DeepLinkParser", "DeepLinkConfig", "DeepLinkEntry",
    "DeepLinkResult", "DeepLinkCallback", "DeepLinkListener", "DeepLinkDelegate",
    "DeepLinkRequest", "AppLink", "AppLinks", "DynamicLinks",
    "DynamicLink", "DynamicLinkComponents", "DynamicLinkParameters", "DynamicLinkOptions",
    "DynamicLinkSocialMetaTagParameters", "DynamicLinkIOSParameters", "DynamicLinkAndroidParameters", "DynamicLinkNavigationInfoParameters",
    "DynamicLinkGoogleAnalyticsParameters", "DynamicLinkITunesConnectAnalyticsParameters", "ShortDynamicLink", "PendingDynamicLinkData",
    "Branch", "BranchUniversalObject", "BranchLinkProperties", "BranchEvent",
    "BranchSession", "AppsFlyerLib", "DeepLinkStatus"
)

/** Deep-link words beside the previous audit set. (v0.1.332 link audit). */
internal val DART_LINK_WORDS = DART_PERM_WORDS + setOf(
    "AppLinks", "AppLink", "DeepLink", "DeepLinks",
    "DeepLinkHandler", "DeepLinkManager", "DeepLinkRouter", "DeepLinkParser",
    "DeepLinkConfig", "DeepLinkEntry", "DeepLinkResult", "DeepLinkCallback",
    "DeepLinkListener", "DeepLinkDelegate", "DeepLinkRequest", "UniversalLink",
    "UniversalLinks", "FirebaseDynamicLinks", "PendingDynamicLinkData", "DynamicLinkParameters",
    "ShortDynamicLink", "DynamicLink", "Branch", "BranchUniversalObject",
    "BranchLinkProperties", "AppsFlyer", "AppsFlyerOptions", "OneLink",
    "RouteInformation", "RouteInformationParser", "RouterDelegate", "AppLinksPlatform",
    "MethodChannelAppLinks", "UniLinks", "Link"
)

/** Deep-link words beside the previous audit set. (v0.1.332 link audit). */
internal val SCALA_LINK_WORDS = SCALA_PERM_WORDS + setOf(
    "NavHostController", "NavOptionsBuilder", "NavDirections", "NavArgs",
    "NavGraphBuilder", "DeepLink", "DeepLinks", "DeepLinkEntry",
    "DeepLinkHandler", "DeepLinkMethodResult", "DeepLinkParamType", "DeepLinkDelegate",
    "DeepLinkActivity", "DeepLinkUri", "DeepLinkConfig", "DeepLinkHandlerResult",
    "DeepLinkResult", "DeepLinkManager", "DeepLinkRequest", "DeepLinkCallback",
    "DeepLinkListener", "DeepLinkParser", "DeepLinkRouter", "DeepLinkRegistry",
    "DeepLinker", "AppLink", "AppLinks", "AppLinkResolver",
    "AppLinkNavigation", "AppLinksManager", "UniversalLink", "UniversalLinks",
    "FirebaseDynamicLinks", "DynamicLink", "DynamicLinkParameters", "DynamicLinkComponents",
    "ShortDynamicLink", "PendingDynamicLinkData", "Branch", "BranchUniversalObject",
    "BranchLinkProperties", "BranchEvent", "AppsFlyerLib", "UriMatcher"
)

/** Deep-link words beside the previous audit set. (v0.1.332 link audit). */
internal val CSHARP_LINK_WORDS = CSHARP_PERM_WORDS + setOf(
    "AppLinkEntry", "AppLinks", "IAppLinks", "AppLink",
    "DeepLink", "DeepLinks", "DeepLinkHandler", "DeepLinkManager",
    "DeepLinkRouter", "DeepLinkParser", "DeepLinkConfig", "DeepLinkEntry",
    "DeepLinkResult", "DeepLinkCallback", "DeepLinkListener", "DeepLinkDelegate",
    "DeepLinkRequest", "UniversalLink", "UniversalLinks", "FirebaseDynamicLinks",
    "DynamicLink", "DynamicLinkParameters", "ShortDynamicLink", "PendingDynamicLinkData",
    "Branch", "BranchUniversalObject", "BranchLinkProperties", "AppsFlyerLib",
    "NavDeepLink", "NavDeepLinkBuilder", "NavDeepLinkRequest", "NSUserActivity",
    "UIOpenURLContext", "UISceneConnectionOptions", "ProtocolActivatedEventArgs", "IProtocolActivatedEventArgs",
    "LaunchActivatedEventArgs", "Link", "Hyperlink"
)

/** Deep-link words beside the previous audit set. (v0.1.332 link audit). */
internal val GROOVY_LINK_WORDS = GROOVY_PERM_WORDS + setOf(
    "NavHostController", "NavOptionsBuilder", "NavDirections", "NavArgs",
    "NavGraphBuilder", "DeepLink", "DeepLinks", "DeepLinkEntry",
    "DeepLinkHandler", "DeepLinkMethodResult", "DeepLinkParamType", "DeepLinkDelegate",
    "DeepLinkActivity", "DeepLinkUri", "DeepLinkConfig", "DeepLinkHandlerResult",
    "DeepLinkResult", "DeepLinkManager", "DeepLinkRequest", "DeepLinkCallback",
    "DeepLinkListener", "DeepLinkParser", "DeepLinkRouter", "DeepLinkRegistry",
    "DeepLinker", "AppLink", "AppLinks", "AppLinkResolver",
    "AppLinkNavigation", "AppLinksManager", "UniversalLink", "UniversalLinks",
    "FirebaseDynamicLinks", "DynamicLink", "DynamicLinkParameters", "DynamicLinkComponents",
    "ShortDynamicLink", "PendingDynamicLinkData", "Branch", "BranchUniversalObject",
    "BranchLinkProperties", "BranchEvent", "AppsFlyerLib", "UriMatcher"
)

/** Deep-link words beside the previous audit set. (v0.1.332 link audit). */
internal val OBJECTIVE_C_LINK_WORDS = OBJECTIVE_C_PERM_WORDS + setOf(
    "NSUserActivity", "UIApplicationDelegate", "UIScene", "UISceneSession",
    "UISceneConnectionOptions", "UIOpenURLContext", "UIWindowScene", "CSSearchableItem",
    "CSSearchableItemAttributeSet", "INInteraction", "INIntent", "UniversalLink",
    "UniversalLinks", "DeepLink", "DeepLinks", "DeepLinkHandler",
    "DeepLinkManager", "DeepLinkRouter", "DeepLinkParser", "DeepLinkConfig",
    "DeepLinkEntry", "DeepLinkResult", "DeepLinkCallback", "DeepLinkListener",
    "DeepLinkDelegate", "DeepLinkRequest", "AppLink", "AppLinks",
    "FIRDynamicLinks", "FIRDynamicLink", "FIRDynamicLinkComponents", "FIRDynamicLinkParameters",
    "FIRDynamicLinkOptions", "FIRShortDynamicLink", "FIRPendingDynamicLinkData", "DynamicLinks",
    "DynamicLink", "ShortDynamicLink", "PendingDynamicLinkData", "Branch",
    "BranchUniversalObject", "BranchLinkProperties", "BranchEvent", "AppsFlyerLib",
    "DeepLinkStatus"
)

/** In-app update words beside the previous audit set. (v0.1.333 update audit). */
internal val KOTLIN_UPDATE_WORDS = KOTLIN_LINK_WORDS + setOf(
    "AppUpdateManager", "AppUpdateManagerFactory", "AppUpdateInfo", "AppUpdateOptions",
    "AppUpdateType", "UpdateAvailability", "InstallState", "InstallStateUpdatedListener",
    "InstallStatus", "InstallErrorCode", "FakeAppUpdateManager", "ReviewManager",
    "ReviewManagerFactory", "ReviewInfo", "FakeReviewManager", "PackageInstaller",
    "SessionInfo", "SessionParams", "VersionedPackage", "PackageInfo",
    "ApplicationInfo", "InstallSourceInfo", "SplitInstallManager", "SplitInstallManagerFactory",
    "SplitInstallSessionState", "SplitInstallStateUpdatedListener", "SplitInstallRequest", "SplitInstallException",
    "SplitInstallErrorCode", "SplitInstallSessionStatus", "FakeSplitInstallManager", "SplitCompat",
    "AssetPackManager", "AssetPackManagerFactory", "AssetPackState", "AssetPackLocation",
    "AssetPackStates", "AssetPackStateUpdateListener", "AssetPackErrorCode", "AssetPackStatus",
    "FakeAssetPackManager", "AppUpdateClient", "CheckUpdateCallBack", "ApkUpgradeInfo",
    "UpgradeInfo", "JosAppsClient", "AppUpdater", "UpdateChecker",
    "AppUpdateChecker", "VersionChecker", "UpdateManager", "UpdateInfo",
    "UpdateListener", "UpdateCallback", "UpdateConfig", "UpdateDialog",
    "UpdateService", "UpdateNotification", "UpdateDownloadListener", "UpdateAppManager",
    "UpdateAppBean", "UpdateAppUtils", "ForceUpdateManager", "InAppUpdate"
)

/** In-app update words beside the previous audit set. (v0.1.333 update audit). */
internal val JAVA_UPDATE_WORDS = JAVA_LINK_WORDS + setOf(
    "AppUpdateManager", "AppUpdateManagerFactory", "AppUpdateInfo", "AppUpdateOptions",
    "AppUpdateType", "UpdateAvailability", "InstallState", "InstallStateUpdatedListener",
    "InstallStatus", "InstallErrorCode", "FakeAppUpdateManager", "ReviewManager",
    "ReviewManagerFactory", "ReviewInfo", "FakeReviewManager", "PackageInstaller",
    "SessionInfo", "SessionParams", "VersionedPackage", "PackageInfo",
    "ApplicationInfo", "InstallSourceInfo", "SplitInstallManager", "SplitInstallManagerFactory",
    "SplitInstallSessionState", "SplitInstallStateUpdatedListener", "SplitInstallRequest", "SplitInstallException",
    "SplitInstallErrorCode", "SplitInstallSessionStatus", "FakeSplitInstallManager", "SplitCompat",
    "AssetPackManager", "AssetPackManagerFactory", "AssetPackState", "AssetPackLocation",
    "AssetPackStates", "AssetPackStateUpdateListener", "AssetPackErrorCode", "AssetPackStatus",
    "FakeAssetPackManager", "AppUpdateClient", "CheckUpdateCallBack", "ApkUpgradeInfo",
    "UpgradeInfo", "JosAppsClient", "AppUpdater", "UpdateChecker",
    "AppUpdateChecker", "VersionChecker", "UpdateManager", "UpdateInfo",
    "UpdateListener", "UpdateCallback", "UpdateConfig", "UpdateDialog",
    "UpdateService", "UpdateNotification", "UpdateDownloadListener", "UpdateAppManager",
    "UpdateAppBean", "UpdateAppUtils", "ForceUpdateManager", "InAppUpdate"
)

/** In-app update words beside the previous audit set. (v0.1.333 update audit). */
internal val SWIFT_UPDATE_WORDS = SWIFT_LINK_WORDS + setOf(
    "SKStoreProductViewController", "SKStoreProductViewControllerDelegate", "SKStoreReviewController", "AppTransaction",
    "Storefront", "Siren", "SirenAlertType", "SirenDelegate",
    "SirenUpdateType", "SirenVersionCheckType", "SirenRules", "SirenPromptFrequency",
    "SirenPresentationManager", "Harpy", "HarpyDelegate", "HarpyAlertType",
    "AppVersion", "VersionUpdateManager", "UpdateManager", "UpdateChecker",
    "AppUpdateChecker", "UpdateInfo", "UpdateAlert", "ForceUpdateManager",
    "AppUpdater", "AppUpdateManager", "AppUpdateInfo", "InAppUpdate",
    "ReviewManager"
)

/** In-app update words beside the previous audit set. (v0.1.333 update audit). */
internal val DART_UPDATE_WORDS = DART_LINK_WORDS + setOf(
    "InAppUpdate", "AppUpdateInfo", "AppUpdateResult", "UpdateAvailability",
    "InstallStatus", "Upgrader", "UpgraderAlert", "UpgraderMessages",
    "UpgraderStoreController", "UpgraderVersionInfo", "Appcast", "AppcastItem",
    "VersionInfo", "UpgraderOS", "UpgraderState", "UpgraderDialogStyle",
    "UpgraderCupertinoStoreController", "UpgraderPlayStoreController", "UpgraderMacOSStoreController", "UpgraderWindowsStoreController",
    "UpgraderLinuxStoreController", "UpgraderFuchsiaStoreController", "NewVersionPlus", "VersionStatus",
    "ShorebirdCodePush", "ShorebirdUpdater", "UpdateStatus", "Patch",
    "UpdateTrack", "PatchInfo", "OtaUpdate", "OtaEvent",
    "OtaStatus", "AppUpdateManager", "InstallState", "ReviewManager",
    "UpdateManager", "UpdateChecker", "VersionChecker", "AppUpdater"
)

/** In-app update words beside the previous audit set. (v0.1.333 update audit). */
internal val SCALA_UPDATE_WORDS = SCALA_LINK_WORDS + setOf(
    "AppUpdateManager", "AppUpdateManagerFactory", "AppUpdateInfo", "AppUpdateOptions",
    "AppUpdateType", "UpdateAvailability", "InstallState", "InstallStateUpdatedListener",
    "InstallStatus", "InstallErrorCode", "FakeAppUpdateManager", "ReviewManager",
    "ReviewManagerFactory", "ReviewInfo", "FakeReviewManager", "PackageInstaller",
    "SessionInfo", "SessionParams", "VersionedPackage", "PackageInfo",
    "ApplicationInfo", "InstallSourceInfo", "SplitInstallManager", "SplitInstallManagerFactory",
    "SplitInstallSessionState", "SplitInstallStateUpdatedListener", "SplitInstallRequest", "SplitInstallException",
    "SplitInstallErrorCode", "SplitInstallSessionStatus", "FakeSplitInstallManager", "SplitCompat",
    "AssetPackManager", "AssetPackManagerFactory", "AssetPackState", "AssetPackLocation",
    "AssetPackStates", "AssetPackStateUpdateListener", "AssetPackErrorCode", "AssetPackStatus",
    "FakeAssetPackManager", "AppUpdateClient", "CheckUpdateCallBack", "ApkUpgradeInfo",
    "UpgradeInfo", "JosAppsClient", "AppUpdater", "UpdateChecker",
    "AppUpdateChecker", "VersionChecker", "UpdateManager", "UpdateInfo",
    "UpdateListener", "UpdateCallback", "UpdateConfig", "UpdateDialog",
    "UpdateService", "UpdateNotification", "UpdateDownloadListener", "UpdateAppManager",
    "UpdateAppBean", "UpdateAppUtils", "ForceUpdateManager", "InAppUpdate"
)

/** In-app update words beside the previous audit set. (v0.1.333 update audit). */
internal val CSHARP_UPDATE_WORDS = CSHARP_LINK_WORDS + setOf(
    "AppUpdater", "AutoUpdater", "UpdateInfoEventArgs", "DownloadUpdateDialog",
    "UpdateManager", "UpdateInfo", "ReleaseEntry", "VelopackApp",
    "VelopackAsset", "GithubSource", "SimpleWebSource", "SparkleUpdater",
    "AppCastItem", "AppCast", "NetSparkleUpdater", "StorePackageUpdate",
    "StorePackageUpdateResult", "StorePackageUpdateStatus", "VersionTracking", "AppInfo",
    "AppUpdateManager", "AppUpdateInfo", "InstallState", "ReviewManager",
    "SKStoreProductViewController", "SKStoreReviewController", "InAppUpdate", "UpdateChecker",
    "VersionChecker", "UpdateService", "UpdateDialog", "UpdateNotification",
    "UpdateConfig", "UpdateListener", "UpdateCallback", "ForceUpdateManager",
    "AppUpdateChecker", "PackageInstaller", "SessionInfo", "SessionParams"
)

/** In-app update words beside the previous audit set. (v0.1.333 update audit). */
internal val GROOVY_UPDATE_WORDS = GROOVY_LINK_WORDS + setOf(
    "AppUpdateManager", "AppUpdateManagerFactory", "AppUpdateInfo", "AppUpdateOptions",
    "AppUpdateType", "UpdateAvailability", "InstallState", "InstallStateUpdatedListener",
    "InstallStatus", "InstallErrorCode", "FakeAppUpdateManager", "ReviewManager",
    "ReviewManagerFactory", "ReviewInfo", "FakeReviewManager", "PackageInstaller",
    "SessionInfo", "SessionParams", "VersionedPackage", "PackageInfo",
    "ApplicationInfo", "InstallSourceInfo", "SplitInstallManager", "SplitInstallManagerFactory",
    "SplitInstallSessionState", "SplitInstallStateUpdatedListener", "SplitInstallRequest", "SplitInstallException",
    "SplitInstallErrorCode", "SplitInstallSessionStatus", "FakeSplitInstallManager", "SplitCompat",
    "AssetPackManager", "AssetPackManagerFactory", "AssetPackState", "AssetPackLocation",
    "AssetPackStates", "AssetPackStateUpdateListener", "AssetPackErrorCode", "AssetPackStatus",
    "FakeAssetPackManager", "AppUpdateClient", "CheckUpdateCallBack", "ApkUpgradeInfo",
    "UpgradeInfo", "JosAppsClient", "AppUpdater", "UpdateChecker",
    "AppUpdateChecker", "VersionChecker", "UpdateManager", "UpdateInfo",
    "UpdateListener", "UpdateCallback", "UpdateConfig", "UpdateDialog",
    "UpdateService", "UpdateNotification", "UpdateDownloadListener", "UpdateAppManager",
    "UpdateAppBean", "UpdateAppUtils", "ForceUpdateManager", "InAppUpdate"
)

/** In-app update words beside the previous audit set. (v0.1.333 update audit). */
internal val OBJECTIVE_C_UPDATE_WORDS = OBJECTIVE_C_LINK_WORDS + setOf(
    "SKStoreProductViewController", "SKStoreProductViewControllerDelegate", "SKStoreReviewController", "iVersion",
    "iRate", "Appirater", "Siren", "Harpy",
    "UpdateManager", "UpdateChecker", "AppUpdater", "VersionChecker",
    "ForceUpdateManager", "AppUpdateManager", "AppUpdateInfo", "InstallState",
    "ReviewManager", "InAppUpdate"
)
