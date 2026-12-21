package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageCallRecordTest: call recording audit tests
 * in v0.1.412 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageCallRecordTest {

    @Test
    fun callrecord412KotlinJavaScala() {
        // v0.1.412 call recording audit: Kotlin CallRecording and VOICE_CALL, Java isCallRecordingEnabled, Scala CallRecording, MediaRecorder dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "MediaRecorder", "val", "AudioRecord", "val", "AudioManager", "val", "AudioSource", "val", "CAPTURE_AUDIO_OUTPUT", "val", "setAudioSource", "val", "startRecording", "val", "stopRecording", "val", "CallAudioState", "val", "InCallService", "val", "TelecomManager", "val", "CallScreeningService", "val", "CallRecording", "val", "CallRecorder", "val", "CallRecordingStartedEvent", "val", "CallRecordingStoppedEvent", "val", "CallRecordingReadyEvent", "val", "CallRecordingFailedEvent", "val", "isCallRecordingEnabled", "val", "VOICE_CALL", "val", "VOICE_COMMUNICATION", "val", "VOICE_UPLINK", "val", "VOICE_DOWNLINK", "val", "VOICE_RECOGNITION", "val", "VOICE_PERFORMANCE", "val", "REMOTE_SUBMIX", "val", "UNPROCESSED", "val", "CAMCORDER", "val", "RECORD_AUDIO", "val", "CAPTURE_AUDIO_HOTWORD", "val", "MODIFY_AUDIO_SETTINGS", "val", "MODIFY_AUDIO_ROUTING", "val", "MANAGE_ONGOING_CALLS", "val", "ANSWER_PHONE_CALLS", "val", "FOREGROUND_SERVICE_MICROPHONE", "val", "FOREGROUND_SERVICE_PHONE_CALL", "val", "MODE_IN_CALL", "val", "MODE_IN_COMMUNICATION", "val", "MODE_RINGTONE", "val", "MODE_CALL_SCREENING", "val", "MODE_CALL_REDIRECT", "val", "USAGE_VOICE_COMMUNICATION", "val", "USAGE_VOICE_COMMUNICATION_SIGNALLING", "val", "STREAM_VOICE_CALL", "val", "STREAM_BLUETOOTH_SCO", "val", "CHANNEL_IN_VOICE_UPLINK", "val", "CHANNEL_IN_VOICE_DNLINK", "val", "CHANNEL_IN_MONO", "val", "CHANNEL_IN_STEREO", "val", "AudioRecordingCallback", "val", "AudioRecordingMonitor", "val", "getActiveRecordingConfigurations", "val", "getActiveRecordingConfiguration", "val", "registerAudioRecordingCallback", "val", "unregisterAudioRecordingCallback", "val", "onRecordingConfigChanged", "val", "AudioPlaybackCaptureConfiguration", "val", "ALLOW_CAPTURE_BY_ALL", "val", "ALLOW_CAPTURE_BY_SYSTEM", "val", "ALLOW_CAPTURE_BY_NONE", "val", "getRecordingState", "val", "RECORDSTATE_RECORDING", "val", "RECORDSTATE_STOPPED", "val", "getMinBufferSize", "val", "OnRecordPositionUpdateListener", "val", "setAudioEncoder", "val", "setOutputFormat", "val", "setAudioChannels", "val", "setAudioSamplingRate", "val", "setAudioEncodingBitRate", "val", "isMicrophoneMute", "val", "setMicrophoneMute", "val", "isSpeakerphoneOn", "val", "setSpeakerphoneOn", "val", "startBluetoothSco", "val", "stopBluetoothSco", "val", "isBluetoothScoOn", "val", "setCommunicationDevice", "val", "clearCommunicationDevice", "val", "getAvailableCommunicationDevices", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: MediaRecorder = x; val a1: AudioRecord = x; val a2: AudioManager = x; val a3: AudioSource = x; val a4: CAPTURE_AUDIO_OUTPUT = x; val a5: setAudioSource = x; val a6: startRecording = x; val a7: stopRecording = x; val a8: CallAudioState = x; val a9: InCallService = x; val a10: TelecomManager = x; val a11: CallScreeningService = x; val a12: CallRecording = x; val a13: CallRecorder = x; val a14: CallRecordingStartedEvent = x; val a15: CallRecordingStoppedEvent = x; val a16: CallRecordingReadyEvent = x; val a17: CallRecordingFailedEvent = x; val a18: isCallRecordingEnabled = x; val a19: VOICE_CALL = x; val a20: VOICE_COMMUNICATION = x; val a21: VOICE_UPLINK = x; val a22: VOICE_DOWNLINK = x; val a23: VOICE_RECOGNITION = x; val a24: VOICE_PERFORMANCE = x; val a25: REMOTE_SUBMIX = x; val a26: UNPROCESSED = x; val a27: CAMCORDER = x; val a28: RECORD_AUDIO = x; val a29: CAPTURE_AUDIO_HOTWORD = x; val a30: MODIFY_AUDIO_SETTINGS = x; val a31: MODIFY_AUDIO_ROUTING = x; val a32: MANAGE_ONGOING_CALLS = x; val a33: ANSWER_PHONE_CALLS = x; val a34: FOREGROUND_SERVICE_MICROPHONE = x; val a35: FOREGROUND_SERVICE_PHONE_CALL = x; val a36: MODE_IN_CALL = x; val a37: MODE_IN_COMMUNICATION = x; val a38: MODE_RINGTONE = x; val a39: MODE_CALL_SCREENING = x; val a40: MODE_CALL_REDIRECT = x; val a41: USAGE_VOICE_COMMUNICATION = x; val a42: USAGE_VOICE_COMMUNICATION_SIGNALLING = x; val a43: STREAM_VOICE_CALL = x; val a44: STREAM_BLUETOOTH_SCO = x; val a45: CHANNEL_IN_VOICE_UPLINK = x; val a46: CHANNEL_IN_VOICE_DNLINK = x; val a47: CHANNEL_IN_MONO = x; val a48: CHANNEL_IN_STEREO = x; val a49: AudioRecordingCallback = x; val a50: AudioRecordingMonitor = x; val a51: getActiveRecordingConfigurations = x; val a52: getActiveRecordingConfiguration = x; val a53: registerAudioRecordingCallback = x; val a54: unregisterAudioRecordingCallback = x; val a55: onRecordingConfigChanged = x; val a56: AudioPlaybackCaptureConfiguration = x; val a57: ALLOW_CAPTURE_BY_ALL = x; val a58: ALLOW_CAPTURE_BY_SYSTEM = x; val a59: ALLOW_CAPTURE_BY_NONE = x; val a60: getRecordingState = x; val a61: RECORDSTATE_RECORDING = x; val a62: RECORDSTATE_STOPPED = x; val a63: getMinBufferSize = x; val a64: OnRecordPositionUpdateListener = x; val a65: setAudioEncoder = x; val a66: setOutputFormat = x; val a67: setAudioChannels = x; val a68: setAudioSamplingRate = x; val a69: setAudioEncodingBitRate = x; val a70: isMicrophoneMute = x; val a71: setMicrophoneMute = x; val a72: isSpeakerphoneOn = x; val a73: setSpeakerphoneOn = x; val a74: startBluetoothSco = x; val a75: stopBluetoothSco = x; val a76: isBluetoothScoOn = x; val a77: setCommunicationDevice = x; val a78: clearCommunicationDevice = x; val a79: getAvailableCommunicationDevices = x; val a80: record = x; val a81: recording = x; val a82: call = x; val a83: voice = x; val a84: uplink = x; val a85: downlink = x; val a86: android = x; val a87: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MediaRecorder = x; val a1: AudioRecord = x; val a2: AudioManager = x; val a3: AudioSource = x; val a4: CAPTURE_AUDIO_OUTPUT = x; val a5: setAudioSource = x; val a6: startRecording = x; val a7: stopRecording = x; val a8: CallAudioState = x; val a9: InCallService = x; val a10: TelecomManager = x; val a11: CallScreeningService = x; val a12: CallRecording = x; val a13: CallRecorder = x; val a14: CallRecordingStartedEvent = x; val a15: CallRecordingStoppedEvent = x; val a16: CallRecordingReadyEvent = x; val a17: CallRecordingFailedEvent = x; val a18: isCallRecordingEnabled = x; val a19: VOICE_CALL = x; val a20: VOICE_COMMUNICATION = x; val a21: VOICE_UPLINK = x; val a22: VOICE_DOWNLINK = x; val a23: VOICE_RECOGNITION = x; val a24: VOICE_PERFORMANCE = x; val a25: REMOTE_SUBMIX = x; val a26: UNPROCESSED = x; val a27: CAMCORDER = x; val a28: RECORD_AUDIO = x; val a29: CAPTURE_AUDIO_HOTWORD = x; val a30: MODIFY_AUDIO_SETTINGS = x; val a31: MODIFY_AUDIO_ROUTING = x; val a32: MANAGE_ONGOING_CALLS = x; val a33: ANSWER_PHONE_CALLS = x; val a34: FOREGROUND_SERVICE_MICROPHONE = x; val a35: FOREGROUND_SERVICE_PHONE_CALL = x; val a36: MODE_IN_CALL = x; val a37: MODE_IN_COMMUNICATION = x; val a38: MODE_RINGTONE = x; val a39: MODE_CALL_SCREENING = x; val a40: MODE_CALL_REDIRECT = x; val a41: USAGE_VOICE_COMMUNICATION = x; val a42: USAGE_VOICE_COMMUNICATION_SIGNALLING = x; val a43: STREAM_VOICE_CALL = x; val a44: STREAM_BLUETOOTH_SCO = x; val a45: CHANNEL_IN_VOICE_UPLINK = x; val a46: CHANNEL_IN_VOICE_DNLINK = x; val a47: CHANNEL_IN_MONO = x; val a48: CHANNEL_IN_STEREO = x; val a49: AudioRecordingCallback = x; val a50: AudioRecordingMonitor = x; val a51: getActiveRecordingConfigurations = x; val a52: getActiveRecordingConfiguration = x; val a53: registerAudioRecordingCallback = x; val a54: unregisterAudioRecordingCallback = x; val a55: onRecordingConfigChanged = x; val a56: AudioPlaybackCaptureConfiguration = x; val a57: ALLOW_CAPTURE_BY_ALL = x; val a58: ALLOW_CAPTURE_BY_SYSTEM = x; val a59: ALLOW_CAPTURE_BY_NONE = x; val a60: getRecordingState = x; val a61: RECORDSTATE_RECORDING = x; val a62: RECORDSTATE_STOPPED = x; val a63: getMinBufferSize = x; val a64: OnRecordPositionUpdateListener = x; val a65: setAudioEncoder = x; val a66: setOutputFormat = x; val a67: setAudioChannels = x; val a68: setAudioSamplingRate = x; val a69: setAudioEncodingBitRate = x; val a70: isMicrophoneMute = x; val a71: setMicrophoneMute = x; val a72: isSpeakerphoneOn = x; val a73: setSpeakerphoneOn = x; val a74: startBluetoothSco = x; val a75: stopBluetoothSco = x; val a76: isBluetoothScoOn = x; val a77: setCommunicationDevice = x; val a78: clearCommunicationDevice = x; val a79: getAvailableCommunicationDevices = x; val a80: record = x; val a81: recording = x; val a82: call = x; val a83: voice = x; val a84: uplink = x; val a85: downlink = x; val a86: android = x; val a87: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: CallRecordings = x; val a1: RecordingState = x; val a2: AudioCapturePolicy = x; val a3: startCallRecording = x; val a4: stopCallRecording = x; val a5: setCallRecordingEnabled = x; val a6: setMuted = x; val a7: VoiceCall = x; val a8: VoiceUplink = x; val a9: VoiceDownlink = x; val a10: CHANNEL_IN_VOICE_DOWNLINK = x; val a11: ECHO_REFERENCE = x; val a12: CAPTURE_TV_INPUT = x; val a13: PREF_CALL_RECORDING = x; val a14: showCallRecordButton = x; val a15: startRecordingOnCallStart = x; val a16: enableAutoStartRecording = x; val a17: listRecordings = x; val a18: MIC = x; val a19: record = x; val a20: recording = x; val a21: call = x; val a22: voice = x; val a23: uplink = x; val a24: downlink = x; val a25: microphone = x; val a26: speakerphone = x; val a27: android = x; val a28: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: CallRecordings = x; val a1: RecordingState = x; val a2: AudioCapturePolicy = x; val a3: startCallRecording = x; val a4: stopCallRecording = x; val a5: setCallRecordingEnabled = x; val a6: setMuted = x; val a7: VoiceCall = x; val a8: VoiceUplink = x; val a9: VoiceDownlink = x; val a10: CHANNEL_IN_VOICE_DOWNLINK = x; val a11: ECHO_REFERENCE = x; val a12: CAPTURE_TV_INPUT = x; val a13: PREF_CALL_RECORDING = x; val a14: showCallRecordButton = x; val a15: startRecordingOnCallStart = x; val a16: enableAutoStartRecording = x; val a17: listRecordings = x; val a18: MIC = x; val a19: record = x; val a20: recording = x; val a21: call = x; val a22: voice = x; val a23: uplink = x; val a24: downlink = x; val a25: microphone = x; val a26: speakerphone = x; val a27: android = x; val a28: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("MediaRecorder", "null", "AudioRecord", "null", "AudioManager", "null", "AudioSource", "null", "CAPTURE_AUDIO_OUTPUT", "null", "setAudioSource", "null", "startRecording", "null", "stopRecording", "null", "CallAudioState", "null", "InCallService", "null", "TelecomManager", "null", "CallScreeningService", "null", "CallRecording", "null", "CallRecorder", "null", "CallRecordingStartedEvent", "null", "CallRecordingStoppedEvent", "null", "CallRecordingReadyEvent", "null", "CallRecordingFailedEvent", "null", "isCallRecordingEnabled", "null", "VOICE_CALL", "null", "VOICE_COMMUNICATION", "null", "VOICE_UPLINK", "null", "VOICE_DOWNLINK", "null", "VOICE_RECOGNITION", "null", "VOICE_PERFORMANCE", "null", "REMOTE_SUBMIX", "null", "UNPROCESSED", "null", "CAMCORDER", "null", "RECORD_AUDIO", "null", "CAPTURE_AUDIO_HOTWORD", "null", "MODIFY_AUDIO_SETTINGS", "null", "MODIFY_AUDIO_ROUTING", "null", "MANAGE_ONGOING_CALLS", "null", "ANSWER_PHONE_CALLS", "null", "FOREGROUND_SERVICE_MICROPHONE", "null", "FOREGROUND_SERVICE_PHONE_CALL", "null", "MODE_IN_CALL", "null", "MODE_IN_COMMUNICATION", "null", "MODE_RINGTONE", "null", "MODE_CALL_SCREENING", "null", "MODE_CALL_REDIRECT", "null", "USAGE_VOICE_COMMUNICATION", "null", "USAGE_VOICE_COMMUNICATION_SIGNALLING", "null", "STREAM_VOICE_CALL", "null", "STREAM_BLUETOOTH_SCO", "null", "CHANNEL_IN_VOICE_UPLINK", "null", "CHANNEL_IN_VOICE_DNLINK", "null", "CHANNEL_IN_MONO", "null", "CHANNEL_IN_STEREO", "null", "AudioRecordingCallback", "null", "AudioRecordingMonitor", "null", "getActiveRecordingConfigurations", "null", "getActiveRecordingConfiguration", "null", "registerAudioRecordingCallback", "null", "unregisterAudioRecordingCallback", "null", "onRecordingConfigChanged", "null", "AudioPlaybackCaptureConfiguration", "null", "ALLOW_CAPTURE_BY_ALL", "null", "ALLOW_CAPTURE_BY_SYSTEM", "null", "ALLOW_CAPTURE_BY_NONE", "null", "getRecordingState", "null", "RECORDSTATE_RECORDING", "null", "RECORDSTATE_STOPPED", "null", "getMinBufferSize", "null", "OnRecordPositionUpdateListener", "null", "setAudioEncoder", "null", "setOutputFormat", "null", "setAudioChannels", "null", "setAudioSamplingRate", "null", "setAudioEncodingBitRate", "null", "isMicrophoneMute", "null", "setMicrophoneMute", "null", "isSpeakerphoneOn", "null", "setSpeakerphoneOn", "null", "startBluetoothSco", "null", "stopBluetoothSco", "null", "isBluetoothScoOn", "null", "setCommunicationDevice", "null", "clearCommunicationDevice", "null", "getAvailableCommunicationDevices", "null", "record", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("MediaRecorder a0 = null; AudioRecord a1 = null; AudioManager a2 = null; AudioSource a3 = null; CAPTURE_AUDIO_OUTPUT a4 = null; setAudioSource a5 = null; startRecording a6 = null; stopRecording a7 = null; CallAudioState a8 = null; InCallService a9 = null; TelecomManager a10 = null; CallScreeningService a11 = null; CallRecording a12 = null; CallRecorder a13 = null; CallRecordingStartedEvent a14 = null; CallRecordingStoppedEvent a15 = null; CallRecordingReadyEvent a16 = null; CallRecordingFailedEvent a17 = null; isCallRecordingEnabled a18 = null; VOICE_CALL a19 = null; VOICE_COMMUNICATION a20 = null; VOICE_UPLINK a21 = null; VOICE_DOWNLINK a22 = null; VOICE_RECOGNITION a23 = null; VOICE_PERFORMANCE a24 = null; REMOTE_SUBMIX a25 = null; UNPROCESSED a26 = null; CAMCORDER a27 = null; RECORD_AUDIO a28 = null; CAPTURE_AUDIO_HOTWORD a29 = null; MODIFY_AUDIO_SETTINGS a30 = null; MODIFY_AUDIO_ROUTING a31 = null; MANAGE_ONGOING_CALLS a32 = null; ANSWER_PHONE_CALLS a33 = null; FOREGROUND_SERVICE_MICROPHONE a34 = null; FOREGROUND_SERVICE_PHONE_CALL a35 = null; MODE_IN_CALL a36 = null; MODE_IN_COMMUNICATION a37 = null; MODE_RINGTONE a38 = null; MODE_CALL_SCREENING a39 = null; MODE_CALL_REDIRECT a40 = null; USAGE_VOICE_COMMUNICATION a41 = null; USAGE_VOICE_COMMUNICATION_SIGNALLING a42 = null; STREAM_VOICE_CALL a43 = null; STREAM_BLUETOOTH_SCO a44 = null; CHANNEL_IN_VOICE_UPLINK a45 = null; CHANNEL_IN_VOICE_DNLINK a46 = null; CHANNEL_IN_MONO a47 = null; CHANNEL_IN_STEREO a48 = null; AudioRecordingCallback a49 = null; AudioRecordingMonitor a50 = null; getActiveRecordingConfigurations a51 = null; getActiveRecordingConfiguration a52 = null; registerAudioRecordingCallback a53 = null; unregisterAudioRecordingCallback a54 = null; onRecordingConfigChanged a55 = null; AudioPlaybackCaptureConfiguration a56 = null; ALLOW_CAPTURE_BY_ALL a57 = null; ALLOW_CAPTURE_BY_SYSTEM a58 = null; ALLOW_CAPTURE_BY_NONE a59 = null; getRecordingState a60 = null; RECORDSTATE_RECORDING a61 = null; RECORDSTATE_STOPPED a62 = null; getMinBufferSize a63 = null; OnRecordPositionUpdateListener a64 = null; setAudioEncoder a65 = null; setOutputFormat a66 = null; setAudioChannels a67 = null; setAudioSamplingRate a68 = null; setAudioEncodingBitRate a69 = null; isMicrophoneMute a70 = null; setMicrophoneMute a71 = null; isSpeakerphoneOn a72 = null; setSpeakerphoneOn a73 = null; startBluetoothSco a74 = null; stopBluetoothSco a75 = null; isBluetoothScoOn a76 = null; setCommunicationDevice a77 = null; clearCommunicationDevice a78 = null; getAvailableCommunicationDevices a79 = null; record a80 = null; recording a81 = null; call a82 = null; voice a83 = null; uplink a84 = null; downlink a85 = null; android a86 = null; androidx a87 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaRecorder a0 = null; AudioRecord a1 = null; AudioManager a2 = null; AudioSource a3 = null; CAPTURE_AUDIO_OUTPUT a4 = null; setAudioSource a5 = null; startRecording a6 = null; stopRecording a7 = null; CallAudioState a8 = null; InCallService a9 = null; TelecomManager a10 = null; CallScreeningService a11 = null; CallRecording a12 = null; CallRecorder a13 = null; CallRecordingStartedEvent a14 = null; CallRecordingStoppedEvent a15 = null; CallRecordingReadyEvent a16 = null; CallRecordingFailedEvent a17 = null; isCallRecordingEnabled a18 = null; VOICE_CALL a19 = null; VOICE_COMMUNICATION a20 = null; VOICE_UPLINK a21 = null; VOICE_DOWNLINK a22 = null; VOICE_RECOGNITION a23 = null; VOICE_PERFORMANCE a24 = null; REMOTE_SUBMIX a25 = null; UNPROCESSED a26 = null; CAMCORDER a27 = null; RECORD_AUDIO a28 = null; CAPTURE_AUDIO_HOTWORD a29 = null; MODIFY_AUDIO_SETTINGS a30 = null; MODIFY_AUDIO_ROUTING a31 = null; MANAGE_ONGOING_CALLS a32 = null; ANSWER_PHONE_CALLS a33 = null; FOREGROUND_SERVICE_MICROPHONE a34 = null; FOREGROUND_SERVICE_PHONE_CALL a35 = null; MODE_IN_CALL a36 = null; MODE_IN_COMMUNICATION a37 = null; MODE_RINGTONE a38 = null; MODE_CALL_SCREENING a39 = null; MODE_CALL_REDIRECT a40 = null; USAGE_VOICE_COMMUNICATION a41 = null; USAGE_VOICE_COMMUNICATION_SIGNALLING a42 = null; STREAM_VOICE_CALL a43 = null; STREAM_BLUETOOTH_SCO a44 = null; CHANNEL_IN_VOICE_UPLINK a45 = null; CHANNEL_IN_VOICE_DNLINK a46 = null; CHANNEL_IN_MONO a47 = null; CHANNEL_IN_STEREO a48 = null; AudioRecordingCallback a49 = null; AudioRecordingMonitor a50 = null; getActiveRecordingConfigurations a51 = null; getActiveRecordingConfiguration a52 = null; registerAudioRecordingCallback a53 = null; unregisterAudioRecordingCallback a54 = null; onRecordingConfigChanged a55 = null; AudioPlaybackCaptureConfiguration a56 = null; ALLOW_CAPTURE_BY_ALL a57 = null; ALLOW_CAPTURE_BY_SYSTEM a58 = null; ALLOW_CAPTURE_BY_NONE a59 = null; getRecordingState a60 = null; RECORDSTATE_RECORDING a61 = null; RECORDSTATE_STOPPED a62 = null; getMinBufferSize a63 = null; OnRecordPositionUpdateListener a64 = null; setAudioEncoder a65 = null; setOutputFormat a66 = null; setAudioChannels a67 = null; setAudioSamplingRate a68 = null; setAudioEncodingBitRate a69 = null; isMicrophoneMute a70 = null; setMicrophoneMute a71 = null; isSpeakerphoneOn a72 = null; setSpeakerphoneOn a73 = null; startBluetoothSco a74 = null; stopBluetoothSco a75 = null; isBluetoothScoOn a76 = null; setCommunicationDevice a77 = null; clearCommunicationDevice a78 = null; getAvailableCommunicationDevices a79 = null; record a80 = null; recording a81 = null; call a82 = null; voice a83 = null; uplink a84 = null; downlink a85 = null; android a86 = null; androidx a87 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "record", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("CallRecordings a0 = null; RecordingState a1 = null; AudioCapturePolicy a2 = null; startCallRecording a3 = null; stopCallRecording a4 = null; setCallRecordingEnabled a5 = null; setMuted a6 = null; VoiceCall a7 = null; VoiceUplink a8 = null; VoiceDownlink a9 = null; CHANNEL_IN_VOICE_DOWNLINK a10 = null; ECHO_REFERENCE a11 = null; CAPTURE_TV_INPUT a12 = null; PREF_CALL_RECORDING a13 = null; showCallRecordButton a14 = null; startRecordingOnCallStart a15 = null; enableAutoStartRecording a16 = null; listRecordings a17 = null; MIC a18 = null; record a19 = null; recording a20 = null; call a21 = null; voice a22 = null; uplink a23 = null; downlink a24 = null; microphone a25 = null; speakerphone a26 = null; android a27 = null; androidx a28 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("CallRecordings a0 = null; RecordingState a1 = null; AudioCapturePolicy a2 = null; startCallRecording a3 = null; stopCallRecording a4 = null; setCallRecordingEnabled a5 = null; setMuted a6 = null; VoiceCall a7 = null; VoiceUplink a8 = null; VoiceDownlink a9 = null; CHANNEL_IN_VOICE_DOWNLINK a10 = null; ECHO_REFERENCE a11 = null; CAPTURE_TV_INPUT a12 = null; PREF_CALL_RECORDING a13 = null; showCallRecordButton a14 = null; startRecordingOnCallStart a15 = null; enableAutoStartRecording a16 = null; listRecordings a17 = null; MIC a18 = null; record a19 = null; recording a20 = null; call a21 = null; voice a22 = null; uplink a23 = null; downlink a24 = null; microphone a25 = null; speakerphone a26 = null; android a27 = null; androidx a28 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "MediaRecorder", "null", "val", "AudioRecord", "null", "val", "AudioManager", "null", "val", "AudioSource", "null", "val", "CAPTURE_AUDIO_OUTPUT", "null", "val", "setAudioSource", "null", "val", "startRecording", "null", "val", "stopRecording", "null", "val", "CallAudioState", "null", "val", "InCallService", "null", "val", "TelecomManager", "null", "val", "CallScreeningService", "null", "val", "CallRecording", "null", "val", "CallRecorder", "null", "val", "CallRecordingStartedEvent", "null", "val", "CallRecordingStoppedEvent", "null", "val", "CallRecordingReadyEvent", "null", "val", "CallRecordingFailedEvent", "null", "val", "isCallRecordingEnabled", "null", "val", "VOICE_CALL", "null", "val", "VOICE_COMMUNICATION", "null", "val", "VOICE_UPLINK", "null", "val", "VOICE_DOWNLINK", "null", "val", "VOICE_RECOGNITION", "null", "val", "VOICE_PERFORMANCE", "null", "val", "REMOTE_SUBMIX", "null", "val", "UNPROCESSED", "null", "val", "CAMCORDER", "null", "val", "RECORD_AUDIO", "null", "val", "CAPTURE_AUDIO_HOTWORD", "null", "val", "MODIFY_AUDIO_SETTINGS", "null", "val", "MODIFY_AUDIO_ROUTING", "null", "val", "MANAGE_ONGOING_CALLS", "null", "val", "ANSWER_PHONE_CALLS", "null", "val", "FOREGROUND_SERVICE_MICROPHONE", "null", "val", "FOREGROUND_SERVICE_PHONE_CALL", "null", "val", "MODE_IN_CALL", "null", "val", "MODE_IN_COMMUNICATION", "null", "val", "MODE_RINGTONE", "null", "val", "MODE_CALL_SCREENING", "null", "val", "MODE_CALL_REDIRECT", "null", "val", "USAGE_VOICE_COMMUNICATION", "null", "val", "USAGE_VOICE_COMMUNICATION_SIGNALLING", "null", "val", "STREAM_VOICE_CALL", "null", "val", "STREAM_BLUETOOTH_SCO", "null", "val", "CHANNEL_IN_VOICE_UPLINK", "null", "val", "CHANNEL_IN_VOICE_DNLINK", "null", "val", "CHANNEL_IN_MONO", "null", "val", "CHANNEL_IN_STEREO", "null", "val", "AudioRecordingCallback", "null", "val", "AudioRecordingMonitor", "null", "val", "getActiveRecordingConfigurations", "null", "val", "getActiveRecordingConfiguration", "null", "val", "registerAudioRecordingCallback", "null", "val", "unregisterAudioRecordingCallback", "null", "val", "onRecordingConfigChanged", "null", "val", "AudioPlaybackCaptureConfiguration", "null", "val", "ALLOW_CAPTURE_BY_ALL", "null", "val", "ALLOW_CAPTURE_BY_SYSTEM", "null", "val", "ALLOW_CAPTURE_BY_NONE", "null", "val", "getRecordingState", "null", "val", "RECORDSTATE_RECORDING", "null", "val", "RECORDSTATE_STOPPED", "null", "val", "getMinBufferSize", "null", "val", "OnRecordPositionUpdateListener", "null", "val", "setAudioEncoder", "null", "val", "setOutputFormat", "null", "val", "setAudioChannels", "null", "val", "setAudioSamplingRate", "null", "val", "setAudioEncodingBitRate", "null", "val", "isMicrophoneMute", "null", "val", "setMicrophoneMute", "null", "val", "isSpeakerphoneOn", "null", "val", "setSpeakerphoneOn", "null", "val", "startBluetoothSco", "null", "val", "stopBluetoothSco", "null", "val", "isBluetoothScoOn", "null", "val", "setCommunicationDevice", "null", "val", "clearCommunicationDevice", "null", "val", "getAvailableCommunicationDevices", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: MediaRecorder = null; val a1: AudioRecord = null; val a2: AudioManager = null; val a3: AudioSource = null; val a4: CAPTURE_AUDIO_OUTPUT = null; val a5: setAudioSource = null; val a6: startRecording = null; val a7: stopRecording = null; val a8: CallAudioState = null; val a9: InCallService = null; val a10: TelecomManager = null; val a11: CallScreeningService = null; val a12: CallRecording = null; val a13: CallRecorder = null; val a14: CallRecordingStartedEvent = null; val a15: CallRecordingStoppedEvent = null; val a16: CallRecordingReadyEvent = null; val a17: CallRecordingFailedEvent = null; val a18: isCallRecordingEnabled = null; val a19: VOICE_CALL = null; val a20: VOICE_COMMUNICATION = null; val a21: VOICE_UPLINK = null; val a22: VOICE_DOWNLINK = null; val a23: VOICE_RECOGNITION = null; val a24: VOICE_PERFORMANCE = null; val a25: REMOTE_SUBMIX = null; val a26: UNPROCESSED = null; val a27: CAMCORDER = null; val a28: RECORD_AUDIO = null; val a29: CAPTURE_AUDIO_HOTWORD = null; val a30: MODIFY_AUDIO_SETTINGS = null; val a31: MODIFY_AUDIO_ROUTING = null; val a32: MANAGE_ONGOING_CALLS = null; val a33: ANSWER_PHONE_CALLS = null; val a34: FOREGROUND_SERVICE_MICROPHONE = null; val a35: FOREGROUND_SERVICE_PHONE_CALL = null; val a36: MODE_IN_CALL = null; val a37: MODE_IN_COMMUNICATION = null; val a38: MODE_RINGTONE = null; val a39: MODE_CALL_SCREENING = null; val a40: MODE_CALL_REDIRECT = null; val a41: USAGE_VOICE_COMMUNICATION = null; val a42: USAGE_VOICE_COMMUNICATION_SIGNALLING = null; val a43: STREAM_VOICE_CALL = null; val a44: STREAM_BLUETOOTH_SCO = null; val a45: CHANNEL_IN_VOICE_UPLINK = null; val a46: CHANNEL_IN_VOICE_DNLINK = null; val a47: CHANNEL_IN_MONO = null; val a48: CHANNEL_IN_STEREO = null; val a49: AudioRecordingCallback = null; val a50: AudioRecordingMonitor = null; val a51: getActiveRecordingConfigurations = null; val a52: getActiveRecordingConfiguration = null; val a53: registerAudioRecordingCallback = null; val a54: unregisterAudioRecordingCallback = null; val a55: onRecordingConfigChanged = null; val a56: AudioPlaybackCaptureConfiguration = null; val a57: ALLOW_CAPTURE_BY_ALL = null; val a58: ALLOW_CAPTURE_BY_SYSTEM = null; val a59: ALLOW_CAPTURE_BY_NONE = null; val a60: getRecordingState = null; val a61: RECORDSTATE_RECORDING = null; val a62: RECORDSTATE_STOPPED = null; val a63: getMinBufferSize = null; val a64: OnRecordPositionUpdateListener = null; val a65: setAudioEncoder = null; val a66: setOutputFormat = null; val a67: setAudioChannels = null; val a68: setAudioSamplingRate = null; val a69: setAudioEncodingBitRate = null; val a70: isMicrophoneMute = null; val a71: setMicrophoneMute = null; val a72: isSpeakerphoneOn = null; val a73: setSpeakerphoneOn = null; val a74: startBluetoothSco = null; val a75: stopBluetoothSco = null; val a76: isBluetoothScoOn = null; val a77: setCommunicationDevice = null; val a78: clearCommunicationDevice = null; val a79: getAvailableCommunicationDevices = null; val a80: record = null; val a81: recording = null; val a82: call = null; val a83: voice = null; val a84: uplink = null; val a85: downlink = null; val a86: android = null; val a87: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MediaRecorder = null; val a1: AudioRecord = null; val a2: AudioManager = null; val a3: AudioSource = null; val a4: CAPTURE_AUDIO_OUTPUT = null; val a5: setAudioSource = null; val a6: startRecording = null; val a7: stopRecording = null; val a8: CallAudioState = null; val a9: InCallService = null; val a10: TelecomManager = null; val a11: CallScreeningService = null; val a12: CallRecording = null; val a13: CallRecorder = null; val a14: CallRecordingStartedEvent = null; val a15: CallRecordingStoppedEvent = null; val a16: CallRecordingReadyEvent = null; val a17: CallRecordingFailedEvent = null; val a18: isCallRecordingEnabled = null; val a19: VOICE_CALL = null; val a20: VOICE_COMMUNICATION = null; val a21: VOICE_UPLINK = null; val a22: VOICE_DOWNLINK = null; val a23: VOICE_RECOGNITION = null; val a24: VOICE_PERFORMANCE = null; val a25: REMOTE_SUBMIX = null; val a26: UNPROCESSED = null; val a27: CAMCORDER = null; val a28: RECORD_AUDIO = null; val a29: CAPTURE_AUDIO_HOTWORD = null; val a30: MODIFY_AUDIO_SETTINGS = null; val a31: MODIFY_AUDIO_ROUTING = null; val a32: MANAGE_ONGOING_CALLS = null; val a33: ANSWER_PHONE_CALLS = null; val a34: FOREGROUND_SERVICE_MICROPHONE = null; val a35: FOREGROUND_SERVICE_PHONE_CALL = null; val a36: MODE_IN_CALL = null; val a37: MODE_IN_COMMUNICATION = null; val a38: MODE_RINGTONE = null; val a39: MODE_CALL_SCREENING = null; val a40: MODE_CALL_REDIRECT = null; val a41: USAGE_VOICE_COMMUNICATION = null; val a42: USAGE_VOICE_COMMUNICATION_SIGNALLING = null; val a43: STREAM_VOICE_CALL = null; val a44: STREAM_BLUETOOTH_SCO = null; val a45: CHANNEL_IN_VOICE_UPLINK = null; val a46: CHANNEL_IN_VOICE_DNLINK = null; val a47: CHANNEL_IN_MONO = null; val a48: CHANNEL_IN_STEREO = null; val a49: AudioRecordingCallback = null; val a50: AudioRecordingMonitor = null; val a51: getActiveRecordingConfigurations = null; val a52: getActiveRecordingConfiguration = null; val a53: registerAudioRecordingCallback = null; val a54: unregisterAudioRecordingCallback = null; val a55: onRecordingConfigChanged = null; val a56: AudioPlaybackCaptureConfiguration = null; val a57: ALLOW_CAPTURE_BY_ALL = null; val a58: ALLOW_CAPTURE_BY_SYSTEM = null; val a59: ALLOW_CAPTURE_BY_NONE = null; val a60: getRecordingState = null; val a61: RECORDSTATE_RECORDING = null; val a62: RECORDSTATE_STOPPED = null; val a63: getMinBufferSize = null; val a64: OnRecordPositionUpdateListener = null; val a65: setAudioEncoder = null; val a66: setOutputFormat = null; val a67: setAudioChannels = null; val a68: setAudioSamplingRate = null; val a69: setAudioEncodingBitRate = null; val a70: isMicrophoneMute = null; val a71: setMicrophoneMute = null; val a72: isSpeakerphoneOn = null; val a73: setSpeakerphoneOn = null; val a74: startBluetoothSco = null; val a75: stopBluetoothSco = null; val a76: isBluetoothScoOn = null; val a77: setCommunicationDevice = null; val a78: clearCommunicationDevice = null; val a79: getAvailableCommunicationDevices = null; val a80: record = null; val a81: recording = null; val a82: call = null; val a83: voice = null; val a84: uplink = null; val a85: downlink = null; val a86: android = null; val a87: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: CallRecordings = null; val a1: RecordingState = null; val a2: AudioCapturePolicy = null; val a3: startCallRecording = null; val a4: stopCallRecording = null; val a5: setCallRecordingEnabled = null; val a6: setMuted = null; val a7: VoiceCall = null; val a8: VoiceUplink = null; val a9: VoiceDownlink = null; val a10: CHANNEL_IN_VOICE_DOWNLINK = null; val a11: ECHO_REFERENCE = null; val a12: CAPTURE_TV_INPUT = null; val a13: PREF_CALL_RECORDING = null; val a14: showCallRecordButton = null; val a15: startRecordingOnCallStart = null; val a16: enableAutoStartRecording = null; val a17: listRecordings = null; val a18: MIC = null; val a19: record = null; val a20: recording = null; val a21: call = null; val a22: voice = null; val a23: uplink = null; val a24: downlink = null; val a25: microphone = null; val a26: speakerphone = null; val a27: android = null; val a28: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: CallRecordings = null; val a1: RecordingState = null; val a2: AudioCapturePolicy = null; val a3: startCallRecording = null; val a4: stopCallRecording = null; val a5: setCallRecordingEnabled = null; val a6: setMuted = null; val a7: VoiceCall = null; val a8: VoiceUplink = null; val a9: VoiceDownlink = null; val a10: CHANNEL_IN_VOICE_DOWNLINK = null; val a11: ECHO_REFERENCE = null; val a12: CAPTURE_TV_INPUT = null; val a13: PREF_CALL_RECORDING = null; val a14: showCallRecordButton = null; val a15: startRecordingOnCallStart = null; val a16: enableAutoStartRecording = null; val a17: listRecordings = null; val a18: MIC = null; val a19: record = null; val a20: recording = null; val a21: call = null; val a22: voice = null; val a23: uplink = null; val a24: downlink = null; val a25: microphone = null; val a26: speakerphone = null; val a27: android = null; val a28: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun callrecord412JsSwiftGroovyObjc() {
        // v0.1.412 call recording audit: JS window dyes as before and CallRecording stays plain, Swift CallRecording stays plain, Groovy isCallRecordingEnabled dyes, ObjC CallRecording stays plain.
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
            keywords("const a0 = CallRecording; const a1 = VOICE_CALL; const a2 = record; const a3 = recording; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = CallRecording; const a1 = VOICE_CALL; const a2 = record; const a3 = recording; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = CallRecording; const a1 = VOICE_CALL; const a2 = record; const a3 = recording; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = CallRecording; const a1 = VOICE_CALL; const a2 = record; const a3 = recording; const a4 = window; const a5 = navigator; const a6 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: CallRecording = x; let a1: VOICE_CALL = x; let a2: record = x; let a3: recording = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: CallRecording = x; let a1: VOICE_CALL = x; let a2: record = x; let a3: recording = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: CallRecording = x; let a1: VOICE_CALL = x; let a2: record = x; let a3: recording = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: CallRecording = x; let a1: VOICE_CALL = x; let a2: record = x; let a3: recording = x; let a4: window = x; let a5: navigator = x; let a6: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: CallRecording = x; var a1: VOICE_CALL = x; var a2: PHPickerViewController = x; var a3: record = x; var a4: recording = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CallRecording = x; var a1: VOICE_CALL = x; var a2: PHPickerViewController = x; var a3: record = x; var a4: recording = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PHPickerViewController", "var", "var", "var", "let", "true"),
            keywords("var a0: CallRecording = x; var a1: VOICE_CALL = x; var a2: PHPickerViewController = x; var a3: record = x; var a4: recording = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CallRecording = x; var a1: VOICE_CALL = x; var a2: PHPickerViewController = x; var a3: record = x; var a4: recording = x; var a5: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("MediaRecorder", "null", "AudioRecord", "null", "AudioManager", "null", "AudioSource", "null", "CAPTURE_AUDIO_OUTPUT", "null", "setAudioSource", "null", "startRecording", "null", "stopRecording", "null", "CallAudioState", "null", "InCallService", "null", "TelecomManager", "null", "CallScreeningService", "null", "CallRecording", "null", "CallRecorder", "null", "CallRecordingStartedEvent", "null", "CallRecordingStoppedEvent", "null", "CallRecordingReadyEvent", "null", "CallRecordingFailedEvent", "null", "isCallRecordingEnabled", "null", "VOICE_CALL", "null", "VOICE_COMMUNICATION", "null", "VOICE_UPLINK", "null", "VOICE_DOWNLINK", "null", "VOICE_RECOGNITION", "null", "VOICE_PERFORMANCE", "null", "REMOTE_SUBMIX", "null", "UNPROCESSED", "null", "CAMCORDER", "null", "RECORD_AUDIO", "null", "CAPTURE_AUDIO_HOTWORD", "null", "MODIFY_AUDIO_SETTINGS", "null", "MODIFY_AUDIO_ROUTING", "null", "MANAGE_ONGOING_CALLS", "null", "ANSWER_PHONE_CALLS", "null", "FOREGROUND_SERVICE_MICROPHONE", "null", "FOREGROUND_SERVICE_PHONE_CALL", "null", "MODE_IN_CALL", "null", "MODE_IN_COMMUNICATION", "null", "MODE_RINGTONE", "null", "MODE_CALL_SCREENING", "null", "MODE_CALL_REDIRECT", "null", "USAGE_VOICE_COMMUNICATION", "null", "USAGE_VOICE_COMMUNICATION_SIGNALLING", "null", "STREAM_VOICE_CALL", "null", "STREAM_BLUETOOTH_SCO", "null", "CHANNEL_IN_VOICE_UPLINK", "null", "CHANNEL_IN_VOICE_DNLINK", "null", "CHANNEL_IN_MONO", "null", "CHANNEL_IN_STEREO", "null", "AudioRecordingCallback", "null", "AudioRecordingMonitor", "null", "getActiveRecordingConfigurations", "null", "getActiveRecordingConfiguration", "null", "registerAudioRecordingCallback", "null", "unregisterAudioRecordingCallback", "null", "onRecordingConfigChanged", "null", "AudioPlaybackCaptureConfiguration", "null", "ALLOW_CAPTURE_BY_ALL", "null", "ALLOW_CAPTURE_BY_SYSTEM", "null", "ALLOW_CAPTURE_BY_NONE", "null", "getRecordingState", "null", "RECORDSTATE_RECORDING", "null", "RECORDSTATE_STOPPED", "null", "getMinBufferSize", "null", "OnRecordPositionUpdateListener", "null", "setAudioEncoder", "null", "setOutputFormat", "null", "setAudioChannels", "null", "setAudioSamplingRate", "null", "setAudioEncodingBitRate", "null", "isMicrophoneMute", "null", "setMicrophoneMute", "null", "isSpeakerphoneOn", "null", "setSpeakerphoneOn", "null", "startBluetoothSco", "null", "stopBluetoothSco", "null", "isBluetoothScoOn", "null", "setCommunicationDevice", "null", "clearCommunicationDevice", "null", "getAvailableCommunicationDevices", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("MediaRecorder a0 = null; AudioRecord a1 = null; AudioManager a2 = null; AudioSource a3 = null; CAPTURE_AUDIO_OUTPUT a4 = null; setAudioSource a5 = null; startRecording a6 = null; stopRecording a7 = null; CallAudioState a8 = null; InCallService a9 = null; TelecomManager a10 = null; CallScreeningService a11 = null; CallRecording a12 = null; CallRecorder a13 = null; CallRecordingStartedEvent a14 = null; CallRecordingStoppedEvent a15 = null; CallRecordingReadyEvent a16 = null; CallRecordingFailedEvent a17 = null; isCallRecordingEnabled a18 = null; VOICE_CALL a19 = null; VOICE_COMMUNICATION a20 = null; VOICE_UPLINK a21 = null; VOICE_DOWNLINK a22 = null; VOICE_RECOGNITION a23 = null; VOICE_PERFORMANCE a24 = null; REMOTE_SUBMIX a25 = null; UNPROCESSED a26 = null; CAMCORDER a27 = null; RECORD_AUDIO a28 = null; CAPTURE_AUDIO_HOTWORD a29 = null; MODIFY_AUDIO_SETTINGS a30 = null; MODIFY_AUDIO_ROUTING a31 = null; MANAGE_ONGOING_CALLS a32 = null; ANSWER_PHONE_CALLS a33 = null; FOREGROUND_SERVICE_MICROPHONE a34 = null; FOREGROUND_SERVICE_PHONE_CALL a35 = null; MODE_IN_CALL a36 = null; MODE_IN_COMMUNICATION a37 = null; MODE_RINGTONE a38 = null; MODE_CALL_SCREENING a39 = null; MODE_CALL_REDIRECT a40 = null; USAGE_VOICE_COMMUNICATION a41 = null; USAGE_VOICE_COMMUNICATION_SIGNALLING a42 = null; STREAM_VOICE_CALL a43 = null; STREAM_BLUETOOTH_SCO a44 = null; CHANNEL_IN_VOICE_UPLINK a45 = null; CHANNEL_IN_VOICE_DNLINK a46 = null; CHANNEL_IN_MONO a47 = null; CHANNEL_IN_STEREO a48 = null; AudioRecordingCallback a49 = null; AudioRecordingMonitor a50 = null; getActiveRecordingConfigurations a51 = null; getActiveRecordingConfiguration a52 = null; registerAudioRecordingCallback a53 = null; unregisterAudioRecordingCallback a54 = null; onRecordingConfigChanged a55 = null; AudioPlaybackCaptureConfiguration a56 = null; ALLOW_CAPTURE_BY_ALL a57 = null; ALLOW_CAPTURE_BY_SYSTEM a58 = null; ALLOW_CAPTURE_BY_NONE a59 = null; getRecordingState a60 = null; RECORDSTATE_RECORDING a61 = null; RECORDSTATE_STOPPED a62 = null; getMinBufferSize a63 = null; OnRecordPositionUpdateListener a64 = null; setAudioEncoder a65 = null; setOutputFormat a66 = null; setAudioChannels a67 = null; setAudioSamplingRate a68 = null; setAudioEncodingBitRate a69 = null; isMicrophoneMute a70 = null; setMicrophoneMute a71 = null; isSpeakerphoneOn a72 = null; setSpeakerphoneOn a73 = null; startBluetoothSco a74 = null; stopBluetoothSco a75 = null; isBluetoothScoOn a76 = null; setCommunicationDevice a77 = null; clearCommunicationDevice a78 = null; getAvailableCommunicationDevices a79 = null; record a80 = null; recording a81 = null; call a82 = null; voice a83 = null; uplink a84 = null; downlink a85 = null; android a86 = null; androidx a87 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaRecorder a0 = null; AudioRecord a1 = null; AudioManager a2 = null; AudioSource a3 = null; CAPTURE_AUDIO_OUTPUT a4 = null; setAudioSource a5 = null; startRecording a6 = null; stopRecording a7 = null; CallAudioState a8 = null; InCallService a9 = null; TelecomManager a10 = null; CallScreeningService a11 = null; CallRecording a12 = null; CallRecorder a13 = null; CallRecordingStartedEvent a14 = null; CallRecordingStoppedEvent a15 = null; CallRecordingReadyEvent a16 = null; CallRecordingFailedEvent a17 = null; isCallRecordingEnabled a18 = null; VOICE_CALL a19 = null; VOICE_COMMUNICATION a20 = null; VOICE_UPLINK a21 = null; VOICE_DOWNLINK a22 = null; VOICE_RECOGNITION a23 = null; VOICE_PERFORMANCE a24 = null; REMOTE_SUBMIX a25 = null; UNPROCESSED a26 = null; CAMCORDER a27 = null; RECORD_AUDIO a28 = null; CAPTURE_AUDIO_HOTWORD a29 = null; MODIFY_AUDIO_SETTINGS a30 = null; MODIFY_AUDIO_ROUTING a31 = null; MANAGE_ONGOING_CALLS a32 = null; ANSWER_PHONE_CALLS a33 = null; FOREGROUND_SERVICE_MICROPHONE a34 = null; FOREGROUND_SERVICE_PHONE_CALL a35 = null; MODE_IN_CALL a36 = null; MODE_IN_COMMUNICATION a37 = null; MODE_RINGTONE a38 = null; MODE_CALL_SCREENING a39 = null; MODE_CALL_REDIRECT a40 = null; USAGE_VOICE_COMMUNICATION a41 = null; USAGE_VOICE_COMMUNICATION_SIGNALLING a42 = null; STREAM_VOICE_CALL a43 = null; STREAM_BLUETOOTH_SCO a44 = null; CHANNEL_IN_VOICE_UPLINK a45 = null; CHANNEL_IN_VOICE_DNLINK a46 = null; CHANNEL_IN_MONO a47 = null; CHANNEL_IN_STEREO a48 = null; AudioRecordingCallback a49 = null; AudioRecordingMonitor a50 = null; getActiveRecordingConfigurations a51 = null; getActiveRecordingConfiguration a52 = null; registerAudioRecordingCallback a53 = null; unregisterAudioRecordingCallback a54 = null; onRecordingConfigChanged a55 = null; AudioPlaybackCaptureConfiguration a56 = null; ALLOW_CAPTURE_BY_ALL a57 = null; ALLOW_CAPTURE_BY_SYSTEM a58 = null; ALLOW_CAPTURE_BY_NONE a59 = null; getRecordingState a60 = null; RECORDSTATE_RECORDING a61 = null; RECORDSTATE_STOPPED a62 = null; getMinBufferSize a63 = null; OnRecordPositionUpdateListener a64 = null; setAudioEncoder a65 = null; setOutputFormat a66 = null; setAudioChannels a67 = null; setAudioSamplingRate a68 = null; setAudioEncodingBitRate a69 = null; isMicrophoneMute a70 = null; setMicrophoneMute a71 = null; isSpeakerphoneOn a72 = null; setSpeakerphoneOn a73 = null; startBluetoothSco a74 = null; stopBluetoothSco a75 = null; isBluetoothScoOn a76 = null; setCommunicationDevice a77 = null; clearCommunicationDevice a78 = null; getAvailableCommunicationDevices a79 = null; record a80 = null; recording a81 = null; call a82 = null; voice a83 = null; uplink a84 = null; downlink a85 = null; android a86 = null; androidx a87 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("CallRecordings a0 = null; RecordingState a1 = null; AudioCapturePolicy a2 = null; startCallRecording a3 = null; stopCallRecording a4 = null; setCallRecordingEnabled a5 = null; setMuted a6 = null; VoiceCall a7 = null; VoiceUplink a8 = null; VoiceDownlink a9 = null; CHANNEL_IN_VOICE_DOWNLINK a10 = null; ECHO_REFERENCE a11 = null; CAPTURE_TV_INPUT a12 = null; PREF_CALL_RECORDING a13 = null; showCallRecordButton a14 = null; startRecordingOnCallStart a15 = null; enableAutoStartRecording a16 = null; listRecordings a17 = null; MIC a18 = null; record a19 = null; recording a20 = null; call a21 = null; voice a22 = null; uplink a23 = null; downlink a24 = null; microphone a25 = null; speakerphone a26 = null; android a27 = null; androidx a28 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("CallRecordings a0 = null; RecordingState a1 = null; AudioCapturePolicy a2 = null; startCallRecording a3 = null; stopCallRecording a4 = null; setCallRecordingEnabled a5 = null; setMuted a6 = null; VoiceCall a7 = null; VoiceUplink a8 = null; VoiceDownlink a9 = null; CHANNEL_IN_VOICE_DOWNLINK a10 = null; ECHO_REFERENCE a11 = null; CAPTURE_TV_INPUT a12 = null; PREF_CALL_RECORDING a13 = null; showCallRecordButton a14 = null; startRecordingOnCallStart a15 = null; enableAutoStartRecording a16 = null; listRecordings a17 = null; MIC a18 = null; record a19 = null; recording a20 = null; call a21 = null; voice a22 = null; uplink a23 = null; downlink a24 = null; microphone a25 = null; speakerphone a26 = null; android a27 = null; androidx a28 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CallRecording *a0 = nil; VOICE_CALL *a1 = nil; PHPickerViewController *a2 = nil; record *a3 = nil; recording *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CallRecording *a0 = nil; VOICE_CALL *a1 = nil; PHPickerViewController *a2 = nil; record *a3 = nil; recording *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PHPickerViewController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CallRecording *a0 = nil; VOICE_CALL *a1 = nil; PHPickerViewController *a2 = nil; record *a3 = nil; recording *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CallRecording *a0 = nil; VOICE_CALL *a1 = nil; PHPickerViewController *a2 = nil; record *a3 = nil; recording *a4 = nil; foundation *a5 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun callrecord412DartCsHtmlPythonConfirm() {
        // v0.1.412 call recording audit: Dart ImagePicker dyes as before and CallRecording stays plain, C# FileOpenPicker dyes as before; HTML data-callrecording and recording dye as before, Python CallRecording stays plain and Tk dyes as before.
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
            keywords("var a0: CallRecording = x; var a1: VOICE_CALL = x; var a2: isCallRecordingEnabled = x; var a3: ImagePicker = x; var a4: record = x; var a5: recording = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CallRecording = x; var a1: VOICE_CALL = x; var a2: isCallRecordingEnabled = x; var a3: ImagePicker = x; var a4: record = x; var a5: recording = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "ImagePicker", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: CallRecording = x; var a1: VOICE_CALL = x; var a2: isCallRecordingEnabled = x; var a3: ImagePicker = x; var a4: record = x; var a5: recording = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CallRecording = x; var a1: VOICE_CALL = x; var a2: isCallRecordingEnabled = x; var a3: ImagePicker = x; var a4: record = x; var a5: recording = x; var a6: flutter = x; var a7: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "record", "null", "null", "null", "null", "bool", "true"),
            keywords("CallRecording a0 = null; VOICE_CALL a1 = null; RECORD_AUDIO a2 = null; FileOpenPicker a3 = null; record a4 = null; recording a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("CallRecording a0 = null; VOICE_CALL a1 = null; RECORD_AUDIO a2 = null; FileOpenPicker a3 = null; record a4 = null; recording a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "FileOpenPicker", "null", "record", "null", "null", "null", "null", "bool", "true"),
            keywords("CallRecording a0 = null; VOICE_CALL a1 = null; RECORD_AUDIO a2 = null; FileOpenPicker a3 = null; record a4 = null; recording a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("CallRecording a0 = null; VOICE_CALL a1 = null; RECORD_AUDIO a2 = null; FileOpenPicker a3 = null; record a4 = null; recording a5 = null; windows a6 = null; system a7 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-callrecording", "recording", "</div", "<script", "</script"),
            keywords("<div data-callrecording=\"secret\" recording=\"x\"></div><script>const a = record;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-callrecording=\"secret\" recording=\"x\"></div><script>const a = record;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-callrecording", "recording", "</div", "<script", "</script"),
            keywords("<div data-callrecording=\"secret\" recording=\"x\"></div><script>const a = record;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-callrecording=\"secret\" recording=\"x\"></div><script>const a = record;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = CallRecording\nb = VOICE_CALL\nc = record\nd = recording\ne = isCallRecordingEnabled\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CallRecording\nb = VOICE_CALL\nc = record\nd = recording\ne = isCallRecordingEnabled\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = CallRecording\nb = VOICE_CALL\nc = record\nd = recording\ne = isCallRecordingEnabled\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CallRecording\nb = VOICE_CALL\nc = record\nd = recording\ne = isCallRecordingEnabled\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: CallRecordScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: CallRecordScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 412\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 412\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 412\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 412\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = CallRecordScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CallRecordScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 412; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 412; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 412\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 412\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 412\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 412\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 412; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 412; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 412; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 412; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: CallRecordScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: CallRecordScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 412\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 412\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 412\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 412\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = CallRecordScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CallRecordScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 412; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 412; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 412\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 412\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 412\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 412\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 412; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 412; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 412; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 412; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("CallRecordScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("CallRecordScreen true", SyntaxLanguage.PLAIN)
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
            keywords("CallRecordScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("CallRecordScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
