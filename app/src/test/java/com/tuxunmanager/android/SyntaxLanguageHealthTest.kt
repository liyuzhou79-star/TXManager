package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageHealthTest: health fitness audit tests split out of
 * SyntaxLanguageTest in v0.1.319 (that class hit the JVM class-size
 * limit in CI). */
class SyntaxLanguageHealthTest {

    @Test
    fun health319KotlinJavaJsSwift() {
        // v0.1.319 health fitness audit: Kotlin HealthConnectClient and StepsRecord, Java HealthConnectClient and DataType, JS navigator, Swift HKHealthStore and HKQuantity dye; HealthDataCategory and HKMetadataKey stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "HealthConnectClient", "val", "HealthPermission", "val", "HealthPermissions", "val", "Record", "val", "StepsRecord", "val", "DistanceRecord", "val", "TotalCaloriesBurnedRecord", "val", "ActiveCaloriesBurnedRecord", "val", "HeartRateRecord", "val", "HeartRateVariabilityRmssdRecord", "val", "BloodPressureRecord", "val", "BloodGlucoseRecord", "val", "BodyTemperatureRecord", "val", "WeightRecord", "val", "HeightRecord", "val", "BodyFatRecord", "val", "LeanBodyMassRecord", "val", "BoneMassRecord", "val", "BodyWaterMassRecord", "val", "RespiratoryRateRecord", "val", "OxygenSaturationRecord", "val", "RestingHeartRateRecord", "val", "Vo2MaxRecord", "val", "SleepSessionRecord", "val", "ExerciseSessionRecord", "val", "ExerciseLapRecord", "val", "ExerciseRoute", "val", "NutritionRecord", "val", "HydrationRecord", "val", "MenstruationFlowRecord", "val", "MenstruationPeriodRecord", "val", "OvulationTestRecord", "val", "SexualActivityRecord", "val", "IntermenstrualBleedingRecord", "val", "CervicalMucusRecord", "val", "SkinTemperatureRecord", "val", "PowerRecord", "val", "SpeedRecord", "val", "CyclingPedalingCadenceRecord", "val", "StepsCadenceRecord", "val", "WheelchairPushesRecord", "val", "FloorsClimbedRecord", "val", "ElevationGainedRecord", "val", "Metadata", "val", "DataOrigin", "val", "Device", "val", "TimeRangeFilter", "val", "ReadRecordsRequest", "val", "ReadRecordsResponse", "val", "InsertRecordsResponse", "val", "AggregateRequest", "val", "AggregationResult", "val", "AggregationResultGroupedByDuration", "val", "AggregationResultGroupedByPeriod", "val", "ChangesResponse", "val", "UpsertionChange", "val", "DeletionChange", "val", "val", "val", "Fitness", "val", "FitnessOptions", "val", "DataType", "val", "DataSource", "val", "DataSet", "val", "DataPoint", "val", "Field", "val", "Value", "val", "Session", "val", "SessionInsertRequest", "val", "SessionReadRequest", "val", "SessionReadResponse", "val", "HistoryClient", "val", "RecordingClient", "val", "SensorsClient", "val", "ConfigClient", "val", "GoalsClient", "val", "BleClient", "val", "val", "val", "val", "true"),
            keywords("val a0: HealthConnectClient = x; val a1: HealthPermission = x; val a2: HealthPermissions = x; val a3: Record = x; val a4: StepsRecord = x; val a5: DistanceRecord = x; val a6: TotalCaloriesBurnedRecord = x; val a7: ActiveCaloriesBurnedRecord = x; val a8: HeartRateRecord = x; val a9: HeartRateVariabilityRmssdRecord = x; val a10: BloodPressureRecord = x; val a11: BloodGlucoseRecord = x; val a12: BodyTemperatureRecord = x; val a13: WeightRecord = x; val a14: HeightRecord = x; val a15: BodyFatRecord = x; val a16: LeanBodyMassRecord = x; val a17: BoneMassRecord = x; val a18: BodyWaterMassRecord = x; val a19: RespiratoryRateRecord = x; val a20: OxygenSaturationRecord = x; val a21: RestingHeartRateRecord = x; val a22: Vo2MaxRecord = x; val a23: SleepSessionRecord = x; val a24: ExerciseSessionRecord = x; val a25: ExerciseLapRecord = x; val a26: ExerciseRoute = x; val a27: NutritionRecord = x; val a28: HydrationRecord = x; val a29: MenstruationFlowRecord = x; val a30: MenstruationPeriodRecord = x; val a31: OvulationTestRecord = x; val a32: SexualActivityRecord = x; val a33: IntermenstrualBleedingRecord = x; val a34: CervicalMucusRecord = x; val a35: SkinTemperatureRecord = x; val a36: PowerRecord = x; val a37: SpeedRecord = x; val a38: CyclingPedalingCadenceRecord = x; val a39: StepsCadenceRecord = x; val a40: WheelchairPushesRecord = x; val a41: FloorsClimbedRecord = x; val a42: ElevationGainedRecord = x; val a43: Metadata = x; val a44: DataOrigin = x; val a45: Device = x; val a46: TimeRangeFilter = x; val a47: ReadRecordsRequest = x; val a48: ReadRecordsResponse = x; val a49: InsertRecordsResponse = x; val a50: AggregateRequest = x; val a51: AggregationResult = x; val a52: AggregationResultGroupedByDuration = x; val a53: AggregationResultGroupedByPeriod = x; val a54: ChangesResponse = x; val a55: UpsertionChange = x; val a56: DeletionChange = x; val a57: HealthDataCategory = x; val a58: HealthPermissionCategory = x; val a59: Fitness = x; val a60: FitnessOptions = x; val a61: DataType = x; val a62: DataSource = x; val a63: DataSet = x; val a64: DataPoint = x; val a65: Field = x; val a66: Value = x; val a67: Session = x; val a68: SessionInsertRequest = x; val a69: SessionReadRequest = x; val a70: SessionReadResponse = x; val a71: HistoryClient = x; val a72: RecordingClient = x; val a73: SensorsClient = x; val a74: ConfigClient = x; val a75: GoalsClient = x; val a76: BleClient = x; val a77: StepsDelta = x; val a78: HeartRateBpm = x; val a79: WeightKg = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: HealthConnectClient = x; val a1: HealthPermission = x; val a2: HealthPermissions = x; val a3: Record = x; val a4: StepsRecord = x; val a5: DistanceRecord = x; val a6: TotalCaloriesBurnedRecord = x; val a7: ActiveCaloriesBurnedRecord = x; val a8: HeartRateRecord = x; val a9: HeartRateVariabilityRmssdRecord = x; val a10: BloodPressureRecord = x; val a11: BloodGlucoseRecord = x; val a12: BodyTemperatureRecord = x; val a13: WeightRecord = x; val a14: HeightRecord = x; val a15: BodyFatRecord = x; val a16: LeanBodyMassRecord = x; val a17: BoneMassRecord = x; val a18: BodyWaterMassRecord = x; val a19: RespiratoryRateRecord = x; val a20: OxygenSaturationRecord = x; val a21: RestingHeartRateRecord = x; val a22: Vo2MaxRecord = x; val a23: SleepSessionRecord = x; val a24: ExerciseSessionRecord = x; val a25: ExerciseLapRecord = x; val a26: ExerciseRoute = x; val a27: NutritionRecord = x; val a28: HydrationRecord = x; val a29: MenstruationFlowRecord = x; val a30: MenstruationPeriodRecord = x; val a31: OvulationTestRecord = x; val a32: SexualActivityRecord = x; val a33: IntermenstrualBleedingRecord = x; val a34: CervicalMucusRecord = x; val a35: SkinTemperatureRecord = x; val a36: PowerRecord = x; val a37: SpeedRecord = x; val a38: CyclingPedalingCadenceRecord = x; val a39: StepsCadenceRecord = x; val a40: WheelchairPushesRecord = x; val a41: FloorsClimbedRecord = x; val a42: ElevationGainedRecord = x; val a43: Metadata = x; val a44: DataOrigin = x; val a45: Device = x; val a46: TimeRangeFilter = x; val a47: ReadRecordsRequest = x; val a48: ReadRecordsResponse = x; val a49: InsertRecordsResponse = x; val a50: AggregateRequest = x; val a51: AggregationResult = x; val a52: AggregationResultGroupedByDuration = x; val a53: AggregationResultGroupedByPeriod = x; val a54: ChangesResponse = x; val a55: UpsertionChange = x; val a56: DeletionChange = x; val a57: HealthDataCategory = x; val a58: HealthPermissionCategory = x; val a59: Fitness = x; val a60: FitnessOptions = x; val a61: DataType = x; val a62: DataSource = x; val a63: DataSet = x; val a64: DataPoint = x; val a65: Field = x; val a66: Value = x; val a67: Session = x; val a68: SessionInsertRequest = x; val a69: SessionReadRequest = x; val a70: SessionReadResponse = x; val a71: HistoryClient = x; val a72: RecordingClient = x; val a73: SensorsClient = x; val a74: ConfigClient = x; val a75: GoalsClient = x; val a76: BleClient = x; val a77: StepsDelta = x; val a78: HeartRateBpm = x; val a79: WeightKg = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "HealthConnectClient", "val", "StepsRecord", "val", "val", "val", "true"),
            keywords("val a: HealthConnectClient = ba; val b: StepsRecord = pm; val c: HealthDataCategory = v; val d: StepsDelta = wm; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: HealthConnectClient = ba; val b: StepsRecord = pm; val c: HealthDataCategory = v; val d: StepsDelta = wm; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("HealthConnectClient", "null", "HealthPermission", "null", "HealthPermissions", "null", "Record", "null", "StepsRecord", "null", "DistanceRecord", "null", "TotalCaloriesBurnedRecord", "null", "ActiveCaloriesBurnedRecord", "null", "HeartRateRecord", "null", "HeartRateVariabilityRmssdRecord", "null", "BloodPressureRecord", "null", "BloodGlucoseRecord", "null", "BodyTemperatureRecord", "null", "WeightRecord", "null", "HeightRecord", "null", "BodyFatRecord", "null", "LeanBodyMassRecord", "null", "BoneMassRecord", "null", "BodyWaterMassRecord", "null", "RespiratoryRateRecord", "null", "OxygenSaturationRecord", "null", "RestingHeartRateRecord", "null", "Vo2MaxRecord", "null", "SleepSessionRecord", "null", "ExerciseSessionRecord", "null", "ExerciseLapRecord", "null", "ExerciseRoute", "null", "NutritionRecord", "null", "HydrationRecord", "null", "MenstruationFlowRecord", "null", "MenstruationPeriodRecord", "null", "OvulationTestRecord", "null", "SexualActivityRecord", "null", "IntermenstrualBleedingRecord", "null", "CervicalMucusRecord", "null", "SkinTemperatureRecord", "null", "PowerRecord", "null", "SpeedRecord", "null", "CyclingPedalingCadenceRecord", "null", "StepsCadenceRecord", "null", "WheelchairPushesRecord", "null", "FloorsClimbedRecord", "null", "ElevationGainedRecord", "null", "Metadata", "null", "DataOrigin", "null", "Device", "null", "TimeRangeFilter", "null", "ReadRecordsRequest", "null", "ReadRecordsResponse", "null", "InsertRecordsResponse", "null", "AggregateRequest", "null", "AggregationResult", "null", "AggregationResultGroupedByDuration", "null", "AggregationResultGroupedByPeriod", "null", "ChangesResponse", "null", "UpsertionChange", "null", "DeletionChange", "null", "null", "null", "Fitness", "null", "FitnessOptions", "null", "DataType", "null", "DataSource", "null", "DataSet", "null", "DataPoint", "null", "Field", "null", "Value", "null", "Session", "null", "SessionInsertRequest", "null", "SessionReadRequest", "null", "SessionReadResponse", "null", "HistoryClient", "null", "RecordingClient", "null", "SensorsClient", "null", "ConfigClient", "null", "GoalsClient", "null", "BleClient", "null", "null", "null", "null", "boolean", "true"),
            keywords("HealthConnectClient a0 = null; HealthPermission a1 = null; HealthPermissions a2 = null; Record a3 = null; StepsRecord a4 = null; DistanceRecord a5 = null; TotalCaloriesBurnedRecord a6 = null; ActiveCaloriesBurnedRecord a7 = null; HeartRateRecord a8 = null; HeartRateVariabilityRmssdRecord a9 = null; BloodPressureRecord a10 = null; BloodGlucoseRecord a11 = null; BodyTemperatureRecord a12 = null; WeightRecord a13 = null; HeightRecord a14 = null; BodyFatRecord a15 = null; LeanBodyMassRecord a16 = null; BoneMassRecord a17 = null; BodyWaterMassRecord a18 = null; RespiratoryRateRecord a19 = null; OxygenSaturationRecord a20 = null; RestingHeartRateRecord a21 = null; Vo2MaxRecord a22 = null; SleepSessionRecord a23 = null; ExerciseSessionRecord a24 = null; ExerciseLapRecord a25 = null; ExerciseRoute a26 = null; NutritionRecord a27 = null; HydrationRecord a28 = null; MenstruationFlowRecord a29 = null; MenstruationPeriodRecord a30 = null; OvulationTestRecord a31 = null; SexualActivityRecord a32 = null; IntermenstrualBleedingRecord a33 = null; CervicalMucusRecord a34 = null; SkinTemperatureRecord a35 = null; PowerRecord a36 = null; SpeedRecord a37 = null; CyclingPedalingCadenceRecord a38 = null; StepsCadenceRecord a39 = null; WheelchairPushesRecord a40 = null; FloorsClimbedRecord a41 = null; ElevationGainedRecord a42 = null; Metadata a43 = null; DataOrigin a44 = null; Device a45 = null; TimeRangeFilter a46 = null; ReadRecordsRequest a47 = null; ReadRecordsResponse a48 = null; InsertRecordsResponse a49 = null; AggregateRequest a50 = null; AggregationResult a51 = null; AggregationResultGroupedByDuration a52 = null; AggregationResultGroupedByPeriod a53 = null; ChangesResponse a54 = null; UpsertionChange a55 = null; DeletionChange a56 = null; HealthDataCategory a57 = null; HealthPermissionCategory a58 = null; Fitness a59 = null; FitnessOptions a60 = null; DataType a61 = null; DataSource a62 = null; DataSet a63 = null; DataPoint a64 = null; Field a65 = null; Value a66 = null; Session a67 = null; SessionInsertRequest a68 = null; SessionReadRequest a69 = null; SessionReadResponse a70 = null; HistoryClient a71 = null; RecordingClient a72 = null; SensorsClient a73 = null; ConfigClient a74 = null; GoalsClient a75 = null; BleClient a76 = null; StepsDelta a77 = null; HeartRateBpm a78 = null; WeightKg a79 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("HealthConnectClient a0 = null; HealthPermission a1 = null; HealthPermissions a2 = null; Record a3 = null; StepsRecord a4 = null; DistanceRecord a5 = null; TotalCaloriesBurnedRecord a6 = null; ActiveCaloriesBurnedRecord a7 = null; HeartRateRecord a8 = null; HeartRateVariabilityRmssdRecord a9 = null; BloodPressureRecord a10 = null; BloodGlucoseRecord a11 = null; BodyTemperatureRecord a12 = null; WeightRecord a13 = null; HeightRecord a14 = null; BodyFatRecord a15 = null; LeanBodyMassRecord a16 = null; BoneMassRecord a17 = null; BodyWaterMassRecord a18 = null; RespiratoryRateRecord a19 = null; OxygenSaturationRecord a20 = null; RestingHeartRateRecord a21 = null; Vo2MaxRecord a22 = null; SleepSessionRecord a23 = null; ExerciseSessionRecord a24 = null; ExerciseLapRecord a25 = null; ExerciseRoute a26 = null; NutritionRecord a27 = null; HydrationRecord a28 = null; MenstruationFlowRecord a29 = null; MenstruationPeriodRecord a30 = null; OvulationTestRecord a31 = null; SexualActivityRecord a32 = null; IntermenstrualBleedingRecord a33 = null; CervicalMucusRecord a34 = null; SkinTemperatureRecord a35 = null; PowerRecord a36 = null; SpeedRecord a37 = null; CyclingPedalingCadenceRecord a38 = null; StepsCadenceRecord a39 = null; WheelchairPushesRecord a40 = null; FloorsClimbedRecord a41 = null; ElevationGainedRecord a42 = null; Metadata a43 = null; DataOrigin a44 = null; Device a45 = null; TimeRangeFilter a46 = null; ReadRecordsRequest a47 = null; ReadRecordsResponse a48 = null; InsertRecordsResponse a49 = null; AggregateRequest a50 = null; AggregationResult a51 = null; AggregationResultGroupedByDuration a52 = null; AggregationResultGroupedByPeriod a53 = null; ChangesResponse a54 = null; UpsertionChange a55 = null; DeletionChange a56 = null; HealthDataCategory a57 = null; HealthPermissionCategory a58 = null; Fitness a59 = null; FitnessOptions a60 = null; DataType a61 = null; DataSource a62 = null; DataSet a63 = null; DataPoint a64 = null; Field a65 = null; Value a66 = null; Session a67 = null; SessionInsertRequest a68 = null; SessionReadRequest a69 = null; SessionReadResponse a70 = null; HistoryClient a71 = null; RecordingClient a72 = null; SensorsClient a73 = null; ConfigClient a74 = null; GoalsClient a75 = null; BleClient a76 = null; StepsDelta a77 = null; HeartRateBpm a78 = null; WeightKg a79 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("HealthConnectClient", "null", "StepsRecord", "null", "boolean", "true"),
            keywords("HealthConnectClient a = null; StepsRecord b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("HealthConnectClient a = null; StepsRecord b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "navigator", "const", "true"),
            keywords("const s = navigator.bluetooth; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const s = navigator.bluetooth; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "navigator", "const", "true"),
            keywords("const s = navigator.bluetooth; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const s = navigator.bluetooth; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "navigator", "const", "boolean", "true"),
            keywords("const s = navigator.bluetooth; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const s = navigator.bluetooth; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("const", "navigator", "const", "true"),
            keywords("const s = navigator.bluetooth; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const s = navigator.bluetooth; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "HKHealthStore", "var", "HKObjectType", "var", "HKQuantityType", "var", "HKCategoryType", "var", "HKCharacteristicType", "var", "HKCorrelationType", "var", "HKDocumentType", "var", "HKActivitySummaryType", "var", "HKSeriesType", "var", "HKQuantity", "var", "HKUnit", "var", "HKQuantitySample", "var", "HKCategorySample", "var", "HKCorrelation", "var", "HKWorkout", "var", "HKWorkoutEvent", "var", "HKWorkoutRoute", "var", "HKActivitySummary", "var", "HKStatistics", "var", "HKStatisticsCollection", "var", "HKSource", "var", "HKSourceRevision", "var", "HKDevice", "var", "var", "HKSampleType", "var", "HKSample", "var", "HKObject", "var", "HKQuery", "var", "HKSampleQuery", "var", "HKStatisticsQuery", "var", "HKStatisticsCollectionQuery", "var", "HKObserverQuery", "var", "HKAnchoredObjectQuery", "var", "HKCorrelationQuery", "var", "HKActivitySummaryQuery", "var", "HKSourceQuery", "var", "HKWorkoutRouteQuery", "var", "HKQueryAnchor", "var", "HKQueryDescriptor", "var", "HKSampleQueryDescriptor", "var", "HKStatisticsQueryDescriptor", "var", "HKCorrelationQueryDescriptor", "var", "HKWorkoutBuilder", "var", "HKLiveWorkoutBuilder", "var", "HKLiveWorkoutDataSource", "var", "HKWorkoutConfiguration", "var", "HKWorkoutActivityType", "var", "HKQuantityTypeIdentifier", "var", "HKCategoryTypeIdentifier", "var", "HKCharacteristicTypeIdentifier", "var", "HKCorrelationTypeIdentifier", "var", "HKDocumentTypeIdentifier", "var", "HKAuthorizationStatus", "var", "HKBiologicalSexObject", "var", "HKBloodTypeObject", "var", "HKFitzpatrickSkinTypeObject", "var", "HKWheelchairUseObject", "var", "HKActivityMoveModeObject", "var", "var", "HKStateOfMind", "var", "HKStateOfMindSample", "var", "HKMedicationDoseEvent", "var", "HKMedicationConcept", "var", "HKClinicalRecord", "var", "HKFHIRResource", "var", "HKVerifiableClinicalRecord", "var", "HKDeletedObject", "var", "let", "true"),
            keywords("var a0: HKHealthStore = x; var a1: HKObjectType = x; var a2: HKQuantityType = x; var a3: HKCategoryType = x; var a4: HKCharacteristicType = x; var a5: HKCorrelationType = x; var a6: HKDocumentType = x; var a7: HKActivitySummaryType = x; var a8: HKSeriesType = x; var a9: HKQuantity = x; var a10: HKUnit = x; var a11: HKQuantitySample = x; var a12: HKCategorySample = x; var a13: HKCorrelation = x; var a14: HKWorkout = x; var a15: HKWorkoutEvent = x; var a16: HKWorkoutRoute = x; var a17: HKActivitySummary = x; var a18: HKStatistics = x; var a19: HKStatisticsCollection = x; var a20: HKSource = x; var a21: HKSourceRevision = x; var a22: HKDevice = x; var a23: HKMetadataKey = x; var a24: HKSampleType = x; var a25: HKSample = x; var a26: HKObject = x; var a27: HKQuery = x; var a28: HKSampleQuery = x; var a29: HKStatisticsQuery = x; var a30: HKStatisticsCollectionQuery = x; var a31: HKObserverQuery = x; var a32: HKAnchoredObjectQuery = x; var a33: HKCorrelationQuery = x; var a34: HKActivitySummaryQuery = x; var a35: HKSourceQuery = x; var a36: HKWorkoutRouteQuery = x; var a37: HKQueryAnchor = x; var a38: HKQueryDescriptor = x; var a39: HKSampleQueryDescriptor = x; var a40: HKStatisticsQueryDescriptor = x; var a41: HKCorrelationQueryDescriptor = x; var a42: HKWorkoutBuilder = x; var a43: HKLiveWorkoutBuilder = x; var a44: HKLiveWorkoutDataSource = x; var a45: HKWorkoutConfiguration = x; var a46: HKWorkoutActivityType = x; var a47: HKQuantityTypeIdentifier = x; var a48: HKCategoryTypeIdentifier = x; var a49: HKCharacteristicTypeIdentifier = x; var a50: HKCorrelationTypeIdentifier = x; var a51: HKDocumentTypeIdentifier = x; var a52: HKAuthorizationStatus = x; var a53: HKBiologicalSexObject = x; var a54: HKBloodTypeObject = x; var a55: HKFitzpatrickSkinTypeObject = x; var a56: HKWheelchairUseObject = x; var a57: HKActivityMoveModeObject = x; var a58: HKAppleSleepingWristTemperature = x; var a59: HKStateOfMind = x; var a60: HKStateOfMindSample = x; var a61: HKMedicationDoseEvent = x; var a62: HKMedicationConcept = x; var a63: HKClinicalRecord = x; var a64: HKFHIRResource = x; var a65: HKVerifiableClinicalRecord = x; var a66: HKDeletedObject = x; var a67: HKActivityCache = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: HKHealthStore = x; var a1: HKObjectType = x; var a2: HKQuantityType = x; var a3: HKCategoryType = x; var a4: HKCharacteristicType = x; var a5: HKCorrelationType = x; var a6: HKDocumentType = x; var a7: HKActivitySummaryType = x; var a8: HKSeriesType = x; var a9: HKQuantity = x; var a10: HKUnit = x; var a11: HKQuantitySample = x; var a12: HKCategorySample = x; var a13: HKCorrelation = x; var a14: HKWorkout = x; var a15: HKWorkoutEvent = x; var a16: HKWorkoutRoute = x; var a17: HKActivitySummary = x; var a18: HKStatistics = x; var a19: HKStatisticsCollection = x; var a20: HKSource = x; var a21: HKSourceRevision = x; var a22: HKDevice = x; var a23: HKMetadataKey = x; var a24: HKSampleType = x; var a25: HKSample = x; var a26: HKObject = x; var a27: HKQuery = x; var a28: HKSampleQuery = x; var a29: HKStatisticsQuery = x; var a30: HKStatisticsCollectionQuery = x; var a31: HKObserverQuery = x; var a32: HKAnchoredObjectQuery = x; var a33: HKCorrelationQuery = x; var a34: HKActivitySummaryQuery = x; var a35: HKSourceQuery = x; var a36: HKWorkoutRouteQuery = x; var a37: HKQueryAnchor = x; var a38: HKQueryDescriptor = x; var a39: HKSampleQueryDescriptor = x; var a40: HKStatisticsQueryDescriptor = x; var a41: HKCorrelationQueryDescriptor = x; var a42: HKWorkoutBuilder = x; var a43: HKLiveWorkoutBuilder = x; var a44: HKLiveWorkoutDataSource = x; var a45: HKWorkoutConfiguration = x; var a46: HKWorkoutActivityType = x; var a47: HKQuantityTypeIdentifier = x; var a48: HKCategoryTypeIdentifier = x; var a49: HKCharacteristicTypeIdentifier = x; var a50: HKCorrelationTypeIdentifier = x; var a51: HKDocumentTypeIdentifier = x; var a52: HKAuthorizationStatus = x; var a53: HKBiologicalSexObject = x; var a54: HKBloodTypeObject = x; var a55: HKFitzpatrickSkinTypeObject = x; var a56: HKWheelchairUseObject = x; var a57: HKActivityMoveModeObject = x; var a58: HKAppleSleepingWristTemperature = x; var a59: HKStateOfMind = x; var a60: HKStateOfMindSample = x; var a61: HKMedicationDoseEvent = x; var a62: HKMedicationConcept = x; var a63: HKClinicalRecord = x; var a64: HKFHIRResource = x; var a65: HKVerifiableClinicalRecord = x; var a66: HKDeletedObject = x; var a67: HKActivityCache = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "HKHealthStore", "var", "HKQuantity", "var", "var", "HKWorkout", "let", "true"),
            keywords("var a: HKHealthStore = c; var b: HKQuantity = m; var c: HKMetadataKey = k; var d: HKWorkout = q; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: HKHealthStore = c; var b: HKQuantity = m; var c: HKMetadataKey = k; var d: HKWorkout = q; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun health319DartScalaCsGroovy() {
        // v0.1.319 health fitness audit: Dart Health and HealthDataPoint, Scala HealthConnectClient and StepsRecord, C# Fitness and Activity, Groovy HealthConnectClient and StepsRecord dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "Health", "var", "HealthDataPoint", "var", "HealthDataType", "var", "HealthDataAccess", "var", "HealthDataUnit", "var", "HealthConnectSdkStatus", "var", "WorkoutSummary", "var", "WorkoutType", "var", "Pedometer", "var", "StepCount", "var", "PedestrianStatus", "var", "var", "var", "true"),
            keywords("var a0: Health = x; var a1: HealthDataPoint = x; var a2: HealthDataType = x; var a3: HealthDataAccess = x; var a4: HealthDataUnit = x; var a5: HealthConnectSdkStatus = x; var a6: WorkoutSummary = x; var a7: WorkoutType = x; var a8: Pedometer = x; var a9: StepCount = x; var a10: PedestrianStatus = x; var a11: HealthFactory = x; var a12: AppleHealthAuthorizationStatus = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Health = x; var a1: HealthDataPoint = x; var a2: HealthDataType = x; var a3: HealthDataAccess = x; var a4: HealthDataUnit = x; var a5: HealthConnectSdkStatus = x; var a6: WorkoutSummary = x; var a7: WorkoutType = x; var a8: Pedometer = x; var a9: StepCount = x; var a10: PedestrianStatus = x; var a11: HealthFactory = x; var a12: AppleHealthAuthorizationStatus = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "Health", "var", "HealthDataPoint", "var", "var", "true"),
            keywords("var a: Health = f; var b: HealthDataPoint = c; var c: HealthFactory = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: Health = f; var b: HealthDataPoint = c; var c: HealthFactory = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "HealthConnectClient", "null", "val", "HealthPermission", "null", "val", "HealthPermissions", "null", "val", "Record", "null", "val", "StepsRecord", "null", "val", "DistanceRecord", "null", "val", "TotalCaloriesBurnedRecord", "null", "val", "ActiveCaloriesBurnedRecord", "null", "val", "HeartRateRecord", "null", "val", "HeartRateVariabilityRmssdRecord", "null", "val", "BloodPressureRecord", "null", "val", "BloodGlucoseRecord", "null", "val", "BodyTemperatureRecord", "null", "val", "WeightRecord", "null", "val", "HeightRecord", "null", "val", "BodyFatRecord", "null", "val", "LeanBodyMassRecord", "null", "val", "BoneMassRecord", "null", "val", "BodyWaterMassRecord", "null", "val", "RespiratoryRateRecord", "null", "val", "OxygenSaturationRecord", "null", "val", "RestingHeartRateRecord", "null", "val", "Vo2MaxRecord", "null", "val", "SleepSessionRecord", "null", "val", "ExerciseSessionRecord", "null", "val", "ExerciseLapRecord", "null", "val", "ExerciseRoute", "null", "val", "NutritionRecord", "null", "val", "HydrationRecord", "null", "val", "MenstruationFlowRecord", "null", "val", "MenstruationPeriodRecord", "null", "val", "OvulationTestRecord", "null", "val", "SexualActivityRecord", "null", "val", "IntermenstrualBleedingRecord", "null", "val", "CervicalMucusRecord", "null", "val", "SkinTemperatureRecord", "null", "val", "PowerRecord", "null", "val", "SpeedRecord", "null", "val", "CyclingPedalingCadenceRecord", "null", "val", "StepsCadenceRecord", "null", "val", "WheelchairPushesRecord", "null", "val", "FloorsClimbedRecord", "null", "val", "ElevationGainedRecord", "null", "val", "Metadata", "null", "val", "DataOrigin", "null", "val", "Device", "null", "val", "TimeRangeFilter", "null", "val", "ReadRecordsRequest", "null", "val", "ReadRecordsResponse", "null", "val", "InsertRecordsResponse", "null", "val", "AggregateRequest", "null", "val", "AggregationResult", "null", "val", "AggregationResultGroupedByDuration", "null", "val", "AggregationResultGroupedByPeriod", "null", "val", "ChangesResponse", "null", "val", "UpsertionChange", "null", "val", "DeletionChange", "null", "val", "null", "val", "null", "val", "Fitness", "null", "val", "FitnessOptions", "null", "val", "DataType", "null", "val", "DataSource", "null", "val", "DataSet", "null", "val", "DataPoint", "null", "val", "Field", "null", "val", "Value", "null", "val", "Session", "null", "val", "SessionInsertRequest", "null", "val", "SessionReadRequest", "null", "val", "SessionReadResponse", "null", "val", "HistoryClient", "null", "val", "RecordingClient", "null", "val", "SensorsClient", "null", "val", "ConfigClient", "null", "val", "GoalsClient", "null", "val", "BleClient", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: HealthConnectClient = null; val a1: HealthPermission = null; val a2: HealthPermissions = null; val a3: Record = null; val a4: StepsRecord = null; val a5: DistanceRecord = null; val a6: TotalCaloriesBurnedRecord = null; val a7: ActiveCaloriesBurnedRecord = null; val a8: HeartRateRecord = null; val a9: HeartRateVariabilityRmssdRecord = null; val a10: BloodPressureRecord = null; val a11: BloodGlucoseRecord = null; val a12: BodyTemperatureRecord = null; val a13: WeightRecord = null; val a14: HeightRecord = null; val a15: BodyFatRecord = null; val a16: LeanBodyMassRecord = null; val a17: BoneMassRecord = null; val a18: BodyWaterMassRecord = null; val a19: RespiratoryRateRecord = null; val a20: OxygenSaturationRecord = null; val a21: RestingHeartRateRecord = null; val a22: Vo2MaxRecord = null; val a23: SleepSessionRecord = null; val a24: ExerciseSessionRecord = null; val a25: ExerciseLapRecord = null; val a26: ExerciseRoute = null; val a27: NutritionRecord = null; val a28: HydrationRecord = null; val a29: MenstruationFlowRecord = null; val a30: MenstruationPeriodRecord = null; val a31: OvulationTestRecord = null; val a32: SexualActivityRecord = null; val a33: IntermenstrualBleedingRecord = null; val a34: CervicalMucusRecord = null; val a35: SkinTemperatureRecord = null; val a36: PowerRecord = null; val a37: SpeedRecord = null; val a38: CyclingPedalingCadenceRecord = null; val a39: StepsCadenceRecord = null; val a40: WheelchairPushesRecord = null; val a41: FloorsClimbedRecord = null; val a42: ElevationGainedRecord = null; val a43: Metadata = null; val a44: DataOrigin = null; val a45: Device = null; val a46: TimeRangeFilter = null; val a47: ReadRecordsRequest = null; val a48: ReadRecordsResponse = null; val a49: InsertRecordsResponse = null; val a50: AggregateRequest = null; val a51: AggregationResult = null; val a52: AggregationResultGroupedByDuration = null; val a53: AggregationResultGroupedByPeriod = null; val a54: ChangesResponse = null; val a55: UpsertionChange = null; val a56: DeletionChange = null; val a57: HealthDataCategory = null; val a58: HealthPermissionCategory = null; val a59: Fitness = null; val a60: FitnessOptions = null; val a61: DataType = null; val a62: DataSource = null; val a63: DataSet = null; val a64: DataPoint = null; val a65: Field = null; val a66: Value = null; val a67: Session = null; val a68: SessionInsertRequest = null; val a69: SessionReadRequest = null; val a70: SessionReadResponse = null; val a71: HistoryClient = null; val a72: RecordingClient = null; val a73: SensorsClient = null; val a74: ConfigClient = null; val a75: GoalsClient = null; val a76: BleClient = null; val a77: StepsDelta = null; val a78: HeartRateBpm = null; val a79: WeightKg = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: HealthConnectClient = null; val a1: HealthPermission = null; val a2: HealthPermissions = null; val a3: Record = null; val a4: StepsRecord = null; val a5: DistanceRecord = null; val a6: TotalCaloriesBurnedRecord = null; val a7: ActiveCaloriesBurnedRecord = null; val a8: HeartRateRecord = null; val a9: HeartRateVariabilityRmssdRecord = null; val a10: BloodPressureRecord = null; val a11: BloodGlucoseRecord = null; val a12: BodyTemperatureRecord = null; val a13: WeightRecord = null; val a14: HeightRecord = null; val a15: BodyFatRecord = null; val a16: LeanBodyMassRecord = null; val a17: BoneMassRecord = null; val a18: BodyWaterMassRecord = null; val a19: RespiratoryRateRecord = null; val a20: OxygenSaturationRecord = null; val a21: RestingHeartRateRecord = null; val a22: Vo2MaxRecord = null; val a23: SleepSessionRecord = null; val a24: ExerciseSessionRecord = null; val a25: ExerciseLapRecord = null; val a26: ExerciseRoute = null; val a27: NutritionRecord = null; val a28: HydrationRecord = null; val a29: MenstruationFlowRecord = null; val a30: MenstruationPeriodRecord = null; val a31: OvulationTestRecord = null; val a32: SexualActivityRecord = null; val a33: IntermenstrualBleedingRecord = null; val a34: CervicalMucusRecord = null; val a35: SkinTemperatureRecord = null; val a36: PowerRecord = null; val a37: SpeedRecord = null; val a38: CyclingPedalingCadenceRecord = null; val a39: StepsCadenceRecord = null; val a40: WheelchairPushesRecord = null; val a41: FloorsClimbedRecord = null; val a42: ElevationGainedRecord = null; val a43: Metadata = null; val a44: DataOrigin = null; val a45: Device = null; val a46: TimeRangeFilter = null; val a47: ReadRecordsRequest = null; val a48: ReadRecordsResponse = null; val a49: InsertRecordsResponse = null; val a50: AggregateRequest = null; val a51: AggregationResult = null; val a52: AggregationResultGroupedByDuration = null; val a53: AggregationResultGroupedByPeriod = null; val a54: ChangesResponse = null; val a55: UpsertionChange = null; val a56: DeletionChange = null; val a57: HealthDataCategory = null; val a58: HealthPermissionCategory = null; val a59: Fitness = null; val a60: FitnessOptions = null; val a61: DataType = null; val a62: DataSource = null; val a63: DataSet = null; val a64: DataPoint = null; val a65: Field = null; val a66: Value = null; val a67: Session = null; val a68: SessionInsertRequest = null; val a69: SessionReadRequest = null; val a70: SessionReadResponse = null; val a71: HistoryClient = null; val a72: RecordingClient = null; val a73: SensorsClient = null; val a74: ConfigClient = null; val a75: GoalsClient = null; val a76: BleClient = null; val a77: StepsDelta = null; val a78: HeartRateBpm = null; val a79: WeightKg = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "HealthConnectClient", "null", "val", "StepsRecord", "null", "val", "true"),
            keywords("val a: HealthConnectClient = null; val b: StepsRecord = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: HealthConnectClient = null; val b: StepsRecord = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("null", "Fitness", "null", "Activity", "null", "ActivityType", "null", "ActivityHistory", "null", "ActivityHistoryRecord", "null", "ActivitySensor", "null", "ActivitySensorReading", "null", "HeartRateSensor", "null", "HeartRateReading", "null", "Pedometer", "null", "PedometerReading", "null", "StepCounter", "null", "StepCounterReading", "null", "Accelerometer", "null", "null", "Altimeter", "null", "Barometer", "null", "Compass", "null", "LightSensor", "null", "ProximitySensor", "null", "UserActivitySensor", "null", "UserActivityReading", "null", "FitnessDevice", "null", "FitnessSession", "null", "Workout", "null", "WorkoutSession", "null", "null", "bool", "true"),
            keywords("HealthVaultConnection a0 = null; Fitness a1 = null; Activity a2 = null; ActivityType a3 = null; ActivityHistory a4 = null; ActivityHistoryRecord a5 = null; ActivitySensor a6 = null; ActivitySensorReading a7 = null; HeartRateSensor a8 = null; HeartRateReading a9 = null; Pedometer a10 = null; PedometerReading a11 = null; StepCounter a12 = null; StepCounterReading a13 = null; Accelerometer a14 = null; Gyrometer a15 = null; Altimeter a16 = null; Barometer a17 = null; Compass a18 = null; LightSensor a19 = null; ProximitySensor a20 = null; UserActivitySensor a21 = null; UserActivityReading a22 = null; FitnessDevice a23 = null; FitnessSession a24 = null; Workout a25 = null; WorkoutSession a26 = null; HealthKitStore a27 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("HealthVaultConnection a0 = null; Fitness a1 = null; Activity a2 = null; ActivityType a3 = null; ActivityHistory a4 = null; ActivityHistoryRecord a5 = null; ActivitySensor a6 = null; ActivitySensorReading a7 = null; HeartRateSensor a8 = null; HeartRateReading a9 = null; Pedometer a10 = null; PedometerReading a11 = null; StepCounter a12 = null; StepCounterReading a13 = null; Accelerometer a14 = null; Gyrometer a15 = null; Altimeter a16 = null; Barometer a17 = null; Compass a18 = null; LightSensor a19 = null; ProximitySensor a20 = null; UserActivitySensor a21 = null; UserActivityReading a22 = null; FitnessDevice a23 = null; FitnessSession a24 = null; Workout a25 = null; WorkoutSession a26 = null; HealthKitStore a27 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("Fitness", "null", "Activity", "null", "bool", "true"),
            keywords("Fitness a = null; Activity b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Fitness a = null; Activity b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("HealthConnectClient", "null", "HealthPermission", "null", "HealthPermissions", "null", "Record", "null", "StepsRecord", "null", "DistanceRecord", "null", "TotalCaloriesBurnedRecord", "null", "ActiveCaloriesBurnedRecord", "null", "HeartRateRecord", "null", "HeartRateVariabilityRmssdRecord", "null", "BloodPressureRecord", "null", "BloodGlucoseRecord", "null", "BodyTemperatureRecord", "null", "WeightRecord", "null", "HeightRecord", "null", "BodyFatRecord", "null", "LeanBodyMassRecord", "null", "BoneMassRecord", "null", "BodyWaterMassRecord", "null", "RespiratoryRateRecord", "null", "OxygenSaturationRecord", "null", "RestingHeartRateRecord", "null", "Vo2MaxRecord", "null", "SleepSessionRecord", "null", "ExerciseSessionRecord", "null", "ExerciseLapRecord", "null", "ExerciseRoute", "null", "NutritionRecord", "null", "HydrationRecord", "null", "MenstruationFlowRecord", "null", "MenstruationPeriodRecord", "null", "OvulationTestRecord", "null", "SexualActivityRecord", "null", "IntermenstrualBleedingRecord", "null", "CervicalMucusRecord", "null", "SkinTemperatureRecord", "null", "PowerRecord", "null", "SpeedRecord", "null", "CyclingPedalingCadenceRecord", "null", "StepsCadenceRecord", "null", "WheelchairPushesRecord", "null", "FloorsClimbedRecord", "null", "ElevationGainedRecord", "null", "Metadata", "null", "DataOrigin", "null", "Device", "null", "TimeRangeFilter", "null", "ReadRecordsRequest", "null", "ReadRecordsResponse", "null", "InsertRecordsResponse", "null", "AggregateRequest", "null", "AggregationResult", "null", "AggregationResultGroupedByDuration", "null", "AggregationResultGroupedByPeriod", "null", "ChangesResponse", "null", "UpsertionChange", "null", "DeletionChange", "null", "null", "null", "Fitness", "null", "FitnessOptions", "null", "DataType", "null", "DataSource", "null", "DataSet", "null", "DataPoint", "null", "Field", "null", "Value", "null", "Session", "null", "SessionInsertRequest", "null", "SessionReadRequest", "null", "SessionReadResponse", "null", "HistoryClient", "null", "RecordingClient", "null", "SensorsClient", "null", "ConfigClient", "null", "GoalsClient", "null", "BleClient", "null", "null", "null", "null", "def", "true"),
            keywords("HealthConnectClient a0 = null; HealthPermission a1 = null; HealthPermissions a2 = null; Record a3 = null; StepsRecord a4 = null; DistanceRecord a5 = null; TotalCaloriesBurnedRecord a6 = null; ActiveCaloriesBurnedRecord a7 = null; HeartRateRecord a8 = null; HeartRateVariabilityRmssdRecord a9 = null; BloodPressureRecord a10 = null; BloodGlucoseRecord a11 = null; BodyTemperatureRecord a12 = null; WeightRecord a13 = null; HeightRecord a14 = null; BodyFatRecord a15 = null; LeanBodyMassRecord a16 = null; BoneMassRecord a17 = null; BodyWaterMassRecord a18 = null; RespiratoryRateRecord a19 = null; OxygenSaturationRecord a20 = null; RestingHeartRateRecord a21 = null; Vo2MaxRecord a22 = null; SleepSessionRecord a23 = null; ExerciseSessionRecord a24 = null; ExerciseLapRecord a25 = null; ExerciseRoute a26 = null; NutritionRecord a27 = null; HydrationRecord a28 = null; MenstruationFlowRecord a29 = null; MenstruationPeriodRecord a30 = null; OvulationTestRecord a31 = null; SexualActivityRecord a32 = null; IntermenstrualBleedingRecord a33 = null; CervicalMucusRecord a34 = null; SkinTemperatureRecord a35 = null; PowerRecord a36 = null; SpeedRecord a37 = null; CyclingPedalingCadenceRecord a38 = null; StepsCadenceRecord a39 = null; WheelchairPushesRecord a40 = null; FloorsClimbedRecord a41 = null; ElevationGainedRecord a42 = null; Metadata a43 = null; DataOrigin a44 = null; Device a45 = null; TimeRangeFilter a46 = null; ReadRecordsRequest a47 = null; ReadRecordsResponse a48 = null; InsertRecordsResponse a49 = null; AggregateRequest a50 = null; AggregationResult a51 = null; AggregationResultGroupedByDuration a52 = null; AggregationResultGroupedByPeriod a53 = null; ChangesResponse a54 = null; UpsertionChange a55 = null; DeletionChange a56 = null; HealthDataCategory a57 = null; HealthPermissionCategory a58 = null; Fitness a59 = null; FitnessOptions a60 = null; DataType a61 = null; DataSource a62 = null; DataSet a63 = null; DataPoint a64 = null; Field a65 = null; Value a66 = null; Session a67 = null; SessionInsertRequest a68 = null; SessionReadRequest a69 = null; SessionReadResponse a70 = null; HistoryClient a71 = null; RecordingClient a72 = null; SensorsClient a73 = null; ConfigClient a74 = null; GoalsClient a75 = null; BleClient a76 = null; StepsDelta a77 = null; HeartRateBpm a78 = null; WeightKg a79 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("HealthConnectClient a0 = null; HealthPermission a1 = null; HealthPermissions a2 = null; Record a3 = null; StepsRecord a4 = null; DistanceRecord a5 = null; TotalCaloriesBurnedRecord a6 = null; ActiveCaloriesBurnedRecord a7 = null; HeartRateRecord a8 = null; HeartRateVariabilityRmssdRecord a9 = null; BloodPressureRecord a10 = null; BloodGlucoseRecord a11 = null; BodyTemperatureRecord a12 = null; WeightRecord a13 = null; HeightRecord a14 = null; BodyFatRecord a15 = null; LeanBodyMassRecord a16 = null; BoneMassRecord a17 = null; BodyWaterMassRecord a18 = null; RespiratoryRateRecord a19 = null; OxygenSaturationRecord a20 = null; RestingHeartRateRecord a21 = null; Vo2MaxRecord a22 = null; SleepSessionRecord a23 = null; ExerciseSessionRecord a24 = null; ExerciseLapRecord a25 = null; ExerciseRoute a26 = null; NutritionRecord a27 = null; HydrationRecord a28 = null; MenstruationFlowRecord a29 = null; MenstruationPeriodRecord a30 = null; OvulationTestRecord a31 = null; SexualActivityRecord a32 = null; IntermenstrualBleedingRecord a33 = null; CervicalMucusRecord a34 = null; SkinTemperatureRecord a35 = null; PowerRecord a36 = null; SpeedRecord a37 = null; CyclingPedalingCadenceRecord a38 = null; StepsCadenceRecord a39 = null; WheelchairPushesRecord a40 = null; FloorsClimbedRecord a41 = null; ElevationGainedRecord a42 = null; Metadata a43 = null; DataOrigin a44 = null; Device a45 = null; TimeRangeFilter a46 = null; ReadRecordsRequest a47 = null; ReadRecordsResponse a48 = null; InsertRecordsResponse a49 = null; AggregateRequest a50 = null; AggregationResult a51 = null; AggregationResultGroupedByDuration a52 = null; AggregationResultGroupedByPeriod a53 = null; ChangesResponse a54 = null; UpsertionChange a55 = null; DeletionChange a56 = null; HealthDataCategory a57 = null; HealthPermissionCategory a58 = null; Fitness a59 = null; FitnessOptions a60 = null; DataType a61 = null; DataSource a62 = null; DataSet a63 = null; DataPoint a64 = null; Field a65 = null; Value a66 = null; Session a67 = null; SessionInsertRequest a68 = null; SessionReadRequest a69 = null; SessionReadResponse a70 = null; HistoryClient a71 = null; RecordingClient a72 = null; SensorsClient a73 = null; ConfigClient a74 = null; GoalsClient a75 = null; BleClient a76 = null; StepsDelta a77 = null; HeartRateBpm a78 = null; WeightKg a79 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("HealthConnectClient", "null", "StepsRecord", "null", "def", "true"),
            keywords("HealthConnectClient a = null; StepsRecord b = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("HealthConnectClient a = null; StepsRecord b = null; def y = true", SyntaxLanguage.GROOVY)
        )
    }

    @Test
    fun health319ObjcHtmlPythonConfirm() {
        // v0.1.319 health fitness audit: ObjC HKHealthStore and HKQuantity dye; HTML form and input and required dye as before, Python fitbit and healthkit stay plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("HKHealthStore", "nil", "HKObjectType", "nil", "HKQuantityType", "nil", "HKCategoryType", "nil", "HKCharacteristicType", "nil", "HKCorrelationType", "nil", "HKQuantity", "nil", "HKUnit", "nil", "HKQuantitySample", "nil", "HKCategorySample", "nil", "HKCorrelation", "nil", "HKWorkout", "nil", "HKActivitySummary", "nil", "HKStatistics", "nil", "HKStatisticsCollection", "nil", "HKSource", "nil", "HKDevice", "nil", "HKQuery", "nil", "HKSampleQuery", "nil", "HKStatisticsQuery", "nil", "HKObserverQuery", "nil", "HKAnchoredObjectQuery", "nil", "HKWorkoutBuilder", "nil", "HKLiveWorkoutBuilder", "nil", "HKWorkoutConfiguration", "nil", "BOOL", "YES"),
            keywords("HKHealthStore *a0 = nil; HKObjectType *a1 = nil; HKQuantityType *a2 = nil; HKCategoryType *a3 = nil; HKCharacteristicType *a4 = nil; HKCorrelationType *a5 = nil; HKQuantity *a6 = nil; HKUnit *a7 = nil; HKQuantitySample *a8 = nil; HKCategorySample *a9 = nil; HKCorrelation *a10 = nil; HKWorkout *a11 = nil; HKActivitySummary *a12 = nil; HKStatistics *a13 = nil; HKStatisticsCollection *a14 = nil; HKSource *a15 = nil; HKDevice *a16 = nil; HKQuery *a17 = nil; HKSampleQuery *a18 = nil; HKStatisticsQuery *a19 = nil; HKObserverQuery *a20 = nil; HKAnchoredObjectQuery *a21 = nil; HKWorkoutBuilder *a22 = nil; HKLiveWorkoutBuilder *a23 = nil; HKWorkoutConfiguration *a24 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("HKHealthStore *a0 = nil; HKObjectType *a1 = nil; HKQuantityType *a2 = nil; HKCategoryType *a3 = nil; HKCharacteristicType *a4 = nil; HKCorrelationType *a5 = nil; HKQuantity *a6 = nil; HKUnit *a7 = nil; HKQuantitySample *a8 = nil; HKCategorySample *a9 = nil; HKCorrelation *a10 = nil; HKWorkout *a11 = nil; HKActivitySummary *a12 = nil; HKStatistics *a13 = nil; HKStatisticsCollection *a14 = nil; HKSource *a15 = nil; HKDevice *a16 = nil; HKQuery *a17 = nil; HKSampleQuery *a18 = nil; HKStatisticsQuery *a19 = nil; HKObserverQuery *a20 = nil; HKAnchoredObjectQuery *a21 = nil; HKWorkoutBuilder *a22 = nil; HKLiveWorkoutBuilder *a23 = nil; HKWorkoutConfiguration *a24 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("HKHealthStore", "nil", "HKQuantity", "nil", "BOOL", "YES"),
            keywords("HKHealthStore *a = nil; HKQuantity *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("HKHealthStore *a = nil; HKQuantity *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("<form", "<input", "required", "</form"),
            keywords("<form><input required></form>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf<String>(),
            strings("<form><input required></form>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<input", "type", "required"),
            keywords("<input type=\"text\" required>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"text\""),
            strings("<input type=\"text\" required>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("import", "import", "True"),
            keywords("import fitbit\nimport healthkit\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("import fitbit\nimport healthkit\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("import", "import", "True"),
            keywords("import fitbit\nimport healthkit\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("import fitbit\nimport healthkit\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a = 319; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a = 319; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 319\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 319\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 319\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 319\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 319\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 319\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 319; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 319; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 319\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 319\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 319\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 319\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 319; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 319; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 319; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 319; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("HealthConnectClient true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("HealthConnectClient true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("HealthConnectClient true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("HealthConnectClient true", SyntaxLanguage.PLAIN)
        )
    }
}
