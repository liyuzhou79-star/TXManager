package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageWorkTest: background task and Worker audit tests in
 * v0.1.330 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageWorkTest {

    @Test
    fun work330KotlinJavaJsSwift() {
        // v0.1.330 work audit: Kotlin RxWorker and JobInfo, Java JobInfo and TimerTask, JS Worker and SharedWorker, Swift BGTaskScheduler and BGAppRefreshTask dye; AppWork and BackgroundTasks stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "WorkManager", "val", "Worker", "val", "CoroutineWorker", "val", "WorkRequest", "val", "OneTimeWorkRequest", "val", "PeriodicWorkRequest", "val", "ListenableWorker", "val", "WorkInfo", "val", "Constraints", "val", "BackoffPolicy", "val", "JobScheduler", "val", "RxWorker", "val", "WorkerFactory", "val", "WorkerParameters", "val", "WorkQuery", "val", "ExistingWorkPolicy", "val", "ExistingPeriodicWorkPolicy", "val", "NetworkType", "val", "OutOfQuotaPolicy", "val", "OneTimeWorkRequestBuilder", "val", "PeriodicWorkRequestBuilder", "val", "WorkContinuation", "val", "Operation", "val", "ForegroundInfo", "val", "SystemForegroundService", "val", "WorkManagerTestInitHelper", "val", "TestDriver", "val", "TestListenableWorkerBuilder", "val", "DelegatingWorkerFactory", "val", "InputMerger", "val", "ArrayCreatingInputMerger", "val", "OverwritingInputMerger", "val", "ConfigurationProvider", "val", "WorkManagerImpl", "val", "AlarmManager", "val", "AlarmClockInfo", "val", "JobInfo", "val", "JobService", "val", "JobParameters", "val", "JobWorkItem", "val", "PersistableBundle", "val", "TriggerContentUri", "val", "ScheduledExecutorService", "val", "ScheduledThreadPoolExecutor", "val", "ScheduledFuture", "val", "Timer", "val", "TimerTask", "val", "Scheduler", "val", "Job", "val", "JobDetail", "val", "Trigger", "val", "CronTrigger", "val", "SimpleTrigger", "val", "JobBuilder", "val", "TriggerBuilder", "val", "CronScheduleBuilder", "val", "ScheduleBuilder", "val", "JobKey", "val", "TriggerKey", "val", "SchedulerFactory", "val", "StdSchedulerFactory", "val", "JobExecutionContext", "val", "JobDataMap", "val", "DisallowConcurrentExecution", "val", "PersistJobDataAfterExecution", "val", "TaskScheduler", "val", "ThreadPoolTaskScheduler", "val", "TaskExecutor", "val", "ThreadPoolTaskExecutor", "val", "ScheduledTask", "val", "CronTask", "val", "PeriodicTrigger", "val", "AsyncTaskExecutor", "val", "SyncTaskExecutor", "val", "SimpleAsyncTaskExecutor", "val", "BackgroundTask", "val", "BackgroundService", "val", "BackgroundWorker", "val", "ForegroundService", "val", "JobIntentService", "val", "IntentService", "val", "BroadcastReceiver", "val", "PendingIntent", "val", "Data", "val", "Configuration", "val", "State", "val", "Result", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: WorkManager = x; val a1: Worker = x; val a2: CoroutineWorker = x; val a3: WorkRequest = x; val a4: OneTimeWorkRequest = x; val a5: PeriodicWorkRequest = x; val a6: ListenableWorker = x; val a7: WorkInfo = x; val a8: Constraints = x; val a9: BackoffPolicy = x; val a10: JobScheduler = x; val a11: RxWorker = x; val a12: WorkerFactory = x; val a13: WorkerParameters = x; val a14: WorkQuery = x; val a15: ExistingWorkPolicy = x; val a16: ExistingPeriodicWorkPolicy = x; val a17: NetworkType = x; val a18: OutOfQuotaPolicy = x; val a19: OneTimeWorkRequestBuilder = x; val a20: PeriodicWorkRequestBuilder = x; val a21: WorkContinuation = x; val a22: Operation = x; val a23: ForegroundInfo = x; val a24: SystemForegroundService = x; val a25: WorkManagerTestInitHelper = x; val a26: TestDriver = x; val a27: TestListenableWorkerBuilder = x; val a28: DelegatingWorkerFactory = x; val a29: InputMerger = x; val a30: ArrayCreatingInputMerger = x; val a31: OverwritingInputMerger = x; val a32: ConfigurationProvider = x; val a33: WorkManagerImpl = x; val a34: AlarmManager = x; val a35: AlarmClockInfo = x; val a36: JobInfo = x; val a37: JobService = x; val a38: JobParameters = x; val a39: JobWorkItem = x; val a40: PersistableBundle = x; val a41: TriggerContentUri = x; val a42: ScheduledExecutorService = x; val a43: ScheduledThreadPoolExecutor = x; val a44: ScheduledFuture = x; val a45: Timer = x; val a46: TimerTask = x; val a47: Scheduler = x; val a48: Job = x; val a49: JobDetail = x; val a50: Trigger = x; val a51: CronTrigger = x; val a52: SimpleTrigger = x; val a53: JobBuilder = x; val a54: TriggerBuilder = x; val a55: CronScheduleBuilder = x; val a56: ScheduleBuilder = x; val a57: JobKey = x; val a58: TriggerKey = x; val a59: SchedulerFactory = x; val a60: StdSchedulerFactory = x; val a61: JobExecutionContext = x; val a62: JobDataMap = x; val a63: DisallowConcurrentExecution = x; val a64: PersistJobDataAfterExecution = x; val a65: TaskScheduler = x; val a66: ThreadPoolTaskScheduler = x; val a67: TaskExecutor = x; val a68: ThreadPoolTaskExecutor = x; val a69: ScheduledTask = x; val a70: CronTask = x; val a71: PeriodicTrigger = x; val a72: AsyncTaskExecutor = x; val a73: SyncTaskExecutor = x; val a74: SimpleAsyncTaskExecutor = x; val a75: BackgroundTask = x; val a76: BackgroundService = x; val a77: BackgroundWorker = x; val a78: ForegroundService = x; val a79: JobIntentService = x; val a80: IntentService = x; val a81: BroadcastReceiver = x; val a82: PendingIntent = x; val a83: Data = x; val a84: Configuration = x; val a85: State = x; val a86: Result = x; val a87: AppWork = x; val a88: android = x; val a89: androidx = x; val a90: work = x; val a91: background = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WorkManager = x; val a1: Worker = x; val a2: CoroutineWorker = x; val a3: WorkRequest = x; val a4: OneTimeWorkRequest = x; val a5: PeriodicWorkRequest = x; val a6: ListenableWorker = x; val a7: WorkInfo = x; val a8: Constraints = x; val a9: BackoffPolicy = x; val a10: JobScheduler = x; val a11: RxWorker = x; val a12: WorkerFactory = x; val a13: WorkerParameters = x; val a14: WorkQuery = x; val a15: ExistingWorkPolicy = x; val a16: ExistingPeriodicWorkPolicy = x; val a17: NetworkType = x; val a18: OutOfQuotaPolicy = x; val a19: OneTimeWorkRequestBuilder = x; val a20: PeriodicWorkRequestBuilder = x; val a21: WorkContinuation = x; val a22: Operation = x; val a23: ForegroundInfo = x; val a24: SystemForegroundService = x; val a25: WorkManagerTestInitHelper = x; val a26: TestDriver = x; val a27: TestListenableWorkerBuilder = x; val a28: DelegatingWorkerFactory = x; val a29: InputMerger = x; val a30: ArrayCreatingInputMerger = x; val a31: OverwritingInputMerger = x; val a32: ConfigurationProvider = x; val a33: WorkManagerImpl = x; val a34: AlarmManager = x; val a35: AlarmClockInfo = x; val a36: JobInfo = x; val a37: JobService = x; val a38: JobParameters = x; val a39: JobWorkItem = x; val a40: PersistableBundle = x; val a41: TriggerContentUri = x; val a42: ScheduledExecutorService = x; val a43: ScheduledThreadPoolExecutor = x; val a44: ScheduledFuture = x; val a45: Timer = x; val a46: TimerTask = x; val a47: Scheduler = x; val a48: Job = x; val a49: JobDetail = x; val a50: Trigger = x; val a51: CronTrigger = x; val a52: SimpleTrigger = x; val a53: JobBuilder = x; val a54: TriggerBuilder = x; val a55: CronScheduleBuilder = x; val a56: ScheduleBuilder = x; val a57: JobKey = x; val a58: TriggerKey = x; val a59: SchedulerFactory = x; val a60: StdSchedulerFactory = x; val a61: JobExecutionContext = x; val a62: JobDataMap = x; val a63: DisallowConcurrentExecution = x; val a64: PersistJobDataAfterExecution = x; val a65: TaskScheduler = x; val a66: ThreadPoolTaskScheduler = x; val a67: TaskExecutor = x; val a68: ThreadPoolTaskExecutor = x; val a69: ScheduledTask = x; val a70: CronTask = x; val a71: PeriodicTrigger = x; val a72: AsyncTaskExecutor = x; val a73: SyncTaskExecutor = x; val a74: SimpleAsyncTaskExecutor = x; val a75: BackgroundTask = x; val a76: BackgroundService = x; val a77: BackgroundWorker = x; val a78: ForegroundService = x; val a79: JobIntentService = x; val a80: IntentService = x; val a81: BroadcastReceiver = x; val a82: PendingIntent = x; val a83: Data = x; val a84: Configuration = x; val a85: State = x; val a86: Result = x; val a87: AppWork = x; val a88: android = x; val a89: androidx = x; val a90: work = x; val a91: background = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "WorkManager", "val", "Worker", "val", "val", "AlarmManager", "val", "true"),
            keywords("val a: WorkManager = f; val b: Worker = s; val c: AppWork = v; val d: AlarmManager = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: WorkManager = f; val b: Worker = s; val c: AppWork = v; val d: AlarmManager = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("WorkManager", "null", "Worker", "null", "CoroutineWorker", "null", "WorkRequest", "null", "OneTimeWorkRequest", "null", "PeriodicWorkRequest", "null", "ListenableWorker", "null", "WorkInfo", "null", "Constraints", "null", "BackoffPolicy", "null", "JobScheduler", "null", "RxWorker", "null", "WorkerFactory", "null", "WorkerParameters", "null", "WorkQuery", "null", "ExistingWorkPolicy", "null", "ExistingPeriodicWorkPolicy", "null", "NetworkType", "null", "OutOfQuotaPolicy", "null", "OneTimeWorkRequestBuilder", "null", "PeriodicWorkRequestBuilder", "null", "WorkContinuation", "null", "Operation", "null", "ForegroundInfo", "null", "SystemForegroundService", "null", "WorkManagerTestInitHelper", "null", "TestDriver", "null", "TestListenableWorkerBuilder", "null", "DelegatingWorkerFactory", "null", "InputMerger", "null", "ArrayCreatingInputMerger", "null", "OverwritingInputMerger", "null", "ConfigurationProvider", "null", "WorkManagerImpl", "null", "AlarmManager", "null", "AlarmClockInfo", "null", "JobInfo", "null", "JobService", "null", "JobParameters", "null", "JobWorkItem", "null", "PersistableBundle", "null", "TriggerContentUri", "null", "ScheduledExecutorService", "null", "ScheduledThreadPoolExecutor", "null", "ScheduledFuture", "null", "Timer", "null", "TimerTask", "null", "Scheduler", "null", "Job", "null", "JobDetail", "null", "Trigger", "null", "CronTrigger", "null", "SimpleTrigger", "null", "JobBuilder", "null", "TriggerBuilder", "null", "CronScheduleBuilder", "null", "ScheduleBuilder", "null", "JobKey", "null", "TriggerKey", "null", "SchedulerFactory", "null", "StdSchedulerFactory", "null", "JobExecutionContext", "null", "JobDataMap", "null", "DisallowConcurrentExecution", "null", "PersistJobDataAfterExecution", "null", "TaskScheduler", "null", "ThreadPoolTaskScheduler", "null", "TaskExecutor", "null", "ThreadPoolTaskExecutor", "null", "ScheduledTask", "null", "CronTask", "null", "PeriodicTrigger", "null", "AsyncTaskExecutor", "null", "SyncTaskExecutor", "null", "SimpleAsyncTaskExecutor", "null", "BackgroundTask", "null", "BackgroundService", "null", "BackgroundWorker", "null", "ForegroundService", "null", "JobIntentService", "null", "IntentService", "null", "BroadcastReceiver", "null", "PendingIntent", "null", "Data", "null", "Configuration", "null", "State", "null", "Result", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("WorkManager a0 = null; Worker a1 = null; CoroutineWorker a2 = null; WorkRequest a3 = null; OneTimeWorkRequest a4 = null; PeriodicWorkRequest a5 = null; ListenableWorker a6 = null; WorkInfo a7 = null; Constraints a8 = null; BackoffPolicy a9 = null; JobScheduler a10 = null; RxWorker a11 = null; WorkerFactory a12 = null; WorkerParameters a13 = null; WorkQuery a14 = null; ExistingWorkPolicy a15 = null; ExistingPeriodicWorkPolicy a16 = null; NetworkType a17 = null; OutOfQuotaPolicy a18 = null; OneTimeWorkRequestBuilder a19 = null; PeriodicWorkRequestBuilder a20 = null; WorkContinuation a21 = null; Operation a22 = null; ForegroundInfo a23 = null; SystemForegroundService a24 = null; WorkManagerTestInitHelper a25 = null; TestDriver a26 = null; TestListenableWorkerBuilder a27 = null; DelegatingWorkerFactory a28 = null; InputMerger a29 = null; ArrayCreatingInputMerger a30 = null; OverwritingInputMerger a31 = null; ConfigurationProvider a32 = null; WorkManagerImpl a33 = null; AlarmManager a34 = null; AlarmClockInfo a35 = null; JobInfo a36 = null; JobService a37 = null; JobParameters a38 = null; JobWorkItem a39 = null; PersistableBundle a40 = null; TriggerContentUri a41 = null; ScheduledExecutorService a42 = null; ScheduledThreadPoolExecutor a43 = null; ScheduledFuture a44 = null; Timer a45 = null; TimerTask a46 = null; Scheduler a47 = null; Job a48 = null; JobDetail a49 = null; Trigger a50 = null; CronTrigger a51 = null; SimpleTrigger a52 = null; JobBuilder a53 = null; TriggerBuilder a54 = null; CronScheduleBuilder a55 = null; ScheduleBuilder a56 = null; JobKey a57 = null; TriggerKey a58 = null; SchedulerFactory a59 = null; StdSchedulerFactory a60 = null; JobExecutionContext a61 = null; JobDataMap a62 = null; DisallowConcurrentExecution a63 = null; PersistJobDataAfterExecution a64 = null; TaskScheduler a65 = null; ThreadPoolTaskScheduler a66 = null; TaskExecutor a67 = null; ThreadPoolTaskExecutor a68 = null; ScheduledTask a69 = null; CronTask a70 = null; PeriodicTrigger a71 = null; AsyncTaskExecutor a72 = null; SyncTaskExecutor a73 = null; SimpleAsyncTaskExecutor a74 = null; BackgroundTask a75 = null; BackgroundService a76 = null; BackgroundWorker a77 = null; ForegroundService a78 = null; JobIntentService a79 = null; IntentService a80 = null; BroadcastReceiver a81 = null; PendingIntent a82 = null; Data a83 = null; Configuration a84 = null; State a85 = null; Result a86 = null; AppWork a87 = null; android a88 = null; androidx a89 = null; work a90 = null; worker a91 = null; background a92 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("WorkManager a0 = null; Worker a1 = null; CoroutineWorker a2 = null; WorkRequest a3 = null; OneTimeWorkRequest a4 = null; PeriodicWorkRequest a5 = null; ListenableWorker a6 = null; WorkInfo a7 = null; Constraints a8 = null; BackoffPolicy a9 = null; JobScheduler a10 = null; RxWorker a11 = null; WorkerFactory a12 = null; WorkerParameters a13 = null; WorkQuery a14 = null; ExistingWorkPolicy a15 = null; ExistingPeriodicWorkPolicy a16 = null; NetworkType a17 = null; OutOfQuotaPolicy a18 = null; OneTimeWorkRequestBuilder a19 = null; PeriodicWorkRequestBuilder a20 = null; WorkContinuation a21 = null; Operation a22 = null; ForegroundInfo a23 = null; SystemForegroundService a24 = null; WorkManagerTestInitHelper a25 = null; TestDriver a26 = null; TestListenableWorkerBuilder a27 = null; DelegatingWorkerFactory a28 = null; InputMerger a29 = null; ArrayCreatingInputMerger a30 = null; OverwritingInputMerger a31 = null; ConfigurationProvider a32 = null; WorkManagerImpl a33 = null; AlarmManager a34 = null; AlarmClockInfo a35 = null; JobInfo a36 = null; JobService a37 = null; JobParameters a38 = null; JobWorkItem a39 = null; PersistableBundle a40 = null; TriggerContentUri a41 = null; ScheduledExecutorService a42 = null; ScheduledThreadPoolExecutor a43 = null; ScheduledFuture a44 = null; Timer a45 = null; TimerTask a46 = null; Scheduler a47 = null; Job a48 = null; JobDetail a49 = null; Trigger a50 = null; CronTrigger a51 = null; SimpleTrigger a52 = null; JobBuilder a53 = null; TriggerBuilder a54 = null; CronScheduleBuilder a55 = null; ScheduleBuilder a56 = null; JobKey a57 = null; TriggerKey a58 = null; SchedulerFactory a59 = null; StdSchedulerFactory a60 = null; JobExecutionContext a61 = null; JobDataMap a62 = null; DisallowConcurrentExecution a63 = null; PersistJobDataAfterExecution a64 = null; TaskScheduler a65 = null; ThreadPoolTaskScheduler a66 = null; TaskExecutor a67 = null; ThreadPoolTaskExecutor a68 = null; ScheduledTask a69 = null; CronTask a70 = null; PeriodicTrigger a71 = null; AsyncTaskExecutor a72 = null; SyncTaskExecutor a73 = null; SimpleAsyncTaskExecutor a74 = null; BackgroundTask a75 = null; BackgroundService a76 = null; BackgroundWorker a77 = null; ForegroundService a78 = null; JobIntentService a79 = null; IntentService a80 = null; BroadcastReceiver a81 = null; PendingIntent a82 = null; Data a83 = null; Configuration a84 = null; State a85 = null; Result a86 = null; AppWork a87 = null; android a88 = null; androidx a89 = null; work a90 = null; worker a91 = null; background a92 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("WorkManager", "null", "AlarmManager", "null", "boolean", "true"),
            keywords("WorkManager a = null; AlarmManager b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("WorkManager a = null; AlarmManager b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "ServiceWorker", "const", "ServiceWorkerRegistration", "const", "ServiceWorkerContainer", "const", "SharedWorker", "const", "Worker", "const", "DedicatedWorkerGlobalScope", "const", "SharedWorkerGlobalScope", "const", "ServiceWorkerGlobalScope", "const", "Worklet", "const", "AudioWorklet", "const", "PaintWorklet", "const", "AnimationWorklet", "const", "LayoutWorklet", "const", "WorkerGlobalScope", "const", "WorkerNavigator", "const", "WorkerLocation", "const", "WorkerOptions", "const", "MessageChannel", "const", "MessagePort", "const", "BroadcastChannel", "const", "ExtendableEvent", "const", "FetchEvent", "const", "PushEvent", "const", "SyncEvent", "const", "PeriodicSyncEvent", "const", "BackgroundFetchManager", "const", "BackgroundFetchRegistration", "const", "BackgroundFetchRecord", "const", "BackgroundFetchEvent", "const", "BackgroundFetchFailEvent", "const", "BackgroundFetchUpdateUIEvent", "const", "CacheStorage", "const", "Cache", "const", "PushManager", "const", "PushSubscription", "const", "Notification", "const", "PeriodicSyncManager", "const", "SyncManager", "const", "Workbox", "const", "ServiceWorkerState", "const", "NavigationPreloadManager", "const", "Client", "const", "Clients", "const", "WindowClient", "const", "MessageEvent", "const", "WorkerType", "const", "BackgroundTask", "const", "BackgroundSync", "const", "PeriodicBackgroundSync", "const", "WebWorker", "const", "ServiceWorkerInfo", "const", "WorkerInfo", "const", "BackgroundFetchOptions", "const", "BackgroundFetchUIEvent", "const", "ExtendableMessageEvent", "const", "PushMessageData", "const", "NotificationEvent", "const", "InstallEvent", "const", "ActivateEvent", "const", "const", "navigator", "const", "const", "const", "const", "true"),
            keywords("const a0 = ServiceWorker; const a1 = ServiceWorkerRegistration; const a2 = ServiceWorkerContainer; const a3 = SharedWorker; const a4 = Worker; const a5 = DedicatedWorkerGlobalScope; const a6 = SharedWorkerGlobalScope; const a7 = ServiceWorkerGlobalScope; const a8 = Worklet; const a9 = AudioWorklet; const a10 = PaintWorklet; const a11 = AnimationWorklet; const a12 = LayoutWorklet; const a13 = WorkerGlobalScope; const a14 = WorkerNavigator; const a15 = WorkerLocation; const a16 = WorkerOptions; const a17 = MessageChannel; const a18 = MessagePort; const a19 = BroadcastChannel; const a20 = ExtendableEvent; const a21 = FetchEvent; const a22 = PushEvent; const a23 = SyncEvent; const a24 = PeriodicSyncEvent; const a25 = BackgroundFetchManager; const a26 = BackgroundFetchRegistration; const a27 = BackgroundFetchRecord; const a28 = BackgroundFetchEvent; const a29 = BackgroundFetchFailEvent; const a30 = BackgroundFetchUpdateUIEvent; const a31 = CacheStorage; const a32 = Cache; const a33 = PushManager; const a34 = PushSubscription; const a35 = Notification; const a36 = PeriodicSyncManager; const a37 = SyncManager; const a38 = Workbox; const a39 = ServiceWorkerState; const a40 = NavigationPreloadManager; const a41 = Client; const a42 = Clients; const a43 = WindowClient; const a44 = MessageEvent; const a45 = WorkerType; const a46 = BackgroundTask; const a47 = BackgroundSync; const a48 = PeriodicBackgroundSync; const a49 = WebWorker; const a50 = ServiceWorkerInfo; const a51 = WorkerInfo; const a52 = BackgroundFetchOptions; const a53 = BackgroundFetchUIEvent; const a54 = ExtendableMessageEvent; const a55 = PushMessageData; const a56 = NotificationEvent; const a57 = InstallEvent; const a58 = ActivateEvent; const a59 = AppWork; const a60 = navigator; const a61 = serviceWorker; const a62 = worker; const a63 = background; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = ServiceWorker; const a1 = ServiceWorkerRegistration; const a2 = ServiceWorkerContainer; const a3 = SharedWorker; const a4 = Worker; const a5 = DedicatedWorkerGlobalScope; const a6 = SharedWorkerGlobalScope; const a7 = ServiceWorkerGlobalScope; const a8 = Worklet; const a9 = AudioWorklet; const a10 = PaintWorklet; const a11 = AnimationWorklet; const a12 = LayoutWorklet; const a13 = WorkerGlobalScope; const a14 = WorkerNavigator; const a15 = WorkerLocation; const a16 = WorkerOptions; const a17 = MessageChannel; const a18 = MessagePort; const a19 = BroadcastChannel; const a20 = ExtendableEvent; const a21 = FetchEvent; const a22 = PushEvent; const a23 = SyncEvent; const a24 = PeriodicSyncEvent; const a25 = BackgroundFetchManager; const a26 = BackgroundFetchRegistration; const a27 = BackgroundFetchRecord; const a28 = BackgroundFetchEvent; const a29 = BackgroundFetchFailEvent; const a30 = BackgroundFetchUpdateUIEvent; const a31 = CacheStorage; const a32 = Cache; const a33 = PushManager; const a34 = PushSubscription; const a35 = Notification; const a36 = PeriodicSyncManager; const a37 = SyncManager; const a38 = Workbox; const a39 = ServiceWorkerState; const a40 = NavigationPreloadManager; const a41 = Client; const a42 = Clients; const a43 = WindowClient; const a44 = MessageEvent; const a45 = WorkerType; const a46 = BackgroundTask; const a47 = BackgroundSync; const a48 = PeriodicBackgroundSync; const a49 = WebWorker; const a50 = ServiceWorkerInfo; const a51 = WorkerInfo; const a52 = BackgroundFetchOptions; const a53 = BackgroundFetchUIEvent; const a54 = ExtendableMessageEvent; const a55 = PushMessageData; const a56 = NotificationEvent; const a57 = InstallEvent; const a58 = ActivateEvent; const a59 = AppWork; const a60 = navigator; const a61 = serviceWorker; const a62 = worker; const a63 = background; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "ServiceWorker", "const", "Worker", "const", "navigator", "const", "true"),
            keywords("const a = ServiceWorker; const n = Worker; const e = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a = ServiceWorker; const n = Worker; const e = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "ServiceWorker", "let", "ServiceWorkerRegistration", "let", "ServiceWorkerContainer", "let", "SharedWorker", "let", "Worker", "let", "DedicatedWorkerGlobalScope", "let", "SharedWorkerGlobalScope", "let", "ServiceWorkerGlobalScope", "let", "Worklet", "let", "AudioWorklet", "let", "PaintWorklet", "let", "AnimationWorklet", "let", "LayoutWorklet", "let", "WorkerGlobalScope", "let", "WorkerNavigator", "let", "WorkerLocation", "let", "WorkerOptions", "let", "MessageChannel", "let", "MessagePort", "let", "BroadcastChannel", "let", "ExtendableEvent", "let", "FetchEvent", "let", "PushEvent", "let", "SyncEvent", "let", "PeriodicSyncEvent", "let", "BackgroundFetchManager", "let", "BackgroundFetchRegistration", "let", "BackgroundFetchRecord", "let", "BackgroundFetchEvent", "let", "BackgroundFetchFailEvent", "let", "BackgroundFetchUpdateUIEvent", "let", "CacheStorage", "let", "Cache", "let", "PushManager", "let", "PushSubscription", "let", "Notification", "let", "PeriodicSyncManager", "let", "SyncManager", "let", "Workbox", "let", "ServiceWorkerState", "let", "NavigationPreloadManager", "let", "Client", "let", "Clients", "let", "WindowClient", "let", "MessageEvent", "let", "WorkerType", "let", "BackgroundTask", "let", "BackgroundSync", "let", "PeriodicBackgroundSync", "let", "WebWorker", "let", "ServiceWorkerInfo", "let", "WorkerInfo", "let", "BackgroundFetchOptions", "let", "BackgroundFetchUIEvent", "let", "ExtendableMessageEvent", "let", "PushMessageData", "let", "NotificationEvent", "let", "InstallEvent", "let", "ActivateEvent", "let", "let", "navigator", "let", "let", "let", "const", "boolean", "true"),
            keywords("let a0: ServiceWorker = x; let a1: ServiceWorkerRegistration = x; let a2: ServiceWorkerContainer = x; let a3: SharedWorker = x; let a4: Worker = x; let a5: DedicatedWorkerGlobalScope = x; let a6: SharedWorkerGlobalScope = x; let a7: ServiceWorkerGlobalScope = x; let a8: Worklet = x; let a9: AudioWorklet = x; let a10: PaintWorklet = x; let a11: AnimationWorklet = x; let a12: LayoutWorklet = x; let a13: WorkerGlobalScope = x; let a14: WorkerNavigator = x; let a15: WorkerLocation = x; let a16: WorkerOptions = x; let a17: MessageChannel = x; let a18: MessagePort = x; let a19: BroadcastChannel = x; let a20: ExtendableEvent = x; let a21: FetchEvent = x; let a22: PushEvent = x; let a23: SyncEvent = x; let a24: PeriodicSyncEvent = x; let a25: BackgroundFetchManager = x; let a26: BackgroundFetchRegistration = x; let a27: BackgroundFetchRecord = x; let a28: BackgroundFetchEvent = x; let a29: BackgroundFetchFailEvent = x; let a30: BackgroundFetchUpdateUIEvent = x; let a31: CacheStorage = x; let a32: Cache = x; let a33: PushManager = x; let a34: PushSubscription = x; let a35: Notification = x; let a36: PeriodicSyncManager = x; let a37: SyncManager = x; let a38: Workbox = x; let a39: ServiceWorkerState = x; let a40: NavigationPreloadManager = x; let a41: Client = x; let a42: Clients = x; let a43: WindowClient = x; let a44: MessageEvent = x; let a45: WorkerType = x; let a46: BackgroundTask = x; let a47: BackgroundSync = x; let a48: PeriodicBackgroundSync = x; let a49: WebWorker = x; let a50: ServiceWorkerInfo = x; let a51: WorkerInfo = x; let a52: BackgroundFetchOptions = x; let a53: BackgroundFetchUIEvent = x; let a54: ExtendableMessageEvent = x; let a55: PushMessageData = x; let a56: NotificationEvent = x; let a57: InstallEvent = x; let a58: ActivateEvent = x; let a59: AppWork = x; let a60: navigator = x; let a61: serviceWorker = x; let a62: worker = x; let a63: background = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: ServiceWorker = x; let a1: ServiceWorkerRegistration = x; let a2: ServiceWorkerContainer = x; let a3: SharedWorker = x; let a4: Worker = x; let a5: DedicatedWorkerGlobalScope = x; let a6: SharedWorkerGlobalScope = x; let a7: ServiceWorkerGlobalScope = x; let a8: Worklet = x; let a9: AudioWorklet = x; let a10: PaintWorklet = x; let a11: AnimationWorklet = x; let a12: LayoutWorklet = x; let a13: WorkerGlobalScope = x; let a14: WorkerNavigator = x; let a15: WorkerLocation = x; let a16: WorkerOptions = x; let a17: MessageChannel = x; let a18: MessagePort = x; let a19: BroadcastChannel = x; let a20: ExtendableEvent = x; let a21: FetchEvent = x; let a22: PushEvent = x; let a23: SyncEvent = x; let a24: PeriodicSyncEvent = x; let a25: BackgroundFetchManager = x; let a26: BackgroundFetchRegistration = x; let a27: BackgroundFetchRecord = x; let a28: BackgroundFetchEvent = x; let a29: BackgroundFetchFailEvent = x; let a30: BackgroundFetchUpdateUIEvent = x; let a31: CacheStorage = x; let a32: Cache = x; let a33: PushManager = x; let a34: PushSubscription = x; let a35: Notification = x; let a36: PeriodicSyncManager = x; let a37: SyncManager = x; let a38: Workbox = x; let a39: ServiceWorkerState = x; let a40: NavigationPreloadManager = x; let a41: Client = x; let a42: Clients = x; let a43: WindowClient = x; let a44: MessageEvent = x; let a45: WorkerType = x; let a46: BackgroundTask = x; let a47: BackgroundSync = x; let a48: PeriodicBackgroundSync = x; let a49: WebWorker = x; let a50: ServiceWorkerInfo = x; let a51: WorkerInfo = x; let a52: BackgroundFetchOptions = x; let a53: BackgroundFetchUIEvent = x; let a54: ExtendableMessageEvent = x; let a55: PushMessageData = x; let a56: NotificationEvent = x; let a57: InstallEvent = x; let a58: ActivateEvent = x; let a59: AppWork = x; let a60: navigator = x; let a61: serviceWorker = x; let a62: worker = x; let a63: background = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "ServiceWorker", "const", "true"),
            keywords("let a: ServiceWorker = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: ServiceWorker = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "BGTaskScheduler", "var", "BGTask", "var", "BGAppRefreshTask", "var", "BGProcessingTask", "var", "BGTaskRequest", "var", "BGAppRefreshTaskRequest", "var", "BGProcessingTaskRequest", "var", "BGContinuedProcessingTask", "var", "BGContinuedProcessingTaskRequest", "var", "UIApplicationBackgroundTaskIdentifier", "var", "UIBackgroundTaskIdentifier", "var", "WKRefreshBackgroundTask", "var", "WKApplicationRefreshBackgroundTask", "var", "WKSnapshotRefreshBackgroundTask", "var", "WKURLSessionRefreshBackgroundTask", "var", "WKWatchConnectivityRefreshBackgroundTask", "var", "WKBackgroundRefreshTask", "var", "OperationQueue", "var", "Operation", "var", "BlockOperation", "var", "DispatchWorkItem", "var", "DispatchQueue", "var", "Timer", "var", "BackgroundRefreshStatus", "var", "UIBackgroundRefreshStatus", "var", "ProcessingTask", "var", "AppRefreshTask", "var", "BackgroundTask", "var", "BackgroundWorker", "var", "TaskScheduler", "var", "BGTaskLaunchHandler", "var", "BGHealthResearchTask", "var", "BGHealthResearchTaskRequest", "var", "URLSessionConfiguration", "var", "BackgroundSessionConfiguration", "var", "WatchConnectivityRefreshBackgroundTask", "var", "ApplicationRefreshBackgroundTask", "var", "SnapshotRefreshBackgroundTask", "var", "URLSessionRefreshBackgroundTask", "var", "BackgroundRefreshTask", "var", "BackgroundProcessingTask", "var", "BGTaskSchedulerPermittedIdentifiers", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: BGTaskScheduler = x; var a1: BGTask = x; var a2: BGAppRefreshTask = x; var a3: BGProcessingTask = x; var a4: BGTaskRequest = x; var a5: BGAppRefreshTaskRequest = x; var a6: BGProcessingTaskRequest = x; var a7: BGContinuedProcessingTask = x; var a8: BGContinuedProcessingTaskRequest = x; var a9: UIApplicationBackgroundTaskIdentifier = x; var a10: UIBackgroundTaskIdentifier = x; var a11: WKRefreshBackgroundTask = x; var a12: WKApplicationRefreshBackgroundTask = x; var a13: WKSnapshotRefreshBackgroundTask = x; var a14: WKURLSessionRefreshBackgroundTask = x; var a15: WKWatchConnectivityRefreshBackgroundTask = x; var a16: WKBackgroundRefreshTask = x; var a17: OperationQueue = x; var a18: Operation = x; var a19: BlockOperation = x; var a20: DispatchWorkItem = x; var a21: DispatchQueue = x; var a22: Timer = x; var a23: BackgroundRefreshStatus = x; var a24: UIBackgroundRefreshStatus = x; var a25: ProcessingTask = x; var a26: AppRefreshTask = x; var a27: BackgroundTask = x; var a28: BackgroundWorker = x; var a29: TaskScheduler = x; var a30: BGTaskLaunchHandler = x; var a31: BGHealthResearchTask = x; var a32: BGHealthResearchTaskRequest = x; var a33: URLSessionConfiguration = x; var a34: BackgroundSessionConfiguration = x; var a35: WatchConnectivityRefreshBackgroundTask = x; var a36: ApplicationRefreshBackgroundTask = x; var a37: SnapshotRefreshBackgroundTask = x; var a38: URLSessionRefreshBackgroundTask = x; var a39: BackgroundRefreshTask = x; var a40: BackgroundProcessingTask = x; var a41: BGTaskSchedulerPermittedIdentifiers = x; var a42: AppWork = x; var a43: BackgroundTasks = x; var a44: UIKit = x; var a45: backgroundTask = x; var a46: background = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: BGTaskScheduler = x; var a1: BGTask = x; var a2: BGAppRefreshTask = x; var a3: BGProcessingTask = x; var a4: BGTaskRequest = x; var a5: BGAppRefreshTaskRequest = x; var a6: BGProcessingTaskRequest = x; var a7: BGContinuedProcessingTask = x; var a8: BGContinuedProcessingTaskRequest = x; var a9: UIApplicationBackgroundTaskIdentifier = x; var a10: UIBackgroundTaskIdentifier = x; var a11: WKRefreshBackgroundTask = x; var a12: WKApplicationRefreshBackgroundTask = x; var a13: WKSnapshotRefreshBackgroundTask = x; var a14: WKURLSessionRefreshBackgroundTask = x; var a15: WKWatchConnectivityRefreshBackgroundTask = x; var a16: WKBackgroundRefreshTask = x; var a17: OperationQueue = x; var a18: Operation = x; var a19: BlockOperation = x; var a20: DispatchWorkItem = x; var a21: DispatchQueue = x; var a22: Timer = x; var a23: BackgroundRefreshStatus = x; var a24: UIBackgroundRefreshStatus = x; var a25: ProcessingTask = x; var a26: AppRefreshTask = x; var a27: BackgroundTask = x; var a28: BackgroundWorker = x; var a29: TaskScheduler = x; var a30: BGTaskLaunchHandler = x; var a31: BGHealthResearchTask = x; var a32: BGHealthResearchTaskRequest = x; var a33: URLSessionConfiguration = x; var a34: BackgroundSessionConfiguration = x; var a35: WatchConnectivityRefreshBackgroundTask = x; var a36: ApplicationRefreshBackgroundTask = x; var a37: SnapshotRefreshBackgroundTask = x; var a38: URLSessionRefreshBackgroundTask = x; var a39: BackgroundRefreshTask = x; var a40: BackgroundProcessingTask = x; var a41: BGTaskSchedulerPermittedIdentifiers = x; var a42: AppWork = x; var a43: BackgroundTasks = x; var a44: UIKit = x; var a45: backgroundTask = x; var a46: background = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "BGTaskScheduler", "var", "BGAppRefreshTask", "var", "var", "BGProcessingTask", "let", "true"),
            keywords("var a: BGTaskScheduler = c; var b: BGAppRefreshTask = m; var c: BackgroundTasks = k; var d: BGProcessingTask = q; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: BGTaskScheduler = c; var b: BGAppRefreshTask = m; var c: BackgroundTasks = k; var d: BGProcessingTask = q; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun work330DartScalaCsGroovy() {
        // v0.1.330 work audit: Dart Workmanager and BackgroundTask, Scala JobInfo and TimerTask, C# BackgroundService and BackgroundWorker, Groovy JobInfo and TimerTask dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "Workmanager", "var", "BackgroundTask", "var", "FlutterBackgroundService", "var", "BackgroundService", "var", "AndroidService", "var", "BackgroundFetch", "var", "HeadlessTask", "var", "BackgroundFetchConfig", "var", "BackgroundFetchStatus", "var", "AndroidAlarmManager", "var", "AlarmManager", "var", "PeriodicTask", "var", "OneOffTask", "var", "ExistingWorkPolicy", "var", "NetworkType", "var", "Constraints", "var", "BackoffPolicy", "var", "OutOfQuotaPolicy", "var", "WorkManager", "var", "FlutterWorkmanager", "var", "BackgroundTaskHandler", "var", "TaskHandler", "var", "ForegroundTask", "var", "FlutterForegroundTask", "var", "ForegroundTaskOptions", "var", "ForegroundTaskEventAction", "var", "ServiceRequestAction", "var", "NotificationOptions", "var", "IOSNotificationOptions", "var", "AndroidNotificationOptions", "var", "BackgroundIsolateBinaryMessenger", "var", "IsolateNameServer", "var", "CallbackDispatcher", "var", "Worker", "var", "CoroutineWorker", "var", "WorkRequest", "var", "OneTimeWorkRequest", "var", "PeriodicWorkRequest", "var", "JobScheduler", "var", "BackgroundWorker", "var", "ScheduledTask", "var", "Timer", "var", "BackgroundFetchTask", "var", "HeadlessEvent", "var", "AndroidBackgroundService", "var", "IosBackgroundService", "var", "BackgroundServiceInstance", "var", "ServiceInstance", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: Workmanager = x; var a1: BackgroundTask = x; var a2: FlutterBackgroundService = x; var a3: BackgroundService = x; var a4: AndroidService = x; var a5: BackgroundFetch = x; var a6: HeadlessTask = x; var a7: BackgroundFetchConfig = x; var a8: BackgroundFetchStatus = x; var a9: AndroidAlarmManager = x; var a10: AlarmManager = x; var a11: PeriodicTask = x; var a12: OneOffTask = x; var a13: ExistingWorkPolicy = x; var a14: NetworkType = x; var a15: Constraints = x; var a16: BackoffPolicy = x; var a17: OutOfQuotaPolicy = x; var a18: WorkManager = x; var a19: FlutterWorkmanager = x; var a20: BackgroundTaskHandler = x; var a21: TaskHandler = x; var a22: ForegroundTask = x; var a23: FlutterForegroundTask = x; var a24: ForegroundTaskOptions = x; var a25: ForegroundTaskEventAction = x; var a26: ServiceRequestAction = x; var a27: NotificationOptions = x; var a28: IOSNotificationOptions = x; var a29: AndroidNotificationOptions = x; var a30: BackgroundIsolateBinaryMessenger = x; var a31: IsolateNameServer = x; var a32: CallbackDispatcher = x; var a33: Worker = x; var a34: CoroutineWorker = x; var a35: WorkRequest = x; var a36: OneTimeWorkRequest = x; var a37: PeriodicWorkRequest = x; var a38: JobScheduler = x; var a39: BackgroundWorker = x; var a40: ScheduledTask = x; var a41: Timer = x; var a42: BackgroundFetchTask = x; var a43: HeadlessEvent = x; var a44: AndroidBackgroundService = x; var a45: IosBackgroundService = x; var a46: BackgroundServiceInstance = x; var a47: ServiceInstance = x; var a48: AppWork = x; var a49: workmanager = x; var a50: flutter_background_service = x; var a51: background_fetch = x; var a52: background = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Workmanager = x; var a1: BackgroundTask = x; var a2: FlutterBackgroundService = x; var a3: BackgroundService = x; var a4: AndroidService = x; var a5: BackgroundFetch = x; var a6: HeadlessTask = x; var a7: BackgroundFetchConfig = x; var a8: BackgroundFetchStatus = x; var a9: AndroidAlarmManager = x; var a10: AlarmManager = x; var a11: PeriodicTask = x; var a12: OneOffTask = x; var a13: ExistingWorkPolicy = x; var a14: NetworkType = x; var a15: Constraints = x; var a16: BackoffPolicy = x; var a17: OutOfQuotaPolicy = x; var a18: WorkManager = x; var a19: FlutterWorkmanager = x; var a20: BackgroundTaskHandler = x; var a21: TaskHandler = x; var a22: ForegroundTask = x; var a23: FlutterForegroundTask = x; var a24: ForegroundTaskOptions = x; var a25: ForegroundTaskEventAction = x; var a26: ServiceRequestAction = x; var a27: NotificationOptions = x; var a28: IOSNotificationOptions = x; var a29: AndroidNotificationOptions = x; var a30: BackgroundIsolateBinaryMessenger = x; var a31: IsolateNameServer = x; var a32: CallbackDispatcher = x; var a33: Worker = x; var a34: CoroutineWorker = x; var a35: WorkRequest = x; var a36: OneTimeWorkRequest = x; var a37: PeriodicWorkRequest = x; var a38: JobScheduler = x; var a39: BackgroundWorker = x; var a40: ScheduledTask = x; var a41: Timer = x; var a42: BackgroundFetchTask = x; var a43: HeadlessEvent = x; var a44: AndroidBackgroundService = x; var a45: IosBackgroundService = x; var a46: BackgroundServiceInstance = x; var a47: ServiceInstance = x; var a48: AppWork = x; var a49: workmanager = x; var a50: flutter_background_service = x; var a51: background_fetch = x; var a52: background = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "Workmanager", "var", "BackgroundTask", "var", "var", "true"),
            keywords("var a: Workmanager = f; var b: BackgroundTask = c; var c: AppWork = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: Workmanager = f; var b: BackgroundTask = c; var c: AppWork = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "WorkManager", "null", "val", "Worker", "null", "val", "CoroutineWorker", "null", "val", "WorkRequest", "null", "val", "OneTimeWorkRequest", "null", "val", "PeriodicWorkRequest", "null", "val", "ListenableWorker", "null", "val", "WorkInfo", "null", "val", "Constraints", "null", "val", "BackoffPolicy", "null", "val", "JobScheduler", "null", "val", "RxWorker", "null", "val", "WorkerFactory", "null", "val", "WorkerParameters", "null", "val", "WorkQuery", "null", "val", "ExistingWorkPolicy", "null", "val", "ExistingPeriodicWorkPolicy", "null", "val", "NetworkType", "null", "val", "OutOfQuotaPolicy", "null", "val", "OneTimeWorkRequestBuilder", "null", "val", "PeriodicWorkRequestBuilder", "null", "val", "WorkContinuation", "null", "val", "Operation", "null", "val", "ForegroundInfo", "null", "val", "SystemForegroundService", "null", "val", "WorkManagerTestInitHelper", "null", "val", "TestDriver", "null", "val", "TestListenableWorkerBuilder", "null", "val", "DelegatingWorkerFactory", "null", "val", "InputMerger", "null", "val", "ArrayCreatingInputMerger", "null", "val", "OverwritingInputMerger", "null", "val", "ConfigurationProvider", "null", "val", "WorkManagerImpl", "null", "val", "AlarmManager", "null", "val", "AlarmClockInfo", "null", "val", "JobInfo", "null", "val", "JobService", "null", "val", "JobParameters", "null", "val", "JobWorkItem", "null", "val", "PersistableBundle", "null", "val", "TriggerContentUri", "null", "val", "ScheduledExecutorService", "null", "val", "ScheduledThreadPoolExecutor", "null", "val", "ScheduledFuture", "null", "val", "Timer", "null", "val", "TimerTask", "null", "val", "Scheduler", "null", "val", "Job", "null", "val", "JobDetail", "null", "val", "Trigger", "null", "val", "CronTrigger", "null", "val", "SimpleTrigger", "null", "val", "JobBuilder", "null", "val", "TriggerBuilder", "null", "val", "CronScheduleBuilder", "null", "val", "ScheduleBuilder", "null", "val", "JobKey", "null", "val", "TriggerKey", "null", "val", "SchedulerFactory", "null", "val", "StdSchedulerFactory", "null", "val", "JobExecutionContext", "null", "val", "JobDataMap", "null", "val", "DisallowConcurrentExecution", "null", "val", "PersistJobDataAfterExecution", "null", "val", "TaskScheduler", "null", "val", "ThreadPoolTaskScheduler", "null", "val", "TaskExecutor", "null", "val", "ThreadPoolTaskExecutor", "null", "val", "ScheduledTask", "null", "val", "CronTask", "null", "val", "PeriodicTrigger", "null", "val", "AsyncTaskExecutor", "null", "val", "SyncTaskExecutor", "null", "val", "SimpleAsyncTaskExecutor", "null", "val", "BackgroundTask", "null", "val", "BackgroundService", "null", "val", "BackgroundWorker", "null", "val", "ForegroundService", "null", "val", "JobIntentService", "null", "val", "IntentService", "null", "val", "BroadcastReceiver", "null", "val", "PendingIntent", "null", "val", "Data", "null", "val", "Configuration", "null", "val", "State", "null", "val", "Result", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: WorkManager = null; val a1: Worker = null; val a2: CoroutineWorker = null; val a3: WorkRequest = null; val a4: OneTimeWorkRequest = null; val a5: PeriodicWorkRequest = null; val a6: ListenableWorker = null; val a7: WorkInfo = null; val a8: Constraints = null; val a9: BackoffPolicy = null; val a10: JobScheduler = null; val a11: RxWorker = null; val a12: WorkerFactory = null; val a13: WorkerParameters = null; val a14: WorkQuery = null; val a15: ExistingWorkPolicy = null; val a16: ExistingPeriodicWorkPolicy = null; val a17: NetworkType = null; val a18: OutOfQuotaPolicy = null; val a19: OneTimeWorkRequestBuilder = null; val a20: PeriodicWorkRequestBuilder = null; val a21: WorkContinuation = null; val a22: Operation = null; val a23: ForegroundInfo = null; val a24: SystemForegroundService = null; val a25: WorkManagerTestInitHelper = null; val a26: TestDriver = null; val a27: TestListenableWorkerBuilder = null; val a28: DelegatingWorkerFactory = null; val a29: InputMerger = null; val a30: ArrayCreatingInputMerger = null; val a31: OverwritingInputMerger = null; val a32: ConfigurationProvider = null; val a33: WorkManagerImpl = null; val a34: AlarmManager = null; val a35: AlarmClockInfo = null; val a36: JobInfo = null; val a37: JobService = null; val a38: JobParameters = null; val a39: JobWorkItem = null; val a40: PersistableBundle = null; val a41: TriggerContentUri = null; val a42: ScheduledExecutorService = null; val a43: ScheduledThreadPoolExecutor = null; val a44: ScheduledFuture = null; val a45: Timer = null; val a46: TimerTask = null; val a47: Scheduler = null; val a48: Job = null; val a49: JobDetail = null; val a50: Trigger = null; val a51: CronTrigger = null; val a52: SimpleTrigger = null; val a53: JobBuilder = null; val a54: TriggerBuilder = null; val a55: CronScheduleBuilder = null; val a56: ScheduleBuilder = null; val a57: JobKey = null; val a58: TriggerKey = null; val a59: SchedulerFactory = null; val a60: StdSchedulerFactory = null; val a61: JobExecutionContext = null; val a62: JobDataMap = null; val a63: DisallowConcurrentExecution = null; val a64: PersistJobDataAfterExecution = null; val a65: TaskScheduler = null; val a66: ThreadPoolTaskScheduler = null; val a67: TaskExecutor = null; val a68: ThreadPoolTaskExecutor = null; val a69: ScheduledTask = null; val a70: CronTask = null; val a71: PeriodicTrigger = null; val a72: AsyncTaskExecutor = null; val a73: SyncTaskExecutor = null; val a74: SimpleAsyncTaskExecutor = null; val a75: BackgroundTask = null; val a76: BackgroundService = null; val a77: BackgroundWorker = null; val a78: ForegroundService = null; val a79: JobIntentService = null; val a80: IntentService = null; val a81: BroadcastReceiver = null; val a82: PendingIntent = null; val a83: Data = null; val a84: Configuration = null; val a85: State = null; val a86: Result = null; val a87: AppWork = null; val a88: android = null; val a89: androidx = null; val a90: work = null; val a91: background = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WorkManager = null; val a1: Worker = null; val a2: CoroutineWorker = null; val a3: WorkRequest = null; val a4: OneTimeWorkRequest = null; val a5: PeriodicWorkRequest = null; val a6: ListenableWorker = null; val a7: WorkInfo = null; val a8: Constraints = null; val a9: BackoffPolicy = null; val a10: JobScheduler = null; val a11: RxWorker = null; val a12: WorkerFactory = null; val a13: WorkerParameters = null; val a14: WorkQuery = null; val a15: ExistingWorkPolicy = null; val a16: ExistingPeriodicWorkPolicy = null; val a17: NetworkType = null; val a18: OutOfQuotaPolicy = null; val a19: OneTimeWorkRequestBuilder = null; val a20: PeriodicWorkRequestBuilder = null; val a21: WorkContinuation = null; val a22: Operation = null; val a23: ForegroundInfo = null; val a24: SystemForegroundService = null; val a25: WorkManagerTestInitHelper = null; val a26: TestDriver = null; val a27: TestListenableWorkerBuilder = null; val a28: DelegatingWorkerFactory = null; val a29: InputMerger = null; val a30: ArrayCreatingInputMerger = null; val a31: OverwritingInputMerger = null; val a32: ConfigurationProvider = null; val a33: WorkManagerImpl = null; val a34: AlarmManager = null; val a35: AlarmClockInfo = null; val a36: JobInfo = null; val a37: JobService = null; val a38: JobParameters = null; val a39: JobWorkItem = null; val a40: PersistableBundle = null; val a41: TriggerContentUri = null; val a42: ScheduledExecutorService = null; val a43: ScheduledThreadPoolExecutor = null; val a44: ScheduledFuture = null; val a45: Timer = null; val a46: TimerTask = null; val a47: Scheduler = null; val a48: Job = null; val a49: JobDetail = null; val a50: Trigger = null; val a51: CronTrigger = null; val a52: SimpleTrigger = null; val a53: JobBuilder = null; val a54: TriggerBuilder = null; val a55: CronScheduleBuilder = null; val a56: ScheduleBuilder = null; val a57: JobKey = null; val a58: TriggerKey = null; val a59: SchedulerFactory = null; val a60: StdSchedulerFactory = null; val a61: JobExecutionContext = null; val a62: JobDataMap = null; val a63: DisallowConcurrentExecution = null; val a64: PersistJobDataAfterExecution = null; val a65: TaskScheduler = null; val a66: ThreadPoolTaskScheduler = null; val a67: TaskExecutor = null; val a68: ThreadPoolTaskExecutor = null; val a69: ScheduledTask = null; val a70: CronTask = null; val a71: PeriodicTrigger = null; val a72: AsyncTaskExecutor = null; val a73: SyncTaskExecutor = null; val a74: SimpleAsyncTaskExecutor = null; val a75: BackgroundTask = null; val a76: BackgroundService = null; val a77: BackgroundWorker = null; val a78: ForegroundService = null; val a79: JobIntentService = null; val a80: IntentService = null; val a81: BroadcastReceiver = null; val a82: PendingIntent = null; val a83: Data = null; val a84: Configuration = null; val a85: State = null; val a86: Result = null; val a87: AppWork = null; val a88: android = null; val a89: androidx = null; val a90: work = null; val a91: background = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "WorkManager", "null", "val", "Worker", "null", "val", "true"),
            keywords("val a: WorkManager = null; val b: Worker = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: WorkManager = null; val b: Worker = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("BackgroundService", "null", "BackgroundWorker", "null", "IHostedService", "null", "HostedService", "null", "WorkerService", "null", "IWorker", "null", "IScheduler", "null", "IJob", "null", "JobDetail", "null", "ITrigger", "null", "TriggerBuilder", "null", "JobBuilder", "null", "CronTrigger", "null", "SimpleTrigger", "null", "Hangfire", "null", "BackgroundJob", "null", "BackgroundJobClient", "null", "RecurringJob", "null", "IBackgroundJobClient", "null", "IRecurringJobManager", "null", "BackgroundProcessingServer", "null", "JobActivator", "null", "IJobActivator", "null", "ApplicationTrigger", "null", "TimeTrigger", "null", "SystemTrigger", "null", "MaintenanceTrigger", "null", "BackgroundTaskBuilder", "null", "IBackgroundTask", "null", "BackgroundTaskRegistration", "null", "BackgroundTaskDeferral", "null", "BackgroundAccessStatus", "null", "BackgroundExecutionManager", "null", "DeviceUseTrigger", "null", "LocationTrigger", "null", "PushNotificationTrigger", "null", "ToastNotificationActionTrigger", "null", "SocketActivityTrigger", "null", "ControlChannelTrigger", "null", "BluetoothLEAdvertisementWatcherTrigger", "null", "GattCharacteristicNotificationTrigger", "null", "RfcommConnectionTrigger", "null", "SensorDataThresholdTrigger", "null", "SmartCardTrigger", "null", "StorageLibraryContentChangedTrigger", "null", "UserNotificationChangedTrigger", "null", "ActivitySensorTrigger", "null", "AppointmentStoreNotificationTrigger", "null", "ContactStoreNotificationTrigger", "null", "EmailStoreNotificationTrigger", "null", "PhoneCallHistoryStoreNotificationTrigger", "null", "UserDataAccountProviderTrigger", "null", "BackgroundTaskCancellationReason", "null", "BackgroundTaskCompletedEventArgs", "null", "BackgroundTaskProgressEventArgs", "null", "BackgroundTaskCanceledEventArgs", "null", "IHostedLifecycleService", "null", "BackgroundServiceExceptionBehavior", "null", "HostOptions", "null", "Timer", "null", "Worker", "null", "Scheduler", "null", "Job", "null", "Trigger", "null", "Quartz", "null", "BackgroundTask", "null", "ScheduledTask", "null", "CronJob", "null", "RecurringJobManager", "null", "BackgroundJobServer", "null", "JobStorage", "null", "null", "null", "Windows", "null", "null", "null", "bool", "true"),
            keywords("BackgroundService a0 = null; BackgroundWorker a1 = null; IHostedService a2 = null; HostedService a3 = null; WorkerService a4 = null; IWorker a5 = null; IScheduler a6 = null; IJob a7 = null; JobDetail a8 = null; ITrigger a9 = null; TriggerBuilder a10 = null; JobBuilder a11 = null; CronTrigger a12 = null; SimpleTrigger a13 = null; Hangfire a14 = null; BackgroundJob a15 = null; BackgroundJobClient a16 = null; RecurringJob a17 = null; IBackgroundJobClient a18 = null; IRecurringJobManager a19 = null; BackgroundProcessingServer a20 = null; JobActivator a21 = null; IJobActivator a22 = null; ApplicationTrigger a23 = null; TimeTrigger a24 = null; SystemTrigger a25 = null; MaintenanceTrigger a26 = null; BackgroundTaskBuilder a27 = null; IBackgroundTask a28 = null; BackgroundTaskRegistration a29 = null; BackgroundTaskDeferral a30 = null; BackgroundAccessStatus a31 = null; BackgroundExecutionManager a32 = null; DeviceUseTrigger a33 = null; LocationTrigger a34 = null; PushNotificationTrigger a35 = null; ToastNotificationActionTrigger a36 = null; SocketActivityTrigger a37 = null; ControlChannelTrigger a38 = null; BluetoothLEAdvertisementWatcherTrigger a39 = null; GattCharacteristicNotificationTrigger a40 = null; RfcommConnectionTrigger a41 = null; SensorDataThresholdTrigger a42 = null; SmartCardTrigger a43 = null; StorageLibraryContentChangedTrigger a44 = null; UserNotificationChangedTrigger a45 = null; ActivitySensorTrigger a46 = null; AppointmentStoreNotificationTrigger a47 = null; ContactStoreNotificationTrigger a48 = null; EmailStoreNotificationTrigger a49 = null; PhoneCallHistoryStoreNotificationTrigger a50 = null; UserDataAccountProviderTrigger a51 = null; BackgroundTaskCancellationReason a52 = null; BackgroundTaskCompletedEventArgs a53 = null; BackgroundTaskProgressEventArgs a54 = null; BackgroundTaskCanceledEventArgs a55 = null; IHostedLifecycleService a56 = null; BackgroundServiceExceptionBehavior a57 = null; HostOptions a58 = null; Timer a59 = null; Worker a60 = null; Scheduler a61 = null; Job a62 = null; Trigger a63 = null; Quartz a64 = null; BackgroundTask a65 = null; ScheduledTask a66 = null; CronJob a67 = null; RecurringJobManager a68 = null; BackgroundJobServer a69 = null; JobStorage a70 = null; AppWork a71 = null; Microsoft a72 = null; Windows a73 = null; Extensions a74 = null; Hosting a75 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("BackgroundService a0 = null; BackgroundWorker a1 = null; IHostedService a2 = null; HostedService a3 = null; WorkerService a4 = null; IWorker a5 = null; IScheduler a6 = null; IJob a7 = null; JobDetail a8 = null; ITrigger a9 = null; TriggerBuilder a10 = null; JobBuilder a11 = null; CronTrigger a12 = null; SimpleTrigger a13 = null; Hangfire a14 = null; BackgroundJob a15 = null; BackgroundJobClient a16 = null; RecurringJob a17 = null; IBackgroundJobClient a18 = null; IRecurringJobManager a19 = null; BackgroundProcessingServer a20 = null; JobActivator a21 = null; IJobActivator a22 = null; ApplicationTrigger a23 = null; TimeTrigger a24 = null; SystemTrigger a25 = null; MaintenanceTrigger a26 = null; BackgroundTaskBuilder a27 = null; IBackgroundTask a28 = null; BackgroundTaskRegistration a29 = null; BackgroundTaskDeferral a30 = null; BackgroundAccessStatus a31 = null; BackgroundExecutionManager a32 = null; DeviceUseTrigger a33 = null; LocationTrigger a34 = null; PushNotificationTrigger a35 = null; ToastNotificationActionTrigger a36 = null; SocketActivityTrigger a37 = null; ControlChannelTrigger a38 = null; BluetoothLEAdvertisementWatcherTrigger a39 = null; GattCharacteristicNotificationTrigger a40 = null; RfcommConnectionTrigger a41 = null; SensorDataThresholdTrigger a42 = null; SmartCardTrigger a43 = null; StorageLibraryContentChangedTrigger a44 = null; UserNotificationChangedTrigger a45 = null; ActivitySensorTrigger a46 = null; AppointmentStoreNotificationTrigger a47 = null; ContactStoreNotificationTrigger a48 = null; EmailStoreNotificationTrigger a49 = null; PhoneCallHistoryStoreNotificationTrigger a50 = null; UserDataAccountProviderTrigger a51 = null; BackgroundTaskCancellationReason a52 = null; BackgroundTaskCompletedEventArgs a53 = null; BackgroundTaskProgressEventArgs a54 = null; BackgroundTaskCanceledEventArgs a55 = null; IHostedLifecycleService a56 = null; BackgroundServiceExceptionBehavior a57 = null; HostOptions a58 = null; Timer a59 = null; Worker a60 = null; Scheduler a61 = null; Job a62 = null; Trigger a63 = null; Quartz a64 = null; BackgroundTask a65 = null; ScheduledTask a66 = null; CronJob a67 = null; RecurringJobManager a68 = null; BackgroundJobServer a69 = null; JobStorage a70 = null; AppWork a71 = null; Microsoft a72 = null; Windows a73 = null; Extensions a74 = null; Hosting a75 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("BackgroundService", "null", "BackgroundWorker", "null", "bool", "true"),
            keywords("BackgroundService a = null; BackgroundWorker b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("BackgroundService a = null; BackgroundWorker b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("WorkManager", "null", "Worker", "null", "CoroutineWorker", "null", "WorkRequest", "null", "OneTimeWorkRequest", "null", "PeriodicWorkRequest", "null", "ListenableWorker", "null", "WorkInfo", "null", "Constraints", "null", "BackoffPolicy", "null", "JobScheduler", "null", "RxWorker", "null", "WorkerFactory", "null", "WorkerParameters", "null", "WorkQuery", "null", "ExistingWorkPolicy", "null", "ExistingPeriodicWorkPolicy", "null", "NetworkType", "null", "OutOfQuotaPolicy", "null", "OneTimeWorkRequestBuilder", "null", "PeriodicWorkRequestBuilder", "null", "WorkContinuation", "null", "Operation", "null", "ForegroundInfo", "null", "SystemForegroundService", "null", "WorkManagerTestInitHelper", "null", "TestDriver", "null", "TestListenableWorkerBuilder", "null", "DelegatingWorkerFactory", "null", "InputMerger", "null", "ArrayCreatingInputMerger", "null", "OverwritingInputMerger", "null", "ConfigurationProvider", "null", "WorkManagerImpl", "null", "AlarmManager", "null", "AlarmClockInfo", "null", "JobInfo", "null", "JobService", "null", "JobParameters", "null", "JobWorkItem", "null", "PersistableBundle", "null", "TriggerContentUri", "null", "ScheduledExecutorService", "null", "ScheduledThreadPoolExecutor", "null", "ScheduledFuture", "null", "Timer", "null", "TimerTask", "null", "Scheduler", "null", "Job", "null", "JobDetail", "null", "Trigger", "null", "CronTrigger", "null", "SimpleTrigger", "null", "JobBuilder", "null", "TriggerBuilder", "null", "CronScheduleBuilder", "null", "ScheduleBuilder", "null", "JobKey", "null", "TriggerKey", "null", "SchedulerFactory", "null", "StdSchedulerFactory", "null", "JobExecutionContext", "null", "JobDataMap", "null", "DisallowConcurrentExecution", "null", "PersistJobDataAfterExecution", "null", "TaskScheduler", "null", "ThreadPoolTaskScheduler", "null", "TaskExecutor", "null", "ThreadPoolTaskExecutor", "null", "ScheduledTask", "null", "CronTask", "null", "PeriodicTrigger", "null", "AsyncTaskExecutor", "null", "SyncTaskExecutor", "null", "SimpleAsyncTaskExecutor", "null", "BackgroundTask", "null", "BackgroundService", "null", "BackgroundWorker", "null", "ForegroundService", "null", "JobIntentService", "null", "IntentService", "null", "BroadcastReceiver", "null", "PendingIntent", "null", "Data", "null", "Configuration", "null", "State", "null", "Result", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("WorkManager a0 = null; Worker a1 = null; CoroutineWorker a2 = null; WorkRequest a3 = null; OneTimeWorkRequest a4 = null; PeriodicWorkRequest a5 = null; ListenableWorker a6 = null; WorkInfo a7 = null; Constraints a8 = null; BackoffPolicy a9 = null; JobScheduler a10 = null; RxWorker a11 = null; WorkerFactory a12 = null; WorkerParameters a13 = null; WorkQuery a14 = null; ExistingWorkPolicy a15 = null; ExistingPeriodicWorkPolicy a16 = null; NetworkType a17 = null; OutOfQuotaPolicy a18 = null; OneTimeWorkRequestBuilder a19 = null; PeriodicWorkRequestBuilder a20 = null; WorkContinuation a21 = null; Operation a22 = null; ForegroundInfo a23 = null; SystemForegroundService a24 = null; WorkManagerTestInitHelper a25 = null; TestDriver a26 = null; TestListenableWorkerBuilder a27 = null; DelegatingWorkerFactory a28 = null; InputMerger a29 = null; ArrayCreatingInputMerger a30 = null; OverwritingInputMerger a31 = null; ConfigurationProvider a32 = null; WorkManagerImpl a33 = null; AlarmManager a34 = null; AlarmClockInfo a35 = null; JobInfo a36 = null; JobService a37 = null; JobParameters a38 = null; JobWorkItem a39 = null; PersistableBundle a40 = null; TriggerContentUri a41 = null; ScheduledExecutorService a42 = null; ScheduledThreadPoolExecutor a43 = null; ScheduledFuture a44 = null; Timer a45 = null; TimerTask a46 = null; Scheduler a47 = null; Job a48 = null; JobDetail a49 = null; Trigger a50 = null; CronTrigger a51 = null; SimpleTrigger a52 = null; JobBuilder a53 = null; TriggerBuilder a54 = null; CronScheduleBuilder a55 = null; ScheduleBuilder a56 = null; JobKey a57 = null; TriggerKey a58 = null; SchedulerFactory a59 = null; StdSchedulerFactory a60 = null; JobExecutionContext a61 = null; JobDataMap a62 = null; DisallowConcurrentExecution a63 = null; PersistJobDataAfterExecution a64 = null; TaskScheduler a65 = null; ThreadPoolTaskScheduler a66 = null; TaskExecutor a67 = null; ThreadPoolTaskExecutor a68 = null; ScheduledTask a69 = null; CronTask a70 = null; PeriodicTrigger a71 = null; AsyncTaskExecutor a72 = null; SyncTaskExecutor a73 = null; SimpleAsyncTaskExecutor a74 = null; BackgroundTask a75 = null; BackgroundService a76 = null; BackgroundWorker a77 = null; ForegroundService a78 = null; JobIntentService a79 = null; IntentService a80 = null; BroadcastReceiver a81 = null; PendingIntent a82 = null; Data a83 = null; Configuration a84 = null; State a85 = null; Result a86 = null; AppWork a87 = null; android a88 = null; androidx a89 = null; work a90 = null; background a91 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("WorkManager a0 = null; Worker a1 = null; CoroutineWorker a2 = null; WorkRequest a3 = null; OneTimeWorkRequest a4 = null; PeriodicWorkRequest a5 = null; ListenableWorker a6 = null; WorkInfo a7 = null; Constraints a8 = null; BackoffPolicy a9 = null; JobScheduler a10 = null; RxWorker a11 = null; WorkerFactory a12 = null; WorkerParameters a13 = null; WorkQuery a14 = null; ExistingWorkPolicy a15 = null; ExistingPeriodicWorkPolicy a16 = null; NetworkType a17 = null; OutOfQuotaPolicy a18 = null; OneTimeWorkRequestBuilder a19 = null; PeriodicWorkRequestBuilder a20 = null; WorkContinuation a21 = null; Operation a22 = null; ForegroundInfo a23 = null; SystemForegroundService a24 = null; WorkManagerTestInitHelper a25 = null; TestDriver a26 = null; TestListenableWorkerBuilder a27 = null; DelegatingWorkerFactory a28 = null; InputMerger a29 = null; ArrayCreatingInputMerger a30 = null; OverwritingInputMerger a31 = null; ConfigurationProvider a32 = null; WorkManagerImpl a33 = null; AlarmManager a34 = null; AlarmClockInfo a35 = null; JobInfo a36 = null; JobService a37 = null; JobParameters a38 = null; JobWorkItem a39 = null; PersistableBundle a40 = null; TriggerContentUri a41 = null; ScheduledExecutorService a42 = null; ScheduledThreadPoolExecutor a43 = null; ScheduledFuture a44 = null; Timer a45 = null; TimerTask a46 = null; Scheduler a47 = null; Job a48 = null; JobDetail a49 = null; Trigger a50 = null; CronTrigger a51 = null; SimpleTrigger a52 = null; JobBuilder a53 = null; TriggerBuilder a54 = null; CronScheduleBuilder a55 = null; ScheduleBuilder a56 = null; JobKey a57 = null; TriggerKey a58 = null; SchedulerFactory a59 = null; StdSchedulerFactory a60 = null; JobExecutionContext a61 = null; JobDataMap a62 = null; DisallowConcurrentExecution a63 = null; PersistJobDataAfterExecution a64 = null; TaskScheduler a65 = null; ThreadPoolTaskScheduler a66 = null; TaskExecutor a67 = null; ThreadPoolTaskExecutor a68 = null; ScheduledTask a69 = null; CronTask a70 = null; PeriodicTrigger a71 = null; AsyncTaskExecutor a72 = null; SyncTaskExecutor a73 = null; SimpleAsyncTaskExecutor a74 = null; BackgroundTask a75 = null; BackgroundService a76 = null; BackgroundWorker a77 = null; ForegroundService a78 = null; JobIntentService a79 = null; IntentService a80 = null; BroadcastReceiver a81 = null; PendingIntent a82 = null; Data a83 = null; Configuration a84 = null; State a85 = null; Result a86 = null; AppWork a87 = null; android a88 = null; androidx a89 = null; work a90 = null; background a91 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("WorkManager", "null", "Worker", "null", "def", "true"),
            keywords("WorkManager a = null; Worker b = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("WorkManager a = null; Worker b = null; def y = true", SyntaxLanguage.GROOVY)
        )
    }

    @Test
    fun work330ObjcHtmlPythonConfirm() {
        // v0.1.330 work audit: ObjC BGTaskScheduler and BGAppRefreshTask dye; HTML input and type dye as before, Python Celery stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("BGTaskScheduler", "nil", "BGTask", "nil", "BGAppRefreshTask", "nil", "BGProcessingTask", "nil", "BGTaskRequest", "nil", "BGAppRefreshTaskRequest", "nil", "BGProcessingTaskRequest", "nil", "UIApplicationBackgroundTaskIdentifier", "nil", "UIBackgroundTaskIdentifier", "nil", "WKRefreshBackgroundTask", "nil", "WKApplicationRefreshBackgroundTask", "nil", "WKSnapshotRefreshBackgroundTask", "nil", "WKURLSessionRefreshBackgroundTask", "nil", "WKWatchConnectivityRefreshBackgroundTask", "nil", "WKBackgroundRefreshTask", "nil", "NSOperationQueue", "nil", "NSOperation", "nil", "NSBlockOperation", "nil", "NSTimer", "nil", "BackgroundTask", "nil", "ProcessingTask", "nil", "AppRefreshTask", "nil", "BackgroundRefreshStatus", "nil", "UIBackgroundRefreshStatus", "nil", "URLSessionConfiguration", "nil", "BackgroundWorker", "nil", "TaskScheduler", "nil", "BGContinuedProcessingTask", "nil", "BGContinuedProcessingTaskRequest", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("BGTaskScheduler *a0 = nil; BGTask *a1 = nil; BGAppRefreshTask *a2 = nil; BGProcessingTask *a3 = nil; BGTaskRequest *a4 = nil; BGAppRefreshTaskRequest *a5 = nil; BGProcessingTaskRequest *a6 = nil; UIApplicationBackgroundTaskIdentifier *a7 = nil; UIBackgroundTaskIdentifier *a8 = nil; WKRefreshBackgroundTask *a9 = nil; WKApplicationRefreshBackgroundTask *a10 = nil; WKSnapshotRefreshBackgroundTask *a11 = nil; WKURLSessionRefreshBackgroundTask *a12 = nil; WKWatchConnectivityRefreshBackgroundTask *a13 = nil; WKBackgroundRefreshTask *a14 = nil; NSOperationQueue *a15 = nil; NSOperation *a16 = nil; NSBlockOperation *a17 = nil; NSTimer *a18 = nil; BackgroundTask *a19 = nil; ProcessingTask *a20 = nil; AppRefreshTask *a21 = nil; BackgroundRefreshStatus *a22 = nil; UIBackgroundRefreshStatus *a23 = nil; URLSessionConfiguration *a24 = nil; BackgroundWorker *a25 = nil; TaskScheduler *a26 = nil; BGContinuedProcessingTask *a27 = nil; BGContinuedProcessingTaskRequest *a28 = nil; AppWork *a29 = nil; BackgroundTasks *a30 = nil; UIKit *a31 = nil; background *a32 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("BGTaskScheduler *a0 = nil; BGTask *a1 = nil; BGAppRefreshTask *a2 = nil; BGProcessingTask *a3 = nil; BGTaskRequest *a4 = nil; BGAppRefreshTaskRequest *a5 = nil; BGProcessingTaskRequest *a6 = nil; UIApplicationBackgroundTaskIdentifier *a7 = nil; UIBackgroundTaskIdentifier *a8 = nil; WKRefreshBackgroundTask *a9 = nil; WKApplicationRefreshBackgroundTask *a10 = nil; WKSnapshotRefreshBackgroundTask *a11 = nil; WKURLSessionRefreshBackgroundTask *a12 = nil; WKWatchConnectivityRefreshBackgroundTask *a13 = nil; WKBackgroundRefreshTask *a14 = nil; NSOperationQueue *a15 = nil; NSOperation *a16 = nil; NSBlockOperation *a17 = nil; NSTimer *a18 = nil; BackgroundTask *a19 = nil; ProcessingTask *a20 = nil; AppRefreshTask *a21 = nil; BackgroundRefreshStatus *a22 = nil; UIBackgroundRefreshStatus *a23 = nil; URLSessionConfiguration *a24 = nil; BackgroundWorker *a25 = nil; TaskScheduler *a26 = nil; BGContinuedProcessingTask *a27 = nil; BGContinuedProcessingTaskRequest *a28 = nil; AppWork *a29 = nil; BackgroundTasks *a30 = nil; UIKit *a31 = nil; background *a32 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("BGTaskScheduler", "nil", "BGAppRefreshTask", "nil", "BOOL", "YES"),
            keywords("BGTaskScheduler *a = nil; BGAppRefreshTask *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("BGTaskScheduler *a = nil; BGAppRefreshTask *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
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
            keywords("a = Celery\nb = Worker\nc = BackgroundTask\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Celery\nb = Worker\nc = BackgroundTask\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = Celery\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Celery\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: Worker = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: Worker = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 330\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 330\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 330\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 330\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = Worker\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Worker\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 330; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 330; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 330\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 330\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 330\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 330\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 330; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 330; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 330; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 330; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("Worker true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("Worker true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("Worker true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("Worker true", SyntaxLanguage.PLAIN)
        )
    }
}
