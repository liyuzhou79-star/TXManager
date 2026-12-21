package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageHceTest: hce audit tests
 * in v0.1.408 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageHceTest {

    @Test
    fun hce408KotlinJavaScala() {
        // v0.1.408 hce audit: Kotlin HostApduService and FEATURE_NFC_HOST_CARD_EMULATION, Java processCommandApdu, Scala HostApduService, NfcAdapter dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "NfcAdapter", "val", "NfcManager", "val", "IsoDep", "val", "onDeactivated", "val", "getDescription", "val", "HostApduService", "val", "OffHostApduService", "val", "CardEmulation", "val", "NfcFCardEmulation", "val", "AidGroup", "val", "processCommandApdu", "val", "sendResponseApdu", "val", "notifyUnhandled", "val", "isDefaultServiceForCategory", "val", "isDefaultServiceForAid", "val", "setPreferredService", "val", "unsetPreferredService", "val", "getAidsForService", "val", "registerAidsForService", "val", "removeAidsForService", "val", "supportsAidPrefixRegistration", "val", "setOffHostForService", "val", "getOffHostForService", "val", "getSelectionModeForCategory", "val", "isCategorySupported", "val", "getAids", "val", "getCategory", "val", "setCategoryForNextTap", "val", "setNfcid2ForService", "val", "getNfcid2ForService", "val", "registerSystemCodeForService", "val", "unregisterSystemCodeForService", "val", "getSystemCodeForService", "val", "isDefaultServiceForSystemCode", "val", "FEATURE_NFC_HOST_CARD_EMULATION", "val", "FEATURE_NFC_OFF_HOST_CARD_EMULATION", "val", "FEATURE_NFC_HOST_CARD_EMULATION_NFCF", "val", "ACTION_CHANGE_DEFAULT", "val", "ACTION_CHANGE_OFFHOST_DEFAULT", "val", "CATEGORY_PAYMENT", "val", "CATEGORY_OTHER", "val", "EXTRA_CATEGORY", "val", "EXTRA_SERVICE_COMPONENT", "val", "SELECTION_MODE_PREFER_DEFAULT", "val", "SELECTION_MODE_ASK_IF_CONFLICT", "val", "SELECTION_MODE_ALWAYS_ASK", "val", "DEACTIVATION_LINK_LOSS", "val", "DEACTIVATION_DESELECTED", "val", "HostCardEmulation", "val", "HostCardEmulationService", "val", "ApduService", "val", "ApduCommand", "val", "ApduResponse", "val", "CommandApdu", "val", "ResponseApdu", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: NfcAdapter = x; val a1: NfcManager = x; val a2: IsoDep = x; val a3: onDeactivated = x; val a4: getDescription = x; val a5: HostApduService = x; val a6: OffHostApduService = x; val a7: CardEmulation = x; val a8: NfcFCardEmulation = x; val a9: AidGroup = x; val a10: processCommandApdu = x; val a11: sendResponseApdu = x; val a12: notifyUnhandled = x; val a13: isDefaultServiceForCategory = x; val a14: isDefaultServiceForAid = x; val a15: setPreferredService = x; val a16: unsetPreferredService = x; val a17: getAidsForService = x; val a18: registerAidsForService = x; val a19: removeAidsForService = x; val a20: supportsAidPrefixRegistration = x; val a21: setOffHostForService = x; val a22: getOffHostForService = x; val a23: getSelectionModeForCategory = x; val a24: isCategorySupported = x; val a25: getAids = x; val a26: getCategory = x; val a27: setCategoryForNextTap = x; val a28: setNfcid2ForService = x; val a29: getNfcid2ForService = x; val a30: registerSystemCodeForService = x; val a31: unregisterSystemCodeForService = x; val a32: getSystemCodeForService = x; val a33: isDefaultServiceForSystemCode = x; val a34: FEATURE_NFC_HOST_CARD_EMULATION = x; val a35: FEATURE_NFC_OFF_HOST_CARD_EMULATION = x; val a36: FEATURE_NFC_HOST_CARD_EMULATION_NFCF = x; val a37: ACTION_CHANGE_DEFAULT = x; val a38: ACTION_CHANGE_OFFHOST_DEFAULT = x; val a39: CATEGORY_PAYMENT = x; val a40: CATEGORY_OTHER = x; val a41: EXTRA_CATEGORY = x; val a42: EXTRA_SERVICE_COMPONENT = x; val a43: SELECTION_MODE_PREFER_DEFAULT = x; val a44: SELECTION_MODE_ASK_IF_CONFLICT = x; val a45: SELECTION_MODE_ALWAYS_ASK = x; val a46: DEACTIVATION_LINK_LOSS = x; val a47: DEACTIVATION_DESELECTED = x; val a48: HostCardEmulation = x; val a49: HostCardEmulationService = x; val a50: ApduService = x; val a51: ApduCommand = x; val a52: ApduResponse = x; val a53: CommandApdu = x; val a54: ResponseApdu = x; val a55: card = x; val a56: apdu = x; val a57: aid = x; val a58: hce = x; val a59: nfc = x; val a60: host = x; val a61: emulation = x; val a62: payment = x; val a63: category = x; val a64: android = x; val a65: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: NfcAdapter = x; val a1: NfcManager = x; val a2: IsoDep = x; val a3: onDeactivated = x; val a4: getDescription = x; val a5: HostApduService = x; val a6: OffHostApduService = x; val a7: CardEmulation = x; val a8: NfcFCardEmulation = x; val a9: AidGroup = x; val a10: processCommandApdu = x; val a11: sendResponseApdu = x; val a12: notifyUnhandled = x; val a13: isDefaultServiceForCategory = x; val a14: isDefaultServiceForAid = x; val a15: setPreferredService = x; val a16: unsetPreferredService = x; val a17: getAidsForService = x; val a18: registerAidsForService = x; val a19: removeAidsForService = x; val a20: supportsAidPrefixRegistration = x; val a21: setOffHostForService = x; val a22: getOffHostForService = x; val a23: getSelectionModeForCategory = x; val a24: isCategorySupported = x; val a25: getAids = x; val a26: getCategory = x; val a27: setCategoryForNextTap = x; val a28: setNfcid2ForService = x; val a29: getNfcid2ForService = x; val a30: registerSystemCodeForService = x; val a31: unregisterSystemCodeForService = x; val a32: getSystemCodeForService = x; val a33: isDefaultServiceForSystemCode = x; val a34: FEATURE_NFC_HOST_CARD_EMULATION = x; val a35: FEATURE_NFC_OFF_HOST_CARD_EMULATION = x; val a36: FEATURE_NFC_HOST_CARD_EMULATION_NFCF = x; val a37: ACTION_CHANGE_DEFAULT = x; val a38: ACTION_CHANGE_OFFHOST_DEFAULT = x; val a39: CATEGORY_PAYMENT = x; val a40: CATEGORY_OTHER = x; val a41: EXTRA_CATEGORY = x; val a42: EXTRA_SERVICE_COMPONENT = x; val a43: SELECTION_MODE_PREFER_DEFAULT = x; val a44: SELECTION_MODE_ASK_IF_CONFLICT = x; val a45: SELECTION_MODE_ALWAYS_ASK = x; val a46: DEACTIVATION_LINK_LOSS = x; val a47: DEACTIVATION_DESELECTED = x; val a48: HostCardEmulation = x; val a49: HostCardEmulationService = x; val a50: ApduService = x; val a51: ApduCommand = x; val a52: ApduResponse = x; val a53: CommandApdu = x; val a54: ResponseApdu = x; val a55: card = x; val a56: apdu = x; val a57: aid = x; val a58: hce = x; val a59: nfc = x; val a60: host = x; val a61: emulation = x; val a62: payment = x; val a63: category = x; val a64: android = x; val a65: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: CardEmulationManager = x; val a1: HceService = x; val a2: HostCardEmulationManager = x; val a3: PaymentService = x; val a4: PaymentHostApduService = x; val a5: AidPrefix = x; val a6: AidFilter = x; val a7: AidInfo = x; val a8: Apdu = x; val a9: SecureElement = x; val a10: getSecureElement = x; val a11: disableService = x; val a12: enableService = x; val a13: getAidGroups = x; val a14: registerAidGroup = x; val a15: card = x; val a16: apdu = x; val a17: aid = x; val a18: hce = x; val a19: nfc = x; val a20: host = x; val a21: emulation = x; val a22: payment = x; val a23: category = x; val a24: android = x; val a25: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: CardEmulationManager = x; val a1: HceService = x; val a2: HostCardEmulationManager = x; val a3: PaymentService = x; val a4: PaymentHostApduService = x; val a5: AidPrefix = x; val a6: AidFilter = x; val a7: AidInfo = x; val a8: Apdu = x; val a9: SecureElement = x; val a10: getSecureElement = x; val a11: disableService = x; val a12: enableService = x; val a13: getAidGroups = x; val a14: registerAidGroup = x; val a15: card = x; val a16: apdu = x; val a17: aid = x; val a18: hce = x; val a19: nfc = x; val a20: host = x; val a21: emulation = x; val a22: payment = x; val a23: category = x; val a24: android = x; val a25: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("NfcAdapter", "null", "NfcManager", "null", "IsoDep", "null", "onDeactivated", "null", "getDescription", "null", "HostApduService", "null", "OffHostApduService", "null", "CardEmulation", "null", "NfcFCardEmulation", "null", "AidGroup", "null", "processCommandApdu", "null", "sendResponseApdu", "null", "notifyUnhandled", "null", "isDefaultServiceForCategory", "null", "isDefaultServiceForAid", "null", "setPreferredService", "null", "unsetPreferredService", "null", "getAidsForService", "null", "registerAidsForService", "null", "removeAidsForService", "null", "supportsAidPrefixRegistration", "null", "setOffHostForService", "null", "getOffHostForService", "null", "getSelectionModeForCategory", "null", "isCategorySupported", "null", "getAids", "null", "getCategory", "null", "setCategoryForNextTap", "null", "setNfcid2ForService", "null", "getNfcid2ForService", "null", "registerSystemCodeForService", "null", "unregisterSystemCodeForService", "null", "getSystemCodeForService", "null", "isDefaultServiceForSystemCode", "null", "FEATURE_NFC_HOST_CARD_EMULATION", "null", "FEATURE_NFC_OFF_HOST_CARD_EMULATION", "null", "FEATURE_NFC_HOST_CARD_EMULATION_NFCF", "null", "ACTION_CHANGE_DEFAULT", "null", "ACTION_CHANGE_OFFHOST_DEFAULT", "null", "CATEGORY_PAYMENT", "null", "CATEGORY_OTHER", "null", "EXTRA_CATEGORY", "null", "EXTRA_SERVICE_COMPONENT", "null", "SELECTION_MODE_PREFER_DEFAULT", "null", "SELECTION_MODE_ASK_IF_CONFLICT", "null", "SELECTION_MODE_ALWAYS_ASK", "null", "DEACTIVATION_LINK_LOSS", "null", "DEACTIVATION_DESELECTED", "null", "HostCardEmulation", "null", "HostCardEmulationService", "null", "ApduService", "null", "ApduCommand", "null", "ApduResponse", "null", "CommandApdu", "null", "ResponseApdu", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("NfcAdapter a0 = null; NfcManager a1 = null; IsoDep a2 = null; onDeactivated a3 = null; getDescription a4 = null; HostApduService a5 = null; OffHostApduService a6 = null; CardEmulation a7 = null; NfcFCardEmulation a8 = null; AidGroup a9 = null; processCommandApdu a10 = null; sendResponseApdu a11 = null; notifyUnhandled a12 = null; isDefaultServiceForCategory a13 = null; isDefaultServiceForAid a14 = null; setPreferredService a15 = null; unsetPreferredService a16 = null; getAidsForService a17 = null; registerAidsForService a18 = null; removeAidsForService a19 = null; supportsAidPrefixRegistration a20 = null; setOffHostForService a21 = null; getOffHostForService a22 = null; getSelectionModeForCategory a23 = null; isCategorySupported a24 = null; getAids a25 = null; getCategory a26 = null; setCategoryForNextTap a27 = null; setNfcid2ForService a28 = null; getNfcid2ForService a29 = null; registerSystemCodeForService a30 = null; unregisterSystemCodeForService a31 = null; getSystemCodeForService a32 = null; isDefaultServiceForSystemCode a33 = null; FEATURE_NFC_HOST_CARD_EMULATION a34 = null; FEATURE_NFC_OFF_HOST_CARD_EMULATION a35 = null; FEATURE_NFC_HOST_CARD_EMULATION_NFCF a36 = null; ACTION_CHANGE_DEFAULT a37 = null; ACTION_CHANGE_OFFHOST_DEFAULT a38 = null; CATEGORY_PAYMENT a39 = null; CATEGORY_OTHER a40 = null; EXTRA_CATEGORY a41 = null; EXTRA_SERVICE_COMPONENT a42 = null; SELECTION_MODE_PREFER_DEFAULT a43 = null; SELECTION_MODE_ASK_IF_CONFLICT a44 = null; SELECTION_MODE_ALWAYS_ASK a45 = null; DEACTIVATION_LINK_LOSS a46 = null; DEACTIVATION_DESELECTED a47 = null; HostCardEmulation a48 = null; HostCardEmulationService a49 = null; ApduService a50 = null; ApduCommand a51 = null; ApduResponse a52 = null; CommandApdu a53 = null; ResponseApdu a54 = null; card a55 = null; apdu a56 = null; aid a57 = null; hce a58 = null; nfc a59 = null; host a60 = null; emulation a61 = null; payment a62 = null; category a63 = null; android a64 = null; androidx a65 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("NfcAdapter a0 = null; NfcManager a1 = null; IsoDep a2 = null; onDeactivated a3 = null; getDescription a4 = null; HostApduService a5 = null; OffHostApduService a6 = null; CardEmulation a7 = null; NfcFCardEmulation a8 = null; AidGroup a9 = null; processCommandApdu a10 = null; sendResponseApdu a11 = null; notifyUnhandled a12 = null; isDefaultServiceForCategory a13 = null; isDefaultServiceForAid a14 = null; setPreferredService a15 = null; unsetPreferredService a16 = null; getAidsForService a17 = null; registerAidsForService a18 = null; removeAidsForService a19 = null; supportsAidPrefixRegistration a20 = null; setOffHostForService a21 = null; getOffHostForService a22 = null; getSelectionModeForCategory a23 = null; isCategorySupported a24 = null; getAids a25 = null; getCategory a26 = null; setCategoryForNextTap a27 = null; setNfcid2ForService a28 = null; getNfcid2ForService a29 = null; registerSystemCodeForService a30 = null; unregisterSystemCodeForService a31 = null; getSystemCodeForService a32 = null; isDefaultServiceForSystemCode a33 = null; FEATURE_NFC_HOST_CARD_EMULATION a34 = null; FEATURE_NFC_OFF_HOST_CARD_EMULATION a35 = null; FEATURE_NFC_HOST_CARD_EMULATION_NFCF a36 = null; ACTION_CHANGE_DEFAULT a37 = null; ACTION_CHANGE_OFFHOST_DEFAULT a38 = null; CATEGORY_PAYMENT a39 = null; CATEGORY_OTHER a40 = null; EXTRA_CATEGORY a41 = null; EXTRA_SERVICE_COMPONENT a42 = null; SELECTION_MODE_PREFER_DEFAULT a43 = null; SELECTION_MODE_ASK_IF_CONFLICT a44 = null; SELECTION_MODE_ALWAYS_ASK a45 = null; DEACTIVATION_LINK_LOSS a46 = null; DEACTIVATION_DESELECTED a47 = null; HostCardEmulation a48 = null; HostCardEmulationService a49 = null; ApduService a50 = null; ApduCommand a51 = null; ApduResponse a52 = null; CommandApdu a53 = null; ResponseApdu a54 = null; card a55 = null; apdu a56 = null; aid a57 = null; hce a58 = null; nfc a59 = null; host a60 = null; emulation a61 = null; payment a62 = null; category a63 = null; android a64 = null; androidx a65 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("CardEmulationManager a0 = null; HceService a1 = null; HostCardEmulationManager a2 = null; PaymentService a3 = null; PaymentHostApduService a4 = null; AidPrefix a5 = null; AidFilter a6 = null; AidInfo a7 = null; Apdu a8 = null; SecureElement a9 = null; getSecureElement a10 = null; disableService a11 = null; enableService a12 = null; getAidGroups a13 = null; registerAidGroup a14 = null; card a15 = null; apdu a16 = null; aid a17 = null; hce a18 = null; nfc a19 = null; host a20 = null; emulation a21 = null; payment a22 = null; category a23 = null; android a24 = null; androidx a25 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("CardEmulationManager a0 = null; HceService a1 = null; HostCardEmulationManager a2 = null; PaymentService a3 = null; PaymentHostApduService a4 = null; AidPrefix a5 = null; AidFilter a6 = null; AidInfo a7 = null; Apdu a8 = null; SecureElement a9 = null; getSecureElement a10 = null; disableService a11 = null; enableService a12 = null; getAidGroups a13 = null; registerAidGroup a14 = null; card a15 = null; apdu a16 = null; aid a17 = null; hce a18 = null; nfc a19 = null; host a20 = null; emulation a21 = null; payment a22 = null; category a23 = null; android a24 = null; androidx a25 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "NfcAdapter", "null", "val", "NfcManager", "null", "val", "IsoDep", "null", "val", "onDeactivated", "null", "val", "getDescription", "null", "val", "HostApduService", "null", "val", "OffHostApduService", "null", "val", "CardEmulation", "null", "val", "NfcFCardEmulation", "null", "val", "AidGroup", "null", "val", "processCommandApdu", "null", "val", "sendResponseApdu", "null", "val", "notifyUnhandled", "null", "val", "isDefaultServiceForCategory", "null", "val", "isDefaultServiceForAid", "null", "val", "setPreferredService", "null", "val", "unsetPreferredService", "null", "val", "getAidsForService", "null", "val", "registerAidsForService", "null", "val", "removeAidsForService", "null", "val", "supportsAidPrefixRegistration", "null", "val", "setOffHostForService", "null", "val", "getOffHostForService", "null", "val", "getSelectionModeForCategory", "null", "val", "isCategorySupported", "null", "val", "getAids", "null", "val", "getCategory", "null", "val", "setCategoryForNextTap", "null", "val", "setNfcid2ForService", "null", "val", "getNfcid2ForService", "null", "val", "registerSystemCodeForService", "null", "val", "unregisterSystemCodeForService", "null", "val", "getSystemCodeForService", "null", "val", "isDefaultServiceForSystemCode", "null", "val", "FEATURE_NFC_HOST_CARD_EMULATION", "null", "val", "FEATURE_NFC_OFF_HOST_CARD_EMULATION", "null", "val", "FEATURE_NFC_HOST_CARD_EMULATION_NFCF", "null", "val", "ACTION_CHANGE_DEFAULT", "null", "val", "ACTION_CHANGE_OFFHOST_DEFAULT", "null", "val", "CATEGORY_PAYMENT", "null", "val", "CATEGORY_OTHER", "null", "val", "EXTRA_CATEGORY", "null", "val", "EXTRA_SERVICE_COMPONENT", "null", "val", "SELECTION_MODE_PREFER_DEFAULT", "null", "val", "SELECTION_MODE_ASK_IF_CONFLICT", "null", "val", "SELECTION_MODE_ALWAYS_ASK", "null", "val", "DEACTIVATION_LINK_LOSS", "null", "val", "DEACTIVATION_DESELECTED", "null", "val", "HostCardEmulation", "null", "val", "HostCardEmulationService", "null", "val", "ApduService", "null", "val", "ApduCommand", "null", "val", "ApduResponse", "null", "val", "CommandApdu", "null", "val", "ResponseApdu", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: NfcAdapter = null; val a1: NfcManager = null; val a2: IsoDep = null; val a3: onDeactivated = null; val a4: getDescription = null; val a5: HostApduService = null; val a6: OffHostApduService = null; val a7: CardEmulation = null; val a8: NfcFCardEmulation = null; val a9: AidGroup = null; val a10: processCommandApdu = null; val a11: sendResponseApdu = null; val a12: notifyUnhandled = null; val a13: isDefaultServiceForCategory = null; val a14: isDefaultServiceForAid = null; val a15: setPreferredService = null; val a16: unsetPreferredService = null; val a17: getAidsForService = null; val a18: registerAidsForService = null; val a19: removeAidsForService = null; val a20: supportsAidPrefixRegistration = null; val a21: setOffHostForService = null; val a22: getOffHostForService = null; val a23: getSelectionModeForCategory = null; val a24: isCategorySupported = null; val a25: getAids = null; val a26: getCategory = null; val a27: setCategoryForNextTap = null; val a28: setNfcid2ForService = null; val a29: getNfcid2ForService = null; val a30: registerSystemCodeForService = null; val a31: unregisterSystemCodeForService = null; val a32: getSystemCodeForService = null; val a33: isDefaultServiceForSystemCode = null; val a34: FEATURE_NFC_HOST_CARD_EMULATION = null; val a35: FEATURE_NFC_OFF_HOST_CARD_EMULATION = null; val a36: FEATURE_NFC_HOST_CARD_EMULATION_NFCF = null; val a37: ACTION_CHANGE_DEFAULT = null; val a38: ACTION_CHANGE_OFFHOST_DEFAULT = null; val a39: CATEGORY_PAYMENT = null; val a40: CATEGORY_OTHER = null; val a41: EXTRA_CATEGORY = null; val a42: EXTRA_SERVICE_COMPONENT = null; val a43: SELECTION_MODE_PREFER_DEFAULT = null; val a44: SELECTION_MODE_ASK_IF_CONFLICT = null; val a45: SELECTION_MODE_ALWAYS_ASK = null; val a46: DEACTIVATION_LINK_LOSS = null; val a47: DEACTIVATION_DESELECTED = null; val a48: HostCardEmulation = null; val a49: HostCardEmulationService = null; val a50: ApduService = null; val a51: ApduCommand = null; val a52: ApduResponse = null; val a53: CommandApdu = null; val a54: ResponseApdu = null; val a55: card = null; val a56: apdu = null; val a57: aid = null; val a58: hce = null; val a59: nfc = null; val a60: host = null; val a61: emulation = null; val a62: payment = null; val a63: category = null; val a64: android = null; val a65: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: NfcAdapter = null; val a1: NfcManager = null; val a2: IsoDep = null; val a3: onDeactivated = null; val a4: getDescription = null; val a5: HostApduService = null; val a6: OffHostApduService = null; val a7: CardEmulation = null; val a8: NfcFCardEmulation = null; val a9: AidGroup = null; val a10: processCommandApdu = null; val a11: sendResponseApdu = null; val a12: notifyUnhandled = null; val a13: isDefaultServiceForCategory = null; val a14: isDefaultServiceForAid = null; val a15: setPreferredService = null; val a16: unsetPreferredService = null; val a17: getAidsForService = null; val a18: registerAidsForService = null; val a19: removeAidsForService = null; val a20: supportsAidPrefixRegistration = null; val a21: setOffHostForService = null; val a22: getOffHostForService = null; val a23: getSelectionModeForCategory = null; val a24: isCategorySupported = null; val a25: getAids = null; val a26: getCategory = null; val a27: setCategoryForNextTap = null; val a28: setNfcid2ForService = null; val a29: getNfcid2ForService = null; val a30: registerSystemCodeForService = null; val a31: unregisterSystemCodeForService = null; val a32: getSystemCodeForService = null; val a33: isDefaultServiceForSystemCode = null; val a34: FEATURE_NFC_HOST_CARD_EMULATION = null; val a35: FEATURE_NFC_OFF_HOST_CARD_EMULATION = null; val a36: FEATURE_NFC_HOST_CARD_EMULATION_NFCF = null; val a37: ACTION_CHANGE_DEFAULT = null; val a38: ACTION_CHANGE_OFFHOST_DEFAULT = null; val a39: CATEGORY_PAYMENT = null; val a40: CATEGORY_OTHER = null; val a41: EXTRA_CATEGORY = null; val a42: EXTRA_SERVICE_COMPONENT = null; val a43: SELECTION_MODE_PREFER_DEFAULT = null; val a44: SELECTION_MODE_ASK_IF_CONFLICT = null; val a45: SELECTION_MODE_ALWAYS_ASK = null; val a46: DEACTIVATION_LINK_LOSS = null; val a47: DEACTIVATION_DESELECTED = null; val a48: HostCardEmulation = null; val a49: HostCardEmulationService = null; val a50: ApduService = null; val a51: ApduCommand = null; val a52: ApduResponse = null; val a53: CommandApdu = null; val a54: ResponseApdu = null; val a55: card = null; val a56: apdu = null; val a57: aid = null; val a58: hce = null; val a59: nfc = null; val a60: host = null; val a61: emulation = null; val a62: payment = null; val a63: category = null; val a64: android = null; val a65: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: CardEmulationManager = null; val a1: HceService = null; val a2: HostCardEmulationManager = null; val a3: PaymentService = null; val a4: PaymentHostApduService = null; val a5: AidPrefix = null; val a6: AidFilter = null; val a7: AidInfo = null; val a8: Apdu = null; val a9: SecureElement = null; val a10: getSecureElement = null; val a11: disableService = null; val a12: enableService = null; val a13: getAidGroups = null; val a14: registerAidGroup = null; val a15: card = null; val a16: apdu = null; val a17: aid = null; val a18: hce = null; val a19: nfc = null; val a20: host = null; val a21: emulation = null; val a22: payment = null; val a23: category = null; val a24: android = null; val a25: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: CardEmulationManager = null; val a1: HceService = null; val a2: HostCardEmulationManager = null; val a3: PaymentService = null; val a4: PaymentHostApduService = null; val a5: AidPrefix = null; val a6: AidFilter = null; val a7: AidInfo = null; val a8: Apdu = null; val a9: SecureElement = null; val a10: getSecureElement = null; val a11: disableService = null; val a12: enableService = null; val a13: getAidGroups = null; val a14: registerAidGroup = null; val a15: card = null; val a16: apdu = null; val a17: aid = null; val a18: hce = null; val a19: nfc = null; val a20: host = null; val a21: emulation = null; val a22: payment = null; val a23: category = null; val a24: android = null; val a25: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun hce408JsSwiftGroovyObjc() {
        // v0.1.408 hce audit: JS window dyes as before and HostApduService stays plain, Swift HostApduService stays plain, Groovy processCommandApdu dyes, ObjC HostApduService stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = HostApduService; const a1 = FEATURE_NFC_HOST_CARD_EMULATION; const a2 = card; const a3 = apdu; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = HostApduService; const a1 = FEATURE_NFC_HOST_CARD_EMULATION; const a2 = card; const a3 = apdu; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = HostApduService; const a1 = FEATURE_NFC_HOST_CARD_EMULATION; const a2 = card; const a3 = apdu; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = HostApduService; const a1 = FEATURE_NFC_HOST_CARD_EMULATION; const a2 = card; const a3 = apdu; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: HostApduService = x; let a1: FEATURE_NFC_HOST_CARD_EMULATION = x; let a2: card = x; let a3: apdu = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: HostApduService = x; let a1: FEATURE_NFC_HOST_CARD_EMULATION = x; let a2: card = x; let a3: apdu = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: HostApduService = x; let a1: FEATURE_NFC_HOST_CARD_EMULATION = x; let a2: card = x; let a3: apdu = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: HostApduService = x; let a1: FEATURE_NFC_HOST_CARD_EMULATION = x; let a2: card = x; let a3: apdu = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: HostApduService = x; var a1: FEATURE_NFC_HOST_CARD_EMULATION = x; var a2: PHPickerViewController = x; var a3: card = x; var a4: apdu = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: HostApduService = x; var a1: FEATURE_NFC_HOST_CARD_EMULATION = x; var a2: PHPickerViewController = x; var a3: card = x; var a4: apdu = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: HostApduService = x; var a1: FEATURE_NFC_HOST_CARD_EMULATION = x; var a2: PHPickerViewController = x; var a3: card = x; var a4: apdu = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: HostApduService = x; var a1: FEATURE_NFC_HOST_CARD_EMULATION = x; var a2: PHPickerViewController = x; var a3: card = x; var a4: apdu = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("NfcAdapter", "null", "NfcManager", "null", "IsoDep", "null", "onDeactivated", "null", "getDescription", "null", "HostApduService", "null", "OffHostApduService", "null", "CardEmulation", "null", "NfcFCardEmulation", "null", "AidGroup", "null", "processCommandApdu", "null", "sendResponseApdu", "null", "notifyUnhandled", "null", "isDefaultServiceForCategory", "null", "isDefaultServiceForAid", "null", "setPreferredService", "null", "unsetPreferredService", "null", "getAidsForService", "null", "registerAidsForService", "null", "removeAidsForService", "null", "supportsAidPrefixRegistration", "null", "setOffHostForService", "null", "getOffHostForService", "null", "getSelectionModeForCategory", "null", "isCategorySupported", "null", "getAids", "null", "getCategory", "null", "setCategoryForNextTap", "null", "setNfcid2ForService", "null", "getNfcid2ForService", "null", "registerSystemCodeForService", "null", "unregisterSystemCodeForService", "null", "getSystemCodeForService", "null", "isDefaultServiceForSystemCode", "null", "FEATURE_NFC_HOST_CARD_EMULATION", "null", "FEATURE_NFC_OFF_HOST_CARD_EMULATION", "null", "FEATURE_NFC_HOST_CARD_EMULATION_NFCF", "null", "ACTION_CHANGE_DEFAULT", "null", "ACTION_CHANGE_OFFHOST_DEFAULT", "null", "CATEGORY_PAYMENT", "null", "CATEGORY_OTHER", "null", "EXTRA_CATEGORY", "null", "EXTRA_SERVICE_COMPONENT", "null", "SELECTION_MODE_PREFER_DEFAULT", "null", "SELECTION_MODE_ASK_IF_CONFLICT", "null", "SELECTION_MODE_ALWAYS_ASK", "null", "DEACTIVATION_LINK_LOSS", "null", "DEACTIVATION_DESELECTED", "null", "HostCardEmulation", "null", "HostCardEmulationService", "null", "ApduService", "null", "ApduCommand", "null", "ApduResponse", "null", "CommandApdu", "null", "ResponseApdu", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("NfcAdapter a0 = null; NfcManager a1 = null; IsoDep a2 = null; onDeactivated a3 = null; getDescription a4 = null; HostApduService a5 = null; OffHostApduService a6 = null; CardEmulation a7 = null; NfcFCardEmulation a8 = null; AidGroup a9 = null; processCommandApdu a10 = null; sendResponseApdu a11 = null; notifyUnhandled a12 = null; isDefaultServiceForCategory a13 = null; isDefaultServiceForAid a14 = null; setPreferredService a15 = null; unsetPreferredService a16 = null; getAidsForService a17 = null; registerAidsForService a18 = null; removeAidsForService a19 = null; supportsAidPrefixRegistration a20 = null; setOffHostForService a21 = null; getOffHostForService a22 = null; getSelectionModeForCategory a23 = null; isCategorySupported a24 = null; getAids a25 = null; getCategory a26 = null; setCategoryForNextTap a27 = null; setNfcid2ForService a28 = null; getNfcid2ForService a29 = null; registerSystemCodeForService a30 = null; unregisterSystemCodeForService a31 = null; getSystemCodeForService a32 = null; isDefaultServiceForSystemCode a33 = null; FEATURE_NFC_HOST_CARD_EMULATION a34 = null; FEATURE_NFC_OFF_HOST_CARD_EMULATION a35 = null; FEATURE_NFC_HOST_CARD_EMULATION_NFCF a36 = null; ACTION_CHANGE_DEFAULT a37 = null; ACTION_CHANGE_OFFHOST_DEFAULT a38 = null; CATEGORY_PAYMENT a39 = null; CATEGORY_OTHER a40 = null; EXTRA_CATEGORY a41 = null; EXTRA_SERVICE_COMPONENT a42 = null; SELECTION_MODE_PREFER_DEFAULT a43 = null; SELECTION_MODE_ASK_IF_CONFLICT a44 = null; SELECTION_MODE_ALWAYS_ASK a45 = null; DEACTIVATION_LINK_LOSS a46 = null; DEACTIVATION_DESELECTED a47 = null; HostCardEmulation a48 = null; HostCardEmulationService a49 = null; ApduService a50 = null; ApduCommand a51 = null; ApduResponse a52 = null; CommandApdu a53 = null; ResponseApdu a54 = null; card a55 = null; apdu a56 = null; aid a57 = null; hce a58 = null; nfc a59 = null; host a60 = null; emulation a61 = null; payment a62 = null; category a63 = null; android a64 = null; androidx a65 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("NfcAdapter a0 = null; NfcManager a1 = null; IsoDep a2 = null; onDeactivated a3 = null; getDescription a4 = null; HostApduService a5 = null; OffHostApduService a6 = null; CardEmulation a7 = null; NfcFCardEmulation a8 = null; AidGroup a9 = null; processCommandApdu a10 = null; sendResponseApdu a11 = null; notifyUnhandled a12 = null; isDefaultServiceForCategory a13 = null; isDefaultServiceForAid a14 = null; setPreferredService a15 = null; unsetPreferredService a16 = null; getAidsForService a17 = null; registerAidsForService a18 = null; removeAidsForService a19 = null; supportsAidPrefixRegistration a20 = null; setOffHostForService a21 = null; getOffHostForService a22 = null; getSelectionModeForCategory a23 = null; isCategorySupported a24 = null; getAids a25 = null; getCategory a26 = null; setCategoryForNextTap a27 = null; setNfcid2ForService a28 = null; getNfcid2ForService a29 = null; registerSystemCodeForService a30 = null; unregisterSystemCodeForService a31 = null; getSystemCodeForService a32 = null; isDefaultServiceForSystemCode a33 = null; FEATURE_NFC_HOST_CARD_EMULATION a34 = null; FEATURE_NFC_OFF_HOST_CARD_EMULATION a35 = null; FEATURE_NFC_HOST_CARD_EMULATION_NFCF a36 = null; ACTION_CHANGE_DEFAULT a37 = null; ACTION_CHANGE_OFFHOST_DEFAULT a38 = null; CATEGORY_PAYMENT a39 = null; CATEGORY_OTHER a40 = null; EXTRA_CATEGORY a41 = null; EXTRA_SERVICE_COMPONENT a42 = null; SELECTION_MODE_PREFER_DEFAULT a43 = null; SELECTION_MODE_ASK_IF_CONFLICT a44 = null; SELECTION_MODE_ALWAYS_ASK a45 = null; DEACTIVATION_LINK_LOSS a46 = null; DEACTIVATION_DESELECTED a47 = null; HostCardEmulation a48 = null; HostCardEmulationService a49 = null; ApduService a50 = null; ApduCommand a51 = null; ApduResponse a52 = null; CommandApdu a53 = null; ResponseApdu a54 = null; card a55 = null; apdu a56 = null; aid a57 = null; hce a58 = null; nfc a59 = null; host a60 = null; emulation a61 = null; payment a62 = null; category a63 = null; android a64 = null; androidx a65 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("CardEmulationManager a0 = null; HceService a1 = null; HostCardEmulationManager a2 = null; PaymentService a3 = null; PaymentHostApduService a4 = null; AidPrefix a5 = null; AidFilter a6 = null; AidInfo a7 = null; Apdu a8 = null; SecureElement a9 = null; getSecureElement a10 = null; disableService a11 = null; enableService a12 = null; getAidGroups a13 = null; registerAidGroup a14 = null; card a15 = null; apdu a16 = null; aid a17 = null; hce a18 = null; nfc a19 = null; host a20 = null; emulation a21 = null; payment a22 = null; category a23 = null; android a24 = null; androidx a25 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("CardEmulationManager a0 = null; HceService a1 = null; HostCardEmulationManager a2 = null; PaymentService a3 = null; PaymentHostApduService a4 = null; AidPrefix a5 = null; AidFilter a6 = null; AidInfo a7 = null; Apdu a8 = null; SecureElement a9 = null; getSecureElement a10 = null; disableService a11 = null; enableService a12 = null; getAidGroups a13 = null; registerAidGroup a14 = null; card a15 = null; apdu a16 = null; aid a17 = null; hce a18 = null; nfc a19 = null; host a20 = null; emulation a21 = null; payment a22 = null; category a23 = null; android a24 = null; androidx a25 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("HostApduService *a0 = nil; FEATURE_NFC_HOST_CARD_EMULATION *a1 = nil; PHPickerViewController *a2 = nil; card *a3 = nil; apdu *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("HostApduService *a0 = nil; FEATURE_NFC_HOST_CARD_EMULATION *a1 = nil; PHPickerViewController *a2 = nil; card *a3 = nil; apdu *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("HostApduService *a0 = nil; FEATURE_NFC_HOST_CARD_EMULATION *a1 = nil; PHPickerViewController *a2 = nil; card *a3 = nil; apdu *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("HostApduService *a0 = nil; FEATURE_NFC_HOST_CARD_EMULATION *a1 = nil; PHPickerViewController *a2 = nil; card *a3 = nil; apdu *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun hce408DartCsHtmlPythonConfirm() {
        // v0.1.408 hce audit: Dart ImagePicker dyes as before and HostApduService stays plain, C# FileOpenPicker dyes as before; HTML data-hce and hce dye as before, Python HostApduService stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: HostApduService = x; var a1: FEATURE_NFC_HOST_CARD_EMULATION = x; var a2: processCommandApdu = x; var a3: ImagePicker = x; var a4: card = x; var a5: apdu = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: HostApduService = x; var a1: FEATURE_NFC_HOST_CARD_EMULATION = x; var a2: processCommandApdu = x; var a3: ImagePicker = x; var a4: card = x; var a5: apdu = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: HostApduService = x; var a1: FEATURE_NFC_HOST_CARD_EMULATION = x; var a2: processCommandApdu = x; var a3: ImagePicker = x; var a4: card = x; var a5: apdu = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: HostApduService = x; var a1: FEATURE_NFC_HOST_CARD_EMULATION = x; var a2: processCommandApdu = x; var a3: ImagePicker = x; var a4: card = x; var a5: apdu = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("HostApduService a0 = null; FEATURE_NFC_HOST_CARD_EMULATION a1 = null; CardEmulation a2 = null; FileOpenPicker a3 = null; card a4 = null; apdu a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("HostApduService a0 = null; FEATURE_NFC_HOST_CARD_EMULATION a1 = null; CardEmulation a2 = null; FileOpenPicker a3 = null; card a4 = null; apdu a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("HostApduService a0 = null; FEATURE_NFC_HOST_CARD_EMULATION a1 = null; CardEmulation a2 = null; FileOpenPicker a3 = null; card a4 = null; apdu a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("HostApduService a0 = null; FEATURE_NFC_HOST_CARD_EMULATION a1 = null; CardEmulation a2 = null; FileOpenPicker a3 = null; card a4 = null; apdu a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-hce", "hce", "</div", "<script", "</script"),
            keywords("<div data-hce=\"secret\" hce=\"x\"></div><script>const a = hce;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-hce=\"secret\" hce=\"x\"></div><script>const a = hce;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-hce", "hce", "</div", "<script", "</script"),
            keywords("<div data-hce=\"secret\" hce=\"x\"></div><script>const a = hce;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-hce=\"secret\" hce=\"x\"></div><script>const a = hce;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = HostApduService\nb = FEATURE_NFC_HOST_CARD_EMULATION\nc = card\nd = apdu\ne = processCommandApdu\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = HostApduService\nb = FEATURE_NFC_HOST_CARD_EMULATION\nc = card\nd = apdu\ne = processCommandApdu\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = HostApduService\nb = FEATURE_NFC_HOST_CARD_EMULATION\nc = card\nd = apdu\ne = processCommandApdu\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = HostApduService\nb = FEATURE_NFC_HOST_CARD_EMULATION\nc = card\nd = apdu\ne = processCommandApdu\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: HceScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: HceScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 408\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 408\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 408\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 408\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = HceScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = HceScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 408; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 408; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 408\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 408\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 408\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 408\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 408; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 408; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 408; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 408; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: HceScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: HceScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 408\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 408\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 408\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 408\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = HceScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = HceScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 408; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 408; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 408\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 408\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 408\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 408\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 408; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 408; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 408; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 408; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("HceScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("HceScreen true", SyntaxLanguage.PLAIN)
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
            keywords("HceScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("HceScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
