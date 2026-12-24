package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageAudioDeepTest: audiodeep audit tests
 * in v0.1.456 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageAudioDeepTest {

    @Test
    fun audiodeep456KotlinJavaScala() {
        // v0.1.456 audiodeep audit: Kotlin getStreamVolume and STREAM_MUSIC, Java getStreamVolume, Scala getStreamVolume, AudioManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "AudioManager", "val", "AudioAttributes", "val", "AudioFocusRequest", "val", "AudioDeviceInfo", "val", "AudioDeviceCallback", "val", "AudioTrack", "val", "AudioRecord", "val", "getStreamVolume", "val", "adjustStreamVolume", "val", "adjustSuggestedStreamVolume", "val", "getStreamMaxVolume", "val", "getStreamMinVolume", "val", "isStreamMute", "val", "registerAudioDeviceCallback", "val", "unregisterAudioDeviceCallback", "val", "getDevicesForAttributes", "val", "isMusicActive", "val", "getRingerMode", "val", "setRingerMode", "val", "playSoundEffect", "val", "isVolumeFixed", "val", "getStreamVolumeDb", "val", "getLastAudibleStreamVolume", "val", "isWiredHeadsetOn", "val", "isBluetoothA2dpOn", "val", "isBluetoothScoAvailableOffCall", "val", "getMicrophones", "val", "MicrophoneInfo", "val", "getPlaybackConfigurations", "val", "registerAudioPlaybackCallback", "val", "unregisterAudioPlaybackCallback", "val", "STREAM_MUSIC", "val", "STREAM_RING", "val", "STREAM_ALARM", "val", "STREAM_NOTIFICATION", "val", "STREAM_SYSTEM", "val", "STREAM_DTMF", "val", "STREAM_ACCESSIBILITY", "val", "ADJUST_RAISE", "val", "ADJUST_LOWER", "val", "ADJUST_MUTE", "val", "ADJUST_UNMUTE", "val", "ADJUST_TOGGLE_MUTE", "val", "RINGER_MODE_SILENT", "val", "RINGER_MODE_VIBRATE", "val", "RINGER_MODE_NORMAL", "val", "MODE_NORMAL", "val", "FX_KEYPRESS_STANDARD", "val", "FX_KEYPRESS_SPACEBAR", "val", "FX_KEYPRESS_DELETE", "val", "FX_KEYPRESS_RETURN", "val", "PROPERTY_OUTPUT_SAMPLE_RATE", "val", "PROPERTY_OUTPUT_FRAMES_PER_BUFFER", "val", "AUDIOFOCUS_REQUEST_GRANTED", "val", "AUDIOFOCUS_REQUEST_FAILED", "val", "AUDIOFOCUS_REQUEST_DELAYED", "val", "AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK", "val", "AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE", "val", "OnAudioFocusChangeListener", "val", "TYPE_BUILTIN_SPEAKER", "val", "TYPE_BUILTIN_EARPIECE", "val", "TYPE_WIRED_HEADSET", "val", "TYPE_WIRED_HEADPHONES", "val", "TYPE_BLUETOOTH_SCO", "val", "TYPE_BLUETOOTH_A2DP", "val", "TYPE_USB_HEADSET", "val", "TYPE_HEARING_AID", "val", "USAGE_NOTIFICATION_RINGTONE", "val", "CONTENT_TYPE_SONIFICATION", "val", "FLAG_AUDIBILITY_ENFORCED", "val", "setLegacyStreamType", "val", "val", "val", "val", "true"),
            keywords("val a0: AudioManager = x; val a1: AudioAttributes = x; val a2: AudioFocusRequest = x; val a3: AudioDeviceInfo = x; val a4: AudioDeviceCallback = x; val a5: AudioTrack = x; val a6: AudioRecord = x; val a7: getStreamVolume = x; val a8: adjustStreamVolume = x; val a9: adjustSuggestedStreamVolume = x; val a10: getStreamMaxVolume = x; val a11: getStreamMinVolume = x; val a12: isStreamMute = x; val a13: registerAudioDeviceCallback = x; val a14: unregisterAudioDeviceCallback = x; val a15: getDevicesForAttributes = x; val a16: isMusicActive = x; val a17: getRingerMode = x; val a18: setRingerMode = x; val a19: playSoundEffect = x; val a20: isVolumeFixed = x; val a21: getStreamVolumeDb = x; val a22: getLastAudibleStreamVolume = x; val a23: isWiredHeadsetOn = x; val a24: isBluetoothA2dpOn = x; val a25: isBluetoothScoAvailableOffCall = x; val a26: getMicrophones = x; val a27: MicrophoneInfo = x; val a28: getPlaybackConfigurations = x; val a29: registerAudioPlaybackCallback = x; val a30: unregisterAudioPlaybackCallback = x; val a31: STREAM_MUSIC = x; val a32: STREAM_RING = x; val a33: STREAM_ALARM = x; val a34: STREAM_NOTIFICATION = x; val a35: STREAM_SYSTEM = x; val a36: STREAM_DTMF = x; val a37: STREAM_ACCESSIBILITY = x; val a38: ADJUST_RAISE = x; val a39: ADJUST_LOWER = x; val a40: ADJUST_MUTE = x; val a41: ADJUST_UNMUTE = x; val a42: ADJUST_TOGGLE_MUTE = x; val a43: RINGER_MODE_SILENT = x; val a44: RINGER_MODE_VIBRATE = x; val a45: RINGER_MODE_NORMAL = x; val a46: MODE_NORMAL = x; val a47: FX_KEYPRESS_STANDARD = x; val a48: FX_KEYPRESS_SPACEBAR = x; val a49: FX_KEYPRESS_DELETE = x; val a50: FX_KEYPRESS_RETURN = x; val a51: PROPERTY_OUTPUT_SAMPLE_RATE = x; val a52: PROPERTY_OUTPUT_FRAMES_PER_BUFFER = x; val a53: AUDIOFOCUS_REQUEST_GRANTED = x; val a54: AUDIOFOCUS_REQUEST_FAILED = x; val a55: AUDIOFOCUS_REQUEST_DELAYED = x; val a56: AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK = x; val a57: AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE = x; val a58: OnAudioFocusChangeListener = x; val a59: TYPE_BUILTIN_SPEAKER = x; val a60: TYPE_BUILTIN_EARPIECE = x; val a61: TYPE_WIRED_HEADSET = x; val a62: TYPE_WIRED_HEADPHONES = x; val a63: TYPE_BLUETOOTH_SCO = x; val a64: TYPE_BLUETOOTH_A2DP = x; val a65: TYPE_USB_HEADSET = x; val a66: TYPE_HEARING_AID = x; val a67: USAGE_NOTIFICATION_RINGTONE = x; val a68: CONTENT_TYPE_SONIFICATION = x; val a69: FLAG_AUDIBILITY_ENFORCED = x; val a70: setLegacyStreamType = x; val a71: audio = x; val a72: android = x; val a73: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AudioManager = x; val a1: AudioAttributes = x; val a2: AudioFocusRequest = x; val a3: AudioDeviceInfo = x; val a4: AudioDeviceCallback = x; val a5: AudioTrack = x; val a6: AudioRecord = x; val a7: getStreamVolume = x; val a8: adjustStreamVolume = x; val a9: adjustSuggestedStreamVolume = x; val a10: getStreamMaxVolume = x; val a11: getStreamMinVolume = x; val a12: isStreamMute = x; val a13: registerAudioDeviceCallback = x; val a14: unregisterAudioDeviceCallback = x; val a15: getDevicesForAttributes = x; val a16: isMusicActive = x; val a17: getRingerMode = x; val a18: setRingerMode = x; val a19: playSoundEffect = x; val a20: isVolumeFixed = x; val a21: getStreamVolumeDb = x; val a22: getLastAudibleStreamVolume = x; val a23: isWiredHeadsetOn = x; val a24: isBluetoothA2dpOn = x; val a25: isBluetoothScoAvailableOffCall = x; val a26: getMicrophones = x; val a27: MicrophoneInfo = x; val a28: getPlaybackConfigurations = x; val a29: registerAudioPlaybackCallback = x; val a30: unregisterAudioPlaybackCallback = x; val a31: STREAM_MUSIC = x; val a32: STREAM_RING = x; val a33: STREAM_ALARM = x; val a34: STREAM_NOTIFICATION = x; val a35: STREAM_SYSTEM = x; val a36: STREAM_DTMF = x; val a37: STREAM_ACCESSIBILITY = x; val a38: ADJUST_RAISE = x; val a39: ADJUST_LOWER = x; val a40: ADJUST_MUTE = x; val a41: ADJUST_UNMUTE = x; val a42: ADJUST_TOGGLE_MUTE = x; val a43: RINGER_MODE_SILENT = x; val a44: RINGER_MODE_VIBRATE = x; val a45: RINGER_MODE_NORMAL = x; val a46: MODE_NORMAL = x; val a47: FX_KEYPRESS_STANDARD = x; val a48: FX_KEYPRESS_SPACEBAR = x; val a49: FX_KEYPRESS_DELETE = x; val a50: FX_KEYPRESS_RETURN = x; val a51: PROPERTY_OUTPUT_SAMPLE_RATE = x; val a52: PROPERTY_OUTPUT_FRAMES_PER_BUFFER = x; val a53: AUDIOFOCUS_REQUEST_GRANTED = x; val a54: AUDIOFOCUS_REQUEST_FAILED = x; val a55: AUDIOFOCUS_REQUEST_DELAYED = x; val a56: AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK = x; val a57: AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE = x; val a58: OnAudioFocusChangeListener = x; val a59: TYPE_BUILTIN_SPEAKER = x; val a60: TYPE_BUILTIN_EARPIECE = x; val a61: TYPE_WIRED_HEADSET = x; val a62: TYPE_WIRED_HEADPHONES = x; val a63: TYPE_BLUETOOTH_SCO = x; val a64: TYPE_BLUETOOTH_A2DP = x; val a65: TYPE_USB_HEADSET = x; val a66: TYPE_HEARING_AID = x; val a67: USAGE_NOTIFICATION_RINGTONE = x; val a68: CONTENT_TYPE_SONIFICATION = x; val a69: FLAG_AUDIBILITY_ENFORCED = x; val a70: setLegacyStreamType = x; val a71: audio = x; val a72: android = x; val a73: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: audio = x; val a1: volume = x; val a2: speaker = x; val a3: microphone = x; val a4: sound = x; val a5: android = x; val a6: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: audio = x; val a1: volume = x; val a2: speaker = x; val a3: microphone = x; val a4: sound = x; val a5: android = x; val a6: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("AudioManager", "null", "AudioAttributes", "null", "AudioFocusRequest", "null", "AudioDeviceInfo", "null", "AudioDeviceCallback", "null", "AudioTrack", "null", "AudioRecord", "null", "getStreamVolume", "null", "adjustStreamVolume", "null", "adjustSuggestedStreamVolume", "null", "getStreamMaxVolume", "null", "getStreamMinVolume", "null", "isStreamMute", "null", "registerAudioDeviceCallback", "null", "unregisterAudioDeviceCallback", "null", "getDevicesForAttributes", "null", "isMusicActive", "null", "getRingerMode", "null", "setRingerMode", "null", "playSoundEffect", "null", "isVolumeFixed", "null", "getStreamVolumeDb", "null", "getLastAudibleStreamVolume", "null", "isWiredHeadsetOn", "null", "isBluetoothA2dpOn", "null", "isBluetoothScoAvailableOffCall", "null", "getMicrophones", "null", "MicrophoneInfo", "null", "getPlaybackConfigurations", "null", "registerAudioPlaybackCallback", "null", "unregisterAudioPlaybackCallback", "null", "STREAM_MUSIC", "null", "STREAM_RING", "null", "STREAM_ALARM", "null", "STREAM_NOTIFICATION", "null", "STREAM_SYSTEM", "null", "STREAM_DTMF", "null", "STREAM_ACCESSIBILITY", "null", "ADJUST_RAISE", "null", "ADJUST_LOWER", "null", "ADJUST_MUTE", "null", "ADJUST_UNMUTE", "null", "ADJUST_TOGGLE_MUTE", "null", "RINGER_MODE_SILENT", "null", "RINGER_MODE_VIBRATE", "null", "RINGER_MODE_NORMAL", "null", "MODE_NORMAL", "null", "FX_KEYPRESS_STANDARD", "null", "FX_KEYPRESS_SPACEBAR", "null", "FX_KEYPRESS_DELETE", "null", "FX_KEYPRESS_RETURN", "null", "PROPERTY_OUTPUT_SAMPLE_RATE", "null", "PROPERTY_OUTPUT_FRAMES_PER_BUFFER", "null", "AUDIOFOCUS_REQUEST_GRANTED", "null", "AUDIOFOCUS_REQUEST_FAILED", "null", "AUDIOFOCUS_REQUEST_DELAYED", "null", "AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK", "null", "AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE", "null", "OnAudioFocusChangeListener", "null", "TYPE_BUILTIN_SPEAKER", "null", "TYPE_BUILTIN_EARPIECE", "null", "TYPE_WIRED_HEADSET", "null", "TYPE_WIRED_HEADPHONES", "null", "TYPE_BLUETOOTH_SCO", "null", "TYPE_BLUETOOTH_A2DP", "null", "TYPE_USB_HEADSET", "null", "TYPE_HEARING_AID", "null", "USAGE_NOTIFICATION_RINGTONE", "null", "CONTENT_TYPE_SONIFICATION", "null", "FLAG_AUDIBILITY_ENFORCED", "null", "setLegacyStreamType", "null", "null", "null", "null", "boolean", "true"),
            keywords("AudioManager a0 = null; AudioAttributes a1 = null; AudioFocusRequest a2 = null; AudioDeviceInfo a3 = null; AudioDeviceCallback a4 = null; AudioTrack a5 = null; AudioRecord a6 = null; getStreamVolume a7 = null; adjustStreamVolume a8 = null; adjustSuggestedStreamVolume a9 = null; getStreamMaxVolume a10 = null; getStreamMinVolume a11 = null; isStreamMute a12 = null; registerAudioDeviceCallback a13 = null; unregisterAudioDeviceCallback a14 = null; getDevicesForAttributes a15 = null; isMusicActive a16 = null; getRingerMode a17 = null; setRingerMode a18 = null; playSoundEffect a19 = null; isVolumeFixed a20 = null; getStreamVolumeDb a21 = null; getLastAudibleStreamVolume a22 = null; isWiredHeadsetOn a23 = null; isBluetoothA2dpOn a24 = null; isBluetoothScoAvailableOffCall a25 = null; getMicrophones a26 = null; MicrophoneInfo a27 = null; getPlaybackConfigurations a28 = null; registerAudioPlaybackCallback a29 = null; unregisterAudioPlaybackCallback a30 = null; STREAM_MUSIC a31 = null; STREAM_RING a32 = null; STREAM_ALARM a33 = null; STREAM_NOTIFICATION a34 = null; STREAM_SYSTEM a35 = null; STREAM_DTMF a36 = null; STREAM_ACCESSIBILITY a37 = null; ADJUST_RAISE a38 = null; ADJUST_LOWER a39 = null; ADJUST_MUTE a40 = null; ADJUST_UNMUTE a41 = null; ADJUST_TOGGLE_MUTE a42 = null; RINGER_MODE_SILENT a43 = null; RINGER_MODE_VIBRATE a44 = null; RINGER_MODE_NORMAL a45 = null; MODE_NORMAL a46 = null; FX_KEYPRESS_STANDARD a47 = null; FX_KEYPRESS_SPACEBAR a48 = null; FX_KEYPRESS_DELETE a49 = null; FX_KEYPRESS_RETURN a50 = null; PROPERTY_OUTPUT_SAMPLE_RATE a51 = null; PROPERTY_OUTPUT_FRAMES_PER_BUFFER a52 = null; AUDIOFOCUS_REQUEST_GRANTED a53 = null; AUDIOFOCUS_REQUEST_FAILED a54 = null; AUDIOFOCUS_REQUEST_DELAYED a55 = null; AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK a56 = null; AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE a57 = null; OnAudioFocusChangeListener a58 = null; TYPE_BUILTIN_SPEAKER a59 = null; TYPE_BUILTIN_EARPIECE a60 = null; TYPE_WIRED_HEADSET a61 = null; TYPE_WIRED_HEADPHONES a62 = null; TYPE_BLUETOOTH_SCO a63 = null; TYPE_BLUETOOTH_A2DP a64 = null; TYPE_USB_HEADSET a65 = null; TYPE_HEARING_AID a66 = null; USAGE_NOTIFICATION_RINGTONE a67 = null; CONTENT_TYPE_SONIFICATION a68 = null; FLAG_AUDIBILITY_ENFORCED a69 = null; setLegacyStreamType a70 = null; audio a71 = null; android a72 = null; androidx a73 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("AudioManager a0 = null; AudioAttributes a1 = null; AudioFocusRequest a2 = null; AudioDeviceInfo a3 = null; AudioDeviceCallback a4 = null; AudioTrack a5 = null; AudioRecord a6 = null; getStreamVolume a7 = null; adjustStreamVolume a8 = null; adjustSuggestedStreamVolume a9 = null; getStreamMaxVolume a10 = null; getStreamMinVolume a11 = null; isStreamMute a12 = null; registerAudioDeviceCallback a13 = null; unregisterAudioDeviceCallback a14 = null; getDevicesForAttributes a15 = null; isMusicActive a16 = null; getRingerMode a17 = null; setRingerMode a18 = null; playSoundEffect a19 = null; isVolumeFixed a20 = null; getStreamVolumeDb a21 = null; getLastAudibleStreamVolume a22 = null; isWiredHeadsetOn a23 = null; isBluetoothA2dpOn a24 = null; isBluetoothScoAvailableOffCall a25 = null; getMicrophones a26 = null; MicrophoneInfo a27 = null; getPlaybackConfigurations a28 = null; registerAudioPlaybackCallback a29 = null; unregisterAudioPlaybackCallback a30 = null; STREAM_MUSIC a31 = null; STREAM_RING a32 = null; STREAM_ALARM a33 = null; STREAM_NOTIFICATION a34 = null; STREAM_SYSTEM a35 = null; STREAM_DTMF a36 = null; STREAM_ACCESSIBILITY a37 = null; ADJUST_RAISE a38 = null; ADJUST_LOWER a39 = null; ADJUST_MUTE a40 = null; ADJUST_UNMUTE a41 = null; ADJUST_TOGGLE_MUTE a42 = null; RINGER_MODE_SILENT a43 = null; RINGER_MODE_VIBRATE a44 = null; RINGER_MODE_NORMAL a45 = null; MODE_NORMAL a46 = null; FX_KEYPRESS_STANDARD a47 = null; FX_KEYPRESS_SPACEBAR a48 = null; FX_KEYPRESS_DELETE a49 = null; FX_KEYPRESS_RETURN a50 = null; PROPERTY_OUTPUT_SAMPLE_RATE a51 = null; PROPERTY_OUTPUT_FRAMES_PER_BUFFER a52 = null; AUDIOFOCUS_REQUEST_GRANTED a53 = null; AUDIOFOCUS_REQUEST_FAILED a54 = null; AUDIOFOCUS_REQUEST_DELAYED a55 = null; AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK a56 = null; AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE a57 = null; OnAudioFocusChangeListener a58 = null; TYPE_BUILTIN_SPEAKER a59 = null; TYPE_BUILTIN_EARPIECE a60 = null; TYPE_WIRED_HEADSET a61 = null; TYPE_WIRED_HEADPHONES a62 = null; TYPE_BLUETOOTH_SCO a63 = null; TYPE_BLUETOOTH_A2DP a64 = null; TYPE_USB_HEADSET a65 = null; TYPE_HEARING_AID a66 = null; USAGE_NOTIFICATION_RINGTONE a67 = null; CONTENT_TYPE_SONIFICATION a68 = null; FLAG_AUDIBILITY_ENFORCED a69 = null; setLegacyStreamType a70 = null; audio a71 = null; android a72 = null; androidx a73 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("audio a0 = null; volume a1 = null; speaker a2 = null; microphone a3 = null; sound a4 = null; android a5 = null; androidx a6 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("audio a0 = null; volume a1 = null; speaker a2 = null; microphone a3 = null; sound a4 = null; android a5 = null; androidx a6 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "AudioManager", "null", "val", "AudioAttributes", "null", "val", "AudioFocusRequest", "null", "val", "AudioDeviceInfo", "null", "val", "AudioDeviceCallback", "null", "val", "AudioTrack", "null", "val", "AudioRecord", "null", "val", "getStreamVolume", "null", "val", "adjustStreamVolume", "null", "val", "adjustSuggestedStreamVolume", "null", "val", "getStreamMaxVolume", "null", "val", "getStreamMinVolume", "null", "val", "isStreamMute", "null", "val", "registerAudioDeviceCallback", "null", "val", "unregisterAudioDeviceCallback", "null", "val", "getDevicesForAttributes", "null", "val", "isMusicActive", "null", "val", "getRingerMode", "null", "val", "setRingerMode", "null", "val", "playSoundEffect", "null", "val", "isVolumeFixed", "null", "val", "getStreamVolumeDb", "null", "val", "getLastAudibleStreamVolume", "null", "val", "isWiredHeadsetOn", "null", "val", "isBluetoothA2dpOn", "null", "val", "isBluetoothScoAvailableOffCall", "null", "val", "getMicrophones", "null", "val", "MicrophoneInfo", "null", "val", "getPlaybackConfigurations", "null", "val", "registerAudioPlaybackCallback", "null", "val", "unregisterAudioPlaybackCallback", "null", "val", "STREAM_MUSIC", "null", "val", "STREAM_RING", "null", "val", "STREAM_ALARM", "null", "val", "STREAM_NOTIFICATION", "null", "val", "STREAM_SYSTEM", "null", "val", "STREAM_DTMF", "null", "val", "STREAM_ACCESSIBILITY", "null", "val", "ADJUST_RAISE", "null", "val", "ADJUST_LOWER", "null", "val", "ADJUST_MUTE", "null", "val", "ADJUST_UNMUTE", "null", "val", "ADJUST_TOGGLE_MUTE", "null", "val", "RINGER_MODE_SILENT", "null", "val", "RINGER_MODE_VIBRATE", "null", "val", "RINGER_MODE_NORMAL", "null", "val", "MODE_NORMAL", "null", "val", "FX_KEYPRESS_STANDARD", "null", "val", "FX_KEYPRESS_SPACEBAR", "null", "val", "FX_KEYPRESS_DELETE", "null", "val", "FX_KEYPRESS_RETURN", "null", "val", "PROPERTY_OUTPUT_SAMPLE_RATE", "null", "val", "PROPERTY_OUTPUT_FRAMES_PER_BUFFER", "null", "val", "AUDIOFOCUS_REQUEST_GRANTED", "null", "val", "AUDIOFOCUS_REQUEST_FAILED", "null", "val", "AUDIOFOCUS_REQUEST_DELAYED", "null", "val", "AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK", "null", "val", "AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE", "null", "val", "OnAudioFocusChangeListener", "null", "val", "TYPE_BUILTIN_SPEAKER", "null", "val", "TYPE_BUILTIN_EARPIECE", "null", "val", "TYPE_WIRED_HEADSET", "null", "val", "TYPE_WIRED_HEADPHONES", "null", "val", "TYPE_BLUETOOTH_SCO", "null", "val", "TYPE_BLUETOOTH_A2DP", "null", "val", "TYPE_USB_HEADSET", "null", "val", "TYPE_HEARING_AID", "null", "val", "USAGE_NOTIFICATION_RINGTONE", "null", "val", "CONTENT_TYPE_SONIFICATION", "null", "val", "FLAG_AUDIBILITY_ENFORCED", "null", "val", "setLegacyStreamType", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: AudioManager = null; val a1: AudioAttributes = null; val a2: AudioFocusRequest = null; val a3: AudioDeviceInfo = null; val a4: AudioDeviceCallback = null; val a5: AudioTrack = null; val a6: AudioRecord = null; val a7: getStreamVolume = null; val a8: adjustStreamVolume = null; val a9: adjustSuggestedStreamVolume = null; val a10: getStreamMaxVolume = null; val a11: getStreamMinVolume = null; val a12: isStreamMute = null; val a13: registerAudioDeviceCallback = null; val a14: unregisterAudioDeviceCallback = null; val a15: getDevicesForAttributes = null; val a16: isMusicActive = null; val a17: getRingerMode = null; val a18: setRingerMode = null; val a19: playSoundEffect = null; val a20: isVolumeFixed = null; val a21: getStreamVolumeDb = null; val a22: getLastAudibleStreamVolume = null; val a23: isWiredHeadsetOn = null; val a24: isBluetoothA2dpOn = null; val a25: isBluetoothScoAvailableOffCall = null; val a26: getMicrophones = null; val a27: MicrophoneInfo = null; val a28: getPlaybackConfigurations = null; val a29: registerAudioPlaybackCallback = null; val a30: unregisterAudioPlaybackCallback = null; val a31: STREAM_MUSIC = null; val a32: STREAM_RING = null; val a33: STREAM_ALARM = null; val a34: STREAM_NOTIFICATION = null; val a35: STREAM_SYSTEM = null; val a36: STREAM_DTMF = null; val a37: STREAM_ACCESSIBILITY = null; val a38: ADJUST_RAISE = null; val a39: ADJUST_LOWER = null; val a40: ADJUST_MUTE = null; val a41: ADJUST_UNMUTE = null; val a42: ADJUST_TOGGLE_MUTE = null; val a43: RINGER_MODE_SILENT = null; val a44: RINGER_MODE_VIBRATE = null; val a45: RINGER_MODE_NORMAL = null; val a46: MODE_NORMAL = null; val a47: FX_KEYPRESS_STANDARD = null; val a48: FX_KEYPRESS_SPACEBAR = null; val a49: FX_KEYPRESS_DELETE = null; val a50: FX_KEYPRESS_RETURN = null; val a51: PROPERTY_OUTPUT_SAMPLE_RATE = null; val a52: PROPERTY_OUTPUT_FRAMES_PER_BUFFER = null; val a53: AUDIOFOCUS_REQUEST_GRANTED = null; val a54: AUDIOFOCUS_REQUEST_FAILED = null; val a55: AUDIOFOCUS_REQUEST_DELAYED = null; val a56: AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK = null; val a57: AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE = null; val a58: OnAudioFocusChangeListener = null; val a59: TYPE_BUILTIN_SPEAKER = null; val a60: TYPE_BUILTIN_EARPIECE = null; val a61: TYPE_WIRED_HEADSET = null; val a62: TYPE_WIRED_HEADPHONES = null; val a63: TYPE_BLUETOOTH_SCO = null; val a64: TYPE_BLUETOOTH_A2DP = null; val a65: TYPE_USB_HEADSET = null; val a66: TYPE_HEARING_AID = null; val a67: USAGE_NOTIFICATION_RINGTONE = null; val a68: CONTENT_TYPE_SONIFICATION = null; val a69: FLAG_AUDIBILITY_ENFORCED = null; val a70: setLegacyStreamType = null; val a71: audio = null; val a72: android = null; val a73: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AudioManager = null; val a1: AudioAttributes = null; val a2: AudioFocusRequest = null; val a3: AudioDeviceInfo = null; val a4: AudioDeviceCallback = null; val a5: AudioTrack = null; val a6: AudioRecord = null; val a7: getStreamVolume = null; val a8: adjustStreamVolume = null; val a9: adjustSuggestedStreamVolume = null; val a10: getStreamMaxVolume = null; val a11: getStreamMinVolume = null; val a12: isStreamMute = null; val a13: registerAudioDeviceCallback = null; val a14: unregisterAudioDeviceCallback = null; val a15: getDevicesForAttributes = null; val a16: isMusicActive = null; val a17: getRingerMode = null; val a18: setRingerMode = null; val a19: playSoundEffect = null; val a20: isVolumeFixed = null; val a21: getStreamVolumeDb = null; val a22: getLastAudibleStreamVolume = null; val a23: isWiredHeadsetOn = null; val a24: isBluetoothA2dpOn = null; val a25: isBluetoothScoAvailableOffCall = null; val a26: getMicrophones = null; val a27: MicrophoneInfo = null; val a28: getPlaybackConfigurations = null; val a29: registerAudioPlaybackCallback = null; val a30: unregisterAudioPlaybackCallback = null; val a31: STREAM_MUSIC = null; val a32: STREAM_RING = null; val a33: STREAM_ALARM = null; val a34: STREAM_NOTIFICATION = null; val a35: STREAM_SYSTEM = null; val a36: STREAM_DTMF = null; val a37: STREAM_ACCESSIBILITY = null; val a38: ADJUST_RAISE = null; val a39: ADJUST_LOWER = null; val a40: ADJUST_MUTE = null; val a41: ADJUST_UNMUTE = null; val a42: ADJUST_TOGGLE_MUTE = null; val a43: RINGER_MODE_SILENT = null; val a44: RINGER_MODE_VIBRATE = null; val a45: RINGER_MODE_NORMAL = null; val a46: MODE_NORMAL = null; val a47: FX_KEYPRESS_STANDARD = null; val a48: FX_KEYPRESS_SPACEBAR = null; val a49: FX_KEYPRESS_DELETE = null; val a50: FX_KEYPRESS_RETURN = null; val a51: PROPERTY_OUTPUT_SAMPLE_RATE = null; val a52: PROPERTY_OUTPUT_FRAMES_PER_BUFFER = null; val a53: AUDIOFOCUS_REQUEST_GRANTED = null; val a54: AUDIOFOCUS_REQUEST_FAILED = null; val a55: AUDIOFOCUS_REQUEST_DELAYED = null; val a56: AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK = null; val a57: AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE = null; val a58: OnAudioFocusChangeListener = null; val a59: TYPE_BUILTIN_SPEAKER = null; val a60: TYPE_BUILTIN_EARPIECE = null; val a61: TYPE_WIRED_HEADSET = null; val a62: TYPE_WIRED_HEADPHONES = null; val a63: TYPE_BLUETOOTH_SCO = null; val a64: TYPE_BLUETOOTH_A2DP = null; val a65: TYPE_USB_HEADSET = null; val a66: TYPE_HEARING_AID = null; val a67: USAGE_NOTIFICATION_RINGTONE = null; val a68: CONTENT_TYPE_SONIFICATION = null; val a69: FLAG_AUDIBILITY_ENFORCED = null; val a70: setLegacyStreamType = null; val a71: audio = null; val a72: android = null; val a73: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: audio = null; val a1: volume = null; val a2: speaker = null; val a3: microphone = null; val a4: sound = null; val a5: android = null; val a6: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: audio = null; val a1: volume = null; val a2: speaker = null; val a3: microphone = null; val a4: sound = null; val a5: android = null; val a6: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun audiodeep456JsSwiftGroovyObjc() {
        // v0.1.456 audiodeep audit: JS AudioContext and window dye as before, Swift AVAudioSession dyes as before, Groovy getStreamVolume dyes, ObjC AVAudioSession dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "AudioContext", "const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = AudioContext; const a1 = audio; const a2 = navigator; const a3 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = AudioContext; const a1 = audio; const a2 = navigator; const a3 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "AudioContext", "const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = AudioContext; const a1 = audio; const a2 = navigator; const a3 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = AudioContext; const a1 = audio; const a2 = navigator; const a3 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "AudioContext", "let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: AudioContext = x; let a1: audio = x; let a2: navigator = x; let a3: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: AudioContext = x; let a1: audio = x; let a2: navigator = x; let a3: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "AudioContext", "let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: AudioContext = x; let a1: audio = x; let a2: navigator = x; let a3: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: AudioContext = x; let a1: audio = x; let a2: navigator = x; let a3: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "AVAudioSession", "var", "var", "let", "true"),
            keywords("var a0: AVAudioSession = x; var a1: foundation = x; var a2: audio = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AVAudioSession = x; var a1: foundation = x; var a2: audio = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "AVAudioSession", "var", "var", "let", "true"),
            keywords("var a0: AVAudioSession = x; var a1: foundation = x; var a2: audio = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AVAudioSession = x; var a1: foundation = x; var a2: audio = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("AudioManager", "null", "AudioAttributes", "null", "AudioFocusRequest", "null", "AudioDeviceInfo", "null", "AudioDeviceCallback", "null", "AudioTrack", "null", "AudioRecord", "null", "getStreamVolume", "null", "adjustStreamVolume", "null", "adjustSuggestedStreamVolume", "null", "getStreamMaxVolume", "null", "getStreamMinVolume", "null", "isStreamMute", "null", "registerAudioDeviceCallback", "null", "unregisterAudioDeviceCallback", "null", "getDevicesForAttributes", "null", "isMusicActive", "null", "getRingerMode", "null", "setRingerMode", "null", "playSoundEffect", "null", "isVolumeFixed", "null", "getStreamVolumeDb", "null", "getLastAudibleStreamVolume", "null", "isWiredHeadsetOn", "null", "isBluetoothA2dpOn", "null", "isBluetoothScoAvailableOffCall", "null", "getMicrophones", "null", "MicrophoneInfo", "null", "getPlaybackConfigurations", "null", "registerAudioPlaybackCallback", "null", "unregisterAudioPlaybackCallback", "null", "STREAM_MUSIC", "null", "STREAM_RING", "null", "STREAM_ALARM", "null", "STREAM_NOTIFICATION", "null", "STREAM_SYSTEM", "null", "STREAM_DTMF", "null", "STREAM_ACCESSIBILITY", "null", "ADJUST_RAISE", "null", "ADJUST_LOWER", "null", "ADJUST_MUTE", "null", "ADJUST_UNMUTE", "null", "ADJUST_TOGGLE_MUTE", "null", "RINGER_MODE_SILENT", "null", "RINGER_MODE_VIBRATE", "null", "RINGER_MODE_NORMAL", "null", "MODE_NORMAL", "null", "FX_KEYPRESS_STANDARD", "null", "FX_KEYPRESS_SPACEBAR", "null", "FX_KEYPRESS_DELETE", "null", "FX_KEYPRESS_RETURN", "null", "PROPERTY_OUTPUT_SAMPLE_RATE", "null", "PROPERTY_OUTPUT_FRAMES_PER_BUFFER", "null", "AUDIOFOCUS_REQUEST_GRANTED", "null", "AUDIOFOCUS_REQUEST_FAILED", "null", "AUDIOFOCUS_REQUEST_DELAYED", "null", "AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK", "null", "AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE", "null", "OnAudioFocusChangeListener", "null", "TYPE_BUILTIN_SPEAKER", "null", "TYPE_BUILTIN_EARPIECE", "null", "TYPE_WIRED_HEADSET", "null", "TYPE_WIRED_HEADPHONES", "null", "TYPE_BLUETOOTH_SCO", "null", "TYPE_BLUETOOTH_A2DP", "null", "TYPE_USB_HEADSET", "null", "TYPE_HEARING_AID", "null", "USAGE_NOTIFICATION_RINGTONE", "null", "CONTENT_TYPE_SONIFICATION", "null", "FLAG_AUDIBILITY_ENFORCED", "null", "setLegacyStreamType", "null", "null", "null", "null", "def", "true"),
            keywords("AudioManager a0 = null; AudioAttributes a1 = null; AudioFocusRequest a2 = null; AudioDeviceInfo a3 = null; AudioDeviceCallback a4 = null; AudioTrack a5 = null; AudioRecord a6 = null; getStreamVolume a7 = null; adjustStreamVolume a8 = null; adjustSuggestedStreamVolume a9 = null; getStreamMaxVolume a10 = null; getStreamMinVolume a11 = null; isStreamMute a12 = null; registerAudioDeviceCallback a13 = null; unregisterAudioDeviceCallback a14 = null; getDevicesForAttributes a15 = null; isMusicActive a16 = null; getRingerMode a17 = null; setRingerMode a18 = null; playSoundEffect a19 = null; isVolumeFixed a20 = null; getStreamVolumeDb a21 = null; getLastAudibleStreamVolume a22 = null; isWiredHeadsetOn a23 = null; isBluetoothA2dpOn a24 = null; isBluetoothScoAvailableOffCall a25 = null; getMicrophones a26 = null; MicrophoneInfo a27 = null; getPlaybackConfigurations a28 = null; registerAudioPlaybackCallback a29 = null; unregisterAudioPlaybackCallback a30 = null; STREAM_MUSIC a31 = null; STREAM_RING a32 = null; STREAM_ALARM a33 = null; STREAM_NOTIFICATION a34 = null; STREAM_SYSTEM a35 = null; STREAM_DTMF a36 = null; STREAM_ACCESSIBILITY a37 = null; ADJUST_RAISE a38 = null; ADJUST_LOWER a39 = null; ADJUST_MUTE a40 = null; ADJUST_UNMUTE a41 = null; ADJUST_TOGGLE_MUTE a42 = null; RINGER_MODE_SILENT a43 = null; RINGER_MODE_VIBRATE a44 = null; RINGER_MODE_NORMAL a45 = null; MODE_NORMAL a46 = null; FX_KEYPRESS_STANDARD a47 = null; FX_KEYPRESS_SPACEBAR a48 = null; FX_KEYPRESS_DELETE a49 = null; FX_KEYPRESS_RETURN a50 = null; PROPERTY_OUTPUT_SAMPLE_RATE a51 = null; PROPERTY_OUTPUT_FRAMES_PER_BUFFER a52 = null; AUDIOFOCUS_REQUEST_GRANTED a53 = null; AUDIOFOCUS_REQUEST_FAILED a54 = null; AUDIOFOCUS_REQUEST_DELAYED a55 = null; AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK a56 = null; AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE a57 = null; OnAudioFocusChangeListener a58 = null; TYPE_BUILTIN_SPEAKER a59 = null; TYPE_BUILTIN_EARPIECE a60 = null; TYPE_WIRED_HEADSET a61 = null; TYPE_WIRED_HEADPHONES a62 = null; TYPE_BLUETOOTH_SCO a63 = null; TYPE_BLUETOOTH_A2DP a64 = null; TYPE_USB_HEADSET a65 = null; TYPE_HEARING_AID a66 = null; USAGE_NOTIFICATION_RINGTONE a67 = null; CONTENT_TYPE_SONIFICATION a68 = null; FLAG_AUDIBILITY_ENFORCED a69 = null; setLegacyStreamType a70 = null; audio a71 = null; android a72 = null; androidx a73 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("AudioManager a0 = null; AudioAttributes a1 = null; AudioFocusRequest a2 = null; AudioDeviceInfo a3 = null; AudioDeviceCallback a4 = null; AudioTrack a5 = null; AudioRecord a6 = null; getStreamVolume a7 = null; adjustStreamVolume a8 = null; adjustSuggestedStreamVolume a9 = null; getStreamMaxVolume a10 = null; getStreamMinVolume a11 = null; isStreamMute a12 = null; registerAudioDeviceCallback a13 = null; unregisterAudioDeviceCallback a14 = null; getDevicesForAttributes a15 = null; isMusicActive a16 = null; getRingerMode a17 = null; setRingerMode a18 = null; playSoundEffect a19 = null; isVolumeFixed a20 = null; getStreamVolumeDb a21 = null; getLastAudibleStreamVolume a22 = null; isWiredHeadsetOn a23 = null; isBluetoothA2dpOn a24 = null; isBluetoothScoAvailableOffCall a25 = null; getMicrophones a26 = null; MicrophoneInfo a27 = null; getPlaybackConfigurations a28 = null; registerAudioPlaybackCallback a29 = null; unregisterAudioPlaybackCallback a30 = null; STREAM_MUSIC a31 = null; STREAM_RING a32 = null; STREAM_ALARM a33 = null; STREAM_NOTIFICATION a34 = null; STREAM_SYSTEM a35 = null; STREAM_DTMF a36 = null; STREAM_ACCESSIBILITY a37 = null; ADJUST_RAISE a38 = null; ADJUST_LOWER a39 = null; ADJUST_MUTE a40 = null; ADJUST_UNMUTE a41 = null; ADJUST_TOGGLE_MUTE a42 = null; RINGER_MODE_SILENT a43 = null; RINGER_MODE_VIBRATE a44 = null; RINGER_MODE_NORMAL a45 = null; MODE_NORMAL a46 = null; FX_KEYPRESS_STANDARD a47 = null; FX_KEYPRESS_SPACEBAR a48 = null; FX_KEYPRESS_DELETE a49 = null; FX_KEYPRESS_RETURN a50 = null; PROPERTY_OUTPUT_SAMPLE_RATE a51 = null; PROPERTY_OUTPUT_FRAMES_PER_BUFFER a52 = null; AUDIOFOCUS_REQUEST_GRANTED a53 = null; AUDIOFOCUS_REQUEST_FAILED a54 = null; AUDIOFOCUS_REQUEST_DELAYED a55 = null; AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK a56 = null; AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE a57 = null; OnAudioFocusChangeListener a58 = null; TYPE_BUILTIN_SPEAKER a59 = null; TYPE_BUILTIN_EARPIECE a60 = null; TYPE_WIRED_HEADSET a61 = null; TYPE_WIRED_HEADPHONES a62 = null; TYPE_BLUETOOTH_SCO a63 = null; TYPE_BLUETOOTH_A2DP a64 = null; TYPE_USB_HEADSET a65 = null; TYPE_HEARING_AID a66 = null; USAGE_NOTIFICATION_RINGTONE a67 = null; CONTENT_TYPE_SONIFICATION a68 = null; FLAG_AUDIBILITY_ENFORCED a69 = null; setLegacyStreamType a70 = null; audio a71 = null; android a72 = null; androidx a73 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("audio a0 = null; volume a1 = null; speaker a2 = null; microphone a3 = null; sound a4 = null; android a5 = null; androidx a6 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("audio a0 = null; volume a1 = null; speaker a2 = null; microphone a3 = null; sound a4 = null; android a5 = null; androidx a6 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("AVAudioSession", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("AVAudioSession *a0 = nil; foundation *a1 = nil; audio *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("AVAudioSession *a0 = nil; foundation *a1 = nil; audio *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("AVAudioSession", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("AVAudioSession *a0 = nil; foundation *a1 = nil; audio *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("AVAudioSession *a0 = nil; foundation *a1 = nil; audio *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun audiodeep456DartCsHtmlPythonConfirm() {
        // v0.1.456 audiodeep audit: Dart AudioPlayer dyes as before, C# SoundPlayer dyes as before; HTML data-audio dyes as before, Python audio stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "AudioPlayer", "var", "var", "var", "var", "true"),
            keywords("var a0: AudioPlayer = x; var a1: audio = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AudioPlayer = x; var a1: audio = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "AudioPlayer", "var", "var", "var", "var", "true"),
            keywords("var a0: AudioPlayer = x; var a1: audio = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AudioPlayer = x; var a1: audio = x; var a2: flutter = x; var a3: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("SoundPlayer", "null", "null", "null", "null", "bool", "true"),
            keywords("SoundPlayer a0 = null; windows a1 = null; system a2 = null; audio a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("SoundPlayer a0 = null; windows a1 = null; system a2 = null; audio a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("SoundPlayer", "null", "null", "null", "null", "bool", "true"),
            keywords("SoundPlayer a0 = null; windows a1 = null; system a2 = null; audio a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("SoundPlayer a0 = null; windows a1 = null; system a2 = null; audio a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-audio", "job", "</div", "<script", "</script"),
            keywords("<div data-audio=\"secret\" job=\"x\"></div><script>const a = audio;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-audio=\"secret\" job=\"x\"></div><script>const a = audio;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-audio", "job", "</div", "<script", "</script"),
            keywords("<div data-audio=\"secret\" job=\"x\"></div><script>const a = audio;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-audio=\"secret\" job=\"x\"></div><script>const a = audio;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = AudioManager\nb = audio\nc = STREAM_MUSIC\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AudioManager\nb = audio\nc = STREAM_MUSIC\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = AudioManager\nb = audio\nc = STREAM_MUSIC\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AudioManager\nb = audio\nc = STREAM_MUSIC\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: AudioDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: AudioDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 456\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 456\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 456\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 456\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = AudioDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AudioDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 456; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 456; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 456\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 456\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 456\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 456\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 456; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 456; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 456; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 456; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: AudioDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: AudioDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 456\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 456\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 456\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 456\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = AudioDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AudioDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 456; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 456; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 456\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 456\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 456\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 456\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 456; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 456; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 456; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 456; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("AudioDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AudioDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("AudioDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AudioDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
