package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageVoicemailTest: voicemail audit tests
 * in v0.1.411 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageVoicemailTest {

    @Test
    fun voicemail411KotlinJavaScala() {
        // v0.1.411 voicemail audit: Kotlin VisualVoicemailTask and ACTION_NEW_VOICEMAIL, Java onCellServiceConnected, Scala VisualVoicemailTask, VisualVoicemailService dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "VisualVoicemailService", "val", "VisualVoicemailSms", "val", "VoicemailContract", "val", "TelephonyManager", "val", "SmsManager", "val", "CallScreeningService", "val", "TelecomManager", "val", "getVoiceMailNumber", "val", "getVoiceMailAlphaTag", "val", "getVoicemailNumber", "val", "isVoicemailNumber", "val", "VisualVoicemailTask", "val", "VisualVoicemailSmsFilterSettings", "val", "Voicemails", "val", "onCellServiceConnected", "val", "onSimRemoved", "val", "onSmsReceived", "val", "setVisualVoicemailSmsFilterSettings", "val", "getVisualVoicemailPackageName", "val", "sendVisualVoicemailSms", "val", "getVoicemailRingtoneUri", "val", "isVoicemailVibrationEnabled", "val", "setVoicemailRingtoneUri", "val", "setVoicemailVibrationEnabled", "val", "ACTION_NEW_VOICEMAIL", "val", "ACTION_FETCH_VOICEMAIL", "val", "ACTION_SYNC_VOICEMAIL", "val", "ACTION_CONFIGURE_VOICEMAIL", "val", "PARAM_KEY_SOURCE_PACKAGE", "val", "IS_OMTP_VOICEMAIL", "val", "PHONE_ACCOUNT_COMPONENT_NAME", "val", "PHONE_ACCOUNT_ID", "val", "CONFIGURATION_STATE", "val", "CONFIGURATION_STATE_OK", "val", "CONFIGURATION_STATE_NOT_CONFIGURED", "val", "CONFIGURATION_STATE_CAN_BE_CONFIGURED", "val", "CONFIGURATION_STATE_CONFIGURING", "val", "CONFIGURATION_STATE_FAILED", "val", "CONFIGURATION_STATE_DISABLED", "val", "DATA_CHANNEL_STATE", "val", "DATA_CHANNEL_STATE_OK", "val", "DATA_CHANNEL_STATE_NO_CONNECTION", "val", "DATA_CHANNEL_STATE_BAD_CONFIGURATION", "val", "DATA_CHANNEL_STATE_COMMUNICATION_ERROR", "val", "DATA_CHANNEL_STATE_NO_CONNECTION_CELLULAR_REQUIRED", "val", "DATA_CHANNEL_STATE_SERVER_CONNECTION_ERROR", "val", "DATA_CHANNEL_STATE_SERVER_ERROR", "val", "NOTIFICATION_CHANNEL_STATE", "val", "NOTIFICATION_CHANNEL_STATE_OK", "val", "NOTIFICATION_CHANNEL_STATE_NO_CONNECTION", "val", "NOTIFICATION_CHANNEL_STATE_MESSAGE_WAITING", "val", "QUOTA_OCCUPIED", "val", "QUOTA_TOTAL", "val", "QUOTA_UNAVAILABLE", "val", "VOICEMAIL_ACCESS_URI", "val", "BIND_VISUAL_VOICEMAIL_SERVICE", "val", "DESTINATION_PORT_ANY", "val", "DESTINATION_PORT_DATA_SMS", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: VisualVoicemailService = x; val a1: VisualVoicemailSms = x; val a2: VoicemailContract = x; val a3: TelephonyManager = x; val a4: SmsManager = x; val a5: CallScreeningService = x; val a6: TelecomManager = x; val a7: getVoiceMailNumber = x; val a8: getVoiceMailAlphaTag = x; val a9: getVoicemailNumber = x; val a10: isVoicemailNumber = x; val a11: VisualVoicemailTask = x; val a12: VisualVoicemailSmsFilterSettings = x; val a13: Voicemails = x; val a14: onCellServiceConnected = x; val a15: onSimRemoved = x; val a16: onSmsReceived = x; val a17: setVisualVoicemailSmsFilterSettings = x; val a18: getVisualVoicemailPackageName = x; val a19: sendVisualVoicemailSms = x; val a20: getVoicemailRingtoneUri = x; val a21: isVoicemailVibrationEnabled = x; val a22: setVoicemailRingtoneUri = x; val a23: setVoicemailVibrationEnabled = x; val a24: ACTION_NEW_VOICEMAIL = x; val a25: ACTION_FETCH_VOICEMAIL = x; val a26: ACTION_SYNC_VOICEMAIL = x; val a27: ACTION_CONFIGURE_VOICEMAIL = x; val a28: PARAM_KEY_SOURCE_PACKAGE = x; val a29: IS_OMTP_VOICEMAIL = x; val a30: PHONE_ACCOUNT_COMPONENT_NAME = x; val a31: PHONE_ACCOUNT_ID = x; val a32: CONFIGURATION_STATE = x; val a33: CONFIGURATION_STATE_OK = x; val a34: CONFIGURATION_STATE_NOT_CONFIGURED = x; val a35: CONFIGURATION_STATE_CAN_BE_CONFIGURED = x; val a36: CONFIGURATION_STATE_CONFIGURING = x; val a37: CONFIGURATION_STATE_FAILED = x; val a38: CONFIGURATION_STATE_DISABLED = x; val a39: DATA_CHANNEL_STATE = x; val a40: DATA_CHANNEL_STATE_OK = x; val a41: DATA_CHANNEL_STATE_NO_CONNECTION = x; val a42: DATA_CHANNEL_STATE_BAD_CONFIGURATION = x; val a43: DATA_CHANNEL_STATE_COMMUNICATION_ERROR = x; val a44: DATA_CHANNEL_STATE_NO_CONNECTION_CELLULAR_REQUIRED = x; val a45: DATA_CHANNEL_STATE_SERVER_CONNECTION_ERROR = x; val a46: DATA_CHANNEL_STATE_SERVER_ERROR = x; val a47: NOTIFICATION_CHANNEL_STATE = x; val a48: NOTIFICATION_CHANNEL_STATE_OK = x; val a49: NOTIFICATION_CHANNEL_STATE_NO_CONNECTION = x; val a50: NOTIFICATION_CHANNEL_STATE_MESSAGE_WAITING = x; val a51: QUOTA_OCCUPIED = x; val a52: QUOTA_TOTAL = x; val a53: QUOTA_UNAVAILABLE = x; val a54: VOICEMAIL_ACCESS_URI = x; val a55: BIND_VISUAL_VOICEMAIL_SERVICE = x; val a56: DESTINATION_PORT_ANY = x; val a57: DESTINATION_PORT_DATA_SMS = x; val a58: voicemail = x; val a59: mailbox = x; val a60: vvm = x; val a61: omtp = x; val a62: android = x; val a63: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: VisualVoicemailService = x; val a1: VisualVoicemailSms = x; val a2: VoicemailContract = x; val a3: TelephonyManager = x; val a4: SmsManager = x; val a5: CallScreeningService = x; val a6: TelecomManager = x; val a7: getVoiceMailNumber = x; val a8: getVoiceMailAlphaTag = x; val a9: getVoicemailNumber = x; val a10: isVoicemailNumber = x; val a11: VisualVoicemailTask = x; val a12: VisualVoicemailSmsFilterSettings = x; val a13: Voicemails = x; val a14: onCellServiceConnected = x; val a15: onSimRemoved = x; val a16: onSmsReceived = x; val a17: setVisualVoicemailSmsFilterSettings = x; val a18: getVisualVoicemailPackageName = x; val a19: sendVisualVoicemailSms = x; val a20: getVoicemailRingtoneUri = x; val a21: isVoicemailVibrationEnabled = x; val a22: setVoicemailRingtoneUri = x; val a23: setVoicemailVibrationEnabled = x; val a24: ACTION_NEW_VOICEMAIL = x; val a25: ACTION_FETCH_VOICEMAIL = x; val a26: ACTION_SYNC_VOICEMAIL = x; val a27: ACTION_CONFIGURE_VOICEMAIL = x; val a28: PARAM_KEY_SOURCE_PACKAGE = x; val a29: IS_OMTP_VOICEMAIL = x; val a30: PHONE_ACCOUNT_COMPONENT_NAME = x; val a31: PHONE_ACCOUNT_ID = x; val a32: CONFIGURATION_STATE = x; val a33: CONFIGURATION_STATE_OK = x; val a34: CONFIGURATION_STATE_NOT_CONFIGURED = x; val a35: CONFIGURATION_STATE_CAN_BE_CONFIGURED = x; val a36: CONFIGURATION_STATE_CONFIGURING = x; val a37: CONFIGURATION_STATE_FAILED = x; val a38: CONFIGURATION_STATE_DISABLED = x; val a39: DATA_CHANNEL_STATE = x; val a40: DATA_CHANNEL_STATE_OK = x; val a41: DATA_CHANNEL_STATE_NO_CONNECTION = x; val a42: DATA_CHANNEL_STATE_BAD_CONFIGURATION = x; val a43: DATA_CHANNEL_STATE_COMMUNICATION_ERROR = x; val a44: DATA_CHANNEL_STATE_NO_CONNECTION_CELLULAR_REQUIRED = x; val a45: DATA_CHANNEL_STATE_SERVER_CONNECTION_ERROR = x; val a46: DATA_CHANNEL_STATE_SERVER_ERROR = x; val a47: NOTIFICATION_CHANNEL_STATE = x; val a48: NOTIFICATION_CHANNEL_STATE_OK = x; val a49: NOTIFICATION_CHANNEL_STATE_NO_CONNECTION = x; val a50: NOTIFICATION_CHANNEL_STATE_MESSAGE_WAITING = x; val a51: QUOTA_OCCUPIED = x; val a52: QUOTA_TOTAL = x; val a53: QUOTA_UNAVAILABLE = x; val a54: VOICEMAIL_ACCESS_URI = x; val a55: BIND_VISUAL_VOICEMAIL_SERVICE = x; val a56: DESTINATION_PORT_ANY = x; val a57: DESTINATION_PORT_DATA_SMS = x; val a58: voicemail = x; val a59: mailbox = x; val a60: vvm = x; val a61: omtp = x; val a62: android = x; val a63: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: VoicemailSms = x; val a1: VoicemailManager = x; val a2: VisualVoicemailManager = x; val a3: getVoicemailManager = x; val a4: setVoicemailSetting = x; val a5: ACTION_VOICEMAIL_SMS_RECEIVED = x; val a6: PARAM_KEY_NOTIFICATION_ID = x; val a7: EXTRA_NOTIFICATION_ID = x; val a8: TRANSCRIPTION_STATE = x; val a9: onCellServiceDisconnected = x; val a10: onVoicemailSmsReceived = x; val a11: TRANSCRIPTION = x; val a12: ARCHIVED = x; val a13: BACKED_UP = x; val a14: HAS_CONTENT = x; val a15: SOURCE_PACKAGE = x; val a16: SOURCE_DATA = x; val a17: SOURCE_TYPE = x; val a18: SETTINGS_URI = x; val a19: ADD_VOICEMAIL = x; val a20: EXTRA_SELF_CHANGE = x; val a21: clientPrefix = x; val a22: destinationPort = x; val a23: originatingNumbers = x; val a24: setClientPrefix = x; val a25: setDestinationPort = x; val a26: setOriginatingNumbers = x; val a27: buildSourceUri = x; val a28: getFields = x; val a29: getPrefix = x; val a30: voicemail = x; val a31: mailbox = x; val a32: vvm = x; val a33: omtp = x; val a34: android = x; val a35: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: VoicemailSms = x; val a1: VoicemailManager = x; val a2: VisualVoicemailManager = x; val a3: getVoicemailManager = x; val a4: setVoicemailSetting = x; val a5: ACTION_VOICEMAIL_SMS_RECEIVED = x; val a6: PARAM_KEY_NOTIFICATION_ID = x; val a7: EXTRA_NOTIFICATION_ID = x; val a8: TRANSCRIPTION_STATE = x; val a9: onCellServiceDisconnected = x; val a10: onVoicemailSmsReceived = x; val a11: TRANSCRIPTION = x; val a12: ARCHIVED = x; val a13: BACKED_UP = x; val a14: HAS_CONTENT = x; val a15: SOURCE_PACKAGE = x; val a16: SOURCE_DATA = x; val a17: SOURCE_TYPE = x; val a18: SETTINGS_URI = x; val a19: ADD_VOICEMAIL = x; val a20: EXTRA_SELF_CHANGE = x; val a21: clientPrefix = x; val a22: destinationPort = x; val a23: originatingNumbers = x; val a24: setClientPrefix = x; val a25: setDestinationPort = x; val a26: setOriginatingNumbers = x; val a27: buildSourceUri = x; val a28: getFields = x; val a29: getPrefix = x; val a30: voicemail = x; val a31: mailbox = x; val a32: vvm = x; val a33: omtp = x; val a34: android = x; val a35: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("VisualVoicemailService", "null", "VisualVoicemailSms", "null", "VoicemailContract", "null", "TelephonyManager", "null", "SmsManager", "null", "CallScreeningService", "null", "TelecomManager", "null", "getVoiceMailNumber", "null", "getVoiceMailAlphaTag", "null", "getVoicemailNumber", "null", "isVoicemailNumber", "null", "VisualVoicemailTask", "null", "VisualVoicemailSmsFilterSettings", "null", "Voicemails", "null", "onCellServiceConnected", "null", "onSimRemoved", "null", "onSmsReceived", "null", "setVisualVoicemailSmsFilterSettings", "null", "getVisualVoicemailPackageName", "null", "sendVisualVoicemailSms", "null", "getVoicemailRingtoneUri", "null", "isVoicemailVibrationEnabled", "null", "setVoicemailRingtoneUri", "null", "setVoicemailVibrationEnabled", "null", "ACTION_NEW_VOICEMAIL", "null", "ACTION_FETCH_VOICEMAIL", "null", "ACTION_SYNC_VOICEMAIL", "null", "ACTION_CONFIGURE_VOICEMAIL", "null", "PARAM_KEY_SOURCE_PACKAGE", "null", "IS_OMTP_VOICEMAIL", "null", "PHONE_ACCOUNT_COMPONENT_NAME", "null", "PHONE_ACCOUNT_ID", "null", "CONFIGURATION_STATE", "null", "CONFIGURATION_STATE_OK", "null", "CONFIGURATION_STATE_NOT_CONFIGURED", "null", "CONFIGURATION_STATE_CAN_BE_CONFIGURED", "null", "CONFIGURATION_STATE_CONFIGURING", "null", "CONFIGURATION_STATE_FAILED", "null", "CONFIGURATION_STATE_DISABLED", "null", "DATA_CHANNEL_STATE", "null", "DATA_CHANNEL_STATE_OK", "null", "DATA_CHANNEL_STATE_NO_CONNECTION", "null", "DATA_CHANNEL_STATE_BAD_CONFIGURATION", "null", "DATA_CHANNEL_STATE_COMMUNICATION_ERROR", "null", "DATA_CHANNEL_STATE_NO_CONNECTION_CELLULAR_REQUIRED", "null", "DATA_CHANNEL_STATE_SERVER_CONNECTION_ERROR", "null", "DATA_CHANNEL_STATE_SERVER_ERROR", "null", "NOTIFICATION_CHANNEL_STATE", "null", "NOTIFICATION_CHANNEL_STATE_OK", "null", "NOTIFICATION_CHANNEL_STATE_NO_CONNECTION", "null", "NOTIFICATION_CHANNEL_STATE_MESSAGE_WAITING", "null", "QUOTA_OCCUPIED", "null", "QUOTA_TOTAL", "null", "QUOTA_UNAVAILABLE", "null", "VOICEMAIL_ACCESS_URI", "null", "BIND_VISUAL_VOICEMAIL_SERVICE", "null", "DESTINATION_PORT_ANY", "null", "DESTINATION_PORT_DATA_SMS", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("VisualVoicemailService a0 = null; VisualVoicemailSms a1 = null; VoicemailContract a2 = null; TelephonyManager a3 = null; SmsManager a4 = null; CallScreeningService a5 = null; TelecomManager a6 = null; getVoiceMailNumber a7 = null; getVoiceMailAlphaTag a8 = null; getVoicemailNumber a9 = null; isVoicemailNumber a10 = null; VisualVoicemailTask a11 = null; VisualVoicemailSmsFilterSettings a12 = null; Voicemails a13 = null; onCellServiceConnected a14 = null; onSimRemoved a15 = null; onSmsReceived a16 = null; setVisualVoicemailSmsFilterSettings a17 = null; getVisualVoicemailPackageName a18 = null; sendVisualVoicemailSms a19 = null; getVoicemailRingtoneUri a20 = null; isVoicemailVibrationEnabled a21 = null; setVoicemailRingtoneUri a22 = null; setVoicemailVibrationEnabled a23 = null; ACTION_NEW_VOICEMAIL a24 = null; ACTION_FETCH_VOICEMAIL a25 = null; ACTION_SYNC_VOICEMAIL a26 = null; ACTION_CONFIGURE_VOICEMAIL a27 = null; PARAM_KEY_SOURCE_PACKAGE a28 = null; IS_OMTP_VOICEMAIL a29 = null; PHONE_ACCOUNT_COMPONENT_NAME a30 = null; PHONE_ACCOUNT_ID a31 = null; CONFIGURATION_STATE a32 = null; CONFIGURATION_STATE_OK a33 = null; CONFIGURATION_STATE_NOT_CONFIGURED a34 = null; CONFIGURATION_STATE_CAN_BE_CONFIGURED a35 = null; CONFIGURATION_STATE_CONFIGURING a36 = null; CONFIGURATION_STATE_FAILED a37 = null; CONFIGURATION_STATE_DISABLED a38 = null; DATA_CHANNEL_STATE a39 = null; DATA_CHANNEL_STATE_OK a40 = null; DATA_CHANNEL_STATE_NO_CONNECTION a41 = null; DATA_CHANNEL_STATE_BAD_CONFIGURATION a42 = null; DATA_CHANNEL_STATE_COMMUNICATION_ERROR a43 = null; DATA_CHANNEL_STATE_NO_CONNECTION_CELLULAR_REQUIRED a44 = null; DATA_CHANNEL_STATE_SERVER_CONNECTION_ERROR a45 = null; DATA_CHANNEL_STATE_SERVER_ERROR a46 = null; NOTIFICATION_CHANNEL_STATE a47 = null; NOTIFICATION_CHANNEL_STATE_OK a48 = null; NOTIFICATION_CHANNEL_STATE_NO_CONNECTION a49 = null; NOTIFICATION_CHANNEL_STATE_MESSAGE_WAITING a50 = null; QUOTA_OCCUPIED a51 = null; QUOTA_TOTAL a52 = null; QUOTA_UNAVAILABLE a53 = null; VOICEMAIL_ACCESS_URI a54 = null; BIND_VISUAL_VOICEMAIL_SERVICE a55 = null; DESTINATION_PORT_ANY a56 = null; DESTINATION_PORT_DATA_SMS a57 = null; voicemail a58 = null; mailbox a59 = null; vvm a60 = null; omtp a61 = null; android a62 = null; androidx a63 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("VisualVoicemailService a0 = null; VisualVoicemailSms a1 = null; VoicemailContract a2 = null; TelephonyManager a3 = null; SmsManager a4 = null; CallScreeningService a5 = null; TelecomManager a6 = null; getVoiceMailNumber a7 = null; getVoiceMailAlphaTag a8 = null; getVoicemailNumber a9 = null; isVoicemailNumber a10 = null; VisualVoicemailTask a11 = null; VisualVoicemailSmsFilterSettings a12 = null; Voicemails a13 = null; onCellServiceConnected a14 = null; onSimRemoved a15 = null; onSmsReceived a16 = null; setVisualVoicemailSmsFilterSettings a17 = null; getVisualVoicemailPackageName a18 = null; sendVisualVoicemailSms a19 = null; getVoicemailRingtoneUri a20 = null; isVoicemailVibrationEnabled a21 = null; setVoicemailRingtoneUri a22 = null; setVoicemailVibrationEnabled a23 = null; ACTION_NEW_VOICEMAIL a24 = null; ACTION_FETCH_VOICEMAIL a25 = null; ACTION_SYNC_VOICEMAIL a26 = null; ACTION_CONFIGURE_VOICEMAIL a27 = null; PARAM_KEY_SOURCE_PACKAGE a28 = null; IS_OMTP_VOICEMAIL a29 = null; PHONE_ACCOUNT_COMPONENT_NAME a30 = null; PHONE_ACCOUNT_ID a31 = null; CONFIGURATION_STATE a32 = null; CONFIGURATION_STATE_OK a33 = null; CONFIGURATION_STATE_NOT_CONFIGURED a34 = null; CONFIGURATION_STATE_CAN_BE_CONFIGURED a35 = null; CONFIGURATION_STATE_CONFIGURING a36 = null; CONFIGURATION_STATE_FAILED a37 = null; CONFIGURATION_STATE_DISABLED a38 = null; DATA_CHANNEL_STATE a39 = null; DATA_CHANNEL_STATE_OK a40 = null; DATA_CHANNEL_STATE_NO_CONNECTION a41 = null; DATA_CHANNEL_STATE_BAD_CONFIGURATION a42 = null; DATA_CHANNEL_STATE_COMMUNICATION_ERROR a43 = null; DATA_CHANNEL_STATE_NO_CONNECTION_CELLULAR_REQUIRED a44 = null; DATA_CHANNEL_STATE_SERVER_CONNECTION_ERROR a45 = null; DATA_CHANNEL_STATE_SERVER_ERROR a46 = null; NOTIFICATION_CHANNEL_STATE a47 = null; NOTIFICATION_CHANNEL_STATE_OK a48 = null; NOTIFICATION_CHANNEL_STATE_NO_CONNECTION a49 = null; NOTIFICATION_CHANNEL_STATE_MESSAGE_WAITING a50 = null; QUOTA_OCCUPIED a51 = null; QUOTA_TOTAL a52 = null; QUOTA_UNAVAILABLE a53 = null; VOICEMAIL_ACCESS_URI a54 = null; BIND_VISUAL_VOICEMAIL_SERVICE a55 = null; DESTINATION_PORT_ANY a56 = null; DESTINATION_PORT_DATA_SMS a57 = null; voicemail a58 = null; mailbox a59 = null; vvm a60 = null; omtp a61 = null; android a62 = null; androidx a63 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("VoicemailSms a0 = null; VoicemailManager a1 = null; VisualVoicemailManager a2 = null; getVoicemailManager a3 = null; setVoicemailSetting a4 = null; ACTION_VOICEMAIL_SMS_RECEIVED a5 = null; PARAM_KEY_NOTIFICATION_ID a6 = null; EXTRA_NOTIFICATION_ID a7 = null; TRANSCRIPTION_STATE a8 = null; onCellServiceDisconnected a9 = null; onVoicemailSmsReceived a10 = null; TRANSCRIPTION a11 = null; ARCHIVED a12 = null; BACKED_UP a13 = null; HAS_CONTENT a14 = null; SOURCE_PACKAGE a15 = null; SOURCE_DATA a16 = null; SOURCE_TYPE a17 = null; SETTINGS_URI a18 = null; ADD_VOICEMAIL a19 = null; EXTRA_SELF_CHANGE a20 = null; clientPrefix a21 = null; destinationPort a22 = null; originatingNumbers a23 = null; setClientPrefix a24 = null; setDestinationPort a25 = null; setOriginatingNumbers a26 = null; buildSourceUri a27 = null; getFields a28 = null; getPrefix a29 = null; voicemail a30 = null; mailbox a31 = null; vvm a32 = null; omtp a33 = null; android a34 = null; androidx a35 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("VoicemailSms a0 = null; VoicemailManager a1 = null; VisualVoicemailManager a2 = null; getVoicemailManager a3 = null; setVoicemailSetting a4 = null; ACTION_VOICEMAIL_SMS_RECEIVED a5 = null; PARAM_KEY_NOTIFICATION_ID a6 = null; EXTRA_NOTIFICATION_ID a7 = null; TRANSCRIPTION_STATE a8 = null; onCellServiceDisconnected a9 = null; onVoicemailSmsReceived a10 = null; TRANSCRIPTION a11 = null; ARCHIVED a12 = null; BACKED_UP a13 = null; HAS_CONTENT a14 = null; SOURCE_PACKAGE a15 = null; SOURCE_DATA a16 = null; SOURCE_TYPE a17 = null; SETTINGS_URI a18 = null; ADD_VOICEMAIL a19 = null; EXTRA_SELF_CHANGE a20 = null; clientPrefix a21 = null; destinationPort a22 = null; originatingNumbers a23 = null; setClientPrefix a24 = null; setDestinationPort a25 = null; setOriginatingNumbers a26 = null; buildSourceUri a27 = null; getFields a28 = null; getPrefix a29 = null; voicemail a30 = null; mailbox a31 = null; vvm a32 = null; omtp a33 = null; android a34 = null; androidx a35 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "VisualVoicemailService", "null", "val", "VisualVoicemailSms", "null", "val", "VoicemailContract", "null", "val", "TelephonyManager", "null", "val", "SmsManager", "null", "val", "CallScreeningService", "null", "val", "TelecomManager", "null", "val", "getVoiceMailNumber", "null", "val", "getVoiceMailAlphaTag", "null", "val", "getVoicemailNumber", "null", "val", "isVoicemailNumber", "null", "val", "VisualVoicemailTask", "null", "val", "VisualVoicemailSmsFilterSettings", "null", "val", "Voicemails", "null", "val", "onCellServiceConnected", "null", "val", "onSimRemoved", "null", "val", "onSmsReceived", "null", "val", "setVisualVoicemailSmsFilterSettings", "null", "val", "getVisualVoicemailPackageName", "null", "val", "sendVisualVoicemailSms", "null", "val", "getVoicemailRingtoneUri", "null", "val", "isVoicemailVibrationEnabled", "null", "val", "setVoicemailRingtoneUri", "null", "val", "setVoicemailVibrationEnabled", "null", "val", "ACTION_NEW_VOICEMAIL", "null", "val", "ACTION_FETCH_VOICEMAIL", "null", "val", "ACTION_SYNC_VOICEMAIL", "null", "val", "ACTION_CONFIGURE_VOICEMAIL", "null", "val", "PARAM_KEY_SOURCE_PACKAGE", "null", "val", "IS_OMTP_VOICEMAIL", "null", "val", "PHONE_ACCOUNT_COMPONENT_NAME", "null", "val", "PHONE_ACCOUNT_ID", "null", "val", "CONFIGURATION_STATE", "null", "val", "CONFIGURATION_STATE_OK", "null", "val", "CONFIGURATION_STATE_NOT_CONFIGURED", "null", "val", "CONFIGURATION_STATE_CAN_BE_CONFIGURED", "null", "val", "CONFIGURATION_STATE_CONFIGURING", "null", "val", "CONFIGURATION_STATE_FAILED", "null", "val", "CONFIGURATION_STATE_DISABLED", "null", "val", "DATA_CHANNEL_STATE", "null", "val", "DATA_CHANNEL_STATE_OK", "null", "val", "DATA_CHANNEL_STATE_NO_CONNECTION", "null", "val", "DATA_CHANNEL_STATE_BAD_CONFIGURATION", "null", "val", "DATA_CHANNEL_STATE_COMMUNICATION_ERROR", "null", "val", "DATA_CHANNEL_STATE_NO_CONNECTION_CELLULAR_REQUIRED", "null", "val", "DATA_CHANNEL_STATE_SERVER_CONNECTION_ERROR", "null", "val", "DATA_CHANNEL_STATE_SERVER_ERROR", "null", "val", "NOTIFICATION_CHANNEL_STATE", "null", "val", "NOTIFICATION_CHANNEL_STATE_OK", "null", "val", "NOTIFICATION_CHANNEL_STATE_NO_CONNECTION", "null", "val", "NOTIFICATION_CHANNEL_STATE_MESSAGE_WAITING", "null", "val", "QUOTA_OCCUPIED", "null", "val", "QUOTA_TOTAL", "null", "val", "QUOTA_UNAVAILABLE", "null", "val", "VOICEMAIL_ACCESS_URI", "null", "val", "BIND_VISUAL_VOICEMAIL_SERVICE", "null", "val", "DESTINATION_PORT_ANY", "null", "val", "DESTINATION_PORT_DATA_SMS", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: VisualVoicemailService = null; val a1: VisualVoicemailSms = null; val a2: VoicemailContract = null; val a3: TelephonyManager = null; val a4: SmsManager = null; val a5: CallScreeningService = null; val a6: TelecomManager = null; val a7: getVoiceMailNumber = null; val a8: getVoiceMailAlphaTag = null; val a9: getVoicemailNumber = null; val a10: isVoicemailNumber = null; val a11: VisualVoicemailTask = null; val a12: VisualVoicemailSmsFilterSettings = null; val a13: Voicemails = null; val a14: onCellServiceConnected = null; val a15: onSimRemoved = null; val a16: onSmsReceived = null; val a17: setVisualVoicemailSmsFilterSettings = null; val a18: getVisualVoicemailPackageName = null; val a19: sendVisualVoicemailSms = null; val a20: getVoicemailRingtoneUri = null; val a21: isVoicemailVibrationEnabled = null; val a22: setVoicemailRingtoneUri = null; val a23: setVoicemailVibrationEnabled = null; val a24: ACTION_NEW_VOICEMAIL = null; val a25: ACTION_FETCH_VOICEMAIL = null; val a26: ACTION_SYNC_VOICEMAIL = null; val a27: ACTION_CONFIGURE_VOICEMAIL = null; val a28: PARAM_KEY_SOURCE_PACKAGE = null; val a29: IS_OMTP_VOICEMAIL = null; val a30: PHONE_ACCOUNT_COMPONENT_NAME = null; val a31: PHONE_ACCOUNT_ID = null; val a32: CONFIGURATION_STATE = null; val a33: CONFIGURATION_STATE_OK = null; val a34: CONFIGURATION_STATE_NOT_CONFIGURED = null; val a35: CONFIGURATION_STATE_CAN_BE_CONFIGURED = null; val a36: CONFIGURATION_STATE_CONFIGURING = null; val a37: CONFIGURATION_STATE_FAILED = null; val a38: CONFIGURATION_STATE_DISABLED = null; val a39: DATA_CHANNEL_STATE = null; val a40: DATA_CHANNEL_STATE_OK = null; val a41: DATA_CHANNEL_STATE_NO_CONNECTION = null; val a42: DATA_CHANNEL_STATE_BAD_CONFIGURATION = null; val a43: DATA_CHANNEL_STATE_COMMUNICATION_ERROR = null; val a44: DATA_CHANNEL_STATE_NO_CONNECTION_CELLULAR_REQUIRED = null; val a45: DATA_CHANNEL_STATE_SERVER_CONNECTION_ERROR = null; val a46: DATA_CHANNEL_STATE_SERVER_ERROR = null; val a47: NOTIFICATION_CHANNEL_STATE = null; val a48: NOTIFICATION_CHANNEL_STATE_OK = null; val a49: NOTIFICATION_CHANNEL_STATE_NO_CONNECTION = null; val a50: NOTIFICATION_CHANNEL_STATE_MESSAGE_WAITING = null; val a51: QUOTA_OCCUPIED = null; val a52: QUOTA_TOTAL = null; val a53: QUOTA_UNAVAILABLE = null; val a54: VOICEMAIL_ACCESS_URI = null; val a55: BIND_VISUAL_VOICEMAIL_SERVICE = null; val a56: DESTINATION_PORT_ANY = null; val a57: DESTINATION_PORT_DATA_SMS = null; val a58: voicemail = null; val a59: mailbox = null; val a60: vvm = null; val a61: omtp = null; val a62: android = null; val a63: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: VisualVoicemailService = null; val a1: VisualVoicemailSms = null; val a2: VoicemailContract = null; val a3: TelephonyManager = null; val a4: SmsManager = null; val a5: CallScreeningService = null; val a6: TelecomManager = null; val a7: getVoiceMailNumber = null; val a8: getVoiceMailAlphaTag = null; val a9: getVoicemailNumber = null; val a10: isVoicemailNumber = null; val a11: VisualVoicemailTask = null; val a12: VisualVoicemailSmsFilterSettings = null; val a13: Voicemails = null; val a14: onCellServiceConnected = null; val a15: onSimRemoved = null; val a16: onSmsReceived = null; val a17: setVisualVoicemailSmsFilterSettings = null; val a18: getVisualVoicemailPackageName = null; val a19: sendVisualVoicemailSms = null; val a20: getVoicemailRingtoneUri = null; val a21: isVoicemailVibrationEnabled = null; val a22: setVoicemailRingtoneUri = null; val a23: setVoicemailVibrationEnabled = null; val a24: ACTION_NEW_VOICEMAIL = null; val a25: ACTION_FETCH_VOICEMAIL = null; val a26: ACTION_SYNC_VOICEMAIL = null; val a27: ACTION_CONFIGURE_VOICEMAIL = null; val a28: PARAM_KEY_SOURCE_PACKAGE = null; val a29: IS_OMTP_VOICEMAIL = null; val a30: PHONE_ACCOUNT_COMPONENT_NAME = null; val a31: PHONE_ACCOUNT_ID = null; val a32: CONFIGURATION_STATE = null; val a33: CONFIGURATION_STATE_OK = null; val a34: CONFIGURATION_STATE_NOT_CONFIGURED = null; val a35: CONFIGURATION_STATE_CAN_BE_CONFIGURED = null; val a36: CONFIGURATION_STATE_CONFIGURING = null; val a37: CONFIGURATION_STATE_FAILED = null; val a38: CONFIGURATION_STATE_DISABLED = null; val a39: DATA_CHANNEL_STATE = null; val a40: DATA_CHANNEL_STATE_OK = null; val a41: DATA_CHANNEL_STATE_NO_CONNECTION = null; val a42: DATA_CHANNEL_STATE_BAD_CONFIGURATION = null; val a43: DATA_CHANNEL_STATE_COMMUNICATION_ERROR = null; val a44: DATA_CHANNEL_STATE_NO_CONNECTION_CELLULAR_REQUIRED = null; val a45: DATA_CHANNEL_STATE_SERVER_CONNECTION_ERROR = null; val a46: DATA_CHANNEL_STATE_SERVER_ERROR = null; val a47: NOTIFICATION_CHANNEL_STATE = null; val a48: NOTIFICATION_CHANNEL_STATE_OK = null; val a49: NOTIFICATION_CHANNEL_STATE_NO_CONNECTION = null; val a50: NOTIFICATION_CHANNEL_STATE_MESSAGE_WAITING = null; val a51: QUOTA_OCCUPIED = null; val a52: QUOTA_TOTAL = null; val a53: QUOTA_UNAVAILABLE = null; val a54: VOICEMAIL_ACCESS_URI = null; val a55: BIND_VISUAL_VOICEMAIL_SERVICE = null; val a56: DESTINATION_PORT_ANY = null; val a57: DESTINATION_PORT_DATA_SMS = null; val a58: voicemail = null; val a59: mailbox = null; val a60: vvm = null; val a61: omtp = null; val a62: android = null; val a63: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: VoicemailSms = null; val a1: VoicemailManager = null; val a2: VisualVoicemailManager = null; val a3: getVoicemailManager = null; val a4: setVoicemailSetting = null; val a5: ACTION_VOICEMAIL_SMS_RECEIVED = null; val a6: PARAM_KEY_NOTIFICATION_ID = null; val a7: EXTRA_NOTIFICATION_ID = null; val a8: TRANSCRIPTION_STATE = null; val a9: onCellServiceDisconnected = null; val a10: onVoicemailSmsReceived = null; val a11: TRANSCRIPTION = null; val a12: ARCHIVED = null; val a13: BACKED_UP = null; val a14: HAS_CONTENT = null; val a15: SOURCE_PACKAGE = null; val a16: SOURCE_DATA = null; val a17: SOURCE_TYPE = null; val a18: SETTINGS_URI = null; val a19: ADD_VOICEMAIL = null; val a20: EXTRA_SELF_CHANGE = null; val a21: clientPrefix = null; val a22: destinationPort = null; val a23: originatingNumbers = null; val a24: setClientPrefix = null; val a25: setDestinationPort = null; val a26: setOriginatingNumbers = null; val a27: buildSourceUri = null; val a28: getFields = null; val a29: getPrefix = null; val a30: voicemail = null; val a31: mailbox = null; val a32: vvm = null; val a33: omtp = null; val a34: android = null; val a35: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: VoicemailSms = null; val a1: VoicemailManager = null; val a2: VisualVoicemailManager = null; val a3: getVoicemailManager = null; val a4: setVoicemailSetting = null; val a5: ACTION_VOICEMAIL_SMS_RECEIVED = null; val a6: PARAM_KEY_NOTIFICATION_ID = null; val a7: EXTRA_NOTIFICATION_ID = null; val a8: TRANSCRIPTION_STATE = null; val a9: onCellServiceDisconnected = null; val a10: onVoicemailSmsReceived = null; val a11: TRANSCRIPTION = null; val a12: ARCHIVED = null; val a13: BACKED_UP = null; val a14: HAS_CONTENT = null; val a15: SOURCE_PACKAGE = null; val a16: SOURCE_DATA = null; val a17: SOURCE_TYPE = null; val a18: SETTINGS_URI = null; val a19: ADD_VOICEMAIL = null; val a20: EXTRA_SELF_CHANGE = null; val a21: clientPrefix = null; val a22: destinationPort = null; val a23: originatingNumbers = null; val a24: setClientPrefix = null; val a25: setDestinationPort = null; val a26: setOriginatingNumbers = null; val a27: buildSourceUri = null; val a28: getFields = null; val a29: getPrefix = null; val a30: voicemail = null; val a31: mailbox = null; val a32: vvm = null; val a33: omtp = null; val a34: android = null; val a35: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun voicemail411JsSwiftGroovyObjc() {
        // v0.1.411 voicemail audit: JS window dyes as before and VisualVoicemailTask stays plain, Swift VisualVoicemailTask stays plain, Groovy onCellServiceConnected dyes, ObjC VisualVoicemailTask stays plain.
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
            keywords("const a0 = VisualVoicemailTask; const a1 = ACTION_NEW_VOICEMAIL; const a2 = voicemail; const a3 = mailbox; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = VisualVoicemailTask; const a1 = ACTION_NEW_VOICEMAIL; const a2 = voicemail; const a3 = mailbox; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = VisualVoicemailTask; const a1 = ACTION_NEW_VOICEMAIL; const a2 = voicemail; const a3 = mailbox; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = VisualVoicemailTask; const a1 = ACTION_NEW_VOICEMAIL; const a2 = voicemail; const a3 = mailbox; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: VisualVoicemailTask = x; let a1: ACTION_NEW_VOICEMAIL = x; let a2: voicemail = x; let a3: mailbox = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: VisualVoicemailTask = x; let a1: ACTION_NEW_VOICEMAIL = x; let a2: voicemail = x; let a3: mailbox = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: VisualVoicemailTask = x; let a1: ACTION_NEW_VOICEMAIL = x; let a2: voicemail = x; let a3: mailbox = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: VisualVoicemailTask = x; let a1: ACTION_NEW_VOICEMAIL = x; let a2: voicemail = x; let a3: mailbox = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: VisualVoicemailTask = x; var a1: ACTION_NEW_VOICEMAIL = x; var a2: PHPickerViewController = x; var a3: voicemail = x; var a4: mailbox = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: VisualVoicemailTask = x; var a1: ACTION_NEW_VOICEMAIL = x; var a2: PHPickerViewController = x; var a3: voicemail = x; var a4: mailbox = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: VisualVoicemailTask = x; var a1: ACTION_NEW_VOICEMAIL = x; var a2: PHPickerViewController = x; var a3: voicemail = x; var a4: mailbox = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: VisualVoicemailTask = x; var a1: ACTION_NEW_VOICEMAIL = x; var a2: PHPickerViewController = x; var a3: voicemail = x; var a4: mailbox = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("VisualVoicemailService", "null", "VisualVoicemailSms", "null", "VoicemailContract", "null", "TelephonyManager", "null", "SmsManager", "null", "CallScreeningService", "null", "TelecomManager", "null", "getVoiceMailNumber", "null", "getVoiceMailAlphaTag", "null", "getVoicemailNumber", "null", "isVoicemailNumber", "null", "VisualVoicemailTask", "null", "VisualVoicemailSmsFilterSettings", "null", "Voicemails", "null", "onCellServiceConnected", "null", "onSimRemoved", "null", "onSmsReceived", "null", "setVisualVoicemailSmsFilterSettings", "null", "getVisualVoicemailPackageName", "null", "sendVisualVoicemailSms", "null", "getVoicemailRingtoneUri", "null", "isVoicemailVibrationEnabled", "null", "setVoicemailRingtoneUri", "null", "setVoicemailVibrationEnabled", "null", "ACTION_NEW_VOICEMAIL", "null", "ACTION_FETCH_VOICEMAIL", "null", "ACTION_SYNC_VOICEMAIL", "null", "ACTION_CONFIGURE_VOICEMAIL", "null", "PARAM_KEY_SOURCE_PACKAGE", "null", "IS_OMTP_VOICEMAIL", "null", "PHONE_ACCOUNT_COMPONENT_NAME", "null", "PHONE_ACCOUNT_ID", "null", "CONFIGURATION_STATE", "null", "CONFIGURATION_STATE_OK", "null", "CONFIGURATION_STATE_NOT_CONFIGURED", "null", "CONFIGURATION_STATE_CAN_BE_CONFIGURED", "null", "CONFIGURATION_STATE_CONFIGURING", "null", "CONFIGURATION_STATE_FAILED", "null", "CONFIGURATION_STATE_DISABLED", "null", "DATA_CHANNEL_STATE", "null", "DATA_CHANNEL_STATE_OK", "null", "DATA_CHANNEL_STATE_NO_CONNECTION", "null", "DATA_CHANNEL_STATE_BAD_CONFIGURATION", "null", "DATA_CHANNEL_STATE_COMMUNICATION_ERROR", "null", "DATA_CHANNEL_STATE_NO_CONNECTION_CELLULAR_REQUIRED", "null", "DATA_CHANNEL_STATE_SERVER_CONNECTION_ERROR", "null", "DATA_CHANNEL_STATE_SERVER_ERROR", "null", "NOTIFICATION_CHANNEL_STATE", "null", "NOTIFICATION_CHANNEL_STATE_OK", "null", "NOTIFICATION_CHANNEL_STATE_NO_CONNECTION", "null", "NOTIFICATION_CHANNEL_STATE_MESSAGE_WAITING", "null", "QUOTA_OCCUPIED", "null", "QUOTA_TOTAL", "null", "QUOTA_UNAVAILABLE", "null", "VOICEMAIL_ACCESS_URI", "null", "BIND_VISUAL_VOICEMAIL_SERVICE", "null", "DESTINATION_PORT_ANY", "null", "DESTINATION_PORT_DATA_SMS", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("VisualVoicemailService a0 = null; VisualVoicemailSms a1 = null; VoicemailContract a2 = null; TelephonyManager a3 = null; SmsManager a4 = null; CallScreeningService a5 = null; TelecomManager a6 = null; getVoiceMailNumber a7 = null; getVoiceMailAlphaTag a8 = null; getVoicemailNumber a9 = null; isVoicemailNumber a10 = null; VisualVoicemailTask a11 = null; VisualVoicemailSmsFilterSettings a12 = null; Voicemails a13 = null; onCellServiceConnected a14 = null; onSimRemoved a15 = null; onSmsReceived a16 = null; setVisualVoicemailSmsFilterSettings a17 = null; getVisualVoicemailPackageName a18 = null; sendVisualVoicemailSms a19 = null; getVoicemailRingtoneUri a20 = null; isVoicemailVibrationEnabled a21 = null; setVoicemailRingtoneUri a22 = null; setVoicemailVibrationEnabled a23 = null; ACTION_NEW_VOICEMAIL a24 = null; ACTION_FETCH_VOICEMAIL a25 = null; ACTION_SYNC_VOICEMAIL a26 = null; ACTION_CONFIGURE_VOICEMAIL a27 = null; PARAM_KEY_SOURCE_PACKAGE a28 = null; IS_OMTP_VOICEMAIL a29 = null; PHONE_ACCOUNT_COMPONENT_NAME a30 = null; PHONE_ACCOUNT_ID a31 = null; CONFIGURATION_STATE a32 = null; CONFIGURATION_STATE_OK a33 = null; CONFIGURATION_STATE_NOT_CONFIGURED a34 = null; CONFIGURATION_STATE_CAN_BE_CONFIGURED a35 = null; CONFIGURATION_STATE_CONFIGURING a36 = null; CONFIGURATION_STATE_FAILED a37 = null; CONFIGURATION_STATE_DISABLED a38 = null; DATA_CHANNEL_STATE a39 = null; DATA_CHANNEL_STATE_OK a40 = null; DATA_CHANNEL_STATE_NO_CONNECTION a41 = null; DATA_CHANNEL_STATE_BAD_CONFIGURATION a42 = null; DATA_CHANNEL_STATE_COMMUNICATION_ERROR a43 = null; DATA_CHANNEL_STATE_NO_CONNECTION_CELLULAR_REQUIRED a44 = null; DATA_CHANNEL_STATE_SERVER_CONNECTION_ERROR a45 = null; DATA_CHANNEL_STATE_SERVER_ERROR a46 = null; NOTIFICATION_CHANNEL_STATE a47 = null; NOTIFICATION_CHANNEL_STATE_OK a48 = null; NOTIFICATION_CHANNEL_STATE_NO_CONNECTION a49 = null; NOTIFICATION_CHANNEL_STATE_MESSAGE_WAITING a50 = null; QUOTA_OCCUPIED a51 = null; QUOTA_TOTAL a52 = null; QUOTA_UNAVAILABLE a53 = null; VOICEMAIL_ACCESS_URI a54 = null; BIND_VISUAL_VOICEMAIL_SERVICE a55 = null; DESTINATION_PORT_ANY a56 = null; DESTINATION_PORT_DATA_SMS a57 = null; voicemail a58 = null; mailbox a59 = null; vvm a60 = null; omtp a61 = null; android a62 = null; androidx a63 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("VisualVoicemailService a0 = null; VisualVoicemailSms a1 = null; VoicemailContract a2 = null; TelephonyManager a3 = null; SmsManager a4 = null; CallScreeningService a5 = null; TelecomManager a6 = null; getVoiceMailNumber a7 = null; getVoiceMailAlphaTag a8 = null; getVoicemailNumber a9 = null; isVoicemailNumber a10 = null; VisualVoicemailTask a11 = null; VisualVoicemailSmsFilterSettings a12 = null; Voicemails a13 = null; onCellServiceConnected a14 = null; onSimRemoved a15 = null; onSmsReceived a16 = null; setVisualVoicemailSmsFilterSettings a17 = null; getVisualVoicemailPackageName a18 = null; sendVisualVoicemailSms a19 = null; getVoicemailRingtoneUri a20 = null; isVoicemailVibrationEnabled a21 = null; setVoicemailRingtoneUri a22 = null; setVoicemailVibrationEnabled a23 = null; ACTION_NEW_VOICEMAIL a24 = null; ACTION_FETCH_VOICEMAIL a25 = null; ACTION_SYNC_VOICEMAIL a26 = null; ACTION_CONFIGURE_VOICEMAIL a27 = null; PARAM_KEY_SOURCE_PACKAGE a28 = null; IS_OMTP_VOICEMAIL a29 = null; PHONE_ACCOUNT_COMPONENT_NAME a30 = null; PHONE_ACCOUNT_ID a31 = null; CONFIGURATION_STATE a32 = null; CONFIGURATION_STATE_OK a33 = null; CONFIGURATION_STATE_NOT_CONFIGURED a34 = null; CONFIGURATION_STATE_CAN_BE_CONFIGURED a35 = null; CONFIGURATION_STATE_CONFIGURING a36 = null; CONFIGURATION_STATE_FAILED a37 = null; CONFIGURATION_STATE_DISABLED a38 = null; DATA_CHANNEL_STATE a39 = null; DATA_CHANNEL_STATE_OK a40 = null; DATA_CHANNEL_STATE_NO_CONNECTION a41 = null; DATA_CHANNEL_STATE_BAD_CONFIGURATION a42 = null; DATA_CHANNEL_STATE_COMMUNICATION_ERROR a43 = null; DATA_CHANNEL_STATE_NO_CONNECTION_CELLULAR_REQUIRED a44 = null; DATA_CHANNEL_STATE_SERVER_CONNECTION_ERROR a45 = null; DATA_CHANNEL_STATE_SERVER_ERROR a46 = null; NOTIFICATION_CHANNEL_STATE a47 = null; NOTIFICATION_CHANNEL_STATE_OK a48 = null; NOTIFICATION_CHANNEL_STATE_NO_CONNECTION a49 = null; NOTIFICATION_CHANNEL_STATE_MESSAGE_WAITING a50 = null; QUOTA_OCCUPIED a51 = null; QUOTA_TOTAL a52 = null; QUOTA_UNAVAILABLE a53 = null; VOICEMAIL_ACCESS_URI a54 = null; BIND_VISUAL_VOICEMAIL_SERVICE a55 = null; DESTINATION_PORT_ANY a56 = null; DESTINATION_PORT_DATA_SMS a57 = null; voicemail a58 = null; mailbox a59 = null; vvm a60 = null; omtp a61 = null; android a62 = null; androidx a63 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("VoicemailSms a0 = null; VoicemailManager a1 = null; VisualVoicemailManager a2 = null; getVoicemailManager a3 = null; setVoicemailSetting a4 = null; ACTION_VOICEMAIL_SMS_RECEIVED a5 = null; PARAM_KEY_NOTIFICATION_ID a6 = null; EXTRA_NOTIFICATION_ID a7 = null; TRANSCRIPTION_STATE a8 = null; onCellServiceDisconnected a9 = null; onVoicemailSmsReceived a10 = null; TRANSCRIPTION a11 = null; ARCHIVED a12 = null; BACKED_UP a13 = null; HAS_CONTENT a14 = null; SOURCE_PACKAGE a15 = null; SOURCE_DATA a16 = null; SOURCE_TYPE a17 = null; SETTINGS_URI a18 = null; ADD_VOICEMAIL a19 = null; EXTRA_SELF_CHANGE a20 = null; clientPrefix a21 = null; destinationPort a22 = null; originatingNumbers a23 = null; setClientPrefix a24 = null; setDestinationPort a25 = null; setOriginatingNumbers a26 = null; buildSourceUri a27 = null; getFields a28 = null; getPrefix a29 = null; voicemail a30 = null; mailbox a31 = null; vvm a32 = null; omtp a33 = null; android a34 = null; androidx a35 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("VoicemailSms a0 = null; VoicemailManager a1 = null; VisualVoicemailManager a2 = null; getVoicemailManager a3 = null; setVoicemailSetting a4 = null; ACTION_VOICEMAIL_SMS_RECEIVED a5 = null; PARAM_KEY_NOTIFICATION_ID a6 = null; EXTRA_NOTIFICATION_ID a7 = null; TRANSCRIPTION_STATE a8 = null; onCellServiceDisconnected a9 = null; onVoicemailSmsReceived a10 = null; TRANSCRIPTION a11 = null; ARCHIVED a12 = null; BACKED_UP a13 = null; HAS_CONTENT a14 = null; SOURCE_PACKAGE a15 = null; SOURCE_DATA a16 = null; SOURCE_TYPE a17 = null; SETTINGS_URI a18 = null; ADD_VOICEMAIL a19 = null; EXTRA_SELF_CHANGE a20 = null; clientPrefix a21 = null; destinationPort a22 = null; originatingNumbers a23 = null; setClientPrefix a24 = null; setDestinationPort a25 = null; setOriginatingNumbers a26 = null; buildSourceUri a27 = null; getFields a28 = null; getPrefix a29 = null; voicemail a30 = null; mailbox a31 = null; vvm a32 = null; omtp a33 = null; android a34 = null; androidx a35 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("VisualVoicemailTask *a0 = nil; ACTION_NEW_VOICEMAIL *a1 = nil; PHPickerViewController *a2 = nil; voicemail *a3 = nil; mailbox *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("VisualVoicemailTask *a0 = nil; ACTION_NEW_VOICEMAIL *a1 = nil; PHPickerViewController *a2 = nil; voicemail *a3 = nil; mailbox *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("VisualVoicemailTask *a0 = nil; ACTION_NEW_VOICEMAIL *a1 = nil; PHPickerViewController *a2 = nil; voicemail *a3 = nil; mailbox *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("VisualVoicemailTask *a0 = nil; ACTION_NEW_VOICEMAIL *a1 = nil; PHPickerViewController *a2 = nil; voicemail *a3 = nil; mailbox *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun voicemail411DartCsHtmlPythonConfirm() {
        // v0.1.411 voicemail audit: Dart ImagePicker dyes as before and VisualVoicemailTask stays plain, C# FileOpenPicker dyes as before; HTML data-voicemail and mailbox dye as before, Python VisualVoicemailTask stays plain and Tk dyes as before.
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
            keywords("var a0: VisualVoicemailTask = x; var a1: ACTION_NEW_VOICEMAIL = x; var a2: onCellServiceConnected = x; var a3: ImagePicker = x; var a4: voicemail = x; var a5: mailbox = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: VisualVoicemailTask = x; var a1: ACTION_NEW_VOICEMAIL = x; var a2: onCellServiceConnected = x; var a3: ImagePicker = x; var a4: voicemail = x; var a5: mailbox = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: VisualVoicemailTask = x; var a1: ACTION_NEW_VOICEMAIL = x; var a2: onCellServiceConnected = x; var a3: ImagePicker = x; var a4: voicemail = x; var a5: mailbox = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: VisualVoicemailTask = x; var a1: ACTION_NEW_VOICEMAIL = x; var a2: onCellServiceConnected = x; var a3: ImagePicker = x; var a4: voicemail = x; var a5: mailbox = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("VisualVoicemailTask a0 = null; ACTION_NEW_VOICEMAIL a1 = null; VisualVoicemailSmsFilterSettings a2 = null; FileOpenPicker a3 = null; voicemail a4 = null; mailbox a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("VisualVoicemailTask a0 = null; ACTION_NEW_VOICEMAIL a1 = null; VisualVoicemailSmsFilterSettings a2 = null; FileOpenPicker a3 = null; voicemail a4 = null; mailbox a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("VisualVoicemailTask a0 = null; ACTION_NEW_VOICEMAIL a1 = null; VisualVoicemailSmsFilterSettings a2 = null; FileOpenPicker a3 = null; voicemail a4 = null; mailbox a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("VisualVoicemailTask a0 = null; ACTION_NEW_VOICEMAIL a1 = null; VisualVoicemailSmsFilterSettings a2 = null; FileOpenPicker a3 = null; voicemail a4 = null; mailbox a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-voicemail", "mailbox", "</div", "<script", "</script"),
            keywords("<div data-voicemail=\"secret\" mailbox=\"x\"></div><script>const a = voicemail;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-voicemail=\"secret\" mailbox=\"x\"></div><script>const a = voicemail;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-voicemail", "mailbox", "</div", "<script", "</script"),
            keywords("<div data-voicemail=\"secret\" mailbox=\"x\"></div><script>const a = voicemail;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-voicemail=\"secret\" mailbox=\"x\"></div><script>const a = voicemail;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = VisualVoicemailTask\nb = ACTION_NEW_VOICEMAIL\nc = voicemail\nd = mailbox\ne = onCellServiceConnected\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = VisualVoicemailTask\nb = ACTION_NEW_VOICEMAIL\nc = voicemail\nd = mailbox\ne = onCellServiceConnected\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = VisualVoicemailTask\nb = ACTION_NEW_VOICEMAIL\nc = voicemail\nd = mailbox\ne = onCellServiceConnected\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = VisualVoicemailTask\nb = ACTION_NEW_VOICEMAIL\nc = voicemail\nd = mailbox\ne = onCellServiceConnected\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: VoicemailScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: VoicemailScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 411\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 411\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 411\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 411\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = VoicemailScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = VoicemailScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 411; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 411; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 411\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 411\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 411\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 411\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 411; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 411; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 411; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 411; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: VoicemailScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: VoicemailScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 411\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 411\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 411\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 411\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = VoicemailScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = VoicemailScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 411; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 411; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 411\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 411\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 411\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 411\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 411; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 411; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 411; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 411; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("VoicemailScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("VoicemailScreen true", SyntaxLanguage.PLAIN)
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
            keywords("VoicemailScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("VoicemailScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
