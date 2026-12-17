package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageFlagTest: remote-config audit tests in
 * v0.1.335 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageFlagTest {

    @Test
    fun flag335KotlinJavaJsSwift() {
        // v0.1.335 flag audit: Kotlin FirebaseRemoteConfig and RemoteConfig, Java FirebaseRemoteConfig, JS LaunchDarkly and LDClient dye, Swift RemoteConfig and RemoteConfigSettings dye; Flag and Firebase stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "FirebaseRemoteConfig", "val", "RemoteConfig", "val", "FirebaseRemoteConfigSettings", "val", "RemoteConfigSettings", "val", "ConfigUpdate", "val", "ConfigUpdateListener", "val", "FirebaseRemoteConfigException", "val", "FirebaseRemoteConfigFetchThrottledException", "val", "FirebaseRemoteConfigClientException", "val", "FirebaseRemoteConfigServerException", "val", "RemoteConfigComponent", "val", "FirebaseABTesting", "val", "ABTesting", "val", "Experiment", "val", "FeatureFlag", "val", "FeatureFlags", "val", "FeatureToggle", "val", "FeatureToggles", "val", "RemoteConfigManager", "val", "RemoteConfigService", "val", "RemoteConfigClient", "val", "RemoteConfigProvider", "val", "RemoteConfigValue", "val", "ConfigValue", "val", "LDClient", "val", "LDConfig", "val", "LDUser", "val", "LDContext", "val", "LDFlagValue", "val", "LaunchDarkly", "val", "SplitClient", "val", "SplitFactory", "val", "SplitFactoryBuilder", "val", "SplitConfig", "val", "SplitClientConfig", "val", "SplitTreatment", "val", "FlagsmithClient", "val", "Flagsmith", "val", "ConfigCatClient", "val", "ConfigCatPreferences", "val", "ConfigCatHooks", "val", "PollingMode", "val", "Statsig", "val", "StatsigOptions", "val", "StatsigUser", "val", "DynamicConfig", "val", "FeatureGate", "val", "OptimizelyClient", "val", "OptimizelyConfig", "val", "OptimizelyUserContext", "val", "OptimizelyDecision", "val", "OptimizelyFactory", "val", "GrowthBook", "val", "GrowthBookClient", "val", "Unleash", "val", "UnleashConfig", "val", "UnleashContext", "val", "FliptClient", "val", "OpenFeature", "val", "OpenFeatureAPI", "val", "EvaluationContext", "val", "FlagEvaluationOptions", "val", "FlagEvaluationDetails", "val", "PostHog", "val", "PostHogConfig", "val", "AmplitudeExperiment", "val", "ExperimentClient", "val", "ExperimentConfig", "val", "Variant", "val", "ABTest", "val", "ABTestManager", "val", "RemoteConfigFetcher", "val", "FeatureFlagManager", "val", "FeatureFlagClient", "val", "FeatureFlagService", "val", "ToggleManager", "val", "Gatekeeper", "val", "Scope", "val", "ConfigClient", "val", "RemoteConfigRepository", "val", "DevCycleClient", "val", "DevCycleOptions", "val", "DevCycleUser", "val", "EppoClient", "val", "Hypertune", "val", "VWO", "val", "ABSmartly", "val", "Kameleoon", "val", "Treatment", "val", "Gate", "val", "FeatureGateManager", "val", "RemoteConfigDataSource", "val", "val", "Config", "val", "val", "val", "val", "true"),
            keywords("val a0: FirebaseRemoteConfig = x; val a1: RemoteConfig = x; val a2: FirebaseRemoteConfigSettings = x; val a3: RemoteConfigSettings = x; val a4: ConfigUpdate = x; val a5: ConfigUpdateListener = x; val a6: FirebaseRemoteConfigException = x; val a7: FirebaseRemoteConfigFetchThrottledException = x; val a8: FirebaseRemoteConfigClientException = x; val a9: FirebaseRemoteConfigServerException = x; val a10: RemoteConfigComponent = x; val a11: FirebaseABTesting = x; val a12: ABTesting = x; val a13: Experiment = x; val a14: FeatureFlag = x; val a15: FeatureFlags = x; val a16: FeatureToggle = x; val a17: FeatureToggles = x; val a18: RemoteConfigManager = x; val a19: RemoteConfigService = x; val a20: RemoteConfigClient = x; val a21: RemoteConfigProvider = x; val a22: RemoteConfigValue = x; val a23: ConfigValue = x; val a24: LDClient = x; val a25: LDConfig = x; val a26: LDUser = x; val a27: LDContext = x; val a28: LDFlagValue = x; val a29: LaunchDarkly = x; val a30: SplitClient = x; val a31: SplitFactory = x; val a32: SplitFactoryBuilder = x; val a33: SplitConfig = x; val a34: SplitClientConfig = x; val a35: SplitTreatment = x; val a36: FlagsmithClient = x; val a37: Flagsmith = x; val a38: ConfigCatClient = x; val a39: ConfigCatPreferences = x; val a40: ConfigCatHooks = x; val a41: PollingMode = x; val a42: Statsig = x; val a43: StatsigOptions = x; val a44: StatsigUser = x; val a45: DynamicConfig = x; val a46: FeatureGate = x; val a47: OptimizelyClient = x; val a48: OptimizelyConfig = x; val a49: OptimizelyUserContext = x; val a50: OptimizelyDecision = x; val a51: OptimizelyFactory = x; val a52: GrowthBook = x; val a53: GrowthBookClient = x; val a54: Unleash = x; val a55: UnleashConfig = x; val a56: UnleashContext = x; val a57: FliptClient = x; val a58: OpenFeature = x; val a59: OpenFeatureAPI = x; val a60: EvaluationContext = x; val a61: FlagEvaluationOptions = x; val a62: FlagEvaluationDetails = x; val a63: PostHog = x; val a64: PostHogConfig = x; val a65: AmplitudeExperiment = x; val a66: ExperimentClient = x; val a67: ExperimentConfig = x; val a68: Variant = x; val a69: ABTest = x; val a70: ABTestManager = x; val a71: RemoteConfigFetcher = x; val a72: FeatureFlagManager = x; val a73: FeatureFlagClient = x; val a74: FeatureFlagService = x; val a75: ToggleManager = x; val a76: Gatekeeper = x; val a77: Scope = x; val a78: ConfigClient = x; val a79: RemoteConfigRepository = x; val a80: DevCycleClient = x; val a81: DevCycleOptions = x; val a82: DevCycleUser = x; val a83: EppoClient = x; val a84: Hypertune = x; val a85: VWO = x; val a86: ABSmartly = x; val a87: Kameleoon = x; val a88: Treatment = x; val a89: Gate = x; val a90: FeatureGateManager = x; val a91: RemoteConfigDataSource = x; val a92: Flag = x; val a93: Config = x; val a94: android = x; val a95: com = x; val a96: google = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: FirebaseRemoteConfig = x; val a1: RemoteConfig = x; val a2: FirebaseRemoteConfigSettings = x; val a3: RemoteConfigSettings = x; val a4: ConfigUpdate = x; val a5: ConfigUpdateListener = x; val a6: FirebaseRemoteConfigException = x; val a7: FirebaseRemoteConfigFetchThrottledException = x; val a8: FirebaseRemoteConfigClientException = x; val a9: FirebaseRemoteConfigServerException = x; val a10: RemoteConfigComponent = x; val a11: FirebaseABTesting = x; val a12: ABTesting = x; val a13: Experiment = x; val a14: FeatureFlag = x; val a15: FeatureFlags = x; val a16: FeatureToggle = x; val a17: FeatureToggles = x; val a18: RemoteConfigManager = x; val a19: RemoteConfigService = x; val a20: RemoteConfigClient = x; val a21: RemoteConfigProvider = x; val a22: RemoteConfigValue = x; val a23: ConfigValue = x; val a24: LDClient = x; val a25: LDConfig = x; val a26: LDUser = x; val a27: LDContext = x; val a28: LDFlagValue = x; val a29: LaunchDarkly = x; val a30: SplitClient = x; val a31: SplitFactory = x; val a32: SplitFactoryBuilder = x; val a33: SplitConfig = x; val a34: SplitClientConfig = x; val a35: SplitTreatment = x; val a36: FlagsmithClient = x; val a37: Flagsmith = x; val a38: ConfigCatClient = x; val a39: ConfigCatPreferences = x; val a40: ConfigCatHooks = x; val a41: PollingMode = x; val a42: Statsig = x; val a43: StatsigOptions = x; val a44: StatsigUser = x; val a45: DynamicConfig = x; val a46: FeatureGate = x; val a47: OptimizelyClient = x; val a48: OptimizelyConfig = x; val a49: OptimizelyUserContext = x; val a50: OptimizelyDecision = x; val a51: OptimizelyFactory = x; val a52: GrowthBook = x; val a53: GrowthBookClient = x; val a54: Unleash = x; val a55: UnleashConfig = x; val a56: UnleashContext = x; val a57: FliptClient = x; val a58: OpenFeature = x; val a59: OpenFeatureAPI = x; val a60: EvaluationContext = x; val a61: FlagEvaluationOptions = x; val a62: FlagEvaluationDetails = x; val a63: PostHog = x; val a64: PostHogConfig = x; val a65: AmplitudeExperiment = x; val a66: ExperimentClient = x; val a67: ExperimentConfig = x; val a68: Variant = x; val a69: ABTest = x; val a70: ABTestManager = x; val a71: RemoteConfigFetcher = x; val a72: FeatureFlagManager = x; val a73: FeatureFlagClient = x; val a74: FeatureFlagService = x; val a75: ToggleManager = x; val a76: Gatekeeper = x; val a77: Scope = x; val a78: ConfigClient = x; val a79: RemoteConfigRepository = x; val a80: DevCycleClient = x; val a81: DevCycleOptions = x; val a82: DevCycleUser = x; val a83: EppoClient = x; val a84: Hypertune = x; val a85: VWO = x; val a86: ABSmartly = x; val a87: Kameleoon = x; val a88: Treatment = x; val a89: Gate = x; val a90: FeatureGateManager = x; val a91: RemoteConfigDataSource = x; val a92: Flag = x; val a93: Config = x; val a94: android = x; val a95: com = x; val a96: google = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "FirebaseRemoteConfig", "val", "RemoteConfig", "val", "val", "LDClient", "val", "true"),
            keywords("val a: FirebaseRemoteConfig = f; val b: RemoteConfig = s; val c: Flag = v; val d: LDClient = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: FirebaseRemoteConfig = f; val b: RemoteConfig = s; val c: Flag = v; val d: LDClient = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("FirebaseRemoteConfig", "null", "RemoteConfig", "null", "FirebaseRemoteConfigSettings", "null", "RemoteConfigSettings", "null", "ConfigUpdate", "null", "ConfigUpdateListener", "null", "FirebaseRemoteConfigException", "null", "FirebaseRemoteConfigFetchThrottledException", "null", "FirebaseRemoteConfigClientException", "null", "FirebaseRemoteConfigServerException", "null", "RemoteConfigComponent", "null", "FirebaseABTesting", "null", "ABTesting", "null", "Experiment", "null", "FeatureFlag", "null", "FeatureFlags", "null", "FeatureToggle", "null", "FeatureToggles", "null", "RemoteConfigManager", "null", "RemoteConfigService", "null", "RemoteConfigClient", "null", "RemoteConfigProvider", "null", "RemoteConfigValue", "null", "ConfigValue", "null", "LDClient", "null", "LDConfig", "null", "LDUser", "null", "LDContext", "null", "LDFlagValue", "null", "LaunchDarkly", "null", "SplitClient", "null", "SplitFactory", "null", "SplitFactoryBuilder", "null", "SplitConfig", "null", "SplitClientConfig", "null", "SplitTreatment", "null", "FlagsmithClient", "null", "Flagsmith", "null", "ConfigCatClient", "null", "ConfigCatPreferences", "null", "ConfigCatHooks", "null", "PollingMode", "null", "Statsig", "null", "StatsigOptions", "null", "StatsigUser", "null", "DynamicConfig", "null", "FeatureGate", "null", "OptimizelyClient", "null", "OptimizelyConfig", "null", "OptimizelyUserContext", "null", "OptimizelyDecision", "null", "OptimizelyFactory", "null", "GrowthBook", "null", "GrowthBookClient", "null", "Unleash", "null", "UnleashConfig", "null", "UnleashContext", "null", "FliptClient", "null", "OpenFeature", "null", "OpenFeatureAPI", "null", "EvaluationContext", "null", "FlagEvaluationOptions", "null", "FlagEvaluationDetails", "null", "PostHog", "null", "PostHogConfig", "null", "AmplitudeExperiment", "null", "ExperimentClient", "null", "ExperimentConfig", "null", "Variant", "null", "ABTest", "null", "ABTestManager", "null", "RemoteConfigFetcher", "null", "FeatureFlagManager", "null", "FeatureFlagClient", "null", "FeatureFlagService", "null", "ToggleManager", "null", "Gatekeeper", "null", "Scope", "null", "ConfigClient", "null", "RemoteConfigRepository", "null", "DevCycleClient", "null", "DevCycleOptions", "null", "DevCycleUser", "null", "EppoClient", "null", "Hypertune", "null", "VWO", "null", "ABSmartly", "null", "Kameleoon", "null", "Treatment", "null", "Gate", "null", "FeatureGateManager", "null", "RemoteConfigDataSource", "null", "null", "Config", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("FirebaseRemoteConfig a0 = null; RemoteConfig a1 = null; FirebaseRemoteConfigSettings a2 = null; RemoteConfigSettings a3 = null; ConfigUpdate a4 = null; ConfigUpdateListener a5 = null; FirebaseRemoteConfigException a6 = null; FirebaseRemoteConfigFetchThrottledException a7 = null; FirebaseRemoteConfigClientException a8 = null; FirebaseRemoteConfigServerException a9 = null; RemoteConfigComponent a10 = null; FirebaseABTesting a11 = null; ABTesting a12 = null; Experiment a13 = null; FeatureFlag a14 = null; FeatureFlags a15 = null; FeatureToggle a16 = null; FeatureToggles a17 = null; RemoteConfigManager a18 = null; RemoteConfigService a19 = null; RemoteConfigClient a20 = null; RemoteConfigProvider a21 = null; RemoteConfigValue a22 = null; ConfigValue a23 = null; LDClient a24 = null; LDConfig a25 = null; LDUser a26 = null; LDContext a27 = null; LDFlagValue a28 = null; LaunchDarkly a29 = null; SplitClient a30 = null; SplitFactory a31 = null; SplitFactoryBuilder a32 = null; SplitConfig a33 = null; SplitClientConfig a34 = null; SplitTreatment a35 = null; FlagsmithClient a36 = null; Flagsmith a37 = null; ConfigCatClient a38 = null; ConfigCatPreferences a39 = null; ConfigCatHooks a40 = null; PollingMode a41 = null; Statsig a42 = null; StatsigOptions a43 = null; StatsigUser a44 = null; DynamicConfig a45 = null; FeatureGate a46 = null; OptimizelyClient a47 = null; OptimizelyConfig a48 = null; OptimizelyUserContext a49 = null; OptimizelyDecision a50 = null; OptimizelyFactory a51 = null; GrowthBook a52 = null; GrowthBookClient a53 = null; Unleash a54 = null; UnleashConfig a55 = null; UnleashContext a56 = null; FliptClient a57 = null; OpenFeature a58 = null; OpenFeatureAPI a59 = null; EvaluationContext a60 = null; FlagEvaluationOptions a61 = null; FlagEvaluationDetails a62 = null; PostHog a63 = null; PostHogConfig a64 = null; AmplitudeExperiment a65 = null; ExperimentClient a66 = null; ExperimentConfig a67 = null; Variant a68 = null; ABTest a69 = null; ABTestManager a70 = null; RemoteConfigFetcher a71 = null; FeatureFlagManager a72 = null; FeatureFlagClient a73 = null; FeatureFlagService a74 = null; ToggleManager a75 = null; Gatekeeper a76 = null; Scope a77 = null; ConfigClient a78 = null; RemoteConfigRepository a79 = null; DevCycleClient a80 = null; DevCycleOptions a81 = null; DevCycleUser a82 = null; EppoClient a83 = null; Hypertune a84 = null; VWO a85 = null; ABSmartly a86 = null; Kameleoon a87 = null; Treatment a88 = null; Gate a89 = null; FeatureGateManager a90 = null; RemoteConfigDataSource a91 = null; Flag a92 = null; Config a93 = null; android a94 = null; com a95 = null; google a96 = null; remoteconfig a97 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("FirebaseRemoteConfig a0 = null; RemoteConfig a1 = null; FirebaseRemoteConfigSettings a2 = null; RemoteConfigSettings a3 = null; ConfigUpdate a4 = null; ConfigUpdateListener a5 = null; FirebaseRemoteConfigException a6 = null; FirebaseRemoteConfigFetchThrottledException a7 = null; FirebaseRemoteConfigClientException a8 = null; FirebaseRemoteConfigServerException a9 = null; RemoteConfigComponent a10 = null; FirebaseABTesting a11 = null; ABTesting a12 = null; Experiment a13 = null; FeatureFlag a14 = null; FeatureFlags a15 = null; FeatureToggle a16 = null; FeatureToggles a17 = null; RemoteConfigManager a18 = null; RemoteConfigService a19 = null; RemoteConfigClient a20 = null; RemoteConfigProvider a21 = null; RemoteConfigValue a22 = null; ConfigValue a23 = null; LDClient a24 = null; LDConfig a25 = null; LDUser a26 = null; LDContext a27 = null; LDFlagValue a28 = null; LaunchDarkly a29 = null; SplitClient a30 = null; SplitFactory a31 = null; SplitFactoryBuilder a32 = null; SplitConfig a33 = null; SplitClientConfig a34 = null; SplitTreatment a35 = null; FlagsmithClient a36 = null; Flagsmith a37 = null; ConfigCatClient a38 = null; ConfigCatPreferences a39 = null; ConfigCatHooks a40 = null; PollingMode a41 = null; Statsig a42 = null; StatsigOptions a43 = null; StatsigUser a44 = null; DynamicConfig a45 = null; FeatureGate a46 = null; OptimizelyClient a47 = null; OptimizelyConfig a48 = null; OptimizelyUserContext a49 = null; OptimizelyDecision a50 = null; OptimizelyFactory a51 = null; GrowthBook a52 = null; GrowthBookClient a53 = null; Unleash a54 = null; UnleashConfig a55 = null; UnleashContext a56 = null; FliptClient a57 = null; OpenFeature a58 = null; OpenFeatureAPI a59 = null; EvaluationContext a60 = null; FlagEvaluationOptions a61 = null; FlagEvaluationDetails a62 = null; PostHog a63 = null; PostHogConfig a64 = null; AmplitudeExperiment a65 = null; ExperimentClient a66 = null; ExperimentConfig a67 = null; Variant a68 = null; ABTest a69 = null; ABTestManager a70 = null; RemoteConfigFetcher a71 = null; FeatureFlagManager a72 = null; FeatureFlagClient a73 = null; FeatureFlagService a74 = null; ToggleManager a75 = null; Gatekeeper a76 = null; Scope a77 = null; ConfigClient a78 = null; RemoteConfigRepository a79 = null; DevCycleClient a80 = null; DevCycleOptions a81 = null; DevCycleUser a82 = null; EppoClient a83 = null; Hypertune a84 = null; VWO a85 = null; ABSmartly a86 = null; Kameleoon a87 = null; Treatment a88 = null; Gate a89 = null; FeatureGateManager a90 = null; RemoteConfigDataSource a91 = null; Flag a92 = null; Config a93 = null; android a94 = null; com a95 = null; google a96 = null; remoteconfig a97 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("FirebaseRemoteConfig", "null", "RemoteConfig", "null", "boolean", "true"),
            keywords("FirebaseRemoteConfig a = null; RemoteConfig b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("FirebaseRemoteConfig a = null; RemoteConfig b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "LaunchDarkly", "const", "LDClient", "const", "LDContext", "const", "LDUser", "const", "LDOptions", "const", "LDFlagValue", "const", "LDFlagSet", "const", "SplitClient", "const", "SplitFactory", "const", "SplitIO", "const", "Flagsmith", "const", "FlagsmithClient", "const", "ConfigCatClient", "const", "ConfigCat", "const", "Statsig", "const", "StatsigClient", "const", "StatsigOptions", "const", "StatsigUser", "const", "DynamicConfig", "const", "FeatureGate", "const", "OptimizelyClient", "const", "OptimizelyConfig", "const", "OptimizelyUserContext", "const", "OptimizelyDecision", "const", "GrowthBook", "const", "GrowthBookClient", "const", "UnleashClient", "const", "Unleash", "const", "FliptClient", "const", "OpenFeature", "const", "OpenFeatureAPI", "const", "EvaluationContext", "const", "FirebaseRemoteConfig", "const", "RemoteConfig", "const", "getRemoteConfig", "const", "PostHog", "const", "FeatureFlag", "const", "FeatureFlags", "const", "FeatureToggle", "const", "RemoteConfigManager", "const", "ABTest", "const", "Experiment", "const", "Variant", "const", "AmplitudeExperiment", "const", "ExperimentClient", "const", "ConfigClient", "const", "VWO", "const", "ABSmartly", "const", "DevCycle", "const", "DevCycleClient", "const", "DevCycleOptions", "const", "DevCycleUser", "const", "Kameleoon", "const", "ABTasty", "const", "EppoClient", "const", "Eppo", "const", "Hypertune", "const", "ToggleClient", "const", "SplitTreatment", "const", "Treatment", "const", "Gatekeeper", "const", "navigator", "const", "const", "const", "const", "const", "true"),
            keywords("const a0 = LaunchDarkly; const a1 = LDClient; const a2 = LDContext; const a3 = LDUser; const a4 = LDOptions; const a5 = LDFlagValue; const a6 = LDFlagSet; const a7 = SplitClient; const a8 = SplitFactory; const a9 = SplitIO; const a10 = Flagsmith; const a11 = FlagsmithClient; const a12 = ConfigCatClient; const a13 = ConfigCat; const a14 = Statsig; const a15 = StatsigClient; const a16 = StatsigOptions; const a17 = StatsigUser; const a18 = DynamicConfig; const a19 = FeatureGate; const a20 = OptimizelyClient; const a21 = OptimizelyConfig; const a22 = OptimizelyUserContext; const a23 = OptimizelyDecision; const a24 = GrowthBook; const a25 = GrowthBookClient; const a26 = UnleashClient; const a27 = Unleash; const a28 = FliptClient; const a29 = OpenFeature; const a30 = OpenFeatureAPI; const a31 = EvaluationContext; const a32 = FirebaseRemoteConfig; const a33 = RemoteConfig; const a34 = getRemoteConfig; const a35 = PostHog; const a36 = FeatureFlag; const a37 = FeatureFlags; const a38 = FeatureToggle; const a39 = RemoteConfigManager; const a40 = ABTest; const a41 = Experiment; const a42 = Variant; const a43 = AmplitudeExperiment; const a44 = ExperimentClient; const a45 = ConfigClient; const a46 = VWO; const a47 = ABSmartly; const a48 = DevCycle; const a49 = DevCycleClient; const a50 = DevCycleOptions; const a51 = DevCycleUser; const a52 = Kameleoon; const a53 = ABTasty; const a54 = EppoClient; const a55 = Eppo; const a56 = Hypertune; const a57 = ToggleClient; const a58 = SplitTreatment; const a59 = Treatment; const a60 = Gatekeeper; const a61 = navigator; const a62 = Flag; const a63 = Config; const a64 = launchdarkly; const a65 = remoteconfig; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = LaunchDarkly; const a1 = LDClient; const a2 = LDContext; const a3 = LDUser; const a4 = LDOptions; const a5 = LDFlagValue; const a6 = LDFlagSet; const a7 = SplitClient; const a8 = SplitFactory; const a9 = SplitIO; const a10 = Flagsmith; const a11 = FlagsmithClient; const a12 = ConfigCatClient; const a13 = ConfigCat; const a14 = Statsig; const a15 = StatsigClient; const a16 = StatsigOptions; const a17 = StatsigUser; const a18 = DynamicConfig; const a19 = FeatureGate; const a20 = OptimizelyClient; const a21 = OptimizelyConfig; const a22 = OptimizelyUserContext; const a23 = OptimizelyDecision; const a24 = GrowthBook; const a25 = GrowthBookClient; const a26 = UnleashClient; const a27 = Unleash; const a28 = FliptClient; const a29 = OpenFeature; const a30 = OpenFeatureAPI; const a31 = EvaluationContext; const a32 = FirebaseRemoteConfig; const a33 = RemoteConfig; const a34 = getRemoteConfig; const a35 = PostHog; const a36 = FeatureFlag; const a37 = FeatureFlags; const a38 = FeatureToggle; const a39 = RemoteConfigManager; const a40 = ABTest; const a41 = Experiment; const a42 = Variant; const a43 = AmplitudeExperiment; const a44 = ExperimentClient; const a45 = ConfigClient; const a46 = VWO; const a47 = ABSmartly; const a48 = DevCycle; const a49 = DevCycleClient; const a50 = DevCycleOptions; const a51 = DevCycleUser; const a52 = Kameleoon; const a53 = ABTasty; const a54 = EppoClient; const a55 = Eppo; const a56 = Hypertune; const a57 = ToggleClient; const a58 = SplitTreatment; const a59 = Treatment; const a60 = Gatekeeper; const a61 = navigator; const a62 = Flag; const a63 = Config; const a64 = launchdarkly; const a65 = remoteconfig; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "LaunchDarkly", "const", "LDClient", "const", "navigator", "const", "true"),
            keywords("const a = LaunchDarkly; const n = LDClient; const e = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a = LaunchDarkly; const n = LDClient; const e = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "LaunchDarkly", "let", "LDClient", "let", "LDContext", "let", "LDUser", "let", "LDOptions", "let", "LDFlagValue", "let", "LDFlagSet", "let", "SplitClient", "let", "SplitFactory", "let", "SplitIO", "let", "Flagsmith", "let", "FlagsmithClient", "let", "ConfigCatClient", "let", "ConfigCat", "let", "Statsig", "let", "StatsigClient", "let", "StatsigOptions", "let", "StatsigUser", "let", "DynamicConfig", "let", "FeatureGate", "let", "OptimizelyClient", "let", "OptimizelyConfig", "let", "OptimizelyUserContext", "let", "OptimizelyDecision", "let", "GrowthBook", "let", "GrowthBookClient", "let", "UnleashClient", "let", "Unleash", "let", "FliptClient", "let", "OpenFeature", "let", "OpenFeatureAPI", "let", "EvaluationContext", "let", "FirebaseRemoteConfig", "let", "RemoteConfig", "let", "getRemoteConfig", "let", "PostHog", "let", "FeatureFlag", "let", "FeatureFlags", "let", "FeatureToggle", "let", "RemoteConfigManager", "let", "ABTest", "let", "Experiment", "let", "Variant", "let", "AmplitudeExperiment", "let", "ExperimentClient", "let", "ConfigClient", "let", "VWO", "let", "ABSmartly", "let", "DevCycle", "let", "DevCycleClient", "let", "DevCycleOptions", "let", "DevCycleUser", "let", "Kameleoon", "let", "ABTasty", "let", "EppoClient", "let", "Eppo", "let", "Hypertune", "let", "ToggleClient", "let", "SplitTreatment", "let", "Treatment", "let", "Gatekeeper", "let", "navigator", "let", "let", "let", "let", "const", "boolean", "true"),
            keywords("let a0: LaunchDarkly = x; let a1: LDClient = x; let a2: LDContext = x; let a3: LDUser = x; let a4: LDOptions = x; let a5: LDFlagValue = x; let a6: LDFlagSet = x; let a7: SplitClient = x; let a8: SplitFactory = x; let a9: SplitIO = x; let a10: Flagsmith = x; let a11: FlagsmithClient = x; let a12: ConfigCatClient = x; let a13: ConfigCat = x; let a14: Statsig = x; let a15: StatsigClient = x; let a16: StatsigOptions = x; let a17: StatsigUser = x; let a18: DynamicConfig = x; let a19: FeatureGate = x; let a20: OptimizelyClient = x; let a21: OptimizelyConfig = x; let a22: OptimizelyUserContext = x; let a23: OptimizelyDecision = x; let a24: GrowthBook = x; let a25: GrowthBookClient = x; let a26: UnleashClient = x; let a27: Unleash = x; let a28: FliptClient = x; let a29: OpenFeature = x; let a30: OpenFeatureAPI = x; let a31: EvaluationContext = x; let a32: FirebaseRemoteConfig = x; let a33: RemoteConfig = x; let a34: getRemoteConfig = x; let a35: PostHog = x; let a36: FeatureFlag = x; let a37: FeatureFlags = x; let a38: FeatureToggle = x; let a39: RemoteConfigManager = x; let a40: ABTest = x; let a41: Experiment = x; let a42: Variant = x; let a43: AmplitudeExperiment = x; let a44: ExperimentClient = x; let a45: ConfigClient = x; let a46: VWO = x; let a47: ABSmartly = x; let a48: DevCycle = x; let a49: DevCycleClient = x; let a50: DevCycleOptions = x; let a51: DevCycleUser = x; let a52: Kameleoon = x; let a53: ABTasty = x; let a54: EppoClient = x; let a55: Eppo = x; let a56: Hypertune = x; let a57: ToggleClient = x; let a58: SplitTreatment = x; let a59: Treatment = x; let a60: Gatekeeper = x; let a61: navigator = x; let a62: Flag = x; let a63: Config = x; let a64: launchdarkly = x; let a65: remoteconfig = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: LaunchDarkly = x; let a1: LDClient = x; let a2: LDContext = x; let a3: LDUser = x; let a4: LDOptions = x; let a5: LDFlagValue = x; let a6: LDFlagSet = x; let a7: SplitClient = x; let a8: SplitFactory = x; let a9: SplitIO = x; let a10: Flagsmith = x; let a11: FlagsmithClient = x; let a12: ConfigCatClient = x; let a13: ConfigCat = x; let a14: Statsig = x; let a15: StatsigClient = x; let a16: StatsigOptions = x; let a17: StatsigUser = x; let a18: DynamicConfig = x; let a19: FeatureGate = x; let a20: OptimizelyClient = x; let a21: OptimizelyConfig = x; let a22: OptimizelyUserContext = x; let a23: OptimizelyDecision = x; let a24: GrowthBook = x; let a25: GrowthBookClient = x; let a26: UnleashClient = x; let a27: Unleash = x; let a28: FliptClient = x; let a29: OpenFeature = x; let a30: OpenFeatureAPI = x; let a31: EvaluationContext = x; let a32: FirebaseRemoteConfig = x; let a33: RemoteConfig = x; let a34: getRemoteConfig = x; let a35: PostHog = x; let a36: FeatureFlag = x; let a37: FeatureFlags = x; let a38: FeatureToggle = x; let a39: RemoteConfigManager = x; let a40: ABTest = x; let a41: Experiment = x; let a42: Variant = x; let a43: AmplitudeExperiment = x; let a44: ExperimentClient = x; let a45: ConfigClient = x; let a46: VWO = x; let a47: ABSmartly = x; let a48: DevCycle = x; let a49: DevCycleClient = x; let a50: DevCycleOptions = x; let a51: DevCycleUser = x; let a52: Kameleoon = x; let a53: ABTasty = x; let a54: EppoClient = x; let a55: Eppo = x; let a56: Hypertune = x; let a57: ToggleClient = x; let a58: SplitTreatment = x; let a59: Treatment = x; let a60: Gatekeeper = x; let a61: navigator = x; let a62: Flag = x; let a63: Config = x; let a64: launchdarkly = x; let a65: remoteconfig = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "LaunchDarkly", "const", "true"),
            keywords("let a: LaunchDarkly = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: LaunchDarkly = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "RemoteConfig", "var", "RemoteConfigSettings", "var", "RemoteConfigValue", "var", "RemoteConfigSource", "var", "RemoteConfigFetchStatus", "var", "RemoteConfigFetchAndActivateStatus", "var", "RemoteConfigUpdate", "var", "FirebaseRemoteConfig", "var", "LDClient", "var", "LDConfig", "var", "LDUser", "var", "LDContext", "var", "LDFlagValue", "var", "LaunchDarkly", "var", "SplitClient", "var", "SplitFactory", "var", "SplitConfig", "var", "FlagsmithClient", "var", "Flagsmith", "var", "ConfigCatClient", "var", "ConfigCatPreferences", "var", "Statsig", "var", "StatsigOptions", "var", "StatsigUser", "var", "DynamicConfig", "var", "FeatureGate", "var", "OptimizelyClient", "var", "OptimizelyConfig", "var", "OptimizelyUserContext", "var", "OptimizelyDecision", "var", "GrowthBook", "var", "Unleash", "var", "UnleashClient", "var", "OpenFeature", "var", "EvaluationContext", "var", "FeatureFlag", "var", "FeatureFlags", "var", "FeatureToggle", "var", "RemoteConfigManager", "var", "ABTest", "var", "Experiment", "var", "Variant", "var", "AmplitudeExperiment", "var", "ExperimentClient", "var", "PostHog", "var", "DevCycleClient", "var", "DevCycleOptions", "var", "DevCycleUser", "var", "FliptClient", "var", "ConfigCatHooks", "var", "PollingMode", "var", "Scope", "var", "UIApplication", "var", "var", "Config", "var", "var", "var", "let", "true"),
            keywords("var a0: RemoteConfig = x; var a1: RemoteConfigSettings = x; var a2: RemoteConfigValue = x; var a3: RemoteConfigSource = x; var a4: RemoteConfigFetchStatus = x; var a5: RemoteConfigFetchAndActivateStatus = x; var a6: RemoteConfigUpdate = x; var a7: FirebaseRemoteConfig = x; var a8: LDClient = x; var a9: LDConfig = x; var a10: LDUser = x; var a11: LDContext = x; var a12: LDFlagValue = x; var a13: LaunchDarkly = x; var a14: SplitClient = x; var a15: SplitFactory = x; var a16: SplitConfig = x; var a17: FlagsmithClient = x; var a18: Flagsmith = x; var a19: ConfigCatClient = x; var a20: ConfigCatPreferences = x; var a21: Statsig = x; var a22: StatsigOptions = x; var a23: StatsigUser = x; var a24: DynamicConfig = x; var a25: FeatureGate = x; var a26: OptimizelyClient = x; var a27: OptimizelyConfig = x; var a28: OptimizelyUserContext = x; var a29: OptimizelyDecision = x; var a30: GrowthBook = x; var a31: Unleash = x; var a32: UnleashClient = x; var a33: OpenFeature = x; var a34: EvaluationContext = x; var a35: FeatureFlag = x; var a36: FeatureFlags = x; var a37: FeatureToggle = x; var a38: RemoteConfigManager = x; var a39: ABTest = x; var a40: Experiment = x; var a41: Variant = x; var a42: AmplitudeExperiment = x; var a43: ExperimentClient = x; var a44: PostHog = x; var a45: DevCycleClient = x; var a46: DevCycleOptions = x; var a47: DevCycleUser = x; var a48: FliptClient = x; var a49: ConfigCatHooks = x; var a50: PollingMode = x; var a51: Scope = x; var a52: UIApplication = x; var a53: Flag = x; var a54: Config = x; var a55: Firebase = x; var a56: RemoteConfigKit = x; var a57: launchdarkly = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: RemoteConfig = x; var a1: RemoteConfigSettings = x; var a2: RemoteConfigValue = x; var a3: RemoteConfigSource = x; var a4: RemoteConfigFetchStatus = x; var a5: RemoteConfigFetchAndActivateStatus = x; var a6: RemoteConfigUpdate = x; var a7: FirebaseRemoteConfig = x; var a8: LDClient = x; var a9: LDConfig = x; var a10: LDUser = x; var a11: LDContext = x; var a12: LDFlagValue = x; var a13: LaunchDarkly = x; var a14: SplitClient = x; var a15: SplitFactory = x; var a16: SplitConfig = x; var a17: FlagsmithClient = x; var a18: Flagsmith = x; var a19: ConfigCatClient = x; var a20: ConfigCatPreferences = x; var a21: Statsig = x; var a22: StatsigOptions = x; var a23: StatsigUser = x; var a24: DynamicConfig = x; var a25: FeatureGate = x; var a26: OptimizelyClient = x; var a27: OptimizelyConfig = x; var a28: OptimizelyUserContext = x; var a29: OptimizelyDecision = x; var a30: GrowthBook = x; var a31: Unleash = x; var a32: UnleashClient = x; var a33: OpenFeature = x; var a34: EvaluationContext = x; var a35: FeatureFlag = x; var a36: FeatureFlags = x; var a37: FeatureToggle = x; var a38: RemoteConfigManager = x; var a39: ABTest = x; var a40: Experiment = x; var a41: Variant = x; var a42: AmplitudeExperiment = x; var a43: ExperimentClient = x; var a44: PostHog = x; var a45: DevCycleClient = x; var a46: DevCycleOptions = x; var a47: DevCycleUser = x; var a48: FliptClient = x; var a49: ConfigCatHooks = x; var a50: PollingMode = x; var a51: Scope = x; var a52: UIApplication = x; var a53: Flag = x; var a54: Config = x; var a55: Firebase = x; var a56: RemoteConfigKit = x; var a57: launchdarkly = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "RemoteConfig", "var", "RemoteConfigSettings", "var", "var", "LDClient", "let", "true"),
            keywords("var a: RemoteConfig = c; var b: RemoteConfigSettings = m; var c: Firebase = k; var d: LDClient = q; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: RemoteConfig = c; var b: RemoteConfigSettings = m; var c: Firebase = k; var d: LDClient = q; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun flag335DartScalaCsGroovy() {
        // v0.1.335 flag audit: Dart FirebaseRemoteConfig and RemoteConfigSettings, Scala FirebaseRemoteConfig, C# RemoteConfig and LdClient, Groovy FirebaseRemoteConfig dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "FirebaseRemoteConfig", "var", "RemoteConfig", "var", "RemoteConfigSettings", "var", "RemoteConfigValue", "var", "RemoteConfigUpdate", "var", "ValueSource", "var", "RemoteConfigFetchStatus", "var", "RemoteConfigFetchAndActivateStatus", "var", "LaunchDarkly", "var", "LDClient", "var", "LDConfig", "var", "LDContext", "var", "LDUser", "var", "SplitClient", "var", "FlagsmithClient", "var", "ConfigCatClient", "var", "Statsig", "var", "StatsigOptions", "var", "DynamicConfig", "var", "FeatureGate", "var", "OptimizelyClient", "var", "GrowthBook", "var", "UnleashClient", "var", "OpenFeature", "var", "EvaluationContext", "var", "FeatureFlag", "var", "FeatureFlags", "var", "FeatureToggle", "var", "RemoteConfigManager", "var", "ABTest", "var", "Experiment", "var", "Variant", "var", "PostHog", "var", "DevCycleClient", "var", "AmplitudeExperiment", "var", "ExperimentClient", "var", "FliptClient", "var", "ConfigCat", "var", "Flagsmith", "var", "Unleash", "var", "Gatekeeper", "var", "Amplitude", "var", "var", "Config", "var", "var", "var", "var", "true"),
            keywords("var a0: FirebaseRemoteConfig = x; var a1: RemoteConfig = x; var a2: RemoteConfigSettings = x; var a3: RemoteConfigValue = x; var a4: RemoteConfigUpdate = x; var a5: ValueSource = x; var a6: RemoteConfigFetchStatus = x; var a7: RemoteConfigFetchAndActivateStatus = x; var a8: LaunchDarkly = x; var a9: LDClient = x; var a10: LDConfig = x; var a11: LDContext = x; var a12: LDUser = x; var a13: SplitClient = x; var a14: FlagsmithClient = x; var a15: ConfigCatClient = x; var a16: Statsig = x; var a17: StatsigOptions = x; var a18: DynamicConfig = x; var a19: FeatureGate = x; var a20: OptimizelyClient = x; var a21: GrowthBook = x; var a22: UnleashClient = x; var a23: OpenFeature = x; var a24: EvaluationContext = x; var a25: FeatureFlag = x; var a26: FeatureFlags = x; var a27: FeatureToggle = x; var a28: RemoteConfigManager = x; var a29: ABTest = x; var a30: Experiment = x; var a31: Variant = x; var a32: PostHog = x; var a33: DevCycleClient = x; var a34: AmplitudeExperiment = x; var a35: ExperimentClient = x; var a36: FliptClient = x; var a37: ConfigCat = x; var a38: Flagsmith = x; var a39: Unleash = x; var a40: Gatekeeper = x; var a41: Amplitude = x; var a42: Flag = x; var a43: Config = x; var a44: firebase_remote_config = x; var a45: launchdarkly = x; var a46: remoteconfig = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: FirebaseRemoteConfig = x; var a1: RemoteConfig = x; var a2: RemoteConfigSettings = x; var a3: RemoteConfigValue = x; var a4: RemoteConfigUpdate = x; var a5: ValueSource = x; var a6: RemoteConfigFetchStatus = x; var a7: RemoteConfigFetchAndActivateStatus = x; var a8: LaunchDarkly = x; var a9: LDClient = x; var a10: LDConfig = x; var a11: LDContext = x; var a12: LDUser = x; var a13: SplitClient = x; var a14: FlagsmithClient = x; var a15: ConfigCatClient = x; var a16: Statsig = x; var a17: StatsigOptions = x; var a18: DynamicConfig = x; var a19: FeatureGate = x; var a20: OptimizelyClient = x; var a21: GrowthBook = x; var a22: UnleashClient = x; var a23: OpenFeature = x; var a24: EvaluationContext = x; var a25: FeatureFlag = x; var a26: FeatureFlags = x; var a27: FeatureToggle = x; var a28: RemoteConfigManager = x; var a29: ABTest = x; var a30: Experiment = x; var a31: Variant = x; var a32: PostHog = x; var a33: DevCycleClient = x; var a34: AmplitudeExperiment = x; var a35: ExperimentClient = x; var a36: FliptClient = x; var a37: ConfigCat = x; var a38: Flagsmith = x; var a39: Unleash = x; var a40: Gatekeeper = x; var a41: Amplitude = x; var a42: Flag = x; var a43: Config = x; var a44: firebase_remote_config = x; var a45: launchdarkly = x; var a46: remoteconfig = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "FirebaseRemoteConfig", "var", "RemoteConfigSettings", "var", "var", "true"),
            keywords("var a: FirebaseRemoteConfig = f; var b: RemoteConfigSettings = c; var c: Flag = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: FirebaseRemoteConfig = f; var b: RemoteConfigSettings = c; var c: Flag = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "FirebaseRemoteConfig", "null", "val", "RemoteConfig", "null", "val", "FirebaseRemoteConfigSettings", "null", "val", "RemoteConfigSettings", "null", "val", "ConfigUpdate", "null", "val", "ConfigUpdateListener", "null", "val", "FirebaseRemoteConfigException", "null", "val", "FirebaseRemoteConfigFetchThrottledException", "null", "val", "FirebaseRemoteConfigClientException", "null", "val", "FirebaseRemoteConfigServerException", "null", "val", "RemoteConfigComponent", "null", "val", "FirebaseABTesting", "null", "val", "ABTesting", "null", "val", "Experiment", "null", "val", "FeatureFlag", "null", "val", "FeatureFlags", "null", "val", "FeatureToggle", "null", "val", "FeatureToggles", "null", "val", "RemoteConfigManager", "null", "val", "RemoteConfigService", "null", "val", "RemoteConfigClient", "null", "val", "RemoteConfigProvider", "null", "val", "RemoteConfigValue", "null", "val", "ConfigValue", "null", "val", "LDClient", "null", "val", "LDConfig", "null", "val", "LDUser", "null", "val", "LDContext", "null", "val", "LDFlagValue", "null", "val", "LaunchDarkly", "null", "val", "SplitClient", "null", "val", "SplitFactory", "null", "val", "SplitFactoryBuilder", "null", "val", "SplitConfig", "null", "val", "SplitClientConfig", "null", "val", "SplitTreatment", "null", "val", "FlagsmithClient", "null", "val", "Flagsmith", "null", "val", "ConfigCatClient", "null", "val", "ConfigCatPreferences", "null", "val", "ConfigCatHooks", "null", "val", "PollingMode", "null", "val", "Statsig", "null", "val", "StatsigOptions", "null", "val", "StatsigUser", "null", "val", "DynamicConfig", "null", "val", "FeatureGate", "null", "val", "OptimizelyClient", "null", "val", "OptimizelyConfig", "null", "val", "OptimizelyUserContext", "null", "val", "OptimizelyDecision", "null", "val", "OptimizelyFactory", "null", "val", "GrowthBook", "null", "val", "GrowthBookClient", "null", "val", "Unleash", "null", "val", "UnleashConfig", "null", "val", "UnleashContext", "null", "val", "FliptClient", "null", "val", "OpenFeature", "null", "val", "OpenFeatureAPI", "null", "val", "EvaluationContext", "null", "val", "FlagEvaluationOptions", "null", "val", "FlagEvaluationDetails", "null", "val", "PostHog", "null", "val", "PostHogConfig", "null", "val", "AmplitudeExperiment", "null", "val", "ExperimentClient", "null", "val", "ExperimentConfig", "null", "val", "Variant", "null", "val", "ABTest", "null", "val", "ABTestManager", "null", "val", "RemoteConfigFetcher", "null", "val", "FeatureFlagManager", "null", "val", "FeatureFlagClient", "null", "val", "FeatureFlagService", "null", "val", "ToggleManager", "null", "val", "Gatekeeper", "null", "val", "Scope", "null", "val", "ConfigClient", "null", "val", "RemoteConfigRepository", "null", "val", "DevCycleClient", "null", "val", "DevCycleOptions", "null", "val", "DevCycleUser", "null", "val", "EppoClient", "null", "val", "Hypertune", "null", "val", "VWO", "null", "val", "ABSmartly", "null", "val", "Kameleoon", "null", "val", "Treatment", "null", "val", "Gate", "null", "val", "FeatureGateManager", "null", "val", "RemoteConfigDataSource", "null", "val", "null", "val", "Config", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: FirebaseRemoteConfig = null; val a1: RemoteConfig = null; val a2: FirebaseRemoteConfigSettings = null; val a3: RemoteConfigSettings = null; val a4: ConfigUpdate = null; val a5: ConfigUpdateListener = null; val a6: FirebaseRemoteConfigException = null; val a7: FirebaseRemoteConfigFetchThrottledException = null; val a8: FirebaseRemoteConfigClientException = null; val a9: FirebaseRemoteConfigServerException = null; val a10: RemoteConfigComponent = null; val a11: FirebaseABTesting = null; val a12: ABTesting = null; val a13: Experiment = null; val a14: FeatureFlag = null; val a15: FeatureFlags = null; val a16: FeatureToggle = null; val a17: FeatureToggles = null; val a18: RemoteConfigManager = null; val a19: RemoteConfigService = null; val a20: RemoteConfigClient = null; val a21: RemoteConfigProvider = null; val a22: RemoteConfigValue = null; val a23: ConfigValue = null; val a24: LDClient = null; val a25: LDConfig = null; val a26: LDUser = null; val a27: LDContext = null; val a28: LDFlagValue = null; val a29: LaunchDarkly = null; val a30: SplitClient = null; val a31: SplitFactory = null; val a32: SplitFactoryBuilder = null; val a33: SplitConfig = null; val a34: SplitClientConfig = null; val a35: SplitTreatment = null; val a36: FlagsmithClient = null; val a37: Flagsmith = null; val a38: ConfigCatClient = null; val a39: ConfigCatPreferences = null; val a40: ConfigCatHooks = null; val a41: PollingMode = null; val a42: Statsig = null; val a43: StatsigOptions = null; val a44: StatsigUser = null; val a45: DynamicConfig = null; val a46: FeatureGate = null; val a47: OptimizelyClient = null; val a48: OptimizelyConfig = null; val a49: OptimizelyUserContext = null; val a50: OptimizelyDecision = null; val a51: OptimizelyFactory = null; val a52: GrowthBook = null; val a53: GrowthBookClient = null; val a54: Unleash = null; val a55: UnleashConfig = null; val a56: UnleashContext = null; val a57: FliptClient = null; val a58: OpenFeature = null; val a59: OpenFeatureAPI = null; val a60: EvaluationContext = null; val a61: FlagEvaluationOptions = null; val a62: FlagEvaluationDetails = null; val a63: PostHog = null; val a64: PostHogConfig = null; val a65: AmplitudeExperiment = null; val a66: ExperimentClient = null; val a67: ExperimentConfig = null; val a68: Variant = null; val a69: ABTest = null; val a70: ABTestManager = null; val a71: RemoteConfigFetcher = null; val a72: FeatureFlagManager = null; val a73: FeatureFlagClient = null; val a74: FeatureFlagService = null; val a75: ToggleManager = null; val a76: Gatekeeper = null; val a77: Scope = null; val a78: ConfigClient = null; val a79: RemoteConfigRepository = null; val a80: DevCycleClient = null; val a81: DevCycleOptions = null; val a82: DevCycleUser = null; val a83: EppoClient = null; val a84: Hypertune = null; val a85: VWO = null; val a86: ABSmartly = null; val a87: Kameleoon = null; val a88: Treatment = null; val a89: Gate = null; val a90: FeatureGateManager = null; val a91: RemoteConfigDataSource = null; val a92: Flag = null; val a93: Config = null; val a94: android = null; val a95: com = null; val a96: google = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: FirebaseRemoteConfig = null; val a1: RemoteConfig = null; val a2: FirebaseRemoteConfigSettings = null; val a3: RemoteConfigSettings = null; val a4: ConfigUpdate = null; val a5: ConfigUpdateListener = null; val a6: FirebaseRemoteConfigException = null; val a7: FirebaseRemoteConfigFetchThrottledException = null; val a8: FirebaseRemoteConfigClientException = null; val a9: FirebaseRemoteConfigServerException = null; val a10: RemoteConfigComponent = null; val a11: FirebaseABTesting = null; val a12: ABTesting = null; val a13: Experiment = null; val a14: FeatureFlag = null; val a15: FeatureFlags = null; val a16: FeatureToggle = null; val a17: FeatureToggles = null; val a18: RemoteConfigManager = null; val a19: RemoteConfigService = null; val a20: RemoteConfigClient = null; val a21: RemoteConfigProvider = null; val a22: RemoteConfigValue = null; val a23: ConfigValue = null; val a24: LDClient = null; val a25: LDConfig = null; val a26: LDUser = null; val a27: LDContext = null; val a28: LDFlagValue = null; val a29: LaunchDarkly = null; val a30: SplitClient = null; val a31: SplitFactory = null; val a32: SplitFactoryBuilder = null; val a33: SplitConfig = null; val a34: SplitClientConfig = null; val a35: SplitTreatment = null; val a36: FlagsmithClient = null; val a37: Flagsmith = null; val a38: ConfigCatClient = null; val a39: ConfigCatPreferences = null; val a40: ConfigCatHooks = null; val a41: PollingMode = null; val a42: Statsig = null; val a43: StatsigOptions = null; val a44: StatsigUser = null; val a45: DynamicConfig = null; val a46: FeatureGate = null; val a47: OptimizelyClient = null; val a48: OptimizelyConfig = null; val a49: OptimizelyUserContext = null; val a50: OptimizelyDecision = null; val a51: OptimizelyFactory = null; val a52: GrowthBook = null; val a53: GrowthBookClient = null; val a54: Unleash = null; val a55: UnleashConfig = null; val a56: UnleashContext = null; val a57: FliptClient = null; val a58: OpenFeature = null; val a59: OpenFeatureAPI = null; val a60: EvaluationContext = null; val a61: FlagEvaluationOptions = null; val a62: FlagEvaluationDetails = null; val a63: PostHog = null; val a64: PostHogConfig = null; val a65: AmplitudeExperiment = null; val a66: ExperimentClient = null; val a67: ExperimentConfig = null; val a68: Variant = null; val a69: ABTest = null; val a70: ABTestManager = null; val a71: RemoteConfigFetcher = null; val a72: FeatureFlagManager = null; val a73: FeatureFlagClient = null; val a74: FeatureFlagService = null; val a75: ToggleManager = null; val a76: Gatekeeper = null; val a77: Scope = null; val a78: ConfigClient = null; val a79: RemoteConfigRepository = null; val a80: DevCycleClient = null; val a81: DevCycleOptions = null; val a82: DevCycleUser = null; val a83: EppoClient = null; val a84: Hypertune = null; val a85: VWO = null; val a86: ABSmartly = null; val a87: Kameleoon = null; val a88: Treatment = null; val a89: Gate = null; val a90: FeatureGateManager = null; val a91: RemoteConfigDataSource = null; val a92: Flag = null; val a93: Config = null; val a94: android = null; val a95: com = null; val a96: google = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "FirebaseRemoteConfig", "null", "val", "LDClient", "null", "val", "true"),
            keywords("val a: FirebaseRemoteConfig = null; val b: LDClient = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: FirebaseRemoteConfig = null; val b: LDClient = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("RemoteConfig", "null", "FirebaseRemoteConfig", "null", "RemoteConfigSettings", "null", "LaunchDarkly", "null", "LdClient", "null", "LdValue", "null", "FeatureFlagsState", "null", "EvaluationDetail", "null", "SplitFactory", "null", "ISplitClient", "null", "ISplitFactory", "null", "SplitClientConfig", "null", "FlagsmithClient", "null", "ConfigCatClient", "null", "ConfigCatPreferences", "null", "Statsig", "null", "StatsigOptions", "null", "StatsigUser", "null", "DynamicConfig", "null", "FeatureGate", "null", "Optimizely", "null", "OptimizelyClient", "null", "OptimizelyConfig", "null", "OptimizelyUserContext", "null", "OptimizelyDecision", "null", "GrowthBook", "null", "Unleash", "null", "UnleashSettings", "null", "UnleashContext", "null", "OpenFeature", "null", "EvaluationContext", "null", "FeatureFlag", "null", "FeatureFlags", "null", "FeatureToggle", "null", "RemoteConfigManager", "null", "ABTest", "null", "Experiment", "null", "Variant", "null", "PostHog", "null", "DevCycleClient", "null", "FliptClient", "null", "AmplitudeExperiment", "null", "ExperimentClient", "null", "ConfigCat", "null", "Flagsmith", "null", "Gatekeeper", "null", "Scope", "null", "null", "Config", "null", "null", "null", "null", "bool", "true"),
            keywords("RemoteConfig a0 = null; FirebaseRemoteConfig a1 = null; RemoteConfigSettings a2 = null; LaunchDarkly a3 = null; LdClient a4 = null; LdValue a5 = null; FeatureFlagsState a6 = null; EvaluationDetail a7 = null; SplitFactory a8 = null; ISplitClient a9 = null; ISplitFactory a10 = null; SplitClientConfig a11 = null; FlagsmithClient a12 = null; ConfigCatClient a13 = null; ConfigCatPreferences a14 = null; Statsig a15 = null; StatsigOptions a16 = null; StatsigUser a17 = null; DynamicConfig a18 = null; FeatureGate a19 = null; Optimizely a20 = null; OptimizelyClient a21 = null; OptimizelyConfig a22 = null; OptimizelyUserContext a23 = null; OptimizelyDecision a24 = null; GrowthBook a25 = null; Unleash a26 = null; UnleashSettings a27 = null; UnleashContext a28 = null; OpenFeature a29 = null; EvaluationContext a30 = null; FeatureFlag a31 = null; FeatureFlags a32 = null; FeatureToggle a33 = null; RemoteConfigManager a34 = null; ABTest a35 = null; Experiment a36 = null; Variant a37 = null; PostHog a38 = null; DevCycleClient a39 = null; FliptClient a40 = null; AmplitudeExperiment a41 = null; ExperimentClient a42 = null; ConfigCat a43 = null; Flagsmith a44 = null; Gatekeeper a45 = null; Scope a46 = null; Flag a47 = null; Config a48 = null; Microsoft a49 = null; launchdarkly a50 = null; remoteconfig a51 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("RemoteConfig a0 = null; FirebaseRemoteConfig a1 = null; RemoteConfigSettings a2 = null; LaunchDarkly a3 = null; LdClient a4 = null; LdValue a5 = null; FeatureFlagsState a6 = null; EvaluationDetail a7 = null; SplitFactory a8 = null; ISplitClient a9 = null; ISplitFactory a10 = null; SplitClientConfig a11 = null; FlagsmithClient a12 = null; ConfigCatClient a13 = null; ConfigCatPreferences a14 = null; Statsig a15 = null; StatsigOptions a16 = null; StatsigUser a17 = null; DynamicConfig a18 = null; FeatureGate a19 = null; Optimizely a20 = null; OptimizelyClient a21 = null; OptimizelyConfig a22 = null; OptimizelyUserContext a23 = null; OptimizelyDecision a24 = null; GrowthBook a25 = null; Unleash a26 = null; UnleashSettings a27 = null; UnleashContext a28 = null; OpenFeature a29 = null; EvaluationContext a30 = null; FeatureFlag a31 = null; FeatureFlags a32 = null; FeatureToggle a33 = null; RemoteConfigManager a34 = null; ABTest a35 = null; Experiment a36 = null; Variant a37 = null; PostHog a38 = null; DevCycleClient a39 = null; FliptClient a40 = null; AmplitudeExperiment a41 = null; ExperimentClient a42 = null; ConfigCat a43 = null; Flagsmith a44 = null; Gatekeeper a45 = null; Scope a46 = null; Flag a47 = null; Config a48 = null; Microsoft a49 = null; launchdarkly a50 = null; remoteconfig a51 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("RemoteConfig", "null", "LdClient", "null", "bool", "true"),
            keywords("RemoteConfig a = null; LdClient b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("RemoteConfig a = null; LdClient b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("FirebaseRemoteConfig", "null", "RemoteConfig", "null", "FirebaseRemoteConfigSettings", "null", "RemoteConfigSettings", "null", "ConfigUpdate", "null", "ConfigUpdateListener", "null", "FirebaseRemoteConfigException", "null", "FirebaseRemoteConfigFetchThrottledException", "null", "FirebaseRemoteConfigClientException", "null", "FirebaseRemoteConfigServerException", "null", "RemoteConfigComponent", "null", "FirebaseABTesting", "null", "ABTesting", "null", "Experiment", "null", "FeatureFlag", "null", "FeatureFlags", "null", "FeatureToggle", "null", "FeatureToggles", "null", "RemoteConfigManager", "null", "RemoteConfigService", "null", "RemoteConfigClient", "null", "RemoteConfigProvider", "null", "RemoteConfigValue", "null", "ConfigValue", "null", "LDClient", "null", "LDConfig", "null", "LDUser", "null", "LDContext", "null", "LDFlagValue", "null", "LaunchDarkly", "null", "SplitClient", "null", "SplitFactory", "null", "SplitFactoryBuilder", "null", "SplitConfig", "null", "SplitClientConfig", "null", "SplitTreatment", "null", "FlagsmithClient", "null", "Flagsmith", "null", "ConfigCatClient", "null", "ConfigCatPreferences", "null", "ConfigCatHooks", "null", "PollingMode", "null", "Statsig", "null", "StatsigOptions", "null", "StatsigUser", "null", "DynamicConfig", "null", "FeatureGate", "null", "OptimizelyClient", "null", "OptimizelyConfig", "null", "OptimizelyUserContext", "null", "OptimizelyDecision", "null", "OptimizelyFactory", "null", "GrowthBook", "null", "GrowthBookClient", "null", "Unleash", "null", "UnleashConfig", "null", "UnleashContext", "null", "FliptClient", "null", "OpenFeature", "null", "OpenFeatureAPI", "null", "EvaluationContext", "null", "FlagEvaluationOptions", "null", "FlagEvaluationDetails", "null", "PostHog", "null", "PostHogConfig", "null", "AmplitudeExperiment", "null", "ExperimentClient", "null", "ExperimentConfig", "null", "Variant", "null", "ABTest", "null", "ABTestManager", "null", "RemoteConfigFetcher", "null", "FeatureFlagManager", "null", "FeatureFlagClient", "null", "FeatureFlagService", "null", "ToggleManager", "null", "Gatekeeper", "null", "Scope", "null", "ConfigClient", "null", "RemoteConfigRepository", "null", "DevCycleClient", "null", "DevCycleOptions", "null", "DevCycleUser", "null", "EppoClient", "null", "Hypertune", "null", "VWO", "null", "ABSmartly", "null", "Kameleoon", "null", "Treatment", "null", "Gate", "null", "FeatureGateManager", "null", "RemoteConfigDataSource", "null", "null", "Config", "null", "null", "null", "null", "def", "true"),
            keywords("FirebaseRemoteConfig a0 = null; RemoteConfig a1 = null; FirebaseRemoteConfigSettings a2 = null; RemoteConfigSettings a3 = null; ConfigUpdate a4 = null; ConfigUpdateListener a5 = null; FirebaseRemoteConfigException a6 = null; FirebaseRemoteConfigFetchThrottledException a7 = null; FirebaseRemoteConfigClientException a8 = null; FirebaseRemoteConfigServerException a9 = null; RemoteConfigComponent a10 = null; FirebaseABTesting a11 = null; ABTesting a12 = null; Experiment a13 = null; FeatureFlag a14 = null; FeatureFlags a15 = null; FeatureToggle a16 = null; FeatureToggles a17 = null; RemoteConfigManager a18 = null; RemoteConfigService a19 = null; RemoteConfigClient a20 = null; RemoteConfigProvider a21 = null; RemoteConfigValue a22 = null; ConfigValue a23 = null; LDClient a24 = null; LDConfig a25 = null; LDUser a26 = null; LDContext a27 = null; LDFlagValue a28 = null; LaunchDarkly a29 = null; SplitClient a30 = null; SplitFactory a31 = null; SplitFactoryBuilder a32 = null; SplitConfig a33 = null; SplitClientConfig a34 = null; SplitTreatment a35 = null; FlagsmithClient a36 = null; Flagsmith a37 = null; ConfigCatClient a38 = null; ConfigCatPreferences a39 = null; ConfigCatHooks a40 = null; PollingMode a41 = null; Statsig a42 = null; StatsigOptions a43 = null; StatsigUser a44 = null; DynamicConfig a45 = null; FeatureGate a46 = null; OptimizelyClient a47 = null; OptimizelyConfig a48 = null; OptimizelyUserContext a49 = null; OptimizelyDecision a50 = null; OptimizelyFactory a51 = null; GrowthBook a52 = null; GrowthBookClient a53 = null; Unleash a54 = null; UnleashConfig a55 = null; UnleashContext a56 = null; FliptClient a57 = null; OpenFeature a58 = null; OpenFeatureAPI a59 = null; EvaluationContext a60 = null; FlagEvaluationOptions a61 = null; FlagEvaluationDetails a62 = null; PostHog a63 = null; PostHogConfig a64 = null; AmplitudeExperiment a65 = null; ExperimentClient a66 = null; ExperimentConfig a67 = null; Variant a68 = null; ABTest a69 = null; ABTestManager a70 = null; RemoteConfigFetcher a71 = null; FeatureFlagManager a72 = null; FeatureFlagClient a73 = null; FeatureFlagService a74 = null; ToggleManager a75 = null; Gatekeeper a76 = null; Scope a77 = null; ConfigClient a78 = null; RemoteConfigRepository a79 = null; DevCycleClient a80 = null; DevCycleOptions a81 = null; DevCycleUser a82 = null; EppoClient a83 = null; Hypertune a84 = null; VWO a85 = null; ABSmartly a86 = null; Kameleoon a87 = null; Treatment a88 = null; Gate a89 = null; FeatureGateManager a90 = null; RemoteConfigDataSource a91 = null; Flag a92 = null; Config a93 = null; android a94 = null; com a95 = null; google a96 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("FirebaseRemoteConfig a0 = null; RemoteConfig a1 = null; FirebaseRemoteConfigSettings a2 = null; RemoteConfigSettings a3 = null; ConfigUpdate a4 = null; ConfigUpdateListener a5 = null; FirebaseRemoteConfigException a6 = null; FirebaseRemoteConfigFetchThrottledException a7 = null; FirebaseRemoteConfigClientException a8 = null; FirebaseRemoteConfigServerException a9 = null; RemoteConfigComponent a10 = null; FirebaseABTesting a11 = null; ABTesting a12 = null; Experiment a13 = null; FeatureFlag a14 = null; FeatureFlags a15 = null; FeatureToggle a16 = null; FeatureToggles a17 = null; RemoteConfigManager a18 = null; RemoteConfigService a19 = null; RemoteConfigClient a20 = null; RemoteConfigProvider a21 = null; RemoteConfigValue a22 = null; ConfigValue a23 = null; LDClient a24 = null; LDConfig a25 = null; LDUser a26 = null; LDContext a27 = null; LDFlagValue a28 = null; LaunchDarkly a29 = null; SplitClient a30 = null; SplitFactory a31 = null; SplitFactoryBuilder a32 = null; SplitConfig a33 = null; SplitClientConfig a34 = null; SplitTreatment a35 = null; FlagsmithClient a36 = null; Flagsmith a37 = null; ConfigCatClient a38 = null; ConfigCatPreferences a39 = null; ConfigCatHooks a40 = null; PollingMode a41 = null; Statsig a42 = null; StatsigOptions a43 = null; StatsigUser a44 = null; DynamicConfig a45 = null; FeatureGate a46 = null; OptimizelyClient a47 = null; OptimizelyConfig a48 = null; OptimizelyUserContext a49 = null; OptimizelyDecision a50 = null; OptimizelyFactory a51 = null; GrowthBook a52 = null; GrowthBookClient a53 = null; Unleash a54 = null; UnleashConfig a55 = null; UnleashContext a56 = null; FliptClient a57 = null; OpenFeature a58 = null; OpenFeatureAPI a59 = null; EvaluationContext a60 = null; FlagEvaluationOptions a61 = null; FlagEvaluationDetails a62 = null; PostHog a63 = null; PostHogConfig a64 = null; AmplitudeExperiment a65 = null; ExperimentClient a66 = null; ExperimentConfig a67 = null; Variant a68 = null; ABTest a69 = null; ABTestManager a70 = null; RemoteConfigFetcher a71 = null; FeatureFlagManager a72 = null; FeatureFlagClient a73 = null; FeatureFlagService a74 = null; ToggleManager a75 = null; Gatekeeper a76 = null; Scope a77 = null; ConfigClient a78 = null; RemoteConfigRepository a79 = null; DevCycleClient a80 = null; DevCycleOptions a81 = null; DevCycleUser a82 = null; EppoClient a83 = null; Hypertune a84 = null; VWO a85 = null; ABSmartly a86 = null; Kameleoon a87 = null; Treatment a88 = null; Gate a89 = null; FeatureGateManager a90 = null; RemoteConfigDataSource a91 = null; Flag a92 = null; Config a93 = null; android a94 = null; com a95 = null; google a96 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("FirebaseRemoteConfig", "null", "LDClient", "null", "def", "true"),
            keywords("FirebaseRemoteConfig a = null; LDClient b = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("FirebaseRemoteConfig a = null; LDClient b = null; def y = true", SyntaxLanguage.GROOVY)
        )
    }

    @Test
    fun flag335ObjcHtmlPythonConfirm() {
        // v0.1.335 flag audit: ObjC FIRRemoteConfig and FIRRemoteConfigSettings dye; HTML input and type dye as before, Python RemoteConfig stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("FIRRemoteConfig", "nil", "FIRRemoteConfigSettings", "nil", "FIRRemoteConfigValue", "nil", "FIRRemoteConfigUpdate", "nil", "FIRRemoteConfigSource", "nil", "FIRRemoteConfigFetchStatus", "nil", "FIRRemoteConfigFetchAndActivateStatus", "nil", "RemoteConfig", "nil", "LDClient", "nil", "LDConfig", "nil", "LDUser", "nil", "LDContext", "nil", "LaunchDarkly", "nil", "SplitClient", "nil", "SplitFactory", "nil", "FlagsmithClient", "nil", "ConfigCatClient", "nil", "Statsig", "nil", "OptimizelyClient", "nil", "GrowthBook", "nil", "Unleash", "nil", "OpenFeature", "nil", "FeatureFlag", "nil", "FeatureFlags", "nil", "FeatureToggle", "nil", "RemoteConfigManager", "nil", "ABTest", "nil", "Experiment", "nil", "Variant", "nil", "PostHog", "nil", "DevCycleClient", "nil", "AmplitudeExperiment", "nil", "FliptClient", "nil", "UIApplication", "nil", "nil", "Config", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("FIRRemoteConfig *a0 = nil; FIRRemoteConfigSettings *a1 = nil; FIRRemoteConfigValue *a2 = nil; FIRRemoteConfigUpdate *a3 = nil; FIRRemoteConfigSource *a4 = nil; FIRRemoteConfigFetchStatus *a5 = nil; FIRRemoteConfigFetchAndActivateStatus *a6 = nil; RemoteConfig *a7 = nil; LDClient *a8 = nil; LDConfig *a9 = nil; LDUser *a10 = nil; LDContext *a11 = nil; LaunchDarkly *a12 = nil; SplitClient *a13 = nil; SplitFactory *a14 = nil; FlagsmithClient *a15 = nil; ConfigCatClient *a16 = nil; Statsig *a17 = nil; OptimizelyClient *a18 = nil; GrowthBook *a19 = nil; Unleash *a20 = nil; OpenFeature *a21 = nil; FeatureFlag *a22 = nil; FeatureFlags *a23 = nil; FeatureToggle *a24 = nil; RemoteConfigManager *a25 = nil; ABTest *a26 = nil; Experiment *a27 = nil; Variant *a28 = nil; PostHog *a29 = nil; DevCycleClient *a30 = nil; AmplitudeExperiment *a31 = nil; FliptClient *a32 = nil; UIApplication *a33 = nil; Flag *a34 = nil; Config *a35 = nil; Firebase *a36 = nil; RemoteConfigKit *a37 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("FIRRemoteConfig *a0 = nil; FIRRemoteConfigSettings *a1 = nil; FIRRemoteConfigValue *a2 = nil; FIRRemoteConfigUpdate *a3 = nil; FIRRemoteConfigSource *a4 = nil; FIRRemoteConfigFetchStatus *a5 = nil; FIRRemoteConfigFetchAndActivateStatus *a6 = nil; RemoteConfig *a7 = nil; LDClient *a8 = nil; LDConfig *a9 = nil; LDUser *a10 = nil; LDContext *a11 = nil; LaunchDarkly *a12 = nil; SplitClient *a13 = nil; SplitFactory *a14 = nil; FlagsmithClient *a15 = nil; ConfigCatClient *a16 = nil; Statsig *a17 = nil; OptimizelyClient *a18 = nil; GrowthBook *a19 = nil; Unleash *a20 = nil; OpenFeature *a21 = nil; FeatureFlag *a22 = nil; FeatureFlags *a23 = nil; FeatureToggle *a24 = nil; RemoteConfigManager *a25 = nil; ABTest *a26 = nil; Experiment *a27 = nil; Variant *a28 = nil; PostHog *a29 = nil; DevCycleClient *a30 = nil; AmplitudeExperiment *a31 = nil; FliptClient *a32 = nil; UIApplication *a33 = nil; Flag *a34 = nil; Config *a35 = nil; Firebase *a36 = nil; RemoteConfigKit *a37 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("FIRRemoteConfig", "nil", "FIRRemoteConfigSettings", "nil", "BOOL", "YES"),
            keywords("FIRRemoteConfig *a = nil; FIRRemoteConfigSettings *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("FIRRemoteConfig *a = nil; FIRRemoteConfigSettings *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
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
            keywords("a = RemoteConfig\nb = LaunchDarkly\nc = FeatureFlag\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = RemoteConfig\nb = LaunchDarkly\nc = FeatureFlag\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = RemoteConfig\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = RemoteConfig\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: RemoteConfig = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: RemoteConfig = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 335\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 335\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 335\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 335\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = RemoteConfig\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = RemoteConfig\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 335; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 335; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 335\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 335\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 335\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 335\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 335; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 335; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 335; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 335; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("FirebaseRemoteConfig true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("FirebaseRemoteConfig true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("FirebaseRemoteConfig true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("FirebaseRemoteConfig true", SyntaxLanguage.PLAIN)
        )
    }
}
