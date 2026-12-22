package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguagePrivacyTest: privacy audit tests
 * in v0.1.425 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguagePrivacyTest {

    @Test
    fun privacy425KotlinJavaScala() {
        // v0.1.425 privacy audit: Kotlin PrivacySandbox and TopicsManager, Java AdSelectionManager, Scala PrivacySandbox, Builder dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "Builder", "val", "SDK_INT", "val", "PrivacySandbox", "val", "AdServices", "val", "TopicsManager", "val", "getTopics", "val", "GetTopicsRequest", "val", "GetTopicsResponse", "val", "Topic", "val", "getTopicId", "val", "getTaxonomyVersion", "val", "getModelVersion", "val", "AdSelectionManager", "val", "selectAds", "val", "reportImpression", "val", "reportEvent", "val", "CustomAudienceManager", "val", "joinCustomAudience", "val", "leaveCustomAudience", "val", "CustomAudience", "val", "AdSelectionConfig", "val", "AdSelectionFromOutcomesConfig", "val", "AdTechIdentifier", "val", "AdSelectionOutcome", "val", "AdSelectionSignals", "val", "TrustedBiddingData", "val", "AdData", "val", "getAdSelectionData", "val", "persistAdSelectionData", "val", "updateAdCounterHistogram", "val", "getDailyUpdateUri", "val", "getBiddingLogicUri", "val", "getTrustedBiddingData", "val", "getUserBiddingSignals", "val", "getCustomAudienceBuyer", "val", "getPerBuyerSignals", "val", "getSellerSignals", "val", "getContextualSignals", "val", "getRenderUri", "val", "AttributionSource", "val", "AttributionManager", "val", "registerSource", "val", "registerTrigger", "val", "MeasurementManager", "val", "deleteRegistrations", "val", "getMeasurementApiStatus", "val", "registerWebSource", "val", "registerWebTrigger", "val", "WebSourceParams", "val", "WebTriggerParams", "val", "MEASUREMENT_API_STATE_ENABLED", "val", "MEASUREMENT_API_STATE_DISABLED", "val", "Fledge", "val", "ProtectedAudience", "val", "AttributionReporting", "val", "PrivacyManifest", "val", "dataSafety", "val", "DataSafety", "val", "privacyLabel", "val", "PrivacyLabel", "val", "AppPrivacy", "val", "trackingTransparency", "val", "AppTrackingTransparency", "val", "AppSetId", "val", "getAppSetIdInfo", "val", "AppSetIdInfo", "val", "AdvertisingIdClient", "val", "getAdvertisingIdInfo", "val", "isLimitAdTrackingEnabled", "val", "AdIdManager", "val", "getAdId", "val", "PrivacyDashboard", "val", "dataAccess", "val", "PermissionUsage", "val", "getPermissionUsages", "val", "PermissionUsages", "val", "val", "data", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: Builder = x; val a1: SDK_INT = x; val a2: PrivacySandbox = x; val a3: AdServices = x; val a4: TopicsManager = x; val a5: getTopics = x; val a6: GetTopicsRequest = x; val a7: GetTopicsResponse = x; val a8: Topic = x; val a9: getTopicId = x; val a10: getTaxonomyVersion = x; val a11: getModelVersion = x; val a12: AdSelectionManager = x; val a13: selectAds = x; val a14: reportImpression = x; val a15: reportEvent = x; val a16: CustomAudienceManager = x; val a17: joinCustomAudience = x; val a18: leaveCustomAudience = x; val a19: CustomAudience = x; val a20: AdSelectionConfig = x; val a21: AdSelectionFromOutcomesConfig = x; val a22: AdTechIdentifier = x; val a23: AdSelectionOutcome = x; val a24: AdSelectionSignals = x; val a25: TrustedBiddingData = x; val a26: AdData = x; val a27: getAdSelectionData = x; val a28: persistAdSelectionData = x; val a29: updateAdCounterHistogram = x; val a30: getDailyUpdateUri = x; val a31: getBiddingLogicUri = x; val a32: getTrustedBiddingData = x; val a33: getUserBiddingSignals = x; val a34: getCustomAudienceBuyer = x; val a35: getPerBuyerSignals = x; val a36: getSellerSignals = x; val a37: getContextualSignals = x; val a38: getRenderUri = x; val a39: AttributionSource = x; val a40: AttributionManager = x; val a41: registerSource = x; val a42: registerTrigger = x; val a43: MeasurementManager = x; val a44: deleteRegistrations = x; val a45: getMeasurementApiStatus = x; val a46: registerWebSource = x; val a47: registerWebTrigger = x; val a48: WebSourceParams = x; val a49: WebTriggerParams = x; val a50: MEASUREMENT_API_STATE_ENABLED = x; val a51: MEASUREMENT_API_STATE_DISABLED = x; val a52: Fledge = x; val a53: ProtectedAudience = x; val a54: AttributionReporting = x; val a55: PrivacyManifest = x; val a56: dataSafety = x; val a57: DataSafety = x; val a58: privacyLabel = x; val a59: PrivacyLabel = x; val a60: AppPrivacy = x; val a61: trackingTransparency = x; val a62: AppTrackingTransparency = x; val a63: AppSetId = x; val a64: getAppSetIdInfo = x; val a65: AppSetIdInfo = x; val a66: AdvertisingIdClient = x; val a67: getAdvertisingIdInfo = x; val a68: isLimitAdTrackingEnabled = x; val a69: AdIdManager = x; val a70: getAdId = x; val a71: PrivacyDashboard = x; val a72: dataAccess = x; val a73: PermissionUsage = x; val a74: getPermissionUsages = x; val a75: PermissionUsages = x; val a76: privacy = x; val a77: data = x; val a78: tracking = x; val a79: ad = x; val a80: ads = x; val a81: android = x; val a82: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: Builder = x; val a1: SDK_INT = x; val a2: PrivacySandbox = x; val a3: AdServices = x; val a4: TopicsManager = x; val a5: getTopics = x; val a6: GetTopicsRequest = x; val a7: GetTopicsResponse = x; val a8: Topic = x; val a9: getTopicId = x; val a10: getTaxonomyVersion = x; val a11: getModelVersion = x; val a12: AdSelectionManager = x; val a13: selectAds = x; val a14: reportImpression = x; val a15: reportEvent = x; val a16: CustomAudienceManager = x; val a17: joinCustomAudience = x; val a18: leaveCustomAudience = x; val a19: CustomAudience = x; val a20: AdSelectionConfig = x; val a21: AdSelectionFromOutcomesConfig = x; val a22: AdTechIdentifier = x; val a23: AdSelectionOutcome = x; val a24: AdSelectionSignals = x; val a25: TrustedBiddingData = x; val a26: AdData = x; val a27: getAdSelectionData = x; val a28: persistAdSelectionData = x; val a29: updateAdCounterHistogram = x; val a30: getDailyUpdateUri = x; val a31: getBiddingLogicUri = x; val a32: getTrustedBiddingData = x; val a33: getUserBiddingSignals = x; val a34: getCustomAudienceBuyer = x; val a35: getPerBuyerSignals = x; val a36: getSellerSignals = x; val a37: getContextualSignals = x; val a38: getRenderUri = x; val a39: AttributionSource = x; val a40: AttributionManager = x; val a41: registerSource = x; val a42: registerTrigger = x; val a43: MeasurementManager = x; val a44: deleteRegistrations = x; val a45: getMeasurementApiStatus = x; val a46: registerWebSource = x; val a47: registerWebTrigger = x; val a48: WebSourceParams = x; val a49: WebTriggerParams = x; val a50: MEASUREMENT_API_STATE_ENABLED = x; val a51: MEASUREMENT_API_STATE_DISABLED = x; val a52: Fledge = x; val a53: ProtectedAudience = x; val a54: AttributionReporting = x; val a55: PrivacyManifest = x; val a56: dataSafety = x; val a57: DataSafety = x; val a58: privacyLabel = x; val a59: PrivacyLabel = x; val a60: AppPrivacy = x; val a61: trackingTransparency = x; val a62: AppTrackingTransparency = x; val a63: AppSetId = x; val a64: getAppSetIdInfo = x; val a65: AppSetIdInfo = x; val a66: AdvertisingIdClient = x; val a67: getAdvertisingIdInfo = x; val a68: isLimitAdTrackingEnabled = x; val a69: AdIdManager = x; val a70: getAdId = x; val a71: PrivacyDashboard = x; val a72: dataAccess = x; val a73: PermissionUsage = x; val a74: getPermissionUsages = x; val a75: PermissionUsages = x; val a76: privacy = x; val a77: data = x; val a78: tracking = x; val a79: ad = x; val a80: ads = x; val a81: android = x; val a82: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "data", "val", "val", "val", "val", "val", "val", "Builder", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: privacySandbox = x; val a1: adServices = x; val a2: topicsManager = x; val a3: customAudience = x; val a4: adSelection = x; val a5: attribution = x; val a6: privacyManifest = x; val a7: NSPrivacyAccessedAPITypes = x; val a8: NSPrivacyCollectedDataTypes = x; val a9: NSPrivacyTracking = x; val a10: NSPrivacyTrackingDomains = x; val a11: requestTrackingAuthorization = x; val a12: ATTrackingManager = x; val a13: advertisingIdentifier = x; val a14: identifierForVendor = x; val a15: ASIdentifierManager = x; val a16: trackingAuthorizationStatus = x; val a17: isAdvertisingTrackingEnabled = x; val a18: setAdsPersonalizationEnabled = x; val a19: isAdsPersonalizationEnabled = x; val a20: AdServicesManager = x; val a21: getAdServicesState = x; val a22: privacy = x; val a23: data = x; val a24: tracking = x; val a25: ad = x; val a26: ads = x; val a27: android = x; val a28: androidx = x; val a29: Builder = x; val a30: SCOPE_APP = x; val a31: SCOPE_DEVELOPER = x; val a32: getId = x; val a33: getName = x; val a34: getBuyer = x; val a35: getAds = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: privacySandbox = x; val a1: adServices = x; val a2: topicsManager = x; val a3: customAudience = x; val a4: adSelection = x; val a5: attribution = x; val a6: privacyManifest = x; val a7: NSPrivacyAccessedAPITypes = x; val a8: NSPrivacyCollectedDataTypes = x; val a9: NSPrivacyTracking = x; val a10: NSPrivacyTrackingDomains = x; val a11: requestTrackingAuthorization = x; val a12: ATTrackingManager = x; val a13: advertisingIdentifier = x; val a14: identifierForVendor = x; val a15: ASIdentifierManager = x; val a16: trackingAuthorizationStatus = x; val a17: isAdvertisingTrackingEnabled = x; val a18: setAdsPersonalizationEnabled = x; val a19: isAdsPersonalizationEnabled = x; val a20: AdServicesManager = x; val a21: getAdServicesState = x; val a22: privacy = x; val a23: data = x; val a24: tracking = x; val a25: ad = x; val a26: ads = x; val a27: android = x; val a28: androidx = x; val a29: Builder = x; val a30: SCOPE_APP = x; val a31: SCOPE_DEVELOPER = x; val a32: getId = x; val a33: getName = x; val a34: getBuyer = x; val a35: getAds = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("Builder", "null", "SDK_INT", "null", "PrivacySandbox", "null", "AdServices", "null", "TopicsManager", "null", "getTopics", "null", "GetTopicsRequest", "null", "GetTopicsResponse", "null", "Topic", "null", "getTopicId", "null", "getTaxonomyVersion", "null", "getModelVersion", "null", "AdSelectionManager", "null", "selectAds", "null", "reportImpression", "null", "reportEvent", "null", "CustomAudienceManager", "null", "joinCustomAudience", "null", "leaveCustomAudience", "null", "CustomAudience", "null", "AdSelectionConfig", "null", "AdSelectionFromOutcomesConfig", "null", "AdTechIdentifier", "null", "AdSelectionOutcome", "null", "AdSelectionSignals", "null", "TrustedBiddingData", "null", "AdData", "null", "getAdSelectionData", "null", "persistAdSelectionData", "null", "updateAdCounterHistogram", "null", "getDailyUpdateUri", "null", "getBiddingLogicUri", "null", "getTrustedBiddingData", "null", "getUserBiddingSignals", "null", "getCustomAudienceBuyer", "null", "getPerBuyerSignals", "null", "getSellerSignals", "null", "getContextualSignals", "null", "getRenderUri", "null", "AttributionSource", "null", "AttributionManager", "null", "registerSource", "null", "registerTrigger", "null", "MeasurementManager", "null", "deleteRegistrations", "null", "getMeasurementApiStatus", "null", "registerWebSource", "null", "registerWebTrigger", "null", "WebSourceParams", "null", "WebTriggerParams", "null", "MEASUREMENT_API_STATE_ENABLED", "null", "MEASUREMENT_API_STATE_DISABLED", "null", "Fledge", "null", "ProtectedAudience", "null", "AttributionReporting", "null", "PrivacyManifest", "null", "dataSafety", "null", "DataSafety", "null", "privacyLabel", "null", "PrivacyLabel", "null", "AppPrivacy", "null", "trackingTransparency", "null", "AppTrackingTransparency", "null", "AppSetId", "null", "getAppSetIdInfo", "null", "AppSetIdInfo", "null", "AdvertisingIdClient", "null", "getAdvertisingIdInfo", "null", "isLimitAdTrackingEnabled", "null", "AdIdManager", "null", "getAdId", "null", "PrivacyDashboard", "null", "dataAccess", "null", "PermissionUsage", "null", "getPermissionUsages", "null", "PermissionUsages", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("Builder a0 = null; SDK_INT a1 = null; PrivacySandbox a2 = null; AdServices a3 = null; TopicsManager a4 = null; getTopics a5 = null; GetTopicsRequest a6 = null; GetTopicsResponse a7 = null; Topic a8 = null; getTopicId a9 = null; getTaxonomyVersion a10 = null; getModelVersion a11 = null; AdSelectionManager a12 = null; selectAds a13 = null; reportImpression a14 = null; reportEvent a15 = null; CustomAudienceManager a16 = null; joinCustomAudience a17 = null; leaveCustomAudience a18 = null; CustomAudience a19 = null; AdSelectionConfig a20 = null; AdSelectionFromOutcomesConfig a21 = null; AdTechIdentifier a22 = null; AdSelectionOutcome a23 = null; AdSelectionSignals a24 = null; TrustedBiddingData a25 = null; AdData a26 = null; getAdSelectionData a27 = null; persistAdSelectionData a28 = null; updateAdCounterHistogram a29 = null; getDailyUpdateUri a30 = null; getBiddingLogicUri a31 = null; getTrustedBiddingData a32 = null; getUserBiddingSignals a33 = null; getCustomAudienceBuyer a34 = null; getPerBuyerSignals a35 = null; getSellerSignals a36 = null; getContextualSignals a37 = null; getRenderUri a38 = null; AttributionSource a39 = null; AttributionManager a40 = null; registerSource a41 = null; registerTrigger a42 = null; MeasurementManager a43 = null; deleteRegistrations a44 = null; getMeasurementApiStatus a45 = null; registerWebSource a46 = null; registerWebTrigger a47 = null; WebSourceParams a48 = null; WebTriggerParams a49 = null; MEASUREMENT_API_STATE_ENABLED a50 = null; MEASUREMENT_API_STATE_DISABLED a51 = null; Fledge a52 = null; ProtectedAudience a53 = null; AttributionReporting a54 = null; PrivacyManifest a55 = null; dataSafety a56 = null; DataSafety a57 = null; privacyLabel a58 = null; PrivacyLabel a59 = null; AppPrivacy a60 = null; trackingTransparency a61 = null; AppTrackingTransparency a62 = null; AppSetId a63 = null; getAppSetIdInfo a64 = null; AppSetIdInfo a65 = null; AdvertisingIdClient a66 = null; getAdvertisingIdInfo a67 = null; isLimitAdTrackingEnabled a68 = null; AdIdManager a69 = null; getAdId a70 = null; PrivacyDashboard a71 = null; dataAccess a72 = null; PermissionUsage a73 = null; getPermissionUsages a74 = null; PermissionUsages a75 = null; privacy a76 = null; data a77 = null; tracking a78 = null; ad a79 = null; ads a80 = null; android a81 = null; androidx a82 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("Builder a0 = null; SDK_INT a1 = null; PrivacySandbox a2 = null; AdServices a3 = null; TopicsManager a4 = null; getTopics a5 = null; GetTopicsRequest a6 = null; GetTopicsResponse a7 = null; Topic a8 = null; getTopicId a9 = null; getTaxonomyVersion a10 = null; getModelVersion a11 = null; AdSelectionManager a12 = null; selectAds a13 = null; reportImpression a14 = null; reportEvent a15 = null; CustomAudienceManager a16 = null; joinCustomAudience a17 = null; leaveCustomAudience a18 = null; CustomAudience a19 = null; AdSelectionConfig a20 = null; AdSelectionFromOutcomesConfig a21 = null; AdTechIdentifier a22 = null; AdSelectionOutcome a23 = null; AdSelectionSignals a24 = null; TrustedBiddingData a25 = null; AdData a26 = null; getAdSelectionData a27 = null; persistAdSelectionData a28 = null; updateAdCounterHistogram a29 = null; getDailyUpdateUri a30 = null; getBiddingLogicUri a31 = null; getTrustedBiddingData a32 = null; getUserBiddingSignals a33 = null; getCustomAudienceBuyer a34 = null; getPerBuyerSignals a35 = null; getSellerSignals a36 = null; getContextualSignals a37 = null; getRenderUri a38 = null; AttributionSource a39 = null; AttributionManager a40 = null; registerSource a41 = null; registerTrigger a42 = null; MeasurementManager a43 = null; deleteRegistrations a44 = null; getMeasurementApiStatus a45 = null; registerWebSource a46 = null; registerWebTrigger a47 = null; WebSourceParams a48 = null; WebTriggerParams a49 = null; MEASUREMENT_API_STATE_ENABLED a50 = null; MEASUREMENT_API_STATE_DISABLED a51 = null; Fledge a52 = null; ProtectedAudience a53 = null; AttributionReporting a54 = null; PrivacyManifest a55 = null; dataSafety a56 = null; DataSafety a57 = null; privacyLabel a58 = null; PrivacyLabel a59 = null; AppPrivacy a60 = null; trackingTransparency a61 = null; AppTrackingTransparency a62 = null; AppSetId a63 = null; getAppSetIdInfo a64 = null; AppSetIdInfo a65 = null; AdvertisingIdClient a66 = null; getAdvertisingIdInfo a67 = null; isLimitAdTrackingEnabled a68 = null; AdIdManager a69 = null; getAdId a70 = null; PrivacyDashboard a71 = null; dataAccess a72 = null; PermissionUsage a73 = null; getPermissionUsages a74 = null; PermissionUsages a75 = null; privacy a76 = null; data a77 = null; tracking a78 = null; ad a79 = null; ads a80 = null; android a81 = null; androidx a82 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "Builder", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("privacySandbox a0 = null; adServices a1 = null; topicsManager a2 = null; customAudience a3 = null; adSelection a4 = null; attribution a5 = null; privacyManifest a6 = null; NSPrivacyAccessedAPITypes a7 = null; NSPrivacyCollectedDataTypes a8 = null; NSPrivacyTracking a9 = null; NSPrivacyTrackingDomains a10 = null; requestTrackingAuthorization a11 = null; ATTrackingManager a12 = null; advertisingIdentifier a13 = null; identifierForVendor a14 = null; ASIdentifierManager a15 = null; trackingAuthorizationStatus a16 = null; isAdvertisingTrackingEnabled a17 = null; setAdsPersonalizationEnabled a18 = null; isAdsPersonalizationEnabled a19 = null; AdServicesManager a20 = null; getAdServicesState a21 = null; privacy a22 = null; data a23 = null; tracking a24 = null; ad a25 = null; ads a26 = null; android a27 = null; androidx a28 = null; Builder a29 = null; SCOPE_APP a30 = null; SCOPE_DEVELOPER a31 = null; getId a32 = null; getName a33 = null; getBuyer a34 = null; getAds a35 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("privacySandbox a0 = null; adServices a1 = null; topicsManager a2 = null; customAudience a3 = null; adSelection a4 = null; attribution a5 = null; privacyManifest a6 = null; NSPrivacyAccessedAPITypes a7 = null; NSPrivacyCollectedDataTypes a8 = null; NSPrivacyTracking a9 = null; NSPrivacyTrackingDomains a10 = null; requestTrackingAuthorization a11 = null; ATTrackingManager a12 = null; advertisingIdentifier a13 = null; identifierForVendor a14 = null; ASIdentifierManager a15 = null; trackingAuthorizationStatus a16 = null; isAdvertisingTrackingEnabled a17 = null; setAdsPersonalizationEnabled a18 = null; isAdsPersonalizationEnabled a19 = null; AdServicesManager a20 = null; getAdServicesState a21 = null; privacy a22 = null; data a23 = null; tracking a24 = null; ad a25 = null; ads a26 = null; android a27 = null; androidx a28 = null; Builder a29 = null; SCOPE_APP a30 = null; SCOPE_DEVELOPER a31 = null; getId a32 = null; getName a33 = null; getBuyer a34 = null; getAds a35 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "Builder", "null", "val", "SDK_INT", "null", "val", "PrivacySandbox", "null", "val", "AdServices", "null", "val", "TopicsManager", "null", "val", "getTopics", "null", "val", "GetTopicsRequest", "null", "val", "GetTopicsResponse", "null", "val", "Topic", "null", "val", "getTopicId", "null", "val", "getTaxonomyVersion", "null", "val", "getModelVersion", "null", "val", "AdSelectionManager", "null", "val", "selectAds", "null", "val", "reportImpression", "null", "val", "reportEvent", "null", "val", "CustomAudienceManager", "null", "val", "joinCustomAudience", "null", "val", "leaveCustomAudience", "null", "val", "CustomAudience", "null", "val", "AdSelectionConfig", "null", "val", "AdSelectionFromOutcomesConfig", "null", "val", "AdTechIdentifier", "null", "val", "AdSelectionOutcome", "null", "val", "AdSelectionSignals", "null", "val", "TrustedBiddingData", "null", "val", "AdData", "null", "val", "getAdSelectionData", "null", "val", "persistAdSelectionData", "null", "val", "updateAdCounterHistogram", "null", "val", "getDailyUpdateUri", "null", "val", "getBiddingLogicUri", "null", "val", "getTrustedBiddingData", "null", "val", "getUserBiddingSignals", "null", "val", "getCustomAudienceBuyer", "null", "val", "getPerBuyerSignals", "null", "val", "getSellerSignals", "null", "val", "getContextualSignals", "null", "val", "getRenderUri", "null", "val", "AttributionSource", "null", "val", "AttributionManager", "null", "val", "registerSource", "null", "val", "registerTrigger", "null", "val", "MeasurementManager", "null", "val", "deleteRegistrations", "null", "val", "getMeasurementApiStatus", "null", "val", "registerWebSource", "null", "val", "registerWebTrigger", "null", "val", "WebSourceParams", "null", "val", "WebTriggerParams", "null", "val", "MEASUREMENT_API_STATE_ENABLED", "null", "val", "MEASUREMENT_API_STATE_DISABLED", "null", "val", "Fledge", "null", "val", "ProtectedAudience", "null", "val", "AttributionReporting", "null", "val", "PrivacyManifest", "null", "val", "dataSafety", "null", "val", "DataSafety", "null", "val", "privacyLabel", "null", "val", "PrivacyLabel", "null", "val", "AppPrivacy", "null", "val", "trackingTransparency", "null", "val", "AppTrackingTransparency", "null", "val", "AppSetId", "null", "val", "getAppSetIdInfo", "null", "val", "AppSetIdInfo", "null", "val", "AdvertisingIdClient", "null", "val", "getAdvertisingIdInfo", "null", "val", "isLimitAdTrackingEnabled", "null", "val", "AdIdManager", "null", "val", "getAdId", "null", "val", "PrivacyDashboard", "null", "val", "dataAccess", "null", "val", "PermissionUsage", "null", "val", "getPermissionUsages", "null", "val", "PermissionUsages", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: Builder = null; val a1: SDK_INT = null; val a2: PrivacySandbox = null; val a3: AdServices = null; val a4: TopicsManager = null; val a5: getTopics = null; val a6: GetTopicsRequest = null; val a7: GetTopicsResponse = null; val a8: Topic = null; val a9: getTopicId = null; val a10: getTaxonomyVersion = null; val a11: getModelVersion = null; val a12: AdSelectionManager = null; val a13: selectAds = null; val a14: reportImpression = null; val a15: reportEvent = null; val a16: CustomAudienceManager = null; val a17: joinCustomAudience = null; val a18: leaveCustomAudience = null; val a19: CustomAudience = null; val a20: AdSelectionConfig = null; val a21: AdSelectionFromOutcomesConfig = null; val a22: AdTechIdentifier = null; val a23: AdSelectionOutcome = null; val a24: AdSelectionSignals = null; val a25: TrustedBiddingData = null; val a26: AdData = null; val a27: getAdSelectionData = null; val a28: persistAdSelectionData = null; val a29: updateAdCounterHistogram = null; val a30: getDailyUpdateUri = null; val a31: getBiddingLogicUri = null; val a32: getTrustedBiddingData = null; val a33: getUserBiddingSignals = null; val a34: getCustomAudienceBuyer = null; val a35: getPerBuyerSignals = null; val a36: getSellerSignals = null; val a37: getContextualSignals = null; val a38: getRenderUri = null; val a39: AttributionSource = null; val a40: AttributionManager = null; val a41: registerSource = null; val a42: registerTrigger = null; val a43: MeasurementManager = null; val a44: deleteRegistrations = null; val a45: getMeasurementApiStatus = null; val a46: registerWebSource = null; val a47: registerWebTrigger = null; val a48: WebSourceParams = null; val a49: WebTriggerParams = null; val a50: MEASUREMENT_API_STATE_ENABLED = null; val a51: MEASUREMENT_API_STATE_DISABLED = null; val a52: Fledge = null; val a53: ProtectedAudience = null; val a54: AttributionReporting = null; val a55: PrivacyManifest = null; val a56: dataSafety = null; val a57: DataSafety = null; val a58: privacyLabel = null; val a59: PrivacyLabel = null; val a60: AppPrivacy = null; val a61: trackingTransparency = null; val a62: AppTrackingTransparency = null; val a63: AppSetId = null; val a64: getAppSetIdInfo = null; val a65: AppSetIdInfo = null; val a66: AdvertisingIdClient = null; val a67: getAdvertisingIdInfo = null; val a68: isLimitAdTrackingEnabled = null; val a69: AdIdManager = null; val a70: getAdId = null; val a71: PrivacyDashboard = null; val a72: dataAccess = null; val a73: PermissionUsage = null; val a74: getPermissionUsages = null; val a75: PermissionUsages = null; val a76: privacy = null; val a77: data = null; val a78: tracking = null; val a79: ad = null; val a80: ads = null; val a81: android = null; val a82: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: Builder = null; val a1: SDK_INT = null; val a2: PrivacySandbox = null; val a3: AdServices = null; val a4: TopicsManager = null; val a5: getTopics = null; val a6: GetTopicsRequest = null; val a7: GetTopicsResponse = null; val a8: Topic = null; val a9: getTopicId = null; val a10: getTaxonomyVersion = null; val a11: getModelVersion = null; val a12: AdSelectionManager = null; val a13: selectAds = null; val a14: reportImpression = null; val a15: reportEvent = null; val a16: CustomAudienceManager = null; val a17: joinCustomAudience = null; val a18: leaveCustomAudience = null; val a19: CustomAudience = null; val a20: AdSelectionConfig = null; val a21: AdSelectionFromOutcomesConfig = null; val a22: AdTechIdentifier = null; val a23: AdSelectionOutcome = null; val a24: AdSelectionSignals = null; val a25: TrustedBiddingData = null; val a26: AdData = null; val a27: getAdSelectionData = null; val a28: persistAdSelectionData = null; val a29: updateAdCounterHistogram = null; val a30: getDailyUpdateUri = null; val a31: getBiddingLogicUri = null; val a32: getTrustedBiddingData = null; val a33: getUserBiddingSignals = null; val a34: getCustomAudienceBuyer = null; val a35: getPerBuyerSignals = null; val a36: getSellerSignals = null; val a37: getContextualSignals = null; val a38: getRenderUri = null; val a39: AttributionSource = null; val a40: AttributionManager = null; val a41: registerSource = null; val a42: registerTrigger = null; val a43: MeasurementManager = null; val a44: deleteRegistrations = null; val a45: getMeasurementApiStatus = null; val a46: registerWebSource = null; val a47: registerWebTrigger = null; val a48: WebSourceParams = null; val a49: WebTriggerParams = null; val a50: MEASUREMENT_API_STATE_ENABLED = null; val a51: MEASUREMENT_API_STATE_DISABLED = null; val a52: Fledge = null; val a53: ProtectedAudience = null; val a54: AttributionReporting = null; val a55: PrivacyManifest = null; val a56: dataSafety = null; val a57: DataSafety = null; val a58: privacyLabel = null; val a59: PrivacyLabel = null; val a60: AppPrivacy = null; val a61: trackingTransparency = null; val a62: AppTrackingTransparency = null; val a63: AppSetId = null; val a64: getAppSetIdInfo = null; val a65: AppSetIdInfo = null; val a66: AdvertisingIdClient = null; val a67: getAdvertisingIdInfo = null; val a68: isLimitAdTrackingEnabled = null; val a69: AdIdManager = null; val a70: getAdId = null; val a71: PrivacyDashboard = null; val a72: dataAccess = null; val a73: PermissionUsage = null; val a74: getPermissionUsages = null; val a75: PermissionUsages = null; val a76: privacy = null; val a77: data = null; val a78: tracking = null; val a79: ad = null; val a80: ads = null; val a81: android = null; val a82: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "Builder", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: privacySandbox = null; val a1: adServices = null; val a2: topicsManager = null; val a3: customAudience = null; val a4: adSelection = null; val a5: attribution = null; val a6: privacyManifest = null; val a7: NSPrivacyAccessedAPITypes = null; val a8: NSPrivacyCollectedDataTypes = null; val a9: NSPrivacyTracking = null; val a10: NSPrivacyTrackingDomains = null; val a11: requestTrackingAuthorization = null; val a12: ATTrackingManager = null; val a13: advertisingIdentifier = null; val a14: identifierForVendor = null; val a15: ASIdentifierManager = null; val a16: trackingAuthorizationStatus = null; val a17: isAdvertisingTrackingEnabled = null; val a18: setAdsPersonalizationEnabled = null; val a19: isAdsPersonalizationEnabled = null; val a20: AdServicesManager = null; val a21: getAdServicesState = null; val a22: privacy = null; val a23: data = null; val a24: tracking = null; val a25: ad = null; val a26: ads = null; val a27: android = null; val a28: androidx = null; val a29: Builder = null; val a30: SCOPE_APP = null; val a31: SCOPE_DEVELOPER = null; val a32: getId = null; val a33: getName = null; val a34: getBuyer = null; val a35: getAds = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: privacySandbox = null; val a1: adServices = null; val a2: topicsManager = null; val a3: customAudience = null; val a4: adSelection = null; val a5: attribution = null; val a6: privacyManifest = null; val a7: NSPrivacyAccessedAPITypes = null; val a8: NSPrivacyCollectedDataTypes = null; val a9: NSPrivacyTracking = null; val a10: NSPrivacyTrackingDomains = null; val a11: requestTrackingAuthorization = null; val a12: ATTrackingManager = null; val a13: advertisingIdentifier = null; val a14: identifierForVendor = null; val a15: ASIdentifierManager = null; val a16: trackingAuthorizationStatus = null; val a17: isAdvertisingTrackingEnabled = null; val a18: setAdsPersonalizationEnabled = null; val a19: isAdsPersonalizationEnabled = null; val a20: AdServicesManager = null; val a21: getAdServicesState = null; val a22: privacy = null; val a23: data = null; val a24: tracking = null; val a25: ad = null; val a26: ads = null; val a27: android = null; val a28: androidx = null; val a29: Builder = null; val a30: SCOPE_APP = null; val a31: SCOPE_DEVELOPER = null; val a32: getId = null; val a33: getName = null; val a34: getBuyer = null; val a35: getAds = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun privacy425JsSwiftGroovyObjc() {
        // v0.1.425 privacy audit: JS PrivacySandbox stays plain and window dyes as before, Swift ATTrackingManager dyes as before, Groovy AdSelectionManager dyes, ObjC ATTrackingManager dyes as before.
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
            keywords("const a0 = PrivacySandbox; const a1 = window; const a2 = navigator; const a3 = privacy; const a4 = tracking; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PrivacySandbox; const a1 = window; const a2 = navigator; const a3 = privacy; const a4 = tracking; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = PrivacySandbox; const a1 = window; const a2 = navigator; const a3 = privacy; const a4 = tracking; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PrivacySandbox; const a1 = window; const a2 = navigator; const a3 = privacy; const a4 = tracking; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: PrivacySandbox = x; let a1: window = x; let a2: navigator = x; let a3: privacy = x; let a4: tracking = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PrivacySandbox = x; let a1: window = x; let a2: navigator = x; let a3: privacy = x; let a4: tracking = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: PrivacySandbox = x; let a1: window = x; let a2: navigator = x; let a3: privacy = x; let a4: tracking = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PrivacySandbox = x; let a1: window = x; let a2: navigator = x; let a3: privacy = x; let a4: tracking = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "ATTrackingManager", "var", "var", "var", "identifierForVendor", "var", "var", "var", "var", "var", "PKSecureElementPass", "var", "var", "let", "true"),
            keywords("var a0: ATTrackingManager = x; var a1: requestTrackingAuthorization = x; var a2: advertisingIdentifier = x; var a3: identifierForVendor = x; var a4: ASIdentifierManager = x; var a5: NSPrivacyTracking = x; var a6: NSPrivacyAccessedAPITypes = x; var a7: NSPrivacyCollectedDataTypes = x; var a8: PKSecureElementPass = x; var a9: foundation = x; var a10: privacy = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ATTrackingManager = x; var a1: requestTrackingAuthorization = x; var a2: advertisingIdentifier = x; var a3: identifierForVendor = x; var a4: ASIdentifierManager = x; var a5: NSPrivacyTracking = x; var a6: NSPrivacyAccessedAPITypes = x; var a7: NSPrivacyCollectedDataTypes = x; var a8: PKSecureElementPass = x; var a9: foundation = x; var a10: privacy = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "ATTrackingManager", "var", "var", "var", "identifierForVendor", "var", "var", "var", "var", "var", "PKSecureElementPass", "var", "var", "let", "true"),
            keywords("var a0: ATTrackingManager = x; var a1: requestTrackingAuthorization = x; var a2: advertisingIdentifier = x; var a3: identifierForVendor = x; var a4: ASIdentifierManager = x; var a5: NSPrivacyTracking = x; var a6: NSPrivacyAccessedAPITypes = x; var a7: NSPrivacyCollectedDataTypes = x; var a8: PKSecureElementPass = x; var a9: foundation = x; var a10: privacy = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ATTrackingManager = x; var a1: requestTrackingAuthorization = x; var a2: advertisingIdentifier = x; var a3: identifierForVendor = x; var a4: ASIdentifierManager = x; var a5: NSPrivacyTracking = x; var a6: NSPrivacyAccessedAPITypes = x; var a7: NSPrivacyCollectedDataTypes = x; var a8: PKSecureElementPass = x; var a9: foundation = x; var a10: privacy = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("Builder", "null", "SDK_INT", "null", "PrivacySandbox", "null", "AdServices", "null", "TopicsManager", "null", "getTopics", "null", "GetTopicsRequest", "null", "GetTopicsResponse", "null", "Topic", "null", "getTopicId", "null", "getTaxonomyVersion", "null", "getModelVersion", "null", "AdSelectionManager", "null", "selectAds", "null", "reportImpression", "null", "reportEvent", "null", "CustomAudienceManager", "null", "joinCustomAudience", "null", "leaveCustomAudience", "null", "CustomAudience", "null", "AdSelectionConfig", "null", "AdSelectionFromOutcomesConfig", "null", "AdTechIdentifier", "null", "AdSelectionOutcome", "null", "AdSelectionSignals", "null", "TrustedBiddingData", "null", "AdData", "null", "getAdSelectionData", "null", "persistAdSelectionData", "null", "updateAdCounterHistogram", "null", "getDailyUpdateUri", "null", "getBiddingLogicUri", "null", "getTrustedBiddingData", "null", "getUserBiddingSignals", "null", "getCustomAudienceBuyer", "null", "getPerBuyerSignals", "null", "getSellerSignals", "null", "getContextualSignals", "null", "getRenderUri", "null", "AttributionSource", "null", "AttributionManager", "null", "registerSource", "null", "registerTrigger", "null", "MeasurementManager", "null", "deleteRegistrations", "null", "getMeasurementApiStatus", "null", "registerWebSource", "null", "registerWebTrigger", "null", "WebSourceParams", "null", "WebTriggerParams", "null", "MEASUREMENT_API_STATE_ENABLED", "null", "MEASUREMENT_API_STATE_DISABLED", "null", "Fledge", "null", "ProtectedAudience", "null", "AttributionReporting", "null", "PrivacyManifest", "null", "dataSafety", "null", "DataSafety", "null", "privacyLabel", "null", "PrivacyLabel", "null", "AppPrivacy", "null", "trackingTransparency", "null", "AppTrackingTransparency", "null", "AppSetId", "null", "getAppSetIdInfo", "null", "AppSetIdInfo", "null", "AdvertisingIdClient", "null", "getAdvertisingIdInfo", "null", "isLimitAdTrackingEnabled", "null", "AdIdManager", "null", "getAdId", "null", "PrivacyDashboard", "null", "dataAccess", "null", "PermissionUsage", "null", "getPermissionUsages", "null", "PermissionUsages", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("Builder a0 = null; SDK_INT a1 = null; PrivacySandbox a2 = null; AdServices a3 = null; TopicsManager a4 = null; getTopics a5 = null; GetTopicsRequest a6 = null; GetTopicsResponse a7 = null; Topic a8 = null; getTopicId a9 = null; getTaxonomyVersion a10 = null; getModelVersion a11 = null; AdSelectionManager a12 = null; selectAds a13 = null; reportImpression a14 = null; reportEvent a15 = null; CustomAudienceManager a16 = null; joinCustomAudience a17 = null; leaveCustomAudience a18 = null; CustomAudience a19 = null; AdSelectionConfig a20 = null; AdSelectionFromOutcomesConfig a21 = null; AdTechIdentifier a22 = null; AdSelectionOutcome a23 = null; AdSelectionSignals a24 = null; TrustedBiddingData a25 = null; AdData a26 = null; getAdSelectionData a27 = null; persistAdSelectionData a28 = null; updateAdCounterHistogram a29 = null; getDailyUpdateUri a30 = null; getBiddingLogicUri a31 = null; getTrustedBiddingData a32 = null; getUserBiddingSignals a33 = null; getCustomAudienceBuyer a34 = null; getPerBuyerSignals a35 = null; getSellerSignals a36 = null; getContextualSignals a37 = null; getRenderUri a38 = null; AttributionSource a39 = null; AttributionManager a40 = null; registerSource a41 = null; registerTrigger a42 = null; MeasurementManager a43 = null; deleteRegistrations a44 = null; getMeasurementApiStatus a45 = null; registerWebSource a46 = null; registerWebTrigger a47 = null; WebSourceParams a48 = null; WebTriggerParams a49 = null; MEASUREMENT_API_STATE_ENABLED a50 = null; MEASUREMENT_API_STATE_DISABLED a51 = null; Fledge a52 = null; ProtectedAudience a53 = null; AttributionReporting a54 = null; PrivacyManifest a55 = null; dataSafety a56 = null; DataSafety a57 = null; privacyLabel a58 = null; PrivacyLabel a59 = null; AppPrivacy a60 = null; trackingTransparency a61 = null; AppTrackingTransparency a62 = null; AppSetId a63 = null; getAppSetIdInfo a64 = null; AppSetIdInfo a65 = null; AdvertisingIdClient a66 = null; getAdvertisingIdInfo a67 = null; isLimitAdTrackingEnabled a68 = null; AdIdManager a69 = null; getAdId a70 = null; PrivacyDashboard a71 = null; dataAccess a72 = null; PermissionUsage a73 = null; getPermissionUsages a74 = null; PermissionUsages a75 = null; privacy a76 = null; data a77 = null; tracking a78 = null; ad a79 = null; ads a80 = null; android a81 = null; androidx a82 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("Builder a0 = null; SDK_INT a1 = null; PrivacySandbox a2 = null; AdServices a3 = null; TopicsManager a4 = null; getTopics a5 = null; GetTopicsRequest a6 = null; GetTopicsResponse a7 = null; Topic a8 = null; getTopicId a9 = null; getTaxonomyVersion a10 = null; getModelVersion a11 = null; AdSelectionManager a12 = null; selectAds a13 = null; reportImpression a14 = null; reportEvent a15 = null; CustomAudienceManager a16 = null; joinCustomAudience a17 = null; leaveCustomAudience a18 = null; CustomAudience a19 = null; AdSelectionConfig a20 = null; AdSelectionFromOutcomesConfig a21 = null; AdTechIdentifier a22 = null; AdSelectionOutcome a23 = null; AdSelectionSignals a24 = null; TrustedBiddingData a25 = null; AdData a26 = null; getAdSelectionData a27 = null; persistAdSelectionData a28 = null; updateAdCounterHistogram a29 = null; getDailyUpdateUri a30 = null; getBiddingLogicUri a31 = null; getTrustedBiddingData a32 = null; getUserBiddingSignals a33 = null; getCustomAudienceBuyer a34 = null; getPerBuyerSignals a35 = null; getSellerSignals a36 = null; getContextualSignals a37 = null; getRenderUri a38 = null; AttributionSource a39 = null; AttributionManager a40 = null; registerSource a41 = null; registerTrigger a42 = null; MeasurementManager a43 = null; deleteRegistrations a44 = null; getMeasurementApiStatus a45 = null; registerWebSource a46 = null; registerWebTrigger a47 = null; WebSourceParams a48 = null; WebTriggerParams a49 = null; MEASUREMENT_API_STATE_ENABLED a50 = null; MEASUREMENT_API_STATE_DISABLED a51 = null; Fledge a52 = null; ProtectedAudience a53 = null; AttributionReporting a54 = null; PrivacyManifest a55 = null; dataSafety a56 = null; DataSafety a57 = null; privacyLabel a58 = null; PrivacyLabel a59 = null; AppPrivacy a60 = null; trackingTransparency a61 = null; AppTrackingTransparency a62 = null; AppSetId a63 = null; getAppSetIdInfo a64 = null; AppSetIdInfo a65 = null; AdvertisingIdClient a66 = null; getAdvertisingIdInfo a67 = null; isLimitAdTrackingEnabled a68 = null; AdIdManager a69 = null; getAdId a70 = null; PrivacyDashboard a71 = null; dataAccess a72 = null; PermissionUsage a73 = null; getPermissionUsages a74 = null; PermissionUsages a75 = null; privacy a76 = null; data a77 = null; tracking a78 = null; ad a79 = null; ads a80 = null; android a81 = null; androidx a82 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "Builder", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("privacySandbox a0 = null; adServices a1 = null; topicsManager a2 = null; customAudience a3 = null; adSelection a4 = null; attribution a5 = null; privacyManifest a6 = null; NSPrivacyAccessedAPITypes a7 = null; NSPrivacyCollectedDataTypes a8 = null; NSPrivacyTracking a9 = null; NSPrivacyTrackingDomains a10 = null; requestTrackingAuthorization a11 = null; ATTrackingManager a12 = null; advertisingIdentifier a13 = null; identifierForVendor a14 = null; ASIdentifierManager a15 = null; trackingAuthorizationStatus a16 = null; isAdvertisingTrackingEnabled a17 = null; setAdsPersonalizationEnabled a18 = null; isAdsPersonalizationEnabled a19 = null; AdServicesManager a20 = null; getAdServicesState a21 = null; privacy a22 = null; data a23 = null; tracking a24 = null; ad a25 = null; ads a26 = null; android a27 = null; androidx a28 = null; Builder a29 = null; SCOPE_APP a30 = null; SCOPE_DEVELOPER a31 = null; getId a32 = null; getName a33 = null; getBuyer a34 = null; getAds a35 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("privacySandbox a0 = null; adServices a1 = null; topicsManager a2 = null; customAudience a3 = null; adSelection a4 = null; attribution a5 = null; privacyManifest a6 = null; NSPrivacyAccessedAPITypes a7 = null; NSPrivacyCollectedDataTypes a8 = null; NSPrivacyTracking a9 = null; NSPrivacyTrackingDomains a10 = null; requestTrackingAuthorization a11 = null; ATTrackingManager a12 = null; advertisingIdentifier a13 = null; identifierForVendor a14 = null; ASIdentifierManager a15 = null; trackingAuthorizationStatus a16 = null; isAdvertisingTrackingEnabled a17 = null; setAdsPersonalizationEnabled a18 = null; isAdsPersonalizationEnabled a19 = null; AdServicesManager a20 = null; getAdServicesState a21 = null; privacy a22 = null; data a23 = null; tracking a24 = null; ad a25 = null; ads a26 = null; android a27 = null; androidx a28 = null; Builder a29 = null; SCOPE_APP a30 = null; SCOPE_DEVELOPER a31 = null; getId a32 = null; getName a33 = null; getBuyer a34 = null; getAds a35 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("ATTrackingManager", "nil", "nil", "nil", "identifierForVendor", "nil", "nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("ATTrackingManager *a0 = nil; requestTrackingAuthorization *a1 = nil; advertisingIdentifier *a2 = nil; identifierForVendor *a3 = nil; ASIdentifierManager *a4 = nil; NSPrivacyTracking *a5 = nil; PKSecureElementPass *a6 = nil; foundation *a7 = nil; privacy *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("ATTrackingManager *a0 = nil; requestTrackingAuthorization *a1 = nil; advertisingIdentifier *a2 = nil; identifierForVendor *a3 = nil; ASIdentifierManager *a4 = nil; NSPrivacyTracking *a5 = nil; PKSecureElementPass *a6 = nil; foundation *a7 = nil; privacy *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("ATTrackingManager", "nil", "nil", "nil", "identifierForVendor", "nil", "nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("ATTrackingManager *a0 = nil; requestTrackingAuthorization *a1 = nil; advertisingIdentifier *a2 = nil; identifierForVendor *a3 = nil; ASIdentifierManager *a4 = nil; NSPrivacyTracking *a5 = nil; PKSecureElementPass *a6 = nil; foundation *a7 = nil; privacy *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("ATTrackingManager *a0 = nil; requestTrackingAuthorization *a1 = nil; advertisingIdentifier *a2 = nil; identifierForVendor *a3 = nil; ASIdentifierManager *a4 = nil; NSPrivacyTracking *a5 = nil; PKSecureElementPass *a6 = nil; foundation *a7 = nil; privacy *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun privacy425DartCsHtmlPythonConfirm() {
        // v0.1.425 privacy audit: Dart ImagePicker dyes as before and PrivacySandbox stays plain, C# FileOpenPicker dyes as before; HTML data-privacy and privacy dye as before, Python PrivacySandbox stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: PrivacySandbox = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: privacy = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PrivacySandbox = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: privacy = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: PrivacySandbox = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: privacy = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PrivacySandbox = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: privacy = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("PrivacySandbox a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; privacy a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PrivacySandbox a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; privacy a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("PrivacySandbox a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; privacy a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PrivacySandbox a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; privacy a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-privacy", "privacy", "</div", "<script", "</script"),
            keywords("<div data-privacy=\"secret\" privacy=\"x\"></div><script>const a = privacy;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-privacy=\"secret\" privacy=\"x\"></div><script>const a = privacy;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-privacy", "privacy", "</div", "<script", "</script"),
            keywords("<div data-privacy=\"secret\" privacy=\"x\"></div><script>const a = privacy;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-privacy=\"secret\" privacy=\"x\"></div><script>const a = privacy;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = PrivacySandbox\nb = privacy\nc = tracking\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PrivacySandbox\nb = privacy\nc = tracking\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = PrivacySandbox\nb = privacy\nc = tracking\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PrivacySandbox\nb = privacy\nc = tracking\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: PrivacyScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PrivacyScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 425\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 425\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 425\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 425\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = PrivacyScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PrivacyScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 425; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 425; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 425\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 425\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 425\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 425\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 425; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 425; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 425; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 425; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: PrivacyScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PrivacyScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 425\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 425\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 425\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 425\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = PrivacyScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PrivacyScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 425; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 425; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 425\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 425\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 425\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 425\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 425; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 425; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 425; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 425; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("PrivacyScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PrivacyScreen true", SyntaxLanguage.PLAIN)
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
            keywords("PrivacyScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PrivacyScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
