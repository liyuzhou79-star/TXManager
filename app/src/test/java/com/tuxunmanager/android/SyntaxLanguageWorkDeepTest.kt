package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageWorkDeepTest: workdeep audit tests
 * in v0.1.436 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageWorkDeepTest {

    @Test
    fun workdeep436KotlinJavaScala() {
        // v0.1.436 workdeep audit: Kotlin enqueueUniqueWork and setBackoffCriteria, Java enqueueUniqueWork, Scala enqueueUniqueWork, WorkManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "WorkManager", "val", "OneTimeWorkRequest", "val", "PeriodicWorkRequest", "val", "Constraints", "val", "BackoffPolicy", "val", "ExistingWorkPolicy", "val", "WorkInfo", "val", "Worker", "val", "CoroutineWorker", "val", "ListenableWorker", "val", "WorkRequest", "val", "ExistingPeriodicWorkPolicy", "val", "NetworkType", "val", "OutOfQuotaPolicy", "val", "ForegroundInfo", "val", "WorkContinuation", "val", "Operation", "val", "InputMerger", "val", "ArrayCreatingInputMerger", "val", "OverwritingInputMerger", "val", "enqueueUniqueWork", "val", "enqueueUniquePeriodicWork", "val", "beginWith", "val", "beginUniqueWork", "val", "cancelWorkById", "val", "cancelAllWorkByTag", "val", "cancelUniqueWork", "val", "cancelAllWork", "val", "pruneWork", "val", "getWorkInfoById", "val", "getWorkInfosByTag", "val", "getWorkInfosForUniqueWork", "val", "getWorkInfoByIdLiveData", "val", "getWorkInfosByTagLiveData", "val", "getWorkInfosForUniqueWorkLiveData", "val", "getWorkInfos", "val", "getWorkInfosLiveData", "val", "getWorkInfoByIdFlow", "val", "getWorkInfosFlow", "val", "setBackoffCriteria", "val", "setConstraints", "val", "setExpedited", "val", "setInitialDelay", "val", "setInputData", "val", "addTag", "val", "setInputMerger", "val", "setRequiredNetworkType", "val", "setRequiresCharging", "val", "setRequiresDeviceIdle", "val", "setRequiresBatteryNotLow", "val", "setRequiresStorageNotLow", "val", "addContentUriTrigger", "val", "setTriggerContentUpdateDelay", "val", "setTriggerContentMaxDelay", "val", "EXPONENTIAL", "val", "LINEAR", "val", "APPEND", "val", "APPEND_OR_REPLACE", "val", "CANCEL_AND_REENQUEUE", "val", "ENQUEUED", "val", "SUCCEEDED", "val", "BLOCKED", "val", "CANCELLED", "val", "UNMETERED", "val", "NOT_ROAMING", "val", "METERED", "val", "TEMPORARILY_UNMETERED", "val", "NOT_REQUIRED", "val", "RUN_AS_NON_EXPEDITED_WORK_REQUEST", "val", "DROP_WORK_REQUEST", "val", "doWork", "val", "isStopped", "val", "getInputData", "val", "getTags", "val", "getRunAttemptCount", "val", "setProgressAsync", "val", "setForeground", "val", "setForegroundAsync", "val", "getOutputData", "val", "getConstraints", "val", "getInitialDelayMillis", "val", "getPeriodicityInfo", "val", "getStopReason", "val", "MAX_BACKOFF_MILLIS", "val", "MIN_BACKOFF_MILLIS", "val", "DEFAULT_BACKOFF_DELAY_MILLIS", "val", "MIN_PERIODIC_INTERVAL_MILLIS", "val", "MIN_PERIODIC_FLEX_MILLIS", "val", "setMinimumLoggingLevel", "val", "setWorkerFactory", "val", "setTaskExecutor", "val", "setJobSchedulerJobIdRange", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: WorkManager = x; val a1: OneTimeWorkRequest = x; val a2: PeriodicWorkRequest = x; val a3: Constraints = x; val a4: BackoffPolicy = x; val a5: ExistingWorkPolicy = x; val a6: WorkInfo = x; val a7: Worker = x; val a8: CoroutineWorker = x; val a9: ListenableWorker = x; val a10: WorkRequest = x; val a11: ExistingPeriodicWorkPolicy = x; val a12: NetworkType = x; val a13: OutOfQuotaPolicy = x; val a14: ForegroundInfo = x; val a15: WorkContinuation = x; val a16: Operation = x; val a17: InputMerger = x; val a18: ArrayCreatingInputMerger = x; val a19: OverwritingInputMerger = x; val a20: enqueueUniqueWork = x; val a21: enqueueUniquePeriodicWork = x; val a22: beginWith = x; val a23: beginUniqueWork = x; val a24: cancelWorkById = x; val a25: cancelAllWorkByTag = x; val a26: cancelUniqueWork = x; val a27: cancelAllWork = x; val a28: pruneWork = x; val a29: getWorkInfoById = x; val a30: getWorkInfosByTag = x; val a31: getWorkInfosForUniqueWork = x; val a32: getWorkInfoByIdLiveData = x; val a33: getWorkInfosByTagLiveData = x; val a34: getWorkInfosForUniqueWorkLiveData = x; val a35: getWorkInfos = x; val a36: getWorkInfosLiveData = x; val a37: getWorkInfoByIdFlow = x; val a38: getWorkInfosFlow = x; val a39: setBackoffCriteria = x; val a40: setConstraints = x; val a41: setExpedited = x; val a42: setInitialDelay = x; val a43: setInputData = x; val a44: addTag = x; val a45: setInputMerger = x; val a46: setRequiredNetworkType = x; val a47: setRequiresCharging = x; val a48: setRequiresDeviceIdle = x; val a49: setRequiresBatteryNotLow = x; val a50: setRequiresStorageNotLow = x; val a51: addContentUriTrigger = x; val a52: setTriggerContentUpdateDelay = x; val a53: setTriggerContentMaxDelay = x; val a54: EXPONENTIAL = x; val a55: LINEAR = x; val a56: APPEND = x; val a57: APPEND_OR_REPLACE = x; val a58: CANCEL_AND_REENQUEUE = x; val a59: ENQUEUED = x; val a60: SUCCEEDED = x; val a61: BLOCKED = x; val a62: CANCELLED = x; val a63: UNMETERED = x; val a64: NOT_ROAMING = x; val a65: METERED = x; val a66: TEMPORARILY_UNMETERED = x; val a67: NOT_REQUIRED = x; val a68: RUN_AS_NON_EXPEDITED_WORK_REQUEST = x; val a69: DROP_WORK_REQUEST = x; val a70: doWork = x; val a71: isStopped = x; val a72: getInputData = x; val a73: getTags = x; val a74: getRunAttemptCount = x; val a75: setProgressAsync = x; val a76: setForeground = x; val a77: setForegroundAsync = x; val a78: getOutputData = x; val a79: getConstraints = x; val a80: getInitialDelayMillis = x; val a81: getPeriodicityInfo = x; val a82: getStopReason = x; val a83: MAX_BACKOFF_MILLIS = x; val a84: MIN_BACKOFF_MILLIS = x; val a85: DEFAULT_BACKOFF_DELAY_MILLIS = x; val a86: MIN_PERIODIC_INTERVAL_MILLIS = x; val a87: MIN_PERIODIC_FLEX_MILLIS = x; val a88: setMinimumLoggingLevel = x; val a89: setWorkerFactory = x; val a90: setTaskExecutor = x; val a91: setJobSchedulerJobIdRange = x; val a92: workmanager = x; val a93: worker = x; val a94: background = x; val a95: android = x; val a96: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WorkManager = x; val a1: OneTimeWorkRequest = x; val a2: PeriodicWorkRequest = x; val a3: Constraints = x; val a4: BackoffPolicy = x; val a5: ExistingWorkPolicy = x; val a6: WorkInfo = x; val a7: Worker = x; val a8: CoroutineWorker = x; val a9: ListenableWorker = x; val a10: WorkRequest = x; val a11: ExistingPeriodicWorkPolicy = x; val a12: NetworkType = x; val a13: OutOfQuotaPolicy = x; val a14: ForegroundInfo = x; val a15: WorkContinuation = x; val a16: Operation = x; val a17: InputMerger = x; val a18: ArrayCreatingInputMerger = x; val a19: OverwritingInputMerger = x; val a20: enqueueUniqueWork = x; val a21: enqueueUniquePeriodicWork = x; val a22: beginWith = x; val a23: beginUniqueWork = x; val a24: cancelWorkById = x; val a25: cancelAllWorkByTag = x; val a26: cancelUniqueWork = x; val a27: cancelAllWork = x; val a28: pruneWork = x; val a29: getWorkInfoById = x; val a30: getWorkInfosByTag = x; val a31: getWorkInfosForUniqueWork = x; val a32: getWorkInfoByIdLiveData = x; val a33: getWorkInfosByTagLiveData = x; val a34: getWorkInfosForUniqueWorkLiveData = x; val a35: getWorkInfos = x; val a36: getWorkInfosLiveData = x; val a37: getWorkInfoByIdFlow = x; val a38: getWorkInfosFlow = x; val a39: setBackoffCriteria = x; val a40: setConstraints = x; val a41: setExpedited = x; val a42: setInitialDelay = x; val a43: setInputData = x; val a44: addTag = x; val a45: setInputMerger = x; val a46: setRequiredNetworkType = x; val a47: setRequiresCharging = x; val a48: setRequiresDeviceIdle = x; val a49: setRequiresBatteryNotLow = x; val a50: setRequiresStorageNotLow = x; val a51: addContentUriTrigger = x; val a52: setTriggerContentUpdateDelay = x; val a53: setTriggerContentMaxDelay = x; val a54: EXPONENTIAL = x; val a55: LINEAR = x; val a56: APPEND = x; val a57: APPEND_OR_REPLACE = x; val a58: CANCEL_AND_REENQUEUE = x; val a59: ENQUEUED = x; val a60: SUCCEEDED = x; val a61: BLOCKED = x; val a62: CANCELLED = x; val a63: UNMETERED = x; val a64: NOT_ROAMING = x; val a65: METERED = x; val a66: TEMPORARILY_UNMETERED = x; val a67: NOT_REQUIRED = x; val a68: RUN_AS_NON_EXPEDITED_WORK_REQUEST = x; val a69: DROP_WORK_REQUEST = x; val a70: doWork = x; val a71: isStopped = x; val a72: getInputData = x; val a73: getTags = x; val a74: getRunAttemptCount = x; val a75: setProgressAsync = x; val a76: setForeground = x; val a77: setForegroundAsync = x; val a78: getOutputData = x; val a79: getConstraints = x; val a80: getInitialDelayMillis = x; val a81: getPeriodicityInfo = x; val a82: getStopReason = x; val a83: MAX_BACKOFF_MILLIS = x; val a84: MIN_BACKOFF_MILLIS = x; val a85: DEFAULT_BACKOFF_DELAY_MILLIS = x; val a86: MIN_PERIODIC_INTERVAL_MILLIS = x; val a87: MIN_PERIODIC_FLEX_MILLIS = x; val a88: setMinimumLoggingLevel = x; val a89: setWorkerFactory = x; val a90: setTaskExecutor = x; val a91: setJobSchedulerJobIdRange = x; val a92: workmanager = x; val a93: worker = x; val a94: background = x; val a95: android = x; val a96: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "PENDING", "val", "val", "val", "val", "true"),
            keywords("val a0: workmanager = x; val a1: worker = x; val a2: background = x; val a3: service = x; val a4: task = x; val a5: job = x; val a6: queue = x; val a7: scheduler = x; val a8: OK = x; val a9: ERROR = x; val a10: PENDING = x; val a11: ACTIVE = x; val a12: android = x; val a13: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: workmanager = x; val a1: worker = x; val a2: background = x; val a3: service = x; val a4: task = x; val a5: job = x; val a6: queue = x; val a7: scheduler = x; val a8: OK = x; val a9: ERROR = x; val a10: PENDING = x; val a11: ACTIVE = x; val a12: android = x; val a13: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("WorkManager", "null", "OneTimeWorkRequest", "null", "PeriodicWorkRequest", "null", "Constraints", "null", "BackoffPolicy", "null", "ExistingWorkPolicy", "null", "WorkInfo", "null", "Worker", "null", "CoroutineWorker", "null", "ListenableWorker", "null", "WorkRequest", "null", "ExistingPeriodicWorkPolicy", "null", "NetworkType", "null", "OutOfQuotaPolicy", "null", "ForegroundInfo", "null", "WorkContinuation", "null", "Operation", "null", "InputMerger", "null", "ArrayCreatingInputMerger", "null", "OverwritingInputMerger", "null", "enqueueUniqueWork", "null", "enqueueUniquePeriodicWork", "null", "beginWith", "null", "beginUniqueWork", "null", "cancelWorkById", "null", "cancelAllWorkByTag", "null", "cancelUniqueWork", "null", "cancelAllWork", "null", "pruneWork", "null", "getWorkInfoById", "null", "getWorkInfosByTag", "null", "getWorkInfosForUniqueWork", "null", "getWorkInfoByIdLiveData", "null", "getWorkInfosByTagLiveData", "null", "getWorkInfosForUniqueWorkLiveData", "null", "getWorkInfos", "null", "getWorkInfosLiveData", "null", "getWorkInfoByIdFlow", "null", "getWorkInfosFlow", "null", "setBackoffCriteria", "null", "setConstraints", "null", "setExpedited", "null", "setInitialDelay", "null", "setInputData", "null", "addTag", "null", "setInputMerger", "null", "setRequiredNetworkType", "null", "setRequiresCharging", "null", "setRequiresDeviceIdle", "null", "setRequiresBatteryNotLow", "null", "setRequiresStorageNotLow", "null", "addContentUriTrigger", "null", "setTriggerContentUpdateDelay", "null", "setTriggerContentMaxDelay", "null", "EXPONENTIAL", "null", "LINEAR", "null", "APPEND", "null", "APPEND_OR_REPLACE", "null", "CANCEL_AND_REENQUEUE", "null", "ENQUEUED", "null", "SUCCEEDED", "null", "BLOCKED", "null", "CANCELLED", "null", "UNMETERED", "null", "NOT_ROAMING", "null", "METERED", "null", "TEMPORARILY_UNMETERED", "null", "NOT_REQUIRED", "null", "RUN_AS_NON_EXPEDITED_WORK_REQUEST", "null", "DROP_WORK_REQUEST", "null", "doWork", "null", "isStopped", "null", "getInputData", "null", "getTags", "null", "getRunAttemptCount", "null", "setProgressAsync", "null", "setForeground", "null", "setForegroundAsync", "null", "getOutputData", "null", "getConstraints", "null", "getInitialDelayMillis", "null", "getPeriodicityInfo", "null", "getStopReason", "null", "MAX_BACKOFF_MILLIS", "null", "MIN_BACKOFF_MILLIS", "null", "DEFAULT_BACKOFF_DELAY_MILLIS", "null", "MIN_PERIODIC_INTERVAL_MILLIS", "null", "MIN_PERIODIC_FLEX_MILLIS", "null", "setMinimumLoggingLevel", "null", "setWorkerFactory", "null", "setTaskExecutor", "null", "setJobSchedulerJobIdRange", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("WorkManager a0 = null; OneTimeWorkRequest a1 = null; PeriodicWorkRequest a2 = null; Constraints a3 = null; BackoffPolicy a4 = null; ExistingWorkPolicy a5 = null; WorkInfo a6 = null; Worker a7 = null; CoroutineWorker a8 = null; ListenableWorker a9 = null; WorkRequest a10 = null; ExistingPeriodicWorkPolicy a11 = null; NetworkType a12 = null; OutOfQuotaPolicy a13 = null; ForegroundInfo a14 = null; WorkContinuation a15 = null; Operation a16 = null; InputMerger a17 = null; ArrayCreatingInputMerger a18 = null; OverwritingInputMerger a19 = null; enqueueUniqueWork a20 = null; enqueueUniquePeriodicWork a21 = null; beginWith a22 = null; beginUniqueWork a23 = null; cancelWorkById a24 = null; cancelAllWorkByTag a25 = null; cancelUniqueWork a26 = null; cancelAllWork a27 = null; pruneWork a28 = null; getWorkInfoById a29 = null; getWorkInfosByTag a30 = null; getWorkInfosForUniqueWork a31 = null; getWorkInfoByIdLiveData a32 = null; getWorkInfosByTagLiveData a33 = null; getWorkInfosForUniqueWorkLiveData a34 = null; getWorkInfos a35 = null; getWorkInfosLiveData a36 = null; getWorkInfoByIdFlow a37 = null; getWorkInfosFlow a38 = null; setBackoffCriteria a39 = null; setConstraints a40 = null; setExpedited a41 = null; setInitialDelay a42 = null; setInputData a43 = null; addTag a44 = null; setInputMerger a45 = null; setRequiredNetworkType a46 = null; setRequiresCharging a47 = null; setRequiresDeviceIdle a48 = null; setRequiresBatteryNotLow a49 = null; setRequiresStorageNotLow a50 = null; addContentUriTrigger a51 = null; setTriggerContentUpdateDelay a52 = null; setTriggerContentMaxDelay a53 = null; EXPONENTIAL a54 = null; LINEAR a55 = null; APPEND a56 = null; APPEND_OR_REPLACE a57 = null; CANCEL_AND_REENQUEUE a58 = null; ENQUEUED a59 = null; SUCCEEDED a60 = null; BLOCKED a61 = null; CANCELLED a62 = null; UNMETERED a63 = null; NOT_ROAMING a64 = null; METERED a65 = null; TEMPORARILY_UNMETERED a66 = null; NOT_REQUIRED a67 = null; RUN_AS_NON_EXPEDITED_WORK_REQUEST a68 = null; DROP_WORK_REQUEST a69 = null; doWork a70 = null; isStopped a71 = null; getInputData a72 = null; getTags a73 = null; getRunAttemptCount a74 = null; setProgressAsync a75 = null; setForeground a76 = null; setForegroundAsync a77 = null; getOutputData a78 = null; getConstraints a79 = null; getInitialDelayMillis a80 = null; getPeriodicityInfo a81 = null; getStopReason a82 = null; MAX_BACKOFF_MILLIS a83 = null; MIN_BACKOFF_MILLIS a84 = null; DEFAULT_BACKOFF_DELAY_MILLIS a85 = null; MIN_PERIODIC_INTERVAL_MILLIS a86 = null; MIN_PERIODIC_FLEX_MILLIS a87 = null; setMinimumLoggingLevel a88 = null; setWorkerFactory a89 = null; setTaskExecutor a90 = null; setJobSchedulerJobIdRange a91 = null; workmanager a92 = null; worker a93 = null; background a94 = null; android a95 = null; androidx a96 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("WorkManager a0 = null; OneTimeWorkRequest a1 = null; PeriodicWorkRequest a2 = null; Constraints a3 = null; BackoffPolicy a4 = null; ExistingWorkPolicy a5 = null; WorkInfo a6 = null; Worker a7 = null; CoroutineWorker a8 = null; ListenableWorker a9 = null; WorkRequest a10 = null; ExistingPeriodicWorkPolicy a11 = null; NetworkType a12 = null; OutOfQuotaPolicy a13 = null; ForegroundInfo a14 = null; WorkContinuation a15 = null; Operation a16 = null; InputMerger a17 = null; ArrayCreatingInputMerger a18 = null; OverwritingInputMerger a19 = null; enqueueUniqueWork a20 = null; enqueueUniquePeriodicWork a21 = null; beginWith a22 = null; beginUniqueWork a23 = null; cancelWorkById a24 = null; cancelAllWorkByTag a25 = null; cancelUniqueWork a26 = null; cancelAllWork a27 = null; pruneWork a28 = null; getWorkInfoById a29 = null; getWorkInfosByTag a30 = null; getWorkInfosForUniqueWork a31 = null; getWorkInfoByIdLiveData a32 = null; getWorkInfosByTagLiveData a33 = null; getWorkInfosForUniqueWorkLiveData a34 = null; getWorkInfos a35 = null; getWorkInfosLiveData a36 = null; getWorkInfoByIdFlow a37 = null; getWorkInfosFlow a38 = null; setBackoffCriteria a39 = null; setConstraints a40 = null; setExpedited a41 = null; setInitialDelay a42 = null; setInputData a43 = null; addTag a44 = null; setInputMerger a45 = null; setRequiredNetworkType a46 = null; setRequiresCharging a47 = null; setRequiresDeviceIdle a48 = null; setRequiresBatteryNotLow a49 = null; setRequiresStorageNotLow a50 = null; addContentUriTrigger a51 = null; setTriggerContentUpdateDelay a52 = null; setTriggerContentMaxDelay a53 = null; EXPONENTIAL a54 = null; LINEAR a55 = null; APPEND a56 = null; APPEND_OR_REPLACE a57 = null; CANCEL_AND_REENQUEUE a58 = null; ENQUEUED a59 = null; SUCCEEDED a60 = null; BLOCKED a61 = null; CANCELLED a62 = null; UNMETERED a63 = null; NOT_ROAMING a64 = null; METERED a65 = null; TEMPORARILY_UNMETERED a66 = null; NOT_REQUIRED a67 = null; RUN_AS_NON_EXPEDITED_WORK_REQUEST a68 = null; DROP_WORK_REQUEST a69 = null; doWork a70 = null; isStopped a71 = null; getInputData a72 = null; getTags a73 = null; getRunAttemptCount a74 = null; setProgressAsync a75 = null; setForeground a76 = null; setForegroundAsync a77 = null; getOutputData a78 = null; getConstraints a79 = null; getInitialDelayMillis a80 = null; getPeriodicityInfo a81 = null; getStopReason a82 = null; MAX_BACKOFF_MILLIS a83 = null; MIN_BACKOFF_MILLIS a84 = null; DEFAULT_BACKOFF_DELAY_MILLIS a85 = null; MIN_PERIODIC_INTERVAL_MILLIS a86 = null; MIN_PERIODIC_FLEX_MILLIS a87 = null; setMinimumLoggingLevel a88 = null; setWorkerFactory a89 = null; setTaskExecutor a90 = null; setJobSchedulerJobIdRange a91 = null; workmanager a92 = null; worker a93 = null; background a94 = null; android a95 = null; androidx a96 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "boolean", "true"),
            keywords("workmanager a0 = null; worker a1 = null; background a2 = null; service a3 = null; task a4 = null; job a5 = null; queue a6 = null; scheduler a7 = null; OK a8 = null; ERROR a9 = null; PENDING a10 = null; ACTIVE a11 = null; android a12 = null; androidx a13 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("workmanager a0 = null; worker a1 = null; background a2 = null; service a3 = null; task a4 = null; job a5 = null; queue a6 = null; scheduler a7 = null; OK a8 = null; ERROR a9 = null; PENDING a10 = null; ACTIVE a11 = null; android a12 = null; androidx a13 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "WorkManager", "null", "val", "OneTimeWorkRequest", "null", "val", "PeriodicWorkRequest", "null", "val", "Constraints", "null", "val", "BackoffPolicy", "null", "val", "ExistingWorkPolicy", "null", "val", "WorkInfo", "null", "val", "Worker", "null", "val", "CoroutineWorker", "null", "val", "ListenableWorker", "null", "val", "WorkRequest", "null", "val", "ExistingPeriodicWorkPolicy", "null", "val", "NetworkType", "null", "val", "OutOfQuotaPolicy", "null", "val", "ForegroundInfo", "null", "val", "WorkContinuation", "null", "val", "Operation", "null", "val", "InputMerger", "null", "val", "ArrayCreatingInputMerger", "null", "val", "OverwritingInputMerger", "null", "val", "enqueueUniqueWork", "null", "val", "enqueueUniquePeriodicWork", "null", "val", "beginWith", "null", "val", "beginUniqueWork", "null", "val", "cancelWorkById", "null", "val", "cancelAllWorkByTag", "null", "val", "cancelUniqueWork", "null", "val", "cancelAllWork", "null", "val", "pruneWork", "null", "val", "getWorkInfoById", "null", "val", "getWorkInfosByTag", "null", "val", "getWorkInfosForUniqueWork", "null", "val", "getWorkInfoByIdLiveData", "null", "val", "getWorkInfosByTagLiveData", "null", "val", "getWorkInfosForUniqueWorkLiveData", "null", "val", "getWorkInfos", "null", "val", "getWorkInfosLiveData", "null", "val", "getWorkInfoByIdFlow", "null", "val", "getWorkInfosFlow", "null", "val", "setBackoffCriteria", "null", "val", "setConstraints", "null", "val", "setExpedited", "null", "val", "setInitialDelay", "null", "val", "setInputData", "null", "val", "addTag", "null", "val", "setInputMerger", "null", "val", "setRequiredNetworkType", "null", "val", "setRequiresCharging", "null", "val", "setRequiresDeviceIdle", "null", "val", "setRequiresBatteryNotLow", "null", "val", "setRequiresStorageNotLow", "null", "val", "addContentUriTrigger", "null", "val", "setTriggerContentUpdateDelay", "null", "val", "setTriggerContentMaxDelay", "null", "val", "EXPONENTIAL", "null", "val", "LINEAR", "null", "val", "APPEND", "null", "val", "APPEND_OR_REPLACE", "null", "val", "CANCEL_AND_REENQUEUE", "null", "val", "ENQUEUED", "null", "val", "SUCCEEDED", "null", "val", "BLOCKED", "null", "val", "CANCELLED", "null", "val", "UNMETERED", "null", "val", "NOT_ROAMING", "null", "val", "METERED", "null", "val", "TEMPORARILY_UNMETERED", "null", "val", "NOT_REQUIRED", "null", "val", "RUN_AS_NON_EXPEDITED_WORK_REQUEST", "null", "val", "DROP_WORK_REQUEST", "null", "val", "doWork", "null", "val", "isStopped", "null", "val", "getInputData", "null", "val", "getTags", "null", "val", "getRunAttemptCount", "null", "val", "setProgressAsync", "null", "val", "setForeground", "null", "val", "setForegroundAsync", "null", "val", "getOutputData", "null", "val", "getConstraints", "null", "val", "getInitialDelayMillis", "null", "val", "getPeriodicityInfo", "null", "val", "getStopReason", "null", "val", "MAX_BACKOFF_MILLIS", "null", "val", "MIN_BACKOFF_MILLIS", "null", "val", "DEFAULT_BACKOFF_DELAY_MILLIS", "null", "val", "MIN_PERIODIC_INTERVAL_MILLIS", "null", "val", "MIN_PERIODIC_FLEX_MILLIS", "null", "val", "setMinimumLoggingLevel", "null", "val", "setWorkerFactory", "null", "val", "setTaskExecutor", "null", "val", "setJobSchedulerJobIdRange", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: WorkManager = null; val a1: OneTimeWorkRequest = null; val a2: PeriodicWorkRequest = null; val a3: Constraints = null; val a4: BackoffPolicy = null; val a5: ExistingWorkPolicy = null; val a6: WorkInfo = null; val a7: Worker = null; val a8: CoroutineWorker = null; val a9: ListenableWorker = null; val a10: WorkRequest = null; val a11: ExistingPeriodicWorkPolicy = null; val a12: NetworkType = null; val a13: OutOfQuotaPolicy = null; val a14: ForegroundInfo = null; val a15: WorkContinuation = null; val a16: Operation = null; val a17: InputMerger = null; val a18: ArrayCreatingInputMerger = null; val a19: OverwritingInputMerger = null; val a20: enqueueUniqueWork = null; val a21: enqueueUniquePeriodicWork = null; val a22: beginWith = null; val a23: beginUniqueWork = null; val a24: cancelWorkById = null; val a25: cancelAllWorkByTag = null; val a26: cancelUniqueWork = null; val a27: cancelAllWork = null; val a28: pruneWork = null; val a29: getWorkInfoById = null; val a30: getWorkInfosByTag = null; val a31: getWorkInfosForUniqueWork = null; val a32: getWorkInfoByIdLiveData = null; val a33: getWorkInfosByTagLiveData = null; val a34: getWorkInfosForUniqueWorkLiveData = null; val a35: getWorkInfos = null; val a36: getWorkInfosLiveData = null; val a37: getWorkInfoByIdFlow = null; val a38: getWorkInfosFlow = null; val a39: setBackoffCriteria = null; val a40: setConstraints = null; val a41: setExpedited = null; val a42: setInitialDelay = null; val a43: setInputData = null; val a44: addTag = null; val a45: setInputMerger = null; val a46: setRequiredNetworkType = null; val a47: setRequiresCharging = null; val a48: setRequiresDeviceIdle = null; val a49: setRequiresBatteryNotLow = null; val a50: setRequiresStorageNotLow = null; val a51: addContentUriTrigger = null; val a52: setTriggerContentUpdateDelay = null; val a53: setTriggerContentMaxDelay = null; val a54: EXPONENTIAL = null; val a55: LINEAR = null; val a56: APPEND = null; val a57: APPEND_OR_REPLACE = null; val a58: CANCEL_AND_REENQUEUE = null; val a59: ENQUEUED = null; val a60: SUCCEEDED = null; val a61: BLOCKED = null; val a62: CANCELLED = null; val a63: UNMETERED = null; val a64: NOT_ROAMING = null; val a65: METERED = null; val a66: TEMPORARILY_UNMETERED = null; val a67: NOT_REQUIRED = null; val a68: RUN_AS_NON_EXPEDITED_WORK_REQUEST = null; val a69: DROP_WORK_REQUEST = null; val a70: doWork = null; val a71: isStopped = null; val a72: getInputData = null; val a73: getTags = null; val a74: getRunAttemptCount = null; val a75: setProgressAsync = null; val a76: setForeground = null; val a77: setForegroundAsync = null; val a78: getOutputData = null; val a79: getConstraints = null; val a80: getInitialDelayMillis = null; val a81: getPeriodicityInfo = null; val a82: getStopReason = null; val a83: MAX_BACKOFF_MILLIS = null; val a84: MIN_BACKOFF_MILLIS = null; val a85: DEFAULT_BACKOFF_DELAY_MILLIS = null; val a86: MIN_PERIODIC_INTERVAL_MILLIS = null; val a87: MIN_PERIODIC_FLEX_MILLIS = null; val a88: setMinimumLoggingLevel = null; val a89: setWorkerFactory = null; val a90: setTaskExecutor = null; val a91: setJobSchedulerJobIdRange = null; val a92: workmanager = null; val a93: worker = null; val a94: background = null; val a95: android = null; val a96: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WorkManager = null; val a1: OneTimeWorkRequest = null; val a2: PeriodicWorkRequest = null; val a3: Constraints = null; val a4: BackoffPolicy = null; val a5: ExistingWorkPolicy = null; val a6: WorkInfo = null; val a7: Worker = null; val a8: CoroutineWorker = null; val a9: ListenableWorker = null; val a10: WorkRequest = null; val a11: ExistingPeriodicWorkPolicy = null; val a12: NetworkType = null; val a13: OutOfQuotaPolicy = null; val a14: ForegroundInfo = null; val a15: WorkContinuation = null; val a16: Operation = null; val a17: InputMerger = null; val a18: ArrayCreatingInputMerger = null; val a19: OverwritingInputMerger = null; val a20: enqueueUniqueWork = null; val a21: enqueueUniquePeriodicWork = null; val a22: beginWith = null; val a23: beginUniqueWork = null; val a24: cancelWorkById = null; val a25: cancelAllWorkByTag = null; val a26: cancelUniqueWork = null; val a27: cancelAllWork = null; val a28: pruneWork = null; val a29: getWorkInfoById = null; val a30: getWorkInfosByTag = null; val a31: getWorkInfosForUniqueWork = null; val a32: getWorkInfoByIdLiveData = null; val a33: getWorkInfosByTagLiveData = null; val a34: getWorkInfosForUniqueWorkLiveData = null; val a35: getWorkInfos = null; val a36: getWorkInfosLiveData = null; val a37: getWorkInfoByIdFlow = null; val a38: getWorkInfosFlow = null; val a39: setBackoffCriteria = null; val a40: setConstraints = null; val a41: setExpedited = null; val a42: setInitialDelay = null; val a43: setInputData = null; val a44: addTag = null; val a45: setInputMerger = null; val a46: setRequiredNetworkType = null; val a47: setRequiresCharging = null; val a48: setRequiresDeviceIdle = null; val a49: setRequiresBatteryNotLow = null; val a50: setRequiresStorageNotLow = null; val a51: addContentUriTrigger = null; val a52: setTriggerContentUpdateDelay = null; val a53: setTriggerContentMaxDelay = null; val a54: EXPONENTIAL = null; val a55: LINEAR = null; val a56: APPEND = null; val a57: APPEND_OR_REPLACE = null; val a58: CANCEL_AND_REENQUEUE = null; val a59: ENQUEUED = null; val a60: SUCCEEDED = null; val a61: BLOCKED = null; val a62: CANCELLED = null; val a63: UNMETERED = null; val a64: NOT_ROAMING = null; val a65: METERED = null; val a66: TEMPORARILY_UNMETERED = null; val a67: NOT_REQUIRED = null; val a68: RUN_AS_NON_EXPEDITED_WORK_REQUEST = null; val a69: DROP_WORK_REQUEST = null; val a70: doWork = null; val a71: isStopped = null; val a72: getInputData = null; val a73: getTags = null; val a74: getRunAttemptCount = null; val a75: setProgressAsync = null; val a76: setForeground = null; val a77: setForegroundAsync = null; val a78: getOutputData = null; val a79: getConstraints = null; val a80: getInitialDelayMillis = null; val a81: getPeriodicityInfo = null; val a82: getStopReason = null; val a83: MAX_BACKOFF_MILLIS = null; val a84: MIN_BACKOFF_MILLIS = null; val a85: DEFAULT_BACKOFF_DELAY_MILLIS = null; val a86: MIN_PERIODIC_INTERVAL_MILLIS = null; val a87: MIN_PERIODIC_FLEX_MILLIS = null; val a88: setMinimumLoggingLevel = null; val a89: setWorkerFactory = null; val a90: setTaskExecutor = null; val a91: setJobSchedulerJobIdRange = null; val a92: workmanager = null; val a93: worker = null; val a94: background = null; val a95: android = null; val a96: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "PENDING", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: workmanager = null; val a1: worker = null; val a2: background = null; val a3: service = null; val a4: task = null; val a5: job = null; val a6: queue = null; val a7: scheduler = null; val a8: OK = null; val a9: ERROR = null; val a10: PENDING = null; val a11: ACTIVE = null; val a12: android = null; val a13: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: workmanager = null; val a1: worker = null; val a2: background = null; val a3: service = null; val a4: task = null; val a5: job = null; val a6: queue = null; val a7: scheduler = null; val a8: OK = null; val a9: ERROR = null; val a10: PENDING = null; val a11: ACTIVE = null; val a12: android = null; val a13: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun workdeep436JsSwiftGroovyObjc() {
        // v0.1.436 workdeep audit: JS enqueueUniqueWork stays plain and ServiceWorker and window dye as before, Swift OperationQueue dyes as before, Groovy enqueueUniqueWork dyes, ObjC NSOperationQueue dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "ServiceWorker", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = enqueueUniqueWork; const a1 = ServiceWorker; const a2 = window; const a3 = navigator; const a4 = workmanager; const a5 = worker; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = enqueueUniqueWork; const a1 = ServiceWorker; const a2 = window; const a3 = navigator; const a4 = workmanager; const a5 = worker; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "ServiceWorker", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = enqueueUniqueWork; const a1 = ServiceWorker; const a2 = window; const a3 = navigator; const a4 = workmanager; const a5 = worker; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = enqueueUniqueWork; const a1 = ServiceWorker; const a2 = window; const a3 = navigator; const a4 = workmanager; const a5 = worker; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "ServiceWorker", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: enqueueUniqueWork = x; let a1: ServiceWorker = x; let a2: window = x; let a3: navigator = x; let a4: workmanager = x; let a5: worker = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: enqueueUniqueWork = x; let a1: ServiceWorker = x; let a2: window = x; let a3: navigator = x; let a4: workmanager = x; let a5: worker = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "ServiceWorker", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: enqueueUniqueWork = x; let a1: ServiceWorker = x; let a2: window = x; let a3: navigator = x; let a4: workmanager = x; let a5: worker = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: enqueueUniqueWork = x; let a1: ServiceWorker = x; let a2: window = x; let a3: navigator = x; let a4: workmanager = x; let a5: worker = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "OperationQueue", "var", "DispatchQueue", "var", "var", "var", "let", "true"),
            keywords("var a0: OperationQueue = x; var a1: DispatchQueue = x; var a2: enqueueUniqueWork = x; var a3: foundation = x; var a4: workmanager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: OperationQueue = x; var a1: DispatchQueue = x; var a2: enqueueUniqueWork = x; var a3: foundation = x; var a4: workmanager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "OperationQueue", "var", "DispatchQueue", "var", "var", "var", "let", "true"),
            keywords("var a0: OperationQueue = x; var a1: DispatchQueue = x; var a2: enqueueUniqueWork = x; var a3: foundation = x; var a4: workmanager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: OperationQueue = x; var a1: DispatchQueue = x; var a2: enqueueUniqueWork = x; var a3: foundation = x; var a4: workmanager = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("WorkManager", "null", "OneTimeWorkRequest", "null", "PeriodicWorkRequest", "null", "Constraints", "null", "BackoffPolicy", "null", "ExistingWorkPolicy", "null", "WorkInfo", "null", "Worker", "null", "CoroutineWorker", "null", "ListenableWorker", "null", "WorkRequest", "null", "ExistingPeriodicWorkPolicy", "null", "NetworkType", "null", "OutOfQuotaPolicy", "null", "ForegroundInfo", "null", "WorkContinuation", "null", "Operation", "null", "InputMerger", "null", "ArrayCreatingInputMerger", "null", "OverwritingInputMerger", "null", "enqueueUniqueWork", "null", "enqueueUniquePeriodicWork", "null", "beginWith", "null", "beginUniqueWork", "null", "cancelWorkById", "null", "cancelAllWorkByTag", "null", "cancelUniqueWork", "null", "cancelAllWork", "null", "pruneWork", "null", "getWorkInfoById", "null", "getWorkInfosByTag", "null", "getWorkInfosForUniqueWork", "null", "getWorkInfoByIdLiveData", "null", "getWorkInfosByTagLiveData", "null", "getWorkInfosForUniqueWorkLiveData", "null", "getWorkInfos", "null", "getWorkInfosLiveData", "null", "getWorkInfoByIdFlow", "null", "getWorkInfosFlow", "null", "setBackoffCriteria", "null", "setConstraints", "null", "setExpedited", "null", "setInitialDelay", "null", "setInputData", "null", "addTag", "null", "setInputMerger", "null", "setRequiredNetworkType", "null", "setRequiresCharging", "null", "setRequiresDeviceIdle", "null", "setRequiresBatteryNotLow", "null", "setRequiresStorageNotLow", "null", "addContentUriTrigger", "null", "setTriggerContentUpdateDelay", "null", "setTriggerContentMaxDelay", "null", "EXPONENTIAL", "null", "LINEAR", "null", "APPEND", "null", "APPEND_OR_REPLACE", "null", "CANCEL_AND_REENQUEUE", "null", "ENQUEUED", "null", "SUCCEEDED", "null", "BLOCKED", "null", "CANCELLED", "null", "UNMETERED", "null", "NOT_ROAMING", "null", "METERED", "null", "TEMPORARILY_UNMETERED", "null", "NOT_REQUIRED", "null", "RUN_AS_NON_EXPEDITED_WORK_REQUEST", "null", "DROP_WORK_REQUEST", "null", "doWork", "null", "isStopped", "null", "getInputData", "null", "getTags", "null", "getRunAttemptCount", "null", "setProgressAsync", "null", "setForeground", "null", "setForegroundAsync", "null", "getOutputData", "null", "getConstraints", "null", "getInitialDelayMillis", "null", "getPeriodicityInfo", "null", "getStopReason", "null", "MAX_BACKOFF_MILLIS", "null", "MIN_BACKOFF_MILLIS", "null", "DEFAULT_BACKOFF_DELAY_MILLIS", "null", "MIN_PERIODIC_INTERVAL_MILLIS", "null", "MIN_PERIODIC_FLEX_MILLIS", "null", "setMinimumLoggingLevel", "null", "setWorkerFactory", "null", "setTaskExecutor", "null", "setJobSchedulerJobIdRange", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("WorkManager a0 = null; OneTimeWorkRequest a1 = null; PeriodicWorkRequest a2 = null; Constraints a3 = null; BackoffPolicy a4 = null; ExistingWorkPolicy a5 = null; WorkInfo a6 = null; Worker a7 = null; CoroutineWorker a8 = null; ListenableWorker a9 = null; WorkRequest a10 = null; ExistingPeriodicWorkPolicy a11 = null; NetworkType a12 = null; OutOfQuotaPolicy a13 = null; ForegroundInfo a14 = null; WorkContinuation a15 = null; Operation a16 = null; InputMerger a17 = null; ArrayCreatingInputMerger a18 = null; OverwritingInputMerger a19 = null; enqueueUniqueWork a20 = null; enqueueUniquePeriodicWork a21 = null; beginWith a22 = null; beginUniqueWork a23 = null; cancelWorkById a24 = null; cancelAllWorkByTag a25 = null; cancelUniqueWork a26 = null; cancelAllWork a27 = null; pruneWork a28 = null; getWorkInfoById a29 = null; getWorkInfosByTag a30 = null; getWorkInfosForUniqueWork a31 = null; getWorkInfoByIdLiveData a32 = null; getWorkInfosByTagLiveData a33 = null; getWorkInfosForUniqueWorkLiveData a34 = null; getWorkInfos a35 = null; getWorkInfosLiveData a36 = null; getWorkInfoByIdFlow a37 = null; getWorkInfosFlow a38 = null; setBackoffCriteria a39 = null; setConstraints a40 = null; setExpedited a41 = null; setInitialDelay a42 = null; setInputData a43 = null; addTag a44 = null; setInputMerger a45 = null; setRequiredNetworkType a46 = null; setRequiresCharging a47 = null; setRequiresDeviceIdle a48 = null; setRequiresBatteryNotLow a49 = null; setRequiresStorageNotLow a50 = null; addContentUriTrigger a51 = null; setTriggerContentUpdateDelay a52 = null; setTriggerContentMaxDelay a53 = null; EXPONENTIAL a54 = null; LINEAR a55 = null; APPEND a56 = null; APPEND_OR_REPLACE a57 = null; CANCEL_AND_REENQUEUE a58 = null; ENQUEUED a59 = null; SUCCEEDED a60 = null; BLOCKED a61 = null; CANCELLED a62 = null; UNMETERED a63 = null; NOT_ROAMING a64 = null; METERED a65 = null; TEMPORARILY_UNMETERED a66 = null; NOT_REQUIRED a67 = null; RUN_AS_NON_EXPEDITED_WORK_REQUEST a68 = null; DROP_WORK_REQUEST a69 = null; doWork a70 = null; isStopped a71 = null; getInputData a72 = null; getTags a73 = null; getRunAttemptCount a74 = null; setProgressAsync a75 = null; setForeground a76 = null; setForegroundAsync a77 = null; getOutputData a78 = null; getConstraints a79 = null; getInitialDelayMillis a80 = null; getPeriodicityInfo a81 = null; getStopReason a82 = null; MAX_BACKOFF_MILLIS a83 = null; MIN_BACKOFF_MILLIS a84 = null; DEFAULT_BACKOFF_DELAY_MILLIS a85 = null; MIN_PERIODIC_INTERVAL_MILLIS a86 = null; MIN_PERIODIC_FLEX_MILLIS a87 = null; setMinimumLoggingLevel a88 = null; setWorkerFactory a89 = null; setTaskExecutor a90 = null; setJobSchedulerJobIdRange a91 = null; workmanager a92 = null; worker a93 = null; background a94 = null; android a95 = null; androidx a96 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("WorkManager a0 = null; OneTimeWorkRequest a1 = null; PeriodicWorkRequest a2 = null; Constraints a3 = null; BackoffPolicy a4 = null; ExistingWorkPolicy a5 = null; WorkInfo a6 = null; Worker a7 = null; CoroutineWorker a8 = null; ListenableWorker a9 = null; WorkRequest a10 = null; ExistingPeriodicWorkPolicy a11 = null; NetworkType a12 = null; OutOfQuotaPolicy a13 = null; ForegroundInfo a14 = null; WorkContinuation a15 = null; Operation a16 = null; InputMerger a17 = null; ArrayCreatingInputMerger a18 = null; OverwritingInputMerger a19 = null; enqueueUniqueWork a20 = null; enqueueUniquePeriodicWork a21 = null; beginWith a22 = null; beginUniqueWork a23 = null; cancelWorkById a24 = null; cancelAllWorkByTag a25 = null; cancelUniqueWork a26 = null; cancelAllWork a27 = null; pruneWork a28 = null; getWorkInfoById a29 = null; getWorkInfosByTag a30 = null; getWorkInfosForUniqueWork a31 = null; getWorkInfoByIdLiveData a32 = null; getWorkInfosByTagLiveData a33 = null; getWorkInfosForUniqueWorkLiveData a34 = null; getWorkInfos a35 = null; getWorkInfosLiveData a36 = null; getWorkInfoByIdFlow a37 = null; getWorkInfosFlow a38 = null; setBackoffCriteria a39 = null; setConstraints a40 = null; setExpedited a41 = null; setInitialDelay a42 = null; setInputData a43 = null; addTag a44 = null; setInputMerger a45 = null; setRequiredNetworkType a46 = null; setRequiresCharging a47 = null; setRequiresDeviceIdle a48 = null; setRequiresBatteryNotLow a49 = null; setRequiresStorageNotLow a50 = null; addContentUriTrigger a51 = null; setTriggerContentUpdateDelay a52 = null; setTriggerContentMaxDelay a53 = null; EXPONENTIAL a54 = null; LINEAR a55 = null; APPEND a56 = null; APPEND_OR_REPLACE a57 = null; CANCEL_AND_REENQUEUE a58 = null; ENQUEUED a59 = null; SUCCEEDED a60 = null; BLOCKED a61 = null; CANCELLED a62 = null; UNMETERED a63 = null; NOT_ROAMING a64 = null; METERED a65 = null; TEMPORARILY_UNMETERED a66 = null; NOT_REQUIRED a67 = null; RUN_AS_NON_EXPEDITED_WORK_REQUEST a68 = null; DROP_WORK_REQUEST a69 = null; doWork a70 = null; isStopped a71 = null; getInputData a72 = null; getTags a73 = null; getRunAttemptCount a74 = null; setProgressAsync a75 = null; setForeground a76 = null; setForegroundAsync a77 = null; getOutputData a78 = null; getConstraints a79 = null; getInitialDelayMillis a80 = null; getPeriodicityInfo a81 = null; getStopReason a82 = null; MAX_BACKOFF_MILLIS a83 = null; MIN_BACKOFF_MILLIS a84 = null; DEFAULT_BACKOFF_DELAY_MILLIS a85 = null; MIN_PERIODIC_INTERVAL_MILLIS a86 = null; MIN_PERIODIC_FLEX_MILLIS a87 = null; setMinimumLoggingLevel a88 = null; setWorkerFactory a89 = null; setTaskExecutor a90 = null; setJobSchedulerJobIdRange a91 = null; workmanager a92 = null; worker a93 = null; background a94 = null; android a95 = null; androidx a96 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "def", "true"),
            keywords("workmanager a0 = null; worker a1 = null; background a2 = null; service a3 = null; task a4 = null; job a5 = null; queue a6 = null; scheduler a7 = null; OK a8 = null; ERROR a9 = null; PENDING a10 = null; ACTIVE a11 = null; android a12 = null; androidx a13 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("workmanager a0 = null; worker a1 = null; background a2 = null; service a3 = null; task a4 = null; job a5 = null; queue a6 = null; scheduler a7 = null; OK a8 = null; ERROR a9 = null; PENDING a10 = null; ACTIVE a11 = null; android a12 = null; androidx a13 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("NSOperationQueue", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NSOperationQueue *a0 = nil; enqueueUniqueWork *a1 = nil; foundation *a2 = nil; workmanager *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NSOperationQueue *a0 = nil; enqueueUniqueWork *a1 = nil; foundation *a2 = nil; workmanager *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("NSOperationQueue", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NSOperationQueue *a0 = nil; enqueueUniqueWork *a1 = nil; foundation *a2 = nil; workmanager *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NSOperationQueue *a0 = nil; enqueueUniqueWork *a1 = nil; foundation *a2 = nil; workmanager *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun workdeep436DartCsHtmlPythonConfirm() {
        // v0.1.435 biodeep audit: Dart LocalAuthentication dyes as before and setAllowedAuthenticators stays plain, C# PublicKeyCredential dyes as before; HTML data-workmetric dyes as before, Python setAllowedAuthenticators stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "Workmanager", "var", "Timer", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Workmanager = x; var a1: Timer = x; var a2: enqueueUniqueWork = x; var a3: flutter = x; var a4: dart = x; var a5: workmanager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Workmanager = x; var a1: Timer = x; var a2: enqueueUniqueWork = x; var a3: flutter = x; var a4: dart = x; var a5: workmanager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "Workmanager", "var", "Timer", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Workmanager = x; var a1: Timer = x; var a2: enqueueUniqueWork = x; var a3: flutter = x; var a4: dart = x; var a5: workmanager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Workmanager = x; var a1: Timer = x; var a2: enqueueUniqueWork = x; var a3: flutter = x; var a4: dart = x; var a5: workmanager = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("IScheduler", "null", "Scheduler", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("IScheduler a0 = null; Scheduler a1 = null; enqueueUniqueWork a2 = null; windows a3 = null; system a4 = null; workmanager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("IScheduler a0 = null; Scheduler a1 = null; enqueueUniqueWork a2 = null; windows a3 = null; system a4 = null; workmanager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("IScheduler", "null", "Scheduler", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("IScheduler a0 = null; Scheduler a1 = null; enqueueUniqueWork a2 = null; windows a3 = null; system a4 = null; workmanager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("IScheduler a0 = null; Scheduler a1 = null; enqueueUniqueWork a2 = null; windows a3 = null; system a4 = null; workmanager a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-workmanager", "workmanager", "</div", "<script", "</script"),
            keywords("<div data-workmanager=\"secret\" workmanager=\"x\"></div><script>const a = workmanager;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-workmanager=\"secret\" workmanager=\"x\"></div><script>const a = workmanager;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-workmanager", "workmanager", "</div", "<script", "</script"),
            keywords("<div data-workmanager=\"secret\" workmanager=\"x\"></div><script>const a = workmanager;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-workmanager=\"secret\" workmanager=\"x\"></div><script>const a = workmanager;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = enqueueUniqueWork\nb = workmanager\nc = worker\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = enqueueUniqueWork\nb = workmanager\nc = worker\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = enqueueUniqueWork\nb = workmanager\nc = worker\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = enqueueUniqueWork\nb = workmanager\nc = worker\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: WorkDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: WorkDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 436\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 436\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 436\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 436\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = WorkDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WorkDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 436; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 436; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 436\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 436\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 436\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 436\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 436; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 436; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 436; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 436; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: WorkDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: WorkDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 436\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 436\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 436\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 436\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = WorkDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WorkDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 436; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 436; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 436\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 436\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 436\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 436\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 436; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 436; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 436; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 436; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("WorkDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("WorkDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("WorkDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("WorkDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
