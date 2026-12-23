package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguagePowerDeepTest: powerdeep audit tests
 * in v0.1.444 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguagePowerDeepTest {

    @Test
    fun powerdeep444KotlinJavaScala() {
        // v0.1.444 powerdeep audit: Kotlin ACTION_BATTERY_CHANGED and BATTERY_CAPACITY_LEVEL_HIGH, Java ACTION_BATTERY_CHANGED, Scala ACTION_BATTERY_CHANGED, BatteryManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "BatteryManager", "val", "PowerManager", "val", "WakeLock", "val", "newWakeLock", "val", "BATTERY_PROPERTY_CAPACITY", "val", "isPowerSaveMode", "val", "isDeviceIdleMode", "val", "isCharging", "val", "PARTIAL_WAKE_LOCK", "val", "computeChargeTimeRemaining", "val", "BATTERY_PROPERTY_CHARGE_COUNTER", "val", "BATTERY_PROPERTY_CURRENT_AVERAGE", "val", "BATTERY_PROPERTY_STATUS", "val", "EXTRA_BATTERY_LOW", "val", "EXTRA_CHARGING_STATUS", "val", "EXTRA_CYCLE_COUNT", "val", "EXTRA_ICON_SMALL", "val", "EXTRA_MAX_CHARGING_CURRENT", "val", "EXTRA_MAX_CHARGING_VOLTAGE", "val", "EXTRA_PRESENT", "val", "EXTRA_CAPACITY_LEVEL", "val", "EXTRA_DEVICE_IDLE_MODE", "val", "BATTERY_STATUS_UNKNOWN", "val", "BATTERY_HEALTH_UNKNOWN", "val", "BATTERY_HEALTH_UNSPECIFIED_FAILURE", "val", "BATTERY_HEALTH_COLD", "val", "BATTERY_PLUGGED_DOCK", "val", "BATTERY_CAPACITY_LEVEL_UNKNOWN", "val", "BATTERY_CAPACITY_LEVEL_CRITICAL", "val", "BATTERY_CAPACITY_LEVEL_LOW", "val", "BATTERY_CAPACITY_LEVEL_NORMAL", "val", "BATTERY_CAPACITY_LEVEL_HIGH", "val", "BATTERY_CAPACITY_LEVEL_FULL", "val", "ACTION_BATTERY_CHANGED", "val", "ACTION_BATTERY_LOW", "val", "ACTION_BATTERY_OKAY", "val", "ACTION_POWER_CONNECTED", "val", "ACTION_POWER_DISCONNECTED", "val", "ACTION_POWER_SAVE_MODE_CHANGED", "val", "ACTION_DEVICE_IDLE_MODE_CHANGED", "val", "ACTION_BATTERY_SAVER_SETTINGS", "val", "ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS", "val", "ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", "val", "ACTION_POWER_USAGE_SUMMARY", "val", "ACTION_LOW_POWER_STANDBY_ENABLED_CHANGED", "val", "isIgnoringBatteryOptimizations", "val", "isWakeLockLevelSupported", "val", "getLocationPowerSaveMode", "val", "LOCATION_MODE_NO_CHANGE", "val", "LOCATION_MODE_FOREGROUND_ONLY", "val", "LOCATION_MODE_ALL_DISABLED_WHEN_SCREEN_OFF", "val", "LOCATION_MODE_GPS_DISABLED_WHEN_SCREEN_OFF", "val", "LOCATION_MODE_THROTTLE_REQUESTS_WHEN_SCREEN_OFF", "val", "RELEASE_FLAG_WAIT_FOR_NO_PROXIMITY", "val", "setWorkSource", "val", "OnThermalStatusChangedListener", "val", "isSustainedPerformanceModeSupported", "val", "getThermalHeadroom", "val", "isLowPowerStandbySupported", "val", "isLowPowerStandbyEnabled", "val", "getLowPowerStandbyPolicy", "val", "LowPowerStandbyPolicy", "val", "getBatteryDischargePrediction", "val", "isBatteryDischargePredictionPersonalized", "val", "BatteryUsageStats", "val", "BatteryUsageStatsQuery", "val", "queryBatteryUsageStats", "val", "DEVICE_TEMPERATURE_CPU", "val", "DEVICE_TEMPERATURE_GPU", "val", "DEVICE_TEMPERATURE_BATTERY", "val", "DEVICE_TEMPERATURE_SKIN", "val", "TEMPERATURE_UNKNOWN", "val", "TEMPERATURE_SHUTDOWN", "val", "TEMPERATURE_THROTTLING", "val", "TEMPERATURE_THROTTLING_BELOW_VR_MIN", "val", "TEMPERATURE_THROTTLING_SEVERE", "val", "getDeviceTemperatures", "val", "getCpuUsages", "val", "CpuUsageInfo", "val", "userActivity", "val", "userActivityNoChangeListeners", "val", "reboot", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: BatteryManager = x; val a1: PowerManager = x; val a2: WakeLock = x; val a3: newWakeLock = x; val a4: BATTERY_PROPERTY_CAPACITY = x; val a5: isPowerSaveMode = x; val a6: isDeviceIdleMode = x; val a7: isCharging = x; val a8: PARTIAL_WAKE_LOCK = x; val a9: computeChargeTimeRemaining = x; val a10: BATTERY_PROPERTY_CHARGE_COUNTER = x; val a11: BATTERY_PROPERTY_CURRENT_AVERAGE = x; val a12: BATTERY_PROPERTY_STATUS = x; val a13: EXTRA_BATTERY_LOW = x; val a14: EXTRA_CHARGING_STATUS = x; val a15: EXTRA_CYCLE_COUNT = x; val a16: EXTRA_ICON_SMALL = x; val a17: EXTRA_MAX_CHARGING_CURRENT = x; val a18: EXTRA_MAX_CHARGING_VOLTAGE = x; val a19: EXTRA_PRESENT = x; val a20: EXTRA_CAPACITY_LEVEL = x; val a21: EXTRA_DEVICE_IDLE_MODE = x; val a22: BATTERY_STATUS_UNKNOWN = x; val a23: BATTERY_HEALTH_UNKNOWN = x; val a24: BATTERY_HEALTH_UNSPECIFIED_FAILURE = x; val a25: BATTERY_HEALTH_COLD = x; val a26: BATTERY_PLUGGED_DOCK = x; val a27: BATTERY_CAPACITY_LEVEL_UNKNOWN = x; val a28: BATTERY_CAPACITY_LEVEL_CRITICAL = x; val a29: BATTERY_CAPACITY_LEVEL_LOW = x; val a30: BATTERY_CAPACITY_LEVEL_NORMAL = x; val a31: BATTERY_CAPACITY_LEVEL_HIGH = x; val a32: BATTERY_CAPACITY_LEVEL_FULL = x; val a33: ACTION_BATTERY_CHANGED = x; val a34: ACTION_BATTERY_LOW = x; val a35: ACTION_BATTERY_OKAY = x; val a36: ACTION_POWER_CONNECTED = x; val a37: ACTION_POWER_DISCONNECTED = x; val a38: ACTION_POWER_SAVE_MODE_CHANGED = x; val a39: ACTION_DEVICE_IDLE_MODE_CHANGED = x; val a40: ACTION_BATTERY_SAVER_SETTINGS = x; val a41: ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS = x; val a42: ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS = x; val a43: ACTION_POWER_USAGE_SUMMARY = x; val a44: ACTION_LOW_POWER_STANDBY_ENABLED_CHANGED = x; val a45: isIgnoringBatteryOptimizations = x; val a46: isWakeLockLevelSupported = x; val a47: getLocationPowerSaveMode = x; val a48: LOCATION_MODE_NO_CHANGE = x; val a49: LOCATION_MODE_FOREGROUND_ONLY = x; val a50: LOCATION_MODE_ALL_DISABLED_WHEN_SCREEN_OFF = x; val a51: LOCATION_MODE_GPS_DISABLED_WHEN_SCREEN_OFF = x; val a52: LOCATION_MODE_THROTTLE_REQUESTS_WHEN_SCREEN_OFF = x; val a53: RELEASE_FLAG_WAIT_FOR_NO_PROXIMITY = x; val a54: setWorkSource = x; val a55: OnThermalStatusChangedListener = x; val a56: isSustainedPerformanceModeSupported = x; val a57: getThermalHeadroom = x; val a58: isLowPowerStandbySupported = x; val a59: isLowPowerStandbyEnabled = x; val a60: getLowPowerStandbyPolicy = x; val a61: LowPowerStandbyPolicy = x; val a62: getBatteryDischargePrediction = x; val a63: isBatteryDischargePredictionPersonalized = x; val a64: BatteryUsageStats = x; val a65: BatteryUsageStatsQuery = x; val a66: queryBatteryUsageStats = x; val a67: DEVICE_TEMPERATURE_CPU = x; val a68: DEVICE_TEMPERATURE_GPU = x; val a69: DEVICE_TEMPERATURE_BATTERY = x; val a70: DEVICE_TEMPERATURE_SKIN = x; val a71: TEMPERATURE_UNKNOWN = x; val a72: TEMPERATURE_SHUTDOWN = x; val a73: TEMPERATURE_THROTTLING = x; val a74: TEMPERATURE_THROTTLING_BELOW_VR_MIN = x; val a75: TEMPERATURE_THROTTLING_SEVERE = x; val a76: getDeviceTemperatures = x; val a77: getCpuUsages = x; val a78: CpuUsageInfo = x; val a79: userActivity = x; val a80: userActivityNoChangeListeners = x; val a81: reboot = x; val a82: batteryManager = x; val a83: powerManager = x; val a84: android = x; val a85: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BatteryManager = x; val a1: PowerManager = x; val a2: WakeLock = x; val a3: newWakeLock = x; val a4: BATTERY_PROPERTY_CAPACITY = x; val a5: isPowerSaveMode = x; val a6: isDeviceIdleMode = x; val a7: isCharging = x; val a8: PARTIAL_WAKE_LOCK = x; val a9: computeChargeTimeRemaining = x; val a10: BATTERY_PROPERTY_CHARGE_COUNTER = x; val a11: BATTERY_PROPERTY_CURRENT_AVERAGE = x; val a12: BATTERY_PROPERTY_STATUS = x; val a13: EXTRA_BATTERY_LOW = x; val a14: EXTRA_CHARGING_STATUS = x; val a15: EXTRA_CYCLE_COUNT = x; val a16: EXTRA_ICON_SMALL = x; val a17: EXTRA_MAX_CHARGING_CURRENT = x; val a18: EXTRA_MAX_CHARGING_VOLTAGE = x; val a19: EXTRA_PRESENT = x; val a20: EXTRA_CAPACITY_LEVEL = x; val a21: EXTRA_DEVICE_IDLE_MODE = x; val a22: BATTERY_STATUS_UNKNOWN = x; val a23: BATTERY_HEALTH_UNKNOWN = x; val a24: BATTERY_HEALTH_UNSPECIFIED_FAILURE = x; val a25: BATTERY_HEALTH_COLD = x; val a26: BATTERY_PLUGGED_DOCK = x; val a27: BATTERY_CAPACITY_LEVEL_UNKNOWN = x; val a28: BATTERY_CAPACITY_LEVEL_CRITICAL = x; val a29: BATTERY_CAPACITY_LEVEL_LOW = x; val a30: BATTERY_CAPACITY_LEVEL_NORMAL = x; val a31: BATTERY_CAPACITY_LEVEL_HIGH = x; val a32: BATTERY_CAPACITY_LEVEL_FULL = x; val a33: ACTION_BATTERY_CHANGED = x; val a34: ACTION_BATTERY_LOW = x; val a35: ACTION_BATTERY_OKAY = x; val a36: ACTION_POWER_CONNECTED = x; val a37: ACTION_POWER_DISCONNECTED = x; val a38: ACTION_POWER_SAVE_MODE_CHANGED = x; val a39: ACTION_DEVICE_IDLE_MODE_CHANGED = x; val a40: ACTION_BATTERY_SAVER_SETTINGS = x; val a41: ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS = x; val a42: ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS = x; val a43: ACTION_POWER_USAGE_SUMMARY = x; val a44: ACTION_LOW_POWER_STANDBY_ENABLED_CHANGED = x; val a45: isIgnoringBatteryOptimizations = x; val a46: isWakeLockLevelSupported = x; val a47: getLocationPowerSaveMode = x; val a48: LOCATION_MODE_NO_CHANGE = x; val a49: LOCATION_MODE_FOREGROUND_ONLY = x; val a50: LOCATION_MODE_ALL_DISABLED_WHEN_SCREEN_OFF = x; val a51: LOCATION_MODE_GPS_DISABLED_WHEN_SCREEN_OFF = x; val a52: LOCATION_MODE_THROTTLE_REQUESTS_WHEN_SCREEN_OFF = x; val a53: RELEASE_FLAG_WAIT_FOR_NO_PROXIMITY = x; val a54: setWorkSource = x; val a55: OnThermalStatusChangedListener = x; val a56: isSustainedPerformanceModeSupported = x; val a57: getThermalHeadroom = x; val a58: isLowPowerStandbySupported = x; val a59: isLowPowerStandbyEnabled = x; val a60: getLowPowerStandbyPolicy = x; val a61: LowPowerStandbyPolicy = x; val a62: getBatteryDischargePrediction = x; val a63: isBatteryDischargePredictionPersonalized = x; val a64: BatteryUsageStats = x; val a65: BatteryUsageStatsQuery = x; val a66: queryBatteryUsageStats = x; val a67: DEVICE_TEMPERATURE_CPU = x; val a68: DEVICE_TEMPERATURE_GPU = x; val a69: DEVICE_TEMPERATURE_BATTERY = x; val a70: DEVICE_TEMPERATURE_SKIN = x; val a71: TEMPERATURE_UNKNOWN = x; val a72: TEMPERATURE_SHUTDOWN = x; val a73: TEMPERATURE_THROTTLING = x; val a74: TEMPERATURE_THROTTLING_BELOW_VR_MIN = x; val a75: TEMPERATURE_THROTTLING_SEVERE = x; val a76: getDeviceTemperatures = x; val a77: getCpuUsages = x; val a78: CpuUsageInfo = x; val a79: userActivity = x; val a80: userActivityNoChangeListeners = x; val a81: reboot = x; val a82: batteryManager = x; val a83: powerManager = x; val a84: android = x; val a85: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "isHeld", "val", "val", "true"),
            keywords("val a0: getChargeTimeRemaining = x; val a1: addThermalHeadroomListener = x; val a2: removeThermalHeadroomListener = x; val a3: OnThermalHeadroomChangedListener = x; val a4: CHARGING_POLICY_DEFAULT = x; val a5: CHARGING_POLICY_ADAPTIVE = x; val a6: EXTRA_CHARGING_POLICY = x; val a7: getChargingPolicy = x; val a8: setChargingPolicy = x; val a9: isAdaptiveChargingEnabled = x; val a10: addPowerSaveModeListener = x; val a11: removePowerSaveModeListener = x; val a12: OnPowerSaveModeChangedListener = x; val a13: PowerSaveModeListener = x; val a14: addDeviceIdleModeListener = x; val a15: removeDeviceIdleModeListener = x; val a16: OnDeviceIdleModeChangedListener = x; val a17: DeviceIdleModeListener = x; val a18: getPowerSaveModeLocationFactor = x; val a19: isLocationPowerSaveModeEnabled = x; val a20: ThermalStatusListener = x; val a21: getThermalStatus = x; val a22: isThermalStatusSupported = x; val a23: batteryManager = x; val a24: powerManager = x; val a25: wakeLock = x; val a26: battery = x; val a27: power = x; val a28: level = x; val a29: scale = x; val a30: health = x; val a31: plugged = x; val a32: temperature = x; val a33: voltage = x; val a34: capacity = x; val a35: android = x; val a36: androidx = x; val a37: os = x; val a38: hardware = x; val a39: getBatteryLevel = x; val a40: isBatteryLow = x; val a41: ACTION_BATTERY = x; val a42: ACTION_POWER = x; val a43: BATTERY_LEVEL = x; val a44: POWER_SAVE_MODE = x; val a45: acquire = x; val a46: isHeld = x; val a47: release = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: getChargeTimeRemaining = x; val a1: addThermalHeadroomListener = x; val a2: removeThermalHeadroomListener = x; val a3: OnThermalHeadroomChangedListener = x; val a4: CHARGING_POLICY_DEFAULT = x; val a5: CHARGING_POLICY_ADAPTIVE = x; val a6: EXTRA_CHARGING_POLICY = x; val a7: getChargingPolicy = x; val a8: setChargingPolicy = x; val a9: isAdaptiveChargingEnabled = x; val a10: addPowerSaveModeListener = x; val a11: removePowerSaveModeListener = x; val a12: OnPowerSaveModeChangedListener = x; val a13: PowerSaveModeListener = x; val a14: addDeviceIdleModeListener = x; val a15: removeDeviceIdleModeListener = x; val a16: OnDeviceIdleModeChangedListener = x; val a17: DeviceIdleModeListener = x; val a18: getPowerSaveModeLocationFactor = x; val a19: isLocationPowerSaveModeEnabled = x; val a20: ThermalStatusListener = x; val a21: getThermalStatus = x; val a22: isThermalStatusSupported = x; val a23: batteryManager = x; val a24: powerManager = x; val a25: wakeLock = x; val a26: battery = x; val a27: power = x; val a28: level = x; val a29: scale = x; val a30: health = x; val a31: plugged = x; val a32: temperature = x; val a33: voltage = x; val a34: capacity = x; val a35: android = x; val a36: androidx = x; val a37: os = x; val a38: hardware = x; val a39: getBatteryLevel = x; val a40: isBatteryLow = x; val a41: ACTION_BATTERY = x; val a42: ACTION_POWER = x; val a43: BATTERY_LEVEL = x; val a44: POWER_SAVE_MODE = x; val a45: acquire = x; val a46: isHeld = x; val a47: release = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("BatteryManager", "null", "PowerManager", "null", "WakeLock", "null", "newWakeLock", "null", "BATTERY_PROPERTY_CAPACITY", "null", "isPowerSaveMode", "null", "isDeviceIdleMode", "null", "isCharging", "null", "PARTIAL_WAKE_LOCK", "null", "computeChargeTimeRemaining", "null", "BATTERY_PROPERTY_CHARGE_COUNTER", "null", "BATTERY_PROPERTY_CURRENT_AVERAGE", "null", "BATTERY_PROPERTY_STATUS", "null", "EXTRA_BATTERY_LOW", "null", "EXTRA_CHARGING_STATUS", "null", "EXTRA_CYCLE_COUNT", "null", "EXTRA_ICON_SMALL", "null", "EXTRA_MAX_CHARGING_CURRENT", "null", "EXTRA_MAX_CHARGING_VOLTAGE", "null", "EXTRA_PRESENT", "null", "EXTRA_CAPACITY_LEVEL", "null", "EXTRA_DEVICE_IDLE_MODE", "null", "BATTERY_STATUS_UNKNOWN", "null", "BATTERY_HEALTH_UNKNOWN", "null", "BATTERY_HEALTH_UNSPECIFIED_FAILURE", "null", "BATTERY_HEALTH_COLD", "null", "BATTERY_PLUGGED_DOCK", "null", "BATTERY_CAPACITY_LEVEL_UNKNOWN", "null", "BATTERY_CAPACITY_LEVEL_CRITICAL", "null", "BATTERY_CAPACITY_LEVEL_LOW", "null", "BATTERY_CAPACITY_LEVEL_NORMAL", "null", "BATTERY_CAPACITY_LEVEL_HIGH", "null", "BATTERY_CAPACITY_LEVEL_FULL", "null", "ACTION_BATTERY_CHANGED", "null", "ACTION_BATTERY_LOW", "null", "ACTION_BATTERY_OKAY", "null", "ACTION_POWER_CONNECTED", "null", "ACTION_POWER_DISCONNECTED", "null", "ACTION_POWER_SAVE_MODE_CHANGED", "null", "ACTION_DEVICE_IDLE_MODE_CHANGED", "null", "ACTION_BATTERY_SAVER_SETTINGS", "null", "ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS", "null", "ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", "null", "ACTION_POWER_USAGE_SUMMARY", "null", "ACTION_LOW_POWER_STANDBY_ENABLED_CHANGED", "null", "isIgnoringBatteryOptimizations", "null", "isWakeLockLevelSupported", "null", "getLocationPowerSaveMode", "null", "LOCATION_MODE_NO_CHANGE", "null", "LOCATION_MODE_FOREGROUND_ONLY", "null", "LOCATION_MODE_ALL_DISABLED_WHEN_SCREEN_OFF", "null", "LOCATION_MODE_GPS_DISABLED_WHEN_SCREEN_OFF", "null", "LOCATION_MODE_THROTTLE_REQUESTS_WHEN_SCREEN_OFF", "null", "RELEASE_FLAG_WAIT_FOR_NO_PROXIMITY", "null", "setWorkSource", "null", "OnThermalStatusChangedListener", "null", "isSustainedPerformanceModeSupported", "null", "getThermalHeadroom", "null", "isLowPowerStandbySupported", "null", "isLowPowerStandbyEnabled", "null", "getLowPowerStandbyPolicy", "null", "LowPowerStandbyPolicy", "null", "getBatteryDischargePrediction", "null", "isBatteryDischargePredictionPersonalized", "null", "BatteryUsageStats", "null", "BatteryUsageStatsQuery", "null", "queryBatteryUsageStats", "null", "DEVICE_TEMPERATURE_CPU", "null", "DEVICE_TEMPERATURE_GPU", "null", "DEVICE_TEMPERATURE_BATTERY", "null", "DEVICE_TEMPERATURE_SKIN", "null", "TEMPERATURE_UNKNOWN", "null", "TEMPERATURE_SHUTDOWN", "null", "TEMPERATURE_THROTTLING", "null", "TEMPERATURE_THROTTLING_BELOW_VR_MIN", "null", "TEMPERATURE_THROTTLING_SEVERE", "null", "getDeviceTemperatures", "null", "getCpuUsages", "null", "CpuUsageInfo", "null", "userActivity", "null", "userActivityNoChangeListeners", "null", "reboot", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("BatteryManager a0 = null; PowerManager a1 = null; WakeLock a2 = null; newWakeLock a3 = null; BATTERY_PROPERTY_CAPACITY a4 = null; isPowerSaveMode a5 = null; isDeviceIdleMode a6 = null; isCharging a7 = null; PARTIAL_WAKE_LOCK a8 = null; computeChargeTimeRemaining a9 = null; BATTERY_PROPERTY_CHARGE_COUNTER a10 = null; BATTERY_PROPERTY_CURRENT_AVERAGE a11 = null; BATTERY_PROPERTY_STATUS a12 = null; EXTRA_BATTERY_LOW a13 = null; EXTRA_CHARGING_STATUS a14 = null; EXTRA_CYCLE_COUNT a15 = null; EXTRA_ICON_SMALL a16 = null; EXTRA_MAX_CHARGING_CURRENT a17 = null; EXTRA_MAX_CHARGING_VOLTAGE a18 = null; EXTRA_PRESENT a19 = null; EXTRA_CAPACITY_LEVEL a20 = null; EXTRA_DEVICE_IDLE_MODE a21 = null; BATTERY_STATUS_UNKNOWN a22 = null; BATTERY_HEALTH_UNKNOWN a23 = null; BATTERY_HEALTH_UNSPECIFIED_FAILURE a24 = null; BATTERY_HEALTH_COLD a25 = null; BATTERY_PLUGGED_DOCK a26 = null; BATTERY_CAPACITY_LEVEL_UNKNOWN a27 = null; BATTERY_CAPACITY_LEVEL_CRITICAL a28 = null; BATTERY_CAPACITY_LEVEL_LOW a29 = null; BATTERY_CAPACITY_LEVEL_NORMAL a30 = null; BATTERY_CAPACITY_LEVEL_HIGH a31 = null; BATTERY_CAPACITY_LEVEL_FULL a32 = null; ACTION_BATTERY_CHANGED a33 = null; ACTION_BATTERY_LOW a34 = null; ACTION_BATTERY_OKAY a35 = null; ACTION_POWER_CONNECTED a36 = null; ACTION_POWER_DISCONNECTED a37 = null; ACTION_POWER_SAVE_MODE_CHANGED a38 = null; ACTION_DEVICE_IDLE_MODE_CHANGED a39 = null; ACTION_BATTERY_SAVER_SETTINGS a40 = null; ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS a41 = null; ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS a42 = null; ACTION_POWER_USAGE_SUMMARY a43 = null; ACTION_LOW_POWER_STANDBY_ENABLED_CHANGED a44 = null; isIgnoringBatteryOptimizations a45 = null; isWakeLockLevelSupported a46 = null; getLocationPowerSaveMode a47 = null; LOCATION_MODE_NO_CHANGE a48 = null; LOCATION_MODE_FOREGROUND_ONLY a49 = null; LOCATION_MODE_ALL_DISABLED_WHEN_SCREEN_OFF a50 = null; LOCATION_MODE_GPS_DISABLED_WHEN_SCREEN_OFF a51 = null; LOCATION_MODE_THROTTLE_REQUESTS_WHEN_SCREEN_OFF a52 = null; RELEASE_FLAG_WAIT_FOR_NO_PROXIMITY a53 = null; setWorkSource a54 = null; OnThermalStatusChangedListener a55 = null; isSustainedPerformanceModeSupported a56 = null; getThermalHeadroom a57 = null; isLowPowerStandbySupported a58 = null; isLowPowerStandbyEnabled a59 = null; getLowPowerStandbyPolicy a60 = null; LowPowerStandbyPolicy a61 = null; getBatteryDischargePrediction a62 = null; isBatteryDischargePredictionPersonalized a63 = null; BatteryUsageStats a64 = null; BatteryUsageStatsQuery a65 = null; queryBatteryUsageStats a66 = null; DEVICE_TEMPERATURE_CPU a67 = null; DEVICE_TEMPERATURE_GPU a68 = null; DEVICE_TEMPERATURE_BATTERY a69 = null; DEVICE_TEMPERATURE_SKIN a70 = null; TEMPERATURE_UNKNOWN a71 = null; TEMPERATURE_SHUTDOWN a72 = null; TEMPERATURE_THROTTLING a73 = null; TEMPERATURE_THROTTLING_BELOW_VR_MIN a74 = null; TEMPERATURE_THROTTLING_SEVERE a75 = null; getDeviceTemperatures a76 = null; getCpuUsages a77 = null; CpuUsageInfo a78 = null; userActivity a79 = null; userActivityNoChangeListeners a80 = null; reboot a81 = null; batteryManager a82 = null; powerManager a83 = null; android a84 = null; androidx a85 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("BatteryManager a0 = null; PowerManager a1 = null; WakeLock a2 = null; newWakeLock a3 = null; BATTERY_PROPERTY_CAPACITY a4 = null; isPowerSaveMode a5 = null; isDeviceIdleMode a6 = null; isCharging a7 = null; PARTIAL_WAKE_LOCK a8 = null; computeChargeTimeRemaining a9 = null; BATTERY_PROPERTY_CHARGE_COUNTER a10 = null; BATTERY_PROPERTY_CURRENT_AVERAGE a11 = null; BATTERY_PROPERTY_STATUS a12 = null; EXTRA_BATTERY_LOW a13 = null; EXTRA_CHARGING_STATUS a14 = null; EXTRA_CYCLE_COUNT a15 = null; EXTRA_ICON_SMALL a16 = null; EXTRA_MAX_CHARGING_CURRENT a17 = null; EXTRA_MAX_CHARGING_VOLTAGE a18 = null; EXTRA_PRESENT a19 = null; EXTRA_CAPACITY_LEVEL a20 = null; EXTRA_DEVICE_IDLE_MODE a21 = null; BATTERY_STATUS_UNKNOWN a22 = null; BATTERY_HEALTH_UNKNOWN a23 = null; BATTERY_HEALTH_UNSPECIFIED_FAILURE a24 = null; BATTERY_HEALTH_COLD a25 = null; BATTERY_PLUGGED_DOCK a26 = null; BATTERY_CAPACITY_LEVEL_UNKNOWN a27 = null; BATTERY_CAPACITY_LEVEL_CRITICAL a28 = null; BATTERY_CAPACITY_LEVEL_LOW a29 = null; BATTERY_CAPACITY_LEVEL_NORMAL a30 = null; BATTERY_CAPACITY_LEVEL_HIGH a31 = null; BATTERY_CAPACITY_LEVEL_FULL a32 = null; ACTION_BATTERY_CHANGED a33 = null; ACTION_BATTERY_LOW a34 = null; ACTION_BATTERY_OKAY a35 = null; ACTION_POWER_CONNECTED a36 = null; ACTION_POWER_DISCONNECTED a37 = null; ACTION_POWER_SAVE_MODE_CHANGED a38 = null; ACTION_DEVICE_IDLE_MODE_CHANGED a39 = null; ACTION_BATTERY_SAVER_SETTINGS a40 = null; ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS a41 = null; ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS a42 = null; ACTION_POWER_USAGE_SUMMARY a43 = null; ACTION_LOW_POWER_STANDBY_ENABLED_CHANGED a44 = null; isIgnoringBatteryOptimizations a45 = null; isWakeLockLevelSupported a46 = null; getLocationPowerSaveMode a47 = null; LOCATION_MODE_NO_CHANGE a48 = null; LOCATION_MODE_FOREGROUND_ONLY a49 = null; LOCATION_MODE_ALL_DISABLED_WHEN_SCREEN_OFF a50 = null; LOCATION_MODE_GPS_DISABLED_WHEN_SCREEN_OFF a51 = null; LOCATION_MODE_THROTTLE_REQUESTS_WHEN_SCREEN_OFF a52 = null; RELEASE_FLAG_WAIT_FOR_NO_PROXIMITY a53 = null; setWorkSource a54 = null; OnThermalStatusChangedListener a55 = null; isSustainedPerformanceModeSupported a56 = null; getThermalHeadroom a57 = null; isLowPowerStandbySupported a58 = null; isLowPowerStandbyEnabled a59 = null; getLowPowerStandbyPolicy a60 = null; LowPowerStandbyPolicy a61 = null; getBatteryDischargePrediction a62 = null; isBatteryDischargePredictionPersonalized a63 = null; BatteryUsageStats a64 = null; BatteryUsageStatsQuery a65 = null; queryBatteryUsageStats a66 = null; DEVICE_TEMPERATURE_CPU a67 = null; DEVICE_TEMPERATURE_GPU a68 = null; DEVICE_TEMPERATURE_BATTERY a69 = null; DEVICE_TEMPERATURE_SKIN a70 = null; TEMPERATURE_UNKNOWN a71 = null; TEMPERATURE_SHUTDOWN a72 = null; TEMPERATURE_THROTTLING a73 = null; TEMPERATURE_THROTTLING_BELOW_VR_MIN a74 = null; TEMPERATURE_THROTTLING_SEVERE a75 = null; getDeviceTemperatures a76 = null; getCpuUsages a77 = null; CpuUsageInfo a78 = null; userActivity a79 = null; userActivityNoChangeListeners a80 = null; reboot a81 = null; batteryManager a82 = null; powerManager a83 = null; android a84 = null; androidx a85 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "isHeld", "null", "null", "boolean", "true"),
            keywords("getChargeTimeRemaining a0 = null; addThermalHeadroomListener a1 = null; removeThermalHeadroomListener a2 = null; OnThermalHeadroomChangedListener a3 = null; CHARGING_POLICY_DEFAULT a4 = null; CHARGING_POLICY_ADAPTIVE a5 = null; EXTRA_CHARGING_POLICY a6 = null; getChargingPolicy a7 = null; setChargingPolicy a8 = null; isAdaptiveChargingEnabled a9 = null; addPowerSaveModeListener a10 = null; removePowerSaveModeListener a11 = null; OnPowerSaveModeChangedListener a12 = null; PowerSaveModeListener a13 = null; addDeviceIdleModeListener a14 = null; removeDeviceIdleModeListener a15 = null; OnDeviceIdleModeChangedListener a16 = null; DeviceIdleModeListener a17 = null; getPowerSaveModeLocationFactor a18 = null; isLocationPowerSaveModeEnabled a19 = null; ThermalStatusListener a20 = null; getThermalStatus a21 = null; isThermalStatusSupported a22 = null; batteryManager a23 = null; powerManager a24 = null; wakeLock a25 = null; battery a26 = null; power a27 = null; level a28 = null; scale a29 = null; health a30 = null; plugged a31 = null; temperature a32 = null; voltage a33 = null; capacity a34 = null; android a35 = null; androidx a36 = null; os a37 = null; hardware a38 = null; getBatteryLevel a39 = null; isBatteryLow a40 = null; ACTION_BATTERY a41 = null; ACTION_POWER a42 = null; BATTERY_LEVEL a43 = null; POWER_SAVE_MODE a44 = null; acquire a45 = null; isHeld a46 = null; release a47 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("getChargeTimeRemaining a0 = null; addThermalHeadroomListener a1 = null; removeThermalHeadroomListener a2 = null; OnThermalHeadroomChangedListener a3 = null; CHARGING_POLICY_DEFAULT a4 = null; CHARGING_POLICY_ADAPTIVE a5 = null; EXTRA_CHARGING_POLICY a6 = null; getChargingPolicy a7 = null; setChargingPolicy a8 = null; isAdaptiveChargingEnabled a9 = null; addPowerSaveModeListener a10 = null; removePowerSaveModeListener a11 = null; OnPowerSaveModeChangedListener a12 = null; PowerSaveModeListener a13 = null; addDeviceIdleModeListener a14 = null; removeDeviceIdleModeListener a15 = null; OnDeviceIdleModeChangedListener a16 = null; DeviceIdleModeListener a17 = null; getPowerSaveModeLocationFactor a18 = null; isLocationPowerSaveModeEnabled a19 = null; ThermalStatusListener a20 = null; getThermalStatus a21 = null; isThermalStatusSupported a22 = null; batteryManager a23 = null; powerManager a24 = null; wakeLock a25 = null; battery a26 = null; power a27 = null; level a28 = null; scale a29 = null; health a30 = null; plugged a31 = null; temperature a32 = null; voltage a33 = null; capacity a34 = null; android a35 = null; androidx a36 = null; os a37 = null; hardware a38 = null; getBatteryLevel a39 = null; isBatteryLow a40 = null; ACTION_BATTERY a41 = null; ACTION_POWER a42 = null; BATTERY_LEVEL a43 = null; POWER_SAVE_MODE a44 = null; acquire a45 = null; isHeld a46 = null; release a47 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "BatteryManager", "null", "val", "PowerManager", "null", "val", "WakeLock", "null", "val", "newWakeLock", "null", "val", "BATTERY_PROPERTY_CAPACITY", "null", "val", "isPowerSaveMode", "null", "val", "isDeviceIdleMode", "null", "val", "isCharging", "null", "val", "PARTIAL_WAKE_LOCK", "null", "val", "computeChargeTimeRemaining", "null", "val", "BATTERY_PROPERTY_CHARGE_COUNTER", "null", "val", "BATTERY_PROPERTY_CURRENT_AVERAGE", "null", "val", "BATTERY_PROPERTY_STATUS", "null", "val", "EXTRA_BATTERY_LOW", "null", "val", "EXTRA_CHARGING_STATUS", "null", "val", "EXTRA_CYCLE_COUNT", "null", "val", "EXTRA_ICON_SMALL", "null", "val", "EXTRA_MAX_CHARGING_CURRENT", "null", "val", "EXTRA_MAX_CHARGING_VOLTAGE", "null", "val", "EXTRA_PRESENT", "null", "val", "EXTRA_CAPACITY_LEVEL", "null", "val", "EXTRA_DEVICE_IDLE_MODE", "null", "val", "BATTERY_STATUS_UNKNOWN", "null", "val", "BATTERY_HEALTH_UNKNOWN", "null", "val", "BATTERY_HEALTH_UNSPECIFIED_FAILURE", "null", "val", "BATTERY_HEALTH_COLD", "null", "val", "BATTERY_PLUGGED_DOCK", "null", "val", "BATTERY_CAPACITY_LEVEL_UNKNOWN", "null", "val", "BATTERY_CAPACITY_LEVEL_CRITICAL", "null", "val", "BATTERY_CAPACITY_LEVEL_LOW", "null", "val", "BATTERY_CAPACITY_LEVEL_NORMAL", "null", "val", "BATTERY_CAPACITY_LEVEL_HIGH", "null", "val", "BATTERY_CAPACITY_LEVEL_FULL", "null", "val", "ACTION_BATTERY_CHANGED", "null", "val", "ACTION_BATTERY_LOW", "null", "val", "ACTION_BATTERY_OKAY", "null", "val", "ACTION_POWER_CONNECTED", "null", "val", "ACTION_POWER_DISCONNECTED", "null", "val", "ACTION_POWER_SAVE_MODE_CHANGED", "null", "val", "ACTION_DEVICE_IDLE_MODE_CHANGED", "null", "val", "ACTION_BATTERY_SAVER_SETTINGS", "null", "val", "ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS", "null", "val", "ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", "null", "val", "ACTION_POWER_USAGE_SUMMARY", "null", "val", "ACTION_LOW_POWER_STANDBY_ENABLED_CHANGED", "null", "val", "isIgnoringBatteryOptimizations", "null", "val", "isWakeLockLevelSupported", "null", "val", "getLocationPowerSaveMode", "null", "val", "LOCATION_MODE_NO_CHANGE", "null", "val", "LOCATION_MODE_FOREGROUND_ONLY", "null", "val", "LOCATION_MODE_ALL_DISABLED_WHEN_SCREEN_OFF", "null", "val", "LOCATION_MODE_GPS_DISABLED_WHEN_SCREEN_OFF", "null", "val", "LOCATION_MODE_THROTTLE_REQUESTS_WHEN_SCREEN_OFF", "null", "val", "RELEASE_FLAG_WAIT_FOR_NO_PROXIMITY", "null", "val", "setWorkSource", "null", "val", "OnThermalStatusChangedListener", "null", "val", "isSustainedPerformanceModeSupported", "null", "val", "getThermalHeadroom", "null", "val", "isLowPowerStandbySupported", "null", "val", "isLowPowerStandbyEnabled", "null", "val", "getLowPowerStandbyPolicy", "null", "val", "LowPowerStandbyPolicy", "null", "val", "getBatteryDischargePrediction", "null", "val", "isBatteryDischargePredictionPersonalized", "null", "val", "BatteryUsageStats", "null", "val", "BatteryUsageStatsQuery", "null", "val", "queryBatteryUsageStats", "null", "val", "DEVICE_TEMPERATURE_CPU", "null", "val", "DEVICE_TEMPERATURE_GPU", "null", "val", "DEVICE_TEMPERATURE_BATTERY", "null", "val", "DEVICE_TEMPERATURE_SKIN", "null", "val", "TEMPERATURE_UNKNOWN", "null", "val", "TEMPERATURE_SHUTDOWN", "null", "val", "TEMPERATURE_THROTTLING", "null", "val", "TEMPERATURE_THROTTLING_BELOW_VR_MIN", "null", "val", "TEMPERATURE_THROTTLING_SEVERE", "null", "val", "getDeviceTemperatures", "null", "val", "getCpuUsages", "null", "val", "CpuUsageInfo", "null", "val", "userActivity", "null", "val", "userActivityNoChangeListeners", "null", "val", "reboot", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: BatteryManager = null; val a1: PowerManager = null; val a2: WakeLock = null; val a3: newWakeLock = null; val a4: BATTERY_PROPERTY_CAPACITY = null; val a5: isPowerSaveMode = null; val a6: isDeviceIdleMode = null; val a7: isCharging = null; val a8: PARTIAL_WAKE_LOCK = null; val a9: computeChargeTimeRemaining = null; val a10: BATTERY_PROPERTY_CHARGE_COUNTER = null; val a11: BATTERY_PROPERTY_CURRENT_AVERAGE = null; val a12: BATTERY_PROPERTY_STATUS = null; val a13: EXTRA_BATTERY_LOW = null; val a14: EXTRA_CHARGING_STATUS = null; val a15: EXTRA_CYCLE_COUNT = null; val a16: EXTRA_ICON_SMALL = null; val a17: EXTRA_MAX_CHARGING_CURRENT = null; val a18: EXTRA_MAX_CHARGING_VOLTAGE = null; val a19: EXTRA_PRESENT = null; val a20: EXTRA_CAPACITY_LEVEL = null; val a21: EXTRA_DEVICE_IDLE_MODE = null; val a22: BATTERY_STATUS_UNKNOWN = null; val a23: BATTERY_HEALTH_UNKNOWN = null; val a24: BATTERY_HEALTH_UNSPECIFIED_FAILURE = null; val a25: BATTERY_HEALTH_COLD = null; val a26: BATTERY_PLUGGED_DOCK = null; val a27: BATTERY_CAPACITY_LEVEL_UNKNOWN = null; val a28: BATTERY_CAPACITY_LEVEL_CRITICAL = null; val a29: BATTERY_CAPACITY_LEVEL_LOW = null; val a30: BATTERY_CAPACITY_LEVEL_NORMAL = null; val a31: BATTERY_CAPACITY_LEVEL_HIGH = null; val a32: BATTERY_CAPACITY_LEVEL_FULL = null; val a33: ACTION_BATTERY_CHANGED = null; val a34: ACTION_BATTERY_LOW = null; val a35: ACTION_BATTERY_OKAY = null; val a36: ACTION_POWER_CONNECTED = null; val a37: ACTION_POWER_DISCONNECTED = null; val a38: ACTION_POWER_SAVE_MODE_CHANGED = null; val a39: ACTION_DEVICE_IDLE_MODE_CHANGED = null; val a40: ACTION_BATTERY_SAVER_SETTINGS = null; val a41: ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS = null; val a42: ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS = null; val a43: ACTION_POWER_USAGE_SUMMARY = null; val a44: ACTION_LOW_POWER_STANDBY_ENABLED_CHANGED = null; val a45: isIgnoringBatteryOptimizations = null; val a46: isWakeLockLevelSupported = null; val a47: getLocationPowerSaveMode = null; val a48: LOCATION_MODE_NO_CHANGE = null; val a49: LOCATION_MODE_FOREGROUND_ONLY = null; val a50: LOCATION_MODE_ALL_DISABLED_WHEN_SCREEN_OFF = null; val a51: LOCATION_MODE_GPS_DISABLED_WHEN_SCREEN_OFF = null; val a52: LOCATION_MODE_THROTTLE_REQUESTS_WHEN_SCREEN_OFF = null; val a53: RELEASE_FLAG_WAIT_FOR_NO_PROXIMITY = null; val a54: setWorkSource = null; val a55: OnThermalStatusChangedListener = null; val a56: isSustainedPerformanceModeSupported = null; val a57: getThermalHeadroom = null; val a58: isLowPowerStandbySupported = null; val a59: isLowPowerStandbyEnabled = null; val a60: getLowPowerStandbyPolicy = null; val a61: LowPowerStandbyPolicy = null; val a62: getBatteryDischargePrediction = null; val a63: isBatteryDischargePredictionPersonalized = null; val a64: BatteryUsageStats = null; val a65: BatteryUsageStatsQuery = null; val a66: queryBatteryUsageStats = null; val a67: DEVICE_TEMPERATURE_CPU = null; val a68: DEVICE_TEMPERATURE_GPU = null; val a69: DEVICE_TEMPERATURE_BATTERY = null; val a70: DEVICE_TEMPERATURE_SKIN = null; val a71: TEMPERATURE_UNKNOWN = null; val a72: TEMPERATURE_SHUTDOWN = null; val a73: TEMPERATURE_THROTTLING = null; val a74: TEMPERATURE_THROTTLING_BELOW_VR_MIN = null; val a75: TEMPERATURE_THROTTLING_SEVERE = null; val a76: getDeviceTemperatures = null; val a77: getCpuUsages = null; val a78: CpuUsageInfo = null; val a79: userActivity = null; val a80: userActivityNoChangeListeners = null; val a81: reboot = null; val a82: batteryManager = null; val a83: powerManager = null; val a84: android = null; val a85: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BatteryManager = null; val a1: PowerManager = null; val a2: WakeLock = null; val a3: newWakeLock = null; val a4: BATTERY_PROPERTY_CAPACITY = null; val a5: isPowerSaveMode = null; val a6: isDeviceIdleMode = null; val a7: isCharging = null; val a8: PARTIAL_WAKE_LOCK = null; val a9: computeChargeTimeRemaining = null; val a10: BATTERY_PROPERTY_CHARGE_COUNTER = null; val a11: BATTERY_PROPERTY_CURRENT_AVERAGE = null; val a12: BATTERY_PROPERTY_STATUS = null; val a13: EXTRA_BATTERY_LOW = null; val a14: EXTRA_CHARGING_STATUS = null; val a15: EXTRA_CYCLE_COUNT = null; val a16: EXTRA_ICON_SMALL = null; val a17: EXTRA_MAX_CHARGING_CURRENT = null; val a18: EXTRA_MAX_CHARGING_VOLTAGE = null; val a19: EXTRA_PRESENT = null; val a20: EXTRA_CAPACITY_LEVEL = null; val a21: EXTRA_DEVICE_IDLE_MODE = null; val a22: BATTERY_STATUS_UNKNOWN = null; val a23: BATTERY_HEALTH_UNKNOWN = null; val a24: BATTERY_HEALTH_UNSPECIFIED_FAILURE = null; val a25: BATTERY_HEALTH_COLD = null; val a26: BATTERY_PLUGGED_DOCK = null; val a27: BATTERY_CAPACITY_LEVEL_UNKNOWN = null; val a28: BATTERY_CAPACITY_LEVEL_CRITICAL = null; val a29: BATTERY_CAPACITY_LEVEL_LOW = null; val a30: BATTERY_CAPACITY_LEVEL_NORMAL = null; val a31: BATTERY_CAPACITY_LEVEL_HIGH = null; val a32: BATTERY_CAPACITY_LEVEL_FULL = null; val a33: ACTION_BATTERY_CHANGED = null; val a34: ACTION_BATTERY_LOW = null; val a35: ACTION_BATTERY_OKAY = null; val a36: ACTION_POWER_CONNECTED = null; val a37: ACTION_POWER_DISCONNECTED = null; val a38: ACTION_POWER_SAVE_MODE_CHANGED = null; val a39: ACTION_DEVICE_IDLE_MODE_CHANGED = null; val a40: ACTION_BATTERY_SAVER_SETTINGS = null; val a41: ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS = null; val a42: ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS = null; val a43: ACTION_POWER_USAGE_SUMMARY = null; val a44: ACTION_LOW_POWER_STANDBY_ENABLED_CHANGED = null; val a45: isIgnoringBatteryOptimizations = null; val a46: isWakeLockLevelSupported = null; val a47: getLocationPowerSaveMode = null; val a48: LOCATION_MODE_NO_CHANGE = null; val a49: LOCATION_MODE_FOREGROUND_ONLY = null; val a50: LOCATION_MODE_ALL_DISABLED_WHEN_SCREEN_OFF = null; val a51: LOCATION_MODE_GPS_DISABLED_WHEN_SCREEN_OFF = null; val a52: LOCATION_MODE_THROTTLE_REQUESTS_WHEN_SCREEN_OFF = null; val a53: RELEASE_FLAG_WAIT_FOR_NO_PROXIMITY = null; val a54: setWorkSource = null; val a55: OnThermalStatusChangedListener = null; val a56: isSustainedPerformanceModeSupported = null; val a57: getThermalHeadroom = null; val a58: isLowPowerStandbySupported = null; val a59: isLowPowerStandbyEnabled = null; val a60: getLowPowerStandbyPolicy = null; val a61: LowPowerStandbyPolicy = null; val a62: getBatteryDischargePrediction = null; val a63: isBatteryDischargePredictionPersonalized = null; val a64: BatteryUsageStats = null; val a65: BatteryUsageStatsQuery = null; val a66: queryBatteryUsageStats = null; val a67: DEVICE_TEMPERATURE_CPU = null; val a68: DEVICE_TEMPERATURE_GPU = null; val a69: DEVICE_TEMPERATURE_BATTERY = null; val a70: DEVICE_TEMPERATURE_SKIN = null; val a71: TEMPERATURE_UNKNOWN = null; val a72: TEMPERATURE_SHUTDOWN = null; val a73: TEMPERATURE_THROTTLING = null; val a74: TEMPERATURE_THROTTLING_BELOW_VR_MIN = null; val a75: TEMPERATURE_THROTTLING_SEVERE = null; val a76: getDeviceTemperatures = null; val a77: getCpuUsages = null; val a78: CpuUsageInfo = null; val a79: userActivity = null; val a80: userActivityNoChangeListeners = null; val a81: reboot = null; val a82: batteryManager = null; val a83: powerManager = null; val a84: android = null; val a85: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "isHeld", "null", "val", "null", "val", "true"),
            keywords("val a0: getChargeTimeRemaining = null; val a1: addThermalHeadroomListener = null; val a2: removeThermalHeadroomListener = null; val a3: OnThermalHeadroomChangedListener = null; val a4: CHARGING_POLICY_DEFAULT = null; val a5: CHARGING_POLICY_ADAPTIVE = null; val a6: EXTRA_CHARGING_POLICY = null; val a7: getChargingPolicy = null; val a8: setChargingPolicy = null; val a9: isAdaptiveChargingEnabled = null; val a10: addPowerSaveModeListener = null; val a11: removePowerSaveModeListener = null; val a12: OnPowerSaveModeChangedListener = null; val a13: PowerSaveModeListener = null; val a14: addDeviceIdleModeListener = null; val a15: removeDeviceIdleModeListener = null; val a16: OnDeviceIdleModeChangedListener = null; val a17: DeviceIdleModeListener = null; val a18: getPowerSaveModeLocationFactor = null; val a19: isLocationPowerSaveModeEnabled = null; val a20: ThermalStatusListener = null; val a21: getThermalStatus = null; val a22: isThermalStatusSupported = null; val a23: batteryManager = null; val a24: powerManager = null; val a25: wakeLock = null; val a26: battery = null; val a27: power = null; val a28: level = null; val a29: scale = null; val a30: health = null; val a31: plugged = null; val a32: temperature = null; val a33: voltage = null; val a34: capacity = null; val a35: android = null; val a36: androidx = null; val a37: os = null; val a38: hardware = null; val a39: getBatteryLevel = null; val a40: isBatteryLow = null; val a41: ACTION_BATTERY = null; val a42: ACTION_POWER = null; val a43: BATTERY_LEVEL = null; val a44: POWER_SAVE_MODE = null; val a45: acquire = null; val a46: isHeld = null; val a47: release = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: getChargeTimeRemaining = null; val a1: addThermalHeadroomListener = null; val a2: removeThermalHeadroomListener = null; val a3: OnThermalHeadroomChangedListener = null; val a4: CHARGING_POLICY_DEFAULT = null; val a5: CHARGING_POLICY_ADAPTIVE = null; val a6: EXTRA_CHARGING_POLICY = null; val a7: getChargingPolicy = null; val a8: setChargingPolicy = null; val a9: isAdaptiveChargingEnabled = null; val a10: addPowerSaveModeListener = null; val a11: removePowerSaveModeListener = null; val a12: OnPowerSaveModeChangedListener = null; val a13: PowerSaveModeListener = null; val a14: addDeviceIdleModeListener = null; val a15: removeDeviceIdleModeListener = null; val a16: OnDeviceIdleModeChangedListener = null; val a17: DeviceIdleModeListener = null; val a18: getPowerSaveModeLocationFactor = null; val a19: isLocationPowerSaveModeEnabled = null; val a20: ThermalStatusListener = null; val a21: getThermalStatus = null; val a22: isThermalStatusSupported = null; val a23: batteryManager = null; val a24: powerManager = null; val a25: wakeLock = null; val a26: battery = null; val a27: power = null; val a28: level = null; val a29: scale = null; val a30: health = null; val a31: plugged = null; val a32: temperature = null; val a33: voltage = null; val a34: capacity = null; val a35: android = null; val a36: androidx = null; val a37: os = null; val a38: hardware = null; val a39: getBatteryLevel = null; val a40: isBatteryLow = null; val a41: ACTION_BATTERY = null; val a42: ACTION_POWER = null; val a43: BATTERY_LEVEL = null; val a44: POWER_SAVE_MODE = null; val a45: acquire = null; val a46: isHeld = null; val a47: release = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun powerdeep444JsSwiftGroovyObjc() {
        // v0.1.444 powerdeep audit: JS ACTION_BATTERY_CHANGED stays plain and BatteryManager and window dye as before, Swift UIDevice dyes as before, Groovy ACTION_BATTERY_CHANGED dyes, ObjC UIDevice dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "BatteryManager", "const", "window", "const", "navigator", "const", "const", "getBattery", "const", "true"),
            keywords("const a0 = ACTION_BATTERY_CHANGED; const a1 = BatteryManager; const a2 = window; const a3 = navigator; const a4 = batteryManager; const a5 = getBattery; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = ACTION_BATTERY_CHANGED; const a1 = BatteryManager; const a2 = window; const a3 = navigator; const a4 = batteryManager; const a5 = getBattery; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "BatteryManager", "const", "window", "const", "navigator", "const", "const", "getBattery", "const", "true"),
            keywords("const a0 = ACTION_BATTERY_CHANGED; const a1 = BatteryManager; const a2 = window; const a3 = navigator; const a4 = batteryManager; const a5 = getBattery; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = ACTION_BATTERY_CHANGED; const a1 = BatteryManager; const a2 = window; const a3 = navigator; const a4 = batteryManager; const a5 = getBattery; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "BatteryManager", "let", "window", "let", "navigator", "let", "let", "getBattery", "const", "boolean", "true"),
            keywords("let a0: ACTION_BATTERY_CHANGED = x; let a1: BatteryManager = x; let a2: window = x; let a3: navigator = x; let a4: batteryManager = x; let a5: getBattery = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: ACTION_BATTERY_CHANGED = x; let a1: BatteryManager = x; let a2: window = x; let a3: navigator = x; let a4: batteryManager = x; let a5: getBattery = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "BatteryManager", "let", "window", "let", "navigator", "let", "let", "getBattery", "const", "boolean", "true"),
            keywords("let a0: ACTION_BATTERY_CHANGED = x; let a1: BatteryManager = x; let a2: window = x; let a3: navigator = x; let a4: batteryManager = x; let a5: getBattery = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: ACTION_BATTERY_CHANGED = x; let a1: BatteryManager = x; let a2: window = x; let a3: navigator = x; let a4: batteryManager = x; let a5: getBattery = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "UIDevice", "var", "var", "var", "var", "ProcessInfo", "let", "true"),
            keywords("var a0: UIDevice = x; var a1: ACTION_BATTERY_CHANGED = x; var a2: foundation = x; var a3: batteryManager = x; var a4: ProcessInfo = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UIDevice = x; var a1: ACTION_BATTERY_CHANGED = x; var a2: foundation = x; var a3: batteryManager = x; var a4: ProcessInfo = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "UIDevice", "var", "var", "var", "var", "ProcessInfo", "let", "true"),
            keywords("var a0: UIDevice = x; var a1: ACTION_BATTERY_CHANGED = x; var a2: foundation = x; var a3: batteryManager = x; var a4: ProcessInfo = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: UIDevice = x; var a1: ACTION_BATTERY_CHANGED = x; var a2: foundation = x; var a3: batteryManager = x; var a4: ProcessInfo = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("BatteryManager", "null", "PowerManager", "null", "WakeLock", "null", "newWakeLock", "null", "BATTERY_PROPERTY_CAPACITY", "null", "isPowerSaveMode", "null", "isDeviceIdleMode", "null", "isCharging", "null", "PARTIAL_WAKE_LOCK", "null", "computeChargeTimeRemaining", "null", "BATTERY_PROPERTY_CHARGE_COUNTER", "null", "BATTERY_PROPERTY_CURRENT_AVERAGE", "null", "BATTERY_PROPERTY_STATUS", "null", "EXTRA_BATTERY_LOW", "null", "EXTRA_CHARGING_STATUS", "null", "EXTRA_CYCLE_COUNT", "null", "EXTRA_ICON_SMALL", "null", "EXTRA_MAX_CHARGING_CURRENT", "null", "EXTRA_MAX_CHARGING_VOLTAGE", "null", "EXTRA_PRESENT", "null", "EXTRA_CAPACITY_LEVEL", "null", "EXTRA_DEVICE_IDLE_MODE", "null", "BATTERY_STATUS_UNKNOWN", "null", "BATTERY_HEALTH_UNKNOWN", "null", "BATTERY_HEALTH_UNSPECIFIED_FAILURE", "null", "BATTERY_HEALTH_COLD", "null", "BATTERY_PLUGGED_DOCK", "null", "BATTERY_CAPACITY_LEVEL_UNKNOWN", "null", "BATTERY_CAPACITY_LEVEL_CRITICAL", "null", "BATTERY_CAPACITY_LEVEL_LOW", "null", "BATTERY_CAPACITY_LEVEL_NORMAL", "null", "BATTERY_CAPACITY_LEVEL_HIGH", "null", "BATTERY_CAPACITY_LEVEL_FULL", "null", "ACTION_BATTERY_CHANGED", "null", "ACTION_BATTERY_LOW", "null", "ACTION_BATTERY_OKAY", "null", "ACTION_POWER_CONNECTED", "null", "ACTION_POWER_DISCONNECTED", "null", "ACTION_POWER_SAVE_MODE_CHANGED", "null", "ACTION_DEVICE_IDLE_MODE_CHANGED", "null", "ACTION_BATTERY_SAVER_SETTINGS", "null", "ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS", "null", "ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", "null", "ACTION_POWER_USAGE_SUMMARY", "null", "ACTION_LOW_POWER_STANDBY_ENABLED_CHANGED", "null", "isIgnoringBatteryOptimizations", "null", "isWakeLockLevelSupported", "null", "getLocationPowerSaveMode", "null", "LOCATION_MODE_NO_CHANGE", "null", "LOCATION_MODE_FOREGROUND_ONLY", "null", "LOCATION_MODE_ALL_DISABLED_WHEN_SCREEN_OFF", "null", "LOCATION_MODE_GPS_DISABLED_WHEN_SCREEN_OFF", "null", "LOCATION_MODE_THROTTLE_REQUESTS_WHEN_SCREEN_OFF", "null", "RELEASE_FLAG_WAIT_FOR_NO_PROXIMITY", "null", "setWorkSource", "null", "OnThermalStatusChangedListener", "null", "isSustainedPerformanceModeSupported", "null", "getThermalHeadroom", "null", "isLowPowerStandbySupported", "null", "isLowPowerStandbyEnabled", "null", "getLowPowerStandbyPolicy", "null", "LowPowerStandbyPolicy", "null", "getBatteryDischargePrediction", "null", "isBatteryDischargePredictionPersonalized", "null", "BatteryUsageStats", "null", "BatteryUsageStatsQuery", "null", "queryBatteryUsageStats", "null", "DEVICE_TEMPERATURE_CPU", "null", "DEVICE_TEMPERATURE_GPU", "null", "DEVICE_TEMPERATURE_BATTERY", "null", "DEVICE_TEMPERATURE_SKIN", "null", "TEMPERATURE_UNKNOWN", "null", "TEMPERATURE_SHUTDOWN", "null", "TEMPERATURE_THROTTLING", "null", "TEMPERATURE_THROTTLING_BELOW_VR_MIN", "null", "TEMPERATURE_THROTTLING_SEVERE", "null", "getDeviceTemperatures", "null", "getCpuUsages", "null", "CpuUsageInfo", "null", "userActivity", "null", "userActivityNoChangeListeners", "null", "reboot", "null", "null", "null", "null", "null", "def", "true"),
            keywords("BatteryManager a0 = null; PowerManager a1 = null; WakeLock a2 = null; newWakeLock a3 = null; BATTERY_PROPERTY_CAPACITY a4 = null; isPowerSaveMode a5 = null; isDeviceIdleMode a6 = null; isCharging a7 = null; PARTIAL_WAKE_LOCK a8 = null; computeChargeTimeRemaining a9 = null; BATTERY_PROPERTY_CHARGE_COUNTER a10 = null; BATTERY_PROPERTY_CURRENT_AVERAGE a11 = null; BATTERY_PROPERTY_STATUS a12 = null; EXTRA_BATTERY_LOW a13 = null; EXTRA_CHARGING_STATUS a14 = null; EXTRA_CYCLE_COUNT a15 = null; EXTRA_ICON_SMALL a16 = null; EXTRA_MAX_CHARGING_CURRENT a17 = null; EXTRA_MAX_CHARGING_VOLTAGE a18 = null; EXTRA_PRESENT a19 = null; EXTRA_CAPACITY_LEVEL a20 = null; EXTRA_DEVICE_IDLE_MODE a21 = null; BATTERY_STATUS_UNKNOWN a22 = null; BATTERY_HEALTH_UNKNOWN a23 = null; BATTERY_HEALTH_UNSPECIFIED_FAILURE a24 = null; BATTERY_HEALTH_COLD a25 = null; BATTERY_PLUGGED_DOCK a26 = null; BATTERY_CAPACITY_LEVEL_UNKNOWN a27 = null; BATTERY_CAPACITY_LEVEL_CRITICAL a28 = null; BATTERY_CAPACITY_LEVEL_LOW a29 = null; BATTERY_CAPACITY_LEVEL_NORMAL a30 = null; BATTERY_CAPACITY_LEVEL_HIGH a31 = null; BATTERY_CAPACITY_LEVEL_FULL a32 = null; ACTION_BATTERY_CHANGED a33 = null; ACTION_BATTERY_LOW a34 = null; ACTION_BATTERY_OKAY a35 = null; ACTION_POWER_CONNECTED a36 = null; ACTION_POWER_DISCONNECTED a37 = null; ACTION_POWER_SAVE_MODE_CHANGED a38 = null; ACTION_DEVICE_IDLE_MODE_CHANGED a39 = null; ACTION_BATTERY_SAVER_SETTINGS a40 = null; ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS a41 = null; ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS a42 = null; ACTION_POWER_USAGE_SUMMARY a43 = null; ACTION_LOW_POWER_STANDBY_ENABLED_CHANGED a44 = null; isIgnoringBatteryOptimizations a45 = null; isWakeLockLevelSupported a46 = null; getLocationPowerSaveMode a47 = null; LOCATION_MODE_NO_CHANGE a48 = null; LOCATION_MODE_FOREGROUND_ONLY a49 = null; LOCATION_MODE_ALL_DISABLED_WHEN_SCREEN_OFF a50 = null; LOCATION_MODE_GPS_DISABLED_WHEN_SCREEN_OFF a51 = null; LOCATION_MODE_THROTTLE_REQUESTS_WHEN_SCREEN_OFF a52 = null; RELEASE_FLAG_WAIT_FOR_NO_PROXIMITY a53 = null; setWorkSource a54 = null; OnThermalStatusChangedListener a55 = null; isSustainedPerformanceModeSupported a56 = null; getThermalHeadroom a57 = null; isLowPowerStandbySupported a58 = null; isLowPowerStandbyEnabled a59 = null; getLowPowerStandbyPolicy a60 = null; LowPowerStandbyPolicy a61 = null; getBatteryDischargePrediction a62 = null; isBatteryDischargePredictionPersonalized a63 = null; BatteryUsageStats a64 = null; BatteryUsageStatsQuery a65 = null; queryBatteryUsageStats a66 = null; DEVICE_TEMPERATURE_CPU a67 = null; DEVICE_TEMPERATURE_GPU a68 = null; DEVICE_TEMPERATURE_BATTERY a69 = null; DEVICE_TEMPERATURE_SKIN a70 = null; TEMPERATURE_UNKNOWN a71 = null; TEMPERATURE_SHUTDOWN a72 = null; TEMPERATURE_THROTTLING a73 = null; TEMPERATURE_THROTTLING_BELOW_VR_MIN a74 = null; TEMPERATURE_THROTTLING_SEVERE a75 = null; getDeviceTemperatures a76 = null; getCpuUsages a77 = null; CpuUsageInfo a78 = null; userActivity a79 = null; userActivityNoChangeListeners a80 = null; reboot a81 = null; batteryManager a82 = null; powerManager a83 = null; android a84 = null; androidx a85 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("BatteryManager a0 = null; PowerManager a1 = null; WakeLock a2 = null; newWakeLock a3 = null; BATTERY_PROPERTY_CAPACITY a4 = null; isPowerSaveMode a5 = null; isDeviceIdleMode a6 = null; isCharging a7 = null; PARTIAL_WAKE_LOCK a8 = null; computeChargeTimeRemaining a9 = null; BATTERY_PROPERTY_CHARGE_COUNTER a10 = null; BATTERY_PROPERTY_CURRENT_AVERAGE a11 = null; BATTERY_PROPERTY_STATUS a12 = null; EXTRA_BATTERY_LOW a13 = null; EXTRA_CHARGING_STATUS a14 = null; EXTRA_CYCLE_COUNT a15 = null; EXTRA_ICON_SMALL a16 = null; EXTRA_MAX_CHARGING_CURRENT a17 = null; EXTRA_MAX_CHARGING_VOLTAGE a18 = null; EXTRA_PRESENT a19 = null; EXTRA_CAPACITY_LEVEL a20 = null; EXTRA_DEVICE_IDLE_MODE a21 = null; BATTERY_STATUS_UNKNOWN a22 = null; BATTERY_HEALTH_UNKNOWN a23 = null; BATTERY_HEALTH_UNSPECIFIED_FAILURE a24 = null; BATTERY_HEALTH_COLD a25 = null; BATTERY_PLUGGED_DOCK a26 = null; BATTERY_CAPACITY_LEVEL_UNKNOWN a27 = null; BATTERY_CAPACITY_LEVEL_CRITICAL a28 = null; BATTERY_CAPACITY_LEVEL_LOW a29 = null; BATTERY_CAPACITY_LEVEL_NORMAL a30 = null; BATTERY_CAPACITY_LEVEL_HIGH a31 = null; BATTERY_CAPACITY_LEVEL_FULL a32 = null; ACTION_BATTERY_CHANGED a33 = null; ACTION_BATTERY_LOW a34 = null; ACTION_BATTERY_OKAY a35 = null; ACTION_POWER_CONNECTED a36 = null; ACTION_POWER_DISCONNECTED a37 = null; ACTION_POWER_SAVE_MODE_CHANGED a38 = null; ACTION_DEVICE_IDLE_MODE_CHANGED a39 = null; ACTION_BATTERY_SAVER_SETTINGS a40 = null; ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS a41 = null; ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS a42 = null; ACTION_POWER_USAGE_SUMMARY a43 = null; ACTION_LOW_POWER_STANDBY_ENABLED_CHANGED a44 = null; isIgnoringBatteryOptimizations a45 = null; isWakeLockLevelSupported a46 = null; getLocationPowerSaveMode a47 = null; LOCATION_MODE_NO_CHANGE a48 = null; LOCATION_MODE_FOREGROUND_ONLY a49 = null; LOCATION_MODE_ALL_DISABLED_WHEN_SCREEN_OFF a50 = null; LOCATION_MODE_GPS_DISABLED_WHEN_SCREEN_OFF a51 = null; LOCATION_MODE_THROTTLE_REQUESTS_WHEN_SCREEN_OFF a52 = null; RELEASE_FLAG_WAIT_FOR_NO_PROXIMITY a53 = null; setWorkSource a54 = null; OnThermalStatusChangedListener a55 = null; isSustainedPerformanceModeSupported a56 = null; getThermalHeadroom a57 = null; isLowPowerStandbySupported a58 = null; isLowPowerStandbyEnabled a59 = null; getLowPowerStandbyPolicy a60 = null; LowPowerStandbyPolicy a61 = null; getBatteryDischargePrediction a62 = null; isBatteryDischargePredictionPersonalized a63 = null; BatteryUsageStats a64 = null; BatteryUsageStatsQuery a65 = null; queryBatteryUsageStats a66 = null; DEVICE_TEMPERATURE_CPU a67 = null; DEVICE_TEMPERATURE_GPU a68 = null; DEVICE_TEMPERATURE_BATTERY a69 = null; DEVICE_TEMPERATURE_SKIN a70 = null; TEMPERATURE_UNKNOWN a71 = null; TEMPERATURE_SHUTDOWN a72 = null; TEMPERATURE_THROTTLING a73 = null; TEMPERATURE_THROTTLING_BELOW_VR_MIN a74 = null; TEMPERATURE_THROTTLING_SEVERE a75 = null; getDeviceTemperatures a76 = null; getCpuUsages a77 = null; CpuUsageInfo a78 = null; userActivity a79 = null; userActivityNoChangeListeners a80 = null; reboot a81 = null; batteryManager a82 = null; powerManager a83 = null; android a84 = null; androidx a85 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "isHeld", "null", "null", "def", "true"),
            keywords("getChargeTimeRemaining a0 = null; addThermalHeadroomListener a1 = null; removeThermalHeadroomListener a2 = null; OnThermalHeadroomChangedListener a3 = null; CHARGING_POLICY_DEFAULT a4 = null; CHARGING_POLICY_ADAPTIVE a5 = null; EXTRA_CHARGING_POLICY a6 = null; getChargingPolicy a7 = null; setChargingPolicy a8 = null; isAdaptiveChargingEnabled a9 = null; addPowerSaveModeListener a10 = null; removePowerSaveModeListener a11 = null; OnPowerSaveModeChangedListener a12 = null; PowerSaveModeListener a13 = null; addDeviceIdleModeListener a14 = null; removeDeviceIdleModeListener a15 = null; OnDeviceIdleModeChangedListener a16 = null; DeviceIdleModeListener a17 = null; getPowerSaveModeLocationFactor a18 = null; isLocationPowerSaveModeEnabled a19 = null; ThermalStatusListener a20 = null; getThermalStatus a21 = null; isThermalStatusSupported a22 = null; batteryManager a23 = null; powerManager a24 = null; wakeLock a25 = null; battery a26 = null; power a27 = null; level a28 = null; scale a29 = null; health a30 = null; plugged a31 = null; temperature a32 = null; voltage a33 = null; capacity a34 = null; android a35 = null; androidx a36 = null; os a37 = null; hardware a38 = null; getBatteryLevel a39 = null; isBatteryLow a40 = null; ACTION_BATTERY a41 = null; ACTION_POWER a42 = null; BATTERY_LEVEL a43 = null; POWER_SAVE_MODE a44 = null; acquire a45 = null; isHeld a46 = null; release a47 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("getChargeTimeRemaining a0 = null; addThermalHeadroomListener a1 = null; removeThermalHeadroomListener a2 = null; OnThermalHeadroomChangedListener a3 = null; CHARGING_POLICY_DEFAULT a4 = null; CHARGING_POLICY_ADAPTIVE a5 = null; EXTRA_CHARGING_POLICY a6 = null; getChargingPolicy a7 = null; setChargingPolicy a8 = null; isAdaptiveChargingEnabled a9 = null; addPowerSaveModeListener a10 = null; removePowerSaveModeListener a11 = null; OnPowerSaveModeChangedListener a12 = null; PowerSaveModeListener a13 = null; addDeviceIdleModeListener a14 = null; removeDeviceIdleModeListener a15 = null; OnDeviceIdleModeChangedListener a16 = null; DeviceIdleModeListener a17 = null; getPowerSaveModeLocationFactor a18 = null; isLocationPowerSaveModeEnabled a19 = null; ThermalStatusListener a20 = null; getThermalStatus a21 = null; isThermalStatusSupported a22 = null; batteryManager a23 = null; powerManager a24 = null; wakeLock a25 = null; battery a26 = null; power a27 = null; level a28 = null; scale a29 = null; health a30 = null; plugged a31 = null; temperature a32 = null; voltage a33 = null; capacity a34 = null; android a35 = null; androidx a36 = null; os a37 = null; hardware a38 = null; getBatteryLevel a39 = null; isBatteryLow a40 = null; ACTION_BATTERY a41 = null; ACTION_POWER a42 = null; BATTERY_LEVEL a43 = null; POWER_SAVE_MODE a44 = null; acquire a45 = null; isHeld a46 = null; release a47 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("UIDevice", "nil", "nil", "nil", "nil", "NSProcessInfo", "nil", "BOOL", "YES"),
            keywords("UIDevice *a0 = nil; ACTION_BATTERY_CHANGED *a1 = nil; foundation *a2 = nil; batteryManager *a3 = nil; NSProcessInfo *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UIDevice *a0 = nil; ACTION_BATTERY_CHANGED *a1 = nil; foundation *a2 = nil; batteryManager *a3 = nil; NSProcessInfo *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("UIDevice", "nil", "nil", "nil", "nil", "NSProcessInfo", "nil", "BOOL", "YES"),
            keywords("UIDevice *a0 = nil; ACTION_BATTERY_CHANGED *a1 = nil; foundation *a2 = nil; batteryManager *a3 = nil; NSProcessInfo *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("UIDevice *a0 = nil; ACTION_BATTERY_CHANGED *a1 = nil; foundation *a2 = nil; batteryManager *a3 = nil; NSProcessInfo *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun powerdeep444DartCsHtmlPythonConfirm() {
        // v0.1.444 powerdeep audit: Dart AccelerometerEvent dyes as before and onSensorChanged stays plain, C# Accelerometer dyes as before; HTML data-power dyes as before, Python onSensorChanged stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "Battery", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Battery = x; var a1: ACTION_BATTERY_CHANGED = x; var a2: flutter = x; var a3: dart = x; var a4: batteryManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Battery = x; var a1: ACTION_BATTERY_CHANGED = x; var a2: flutter = x; var a3: dart = x; var a4: batteryManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "Battery", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Battery = x; var a1: ACTION_BATTERY_CHANGED = x; var a2: flutter = x; var a3: dart = x; var a4: batteryManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Battery = x; var a1: ACTION_BATTERY_CHANGED = x; var a2: flutter = x; var a3: dart = x; var a4: batteryManager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("Battery", "null", "PowerManager", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Battery a0 = null; PowerManager a1 = null; ACTION_BATTERY_CHANGED a2 = null; windows a3 = null; system a4 = null; batteryManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Battery a0 = null; PowerManager a1 = null; ACTION_BATTERY_CHANGED a2 = null; windows a3 = null; system a4 = null; batteryManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("Battery", "null", "PowerManager", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Battery a0 = null; PowerManager a1 = null; ACTION_BATTERY_CHANGED a2 = null; windows a3 = null; system a4 = null; batteryManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Battery a0 = null; PowerManager a1 = null; ACTION_BATTERY_CHANGED a2 = null; windows a3 = null; system a4 = null; batteryManager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-battery", "battery", "</div", "<script", "</script"),
            keywords("<div data-battery=\"secret\" battery=\"x\"></div><script>const a = battery;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-battery=\"secret\" battery=\"x\"></div><script>const a = battery;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-battery", "battery", "</div", "<script", "</script"),
            keywords("<div data-battery=\"secret\" battery=\"x\"></div><script>const a = battery;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-battery=\"secret\" battery=\"x\"></div><script>const a = battery;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = ACTION_BATTERY_CHANGED\nb = batteryManager\nc = BatteryManager\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ACTION_BATTERY_CHANGED\nb = batteryManager\nc = BatteryManager\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = ACTION_BATTERY_CHANGED\nb = batteryManager\nc = BatteryManager\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = ACTION_BATTERY_CHANGED\nb = batteryManager\nc = BatteryManager\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: PowerDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PowerDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 444\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 444\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 444\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 444\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = PowerDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PowerDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 444; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 444; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 444\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 444\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 444\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 444\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 444; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 444; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 444; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 444; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: PowerDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PowerDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 444\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 444\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 444\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 444\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = PowerDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PowerDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 444; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 444; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 444\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 444\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 444\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 444\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 444; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 444; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 444; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 444; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("PowerDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PowerDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("PowerDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PowerDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
