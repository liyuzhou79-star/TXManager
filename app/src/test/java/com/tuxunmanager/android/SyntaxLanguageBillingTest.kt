package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageBillingTest: billing audit tests
 * in v0.1.428 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageBillingTest {

    @Test
    fun billing428KotlinJavaScala() {
        // v0.1.428 billing audit: Kotlin SubscriptionOfferDetails and PricingPhase, Java SubscriptionOfferDetails, Scala SubscriptionOfferDetails, BillingClient dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "BillingClient", "val", "ProductDetails", "val", "Purchase", "val", "BillingFlowParams", "val", "BillingResult", "val", "PurchasesUpdatedListener", "val", "SubscriptionOfferDetails", "val", "OneTimePurchaseOfferDetails", "val", "PricingPhases", "val", "PricingPhase", "val", "InstallmentPlanDetails", "val", "PrepaidPlanDetails", "val", "ProductDetailsParams", "val", "SubscriptionUpdateParams", "val", "AccountIdentifiers", "val", "InAppMessageParams", "val", "InAppMessageResult", "val", "InAppMessagesUpdatedListener", "val", "QueryProductDetailsResult", "val", "FeatureType", "val", "ProductType", "val", "BillingResponseCode", "val", "SkuType", "val", "PurchaseState", "val", "ReplacementMode", "val", "RecurrenceMode", "val", "launchBillingFlow", "val", "queryProductDetailsAsync", "val", "queryPurchasesAsync", "val", "acknowledgePurchase", "val", "consumeAsync", "val", "startConnection", "val", "endConnection", "val", "showInAppMessages", "val", "getBillingConfigAsync", "val", "showAlternativeBillingOnlyInformationDialog", "val", "createAlternativeBillingOnlyReportingDetailsAsync", "val", "showExternalOfferInformationDialog", "val", "createExternalOfferReportingDetailsAsync", "val", "enablePendingPurchases", "val", "enableAutoServiceReconnection", "val", "setProductDetailsParamsList", "val", "setSubscriptionUpdateParams", "val", "setObfuscatedAccountId", "val", "setObfuscatedProfileId", "val", "setIsOfferPersonalized", "val", "getSubscriptionOfferDetails", "val", "getOneTimePurchaseOfferDetails", "val", "getPricingPhases", "val", "getPricingPhaseList", "val", "getFormattedPrice", "val", "getPriceAmountMicros", "val", "getPriceCurrencyCode", "val", "getBillingPeriod", "val", "getBillingCycleCount", "val", "getRecurrenceMode", "val", "getOfferToken", "val", "getBasePlanId", "val", "getOfferTags", "val", "getPurchaseToken", "val", "getPurchaseTime", "val", "isAcknowledged", "val", "isAutoRenewing", "val", "getAccountIdentifiers", "val", "getObfuscatedAccountId", "val", "getObfuscatedProfileId", "val", "USER_CANCELED", "val", "SERVICE_UNAVAILABLE", "val", "BILLING_UNAVAILABLE", "val", "ITEM_UNAVAILABLE", "val", "DEVELOPER_ERROR", "val", "ITEM_ALREADY_OWNED", "val", "ITEM_NOT_OWNED", "val", "FEATURE_NOT_SUPPORTED", "val", "SERVICE_DISCONNECTED", "val", "INAPP", "val", "SUBS", "val", "PURCHASED", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: BillingClient = x; val a1: ProductDetails = x; val a2: Purchase = x; val a3: BillingFlowParams = x; val a4: BillingResult = x; val a5: PurchasesUpdatedListener = x; val a6: SubscriptionOfferDetails = x; val a7: OneTimePurchaseOfferDetails = x; val a8: PricingPhases = x; val a9: PricingPhase = x; val a10: InstallmentPlanDetails = x; val a11: PrepaidPlanDetails = x; val a12: ProductDetailsParams = x; val a13: SubscriptionUpdateParams = x; val a14: AccountIdentifiers = x; val a15: InAppMessageParams = x; val a16: InAppMessageResult = x; val a17: InAppMessagesUpdatedListener = x; val a18: QueryProductDetailsResult = x; val a19: FeatureType = x; val a20: ProductType = x; val a21: BillingResponseCode = x; val a22: SkuType = x; val a23: PurchaseState = x; val a24: ReplacementMode = x; val a25: RecurrenceMode = x; val a26: launchBillingFlow = x; val a27: queryProductDetailsAsync = x; val a28: queryPurchasesAsync = x; val a29: acknowledgePurchase = x; val a30: consumeAsync = x; val a31: startConnection = x; val a32: endConnection = x; val a33: showInAppMessages = x; val a34: getBillingConfigAsync = x; val a35: showAlternativeBillingOnlyInformationDialog = x; val a36: createAlternativeBillingOnlyReportingDetailsAsync = x; val a37: showExternalOfferInformationDialog = x; val a38: createExternalOfferReportingDetailsAsync = x; val a39: enablePendingPurchases = x; val a40: enableAutoServiceReconnection = x; val a41: setProductDetailsParamsList = x; val a42: setSubscriptionUpdateParams = x; val a43: setObfuscatedAccountId = x; val a44: setObfuscatedProfileId = x; val a45: setIsOfferPersonalized = x; val a46: getSubscriptionOfferDetails = x; val a47: getOneTimePurchaseOfferDetails = x; val a48: getPricingPhases = x; val a49: getPricingPhaseList = x; val a50: getFormattedPrice = x; val a51: getPriceAmountMicros = x; val a52: getPriceCurrencyCode = x; val a53: getBillingPeriod = x; val a54: getBillingCycleCount = x; val a55: getRecurrenceMode = x; val a56: getOfferToken = x; val a57: getBasePlanId = x; val a58: getOfferTags = x; val a59: getPurchaseToken = x; val a60: getPurchaseTime = x; val a61: isAcknowledged = x; val a62: isAutoRenewing = x; val a63: getAccountIdentifiers = x; val a64: getObfuscatedAccountId = x; val a65: getObfuscatedProfileId = x; val a66: USER_CANCELED = x; val a67: SERVICE_UNAVAILABLE = x; val a68: BILLING_UNAVAILABLE = x; val a69: ITEM_UNAVAILABLE = x; val a70: DEVELOPER_ERROR = x; val a71: ITEM_ALREADY_OWNED = x; val a72: ITEM_NOT_OWNED = x; val a73: FEATURE_NOT_SUPPORTED = x; val a74: SERVICE_DISCONNECTED = x; val a75: INAPP = x; val a76: SUBS = x; val a77: PURCHASED = x; val a78: billing = x; val a79: purchase = x; val a80: product = x; val a81: android = x; val a82: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BillingClient = x; val a1: ProductDetails = x; val a2: Purchase = x; val a3: BillingFlowParams = x; val a4: BillingResult = x; val a5: PurchasesUpdatedListener = x; val a6: SubscriptionOfferDetails = x; val a7: OneTimePurchaseOfferDetails = x; val a8: PricingPhases = x; val a9: PricingPhase = x; val a10: InstallmentPlanDetails = x; val a11: PrepaidPlanDetails = x; val a12: ProductDetailsParams = x; val a13: SubscriptionUpdateParams = x; val a14: AccountIdentifiers = x; val a15: InAppMessageParams = x; val a16: InAppMessageResult = x; val a17: InAppMessagesUpdatedListener = x; val a18: QueryProductDetailsResult = x; val a19: FeatureType = x; val a20: ProductType = x; val a21: BillingResponseCode = x; val a22: SkuType = x; val a23: PurchaseState = x; val a24: ReplacementMode = x; val a25: RecurrenceMode = x; val a26: launchBillingFlow = x; val a27: queryProductDetailsAsync = x; val a28: queryPurchasesAsync = x; val a29: acknowledgePurchase = x; val a30: consumeAsync = x; val a31: startConnection = x; val a32: endConnection = x; val a33: showInAppMessages = x; val a34: getBillingConfigAsync = x; val a35: showAlternativeBillingOnlyInformationDialog = x; val a36: createAlternativeBillingOnlyReportingDetailsAsync = x; val a37: showExternalOfferInformationDialog = x; val a38: createExternalOfferReportingDetailsAsync = x; val a39: enablePendingPurchases = x; val a40: enableAutoServiceReconnection = x; val a41: setProductDetailsParamsList = x; val a42: setSubscriptionUpdateParams = x; val a43: setObfuscatedAccountId = x; val a44: setObfuscatedProfileId = x; val a45: setIsOfferPersonalized = x; val a46: getSubscriptionOfferDetails = x; val a47: getOneTimePurchaseOfferDetails = x; val a48: getPricingPhases = x; val a49: getPricingPhaseList = x; val a50: getFormattedPrice = x; val a51: getPriceAmountMicros = x; val a52: getPriceCurrencyCode = x; val a53: getBillingPeriod = x; val a54: getBillingCycleCount = x; val a55: getRecurrenceMode = x; val a56: getOfferToken = x; val a57: getBasePlanId = x; val a58: getOfferTags = x; val a59: getPurchaseToken = x; val a60: getPurchaseTime = x; val a61: isAcknowledged = x; val a62: isAutoRenewing = x; val a63: getAccountIdentifiers = x; val a64: getObfuscatedAccountId = x; val a65: getObfuscatedProfileId = x; val a66: USER_CANCELED = x; val a67: SERVICE_UNAVAILABLE = x; val a68: BILLING_UNAVAILABLE = x; val a69: ITEM_UNAVAILABLE = x; val a70: DEVELOPER_ERROR = x; val a71: ITEM_ALREADY_OWNED = x; val a72: ITEM_NOT_OWNED = x; val a73: FEATURE_NOT_SUPPORTED = x; val a74: SERVICE_DISCONNECTED = x; val a75: INAPP = x; val a76: SUBS = x; val a77: PURCHASED = x; val a78: billing = x; val a79: purchase = x; val a80: product = x; val a81: android = x; val a82: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "packageName", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "getSignature", "val", "val", "val", "val", "val", "val", "PENDING", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: billingClient = x; val a1: productDetails = x; val a2: purchaseToken = x; val a3: offerToken = x; val a4: basePlanId = x; val a5: priceAmountMicros = x; val a6: formattedPrice = x; val a7: billingPeriod = x; val a8: orderId = x; val a9: signature = x; val a10: quantity = x; val a11: packageName = x; val a12: products = x; val a13: skus = x; val a14: countryCode = x; val a15: debugMessage = x; val a16: responseCode = x; val a17: isReady = x; val a18: build = x; val a19: newBuilder = x; val a20: setListener = x; val a21: getQuantity = x; val a22: getProducts = x; val a23: getOrderId = x; val a24: getSignature = x; val a25: getCountryCode = x; val a26: getDebugMessage = x; val a27: getResponseCode = x; val a28: OK = x; val a29: ERROR = x; val a30: PENDING = x; val a31: CONNECTED = x; val a32: CLOSED = x; val a33: billing = x; val a34: purchase = x; val a35: product = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: billingClient = x; val a1: productDetails = x; val a2: purchaseToken = x; val a3: offerToken = x; val a4: basePlanId = x; val a5: priceAmountMicros = x; val a6: formattedPrice = x; val a7: billingPeriod = x; val a8: orderId = x; val a9: signature = x; val a10: quantity = x; val a11: packageName = x; val a12: products = x; val a13: skus = x; val a14: countryCode = x; val a15: debugMessage = x; val a16: responseCode = x; val a17: isReady = x; val a18: build = x; val a19: newBuilder = x; val a20: setListener = x; val a21: getQuantity = x; val a22: getProducts = x; val a23: getOrderId = x; val a24: getSignature = x; val a25: getCountryCode = x; val a26: getDebugMessage = x; val a27: getResponseCode = x; val a28: OK = x; val a29: ERROR = x; val a30: PENDING = x; val a31: CONNECTED = x; val a32: CLOSED = x; val a33: billing = x; val a34: purchase = x; val a35: product = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("BillingClient", "null", "ProductDetails", "null", "Purchase", "null", "BillingFlowParams", "null", "BillingResult", "null", "PurchasesUpdatedListener", "null", "SubscriptionOfferDetails", "null", "OneTimePurchaseOfferDetails", "null", "PricingPhases", "null", "PricingPhase", "null", "InstallmentPlanDetails", "null", "PrepaidPlanDetails", "null", "ProductDetailsParams", "null", "SubscriptionUpdateParams", "null", "AccountIdentifiers", "null", "InAppMessageParams", "null", "InAppMessageResult", "null", "InAppMessagesUpdatedListener", "null", "QueryProductDetailsResult", "null", "FeatureType", "null", "ProductType", "null", "BillingResponseCode", "null", "SkuType", "null", "PurchaseState", "null", "ReplacementMode", "null", "RecurrenceMode", "null", "launchBillingFlow", "null", "queryProductDetailsAsync", "null", "queryPurchasesAsync", "null", "acknowledgePurchase", "null", "consumeAsync", "null", "startConnection", "null", "endConnection", "null", "showInAppMessages", "null", "getBillingConfigAsync", "null", "showAlternativeBillingOnlyInformationDialog", "null", "createAlternativeBillingOnlyReportingDetailsAsync", "null", "showExternalOfferInformationDialog", "null", "createExternalOfferReportingDetailsAsync", "null", "enablePendingPurchases", "null", "enableAutoServiceReconnection", "null", "setProductDetailsParamsList", "null", "setSubscriptionUpdateParams", "null", "setObfuscatedAccountId", "null", "setObfuscatedProfileId", "null", "setIsOfferPersonalized", "null", "getSubscriptionOfferDetails", "null", "getOneTimePurchaseOfferDetails", "null", "getPricingPhases", "null", "getPricingPhaseList", "null", "getFormattedPrice", "null", "getPriceAmountMicros", "null", "getPriceCurrencyCode", "null", "getBillingPeriod", "null", "getBillingCycleCount", "null", "getRecurrenceMode", "null", "getOfferToken", "null", "getBasePlanId", "null", "getOfferTags", "null", "getPurchaseToken", "null", "getPurchaseTime", "null", "isAcknowledged", "null", "isAutoRenewing", "null", "getAccountIdentifiers", "null", "getObfuscatedAccountId", "null", "getObfuscatedProfileId", "null", "USER_CANCELED", "null", "SERVICE_UNAVAILABLE", "null", "BILLING_UNAVAILABLE", "null", "ITEM_UNAVAILABLE", "null", "DEVELOPER_ERROR", "null", "ITEM_ALREADY_OWNED", "null", "ITEM_NOT_OWNED", "null", "FEATURE_NOT_SUPPORTED", "null", "SERVICE_DISCONNECTED", "null", "INAPP", "null", "SUBS", "null", "PURCHASED", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("BillingClient a0 = null; ProductDetails a1 = null; Purchase a2 = null; BillingFlowParams a3 = null; BillingResult a4 = null; PurchasesUpdatedListener a5 = null; SubscriptionOfferDetails a6 = null; OneTimePurchaseOfferDetails a7 = null; PricingPhases a8 = null; PricingPhase a9 = null; InstallmentPlanDetails a10 = null; PrepaidPlanDetails a11 = null; ProductDetailsParams a12 = null; SubscriptionUpdateParams a13 = null; AccountIdentifiers a14 = null; InAppMessageParams a15 = null; InAppMessageResult a16 = null; InAppMessagesUpdatedListener a17 = null; QueryProductDetailsResult a18 = null; FeatureType a19 = null; ProductType a20 = null; BillingResponseCode a21 = null; SkuType a22 = null; PurchaseState a23 = null; ReplacementMode a24 = null; RecurrenceMode a25 = null; launchBillingFlow a26 = null; queryProductDetailsAsync a27 = null; queryPurchasesAsync a28 = null; acknowledgePurchase a29 = null; consumeAsync a30 = null; startConnection a31 = null; endConnection a32 = null; showInAppMessages a33 = null; getBillingConfigAsync a34 = null; showAlternativeBillingOnlyInformationDialog a35 = null; createAlternativeBillingOnlyReportingDetailsAsync a36 = null; showExternalOfferInformationDialog a37 = null; createExternalOfferReportingDetailsAsync a38 = null; enablePendingPurchases a39 = null; enableAutoServiceReconnection a40 = null; setProductDetailsParamsList a41 = null; setSubscriptionUpdateParams a42 = null; setObfuscatedAccountId a43 = null; setObfuscatedProfileId a44 = null; setIsOfferPersonalized a45 = null; getSubscriptionOfferDetails a46 = null; getOneTimePurchaseOfferDetails a47 = null; getPricingPhases a48 = null; getPricingPhaseList a49 = null; getFormattedPrice a50 = null; getPriceAmountMicros a51 = null; getPriceCurrencyCode a52 = null; getBillingPeriod a53 = null; getBillingCycleCount a54 = null; getRecurrenceMode a55 = null; getOfferToken a56 = null; getBasePlanId a57 = null; getOfferTags a58 = null; getPurchaseToken a59 = null; getPurchaseTime a60 = null; isAcknowledged a61 = null; isAutoRenewing a62 = null; getAccountIdentifiers a63 = null; getObfuscatedAccountId a64 = null; getObfuscatedProfileId a65 = null; USER_CANCELED a66 = null; SERVICE_UNAVAILABLE a67 = null; BILLING_UNAVAILABLE a68 = null; ITEM_UNAVAILABLE a69 = null; DEVELOPER_ERROR a70 = null; ITEM_ALREADY_OWNED a71 = null; ITEM_NOT_OWNED a72 = null; FEATURE_NOT_SUPPORTED a73 = null; SERVICE_DISCONNECTED a74 = null; INAPP a75 = null; SUBS a76 = null; PURCHASED a77 = null; billing a78 = null; purchase a79 = null; product a80 = null; android a81 = null; androidx a82 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("BillingClient a0 = null; ProductDetails a1 = null; Purchase a2 = null; BillingFlowParams a3 = null; BillingResult a4 = null; PurchasesUpdatedListener a5 = null; SubscriptionOfferDetails a6 = null; OneTimePurchaseOfferDetails a7 = null; PricingPhases a8 = null; PricingPhase a9 = null; InstallmentPlanDetails a10 = null; PrepaidPlanDetails a11 = null; ProductDetailsParams a12 = null; SubscriptionUpdateParams a13 = null; AccountIdentifiers a14 = null; InAppMessageParams a15 = null; InAppMessageResult a16 = null; InAppMessagesUpdatedListener a17 = null; QueryProductDetailsResult a18 = null; FeatureType a19 = null; ProductType a20 = null; BillingResponseCode a21 = null; SkuType a22 = null; PurchaseState a23 = null; ReplacementMode a24 = null; RecurrenceMode a25 = null; launchBillingFlow a26 = null; queryProductDetailsAsync a27 = null; queryPurchasesAsync a28 = null; acknowledgePurchase a29 = null; consumeAsync a30 = null; startConnection a31 = null; endConnection a32 = null; showInAppMessages a33 = null; getBillingConfigAsync a34 = null; showAlternativeBillingOnlyInformationDialog a35 = null; createAlternativeBillingOnlyReportingDetailsAsync a36 = null; showExternalOfferInformationDialog a37 = null; createExternalOfferReportingDetailsAsync a38 = null; enablePendingPurchases a39 = null; enableAutoServiceReconnection a40 = null; setProductDetailsParamsList a41 = null; setSubscriptionUpdateParams a42 = null; setObfuscatedAccountId a43 = null; setObfuscatedProfileId a44 = null; setIsOfferPersonalized a45 = null; getSubscriptionOfferDetails a46 = null; getOneTimePurchaseOfferDetails a47 = null; getPricingPhases a48 = null; getPricingPhaseList a49 = null; getFormattedPrice a50 = null; getPriceAmountMicros a51 = null; getPriceCurrencyCode a52 = null; getBillingPeriod a53 = null; getBillingCycleCount a54 = null; getRecurrenceMode a55 = null; getOfferToken a56 = null; getBasePlanId a57 = null; getOfferTags a58 = null; getPurchaseToken a59 = null; getPurchaseTime a60 = null; isAcknowledged a61 = null; isAutoRenewing a62 = null; getAccountIdentifiers a63 = null; getObfuscatedAccountId a64 = null; getObfuscatedProfileId a65 = null; USER_CANCELED a66 = null; SERVICE_UNAVAILABLE a67 = null; BILLING_UNAVAILABLE a68 = null; ITEM_UNAVAILABLE a69 = null; DEVELOPER_ERROR a70 = null; ITEM_ALREADY_OWNED a71 = null; ITEM_NOT_OWNED a72 = null; FEATURE_NOT_SUPPORTED a73 = null; SERVICE_DISCONNECTED a74 = null; INAPP a75 = null; SUBS a76 = null; PURCHASED a77 = null; billing a78 = null; purchase a79 = null; product a80 = null; android a81 = null; androidx a82 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "packageName", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "getSignature", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("billingClient a0 = null; productDetails a1 = null; purchaseToken a2 = null; offerToken a3 = null; basePlanId a4 = null; priceAmountMicros a5 = null; formattedPrice a6 = null; billingPeriod a7 = null; orderId a8 = null; signature a9 = null; quantity a10 = null; packageName a11 = null; products a12 = null; skus a13 = null; countryCode a14 = null; debugMessage a15 = null; responseCode a16 = null; isReady a17 = null; build a18 = null; newBuilder a19 = null; setListener a20 = null; getQuantity a21 = null; getProducts a22 = null; getOrderId a23 = null; getSignature a24 = null; getCountryCode a25 = null; getDebugMessage a26 = null; getResponseCode a27 = null; OK a28 = null; ERROR a29 = null; PENDING a30 = null; CONNECTED a31 = null; CLOSED a32 = null; billing a33 = null; purchase a34 = null; product a35 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("billingClient a0 = null; productDetails a1 = null; purchaseToken a2 = null; offerToken a3 = null; basePlanId a4 = null; priceAmountMicros a5 = null; formattedPrice a6 = null; billingPeriod a7 = null; orderId a8 = null; signature a9 = null; quantity a10 = null; packageName a11 = null; products a12 = null; skus a13 = null; countryCode a14 = null; debugMessage a15 = null; responseCode a16 = null; isReady a17 = null; build a18 = null; newBuilder a19 = null; setListener a20 = null; getQuantity a21 = null; getProducts a22 = null; getOrderId a23 = null; getSignature a24 = null; getCountryCode a25 = null; getDebugMessage a26 = null; getResponseCode a27 = null; OK a28 = null; ERROR a29 = null; PENDING a30 = null; CONNECTED a31 = null; CLOSED a32 = null; billing a33 = null; purchase a34 = null; product a35 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "BillingClient", "null", "val", "ProductDetails", "null", "val", "Purchase", "null", "val", "BillingFlowParams", "null", "val", "BillingResult", "null", "val", "PurchasesUpdatedListener", "null", "val", "SubscriptionOfferDetails", "null", "val", "OneTimePurchaseOfferDetails", "null", "val", "PricingPhases", "null", "val", "PricingPhase", "null", "val", "InstallmentPlanDetails", "null", "val", "PrepaidPlanDetails", "null", "val", "ProductDetailsParams", "null", "val", "SubscriptionUpdateParams", "null", "val", "AccountIdentifiers", "null", "val", "InAppMessageParams", "null", "val", "InAppMessageResult", "null", "val", "InAppMessagesUpdatedListener", "null", "val", "QueryProductDetailsResult", "null", "val", "FeatureType", "null", "val", "ProductType", "null", "val", "BillingResponseCode", "null", "val", "SkuType", "null", "val", "PurchaseState", "null", "val", "ReplacementMode", "null", "val", "RecurrenceMode", "null", "val", "launchBillingFlow", "null", "val", "queryProductDetailsAsync", "null", "val", "queryPurchasesAsync", "null", "val", "acknowledgePurchase", "null", "val", "consumeAsync", "null", "val", "startConnection", "null", "val", "endConnection", "null", "val", "showInAppMessages", "null", "val", "getBillingConfigAsync", "null", "val", "showAlternativeBillingOnlyInformationDialog", "null", "val", "createAlternativeBillingOnlyReportingDetailsAsync", "null", "val", "showExternalOfferInformationDialog", "null", "val", "createExternalOfferReportingDetailsAsync", "null", "val", "enablePendingPurchases", "null", "val", "enableAutoServiceReconnection", "null", "val", "setProductDetailsParamsList", "null", "val", "setSubscriptionUpdateParams", "null", "val", "setObfuscatedAccountId", "null", "val", "setObfuscatedProfileId", "null", "val", "setIsOfferPersonalized", "null", "val", "getSubscriptionOfferDetails", "null", "val", "getOneTimePurchaseOfferDetails", "null", "val", "getPricingPhases", "null", "val", "getPricingPhaseList", "null", "val", "getFormattedPrice", "null", "val", "getPriceAmountMicros", "null", "val", "getPriceCurrencyCode", "null", "val", "getBillingPeriod", "null", "val", "getBillingCycleCount", "null", "val", "getRecurrenceMode", "null", "val", "getOfferToken", "null", "val", "getBasePlanId", "null", "val", "getOfferTags", "null", "val", "getPurchaseToken", "null", "val", "getPurchaseTime", "null", "val", "isAcknowledged", "null", "val", "isAutoRenewing", "null", "val", "getAccountIdentifiers", "null", "val", "getObfuscatedAccountId", "null", "val", "getObfuscatedProfileId", "null", "val", "USER_CANCELED", "null", "val", "SERVICE_UNAVAILABLE", "null", "val", "BILLING_UNAVAILABLE", "null", "val", "ITEM_UNAVAILABLE", "null", "val", "DEVELOPER_ERROR", "null", "val", "ITEM_ALREADY_OWNED", "null", "val", "ITEM_NOT_OWNED", "null", "val", "FEATURE_NOT_SUPPORTED", "null", "val", "SERVICE_DISCONNECTED", "null", "val", "INAPP", "null", "val", "SUBS", "null", "val", "PURCHASED", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: BillingClient = null; val a1: ProductDetails = null; val a2: Purchase = null; val a3: BillingFlowParams = null; val a4: BillingResult = null; val a5: PurchasesUpdatedListener = null; val a6: SubscriptionOfferDetails = null; val a7: OneTimePurchaseOfferDetails = null; val a8: PricingPhases = null; val a9: PricingPhase = null; val a10: InstallmentPlanDetails = null; val a11: PrepaidPlanDetails = null; val a12: ProductDetailsParams = null; val a13: SubscriptionUpdateParams = null; val a14: AccountIdentifiers = null; val a15: InAppMessageParams = null; val a16: InAppMessageResult = null; val a17: InAppMessagesUpdatedListener = null; val a18: QueryProductDetailsResult = null; val a19: FeatureType = null; val a20: ProductType = null; val a21: BillingResponseCode = null; val a22: SkuType = null; val a23: PurchaseState = null; val a24: ReplacementMode = null; val a25: RecurrenceMode = null; val a26: launchBillingFlow = null; val a27: queryProductDetailsAsync = null; val a28: queryPurchasesAsync = null; val a29: acknowledgePurchase = null; val a30: consumeAsync = null; val a31: startConnection = null; val a32: endConnection = null; val a33: showInAppMessages = null; val a34: getBillingConfigAsync = null; val a35: showAlternativeBillingOnlyInformationDialog = null; val a36: createAlternativeBillingOnlyReportingDetailsAsync = null; val a37: showExternalOfferInformationDialog = null; val a38: createExternalOfferReportingDetailsAsync = null; val a39: enablePendingPurchases = null; val a40: enableAutoServiceReconnection = null; val a41: setProductDetailsParamsList = null; val a42: setSubscriptionUpdateParams = null; val a43: setObfuscatedAccountId = null; val a44: setObfuscatedProfileId = null; val a45: setIsOfferPersonalized = null; val a46: getSubscriptionOfferDetails = null; val a47: getOneTimePurchaseOfferDetails = null; val a48: getPricingPhases = null; val a49: getPricingPhaseList = null; val a50: getFormattedPrice = null; val a51: getPriceAmountMicros = null; val a52: getPriceCurrencyCode = null; val a53: getBillingPeriod = null; val a54: getBillingCycleCount = null; val a55: getRecurrenceMode = null; val a56: getOfferToken = null; val a57: getBasePlanId = null; val a58: getOfferTags = null; val a59: getPurchaseToken = null; val a60: getPurchaseTime = null; val a61: isAcknowledged = null; val a62: isAutoRenewing = null; val a63: getAccountIdentifiers = null; val a64: getObfuscatedAccountId = null; val a65: getObfuscatedProfileId = null; val a66: USER_CANCELED = null; val a67: SERVICE_UNAVAILABLE = null; val a68: BILLING_UNAVAILABLE = null; val a69: ITEM_UNAVAILABLE = null; val a70: DEVELOPER_ERROR = null; val a71: ITEM_ALREADY_OWNED = null; val a72: ITEM_NOT_OWNED = null; val a73: FEATURE_NOT_SUPPORTED = null; val a74: SERVICE_DISCONNECTED = null; val a75: INAPP = null; val a76: SUBS = null; val a77: PURCHASED = null; val a78: billing = null; val a79: purchase = null; val a80: product = null; val a81: android = null; val a82: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: BillingClient = null; val a1: ProductDetails = null; val a2: Purchase = null; val a3: BillingFlowParams = null; val a4: BillingResult = null; val a5: PurchasesUpdatedListener = null; val a6: SubscriptionOfferDetails = null; val a7: OneTimePurchaseOfferDetails = null; val a8: PricingPhases = null; val a9: PricingPhase = null; val a10: InstallmentPlanDetails = null; val a11: PrepaidPlanDetails = null; val a12: ProductDetailsParams = null; val a13: SubscriptionUpdateParams = null; val a14: AccountIdentifiers = null; val a15: InAppMessageParams = null; val a16: InAppMessageResult = null; val a17: InAppMessagesUpdatedListener = null; val a18: QueryProductDetailsResult = null; val a19: FeatureType = null; val a20: ProductType = null; val a21: BillingResponseCode = null; val a22: SkuType = null; val a23: PurchaseState = null; val a24: ReplacementMode = null; val a25: RecurrenceMode = null; val a26: launchBillingFlow = null; val a27: queryProductDetailsAsync = null; val a28: queryPurchasesAsync = null; val a29: acknowledgePurchase = null; val a30: consumeAsync = null; val a31: startConnection = null; val a32: endConnection = null; val a33: showInAppMessages = null; val a34: getBillingConfigAsync = null; val a35: showAlternativeBillingOnlyInformationDialog = null; val a36: createAlternativeBillingOnlyReportingDetailsAsync = null; val a37: showExternalOfferInformationDialog = null; val a38: createExternalOfferReportingDetailsAsync = null; val a39: enablePendingPurchases = null; val a40: enableAutoServiceReconnection = null; val a41: setProductDetailsParamsList = null; val a42: setSubscriptionUpdateParams = null; val a43: setObfuscatedAccountId = null; val a44: setObfuscatedProfileId = null; val a45: setIsOfferPersonalized = null; val a46: getSubscriptionOfferDetails = null; val a47: getOneTimePurchaseOfferDetails = null; val a48: getPricingPhases = null; val a49: getPricingPhaseList = null; val a50: getFormattedPrice = null; val a51: getPriceAmountMicros = null; val a52: getPriceCurrencyCode = null; val a53: getBillingPeriod = null; val a54: getBillingCycleCount = null; val a55: getRecurrenceMode = null; val a56: getOfferToken = null; val a57: getBasePlanId = null; val a58: getOfferTags = null; val a59: getPurchaseToken = null; val a60: getPurchaseTime = null; val a61: isAcknowledged = null; val a62: isAutoRenewing = null; val a63: getAccountIdentifiers = null; val a64: getObfuscatedAccountId = null; val a65: getObfuscatedProfileId = null; val a66: USER_CANCELED = null; val a67: SERVICE_UNAVAILABLE = null; val a68: BILLING_UNAVAILABLE = null; val a69: ITEM_UNAVAILABLE = null; val a70: DEVELOPER_ERROR = null; val a71: ITEM_ALREADY_OWNED = null; val a72: ITEM_NOT_OWNED = null; val a73: FEATURE_NOT_SUPPORTED = null; val a74: SERVICE_DISCONNECTED = null; val a75: INAPP = null; val a76: SUBS = null; val a77: PURCHASED = null; val a78: billing = null; val a79: purchase = null; val a80: product = null; val a81: android = null; val a82: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "packageName", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "getSignature", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "PENDING", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: billingClient = null; val a1: productDetails = null; val a2: purchaseToken = null; val a3: offerToken = null; val a4: basePlanId = null; val a5: priceAmountMicros = null; val a6: formattedPrice = null; val a7: billingPeriod = null; val a8: orderId = null; val a9: signature = null; val a10: quantity = null; val a11: packageName = null; val a12: products = null; val a13: skus = null; val a14: countryCode = null; val a15: debugMessage = null; val a16: responseCode = null; val a17: isReady = null; val a18: build = null; val a19: newBuilder = null; val a20: setListener = null; val a21: getQuantity = null; val a22: getProducts = null; val a23: getOrderId = null; val a24: getSignature = null; val a25: getCountryCode = null; val a26: getDebugMessage = null; val a27: getResponseCode = null; val a28: OK = null; val a29: ERROR = null; val a30: PENDING = null; val a31: CONNECTED = null; val a32: CLOSED = null; val a33: billing = null; val a34: purchase = null; val a35: product = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: billingClient = null; val a1: productDetails = null; val a2: purchaseToken = null; val a3: offerToken = null; val a4: basePlanId = null; val a5: priceAmountMicros = null; val a6: formattedPrice = null; val a7: billingPeriod = null; val a8: orderId = null; val a9: signature = null; val a10: quantity = null; val a11: packageName = null; val a12: products = null; val a13: skus = null; val a14: countryCode = null; val a15: debugMessage = null; val a16: responseCode = null; val a17: isReady = null; val a18: build = null; val a19: newBuilder = null; val a20: setListener = null; val a21: getQuantity = null; val a22: getProducts = null; val a23: getOrderId = null; val a24: getSignature = null; val a25: getCountryCode = null; val a26: getDebugMessage = null; val a27: getResponseCode = null; val a28: OK = null; val a29: ERROR = null; val a30: PENDING = null; val a31: CONNECTED = null; val a32: CLOSED = null; val a33: billing = null; val a34: purchase = null; val a35: product = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun billing428JsSwiftGroovyObjc() {
        // v0.1.428 billing audit: JS BillingClient stays plain and window dyes as before, Swift SKProduct dyes as before, Groovy PricingPhase dyes, ObjC SKProduct dyes as before.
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
            keywords("const a0 = BillingClient; const a1 = window; const a2 = navigator; const a3 = billing; const a4 = purchase; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = BillingClient; const a1 = window; const a2 = navigator; const a3 = billing; const a4 = purchase; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = BillingClient; const a1 = window; const a2 = navigator; const a3 = billing; const a4 = purchase; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = BillingClient; const a1 = window; const a2 = navigator; const a3 = billing; const a4 = purchase; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: BillingClient = x; let a1: window = x; let a2: navigator = x; let a3: billing = x; let a4: purchase = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: BillingClient = x; let a1: window = x; let a2: navigator = x; let a3: billing = x; let a4: purchase = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: BillingClient = x; let a1: window = x; let a2: navigator = x; let a3: billing = x; let a4: purchase = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: BillingClient = x; let a1: window = x; let a2: navigator = x; let a3: billing = x; let a4: purchase = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "SKProduct", "var", "SKPaymentQueue", "var", "var", "var", "let", "true"),
            keywords("var a0: SKProduct = x; var a1: SKPaymentQueue = x; var a2: BillingClient = x; var a3: foundation = x; var a4: billing = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SKProduct = x; var a1: SKPaymentQueue = x; var a2: BillingClient = x; var a3: foundation = x; var a4: billing = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "SKProduct", "var", "SKPaymentQueue", "var", "var", "var", "let", "true"),
            keywords("var a0: SKProduct = x; var a1: SKPaymentQueue = x; var a2: BillingClient = x; var a3: foundation = x; var a4: billing = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SKProduct = x; var a1: SKPaymentQueue = x; var a2: BillingClient = x; var a3: foundation = x; var a4: billing = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("BillingClient", "null", "ProductDetails", "null", "Purchase", "null", "BillingFlowParams", "null", "BillingResult", "null", "PurchasesUpdatedListener", "null", "SubscriptionOfferDetails", "null", "OneTimePurchaseOfferDetails", "null", "PricingPhases", "null", "PricingPhase", "null", "InstallmentPlanDetails", "null", "PrepaidPlanDetails", "null", "ProductDetailsParams", "null", "SubscriptionUpdateParams", "null", "AccountIdentifiers", "null", "InAppMessageParams", "null", "InAppMessageResult", "null", "InAppMessagesUpdatedListener", "null", "QueryProductDetailsResult", "null", "FeatureType", "null", "ProductType", "null", "BillingResponseCode", "null", "SkuType", "null", "PurchaseState", "null", "ReplacementMode", "null", "RecurrenceMode", "null", "launchBillingFlow", "null", "queryProductDetailsAsync", "null", "queryPurchasesAsync", "null", "acknowledgePurchase", "null", "consumeAsync", "null", "startConnection", "null", "endConnection", "null", "showInAppMessages", "null", "getBillingConfigAsync", "null", "showAlternativeBillingOnlyInformationDialog", "null", "createAlternativeBillingOnlyReportingDetailsAsync", "null", "showExternalOfferInformationDialog", "null", "createExternalOfferReportingDetailsAsync", "null", "enablePendingPurchases", "null", "enableAutoServiceReconnection", "null", "setProductDetailsParamsList", "null", "setSubscriptionUpdateParams", "null", "setObfuscatedAccountId", "null", "setObfuscatedProfileId", "null", "setIsOfferPersonalized", "null", "getSubscriptionOfferDetails", "null", "getOneTimePurchaseOfferDetails", "null", "getPricingPhases", "null", "getPricingPhaseList", "null", "getFormattedPrice", "null", "getPriceAmountMicros", "null", "getPriceCurrencyCode", "null", "getBillingPeriod", "null", "getBillingCycleCount", "null", "getRecurrenceMode", "null", "getOfferToken", "null", "getBasePlanId", "null", "getOfferTags", "null", "getPurchaseToken", "null", "getPurchaseTime", "null", "isAcknowledged", "null", "isAutoRenewing", "null", "getAccountIdentifiers", "null", "getObfuscatedAccountId", "null", "getObfuscatedProfileId", "null", "USER_CANCELED", "null", "SERVICE_UNAVAILABLE", "null", "BILLING_UNAVAILABLE", "null", "ITEM_UNAVAILABLE", "null", "DEVELOPER_ERROR", "null", "ITEM_ALREADY_OWNED", "null", "ITEM_NOT_OWNED", "null", "FEATURE_NOT_SUPPORTED", "null", "SERVICE_DISCONNECTED", "null", "INAPP", "null", "SUBS", "null", "PURCHASED", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("BillingClient a0 = null; ProductDetails a1 = null; Purchase a2 = null; BillingFlowParams a3 = null; BillingResult a4 = null; PurchasesUpdatedListener a5 = null; SubscriptionOfferDetails a6 = null; OneTimePurchaseOfferDetails a7 = null; PricingPhases a8 = null; PricingPhase a9 = null; InstallmentPlanDetails a10 = null; PrepaidPlanDetails a11 = null; ProductDetailsParams a12 = null; SubscriptionUpdateParams a13 = null; AccountIdentifiers a14 = null; InAppMessageParams a15 = null; InAppMessageResult a16 = null; InAppMessagesUpdatedListener a17 = null; QueryProductDetailsResult a18 = null; FeatureType a19 = null; ProductType a20 = null; BillingResponseCode a21 = null; SkuType a22 = null; PurchaseState a23 = null; ReplacementMode a24 = null; RecurrenceMode a25 = null; launchBillingFlow a26 = null; queryProductDetailsAsync a27 = null; queryPurchasesAsync a28 = null; acknowledgePurchase a29 = null; consumeAsync a30 = null; startConnection a31 = null; endConnection a32 = null; showInAppMessages a33 = null; getBillingConfigAsync a34 = null; showAlternativeBillingOnlyInformationDialog a35 = null; createAlternativeBillingOnlyReportingDetailsAsync a36 = null; showExternalOfferInformationDialog a37 = null; createExternalOfferReportingDetailsAsync a38 = null; enablePendingPurchases a39 = null; enableAutoServiceReconnection a40 = null; setProductDetailsParamsList a41 = null; setSubscriptionUpdateParams a42 = null; setObfuscatedAccountId a43 = null; setObfuscatedProfileId a44 = null; setIsOfferPersonalized a45 = null; getSubscriptionOfferDetails a46 = null; getOneTimePurchaseOfferDetails a47 = null; getPricingPhases a48 = null; getPricingPhaseList a49 = null; getFormattedPrice a50 = null; getPriceAmountMicros a51 = null; getPriceCurrencyCode a52 = null; getBillingPeriod a53 = null; getBillingCycleCount a54 = null; getRecurrenceMode a55 = null; getOfferToken a56 = null; getBasePlanId a57 = null; getOfferTags a58 = null; getPurchaseToken a59 = null; getPurchaseTime a60 = null; isAcknowledged a61 = null; isAutoRenewing a62 = null; getAccountIdentifiers a63 = null; getObfuscatedAccountId a64 = null; getObfuscatedProfileId a65 = null; USER_CANCELED a66 = null; SERVICE_UNAVAILABLE a67 = null; BILLING_UNAVAILABLE a68 = null; ITEM_UNAVAILABLE a69 = null; DEVELOPER_ERROR a70 = null; ITEM_ALREADY_OWNED a71 = null; ITEM_NOT_OWNED a72 = null; FEATURE_NOT_SUPPORTED a73 = null; SERVICE_DISCONNECTED a74 = null; INAPP a75 = null; SUBS a76 = null; PURCHASED a77 = null; billing a78 = null; purchase a79 = null; product a80 = null; android a81 = null; androidx a82 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("BillingClient a0 = null; ProductDetails a1 = null; Purchase a2 = null; BillingFlowParams a3 = null; BillingResult a4 = null; PurchasesUpdatedListener a5 = null; SubscriptionOfferDetails a6 = null; OneTimePurchaseOfferDetails a7 = null; PricingPhases a8 = null; PricingPhase a9 = null; InstallmentPlanDetails a10 = null; PrepaidPlanDetails a11 = null; ProductDetailsParams a12 = null; SubscriptionUpdateParams a13 = null; AccountIdentifiers a14 = null; InAppMessageParams a15 = null; InAppMessageResult a16 = null; InAppMessagesUpdatedListener a17 = null; QueryProductDetailsResult a18 = null; FeatureType a19 = null; ProductType a20 = null; BillingResponseCode a21 = null; SkuType a22 = null; PurchaseState a23 = null; ReplacementMode a24 = null; RecurrenceMode a25 = null; launchBillingFlow a26 = null; queryProductDetailsAsync a27 = null; queryPurchasesAsync a28 = null; acknowledgePurchase a29 = null; consumeAsync a30 = null; startConnection a31 = null; endConnection a32 = null; showInAppMessages a33 = null; getBillingConfigAsync a34 = null; showAlternativeBillingOnlyInformationDialog a35 = null; createAlternativeBillingOnlyReportingDetailsAsync a36 = null; showExternalOfferInformationDialog a37 = null; createExternalOfferReportingDetailsAsync a38 = null; enablePendingPurchases a39 = null; enableAutoServiceReconnection a40 = null; setProductDetailsParamsList a41 = null; setSubscriptionUpdateParams a42 = null; setObfuscatedAccountId a43 = null; setObfuscatedProfileId a44 = null; setIsOfferPersonalized a45 = null; getSubscriptionOfferDetails a46 = null; getOneTimePurchaseOfferDetails a47 = null; getPricingPhases a48 = null; getPricingPhaseList a49 = null; getFormattedPrice a50 = null; getPriceAmountMicros a51 = null; getPriceCurrencyCode a52 = null; getBillingPeriod a53 = null; getBillingCycleCount a54 = null; getRecurrenceMode a55 = null; getOfferToken a56 = null; getBasePlanId a57 = null; getOfferTags a58 = null; getPurchaseToken a59 = null; getPurchaseTime a60 = null; isAcknowledged a61 = null; isAutoRenewing a62 = null; getAccountIdentifiers a63 = null; getObfuscatedAccountId a64 = null; getObfuscatedProfileId a65 = null; USER_CANCELED a66 = null; SERVICE_UNAVAILABLE a67 = null; BILLING_UNAVAILABLE a68 = null; ITEM_UNAVAILABLE a69 = null; DEVELOPER_ERROR a70 = null; ITEM_ALREADY_OWNED a71 = null; ITEM_NOT_OWNED a72 = null; FEATURE_NOT_SUPPORTED a73 = null; SERVICE_DISCONNECTED a74 = null; INAPP a75 = null; SUBS a76 = null; PURCHASED a77 = null; billing a78 = null; purchase a79 = null; product a80 = null; android a81 = null; androidx a82 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "packageName", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "getSignature", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("billingClient a0 = null; productDetails a1 = null; purchaseToken a2 = null; offerToken a3 = null; basePlanId a4 = null; priceAmountMicros a5 = null; formattedPrice a6 = null; billingPeriod a7 = null; orderId a8 = null; signature a9 = null; quantity a10 = null; packageName a11 = null; products a12 = null; skus a13 = null; countryCode a14 = null; debugMessage a15 = null; responseCode a16 = null; isReady a17 = null; build a18 = null; newBuilder a19 = null; setListener a20 = null; getQuantity a21 = null; getProducts a22 = null; getOrderId a23 = null; getSignature a24 = null; getCountryCode a25 = null; getDebugMessage a26 = null; getResponseCode a27 = null; OK a28 = null; ERROR a29 = null; PENDING a30 = null; CONNECTED a31 = null; CLOSED a32 = null; billing a33 = null; purchase a34 = null; product a35 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("billingClient a0 = null; productDetails a1 = null; purchaseToken a2 = null; offerToken a3 = null; basePlanId a4 = null; priceAmountMicros a5 = null; formattedPrice a6 = null; billingPeriod a7 = null; orderId a8 = null; signature a9 = null; quantity a10 = null; packageName a11 = null; products a12 = null; skus a13 = null; countryCode a14 = null; debugMessage a15 = null; responseCode a16 = null; isReady a17 = null; build a18 = null; newBuilder a19 = null; setListener a20 = null; getQuantity a21 = null; getProducts a22 = null; getOrderId a23 = null; getSignature a24 = null; getCountryCode a25 = null; getDebugMessage a26 = null; getResponseCode a27 = null; OK a28 = null; ERROR a29 = null; PENDING a30 = null; CONNECTED a31 = null; CLOSED a32 = null; billing a33 = null; purchase a34 = null; product a35 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("SKProduct", "nil", "SKPaymentQueue", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SKProduct *a0 = nil; SKPaymentQueue *a1 = nil; BillingClient *a2 = nil; foundation *a3 = nil; billing *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SKProduct *a0 = nil; SKPaymentQueue *a1 = nil; BillingClient *a2 = nil; foundation *a3 = nil; billing *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("SKProduct", "nil", "SKPaymentQueue", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SKProduct *a0 = nil; SKPaymentQueue *a1 = nil; BillingClient *a2 = nil; foundation *a3 = nil; billing *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SKProduct *a0 = nil; SKPaymentQueue *a1 = nil; BillingClient *a2 = nil; foundation *a3 = nil; billing *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun billing428DartCsHtmlPythonConfirm() {
        // v0.1.428 billing audit: Dart InAppPurchase dyes as before and BillingClient stays plain, C# Fitness dyes as before; HTML data-billing and billing dye as before, Python BillingClient stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "InAppPurchase", "var", "PurchaseDetails", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: InAppPurchase = x; var a1: PurchaseDetails = x; var a2: BillingClient = x; var a3: flutter = x; var a4: dart = x; var a5: billing = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: InAppPurchase = x; var a1: PurchaseDetails = x; var a2: BillingClient = x; var a3: flutter = x; var a4: dart = x; var a5: billing = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "InAppPurchase", "var", "PurchaseDetails", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: InAppPurchase = x; var a1: PurchaseDetails = x; var a2: BillingClient = x; var a3: flutter = x; var a4: dart = x; var a5: billing = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: InAppPurchase = x; var a1: PurchaseDetails = x; var a2: BillingClient = x; var a3: flutter = x; var a4: dart = x; var a5: billing = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("Fitness", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Fitness a0 = null; FileOpenPicker a1 = null; BillingClient a2 = null; windows a3 = null; system a4 = null; billing a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Fitness a0 = null; FileOpenPicker a1 = null; BillingClient a2 = null; windows a3 = null; system a4 = null; billing a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("Fitness", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Fitness a0 = null; FileOpenPicker a1 = null; BillingClient a2 = null; windows a3 = null; system a4 = null; billing a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Fitness a0 = null; FileOpenPicker a1 = null; BillingClient a2 = null; windows a3 = null; system a4 = null; billing a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-billing", "billing", "</div", "<script", "</script"),
            keywords("<div data-billing=\"secret\" billing=\"x\"></div><script>const a = billing;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-billing=\"secret\" billing=\"x\"></div><script>const a = billing;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-billing", "billing", "</div", "<script", "</script"),
            keywords("<div data-billing=\"secret\" billing=\"x\"></div><script>const a = billing;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-billing=\"secret\" billing=\"x\"></div><script>const a = billing;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = BillingClient\nb = billing\nc = purchase\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = BillingClient\nb = billing\nc = purchase\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = BillingClient\nb = billing\nc = purchase\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = BillingClient\nb = billing\nc = purchase\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: BillingScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: BillingScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 428\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 428\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 428\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 428\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = BillingScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = BillingScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 428; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 428; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 428\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 428\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 428\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 428\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 428; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 428; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 428; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 428; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: BillingScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: BillingScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 428\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 428\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 428\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 428\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = BillingScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = BillingScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 428; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 428; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 428\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 428\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 428\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 428\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 428; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 428; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 428; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 428; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("BillingScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("BillingScreen true", SyntaxLanguage.PLAIN)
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
            keywords("BillingScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("BillingScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
