package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguagePermTest: permission audit tests in
 * v0.1.331 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguagePermTest {

    @Test
    fun perm331KotlinJavaJsSwift() {
        // v0.1.331 perm audit: Kotlin PermissionChecker and AppOpsManager, Java AppOpsManager, JS PermissionStatus and PermissionDescriptor, Swift CLAuthorizationStatus and PHPhotoLibrary dye; AppPerm and CoreLocation stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "ActivityResultLauncher", "val", "RequestPermission", "val", "RequestMultiplePermissions", "val", "ActivityResult", "val", "ActivityResultContract", "val", "ActivityResultCallback", "val", "ContextCompat", "val", "PackageManager", "val", "Manifest", "val", "PermissionChecker", "val", "AppOpsManager", "val", "AppOpsManagerCompat", "val", "PermissionManager", "val", "PermissionInfo", "val", "PermissionGroupInfo", "val", "Permission", "val", "Permissions", "val", "PermissionCollection", "val", "BasicPermission", "val", "AllPermission", "val", "FilePermission", "val", "SocketPermission", "val", "NetPermission", "val", "ReflectPermission", "val", "RuntimePermission", "val", "SecurityPermission", "val", "PropertyPermission", "val", "SerializablePermission", "val", "SQLPermission", "val", "AudioPermission", "val", "AuthPermission", "val", "DelegationPermission", "val", "AWTPermission", "val", "AccessController", "val", "ProtectionDomain", "val", "PermissionEvaluator", "val", "GrantedAuthority", "val", "SimpleGrantedAuthority", "val", "WildcardPermission", "val", "PermissionToken", "val", "PermissionListener", "val", "MultiplePermissionsListener", "val", "PermissionDeniedResponse", "val", "PermissionGrantedResponse", "val", "PermissionRequest", "val", "MultiplePermissionsReport", "val", "EasyPermissions", "val", "PermissionCallbacks", "val", "RationaleCallbacks", "val", "AppSettingsDialog", "val", "NeedsPermission", "val", "OnShowRationale", "val", "OnPermissionDenied", "val", "OnNeverAskAgain", "val", "RuntimePermissions", "val", "Dexter", "val", "PermissionState", "val", "MultiplePermissionsState", "val", "PermissionStatus", "val", "ExperimentalPermissionsApi", "val", "OnRequestPermissionsResultCallback", "val", "ActivityCompat", "val", "PermissionCompat", "val", "PermissionGroup", "val", "PermissionGroups", "val", "OpEntry", "val", "PackageOps", "val", "PermissionCallback", "val", "PermissionResult", "val", "PermissionDeniedException", "val", "PermissionException", "val", "PermissionRationale", "val", "PermissionHandler", "val", "PermissionControllerManager", "val", "RoleManager", "val", "PermissionAttribution", "val", "AttributionSource", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: ActivityResultLauncher = x; val a1: RequestPermission = x; val a2: RequestMultiplePermissions = x; val a3: ActivityResult = x; val a4: ActivityResultContract = x; val a5: ActivityResultCallback = x; val a6: ContextCompat = x; val a7: PackageManager = x; val a8: Manifest = x; val a9: PermissionChecker = x; val a10: AppOpsManager = x; val a11: AppOpsManagerCompat = x; val a12: PermissionManager = x; val a13: PermissionInfo = x; val a14: PermissionGroupInfo = x; val a15: Permission = x; val a16: Permissions = x; val a17: PermissionCollection = x; val a18: BasicPermission = x; val a19: AllPermission = x; val a20: FilePermission = x; val a21: SocketPermission = x; val a22: NetPermission = x; val a23: ReflectPermission = x; val a24: RuntimePermission = x; val a25: SecurityPermission = x; val a26: PropertyPermission = x; val a27: SerializablePermission = x; val a28: SQLPermission = x; val a29: AudioPermission = x; val a30: AuthPermission = x; val a31: DelegationPermission = x; val a32: AWTPermission = x; val a33: AccessController = x; val a34: ProtectionDomain = x; val a35: PermissionEvaluator = x; val a36: GrantedAuthority = x; val a37: SimpleGrantedAuthority = x; val a38: WildcardPermission = x; val a39: PermissionToken = x; val a40: PermissionListener = x; val a41: MultiplePermissionsListener = x; val a42: PermissionDeniedResponse = x; val a43: PermissionGrantedResponse = x; val a44: PermissionRequest = x; val a45: MultiplePermissionsReport = x; val a46: EasyPermissions = x; val a47: PermissionCallbacks = x; val a48: RationaleCallbacks = x; val a49: AppSettingsDialog = x; val a50: NeedsPermission = x; val a51: OnShowRationale = x; val a52: OnPermissionDenied = x; val a53: OnNeverAskAgain = x; val a54: RuntimePermissions = x; val a55: Dexter = x; val a56: PermissionState = x; val a57: MultiplePermissionsState = x; val a58: PermissionStatus = x; val a59: ExperimentalPermissionsApi = x; val a60: OnRequestPermissionsResultCallback = x; val a61: ActivityCompat = x; val a62: PermissionCompat = x; val a63: PermissionGroup = x; val a64: PermissionGroups = x; val a65: OpEntry = x; val a66: PackageOps = x; val a67: PermissionCallback = x; val a68: PermissionResult = x; val a69: PermissionDeniedException = x; val a70: PermissionException = x; val a71: PermissionRationale = x; val a72: PermissionHandler = x; val a73: PermissionControllerManager = x; val a74: RoleManager = x; val a75: PermissionAttribution = x; val a76: AttributionSource = x; val a77: AppPerm = x; val a78: android = x; val a79: androidx = x; val a80: permission = x; val a81: permissions = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ActivityResultLauncher = x; val a1: RequestPermission = x; val a2: RequestMultiplePermissions = x; val a3: ActivityResult = x; val a4: ActivityResultContract = x; val a5: ActivityResultCallback = x; val a6: ContextCompat = x; val a7: PackageManager = x; val a8: Manifest = x; val a9: PermissionChecker = x; val a10: AppOpsManager = x; val a11: AppOpsManagerCompat = x; val a12: PermissionManager = x; val a13: PermissionInfo = x; val a14: PermissionGroupInfo = x; val a15: Permission = x; val a16: Permissions = x; val a17: PermissionCollection = x; val a18: BasicPermission = x; val a19: AllPermission = x; val a20: FilePermission = x; val a21: SocketPermission = x; val a22: NetPermission = x; val a23: ReflectPermission = x; val a24: RuntimePermission = x; val a25: SecurityPermission = x; val a26: PropertyPermission = x; val a27: SerializablePermission = x; val a28: SQLPermission = x; val a29: AudioPermission = x; val a30: AuthPermission = x; val a31: DelegationPermission = x; val a32: AWTPermission = x; val a33: AccessController = x; val a34: ProtectionDomain = x; val a35: PermissionEvaluator = x; val a36: GrantedAuthority = x; val a37: SimpleGrantedAuthority = x; val a38: WildcardPermission = x; val a39: PermissionToken = x; val a40: PermissionListener = x; val a41: MultiplePermissionsListener = x; val a42: PermissionDeniedResponse = x; val a43: PermissionGrantedResponse = x; val a44: PermissionRequest = x; val a45: MultiplePermissionsReport = x; val a46: EasyPermissions = x; val a47: PermissionCallbacks = x; val a48: RationaleCallbacks = x; val a49: AppSettingsDialog = x; val a50: NeedsPermission = x; val a51: OnShowRationale = x; val a52: OnPermissionDenied = x; val a53: OnNeverAskAgain = x; val a54: RuntimePermissions = x; val a55: Dexter = x; val a56: PermissionState = x; val a57: MultiplePermissionsState = x; val a58: PermissionStatus = x; val a59: ExperimentalPermissionsApi = x; val a60: OnRequestPermissionsResultCallback = x; val a61: ActivityCompat = x; val a62: PermissionCompat = x; val a63: PermissionGroup = x; val a64: PermissionGroups = x; val a65: OpEntry = x; val a66: PackageOps = x; val a67: PermissionCallback = x; val a68: PermissionResult = x; val a69: PermissionDeniedException = x; val a70: PermissionException = x; val a71: PermissionRationale = x; val a72: PermissionHandler = x; val a73: PermissionControllerManager = x; val a74: RoleManager = x; val a75: PermissionAttribution = x; val a76: AttributionSource = x; val a77: AppPerm = x; val a78: android = x; val a79: androidx = x; val a80: permission = x; val a81: permissions = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "ActivityResultLauncher", "val", "PermissionChecker", "val", "val", "AppOpsManager", "val", "true"),
            keywords("val a: ActivityResultLauncher = f; val b: PermissionChecker = s; val c: AppPerm = v; val d: AppOpsManager = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: ActivityResultLauncher = f; val b: PermissionChecker = s; val c: AppPerm = v; val d: AppOpsManager = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("ActivityResultLauncher", "null", "RequestPermission", "null", "RequestMultiplePermissions", "null", "ActivityResult", "null", "ActivityResultContract", "null", "ActivityResultCallback", "null", "ContextCompat", "null", "PackageManager", "null", "Manifest", "null", "PermissionChecker", "null", "AppOpsManager", "null", "AppOpsManagerCompat", "null", "PermissionManager", "null", "PermissionInfo", "null", "PermissionGroupInfo", "null", "Permission", "null", "Permissions", "null", "PermissionCollection", "null", "BasicPermission", "null", "AllPermission", "null", "FilePermission", "null", "SocketPermission", "null", "NetPermission", "null", "ReflectPermission", "null", "RuntimePermission", "null", "SecurityPermission", "null", "PropertyPermission", "null", "SerializablePermission", "null", "SQLPermission", "null", "AudioPermission", "null", "AuthPermission", "null", "DelegationPermission", "null", "AWTPermission", "null", "AccessController", "null", "ProtectionDomain", "null", "PermissionEvaluator", "null", "GrantedAuthority", "null", "SimpleGrantedAuthority", "null", "WildcardPermission", "null", "PermissionToken", "null", "PermissionListener", "null", "MultiplePermissionsListener", "null", "PermissionDeniedResponse", "null", "PermissionGrantedResponse", "null", "PermissionRequest", "null", "MultiplePermissionsReport", "null", "EasyPermissions", "null", "PermissionCallbacks", "null", "RationaleCallbacks", "null", "AppSettingsDialog", "null", "NeedsPermission", "null", "OnShowRationale", "null", "OnPermissionDenied", "null", "OnNeverAskAgain", "null", "RuntimePermissions", "null", "Dexter", "null", "PermissionState", "null", "MultiplePermissionsState", "null", "PermissionStatus", "null", "ExperimentalPermissionsApi", "null", "OnRequestPermissionsResultCallback", "null", "ActivityCompat", "null", "PermissionCompat", "null", "PermissionGroup", "null", "PermissionGroups", "null", "OpEntry", "null", "PackageOps", "null", "PermissionCallback", "null", "PermissionResult", "null", "PermissionDeniedException", "null", "PermissionException", "null", "PermissionRationale", "null", "PermissionHandler", "null", "PermissionControllerManager", "null", "RoleManager", "null", "PermissionAttribution", "null", "AttributionSource", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("ActivityResultLauncher a0 = null; RequestPermission a1 = null; RequestMultiplePermissions a2 = null; ActivityResult a3 = null; ActivityResultContract a4 = null; ActivityResultCallback a5 = null; ContextCompat a6 = null; PackageManager a7 = null; Manifest a8 = null; PermissionChecker a9 = null; AppOpsManager a10 = null; AppOpsManagerCompat a11 = null; PermissionManager a12 = null; PermissionInfo a13 = null; PermissionGroupInfo a14 = null; Permission a15 = null; Permissions a16 = null; PermissionCollection a17 = null; BasicPermission a18 = null; AllPermission a19 = null; FilePermission a20 = null; SocketPermission a21 = null; NetPermission a22 = null; ReflectPermission a23 = null; RuntimePermission a24 = null; SecurityPermission a25 = null; PropertyPermission a26 = null; SerializablePermission a27 = null; SQLPermission a28 = null; AudioPermission a29 = null; AuthPermission a30 = null; DelegationPermission a31 = null; AWTPermission a32 = null; AccessController a33 = null; ProtectionDomain a34 = null; PermissionEvaluator a35 = null; GrantedAuthority a36 = null; SimpleGrantedAuthority a37 = null; WildcardPermission a38 = null; PermissionToken a39 = null; PermissionListener a40 = null; MultiplePermissionsListener a41 = null; PermissionDeniedResponse a42 = null; PermissionGrantedResponse a43 = null; PermissionRequest a44 = null; MultiplePermissionsReport a45 = null; EasyPermissions a46 = null; PermissionCallbacks a47 = null; RationaleCallbacks a48 = null; AppSettingsDialog a49 = null; NeedsPermission a50 = null; OnShowRationale a51 = null; OnPermissionDenied a52 = null; OnNeverAskAgain a53 = null; RuntimePermissions a54 = null; Dexter a55 = null; PermissionState a56 = null; MultiplePermissionsState a57 = null; PermissionStatus a58 = null; ExperimentalPermissionsApi a59 = null; OnRequestPermissionsResultCallback a60 = null; ActivityCompat a61 = null; PermissionCompat a62 = null; PermissionGroup a63 = null; PermissionGroups a64 = null; OpEntry a65 = null; PackageOps a66 = null; PermissionCallback a67 = null; PermissionResult a68 = null; PermissionDeniedException a69 = null; PermissionException a70 = null; PermissionRationale a71 = null; PermissionHandler a72 = null; PermissionControllerManager a73 = null; RoleManager a74 = null; PermissionAttribution a75 = null; AttributionSource a76 = null; AppPerm a77 = null; android a78 = null; androidx a79 = null; permission a80 = null; permissions a81 = null; manifest a82 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("ActivityResultLauncher a0 = null; RequestPermission a1 = null; RequestMultiplePermissions a2 = null; ActivityResult a3 = null; ActivityResultContract a4 = null; ActivityResultCallback a5 = null; ContextCompat a6 = null; PackageManager a7 = null; Manifest a8 = null; PermissionChecker a9 = null; AppOpsManager a10 = null; AppOpsManagerCompat a11 = null; PermissionManager a12 = null; PermissionInfo a13 = null; PermissionGroupInfo a14 = null; Permission a15 = null; Permissions a16 = null; PermissionCollection a17 = null; BasicPermission a18 = null; AllPermission a19 = null; FilePermission a20 = null; SocketPermission a21 = null; NetPermission a22 = null; ReflectPermission a23 = null; RuntimePermission a24 = null; SecurityPermission a25 = null; PropertyPermission a26 = null; SerializablePermission a27 = null; SQLPermission a28 = null; AudioPermission a29 = null; AuthPermission a30 = null; DelegationPermission a31 = null; AWTPermission a32 = null; AccessController a33 = null; ProtectionDomain a34 = null; PermissionEvaluator a35 = null; GrantedAuthority a36 = null; SimpleGrantedAuthority a37 = null; WildcardPermission a38 = null; PermissionToken a39 = null; PermissionListener a40 = null; MultiplePermissionsListener a41 = null; PermissionDeniedResponse a42 = null; PermissionGrantedResponse a43 = null; PermissionRequest a44 = null; MultiplePermissionsReport a45 = null; EasyPermissions a46 = null; PermissionCallbacks a47 = null; RationaleCallbacks a48 = null; AppSettingsDialog a49 = null; NeedsPermission a50 = null; OnShowRationale a51 = null; OnPermissionDenied a52 = null; OnNeverAskAgain a53 = null; RuntimePermissions a54 = null; Dexter a55 = null; PermissionState a56 = null; MultiplePermissionsState a57 = null; PermissionStatus a58 = null; ExperimentalPermissionsApi a59 = null; OnRequestPermissionsResultCallback a60 = null; ActivityCompat a61 = null; PermissionCompat a62 = null; PermissionGroup a63 = null; PermissionGroups a64 = null; OpEntry a65 = null; PackageOps a66 = null; PermissionCallback a67 = null; PermissionResult a68 = null; PermissionDeniedException a69 = null; PermissionException a70 = null; PermissionRationale a71 = null; PermissionHandler a72 = null; PermissionControllerManager a73 = null; RoleManager a74 = null; PermissionAttribution a75 = null; AttributionSource a76 = null; AppPerm a77 = null; android a78 = null; androidx a79 = null; permission a80 = null; permissions a81 = null; manifest a82 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("PermissionChecker", "null", "AppOpsManager", "null", "boolean", "true"),
            keywords("PermissionChecker a = null; AppOpsManager b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("PermissionChecker a = null; AppOpsManager b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "PermissionStatus", "const", "PermissionDescriptor", "const", "Permissions", "const", "PermissionName", "const", "PermissionState", "const", "NotificationPermission", "const", "PermissionsAndroid", "const", "Permission", "const", "PermissionRationale", "const", "PermissionResponse", "const", "PermissionHookOptions", "const", "PermissionExpiration", "const", "PermissionMap", "const", "PermissionInfo", "const", "PermissionManager", "const", "PermissionPolicy", "const", "PermissionsPolicy", "const", "PermissionQuery", "const", "PermissionRequest", "const", "PermissionResult", "const", "PermissionOptions", "const", "PermissionPlugin", "const", "PermissionHandler", "const", "PermissionService", "const", "PermissionModule", "const", "PermissionConfig", "const", "PermissionType", "const", "PermissionKind", "const", "PermissionGroup", "const", "PermissionException", "const", "PermissionDeniedException", "const", "GeolocationPermission", "const", "CameraPermission", "const", "MicrophonePermission", "const", "LocationPermission", "const", "MediaPermission", "const", "ClipboardPermission", "const", "StoragePermission", "const", "BluetoothPermission", "const", "ContactsPermission", "const", "CalendarPermission", "const", "PhotoPermission", "const", "AudioPermission", "const", "VideoPermission", "const", "SensorPermission", "const", "MotionPermission", "const", "OrientationPermission", "const", "DeviceMotionPermission", "const", "DeviceOrientationPermission", "const", "PushPermission", "const", "BackgroundSyncPermission", "const", "PersistentStoragePermission", "const", "MidiPermission", "const", "UsbPermission", "const", "SerialPermission", "const", "HidPermission", "const", "NfcPermission", "const", "WakeLockPermission", "const", "IdleDetectionPermission", "const", "WindowManagementPermission", "const", "LocalFontsPermission", "const", "StorageAccessPermission", "const", "TopLevelStorageAccessPermission", "const", "const", "navigator", "const", "const", "const", "const", "true"),
            keywords("const a0 = PermissionStatus; const a1 = PermissionDescriptor; const a2 = Permissions; const a3 = PermissionName; const a4 = PermissionState; const a5 = NotificationPermission; const a6 = PermissionsAndroid; const a7 = Permission; const a8 = PermissionRationale; const a9 = PermissionResponse; const a10 = PermissionHookOptions; const a11 = PermissionExpiration; const a12 = PermissionMap; const a13 = PermissionInfo; const a14 = PermissionManager; const a15 = PermissionPolicy; const a16 = PermissionsPolicy; const a17 = PermissionQuery; const a18 = PermissionRequest; const a19 = PermissionResult; const a20 = PermissionOptions; const a21 = PermissionPlugin; const a22 = PermissionHandler; const a23 = PermissionService; const a24 = PermissionModule; const a25 = PermissionConfig; const a26 = PermissionType; const a27 = PermissionKind; const a28 = PermissionGroup; const a29 = PermissionException; const a30 = PermissionDeniedException; const a31 = GeolocationPermission; const a32 = CameraPermission; const a33 = MicrophonePermission; const a34 = LocationPermission; const a35 = MediaPermission; const a36 = ClipboardPermission; const a37 = StoragePermission; const a38 = BluetoothPermission; const a39 = ContactsPermission; const a40 = CalendarPermission; const a41 = PhotoPermission; const a42 = AudioPermission; const a43 = VideoPermission; const a44 = SensorPermission; const a45 = MotionPermission; const a46 = OrientationPermission; const a47 = DeviceMotionPermission; const a48 = DeviceOrientationPermission; const a49 = PushPermission; const a50 = BackgroundSyncPermission; const a51 = PersistentStoragePermission; const a52 = MidiPermission; const a53 = UsbPermission; const a54 = SerialPermission; const a55 = HidPermission; const a56 = NfcPermission; const a57 = WakeLockPermission; const a58 = IdleDetectionPermission; const a59 = WindowManagementPermission; const a60 = LocalFontsPermission; const a61 = StorageAccessPermission; const a62 = TopLevelStorageAccessPermission; const a63 = AppPerm; const a64 = navigator; const a65 = permissions; const a66 = permission; const a67 = permissionStatus; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PermissionStatus; const a1 = PermissionDescriptor; const a2 = Permissions; const a3 = PermissionName; const a4 = PermissionState; const a5 = NotificationPermission; const a6 = PermissionsAndroid; const a7 = Permission; const a8 = PermissionRationale; const a9 = PermissionResponse; const a10 = PermissionHookOptions; const a11 = PermissionExpiration; const a12 = PermissionMap; const a13 = PermissionInfo; const a14 = PermissionManager; const a15 = PermissionPolicy; const a16 = PermissionsPolicy; const a17 = PermissionQuery; const a18 = PermissionRequest; const a19 = PermissionResult; const a20 = PermissionOptions; const a21 = PermissionPlugin; const a22 = PermissionHandler; const a23 = PermissionService; const a24 = PermissionModule; const a25 = PermissionConfig; const a26 = PermissionType; const a27 = PermissionKind; const a28 = PermissionGroup; const a29 = PermissionException; const a30 = PermissionDeniedException; const a31 = GeolocationPermission; const a32 = CameraPermission; const a33 = MicrophonePermission; const a34 = LocationPermission; const a35 = MediaPermission; const a36 = ClipboardPermission; const a37 = StoragePermission; const a38 = BluetoothPermission; const a39 = ContactsPermission; const a40 = CalendarPermission; const a41 = PhotoPermission; const a42 = AudioPermission; const a43 = VideoPermission; const a44 = SensorPermission; const a45 = MotionPermission; const a46 = OrientationPermission; const a47 = DeviceMotionPermission; const a48 = DeviceOrientationPermission; const a49 = PushPermission; const a50 = BackgroundSyncPermission; const a51 = PersistentStoragePermission; const a52 = MidiPermission; const a53 = UsbPermission; const a54 = SerialPermission; const a55 = HidPermission; const a56 = NfcPermission; const a57 = WakeLockPermission; const a58 = IdleDetectionPermission; const a59 = WindowManagementPermission; const a60 = LocalFontsPermission; const a61 = StorageAccessPermission; const a62 = TopLevelStorageAccessPermission; const a63 = AppPerm; const a64 = navigator; const a65 = permissions; const a66 = permission; const a67 = permissionStatus; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "PermissionStatus", "const", "PermissionDescriptor", "const", "navigator", "const", "true"),
            keywords("const a = PermissionStatus; const n = PermissionDescriptor; const e = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a = PermissionStatus; const n = PermissionDescriptor; const e = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "PermissionStatus", "let", "PermissionDescriptor", "let", "Permissions", "let", "PermissionName", "let", "PermissionState", "let", "NotificationPermission", "let", "PermissionsAndroid", "let", "Permission", "let", "PermissionRationale", "let", "PermissionResponse", "let", "PermissionHookOptions", "let", "PermissionExpiration", "let", "PermissionMap", "let", "PermissionInfo", "let", "PermissionManager", "let", "PermissionPolicy", "let", "PermissionsPolicy", "let", "PermissionQuery", "let", "PermissionRequest", "let", "PermissionResult", "let", "PermissionOptions", "let", "PermissionPlugin", "let", "PermissionHandler", "let", "PermissionService", "let", "PermissionModule", "let", "PermissionConfig", "let", "PermissionType", "let", "PermissionKind", "let", "PermissionGroup", "let", "PermissionException", "let", "PermissionDeniedException", "let", "GeolocationPermission", "let", "CameraPermission", "let", "MicrophonePermission", "let", "LocationPermission", "let", "MediaPermission", "let", "ClipboardPermission", "let", "StoragePermission", "let", "BluetoothPermission", "let", "ContactsPermission", "let", "CalendarPermission", "let", "PhotoPermission", "let", "AudioPermission", "let", "VideoPermission", "let", "SensorPermission", "let", "MotionPermission", "let", "OrientationPermission", "let", "DeviceMotionPermission", "let", "DeviceOrientationPermission", "let", "PushPermission", "let", "BackgroundSyncPermission", "let", "PersistentStoragePermission", "let", "MidiPermission", "let", "UsbPermission", "let", "SerialPermission", "let", "HidPermission", "let", "NfcPermission", "let", "WakeLockPermission", "let", "IdleDetectionPermission", "let", "WindowManagementPermission", "let", "LocalFontsPermission", "let", "StorageAccessPermission", "let", "TopLevelStorageAccessPermission", "let", "let", "navigator", "let", "let", "let", "const", "boolean", "true"),
            keywords("let a0: PermissionStatus = x; let a1: PermissionDescriptor = x; let a2: Permissions = x; let a3: PermissionName = x; let a4: PermissionState = x; let a5: NotificationPermission = x; let a6: PermissionsAndroid = x; let a7: Permission = x; let a8: PermissionRationale = x; let a9: PermissionResponse = x; let a10: PermissionHookOptions = x; let a11: PermissionExpiration = x; let a12: PermissionMap = x; let a13: PermissionInfo = x; let a14: PermissionManager = x; let a15: PermissionPolicy = x; let a16: PermissionsPolicy = x; let a17: PermissionQuery = x; let a18: PermissionRequest = x; let a19: PermissionResult = x; let a20: PermissionOptions = x; let a21: PermissionPlugin = x; let a22: PermissionHandler = x; let a23: PermissionService = x; let a24: PermissionModule = x; let a25: PermissionConfig = x; let a26: PermissionType = x; let a27: PermissionKind = x; let a28: PermissionGroup = x; let a29: PermissionException = x; let a30: PermissionDeniedException = x; let a31: GeolocationPermission = x; let a32: CameraPermission = x; let a33: MicrophonePermission = x; let a34: LocationPermission = x; let a35: MediaPermission = x; let a36: ClipboardPermission = x; let a37: StoragePermission = x; let a38: BluetoothPermission = x; let a39: ContactsPermission = x; let a40: CalendarPermission = x; let a41: PhotoPermission = x; let a42: AudioPermission = x; let a43: VideoPermission = x; let a44: SensorPermission = x; let a45: MotionPermission = x; let a46: OrientationPermission = x; let a47: DeviceMotionPermission = x; let a48: DeviceOrientationPermission = x; let a49: PushPermission = x; let a50: BackgroundSyncPermission = x; let a51: PersistentStoragePermission = x; let a52: MidiPermission = x; let a53: UsbPermission = x; let a54: SerialPermission = x; let a55: HidPermission = x; let a56: NfcPermission = x; let a57: WakeLockPermission = x; let a58: IdleDetectionPermission = x; let a59: WindowManagementPermission = x; let a60: LocalFontsPermission = x; let a61: StorageAccessPermission = x; let a62: TopLevelStorageAccessPermission = x; let a63: AppPerm = x; let a64: navigator = x; let a65: permissions = x; let a66: permission = x; let a67: permissionStatus = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PermissionStatus = x; let a1: PermissionDescriptor = x; let a2: Permissions = x; let a3: PermissionName = x; let a4: PermissionState = x; let a5: NotificationPermission = x; let a6: PermissionsAndroid = x; let a7: Permission = x; let a8: PermissionRationale = x; let a9: PermissionResponse = x; let a10: PermissionHookOptions = x; let a11: PermissionExpiration = x; let a12: PermissionMap = x; let a13: PermissionInfo = x; let a14: PermissionManager = x; let a15: PermissionPolicy = x; let a16: PermissionsPolicy = x; let a17: PermissionQuery = x; let a18: PermissionRequest = x; let a19: PermissionResult = x; let a20: PermissionOptions = x; let a21: PermissionPlugin = x; let a22: PermissionHandler = x; let a23: PermissionService = x; let a24: PermissionModule = x; let a25: PermissionConfig = x; let a26: PermissionType = x; let a27: PermissionKind = x; let a28: PermissionGroup = x; let a29: PermissionException = x; let a30: PermissionDeniedException = x; let a31: GeolocationPermission = x; let a32: CameraPermission = x; let a33: MicrophonePermission = x; let a34: LocationPermission = x; let a35: MediaPermission = x; let a36: ClipboardPermission = x; let a37: StoragePermission = x; let a38: BluetoothPermission = x; let a39: ContactsPermission = x; let a40: CalendarPermission = x; let a41: PhotoPermission = x; let a42: AudioPermission = x; let a43: VideoPermission = x; let a44: SensorPermission = x; let a45: MotionPermission = x; let a46: OrientationPermission = x; let a47: DeviceMotionPermission = x; let a48: DeviceOrientationPermission = x; let a49: PushPermission = x; let a50: BackgroundSyncPermission = x; let a51: PersistentStoragePermission = x; let a52: MidiPermission = x; let a53: UsbPermission = x; let a54: SerialPermission = x; let a55: HidPermission = x; let a56: NfcPermission = x; let a57: WakeLockPermission = x; let a58: IdleDetectionPermission = x; let a59: WindowManagementPermission = x; let a60: LocalFontsPermission = x; let a61: StorageAccessPermission = x; let a62: TopLevelStorageAccessPermission = x; let a63: AppPerm = x; let a64: navigator = x; let a65: permissions = x; let a66: permission = x; let a67: permissionStatus = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "PermissionStatus", "const", "true"),
            keywords("let a: PermissionStatus = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PermissionStatus = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "CLLocationManager", "var", "CLAuthorizationStatus", "var", "CLLocationManagerDelegate", "var", "AVCaptureDevice", "var", "AVMediaType", "var", "AVAuthorizationStatus", "var", "UNUserNotificationCenter", "var", "UNAuthorizationOptions", "var", "UNAuthorizationStatus", "var", "UNNotificationSettings", "var", "PHPhotoLibrary", "var", "PHAuthorizationStatus", "var", "PHAccessLevel", "var", "CNContactStore", "var", "CNAuthorizationStatus", "var", "EKEventStore", "var", "EKAuthorizationStatus", "var", "EKEntityType", "var", "HKHealthStore", "var", "HKAuthorizationStatus", "var", "HKObjectType", "var", "CMMotionActivityManager", "var", "CMAuthorizationStatus", "var", "CBManager", "var", "CBManagerAuthorization", "var", "CBCentralManager", "var", "ATTrackingManager", "var", "MPMediaLibrary", "var", "MPMediaLibraryAuthorizationStatus", "var", "SFSpeechRecognizer", "var", "SFSpeechRecognizerAuthorizationStatus", "var", "INPreferences", "var", "INSiriAuthorizationStatus", "var", "Permission", "var", "PermissionStatus", "var", "PermissionKind", "var", "PermissionState", "var", "PermissionManager", "var", "PermissionHandler", "var", "PermissionService", "var", "PermissionType", "var", "PermissionGroup", "var", "PermissionException", "var", "LocationPermission", "var", "CameraPermission", "var", "MicrophonePermission", "var", "PhotoPermission", "var", "NotificationPermission", "var", "ContactsPermission", "var", "CalendarPermission", "var", "HealthPermission", "var", "BluetoothPermission", "var", "MotionPermission", "var", "TrackingPermission", "var", "SpeechPermission", "var", "MediaPermission", "var", "NFCNDEFReaderSession", "var", "AVCaptureDeviceDiscoverySession", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: CLLocationManager = x; var a1: CLAuthorizationStatus = x; var a2: CLLocationManagerDelegate = x; var a3: AVCaptureDevice = x; var a4: AVMediaType = x; var a5: AVAuthorizationStatus = x; var a6: UNUserNotificationCenter = x; var a7: UNAuthorizationOptions = x; var a8: UNAuthorizationStatus = x; var a9: UNNotificationSettings = x; var a10: PHPhotoLibrary = x; var a11: PHAuthorizationStatus = x; var a12: PHAccessLevel = x; var a13: CNContactStore = x; var a14: CNAuthorizationStatus = x; var a15: EKEventStore = x; var a16: EKAuthorizationStatus = x; var a17: EKEntityType = x; var a18: HKHealthStore = x; var a19: HKAuthorizationStatus = x; var a20: HKObjectType = x; var a21: CMMotionActivityManager = x; var a22: CMAuthorizationStatus = x; var a23: CBManager = x; var a24: CBManagerAuthorization = x; var a25: CBCentralManager = x; var a26: ATTrackingManager = x; var a27: MPMediaLibrary = x; var a28: MPMediaLibraryAuthorizationStatus = x; var a29: SFSpeechRecognizer = x; var a30: SFSpeechRecognizerAuthorizationStatus = x; var a31: INPreferences = x; var a32: INSiriAuthorizationStatus = x; var a33: Permission = x; var a34: PermissionStatus = x; var a35: PermissionKind = x; var a36: PermissionState = x; var a37: PermissionManager = x; var a38: PermissionHandler = x; var a39: PermissionService = x; var a40: PermissionType = x; var a41: PermissionGroup = x; var a42: PermissionException = x; var a43: LocationPermission = x; var a44: CameraPermission = x; var a45: MicrophonePermission = x; var a46: PhotoPermission = x; var a47: NotificationPermission = x; var a48: ContactsPermission = x; var a49: CalendarPermission = x; var a50: HealthPermission = x; var a51: BluetoothPermission = x; var a52: MotionPermission = x; var a53: TrackingPermission = x; var a54: SpeechPermission = x; var a55: MediaPermission = x; var a56: NFCNDEFReaderSession = x; var a57: AVCaptureDeviceDiscoverySession = x; var a58: AppPerm = x; var a59: CoreLocation = x; var a60: AVFoundation = x; var a61: UserNotifications = x; var a62: permission = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CLLocationManager = x; var a1: CLAuthorizationStatus = x; var a2: CLLocationManagerDelegate = x; var a3: AVCaptureDevice = x; var a4: AVMediaType = x; var a5: AVAuthorizationStatus = x; var a6: UNUserNotificationCenter = x; var a7: UNAuthorizationOptions = x; var a8: UNAuthorizationStatus = x; var a9: UNNotificationSettings = x; var a10: PHPhotoLibrary = x; var a11: PHAuthorizationStatus = x; var a12: PHAccessLevel = x; var a13: CNContactStore = x; var a14: CNAuthorizationStatus = x; var a15: EKEventStore = x; var a16: EKAuthorizationStatus = x; var a17: EKEntityType = x; var a18: HKHealthStore = x; var a19: HKAuthorizationStatus = x; var a20: HKObjectType = x; var a21: CMMotionActivityManager = x; var a22: CMAuthorizationStatus = x; var a23: CBManager = x; var a24: CBManagerAuthorization = x; var a25: CBCentralManager = x; var a26: ATTrackingManager = x; var a27: MPMediaLibrary = x; var a28: MPMediaLibraryAuthorizationStatus = x; var a29: SFSpeechRecognizer = x; var a30: SFSpeechRecognizerAuthorizationStatus = x; var a31: INPreferences = x; var a32: INSiriAuthorizationStatus = x; var a33: Permission = x; var a34: PermissionStatus = x; var a35: PermissionKind = x; var a36: PermissionState = x; var a37: PermissionManager = x; var a38: PermissionHandler = x; var a39: PermissionService = x; var a40: PermissionType = x; var a41: PermissionGroup = x; var a42: PermissionException = x; var a43: LocationPermission = x; var a44: CameraPermission = x; var a45: MicrophonePermission = x; var a46: PhotoPermission = x; var a47: NotificationPermission = x; var a48: ContactsPermission = x; var a49: CalendarPermission = x; var a50: HealthPermission = x; var a51: BluetoothPermission = x; var a52: MotionPermission = x; var a53: TrackingPermission = x; var a54: SpeechPermission = x; var a55: MediaPermission = x; var a56: NFCNDEFReaderSession = x; var a57: AVCaptureDeviceDiscoverySession = x; var a58: AppPerm = x; var a59: CoreLocation = x; var a60: AVFoundation = x; var a61: UserNotifications = x; var a62: permission = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "CLLocationManager", "var", "AVCaptureDevice", "var", "var", "UNUserNotificationCenter", "let", "true"),
            keywords("var a: CLLocationManager = c; var b: AVCaptureDevice = m; var c: CoreLocation = k; var d: UNUserNotificationCenter = q; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: CLLocationManager = c; var b: AVCaptureDevice = m; var c: CoreLocation = k; var d: UNUserNotificationCenter = q; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun perm331DartScalaCsGroovy() {
        // v0.1.331 perm audit: Dart Permission and PermissionStatus, Scala PermissionChecker, C# Permissions and PermissionStatus, Groovy AppOpsManager dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "Permission", "var", "PermissionStatus", "var", "PermissionWithService", "var", "ServiceStatus", "var", "PermissionGroup", "var", "PermissionHandler", "var", "PermissionHandlerPlatformInterface", "var", "MethodChannelPermissionHandler", "var", "PermissionState", "var", "PermissionType", "var", "PermissionException", "var", "PermissionDeniedException", "var", "PermissionPermanentlyDeniedException", "var", "PermissionRestrictedException", "var", "PermissionLimitedException", "var", "LocationPermission", "var", "NotificationPermission", "var", "CameraPermission", "var", "MicrophonePermission", "var", "StoragePermission", "var", "PhotosPermission", "var", "ContactsPermission", "var", "CalendarPermission", "var", "BluetoothPermission", "var", "SensorPermission", "var", "PermissionManager", "var", "PermissionService", "var", "PermissionConfig", "var", "PermissionInfo", "var", "PermissionResult", "var", "PermissionRequest", "var", "PermissionActions", "var", "PermissionStatusGetters", "var", "PermissionWithServiceGetters", "var", "GeolocatorPlatform", "var", "LocationAccuracyStatus", "var", "PermissionPlugin", "var", "AppSettings", "var", "PermissionSettings", "var", "PermissionCallback", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Permission = x; var a1: PermissionStatus = x; var a2: PermissionWithService = x; var a3: ServiceStatus = x; var a4: PermissionGroup = x; var a5: PermissionHandler = x; var a6: PermissionHandlerPlatformInterface = x; var a7: MethodChannelPermissionHandler = x; var a8: PermissionState = x; var a9: PermissionType = x; var a10: PermissionException = x; var a11: PermissionDeniedException = x; var a12: PermissionPermanentlyDeniedException = x; var a13: PermissionRestrictedException = x; var a14: PermissionLimitedException = x; var a15: LocationPermission = x; var a16: NotificationPermission = x; var a17: CameraPermission = x; var a18: MicrophonePermission = x; var a19: StoragePermission = x; var a20: PhotosPermission = x; var a21: ContactsPermission = x; var a22: CalendarPermission = x; var a23: BluetoothPermission = x; var a24: SensorPermission = x; var a25: PermissionManager = x; var a26: PermissionService = x; var a27: PermissionConfig = x; var a28: PermissionInfo = x; var a29: PermissionResult = x; var a30: PermissionRequest = x; var a31: PermissionActions = x; var a32: PermissionStatusGetters = x; var a33: PermissionWithServiceGetters = x; var a34: GeolocatorPlatform = x; var a35: LocationAccuracyStatus = x; var a36: PermissionPlugin = x; var a37: AppSettings = x; var a38: PermissionSettings = x; var a39: PermissionCallback = x; var a40: AppPerm = x; var a41: permission_handler = x; var a42: permission = x; var a43: permissions = x; var a44: geolocator = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Permission = x; var a1: PermissionStatus = x; var a2: PermissionWithService = x; var a3: ServiceStatus = x; var a4: PermissionGroup = x; var a5: PermissionHandler = x; var a6: PermissionHandlerPlatformInterface = x; var a7: MethodChannelPermissionHandler = x; var a8: PermissionState = x; var a9: PermissionType = x; var a10: PermissionException = x; var a11: PermissionDeniedException = x; var a12: PermissionPermanentlyDeniedException = x; var a13: PermissionRestrictedException = x; var a14: PermissionLimitedException = x; var a15: LocationPermission = x; var a16: NotificationPermission = x; var a17: CameraPermission = x; var a18: MicrophonePermission = x; var a19: StoragePermission = x; var a20: PhotosPermission = x; var a21: ContactsPermission = x; var a22: CalendarPermission = x; var a23: BluetoothPermission = x; var a24: SensorPermission = x; var a25: PermissionManager = x; var a26: PermissionService = x; var a27: PermissionConfig = x; var a28: PermissionInfo = x; var a29: PermissionResult = x; var a30: PermissionRequest = x; var a31: PermissionActions = x; var a32: PermissionStatusGetters = x; var a33: PermissionWithServiceGetters = x; var a34: GeolocatorPlatform = x; var a35: LocationAccuracyStatus = x; var a36: PermissionPlugin = x; var a37: AppSettings = x; var a38: PermissionSettings = x; var a39: PermissionCallback = x; var a40: AppPerm = x; var a41: permission_handler = x; var a42: permission = x; var a43: permissions = x; var a44: geolocator = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "Permission", "var", "PermissionStatus", "var", "var", "true"),
            keywords("var a: Permission = f; var b: PermissionStatus = c; var c: AppPerm = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: Permission = f; var b: PermissionStatus = c; var c: AppPerm = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "ActivityResultLauncher", "null", "val", "RequestPermission", "null", "val", "RequestMultiplePermissions", "null", "val", "ActivityResult", "null", "val", "ActivityResultContract", "null", "val", "ActivityResultCallback", "null", "val", "ContextCompat", "null", "val", "PackageManager", "null", "val", "Manifest", "null", "val", "PermissionChecker", "null", "val", "AppOpsManager", "null", "val", "AppOpsManagerCompat", "null", "val", "PermissionManager", "null", "val", "PermissionInfo", "null", "val", "PermissionGroupInfo", "null", "val", "Permission", "null", "val", "Permissions", "null", "val", "PermissionCollection", "null", "val", "BasicPermission", "null", "val", "AllPermission", "null", "val", "FilePermission", "null", "val", "SocketPermission", "null", "val", "NetPermission", "null", "val", "ReflectPermission", "null", "val", "RuntimePermission", "null", "val", "SecurityPermission", "null", "val", "PropertyPermission", "null", "val", "SerializablePermission", "null", "val", "SQLPermission", "null", "val", "AudioPermission", "null", "val", "AuthPermission", "null", "val", "DelegationPermission", "null", "val", "AWTPermission", "null", "val", "AccessController", "null", "val", "ProtectionDomain", "null", "val", "PermissionEvaluator", "null", "val", "GrantedAuthority", "null", "val", "SimpleGrantedAuthority", "null", "val", "WildcardPermission", "null", "val", "PermissionToken", "null", "val", "PermissionListener", "null", "val", "MultiplePermissionsListener", "null", "val", "PermissionDeniedResponse", "null", "val", "PermissionGrantedResponse", "null", "val", "PermissionRequest", "null", "val", "MultiplePermissionsReport", "null", "val", "EasyPermissions", "null", "val", "PermissionCallbacks", "null", "val", "RationaleCallbacks", "null", "val", "AppSettingsDialog", "null", "val", "NeedsPermission", "null", "val", "OnShowRationale", "null", "val", "OnPermissionDenied", "null", "val", "OnNeverAskAgain", "null", "val", "RuntimePermissions", "null", "val", "Dexter", "null", "val", "PermissionState", "null", "val", "MultiplePermissionsState", "null", "val", "PermissionStatus", "null", "val", "ExperimentalPermissionsApi", "null", "val", "OnRequestPermissionsResultCallback", "null", "val", "ActivityCompat", "null", "val", "PermissionCompat", "null", "val", "PermissionGroup", "null", "val", "PermissionGroups", "null", "val", "OpEntry", "null", "val", "PackageOps", "null", "val", "PermissionCallback", "null", "val", "PermissionResult", "null", "val", "PermissionDeniedException", "null", "val", "PermissionException", "null", "val", "PermissionRationale", "null", "val", "PermissionHandler", "null", "val", "PermissionControllerManager", "null", "val", "RoleManager", "null", "val", "PermissionAttribution", "null", "val", "AttributionSource", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: ActivityResultLauncher = null; val a1: RequestPermission = null; val a2: RequestMultiplePermissions = null; val a3: ActivityResult = null; val a4: ActivityResultContract = null; val a5: ActivityResultCallback = null; val a6: ContextCompat = null; val a7: PackageManager = null; val a8: Manifest = null; val a9: PermissionChecker = null; val a10: AppOpsManager = null; val a11: AppOpsManagerCompat = null; val a12: PermissionManager = null; val a13: PermissionInfo = null; val a14: PermissionGroupInfo = null; val a15: Permission = null; val a16: Permissions = null; val a17: PermissionCollection = null; val a18: BasicPermission = null; val a19: AllPermission = null; val a20: FilePermission = null; val a21: SocketPermission = null; val a22: NetPermission = null; val a23: ReflectPermission = null; val a24: RuntimePermission = null; val a25: SecurityPermission = null; val a26: PropertyPermission = null; val a27: SerializablePermission = null; val a28: SQLPermission = null; val a29: AudioPermission = null; val a30: AuthPermission = null; val a31: DelegationPermission = null; val a32: AWTPermission = null; val a33: AccessController = null; val a34: ProtectionDomain = null; val a35: PermissionEvaluator = null; val a36: GrantedAuthority = null; val a37: SimpleGrantedAuthority = null; val a38: WildcardPermission = null; val a39: PermissionToken = null; val a40: PermissionListener = null; val a41: MultiplePermissionsListener = null; val a42: PermissionDeniedResponse = null; val a43: PermissionGrantedResponse = null; val a44: PermissionRequest = null; val a45: MultiplePermissionsReport = null; val a46: EasyPermissions = null; val a47: PermissionCallbacks = null; val a48: RationaleCallbacks = null; val a49: AppSettingsDialog = null; val a50: NeedsPermission = null; val a51: OnShowRationale = null; val a52: OnPermissionDenied = null; val a53: OnNeverAskAgain = null; val a54: RuntimePermissions = null; val a55: Dexter = null; val a56: PermissionState = null; val a57: MultiplePermissionsState = null; val a58: PermissionStatus = null; val a59: ExperimentalPermissionsApi = null; val a60: OnRequestPermissionsResultCallback = null; val a61: ActivityCompat = null; val a62: PermissionCompat = null; val a63: PermissionGroup = null; val a64: PermissionGroups = null; val a65: OpEntry = null; val a66: PackageOps = null; val a67: PermissionCallback = null; val a68: PermissionResult = null; val a69: PermissionDeniedException = null; val a70: PermissionException = null; val a71: PermissionRationale = null; val a72: PermissionHandler = null; val a73: PermissionControllerManager = null; val a74: RoleManager = null; val a75: PermissionAttribution = null; val a76: AttributionSource = null; val a77: AppPerm = null; val a78: android = null; val a79: androidx = null; val a80: permission = null; val a81: permissions = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ActivityResultLauncher = null; val a1: RequestPermission = null; val a2: RequestMultiplePermissions = null; val a3: ActivityResult = null; val a4: ActivityResultContract = null; val a5: ActivityResultCallback = null; val a6: ContextCompat = null; val a7: PackageManager = null; val a8: Manifest = null; val a9: PermissionChecker = null; val a10: AppOpsManager = null; val a11: AppOpsManagerCompat = null; val a12: PermissionManager = null; val a13: PermissionInfo = null; val a14: PermissionGroupInfo = null; val a15: Permission = null; val a16: Permissions = null; val a17: PermissionCollection = null; val a18: BasicPermission = null; val a19: AllPermission = null; val a20: FilePermission = null; val a21: SocketPermission = null; val a22: NetPermission = null; val a23: ReflectPermission = null; val a24: RuntimePermission = null; val a25: SecurityPermission = null; val a26: PropertyPermission = null; val a27: SerializablePermission = null; val a28: SQLPermission = null; val a29: AudioPermission = null; val a30: AuthPermission = null; val a31: DelegationPermission = null; val a32: AWTPermission = null; val a33: AccessController = null; val a34: ProtectionDomain = null; val a35: PermissionEvaluator = null; val a36: GrantedAuthority = null; val a37: SimpleGrantedAuthority = null; val a38: WildcardPermission = null; val a39: PermissionToken = null; val a40: PermissionListener = null; val a41: MultiplePermissionsListener = null; val a42: PermissionDeniedResponse = null; val a43: PermissionGrantedResponse = null; val a44: PermissionRequest = null; val a45: MultiplePermissionsReport = null; val a46: EasyPermissions = null; val a47: PermissionCallbacks = null; val a48: RationaleCallbacks = null; val a49: AppSettingsDialog = null; val a50: NeedsPermission = null; val a51: OnShowRationale = null; val a52: OnPermissionDenied = null; val a53: OnNeverAskAgain = null; val a54: RuntimePermissions = null; val a55: Dexter = null; val a56: PermissionState = null; val a57: MultiplePermissionsState = null; val a58: PermissionStatus = null; val a59: ExperimentalPermissionsApi = null; val a60: OnRequestPermissionsResultCallback = null; val a61: ActivityCompat = null; val a62: PermissionCompat = null; val a63: PermissionGroup = null; val a64: PermissionGroups = null; val a65: OpEntry = null; val a66: PackageOps = null; val a67: PermissionCallback = null; val a68: PermissionResult = null; val a69: PermissionDeniedException = null; val a70: PermissionException = null; val a71: PermissionRationale = null; val a72: PermissionHandler = null; val a73: PermissionControllerManager = null; val a74: RoleManager = null; val a75: PermissionAttribution = null; val a76: AttributionSource = null; val a77: AppPerm = null; val a78: android = null; val a79: androidx = null; val a80: permission = null; val a81: permissions = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "PermissionChecker", "null", "val", "AppOpsManager", "null", "val", "true"),
            keywords("val a: PermissionChecker = null; val b: AppOpsManager = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: PermissionChecker = null; val b: AppOpsManager = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("Permissions", "null", "PermissionStatus", "null", "BasePermission", "null", "BasePlatformPermission", "null", "Permission", "null", "PermissionInfo", "null", "PermissionManager", "null", "IPermissionManager", "null", "PermissionDefinition", "null", "PermissionDefinitionProvider", "null", "PermissionGrant", "null", "AppCapability", "null", "AppCapabilityAccessStatus", "null", "DeviceAccessInformation", "null", "DeviceAccessStatus", "null", "GeolocationAccessStatus", "null", "PermissionChecker", "null", "AppOpsManager", "null", "ActivityCompat", "null", "ContextCompat", "null", "CLLocationManager", "null", "AVCaptureDevice", "null", "UNUserNotificationCenter", "null", "PHPhotoLibrary", "null", "PermissionState", "null", "PermissionType", "null", "PermissionException", "null", "PermissionDeniedException", "null", "PermissionHandler", "null", "PermissionService", "null", "PermissionRequirement", "null", "PermissionEvaluator", "null", "GrantedAuthority", "null", "WildcardPermission", "null", "LocationPermission", "null", "CameraPermission", "null", "MicrophonePermission", "null", "NotificationPermission", "null", "StoragePermission", "null", "ContactsPermission", "null", "CalendarPermission", "null", "BluetoothPermission", "null", "PermissionGroup", "null", "PermissionResult", "null", "PermissionRequest", "null", "PermissionCallback", "null", "PermissionRationale", "null", "PermissionsAndroid", "null", "null", "null", "Windows", "null", "null", "null", "bool", "true"),
            keywords("Permissions a0 = null; PermissionStatus a1 = null; BasePermission a2 = null; BasePlatformPermission a3 = null; Permission a4 = null; PermissionInfo a5 = null; PermissionManager a6 = null; IPermissionManager a7 = null; PermissionDefinition a8 = null; PermissionDefinitionProvider a9 = null; PermissionGrant a10 = null; AppCapability a11 = null; AppCapabilityAccessStatus a12 = null; DeviceAccessInformation a13 = null; DeviceAccessStatus a14 = null; GeolocationAccessStatus a15 = null; PermissionChecker a16 = null; AppOpsManager a17 = null; ActivityCompat a18 = null; ContextCompat a19 = null; CLLocationManager a20 = null; AVCaptureDevice a21 = null; UNUserNotificationCenter a22 = null; PHPhotoLibrary a23 = null; PermissionState a24 = null; PermissionType a25 = null; PermissionException a26 = null; PermissionDeniedException a27 = null; PermissionHandler a28 = null; PermissionService a29 = null; PermissionRequirement a30 = null; PermissionEvaluator a31 = null; GrantedAuthority a32 = null; WildcardPermission a33 = null; LocationPermission a34 = null; CameraPermission a35 = null; MicrophonePermission a36 = null; NotificationPermission a37 = null; StoragePermission a38 = null; ContactsPermission a39 = null; CalendarPermission a40 = null; BluetoothPermission a41 = null; PermissionGroup a42 = null; PermissionResult a43 = null; PermissionRequest a44 = null; PermissionCallback a45 = null; PermissionRationale a46 = null; PermissionsAndroid a47 = null; AppPerm a48 = null; Microsoft a49 = null; Windows a50 = null; Maui a51 = null; permission a52 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Permissions a0 = null; PermissionStatus a1 = null; BasePermission a2 = null; BasePlatformPermission a3 = null; Permission a4 = null; PermissionInfo a5 = null; PermissionManager a6 = null; IPermissionManager a7 = null; PermissionDefinition a8 = null; PermissionDefinitionProvider a9 = null; PermissionGrant a10 = null; AppCapability a11 = null; AppCapabilityAccessStatus a12 = null; DeviceAccessInformation a13 = null; DeviceAccessStatus a14 = null; GeolocationAccessStatus a15 = null; PermissionChecker a16 = null; AppOpsManager a17 = null; ActivityCompat a18 = null; ContextCompat a19 = null; CLLocationManager a20 = null; AVCaptureDevice a21 = null; UNUserNotificationCenter a22 = null; PHPhotoLibrary a23 = null; PermissionState a24 = null; PermissionType a25 = null; PermissionException a26 = null; PermissionDeniedException a27 = null; PermissionHandler a28 = null; PermissionService a29 = null; PermissionRequirement a30 = null; PermissionEvaluator a31 = null; GrantedAuthority a32 = null; WildcardPermission a33 = null; LocationPermission a34 = null; CameraPermission a35 = null; MicrophonePermission a36 = null; NotificationPermission a37 = null; StoragePermission a38 = null; ContactsPermission a39 = null; CalendarPermission a40 = null; BluetoothPermission a41 = null; PermissionGroup a42 = null; PermissionResult a43 = null; PermissionRequest a44 = null; PermissionCallback a45 = null; PermissionRationale a46 = null; PermissionsAndroid a47 = null; AppPerm a48 = null; Microsoft a49 = null; Windows a50 = null; Maui a51 = null; permission a52 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("Permissions", "null", "PermissionStatus", "null", "bool", "true"),
            keywords("Permissions a = null; PermissionStatus b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Permissions a = null; PermissionStatus b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("ActivityResultLauncher", "null", "RequestPermission", "null", "RequestMultiplePermissions", "null", "ActivityResult", "null", "ActivityResultContract", "null", "ActivityResultCallback", "null", "ContextCompat", "null", "PackageManager", "null", "Manifest", "null", "PermissionChecker", "null", "AppOpsManager", "null", "AppOpsManagerCompat", "null", "PermissionManager", "null", "PermissionInfo", "null", "PermissionGroupInfo", "null", "Permission", "null", "Permissions", "null", "PermissionCollection", "null", "BasicPermission", "null", "AllPermission", "null", "FilePermission", "null", "SocketPermission", "null", "NetPermission", "null", "ReflectPermission", "null", "RuntimePermission", "null", "SecurityPermission", "null", "PropertyPermission", "null", "SerializablePermission", "null", "SQLPermission", "null", "AudioPermission", "null", "AuthPermission", "null", "DelegationPermission", "null", "AWTPermission", "null", "AccessController", "null", "ProtectionDomain", "null", "PermissionEvaluator", "null", "GrantedAuthority", "null", "SimpleGrantedAuthority", "null", "WildcardPermission", "null", "PermissionToken", "null", "PermissionListener", "null", "MultiplePermissionsListener", "null", "PermissionDeniedResponse", "null", "PermissionGrantedResponse", "null", "PermissionRequest", "null", "MultiplePermissionsReport", "null", "EasyPermissions", "null", "PermissionCallbacks", "null", "RationaleCallbacks", "null", "AppSettingsDialog", "null", "NeedsPermission", "null", "OnShowRationale", "null", "OnPermissionDenied", "null", "OnNeverAskAgain", "null", "RuntimePermissions", "null", "Dexter", "null", "PermissionState", "null", "MultiplePermissionsState", "null", "PermissionStatus", "null", "ExperimentalPermissionsApi", "null", "OnRequestPermissionsResultCallback", "null", "ActivityCompat", "null", "PermissionCompat", "null", "PermissionGroup", "null", "PermissionGroups", "null", "OpEntry", "null", "PackageOps", "null", "PermissionCallback", "null", "PermissionResult", "null", "PermissionDeniedException", "null", "PermissionException", "null", "PermissionRationale", "null", "PermissionHandler", "null", "PermissionControllerManager", "null", "RoleManager", "null", "PermissionAttribution", "null", "AttributionSource", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("ActivityResultLauncher a0 = null; RequestPermission a1 = null; RequestMultiplePermissions a2 = null; ActivityResult a3 = null; ActivityResultContract a4 = null; ActivityResultCallback a5 = null; ContextCompat a6 = null; PackageManager a7 = null; Manifest a8 = null; PermissionChecker a9 = null; AppOpsManager a10 = null; AppOpsManagerCompat a11 = null; PermissionManager a12 = null; PermissionInfo a13 = null; PermissionGroupInfo a14 = null; Permission a15 = null; Permissions a16 = null; PermissionCollection a17 = null; BasicPermission a18 = null; AllPermission a19 = null; FilePermission a20 = null; SocketPermission a21 = null; NetPermission a22 = null; ReflectPermission a23 = null; RuntimePermission a24 = null; SecurityPermission a25 = null; PropertyPermission a26 = null; SerializablePermission a27 = null; SQLPermission a28 = null; AudioPermission a29 = null; AuthPermission a30 = null; DelegationPermission a31 = null; AWTPermission a32 = null; AccessController a33 = null; ProtectionDomain a34 = null; PermissionEvaluator a35 = null; GrantedAuthority a36 = null; SimpleGrantedAuthority a37 = null; WildcardPermission a38 = null; PermissionToken a39 = null; PermissionListener a40 = null; MultiplePermissionsListener a41 = null; PermissionDeniedResponse a42 = null; PermissionGrantedResponse a43 = null; PermissionRequest a44 = null; MultiplePermissionsReport a45 = null; EasyPermissions a46 = null; PermissionCallbacks a47 = null; RationaleCallbacks a48 = null; AppSettingsDialog a49 = null; NeedsPermission a50 = null; OnShowRationale a51 = null; OnPermissionDenied a52 = null; OnNeverAskAgain a53 = null; RuntimePermissions a54 = null; Dexter a55 = null; PermissionState a56 = null; MultiplePermissionsState a57 = null; PermissionStatus a58 = null; ExperimentalPermissionsApi a59 = null; OnRequestPermissionsResultCallback a60 = null; ActivityCompat a61 = null; PermissionCompat a62 = null; PermissionGroup a63 = null; PermissionGroups a64 = null; OpEntry a65 = null; PackageOps a66 = null; PermissionCallback a67 = null; PermissionResult a68 = null; PermissionDeniedException a69 = null; PermissionException a70 = null; PermissionRationale a71 = null; PermissionHandler a72 = null; PermissionControllerManager a73 = null; RoleManager a74 = null; PermissionAttribution a75 = null; AttributionSource a76 = null; AppPerm a77 = null; android a78 = null; androidx a79 = null; permission a80 = null; permissions a81 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("ActivityResultLauncher a0 = null; RequestPermission a1 = null; RequestMultiplePermissions a2 = null; ActivityResult a3 = null; ActivityResultContract a4 = null; ActivityResultCallback a5 = null; ContextCompat a6 = null; PackageManager a7 = null; Manifest a8 = null; PermissionChecker a9 = null; AppOpsManager a10 = null; AppOpsManagerCompat a11 = null; PermissionManager a12 = null; PermissionInfo a13 = null; PermissionGroupInfo a14 = null; Permission a15 = null; Permissions a16 = null; PermissionCollection a17 = null; BasicPermission a18 = null; AllPermission a19 = null; FilePermission a20 = null; SocketPermission a21 = null; NetPermission a22 = null; ReflectPermission a23 = null; RuntimePermission a24 = null; SecurityPermission a25 = null; PropertyPermission a26 = null; SerializablePermission a27 = null; SQLPermission a28 = null; AudioPermission a29 = null; AuthPermission a30 = null; DelegationPermission a31 = null; AWTPermission a32 = null; AccessController a33 = null; ProtectionDomain a34 = null; PermissionEvaluator a35 = null; GrantedAuthority a36 = null; SimpleGrantedAuthority a37 = null; WildcardPermission a38 = null; PermissionToken a39 = null; PermissionListener a40 = null; MultiplePermissionsListener a41 = null; PermissionDeniedResponse a42 = null; PermissionGrantedResponse a43 = null; PermissionRequest a44 = null; MultiplePermissionsReport a45 = null; EasyPermissions a46 = null; PermissionCallbacks a47 = null; RationaleCallbacks a48 = null; AppSettingsDialog a49 = null; NeedsPermission a50 = null; OnShowRationale a51 = null; OnPermissionDenied a52 = null; OnNeverAskAgain a53 = null; RuntimePermissions a54 = null; Dexter a55 = null; PermissionState a56 = null; MultiplePermissionsState a57 = null; PermissionStatus a58 = null; ExperimentalPermissionsApi a59 = null; OnRequestPermissionsResultCallback a60 = null; ActivityCompat a61 = null; PermissionCompat a62 = null; PermissionGroup a63 = null; PermissionGroups a64 = null; OpEntry a65 = null; PackageOps a66 = null; PermissionCallback a67 = null; PermissionResult a68 = null; PermissionDeniedException a69 = null; PermissionException a70 = null; PermissionRationale a71 = null; PermissionHandler a72 = null; PermissionControllerManager a73 = null; RoleManager a74 = null; PermissionAttribution a75 = null; AttributionSource a76 = null; AppPerm a77 = null; android a78 = null; androidx a79 = null; permission a80 = null; permissions a81 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("PermissionChecker", "null", "AppOpsManager", "null", "def", "true"),
            keywords("PermissionChecker a = null; AppOpsManager b = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("PermissionChecker a = null; AppOpsManager b = null; def y = true", SyntaxLanguage.GROOVY)
        )
    }

    @Test
    fun perm331ObjcHtmlPythonConfirm() {
        // v0.1.331 perm audit: ObjC CLAuthorizationStatus and PHPhotoLibrary dye; HTML input and type dye as before, Python Permission stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("CLLocationManager", "nil", "CLAuthorizationStatus", "nil", "CLLocationManagerDelegate", "nil", "AVCaptureDevice", "nil", "AVMediaType", "nil", "AVAuthorizationStatus", "nil", "UNUserNotificationCenter", "nil", "UNAuthorizationOptions", "nil", "UNAuthorizationStatus", "nil", "UNNotificationSettings", "nil", "PHPhotoLibrary", "nil", "PHAuthorizationStatus", "nil", "PHAccessLevel", "nil", "CNContactStore", "nil", "CNAuthorizationStatus", "nil", "EKEventStore", "nil", "EKAuthorizationStatus", "nil", "EKEntityType", "nil", "HKHealthStore", "nil", "HKAuthorizationStatus", "nil", "HKObjectType", "nil", "CMMotionActivityManager", "nil", "CMAuthorizationStatus", "nil", "CBManager", "nil", "CBManagerAuthorization", "nil", "CBCentralManager", "nil", "ATTrackingManager", "nil", "MPMediaLibrary", "nil", "MPMediaLibraryAuthorizationStatus", "nil", "SFSpeechRecognizer", "nil", "SFSpeechRecognizerAuthorizationStatus", "nil", "INPreferences", "nil", "INSiriAuthorizationStatus", "nil", "Permission", "nil", "PermissionStatus", "nil", "PermissionManager", "nil", "LocationPermission", "nil", "CameraPermission", "nil", "NotificationPermission", "nil", "NFCNDEFReaderSession", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CLLocationManager *a0 = nil; CLAuthorizationStatus *a1 = nil; CLLocationManagerDelegate *a2 = nil; AVCaptureDevice *a3 = nil; AVMediaType *a4 = nil; AVAuthorizationStatus *a5 = nil; UNUserNotificationCenter *a6 = nil; UNAuthorizationOptions *a7 = nil; UNAuthorizationStatus *a8 = nil; UNNotificationSettings *a9 = nil; PHPhotoLibrary *a10 = nil; PHAuthorizationStatus *a11 = nil; PHAccessLevel *a12 = nil; CNContactStore *a13 = nil; CNAuthorizationStatus *a14 = nil; EKEventStore *a15 = nil; EKAuthorizationStatus *a16 = nil; EKEntityType *a17 = nil; HKHealthStore *a18 = nil; HKAuthorizationStatus *a19 = nil; HKObjectType *a20 = nil; CMMotionActivityManager *a21 = nil; CMAuthorizationStatus *a22 = nil; CBManager *a23 = nil; CBManagerAuthorization *a24 = nil; CBCentralManager *a25 = nil; ATTrackingManager *a26 = nil; MPMediaLibrary *a27 = nil; MPMediaLibraryAuthorizationStatus *a28 = nil; SFSpeechRecognizer *a29 = nil; SFSpeechRecognizerAuthorizationStatus *a30 = nil; INPreferences *a31 = nil; INSiriAuthorizationStatus *a32 = nil; Permission *a33 = nil; PermissionStatus *a34 = nil; PermissionManager *a35 = nil; LocationPermission *a36 = nil; CameraPermission *a37 = nil; NotificationPermission *a38 = nil; NFCNDEFReaderSession *a39 = nil; AppPerm *a40 = nil; CoreLocation *a41 = nil; AVFoundation *a42 = nil; permission *a43 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CLLocationManager *a0 = nil; CLAuthorizationStatus *a1 = nil; CLLocationManagerDelegate *a2 = nil; AVCaptureDevice *a3 = nil; AVMediaType *a4 = nil; AVAuthorizationStatus *a5 = nil; UNUserNotificationCenter *a6 = nil; UNAuthorizationOptions *a7 = nil; UNAuthorizationStatus *a8 = nil; UNNotificationSettings *a9 = nil; PHPhotoLibrary *a10 = nil; PHAuthorizationStatus *a11 = nil; PHAccessLevel *a12 = nil; CNContactStore *a13 = nil; CNAuthorizationStatus *a14 = nil; EKEventStore *a15 = nil; EKAuthorizationStatus *a16 = nil; EKEntityType *a17 = nil; HKHealthStore *a18 = nil; HKAuthorizationStatus *a19 = nil; HKObjectType *a20 = nil; CMMotionActivityManager *a21 = nil; CMAuthorizationStatus *a22 = nil; CBManager *a23 = nil; CBManagerAuthorization *a24 = nil; CBCentralManager *a25 = nil; ATTrackingManager *a26 = nil; MPMediaLibrary *a27 = nil; MPMediaLibraryAuthorizationStatus *a28 = nil; SFSpeechRecognizer *a29 = nil; SFSpeechRecognizerAuthorizationStatus *a30 = nil; INPreferences *a31 = nil; INSiriAuthorizationStatus *a32 = nil; Permission *a33 = nil; PermissionStatus *a34 = nil; PermissionManager *a35 = nil; LocationPermission *a36 = nil; CameraPermission *a37 = nil; NotificationPermission *a38 = nil; NFCNDEFReaderSession *a39 = nil; AppPerm *a40 = nil; CoreLocation *a41 = nil; AVFoundation *a42 = nil; permission *a43 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("CLLocationManager", "nil", "AVCaptureDevice", "nil", "BOOL", "YES"),
            keywords("CLLocationManager *a = nil; AVCaptureDevice *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CLLocationManager *a = nil; AVCaptureDevice *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("<input", "type", "<script", "</script"),
            keywords("<input type=\"file\"><script>const a = window;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"file\""),
            strings("<input type=\"file\"><script>const a = window;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<input", "type"),
            keywords("<input type=\"file\">", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"file\""),
            strings("<input type=\"file\">", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("True"),
            keywords("a = Permission\nb = PermissionStatus\nc = AppPerm\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Permission\nb = PermissionStatus\nc = AppPerm\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = Permission\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Permission\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: Permission = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: Permission = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 331\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 331\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 331\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 331\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = Permission\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Permission\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 331; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 331; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 331\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 331\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 331\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 331\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 331; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 331; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 331; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 331; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            listOf("a", "color"),
            keywords("a { color: black; }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf<String>(),
            strings("a { color: black; }", SyntaxLanguage.CSS)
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
            keywords("Permission true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("Permission true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("Permission true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("Permission true", SyntaxLanguage.PLAIN)
        )
    }
}
