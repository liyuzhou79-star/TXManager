package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageSpeechDeepTest: speechdeep audit tests
 * in v0.1.448 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageSpeechDeepTest {

    @Test
    fun speechdeep448KotlinJavaScala() {
        // v0.1.448 speechdeep audit: Kotlin SynthesisCallback and TextToSpeechService, Java SynthesisCallback, Scala SynthesisCallback, TextToSpeech dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "TextToSpeech", "val", "SpeechRecognizer", "val", "RecognizerIntent", "val", "RecognitionListener", "val", "UtteranceProgressListener", "val", "RecognitionService", "val", "Voice", "val", "TtsSpan", "val", "createSpeechRecognizer", "val", "isRecognitionAvailable", "val", "startListening", "val", "stopListening", "val", "setRecognitionListener", "val", "synthesizeToFile", "val", "playSilentUtterance", "val", "setSpeechRate", "val", "QUEUE_FLUSH", "val", "QUEUE_ADD", "val", "ACTION_RECOGNIZE_SPEECH", "val", "ACTION_VOICE_SEARCH_HANDS_FREE", "val", "EXTRA_LANGUAGE_MODEL", "val", "LANGUAGE_MODEL_FREE_FORM", "val", "LANGUAGE_MODEL_WEB_SEARCH", "val", "EXTRA_PROMPT", "val", "EXTRA_PARTIAL_RESULTS", "val", "EXTRA_CONFIDENCE_SCORES", "val", "onReadyForSpeech", "val", "onBeginningOfSpeech", "val", "onRmsChanged", "val", "onBufferReceived", "val", "onEndOfSpeech", "val", "onPartialResults", "val", "SynthesisCallback", "val", "SynthesisRequest", "val", "TextToSpeechService", "val", "setOnUtteranceProgressListener", "val", "addEarcon", "val", "playEarcon", "val", "getMaxSpeechInputLength", "val", "getDefaultEngine", "val", "getAvailableLanguages", "val", "setEngineByPackageName", "val", "isLanguageAvailable", "val", "getDefaultVoice", "val", "LANG_AVAILABLE", "val", "LANG_COUNTRY_AVAILABLE", "val", "LANG_COUNTRY_VAR_AVAILABLE", "val", "LANG_MISSING_DATA", "val", "LANG_NOT_SUPPORTED", "val", "ERROR_INVALID_REQUEST", "val", "ERROR_NOT_INSTALLED_YET", "val", "ERROR_SYNTHESIS", "val", "ACTION_TTS_SERVICE", "val", "ACTION_CHECK_TTS_DATA", "val", "EXTRA_CHECK_VOICE_DATA_FOR", "val", "EXTRA_VOICE_DATA_ROOT_DIRECTORY", "val", "EXTRA_VOICE_DATA_FILES", "val", "EXTRA_VOICE_DATA_FILES_INFO", "val", "CHECK_VOICE_DATA_PASS", "val", "CHECK_VOICE_DATA_FAIL", "val", "CHECK_VOICE_DATA_BAD_DATA", "val", "CHECK_VOICE_DATA_MISSING_DATA", "val", "CHECK_VOICE_DATA_MISSING_VOLUME", "val", "EXTRA_FEATURE_NETWORK_SYNTHESIS", "val", "EXTRA_FEATURE_EMBEDDED_SYNTHESIS", "val", "KEY_PARAM_UTTERANCE_ID", "val", "KEY_PARAM_SESSION_ID", "val", "KEY_PARAM_NETWORK_TIMEOUT_MS", "val", "KEY_PARAM_NETWORK_RETRIES_COUNT", "val", "onBeginSynthesis", "val", "onAudioAvailable", "val", "onRangeStart", "val", "isNetworkConnectionRequired", "val", "QUALITY_VERY_LOW", "val", "QUALITY_NORMAL", "val", "QUALITY_VERY_HIGH", "val", "LATENCY_VERY_LOW", "val", "LATENCY_LOW", "val", "LATENCY_NORMAL", "val", "LATENCY_HIGH", "val", "LATENCY_VERY_HIGH", "val", "onSynthesizeText", "val", "onIsLanguageAvailable", "val", "onGetDefaultVoiceNameFor", "val", "onIsValidVoiceName", "val", "onLoadVoice", "val", "EXTRA_RESULTS_PENDINGINTENT", "val", "EXTRA_RESULTS_PENDINGINTENT_BUNDLE", "val", "EXTRA_BIASING_STRINGS", "val", "RESULTS_RECOGNITION", "val", "EXTRA_DETECTED_LANGUAGE", "val", "EXTRA_HIDE_PARTIAL_TRAILING_PUNCTUATION", "val", "EXTRA_LANGUAGE_DETECTION_ALLOWED_LANGUAGES", "val", "EXTRA_LANGUAGE_SWITCH_ALLOWED_LANGUAGES", "val", "ERROR_CANNOT_CHECK_SUPPORT", "val", "ERROR_CANNOT_LISTEN_TO_DOWNLOAD_EVENTS", "val", "getCharSequenceText", "val", "getVoiceName", "val", "getVoices", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: TextToSpeech = x; val a1: SpeechRecognizer = x; val a2: RecognizerIntent = x; val a3: RecognitionListener = x; val a4: UtteranceProgressListener = x; val a5: RecognitionService = x; val a6: Voice = x; val a7: TtsSpan = x; val a8: createSpeechRecognizer = x; val a9: isRecognitionAvailable = x; val a10: startListening = x; val a11: stopListening = x; val a12: setRecognitionListener = x; val a13: synthesizeToFile = x; val a14: playSilentUtterance = x; val a15: setSpeechRate = x; val a16: QUEUE_FLUSH = x; val a17: QUEUE_ADD = x; val a18: ACTION_RECOGNIZE_SPEECH = x; val a19: ACTION_VOICE_SEARCH_HANDS_FREE = x; val a20: EXTRA_LANGUAGE_MODEL = x; val a21: LANGUAGE_MODEL_FREE_FORM = x; val a22: LANGUAGE_MODEL_WEB_SEARCH = x; val a23: EXTRA_PROMPT = x; val a24: EXTRA_PARTIAL_RESULTS = x; val a25: EXTRA_CONFIDENCE_SCORES = x; val a26: onReadyForSpeech = x; val a27: onBeginningOfSpeech = x; val a28: onRmsChanged = x; val a29: onBufferReceived = x; val a30: onEndOfSpeech = x; val a31: onPartialResults = x; val a32: SynthesisCallback = x; val a33: SynthesisRequest = x; val a34: TextToSpeechService = x; val a35: setOnUtteranceProgressListener = x; val a36: addEarcon = x; val a37: playEarcon = x; val a38: getMaxSpeechInputLength = x; val a39: getDefaultEngine = x; val a40: getAvailableLanguages = x; val a41: setEngineByPackageName = x; val a42: isLanguageAvailable = x; val a43: getDefaultVoice = x; val a44: LANG_AVAILABLE = x; val a45: LANG_COUNTRY_AVAILABLE = x; val a46: LANG_COUNTRY_VAR_AVAILABLE = x; val a47: LANG_MISSING_DATA = x; val a48: LANG_NOT_SUPPORTED = x; val a49: ERROR_INVALID_REQUEST = x; val a50: ERROR_NOT_INSTALLED_YET = x; val a51: ERROR_SYNTHESIS = x; val a52: ACTION_TTS_SERVICE = x; val a53: ACTION_CHECK_TTS_DATA = x; val a54: EXTRA_CHECK_VOICE_DATA_FOR = x; val a55: EXTRA_VOICE_DATA_ROOT_DIRECTORY = x; val a56: EXTRA_VOICE_DATA_FILES = x; val a57: EXTRA_VOICE_DATA_FILES_INFO = x; val a58: CHECK_VOICE_DATA_PASS = x; val a59: CHECK_VOICE_DATA_FAIL = x; val a60: CHECK_VOICE_DATA_BAD_DATA = x; val a61: CHECK_VOICE_DATA_MISSING_DATA = x; val a62: CHECK_VOICE_DATA_MISSING_VOLUME = x; val a63: EXTRA_FEATURE_NETWORK_SYNTHESIS = x; val a64: EXTRA_FEATURE_EMBEDDED_SYNTHESIS = x; val a65: KEY_PARAM_UTTERANCE_ID = x; val a66: KEY_PARAM_SESSION_ID = x; val a67: KEY_PARAM_NETWORK_TIMEOUT_MS = x; val a68: KEY_PARAM_NETWORK_RETRIES_COUNT = x; val a69: onBeginSynthesis = x; val a70: onAudioAvailable = x; val a71: onRangeStart = x; val a72: isNetworkConnectionRequired = x; val a73: QUALITY_VERY_LOW = x; val a74: QUALITY_NORMAL = x; val a75: QUALITY_VERY_HIGH = x; val a76: LATENCY_VERY_LOW = x; val a77: LATENCY_LOW = x; val a78: LATENCY_NORMAL = x; val a79: LATENCY_HIGH = x; val a80: LATENCY_VERY_HIGH = x; val a81: onSynthesizeText = x; val a82: onIsLanguageAvailable = x; val a83: onGetDefaultVoiceNameFor = x; val a84: onIsValidVoiceName = x; val a85: onLoadVoice = x; val a86: EXTRA_RESULTS_PENDINGINTENT = x; val a87: EXTRA_RESULTS_PENDINGINTENT_BUNDLE = x; val a88: EXTRA_BIASING_STRINGS = x; val a89: RESULTS_RECOGNITION = x; val a90: EXTRA_DETECTED_LANGUAGE = x; val a91: EXTRA_HIDE_PARTIAL_TRAILING_PUNCTUATION = x; val a92: EXTRA_LANGUAGE_DETECTION_ALLOWED_LANGUAGES = x; val a93: EXTRA_LANGUAGE_SWITCH_ALLOWED_LANGUAGES = x; val a94: ERROR_CANNOT_CHECK_SUPPORT = x; val a95: ERROR_CANNOT_LISTEN_TO_DOWNLOAD_EVENTS = x; val a96: getCharSequenceText = x; val a97: getVoiceName = x; val a98: getVoices = x; val a99: speech = x; val a100: tts = x; val a101: voice = x; val a102: android = x; val a103: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: TextToSpeech = x; val a1: SpeechRecognizer = x; val a2: RecognizerIntent = x; val a3: RecognitionListener = x; val a4: UtteranceProgressListener = x; val a5: RecognitionService = x; val a6: Voice = x; val a7: TtsSpan = x; val a8: createSpeechRecognizer = x; val a9: isRecognitionAvailable = x; val a10: startListening = x; val a11: stopListening = x; val a12: setRecognitionListener = x; val a13: synthesizeToFile = x; val a14: playSilentUtterance = x; val a15: setSpeechRate = x; val a16: QUEUE_FLUSH = x; val a17: QUEUE_ADD = x; val a18: ACTION_RECOGNIZE_SPEECH = x; val a19: ACTION_VOICE_SEARCH_HANDS_FREE = x; val a20: EXTRA_LANGUAGE_MODEL = x; val a21: LANGUAGE_MODEL_FREE_FORM = x; val a22: LANGUAGE_MODEL_WEB_SEARCH = x; val a23: EXTRA_PROMPT = x; val a24: EXTRA_PARTIAL_RESULTS = x; val a25: EXTRA_CONFIDENCE_SCORES = x; val a26: onReadyForSpeech = x; val a27: onBeginningOfSpeech = x; val a28: onRmsChanged = x; val a29: onBufferReceived = x; val a30: onEndOfSpeech = x; val a31: onPartialResults = x; val a32: SynthesisCallback = x; val a33: SynthesisRequest = x; val a34: TextToSpeechService = x; val a35: setOnUtteranceProgressListener = x; val a36: addEarcon = x; val a37: playEarcon = x; val a38: getMaxSpeechInputLength = x; val a39: getDefaultEngine = x; val a40: getAvailableLanguages = x; val a41: setEngineByPackageName = x; val a42: isLanguageAvailable = x; val a43: getDefaultVoice = x; val a44: LANG_AVAILABLE = x; val a45: LANG_COUNTRY_AVAILABLE = x; val a46: LANG_COUNTRY_VAR_AVAILABLE = x; val a47: LANG_MISSING_DATA = x; val a48: LANG_NOT_SUPPORTED = x; val a49: ERROR_INVALID_REQUEST = x; val a50: ERROR_NOT_INSTALLED_YET = x; val a51: ERROR_SYNTHESIS = x; val a52: ACTION_TTS_SERVICE = x; val a53: ACTION_CHECK_TTS_DATA = x; val a54: EXTRA_CHECK_VOICE_DATA_FOR = x; val a55: EXTRA_VOICE_DATA_ROOT_DIRECTORY = x; val a56: EXTRA_VOICE_DATA_FILES = x; val a57: EXTRA_VOICE_DATA_FILES_INFO = x; val a58: CHECK_VOICE_DATA_PASS = x; val a59: CHECK_VOICE_DATA_FAIL = x; val a60: CHECK_VOICE_DATA_BAD_DATA = x; val a61: CHECK_VOICE_DATA_MISSING_DATA = x; val a62: CHECK_VOICE_DATA_MISSING_VOLUME = x; val a63: EXTRA_FEATURE_NETWORK_SYNTHESIS = x; val a64: EXTRA_FEATURE_EMBEDDED_SYNTHESIS = x; val a65: KEY_PARAM_UTTERANCE_ID = x; val a66: KEY_PARAM_SESSION_ID = x; val a67: KEY_PARAM_NETWORK_TIMEOUT_MS = x; val a68: KEY_PARAM_NETWORK_RETRIES_COUNT = x; val a69: onBeginSynthesis = x; val a70: onAudioAvailable = x; val a71: onRangeStart = x; val a72: isNetworkConnectionRequired = x; val a73: QUALITY_VERY_LOW = x; val a74: QUALITY_NORMAL = x; val a75: QUALITY_VERY_HIGH = x; val a76: LATENCY_VERY_LOW = x; val a77: LATENCY_LOW = x; val a78: LATENCY_NORMAL = x; val a79: LATENCY_HIGH = x; val a80: LATENCY_VERY_HIGH = x; val a81: onSynthesizeText = x; val a82: onIsLanguageAvailable = x; val a83: onGetDefaultVoiceNameFor = x; val a84: onIsValidVoiceName = x; val a85: onLoadVoice = x; val a86: EXTRA_RESULTS_PENDINGINTENT = x; val a87: EXTRA_RESULTS_PENDINGINTENT_BUNDLE = x; val a88: EXTRA_BIASING_STRINGS = x; val a89: RESULTS_RECOGNITION = x; val a90: EXTRA_DETECTED_LANGUAGE = x; val a91: EXTRA_HIDE_PARTIAL_TRAILING_PUNCTUATION = x; val a92: EXTRA_LANGUAGE_DETECTION_ALLOWED_LANGUAGES = x; val a93: EXTRA_LANGUAGE_SWITCH_ALLOWED_LANGUAGES = x; val a94: ERROR_CANNOT_CHECK_SUPPORT = x; val a95: ERROR_CANNOT_LISTEN_TO_DOWNLOAD_EVENTS = x; val a96: getCharSequenceText = x; val a97: getVoiceName = x; val a98: getVoices = x; val a99: speech = x; val a100: tts = x; val a101: voice = x; val a102: android = x; val a103: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "onStart", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: speech = x; val a1: tts = x; val a2: voice = x; val a3: recognizer = x; val a4: utterance = x; val a5: speak = x; val a6: setLanguage = x; val a7: setPitch = x; val a8: setVoice = x; val a9: getVoice = x; val a10: getFeatures = x; val a11: getQuality = x; val a12: getLatency = x; val a13: isSpeaking = x; val a14: addSpeech = x; val a15: ACTION_WEB_SEARCH = x; val a16: EXTRA_LANGUAGE = x; val a17: EXTRA_SECURE = x; val a18: EXTRA_CALLING_PACKAGE = x; val a19: EXTRA_AUDIO_SOURCE = x; val a20: CONFIDENCE_SCORES = x; val a21: beginSpeech = x; val a22: endOfSpeech = x; val a23: bufferReceived = x; val a24: rmsChanged = x; val a25: readyForSpeech = x; val a26: languageDetection = x; val a27: getSpeechRate = x; val a28: getPitch = x; val a29: onStart = x; val a30: onDone = x; val a31: onError = x; val a32: android = x; val a33: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: speech = x; val a1: tts = x; val a2: voice = x; val a3: recognizer = x; val a4: utterance = x; val a5: speak = x; val a6: setLanguage = x; val a7: setPitch = x; val a8: setVoice = x; val a9: getVoice = x; val a10: getFeatures = x; val a11: getQuality = x; val a12: getLatency = x; val a13: isSpeaking = x; val a14: addSpeech = x; val a15: ACTION_WEB_SEARCH = x; val a16: EXTRA_LANGUAGE = x; val a17: EXTRA_SECURE = x; val a18: EXTRA_CALLING_PACKAGE = x; val a19: EXTRA_AUDIO_SOURCE = x; val a20: CONFIDENCE_SCORES = x; val a21: beginSpeech = x; val a22: endOfSpeech = x; val a23: bufferReceived = x; val a24: rmsChanged = x; val a25: readyForSpeech = x; val a26: languageDetection = x; val a27: getSpeechRate = x; val a28: getPitch = x; val a29: onStart = x; val a30: onDone = x; val a31: onError = x; val a32: android = x; val a33: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("TextToSpeech", "null", "SpeechRecognizer", "null", "RecognizerIntent", "null", "RecognitionListener", "null", "UtteranceProgressListener", "null", "RecognitionService", "null", "Voice", "null", "TtsSpan", "null", "createSpeechRecognizer", "null", "isRecognitionAvailable", "null", "startListening", "null", "stopListening", "null", "setRecognitionListener", "null", "synthesizeToFile", "null", "playSilentUtterance", "null", "setSpeechRate", "null", "QUEUE_FLUSH", "null", "QUEUE_ADD", "null", "ACTION_RECOGNIZE_SPEECH", "null", "ACTION_VOICE_SEARCH_HANDS_FREE", "null", "EXTRA_LANGUAGE_MODEL", "null", "LANGUAGE_MODEL_FREE_FORM", "null", "LANGUAGE_MODEL_WEB_SEARCH", "null", "EXTRA_PROMPT", "null", "EXTRA_PARTIAL_RESULTS", "null", "EXTRA_CONFIDENCE_SCORES", "null", "onReadyForSpeech", "null", "onBeginningOfSpeech", "null", "onRmsChanged", "null", "onBufferReceived", "null", "onEndOfSpeech", "null", "onPartialResults", "null", "SynthesisCallback", "null", "SynthesisRequest", "null", "TextToSpeechService", "null", "setOnUtteranceProgressListener", "null", "addEarcon", "null", "playEarcon", "null", "getMaxSpeechInputLength", "null", "getDefaultEngine", "null", "getAvailableLanguages", "null", "setEngineByPackageName", "null", "isLanguageAvailable", "null", "getDefaultVoice", "null", "LANG_AVAILABLE", "null", "LANG_COUNTRY_AVAILABLE", "null", "LANG_COUNTRY_VAR_AVAILABLE", "null", "LANG_MISSING_DATA", "null", "LANG_NOT_SUPPORTED", "null", "ERROR_INVALID_REQUEST", "null", "ERROR_NOT_INSTALLED_YET", "null", "ERROR_SYNTHESIS", "null", "ACTION_TTS_SERVICE", "null", "ACTION_CHECK_TTS_DATA", "null", "EXTRA_CHECK_VOICE_DATA_FOR", "null", "EXTRA_VOICE_DATA_ROOT_DIRECTORY", "null", "EXTRA_VOICE_DATA_FILES", "null", "EXTRA_VOICE_DATA_FILES_INFO", "null", "CHECK_VOICE_DATA_PASS", "null", "CHECK_VOICE_DATA_FAIL", "null", "CHECK_VOICE_DATA_BAD_DATA", "null", "CHECK_VOICE_DATA_MISSING_DATA", "null", "CHECK_VOICE_DATA_MISSING_VOLUME", "null", "EXTRA_FEATURE_NETWORK_SYNTHESIS", "null", "EXTRA_FEATURE_EMBEDDED_SYNTHESIS", "null", "KEY_PARAM_UTTERANCE_ID", "null", "KEY_PARAM_SESSION_ID", "null", "KEY_PARAM_NETWORK_TIMEOUT_MS", "null", "KEY_PARAM_NETWORK_RETRIES_COUNT", "null", "onBeginSynthesis", "null", "onAudioAvailable", "null", "onRangeStart", "null", "isNetworkConnectionRequired", "null", "QUALITY_VERY_LOW", "null", "QUALITY_NORMAL", "null", "QUALITY_VERY_HIGH", "null", "LATENCY_VERY_LOW", "null", "LATENCY_LOW", "null", "LATENCY_NORMAL", "null", "LATENCY_HIGH", "null", "LATENCY_VERY_HIGH", "null", "onSynthesizeText", "null", "onIsLanguageAvailable", "null", "onGetDefaultVoiceNameFor", "null", "onIsValidVoiceName", "null", "onLoadVoice", "null", "EXTRA_RESULTS_PENDINGINTENT", "null", "EXTRA_RESULTS_PENDINGINTENT_BUNDLE", "null", "EXTRA_BIASING_STRINGS", "null", "RESULTS_RECOGNITION", "null", "EXTRA_DETECTED_LANGUAGE", "null", "EXTRA_HIDE_PARTIAL_TRAILING_PUNCTUATION", "null", "EXTRA_LANGUAGE_DETECTION_ALLOWED_LANGUAGES", "null", "EXTRA_LANGUAGE_SWITCH_ALLOWED_LANGUAGES", "null", "ERROR_CANNOT_CHECK_SUPPORT", "null", "ERROR_CANNOT_LISTEN_TO_DOWNLOAD_EVENTS", "null", "getCharSequenceText", "null", "getVoiceName", "null", "getVoices", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("TextToSpeech a0 = null; SpeechRecognizer a1 = null; RecognizerIntent a2 = null; RecognitionListener a3 = null; UtteranceProgressListener a4 = null; RecognitionService a5 = null; Voice a6 = null; TtsSpan a7 = null; createSpeechRecognizer a8 = null; isRecognitionAvailable a9 = null; startListening a10 = null; stopListening a11 = null; setRecognitionListener a12 = null; synthesizeToFile a13 = null; playSilentUtterance a14 = null; setSpeechRate a15 = null; QUEUE_FLUSH a16 = null; QUEUE_ADD a17 = null; ACTION_RECOGNIZE_SPEECH a18 = null; ACTION_VOICE_SEARCH_HANDS_FREE a19 = null; EXTRA_LANGUAGE_MODEL a20 = null; LANGUAGE_MODEL_FREE_FORM a21 = null; LANGUAGE_MODEL_WEB_SEARCH a22 = null; EXTRA_PROMPT a23 = null; EXTRA_PARTIAL_RESULTS a24 = null; EXTRA_CONFIDENCE_SCORES a25 = null; onReadyForSpeech a26 = null; onBeginningOfSpeech a27 = null; onRmsChanged a28 = null; onBufferReceived a29 = null; onEndOfSpeech a30 = null; onPartialResults a31 = null; SynthesisCallback a32 = null; SynthesisRequest a33 = null; TextToSpeechService a34 = null; setOnUtteranceProgressListener a35 = null; addEarcon a36 = null; playEarcon a37 = null; getMaxSpeechInputLength a38 = null; getDefaultEngine a39 = null; getAvailableLanguages a40 = null; setEngineByPackageName a41 = null; isLanguageAvailable a42 = null; getDefaultVoice a43 = null; LANG_AVAILABLE a44 = null; LANG_COUNTRY_AVAILABLE a45 = null; LANG_COUNTRY_VAR_AVAILABLE a46 = null; LANG_MISSING_DATA a47 = null; LANG_NOT_SUPPORTED a48 = null; ERROR_INVALID_REQUEST a49 = null; ERROR_NOT_INSTALLED_YET a50 = null; ERROR_SYNTHESIS a51 = null; ACTION_TTS_SERVICE a52 = null; ACTION_CHECK_TTS_DATA a53 = null; EXTRA_CHECK_VOICE_DATA_FOR a54 = null; EXTRA_VOICE_DATA_ROOT_DIRECTORY a55 = null; EXTRA_VOICE_DATA_FILES a56 = null; EXTRA_VOICE_DATA_FILES_INFO a57 = null; CHECK_VOICE_DATA_PASS a58 = null; CHECK_VOICE_DATA_FAIL a59 = null; CHECK_VOICE_DATA_BAD_DATA a60 = null; CHECK_VOICE_DATA_MISSING_DATA a61 = null; CHECK_VOICE_DATA_MISSING_VOLUME a62 = null; EXTRA_FEATURE_NETWORK_SYNTHESIS a63 = null; EXTRA_FEATURE_EMBEDDED_SYNTHESIS a64 = null; KEY_PARAM_UTTERANCE_ID a65 = null; KEY_PARAM_SESSION_ID a66 = null; KEY_PARAM_NETWORK_TIMEOUT_MS a67 = null; KEY_PARAM_NETWORK_RETRIES_COUNT a68 = null; onBeginSynthesis a69 = null; onAudioAvailable a70 = null; onRangeStart a71 = null; isNetworkConnectionRequired a72 = null; QUALITY_VERY_LOW a73 = null; QUALITY_NORMAL a74 = null; QUALITY_VERY_HIGH a75 = null; LATENCY_VERY_LOW a76 = null; LATENCY_LOW a77 = null; LATENCY_NORMAL a78 = null; LATENCY_HIGH a79 = null; LATENCY_VERY_HIGH a80 = null; onSynthesizeText a81 = null; onIsLanguageAvailable a82 = null; onGetDefaultVoiceNameFor a83 = null; onIsValidVoiceName a84 = null; onLoadVoice a85 = null; EXTRA_RESULTS_PENDINGINTENT a86 = null; EXTRA_RESULTS_PENDINGINTENT_BUNDLE a87 = null; EXTRA_BIASING_STRINGS a88 = null; RESULTS_RECOGNITION a89 = null; EXTRA_DETECTED_LANGUAGE a90 = null; EXTRA_HIDE_PARTIAL_TRAILING_PUNCTUATION a91 = null; EXTRA_LANGUAGE_DETECTION_ALLOWED_LANGUAGES a92 = null; EXTRA_LANGUAGE_SWITCH_ALLOWED_LANGUAGES a93 = null; ERROR_CANNOT_CHECK_SUPPORT a94 = null; ERROR_CANNOT_LISTEN_TO_DOWNLOAD_EVENTS a95 = null; getCharSequenceText a96 = null; getVoiceName a97 = null; getVoices a98 = null; speech a99 = null; tts a100 = null; voice a101 = null; android a102 = null; androidx a103 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("TextToSpeech a0 = null; SpeechRecognizer a1 = null; RecognizerIntent a2 = null; RecognitionListener a3 = null; UtteranceProgressListener a4 = null; RecognitionService a5 = null; Voice a6 = null; TtsSpan a7 = null; createSpeechRecognizer a8 = null; isRecognitionAvailable a9 = null; startListening a10 = null; stopListening a11 = null; setRecognitionListener a12 = null; synthesizeToFile a13 = null; playSilentUtterance a14 = null; setSpeechRate a15 = null; QUEUE_FLUSH a16 = null; QUEUE_ADD a17 = null; ACTION_RECOGNIZE_SPEECH a18 = null; ACTION_VOICE_SEARCH_HANDS_FREE a19 = null; EXTRA_LANGUAGE_MODEL a20 = null; LANGUAGE_MODEL_FREE_FORM a21 = null; LANGUAGE_MODEL_WEB_SEARCH a22 = null; EXTRA_PROMPT a23 = null; EXTRA_PARTIAL_RESULTS a24 = null; EXTRA_CONFIDENCE_SCORES a25 = null; onReadyForSpeech a26 = null; onBeginningOfSpeech a27 = null; onRmsChanged a28 = null; onBufferReceived a29 = null; onEndOfSpeech a30 = null; onPartialResults a31 = null; SynthesisCallback a32 = null; SynthesisRequest a33 = null; TextToSpeechService a34 = null; setOnUtteranceProgressListener a35 = null; addEarcon a36 = null; playEarcon a37 = null; getMaxSpeechInputLength a38 = null; getDefaultEngine a39 = null; getAvailableLanguages a40 = null; setEngineByPackageName a41 = null; isLanguageAvailable a42 = null; getDefaultVoice a43 = null; LANG_AVAILABLE a44 = null; LANG_COUNTRY_AVAILABLE a45 = null; LANG_COUNTRY_VAR_AVAILABLE a46 = null; LANG_MISSING_DATA a47 = null; LANG_NOT_SUPPORTED a48 = null; ERROR_INVALID_REQUEST a49 = null; ERROR_NOT_INSTALLED_YET a50 = null; ERROR_SYNTHESIS a51 = null; ACTION_TTS_SERVICE a52 = null; ACTION_CHECK_TTS_DATA a53 = null; EXTRA_CHECK_VOICE_DATA_FOR a54 = null; EXTRA_VOICE_DATA_ROOT_DIRECTORY a55 = null; EXTRA_VOICE_DATA_FILES a56 = null; EXTRA_VOICE_DATA_FILES_INFO a57 = null; CHECK_VOICE_DATA_PASS a58 = null; CHECK_VOICE_DATA_FAIL a59 = null; CHECK_VOICE_DATA_BAD_DATA a60 = null; CHECK_VOICE_DATA_MISSING_DATA a61 = null; CHECK_VOICE_DATA_MISSING_VOLUME a62 = null; EXTRA_FEATURE_NETWORK_SYNTHESIS a63 = null; EXTRA_FEATURE_EMBEDDED_SYNTHESIS a64 = null; KEY_PARAM_UTTERANCE_ID a65 = null; KEY_PARAM_SESSION_ID a66 = null; KEY_PARAM_NETWORK_TIMEOUT_MS a67 = null; KEY_PARAM_NETWORK_RETRIES_COUNT a68 = null; onBeginSynthesis a69 = null; onAudioAvailable a70 = null; onRangeStart a71 = null; isNetworkConnectionRequired a72 = null; QUALITY_VERY_LOW a73 = null; QUALITY_NORMAL a74 = null; QUALITY_VERY_HIGH a75 = null; LATENCY_VERY_LOW a76 = null; LATENCY_LOW a77 = null; LATENCY_NORMAL a78 = null; LATENCY_HIGH a79 = null; LATENCY_VERY_HIGH a80 = null; onSynthesizeText a81 = null; onIsLanguageAvailable a82 = null; onGetDefaultVoiceNameFor a83 = null; onIsValidVoiceName a84 = null; onLoadVoice a85 = null; EXTRA_RESULTS_PENDINGINTENT a86 = null; EXTRA_RESULTS_PENDINGINTENT_BUNDLE a87 = null; EXTRA_BIASING_STRINGS a88 = null; RESULTS_RECOGNITION a89 = null; EXTRA_DETECTED_LANGUAGE a90 = null; EXTRA_HIDE_PARTIAL_TRAILING_PUNCTUATION a91 = null; EXTRA_LANGUAGE_DETECTION_ALLOWED_LANGUAGES a92 = null; EXTRA_LANGUAGE_SWITCH_ALLOWED_LANGUAGES a93 = null; ERROR_CANNOT_CHECK_SUPPORT a94 = null; ERROR_CANNOT_LISTEN_TO_DOWNLOAD_EVENTS a95 = null; getCharSequenceText a96 = null; getVoiceName a97 = null; getVoices a98 = null; speech a99 = null; tts a100 = null; voice a101 = null; android a102 = null; androidx a103 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "onStart", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("speech a0 = null; tts a1 = null; voice a2 = null; recognizer a3 = null; utterance a4 = null; speak a5 = null; setLanguage a6 = null; setPitch a7 = null; setVoice a8 = null; getVoice a9 = null; getFeatures a10 = null; getQuality a11 = null; getLatency a12 = null; isSpeaking a13 = null; addSpeech a14 = null; ACTION_WEB_SEARCH a15 = null; EXTRA_LANGUAGE a16 = null; EXTRA_SECURE a17 = null; EXTRA_CALLING_PACKAGE a18 = null; EXTRA_AUDIO_SOURCE a19 = null; CONFIDENCE_SCORES a20 = null; beginSpeech a21 = null; endOfSpeech a22 = null; bufferReceived a23 = null; rmsChanged a24 = null; readyForSpeech a25 = null; languageDetection a26 = null; getSpeechRate a27 = null; getPitch a28 = null; onStart a29 = null; onDone a30 = null; onError a31 = null; android a32 = null; androidx a33 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("speech a0 = null; tts a1 = null; voice a2 = null; recognizer a3 = null; utterance a4 = null; speak a5 = null; setLanguage a6 = null; setPitch a7 = null; setVoice a8 = null; getVoice a9 = null; getFeatures a10 = null; getQuality a11 = null; getLatency a12 = null; isSpeaking a13 = null; addSpeech a14 = null; ACTION_WEB_SEARCH a15 = null; EXTRA_LANGUAGE a16 = null; EXTRA_SECURE a17 = null; EXTRA_CALLING_PACKAGE a18 = null; EXTRA_AUDIO_SOURCE a19 = null; CONFIDENCE_SCORES a20 = null; beginSpeech a21 = null; endOfSpeech a22 = null; bufferReceived a23 = null; rmsChanged a24 = null; readyForSpeech a25 = null; languageDetection a26 = null; getSpeechRate a27 = null; getPitch a28 = null; onStart a29 = null; onDone a30 = null; onError a31 = null; android a32 = null; androidx a33 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "TextToSpeech", "null", "val", "SpeechRecognizer", "null", "val", "RecognizerIntent", "null", "val", "RecognitionListener", "null", "val", "UtteranceProgressListener", "null", "val", "RecognitionService", "null", "val", "Voice", "null", "val", "TtsSpan", "null", "val", "createSpeechRecognizer", "null", "val", "isRecognitionAvailable", "null", "val", "startListening", "null", "val", "stopListening", "null", "val", "setRecognitionListener", "null", "val", "synthesizeToFile", "null", "val", "playSilentUtterance", "null", "val", "setSpeechRate", "null", "val", "QUEUE_FLUSH", "null", "val", "QUEUE_ADD", "null", "val", "ACTION_RECOGNIZE_SPEECH", "null", "val", "ACTION_VOICE_SEARCH_HANDS_FREE", "null", "val", "EXTRA_LANGUAGE_MODEL", "null", "val", "LANGUAGE_MODEL_FREE_FORM", "null", "val", "LANGUAGE_MODEL_WEB_SEARCH", "null", "val", "EXTRA_PROMPT", "null", "val", "EXTRA_PARTIAL_RESULTS", "null", "val", "EXTRA_CONFIDENCE_SCORES", "null", "val", "onReadyForSpeech", "null", "val", "onBeginningOfSpeech", "null", "val", "onRmsChanged", "null", "val", "onBufferReceived", "null", "val", "onEndOfSpeech", "null", "val", "onPartialResults", "null", "val", "SynthesisCallback", "null", "val", "SynthesisRequest", "null", "val", "TextToSpeechService", "null", "val", "setOnUtteranceProgressListener", "null", "val", "addEarcon", "null", "val", "playEarcon", "null", "val", "getMaxSpeechInputLength", "null", "val", "getDefaultEngine", "null", "val", "getAvailableLanguages", "null", "val", "setEngineByPackageName", "null", "val", "isLanguageAvailable", "null", "val", "getDefaultVoice", "null", "val", "LANG_AVAILABLE", "null", "val", "LANG_COUNTRY_AVAILABLE", "null", "val", "LANG_COUNTRY_VAR_AVAILABLE", "null", "val", "LANG_MISSING_DATA", "null", "val", "LANG_NOT_SUPPORTED", "null", "val", "ERROR_INVALID_REQUEST", "null", "val", "ERROR_NOT_INSTALLED_YET", "null", "val", "ERROR_SYNTHESIS", "null", "val", "ACTION_TTS_SERVICE", "null", "val", "ACTION_CHECK_TTS_DATA", "null", "val", "EXTRA_CHECK_VOICE_DATA_FOR", "null", "val", "EXTRA_VOICE_DATA_ROOT_DIRECTORY", "null", "val", "EXTRA_VOICE_DATA_FILES", "null", "val", "EXTRA_VOICE_DATA_FILES_INFO", "null", "val", "CHECK_VOICE_DATA_PASS", "null", "val", "CHECK_VOICE_DATA_FAIL", "null", "val", "CHECK_VOICE_DATA_BAD_DATA", "null", "val", "CHECK_VOICE_DATA_MISSING_DATA", "null", "val", "CHECK_VOICE_DATA_MISSING_VOLUME", "null", "val", "EXTRA_FEATURE_NETWORK_SYNTHESIS", "null", "val", "EXTRA_FEATURE_EMBEDDED_SYNTHESIS", "null", "val", "KEY_PARAM_UTTERANCE_ID", "null", "val", "KEY_PARAM_SESSION_ID", "null", "val", "KEY_PARAM_NETWORK_TIMEOUT_MS", "null", "val", "KEY_PARAM_NETWORK_RETRIES_COUNT", "null", "val", "onBeginSynthesis", "null", "val", "onAudioAvailable", "null", "val", "onRangeStart", "null", "val", "isNetworkConnectionRequired", "null", "val", "QUALITY_VERY_LOW", "null", "val", "QUALITY_NORMAL", "null", "val", "QUALITY_VERY_HIGH", "null", "val", "LATENCY_VERY_LOW", "null", "val", "LATENCY_LOW", "null", "val", "LATENCY_NORMAL", "null", "val", "LATENCY_HIGH", "null", "val", "LATENCY_VERY_HIGH", "null", "val", "onSynthesizeText", "null", "val", "onIsLanguageAvailable", "null", "val", "onGetDefaultVoiceNameFor", "null", "val", "onIsValidVoiceName", "null", "val", "onLoadVoice", "null", "val", "EXTRA_RESULTS_PENDINGINTENT", "null", "val", "EXTRA_RESULTS_PENDINGINTENT_BUNDLE", "null", "val", "EXTRA_BIASING_STRINGS", "null", "val", "RESULTS_RECOGNITION", "null", "val", "EXTRA_DETECTED_LANGUAGE", "null", "val", "EXTRA_HIDE_PARTIAL_TRAILING_PUNCTUATION", "null", "val", "EXTRA_LANGUAGE_DETECTION_ALLOWED_LANGUAGES", "null", "val", "EXTRA_LANGUAGE_SWITCH_ALLOWED_LANGUAGES", "null", "val", "ERROR_CANNOT_CHECK_SUPPORT", "null", "val", "ERROR_CANNOT_LISTEN_TO_DOWNLOAD_EVENTS", "null", "val", "getCharSequenceText", "null", "val", "getVoiceName", "null", "val", "getVoices", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: TextToSpeech = null; val a1: SpeechRecognizer = null; val a2: RecognizerIntent = null; val a3: RecognitionListener = null; val a4: UtteranceProgressListener = null; val a5: RecognitionService = null; val a6: Voice = null; val a7: TtsSpan = null; val a8: createSpeechRecognizer = null; val a9: isRecognitionAvailable = null; val a10: startListening = null; val a11: stopListening = null; val a12: setRecognitionListener = null; val a13: synthesizeToFile = null; val a14: playSilentUtterance = null; val a15: setSpeechRate = null; val a16: QUEUE_FLUSH = null; val a17: QUEUE_ADD = null; val a18: ACTION_RECOGNIZE_SPEECH = null; val a19: ACTION_VOICE_SEARCH_HANDS_FREE = null; val a20: EXTRA_LANGUAGE_MODEL = null; val a21: LANGUAGE_MODEL_FREE_FORM = null; val a22: LANGUAGE_MODEL_WEB_SEARCH = null; val a23: EXTRA_PROMPT = null; val a24: EXTRA_PARTIAL_RESULTS = null; val a25: EXTRA_CONFIDENCE_SCORES = null; val a26: onReadyForSpeech = null; val a27: onBeginningOfSpeech = null; val a28: onRmsChanged = null; val a29: onBufferReceived = null; val a30: onEndOfSpeech = null; val a31: onPartialResults = null; val a32: SynthesisCallback = null; val a33: SynthesisRequest = null; val a34: TextToSpeechService = null; val a35: setOnUtteranceProgressListener = null; val a36: addEarcon = null; val a37: playEarcon = null; val a38: getMaxSpeechInputLength = null; val a39: getDefaultEngine = null; val a40: getAvailableLanguages = null; val a41: setEngineByPackageName = null; val a42: isLanguageAvailable = null; val a43: getDefaultVoice = null; val a44: LANG_AVAILABLE = null; val a45: LANG_COUNTRY_AVAILABLE = null; val a46: LANG_COUNTRY_VAR_AVAILABLE = null; val a47: LANG_MISSING_DATA = null; val a48: LANG_NOT_SUPPORTED = null; val a49: ERROR_INVALID_REQUEST = null; val a50: ERROR_NOT_INSTALLED_YET = null; val a51: ERROR_SYNTHESIS = null; val a52: ACTION_TTS_SERVICE = null; val a53: ACTION_CHECK_TTS_DATA = null; val a54: EXTRA_CHECK_VOICE_DATA_FOR = null; val a55: EXTRA_VOICE_DATA_ROOT_DIRECTORY = null; val a56: EXTRA_VOICE_DATA_FILES = null; val a57: EXTRA_VOICE_DATA_FILES_INFO = null; val a58: CHECK_VOICE_DATA_PASS = null; val a59: CHECK_VOICE_DATA_FAIL = null; val a60: CHECK_VOICE_DATA_BAD_DATA = null; val a61: CHECK_VOICE_DATA_MISSING_DATA = null; val a62: CHECK_VOICE_DATA_MISSING_VOLUME = null; val a63: EXTRA_FEATURE_NETWORK_SYNTHESIS = null; val a64: EXTRA_FEATURE_EMBEDDED_SYNTHESIS = null; val a65: KEY_PARAM_UTTERANCE_ID = null; val a66: KEY_PARAM_SESSION_ID = null; val a67: KEY_PARAM_NETWORK_TIMEOUT_MS = null; val a68: KEY_PARAM_NETWORK_RETRIES_COUNT = null; val a69: onBeginSynthesis = null; val a70: onAudioAvailable = null; val a71: onRangeStart = null; val a72: isNetworkConnectionRequired = null; val a73: QUALITY_VERY_LOW = null; val a74: QUALITY_NORMAL = null; val a75: QUALITY_VERY_HIGH = null; val a76: LATENCY_VERY_LOW = null; val a77: LATENCY_LOW = null; val a78: LATENCY_NORMAL = null; val a79: LATENCY_HIGH = null; val a80: LATENCY_VERY_HIGH = null; val a81: onSynthesizeText = null; val a82: onIsLanguageAvailable = null; val a83: onGetDefaultVoiceNameFor = null; val a84: onIsValidVoiceName = null; val a85: onLoadVoice = null; val a86: EXTRA_RESULTS_PENDINGINTENT = null; val a87: EXTRA_RESULTS_PENDINGINTENT_BUNDLE = null; val a88: EXTRA_BIASING_STRINGS = null; val a89: RESULTS_RECOGNITION = null; val a90: EXTRA_DETECTED_LANGUAGE = null; val a91: EXTRA_HIDE_PARTIAL_TRAILING_PUNCTUATION = null; val a92: EXTRA_LANGUAGE_DETECTION_ALLOWED_LANGUAGES = null; val a93: EXTRA_LANGUAGE_SWITCH_ALLOWED_LANGUAGES = null; val a94: ERROR_CANNOT_CHECK_SUPPORT = null; val a95: ERROR_CANNOT_LISTEN_TO_DOWNLOAD_EVENTS = null; val a96: getCharSequenceText = null; val a97: getVoiceName = null; val a98: getVoices = null; val a99: speech = null; val a100: tts = null; val a101: voice = null; val a102: android = null; val a103: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: TextToSpeech = null; val a1: SpeechRecognizer = null; val a2: RecognizerIntent = null; val a3: RecognitionListener = null; val a4: UtteranceProgressListener = null; val a5: RecognitionService = null; val a6: Voice = null; val a7: TtsSpan = null; val a8: createSpeechRecognizer = null; val a9: isRecognitionAvailable = null; val a10: startListening = null; val a11: stopListening = null; val a12: setRecognitionListener = null; val a13: synthesizeToFile = null; val a14: playSilentUtterance = null; val a15: setSpeechRate = null; val a16: QUEUE_FLUSH = null; val a17: QUEUE_ADD = null; val a18: ACTION_RECOGNIZE_SPEECH = null; val a19: ACTION_VOICE_SEARCH_HANDS_FREE = null; val a20: EXTRA_LANGUAGE_MODEL = null; val a21: LANGUAGE_MODEL_FREE_FORM = null; val a22: LANGUAGE_MODEL_WEB_SEARCH = null; val a23: EXTRA_PROMPT = null; val a24: EXTRA_PARTIAL_RESULTS = null; val a25: EXTRA_CONFIDENCE_SCORES = null; val a26: onReadyForSpeech = null; val a27: onBeginningOfSpeech = null; val a28: onRmsChanged = null; val a29: onBufferReceived = null; val a30: onEndOfSpeech = null; val a31: onPartialResults = null; val a32: SynthesisCallback = null; val a33: SynthesisRequest = null; val a34: TextToSpeechService = null; val a35: setOnUtteranceProgressListener = null; val a36: addEarcon = null; val a37: playEarcon = null; val a38: getMaxSpeechInputLength = null; val a39: getDefaultEngine = null; val a40: getAvailableLanguages = null; val a41: setEngineByPackageName = null; val a42: isLanguageAvailable = null; val a43: getDefaultVoice = null; val a44: LANG_AVAILABLE = null; val a45: LANG_COUNTRY_AVAILABLE = null; val a46: LANG_COUNTRY_VAR_AVAILABLE = null; val a47: LANG_MISSING_DATA = null; val a48: LANG_NOT_SUPPORTED = null; val a49: ERROR_INVALID_REQUEST = null; val a50: ERROR_NOT_INSTALLED_YET = null; val a51: ERROR_SYNTHESIS = null; val a52: ACTION_TTS_SERVICE = null; val a53: ACTION_CHECK_TTS_DATA = null; val a54: EXTRA_CHECK_VOICE_DATA_FOR = null; val a55: EXTRA_VOICE_DATA_ROOT_DIRECTORY = null; val a56: EXTRA_VOICE_DATA_FILES = null; val a57: EXTRA_VOICE_DATA_FILES_INFO = null; val a58: CHECK_VOICE_DATA_PASS = null; val a59: CHECK_VOICE_DATA_FAIL = null; val a60: CHECK_VOICE_DATA_BAD_DATA = null; val a61: CHECK_VOICE_DATA_MISSING_DATA = null; val a62: CHECK_VOICE_DATA_MISSING_VOLUME = null; val a63: EXTRA_FEATURE_NETWORK_SYNTHESIS = null; val a64: EXTRA_FEATURE_EMBEDDED_SYNTHESIS = null; val a65: KEY_PARAM_UTTERANCE_ID = null; val a66: KEY_PARAM_SESSION_ID = null; val a67: KEY_PARAM_NETWORK_TIMEOUT_MS = null; val a68: KEY_PARAM_NETWORK_RETRIES_COUNT = null; val a69: onBeginSynthesis = null; val a70: onAudioAvailable = null; val a71: onRangeStart = null; val a72: isNetworkConnectionRequired = null; val a73: QUALITY_VERY_LOW = null; val a74: QUALITY_NORMAL = null; val a75: QUALITY_VERY_HIGH = null; val a76: LATENCY_VERY_LOW = null; val a77: LATENCY_LOW = null; val a78: LATENCY_NORMAL = null; val a79: LATENCY_HIGH = null; val a80: LATENCY_VERY_HIGH = null; val a81: onSynthesizeText = null; val a82: onIsLanguageAvailable = null; val a83: onGetDefaultVoiceNameFor = null; val a84: onIsValidVoiceName = null; val a85: onLoadVoice = null; val a86: EXTRA_RESULTS_PENDINGINTENT = null; val a87: EXTRA_RESULTS_PENDINGINTENT_BUNDLE = null; val a88: EXTRA_BIASING_STRINGS = null; val a89: RESULTS_RECOGNITION = null; val a90: EXTRA_DETECTED_LANGUAGE = null; val a91: EXTRA_HIDE_PARTIAL_TRAILING_PUNCTUATION = null; val a92: EXTRA_LANGUAGE_DETECTION_ALLOWED_LANGUAGES = null; val a93: EXTRA_LANGUAGE_SWITCH_ALLOWED_LANGUAGES = null; val a94: ERROR_CANNOT_CHECK_SUPPORT = null; val a95: ERROR_CANNOT_LISTEN_TO_DOWNLOAD_EVENTS = null; val a96: getCharSequenceText = null; val a97: getVoiceName = null; val a98: getVoices = null; val a99: speech = null; val a100: tts = null; val a101: voice = null; val a102: android = null; val a103: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "onStart", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: speech = null; val a1: tts = null; val a2: voice = null; val a3: recognizer = null; val a4: utterance = null; val a5: speak = null; val a6: setLanguage = null; val a7: setPitch = null; val a8: setVoice = null; val a9: getVoice = null; val a10: getFeatures = null; val a11: getQuality = null; val a12: getLatency = null; val a13: isSpeaking = null; val a14: addSpeech = null; val a15: ACTION_WEB_SEARCH = null; val a16: EXTRA_LANGUAGE = null; val a17: EXTRA_SECURE = null; val a18: EXTRA_CALLING_PACKAGE = null; val a19: EXTRA_AUDIO_SOURCE = null; val a20: CONFIDENCE_SCORES = null; val a21: beginSpeech = null; val a22: endOfSpeech = null; val a23: bufferReceived = null; val a24: rmsChanged = null; val a25: readyForSpeech = null; val a26: languageDetection = null; val a27: getSpeechRate = null; val a28: getPitch = null; val a29: onStart = null; val a30: onDone = null; val a31: onError = null; val a32: android = null; val a33: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: speech = null; val a1: tts = null; val a2: voice = null; val a3: recognizer = null; val a4: utterance = null; val a5: speak = null; val a6: setLanguage = null; val a7: setPitch = null; val a8: setVoice = null; val a9: getVoice = null; val a10: getFeatures = null; val a11: getQuality = null; val a12: getLatency = null; val a13: isSpeaking = null; val a14: addSpeech = null; val a15: ACTION_WEB_SEARCH = null; val a16: EXTRA_LANGUAGE = null; val a17: EXTRA_SECURE = null; val a18: EXTRA_CALLING_PACKAGE = null; val a19: EXTRA_AUDIO_SOURCE = null; val a20: CONFIDENCE_SCORES = null; val a21: beginSpeech = null; val a22: endOfSpeech = null; val a23: bufferReceived = null; val a24: rmsChanged = null; val a25: readyForSpeech = null; val a26: languageDetection = null; val a27: getSpeechRate = null; val a28: getPitch = null; val a29: onStart = null; val a30: onDone = null; val a31: onError = null; val a32: android = null; val a33: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun speechdeep448JsSwiftGroovyObjc() {
        // v0.1.448 speechdeep audit: JS SpeechRecognition and speechSynthesis dye as before, Swift AVSpeechSynthesizer dyes as before, Groovy SynthesisCallback dyes, ObjC AVSpeechSynthesizer dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "SpeechRecognition", "const", "speechSynthesis", "const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = SpeechRecognition; const a1 = speechSynthesis; const a2 = recognizer; const a3 = navigator; const a4 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = SpeechRecognition; const a1 = speechSynthesis; const a2 = recognizer; const a3 = navigator; const a4 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "SpeechRecognition", "const", "speechSynthesis", "const", "const", "navigator", "const", "window", "const", "true"),
            keywords("const a0 = SpeechRecognition; const a1 = speechSynthesis; const a2 = recognizer; const a3 = navigator; const a4 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = SpeechRecognition; const a1 = speechSynthesis; const a2 = recognizer; const a3 = navigator; const a4 = window; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "SpeechRecognition", "let", "speechSynthesis", "let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: SpeechRecognition = x; let a1: speechSynthesis = x; let a2: recognizer = x; let a3: navigator = x; let a4: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: SpeechRecognition = x; let a1: speechSynthesis = x; let a2: recognizer = x; let a3: navigator = x; let a4: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "SpeechRecognition", "let", "speechSynthesis", "let", "let", "navigator", "let", "window", "const", "boolean", "true"),
            keywords("let a0: SpeechRecognition = x; let a1: speechSynthesis = x; let a2: recognizer = x; let a3: navigator = x; let a4: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: SpeechRecognition = x; let a1: speechSynthesis = x; let a2: recognizer = x; let a3: navigator = x; let a4: window = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "AVSpeechSynthesizer", "var", "AVSpeechUtterance", "var", "SFSpeechRecognizer", "var", "var", "let", "true"),
            keywords("var a0: AVSpeechSynthesizer = x; var a1: AVSpeechUtterance = x; var a2: SFSpeechRecognizer = x; var a3: foundation = x; var a4: speech = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AVSpeechSynthesizer = x; var a1: AVSpeechUtterance = x; var a2: SFSpeechRecognizer = x; var a3: foundation = x; var a4: speech = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "AVSpeechSynthesizer", "var", "AVSpeechUtterance", "var", "SFSpeechRecognizer", "var", "var", "let", "true"),
            keywords("var a0: AVSpeechSynthesizer = x; var a1: AVSpeechUtterance = x; var a2: SFSpeechRecognizer = x; var a3: foundation = x; var a4: speech = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AVSpeechSynthesizer = x; var a1: AVSpeechUtterance = x; var a2: SFSpeechRecognizer = x; var a3: foundation = x; var a4: speech = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("TextToSpeech", "null", "SpeechRecognizer", "null", "RecognizerIntent", "null", "RecognitionListener", "null", "UtteranceProgressListener", "null", "RecognitionService", "null", "Voice", "null", "TtsSpan", "null", "createSpeechRecognizer", "null", "isRecognitionAvailable", "null", "startListening", "null", "stopListening", "null", "setRecognitionListener", "null", "synthesizeToFile", "null", "playSilentUtterance", "null", "setSpeechRate", "null", "QUEUE_FLUSH", "null", "QUEUE_ADD", "null", "ACTION_RECOGNIZE_SPEECH", "null", "ACTION_VOICE_SEARCH_HANDS_FREE", "null", "EXTRA_LANGUAGE_MODEL", "null", "LANGUAGE_MODEL_FREE_FORM", "null", "LANGUAGE_MODEL_WEB_SEARCH", "null", "EXTRA_PROMPT", "null", "EXTRA_PARTIAL_RESULTS", "null", "EXTRA_CONFIDENCE_SCORES", "null", "onReadyForSpeech", "null", "onBeginningOfSpeech", "null", "onRmsChanged", "null", "onBufferReceived", "null", "onEndOfSpeech", "null", "onPartialResults", "null", "SynthesisCallback", "null", "SynthesisRequest", "null", "TextToSpeechService", "null", "setOnUtteranceProgressListener", "null", "addEarcon", "null", "playEarcon", "null", "getMaxSpeechInputLength", "null", "getDefaultEngine", "null", "getAvailableLanguages", "null", "setEngineByPackageName", "null", "isLanguageAvailable", "null", "getDefaultVoice", "null", "LANG_AVAILABLE", "null", "LANG_COUNTRY_AVAILABLE", "null", "LANG_COUNTRY_VAR_AVAILABLE", "null", "LANG_MISSING_DATA", "null", "LANG_NOT_SUPPORTED", "null", "ERROR_INVALID_REQUEST", "null", "ERROR_NOT_INSTALLED_YET", "null", "ERROR_SYNTHESIS", "null", "ACTION_TTS_SERVICE", "null", "ACTION_CHECK_TTS_DATA", "null", "EXTRA_CHECK_VOICE_DATA_FOR", "null", "EXTRA_VOICE_DATA_ROOT_DIRECTORY", "null", "EXTRA_VOICE_DATA_FILES", "null", "EXTRA_VOICE_DATA_FILES_INFO", "null", "CHECK_VOICE_DATA_PASS", "null", "CHECK_VOICE_DATA_FAIL", "null", "CHECK_VOICE_DATA_BAD_DATA", "null", "CHECK_VOICE_DATA_MISSING_DATA", "null", "CHECK_VOICE_DATA_MISSING_VOLUME", "null", "EXTRA_FEATURE_NETWORK_SYNTHESIS", "null", "EXTRA_FEATURE_EMBEDDED_SYNTHESIS", "null", "KEY_PARAM_UTTERANCE_ID", "null", "KEY_PARAM_SESSION_ID", "null", "KEY_PARAM_NETWORK_TIMEOUT_MS", "null", "KEY_PARAM_NETWORK_RETRIES_COUNT", "null", "onBeginSynthesis", "null", "onAudioAvailable", "null", "onRangeStart", "null", "isNetworkConnectionRequired", "null", "QUALITY_VERY_LOW", "null", "QUALITY_NORMAL", "null", "QUALITY_VERY_HIGH", "null", "LATENCY_VERY_LOW", "null", "LATENCY_LOW", "null", "LATENCY_NORMAL", "null", "LATENCY_HIGH", "null", "LATENCY_VERY_HIGH", "null", "onSynthesizeText", "null", "onIsLanguageAvailable", "null", "onGetDefaultVoiceNameFor", "null", "onIsValidVoiceName", "null", "onLoadVoice", "null", "EXTRA_RESULTS_PENDINGINTENT", "null", "EXTRA_RESULTS_PENDINGINTENT_BUNDLE", "null", "EXTRA_BIASING_STRINGS", "null", "RESULTS_RECOGNITION", "null", "EXTRA_DETECTED_LANGUAGE", "null", "EXTRA_HIDE_PARTIAL_TRAILING_PUNCTUATION", "null", "EXTRA_LANGUAGE_DETECTION_ALLOWED_LANGUAGES", "null", "EXTRA_LANGUAGE_SWITCH_ALLOWED_LANGUAGES", "null", "ERROR_CANNOT_CHECK_SUPPORT", "null", "ERROR_CANNOT_LISTEN_TO_DOWNLOAD_EVENTS", "null", "getCharSequenceText", "null", "getVoiceName", "null", "getVoices", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("TextToSpeech a0 = null; SpeechRecognizer a1 = null; RecognizerIntent a2 = null; RecognitionListener a3 = null; UtteranceProgressListener a4 = null; RecognitionService a5 = null; Voice a6 = null; TtsSpan a7 = null; createSpeechRecognizer a8 = null; isRecognitionAvailable a9 = null; startListening a10 = null; stopListening a11 = null; setRecognitionListener a12 = null; synthesizeToFile a13 = null; playSilentUtterance a14 = null; setSpeechRate a15 = null; QUEUE_FLUSH a16 = null; QUEUE_ADD a17 = null; ACTION_RECOGNIZE_SPEECH a18 = null; ACTION_VOICE_SEARCH_HANDS_FREE a19 = null; EXTRA_LANGUAGE_MODEL a20 = null; LANGUAGE_MODEL_FREE_FORM a21 = null; LANGUAGE_MODEL_WEB_SEARCH a22 = null; EXTRA_PROMPT a23 = null; EXTRA_PARTIAL_RESULTS a24 = null; EXTRA_CONFIDENCE_SCORES a25 = null; onReadyForSpeech a26 = null; onBeginningOfSpeech a27 = null; onRmsChanged a28 = null; onBufferReceived a29 = null; onEndOfSpeech a30 = null; onPartialResults a31 = null; SynthesisCallback a32 = null; SynthesisRequest a33 = null; TextToSpeechService a34 = null; setOnUtteranceProgressListener a35 = null; addEarcon a36 = null; playEarcon a37 = null; getMaxSpeechInputLength a38 = null; getDefaultEngine a39 = null; getAvailableLanguages a40 = null; setEngineByPackageName a41 = null; isLanguageAvailable a42 = null; getDefaultVoice a43 = null; LANG_AVAILABLE a44 = null; LANG_COUNTRY_AVAILABLE a45 = null; LANG_COUNTRY_VAR_AVAILABLE a46 = null; LANG_MISSING_DATA a47 = null; LANG_NOT_SUPPORTED a48 = null; ERROR_INVALID_REQUEST a49 = null; ERROR_NOT_INSTALLED_YET a50 = null; ERROR_SYNTHESIS a51 = null; ACTION_TTS_SERVICE a52 = null; ACTION_CHECK_TTS_DATA a53 = null; EXTRA_CHECK_VOICE_DATA_FOR a54 = null; EXTRA_VOICE_DATA_ROOT_DIRECTORY a55 = null; EXTRA_VOICE_DATA_FILES a56 = null; EXTRA_VOICE_DATA_FILES_INFO a57 = null; CHECK_VOICE_DATA_PASS a58 = null; CHECK_VOICE_DATA_FAIL a59 = null; CHECK_VOICE_DATA_BAD_DATA a60 = null; CHECK_VOICE_DATA_MISSING_DATA a61 = null; CHECK_VOICE_DATA_MISSING_VOLUME a62 = null; EXTRA_FEATURE_NETWORK_SYNTHESIS a63 = null; EXTRA_FEATURE_EMBEDDED_SYNTHESIS a64 = null; KEY_PARAM_UTTERANCE_ID a65 = null; KEY_PARAM_SESSION_ID a66 = null; KEY_PARAM_NETWORK_TIMEOUT_MS a67 = null; KEY_PARAM_NETWORK_RETRIES_COUNT a68 = null; onBeginSynthesis a69 = null; onAudioAvailable a70 = null; onRangeStart a71 = null; isNetworkConnectionRequired a72 = null; QUALITY_VERY_LOW a73 = null; QUALITY_NORMAL a74 = null; QUALITY_VERY_HIGH a75 = null; LATENCY_VERY_LOW a76 = null; LATENCY_LOW a77 = null; LATENCY_NORMAL a78 = null; LATENCY_HIGH a79 = null; LATENCY_VERY_HIGH a80 = null; onSynthesizeText a81 = null; onIsLanguageAvailable a82 = null; onGetDefaultVoiceNameFor a83 = null; onIsValidVoiceName a84 = null; onLoadVoice a85 = null; EXTRA_RESULTS_PENDINGINTENT a86 = null; EXTRA_RESULTS_PENDINGINTENT_BUNDLE a87 = null; EXTRA_BIASING_STRINGS a88 = null; RESULTS_RECOGNITION a89 = null; EXTRA_DETECTED_LANGUAGE a90 = null; EXTRA_HIDE_PARTIAL_TRAILING_PUNCTUATION a91 = null; EXTRA_LANGUAGE_DETECTION_ALLOWED_LANGUAGES a92 = null; EXTRA_LANGUAGE_SWITCH_ALLOWED_LANGUAGES a93 = null; ERROR_CANNOT_CHECK_SUPPORT a94 = null; ERROR_CANNOT_LISTEN_TO_DOWNLOAD_EVENTS a95 = null; getCharSequenceText a96 = null; getVoiceName a97 = null; getVoices a98 = null; speech a99 = null; tts a100 = null; voice a101 = null; android a102 = null; androidx a103 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("TextToSpeech a0 = null; SpeechRecognizer a1 = null; RecognizerIntent a2 = null; RecognitionListener a3 = null; UtteranceProgressListener a4 = null; RecognitionService a5 = null; Voice a6 = null; TtsSpan a7 = null; createSpeechRecognizer a8 = null; isRecognitionAvailable a9 = null; startListening a10 = null; stopListening a11 = null; setRecognitionListener a12 = null; synthesizeToFile a13 = null; playSilentUtterance a14 = null; setSpeechRate a15 = null; QUEUE_FLUSH a16 = null; QUEUE_ADD a17 = null; ACTION_RECOGNIZE_SPEECH a18 = null; ACTION_VOICE_SEARCH_HANDS_FREE a19 = null; EXTRA_LANGUAGE_MODEL a20 = null; LANGUAGE_MODEL_FREE_FORM a21 = null; LANGUAGE_MODEL_WEB_SEARCH a22 = null; EXTRA_PROMPT a23 = null; EXTRA_PARTIAL_RESULTS a24 = null; EXTRA_CONFIDENCE_SCORES a25 = null; onReadyForSpeech a26 = null; onBeginningOfSpeech a27 = null; onRmsChanged a28 = null; onBufferReceived a29 = null; onEndOfSpeech a30 = null; onPartialResults a31 = null; SynthesisCallback a32 = null; SynthesisRequest a33 = null; TextToSpeechService a34 = null; setOnUtteranceProgressListener a35 = null; addEarcon a36 = null; playEarcon a37 = null; getMaxSpeechInputLength a38 = null; getDefaultEngine a39 = null; getAvailableLanguages a40 = null; setEngineByPackageName a41 = null; isLanguageAvailable a42 = null; getDefaultVoice a43 = null; LANG_AVAILABLE a44 = null; LANG_COUNTRY_AVAILABLE a45 = null; LANG_COUNTRY_VAR_AVAILABLE a46 = null; LANG_MISSING_DATA a47 = null; LANG_NOT_SUPPORTED a48 = null; ERROR_INVALID_REQUEST a49 = null; ERROR_NOT_INSTALLED_YET a50 = null; ERROR_SYNTHESIS a51 = null; ACTION_TTS_SERVICE a52 = null; ACTION_CHECK_TTS_DATA a53 = null; EXTRA_CHECK_VOICE_DATA_FOR a54 = null; EXTRA_VOICE_DATA_ROOT_DIRECTORY a55 = null; EXTRA_VOICE_DATA_FILES a56 = null; EXTRA_VOICE_DATA_FILES_INFO a57 = null; CHECK_VOICE_DATA_PASS a58 = null; CHECK_VOICE_DATA_FAIL a59 = null; CHECK_VOICE_DATA_BAD_DATA a60 = null; CHECK_VOICE_DATA_MISSING_DATA a61 = null; CHECK_VOICE_DATA_MISSING_VOLUME a62 = null; EXTRA_FEATURE_NETWORK_SYNTHESIS a63 = null; EXTRA_FEATURE_EMBEDDED_SYNTHESIS a64 = null; KEY_PARAM_UTTERANCE_ID a65 = null; KEY_PARAM_SESSION_ID a66 = null; KEY_PARAM_NETWORK_TIMEOUT_MS a67 = null; KEY_PARAM_NETWORK_RETRIES_COUNT a68 = null; onBeginSynthesis a69 = null; onAudioAvailable a70 = null; onRangeStart a71 = null; isNetworkConnectionRequired a72 = null; QUALITY_VERY_LOW a73 = null; QUALITY_NORMAL a74 = null; QUALITY_VERY_HIGH a75 = null; LATENCY_VERY_LOW a76 = null; LATENCY_LOW a77 = null; LATENCY_NORMAL a78 = null; LATENCY_HIGH a79 = null; LATENCY_VERY_HIGH a80 = null; onSynthesizeText a81 = null; onIsLanguageAvailable a82 = null; onGetDefaultVoiceNameFor a83 = null; onIsValidVoiceName a84 = null; onLoadVoice a85 = null; EXTRA_RESULTS_PENDINGINTENT a86 = null; EXTRA_RESULTS_PENDINGINTENT_BUNDLE a87 = null; EXTRA_BIASING_STRINGS a88 = null; RESULTS_RECOGNITION a89 = null; EXTRA_DETECTED_LANGUAGE a90 = null; EXTRA_HIDE_PARTIAL_TRAILING_PUNCTUATION a91 = null; EXTRA_LANGUAGE_DETECTION_ALLOWED_LANGUAGES a92 = null; EXTRA_LANGUAGE_SWITCH_ALLOWED_LANGUAGES a93 = null; ERROR_CANNOT_CHECK_SUPPORT a94 = null; ERROR_CANNOT_LISTEN_TO_DOWNLOAD_EVENTS a95 = null; getCharSequenceText a96 = null; getVoiceName a97 = null; getVoices a98 = null; speech a99 = null; tts a100 = null; voice a101 = null; android a102 = null; androidx a103 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "onStart", "null", "null", "null", "null", "null", "def", "true"),
            keywords("speech a0 = null; tts a1 = null; voice a2 = null; recognizer a3 = null; utterance a4 = null; speak a5 = null; setLanguage a6 = null; setPitch a7 = null; setVoice a8 = null; getVoice a9 = null; getFeatures a10 = null; getQuality a11 = null; getLatency a12 = null; isSpeaking a13 = null; addSpeech a14 = null; ACTION_WEB_SEARCH a15 = null; EXTRA_LANGUAGE a16 = null; EXTRA_SECURE a17 = null; EXTRA_CALLING_PACKAGE a18 = null; EXTRA_AUDIO_SOURCE a19 = null; CONFIDENCE_SCORES a20 = null; beginSpeech a21 = null; endOfSpeech a22 = null; bufferReceived a23 = null; rmsChanged a24 = null; readyForSpeech a25 = null; languageDetection a26 = null; getSpeechRate a27 = null; getPitch a28 = null; onStart a29 = null; onDone a30 = null; onError a31 = null; android a32 = null; androidx a33 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("speech a0 = null; tts a1 = null; voice a2 = null; recognizer a3 = null; utterance a4 = null; speak a5 = null; setLanguage a6 = null; setPitch a7 = null; setVoice a8 = null; getVoice a9 = null; getFeatures a10 = null; getQuality a11 = null; getLatency a12 = null; isSpeaking a13 = null; addSpeech a14 = null; ACTION_WEB_SEARCH a15 = null; EXTRA_LANGUAGE a16 = null; EXTRA_SECURE a17 = null; EXTRA_CALLING_PACKAGE a18 = null; EXTRA_AUDIO_SOURCE a19 = null; CONFIDENCE_SCORES a20 = null; beginSpeech a21 = null; endOfSpeech a22 = null; bufferReceived a23 = null; rmsChanged a24 = null; readyForSpeech a25 = null; languageDetection a26 = null; getSpeechRate a27 = null; getPitch a28 = null; onStart a29 = null; onDone a30 = null; onError a31 = null; android a32 = null; androidx a33 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("AVSpeechSynthesizer", "nil", "SFSpeechRecognizer", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("AVSpeechSynthesizer *a0 = nil; SFSpeechRecognizer *a1 = nil; foundation *a2 = nil; speech *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("AVSpeechSynthesizer *a0 = nil; SFSpeechRecognizer *a1 = nil; foundation *a2 = nil; speech *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("AVSpeechSynthesizer", "nil", "SFSpeechRecognizer", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("AVSpeechSynthesizer *a0 = nil; SFSpeechRecognizer *a1 = nil; foundation *a2 = nil; speech *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("AVSpeechSynthesizer *a0 = nil; SFSpeechRecognizer *a1 = nil; foundation *a2 = nil; speech *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun speechdeep448DartCsHtmlPythonConfirm() {
        // v0.1.448 speechdeep audit: Dart SpeechToText dyes as before, C# SpeechSynthesizer dyes as before; HTML data-speech dyes as before, Python speech stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "SpeechToText", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: SpeechToText = x; var a1: TextToSpeech = x; var a2: flutter = x; var a3: dart = x; var a4: speech = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SpeechToText = x; var a1: TextToSpeech = x; var a2: flutter = x; var a3: dart = x; var a4: speech = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "SpeechToText", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: SpeechToText = x; var a1: TextToSpeech = x; var a2: flutter = x; var a3: dart = x; var a4: speech = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SpeechToText = x; var a1: TextToSpeech = x; var a2: flutter = x; var a3: dart = x; var a4: speech = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("SpeechSynthesizer", "null", "SpeechRecognizer", "null", "null", "null", "null", "bool", "true"),
            keywords("SpeechSynthesizer a0 = null; SpeechRecognizer a1 = null; windows a2 = null; system a3 = null; speech a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("SpeechSynthesizer a0 = null; SpeechRecognizer a1 = null; windows a2 = null; system a3 = null; speech a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("SpeechSynthesizer", "null", "SpeechRecognizer", "null", "null", "null", "null", "bool", "true"),
            keywords("SpeechSynthesizer a0 = null; SpeechRecognizer a1 = null; windows a2 = null; system a3 = null; speech a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("SpeechSynthesizer a0 = null; SpeechRecognizer a1 = null; windows a2 = null; system a3 = null; speech a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-speech", "speech", "</div", "<script", "</script"),
            keywords("<div data-speech=\"secret\" speech=\"x\"></div><script>const a = speech;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-speech=\"secret\" speech=\"x\"></div><script>const a = speech;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-speech", "speech", "</div", "<script", "</script"),
            keywords("<div data-speech=\"secret\" speech=\"x\"></div><script>const a = speech;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-speech=\"secret\" speech=\"x\"></div><script>const a = speech;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = TextToSpeech\nb = speech\nc = SpeechRecognizer\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = TextToSpeech\nb = speech\nc = SpeechRecognizer\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = TextToSpeech\nb = speech\nc = SpeechRecognizer\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = TextToSpeech\nb = speech\nc = SpeechRecognizer\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: SpeechDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SpeechDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 448\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 448\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 448\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 448\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SpeechDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SpeechDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 448; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 448; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 448\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 448\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 448\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 448\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 448; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 448; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 448; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 448; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: SpeechDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SpeechDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 448\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 448\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 448\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 448\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SpeechDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SpeechDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 448; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 448; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 448\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 448\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 448\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 448\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 448; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 448; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 448; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 448; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("SpeechDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SpeechDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("SpeechDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SpeechDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
