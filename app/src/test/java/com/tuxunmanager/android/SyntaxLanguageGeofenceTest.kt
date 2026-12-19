package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageGeofenceTest: geofence and activity-recognition audit
 * tests in v0.1.373 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in their own
 * class). */
class SyntaxLanguageGeofenceTest {

    @Test
    fun geofence373KotlinJavaScala() {
        // v0.1.373 geofence audit: Kotlin DetectedActivity and addGeofences, Java GeofencingEvent, Scala DetectedActivity, GeofencingClient dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "GeofencingClient", "val", "Geofence", "val", "GeofencingRequest", "val", "GeofencingEvent", "val", "GeofenceStatusCodes", "val", "LocationServices", "val", "FusedLocationProviderClient", "val", "ActivityRecognitionClient", "val", "ActivityRecognition", "val", "DetectedActivity", "val", "ActivityTransition", "val", "ActivityTransitionRequest", "val", "ActivityTransitionEvent", "val", "ActivityTransitionResult", "val", "ActivityRecognitionResult", "val", "getGeofencingClient", "val", "addGeofences", "val", "removeGeofences", "val", "addGeofence", "val", "setInitialTrigger", "val", "setNotificationResponsiveness", "val", "setLoiteringDelay", "val", "setExpirationDuration", "val", "setCircularRegion", "val", "setRequestId", "val", "setTransitionTypes", "val", "getTriggeringGeofences", "val", "getTriggeringLocation", "val", "getGeofenceTransition", "val", "val", "getErrorCode", "val", "val", "val", "requestActivityUpdates", "val", "removeActivityUpdates", "val", "requestActivityTransitionUpdates", "val", "removeActivityTransitionUpdates", "val", "getMostProbableActivity", "val", "getProbableActivities", "val", "getConfidence", "val", "getActivityType", "val", "getTransitionType", "val", "getElapsedRealTimeNanos", "val", "getElapsedRealtimeMillis", "val", "getTransitionEvents", "val", "getActivityTransitions", "val", "setActivityType", "val", "setActivityTransition", "val", "val", "val", "GEOFENCE_TRANSITION_ENTER", "val", "GEOFENCE_TRANSITION_EXIT", "val", "GEOFENCE_TRANSITION_DWELL", "val", "INITIAL_TRIGGER_ENTER", "val", "INITIAL_TRIGGER_EXIT", "val", "INITIAL_TRIGGER_DWELL", "val", "NEVER_EXPIRE", "val", "GEOFENCE_NOT_AVAILABLE", "val", "GEOFENCE_TOO_MANY_GEOFENCES", "val", "GEOFENCE_TOO_MANY_PENDING_INTENTS", "val", "IN_VEHICLE", "val", "ON_BICYCLE", "val", "ON_FOOT", "val", "STILL", "val", "UNKNOWN", "val", "TILTING", "val", "WALKING", "val", "RUNNING", "val", "ACTIVITY_TRANSITION_ENTER", "val", "ACTIVITY_TRANSITION_EXIT", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: GeofencingClient = x; val a1: Geofence = x; val a2: GeofencingRequest = x; val a3: GeofencingEvent = x; val a4: GeofenceStatusCodes = x; val a5: LocationServices = x; val a6: FusedLocationProviderClient = x; val a7: ActivityRecognitionClient = x; val a8: ActivityRecognition = x; val a9: DetectedActivity = x; val a10: ActivityTransition = x; val a11: ActivityTransitionRequest = x; val a12: ActivityTransitionEvent = x; val a13: ActivityTransitionResult = x; val a14: ActivityRecognitionResult = x; val a15: getGeofencingClient = x; val a16: addGeofences = x; val a17: removeGeofences = x; val a18: addGeofence = x; val a19: setInitialTrigger = x; val a20: setNotificationResponsiveness = x; val a21: setLoiteringDelay = x; val a22: setExpirationDuration = x; val a23: setCircularRegion = x; val a24: setRequestId = x; val a25: setTransitionTypes = x; val a26: getTriggeringGeofences = x; val a27: getTriggeringLocation = x; val a28: getGeofenceTransition = x; val a29: getRequestId = x; val a30: getErrorCode = x; val a31: fromIntent = x; val a32: hasError = x; val a33: requestActivityUpdates = x; val a34: removeActivityUpdates = x; val a35: requestActivityTransitionUpdates = x; val a36: removeActivityTransitionUpdates = x; val a37: getMostProbableActivity = x; val a38: getProbableActivities = x; val a39: getConfidence = x; val a40: getActivityType = x; val a41: getTransitionType = x; val a42: getElapsedRealTimeNanos = x; val a43: getElapsedRealtimeMillis = x; val a44: getTransitionEvents = x; val a45: getActivityTransitions = x; val a46: setActivityType = x; val a47: setActivityTransition = x; val a48: hasResult = x; val a49: extractResult = x; val a50: GEOFENCE_TRANSITION_ENTER = x; val a51: GEOFENCE_TRANSITION_EXIT = x; val a52: GEOFENCE_TRANSITION_DWELL = x; val a53: INITIAL_TRIGGER_ENTER = x; val a54: INITIAL_TRIGGER_EXIT = x; val a55: INITIAL_TRIGGER_DWELL = x; val a56: NEVER_EXPIRE = x; val a57: GEOFENCE_NOT_AVAILABLE = x; val a58: GEOFENCE_TOO_MANY_GEOFENCES = x; val a59: GEOFENCE_TOO_MANY_PENDING_INTENTS = x; val a60: IN_VEHICLE = x; val a61: ON_BICYCLE = x; val a62: ON_FOOT = x; val a63: STILL = x; val a64: UNKNOWN = x; val a65: TILTING = x; val a66: WALKING = x; val a67: RUNNING = x; val a68: ACTIVITY_TRANSITION_ENTER = x; val a69: ACTIVITY_TRANSITION_EXIT = x; val a70: geofence = x; val a71: activity = x; val a72: android = x; val a73: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: GeofencingClient = x; val a1: Geofence = x; val a2: GeofencingRequest = x; val a3: GeofencingEvent = x; val a4: GeofenceStatusCodes = x; val a5: LocationServices = x; val a6: FusedLocationProviderClient = x; val a7: ActivityRecognitionClient = x; val a8: ActivityRecognition = x; val a9: DetectedActivity = x; val a10: ActivityTransition = x; val a11: ActivityTransitionRequest = x; val a12: ActivityTransitionEvent = x; val a13: ActivityTransitionResult = x; val a14: ActivityRecognitionResult = x; val a15: getGeofencingClient = x; val a16: addGeofences = x; val a17: removeGeofences = x; val a18: addGeofence = x; val a19: setInitialTrigger = x; val a20: setNotificationResponsiveness = x; val a21: setLoiteringDelay = x; val a22: setExpirationDuration = x; val a23: setCircularRegion = x; val a24: setRequestId = x; val a25: setTransitionTypes = x; val a26: getTriggeringGeofences = x; val a27: getTriggeringLocation = x; val a28: getGeofenceTransition = x; val a29: getRequestId = x; val a30: getErrorCode = x; val a31: fromIntent = x; val a32: hasError = x; val a33: requestActivityUpdates = x; val a34: removeActivityUpdates = x; val a35: requestActivityTransitionUpdates = x; val a36: removeActivityTransitionUpdates = x; val a37: getMostProbableActivity = x; val a38: getProbableActivities = x; val a39: getConfidence = x; val a40: getActivityType = x; val a41: getTransitionType = x; val a42: getElapsedRealTimeNanos = x; val a43: getElapsedRealtimeMillis = x; val a44: getTransitionEvents = x; val a45: getActivityTransitions = x; val a46: setActivityType = x; val a47: setActivityTransition = x; val a48: hasResult = x; val a49: extractResult = x; val a50: GEOFENCE_TRANSITION_ENTER = x; val a51: GEOFENCE_TRANSITION_EXIT = x; val a52: GEOFENCE_TRANSITION_DWELL = x; val a53: INITIAL_TRIGGER_ENTER = x; val a54: INITIAL_TRIGGER_EXIT = x; val a55: INITIAL_TRIGGER_DWELL = x; val a56: NEVER_EXPIRE = x; val a57: GEOFENCE_NOT_AVAILABLE = x; val a58: GEOFENCE_TOO_MANY_GEOFENCES = x; val a59: GEOFENCE_TOO_MANY_PENDING_INTENTS = x; val a60: IN_VEHICLE = x; val a61: ON_BICYCLE = x; val a62: ON_FOOT = x; val a63: STILL = x; val a64: UNKNOWN = x; val a65: TILTING = x; val a66: WALKING = x; val a67: RUNNING = x; val a68: ACTIVITY_TRANSITION_ENTER = x; val a69: ACTIVITY_TRANSITION_EXIT = x; val a70: geofence = x; val a71: activity = x; val a72: android = x; val a73: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "GeofencingClient", "val", "Geofence", "val", "DetectedActivity", "val", "GeofencingApi", "val", "ActivityRecognitionApi", "val", "ACCESS_FINE_LOCATION", "val", "ACCESS_COARSE_LOCATION", "val", "ACCESS_BACKGROUND_LOCATION", "val", "ACTIVITY_RECOGNITION", "val", "BODY_SENSORS", "val", "GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION", "val", "getFusedLocationProviderClient", "val", "getSettingsClient", "val", "SettingsClient", "val", "getActivityRecognitionClient", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: GeofencingClient = x; val a1: Geofence = x; val a2: DetectedActivity = x; val a3: GeofencingApi = x; val a4: ActivityRecognitionApi = x; val a5: ACCESS_FINE_LOCATION = x; val a6: ACCESS_COARSE_LOCATION = x; val a7: ACCESS_BACKGROUND_LOCATION = x; val a8: ACTIVITY_RECOGNITION = x; val a9: BODY_SENSORS = x; val a10: GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION = x; val a11: getFusedLocationProviderClient = x; val a12: getSettingsClient = x; val a13: SettingsClient = x; val a14: getActivityRecognitionClient = x; val a15: geofence = x; val a16: activity = x; val a17: android = x; val a18: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: GeofencingClient = x; val a1: Geofence = x; val a2: DetectedActivity = x; val a3: GeofencingApi = x; val a4: ActivityRecognitionApi = x; val a5: ACCESS_FINE_LOCATION = x; val a6: ACCESS_COARSE_LOCATION = x; val a7: ACCESS_BACKGROUND_LOCATION = x; val a8: ACTIVITY_RECOGNITION = x; val a9: BODY_SENSORS = x; val a10: GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION = x; val a11: getFusedLocationProviderClient = x; val a12: getSettingsClient = x; val a13: SettingsClient = x; val a14: getActivityRecognitionClient = x; val a15: geofence = x; val a16: activity = x; val a17: android = x; val a18: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("GeofencingClient", "null", "Geofence", "null", "GeofencingRequest", "null", "GeofencingEvent", "null", "GeofenceStatusCodes", "null", "LocationServices", "null", "FusedLocationProviderClient", "null", "ActivityRecognitionClient", "null", "ActivityRecognition", "null", "DetectedActivity", "null", "ActivityTransition", "null", "ActivityTransitionRequest", "null", "ActivityTransitionEvent", "null", "ActivityTransitionResult", "null", "ActivityRecognitionResult", "null", "getGeofencingClient", "null", "addGeofences", "null", "removeGeofences", "null", "addGeofence", "null", "setInitialTrigger", "null", "setNotificationResponsiveness", "null", "setLoiteringDelay", "null", "setExpirationDuration", "null", "setCircularRegion", "null", "setRequestId", "null", "setTransitionTypes", "null", "getTriggeringGeofences", "null", "getTriggeringLocation", "null", "getGeofenceTransition", "null", "null", "getErrorCode", "null", "null", "null", "requestActivityUpdates", "null", "removeActivityUpdates", "null", "requestActivityTransitionUpdates", "null", "removeActivityTransitionUpdates", "null", "getMostProbableActivity", "null", "getProbableActivities", "null", "getConfidence", "null", "getActivityType", "null", "getTransitionType", "null", "getElapsedRealTimeNanos", "null", "getElapsedRealtimeMillis", "null", "getTransitionEvents", "null", "getActivityTransitions", "null", "setActivityType", "null", "setActivityTransition", "null", "null", "null", "GEOFENCE_TRANSITION_ENTER", "null", "GEOFENCE_TRANSITION_EXIT", "null", "GEOFENCE_TRANSITION_DWELL", "null", "INITIAL_TRIGGER_ENTER", "null", "INITIAL_TRIGGER_EXIT", "null", "INITIAL_TRIGGER_DWELL", "null", "NEVER_EXPIRE", "null", "GEOFENCE_NOT_AVAILABLE", "null", "GEOFENCE_TOO_MANY_GEOFENCES", "null", "GEOFENCE_TOO_MANY_PENDING_INTENTS", "null", "IN_VEHICLE", "null", "ON_BICYCLE", "null", "ON_FOOT", "null", "STILL", "null", "UNKNOWN", "null", "TILTING", "null", "WALKING", "null", "RUNNING", "null", "ACTIVITY_TRANSITION_ENTER", "null", "ACTIVITY_TRANSITION_EXIT", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("GeofencingClient a0 = null; Geofence a1 = null; GeofencingRequest a2 = null; GeofencingEvent a3 = null; GeofenceStatusCodes a4 = null; LocationServices a5 = null; FusedLocationProviderClient a6 = null; ActivityRecognitionClient a7 = null; ActivityRecognition a8 = null; DetectedActivity a9 = null; ActivityTransition a10 = null; ActivityTransitionRequest a11 = null; ActivityTransitionEvent a12 = null; ActivityTransitionResult a13 = null; ActivityRecognitionResult a14 = null; getGeofencingClient a15 = null; addGeofences a16 = null; removeGeofences a17 = null; addGeofence a18 = null; setInitialTrigger a19 = null; setNotificationResponsiveness a20 = null; setLoiteringDelay a21 = null; setExpirationDuration a22 = null; setCircularRegion a23 = null; setRequestId a24 = null; setTransitionTypes a25 = null; getTriggeringGeofences a26 = null; getTriggeringLocation a27 = null; getGeofenceTransition a28 = null; getRequestId a29 = null; getErrorCode a30 = null; fromIntent a31 = null; hasError a32 = null; requestActivityUpdates a33 = null; removeActivityUpdates a34 = null; requestActivityTransitionUpdates a35 = null; removeActivityTransitionUpdates a36 = null; getMostProbableActivity a37 = null; getProbableActivities a38 = null; getConfidence a39 = null; getActivityType a40 = null; getTransitionType a41 = null; getElapsedRealTimeNanos a42 = null; getElapsedRealtimeMillis a43 = null; getTransitionEvents a44 = null; getActivityTransitions a45 = null; setActivityType a46 = null; setActivityTransition a47 = null; hasResult a48 = null; extractResult a49 = null; GEOFENCE_TRANSITION_ENTER a50 = null; GEOFENCE_TRANSITION_EXIT a51 = null; GEOFENCE_TRANSITION_DWELL a52 = null; INITIAL_TRIGGER_ENTER a53 = null; INITIAL_TRIGGER_EXIT a54 = null; INITIAL_TRIGGER_DWELL a55 = null; NEVER_EXPIRE a56 = null; GEOFENCE_NOT_AVAILABLE a57 = null; GEOFENCE_TOO_MANY_GEOFENCES a58 = null; GEOFENCE_TOO_MANY_PENDING_INTENTS a59 = null; IN_VEHICLE a60 = null; ON_BICYCLE a61 = null; ON_FOOT a62 = null; STILL a63 = null; UNKNOWN a64 = null; TILTING a65 = null; WALKING a66 = null; RUNNING a67 = null; ACTIVITY_TRANSITION_ENTER a68 = null; ACTIVITY_TRANSITION_EXIT a69 = null; geofence a70 = null; activity a71 = null; android a72 = null; androidx a73 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("GeofencingClient a0 = null; Geofence a1 = null; GeofencingRequest a2 = null; GeofencingEvent a3 = null; GeofenceStatusCodes a4 = null; LocationServices a5 = null; FusedLocationProviderClient a6 = null; ActivityRecognitionClient a7 = null; ActivityRecognition a8 = null; DetectedActivity a9 = null; ActivityTransition a10 = null; ActivityTransitionRequest a11 = null; ActivityTransitionEvent a12 = null; ActivityTransitionResult a13 = null; ActivityRecognitionResult a14 = null; getGeofencingClient a15 = null; addGeofences a16 = null; removeGeofences a17 = null; addGeofence a18 = null; setInitialTrigger a19 = null; setNotificationResponsiveness a20 = null; setLoiteringDelay a21 = null; setExpirationDuration a22 = null; setCircularRegion a23 = null; setRequestId a24 = null; setTransitionTypes a25 = null; getTriggeringGeofences a26 = null; getTriggeringLocation a27 = null; getGeofenceTransition a28 = null; getRequestId a29 = null; getErrorCode a30 = null; fromIntent a31 = null; hasError a32 = null; requestActivityUpdates a33 = null; removeActivityUpdates a34 = null; requestActivityTransitionUpdates a35 = null; removeActivityTransitionUpdates a36 = null; getMostProbableActivity a37 = null; getProbableActivities a38 = null; getConfidence a39 = null; getActivityType a40 = null; getTransitionType a41 = null; getElapsedRealTimeNanos a42 = null; getElapsedRealtimeMillis a43 = null; getTransitionEvents a44 = null; getActivityTransitions a45 = null; setActivityType a46 = null; setActivityTransition a47 = null; hasResult a48 = null; extractResult a49 = null; GEOFENCE_TRANSITION_ENTER a50 = null; GEOFENCE_TRANSITION_EXIT a51 = null; GEOFENCE_TRANSITION_DWELL a52 = null; INITIAL_TRIGGER_ENTER a53 = null; INITIAL_TRIGGER_EXIT a54 = null; INITIAL_TRIGGER_DWELL a55 = null; NEVER_EXPIRE a56 = null; GEOFENCE_NOT_AVAILABLE a57 = null; GEOFENCE_TOO_MANY_GEOFENCES a58 = null; GEOFENCE_TOO_MANY_PENDING_INTENTS a59 = null; IN_VEHICLE a60 = null; ON_BICYCLE a61 = null; ON_FOOT a62 = null; STILL a63 = null; UNKNOWN a64 = null; TILTING a65 = null; WALKING a66 = null; RUNNING a67 = null; ACTIVITY_TRANSITION_ENTER a68 = null; ACTIVITY_TRANSITION_EXIT a69 = null; geofence a70 = null; activity a71 = null; android a72 = null; androidx a73 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("GeofencingClient", "null", "Geofence", "null", "DetectedActivity", "null", "GeofencingApi", "null", "ActivityRecognitionApi", "null", "ACCESS_FINE_LOCATION", "null", "ACCESS_COARSE_LOCATION", "null", "ACCESS_BACKGROUND_LOCATION", "null", "ACTIVITY_RECOGNITION", "null", "BODY_SENSORS", "null", "GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION", "null", "getFusedLocationProviderClient", "null", "getSettingsClient", "null", "SettingsClient", "null", "getActivityRecognitionClient", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("GeofencingClient a0 = null; Geofence a1 = null; DetectedActivity a2 = null; GeofencingApi a3 = null; ActivityRecognitionApi a4 = null; ACCESS_FINE_LOCATION a5 = null; ACCESS_COARSE_LOCATION a6 = null; ACCESS_BACKGROUND_LOCATION a7 = null; ACTIVITY_RECOGNITION a8 = null; BODY_SENSORS a9 = null; GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION a10 = null; getFusedLocationProviderClient a11 = null; getSettingsClient a12 = null; SettingsClient a13 = null; getActivityRecognitionClient a14 = null; geofence a15 = null; activity a16 = null; android a17 = null; androidx a18 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("GeofencingClient a0 = null; Geofence a1 = null; DetectedActivity a2 = null; GeofencingApi a3 = null; ActivityRecognitionApi a4 = null; ACCESS_FINE_LOCATION a5 = null; ACCESS_COARSE_LOCATION a6 = null; ACCESS_BACKGROUND_LOCATION a7 = null; ACTIVITY_RECOGNITION a8 = null; BODY_SENSORS a9 = null; GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION a10 = null; getFusedLocationProviderClient a11 = null; getSettingsClient a12 = null; SettingsClient a13 = null; getActivityRecognitionClient a14 = null; geofence a15 = null; activity a16 = null; android a17 = null; androidx a18 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "GeofencingClient", "null", "val", "Geofence", "null", "val", "GeofencingRequest", "null", "val", "GeofencingEvent", "null", "val", "GeofenceStatusCodes", "null", "val", "LocationServices", "null", "val", "FusedLocationProviderClient", "null", "val", "ActivityRecognitionClient", "null", "val", "ActivityRecognition", "null", "val", "DetectedActivity", "null", "val", "ActivityTransition", "null", "val", "ActivityTransitionRequest", "null", "val", "ActivityTransitionEvent", "null", "val", "ActivityTransitionResult", "null", "val", "ActivityRecognitionResult", "null", "val", "getGeofencingClient", "null", "val", "addGeofences", "null", "val", "removeGeofences", "null", "val", "addGeofence", "null", "val", "setInitialTrigger", "null", "val", "setNotificationResponsiveness", "null", "val", "setLoiteringDelay", "null", "val", "setExpirationDuration", "null", "val", "setCircularRegion", "null", "val", "setRequestId", "null", "val", "setTransitionTypes", "null", "val", "getTriggeringGeofences", "null", "val", "getTriggeringLocation", "null", "val", "getGeofenceTransition", "null", "val", "null", "val", "getErrorCode", "null", "val", "null", "val", "null", "val", "requestActivityUpdates", "null", "val", "removeActivityUpdates", "null", "val", "requestActivityTransitionUpdates", "null", "val", "removeActivityTransitionUpdates", "null", "val", "getMostProbableActivity", "null", "val", "getProbableActivities", "null", "val", "getConfidence", "null", "val", "getActivityType", "null", "val", "getTransitionType", "null", "val", "getElapsedRealTimeNanos", "null", "val", "getElapsedRealtimeMillis", "null", "val", "getTransitionEvents", "null", "val", "getActivityTransitions", "null", "val", "setActivityType", "null", "val", "setActivityTransition", "null", "val", "null", "val", "null", "val", "GEOFENCE_TRANSITION_ENTER", "null", "val", "GEOFENCE_TRANSITION_EXIT", "null", "val", "GEOFENCE_TRANSITION_DWELL", "null", "val", "INITIAL_TRIGGER_ENTER", "null", "val", "INITIAL_TRIGGER_EXIT", "null", "val", "INITIAL_TRIGGER_DWELL", "null", "val", "NEVER_EXPIRE", "null", "val", "GEOFENCE_NOT_AVAILABLE", "null", "val", "GEOFENCE_TOO_MANY_GEOFENCES", "null", "val", "GEOFENCE_TOO_MANY_PENDING_INTENTS", "null", "val", "IN_VEHICLE", "null", "val", "ON_BICYCLE", "null", "val", "ON_FOOT", "null", "val", "STILL", "null", "val", "UNKNOWN", "null", "val", "TILTING", "null", "val", "WALKING", "null", "val", "RUNNING", "null", "val", "ACTIVITY_TRANSITION_ENTER", "null", "val", "ACTIVITY_TRANSITION_EXIT", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: GeofencingClient = null; val a1: Geofence = null; val a2: GeofencingRequest = null; val a3: GeofencingEvent = null; val a4: GeofenceStatusCodes = null; val a5: LocationServices = null; val a6: FusedLocationProviderClient = null; val a7: ActivityRecognitionClient = null; val a8: ActivityRecognition = null; val a9: DetectedActivity = null; val a10: ActivityTransition = null; val a11: ActivityTransitionRequest = null; val a12: ActivityTransitionEvent = null; val a13: ActivityTransitionResult = null; val a14: ActivityRecognitionResult = null; val a15: getGeofencingClient = null; val a16: addGeofences = null; val a17: removeGeofences = null; val a18: addGeofence = null; val a19: setInitialTrigger = null; val a20: setNotificationResponsiveness = null; val a21: setLoiteringDelay = null; val a22: setExpirationDuration = null; val a23: setCircularRegion = null; val a24: setRequestId = null; val a25: setTransitionTypes = null; val a26: getTriggeringGeofences = null; val a27: getTriggeringLocation = null; val a28: getGeofenceTransition = null; val a29: getRequestId = null; val a30: getErrorCode = null; val a31: fromIntent = null; val a32: hasError = null; val a33: requestActivityUpdates = null; val a34: removeActivityUpdates = null; val a35: requestActivityTransitionUpdates = null; val a36: removeActivityTransitionUpdates = null; val a37: getMostProbableActivity = null; val a38: getProbableActivities = null; val a39: getConfidence = null; val a40: getActivityType = null; val a41: getTransitionType = null; val a42: getElapsedRealTimeNanos = null; val a43: getElapsedRealtimeMillis = null; val a44: getTransitionEvents = null; val a45: getActivityTransitions = null; val a46: setActivityType = null; val a47: setActivityTransition = null; val a48: hasResult = null; val a49: extractResult = null; val a50: GEOFENCE_TRANSITION_ENTER = null; val a51: GEOFENCE_TRANSITION_EXIT = null; val a52: GEOFENCE_TRANSITION_DWELL = null; val a53: INITIAL_TRIGGER_ENTER = null; val a54: INITIAL_TRIGGER_EXIT = null; val a55: INITIAL_TRIGGER_DWELL = null; val a56: NEVER_EXPIRE = null; val a57: GEOFENCE_NOT_AVAILABLE = null; val a58: GEOFENCE_TOO_MANY_GEOFENCES = null; val a59: GEOFENCE_TOO_MANY_PENDING_INTENTS = null; val a60: IN_VEHICLE = null; val a61: ON_BICYCLE = null; val a62: ON_FOOT = null; val a63: STILL = null; val a64: UNKNOWN = null; val a65: TILTING = null; val a66: WALKING = null; val a67: RUNNING = null; val a68: ACTIVITY_TRANSITION_ENTER = null; val a69: ACTIVITY_TRANSITION_EXIT = null; val a70: geofence = null; val a71: activity = null; val a72: android = null; val a73: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: GeofencingClient = null; val a1: Geofence = null; val a2: GeofencingRequest = null; val a3: GeofencingEvent = null; val a4: GeofenceStatusCodes = null; val a5: LocationServices = null; val a6: FusedLocationProviderClient = null; val a7: ActivityRecognitionClient = null; val a8: ActivityRecognition = null; val a9: DetectedActivity = null; val a10: ActivityTransition = null; val a11: ActivityTransitionRequest = null; val a12: ActivityTransitionEvent = null; val a13: ActivityTransitionResult = null; val a14: ActivityRecognitionResult = null; val a15: getGeofencingClient = null; val a16: addGeofences = null; val a17: removeGeofences = null; val a18: addGeofence = null; val a19: setInitialTrigger = null; val a20: setNotificationResponsiveness = null; val a21: setLoiteringDelay = null; val a22: setExpirationDuration = null; val a23: setCircularRegion = null; val a24: setRequestId = null; val a25: setTransitionTypes = null; val a26: getTriggeringGeofences = null; val a27: getTriggeringLocation = null; val a28: getGeofenceTransition = null; val a29: getRequestId = null; val a30: getErrorCode = null; val a31: fromIntent = null; val a32: hasError = null; val a33: requestActivityUpdates = null; val a34: removeActivityUpdates = null; val a35: requestActivityTransitionUpdates = null; val a36: removeActivityTransitionUpdates = null; val a37: getMostProbableActivity = null; val a38: getProbableActivities = null; val a39: getConfidence = null; val a40: getActivityType = null; val a41: getTransitionType = null; val a42: getElapsedRealTimeNanos = null; val a43: getElapsedRealtimeMillis = null; val a44: getTransitionEvents = null; val a45: getActivityTransitions = null; val a46: setActivityType = null; val a47: setActivityTransition = null; val a48: hasResult = null; val a49: extractResult = null; val a50: GEOFENCE_TRANSITION_ENTER = null; val a51: GEOFENCE_TRANSITION_EXIT = null; val a52: GEOFENCE_TRANSITION_DWELL = null; val a53: INITIAL_TRIGGER_ENTER = null; val a54: INITIAL_TRIGGER_EXIT = null; val a55: INITIAL_TRIGGER_DWELL = null; val a56: NEVER_EXPIRE = null; val a57: GEOFENCE_NOT_AVAILABLE = null; val a58: GEOFENCE_TOO_MANY_GEOFENCES = null; val a59: GEOFENCE_TOO_MANY_PENDING_INTENTS = null; val a60: IN_VEHICLE = null; val a61: ON_BICYCLE = null; val a62: ON_FOOT = null; val a63: STILL = null; val a64: UNKNOWN = null; val a65: TILTING = null; val a66: WALKING = null; val a67: RUNNING = null; val a68: ACTIVITY_TRANSITION_ENTER = null; val a69: ACTIVITY_TRANSITION_EXIT = null; val a70: geofence = null; val a71: activity = null; val a72: android = null; val a73: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "GeofencingClient", "null", "val", "Geofence", "null", "val", "DetectedActivity", "null", "val", "GeofencingApi", "null", "val", "ActivityRecognitionApi", "null", "val", "ACCESS_FINE_LOCATION", "null", "val", "ACCESS_COARSE_LOCATION", "null", "val", "ACCESS_BACKGROUND_LOCATION", "null", "val", "ACTIVITY_RECOGNITION", "null", "val", "BODY_SENSORS", "null", "val", "GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION", "null", "val", "getFusedLocationProviderClient", "null", "val", "getSettingsClient", "null", "val", "SettingsClient", "null", "val", "getActivityRecognitionClient", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: GeofencingClient = null; val a1: Geofence = null; val a2: DetectedActivity = null; val a3: GeofencingApi = null; val a4: ActivityRecognitionApi = null; val a5: ACCESS_FINE_LOCATION = null; val a6: ACCESS_COARSE_LOCATION = null; val a7: ACCESS_BACKGROUND_LOCATION = null; val a8: ACTIVITY_RECOGNITION = null; val a9: BODY_SENSORS = null; val a10: GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION = null; val a11: getFusedLocationProviderClient = null; val a12: getSettingsClient = null; val a13: SettingsClient = null; val a14: getActivityRecognitionClient = null; val a15: geofence = null; val a16: activity = null; val a17: android = null; val a18: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: GeofencingClient = null; val a1: Geofence = null; val a2: DetectedActivity = null; val a3: GeofencingApi = null; val a4: ActivityRecognitionApi = null; val a5: ACCESS_FINE_LOCATION = null; val a6: ACCESS_COARSE_LOCATION = null; val a7: ACCESS_BACKGROUND_LOCATION = null; val a8: ACTIVITY_RECOGNITION = null; val a9: BODY_SENSORS = null; val a10: GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION = null; val a11: getFusedLocationProviderClient = null; val a12: getSettingsClient = null; val a13: SettingsClient = null; val a14: getActivityRecognitionClient = null; val a15: geofence = null; val a16: activity = null; val a17: android = null; val a18: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun geofence373JsSwiftGroovyObjc() {
        // v0.1.373 geofence audit: JS Geolocation dyes as before and watchPosition stays plain, Swift CLMonitor and didEnterRegion, Groovy DetectedActivity, ObjC CLMonitor and didEnterRegion.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "Geolocation", "const", "GeolocationCoordinates", "const", "GeolocationPosition", "const", "GeolocationPositionError", "const", "const", "const", "const", "const", "const", "const", "DeviceMotionEvent", "const", "DeviceOrientationEvent", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = Geolocation; const a1 = GeolocationCoordinates; const a2 = GeolocationPosition; const a3 = GeolocationPositionError; const a4 = watchPosition; const a5 = clearWatch; const a6 = getCurrentPosition; const a7 = PERMISSION_DENIED; const a8 = POSITION_UNAVAILABLE; const a9 = TIMEOUT; const a10 = DeviceMotionEvent; const a11 = DeviceOrientationEvent; const a12 = geofence; const a13 = activity; const a14 = geolocation; const a15 = window; const a16 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = Geolocation; const a1 = GeolocationCoordinates; const a2 = GeolocationPosition; const a3 = GeolocationPositionError; const a4 = watchPosition; const a5 = clearWatch; const a6 = getCurrentPosition; const a7 = PERMISSION_DENIED; const a8 = POSITION_UNAVAILABLE; const a9 = TIMEOUT; const a10 = DeviceMotionEvent; const a11 = DeviceOrientationEvent; const a12 = geofence; const a13 = activity; const a14 = geolocation; const a15 = window; const a16 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "Geolocation", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = Geolocation; const a1 = watchPosition; const a2 = getCurrentPosition; const a3 = geofence; const a4 = activity; const a5 = geolocation; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = Geolocation; const a1 = watchPosition; const a2 = getCurrentPosition; const a3 = geofence; const a4 = activity; const a5 = geolocation; const a6 = window; const a7 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "Geolocation", "let", "GeolocationCoordinates", "let", "GeolocationPosition", "let", "GeolocationPositionError", "let", "let", "let", "let", "let", "let", "let", "DeviceMotionEvent", "let", "DeviceOrientationEvent", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: Geolocation = x; let a1: GeolocationCoordinates = x; let a2: GeolocationPosition = x; let a3: GeolocationPositionError = x; let a4: watchPosition = x; let a5: clearWatch = x; let a6: getCurrentPosition = x; let a7: PERMISSION_DENIED = x; let a8: POSITION_UNAVAILABLE = x; let a9: TIMEOUT = x; let a10: DeviceMotionEvent = x; let a11: DeviceOrientationEvent = x; let a12: geofence = x; let a13: activity = x; let a14: geolocation = x; let a15: window = x; let a16: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: Geolocation = x; let a1: GeolocationCoordinates = x; let a2: GeolocationPosition = x; let a3: GeolocationPositionError = x; let a4: watchPosition = x; let a5: clearWatch = x; let a6: getCurrentPosition = x; let a7: PERMISSION_DENIED = x; let a8: POSITION_UNAVAILABLE = x; let a9: TIMEOUT = x; let a10: DeviceMotionEvent = x; let a11: DeviceOrientationEvent = x; let a12: geofence = x; let a13: activity = x; let a14: geolocation = x; let a15: window = x; let a16: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "Geolocation", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: Geolocation = x; let a1: watchPosition = x; let a2: getCurrentPosition = x; let a3: geofence = x; let a4: activity = x; let a5: geolocation = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: Geolocation = x; let a1: watchPosition = x; let a2: getCurrentPosition = x; let a3: geofence = x; let a4: activity = x; let a5: geolocation = x; let a6: window = x; let a7: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "CLCircularRegion", "var", "CLRegion", "var", "CLBeaconRegion", "var", "CLLocationManager", "var", "CLMonitor", "var", "CLServiceSession", "var", "CLBackgroundActivitySession", "var", "CMMotionActivityManager", "var", "CMMotionActivity", "var", "CMPedometer", "var", "CMMotionManager", "var", "CLRegionState", "var", "CLAuthorizationStatus", "var", "CMAuthorizationStatus", "var", "CMMotionActivityConfidence", "var", "startMonitoring", "var", "stopMonitoring", "var", "monitoredRegions", "var", "maximumRegionMonitoringDistance", "var", "requestState", "var", "didEnterRegion", "var", "didExitRegion", "var", "didStartMonitoringFor", "var", "monitoringDidFailFor", "var", "didDetermineState", "var", "notifyOnEntry", "var", "notifyOnExit", "var", "contains", "var", "var", "var", "var", "queryActivityStarting", "var", "startActivityUpdates", "var", "stopActivityUpdates", "var", "isActivityAvailable", "var", "authorizationStatus", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: CLCircularRegion = x; var a1: CLRegion = x; var a2: CLBeaconRegion = x; var a3: CLLocationManager = x; var a4: CLMonitor = x; var a5: CLServiceSession = x; var a6: CLBackgroundActivitySession = x; var a7: CMMotionActivityManager = x; var a8: CMMotionActivity = x; var a9: CMPedometer = x; var a10: CMMotionManager = x; var a11: CLRegionState = x; var a12: CLAuthorizationStatus = x; var a13: CMAuthorizationStatus = x; var a14: CMMotionActivityConfidence = x; var a15: startMonitoring = x; var a16: stopMonitoring = x; var a17: monitoredRegions = x; var a18: maximumRegionMonitoringDistance = x; var a19: requestState = x; var a20: didEnterRegion = x; var a21: didExitRegion = x; var a22: didStartMonitoringFor = x; var a23: monitoringDidFailFor = x; var a24: didDetermineState = x; var a25: notifyOnEntry = x; var a26: notifyOnExit = x; var a27: contains = x; var a28: center = x; var a29: radius = x; var a30: identifier = x; var a31: queryActivityStarting = x; var a32: startActivityUpdates = x; var a33: stopActivityUpdates = x; var a34: isActivityAvailable = x; var a35: authorizationStatus = x; var a36: stationary = x; var a37: walking = x; var a38: running = x; var a39: automotive = x; var a40: cycling = x; var a41: unknown = x; var a42: confidence = x; var a43: geofence = x; var a44: activity = x; var a45: corelocation = x; var a46: coremotion = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CLCircularRegion = x; var a1: CLRegion = x; var a2: CLBeaconRegion = x; var a3: CLLocationManager = x; var a4: CLMonitor = x; var a5: CLServiceSession = x; var a6: CLBackgroundActivitySession = x; var a7: CMMotionActivityManager = x; var a8: CMMotionActivity = x; var a9: CMPedometer = x; var a10: CMMotionManager = x; var a11: CLRegionState = x; var a12: CLAuthorizationStatus = x; var a13: CMAuthorizationStatus = x; var a14: CMMotionActivityConfidence = x; var a15: startMonitoring = x; var a16: stopMonitoring = x; var a17: monitoredRegions = x; var a18: maximumRegionMonitoringDistance = x; var a19: requestState = x; var a20: didEnterRegion = x; var a21: didExitRegion = x; var a22: didStartMonitoringFor = x; var a23: monitoringDidFailFor = x; var a24: didDetermineState = x; var a25: notifyOnEntry = x; var a26: notifyOnExit = x; var a27: contains = x; var a28: center = x; var a29: radius = x; var a30: identifier = x; var a31: queryActivityStarting = x; var a32: startActivityUpdates = x; var a33: stopActivityUpdates = x; var a34: isActivityAvailable = x; var a35: authorizationStatus = x; var a36: stationary = x; var a37: walking = x; var a38: running = x; var a39: automotive = x; var a40: cycling = x; var a41: unknown = x; var a42: confidence = x; var a43: geofence = x; var a44: activity = x; var a45: corelocation = x; var a46: coremotion = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "CLCircularRegion", "var", "CMMotionActivityManager", "var", "CLMonitor", "var", "isMonitoringAvailable", "var", "deferredLocationUpdatesAvailable", "var", "locationManagerDidChangeAuthorization", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: CLCircularRegion = x; var a1: CMMotionActivityManager = x; var a2: CLMonitor = x; var a3: isMonitoringAvailable = x; var a4: deferredLocationUpdatesAvailable = x; var a5: locationManagerDidChangeAuthorization = x; var a6: geofence = x; var a7: activity = x; var a8: corelocation = x; var a9: coremotion = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CLCircularRegion = x; var a1: CMMotionActivityManager = x; var a2: CLMonitor = x; var a3: isMonitoringAvailable = x; var a4: deferredLocationUpdatesAvailable = x; var a5: locationManagerDidChangeAuthorization = x; var a6: geofence = x; var a7: activity = x; var a8: corelocation = x; var a9: coremotion = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("GeofencingClient", "null", "Geofence", "null", "GeofencingRequest", "null", "GeofencingEvent", "null", "GeofenceStatusCodes", "null", "LocationServices", "null", "FusedLocationProviderClient", "null", "ActivityRecognitionClient", "null", "ActivityRecognition", "null", "DetectedActivity", "null", "ActivityTransition", "null", "ActivityTransitionRequest", "null", "ActivityTransitionEvent", "null", "ActivityTransitionResult", "null", "ActivityRecognitionResult", "null", "getGeofencingClient", "null", "addGeofences", "null", "removeGeofences", "null", "addGeofence", "null", "setInitialTrigger", "null", "setNotificationResponsiveness", "null", "setLoiteringDelay", "null", "setExpirationDuration", "null", "setCircularRegion", "null", "setRequestId", "null", "setTransitionTypes", "null", "getTriggeringGeofences", "null", "getTriggeringLocation", "null", "getGeofenceTransition", "null", "null", "getErrorCode", "null", "null", "null", "requestActivityUpdates", "null", "removeActivityUpdates", "null", "requestActivityTransitionUpdates", "null", "removeActivityTransitionUpdates", "null", "getMostProbableActivity", "null", "getProbableActivities", "null", "getConfidence", "null", "getActivityType", "null", "getTransitionType", "null", "getElapsedRealTimeNanos", "null", "getElapsedRealtimeMillis", "null", "getTransitionEvents", "null", "getActivityTransitions", "null", "setActivityType", "null", "setActivityTransition", "null", "null", "null", "GEOFENCE_TRANSITION_ENTER", "null", "GEOFENCE_TRANSITION_EXIT", "null", "GEOFENCE_TRANSITION_DWELL", "null", "INITIAL_TRIGGER_ENTER", "null", "INITIAL_TRIGGER_EXIT", "null", "INITIAL_TRIGGER_DWELL", "null", "NEVER_EXPIRE", "null", "GEOFENCE_NOT_AVAILABLE", "null", "GEOFENCE_TOO_MANY_GEOFENCES", "null", "GEOFENCE_TOO_MANY_PENDING_INTENTS", "null", "IN_VEHICLE", "null", "ON_BICYCLE", "null", "ON_FOOT", "null", "STILL", "null", "UNKNOWN", "null", "TILTING", "null", "WALKING", "null", "RUNNING", "null", "ACTIVITY_TRANSITION_ENTER", "null", "ACTIVITY_TRANSITION_EXIT", "null", "null", "null", "null", "null", "def", "true"),
            keywords("GeofencingClient a0 = null; Geofence a1 = null; GeofencingRequest a2 = null; GeofencingEvent a3 = null; GeofenceStatusCodes a4 = null; LocationServices a5 = null; FusedLocationProviderClient a6 = null; ActivityRecognitionClient a7 = null; ActivityRecognition a8 = null; DetectedActivity a9 = null; ActivityTransition a10 = null; ActivityTransitionRequest a11 = null; ActivityTransitionEvent a12 = null; ActivityTransitionResult a13 = null; ActivityRecognitionResult a14 = null; getGeofencingClient a15 = null; addGeofences a16 = null; removeGeofences a17 = null; addGeofence a18 = null; setInitialTrigger a19 = null; setNotificationResponsiveness a20 = null; setLoiteringDelay a21 = null; setExpirationDuration a22 = null; setCircularRegion a23 = null; setRequestId a24 = null; setTransitionTypes a25 = null; getTriggeringGeofences a26 = null; getTriggeringLocation a27 = null; getGeofenceTransition a28 = null; getRequestId a29 = null; getErrorCode a30 = null; fromIntent a31 = null; hasError a32 = null; requestActivityUpdates a33 = null; removeActivityUpdates a34 = null; requestActivityTransitionUpdates a35 = null; removeActivityTransitionUpdates a36 = null; getMostProbableActivity a37 = null; getProbableActivities a38 = null; getConfidence a39 = null; getActivityType a40 = null; getTransitionType a41 = null; getElapsedRealTimeNanos a42 = null; getElapsedRealtimeMillis a43 = null; getTransitionEvents a44 = null; getActivityTransitions a45 = null; setActivityType a46 = null; setActivityTransition a47 = null; hasResult a48 = null; extractResult a49 = null; GEOFENCE_TRANSITION_ENTER a50 = null; GEOFENCE_TRANSITION_EXIT a51 = null; GEOFENCE_TRANSITION_DWELL a52 = null; INITIAL_TRIGGER_ENTER a53 = null; INITIAL_TRIGGER_EXIT a54 = null; INITIAL_TRIGGER_DWELL a55 = null; NEVER_EXPIRE a56 = null; GEOFENCE_NOT_AVAILABLE a57 = null; GEOFENCE_TOO_MANY_GEOFENCES a58 = null; GEOFENCE_TOO_MANY_PENDING_INTENTS a59 = null; IN_VEHICLE a60 = null; ON_BICYCLE a61 = null; ON_FOOT a62 = null; STILL a63 = null; UNKNOWN a64 = null; TILTING a65 = null; WALKING a66 = null; RUNNING a67 = null; ACTIVITY_TRANSITION_ENTER a68 = null; ACTIVITY_TRANSITION_EXIT a69 = null; geofence a70 = null; activity a71 = null; android a72 = null; androidx a73 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("GeofencingClient a0 = null; Geofence a1 = null; GeofencingRequest a2 = null; GeofencingEvent a3 = null; GeofenceStatusCodes a4 = null; LocationServices a5 = null; FusedLocationProviderClient a6 = null; ActivityRecognitionClient a7 = null; ActivityRecognition a8 = null; DetectedActivity a9 = null; ActivityTransition a10 = null; ActivityTransitionRequest a11 = null; ActivityTransitionEvent a12 = null; ActivityTransitionResult a13 = null; ActivityRecognitionResult a14 = null; getGeofencingClient a15 = null; addGeofences a16 = null; removeGeofences a17 = null; addGeofence a18 = null; setInitialTrigger a19 = null; setNotificationResponsiveness a20 = null; setLoiteringDelay a21 = null; setExpirationDuration a22 = null; setCircularRegion a23 = null; setRequestId a24 = null; setTransitionTypes a25 = null; getTriggeringGeofences a26 = null; getTriggeringLocation a27 = null; getGeofenceTransition a28 = null; getRequestId a29 = null; getErrorCode a30 = null; fromIntent a31 = null; hasError a32 = null; requestActivityUpdates a33 = null; removeActivityUpdates a34 = null; requestActivityTransitionUpdates a35 = null; removeActivityTransitionUpdates a36 = null; getMostProbableActivity a37 = null; getProbableActivities a38 = null; getConfidence a39 = null; getActivityType a40 = null; getTransitionType a41 = null; getElapsedRealTimeNanos a42 = null; getElapsedRealtimeMillis a43 = null; getTransitionEvents a44 = null; getActivityTransitions a45 = null; setActivityType a46 = null; setActivityTransition a47 = null; hasResult a48 = null; extractResult a49 = null; GEOFENCE_TRANSITION_ENTER a50 = null; GEOFENCE_TRANSITION_EXIT a51 = null; GEOFENCE_TRANSITION_DWELL a52 = null; INITIAL_TRIGGER_ENTER a53 = null; INITIAL_TRIGGER_EXIT a54 = null; INITIAL_TRIGGER_DWELL a55 = null; NEVER_EXPIRE a56 = null; GEOFENCE_NOT_AVAILABLE a57 = null; GEOFENCE_TOO_MANY_GEOFENCES a58 = null; GEOFENCE_TOO_MANY_PENDING_INTENTS a59 = null; IN_VEHICLE a60 = null; ON_BICYCLE a61 = null; ON_FOOT a62 = null; STILL a63 = null; UNKNOWN a64 = null; TILTING a65 = null; WALKING a66 = null; RUNNING a67 = null; ACTIVITY_TRANSITION_ENTER a68 = null; ACTIVITY_TRANSITION_EXIT a69 = null; geofence a70 = null; activity a71 = null; android a72 = null; androidx a73 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("GeofencingClient", "null", "Geofence", "null", "DetectedActivity", "null", "GeofencingApi", "null", "ActivityRecognitionApi", "null", "ACCESS_FINE_LOCATION", "null", "ACCESS_COARSE_LOCATION", "null", "ACCESS_BACKGROUND_LOCATION", "null", "ACTIVITY_RECOGNITION", "null", "BODY_SENSORS", "null", "GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION", "null", "getFusedLocationProviderClient", "null", "getSettingsClient", "null", "SettingsClient", "null", "getActivityRecognitionClient", "null", "null", "null", "null", "null", "def", "true"),
            keywords("GeofencingClient a0 = null; Geofence a1 = null; DetectedActivity a2 = null; GeofencingApi a3 = null; ActivityRecognitionApi a4 = null; ACCESS_FINE_LOCATION a5 = null; ACCESS_COARSE_LOCATION a6 = null; ACCESS_BACKGROUND_LOCATION a7 = null; ACTIVITY_RECOGNITION a8 = null; BODY_SENSORS a9 = null; GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION a10 = null; getFusedLocationProviderClient a11 = null; getSettingsClient a12 = null; SettingsClient a13 = null; getActivityRecognitionClient a14 = null; geofence a15 = null; activity a16 = null; android a17 = null; androidx a18 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("GeofencingClient a0 = null; Geofence a1 = null; DetectedActivity a2 = null; GeofencingApi a3 = null; ActivityRecognitionApi a4 = null; ACCESS_FINE_LOCATION a5 = null; ACCESS_COARSE_LOCATION a6 = null; ACCESS_BACKGROUND_LOCATION a7 = null; ACTIVITY_RECOGNITION a8 = null; BODY_SENSORS a9 = null; GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION a10 = null; getFusedLocationProviderClient a11 = null; getSettingsClient a12 = null; SettingsClient a13 = null; getActivityRecognitionClient a14 = null; geofence a15 = null; activity a16 = null; android a17 = null; androidx a18 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("CLCircularRegion", "nil", "CLRegion", "nil", "CLBeaconRegion", "nil", "CLLocationManager", "nil", "CLMonitor", "nil", "CLServiceSession", "nil", "CLBackgroundActivitySession", "nil", "CMMotionActivityManager", "nil", "CMMotionActivity", "nil", "CMPedometer", "nil", "CMMotionManager", "nil", "CLRegionState", "nil", "CLAuthorizationStatus", "nil", "CMAuthorizationStatus", "nil", "CMMotionActivityConfidence", "nil", "startMonitoringForRegion", "nil", "stopMonitoringForRegion", "nil", "monitoredRegions", "nil", "maximumRegionMonitoringDistance", "nil", "requestStateForRegion", "nil", "didEnterRegion", "nil", "didExitRegion", "nil", "didStartMonitoringForRegion", "nil", "monitoringDidFailForRegion", "nil", "didDetermineState", "nil", "nil", "notifyOnEntry", "nil", "notifyOnExit", "nil", "containsCoordinate", "nil", "nil", "nil", "nil", "queryActivityStartingFromDate", "nil", "startActivityUpdatesToQueue", "nil", "stopActivityUpdates", "nil", "isActivityAvailable", "nil", "authorizationStatus", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CLCircularRegion *a0 = nil; CLRegion *a1 = nil; CLBeaconRegion *a2 = nil; CLLocationManager *a3 = nil; CLMonitor *a4 = nil; CLServiceSession *a5 = nil; CLBackgroundActivitySession *a6 = nil; CMMotionActivityManager *a7 = nil; CMMotionActivity *a8 = nil; CMPedometer *a9 = nil; CMMotionManager *a10 = nil; CLRegionState *a11 = nil; CLAuthorizationStatus *a12 = nil; CMAuthorizationStatus *a13 = nil; CMMotionActivityConfidence *a14 = nil; startMonitoringForRegion *a15 = nil; stopMonitoringForRegion *a16 = nil; monitoredRegions *a17 = nil; maximumRegionMonitoringDistance *a18 = nil; requestStateForRegion *a19 = nil; didEnterRegion *a20 = nil; didExitRegion *a21 = nil; didStartMonitoringForRegion *a22 = nil; monitoringDidFailForRegion *a23 = nil; didDetermineState *a24 = nil; forRegion *a25 = nil; notifyOnEntry *a26 = nil; notifyOnExit *a27 = nil; containsCoordinate *a28 = nil; center *a29 = nil; radius *a30 = nil; identifier *a31 = nil; queryActivityStartingFromDate *a32 = nil; startActivityUpdatesToQueue *a33 = nil; stopActivityUpdates *a34 = nil; isActivityAvailable *a35 = nil; authorizationStatus *a36 = nil; stationary *a37 = nil; walking *a38 = nil; running *a39 = nil; automotive *a40 = nil; cycling *a41 = nil; unknown *a42 = nil; confidence *a43 = nil; geofence *a44 = nil; activity *a45 = nil; corelocation *a46 = nil; coremotion *a47 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CLCircularRegion *a0 = nil; CLRegion *a1 = nil; CLBeaconRegion *a2 = nil; CLLocationManager *a3 = nil; CLMonitor *a4 = nil; CLServiceSession *a5 = nil; CLBackgroundActivitySession *a6 = nil; CMMotionActivityManager *a7 = nil; CMMotionActivity *a8 = nil; CMPedometer *a9 = nil; CMMotionManager *a10 = nil; CLRegionState *a11 = nil; CLAuthorizationStatus *a12 = nil; CMAuthorizationStatus *a13 = nil; CMMotionActivityConfidence *a14 = nil; startMonitoringForRegion *a15 = nil; stopMonitoringForRegion *a16 = nil; monitoredRegions *a17 = nil; maximumRegionMonitoringDistance *a18 = nil; requestStateForRegion *a19 = nil; didEnterRegion *a20 = nil; didExitRegion *a21 = nil; didStartMonitoringForRegion *a22 = nil; monitoringDidFailForRegion *a23 = nil; didDetermineState *a24 = nil; forRegion *a25 = nil; notifyOnEntry *a26 = nil; notifyOnExit *a27 = nil; containsCoordinate *a28 = nil; center *a29 = nil; radius *a30 = nil; identifier *a31 = nil; queryActivityStartingFromDate *a32 = nil; startActivityUpdatesToQueue *a33 = nil; stopActivityUpdates *a34 = nil; isActivityAvailable *a35 = nil; authorizationStatus *a36 = nil; stationary *a37 = nil; walking *a38 = nil; running *a39 = nil; automotive *a40 = nil; cycling *a41 = nil; unknown *a42 = nil; confidence *a43 = nil; geofence *a44 = nil; activity *a45 = nil; corelocation *a46 = nil; coremotion *a47 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("CLCircularRegion", "nil", "CMMotionActivityManager", "nil", "CLMonitor", "nil", "isMonitoringAvailable", "nil", "deferredLocationUpdatesAvailable", "nil", "locationManagerDidChangeAuthorization", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CLCircularRegion *a0 = nil; CMMotionActivityManager *a1 = nil; CLMonitor *a2 = nil; isMonitoringAvailable *a3 = nil; deferredLocationUpdatesAvailable *a4 = nil; locationManagerDidChangeAuthorization *a5 = nil; geofence *a6 = nil; activity *a7 = nil; corelocation *a8 = nil; coremotion *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CLCircularRegion *a0 = nil; CMMotionActivityManager *a1 = nil; CLMonitor *a2 = nil; isMonitoringAvailable *a3 = nil; deferredLocationUpdatesAvailable *a4 = nil; locationManagerDidChangeAuthorization *a5 = nil; geofence *a6 = nil; activity *a7 = nil; corelocation *a8 = nil; coremotion *a9 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun geofence373DartCsHtmlPythonConfirm() {
        // v0.1.373 geofence audit: Dart Position dyes as before and Geofence stays plain, C# Geocircle dyes as before and GeofenceMonitor stays plain; HTML data-geofence and lang dye as before, Python GeofencingClient stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "var", "Position", "var", "LocationSettings", "var", "Geolocator", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Geofence = x; var a1: GeofencingClient = x; var a2: ActivityRecognition = x; var a3: DetectedActivity = x; var a4: Position = x; var a5: LocationSettings = x; var a6: Geolocator = x; var a7: geofence = x; var a8: activity = x; var a9: flutter = x; var a10: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Geofence = x; var a1: GeofencingClient = x; var a2: ActivityRecognition = x; var a3: DetectedActivity = x; var a4: Position = x; var a5: LocationSettings = x; var a6: Geolocator = x; var a7: geofence = x; var a8: activity = x; var a9: flutter = x; var a10: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "Position", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Geofence = x; var a1: DetectedActivity = x; var a2: Position = x; var a3: geofence = x; var a4: activity = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Geofence = x; var a1: DetectedActivity = x; var a2: Position = x; var a3: geofence = x; var a4: activity = x; var a5: flutter = x; var a6: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "Geocircle", "null", "null", "null", "null", "null", "Geolocator", "null", "Geoposition", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("GeofenceMonitor a0 = null; Geofence a1 = null; Geocircle a2 = null; GeofenceState a3 = null; GeofenceStateChangedEventArgs a4 = null; MonitoredGeofenceStates a5 = null; GeofenceRemovalReason a6 = null; Geolocator a7 = null; Geoposition a8 = null; geofence a9 = null; activity a10 = null; windows a11 = null; system a12 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("GeofenceMonitor a0 = null; Geofence a1 = null; Geocircle a2 = null; GeofenceState a3 = null; GeofenceStateChangedEventArgs a4 = null; MonitoredGeofenceStates a5 = null; GeofenceRemovalReason a6 = null; Geolocator a7 = null; Geoposition a8 = null; geofence a9 = null; activity a10 = null; windows a11 = null; system a12 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "Geocircle", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("GeofenceMonitor a0 = null; Geofence a1 = null; Geocircle a2 = null; geofence a3 = null; activity a4 = null; windows a5 = null; system a6 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("GeofenceMonitor a0 = null; Geofence a1 = null; Geocircle a2 = null; geofence a3 = null; activity a4 = null; windows a5 = null; system a6 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-geofence", "lang", "</div", "<script", "</script"),
            keywords("<div data-geofence=\"app\" lang=\"en\"></div><script>const a = geofence;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-geofence=\"app\" lang=\"en\"></div><script>const a = geofence;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-geofence", "lang", "</div"),
            keywords("<div data-geofence=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-geofence=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = GeofencingClient\nb = DetectedActivity\nc = geofence\nd = activity\ne = Tk\nf = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = GeofencingClient\nb = DetectedActivity\nc = geofence\nd = activity\ne = Tk\nf = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = GeofencingClient\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = GeofencingClient\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: Geofence = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: Geofence = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 373\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 373\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 373\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 373\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = Geofence\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Geofence\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 373; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 373; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 373\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 373\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 373\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 373\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 373; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 373; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 373; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 373; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("Geofence true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("Geofence true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("GeofenceGeofence true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("GeofenceGeofence true", SyntaxLanguage.PLAIN)
        )
    }
}
