package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageWalletTest: wallet and pass audit tests in
 * v0.1.366 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageWalletTest {

    @Test
    fun wallet366KotlinJavaSwift() {
        // v0.1.366 wallet audit: Kotlin WalletClient and loadPaymentData, Java WalletClient, Swift PKAddPaymentPassViewController, PaymentsClient dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "WalletClient", "val", "PaymentsClient", "val", "WalletConstants", "val", "WalletOptions", "val", "PaymentData", "val", "PaymentDataRequest", "val", "PaymentMethodToken", "val", "PaymentMethodTokenizationParameters", "val", "TransactionInfo", "val", "MerchantInfo", "val", "ShippingAddressParameters", "val", "BillingAddressParameters", "val", "CardParameters", "val", "CardRequirements", "val", "IsReadyToPayRequest", "val", "PaymentRequest", "val", "PaymentDetails", "val", "PaymentItem", "val", "PaymentOptions", "val", "PaymentMethodData", "val", "PaymentResponse", "val", "PaymentAddress", "val", "loadPaymentData", "val", "isReadyToPay", "val", "setTransactionInfo", "val", "setMerchantInfo", "val", "setAllowedPaymentMethods", "val", "setShippingAddressRequired", "val", "setShippingAddressParameters", "val", "setEmailRequired", "val", "setBillingAddressRequired", "val", "setBillingAddressParameters", "val", "setCardRequirements", "val", "setPaymentMethodTokenizationParameters", "val", "getPaymentMethodToken", "val", "getCardInfo", "val", "getShippingAddress", "val", "val", "ENVIRONMENT_TEST", "val", "ENVIRONMENT_PRODUCTION", "val", "PAYMENT_METHOD_CARD", "val", "PAYMENT_METHOD_TOKENIZED_CARD", "val", "Wallet", "val", "val", "Card", "val", "val", "val", "Transaction", "val", "Address", "val", "Builder", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: WalletClient = x; val a1: PaymentsClient = x; val a2: WalletConstants = x; val a3: WalletOptions = x; val a4: PaymentData = x; val a5: PaymentDataRequest = x; val a6: PaymentMethodToken = x; val a7: PaymentMethodTokenizationParameters = x; val a8: TransactionInfo = x; val a9: MerchantInfo = x; val a10: ShippingAddressParameters = x; val a11: BillingAddressParameters = x; val a12: CardParameters = x; val a13: CardRequirements = x; val a14: IsReadyToPayRequest = x; val a15: PaymentRequest = x; val a16: PaymentDetails = x; val a17: PaymentItem = x; val a18: PaymentOptions = x; val a19: PaymentMethodData = x; val a20: PaymentResponse = x; val a21: PaymentAddress = x; val a22: loadPaymentData = x; val a23: isReadyToPay = x; val a24: setTransactionInfo = x; val a25: setMerchantInfo = x; val a26: setAllowedPaymentMethods = x; val a27: setShippingAddressRequired = x; val a28: setShippingAddressParameters = x; val a29: setEmailRequired = x; val a30: setBillingAddressRequired = x; val a31: setBillingAddressParameters = x; val a32: setCardRequirements = x; val a33: setPaymentMethodTokenizationParameters = x; val a34: getPaymentMethodToken = x; val a35: getCardInfo = x; val a36: getShippingAddress = x; val a37: getEmail = x; val a38: ENVIRONMENT_TEST = x; val a39: ENVIRONMENT_PRODUCTION = x; val a40: PAYMENT_METHOD_CARD = x; val a41: PAYMENT_METHOD_TOKENIZED_CARD = x; val a42: Wallet = x; val a43: Payment = x; val a44: Card = x; val a45: Token = x; val a46: Merchant = x; val a47: Transaction = x; val a48: Address = x; val a49: Builder = x; val a50: getClient = x; val a51: build = x; val a52: amount = x; val a53: currencyCode = x; val a54: totalPrice = x; val a55: status = x; val a56: android = x; val a57: androidx = x; val a58: wallet = x; val a59: payments = x; val a60: gms = x; val a61: google = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WalletClient = x; val a1: PaymentsClient = x; val a2: WalletConstants = x; val a3: WalletOptions = x; val a4: PaymentData = x; val a5: PaymentDataRequest = x; val a6: PaymentMethodToken = x; val a7: PaymentMethodTokenizationParameters = x; val a8: TransactionInfo = x; val a9: MerchantInfo = x; val a10: ShippingAddressParameters = x; val a11: BillingAddressParameters = x; val a12: CardParameters = x; val a13: CardRequirements = x; val a14: IsReadyToPayRequest = x; val a15: PaymentRequest = x; val a16: PaymentDetails = x; val a17: PaymentItem = x; val a18: PaymentOptions = x; val a19: PaymentMethodData = x; val a20: PaymentResponse = x; val a21: PaymentAddress = x; val a22: loadPaymentData = x; val a23: isReadyToPay = x; val a24: setTransactionInfo = x; val a25: setMerchantInfo = x; val a26: setAllowedPaymentMethods = x; val a27: setShippingAddressRequired = x; val a28: setShippingAddressParameters = x; val a29: setEmailRequired = x; val a30: setBillingAddressRequired = x; val a31: setBillingAddressParameters = x; val a32: setCardRequirements = x; val a33: setPaymentMethodTokenizationParameters = x; val a34: getPaymentMethodToken = x; val a35: getCardInfo = x; val a36: getShippingAddress = x; val a37: getEmail = x; val a38: ENVIRONMENT_TEST = x; val a39: ENVIRONMENT_PRODUCTION = x; val a40: PAYMENT_METHOD_CARD = x; val a41: PAYMENT_METHOD_TOKENIZED_CARD = x; val a42: Wallet = x; val a43: Payment = x; val a44: Card = x; val a45: Token = x; val a46: Merchant = x; val a47: Transaction = x; val a48: Address = x; val a49: Builder = x; val a50: getClient = x; val a51: build = x; val a52: amount = x; val a53: currencyCode = x; val a54: totalPrice = x; val a55: status = x; val a56: android = x; val a57: androidx = x; val a58: wallet = x; val a59: payments = x; val a60: gms = x; val a61: google = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "WalletClient", "val", "PaymentsClient", "val", "loadPaymentData", "val", "isReadyToPay", "val", "GenericObject", "val", "OfferObject", "val", "LoyaltyObject", "val", "GiftCardObject", "val", "EventTicketObject", "val", "FlightObject", "val", "TransitObject", "val", "WalletObjectsClient", "val", "PassObject", "val", "createWalletObjects", "val", "saveToWallet", "val", "getPaymentData", "val", "Wallet", "val", "val", "Card", "val", "val", "val", "val", "true"),
            keywords("val a0: WalletClient = x; val a1: PaymentsClient = x; val a2: loadPaymentData = x; val a3: isReadyToPay = x; val a4: GenericObject = x; val a5: OfferObject = x; val a6: LoyaltyObject = x; val a7: GiftCardObject = x; val a8: EventTicketObject = x; val a9: FlightObject = x; val a10: TransitObject = x; val a11: WalletObjectsClient = x; val a12: PassObject = x; val a13: createWalletObjects = x; val a14: saveToWallet = x; val a15: getPaymentData = x; val a16: Wallet = x; val a17: Payment = x; val a18: Card = x; val a19: android = x; val a20: androidx = x; val a21: wallet = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WalletClient = x; val a1: PaymentsClient = x; val a2: loadPaymentData = x; val a3: isReadyToPay = x; val a4: GenericObject = x; val a5: OfferObject = x; val a6: LoyaltyObject = x; val a7: GiftCardObject = x; val a8: EventTicketObject = x; val a9: FlightObject = x; val a10: TransitObject = x; val a11: WalletObjectsClient = x; val a12: PassObject = x; val a13: createWalletObjects = x; val a14: saveToWallet = x; val a15: getPaymentData = x; val a16: Wallet = x; val a17: Payment = x; val a18: Card = x; val a19: android = x; val a20: androidx = x; val a21: wallet = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("WalletClient", "null", "PaymentsClient", "null", "WalletConstants", "null", "WalletOptions", "null", "PaymentData", "null", "PaymentDataRequest", "null", "PaymentMethodToken", "null", "PaymentMethodTokenizationParameters", "null", "TransactionInfo", "null", "MerchantInfo", "null", "ShippingAddressParameters", "null", "BillingAddressParameters", "null", "CardParameters", "null", "CardRequirements", "null", "IsReadyToPayRequest", "null", "PaymentRequest", "null", "PaymentDetails", "null", "PaymentItem", "null", "PaymentOptions", "null", "PaymentMethodData", "null", "PaymentResponse", "null", "PaymentAddress", "null", "loadPaymentData", "null", "isReadyToPay", "null", "setTransactionInfo", "null", "setMerchantInfo", "null", "setAllowedPaymentMethods", "null", "setShippingAddressRequired", "null", "setShippingAddressParameters", "null", "setEmailRequired", "null", "setBillingAddressRequired", "null", "setBillingAddressParameters", "null", "setCardRequirements", "null", "setPaymentMethodTokenizationParameters", "null", "getPaymentMethodToken", "null", "getCardInfo", "null", "getShippingAddress", "null", "null", "ENVIRONMENT_TEST", "null", "ENVIRONMENT_PRODUCTION", "null", "PAYMENT_METHOD_CARD", "null", "PAYMENT_METHOD_TOKENIZED_CARD", "null", "Wallet", "null", "null", "null", "null", "null", "Transaction", "null", "Address", "null", "Builder", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("WalletClient a0 = null; PaymentsClient a1 = null; WalletConstants a2 = null; WalletOptions a3 = null; PaymentData a4 = null; PaymentDataRequest a5 = null; PaymentMethodToken a6 = null; PaymentMethodTokenizationParameters a7 = null; TransactionInfo a8 = null; MerchantInfo a9 = null; ShippingAddressParameters a10 = null; BillingAddressParameters a11 = null; CardParameters a12 = null; CardRequirements a13 = null; IsReadyToPayRequest a14 = null; PaymentRequest a15 = null; PaymentDetails a16 = null; PaymentItem a17 = null; PaymentOptions a18 = null; PaymentMethodData a19 = null; PaymentResponse a20 = null; PaymentAddress a21 = null; loadPaymentData a22 = null; isReadyToPay a23 = null; setTransactionInfo a24 = null; setMerchantInfo a25 = null; setAllowedPaymentMethods a26 = null; setShippingAddressRequired a27 = null; setShippingAddressParameters a28 = null; setEmailRequired a29 = null; setBillingAddressRequired a30 = null; setBillingAddressParameters a31 = null; setCardRequirements a32 = null; setPaymentMethodTokenizationParameters a33 = null; getPaymentMethodToken a34 = null; getCardInfo a35 = null; getShippingAddress a36 = null; getEmail a37 = null; ENVIRONMENT_TEST a38 = null; ENVIRONMENT_PRODUCTION a39 = null; PAYMENT_METHOD_CARD a40 = null; PAYMENT_METHOD_TOKENIZED_CARD a41 = null; Wallet a42 = null; Payment a43 = null; Card a44 = null; Token a45 = null; Merchant a46 = null; Transaction a47 = null; Address a48 = null; Builder a49 = null; getClient a50 = null; build a51 = null; amount a52 = null; currencyCode a53 = null; totalPrice a54 = null; status a55 = null; android a56 = null; androidx a57 = null; wallet a58 = null; payments a59 = null; gms a60 = null; google a61 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("WalletClient a0 = null; PaymentsClient a1 = null; WalletConstants a2 = null; WalletOptions a3 = null; PaymentData a4 = null; PaymentDataRequest a5 = null; PaymentMethodToken a6 = null; PaymentMethodTokenizationParameters a7 = null; TransactionInfo a8 = null; MerchantInfo a9 = null; ShippingAddressParameters a10 = null; BillingAddressParameters a11 = null; CardParameters a12 = null; CardRequirements a13 = null; IsReadyToPayRequest a14 = null; PaymentRequest a15 = null; PaymentDetails a16 = null; PaymentItem a17 = null; PaymentOptions a18 = null; PaymentMethodData a19 = null; PaymentResponse a20 = null; PaymentAddress a21 = null; loadPaymentData a22 = null; isReadyToPay a23 = null; setTransactionInfo a24 = null; setMerchantInfo a25 = null; setAllowedPaymentMethods a26 = null; setShippingAddressRequired a27 = null; setShippingAddressParameters a28 = null; setEmailRequired a29 = null; setBillingAddressRequired a30 = null; setBillingAddressParameters a31 = null; setCardRequirements a32 = null; setPaymentMethodTokenizationParameters a33 = null; getPaymentMethodToken a34 = null; getCardInfo a35 = null; getShippingAddress a36 = null; getEmail a37 = null; ENVIRONMENT_TEST a38 = null; ENVIRONMENT_PRODUCTION a39 = null; PAYMENT_METHOD_CARD a40 = null; PAYMENT_METHOD_TOKENIZED_CARD a41 = null; Wallet a42 = null; Payment a43 = null; Card a44 = null; Token a45 = null; Merchant a46 = null; Transaction a47 = null; Address a48 = null; Builder a49 = null; getClient a50 = null; build a51 = null; amount a52 = null; currencyCode a53 = null; totalPrice a54 = null; status a55 = null; android a56 = null; androidx a57 = null; wallet a58 = null; payments a59 = null; gms a60 = null; google a61 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("WalletClient", "null", "PaymentsClient", "null", "loadPaymentData", "null", "isReadyToPay", "null", "GenericObject", "null", "OfferObject", "null", "LoyaltyObject", "null", "GiftCardObject", "null", "EventTicketObject", "null", "FlightObject", "null", "TransitObject", "null", "WalletObjectsClient", "null", "PassObject", "null", "createWalletObjects", "null", "saveToWallet", "null", "getPaymentData", "null", "Wallet", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("WalletClient a0 = null; PaymentsClient a1 = null; loadPaymentData a2 = null; isReadyToPay a3 = null; GenericObject a4 = null; OfferObject a5 = null; LoyaltyObject a6 = null; GiftCardObject a7 = null; EventTicketObject a8 = null; FlightObject a9 = null; TransitObject a10 = null; WalletObjectsClient a11 = null; PassObject a12 = null; createWalletObjects a13 = null; saveToWallet a14 = null; getPaymentData a15 = null; Wallet a16 = null; Payment a17 = null; Card a18 = null; android a19 = null; androidx a20 = null; wallet a21 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("WalletClient a0 = null; PaymentsClient a1 = null; loadPaymentData a2 = null; isReadyToPay a3 = null; GenericObject a4 = null; OfferObject a5 = null; LoyaltyObject a6 = null; GiftCardObject a7 = null; EventTicketObject a8 = null; FlightObject a9 = null; TransitObject a10 = null; WalletObjectsClient a11 = null; PassObject a12 = null; createWalletObjects a13 = null; saveToWallet a14 = null; getPaymentData a15 = null; Wallet a16 = null; Payment a17 = null; Card a18 = null; android a19 = null; androidx a20 = null; wallet a21 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("var", "PKPass", "var", "PKPassLibrary", "var", "PKPaymentAuthorizationController", "var", "PKPaymentRequest", "var", "PKPayment", "var", "PKPaymentToken", "var", "PKPaymentMethod", "var", "PKPaymentSummaryItem", "var", "PKShippingMethod", "var", "PKContact", "var", "PKPaymentAuthorizationControllerDelegate", "var", "PKPaymentAuthorizationViewController", "var", "PKPaymentAuthorizationViewControllerDelegate", "var", "PKAddPassesViewController", "var", "PKAddPassesViewControllerDelegate", "var", "PKAddPaymentPassViewController", "var", "PKAddPaymentPassRequest", "var", "PKAddPaymentPassViewControllerDelegate", "var", "PKPaymentButton", "var", "PKPaymentNetwork", "var", "PKMerchantCapability", "var", "PKPaymentMethodType", "var", "PKPassType", "var", "PKBarcode", "var", "PKLabeledValue", "var", "PKPassField", "var", "PKSecureElementPass", "var", "PKPaymentPass", "var", "PKPaymentOrderDetails", "var", "PKRecurringPaymentRequest", "var", "PKDeferredPaymentRequest", "var", "PKAutomaticReloadPaymentRequest", "var", "canMakePayments", "var", "canMakePaymentsUsingNetworks", "var", "addPasses", "var", "containsPass", "var", "var", "openPaymentSetup", "var", "isPassLibraryAvailable", "var", "paymentAuthorizationControllerDidFinish", "var", "didAuthorizePayment", "var", "didSelectShippingMethod", "var", "didSelectPaymentMethod", "var", "didSelectShippingContact", "var", "passTypeIdentifier", "var", "var", "localizedName", "var", "localizedDescription", "var", "paymentToken", "var", "transactionIdentifier", "var", "paymentData", "var", "paymentMethod", "var", "shippingMethod", "var", "billingContact", "var", "shippingContact", "var", "merchantIdentifier", "var", "supportedNetworks", "var", "merchantCapabilities", "var", "requiredBillingContactFields", "var", "requiredShippingContactFields", "var", "paymentSummaryItems", "var", "var", "var", "var", "var", "var", "var", "var", "currencyCode", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: PKPass = x; var a1: PKPassLibrary = x; var a2: PKPaymentAuthorizationController = x; var a3: PKPaymentRequest = x; var a4: PKPayment = x; var a5: PKPaymentToken = x; var a6: PKPaymentMethod = x; var a7: PKPaymentSummaryItem = x; var a8: PKShippingMethod = x; var a9: PKContact = x; var a10: PKPaymentAuthorizationControllerDelegate = x; var a11: PKPaymentAuthorizationViewController = x; var a12: PKPaymentAuthorizationViewControllerDelegate = x; var a13: PKAddPassesViewController = x; var a14: PKAddPassesViewControllerDelegate = x; var a15: PKAddPaymentPassViewController = x; var a16: PKAddPaymentPassRequest = x; var a17: PKAddPaymentPassViewControllerDelegate = x; var a18: PKPaymentButton = x; var a19: PKPaymentNetwork = x; var a20: PKMerchantCapability = x; var a21: PKPaymentMethodType = x; var a22: PKPassType = x; var a23: PKBarcode = x; var a24: PKLabeledValue = x; var a25: PKPassField = x; var a26: PKSecureElementPass = x; var a27: PKPaymentPass = x; var a28: PKPaymentOrderDetails = x; var a29: PKRecurringPaymentRequest = x; var a30: PKDeferredPaymentRequest = x; var a31: PKAutomaticReloadPaymentRequest = x; var a32: canMakePayments = x; var a33: canMakePaymentsUsingNetworks = x; var a34: addPasses = x; var a35: containsPass = x; var a36: passes = x; var a37: openPaymentSetup = x; var a38: isPassLibraryAvailable = x; var a39: paymentAuthorizationControllerDidFinish = x; var a40: didAuthorizePayment = x; var a41: didSelectShippingMethod = x; var a42: didSelectPaymentMethod = x; var a43: didSelectShippingContact = x; var a44: passTypeIdentifier = x; var a45: serialNumber = x; var a46: localizedName = x; var a47: localizedDescription = x; var a48: paymentToken = x; var a49: transactionIdentifier = x; var a50: paymentData = x; var a51: paymentMethod = x; var a52: shippingMethod = x; var a53: billingContact = x; var a54: shippingContact = x; var a55: merchantIdentifier = x; var a56: supportedNetworks = x; var a57: merchantCapabilities = x; var a58: requiredBillingContactFields = x; var a59: requiredShippingContactFields = x; var a60: paymentSummaryItems = x; var a61: Wallet = x; var a62: Payment = x; var a63: Pass = x; var a64: Card = x; var a65: Token = x; var a66: amount = x; var a67: label = x; var a68: currencyCode = x; var a69: countryCode = x; var a70: delegate = x; var a71: passkit = x; var a72: wallet = x; var a73: payment = x; var a74: pass = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PKPass = x; var a1: PKPassLibrary = x; var a2: PKPaymentAuthorizationController = x; var a3: PKPaymentRequest = x; var a4: PKPayment = x; var a5: PKPaymentToken = x; var a6: PKPaymentMethod = x; var a7: PKPaymentSummaryItem = x; var a8: PKShippingMethod = x; var a9: PKContact = x; var a10: PKPaymentAuthorizationControllerDelegate = x; var a11: PKPaymentAuthorizationViewController = x; var a12: PKPaymentAuthorizationViewControllerDelegate = x; var a13: PKAddPassesViewController = x; var a14: PKAddPassesViewControllerDelegate = x; var a15: PKAddPaymentPassViewController = x; var a16: PKAddPaymentPassRequest = x; var a17: PKAddPaymentPassViewControllerDelegate = x; var a18: PKPaymentButton = x; var a19: PKPaymentNetwork = x; var a20: PKMerchantCapability = x; var a21: PKPaymentMethodType = x; var a22: PKPassType = x; var a23: PKBarcode = x; var a24: PKLabeledValue = x; var a25: PKPassField = x; var a26: PKSecureElementPass = x; var a27: PKPaymentPass = x; var a28: PKPaymentOrderDetails = x; var a29: PKRecurringPaymentRequest = x; var a30: PKDeferredPaymentRequest = x; var a31: PKAutomaticReloadPaymentRequest = x; var a32: canMakePayments = x; var a33: canMakePaymentsUsingNetworks = x; var a34: addPasses = x; var a35: containsPass = x; var a36: passes = x; var a37: openPaymentSetup = x; var a38: isPassLibraryAvailable = x; var a39: paymentAuthorizationControllerDidFinish = x; var a40: didAuthorizePayment = x; var a41: didSelectShippingMethod = x; var a42: didSelectPaymentMethod = x; var a43: didSelectShippingContact = x; var a44: passTypeIdentifier = x; var a45: serialNumber = x; var a46: localizedName = x; var a47: localizedDescription = x; var a48: paymentToken = x; var a49: transactionIdentifier = x; var a50: paymentData = x; var a51: paymentMethod = x; var a52: shippingMethod = x; var a53: billingContact = x; var a54: shippingContact = x; var a55: merchantIdentifier = x; var a56: supportedNetworks = x; var a57: merchantCapabilities = x; var a58: requiredBillingContactFields = x; var a59: requiredShippingContactFields = x; var a60: paymentSummaryItems = x; var a61: Wallet = x; var a62: Payment = x; var a63: Pass = x; var a64: Card = x; var a65: Token = x; var a66: amount = x; var a67: label = x; var a68: currencyCode = x; var a69: countryCode = x; var a70: delegate = x; var a71: passkit = x; var a72: wallet = x; var a73: payment = x; var a74: pass = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "PKPass", "var", "PKPassLibrary", "var", "PKPaymentAuthorizationController", "var", "PKIdentityPass", "var", "PKAddIdentityDocumentViewController", "var", "PKPaymentMerchantSession", "var", "PKPaymentTokenContext", "var", "PKDisbursementVoucher", "var", "PKPaymentDisbursement", "var", "PKPassLibraryDelegate", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: PKPass = x; var a1: PKPassLibrary = x; var a2: PKPaymentAuthorizationController = x; var a3: PKIdentityPass = x; var a4: PKAddIdentityDocumentViewController = x; var a5: PKPaymentMerchantSession = x; var a6: PKPaymentTokenContext = x; var a7: PKDisbursementVoucher = x; var a8: PKPaymentDisbursement = x; var a9: PKPassLibraryDelegate = x; var a10: Wallet = x; var a11: Payment = x; var a12: Pass = x; var a13: passkit = x; var a14: wallet = x; var a15: payment = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PKPass = x; var a1: PKPassLibrary = x; var a2: PKPaymentAuthorizationController = x; var a3: PKIdentityPass = x; var a4: PKAddIdentityDocumentViewController = x; var a5: PKPaymentMerchantSession = x; var a6: PKPaymentTokenContext = x; var a7: PKDisbursementVoucher = x; var a8: PKPaymentDisbursement = x; var a9: PKPassLibraryDelegate = x; var a10: Wallet = x; var a11: Payment = x; var a12: Pass = x; var a13: passkit = x; var a14: wallet = x; var a15: payment = x; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun wallet366JsScalaGroovyObjc() {
        // v0.1.366 wallet audit: JS ApplePayCancelEvent and canMakePayment, Scala WalletClient, Groovy WalletClient, ObjC PKAddPaymentPassViewController and canMakePayments.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "PaymentRequest", "const", "ApplePaySession", "const", "PaymentResponse", "const", "PaymentMethodChangeEvent", "const", "PaymentRequestUpdateEvent", "const", "PaymentDetailsInit", "const", "PaymentDetailsUpdate", "const", "PaymentItem", "const", "PaymentShippingOption", "const", "PaymentMethodData", "const", "PaymentOptions", "const", "PaymentAddress", "const", "ApplePayPaymentRequest", "const", "ApplePayLineItem", "const", "ApplePayShippingMethod", "const", "ApplePayPaymentContact", "const", "ApplePayPayment", "const", "ApplePayPaymentToken", "const", "ApplePayPaymentMethod", "const", "ApplePayValidateMerchantEvent", "const", "ApplePayPaymentMethodSelectedEvent", "const", "ApplePayShippingMethodSelectedEvent", "const", "ApplePayShippingContactSelectedEvent", "const", "ApplePayCancelEvent", "const", "ApplePayPaymentAuthorizedEvent", "const", "ApplePayError", "const", "canMakePayment", "const", "completeMerchantValidation", "const", "completePayment", "const", "completeShippingMethodSelection", "const", "completeShippingContactSelection", "const", "completePaymentMethodSelection", "const", "canMakePayments", "const", "canMakePaymentsWithActiveCard", "const", "openPaymentSetup", "const", "const", "onvalidatemerchant", "const", "onpaymentauthorized", "const", "const", "onshippingmethodselected", "const", "onshippingcontactselected", "const", "onpaymentmethodselected", "const", "onpaymentmethodchange", "const", "onshippingoptionchange", "const", "onshippingaddresschange", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "const", "const", "true"),
            keywords("const a0 = PaymentRequest; const a1 = ApplePaySession; const a2 = PaymentResponse; const a3 = PaymentMethodChangeEvent; const a4 = PaymentRequestUpdateEvent; const a5 = PaymentDetailsInit; const a6 = PaymentDetailsUpdate; const a7 = PaymentItem; const a8 = PaymentShippingOption; const a9 = PaymentMethodData; const a10 = PaymentOptions; const a11 = PaymentAddress; const a12 = ApplePayPaymentRequest; const a13 = ApplePayLineItem; const a14 = ApplePayShippingMethod; const a15 = ApplePayPaymentContact; const a16 = ApplePayPayment; const a17 = ApplePayPaymentToken; const a18 = ApplePayPaymentMethod; const a19 = ApplePayValidateMerchantEvent; const a20 = ApplePayPaymentMethodSelectedEvent; const a21 = ApplePayShippingMethodSelectedEvent; const a22 = ApplePayShippingContactSelectedEvent; const a23 = ApplePayCancelEvent; const a24 = ApplePayPaymentAuthorizedEvent; const a25 = ApplePayError; const a26 = canMakePayment; const a27 = completeMerchantValidation; const a28 = completePayment; const a29 = completeShippingMethodSelection; const a30 = completeShippingContactSelection; const a31 = completePaymentMethodSelection; const a32 = canMakePayments; const a33 = canMakePaymentsWithActiveCard; const a34 = openPaymentSetup; const a35 = supportsVersion; const a36 = onvalidatemerchant; const a37 = onpaymentauthorized; const a38 = oncancel; const a39 = onshippingmethodselected; const a40 = onshippingcontactselected; const a41 = onpaymentmethodselected; const a42 = onpaymentmethodchange; const a43 = onshippingoptionchange; const a44 = onshippingaddresschange; const a45 = show; const a46 = abort; const a47 = complete; const a48 = retry; const a49 = begin; const a50 = Payment; const a51 = Wallet; const a52 = Card; const a53 = Token; const a54 = amount; const a55 = label; const a56 = total; const a57 = currency; const a58 = window; const a59 = navigator; const a60 = applepay; const a61 = payment; const a62 = wallet; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PaymentRequest; const a1 = ApplePaySession; const a2 = PaymentResponse; const a3 = PaymentMethodChangeEvent; const a4 = PaymentRequestUpdateEvent; const a5 = PaymentDetailsInit; const a6 = PaymentDetailsUpdate; const a7 = PaymentItem; const a8 = PaymentShippingOption; const a9 = PaymentMethodData; const a10 = PaymentOptions; const a11 = PaymentAddress; const a12 = ApplePayPaymentRequest; const a13 = ApplePayLineItem; const a14 = ApplePayShippingMethod; const a15 = ApplePayPaymentContact; const a16 = ApplePayPayment; const a17 = ApplePayPaymentToken; const a18 = ApplePayPaymentMethod; const a19 = ApplePayValidateMerchantEvent; const a20 = ApplePayPaymentMethodSelectedEvent; const a21 = ApplePayShippingMethodSelectedEvent; const a22 = ApplePayShippingContactSelectedEvent; const a23 = ApplePayCancelEvent; const a24 = ApplePayPaymentAuthorizedEvent; const a25 = ApplePayError; const a26 = canMakePayment; const a27 = completeMerchantValidation; const a28 = completePayment; const a29 = completeShippingMethodSelection; const a30 = completeShippingContactSelection; const a31 = completePaymentMethodSelection; const a32 = canMakePayments; const a33 = canMakePaymentsWithActiveCard; const a34 = openPaymentSetup; const a35 = supportsVersion; const a36 = onvalidatemerchant; const a37 = onpaymentauthorized; const a38 = oncancel; const a39 = onshippingmethodselected; const a40 = onshippingcontactselected; const a41 = onpaymentmethodselected; const a42 = onpaymentmethodchange; const a43 = onshippingoptionchange; const a44 = onshippingaddresschange; const a45 = show; const a46 = abort; const a47 = complete; const a48 = retry; const a49 = begin; const a50 = Payment; const a51 = Wallet; const a52 = Card; const a53 = Token; const a54 = amount; const a55 = label; const a56 = total; const a57 = currency; const a58 = window; const a59 = navigator; const a60 = applepay; const a61 = payment; const a62 = wallet; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "PaymentRequest", "const", "ApplePaySession", "const", "PaymentCredential", "const", "PaymentManager", "const", "PaymentHandler", "const", "PaymentRequestEvent", "const", "CanMakePaymentEvent", "const", "PaymentRequestDetailsUpdate", "const", "PaymentValidationErrors", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = PaymentRequest; const a1 = ApplePaySession; const a2 = PaymentCredential; const a3 = PaymentManager; const a4 = PaymentHandler; const a5 = PaymentRequestEvent; const a6 = CanMakePaymentEvent; const a7 = PaymentRequestDetailsUpdate; const a8 = PaymentValidationErrors; const a9 = show; const a10 = complete; const a11 = abort; const a12 = window; const a13 = navigator; const a14 = applepay; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PaymentRequest; const a1 = ApplePaySession; const a2 = PaymentCredential; const a3 = PaymentManager; const a4 = PaymentHandler; const a5 = PaymentRequestEvent; const a6 = CanMakePaymentEvent; const a7 = PaymentRequestDetailsUpdate; const a8 = PaymentValidationErrors; const a9 = show; const a10 = complete; const a11 = abort; const a12 = window; const a13 = navigator; const a14 = applepay; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "PaymentRequest", "let", "ApplePaySession", "let", "PaymentResponse", "let", "PaymentMethodChangeEvent", "let", "PaymentRequestUpdateEvent", "let", "PaymentDetailsInit", "let", "PaymentDetailsUpdate", "let", "PaymentItem", "let", "PaymentShippingOption", "let", "PaymentMethodData", "let", "PaymentOptions", "let", "PaymentAddress", "let", "ApplePayPaymentRequest", "let", "ApplePayLineItem", "let", "ApplePayShippingMethod", "let", "ApplePayPaymentContact", "let", "ApplePayPayment", "let", "ApplePayPaymentToken", "let", "ApplePayPaymentMethod", "let", "ApplePayValidateMerchantEvent", "let", "ApplePayPaymentMethodSelectedEvent", "let", "ApplePayShippingMethodSelectedEvent", "let", "ApplePayShippingContactSelectedEvent", "let", "ApplePayCancelEvent", "let", "ApplePayPaymentAuthorizedEvent", "let", "ApplePayError", "let", "canMakePayment", "let", "completeMerchantValidation", "let", "completePayment", "let", "completeShippingMethodSelection", "let", "completeShippingContactSelection", "let", "completePaymentMethodSelection", "let", "canMakePayments", "let", "canMakePaymentsWithActiveCard", "let", "openPaymentSetup", "let", "let", "onvalidatemerchant", "let", "onpaymentauthorized", "let", "let", "onshippingmethodselected", "let", "onshippingcontactselected", "let", "onpaymentmethodselected", "let", "onpaymentmethodchange", "let", "onshippingoptionchange", "let", "onshippingaddresschange", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "let", "let", "const", "boolean", "true"),
            keywords("let a0: PaymentRequest = x; let a1: ApplePaySession = x; let a2: PaymentResponse = x; let a3: PaymentMethodChangeEvent = x; let a4: PaymentRequestUpdateEvent = x; let a5: PaymentDetailsInit = x; let a6: PaymentDetailsUpdate = x; let a7: PaymentItem = x; let a8: PaymentShippingOption = x; let a9: PaymentMethodData = x; let a10: PaymentOptions = x; let a11: PaymentAddress = x; let a12: ApplePayPaymentRequest = x; let a13: ApplePayLineItem = x; let a14: ApplePayShippingMethod = x; let a15: ApplePayPaymentContact = x; let a16: ApplePayPayment = x; let a17: ApplePayPaymentToken = x; let a18: ApplePayPaymentMethod = x; let a19: ApplePayValidateMerchantEvent = x; let a20: ApplePayPaymentMethodSelectedEvent = x; let a21: ApplePayShippingMethodSelectedEvent = x; let a22: ApplePayShippingContactSelectedEvent = x; let a23: ApplePayCancelEvent = x; let a24: ApplePayPaymentAuthorizedEvent = x; let a25: ApplePayError = x; let a26: canMakePayment = x; let a27: completeMerchantValidation = x; let a28: completePayment = x; let a29: completeShippingMethodSelection = x; let a30: completeShippingContactSelection = x; let a31: completePaymentMethodSelection = x; let a32: canMakePayments = x; let a33: canMakePaymentsWithActiveCard = x; let a34: openPaymentSetup = x; let a35: supportsVersion = x; let a36: onvalidatemerchant = x; let a37: onpaymentauthorized = x; let a38: oncancel = x; let a39: onshippingmethodselected = x; let a40: onshippingcontactselected = x; let a41: onpaymentmethodselected = x; let a42: onpaymentmethodchange = x; let a43: onshippingoptionchange = x; let a44: onshippingaddresschange = x; let a45: show = x; let a46: abort = x; let a47: complete = x; let a48: retry = x; let a49: begin = x; let a50: Payment = x; let a51: Wallet = x; let a52: Card = x; let a53: Token = x; let a54: amount = x; let a55: label = x; let a56: total = x; let a57: currency = x; let a58: window = x; let a59: navigator = x; let a60: applepay = x; let a61: payment = x; let a62: wallet = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PaymentRequest = x; let a1: ApplePaySession = x; let a2: PaymentResponse = x; let a3: PaymentMethodChangeEvent = x; let a4: PaymentRequestUpdateEvent = x; let a5: PaymentDetailsInit = x; let a6: PaymentDetailsUpdate = x; let a7: PaymentItem = x; let a8: PaymentShippingOption = x; let a9: PaymentMethodData = x; let a10: PaymentOptions = x; let a11: PaymentAddress = x; let a12: ApplePayPaymentRequest = x; let a13: ApplePayLineItem = x; let a14: ApplePayShippingMethod = x; let a15: ApplePayPaymentContact = x; let a16: ApplePayPayment = x; let a17: ApplePayPaymentToken = x; let a18: ApplePayPaymentMethod = x; let a19: ApplePayValidateMerchantEvent = x; let a20: ApplePayPaymentMethodSelectedEvent = x; let a21: ApplePayShippingMethodSelectedEvent = x; let a22: ApplePayShippingContactSelectedEvent = x; let a23: ApplePayCancelEvent = x; let a24: ApplePayPaymentAuthorizedEvent = x; let a25: ApplePayError = x; let a26: canMakePayment = x; let a27: completeMerchantValidation = x; let a28: completePayment = x; let a29: completeShippingMethodSelection = x; let a30: completeShippingContactSelection = x; let a31: completePaymentMethodSelection = x; let a32: canMakePayments = x; let a33: canMakePaymentsWithActiveCard = x; let a34: openPaymentSetup = x; let a35: supportsVersion = x; let a36: onvalidatemerchant = x; let a37: onpaymentauthorized = x; let a38: oncancel = x; let a39: onshippingmethodselected = x; let a40: onshippingcontactselected = x; let a41: onpaymentmethodselected = x; let a42: onpaymentmethodchange = x; let a43: onshippingoptionchange = x; let a44: onshippingaddresschange = x; let a45: show = x; let a46: abort = x; let a47: complete = x; let a48: retry = x; let a49: begin = x; let a50: Payment = x; let a51: Wallet = x; let a52: Card = x; let a53: Token = x; let a54: amount = x; let a55: label = x; let a56: total = x; let a57: currency = x; let a58: window = x; let a59: navigator = x; let a60: applepay = x; let a61: payment = x; let a62: wallet = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "PaymentRequest", "let", "ApplePaySession", "let", "PaymentCredential", "let", "PaymentManager", "let", "PaymentHandler", "let", "PaymentRequestEvent", "let", "CanMakePaymentEvent", "let", "PaymentRequestDetailsUpdate", "let", "PaymentValidationErrors", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: PaymentRequest = x; let a1: ApplePaySession = x; let a2: PaymentCredential = x; let a3: PaymentManager = x; let a4: PaymentHandler = x; let a5: PaymentRequestEvent = x; let a6: CanMakePaymentEvent = x; let a7: PaymentRequestDetailsUpdate = x; let a8: PaymentValidationErrors = x; let a9: show = x; let a10: complete = x; let a11: abort = x; let a12: window = x; let a13: navigator = x; let a14: applepay = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PaymentRequest = x; let a1: ApplePaySession = x; let a2: PaymentCredential = x; let a3: PaymentManager = x; let a4: PaymentHandler = x; let a5: PaymentRequestEvent = x; let a6: CanMakePaymentEvent = x; let a7: PaymentRequestDetailsUpdate = x; let a8: PaymentValidationErrors = x; let a9: show = x; let a10: complete = x; let a11: abort = x; let a12: window = x; let a13: navigator = x; let a14: applepay = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("val", "WalletClient", "null", "val", "PaymentsClient", "null", "val", "WalletConstants", "null", "val", "WalletOptions", "null", "val", "PaymentData", "null", "val", "PaymentDataRequest", "null", "val", "PaymentMethodToken", "null", "val", "PaymentMethodTokenizationParameters", "null", "val", "TransactionInfo", "null", "val", "MerchantInfo", "null", "val", "ShippingAddressParameters", "null", "val", "BillingAddressParameters", "null", "val", "CardParameters", "null", "val", "CardRequirements", "null", "val", "IsReadyToPayRequest", "null", "val", "PaymentRequest", "null", "val", "PaymentDetails", "null", "val", "PaymentItem", "null", "val", "PaymentOptions", "null", "val", "PaymentMethodData", "null", "val", "PaymentResponse", "null", "val", "PaymentAddress", "null", "val", "loadPaymentData", "null", "val", "isReadyToPay", "null", "val", "setTransactionInfo", "null", "val", "setMerchantInfo", "null", "val", "setAllowedPaymentMethods", "null", "val", "setShippingAddressRequired", "null", "val", "setShippingAddressParameters", "null", "val", "setEmailRequired", "null", "val", "setBillingAddressRequired", "null", "val", "setBillingAddressParameters", "null", "val", "setCardRequirements", "null", "val", "setPaymentMethodTokenizationParameters", "null", "val", "getPaymentMethodToken", "null", "val", "getCardInfo", "null", "val", "getShippingAddress", "null", "val", "null", "val", "ENVIRONMENT_TEST", "null", "val", "ENVIRONMENT_PRODUCTION", "null", "val", "PAYMENT_METHOD_CARD", "null", "val", "PAYMENT_METHOD_TOKENIZED_CARD", "null", "val", "Wallet", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "Transaction", "null", "val", "Address", "null", "val", "Builder", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: WalletClient = null; val a1: PaymentsClient = null; val a2: WalletConstants = null; val a3: WalletOptions = null; val a4: PaymentData = null; val a5: PaymentDataRequest = null; val a6: PaymentMethodToken = null; val a7: PaymentMethodTokenizationParameters = null; val a8: TransactionInfo = null; val a9: MerchantInfo = null; val a10: ShippingAddressParameters = null; val a11: BillingAddressParameters = null; val a12: CardParameters = null; val a13: CardRequirements = null; val a14: IsReadyToPayRequest = null; val a15: PaymentRequest = null; val a16: PaymentDetails = null; val a17: PaymentItem = null; val a18: PaymentOptions = null; val a19: PaymentMethodData = null; val a20: PaymentResponse = null; val a21: PaymentAddress = null; val a22: loadPaymentData = null; val a23: isReadyToPay = null; val a24: setTransactionInfo = null; val a25: setMerchantInfo = null; val a26: setAllowedPaymentMethods = null; val a27: setShippingAddressRequired = null; val a28: setShippingAddressParameters = null; val a29: setEmailRequired = null; val a30: setBillingAddressRequired = null; val a31: setBillingAddressParameters = null; val a32: setCardRequirements = null; val a33: setPaymentMethodTokenizationParameters = null; val a34: getPaymentMethodToken = null; val a35: getCardInfo = null; val a36: getShippingAddress = null; val a37: getEmail = null; val a38: ENVIRONMENT_TEST = null; val a39: ENVIRONMENT_PRODUCTION = null; val a40: PAYMENT_METHOD_CARD = null; val a41: PAYMENT_METHOD_TOKENIZED_CARD = null; val a42: Wallet = null; val a43: Payment = null; val a44: Card = null; val a45: Token = null; val a46: Merchant = null; val a47: Transaction = null; val a48: Address = null; val a49: Builder = null; val a50: getClient = null; val a51: build = null; val a52: amount = null; val a53: currencyCode = null; val a54: totalPrice = null; val a55: status = null; val a56: android = null; val a57: androidx = null; val a58: wallet = null; val a59: payments = null; val a60: gms = null; val a61: google = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WalletClient = null; val a1: PaymentsClient = null; val a2: WalletConstants = null; val a3: WalletOptions = null; val a4: PaymentData = null; val a5: PaymentDataRequest = null; val a6: PaymentMethodToken = null; val a7: PaymentMethodTokenizationParameters = null; val a8: TransactionInfo = null; val a9: MerchantInfo = null; val a10: ShippingAddressParameters = null; val a11: BillingAddressParameters = null; val a12: CardParameters = null; val a13: CardRequirements = null; val a14: IsReadyToPayRequest = null; val a15: PaymentRequest = null; val a16: PaymentDetails = null; val a17: PaymentItem = null; val a18: PaymentOptions = null; val a19: PaymentMethodData = null; val a20: PaymentResponse = null; val a21: PaymentAddress = null; val a22: loadPaymentData = null; val a23: isReadyToPay = null; val a24: setTransactionInfo = null; val a25: setMerchantInfo = null; val a26: setAllowedPaymentMethods = null; val a27: setShippingAddressRequired = null; val a28: setShippingAddressParameters = null; val a29: setEmailRequired = null; val a30: setBillingAddressRequired = null; val a31: setBillingAddressParameters = null; val a32: setCardRequirements = null; val a33: setPaymentMethodTokenizationParameters = null; val a34: getPaymentMethodToken = null; val a35: getCardInfo = null; val a36: getShippingAddress = null; val a37: getEmail = null; val a38: ENVIRONMENT_TEST = null; val a39: ENVIRONMENT_PRODUCTION = null; val a40: PAYMENT_METHOD_CARD = null; val a41: PAYMENT_METHOD_TOKENIZED_CARD = null; val a42: Wallet = null; val a43: Payment = null; val a44: Card = null; val a45: Token = null; val a46: Merchant = null; val a47: Transaction = null; val a48: Address = null; val a49: Builder = null; val a50: getClient = null; val a51: build = null; val a52: amount = null; val a53: currencyCode = null; val a54: totalPrice = null; val a55: status = null; val a56: android = null; val a57: androidx = null; val a58: wallet = null; val a59: payments = null; val a60: gms = null; val a61: google = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "WalletClient", "null", "val", "PaymentsClient", "null", "val", "loadPaymentData", "null", "val", "isReadyToPay", "null", "val", "GenericObject", "null", "val", "OfferObject", "null", "val", "LoyaltyObject", "null", "val", "GiftCardObject", "null", "val", "EventTicketObject", "null", "val", "FlightObject", "null", "val", "TransitObject", "null", "val", "WalletObjectsClient", "null", "val", "PassObject", "null", "val", "createWalletObjects", "null", "val", "saveToWallet", "null", "val", "getPaymentData", "null", "val", "Wallet", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: WalletClient = null; val a1: PaymentsClient = null; val a2: loadPaymentData = null; val a3: isReadyToPay = null; val a4: GenericObject = null; val a5: OfferObject = null; val a6: LoyaltyObject = null; val a7: GiftCardObject = null; val a8: EventTicketObject = null; val a9: FlightObject = null; val a10: TransitObject = null; val a11: WalletObjectsClient = null; val a12: PassObject = null; val a13: createWalletObjects = null; val a14: saveToWallet = null; val a15: getPaymentData = null; val a16: Wallet = null; val a17: Payment = null; val a18: Card = null; val a19: android = null; val a20: androidx = null; val a21: wallet = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WalletClient = null; val a1: PaymentsClient = null; val a2: loadPaymentData = null; val a3: isReadyToPay = null; val a4: GenericObject = null; val a5: OfferObject = null; val a6: LoyaltyObject = null; val a7: GiftCardObject = null; val a8: EventTicketObject = null; val a9: FlightObject = null; val a10: TransitObject = null; val a11: WalletObjectsClient = null; val a12: PassObject = null; val a13: createWalletObjects = null; val a14: saveToWallet = null; val a15: getPaymentData = null; val a16: Wallet = null; val a17: Payment = null; val a18: Card = null; val a19: android = null; val a20: androidx = null; val a21: wallet = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("WalletClient", "null", "PaymentsClient", "null", "WalletConstants", "null", "WalletOptions", "null", "PaymentData", "null", "PaymentDataRequest", "null", "PaymentMethodToken", "null", "PaymentMethodTokenizationParameters", "null", "TransactionInfo", "null", "MerchantInfo", "null", "ShippingAddressParameters", "null", "BillingAddressParameters", "null", "CardParameters", "null", "CardRequirements", "null", "IsReadyToPayRequest", "null", "PaymentRequest", "null", "PaymentDetails", "null", "PaymentItem", "null", "PaymentOptions", "null", "PaymentMethodData", "null", "PaymentResponse", "null", "PaymentAddress", "null", "loadPaymentData", "null", "isReadyToPay", "null", "setTransactionInfo", "null", "setMerchantInfo", "null", "setAllowedPaymentMethods", "null", "setShippingAddressRequired", "null", "setShippingAddressParameters", "null", "setEmailRequired", "null", "setBillingAddressRequired", "null", "setBillingAddressParameters", "null", "setCardRequirements", "null", "setPaymentMethodTokenizationParameters", "null", "getPaymentMethodToken", "null", "getCardInfo", "null", "getShippingAddress", "null", "null", "ENVIRONMENT_TEST", "null", "ENVIRONMENT_PRODUCTION", "null", "PAYMENT_METHOD_CARD", "null", "PAYMENT_METHOD_TOKENIZED_CARD", "null", "Wallet", "null", "null", "null", "null", "null", "Transaction", "null", "Address", "null", "Builder", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("WalletClient a0 = null; PaymentsClient a1 = null; WalletConstants a2 = null; WalletOptions a3 = null; PaymentData a4 = null; PaymentDataRequest a5 = null; PaymentMethodToken a6 = null; PaymentMethodTokenizationParameters a7 = null; TransactionInfo a8 = null; MerchantInfo a9 = null; ShippingAddressParameters a10 = null; BillingAddressParameters a11 = null; CardParameters a12 = null; CardRequirements a13 = null; IsReadyToPayRequest a14 = null; PaymentRequest a15 = null; PaymentDetails a16 = null; PaymentItem a17 = null; PaymentOptions a18 = null; PaymentMethodData a19 = null; PaymentResponse a20 = null; PaymentAddress a21 = null; loadPaymentData a22 = null; isReadyToPay a23 = null; setTransactionInfo a24 = null; setMerchantInfo a25 = null; setAllowedPaymentMethods a26 = null; setShippingAddressRequired a27 = null; setShippingAddressParameters a28 = null; setEmailRequired a29 = null; setBillingAddressRequired a30 = null; setBillingAddressParameters a31 = null; setCardRequirements a32 = null; setPaymentMethodTokenizationParameters a33 = null; getPaymentMethodToken a34 = null; getCardInfo a35 = null; getShippingAddress a36 = null; getEmail a37 = null; ENVIRONMENT_TEST a38 = null; ENVIRONMENT_PRODUCTION a39 = null; PAYMENT_METHOD_CARD a40 = null; PAYMENT_METHOD_TOKENIZED_CARD a41 = null; Wallet a42 = null; Payment a43 = null; Card a44 = null; Token a45 = null; Merchant a46 = null; Transaction a47 = null; Address a48 = null; Builder a49 = null; getClient a50 = null; build a51 = null; amount a52 = null; currencyCode a53 = null; totalPrice a54 = null; status a55 = null; android a56 = null; androidx a57 = null; wallet a58 = null; payments a59 = null; gms a60 = null; google a61 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("WalletClient a0 = null; PaymentsClient a1 = null; WalletConstants a2 = null; WalletOptions a3 = null; PaymentData a4 = null; PaymentDataRequest a5 = null; PaymentMethodToken a6 = null; PaymentMethodTokenizationParameters a7 = null; TransactionInfo a8 = null; MerchantInfo a9 = null; ShippingAddressParameters a10 = null; BillingAddressParameters a11 = null; CardParameters a12 = null; CardRequirements a13 = null; IsReadyToPayRequest a14 = null; PaymentRequest a15 = null; PaymentDetails a16 = null; PaymentItem a17 = null; PaymentOptions a18 = null; PaymentMethodData a19 = null; PaymentResponse a20 = null; PaymentAddress a21 = null; loadPaymentData a22 = null; isReadyToPay a23 = null; setTransactionInfo a24 = null; setMerchantInfo a25 = null; setAllowedPaymentMethods a26 = null; setShippingAddressRequired a27 = null; setShippingAddressParameters a28 = null; setEmailRequired a29 = null; setBillingAddressRequired a30 = null; setBillingAddressParameters a31 = null; setCardRequirements a32 = null; setPaymentMethodTokenizationParameters a33 = null; getPaymentMethodToken a34 = null; getCardInfo a35 = null; getShippingAddress a36 = null; getEmail a37 = null; ENVIRONMENT_TEST a38 = null; ENVIRONMENT_PRODUCTION a39 = null; PAYMENT_METHOD_CARD a40 = null; PAYMENT_METHOD_TOKENIZED_CARD a41 = null; Wallet a42 = null; Payment a43 = null; Card a44 = null; Token a45 = null; Merchant a46 = null; Transaction a47 = null; Address a48 = null; Builder a49 = null; getClient a50 = null; build a51 = null; amount a52 = null; currencyCode a53 = null; totalPrice a54 = null; status a55 = null; android a56 = null; androidx a57 = null; wallet a58 = null; payments a59 = null; gms a60 = null; google a61 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("WalletClient", "null", "PaymentsClient", "null", "loadPaymentData", "null", "isReadyToPay", "null", "GenericObject", "null", "OfferObject", "null", "LoyaltyObject", "null", "GiftCardObject", "null", "EventTicketObject", "null", "FlightObject", "null", "TransitObject", "null", "WalletObjectsClient", "null", "PassObject", "null", "createWalletObjects", "null", "saveToWallet", "null", "getPaymentData", "null", "Wallet", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("WalletClient a0 = null; PaymentsClient a1 = null; loadPaymentData a2 = null; isReadyToPay a3 = null; GenericObject a4 = null; OfferObject a5 = null; LoyaltyObject a6 = null; GiftCardObject a7 = null; EventTicketObject a8 = null; FlightObject a9 = null; TransitObject a10 = null; WalletObjectsClient a11 = null; PassObject a12 = null; createWalletObjects a13 = null; saveToWallet a14 = null; getPaymentData a15 = null; Wallet a16 = null; Payment a17 = null; Card a18 = null; android a19 = null; androidx a20 = null; wallet a21 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("WalletClient a0 = null; PaymentsClient a1 = null; loadPaymentData a2 = null; isReadyToPay a3 = null; GenericObject a4 = null; OfferObject a5 = null; LoyaltyObject a6 = null; GiftCardObject a7 = null; EventTicketObject a8 = null; FlightObject a9 = null; TransitObject a10 = null; WalletObjectsClient a11 = null; PassObject a12 = null; createWalletObjects a13 = null; saveToWallet a14 = null; getPaymentData a15 = null; Wallet a16 = null; Payment a17 = null; Card a18 = null; android a19 = null; androidx a20 = null; wallet a21 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("PKPass", "nil", "PKPassLibrary", "nil", "PKPaymentAuthorizationController", "nil", "PKPaymentRequest", "nil", "PKPayment", "nil", "PKPaymentToken", "nil", "PKPaymentMethod", "nil", "PKPaymentSummaryItem", "nil", "PKShippingMethod", "nil", "PKContact", "nil", "PKPaymentAuthorizationControllerDelegate", "nil", "PKPaymentAuthorizationViewController", "nil", "PKPaymentAuthorizationViewControllerDelegate", "nil", "PKAddPassesViewController", "nil", "PKAddPassesViewControllerDelegate", "nil", "PKAddPaymentPassViewController", "nil", "PKAddPaymentPassRequest", "nil", "PKAddPaymentPassViewControllerDelegate", "nil", "PKPaymentButton", "nil", "PKPaymentNetwork", "nil", "PKMerchantCapability", "nil", "PKPaymentMethodType", "nil", "PKPassType", "nil", "PKBarcode", "nil", "PKLabeledValue", "nil", "PKPassField", "nil", "PKSecureElementPass", "nil", "PKPaymentPass", "nil", "PKPaymentOrderDetails", "nil", "PKRecurringPaymentRequest", "nil", "PKDeferredPaymentRequest", "nil", "PKAutomaticReloadPaymentRequest", "nil", "canMakePayments", "nil", "canMakePaymentsUsingNetworks", "nil", "addPasses", "nil", "containsPass", "nil", "nil", "openPaymentSetup", "nil", "isPassLibraryAvailable", "nil", "paymentAuthorizationControllerDidFinish", "nil", "paymentAuthorizationViewControllerDidFinish", "nil", "didAuthorizePayment", "nil", "didSelectShippingMethod", "nil", "didSelectPaymentMethod", "nil", "didSelectShippingContact", "nil", "addPassesViewControllerDidFinish", "nil", "passTypeIdentifier", "nil", "nil", "localizedName", "nil", "localizedDescription", "nil", "paymentToken", "nil", "transactionIdentifier", "nil", "paymentData", "nil", "paymentMethod", "nil", "shippingMethod", "nil", "billingContact", "nil", "shippingContact", "nil", "merchantIdentifier", "nil", "supportedNetworks", "nil", "merchantCapabilities", "nil", "requiredBillingContactFields", "nil", "requiredShippingContactFields", "nil", "paymentSummaryItems", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "currencyCode", "nil", "countryCode", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("PKPass *a0 = nil; PKPassLibrary *a1 = nil; PKPaymentAuthorizationController *a2 = nil; PKPaymentRequest *a3 = nil; PKPayment *a4 = nil; PKPaymentToken *a5 = nil; PKPaymentMethod *a6 = nil; PKPaymentSummaryItem *a7 = nil; PKShippingMethod *a8 = nil; PKContact *a9 = nil; PKPaymentAuthorizationControllerDelegate *a10 = nil; PKPaymentAuthorizationViewController *a11 = nil; PKPaymentAuthorizationViewControllerDelegate *a12 = nil; PKAddPassesViewController *a13 = nil; PKAddPassesViewControllerDelegate *a14 = nil; PKAddPaymentPassViewController *a15 = nil; PKAddPaymentPassRequest *a16 = nil; PKAddPaymentPassViewControllerDelegate *a17 = nil; PKPaymentButton *a18 = nil; PKPaymentNetwork *a19 = nil; PKMerchantCapability *a20 = nil; PKPaymentMethodType *a21 = nil; PKPassType *a22 = nil; PKBarcode *a23 = nil; PKLabeledValue *a24 = nil; PKPassField *a25 = nil; PKSecureElementPass *a26 = nil; PKPaymentPass *a27 = nil; PKPaymentOrderDetails *a28 = nil; PKRecurringPaymentRequest *a29 = nil; PKDeferredPaymentRequest *a30 = nil; PKAutomaticReloadPaymentRequest *a31 = nil; canMakePayments *a32 = nil; canMakePaymentsUsingNetworks *a33 = nil; addPasses *a34 = nil; containsPass *a35 = nil; passes *a36 = nil; openPaymentSetup *a37 = nil; isPassLibraryAvailable *a38 = nil; paymentAuthorizationControllerDidFinish *a39 = nil; paymentAuthorizationViewControllerDidFinish *a40 = nil; didAuthorizePayment *a41 = nil; didSelectShippingMethod *a42 = nil; didSelectPaymentMethod *a43 = nil; didSelectShippingContact *a44 = nil; addPassesViewControllerDidFinish *a45 = nil; passTypeIdentifier *a46 = nil; serialNumber *a47 = nil; localizedName *a48 = nil; localizedDescription *a49 = nil; paymentToken *a50 = nil; transactionIdentifier *a51 = nil; paymentData *a52 = nil; paymentMethod *a53 = nil; shippingMethod *a54 = nil; billingContact *a55 = nil; shippingContact *a56 = nil; merchantIdentifier *a57 = nil; supportedNetworks *a58 = nil; merchantCapabilities *a59 = nil; requiredBillingContactFields *a60 = nil; requiredShippingContactFields *a61 = nil; paymentSummaryItems *a62 = nil; Wallet *a63 = nil; Payment *a64 = nil; Pass *a65 = nil; Card *a66 = nil; Token *a67 = nil; amount *a68 = nil; label *a69 = nil; currencyCode *a70 = nil; countryCode *a71 = nil; delegate *a72 = nil; passkit *a73 = nil; wallet *a74 = nil; payment *a75 = nil; pass *a76 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("PKPass *a0 = nil; PKPassLibrary *a1 = nil; PKPaymentAuthorizationController *a2 = nil; PKPaymentRequest *a3 = nil; PKPayment *a4 = nil; PKPaymentToken *a5 = nil; PKPaymentMethod *a6 = nil; PKPaymentSummaryItem *a7 = nil; PKShippingMethod *a8 = nil; PKContact *a9 = nil; PKPaymentAuthorizationControllerDelegate *a10 = nil; PKPaymentAuthorizationViewController *a11 = nil; PKPaymentAuthorizationViewControllerDelegate *a12 = nil; PKAddPassesViewController *a13 = nil; PKAddPassesViewControllerDelegate *a14 = nil; PKAddPaymentPassViewController *a15 = nil; PKAddPaymentPassRequest *a16 = nil; PKAddPaymentPassViewControllerDelegate *a17 = nil; PKPaymentButton *a18 = nil; PKPaymentNetwork *a19 = nil; PKMerchantCapability *a20 = nil; PKPaymentMethodType *a21 = nil; PKPassType *a22 = nil; PKBarcode *a23 = nil; PKLabeledValue *a24 = nil; PKPassField *a25 = nil; PKSecureElementPass *a26 = nil; PKPaymentPass *a27 = nil; PKPaymentOrderDetails *a28 = nil; PKRecurringPaymentRequest *a29 = nil; PKDeferredPaymentRequest *a30 = nil; PKAutomaticReloadPaymentRequest *a31 = nil; canMakePayments *a32 = nil; canMakePaymentsUsingNetworks *a33 = nil; addPasses *a34 = nil; containsPass *a35 = nil; passes *a36 = nil; openPaymentSetup *a37 = nil; isPassLibraryAvailable *a38 = nil; paymentAuthorizationControllerDidFinish *a39 = nil; paymentAuthorizationViewControllerDidFinish *a40 = nil; didAuthorizePayment *a41 = nil; didSelectShippingMethod *a42 = nil; didSelectPaymentMethod *a43 = nil; didSelectShippingContact *a44 = nil; addPassesViewControllerDidFinish *a45 = nil; passTypeIdentifier *a46 = nil; serialNumber *a47 = nil; localizedName *a48 = nil; localizedDescription *a49 = nil; paymentToken *a50 = nil; transactionIdentifier *a51 = nil; paymentData *a52 = nil; paymentMethod *a53 = nil; shippingMethod *a54 = nil; billingContact *a55 = nil; shippingContact *a56 = nil; merchantIdentifier *a57 = nil; supportedNetworks *a58 = nil; merchantCapabilities *a59 = nil; requiredBillingContactFields *a60 = nil; requiredShippingContactFields *a61 = nil; paymentSummaryItems *a62 = nil; Wallet *a63 = nil; Payment *a64 = nil; Pass *a65 = nil; Card *a66 = nil; Token *a67 = nil; amount *a68 = nil; label *a69 = nil; currencyCode *a70 = nil; countryCode *a71 = nil; delegate *a72 = nil; passkit *a73 = nil; wallet *a74 = nil; payment *a75 = nil; pass *a76 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("PKPass", "nil", "PKPassLibrary", "nil", "PKPaymentAuthorizationController", "nil", "PKIdentityPass", "nil", "PKAddIdentityDocumentViewController", "nil", "PKPaymentMerchantSession", "nil", "PKPaymentTokenContext", "nil", "PKDisbursementVoucher", "nil", "PKPaymentDisbursement", "nil", "PKPassLibraryDelegate", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("PKPass *a0 = nil; PKPassLibrary *a1 = nil; PKPaymentAuthorizationController *a2 = nil; PKIdentityPass *a3 = nil; PKAddIdentityDocumentViewController *a4 = nil; PKPaymentMerchantSession *a5 = nil; PKPaymentTokenContext *a6 = nil; PKDisbursementVoucher *a7 = nil; PKPaymentDisbursement *a8 = nil; PKPassLibraryDelegate *a9 = nil; Wallet *a10 = nil; Payment *a11 = nil; Pass *a12 = nil; passkit *a13 = nil; wallet *a14 = nil; payment *a15 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("PKPass *a0 = nil; PKPassLibrary *a1 = nil; PKPaymentAuthorizationController *a2 = nil; PKIdentityPass *a3 = nil; PKAddIdentityDocumentViewController *a4 = nil; PKPaymentMerchantSession *a5 = nil; PKPaymentTokenContext *a6 = nil; PKDisbursementVoucher *a7 = nil; PKPaymentDisbursement *a8 = nil; PKPassLibraryDelegate *a9 = nil; Wallet *a10 = nil; Payment *a11 = nil; Pass *a12 = nil; passkit *a13 = nil; wallet *a14 = nil; payment *a15 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun wallet366DartCsHtmlPythonConfirm() {
        // v0.1.366 wallet audit: Dart GooglePay stays plain, C# WalletClient stays plain; HTML data-wallet and lang dye as before, Python WalletClient stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "Card", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: GooglePay = x; var a1: ApplePay = x; var a2: PaymentItem = x; var a3: PayConfiguration = x; var a4: PaymentConfiguration = x; var a5: RawPaymentItem = x; var a6: PayButton = x; var a7: GooglePayButton = x; var a8: ApplePayButton = x; var a9: PaymentMethodData = x; var a10: WalletClient = x; var a11: PaymentsClient = x; var a12: PKPass = x; var a13: PaymentRequest = x; var a14: ApplePaySession = x; var a15: Wallet = x; var a16: Payment = x; var a17: Card = x; var a18: Token = x; var a19: amount = x; var a20: label = x; var a21: currency = x; var a22: flutter = x; var a23: pay = x; var a24: wallet = x; var a25: payment = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: GooglePay = x; var a1: ApplePay = x; var a2: PaymentItem = x; var a3: PayConfiguration = x; var a4: PaymentConfiguration = x; var a5: RawPaymentItem = x; var a6: PayButton = x; var a7: GooglePayButton = x; var a8: ApplePayButton = x; var a9: PaymentMethodData = x; var a10: WalletClient = x; var a11: PaymentsClient = x; var a12: PKPass = x; var a13: PaymentRequest = x; var a14: ApplePaySession = x; var a15: Wallet = x; var a16: Payment = x; var a17: Card = x; var a18: Token = x; var a19: amount = x; var a20: label = x; var a21: currency = x; var a22: flutter = x; var a23: pay = x; var a24: wallet = x; var a25: payment = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: GooglePay = x; var a1: ApplePay = x; var a2: PaymentItem = x; var a3: PayButton = x; var a4: GooglePayButton = x; var a5: ApplePayButton = x; var a6: RawPaymentItem = x; var a7: flutter = x; var a8: pay = x; var a9: wallet = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: GooglePay = x; var a1: ApplePay = x; var a2: PaymentItem = x; var a3: PayButton = x; var a4: GooglePayButton = x; var a5: ApplePayButton = x; var a6: RawPaymentItem = x; var a7: flutter = x; var a8: pay = x; var a9: wallet = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("PaymentRequest", "null", "PaymentDetails", "null", "PaymentItem", "null", "PaymentOptions", "null", "PaymentMethodData", "null", "PaymentResponse", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "Label", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("PaymentRequest a0 = null; PaymentDetails a1 = null; PaymentItem a2 = null; PaymentOptions a3 = null; PaymentMethodData a4 = null; PaymentResponse a5 = null; ApplePaySession a6 = null; WalletClient a7 = null; PaymentsClient a8 = null; PKPass a9 = null; PKPassLibrary a10 = null; Wallet a11 = null; Payment a12 = null; Card a13 = null; Token a14 = null; Amount a15 = null; Label a16 = null; Currency a17 = null; windows a18 = null; payments a19 = null; wallet a20 = null; pass a21 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PaymentRequest a0 = null; PaymentDetails a1 = null; PaymentItem a2 = null; PaymentOptions a3 = null; PaymentMethodData a4 = null; PaymentResponse a5 = null; ApplePaySession a6 = null; WalletClient a7 = null; PaymentsClient a8 = null; PKPass a9 = null; PKPassLibrary a10 = null; Wallet a11 = null; Payment a12 = null; Card a13 = null; Token a14 = null; Amount a15 = null; Label a16 = null; Currency a17 = null; windows a18 = null; payments a19 = null; wallet a20 = null; pass a21 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("PaymentRequest", "null", "PaymentDetails", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("PaymentRequest a0 = null; PaymentDetails a1 = null; ApplePaySession a2 = null; WalletClient a3 = null; PKPass a4 = null; Wallet a5 = null; Payment a6 = null; Card a7 = null; windows a8 = null; payments a9 = null; wallet a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PaymentRequest a0 = null; PaymentDetails a1 = null; ApplePaySession a2 = null; WalletClient a3 = null; PKPass a4 = null; Wallet a5 = null; Payment a6 = null; Card a7 = null; windows a8 = null; payments a9 = null; wallet a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-wallet", "lang", "</div", "<script", "</script"),
            keywords("<div data-wallet=\"app\" lang=\"en\"></div><script>const a = wallet;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-wallet=\"app\" lang=\"en\"></div><script>const a = wallet;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-wallet", "lang", "</div"),
            keywords("<div data-wallet=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-wallet=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = WalletClient\nb = PKPass\nc = PaymentRequest\nd = ApplePaySession\ne = wallet\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WalletClient\nb = PKPass\nc = PaymentRequest\nd = ApplePaySession\ne = wallet\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = WalletClient\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WalletClient\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: WalletClient = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: WalletClient = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 366\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 366\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 366\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 366\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = WalletClient\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WalletClient\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 366; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 366; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 366\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 366\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 366\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 366\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 366; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 366; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 366; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 366; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            listOf("inc", "eax", "ret"),
            keywords("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            strings("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            keywords("WalletClient true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("WalletClient true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("WalletClientManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("WalletClientManager true", SyntaxLanguage.PLAIN)
        )
    }
}
