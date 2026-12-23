package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageVibrateDeepTest: vibratedeep audit tests
 * in v0.1.449 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageVibrateDeepTest {

    @Test
    fun vibratedeep449KotlinJavaScala() {
        // v0.1.449 vibratedeep audit: Kotlin createOneShot and EFFECT_CLICK, Java createOneShot, Scala createOneShot, Vibrator dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "Vibrator", "val", "VibrationEffect", "val", "VibrationAttributes", "val", "VibratorManager", "val", "HapticFeedbackConstants", "val", "USAGE_MEDIA", "val", "Composition", "val", "Builder", "val", "setUsage", "val", "setFlags", "val", "createOneShot", "val", "createWaveform", "val", "createPredefined", "val", "createComposition", "val", "hasVibrator", "val", "hasAmplitudeControl", "val", "getVibratorIds", "val", "getDefaultVibrator", "val", "EFFECT_CLICK", "val", "EFFECT_DOUBLE_CLICK", "val", "EFFECT_TICK", "val", "EFFECT_HEAVY_CLICK", "val", "DEFAULT_AMPLITUDE", "val", "USAGE_ALARM", "val", "USAGE_COMMUNICATION_REQUEST", "val", "USAGE_HARDWARE_FEEDBACK", "val", "USAGE_NOTIFICATION", "val", "USAGE_PHYSICAL_EMULATION", "val", "USAGE_RINGTONE", "val", "USAGE_TOUCH", "val", "USAGE_UNKNOWN", "val", "addPrimitive", "val", "PRIMITIVE_CLICK", "val", "PRIMITIVE_THUD", "val", "PRIMITIVE_SPIN", "val", "PRIMITIVE_QUICK_RISE", "val", "PRIMITIVE_SLOW_RISE", "val", "PRIMITIVE_QUICK_FALL", "val", "PRIMITIVE_TICK", "val", "PRIMITIVE_LOW_TICK", "val", "getPrimitiveDurations", "val", "arePrimitivesSupported", "val", "areAllPrimitivesSupported", "val", "areEffectsSupported", "val", "areAllEffectsSupported", "val", "VIBRATOR_SERVICE", "val", "VIBRATOR_MANAGER_SERVICE", "val", "performHapticFeedback", "val", "FLAG_IGNORE_GLOBAL_SETTING", "val", "FLAG_IGNORE_VIEW_SETTING", "val", "CONTEXT_CLICK", "val", "KEYBOARD_TAP", "val", "VIRTUAL_KEY", "val", "VIRTUAL_KEY_RELEASE", "val", "CLOCK_TICK", "val", "TEXT_HANDLE_MOVE", "val", "KEYBOARD_PRESS", "val", "KEYBOARD_RELEASE", "val", "GESTURE_START", "val", "GESTURE_END", "val", "TOGGLE_ON", "val", "TOGGLE_OFF", "val", "DRAG_START", "val", "SEGMENT_TICK", "val", "SEGMENT_FREQUENT_TICK", "val", "LONG_PRESS", "val", "FLAG_BYPASS_INTERRUPTION_POLICY", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: Vibrator = x; val a1: VibrationEffect = x; val a2: VibrationAttributes = x; val a3: VibratorManager = x; val a4: HapticFeedbackConstants = x; val a5: USAGE_MEDIA = x; val a6: Composition = x; val a7: Builder = x; val a8: setUsage = x; val a9: setFlags = x; val a10: createOneShot = x; val a11: createWaveform = x; val a12: createPredefined = x; val a13: createComposition = x; val a14: hasVibrator = x; val a15: hasAmplitudeControl = x; val a16: getVibratorIds = x; val a17: getDefaultVibrator = x; val a18: EFFECT_CLICK = x; val a19: EFFECT_DOUBLE_CLICK = x; val a20: EFFECT_TICK = x; val a21: EFFECT_HEAVY_CLICK = x; val a22: DEFAULT_AMPLITUDE = x; val a23: USAGE_ALARM = x; val a24: USAGE_COMMUNICATION_REQUEST = x; val a25: USAGE_HARDWARE_FEEDBACK = x; val a26: USAGE_NOTIFICATION = x; val a27: USAGE_PHYSICAL_EMULATION = x; val a28: USAGE_RINGTONE = x; val a29: USAGE_TOUCH = x; val a30: USAGE_UNKNOWN = x; val a31: addPrimitive = x; val a32: PRIMITIVE_CLICK = x; val a33: PRIMITIVE_THUD = x; val a34: PRIMITIVE_SPIN = x; val a35: PRIMITIVE_QUICK_RISE = x; val a36: PRIMITIVE_SLOW_RISE = x; val a37: PRIMITIVE_QUICK_FALL = x; val a38: PRIMITIVE_TICK = x; val a39: PRIMITIVE_LOW_TICK = x; val a40: getPrimitiveDurations = x; val a41: arePrimitivesSupported = x; val a42: areAllPrimitivesSupported = x; val a43: areEffectsSupported = x; val a44: areAllEffectsSupported = x; val a45: VIBRATOR_SERVICE = x; val a46: VIBRATOR_MANAGER_SERVICE = x; val a47: performHapticFeedback = x; val a48: FLAG_IGNORE_GLOBAL_SETTING = x; val a49: FLAG_IGNORE_VIEW_SETTING = x; val a50: CONTEXT_CLICK = x; val a51: KEYBOARD_TAP = x; val a52: VIRTUAL_KEY = x; val a53: VIRTUAL_KEY_RELEASE = x; val a54: CLOCK_TICK = x; val a55: TEXT_HANDLE_MOVE = x; val a56: KEYBOARD_PRESS = x; val a57: KEYBOARD_RELEASE = x; val a58: GESTURE_START = x; val a59: GESTURE_END = x; val a60: TOGGLE_ON = x; val a61: TOGGLE_OFF = x; val a62: DRAG_START = x; val a63: SEGMENT_TICK = x; val a64: SEGMENT_FREQUENT_TICK = x; val a65: LONG_PRESS = x; val a66: FLAG_BYPASS_INTERRUPTION_POLICY = x; val a67: vibrate = x; val a68: vibration = x; val a69: haptic = x; val a70: android = x; val a71: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: Vibrator = x; val a1: VibrationEffect = x; val a2: VibrationAttributes = x; val a3: VibratorManager = x; val a4: HapticFeedbackConstants = x; val a5: USAGE_MEDIA = x; val a6: Composition = x; val a7: Builder = x; val a8: setUsage = x; val a9: setFlags = x; val a10: createOneShot = x; val a11: createWaveform = x; val a12: createPredefined = x; val a13: createComposition = x; val a14: hasVibrator = x; val a15: hasAmplitudeControl = x; val a16: getVibratorIds = x; val a17: getDefaultVibrator = x; val a18: EFFECT_CLICK = x; val a19: EFFECT_DOUBLE_CLICK = x; val a20: EFFECT_TICK = x; val a21: EFFECT_HEAVY_CLICK = x; val a22: DEFAULT_AMPLITUDE = x; val a23: USAGE_ALARM = x; val a24: USAGE_COMMUNICATION_REQUEST = x; val a25: USAGE_HARDWARE_FEEDBACK = x; val a26: USAGE_NOTIFICATION = x; val a27: USAGE_PHYSICAL_EMULATION = x; val a28: USAGE_RINGTONE = x; val a29: USAGE_TOUCH = x; val a30: USAGE_UNKNOWN = x; val a31: addPrimitive = x; val a32: PRIMITIVE_CLICK = x; val a33: PRIMITIVE_THUD = x; val a34: PRIMITIVE_SPIN = x; val a35: PRIMITIVE_QUICK_RISE = x; val a36: PRIMITIVE_SLOW_RISE = x; val a37: PRIMITIVE_QUICK_FALL = x; val a38: PRIMITIVE_TICK = x; val a39: PRIMITIVE_LOW_TICK = x; val a40: getPrimitiveDurations = x; val a41: arePrimitivesSupported = x; val a42: areAllPrimitivesSupported = x; val a43: areEffectsSupported = x; val a44: areAllEffectsSupported = x; val a45: VIBRATOR_SERVICE = x; val a46: VIBRATOR_MANAGER_SERVICE = x; val a47: performHapticFeedback = x; val a48: FLAG_IGNORE_GLOBAL_SETTING = x; val a49: FLAG_IGNORE_VIEW_SETTING = x; val a50: CONTEXT_CLICK = x; val a51: KEYBOARD_TAP = x; val a52: VIRTUAL_KEY = x; val a53: VIRTUAL_KEY_RELEASE = x; val a54: CLOCK_TICK = x; val a55: TEXT_HANDLE_MOVE = x; val a56: KEYBOARD_PRESS = x; val a57: KEYBOARD_RELEASE = x; val a58: GESTURE_START = x; val a59: GESTURE_END = x; val a60: TOGGLE_ON = x; val a61: TOGGLE_OFF = x; val a62: DRAG_START = x; val a63: SEGMENT_TICK = x; val a64: SEGMENT_FREQUENT_TICK = x; val a65: LONG_PRESS = x; val a66: FLAG_BYPASS_INTERRUPTION_POLICY = x; val a67: vibrate = x; val a68: vibration = x; val a69: haptic = x; val a70: android = x; val a71: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "getFlags", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: vibrate = x; val a1: vibration = x; val a2: haptic = x; val a3: cancel = x; val a4: compose = x; val a5: getUsage = x; val a6: getFlags = x; val a7: CONFIRM = x; val a8: REJECT = x; val a9: android = x; val a10: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: vibrate = x; val a1: vibration = x; val a2: haptic = x; val a3: cancel = x; val a4: compose = x; val a5: getUsage = x; val a6: getFlags = x; val a7: CONFIRM = x; val a8: REJECT = x; val a9: android = x; val a10: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("Vibrator", "null", "VibrationEffect", "null", "VibrationAttributes", "null", "VibratorManager", "null", "HapticFeedbackConstants", "null", "USAGE_MEDIA", "null", "Composition", "null", "Builder", "null", "setUsage", "null", "setFlags", "null", "createOneShot", "null", "createWaveform", "null", "createPredefined", "null", "createComposition", "null", "hasVibrator", "null", "hasAmplitudeControl", "null", "getVibratorIds", "null", "getDefaultVibrator", "null", "EFFECT_CLICK", "null", "EFFECT_DOUBLE_CLICK", "null", "EFFECT_TICK", "null", "EFFECT_HEAVY_CLICK", "null", "DEFAULT_AMPLITUDE", "null", "USAGE_ALARM", "null", "USAGE_COMMUNICATION_REQUEST", "null", "USAGE_HARDWARE_FEEDBACK", "null", "USAGE_NOTIFICATION", "null", "USAGE_PHYSICAL_EMULATION", "null", "USAGE_RINGTONE", "null", "USAGE_TOUCH", "null", "USAGE_UNKNOWN", "null", "addPrimitive", "null", "PRIMITIVE_CLICK", "null", "PRIMITIVE_THUD", "null", "PRIMITIVE_SPIN", "null", "PRIMITIVE_QUICK_RISE", "null", "PRIMITIVE_SLOW_RISE", "null", "PRIMITIVE_QUICK_FALL", "null", "PRIMITIVE_TICK", "null", "PRIMITIVE_LOW_TICK", "null", "getPrimitiveDurations", "null", "arePrimitivesSupported", "null", "areAllPrimitivesSupported", "null", "areEffectsSupported", "null", "areAllEffectsSupported", "null", "VIBRATOR_SERVICE", "null", "VIBRATOR_MANAGER_SERVICE", "null", "performHapticFeedback", "null", "FLAG_IGNORE_GLOBAL_SETTING", "null", "FLAG_IGNORE_VIEW_SETTING", "null", "CONTEXT_CLICK", "null", "KEYBOARD_TAP", "null", "VIRTUAL_KEY", "null", "VIRTUAL_KEY_RELEASE", "null", "CLOCK_TICK", "null", "TEXT_HANDLE_MOVE", "null", "KEYBOARD_PRESS", "null", "KEYBOARD_RELEASE", "null", "GESTURE_START", "null", "GESTURE_END", "null", "TOGGLE_ON", "null", "TOGGLE_OFF", "null", "DRAG_START", "null", "SEGMENT_TICK", "null", "SEGMENT_FREQUENT_TICK", "null", "LONG_PRESS", "null", "FLAG_BYPASS_INTERRUPTION_POLICY", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("Vibrator a0 = null; VibrationEffect a1 = null; VibrationAttributes a2 = null; VibratorManager a3 = null; HapticFeedbackConstants a4 = null; USAGE_MEDIA a5 = null; Composition a6 = null; Builder a7 = null; setUsage a8 = null; setFlags a9 = null; createOneShot a10 = null; createWaveform a11 = null; createPredefined a12 = null; createComposition a13 = null; hasVibrator a14 = null; hasAmplitudeControl a15 = null; getVibratorIds a16 = null; getDefaultVibrator a17 = null; EFFECT_CLICK a18 = null; EFFECT_DOUBLE_CLICK a19 = null; EFFECT_TICK a20 = null; EFFECT_HEAVY_CLICK a21 = null; DEFAULT_AMPLITUDE a22 = null; USAGE_ALARM a23 = null; USAGE_COMMUNICATION_REQUEST a24 = null; USAGE_HARDWARE_FEEDBACK a25 = null; USAGE_NOTIFICATION a26 = null; USAGE_PHYSICAL_EMULATION a27 = null; USAGE_RINGTONE a28 = null; USAGE_TOUCH a29 = null; USAGE_UNKNOWN a30 = null; addPrimitive a31 = null; PRIMITIVE_CLICK a32 = null; PRIMITIVE_THUD a33 = null; PRIMITIVE_SPIN a34 = null; PRIMITIVE_QUICK_RISE a35 = null; PRIMITIVE_SLOW_RISE a36 = null; PRIMITIVE_QUICK_FALL a37 = null; PRIMITIVE_TICK a38 = null; PRIMITIVE_LOW_TICK a39 = null; getPrimitiveDurations a40 = null; arePrimitivesSupported a41 = null; areAllPrimitivesSupported a42 = null; areEffectsSupported a43 = null; areAllEffectsSupported a44 = null; VIBRATOR_SERVICE a45 = null; VIBRATOR_MANAGER_SERVICE a46 = null; performHapticFeedback a47 = null; FLAG_IGNORE_GLOBAL_SETTING a48 = null; FLAG_IGNORE_VIEW_SETTING a49 = null; CONTEXT_CLICK a50 = null; KEYBOARD_TAP a51 = null; VIRTUAL_KEY a52 = null; VIRTUAL_KEY_RELEASE a53 = null; CLOCK_TICK a54 = null; TEXT_HANDLE_MOVE a55 = null; KEYBOARD_PRESS a56 = null; KEYBOARD_RELEASE a57 = null; GESTURE_START a58 = null; GESTURE_END a59 = null; TOGGLE_ON a60 = null; TOGGLE_OFF a61 = null; DRAG_START a62 = null; SEGMENT_TICK a63 = null; SEGMENT_FREQUENT_TICK a64 = null; LONG_PRESS a65 = null; FLAG_BYPASS_INTERRUPTION_POLICY a66 = null; vibrate a67 = null; vibration a68 = null; haptic a69 = null; android a70 = null; androidx a71 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("Vibrator a0 = null; VibrationEffect a1 = null; VibrationAttributes a2 = null; VibratorManager a3 = null; HapticFeedbackConstants a4 = null; USAGE_MEDIA a5 = null; Composition a6 = null; Builder a7 = null; setUsage a8 = null; setFlags a9 = null; createOneShot a10 = null; createWaveform a11 = null; createPredefined a12 = null; createComposition a13 = null; hasVibrator a14 = null; hasAmplitudeControl a15 = null; getVibratorIds a16 = null; getDefaultVibrator a17 = null; EFFECT_CLICK a18 = null; EFFECT_DOUBLE_CLICK a19 = null; EFFECT_TICK a20 = null; EFFECT_HEAVY_CLICK a21 = null; DEFAULT_AMPLITUDE a22 = null; USAGE_ALARM a23 = null; USAGE_COMMUNICATION_REQUEST a24 = null; USAGE_HARDWARE_FEEDBACK a25 = null; USAGE_NOTIFICATION a26 = null; USAGE_PHYSICAL_EMULATION a27 = null; USAGE_RINGTONE a28 = null; USAGE_TOUCH a29 = null; USAGE_UNKNOWN a30 = null; addPrimitive a31 = null; PRIMITIVE_CLICK a32 = null; PRIMITIVE_THUD a33 = null; PRIMITIVE_SPIN a34 = null; PRIMITIVE_QUICK_RISE a35 = null; PRIMITIVE_SLOW_RISE a36 = null; PRIMITIVE_QUICK_FALL a37 = null; PRIMITIVE_TICK a38 = null; PRIMITIVE_LOW_TICK a39 = null; getPrimitiveDurations a40 = null; arePrimitivesSupported a41 = null; areAllPrimitivesSupported a42 = null; areEffectsSupported a43 = null; areAllEffectsSupported a44 = null; VIBRATOR_SERVICE a45 = null; VIBRATOR_MANAGER_SERVICE a46 = null; performHapticFeedback a47 = null; FLAG_IGNORE_GLOBAL_SETTING a48 = null; FLAG_IGNORE_VIEW_SETTING a49 = null; CONTEXT_CLICK a50 = null; KEYBOARD_TAP a51 = null; VIRTUAL_KEY a52 = null; VIRTUAL_KEY_RELEASE a53 = null; CLOCK_TICK a54 = null; TEXT_HANDLE_MOVE a55 = null; KEYBOARD_PRESS a56 = null; KEYBOARD_RELEASE a57 = null; GESTURE_START a58 = null; GESTURE_END a59 = null; TOGGLE_ON a60 = null; TOGGLE_OFF a61 = null; DRAG_START a62 = null; SEGMENT_TICK a63 = null; SEGMENT_FREQUENT_TICK a64 = null; LONG_PRESS a65 = null; FLAG_BYPASS_INTERRUPTION_POLICY a66 = null; vibrate a67 = null; vibration a68 = null; haptic a69 = null; android a70 = null; androidx a71 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "getFlags", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("vibrate a0 = null; vibration a1 = null; haptic a2 = null; cancel a3 = null; compose a4 = null; getUsage a5 = null; getFlags a6 = null; CONFIRM a7 = null; REJECT a8 = null; android a9 = null; androidx a10 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("vibrate a0 = null; vibration a1 = null; haptic a2 = null; cancel a3 = null; compose a4 = null; getUsage a5 = null; getFlags a6 = null; CONFIRM a7 = null; REJECT a8 = null; android a9 = null; androidx a10 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "Vibrator", "null", "val", "VibrationEffect", "null", "val", "VibrationAttributes", "null", "val", "VibratorManager", "null", "val", "HapticFeedbackConstants", "null", "val", "USAGE_MEDIA", "null", "val", "Composition", "null", "val", "Builder", "null", "val", "setUsage", "null", "val", "setFlags", "null", "val", "createOneShot", "null", "val", "createWaveform", "null", "val", "createPredefined", "null", "val", "createComposition", "null", "val", "hasVibrator", "null", "val", "hasAmplitudeControl", "null", "val", "getVibratorIds", "null", "val", "getDefaultVibrator", "null", "val", "EFFECT_CLICK", "null", "val", "EFFECT_DOUBLE_CLICK", "null", "val", "EFFECT_TICK", "null", "val", "EFFECT_HEAVY_CLICK", "null", "val", "DEFAULT_AMPLITUDE", "null", "val", "USAGE_ALARM", "null", "val", "USAGE_COMMUNICATION_REQUEST", "null", "val", "USAGE_HARDWARE_FEEDBACK", "null", "val", "USAGE_NOTIFICATION", "null", "val", "USAGE_PHYSICAL_EMULATION", "null", "val", "USAGE_RINGTONE", "null", "val", "USAGE_TOUCH", "null", "val", "USAGE_UNKNOWN", "null", "val", "addPrimitive", "null", "val", "PRIMITIVE_CLICK", "null", "val", "PRIMITIVE_THUD", "null", "val", "PRIMITIVE_SPIN", "null", "val", "PRIMITIVE_QUICK_RISE", "null", "val", "PRIMITIVE_SLOW_RISE", "null", "val", "PRIMITIVE_QUICK_FALL", "null", "val", "PRIMITIVE_TICK", "null", "val", "PRIMITIVE_LOW_TICK", "null", "val", "getPrimitiveDurations", "null", "val", "arePrimitivesSupported", "null", "val", "areAllPrimitivesSupported", "null", "val", "areEffectsSupported", "null", "val", "areAllEffectsSupported", "null", "val", "VIBRATOR_SERVICE", "null", "val", "VIBRATOR_MANAGER_SERVICE", "null", "val", "performHapticFeedback", "null", "val", "FLAG_IGNORE_GLOBAL_SETTING", "null", "val", "FLAG_IGNORE_VIEW_SETTING", "null", "val", "CONTEXT_CLICK", "null", "val", "KEYBOARD_TAP", "null", "val", "VIRTUAL_KEY", "null", "val", "VIRTUAL_KEY_RELEASE", "null", "val", "CLOCK_TICK", "null", "val", "TEXT_HANDLE_MOVE", "null", "val", "KEYBOARD_PRESS", "null", "val", "KEYBOARD_RELEASE", "null", "val", "GESTURE_START", "null", "val", "GESTURE_END", "null", "val", "TOGGLE_ON", "null", "val", "TOGGLE_OFF", "null", "val", "DRAG_START", "null", "val", "SEGMENT_TICK", "null", "val", "SEGMENT_FREQUENT_TICK", "null", "val", "LONG_PRESS", "null", "val", "FLAG_BYPASS_INTERRUPTION_POLICY", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: Vibrator = null; val a1: VibrationEffect = null; val a2: VibrationAttributes = null; val a3: VibratorManager = null; val a4: HapticFeedbackConstants = null; val a5: USAGE_MEDIA = null; val a6: Composition = null; val a7: Builder = null; val a8: setUsage = null; val a9: setFlags = null; val a10: createOneShot = null; val a11: createWaveform = null; val a12: createPredefined = null; val a13: createComposition = null; val a14: hasVibrator = null; val a15: hasAmplitudeControl = null; val a16: getVibratorIds = null; val a17: getDefaultVibrator = null; val a18: EFFECT_CLICK = null; val a19: EFFECT_DOUBLE_CLICK = null; val a20: EFFECT_TICK = null; val a21: EFFECT_HEAVY_CLICK = null; val a22: DEFAULT_AMPLITUDE = null; val a23: USAGE_ALARM = null; val a24: USAGE_COMMUNICATION_REQUEST = null; val a25: USAGE_HARDWARE_FEEDBACK = null; val a26: USAGE_NOTIFICATION = null; val a27: USAGE_PHYSICAL_EMULATION = null; val a28: USAGE_RINGTONE = null; val a29: USAGE_TOUCH = null; val a30: USAGE_UNKNOWN = null; val a31: addPrimitive = null; val a32: PRIMITIVE_CLICK = null; val a33: PRIMITIVE_THUD = null; val a34: PRIMITIVE_SPIN = null; val a35: PRIMITIVE_QUICK_RISE = null; val a36: PRIMITIVE_SLOW_RISE = null; val a37: PRIMITIVE_QUICK_FALL = null; val a38: PRIMITIVE_TICK = null; val a39: PRIMITIVE_LOW_TICK = null; val a40: getPrimitiveDurations = null; val a41: arePrimitivesSupported = null; val a42: areAllPrimitivesSupported = null; val a43: areEffectsSupported = null; val a44: areAllEffectsSupported = null; val a45: VIBRATOR_SERVICE = null; val a46: VIBRATOR_MANAGER_SERVICE = null; val a47: performHapticFeedback = null; val a48: FLAG_IGNORE_GLOBAL_SETTING = null; val a49: FLAG_IGNORE_VIEW_SETTING = null; val a50: CONTEXT_CLICK = null; val a51: KEYBOARD_TAP = null; val a52: VIRTUAL_KEY = null; val a53: VIRTUAL_KEY_RELEASE = null; val a54: CLOCK_TICK = null; val a55: TEXT_HANDLE_MOVE = null; val a56: KEYBOARD_PRESS = null; val a57: KEYBOARD_RELEASE = null; val a58: GESTURE_START = null; val a59: GESTURE_END = null; val a60: TOGGLE_ON = null; val a61: TOGGLE_OFF = null; val a62: DRAG_START = null; val a63: SEGMENT_TICK = null; val a64: SEGMENT_FREQUENT_TICK = null; val a65: LONG_PRESS = null; val a66: FLAG_BYPASS_INTERRUPTION_POLICY = null; val a67: vibrate = null; val a68: vibration = null; val a69: haptic = null; val a70: android = null; val a71: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: Vibrator = null; val a1: VibrationEffect = null; val a2: VibrationAttributes = null; val a3: VibratorManager = null; val a4: HapticFeedbackConstants = null; val a5: USAGE_MEDIA = null; val a6: Composition = null; val a7: Builder = null; val a8: setUsage = null; val a9: setFlags = null; val a10: createOneShot = null; val a11: createWaveform = null; val a12: createPredefined = null; val a13: createComposition = null; val a14: hasVibrator = null; val a15: hasAmplitudeControl = null; val a16: getVibratorIds = null; val a17: getDefaultVibrator = null; val a18: EFFECT_CLICK = null; val a19: EFFECT_DOUBLE_CLICK = null; val a20: EFFECT_TICK = null; val a21: EFFECT_HEAVY_CLICK = null; val a22: DEFAULT_AMPLITUDE = null; val a23: USAGE_ALARM = null; val a24: USAGE_COMMUNICATION_REQUEST = null; val a25: USAGE_HARDWARE_FEEDBACK = null; val a26: USAGE_NOTIFICATION = null; val a27: USAGE_PHYSICAL_EMULATION = null; val a28: USAGE_RINGTONE = null; val a29: USAGE_TOUCH = null; val a30: USAGE_UNKNOWN = null; val a31: addPrimitive = null; val a32: PRIMITIVE_CLICK = null; val a33: PRIMITIVE_THUD = null; val a34: PRIMITIVE_SPIN = null; val a35: PRIMITIVE_QUICK_RISE = null; val a36: PRIMITIVE_SLOW_RISE = null; val a37: PRIMITIVE_QUICK_FALL = null; val a38: PRIMITIVE_TICK = null; val a39: PRIMITIVE_LOW_TICK = null; val a40: getPrimitiveDurations = null; val a41: arePrimitivesSupported = null; val a42: areAllPrimitivesSupported = null; val a43: areEffectsSupported = null; val a44: areAllEffectsSupported = null; val a45: VIBRATOR_SERVICE = null; val a46: VIBRATOR_MANAGER_SERVICE = null; val a47: performHapticFeedback = null; val a48: FLAG_IGNORE_GLOBAL_SETTING = null; val a49: FLAG_IGNORE_VIEW_SETTING = null; val a50: CONTEXT_CLICK = null; val a51: KEYBOARD_TAP = null; val a52: VIRTUAL_KEY = null; val a53: VIRTUAL_KEY_RELEASE = null; val a54: CLOCK_TICK = null; val a55: TEXT_HANDLE_MOVE = null; val a56: KEYBOARD_PRESS = null; val a57: KEYBOARD_RELEASE = null; val a58: GESTURE_START = null; val a59: GESTURE_END = null; val a60: TOGGLE_ON = null; val a61: TOGGLE_OFF = null; val a62: DRAG_START = null; val a63: SEGMENT_TICK = null; val a64: SEGMENT_FREQUENT_TICK = null; val a65: LONG_PRESS = null; val a66: FLAG_BYPASS_INTERRUPTION_POLICY = null; val a67: vibrate = null; val a68: vibration = null; val a69: haptic = null; val a70: android = null; val a71: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "getFlags", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: vibrate = null; val a1: vibration = null; val a2: haptic = null; val a3: cancel = null; val a4: compose = null; val a5: getUsage = null; val a6: getFlags = null; val a7: CONFIRM = null; val a8: REJECT = null; val a9: android = null; val a10: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: vibrate = null; val a1: vibration = null; val a2: haptic = null; val a3: cancel = null; val a4: compose = null; val a5: getUsage = null; val a6: getFlags = null; val a7: CONFIRM = null; val a8: REJECT = null; val a9: android = null; val a10: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun vibratedeep449JsSwiftGroovyObjc() {
        // v0.1.449 vibratedeep audit: JS navigator and window dye as before, Swift CHHapticEngine dyes as before, Groovy createOneShot dyes, ObjC CHHapticEngine dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = vibrate; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = vibrate; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = vibrate; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = vibrate; const a1 = navigator; const a2 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: vibrate = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: vibrate = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: vibrate = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: vibrate = x; let a1: navigator = x; let a2: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "CHHapticEngine", "var", "var", "var", "let", "true"),
            keywords("var a0: CHHapticEngine = x; var a1: CoreHaptics = x; var a2: foundation = x; var a3: haptic = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CHHapticEngine = x; var a1: CoreHaptics = x; var a2: foundation = x; var a3: haptic = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "CHHapticEngine", "var", "var", "var", "let", "true"),
            keywords("var a0: CHHapticEngine = x; var a1: CoreHaptics = x; var a2: foundation = x; var a3: haptic = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CHHapticEngine = x; var a1: CoreHaptics = x; var a2: foundation = x; var a3: haptic = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("Vibrator", "null", "VibrationEffect", "null", "VibrationAttributes", "null", "VibratorManager", "null", "HapticFeedbackConstants", "null", "USAGE_MEDIA", "null", "Composition", "null", "Builder", "null", "setUsage", "null", "setFlags", "null", "createOneShot", "null", "createWaveform", "null", "createPredefined", "null", "createComposition", "null", "hasVibrator", "null", "hasAmplitudeControl", "null", "getVibratorIds", "null", "getDefaultVibrator", "null", "EFFECT_CLICK", "null", "EFFECT_DOUBLE_CLICK", "null", "EFFECT_TICK", "null", "EFFECT_HEAVY_CLICK", "null", "DEFAULT_AMPLITUDE", "null", "USAGE_ALARM", "null", "USAGE_COMMUNICATION_REQUEST", "null", "USAGE_HARDWARE_FEEDBACK", "null", "USAGE_NOTIFICATION", "null", "USAGE_PHYSICAL_EMULATION", "null", "USAGE_RINGTONE", "null", "USAGE_TOUCH", "null", "USAGE_UNKNOWN", "null", "addPrimitive", "null", "PRIMITIVE_CLICK", "null", "PRIMITIVE_THUD", "null", "PRIMITIVE_SPIN", "null", "PRIMITIVE_QUICK_RISE", "null", "PRIMITIVE_SLOW_RISE", "null", "PRIMITIVE_QUICK_FALL", "null", "PRIMITIVE_TICK", "null", "PRIMITIVE_LOW_TICK", "null", "getPrimitiveDurations", "null", "arePrimitivesSupported", "null", "areAllPrimitivesSupported", "null", "areEffectsSupported", "null", "areAllEffectsSupported", "null", "VIBRATOR_SERVICE", "null", "VIBRATOR_MANAGER_SERVICE", "null", "performHapticFeedback", "null", "FLAG_IGNORE_GLOBAL_SETTING", "null", "FLAG_IGNORE_VIEW_SETTING", "null", "CONTEXT_CLICK", "null", "KEYBOARD_TAP", "null", "VIRTUAL_KEY", "null", "VIRTUAL_KEY_RELEASE", "null", "CLOCK_TICK", "null", "TEXT_HANDLE_MOVE", "null", "KEYBOARD_PRESS", "null", "KEYBOARD_RELEASE", "null", "GESTURE_START", "null", "GESTURE_END", "null", "TOGGLE_ON", "null", "TOGGLE_OFF", "null", "DRAG_START", "null", "SEGMENT_TICK", "null", "SEGMENT_FREQUENT_TICK", "null", "LONG_PRESS", "null", "FLAG_BYPASS_INTERRUPTION_POLICY", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("Vibrator a0 = null; VibrationEffect a1 = null; VibrationAttributes a2 = null; VibratorManager a3 = null; HapticFeedbackConstants a4 = null; USAGE_MEDIA a5 = null; Composition a6 = null; Builder a7 = null; setUsage a8 = null; setFlags a9 = null; createOneShot a10 = null; createWaveform a11 = null; createPredefined a12 = null; createComposition a13 = null; hasVibrator a14 = null; hasAmplitudeControl a15 = null; getVibratorIds a16 = null; getDefaultVibrator a17 = null; EFFECT_CLICK a18 = null; EFFECT_DOUBLE_CLICK a19 = null; EFFECT_TICK a20 = null; EFFECT_HEAVY_CLICK a21 = null; DEFAULT_AMPLITUDE a22 = null; USAGE_ALARM a23 = null; USAGE_COMMUNICATION_REQUEST a24 = null; USAGE_HARDWARE_FEEDBACK a25 = null; USAGE_NOTIFICATION a26 = null; USAGE_PHYSICAL_EMULATION a27 = null; USAGE_RINGTONE a28 = null; USAGE_TOUCH a29 = null; USAGE_UNKNOWN a30 = null; addPrimitive a31 = null; PRIMITIVE_CLICK a32 = null; PRIMITIVE_THUD a33 = null; PRIMITIVE_SPIN a34 = null; PRIMITIVE_QUICK_RISE a35 = null; PRIMITIVE_SLOW_RISE a36 = null; PRIMITIVE_QUICK_FALL a37 = null; PRIMITIVE_TICK a38 = null; PRIMITIVE_LOW_TICK a39 = null; getPrimitiveDurations a40 = null; arePrimitivesSupported a41 = null; areAllPrimitivesSupported a42 = null; areEffectsSupported a43 = null; areAllEffectsSupported a44 = null; VIBRATOR_SERVICE a45 = null; VIBRATOR_MANAGER_SERVICE a46 = null; performHapticFeedback a47 = null; FLAG_IGNORE_GLOBAL_SETTING a48 = null; FLAG_IGNORE_VIEW_SETTING a49 = null; CONTEXT_CLICK a50 = null; KEYBOARD_TAP a51 = null; VIRTUAL_KEY a52 = null; VIRTUAL_KEY_RELEASE a53 = null; CLOCK_TICK a54 = null; TEXT_HANDLE_MOVE a55 = null; KEYBOARD_PRESS a56 = null; KEYBOARD_RELEASE a57 = null; GESTURE_START a58 = null; GESTURE_END a59 = null; TOGGLE_ON a60 = null; TOGGLE_OFF a61 = null; DRAG_START a62 = null; SEGMENT_TICK a63 = null; SEGMENT_FREQUENT_TICK a64 = null; LONG_PRESS a65 = null; FLAG_BYPASS_INTERRUPTION_POLICY a66 = null; vibrate a67 = null; vibration a68 = null; haptic a69 = null; android a70 = null; androidx a71 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("Vibrator a0 = null; VibrationEffect a1 = null; VibrationAttributes a2 = null; VibratorManager a3 = null; HapticFeedbackConstants a4 = null; USAGE_MEDIA a5 = null; Composition a6 = null; Builder a7 = null; setUsage a8 = null; setFlags a9 = null; createOneShot a10 = null; createWaveform a11 = null; createPredefined a12 = null; createComposition a13 = null; hasVibrator a14 = null; hasAmplitudeControl a15 = null; getVibratorIds a16 = null; getDefaultVibrator a17 = null; EFFECT_CLICK a18 = null; EFFECT_DOUBLE_CLICK a19 = null; EFFECT_TICK a20 = null; EFFECT_HEAVY_CLICK a21 = null; DEFAULT_AMPLITUDE a22 = null; USAGE_ALARM a23 = null; USAGE_COMMUNICATION_REQUEST a24 = null; USAGE_HARDWARE_FEEDBACK a25 = null; USAGE_NOTIFICATION a26 = null; USAGE_PHYSICAL_EMULATION a27 = null; USAGE_RINGTONE a28 = null; USAGE_TOUCH a29 = null; USAGE_UNKNOWN a30 = null; addPrimitive a31 = null; PRIMITIVE_CLICK a32 = null; PRIMITIVE_THUD a33 = null; PRIMITIVE_SPIN a34 = null; PRIMITIVE_QUICK_RISE a35 = null; PRIMITIVE_SLOW_RISE a36 = null; PRIMITIVE_QUICK_FALL a37 = null; PRIMITIVE_TICK a38 = null; PRIMITIVE_LOW_TICK a39 = null; getPrimitiveDurations a40 = null; arePrimitivesSupported a41 = null; areAllPrimitivesSupported a42 = null; areEffectsSupported a43 = null; areAllEffectsSupported a44 = null; VIBRATOR_SERVICE a45 = null; VIBRATOR_MANAGER_SERVICE a46 = null; performHapticFeedback a47 = null; FLAG_IGNORE_GLOBAL_SETTING a48 = null; FLAG_IGNORE_VIEW_SETTING a49 = null; CONTEXT_CLICK a50 = null; KEYBOARD_TAP a51 = null; VIRTUAL_KEY a52 = null; VIRTUAL_KEY_RELEASE a53 = null; CLOCK_TICK a54 = null; TEXT_HANDLE_MOVE a55 = null; KEYBOARD_PRESS a56 = null; KEYBOARD_RELEASE a57 = null; GESTURE_START a58 = null; GESTURE_END a59 = null; TOGGLE_ON a60 = null; TOGGLE_OFF a61 = null; DRAG_START a62 = null; SEGMENT_TICK a63 = null; SEGMENT_FREQUENT_TICK a64 = null; LONG_PRESS a65 = null; FLAG_BYPASS_INTERRUPTION_POLICY a66 = null; vibrate a67 = null; vibration a68 = null; haptic a69 = null; android a70 = null; androidx a71 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "getFlags", "null", "null", "null", "null", "null", "def", "true"),
            keywords("vibrate a0 = null; vibration a1 = null; haptic a2 = null; cancel a3 = null; compose a4 = null; getUsage a5 = null; getFlags a6 = null; CONFIRM a7 = null; REJECT a8 = null; android a9 = null; androidx a10 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("vibrate a0 = null; vibration a1 = null; haptic a2 = null; cancel a3 = null; compose a4 = null; getUsage a5 = null; getFlags a6 = null; CONFIRM a7 = null; REJECT a8 = null; android a9 = null; androidx a10 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("CHHapticEngine", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CHHapticEngine *a0 = nil; foundation *a1 = nil; haptic *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CHHapticEngine *a0 = nil; foundation *a1 = nil; haptic *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("CHHapticEngine", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CHHapticEngine *a0 = nil; foundation *a1 = nil; haptic *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CHHapticEngine *a0 = nil; foundation *a1 = nil; haptic *a2 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun vibratedeep449DartCsHtmlPythonConfirm() {
        // v0.1.449 vibratedeep audit: Dart HapticFeedback dyes as before, C# VibrationDevice dyes as before; HTML data-vibrate dyes as before, Python vibrate stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "HapticFeedback", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: HapticFeedback = x; var a1: Vibrator = x; var a2: flutter = x; var a3: dart = x; var a4: haptic = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: HapticFeedback = x; var a1: Vibrator = x; var a2: flutter = x; var a3: dart = x; var a4: haptic = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "HapticFeedback", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: HapticFeedback = x; var a1: Vibrator = x; var a2: flutter = x; var a3: dart = x; var a4: haptic = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: HapticFeedback = x; var a1: Vibrator = x; var a2: flutter = x; var a3: dart = x; var a4: haptic = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("VibrationDevice", "null", "null", "null", "null", "bool", "true"),
            keywords("VibrationDevice a0 = null; windows a1 = null; system a2 = null; haptic a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("VibrationDevice a0 = null; windows a1 = null; system a2 = null; haptic a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("VibrationDevice", "null", "null", "null", "null", "bool", "true"),
            keywords("VibrationDevice a0 = null; windows a1 = null; system a2 = null; haptic a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("VibrationDevice a0 = null; windows a1 = null; system a2 = null; haptic a3 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-vibrate", "vibrate", "</div", "<script", "</script"),
            keywords("<div data-vibrate=\"secret\" vibrate=\"x\"></div><script>const a = vibrate;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-vibrate=\"secret\" vibrate=\"x\"></div><script>const a = vibrate;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-vibrate", "vibrate", "</div", "<script", "</script"),
            keywords("<div data-vibrate=\"secret\" vibrate=\"x\"></div><script>const a = vibrate;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-vibrate=\"secret\" vibrate=\"x\"></div><script>const a = vibrate;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = Vibrator\nb = vibrate\nc = VibrationEffect\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Vibrator\nb = vibrate\nc = VibrationEffect\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = Vibrator\nb = vibrate\nc = VibrationEffect\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = Vibrator\nb = vibrate\nc = VibrationEffect\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: VibrateDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: VibrateDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 449\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 449\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 449\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 449\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = VibrateDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = VibrateDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 449; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 449; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 449\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 449\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 449\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 449\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 449; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 449; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 449; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 449; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: VibrateDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: VibrateDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 449\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 449\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 449\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 449\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = VibrateDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = VibrateDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 449; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 449; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 449\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 449\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 449\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 449\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 449; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 449; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 449; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 449; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("VibrateDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("VibrateDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("VibrateDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("VibrateDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
