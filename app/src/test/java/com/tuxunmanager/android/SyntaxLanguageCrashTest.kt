package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageCrashTest: crash-reporting audit tests in
 * v0.1.334 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageCrashTest {

    @Test
    fun crash334KotlinJavaJsSwift() {
        // v0.1.334 crash audit: Kotlin FirebaseCrashlytics and FirebaseAnalytics, Java FirebaseCrashlytics, JS Sentry and BrowserTracing dye, Swift Crashlytics and Analytics dye; Crash and Firebase stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "FirebaseCrashlytics", "val", "FirebaseAnalytics", "val", "FirebasePerformance", "val", "Crashlytics", "val", "Analytics", "val", "Sentry", "val", "SentryOptions", "val", "SentryEvent", "val", "SentryLevel", "val", "SentryAndroid", "val", "SentryAndroidOptions", "val", "SentryFragmentLifecycleCallbacks", "val", "SentryOkHttpInterceptor", "val", "SentryTimberTree", "val", "Breadcrumb", "val", "Scope", "val", "Hub", "val", "Bugsnag", "val", "BugsnagClient", "val", "OnErrorCallback", "val", "OnBreadcrumbCallback", "val", "AppCenter", "val", "Crashes", "val", "AppCenterLog", "val", "ErrorReport", "val", "ErrorAttachmentLog", "val", "CrashesListener", "val", "AbstractCrashesListener", "val", "ACRA", "val", "AcraCore", "val", "AcraHttpSender", "val", "AcraMailSender", "val", "AcraToast", "val", "ReportSender", "val", "ReportSenderFactory", "val", "CrashReportData", "val", "CrashReport", "val", "CrashHandler", "val", "CrashReporter", "val", "CrashListener", "val", "CrashInfo", "val", "UncaughtExceptionHandler", "val", "Instabug", "val", "InstabugLog", "val", "Embrace", "val", "Datadog", "val", "DatadogConfig", "val", "RumMonitor", "val", "NewRelic", "val", "Amplitude", "val", "AmplitudeClient", "val", "Mixpanel", "val", "MixpanelAPI", "val", "Segment", "val", "AnalyticsClient", "val", "GoogleAnalytics", "val", "Tracker", "val", "HitBuilders", "val", "Flurry", "val", "FlurryAgent", "val", "Countly", "val", "Matomo", "val", "MobclickAgent", "val", "UMConfigure", "val", "UMCrash", "val", "Bugly", "val", "UserStrategy", "val", "BuglyStrategy", "val", "SensorsData", "val", "SensorsDataAPI", "val", "SAConfigOptions", "val", "AppMetrica", "val", "YandexMetrica", "val", "Adjust", "val", "AdjustConfig", "val", "AdjustEvent", "val", "AnalyticsEvent", "val", "AnalyticsManager", "val", "AnalyticsTracker", "val", "EventTracker", "val", "ScreenTracker", "val", "Performance", "val", "Trace", "val", "HttpMetric", "val", "CustomKeysAndValues", "val", "LeakCanary", "val", "AppWatcher", "val", "Rollbar", "val", "RaygunClient", "val", "Airbrake", "val", "Honeybadger", "val", "LogRocket", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: FirebaseCrashlytics = x; val a1: FirebaseAnalytics = x; val a2: FirebasePerformance = x; val a3: Crashlytics = x; val a4: Analytics = x; val a5: Sentry = x; val a6: SentryOptions = x; val a7: SentryEvent = x; val a8: SentryLevel = x; val a9: SentryAndroid = x; val a10: SentryAndroidOptions = x; val a11: SentryFragmentLifecycleCallbacks = x; val a12: SentryOkHttpInterceptor = x; val a13: SentryTimberTree = x; val a14: Breadcrumb = x; val a15: Scope = x; val a16: Hub = x; val a17: Bugsnag = x; val a18: BugsnagClient = x; val a19: OnErrorCallback = x; val a20: OnBreadcrumbCallback = x; val a21: AppCenter = x; val a22: Crashes = x; val a23: AppCenterLog = x; val a24: ErrorReport = x; val a25: ErrorAttachmentLog = x; val a26: CrashesListener = x; val a27: AbstractCrashesListener = x; val a28: ACRA = x; val a29: AcraCore = x; val a30: AcraHttpSender = x; val a31: AcraMailSender = x; val a32: AcraToast = x; val a33: ReportSender = x; val a34: ReportSenderFactory = x; val a35: CrashReportData = x; val a36: CrashReport = x; val a37: CrashHandler = x; val a38: CrashReporter = x; val a39: CrashListener = x; val a40: CrashInfo = x; val a41: UncaughtExceptionHandler = x; val a42: Instabug = x; val a43: InstabugLog = x; val a44: Embrace = x; val a45: Datadog = x; val a46: DatadogConfig = x; val a47: RumMonitor = x; val a48: NewRelic = x; val a49: Amplitude = x; val a50: AmplitudeClient = x; val a51: Mixpanel = x; val a52: MixpanelAPI = x; val a53: Segment = x; val a54: AnalyticsClient = x; val a55: GoogleAnalytics = x; val a56: Tracker = x; val a57: HitBuilders = x; val a58: Flurry = x; val a59: FlurryAgent = x; val a60: Countly = x; val a61: Matomo = x; val a62: MobclickAgent = x; val a63: UMConfigure = x; val a64: UMCrash = x; val a65: Bugly = x; val a66: UserStrategy = x; val a67: BuglyStrategy = x; val a68: SensorsData = x; val a69: SensorsDataAPI = x; val a70: SAConfigOptions = x; val a71: AppMetrica = x; val a72: YandexMetrica = x; val a73: Adjust = x; val a74: AdjustConfig = x; val a75: AdjustEvent = x; val a76: AnalyticsEvent = x; val a77: AnalyticsManager = x; val a78: AnalyticsTracker = x; val a79: EventTracker = x; val a80: ScreenTracker = x; val a81: Performance = x; val a82: Trace = x; val a83: HttpMetric = x; val a84: CustomKeysAndValues = x; val a85: LeakCanary = x; val a86: AppWatcher = x; val a87: Rollbar = x; val a88: RaygunClient = x; val a89: Airbrake = x; val a90: Honeybadger = x; val a91: LogRocket = x; val a92: Crash = x; val a93: android = x; val a94: com = x; val a95: google = x; val a96: crashlytics = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: FirebaseCrashlytics = x; val a1: FirebaseAnalytics = x; val a2: FirebasePerformance = x; val a3: Crashlytics = x; val a4: Analytics = x; val a5: Sentry = x; val a6: SentryOptions = x; val a7: SentryEvent = x; val a8: SentryLevel = x; val a9: SentryAndroid = x; val a10: SentryAndroidOptions = x; val a11: SentryFragmentLifecycleCallbacks = x; val a12: SentryOkHttpInterceptor = x; val a13: SentryTimberTree = x; val a14: Breadcrumb = x; val a15: Scope = x; val a16: Hub = x; val a17: Bugsnag = x; val a18: BugsnagClient = x; val a19: OnErrorCallback = x; val a20: OnBreadcrumbCallback = x; val a21: AppCenter = x; val a22: Crashes = x; val a23: AppCenterLog = x; val a24: ErrorReport = x; val a25: ErrorAttachmentLog = x; val a26: CrashesListener = x; val a27: AbstractCrashesListener = x; val a28: ACRA = x; val a29: AcraCore = x; val a30: AcraHttpSender = x; val a31: AcraMailSender = x; val a32: AcraToast = x; val a33: ReportSender = x; val a34: ReportSenderFactory = x; val a35: CrashReportData = x; val a36: CrashReport = x; val a37: CrashHandler = x; val a38: CrashReporter = x; val a39: CrashListener = x; val a40: CrashInfo = x; val a41: UncaughtExceptionHandler = x; val a42: Instabug = x; val a43: InstabugLog = x; val a44: Embrace = x; val a45: Datadog = x; val a46: DatadogConfig = x; val a47: RumMonitor = x; val a48: NewRelic = x; val a49: Amplitude = x; val a50: AmplitudeClient = x; val a51: Mixpanel = x; val a52: MixpanelAPI = x; val a53: Segment = x; val a54: AnalyticsClient = x; val a55: GoogleAnalytics = x; val a56: Tracker = x; val a57: HitBuilders = x; val a58: Flurry = x; val a59: FlurryAgent = x; val a60: Countly = x; val a61: Matomo = x; val a62: MobclickAgent = x; val a63: UMConfigure = x; val a64: UMCrash = x; val a65: Bugly = x; val a66: UserStrategy = x; val a67: BuglyStrategy = x; val a68: SensorsData = x; val a69: SensorsDataAPI = x; val a70: SAConfigOptions = x; val a71: AppMetrica = x; val a72: YandexMetrica = x; val a73: Adjust = x; val a74: AdjustConfig = x; val a75: AdjustEvent = x; val a76: AnalyticsEvent = x; val a77: AnalyticsManager = x; val a78: AnalyticsTracker = x; val a79: EventTracker = x; val a80: ScreenTracker = x; val a81: Performance = x; val a82: Trace = x; val a83: HttpMetric = x; val a84: CustomKeysAndValues = x; val a85: LeakCanary = x; val a86: AppWatcher = x; val a87: Rollbar = x; val a88: RaygunClient = x; val a89: Airbrake = x; val a90: Honeybadger = x; val a91: LogRocket = x; val a92: Crash = x; val a93: android = x; val a94: com = x; val a95: google = x; val a96: crashlytics = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "FirebaseCrashlytics", "val", "FirebaseAnalytics", "val", "val", "Sentry", "val", "true"),
            keywords("val a: FirebaseCrashlytics = f; val b: FirebaseAnalytics = s; val c: Crash = v; val d: Sentry = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: FirebaseCrashlytics = f; val b: FirebaseAnalytics = s; val c: Crash = v; val d: Sentry = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("FirebaseCrashlytics", "null", "FirebaseAnalytics", "null", "FirebasePerformance", "null", "Crashlytics", "null", "Analytics", "null", "Sentry", "null", "SentryOptions", "null", "SentryEvent", "null", "SentryLevel", "null", "SentryAndroid", "null", "SentryAndroidOptions", "null", "SentryFragmentLifecycleCallbacks", "null", "SentryOkHttpInterceptor", "null", "SentryTimberTree", "null", "Breadcrumb", "null", "Scope", "null", "Hub", "null", "Bugsnag", "null", "BugsnagClient", "null", "OnErrorCallback", "null", "OnBreadcrumbCallback", "null", "AppCenter", "null", "Crashes", "null", "AppCenterLog", "null", "ErrorReport", "null", "ErrorAttachmentLog", "null", "CrashesListener", "null", "AbstractCrashesListener", "null", "ACRA", "null", "AcraCore", "null", "AcraHttpSender", "null", "AcraMailSender", "null", "AcraToast", "null", "ReportSender", "null", "ReportSenderFactory", "null", "CrashReportData", "null", "CrashReport", "null", "CrashHandler", "null", "CrashReporter", "null", "CrashListener", "null", "CrashInfo", "null", "UncaughtExceptionHandler", "null", "Instabug", "null", "InstabugLog", "null", "Embrace", "null", "Datadog", "null", "DatadogConfig", "null", "RumMonitor", "null", "NewRelic", "null", "Amplitude", "null", "AmplitudeClient", "null", "Mixpanel", "null", "MixpanelAPI", "null", "Segment", "null", "AnalyticsClient", "null", "GoogleAnalytics", "null", "Tracker", "null", "HitBuilders", "null", "Flurry", "null", "FlurryAgent", "null", "Countly", "null", "Matomo", "null", "MobclickAgent", "null", "UMConfigure", "null", "UMCrash", "null", "Bugly", "null", "UserStrategy", "null", "BuglyStrategy", "null", "SensorsData", "null", "SensorsDataAPI", "null", "SAConfigOptions", "null", "AppMetrica", "null", "YandexMetrica", "null", "Adjust", "null", "AdjustConfig", "null", "AdjustEvent", "null", "AnalyticsEvent", "null", "AnalyticsManager", "null", "AnalyticsTracker", "null", "EventTracker", "null", "ScreenTracker", "null", "Performance", "null", "Trace", "null", "HttpMetric", "null", "CustomKeysAndValues", "null", "LeakCanary", "null", "AppWatcher", "null", "Rollbar", "null", "RaygunClient", "null", "Airbrake", "null", "Honeybadger", "null", "LogRocket", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("FirebaseCrashlytics a0 = null; FirebaseAnalytics a1 = null; FirebasePerformance a2 = null; Crashlytics a3 = null; Analytics a4 = null; Sentry a5 = null; SentryOptions a6 = null; SentryEvent a7 = null; SentryLevel a8 = null; SentryAndroid a9 = null; SentryAndroidOptions a10 = null; SentryFragmentLifecycleCallbacks a11 = null; SentryOkHttpInterceptor a12 = null; SentryTimberTree a13 = null; Breadcrumb a14 = null; Scope a15 = null; Hub a16 = null; Bugsnag a17 = null; BugsnagClient a18 = null; OnErrorCallback a19 = null; OnBreadcrumbCallback a20 = null; AppCenter a21 = null; Crashes a22 = null; AppCenterLog a23 = null; ErrorReport a24 = null; ErrorAttachmentLog a25 = null; CrashesListener a26 = null; AbstractCrashesListener a27 = null; ACRA a28 = null; AcraCore a29 = null; AcraHttpSender a30 = null; AcraMailSender a31 = null; AcraToast a32 = null; ReportSender a33 = null; ReportSenderFactory a34 = null; CrashReportData a35 = null; CrashReport a36 = null; CrashHandler a37 = null; CrashReporter a38 = null; CrashListener a39 = null; CrashInfo a40 = null; UncaughtExceptionHandler a41 = null; Instabug a42 = null; InstabugLog a43 = null; Embrace a44 = null; Datadog a45 = null; DatadogConfig a46 = null; RumMonitor a47 = null; NewRelic a48 = null; Amplitude a49 = null; AmplitudeClient a50 = null; Mixpanel a51 = null; MixpanelAPI a52 = null; Segment a53 = null; AnalyticsClient a54 = null; GoogleAnalytics a55 = null; Tracker a56 = null; HitBuilders a57 = null; Flurry a58 = null; FlurryAgent a59 = null; Countly a60 = null; Matomo a61 = null; MobclickAgent a62 = null; UMConfigure a63 = null; UMCrash a64 = null; Bugly a65 = null; UserStrategy a66 = null; BuglyStrategy a67 = null; SensorsData a68 = null; SensorsDataAPI a69 = null; SAConfigOptions a70 = null; AppMetrica a71 = null; YandexMetrica a72 = null; Adjust a73 = null; AdjustConfig a74 = null; AdjustEvent a75 = null; AnalyticsEvent a76 = null; AnalyticsManager a77 = null; AnalyticsTracker a78 = null; EventTracker a79 = null; ScreenTracker a80 = null; Performance a81 = null; Trace a82 = null; HttpMetric a83 = null; CustomKeysAndValues a84 = null; LeakCanary a85 = null; AppWatcher a86 = null; Rollbar a87 = null; RaygunClient a88 = null; Airbrake a89 = null; Honeybadger a90 = null; LogRocket a91 = null; Crash a92 = null; android a93 = null; com a94 = null; google a95 = null; crashlytics a96 = null; analytics a97 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("FirebaseCrashlytics a0 = null; FirebaseAnalytics a1 = null; FirebasePerformance a2 = null; Crashlytics a3 = null; Analytics a4 = null; Sentry a5 = null; SentryOptions a6 = null; SentryEvent a7 = null; SentryLevel a8 = null; SentryAndroid a9 = null; SentryAndroidOptions a10 = null; SentryFragmentLifecycleCallbacks a11 = null; SentryOkHttpInterceptor a12 = null; SentryTimberTree a13 = null; Breadcrumb a14 = null; Scope a15 = null; Hub a16 = null; Bugsnag a17 = null; BugsnagClient a18 = null; OnErrorCallback a19 = null; OnBreadcrumbCallback a20 = null; AppCenter a21 = null; Crashes a22 = null; AppCenterLog a23 = null; ErrorReport a24 = null; ErrorAttachmentLog a25 = null; CrashesListener a26 = null; AbstractCrashesListener a27 = null; ACRA a28 = null; AcraCore a29 = null; AcraHttpSender a30 = null; AcraMailSender a31 = null; AcraToast a32 = null; ReportSender a33 = null; ReportSenderFactory a34 = null; CrashReportData a35 = null; CrashReport a36 = null; CrashHandler a37 = null; CrashReporter a38 = null; CrashListener a39 = null; CrashInfo a40 = null; UncaughtExceptionHandler a41 = null; Instabug a42 = null; InstabugLog a43 = null; Embrace a44 = null; Datadog a45 = null; DatadogConfig a46 = null; RumMonitor a47 = null; NewRelic a48 = null; Amplitude a49 = null; AmplitudeClient a50 = null; Mixpanel a51 = null; MixpanelAPI a52 = null; Segment a53 = null; AnalyticsClient a54 = null; GoogleAnalytics a55 = null; Tracker a56 = null; HitBuilders a57 = null; Flurry a58 = null; FlurryAgent a59 = null; Countly a60 = null; Matomo a61 = null; MobclickAgent a62 = null; UMConfigure a63 = null; UMCrash a64 = null; Bugly a65 = null; UserStrategy a66 = null; BuglyStrategy a67 = null; SensorsData a68 = null; SensorsDataAPI a69 = null; SAConfigOptions a70 = null; AppMetrica a71 = null; YandexMetrica a72 = null; Adjust a73 = null; AdjustConfig a74 = null; AdjustEvent a75 = null; AnalyticsEvent a76 = null; AnalyticsManager a77 = null; AnalyticsTracker a78 = null; EventTracker a79 = null; ScreenTracker a80 = null; Performance a81 = null; Trace a82 = null; HttpMetric a83 = null; CustomKeysAndValues a84 = null; LeakCanary a85 = null; AppWatcher a86 = null; Rollbar a87 = null; RaygunClient a88 = null; Airbrake a89 = null; Honeybadger a90 = null; LogRocket a91 = null; Crash a92 = null; android a93 = null; com a94 = null; google a95 = null; crashlytics a96 = null; analytics a97 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("FirebaseCrashlytics", "null", "FirebaseAnalytics", "null", "boolean", "true"),
            keywords("FirebaseCrashlytics a = null; FirebaseAnalytics b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("FirebaseCrashlytics a = null; FirebaseAnalytics b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "Sentry", "const", "SentryClient", "const", "BrowserClient", "const", "NodeClient", "const", "Hub", "const", "Scope", "const", "Breadcrumb", "const", "SentryEvent", "const", "EventHint", "const", "CaptureContext", "const", "BrowserTracing", "const", "Replay", "const", "ReplayIntegration", "const", "FeedbackIntegration", "const", "ProfilingIntegration", "const", "HttpContext", "const", "ExtraErrorData", "const", "CaptureConsole", "const", "Dedupe", "const", "LinkedErrors", "const", "RewriteFrames", "const", "GlobalHandlers", "const", "TryCatch", "const", "Breadcrumbs", "const", "InboundFilters", "const", "FunctionToString", "const", "OnUncaughtException", "const", "OnUnhandledRejection", "const", "ContextLines", "const", "LocalVariables", "const", "RequestData", "const", "Bugsnag", "const", "Amplitude", "const", "Mixpanel", "const", "Segment", "const", "Analytics", "const", "AnalyticsBrowser", "const", "GoogleAnalytics", "const", "ReactGA", "const", "FirebaseAnalytics", "const", "FirebaseCrashlytics", "const", "Crashlytics", "const", "AppCenter", "const", "Crashes", "const", "Datadog", "const", "datadogRum", "const", "NewRelic", "const", "Rollbar", "const", "Airbrake", "const", "Honeybadger", "const", "LogRocket", "const", "FullStory", "const", "Hotjar", "const", "Clarity", "const", "Plausible", "const", "Matomo", "const", "Countly", "const", "Adjust", "const", "Instabug", "const", "Embrace", "const", "navigator", "const", "const", "const", "const", "const", "true"),
            keywords("const a0 = Sentry; const a1 = SentryClient; const a2 = BrowserClient; const a3 = NodeClient; const a4 = Hub; const a5 = Scope; const a6 = Breadcrumb; const a7 = SentryEvent; const a8 = EventHint; const a9 = CaptureContext; const a10 = BrowserTracing; const a11 = Replay; const a12 = ReplayIntegration; const a13 = FeedbackIntegration; const a14 = ProfilingIntegration; const a15 = HttpContext; const a16 = ExtraErrorData; const a17 = CaptureConsole; const a18 = Dedupe; const a19 = LinkedErrors; const a20 = RewriteFrames; const a21 = GlobalHandlers; const a22 = TryCatch; const a23 = Breadcrumbs; const a24 = InboundFilters; const a25 = FunctionToString; const a26 = OnUncaughtException; const a27 = OnUnhandledRejection; const a28 = ContextLines; const a29 = LocalVariables; const a30 = RequestData; const a31 = Bugsnag; const a32 = Amplitude; const a33 = Mixpanel; const a34 = Segment; const a35 = Analytics; const a36 = AnalyticsBrowser; const a37 = GoogleAnalytics; const a38 = ReactGA; const a39 = FirebaseAnalytics; const a40 = FirebaseCrashlytics; const a41 = Crashlytics; const a42 = AppCenter; const a43 = Crashes; const a44 = Datadog; const a45 = datadogRum; const a46 = NewRelic; const a47 = Rollbar; const a48 = Airbrake; const a49 = Honeybadger; const a50 = LogRocket; const a51 = FullStory; const a52 = Hotjar; const a53 = Clarity; const a54 = Plausible; const a55 = Matomo; const a56 = Countly; const a57 = Adjust; const a58 = Instabug; const a59 = Embrace; const a60 = navigator; const a61 = Crash; const a62 = sentry; const a63 = analytics; const a64 = crashlytics; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = Sentry; const a1 = SentryClient; const a2 = BrowserClient; const a3 = NodeClient; const a4 = Hub; const a5 = Scope; const a6 = Breadcrumb; const a7 = SentryEvent; const a8 = EventHint; const a9 = CaptureContext; const a10 = BrowserTracing; const a11 = Replay; const a12 = ReplayIntegration; const a13 = FeedbackIntegration; const a14 = ProfilingIntegration; const a15 = HttpContext; const a16 = ExtraErrorData; const a17 = CaptureConsole; const a18 = Dedupe; const a19 = LinkedErrors; const a20 = RewriteFrames; const a21 = GlobalHandlers; const a22 = TryCatch; const a23 = Breadcrumbs; const a24 = InboundFilters; const a25 = FunctionToString; const a26 = OnUncaughtException; const a27 = OnUnhandledRejection; const a28 = ContextLines; const a29 = LocalVariables; const a30 = RequestData; const a31 = Bugsnag; const a32 = Amplitude; const a33 = Mixpanel; const a34 = Segment; const a35 = Analytics; const a36 = AnalyticsBrowser; const a37 = GoogleAnalytics; const a38 = ReactGA; const a39 = FirebaseAnalytics; const a40 = FirebaseCrashlytics; const a41 = Crashlytics; const a42 = AppCenter; const a43 = Crashes; const a44 = Datadog; const a45 = datadogRum; const a46 = NewRelic; const a47 = Rollbar; const a48 = Airbrake; const a49 = Honeybadger; const a50 = LogRocket; const a51 = FullStory; const a52 = Hotjar; const a53 = Clarity; const a54 = Plausible; const a55 = Matomo; const a56 = Countly; const a57 = Adjust; const a58 = Instabug; const a59 = Embrace; const a60 = navigator; const a61 = Crash; const a62 = sentry; const a63 = analytics; const a64 = crashlytics; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "Sentry", "const", "BrowserTracing", "const", "navigator", "const", "true"),
            keywords("const a = Sentry; const n = BrowserTracing; const e = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a = Sentry; const n = BrowserTracing; const e = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "Sentry", "let", "SentryClient", "let", "BrowserClient", "let", "NodeClient", "let", "Hub", "let", "Scope", "let", "Breadcrumb", "let", "SentryEvent", "let", "EventHint", "let", "CaptureContext", "let", "BrowserTracing", "let", "Replay", "let", "ReplayIntegration", "let", "FeedbackIntegration", "let", "ProfilingIntegration", "let", "HttpContext", "let", "ExtraErrorData", "let", "CaptureConsole", "let", "Dedupe", "let", "LinkedErrors", "let", "RewriteFrames", "let", "GlobalHandlers", "let", "TryCatch", "let", "Breadcrumbs", "let", "InboundFilters", "let", "FunctionToString", "let", "OnUncaughtException", "let", "OnUnhandledRejection", "let", "ContextLines", "let", "LocalVariables", "let", "RequestData", "let", "Bugsnag", "let", "Amplitude", "let", "Mixpanel", "let", "Segment", "let", "Analytics", "let", "AnalyticsBrowser", "let", "GoogleAnalytics", "let", "ReactGA", "let", "FirebaseAnalytics", "let", "FirebaseCrashlytics", "let", "Crashlytics", "let", "AppCenter", "let", "Crashes", "let", "Datadog", "let", "datadogRum", "let", "NewRelic", "let", "Rollbar", "let", "Airbrake", "let", "Honeybadger", "let", "LogRocket", "let", "FullStory", "let", "Hotjar", "let", "Clarity", "let", "Plausible", "let", "Matomo", "let", "Countly", "let", "Adjust", "let", "Instabug", "let", "Embrace", "let", "navigator", "let", "let", "let", "let", "const", "boolean", "true"),
            keywords("let a0: Sentry = x; let a1: SentryClient = x; let a2: BrowserClient = x; let a3: NodeClient = x; let a4: Hub = x; let a5: Scope = x; let a6: Breadcrumb = x; let a7: SentryEvent = x; let a8: EventHint = x; let a9: CaptureContext = x; let a10: BrowserTracing = x; let a11: Replay = x; let a12: ReplayIntegration = x; let a13: FeedbackIntegration = x; let a14: ProfilingIntegration = x; let a15: HttpContext = x; let a16: ExtraErrorData = x; let a17: CaptureConsole = x; let a18: Dedupe = x; let a19: LinkedErrors = x; let a20: RewriteFrames = x; let a21: GlobalHandlers = x; let a22: TryCatch = x; let a23: Breadcrumbs = x; let a24: InboundFilters = x; let a25: FunctionToString = x; let a26: OnUncaughtException = x; let a27: OnUnhandledRejection = x; let a28: ContextLines = x; let a29: LocalVariables = x; let a30: RequestData = x; let a31: Bugsnag = x; let a32: Amplitude = x; let a33: Mixpanel = x; let a34: Segment = x; let a35: Analytics = x; let a36: AnalyticsBrowser = x; let a37: GoogleAnalytics = x; let a38: ReactGA = x; let a39: FirebaseAnalytics = x; let a40: FirebaseCrashlytics = x; let a41: Crashlytics = x; let a42: AppCenter = x; let a43: Crashes = x; let a44: Datadog = x; let a45: datadogRum = x; let a46: NewRelic = x; let a47: Rollbar = x; let a48: Airbrake = x; let a49: Honeybadger = x; let a50: LogRocket = x; let a51: FullStory = x; let a52: Hotjar = x; let a53: Clarity = x; let a54: Plausible = x; let a55: Matomo = x; let a56: Countly = x; let a57: Adjust = x; let a58: Instabug = x; let a59: Embrace = x; let a60: navigator = x; let a61: Crash = x; let a62: sentry = x; let a63: analytics = x; let a64: crashlytics = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: Sentry = x; let a1: SentryClient = x; let a2: BrowserClient = x; let a3: NodeClient = x; let a4: Hub = x; let a5: Scope = x; let a6: Breadcrumb = x; let a7: SentryEvent = x; let a8: EventHint = x; let a9: CaptureContext = x; let a10: BrowserTracing = x; let a11: Replay = x; let a12: ReplayIntegration = x; let a13: FeedbackIntegration = x; let a14: ProfilingIntegration = x; let a15: HttpContext = x; let a16: ExtraErrorData = x; let a17: CaptureConsole = x; let a18: Dedupe = x; let a19: LinkedErrors = x; let a20: RewriteFrames = x; let a21: GlobalHandlers = x; let a22: TryCatch = x; let a23: Breadcrumbs = x; let a24: InboundFilters = x; let a25: FunctionToString = x; let a26: OnUncaughtException = x; let a27: OnUnhandledRejection = x; let a28: ContextLines = x; let a29: LocalVariables = x; let a30: RequestData = x; let a31: Bugsnag = x; let a32: Amplitude = x; let a33: Mixpanel = x; let a34: Segment = x; let a35: Analytics = x; let a36: AnalyticsBrowser = x; let a37: GoogleAnalytics = x; let a38: ReactGA = x; let a39: FirebaseAnalytics = x; let a40: FirebaseCrashlytics = x; let a41: Crashlytics = x; let a42: AppCenter = x; let a43: Crashes = x; let a44: Datadog = x; let a45: datadogRum = x; let a46: NewRelic = x; let a47: Rollbar = x; let a48: Airbrake = x; let a49: Honeybadger = x; let a50: LogRocket = x; let a51: FullStory = x; let a52: Hotjar = x; let a53: Clarity = x; let a54: Plausible = x; let a55: Matomo = x; let a56: Countly = x; let a57: Adjust = x; let a58: Instabug = x; let a59: Embrace = x; let a60: navigator = x; let a61: Crash = x; let a62: sentry = x; let a63: analytics = x; let a64: crashlytics = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "Sentry", "const", "true"),
            keywords("let a: Sentry = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: Sentry = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "Crashlytics", "var", "Analytics", "var", "FirebaseCrashlytics", "var", "FirebaseAnalytics", "var", "FirebasePerformance", "var", "Sentry", "var", "SentrySDK", "var", "SentryOptions", "var", "SentryEvent", "var", "Breadcrumb", "var", "Scope", "var", "Hub", "var", "Bugsnag", "var", "BugsnagConfiguration", "var", "BugsnagBreadcrumb", "var", "BugsnagError", "var", "BugsnagSession", "var", "AppCenter", "var", "Crashes", "var", "ErrorReport", "var", "Instabug", "var", "Embrace", "var", "Datadog", "var", "RUMMonitor", "var", "Amplitude", "var", "Mixpanel", "var", "MixpanelInstance", "var", "Segment", "var", "GAI", "var", "GAITracker", "var", "Flurry", "var", "Countly", "var", "Matomo", "var", "Adjust", "var", "ADJConfig", "var", "ADJEvent", "var", "AppMetrica", "var", "AMAAppMetrica", "var", "NewRelic", "var", "NRLogger", "var", "Performance", "var", "Trace", "var", "HTTPMetric", "var", "MetricKit", "var", "MXMetricManager", "var", "MXMetricPayload", "var", "MXDiagnosticPayload", "var", "MXCrashDiagnostic", "var", "MXHangDiagnostic", "var", "MXCPUExceptionDiagnostic", "var", "MXDiskWriteExceptionDiagnostic", "var", "PLCrashReporter", "var", "PLCrashReport", "var", "KSCrash", "var", "KSCrashInstallation", "var", "CrashReporter", "var", "CrashReport", "var", "AnalyticsManager", "var", "AnalyticsTracker", "var", "EventTracker", "var", "Rollbar", "var", "Airbrake", "var", "Honeybadger", "var", "UIApplication", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: Crashlytics = x; var a1: Analytics = x; var a2: FirebaseCrashlytics = x; var a3: FirebaseAnalytics = x; var a4: FirebasePerformance = x; var a5: Sentry = x; var a6: SentrySDK = x; var a7: SentryOptions = x; var a8: SentryEvent = x; var a9: Breadcrumb = x; var a10: Scope = x; var a11: Hub = x; var a12: Bugsnag = x; var a13: BugsnagConfiguration = x; var a14: BugsnagBreadcrumb = x; var a15: BugsnagError = x; var a16: BugsnagSession = x; var a17: AppCenter = x; var a18: Crashes = x; var a19: ErrorReport = x; var a20: Instabug = x; var a21: Embrace = x; var a22: Datadog = x; var a23: RUMMonitor = x; var a24: Amplitude = x; var a25: Mixpanel = x; var a26: MixpanelInstance = x; var a27: Segment = x; var a28: GAI = x; var a29: GAITracker = x; var a30: Flurry = x; var a31: Countly = x; var a32: Matomo = x; var a33: Adjust = x; var a34: ADJConfig = x; var a35: ADJEvent = x; var a36: AppMetrica = x; var a37: AMAAppMetrica = x; var a38: NewRelic = x; var a39: NRLogger = x; var a40: Performance = x; var a41: Trace = x; var a42: HTTPMetric = x; var a43: MetricKit = x; var a44: MXMetricManager = x; var a45: MXMetricPayload = x; var a46: MXDiagnosticPayload = x; var a47: MXCrashDiagnostic = x; var a48: MXHangDiagnostic = x; var a49: MXCPUExceptionDiagnostic = x; var a50: MXDiskWriteExceptionDiagnostic = x; var a51: PLCrashReporter = x; var a52: PLCrashReport = x; var a53: KSCrash = x; var a54: KSCrashInstallation = x; var a55: CrashReporter = x; var a56: CrashReport = x; var a57: AnalyticsManager = x; var a58: AnalyticsTracker = x; var a59: EventTracker = x; var a60: Rollbar = x; var a61: Airbrake = x; var a62: Honeybadger = x; var a63: UIApplication = x; var a64: Crash = x; var a65: Firebase = x; var a66: SentrySwift = x; var a67: crashlytics = x; var a68: analytics = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Crashlytics = x; var a1: Analytics = x; var a2: FirebaseCrashlytics = x; var a3: FirebaseAnalytics = x; var a4: FirebasePerformance = x; var a5: Sentry = x; var a6: SentrySDK = x; var a7: SentryOptions = x; var a8: SentryEvent = x; var a9: Breadcrumb = x; var a10: Scope = x; var a11: Hub = x; var a12: Bugsnag = x; var a13: BugsnagConfiguration = x; var a14: BugsnagBreadcrumb = x; var a15: BugsnagError = x; var a16: BugsnagSession = x; var a17: AppCenter = x; var a18: Crashes = x; var a19: ErrorReport = x; var a20: Instabug = x; var a21: Embrace = x; var a22: Datadog = x; var a23: RUMMonitor = x; var a24: Amplitude = x; var a25: Mixpanel = x; var a26: MixpanelInstance = x; var a27: Segment = x; var a28: GAI = x; var a29: GAITracker = x; var a30: Flurry = x; var a31: Countly = x; var a32: Matomo = x; var a33: Adjust = x; var a34: ADJConfig = x; var a35: ADJEvent = x; var a36: AppMetrica = x; var a37: AMAAppMetrica = x; var a38: NewRelic = x; var a39: NRLogger = x; var a40: Performance = x; var a41: Trace = x; var a42: HTTPMetric = x; var a43: MetricKit = x; var a44: MXMetricManager = x; var a45: MXMetricPayload = x; var a46: MXDiagnosticPayload = x; var a47: MXCrashDiagnostic = x; var a48: MXHangDiagnostic = x; var a49: MXCPUExceptionDiagnostic = x; var a50: MXDiskWriteExceptionDiagnostic = x; var a51: PLCrashReporter = x; var a52: PLCrashReport = x; var a53: KSCrash = x; var a54: KSCrashInstallation = x; var a55: CrashReporter = x; var a56: CrashReport = x; var a57: AnalyticsManager = x; var a58: AnalyticsTracker = x; var a59: EventTracker = x; var a60: Rollbar = x; var a61: Airbrake = x; var a62: Honeybadger = x; var a63: UIApplication = x; var a64: Crash = x; var a65: Firebase = x; var a66: SentrySwift = x; var a67: crashlytics = x; var a68: analytics = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "Crashlytics", "var", "Analytics", "var", "var", "SentrySDK", "let", "true"),
            keywords("var a: Crashlytics = c; var b: Analytics = m; var c: Firebase = k; var d: SentrySDK = q; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: Crashlytics = c; var b: Analytics = m; var c: Firebase = k; var d: SentrySDK = q; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun crash334DartScalaCsGroovy() {
        // v0.1.334 crash audit: Dart FirebaseCrashlytics and FirebaseAnalytics, Scala FirebaseCrashlytics, C# AppCenter and Crashes, Groovy FirebaseCrashlytics dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "FirebaseCrashlytics", "var", "FirebaseAnalytics", "var", "FirebasePerformance", "var", "Crashlytics", "var", "Analytics", "var", "Sentry", "var", "SentryOptions", "var", "SentryEvent", "var", "Breadcrumb", "var", "Scope", "var", "Hub", "var", "SentryNavigatorObserver", "var", "SentryHttpClient", "var", "Bugsnag", "var", "AppCenter", "var", "Instabug", "var", "Amplitude", "var", "Mixpanel", "var", "Segment", "var", "Adjust", "var", "AdjustConfig", "var", "AdjustEvent", "var", "Countly", "var", "Matomo", "var", "Flurry", "var", "NewRelic", "var", "Datadog", "var", "DatadogSdk", "var", "FirebaseAnalyticsObserver", "var", "AnalyticsObserver", "var", "CrashReport", "var", "ErrorReport", "var", "FlutterErrorDetails", "var", "Catcher", "var", "CatcherOptions", "var", "CatcherLogger", "var", "ReportMode", "var", "DialogReportMode", "var", "PageReportMode", "var", "SilentReportMode", "var", "ConsoleHandler", "var", "HttpHandler", "var", "EmailManualHandler", "var", "AnalyticsManager", "var", "AnalyticsTracker", "var", "EventTracker", "var", "Rollbar", "var", "Honeybadger", "var", "LogRocket", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: FirebaseCrashlytics = x; var a1: FirebaseAnalytics = x; var a2: FirebasePerformance = x; var a3: Crashlytics = x; var a4: Analytics = x; var a5: Sentry = x; var a6: SentryOptions = x; var a7: SentryEvent = x; var a8: Breadcrumb = x; var a9: Scope = x; var a10: Hub = x; var a11: SentryNavigatorObserver = x; var a12: SentryHttpClient = x; var a13: Bugsnag = x; var a14: AppCenter = x; var a15: Instabug = x; var a16: Amplitude = x; var a17: Mixpanel = x; var a18: Segment = x; var a19: Adjust = x; var a20: AdjustConfig = x; var a21: AdjustEvent = x; var a22: Countly = x; var a23: Matomo = x; var a24: Flurry = x; var a25: NewRelic = x; var a26: Datadog = x; var a27: DatadogSdk = x; var a28: FirebaseAnalyticsObserver = x; var a29: AnalyticsObserver = x; var a30: CrashReport = x; var a31: ErrorReport = x; var a32: FlutterErrorDetails = x; var a33: Catcher = x; var a34: CatcherOptions = x; var a35: CatcherLogger = x; var a36: ReportMode = x; var a37: DialogReportMode = x; var a38: PageReportMode = x; var a39: SilentReportMode = x; var a40: ConsoleHandler = x; var a41: HttpHandler = x; var a42: EmailManualHandler = x; var a43: AnalyticsManager = x; var a44: AnalyticsTracker = x; var a45: EventTracker = x; var a46: Rollbar = x; var a47: Honeybadger = x; var a48: LogRocket = x; var a49: Crash = x; var a50: firebase_crashlytics = x; var a51: firebase_analytics = x; var a52: sentry = x; var a53: analytics = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: FirebaseCrashlytics = x; var a1: FirebaseAnalytics = x; var a2: FirebasePerformance = x; var a3: Crashlytics = x; var a4: Analytics = x; var a5: Sentry = x; var a6: SentryOptions = x; var a7: SentryEvent = x; var a8: Breadcrumb = x; var a9: Scope = x; var a10: Hub = x; var a11: SentryNavigatorObserver = x; var a12: SentryHttpClient = x; var a13: Bugsnag = x; var a14: AppCenter = x; var a15: Instabug = x; var a16: Amplitude = x; var a17: Mixpanel = x; var a18: Segment = x; var a19: Adjust = x; var a20: AdjustConfig = x; var a21: AdjustEvent = x; var a22: Countly = x; var a23: Matomo = x; var a24: Flurry = x; var a25: NewRelic = x; var a26: Datadog = x; var a27: DatadogSdk = x; var a28: FirebaseAnalyticsObserver = x; var a29: AnalyticsObserver = x; var a30: CrashReport = x; var a31: ErrorReport = x; var a32: FlutterErrorDetails = x; var a33: Catcher = x; var a34: CatcherOptions = x; var a35: CatcherLogger = x; var a36: ReportMode = x; var a37: DialogReportMode = x; var a38: PageReportMode = x; var a39: SilentReportMode = x; var a40: ConsoleHandler = x; var a41: HttpHandler = x; var a42: EmailManualHandler = x; var a43: AnalyticsManager = x; var a44: AnalyticsTracker = x; var a45: EventTracker = x; var a46: Rollbar = x; var a47: Honeybadger = x; var a48: LogRocket = x; var a49: Crash = x; var a50: firebase_crashlytics = x; var a51: firebase_analytics = x; var a52: sentry = x; var a53: analytics = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "FirebaseCrashlytics", "var", "FirebaseAnalytics", "var", "var", "true"),
            keywords("var a: FirebaseCrashlytics = f; var b: FirebaseAnalytics = c; var c: Crash = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: FirebaseCrashlytics = f; var b: FirebaseAnalytics = c; var c: Crash = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "FirebaseCrashlytics", "null", "val", "FirebaseAnalytics", "null", "val", "FirebasePerformance", "null", "val", "Crashlytics", "null", "val", "Analytics", "null", "val", "Sentry", "null", "val", "SentryOptions", "null", "val", "SentryEvent", "null", "val", "SentryLevel", "null", "val", "SentryAndroid", "null", "val", "SentryAndroidOptions", "null", "val", "SentryFragmentLifecycleCallbacks", "null", "val", "SentryOkHttpInterceptor", "null", "val", "SentryTimberTree", "null", "val", "Breadcrumb", "null", "val", "Scope", "null", "val", "Hub", "null", "val", "Bugsnag", "null", "val", "BugsnagClient", "null", "val", "OnErrorCallback", "null", "val", "OnBreadcrumbCallback", "null", "val", "AppCenter", "null", "val", "Crashes", "null", "val", "AppCenterLog", "null", "val", "ErrorReport", "null", "val", "ErrorAttachmentLog", "null", "val", "CrashesListener", "null", "val", "AbstractCrashesListener", "null", "val", "ACRA", "null", "val", "AcraCore", "null", "val", "AcraHttpSender", "null", "val", "AcraMailSender", "null", "val", "AcraToast", "null", "val", "ReportSender", "null", "val", "ReportSenderFactory", "null", "val", "CrashReportData", "null", "val", "CrashReport", "null", "val", "CrashHandler", "null", "val", "CrashReporter", "null", "val", "CrashListener", "null", "val", "CrashInfo", "null", "val", "UncaughtExceptionHandler", "null", "val", "Instabug", "null", "val", "InstabugLog", "null", "val", "Embrace", "null", "val", "Datadog", "null", "val", "DatadogConfig", "null", "val", "RumMonitor", "null", "val", "NewRelic", "null", "val", "Amplitude", "null", "val", "AmplitudeClient", "null", "val", "Mixpanel", "null", "val", "MixpanelAPI", "null", "val", "Segment", "null", "val", "AnalyticsClient", "null", "val", "GoogleAnalytics", "null", "val", "Tracker", "null", "val", "HitBuilders", "null", "val", "Flurry", "null", "val", "FlurryAgent", "null", "val", "Countly", "null", "val", "Matomo", "null", "val", "MobclickAgent", "null", "val", "UMConfigure", "null", "val", "UMCrash", "null", "val", "Bugly", "null", "val", "UserStrategy", "null", "val", "BuglyStrategy", "null", "val", "SensorsData", "null", "val", "SensorsDataAPI", "null", "val", "SAConfigOptions", "null", "val", "AppMetrica", "null", "val", "YandexMetrica", "null", "val", "Adjust", "null", "val", "AdjustConfig", "null", "val", "AdjustEvent", "null", "val", "AnalyticsEvent", "null", "val", "AnalyticsManager", "null", "val", "AnalyticsTracker", "null", "val", "EventTracker", "null", "val", "ScreenTracker", "null", "val", "Performance", "null", "val", "Trace", "null", "val", "HttpMetric", "null", "val", "CustomKeysAndValues", "null", "val", "LeakCanary", "null", "val", "AppWatcher", "null", "val", "Rollbar", "null", "val", "RaygunClient", "null", "val", "Airbrake", "null", "val", "Honeybadger", "null", "val", "LogRocket", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: FirebaseCrashlytics = null; val a1: FirebaseAnalytics = null; val a2: FirebasePerformance = null; val a3: Crashlytics = null; val a4: Analytics = null; val a5: Sentry = null; val a6: SentryOptions = null; val a7: SentryEvent = null; val a8: SentryLevel = null; val a9: SentryAndroid = null; val a10: SentryAndroidOptions = null; val a11: SentryFragmentLifecycleCallbacks = null; val a12: SentryOkHttpInterceptor = null; val a13: SentryTimberTree = null; val a14: Breadcrumb = null; val a15: Scope = null; val a16: Hub = null; val a17: Bugsnag = null; val a18: BugsnagClient = null; val a19: OnErrorCallback = null; val a20: OnBreadcrumbCallback = null; val a21: AppCenter = null; val a22: Crashes = null; val a23: AppCenterLog = null; val a24: ErrorReport = null; val a25: ErrorAttachmentLog = null; val a26: CrashesListener = null; val a27: AbstractCrashesListener = null; val a28: ACRA = null; val a29: AcraCore = null; val a30: AcraHttpSender = null; val a31: AcraMailSender = null; val a32: AcraToast = null; val a33: ReportSender = null; val a34: ReportSenderFactory = null; val a35: CrashReportData = null; val a36: CrashReport = null; val a37: CrashHandler = null; val a38: CrashReporter = null; val a39: CrashListener = null; val a40: CrashInfo = null; val a41: UncaughtExceptionHandler = null; val a42: Instabug = null; val a43: InstabugLog = null; val a44: Embrace = null; val a45: Datadog = null; val a46: DatadogConfig = null; val a47: RumMonitor = null; val a48: NewRelic = null; val a49: Amplitude = null; val a50: AmplitudeClient = null; val a51: Mixpanel = null; val a52: MixpanelAPI = null; val a53: Segment = null; val a54: AnalyticsClient = null; val a55: GoogleAnalytics = null; val a56: Tracker = null; val a57: HitBuilders = null; val a58: Flurry = null; val a59: FlurryAgent = null; val a60: Countly = null; val a61: Matomo = null; val a62: MobclickAgent = null; val a63: UMConfigure = null; val a64: UMCrash = null; val a65: Bugly = null; val a66: UserStrategy = null; val a67: BuglyStrategy = null; val a68: SensorsData = null; val a69: SensorsDataAPI = null; val a70: SAConfigOptions = null; val a71: AppMetrica = null; val a72: YandexMetrica = null; val a73: Adjust = null; val a74: AdjustConfig = null; val a75: AdjustEvent = null; val a76: AnalyticsEvent = null; val a77: AnalyticsManager = null; val a78: AnalyticsTracker = null; val a79: EventTracker = null; val a80: ScreenTracker = null; val a81: Performance = null; val a82: Trace = null; val a83: HttpMetric = null; val a84: CustomKeysAndValues = null; val a85: LeakCanary = null; val a86: AppWatcher = null; val a87: Rollbar = null; val a88: RaygunClient = null; val a89: Airbrake = null; val a90: Honeybadger = null; val a91: LogRocket = null; val a92: Crash = null; val a93: android = null; val a94: com = null; val a95: google = null; val a96: crashlytics = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: FirebaseCrashlytics = null; val a1: FirebaseAnalytics = null; val a2: FirebasePerformance = null; val a3: Crashlytics = null; val a4: Analytics = null; val a5: Sentry = null; val a6: SentryOptions = null; val a7: SentryEvent = null; val a8: SentryLevel = null; val a9: SentryAndroid = null; val a10: SentryAndroidOptions = null; val a11: SentryFragmentLifecycleCallbacks = null; val a12: SentryOkHttpInterceptor = null; val a13: SentryTimberTree = null; val a14: Breadcrumb = null; val a15: Scope = null; val a16: Hub = null; val a17: Bugsnag = null; val a18: BugsnagClient = null; val a19: OnErrorCallback = null; val a20: OnBreadcrumbCallback = null; val a21: AppCenter = null; val a22: Crashes = null; val a23: AppCenterLog = null; val a24: ErrorReport = null; val a25: ErrorAttachmentLog = null; val a26: CrashesListener = null; val a27: AbstractCrashesListener = null; val a28: ACRA = null; val a29: AcraCore = null; val a30: AcraHttpSender = null; val a31: AcraMailSender = null; val a32: AcraToast = null; val a33: ReportSender = null; val a34: ReportSenderFactory = null; val a35: CrashReportData = null; val a36: CrashReport = null; val a37: CrashHandler = null; val a38: CrashReporter = null; val a39: CrashListener = null; val a40: CrashInfo = null; val a41: UncaughtExceptionHandler = null; val a42: Instabug = null; val a43: InstabugLog = null; val a44: Embrace = null; val a45: Datadog = null; val a46: DatadogConfig = null; val a47: RumMonitor = null; val a48: NewRelic = null; val a49: Amplitude = null; val a50: AmplitudeClient = null; val a51: Mixpanel = null; val a52: MixpanelAPI = null; val a53: Segment = null; val a54: AnalyticsClient = null; val a55: GoogleAnalytics = null; val a56: Tracker = null; val a57: HitBuilders = null; val a58: Flurry = null; val a59: FlurryAgent = null; val a60: Countly = null; val a61: Matomo = null; val a62: MobclickAgent = null; val a63: UMConfigure = null; val a64: UMCrash = null; val a65: Bugly = null; val a66: UserStrategy = null; val a67: BuglyStrategy = null; val a68: SensorsData = null; val a69: SensorsDataAPI = null; val a70: SAConfigOptions = null; val a71: AppMetrica = null; val a72: YandexMetrica = null; val a73: Adjust = null; val a74: AdjustConfig = null; val a75: AdjustEvent = null; val a76: AnalyticsEvent = null; val a77: AnalyticsManager = null; val a78: AnalyticsTracker = null; val a79: EventTracker = null; val a80: ScreenTracker = null; val a81: Performance = null; val a82: Trace = null; val a83: HttpMetric = null; val a84: CustomKeysAndValues = null; val a85: LeakCanary = null; val a86: AppWatcher = null; val a87: Rollbar = null; val a88: RaygunClient = null; val a89: Airbrake = null; val a90: Honeybadger = null; val a91: LogRocket = null; val a92: Crash = null; val a93: android = null; val a94: com = null; val a95: google = null; val a96: crashlytics = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "FirebaseCrashlytics", "null", "val", "Sentry", "null", "val", "true"),
            keywords("val a: FirebaseCrashlytics = null; val b: Sentry = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: FirebaseCrashlytics = null; val b: Sentry = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("AppCenter", "null", "Crashes", "null", "Analytics", "null", "ErrorReport", "null", "ErrorAttachmentLog", "null", "AppCenterLog", "null", "SentrySdk", "null", "SentryOptions", "null", "SentryEvent", "null", "Breadcrumb", "null", "Scope", "null", "Hub", "null", "Bugsnag", "null", "Amplitude", "null", "Mixpanel", "null", "Segment", "null", "AnalyticsClient", "null", "GoogleAnalytics", "null", "Tracker", "null", "Flurry", "null", "Countly", "null", "Matomo", "null", "Adjust", "null", "AdjustConfig", "null", "AdjustEvent", "null", "AppMetrica", "null", "YandexMetrica", "null", "NewRelic", "null", "Datadog", "null", "Instabug", "null", "Embrace", "null", "FirebaseCrashlytics", "null", "FirebaseAnalytics", "null", "Crashlytics", "null", "CrashReport", "null", "CrashHandler", "null", "UnhandledExceptionEventArgs", "null", "FirstChanceExceptionEventArgs", "null", "ApplicationInsights", "null", "TelemetryClient", "null", "TelemetryConfiguration", "null", "ExceptionTelemetry", "null", "EventTelemetry", "null", "TraceTelemetry", "null", "MetricTelemetry", "null", "PageViewTelemetry", "null", "RequestTelemetry", "null", "DependencyTelemetry", "null", "AvailabilityTelemetry", "null", "HockeyClient", "null", "HockeyApp", "null", "RaygunClient", "null", "RaygunMessage", "null", "Rollbar", "null", "RollbarConfig", "null", "Airbrake", "null", "Honeybadger", "null", "AnalyticsManager", "null", "AnalyticsTracker", "null", "EventTracker", "null", "LogRocket", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("AppCenter a0 = null; Crashes a1 = null; Analytics a2 = null; ErrorReport a3 = null; ErrorAttachmentLog a4 = null; AppCenterLog a5 = null; SentrySdk a6 = null; SentryOptions a7 = null; SentryEvent a8 = null; Breadcrumb a9 = null; Scope a10 = null; Hub a11 = null; Bugsnag a12 = null; Amplitude a13 = null; Mixpanel a14 = null; Segment a15 = null; AnalyticsClient a16 = null; GoogleAnalytics a17 = null; Tracker a18 = null; Flurry a19 = null; Countly a20 = null; Matomo a21 = null; Adjust a22 = null; AdjustConfig a23 = null; AdjustEvent a24 = null; AppMetrica a25 = null; YandexMetrica a26 = null; NewRelic a27 = null; Datadog a28 = null; Instabug a29 = null; Embrace a30 = null; FirebaseCrashlytics a31 = null; FirebaseAnalytics a32 = null; Crashlytics a33 = null; CrashReport a34 = null; CrashHandler a35 = null; UnhandledExceptionEventArgs a36 = null; FirstChanceExceptionEventArgs a37 = null; ApplicationInsights a38 = null; TelemetryClient a39 = null; TelemetryConfiguration a40 = null; ExceptionTelemetry a41 = null; EventTelemetry a42 = null; TraceTelemetry a43 = null; MetricTelemetry a44 = null; PageViewTelemetry a45 = null; RequestTelemetry a46 = null; DependencyTelemetry a47 = null; AvailabilityTelemetry a48 = null; HockeyClient a49 = null; HockeyApp a50 = null; RaygunClient a51 = null; RaygunMessage a52 = null; Rollbar a53 = null; RollbarConfig a54 = null; Airbrake a55 = null; Honeybadger a56 = null; AnalyticsManager a57 = null; AnalyticsTracker a58 = null; EventTracker a59 = null; LogRocket a60 = null; Crash a61 = null; Microsoft a62 = null; AppCenterCrashes a63 = null; sentry a64 = null; analytics a65 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("AppCenter a0 = null; Crashes a1 = null; Analytics a2 = null; ErrorReport a3 = null; ErrorAttachmentLog a4 = null; AppCenterLog a5 = null; SentrySdk a6 = null; SentryOptions a7 = null; SentryEvent a8 = null; Breadcrumb a9 = null; Scope a10 = null; Hub a11 = null; Bugsnag a12 = null; Amplitude a13 = null; Mixpanel a14 = null; Segment a15 = null; AnalyticsClient a16 = null; GoogleAnalytics a17 = null; Tracker a18 = null; Flurry a19 = null; Countly a20 = null; Matomo a21 = null; Adjust a22 = null; AdjustConfig a23 = null; AdjustEvent a24 = null; AppMetrica a25 = null; YandexMetrica a26 = null; NewRelic a27 = null; Datadog a28 = null; Instabug a29 = null; Embrace a30 = null; FirebaseCrashlytics a31 = null; FirebaseAnalytics a32 = null; Crashlytics a33 = null; CrashReport a34 = null; CrashHandler a35 = null; UnhandledExceptionEventArgs a36 = null; FirstChanceExceptionEventArgs a37 = null; ApplicationInsights a38 = null; TelemetryClient a39 = null; TelemetryConfiguration a40 = null; ExceptionTelemetry a41 = null; EventTelemetry a42 = null; TraceTelemetry a43 = null; MetricTelemetry a44 = null; PageViewTelemetry a45 = null; RequestTelemetry a46 = null; DependencyTelemetry a47 = null; AvailabilityTelemetry a48 = null; HockeyClient a49 = null; HockeyApp a50 = null; RaygunClient a51 = null; RaygunMessage a52 = null; Rollbar a53 = null; RollbarConfig a54 = null; Airbrake a55 = null; Honeybadger a56 = null; AnalyticsManager a57 = null; AnalyticsTracker a58 = null; EventTracker a59 = null; LogRocket a60 = null; Crash a61 = null; Microsoft a62 = null; AppCenterCrashes a63 = null; sentry a64 = null; analytics a65 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("AppCenter", "null", "Crashes", "null", "bool", "true"),
            keywords("AppCenter a = null; Crashes b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("AppCenter a = null; Crashes b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("FirebaseCrashlytics", "null", "FirebaseAnalytics", "null", "FirebasePerformance", "null", "Crashlytics", "null", "Analytics", "null", "Sentry", "null", "SentryOptions", "null", "SentryEvent", "null", "SentryLevel", "null", "SentryAndroid", "null", "SentryAndroidOptions", "null", "SentryFragmentLifecycleCallbacks", "null", "SentryOkHttpInterceptor", "null", "SentryTimberTree", "null", "Breadcrumb", "null", "Scope", "null", "Hub", "null", "Bugsnag", "null", "BugsnagClient", "null", "OnErrorCallback", "null", "OnBreadcrumbCallback", "null", "AppCenter", "null", "Crashes", "null", "AppCenterLog", "null", "ErrorReport", "null", "ErrorAttachmentLog", "null", "CrashesListener", "null", "AbstractCrashesListener", "null", "ACRA", "null", "AcraCore", "null", "AcraHttpSender", "null", "AcraMailSender", "null", "AcraToast", "null", "ReportSender", "null", "ReportSenderFactory", "null", "CrashReportData", "null", "CrashReport", "null", "CrashHandler", "null", "CrashReporter", "null", "CrashListener", "null", "CrashInfo", "null", "UncaughtExceptionHandler", "null", "Instabug", "null", "InstabugLog", "null", "Embrace", "null", "Datadog", "null", "DatadogConfig", "null", "RumMonitor", "null", "NewRelic", "null", "Amplitude", "null", "AmplitudeClient", "null", "Mixpanel", "null", "MixpanelAPI", "null", "Segment", "null", "AnalyticsClient", "null", "GoogleAnalytics", "null", "Tracker", "null", "HitBuilders", "null", "Flurry", "null", "FlurryAgent", "null", "Countly", "null", "Matomo", "null", "MobclickAgent", "null", "UMConfigure", "null", "UMCrash", "null", "Bugly", "null", "UserStrategy", "null", "BuglyStrategy", "null", "SensorsData", "null", "SensorsDataAPI", "null", "SAConfigOptions", "null", "AppMetrica", "null", "YandexMetrica", "null", "Adjust", "null", "AdjustConfig", "null", "AdjustEvent", "null", "AnalyticsEvent", "null", "AnalyticsManager", "null", "AnalyticsTracker", "null", "EventTracker", "null", "ScreenTracker", "null", "Performance", "null", "Trace", "null", "HttpMetric", "null", "CustomKeysAndValues", "null", "LeakCanary", "null", "AppWatcher", "null", "Rollbar", "null", "RaygunClient", "null", "Airbrake", "null", "Honeybadger", "null", "LogRocket", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("FirebaseCrashlytics a0 = null; FirebaseAnalytics a1 = null; FirebasePerformance a2 = null; Crashlytics a3 = null; Analytics a4 = null; Sentry a5 = null; SentryOptions a6 = null; SentryEvent a7 = null; SentryLevel a8 = null; SentryAndroid a9 = null; SentryAndroidOptions a10 = null; SentryFragmentLifecycleCallbacks a11 = null; SentryOkHttpInterceptor a12 = null; SentryTimberTree a13 = null; Breadcrumb a14 = null; Scope a15 = null; Hub a16 = null; Bugsnag a17 = null; BugsnagClient a18 = null; OnErrorCallback a19 = null; OnBreadcrumbCallback a20 = null; AppCenter a21 = null; Crashes a22 = null; AppCenterLog a23 = null; ErrorReport a24 = null; ErrorAttachmentLog a25 = null; CrashesListener a26 = null; AbstractCrashesListener a27 = null; ACRA a28 = null; AcraCore a29 = null; AcraHttpSender a30 = null; AcraMailSender a31 = null; AcraToast a32 = null; ReportSender a33 = null; ReportSenderFactory a34 = null; CrashReportData a35 = null; CrashReport a36 = null; CrashHandler a37 = null; CrashReporter a38 = null; CrashListener a39 = null; CrashInfo a40 = null; UncaughtExceptionHandler a41 = null; Instabug a42 = null; InstabugLog a43 = null; Embrace a44 = null; Datadog a45 = null; DatadogConfig a46 = null; RumMonitor a47 = null; NewRelic a48 = null; Amplitude a49 = null; AmplitudeClient a50 = null; Mixpanel a51 = null; MixpanelAPI a52 = null; Segment a53 = null; AnalyticsClient a54 = null; GoogleAnalytics a55 = null; Tracker a56 = null; HitBuilders a57 = null; Flurry a58 = null; FlurryAgent a59 = null; Countly a60 = null; Matomo a61 = null; MobclickAgent a62 = null; UMConfigure a63 = null; UMCrash a64 = null; Bugly a65 = null; UserStrategy a66 = null; BuglyStrategy a67 = null; SensorsData a68 = null; SensorsDataAPI a69 = null; SAConfigOptions a70 = null; AppMetrica a71 = null; YandexMetrica a72 = null; Adjust a73 = null; AdjustConfig a74 = null; AdjustEvent a75 = null; AnalyticsEvent a76 = null; AnalyticsManager a77 = null; AnalyticsTracker a78 = null; EventTracker a79 = null; ScreenTracker a80 = null; Performance a81 = null; Trace a82 = null; HttpMetric a83 = null; CustomKeysAndValues a84 = null; LeakCanary a85 = null; AppWatcher a86 = null; Rollbar a87 = null; RaygunClient a88 = null; Airbrake a89 = null; Honeybadger a90 = null; LogRocket a91 = null; Crash a92 = null; android a93 = null; com a94 = null; google a95 = null; crashlytics a96 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("FirebaseCrashlytics a0 = null; FirebaseAnalytics a1 = null; FirebasePerformance a2 = null; Crashlytics a3 = null; Analytics a4 = null; Sentry a5 = null; SentryOptions a6 = null; SentryEvent a7 = null; SentryLevel a8 = null; SentryAndroid a9 = null; SentryAndroidOptions a10 = null; SentryFragmentLifecycleCallbacks a11 = null; SentryOkHttpInterceptor a12 = null; SentryTimberTree a13 = null; Breadcrumb a14 = null; Scope a15 = null; Hub a16 = null; Bugsnag a17 = null; BugsnagClient a18 = null; OnErrorCallback a19 = null; OnBreadcrumbCallback a20 = null; AppCenter a21 = null; Crashes a22 = null; AppCenterLog a23 = null; ErrorReport a24 = null; ErrorAttachmentLog a25 = null; CrashesListener a26 = null; AbstractCrashesListener a27 = null; ACRA a28 = null; AcraCore a29 = null; AcraHttpSender a30 = null; AcraMailSender a31 = null; AcraToast a32 = null; ReportSender a33 = null; ReportSenderFactory a34 = null; CrashReportData a35 = null; CrashReport a36 = null; CrashHandler a37 = null; CrashReporter a38 = null; CrashListener a39 = null; CrashInfo a40 = null; UncaughtExceptionHandler a41 = null; Instabug a42 = null; InstabugLog a43 = null; Embrace a44 = null; Datadog a45 = null; DatadogConfig a46 = null; RumMonitor a47 = null; NewRelic a48 = null; Amplitude a49 = null; AmplitudeClient a50 = null; Mixpanel a51 = null; MixpanelAPI a52 = null; Segment a53 = null; AnalyticsClient a54 = null; GoogleAnalytics a55 = null; Tracker a56 = null; HitBuilders a57 = null; Flurry a58 = null; FlurryAgent a59 = null; Countly a60 = null; Matomo a61 = null; MobclickAgent a62 = null; UMConfigure a63 = null; UMCrash a64 = null; Bugly a65 = null; UserStrategy a66 = null; BuglyStrategy a67 = null; SensorsData a68 = null; SensorsDataAPI a69 = null; SAConfigOptions a70 = null; AppMetrica a71 = null; YandexMetrica a72 = null; Adjust a73 = null; AdjustConfig a74 = null; AdjustEvent a75 = null; AnalyticsEvent a76 = null; AnalyticsManager a77 = null; AnalyticsTracker a78 = null; EventTracker a79 = null; ScreenTracker a80 = null; Performance a81 = null; Trace a82 = null; HttpMetric a83 = null; CustomKeysAndValues a84 = null; LeakCanary a85 = null; AppWatcher a86 = null; Rollbar a87 = null; RaygunClient a88 = null; Airbrake a89 = null; Honeybadger a90 = null; LogRocket a91 = null; Crash a92 = null; android a93 = null; com a94 = null; google a95 = null; crashlytics a96 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("FirebaseCrashlytics", "null", "Sentry", "null", "def", "true"),
            keywords("FirebaseCrashlytics a = null; Sentry b = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("FirebaseCrashlytics a = null; Sentry b = null; def y = true", SyntaxLanguage.GROOVY)
        )
    }

    @Test
    fun crash334ObjcHtmlPythonConfirm() {
        // v0.1.334 crash audit: ObjC FIRCrashlytics and FIRAnalytics dye; HTML input and type dye as before, Python Sentry stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("FIRCrashlytics", "nil", "FIRAnalytics", "nil", "FIRPerformance", "nil", "FIRTrace", "nil", "FIRHTTPMetric", "nil", "FIRApp", "nil", "Crashlytics", "nil", "Analytics", "nil", "Sentry", "nil", "SentrySDK", "nil", "SentryOptions", "nil", "SentryEvent", "nil", "SentryBreadcrumb", "nil", "SentryScope", "nil", "SentryHub", "nil", "Bugsnag", "nil", "BugsnagConfiguration", "nil", "BugsnagBreadcrumb", "nil", "BugsnagError", "nil", "AppCenter", "nil", "MSAppCenter", "nil", "MSCrashes", "nil", "MSAnalytics", "nil", "MSErrorReport", "nil", "Instabug", "nil", "Embrace", "nil", "Datadog", "nil", "Amplitude", "nil", "Mixpanel", "nil", "SEGAnalytics", "nil", "GAI", "nil", "GAITracker", "nil", "Flurry", "nil", "Countly", "nil", "Matomo", "nil", "Adjust", "nil", "ADJConfig", "nil", "ADJEvent", "nil", "AppMetrica", "nil", "AMAAppMetrica", "nil", "NewRelic", "nil", "MetricKit", "nil", "MXMetricManager", "nil", "MXMetricPayload", "nil", "MXDiagnosticPayload", "nil", "MXCrashDiagnostic", "nil", "PLCrashReporter", "nil", "PLCrashReport", "nil", "KSCrash", "nil", "CrashReporter", "nil", "CrashReport", "nil", "Rollbar", "nil", "Airbrake", "nil", "Honeybadger", "nil", "UIApplication", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("FIRCrashlytics *a0 = nil; FIRAnalytics *a1 = nil; FIRPerformance *a2 = nil; FIRTrace *a3 = nil; FIRHTTPMetric *a4 = nil; FIRApp *a5 = nil; Crashlytics *a6 = nil; Analytics *a7 = nil; Sentry *a8 = nil; SentrySDK *a9 = nil; SentryOptions *a10 = nil; SentryEvent *a11 = nil; SentryBreadcrumb *a12 = nil; SentryScope *a13 = nil; SentryHub *a14 = nil; Bugsnag *a15 = nil; BugsnagConfiguration *a16 = nil; BugsnagBreadcrumb *a17 = nil; BugsnagError *a18 = nil; AppCenter *a19 = nil; MSAppCenter *a20 = nil; MSCrashes *a21 = nil; MSAnalytics *a22 = nil; MSErrorReport *a23 = nil; Instabug *a24 = nil; Embrace *a25 = nil; Datadog *a26 = nil; Amplitude *a27 = nil; Mixpanel *a28 = nil; SEGAnalytics *a29 = nil; GAI *a30 = nil; GAITracker *a31 = nil; Flurry *a32 = nil; Countly *a33 = nil; Matomo *a34 = nil; Adjust *a35 = nil; ADJConfig *a36 = nil; ADJEvent *a37 = nil; AppMetrica *a38 = nil; AMAAppMetrica *a39 = nil; NewRelic *a40 = nil; MetricKit *a41 = nil; MXMetricManager *a42 = nil; MXMetricPayload *a43 = nil; MXDiagnosticPayload *a44 = nil; MXCrashDiagnostic *a45 = nil; PLCrashReporter *a46 = nil; PLCrashReport *a47 = nil; KSCrash *a48 = nil; CrashReporter *a49 = nil; CrashReport *a50 = nil; Rollbar *a51 = nil; Airbrake *a52 = nil; Honeybadger *a53 = nil; UIApplication *a54 = nil; Crash *a55 = nil; Firebase *a56 = nil; CrashlyticsKit *a57 = nil; crashlytics *a58 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("FIRCrashlytics *a0 = nil; FIRAnalytics *a1 = nil; FIRPerformance *a2 = nil; FIRTrace *a3 = nil; FIRHTTPMetric *a4 = nil; FIRApp *a5 = nil; Crashlytics *a6 = nil; Analytics *a7 = nil; Sentry *a8 = nil; SentrySDK *a9 = nil; SentryOptions *a10 = nil; SentryEvent *a11 = nil; SentryBreadcrumb *a12 = nil; SentryScope *a13 = nil; SentryHub *a14 = nil; Bugsnag *a15 = nil; BugsnagConfiguration *a16 = nil; BugsnagBreadcrumb *a17 = nil; BugsnagError *a18 = nil; AppCenter *a19 = nil; MSAppCenter *a20 = nil; MSCrashes *a21 = nil; MSAnalytics *a22 = nil; MSErrorReport *a23 = nil; Instabug *a24 = nil; Embrace *a25 = nil; Datadog *a26 = nil; Amplitude *a27 = nil; Mixpanel *a28 = nil; SEGAnalytics *a29 = nil; GAI *a30 = nil; GAITracker *a31 = nil; Flurry *a32 = nil; Countly *a33 = nil; Matomo *a34 = nil; Adjust *a35 = nil; ADJConfig *a36 = nil; ADJEvent *a37 = nil; AppMetrica *a38 = nil; AMAAppMetrica *a39 = nil; NewRelic *a40 = nil; MetricKit *a41 = nil; MXMetricManager *a42 = nil; MXMetricPayload *a43 = nil; MXDiagnosticPayload *a44 = nil; MXCrashDiagnostic *a45 = nil; PLCrashReporter *a46 = nil; PLCrashReport *a47 = nil; KSCrash *a48 = nil; CrashReporter *a49 = nil; CrashReport *a50 = nil; Rollbar *a51 = nil; Airbrake *a52 = nil; Honeybadger *a53 = nil; UIApplication *a54 = nil; Crash *a55 = nil; Firebase *a56 = nil; CrashlyticsKit *a57 = nil; crashlytics *a58 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("FIRCrashlytics", "nil", "FIRAnalytics", "nil", "BOOL", "YES"),
            keywords("FIRCrashlytics *a = nil; FIRAnalytics *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("FIRCrashlytics *a = nil; FIRAnalytics *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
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
            keywords("a = Sentry\nb = FirebaseCrashlytics\nc = Crash\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Sentry\nb = FirebaseCrashlytics\nc = Crash\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = Sentry\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Sentry\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: Sentry = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: Sentry = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 334\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 334\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 334\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 334\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = Sentry\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Sentry\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 334; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 334; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 334\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 334\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 334\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 334\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 334; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 334; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 334; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 334; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("FirebaseCrashlytics true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("FirebaseCrashlytics true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("FirebaseCrashlytics true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("FirebaseCrashlytics true", SyntaxLanguage.PLAIN)
        )
    }
}
