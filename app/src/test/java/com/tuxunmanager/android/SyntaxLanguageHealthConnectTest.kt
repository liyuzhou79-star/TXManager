package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageHealthConnectTest: healthconnect audit tests
 * in v0.1.427 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageHealthConnectTest {

    @Test
    fun healthconnect427KotlinJavaScala() {
        // v0.1.427 healthconnect audit: Kotlin ChangesTokenRequest and PermissionController, Java Length, Scala ChangesTokenRequest, HealthConnectClient dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "HealthConnectClient", "val", "StepsRecord", "val", "HeartRateRecord", "val", "SleepSessionRecord", "val", "ReadRecordsRequest", "val", "ChangesTokenRequest", "val", "HealthConnectFeatures", "val", "PermissionController", "val", "BasalBodyTemperatureRecord", "val", "BasalMetabolicRateRecord", "val", "PlannedExerciseSessionRecord", "val", "MindfulnessSessionRecord", "val", "ActivityIntensityRecord", "val", "Length", "val", "Mass", "val", "Energy", "val", "Power", "val", "Temperature", "val", "Volume", "val", "Percentage", "val", "Pressure", "val", "BloodGlucose", "val", "TemperatureDelta", "val", "MedicalResource", "val", "FhirResource", "val", "FhirVersion", "val", "MedicalDataSource", "val", "ExerciseType", "val", "MealType", "val", "insertRecords", "val", "updateRecords", "val", "deleteRecords", "val", "readRecord", "val", "readRecords", "val", "aggregate", "val", "aggregateGroupByDuration", "val", "aggregateGroupByPeriod", "val", "getChangesToken", "val", "getChanges", "val", "getGrantedPermissions", "val", "revokeAllPermissions", "val", "getSdkStatus", "val", "getReadPermission", "val", "getWritePermission", "val", "createRequestPermissionResultContract", "val", "SDK_AVAILABLE", "val", "SDK_UNAVAILABLE", "val", "SDK_UNAVAILABLE_PROVIDER_UPDATE_REQUIRED", "val", "DEFAULT_PROVIDER_PACKAGE_NAME", "val", "PERMISSION_READ_HEALTH_DATA_IN_BACKGROUND", "val", "PERMISSION_READ_HEALTH_DATA_HISTORY", "val", "PERMISSION_WRITE_EXERCISE_ROUTE", "val", "PERMISSION_READ_EXERCISE_ROUTE", "val", "COUNT_TOTAL", "val", "DISTANCE_TOTAL", "val", "ENERGY_TOTAL", "val", "ACTIVE_CALORIES_TOTAL", "val", "BPM_AVG", "val", "BPM_MIN", "val", "BPM_MAX", "val", "MEASUREMENTS_COUNT", "val", "STAGE_TYPE_AWAKE", "val", "STAGE_TYPE_SLEEPING", "val", "STAGE_TYPE_OUT_OF_BED", "val", "STAGE_TYPE_LIGHT", "val", "STAGE_TYPE_DEEP", "val", "STAGE_TYPE_REM", "val", "STAGE_TYPE_AWAKE_IN_BED", "val", "STAGE_TYPE_UNKNOWN", "val", "MEAL_TYPE_BREAKFAST", "val", "MEAL_TYPE_LUNCH", "val", "MEAL_TYPE_DINNER", "val", "MEAL_TYPE_SNACK", "val", "EXERCISE_TYPE_RUNNING", "val", "EXERCISE_TYPE_WALKING", "val", "EXERCISE_TYPE_BIKING", "val", "EXERCISE_TYPE_YOGA", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: HealthConnectClient = x; val a1: StepsRecord = x; val a2: HeartRateRecord = x; val a3: SleepSessionRecord = x; val a4: ReadRecordsRequest = x; val a5: ChangesTokenRequest = x; val a6: HealthConnectFeatures = x; val a7: PermissionController = x; val a8: BasalBodyTemperatureRecord = x; val a9: BasalMetabolicRateRecord = x; val a10: PlannedExerciseSessionRecord = x; val a11: MindfulnessSessionRecord = x; val a12: ActivityIntensityRecord = x; val a13: Length = x; val a14: Mass = x; val a15: Energy = x; val a16: Power = x; val a17: Temperature = x; val a18: Volume = x; val a19: Percentage = x; val a20: Pressure = x; val a21: BloodGlucose = x; val a22: TemperatureDelta = x; val a23: MedicalResource = x; val a24: FhirResource = x; val a25: FhirVersion = x; val a26: MedicalDataSource = x; val a27: ExerciseType = x; val a28: MealType = x; val a29: insertRecords = x; val a30: updateRecords = x; val a31: deleteRecords = x; val a32: readRecord = x; val a33: readRecords = x; val a34: aggregate = x; val a35: aggregateGroupByDuration = x; val a36: aggregateGroupByPeriod = x; val a37: getChangesToken = x; val a38: getChanges = x; val a39: getGrantedPermissions = x; val a40: revokeAllPermissions = x; val a41: getSdkStatus = x; val a42: getReadPermission = x; val a43: getWritePermission = x; val a44: createRequestPermissionResultContract = x; val a45: SDK_AVAILABLE = x; val a46: SDK_UNAVAILABLE = x; val a47: SDK_UNAVAILABLE_PROVIDER_UPDATE_REQUIRED = x; val a48: DEFAULT_PROVIDER_PACKAGE_NAME = x; val a49: PERMISSION_READ_HEALTH_DATA_IN_BACKGROUND = x; val a50: PERMISSION_READ_HEALTH_DATA_HISTORY = x; val a51: PERMISSION_WRITE_EXERCISE_ROUTE = x; val a52: PERMISSION_READ_EXERCISE_ROUTE = x; val a53: COUNT_TOTAL = x; val a54: DISTANCE_TOTAL = x; val a55: ENERGY_TOTAL = x; val a56: ACTIVE_CALORIES_TOTAL = x; val a57: BPM_AVG = x; val a58: BPM_MIN = x; val a59: BPM_MAX = x; val a60: MEASUREMENTS_COUNT = x; val a61: STAGE_TYPE_AWAKE = x; val a62: STAGE_TYPE_SLEEPING = x; val a63: STAGE_TYPE_OUT_OF_BED = x; val a64: STAGE_TYPE_LIGHT = x; val a65: STAGE_TYPE_DEEP = x; val a66: STAGE_TYPE_REM = x; val a67: STAGE_TYPE_AWAKE_IN_BED = x; val a68: STAGE_TYPE_UNKNOWN = x; val a69: MEAL_TYPE_BREAKFAST = x; val a70: MEAL_TYPE_LUNCH = x; val a71: MEAL_TYPE_DINNER = x; val a72: MEAL_TYPE_SNACK = x; val a73: EXERCISE_TYPE_RUNNING = x; val a74: EXERCISE_TYPE_WALKING = x; val a75: EXERCISE_TYPE_BIKING = x; val a76: EXERCISE_TYPE_YOGA = x; val a77: health = x; val a78: steps = x; val a79: record = x; val a80: android = x; val a81: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: HealthConnectClient = x; val a1: StepsRecord = x; val a2: HeartRateRecord = x; val a3: SleepSessionRecord = x; val a4: ReadRecordsRequest = x; val a5: ChangesTokenRequest = x; val a6: HealthConnectFeatures = x; val a7: PermissionController = x; val a8: BasalBodyTemperatureRecord = x; val a9: BasalMetabolicRateRecord = x; val a10: PlannedExerciseSessionRecord = x; val a11: MindfulnessSessionRecord = x; val a12: ActivityIntensityRecord = x; val a13: Length = x; val a14: Mass = x; val a15: Energy = x; val a16: Power = x; val a17: Temperature = x; val a18: Volume = x; val a19: Percentage = x; val a20: Pressure = x; val a21: BloodGlucose = x; val a22: TemperatureDelta = x; val a23: MedicalResource = x; val a24: FhirResource = x; val a25: FhirVersion = x; val a26: MedicalDataSource = x; val a27: ExerciseType = x; val a28: MealType = x; val a29: insertRecords = x; val a30: updateRecords = x; val a31: deleteRecords = x; val a32: readRecord = x; val a33: readRecords = x; val a34: aggregate = x; val a35: aggregateGroupByDuration = x; val a36: aggregateGroupByPeriod = x; val a37: getChangesToken = x; val a38: getChanges = x; val a39: getGrantedPermissions = x; val a40: revokeAllPermissions = x; val a41: getSdkStatus = x; val a42: getReadPermission = x; val a43: getWritePermission = x; val a44: createRequestPermissionResultContract = x; val a45: SDK_AVAILABLE = x; val a46: SDK_UNAVAILABLE = x; val a47: SDK_UNAVAILABLE_PROVIDER_UPDATE_REQUIRED = x; val a48: DEFAULT_PROVIDER_PACKAGE_NAME = x; val a49: PERMISSION_READ_HEALTH_DATA_IN_BACKGROUND = x; val a50: PERMISSION_READ_HEALTH_DATA_HISTORY = x; val a51: PERMISSION_WRITE_EXERCISE_ROUTE = x; val a52: PERMISSION_READ_EXERCISE_ROUTE = x; val a53: COUNT_TOTAL = x; val a54: DISTANCE_TOTAL = x; val a55: ENERGY_TOTAL = x; val a56: ACTIVE_CALORIES_TOTAL = x; val a57: BPM_AVG = x; val a58: BPM_MIN = x; val a59: BPM_MAX = x; val a60: MEASUREMENTS_COUNT = x; val a61: STAGE_TYPE_AWAKE = x; val a62: STAGE_TYPE_SLEEPING = x; val a63: STAGE_TYPE_OUT_OF_BED = x; val a64: STAGE_TYPE_LIGHT = x; val a65: STAGE_TYPE_DEEP = x; val a66: STAGE_TYPE_REM = x; val a67: STAGE_TYPE_AWAKE_IN_BED = x; val a68: STAGE_TYPE_UNKNOWN = x; val a69: MEAL_TYPE_BREAKFAST = x; val a70: MEAL_TYPE_LUNCH = x; val a71: MEAL_TYPE_DINNER = x; val a72: MEAL_TYPE_SNACK = x; val a73: EXERCISE_TYPE_RUNNING = x; val a74: EXERCISE_TYPE_WALKING = x; val a75: EXERCISE_TYPE_BIKING = x; val a76: EXERCISE_TYPE_YOGA = x; val a77: health = x; val a78: steps = x; val a79: record = x; val a80: android = x; val a81: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: healthConnect = x; val a1: stepsRecord = x; val a2: heartRate = x; val a3: sleepSession = x; val a4: health = x; val a5: steps = x; val a6: record = x; val a7: recordCount = x; val a8: stepCount = x; val a9: heartRateBpm = x; val a10: sleepStage = x; val a11: exerciseType = x; val a12: mealType = x; val a13: HealthDataCategory = x; val a14: StepsDelta = x; val a15: HeartRateBpm = x; val a16: WeightKg = x; val a17: HKHealthStore = x; val a18: HKQuantity = x; val a19: getCount = x; val a20: getValue = x; val a21: getStartTime = x; val a22: getEndTime = x; val a23: insertRecord = x; val a24: deleteRecord = x; val a25: readHealthData = x; val a26: requestPermissions = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: healthConnect = x; val a1: stepsRecord = x; val a2: heartRate = x; val a3: sleepSession = x; val a4: health = x; val a5: steps = x; val a6: record = x; val a7: recordCount = x; val a8: stepCount = x; val a9: heartRateBpm = x; val a10: sleepStage = x; val a11: exerciseType = x; val a12: mealType = x; val a13: HealthDataCategory = x; val a14: StepsDelta = x; val a15: HeartRateBpm = x; val a16: WeightKg = x; val a17: HKHealthStore = x; val a18: HKQuantity = x; val a19: getCount = x; val a20: getValue = x; val a21: getStartTime = x; val a22: getEndTime = x; val a23: insertRecord = x; val a24: deleteRecord = x; val a25: readHealthData = x; val a26: requestPermissions = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("HealthConnectClient", "null", "StepsRecord", "null", "HeartRateRecord", "null", "SleepSessionRecord", "null", "ReadRecordsRequest", "null", "ChangesTokenRequest", "null", "HealthConnectFeatures", "null", "PermissionController", "null", "BasalBodyTemperatureRecord", "null", "BasalMetabolicRateRecord", "null", "PlannedExerciseSessionRecord", "null", "MindfulnessSessionRecord", "null", "ActivityIntensityRecord", "null", "Length", "null", "Mass", "null", "Energy", "null", "Power", "null", "Temperature", "null", "Volume", "null", "Percentage", "null", "Pressure", "null", "BloodGlucose", "null", "TemperatureDelta", "null", "MedicalResource", "null", "FhirResource", "null", "FhirVersion", "null", "MedicalDataSource", "null", "ExerciseType", "null", "MealType", "null", "insertRecords", "null", "updateRecords", "null", "deleteRecords", "null", "readRecord", "null", "readRecords", "null", "aggregate", "null", "aggregateGroupByDuration", "null", "aggregateGroupByPeriod", "null", "getChangesToken", "null", "getChanges", "null", "getGrantedPermissions", "null", "revokeAllPermissions", "null", "getSdkStatus", "null", "getReadPermission", "null", "getWritePermission", "null", "createRequestPermissionResultContract", "null", "SDK_AVAILABLE", "null", "SDK_UNAVAILABLE", "null", "SDK_UNAVAILABLE_PROVIDER_UPDATE_REQUIRED", "null", "DEFAULT_PROVIDER_PACKAGE_NAME", "null", "PERMISSION_READ_HEALTH_DATA_IN_BACKGROUND", "null", "PERMISSION_READ_HEALTH_DATA_HISTORY", "null", "PERMISSION_WRITE_EXERCISE_ROUTE", "null", "PERMISSION_READ_EXERCISE_ROUTE", "null", "COUNT_TOTAL", "null", "DISTANCE_TOTAL", "null", "ENERGY_TOTAL", "null", "ACTIVE_CALORIES_TOTAL", "null", "BPM_AVG", "null", "BPM_MIN", "null", "BPM_MAX", "null", "MEASUREMENTS_COUNT", "null", "STAGE_TYPE_AWAKE", "null", "STAGE_TYPE_SLEEPING", "null", "STAGE_TYPE_OUT_OF_BED", "null", "STAGE_TYPE_LIGHT", "null", "STAGE_TYPE_DEEP", "null", "STAGE_TYPE_REM", "null", "STAGE_TYPE_AWAKE_IN_BED", "null", "STAGE_TYPE_UNKNOWN", "null", "MEAL_TYPE_BREAKFAST", "null", "MEAL_TYPE_LUNCH", "null", "MEAL_TYPE_DINNER", "null", "MEAL_TYPE_SNACK", "null", "EXERCISE_TYPE_RUNNING", "null", "EXERCISE_TYPE_WALKING", "null", "EXERCISE_TYPE_BIKING", "null", "EXERCISE_TYPE_YOGA", "null", "null", "null", "record", "null", "null", "null", "boolean", "true"),
            keywords("HealthConnectClient a0 = null; StepsRecord a1 = null; HeartRateRecord a2 = null; SleepSessionRecord a3 = null; ReadRecordsRequest a4 = null; ChangesTokenRequest a5 = null; HealthConnectFeatures a6 = null; PermissionController a7 = null; BasalBodyTemperatureRecord a8 = null; BasalMetabolicRateRecord a9 = null; PlannedExerciseSessionRecord a10 = null; MindfulnessSessionRecord a11 = null; ActivityIntensityRecord a12 = null; Length a13 = null; Mass a14 = null; Energy a15 = null; Power a16 = null; Temperature a17 = null; Volume a18 = null; Percentage a19 = null; Pressure a20 = null; BloodGlucose a21 = null; TemperatureDelta a22 = null; MedicalResource a23 = null; FhirResource a24 = null; FhirVersion a25 = null; MedicalDataSource a26 = null; ExerciseType a27 = null; MealType a28 = null; insertRecords a29 = null; updateRecords a30 = null; deleteRecords a31 = null; readRecord a32 = null; readRecords a33 = null; aggregate a34 = null; aggregateGroupByDuration a35 = null; aggregateGroupByPeriod a36 = null; getChangesToken a37 = null; getChanges a38 = null; getGrantedPermissions a39 = null; revokeAllPermissions a40 = null; getSdkStatus a41 = null; getReadPermission a42 = null; getWritePermission a43 = null; createRequestPermissionResultContract a44 = null; SDK_AVAILABLE a45 = null; SDK_UNAVAILABLE a46 = null; SDK_UNAVAILABLE_PROVIDER_UPDATE_REQUIRED a47 = null; DEFAULT_PROVIDER_PACKAGE_NAME a48 = null; PERMISSION_READ_HEALTH_DATA_IN_BACKGROUND a49 = null; PERMISSION_READ_HEALTH_DATA_HISTORY a50 = null; PERMISSION_WRITE_EXERCISE_ROUTE a51 = null; PERMISSION_READ_EXERCISE_ROUTE a52 = null; COUNT_TOTAL a53 = null; DISTANCE_TOTAL a54 = null; ENERGY_TOTAL a55 = null; ACTIVE_CALORIES_TOTAL a56 = null; BPM_AVG a57 = null; BPM_MIN a58 = null; BPM_MAX a59 = null; MEASUREMENTS_COUNT a60 = null; STAGE_TYPE_AWAKE a61 = null; STAGE_TYPE_SLEEPING a62 = null; STAGE_TYPE_OUT_OF_BED a63 = null; STAGE_TYPE_LIGHT a64 = null; STAGE_TYPE_DEEP a65 = null; STAGE_TYPE_REM a66 = null; STAGE_TYPE_AWAKE_IN_BED a67 = null; STAGE_TYPE_UNKNOWN a68 = null; MEAL_TYPE_BREAKFAST a69 = null; MEAL_TYPE_LUNCH a70 = null; MEAL_TYPE_DINNER a71 = null; MEAL_TYPE_SNACK a72 = null; EXERCISE_TYPE_RUNNING a73 = null; EXERCISE_TYPE_WALKING a74 = null; EXERCISE_TYPE_BIKING a75 = null; EXERCISE_TYPE_YOGA a76 = null; health a77 = null; steps a78 = null; record a79 = null; android a80 = null; androidx a81 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("HealthConnectClient a0 = null; StepsRecord a1 = null; HeartRateRecord a2 = null; SleepSessionRecord a3 = null; ReadRecordsRequest a4 = null; ChangesTokenRequest a5 = null; HealthConnectFeatures a6 = null; PermissionController a7 = null; BasalBodyTemperatureRecord a8 = null; BasalMetabolicRateRecord a9 = null; PlannedExerciseSessionRecord a10 = null; MindfulnessSessionRecord a11 = null; ActivityIntensityRecord a12 = null; Length a13 = null; Mass a14 = null; Energy a15 = null; Power a16 = null; Temperature a17 = null; Volume a18 = null; Percentage a19 = null; Pressure a20 = null; BloodGlucose a21 = null; TemperatureDelta a22 = null; MedicalResource a23 = null; FhirResource a24 = null; FhirVersion a25 = null; MedicalDataSource a26 = null; ExerciseType a27 = null; MealType a28 = null; insertRecords a29 = null; updateRecords a30 = null; deleteRecords a31 = null; readRecord a32 = null; readRecords a33 = null; aggregate a34 = null; aggregateGroupByDuration a35 = null; aggregateGroupByPeriod a36 = null; getChangesToken a37 = null; getChanges a38 = null; getGrantedPermissions a39 = null; revokeAllPermissions a40 = null; getSdkStatus a41 = null; getReadPermission a42 = null; getWritePermission a43 = null; createRequestPermissionResultContract a44 = null; SDK_AVAILABLE a45 = null; SDK_UNAVAILABLE a46 = null; SDK_UNAVAILABLE_PROVIDER_UPDATE_REQUIRED a47 = null; DEFAULT_PROVIDER_PACKAGE_NAME a48 = null; PERMISSION_READ_HEALTH_DATA_IN_BACKGROUND a49 = null; PERMISSION_READ_HEALTH_DATA_HISTORY a50 = null; PERMISSION_WRITE_EXERCISE_ROUTE a51 = null; PERMISSION_READ_EXERCISE_ROUTE a52 = null; COUNT_TOTAL a53 = null; DISTANCE_TOTAL a54 = null; ENERGY_TOTAL a55 = null; ACTIVE_CALORIES_TOTAL a56 = null; BPM_AVG a57 = null; BPM_MIN a58 = null; BPM_MAX a59 = null; MEASUREMENTS_COUNT a60 = null; STAGE_TYPE_AWAKE a61 = null; STAGE_TYPE_SLEEPING a62 = null; STAGE_TYPE_OUT_OF_BED a63 = null; STAGE_TYPE_LIGHT a64 = null; STAGE_TYPE_DEEP a65 = null; STAGE_TYPE_REM a66 = null; STAGE_TYPE_AWAKE_IN_BED a67 = null; STAGE_TYPE_UNKNOWN a68 = null; MEAL_TYPE_BREAKFAST a69 = null; MEAL_TYPE_LUNCH a70 = null; MEAL_TYPE_DINNER a71 = null; MEAL_TYPE_SNACK a72 = null; EXERCISE_TYPE_RUNNING a73 = null; EXERCISE_TYPE_WALKING a74 = null; EXERCISE_TYPE_BIKING a75 = null; EXERCISE_TYPE_YOGA a76 = null; health a77 = null; steps a78 = null; record a79 = null; android a80 = null; androidx a81 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "record", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("healthConnect a0 = null; stepsRecord a1 = null; heartRate a2 = null; sleepSession a3 = null; health a4 = null; steps a5 = null; record a6 = null; recordCount a7 = null; stepCount a8 = null; heartRateBpm a9 = null; sleepStage a10 = null; exerciseType a11 = null; mealType a12 = null; HealthDataCategory a13 = null; StepsDelta a14 = null; HeartRateBpm a15 = null; WeightKg a16 = null; HKHealthStore a17 = null; HKQuantity a18 = null; getCount a19 = null; getValue a20 = null; getStartTime a21 = null; getEndTime a22 = null; insertRecord a23 = null; deleteRecord a24 = null; readHealthData a25 = null; requestPermissions a26 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("healthConnect a0 = null; stepsRecord a1 = null; heartRate a2 = null; sleepSession a3 = null; health a4 = null; steps a5 = null; record a6 = null; recordCount a7 = null; stepCount a8 = null; heartRateBpm a9 = null; sleepStage a10 = null; exerciseType a11 = null; mealType a12 = null; HealthDataCategory a13 = null; StepsDelta a14 = null; HeartRateBpm a15 = null; WeightKg a16 = null; HKHealthStore a17 = null; HKQuantity a18 = null; getCount a19 = null; getValue a20 = null; getStartTime a21 = null; getEndTime a22 = null; insertRecord a23 = null; deleteRecord a24 = null; readHealthData a25 = null; requestPermissions a26 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "HealthConnectClient", "null", "val", "StepsRecord", "null", "val", "HeartRateRecord", "null", "val", "SleepSessionRecord", "null", "val", "ReadRecordsRequest", "null", "val", "ChangesTokenRequest", "null", "val", "HealthConnectFeatures", "null", "val", "PermissionController", "null", "val", "BasalBodyTemperatureRecord", "null", "val", "BasalMetabolicRateRecord", "null", "val", "PlannedExerciseSessionRecord", "null", "val", "MindfulnessSessionRecord", "null", "val", "ActivityIntensityRecord", "null", "val", "Length", "null", "val", "Mass", "null", "val", "Energy", "null", "val", "Power", "null", "val", "Temperature", "null", "val", "Volume", "null", "val", "Percentage", "null", "val", "Pressure", "null", "val", "BloodGlucose", "null", "val", "TemperatureDelta", "null", "val", "MedicalResource", "null", "val", "FhirResource", "null", "val", "FhirVersion", "null", "val", "MedicalDataSource", "null", "val", "ExerciseType", "null", "val", "MealType", "null", "val", "insertRecords", "null", "val", "updateRecords", "null", "val", "deleteRecords", "null", "val", "readRecord", "null", "val", "readRecords", "null", "val", "aggregate", "null", "val", "aggregateGroupByDuration", "null", "val", "aggregateGroupByPeriod", "null", "val", "getChangesToken", "null", "val", "getChanges", "null", "val", "getGrantedPermissions", "null", "val", "revokeAllPermissions", "null", "val", "getSdkStatus", "null", "val", "getReadPermission", "null", "val", "getWritePermission", "null", "val", "createRequestPermissionResultContract", "null", "val", "SDK_AVAILABLE", "null", "val", "SDK_UNAVAILABLE", "null", "val", "SDK_UNAVAILABLE_PROVIDER_UPDATE_REQUIRED", "null", "val", "DEFAULT_PROVIDER_PACKAGE_NAME", "null", "val", "PERMISSION_READ_HEALTH_DATA_IN_BACKGROUND", "null", "val", "PERMISSION_READ_HEALTH_DATA_HISTORY", "null", "val", "PERMISSION_WRITE_EXERCISE_ROUTE", "null", "val", "PERMISSION_READ_EXERCISE_ROUTE", "null", "val", "COUNT_TOTAL", "null", "val", "DISTANCE_TOTAL", "null", "val", "ENERGY_TOTAL", "null", "val", "ACTIVE_CALORIES_TOTAL", "null", "val", "BPM_AVG", "null", "val", "BPM_MIN", "null", "val", "BPM_MAX", "null", "val", "MEASUREMENTS_COUNT", "null", "val", "STAGE_TYPE_AWAKE", "null", "val", "STAGE_TYPE_SLEEPING", "null", "val", "STAGE_TYPE_OUT_OF_BED", "null", "val", "STAGE_TYPE_LIGHT", "null", "val", "STAGE_TYPE_DEEP", "null", "val", "STAGE_TYPE_REM", "null", "val", "STAGE_TYPE_AWAKE_IN_BED", "null", "val", "STAGE_TYPE_UNKNOWN", "null", "val", "MEAL_TYPE_BREAKFAST", "null", "val", "MEAL_TYPE_LUNCH", "null", "val", "MEAL_TYPE_DINNER", "null", "val", "MEAL_TYPE_SNACK", "null", "val", "EXERCISE_TYPE_RUNNING", "null", "val", "EXERCISE_TYPE_WALKING", "null", "val", "EXERCISE_TYPE_BIKING", "null", "val", "EXERCISE_TYPE_YOGA", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: HealthConnectClient = null; val a1: StepsRecord = null; val a2: HeartRateRecord = null; val a3: SleepSessionRecord = null; val a4: ReadRecordsRequest = null; val a5: ChangesTokenRequest = null; val a6: HealthConnectFeatures = null; val a7: PermissionController = null; val a8: BasalBodyTemperatureRecord = null; val a9: BasalMetabolicRateRecord = null; val a10: PlannedExerciseSessionRecord = null; val a11: MindfulnessSessionRecord = null; val a12: ActivityIntensityRecord = null; val a13: Length = null; val a14: Mass = null; val a15: Energy = null; val a16: Power = null; val a17: Temperature = null; val a18: Volume = null; val a19: Percentage = null; val a20: Pressure = null; val a21: BloodGlucose = null; val a22: TemperatureDelta = null; val a23: MedicalResource = null; val a24: FhirResource = null; val a25: FhirVersion = null; val a26: MedicalDataSource = null; val a27: ExerciseType = null; val a28: MealType = null; val a29: insertRecords = null; val a30: updateRecords = null; val a31: deleteRecords = null; val a32: readRecord = null; val a33: readRecords = null; val a34: aggregate = null; val a35: aggregateGroupByDuration = null; val a36: aggregateGroupByPeriod = null; val a37: getChangesToken = null; val a38: getChanges = null; val a39: getGrantedPermissions = null; val a40: revokeAllPermissions = null; val a41: getSdkStatus = null; val a42: getReadPermission = null; val a43: getWritePermission = null; val a44: createRequestPermissionResultContract = null; val a45: SDK_AVAILABLE = null; val a46: SDK_UNAVAILABLE = null; val a47: SDK_UNAVAILABLE_PROVIDER_UPDATE_REQUIRED = null; val a48: DEFAULT_PROVIDER_PACKAGE_NAME = null; val a49: PERMISSION_READ_HEALTH_DATA_IN_BACKGROUND = null; val a50: PERMISSION_READ_HEALTH_DATA_HISTORY = null; val a51: PERMISSION_WRITE_EXERCISE_ROUTE = null; val a52: PERMISSION_READ_EXERCISE_ROUTE = null; val a53: COUNT_TOTAL = null; val a54: DISTANCE_TOTAL = null; val a55: ENERGY_TOTAL = null; val a56: ACTIVE_CALORIES_TOTAL = null; val a57: BPM_AVG = null; val a58: BPM_MIN = null; val a59: BPM_MAX = null; val a60: MEASUREMENTS_COUNT = null; val a61: STAGE_TYPE_AWAKE = null; val a62: STAGE_TYPE_SLEEPING = null; val a63: STAGE_TYPE_OUT_OF_BED = null; val a64: STAGE_TYPE_LIGHT = null; val a65: STAGE_TYPE_DEEP = null; val a66: STAGE_TYPE_REM = null; val a67: STAGE_TYPE_AWAKE_IN_BED = null; val a68: STAGE_TYPE_UNKNOWN = null; val a69: MEAL_TYPE_BREAKFAST = null; val a70: MEAL_TYPE_LUNCH = null; val a71: MEAL_TYPE_DINNER = null; val a72: MEAL_TYPE_SNACK = null; val a73: EXERCISE_TYPE_RUNNING = null; val a74: EXERCISE_TYPE_WALKING = null; val a75: EXERCISE_TYPE_BIKING = null; val a76: EXERCISE_TYPE_YOGA = null; val a77: health = null; val a78: steps = null; val a79: record = null; val a80: android = null; val a81: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: HealthConnectClient = null; val a1: StepsRecord = null; val a2: HeartRateRecord = null; val a3: SleepSessionRecord = null; val a4: ReadRecordsRequest = null; val a5: ChangesTokenRequest = null; val a6: HealthConnectFeatures = null; val a7: PermissionController = null; val a8: BasalBodyTemperatureRecord = null; val a9: BasalMetabolicRateRecord = null; val a10: PlannedExerciseSessionRecord = null; val a11: MindfulnessSessionRecord = null; val a12: ActivityIntensityRecord = null; val a13: Length = null; val a14: Mass = null; val a15: Energy = null; val a16: Power = null; val a17: Temperature = null; val a18: Volume = null; val a19: Percentage = null; val a20: Pressure = null; val a21: BloodGlucose = null; val a22: TemperatureDelta = null; val a23: MedicalResource = null; val a24: FhirResource = null; val a25: FhirVersion = null; val a26: MedicalDataSource = null; val a27: ExerciseType = null; val a28: MealType = null; val a29: insertRecords = null; val a30: updateRecords = null; val a31: deleteRecords = null; val a32: readRecord = null; val a33: readRecords = null; val a34: aggregate = null; val a35: aggregateGroupByDuration = null; val a36: aggregateGroupByPeriod = null; val a37: getChangesToken = null; val a38: getChanges = null; val a39: getGrantedPermissions = null; val a40: revokeAllPermissions = null; val a41: getSdkStatus = null; val a42: getReadPermission = null; val a43: getWritePermission = null; val a44: createRequestPermissionResultContract = null; val a45: SDK_AVAILABLE = null; val a46: SDK_UNAVAILABLE = null; val a47: SDK_UNAVAILABLE_PROVIDER_UPDATE_REQUIRED = null; val a48: DEFAULT_PROVIDER_PACKAGE_NAME = null; val a49: PERMISSION_READ_HEALTH_DATA_IN_BACKGROUND = null; val a50: PERMISSION_READ_HEALTH_DATA_HISTORY = null; val a51: PERMISSION_WRITE_EXERCISE_ROUTE = null; val a52: PERMISSION_READ_EXERCISE_ROUTE = null; val a53: COUNT_TOTAL = null; val a54: DISTANCE_TOTAL = null; val a55: ENERGY_TOTAL = null; val a56: ACTIVE_CALORIES_TOTAL = null; val a57: BPM_AVG = null; val a58: BPM_MIN = null; val a59: BPM_MAX = null; val a60: MEASUREMENTS_COUNT = null; val a61: STAGE_TYPE_AWAKE = null; val a62: STAGE_TYPE_SLEEPING = null; val a63: STAGE_TYPE_OUT_OF_BED = null; val a64: STAGE_TYPE_LIGHT = null; val a65: STAGE_TYPE_DEEP = null; val a66: STAGE_TYPE_REM = null; val a67: STAGE_TYPE_AWAKE_IN_BED = null; val a68: STAGE_TYPE_UNKNOWN = null; val a69: MEAL_TYPE_BREAKFAST = null; val a70: MEAL_TYPE_LUNCH = null; val a71: MEAL_TYPE_DINNER = null; val a72: MEAL_TYPE_SNACK = null; val a73: EXERCISE_TYPE_RUNNING = null; val a74: EXERCISE_TYPE_WALKING = null; val a75: EXERCISE_TYPE_BIKING = null; val a76: EXERCISE_TYPE_YOGA = null; val a77: health = null; val a78: steps = null; val a79: record = null; val a80: android = null; val a81: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: healthConnect = null; val a1: stepsRecord = null; val a2: heartRate = null; val a3: sleepSession = null; val a4: health = null; val a5: steps = null; val a6: record = null; val a7: recordCount = null; val a8: stepCount = null; val a9: heartRateBpm = null; val a10: sleepStage = null; val a11: exerciseType = null; val a12: mealType = null; val a13: HealthDataCategory = null; val a14: StepsDelta = null; val a15: HeartRateBpm = null; val a16: WeightKg = null; val a17: HKHealthStore = null; val a18: HKQuantity = null; val a19: getCount = null; val a20: getValue = null; val a21: getStartTime = null; val a22: getEndTime = null; val a23: insertRecord = null; val a24: deleteRecord = null; val a25: readHealthData = null; val a26: requestPermissions = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: healthConnect = null; val a1: stepsRecord = null; val a2: heartRate = null; val a3: sleepSession = null; val a4: health = null; val a5: steps = null; val a6: record = null; val a7: recordCount = null; val a8: stepCount = null; val a9: heartRateBpm = null; val a10: sleepStage = null; val a11: exerciseType = null; val a12: mealType = null; val a13: HealthDataCategory = null; val a14: StepsDelta = null; val a15: HeartRateBpm = null; val a16: WeightKg = null; val a17: HKHealthStore = null; val a18: HKQuantity = null; val a19: getCount = null; val a20: getValue = null; val a21: getStartTime = null; val a22: getEndTime = null; val a23: insertRecord = null; val a24: deleteRecord = null; val a25: readHealthData = null; val a26: requestPermissions = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun healthconnect427JsSwiftGroovyObjc() {
        // v0.1.427 healthconnect audit: JS HealthConnectClient stays plain and window dyes as before, Swift HKHealthStore dyes as before, Groovy PermissionController dyes, ObjC HKHealthStore dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = HealthConnectClient; const a1 = window; const a2 = navigator; const a3 = health; const a4 = steps; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = HealthConnectClient; const a1 = window; const a2 = navigator; const a3 = health; const a4 = steps; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = HealthConnectClient; const a1 = window; const a2 = navigator; const a3 = health; const a4 = steps; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = HealthConnectClient; const a1 = window; const a2 = navigator; const a3 = health; const a4 = steps; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: HealthConnectClient = x; let a1: window = x; let a2: navigator = x; let a3: health = x; let a4: steps = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: HealthConnectClient = x; let a1: window = x; let a2: navigator = x; let a3: health = x; let a4: steps = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: HealthConnectClient = x; let a1: window = x; let a2: navigator = x; let a3: health = x; let a4: steps = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: HealthConnectClient = x; let a1: window = x; let a2: navigator = x; let a3: health = x; let a4: steps = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "HKHealthStore", "var", "HKQuantity", "var", "HKWorkout", "var", "var", "var", "let", "true"),
            keywords("var a0: HKHealthStore = x; var a1: HKQuantity = x; var a2: HKWorkout = x; var a3: HealthConnectClient = x; var a4: foundation = x; var a5: health = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: HKHealthStore = x; var a1: HKQuantity = x; var a2: HKWorkout = x; var a3: HealthConnectClient = x; var a4: foundation = x; var a5: health = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "HKHealthStore", "var", "HKQuantity", "var", "HKWorkout", "var", "var", "var", "let", "true"),
            keywords("var a0: HKHealthStore = x; var a1: HKQuantity = x; var a2: HKWorkout = x; var a3: HealthConnectClient = x; var a4: foundation = x; var a5: health = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: HKHealthStore = x; var a1: HKQuantity = x; var a2: HKWorkout = x; var a3: HealthConnectClient = x; var a4: foundation = x; var a5: health = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("HealthConnectClient", "null", "StepsRecord", "null", "HeartRateRecord", "null", "SleepSessionRecord", "null", "ReadRecordsRequest", "null", "ChangesTokenRequest", "null", "HealthConnectFeatures", "null", "PermissionController", "null", "BasalBodyTemperatureRecord", "null", "BasalMetabolicRateRecord", "null", "PlannedExerciseSessionRecord", "null", "MindfulnessSessionRecord", "null", "ActivityIntensityRecord", "null", "Length", "null", "Mass", "null", "Energy", "null", "Power", "null", "Temperature", "null", "Volume", "null", "Percentage", "null", "Pressure", "null", "BloodGlucose", "null", "TemperatureDelta", "null", "MedicalResource", "null", "FhirResource", "null", "FhirVersion", "null", "MedicalDataSource", "null", "ExerciseType", "null", "MealType", "null", "insertRecords", "null", "updateRecords", "null", "deleteRecords", "null", "readRecord", "null", "readRecords", "null", "aggregate", "null", "aggregateGroupByDuration", "null", "aggregateGroupByPeriod", "null", "getChangesToken", "null", "getChanges", "null", "getGrantedPermissions", "null", "revokeAllPermissions", "null", "getSdkStatus", "null", "getReadPermission", "null", "getWritePermission", "null", "createRequestPermissionResultContract", "null", "SDK_AVAILABLE", "null", "SDK_UNAVAILABLE", "null", "SDK_UNAVAILABLE_PROVIDER_UPDATE_REQUIRED", "null", "DEFAULT_PROVIDER_PACKAGE_NAME", "null", "PERMISSION_READ_HEALTH_DATA_IN_BACKGROUND", "null", "PERMISSION_READ_HEALTH_DATA_HISTORY", "null", "PERMISSION_WRITE_EXERCISE_ROUTE", "null", "PERMISSION_READ_EXERCISE_ROUTE", "null", "COUNT_TOTAL", "null", "DISTANCE_TOTAL", "null", "ENERGY_TOTAL", "null", "ACTIVE_CALORIES_TOTAL", "null", "BPM_AVG", "null", "BPM_MIN", "null", "BPM_MAX", "null", "MEASUREMENTS_COUNT", "null", "STAGE_TYPE_AWAKE", "null", "STAGE_TYPE_SLEEPING", "null", "STAGE_TYPE_OUT_OF_BED", "null", "STAGE_TYPE_LIGHT", "null", "STAGE_TYPE_DEEP", "null", "STAGE_TYPE_REM", "null", "STAGE_TYPE_AWAKE_IN_BED", "null", "STAGE_TYPE_UNKNOWN", "null", "MEAL_TYPE_BREAKFAST", "null", "MEAL_TYPE_LUNCH", "null", "MEAL_TYPE_DINNER", "null", "MEAL_TYPE_SNACK", "null", "EXERCISE_TYPE_RUNNING", "null", "EXERCISE_TYPE_WALKING", "null", "EXERCISE_TYPE_BIKING", "null", "EXERCISE_TYPE_YOGA", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("HealthConnectClient a0 = null; StepsRecord a1 = null; HeartRateRecord a2 = null; SleepSessionRecord a3 = null; ReadRecordsRequest a4 = null; ChangesTokenRequest a5 = null; HealthConnectFeatures a6 = null; PermissionController a7 = null; BasalBodyTemperatureRecord a8 = null; BasalMetabolicRateRecord a9 = null; PlannedExerciseSessionRecord a10 = null; MindfulnessSessionRecord a11 = null; ActivityIntensityRecord a12 = null; Length a13 = null; Mass a14 = null; Energy a15 = null; Power a16 = null; Temperature a17 = null; Volume a18 = null; Percentage a19 = null; Pressure a20 = null; BloodGlucose a21 = null; TemperatureDelta a22 = null; MedicalResource a23 = null; FhirResource a24 = null; FhirVersion a25 = null; MedicalDataSource a26 = null; ExerciseType a27 = null; MealType a28 = null; insertRecords a29 = null; updateRecords a30 = null; deleteRecords a31 = null; readRecord a32 = null; readRecords a33 = null; aggregate a34 = null; aggregateGroupByDuration a35 = null; aggregateGroupByPeriod a36 = null; getChangesToken a37 = null; getChanges a38 = null; getGrantedPermissions a39 = null; revokeAllPermissions a40 = null; getSdkStatus a41 = null; getReadPermission a42 = null; getWritePermission a43 = null; createRequestPermissionResultContract a44 = null; SDK_AVAILABLE a45 = null; SDK_UNAVAILABLE a46 = null; SDK_UNAVAILABLE_PROVIDER_UPDATE_REQUIRED a47 = null; DEFAULT_PROVIDER_PACKAGE_NAME a48 = null; PERMISSION_READ_HEALTH_DATA_IN_BACKGROUND a49 = null; PERMISSION_READ_HEALTH_DATA_HISTORY a50 = null; PERMISSION_WRITE_EXERCISE_ROUTE a51 = null; PERMISSION_READ_EXERCISE_ROUTE a52 = null; COUNT_TOTAL a53 = null; DISTANCE_TOTAL a54 = null; ENERGY_TOTAL a55 = null; ACTIVE_CALORIES_TOTAL a56 = null; BPM_AVG a57 = null; BPM_MIN a58 = null; BPM_MAX a59 = null; MEASUREMENTS_COUNT a60 = null; STAGE_TYPE_AWAKE a61 = null; STAGE_TYPE_SLEEPING a62 = null; STAGE_TYPE_OUT_OF_BED a63 = null; STAGE_TYPE_LIGHT a64 = null; STAGE_TYPE_DEEP a65 = null; STAGE_TYPE_REM a66 = null; STAGE_TYPE_AWAKE_IN_BED a67 = null; STAGE_TYPE_UNKNOWN a68 = null; MEAL_TYPE_BREAKFAST a69 = null; MEAL_TYPE_LUNCH a70 = null; MEAL_TYPE_DINNER a71 = null; MEAL_TYPE_SNACK a72 = null; EXERCISE_TYPE_RUNNING a73 = null; EXERCISE_TYPE_WALKING a74 = null; EXERCISE_TYPE_BIKING a75 = null; EXERCISE_TYPE_YOGA a76 = null; health a77 = null; steps a78 = null; record a79 = null; android a80 = null; androidx a81 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("HealthConnectClient a0 = null; StepsRecord a1 = null; HeartRateRecord a2 = null; SleepSessionRecord a3 = null; ReadRecordsRequest a4 = null; ChangesTokenRequest a5 = null; HealthConnectFeatures a6 = null; PermissionController a7 = null; BasalBodyTemperatureRecord a8 = null; BasalMetabolicRateRecord a9 = null; PlannedExerciseSessionRecord a10 = null; MindfulnessSessionRecord a11 = null; ActivityIntensityRecord a12 = null; Length a13 = null; Mass a14 = null; Energy a15 = null; Power a16 = null; Temperature a17 = null; Volume a18 = null; Percentage a19 = null; Pressure a20 = null; BloodGlucose a21 = null; TemperatureDelta a22 = null; MedicalResource a23 = null; FhirResource a24 = null; FhirVersion a25 = null; MedicalDataSource a26 = null; ExerciseType a27 = null; MealType a28 = null; insertRecords a29 = null; updateRecords a30 = null; deleteRecords a31 = null; readRecord a32 = null; readRecords a33 = null; aggregate a34 = null; aggregateGroupByDuration a35 = null; aggregateGroupByPeriod a36 = null; getChangesToken a37 = null; getChanges a38 = null; getGrantedPermissions a39 = null; revokeAllPermissions a40 = null; getSdkStatus a41 = null; getReadPermission a42 = null; getWritePermission a43 = null; createRequestPermissionResultContract a44 = null; SDK_AVAILABLE a45 = null; SDK_UNAVAILABLE a46 = null; SDK_UNAVAILABLE_PROVIDER_UPDATE_REQUIRED a47 = null; DEFAULT_PROVIDER_PACKAGE_NAME a48 = null; PERMISSION_READ_HEALTH_DATA_IN_BACKGROUND a49 = null; PERMISSION_READ_HEALTH_DATA_HISTORY a50 = null; PERMISSION_WRITE_EXERCISE_ROUTE a51 = null; PERMISSION_READ_EXERCISE_ROUTE a52 = null; COUNT_TOTAL a53 = null; DISTANCE_TOTAL a54 = null; ENERGY_TOTAL a55 = null; ACTIVE_CALORIES_TOTAL a56 = null; BPM_AVG a57 = null; BPM_MIN a58 = null; BPM_MAX a59 = null; MEASUREMENTS_COUNT a60 = null; STAGE_TYPE_AWAKE a61 = null; STAGE_TYPE_SLEEPING a62 = null; STAGE_TYPE_OUT_OF_BED a63 = null; STAGE_TYPE_LIGHT a64 = null; STAGE_TYPE_DEEP a65 = null; STAGE_TYPE_REM a66 = null; STAGE_TYPE_AWAKE_IN_BED a67 = null; STAGE_TYPE_UNKNOWN a68 = null; MEAL_TYPE_BREAKFAST a69 = null; MEAL_TYPE_LUNCH a70 = null; MEAL_TYPE_DINNER a71 = null; MEAL_TYPE_SNACK a72 = null; EXERCISE_TYPE_RUNNING a73 = null; EXERCISE_TYPE_WALKING a74 = null; EXERCISE_TYPE_BIKING a75 = null; EXERCISE_TYPE_YOGA a76 = null; health a77 = null; steps a78 = null; record a79 = null; android a80 = null; androidx a81 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("healthConnect a0 = null; stepsRecord a1 = null; heartRate a2 = null; sleepSession a3 = null; health a4 = null; steps a5 = null; record a6 = null; recordCount a7 = null; stepCount a8 = null; heartRateBpm a9 = null; sleepStage a10 = null; exerciseType a11 = null; mealType a12 = null; HealthDataCategory a13 = null; StepsDelta a14 = null; HeartRateBpm a15 = null; WeightKg a16 = null; HKHealthStore a17 = null; HKQuantity a18 = null; getCount a19 = null; getValue a20 = null; getStartTime a21 = null; getEndTime a22 = null; insertRecord a23 = null; deleteRecord a24 = null; readHealthData a25 = null; requestPermissions a26 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("healthConnect a0 = null; stepsRecord a1 = null; heartRate a2 = null; sleepSession a3 = null; health a4 = null; steps a5 = null; record a6 = null; recordCount a7 = null; stepCount a8 = null; heartRateBpm a9 = null; sleepStage a10 = null; exerciseType a11 = null; mealType a12 = null; HealthDataCategory a13 = null; StepsDelta a14 = null; HeartRateBpm a15 = null; WeightKg a16 = null; HKHealthStore a17 = null; HKQuantity a18 = null; getCount a19 = null; getValue a20 = null; getStartTime a21 = null; getEndTime a22 = null; insertRecord a23 = null; deleteRecord a24 = null; readHealthData a25 = null; requestPermissions a26 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("HKHealthStore", "nil", "HKQuantity", "nil", "HKWorkout", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("HKHealthStore *a0 = nil; HKQuantity *a1 = nil; HKWorkout *a2 = nil; HealthConnectClient *a3 = nil; foundation *a4 = nil; health *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("HKHealthStore *a0 = nil; HKQuantity *a1 = nil; HKWorkout *a2 = nil; HealthConnectClient *a3 = nil; foundation *a4 = nil; health *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("HKHealthStore", "nil", "HKQuantity", "nil", "HKWorkout", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("HKHealthStore *a0 = nil; HKQuantity *a1 = nil; HKWorkout *a2 = nil; HealthConnectClient *a3 = nil; foundation *a4 = nil; health *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("HKHealthStore *a0 = nil; HKQuantity *a1 = nil; HKWorkout *a2 = nil; HealthConnectClient *a3 = nil; foundation *a4 = nil; health *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun healthconnect427DartCsHtmlPythonConfirm() {
        // v0.1.427 healthconnect audit: Dart Health dyes as before and HealthConnectClient stays plain, C# Fitness dyes as before; HTML data-healthconnect and healthconnect dye as before, Python HealthConnectClient stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "Health", "var", "HealthDataPoint", "var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Health = x; var a1: HealthDataPoint = x; var a2: ImagePicker = x; var a3: HealthConnectClient = x; var a4: flutter = x; var a5: dart = x; var a6: health = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Health = x; var a1: HealthDataPoint = x; var a2: ImagePicker = x; var a3: HealthConnectClient = x; var a4: flutter = x; var a5: dart = x; var a6: health = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "Health", "var", "HealthDataPoint", "var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Health = x; var a1: HealthDataPoint = x; var a2: ImagePicker = x; var a3: HealthConnectClient = x; var a4: flutter = x; var a5: dart = x; var a6: health = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Health = x; var a1: HealthDataPoint = x; var a2: ImagePicker = x; var a3: HealthConnectClient = x; var a4: flutter = x; var a5: dart = x; var a6: health = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("Fitness", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Fitness a0 = null; FileOpenPicker a1 = null; HealthConnectClient a2 = null; windows a3 = null; system a4 = null; health a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Fitness a0 = null; FileOpenPicker a1 = null; HealthConnectClient a2 = null; windows a3 = null; system a4 = null; health a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("Fitness", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Fitness a0 = null; FileOpenPicker a1 = null; HealthConnectClient a2 = null; windows a3 = null; system a4 = null; health a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Fitness a0 = null; FileOpenPicker a1 = null; HealthConnectClient a2 = null; windows a3 = null; system a4 = null; health a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-healthconnect", "healthconnect", "</div", "<script", "</script"),
            keywords("<div data-healthconnect=\"secret\" healthconnect=\"x\"></div><script>const a = healthconnect;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-healthconnect=\"secret\" healthconnect=\"x\"></div><script>const a = healthconnect;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-healthconnect", "healthconnect", "</div", "<script", "</script"),
            keywords("<div data-healthconnect=\"secret\" healthconnect=\"x\"></div><script>const a = healthconnect;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-healthconnect=\"secret\" healthconnect=\"x\"></div><script>const a = healthconnect;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = HealthConnectClient\nb = health\nc = steps\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = HealthConnectClient\nb = health\nc = steps\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = HealthConnectClient\nb = health\nc = steps\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = HealthConnectClient\nb = health\nc = steps\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: HealthConnectScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: HealthConnectScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 427\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 427\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 427\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 427\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = HealthConnectScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = HealthConnectScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 427; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 427; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 427\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 427\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 427\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 427\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 427; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 427; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 427; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 427; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            listOf("let", "let", "true"),
            keywords("let a: HealthConnectScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: HealthConnectScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 427\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 427\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 427\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 427\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = HealthConnectScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = HealthConnectScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 427; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 427; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 427\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 427\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 427\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 427\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 427; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 427; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 427; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 427; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            listOf<String>(),
            keywords("HealthConnectScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("HealthConnectScreen true", SyntaxLanguage.PLAIN)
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
            keywords("HealthConnectScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("HealthConnectScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
