package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageAppSearchTest: app-search audit tests
 * in v0.1.384 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class). */
class SyntaxLanguageAppSearchTest {

    @Test
    fun appsearch384KotlinJavaScala() {
        // v0.1.384 appsearch audit: Kotlin APP_SEARCH_SERVICE and PropertyPath, Java APP_SEARCH_SERVICE, Scala APP_SEARCH_SERVICE, AppSearchManager dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "AppSearchManager", "val", "AppSearchSession", "val", "SearchSpec", "val", "GenericDocument", "val", "AppSearchSchema", "val", "PutDocumentsRequest", "val", "GetByDocumentIdRequest", "val", "RemoveByDocumentIdRequest", "val", "AppSearchResult", "val", "AppSearchBatchResult", "val", "AppSearchException", "val", "SearchSuggestionSpec", "val", "SearchSuggestionResult", "val", "JoinSpec", "val", "SearchResults", "val", "SearchResult", "val", "PropertyPath", "val", "SearchManager", "val", "SearchableInfo", "val", "SearchRecentSuggestions", "val", "SearchRecentSuggestionsProvider", "val", "createGlobalSearchSession", "val", "createSearchSession", "val", "getByDocumentId", "val", "requestFlush", "val", "setSchema", "val", "getSchema", "val", "getStorageInfo", "val", "registerObserverCallback", "val", "unregisterObserverCallback", "val", "getNextPage", "val", "getDocument", "val", "getMatchInfos", "val", "getRankingSignal", "val", "getPropertyPath", "val", "getNamespace", "val", "getSchemaType", "val", "getCreationTimestampMillis", "val", "getTtlMillis", "val", "getScore", "val", "getPropertyNames", "val", "getPropertyString", "val", "getPropertyStringArray", "val", "getPropertyLong", "val", "getPropertyDouble", "val", "getPropertyBoolean", "val", "getPropertyBytes", "val", "getPropertyDocument", "val", "getPropertyDocumentArray", "val", "APP_SEARCH_SERVICE", "val", "SEARCH_SERVICE", "val", "AppFunctionManager", "val", "AppFunctionService", "val", "AppFunctionContext", "val", "AppFunctionMetadata", "val", "AppFunctionPackageMetadata", "val", "AppFunctionSearchSpec", "val", "ExecuteAppFunctionRequest", "val", "ExecuteAppFunctionResponse", "val", "AppFunctionException", "val", "executeAppFunction", "val", "searchAppFunctions", "val", "isAppFunctionEnabled", "val", "setAppFunctionEnabled", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: AppSearchManager = x; val a1: AppSearchSession = x; val a2: SearchSpec = x; val a3: GenericDocument = x; val a4: AppSearchSchema = x; val a5: PutDocumentsRequest = x; val a6: GetByDocumentIdRequest = x; val a7: RemoveByDocumentIdRequest = x; val a8: AppSearchResult = x; val a9: AppSearchBatchResult = x; val a10: AppSearchException = x; val a11: SearchSuggestionSpec = x; val a12: SearchSuggestionResult = x; val a13: JoinSpec = x; val a14: SearchResults = x; val a15: SearchResult = x; val a16: PropertyPath = x; val a17: SearchManager = x; val a18: SearchableInfo = x; val a19: SearchRecentSuggestions = x; val a20: SearchRecentSuggestionsProvider = x; val a21: createGlobalSearchSession = x; val a22: createSearchSession = x; val a23: getByDocumentId = x; val a24: requestFlush = x; val a25: setSchema = x; val a26: getSchema = x; val a27: getStorageInfo = x; val a28: registerObserverCallback = x; val a29: unregisterObserverCallback = x; val a30: getNextPage = x; val a31: getDocument = x; val a32: getMatchInfos = x; val a33: getRankingSignal = x; val a34: getPropertyPath = x; val a35: getNamespace = x; val a36: getSchemaType = x; val a37: getCreationTimestampMillis = x; val a38: getTtlMillis = x; val a39: getScore = x; val a40: getPropertyNames = x; val a41: getPropertyString = x; val a42: getPropertyStringArray = x; val a43: getPropertyLong = x; val a44: getPropertyDouble = x; val a45: getPropertyBoolean = x; val a46: getPropertyBytes = x; val a47: getPropertyDocument = x; val a48: getPropertyDocumentArray = x; val a49: APP_SEARCH_SERVICE = x; val a50: SEARCH_SERVICE = x; val a51: AppFunctionManager = x; val a52: AppFunctionService = x; val a53: AppFunctionContext = x; val a54: AppFunctionMetadata = x; val a55: AppFunctionPackageMetadata = x; val a56: AppFunctionSearchSpec = x; val a57: ExecuteAppFunctionRequest = x; val a58: ExecuteAppFunctionResponse = x; val a59: AppFunctionException = x; val a60: executeAppFunction = x; val a61: searchAppFunctions = x; val a62: isAppFunctionEnabled = x; val a63: setAppFunctionEnabled = x; val a64: search = x; val a65: document = x; val a66: function = x; val a67: android = x; val a68: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AppSearchManager = x; val a1: AppSearchSession = x; val a2: SearchSpec = x; val a3: GenericDocument = x; val a4: AppSearchSchema = x; val a5: PutDocumentsRequest = x; val a6: GetByDocumentIdRequest = x; val a7: RemoveByDocumentIdRequest = x; val a8: AppSearchResult = x; val a9: AppSearchBatchResult = x; val a10: AppSearchException = x; val a11: SearchSuggestionSpec = x; val a12: SearchSuggestionResult = x; val a13: JoinSpec = x; val a14: SearchResults = x; val a15: SearchResult = x; val a16: PropertyPath = x; val a17: SearchManager = x; val a18: SearchableInfo = x; val a19: SearchRecentSuggestions = x; val a20: SearchRecentSuggestionsProvider = x; val a21: createGlobalSearchSession = x; val a22: createSearchSession = x; val a23: getByDocumentId = x; val a24: requestFlush = x; val a25: setSchema = x; val a26: getSchema = x; val a27: getStorageInfo = x; val a28: registerObserverCallback = x; val a29: unregisterObserverCallback = x; val a30: getNextPage = x; val a31: getDocument = x; val a32: getMatchInfos = x; val a33: getRankingSignal = x; val a34: getPropertyPath = x; val a35: getNamespace = x; val a36: getSchemaType = x; val a37: getCreationTimestampMillis = x; val a38: getTtlMillis = x; val a39: getScore = x; val a40: getPropertyNames = x; val a41: getPropertyString = x; val a42: getPropertyStringArray = x; val a43: getPropertyLong = x; val a44: getPropertyDouble = x; val a45: getPropertyBoolean = x; val a46: getPropertyBytes = x; val a47: getPropertyDocument = x; val a48: getPropertyDocumentArray = x; val a49: APP_SEARCH_SERVICE = x; val a50: SEARCH_SERVICE = x; val a51: AppFunctionManager = x; val a52: AppFunctionService = x; val a53: AppFunctionContext = x; val a54: AppFunctionMetadata = x; val a55: AppFunctionPackageMetadata = x; val a56: AppFunctionSearchSpec = x; val a57: ExecuteAppFunctionRequest = x; val a58: ExecuteAppFunctionResponse = x; val a59: AppFunctionException = x; val a60: executeAppFunction = x; val a61: searchAppFunctions = x; val a62: isAppFunctionEnabled = x; val a63: setAppFunctionEnabled = x; val a64: search = x; val a65: document = x; val a66: function = x; val a67: android = x; val a68: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "AppSearchManager", "val", "SearchSpec", "val", "GenericDocument", "val", "RANKING_STRATEGY_NONE", "val", "RANKING_STRATEGY_DOCUMENT_SCORE", "val", "RANKING_STRATEGY_CREATION_TIMESTAMP", "val", "RANKING_STRATEGY_RELEVANCE_SCORE", "val", "RANKING_STRATEGY_SYSTEM_USAGE_COUNT", "val", "RANKING_STRATEGY_SYSTEM_USAGE_LAST_USED_TIMESTAMP", "val", "RANKING_STRATEGY_JOIN_AGGREGATE_SCORE", "val", "ORDER_DESCENDING", "val", "ORDER_ASCENDING", "val", "TERM_MATCH_EXACT_ONLY", "val", "TERM_MATCH_PREFIX", "val", "JOIN_TYPE_AGGREGATE_SCORE", "val", "setRankingStrategy", "val", "setOrder", "val", "setTermMatch", "val", "addFilterSchemas", "val", "addFilterNamespaces", "val", "addFilterPackageNames", "val", "setResultCountPerPage", "val", "addProjection", "val", "setSnippetCount", "val", "setSnippetCountPerProperty", "val", "setMaxSnippetSize", "val", "setNumericSearchEnabled", "val", "setListFilterQueryLanguageEnabled", "val", "setVerbatimSearchEnabled", "val", "addFilterProperties", "val", "setSearchSourceLogTag", "val", "setJoinSpec", "val", "setPropertyWeights", "val", "val", "val", "setSchemaTypeVisibilityForPackage", "val", "getSearchableInfo", "val", "getSearchablesInGlobalSearch", "val", "triggerSearch", "val", "startSearch", "val", "setOnDismissListener", "val", "setOnCancelListener", "val", "OnDismissListener", "val", "OnCancelListener", "val", "INTENT_ACTION_SEARCH", "val", "INTENT_ACTION_GLOBAL_SEARCH", "val", "INTENT_ACTION_WEB_SEARCH", "val", "SUGGEST_COLUMN_TEXT_1", "val", "SUGGEST_COLUMN_TEXT_2", "val", "SUGGEST_COLUMN_INTENT_ACTION", "val", "AppFunctionData", "val", "val", "onExecuteFunction", "val", "val", "val", "val", "INDEXING_TYPE_NONE", "val", "INDEXING_TYPE_EXACT_TERMS", "val", "INDEXING_TYPE_PREFIXES", "val", "TOKENIZER_TYPE_NONE", "val", "TOKENIZER_TYPE_PLAIN", "val", "TOKENIZER_TYPE_RFC822", "val", "TOKENIZER_TYPE_VERBATIM", "val", "RESULT_OK", "val", "RESULT_INTERNAL_ERROR", "val", "RESULT_NOT_FOUND", "val", "RESULT_INVALID_ARGUMENT", "val", "RESULT_IO_ERROR", "val", "RESULT_SECURITY_ERROR", "val", "getResultCode", "val", "getErrorMessage", "val", "getFailure", "val", "isSuccess", "val", "getResults", "val", "getSuccesses", "val", "getFailures", "val", "ObserverCallback", "val", "ChangeInfo", "val", "SchemaChangeInfo", "val", "DocumentChangeInfo", "val", "getChangedDocumentInfos", "val", "getChangedSchemaNames", "val", "AppSearchBlobHandle", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: AppSearchManager = x; val a1: SearchSpec = x; val a2: GenericDocument = x; val a3: RANKING_STRATEGY_NONE = x; val a4: RANKING_STRATEGY_DOCUMENT_SCORE = x; val a5: RANKING_STRATEGY_CREATION_TIMESTAMP = x; val a6: RANKING_STRATEGY_RELEVANCE_SCORE = x; val a7: RANKING_STRATEGY_SYSTEM_USAGE_COUNT = x; val a8: RANKING_STRATEGY_SYSTEM_USAGE_LAST_USED_TIMESTAMP = x; val a9: RANKING_STRATEGY_JOIN_AGGREGATE_SCORE = x; val a10: ORDER_DESCENDING = x; val a11: ORDER_ASCENDING = x; val a12: TERM_MATCH_EXACT_ONLY = x; val a13: TERM_MATCH_PREFIX = x; val a14: JOIN_TYPE_AGGREGATE_SCORE = x; val a15: setRankingStrategy = x; val a16: setOrder = x; val a17: setTermMatch = x; val a18: addFilterSchemas = x; val a19: addFilterNamespaces = x; val a20: addFilterPackageNames = x; val a21: setResultCountPerPage = x; val a22: addProjection = x; val a23: setSnippetCount = x; val a24: setSnippetCountPerProperty = x; val a25: setMaxSnippetSize = x; val a26: setNumericSearchEnabled = x; val a27: setListFilterQueryLanguageEnabled = x; val a28: setVerbatimSearchEnabled = x; val a29: addFilterProperties = x; val a30: setSearchSourceLogTag = x; val a31: setJoinSpec = x; val a32: setPropertyWeights = x; val a33: setDocumentClass = x; val a34: addDocumentClasses = x; val a35: setSchemaTypeVisibilityForPackage = x; val a36: getSearchableInfo = x; val a37: getSearchablesInGlobalSearch = x; val a38: triggerSearch = x; val a39: startSearch = x; val a40: setOnDismissListener = x; val a41: setOnCancelListener = x; val a42: OnDismissListener = x; val a43: OnCancelListener = x; val a44: INTENT_ACTION_SEARCH = x; val a45: INTENT_ACTION_GLOBAL_SEARCH = x; val a46: INTENT_ACTION_WEB_SEARCH = x; val a47: SUGGEST_COLUMN_TEXT_1 = x; val a48: SUGGEST_COLUMN_TEXT_2 = x; val a49: SUGGEST_COLUMN_INTENT_ACTION = x; val a50: AppFunctionData = x; val a51: getAppFunctionMetadata = x; val a52: onExecuteFunction = x; val a53: APP_FUNCTION_SERVICE = x; val a54: BIND_APP_FUNCTION_SERVICE = x; val a55: EXECUTE_APP_FUNCTIONS = x; val a56: INDEXING_TYPE_NONE = x; val a57: INDEXING_TYPE_EXACT_TERMS = x; val a58: INDEXING_TYPE_PREFIXES = x; val a59: TOKENIZER_TYPE_NONE = x; val a60: TOKENIZER_TYPE_PLAIN = x; val a61: TOKENIZER_TYPE_RFC822 = x; val a62: TOKENIZER_TYPE_VERBATIM = x; val a63: RESULT_OK = x; val a64: RESULT_INTERNAL_ERROR = x; val a65: RESULT_NOT_FOUND = x; val a66: RESULT_INVALID_ARGUMENT = x; val a67: RESULT_IO_ERROR = x; val a68: RESULT_SECURITY_ERROR = x; val a69: getResultCode = x; val a70: getErrorMessage = x; val a71: getFailure = x; val a72: isSuccess = x; val a73: getResults = x; val a74: getSuccesses = x; val a75: getFailures = x; val a76: ObserverCallback = x; val a77: ChangeInfo = x; val a78: SchemaChangeInfo = x; val a79: DocumentChangeInfo = x; val a80: getChangedDocumentInfos = x; val a81: getChangedSchemaNames = x; val a82: AppSearchBlobHandle = x; val a83: QUERY = x; val a84: APP_DATA = x; val a85: setPubliclyVisibleTargetPackage = x; val a86: addPubliclyVisibleTargetPackage = x; val a87: ERROR_FUNCTION_NOT_FOUND = x; val a88: ERROR_FUNCTION_DISABLED = x; val a89: search = x; val a90: document = x; val a91: function = x; val a92: android = x; val a93: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AppSearchManager = x; val a1: SearchSpec = x; val a2: GenericDocument = x; val a3: RANKING_STRATEGY_NONE = x; val a4: RANKING_STRATEGY_DOCUMENT_SCORE = x; val a5: RANKING_STRATEGY_CREATION_TIMESTAMP = x; val a6: RANKING_STRATEGY_RELEVANCE_SCORE = x; val a7: RANKING_STRATEGY_SYSTEM_USAGE_COUNT = x; val a8: RANKING_STRATEGY_SYSTEM_USAGE_LAST_USED_TIMESTAMP = x; val a9: RANKING_STRATEGY_JOIN_AGGREGATE_SCORE = x; val a10: ORDER_DESCENDING = x; val a11: ORDER_ASCENDING = x; val a12: TERM_MATCH_EXACT_ONLY = x; val a13: TERM_MATCH_PREFIX = x; val a14: JOIN_TYPE_AGGREGATE_SCORE = x; val a15: setRankingStrategy = x; val a16: setOrder = x; val a17: setTermMatch = x; val a18: addFilterSchemas = x; val a19: addFilterNamespaces = x; val a20: addFilterPackageNames = x; val a21: setResultCountPerPage = x; val a22: addProjection = x; val a23: setSnippetCount = x; val a24: setSnippetCountPerProperty = x; val a25: setMaxSnippetSize = x; val a26: setNumericSearchEnabled = x; val a27: setListFilterQueryLanguageEnabled = x; val a28: setVerbatimSearchEnabled = x; val a29: addFilterProperties = x; val a30: setSearchSourceLogTag = x; val a31: setJoinSpec = x; val a32: setPropertyWeights = x; val a33: setDocumentClass = x; val a34: addDocumentClasses = x; val a35: setSchemaTypeVisibilityForPackage = x; val a36: getSearchableInfo = x; val a37: getSearchablesInGlobalSearch = x; val a38: triggerSearch = x; val a39: startSearch = x; val a40: setOnDismissListener = x; val a41: setOnCancelListener = x; val a42: OnDismissListener = x; val a43: OnCancelListener = x; val a44: INTENT_ACTION_SEARCH = x; val a45: INTENT_ACTION_GLOBAL_SEARCH = x; val a46: INTENT_ACTION_WEB_SEARCH = x; val a47: SUGGEST_COLUMN_TEXT_1 = x; val a48: SUGGEST_COLUMN_TEXT_2 = x; val a49: SUGGEST_COLUMN_INTENT_ACTION = x; val a50: AppFunctionData = x; val a51: getAppFunctionMetadata = x; val a52: onExecuteFunction = x; val a53: APP_FUNCTION_SERVICE = x; val a54: BIND_APP_FUNCTION_SERVICE = x; val a55: EXECUTE_APP_FUNCTIONS = x; val a56: INDEXING_TYPE_NONE = x; val a57: INDEXING_TYPE_EXACT_TERMS = x; val a58: INDEXING_TYPE_PREFIXES = x; val a59: TOKENIZER_TYPE_NONE = x; val a60: TOKENIZER_TYPE_PLAIN = x; val a61: TOKENIZER_TYPE_RFC822 = x; val a62: TOKENIZER_TYPE_VERBATIM = x; val a63: RESULT_OK = x; val a64: RESULT_INTERNAL_ERROR = x; val a65: RESULT_NOT_FOUND = x; val a66: RESULT_INVALID_ARGUMENT = x; val a67: RESULT_IO_ERROR = x; val a68: RESULT_SECURITY_ERROR = x; val a69: getResultCode = x; val a70: getErrorMessage = x; val a71: getFailure = x; val a72: isSuccess = x; val a73: getResults = x; val a74: getSuccesses = x; val a75: getFailures = x; val a76: ObserverCallback = x; val a77: ChangeInfo = x; val a78: SchemaChangeInfo = x; val a79: DocumentChangeInfo = x; val a80: getChangedDocumentInfos = x; val a81: getChangedSchemaNames = x; val a82: AppSearchBlobHandle = x; val a83: QUERY = x; val a84: APP_DATA = x; val a85: setPubliclyVisibleTargetPackage = x; val a86: addPubliclyVisibleTargetPackage = x; val a87: ERROR_FUNCTION_NOT_FOUND = x; val a88: ERROR_FUNCTION_DISABLED = x; val a89: search = x; val a90: document = x; val a91: function = x; val a92: android = x; val a93: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("AppSearchManager", "null", "AppSearchSession", "null", "SearchSpec", "null", "GenericDocument", "null", "AppSearchSchema", "null", "PutDocumentsRequest", "null", "GetByDocumentIdRequest", "null", "RemoveByDocumentIdRequest", "null", "AppSearchResult", "null", "AppSearchBatchResult", "null", "AppSearchException", "null", "SearchSuggestionSpec", "null", "SearchSuggestionResult", "null", "JoinSpec", "null", "SearchResults", "null", "SearchResult", "null", "PropertyPath", "null", "SearchManager", "null", "SearchableInfo", "null", "SearchRecentSuggestions", "null", "SearchRecentSuggestionsProvider", "null", "createGlobalSearchSession", "null", "createSearchSession", "null", "getByDocumentId", "null", "requestFlush", "null", "setSchema", "null", "getSchema", "null", "getStorageInfo", "null", "registerObserverCallback", "null", "unregisterObserverCallback", "null", "getNextPage", "null", "getDocument", "null", "getMatchInfos", "null", "getRankingSignal", "null", "getPropertyPath", "null", "getNamespace", "null", "getSchemaType", "null", "getCreationTimestampMillis", "null", "getTtlMillis", "null", "getScore", "null", "getPropertyNames", "null", "getPropertyString", "null", "getPropertyStringArray", "null", "getPropertyLong", "null", "getPropertyDouble", "null", "getPropertyBoolean", "null", "getPropertyBytes", "null", "getPropertyDocument", "null", "getPropertyDocumentArray", "null", "APP_SEARCH_SERVICE", "null", "SEARCH_SERVICE", "null", "AppFunctionManager", "null", "AppFunctionService", "null", "AppFunctionContext", "null", "AppFunctionMetadata", "null", "AppFunctionPackageMetadata", "null", "AppFunctionSearchSpec", "null", "ExecuteAppFunctionRequest", "null", "ExecuteAppFunctionResponse", "null", "AppFunctionException", "null", "executeAppFunction", "null", "searchAppFunctions", "null", "isAppFunctionEnabled", "null", "setAppFunctionEnabled", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("AppSearchManager a0 = null; AppSearchSession a1 = null; SearchSpec a2 = null; GenericDocument a3 = null; AppSearchSchema a4 = null; PutDocumentsRequest a5 = null; GetByDocumentIdRequest a6 = null; RemoveByDocumentIdRequest a7 = null; AppSearchResult a8 = null; AppSearchBatchResult a9 = null; AppSearchException a10 = null; SearchSuggestionSpec a11 = null; SearchSuggestionResult a12 = null; JoinSpec a13 = null; SearchResults a14 = null; SearchResult a15 = null; PropertyPath a16 = null; SearchManager a17 = null; SearchableInfo a18 = null; SearchRecentSuggestions a19 = null; SearchRecentSuggestionsProvider a20 = null; createGlobalSearchSession a21 = null; createSearchSession a22 = null; getByDocumentId a23 = null; requestFlush a24 = null; setSchema a25 = null; getSchema a26 = null; getStorageInfo a27 = null; registerObserverCallback a28 = null; unregisterObserverCallback a29 = null; getNextPage a30 = null; getDocument a31 = null; getMatchInfos a32 = null; getRankingSignal a33 = null; getPropertyPath a34 = null; getNamespace a35 = null; getSchemaType a36 = null; getCreationTimestampMillis a37 = null; getTtlMillis a38 = null; getScore a39 = null; getPropertyNames a40 = null; getPropertyString a41 = null; getPropertyStringArray a42 = null; getPropertyLong a43 = null; getPropertyDouble a44 = null; getPropertyBoolean a45 = null; getPropertyBytes a46 = null; getPropertyDocument a47 = null; getPropertyDocumentArray a48 = null; APP_SEARCH_SERVICE a49 = null; SEARCH_SERVICE a50 = null; AppFunctionManager a51 = null; AppFunctionService a52 = null; AppFunctionContext a53 = null; AppFunctionMetadata a54 = null; AppFunctionPackageMetadata a55 = null; AppFunctionSearchSpec a56 = null; ExecuteAppFunctionRequest a57 = null; ExecuteAppFunctionResponse a58 = null; AppFunctionException a59 = null; executeAppFunction a60 = null; searchAppFunctions a61 = null; isAppFunctionEnabled a62 = null; setAppFunctionEnabled a63 = null; search a64 = null; document a65 = null; function a66 = null; android a67 = null; androidx a68 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("AppSearchManager a0 = null; AppSearchSession a1 = null; SearchSpec a2 = null; GenericDocument a3 = null; AppSearchSchema a4 = null; PutDocumentsRequest a5 = null; GetByDocumentIdRequest a6 = null; RemoveByDocumentIdRequest a7 = null; AppSearchResult a8 = null; AppSearchBatchResult a9 = null; AppSearchException a10 = null; SearchSuggestionSpec a11 = null; SearchSuggestionResult a12 = null; JoinSpec a13 = null; SearchResults a14 = null; SearchResult a15 = null; PropertyPath a16 = null; SearchManager a17 = null; SearchableInfo a18 = null; SearchRecentSuggestions a19 = null; SearchRecentSuggestionsProvider a20 = null; createGlobalSearchSession a21 = null; createSearchSession a22 = null; getByDocumentId a23 = null; requestFlush a24 = null; setSchema a25 = null; getSchema a26 = null; getStorageInfo a27 = null; registerObserverCallback a28 = null; unregisterObserverCallback a29 = null; getNextPage a30 = null; getDocument a31 = null; getMatchInfos a32 = null; getRankingSignal a33 = null; getPropertyPath a34 = null; getNamespace a35 = null; getSchemaType a36 = null; getCreationTimestampMillis a37 = null; getTtlMillis a38 = null; getScore a39 = null; getPropertyNames a40 = null; getPropertyString a41 = null; getPropertyStringArray a42 = null; getPropertyLong a43 = null; getPropertyDouble a44 = null; getPropertyBoolean a45 = null; getPropertyBytes a46 = null; getPropertyDocument a47 = null; getPropertyDocumentArray a48 = null; APP_SEARCH_SERVICE a49 = null; SEARCH_SERVICE a50 = null; AppFunctionManager a51 = null; AppFunctionService a52 = null; AppFunctionContext a53 = null; AppFunctionMetadata a54 = null; AppFunctionPackageMetadata a55 = null; AppFunctionSearchSpec a56 = null; ExecuteAppFunctionRequest a57 = null; ExecuteAppFunctionResponse a58 = null; AppFunctionException a59 = null; executeAppFunction a60 = null; searchAppFunctions a61 = null; isAppFunctionEnabled a62 = null; setAppFunctionEnabled a63 = null; search a64 = null; document a65 = null; function a66 = null; android a67 = null; androidx a68 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("AppSearchManager", "null", "SearchSpec", "null", "GenericDocument", "null", "RANKING_STRATEGY_NONE", "null", "RANKING_STRATEGY_DOCUMENT_SCORE", "null", "RANKING_STRATEGY_CREATION_TIMESTAMP", "null", "RANKING_STRATEGY_RELEVANCE_SCORE", "null", "RANKING_STRATEGY_SYSTEM_USAGE_COUNT", "null", "RANKING_STRATEGY_SYSTEM_USAGE_LAST_USED_TIMESTAMP", "null", "RANKING_STRATEGY_JOIN_AGGREGATE_SCORE", "null", "ORDER_DESCENDING", "null", "ORDER_ASCENDING", "null", "TERM_MATCH_EXACT_ONLY", "null", "TERM_MATCH_PREFIX", "null", "JOIN_TYPE_AGGREGATE_SCORE", "null", "setRankingStrategy", "null", "setOrder", "null", "setTermMatch", "null", "addFilterSchemas", "null", "addFilterNamespaces", "null", "addFilterPackageNames", "null", "setResultCountPerPage", "null", "addProjection", "null", "setSnippetCount", "null", "setSnippetCountPerProperty", "null", "setMaxSnippetSize", "null", "setNumericSearchEnabled", "null", "setListFilterQueryLanguageEnabled", "null", "setVerbatimSearchEnabled", "null", "addFilterProperties", "null", "setSearchSourceLogTag", "null", "setJoinSpec", "null", "setPropertyWeights", "null", "null", "null", "setSchemaTypeVisibilityForPackage", "null", "getSearchableInfo", "null", "getSearchablesInGlobalSearch", "null", "triggerSearch", "null", "startSearch", "null", "setOnDismissListener", "null", "setOnCancelListener", "null", "OnDismissListener", "null", "OnCancelListener", "null", "INTENT_ACTION_SEARCH", "null", "INTENT_ACTION_GLOBAL_SEARCH", "null", "INTENT_ACTION_WEB_SEARCH", "null", "SUGGEST_COLUMN_TEXT_1", "null", "SUGGEST_COLUMN_TEXT_2", "null", "SUGGEST_COLUMN_INTENT_ACTION", "null", "AppFunctionData", "null", "null", "onExecuteFunction", "null", "null", "null", "null", "INDEXING_TYPE_NONE", "null", "INDEXING_TYPE_EXACT_TERMS", "null", "INDEXING_TYPE_PREFIXES", "null", "TOKENIZER_TYPE_NONE", "null", "TOKENIZER_TYPE_PLAIN", "null", "TOKENIZER_TYPE_RFC822", "null", "TOKENIZER_TYPE_VERBATIM", "null", "RESULT_OK", "null", "RESULT_INTERNAL_ERROR", "null", "RESULT_NOT_FOUND", "null", "RESULT_INVALID_ARGUMENT", "null", "RESULT_IO_ERROR", "null", "RESULT_SECURITY_ERROR", "null", "getResultCode", "null", "getErrorMessage", "null", "getFailure", "null", "isSuccess", "null", "getResults", "null", "getSuccesses", "null", "getFailures", "null", "ObserverCallback", "null", "ChangeInfo", "null", "SchemaChangeInfo", "null", "DocumentChangeInfo", "null", "getChangedDocumentInfos", "null", "getChangedSchemaNames", "null", "AppSearchBlobHandle", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("AppSearchManager a0 = null; SearchSpec a1 = null; GenericDocument a2 = null; RANKING_STRATEGY_NONE a3 = null; RANKING_STRATEGY_DOCUMENT_SCORE a4 = null; RANKING_STRATEGY_CREATION_TIMESTAMP a5 = null; RANKING_STRATEGY_RELEVANCE_SCORE a6 = null; RANKING_STRATEGY_SYSTEM_USAGE_COUNT a7 = null; RANKING_STRATEGY_SYSTEM_USAGE_LAST_USED_TIMESTAMP a8 = null; RANKING_STRATEGY_JOIN_AGGREGATE_SCORE a9 = null; ORDER_DESCENDING a10 = null; ORDER_ASCENDING a11 = null; TERM_MATCH_EXACT_ONLY a12 = null; TERM_MATCH_PREFIX a13 = null; JOIN_TYPE_AGGREGATE_SCORE a14 = null; setRankingStrategy a15 = null; setOrder a16 = null; setTermMatch a17 = null; addFilterSchemas a18 = null; addFilterNamespaces a19 = null; addFilterPackageNames a20 = null; setResultCountPerPage a21 = null; addProjection a22 = null; setSnippetCount a23 = null; setSnippetCountPerProperty a24 = null; setMaxSnippetSize a25 = null; setNumericSearchEnabled a26 = null; setListFilterQueryLanguageEnabled a27 = null; setVerbatimSearchEnabled a28 = null; addFilterProperties a29 = null; setSearchSourceLogTag a30 = null; setJoinSpec a31 = null; setPropertyWeights a32 = null; setDocumentClass a33 = null; addDocumentClasses a34 = null; setSchemaTypeVisibilityForPackage a35 = null; getSearchableInfo a36 = null; getSearchablesInGlobalSearch a37 = null; triggerSearch a38 = null; startSearch a39 = null; setOnDismissListener a40 = null; setOnCancelListener a41 = null; OnDismissListener a42 = null; OnCancelListener a43 = null; INTENT_ACTION_SEARCH a44 = null; INTENT_ACTION_GLOBAL_SEARCH a45 = null; INTENT_ACTION_WEB_SEARCH a46 = null; SUGGEST_COLUMN_TEXT_1 a47 = null; SUGGEST_COLUMN_TEXT_2 a48 = null; SUGGEST_COLUMN_INTENT_ACTION a49 = null; AppFunctionData a50 = null; getAppFunctionMetadata a51 = null; onExecuteFunction a52 = null; APP_FUNCTION_SERVICE a53 = null; BIND_APP_FUNCTION_SERVICE a54 = null; EXECUTE_APP_FUNCTIONS a55 = null; INDEXING_TYPE_NONE a56 = null; INDEXING_TYPE_EXACT_TERMS a57 = null; INDEXING_TYPE_PREFIXES a58 = null; TOKENIZER_TYPE_NONE a59 = null; TOKENIZER_TYPE_PLAIN a60 = null; TOKENIZER_TYPE_RFC822 a61 = null; TOKENIZER_TYPE_VERBATIM a62 = null; RESULT_OK a63 = null; RESULT_INTERNAL_ERROR a64 = null; RESULT_NOT_FOUND a65 = null; RESULT_INVALID_ARGUMENT a66 = null; RESULT_IO_ERROR a67 = null; RESULT_SECURITY_ERROR a68 = null; getResultCode a69 = null; getErrorMessage a70 = null; getFailure a71 = null; isSuccess a72 = null; getResults a73 = null; getSuccesses a74 = null; getFailures a75 = null; ObserverCallback a76 = null; ChangeInfo a77 = null; SchemaChangeInfo a78 = null; DocumentChangeInfo a79 = null; getChangedDocumentInfos a80 = null; getChangedSchemaNames a81 = null; AppSearchBlobHandle a82 = null; QUERY a83 = null; APP_DATA a84 = null; setPubliclyVisibleTargetPackage a85 = null; addPubliclyVisibleTargetPackage a86 = null; ERROR_FUNCTION_NOT_FOUND a87 = null; ERROR_FUNCTION_DISABLED a88 = null; search a89 = null; document a90 = null; function a91 = null; android a92 = null; androidx a93 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("AppSearchManager a0 = null; SearchSpec a1 = null; GenericDocument a2 = null; RANKING_STRATEGY_NONE a3 = null; RANKING_STRATEGY_DOCUMENT_SCORE a4 = null; RANKING_STRATEGY_CREATION_TIMESTAMP a5 = null; RANKING_STRATEGY_RELEVANCE_SCORE a6 = null; RANKING_STRATEGY_SYSTEM_USAGE_COUNT a7 = null; RANKING_STRATEGY_SYSTEM_USAGE_LAST_USED_TIMESTAMP a8 = null; RANKING_STRATEGY_JOIN_AGGREGATE_SCORE a9 = null; ORDER_DESCENDING a10 = null; ORDER_ASCENDING a11 = null; TERM_MATCH_EXACT_ONLY a12 = null; TERM_MATCH_PREFIX a13 = null; JOIN_TYPE_AGGREGATE_SCORE a14 = null; setRankingStrategy a15 = null; setOrder a16 = null; setTermMatch a17 = null; addFilterSchemas a18 = null; addFilterNamespaces a19 = null; addFilterPackageNames a20 = null; setResultCountPerPage a21 = null; addProjection a22 = null; setSnippetCount a23 = null; setSnippetCountPerProperty a24 = null; setMaxSnippetSize a25 = null; setNumericSearchEnabled a26 = null; setListFilterQueryLanguageEnabled a27 = null; setVerbatimSearchEnabled a28 = null; addFilterProperties a29 = null; setSearchSourceLogTag a30 = null; setJoinSpec a31 = null; setPropertyWeights a32 = null; setDocumentClass a33 = null; addDocumentClasses a34 = null; setSchemaTypeVisibilityForPackage a35 = null; getSearchableInfo a36 = null; getSearchablesInGlobalSearch a37 = null; triggerSearch a38 = null; startSearch a39 = null; setOnDismissListener a40 = null; setOnCancelListener a41 = null; OnDismissListener a42 = null; OnCancelListener a43 = null; INTENT_ACTION_SEARCH a44 = null; INTENT_ACTION_GLOBAL_SEARCH a45 = null; INTENT_ACTION_WEB_SEARCH a46 = null; SUGGEST_COLUMN_TEXT_1 a47 = null; SUGGEST_COLUMN_TEXT_2 a48 = null; SUGGEST_COLUMN_INTENT_ACTION a49 = null; AppFunctionData a50 = null; getAppFunctionMetadata a51 = null; onExecuteFunction a52 = null; APP_FUNCTION_SERVICE a53 = null; BIND_APP_FUNCTION_SERVICE a54 = null; EXECUTE_APP_FUNCTIONS a55 = null; INDEXING_TYPE_NONE a56 = null; INDEXING_TYPE_EXACT_TERMS a57 = null; INDEXING_TYPE_PREFIXES a58 = null; TOKENIZER_TYPE_NONE a59 = null; TOKENIZER_TYPE_PLAIN a60 = null; TOKENIZER_TYPE_RFC822 a61 = null; TOKENIZER_TYPE_VERBATIM a62 = null; RESULT_OK a63 = null; RESULT_INTERNAL_ERROR a64 = null; RESULT_NOT_FOUND a65 = null; RESULT_INVALID_ARGUMENT a66 = null; RESULT_IO_ERROR a67 = null; RESULT_SECURITY_ERROR a68 = null; getResultCode a69 = null; getErrorMessage a70 = null; getFailure a71 = null; isSuccess a72 = null; getResults a73 = null; getSuccesses a74 = null; getFailures a75 = null; ObserverCallback a76 = null; ChangeInfo a77 = null; SchemaChangeInfo a78 = null; DocumentChangeInfo a79 = null; getChangedDocumentInfos a80 = null; getChangedSchemaNames a81 = null; AppSearchBlobHandle a82 = null; QUERY a83 = null; APP_DATA a84 = null; setPubliclyVisibleTargetPackage a85 = null; addPubliclyVisibleTargetPackage a86 = null; ERROR_FUNCTION_NOT_FOUND a87 = null; ERROR_FUNCTION_DISABLED a88 = null; search a89 = null; document a90 = null; function a91 = null; android a92 = null; androidx a93 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "AppSearchManager", "null", "val", "AppSearchSession", "null", "val", "SearchSpec", "null", "val", "GenericDocument", "null", "val", "AppSearchSchema", "null", "val", "PutDocumentsRequest", "null", "val", "GetByDocumentIdRequest", "null", "val", "RemoveByDocumentIdRequest", "null", "val", "AppSearchResult", "null", "val", "AppSearchBatchResult", "null", "val", "AppSearchException", "null", "val", "SearchSuggestionSpec", "null", "val", "SearchSuggestionResult", "null", "val", "JoinSpec", "null", "val", "SearchResults", "null", "val", "SearchResult", "null", "val", "PropertyPath", "null", "val", "SearchManager", "null", "val", "SearchableInfo", "null", "val", "SearchRecentSuggestions", "null", "val", "SearchRecentSuggestionsProvider", "null", "val", "createGlobalSearchSession", "null", "val", "createSearchSession", "null", "val", "getByDocumentId", "null", "val", "requestFlush", "null", "val", "setSchema", "null", "val", "getSchema", "null", "val", "getStorageInfo", "null", "val", "registerObserverCallback", "null", "val", "unregisterObserverCallback", "null", "val", "getNextPage", "null", "val", "getDocument", "null", "val", "getMatchInfos", "null", "val", "getRankingSignal", "null", "val", "getPropertyPath", "null", "val", "getNamespace", "null", "val", "getSchemaType", "null", "val", "getCreationTimestampMillis", "null", "val", "getTtlMillis", "null", "val", "getScore", "null", "val", "getPropertyNames", "null", "val", "getPropertyString", "null", "val", "getPropertyStringArray", "null", "val", "getPropertyLong", "null", "val", "getPropertyDouble", "null", "val", "getPropertyBoolean", "null", "val", "getPropertyBytes", "null", "val", "getPropertyDocument", "null", "val", "getPropertyDocumentArray", "null", "val", "APP_SEARCH_SERVICE", "null", "val", "SEARCH_SERVICE", "null", "val", "AppFunctionManager", "null", "val", "AppFunctionService", "null", "val", "AppFunctionContext", "null", "val", "AppFunctionMetadata", "null", "val", "AppFunctionPackageMetadata", "null", "val", "AppFunctionSearchSpec", "null", "val", "ExecuteAppFunctionRequest", "null", "val", "ExecuteAppFunctionResponse", "null", "val", "AppFunctionException", "null", "val", "executeAppFunction", "null", "val", "searchAppFunctions", "null", "val", "isAppFunctionEnabled", "null", "val", "setAppFunctionEnabled", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: AppSearchManager = null; val a1: AppSearchSession = null; val a2: SearchSpec = null; val a3: GenericDocument = null; val a4: AppSearchSchema = null; val a5: PutDocumentsRequest = null; val a6: GetByDocumentIdRequest = null; val a7: RemoveByDocumentIdRequest = null; val a8: AppSearchResult = null; val a9: AppSearchBatchResult = null; val a10: AppSearchException = null; val a11: SearchSuggestionSpec = null; val a12: SearchSuggestionResult = null; val a13: JoinSpec = null; val a14: SearchResults = null; val a15: SearchResult = null; val a16: PropertyPath = null; val a17: SearchManager = null; val a18: SearchableInfo = null; val a19: SearchRecentSuggestions = null; val a20: SearchRecentSuggestionsProvider = null; val a21: createGlobalSearchSession = null; val a22: createSearchSession = null; val a23: getByDocumentId = null; val a24: requestFlush = null; val a25: setSchema = null; val a26: getSchema = null; val a27: getStorageInfo = null; val a28: registerObserverCallback = null; val a29: unregisterObserverCallback = null; val a30: getNextPage = null; val a31: getDocument = null; val a32: getMatchInfos = null; val a33: getRankingSignal = null; val a34: getPropertyPath = null; val a35: getNamespace = null; val a36: getSchemaType = null; val a37: getCreationTimestampMillis = null; val a38: getTtlMillis = null; val a39: getScore = null; val a40: getPropertyNames = null; val a41: getPropertyString = null; val a42: getPropertyStringArray = null; val a43: getPropertyLong = null; val a44: getPropertyDouble = null; val a45: getPropertyBoolean = null; val a46: getPropertyBytes = null; val a47: getPropertyDocument = null; val a48: getPropertyDocumentArray = null; val a49: APP_SEARCH_SERVICE = null; val a50: SEARCH_SERVICE = null; val a51: AppFunctionManager = null; val a52: AppFunctionService = null; val a53: AppFunctionContext = null; val a54: AppFunctionMetadata = null; val a55: AppFunctionPackageMetadata = null; val a56: AppFunctionSearchSpec = null; val a57: ExecuteAppFunctionRequest = null; val a58: ExecuteAppFunctionResponse = null; val a59: AppFunctionException = null; val a60: executeAppFunction = null; val a61: searchAppFunctions = null; val a62: isAppFunctionEnabled = null; val a63: setAppFunctionEnabled = null; val a64: search = null; val a65: document = null; val a66: function = null; val a67: android = null; val a68: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AppSearchManager = null; val a1: AppSearchSession = null; val a2: SearchSpec = null; val a3: GenericDocument = null; val a4: AppSearchSchema = null; val a5: PutDocumentsRequest = null; val a6: GetByDocumentIdRequest = null; val a7: RemoveByDocumentIdRequest = null; val a8: AppSearchResult = null; val a9: AppSearchBatchResult = null; val a10: AppSearchException = null; val a11: SearchSuggestionSpec = null; val a12: SearchSuggestionResult = null; val a13: JoinSpec = null; val a14: SearchResults = null; val a15: SearchResult = null; val a16: PropertyPath = null; val a17: SearchManager = null; val a18: SearchableInfo = null; val a19: SearchRecentSuggestions = null; val a20: SearchRecentSuggestionsProvider = null; val a21: createGlobalSearchSession = null; val a22: createSearchSession = null; val a23: getByDocumentId = null; val a24: requestFlush = null; val a25: setSchema = null; val a26: getSchema = null; val a27: getStorageInfo = null; val a28: registerObserverCallback = null; val a29: unregisterObserverCallback = null; val a30: getNextPage = null; val a31: getDocument = null; val a32: getMatchInfos = null; val a33: getRankingSignal = null; val a34: getPropertyPath = null; val a35: getNamespace = null; val a36: getSchemaType = null; val a37: getCreationTimestampMillis = null; val a38: getTtlMillis = null; val a39: getScore = null; val a40: getPropertyNames = null; val a41: getPropertyString = null; val a42: getPropertyStringArray = null; val a43: getPropertyLong = null; val a44: getPropertyDouble = null; val a45: getPropertyBoolean = null; val a46: getPropertyBytes = null; val a47: getPropertyDocument = null; val a48: getPropertyDocumentArray = null; val a49: APP_SEARCH_SERVICE = null; val a50: SEARCH_SERVICE = null; val a51: AppFunctionManager = null; val a52: AppFunctionService = null; val a53: AppFunctionContext = null; val a54: AppFunctionMetadata = null; val a55: AppFunctionPackageMetadata = null; val a56: AppFunctionSearchSpec = null; val a57: ExecuteAppFunctionRequest = null; val a58: ExecuteAppFunctionResponse = null; val a59: AppFunctionException = null; val a60: executeAppFunction = null; val a61: searchAppFunctions = null; val a62: isAppFunctionEnabled = null; val a63: setAppFunctionEnabled = null; val a64: search = null; val a65: document = null; val a66: function = null; val a67: android = null; val a68: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "AppSearchManager", "null", "val", "SearchSpec", "null", "val", "GenericDocument", "null", "val", "RANKING_STRATEGY_NONE", "null", "val", "RANKING_STRATEGY_DOCUMENT_SCORE", "null", "val", "RANKING_STRATEGY_CREATION_TIMESTAMP", "null", "val", "RANKING_STRATEGY_RELEVANCE_SCORE", "null", "val", "RANKING_STRATEGY_SYSTEM_USAGE_COUNT", "null", "val", "RANKING_STRATEGY_SYSTEM_USAGE_LAST_USED_TIMESTAMP", "null", "val", "RANKING_STRATEGY_JOIN_AGGREGATE_SCORE", "null", "val", "ORDER_DESCENDING", "null", "val", "ORDER_ASCENDING", "null", "val", "TERM_MATCH_EXACT_ONLY", "null", "val", "TERM_MATCH_PREFIX", "null", "val", "JOIN_TYPE_AGGREGATE_SCORE", "null", "val", "setRankingStrategy", "null", "val", "setOrder", "null", "val", "setTermMatch", "null", "val", "addFilterSchemas", "null", "val", "addFilterNamespaces", "null", "val", "addFilterPackageNames", "null", "val", "setResultCountPerPage", "null", "val", "addProjection", "null", "val", "setSnippetCount", "null", "val", "setSnippetCountPerProperty", "null", "val", "setMaxSnippetSize", "null", "val", "setNumericSearchEnabled", "null", "val", "setListFilterQueryLanguageEnabled", "null", "val", "setVerbatimSearchEnabled", "null", "val", "addFilterProperties", "null", "val", "setSearchSourceLogTag", "null", "val", "setJoinSpec", "null", "val", "setPropertyWeights", "null", "val", "null", "val", "null", "val", "setSchemaTypeVisibilityForPackage", "null", "val", "getSearchableInfo", "null", "val", "getSearchablesInGlobalSearch", "null", "val", "triggerSearch", "null", "val", "startSearch", "null", "val", "setOnDismissListener", "null", "val", "setOnCancelListener", "null", "val", "OnDismissListener", "null", "val", "OnCancelListener", "null", "val", "INTENT_ACTION_SEARCH", "null", "val", "INTENT_ACTION_GLOBAL_SEARCH", "null", "val", "INTENT_ACTION_WEB_SEARCH", "null", "val", "SUGGEST_COLUMN_TEXT_1", "null", "val", "SUGGEST_COLUMN_TEXT_2", "null", "val", "SUGGEST_COLUMN_INTENT_ACTION", "null", "val", "AppFunctionData", "null", "val", "null", "val", "onExecuteFunction", "null", "val", "null", "val", "null", "val", "null", "val", "INDEXING_TYPE_NONE", "null", "val", "INDEXING_TYPE_EXACT_TERMS", "null", "val", "INDEXING_TYPE_PREFIXES", "null", "val", "TOKENIZER_TYPE_NONE", "null", "val", "TOKENIZER_TYPE_PLAIN", "null", "val", "TOKENIZER_TYPE_RFC822", "null", "val", "TOKENIZER_TYPE_VERBATIM", "null", "val", "RESULT_OK", "null", "val", "RESULT_INTERNAL_ERROR", "null", "val", "RESULT_NOT_FOUND", "null", "val", "RESULT_INVALID_ARGUMENT", "null", "val", "RESULT_IO_ERROR", "null", "val", "RESULT_SECURITY_ERROR", "null", "val", "getResultCode", "null", "val", "getErrorMessage", "null", "val", "getFailure", "null", "val", "isSuccess", "null", "val", "getResults", "null", "val", "getSuccesses", "null", "val", "getFailures", "null", "val", "ObserverCallback", "null", "val", "ChangeInfo", "null", "val", "SchemaChangeInfo", "null", "val", "DocumentChangeInfo", "null", "val", "getChangedDocumentInfos", "null", "val", "getChangedSchemaNames", "null", "val", "AppSearchBlobHandle", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: AppSearchManager = null; val a1: SearchSpec = null; val a2: GenericDocument = null; val a3: RANKING_STRATEGY_NONE = null; val a4: RANKING_STRATEGY_DOCUMENT_SCORE = null; val a5: RANKING_STRATEGY_CREATION_TIMESTAMP = null; val a6: RANKING_STRATEGY_RELEVANCE_SCORE = null; val a7: RANKING_STRATEGY_SYSTEM_USAGE_COUNT = null; val a8: RANKING_STRATEGY_SYSTEM_USAGE_LAST_USED_TIMESTAMP = null; val a9: RANKING_STRATEGY_JOIN_AGGREGATE_SCORE = null; val a10: ORDER_DESCENDING = null; val a11: ORDER_ASCENDING = null; val a12: TERM_MATCH_EXACT_ONLY = null; val a13: TERM_MATCH_PREFIX = null; val a14: JOIN_TYPE_AGGREGATE_SCORE = null; val a15: setRankingStrategy = null; val a16: setOrder = null; val a17: setTermMatch = null; val a18: addFilterSchemas = null; val a19: addFilterNamespaces = null; val a20: addFilterPackageNames = null; val a21: setResultCountPerPage = null; val a22: addProjection = null; val a23: setSnippetCount = null; val a24: setSnippetCountPerProperty = null; val a25: setMaxSnippetSize = null; val a26: setNumericSearchEnabled = null; val a27: setListFilterQueryLanguageEnabled = null; val a28: setVerbatimSearchEnabled = null; val a29: addFilterProperties = null; val a30: setSearchSourceLogTag = null; val a31: setJoinSpec = null; val a32: setPropertyWeights = null; val a33: setDocumentClass = null; val a34: addDocumentClasses = null; val a35: setSchemaTypeVisibilityForPackage = null; val a36: getSearchableInfo = null; val a37: getSearchablesInGlobalSearch = null; val a38: triggerSearch = null; val a39: startSearch = null; val a40: setOnDismissListener = null; val a41: setOnCancelListener = null; val a42: OnDismissListener = null; val a43: OnCancelListener = null; val a44: INTENT_ACTION_SEARCH = null; val a45: INTENT_ACTION_GLOBAL_SEARCH = null; val a46: INTENT_ACTION_WEB_SEARCH = null; val a47: SUGGEST_COLUMN_TEXT_1 = null; val a48: SUGGEST_COLUMN_TEXT_2 = null; val a49: SUGGEST_COLUMN_INTENT_ACTION = null; val a50: AppFunctionData = null; val a51: getAppFunctionMetadata = null; val a52: onExecuteFunction = null; val a53: APP_FUNCTION_SERVICE = null; val a54: BIND_APP_FUNCTION_SERVICE = null; val a55: EXECUTE_APP_FUNCTIONS = null; val a56: INDEXING_TYPE_NONE = null; val a57: INDEXING_TYPE_EXACT_TERMS = null; val a58: INDEXING_TYPE_PREFIXES = null; val a59: TOKENIZER_TYPE_NONE = null; val a60: TOKENIZER_TYPE_PLAIN = null; val a61: TOKENIZER_TYPE_RFC822 = null; val a62: TOKENIZER_TYPE_VERBATIM = null; val a63: RESULT_OK = null; val a64: RESULT_INTERNAL_ERROR = null; val a65: RESULT_NOT_FOUND = null; val a66: RESULT_INVALID_ARGUMENT = null; val a67: RESULT_IO_ERROR = null; val a68: RESULT_SECURITY_ERROR = null; val a69: getResultCode = null; val a70: getErrorMessage = null; val a71: getFailure = null; val a72: isSuccess = null; val a73: getResults = null; val a74: getSuccesses = null; val a75: getFailures = null; val a76: ObserverCallback = null; val a77: ChangeInfo = null; val a78: SchemaChangeInfo = null; val a79: DocumentChangeInfo = null; val a80: getChangedDocumentInfos = null; val a81: getChangedSchemaNames = null; val a82: AppSearchBlobHandle = null; val a83: QUERY = null; val a84: APP_DATA = null; val a85: setPubliclyVisibleTargetPackage = null; val a86: addPubliclyVisibleTargetPackage = null; val a87: ERROR_FUNCTION_NOT_FOUND = null; val a88: ERROR_FUNCTION_DISABLED = null; val a89: search = null; val a90: document = null; val a91: function = null; val a92: android = null; val a93: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AppSearchManager = null; val a1: SearchSpec = null; val a2: GenericDocument = null; val a3: RANKING_STRATEGY_NONE = null; val a4: RANKING_STRATEGY_DOCUMENT_SCORE = null; val a5: RANKING_STRATEGY_CREATION_TIMESTAMP = null; val a6: RANKING_STRATEGY_RELEVANCE_SCORE = null; val a7: RANKING_STRATEGY_SYSTEM_USAGE_COUNT = null; val a8: RANKING_STRATEGY_SYSTEM_USAGE_LAST_USED_TIMESTAMP = null; val a9: RANKING_STRATEGY_JOIN_AGGREGATE_SCORE = null; val a10: ORDER_DESCENDING = null; val a11: ORDER_ASCENDING = null; val a12: TERM_MATCH_EXACT_ONLY = null; val a13: TERM_MATCH_PREFIX = null; val a14: JOIN_TYPE_AGGREGATE_SCORE = null; val a15: setRankingStrategy = null; val a16: setOrder = null; val a17: setTermMatch = null; val a18: addFilterSchemas = null; val a19: addFilterNamespaces = null; val a20: addFilterPackageNames = null; val a21: setResultCountPerPage = null; val a22: addProjection = null; val a23: setSnippetCount = null; val a24: setSnippetCountPerProperty = null; val a25: setMaxSnippetSize = null; val a26: setNumericSearchEnabled = null; val a27: setListFilterQueryLanguageEnabled = null; val a28: setVerbatimSearchEnabled = null; val a29: addFilterProperties = null; val a30: setSearchSourceLogTag = null; val a31: setJoinSpec = null; val a32: setPropertyWeights = null; val a33: setDocumentClass = null; val a34: addDocumentClasses = null; val a35: setSchemaTypeVisibilityForPackage = null; val a36: getSearchableInfo = null; val a37: getSearchablesInGlobalSearch = null; val a38: triggerSearch = null; val a39: startSearch = null; val a40: setOnDismissListener = null; val a41: setOnCancelListener = null; val a42: OnDismissListener = null; val a43: OnCancelListener = null; val a44: INTENT_ACTION_SEARCH = null; val a45: INTENT_ACTION_GLOBAL_SEARCH = null; val a46: INTENT_ACTION_WEB_SEARCH = null; val a47: SUGGEST_COLUMN_TEXT_1 = null; val a48: SUGGEST_COLUMN_TEXT_2 = null; val a49: SUGGEST_COLUMN_INTENT_ACTION = null; val a50: AppFunctionData = null; val a51: getAppFunctionMetadata = null; val a52: onExecuteFunction = null; val a53: APP_FUNCTION_SERVICE = null; val a54: BIND_APP_FUNCTION_SERVICE = null; val a55: EXECUTE_APP_FUNCTIONS = null; val a56: INDEXING_TYPE_NONE = null; val a57: INDEXING_TYPE_EXACT_TERMS = null; val a58: INDEXING_TYPE_PREFIXES = null; val a59: TOKENIZER_TYPE_NONE = null; val a60: TOKENIZER_TYPE_PLAIN = null; val a61: TOKENIZER_TYPE_RFC822 = null; val a62: TOKENIZER_TYPE_VERBATIM = null; val a63: RESULT_OK = null; val a64: RESULT_INTERNAL_ERROR = null; val a65: RESULT_NOT_FOUND = null; val a66: RESULT_INVALID_ARGUMENT = null; val a67: RESULT_IO_ERROR = null; val a68: RESULT_SECURITY_ERROR = null; val a69: getResultCode = null; val a70: getErrorMessage = null; val a71: getFailure = null; val a72: isSuccess = null; val a73: getResults = null; val a74: getSuccesses = null; val a75: getFailures = null; val a76: ObserverCallback = null; val a77: ChangeInfo = null; val a78: SchemaChangeInfo = null; val a79: DocumentChangeInfo = null; val a80: getChangedDocumentInfos = null; val a81: getChangedSchemaNames = null; val a82: AppSearchBlobHandle = null; val a83: QUERY = null; val a84: APP_DATA = null; val a85: setPubliclyVisibleTargetPackage = null; val a86: addPubliclyVisibleTargetPackage = null; val a87: ERROR_FUNCTION_NOT_FOUND = null; val a88: ERROR_FUNCTION_DISABLED = null; val a89: search = null; val a90: document = null; val a91: function = null; val a92: android = null; val a93: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun appsearch384JsSwiftGroovyObjc() {
        // v0.1.384 appsearch audit: JS document dyes as before and AppSearchManager stays plain, Swift CSSearchableIndex dyes as before, Groovy APP_SEARCH_SERVICE dyes, ObjC CSSearchableIndex dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "document", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = AppSearchManager; const a1 = SearchSpec; const a2 = GenericDocument; const a3 = CSSearchableIndex; const a4 = AppFunctionManager; const a5 = search; const a6 = document; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = AppSearchManager; const a1 = SearchSpec; const a2 = GenericDocument; const a3 = CSSearchableIndex; const a4 = AppFunctionManager; const a5 = search; const a6 = document; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "document", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = AppSearchManager; const a1 = SearchSpec; const a2 = GenericDocument; const a3 = CSSearchableIndex; const a4 = AppFunctionManager; const a5 = search; const a6 = document; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = AppSearchManager; const a1 = SearchSpec; const a2 = GenericDocument; const a3 = CSSearchableIndex; const a4 = AppFunctionManager; const a5 = search; const a6 = document; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "document", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: AppSearchManager = x; let a1: SearchSpec = x; let a2: GenericDocument = x; let a3: CSSearchableIndex = x; let a4: AppFunctionManager = x; let a5: search = x; let a6: document = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: AppSearchManager = x; let a1: SearchSpec = x; let a2: GenericDocument = x; let a3: CSSearchableIndex = x; let a4: AppFunctionManager = x; let a5: search = x; let a6: document = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "document", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: AppSearchManager = x; let a1: SearchSpec = x; let a2: GenericDocument = x; let a3: CSSearchableIndex = x; let a4: AppFunctionManager = x; let a5: search = x; let a6: document = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: AppSearchManager = x; let a1: SearchSpec = x; let a2: GenericDocument = x; let a3: CSSearchableIndex = x; let a4: AppFunctionManager = x; let a5: search = x; let a6: document = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "CSSearchableIndex", "var", "CSSearchableItem", "var", "CSSearchableItemAttributeSet", "var", "CSSearchQuery", "var", "CSSearchQueryContext", "var", "CSIndexExtensionRequestHandler", "var", "CSSearchableIndexDelegate", "var", "CSSearchableIndexError", "var", "NSMetadataQuery", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: CSSearchableIndex = x; var a1: CSSearchableItem = x; var a2: CSSearchableItemAttributeSet = x; var a3: CSSearchQuery = x; var a4: CSSearchQueryContext = x; var a5: CSIndexExtensionRequestHandler = x; var a6: CSSearchableIndexDelegate = x; var a7: CSSearchableIndexError = x; var a8: NSMetadataQuery = x; var a9: AppSearchManager = x; var a10: SearchSpec = x; var a11: search = x; var a12: document = x; var a13: coresportlight = x; var a14: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CSSearchableIndex = x; var a1: CSSearchableItem = x; var a2: CSSearchableItemAttributeSet = x; var a3: CSSearchQuery = x; var a4: CSSearchQueryContext = x; var a5: CSIndexExtensionRequestHandler = x; var a6: CSSearchableIndexDelegate = x; var a7: CSSearchableIndexError = x; var a8: NSMetadataQuery = x; var a9: AppSearchManager = x; var a10: SearchSpec = x; var a11: search = x; var a12: document = x; var a13: coresportlight = x; var a14: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "CSSearchableIndex", "var", "CSSearchableItem", "var", "CSSearchableItemAttributeSet", "var", "CSSearchQuery", "var", "CSSearchQueryContext", "var", "CSIndexExtensionRequestHandler", "var", "CSSearchableIndexDelegate", "var", "CSSearchableIndexError", "var", "NSMetadataQuery", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: CSSearchableIndex = x; var a1: CSSearchableItem = x; var a2: CSSearchableItemAttributeSet = x; var a3: CSSearchQuery = x; var a4: CSSearchQueryContext = x; var a5: CSIndexExtensionRequestHandler = x; var a6: CSSearchableIndexDelegate = x; var a7: CSSearchableIndexError = x; var a8: NSMetadataQuery = x; var a9: AppSearchManager = x; var a10: SearchSpec = x; var a11: search = x; var a12: document = x; var a13: coresportlight = x; var a14: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CSSearchableIndex = x; var a1: CSSearchableItem = x; var a2: CSSearchableItemAttributeSet = x; var a3: CSSearchQuery = x; var a4: CSSearchQueryContext = x; var a5: CSIndexExtensionRequestHandler = x; var a6: CSSearchableIndexDelegate = x; var a7: CSSearchableIndexError = x; var a8: NSMetadataQuery = x; var a9: AppSearchManager = x; var a10: SearchSpec = x; var a11: search = x; var a12: document = x; var a13: coresportlight = x; var a14: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("AppSearchManager", "null", "AppSearchSession", "null", "SearchSpec", "null", "GenericDocument", "null", "AppSearchSchema", "null", "PutDocumentsRequest", "null", "GetByDocumentIdRequest", "null", "RemoveByDocumentIdRequest", "null", "AppSearchResult", "null", "AppSearchBatchResult", "null", "AppSearchException", "null", "SearchSuggestionSpec", "null", "SearchSuggestionResult", "null", "JoinSpec", "null", "SearchResults", "null", "SearchResult", "null", "PropertyPath", "null", "SearchManager", "null", "SearchableInfo", "null", "SearchRecentSuggestions", "null", "SearchRecentSuggestionsProvider", "null", "createGlobalSearchSession", "null", "createSearchSession", "null", "getByDocumentId", "null", "requestFlush", "null", "setSchema", "null", "getSchema", "null", "getStorageInfo", "null", "registerObserverCallback", "null", "unregisterObserverCallback", "null", "getNextPage", "null", "getDocument", "null", "getMatchInfos", "null", "getRankingSignal", "null", "getPropertyPath", "null", "getNamespace", "null", "getSchemaType", "null", "getCreationTimestampMillis", "null", "getTtlMillis", "null", "getScore", "null", "getPropertyNames", "null", "getPropertyString", "null", "getPropertyStringArray", "null", "getPropertyLong", "null", "getPropertyDouble", "null", "getPropertyBoolean", "null", "getPropertyBytes", "null", "getPropertyDocument", "null", "getPropertyDocumentArray", "null", "APP_SEARCH_SERVICE", "null", "SEARCH_SERVICE", "null", "AppFunctionManager", "null", "AppFunctionService", "null", "AppFunctionContext", "null", "AppFunctionMetadata", "null", "AppFunctionPackageMetadata", "null", "AppFunctionSearchSpec", "null", "ExecuteAppFunctionRequest", "null", "ExecuteAppFunctionResponse", "null", "AppFunctionException", "null", "executeAppFunction", "null", "searchAppFunctions", "null", "isAppFunctionEnabled", "null", "setAppFunctionEnabled", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("AppSearchManager a0 = null; AppSearchSession a1 = null; SearchSpec a2 = null; GenericDocument a3 = null; AppSearchSchema a4 = null; PutDocumentsRequest a5 = null; GetByDocumentIdRequest a6 = null; RemoveByDocumentIdRequest a7 = null; AppSearchResult a8 = null; AppSearchBatchResult a9 = null; AppSearchException a10 = null; SearchSuggestionSpec a11 = null; SearchSuggestionResult a12 = null; JoinSpec a13 = null; SearchResults a14 = null; SearchResult a15 = null; PropertyPath a16 = null; SearchManager a17 = null; SearchableInfo a18 = null; SearchRecentSuggestions a19 = null; SearchRecentSuggestionsProvider a20 = null; createGlobalSearchSession a21 = null; createSearchSession a22 = null; getByDocumentId a23 = null; requestFlush a24 = null; setSchema a25 = null; getSchema a26 = null; getStorageInfo a27 = null; registerObserverCallback a28 = null; unregisterObserverCallback a29 = null; getNextPage a30 = null; getDocument a31 = null; getMatchInfos a32 = null; getRankingSignal a33 = null; getPropertyPath a34 = null; getNamespace a35 = null; getSchemaType a36 = null; getCreationTimestampMillis a37 = null; getTtlMillis a38 = null; getScore a39 = null; getPropertyNames a40 = null; getPropertyString a41 = null; getPropertyStringArray a42 = null; getPropertyLong a43 = null; getPropertyDouble a44 = null; getPropertyBoolean a45 = null; getPropertyBytes a46 = null; getPropertyDocument a47 = null; getPropertyDocumentArray a48 = null; APP_SEARCH_SERVICE a49 = null; SEARCH_SERVICE a50 = null; AppFunctionManager a51 = null; AppFunctionService a52 = null; AppFunctionContext a53 = null; AppFunctionMetadata a54 = null; AppFunctionPackageMetadata a55 = null; AppFunctionSearchSpec a56 = null; ExecuteAppFunctionRequest a57 = null; ExecuteAppFunctionResponse a58 = null; AppFunctionException a59 = null; executeAppFunction a60 = null; searchAppFunctions a61 = null; isAppFunctionEnabled a62 = null; setAppFunctionEnabled a63 = null; search a64 = null; document a65 = null; function a66 = null; android a67 = null; androidx a68 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("AppSearchManager a0 = null; AppSearchSession a1 = null; SearchSpec a2 = null; GenericDocument a3 = null; AppSearchSchema a4 = null; PutDocumentsRequest a5 = null; GetByDocumentIdRequest a6 = null; RemoveByDocumentIdRequest a7 = null; AppSearchResult a8 = null; AppSearchBatchResult a9 = null; AppSearchException a10 = null; SearchSuggestionSpec a11 = null; SearchSuggestionResult a12 = null; JoinSpec a13 = null; SearchResults a14 = null; SearchResult a15 = null; PropertyPath a16 = null; SearchManager a17 = null; SearchableInfo a18 = null; SearchRecentSuggestions a19 = null; SearchRecentSuggestionsProvider a20 = null; createGlobalSearchSession a21 = null; createSearchSession a22 = null; getByDocumentId a23 = null; requestFlush a24 = null; setSchema a25 = null; getSchema a26 = null; getStorageInfo a27 = null; registerObserverCallback a28 = null; unregisterObserverCallback a29 = null; getNextPage a30 = null; getDocument a31 = null; getMatchInfos a32 = null; getRankingSignal a33 = null; getPropertyPath a34 = null; getNamespace a35 = null; getSchemaType a36 = null; getCreationTimestampMillis a37 = null; getTtlMillis a38 = null; getScore a39 = null; getPropertyNames a40 = null; getPropertyString a41 = null; getPropertyStringArray a42 = null; getPropertyLong a43 = null; getPropertyDouble a44 = null; getPropertyBoolean a45 = null; getPropertyBytes a46 = null; getPropertyDocument a47 = null; getPropertyDocumentArray a48 = null; APP_SEARCH_SERVICE a49 = null; SEARCH_SERVICE a50 = null; AppFunctionManager a51 = null; AppFunctionService a52 = null; AppFunctionContext a53 = null; AppFunctionMetadata a54 = null; AppFunctionPackageMetadata a55 = null; AppFunctionSearchSpec a56 = null; ExecuteAppFunctionRequest a57 = null; ExecuteAppFunctionResponse a58 = null; AppFunctionException a59 = null; executeAppFunction a60 = null; searchAppFunctions a61 = null; isAppFunctionEnabled a62 = null; setAppFunctionEnabled a63 = null; search a64 = null; document a65 = null; function a66 = null; android a67 = null; androidx a68 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("AppSearchManager", "null", "SearchSpec", "null", "GenericDocument", "null", "RANKING_STRATEGY_NONE", "null", "RANKING_STRATEGY_DOCUMENT_SCORE", "null", "RANKING_STRATEGY_CREATION_TIMESTAMP", "null", "RANKING_STRATEGY_RELEVANCE_SCORE", "null", "RANKING_STRATEGY_SYSTEM_USAGE_COUNT", "null", "RANKING_STRATEGY_SYSTEM_USAGE_LAST_USED_TIMESTAMP", "null", "RANKING_STRATEGY_JOIN_AGGREGATE_SCORE", "null", "ORDER_DESCENDING", "null", "ORDER_ASCENDING", "null", "TERM_MATCH_EXACT_ONLY", "null", "TERM_MATCH_PREFIX", "null", "JOIN_TYPE_AGGREGATE_SCORE", "null", "setRankingStrategy", "null", "setOrder", "null", "setTermMatch", "null", "addFilterSchemas", "null", "addFilterNamespaces", "null", "addFilterPackageNames", "null", "setResultCountPerPage", "null", "addProjection", "null", "setSnippetCount", "null", "setSnippetCountPerProperty", "null", "setMaxSnippetSize", "null", "setNumericSearchEnabled", "null", "setListFilterQueryLanguageEnabled", "null", "setVerbatimSearchEnabled", "null", "addFilterProperties", "null", "setSearchSourceLogTag", "null", "setJoinSpec", "null", "setPropertyWeights", "null", "null", "null", "setSchemaTypeVisibilityForPackage", "null", "getSearchableInfo", "null", "getSearchablesInGlobalSearch", "null", "triggerSearch", "null", "startSearch", "null", "setOnDismissListener", "null", "setOnCancelListener", "null", "OnDismissListener", "null", "OnCancelListener", "null", "INTENT_ACTION_SEARCH", "null", "INTENT_ACTION_GLOBAL_SEARCH", "null", "INTENT_ACTION_WEB_SEARCH", "null", "SUGGEST_COLUMN_TEXT_1", "null", "SUGGEST_COLUMN_TEXT_2", "null", "SUGGEST_COLUMN_INTENT_ACTION", "null", "AppFunctionData", "null", "null", "onExecuteFunction", "null", "null", "null", "null", "INDEXING_TYPE_NONE", "null", "INDEXING_TYPE_EXACT_TERMS", "null", "INDEXING_TYPE_PREFIXES", "null", "TOKENIZER_TYPE_NONE", "null", "TOKENIZER_TYPE_PLAIN", "null", "TOKENIZER_TYPE_RFC822", "null", "TOKENIZER_TYPE_VERBATIM", "null", "RESULT_OK", "null", "RESULT_INTERNAL_ERROR", "null", "RESULT_NOT_FOUND", "null", "RESULT_INVALID_ARGUMENT", "null", "RESULT_IO_ERROR", "null", "RESULT_SECURITY_ERROR", "null", "getResultCode", "null", "getErrorMessage", "null", "getFailure", "null", "isSuccess", "null", "getResults", "null", "getSuccesses", "null", "getFailures", "null", "ObserverCallback", "null", "ChangeInfo", "null", "SchemaChangeInfo", "null", "DocumentChangeInfo", "null", "getChangedDocumentInfos", "null", "getChangedSchemaNames", "null", "AppSearchBlobHandle", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("AppSearchManager a0 = null; SearchSpec a1 = null; GenericDocument a2 = null; RANKING_STRATEGY_NONE a3 = null; RANKING_STRATEGY_DOCUMENT_SCORE a4 = null; RANKING_STRATEGY_CREATION_TIMESTAMP a5 = null; RANKING_STRATEGY_RELEVANCE_SCORE a6 = null; RANKING_STRATEGY_SYSTEM_USAGE_COUNT a7 = null; RANKING_STRATEGY_SYSTEM_USAGE_LAST_USED_TIMESTAMP a8 = null; RANKING_STRATEGY_JOIN_AGGREGATE_SCORE a9 = null; ORDER_DESCENDING a10 = null; ORDER_ASCENDING a11 = null; TERM_MATCH_EXACT_ONLY a12 = null; TERM_MATCH_PREFIX a13 = null; JOIN_TYPE_AGGREGATE_SCORE a14 = null; setRankingStrategy a15 = null; setOrder a16 = null; setTermMatch a17 = null; addFilterSchemas a18 = null; addFilterNamespaces a19 = null; addFilterPackageNames a20 = null; setResultCountPerPage a21 = null; addProjection a22 = null; setSnippetCount a23 = null; setSnippetCountPerProperty a24 = null; setMaxSnippetSize a25 = null; setNumericSearchEnabled a26 = null; setListFilterQueryLanguageEnabled a27 = null; setVerbatimSearchEnabled a28 = null; addFilterProperties a29 = null; setSearchSourceLogTag a30 = null; setJoinSpec a31 = null; setPropertyWeights a32 = null; setDocumentClass a33 = null; addDocumentClasses a34 = null; setSchemaTypeVisibilityForPackage a35 = null; getSearchableInfo a36 = null; getSearchablesInGlobalSearch a37 = null; triggerSearch a38 = null; startSearch a39 = null; setOnDismissListener a40 = null; setOnCancelListener a41 = null; OnDismissListener a42 = null; OnCancelListener a43 = null; INTENT_ACTION_SEARCH a44 = null; INTENT_ACTION_GLOBAL_SEARCH a45 = null; INTENT_ACTION_WEB_SEARCH a46 = null; SUGGEST_COLUMN_TEXT_1 a47 = null; SUGGEST_COLUMN_TEXT_2 a48 = null; SUGGEST_COLUMN_INTENT_ACTION a49 = null; AppFunctionData a50 = null; getAppFunctionMetadata a51 = null; onExecuteFunction a52 = null; APP_FUNCTION_SERVICE a53 = null; BIND_APP_FUNCTION_SERVICE a54 = null; EXECUTE_APP_FUNCTIONS a55 = null; INDEXING_TYPE_NONE a56 = null; INDEXING_TYPE_EXACT_TERMS a57 = null; INDEXING_TYPE_PREFIXES a58 = null; TOKENIZER_TYPE_NONE a59 = null; TOKENIZER_TYPE_PLAIN a60 = null; TOKENIZER_TYPE_RFC822 a61 = null; TOKENIZER_TYPE_VERBATIM a62 = null; RESULT_OK a63 = null; RESULT_INTERNAL_ERROR a64 = null; RESULT_NOT_FOUND a65 = null; RESULT_INVALID_ARGUMENT a66 = null; RESULT_IO_ERROR a67 = null; RESULT_SECURITY_ERROR a68 = null; getResultCode a69 = null; getErrorMessage a70 = null; getFailure a71 = null; isSuccess a72 = null; getResults a73 = null; getSuccesses a74 = null; getFailures a75 = null; ObserverCallback a76 = null; ChangeInfo a77 = null; SchemaChangeInfo a78 = null; DocumentChangeInfo a79 = null; getChangedDocumentInfos a80 = null; getChangedSchemaNames a81 = null; AppSearchBlobHandle a82 = null; QUERY a83 = null; APP_DATA a84 = null; setPubliclyVisibleTargetPackage a85 = null; addPubliclyVisibleTargetPackage a86 = null; ERROR_FUNCTION_NOT_FOUND a87 = null; ERROR_FUNCTION_DISABLED a88 = null; search a89 = null; document a90 = null; function a91 = null; android a92 = null; androidx a93 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("AppSearchManager a0 = null; SearchSpec a1 = null; GenericDocument a2 = null; RANKING_STRATEGY_NONE a3 = null; RANKING_STRATEGY_DOCUMENT_SCORE a4 = null; RANKING_STRATEGY_CREATION_TIMESTAMP a5 = null; RANKING_STRATEGY_RELEVANCE_SCORE a6 = null; RANKING_STRATEGY_SYSTEM_USAGE_COUNT a7 = null; RANKING_STRATEGY_SYSTEM_USAGE_LAST_USED_TIMESTAMP a8 = null; RANKING_STRATEGY_JOIN_AGGREGATE_SCORE a9 = null; ORDER_DESCENDING a10 = null; ORDER_ASCENDING a11 = null; TERM_MATCH_EXACT_ONLY a12 = null; TERM_MATCH_PREFIX a13 = null; JOIN_TYPE_AGGREGATE_SCORE a14 = null; setRankingStrategy a15 = null; setOrder a16 = null; setTermMatch a17 = null; addFilterSchemas a18 = null; addFilterNamespaces a19 = null; addFilterPackageNames a20 = null; setResultCountPerPage a21 = null; addProjection a22 = null; setSnippetCount a23 = null; setSnippetCountPerProperty a24 = null; setMaxSnippetSize a25 = null; setNumericSearchEnabled a26 = null; setListFilterQueryLanguageEnabled a27 = null; setVerbatimSearchEnabled a28 = null; addFilterProperties a29 = null; setSearchSourceLogTag a30 = null; setJoinSpec a31 = null; setPropertyWeights a32 = null; setDocumentClass a33 = null; addDocumentClasses a34 = null; setSchemaTypeVisibilityForPackage a35 = null; getSearchableInfo a36 = null; getSearchablesInGlobalSearch a37 = null; triggerSearch a38 = null; startSearch a39 = null; setOnDismissListener a40 = null; setOnCancelListener a41 = null; OnDismissListener a42 = null; OnCancelListener a43 = null; INTENT_ACTION_SEARCH a44 = null; INTENT_ACTION_GLOBAL_SEARCH a45 = null; INTENT_ACTION_WEB_SEARCH a46 = null; SUGGEST_COLUMN_TEXT_1 a47 = null; SUGGEST_COLUMN_TEXT_2 a48 = null; SUGGEST_COLUMN_INTENT_ACTION a49 = null; AppFunctionData a50 = null; getAppFunctionMetadata a51 = null; onExecuteFunction a52 = null; APP_FUNCTION_SERVICE a53 = null; BIND_APP_FUNCTION_SERVICE a54 = null; EXECUTE_APP_FUNCTIONS a55 = null; INDEXING_TYPE_NONE a56 = null; INDEXING_TYPE_EXACT_TERMS a57 = null; INDEXING_TYPE_PREFIXES a58 = null; TOKENIZER_TYPE_NONE a59 = null; TOKENIZER_TYPE_PLAIN a60 = null; TOKENIZER_TYPE_RFC822 a61 = null; TOKENIZER_TYPE_VERBATIM a62 = null; RESULT_OK a63 = null; RESULT_INTERNAL_ERROR a64 = null; RESULT_NOT_FOUND a65 = null; RESULT_INVALID_ARGUMENT a66 = null; RESULT_IO_ERROR a67 = null; RESULT_SECURITY_ERROR a68 = null; getResultCode a69 = null; getErrorMessage a70 = null; getFailure a71 = null; isSuccess a72 = null; getResults a73 = null; getSuccesses a74 = null; getFailures a75 = null; ObserverCallback a76 = null; ChangeInfo a77 = null; SchemaChangeInfo a78 = null; DocumentChangeInfo a79 = null; getChangedDocumentInfos a80 = null; getChangedSchemaNames a81 = null; AppSearchBlobHandle a82 = null; QUERY a83 = null; APP_DATA a84 = null; setPubliclyVisibleTargetPackage a85 = null; addPubliclyVisibleTargetPackage a86 = null; ERROR_FUNCTION_NOT_FOUND a87 = null; ERROR_FUNCTION_DISABLED a88 = null; search a89 = null; document a90 = null; function a91 = null; android a92 = null; androidx a93 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("CSSearchableIndex", "nil", "CSSearchableItem", "nil", "CSSearchableItemAttributeSet", "nil", "CSSearchQuery", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CSSearchableIndex *a0 = nil; CSSearchableItem *a1 = nil; CSSearchableItemAttributeSet *a2 = nil; CSSearchQuery *a3 = nil; AppSearchManager *a4 = nil; search *a5 = nil; document *a6 = nil; foundation *a7 = nil; coresportlight *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CSSearchableIndex *a0 = nil; CSSearchableItem *a1 = nil; CSSearchableItemAttributeSet *a2 = nil; CSSearchQuery *a3 = nil; AppSearchManager *a4 = nil; search *a5 = nil; document *a6 = nil; foundation *a7 = nil; coresportlight *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("CSSearchableIndex", "nil", "CSSearchableItem", "nil", "CSSearchableItemAttributeSet", "nil", "CSSearchQuery", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CSSearchableIndex *a0 = nil; CSSearchableItem *a1 = nil; CSSearchableItemAttributeSet *a2 = nil; CSSearchQuery *a3 = nil; AppSearchManager *a4 = nil; search *a5 = nil; document *a6 = nil; foundation *a7 = nil; coresportlight *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CSSearchableIndex *a0 = nil; CSSearchableItem *a1 = nil; CSSearchableItemAttributeSet *a2 = nil; CSSearchQuery *a3 = nil; AppSearchManager *a4 = nil; search *a5 = nil; document *a6 = nil; foundation *a7 = nil; coresportlight *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun appsearch384DartCsHtmlPythonConfirm() {
        // v0.1.384 appsearch audit: Dart AppSearchManager stays plain, C# AppSearchManager stays plain; HTML data-appsearch and appsearch dye as before, Python AppSearchManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: AppSearchManager = x; var a1: SearchSpec = x; var a2: GenericDocument = x; var a3: CSSearchableIndex = x; var a4: AppFunctionManager = x; var a5: search = x; var a6: document = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AppSearchManager = x; var a1: SearchSpec = x; var a2: GenericDocument = x; var a3: CSSearchableIndex = x; var a4: AppFunctionManager = x; var a5: search = x; var a6: document = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: AppSearchManager = x; var a1: SearchSpec = x; var a2: GenericDocument = x; var a3: CSSearchableIndex = x; var a4: AppFunctionManager = x; var a5: search = x; var a6: document = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AppSearchManager = x; var a1: SearchSpec = x; var a2: GenericDocument = x; var a3: CSSearchableIndex = x; var a4: AppFunctionManager = x; var a5: search = x; var a6: document = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "QueryOptions", "null", "StorageFileQueryResult", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("AppSearchManager a0 = null; SearchSpec a1 = null; GenericDocument a2 = null; CSSearchableIndex a3 = null; QueryOptions a4 = null; StorageFileQueryResult a5 = null; search a6 = null; document a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("AppSearchManager a0 = null; SearchSpec a1 = null; GenericDocument a2 = null; CSSearchableIndex a3 = null; QueryOptions a4 = null; StorageFileQueryResult a5 = null; search a6 = null; document a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "QueryOptions", "null", "StorageFileQueryResult", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("AppSearchManager a0 = null; SearchSpec a1 = null; GenericDocument a2 = null; CSSearchableIndex a3 = null; QueryOptions a4 = null; StorageFileQueryResult a5 = null; search a6 = null; document a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("AppSearchManager a0 = null; SearchSpec a1 = null; GenericDocument a2 = null; CSSearchableIndex a3 = null; QueryOptions a4 = null; StorageFileQueryResult a5 = null; search a6 = null; document a7 = null; windows a8 = null; system a9 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-appsearch", "appsearch", "</div", "<script", "</script"),
            keywords("<div data-appsearch=\"app\" appsearch=\"x\"></div><script>const a = appsearch;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-appsearch=\"app\" appsearch=\"x\"></div><script>const a = appsearch;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-appsearch", "appsearch", "</div", "<script", "</script"),
            keywords("<div data-appsearch=\"app\" appsearch=\"x\"></div><script>const a = appsearch;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-appsearch=\"app\" appsearch=\"x\"></div><script>const a = appsearch;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = AppSearchManager\nb = SearchSpec\nc = GenericDocument\nd = search\ne = document\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AppSearchManager\nb = SearchSpec\nc = GenericDocument\nd = search\ne = document\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = AppSearchManager\nb = SearchSpec\nc = GenericDocument\nd = search\ne = document\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AppSearchManager\nb = SearchSpec\nc = GenericDocument\nd = search\ne = document\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: AppSearchManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: AppSearchManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 384\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 384\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 384\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 384\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = AppSearchManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AppSearchManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 384; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 384; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 384\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 384\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 384\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 384\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 384; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 384; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 384; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 384; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: AppSearchManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: AppSearchManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 384\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 384\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 384\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 384\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = AppSearchManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AppSearchManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 384; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 384; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 384\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 384\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 384\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 384\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 384; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 384; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 384; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 384; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("AppSearchManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AppSearchManager true", SyntaxLanguage.PLAIN)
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
            keywords("AppSearchManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AppSearchManager true", SyntaxLanguage.PLAIN)
        )
    }
}
