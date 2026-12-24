package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageJobDeepTest: jobdeep audit tests
 * in v0.1.452 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageJobDeepTest {

    @Test
    fun jobdeep452KotlinJavaScala() {
        // v0.1.452 jobdeep audit: Kotlin getAllPendingJobs and NETWORK_TYPE_UNMETERED, Java getAllPendingJobs, Scala getAllPendingJobs, JobScheduler dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "JobScheduler", "val", "JobInfo", "val", "JobService", "val", "JobParameters", "val", "JobWorkItem", "val", "TriggerContentUri", "val", "PersistableBundle", "val", "setRequiredNetworkType", "val", "setRequiresCharging", "val", "setRequiresDeviceIdle", "val", "setRequiresBatteryNotLow", "val", "setRequiresStorageNotLow", "val", "setBackoffCriteria", "val", "setTriggerContentUpdateDelay", "val", "setTriggerContentMaxDelay", "val", "setExpedited", "val", "getService", "val", "getNetworkType", "val", "RESULT_SUCCESS", "val", "getStopReason", "val", "cancelAll", "val", "getAllPendingJobs", "val", "getPendingJob", "val", "canRunUserInitiatedJobs", "val", "getPendingJobReasons", "val", "setMinimumLatency", "val", "setOverrideDeadline", "val", "setRequiredNetwork", "val", "setPeriodic", "val", "setPersisted", "val", "setTransientExtras", "val", "setTriggerContentUris", "val", "setImportantWhileForeground", "val", "setPrefetch", "val", "setUserInitiated", "val", "setEstimatedNetworkBytes", "val", "setMinimumNetworkChunkBytes", "val", "getTransientExtras", "val", "getClipGrantFlags", "val", "getIntervalMillis", "val", "getFlexMillis", "val", "getMinLatencyMillis", "val", "getMaxExecutionDelayMillis", "val", "getRequiredNetwork", "val", "isRequireCharging", "val", "isRequireDeviceIdle", "val", "isRequireBatteryNotLow", "val", "isRequireStorageNotLow", "val", "getBackoffPolicy", "val", "getInitialBackoffMillis", "val", "getTriggerContentUris", "val", "getTriggerContentUpdateDelay", "val", "getTriggerContentMaxDelay", "val", "isImportantWhileForeground", "val", "isUserInitiated", "val", "getEstimatedNetworkDownloadBytes", "val", "getEstimatedNetworkUploadBytes", "val", "getMinimumNetworkChunkBytes", "val", "NETWORK_TYPE_NONE", "val", "NETWORK_TYPE_ANY", "val", "NETWORK_TYPE_UNMETERED", "val", "NETWORK_TYPE_NOT_ROAMING", "val", "NETWORK_TYPE_CELLULAR", "val", "BACKOFF_POLICY_LINEAR", "val", "BACKOFF_POLICY_EXPONENTIAL", "val", "RESULT_FAILURE", "val", "onStartJob", "val", "onStopJob", "val", "jobFinished", "val", "dequeueWork", "val", "completeWork", "val", "JOB_END_NOTIFICATION_POLICY_REMOVE", "val", "JOB_END_NOTIFICATION_POLICY_DETAIN", "val", "getJobId", "val", "getTriggeredContentAuthorities", "val", "getTriggeredContentUris", "val", "isOverrideDeadlineExpired", "val", "STOP_REASON_CANCELLED_BY_APP", "val", "STOP_REASON_CONSTRAINT_CONNECTIVITY", "val", "STOP_REASON_BACKGROUND_RESTRICTION", "val", "STOP_REASON_APP_STANDBY", "val", "getDeliveryCount", "val", "FLAG_NOTIFY_FOR_DESCENDANTS", "val", "BIND_JOB_SERVICE", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: JobScheduler = x; val a1: JobInfo = x; val a2: JobService = x; val a3: JobParameters = x; val a4: JobWorkItem = x; val a5: TriggerContentUri = x; val a6: PersistableBundle = x; val a7: setRequiredNetworkType = x; val a8: setRequiresCharging = x; val a9: setRequiresDeviceIdle = x; val a10: setRequiresBatteryNotLow = x; val a11: setRequiresStorageNotLow = x; val a12: setBackoffCriteria = x; val a13: setTriggerContentUpdateDelay = x; val a14: setTriggerContentMaxDelay = x; val a15: setExpedited = x; val a16: getService = x; val a17: getNetworkType = x; val a18: RESULT_SUCCESS = x; val a19: getStopReason = x; val a20: cancelAll = x; val a21: getAllPendingJobs = x; val a22: getPendingJob = x; val a23: canRunUserInitiatedJobs = x; val a24: getPendingJobReasons = x; val a25: setMinimumLatency = x; val a26: setOverrideDeadline = x; val a27: setRequiredNetwork = x; val a28: setPeriodic = x; val a29: setPersisted = x; val a30: setTransientExtras = x; val a31: setTriggerContentUris = x; val a32: setImportantWhileForeground = x; val a33: setPrefetch = x; val a34: setUserInitiated = x; val a35: setEstimatedNetworkBytes = x; val a36: setMinimumNetworkChunkBytes = x; val a37: getTransientExtras = x; val a38: getClipGrantFlags = x; val a39: getIntervalMillis = x; val a40: getFlexMillis = x; val a41: getMinLatencyMillis = x; val a42: getMaxExecutionDelayMillis = x; val a43: getRequiredNetwork = x; val a44: isRequireCharging = x; val a45: isRequireDeviceIdle = x; val a46: isRequireBatteryNotLow = x; val a47: isRequireStorageNotLow = x; val a48: getBackoffPolicy = x; val a49: getInitialBackoffMillis = x; val a50: getTriggerContentUris = x; val a51: getTriggerContentUpdateDelay = x; val a52: getTriggerContentMaxDelay = x; val a53: isImportantWhileForeground = x; val a54: isUserInitiated = x; val a55: getEstimatedNetworkDownloadBytes = x; val a56: getEstimatedNetworkUploadBytes = x; val a57: getMinimumNetworkChunkBytes = x; val a58: NETWORK_TYPE_NONE = x; val a59: NETWORK_TYPE_ANY = x; val a60: NETWORK_TYPE_UNMETERED = x; val a61: NETWORK_TYPE_NOT_ROAMING = x; val a62: NETWORK_TYPE_CELLULAR = x; val a63: BACKOFF_POLICY_LINEAR = x; val a64: BACKOFF_POLICY_EXPONENTIAL = x; val a65: RESULT_FAILURE = x; val a66: onStartJob = x; val a67: onStopJob = x; val a68: jobFinished = x; val a69: dequeueWork = x; val a70: completeWork = x; val a71: JOB_END_NOTIFICATION_POLICY_REMOVE = x; val a72: JOB_END_NOTIFICATION_POLICY_DETAIN = x; val a73: getJobId = x; val a74: getTriggeredContentAuthorities = x; val a75: getTriggeredContentUris = x; val a76: isOverrideDeadlineExpired = x; val a77: STOP_REASON_CANCELLED_BY_APP = x; val a78: STOP_REASON_CONSTRAINT_CONNECTIVITY = x; val a79: STOP_REASON_BACKGROUND_RESTRICTION = x; val a80: STOP_REASON_APP_STANDBY = x; val a81: getDeliveryCount = x; val a82: FLAG_NOTIFY_FOR_DESCENDANTS = x; val a83: BIND_JOB_SERVICE = x; val a84: schedule = x; val a85: enqueue = x; val a86: cancel = x; val a87: job = x; val a88: android = x; val a89: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: JobScheduler = x; val a1: JobInfo = x; val a2: JobService = x; val a3: JobParameters = x; val a4: JobWorkItem = x; val a5: TriggerContentUri = x; val a6: PersistableBundle = x; val a7: setRequiredNetworkType = x; val a8: setRequiresCharging = x; val a9: setRequiresDeviceIdle = x; val a10: setRequiresBatteryNotLow = x; val a11: setRequiresStorageNotLow = x; val a12: setBackoffCriteria = x; val a13: setTriggerContentUpdateDelay = x; val a14: setTriggerContentMaxDelay = x; val a15: setExpedited = x; val a16: getService = x; val a17: getNetworkType = x; val a18: RESULT_SUCCESS = x; val a19: getStopReason = x; val a20: cancelAll = x; val a21: getAllPendingJobs = x; val a22: getPendingJob = x; val a23: canRunUserInitiatedJobs = x; val a24: getPendingJobReasons = x; val a25: setMinimumLatency = x; val a26: setOverrideDeadline = x; val a27: setRequiredNetwork = x; val a28: setPeriodic = x; val a29: setPersisted = x; val a30: setTransientExtras = x; val a31: setTriggerContentUris = x; val a32: setImportantWhileForeground = x; val a33: setPrefetch = x; val a34: setUserInitiated = x; val a35: setEstimatedNetworkBytes = x; val a36: setMinimumNetworkChunkBytes = x; val a37: getTransientExtras = x; val a38: getClipGrantFlags = x; val a39: getIntervalMillis = x; val a40: getFlexMillis = x; val a41: getMinLatencyMillis = x; val a42: getMaxExecutionDelayMillis = x; val a43: getRequiredNetwork = x; val a44: isRequireCharging = x; val a45: isRequireDeviceIdle = x; val a46: isRequireBatteryNotLow = x; val a47: isRequireStorageNotLow = x; val a48: getBackoffPolicy = x; val a49: getInitialBackoffMillis = x; val a50: getTriggerContentUris = x; val a51: getTriggerContentUpdateDelay = x; val a52: getTriggerContentMaxDelay = x; val a53: isImportantWhileForeground = x; val a54: isUserInitiated = x; val a55: getEstimatedNetworkDownloadBytes = x; val a56: getEstimatedNetworkUploadBytes = x; val a57: getMinimumNetworkChunkBytes = x; val a58: NETWORK_TYPE_NONE = x; val a59: NETWORK_TYPE_ANY = x; val a60: NETWORK_TYPE_UNMETERED = x; val a61: NETWORK_TYPE_NOT_ROAMING = x; val a62: NETWORK_TYPE_CELLULAR = x; val a63: BACKOFF_POLICY_LINEAR = x; val a64: BACKOFF_POLICY_EXPONENTIAL = x; val a65: RESULT_FAILURE = x; val a66: onStartJob = x; val a67: onStopJob = x; val a68: jobFinished = x; val a69: dequeueWork = x; val a70: completeWork = x; val a71: JOB_END_NOTIFICATION_POLICY_REMOVE = x; val a72: JOB_END_NOTIFICATION_POLICY_DETAIN = x; val a73: getJobId = x; val a74: getTriggeredContentAuthorities = x; val a75: getTriggeredContentUris = x; val a76: isOverrideDeadlineExpired = x; val a77: STOP_REASON_CANCELLED_BY_APP = x; val a78: STOP_REASON_CONSTRAINT_CONNECTIVITY = x; val a79: STOP_REASON_BACKGROUND_RESTRICTION = x; val a80: STOP_REASON_APP_STANDBY = x; val a81: getDeliveryCount = x; val a82: FLAG_NOTIFY_FOR_DESCENDANTS = x; val a83: BIND_JOB_SERVICE = x; val a84: schedule = x; val a85: enqueue = x; val a86: cancel = x; val a87: job = x; val a88: android = x; val a89: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: schedule = x; val a1: enqueue = x; val a2: cancel = x; val a3: job = x; val a4: jobs = x; val a5: worker = x; val a6: background = x; val a7: task = x; val a8: tasks = x; val a9: android = x; val a10: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: schedule = x; val a1: enqueue = x; val a2: cancel = x; val a3: job = x; val a4: jobs = x; val a5: worker = x; val a6: background = x; val a7: task = x; val a8: tasks = x; val a9: android = x; val a10: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("JobScheduler", "null", "JobInfo", "null", "JobService", "null", "JobParameters", "null", "JobWorkItem", "null", "TriggerContentUri", "null", "PersistableBundle", "null", "setRequiredNetworkType", "null", "setRequiresCharging", "null", "setRequiresDeviceIdle", "null", "setRequiresBatteryNotLow", "null", "setRequiresStorageNotLow", "null", "setBackoffCriteria", "null", "setTriggerContentUpdateDelay", "null", "setTriggerContentMaxDelay", "null", "setExpedited", "null", "getService", "null", "getNetworkType", "null", "RESULT_SUCCESS", "null", "getStopReason", "null", "cancelAll", "null", "getAllPendingJobs", "null", "getPendingJob", "null", "canRunUserInitiatedJobs", "null", "getPendingJobReasons", "null", "setMinimumLatency", "null", "setOverrideDeadline", "null", "setRequiredNetwork", "null", "setPeriodic", "null", "setPersisted", "null", "setTransientExtras", "null", "setTriggerContentUris", "null", "setImportantWhileForeground", "null", "setPrefetch", "null", "setUserInitiated", "null", "setEstimatedNetworkBytes", "null", "setMinimumNetworkChunkBytes", "null", "getTransientExtras", "null", "getClipGrantFlags", "null", "getIntervalMillis", "null", "getFlexMillis", "null", "getMinLatencyMillis", "null", "getMaxExecutionDelayMillis", "null", "getRequiredNetwork", "null", "isRequireCharging", "null", "isRequireDeviceIdle", "null", "isRequireBatteryNotLow", "null", "isRequireStorageNotLow", "null", "getBackoffPolicy", "null", "getInitialBackoffMillis", "null", "getTriggerContentUris", "null", "getTriggerContentUpdateDelay", "null", "getTriggerContentMaxDelay", "null", "isImportantWhileForeground", "null", "isUserInitiated", "null", "getEstimatedNetworkDownloadBytes", "null", "getEstimatedNetworkUploadBytes", "null", "getMinimumNetworkChunkBytes", "null", "NETWORK_TYPE_NONE", "null", "NETWORK_TYPE_ANY", "null", "NETWORK_TYPE_UNMETERED", "null", "NETWORK_TYPE_NOT_ROAMING", "null", "NETWORK_TYPE_CELLULAR", "null", "BACKOFF_POLICY_LINEAR", "null", "BACKOFF_POLICY_EXPONENTIAL", "null", "RESULT_FAILURE", "null", "onStartJob", "null", "onStopJob", "null", "jobFinished", "null", "dequeueWork", "null", "completeWork", "null", "JOB_END_NOTIFICATION_POLICY_REMOVE", "null", "JOB_END_NOTIFICATION_POLICY_DETAIN", "null", "getJobId", "null", "getTriggeredContentAuthorities", "null", "getTriggeredContentUris", "null", "isOverrideDeadlineExpired", "null", "STOP_REASON_CANCELLED_BY_APP", "null", "STOP_REASON_CONSTRAINT_CONNECTIVITY", "null", "STOP_REASON_BACKGROUND_RESTRICTION", "null", "STOP_REASON_APP_STANDBY", "null", "getDeliveryCount", "null", "FLAG_NOTIFY_FOR_DESCENDANTS", "null", "BIND_JOB_SERVICE", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("JobScheduler a0 = null; JobInfo a1 = null; JobService a2 = null; JobParameters a3 = null; JobWorkItem a4 = null; TriggerContentUri a5 = null; PersistableBundle a6 = null; setRequiredNetworkType a7 = null; setRequiresCharging a8 = null; setRequiresDeviceIdle a9 = null; setRequiresBatteryNotLow a10 = null; setRequiresStorageNotLow a11 = null; setBackoffCriteria a12 = null; setTriggerContentUpdateDelay a13 = null; setTriggerContentMaxDelay a14 = null; setExpedited a15 = null; getService a16 = null; getNetworkType a17 = null; RESULT_SUCCESS a18 = null; getStopReason a19 = null; cancelAll a20 = null; getAllPendingJobs a21 = null; getPendingJob a22 = null; canRunUserInitiatedJobs a23 = null; getPendingJobReasons a24 = null; setMinimumLatency a25 = null; setOverrideDeadline a26 = null; setRequiredNetwork a27 = null; setPeriodic a28 = null; setPersisted a29 = null; setTransientExtras a30 = null; setTriggerContentUris a31 = null; setImportantWhileForeground a32 = null; setPrefetch a33 = null; setUserInitiated a34 = null; setEstimatedNetworkBytes a35 = null; setMinimumNetworkChunkBytes a36 = null; getTransientExtras a37 = null; getClipGrantFlags a38 = null; getIntervalMillis a39 = null; getFlexMillis a40 = null; getMinLatencyMillis a41 = null; getMaxExecutionDelayMillis a42 = null; getRequiredNetwork a43 = null; isRequireCharging a44 = null; isRequireDeviceIdle a45 = null; isRequireBatteryNotLow a46 = null; isRequireStorageNotLow a47 = null; getBackoffPolicy a48 = null; getInitialBackoffMillis a49 = null; getTriggerContentUris a50 = null; getTriggerContentUpdateDelay a51 = null; getTriggerContentMaxDelay a52 = null; isImportantWhileForeground a53 = null; isUserInitiated a54 = null; getEstimatedNetworkDownloadBytes a55 = null; getEstimatedNetworkUploadBytes a56 = null; getMinimumNetworkChunkBytes a57 = null; NETWORK_TYPE_NONE a58 = null; NETWORK_TYPE_ANY a59 = null; NETWORK_TYPE_UNMETERED a60 = null; NETWORK_TYPE_NOT_ROAMING a61 = null; NETWORK_TYPE_CELLULAR a62 = null; BACKOFF_POLICY_LINEAR a63 = null; BACKOFF_POLICY_EXPONENTIAL a64 = null; RESULT_FAILURE a65 = null; onStartJob a66 = null; onStopJob a67 = null; jobFinished a68 = null; dequeueWork a69 = null; completeWork a70 = null; JOB_END_NOTIFICATION_POLICY_REMOVE a71 = null; JOB_END_NOTIFICATION_POLICY_DETAIN a72 = null; getJobId a73 = null; getTriggeredContentAuthorities a74 = null; getTriggeredContentUris a75 = null; isOverrideDeadlineExpired a76 = null; STOP_REASON_CANCELLED_BY_APP a77 = null; STOP_REASON_CONSTRAINT_CONNECTIVITY a78 = null; STOP_REASON_BACKGROUND_RESTRICTION a79 = null; STOP_REASON_APP_STANDBY a80 = null; getDeliveryCount a81 = null; FLAG_NOTIFY_FOR_DESCENDANTS a82 = null; BIND_JOB_SERVICE a83 = null; schedule a84 = null; enqueue a85 = null; cancel a86 = null; job a87 = null; android a88 = null; androidx a89 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("JobScheduler a0 = null; JobInfo a1 = null; JobService a2 = null; JobParameters a3 = null; JobWorkItem a4 = null; TriggerContentUri a5 = null; PersistableBundle a6 = null; setRequiredNetworkType a7 = null; setRequiresCharging a8 = null; setRequiresDeviceIdle a9 = null; setRequiresBatteryNotLow a10 = null; setRequiresStorageNotLow a11 = null; setBackoffCriteria a12 = null; setTriggerContentUpdateDelay a13 = null; setTriggerContentMaxDelay a14 = null; setExpedited a15 = null; getService a16 = null; getNetworkType a17 = null; RESULT_SUCCESS a18 = null; getStopReason a19 = null; cancelAll a20 = null; getAllPendingJobs a21 = null; getPendingJob a22 = null; canRunUserInitiatedJobs a23 = null; getPendingJobReasons a24 = null; setMinimumLatency a25 = null; setOverrideDeadline a26 = null; setRequiredNetwork a27 = null; setPeriodic a28 = null; setPersisted a29 = null; setTransientExtras a30 = null; setTriggerContentUris a31 = null; setImportantWhileForeground a32 = null; setPrefetch a33 = null; setUserInitiated a34 = null; setEstimatedNetworkBytes a35 = null; setMinimumNetworkChunkBytes a36 = null; getTransientExtras a37 = null; getClipGrantFlags a38 = null; getIntervalMillis a39 = null; getFlexMillis a40 = null; getMinLatencyMillis a41 = null; getMaxExecutionDelayMillis a42 = null; getRequiredNetwork a43 = null; isRequireCharging a44 = null; isRequireDeviceIdle a45 = null; isRequireBatteryNotLow a46 = null; isRequireStorageNotLow a47 = null; getBackoffPolicy a48 = null; getInitialBackoffMillis a49 = null; getTriggerContentUris a50 = null; getTriggerContentUpdateDelay a51 = null; getTriggerContentMaxDelay a52 = null; isImportantWhileForeground a53 = null; isUserInitiated a54 = null; getEstimatedNetworkDownloadBytes a55 = null; getEstimatedNetworkUploadBytes a56 = null; getMinimumNetworkChunkBytes a57 = null; NETWORK_TYPE_NONE a58 = null; NETWORK_TYPE_ANY a59 = null; NETWORK_TYPE_UNMETERED a60 = null; NETWORK_TYPE_NOT_ROAMING a61 = null; NETWORK_TYPE_CELLULAR a62 = null; BACKOFF_POLICY_LINEAR a63 = null; BACKOFF_POLICY_EXPONENTIAL a64 = null; RESULT_FAILURE a65 = null; onStartJob a66 = null; onStopJob a67 = null; jobFinished a68 = null; dequeueWork a69 = null; completeWork a70 = null; JOB_END_NOTIFICATION_POLICY_REMOVE a71 = null; JOB_END_NOTIFICATION_POLICY_DETAIN a72 = null; getJobId a73 = null; getTriggeredContentAuthorities a74 = null; getTriggeredContentUris a75 = null; isOverrideDeadlineExpired a76 = null; STOP_REASON_CANCELLED_BY_APP a77 = null; STOP_REASON_CONSTRAINT_CONNECTIVITY a78 = null; STOP_REASON_BACKGROUND_RESTRICTION a79 = null; STOP_REASON_APP_STANDBY a80 = null; getDeliveryCount a81 = null; FLAG_NOTIFY_FOR_DESCENDANTS a82 = null; BIND_JOB_SERVICE a83 = null; schedule a84 = null; enqueue a85 = null; cancel a86 = null; job a87 = null; android a88 = null; androidx a89 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("schedule a0 = null; enqueue a1 = null; cancel a2 = null; job a3 = null; jobs a4 = null; worker a5 = null; background a6 = null; task a7 = null; tasks a8 = null; android a9 = null; androidx a10 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("schedule a0 = null; enqueue a1 = null; cancel a2 = null; job a3 = null; jobs a4 = null; worker a5 = null; background a6 = null; task a7 = null; tasks a8 = null; android a9 = null; androidx a10 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "JobScheduler", "null", "val", "JobInfo", "null", "val", "JobService", "null", "val", "JobParameters", "null", "val", "JobWorkItem", "null", "val", "TriggerContentUri", "null", "val", "PersistableBundle", "null", "val", "setRequiredNetworkType", "null", "val", "setRequiresCharging", "null", "val", "setRequiresDeviceIdle", "null", "val", "setRequiresBatteryNotLow", "null", "val", "setRequiresStorageNotLow", "null", "val", "setBackoffCriteria", "null", "val", "setTriggerContentUpdateDelay", "null", "val", "setTriggerContentMaxDelay", "null", "val", "setExpedited", "null", "val", "getService", "null", "val", "getNetworkType", "null", "val", "RESULT_SUCCESS", "null", "val", "getStopReason", "null", "val", "cancelAll", "null", "val", "getAllPendingJobs", "null", "val", "getPendingJob", "null", "val", "canRunUserInitiatedJobs", "null", "val", "getPendingJobReasons", "null", "val", "setMinimumLatency", "null", "val", "setOverrideDeadline", "null", "val", "setRequiredNetwork", "null", "val", "setPeriodic", "null", "val", "setPersisted", "null", "val", "setTransientExtras", "null", "val", "setTriggerContentUris", "null", "val", "setImportantWhileForeground", "null", "val", "setPrefetch", "null", "val", "setUserInitiated", "null", "val", "setEstimatedNetworkBytes", "null", "val", "setMinimumNetworkChunkBytes", "null", "val", "getTransientExtras", "null", "val", "getClipGrantFlags", "null", "val", "getIntervalMillis", "null", "val", "getFlexMillis", "null", "val", "getMinLatencyMillis", "null", "val", "getMaxExecutionDelayMillis", "null", "val", "getRequiredNetwork", "null", "val", "isRequireCharging", "null", "val", "isRequireDeviceIdle", "null", "val", "isRequireBatteryNotLow", "null", "val", "isRequireStorageNotLow", "null", "val", "getBackoffPolicy", "null", "val", "getInitialBackoffMillis", "null", "val", "getTriggerContentUris", "null", "val", "getTriggerContentUpdateDelay", "null", "val", "getTriggerContentMaxDelay", "null", "val", "isImportantWhileForeground", "null", "val", "isUserInitiated", "null", "val", "getEstimatedNetworkDownloadBytes", "null", "val", "getEstimatedNetworkUploadBytes", "null", "val", "getMinimumNetworkChunkBytes", "null", "val", "NETWORK_TYPE_NONE", "null", "val", "NETWORK_TYPE_ANY", "null", "val", "NETWORK_TYPE_UNMETERED", "null", "val", "NETWORK_TYPE_NOT_ROAMING", "null", "val", "NETWORK_TYPE_CELLULAR", "null", "val", "BACKOFF_POLICY_LINEAR", "null", "val", "BACKOFF_POLICY_EXPONENTIAL", "null", "val", "RESULT_FAILURE", "null", "val", "onStartJob", "null", "val", "onStopJob", "null", "val", "jobFinished", "null", "val", "dequeueWork", "null", "val", "completeWork", "null", "val", "JOB_END_NOTIFICATION_POLICY_REMOVE", "null", "val", "JOB_END_NOTIFICATION_POLICY_DETAIN", "null", "val", "getJobId", "null", "val", "getTriggeredContentAuthorities", "null", "val", "getTriggeredContentUris", "null", "val", "isOverrideDeadlineExpired", "null", "val", "STOP_REASON_CANCELLED_BY_APP", "null", "val", "STOP_REASON_CONSTRAINT_CONNECTIVITY", "null", "val", "STOP_REASON_BACKGROUND_RESTRICTION", "null", "val", "STOP_REASON_APP_STANDBY", "null", "val", "getDeliveryCount", "null", "val", "FLAG_NOTIFY_FOR_DESCENDANTS", "null", "val", "BIND_JOB_SERVICE", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: JobScheduler = null; val a1: JobInfo = null; val a2: JobService = null; val a3: JobParameters = null; val a4: JobWorkItem = null; val a5: TriggerContentUri = null; val a6: PersistableBundle = null; val a7: setRequiredNetworkType = null; val a8: setRequiresCharging = null; val a9: setRequiresDeviceIdle = null; val a10: setRequiresBatteryNotLow = null; val a11: setRequiresStorageNotLow = null; val a12: setBackoffCriteria = null; val a13: setTriggerContentUpdateDelay = null; val a14: setTriggerContentMaxDelay = null; val a15: setExpedited = null; val a16: getService = null; val a17: getNetworkType = null; val a18: RESULT_SUCCESS = null; val a19: getStopReason = null; val a20: cancelAll = null; val a21: getAllPendingJobs = null; val a22: getPendingJob = null; val a23: canRunUserInitiatedJobs = null; val a24: getPendingJobReasons = null; val a25: setMinimumLatency = null; val a26: setOverrideDeadline = null; val a27: setRequiredNetwork = null; val a28: setPeriodic = null; val a29: setPersisted = null; val a30: setTransientExtras = null; val a31: setTriggerContentUris = null; val a32: setImportantWhileForeground = null; val a33: setPrefetch = null; val a34: setUserInitiated = null; val a35: setEstimatedNetworkBytes = null; val a36: setMinimumNetworkChunkBytes = null; val a37: getTransientExtras = null; val a38: getClipGrantFlags = null; val a39: getIntervalMillis = null; val a40: getFlexMillis = null; val a41: getMinLatencyMillis = null; val a42: getMaxExecutionDelayMillis = null; val a43: getRequiredNetwork = null; val a44: isRequireCharging = null; val a45: isRequireDeviceIdle = null; val a46: isRequireBatteryNotLow = null; val a47: isRequireStorageNotLow = null; val a48: getBackoffPolicy = null; val a49: getInitialBackoffMillis = null; val a50: getTriggerContentUris = null; val a51: getTriggerContentUpdateDelay = null; val a52: getTriggerContentMaxDelay = null; val a53: isImportantWhileForeground = null; val a54: isUserInitiated = null; val a55: getEstimatedNetworkDownloadBytes = null; val a56: getEstimatedNetworkUploadBytes = null; val a57: getMinimumNetworkChunkBytes = null; val a58: NETWORK_TYPE_NONE = null; val a59: NETWORK_TYPE_ANY = null; val a60: NETWORK_TYPE_UNMETERED = null; val a61: NETWORK_TYPE_NOT_ROAMING = null; val a62: NETWORK_TYPE_CELLULAR = null; val a63: BACKOFF_POLICY_LINEAR = null; val a64: BACKOFF_POLICY_EXPONENTIAL = null; val a65: RESULT_FAILURE = null; val a66: onStartJob = null; val a67: onStopJob = null; val a68: jobFinished = null; val a69: dequeueWork = null; val a70: completeWork = null; val a71: JOB_END_NOTIFICATION_POLICY_REMOVE = null; val a72: JOB_END_NOTIFICATION_POLICY_DETAIN = null; val a73: getJobId = null; val a74: getTriggeredContentAuthorities = null; val a75: getTriggeredContentUris = null; val a76: isOverrideDeadlineExpired = null; val a77: STOP_REASON_CANCELLED_BY_APP = null; val a78: STOP_REASON_CONSTRAINT_CONNECTIVITY = null; val a79: STOP_REASON_BACKGROUND_RESTRICTION = null; val a80: STOP_REASON_APP_STANDBY = null; val a81: getDeliveryCount = null; val a82: FLAG_NOTIFY_FOR_DESCENDANTS = null; val a83: BIND_JOB_SERVICE = null; val a84: schedule = null; val a85: enqueue = null; val a86: cancel = null; val a87: job = null; val a88: android = null; val a89: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: JobScheduler = null; val a1: JobInfo = null; val a2: JobService = null; val a3: JobParameters = null; val a4: JobWorkItem = null; val a5: TriggerContentUri = null; val a6: PersistableBundle = null; val a7: setRequiredNetworkType = null; val a8: setRequiresCharging = null; val a9: setRequiresDeviceIdle = null; val a10: setRequiresBatteryNotLow = null; val a11: setRequiresStorageNotLow = null; val a12: setBackoffCriteria = null; val a13: setTriggerContentUpdateDelay = null; val a14: setTriggerContentMaxDelay = null; val a15: setExpedited = null; val a16: getService = null; val a17: getNetworkType = null; val a18: RESULT_SUCCESS = null; val a19: getStopReason = null; val a20: cancelAll = null; val a21: getAllPendingJobs = null; val a22: getPendingJob = null; val a23: canRunUserInitiatedJobs = null; val a24: getPendingJobReasons = null; val a25: setMinimumLatency = null; val a26: setOverrideDeadline = null; val a27: setRequiredNetwork = null; val a28: setPeriodic = null; val a29: setPersisted = null; val a30: setTransientExtras = null; val a31: setTriggerContentUris = null; val a32: setImportantWhileForeground = null; val a33: setPrefetch = null; val a34: setUserInitiated = null; val a35: setEstimatedNetworkBytes = null; val a36: setMinimumNetworkChunkBytes = null; val a37: getTransientExtras = null; val a38: getClipGrantFlags = null; val a39: getIntervalMillis = null; val a40: getFlexMillis = null; val a41: getMinLatencyMillis = null; val a42: getMaxExecutionDelayMillis = null; val a43: getRequiredNetwork = null; val a44: isRequireCharging = null; val a45: isRequireDeviceIdle = null; val a46: isRequireBatteryNotLow = null; val a47: isRequireStorageNotLow = null; val a48: getBackoffPolicy = null; val a49: getInitialBackoffMillis = null; val a50: getTriggerContentUris = null; val a51: getTriggerContentUpdateDelay = null; val a52: getTriggerContentMaxDelay = null; val a53: isImportantWhileForeground = null; val a54: isUserInitiated = null; val a55: getEstimatedNetworkDownloadBytes = null; val a56: getEstimatedNetworkUploadBytes = null; val a57: getMinimumNetworkChunkBytes = null; val a58: NETWORK_TYPE_NONE = null; val a59: NETWORK_TYPE_ANY = null; val a60: NETWORK_TYPE_UNMETERED = null; val a61: NETWORK_TYPE_NOT_ROAMING = null; val a62: NETWORK_TYPE_CELLULAR = null; val a63: BACKOFF_POLICY_LINEAR = null; val a64: BACKOFF_POLICY_EXPONENTIAL = null; val a65: RESULT_FAILURE = null; val a66: onStartJob = null; val a67: onStopJob = null; val a68: jobFinished = null; val a69: dequeueWork = null; val a70: completeWork = null; val a71: JOB_END_NOTIFICATION_POLICY_REMOVE = null; val a72: JOB_END_NOTIFICATION_POLICY_DETAIN = null; val a73: getJobId = null; val a74: getTriggeredContentAuthorities = null; val a75: getTriggeredContentUris = null; val a76: isOverrideDeadlineExpired = null; val a77: STOP_REASON_CANCELLED_BY_APP = null; val a78: STOP_REASON_CONSTRAINT_CONNECTIVITY = null; val a79: STOP_REASON_BACKGROUND_RESTRICTION = null; val a80: STOP_REASON_APP_STANDBY = null; val a81: getDeliveryCount = null; val a82: FLAG_NOTIFY_FOR_DESCENDANTS = null; val a83: BIND_JOB_SERVICE = null; val a84: schedule = null; val a85: enqueue = null; val a86: cancel = null; val a87: job = null; val a88: android = null; val a89: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: schedule = null; val a1: enqueue = null; val a2: cancel = null; val a3: job = null; val a4: jobs = null; val a5: worker = null; val a6: background = null; val a7: task = null; val a8: tasks = null; val a9: android = null; val a10: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: schedule = null; val a1: enqueue = null; val a2: cancel = null; val a3: job = null; val a4: jobs = null; val a5: worker = null; val a6: background = null; val a7: task = null; val a8: tasks = null; val a9: android = null; val a10: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun jobdeep452JsSwiftGroovyObjc() {
        // v0.1.452 jobdeep audit: JS navigator and window dye as before, Swift BGTaskScheduler dyes as before, Groovy getAllPendingJobs dyes, ObjC BGTaskScheduler dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = job; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = job; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = job; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = job; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: job = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: job = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: job = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: job = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "BGTaskScheduler", "var", "BGAppRefreshTask", "var", "var", "let", "true"),
            keywords("var a0: BGTaskScheduler = x; var a1: BGAppRefreshTask = x; var a2: foundation = x; var a3: job = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: BGTaskScheduler = x; var a1: BGAppRefreshTask = x; var a2: foundation = x; var a3: job = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "BGTaskScheduler", "var", "BGAppRefreshTask", "var", "var", "let", "true"),
            keywords("var a0: BGTaskScheduler = x; var a1: BGAppRefreshTask = x; var a2: foundation = x; var a3: job = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: BGTaskScheduler = x; var a1: BGAppRefreshTask = x; var a2: foundation = x; var a3: job = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("JobScheduler", "null", "JobInfo", "null", "JobService", "null", "JobParameters", "null", "JobWorkItem", "null", "TriggerContentUri", "null", "PersistableBundle", "null", "setRequiredNetworkType", "null", "setRequiresCharging", "null", "setRequiresDeviceIdle", "null", "setRequiresBatteryNotLow", "null", "setRequiresStorageNotLow", "null", "setBackoffCriteria", "null", "setTriggerContentUpdateDelay", "null", "setTriggerContentMaxDelay", "null", "setExpedited", "null", "getService", "null", "getNetworkType", "null", "RESULT_SUCCESS", "null", "getStopReason", "null", "cancelAll", "null", "getAllPendingJobs", "null", "getPendingJob", "null", "canRunUserInitiatedJobs", "null", "getPendingJobReasons", "null", "setMinimumLatency", "null", "setOverrideDeadline", "null", "setRequiredNetwork", "null", "setPeriodic", "null", "setPersisted", "null", "setTransientExtras", "null", "setTriggerContentUris", "null", "setImportantWhileForeground", "null", "setPrefetch", "null", "setUserInitiated", "null", "setEstimatedNetworkBytes", "null", "setMinimumNetworkChunkBytes", "null", "getTransientExtras", "null", "getClipGrantFlags", "null", "getIntervalMillis", "null", "getFlexMillis", "null", "getMinLatencyMillis", "null", "getMaxExecutionDelayMillis", "null", "getRequiredNetwork", "null", "isRequireCharging", "null", "isRequireDeviceIdle", "null", "isRequireBatteryNotLow", "null", "isRequireStorageNotLow", "null", "getBackoffPolicy", "null", "getInitialBackoffMillis", "null", "getTriggerContentUris", "null", "getTriggerContentUpdateDelay", "null", "getTriggerContentMaxDelay", "null", "isImportantWhileForeground", "null", "isUserInitiated", "null", "getEstimatedNetworkDownloadBytes", "null", "getEstimatedNetworkUploadBytes", "null", "getMinimumNetworkChunkBytes", "null", "NETWORK_TYPE_NONE", "null", "NETWORK_TYPE_ANY", "null", "NETWORK_TYPE_UNMETERED", "null", "NETWORK_TYPE_NOT_ROAMING", "null", "NETWORK_TYPE_CELLULAR", "null", "BACKOFF_POLICY_LINEAR", "null", "BACKOFF_POLICY_EXPONENTIAL", "null", "RESULT_FAILURE", "null", "onStartJob", "null", "onStopJob", "null", "jobFinished", "null", "dequeueWork", "null", "completeWork", "null", "JOB_END_NOTIFICATION_POLICY_REMOVE", "null", "JOB_END_NOTIFICATION_POLICY_DETAIN", "null", "getJobId", "null", "getTriggeredContentAuthorities", "null", "getTriggeredContentUris", "null", "isOverrideDeadlineExpired", "null", "STOP_REASON_CANCELLED_BY_APP", "null", "STOP_REASON_CONSTRAINT_CONNECTIVITY", "null", "STOP_REASON_BACKGROUND_RESTRICTION", "null", "STOP_REASON_APP_STANDBY", "null", "getDeliveryCount", "null", "FLAG_NOTIFY_FOR_DESCENDANTS", "null", "BIND_JOB_SERVICE", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("JobScheduler a0 = null; JobInfo a1 = null; JobService a2 = null; JobParameters a3 = null; JobWorkItem a4 = null; TriggerContentUri a5 = null; PersistableBundle a6 = null; setRequiredNetworkType a7 = null; setRequiresCharging a8 = null; setRequiresDeviceIdle a9 = null; setRequiresBatteryNotLow a10 = null; setRequiresStorageNotLow a11 = null; setBackoffCriteria a12 = null; setTriggerContentUpdateDelay a13 = null; setTriggerContentMaxDelay a14 = null; setExpedited a15 = null; getService a16 = null; getNetworkType a17 = null; RESULT_SUCCESS a18 = null; getStopReason a19 = null; cancelAll a20 = null; getAllPendingJobs a21 = null; getPendingJob a22 = null; canRunUserInitiatedJobs a23 = null; getPendingJobReasons a24 = null; setMinimumLatency a25 = null; setOverrideDeadline a26 = null; setRequiredNetwork a27 = null; setPeriodic a28 = null; setPersisted a29 = null; setTransientExtras a30 = null; setTriggerContentUris a31 = null; setImportantWhileForeground a32 = null; setPrefetch a33 = null; setUserInitiated a34 = null; setEstimatedNetworkBytes a35 = null; setMinimumNetworkChunkBytes a36 = null; getTransientExtras a37 = null; getClipGrantFlags a38 = null; getIntervalMillis a39 = null; getFlexMillis a40 = null; getMinLatencyMillis a41 = null; getMaxExecutionDelayMillis a42 = null; getRequiredNetwork a43 = null; isRequireCharging a44 = null; isRequireDeviceIdle a45 = null; isRequireBatteryNotLow a46 = null; isRequireStorageNotLow a47 = null; getBackoffPolicy a48 = null; getInitialBackoffMillis a49 = null; getTriggerContentUris a50 = null; getTriggerContentUpdateDelay a51 = null; getTriggerContentMaxDelay a52 = null; isImportantWhileForeground a53 = null; isUserInitiated a54 = null; getEstimatedNetworkDownloadBytes a55 = null; getEstimatedNetworkUploadBytes a56 = null; getMinimumNetworkChunkBytes a57 = null; NETWORK_TYPE_NONE a58 = null; NETWORK_TYPE_ANY a59 = null; NETWORK_TYPE_UNMETERED a60 = null; NETWORK_TYPE_NOT_ROAMING a61 = null; NETWORK_TYPE_CELLULAR a62 = null; BACKOFF_POLICY_LINEAR a63 = null; BACKOFF_POLICY_EXPONENTIAL a64 = null; RESULT_FAILURE a65 = null; onStartJob a66 = null; onStopJob a67 = null; jobFinished a68 = null; dequeueWork a69 = null; completeWork a70 = null; JOB_END_NOTIFICATION_POLICY_REMOVE a71 = null; JOB_END_NOTIFICATION_POLICY_DETAIN a72 = null; getJobId a73 = null; getTriggeredContentAuthorities a74 = null; getTriggeredContentUris a75 = null; isOverrideDeadlineExpired a76 = null; STOP_REASON_CANCELLED_BY_APP a77 = null; STOP_REASON_CONSTRAINT_CONNECTIVITY a78 = null; STOP_REASON_BACKGROUND_RESTRICTION a79 = null; STOP_REASON_APP_STANDBY a80 = null; getDeliveryCount a81 = null; FLAG_NOTIFY_FOR_DESCENDANTS a82 = null; BIND_JOB_SERVICE a83 = null; schedule a84 = null; enqueue a85 = null; cancel a86 = null; job a87 = null; android a88 = null; androidx a89 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("JobScheduler a0 = null; JobInfo a1 = null; JobService a2 = null; JobParameters a3 = null; JobWorkItem a4 = null; TriggerContentUri a5 = null; PersistableBundle a6 = null; setRequiredNetworkType a7 = null; setRequiresCharging a8 = null; setRequiresDeviceIdle a9 = null; setRequiresBatteryNotLow a10 = null; setRequiresStorageNotLow a11 = null; setBackoffCriteria a12 = null; setTriggerContentUpdateDelay a13 = null; setTriggerContentMaxDelay a14 = null; setExpedited a15 = null; getService a16 = null; getNetworkType a17 = null; RESULT_SUCCESS a18 = null; getStopReason a19 = null; cancelAll a20 = null; getAllPendingJobs a21 = null; getPendingJob a22 = null; canRunUserInitiatedJobs a23 = null; getPendingJobReasons a24 = null; setMinimumLatency a25 = null; setOverrideDeadline a26 = null; setRequiredNetwork a27 = null; setPeriodic a28 = null; setPersisted a29 = null; setTransientExtras a30 = null; setTriggerContentUris a31 = null; setImportantWhileForeground a32 = null; setPrefetch a33 = null; setUserInitiated a34 = null; setEstimatedNetworkBytes a35 = null; setMinimumNetworkChunkBytes a36 = null; getTransientExtras a37 = null; getClipGrantFlags a38 = null; getIntervalMillis a39 = null; getFlexMillis a40 = null; getMinLatencyMillis a41 = null; getMaxExecutionDelayMillis a42 = null; getRequiredNetwork a43 = null; isRequireCharging a44 = null; isRequireDeviceIdle a45 = null; isRequireBatteryNotLow a46 = null; isRequireStorageNotLow a47 = null; getBackoffPolicy a48 = null; getInitialBackoffMillis a49 = null; getTriggerContentUris a50 = null; getTriggerContentUpdateDelay a51 = null; getTriggerContentMaxDelay a52 = null; isImportantWhileForeground a53 = null; isUserInitiated a54 = null; getEstimatedNetworkDownloadBytes a55 = null; getEstimatedNetworkUploadBytes a56 = null; getMinimumNetworkChunkBytes a57 = null; NETWORK_TYPE_NONE a58 = null; NETWORK_TYPE_ANY a59 = null; NETWORK_TYPE_UNMETERED a60 = null; NETWORK_TYPE_NOT_ROAMING a61 = null; NETWORK_TYPE_CELLULAR a62 = null; BACKOFF_POLICY_LINEAR a63 = null; BACKOFF_POLICY_EXPONENTIAL a64 = null; RESULT_FAILURE a65 = null; onStartJob a66 = null; onStopJob a67 = null; jobFinished a68 = null; dequeueWork a69 = null; completeWork a70 = null; JOB_END_NOTIFICATION_POLICY_REMOVE a71 = null; JOB_END_NOTIFICATION_POLICY_DETAIN a72 = null; getJobId a73 = null; getTriggeredContentAuthorities a74 = null; getTriggeredContentUris a75 = null; isOverrideDeadlineExpired a76 = null; STOP_REASON_CANCELLED_BY_APP a77 = null; STOP_REASON_CONSTRAINT_CONNECTIVITY a78 = null; STOP_REASON_BACKGROUND_RESTRICTION a79 = null; STOP_REASON_APP_STANDBY a80 = null; getDeliveryCount a81 = null; FLAG_NOTIFY_FOR_DESCENDANTS a82 = null; BIND_JOB_SERVICE a83 = null; schedule a84 = null; enqueue a85 = null; cancel a86 = null; job a87 = null; android a88 = null; androidx a89 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("schedule a0 = null; enqueue a1 = null; cancel a2 = null; job a3 = null; jobs a4 = null; worker a5 = null; background a6 = null; task a7 = null; tasks a8 = null; android a9 = null; androidx a10 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("schedule a0 = null; enqueue a1 = null; cancel a2 = null; job a3 = null; jobs a4 = null; worker a5 = null; background a6 = null; task a7 = null; tasks a8 = null; android a9 = null; androidx a10 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("BGTaskScheduler", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("BGTaskScheduler *a0 = nil; foundation *a1 = nil; job *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("BGTaskScheduler *a0 = nil; foundation *a1 = nil; job *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("BGTaskScheduler", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("BGTaskScheduler *a0 = nil; foundation *a1 = nil; job *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("BGTaskScheduler *a0 = nil; foundation *a1 = nil; job *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun jobdeep452DartCsHtmlPythonConfirm() {
        // v0.1.452 jobdeep audit: Dart Workmanager dyes as before, C# BackgroundTask dyes as before; HTML data-job dyes as before, Python schedule stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "Workmanager", "var", "var", "var", "var", "true"),
            keywords("var a0: Workmanager = x; var a1: job = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Workmanager = x; var a1: job = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "Workmanager", "var", "var", "var", "var", "true"),
            keywords("var a0: Workmanager = x; var a1: job = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Workmanager = x; var a1: job = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("BackgroundTask", "null", "null", "null", "null", "bool", "true"),
            keywords("BackgroundTask a0 = null; windows a1 = null; system a2 = null; job a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("BackgroundTask a0 = null; windows a1 = null; system a2 = null; job a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("BackgroundTask", "null", "null", "null", "null", "bool", "true"),
            keywords("BackgroundTask a0 = null; windows a1 = null; system a2 = null; job a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("BackgroundTask a0 = null; windows a1 = null; system a2 = null; job a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-job", "job", "</div", "<script", "</script"),
            keywords("<div data-job=\"secret\" job=\"x\"></div><script>const a = job;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-job=\"secret\" job=\"x\"></div><script>const a = job;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-job", "job", "</div", "<script", "</script"),
            keywords("<div data-job=\"secret\" job=\"x\"></div><script>const a = job;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-job=\"secret\" job=\"x\"></div><script>const a = job;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = JobScheduler\nb = schedule\nc = NETWORK_TYPE_ANY\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = JobScheduler\nb = schedule\nc = NETWORK_TYPE_ANY\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = JobScheduler\nb = schedule\nc = NETWORK_TYPE_ANY\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = JobScheduler\nb = schedule\nc = NETWORK_TYPE_ANY\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: JobDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: JobDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 452\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 452\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 452\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 452\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = JobDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = JobDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 452; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 452; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 452\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 452\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 452\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 452\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 452; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 452; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 452; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 452; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: JobDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: JobDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 452\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 452\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 452\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 452\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = JobDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = JobDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 452; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 452; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 452\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 452\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 452\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 452\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 452; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 452; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 452; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 452; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("JobDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("JobDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("JobDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("JobDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
