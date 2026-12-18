package com.tuxunmanager.android

/** Input-device and pointer-capture words beside the previous audit set. (v0.1.372 input audit). */
internal val KOTLIN_INPUT_WORDS = KOTLIN_WALLPAPER_WORDS + setOf(
    "InputChannel", "InputQueue", "PointerIcon", "OnPointerCaptureChangeListener",
    "getInputDeviceIds", "verifyInputEvent", "requestPointerCapture", "releasePointerCapture",
    "hasPointerCapture", "onPointerCaptureChange", "setPointerIcon", "getPointerIcon",
    "getSystemIcon", "getXPrecision", "getYPrecision", "setEdgeFlags",
    "offsetLocation", "addBatch", "AXIS_TOOL_MAJOR", "AXIS_TOOL_MINOR",
    "AXIS_RX", "AXIS_RY", "SOURCE_UNKNOWN", "SOURCE_CLASS_BUTTON",
    "SOURCE_CLASS_POINTER", "SOURCE_CLASS_TRACKBALL", "SOURCE_CLASS_POSITION", "SOURCE_CLASS_JOYSTICK",
    "SOURCE_ROTARY_ENCODER", "isVirtual", "isExternal", "getKeyboardType",
    "KEYCODE_BACK", "KEYCODE_HOME", "KEYCODE_MENU", "KEYCODE_VOLUME_UP",
    "KEYCODE_VOLUME_DOWN", "KEYCODE_POWER", "KEYCODE_CAMERA", "KEYCODE_SEARCH",
    "KEYCODE_CALL", "KEYCODE_ENDCALL", "KEYCODE_CTRL_LEFT", "KEYCODE_META_LEFT",
    "KEYCODE_CAPS_LOCK", "KEYCODE_F1", "KEYCODE_BRIGHTNESS_UP", "KEYCODE_BRIGHTNESS_DOWN",
    "KEYCODE_MUTE", "KEYCODE_HEADSETHOOK", "KEYCODE_NOTIFICATION", "KEYCODE_ASSIST",
    "META_SHIFT_ON", "META_ALT_ON", "META_CTRL_ON", "META_META_ON",
    "META_CAPS_LOCK_ON", "META_NUM_LOCK_ON", "META_SCROLL_LOCK_ON", "getKeyCode",
    "getRepeatCount", "getUnicodeChar", "getDisplayLabel", "isPrintingKey",
    "isSystem", "keyCodeFromString", "keyCodeToString", "getDeadChar",
    "getNumber", "getCharacters", "getScanCode", "isLongPress",
    "isCanceled", "startTracking", "isTracking", "dispatchKeyShortcutEvent",
    "onKeyLongPress", "onKeyMultiple", "onKeyShortcut", "getAssociatedDisplayId",
    "TYPE_ARROW", "TYPE_HAND", "TYPE_TEXT", "TYPE_WAIT",
    "TYPE_CROSSHAIR", "TYPE_HELP", "TYPE_NO_DROP", "TYPE_NOT_ALLOWED",
    "TYPE_ALL_SCROLL", "TYPE_HORIZONTAL_DOUBLE_ARROW", "TYPE_VERTICAL_DOUBLE_ARROW", "TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW",
    "TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW", "TYPE_ZOOM_IN", "TYPE_ZOOM_OUT", "TYPE_GRAB",
    "TYPE_GRABBING", "KEYCODE_0", "KEYCODE_A", "KEYCODE_Z",
    "KEYCODE_F12", "KEYCODE_PAGE_UP", "KEYCODE_PAGE_DOWN", "KEYCODE_MOVE_HOME",
    "KEYCODE_MOVE_END", "KEYCODE_FORWARD_DEL", "KEYCODE_INSERT", "KEYCODE_NUMPAD_0",
    "KEYCODE_NUMPAD_ENTER", "KEYCODE_VOLUME_MUTE", "KEYCODE_CHANNEL_UP", "KEYCODE_CHANNEL_DOWN",
    "KEYCODE_TV_POWER", "FLAG_CANCELED", "FLAG_SOFT_KEYBOARD", "FLAG_KEEP_TOUCH_MODE",
    "FLAG_FROM_SYSTEM", "FLAG_EDITOR_ACTION", "FLAG_FALLBACK", "META_FUNCTION_ON",
    "META_SYM_ON", "getFlat", "getFuzz", "getResolution",
    "onHoverEvent", "dispatchHoverEvent", "INPUT_SERVICE"
)

/** Input-device and pointer-capture words beside the previous audit set. (v0.1.372 input audit). */
internal val JAVA_INPUT_WORDS = JAVA_WALLPAPER_WORDS + setOf(
    "InputChannel", "InputQueue", "PointerIcon", "OnPointerCaptureChangeListener",
    "getInputDeviceIds", "verifyInputEvent", "requestPointerCapture", "releasePointerCapture",
    "hasPointerCapture", "onPointerCaptureChange", "setPointerIcon", "getPointerIcon",
    "getSystemIcon", "getXPrecision", "getYPrecision", "setEdgeFlags",
    "offsetLocation", "addBatch", "AXIS_TOOL_MAJOR", "AXIS_TOOL_MINOR",
    "AXIS_RX", "AXIS_RY", "SOURCE_UNKNOWN", "SOURCE_CLASS_BUTTON",
    "SOURCE_CLASS_POINTER", "SOURCE_CLASS_TRACKBALL", "SOURCE_CLASS_POSITION", "SOURCE_CLASS_JOYSTICK",
    "SOURCE_ROTARY_ENCODER", "isVirtual", "isExternal", "getKeyboardType",
    "KEYCODE_BACK", "KEYCODE_HOME", "KEYCODE_MENU", "KEYCODE_VOLUME_UP",
    "KEYCODE_VOLUME_DOWN", "KEYCODE_POWER", "KEYCODE_CAMERA", "KEYCODE_SEARCH",
    "KEYCODE_CALL", "KEYCODE_ENDCALL", "KEYCODE_CTRL_LEFT", "KEYCODE_META_LEFT",
    "KEYCODE_CAPS_LOCK", "KEYCODE_F1", "KEYCODE_BRIGHTNESS_UP", "KEYCODE_BRIGHTNESS_DOWN",
    "KEYCODE_MUTE", "KEYCODE_HEADSETHOOK", "KEYCODE_NOTIFICATION", "KEYCODE_ASSIST",
    "META_SHIFT_ON", "META_ALT_ON", "META_CTRL_ON", "META_META_ON",
    "META_CAPS_LOCK_ON", "META_NUM_LOCK_ON", "META_SCROLL_LOCK_ON", "getKeyCode",
    "getRepeatCount", "getUnicodeChar", "getDisplayLabel", "isPrintingKey",
    "isSystem", "keyCodeFromString", "keyCodeToString", "getDeadChar",
    "getNumber", "getCharacters", "getScanCode", "isLongPress",
    "isCanceled", "startTracking", "isTracking", "dispatchKeyShortcutEvent",
    "onKeyLongPress", "onKeyMultiple", "onKeyShortcut", "getAssociatedDisplayId",
    "TYPE_ARROW", "TYPE_HAND", "TYPE_TEXT", "TYPE_WAIT",
    "TYPE_CROSSHAIR", "TYPE_HELP", "TYPE_NO_DROP", "TYPE_NOT_ALLOWED",
    "TYPE_ALL_SCROLL", "TYPE_HORIZONTAL_DOUBLE_ARROW", "TYPE_VERTICAL_DOUBLE_ARROW", "TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW",
    "TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW", "TYPE_ZOOM_IN", "TYPE_ZOOM_OUT", "TYPE_GRAB",
    "TYPE_GRABBING", "KEYCODE_0", "KEYCODE_A", "KEYCODE_Z",
    "KEYCODE_F12", "KEYCODE_PAGE_UP", "KEYCODE_PAGE_DOWN", "KEYCODE_MOVE_HOME",
    "KEYCODE_MOVE_END", "KEYCODE_FORWARD_DEL", "KEYCODE_INSERT", "KEYCODE_NUMPAD_0",
    "KEYCODE_NUMPAD_ENTER", "KEYCODE_VOLUME_MUTE", "KEYCODE_CHANNEL_UP", "KEYCODE_CHANNEL_DOWN",
    "KEYCODE_TV_POWER", "FLAG_CANCELED", "FLAG_SOFT_KEYBOARD", "FLAG_KEEP_TOUCH_MODE",
    "FLAG_FROM_SYSTEM", "FLAG_EDITOR_ACTION", "FLAG_FALLBACK", "META_FUNCTION_ON",
    "META_SYM_ON", "getFlat", "getFuzz", "getResolution",
    "onHoverEvent", "dispatchHoverEvent", "INPUT_SERVICE"
)

/** Input-device and pointer-capture words beside the previous audit set. (v0.1.372 input audit). */
internal val JAVASCRIPT_INPUT_WORDS = JAVASCRIPT_WALLET_WORDS + setOf(
    "onmousedown", "onmouseup", "onmousemove"
)

/** Input-device and pointer-capture words beside the previous audit set. (v0.1.372 input audit). */
internal val SWIFT_INPUT_WORDS = SWIFT_AUTOFILL_WORDS + setOf(
    "UIPointerRegion", "UIPointerStyle", "UIPointerEffect", "UIPointerHighlightEffect",
    "UIPointerHoverEffect", "UIPointerLiftEffect", "UIPointerShape", "UIPointerRegionRequest",
    "GCMouse", "GCMouseInput", "GCKeyboard", "GCKeyboardInput",
    "pointerInteraction", "mouseMovedHandler", "leftButton", "rightButton",
    "middleButton", "auxiliaryButtons", "NSTrackingArea", "NSCursor",
    "mouseEntered", "mouseExited", "mouseMoved", "mouseDown",
    "mouseUp", "mouseDragged", "rightMouseDown", "scrollWheel",
    "styleForRegion"
)

/** Input-device and pointer-capture words beside the previous audit set. (v0.1.372 input audit). */
internal val SCALA_INPUT_WORDS = SCALA_WALLPAPER_WORDS + setOf(
    "InputChannel", "InputQueue", "PointerIcon", "OnPointerCaptureChangeListener",
    "getInputDeviceIds", "verifyInputEvent", "requestPointerCapture", "releasePointerCapture",
    "hasPointerCapture", "onPointerCaptureChange", "setPointerIcon", "getPointerIcon",
    "getSystemIcon", "getXPrecision", "getYPrecision", "setEdgeFlags",
    "offsetLocation", "addBatch", "AXIS_TOOL_MAJOR", "AXIS_TOOL_MINOR",
    "AXIS_RX", "AXIS_RY", "SOURCE_UNKNOWN", "SOURCE_CLASS_BUTTON",
    "SOURCE_CLASS_POINTER", "SOURCE_CLASS_TRACKBALL", "SOURCE_CLASS_POSITION", "SOURCE_CLASS_JOYSTICK",
    "SOURCE_ROTARY_ENCODER", "isVirtual", "isExternal", "getKeyboardType",
    "KEYCODE_BACK", "KEYCODE_HOME", "KEYCODE_MENU", "KEYCODE_VOLUME_UP",
    "KEYCODE_VOLUME_DOWN", "KEYCODE_POWER", "KEYCODE_CAMERA", "KEYCODE_SEARCH",
    "KEYCODE_CALL", "KEYCODE_ENDCALL", "KEYCODE_CTRL_LEFT", "KEYCODE_META_LEFT",
    "KEYCODE_CAPS_LOCK", "KEYCODE_F1", "KEYCODE_BRIGHTNESS_UP", "KEYCODE_BRIGHTNESS_DOWN",
    "KEYCODE_MUTE", "KEYCODE_HEADSETHOOK", "KEYCODE_NOTIFICATION", "KEYCODE_ASSIST",
    "META_SHIFT_ON", "META_ALT_ON", "META_CTRL_ON", "META_META_ON",
    "META_CAPS_LOCK_ON", "META_NUM_LOCK_ON", "META_SCROLL_LOCK_ON", "getKeyCode",
    "getRepeatCount", "getUnicodeChar", "getDisplayLabel", "isPrintingKey",
    "isSystem", "keyCodeFromString", "keyCodeToString", "getDeadChar",
    "getNumber", "getCharacters", "getScanCode", "isLongPress",
    "isCanceled", "startTracking", "isTracking", "dispatchKeyShortcutEvent",
    "onKeyLongPress", "onKeyMultiple", "onKeyShortcut", "getAssociatedDisplayId",
    "TYPE_ARROW", "TYPE_HAND", "TYPE_TEXT", "TYPE_WAIT",
    "TYPE_CROSSHAIR", "TYPE_HELP", "TYPE_NO_DROP", "TYPE_NOT_ALLOWED",
    "TYPE_ALL_SCROLL", "TYPE_HORIZONTAL_DOUBLE_ARROW", "TYPE_VERTICAL_DOUBLE_ARROW", "TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW",
    "TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW", "TYPE_ZOOM_IN", "TYPE_ZOOM_OUT", "TYPE_GRAB",
    "TYPE_GRABBING", "KEYCODE_0", "KEYCODE_A", "KEYCODE_Z",
    "KEYCODE_F12", "KEYCODE_PAGE_UP", "KEYCODE_PAGE_DOWN", "KEYCODE_MOVE_HOME",
    "KEYCODE_MOVE_END", "KEYCODE_FORWARD_DEL", "KEYCODE_INSERT", "KEYCODE_NUMPAD_0",
    "KEYCODE_NUMPAD_ENTER", "KEYCODE_VOLUME_MUTE", "KEYCODE_CHANNEL_UP", "KEYCODE_CHANNEL_DOWN",
    "KEYCODE_TV_POWER", "FLAG_CANCELED", "FLAG_SOFT_KEYBOARD", "FLAG_KEEP_TOUCH_MODE",
    "FLAG_FROM_SYSTEM", "FLAG_EDITOR_ACTION", "FLAG_FALLBACK", "META_FUNCTION_ON",
    "META_SYM_ON", "getFlat", "getFuzz", "getResolution",
    "onHoverEvent", "dispatchHoverEvent", "INPUT_SERVICE"
)

/** Input-device and pointer-capture words beside the previous audit set. (v0.1.372 input audit). */
internal val GROOVY_INPUT_WORDS = GROOVY_WALLPAPER_WORDS + setOf(
    "InputChannel", "InputQueue", "PointerIcon", "OnPointerCaptureChangeListener",
    "getInputDeviceIds", "verifyInputEvent", "requestPointerCapture", "releasePointerCapture",
    "hasPointerCapture", "onPointerCaptureChange", "setPointerIcon", "getPointerIcon",
    "getSystemIcon", "getXPrecision", "getYPrecision", "setEdgeFlags",
    "offsetLocation", "addBatch", "AXIS_TOOL_MAJOR", "AXIS_TOOL_MINOR",
    "AXIS_RX", "AXIS_RY", "SOURCE_UNKNOWN", "SOURCE_CLASS_BUTTON",
    "SOURCE_CLASS_POINTER", "SOURCE_CLASS_TRACKBALL", "SOURCE_CLASS_POSITION", "SOURCE_CLASS_JOYSTICK",
    "SOURCE_ROTARY_ENCODER", "isVirtual", "isExternal", "getKeyboardType",
    "KEYCODE_BACK", "KEYCODE_HOME", "KEYCODE_MENU", "KEYCODE_VOLUME_UP",
    "KEYCODE_VOLUME_DOWN", "KEYCODE_POWER", "KEYCODE_CAMERA", "KEYCODE_SEARCH",
    "KEYCODE_CALL", "KEYCODE_ENDCALL", "KEYCODE_CTRL_LEFT", "KEYCODE_META_LEFT",
    "KEYCODE_CAPS_LOCK", "KEYCODE_F1", "KEYCODE_BRIGHTNESS_UP", "KEYCODE_BRIGHTNESS_DOWN",
    "KEYCODE_MUTE", "KEYCODE_HEADSETHOOK", "KEYCODE_NOTIFICATION", "KEYCODE_ASSIST",
    "META_SHIFT_ON", "META_ALT_ON", "META_CTRL_ON", "META_META_ON",
    "META_CAPS_LOCK_ON", "META_NUM_LOCK_ON", "META_SCROLL_LOCK_ON", "getKeyCode",
    "getRepeatCount", "getUnicodeChar", "getDisplayLabel", "isPrintingKey",
    "isSystem", "keyCodeFromString", "keyCodeToString", "getDeadChar",
    "getNumber", "getCharacters", "getScanCode", "isLongPress",
    "isCanceled", "startTracking", "isTracking", "dispatchKeyShortcutEvent",
    "onKeyLongPress", "onKeyMultiple", "onKeyShortcut", "getAssociatedDisplayId",
    "TYPE_ARROW", "TYPE_HAND", "TYPE_TEXT", "TYPE_WAIT",
    "TYPE_CROSSHAIR", "TYPE_HELP", "TYPE_NO_DROP", "TYPE_NOT_ALLOWED",
    "TYPE_ALL_SCROLL", "TYPE_HORIZONTAL_DOUBLE_ARROW", "TYPE_VERTICAL_DOUBLE_ARROW", "TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW",
    "TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW", "TYPE_ZOOM_IN", "TYPE_ZOOM_OUT", "TYPE_GRAB",
    "TYPE_GRABBING", "KEYCODE_0", "KEYCODE_A", "KEYCODE_Z",
    "KEYCODE_F12", "KEYCODE_PAGE_UP", "KEYCODE_PAGE_DOWN", "KEYCODE_MOVE_HOME",
    "KEYCODE_MOVE_END", "KEYCODE_FORWARD_DEL", "KEYCODE_INSERT", "KEYCODE_NUMPAD_0",
    "KEYCODE_NUMPAD_ENTER", "KEYCODE_VOLUME_MUTE", "KEYCODE_CHANNEL_UP", "KEYCODE_CHANNEL_DOWN",
    "KEYCODE_TV_POWER", "FLAG_CANCELED", "FLAG_SOFT_KEYBOARD", "FLAG_KEEP_TOUCH_MODE",
    "FLAG_FROM_SYSTEM", "FLAG_EDITOR_ACTION", "FLAG_FALLBACK", "META_FUNCTION_ON",
    "META_SYM_ON", "getFlat", "getFuzz", "getResolution",
    "onHoverEvent", "dispatchHoverEvent", "INPUT_SERVICE"
)

/** Input-device and pointer-capture words beside the previous audit set. (v0.1.372 input audit). */
internal val OBJECTIVE_C_INPUT_WORDS = OBJECTIVE_C_AUTOFILL_WORDS + setOf(
    "UIPointerRegion", "UIPointerStyle", "UIPointerEffect", "UIPointerHighlightEffect",
    "UIPointerHoverEffect", "UIPointerLiftEffect", "UIPointerShape", "UIPointerRegionRequest",
    "GCMouse", "GCMouseInput", "GCKeyboard", "NSTrackingArea",
    "NSCursor", "mouseEntered", "mouseExited", "mouseMoved",
    "mouseDown", "mouseUp", "mouseDragged", "rightMouseDown",
    "scrollWheel", "pointerInteraction", "regionForRequest", "styleForRegion"
)

/** Geofence and activity-recognition words beside the previous audit set. (v0.1.373 geofence audit). */
internal val KOTLIN_GEOFENCE_WORDS = KOTLIN_INPUT_WORDS + setOf(
    "GeofencingEvent", "GeofenceStatusCodes", "LocationServices", "ActivityRecognition",
    "DetectedActivity", "ActivityTransition", "ActivityTransitionRequest", "ActivityTransitionEvent",
    "ActivityTransitionResult", "ActivityRecognitionResult", "getGeofencingClient", "addGeofences",
    "removeGeofences", "addGeofence", "setInitialTrigger", "setNotificationResponsiveness",
    "setLoiteringDelay", "setExpirationDuration", "setCircularRegion", "setRequestId",
    "setTransitionTypes", "getTriggeringGeofences", "getTriggeringLocation", "getGeofenceTransition",
    "requestActivityUpdates", "removeActivityUpdates", "requestActivityTransitionUpdates", "removeActivityTransitionUpdates",
    "getMostProbableActivity", "getProbableActivities", "getConfidence", "getActivityType",
    "getTransitionType", "getElapsedRealTimeNanos", "getElapsedRealtimeMillis", "getTransitionEvents",
    "getActivityTransitions", "setActivityType", "setActivityTransition", "GEOFENCE_TRANSITION_ENTER",
    "GEOFENCE_TRANSITION_EXIT", "GEOFENCE_TRANSITION_DWELL", "INITIAL_TRIGGER_ENTER", "INITIAL_TRIGGER_EXIT",
    "INITIAL_TRIGGER_DWELL", "NEVER_EXPIRE", "GEOFENCE_NOT_AVAILABLE", "GEOFENCE_TOO_MANY_GEOFENCES",
    "GEOFENCE_TOO_MANY_PENDING_INTENTS", "IN_VEHICLE", "ON_BICYCLE", "ON_FOOT",
    "STILL", "UNKNOWN", "TILTING", "WALKING",
    "RUNNING", "ACTIVITY_TRANSITION_ENTER", "ACTIVITY_TRANSITION_EXIT", "GeofencingApi",
    "ActivityRecognitionApi", "ACCESS_FINE_LOCATION", "ACCESS_COARSE_LOCATION", "ACCESS_BACKGROUND_LOCATION",
    "ACTIVITY_RECOGNITION", "BODY_SENSORS", "GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION", "getFusedLocationProviderClient",
    "getSettingsClient", "SettingsClient", "getActivityRecognitionClient"
)

/** Geofence and activity-recognition words beside the previous audit set. (v0.1.373 geofence audit). */
internal val JAVA_GEOFENCE_WORDS = JAVA_INPUT_WORDS + setOf(
    "GeofencingEvent", "GeofenceStatusCodes", "LocationServices", "ActivityRecognition",
    "DetectedActivity", "ActivityTransition", "ActivityTransitionRequest", "ActivityTransitionEvent",
    "ActivityTransitionResult", "ActivityRecognitionResult", "getGeofencingClient", "addGeofences",
    "removeGeofences", "addGeofence", "setInitialTrigger", "setNotificationResponsiveness",
    "setLoiteringDelay", "setExpirationDuration", "setCircularRegion", "setRequestId",
    "setTransitionTypes", "getTriggeringGeofences", "getTriggeringLocation", "getGeofenceTransition",
    "requestActivityUpdates", "removeActivityUpdates", "requestActivityTransitionUpdates", "removeActivityTransitionUpdates",
    "getMostProbableActivity", "getProbableActivities", "getConfidence", "getActivityType",
    "getTransitionType", "getElapsedRealTimeNanos", "getElapsedRealtimeMillis", "getTransitionEvents",
    "getActivityTransitions", "setActivityType", "setActivityTransition", "GEOFENCE_TRANSITION_ENTER",
    "GEOFENCE_TRANSITION_EXIT", "GEOFENCE_TRANSITION_DWELL", "INITIAL_TRIGGER_ENTER", "INITIAL_TRIGGER_EXIT",
    "INITIAL_TRIGGER_DWELL", "NEVER_EXPIRE", "GEOFENCE_NOT_AVAILABLE", "GEOFENCE_TOO_MANY_GEOFENCES",
    "GEOFENCE_TOO_MANY_PENDING_INTENTS", "IN_VEHICLE", "ON_BICYCLE", "ON_FOOT",
    "STILL", "UNKNOWN", "TILTING", "WALKING",
    "RUNNING", "ACTIVITY_TRANSITION_ENTER", "ACTIVITY_TRANSITION_EXIT", "GeofencingApi",
    "ActivityRecognitionApi", "ACCESS_FINE_LOCATION", "ACCESS_COARSE_LOCATION", "ACCESS_BACKGROUND_LOCATION",
    "ACTIVITY_RECOGNITION", "BODY_SENSORS", "GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION", "getFusedLocationProviderClient",
    "getSettingsClient", "SettingsClient", "getActivityRecognitionClient"
)

/** Geofence and activity-recognition words beside the previous audit set. (v0.1.373 geofence audit). */
internal val SWIFT_GEOFENCE_WORDS = SWIFT_INPUT_WORDS + setOf(
    "CLMonitor", "CLServiceSession", "CLBackgroundActivitySession", "CMMotionActivity",
    "CLRegionState", "CMMotionActivityConfidence", "startMonitoring", "stopMonitoring",
    "monitoredRegions", "maximumRegionMonitoringDistance", "requestState", "didEnterRegion",
    "didExitRegion", "didStartMonitoringFor", "monitoringDidFailFor", "didDetermineState",
    "notifyOnEntry", "notifyOnExit", "queryActivityStarting", "startActivityUpdates",
    "stopActivityUpdates", "isActivityAvailable", "isMonitoringAvailable", "deferredLocationUpdatesAvailable",
    "locationManagerDidChangeAuthorization"
)

/** Geofence and activity-recognition words beside the previous audit set. (v0.1.373 geofence audit). */
internal val SCALA_GEOFENCE_WORDS = SCALA_INPUT_WORDS + setOf(
    "GeofencingEvent", "GeofenceStatusCodes", "LocationServices", "ActivityRecognition",
    "DetectedActivity", "ActivityTransition", "ActivityTransitionRequest", "ActivityTransitionEvent",
    "ActivityTransitionResult", "ActivityRecognitionResult", "getGeofencingClient", "addGeofences",
    "removeGeofences", "addGeofence", "setInitialTrigger", "setNotificationResponsiveness",
    "setLoiteringDelay", "setExpirationDuration", "setCircularRegion", "setRequestId",
    "setTransitionTypes", "getTriggeringGeofences", "getTriggeringLocation", "getGeofenceTransition",
    "requestActivityUpdates", "removeActivityUpdates", "requestActivityTransitionUpdates", "removeActivityTransitionUpdates",
    "getMostProbableActivity", "getProbableActivities", "getConfidence", "getActivityType",
    "getTransitionType", "getElapsedRealTimeNanos", "getElapsedRealtimeMillis", "getTransitionEvents",
    "getActivityTransitions", "setActivityType", "setActivityTransition", "GEOFENCE_TRANSITION_ENTER",
    "GEOFENCE_TRANSITION_EXIT", "GEOFENCE_TRANSITION_DWELL", "INITIAL_TRIGGER_ENTER", "INITIAL_TRIGGER_EXIT",
    "INITIAL_TRIGGER_DWELL", "NEVER_EXPIRE", "GEOFENCE_NOT_AVAILABLE", "GEOFENCE_TOO_MANY_GEOFENCES",
    "GEOFENCE_TOO_MANY_PENDING_INTENTS", "IN_VEHICLE", "ON_BICYCLE", "ON_FOOT",
    "STILL", "UNKNOWN", "TILTING", "WALKING",
    "RUNNING", "ACTIVITY_TRANSITION_ENTER", "ACTIVITY_TRANSITION_EXIT", "GeofencingApi",
    "ActivityRecognitionApi", "ACCESS_FINE_LOCATION", "ACCESS_COARSE_LOCATION", "ACCESS_BACKGROUND_LOCATION",
    "ACTIVITY_RECOGNITION", "BODY_SENSORS", "GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION", "getFusedLocationProviderClient",
    "getSettingsClient", "SettingsClient", "getActivityRecognitionClient"
)

/** Geofence and activity-recognition words beside the previous audit set. (v0.1.373 geofence audit). */
internal val GROOVY_GEOFENCE_WORDS = GROOVY_INPUT_WORDS + setOf(
    "GeofencingEvent", "GeofenceStatusCodes", "LocationServices", "ActivityRecognition",
    "DetectedActivity", "ActivityTransition", "ActivityTransitionRequest", "ActivityTransitionEvent",
    "ActivityTransitionResult", "ActivityRecognitionResult", "getGeofencingClient", "addGeofences",
    "removeGeofences", "addGeofence", "setInitialTrigger", "setNotificationResponsiveness",
    "setLoiteringDelay", "setExpirationDuration", "setCircularRegion", "setRequestId",
    "setTransitionTypes", "getTriggeringGeofences", "getTriggeringLocation", "getGeofenceTransition",
    "requestActivityUpdates", "removeActivityUpdates", "requestActivityTransitionUpdates", "removeActivityTransitionUpdates",
    "getMostProbableActivity", "getProbableActivities", "getConfidence", "getActivityType",
    "getTransitionType", "getElapsedRealTimeNanos", "getElapsedRealtimeMillis", "getTransitionEvents",
    "getActivityTransitions", "setActivityType", "setActivityTransition", "GEOFENCE_TRANSITION_ENTER",
    "GEOFENCE_TRANSITION_EXIT", "GEOFENCE_TRANSITION_DWELL", "INITIAL_TRIGGER_ENTER", "INITIAL_TRIGGER_EXIT",
    "INITIAL_TRIGGER_DWELL", "NEVER_EXPIRE", "GEOFENCE_NOT_AVAILABLE", "GEOFENCE_TOO_MANY_GEOFENCES",
    "GEOFENCE_TOO_MANY_PENDING_INTENTS", "IN_VEHICLE", "ON_BICYCLE", "ON_FOOT",
    "STILL", "UNKNOWN", "TILTING", "WALKING",
    "RUNNING", "ACTIVITY_TRANSITION_ENTER", "ACTIVITY_TRANSITION_EXIT", "GeofencingApi",
    "ActivityRecognitionApi", "ACCESS_FINE_LOCATION", "ACCESS_COARSE_LOCATION", "ACCESS_BACKGROUND_LOCATION",
    "ACTIVITY_RECOGNITION", "BODY_SENSORS", "GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION", "getFusedLocationProviderClient",
    "getSettingsClient", "SettingsClient", "getActivityRecognitionClient"
)

/** Geofence and activity-recognition words beside the previous audit set. (v0.1.373 geofence audit). */
internal val OBJECTIVE_C_GEOFENCE_WORDS = OBJECTIVE_C_INPUT_WORDS + setOf(
    "CLBeaconRegion", "CLMonitor", "CLServiceSession", "CLBackgroundActivitySession",
    "CMMotionActivity", "CLRegionState", "CMMotionActivityConfidence", "startMonitoringForRegion",
    "stopMonitoringForRegion", "monitoredRegions", "maximumRegionMonitoringDistance", "requestStateForRegion",
    "didEnterRegion", "didExitRegion", "didStartMonitoringForRegion", "monitoringDidFailForRegion",
    "didDetermineState", "notifyOnEntry", "notifyOnExit", "containsCoordinate",
    "queryActivityStartingFromDate", "startActivityUpdatesToQueue", "stopActivityUpdates", "isActivityAvailable",
    "isMonitoringAvailable", "deferredLocationUpdatesAvailable", "locationManagerDidChangeAuthorization"
)
