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
