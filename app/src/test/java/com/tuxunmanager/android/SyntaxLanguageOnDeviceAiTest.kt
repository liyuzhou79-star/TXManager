package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageOnDeviceAiTest: on-device AI audit tests
 * in v0.1.386 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class). */
class SyntaxLanguageOnDeviceAiTest {

    @Test
    fun ondeviceai386KotlinJavaScala() {
        // v0.1.386 ondeviceai audit: Kotlin OnDeviceIntelligenceManager and Summarizer, Java OnDeviceIntelligenceManager, Scala OnDeviceIntelligenceManager, GenerativeModel dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "OnDeviceIntelligenceManager", "val", "GenerativeModel", "val", "AppFunctionTools", "val", "CachedContext", "val", "CreateCachedContextRequest", "val", "GenerateContentRequest", "val", "GenerateTypedContentRequest", "val", "GenerateTypedContentResponse", "val", "ModelConfig", "val", "PromptPrefix", "val", "SystemInstruction", "val", "TypedCandidate", "val", "ModelPreference", "val", "ModelReleaseStage", "val", "ExperimentalGenAiApi", "val", "Generable", "val", "val", "FeatureStatus", "val", "DownloadStatus", "val", "DownloadCallback", "val", "StreamingCallback", "val", "GenAiException", "val", "Summarizer", "val", "Summarization", "val", "SummarizerOptions", "val", "SummarizationRequest", "val", "SummarizationResult", "val", "Proofreader", "val", "Proofreading", "val", "ProofreaderOptions", "val", "ProofreadingRequest", "val", "ProofreadingResult", "val", "ProofreadingSuggestion", "val", "Rewriter", "val", "Rewriting", "val", "RewriterOptions", "val", "RewritingRequest", "val", "RewritingResult", "val", "RewritingSuggestion", "val", "ImageDescriber", "val", "ImageDescription", "val", "ImageDescriberOptions", "val", "ImageDescriptionRequest", "val", "ImageDescriptionResult", "val", "GenerativeModelFutures", "val", "GenerativeBackend", "val", "OnDeviceConfig", "val", "InferenceMode", "val", "HarmBlockThreshold", "val", "HarmBlockMethod", "val", "HarmProbability", "val", "HarmSeverity", "val", "ImagenSafetySettings", "val", "CountTokensResponse", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: OnDeviceIntelligenceManager = x; val a1: GenerativeModel = x; val a2: AppFunctionTools = x; val a3: CachedContext = x; val a4: CreateCachedContextRequest = x; val a5: GenerateContentRequest = x; val a6: GenerateTypedContentRequest = x; val a7: GenerateTypedContentResponse = x; val a8: ModelConfig = x; val a9: PromptPrefix = x; val a10: SystemInstruction = x; val a11: TypedCandidate = x; val a12: ModelPreference = x; val a13: ModelReleaseStage = x; val a14: ExperimentalGenAiApi = x; val a15: Generable = x; val a16: Guide = x; val a17: FeatureStatus = x; val a18: DownloadStatus = x; val a19: DownloadCallback = x; val a20: StreamingCallback = x; val a21: GenAiException = x; val a22: Summarizer = x; val a23: Summarization = x; val a24: SummarizerOptions = x; val a25: SummarizationRequest = x; val a26: SummarizationResult = x; val a27: Proofreader = x; val a28: Proofreading = x; val a29: ProofreaderOptions = x; val a30: ProofreadingRequest = x; val a31: ProofreadingResult = x; val a32: ProofreadingSuggestion = x; val a33: Rewriter = x; val a34: Rewriting = x; val a35: RewriterOptions = x; val a36: RewritingRequest = x; val a37: RewritingResult = x; val a38: RewritingSuggestion = x; val a39: ImageDescriber = x; val a40: ImageDescription = x; val a41: ImageDescriberOptions = x; val a42: ImageDescriptionRequest = x; val a43: ImageDescriptionResult = x; val a44: GenerativeModelFutures = x; val a45: GenerativeBackend = x; val a46: OnDeviceConfig = x; val a47: InferenceMode = x; val a48: HarmBlockThreshold = x; val a49: HarmBlockMethod = x; val a50: HarmProbability = x; val a51: HarmSeverity = x; val a52: ImagenSafetySettings = x; val a53: CountTokensResponse = x; val a54: Generation = x; val a55: Caches = x; val a56: model = x; val a57: prompt = x; val a58: android = x; val a59: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: OnDeviceIntelligenceManager = x; val a1: GenerativeModel = x; val a2: AppFunctionTools = x; val a3: CachedContext = x; val a4: CreateCachedContextRequest = x; val a5: GenerateContentRequest = x; val a6: GenerateTypedContentRequest = x; val a7: GenerateTypedContentResponse = x; val a8: ModelConfig = x; val a9: PromptPrefix = x; val a10: SystemInstruction = x; val a11: TypedCandidate = x; val a12: ModelPreference = x; val a13: ModelReleaseStage = x; val a14: ExperimentalGenAiApi = x; val a15: Generable = x; val a16: Guide = x; val a17: FeatureStatus = x; val a18: DownloadStatus = x; val a19: DownloadCallback = x; val a20: StreamingCallback = x; val a21: GenAiException = x; val a22: Summarizer = x; val a23: Summarization = x; val a24: SummarizerOptions = x; val a25: SummarizationRequest = x; val a26: SummarizationResult = x; val a27: Proofreader = x; val a28: Proofreading = x; val a29: ProofreaderOptions = x; val a30: ProofreadingRequest = x; val a31: ProofreadingResult = x; val a32: ProofreadingSuggestion = x; val a33: Rewriter = x; val a34: Rewriting = x; val a35: RewriterOptions = x; val a36: RewritingRequest = x; val a37: RewritingResult = x; val a38: RewritingSuggestion = x; val a39: ImageDescriber = x; val a40: ImageDescription = x; val a41: ImageDescriberOptions = x; val a42: ImageDescriptionRequest = x; val a43: ImageDescriptionResult = x; val a44: GenerativeModelFutures = x; val a45: GenerativeBackend = x; val a46: OnDeviceConfig = x; val a47: InferenceMode = x; val a48: HarmBlockThreshold = x; val a49: HarmBlockMethod = x; val a50: HarmProbability = x; val a51: HarmSeverity = x; val a52: ImagenSafetySettings = x; val a53: CountTokensResponse = x; val a54: Generation = x; val a55: Caches = x; val a56: model = x; val a57: prompt = x; val a58: android = x; val a59: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "OnDeviceIntelligenceManager", "val", "GenerativeModel", "val", "Summarizer", "val", "Proofreader", "val", "Rewriter", "val", "ImageDescriber", "val", "val", "generateContent", "val", "generateContentStream", "val", "generateContentRequest", "val", "generateTypedContentRequest", "val", "generationConfig", "val", "modelConfig", "val", "createCachedContextRequest", "val", "countTokens", "val", "clearImplicitCaches", "val", "checkStatus", "val", "checkFeatureStatus", "val", "downloadFeature", "val", "runInference", "val", "prepareInferenceEngine", "val", "getBaseModelName", "val", "onDownloadStarted", "val", "onDownloadProgress", "val", "onDownloadCompleted", "val", "onDownloadFailed", "val", "setInputType", "val", "setOutputType", "val", "setLongInputAutoTruncationEnabled", "val", "getSummary", "val", "isStructuredOutputFeatureAvailable", "val", "val", "val", "ONE_BULLET", "val", "TWO_BULLETS", "val", "THREE_BULLETS", "val", "val", "val", "val", "val", "val", "val", "PREFER_ON_DEVICE", "val", "ONLY_ON_DEVICE", "val", "PREFER_IN_CLOUD", "val", "UNAVAILABLE", "val", "val", "DOWNLOADING", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: OnDeviceIntelligenceManager = x; val a1: GenerativeModel = x; val a2: Summarizer = x; val a3: Proofreader = x; val a4: Rewriter = x; val a5: ImageDescriber = x; val a6: LanguageModelSession = x; val a7: generateContent = x; val a8: generateContentStream = x; val a9: generateContentRequest = x; val a10: generateTypedContentRequest = x; val a11: generationConfig = x; val a12: modelConfig = x; val a13: createCachedContextRequest = x; val a14: countTokens = x; val a15: clearImplicitCaches = x; val a16: checkStatus = x; val a17: checkFeatureStatus = x; val a18: downloadFeature = x; val a19: runInference = x; val a20: prepareInferenceEngine = x; val a21: getBaseModelName = x; val a22: onDownloadStarted = x; val a23: onDownloadProgress = x; val a24: onDownloadCompleted = x; val a25: onDownloadFailed = x; val a26: setInputType = x; val a27: setOutputType = x; val a28: setLongInputAutoTruncationEnabled = x; val a29: getSummary = x; val a30: isStructuredOutputFeatureAvailable = x; val a31: warmup = x; val a32: decide = x; val a33: ONE_BULLET = x; val a34: TWO_BULLETS = x; val a35: THREE_BULLETS = x; val a36: ELABORATE = x; val a37: EMOJIFY = x; val a38: SHORTEN = x; val a39: FRIENDLY = x; val a40: PROFESSIONAL = x; val a41: REPHRASE = x; val a42: PREFER_ON_DEVICE = x; val a43: ONLY_ON_DEVICE = x; val a44: PREFER_IN_CLOUD = x; val a45: UNAVAILABLE = x; val a46: DOWNLOADABLE = x; val a47: DOWNLOADING = x; val a48: AVAILABLE = x; val a49: getClient = x; val a50: close = x; val a51: download = x; val a52: builder = x; val a53: build = x; val a54: setLanguage = x; val a55: model = x; val a56: prompt = x; val a57: android = x; val a58: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: OnDeviceIntelligenceManager = x; val a1: GenerativeModel = x; val a2: Summarizer = x; val a3: Proofreader = x; val a4: Rewriter = x; val a5: ImageDescriber = x; val a6: LanguageModelSession = x; val a7: generateContent = x; val a8: generateContentStream = x; val a9: generateContentRequest = x; val a10: generateTypedContentRequest = x; val a11: generationConfig = x; val a12: modelConfig = x; val a13: createCachedContextRequest = x; val a14: countTokens = x; val a15: clearImplicitCaches = x; val a16: checkStatus = x; val a17: checkFeatureStatus = x; val a18: downloadFeature = x; val a19: runInference = x; val a20: prepareInferenceEngine = x; val a21: getBaseModelName = x; val a22: onDownloadStarted = x; val a23: onDownloadProgress = x; val a24: onDownloadCompleted = x; val a25: onDownloadFailed = x; val a26: setInputType = x; val a27: setOutputType = x; val a28: setLongInputAutoTruncationEnabled = x; val a29: getSummary = x; val a30: isStructuredOutputFeatureAvailable = x; val a31: warmup = x; val a32: decide = x; val a33: ONE_BULLET = x; val a34: TWO_BULLETS = x; val a35: THREE_BULLETS = x; val a36: ELABORATE = x; val a37: EMOJIFY = x; val a38: SHORTEN = x; val a39: FRIENDLY = x; val a40: PROFESSIONAL = x; val a41: REPHRASE = x; val a42: PREFER_ON_DEVICE = x; val a43: ONLY_ON_DEVICE = x; val a44: PREFER_IN_CLOUD = x; val a45: UNAVAILABLE = x; val a46: DOWNLOADABLE = x; val a47: DOWNLOADING = x; val a48: AVAILABLE = x; val a49: getClient = x; val a50: close = x; val a51: download = x; val a52: builder = x; val a53: build = x; val a54: setLanguage = x; val a55: model = x; val a56: prompt = x; val a57: android = x; val a58: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("OnDeviceIntelligenceManager", "null", "GenerativeModel", "null", "AppFunctionTools", "null", "CachedContext", "null", "CreateCachedContextRequest", "null", "GenerateContentRequest", "null", "GenerateTypedContentRequest", "null", "GenerateTypedContentResponse", "null", "ModelConfig", "null", "PromptPrefix", "null", "SystemInstruction", "null", "TypedCandidate", "null", "ModelPreference", "null", "ModelReleaseStage", "null", "ExperimentalGenAiApi", "null", "Generable", "null", "null", "FeatureStatus", "null", "DownloadStatus", "null", "DownloadCallback", "null", "StreamingCallback", "null", "GenAiException", "null", "Summarizer", "null", "Summarization", "null", "SummarizerOptions", "null", "SummarizationRequest", "null", "SummarizationResult", "null", "Proofreader", "null", "Proofreading", "null", "ProofreaderOptions", "null", "ProofreadingRequest", "null", "ProofreadingResult", "null", "ProofreadingSuggestion", "null", "Rewriter", "null", "Rewriting", "null", "RewriterOptions", "null", "RewritingRequest", "null", "RewritingResult", "null", "RewritingSuggestion", "null", "ImageDescriber", "null", "ImageDescription", "null", "ImageDescriberOptions", "null", "ImageDescriptionRequest", "null", "ImageDescriptionResult", "null", "GenerativeModelFutures", "null", "GenerativeBackend", "null", "OnDeviceConfig", "null", "InferenceMode", "null", "HarmBlockThreshold", "null", "HarmBlockMethod", "null", "HarmProbability", "null", "HarmSeverity", "null", "ImagenSafetySettings", "null", "CountTokensResponse", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("OnDeviceIntelligenceManager a0 = null; GenerativeModel a1 = null; AppFunctionTools a2 = null; CachedContext a3 = null; CreateCachedContextRequest a4 = null; GenerateContentRequest a5 = null; GenerateTypedContentRequest a6 = null; GenerateTypedContentResponse a7 = null; ModelConfig a8 = null; PromptPrefix a9 = null; SystemInstruction a10 = null; TypedCandidate a11 = null; ModelPreference a12 = null; ModelReleaseStage a13 = null; ExperimentalGenAiApi a14 = null; Generable a15 = null; Guide a16 = null; FeatureStatus a17 = null; DownloadStatus a18 = null; DownloadCallback a19 = null; StreamingCallback a20 = null; GenAiException a21 = null; Summarizer a22 = null; Summarization a23 = null; SummarizerOptions a24 = null; SummarizationRequest a25 = null; SummarizationResult a26 = null; Proofreader a27 = null; Proofreading a28 = null; ProofreaderOptions a29 = null; ProofreadingRequest a30 = null; ProofreadingResult a31 = null; ProofreadingSuggestion a32 = null; Rewriter a33 = null; Rewriting a34 = null; RewriterOptions a35 = null; RewritingRequest a36 = null; RewritingResult a37 = null; RewritingSuggestion a38 = null; ImageDescriber a39 = null; ImageDescription a40 = null; ImageDescriberOptions a41 = null; ImageDescriptionRequest a42 = null; ImageDescriptionResult a43 = null; GenerativeModelFutures a44 = null; GenerativeBackend a45 = null; OnDeviceConfig a46 = null; InferenceMode a47 = null; HarmBlockThreshold a48 = null; HarmBlockMethod a49 = null; HarmProbability a50 = null; HarmSeverity a51 = null; ImagenSafetySettings a52 = null; CountTokensResponse a53 = null; Generation a54 = null; Caches a55 = null; model a56 = null; prompt a57 = null; android a58 = null; androidx a59 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("OnDeviceIntelligenceManager a0 = null; GenerativeModel a1 = null; AppFunctionTools a2 = null; CachedContext a3 = null; CreateCachedContextRequest a4 = null; GenerateContentRequest a5 = null; GenerateTypedContentRequest a6 = null; GenerateTypedContentResponse a7 = null; ModelConfig a8 = null; PromptPrefix a9 = null; SystemInstruction a10 = null; TypedCandidate a11 = null; ModelPreference a12 = null; ModelReleaseStage a13 = null; ExperimentalGenAiApi a14 = null; Generable a15 = null; Guide a16 = null; FeatureStatus a17 = null; DownloadStatus a18 = null; DownloadCallback a19 = null; StreamingCallback a20 = null; GenAiException a21 = null; Summarizer a22 = null; Summarization a23 = null; SummarizerOptions a24 = null; SummarizationRequest a25 = null; SummarizationResult a26 = null; Proofreader a27 = null; Proofreading a28 = null; ProofreaderOptions a29 = null; ProofreadingRequest a30 = null; ProofreadingResult a31 = null; ProofreadingSuggestion a32 = null; Rewriter a33 = null; Rewriting a34 = null; RewriterOptions a35 = null; RewritingRequest a36 = null; RewritingResult a37 = null; RewritingSuggestion a38 = null; ImageDescriber a39 = null; ImageDescription a40 = null; ImageDescriberOptions a41 = null; ImageDescriptionRequest a42 = null; ImageDescriptionResult a43 = null; GenerativeModelFutures a44 = null; GenerativeBackend a45 = null; OnDeviceConfig a46 = null; InferenceMode a47 = null; HarmBlockThreshold a48 = null; HarmBlockMethod a49 = null; HarmProbability a50 = null; HarmSeverity a51 = null; ImagenSafetySettings a52 = null; CountTokensResponse a53 = null; Generation a54 = null; Caches a55 = null; model a56 = null; prompt a57 = null; android a58 = null; androidx a59 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("OnDeviceIntelligenceManager", "null", "GenerativeModel", "null", "Summarizer", "null", "Proofreader", "null", "Rewriter", "null", "ImageDescriber", "null", "null", "generateContent", "null", "generateContentStream", "null", "generateContentRequest", "null", "generateTypedContentRequest", "null", "generationConfig", "null", "modelConfig", "null", "createCachedContextRequest", "null", "countTokens", "null", "clearImplicitCaches", "null", "checkStatus", "null", "checkFeatureStatus", "null", "downloadFeature", "null", "runInference", "null", "prepareInferenceEngine", "null", "getBaseModelName", "null", "onDownloadStarted", "null", "onDownloadProgress", "null", "onDownloadCompleted", "null", "onDownloadFailed", "null", "setInputType", "null", "setOutputType", "null", "setLongInputAutoTruncationEnabled", "null", "getSummary", "null", "isStructuredOutputFeatureAvailable", "null", "null", "null", "ONE_BULLET", "null", "TWO_BULLETS", "null", "THREE_BULLETS", "null", "null", "null", "null", "null", "null", "null", "PREFER_ON_DEVICE", "null", "ONLY_ON_DEVICE", "null", "PREFER_IN_CLOUD", "null", "UNAVAILABLE", "null", "null", "DOWNLOADING", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("OnDeviceIntelligenceManager a0 = null; GenerativeModel a1 = null; Summarizer a2 = null; Proofreader a3 = null; Rewriter a4 = null; ImageDescriber a5 = null; LanguageModelSession a6 = null; generateContent a7 = null; generateContentStream a8 = null; generateContentRequest a9 = null; generateTypedContentRequest a10 = null; generationConfig a11 = null; modelConfig a12 = null; createCachedContextRequest a13 = null; countTokens a14 = null; clearImplicitCaches a15 = null; checkStatus a16 = null; checkFeatureStatus a17 = null; downloadFeature a18 = null; runInference a19 = null; prepareInferenceEngine a20 = null; getBaseModelName a21 = null; onDownloadStarted a22 = null; onDownloadProgress a23 = null; onDownloadCompleted a24 = null; onDownloadFailed a25 = null; setInputType a26 = null; setOutputType a27 = null; setLongInputAutoTruncationEnabled a28 = null; getSummary a29 = null; isStructuredOutputFeatureAvailable a30 = null; warmup a31 = null; decide a32 = null; ONE_BULLET a33 = null; TWO_BULLETS a34 = null; THREE_BULLETS a35 = null; ELABORATE a36 = null; EMOJIFY a37 = null; SHORTEN a38 = null; FRIENDLY a39 = null; PROFESSIONAL a40 = null; REPHRASE a41 = null; PREFER_ON_DEVICE a42 = null; ONLY_ON_DEVICE a43 = null; PREFER_IN_CLOUD a44 = null; UNAVAILABLE a45 = null; DOWNLOADABLE a46 = null; DOWNLOADING a47 = null; AVAILABLE a48 = null; getClient a49 = null; close a50 = null; download a51 = null; builder a52 = null; build a53 = null; setLanguage a54 = null; model a55 = null; prompt a56 = null; android a57 = null; androidx a58 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("OnDeviceIntelligenceManager a0 = null; GenerativeModel a1 = null; Summarizer a2 = null; Proofreader a3 = null; Rewriter a4 = null; ImageDescriber a5 = null; LanguageModelSession a6 = null; generateContent a7 = null; generateContentStream a8 = null; generateContentRequest a9 = null; generateTypedContentRequest a10 = null; generationConfig a11 = null; modelConfig a12 = null; createCachedContextRequest a13 = null; countTokens a14 = null; clearImplicitCaches a15 = null; checkStatus a16 = null; checkFeatureStatus a17 = null; downloadFeature a18 = null; runInference a19 = null; prepareInferenceEngine a20 = null; getBaseModelName a21 = null; onDownloadStarted a22 = null; onDownloadProgress a23 = null; onDownloadCompleted a24 = null; onDownloadFailed a25 = null; setInputType a26 = null; setOutputType a27 = null; setLongInputAutoTruncationEnabled a28 = null; getSummary a29 = null; isStructuredOutputFeatureAvailable a30 = null; warmup a31 = null; decide a32 = null; ONE_BULLET a33 = null; TWO_BULLETS a34 = null; THREE_BULLETS a35 = null; ELABORATE a36 = null; EMOJIFY a37 = null; SHORTEN a38 = null; FRIENDLY a39 = null; PROFESSIONAL a40 = null; REPHRASE a41 = null; PREFER_ON_DEVICE a42 = null; ONLY_ON_DEVICE a43 = null; PREFER_IN_CLOUD a44 = null; UNAVAILABLE a45 = null; DOWNLOADABLE a46 = null; DOWNLOADING a47 = null; AVAILABLE a48 = null; getClient a49 = null; close a50 = null; download a51 = null; builder a52 = null; build a53 = null; setLanguage a54 = null; model a55 = null; prompt a56 = null; android a57 = null; androidx a58 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "OnDeviceIntelligenceManager", "null", "val", "GenerativeModel", "null", "val", "AppFunctionTools", "null", "val", "CachedContext", "null", "val", "CreateCachedContextRequest", "null", "val", "GenerateContentRequest", "null", "val", "GenerateTypedContentRequest", "null", "val", "GenerateTypedContentResponse", "null", "val", "ModelConfig", "null", "val", "PromptPrefix", "null", "val", "SystemInstruction", "null", "val", "TypedCandidate", "null", "val", "ModelPreference", "null", "val", "ModelReleaseStage", "null", "val", "ExperimentalGenAiApi", "null", "val", "Generable", "null", "val", "null", "val", "FeatureStatus", "null", "val", "DownloadStatus", "null", "val", "DownloadCallback", "null", "val", "StreamingCallback", "null", "val", "GenAiException", "null", "val", "Summarizer", "null", "val", "Summarization", "null", "val", "SummarizerOptions", "null", "val", "SummarizationRequest", "null", "val", "SummarizationResult", "null", "val", "Proofreader", "null", "val", "Proofreading", "null", "val", "ProofreaderOptions", "null", "val", "ProofreadingRequest", "null", "val", "ProofreadingResult", "null", "val", "ProofreadingSuggestion", "null", "val", "Rewriter", "null", "val", "Rewriting", "null", "val", "RewriterOptions", "null", "val", "RewritingRequest", "null", "val", "RewritingResult", "null", "val", "RewritingSuggestion", "null", "val", "ImageDescriber", "null", "val", "ImageDescription", "null", "val", "ImageDescriberOptions", "null", "val", "ImageDescriptionRequest", "null", "val", "ImageDescriptionResult", "null", "val", "GenerativeModelFutures", "null", "val", "GenerativeBackend", "null", "val", "OnDeviceConfig", "null", "val", "InferenceMode", "null", "val", "HarmBlockThreshold", "null", "val", "HarmBlockMethod", "null", "val", "HarmProbability", "null", "val", "HarmSeverity", "null", "val", "ImagenSafetySettings", "null", "val", "CountTokensResponse", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: OnDeviceIntelligenceManager = null; val a1: GenerativeModel = null; val a2: AppFunctionTools = null; val a3: CachedContext = null; val a4: CreateCachedContextRequest = null; val a5: GenerateContentRequest = null; val a6: GenerateTypedContentRequest = null; val a7: GenerateTypedContentResponse = null; val a8: ModelConfig = null; val a9: PromptPrefix = null; val a10: SystemInstruction = null; val a11: TypedCandidate = null; val a12: ModelPreference = null; val a13: ModelReleaseStage = null; val a14: ExperimentalGenAiApi = null; val a15: Generable = null; val a16: Guide = null; val a17: FeatureStatus = null; val a18: DownloadStatus = null; val a19: DownloadCallback = null; val a20: StreamingCallback = null; val a21: GenAiException = null; val a22: Summarizer = null; val a23: Summarization = null; val a24: SummarizerOptions = null; val a25: SummarizationRequest = null; val a26: SummarizationResult = null; val a27: Proofreader = null; val a28: Proofreading = null; val a29: ProofreaderOptions = null; val a30: ProofreadingRequest = null; val a31: ProofreadingResult = null; val a32: ProofreadingSuggestion = null; val a33: Rewriter = null; val a34: Rewriting = null; val a35: RewriterOptions = null; val a36: RewritingRequest = null; val a37: RewritingResult = null; val a38: RewritingSuggestion = null; val a39: ImageDescriber = null; val a40: ImageDescription = null; val a41: ImageDescriberOptions = null; val a42: ImageDescriptionRequest = null; val a43: ImageDescriptionResult = null; val a44: GenerativeModelFutures = null; val a45: GenerativeBackend = null; val a46: OnDeviceConfig = null; val a47: InferenceMode = null; val a48: HarmBlockThreshold = null; val a49: HarmBlockMethod = null; val a50: HarmProbability = null; val a51: HarmSeverity = null; val a52: ImagenSafetySettings = null; val a53: CountTokensResponse = null; val a54: Generation = null; val a55: Caches = null; val a56: model = null; val a57: prompt = null; val a58: android = null; val a59: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: OnDeviceIntelligenceManager = null; val a1: GenerativeModel = null; val a2: AppFunctionTools = null; val a3: CachedContext = null; val a4: CreateCachedContextRequest = null; val a5: GenerateContentRequest = null; val a6: GenerateTypedContentRequest = null; val a7: GenerateTypedContentResponse = null; val a8: ModelConfig = null; val a9: PromptPrefix = null; val a10: SystemInstruction = null; val a11: TypedCandidate = null; val a12: ModelPreference = null; val a13: ModelReleaseStage = null; val a14: ExperimentalGenAiApi = null; val a15: Generable = null; val a16: Guide = null; val a17: FeatureStatus = null; val a18: DownloadStatus = null; val a19: DownloadCallback = null; val a20: StreamingCallback = null; val a21: GenAiException = null; val a22: Summarizer = null; val a23: Summarization = null; val a24: SummarizerOptions = null; val a25: SummarizationRequest = null; val a26: SummarizationResult = null; val a27: Proofreader = null; val a28: Proofreading = null; val a29: ProofreaderOptions = null; val a30: ProofreadingRequest = null; val a31: ProofreadingResult = null; val a32: ProofreadingSuggestion = null; val a33: Rewriter = null; val a34: Rewriting = null; val a35: RewriterOptions = null; val a36: RewritingRequest = null; val a37: RewritingResult = null; val a38: RewritingSuggestion = null; val a39: ImageDescriber = null; val a40: ImageDescription = null; val a41: ImageDescriberOptions = null; val a42: ImageDescriptionRequest = null; val a43: ImageDescriptionResult = null; val a44: GenerativeModelFutures = null; val a45: GenerativeBackend = null; val a46: OnDeviceConfig = null; val a47: InferenceMode = null; val a48: HarmBlockThreshold = null; val a49: HarmBlockMethod = null; val a50: HarmProbability = null; val a51: HarmSeverity = null; val a52: ImagenSafetySettings = null; val a53: CountTokensResponse = null; val a54: Generation = null; val a55: Caches = null; val a56: model = null; val a57: prompt = null; val a58: android = null; val a59: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "OnDeviceIntelligenceManager", "null", "val", "GenerativeModel", "null", "val", "Summarizer", "null", "val", "Proofreader", "null", "val", "Rewriter", "null", "val", "ImageDescriber", "null", "val", "null", "val", "generateContent", "null", "val", "generateContentStream", "null", "val", "generateContentRequest", "null", "val", "generateTypedContentRequest", "null", "val", "generationConfig", "null", "val", "modelConfig", "null", "val", "createCachedContextRequest", "null", "val", "countTokens", "null", "val", "clearImplicitCaches", "null", "val", "checkStatus", "null", "val", "checkFeatureStatus", "null", "val", "downloadFeature", "null", "val", "runInference", "null", "val", "prepareInferenceEngine", "null", "val", "getBaseModelName", "null", "val", "onDownloadStarted", "null", "val", "onDownloadProgress", "null", "val", "onDownloadCompleted", "null", "val", "onDownloadFailed", "null", "val", "setInputType", "null", "val", "setOutputType", "null", "val", "setLongInputAutoTruncationEnabled", "null", "val", "getSummary", "null", "val", "isStructuredOutputFeatureAvailable", "null", "val", "null", "val", "null", "val", "ONE_BULLET", "null", "val", "TWO_BULLETS", "null", "val", "THREE_BULLETS", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "PREFER_ON_DEVICE", "null", "val", "ONLY_ON_DEVICE", "null", "val", "PREFER_IN_CLOUD", "null", "val", "UNAVAILABLE", "null", "val", "null", "val", "DOWNLOADING", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: OnDeviceIntelligenceManager = null; val a1: GenerativeModel = null; val a2: Summarizer = null; val a3: Proofreader = null; val a4: Rewriter = null; val a5: ImageDescriber = null; val a6: LanguageModelSession = null; val a7: generateContent = null; val a8: generateContentStream = null; val a9: generateContentRequest = null; val a10: generateTypedContentRequest = null; val a11: generationConfig = null; val a12: modelConfig = null; val a13: createCachedContextRequest = null; val a14: countTokens = null; val a15: clearImplicitCaches = null; val a16: checkStatus = null; val a17: checkFeatureStatus = null; val a18: downloadFeature = null; val a19: runInference = null; val a20: prepareInferenceEngine = null; val a21: getBaseModelName = null; val a22: onDownloadStarted = null; val a23: onDownloadProgress = null; val a24: onDownloadCompleted = null; val a25: onDownloadFailed = null; val a26: setInputType = null; val a27: setOutputType = null; val a28: setLongInputAutoTruncationEnabled = null; val a29: getSummary = null; val a30: isStructuredOutputFeatureAvailable = null; val a31: warmup = null; val a32: decide = null; val a33: ONE_BULLET = null; val a34: TWO_BULLETS = null; val a35: THREE_BULLETS = null; val a36: ELABORATE = null; val a37: EMOJIFY = null; val a38: SHORTEN = null; val a39: FRIENDLY = null; val a40: PROFESSIONAL = null; val a41: REPHRASE = null; val a42: PREFER_ON_DEVICE = null; val a43: ONLY_ON_DEVICE = null; val a44: PREFER_IN_CLOUD = null; val a45: UNAVAILABLE = null; val a46: DOWNLOADABLE = null; val a47: DOWNLOADING = null; val a48: AVAILABLE = null; val a49: getClient = null; val a50: close = null; val a51: download = null; val a52: builder = null; val a53: build = null; val a54: setLanguage = null; val a55: model = null; val a56: prompt = null; val a57: android = null; val a58: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: OnDeviceIntelligenceManager = null; val a1: GenerativeModel = null; val a2: Summarizer = null; val a3: Proofreader = null; val a4: Rewriter = null; val a5: ImageDescriber = null; val a6: LanguageModelSession = null; val a7: generateContent = null; val a8: generateContentStream = null; val a9: generateContentRequest = null; val a10: generateTypedContentRequest = null; val a11: generationConfig = null; val a12: modelConfig = null; val a13: createCachedContextRequest = null; val a14: countTokens = null; val a15: clearImplicitCaches = null; val a16: checkStatus = null; val a17: checkFeatureStatus = null; val a18: downloadFeature = null; val a19: runInference = null; val a20: prepareInferenceEngine = null; val a21: getBaseModelName = null; val a22: onDownloadStarted = null; val a23: onDownloadProgress = null; val a24: onDownloadCompleted = null; val a25: onDownloadFailed = null; val a26: setInputType = null; val a27: setOutputType = null; val a28: setLongInputAutoTruncationEnabled = null; val a29: getSummary = null; val a30: isStructuredOutputFeatureAvailable = null; val a31: warmup = null; val a32: decide = null; val a33: ONE_BULLET = null; val a34: TWO_BULLETS = null; val a35: THREE_BULLETS = null; val a36: ELABORATE = null; val a37: EMOJIFY = null; val a38: SHORTEN = null; val a39: FRIENDLY = null; val a40: PROFESSIONAL = null; val a41: REPHRASE = null; val a42: PREFER_ON_DEVICE = null; val a43: ONLY_ON_DEVICE = null; val a44: PREFER_IN_CLOUD = null; val a45: UNAVAILABLE = null; val a46: DOWNLOADABLE = null; val a47: DOWNLOADING = null; val a48: AVAILABLE = null; val a49: getClient = null; val a50: close = null; val a51: download = null; val a52: builder = null; val a53: build = null; val a54: setLanguage = null; val a55: model = null; val a56: prompt = null; val a57: android = null; val a58: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun ondeviceai386JsSwiftGroovyObjc() {
        // v0.1.386 ondeviceai audit: JS window dyes as before and LanguageModel stays plain, Swift LanguageModelSession dyes, Groovy OnDeviceIntelligenceManager dyes, ObjC LanguageModelSession stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = LanguageModel; const a1 = Summarizer; const a2 = Writer; const a3 = Rewriter; const a4 = Proofreader; const a5 = Translator; const a6 = LanguageDetector; const a7 = GenerativeModel; const a8 = availability; const a9 = promptStreaming; const a10 = model; const a11 = prompt; const a12 = window; const a13 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = LanguageModel; const a1 = Summarizer; const a2 = Writer; const a3 = Rewriter; const a4 = Proofreader; const a5 = Translator; const a6 = LanguageDetector; const a7 = GenerativeModel; const a8 = availability; const a9 = promptStreaming; const a10 = model; const a11 = prompt; const a12 = window; const a13 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = LanguageModel; const a1 = Summarizer; const a2 = Writer; const a3 = Rewriter; const a4 = Proofreader; const a5 = Translator; const a6 = LanguageDetector; const a7 = GenerativeModel; const a8 = availability; const a9 = promptStreaming; const a10 = model; const a11 = prompt; const a12 = window; const a13 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = LanguageModel; const a1 = Summarizer; const a2 = Writer; const a3 = Rewriter; const a4 = Proofreader; const a5 = Translator; const a6 = LanguageDetector; const a7 = GenerativeModel; const a8 = availability; const a9 = promptStreaming; const a10 = model; const a11 = prompt; const a12 = window; const a13 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: LanguageModel = x; let a1: Summarizer = x; let a2: Writer = x; let a3: Rewriter = x; let a4: Proofreader = x; let a5: Translator = x; let a6: LanguageDetector = x; let a7: GenerativeModel = x; let a8: availability = x; let a9: promptStreaming = x; let a10: model = x; let a11: prompt = x; let a12: window = x; let a13: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: LanguageModel = x; let a1: Summarizer = x; let a2: Writer = x; let a3: Rewriter = x; let a4: Proofreader = x; let a5: Translator = x; let a6: LanguageDetector = x; let a7: GenerativeModel = x; let a8: availability = x; let a9: promptStreaming = x; let a10: model = x; let a11: prompt = x; let a12: window = x; let a13: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: LanguageModel = x; let a1: Summarizer = x; let a2: Writer = x; let a3: Rewriter = x; let a4: Proofreader = x; let a5: Translator = x; let a6: LanguageDetector = x; let a7: GenerativeModel = x; let a8: availability = x; let a9: promptStreaming = x; let a10: model = x; let a11: prompt = x; let a12: window = x; let a13: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: LanguageModel = x; let a1: Summarizer = x; let a2: Writer = x; let a3: Rewriter = x; let a4: Proofreader = x; let a5: Translator = x; let a6: LanguageDetector = x; let a7: GenerativeModel = x; let a8: availability = x; let a9: promptStreaming = x; let a10: model = x; let a11: prompt = x; let a12: window = x; let a13: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "LanguageModelSession", "var", "SystemLanguageModel", "var", "LanguageModel", "var", "PrivateCloudComputeLanguageModel", "var", "GenerationOptions", "var", "Generable", "var", "var", "GeneratedContent", "var", "GenerationSchema", "var", "DynamicGenerationSchema", "var", "LanguageModelFeedback", "var", "ToolOutput", "var", "PromptRepresentable", "var", "ConvertibleFromGeneratedContent", "var", "InstructionsBuilder", "var", "PromptBuilder", "var", "ResponseStream", "var", "LanguageModelError", "var", "LanguageModelCapabilities", "var", "LanguageModelExecutor", "var", "ContextOptions", "var", "ToolCallError", "var", "var", "var", "var", "var", "streamResponse", "var", "var", "supportedLanguages", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: LanguageModelSession = x; var a1: SystemLanguageModel = x; var a2: LanguageModel = x; var a3: PrivateCloudComputeLanguageModel = x; var a4: GenerationOptions = x; var a5: Generable = x; var a6: Guide = x; var a7: GeneratedContent = x; var a8: GenerationSchema = x; var a9: DynamicGenerationSchema = x; var a10: LanguageModelFeedback = x; var a11: ToolOutput = x; var a12: PromptRepresentable = x; var a13: ConvertibleFromGeneratedContent = x; var a14: InstructionsBuilder = x; var a15: PromptBuilder = x; var a16: ResponseStream = x; var a17: LanguageModelError = x; var a18: LanguageModelCapabilities = x; var a19: LanguageModelExecutor = x; var a20: ContextOptions = x; var a21: ToolCallError = x; var a22: Instructions = x; var a23: Prompt = x; var a24: Transcript = x; var a25: Tool = x; var a26: streamResponse = x; var a27: prewarm = x; var a28: supportedLanguages = x; var a29: respond = x; var a30: availability = x; var a31: isAvailable = x; var a32: contextSize = x; var a33: tokenCount = x; var a34: model = x; var a35: prompt = x; var a36: foundationmodels = x; var a37: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: LanguageModelSession = x; var a1: SystemLanguageModel = x; var a2: LanguageModel = x; var a3: PrivateCloudComputeLanguageModel = x; var a4: GenerationOptions = x; var a5: Generable = x; var a6: Guide = x; var a7: GeneratedContent = x; var a8: GenerationSchema = x; var a9: DynamicGenerationSchema = x; var a10: LanguageModelFeedback = x; var a11: ToolOutput = x; var a12: PromptRepresentable = x; var a13: ConvertibleFromGeneratedContent = x; var a14: InstructionsBuilder = x; var a15: PromptBuilder = x; var a16: ResponseStream = x; var a17: LanguageModelError = x; var a18: LanguageModelCapabilities = x; var a19: LanguageModelExecutor = x; var a20: ContextOptions = x; var a21: ToolCallError = x; var a22: Instructions = x; var a23: Prompt = x; var a24: Transcript = x; var a25: Tool = x; var a26: streamResponse = x; var a27: prewarm = x; var a28: supportedLanguages = x; var a29: respond = x; var a30: availability = x; var a31: isAvailable = x; var a32: contextSize = x; var a33: tokenCount = x; var a34: model = x; var a35: prompt = x; var a36: foundationmodels = x; var a37: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "LanguageModelSession", "var", "SystemLanguageModel", "var", "LanguageModel", "var", "PrivateCloudComputeLanguageModel", "var", "GenerationOptions", "var", "Generable", "var", "var", "GeneratedContent", "var", "GenerationSchema", "var", "DynamicGenerationSchema", "var", "LanguageModelFeedback", "var", "ToolOutput", "var", "PromptRepresentable", "var", "ConvertibleFromGeneratedContent", "var", "InstructionsBuilder", "var", "PromptBuilder", "var", "ResponseStream", "var", "LanguageModelError", "var", "LanguageModelCapabilities", "var", "LanguageModelExecutor", "var", "ContextOptions", "var", "ToolCallError", "var", "var", "var", "var", "var", "streamResponse", "var", "var", "supportedLanguages", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: LanguageModelSession = x; var a1: SystemLanguageModel = x; var a2: LanguageModel = x; var a3: PrivateCloudComputeLanguageModel = x; var a4: GenerationOptions = x; var a5: Generable = x; var a6: Guide = x; var a7: GeneratedContent = x; var a8: GenerationSchema = x; var a9: DynamicGenerationSchema = x; var a10: LanguageModelFeedback = x; var a11: ToolOutput = x; var a12: PromptRepresentable = x; var a13: ConvertibleFromGeneratedContent = x; var a14: InstructionsBuilder = x; var a15: PromptBuilder = x; var a16: ResponseStream = x; var a17: LanguageModelError = x; var a18: LanguageModelCapabilities = x; var a19: LanguageModelExecutor = x; var a20: ContextOptions = x; var a21: ToolCallError = x; var a22: Instructions = x; var a23: Prompt = x; var a24: Transcript = x; var a25: Tool = x; var a26: streamResponse = x; var a27: prewarm = x; var a28: supportedLanguages = x; var a29: respond = x; var a30: availability = x; var a31: isAvailable = x; var a32: contextSize = x; var a33: tokenCount = x; var a34: model = x; var a35: prompt = x; var a36: foundationmodels = x; var a37: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: LanguageModelSession = x; var a1: SystemLanguageModel = x; var a2: LanguageModel = x; var a3: PrivateCloudComputeLanguageModel = x; var a4: GenerationOptions = x; var a5: Generable = x; var a6: Guide = x; var a7: GeneratedContent = x; var a8: GenerationSchema = x; var a9: DynamicGenerationSchema = x; var a10: LanguageModelFeedback = x; var a11: ToolOutput = x; var a12: PromptRepresentable = x; var a13: ConvertibleFromGeneratedContent = x; var a14: InstructionsBuilder = x; var a15: PromptBuilder = x; var a16: ResponseStream = x; var a17: LanguageModelError = x; var a18: LanguageModelCapabilities = x; var a19: LanguageModelExecutor = x; var a20: ContextOptions = x; var a21: ToolCallError = x; var a22: Instructions = x; var a23: Prompt = x; var a24: Transcript = x; var a25: Tool = x; var a26: streamResponse = x; var a27: prewarm = x; var a28: supportedLanguages = x; var a29: respond = x; var a30: availability = x; var a31: isAvailable = x; var a32: contextSize = x; var a33: tokenCount = x; var a34: model = x; var a35: prompt = x; var a36: foundationmodels = x; var a37: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("OnDeviceIntelligenceManager", "null", "GenerativeModel", "null", "AppFunctionTools", "null", "CachedContext", "null", "CreateCachedContextRequest", "null", "GenerateContentRequest", "null", "GenerateTypedContentRequest", "null", "GenerateTypedContentResponse", "null", "ModelConfig", "null", "PromptPrefix", "null", "SystemInstruction", "null", "TypedCandidate", "null", "ModelPreference", "null", "ModelReleaseStage", "null", "ExperimentalGenAiApi", "null", "Generable", "null", "null", "FeatureStatus", "null", "DownloadStatus", "null", "DownloadCallback", "null", "StreamingCallback", "null", "GenAiException", "null", "Summarizer", "null", "Summarization", "null", "SummarizerOptions", "null", "SummarizationRequest", "null", "SummarizationResult", "null", "Proofreader", "null", "Proofreading", "null", "ProofreaderOptions", "null", "ProofreadingRequest", "null", "ProofreadingResult", "null", "ProofreadingSuggestion", "null", "Rewriter", "null", "Rewriting", "null", "RewriterOptions", "null", "RewritingRequest", "null", "RewritingResult", "null", "RewritingSuggestion", "null", "ImageDescriber", "null", "ImageDescription", "null", "ImageDescriberOptions", "null", "ImageDescriptionRequest", "null", "ImageDescriptionResult", "null", "GenerativeModelFutures", "null", "GenerativeBackend", "null", "OnDeviceConfig", "null", "InferenceMode", "null", "HarmBlockThreshold", "null", "HarmBlockMethod", "null", "HarmProbability", "null", "HarmSeverity", "null", "ImagenSafetySettings", "null", "CountTokensResponse", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("OnDeviceIntelligenceManager a0 = null; GenerativeModel a1 = null; AppFunctionTools a2 = null; CachedContext a3 = null; CreateCachedContextRequest a4 = null; GenerateContentRequest a5 = null; GenerateTypedContentRequest a6 = null; GenerateTypedContentResponse a7 = null; ModelConfig a8 = null; PromptPrefix a9 = null; SystemInstruction a10 = null; TypedCandidate a11 = null; ModelPreference a12 = null; ModelReleaseStage a13 = null; ExperimentalGenAiApi a14 = null; Generable a15 = null; Guide a16 = null; FeatureStatus a17 = null; DownloadStatus a18 = null; DownloadCallback a19 = null; StreamingCallback a20 = null; GenAiException a21 = null; Summarizer a22 = null; Summarization a23 = null; SummarizerOptions a24 = null; SummarizationRequest a25 = null; SummarizationResult a26 = null; Proofreader a27 = null; Proofreading a28 = null; ProofreaderOptions a29 = null; ProofreadingRequest a30 = null; ProofreadingResult a31 = null; ProofreadingSuggestion a32 = null; Rewriter a33 = null; Rewriting a34 = null; RewriterOptions a35 = null; RewritingRequest a36 = null; RewritingResult a37 = null; RewritingSuggestion a38 = null; ImageDescriber a39 = null; ImageDescription a40 = null; ImageDescriberOptions a41 = null; ImageDescriptionRequest a42 = null; ImageDescriptionResult a43 = null; GenerativeModelFutures a44 = null; GenerativeBackend a45 = null; OnDeviceConfig a46 = null; InferenceMode a47 = null; HarmBlockThreshold a48 = null; HarmBlockMethod a49 = null; HarmProbability a50 = null; HarmSeverity a51 = null; ImagenSafetySettings a52 = null; CountTokensResponse a53 = null; Generation a54 = null; Caches a55 = null; model a56 = null; prompt a57 = null; android a58 = null; androidx a59 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("OnDeviceIntelligenceManager a0 = null; GenerativeModel a1 = null; AppFunctionTools a2 = null; CachedContext a3 = null; CreateCachedContextRequest a4 = null; GenerateContentRequest a5 = null; GenerateTypedContentRequest a6 = null; GenerateTypedContentResponse a7 = null; ModelConfig a8 = null; PromptPrefix a9 = null; SystemInstruction a10 = null; TypedCandidate a11 = null; ModelPreference a12 = null; ModelReleaseStage a13 = null; ExperimentalGenAiApi a14 = null; Generable a15 = null; Guide a16 = null; FeatureStatus a17 = null; DownloadStatus a18 = null; DownloadCallback a19 = null; StreamingCallback a20 = null; GenAiException a21 = null; Summarizer a22 = null; Summarization a23 = null; SummarizerOptions a24 = null; SummarizationRequest a25 = null; SummarizationResult a26 = null; Proofreader a27 = null; Proofreading a28 = null; ProofreaderOptions a29 = null; ProofreadingRequest a30 = null; ProofreadingResult a31 = null; ProofreadingSuggestion a32 = null; Rewriter a33 = null; Rewriting a34 = null; RewriterOptions a35 = null; RewritingRequest a36 = null; RewritingResult a37 = null; RewritingSuggestion a38 = null; ImageDescriber a39 = null; ImageDescription a40 = null; ImageDescriberOptions a41 = null; ImageDescriptionRequest a42 = null; ImageDescriptionResult a43 = null; GenerativeModelFutures a44 = null; GenerativeBackend a45 = null; OnDeviceConfig a46 = null; InferenceMode a47 = null; HarmBlockThreshold a48 = null; HarmBlockMethod a49 = null; HarmProbability a50 = null; HarmSeverity a51 = null; ImagenSafetySettings a52 = null; CountTokensResponse a53 = null; Generation a54 = null; Caches a55 = null; model a56 = null; prompt a57 = null; android a58 = null; androidx a59 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("OnDeviceIntelligenceManager", "null", "GenerativeModel", "null", "Summarizer", "null", "Proofreader", "null", "Rewriter", "null", "ImageDescriber", "null", "null", "generateContent", "null", "generateContentStream", "null", "generateContentRequest", "null", "generateTypedContentRequest", "null", "generationConfig", "null", "modelConfig", "null", "createCachedContextRequest", "null", "countTokens", "null", "clearImplicitCaches", "null", "checkStatus", "null", "checkFeatureStatus", "null", "downloadFeature", "null", "runInference", "null", "prepareInferenceEngine", "null", "getBaseModelName", "null", "onDownloadStarted", "null", "onDownloadProgress", "null", "onDownloadCompleted", "null", "onDownloadFailed", "null", "setInputType", "null", "setOutputType", "null", "setLongInputAutoTruncationEnabled", "null", "getSummary", "null", "isStructuredOutputFeatureAvailable", "null", "null", "null", "ONE_BULLET", "null", "TWO_BULLETS", "null", "THREE_BULLETS", "null", "null", "null", "null", "null", "null", "null", "PREFER_ON_DEVICE", "null", "ONLY_ON_DEVICE", "null", "PREFER_IN_CLOUD", "null", "UNAVAILABLE", "null", "null", "DOWNLOADING", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("OnDeviceIntelligenceManager a0 = null; GenerativeModel a1 = null; Summarizer a2 = null; Proofreader a3 = null; Rewriter a4 = null; ImageDescriber a5 = null; LanguageModelSession a6 = null; generateContent a7 = null; generateContentStream a8 = null; generateContentRequest a9 = null; generateTypedContentRequest a10 = null; generationConfig a11 = null; modelConfig a12 = null; createCachedContextRequest a13 = null; countTokens a14 = null; clearImplicitCaches a15 = null; checkStatus a16 = null; checkFeatureStatus a17 = null; downloadFeature a18 = null; runInference a19 = null; prepareInferenceEngine a20 = null; getBaseModelName a21 = null; onDownloadStarted a22 = null; onDownloadProgress a23 = null; onDownloadCompleted a24 = null; onDownloadFailed a25 = null; setInputType a26 = null; setOutputType a27 = null; setLongInputAutoTruncationEnabled a28 = null; getSummary a29 = null; isStructuredOutputFeatureAvailable a30 = null; warmup a31 = null; decide a32 = null; ONE_BULLET a33 = null; TWO_BULLETS a34 = null; THREE_BULLETS a35 = null; ELABORATE a36 = null; EMOJIFY a37 = null; SHORTEN a38 = null; FRIENDLY a39 = null; PROFESSIONAL a40 = null; REPHRASE a41 = null; PREFER_ON_DEVICE a42 = null; ONLY_ON_DEVICE a43 = null; PREFER_IN_CLOUD a44 = null; UNAVAILABLE a45 = null; DOWNLOADABLE a46 = null; DOWNLOADING a47 = null; AVAILABLE a48 = null; getClient a49 = null; close a50 = null; download a51 = null; builder a52 = null; build a53 = null; setLanguage a54 = null; model a55 = null; prompt a56 = null; android a57 = null; androidx a58 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("OnDeviceIntelligenceManager a0 = null; GenerativeModel a1 = null; Summarizer a2 = null; Proofreader a3 = null; Rewriter a4 = null; ImageDescriber a5 = null; LanguageModelSession a6 = null; generateContent a7 = null; generateContentStream a8 = null; generateContentRequest a9 = null; generateTypedContentRequest a10 = null; generationConfig a11 = null; modelConfig a12 = null; createCachedContextRequest a13 = null; countTokens a14 = null; clearImplicitCaches a15 = null; checkStatus a16 = null; checkFeatureStatus a17 = null; downloadFeature a18 = null; runInference a19 = null; prepareInferenceEngine a20 = null; getBaseModelName a21 = null; onDownloadStarted a22 = null; onDownloadProgress a23 = null; onDownloadCompleted a24 = null; onDownloadFailed a25 = null; setInputType a26 = null; setOutputType a27 = null; setLongInputAutoTruncationEnabled a28 = null; getSummary a29 = null; isStructuredOutputFeatureAvailable a30 = null; warmup a31 = null; decide a32 = null; ONE_BULLET a33 = null; TWO_BULLETS a34 = null; THREE_BULLETS a35 = null; ELABORATE a36 = null; EMOJIFY a37 = null; SHORTEN a38 = null; FRIENDLY a39 = null; PROFESSIONAL a40 = null; REPHRASE a41 = null; PREFER_ON_DEVICE a42 = null; ONLY_ON_DEVICE a43 = null; PREFER_IN_CLOUD a44 = null; UNAVAILABLE a45 = null; DOWNLOADABLE a46 = null; DOWNLOADING a47 = null; AVAILABLE a48 = null; getClient a49 = null; close a50 = null; download a51 = null; builder a52 = null; build a53 = null; setLanguage a54 = null; model a55 = null; prompt a56 = null; android a57 = null; androidx a58 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "MLModel", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("LanguageModelSession *a0 = nil; SystemLanguageModel *a1 = nil; GenerativeModel *a2 = nil; MLModel *a3 = nil; model *a4 = nil; prompt *a5 = nil; foundation *a6 = nil; foundationmodels *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("LanguageModelSession *a0 = nil; SystemLanguageModel *a1 = nil; GenerativeModel *a2 = nil; MLModel *a3 = nil; model *a4 = nil; prompt *a5 = nil; foundation *a6 = nil; foundationmodels *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "MLModel", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("LanguageModelSession *a0 = nil; SystemLanguageModel *a1 = nil; GenerativeModel *a2 = nil; MLModel *a3 = nil; model *a4 = nil; prompt *a5 = nil; foundation *a6 = nil; foundationmodels *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("LanguageModelSession *a0 = nil; SystemLanguageModel *a1 = nil; GenerativeModel *a2 = nil; MLModel *a3 = nil; model *a4 = nil; prompt *a5 = nil; foundation *a6 = nil; foundationmodels *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun ondeviceai386DartCsHtmlPythonConfirm() {
        // v0.1.386 ondeviceai audit: Dart GenerativeModel stays plain, C# GenerativeModel stays plain; HTML data-model and model dye as before, Python GenerativeModel stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: GenerativeModel = x; var a1: ChatSession = x; var a2: GenerateContentResponse = x; var a3: Summarizer = x; var a4: Proofreader = x; var a5: Rewriter = x; var a6: ImageDescriber = x; var a7: FeatureStatus = x; var a8: GenAiException = x; var a9: model = x; var a10: prompt = x; var a11: flutter = x; var a12: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: GenerativeModel = x; var a1: ChatSession = x; var a2: GenerateContentResponse = x; var a3: Summarizer = x; var a4: Proofreader = x; var a5: Rewriter = x; var a6: ImageDescriber = x; var a7: FeatureStatus = x; var a8: GenAiException = x; var a9: model = x; var a10: prompt = x; var a11: flutter = x; var a12: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: GenerativeModel = x; var a1: ChatSession = x; var a2: GenerateContentResponse = x; var a3: Summarizer = x; var a4: Proofreader = x; var a5: Rewriter = x; var a6: ImageDescriber = x; var a7: FeatureStatus = x; var a8: GenAiException = x; var a9: model = x; var a10: prompt = x; var a11: flutter = x; var a12: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: GenerativeModel = x; var a1: ChatSession = x; var a2: GenerateContentResponse = x; var a3: Summarizer = x; var a4: Proofreader = x; var a5: Rewriter = x; var a6: ImageDescriber = x; var a7: FeatureStatus = x; var a8: GenAiException = x; var a9: model = x; var a10: prompt = x; var a11: flutter = x; var a12: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "LearningModelSession", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("IChatClient a0 = null; ChatMessage a1 = null; ChatResponse a2 = null; GenerativeModel a3 = null; LanguageModelSession a4 = null; LearningModelSession a5 = null; SystemLanguageModel a6 = null; model a7 = null; prompt a8 = null; windows a9 = null; system a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("IChatClient a0 = null; ChatMessage a1 = null; ChatResponse a2 = null; GenerativeModel a3 = null; LanguageModelSession a4 = null; LearningModelSession a5 = null; SystemLanguageModel a6 = null; model a7 = null; prompt a8 = null; windows a9 = null; system a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "LearningModelSession", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("IChatClient a0 = null; ChatMessage a1 = null; ChatResponse a2 = null; GenerativeModel a3 = null; LanguageModelSession a4 = null; LearningModelSession a5 = null; SystemLanguageModel a6 = null; model a7 = null; prompt a8 = null; windows a9 = null; system a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("IChatClient a0 = null; ChatMessage a1 = null; ChatResponse a2 = null; GenerativeModel a3 = null; LanguageModelSession a4 = null; LearningModelSession a5 = null; SystemLanguageModel a6 = null; model a7 = null; prompt a8 = null; windows a9 = null; system a10 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-model", "model", "</div", "<script", "</script"),
            keywords("<div data-model=\"app\" model=\"x\"></div><script>const a = model;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-model=\"app\" model=\"x\"></div><script>const a = model;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-model", "model", "</div", "<script", "</script"),
            keywords("<div data-model=\"app\" model=\"x\"></div><script>const a = model;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-model=\"app\" model=\"x\"></div><script>const a = model;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = GenerativeModel\nb = LanguageModelSession\nc = Summarizer\nd = model\ne = prompt\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = GenerativeModel\nb = LanguageModelSession\nc = Summarizer\nd = model\ne = prompt\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = GenerativeModel\nb = LanguageModelSession\nc = Summarizer\nd = model\ne = prompt\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = GenerativeModel\nb = LanguageModelSession\nc = Summarizer\nd = model\ne = prompt\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: LanguageModelManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: LanguageModelManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 386\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 386\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 386\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 386\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = LanguageModelManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = LanguageModelManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 386; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 386; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 386\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 386\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 386\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 386\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 386; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 386; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 386; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 386; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: LanguageModelManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: LanguageModelManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 386\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 386\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 386\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 386\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = LanguageModelManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = LanguageModelManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 386; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 386; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 386\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 386\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 386\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 386\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 386; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 386; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 386; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 386; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("LanguageModelManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("LanguageModelManager true", SyntaxLanguage.PLAIN)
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
            keywords("LanguageModelManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("LanguageModelManager true", SyntaxLanguage.PLAIN)
        )
    }
}
