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

/** Crash-reporting words beside the previous audit set. (v0.1.334 crash audit). */
internal val KOTLIN_CRASH_WORDS = KOTLIN_UPDATE_WORDS + setOf(
    "FirebaseCrashlytics", "FirebaseAnalytics", "FirebasePerformance", "Crashlytics",
    "Analytics", "Sentry", "SentryOptions", "SentryEvent",
    "SentryLevel", "SentryAndroid", "SentryAndroidOptions", "SentryFragmentLifecycleCallbacks",
    "SentryOkHttpInterceptor", "SentryTimberTree", "Breadcrumb", "Hub",
    "Bugsnag", "BugsnagClient", "OnErrorCallback", "OnBreadcrumbCallback",
    "AppCenter", "Crashes", "AppCenterLog", "ErrorReport",
    "ErrorAttachmentLog", "CrashesListener", "AbstractCrashesListener", "ACRA",
    "AcraCore", "AcraHttpSender", "AcraMailSender", "AcraToast",
    "ReportSender", "ReportSenderFactory", "CrashReportData", "CrashReport",
    "CrashHandler", "CrashReporter", "CrashListener", "CrashInfo",
    "UncaughtExceptionHandler", "Instabug", "InstabugLog", "Embrace",
    "Datadog", "DatadogConfig", "RumMonitor", "NewRelic",
    "Amplitude", "AmplitudeClient", "Mixpanel", "MixpanelAPI",
    "Segment", "AnalyticsClient", "GoogleAnalytics", "Tracker",
    "HitBuilders", "Flurry", "FlurryAgent", "Countly",
    "Matomo", "MobclickAgent", "UMConfigure", "UMCrash",
    "Bugly", "UserStrategy", "BuglyStrategy", "SensorsData",
    "SensorsDataAPI", "SAConfigOptions", "AppMetrica", "YandexMetrica",
    "Adjust", "AdjustConfig", "AdjustEvent", "AnalyticsEvent",
    "AnalyticsManager", "AnalyticsTracker", "EventTracker", "ScreenTracker",
    "Performance", "Trace", "HttpMetric", "CustomKeysAndValues",
    "LeakCanary", "AppWatcher", "Rollbar", "RaygunClient",
    "Airbrake", "Honeybadger", "LogRocket"
)

/** Crash-reporting words beside the previous audit set. (v0.1.334 crash audit). */
internal val JAVA_CRASH_WORDS = JAVA_UPDATE_WORDS + setOf(
    "FirebaseCrashlytics", "FirebaseAnalytics", "FirebasePerformance", "Crashlytics",
    "Analytics", "Sentry", "SentryOptions", "SentryEvent",
    "SentryLevel", "SentryAndroid", "SentryAndroidOptions", "SentryFragmentLifecycleCallbacks",
    "SentryOkHttpInterceptor", "SentryTimberTree", "Breadcrumb", "Hub",
    "Bugsnag", "BugsnagClient", "OnErrorCallback", "OnBreadcrumbCallback",
    "AppCenter", "Crashes", "AppCenterLog", "ErrorReport",
    "ErrorAttachmentLog", "CrashesListener", "AbstractCrashesListener", "ACRA",
    "AcraCore", "AcraHttpSender", "AcraMailSender", "AcraToast",
    "ReportSender", "ReportSenderFactory", "CrashReportData", "CrashReport",
    "CrashHandler", "CrashReporter", "CrashListener", "CrashInfo",
    "UncaughtExceptionHandler", "Instabug", "InstabugLog", "Embrace",
    "Datadog", "DatadogConfig", "RumMonitor", "NewRelic",
    "Amplitude", "AmplitudeClient", "Mixpanel", "MixpanelAPI",
    "Segment", "AnalyticsClient", "GoogleAnalytics", "Tracker",
    "HitBuilders", "Flurry", "FlurryAgent", "Countly",
    "Matomo", "MobclickAgent", "UMConfigure", "UMCrash",
    "Bugly", "UserStrategy", "BuglyStrategy", "SensorsData",
    "SensorsDataAPI", "SAConfigOptions", "AppMetrica", "YandexMetrica",
    "Adjust", "AdjustConfig", "AdjustEvent", "AnalyticsEvent",
    "AnalyticsManager", "AnalyticsTracker", "EventTracker", "ScreenTracker",
    "Performance", "Trace", "HttpMetric", "CustomKeysAndValues",
    "LeakCanary", "AppWatcher", "Rollbar", "RaygunClient",
    "Airbrake", "Honeybadger", "LogRocket"
)

/** Crash-reporting words beside the previous audit set. (v0.1.334 crash audit). */
internal val JAVASCRIPT_CRASH_WORDS = JAVASCRIPT_PERM_WORDS + setOf(
    "Sentry", "SentryClient", "BrowserClient", "NodeClient",
    "Hub", "Scope", "Breadcrumb", "SentryEvent",
    "EventHint", "CaptureContext", "BrowserTracing", "Replay",
    "ReplayIntegration", "FeedbackIntegration", "ProfilingIntegration", "HttpContext",
    "ExtraErrorData", "CaptureConsole", "Dedupe", "LinkedErrors",
    "RewriteFrames", "GlobalHandlers", "TryCatch", "Breadcrumbs",
    "InboundFilters", "FunctionToString", "OnUncaughtException", "OnUnhandledRejection",
    "ContextLines", "LocalVariables", "RequestData", "Bugsnag",
    "Amplitude", "Mixpanel", "Segment", "Analytics",
    "AnalyticsBrowser", "GoogleAnalytics", "ReactGA", "FirebaseAnalytics",
    "FirebaseCrashlytics", "Crashlytics", "AppCenter", "Crashes",
    "Datadog", "datadogRum", "NewRelic", "Rollbar",
    "Airbrake", "Honeybadger", "LogRocket", "FullStory",
    "Hotjar", "Clarity", "Plausible", "Matomo",
    "Countly", "Adjust", "Instabug", "Embrace"
)

/** Crash-reporting words beside the previous audit set. (v0.1.334 crash audit). */
internal val SWIFT_CRASH_WORDS = SWIFT_UPDATE_WORDS + setOf(
    "Crashlytics", "Analytics", "FirebaseCrashlytics", "FirebaseAnalytics",
    "FirebasePerformance", "Sentry", "SentrySDK", "SentryOptions",
    "SentryEvent", "Breadcrumb", "Hub", "Bugsnag",
    "BugsnagConfiguration", "BugsnagBreadcrumb", "BugsnagError", "BugsnagSession",
    "AppCenter", "Crashes", "ErrorReport", "Instabug",
    "Embrace", "Datadog", "RUMMonitor", "Amplitude",
    "Mixpanel", "MixpanelInstance", "Segment", "GAI",
    "GAITracker", "Flurry", "Countly", "Matomo",
    "Adjust", "ADJConfig", "ADJEvent", "AppMetrica",
    "AMAAppMetrica", "NewRelic", "NRLogger", "Performance",
    "Trace", "HTTPMetric", "MetricKit", "MXMetricManager",
    "MXMetricPayload", "MXDiagnosticPayload", "MXCrashDiagnostic", "MXHangDiagnostic",
    "MXCPUExceptionDiagnostic", "MXDiskWriteExceptionDiagnostic", "PLCrashReporter", "PLCrashReport",
    "KSCrash", "KSCrashInstallation", "CrashReporter", "CrashReport",
    "AnalyticsManager", "AnalyticsTracker", "EventTracker", "Rollbar",
    "Airbrake", "Honeybadger"
)

/** Crash-reporting words beside the previous audit set. (v0.1.334 crash audit). */
internal val DART_CRASH_WORDS = DART_UPDATE_WORDS + setOf(
    "FirebaseCrashlytics", "FirebaseAnalytics", "FirebasePerformance", "Crashlytics",
    "Analytics", "Sentry", "SentryOptions", "SentryEvent",
    "Breadcrumb", "Scope", "Hub", "SentryNavigatorObserver",
    "SentryHttpClient", "Bugsnag", "AppCenter", "Instabug",
    "Mixpanel", "Segment", "Adjust", "AdjustConfig",
    "AdjustEvent", "Countly", "Matomo", "Flurry",
    "NewRelic", "Datadog", "DatadogSdk", "FirebaseAnalyticsObserver",
    "AnalyticsObserver", "CrashReport", "ErrorReport", "FlutterErrorDetails",
    "Catcher", "CatcherOptions", "CatcherLogger", "ReportMode",
    "DialogReportMode", "PageReportMode", "SilentReportMode", "ConsoleHandler",
    "HttpHandler", "EmailManualHandler", "AnalyticsManager", "AnalyticsTracker",
    "EventTracker", "Rollbar", "Honeybadger", "LogRocket"
)

/** Crash-reporting words beside the previous audit set. (v0.1.334 crash audit). */
internal val SCALA_CRASH_WORDS = SCALA_UPDATE_WORDS + setOf(
    "FirebaseCrashlytics", "FirebaseAnalytics", "FirebasePerformance", "Crashlytics",
    "Analytics", "Sentry", "SentryOptions", "SentryEvent",
    "SentryLevel", "SentryAndroid", "SentryAndroidOptions", "SentryFragmentLifecycleCallbacks",
    "SentryOkHttpInterceptor", "SentryTimberTree", "Breadcrumb", "Hub",
    "Bugsnag", "BugsnagClient", "OnErrorCallback", "OnBreadcrumbCallback",
    "AppCenter", "Crashes", "AppCenterLog", "ErrorReport",
    "ErrorAttachmentLog", "CrashesListener", "AbstractCrashesListener", "ACRA",
    "AcraCore", "AcraHttpSender", "AcraMailSender", "AcraToast",
    "ReportSender", "ReportSenderFactory", "CrashReportData", "CrashReport",
    "CrashHandler", "CrashReporter", "CrashListener", "CrashInfo",
    "UncaughtExceptionHandler", "Instabug", "InstabugLog", "Embrace",
    "Datadog", "DatadogConfig", "RumMonitor", "NewRelic",
    "Amplitude", "AmplitudeClient", "Mixpanel", "MixpanelAPI",
    "Segment", "AnalyticsClient", "GoogleAnalytics", "Tracker",
    "HitBuilders", "Flurry", "FlurryAgent", "Countly",
    "Matomo", "MobclickAgent", "UMConfigure", "UMCrash",
    "Bugly", "UserStrategy", "BuglyStrategy", "SensorsData",
    "SensorsDataAPI", "SAConfigOptions", "AppMetrica", "YandexMetrica",
    "Adjust", "AdjustConfig", "AdjustEvent", "AnalyticsEvent",
    "AnalyticsManager", "AnalyticsTracker", "EventTracker", "ScreenTracker",
    "Performance", "Trace", "HttpMetric", "CustomKeysAndValues",
    "LeakCanary", "AppWatcher", "Rollbar", "RaygunClient",
    "Airbrake", "Honeybadger", "LogRocket"
)

/** Crash-reporting words beside the previous audit set. (v0.1.334 crash audit). */
internal val CSHARP_CRASH_WORDS = CSHARP_UPDATE_WORDS + setOf(
    "AppCenter", "Crashes", "Analytics", "ErrorReport",
    "ErrorAttachmentLog", "AppCenterLog", "SentrySdk", "SentryOptions",
    "SentryEvent", "Breadcrumb", "Scope", "Hub",
    "Bugsnag", "Amplitude", "Mixpanel", "Segment",
    "AnalyticsClient", "GoogleAnalytics", "Tracker", "Flurry",
    "Countly", "Matomo", "Adjust", "AdjustConfig",
    "AdjustEvent", "AppMetrica", "YandexMetrica", "NewRelic",
    "Datadog", "Instabug", "Embrace", "FirebaseCrashlytics",
    "FirebaseAnalytics", "Crashlytics", "CrashReport", "CrashHandler",
    "UnhandledExceptionEventArgs", "FirstChanceExceptionEventArgs", "ApplicationInsights", "TelemetryClient",
    "TelemetryConfiguration", "ExceptionTelemetry", "EventTelemetry", "TraceTelemetry",
    "MetricTelemetry", "PageViewTelemetry", "RequestTelemetry", "DependencyTelemetry",
    "AvailabilityTelemetry", "HockeyClient", "HockeyApp", "RaygunClient",
    "RaygunMessage", "Rollbar", "RollbarConfig", "Airbrake",
    "Honeybadger", "AnalyticsManager", "AnalyticsTracker", "EventTracker",
    "LogRocket"
)

/** Crash-reporting words beside the previous audit set. (v0.1.334 crash audit). */
internal val GROOVY_CRASH_WORDS = GROOVY_UPDATE_WORDS + setOf(
    "FirebaseCrashlytics", "FirebaseAnalytics", "FirebasePerformance", "Crashlytics",
    "Analytics", "Sentry", "SentryOptions", "SentryEvent",
    "SentryLevel", "SentryAndroid", "SentryAndroidOptions", "SentryFragmentLifecycleCallbacks",
    "SentryOkHttpInterceptor", "SentryTimberTree", "Breadcrumb", "Hub",
    "Bugsnag", "BugsnagClient", "OnErrorCallback", "OnBreadcrumbCallback",
    "AppCenter", "Crashes", "AppCenterLog", "ErrorReport",
    "ErrorAttachmentLog", "CrashesListener", "AbstractCrashesListener", "ACRA",
    "AcraCore", "AcraHttpSender", "AcraMailSender", "AcraToast",
    "ReportSender", "ReportSenderFactory", "CrashReportData", "CrashReport",
    "CrashHandler", "CrashReporter", "CrashListener", "CrashInfo",
    "UncaughtExceptionHandler", "Instabug", "InstabugLog", "Embrace",
    "Datadog", "DatadogConfig", "RumMonitor", "NewRelic",
    "Amplitude", "AmplitudeClient", "Mixpanel", "MixpanelAPI",
    "Segment", "AnalyticsClient", "GoogleAnalytics", "Tracker",
    "HitBuilders", "Flurry", "FlurryAgent", "Countly",
    "Matomo", "MobclickAgent", "UMConfigure", "UMCrash",
    "Bugly", "UserStrategy", "BuglyStrategy", "SensorsData",
    "SensorsDataAPI", "SAConfigOptions", "AppMetrica", "YandexMetrica",
    "Adjust", "AdjustConfig", "AdjustEvent", "AnalyticsEvent",
    "AnalyticsManager", "AnalyticsTracker", "EventTracker", "ScreenTracker",
    "Performance", "Trace", "HttpMetric", "CustomKeysAndValues",
    "LeakCanary", "AppWatcher", "Rollbar", "RaygunClient",
    "Airbrake", "Honeybadger", "LogRocket"
)

/** Crash-reporting words beside the previous audit set. (v0.1.334 crash audit). */
internal val OBJECTIVE_C_CRASH_WORDS = OBJECTIVE_C_UPDATE_WORDS + setOf(
    "FIRCrashlytics", "FIRAnalytics", "FIRPerformance", "FIRTrace",
    "FIRHTTPMetric", "FIRApp", "Crashlytics", "Analytics",
    "Sentry", "SentrySDK", "SentryOptions", "SentryEvent",
    "SentryBreadcrumb", "SentryScope", "SentryHub", "Bugsnag",
    "BugsnagConfiguration", "BugsnagBreadcrumb", "BugsnagError", "AppCenter",
    "MSAppCenter", "MSCrashes", "MSAnalytics", "MSErrorReport",
    "Instabug", "Embrace", "Datadog", "Amplitude",
    "Mixpanel", "SEGAnalytics", "GAI", "GAITracker",
    "Flurry", "Countly", "Matomo", "Adjust",
    "ADJConfig", "ADJEvent", "AppMetrica", "AMAAppMetrica",
    "NewRelic", "MetricKit", "MXMetricManager", "MXMetricPayload",
    "MXDiagnosticPayload", "MXCrashDiagnostic", "PLCrashReporter", "PLCrashReport",
    "KSCrash", "CrashReporter", "CrashReport", "Rollbar",
    "Airbrake", "Honeybadger"
)

/** Remote-config words beside the previous audit set. (v0.1.335 flag audit). */
internal val KOTLIN_FLAG_WORDS = KOTLIN_CRASH_WORDS + setOf(
    "FirebaseRemoteConfig", "RemoteConfig", "FirebaseRemoteConfigSettings", "RemoteConfigSettings",
    "ConfigUpdate", "ConfigUpdateListener", "FirebaseRemoteConfigException", "FirebaseRemoteConfigFetchThrottledException",
    "FirebaseRemoteConfigClientException", "FirebaseRemoteConfigServerException", "RemoteConfigComponent", "FirebaseABTesting",
    "ABTesting", "Experiment", "FeatureFlag", "FeatureFlags",
    "FeatureToggle", "FeatureToggles", "RemoteConfigManager", "RemoteConfigService",
    "RemoteConfigClient", "RemoteConfigProvider", "RemoteConfigValue", "ConfigValue",
    "LDClient", "LDConfig", "LDUser", "LDContext",
    "LDFlagValue", "LaunchDarkly", "SplitClient", "SplitFactory",
    "SplitFactoryBuilder", "SplitConfig", "SplitClientConfig", "SplitTreatment",
    "FlagsmithClient", "Flagsmith", "ConfigCatClient", "ConfigCatPreferences",
    "ConfigCatHooks", "PollingMode", "Statsig", "StatsigOptions",
    "StatsigUser", "DynamicConfig", "FeatureGate", "OptimizelyClient",
    "OptimizelyConfig", "OptimizelyUserContext", "OptimizelyDecision", "OptimizelyFactory",
    "GrowthBook", "GrowthBookClient", "Unleash", "UnleashConfig",
    "UnleashContext", "FliptClient", "OpenFeature", "OpenFeatureAPI",
    "EvaluationContext", "FlagEvaluationOptions", "FlagEvaluationDetails", "PostHog",
    "PostHogConfig", "AmplitudeExperiment", "ExperimentClient", "ExperimentConfig",
    "Variant", "ABTest", "ABTestManager", "RemoteConfigFetcher",
    "FeatureFlagManager", "FeatureFlagClient", "FeatureFlagService", "ToggleManager",
    "Gatekeeper", "RemoteConfigRepository", "DevCycleClient", "DevCycleOptions",
    "DevCycleUser", "EppoClient", "Hypertune", "VWO",
    "ABSmartly", "Kameleoon", "Treatment", "Gate",
    "FeatureGateManager", "RemoteConfigDataSource"
)

/** Remote-config words beside the previous audit set. (v0.1.335 flag audit). */
internal val JAVA_FLAG_WORDS = JAVA_CRASH_WORDS + setOf(
    "FirebaseRemoteConfig", "RemoteConfig", "FirebaseRemoteConfigSettings", "RemoteConfigSettings",
    "ConfigUpdate", "ConfigUpdateListener", "FirebaseRemoteConfigException", "FirebaseRemoteConfigFetchThrottledException",
    "FirebaseRemoteConfigClientException", "FirebaseRemoteConfigServerException", "RemoteConfigComponent", "FirebaseABTesting",
    "ABTesting", "Experiment", "FeatureFlag", "FeatureFlags",
    "FeatureToggle", "FeatureToggles", "RemoteConfigManager", "RemoteConfigService",
    "RemoteConfigClient", "RemoteConfigProvider", "RemoteConfigValue", "ConfigValue",
    "LDClient", "LDConfig", "LDUser", "LDContext",
    "LDFlagValue", "LaunchDarkly", "SplitClient", "SplitFactory",
    "SplitFactoryBuilder", "SplitConfig", "SplitClientConfig", "SplitTreatment",
    "FlagsmithClient", "Flagsmith", "ConfigCatClient", "ConfigCatPreferences",
    "ConfigCatHooks", "PollingMode", "Statsig", "StatsigOptions",
    "StatsigUser", "DynamicConfig", "FeatureGate", "OptimizelyClient",
    "OptimizelyConfig", "OptimizelyUserContext", "OptimizelyDecision", "OptimizelyFactory",
    "GrowthBook", "GrowthBookClient", "Unleash", "UnleashConfig",
    "UnleashContext", "FliptClient", "OpenFeature", "OpenFeatureAPI",
    "EvaluationContext", "FlagEvaluationOptions", "FlagEvaluationDetails", "PostHog",
    "PostHogConfig", "AmplitudeExperiment", "ExperimentClient", "ExperimentConfig",
    "Variant", "ABTest", "ABTestManager", "RemoteConfigFetcher",
    "FeatureFlagManager", "FeatureFlagClient", "FeatureFlagService", "ToggleManager",
    "Gatekeeper", "RemoteConfigRepository", "DevCycleClient", "DevCycleOptions",
    "DevCycleUser", "EppoClient", "Hypertune", "VWO",
    "ABSmartly", "Kameleoon", "Treatment", "Gate",
    "FeatureGateManager", "RemoteConfigDataSource"
)

/** Remote-config words beside the previous audit set. (v0.1.335 flag audit). */
internal val JAVASCRIPT_FLAG_WORDS = JAVASCRIPT_CRASH_WORDS + setOf(
    "LaunchDarkly", "LDClient", "LDContext", "LDUser",
    "LDOptions", "LDFlagValue", "LDFlagSet", "SplitClient",
    "SplitFactory", "SplitIO", "Flagsmith", "FlagsmithClient",
    "ConfigCatClient", "ConfigCat", "Statsig", "StatsigClient",
    "StatsigOptions", "StatsigUser", "DynamicConfig", "FeatureGate",
    "OptimizelyClient", "OptimizelyConfig", "OptimizelyUserContext", "OptimizelyDecision",
    "GrowthBook", "GrowthBookClient", "UnleashClient", "Unleash",
    "FliptClient", "OpenFeature", "OpenFeatureAPI", "EvaluationContext",
    "FirebaseRemoteConfig", "RemoteConfig", "getRemoteConfig", "PostHog",
    "FeatureFlag", "FeatureFlags", "FeatureToggle", "RemoteConfigManager",
    "ABTest", "Experiment", "Variant", "AmplitudeExperiment",
    "ExperimentClient", "ConfigClient", "VWO", "ABSmartly",
    "DevCycle", "DevCycleClient", "DevCycleOptions", "DevCycleUser",
    "Kameleoon", "ABTasty", "EppoClient", "Eppo",
    "Hypertune", "ToggleClient", "SplitTreatment", "Treatment",
    "Gatekeeper"
)

/** Remote-config words beside the previous audit set. (v0.1.335 flag audit). */
internal val SWIFT_FLAG_WORDS = SWIFT_CRASH_WORDS + setOf(
    "RemoteConfig", "RemoteConfigSettings", "RemoteConfigValue", "RemoteConfigSource",
    "RemoteConfigFetchStatus", "RemoteConfigFetchAndActivateStatus", "RemoteConfigUpdate", "FirebaseRemoteConfig",
    "LDClient", "LDConfig", "LDUser", "LDContext",
    "LDFlagValue", "LaunchDarkly", "SplitClient", "SplitFactory",
    "SplitConfig", "FlagsmithClient", "Flagsmith", "ConfigCatClient",
    "ConfigCatPreferences", "Statsig", "StatsigOptions", "StatsigUser",
    "DynamicConfig", "FeatureGate", "OptimizelyClient", "OptimizelyConfig",
    "OptimizelyUserContext", "OptimizelyDecision", "GrowthBook", "Unleash",
    "UnleashClient", "OpenFeature", "EvaluationContext", "FeatureFlag",
    "FeatureFlags", "FeatureToggle", "RemoteConfigManager", "ABTest",
    "Experiment", "Variant", "AmplitudeExperiment", "ExperimentClient",
    "PostHog", "DevCycleClient", "DevCycleOptions", "DevCycleUser",
    "FliptClient", "ConfigCatHooks", "PollingMode"
)

/** Remote-config words beside the previous audit set. (v0.1.335 flag audit). */
internal val DART_FLAG_WORDS = DART_CRASH_WORDS + setOf(
    "FirebaseRemoteConfig", "RemoteConfig", "RemoteConfigSettings", "RemoteConfigValue",
    "RemoteConfigUpdate", "ValueSource", "RemoteConfigFetchStatus", "RemoteConfigFetchAndActivateStatus",
    "LaunchDarkly", "LDClient", "LDConfig", "LDContext",
    "LDUser", "SplitClient", "FlagsmithClient", "ConfigCatClient",
    "Statsig", "StatsigOptions", "DynamicConfig", "FeatureGate",
    "OptimizelyClient", "GrowthBook", "UnleashClient", "OpenFeature",
    "EvaluationContext", "FeatureFlag", "FeatureFlags", "FeatureToggle",
    "RemoteConfigManager", "ABTest", "Experiment", "Variant",
    "PostHog", "DevCycleClient", "AmplitudeExperiment", "ExperimentClient",
    "FliptClient", "ConfigCat", "Flagsmith", "Unleash",
    "Gatekeeper"
)

/** Remote-config words beside the previous audit set. (v0.1.335 flag audit). */
internal val SCALA_FLAG_WORDS = SCALA_CRASH_WORDS + setOf(
    "FirebaseRemoteConfig", "RemoteConfig", "FirebaseRemoteConfigSettings", "RemoteConfigSettings",
    "ConfigUpdate", "ConfigUpdateListener", "FirebaseRemoteConfigException", "FirebaseRemoteConfigFetchThrottledException",
    "FirebaseRemoteConfigClientException", "FirebaseRemoteConfigServerException", "RemoteConfigComponent", "FirebaseABTesting",
    "ABTesting", "Experiment", "FeatureFlag", "FeatureFlags",
    "FeatureToggle", "FeatureToggles", "RemoteConfigManager", "RemoteConfigService",
    "RemoteConfigClient", "RemoteConfigProvider", "RemoteConfigValue", "ConfigValue",
    "LDClient", "LDConfig", "LDUser", "LDContext",
    "LDFlagValue", "LaunchDarkly", "SplitClient", "SplitFactory",
    "SplitFactoryBuilder", "SplitConfig", "SplitClientConfig", "SplitTreatment",
    "FlagsmithClient", "Flagsmith", "ConfigCatClient", "ConfigCatPreferences",
    "ConfigCatHooks", "PollingMode", "Statsig", "StatsigOptions",
    "StatsigUser", "DynamicConfig", "FeatureGate", "OptimizelyClient",
    "OptimizelyConfig", "OptimizelyUserContext", "OptimizelyDecision", "OptimizelyFactory",
    "GrowthBook", "GrowthBookClient", "Unleash", "UnleashConfig",
    "UnleashContext", "FliptClient", "OpenFeature", "OpenFeatureAPI",
    "EvaluationContext", "FlagEvaluationOptions", "FlagEvaluationDetails", "PostHog",
    "PostHogConfig", "AmplitudeExperiment", "ExperimentClient", "ExperimentConfig",
    "Variant", "ABTest", "ABTestManager", "RemoteConfigFetcher",
    "FeatureFlagManager", "FeatureFlagClient", "FeatureFlagService", "ToggleManager",
    "Gatekeeper", "RemoteConfigRepository", "DevCycleClient", "DevCycleOptions",
    "DevCycleUser", "EppoClient", "Hypertune", "VWO",
    "ABSmartly", "Kameleoon", "Treatment", "Gate",
    "FeatureGateManager", "RemoteConfigDataSource"
)

/** Remote-config words beside the previous audit set. (v0.1.335 flag audit). */
internal val CSHARP_FLAG_WORDS = CSHARP_CRASH_WORDS + setOf(
    "RemoteConfig", "FirebaseRemoteConfig", "RemoteConfigSettings", "LaunchDarkly",
    "LdClient", "LdValue", "FeatureFlagsState", "EvaluationDetail",
    "SplitFactory", "ISplitClient", "ISplitFactory", "SplitClientConfig",
    "FlagsmithClient", "ConfigCatClient", "ConfigCatPreferences", "Statsig",
    "StatsigOptions", "StatsigUser", "DynamicConfig", "FeatureGate",
    "Optimizely", "OptimizelyClient", "OptimizelyConfig", "OptimizelyUserContext",
    "OptimizelyDecision", "GrowthBook", "Unleash", "UnleashSettings",
    "UnleashContext", "OpenFeature", "EvaluationContext", "FeatureFlag",
    "FeatureFlags", "FeatureToggle", "RemoteConfigManager", "ABTest",
    "Experiment", "Variant", "PostHog", "DevCycleClient",
    "FliptClient", "AmplitudeExperiment", "ExperimentClient", "ConfigCat",
    "Flagsmith", "Gatekeeper"
)

/** Remote-config words beside the previous audit set. (v0.1.335 flag audit). */
internal val GROOVY_FLAG_WORDS = GROOVY_CRASH_WORDS + setOf(
    "FirebaseRemoteConfig", "RemoteConfig", "FirebaseRemoteConfigSettings", "RemoteConfigSettings",
    "ConfigUpdate", "ConfigUpdateListener", "FirebaseRemoteConfigException", "FirebaseRemoteConfigFetchThrottledException",
    "FirebaseRemoteConfigClientException", "FirebaseRemoteConfigServerException", "RemoteConfigComponent", "FirebaseABTesting",
    "ABTesting", "Experiment", "FeatureFlag", "FeatureFlags",
    "FeatureToggle", "FeatureToggles", "RemoteConfigManager", "RemoteConfigService",
    "RemoteConfigClient", "RemoteConfigProvider", "RemoteConfigValue", "ConfigValue",
    "LDClient", "LDConfig", "LDUser", "LDContext",
    "LDFlagValue", "LaunchDarkly", "SplitClient", "SplitFactory",
    "SplitFactoryBuilder", "SplitConfig", "SplitClientConfig", "SplitTreatment",
    "FlagsmithClient", "Flagsmith", "ConfigCatClient", "ConfigCatPreferences",
    "ConfigCatHooks", "PollingMode", "Statsig", "StatsigOptions",
    "StatsigUser", "DynamicConfig", "FeatureGate", "OptimizelyClient",
    "OptimizelyConfig", "OptimizelyUserContext", "OptimizelyDecision", "OptimizelyFactory",
    "GrowthBook", "GrowthBookClient", "Unleash", "UnleashConfig",
    "UnleashContext", "FliptClient", "OpenFeature", "OpenFeatureAPI",
    "EvaluationContext", "FlagEvaluationOptions", "FlagEvaluationDetails", "PostHog",
    "PostHogConfig", "AmplitudeExperiment", "ExperimentClient", "ExperimentConfig",
    "Variant", "ABTest", "ABTestManager", "RemoteConfigFetcher",
    "FeatureFlagManager", "FeatureFlagClient", "FeatureFlagService", "ToggleManager",
    "Gatekeeper", "RemoteConfigRepository", "DevCycleClient", "DevCycleOptions",
    "DevCycleUser", "EppoClient", "Hypertune", "VWO",
    "ABSmartly", "Kameleoon", "Treatment", "Gate",
    "FeatureGateManager", "RemoteConfigDataSource"
)

/** Remote-config words beside the previous audit set. (v0.1.335 flag audit). */
internal val OBJECTIVE_C_FLAG_WORDS = OBJECTIVE_C_CRASH_WORDS + setOf(
    "FIRRemoteConfig", "FIRRemoteConfigSettings", "FIRRemoteConfigValue", "FIRRemoteConfigUpdate",
    "FIRRemoteConfigSource", "FIRRemoteConfigFetchStatus", "FIRRemoteConfigFetchAndActivateStatus", "RemoteConfig",
    "LDClient", "LDConfig", "LDUser", "LDContext",
    "LaunchDarkly", "SplitClient", "SplitFactory", "FlagsmithClient",
    "ConfigCatClient", "Statsig", "OptimizelyClient", "GrowthBook",
    "Unleash", "OpenFeature", "FeatureFlag", "FeatureFlags",
    "FeatureToggle", "RemoteConfigManager", "ABTest", "Experiment",
    "Variant", "PostHog", "DevCycleClient", "AmplitudeExperiment",
    "FliptClient"
)

/** Message-queue words beside the previous audit set. (v0.1.336 mq audit). */
internal val KOTLIN_MQ_WORDS = KOTLIN_FLAG_WORDS + setOf(
    "KafkaProducer", "KafkaConsumer", "ProducerRecord", "ConsumerRecord",
    "ConsumerRecords", "AdminClient", "KafkaAdminClient", "NewTopic",
    "TopicPartition", "OffsetAndMetadata", "KafkaStreams", "StreamsBuilder",
    "KStream", "KTable", "GlobalKTable", "ProcessorContext",
    "Serde", "Serdes", "StringSerializer", "StringDeserializer",
    "ByteArraySerializer", "ByteArrayDeserializer", "ProducerConfig", "ConsumerConfig",
    "KafkaListener", "KafkaTemplate", "KafkaHeaders", "RecordMetadata",
    "PartitionInfo", "TopicDescription", "KafkaFuture", "ListTopicsResult",
    "CreateTopicsResult", "DeleteTopicsResult", "DescribeTopicsResult", "ConsumerGroupDescription",
    "MemberDescription", "OffsetResetStrategy", "IsolationLevel", "TimestampType",
    "RecordHeader", "Headers", "Header", "ConnectionFactory",
    "AMQP", "BasicProperties", "DeliverCallback", "CancelCallback",
    "DefaultConsumer", "QueueingConsumer", "Envelope", "ShutdownSignalException",
    "AlreadyClosedException", "ReturnListener", "ConfirmListener", "MessageProducer",
    "MessageConsumer", "MessageListener", "QueueConnection", "QueueSession",
    "QueueSender", "QueueReceiver", "TopicConnection", "TopicSession",
    "TopicPublisher", "TopicSubscriber", "QueueBrowser", "TextMessage",
    "BytesMessage", "ObjectMessage", "MapMessage", "StreamMessage",
    "Destination", "JMSProducer", "JMSConsumer", "JMSContext",
    "JMSException", "MqttClient", "MqttAsyncClient", "IMqttClient",
    "IMqttAsyncClient", "MqttConnectOptions", "MqttMessage", "MqttCallback",
    "IMqttDeliveryToken", "MqttException", "MqttPersistenceException", "MqttSecurityException",
    "MemoryPersistence", "MqttClientPersistence", "MqttTopic", "ActiveMQConnectionFactory",
    "ActiveMQConnection", "ActiveMQSession", "ActiveMQQueue", "ActiveMQTopic",
    "ActiveMQMessage", "ActiveMQTextMessage", "ActiveMQBytesMessage", "ActiveMQMapMessage",
    "ActiveMQObjectMessage", "ActiveMQStreamMessage", "DefaultMQProducer", "DefaultMQPushConsumer",
    "DefaultMQPullConsumer", "MessageQueue", "MessageExt", "SendResult",
    "SendStatus", "ConsumeConcurrentlyContext", "ConsumeConcurrentlyStatus", "MessageListenerConcurrently",
    "MessageListenerOrderly", "MQProducer", "MQConsumer", "MQPushConsumer",
    "MQPullConsumer", "TransactionMQProducer", "LocalTransactionState", "PulsarClient",
    "ProducerBuilder", "ConsumerBuilder", "ReaderBuilder", "MessageId",
    "Schema", "SubscriptionType", "ProducerAccessMode", "PulsarClientException",
    "ClientBuilder", "TypedMessageBuilder", "Nats", "Dispatcher",
    "JetStream", "JetStreamSubscription", "PushSubscribeOptions", "PullSubscribeOptions",
    "JetStreamManagement", "KeyValue", "ObjectStore", "RabbitTemplate",
    "AmqpTemplate", "AmqpAdmin", "RabbitListener", "RabbitHandler",
    "QueueBuilder", "ExchangeBuilder", "TopicExchange", "DirectExchange",
    "FanoutExchange", "HeadersExchange", "BindingBuilder", "MessageProperties",
    "MessageConverter", "SimpleMessageListenerContainer", "DirectMessageListenerContainer", "KafkaMessageListenerContainer",
    "ConcurrentMessageListenerContainer", "ListenerContainer", "ChannelAwareMessageListener", "MessageListenerAdapter",
    "SqsClient", "SqsAsyncClient", "SendMessageRequest", "SendMessageResponse",
    "ReceiveMessageRequest", "ReceiveMessageResponse", "DeleteMessageRequest", "GetQueueUrlRequest",
    "CreateQueueRequest", "MessageSystemAttributeName", "QueueAttributeName", "SqsException",
    "SnsClient", "PublishRequest", "PublishResponse", "TopicAdminClient",
    "SubscriptionAdminClient", "PubsubMessage", "ProjectTopicName", "ProjectSubscriptionName",
    "TopicName", "SubscriptionName", "MessageReceiver", "AckReplyConsumer",
    "MessageBroker", "MessageBus", "EventBus", "PubSub",
    "Topic", "Producer", "Consumer", "Binding",
    "Exchange", "Message"
)

/** Message-queue words beside the previous audit set. (v0.1.336 mq audit). */
internal val JAVA_MQ_WORDS = JAVA_FLAG_WORDS + setOf(
    "KafkaProducer", "KafkaConsumer", "ProducerRecord", "ConsumerRecord",
    "ConsumerRecords", "AdminClient", "KafkaAdminClient", "NewTopic",
    "TopicPartition", "OffsetAndMetadata", "KafkaStreams", "StreamsBuilder",
    "KStream", "KTable", "GlobalKTable", "ProcessorContext",
    "Serde", "Serdes", "StringSerializer", "StringDeserializer",
    "ByteArraySerializer", "ByteArrayDeserializer", "ProducerConfig", "ConsumerConfig",
    "KafkaListener", "KafkaTemplate", "KafkaHeaders", "RecordMetadata",
    "PartitionInfo", "TopicDescription", "KafkaFuture", "ListTopicsResult",
    "CreateTopicsResult", "DeleteTopicsResult", "DescribeTopicsResult", "ConsumerGroupDescription",
    "MemberDescription", "OffsetResetStrategy", "IsolationLevel", "TimestampType",
    "RecordHeader", "Headers", "Header", "ConnectionFactory",
    "AMQP", "BasicProperties", "DeliverCallback", "CancelCallback",
    "DefaultConsumer", "QueueingConsumer", "Envelope", "ShutdownSignalException",
    "AlreadyClosedException", "ReturnListener", "ConfirmListener", "MessageProducer",
    "MessageConsumer", "MessageListener", "QueueConnection", "QueueSession",
    "QueueSender", "QueueReceiver", "TopicConnection", "TopicSession",
    "TopicPublisher", "TopicSubscriber", "QueueBrowser", "TextMessage",
    "BytesMessage", "ObjectMessage", "MapMessage", "StreamMessage",
    "Destination", "JMSProducer", "JMSConsumer", "JMSContext",
    "JMSException", "MqttClient", "MqttAsyncClient", "IMqttClient",
    "IMqttAsyncClient", "MqttConnectOptions", "MqttMessage", "MqttCallback",
    "IMqttDeliveryToken", "MqttException", "MqttPersistenceException", "MqttSecurityException",
    "MemoryPersistence", "MqttClientPersistence", "MqttTopic", "ActiveMQConnectionFactory",
    "ActiveMQConnection", "ActiveMQSession", "ActiveMQQueue", "ActiveMQTopic",
    "ActiveMQMessage", "ActiveMQTextMessage", "ActiveMQBytesMessage", "ActiveMQMapMessage",
    "ActiveMQObjectMessage", "ActiveMQStreamMessage", "DefaultMQProducer", "DefaultMQPushConsumer",
    "DefaultMQPullConsumer", "MessageQueue", "MessageExt", "SendResult",
    "SendStatus", "ConsumeConcurrentlyContext", "ConsumeConcurrentlyStatus", "MessageListenerConcurrently",
    "MessageListenerOrderly", "MQProducer", "MQConsumer", "MQPushConsumer",
    "MQPullConsumer", "TransactionMQProducer", "LocalTransactionState", "PulsarClient",
    "ProducerBuilder", "ConsumerBuilder", "ReaderBuilder", "MessageId",
    "Schema", "SubscriptionType", "ProducerAccessMode", "PulsarClientException",
    "ClientBuilder", "TypedMessageBuilder", "Nats", "Dispatcher",
    "JetStream", "JetStreamSubscription", "PushSubscribeOptions", "PullSubscribeOptions",
    "JetStreamManagement", "KeyValue", "ObjectStore", "RabbitTemplate",
    "AmqpTemplate", "AmqpAdmin", "RabbitListener", "RabbitHandler",
    "QueueBuilder", "ExchangeBuilder", "TopicExchange", "DirectExchange",
    "FanoutExchange", "HeadersExchange", "BindingBuilder", "MessageProperties",
    "MessageConverter", "SimpleMessageListenerContainer", "DirectMessageListenerContainer", "KafkaMessageListenerContainer",
    "ConcurrentMessageListenerContainer", "ListenerContainer", "ChannelAwareMessageListener", "MessageListenerAdapter",
    "SqsClient", "SqsAsyncClient", "SendMessageRequest", "SendMessageResponse",
    "ReceiveMessageRequest", "ReceiveMessageResponse", "DeleteMessageRequest", "GetQueueUrlRequest",
    "CreateQueueRequest", "MessageSystemAttributeName", "QueueAttributeName", "SqsException",
    "SnsClient", "PublishRequest", "PublishResponse", "TopicAdminClient",
    "SubscriptionAdminClient", "PubsubMessage", "ProjectTopicName", "ProjectSubscriptionName",
    "TopicName", "SubscriptionName", "MessageReceiver", "AckReplyConsumer",
    "MessageBroker", "MessageBus", "EventBus", "PubSub",
    "Topic", "Consumer", "Channel", "Exchange",
    "Message"
)

/** Message-queue words beside the previous audit set. (v0.1.336 mq audit). */
internal val JAVASCRIPT_MQ_WORDS = JAVASCRIPT_FLAG_WORDS + setOf(
    "Kafka", "KafkaClient", "Producer", "Consumer",
    "Admin", "EachMessagePayload", "EachBatchPayload", "KafkaMessage",
    "IHeaders", "Partitioners", "CompressionTypes", "CompressionCodecs",
    "KafkaJSNonRetriableError", "KafkaJSProtocolError", "KafkaJSConnectionError", "KafkaJSRequestTimeoutError",
    "KafkaJSTimeoutError", "KafkaJSNumberOfRetriesExceeded", "KafkaJSPartialMessageError", "KafkaJSSASLAuthenticationError",
    "KafkaJSBrokerNotFound", "KafkaJSCreateTopicError", "KafkaJSAggregateError", "KafkaJSOffsetOutOfRange",
    "KafkaJSInvalidTopic", "KafkaJSNoBrokerAvailable", "KafkaJSNotImplemented", "KafkaJSUnsupportedMagicByte",
    "ConfirmChannel", "ChannelModel", "ConsumeMessage", "GetMessage",
    "MqttClient", "IClientOptions", "IClientPublishOptions", "IClientSubscribeOptions",
    "ISubscriptionGrant", "IConnackPacket", "IPublishPacket", "Packet",
    "QoS", "NatsConnection", "JetStreamClient", "JetStreamManager",
    "Msg", "StreamInfo", "ConsumerInfo", "SQSClient",
    "SendMessageCommand", "ReceiveMessageCommand", "DeleteMessageCommand", "CreateQueueCommand",
    "GetQueueUrlCommand", "PurgeQueueCommand", "ListQueuesCommand", "SNSClient",
    "PublishCommand", "SubscribeCommand", "CreateTopicCommand", "PubSub",
    "Queue", "QueueEvents", "Job", "FlowProducer",
    "Topic", "Message", "Channel", "Connection"
)

/** Message-queue words beside the previous audit set. (v0.1.336 mq audit). */
internal val SWIFT_MQ_WORDS = SWIFT_FLAG_WORDS + setOf(
    "MQTTClient", "CocoaMQTT", "CocoaMQTTDelegate", "CocoaMQTTMessage",
    "CocoaMQTTConnState", "CocoaMQTTQoS", "CocoaMQTT5", "CocoaMQTTProperties",
    "MQTTSession", "MQTTSessionDelegate", "MQTTMessage", "MQTTDecoder",
    "MQTTEncoder", "MQTTCFSocketTransport", "MQTTSSLSecurityPolicy", "MQTTCoreDataPersistence",
    "MQTTInMemoryPersistence", "MQTTTransport", "MQTTPersistence", "MQTTConnectionConfiguration",
    "MQTTPublishInfo", "MQTTSubscribeInfo", "MQTTUnsubscribeInfo", "MQTTPacketInfo",
    "MQTTQoS", "MQTTError", "MQTTLogger", "MQTTClientError",
    "MQTTSessionManager", "KafkaProducer", "KafkaConsumer", "ProducerRecord",
    "ConsumerRecord", "KafkaConfig", "KafkaConsumerRecord", "KafkaProducerRecord",
    "KafkaError", "RMQConnection", "RMQChannel", "RMQQueue",
    "RMQExchange", "RMQMessage", "RMQConnectionDelegate", "RMQBasicProperties",
    "NatsClient", "NatsConnection", "NatsSubscription", "NatsMessage",
    "PubSub", "MessageBroker", "Queue", "Topic"
)

/** Message-queue words beside the previous audit set. (v0.1.336 mq audit). */
internal val DART_MQ_WORDS = DART_FLAG_WORDS + setOf(
    "MqttClient", "MqttServerClient", "MqttBrowserClient", "MqttConnectMessage",
    "MqttPublishMessage", "MqttSubscribeMessage", "MqttUnsubscribeMessage", "MqttDisconnectMessage",
    "MqttPingRequestMessage", "MqttPingResponseMessage", "MqttConnAckMessage", "MqttSubAckMessage",
    "MqttUnsubAckMessage", "MqttPubAckMessage", "MqttPubRecMessage", "MqttPubRelMessage",
    "MqttPubCompMessage", "MqttReceivedMessage", "MqttClientConnectionStatus", "MqttConnectionState",
    "MqttQos", "MqttClientPayloadBuilder", "MqttPayloadBuilder", "MqttEncoding",
    "MqttWill", "MqttSubscription", "MqttTopic", "MqttMessage",
    "MqttVariableHeader", "MqttHeader", "MqttException", "MqttClientException",
    "MqttSecurityException", "MqttNoConnectionException", "MqttConnectionException", "MqttPayloadException",
    "KafkaProducer", "KafkaConsumer", "ProducerRecord", "ConsumerRecord",
    "KafkaSession", "KafkaCluster", "KafkaTopic", "KafkaMessage",
    "KafkaError", "ConnectionSettings", "BasicProperties", "AmqpMessage",
    "ExchangeType", "ConsumerMessage", "ReturnMessage", "StompClient",
    "StompConfig", "StompFrame", "StompHeaders", "PubSub",
    "Publisher", "Subscriber", "Topic", "Channel",
    "Message"
)

/** Message-queue words beside the previous audit set. (v0.1.336 mq audit). */
internal val SCALA_MQ_WORDS = SCALA_FLAG_WORDS + setOf(
    "KafkaProducer", "KafkaConsumer", "ProducerRecord", "ConsumerRecord",
    "ConsumerRecords", "AdminClient", "KafkaAdminClient", "NewTopic",
    "TopicPartition", "OffsetAndMetadata", "KafkaStreams", "StreamsBuilder",
    "KStream", "KTable", "GlobalKTable", "ProcessorContext",
    "Serde", "Serdes", "StringSerializer", "StringDeserializer",
    "ByteArraySerializer", "ByteArrayDeserializer", "ProducerConfig", "ConsumerConfig",
    "KafkaListener", "KafkaTemplate", "KafkaHeaders", "RecordMetadata",
    "PartitionInfo", "TopicDescription", "KafkaFuture", "ListTopicsResult",
    "CreateTopicsResult", "DeleteTopicsResult", "DescribeTopicsResult", "ConsumerGroupDescription",
    "MemberDescription", "OffsetResetStrategy", "IsolationLevel", "TimestampType",
    "RecordHeader", "Headers", "Header", "ConnectionFactory",
    "AMQP", "BasicProperties", "DeliverCallback", "CancelCallback",
    "DefaultConsumer", "QueueingConsumer", "Envelope", "ShutdownSignalException",
    "AlreadyClosedException", "ReturnListener", "ConfirmListener", "MessageProducer",
    "MessageConsumer", "MessageListener", "QueueConnection", "QueueSession",
    "QueueSender", "QueueReceiver", "TopicConnection", "TopicSession",
    "TopicPublisher", "TopicSubscriber", "QueueBrowser", "TextMessage",
    "BytesMessage", "ObjectMessage", "MapMessage", "StreamMessage",
    "Destination", "JMSProducer", "JMSConsumer", "JMSContext",
    "JMSException", "MqttClient", "MqttAsyncClient", "IMqttClient",
    "IMqttAsyncClient", "MqttConnectOptions", "MqttMessage", "MqttCallback",
    "IMqttDeliveryToken", "MqttException", "MqttPersistenceException", "MqttSecurityException",
    "MemoryPersistence", "MqttClientPersistence", "MqttTopic", "ActiveMQConnectionFactory",
    "ActiveMQConnection", "ActiveMQSession", "ActiveMQQueue", "ActiveMQTopic",
    "ActiveMQMessage", "ActiveMQTextMessage", "ActiveMQBytesMessage", "ActiveMQMapMessage",
    "ActiveMQObjectMessage", "ActiveMQStreamMessage", "DefaultMQProducer", "DefaultMQPushConsumer",
    "DefaultMQPullConsumer", "MessageQueue", "MessageExt", "SendResult",
    "SendStatus", "ConsumeConcurrentlyContext", "ConsumeConcurrentlyStatus", "MessageListenerConcurrently",
    "MessageListenerOrderly", "MQProducer", "MQConsumer", "MQPushConsumer",
    "MQPullConsumer", "TransactionMQProducer", "LocalTransactionState", "PulsarClient",
    "ProducerBuilder", "ConsumerBuilder", "ReaderBuilder", "MessageId",
    "Schema", "SubscriptionType", "ProducerAccessMode", "PulsarClientException",
    "ClientBuilder", "TypedMessageBuilder", "Nats", "Dispatcher",
    "JetStream", "JetStreamSubscription", "PushSubscribeOptions", "PullSubscribeOptions",
    "JetStreamManagement", "KeyValue", "ObjectStore", "RabbitTemplate",
    "AmqpTemplate", "AmqpAdmin", "RabbitListener", "RabbitHandler",
    "QueueBuilder", "ExchangeBuilder", "TopicExchange", "DirectExchange",
    "FanoutExchange", "HeadersExchange", "BindingBuilder", "MessageProperties",
    "MessageConverter", "SimpleMessageListenerContainer", "DirectMessageListenerContainer", "KafkaMessageListenerContainer",
    "ConcurrentMessageListenerContainer", "ListenerContainer", "ChannelAwareMessageListener", "MessageListenerAdapter",
    "SqsClient", "SqsAsyncClient", "SendMessageRequest", "SendMessageResponse",
    "ReceiveMessageRequest", "ReceiveMessageResponse", "DeleteMessageRequest", "GetQueueUrlRequest",
    "CreateQueueRequest", "MessageSystemAttributeName", "QueueAttributeName", "SqsException",
    "SnsClient", "PublishRequest", "PublishResponse", "TopicAdminClient",
    "SubscriptionAdminClient", "PubsubMessage", "ProjectTopicName", "ProjectSubscriptionName",
    "TopicName", "SubscriptionName", "MessageReceiver", "AckReplyConsumer",
    "MessageBroker", "MessageBus", "EventBus", "PubSub",
    "Publisher", "Exchange", "Message"
)

/** Message-queue words beside the previous audit set. (v0.1.336 mq audit). */
internal val CSHARP_MQ_WORDS = CSHARP_FLAG_WORDS + setOf(
    "IConnection", "IModel", "ConnectionFactory", "IConnectionFactory",
    "IChannel", "BasicProperties", "IBasicProperties", "EventingBasicConsumer",
    "AsyncEventingBasicConsumer", "DefaultBasicConsumer", "IBasicConsumer", "BasicDeliverEventArgs",
    "BasicReturnEventArgs", "BasicAckEventArgs", "BasicNackEventArgs", "ShutdownEventArgs",
    "ConnectionShutdownEventArgs", "ModelShutdownEventArgs", "AmqpTcpEndpoint", "SslOption",
    "ExternalMechanismFactory", "PlainMechanismFactory", "IAuthMechanismFactory", "IAuthMechanism",
    "IEndpointResolver", "DefaultEndpointResolver", "IRecoveryListener", "TopologyRecoveryException",
    "OperationInterruptedException", "AlreadyClosedException", "BrokerUnreachableException", "ConnectFailureException",
    "PacketTooLargeException", "PublishException", "RabbitMQClientException", "IProducer",
    "IConsumer", "ProducerBuilder", "ConsumerBuilder", "ProducerConfig",
    "ConsumerConfig", "ConsumeResult", "DeliveryResult", "DeliveryReport",
    "TopicPartition", "TopicPartitionOffset", "Offset", "Timestamp",
    "Headers", "Header", "IDeserializer", "ISerializer",
    "Deserializers", "Serializers", "AdminClientBuilder", "IAdminClient",
    "TopicSpecification", "GroupInfo", "Metadata", "BrokerMetadata",
    "TopicMetadata", "PartitionMetadata", "ErrorCode", "KafkaException",
    "ConsumeException", "ProduceException", "AdminClientConfig", "SchemaRegistryClient",
    "CachedSchemaRegistryClient", "ISchemaRegistryClient", "MqttClient", "MqttFactory",
    "MqttClientOptions", "MqttClientOptionsBuilder", "MqttApplicationMessage", "MqttApplicationMessageBuilder",
    "MqttTopicFilter", "MqttTopicFilterBuilder", "MqttQualityOfServiceLevel", "IMqttClient",
    "MqttClientConnectResult", "MqttClientPublishResult", "MqttClientSubscribeResult", "MqttClientUnsubscribeResult",
    "MqttServer", "IMqttServer", "MqttServerOptions", "MqttServerOptionsBuilder",
    "NatsConnection", "NatsOpts", "INatsConnection", "NatsMsg",
    "NatsSub", "JetStream", "NatsJSContext", "INatsJSContext",
    "StreamConfig", "IBus", "IBusControl", "IReceiveEndpointConfigurator",
    "IPublishEndpoint", "ISendEndpoint", "ConsumeContext", "PublishContext",
    "SendContext", "IMessageScheduler", "IRequestClient", "ServiceBusClient",
    "ServiceBusSender", "ServiceBusReceiver", "ServiceBusProcessor", "ServiceBusMessage",
    "ServiceBusReceivedMessage", "ServiceBusSessionReceiver", "ServiceBusSessionProcessor", "ServiceBusAdministrationClient",
    "QueueProperties", "TopicProperties", "SubscriptionProperties", "AmazonSQSClient",
    "IAmazonSQS", "SendMessageRequest", "ReceiveMessageRequest", "DeleteMessageRequest",
    "CreateQueueRequest", "GetQueueUrlRequest", "PublisherClient", "SubscriberClient",
    "PubsubMessage", "TopicName", "SubscriptionName", "Message",
    "Topic", "Channel", "Connection"
)

/** Message-queue words beside the previous audit set. (v0.1.336 mq audit). */
internal val GROOVY_MQ_WORDS = GROOVY_FLAG_WORDS + setOf(
    "KafkaProducer", "KafkaConsumer", "ProducerRecord", "ConsumerRecord",
    "ConsumerRecords", "AdminClient", "KafkaAdminClient", "NewTopic",
    "TopicPartition", "OffsetAndMetadata", "KafkaStreams", "StreamsBuilder",
    "KStream", "KTable", "GlobalKTable", "ProcessorContext",
    "Serde", "Serdes", "StringSerializer", "StringDeserializer",
    "ByteArraySerializer", "ByteArrayDeserializer", "ProducerConfig", "ConsumerConfig",
    "KafkaListener", "KafkaTemplate", "KafkaHeaders", "RecordMetadata",
    "PartitionInfo", "TopicDescription", "KafkaFuture", "ListTopicsResult",
    "CreateTopicsResult", "DeleteTopicsResult", "DescribeTopicsResult", "ConsumerGroupDescription",
    "MemberDescription", "OffsetResetStrategy", "IsolationLevel", "TimestampType",
    "RecordHeader", "Headers", "Header", "ConnectionFactory",
    "AMQP", "BasicProperties", "DeliverCallback", "CancelCallback",
    "DefaultConsumer", "QueueingConsumer", "Envelope", "ShutdownSignalException",
    "AlreadyClosedException", "ReturnListener", "ConfirmListener", "MessageProducer",
    "MessageConsumer", "MessageListener", "QueueConnection", "QueueSession",
    "QueueSender", "QueueReceiver", "TopicConnection", "TopicSession",
    "TopicPublisher", "TopicSubscriber", "QueueBrowser", "TextMessage",
    "BytesMessage", "ObjectMessage", "MapMessage", "StreamMessage",
    "Destination", "JMSProducer", "JMSConsumer", "JMSContext",
    "JMSException", "MqttClient", "MqttAsyncClient", "IMqttClient",
    "IMqttAsyncClient", "MqttConnectOptions", "MqttMessage", "MqttCallback",
    "IMqttDeliveryToken", "MqttException", "MqttPersistenceException", "MqttSecurityException",
    "MemoryPersistence", "MqttClientPersistence", "MqttTopic", "ActiveMQConnectionFactory",
    "ActiveMQConnection", "ActiveMQSession", "ActiveMQQueue", "ActiveMQTopic",
    "ActiveMQMessage", "ActiveMQTextMessage", "ActiveMQBytesMessage", "ActiveMQMapMessage",
    "ActiveMQObjectMessage", "ActiveMQStreamMessage", "DefaultMQProducer", "DefaultMQPushConsumer",
    "DefaultMQPullConsumer", "MessageQueue", "MessageExt", "SendResult",
    "SendStatus", "ConsumeConcurrentlyContext", "ConsumeConcurrentlyStatus", "MessageListenerConcurrently",
    "MessageListenerOrderly", "MQProducer", "MQConsumer", "MQPushConsumer",
    "MQPullConsumer", "TransactionMQProducer", "LocalTransactionState", "PulsarClient",
    "ProducerBuilder", "ConsumerBuilder", "ReaderBuilder", "MessageId",
    "Schema", "SubscriptionType", "ProducerAccessMode", "PulsarClientException",
    "ClientBuilder", "TypedMessageBuilder", "Nats", "Dispatcher",
    "JetStream", "JetStreamSubscription", "PushSubscribeOptions", "PullSubscribeOptions",
    "JetStreamManagement", "KeyValue", "ObjectStore", "RabbitTemplate",
    "AmqpTemplate", "AmqpAdmin", "RabbitListener", "RabbitHandler",
    "QueueBuilder", "ExchangeBuilder", "TopicExchange", "DirectExchange",
    "FanoutExchange", "HeadersExchange", "BindingBuilder", "MessageProperties",
    "MessageConverter", "SimpleMessageListenerContainer", "DirectMessageListenerContainer", "KafkaMessageListenerContainer",
    "ConcurrentMessageListenerContainer", "ListenerContainer", "ChannelAwareMessageListener", "MessageListenerAdapter",
    "SqsClient", "SqsAsyncClient", "SendMessageRequest", "SendMessageResponse",
    "ReceiveMessageRequest", "ReceiveMessageResponse", "DeleteMessageRequest", "GetQueueUrlRequest",
    "CreateQueueRequest", "MessageSystemAttributeName", "QueueAttributeName", "SqsException",
    "SnsClient", "PublishRequest", "PublishResponse", "TopicAdminClient",
    "SubscriptionAdminClient", "PubsubMessage", "ProjectTopicName", "ProjectSubscriptionName",
    "TopicName", "SubscriptionName", "MessageReceiver", "AckReplyConsumer",
    "MessageBroker", "MessageBus", "EventBus", "PubSub",
    "Topic", "Consumer", "Channel", "Exchange",
    "Message"
)

/** Message-queue words beside the previous audit set. (v0.1.336 mq audit). */
internal val OBJECTIVE_C_MQ_WORDS = OBJECTIVE_C_FLAG_WORDS + setOf(
    "MQTTSession", "MQTTSessionDelegate", "MQTTMessage", "MQTTDecoder",
    "MQTTEncoder", "MQTTCFSocketTransport", "MQTTSSLSecurityPolicy", "MQTTCoreDataPersistence",
    "MQTTInMemoryPersistence", "MQTTTransport", "MQTTPersistence", "MQTTClient",
    "MQTTSessionManager", "MQTTSessionManagerDelegate", "CocoaMQTT", "CocoaMQTTDelegate",
    "CocoaMQTTMessage", "RMQConnection", "RMQChannel", "RMQQueue",
    "RMQExchange", "RMQMessage", "RMQConnectionDelegate", "KafkaProducer",
    "KafkaConsumer", "ProducerRecord", "ConsumerRecord", "PubSub",
    "Publisher", "Subscriber", "MessageBroker"
)

/** Search words beside the previous audit set. (v0.1.337 search audit). */
internal val KOTLIN_SEARCH_WORDS = KOTLIN_MQ_WORDS + setOf(
    "SearchManager", "SearchView", "SearchBar", "SearchController",
    "SearchField", "SearchTextField", "SearchDelegate", "SearchHandler",
    "SearchEngine", "SearchIndex", "SearchQuery", "SearchCriteria",
    "SearchFilter", "SearchOptions", "SearchConfig", "SearchProvider",
    "SearchService", "SearchRepository", "SearchClient", "SearchSession",
    "SearchScope", "SearchResult", "SearchResults", "SearchHit",
    "SearchHits", "SearchResponse", "SearchRequest", "SearchException",
    "SearchError", "SearchDocument", "Searchable", "SearchableItem",
    "SearchableField", "SearchableAttribute", "SearchSuggestion", "SearchSuggestions",
    "SearchCompletion", "FullTextQuery", "Analyzer", "Autocomplete",
    "Facet", "Highlight", "Query", "Term",
    "Sort", "Collector", "Scorer", "Weight",
    "Explanation", "Lookup", "IndexWriter", "IndexReader",
    "DirectoryReader", "IndexSearcher", "QueryParser", "StandardAnalyzer",
    "TokenStream", "Tokenizer", "CharFilter", "TokenFilter",
    "FSDirectory", "RAMDirectory", "ByteBuffersDirectory", "NIOFSDirectory",
    "MMapDirectory", "StringField", "StoredField", "IntField",
    "LongField", "FloatField", "DoubleField", "BinaryField",
    "SortedDocValuesField", "NumericDocValuesField", "SortedSetDocValuesField", "SortedNumericDocValuesField",
    "IndexableField", "IndexWriterConfig", "IndexReaderContext", "LeafReader",
    "LeafReaderContext", "CompositeReader", "SegmentReader", "TermQuery",
    "BooleanQuery", "PhraseQuery", "PrefixQuery", "WildcardQuery",
    "FuzzyQuery", "RegexpQuery", "RangeQuery", "TermRangeQuery",
    "NumericRangeQuery", "PointRangeQuery", "MatchAllDocsQuery", "MatchNoDocsQuery",
    "BoostQuery", "ElasticsearchClient", "RestClient", "RestHighLevelClient",
    "IndexRequest", "IndexResponse", "GetRequest", "GetResponse",
    "UpdateRequest", "DeleteRequest", "BulkRequest", "BulkResponse",
    "CountRequest", "CountResponse", "MultiSearchRequest", "MultiSearchResponse",
    "SearchScrollRequest", "ClearScrollRequest", "AnalyzeRequest", "AnalyzeResponse",
    "IndicesClient", "ClusterClient", "IngestClient", "SnapshotClient",
    "XContentBuilder", "XContentParser", "SearchSourceBuilder", "QueryBuilders",
    "MatchQueryBuilder", "TermQueryBuilder", "BoolQueryBuilder", "Rule",
    "Synonym", "ApiKey", "SecuredApiKey", "InsightsClient",
    "RecommendClient", "PersonalizationClient", "AbtestingClient", "SearchClientConfig",
    "AlgoliaException", "AlgoliaRuntimeException", "AlgoliaWaitException", "AlgoliaUnreachableHostException",
    "AlgoliaApiException", "AlgoliaInvalidAppIdException", "AlgoliaInvalidApiKeyException", "AlgoliaIndexNotFoundException",
    "AlgoliaObjectNotFoundException", "AlgoliaTooManyRequestsException", "MeiliSearch", "MeilisearchClient",
    "MeiliSearchClient", "MeiliSearchIndex", "MeiliSearchError", "MeiliSearchApiError",
    "SearchParams", "DocumentsQuery", "TaskInfo", "TaskStatus",
    "IndexStats", "SearchableAttributes", "FilterableAttributes", "SortableAttributes",
    "RankingRules", "StopWords", "Synonyms", "DistinctAttribute",
    "TypoTolerance", "FacetingSettings", "SolrClient", "HttpSolrClient",
    "CloudSolrClient", "EmbeddedSolrServer", "SolrQuery", "SolrDocument",
    "SolrDocumentList", "SolrInputDocument", "SolrInputField", "QueryResponse",
    "UpdateResponse", "SolrServerException", "SolrException", "SolrCore",
    "SolrRequest", "SolrResponse", "SearchableInfo", "SearchRecentSuggestions",
    "SearchRecentSuggestionsProvider", "SearchWidgetProvider", "AppSearchManager", "AppSearchSession",
    "AppSearchSchema", "GenericDocument", "SearchSpec", "PutDocumentsRequest",
    "GetByDocumentIdRequest", "RemoveByDocumentIdRequest", "AppSearchResult", "AppSearchBatchResult",
    "AppSearchException", "SearchSuggestionSpec", "SearchSuggestionResult", "JoinSpec",
    "SearchPredicate", "SearchProjection", "SearchSort", "SearchAggregation",
    "SearchLoadingOptions", "SearchIndexedEntity", "IndexedEntity", "DocumentElement",
    "IndexFieldReference", "MassIndexer", "SearchIndexer", "SearchMapping"
)

/** Search words beside the previous audit set. (v0.1.337 search audit). */
internal val JAVA_SEARCH_WORDS = JAVA_MQ_WORDS + setOf(
    "SearchManager", "SearchView", "SearchBar", "SearchController",
    "SearchField", "SearchTextField", "SearchDelegate", "SearchHandler",
    "SearchEngine", "SearchIndex", "SearchQuery", "SearchCriteria",
    "SearchFilter", "SearchOptions", "SearchConfig", "SearchProvider",
    "SearchService", "SearchRepository", "SearchClient", "SearchSession",
    "SearchScope", "SearchResult", "SearchResults", "SearchHit",
    "SearchHits", "SearchResponse", "SearchRequest", "SearchException",
    "SearchError", "SearchDocument", "Searchable", "SearchableItem",
    "SearchableField", "SearchableAttribute", "SearchSuggestion", "SearchSuggestions",
    "SearchCompletion", "FullTextQuery", "Analyzer", "Autocomplete",
    "Facet", "Highlight", "Query", "Term",
    "Sort", "Collector", "Scorer", "Weight",
    "Explanation", "Lookup", "IndexWriter", "IndexReader",
    "DirectoryReader", "IndexSearcher", "QueryParser", "StandardAnalyzer",
    "TokenStream", "Tokenizer", "CharFilter", "TokenFilter",
    "FSDirectory", "RAMDirectory", "ByteBuffersDirectory", "NIOFSDirectory",
    "MMapDirectory", "TextField", "StringField", "StoredField",
    "IntField", "LongField", "FloatField", "DoubleField",
    "BinaryField", "SortedDocValuesField", "NumericDocValuesField", "SortedSetDocValuesField",
    "SortedNumericDocValuesField", "IndexableField", "IndexWriterConfig", "IndexReaderContext",
    "LeafReader", "LeafReaderContext", "CompositeReader", "SegmentReader",
    "TermQuery", "BooleanQuery", "PhraseQuery", "PrefixQuery",
    "WildcardQuery", "FuzzyQuery", "RegexpQuery", "RangeQuery",
    "TermRangeQuery", "NumericRangeQuery", "PointRangeQuery", "MatchAllDocsQuery",
    "MatchNoDocsQuery", "BoostQuery", "ElasticsearchClient", "RestClient",
    "RestHighLevelClient", "IndexRequest", "IndexResponse", "GetRequest",
    "GetResponse", "UpdateRequest", "DeleteRequest", "BulkRequest",
    "BulkResponse", "CountRequest", "CountResponse", "MultiSearchRequest",
    "MultiSearchResponse", "SearchScrollRequest", "ClearScrollRequest", "AnalyzeRequest",
    "AnalyzeResponse", "IndicesClient", "ClusterClient", "IngestClient",
    "SnapshotClient", "XContentBuilder", "XContentParser", "SearchSourceBuilder",
    "QueryBuilders", "MatchQueryBuilder", "TermQueryBuilder", "BoolQueryBuilder",
    "Rule", "Synonym", "ApiKey", "SecuredApiKey",
    "InsightsClient", "RecommendClient", "PersonalizationClient", "AbtestingClient",
    "SearchClientConfig", "AlgoliaException", "AlgoliaRuntimeException", "AlgoliaWaitException",
    "AlgoliaUnreachableHostException", "AlgoliaApiException", "AlgoliaInvalidAppIdException", "AlgoliaInvalidApiKeyException",
    "AlgoliaIndexNotFoundException", "AlgoliaObjectNotFoundException", "AlgoliaTooManyRequestsException", "MeiliSearch",
    "MeilisearchClient", "MeiliSearchClient", "MeiliSearchIndex", "MeiliSearchError",
    "MeiliSearchApiError", "SearchParams", "DocumentsQuery", "TaskInfo",
    "TaskStatus", "IndexStats", "SearchableAttributes", "FilterableAttributes",
    "SortableAttributes", "RankingRules", "StopWords", "Synonyms",
    "DistinctAttribute", "TypoTolerance", "FacetingSettings", "SolrClient",
    "HttpSolrClient", "CloudSolrClient", "EmbeddedSolrServer", "SolrQuery",
    "SolrDocument", "SolrDocumentList", "SolrInputDocument", "SolrInputField",
    "QueryResponse", "UpdateResponse", "SolrServerException", "SolrException",
    "SolrCore", "SolrRequest", "SolrResponse", "SearchableInfo",
    "SearchRecentSuggestions", "SearchRecentSuggestionsProvider", "SearchWidgetProvider", "AppSearchManager",
    "AppSearchSession", "AppSearchSchema", "GenericDocument", "SearchSpec",
    "PutDocumentsRequest", "GetByDocumentIdRequest", "RemoveByDocumentIdRequest", "AppSearchResult",
    "AppSearchBatchResult", "AppSearchException", "SearchSuggestionSpec", "SearchSuggestionResult",
    "JoinSpec", "SearchPredicate", "SearchProjection", "SearchSort",
    "SearchAggregation", "SearchLoadingOptions", "SearchIndexedEntity", "IndexedEntity",
    "DocumentElement", "IndexFieldReference", "MassIndexer", "SearchIndexer",
    "SearchMapping"
)

/** Search words beside the previous audit set. (v0.1.337 search audit). */
internal val JAVASCRIPT_SEARCH_WORDS = JAVASCRIPT_MQ_WORDS + setOf(
    "SearchManager", "SearchView", "SearchBar", "SearchController",
    "SearchField", "SearchTextField", "SearchDelegate", "SearchHandler",
    "SearchEngine", "SearchIndex", "SearchQuery", "SearchCriteria",
    "SearchFilter", "SearchOptions", "SearchConfig", "SearchContext",
    "SearchProvider", "SearchService", "SearchRepository", "SearchClient",
    "SearchSession", "SearchScope", "SearchResult", "SearchResults",
    "SearchHit", "SearchHits", "SearchResponse", "SearchRequest",
    "SearchException", "SearchError", "SearchDocument", "Searchable",
    "SearchableItem", "SearchableField", "SearchableAttribute", "SearchSuggestion",
    "SearchSuggestions", "SearchCompletion", "FullTextQuery", "Analyzer",
    "Autocomplete", "Facet", "Highlight", "Query",
    "Term", "Field", "Sort", "Collector",
    "Scorer", "Weight", "Explanation", "Lookup",
    "Rule", "Synonym", "ApiKey", "SecuredApiKey",
    "InsightsClient", "RecommendClient", "PersonalizationClient", "AnalyticsClient",
    "AbtestingClient", "SearchClientConfig", "AlgoliaException", "AlgoliaRuntimeException",
    "AlgoliaWaitException", "AlgoliaUnreachableHostException", "AlgoliaApiException", "AlgoliaInvalidAppIdException",
    "AlgoliaInvalidApiKeyException", "AlgoliaIndexNotFoundException", "AlgoliaObjectNotFoundException", "AlgoliaTooManyRequestsException",
    "MeiliSearch", "MeilisearchClient", "MeiliSearchClient", "MeiliSearchIndex",
    "MeiliSearchError", "MeiliSearchApiError", "SearchParams", "DocumentsQuery",
    "TaskInfo", "TaskStatus", "IndexStats", "SearchableAttributes",
    "FilterableAttributes", "SortableAttributes", "RankingRules", "StopWords",
    "Synonyms", "DistinctAttribute", "TypoTolerance", "FacetingSettings",
    "InstantSearch", "InstantSearchOptions", "SearchBox", "SearchBoxWidget",
    "Hits", "HitsWidget", "RefinementList", "Menu",
    "HierarchicalMenu", "Pagination", "Configure", "ClearRefinements",
    "CurrentRefinements", "SortBy", "Stats", "HitsPerPage",
    "RangeInput", "RangeSlider", "RatingMenu", "ToggleRefinement",
    "Panel", "GeoSearch", "VoiceSearch", "AutocompleteOptions",
    "AutocompleteState", "AutocompleteSource", "BaseItem", "GetSourcesParams",
    "OnStateChangeParams", "AutocompleteApi", "AutocompletePlugin", "AutocompleteEnvironment",
    "AutocompleteContext", "AutocompleteCollection", "Algoliasearch", "AlgoliaSearchOptions",
    "HighlightResult", "SnippetResult", "QueryRules", "Transport",
    "TransportOptions", "ApiResponse", "ApiError", "ElasticsearchClientError",
    "ConnectionPool", "ClusterConnectionPool", "CloudConnectionPool", "Serializer",
    "BaseConnectionPool", "BaseConnection", "SniffingTransport", "UndiciConnection",
    "HttpConnection", "Fuse", "FuseOptions", "FuseResult",
    "MiniSearch", "Orama", "Builder", "Pipeline",
    "FlexSearch", "JsSearch"
)

/** Search words beside the previous audit set. (v0.1.337 search audit). */
internal val SWIFT_SEARCH_WORDS = SWIFT_MQ_WORDS + setOf(
    "SearchManager", "SearchView", "SearchBar", "SearchController",
    "SearchField", "SearchTextField", "SearchDelegate", "SearchHandler",
    "SearchEngine", "SearchIndex", "SearchQuery", "SearchCriteria",
    "SearchFilter", "SearchOptions", "SearchConfig", "SearchContext",
    "SearchProvider", "SearchService", "SearchRepository", "SearchClient",
    "SearchSession", "SearchScope", "SearchResult", "SearchResults",
    "SearchHit", "SearchHits", "SearchResponse", "SearchRequest",
    "SearchException", "SearchError", "SearchDocument", "Searchable",
    "SearchableItem", "SearchableField", "SearchableAttribute", "SearchSuggestion",
    "SearchSuggestions", "SearchCompletion", "FullTextQuery", "Analyzer",
    "Autocomplete", "Facet", "Highlight", "Query",
    "Term", "Document", "Field", "Sort",
    "Collector", "Scorer", "Weight", "Explanation",
    "Lookup", "Rule", "Synonym", "ApiKey",
    "SecuredApiKey", "InsightsClient", "RecommendClient", "PersonalizationClient",
    "AnalyticsClient", "AbtestingClient", "SearchClientConfig", "AlgoliaException",
    "AlgoliaRuntimeException", "AlgoliaWaitException", "AlgoliaUnreachableHostException", "AlgoliaApiException",
    "AlgoliaInvalidAppIdException", "AlgoliaInvalidApiKeyException", "AlgoliaIndexNotFoundException", "AlgoliaObjectNotFoundException",
    "AlgoliaTooManyRequestsException", "MeiliSearch", "MeilisearchClient", "MeiliSearchClient",
    "MeiliSearchIndex", "MeiliSearchError", "MeiliSearchApiError", "SearchParams",
    "DocumentsQuery", "TaskInfo", "TaskStatus", "IndexStats",
    "SearchableAttributes", "FilterableAttributes", "SortableAttributes", "RankingRules",
    "StopWords", "Synonyms", "DistinctAttribute", "TypoTolerance",
    "FacetingSettings", "CSSearchableIndex", "CSSearchQuery", "CSSearchQueryContext",
    "CSLocalizedString", "CSIndexExtensionRequestHandler", "CSSearchableIndexDelegate", "CSSearchableIndexError",
    "CSSearchableIndexErrorCode", "NSMetadataQuery", "NSMetadataItem", "NSMetadataQueryAttributeValueTuple",
    "NSMetadataQueryResultGroup", "NSMetadataQueryDelegate", "NSSearchField", "NSSearchFieldCell",
    "NSSearchToolbarItem", "UISearchBar", "UISearchBarDelegate", "UISearchController",
    "UISearchControllerDelegate", "UISearchResultsUpdating", "UISearchContainerViewController", "UISearchTextField",
    "UISearchToken", "UISearchSuggestion"
)

/** Search words beside the previous audit set. (v0.1.337 search audit). */
internal val DART_SEARCH_WORDS = DART_MQ_WORDS + setOf(
    "SearchManager", "SearchView", "SearchBar", "SearchController",
    "SearchField", "SearchTextField", "SearchDelegate", "SearchHandler",
    "SearchEngine", "SearchIndex", "SearchQuery", "SearchCriteria",
    "SearchFilter", "SearchOptions", "SearchConfig", "SearchContext",
    "SearchProvider", "SearchService", "SearchRepository", "SearchClient",
    "SearchSession", "SearchScope", "SearchResult", "SearchResults",
    "SearchHit", "SearchHits", "SearchResponse", "SearchRequest",
    "SearchException", "SearchError", "SearchDocument", "Searchable",
    "SearchableItem", "SearchableField", "SearchableAttribute", "SearchSuggestion",
    "SearchSuggestions", "SearchCompletion", "FullTextQuery", "Analyzer",
    "Autocomplete", "Facet", "Highlight", "Query",
    "Term", "Document", "Field", "Sort",
    "Collector", "Scorer", "Weight", "Explanation",
    "Lookup", "Rule", "Synonym", "ApiKey",
    "SecuredApiKey", "InsightsClient", "RecommendClient", "PersonalizationClient",
    "AnalyticsClient", "AbtestingClient", "SearchClientConfig", "AlgoliaException",
    "AlgoliaRuntimeException", "AlgoliaWaitException", "AlgoliaUnreachableHostException", "AlgoliaApiException",
    "AlgoliaInvalidAppIdException", "AlgoliaInvalidApiKeyException", "AlgoliaIndexNotFoundException", "AlgoliaObjectNotFoundException",
    "AlgoliaTooManyRequestsException", "MeiliSearch", "MeilisearchClient", "MeiliSearchClient",
    "MeiliSearchIndex", "MeiliSearchError", "MeiliSearchApiError", "SearchParams",
    "DocumentsQuery", "TaskInfo", "TaskStatus", "IndexStats",
    "SearchableAttributes", "FilterableAttributes", "SortableAttributes", "RankingRules",
    "StopWords", "Synonyms", "DistinctAttribute", "TypoTolerance",
    "FacetingSettings", "SearchAnchor", "RawAutocomplete", "AutocompleteFieldViewBuilder",
    "AutocompleteOptionsBuilder", "AutocompleteOnSelected", "AutocompleteOption", "AutocompleteOptions",
    "AutocompleteState", "AutocompleteSource", "BaseItem", "GetSourcesParams",
    "OnStateChangeParams", "AutocompleteApi", "AutocompletePlugin", "AutocompleteEnvironment",
    "AutocompleteContext", "AutocompleteCollection", "AlgoliaIndex", "AlgoliaQuery",
    "AlgoliaObjectSnapshot", "AlgoliaQuerySnapshot", "AlgoliaSearchResponse", "AlgoliaHit",
    "AlgoliaFacetHit", "AlgoliaIndexSettings", "AlgoliaRule", "AlgoliaSynonym",
    "AlgoliaApiKey", "AlgoliaSecuredApiKey", "AlgoliaInsightsClient", "AlgoliaRecommendClient",
    "AlgoliaPersonalizationClient", "AlgoliaAnalyticsClient", "AlgoliaAbtestingClient", "InstantSearch",
    "InstantSearchOptions", "SearchBox", "Hits", "RefinementList",
    "Menu", "HierarchicalMenu", "Pagination", "Configure",
    "ClearRefinements", "CurrentRefinements", "SortBy", "Stats"
)

/** Search words beside the previous audit set. (v0.1.337 search audit). */
internal val SCALA_SEARCH_WORDS = SCALA_MQ_WORDS + setOf(
    "SearchManager", "SearchView", "SearchBar", "SearchController",
    "SearchField", "SearchTextField", "SearchDelegate", "SearchHandler",
    "SearchEngine", "SearchIndex", "SearchQuery", "SearchCriteria",
    "SearchFilter", "SearchOptions", "SearchConfig", "SearchProvider",
    "SearchService", "SearchRepository", "SearchClient", "SearchSession",
    "SearchScope", "SearchResult", "SearchResults", "SearchHit",
    "SearchHits", "SearchResponse", "SearchRequest", "SearchException",
    "SearchError", "SearchDocument", "Searchable", "SearchableItem",
    "SearchableField", "SearchableAttribute", "SearchSuggestion", "SearchSuggestions",
    "SearchCompletion", "FullTextQuery", "Analyzer", "Autocomplete",
    "Facet", "Highlight", "Query", "Term",
    "Sort", "Collector", "Scorer", "Weight",
    "Explanation", "Lookup", "IndexWriter", "IndexReader",
    "DirectoryReader", "IndexSearcher", "QueryParser", "StandardAnalyzer",
    "TokenStream", "Tokenizer", "CharFilter", "TokenFilter",
    "FSDirectory", "RAMDirectory", "ByteBuffersDirectory", "NIOFSDirectory",
    "MMapDirectory", "StringField", "StoredField", "IntField",
    "LongField", "FloatField", "DoubleField", "BinaryField",
    "SortedDocValuesField", "NumericDocValuesField", "SortedSetDocValuesField", "SortedNumericDocValuesField",
    "IndexableField", "IndexWriterConfig", "IndexReaderContext", "LeafReader",
    "LeafReaderContext", "CompositeReader", "SegmentReader", "TermQuery",
    "BooleanQuery", "PhraseQuery", "PrefixQuery", "WildcardQuery",
    "FuzzyQuery", "RegexpQuery", "RangeQuery", "TermRangeQuery",
    "NumericRangeQuery", "PointRangeQuery", "MatchAllDocsQuery", "MatchNoDocsQuery",
    "BoostQuery", "ElasticsearchClient", "RestClient", "RestHighLevelClient",
    "IndexRequest", "IndexResponse", "GetRequest", "GetResponse",
    "UpdateRequest", "DeleteRequest", "BulkRequest", "BulkResponse",
    "CountRequest", "CountResponse", "MultiSearchRequest", "MultiSearchResponse",
    "SearchScrollRequest", "ClearScrollRequest", "AnalyzeRequest", "AnalyzeResponse",
    "IndicesClient", "ClusterClient", "IngestClient", "SnapshotClient",
    "XContentBuilder", "XContentParser", "SearchSourceBuilder", "QueryBuilders",
    "MatchQueryBuilder", "TermQueryBuilder", "BoolQueryBuilder", "Rule",
    "Synonym", "ApiKey", "SecuredApiKey", "InsightsClient",
    "RecommendClient", "PersonalizationClient", "AbtestingClient", "SearchClientConfig",
    "AlgoliaException", "AlgoliaRuntimeException", "AlgoliaWaitException", "AlgoliaUnreachableHostException",
    "AlgoliaApiException", "AlgoliaInvalidAppIdException", "AlgoliaInvalidApiKeyException", "AlgoliaIndexNotFoundException",
    "AlgoliaObjectNotFoundException", "AlgoliaTooManyRequestsException", "MeiliSearch", "MeilisearchClient",
    "MeiliSearchClient", "MeiliSearchIndex", "MeiliSearchError", "MeiliSearchApiError",
    "SearchParams", "DocumentsQuery", "TaskInfo", "TaskStatus",
    "IndexStats", "SearchableAttributes", "FilterableAttributes", "SortableAttributes",
    "RankingRules", "StopWords", "Synonyms", "DistinctAttribute",
    "TypoTolerance", "FacetingSettings", "SolrClient", "HttpSolrClient",
    "CloudSolrClient", "EmbeddedSolrServer", "SolrQuery", "SolrDocument",
    "SolrDocumentList", "SolrInputDocument", "SolrInputField", "QueryResponse",
    "UpdateResponse", "SolrServerException", "SolrException", "SolrCore",
    "SolrRequest", "SolrResponse", "SearchableInfo", "SearchRecentSuggestions",
    "SearchRecentSuggestionsProvider", "SearchWidgetProvider", "AppSearchManager", "AppSearchSession",
    "AppSearchSchema", "GenericDocument", "SearchSpec", "PutDocumentsRequest",
    "GetByDocumentIdRequest", "RemoveByDocumentIdRequest", "AppSearchResult", "AppSearchBatchResult",
    "AppSearchException", "SearchSuggestionSpec", "SearchSuggestionResult", "JoinSpec",
    "SearchPredicate", "SearchProjection", "SearchSort", "SearchAggregation",
    "SearchLoadingOptions", "SearchIndexedEntity", "IndexedEntity", "DocumentElement",
    "IndexFieldReference", "MassIndexer", "SearchIndexer", "SearchMapping"
)

/** Search words beside the previous audit set. (v0.1.337 search audit). */
internal val CSHARP_SEARCH_WORDS = CSHARP_MQ_WORDS + setOf(
    "SearchManager", "SearchView", "SearchBar", "SearchController",
    "SearchField", "SearchTextField", "SearchDelegate", "SearchHandler",
    "SearchEngine", "SearchIndex", "SearchQuery", "SearchCriteria",
    "SearchFilter", "SearchOptions", "SearchConfig", "SearchContext",
    "SearchProvider", "SearchService", "SearchRepository", "SearchClient",
    "SearchSession", "SearchScope", "SearchResult", "SearchResults",
    "SearchHit", "SearchHits", "SearchResponse", "SearchRequest",
    "SearchException", "SearchError", "SearchDocument", "Searchable",
    "SearchableItem", "SearchableField", "SearchableAttribute", "SearchSuggestion",
    "SearchSuggestions", "SearchCompletion", "FullTextQuery", "Analyzer",
    "Autocomplete", "Facet", "Highlight", "Query",
    "Term", "Document", "Field", "Collector",
    "Scorer", "Weight", "Explanation", "Lookup",
    "IndexWriter", "IndexReader", "DirectoryReader", "IndexSearcher",
    "QueryParser", "StandardAnalyzer", "TokenStream", "Tokenizer",
    "CharFilter", "TokenFilter", "FSDirectory", "RAMDirectory",
    "ByteBuffersDirectory", "NIOFSDirectory", "MMapDirectory", "TextField",
    "StringField", "StoredField", "IntField", "LongField",
    "FloatField", "DoubleField", "BinaryField", "SortedDocValuesField",
    "NumericDocValuesField", "SortedSetDocValuesField", "SortedNumericDocValuesField", "IndexableField",
    "IndexWriterConfig", "IndexReaderContext", "LeafReader", "LeafReaderContext",
    "CompositeReader", "SegmentReader", "TermQuery", "BooleanQuery",
    "PhraseQuery", "PrefixQuery", "WildcardQuery", "FuzzyQuery",
    "RegexpQuery", "RangeQuery", "TermRangeQuery", "NumericRangeQuery",
    "PointRangeQuery", "MatchAllDocsQuery", "MatchNoDocsQuery", "BoostQuery",
    "ElasticsearchClient", "RestClient", "RestHighLevelClient", "IndexRequest",
    "IndexResponse", "GetRequest", "GetResponse", "UpdateRequest",
    "DeleteRequest", "BulkRequest", "BulkResponse", "CountRequest",
    "CountResponse", "MultiSearchRequest", "MultiSearchResponse", "SearchScrollRequest",
    "ClearScrollRequest", "AnalyzeRequest", "AnalyzeResponse", "IndicesClient",
    "ClusterClient", "IngestClient", "SnapshotClient", "XContentBuilder",
    "XContentParser", "SearchSourceBuilder", "QueryBuilders", "MatchQueryBuilder",
    "TermQueryBuilder", "BoolQueryBuilder", "Rule", "Synonym",
    "ApiKey", "SecuredApiKey", "InsightsClient", "RecommendClient",
    "PersonalizationClient", "AbtestingClient", "SearchClientConfig", "AlgoliaException",
    "AlgoliaRuntimeException", "AlgoliaWaitException", "AlgoliaUnreachableHostException", "AlgoliaApiException",
    "AlgoliaInvalidAppIdException", "AlgoliaInvalidApiKeyException", "AlgoliaIndexNotFoundException", "AlgoliaObjectNotFoundException",
    "AlgoliaTooManyRequestsException", "MeiliSearch", "MeilisearchClient", "MeiliSearchClient",
    "MeiliSearchIndex", "MeiliSearchError", "MeiliSearchApiError", "SearchParams",
    "DocumentsQuery", "TaskInfo", "TaskStatus", "IndexStats",
    "SearchableAttributes", "FilterableAttributes", "SortableAttributes", "RankingRules",
    "StopWords", "Synonyms", "DistinctAttribute", "TypoTolerance",
    "FacetingSettings", "SolrClient", "HttpSolrClient", "CloudSolrClient",
    "EmbeddedSolrServer", "SolrQuery", "SolrDocument", "SolrDocumentList",
    "SolrInputDocument", "SolrInputField"
)

/** Search words beside the previous audit set. (v0.1.337 search audit). */
internal val GROOVY_SEARCH_WORDS = GROOVY_MQ_WORDS + setOf(
    "SearchManager", "SearchView", "SearchBar", "SearchController",
    "SearchField", "SearchTextField", "SearchDelegate", "SearchHandler",
    "SearchEngine", "SearchIndex", "SearchQuery", "SearchCriteria",
    "SearchFilter", "SearchOptions", "SearchConfig", "SearchProvider",
    "SearchService", "SearchRepository", "SearchClient", "SearchSession",
    "SearchScope", "SearchResult", "SearchResults", "SearchHit",
    "SearchHits", "SearchResponse", "SearchRequest", "SearchException",
    "SearchError", "SearchDocument", "Searchable", "SearchableItem",
    "SearchableField", "SearchableAttribute", "SearchSuggestion", "SearchSuggestions",
    "SearchCompletion", "FullTextQuery", "Analyzer", "Autocomplete",
    "Facet", "Highlight", "Query", "Term",
    "Sort", "Collector", "Scorer", "Weight",
    "Explanation", "Lookup", "IndexWriter", "IndexReader",
    "DirectoryReader", "IndexSearcher", "QueryParser", "StandardAnalyzer",
    "TokenStream", "Tokenizer", "CharFilter", "TokenFilter",
    "FSDirectory", "RAMDirectory", "ByteBuffersDirectory", "NIOFSDirectory",
    "MMapDirectory", "TextField", "StringField", "StoredField",
    "IntField", "LongField", "FloatField", "DoubleField",
    "BinaryField", "SortedDocValuesField", "NumericDocValuesField", "SortedSetDocValuesField",
    "SortedNumericDocValuesField", "IndexableField", "IndexWriterConfig", "IndexReaderContext",
    "LeafReader", "LeafReaderContext", "CompositeReader", "SegmentReader",
    "TermQuery", "BooleanQuery", "PhraseQuery", "PrefixQuery",
    "WildcardQuery", "FuzzyQuery", "RegexpQuery", "RangeQuery",
    "TermRangeQuery", "NumericRangeQuery", "PointRangeQuery", "MatchAllDocsQuery",
    "MatchNoDocsQuery", "BoostQuery", "ElasticsearchClient", "RestClient",
    "RestHighLevelClient", "IndexRequest", "IndexResponse", "GetRequest",
    "GetResponse", "UpdateRequest", "DeleteRequest", "BulkRequest",
    "BulkResponse", "CountRequest", "CountResponse", "MultiSearchRequest",
    "MultiSearchResponse", "SearchScrollRequest", "ClearScrollRequest", "AnalyzeRequest",
    "AnalyzeResponse", "IndicesClient", "ClusterClient", "IngestClient",
    "SnapshotClient", "XContentBuilder", "XContentParser", "SearchSourceBuilder",
    "QueryBuilders", "MatchQueryBuilder", "TermQueryBuilder", "BoolQueryBuilder",
    "Rule", "Synonym", "ApiKey", "SecuredApiKey",
    "InsightsClient", "RecommendClient", "PersonalizationClient", "AbtestingClient",
    "SearchClientConfig", "AlgoliaException", "AlgoliaRuntimeException", "AlgoliaWaitException",
    "AlgoliaUnreachableHostException", "AlgoliaApiException", "AlgoliaInvalidAppIdException", "AlgoliaInvalidApiKeyException",
    "AlgoliaIndexNotFoundException", "AlgoliaObjectNotFoundException", "AlgoliaTooManyRequestsException", "MeiliSearch",
    "MeilisearchClient", "MeiliSearchClient", "MeiliSearchIndex", "MeiliSearchError",
    "MeiliSearchApiError", "SearchParams", "DocumentsQuery", "TaskInfo",
    "TaskStatus", "IndexStats", "SearchableAttributes", "FilterableAttributes",
    "SortableAttributes", "RankingRules", "StopWords", "Synonyms",
    "DistinctAttribute", "TypoTolerance", "FacetingSettings", "SolrClient",
    "HttpSolrClient", "CloudSolrClient", "EmbeddedSolrServer", "SolrQuery",
    "SolrDocument", "SolrDocumentList", "SolrInputDocument", "SolrInputField",
    "QueryResponse", "UpdateResponse", "SolrServerException", "SolrException",
    "SolrCore", "SolrRequest", "SolrResponse", "SearchableInfo",
    "SearchRecentSuggestions", "SearchRecentSuggestionsProvider", "SearchWidgetProvider", "AppSearchManager",
    "AppSearchSession", "AppSearchSchema", "GenericDocument", "SearchSpec",
    "PutDocumentsRequest", "GetByDocumentIdRequest", "RemoveByDocumentIdRequest", "AppSearchResult",
    "AppSearchBatchResult", "AppSearchException", "SearchSuggestionSpec", "SearchSuggestionResult",
    "JoinSpec", "SearchPredicate", "SearchProjection", "SearchSort",
    "SearchAggregation", "SearchLoadingOptions", "SearchIndexedEntity", "IndexedEntity",
    "DocumentElement", "IndexFieldReference", "MassIndexer", "SearchIndexer",
    "SearchMapping"
)

/** Search words beside the previous audit set. (v0.1.337 search audit). */
internal val OBJECTIVE_C_SEARCH_WORDS = OBJECTIVE_C_MQ_WORDS + setOf(
    "SearchManager", "SearchView", "SearchBar", "SearchController",
    "SearchField", "SearchTextField", "SearchDelegate", "SearchHandler",
    "SearchEngine", "SearchIndex", "SearchQuery", "SearchCriteria",
    "SearchFilter", "SearchOptions", "SearchConfig", "SearchContext",
    "SearchProvider", "SearchService", "SearchRepository", "SearchClient",
    "SearchSession", "SearchScope", "SearchResult", "SearchResults",
    "SearchHit", "SearchHits", "SearchResponse", "SearchRequest",
    "SearchException", "SearchError", "SearchDocument", "Searchable",
    "SearchableItem", "SearchableField", "SearchableAttribute", "SearchSuggestion",
    "SearchSuggestions", "SearchCompletion", "FullTextQuery", "Analyzer",
    "Autocomplete", "Facet", "Highlight", "Query",
    "Term", "Document", "Field", "Sort",
    "Collector", "Scorer", "Weight", "Explanation",
    "Lookup", "Rule", "Synonym", "ApiKey",
    "SecuredApiKey", "InsightsClient", "RecommendClient", "PersonalizationClient",
    "AnalyticsClient", "AbtestingClient", "SearchClientConfig", "AlgoliaException",
    "AlgoliaRuntimeException", "AlgoliaWaitException", "AlgoliaUnreachableHostException", "AlgoliaApiException",
    "AlgoliaInvalidAppIdException", "AlgoliaInvalidApiKeyException", "AlgoliaIndexNotFoundException", "AlgoliaObjectNotFoundException",
    "AlgoliaTooManyRequestsException", "MeiliSearch", "MeilisearchClient", "MeiliSearchClient",
    "MeiliSearchIndex", "MeiliSearchError", "MeiliSearchApiError", "SearchParams",
    "DocumentsQuery", "TaskInfo", "TaskStatus", "IndexStats",
    "SearchableAttributes", "FilterableAttributes", "SortableAttributes", "RankingRules",
    "StopWords", "Synonyms", "DistinctAttribute", "TypoTolerance",
    "FacetingSettings", "CSSearchableIndex", "CSSearchQuery", "CSSearchQueryContext",
    "CSLocalizedString", "CSIndexExtensionRequestHandler", "CSSearchableIndexDelegate", "CSSearchableIndexError",
    "CSSearchableIndexErrorCode", "NSMetadataQuery", "NSMetadataItem", "NSMetadataQueryAttributeValueTuple",
    "NSMetadataQueryResultGroup", "NSMetadataQueryDelegate", "NSSearchField", "NSSearchFieldCell",
    "NSSearchToolbarItem", "UISearchBar", "UISearchBarDelegate", "UISearchController",
    "UISearchControllerDelegate", "UISearchResultsUpdating", "UISearchContainerViewController", "UISearchTextField",
    "UISearchToken", "UISearchSuggestion", "SearchToken", "SearchTokens",
    "SearchScopes", "SearchBarDelegate"
)
