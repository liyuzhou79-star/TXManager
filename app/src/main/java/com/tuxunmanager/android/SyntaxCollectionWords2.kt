package com.tuxunmanager.android

/**
 * v0.1.309 state management audit word additions, kept in
 * their own file: SyntaxCollectionWords.kt has grown so many
 * word groups that its class initializer hit the JVM method
 * size limit (Method too large, probe compile), so new word
 * groups land here and the tables in SyntaxHighlight.kt union
 * them in. Same colors, same lookup — only the storage moved.
 */

/** State management words beside the previous audit set. (v0.1.309 state management audit). */
internal val KOTLIN_STATE_WORDS = KOTLIN_VALID_WORDS + setOf(
    "ViewModel", "AndroidViewModel", "SavedStateHandle", "SavedStateRegistry",
    "SavedStateRegistryOwner", "LifecycleOwner", "Lifecycle", "LifecycleEventObserver",
    "LifecycleObserver", "DefaultLifecycleObserver", "LifecycleCoroutineScope", "State",
    "MutableState", "SnapshotStateList", "SnapshotStateMap", "collectAsState",
    "collectAsStateWithLifecycle", "StateRestorationTester"
)

/** State management words beside the previous audit set. (v0.1.309 state management audit). */
internal val JAVA_STATE_WORDS = JAVA_VALID_WORDS + setOf(
    "ViewModel", "AndroidViewModel", "SavedStateHandle", "LifecycleOwner",
    "Lifecycle", "LifecycleObserver", "LiveData", "MutableLiveData",
    "MediatorLiveData", "Transformations", "Observer", "ViewModelProvider",
    "ViewModelStore", "ViewModelStoreOwner", "SavedStateViewModelFactory", "AbstractSavedStateViewModelFactory",
    "CreationExtras", "SavedStateRegistry", "SavedStateRegistryController"
)

/** State management words beside the previous audit set. (v0.1.309 state management audit). */
internal val JAVASCRIPT_STATE_WORDS = JAVASCRIPT_VALID_WORDS + setOf(
    "Store", "Dispatch", "Action", "Reducer",
    "Middleware"
)

/** State management words beside the previous audit set. (v0.1.309 state management audit). */
internal val SWIFT_STATE_WORDS = SWIFT_VALID_WORDS + setOf(
    "ObservableObject", "Bindable", "Observable", "ObservationRegistrar",
    "AppStorage", "SceneStorage", "GestureState", "Namespace"
)

/** State management words beside the previous audit set. (v0.1.309 state management audit). */
internal val DART_STATE_WORDS = DART_VALID_WORDS + setOf(
    "ChangeNotifier", "ValueNotifier", "ValueListenableBuilder", "InheritedWidget",
    "InheritedModel", "Provider", "Consumer", "Selector",
    "MultiProvider", "ChangeNotifierProvider", "ValueListenableProvider", "ListenableProvider",
    "StreamProvider", "FutureProvider", "ProxyProvider", "Bloc",
    "Cubit", "BlocBuilder", "BlocListener", "BlocConsumer",
    "BlocProvider", "MultiBlocProvider"
)

/** State management words beside the previous audit set. (v0.1.309 state management audit). */
internal val SCALA_STATE_WORDS = SCALA_VALID_WORDS + setOf(
    "ViewModel", "AndroidViewModel", "SavedStateHandle", "LifecycleOwner",
    "Lifecycle", "LifecycleObserver", "LiveData", "MutableLiveData",
    "MediatorLiveData", "Transformations", "Observer", "ViewModelProvider",
    "ViewModelStore", "ViewModelStoreOwner", "SavedStateViewModelFactory", "AbstractSavedStateViewModelFactory",
    "CreationExtras", "SavedStateRegistry", "SavedStateRegistryController"
)

/** State management words beside the previous audit set. (v0.1.309 state management audit). */
internal val CSHARP_STATE_WORDS = CSHARP_VALID_WORDS + setOf(
    "INotifyPropertyChanged", "PropertyChangedEventArgs", "PropertyChangedEventHandler", "ObservableCollection",
    "ObservableObject", "ObservableProperty", "RelayCommand", "AsyncRelayCommand",
    "ICommand", "BindableObject", "ViewModelBase", "INotifyCollectionChanged",
    "NotifyCollectionChangedEventArgs", "DependencyObject", "DependencyProperty", "DependencyPropertyChangedEventArgs",
    "FrameworkPropertyMetadata"
)

/** State management words beside the previous audit set. (v0.1.309 state management audit). */
internal val GROOVY_STATE_WORDS = GROOVY_VALID_WORDS + setOf(
    "ViewModel", "AndroidViewModel", "SavedStateHandle", "LifecycleOwner",
    "Lifecycle", "LifecycleObserver", "LiveData", "MutableLiveData",
    "MediatorLiveData", "Transformations", "Observer", "ViewModelProvider",
    "ViewModelStore", "ViewModelStoreOwner", "SavedStateViewModelFactory", "AbstractSavedStateViewModelFactory",
    "CreationExtras", "SavedStateRegistry", "SavedStateRegistryController"
)

/** State management words beside the previous audit set. (v0.1.309 state management audit). */
internal val OBJECTIVE_C_STATE_WORDS = OBJECTIVE_C_VALID_WORDS + setOf(
    "NSKeyValueObserving"
)

/** Navigation and routing words beside the previous audit set. (v0.1.310 navigation and routing audit). */
internal val KOTLIN_NAV_WORDS = KOTLIN_STATE_WORDS + setOf(
    "NavController", "NavHost", "NavGraph", "NavDestination",
    "NavBackStackEntry", "NavOptions", "NavOptionsBuilder", "NavType",
    "NavArgument", "NavDeepLink", "NavDeepLinkRequest", "NavAction",
    "NavInflater", "rememberNavController", "NavHostController", "NavGraphBuilder",
    "NavControllerViewModel"
)

/** Navigation and routing words beside the previous audit set. (v0.1.310 navigation and routing audit). */
internal val JAVA_NAV_WORDS = JAVA_STATE_WORDS + setOf(
    "NavController", "NavGraph", "NavDestination", "NavBackStackEntry",
    "NavOptions", "NavType", "NavArgument", "NavDeepLink",
    "NavDeepLinkRequest", "NavAction", "NavInflater", "Navigation",
    "FragmentNavigator", "ActivityNavigator", "DialogFragmentNavigator", "NavHostFragment",
    "NavDeepLinkBuilder"
)

/** Navigation and routing words beside the previous audit set. (v0.1.310 navigation and routing audit). */
internal val JAVASCRIPT_NAV_WORDS = JAVASCRIPT_STATE_WORDS + setOf(
    "BrowserRouter", "HashRouter", "Routes", "Route",
    "Link", "NavLink", "Navigate", "Outlet",
    "useNavigate", "useLocation", "useParams", "useSearchParams",
    "createRouter", "createWebHistory", "RouterLink", "RouterView"
)

/** Navigation and routing words beside the previous audit set. (v0.1.310 navigation and routing audit). */
internal val SWIFT_NAV_WORDS = SWIFT_STATE_WORDS + setOf(
    "NavigationSplitView", "NavigationLink", "NavigationPath", "TabView",
    "Tab", "NavigationBarTitleDisplayMode", "NavigationSplitViewVisibility", "NavigationSplitViewStyle",
    "BalancedNavigationSplitViewStyle", "ProminentDetailNavigationSplitViewStyle", "NavigationBarItem", "UINavigationController",
    "UINavigationBar", "UINavigationItem", "UITabBarController", "UITabBar",
    "UITabBarItem"
)

/** Navigation and routing words beside the previous audit set. (v0.1.310 navigation and routing audit). */
internal val DART_NAV_WORDS = DART_STATE_WORDS + setOf(
    "NavigatorState", "Route", "MaterialPageRoute", "CupertinoPageRoute",
    "PageRouteBuilder", "RouteSettings", "RouteObserver", "RouteAware",
    "PageRoute", "ModalRoute", "TransitionRoute", "OverlayRoute",
    "LocalHistoryRoute", "GoRouter", "GoRoute", "ShellRoute",
    "StatefulShellRoute", "GoRouterState", "RouteMatch", "RouteMatchList"
)

/** Navigation and routing words beside the previous audit set. (v0.1.310 navigation and routing audit). */
internal val SCALA_NAV_WORDS = SCALA_STATE_WORDS + setOf(
    "NavController", "NavGraph", "NavDestination", "NavBackStackEntry",
    "NavOptions", "NavType", "NavArgument", "NavDeepLink",
    "NavDeepLinkRequest", "NavAction", "NavInflater", "Navigation",
    "FragmentNavigator", "ActivityNavigator", "DialogFragmentNavigator", "NavHostFragment",
    "NavDeepLinkBuilder"
)

/** Navigation and routing words beside the previous audit set. (v0.1.310 navigation and routing audit). */
internal val CSHARP_NAV_WORDS = CSHARP_STATE_WORDS + setOf(
    "NavigationManager", "NavigationContext", "NavigationService", "NavigationPage",
    "Shell", "ShellContent", "ShellItem", "ShellSection",
    "TabBar", "FlyoutItem", "MenuItem", "Routing",
    "RouteFactory", "NavigationEventArgs", "NavigatingCancelEventArgs", "NavigatedEventArgs",
    "UriMapper", "NavigationView", "NavigationViewItem", "BreadcrumbBar",
    "BreadcrumbBarItem"
)

/** Navigation and routing words beside the previous audit set. (v0.1.310 navigation and routing audit). */
internal val GROOVY_NAV_WORDS = GROOVY_STATE_WORDS + setOf(
    "NavController", "NavGraph", "NavDestination", "NavBackStackEntry",
    "NavOptions", "NavType", "NavArgument", "NavDeepLink",
    "NavDeepLinkRequest", "NavAction", "NavInflater", "Navigation",
    "FragmentNavigator", "ActivityNavigator", "DialogFragmentNavigator", "NavHostFragment",
    "NavDeepLinkBuilder"
)

/** Navigation and routing words beside the previous audit set. (v0.1.310 navigation and routing audit). */
internal val OBJECTIVE_C_NAV_WORDS = OBJECTIVE_C_STATE_WORDS + setOf(
    "UINavigationController", "UINavigationBar", "UINavigationItem", "UITabBarController",
    "UITabBar", "UITabBarItem"
)

/** Camera and media capture words beside the previous audit set. (v0.1.311 camera and media capture audit). */
internal val KOTLIN_CAM_WORDS = KOTLIN_NAV_WORDS + setOf(
    "CameraManager", "CameraDevice", "CameraCharacteristics", "CaptureRequest",
    "CaptureResult", "TotalCaptureResult", "CameraCaptureSession", "ImageReader",
    "Image", "ImageWriter", "MediaRecorder", "MediaCodec",
    "MediaCodecList", "MediaFormat", "MediaMuxer", "MediaExtractor",
    "AudioRecord", "AudioTrack", "AudioManager", "AudioFormat",
    "CamcorderProfile", "Camera", "CameraInfo", "CameraParameters",
    "SurfaceTexture", "SurfaceHolder", "PreviewView", "ProcessCameraProvider",
    "CameraSelector", "Preview", "ImageCapture", "ImageAnalysis",
    "VideoCapture", "Recorder", "Recording", "CameraX"
)

/** Camera and media capture words beside the previous audit set. (v0.1.311 camera and media capture audit). */
internal val JAVA_CAM_WORDS = JAVA_NAV_WORDS + setOf(
    "CameraManager", "CameraDevice", "CameraCharacteristics", "CaptureRequest",
    "CaptureResult", "TotalCaptureResult", "CameraCaptureSession", "ImageReader",
    "Image", "ImageWriter", "MediaRecorder", "MediaCodec",
    "MediaCodecList", "MediaFormat", "MediaMuxer", "MediaExtractor",
    "AudioRecord", "AudioTrack", "AudioManager", "AudioFormat",
    "CamcorderProfile", "Camera", "CameraInfo", "CameraParameters",
    "SurfaceTexture", "SurfaceHolder", "PreviewView", "ProcessCameraProvider",
    "CameraSelector", "Preview", "ImageCapture", "ImageAnalysis",
    "VideoCapture", "Recorder", "Recording", "CameraX"
)

/** Camera and media capture words beside the previous audit set. (v0.1.311 camera and media capture audit). */
internal val JAVASCRIPT_CAM_WORDS = JAVASCRIPT_NAV_WORDS + setOf(
    "MediaDevices", "MediaStream", "MediaStreamTrack", "MediaRecorder",
    "MediaSource", "SourceBuffer", "ImageCapture", "MediaCapabilities",
    "MediaSettingsRange", "ConstrainBoolean", "ConstrainDOMString", "ConstrainDouble",
    "ConstrainLong", "ConstrainULong", "MediaTrackConstraints", "MediaTrackSettings",
    "MediaTrackSupportedConstraints", "MediaDeviceInfo", "InputDeviceInfo", "OverconstrainedError"
)

/** Camera and media capture words beside the previous audit set. (v0.1.311 camera and media capture audit). */
internal val SWIFT_CAM_WORDS = SWIFT_NAV_WORDS + setOf(
    "AVCaptureSession", "AVCaptureDevice", "AVCaptureDeviceInput", "AVCapturePhotoOutput",
    "AVCapturePhoto", "AVCaptureVideoPreviewLayer", "AVCaptureMovieFileOutput", "AVCaptureAudioDataOutput",
    "AVCaptureVideoDataOutput", "AVCaptureMetadataOutput", "AVCaptureConnection", "AVCaptureInput",
    "AVCaptureOutput", "AVAudioRecorder", "AVAudioEngine", "AVAssetWriter",
    "AVAssetReader", "AVCaptureDeviceDiscoverySession", "AVCapturePhotoSettings"
)

/** Camera and media capture words beside the previous audit set. (v0.1.311 camera and media capture audit). */
internal val DART_CAM_WORDS = DART_NAV_WORDS + setOf(
    "CameraController", "CameraDescription", "CameraPreview", "CameraImage",
    "CameraValue", "CameraException", "ImagePicker", "XFile",
    "PickedFile", "VideoPlayerController", "VideoPlayerValue", "ChewieController",
    "AudioRecorder", "RecordConfig", "Amplitude", "AudioPlayer",
    "Source", "DeviceFileSource", "UrlSource", "AssetSource",
    "BytesSource"
)

/** Camera and media capture words beside the previous audit set. (v0.1.311 camera and media capture audit). */
internal val SCALA_CAM_WORDS = SCALA_NAV_WORDS + setOf(
    "CameraManager", "CameraDevice", "CameraCharacteristics", "CaptureRequest",
    "CaptureResult", "TotalCaptureResult", "CameraCaptureSession", "ImageReader",
    "Image", "ImageWriter", "MediaRecorder", "MediaCodec",
    "MediaCodecList", "MediaFormat", "MediaMuxer", "MediaExtractor",
    "AudioRecord", "AudioTrack", "AudioManager", "AudioFormat",
    "CamcorderProfile", "Camera", "CameraInfo", "CameraParameters",
    "SurfaceTexture", "SurfaceHolder", "PreviewView", "ProcessCameraProvider",
    "CameraSelector", "Preview", "ImageCapture", "ImageAnalysis",
    "VideoCapture", "Recorder", "Recording", "CameraX"
)

/** Camera and media capture words beside the previous audit set. (v0.1.311 camera and media capture audit). */
internal val CSHARP_CAM_WORDS = CSHARP_NAV_WORDS + setOf(
    "MediaCapture", "MediaCaptureInitializationSettings", "MediaEncodingProfile", "MediaDevice",
    "VideoDeviceController", "AudioDeviceController", "CameraCaptureUI", "CameraCaptureUIMode",
    "MediaCaptureFailedEventArgs", "MediaCapturePauseBehavior", "MediaCaptureStopBehavior", "AdvancedPhotoCapture",
    "LowLagPhotoCapture", "LowLagMediaRecording", "MediaCaptureVideoProfile", "MediaCaptureVideoProfileMediaDescription"
)

/** Camera and media capture words beside the previous audit set. (v0.1.311 camera and media capture audit). */
internal val GROOVY_CAM_WORDS = GROOVY_NAV_WORDS + setOf(
    "CameraManager", "CameraDevice", "CameraCharacteristics", "CaptureRequest",
    "CaptureResult", "TotalCaptureResult", "CameraCaptureSession", "ImageReader",
    "Image", "ImageWriter", "MediaRecorder", "MediaCodec",
    "MediaCodecList", "MediaFormat", "MediaMuxer", "MediaExtractor",
    "AudioRecord", "AudioTrack", "AudioManager", "AudioFormat",
    "CamcorderProfile", "Camera", "CameraInfo", "CameraParameters",
    "SurfaceTexture", "SurfaceHolder", "PreviewView", "ProcessCameraProvider",
    "CameraSelector", "Preview", "ImageCapture", "ImageAnalysis",
    "VideoCapture", "Recorder", "Recording", "CameraX"
)

/** Camera and media capture words beside the previous audit set. (v0.1.311 camera and media capture audit). */
internal val OBJECTIVE_C_CAM_WORDS = OBJECTIVE_C_NAV_WORDS + setOf(
    "AVCaptureSession", "AVCaptureDevice", "AVCaptureDeviceInput", "AVCapturePhotoOutput",
    "AVCapturePhoto", "AVCaptureVideoPreviewLayer", "AVCaptureMovieFileOutput", "AVAudioRecorder",
    "AVAudioEngine", "UIImagePickerController", "UIImagePickerControllerDelegate"
)

/** Camera and media capture words beside the previous audit set. (v0.1.311 camera and media capture audit). */
internal val PYTHON_CAM_WORDS = PYTHON_VALID_WORDS + setOf(
    "VideoCapture"
)

/** Connectivity words beside the previous audit set. (v0.1.312 connectivity audit). */
internal val KOTLIN_CONN_WORDS = KOTLIN_CAM_WORDS + setOf(
    "BluetoothAdapter", "BluetoothDevice", "BluetoothSocket", "BluetoothServerSocket",
    "BluetoothGatt", "BluetoothGattCharacteristic", "BluetoothGattService", "BluetoothGattDescriptor",
    "BluetoothGattCallback", "BluetoothGattServer", "BluetoothGattServerCallback", "BluetoothManager",
    "BluetoothProfile", "BluetoothClass", "BluetoothHeadset", "BluetoothA2dp",
    "BluetoothHidDevice", "BluetoothLeScanner", "ScanCallback", "ScanResult",
    "ScanSettings", "ScanFilter", "AdvertiseData", "AdvertiseSettings",
    "BluetoothLeAdvertiser", "NfcAdapter", "NdefMessage", "NdefRecord",
    "Tag", "IsoDep", "MifareClassic", "MifareUltralight",
    "NfcA", "NfcB", "NfcF", "NfcV",
    "UsbManager", "UsbDevice", "UsbInterface", "UsbEndpoint",
    "UsbDeviceConnection", "UsbRequest", "UsbAccessory", "WifiManager",
    "WifiInfo", "WifiConfiguration", "WifiNetworkSpecifier", "WifiNetworkSuggestion",
    "ConnectivityManager", "Network", "NetworkCapabilities", "NetworkRequest",
    "NetworkCallback"
)

/** Connectivity words beside the previous audit set. (v0.1.312 connectivity audit). */
internal val JAVA_CONN_WORDS = JAVA_CAM_WORDS + setOf(
    "BluetoothAdapter", "BluetoothDevice", "BluetoothSocket", "BluetoothServerSocket",
    "BluetoothGatt", "BluetoothGattCharacteristic", "BluetoothGattService", "BluetoothGattDescriptor",
    "BluetoothGattCallback", "BluetoothGattServer", "BluetoothGattServerCallback", "BluetoothManager",
    "BluetoothProfile", "BluetoothClass", "BluetoothHeadset", "BluetoothA2dp",
    "BluetoothHidDevice", "BluetoothLeScanner", "ScanCallback", "ScanResult",
    "ScanSettings", "ScanFilter", "AdvertiseData", "AdvertiseSettings",
    "BluetoothLeAdvertiser", "NfcAdapter", "NdefMessage", "NdefRecord",
    "Tag", "IsoDep", "MifareClassic", "MifareUltralight",
    "NfcA", "NfcB", "NfcF", "NfcV",
    "UsbManager", "UsbDevice", "UsbInterface", "UsbEndpoint",
    "UsbDeviceConnection", "UsbRequest", "UsbAccessory", "WifiManager",
    "WifiInfo", "WifiConfiguration", "WifiNetworkSpecifier", "WifiNetworkSuggestion",
    "ConnectivityManager", "Network", "NetworkCapabilities", "NetworkRequest",
    "NetworkCallback"
)

/** Connectivity words beside the previous audit set. (v0.1.312 connectivity audit). */
internal val JAVASCRIPT_CONN_WORDS = JAVASCRIPT_CAM_WORDS + setOf(
    "Bluetooth", "BluetoothDevice", "BluetoothRemoteGATTServer", "BluetoothRemoteGATTService",
    "BluetoothRemoteGATTCharacteristic", "BluetoothRemoteGATTDescriptor", "BluetoothAdvertisingEvent", "NDEFReader",
    "NDEFWriter", "NDEFMessage", "NDEFRecord", "USB",
    "USBDevice", "USBConfiguration", "USBInterface", "USBEndpoint",
    "USBAlternateInterface", "USBInTransferResult", "USBOutTransferResult", "USBIsochronousInTransferResult",
    "NetworkInformation"
)

/** Connectivity words beside the previous audit set. (v0.1.312 connectivity audit). */
internal val SWIFT_CONN_WORDS = SWIFT_CAM_WORDS + setOf(
    "CBCentralManager", "CBPeripheral", "CBPeripheralManager", "CBService",
    "CBCharacteristic", "CBDescriptor", "CBUUID", "CBAdvertisementData",
    "NFCNDEFReaderSession", "NFCTagReaderSession", "NFCNDEFMessage", "NFCNDEFPayload",
    "NWPathMonitor", "NWPath", "NWInterface", "NWParameters"
)

/** Connectivity words beside the previous audit set. (v0.1.312 connectivity audit). */
internal val DART_CONN_WORDS = DART_CAM_WORDS + setOf(
    "BluetoothAdapterState", "BluetoothDevice", "BluetoothCharacteristic", "BluetoothService",
    "BluetoothDescriptor", "ScanResult", "AdvertisementData", "FlutterBluePlus",
    "NfcManager", "NfcTag", "Ndef", "NdefMessage",
    "NdefRecord", "Connectivity", "ConnectivityResult", "NetworkInfo",
    "UsbDevice", "UsbEvent", "UsbPort"
)

/** Connectivity words beside the previous audit set. (v0.1.312 connectivity audit). */
internal val SCALA_CONN_WORDS = SCALA_CAM_WORDS + setOf(
    "BluetoothAdapter", "BluetoothDevice", "BluetoothSocket", "BluetoothServerSocket",
    "BluetoothGatt", "BluetoothGattCharacteristic", "BluetoothGattService", "BluetoothGattDescriptor",
    "BluetoothGattCallback", "BluetoothGattServer", "BluetoothGattServerCallback", "BluetoothManager",
    "BluetoothProfile", "BluetoothClass", "BluetoothHeadset", "BluetoothA2dp",
    "BluetoothHidDevice", "BluetoothLeScanner", "ScanCallback", "ScanResult",
    "ScanSettings", "ScanFilter", "AdvertiseData", "AdvertiseSettings",
    "BluetoothLeAdvertiser", "NfcAdapter", "NdefMessage", "NdefRecord",
    "Tag", "IsoDep", "MifareClassic", "MifareUltralight",
    "NfcA", "NfcB", "NfcF", "NfcV",
    "UsbManager", "UsbDevice", "UsbInterface", "UsbEndpoint",
    "UsbDeviceConnection", "UsbRequest", "UsbAccessory", "WifiManager",
    "WifiInfo", "WifiConfiguration", "WifiNetworkSpecifier", "WifiNetworkSuggestion",
    "ConnectivityManager", "Network", "NetworkCapabilities", "NetworkRequest",
    "NetworkCallback"
)

/** Connectivity words beside the previous audit set. (v0.1.312 connectivity audit). */
internal val CSHARP_CONN_WORDS = CSHARP_CAM_WORDS + setOf(
    "BluetoothDevice", "BluetoothLEDevice", "GattDeviceService", "GattCharacteristic",
    "GattDescriptor", "GattSession", "GattValueChangedEventArgs", "DeviceInformation",
    "DeviceWatcher", "DevicePicker", "ProximityDevice", "PeerFinder",
    "PeerInformation", "NdefMessage", "NdefRecord", "UsbDevice",
    "UsbBulkInPipe", "UsbBulkOutPipe", "UsbControlRequestType", "UsbEndpointDescriptor",
    "UsbInterfaceDescriptor", "UsbConfigurationDescriptor", "NetworkInformation", "ConnectionProfile",
    "NetworkAdapter", "LanIdentifier"
)

/** Connectivity words beside the previous audit set. (v0.1.312 connectivity audit). */
internal val GROOVY_CONN_WORDS = GROOVY_CAM_WORDS + setOf(
    "BluetoothAdapter", "BluetoothDevice", "BluetoothSocket", "BluetoothServerSocket",
    "BluetoothGatt", "BluetoothGattCharacteristic", "BluetoothGattService", "BluetoothGattDescriptor",
    "BluetoothGattCallback", "BluetoothGattServer", "BluetoothGattServerCallback", "BluetoothManager",
    "BluetoothProfile", "BluetoothClass", "BluetoothHeadset", "BluetoothA2dp",
    "BluetoothHidDevice", "BluetoothLeScanner", "ScanCallback", "ScanResult",
    "ScanSettings", "ScanFilter", "AdvertiseData", "AdvertiseSettings",
    "BluetoothLeAdvertiser", "NfcAdapter", "NdefMessage", "NdefRecord",
    "Tag", "IsoDep", "MifareClassic", "MifareUltralight",
    "NfcA", "NfcB", "NfcF", "NfcV",
    "UsbManager", "UsbDevice", "UsbInterface", "UsbEndpoint",
    "UsbDeviceConnection", "UsbRequest", "UsbAccessory", "WifiManager",
    "WifiInfo", "WifiConfiguration", "WifiNetworkSpecifier", "WifiNetworkSuggestion",
    "ConnectivityManager", "Network", "NetworkCapabilities", "NetworkRequest",
    "NetworkCallback"
)

/** Connectivity words beside the previous audit set. (v0.1.312 connectivity audit). */
internal val OBJECTIVE_C_CONN_WORDS = OBJECTIVE_C_CAM_WORDS + setOf(
    "CBCentralManager", "CBPeripheral", "CBPeripheralManager", "CBService",
    "CBCharacteristic", "CBDescriptor", "CBUUID", "NFCNDEFReaderSession",
    "NFCTagReaderSession", "NFCNDEFMessage", "NWPathMonitor"
)

/** Battery and power and vibration words beside the previous audit set. (v0.1.313 battery and power and vibration audit). */
internal val KOTLIN_POWER_WORDS = KOTLIN_CONN_WORDS + setOf(
    "BatteryManager", "PowerManager", "WakeLock", "Vibrator",
    "VibrationEffect", "VibrationAttributes", "VibratorManager", "HapticFeedbackConstants",
    "BatteryStats", "PowerStats", "ThermalService", "PowerManagerInternal",
    "DeviceIdleManager", "JobScheduler", "WorkManager", "WorkRequest",
    "OneTimeWorkRequest", "PeriodicWorkRequest", "Worker", "CoroutineWorker",
    "ListenableWorker", "WorkInfo", "Constraints", "BackoffPolicy",
    "LocalHapticFeedback", "HapticFeedback", "HapticFeedbackType"
)

/** Battery and power and vibration words beside the previous audit set. (v0.1.313 battery and power and vibration audit). */
internal val JAVA_POWER_WORDS = JAVA_CONN_WORDS + setOf(
    "BatteryManager", "PowerManager", "WakeLock", "Vibrator",
    "VibrationEffect", "VibrationAttributes", "VibratorManager", "HapticFeedbackConstants",
    "BatteryStats", "PowerStats", "ThermalService", "PowerManagerInternal",
    "DeviceIdleManager", "JobScheduler", "WorkManager", "WorkRequest",
    "OneTimeWorkRequest", "PeriodicWorkRequest", "Worker", "CoroutineWorker",
    "ListenableWorker", "WorkInfo", "Constraints", "BackoffPolicy",
    "LocalHapticFeedback", "HapticFeedback", "HapticFeedbackType"
)

/** Battery and power and vibration words beside the previous audit set. (v0.1.313 battery and power and vibration audit). */
internal val JAVASCRIPT_POWER_WORDS = JAVASCRIPT_CONN_WORDS + setOf(
    "BatteryManager", "VibrationPattern", "GamepadHapticActuator", "Gamepad",
    "GamepadButton", "GamepadEvent", "GamepadPose"
)

/** Battery and power and vibration words beside the previous audit set. (v0.1.313 battery and power and vibration audit). */
internal val SWIFT_POWER_WORDS = SWIFT_CONN_WORDS + setOf(
    "UIDevice", "CHHapticEngine", "CHHapticPattern", "CHHapticEvent",
    "CHHapticPatternPlayer", "CHHapticAdvancedPatternPlayer", "CHHapticDynamicParameter", "CHHapticParameterCurve",
    "UINotificationFeedbackGenerator", "UIImpactFeedbackGenerator", "UISelectionFeedbackGenerator", "UIFeedbackGenerator"
)

/** Battery and power and vibration words beside the previous audit set. (v0.1.313 battery and power and vibration audit). */
internal val DART_POWER_WORDS = DART_CONN_WORDS + setOf(
    "Battery", "BatteryState", "BatteryPlus", "Vibration",
    "HapticFeedback", "SystemSound", "WakelockPlus", "Wakelock",
    "DeviceInfoPlugin", "AndroidDeviceInfo", "IosDeviceInfo", "PackageInfo",
    "PackageInfoPlus"
)

/** Battery and power and vibration words beside the previous audit set. (v0.1.313 battery and power and vibration audit). */
internal val SCALA_POWER_WORDS = SCALA_CONN_WORDS + setOf(
    "BatteryManager", "PowerManager", "WakeLock", "Vibrator",
    "VibrationEffect", "VibrationAttributes", "VibratorManager", "HapticFeedbackConstants",
    "BatteryStats", "PowerStats", "ThermalService", "PowerManagerInternal",
    "DeviceIdleManager", "JobScheduler", "WorkManager", "WorkRequest",
    "OneTimeWorkRequest", "PeriodicWorkRequest", "Worker", "CoroutineWorker",
    "ListenableWorker", "WorkInfo", "Constraints", "BackoffPolicy",
    "LocalHapticFeedback", "HapticFeedback", "HapticFeedbackType"
)

/** Battery and power and vibration words beside the previous audit set. (v0.1.313 battery and power and vibration audit). */
internal val CSHARP_POWER_WORDS = CSHARP_CONN_WORDS + setOf(
    "Battery", "BatteryStatus", "PowerStatus", "PowerLineStatus",
    "BatteryChargeStatus", "VibrationDevice", "VibrationAccessStatus", "Gamepad",
    "GamepadReading", "GamepadVibration", "RawGameController", "ForceFeedbackMotor",
    "HapticFeedback", "SimpleHapticsController", "SimpleHapticsControllerFeedback", "PowerManager",
    "EnergySaverStatus", "BatteryReport", "AggregateBattery", "BatteryAggregateReport"
)

/** Battery and power and vibration words beside the previous audit set. (v0.1.313 battery and power and vibration audit). */
internal val GROOVY_POWER_WORDS = GROOVY_CONN_WORDS + setOf(
    "BatteryManager", "PowerManager", "WakeLock", "Vibrator",
    "VibrationEffect", "VibrationAttributes", "VibratorManager", "HapticFeedbackConstants",
    "BatteryStats", "PowerStats", "ThermalService", "PowerManagerInternal",
    "DeviceIdleManager", "JobScheduler", "WorkManager", "WorkRequest",
    "OneTimeWorkRequest", "PeriodicWorkRequest", "Worker", "CoroutineWorker",
    "ListenableWorker", "WorkInfo", "Constraints", "BackoffPolicy",
    "LocalHapticFeedback", "HapticFeedback", "HapticFeedbackType"
)

/** Battery and power and vibration words beside the previous audit set. (v0.1.313 battery and power and vibration audit). */
internal val OBJECTIVE_C_POWER_WORDS = OBJECTIVE_C_CONN_WORDS + setOf(
    "UIDevice", "CHHapticEngine", "CHHapticPattern", "CHHapticEvent",
    "UINotificationFeedbackGenerator", "UIImpactFeedbackGenerator", "UISelectionFeedbackGenerator"
)

/** Speech recognition and synthesis words beside the previous audit set. (v0.1.314 speech recognition and synthesis audit). */
internal val KOTLIN_SPEECH_WORDS = KOTLIN_POWER_WORDS + setOf(
    "SpeechRecognizer", "RecognitionListener", "RecognizerIntent", "TextToSpeech",
    "UtteranceProgressListener", "Voice", "TtsSpan", "RecognitionService",
    "VoiceInteractionService", "VoiceInteractionSession", "VoiceInteractionSessionService", "AlwaysOnHotwordDetector",
    "HotwordDetector", "SoundTrigger", "KeyphraseSoundModel", "SoundTriggerDetectionService",
    "VisualQueryDetector"
)

/** Speech recognition and synthesis words beside the previous audit set. (v0.1.314 speech recognition and synthesis audit). */
internal val JAVA_SPEECH_WORDS = JAVA_POWER_WORDS + setOf(
    "SpeechRecognizer", "RecognitionListener", "RecognizerIntent", "TextToSpeech",
    "UtteranceProgressListener", "Voice", "TtsSpan", "RecognitionService",
    "VoiceInteractionService", "VoiceInteractionSession", "VoiceInteractionSessionService", "AlwaysOnHotwordDetector",
    "HotwordDetector", "SoundTrigger", "KeyphraseSoundModel", "SoundTriggerDetectionService",
    "VisualQueryDetector"
)

/** Speech recognition and synthesis words beside the previous audit set. (v0.1.314 speech recognition and synthesis audit). */
internal val JAVASCRIPT_SPEECH_WORDS = JAVASCRIPT_POWER_WORDS + setOf(
    "SpeechRecognition", "SpeechGrammar", "SpeechGrammarList", "SpeechRecognitionAlternative",
    "SpeechRecognitionErrorEvent", "SpeechRecognitionEvent", "SpeechRecognitionResult", "SpeechRecognitionResultList",
    "SpeechSynthesis", "SpeechSynthesisErrorEvent", "SpeechSynthesisEvent", "SpeechSynthesisUtterance",
    "SpeechSynthesisVoice", "webkitSpeechRecognition", "speechSynthesis"
)

/** Speech recognition and synthesis words beside the previous audit set. (v0.1.314 speech recognition and synthesis audit). */
internal val SWIFT_SPEECH_WORDS = SWIFT_POWER_WORDS + setOf(
    "SFSpeechRecognizer", "SFSpeechRecognitionTask", "SFSpeechRecognitionRequest", "SFSpeechAudioBufferRecognitionRequest",
    "SFSpeechURLRecognitionRequest", "SFSpeechRecognitionResult", "SFSpeechRecognitionMetadata", "SFTranscription",
    "SFTranscriptionSegment", "AVSpeechSynthesizer", "AVSpeechUtterance", "AVSpeechSynthesisVoice",
    "AVSpeechSynthesisProviderRequest", "AVSpeechSynthesisProviderVoice", "AVSpeechSynthesizerDelegate"
)

/** Speech recognition and synthesis words beside the previous audit set. (v0.1.314 speech recognition and synthesis audit). */
internal val DART_SPEECH_WORDS = DART_POWER_WORDS + setOf(
    "SpeechToText", "SpeechRecognitionResult", "SpeechRecognitionError", "SpeechListenOptions",
    "SoundLevel", "FlutterTts", "TtsState"
)

/** Speech recognition and synthesis words beside the previous audit set. (v0.1.314 speech recognition and synthesis audit). */
internal val SCALA_SPEECH_WORDS = SCALA_POWER_WORDS + setOf(
    "SpeechRecognizer", "RecognitionListener", "RecognizerIntent", "TextToSpeech",
    "UtteranceProgressListener", "Voice", "TtsSpan", "RecognitionService",
    "VoiceInteractionService", "VoiceInteractionSession", "VoiceInteractionSessionService", "AlwaysOnHotwordDetector",
    "HotwordDetector", "SoundTrigger", "KeyphraseSoundModel", "SoundTriggerDetectionService",
    "VisualQueryDetector"
)

/** Speech recognition and synthesis words beside the previous audit set. (v0.1.314 speech recognition and synthesis audit). */
internal val CSHARP_SPEECH_WORDS = CSHARP_POWER_WORDS + setOf(
    "SpeechRecognizer", "SpeechRecognitionResult", "SpeechRecognitionHypothesis", "SpeechRecognitionQualityDegradingEventArgs",
    "SpeechContinuousRecognitionSession", "SpeechContinuousRecognitionCompletedEventArgs", "SpeechContinuousRecognitionResultGeneratedEventArgs", "SpeechGrammarFileConstraint",
    "SpeechRecognitionTopicConstraint", "SpeechRecognitionListConstraint", "SpeechSynthesisStream", "SpeechSynthesizer",
    "SpeechSynthesizerOptions", "InstalledVoice", "VoiceInformation", "SpeechRecognizerTimeouts",
    "SpeechRecognizerUIOptions", "SpeechRecognitionCompilationResult", "SpeechRecognitionResultStatus"
)

/** Speech recognition and synthesis words beside the previous audit set. (v0.1.314 speech recognition and synthesis audit). */
internal val GROOVY_SPEECH_WORDS = GROOVY_POWER_WORDS + setOf(
    "SpeechRecognizer", "RecognitionListener", "RecognizerIntent", "TextToSpeech",
    "UtteranceProgressListener", "Voice", "TtsSpan", "RecognitionService",
    "VoiceInteractionService", "VoiceInteractionSession", "VoiceInteractionSessionService", "AlwaysOnHotwordDetector",
    "HotwordDetector", "SoundTrigger", "KeyphraseSoundModel", "SoundTriggerDetectionService",
    "VisualQueryDetector"
)

/** Speech recognition and synthesis words beside the previous audit set. (v0.1.314 speech recognition and synthesis audit). */
internal val OBJECTIVE_C_SPEECH_WORDS = OBJECTIVE_C_POWER_WORDS + setOf(
    "SFSpeechRecognizer", "SFSpeechRecognitionTask", "SFSpeechAudioBufferRecognitionRequest", "SFSpeechURLRecognitionRequest",
    "SFSpeechRecognitionResult", "SFTranscription", "AVSpeechSynthesizer", "AVSpeechUtterance",
    "AVSpeechSynthesisVoice"
)

/** Speech recognition and synthesis words beside the previous audit set. (v0.1.314 speech recognition and synthesis audit). */
internal val PYTHON_SPEECH_WORDS = PYTHON_CAM_WORDS + setOf(
    "Recognizer"
)

/** Machine learning and AI words beside the previous audit set. (v0.1.315 machine learning and AI audit). */
internal val KOTLIN_ML_WORDS = KOTLIN_SPEECH_WORDS + setOf(
    "Interpreter", "Tensor", "TensorBuffer", "DataType",
    "Model", "CompiledModel", "GpuDelegate", "NnApiDelegate",
    "HexagonDelegate", "SignatureRunner", "TensorFlowLite", "MlModel",
    "OnDeviceModel", "GenerativeModel", "Content", "Part",
    "TextPart", "ImagePart", "BlobPart", "FunctionCallPart",
    "FunctionResponsePart", "GenerateContentResponse", "Candidate", "SafetyRating",
    "PromptFeedback", "CitationMetadata", "UsageMetadata", "FunctionDeclaration",
    "Tool", "ToolConfig", "GenerationConfig", "SafetySetting",
    "HarmCategory", "BlockThreshold", "Chat", "ChatSession",
    "FirebaseVertexAI", "VertexAI", "GenerativeAIException"
)

/** Machine learning and AI words beside the previous audit set. (v0.1.315 machine learning and AI audit). */
internal val JAVA_ML_WORDS = JAVA_SPEECH_WORDS + setOf(
    "Interpreter", "Tensor", "TensorBuffer", "DataType",
    "Model", "CompiledModel", "GpuDelegate", "NnApiDelegate",
    "HexagonDelegate", "SignatureRunner", "TensorFlowLite", "MlModel",
    "OnDeviceModel", "GenerativeModel", "Content", "Part",
    "TextPart", "ImagePart", "BlobPart", "FunctionCallPart",
    "FunctionResponsePart", "GenerateContentResponse", "Candidate", "SafetyRating",
    "PromptFeedback", "CitationMetadata", "UsageMetadata", "FunctionDeclaration",
    "Tool", "ToolConfig", "GenerationConfig", "SafetySetting",
    "HarmCategory", "BlockThreshold", "Chat", "ChatSession",
    "FirebaseVertexAI", "VertexAI", "GenerativeAIException"
)

/** Machine learning and AI words beside the previous audit set. (v0.1.315 machine learning and AI audit). */
internal val JAVASCRIPT_ML_WORDS = JAVASCRIPT_SPEECH_WORDS + setOf(
    "Tensor", "Variable", "Scalar", "Tensor1D",
    "Tensor2D", "Tensor3D", "Tensor4D", "Tensor5D",
    "Tensor6D", "Rank", "LayersModel", "GraphModel",
    "Sequential", "SymbolicTensor", "TensorContainer", "DataDataset",
    "Memory", "Environment", "InferenceSession", "OrtValue",
    "GPUDevice"
)

/** Machine learning and AI words beside the previous audit set. (v0.1.315 machine learning and AI audit). */
internal val SWIFT_ML_WORDS = SWIFT_SPEECH_WORDS + setOf(
    "MLModel", "MLModelConfiguration", "MLFeatureProvider", "MLDictionaryFeatureProvider",
    "MLFeatureValue", "MLMultiArray", "MLFeatureType", "MLFeatureDescription",
    "MLModelDescription", "MLPredictionOptions", "MLUpdateTask", "MLArrayBatchProvider",
    "MLBatchProvider", "MLModelCollection", "MLModelCollectionEntry", "MLModelError",
    "MLComputeUnits", "MLModelAsset", "VNCoreMLModel", "VNCoreMLRequest",
    "VNRequest", "VNImageRequestHandler", "VNClassificationObservation", "VNDetectedObjectObservation",
    "VNFaceObservation", "VNRecognizedTextObservation"
)

/** Machine learning and AI words beside the previous audit set. (v0.1.315 machine learning and AI audit). */
internal val DART_ML_WORDS = DART_SPEECH_WORDS + setOf(
    "Interpreter", "Tensor", "IsolateInterpreter", "InterpreterOptions",
    "Delegate", "GpuDelegateV2", "XNNPackDelegate", "CoreMlDelegate",
    "MetalDelegate", "NnApiDelegate", "FlexDelegate", "QuantizationParams",
    "MlImageLabeler", "ImageLabeler", "ImageLabel", "ImageLabelerOptions",
    "ObjectDetector", "DetectedObject", "FaceDetector", "Face",
    "FaceLandmark", "FaceContour", "TextRecognizer", "RecognizedText",
    "TextBlock", "TextLine", "TextElement", "PoseDetector",
    "Pose", "PoseLandmark", "Segmenter", "SegmentationMask",
    "DigitalInkRecognizer", "LanguageIdentifier", "IdentifiedLanguage", "OnDeviceTranslator",
    "TranslateLanguage"
)

/** Machine learning and AI words beside the previous audit set. (v0.1.315 machine learning and AI audit). */
internal val SCALA_ML_WORDS = SCALA_SPEECH_WORDS + setOf(
    "Interpreter", "Tensor", "TensorBuffer", "DataType",
    "Model", "CompiledModel", "GpuDelegate", "NnApiDelegate",
    "HexagonDelegate", "SignatureRunner", "TensorFlowLite", "MlModel",
    "OnDeviceModel", "GenerativeModel", "Content", "Part",
    "TextPart", "ImagePart", "BlobPart", "FunctionCallPart",
    "FunctionResponsePart", "GenerateContentResponse", "Candidate", "SafetyRating",
    "PromptFeedback", "CitationMetadata", "UsageMetadata", "FunctionDeclaration",
    "Tool", "ToolConfig", "GenerationConfig", "SafetySetting",
    "HarmCategory", "BlockThreshold", "Chat", "ChatSession",
    "FirebaseVertexAI", "VertexAI", "GenerativeAIException"
)

/** Machine learning and AI words beside the previous audit set. (v0.1.315 machine learning and AI audit). */
internal val CSHARP_ML_WORDS = CSHARP_SPEECH_WORDS + setOf(
    "LearningModel", "LearningModelSession", "LearningModelBinding", "LearningModelDevice",
    "LearningModelEvaluationResult", "LearningModelFeatureValue", "TensorFloat", "TensorFloat16Bit",
    "TensorDouble", "TensorInt64Bit", "TensorInt32Bit", "TensorInt16Bit",
    "TensorInt8Bit", "TensorUInt8Bit", "TensorString", "TensorBoolean",
    "ImageFeatureValue", "MapFeatureValue", "SequenceFeatureValue", "LearningModelDeviceKind",
    "InferenceSession", "OrtValue", "OrtSessionOptions", "OrtMemoryInfo",
    "OrtAllocator", "TensorElementType", "NamedOnnxValue", "DisposableNamedOnnxValue"
)

/** Machine learning and AI words beside the previous audit set. (v0.1.315 machine learning and AI audit). */
internal val GROOVY_ML_WORDS = GROOVY_SPEECH_WORDS + setOf(
    "Interpreter", "Tensor", "TensorBuffer", "DataType",
    "Model", "CompiledModel", "GpuDelegate", "NnApiDelegate",
    "HexagonDelegate", "SignatureRunner", "TensorFlowLite", "MlModel",
    "OnDeviceModel", "GenerativeModel", "Content", "Part",
    "TextPart", "ImagePart", "BlobPart", "FunctionCallPart",
    "FunctionResponsePart", "GenerateContentResponse", "Candidate", "SafetyRating",
    "PromptFeedback", "CitationMetadata", "UsageMetadata", "FunctionDeclaration",
    "Tool", "ToolConfig", "GenerationConfig", "SafetySetting",
    "HarmCategory", "BlockThreshold", "Chat", "ChatSession",
    "FirebaseVertexAI", "VertexAI", "GenerativeAIException"
)

/** Machine learning and AI words beside the previous audit set. (v0.1.315 machine learning and AI audit). */
internal val OBJECTIVE_C_ML_WORDS = OBJECTIVE_C_SPEECH_WORDS + setOf(
    "MLModel", "MLModelConfiguration", "MLFeatureProvider", "MLDictionaryFeatureProvider",
    "MLFeatureValue", "MLMultiArray", "MLPredictionOptions", "VNCoreMLModel",
    "VNCoreMLRequest", "VNImageRequestHandler", "VNClassificationObservation"
)

/** Machine learning and AI words beside the previous audit set. (v0.1.315 machine learning and AI audit). */
internal val PYTHON_ML_WORDS = PYTHON_SPEECH_WORDS + setOf(
    "Tensor", "Model"
)

/** Map words beside the previous audit set. (v0.1.316 map audit). */
internal val KOTLIN_MAPS_WORDS = KOTLIN_ML_WORDS + setOf(
    "GoogleMap", "MapView", "SupportMapFragment", "MapFragment",
    "LatLng", "LatLngBounds", "Marker", "MarkerOptions",
    "Polyline", "PolylineOptions", "Polygon", "PolygonOptions",
    "Circle", "CircleOptions", "GroundOverlay", "GroundOverlayOptions",
    "TileOverlay", "TileOverlayOptions", "TileProvider", "UrlTileProvider",
    "CameraPosition", "CameraUpdate", "CameraUpdateFactory", "UiSettings",
    "Projection", "VisibleRegion", "BitmapDescriptor", "BitmapDescriptorFactory",
    "InfoWindowAdapter", "OnMapReadyCallback", "OnMarkerClickListener", "OnMapClickListener",
    "OnCameraMoveListener", "ClusterManager", "ClusterItem", "ClusterRenderer",
    "DefaultClusterRenderer", "HeatmapTileProvider", "KmlLayer", "GeoJsonLayer",
    "StreetViewPanorama", "StreetViewPanoramaView", "StreetViewPanoramaFragment", "IndoorBuilding",
    "IndoorLevel"
)

/** Map words beside the previous audit set. (v0.1.316 map audit). */
internal val JAVA_MAPS_WORDS = JAVA_ML_WORDS + setOf(
    "GoogleMap", "MapView", "SupportMapFragment", "MapFragment",
    "LatLng", "LatLngBounds", "Marker", "MarkerOptions",
    "Polyline", "PolylineOptions", "PolygonOptions", "Circle",
    "CircleOptions", "GroundOverlay", "GroundOverlayOptions", "TileOverlay",
    "TileOverlayOptions", "TileProvider", "UrlTileProvider", "CameraPosition",
    "CameraUpdate", "CameraUpdateFactory", "UiSettings", "Projection",
    "VisibleRegion", "BitmapDescriptor", "BitmapDescriptorFactory", "InfoWindowAdapter",
    "OnMapReadyCallback", "OnMarkerClickListener", "OnMapClickListener", "OnCameraMoveListener",
    "ClusterManager", "ClusterItem", "ClusterRenderer", "DefaultClusterRenderer",
    "HeatmapTileProvider", "KmlLayer", "GeoJsonLayer", "StreetViewPanorama",
    "StreetViewPanoramaView", "StreetViewPanoramaFragment", "IndoorBuilding", "IndoorLevel"
)

/** Map words beside the previous audit set. (v0.1.316 map audit). */
internal val JAVASCRIPT_MAPS_WORDS = JAVASCRIPT_ML_WORDS + setOf(
    "LatLng", "Marker", "Polyline", "Polygon",
    "Circle", "LayerGroup", "GeoJSON", "DivIcon",
    "Icon", "TileLayer", "GridLayer", "ImageOverlay",
    "Control", "Popup", "Tooltip"
)

/** Map words beside the previous audit set. (v0.1.316 map audit). */
internal val SWIFT_MAPS_WORDS = SWIFT_ML_WORDS + setOf(
    "MKMapView", "MKMapCamera", "MKMapRect", "MKMapPoint",
    "MKCoordinateRegion", "MKCoordinateSpan", "MKAnnotation", "MKPointAnnotation",
    "MKPolyline", "MKPolygon", "MKCircle", "MKOverlay",
    "MKOverlayRenderer", "MKPolylineRenderer", "MKPolygonRenderer", "MKCircleRenderer",
    "MKTileOverlay", "MKTileOverlayRenderer", "MKAnnotationView", "MKMarkerAnnotationView",
    "MKPinAnnotationView", "MKClusterAnnotation", "MKUserLocation", "MKMapSnapshotter",
    "MKMapSnapshot", "MKDirections", "MKDirectionsRequest", "MKRoute",
    "MKRouteStep", "MKLocalSearch", "MKLocalSearchRequest", "MKLocalSearchResponse",
    "MKMapItem", "MKPlacemark", "MKDistanceFormatter", "Map",
    "MapCameraPosition", "MapStyle", "Annotation", "Marker",
    "MapCircle", "MapPolygon", "MapPolyline", "MapContentBuilder"
)

/** Map words beside the previous audit set. (v0.1.316 map audit). */
internal val DART_MAPS_WORDS = DART_ML_WORDS + setOf(
    "GoogleMap", "GoogleMapController", "CameraPosition", "LatLng",
    "LatLngBounds", "Marker", "MarkerId", "InfoWindow",
    "Polyline", "PolylineId", "Polygon", "PolygonId",
    "Circle", "CircleId", "TileOverlay", "TileOverlayId",
    "BitmapDescriptor", "CameraUpdate", "MapType", "MinMaxZoomPreference",
    "ScreenCoordinate", "ClusterManagerId", "FlutterMap", "MapController",
    "MapOptions", "TileLayer", "MarkerLayer", "PolylineLayer",
    "PolygonLayer", "CircleLayer", "AttributionWidget", "RichAttributionWidget",
    "MapCamera", "MapEvent", "MapEventTap", "MapEventMove",
    "MapEventRotate"
)

/** Map words beside the previous audit set. (v0.1.316 map audit). */
internal val SCALA_MAPS_WORDS = SCALA_ML_WORDS + setOf(
    "GoogleMap", "MapView", "SupportMapFragment", "MapFragment",
    "LatLng", "LatLngBounds", "Marker", "MarkerOptions",
    "Polyline", "PolylineOptions", "Polygon", "PolygonOptions",
    "Circle", "CircleOptions", "GroundOverlay", "GroundOverlayOptions",
    "TileOverlay", "TileOverlayOptions", "TileProvider", "UrlTileProvider",
    "CameraPosition", "CameraUpdate", "CameraUpdateFactory", "UiSettings",
    "Projection", "VisibleRegion", "BitmapDescriptor", "BitmapDescriptorFactory",
    "InfoWindowAdapter", "OnMapReadyCallback", "OnMarkerClickListener", "OnMapClickListener",
    "OnCameraMoveListener", "ClusterManager", "ClusterItem", "ClusterRenderer",
    "DefaultClusterRenderer", "HeatmapTileProvider", "KmlLayer", "GeoJsonLayer",
    "StreetViewPanorama", "StreetViewPanoramaView", "StreetViewPanoramaFragment", "IndoorBuilding",
    "IndoorLevel"
)

/** Map words beside the previous audit set. (v0.1.316 map audit). */
internal val CSHARP_MAPS_WORDS = CSHARP_ML_WORDS + setOf(
    "MapControl", "MapElement", "MapIcon", "MapPolyline",
    "MapPolygon", "MapRouteView", "MapTileSource", "MapTileDataSource",
    "HttpMapTileDataSource", "LocalMapTileDataSource", "GeoboundingBox", "Geopoint",
    "Geocircle", "Geopath", "BasicGeoposition", "MapStyleSheet",
    "MapProjection", "MapScene", "MapCamera", "MapLocationFinder",
    "MapLocationFinderResult", "MapRouteFinder", "MapRouteFinderResult", "MapRoute",
    "MapRouteLeg", "MapRouteManeuver", "MapStyleSheetEntry", "MapElement3D",
    "MapModel3D", "MapBillboard", "MapPolygon3D"
)

/** Map words beside the previous audit set. (v0.1.316 map audit). */
internal val GROOVY_MAPS_WORDS = GROOVY_ML_WORDS + setOf(
    "GoogleMap", "MapView", "SupportMapFragment", "MapFragment",
    "LatLng", "LatLngBounds", "Marker", "MarkerOptions",
    "Polyline", "PolylineOptions", "PolygonOptions", "Circle",
    "CircleOptions", "GroundOverlay", "GroundOverlayOptions", "TileOverlay",
    "TileOverlayOptions", "TileProvider", "UrlTileProvider", "CameraPosition",
    "CameraUpdate", "CameraUpdateFactory", "UiSettings", "Projection",
    "VisibleRegion", "BitmapDescriptor", "BitmapDescriptorFactory", "InfoWindowAdapter",
    "OnMapReadyCallback", "OnMarkerClickListener", "OnMapClickListener", "OnCameraMoveListener",
    "ClusterManager", "ClusterItem", "ClusterRenderer", "DefaultClusterRenderer",
    "HeatmapTileProvider", "KmlLayer", "GeoJsonLayer", "StreetViewPanorama",
    "StreetViewPanoramaView", "StreetViewPanoramaFragment", "IndoorBuilding", "IndoorLevel"
)

/** Map words beside the previous audit set. (v0.1.316 map audit). */
internal val OBJECTIVE_C_MAPS_WORDS = OBJECTIVE_C_ML_WORDS + setOf(
    "MKMapView", "MKMapCamera", "MKAnnotation", "MKPointAnnotation",
    "MKPolyline", "MKPolygon", "MKCircle", "MKOverlayRenderer",
    "MKTileOverlay", "MKAnnotationView", "MKMarkerAnnotationView", "MKUserLocation",
    "MKMapSnapshotter", "MKDirections", "MKLocalSearch", "MKMapItem",
    "MKPlacemark"
)

/** Map words beside the previous audit set. (v0.1.316 map audit). */
internal val PYTHON_MAPS_WORDS = PYTHON_ML_WORDS + setOf(
    "Map", "Marker"
)

/** AR VR words beside the previous audit set. (v0.1.317 AR VR audit). */
internal val KOTLIN_ARVR_WORDS = KOTLIN_MAPS_WORDS + setOf(
    "Session", "Config", "Frame", "Pose",
    "Anchor", "Trackable", "Plane", "PointCloud",
    "HitResult", "AugmentedImage", "AugmentedImageDatabase", "AugmentedFace",
    "AugmentedFaceRegion", "DepthImage", "LightEstimate", "ImageMetadata",
    "CameraConfig", "CameraConfigFilter", "SharedCamera", "RecordingConfig",
    "PlaybackStatus", "RecordingStatus", "ArCoreApk", "AnchorCloudState",
    "GeospatialPose", "Earth", "VpsAvailability", "StreetscapeGeometry",
    "TerrainAnchor", "RooftopAnchor", "SemanticLabel", "DepthMode",
    "FocusMode", "UpdateMode", "PlaneFindingMode", "LightEstimationMode",
    "InstantPlacementMode", "AugmentedFaceMode", "CloudAnchorMode", "GeospatialMode",
    "StreetscapeGeometryMode"
)

/** AR VR words beside the previous audit set. (v0.1.317 AR VR audit). */
internal val JAVA_ARVR_WORDS = JAVA_MAPS_WORDS + setOf(
    "Session", "Config", "Frame", "Pose",
    "Anchor", "Trackable", "Plane", "PointCloud",
    "HitResult", "AugmentedImage", "AugmentedImageDatabase", "AugmentedFace",
    "AugmentedFaceRegion", "DepthImage", "LightEstimate", "ImageMetadata",
    "CameraConfig", "CameraConfigFilter", "SharedCamera", "RecordingConfig",
    "PlaybackStatus", "RecordingStatus", "ArCoreApk", "AnchorCloudState",
    "GeospatialPose", "Earth", "VpsAvailability", "StreetscapeGeometry",
    "TerrainAnchor", "RooftopAnchor", "SemanticLabel", "DepthMode",
    "FocusMode", "UpdateMode", "PlaneFindingMode", "LightEstimationMode",
    "InstantPlacementMode", "AugmentedFaceMode", "CloudAnchorMode", "GeospatialMode",
    "StreetscapeGeometryMode"
)

/** AR VR words beside the previous audit set. (v0.1.317 AR VR audit). */
internal val JAVASCRIPT_ARVR_WORDS = JAVASCRIPT_MAPS_WORDS + setOf(
    "XRSystem", "XRSession", "XRFrame", "XRReferenceSpace",
    "XRBoundedReferenceSpace", "XRView", "XRViewerPose", "XRPose",
    "XRRigidTransform", "XRInputSource", "XRInputSourceArray", "XRInputSourcesChangeEvent",
    "XRSessionEvent", "XRReferenceSpaceEvent", "XRHitTestSource", "XRHitTestResult",
    "XRTransientInputHitTestSource", "XRTransientInputHitTestResult", "XRRay", "XRAnchor",
    "XRAnchorSet", "XRPlane", "XRPlaneSet", "XRMesh",
    "XRMeshSet", "XRDepthInformation", "XRCPUDepthInformation", "XRWebGLDepthInformation",
    "XRWebGLBinding", "XRWebGLLayer", "XRProjectionLayer", "XRQuadLayer",
    "XRCylinderLayer", "XREquirectLayer", "XRCubeLayer", "XRCompositionLayer",
    "XRLayerEvent", "XRRenderState", "XRSessionInit", "XRHitTestOptionsInit",
    "XRTransientInputHitTestOptionsInit"
)

/** AR VR words beside the previous audit set. (v0.1.317 AR VR audit). */
internal val SWIFT_ARVR_WORDS = SWIFT_MAPS_WORDS + setOf(
    "ARSession", "ARConfiguration", "ARWorldTrackingConfiguration", "AROrientationTrackingConfiguration",
    "ARImageTrackingConfiguration", "ARObjectScanningConfiguration", "ARFaceTrackingConfiguration", "ARBodyTrackingConfiguration",
    "ARGeoTrackingConfiguration", "ARPositionalTrackingConfiguration", "ARFrame", "ARCamera",
    "ARAnchor", "ARPlaneAnchor", "ARImageAnchor", "ARObjectAnchor",
    "ARFaceAnchor", "ARBodyAnchor", "ARGeoAnchor", "ARMeshAnchor",
    "ARParticipantAnchor", "ARRaycastQuery", "ARRaycastResult", "ARHitTestResult",
    "ARPointCloud", "ARDepthData", "ARLightEstimate", "ARDirectionalLightEstimate",
    "ARCoachingOverlayView", "ARSCNView", "ARSKView", "ARView",
    "ARSessionDelegate", "ARSessionObserver", "ARReferenceImage", "ARReferenceObject",
    "ARWorldMap", "ARCollaborationData", "ARBody2D", "ARSkeleton2D",
    "ARSkeleton3D", "ARSkeletonDefinition", "ARJointTransform", "ARFaceGeometry",
    "ARMeshGeometry", "ARMeshClassification", "ARGeometrySource", "ARGeometryElement",
    "ARMatteGenerator", "RealityView", "Entity", "ModelEntity",
    "AnchorEntity", "PerspectiveCamera", "OrthographicCamera", "MeshResource",
    "Material", "SimpleMaterial", "PhysicallyBasedMaterial", "UnlitMaterial",
    "OcclusionMaterial", "VideoMaterial", "EnvironmentResource", "TextureResource",
    "AudioResource", "AnimationResource", "Scene"
)

/** AR VR words beside the previous audit set. (v0.1.317 AR VR audit). */
internal val DART_ARVR_WORDS = DART_MAPS_WORDS + setOf(
    "ARSessionManager", "ARObjectManager", "ARAnchorManager", "ARLocationManager",
    "ARNode", "ARAnchor", "ARPlaneAnchor", "ARImageAnchor",
    "ARHitTestResult", "ARView", "ARKitView", "ARCoreView",
    "ArCoreController", "ArCoreNode", "ArCorePlane", "ArCoreHitTestResult",
    "ArCoreAugmentedImage", "ArCoreFace", "ArCoreMaterial", "ArCoreMesh",
    "ArCoreReferenceNode", "ArCoreRotatingNode", "ArCoreSphere", "ArCoreCube",
    "ArCoreCylinder", "ArCoreLine", "ArCoreText", "ArCoreAugmentedFace",
    "ArCoreFaceController"
)

/** AR VR words beside the previous audit set. (v0.1.317 AR VR audit). */
internal val SCALA_ARVR_WORDS = SCALA_MAPS_WORDS + setOf(
    "Session", "Config", "Frame", "Pose",
    "Anchor", "Trackable", "Plane", "Point",
    "PointCloud", "HitResult", "AugmentedImage", "AugmentedImageDatabase",
    "AugmentedFace", "AugmentedFaceRegion", "DepthImage", "LightEstimate",
    "ImageMetadata", "CameraConfig", "CameraConfigFilter", "SharedCamera",
    "RecordingConfig", "PlaybackStatus", "RecordingStatus", "ArCoreApk",
    "AnchorCloudState", "GeospatialPose", "Earth", "VpsAvailability",
    "StreetscapeGeometry", "TerrainAnchor", "RooftopAnchor", "SemanticLabel",
    "DepthMode", "FocusMode", "UpdateMode", "PlaneFindingMode",
    "LightEstimationMode", "InstantPlacementMode", "AugmentedFaceMode", "CloudAnchorMode",
    "GeospatialMode", "StreetscapeGeometryMode"
)

/** AR VR words beside the previous audit set. (v0.1.317 AR VR audit). */
internal val CSHARP_ARVR_WORDS = CSHARP_MAPS_WORDS + setOf(
    "ARSession", "ARSessionOrigin", "ARRaycastManager", "ARPlaneManager",
    "ARPointCloudManager", "ARAnchorManager", "ARFaceManager", "ARHumanBodyManager",
    "ARObjectTrackingManager", "ARImageTrackingManager", "ARTrackedImageManager", "AREnvironmentProbeManager",
    "AROcclusionManager", "ARCameraManager", "ARCameraBackground", "ARInputManager",
    "ARParticipantManager", "ARMeshManager", "ARBoundingBoxManager", "ARCollaborationData",
    "ARWorldMap", "TrackableId", "TrackableType", "TrackableCollection",
    "ARTrackable", "ARPlane", "ARPointCloud", "ARAnchor",
    "ARFace", "ARHumanBody", "ARTrackedImage", "ARTrackedObject",
    "ARReferencePoint", "AREnvironmentProbe", "ARMesh", "ARBoundingBox",
    "ARRaycastHit", "Pose", "XRSessionSubsystem", "XRPlaneSubsystem",
    "XRRaycastSubsystem", "XRAnchorSubsystem", "XRFaceSubsystem", "XRHumanBodySubsystem",
    "XRImageTrackingSubsystem", "XRObjectTrackingSubsystem", "XROcclusionSubsystem", "XREnvironmentProbeSubsystem",
    "XRMeshSubsystem", "XRParticipantSubsystem", "XRCameraSubsystem", "XRInputSubsystem",
    "XRDisplaySubsystem", "XRLoader", "XRManagerSettings", "XRGeneralSettings",
    "XRManagementSettings"
)

/** AR VR words beside the previous audit set. (v0.1.317 AR VR audit). */
internal val GROOVY_ARVR_WORDS = GROOVY_MAPS_WORDS + setOf(
    "Session", "Config", "Frame", "Pose",
    "Anchor", "Trackable", "Plane", "PointCloud",
    "HitResult", "AugmentedImage", "AugmentedImageDatabase", "AugmentedFace",
    "AugmentedFaceRegion", "DepthImage", "LightEstimate", "ImageMetadata",
    "CameraConfig", "CameraConfigFilter", "SharedCamera", "RecordingConfig",
    "PlaybackStatus", "RecordingStatus", "ArCoreApk", "AnchorCloudState",
    "GeospatialPose", "Earth", "VpsAvailability", "StreetscapeGeometry",
    "TerrainAnchor", "RooftopAnchor", "SemanticLabel", "DepthMode",
    "FocusMode", "UpdateMode", "PlaneFindingMode", "LightEstimationMode",
    "InstantPlacementMode", "AugmentedFaceMode", "CloudAnchorMode", "GeospatialMode",
    "StreetscapeGeometryMode"
)

/** AR VR words beside the previous audit set. (v0.1.317 AR VR audit). */
internal val OBJECTIVE_C_ARVR_WORDS = OBJECTIVE_C_MAPS_WORDS + setOf(
    "ARSession", "ARConfiguration", "ARWorldTrackingConfiguration", "ARFrame",
    "ARCamera", "ARAnchor", "ARPlaneAnchor", "ARImageAnchor",
    "ARFaceAnchor", "ARBodyAnchor", "ARMeshAnchor", "ARRaycastQuery",
    "ARRaycastResult", "ARSCNView", "ARSKView", "ARCoachingOverlayView",
    "ARReferenceImage", "ARReferenceObject", "ARWorldMap"
)

/** Payment words beside the previous audit set. (v0.1.318 payment audit). */
internal val KOTLIN_PAY_WORDS = KOTLIN_ARVR_WORDS + setOf(
    "BillingClient", "BillingClientStateListener", "BillingFlowParams", "BillingResult",
    "Purchase", "PurchaseHistoryRecord", "ProductDetails", "SkuDetails",
    "SkuDetailsParams", "SkuDetailsResponseListener", "PurchasesUpdatedListener", "PurchasesResponseListener",
    "PurchaseHistoryResponseListener", "ProductDetailsResponseListener", "ConsumeParams", "ConsumeResponseListener",
    "AcknowledgePurchaseParams", "AcknowledgePurchaseResponseListener", "BillingConfig", "BillingConfigResponseListener",
    "AlternativeBillingOnlyAvailabilityListener", "AlternativeBillingOnlyReportingDetails", "AlternativeBillingOnlyReportingDetailsListener", "UserChoiceDetails",
    "UserChoiceBillingListener", "ExternalOfferAvailabilityListener", "ExternalOfferReportingDetails", "ExternalOfferReportingDetailsListener",
    "GetBillingConfigParams", "QueryProductDetailsParams", "QueryPurchasesParams", "QueryPurchaseHistoryParams",
    "PendingPurchasesParams", "EnablePendingPurchasesParams", "PaymentData", "PaymentDataRequest",
    "PaymentMethodData", "PaymentDetails", "PaymentOptions", "PaymentAddress",
    "PaymentCurrencyAmount", "PaymentItem", "PaymentShippingOption", "PaymentResponse",
    "PaymentRequestUpdateEvent", "MerchantInfo", "TransactionInfo", "CardParameters",
    "CardRequirements", "PaymentMethodTokenizationParameters", "PaymentMethodTokenizationType", "WalletConstants",
    "AutoResolveHelper", "PaymentsClient", "Wallet", "IsReadyToPayRequest"
)

/** Payment words beside the previous audit set. (v0.1.318 payment audit). */
internal val JAVA_PAY_WORDS = JAVA_ARVR_WORDS + setOf(
    "BillingClient", "BillingClientStateListener", "BillingFlowParams", "BillingResult",
    "Purchase", "PurchaseHistoryRecord", "ProductDetails", "SkuDetails",
    "SkuDetailsParams", "SkuDetailsResponseListener", "PurchasesUpdatedListener", "PurchasesResponseListener",
    "PurchaseHistoryResponseListener", "ProductDetailsResponseListener", "ConsumeParams", "ConsumeResponseListener",
    "AcknowledgePurchaseParams", "AcknowledgePurchaseResponseListener", "BillingConfig", "BillingConfigResponseListener",
    "AlternativeBillingOnlyAvailabilityListener", "AlternativeBillingOnlyReportingDetails", "AlternativeBillingOnlyReportingDetailsListener", "UserChoiceDetails",
    "UserChoiceBillingListener", "ExternalOfferAvailabilityListener", "ExternalOfferReportingDetails", "ExternalOfferReportingDetailsListener",
    "GetBillingConfigParams", "QueryProductDetailsParams", "QueryPurchasesParams", "QueryPurchaseHistoryParams",
    "PendingPurchasesParams", "EnablePendingPurchasesParams", "PaymentData", "PaymentDataRequest",
    "PaymentMethodData", "PaymentDetails", "PaymentOptions", "PaymentAddress",
    "PaymentCurrencyAmount", "PaymentItem", "PaymentShippingOption", "PaymentResponse",
    "PaymentRequestUpdateEvent", "MerchantInfo", "TransactionInfo", "CardParameters",
    "CardRequirements", "PaymentMethodTokenizationParameters", "PaymentMethodTokenizationType", "WalletConstants",
    "AutoResolveHelper", "PaymentsClient", "Wallet", "IsReadyToPayRequest"
)

/** Payment words beside the previous audit set. (v0.1.318 payment audit). */
internal val JAVASCRIPT_PAY_WORDS = JAVASCRIPT_ARVR_WORDS + setOf(
    "PaymentRequest", "PaymentResponse", "PaymentAddress", "PaymentCurrencyAmount",
    "PaymentDetailsBase", "PaymentDetailsInit", "PaymentDetailsModifier", "PaymentDetailsUpdate",
    "PaymentItem", "PaymentMethodChangeEvent", "PaymentMethodData", "PaymentOptions",
    "PaymentRequestUpdateEvent", "PaymentShippingOption", "PaymentValidationErrors", "AddressErrors",
    "PayerErrors", "MerchantValidationEvent", "ApplePaySession", "ApplePayPayment",
    "ApplePayPaymentRequest", "ApplePayPaymentMethod", "ApplePayPaymentToken", "ApplePayPaymentContact",
    "ApplePayLineItem", "ApplePayShippingMethod", "ApplePayShippingContactUpdate", "ApplePayPaymentMethodUpdate",
    "ApplePayPaymentAuthorizationResult", "ApplePayError", "ApplePayValidateMerchantEvent", "ApplePayPaymentAuthorizedEvent",
    "ApplePayPaymentMethodSelectedEvent", "ApplePayShippingContactSelectedEvent", "ApplePayShippingMethodSelectedEvent", "ApplePayCouponCodeChangedEvent"
)

/** Payment words beside the previous audit set. (v0.1.318 payment audit). */
internal val SWIFT_PAY_WORDS = SWIFT_ARVR_WORDS + setOf(
    "SKProduct", "SKPayment", "SKMutablePayment", "SKPaymentQueue",
    "SKPaymentTransaction", "SKProductsRequest", "SKProductsResponse", "SKPaymentDiscount",
    "SKProductDiscount", "SKProductSubscriptionPeriod", "SKSubscriptionPeriod", "SKSubscriptionOffer",
    "SKStorefront", "SKReceiptRefreshRequest", "SKRequest", "SKDownload",
    "SKPaymentTransactionObserver", "SKProductsRequestDelegate", "SKRequestDelegate", "Product",
    "Transaction", "StoreKitError", "AppStore", "RenewalInfo",
    "RenewalState", "SubscriptionInfo", "SubscriptionStatus", "VerificationResult",
    "JWSTransactionDecodedPayload", "PKPayment", "PKPaymentRequest", "PKPaymentAuthorizationController",
    "PKPaymentAuthorizationViewController", "PKPaymentToken", "PKPaymentMethod", "PKPaymentSummaryItem",
    "PKShippingMethod", "PKContact", "PKPaymentRequestShippingContactUpdate", "PKPaymentRequestPaymentMethodUpdate",
    "PKPaymentRequestCouponCodeUpdate", "PKPaymentAuthorizationResult", "PKPaymentError", "PKPaymentPass",
    "PKPass", "PKPassLibrary", "PKAddPassesViewController"
)

/** Payment words beside the previous audit set. (v0.1.318 payment audit). */
internal val DART_PAY_WORDS = DART_ARVR_WORDS + setOf(
    "InAppPurchase", "PurchaseDetails", "ProductDetails", "PurchaseParam",
    "GooglePlayPurchaseParam", "AppStorePurchaseParam", "IAPError", "PurchaseStatus",
    "GooglePlayProductDetails", "AppStoreProductDetails", "SKProductWrapper", "SKPaymentQueueWrapper",
    "SKPaymentTransactionWrapper", "SKRequestMaker", "InAppPurchaseAndroidPlatformAddition", "InAppPurchaseStoreKitPlatformAddition",
    "PriceChangeConfirmationResult", "PaymentQueueDelegate", "PaymentQueueDelegateWrapper", "Stripe",
    "PaymentIntent", "PaymentMethod", "PaymentSheet", "SetupIntent",
    "CardField", "CardFormField", "BillingDetails", "PaymentSheetPaymentOption",
    "ApplePayParams", "GooglePayParams", "PaymentSheetAppearance"
)

/** Payment words beside the previous audit set. (v0.1.318 payment audit). */
internal val SCALA_PAY_WORDS = SCALA_ARVR_WORDS + setOf(
    "BillingClient", "BillingClientStateListener", "BillingFlowParams", "BillingResult",
    "Purchase", "PurchaseHistoryRecord", "ProductDetails", "SkuDetails",
    "SkuDetailsParams", "SkuDetailsResponseListener", "PurchasesUpdatedListener", "PurchasesResponseListener",
    "PurchaseHistoryResponseListener", "ProductDetailsResponseListener", "ConsumeParams", "ConsumeResponseListener",
    "AcknowledgePurchaseParams", "AcknowledgePurchaseResponseListener", "BillingConfig", "BillingConfigResponseListener",
    "AlternativeBillingOnlyAvailabilityListener", "AlternativeBillingOnlyReportingDetails", "AlternativeBillingOnlyReportingDetailsListener", "UserChoiceDetails",
    "UserChoiceBillingListener", "ExternalOfferAvailabilityListener", "ExternalOfferReportingDetails", "ExternalOfferReportingDetailsListener",
    "GetBillingConfigParams", "QueryProductDetailsParams", "QueryPurchasesParams", "QueryPurchaseHistoryParams",
    "PendingPurchasesParams", "EnablePendingPurchasesParams", "PaymentData", "PaymentDataRequest",
    "PaymentMethodData", "PaymentDetails", "PaymentOptions", "PaymentAddress",
    "PaymentCurrencyAmount", "PaymentItem", "PaymentShippingOption", "PaymentResponse",
    "PaymentRequestUpdateEvent", "MerchantInfo", "TransactionInfo", "CardParameters",
    "CardRequirements", "PaymentMethodTokenizationParameters", "PaymentMethodTokenizationType", "WalletConstants",
    "AutoResolveHelper", "PaymentsClient", "Wallet", "IsReadyToPayRequest"
)

/** Payment words beside the previous audit set. (v0.1.318 payment audit). */
internal val CSHARP_PAY_WORDS = CSHARP_ARVR_WORDS + setOf(
    "StoreContext", "StoreProduct", "StoreProductQueryResult", "StorePurchaseResult",
    "StorePurchaseProperties", "StoreAppLicense", "StoreLicense", "StoreSku",
    "StorePrice", "StoreCollectionData", "StoreProductKind", "StorePurchaseStatus",
    "StoreConsumableResult", "StoreUnconsumedConsumablesResult", "StoreRateAndReviewResult", "StoreSendRequestResult",
    "StoreProductOptions", "StoreQueryLicenseResult", "StoreLicenseResult", "PaymentRequest",
    "PaymentMediator", "PaymentMerchantInfo", "PaymentDetails", "PaymentItem",
    "PaymentMethodData", "PaymentOptions", "PaymentShippingOption", "PaymentAddress",
    "PaymentCurrencyAmount", "PaymentResponse", "PaymentRequestChangedArgs", "PaymentRequestChangedResult",
    "PaymentRequestSubmitResult", "PaymentRequestSubmitStatus", "PaymentRequestCompletionStatus", "PaymentCanMakePaymentResult",
    "PaymentTransaction", "PaymentTransactionError", "PaymentToken", "PaymentMethodChangeDetails",
    "PaymentShippingAddressChangeDetails", "PaymentShippingOptionChangeDetails"
)

/** Payment words beside the previous audit set. (v0.1.318 payment audit). */
internal val GROOVY_PAY_WORDS = GROOVY_ARVR_WORDS + setOf(
    "BillingClient", "BillingClientStateListener", "BillingFlowParams", "BillingResult",
    "Purchase", "PurchaseHistoryRecord", "ProductDetails", "SkuDetails",
    "SkuDetailsParams", "SkuDetailsResponseListener", "PurchasesUpdatedListener", "PurchasesResponseListener",
    "PurchaseHistoryResponseListener", "ProductDetailsResponseListener", "ConsumeParams", "ConsumeResponseListener",
    "AcknowledgePurchaseParams", "AcknowledgePurchaseResponseListener", "BillingConfig", "BillingConfigResponseListener",
    "AlternativeBillingOnlyAvailabilityListener", "AlternativeBillingOnlyReportingDetails", "AlternativeBillingOnlyReportingDetailsListener", "UserChoiceDetails",
    "UserChoiceBillingListener", "ExternalOfferAvailabilityListener", "ExternalOfferReportingDetails", "ExternalOfferReportingDetailsListener",
    "GetBillingConfigParams", "QueryProductDetailsParams", "QueryPurchasesParams", "QueryPurchaseHistoryParams",
    "PendingPurchasesParams", "EnablePendingPurchasesParams", "PaymentData", "PaymentDataRequest",
    "PaymentMethodData", "PaymentDetails", "PaymentOptions", "PaymentAddress",
    "PaymentCurrencyAmount", "PaymentItem", "PaymentShippingOption", "PaymentResponse",
    "PaymentRequestUpdateEvent", "MerchantInfo", "TransactionInfo", "CardParameters",
    "CardRequirements", "PaymentMethodTokenizationParameters", "PaymentMethodTokenizationType", "WalletConstants",
    "AutoResolveHelper", "PaymentsClient", "Wallet", "IsReadyToPayRequest"
)

/** Payment words beside the previous audit set. (v0.1.318 payment audit). */
internal val OBJECTIVE_C_PAY_WORDS = OBJECTIVE_C_ARVR_WORDS + setOf(
    "SKProduct", "SKPayment", "SKMutablePayment", "SKPaymentQueue",
    "SKPaymentTransaction", "SKProductsRequest", "SKProductsResponse", "SKPaymentDiscount",
    "SKProductDiscount", "SKStorefront", "SKReceiptRefreshRequest", "SKDownload",
    "PKPayment", "PKPaymentRequest", "PKPaymentAuthorizationController", "PKPaymentAuthorizationViewController",
    "PKPaymentToken", "PKPaymentMethod", "PKPaymentSummaryItem", "PKShippingMethod",
    "PKContact", "PKPass", "PKPassLibrary", "PKAddPassesViewController"
)

/** Payment words beside the previous audit set. (v0.1.318 payment audit). */
internal val PYTHON_PAY_WORDS = PYTHON_MAPS_WORDS + setOf(
    "PaymentIntent"
)

/** Health fitness words beside the previous audit set. (v0.1.319 health fitness audit). */
internal val KOTLIN_HEALTH_WORDS = KOTLIN_PAY_WORDS + setOf(
    "HealthConnectClient", "HealthPermission", "HealthPermissions", "Record",
    "StepsRecord", "DistanceRecord", "TotalCaloriesBurnedRecord", "ActiveCaloriesBurnedRecord",
    "HeartRateRecord", "HeartRateVariabilityRmssdRecord", "BloodPressureRecord", "BloodGlucoseRecord",
    "BodyTemperatureRecord", "WeightRecord", "HeightRecord", "BodyFatRecord",
    "LeanBodyMassRecord", "BoneMassRecord", "BodyWaterMassRecord", "RespiratoryRateRecord",
    "OxygenSaturationRecord", "RestingHeartRateRecord", "Vo2MaxRecord", "SleepSessionRecord",
    "ExerciseSessionRecord", "ExerciseLapRecord", "ExerciseRoute", "NutritionRecord",
    "HydrationRecord", "MenstruationFlowRecord", "MenstruationPeriodRecord", "OvulationTestRecord",
    "SexualActivityRecord", "IntermenstrualBleedingRecord", "CervicalMucusRecord", "SkinTemperatureRecord",
    "PowerRecord", "SpeedRecord", "CyclingPedalingCadenceRecord", "StepsCadenceRecord",
    "WheelchairPushesRecord", "FloorsClimbedRecord", "ElevationGainedRecord", "Metadata",
    "DataOrigin", "Device", "TimeRangeFilter", "ReadRecordsRequest",
    "ReadRecordsResponse", "InsertRecordsResponse", "AggregateRequest", "AggregationResult",
    "AggregationResultGroupedByDuration", "AggregationResultGroupedByPeriod", "ChangesResponse", "UpsertionChange",
    "DeletionChange", "Fitness", "FitnessOptions", "DataSource",
    "DataSet", "DataPoint", "Value", "SessionInsertRequest",
    "SessionReadRequest", "SessionReadResponse", "HistoryClient", "RecordingClient",
    "SensorsClient", "ConfigClient", "GoalsClient", "BleClient"
)

/** Health fitness words beside the previous audit set. (v0.1.319 health fitness audit). */
internal val JAVA_HEALTH_WORDS = JAVA_PAY_WORDS + setOf(
    "HealthConnectClient", "HealthPermission", "HealthPermissions", "Record",
    "StepsRecord", "DistanceRecord", "TotalCaloriesBurnedRecord", "ActiveCaloriesBurnedRecord",
    "HeartRateRecord", "HeartRateVariabilityRmssdRecord", "BloodPressureRecord", "BloodGlucoseRecord",
    "BodyTemperatureRecord", "WeightRecord", "HeightRecord", "BodyFatRecord",
    "LeanBodyMassRecord", "BoneMassRecord", "BodyWaterMassRecord", "RespiratoryRateRecord",
    "OxygenSaturationRecord", "RestingHeartRateRecord", "Vo2MaxRecord", "SleepSessionRecord",
    "ExerciseSessionRecord", "ExerciseLapRecord", "ExerciseRoute", "NutritionRecord",
    "HydrationRecord", "MenstruationFlowRecord", "MenstruationPeriodRecord", "OvulationTestRecord",
    "SexualActivityRecord", "IntermenstrualBleedingRecord", "CervicalMucusRecord", "SkinTemperatureRecord",
    "PowerRecord", "SpeedRecord", "CyclingPedalingCadenceRecord", "StepsCadenceRecord",
    "WheelchairPushesRecord", "FloorsClimbedRecord", "ElevationGainedRecord", "Metadata",
    "DataOrigin", "Device", "TimeRangeFilter", "ReadRecordsRequest",
    "ReadRecordsResponse", "InsertRecordsResponse", "AggregateRequest", "AggregationResult",
    "AggregationResultGroupedByDuration", "AggregationResultGroupedByPeriod", "ChangesResponse", "UpsertionChange",
    "DeletionChange", "Fitness", "FitnessOptions", "DataSource",
    "DataSet", "DataPoint", "Value", "SessionInsertRequest",
    "SessionReadRequest", "SessionReadResponse", "HistoryClient", "RecordingClient",
    "SensorsClient", "ConfigClient", "GoalsClient", "BleClient"
)

/** Health fitness words beside the previous audit set. (v0.1.319 health fitness audit). */
internal val SWIFT_HEALTH_WORDS = SWIFT_PAY_WORDS + setOf(
    "HKHealthStore", "HKObjectType", "HKQuantityType", "HKCategoryType",
    "HKCharacteristicType", "HKCorrelationType", "HKDocumentType", "HKActivitySummaryType",
    "HKSeriesType", "HKQuantity", "HKUnit", "HKQuantitySample",
    "HKCategorySample", "HKCorrelation", "HKWorkout", "HKWorkoutEvent",
    "HKWorkoutRoute", "HKActivitySummary", "HKStatistics", "HKStatisticsCollection",
    "HKSource", "HKSourceRevision", "HKDevice", "HKSampleType",
    "HKSample", "HKObject", "HKQuery", "HKSampleQuery",
    "HKStatisticsQuery", "HKStatisticsCollectionQuery", "HKObserverQuery", "HKAnchoredObjectQuery",
    "HKCorrelationQuery", "HKActivitySummaryQuery", "HKSourceQuery", "HKWorkoutRouteQuery",
    "HKQueryAnchor", "HKQueryDescriptor", "HKSampleQueryDescriptor", "HKStatisticsQueryDescriptor",
    "HKCorrelationQueryDescriptor", "HKWorkoutBuilder", "HKLiveWorkoutBuilder", "HKLiveWorkoutDataSource",
    "HKWorkoutConfiguration", "HKWorkoutActivityType", "HKQuantityTypeIdentifier", "HKCategoryTypeIdentifier",
    "HKCharacteristicTypeIdentifier", "HKCorrelationTypeIdentifier", "HKDocumentTypeIdentifier", "HKAuthorizationStatus",
    "HKBiologicalSexObject", "HKBloodTypeObject", "HKFitzpatrickSkinTypeObject", "HKWheelchairUseObject",
    "HKActivityMoveModeObject", "HKStateOfMind", "HKStateOfMindSample", "HKMedicationDoseEvent",
    "HKMedicationConcept", "HKClinicalRecord", "HKFHIRResource", "HKVerifiableClinicalRecord",
    "HKDeletedObject"
)

/** Health fitness words beside the previous audit set. (v0.1.319 health fitness audit). */
internal val DART_HEALTH_WORDS = DART_PAY_WORDS + setOf(
    "Health", "HealthDataPoint", "HealthDataType", "HealthDataAccess",
    "HealthDataUnit", "HealthConnectSdkStatus", "WorkoutSummary", "WorkoutType",
    "Pedometer", "StepCount", "PedestrianStatus"
)

/** Health fitness words beside the previous audit set. (v0.1.319 health fitness audit). */
internal val SCALA_HEALTH_WORDS = SCALA_PAY_WORDS + setOf(
    "HealthConnectClient", "HealthPermission", "HealthPermissions", "Record",
    "StepsRecord", "DistanceRecord", "TotalCaloriesBurnedRecord", "ActiveCaloriesBurnedRecord",
    "HeartRateRecord", "HeartRateVariabilityRmssdRecord", "BloodPressureRecord", "BloodGlucoseRecord",
    "BodyTemperatureRecord", "WeightRecord", "HeightRecord", "BodyFatRecord",
    "LeanBodyMassRecord", "BoneMassRecord", "BodyWaterMassRecord", "RespiratoryRateRecord",
    "OxygenSaturationRecord", "RestingHeartRateRecord", "Vo2MaxRecord", "SleepSessionRecord",
    "ExerciseSessionRecord", "ExerciseLapRecord", "ExerciseRoute", "NutritionRecord",
    "HydrationRecord", "MenstruationFlowRecord", "MenstruationPeriodRecord", "OvulationTestRecord",
    "SexualActivityRecord", "IntermenstrualBleedingRecord", "CervicalMucusRecord", "SkinTemperatureRecord",
    "PowerRecord", "SpeedRecord", "CyclingPedalingCadenceRecord", "StepsCadenceRecord",
    "WheelchairPushesRecord", "FloorsClimbedRecord", "ElevationGainedRecord", "Metadata",
    "DataOrigin", "Device", "TimeRangeFilter", "ReadRecordsRequest",
    "ReadRecordsResponse", "InsertRecordsResponse", "AggregateRequest", "AggregationResult",
    "AggregationResultGroupedByDuration", "AggregationResultGroupedByPeriod", "ChangesResponse", "UpsertionChange",
    "DeletionChange", "Fitness", "FitnessOptions", "DataSource",
    "DataSet", "DataPoint", "Field", "Value",
    "SessionInsertRequest", "SessionReadRequest", "SessionReadResponse", "HistoryClient",
    "RecordingClient", "SensorsClient", "ConfigClient", "GoalsClient",
    "BleClient"
)

/** Health fitness words beside the previous audit set. (v0.1.319 health fitness audit). */
internal val CSHARP_HEALTH_WORDS = CSHARP_PAY_WORDS + setOf(
    "Fitness", "Activity", "ActivityType", "ActivityHistory",
    "ActivityHistoryRecord", "ActivitySensor", "ActivitySensorReading", "HeartRateSensor",
    "HeartRateReading", "Pedometer", "PedometerReading", "StepCounter",
    "StepCounterReading", "UserActivitySensor", "UserActivityReading", "FitnessDevice",
    "FitnessSession", "Workout", "WorkoutSession"
)

/** Health fitness words beside the previous audit set. (v0.1.319 health fitness audit). */
internal val GROOVY_HEALTH_WORDS = GROOVY_PAY_WORDS + setOf(
    "HealthConnectClient", "HealthPermission", "HealthPermissions", "Record",
    "StepsRecord", "DistanceRecord", "TotalCaloriesBurnedRecord", "ActiveCaloriesBurnedRecord",
    "HeartRateRecord", "HeartRateVariabilityRmssdRecord", "BloodPressureRecord", "BloodGlucoseRecord",
    "BodyTemperatureRecord", "WeightRecord", "HeightRecord", "BodyFatRecord",
    "LeanBodyMassRecord", "BoneMassRecord", "BodyWaterMassRecord", "RespiratoryRateRecord",
    "OxygenSaturationRecord", "RestingHeartRateRecord", "Vo2MaxRecord", "SleepSessionRecord",
    "ExerciseSessionRecord", "ExerciseLapRecord", "ExerciseRoute", "NutritionRecord",
    "HydrationRecord", "MenstruationFlowRecord", "MenstruationPeriodRecord", "OvulationTestRecord",
    "SexualActivityRecord", "IntermenstrualBleedingRecord", "CervicalMucusRecord", "SkinTemperatureRecord",
    "PowerRecord", "SpeedRecord", "CyclingPedalingCadenceRecord", "StepsCadenceRecord",
    "WheelchairPushesRecord", "FloorsClimbedRecord", "ElevationGainedRecord", "Metadata",
    "DataOrigin", "Device", "TimeRangeFilter", "ReadRecordsRequest",
    "ReadRecordsResponse", "InsertRecordsResponse", "AggregateRequest", "AggregationResult",
    "AggregationResultGroupedByDuration", "AggregationResultGroupedByPeriod", "ChangesResponse", "UpsertionChange",
    "DeletionChange", "Fitness", "FitnessOptions", "DataSource",
    "DataSet", "DataPoint", "Field", "Value",
    "SessionInsertRequest", "SessionReadRequest", "SessionReadResponse", "HistoryClient",
    "RecordingClient", "SensorsClient", "ConfigClient", "GoalsClient",
    "BleClient"
)

/** Health fitness words beside the previous audit set. (v0.1.319 health fitness audit). */
internal val OBJECTIVE_C_HEALTH_WORDS = OBJECTIVE_C_PAY_WORDS + setOf(
    "HKHealthStore", "HKObjectType", "HKQuantityType", "HKCategoryType",
    "HKCharacteristicType", "HKCorrelationType", "HKQuantity", "HKUnit",
    "HKQuantitySample", "HKCategorySample", "HKCorrelation", "HKWorkout",
    "HKActivitySummary", "HKStatistics", "HKStatisticsCollection", "HKSource",
    "HKDevice", "HKQuery", "HKSampleQuery", "HKStatisticsQuery",
    "HKObserverQuery", "HKAnchoredObjectQuery", "HKWorkoutBuilder", "HKLiveWorkoutBuilder",
    "HKWorkoutConfiguration"
)

/** Image loading cache words beside the previous audit set. (v0.1.320 image loading cache audit). */
internal val KOTLIN_IMGLOAD_WORDS = KOTLIN_HEALTH_WORDS + setOf(
    "ImageLoader", "ImageRequest", "AsyncImage", "SubcomposeAsyncImage",
    "AsyncImagePainter", "rememberAsyncImagePainter", "ImagePainter", "ImageLoaderFactory",
    "SingletonImageLoader", "ImageResult", "SuccessResult", "ErrorResult",
    "ImageSource", "MemoryCache", "DiskCache", "CachePolicy",
    "Precision", "Scale", "Dimension", "DecodeResult",
    "Decoder", "Fetcher", "Interceptor", "Mapper",
    "Keyer", "Transition", "TransitionTarget", "ImageViewTarget",
    "Target", "ViewTarget", "RequestDisposable", "Disposable",
    "Coil", "Glide", "RequestManager", "RequestOptions",
    "Picasso", "RequestCreator", "RequestBuilder", "DiskCacheStrategy",
    "MemoryCategory", "Priority", "Transformation", "BitmapTransformation",
    "RequestListener", "CustomTarget", "SimpleTarget", "NetworkPolicy",
    "MemoryPolicy", "LruCache", "Cache", "Downloader",
    "Fresco", "SimpleDraweeView", "DraweeView", "ImagePipeline",
    "ImagePipelineConfig", "Drawable"
)

/** Image loading cache words beside the previous audit set. (v0.1.320 image loading cache audit). */
internal val JAVA_IMGLOAD_WORDS = JAVA_HEALTH_WORDS + setOf(
    "Glide", "RequestManager", "RequestOptions", "Picasso",
    "RequestCreator", "RequestBuilder", "GlideApp", "GlideRequests",
    "GlideRequest", "Target", "ViewTarget", "ImageViewTarget",
    "CustomTarget", "SimpleTarget", "PreloadTarget", "RequestListener",
    "DiskCacheStrategy", "MemoryCategory", "Priority", "DecodeFormat",
    "DownsampleStrategy", "Transformation", "BitmapTransformation", "Resource",
    "LruResourceCache", "MemoryCache", "BitmapPool", "ArrayPool",
    "DiskCache", "InternalCacheDiskCacheFactory", "ExternalCacheDiskCacheFactory", "Callback",
    "NetworkPolicy", "MemoryPolicy", "LruCache", "Cache",
    "Downloader", "OkHttp3Downloader", "RequestHandler", "Action",
    "ImageViewAction", "Stats", "StatsSnapshot", "ImageLoader",
    "ImageLoaderConfiguration", "DisplayImageOptions", "ImageSize", "Fresco",
    "SimpleDraweeView", "DraweeView", "ImageRequest", "ImageRequestBuilder",
    "ImagePipeline", "ImagePipelineConfig", "GlideBuilder", "Registry",
    "ModelLoader", "ResourceDecoder", "ResourceEncoder", "Encoder",
    "Key", "ObjectKey", "AppGlideModule", "LibraryGlideModule",
    "GlideModule", "Drawable"
)

/** Image loading cache words beside the previous audit set. (v0.1.320 image loading cache audit). */
internal val SWIFT_IMGLOAD_WORDS = SWIFT_HEALTH_WORDS + setOf(
    "KFImage", "KingfisherManager", "ImageCache", "ImageDownloader",
    "KingfisherOptionsInfo", "KingfisherOptionsInfoItem", "ImageResource", "KFImageResource",
    "ImageProcessor", "ResizingImageProcessor", "CroppingImageProcessor", "RoundCornerImageProcessor",
    "BlurImageProcessor", "OverlayImageProcessor", "TintImageProcessor", "ColorControlsProcessor",
    "BlackWhiteProcessor", "CompositingImageProcessor", "DefaultImageProcessor", "ImageSerializer",
    "DefaultCacheSerializer", "FormatIndicatedCacheSerializer", "CacheSerializer", "ImageTransition",
    "Placeholder", "MemoryStorage", "DiskStorage", "StorageExpiration",
    "SDWebImageManager", "SDImageCache", "SDWebImageDownloader", "SDWebImagePrefetcher",
    "SDAnimatedImageView", "SDAnimatedImage", "SDImageCodersManager", "SDImageCoder",
    "SDWebImageContext", "SDWebImageOptions", "ImagePipeline", "ImageRequest",
    "ImageResponse", "ImagePrefetcher", "ImageTask", "ImageDecoding",
    "ImageEncoding", "DataCache", "KingfisherWrapper", "KF",
    "Source", "UIImageView"
)

/** Image loading cache words beside the previous audit set. (v0.1.320 image loading cache audit). */
internal val DART_IMGLOAD_WORDS = DART_HEALTH_WORDS + setOf(
    "CachedNetworkImage", "CacheManager", "ImageCache", "precacheImage",
    "CachedNetworkImageProvider", "DefaultCacheManager", "BaseCacheManager", "CacheInfo",
    "FileService", "HttpFileService", "CacheStore", "ImageCacheManager",
    "ExtendedImage", "ExtendedNetworkImageProvider", "OctoImage", "FadeInImage",
    "NetworkImage", "AssetImage", "FileImage", "MemoryImage",
    "ImageProvider", "ImageStream", "ImageInfo", "ImageChunkEvent",
    "ImageConfiguration", "ResizeImage", "ExactAssetImage", "NetworkImageLoadException",
    "ImageErrorListener", "PaintingBinding", "ImageStreamListener", "ImageStreamCompleter",
    "MultiFrameImageStreamCompleter", "OneFrameImageStreamCompleter"
)

/** Image loading cache words beside the previous audit set. (v0.1.320 image loading cache audit). */
internal val SCALA_IMGLOAD_WORDS = SCALA_HEALTH_WORDS + setOf(
    "Glide", "RequestManager", "RequestOptions", "Picasso",
    "RequestCreator", "RequestBuilder", "GlideApp", "GlideRequests",
    "GlideRequest", "Target", "ViewTarget", "ImageViewTarget",
    "CustomTarget", "SimpleTarget", "PreloadTarget", "RequestListener",
    "DiskCacheStrategy", "MemoryCategory", "Priority", "DecodeFormat",
    "DownsampleStrategy", "Transformation", "BitmapTransformation", "Resource",
    "LruResourceCache", "MemoryCache", "BitmapPool", "ArrayPool",
    "DiskCache", "InternalCacheDiskCacheFactory", "ExternalCacheDiskCacheFactory", "Callback",
    "NetworkPolicy", "MemoryPolicy", "LruCache", "Cache",
    "Downloader", "OkHttp3Downloader", "RequestHandler", "Action",
    "ImageViewAction", "Stats", "StatsSnapshot", "ImageLoader",
    "ImageLoaderConfiguration", "DisplayImageOptions", "ImageSize", "Fresco",
    "SimpleDraweeView", "DraweeView", "ImageRequest", "ImageRequestBuilder",
    "ImagePipeline", "ImagePipelineConfig", "GlideBuilder", "Registry",
    "ModelLoader", "ResourceDecoder", "ResourceEncoder", "Encoder",
    "Key", "ObjectKey", "AppGlideModule", "LibraryGlideModule",
    "GlideModule", "Bitmap", "Drawable"
)

/** Image loading cache words beside the previous audit set. (v0.1.320 image loading cache audit). */
internal val CSHARP_IMGLOAD_WORDS = CSHARP_HEALTH_WORDS + setOf(
    "CachedImage", "ImageService", "CircleTransformation", "RoundedTransformation",
    "BlurTransformation", "ColorSpaceTransformation", "GrayscaleTransformation", "SepiaTransformation",
    "TintTransformation", "FlipTransformation", "RotateTransformation", "CropTransformation",
    "DownSample", "ImageSource", "UriImageSource", "FileImageSource",
    "StreamImageSource", "FontImageSource", "IImageSourceService", "BitmapImage",
    "ImageBrush", "ImageLoader", "ImageCache", "TransformationBase",
    "ITransformation", "TaskParameter", "DownloadCache", "CacheType",
    "Image"
)

/** Image loading cache words beside the previous audit set. (v0.1.320 image loading cache audit). */
internal val GROOVY_IMGLOAD_WORDS = GROOVY_HEALTH_WORDS + setOf(
    "Glide", "RequestManager", "RequestOptions", "Picasso",
    "RequestCreator", "RequestBuilder", "GlideApp", "GlideRequests",
    "GlideRequest", "Target", "ViewTarget", "ImageViewTarget",
    "CustomTarget", "SimpleTarget", "PreloadTarget", "RequestListener",
    "DiskCacheStrategy", "MemoryCategory", "Priority", "DecodeFormat",
    "DownsampleStrategy", "Transformation", "BitmapTransformation", "Resource",
    "LruResourceCache", "MemoryCache", "BitmapPool", "ArrayPool",
    "DiskCache", "InternalCacheDiskCacheFactory", "ExternalCacheDiskCacheFactory", "Callback",
    "NetworkPolicy", "MemoryPolicy", "LruCache", "Cache",
    "Downloader", "OkHttp3Downloader", "RequestHandler", "Action",
    "ImageViewAction", "Stats", "StatsSnapshot", "ImageLoader",
    "ImageLoaderConfiguration", "DisplayImageOptions", "ImageSize", "Fresco",
    "SimpleDraweeView", "DraweeView", "ImageRequest", "ImageRequestBuilder",
    "ImagePipeline", "ImagePipelineConfig", "GlideBuilder", "Registry",
    "ModelLoader", "ResourceDecoder", "ResourceEncoder", "Encoder",
    "Key", "ObjectKey", "AppGlideModule", "LibraryGlideModule",
    "GlideModule", "Bitmap", "Drawable"
)

/** Image loading cache words beside the previous audit set. (v0.1.320 image loading cache audit). */
internal val OBJECTIVE_C_IMGLOAD_WORDS = OBJECTIVE_C_HEALTH_WORDS + setOf(
    "SDWebImageManager", "SDImageCache", "SDWebImageDownloader", "SDWebImagePrefetcher",
    "SDAnimatedImageView", "SDAnimatedImage", "SDImageCodersManager", "SDImageCoder",
    "SDWebImageContext", "SDWebImageOptions", "SDImageCacheConfig", "SDWebImageDownloaderConfig",
    "SDWebImageManagerDelegate", "SDImageCacheDelegate", "SDWebImageDownloaderDelegate", "SDAnimatedImagePlayer",
    "SDImageAWebPCoder", "SDImageGIFCoder", "SDImageIOCoder", "SDImageHEICCoder",
    "SDImageSVGKCoder", "SDWebImageTransition", "SDImageTransformer", "SDImagePipelineTransformer",
    "SDImageRoundCornerTransformer", "SDImageBlurTransformer", "SDImageResizingTransformer", "SDImageCroppingTransformer",
    "SDImageTintTransformer", "SDImageGrayscaleTransformer", "SDImageRotationTransformer", "SDImageFlipTransformer",
    "SDImageFilterTransformer"
)

/** Dependency injection words beside the previous audit set. (v0.1.321 dependency injection audit). */
internal val KOTLIN_DI_WORDS = KOTLIN_IMGLOAD_WORDS + setOf(
    "HiltAndroidApp", "AndroidEntryPoint", "HiltViewModel", "InstallIn",
    "SingletonComponent", "ActivityComponent", "FragmentComponent", "ViewModelComponent",
    "ServiceComponent", "ActivityRetainedComponent", "Singleton", "Provides",
    "Binds", "Module", "Component", "Subcomponent",
    "Inject", "Named", "Qualifier", "Scope",
    "EntryPoint", "EntryPoints", "EntryPointAccessors", "AssistedInject",
    "AssistedFactory", "Assisted", "BindsInstance", "Multibinds",
    "IntoSet", "IntoMap", "StringKey", "ClassKey",
    "IntKey", "LongKey", "MapKey", "Lazy",
    "Provider", "MembersInjector", "Produces", "ProductionComponent",
    "ProductionSubcomponent", "ProductionModule", "ObjectGraph", "HiltAndroidTest",
    "UninstallModules", "TestInstallIn", "BindValue", "HiltTestApplication",
    "CustomTestApplication", "KoinApplication", "Koin", "KoinComponent",
    "KoinJavaComponent", "GlobalContext", "KoinPlatform", "startKoin",
    "koinApplication", "loadKoinModules", "unloadKoinModules", "getKoin",
    "KoinAppDeclaration", "KoinApplicationDeclaration", "Definition", "InstanceFactory",
    "SingleInstanceFactory", "FactoryInstanceFactory", "ScopedInstanceFactory", "ParametersHolder",
    "ParameterDefinition", "StringQualifier", "TypeQualifier", "Single",
    "Factory", "Scoped", "ComponentScan", "InjectedParam",
    "PropertyValue", "ServiceLocator", "Injector", "DependencyGraph"
)

/** Dependency injection words beside the previous audit set. (v0.1.321 dependency injection audit). */
internal val JAVA_DI_WORDS = JAVA_IMGLOAD_WORDS + setOf(
    "Inject", "Singleton", "Named", "Qualifier",
    "Scope", "Provides", "Binds", "Module",
    "Component", "Subcomponent", "MembersInjector", "Lazy",
    "Provider", "BindsInstance", "Multibinds", "IntoSet",
    "IntoMap", "StringKey", "ClassKey", "IntKey",
    "LongKey", "MapKey", "AssistedInject", "AssistedFactory",
    "Assisted", "EntryPoint", "Produces", "ProductionComponent",
    "ProductionModule", "ObjectGraph", "Injector", "AbstractModule",
    "PrivateModule", "Binder", "Binding", "TypeLiteral",
    "ServletModule", "RequestScoped", "SessionScoped", "ApplicationScoped",
    "ConversationScoped", "Dependent", "NormalScope", "Stereotype",
    "Alternative", "Specializes", "Producer", "Disposes",
    "Observes", "Instance", "BeanManager", "CDI",
    "FactoryModuleBuilder", "Multibinder", "MapBinder", "OptionalBinder",
    "ProvisionException", "ConfigurationException", "CreationException", "Stage",
    "InjectionPoint", "Dependency", "Scopes", "Matchers",
    "TypeConverter", "TypeListener", "InjectionListener", "ProvisionListener",
    "ApplicationContext", "BeanFactory", "BeanDefinition", "BeanDefinitionRegistry",
    "BeanFactoryPostProcessor", "BeanPostProcessor", "ApplicationContextAware", "BeanFactoryAware",
    "BeanNameAware", "InitializingBean", "DisposableBean", "FactoryBean",
    "ObjectProvider", "ObjectFactory", "Autowired", "Service",
    "Repository", "Controller", "RestController", "Configuration",
    "Bean", "Primary", "DependsOn", "Conditional",
    "Profile", "Import", "ComponentScan", "EnableAutoConfiguration",
    "SpringBootApplication", "SpringApplication", "ApplicationContextInitializer", "ConfigurableApplicationContext",
    "GenericApplicationContext", "AnnotationConfigApplicationContext", "ClassPathXmlApplicationContext", "FileSystemXmlApplicationContext",
    "WebApplicationContext", "ConfigurableListableBeanFactory", "ListableBeanFactory", "HierarchicalBeanFactory",
    "AutowireCapableBeanFactory", "DefaultListableBeanFactory", "BeanWrapper", "BeanWrapperImpl",
    "PropertyValue", "PropertyValues", "MutablePropertyValues", "ConstructorArgumentValues",
    "BeanDefinitionBuilder", "BeanDefinitionHolder", "RootBeanDefinition", "GenericBeanDefinition",
    "AnnotatedBeanDefinition", "ScannedGenericBeanDefinition", "BeanExpressionResolver", "Environment",
    "ApplicationEventPublisher", "ResourceLoader", "MessageSource", "ServiceLocator"
)

/** Dependency injection words beside the previous audit set. (v0.1.321 dependency injection audit). */
internal val SWIFT_DI_WORDS = SWIFT_IMGLOAD_WORDS + setOf(
    "Container", "Resolver", "ServiceEntry", "ObjectScope",
    "Assembler", "Assembly", "AutoRegistration", "Synchronization",
    "ServiceKey", "Factory", "ParameterFactory", "Scope",
    "Cached", "Shared", "Unique", "Graph",
    "Singleton", "Injected", "LazyInjected", "WeakLazyInjected",
    "InjectedObject", "ResolverRegistering", "ResolverOptions", "ResolverScope",
    "ResolverScopeCache", "ResolverScopeGraph", "ResolverScopeShared", "ResolverScopeApplication",
    "ResolverScopeUnique", "ResolverScopeContainer", "Resolving", "OptionalResolving",
    "BootstrapComponent", "DependencyProvider", "NeedleFoundation", "PluginizedComponent",
    "PluginizedBootstrapComponent", "PluginExtensionProvider", "ServiceLocator", "DependencyInjector",
    "InjectionContainer", "ServiceContainer", "SwinjectStoryboard"
)

/** Dependency injection words beside the previous audit set. (v0.1.321 dependency injection audit). */
internal val DART_DI_WORDS = DART_IMGLOAD_WORDS + setOf(
    "GetIt", "ServiceLocator", "GetItHelper", "Injectable",
    "Inject", "LazySingleton", "Singleton", "FactoryMethod",
    "Module", "Environment", "Named", "PreResolve",
    "PostConstruct", "DisposeMethod", "Order", "RegistrationType",
    "InstanceRegistration", "FactoryRegistration", "SingletonRegistration", "LazySingletonRegistration",
    "lazySingleton", "injectable", "factoryMethod", "KiwiContainer",
    "Injector", "Bind", "Modular", "Disposable",
    "InheritedProvider", "ProviderScope", "ProviderContainer", "WidgetRef",
    "ConsumerWidget"
)

/** Dependency injection words beside the previous audit set. (v0.1.321 dependency injection audit). */
internal val SCALA_DI_WORDS = SCALA_IMGLOAD_WORDS + setOf(
    "Inject", "Singleton", "Named", "Qualifier",
    "Scope", "Provides", "Binds", "Module",
    "Component", "Subcomponent", "MembersInjector", "Lazy",
    "Provider", "BindsInstance", "Multibinds", "IntoSet",
    "IntoMap", "StringKey", "ClassKey", "IntKey",
    "LongKey", "MapKey", "AssistedInject", "AssistedFactory",
    "Assisted", "EntryPoint", "Produces", "ProductionComponent",
    "ProductionModule", "ObjectGraph", "Injector", "AbstractModule",
    "PrivateModule", "Binder", "Binding", "TypeLiteral",
    "ServletModule", "RequestScoped", "SessionScoped", "ApplicationScoped",
    "ConversationScoped", "Dependent", "NormalScope", "Stereotype",
    "Alternative", "Specializes", "Producer", "Disposes",
    "Observes", "Instance", "BeanManager", "CDI",
    "FactoryModuleBuilder", "Multibinder", "MapBinder", "OptionalBinder",
    "ProvisionException", "ConfigurationException", "CreationException", "InjectionPoint",
    "Dependency", "Scopes", "Matcher", "TypeConverter",
    "TypeListener", "InjectionListener", "ProvisionListener", "ApplicationContext",
    "BeanFactory", "BeanDefinition", "BeanDefinitionRegistry", "BeanFactoryPostProcessor",
    "BeanPostProcessor", "ApplicationContextAware", "BeanFactoryAware", "BeanNameAware",
    "InitializingBean", "DisposableBean", "FactoryBean", "ObjectProvider",
    "ObjectFactory", "Autowired", "Service", "Repository",
    "Controller", "RestController", "Configuration", "Bean",
    "Primary", "DependsOn", "Conditional", "Profile",
    "Import", "ComponentScan", "EnableAutoConfiguration", "SpringBootApplication",
    "SpringApplication", "ApplicationContextInitializer", "ConfigurableApplicationContext", "GenericApplicationContext",
    "AnnotationConfigApplicationContext", "ClassPathXmlApplicationContext", "FileSystemXmlApplicationContext", "WebApplicationContext",
    "ConfigurableListableBeanFactory", "ListableBeanFactory", "HierarchicalBeanFactory", "AutowireCapableBeanFactory",
    "DefaultListableBeanFactory", "BeanWrapper", "BeanWrapperImpl", "PropertyValue",
    "PropertyValues", "MutablePropertyValues", "ConstructorArgumentValues", "BeanDefinitionBuilder",
    "BeanDefinitionHolder", "RootBeanDefinition", "GenericBeanDefinition", "AnnotatedBeanDefinition",
    "ScannedGenericBeanDefinition", "BeanExpressionResolver", "Environment", "ApplicationEventPublisher",
    "ResourceLoader", "MessageSource", "ServiceLocator", "ZLayer",
    "ZEnvironment", "ZIO", "ULayer", "RLayer",
    "URLayer", "Wire", "Wired", "Wiring",
    "ScalaModule", "GuiceApplicationBuilder", "GuiceApplicationLoader", "ApplicationLoader",
    "BuiltInComponents", "BuiltInComponentsFromContext", "NoHttpFiltersComponents", "AssetsComponents",
    "Layer"
)

/** Dependency injection words beside the previous audit set. (v0.1.321 dependency injection audit). */
internal val CSHARP_DI_WORDS = CSHARP_IMGLOAD_WORDS + setOf(
    "ServiceCollection", "ServiceProvider", "IServiceCollection", "IServiceProvider",
    "ServiceDescriptor", "ServiceLifetime", "ServiceScope", "IServiceScope",
    "IServiceScopeFactory", "ServiceProviderOptions", "ServiceProviderServiceExtensions", "ServiceCollectionServiceExtensions",
    "ActivatorUtilities", "ObjectFactory", "IHost", "Host",
    "HostBuilder", "IHostBuilder", "HostApplicationBuilder", "WebApplicationBuilder",
    "WebApplication", "IServiceProviderFactory", "DefaultServiceProviderFactory", "ContainerBuilder",
    "IContainer", "ILifetimeScope", "LifetimeScope", "IComponentContext",
    "ComponentContext", "Module", "IRegistrationBuilder", "RegistrationBuilder",
    "IActivator", "InstanceActivator", "ISharingLifetimeScope", "IResolveOperation",
    "ResolveRequest", "TypedService", "KeyedService", "UniqueService",
    "Parameter", "NamedParameter", "TypedParameter", "PositionalParameter",
    "ResolvedParameter", "Owned", "Meta", "StandardKernel",
    "IKernel", "KernelBase", "NinjectModule", "Binding",
    "IBinding", "BindingConfiguration", "IBindingConfiguration", "ActivationContext",
    "IContext", "Request", "IRequest", "UnityContainer",
    "IUnityContainer", "InjectionMember", "InjectionConstructor", "InjectionMethod",
    "InjectionProperty", "InjectionFactory", "LifetimeManager", "TransientLifetimeManager",
    "SingletonLifetimeManager", "HierarchicalLifetimeManager", "PerThreadLifetimeManager", "ContainerControlledLifetimeManager",
    "ExternallyControlledLifetimeManager", "Inject", "Dependency", "OptionalDependency",
    "ServiceLocator"
)

/** Dependency injection words beside the previous audit set. (v0.1.321 dependency injection audit). */
internal val GROOVY_DI_WORDS = GROOVY_IMGLOAD_WORDS + setOf(
    "Inject", "Singleton", "Named", "Qualifier",
    "Scope", "Provides", "Binds", "Module",
    "Component", "Subcomponent", "MembersInjector", "Lazy",
    "Provider", "BindsInstance", "Multibinds", "IntoSet",
    "IntoMap", "StringKey", "ClassKey", "IntKey",
    "LongKey", "MapKey", "AssistedInject", "AssistedFactory",
    "Assisted", "EntryPoint", "Produces", "ProductionComponent",
    "ProductionModule", "ObjectGraph", "Injector", "AbstractModule",
    "PrivateModule", "Binder", "Binding", "TypeLiteral",
    "ServletModule", "RequestScoped", "SessionScoped", "ApplicationScoped",
    "ConversationScoped", "Dependent", "NormalScope", "Stereotype",
    "Alternative", "Specializes", "Producer", "Disposes",
    "Observes", "Instance", "BeanManager", "CDI",
    "FactoryModuleBuilder", "Multibinder", "MapBinder", "OptionalBinder",
    "ProvisionException", "ConfigurationException", "CreationException", "Stage",
    "InjectionPoint", "Dependency", "Scopes", "Matchers",
    "TypeConverter", "TypeListener", "InjectionListener", "ProvisionListener",
    "ApplicationContext", "BeanFactory", "BeanDefinition", "BeanDefinitionRegistry",
    "BeanFactoryPostProcessor", "BeanPostProcessor", "ApplicationContextAware", "BeanFactoryAware",
    "BeanNameAware", "InitializingBean", "DisposableBean", "FactoryBean",
    "ObjectProvider", "ObjectFactory", "Autowired", "Service",
    "Repository", "Controller", "RestController", "Configuration",
    "Bean", "Primary", "DependsOn", "Conditional",
    "Profile", "Import", "ComponentScan", "EnableAutoConfiguration",
    "SpringBootApplication", "SpringApplication", "ApplicationContextInitializer", "ConfigurableApplicationContext",
    "GenericApplicationContext", "AnnotationConfigApplicationContext", "ClassPathXmlApplicationContext", "FileSystemXmlApplicationContext",
    "WebApplicationContext", "ConfigurableListableBeanFactory", "ListableBeanFactory", "HierarchicalBeanFactory",
    "AutowireCapableBeanFactory", "DefaultListableBeanFactory", "BeanWrapper", "BeanWrapperImpl",
    "PropertyValue", "PropertyValues", "MutablePropertyValues", "ConstructorArgumentValues",
    "BeanDefinitionBuilder", "BeanDefinitionHolder", "RootBeanDefinition", "GenericBeanDefinition",
    "AnnotatedBeanDefinition", "ScannedGenericBeanDefinition", "BeanExpressionResolver", "Environment",
    "ApplicationEventPublisher", "ResourceLoader", "MessageSource", "ServiceLocator",
    "BeanBuilder", "RuntimeSpringConfiguration", "GrailsApplication", "GrailsApplicationContext",
    "SpringConfig"
)

/** Dependency injection words beside the previous audit set. (v0.1.321 dependency injection audit). */
internal val OBJECTIVE_C_DI_WORDS = OBJECTIVE_C_IMGLOAD_WORDS + setOf(
    "TyphoonComponentFactory", "TyphoonBlockComponentFactory", "TyphoonDefinition", "TyphoonAssembly",
    "TyphoonAssemblyActivator", "TyphoonFactoryProvider", "TyphoonInjection", "TyphoonInjectionByType",
    "TyphoonInjectionByName", "TyphoonInjectionByReference", "TyphoonInjectionByFactoryReference", "TyphoonInjectionByCollection",
    "TyphoonInjectionByDictionary", "TyphoonInjectionByObjectInstance", "TyphoonInjectionByObjectFromString", "TyphoonInjectionByRuntimeArgument",
    "TyphoonInjectionByConfig", "TyphoonInjectionContext", "TyphoonMethod", "TyphoonParameter",
    "TyphoonScope", "TyphoonDefinitionRegisterer", "TyphoonBlockDefinition", "TyphoonOptionDefinition",
    "TyphoonPatcher", "TyphoonCollaboratingAssembliesCollector", "TyphoonTypeDescriptor", "TyphoonIntrospectionUtils",
    "TyphoonStartup", "TyphoonAutoInjectionPostProcessor", "TyphoonInjectedProtocol", "TyphoonInjectedClass",
    "TyphoonConfig", "TyphoonConfigPostProcessor", "JSObjection", "JSObjectionInjector",
    "JSObjectionModule", "JSObjectionBindingEntry", "JSObjectionProviderEntry", "JSObjectionEntry",
    "JSObjectionUtils"
)

/** PDF and document words beside the previous audit set. (v0.1.322 PDF and document audit). */
internal val KOTLIN_PDF_WORDS = KOTLIN_DI_WORDS + setOf(
    "PageInfo", "PDFView", "OnPageChangeListener", "OnLoadCompleteListener",
    "OnErrorListener", "OnPageErrorListener", "OnPageScrollListener", "OnRenderListener",
    "OnTapListener", "OnDrawListener", "OnLongPressListener", "LinkHandler",
    "DefaultLinkHandler", "ScrollHandle", "DefaultScrollHandle", "FitPolicy",
    "PdfiumCore", "PdfPasswordException", "PDDocument", "PDPage",
    "PDPageContentStream", "PDType1Font", "PDFTextStripper", "Loader",
    "MemoryUsageSetting", "PdfReader", "PdfWriter", "PdfCanvas",
    "PdfPage", "PdfFont", "PdfFontFactory", "PdfAcroForm",
    "PdfAnnotation", "PdfDictionary", "PdfName", "PdfArray",
    "PdfString", "PdfNumber", "PdfBoolean", "PdfStream",
    "PdfObject", "PdfResources", "PdfXObject", "PdfFormXObject",
    "PdfImageXObject", "PdfOutline", "PdfDestination", "PdfAction",
    "PdfLinkAnnotation", "PdfTextAnnotation", "PdfFreeTextAnnotation", "PdfFileAttachmentAnnotation",
    "PdfSignature", "PdfSigner", "Document", "Paragraph",
    "Table", "Cell"
)

/** PDF and document words beside the previous audit set. (v0.1.322 PDF and document audit). */
internal val JAVA_PDF_WORDS = JAVA_DI_WORDS + setOf(
    "PDDocument", "PDDocumentCatalog", "PDDocumentInformation", "PDPage",
    "PDPageTree", "PDPageContentStream", "PDResources", "PDAnnotation",
    "PDAnnotationLink", "PDAction", "PDActionURI", "PDAcroForm",
    "PDField", "PDTextField", "PDCheckBox", "PDRadioButton",
    "PDComboBox", "PDListBox", "PDSignature", "PDImageXObject",
    "PDFormXObject", "PDType1Font", "PDType0Font", "PDTrueTypeFont",
    "PDType1CFont", "PDFont", "PDFontDescriptor", "PDFRenderer",
    "PDFTextStripper", "PDFTextStripperByArea", "PDFMarkedContentExtractor", "PDFMergerUtility",
    "Splitter", "PageExtractor", "Overlay", "Loader",
    "MemoryUsageSetting", "FDFDocument", "PdfReader", "PdfWriter",
    "PdfCanvas", "PdfPage", "PdfFont", "PdfFontFactory",
    "StandardFonts", "PdfAcroForm", "PdfFormField", "PdfTextFormField",
    "PdfButtonFormField", "PdfChoiceFormField", "PdfSignatureFormField", "PdfAnnotation",
    "PdfLinkAnnotation", "PdfTextAnnotation", "PdfFreeTextAnnotation", "PdfSquareAnnotation",
    "PdfCircleAnnotation", "PdfPolygonAnnotation", "PdfPolylineAnnotation", "PdfHighlightAnnotation",
    "PdfUnderlineAnnotation", "PdfStrikeOutAnnotation", "PdfSquigglyAnnotation", "PdfStampAnnotation",
    "PdfInkAnnotation", "PdfFileAttachmentAnnotation", "PdfWidgetAnnotation", "PdfDictionary",
    "PdfName", "PdfArray", "PdfString", "PdfNumber",
    "PdfBoolean", "PdfStream", "PdfObject", "PdfIndirectReference",
    "PdfResources", "PdfXObject", "PdfFormXObject", "PdfImageXObject",
    "PdfOutline", "PdfDestination", "PdfExplicitDestination", "PdfAction",
    "PdfGoToAction", "PdfUriAction", "PdfSignature", "PdfSigner",
    "SignatureUtil", "Document", "Paragraph", "Table",
    "Cell", "AreaBreak", "XWPFDocument", "XWPFParagraph",
    "XWPFRun", "XWPFTable", "XWPFTableRow", "XWPFTableCell",
    "HWPFDocument", "POIFSFileSystem", "OPCPackage", "XSSFWorkbook",
    "HSSFWorkbook", "Workbook"
)

/** PDF and document words beside the previous audit set. (v0.1.322 PDF and document audit). */
internal val JAVASCRIPT_PDF_WORDS = JAVASCRIPT_PAY_WORDS + setOf(
    "PDFDocumentProxy", "PDFPageProxy", "PDFDocumentLoadingTask", "PDFWorker",
    "PDFDataRangeTransport", "PageViewport", "RenderTask", "PDFDocument",
    "PDFPage", "PDFFont", "PDFImage", "PDFForm",
    "PDFTextField", "PDFCheckBox", "PDFDropdown", "PDFOptionList",
    "PDFRadioGroup", "PDFButton", "PDFSignature", "StandardFonts"
)

/** PDF and document words beside the previous audit set. (v0.1.322 PDF and document audit). */
internal val SWIFT_PDF_WORDS = SWIFT_DI_WORDS + setOf(
    "PDFView", "PDFDocument", "PDFPage", "PDFAnnotation",
    "PDFOutline", "PDFDestination", "PDFSelection", "PDFThumbnailView",
    "PDFViewDelegate", "PDFDocumentDelegate", "PDFAction", "PDFActionGoTo",
    "PDFActionNamed", "PDFActionRemoteGoTo", "PDFActionResetForm", "PDFActionURL",
    "PDFBorder", "UIDocument", "UIDocumentBrowserViewController", "UIDocumentPickerViewController",
    "QLPreviewController", "QLPreviewItem"
)

/** PDF and document words beside the previous audit set. (v0.1.322 PDF and document audit). */
internal val DART_PDF_WORDS = DART_DI_WORDS + setOf(
    "SfPdfViewer", "PdfViewerController", "PdfTextSelectionChangedDetails", "PdfPageChangedDetails",
    "PdfDocumentLoadedDetails", "PdfDocumentLoadFailedDetails", "PdfZoomDetails", "PdfTextSearchResult",
    "PdfPage", "PdfGraphics", "PdfFont", "PdfStandardFont",
    "PdfTrueTypeFont", "PdfBrush", "PdfPen", "PdfColor",
    "PdfBitmap", "PdfTemplate", "PdfSection", "PdfPageSettings",
    "PdfMargins", "PdfPageSize", "PdfPageOrientation", "PdfTextElement",
    "PdfLayoutResult", "PdfStringFormat", "PdfTextAlignment", "PdfVerticalAlignment",
    "PdfAnnotation", "PdfTextWebLink", "PdfDocumentLinkAnnotation", "PdfUriAnnotation",
    "PdfFileLinkAnnotation", "PdfTextMarkupAnnotation", "PdfRectangleAnnotation", "PdfLineAnnotation",
    "PdfEllipseAnnotation", "PdfPolygonAnnotation", "PdfPolylineAnnotation", "PdfInkAnnotation",
    "PdfPopupAnnotation", "PdfWatermarkAnnotation", "PdfForm", "PdfTextBoxField",
    "PdfCheckBoxField", "PdfComboBoxField", "PdfListBoxField", "PdfRadioButtonListField",
    "PdfSignatureField", "PdfButtonField", "PdfSecurity", "PdfEncryptionOptions",
    "PdfPermissionsFlags", "PdfDocumentInformation", "PdfBookmark", "PdfDestination",
    "PdfNamedDestination", "PdfPageTemplateElement", "PdfGrid", "PdfGridRow",
    "PdfGridCell", "PdfGridColumn", "PdfOrderedList", "PdfUnorderedList",
    "PdfListItem", "PdfView", "PdfController", "PdfViewPinch",
    "PdfControllerPinch", "PdfPageImage", "PDFView", "PDFViewController"
)

/** PDF and document words beside the previous audit set. (v0.1.322 PDF and document audit). */
internal val SCALA_PDF_WORDS = SCALA_DI_WORDS + setOf(
    "PDDocument", "PDDocumentCatalog", "PDDocumentInformation", "PDPage",
    "PDPageTree", "PDPageContentStream", "PDResources", "PDAnnotation",
    "PDAnnotationLink", "PDAction", "PDActionURI", "PDAcroForm",
    "PDField", "PDTextField", "PDCheckBox", "PDRadioButton",
    "PDComboBox", "PDListBox", "PDSignature", "PDImageXObject",
    "PDFormXObject", "PDType1Font", "PDType0Font", "PDTrueTypeFont",
    "PDType1CFont", "PDFont", "PDFontDescriptor", "PDFRenderer",
    "PDFTextStripper", "PDFTextStripperByArea", "PDFMarkedContentExtractor", "PDFMergerUtility",
    "Splitter", "PageExtractor", "Overlay", "Loader",
    "MemoryUsageSetting", "FDFDocument", "PdfReader", "PdfWriter",
    "PdfCanvas", "PdfPage", "PdfFont", "PdfFontFactory",
    "StandardFonts", "PdfAcroForm", "PdfFormField", "PdfTextFormField",
    "PdfButtonFormField", "PdfChoiceFormField", "PdfSignatureFormField", "PdfAnnotation",
    "PdfLinkAnnotation", "PdfTextAnnotation", "PdfFreeTextAnnotation", "PdfSquareAnnotation",
    "PdfCircleAnnotation", "PdfPolygonAnnotation", "PdfPolylineAnnotation", "PdfHighlightAnnotation",
    "PdfUnderlineAnnotation", "PdfStrikeOutAnnotation", "PdfSquigglyAnnotation", "PdfStampAnnotation",
    "PdfInkAnnotation", "PdfFileAttachmentAnnotation", "PdfWidgetAnnotation", "PdfDictionary",
    "PdfName", "PdfArray", "PdfString", "PdfNumber",
    "PdfBoolean", "PdfStream", "PdfObject", "PdfIndirectReference",
    "PdfResources", "PdfXObject", "PdfFormXObject", "PdfImageXObject",
    "PdfOutline", "PdfDestination", "PdfExplicitDestination", "PdfAction",
    "PdfGoToAction", "PdfUriAction", "PdfSignature", "PdfSigner",
    "SignatureUtil", "Document", "Paragraph", "Table",
    "Cell", "AreaBreak", "XWPFDocument", "XWPFParagraph",
    "XWPFRun", "XWPFTable", "XWPFTableRow", "XWPFTableCell",
    "HWPFDocument", "POIFSFileSystem", "OPCPackage", "XSSFWorkbook",
    "HSSFWorkbook", "Workbook"
)

/** PDF and document words beside the previous audit set. (v0.1.322 PDF and document audit). */
internal val CSHARP_PDF_WORDS = CSHARP_DI_WORDS + setOf(
    "PdfDocument", "PdfPage", "PdfPageRenderOptions", "PdfPageDimensions",
    "PdfGraphics", "PdfFont", "PdfStandardFont", "PdfTrueTypeFont",
    "PdfBrush", "PdfSolidBrush", "PdfPen", "PdfColor",
    "PdfBitmap", "PdfTemplate", "PdfSection", "PdfPageSettings",
    "PdfMargins", "PdfPageSize", "PdfPageOrientation", "PdfTextElement",
    "PdfLayoutResult", "PdfStringFormat", "PdfAnnotation", "PdfReader",
    "PdfWriter", "PdfCanvas", "PdfAcroForm", "PdfFormField",
    "PdfLinkAnnotation", "PdfTextAnnotation", "PdfDictionary", "PdfName",
    "PdfArray", "PdfString", "PdfStream", "PdfObject",
    "PdfOutline", "PdfDestination", "PdfAction", "PdfSignature",
    "PdfSigner", "XGraphics", "XFont", "XBrush",
    "XPen", "XColor", "XImage", "XRect",
    "SfPdfViewer", "PdfViewer", "PdfViewerControl", "WordDocument",
    "ExcelEngine", "IWorkbook", "IWorksheet"
)

/** PDF and document words beside the previous audit set. (v0.1.322 PDF and document audit). */
internal val GROOVY_PDF_WORDS = GROOVY_DI_WORDS + setOf(
    "PDDocument", "PDDocumentCatalog", "PDDocumentInformation", "PDPage",
    "PDPageTree", "PDPageContentStream", "PDResources", "PDAnnotation",
    "PDAnnotationLink", "PDAction", "PDActionURI", "PDAcroForm",
    "PDField", "PDTextField", "PDCheckBox", "PDRadioButton",
    "PDComboBox", "PDListBox", "PDSignature", "PDImageXObject",
    "PDFormXObject", "PDType1Font", "PDType0Font", "PDTrueTypeFont",
    "PDType1CFont", "PDFont", "PDFontDescriptor", "PDFRenderer",
    "PDFTextStripper", "PDFTextStripperByArea", "PDFMarkedContentExtractor", "PDFMergerUtility",
    "Splitter", "PageExtractor", "Overlay", "Loader",
    "MemoryUsageSetting", "FDFDocument", "PdfReader", "PdfWriter",
    "PdfCanvas", "PdfPage", "PdfFont", "PdfFontFactory",
    "StandardFonts", "PdfAcroForm", "PdfFormField", "PdfTextFormField",
    "PdfButtonFormField", "PdfChoiceFormField", "PdfSignatureFormField", "PdfAnnotation",
    "PdfLinkAnnotation", "PdfTextAnnotation", "PdfFreeTextAnnotation", "PdfSquareAnnotation",
    "PdfCircleAnnotation", "PdfPolygonAnnotation", "PdfPolylineAnnotation", "PdfHighlightAnnotation",
    "PdfUnderlineAnnotation", "PdfStrikeOutAnnotation", "PdfSquigglyAnnotation", "PdfStampAnnotation",
    "PdfInkAnnotation", "PdfFileAttachmentAnnotation", "PdfWidgetAnnotation", "PdfDictionary",
    "PdfName", "PdfArray", "PdfString", "PdfNumber",
    "PdfBoolean", "PdfStream", "PdfObject", "PdfIndirectReference",
    "PdfResources", "PdfXObject", "PdfFormXObject", "PdfImageXObject",
    "PdfOutline", "PdfDestination", "PdfExplicitDestination", "PdfAction",
    "PdfGoToAction", "PdfUriAction", "PdfSignature", "PdfSigner",
    "SignatureUtil", "Document", "Paragraph", "Table",
    "Cell", "AreaBreak", "XWPFDocument", "XWPFParagraph",
    "XWPFRun", "XWPFTable", "XWPFTableRow", "XWPFTableCell",
    "HWPFDocument", "POIFSFileSystem", "OPCPackage", "XSSFWorkbook",
    "HSSFWorkbook", "Workbook"
)

/** PDF and document words beside the previous audit set. (v0.1.322 PDF and document audit). */
internal val OBJECTIVE_C_PDF_WORDS = OBJECTIVE_C_DI_WORDS + setOf(
    "PDFView", "PDFDocument", "PDFPage", "PDFAnnotation",
    "PDFOutline", "PDFDestination", "PDFSelection", "PDFThumbnailView",
    "PDFViewDelegate", "PDFDocumentDelegate", "PDFAction", "PDFActionGoTo",
    "PDFActionNamed", "PDFActionRemoteGoTo", "PDFActionResetForm", "PDFActionURL",
    "PDFBorder", "UIDocument", "UIDocumentBrowserViewController", "UIDocumentPickerViewController",
    "QLPreviewController"
)

/** Reactive stream words beside the previous audit set. (v0.1.323 reactive stream audit). */
internal val KOTLIN_RX_WORDS = KOTLIN_PDF_WORDS + setOf(
    "FlowCollector", "AbstractFlow", "ChannelFlow", "CancellableFlow",
    "FlowPreview", "ExperimentalCoroutinesApi", "ReceiveChannel", "SendChannel",
    "BroadcastChannel", "ConflatedBroadcastChannel", "ChannelIterator", "ChannelResult",
    "channelFlow", "asFlow", "stateIn", "shareIn",
    "SharingStarted", "SharingCommand", "WhileSubscribed", "Eagerly",
    "Lazily", "Observable", "Flowable", "Maybe",
    "Completable", "CompositeDisposable", "PublishSubject", "BehaviorSubject",
    "ReplaySubject", "AsyncSubject", "Scheduler", "Schedulers",
    "Observer", "Subscriber", "Subscription", "Emitter",
    "FlowableEmitter", "ObservableEmitter", "SingleEmitter", "MaybeEmitter",
    "CompletableEmitter", "DisposableObserver", "DisposableSingleObserver", "Mono",
    "Flux", "Publisher", "Processor"
)

/** Reactive stream words beside the previous audit set. (v0.1.323 reactive stream audit). */
internal val JAVA_RX_WORDS = JAVA_PDF_WORDS + setOf(
    "Observable", "Flowable", "Single", "Maybe",
    "Completable", "Disposable", "CompositeDisposable", "Mono",
    "Flux", "PublishSubject", "BehaviorSubject", "ReplaySubject",
    "AsyncSubject", "UnicastSubject", "PublishProcessor", "BehaviorProcessor",
    "ReplayProcessor", "UnicastProcessor", "Emitter", "FlowableEmitter",
    "ObservableEmitter", "SingleEmitter", "MaybeEmitter", "CompletableEmitter",
    "Subscriber", "Subscription", "Scheduler", "Schedulers",
    "DisposableObserver", "DisposableSingleObserver", "DisposableMaybeObserver", "DisposableCompletableObserver",
    "ResourceObserver", "ResourceSubscriber", "FlowableSubscriber", "FlowableObserver",
    "SingleObserver", "MaybeObserver", "CompletableObserver", "ParallelFlowable",
    "ConnectableObservable", "ConnectableFlowable", "GroupedObservable", "GroupedFlowable",
    "TestObserver", "TestSubscriber", "TestScheduler", "VirtualTimeScheduler",
    "BackpressureStrategy", "BackpressureKind", "FlowableOnSubscribe", "ObservableOnSubscribe",
    "SingleOnSubscribe", "MaybeOnSubscribe", "CompletableOnSubscribe", "DisposableContainer",
    "Publisher", "Processor", "SubmissionPublisher", "Hooks",
    "ContextView", "Signal", "SignalType", "Fuseable",
    "Scannable", "CorePublisher", "CoreSubscriber", "Flow"
)

/** Reactive stream words beside the previous audit set. (v0.1.323 reactive stream audit). */
internal val JAVASCRIPT_RX_WORDS = JAVASCRIPT_PDF_WORDS + setOf(
    "Observable", "Subject", "BehaviorSubject", "ReplaySubject",
    "AsyncSubject", "Subscription", "Subscriber", "Observer",
    "Scheduler", "VirtualTimeScheduler", "TestScheduler", "ConnectableObservable",
    "GroupedObservable", "EMPTY", "NEVER", "AsyncScheduler",
    "QueueScheduler", "AnimationFrameScheduler", "AsapScheduler", "combineLatest",
    "forkJoin", "throwError", "switchMap", "mergeMap",
    "concatMap", "debounceTime", "distinctUntilChanged", "takeUntil",
    "catchError"
)

/** Reactive stream words beside the previous audit set. (v0.1.323 reactive stream audit). */
internal val SWIFT_RX_WORDS = SWIFT_PDF_WORDS + setOf(
    "AnyPublisher", "AnyCancellable", "Cancellable", "Subscriber",
    "Subscription", "Subscribers", "Publishers", "Subject",
    "Future", "Deferred", "Just", "Empty",
    "Fail", "Record", "BehaviorSubject", "PublishSubject",
    "ReplaySubject", "AsyncSubject", "Disposable", "CompositeDisposable",
    "DisposeBag", "SchedulerType", "MainScheduler", "ConcurrentDispatchQueueScheduler",
    "SerialDispatchQueueScheduler", "OperationQueueScheduler", "HistoricalScheduler", "VirtualTimeScheduler",
    "TestScheduler", "AnyObserver", "ObserverType", "ObservableType",
    "SubjectType", "ConnectableObservable", "GroupedObservable", "PrimitiveSequence",
    "Single", "Maybe", "Completable", "Infallible",
    "Driver", "Signal", "ControlProperty", "ControlEvent",
    "Binder", "Reactive", "CombineLatest", "Zip",
    "Merge", "Filter"
)

/** Reactive stream words beside the previous audit set. (v0.1.323 reactive stream audit). */
internal val DART_RX_WORDS = DART_PDF_WORDS + setOf(
    "StreamConsumer", "BehaviorSubject", "PublishSubject", "ReplaySubject",
    "Subject", "ValueStream", "ValueConnectableStream", "ConnectableStream",
    "Rx", "CompositeSubscription", "StreamBuilder", "MergeStream",
    "ConcatStream", "CombineLatestStream", "ZipStream", "RaceStream",
    "ForkJoinStream", "SwitchLatestStream", "TimerStream", "IntervalStream",
    "DeferStream", "NeverStream", "RepeatStream", "RetryStream",
    "RangeStream", "SequenceStream", "UsingStream", "GroupByStream",
    "FlatMapStream", "FutureBuilder"
)

/** Reactive stream words beside the previous audit set. (v0.1.323 reactive stream audit). */
internal val SCALA_RX_WORDS = SCALA_PDF_WORDS + setOf(
    "Sink", "Flow", "ZStream", "ZSink",
    "ZChannel", "ZPipeline", "ZTransducer", "RunnableGraph",
    "Graph", "GraphDSL", "BidiFlow", "FanOutShape",
    "FanInShape", "UniformFanInShape", "UniformFanOutShape", "Merge",
    "Broadcast", "Balance", "Zip", "Unzip",
    "Concat", "Partition", "KillSwitch", "UniqueKillSwitch",
    "SharedKillSwitch", "KillSwitches", "Materializer", "ActorMaterializer",
    "SystemMaterializer", "StreamRefs", "SourceRef", "SinkRef",
    "FlowShape", "SourceShape", "SinkShape", "Shape",
    "Inlet", "Outlet", "Attributes", "ActorAttributes",
    "Supervision", "RestartSource", "RestartSink", "RestartFlow",
    "SourceQueueWithComplete", "SinkQueueWithCancel", "QueueOfferResult", "Stream",
    "Pipe", "Signal", "Topic", "Channel",
    "Pull", "Chunk", "Subscriber", "Subscription",
    "Subject", "PublishSubject", "BehaviorSubject", "ReplaySubject",
    "AsyncSubject", "Scheduler", "CompositeSubscription", "SerialSubscription",
    "MultipleAssignmentSubscription", "BooleanSubscription", "Cancelable", "Ack",
    "Consumer", "ZQueue"
)

/** Reactive stream words beside the previous audit set. (v0.1.323 reactive stream audit). */
internal val CSHARP_RX_WORDS = CSHARP_PDF_WORDS + setOf(
    "IObservable", "IObserver", "Subject", "BehaviorSubject",
    "ReplaySubject", "AsyncSubject", "ConnectableObservable", "GroupedObservable",
    "IConnectableObservable", "IGroupedObservable", "Disposable", "CompositeDisposable",
    "SerialDisposable", "SingleAssignmentDisposable", "MultipleAssignmentDisposable", "CancellationDisposable",
    "BooleanDisposable", "ScheduledDisposable", "RefCountDisposable", "StableCompositeDisposable",
    "IScheduler", "Scheduler", "ImmediateScheduler", "CurrentThreadScheduler",
    "DefaultScheduler", "ThreadPoolScheduler", "TaskPoolScheduler", "NewThreadScheduler",
    "EventLoopScheduler", "HistoricalScheduler", "VirtualTimeScheduler", "TestScheduler",
    "Observer", "Observable", "Notification", "ISubject"
)

/** Reactive stream words beside the previous audit set. (v0.1.323 reactive stream audit). */
internal val GROOVY_RX_WORDS = GROOVY_PDF_WORDS + setOf(
    "Flowable", "Single", "Maybe", "Completable",
    "Disposable", "CompositeDisposable", "Mono", "Flux",
    "PublishSubject", "BehaviorSubject", "ReplaySubject", "AsyncSubject",
    "UnicastSubject", "PublishProcessor", "BehaviorProcessor", "ReplayProcessor",
    "UnicastProcessor", "Emitter", "FlowableEmitter", "ObservableEmitter",
    "SingleEmitter", "MaybeEmitter", "CompletableEmitter", "Subscriber",
    "Subscription", "Scheduler", "Schedulers", "DisposableObserver",
    "DisposableSingleObserver", "DisposableMaybeObserver", "DisposableCompletableObserver", "ResourceObserver",
    "ResourceSubscriber", "FlowableSubscriber", "FlowableObserver", "SingleObserver",
    "MaybeObserver", "CompletableObserver", "ParallelFlowable", "ConnectableObservable",
    "ConnectableFlowable", "GroupedObservable", "GroupedFlowable", "TestObserver",
    "TestSubscriber", "TestScheduler", "VirtualTimeScheduler", "BackpressureStrategy",
    "BackpressureKind", "FlowableOnSubscribe", "ObservableOnSubscribe", "SingleOnSubscribe",
    "MaybeOnSubscribe", "CompletableOnSubscribe", "DisposableContainer", "Publisher",
    "Processor", "SubmissionPublisher", "Hooks", "Context",
    "ContextView", "Signal", "SignalType", "Fuseable",
    "Scannable", "CorePublisher", "CoreSubscriber", "Flow"
)

/** Reactive stream words beside the previous audit set. (v0.1.323 reactive stream audit). */
internal val OBJECTIVE_C_RX_WORDS = OBJECTIVE_C_PDF_WORDS + setOf(
    "RACSignal", "RACSubject", "RACDisposable", "RACCompoundDisposable",
    "RACScheduler", "RACSubscriber", "RACStream", "RACSequence",
    "RACMulticastConnection", "RACGroupedSignal", "RACCommand", "RACChannel",
    "RACChannelTerminal", "RACTuple", "RACKVOChannel", "RACEvent",
    "RACDelegateProxy", "RACBacktrace", "RACReplaySubject", "RACSerialDisposable",
    "RACScopedDisposable", "RACUnit", "RACSignalProvider", "RACSchedulerProtocol",
    "RACSubscriberProtocol"
)

/** WebView and browser words beside the previous audit set. (v0.1.324 WebView and browser audit). */
internal val KOTLIN_WEB_WORDS = KOTLIN_RX_WORDS + setOf(
    "WebView", "WebViewClient", "WebChromeClient", "WebSettings",
    "WebResourceRequest", "WebResourceResponse", "WebResourceError", "WebHistoryItem",
    "WebBackForwardList", "WebMessage", "WebMessagePort", "WebStorage",
    "WebIconDatabase", "WebViewDatabase", "CookieManager", "CookieSyncManager",
    "JavascriptInterface", "JsResult", "JsPromptResult", "ValueCallback",
    "DownloadListener", "WebViewFragment", "CustomTabsIntent", "CustomTabsService",
    "CustomTabsSession", "CustomTabsCallback", "CustomTabsClient", "WebViewAssetLoader",
    "WebViewFeature", "WebViewCompat", "WebSettingsCompat", "WebViewClientCompat",
    "WebChromeClientCompat", "ProxyController", "ProxyConfig", "SafeBrowsingResponseCompat",
    "WebResourceErrorCompat", "WebMessageCompat", "WebMessagePortCompat", "WebMessageListener",
    "ScriptHandler", "GeckoView", "GeckoSession", "GeckoRuntime",
    "GeckoSessionSettings", "GeckoResult", "WebExtension", "WebDriver",
    "RemoteWebDriver", "ChromeDriver", "FirefoxDriver", "EdgeDriver",
    "SafariDriver", "WebElement", "WebDriverWait", "ExpectedConditions",
    "Capabilities", "DesiredCapabilities", "ChromeOptions", "FirefoxOptions",
    "EdgeOptions", "SafariOptions", "JavascriptExecutor", "TakesScreenshot",
    "SearchContext", "rememberWebViewState", "rememberWebViewNavigator", "WebViewState",
    "WebViewNavigator", "WebContent", "LoadingState"
)

/** WebView and browser words beside the previous audit set. (v0.1.324 WebView and browser audit). */
internal val JAVA_WEB_WORDS = JAVA_RX_WORDS + setOf(
    "WebView", "WebViewClient", "WebChromeClient", "WebSettings",
    "WebResourceRequest", "WebResourceResponse", "WebResourceError", "WebHistoryItem",
    "WebBackForwardList", "WebMessage", "WebMessagePort", "WebStorage",
    "WebIconDatabase", "WebViewDatabase", "CookieManager", "CookieSyncManager",
    "JavascriptInterface", "JsResult", "JsPromptResult", "ValueCallback",
    "DownloadListener", "WebViewFragment", "CustomTabsIntent", "CustomTabsService",
    "CustomTabsSession", "CustomTabsCallback", "CustomTabsClient", "WebViewAssetLoader",
    "WebViewFeature", "WebViewCompat", "WebSettingsCompat", "WebViewClientCompat",
    "WebChromeClientCompat", "ProxyController", "ProxyConfig", "SafeBrowsingResponseCompat",
    "WebResourceErrorCompat", "WebMessageCompat", "WebMessagePortCompat", "WebMessageListener",
    "ScriptHandler", "GeckoView", "GeckoSession", "GeckoRuntime",
    "GeckoSessionSettings", "GeckoResult", "WebExtension", "WebDriver",
    "RemoteWebDriver", "ChromeDriver", "FirefoxDriver", "EdgeDriver",
    "SafariDriver", "WebElement", "WebDriverWait", "ExpectedConditions",
    "Capabilities", "DesiredCapabilities", "ChromeOptions", "FirefoxOptions",
    "EdgeOptions", "SafariOptions", "JavascriptExecutor", "TakesScreenshot",
    "SearchContext"
)

/** WebView and browser words beside the previous audit set. (v0.1.324 WebView and browser audit). */
internal val JAVASCRIPT_WEB_WORDS = JAVASCRIPT_RX_WORDS + setOf(
    "window", "HTMLElement", "HTMLDivElement", "HTMLSpanElement",
    "HTMLAnchorElement", "HTMLImageElement", "HTMLTableElement", "HTMLTableRowElement",
    "HTMLTableCellElement", "HTMLOptionElement", "HTMLLabelElement", "HTMLHeadingElement",
    "HTMLParagraphElement", "HTMLUListElement", "HTMLOListElement", "HTMLLIElement",
    "HTMLBodyElement", "HTMLHeadElement", "HTMLHtmlElement", "HTMLTitleElement",
    "HTMLMetaElement", "HTMLLinkElement", "HTMLScriptElement", "HTMLStyleElement",
    "HTMLIFrameElement", "HTMLMediaElement", "HTMLSourceElement", "HTMLTrackElement",
    "HTMLTemplateElement", "HTMLSlotElement", "HTMLDialogElement", "HTMLDetailsElement",
    "HTMLSummaryElement", "HTMLProgressElement", "HTMLMeterElement", "HTMLDataElement",
    "HTMLTimeElement", "HTMLPictureElement", "HTMLAreaElement", "HTMLMapElement",
    "HTMLObjectElement", "HTMLEmbedElement", "HTMLLegendElement", "HTMLDataListElement",
    "HTMLBRElement", "HTMLHRElement", "HTMLPreElement", "HTMLQuoteElement",
    "HTMLModElement", "HTMLFrameElement", "HTMLFrameSetElement", "HTMLMenuElement",
    "HTMLUnknownElement", "Document", "Window", "Navigator",
    "MouseEvent", "KeyboardEvent", "TouchEvent", "PointerEvent",
    "WheelEvent", "FocusEvent", "InputEvent", "CompositionEvent",
    "PerformanceObserver", "DOMParser", "XMLSerializer", "NodeList",
    "HTMLCollection", "NamedNodeMap", "DOMTokenList", "CSSStyleDeclaration",
    "CSSStyleSheet", "MediaQueryList", "BroadcastChannel", "MessageChannel",
    "MessagePort", "FileReader"
)

/** WebView and browser words beside the previous audit set. (v0.1.324 WebView and browser audit). */
internal val SWIFT_WEB_WORDS = SWIFT_RX_WORDS + setOf(
    "WKWebView", "WKNavigationDelegate", "WKWebViewConfiguration", "WKUserContentController",
    "WKUserScript", "WKScriptMessage", "WKScriptMessageHandler", "WKNavigation",
    "WKNavigationAction", "WKNavigationResponse", "WKFrameInfo", "WKWindowFeatures",
    "WKUIDelegate", "WKHTTPCookieStore", "WKWebsiteDataStore", "WKWebsiteDataRecord",
    "WKPreferences", "WKWebpagePreferences", "WKContentWorld", "WKDownload",
    "WKDownloadDelegate", "WKFindConfiguration", "WKFindResult", "WKBackForwardList",
    "WKBackForwardListItem", "SFSafariViewController", "SFSafariViewControllerDelegate", "SFContentBlockerManager",
    "ASWebAuthenticationSession", "WKURLSchemeHandler", "WKURLSchemeTask", "WKOpenPanelParameters",
    "WKSecurityOrigin", "WKContextMenuElementInfo", "UIWebView", "WebView"
)

/** WebView and browser words beside the previous audit set. (v0.1.324 WebView and browser audit). */
internal val DART_WEB_WORDS = DART_RX_WORDS + setOf(
    "WebViewController", "WebViewWidget", "WebView", "NavigationDelegate",
    "NavigationRequest", "NavigationDecision", "JavaScriptChannel", "JavaScriptMessage",
    "JavaScriptMode", "InAppWebView", "InAppWebViewController", "InAppWebViewSettings",
    "InAppBrowser", "ChromeSafariBrowser", "HeadlessInAppWebView", "CookieManager",
    "WebStorageManager", "WebUri", "URLRequest", "WebResourceError",
    "WebResourceResponse", "HttpAuthChallenge", "ClientCertRequest", "ConsoleMessage",
    "JsAlertResponse", "JsConfirmResponse", "JsPromptResponse", "FindResult",
    "PrintJobController", "DownloadStartRequest", "PermissionRequest", "SafeBrowsingHit",
    "RenderProcessGoneDetail", "PlatformWebViewController", "PlatformWebViewWidget", "AndroidWebViewController",
    "AndroidWebViewWidget", "WKWebViewController", "WKWebViewWidget", "WebViewPlatform",
    "WebViewCookieManager", "WebViewPermissionRequest", "HttpAuthRequest", "ContextMenu",
    "ContextMenuItemData", "LoadResourceError"
)

/** WebView and browser words beside the previous audit set. (v0.1.324 WebView and browser audit). */
internal val SCALA_WEB_WORDS = SCALA_RX_WORDS + setOf(
    "WebView", "WebViewClient", "WebChromeClient", "WebSettings",
    "WebResourceRequest", "WebResourceResponse", "WebResourceError", "WebHistoryItem",
    "WebBackForwardList", "WebMessage", "WebMessagePort", "WebStorage",
    "WebIconDatabase", "WebViewDatabase", "CookieManager", "CookieSyncManager",
    "JavascriptInterface", "JsResult", "JsPromptResult", "ValueCallback",
    "DownloadListener", "WebViewFragment", "CustomTabsIntent", "CustomTabsService",
    "CustomTabsSession", "CustomTabsCallback", "CustomTabsClient", "WebViewAssetLoader",
    "WebViewFeature", "WebViewCompat", "WebSettingsCompat", "WebViewClientCompat",
    "WebChromeClientCompat", "ProxyController", "ProxyConfig", "SafeBrowsingResponseCompat",
    "WebResourceErrorCompat", "WebMessageCompat", "WebMessagePortCompat", "WebMessageListener",
    "ScriptHandler", "GeckoView", "GeckoSession", "GeckoRuntime",
    "GeckoSessionSettings", "GeckoResult", "WebExtension", "WebDriver",
    "RemoteWebDriver", "ChromeDriver", "FirefoxDriver", "EdgeDriver",
    "SafariDriver", "WebElement", "WebDriverWait", "ExpectedConditions",
    "Capabilities", "DesiredCapabilities", "ChromeOptions", "FirefoxOptions",
    "EdgeOptions", "SafariOptions", "JavascriptExecutor", "TakesScreenshot",
    "SearchContext"
)

/** WebView and browser words beside the previous audit set. (v0.1.324 WebView and browser audit). */
internal val CSHARP_WEB_WORDS = CSHARP_RX_WORDS + setOf(
    "WebView2", "CoreWebView2", "CoreWebView2Environment", "CoreWebView2Controller",
    "CoreWebView2Settings", "CoreWebView2Profile", "CoreWebView2Cookie", "CoreWebView2CookieManager",
    "CoreWebView2NavigationStartingEventArgs", "CoreWebView2NavigationCompletedEventArgs", "CoreWebView2WebMessageReceivedEventArgs", "CoreWebView2WebResourceRequestedEventArgs",
    "CoreWebView2WebResourceRequest", "CoreWebView2WebResourceResponse", "CoreWebView2WebResourceResponseView", "CoreWebView2HistoryChangedEventArgs",
    "CoreWebView2SourceChangedEventArgs", "CoreWebView2DocumentTitleChangedEventArgs", "CoreWebView2NewWindowRequestedEventArgs", "CoreWebView2WindowCloseRequestedEventArgs",
    "CoreWebView2PermissionRequestedEventArgs", "CoreWebView2ScriptDialogOpeningEventArgs", "CoreWebView2ContextMenuRequestedEventArgs", "CoreWebView2DownloadStartingEventArgs",
    "CoreWebView2DownloadOperation", "CoreWebView2Frame", "CoreWebView2FrameInfo", "CoreWebView2ProcessFailedEventArgs",
    "CoreWebView2DevToolsProtocolEventReceiver", "CoreWebView2CreationProperties", "CoreWebView2EnvironmentOptions", "CoreWebView2ControllerOptions",
    "CoreWebView2CompositionController", "CoreWebView2PointerInfo", "WebView", "WebViewSource",
    "HtmlWebViewSource", "UrlWebViewSource", "IWebDriver", "RemoteWebDriver",
    "ChromeDriver", "FirefoxDriver", "EdgeDriver", "SafariDriver",
    "IWebElement", "WebDriverWait", "ChromeOptions", "FirefoxOptions",
    "EdgeOptions", "SafariOptions", "DriverOptions", "IJavaScriptExecutor",
    "ITakesScreenshot", "IAlert", "ICookieJar", "INavigation",
    "IOptions", "ITargetLocator", "PageLoadStrategy", "WebDriverException",
    "NoSuchElementException"
)

/** WebView and browser words beside the previous audit set. (v0.1.324 WebView and browser audit). */
internal val GROOVY_WEB_WORDS = GROOVY_RX_WORDS + setOf(
    "WebView", "WebViewClient", "WebChromeClient", "WebSettings",
    "WebResourceRequest", "WebResourceResponse", "WebResourceError", "WebHistoryItem",
    "WebBackForwardList", "WebMessage", "WebMessagePort", "WebStorage",
    "WebIconDatabase", "WebViewDatabase", "CookieManager", "CookieSyncManager",
    "JavascriptInterface", "JsResult", "JsPromptResult", "ValueCallback",
    "DownloadListener", "WebViewFragment", "CustomTabsIntent", "CustomTabsService",
    "CustomTabsSession", "CustomTabsCallback", "CustomTabsClient", "WebViewAssetLoader",
    "WebViewFeature", "WebViewCompat", "WebSettingsCompat", "WebViewClientCompat",
    "WebChromeClientCompat", "ProxyController", "ProxyConfig", "SafeBrowsingResponseCompat",
    "WebResourceErrorCompat", "WebMessageCompat", "WebMessagePortCompat", "WebMessageListener",
    "ScriptHandler", "GeckoView", "GeckoSession", "GeckoRuntime",
    "GeckoSessionSettings", "GeckoResult", "WebExtension", "WebDriver",
    "RemoteWebDriver", "ChromeDriver", "FirefoxDriver", "EdgeDriver",
    "SafariDriver", "WebElement", "WebDriverWait", "ExpectedConditions",
    "Capabilities", "DesiredCapabilities", "ChromeOptions", "FirefoxOptions",
    "EdgeOptions", "SafariOptions", "JavascriptExecutor", "TakesScreenshot",
    "SearchContext"
)

/** WebView and browser words beside the previous audit set. (v0.1.324 WebView and browser audit). */
internal val OBJECTIVE_C_WEB_WORDS = OBJECTIVE_C_RX_WORDS + setOf(
    "WKWebView", "UIWebView", "WKWebViewConfiguration", "WKUserContentController",
    "WKUserScript", "WKScriptMessage", "WKNavigation", "WKNavigationAction",
    "WKNavigationResponse", "WKFrameInfo", "WKWindowFeatures", "WKPreferences",
    "WKWebpagePreferences", "WKWebsiteDataStore", "WKHTTPCookieStore", "WKBackForwardList",
    "WKBackForwardListItem", "WKDownload", "WKFindConfiguration", "WKFindResult",
    "SFSafariViewController", "ASWebAuthenticationSession", "WKContentWorld", "WKSecurityOrigin",
    "WKOpenPanelParameters", "WKNavigationDelegate", "WKUIDelegate", "WKScriptMessageHandler",
    "WKDownloadDelegate", "SFSafariViewControllerDelegate", "WKURLSchemeHandler", "WKWebsiteDataRecord",
    "SFContentBlockerManager"
)

/** QR and barcode words beside the previous audit set. (v0.1.325 QR and barcode audit). */
internal val KOTLIN_QR_WORDS = KOTLIN_WEB_WORDS + setOf(
    "BarcodeScanner", "BarcodeScannerOptions", "BarcodeScanning", "Barcode",
    "BarcodeFormat", "BarcodeDetector", "MultiFormatWriter", "MultiFormatReader",
    "QRCodeWriter", "QRCodeReader", "Code128Writer", "Code39Writer",
    "Code93Writer", "EAN13Writer", "EAN8Writer", "UPCAWriter",
    "UPCEWriter", "ITFWriter", "PDF417Writer", "DataMatrixWriter",
    "AztecWriter", "CodaBarWriter", "ResultPoint", "ResultMetadataType",
    "BinaryBitmap", "LuminanceSource", "RGBLuminanceSource", "PlanarYUVLuminanceSource",
    "HybridBinarizer", "GlobalHistogramBinarizer", "Binarizer", "BitMatrix",
    "BitArray", "EncodeHintType", "DecodeHintType", "MultiFormatOneDReader",
    "OneDReader", "Detector", "GenericGF", "ReedSolomonEncoder",
    "ReedSolomonDecoder", "ScanOptions", "ScanContract", "IntentIntegrator",
    "IntentResult", "DecoratedBarcodeView", "BarcodeView", "BarcodeCallback",
    "BarcodeResult", "CompoundBarcodeView", "CameraPreview", "InputImage",
    "rememberQrCodePainter"
)

/** QR and barcode words beside the previous audit set. (v0.1.325 QR and barcode audit). */
internal val JAVA_QR_WORDS = JAVA_WEB_WORDS + setOf(
    "BarcodeScanner", "BarcodeScannerOptions", "BarcodeScanning", "Barcode",
    "BarcodeFormat", "BarcodeDetector", "MultiFormatWriter", "MultiFormatReader",
    "QRCodeWriter", "QRCodeReader", "Code128Writer", "Code39Writer",
    "Code93Writer", "EAN13Writer", "EAN8Writer", "UPCAWriter",
    "UPCEWriter", "ITFWriter", "PDF417Writer", "DataMatrixWriter",
    "AztecWriter", "CodaBarWriter", "Result", "ResultPoint",
    "ResultMetadataType", "BinaryBitmap", "LuminanceSource", "RGBLuminanceSource",
    "PlanarYUVLuminanceSource", "HybridBinarizer", "GlobalHistogramBinarizer", "Binarizer",
    "BitMatrix", "BitArray", "EncodeHintType", "DecodeHintType",
    "MultiFormatOneDReader", "OneDReader", "Detector", "Decoder",
    "GenericGF", "ReedSolomonEncoder", "ReedSolomonDecoder", "ScanOptions",
    "ScanContract", "IntentIntegrator", "IntentResult", "DecoratedBarcodeView",
    "BarcodeView", "BarcodeCallback", "BarcodeResult", "CompoundBarcodeView",
    "CameraPreview", "InputImage"
)

/** QR and barcode words beside the previous audit set. (v0.1.325 QR and barcode audit). */
internal val JAVASCRIPT_QR_WORDS = JAVASCRIPT_WEB_WORDS + setOf(
    "BrowserMultiFormatReader", "BrowserQRCodeReader", "BrowserBarcodeReader", "BrowserCodeReader",
    "BrowserAztecCodeReader", "BrowserDatamatrixCodeReader", "BrowserPDF417Reader", "MultiFormatReader",
    "MultiFormatWriter", "QRCodeReader", "QRCodeWriter", "BarcodeFormat",
    "DecodeHintType", "EncodeHintType", "Result", "ResultPoint",
    "ResultMetadataType", "BinaryBitmap", "HybridBinarizer", "GlobalHistogramBinarizer",
    "LuminanceSource", "RGBLuminanceSource", "HTMLCanvasElementLuminanceSource", "BitMatrix",
    "BitArray", "AztecCodeReader", "DataMatrixReader", "PDF417Reader",
    "Code128Reader", "Code39Reader", "Code93Reader", "EAN13Reader",
    "EAN8Reader", "UPCAReader", "UPCEReader", "ITFReader",
    "OneDReader", "Html5Qrcode", "Html5QrcodeScanner", "Html5QrcodeSupportedFormats",
    "Html5QrcodeScannerState", "BarcodeDetector", "DetectedBarcode", "jsQR",
    "QRCode", "Quagga"
)

/** QR and barcode words beside the previous audit set. (v0.1.325 QR and barcode audit). */
internal val SWIFT_QR_WORDS = SWIFT_WEB_WORDS + setOf(
    "AVCaptureMetadataOutputObjectsDelegate", "AVMetadataObject", "AVMetadataMachineReadableCodeObject", "CIFilter",
    "CIQRCodeGenerator", "CodeScanner", "CodeScannerView", "ScanResult",
    "VNDetectBarcodesRequest", "VNBarcodeObservation", "VNBarcodeSymbology", "EFQRCode",
    "QRCode", "QRCodeGenerator", "BarcodeScanner"
)

/** QR and barcode words beside the previous audit set. (v0.1.325 QR and barcode audit). */
internal val DART_QR_WORDS = DART_WEB_WORDS + setOf(
    "MobileScanner", "MobileScannerController", "BarcodeCapture", "Barcode",
    "BarcodeFormat", "BarcodeType", "QrImageView", "QrPainter",
    "QrCode", "QrImage", "QrValidator", "QrValidationResult",
    "QrError", "QrEyeStyle", "QrDataModuleStyle", "QrEmbeddedImageStyle",
    "QrEyeShape", "QrDataModuleShape", "QRView", "QRViewController",
    "AiBarcodeScanner", "BarcodeScanner", "ScanOptions", "AndroidOptions",
    "IosOptions", "FlutterBarcodeScanner", "PrettyQrView", "PrettyQrDecoration",
    "PrettyQrShape"
)

/** QR and barcode words beside the previous audit set. (v0.1.325 QR and barcode audit). */
internal val SCALA_QR_WORDS = SCALA_WEB_WORDS + setOf(
    "BarcodeScanner", "BarcodeScannerOptions", "BarcodeScanning", "Barcode",
    "BarcodeFormat", "BarcodeDetector", "MultiFormatWriter", "MultiFormatReader",
    "QRCodeWriter", "QRCodeReader", "Code128Writer", "Code39Writer",
    "Code93Writer", "EAN13Writer", "EAN8Writer", "UPCAWriter",
    "UPCEWriter", "ITFWriter", "PDF417Writer", "DataMatrixWriter",
    "AztecWriter", "CodaBarWriter", "Result", "ResultPoint",
    "ResultMetadataType", "BinaryBitmap", "LuminanceSource", "RGBLuminanceSource",
    "PlanarYUVLuminanceSource", "HybridBinarizer", "GlobalHistogramBinarizer", "Binarizer",
    "BitMatrix", "BitArray", "EncodeHintType", "DecodeHintType",
    "Writer", "Reader", "MultiFormatOneDReader", "OneDReader",
    "Detector", "Decoder", "GenericGF", "ReedSolomonEncoder",
    "ReedSolomonDecoder", "ScanOptions", "ScanContract", "IntentIntegrator",
    "IntentResult", "DecoratedBarcodeView", "BarcodeView", "BarcodeCallback",
    "BarcodeResult", "CompoundBarcodeView", "CameraPreview", "InputImage"
)

/** QR and barcode words beside the previous audit set. (v0.1.325 QR and barcode audit). */
internal val CSHARP_QR_WORDS = CSHARP_WEB_WORDS + setOf(
    "BarcodeReader", "BarcodeWriter", "BarcodeFormat", "Result",
    "ResultPoint", "BinaryBitmap", "HybridBinarizer", "GlobalHistogramBinarizer",
    "LuminanceSource", "RGBLuminanceSource", "BitMatrix", "MultiFormatWriter",
    "MultiFormatReader", "QRCodeWriter", "QRCodeReader", "DecodeHintType",
    "EncodeHintType", "ZXingScannerPage", "ZXingScannerView", "ZXingBarcodeImageView",
    "IBarcodeReader", "IBarcodeWriter", "BarcodeReaderGeneric", "BarcodeWriterGeneric",
    "QRCodeGenerator", "QRCodeData", "QRCode", "PayloadGenerator",
    "MobileBarcodeScanner", "MobileBarcodeScanningOptions", "ZXingDefaultOverlay", "ZXingOverlay",
    "BarcodeGeneratorView", "BarcodeDetectionEventArgs", "BarcodeResult", "CameraBarcodeReaderView",
    "CameraBarcodeReaderViewOptions"
)

/** QR and barcode words beside the previous audit set. (v0.1.325 QR and barcode audit). */
internal val GROOVY_QR_WORDS = GROOVY_WEB_WORDS + setOf(
    "BarcodeScanner", "BarcodeScannerOptions", "BarcodeScanning", "Barcode",
    "BarcodeFormat", "BarcodeDetector", "MultiFormatWriter", "MultiFormatReader",
    "QRCodeWriter", "QRCodeReader", "Code128Writer", "Code39Writer",
    "Code93Writer", "EAN13Writer", "EAN8Writer", "UPCAWriter",
    "UPCEWriter", "ITFWriter", "PDF417Writer", "DataMatrixWriter",
    "AztecWriter", "CodaBarWriter", "Result", "ResultPoint",
    "ResultMetadataType", "BinaryBitmap", "LuminanceSource", "RGBLuminanceSource",
    "PlanarYUVLuminanceSource", "HybridBinarizer", "GlobalHistogramBinarizer", "Binarizer",
    "BitMatrix", "BitArray", "EncodeHintType", "DecodeHintType",
    "MultiFormatOneDReader", "OneDReader", "Detector", "Decoder",
    "GenericGF", "ReedSolomonEncoder", "ReedSolomonDecoder", "ScanOptions",
    "ScanContract", "IntentIntegrator", "IntentResult", "DecoratedBarcodeView",
    "BarcodeView", "BarcodeCallback", "BarcodeResult", "CompoundBarcodeView",
    "CameraPreview", "InputImage"
)

/** QR and barcode words beside the previous audit set. (v0.1.325 QR and barcode audit). */
internal val OBJECTIVE_C_QR_WORDS = OBJECTIVE_C_WEB_WORDS + setOf(
    "AVCaptureMetadataOutput", "AVCaptureMetadataOutputObjectsDelegate", "AVMetadataObject", "AVMetadataMachineReadableCodeObject",
    "AVMetadataObjectType", "CIFilter", "CIQRCodeGenerator", "CIQRCodeFeature",
    "CIDetector", "CIFeature"
)

/** Audio playback and recording words beside the previous audit set. (v0.1.326 audio audit). */
internal val KOTLIN_AUDIO_WORDS = KOTLIN_QR_WORDS + setOf(
    "MediaPlayer", "SoundPool", "AudioAttributes", "AudioFocusRequest",
    "AudioDeviceInfo", "AudioDeviceCallback", "AudioPlaybackConfiguration", "AudioRecordingConfiguration",
    "AudioPolicy", "AudioRouting", "AudioEffect", "Equalizer",
    "BassBoost", "Virtualizer", "PresetReverb", "EnvironmentalReverb",
    "LoudnessEnhancer", "Visualizer", "MediaMetadata", "MediaMetadataRetriever",
    "MediaSession", "MediaController", "MediaBrowser", "MediaBrowserService",
    "MediaDescription", "MediaRouter", "MediaRouteSelector", "MediaRouteProvider",
    "PlaybackState", "Rating", "VolumeProvider", "MediaScannerConnection",
    "Ringtone", "RingtoneManager", "ToneGenerator", "AudioTimestamp",
    "AudioPresentation", "AudioShaper", "ExoPlayer", "SimpleExoPlayer",
    "Player", "MediaItem", "MediaSource", "ProgressiveMediaSource",
    "DashMediaSource", "HlsMediaSource", "SmoothStreamingMediaSource", "RtspMediaSource",
    "ConcatenatingMediaSource", "MergingMediaSource", "ClippingMediaSource", "LoopingMediaSource",
    "DefaultDataSource", "DefaultHttpDataSource", "CacheDataSource", "SimpleCache",
    "DefaultRenderersFactory", "DefaultTrackSelector", "TrackSelector", "LoadControl",
    "DefaultLoadControl", "BandwidthMeter", "DefaultBandwidthMeter", "AnalyticsListener",
    "PlayerView", "StyledPlayerView", "PlayerControlView", "MediaSessionService",
    "MediaLibraryService", "DefaultMediaNotificationProvider", "AudioSink", "DefaultAudioSink",
    "AudioProcessor", "SonicAudioProcessor", "SilenceSkippingAudioProcessor", "MediaCodecAudioRenderer",
    "MediaCodecVideoRenderer", "TextRenderer", "MetadataRenderer", "Renderer",
    "RenderersFactory", "TrackSelection", "TrackSelectionParameters", "ExoPlaybackException",
    "PlaybackException", "Timeline", "Tracks", "TrackGroup",
    "Format", "Cue", "Subtitle"
)

/** Audio playback and recording words beside the previous audit set. (v0.1.326 audio audit). */
internal val JAVA_AUDIO_WORDS = JAVA_QR_WORDS + setOf(
    "MediaPlayer", "SoundPool", "AudioAttributes", "AudioFocusRequest",
    "AudioDeviceInfo", "AudioDeviceCallback", "AudioPlaybackConfiguration", "AudioRecordingConfiguration",
    "AudioPolicy", "AudioRouting", "AudioEffect", "Equalizer",
    "BassBoost", "Virtualizer", "PresetReverb", "EnvironmentalReverb",
    "LoudnessEnhancer", "Visualizer", "MediaMetadata", "MediaMetadataRetriever",
    "MediaSession", "MediaController", "MediaBrowser", "MediaBrowserService",
    "MediaDescription", "MediaRouter", "MediaRouteSelector", "MediaRouteProvider",
    "PlaybackState", "Rating", "VolumeProvider", "MediaScannerConnection",
    "Ringtone", "RingtoneManager", "ToneGenerator", "AudioTimestamp",
    "AudioPresentation", "AudioShaper", "ExoPlayer", "SimpleExoPlayer",
    "Player", "MediaItem", "MediaSource", "ProgressiveMediaSource",
    "DashMediaSource", "HlsMediaSource", "SmoothStreamingMediaSource", "RtspMediaSource",
    "ConcatenatingMediaSource", "MergingMediaSource", "ClippingMediaSource", "LoopingMediaSource",
    "DefaultDataSource", "DefaultHttpDataSource", "CacheDataSource", "SimpleCache",
    "DefaultRenderersFactory", "DefaultTrackSelector", "TrackSelector", "LoadControl",
    "DefaultLoadControl", "BandwidthMeter", "DefaultBandwidthMeter", "AnalyticsListener",
    "PlayerView", "StyledPlayerView", "PlayerControlView", "MediaSessionService",
    "MediaLibraryService", "DefaultMediaNotificationProvider", "AudioSink", "DefaultAudioSink",
    "AudioProcessor", "SonicAudioProcessor", "SilenceSkippingAudioProcessor", "MediaCodecAudioRenderer",
    "MediaCodecVideoRenderer", "TextRenderer", "MetadataRenderer", "Renderer",
    "RenderersFactory", "TrackSelection", "TrackSelectionParameters", "ExoPlaybackException",
    "PlaybackException", "Timeline", "Tracks", "TrackGroup",
    "Format", "Cue", "Subtitle"
)

/** Audio playback and recording words beside the previous audit set. (v0.1.326 audio audit). */
internal val JAVASCRIPT_AUDIO_WORDS = JAVASCRIPT_QR_WORDS + setOf(
    "AudioContext", "OfflineAudioContext", "BaseAudioContext", "AudioNode",
    "AudioParam", "AudioBuffer", "AudioBufferSourceNode", "AudioDestinationNode",
    "AudioListener", "AudioScheduledSourceNode", "AudioWorklet", "AudioWorkletNode",
    "AudioWorkletProcessor", "AnalyserNode", "BiquadFilterNode", "ChannelMergerNode",
    "ChannelSplitterNode", "ConstantSourceNode", "ConvolverNode", "DelayNode",
    "DynamicsCompressorNode", "GainNode", "IIRFilterNode", "MediaElementAudioSourceNode",
    "MediaStreamAudioDestinationNode", "MediaStreamAudioSourceNode", "MediaStreamTrackAudioSourceNode", "OscillatorNode",
    "PannerNode", "PeriodicWave", "ScriptProcessorNode", "StereoPannerNode",
    "WaveShaperNode", "webkitAudioContext", "MediaRecorderErrorEvent", "BlobEvent",
    "AudioProcessingEvent", "OfflineAudioCompletionEvent", "AudioTrack", "AudioTrackList",
    "Howler", "Howl", "WaveSurfer"
)

/** Audio playback and recording words beside the previous audit set. (v0.1.326 audio audit). */
internal val SWIFT_AUDIO_WORDS = SWIFT_QR_WORDS + setOf(
    "AVAudioSession", "AVPlayerItem", "AVPlayerLayer", "AVQueuePlayer",
    "AVAudioNode", "AVAudioUnit", "AVAudioUnitEffect", "AVAudioUnitEQ",
    "AVAudioUnitReverb", "AVAudioUnitDelay", "AVAudioUnitDistortion", "AVAudioUnitTimePitch",
    "AVAudioUnitVarispeed", "AVAudioUnitSampler", "AVAudioUnitMIDIInstrument", "AVAudioMixerNode",
    "AVAudioInputNode", "AVAudioOutputNode", "AVAudioPlayerNode", "AVAudioPCMBuffer",
    "AVAudioBuffer", "AVAudioCompressedBuffer", "AVAudioFormat", "AVAudioChannelLayout",
    "AVAudioConverter", "AVAudioFile", "AVAudioTime", "AVAudioSessionRouteDescription",
    "AVAudioSessionPortDescription", "AVAudioSessionChannelDescription", "AVAudioSessionDataSourceDescription", "AVAudioRecorderDelegate",
    "AVAudioPlayerDelegate", "AVPlayerItemOutput", "AVPlayerItemVideoOutput", "AVPlayerItemMetadataOutput",
    "AVPlayerItemLegibleOutput", "AVPlayerItemTrack", "AVAsset", "AVURLAsset",
    "AVAssetTrack", "AVAssetExportSession", "AVMetadataItem", "MPMusicPlayerController",
    "MPRemoteCommandCenter", "MPNowPlayingInfoCenter", "MPVolumeView", "AVRoutePickerView",
    "AVPictureInPictureController", "AVPlayerViewController"
)

/** Audio playback and recording words beside the previous audit set. (v0.1.326 audio audit). */
internal val DART_AUDIO_WORDS = DART_QR_WORDS + setOf(
    "AudioSource", "ConcatenatingAudioSource", "ClippingAudioSource", "SilenceAudioSource",
    "UriAudioSource", "StreamAudioSource", "LockCachingAudioSource", "AudioLoadConfiguration",
    "AndroidLoadControl", "DarwinLoadControl", "PlayerState", "ProcessingState",
    "LoopMode", "ShuffleMode", "PlaybackEvent", "IcyMetadata",
    "IcyInfo", "PositionData", "AudioSession", "AudioSessionConfiguration",
    "AndroidAudioManager", "InputDevice", "AudioEncoder", "AudioInterruptionEvent",
    "AudioBecomingNoisyEvent", "AudioDevicesChangedEvent", "AndroidAudioFocusGainType", "AndroidAudioAttributes",
    "AndroidAudioUsage", "AndroidAudioContentType", "AndroidAudioFlags", "AVAudioSessionCategory",
    "AVAudioSessionMode", "AVAudioSessionCategoryOptions", "AVAudioSessionRouteSharingPolicy", "AVAudioSessionSetActiveOptions",
    "FlutterSoundPlayer", "FlutterSoundRecorder", "AssetsAudioPlayer", "Audio",
    "Audios", "Metas", "Playlist", "Playing",
    "RealtimePlayingInfos"
)

/** Audio playback and recording words beside the previous audit set. (v0.1.326 audio audit). */
internal val SCALA_AUDIO_WORDS = SCALA_QR_WORDS + setOf(
    "MediaPlayer", "SoundPool", "AudioAttributes", "AudioFocusRequest",
    "AudioDeviceInfo", "AudioDeviceCallback", "AudioPlaybackConfiguration", "AudioRecordingConfiguration",
    "AudioPolicy", "AudioRouting", "AudioEffect", "Equalizer",
    "BassBoost", "Virtualizer", "PresetReverb", "EnvironmentalReverb",
    "LoudnessEnhancer", "Visualizer", "MediaMetadata", "MediaMetadataRetriever",
    "MediaSession", "MediaController", "MediaBrowser", "MediaBrowserService",
    "MediaDescription", "MediaRouter", "MediaRouteSelector", "MediaRouteProvider",
    "PlaybackState", "Rating", "VolumeProvider", "MediaScannerConnection",
    "Ringtone", "RingtoneManager", "ToneGenerator", "AudioTimestamp",
    "AudioPresentation", "AudioShaper", "ExoPlayer", "SimpleExoPlayer",
    "Player", "MediaItem", "MediaSource", "ProgressiveMediaSource",
    "DashMediaSource", "HlsMediaSource", "SmoothStreamingMediaSource", "RtspMediaSource",
    "ConcatenatingMediaSource", "MergingMediaSource", "ClippingMediaSource", "LoopingMediaSource",
    "DefaultDataSource", "DefaultHttpDataSource", "CacheDataSource", "SimpleCache",
    "DefaultRenderersFactory", "DefaultTrackSelector", "TrackSelector", "LoadControl",
    "DefaultLoadControl", "BandwidthMeter", "DefaultBandwidthMeter", "AnalyticsListener",
    "PlayerView", "StyledPlayerView", "PlayerControlView", "MediaSessionService",
    "MediaLibraryService", "DefaultMediaNotificationProvider", "AudioSink", "DefaultAudioSink",
    "AudioProcessor", "SonicAudioProcessor", "SilenceSkippingAudioProcessor", "MediaCodecAudioRenderer",
    "MediaCodecVideoRenderer", "TextRenderer", "MetadataRenderer", "Renderer",
    "RenderersFactory", "TrackSelection", "TrackSelectionParameters", "ExoPlaybackException",
    "PlaybackException", "Timeline", "Tracks", "TrackGroup",
    "Format", "Cue", "Subtitle"
)

/** Audio playback and recording words beside the previous audit set. (v0.1.326 audio audit). */
internal val CSHARP_AUDIO_WORDS = CSHARP_QR_WORDS + setOf(
    "MediaPlayer", "MediaElement", "WaveOutEvent", "WaveInEvent",
    "WaveFileReader", "WaveFileWriter", "Mp3FileReader", "AudioFileReader",
    "WaveStream", "WaveFormat", "WaveChannel32", "WaveMixerStream32",
    "WaveOut", "WaveIn", "AsioOut", "WasapiOut",
    "WasapiCapture", "DirectSoundOut", "BufferedWaveProvider", "MixingSampleProvider",
    "SampleChannel", "VolumeSampleProvider", "PanningSampleProvider", "MeteringSampleProvider",
    "ISampleProvider", "IWaveProvider", "IWavePlayer", "IWaveIn",
    "SoundPlayer", "SystemSounds", "MediaPlayerElement", "MediaTransportControls",
    "AudioGraph", "AudioDeviceInputNode", "AudioDeviceOutputNode", "AudioFileInputNode",
    "AudioFileOutputNode", "AudioFrameInputNode", "AudioFrameOutputNode", "AudioSubmixNode",
    "AudioEmitter", "AudioListener", "WindowsMediaPlayer", "AxWindowsMediaPlayer",
    "LibVLC", "IMediaManager", "MediaItem", "MediaNotificationManager",
    "IAudioManager", "IAudioPlayer", "IAudioRecorder", "AudioRecorderOptions",
    "AudioStream"
)

/** Audio playback and recording words beside the previous audit set. (v0.1.326 audio audit). */
internal val GROOVY_AUDIO_WORDS = GROOVY_QR_WORDS + setOf(
    "MediaPlayer", "SoundPool", "AudioAttributes", "AudioFocusRequest",
    "AudioDeviceInfo", "AudioDeviceCallback", "AudioPlaybackConfiguration", "AudioRecordingConfiguration",
    "AudioPolicy", "AudioRouting", "AudioEffect", "Equalizer",
    "BassBoost", "Virtualizer", "PresetReverb", "EnvironmentalReverb",
    "LoudnessEnhancer", "Visualizer", "MediaMetadata", "MediaMetadataRetriever",
    "MediaSession", "MediaController", "MediaBrowser", "MediaBrowserService",
    "MediaDescription", "MediaRouter", "MediaRouteSelector", "MediaRouteProvider",
    "PlaybackState", "Rating", "VolumeProvider", "MediaScannerConnection",
    "Ringtone", "RingtoneManager", "ToneGenerator", "AudioTimestamp",
    "AudioPresentation", "AudioShaper", "ExoPlayer", "SimpleExoPlayer",
    "Player", "MediaItem", "MediaSource", "ProgressiveMediaSource",
    "DashMediaSource", "HlsMediaSource", "SmoothStreamingMediaSource", "RtspMediaSource",
    "ConcatenatingMediaSource", "MergingMediaSource", "ClippingMediaSource", "LoopingMediaSource",
    "DefaultDataSource", "DefaultHttpDataSource", "CacheDataSource", "SimpleCache",
    "DefaultRenderersFactory", "DefaultTrackSelector", "TrackSelector", "LoadControl",
    "DefaultLoadControl", "BandwidthMeter", "DefaultBandwidthMeter", "AnalyticsListener",
    "PlayerView", "StyledPlayerView", "PlayerControlView", "MediaSessionService",
    "MediaLibraryService", "DefaultMediaNotificationProvider", "AudioSink", "DefaultAudioSink",
    "AudioProcessor", "SonicAudioProcessor", "SilenceSkippingAudioProcessor", "MediaCodecAudioRenderer",
    "MediaCodecVideoRenderer", "TextRenderer", "MetadataRenderer", "Renderer",
    "RenderersFactory", "TrackSelection", "TrackSelectionParameters", "ExoPlaybackException",
    "PlaybackException", "Timeline", "Tracks", "TrackGroup",
    "Format", "Cue", "Subtitle"
)

/** Audio playback and recording words beside the previous audit set. (v0.1.326 audio audit). */
internal val OBJECTIVE_C_AUDIO_WORDS = OBJECTIVE_C_QR_WORDS + setOf(
    "AVAudioSession", "AVPlayerItem", "AVPlayerLayer", "AVQueuePlayer",
    "AVAudioNode", "AVAudioUnit", "AVAudioMixerNode", "AVAudioInputNode",
    "AVAudioOutputNode", "AVAudioPlayerNode", "AVAudioPCMBuffer", "AVAudioBuffer",
    "AVAudioFormat", "AVAudioConverter", "AVAudioFile", "AVAudioTime",
    "AVAudioSessionRouteDescription", "AVAudioSessionPortDescription", "AVAsset", "AVURLAsset",
    "AVAssetTrack", "AVAssetReader", "AVAssetWriter", "AVAssetExportSession",
    "AVMetadataItem", "MPMusicPlayerController", "MPRemoteCommandCenter", "MPNowPlayingInfoCenter",
    "MPVolumeView", "AVRoutePickerView", "AVPictureInPictureController", "AVPlayerViewController",
    "AVAudioPlayerDelegate", "AVAudioRecorderDelegate"
)

/** Contacts and calendar words beside the previous audit set. (v0.1.327 contact audit). */
internal val KOTLIN_CONTACT_WORDS = KOTLIN_AUDIO_WORDS + setOf(
    "ContactsContract", "CalendarContract", "Contacts", "CommonDataKinds",
    "Phone", "StructuredName", "StructuredPostal", "Organization",
    "Im", "Nickname", "Note", "Photo",
    "Website", "Identity", "SipAddress", "GroupMembership",
    "RawContacts", "RawContact", "DataKinds", "Groups",
    "ContactGroup", "QuickContact", "AggregationExceptions", "DeletedContacts",
    "DisplayPhoto", "StatusUpdates", "Presence", "StreamItems",
    "StreamItemPhotos", "ContactOptionsColumns", "ContactColumns", "Calendars",
    "Events", "Instances", "Attendees", "Reminders",
    "ExtendedProperties", "CalendarAlerts", "CalendarCache", "Event",
    "Attendee", "Reminder", "Contact", "VCard",
    "VCardProperty", "Telephone", "Birthday", "Anniversary",
    "Title", "Categories", "Geo", "Kind",
    "Gender", "Related", "VEvent", "VTodo",
    "VJournal", "VFreeBusy", "VTimeZone", "VAlarm",
    "Organizer", "RecurrenceRule", "EventAttendee", "EventReminder",
    "EventDateTime", "CalendarList", "CalendarListEntry", "FreeBusyRequest",
    "FreeBusyResponse", "AclRule", "ContactInfo", "ContactField",
    "ContactName", "ContactOrganization", "ContactAddress"
)

/** Contacts and calendar words beside the previous audit set. (v0.1.327 contact audit). */
internal val JAVA_CONTACT_WORDS = JAVA_AUDIO_WORDS + setOf(
    "ContactsContract", "CalendarContract", "Contacts", "CommonDataKinds",
    "Phone", "StructuredName", "StructuredPostal", "Organization",
    "Im", "Nickname", "Note", "Photo",
    "Website", "Identity", "SipAddress", "GroupMembership",
    "RawContacts", "RawContact", "DataKinds", "Groups",
    "ContactGroup", "QuickContact", "AggregationExceptions", "DeletedContacts",
    "DisplayPhoto", "StatusUpdates", "Presence", "StreamItems",
    "StreamItemPhotos", "ContactOptionsColumns", "ContactColumns", "Calendars",
    "Events", "Instances", "Attendees", "Reminders",
    "ExtendedProperties", "CalendarAlerts", "CalendarCache", "Event",
    "Attendee", "Reminder", "Contact", "VCard",
    "VCardProperty", "Telephone", "Birthday", "Anniversary",
    "Title", "Role", "Categories", "Geo",
    "Kind", "Gender", "Related", "VEvent",
    "VTodo", "VJournal", "VFreeBusy", "VTimeZone",
    "VAlarm", "Organizer", "RecurrenceRule", "EventAttendee",
    "EventReminder", "EventDateTime", "CalendarList", "CalendarListEntry",
    "FreeBusyRequest", "FreeBusyResponse", "AclRule", "ContactInfo",
    "ContactField", "ContactName", "ContactOrganization", "ContactAddress"
)

/** Contacts and calendar words beside the previous audit set. (v0.1.327 contact audit). */
internal val JAVASCRIPT_CONTACT_WORDS = JAVASCRIPT_AUDIO_WORDS + setOf(
    "ContactsManager", "ContactInfo", "ContactAddress", "ContactProperty",
    "Contact", "ContactField", "ContactName", "ContactOrganization",
    "PhoneNumber", "EmailAddress", "PostalAddress", "InstantMessageAddress",
    "Calendar", "EventApi", "EventInput", "EventSourceInput",
    "CalendarOptions", "DateSelectArg", "EventClickArg", "EventDropArg",
    "ViewApi", "DayCellContentArg", "Attendee", "Reminder",
    "RRule", "RRuleSet", "Frequency", "Weekday",
    "VCard", "ICalendar", "CalendarEvent", "EventAttendee",
    "EventReminder"
)

/** Contacts and calendar words beside the previous audit set. (v0.1.327 contact audit). */
internal val SWIFT_CONTACT_WORDS = SWIFT_AUDIO_WORDS + setOf(
    "CNContact", "CNMutableContact", "CNContactStore", "CNContactFetchRequest",
    "CNContactFormatter", "CNContactProperty", "CNLabeledValue", "CNPhoneNumber",
    "CNPostalAddress", "CNMutablePostalAddress", "CNPostalAddressFormatter", "CNContactRelation",
    "CNSocialProfile", "CNInstantMessageAddress", "CNGroup", "CNMutableGroup",
    "CNContainer", "CNSaveRequest", "CNContactVCardSerialization", "CNContactViewController",
    "CNContactPickerViewController", "CNContactPickerDelegate", "CNContactViewControllerDelegate", "CNAuthorizationStatus",
    "CNEntityType", "CNContactType", "EKEvent", "EKEventStore",
    "EKCalendar", "EKCalendarItem", "EKReminder", "EKAlarm",
    "EKParticipant", "EKAttendee", "EKOrganizer", "EKRecurrenceRule",
    "EKRecurrenceEnd", "EKRecurrenceDayOfWeek", "EKStructuredLocation", "EKSource",
    "EKCalendarChooser", "EKEventViewController", "EKEventEditViewController", "EKEventEditViewDelegate",
    "EKEventViewDelegate", "EKCalendarChooserDelegate", "EKEventAvailability", "EKEventStatus",
    "EKParticipantRole", "EKParticipantStatus", "EKParticipantType", "EKSpan",
    "EKEntityType", "EKAuthorizationStatus", "EKSourceType", "EKCalendarType",
    "EKReminderPriority", "ABAddressBook", "ABRecord", "ABPerson",
    "ABGroup", "ABMultiValue", "Event", "Attendee",
    "Reminder", "Contact"
)

/** Contacts and calendar words beside the previous audit set. (v0.1.327 contact audit). */
internal val DART_CONTACT_WORDS = DART_AUDIO_WORDS + setOf(
    "Contact", "FlutterContacts", "Phone", "Email",
    "Address", "Organization", "Website", "SocialMedia",
    "Event", "Note", "Name", "Account",
    "Group", "FastContacts", "StructuredName", "Item",
    "PostalAddress", "DeviceCalendarPlugin", "Calendar", "Attendee",
    "Reminder", "RecurrenceRule", "RecurrenceFrequency", "DaysOfWeek",
    "WeekOfMonth", "EventStatus", "AttendeeStatus", "AttendeeRole",
    "AttendeeType", "Add2Calendar", "IOSParams", "AndroidParams",
    "Recurrence", "Frequency", "TableCalendar", "CalendarBuilders",
    "CalendarStyle", "HeaderStyle", "DaysOfWeekStyle", "CalendarFormat",
    "StartingDayOfWeek"
)

/** Contacts and calendar words beside the previous audit set. (v0.1.327 contact audit). */
internal val SCALA_CONTACT_WORDS = SCALA_AUDIO_WORDS + setOf(
    "ContactsContract", "CalendarContract", "Contacts", "CommonDataKinds",
    "Phone", "StructuredName", "StructuredPostal", "Organization",
    "Im", "Nickname", "Note", "Photo",
    "Website", "Identity", "SipAddress", "GroupMembership",
    "RawContacts", "RawContact", "DataKinds", "Groups",
    "ContactGroup", "QuickContact", "AggregationExceptions", "DeletedContacts",
    "DisplayPhoto", "StatusUpdates", "Presence", "StreamItems",
    "StreamItemPhotos", "ContactOptionsColumns", "ContactColumns", "Calendars",
    "Events", "Instances", "Attendees", "Reminders",
    "ExtendedProperties", "CalendarAlerts", "CalendarCache", "Event",
    "Attendee", "Reminder", "Calendar", "Contact",
    "VCard", "VCardProperty", "Telephone", "Birthday",
    "Anniversary", "Title", "Role", "Categories",
    "Geo", "Kind", "Gender", "Related",
    "VEvent", "VTodo", "VJournal", "VFreeBusy",
    "VTimeZone", "VAlarm", "Organizer", "RecurrenceRule",
    "EventAttendee", "EventReminder", "EventDateTime", "CalendarList",
    "CalendarListEntry", "FreeBusyRequest", "FreeBusyResponse", "AclRule",
    "ContactInfo", "ContactField", "ContactName", "ContactOrganization",
    "ContactAddress"
)

/** Contacts and calendar words beside the previous audit set. (v0.1.327 contact audit). */
internal val CSHARP_CONTACT_WORDS = CSHARP_AUDIO_WORDS + setOf(
    "Contact", "ContactStore", "ContactManager", "ContactInformation",
    "ContactPhone", "ContactEmail", "ContactAddress", "ContactJobInfo",
    "ContactSignificantOther", "ContactWebsite", "ContactDate", "ContactInstantMessage",
    "ContactAnnotation", "ContactAnnotationStore", "ContactList", "ContactPanel",
    "ContactFieldType", "ContactFieldCategory", "ContactPhoneKind", "ContactEmailKind",
    "ContactAddressKind", "ContactWebsiteKind", "ContactDateKind", "Appointment",
    "AppointmentStore", "AppointmentManager", "AppointmentCalendar", "AppointmentInvitee",
    "AppointmentRecurrence", "AppointmentProperties", "AppointmentDetailsKind", "AppointmentBusyStatus",
    "AppointmentSensitivity", "AppointmentParticipantRole", "AppointmentParticipantResponse", "AppointmentDayOfWeek",
    "AppointmentRecurrenceUnit", "AppointmentWeekOfMonth", "AppointmentStoreAccessType", "Calendar",
    "CalendarEvent", "CalendarReminder", "CalendarEventAttendee", "ICalendars",
    "Attendee", "Organizer", "Alarm", "RecurrencePattern",
    "FreeBusy", "Todo", "Journal", "CalDateTime",
    "Event", "EventAttendee", "EventReminder", "EventDateTime",
    "CalendarList", "CalendarListEntry", "AppointmentItem", "ContactItem",
    "DistListItem", "MeetingItem", "Recipients", "Recipient",
    "AddressEntry", "AddressEntries", "ExchangeUser"
)

/** Contacts and calendar words beside the previous audit set. (v0.1.327 contact audit). */
internal val GROOVY_CONTACT_WORDS = GROOVY_AUDIO_WORDS + setOf(
    "ContactsContract", "CalendarContract", "Contacts", "CommonDataKinds",
    "Phone", "StructuredName", "StructuredPostal", "Organization",
    "Im", "Nickname", "Note", "Photo",
    "Website", "Identity", "SipAddress", "GroupMembership",
    "RawContacts", "RawContact", "DataKinds", "Groups",
    "ContactGroup", "QuickContact", "AggregationExceptions", "DeletedContacts",
    "DisplayPhoto", "StatusUpdates", "Presence", "StreamItems",
    "StreamItemPhotos", "ContactOptionsColumns", "ContactColumns", "Calendars",
    "Events", "Instances", "Attendees", "Reminders",
    "ExtendedProperties", "CalendarAlerts", "CalendarCache", "Event",
    "Attendee", "Reminder", "Contact", "VCard",
    "VCardProperty", "Telephone", "Birthday", "Anniversary",
    "Title", "Role", "Categories", "Geo",
    "Kind", "Gender", "Related", "VEvent",
    "VTodo", "VJournal", "VFreeBusy", "VTimeZone",
    "VAlarm", "Organizer", "RecurrenceRule", "EventAttendee",
    "EventReminder", "EventDateTime", "CalendarList", "CalendarListEntry",
    "FreeBusyRequest", "FreeBusyResponse", "AclRule", "ContactInfo",
    "ContactField", "ContactName", "ContactOrganization", "ContactAddress"
)

/** Contacts and calendar words beside the previous audit set. (v0.1.327 contact audit). */
internal val OBJECTIVE_C_CONTACT_WORDS = OBJECTIVE_C_AUDIO_WORDS + setOf(
    "CNContact", "CNMutableContact", "CNContactStore", "CNContactFetchRequest",
    "CNContactFormatter", "CNContactProperty", "CNLabeledValue", "CNPhoneNumber",
    "CNPostalAddress", "CNMutablePostalAddress", "CNPostalAddressFormatter", "CNContactRelation",
    "CNSocialProfile", "CNInstantMessageAddress", "CNGroup", "CNMutableGroup",
    "CNContainer", "CNSaveRequest", "CNContactVCardSerialization", "CNContactViewController",
    "CNContactPickerViewController", "CNContactPickerDelegate", "CNContactViewControllerDelegate", "EKEvent",
    "EKEventStore", "EKCalendar", "EKCalendarItem", "EKReminder",
    "EKAlarm", "EKParticipant", "EKAttendee", "EKOrganizer",
    "EKRecurrenceRule", "EKRecurrenceEnd", "EKRecurrenceDayOfWeek", "EKStructuredLocation",
    "EKSource", "EKCalendarChooser", "EKEventViewController", "EKEventEditViewController",
    "EKEventEditViewDelegate", "EKEventViewDelegate", "EKCalendarChooserDelegate", "ABAddressBook",
    "ABRecord", "ABPerson", "ABGroup", "ABMultiValue",
    "Calendar", "Event", "Attendee", "Reminder",
    "Contact"
)

/** Biometric and credential words beside the previous audit set. (v0.1.328 bio audit). */
internal val KOTLIN_BIO_WORDS = KOTLIN_CONTACT_WORDS + setOf(
    "BiometricPrompt", "BiometricManager", "Biometric", "Authenticators",
    "PromptInfo", "CryptoObject", "AuthenticationCallback", "AuthenticationResult",
    "FingerprintManager", "Fingerprint", "FaceManager", "BiometricStateListener",
    "CredentialManager", "GetCredentialRequest", "GetCredentialResponse", "CreateCredentialRequest",
    "CreateCredentialResponse", "PrepareGetCredentialResponse", "GetPasswordOption", "GetPublicKeyCredentialOption",
    "GetGoogleIdOption", "GetSignInWithGoogleOption", "CreatePasswordRequest", "CreatePublicKeyCredentialRequest",
    "CreatePublicKeyCredentialResponse", "PublicKeyCredential", "PasswordCredential", "CustomCredential",
    "Credential", "CredentialOption", "GetCredentialException", "CreateCredentialException",
    "GetCredentialCancellationException", "GetCredentialInterruptedException", "GetCredentialProviderConfigurationException", "GetCredentialUnsupportedException",
    "GetCredentialUnknownException", "NoCredentialException", "CreateCredentialCancellationException", "CreateCredentialInterruptedException",
    "CreateCredentialProviderConfigurationException", "CreateCredentialUnsupportedException", "CreateCredentialUnknownException", "CreateCredentialCustomException",
    "CreateCustomCredentialRequest", "CreateCustomCredentialResponse", "GetCustomCredentialOption", "CredentialManagerCallback",
    "BeginGetCredentialRequest", "BeginGetCredentialResponse", "BeginCreateCredentialRequest", "BeginCreateCredentialResponse",
    "ClearCredentialStateRequest", "ClearCredentialStateException", "CredentialProviderService", "ProviderGetCredentialRequest",
    "ProviderCreateCredentialRequest", "BeginGetPasswordOption", "BeginGetPublicKeyCredentialOption", "BeginGetCustomCredentialOption",
    "BeginCreatePasswordRequest", "BeginCreatePublicKeyCredentialRequest", "CallingAppInfo", "CredentialEntry",
    "PasswordCredentialEntry", "PublicKeyCredentialEntry", "CustomCredentialEntry", "AuthenticationAction",
    "CreateEntry", "RemoteEntry", "CredentialDescription", "KeyguardManager",
    "KeyguardDismissCallback", "Fido2ApiClient", "PublicKeyCredentialCreationOptions", "PublicKeyCredentialRequestOptions",
    "AuthenticatorAttestationResponse", "AuthenticatorAssertionResponse", "AuthenticatorResponse", "PublicKeyCredentialDescriptor",
    "PublicKeyCredentialRpEntity", "PublicKeyCredentialUserEntity", "PublicKeyCredentialParameters", "PublicKeyCredentialType",
    "AuthenticatorSelectionCriteria", "AuthenticatorTransport", "AttestationConveyancePreference", "UserVerificationRequirement",
    "ResidentKeyRequirement", "SignalAllAcceptedCredentialsRequest", "SignalCurrentUserDetailsRequest", "SignalUnknownCredentialRequest",
    "AccountManager", "AccountAuthenticatorResponse", "AccountManagerCallback", "AccountManagerFuture",
    "AbstractAccountAuthenticator", "AuthenticatorDescription", "Account", "BiometricType",
    "BiometricStatus", "BiometricError", "BiometricException", "BiometricNotAvailableException",
    "BiometricNotEnrolledException", "BiometricLockoutException", "Passkey", "Authenticator"
)

/** Biometric and credential words beside the previous audit set. (v0.1.328 bio audit). */
internal val JAVA_BIO_WORDS = JAVA_CONTACT_WORDS + setOf(
    "BiometricPrompt", "BiometricManager", "Biometric", "Authenticators",
    "PromptInfo", "CryptoObject", "AuthenticationCallback", "AuthenticationResult",
    "FingerprintManager", "Fingerprint", "FaceManager", "BiometricStateListener",
    "CredentialManager", "GetCredentialRequest", "GetCredentialResponse", "CreateCredentialRequest",
    "CreateCredentialResponse", "PrepareGetCredentialResponse", "GetPasswordOption", "GetPublicKeyCredentialOption",
    "GetGoogleIdOption", "GetSignInWithGoogleOption", "CreatePasswordRequest", "CreatePublicKeyCredentialRequest",
    "CreatePublicKeyCredentialResponse", "PublicKeyCredential", "PasswordCredential", "CustomCredential",
    "Credential", "CredentialOption", "GetCredentialException", "CreateCredentialException",
    "GetCredentialCancellationException", "GetCredentialInterruptedException", "GetCredentialProviderConfigurationException", "GetCredentialUnsupportedException",
    "GetCredentialUnknownException", "NoCredentialException", "CreateCredentialCancellationException", "CreateCredentialInterruptedException",
    "CreateCredentialProviderConfigurationException", "CreateCredentialUnsupportedException", "CreateCredentialUnknownException", "CreateCredentialCustomException",
    "CreateCustomCredentialRequest", "CreateCustomCredentialResponse", "GetCustomCredentialOption", "CredentialManagerCallback",
    "BeginGetCredentialRequest", "BeginGetCredentialResponse", "BeginCreateCredentialRequest", "BeginCreateCredentialResponse",
    "ClearCredentialStateRequest", "ClearCredentialStateException", "CredentialProviderService", "ProviderGetCredentialRequest",
    "ProviderCreateCredentialRequest", "BeginGetPasswordOption", "BeginGetPublicKeyCredentialOption", "BeginGetCustomCredentialOption",
    "BeginCreatePasswordRequest", "BeginCreatePublicKeyCredentialRequest", "CallingAppInfo", "CredentialEntry",
    "PasswordCredentialEntry", "PublicKeyCredentialEntry", "CustomCredentialEntry", "AuthenticationAction",
    "CreateEntry", "RemoteEntry", "CredentialDescription", "KeyguardManager",
    "KeyguardDismissCallback", "Fido2ApiClient", "PublicKeyCredentialCreationOptions", "PublicKeyCredentialRequestOptions",
    "AuthenticatorAttestationResponse", "AuthenticatorAssertionResponse", "AuthenticatorResponse", "PublicKeyCredentialDescriptor",
    "PublicKeyCredentialRpEntity", "PublicKeyCredentialUserEntity", "PublicKeyCredentialParameters", "PublicKeyCredentialType",
    "AuthenticatorSelectionCriteria", "AuthenticatorTransport", "AttestationConveyancePreference", "UserVerificationRequirement",
    "ResidentKeyRequirement", "SignalAllAcceptedCredentialsRequest", "SignalCurrentUserDetailsRequest", "SignalUnknownCredentialRequest",
    "AccountManager", "AccountAuthenticatorResponse", "AccountManagerCallback", "AccountManagerFuture",
    "AbstractAccountAuthenticator", "AuthenticatorDescription", "Account", "BiometricType",
    "BiometricStatus", "BiometricError", "BiometricException", "BiometricNotAvailableException",
    "BiometricNotEnrolledException", "BiometricLockoutException", "Passkey", "Authenticator"
)

/** Biometric and credential words beside the previous audit set. (v0.1.328 bio audit). */
internal val JAVASCRIPT_BIO_WORDS = JAVASCRIPT_CONTACT_WORDS + setOf(
    "PublicKeyCredential", "AuthenticatorAttestationResponse", "AuthenticatorAssertionResponse", "AuthenticatorResponse",
    "Credential", "PasswordCredential", "FederatedCredential", "IdentityCredential",
    "CredentialsContainer", "CredentialRequestOptions", "CredentialCreationOptions", "PublicKeyCredentialCreationOptions",
    "PublicKeyCredentialRequestOptions", "PublicKeyCredentialDescriptor", "PublicKeyCredentialRpEntity", "PublicKeyCredentialUserEntity",
    "PublicKeyCredentialParameters", "AuthenticatorSelectionCriteria", "AuthenticatorTransport", "AttestationConveyancePreference",
    "UserVerificationRequirement", "ResidentKeyRequirement", "PublicKeyCredentialType", "AuthenticationExtensionsClientInputs",
    "AuthenticationExtensionsClientOutputs", "CollectedClientData", "CredentialMediationRequirement", "DigitalCredential",
    "DigitalCredentialRequestOptions", "OTPCredential", "WebAuthn", "Authenticator",
    "Passkey", "Biometric", "Fingerprint", "CredentialManagementOptions",
    "SignalAllAcceptedCredentialsRequest", "SignalCurrentUserDetailsRequest", "SignalUnknownCredentialRequest"
)

/** Biometric and credential words beside the previous audit set. (v0.1.328 bio audit). */
internal val SWIFT_BIO_WORDS = SWIFT_CONTACT_WORDS + setOf(
    "LAContext", "LAPolicy", "LAError", "LABiometryType",
    "LACredentialType", "LAErrorCode", "ASAuthorizationController", "ASAuthorization",
    "ASAuthorizationAppleIDCredential", "ASAuthorizationAppleIDProvider", "ASAuthorizationAppleIDRequest", "ASAuthorizationPasswordCredential",
    "ASAuthorizationPlatformPublicKeyCredentialProvider", "ASAuthorizationPlatformPublicKeyCredentialRegistration", "ASAuthorizationPlatformPublicKeyCredentialAssertion", "ASAuthorizationPublicKeyCredentialAttachment",
    "ASAuthorizationPublicKeyCredentialLargeBlobAssertionInput", "ASAuthorizationPublicKeyCredentialLargeBlobAssertionOutput", "ASAuthorizationPublicKeyCredentialLargeBlobRegistrationInput", "ASAuthorizationPublicKeyCredentialLargeBlobRegistrationOutput",
    "ASAuthorizationPublicKeyCredentialPRFAssertionInput", "ASAuthorizationPublicKeyCredentialPRFAssertionOutput", "ASAuthorizationPublicKeyCredentialPRFRegistrationInput", "ASAuthorizationPublicKeyCredentialPRFRegistrationOutput",
    "ASAuthorizationPublicKeyCredentialDescriptor", "ASAuthorizationPlatformPublicKeyCredentialDescriptor", "ASAuthorizationSecurityKeyPublicKeyCredentialProvider", "ASAuthorizationSecurityKeyPublicKeyCredentialRegistration",
    "ASAuthorizationSecurityKeyPublicKeyCredentialAssertion", "ASAuthorizationSecurityKeyPublicKeyCredentialDescriptor", "ASCredentialIdentity", "ASCredentialIdentityStore",
    "ASCredentialIdentityStoreState", "ASPasswordCredentialIdentity", "ASPasskeyCredentialIdentity", "ASAccountAuthenticationModificationController",
    "ASAccountAuthenticationModificationViewController", "ASWebAuthenticationPresentationContextProviding", "ASAuthorizationControllerDelegate", "ASAuthorizationControllerPresentationContextProviding",
    "ASAuthorizationError", "ASAuthorizationErrorCode", "ASAuthorizationScope", "ASAuthorizationAppleIDButton",
    "ASAuthorizationAppleIDButtonType", "ASAuthorizationAppleIDButtonStyle", "ASAuthorizationProvider", "ASAuthorizationRequest",
    "ASAuthorizationCredential", "ASAuthorizationPasswordRequest", "ASCredential", "Passkey",
    "Biometric", "SecAccessControl", "SecAccessControlCreateFlags", "SecKey",
    "SecCertificate"
)

/** Biometric and credential words beside the previous audit set. (v0.1.328 bio audit). */
internal val DART_BIO_WORDS = DART_CONTACT_WORDS + setOf(
    "LocalAuthentication", "BiometricType", "AuthenticationOptions", "AuthenticationMessages",
    "AndroidAuthMessages", "IOSAuthMessages", "WindowsAuthMessages", "AuthException",
    "LocalAuthException", "LocalAuthExceptionCode", "BiometricStorage", "BiometricStorageFile",
    "CanAuthenticateResponse", "PasskeyAuthenticator", "RegisterRequestType", "AuthenticateRequestType",
    "CredentialType", "RegisterResponseType", "AuthenticateResponseType", "RelyingParty",
    "AuthenticatorSelectionType", "PubKeyCredParamType", "ExcludeCredentialsType", "AllowCredentialsType",
    "AuthenticatorAttachment", "UserVerification", "Attestation", "ResidentKey",
    "Credential", "Passkey", "Passkeys", "Authenticator",
    "PublicKeyCredential", "FlutterSecureStorage", "SecureStorage", "Biometric",
    "Fingerprint"
)

/** Biometric and credential words beside the previous audit set. (v0.1.328 bio audit). */
internal val SCALA_BIO_WORDS = SCALA_CONTACT_WORDS + setOf(
    "BiometricPrompt", "BiometricManager", "Biometric", "Authenticators",
    "PromptInfo", "CryptoObject", "AuthenticationCallback", "AuthenticationResult",
    "FingerprintManager", "Fingerprint", "FaceManager", "BiometricStateListener",
    "CredentialManager", "GetCredentialRequest", "GetCredentialResponse", "CreateCredentialRequest",
    "CreateCredentialResponse", "PrepareGetCredentialResponse", "GetPasswordOption", "GetPublicKeyCredentialOption",
    "GetGoogleIdOption", "GetSignInWithGoogleOption", "CreatePasswordRequest", "CreatePublicKeyCredentialRequest",
    "CreatePublicKeyCredentialResponse", "PublicKeyCredential", "PasswordCredential", "CustomCredential",
    "Credential", "CredentialOption", "GetCredentialException", "CreateCredentialException",
    "GetCredentialCancellationException", "GetCredentialInterruptedException", "GetCredentialProviderConfigurationException", "GetCredentialUnsupportedException",
    "GetCredentialUnknownException", "NoCredentialException", "CreateCredentialCancellationException", "CreateCredentialInterruptedException",
    "CreateCredentialProviderConfigurationException", "CreateCredentialUnsupportedException", "CreateCredentialUnknownException", "CreateCredentialCustomException",
    "CreateCustomCredentialRequest", "CreateCustomCredentialResponse", "GetCustomCredentialOption", "CredentialManagerCallback",
    "BeginGetCredentialRequest", "BeginGetCredentialResponse", "BeginCreateCredentialRequest", "BeginCreateCredentialResponse",
    "ClearCredentialStateRequest", "ClearCredentialStateException", "CredentialProviderService", "ProviderGetCredentialRequest",
    "ProviderCreateCredentialRequest", "BeginGetPasswordOption", "BeginGetPublicKeyCredentialOption", "BeginGetCustomCredentialOption",
    "BeginCreatePasswordRequest", "BeginCreatePublicKeyCredentialRequest", "CallingAppInfo", "CredentialEntry",
    "PasswordCredentialEntry", "PublicKeyCredentialEntry", "CustomCredentialEntry", "AuthenticationAction",
    "CreateEntry", "RemoteEntry", "CredentialDescription", "KeyguardManager",
    "KeyguardDismissCallback", "Fido2ApiClient", "PublicKeyCredentialCreationOptions", "PublicKeyCredentialRequestOptions",
    "AuthenticatorAttestationResponse", "AuthenticatorAssertionResponse", "AuthenticatorResponse", "PublicKeyCredentialDescriptor",
    "PublicKeyCredentialRpEntity", "PublicKeyCredentialUserEntity", "PublicKeyCredentialParameters", "PublicKeyCredentialType",
    "AuthenticatorSelectionCriteria", "AuthenticatorTransport", "AttestationConveyancePreference", "UserVerificationRequirement",
    "ResidentKeyRequirement", "SignalAllAcceptedCredentialsRequest", "SignalCurrentUserDetailsRequest", "SignalUnknownCredentialRequest",
    "AccountManager", "AccountAuthenticatorResponse", "AccountManagerCallback", "AccountManagerFuture",
    "AbstractAccountAuthenticator", "AuthenticatorDescription", "Account", "BiometricType",
    "BiometricStatus", "BiometricError", "BiometricException", "BiometricNotAvailableException",
    "BiometricNotEnrolledException", "BiometricLockoutException", "Passkey", "Authenticator"
)

/** Biometric and credential words beside the previous audit set. (v0.1.328 bio audit). */
internal val CSHARP_BIO_WORDS = CSHARP_CONTACT_WORDS + setOf(
    "Fingerprint", "CrossFingerprint", "FingerprintImplementation", "AuthenticationRequestConfiguration",
    "AuthenticationResult", "FingerprintAvailability", "AuthenticationType", "AuthenticationFailureReason",
    "WebAuthenticator", "WebAuthenticatorResult", "WebAuthenticatorOptions", "SecureStorage",
    "ISecureStorage", "Credential", "Credentials", "PasswordCredential",
    "CredentialManager", "CredentialPicker", "CredentialPickerOptions", "CredentialPickerResults",
    "UserConsentVerifier", "UserConsentVerificationResult", "KeyCredentialManager", "KeyCredential",
    "KeyCredentialRetrievalResult", "KeyCredentialCreationResult", "KeyCredentialStatus", "KeyCredentialAttestationResult",
    "KeyCredentialAttestationStatus", "IBiometric", "Biometric", "BiometricService",
    "BiometricAuthenticationService", "BiometricOptions", "BiometricResult", "BiometricType",
    "BiometricError", "BiometricAuthenticationStatus", "BiometricStrength", "BiometricAuthenticationType",
    "BiometricEnrolledType", "AuthenticationStatus", "PromptInfo", "BiometricPrompt",
    "BiometricManager", "Passkey", "Authenticator", "PublicKeyCredential"
)

/** Biometric and credential words beside the previous audit set. (v0.1.328 bio audit). */
internal val GROOVY_BIO_WORDS = GROOVY_CONTACT_WORDS + setOf(
    "BiometricPrompt", "BiometricManager", "Biometric", "Authenticators",
    "PromptInfo", "CryptoObject", "AuthenticationCallback", "AuthenticationResult",
    "FingerprintManager", "Fingerprint", "FaceManager", "BiometricStateListener",
    "CredentialManager", "GetCredentialRequest", "GetCredentialResponse", "CreateCredentialRequest",
    "CreateCredentialResponse", "PrepareGetCredentialResponse", "GetPasswordOption", "GetPublicKeyCredentialOption",
    "GetGoogleIdOption", "GetSignInWithGoogleOption", "CreatePasswordRequest", "CreatePublicKeyCredentialRequest",
    "CreatePublicKeyCredentialResponse", "PublicKeyCredential", "PasswordCredential", "CustomCredential",
    "Credential", "CredentialOption", "GetCredentialException", "CreateCredentialException",
    "GetCredentialCancellationException", "GetCredentialInterruptedException", "GetCredentialProviderConfigurationException", "GetCredentialUnsupportedException",
    "GetCredentialUnknownException", "NoCredentialException", "CreateCredentialCancellationException", "CreateCredentialInterruptedException",
    "CreateCredentialProviderConfigurationException", "CreateCredentialUnsupportedException", "CreateCredentialUnknownException", "CreateCredentialCustomException",
    "CreateCustomCredentialRequest", "CreateCustomCredentialResponse", "GetCustomCredentialOption", "CredentialManagerCallback",
    "BeginGetCredentialRequest", "BeginGetCredentialResponse", "BeginCreateCredentialRequest", "BeginCreateCredentialResponse",
    "ClearCredentialStateRequest", "ClearCredentialStateException", "CredentialProviderService", "ProviderGetCredentialRequest",
    "ProviderCreateCredentialRequest", "BeginGetPasswordOption", "BeginGetPublicKeyCredentialOption", "BeginGetCustomCredentialOption",
    "BeginCreatePasswordRequest", "BeginCreatePublicKeyCredentialRequest", "CallingAppInfo", "CredentialEntry",
    "PasswordCredentialEntry", "PublicKeyCredentialEntry", "CustomCredentialEntry", "AuthenticationAction",
    "CreateEntry", "RemoteEntry", "CredentialDescription", "KeyguardManager",
    "KeyguardDismissCallback", "Fido2ApiClient", "PublicKeyCredentialCreationOptions", "PublicKeyCredentialRequestOptions",
    "AuthenticatorAttestationResponse", "AuthenticatorAssertionResponse", "AuthenticatorResponse", "PublicKeyCredentialDescriptor",
    "PublicKeyCredentialRpEntity", "PublicKeyCredentialUserEntity", "PublicKeyCredentialParameters", "PublicKeyCredentialType",
    "AuthenticatorSelectionCriteria", "AuthenticatorTransport", "AttestationConveyancePreference", "UserVerificationRequirement",
    "ResidentKeyRequirement", "SignalAllAcceptedCredentialsRequest", "SignalCurrentUserDetailsRequest", "SignalUnknownCredentialRequest",
    "AccountManager", "AccountAuthenticatorResponse", "AccountManagerCallback", "AccountManagerFuture",
    "AbstractAccountAuthenticator", "AuthenticatorDescription", "Account", "BiometricType",
    "BiometricStatus", "BiometricError", "BiometricException", "BiometricNotAvailableException",
    "BiometricNotEnrolledException", "BiometricLockoutException", "Passkey", "Authenticator"
)

/** Biometric and credential words beside the previous audit set. (v0.1.328 bio audit). */
internal val OBJECTIVE_C_BIO_WORDS = OBJECTIVE_C_CONTACT_WORDS + setOf(
    "LAContext", "LAPolicy", "LAError", "LABiometryType",
    "LACredentialType", "ASAuthorizationController", "ASAuthorization", "ASAuthorizationAppleIDCredential",
    "ASAuthorizationAppleIDProvider", "ASAuthorizationAppleIDRequest", "ASAuthorizationPasswordCredential", "ASAuthorizationPlatformPublicKeyCredentialProvider",
    "ASAuthorizationPlatformPublicKeyCredentialRegistration", "ASAuthorizationPlatformPublicKeyCredentialAssertion", "ASAuthorizationPublicKeyCredentialDescriptor", "ASAuthorizationPlatformPublicKeyCredentialDescriptor",
    "ASAuthorizationSecurityKeyPublicKeyCredentialProvider", "ASAuthorizationSecurityKeyPublicKeyCredentialRegistration", "ASAuthorizationSecurityKeyPublicKeyCredentialAssertion", "ASCredentialIdentity",
    "ASCredentialIdentityStore", "ASCredentialIdentityStoreState", "ASPasswordCredentialIdentity", "ASPasskeyCredentialIdentity",
    "ASAuthorizationControllerDelegate", "ASAuthorizationError", "ASAuthorizationScope", "ASAuthorizationAppleIDButton",
    "ASAuthorizationProvider", "ASAuthorizationRequest", "ASAuthorizationCredential", "ASAuthorizationPasswordRequest",
    "ASCredential", "Passkey", "Biometric", "SecAccessControl",
    "SecKey", "SecCertificate"
)

/** File share and Intent words beside the previous audit set. (v0.1.329 share audit). */
internal val KOTLIN_SHARE_WORDS = KOTLIN_BIO_WORDS + setOf(
    "ShareCompat", "IntentBuilder", "FileProvider", "IntentFilter",
    "IntentSender", "IntentService", "JobIntentService", "LabeledIntent",
    "ComponentName", "Parcelable", "Uri", "ChooserTarget",
    "ChooserTargetService", "DirectShare", "SharingShortcut", "ShortcutInfo",
    "ShortcutManager", "AuthorityEntry", "MalformedMimeTypeException", "PatternMatcher",
    "SendIntentException", "CanceledException", "RemoteInput", "FileUriExposedException",
    "DocumentsProvider", "DocumentFile", "OpenableColumns", "ActivityOptions",
    "ActivityResult", "ActivityResultLauncher", "ActivityResultCallback", "ActivityResultRegistry",
    "ActivityResultContract", "StartActivityForResult", "GetContent", "OpenDocument",
    "CreateDocument", "OpenMultipleDocuments", "TakePicture", "CaptureVideo",
    "PickContact", "RequestPermission", "RequestMultiplePermissions", "ShareTarget",
    "IntentCompat", "NavDeepLinkBuilder", "DeepLinkBuilder", "TaskStackBuilder",
    "PendingIntentCompat", "ContextCompat", "ContentResolver", "MimeTypeMap",
    "IntentCategory", "IntentAction", "ShareSheet", "Chooser",
    "ShareActionProvider", "MenuItemCompat", "ShareMenuItem", "ShareDialog",
    "ShareContent", "ShareLinkContent", "SharePhotoContent", "ShareVideoContent",
    "ShareMediaContent", "ShareHashtag", "ShareMedia", "SharePhoto",
    "ShareVideo", "ShareOpenGraphContent", "ShareOpenGraphObject", "ShareOpenGraphAction",
    "ShareOpenGraphValueContainer", "AppLinkData", "AppInviteContent", "GameRequestContent",
    "MessageDialog", "SendButton", "ShareButton", "LikeView",
    "LoginButton"
)

/** File share and Intent words beside the previous audit set. (v0.1.329 share audit). */
internal val JAVA_SHARE_WORDS = JAVA_BIO_WORDS + setOf(
    "ShareCompat", "IntentBuilder", "FileProvider", "IntentFilter",
    "IntentSender", "IntentService", "JobIntentService", "LabeledIntent",
    "ComponentName", "Parcelable", "Uri", "ChooserTarget",
    "ChooserTargetService", "DirectShare", "SharingShortcut", "ShortcutInfo",
    "ShortcutManager", "AuthorityEntry", "MalformedMimeTypeException", "PatternMatcher",
    "SendIntentException", "CanceledException", "RemoteInput", "FileUriExposedException",
    "DocumentsProvider", "DocumentFile", "OpenableColumns", "ActivityOptions",
    "ActivityResult", "ActivityResultLauncher", "ActivityResultCallback", "ActivityResultRegistry",
    "ActivityResultContract", "StartActivityForResult", "GetContent", "OpenDocument",
    "CreateDocument", "OpenMultipleDocuments", "TakePicture", "CaptureVideo",
    "PickContact", "RequestPermission", "RequestMultiplePermissions", "ShareTarget",
    "IntentCompat", "DeepLinkBuilder", "TaskStackBuilder", "PendingIntentCompat",
    "ContextCompat", "ContentResolver", "MimeTypeMap", "IntentCategory",
    "IntentAction", "ShareSheet", "Chooser", "ShareActionProvider",
    "MenuItemCompat", "ShareMenuItem", "ShareDialog", "ShareContent",
    "ShareLinkContent", "SharePhotoContent", "ShareVideoContent", "ShareMediaContent",
    "ShareHashtag", "ShareMedia", "SharePhoto", "ShareVideo",
    "ShareOpenGraphContent", "ShareOpenGraphObject", "ShareOpenGraphAction", "ShareOpenGraphValueContainer",
    "AppLinkData", "AppInviteContent", "GameRequestContent", "MessageDialog",
    "SendButton", "ShareButton", "LikeView", "LoginButton"
)

/** File share and Intent words beside the previous audit set. (v0.1.329 share audit). */
internal val JAVASCRIPT_SHARE_WORDS = JAVASCRIPT_BIO_WORDS + setOf(
    "ShareData", "Share", "ShareOptions", "ShareContent",
    "ShareAction", "ShareTarget", "WebShare", "ShareEvent",
    "ShareSheet", "ShareDialog", "ShareButton", "ShareLink",
    "ShareFile", "ShareResult", "ShareParams", "ShareInfo",
    "ShareConfig", "ShareMetadata", "NavigatorShare", "CanShare",
    "FileShare", "ShareService", "ShareModule", "SharePlugin",
    "SocialSharing", "ShareExtension", "ShareIntent", "Intent",
    "PendingIntent", "FileProvider", "ClipData", "Blob",
    "File"
)

/** File share and Intent words beside the previous audit set. (v0.1.329 share audit). */
internal val SWIFT_SHARE_WORDS = SWIFT_BIO_WORDS + setOf(
    "UIActivityViewController", "UIActivity", "UIActivityItemProvider", "UIActivityItemSource",
    "ShareLink", "Transferable", "SharePreview", "UIActivityType",
    "UIPopoverPresentationController", "LPLinkMetadata", "LPLinkView", "UIActivityItemsConfiguration",
    "UIActivityItemsConfigurationReading", "ShareSheet", "UIDocumentInteractionController", "UIDocumentInteractionControllerDelegate",
    "Share", "ActivityView", "ShareItem", "ShareContent",
    "ShareResult", "ShareExtension", "NSExtensionContext", "NSExtensionItem",
    "SLComposeViewController", "SLComposeSheetConfigurationItem", "SLRequest", "Social",
    "Sharing", "ShareService", "ShareConfiguration", "ShareMetadata",
    "LinkMetadata", "ItemProvider", "ActivityItem", "ActivityType",
    "ShareAction", "ShareOptions", "ShareParams"
)

/** File share and Intent words beside the previous audit set. (v0.1.329 share audit). */
internal val DART_SHARE_WORDS = DART_BIO_WORDS + setOf(
    "Share", "SharePlus", "ShareResult", "ShareResultStatus",
    "ShareParams", "SharedMediaFile", "SharingIntent", "SharePositionOrigin",
    "ShareFile", "ShareText", "ShareContent", "ShareOptions",
    "ShareAction", "ShareInfo", "ShareConfig", "ShareService",
    "SharePlugin", "ShareExtension", "SocialShare", "FlutterShare",
    "ShareDialog", "ShareSheet", "ShareButton", "ShareLink",
    "ShareTarget", "Intent", "PendingIntent", "FileProvider",
    "ClipData", "IntentFilter", "ReceiveSharingIntent", "SharedMediaType",
    "ShareResultType", "ShareStatus", "ShareException", "ShareError"
)

/** File share and Intent words beside the previous audit set. (v0.1.329 share audit). */
internal val SCALA_SHARE_WORDS = SCALA_BIO_WORDS + setOf(
    "Intent", "ShareCompat", "IntentBuilder", "FileProvider",
    "IntentFilter", "IntentSender", "IntentService", "JobIntentService",
    "LabeledIntent", "ComponentName", "Parcelable", "Bundle",
    "Uri", "ChooserTarget", "ChooserTargetService", "DirectShare",
    "SharingShortcut", "ShortcutInfo", "ShortcutManager", "AuthorityEntry",
    "MalformedMimeTypeException", "PatternMatcher", "SendIntentException", "CanceledException",
    "RemoteInput", "FileUriExposedException", "DocumentsProvider", "DocumentFile",
    "OpenableColumns", "ActivityOptions", "ActivityResult", "ActivityResultLauncher",
    "ActivityResultCallback", "ActivityResultRegistry", "ActivityResultContract", "StartActivityForResult",
    "GetContent", "OpenDocument", "CreateDocument", "OpenMultipleDocuments",
    "TakePicture", "CaptureVideo", "PickContact", "RequestPermission",
    "RequestMultiplePermissions", "ShareTarget", "IntentCompat", "DeepLinkBuilder",
    "TaskStackBuilder", "PendingIntentCompat", "ContextCompat", "ContentResolver",
    "MimeTypeMap", "IntentCategory", "IntentAction", "ShareSheet",
    "Chooser", "ShareActionProvider", "MenuItemCompat", "ShareMenuItem",
    "ShareDialog", "ShareContent", "ShareLinkContent", "SharePhotoContent",
    "ShareVideoContent", "ShareMediaContent", "ShareHashtag", "ShareMedia",
    "SharePhoto", "ShareVideo", "ShareOpenGraphContent", "ShareOpenGraphObject",
    "ShareOpenGraphAction", "ShareOpenGraphValueContainer", "AppLinkData", "AppInviteContent",
    "GameRequestContent", "MessageDialog", "SendButton", "ShareButton",
    "LikeView", "LoginButton"
)

/** File share and Intent words beside the previous audit set. (v0.1.329 share audit). */
internal val CSHARP_SHARE_WORDS = CSHARP_BIO_WORDS + setOf(
    "Share", "ShareFile", "ShareTextRequest", "ShareFileRequest",
    "ShareMultipleFilesRequest", "IShare", "DataTransferManager", "DataRequest",
    "DataPackage", "DataPackageView", "StandardDataFormats", "DataTransferOperation",
    "DataRequestedEventArgs", "ShareUIOptions", "ShareCompletedEventArgs", "ShareTargetSelectedEventArgs",
    "ShareProvidersRequestedEventArgs", "ShareTarget", "ShareContent", "ShareOptions",
    "ShareAction", "ShareResult", "ShareInfo", "ShareService",
    "SharePlugin", "ShareExtension", "ShareDialog", "ShareSheet",
    "ShareButton", "ShareLink", "Intent", "PendingIntent",
    "FileProvider", "ClipData", "IntentFilter", "DataPackagePropertySet",
    "DataPackagePropertySetView", "RandomAccessStreamReference", "DataRequestedDeferral", "ShareProvider",
    "ShareProvidersRequestedDeferral", "DataTransferManagerInterop", "ShareContract", "Sharing",
    "ShareException"
)

/** File share and Intent words beside the previous audit set. (v0.1.329 share audit). */
internal val GROOVY_SHARE_WORDS = GROOVY_BIO_WORDS + setOf(
    "Intent", "ShareCompat", "IntentBuilder", "FileProvider",
    "IntentFilter", "IntentSender", "IntentService", "JobIntentService",
    "LabeledIntent", "ComponentName", "Parcelable", "Bundle",
    "Uri", "ChooserTarget", "ChooserTargetService", "DirectShare",
    "SharingShortcut", "ShortcutInfo", "ShortcutManager", "AuthorityEntry",
    "MalformedMimeTypeException", "PatternMatcher", "SendIntentException", "CanceledException",
    "RemoteInput", "FileUriExposedException", "DocumentsProvider", "DocumentFile",
    "OpenableColumns", "ActivityOptions", "ActivityResult", "ActivityResultLauncher",
    "ActivityResultCallback", "ActivityResultRegistry", "ActivityResultContract", "StartActivityForResult",
    "GetContent", "OpenDocument", "CreateDocument", "OpenMultipleDocuments",
    "TakePicture", "CaptureVideo", "PickContact", "RequestPermission",
    "RequestMultiplePermissions", "ShareTarget", "IntentCompat", "DeepLinkBuilder",
    "TaskStackBuilder", "PendingIntentCompat", "ContextCompat", "ContentResolver",
    "MimeTypeMap", "IntentCategory", "IntentAction", "ShareSheet",
    "Chooser", "ShareActionProvider", "MenuItemCompat", "ShareMenuItem",
    "ShareDialog", "ShareContent", "ShareLinkContent", "SharePhotoContent",
    "ShareVideoContent", "ShareMediaContent", "ShareHashtag", "ShareMedia",
    "SharePhoto", "ShareVideo", "ShareOpenGraphContent", "ShareOpenGraphObject",
    "ShareOpenGraphAction", "ShareOpenGraphValueContainer", "AppLinkData", "AppInviteContent",
    "GameRequestContent", "MessageDialog", "SendButton", "ShareButton",
    "LikeView", "LoginButton"
)

/** File share and Intent words beside the previous audit set. (v0.1.329 share audit). */
internal val OBJECTIVE_C_SHARE_WORDS = OBJECTIVE_C_BIO_WORDS + setOf(
    "UIActivityViewController", "UIActivity", "UIActivityItemProvider", "UIActivityItemSource",
    "UIDocumentInteractionController", "UIDocumentInteractionControllerDelegate", "LPLinkMetadata", "LPLinkView",
    "UIPopoverPresentationController", "Share", "ShareSheet", "ShareItem",
    "ShareContent", "ShareExtension", "NSExtensionContext", "NSExtensionItem",
    "SLComposeViewController", "SLComposeSheetConfigurationItem", "SLRequest", "UIActivityType",
    "ShareResult", "ShareAction", "ShareOptions", "ActivityView",
    "ItemProvider", "LinkMetadata"
)

/** Background task and Worker words beside the previous audit set. (v0.1.330 work audit). */
internal val KOTLIN_WORK_WORDS = KOTLIN_SHARE_WORDS + setOf(
    "RxWorker", "WorkerFactory", "WorkerParameters", "WorkQuery",
    "ExistingWorkPolicy", "ExistingPeriodicWorkPolicy", "NetworkType", "OutOfQuotaPolicy",
    "OneTimeWorkRequestBuilder", "PeriodicWorkRequestBuilder", "WorkContinuation", "Operation",
    "ForegroundInfo", "SystemForegroundService", "WorkManagerTestInitHelper", "TestDriver",
    "TestListenableWorkerBuilder", "DelegatingWorkerFactory", "InputMerger", "ArrayCreatingInputMerger",
    "OverwritingInputMerger", "ConfigurationProvider", "WorkManagerImpl", "AlarmClockInfo",
    "JobInfo", "JobService", "JobParameters", "JobWorkItem",
    "PersistableBundle", "TriggerContentUri", "ScheduledExecutorService", "ScheduledThreadPoolExecutor",
    "ScheduledFuture", "Timer", "TimerTask", "JobDetail",
    "Trigger", "CronTrigger", "SimpleTrigger", "JobBuilder",
    "TriggerBuilder", "CronScheduleBuilder", "ScheduleBuilder", "JobKey",
    "TriggerKey", "SchedulerFactory", "StdSchedulerFactory", "JobExecutionContext",
    "JobDataMap", "DisallowConcurrentExecution", "PersistJobDataAfterExecution", "TaskScheduler",
    "ThreadPoolTaskScheduler", "TaskExecutor", "ThreadPoolTaskExecutor", "ScheduledTask",
    "CronTask", "PeriodicTrigger", "AsyncTaskExecutor", "SyncTaskExecutor",
    "SimpleAsyncTaskExecutor", "BackgroundTask", "BackgroundService", "BackgroundWorker",
    "ForegroundService", "Data", "Configuration"
)

/** Background task and Worker words beside the previous audit set. (v0.1.330 work audit). */
internal val JAVA_WORK_WORDS = JAVA_SHARE_WORDS + setOf(
    "RxWorker", "WorkerFactory", "WorkerParameters", "WorkQuery",
    "ExistingWorkPolicy", "ExistingPeriodicWorkPolicy", "NetworkType", "OutOfQuotaPolicy",
    "OneTimeWorkRequestBuilder", "PeriodicWorkRequestBuilder", "WorkContinuation", "Operation",
    "ForegroundInfo", "SystemForegroundService", "WorkManagerTestInitHelper", "TestDriver",
    "TestListenableWorkerBuilder", "DelegatingWorkerFactory", "InputMerger", "ArrayCreatingInputMerger",
    "OverwritingInputMerger", "ConfigurationProvider", "WorkManagerImpl", "AlarmClockInfo",
    "JobInfo", "JobService", "JobParameters", "JobWorkItem",
    "PersistableBundle", "TriggerContentUri", "ScheduledExecutorService", "ScheduledThreadPoolExecutor",
    "ScheduledFuture", "Timer", "TimerTask", "Job",
    "JobDetail", "Trigger", "CronTrigger", "SimpleTrigger",
    "JobBuilder", "TriggerBuilder", "CronScheduleBuilder", "ScheduleBuilder",
    "JobKey", "TriggerKey", "SchedulerFactory", "StdSchedulerFactory",
    "JobExecutionContext", "JobDataMap", "DisallowConcurrentExecution", "PersistJobDataAfterExecution",
    "TaskScheduler", "ThreadPoolTaskScheduler", "TaskExecutor", "ThreadPoolTaskExecutor",
    "ScheduledTask", "CronTask", "PeriodicTrigger", "AsyncTaskExecutor",
    "SyncTaskExecutor", "SimpleAsyncTaskExecutor", "BackgroundTask", "BackgroundService",
    "BackgroundWorker", "ForegroundService", "Data", "State"
)

/** Background task and Worker words beside the previous audit set. (v0.1.330 work audit). */
internal val JAVASCRIPT_WORK_WORDS = JAVASCRIPT_SHARE_WORDS + setOf(
    "SharedWorker", "Worker", "DedicatedWorkerGlobalScope", "SharedWorkerGlobalScope",
    "ServiceWorkerGlobalScope", "Worklet", "PaintWorklet", "AnimationWorklet",
    "LayoutWorklet", "WorkerGlobalScope", "WorkerNavigator", "WorkerLocation",
    "WorkerOptions", "BackgroundFetchManager", "BackgroundFetchRegistration", "BackgroundFetchRecord",
    "BackgroundFetchFailEvent", "BackgroundFetchUpdateUIEvent", "CacheStorage", "Cache",
    "PeriodicSyncManager", "SyncManager", "Workbox", "ServiceWorkerState",
    "NavigationPreloadManager", "Client", "Clients", "WindowClient",
    "MessageEvent", "WorkerType", "BackgroundTask", "BackgroundSync",
    "PeriodicBackgroundSync", "WebWorker", "ServiceWorkerInfo", "WorkerInfo",
    "BackgroundFetchOptions", "BackgroundFetchUIEvent", "ExtendableMessageEvent", "InstallEvent",
    "ActivateEvent"
)

/** Background task and Worker words beside the previous audit set. (v0.1.330 work audit). */
internal val SWIFT_WORK_WORDS = SWIFT_SHARE_WORDS + setOf(
    "BGTaskScheduler", "BGTask", "BGAppRefreshTask", "BGProcessingTask",
    "BGTaskRequest", "BGAppRefreshTaskRequest", "BGProcessingTaskRequest", "BGContinuedProcessingTask",
    "BGContinuedProcessingTaskRequest", "UIApplicationBackgroundTaskIdentifier", "UIBackgroundTaskIdentifier", "WKRefreshBackgroundTask",
    "WKApplicationRefreshBackgroundTask", "WKSnapshotRefreshBackgroundTask", "WKURLSessionRefreshBackgroundTask", "WKWatchConnectivityRefreshBackgroundTask",
    "WKBackgroundRefreshTask", "Operation", "BlockOperation", "DispatchWorkItem",
    "Timer", "BackgroundRefreshStatus", "UIBackgroundRefreshStatus", "ProcessingTask",
    "AppRefreshTask", "BackgroundTask", "BackgroundWorker", "TaskScheduler",
    "BGTaskLaunchHandler", "BGHealthResearchTask", "BGHealthResearchTaskRequest", "BackgroundSessionConfiguration",
    "WatchConnectivityRefreshBackgroundTask", "ApplicationRefreshBackgroundTask", "SnapshotRefreshBackgroundTask", "URLSessionRefreshBackgroundTask",
    "BackgroundRefreshTask", "BackgroundProcessingTask", "BGTaskSchedulerPermittedIdentifiers"
)

/** Background task and Worker words beside the previous audit set. (v0.1.330 work audit). */
internal val DART_WORK_WORDS = DART_SHARE_WORDS + setOf(
    "Workmanager", "BackgroundTask", "FlutterBackgroundService", "BackgroundService",
    "AndroidService", "BackgroundFetch", "HeadlessTask", "BackgroundFetchConfig",
    "BackgroundFetchStatus", "AndroidAlarmManager", "AlarmManager", "PeriodicTask",
    "OneOffTask", "ExistingWorkPolicy", "NetworkType", "Constraints",
    "BackoffPolicy", "OutOfQuotaPolicy", "WorkManager", "FlutterWorkmanager",
    "BackgroundTaskHandler", "TaskHandler", "ForegroundTask", "FlutterForegroundTask",
    "ForegroundTaskOptions", "ForegroundTaskEventAction", "ServiceRequestAction", "NotificationOptions",
    "IOSNotificationOptions", "AndroidNotificationOptions", "BackgroundIsolateBinaryMessenger", "IsolateNameServer",
    "CallbackDispatcher", "Worker", "CoroutineWorker", "WorkRequest",
    "OneTimeWorkRequest", "PeriodicWorkRequest", "JobScheduler", "BackgroundWorker",
    "ScheduledTask", "BackgroundFetchTask", "HeadlessEvent", "AndroidBackgroundService",
    "IosBackgroundService", "BackgroundServiceInstance", "ServiceInstance"
)

/** Background task and Worker words beside the previous audit set. (v0.1.330 work audit). */
internal val SCALA_WORK_WORDS = SCALA_SHARE_WORDS + setOf(
    "RxWorker", "WorkerFactory", "WorkerParameters", "WorkQuery",
    "ExistingWorkPolicy", "ExistingPeriodicWorkPolicy", "NetworkType", "OutOfQuotaPolicy",
    "OneTimeWorkRequestBuilder", "PeriodicWorkRequestBuilder", "WorkContinuation", "Operation",
    "ForegroundInfo", "SystemForegroundService", "WorkManagerTestInitHelper", "TestDriver",
    "TestListenableWorkerBuilder", "DelegatingWorkerFactory", "InputMerger", "ArrayCreatingInputMerger",
    "OverwritingInputMerger", "ConfigurationProvider", "WorkManagerImpl", "AlarmClockInfo",
    "JobInfo", "JobService", "JobParameters", "JobWorkItem",
    "PersistableBundle", "TriggerContentUri", "ScheduledExecutorService", "ScheduledThreadPoolExecutor",
    "ScheduledFuture", "Timer", "TimerTask", "Job",
    "JobDetail", "Trigger", "CronTrigger", "SimpleTrigger",
    "JobBuilder", "TriggerBuilder", "CronScheduleBuilder", "ScheduleBuilder",
    "JobKey", "TriggerKey", "SchedulerFactory", "StdSchedulerFactory",
    "JobExecutionContext", "JobDataMap", "DisallowConcurrentExecution", "PersistJobDataAfterExecution",
    "TaskScheduler", "ThreadPoolTaskScheduler", "TaskExecutor", "ThreadPoolTaskExecutor",
    "ScheduledTask", "CronTask", "PeriodicTrigger", "AsyncTaskExecutor",
    "SyncTaskExecutor", "SimpleAsyncTaskExecutor", "BackgroundTask", "BackgroundService",
    "BackgroundWorker", "ForegroundService", "Data", "State"
)

/** Background task and Worker words beside the previous audit set. (v0.1.330 work audit). */
internal val CSHARP_WORK_WORDS = CSHARP_SHARE_WORDS + setOf(
    "BackgroundService", "BackgroundWorker", "IHostedService", "HostedService",
    "WorkerService", "IWorker", "IJob", "JobDetail",
    "ITrigger", "TriggerBuilder", "JobBuilder", "CronTrigger",
    "SimpleTrigger", "Hangfire", "BackgroundJob", "BackgroundJobClient",
    "RecurringJob", "IBackgroundJobClient", "IRecurringJobManager", "BackgroundProcessingServer",
    "JobActivator", "IJobActivator", "ApplicationTrigger", "TimeTrigger",
    "SystemTrigger", "MaintenanceTrigger", "BackgroundTaskBuilder", "IBackgroundTask",
    "BackgroundTaskRegistration", "BackgroundTaskDeferral", "BackgroundAccessStatus", "BackgroundExecutionManager",
    "DeviceUseTrigger", "LocationTrigger", "PushNotificationTrigger", "ToastNotificationActionTrigger",
    "SocketActivityTrigger", "ControlChannelTrigger", "BluetoothLEAdvertisementWatcherTrigger", "GattCharacteristicNotificationTrigger",
    "RfcommConnectionTrigger", "SensorDataThresholdTrigger", "SmartCardTrigger", "StorageLibraryContentChangedTrigger",
    "UserNotificationChangedTrigger", "ActivitySensorTrigger", "AppointmentStoreNotificationTrigger", "ContactStoreNotificationTrigger",
    "EmailStoreNotificationTrigger", "PhoneCallHistoryStoreNotificationTrigger", "UserDataAccountProviderTrigger", "BackgroundTaskCancellationReason",
    "BackgroundTaskCompletedEventArgs", "BackgroundTaskProgressEventArgs", "BackgroundTaskCanceledEventArgs", "IHostedLifecycleService",
    "BackgroundServiceExceptionBehavior", "HostOptions", "Timer", "Worker",
    "Job", "Trigger", "Quartz", "BackgroundTask",
    "ScheduledTask", "CronJob", "RecurringJobManager", "BackgroundJobServer",
    "JobStorage"
)

/** Background task and Worker words beside the previous audit set. (v0.1.330 work audit). */
internal val GROOVY_WORK_WORDS = GROOVY_SHARE_WORDS + setOf(
    "RxWorker", "WorkerFactory", "WorkerParameters", "WorkQuery",
    "ExistingWorkPolicy", "ExistingPeriodicWorkPolicy", "NetworkType", "OutOfQuotaPolicy",
    "OneTimeWorkRequestBuilder", "PeriodicWorkRequestBuilder", "WorkContinuation", "Operation",
    "ForegroundInfo", "SystemForegroundService", "WorkManagerTestInitHelper", "TestDriver",
    "TestListenableWorkerBuilder", "DelegatingWorkerFactory", "InputMerger", "ArrayCreatingInputMerger",
    "OverwritingInputMerger", "ConfigurationProvider", "WorkManagerImpl", "AlarmClockInfo",
    "JobInfo", "JobService", "JobParameters", "JobWorkItem",
    "PersistableBundle", "TriggerContentUri", "ScheduledExecutorService", "ScheduledThreadPoolExecutor",
    "ScheduledFuture", "Timer", "TimerTask", "Job",
    "JobDetail", "Trigger", "CronTrigger", "SimpleTrigger",
    "JobBuilder", "TriggerBuilder", "CronScheduleBuilder", "ScheduleBuilder",
    "JobKey", "TriggerKey", "SchedulerFactory", "StdSchedulerFactory",
    "JobExecutionContext", "JobDataMap", "DisallowConcurrentExecution", "PersistJobDataAfterExecution",
    "TaskScheduler", "ThreadPoolTaskScheduler", "TaskExecutor", "ThreadPoolTaskExecutor",
    "ScheduledTask", "CronTask", "PeriodicTrigger", "AsyncTaskExecutor",
    "SyncTaskExecutor", "SimpleAsyncTaskExecutor", "BackgroundTask", "BackgroundService",
    "BackgroundWorker", "ForegroundService", "Data", "State"
)

/** Background task and Worker words beside the previous audit set. (v0.1.330 work audit). */
internal val OBJECTIVE_C_WORK_WORDS = OBJECTIVE_C_SHARE_WORDS + setOf(
    "BGTaskScheduler", "BGTask", "BGAppRefreshTask", "BGProcessingTask",
    "BGTaskRequest", "BGAppRefreshTaskRequest", "BGProcessingTaskRequest", "UIApplicationBackgroundTaskIdentifier",
    "UIBackgroundTaskIdentifier", "WKRefreshBackgroundTask", "WKApplicationRefreshBackgroundTask", "WKSnapshotRefreshBackgroundTask",
    "WKURLSessionRefreshBackgroundTask", "WKWatchConnectivityRefreshBackgroundTask", "WKBackgroundRefreshTask", "NSOperation",
    "NSBlockOperation", "NSTimer", "BackgroundTask", "ProcessingTask",
    "AppRefreshTask", "BackgroundRefreshStatus", "UIBackgroundRefreshStatus", "URLSessionConfiguration",
    "BackgroundWorker", "TaskScheduler", "BGContinuedProcessingTask", "BGContinuedProcessingTaskRequest"
)
