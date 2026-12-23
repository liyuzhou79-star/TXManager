package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageSensorDeepTest: sensordeep audit tests
 * in v0.1.443 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageSensorDeepTest {

    @Test
    fun sensordeep443KotlinJavaScala() {
        // v0.1.443 sensordeep audit: Kotlin onSensorChanged and TYPE_ACCELEROMETER, Java onSensorChanged, Scala onSensorChanged, SensorManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "SensorManager", "val", "Sensor", "val", "SensorEvent", "val", "SensorEventListener", "val", "SensorListener", "val", "StepDetector", "val", "registerListener", "val", "unregisterListener", "val", "TYPE_LIGHT", "val", "getResolution", "val", "getDefaultSensor", "val", "getSensorList", "val", "getDynamicSensorList", "val", "registerDynamicSensorCallback", "val", "unregisterDynamicSensorCallback", "val", "DynamicSensorCallback", "val", "onDynamicSensorConnected", "val", "onDynamicSensorDisconnected", "val", "createDirectChannel", "val", "configureDirectReport", "val", "SensorDirectChannel", "val", "onSensorChanged", "val", "onAccuracyChanged", "val", "onFlushCompleted", "val", "requestTriggerSensor", "val", "cancelTriggerSensor", "val", "TriggerEvent", "val", "TriggerEventListener", "val", "SensorAdditionalInfo", "val", "onSensorAdditionalInfo", "val", "TYPE_ACCELEROMETER", "val", "TYPE_MAGNETIC_FIELD", "val", "TYPE_GYROSCOPE", "val", "TYPE_PRESSURE", "val", "TYPE_PROXIMITY", "val", "TYPE_GRAVITY", "val", "TYPE_LINEAR_ACCELERATION", "val", "TYPE_ROTATION_VECTOR", "val", "TYPE_RELATIVE_HUMIDITY", "val", "TYPE_AMBIENT_TEMPERATURE", "val", "TYPE_MAGNETIC_FIELD_UNCALIBRATED", "val", "TYPE_GAME_ROTATION_VECTOR", "val", "TYPE_GYROSCOPE_UNCALIBRATED", "val", "TYPE_SIGNIFICANT_MOTION", "val", "TYPE_STEP_COUNTER", "val", "TYPE_GEOMAGNETIC_ROTATION_VECTOR", "val", "TYPE_HEART_RATE", "val", "TYPE_POSE_6DOF", "val", "TYPE_STATIONARY_DETECT", "val", "TYPE_MOTION_DETECT", "val", "TYPE_HEART_BEAT", "val", "TYPE_LOW_LATENCY_OFFBODY_DETECT", "val", "TYPE_ACCELEROMETER_UNCALIBRATED", "val", "TYPE_HINGE_ANGLE", "val", "TYPE_HEAD_TRACKER", "val", "SENSOR_DELAY_NORMAL", "val", "SENSOR_DELAY_UI", "val", "SENSOR_DELAY_GAME", "val", "SENSOR_DELAY_FASTEST", "val", "SENSOR_STATUS_ACCURACY_HIGH", "val", "SENSOR_STATUS_ACCURACY_MEDIUM", "val", "SENSOR_STATUS_ACCURACY_LOW", "val", "SENSOR_STATUS_UNRELIABLE", "val", "SENSOR_STATUS_NO_CONTACT", "val", "getVendor", "val", "getMaximumRange", "val", "getPower", "val", "getMinDelay", "val", "getFifoReservedEventCount", "val", "getFifoMaxEventCount", "val", "getStringType", "val", "getReportingMode", "val", "isWakeUpSensor", "val", "isDynamicSensor", "val", "getHighestDirectReportRateLevel", "val", "isAdditionalInfoSupported", "val", "REPORTING_MODE_CONTINUOUS", "val", "REPORTING_MODE_ON_CHANGE", "val", "REPORTING_MODE_ONE_SHOT", "val", "REPORTING_MODE_SPECIAL_TRIGGER", "val", "GRAVITY_EARTH", "val", "STANDARD_GRAVITY", "val", "val", "val", "val", "true"),
            keywords("val a0: SensorManager = x; val a1: Sensor = x; val a2: SensorEvent = x; val a3: SensorEventListener = x; val a4: SensorListener = x; val a5: StepDetector = x; val a6: registerListener = x; val a7: unregisterListener = x; val a8: TYPE_LIGHT = x; val a9: getResolution = x; val a10: getDefaultSensor = x; val a11: getSensorList = x; val a12: getDynamicSensorList = x; val a13: registerDynamicSensorCallback = x; val a14: unregisterDynamicSensorCallback = x; val a15: DynamicSensorCallback = x; val a16: onDynamicSensorConnected = x; val a17: onDynamicSensorDisconnected = x; val a18: createDirectChannel = x; val a19: configureDirectReport = x; val a20: SensorDirectChannel = x; val a21: onSensorChanged = x; val a22: onAccuracyChanged = x; val a23: onFlushCompleted = x; val a24: requestTriggerSensor = x; val a25: cancelTriggerSensor = x; val a26: TriggerEvent = x; val a27: TriggerEventListener = x; val a28: SensorAdditionalInfo = x; val a29: onSensorAdditionalInfo = x; val a30: TYPE_ACCELEROMETER = x; val a31: TYPE_MAGNETIC_FIELD = x; val a32: TYPE_GYROSCOPE = x; val a33: TYPE_PRESSURE = x; val a34: TYPE_PROXIMITY = x; val a35: TYPE_GRAVITY = x; val a36: TYPE_LINEAR_ACCELERATION = x; val a37: TYPE_ROTATION_VECTOR = x; val a38: TYPE_RELATIVE_HUMIDITY = x; val a39: TYPE_AMBIENT_TEMPERATURE = x; val a40: TYPE_MAGNETIC_FIELD_UNCALIBRATED = x; val a41: TYPE_GAME_ROTATION_VECTOR = x; val a42: TYPE_GYROSCOPE_UNCALIBRATED = x; val a43: TYPE_SIGNIFICANT_MOTION = x; val a44: TYPE_STEP_COUNTER = x; val a45: TYPE_GEOMAGNETIC_ROTATION_VECTOR = x; val a46: TYPE_HEART_RATE = x; val a47: TYPE_POSE_6DOF = x; val a48: TYPE_STATIONARY_DETECT = x; val a49: TYPE_MOTION_DETECT = x; val a50: TYPE_HEART_BEAT = x; val a51: TYPE_LOW_LATENCY_OFFBODY_DETECT = x; val a52: TYPE_ACCELEROMETER_UNCALIBRATED = x; val a53: TYPE_HINGE_ANGLE = x; val a54: TYPE_HEAD_TRACKER = x; val a55: SENSOR_DELAY_NORMAL = x; val a56: SENSOR_DELAY_UI = x; val a57: SENSOR_DELAY_GAME = x; val a58: SENSOR_DELAY_FASTEST = x; val a59: SENSOR_STATUS_ACCURACY_HIGH = x; val a60: SENSOR_STATUS_ACCURACY_MEDIUM = x; val a61: SENSOR_STATUS_ACCURACY_LOW = x; val a62: SENSOR_STATUS_UNRELIABLE = x; val a63: SENSOR_STATUS_NO_CONTACT = x; val a64: getVendor = x; val a65: getMaximumRange = x; val a66: getPower = x; val a67: getMinDelay = x; val a68: getFifoReservedEventCount = x; val a69: getFifoMaxEventCount = x; val a70: getStringType = x; val a71: getReportingMode = x; val a72: isWakeUpSensor = x; val a73: isDynamicSensor = x; val a74: getHighestDirectReportRateLevel = x; val a75: isAdditionalInfoSupported = x; val a76: REPORTING_MODE_CONTINUOUS = x; val a77: REPORTING_MODE_ON_CHANGE = x; val a78: REPORTING_MODE_ONE_SHOT = x; val a79: REPORTING_MODE_SPECIAL_TRIGGER = x; val a80: GRAVITY_EARTH = x; val a81: STANDARD_GRAVITY = x; val a82: sensorManager = x; val a83: android = x; val a84: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: SensorManager = x; val a1: Sensor = x; val a2: SensorEvent = x; val a3: SensorEventListener = x; val a4: SensorListener = x; val a5: StepDetector = x; val a6: registerListener = x; val a7: unregisterListener = x; val a8: TYPE_LIGHT = x; val a9: getResolution = x; val a10: getDefaultSensor = x; val a11: getSensorList = x; val a12: getDynamicSensorList = x; val a13: registerDynamicSensorCallback = x; val a14: unregisterDynamicSensorCallback = x; val a15: DynamicSensorCallback = x; val a16: onDynamicSensorConnected = x; val a17: onDynamicSensorDisconnected = x; val a18: createDirectChannel = x; val a19: configureDirectReport = x; val a20: SensorDirectChannel = x; val a21: onSensorChanged = x; val a22: onAccuracyChanged = x; val a23: onFlushCompleted = x; val a24: requestTriggerSensor = x; val a25: cancelTriggerSensor = x; val a26: TriggerEvent = x; val a27: TriggerEventListener = x; val a28: SensorAdditionalInfo = x; val a29: onSensorAdditionalInfo = x; val a30: TYPE_ACCELEROMETER = x; val a31: TYPE_MAGNETIC_FIELD = x; val a32: TYPE_GYROSCOPE = x; val a33: TYPE_PRESSURE = x; val a34: TYPE_PROXIMITY = x; val a35: TYPE_GRAVITY = x; val a36: TYPE_LINEAR_ACCELERATION = x; val a37: TYPE_ROTATION_VECTOR = x; val a38: TYPE_RELATIVE_HUMIDITY = x; val a39: TYPE_AMBIENT_TEMPERATURE = x; val a40: TYPE_MAGNETIC_FIELD_UNCALIBRATED = x; val a41: TYPE_GAME_ROTATION_VECTOR = x; val a42: TYPE_GYROSCOPE_UNCALIBRATED = x; val a43: TYPE_SIGNIFICANT_MOTION = x; val a44: TYPE_STEP_COUNTER = x; val a45: TYPE_GEOMAGNETIC_ROTATION_VECTOR = x; val a46: TYPE_HEART_RATE = x; val a47: TYPE_POSE_6DOF = x; val a48: TYPE_STATIONARY_DETECT = x; val a49: TYPE_MOTION_DETECT = x; val a50: TYPE_HEART_BEAT = x; val a51: TYPE_LOW_LATENCY_OFFBODY_DETECT = x; val a52: TYPE_ACCELEROMETER_UNCALIBRATED = x; val a53: TYPE_HINGE_ANGLE = x; val a54: TYPE_HEAD_TRACKER = x; val a55: SENSOR_DELAY_NORMAL = x; val a56: SENSOR_DELAY_UI = x; val a57: SENSOR_DELAY_GAME = x; val a58: SENSOR_DELAY_FASTEST = x; val a59: SENSOR_STATUS_ACCURACY_HIGH = x; val a60: SENSOR_STATUS_ACCURACY_MEDIUM = x; val a61: SENSOR_STATUS_ACCURACY_LOW = x; val a62: SENSOR_STATUS_UNRELIABLE = x; val a63: SENSOR_STATUS_NO_CONTACT = x; val a64: getVendor = x; val a65: getMaximumRange = x; val a66: getPower = x; val a67: getMinDelay = x; val a68: getFifoReservedEventCount = x; val a69: getFifoMaxEventCount = x; val a70: getStringType = x; val a71: getReportingMode = x; val a72: isWakeUpSensor = x; val a73: isDynamicSensor = x; val a74: getHighestDirectReportRateLevel = x; val a75: isAdditionalInfoSupported = x; val a76: REPORTING_MODE_CONTINUOUS = x; val a77: REPORTING_MODE_ON_CHANGE = x; val a78: REPORTING_MODE_ONE_SHOT = x; val a79: REPORTING_MODE_SPECIAL_TRIGGER = x; val a80: GRAVITY_EARTH = x; val a81: STANDARD_GRAVITY = x; val a82: sensorManager = x; val a83: android = x; val a84: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "values", "val", "val", "val", "val", "val", "isValid", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "getOrientation", "val", "val", "val", "val", "val", "getAltitude", "val", "getPressure", "val", "AXIS_X", "val", "AXIS_Y", "val", "AXIS_Z", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: onTrigger = x; val a1: RATE_STOP = x; val a2: RATE_NORMAL = x; val a3: RATE_FAST = x; val a4: RATE_VERY_FAST = x; val a5: MEMORY_FILE = x; val a6: HARDWARE_BUFFER = x; val a7: sensorManager = x; val a8: sensor = x; val a9: getSensor = x; val a10: flush = x; val a11: accuracy = x; val a12: timestamp = x; val a13: values = x; val a14: getName = x; val a15: getType = x; val a16: getId = x; val a17: close = x; val a18: isValid = x; val a19: android = x; val a20: androidx = x; val a21: hardware = x; val a22: getEventCount = x; val a23: getMaxDelay = x; val a24: TYPE_ALL = x; val a25: TYPE_TEMPERATURE = x; val a26: TYPE_ORIENTATION = x; val a27: MAGNETIC_FIELD_EARTH_MAX = x; val a28: MAGNETIC_FIELD_EARTH_MIN = x; val a29: GRAVITY_SUN = x; val a30: GRAVITY_MOON = x; val a31: getOrientation = x; val a32: getRotationMatrix = x; val a33: remapCoordinateSystem = x; val a34: getAngleChange = x; val a35: getInclination = x; val a36: getAltitude = x; val a37: getPressure = x; val a38: AXIS_X = x; val a39: AXIS_Y = x; val a40: AXIS_Z = x; val a41: getValues = x; val a42: getSensorName = x; val a43: isSupported = x; val a44: register = x; val a45: unregister = x; val a46: listener = x; val a47: callback = x; val a48: event = x; val a49: trigger = x; val a50: direct = x; val a51: channel = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: onTrigger = x; val a1: RATE_STOP = x; val a2: RATE_NORMAL = x; val a3: RATE_FAST = x; val a4: RATE_VERY_FAST = x; val a5: MEMORY_FILE = x; val a6: HARDWARE_BUFFER = x; val a7: sensorManager = x; val a8: sensor = x; val a9: getSensor = x; val a10: flush = x; val a11: accuracy = x; val a12: timestamp = x; val a13: values = x; val a14: getName = x; val a15: getType = x; val a16: getId = x; val a17: close = x; val a18: isValid = x; val a19: android = x; val a20: androidx = x; val a21: hardware = x; val a22: getEventCount = x; val a23: getMaxDelay = x; val a24: TYPE_ALL = x; val a25: TYPE_TEMPERATURE = x; val a26: TYPE_ORIENTATION = x; val a27: MAGNETIC_FIELD_EARTH_MAX = x; val a28: MAGNETIC_FIELD_EARTH_MIN = x; val a29: GRAVITY_SUN = x; val a30: GRAVITY_MOON = x; val a31: getOrientation = x; val a32: getRotationMatrix = x; val a33: remapCoordinateSystem = x; val a34: getAngleChange = x; val a35: getInclination = x; val a36: getAltitude = x; val a37: getPressure = x; val a38: AXIS_X = x; val a39: AXIS_Y = x; val a40: AXIS_Z = x; val a41: getValues = x; val a42: getSensorName = x; val a43: isSupported = x; val a44: register = x; val a45: unregister = x; val a46: listener = x; val a47: callback = x; val a48: event = x; val a49: trigger = x; val a50: direct = x; val a51: channel = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("SensorManager", "null", "Sensor", "null", "SensorEvent", "null", "SensorEventListener", "null", "SensorListener", "null", "StepDetector", "null", "registerListener", "null", "unregisterListener", "null", "TYPE_LIGHT", "null", "getResolution", "null", "getDefaultSensor", "null", "getSensorList", "null", "getDynamicSensorList", "null", "registerDynamicSensorCallback", "null", "unregisterDynamicSensorCallback", "null", "DynamicSensorCallback", "null", "onDynamicSensorConnected", "null", "onDynamicSensorDisconnected", "null", "createDirectChannel", "null", "configureDirectReport", "null", "SensorDirectChannel", "null", "onSensorChanged", "null", "onAccuracyChanged", "null", "onFlushCompleted", "null", "requestTriggerSensor", "null", "cancelTriggerSensor", "null", "TriggerEvent", "null", "TriggerEventListener", "null", "SensorAdditionalInfo", "null", "onSensorAdditionalInfo", "null", "TYPE_ACCELEROMETER", "null", "TYPE_MAGNETIC_FIELD", "null", "TYPE_GYROSCOPE", "null", "TYPE_PRESSURE", "null", "TYPE_PROXIMITY", "null", "TYPE_GRAVITY", "null", "TYPE_LINEAR_ACCELERATION", "null", "TYPE_ROTATION_VECTOR", "null", "TYPE_RELATIVE_HUMIDITY", "null", "TYPE_AMBIENT_TEMPERATURE", "null", "TYPE_MAGNETIC_FIELD_UNCALIBRATED", "null", "TYPE_GAME_ROTATION_VECTOR", "null", "TYPE_GYROSCOPE_UNCALIBRATED", "null", "TYPE_SIGNIFICANT_MOTION", "null", "TYPE_STEP_COUNTER", "null", "TYPE_GEOMAGNETIC_ROTATION_VECTOR", "null", "TYPE_HEART_RATE", "null", "TYPE_POSE_6DOF", "null", "TYPE_STATIONARY_DETECT", "null", "TYPE_MOTION_DETECT", "null", "TYPE_HEART_BEAT", "null", "TYPE_LOW_LATENCY_OFFBODY_DETECT", "null", "TYPE_ACCELEROMETER_UNCALIBRATED", "null", "TYPE_HINGE_ANGLE", "null", "TYPE_HEAD_TRACKER", "null", "SENSOR_DELAY_NORMAL", "null", "SENSOR_DELAY_UI", "null", "SENSOR_DELAY_GAME", "null", "SENSOR_DELAY_FASTEST", "null", "SENSOR_STATUS_ACCURACY_HIGH", "null", "SENSOR_STATUS_ACCURACY_MEDIUM", "null", "SENSOR_STATUS_ACCURACY_LOW", "null", "SENSOR_STATUS_UNRELIABLE", "null", "SENSOR_STATUS_NO_CONTACT", "null", "getVendor", "null", "getMaximumRange", "null", "getPower", "null", "getMinDelay", "null", "getFifoReservedEventCount", "null", "getFifoMaxEventCount", "null", "getStringType", "null", "getReportingMode", "null", "isWakeUpSensor", "null", "isDynamicSensor", "null", "getHighestDirectReportRateLevel", "null", "isAdditionalInfoSupported", "null", "REPORTING_MODE_CONTINUOUS", "null", "REPORTING_MODE_ON_CHANGE", "null", "REPORTING_MODE_ONE_SHOT", "null", "REPORTING_MODE_SPECIAL_TRIGGER", "null", "GRAVITY_EARTH", "null", "STANDARD_GRAVITY", "null", "null", "null", "null", "boolean", "true"),
            keywords("SensorManager a0 = null; Sensor a1 = null; SensorEvent a2 = null; SensorEventListener a3 = null; SensorListener a4 = null; StepDetector a5 = null; registerListener a6 = null; unregisterListener a7 = null; TYPE_LIGHT a8 = null; getResolution a9 = null; getDefaultSensor a10 = null; getSensorList a11 = null; getDynamicSensorList a12 = null; registerDynamicSensorCallback a13 = null; unregisterDynamicSensorCallback a14 = null; DynamicSensorCallback a15 = null; onDynamicSensorConnected a16 = null; onDynamicSensorDisconnected a17 = null; createDirectChannel a18 = null; configureDirectReport a19 = null; SensorDirectChannel a20 = null; onSensorChanged a21 = null; onAccuracyChanged a22 = null; onFlushCompleted a23 = null; requestTriggerSensor a24 = null; cancelTriggerSensor a25 = null; TriggerEvent a26 = null; TriggerEventListener a27 = null; SensorAdditionalInfo a28 = null; onSensorAdditionalInfo a29 = null; TYPE_ACCELEROMETER a30 = null; TYPE_MAGNETIC_FIELD a31 = null; TYPE_GYROSCOPE a32 = null; TYPE_PRESSURE a33 = null; TYPE_PROXIMITY a34 = null; TYPE_GRAVITY a35 = null; TYPE_LINEAR_ACCELERATION a36 = null; TYPE_ROTATION_VECTOR a37 = null; TYPE_RELATIVE_HUMIDITY a38 = null; TYPE_AMBIENT_TEMPERATURE a39 = null; TYPE_MAGNETIC_FIELD_UNCALIBRATED a40 = null; TYPE_GAME_ROTATION_VECTOR a41 = null; TYPE_GYROSCOPE_UNCALIBRATED a42 = null; TYPE_SIGNIFICANT_MOTION a43 = null; TYPE_STEP_COUNTER a44 = null; TYPE_GEOMAGNETIC_ROTATION_VECTOR a45 = null; TYPE_HEART_RATE a46 = null; TYPE_POSE_6DOF a47 = null; TYPE_STATIONARY_DETECT a48 = null; TYPE_MOTION_DETECT a49 = null; TYPE_HEART_BEAT a50 = null; TYPE_LOW_LATENCY_OFFBODY_DETECT a51 = null; TYPE_ACCELEROMETER_UNCALIBRATED a52 = null; TYPE_HINGE_ANGLE a53 = null; TYPE_HEAD_TRACKER a54 = null; SENSOR_DELAY_NORMAL a55 = null; SENSOR_DELAY_UI a56 = null; SENSOR_DELAY_GAME a57 = null; SENSOR_DELAY_FASTEST a58 = null; SENSOR_STATUS_ACCURACY_HIGH a59 = null; SENSOR_STATUS_ACCURACY_MEDIUM a60 = null; SENSOR_STATUS_ACCURACY_LOW a61 = null; SENSOR_STATUS_UNRELIABLE a62 = null; SENSOR_STATUS_NO_CONTACT a63 = null; getVendor a64 = null; getMaximumRange a65 = null; getPower a66 = null; getMinDelay a67 = null; getFifoReservedEventCount a68 = null; getFifoMaxEventCount a69 = null; getStringType a70 = null; getReportingMode a71 = null; isWakeUpSensor a72 = null; isDynamicSensor a73 = null; getHighestDirectReportRateLevel a74 = null; isAdditionalInfoSupported a75 = null; REPORTING_MODE_CONTINUOUS a76 = null; REPORTING_MODE_ON_CHANGE a77 = null; REPORTING_MODE_ONE_SHOT a78 = null; REPORTING_MODE_SPECIAL_TRIGGER a79 = null; GRAVITY_EARTH a80 = null; STANDARD_GRAVITY a81 = null; sensorManager a82 = null; android a83 = null; androidx a84 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("SensorManager a0 = null; Sensor a1 = null; SensorEvent a2 = null; SensorEventListener a3 = null; SensorListener a4 = null; StepDetector a5 = null; registerListener a6 = null; unregisterListener a7 = null; TYPE_LIGHT a8 = null; getResolution a9 = null; getDefaultSensor a10 = null; getSensorList a11 = null; getDynamicSensorList a12 = null; registerDynamicSensorCallback a13 = null; unregisterDynamicSensorCallback a14 = null; DynamicSensorCallback a15 = null; onDynamicSensorConnected a16 = null; onDynamicSensorDisconnected a17 = null; createDirectChannel a18 = null; configureDirectReport a19 = null; SensorDirectChannel a20 = null; onSensorChanged a21 = null; onAccuracyChanged a22 = null; onFlushCompleted a23 = null; requestTriggerSensor a24 = null; cancelTriggerSensor a25 = null; TriggerEvent a26 = null; TriggerEventListener a27 = null; SensorAdditionalInfo a28 = null; onSensorAdditionalInfo a29 = null; TYPE_ACCELEROMETER a30 = null; TYPE_MAGNETIC_FIELD a31 = null; TYPE_GYROSCOPE a32 = null; TYPE_PRESSURE a33 = null; TYPE_PROXIMITY a34 = null; TYPE_GRAVITY a35 = null; TYPE_LINEAR_ACCELERATION a36 = null; TYPE_ROTATION_VECTOR a37 = null; TYPE_RELATIVE_HUMIDITY a38 = null; TYPE_AMBIENT_TEMPERATURE a39 = null; TYPE_MAGNETIC_FIELD_UNCALIBRATED a40 = null; TYPE_GAME_ROTATION_VECTOR a41 = null; TYPE_GYROSCOPE_UNCALIBRATED a42 = null; TYPE_SIGNIFICANT_MOTION a43 = null; TYPE_STEP_COUNTER a44 = null; TYPE_GEOMAGNETIC_ROTATION_VECTOR a45 = null; TYPE_HEART_RATE a46 = null; TYPE_POSE_6DOF a47 = null; TYPE_STATIONARY_DETECT a48 = null; TYPE_MOTION_DETECT a49 = null; TYPE_HEART_BEAT a50 = null; TYPE_LOW_LATENCY_OFFBODY_DETECT a51 = null; TYPE_ACCELEROMETER_UNCALIBRATED a52 = null; TYPE_HINGE_ANGLE a53 = null; TYPE_HEAD_TRACKER a54 = null; SENSOR_DELAY_NORMAL a55 = null; SENSOR_DELAY_UI a56 = null; SENSOR_DELAY_GAME a57 = null; SENSOR_DELAY_FASTEST a58 = null; SENSOR_STATUS_ACCURACY_HIGH a59 = null; SENSOR_STATUS_ACCURACY_MEDIUM a60 = null; SENSOR_STATUS_ACCURACY_LOW a61 = null; SENSOR_STATUS_UNRELIABLE a62 = null; SENSOR_STATUS_NO_CONTACT a63 = null; getVendor a64 = null; getMaximumRange a65 = null; getPower a66 = null; getMinDelay a67 = null; getFifoReservedEventCount a68 = null; getFifoMaxEventCount a69 = null; getStringType a70 = null; getReportingMode a71 = null; isWakeUpSensor a72 = null; isDynamicSensor a73 = null; getHighestDirectReportRateLevel a74 = null; isAdditionalInfoSupported a75 = null; REPORTING_MODE_CONTINUOUS a76 = null; REPORTING_MODE_ON_CHANGE a77 = null; REPORTING_MODE_ONE_SHOT a78 = null; REPORTING_MODE_SPECIAL_TRIGGER a79 = null; GRAVITY_EARTH a80 = null; STANDARD_GRAVITY a81 = null; sensorManager a82 = null; android a83 = null; androidx a84 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "isValid", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "getOrientation", "null", "null", "null", "null", "null", "getAltitude", "null", "getPressure", "null", "AXIS_X", "null", "AXIS_Y", "null", "AXIS_Z", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("onTrigger a0 = null; RATE_STOP a1 = null; RATE_NORMAL a2 = null; RATE_FAST a3 = null; RATE_VERY_FAST a4 = null; MEMORY_FILE a5 = null; HARDWARE_BUFFER a6 = null; sensorManager a7 = null; sensor a8 = null; getSensor a9 = null; flush a10 = null; accuracy a11 = null; timestamp a12 = null; values a13 = null; getName a14 = null; getType a15 = null; getId a16 = null; close a17 = null; isValid a18 = null; android a19 = null; androidx a20 = null; hardware a21 = null; getEventCount a22 = null; getMaxDelay a23 = null; TYPE_ALL a24 = null; TYPE_TEMPERATURE a25 = null; TYPE_ORIENTATION a26 = null; MAGNETIC_FIELD_EARTH_MAX a27 = null; MAGNETIC_FIELD_EARTH_MIN a28 = null; GRAVITY_SUN a29 = null; GRAVITY_MOON a30 = null; getOrientation a31 = null; getRotationMatrix a32 = null; remapCoordinateSystem a33 = null; getAngleChange a34 = null; getInclination a35 = null; getAltitude a36 = null; getPressure a37 = null; AXIS_X a38 = null; AXIS_Y a39 = null; AXIS_Z a40 = null; getValues a41 = null; getSensorName a42 = null; isSupported a43 = null; register a44 = null; unregister a45 = null; listener a46 = null; callback a47 = null; event a48 = null; trigger a49 = null; direct a50 = null; channel a51 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("onTrigger a0 = null; RATE_STOP a1 = null; RATE_NORMAL a2 = null; RATE_FAST a3 = null; RATE_VERY_FAST a4 = null; MEMORY_FILE a5 = null; HARDWARE_BUFFER a6 = null; sensorManager a7 = null; sensor a8 = null; getSensor a9 = null; flush a10 = null; accuracy a11 = null; timestamp a12 = null; values a13 = null; getName a14 = null; getType a15 = null; getId a16 = null; close a17 = null; isValid a18 = null; android a19 = null; androidx a20 = null; hardware a21 = null; getEventCount a22 = null; getMaxDelay a23 = null; TYPE_ALL a24 = null; TYPE_TEMPERATURE a25 = null; TYPE_ORIENTATION a26 = null; MAGNETIC_FIELD_EARTH_MAX a27 = null; MAGNETIC_FIELD_EARTH_MIN a28 = null; GRAVITY_SUN a29 = null; GRAVITY_MOON a30 = null; getOrientation a31 = null; getRotationMatrix a32 = null; remapCoordinateSystem a33 = null; getAngleChange a34 = null; getInclination a35 = null; getAltitude a36 = null; getPressure a37 = null; AXIS_X a38 = null; AXIS_Y a39 = null; AXIS_Z a40 = null; getValues a41 = null; getSensorName a42 = null; isSupported a43 = null; register a44 = null; unregister a45 = null; listener a46 = null; callback a47 = null; event a48 = null; trigger a49 = null; direct a50 = null; channel a51 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "SensorManager", "null", "val", "Sensor", "null", "val", "SensorEvent", "null", "val", "SensorEventListener", "null", "val", "SensorListener", "null", "val", "StepDetector", "null", "val", "registerListener", "null", "val", "unregisterListener", "null", "val", "TYPE_LIGHT", "null", "val", "getResolution", "null", "val", "getDefaultSensor", "null", "val", "getSensorList", "null", "val", "getDynamicSensorList", "null", "val", "registerDynamicSensorCallback", "null", "val", "unregisterDynamicSensorCallback", "null", "val", "DynamicSensorCallback", "null", "val", "onDynamicSensorConnected", "null", "val", "onDynamicSensorDisconnected", "null", "val", "createDirectChannel", "null", "val", "configureDirectReport", "null", "val", "SensorDirectChannel", "null", "val", "onSensorChanged", "null", "val", "onAccuracyChanged", "null", "val", "onFlushCompleted", "null", "val", "requestTriggerSensor", "null", "val", "cancelTriggerSensor", "null", "val", "TriggerEvent", "null", "val", "TriggerEventListener", "null", "val", "SensorAdditionalInfo", "null", "val", "onSensorAdditionalInfo", "null", "val", "TYPE_ACCELEROMETER", "null", "val", "TYPE_MAGNETIC_FIELD", "null", "val", "TYPE_GYROSCOPE", "null", "val", "TYPE_PRESSURE", "null", "val", "TYPE_PROXIMITY", "null", "val", "TYPE_GRAVITY", "null", "val", "TYPE_LINEAR_ACCELERATION", "null", "val", "TYPE_ROTATION_VECTOR", "null", "val", "TYPE_RELATIVE_HUMIDITY", "null", "val", "TYPE_AMBIENT_TEMPERATURE", "null", "val", "TYPE_MAGNETIC_FIELD_UNCALIBRATED", "null", "val", "TYPE_GAME_ROTATION_VECTOR", "null", "val", "TYPE_GYROSCOPE_UNCALIBRATED", "null", "val", "TYPE_SIGNIFICANT_MOTION", "null", "val", "TYPE_STEP_COUNTER", "null", "val", "TYPE_GEOMAGNETIC_ROTATION_VECTOR", "null", "val", "TYPE_HEART_RATE", "null", "val", "TYPE_POSE_6DOF", "null", "val", "TYPE_STATIONARY_DETECT", "null", "val", "TYPE_MOTION_DETECT", "null", "val", "TYPE_HEART_BEAT", "null", "val", "TYPE_LOW_LATENCY_OFFBODY_DETECT", "null", "val", "TYPE_ACCELEROMETER_UNCALIBRATED", "null", "val", "TYPE_HINGE_ANGLE", "null", "val", "TYPE_HEAD_TRACKER", "null", "val", "SENSOR_DELAY_NORMAL", "null", "val", "SENSOR_DELAY_UI", "null", "val", "SENSOR_DELAY_GAME", "null", "val", "SENSOR_DELAY_FASTEST", "null", "val", "SENSOR_STATUS_ACCURACY_HIGH", "null", "val", "SENSOR_STATUS_ACCURACY_MEDIUM", "null", "val", "SENSOR_STATUS_ACCURACY_LOW", "null", "val", "SENSOR_STATUS_UNRELIABLE", "null", "val", "SENSOR_STATUS_NO_CONTACT", "null", "val", "getVendor", "null", "val", "getMaximumRange", "null", "val", "getPower", "null", "val", "getMinDelay", "null", "val", "getFifoReservedEventCount", "null", "val", "getFifoMaxEventCount", "null", "val", "getStringType", "null", "val", "getReportingMode", "null", "val", "isWakeUpSensor", "null", "val", "isDynamicSensor", "null", "val", "getHighestDirectReportRateLevel", "null", "val", "isAdditionalInfoSupported", "null", "val", "REPORTING_MODE_CONTINUOUS", "null", "val", "REPORTING_MODE_ON_CHANGE", "null", "val", "REPORTING_MODE_ONE_SHOT", "null", "val", "REPORTING_MODE_SPECIAL_TRIGGER", "null", "val", "GRAVITY_EARTH", "null", "val", "STANDARD_GRAVITY", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: SensorManager = null; val a1: Sensor = null; val a2: SensorEvent = null; val a3: SensorEventListener = null; val a4: SensorListener = null; val a5: StepDetector = null; val a6: registerListener = null; val a7: unregisterListener = null; val a8: TYPE_LIGHT = null; val a9: getResolution = null; val a10: getDefaultSensor = null; val a11: getSensorList = null; val a12: getDynamicSensorList = null; val a13: registerDynamicSensorCallback = null; val a14: unregisterDynamicSensorCallback = null; val a15: DynamicSensorCallback = null; val a16: onDynamicSensorConnected = null; val a17: onDynamicSensorDisconnected = null; val a18: createDirectChannel = null; val a19: configureDirectReport = null; val a20: SensorDirectChannel = null; val a21: onSensorChanged = null; val a22: onAccuracyChanged = null; val a23: onFlushCompleted = null; val a24: requestTriggerSensor = null; val a25: cancelTriggerSensor = null; val a26: TriggerEvent = null; val a27: TriggerEventListener = null; val a28: SensorAdditionalInfo = null; val a29: onSensorAdditionalInfo = null; val a30: TYPE_ACCELEROMETER = null; val a31: TYPE_MAGNETIC_FIELD = null; val a32: TYPE_GYROSCOPE = null; val a33: TYPE_PRESSURE = null; val a34: TYPE_PROXIMITY = null; val a35: TYPE_GRAVITY = null; val a36: TYPE_LINEAR_ACCELERATION = null; val a37: TYPE_ROTATION_VECTOR = null; val a38: TYPE_RELATIVE_HUMIDITY = null; val a39: TYPE_AMBIENT_TEMPERATURE = null; val a40: TYPE_MAGNETIC_FIELD_UNCALIBRATED = null; val a41: TYPE_GAME_ROTATION_VECTOR = null; val a42: TYPE_GYROSCOPE_UNCALIBRATED = null; val a43: TYPE_SIGNIFICANT_MOTION = null; val a44: TYPE_STEP_COUNTER = null; val a45: TYPE_GEOMAGNETIC_ROTATION_VECTOR = null; val a46: TYPE_HEART_RATE = null; val a47: TYPE_POSE_6DOF = null; val a48: TYPE_STATIONARY_DETECT = null; val a49: TYPE_MOTION_DETECT = null; val a50: TYPE_HEART_BEAT = null; val a51: TYPE_LOW_LATENCY_OFFBODY_DETECT = null; val a52: TYPE_ACCELEROMETER_UNCALIBRATED = null; val a53: TYPE_HINGE_ANGLE = null; val a54: TYPE_HEAD_TRACKER = null; val a55: SENSOR_DELAY_NORMAL = null; val a56: SENSOR_DELAY_UI = null; val a57: SENSOR_DELAY_GAME = null; val a58: SENSOR_DELAY_FASTEST = null; val a59: SENSOR_STATUS_ACCURACY_HIGH = null; val a60: SENSOR_STATUS_ACCURACY_MEDIUM = null; val a61: SENSOR_STATUS_ACCURACY_LOW = null; val a62: SENSOR_STATUS_UNRELIABLE = null; val a63: SENSOR_STATUS_NO_CONTACT = null; val a64: getVendor = null; val a65: getMaximumRange = null; val a66: getPower = null; val a67: getMinDelay = null; val a68: getFifoReservedEventCount = null; val a69: getFifoMaxEventCount = null; val a70: getStringType = null; val a71: getReportingMode = null; val a72: isWakeUpSensor = null; val a73: isDynamicSensor = null; val a74: getHighestDirectReportRateLevel = null; val a75: isAdditionalInfoSupported = null; val a76: REPORTING_MODE_CONTINUOUS = null; val a77: REPORTING_MODE_ON_CHANGE = null; val a78: REPORTING_MODE_ONE_SHOT = null; val a79: REPORTING_MODE_SPECIAL_TRIGGER = null; val a80: GRAVITY_EARTH = null; val a81: STANDARD_GRAVITY = null; val a82: sensorManager = null; val a83: android = null; val a84: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: SensorManager = null; val a1: Sensor = null; val a2: SensorEvent = null; val a3: SensorEventListener = null; val a4: SensorListener = null; val a5: StepDetector = null; val a6: registerListener = null; val a7: unregisterListener = null; val a8: TYPE_LIGHT = null; val a9: getResolution = null; val a10: getDefaultSensor = null; val a11: getSensorList = null; val a12: getDynamicSensorList = null; val a13: registerDynamicSensorCallback = null; val a14: unregisterDynamicSensorCallback = null; val a15: DynamicSensorCallback = null; val a16: onDynamicSensorConnected = null; val a17: onDynamicSensorDisconnected = null; val a18: createDirectChannel = null; val a19: configureDirectReport = null; val a20: SensorDirectChannel = null; val a21: onSensorChanged = null; val a22: onAccuracyChanged = null; val a23: onFlushCompleted = null; val a24: requestTriggerSensor = null; val a25: cancelTriggerSensor = null; val a26: TriggerEvent = null; val a27: TriggerEventListener = null; val a28: SensorAdditionalInfo = null; val a29: onSensorAdditionalInfo = null; val a30: TYPE_ACCELEROMETER = null; val a31: TYPE_MAGNETIC_FIELD = null; val a32: TYPE_GYROSCOPE = null; val a33: TYPE_PRESSURE = null; val a34: TYPE_PROXIMITY = null; val a35: TYPE_GRAVITY = null; val a36: TYPE_LINEAR_ACCELERATION = null; val a37: TYPE_ROTATION_VECTOR = null; val a38: TYPE_RELATIVE_HUMIDITY = null; val a39: TYPE_AMBIENT_TEMPERATURE = null; val a40: TYPE_MAGNETIC_FIELD_UNCALIBRATED = null; val a41: TYPE_GAME_ROTATION_VECTOR = null; val a42: TYPE_GYROSCOPE_UNCALIBRATED = null; val a43: TYPE_SIGNIFICANT_MOTION = null; val a44: TYPE_STEP_COUNTER = null; val a45: TYPE_GEOMAGNETIC_ROTATION_VECTOR = null; val a46: TYPE_HEART_RATE = null; val a47: TYPE_POSE_6DOF = null; val a48: TYPE_STATIONARY_DETECT = null; val a49: TYPE_MOTION_DETECT = null; val a50: TYPE_HEART_BEAT = null; val a51: TYPE_LOW_LATENCY_OFFBODY_DETECT = null; val a52: TYPE_ACCELEROMETER_UNCALIBRATED = null; val a53: TYPE_HINGE_ANGLE = null; val a54: TYPE_HEAD_TRACKER = null; val a55: SENSOR_DELAY_NORMAL = null; val a56: SENSOR_DELAY_UI = null; val a57: SENSOR_DELAY_GAME = null; val a58: SENSOR_DELAY_FASTEST = null; val a59: SENSOR_STATUS_ACCURACY_HIGH = null; val a60: SENSOR_STATUS_ACCURACY_MEDIUM = null; val a61: SENSOR_STATUS_ACCURACY_LOW = null; val a62: SENSOR_STATUS_UNRELIABLE = null; val a63: SENSOR_STATUS_NO_CONTACT = null; val a64: getVendor = null; val a65: getMaximumRange = null; val a66: getPower = null; val a67: getMinDelay = null; val a68: getFifoReservedEventCount = null; val a69: getFifoMaxEventCount = null; val a70: getStringType = null; val a71: getReportingMode = null; val a72: isWakeUpSensor = null; val a73: isDynamicSensor = null; val a74: getHighestDirectReportRateLevel = null; val a75: isAdditionalInfoSupported = null; val a76: REPORTING_MODE_CONTINUOUS = null; val a77: REPORTING_MODE_ON_CHANGE = null; val a78: REPORTING_MODE_ONE_SHOT = null; val a79: REPORTING_MODE_SPECIAL_TRIGGER = null; val a80: GRAVITY_EARTH = null; val a81: STANDARD_GRAVITY = null; val a82: sensorManager = null; val a83: android = null; val a84: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "isValid", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "getOrientation", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "getAltitude", "null", "val", "getPressure", "null", "val", "AXIS_X", "null", "val", "AXIS_Y", "null", "val", "AXIS_Z", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: onTrigger = null; val a1: RATE_STOP = null; val a2: RATE_NORMAL = null; val a3: RATE_FAST = null; val a4: RATE_VERY_FAST = null; val a5: MEMORY_FILE = null; val a6: HARDWARE_BUFFER = null; val a7: sensorManager = null; val a8: sensor = null; val a9: getSensor = null; val a10: flush = null; val a11: accuracy = null; val a12: timestamp = null; val a13: values = null; val a14: getName = null; val a15: getType = null; val a16: getId = null; val a17: close = null; val a18: isValid = null; val a19: android = null; val a20: androidx = null; val a21: hardware = null; val a22: getEventCount = null; val a23: getMaxDelay = null; val a24: TYPE_ALL = null; val a25: TYPE_TEMPERATURE = null; val a26: TYPE_ORIENTATION = null; val a27: MAGNETIC_FIELD_EARTH_MAX = null; val a28: MAGNETIC_FIELD_EARTH_MIN = null; val a29: GRAVITY_SUN = null; val a30: GRAVITY_MOON = null; val a31: getOrientation = null; val a32: getRotationMatrix = null; val a33: remapCoordinateSystem = null; val a34: getAngleChange = null; val a35: getInclination = null; val a36: getAltitude = null; val a37: getPressure = null; val a38: AXIS_X = null; val a39: AXIS_Y = null; val a40: AXIS_Z = null; val a41: getValues = null; val a42: getSensorName = null; val a43: isSupported = null; val a44: register = null; val a45: unregister = null; val a46: listener = null; val a47: callback = null; val a48: event = null; val a49: trigger = null; val a50: direct = null; val a51: channel = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: onTrigger = null; val a1: RATE_STOP = null; val a2: RATE_NORMAL = null; val a3: RATE_FAST = null; val a4: RATE_VERY_FAST = null; val a5: MEMORY_FILE = null; val a6: HARDWARE_BUFFER = null; val a7: sensorManager = null; val a8: sensor = null; val a9: getSensor = null; val a10: flush = null; val a11: accuracy = null; val a12: timestamp = null; val a13: values = null; val a14: getName = null; val a15: getType = null; val a16: getId = null; val a17: close = null; val a18: isValid = null; val a19: android = null; val a20: androidx = null; val a21: hardware = null; val a22: getEventCount = null; val a23: getMaxDelay = null; val a24: TYPE_ALL = null; val a25: TYPE_TEMPERATURE = null; val a26: TYPE_ORIENTATION = null; val a27: MAGNETIC_FIELD_EARTH_MAX = null; val a28: MAGNETIC_FIELD_EARTH_MIN = null; val a29: GRAVITY_SUN = null; val a30: GRAVITY_MOON = null; val a31: getOrientation = null; val a32: getRotationMatrix = null; val a33: remapCoordinateSystem = null; val a34: getAngleChange = null; val a35: getInclination = null; val a36: getAltitude = null; val a37: getPressure = null; val a38: AXIS_X = null; val a39: AXIS_Y = null; val a40: AXIS_Z = null; val a41: getValues = null; val a42: getSensorName = null; val a43: isSupported = null; val a44: register = null; val a45: unregister = null; val a46: listener = null; val a47: callback = null; val a48: event = null; val a49: trigger = null; val a50: direct = null; val a51: channel = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun sensordeep443JsSwiftGroovyObjc() {
        // v0.1.443 sensordeep audit: JS onSensorChanged and SensorManager stay plain and window dyes as before, Swift CMMotionManager dyes as before, Groovy onSensorChanged dyes, ObjC CMMotionManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "window", "const", "navigator", "const", "const", "Accelerometer", "const", "Gyroscope", "const", "true"),
            keywords("const a0 = onSensorChanged; const a1 = SensorManager; const a2 = window; const a3 = navigator; const a4 = sensorManager; const a5 = Accelerometer; const a6 = Gyroscope; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = onSensorChanged; const a1 = SensorManager; const a2 = window; const a3 = navigator; const a4 = sensorManager; const a5 = Accelerometer; const a6 = Gyroscope; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "window", "const", "navigator", "const", "const", "Accelerometer", "const", "Gyroscope", "const", "true"),
            keywords("const a0 = onSensorChanged; const a1 = SensorManager; const a2 = window; const a3 = navigator; const a4 = sensorManager; const a5 = Accelerometer; const a6 = Gyroscope; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = onSensorChanged; const a1 = SensorManager; const a2 = window; const a3 = navigator; const a4 = sensorManager; const a5 = Accelerometer; const a6 = Gyroscope; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "window", "let", "navigator", "let", "let", "Accelerometer", "let", "Gyroscope", "const", "boolean", "true"),
            keywords("let a0: onSensorChanged = x; let a1: SensorManager = x; let a2: window = x; let a3: navigator = x; let a4: sensorManager = x; let a5: Accelerometer = x; let a6: Gyroscope = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: onSensorChanged = x; let a1: SensorManager = x; let a2: window = x; let a3: navigator = x; let a4: sensorManager = x; let a5: Accelerometer = x; let a6: Gyroscope = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "window", "let", "navigator", "let", "let", "Accelerometer", "let", "Gyroscope", "const", "boolean", "true"),
            keywords("let a0: onSensorChanged = x; let a1: SensorManager = x; let a2: window = x; let a3: navigator = x; let a4: sensorManager = x; let a5: Accelerometer = x; let a6: Gyroscope = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: onSensorChanged = x; let a1: SensorManager = x; let a2: window = x; let a3: navigator = x; let a4: sensorManager = x; let a5: Accelerometer = x; let a6: Gyroscope = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "CMMotionManager", "var", "CMAccelerometerData", "var", "var", "var", "let", "true"),
            keywords("var a0: CMMotionManager = x; var a1: CMAccelerometerData = x; var a2: onSensorChanged = x; var a3: foundation = x; var a4: sensorManager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CMMotionManager = x; var a1: CMAccelerometerData = x; var a2: onSensorChanged = x; var a3: foundation = x; var a4: sensorManager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "CMMotionManager", "var", "CMAccelerometerData", "var", "var", "var", "let", "true"),
            keywords("var a0: CMMotionManager = x; var a1: CMAccelerometerData = x; var a2: onSensorChanged = x; var a3: foundation = x; var a4: sensorManager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CMMotionManager = x; var a1: CMAccelerometerData = x; var a2: onSensorChanged = x; var a3: foundation = x; var a4: sensorManager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("SensorManager", "null", "Sensor", "null", "SensorEvent", "null", "SensorEventListener", "null", "SensorListener", "null", "StepDetector", "null", "registerListener", "null", "unregisterListener", "null", "TYPE_LIGHT", "null", "getResolution", "null", "getDefaultSensor", "null", "getSensorList", "null", "getDynamicSensorList", "null", "registerDynamicSensorCallback", "null", "unregisterDynamicSensorCallback", "null", "DynamicSensorCallback", "null", "onDynamicSensorConnected", "null", "onDynamicSensorDisconnected", "null", "createDirectChannel", "null", "configureDirectReport", "null", "SensorDirectChannel", "null", "onSensorChanged", "null", "onAccuracyChanged", "null", "onFlushCompleted", "null", "requestTriggerSensor", "null", "cancelTriggerSensor", "null", "TriggerEvent", "null", "TriggerEventListener", "null", "SensorAdditionalInfo", "null", "onSensorAdditionalInfo", "null", "TYPE_ACCELEROMETER", "null", "TYPE_MAGNETIC_FIELD", "null", "TYPE_GYROSCOPE", "null", "TYPE_PRESSURE", "null", "TYPE_PROXIMITY", "null", "TYPE_GRAVITY", "null", "TYPE_LINEAR_ACCELERATION", "null", "TYPE_ROTATION_VECTOR", "null", "TYPE_RELATIVE_HUMIDITY", "null", "TYPE_AMBIENT_TEMPERATURE", "null", "TYPE_MAGNETIC_FIELD_UNCALIBRATED", "null", "TYPE_GAME_ROTATION_VECTOR", "null", "TYPE_GYROSCOPE_UNCALIBRATED", "null", "TYPE_SIGNIFICANT_MOTION", "null", "TYPE_STEP_COUNTER", "null", "TYPE_GEOMAGNETIC_ROTATION_VECTOR", "null", "TYPE_HEART_RATE", "null", "TYPE_POSE_6DOF", "null", "TYPE_STATIONARY_DETECT", "null", "TYPE_MOTION_DETECT", "null", "TYPE_HEART_BEAT", "null", "TYPE_LOW_LATENCY_OFFBODY_DETECT", "null", "TYPE_ACCELEROMETER_UNCALIBRATED", "null", "TYPE_HINGE_ANGLE", "null", "TYPE_HEAD_TRACKER", "null", "SENSOR_DELAY_NORMAL", "null", "SENSOR_DELAY_UI", "null", "SENSOR_DELAY_GAME", "null", "SENSOR_DELAY_FASTEST", "null", "SENSOR_STATUS_ACCURACY_HIGH", "null", "SENSOR_STATUS_ACCURACY_MEDIUM", "null", "SENSOR_STATUS_ACCURACY_LOW", "null", "SENSOR_STATUS_UNRELIABLE", "null", "SENSOR_STATUS_NO_CONTACT", "null", "getVendor", "null", "getMaximumRange", "null", "getPower", "null", "getMinDelay", "null", "getFifoReservedEventCount", "null", "getFifoMaxEventCount", "null", "getStringType", "null", "getReportingMode", "null", "isWakeUpSensor", "null", "isDynamicSensor", "null", "getHighestDirectReportRateLevel", "null", "isAdditionalInfoSupported", "null", "REPORTING_MODE_CONTINUOUS", "null", "REPORTING_MODE_ON_CHANGE", "null", "REPORTING_MODE_ONE_SHOT", "null", "REPORTING_MODE_SPECIAL_TRIGGER", "null", "GRAVITY_EARTH", "null", "STANDARD_GRAVITY", "null", "null", "null", "null", "def", "true"),
            keywords("SensorManager a0 = null; Sensor a1 = null; SensorEvent a2 = null; SensorEventListener a3 = null; SensorListener a4 = null; StepDetector a5 = null; registerListener a6 = null; unregisterListener a7 = null; TYPE_LIGHT a8 = null; getResolution a9 = null; getDefaultSensor a10 = null; getSensorList a11 = null; getDynamicSensorList a12 = null; registerDynamicSensorCallback a13 = null; unregisterDynamicSensorCallback a14 = null; DynamicSensorCallback a15 = null; onDynamicSensorConnected a16 = null; onDynamicSensorDisconnected a17 = null; createDirectChannel a18 = null; configureDirectReport a19 = null; SensorDirectChannel a20 = null; onSensorChanged a21 = null; onAccuracyChanged a22 = null; onFlushCompleted a23 = null; requestTriggerSensor a24 = null; cancelTriggerSensor a25 = null; TriggerEvent a26 = null; TriggerEventListener a27 = null; SensorAdditionalInfo a28 = null; onSensorAdditionalInfo a29 = null; TYPE_ACCELEROMETER a30 = null; TYPE_MAGNETIC_FIELD a31 = null; TYPE_GYROSCOPE a32 = null; TYPE_PRESSURE a33 = null; TYPE_PROXIMITY a34 = null; TYPE_GRAVITY a35 = null; TYPE_LINEAR_ACCELERATION a36 = null; TYPE_ROTATION_VECTOR a37 = null; TYPE_RELATIVE_HUMIDITY a38 = null; TYPE_AMBIENT_TEMPERATURE a39 = null; TYPE_MAGNETIC_FIELD_UNCALIBRATED a40 = null; TYPE_GAME_ROTATION_VECTOR a41 = null; TYPE_GYROSCOPE_UNCALIBRATED a42 = null; TYPE_SIGNIFICANT_MOTION a43 = null; TYPE_STEP_COUNTER a44 = null; TYPE_GEOMAGNETIC_ROTATION_VECTOR a45 = null; TYPE_HEART_RATE a46 = null; TYPE_POSE_6DOF a47 = null; TYPE_STATIONARY_DETECT a48 = null; TYPE_MOTION_DETECT a49 = null; TYPE_HEART_BEAT a50 = null; TYPE_LOW_LATENCY_OFFBODY_DETECT a51 = null; TYPE_ACCELEROMETER_UNCALIBRATED a52 = null; TYPE_HINGE_ANGLE a53 = null; TYPE_HEAD_TRACKER a54 = null; SENSOR_DELAY_NORMAL a55 = null; SENSOR_DELAY_UI a56 = null; SENSOR_DELAY_GAME a57 = null; SENSOR_DELAY_FASTEST a58 = null; SENSOR_STATUS_ACCURACY_HIGH a59 = null; SENSOR_STATUS_ACCURACY_MEDIUM a60 = null; SENSOR_STATUS_ACCURACY_LOW a61 = null; SENSOR_STATUS_UNRELIABLE a62 = null; SENSOR_STATUS_NO_CONTACT a63 = null; getVendor a64 = null; getMaximumRange a65 = null; getPower a66 = null; getMinDelay a67 = null; getFifoReservedEventCount a68 = null; getFifoMaxEventCount a69 = null; getStringType a70 = null; getReportingMode a71 = null; isWakeUpSensor a72 = null; isDynamicSensor a73 = null; getHighestDirectReportRateLevel a74 = null; isAdditionalInfoSupported a75 = null; REPORTING_MODE_CONTINUOUS a76 = null; REPORTING_MODE_ON_CHANGE a77 = null; REPORTING_MODE_ONE_SHOT a78 = null; REPORTING_MODE_SPECIAL_TRIGGER a79 = null; GRAVITY_EARTH a80 = null; STANDARD_GRAVITY a81 = null; sensorManager a82 = null; android a83 = null; androidx a84 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("SensorManager a0 = null; Sensor a1 = null; SensorEvent a2 = null; SensorEventListener a3 = null; SensorListener a4 = null; StepDetector a5 = null; registerListener a6 = null; unregisterListener a7 = null; TYPE_LIGHT a8 = null; getResolution a9 = null; getDefaultSensor a10 = null; getSensorList a11 = null; getDynamicSensorList a12 = null; registerDynamicSensorCallback a13 = null; unregisterDynamicSensorCallback a14 = null; DynamicSensorCallback a15 = null; onDynamicSensorConnected a16 = null; onDynamicSensorDisconnected a17 = null; createDirectChannel a18 = null; configureDirectReport a19 = null; SensorDirectChannel a20 = null; onSensorChanged a21 = null; onAccuracyChanged a22 = null; onFlushCompleted a23 = null; requestTriggerSensor a24 = null; cancelTriggerSensor a25 = null; TriggerEvent a26 = null; TriggerEventListener a27 = null; SensorAdditionalInfo a28 = null; onSensorAdditionalInfo a29 = null; TYPE_ACCELEROMETER a30 = null; TYPE_MAGNETIC_FIELD a31 = null; TYPE_GYROSCOPE a32 = null; TYPE_PRESSURE a33 = null; TYPE_PROXIMITY a34 = null; TYPE_GRAVITY a35 = null; TYPE_LINEAR_ACCELERATION a36 = null; TYPE_ROTATION_VECTOR a37 = null; TYPE_RELATIVE_HUMIDITY a38 = null; TYPE_AMBIENT_TEMPERATURE a39 = null; TYPE_MAGNETIC_FIELD_UNCALIBRATED a40 = null; TYPE_GAME_ROTATION_VECTOR a41 = null; TYPE_GYROSCOPE_UNCALIBRATED a42 = null; TYPE_SIGNIFICANT_MOTION a43 = null; TYPE_STEP_COUNTER a44 = null; TYPE_GEOMAGNETIC_ROTATION_VECTOR a45 = null; TYPE_HEART_RATE a46 = null; TYPE_POSE_6DOF a47 = null; TYPE_STATIONARY_DETECT a48 = null; TYPE_MOTION_DETECT a49 = null; TYPE_HEART_BEAT a50 = null; TYPE_LOW_LATENCY_OFFBODY_DETECT a51 = null; TYPE_ACCELEROMETER_UNCALIBRATED a52 = null; TYPE_HINGE_ANGLE a53 = null; TYPE_HEAD_TRACKER a54 = null; SENSOR_DELAY_NORMAL a55 = null; SENSOR_DELAY_UI a56 = null; SENSOR_DELAY_GAME a57 = null; SENSOR_DELAY_FASTEST a58 = null; SENSOR_STATUS_ACCURACY_HIGH a59 = null; SENSOR_STATUS_ACCURACY_MEDIUM a60 = null; SENSOR_STATUS_ACCURACY_LOW a61 = null; SENSOR_STATUS_UNRELIABLE a62 = null; SENSOR_STATUS_NO_CONTACT a63 = null; getVendor a64 = null; getMaximumRange a65 = null; getPower a66 = null; getMinDelay a67 = null; getFifoReservedEventCount a68 = null; getFifoMaxEventCount a69 = null; getStringType a70 = null; getReportingMode a71 = null; isWakeUpSensor a72 = null; isDynamicSensor a73 = null; getHighestDirectReportRateLevel a74 = null; isAdditionalInfoSupported a75 = null; REPORTING_MODE_CONTINUOUS a76 = null; REPORTING_MODE_ON_CHANGE a77 = null; REPORTING_MODE_ONE_SHOT a78 = null; REPORTING_MODE_SPECIAL_TRIGGER a79 = null; GRAVITY_EARTH a80 = null; STANDARD_GRAVITY a81 = null; sensorManager a82 = null; android a83 = null; androidx a84 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "isValid", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "getOrientation", "null", "null", "null", "null", "null", "getAltitude", "null", "getPressure", "null", "AXIS_X", "null", "AXIS_Y", "null", "AXIS_Z", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("onTrigger a0 = null; RATE_STOP a1 = null; RATE_NORMAL a2 = null; RATE_FAST a3 = null; RATE_VERY_FAST a4 = null; MEMORY_FILE a5 = null; HARDWARE_BUFFER a6 = null; sensorManager a7 = null; sensor a8 = null; getSensor a9 = null; flush a10 = null; accuracy a11 = null; timestamp a12 = null; values a13 = null; getName a14 = null; getType a15 = null; getId a16 = null; close a17 = null; isValid a18 = null; android a19 = null; androidx a20 = null; hardware a21 = null; getEventCount a22 = null; getMaxDelay a23 = null; TYPE_ALL a24 = null; TYPE_TEMPERATURE a25 = null; TYPE_ORIENTATION a26 = null; MAGNETIC_FIELD_EARTH_MAX a27 = null; MAGNETIC_FIELD_EARTH_MIN a28 = null; GRAVITY_SUN a29 = null; GRAVITY_MOON a30 = null; getOrientation a31 = null; getRotationMatrix a32 = null; remapCoordinateSystem a33 = null; getAngleChange a34 = null; getInclination a35 = null; getAltitude a36 = null; getPressure a37 = null; AXIS_X a38 = null; AXIS_Y a39 = null; AXIS_Z a40 = null; getValues a41 = null; getSensorName a42 = null; isSupported a43 = null; register a44 = null; unregister a45 = null; listener a46 = null; callback a47 = null; event a48 = null; trigger a49 = null; direct a50 = null; channel a51 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("onTrigger a0 = null; RATE_STOP a1 = null; RATE_NORMAL a2 = null; RATE_FAST a3 = null; RATE_VERY_FAST a4 = null; MEMORY_FILE a5 = null; HARDWARE_BUFFER a6 = null; sensorManager a7 = null; sensor a8 = null; getSensor a9 = null; flush a10 = null; accuracy a11 = null; timestamp a12 = null; values a13 = null; getName a14 = null; getType a15 = null; getId a16 = null; close a17 = null; isValid a18 = null; android a19 = null; androidx a20 = null; hardware a21 = null; getEventCount a22 = null; getMaxDelay a23 = null; TYPE_ALL a24 = null; TYPE_TEMPERATURE a25 = null; TYPE_ORIENTATION a26 = null; MAGNETIC_FIELD_EARTH_MAX a27 = null; MAGNETIC_FIELD_EARTH_MIN a28 = null; GRAVITY_SUN a29 = null; GRAVITY_MOON a30 = null; getOrientation a31 = null; getRotationMatrix a32 = null; remapCoordinateSystem a33 = null; getAngleChange a34 = null; getInclination a35 = null; getAltitude a36 = null; getPressure a37 = null; AXIS_X a38 = null; AXIS_Y a39 = null; AXIS_Z a40 = null; getValues a41 = null; getSensorName a42 = null; isSupported a43 = null; register a44 = null; unregister a45 = null; listener a46 = null; callback a47 = null; event a48 = null; trigger a49 = null; direct a50 = null; channel a51 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("CMMotionManager", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CMMotionManager *a0 = nil; onSensorChanged *a1 = nil; foundation *a2 = nil; sensorManager *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CMMotionManager *a0 = nil; onSensorChanged *a1 = nil; foundation *a2 = nil; sensorManager *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("CMMotionManager", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CMMotionManager *a0 = nil; onSensorChanged *a1 = nil; foundation *a2 = nil; sensorManager *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CMMotionManager *a0 = nil; onSensorChanged *a1 = nil; foundation *a2 = nil; sensorManager *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun sensordeep443DartCsHtmlPythonConfirm() {
        // v0.1.443 sensordeep audit: Dart AccelerometerEvent dyes as before and onSensorChanged stays plain, C# Accelerometer dyes as before; HTML data-sensor dyes as before, Python onSensorChanged stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "AccelerometerEvent", "var", "GyroscopeEvent", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: AccelerometerEvent = x; var a1: GyroscopeEvent = x; var a2: onSensorChanged = x; var a3: flutter = x; var a4: dart = x; var a5: sensorManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AccelerometerEvent = x; var a1: GyroscopeEvent = x; var a2: onSensorChanged = x; var a3: flutter = x; var a4: dart = x; var a5: sensorManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "AccelerometerEvent", "var", "GyroscopeEvent", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: AccelerometerEvent = x; var a1: GyroscopeEvent = x; var a2: onSensorChanged = x; var a3: flutter = x; var a4: dart = x; var a5: sensorManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AccelerometerEvent = x; var a1: GyroscopeEvent = x; var a2: onSensorChanged = x; var a3: flutter = x; var a4: dart = x; var a5: sensorManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("Accelerometer", "null", "Gyroscope", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Accelerometer a0 = null; Gyroscope a1 = null; onSensorChanged a2 = null; windows a3 = null; system a4 = null; sensorManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Accelerometer a0 = null; Gyroscope a1 = null; onSensorChanged a2 = null; windows a3 = null; system a4 = null; sensorManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("Accelerometer", "null", "Gyroscope", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Accelerometer a0 = null; Gyroscope a1 = null; onSensorChanged a2 = null; windows a3 = null; system a4 = null; sensorManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Accelerometer a0 = null; Gyroscope a1 = null; onSensorChanged a2 = null; windows a3 = null; system a4 = null; sensorManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-sensor", "sensor", "</div", "<script", "</script"),
            keywords("<div data-sensor=\"secret\" sensor=\"x\"></div><script>const a = sensor;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-sensor=\"secret\" sensor=\"x\"></div><script>const a = sensor;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-sensor", "sensor", "</div", "<script", "</script"),
            keywords("<div data-sensor=\"secret\" sensor=\"x\"></div><script>const a = sensor;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-sensor=\"secret\" sensor=\"x\"></div><script>const a = sensor;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = onSensorChanged\nb = sensorManager\nc = SensorManager\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = onSensorChanged\nb = sensorManager\nc = SensorManager\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = onSensorChanged\nb = sensorManager\nc = SensorManager\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = onSensorChanged\nb = sensorManager\nc = SensorManager\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: SensorDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SensorDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 443\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 443\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 443\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 443\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SensorDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SensorDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 443; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 443; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 443\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 443\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 443\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 443\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 443; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 443; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 443; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 443; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: SensorDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SensorDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 443\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 443\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 443\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 443\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SensorDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SensorDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 443; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 443; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 443\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 443\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 443\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 443\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 443; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 443; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 443; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 443; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("SensorDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SensorDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("SensorDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SensorDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
