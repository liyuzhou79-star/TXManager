package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageFirebaseTest: firebase audit tests
 * in v0.1.429 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageFirebaseTest {
    @Test
    fun firebase429KotlinJavaScala() {
        // v0.1.429 firebase audit: Kotlin FirebaseApp and initializeApp, Java FirebaseApp, Scala FirebaseApp, FirebaseAuth dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "FirebaseAuth", "val", "FirebaseUser", "val", "FirebaseFirestore", "val", "FirebaseMessaging", "val", "FirebaseAnalytics", "val", "FirebaseCrashlytics", "val", "FirebaseRemoteConfig", "val", "FirebaseStorage", "val", "FirebaseDatabase", "val", "FirebasePerformance", "val", "CollectionReference", "val", "DocumentReference", "val", "RemoteMessage", "val", "StorageReference", "val", "FirebaseApp", "val", "FirebaseInstallations", "val", "FirebaseAppCheck", "val", "FirebaseFunctions", "val", "FirebaseInAppMessaging", "val", "FirebaseNetworkException", "val", "FirebaseTooManyRequestsException", "val", "FirebaseApiNotAvailableException", "val", "FirebaseFirestoreException", "val", "MetadataChanges", "val", "AggregateField", "val", "VectorValue", "val", "HttpsCallableReference", "val", "HttpsCallableResult", "val", "FirebaseFunctionsException", "val", "AppCheckProvider", "val", "PlayIntegrityAppCheckProviderFactory", "val", "DebugAppCheckProviderFactory", "val", "InstallationTokenResult", "val", "OnCompleteListener", "val", "OnSuccessListener", "val", "OnFailureListener", "val", "TaskCompletionSource", "val", "FirebaseInAppMessagingDisplay", "val", "initializeApp", "val", "getApps", "val", "setDataCollectionDefaultEnabled", "val", "isDataCollectionDefaultEnabled", "val", "getApplicationId", "val", "getApiKey", "val", "getProjectId", "val", "getStorageBucket", "val", "getDatabaseUrl", "val", "getToken", "val", "onNewToken", "val", "deleteToken", "val", "subscribeToTopic", "val", "unsubscribeFromTopic", "val", "logEvent", "val", "setUserProperty", "val", "setAnalyticsCollectionEnabled", "val", "setSessionTimeoutDuration", "val", "setDefaultEventParameters", "val", "getAppInstanceId", "val", "resetAnalyticsData", "val", "getCurrentUser", "val", "addAuthStateListener", "val", "removeAuthStateListener", "val", "useEmulator", "val", "addSnapshotListener", "val", "whereEqualTo", "val", "whereGreaterThan", "val", "whereLessThan", "val", "whereArrayContains", "val", "recordException", "val", "setCustomKey", "val", "setUserIdentifier", "val", "setCrashlyticsCollectionEnabled", "val", "didCrashOnPreviousExecution", "val", "sendUnsentReports", "val", "fetchAndActivate", "val", "setDefaultsAsync", "val", "setConfigSettingsAsync", "val", "getReference", "val", "putFile", "val", "putBytes", "val", "getDownloadUrl", "val", "goOnline", "val", "goOffline", "val", "setPersistenceEnabled", "val", "getHttpsCallable", "val", "triggerEvent", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: FirebaseAuth = x; val a1: FirebaseUser = x; val a2: FirebaseFirestore = x; val a3: FirebaseMessaging = x; val a4: FirebaseAnalytics = x; val a5: FirebaseCrashlytics = x; val a6: FirebaseRemoteConfig = x; val a7: FirebaseStorage = x; val a8: FirebaseDatabase = x; val a9: FirebasePerformance = x; val a10: CollectionReference = x; val a11: DocumentReference = x; val a12: RemoteMessage = x; val a13: StorageReference = x; val a14: FirebaseApp = x; val a15: FirebaseInstallations = x; val a16: FirebaseAppCheck = x; val a17: FirebaseFunctions = x; val a18: FirebaseInAppMessaging = x; val a19: FirebaseNetworkException = x; val a20: FirebaseTooManyRequestsException = x; val a21: FirebaseApiNotAvailableException = x; val a22: FirebaseFirestoreException = x; val a23: MetadataChanges = x; val a24: AggregateField = x; val a25: VectorValue = x; val a26: HttpsCallableReference = x; val a27: HttpsCallableResult = x; val a28: FirebaseFunctionsException = x; val a29: AppCheckProvider = x; val a30: PlayIntegrityAppCheckProviderFactory = x; val a31: DebugAppCheckProviderFactory = x; val a32: InstallationTokenResult = x; val a33: OnCompleteListener = x; val a34: OnSuccessListener = x; val a35: OnFailureListener = x; val a36: TaskCompletionSource = x; val a37: FirebaseInAppMessagingDisplay = x; val a38: initializeApp = x; val a39: getApps = x; val a40: setDataCollectionDefaultEnabled = x; val a41: isDataCollectionDefaultEnabled = x; val a42: getApplicationId = x; val a43: getApiKey = x; val a44: getProjectId = x; val a45: getStorageBucket = x; val a46: getDatabaseUrl = x; val a47: getToken = x; val a48: onNewToken = x; val a49: deleteToken = x; val a50: subscribeToTopic = x; val a51: unsubscribeFromTopic = x; val a52: logEvent = x; val a53: setUserProperty = x; val a54: setAnalyticsCollectionEnabled = x; val a55: setSessionTimeoutDuration = x; val a56: setDefaultEventParameters = x; val a57: getAppInstanceId = x; val a58: resetAnalyticsData = x; val a59: getCurrentUser = x; val a60: addAuthStateListener = x; val a61: removeAuthStateListener = x; val a62: useEmulator = x; val a63: addSnapshotListener = x; val a64: whereEqualTo = x; val a65: whereGreaterThan = x; val a66: whereLessThan = x; val a67: whereArrayContains = x; val a68: recordException = x; val a69: setCustomKey = x; val a70: setUserIdentifier = x; val a71: setCrashlyticsCollectionEnabled = x; val a72: didCrashOnPreviousExecution = x; val a73: sendUnsentReports = x; val a74: fetchAndActivate = x; val a75: setDefaultsAsync = x; val a76: setConfigSettingsAsync = x; val a77: getReference = x; val a78: putFile = x; val a79: putBytes = x; val a80: getDownloadUrl = x; val a81: goOnline = x; val a82: goOffline = x; val a83: setPersistenceEnabled = x; val a84: getHttpsCallable = x; val a85: triggerEvent = x; val a86: firebase = x; val a87: firestore = x; val a88: analytics = x; val a89: android = x; val a90: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: FirebaseAuth = x; val a1: FirebaseUser = x; val a2: FirebaseFirestore = x; val a3: FirebaseMessaging = x; val a4: FirebaseAnalytics = x; val a5: FirebaseCrashlytics = x; val a6: FirebaseRemoteConfig = x; val a7: FirebaseStorage = x; val a8: FirebaseDatabase = x; val a9: FirebasePerformance = x; val a10: CollectionReference = x; val a11: DocumentReference = x; val a12: RemoteMessage = x; val a13: StorageReference = x; val a14: FirebaseApp = x; val a15: FirebaseInstallations = x; val a16: FirebaseAppCheck = x; val a17: FirebaseFunctions = x; val a18: FirebaseInAppMessaging = x; val a19: FirebaseNetworkException = x; val a20: FirebaseTooManyRequestsException = x; val a21: FirebaseApiNotAvailableException = x; val a22: FirebaseFirestoreException = x; val a23: MetadataChanges = x; val a24: AggregateField = x; val a25: VectorValue = x; val a26: HttpsCallableReference = x; val a27: HttpsCallableResult = x; val a28: FirebaseFunctionsException = x; val a29: AppCheckProvider = x; val a30: PlayIntegrityAppCheckProviderFactory = x; val a31: DebugAppCheckProviderFactory = x; val a32: InstallationTokenResult = x; val a33: OnCompleteListener = x; val a34: OnSuccessListener = x; val a35: OnFailureListener = x; val a36: TaskCompletionSource = x; val a37: FirebaseInAppMessagingDisplay = x; val a38: initializeApp = x; val a39: getApps = x; val a40: setDataCollectionDefaultEnabled = x; val a41: isDataCollectionDefaultEnabled = x; val a42: getApplicationId = x; val a43: getApiKey = x; val a44: getProjectId = x; val a45: getStorageBucket = x; val a46: getDatabaseUrl = x; val a47: getToken = x; val a48: onNewToken = x; val a49: deleteToken = x; val a50: subscribeToTopic = x; val a51: unsubscribeFromTopic = x; val a52: logEvent = x; val a53: setUserProperty = x; val a54: setAnalyticsCollectionEnabled = x; val a55: setSessionTimeoutDuration = x; val a56: setDefaultEventParameters = x; val a57: getAppInstanceId = x; val a58: resetAnalyticsData = x; val a59: getCurrentUser = x; val a60: addAuthStateListener = x; val a61: removeAuthStateListener = x; val a62: useEmulator = x; val a63: addSnapshotListener = x; val a64: whereEqualTo = x; val a65: whereGreaterThan = x; val a66: whereLessThan = x; val a67: whereArrayContains = x; val a68: recordException = x; val a69: setCustomKey = x; val a70: setUserIdentifier = x; val a71: setCrashlyticsCollectionEnabled = x; val a72: didCrashOnPreviousExecution = x; val a73: sendUnsentReports = x; val a74: fetchAndActivate = x; val a75: setDefaultsAsync = x; val a76: setConfigSettingsAsync = x; val a77: getReference = x; val a78: putFile = x; val a79: putBytes = x; val a80: getDownloadUrl = x; val a81: goOnline = x; val a82: goOffline = x; val a83: setPersistenceEnabled = x; val a84: getHttpsCallable = x; val a85: triggerEvent = x; val a86: firebase = x; val a87: firestore = x; val a88: analytics = x; val a89: android = x; val a90: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "PENDING", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: firebaseApp = x; val a1: firestoreDb = x; val a2: messagingClient = x; val a3: analyticsClient = x; val a4: crashlyticsClient = x; val a5: authClient = x; val a6: currentUser = x; val a7: userId = x; val a8: appInstanceId = x; val a9: customKey = x; val a10: userIdentifier = x; val a11: sessionTimeout = x; val a12: defaultEventParameters = x; val a13: dataCollectionEnabled = x; val a14: persistenceEnabled = x; val a15: snapshotListener = x; val a16: querySnapshot = x; val a17: documentId = x; val a18: collectionPath = x; val a19: storageBucket = x; val a20: projectId = x; val a21: apiKey = x; val a22: applicationId = x; val a23: databaseUrl = x; val a24: token = x; val a25: topic = x; val a26: event = x; val a27: property = x; val a28: identifier = x; val a29: metric = x; val a30: callable = x; val a31: trigger = x; val a32: message = x; val a33: notification = x; val a34: payload = x; val a35: priority = x; val a36: OK = x; val a37: ERROR = x; val a38: PENDING = x; val a39: CONNECTED = x; val a40: CLOSED = x; val a41: firebase = x; val a42: firestore = x; val a43: analytics = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: firebaseApp = x; val a1: firestoreDb = x; val a2: messagingClient = x; val a3: analyticsClient = x; val a4: crashlyticsClient = x; val a5: authClient = x; val a6: currentUser = x; val a7: userId = x; val a8: appInstanceId = x; val a9: customKey = x; val a10: userIdentifier = x; val a11: sessionTimeout = x; val a12: defaultEventParameters = x; val a13: dataCollectionEnabled = x; val a14: persistenceEnabled = x; val a15: snapshotListener = x; val a16: querySnapshot = x; val a17: documentId = x; val a18: collectionPath = x; val a19: storageBucket = x; val a20: projectId = x; val a21: apiKey = x; val a22: applicationId = x; val a23: databaseUrl = x; val a24: token = x; val a25: topic = x; val a26: event = x; val a27: property = x; val a28: identifier = x; val a29: metric = x; val a30: callable = x; val a31: trigger = x; val a32: message = x; val a33: notification = x; val a34: payload = x; val a35: priority = x; val a36: OK = x; val a37: ERROR = x; val a38: PENDING = x; val a39: CONNECTED = x; val a40: CLOSED = x; val a41: firebase = x; val a42: firestore = x; val a43: analytics = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("FirebaseAuth", "null", "FirebaseUser", "null", "FirebaseFirestore", "null", "FirebaseMessaging", "null", "FirebaseAnalytics", "null", "FirebaseCrashlytics", "null", "FirebaseRemoteConfig", "null", "FirebaseStorage", "null", "FirebaseDatabase", "null", "FirebasePerformance", "null", "CollectionReference", "null", "DocumentReference", "null", "RemoteMessage", "null", "StorageReference", "null", "FirebaseApp", "null", "FirebaseInstallations", "null", "FirebaseAppCheck", "null", "FirebaseFunctions", "null", "FirebaseInAppMessaging", "null", "FirebaseNetworkException", "null", "FirebaseTooManyRequestsException", "null", "FirebaseApiNotAvailableException", "null", "FirebaseFirestoreException", "null", "MetadataChanges", "null", "AggregateField", "null", "VectorValue", "null", "HttpsCallableReference", "null", "HttpsCallableResult", "null", "FirebaseFunctionsException", "null", "AppCheckProvider", "null", "PlayIntegrityAppCheckProviderFactory", "null", "DebugAppCheckProviderFactory", "null", "InstallationTokenResult", "null", "OnCompleteListener", "null", "OnSuccessListener", "null", "OnFailureListener", "null", "TaskCompletionSource", "null", "FirebaseInAppMessagingDisplay", "null", "initializeApp", "null", "getApps", "null", "setDataCollectionDefaultEnabled", "null", "isDataCollectionDefaultEnabled", "null", "getApplicationId", "null", "getApiKey", "null", "getProjectId", "null", "getStorageBucket", "null", "getDatabaseUrl", "null", "getToken", "null", "onNewToken", "null", "deleteToken", "null", "subscribeToTopic", "null", "unsubscribeFromTopic", "null", "logEvent", "null", "setUserProperty", "null", "setAnalyticsCollectionEnabled", "null", "setSessionTimeoutDuration", "null", "setDefaultEventParameters", "null", "getAppInstanceId", "null", "resetAnalyticsData", "null", "getCurrentUser", "null", "addAuthStateListener", "null", "removeAuthStateListener", "null", "useEmulator", "null", "addSnapshotListener", "null", "whereEqualTo", "null", "whereGreaterThan", "null", "whereLessThan", "null", "whereArrayContains", "null", "recordException", "null", "setCustomKey", "null", "setUserIdentifier", "null", "setCrashlyticsCollectionEnabled", "null", "didCrashOnPreviousExecution", "null", "sendUnsentReports", "null", "fetchAndActivate", "null", "setDefaultsAsync", "null", "setConfigSettingsAsync", "null", "getReference", "null", "putFile", "null", "putBytes", "null", "getDownloadUrl", "null", "goOnline", "null", "goOffline", "null", "setPersistenceEnabled", "null", "getHttpsCallable", "null", "triggerEvent", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("FirebaseAuth a0 = null; FirebaseUser a1 = null; FirebaseFirestore a2 = null; FirebaseMessaging a3 = null; FirebaseAnalytics a4 = null; FirebaseCrashlytics a5 = null; FirebaseRemoteConfig a6 = null; FirebaseStorage a7 = null; FirebaseDatabase a8 = null; FirebasePerformance a9 = null; CollectionReference a10 = null; DocumentReference a11 = null; RemoteMessage a12 = null; StorageReference a13 = null; FirebaseApp a14 = null; FirebaseInstallations a15 = null; FirebaseAppCheck a16 = null; FirebaseFunctions a17 = null; FirebaseInAppMessaging a18 = null; FirebaseNetworkException a19 = null; FirebaseTooManyRequestsException a20 = null; FirebaseApiNotAvailableException a21 = null; FirebaseFirestoreException a22 = null; MetadataChanges a23 = null; AggregateField a24 = null; VectorValue a25 = null; HttpsCallableReference a26 = null; HttpsCallableResult a27 = null; FirebaseFunctionsException a28 = null; AppCheckProvider a29 = null; PlayIntegrityAppCheckProviderFactory a30 = null; DebugAppCheckProviderFactory a31 = null; InstallationTokenResult a32 = null; OnCompleteListener a33 = null; OnSuccessListener a34 = null; OnFailureListener a35 = null; TaskCompletionSource a36 = null; FirebaseInAppMessagingDisplay a37 = null; initializeApp a38 = null; getApps a39 = null; setDataCollectionDefaultEnabled a40 = null; isDataCollectionDefaultEnabled a41 = null; getApplicationId a42 = null; getApiKey a43 = null; getProjectId a44 = null; getStorageBucket a45 = null; getDatabaseUrl a46 = null; getToken a47 = null; onNewToken a48 = null; deleteToken a49 = null; subscribeToTopic a50 = null; unsubscribeFromTopic a51 = null; logEvent a52 = null; setUserProperty a53 = null; setAnalyticsCollectionEnabled a54 = null; setSessionTimeoutDuration a55 = null; setDefaultEventParameters a56 = null; getAppInstanceId a57 = null; resetAnalyticsData a58 = null; getCurrentUser a59 = null; addAuthStateListener a60 = null; removeAuthStateListener a61 = null; useEmulator a62 = null; addSnapshotListener a63 = null; whereEqualTo a64 = null; whereGreaterThan a65 = null; whereLessThan a66 = null; whereArrayContains a67 = null; recordException a68 = null; setCustomKey a69 = null; setUserIdentifier a70 = null; setCrashlyticsCollectionEnabled a71 = null; didCrashOnPreviousExecution a72 = null; sendUnsentReports a73 = null; fetchAndActivate a74 = null; setDefaultsAsync a75 = null; setConfigSettingsAsync a76 = null; getReference a77 = null; putFile a78 = null; putBytes a79 = null; getDownloadUrl a80 = null; goOnline a81 = null; goOffline a82 = null; setPersistenceEnabled a83 = null; getHttpsCallable a84 = null; triggerEvent a85 = null; firebase a86 = null; firestore a87 = null; analytics a88 = null; android a89 = null; androidx a90 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("FirebaseAuth a0 = null; FirebaseUser a1 = null; FirebaseFirestore a2 = null; FirebaseMessaging a3 = null; FirebaseAnalytics a4 = null; FirebaseCrashlytics a5 = null; FirebaseRemoteConfig a6 = null; FirebaseStorage a7 = null; FirebaseDatabase a8 = null; FirebasePerformance a9 = null; CollectionReference a10 = null; DocumentReference a11 = null; RemoteMessage a12 = null; StorageReference a13 = null; FirebaseApp a14 = null; FirebaseInstallations a15 = null; FirebaseAppCheck a16 = null; FirebaseFunctions a17 = null; FirebaseInAppMessaging a18 = null; FirebaseNetworkException a19 = null; FirebaseTooManyRequestsException a20 = null; FirebaseApiNotAvailableException a21 = null; FirebaseFirestoreException a22 = null; MetadataChanges a23 = null; AggregateField a24 = null; VectorValue a25 = null; HttpsCallableReference a26 = null; HttpsCallableResult a27 = null; FirebaseFunctionsException a28 = null; AppCheckProvider a29 = null; PlayIntegrityAppCheckProviderFactory a30 = null; DebugAppCheckProviderFactory a31 = null; InstallationTokenResult a32 = null; OnCompleteListener a33 = null; OnSuccessListener a34 = null; OnFailureListener a35 = null; TaskCompletionSource a36 = null; FirebaseInAppMessagingDisplay a37 = null; initializeApp a38 = null; getApps a39 = null; setDataCollectionDefaultEnabled a40 = null; isDataCollectionDefaultEnabled a41 = null; getApplicationId a42 = null; getApiKey a43 = null; getProjectId a44 = null; getStorageBucket a45 = null; getDatabaseUrl a46 = null; getToken a47 = null; onNewToken a48 = null; deleteToken a49 = null; subscribeToTopic a50 = null; unsubscribeFromTopic a51 = null; logEvent a52 = null; setUserProperty a53 = null; setAnalyticsCollectionEnabled a54 = null; setSessionTimeoutDuration a55 = null; setDefaultEventParameters a56 = null; getAppInstanceId a57 = null; resetAnalyticsData a58 = null; getCurrentUser a59 = null; addAuthStateListener a60 = null; removeAuthStateListener a61 = null; useEmulator a62 = null; addSnapshotListener a63 = null; whereEqualTo a64 = null; whereGreaterThan a65 = null; whereLessThan a66 = null; whereArrayContains a67 = null; recordException a68 = null; setCustomKey a69 = null; setUserIdentifier a70 = null; setCrashlyticsCollectionEnabled a71 = null; didCrashOnPreviousExecution a72 = null; sendUnsentReports a73 = null; fetchAndActivate a74 = null; setDefaultsAsync a75 = null; setConfigSettingsAsync a76 = null; getReference a77 = null; putFile a78 = null; putBytes a79 = null; getDownloadUrl a80 = null; goOnline a81 = null; goOffline a82 = null; setPersistenceEnabled a83 = null; getHttpsCallable a84 = null; triggerEvent a85 = null; firebase a86 = null; firestore a87 = null; analytics a88 = null; android a89 = null; androidx a90 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("firebaseApp a0 = null; firestoreDb a1 = null; messagingClient a2 = null; analyticsClient a3 = null; crashlyticsClient a4 = null; authClient a5 = null; currentUser a6 = null; userId a7 = null; appInstanceId a8 = null; customKey a9 = null; userIdentifier a10 = null; sessionTimeout a11 = null; defaultEventParameters a12 = null; dataCollectionEnabled a13 = null; persistenceEnabled a14 = null; snapshotListener a15 = null; querySnapshot a16 = null; documentId a17 = null; collectionPath a18 = null; storageBucket a19 = null; projectId a20 = null; apiKey a21 = null; applicationId a22 = null; databaseUrl a23 = null; token a24 = null; topic a25 = null; event a26 = null; property a27 = null; identifier a28 = null; metric a29 = null; callable a30 = null; trigger a31 = null; message a32 = null; notification a33 = null; payload a34 = null; priority a35 = null; OK a36 = null; ERROR a37 = null; PENDING a38 = null; CONNECTED a39 = null; CLOSED a40 = null; firebase a41 = null; firestore a42 = null; analytics a43 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("firebaseApp a0 = null; firestoreDb a1 = null; messagingClient a2 = null; analyticsClient a3 = null; crashlyticsClient a4 = null; authClient a5 = null; currentUser a6 = null; userId a7 = null; appInstanceId a8 = null; customKey a9 = null; userIdentifier a10 = null; sessionTimeout a11 = null; defaultEventParameters a12 = null; dataCollectionEnabled a13 = null; persistenceEnabled a14 = null; snapshotListener a15 = null; querySnapshot a16 = null; documentId a17 = null; collectionPath a18 = null; storageBucket a19 = null; projectId a20 = null; apiKey a21 = null; applicationId a22 = null; databaseUrl a23 = null; token a24 = null; topic a25 = null; event a26 = null; property a27 = null; identifier a28 = null; metric a29 = null; callable a30 = null; trigger a31 = null; message a32 = null; notification a33 = null; payload a34 = null; priority a35 = null; OK a36 = null; ERROR a37 = null; PENDING a38 = null; CONNECTED a39 = null; CLOSED a40 = null; firebase a41 = null; firestore a42 = null; analytics a43 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "FirebaseAuth", "null", "val", "FirebaseUser", "null", "val", "FirebaseFirestore", "null", "val", "FirebaseMessaging", "null", "val", "FirebaseAnalytics", "null", "val", "FirebaseCrashlytics", "null", "val", "FirebaseRemoteConfig", "null", "val", "FirebaseStorage", "null", "val", "FirebaseDatabase", "null", "val", "FirebasePerformance", "null", "val", "CollectionReference", "null", "val", "DocumentReference", "null", "val", "RemoteMessage", "null", "val", "StorageReference", "null", "val", "FirebaseApp", "null", "val", "FirebaseInstallations", "null", "val", "FirebaseAppCheck", "null", "val", "FirebaseFunctions", "null", "val", "FirebaseInAppMessaging", "null", "val", "FirebaseNetworkException", "null", "val", "FirebaseTooManyRequestsException", "null", "val", "FirebaseApiNotAvailableException", "null", "val", "FirebaseFirestoreException", "null", "val", "MetadataChanges", "null", "val", "AggregateField", "null", "val", "VectorValue", "null", "val", "HttpsCallableReference", "null", "val", "HttpsCallableResult", "null", "val", "FirebaseFunctionsException", "null", "val", "AppCheckProvider", "null", "val", "PlayIntegrityAppCheckProviderFactory", "null", "val", "DebugAppCheckProviderFactory", "null", "val", "InstallationTokenResult", "null", "val", "OnCompleteListener", "null", "val", "OnSuccessListener", "null", "val", "OnFailureListener", "null", "val", "TaskCompletionSource", "null", "val", "FirebaseInAppMessagingDisplay", "null", "val", "initializeApp", "null", "val", "getApps", "null", "val", "setDataCollectionDefaultEnabled", "null", "val", "isDataCollectionDefaultEnabled", "null", "val", "getApplicationId", "null", "val", "getApiKey", "null", "val", "getProjectId", "null", "val", "getStorageBucket", "null", "val", "getDatabaseUrl", "null", "val", "getToken", "null", "val", "onNewToken", "null", "val", "deleteToken", "null", "val", "subscribeToTopic", "null", "val", "unsubscribeFromTopic", "null", "val", "logEvent", "null", "val", "setUserProperty", "null", "val", "setAnalyticsCollectionEnabled", "null", "val", "setSessionTimeoutDuration", "null", "val", "setDefaultEventParameters", "null", "val", "getAppInstanceId", "null", "val", "resetAnalyticsData", "null", "val", "getCurrentUser", "null", "val", "addAuthStateListener", "null", "val", "removeAuthStateListener", "null", "val", "useEmulator", "null", "val", "addSnapshotListener", "null", "val", "whereEqualTo", "null", "val", "whereGreaterThan", "null", "val", "whereLessThan", "null", "val", "whereArrayContains", "null", "val", "recordException", "null", "val", "setCustomKey", "null", "val", "setUserIdentifier", "null", "val", "setCrashlyticsCollectionEnabled", "null", "val", "didCrashOnPreviousExecution", "null", "val", "sendUnsentReports", "null", "val", "fetchAndActivate", "null", "val", "setDefaultsAsync", "null", "val", "setConfigSettingsAsync", "null", "val", "getReference", "null", "val", "putFile", "null", "val", "putBytes", "null", "val", "getDownloadUrl", "null", "val", "goOnline", "null", "val", "goOffline", "null", "val", "setPersistenceEnabled", "null", "val", "getHttpsCallable", "null", "val", "triggerEvent", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: FirebaseAuth = null; val a1: FirebaseUser = null; val a2: FirebaseFirestore = null; val a3: FirebaseMessaging = null; val a4: FirebaseAnalytics = null; val a5: FirebaseCrashlytics = null; val a6: FirebaseRemoteConfig = null; val a7: FirebaseStorage = null; val a8: FirebaseDatabase = null; val a9: FirebasePerformance = null; val a10: CollectionReference = null; val a11: DocumentReference = null; val a12: RemoteMessage = null; val a13: StorageReference = null; val a14: FirebaseApp = null; val a15: FirebaseInstallations = null; val a16: FirebaseAppCheck = null; val a17: FirebaseFunctions = null; val a18: FirebaseInAppMessaging = null; val a19: FirebaseNetworkException = null; val a20: FirebaseTooManyRequestsException = null; val a21: FirebaseApiNotAvailableException = null; val a22: FirebaseFirestoreException = null; val a23: MetadataChanges = null; val a24: AggregateField = null; val a25: VectorValue = null; val a26: HttpsCallableReference = null; val a27: HttpsCallableResult = null; val a28: FirebaseFunctionsException = null; val a29: AppCheckProvider = null; val a30: PlayIntegrityAppCheckProviderFactory = null; val a31: DebugAppCheckProviderFactory = null; val a32: InstallationTokenResult = null; val a33: OnCompleteListener = null; val a34: OnSuccessListener = null; val a35: OnFailureListener = null; val a36: TaskCompletionSource = null; val a37: FirebaseInAppMessagingDisplay = null; val a38: initializeApp = null; val a39: getApps = null; val a40: setDataCollectionDefaultEnabled = null; val a41: isDataCollectionDefaultEnabled = null; val a42: getApplicationId = null; val a43: getApiKey = null; val a44: getProjectId = null; val a45: getStorageBucket = null; val a46: getDatabaseUrl = null; val a47: getToken = null; val a48: onNewToken = null; val a49: deleteToken = null; val a50: subscribeToTopic = null; val a51: unsubscribeFromTopic = null; val a52: logEvent = null; val a53: setUserProperty = null; val a54: setAnalyticsCollectionEnabled = null; val a55: setSessionTimeoutDuration = null; val a56: setDefaultEventParameters = null; val a57: getAppInstanceId = null; val a58: resetAnalyticsData = null; val a59: getCurrentUser = null; val a60: addAuthStateListener = null; val a61: removeAuthStateListener = null; val a62: useEmulator = null; val a63: addSnapshotListener = null; val a64: whereEqualTo = null; val a65: whereGreaterThan = null; val a66: whereLessThan = null; val a67: whereArrayContains = null; val a68: recordException = null; val a69: setCustomKey = null; val a70: setUserIdentifier = null; val a71: setCrashlyticsCollectionEnabled = null; val a72: didCrashOnPreviousExecution = null; val a73: sendUnsentReports = null; val a74: fetchAndActivate = null; val a75: setDefaultsAsync = null; val a76: setConfigSettingsAsync = null; val a77: getReference = null; val a78: putFile = null; val a79: putBytes = null; val a80: getDownloadUrl = null; val a81: goOnline = null; val a82: goOffline = null; val a83: setPersistenceEnabled = null; val a84: getHttpsCallable = null; val a85: triggerEvent = null; val a86: firebase = null; val a87: firestore = null; val a88: analytics = null; val a89: android = null; val a90: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: FirebaseAuth = null; val a1: FirebaseUser = null; val a2: FirebaseFirestore = null; val a3: FirebaseMessaging = null; val a4: FirebaseAnalytics = null; val a5: FirebaseCrashlytics = null; val a6: FirebaseRemoteConfig = null; val a7: FirebaseStorage = null; val a8: FirebaseDatabase = null; val a9: FirebasePerformance = null; val a10: CollectionReference = null; val a11: DocumentReference = null; val a12: RemoteMessage = null; val a13: StorageReference = null; val a14: FirebaseApp = null; val a15: FirebaseInstallations = null; val a16: FirebaseAppCheck = null; val a17: FirebaseFunctions = null; val a18: FirebaseInAppMessaging = null; val a19: FirebaseNetworkException = null; val a20: FirebaseTooManyRequestsException = null; val a21: FirebaseApiNotAvailableException = null; val a22: FirebaseFirestoreException = null; val a23: MetadataChanges = null; val a24: AggregateField = null; val a25: VectorValue = null; val a26: HttpsCallableReference = null; val a27: HttpsCallableResult = null; val a28: FirebaseFunctionsException = null; val a29: AppCheckProvider = null; val a30: PlayIntegrityAppCheckProviderFactory = null; val a31: DebugAppCheckProviderFactory = null; val a32: InstallationTokenResult = null; val a33: OnCompleteListener = null; val a34: OnSuccessListener = null; val a35: OnFailureListener = null; val a36: TaskCompletionSource = null; val a37: FirebaseInAppMessagingDisplay = null; val a38: initializeApp = null; val a39: getApps = null; val a40: setDataCollectionDefaultEnabled = null; val a41: isDataCollectionDefaultEnabled = null; val a42: getApplicationId = null; val a43: getApiKey = null; val a44: getProjectId = null; val a45: getStorageBucket = null; val a46: getDatabaseUrl = null; val a47: getToken = null; val a48: onNewToken = null; val a49: deleteToken = null; val a50: subscribeToTopic = null; val a51: unsubscribeFromTopic = null; val a52: logEvent = null; val a53: setUserProperty = null; val a54: setAnalyticsCollectionEnabled = null; val a55: setSessionTimeoutDuration = null; val a56: setDefaultEventParameters = null; val a57: getAppInstanceId = null; val a58: resetAnalyticsData = null; val a59: getCurrentUser = null; val a60: addAuthStateListener = null; val a61: removeAuthStateListener = null; val a62: useEmulator = null; val a63: addSnapshotListener = null; val a64: whereEqualTo = null; val a65: whereGreaterThan = null; val a66: whereLessThan = null; val a67: whereArrayContains = null; val a68: recordException = null; val a69: setCustomKey = null; val a70: setUserIdentifier = null; val a71: setCrashlyticsCollectionEnabled = null; val a72: didCrashOnPreviousExecution = null; val a73: sendUnsentReports = null; val a74: fetchAndActivate = null; val a75: setDefaultsAsync = null; val a76: setConfigSettingsAsync = null; val a77: getReference = null; val a78: putFile = null; val a79: putBytes = null; val a80: getDownloadUrl = null; val a81: goOnline = null; val a82: goOffline = null; val a83: setPersistenceEnabled = null; val a84: getHttpsCallable = null; val a85: triggerEvent = null; val a86: firebase = null; val a87: firestore = null; val a88: analytics = null; val a89: android = null; val a90: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "PENDING", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: firebaseApp = null; val a1: firestoreDb = null; val a2: messagingClient = null; val a3: analyticsClient = null; val a4: crashlyticsClient = null; val a5: authClient = null; val a6: currentUser = null; val a7: userId = null; val a8: appInstanceId = null; val a9: customKey = null; val a10: userIdentifier = null; val a11: sessionTimeout = null; val a12: defaultEventParameters = null; val a13: dataCollectionEnabled = null; val a14: persistenceEnabled = null; val a15: snapshotListener = null; val a16: querySnapshot = null; val a17: documentId = null; val a18: collectionPath = null; val a19: storageBucket = null; val a20: projectId = null; val a21: apiKey = null; val a22: applicationId = null; val a23: databaseUrl = null; val a24: token = null; val a25: topic = null; val a26: event = null; val a27: property = null; val a28: identifier = null; val a29: metric = null; val a30: callable = null; val a31: trigger = null; val a32: message = null; val a33: notification = null; val a34: payload = null; val a35: priority = null; val a36: OK = null; val a37: ERROR = null; val a38: PENDING = null; val a39: CONNECTED = null; val a40: CLOSED = null; val a41: firebase = null; val a42: firestore = null; val a43: analytics = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: firebaseApp = null; val a1: firestoreDb = null; val a2: messagingClient = null; val a3: analyticsClient = null; val a4: crashlyticsClient = null; val a5: authClient = null; val a6: currentUser = null; val a7: userId = null; val a8: appInstanceId = null; val a9: customKey = null; val a10: userIdentifier = null; val a11: sessionTimeout = null; val a12: defaultEventParameters = null; val a13: dataCollectionEnabled = null; val a14: persistenceEnabled = null; val a15: snapshotListener = null; val a16: querySnapshot = null; val a17: documentId = null; val a18: collectionPath = null; val a19: storageBucket = null; val a20: projectId = null; val a21: apiKey = null; val a22: applicationId = null; val a23: databaseUrl = null; val a24: token = null; val a25: topic = null; val a26: event = null; val a27: property = null; val a28: identifier = null; val a29: metric = null; val a30: callable = null; val a31: trigger = null; val a32: message = null; val a33: notification = null; val a34: payload = null; val a35: priority = null; val a36: OK = null; val a37: ERROR = null; val a38: PENDING = null; val a39: CONNECTED = null; val a40: CLOSED = null; val a41: firebase = null; val a42: firestore = null; val a43: analytics = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun firebase429JsSwiftGroovyObjc() {
        // v0.1.429 firebase audit: JS FirebaseApp stays plain and window dyes as before, Swift SKProduct dyes as before, Groovy FirebaseApp dyes, ObjC SKProduct dyes as before.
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
            keywords("const a0 = FirebaseApp; const a1 = window; const a2 = navigator; const a3 = firebase; const a4 = firestore; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = FirebaseApp; const a1 = window; const a2 = navigator; const a3 = firebase; const a4 = firestore; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = FirebaseApp; const a1 = window; const a2 = navigator; const a3 = firebase; const a4 = firestore; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = FirebaseApp; const a1 = window; const a2 = navigator; const a3 = firebase; const a4 = firestore; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: FirebaseApp = x; let a1: window = x; let a2: navigator = x; let a3: firebase = x; let a4: firestore = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: FirebaseApp = x; let a1: window = x; let a2: navigator = x; let a3: firebase = x; let a4: firestore = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: FirebaseApp = x; let a1: window = x; let a2: navigator = x; let a3: firebase = x; let a4: firestore = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: FirebaseApp = x; let a1: window = x; let a2: navigator = x; let a3: firebase = x; let a4: firestore = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "SKProduct", "var", "SKPaymentQueue", "var", "var", "var", "let", "true"),
            keywords("var a0: SKProduct = x; var a1: SKPaymentQueue = x; var a2: FirebaseApp = x; var a3: foundation = x; var a4: firebase = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SKProduct = x; var a1: SKPaymentQueue = x; var a2: FirebaseApp = x; var a3: foundation = x; var a4: firebase = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "SKProduct", "var", "SKPaymentQueue", "var", "var", "var", "let", "true"),
            keywords("var a0: SKProduct = x; var a1: SKPaymentQueue = x; var a2: FirebaseApp = x; var a3: foundation = x; var a4: firebase = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SKProduct = x; var a1: SKPaymentQueue = x; var a2: FirebaseApp = x; var a3: foundation = x; var a4: firebase = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("FirebaseAuth", "null", "FirebaseUser", "null", "FirebaseFirestore", "null", "FirebaseMessaging", "null", "FirebaseAnalytics", "null", "FirebaseCrashlytics", "null", "FirebaseRemoteConfig", "null", "FirebaseStorage", "null", "FirebaseDatabase", "null", "FirebasePerformance", "null", "CollectionReference", "null", "DocumentReference", "null", "RemoteMessage", "null", "StorageReference", "null", "FirebaseApp", "null", "FirebaseInstallations", "null", "FirebaseAppCheck", "null", "FirebaseFunctions", "null", "FirebaseInAppMessaging", "null", "FirebaseNetworkException", "null", "FirebaseTooManyRequestsException", "null", "FirebaseApiNotAvailableException", "null", "FirebaseFirestoreException", "null", "MetadataChanges", "null", "AggregateField", "null", "VectorValue", "null", "HttpsCallableReference", "null", "HttpsCallableResult", "null", "FirebaseFunctionsException", "null", "AppCheckProvider", "null", "PlayIntegrityAppCheckProviderFactory", "null", "DebugAppCheckProviderFactory", "null", "InstallationTokenResult", "null", "OnCompleteListener", "null", "OnSuccessListener", "null", "OnFailureListener", "null", "TaskCompletionSource", "null", "FirebaseInAppMessagingDisplay", "null", "initializeApp", "null", "getApps", "null", "setDataCollectionDefaultEnabled", "null", "isDataCollectionDefaultEnabled", "null", "getApplicationId", "null", "getApiKey", "null", "getProjectId", "null", "getStorageBucket", "null", "getDatabaseUrl", "null", "getToken", "null", "onNewToken", "null", "deleteToken", "null", "subscribeToTopic", "null", "unsubscribeFromTopic", "null", "logEvent", "null", "setUserProperty", "null", "setAnalyticsCollectionEnabled", "null", "setSessionTimeoutDuration", "null", "setDefaultEventParameters", "null", "getAppInstanceId", "null", "resetAnalyticsData", "null", "getCurrentUser", "null", "addAuthStateListener", "null", "removeAuthStateListener", "null", "useEmulator", "null", "addSnapshotListener", "null", "whereEqualTo", "null", "whereGreaterThan", "null", "whereLessThan", "null", "whereArrayContains", "null", "recordException", "null", "setCustomKey", "null", "setUserIdentifier", "null", "setCrashlyticsCollectionEnabled", "null", "didCrashOnPreviousExecution", "null", "sendUnsentReports", "null", "fetchAndActivate", "null", "setDefaultsAsync", "null", "setConfigSettingsAsync", "null", "getReference", "null", "putFile", "null", "putBytes", "null", "getDownloadUrl", "null", "goOnline", "null", "goOffline", "null", "setPersistenceEnabled", "null", "getHttpsCallable", "null", "triggerEvent", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("FirebaseAuth a0 = null; FirebaseUser a1 = null; FirebaseFirestore a2 = null; FirebaseMessaging a3 = null; FirebaseAnalytics a4 = null; FirebaseCrashlytics a5 = null; FirebaseRemoteConfig a6 = null; FirebaseStorage a7 = null; FirebaseDatabase a8 = null; FirebasePerformance a9 = null; CollectionReference a10 = null; DocumentReference a11 = null; RemoteMessage a12 = null; StorageReference a13 = null; FirebaseApp a14 = null; FirebaseInstallations a15 = null; FirebaseAppCheck a16 = null; FirebaseFunctions a17 = null; FirebaseInAppMessaging a18 = null; FirebaseNetworkException a19 = null; FirebaseTooManyRequestsException a20 = null; FirebaseApiNotAvailableException a21 = null; FirebaseFirestoreException a22 = null; MetadataChanges a23 = null; AggregateField a24 = null; VectorValue a25 = null; HttpsCallableReference a26 = null; HttpsCallableResult a27 = null; FirebaseFunctionsException a28 = null; AppCheckProvider a29 = null; PlayIntegrityAppCheckProviderFactory a30 = null; DebugAppCheckProviderFactory a31 = null; InstallationTokenResult a32 = null; OnCompleteListener a33 = null; OnSuccessListener a34 = null; OnFailureListener a35 = null; TaskCompletionSource a36 = null; FirebaseInAppMessagingDisplay a37 = null; initializeApp a38 = null; getApps a39 = null; setDataCollectionDefaultEnabled a40 = null; isDataCollectionDefaultEnabled a41 = null; getApplicationId a42 = null; getApiKey a43 = null; getProjectId a44 = null; getStorageBucket a45 = null; getDatabaseUrl a46 = null; getToken a47 = null; onNewToken a48 = null; deleteToken a49 = null; subscribeToTopic a50 = null; unsubscribeFromTopic a51 = null; logEvent a52 = null; setUserProperty a53 = null; setAnalyticsCollectionEnabled a54 = null; setSessionTimeoutDuration a55 = null; setDefaultEventParameters a56 = null; getAppInstanceId a57 = null; resetAnalyticsData a58 = null; getCurrentUser a59 = null; addAuthStateListener a60 = null; removeAuthStateListener a61 = null; useEmulator a62 = null; addSnapshotListener a63 = null; whereEqualTo a64 = null; whereGreaterThan a65 = null; whereLessThan a66 = null; whereArrayContains a67 = null; recordException a68 = null; setCustomKey a69 = null; setUserIdentifier a70 = null; setCrashlyticsCollectionEnabled a71 = null; didCrashOnPreviousExecution a72 = null; sendUnsentReports a73 = null; fetchAndActivate a74 = null; setDefaultsAsync a75 = null; setConfigSettingsAsync a76 = null; getReference a77 = null; putFile a78 = null; putBytes a79 = null; getDownloadUrl a80 = null; goOnline a81 = null; goOffline a82 = null; setPersistenceEnabled a83 = null; getHttpsCallable a84 = null; triggerEvent a85 = null; firebase a86 = null; firestore a87 = null; analytics a88 = null; android a89 = null; androidx a90 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("FirebaseAuth a0 = null; FirebaseUser a1 = null; FirebaseFirestore a2 = null; FirebaseMessaging a3 = null; FirebaseAnalytics a4 = null; FirebaseCrashlytics a5 = null; FirebaseRemoteConfig a6 = null; FirebaseStorage a7 = null; FirebaseDatabase a8 = null; FirebasePerformance a9 = null; CollectionReference a10 = null; DocumentReference a11 = null; RemoteMessage a12 = null; StorageReference a13 = null; FirebaseApp a14 = null; FirebaseInstallations a15 = null; FirebaseAppCheck a16 = null; FirebaseFunctions a17 = null; FirebaseInAppMessaging a18 = null; FirebaseNetworkException a19 = null; FirebaseTooManyRequestsException a20 = null; FirebaseApiNotAvailableException a21 = null; FirebaseFirestoreException a22 = null; MetadataChanges a23 = null; AggregateField a24 = null; VectorValue a25 = null; HttpsCallableReference a26 = null; HttpsCallableResult a27 = null; FirebaseFunctionsException a28 = null; AppCheckProvider a29 = null; PlayIntegrityAppCheckProviderFactory a30 = null; DebugAppCheckProviderFactory a31 = null; InstallationTokenResult a32 = null; OnCompleteListener a33 = null; OnSuccessListener a34 = null; OnFailureListener a35 = null; TaskCompletionSource a36 = null; FirebaseInAppMessagingDisplay a37 = null; initializeApp a38 = null; getApps a39 = null; setDataCollectionDefaultEnabled a40 = null; isDataCollectionDefaultEnabled a41 = null; getApplicationId a42 = null; getApiKey a43 = null; getProjectId a44 = null; getStorageBucket a45 = null; getDatabaseUrl a46 = null; getToken a47 = null; onNewToken a48 = null; deleteToken a49 = null; subscribeToTopic a50 = null; unsubscribeFromTopic a51 = null; logEvent a52 = null; setUserProperty a53 = null; setAnalyticsCollectionEnabled a54 = null; setSessionTimeoutDuration a55 = null; setDefaultEventParameters a56 = null; getAppInstanceId a57 = null; resetAnalyticsData a58 = null; getCurrentUser a59 = null; addAuthStateListener a60 = null; removeAuthStateListener a61 = null; useEmulator a62 = null; addSnapshotListener a63 = null; whereEqualTo a64 = null; whereGreaterThan a65 = null; whereLessThan a66 = null; whereArrayContains a67 = null; recordException a68 = null; setCustomKey a69 = null; setUserIdentifier a70 = null; setCrashlyticsCollectionEnabled a71 = null; didCrashOnPreviousExecution a72 = null; sendUnsentReports a73 = null; fetchAndActivate a74 = null; setDefaultsAsync a75 = null; setConfigSettingsAsync a76 = null; getReference a77 = null; putFile a78 = null; putBytes a79 = null; getDownloadUrl a80 = null; goOnline a81 = null; goOffline a82 = null; setPersistenceEnabled a83 = null; getHttpsCallable a84 = null; triggerEvent a85 = null; firebase a86 = null; firestore a87 = null; analytics a88 = null; android a89 = null; androidx a90 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "PENDING", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("firebaseApp a0 = null; firestoreDb a1 = null; messagingClient a2 = null; analyticsClient a3 = null; crashlyticsClient a4 = null; authClient a5 = null; currentUser a6 = null; userId a7 = null; appInstanceId a8 = null; customKey a9 = null; userIdentifier a10 = null; sessionTimeout a11 = null; defaultEventParameters a12 = null; dataCollectionEnabled a13 = null; persistenceEnabled a14 = null; snapshotListener a15 = null; querySnapshot a16 = null; documentId a17 = null; collectionPath a18 = null; storageBucket a19 = null; projectId a20 = null; apiKey a21 = null; applicationId a22 = null; databaseUrl a23 = null; token a24 = null; topic a25 = null; event a26 = null; property a27 = null; identifier a28 = null; metric a29 = null; callable a30 = null; trigger a31 = null; message a32 = null; notification a33 = null; payload a34 = null; priority a35 = null; OK a36 = null; ERROR a37 = null; PENDING a38 = null; CONNECTED a39 = null; CLOSED a40 = null; firebase a41 = null; firestore a42 = null; analytics a43 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("firebaseApp a0 = null; firestoreDb a1 = null; messagingClient a2 = null; analyticsClient a3 = null; crashlyticsClient a4 = null; authClient a5 = null; currentUser a6 = null; userId a7 = null; appInstanceId a8 = null; customKey a9 = null; userIdentifier a10 = null; sessionTimeout a11 = null; defaultEventParameters a12 = null; dataCollectionEnabled a13 = null; persistenceEnabled a14 = null; snapshotListener a15 = null; querySnapshot a16 = null; documentId a17 = null; collectionPath a18 = null; storageBucket a19 = null; projectId a20 = null; apiKey a21 = null; applicationId a22 = null; databaseUrl a23 = null; token a24 = null; topic a25 = null; event a26 = null; property a27 = null; identifier a28 = null; metric a29 = null; callable a30 = null; trigger a31 = null; message a32 = null; notification a33 = null; payload a34 = null; priority a35 = null; OK a36 = null; ERROR a37 = null; PENDING a38 = null; CONNECTED a39 = null; CLOSED a40 = null; firebase a41 = null; firestore a42 = null; analytics a43 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("SKProduct", "nil", "SKPaymentQueue", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SKProduct *a0 = nil; SKPaymentQueue *a1 = nil; FirebaseApp *a2 = nil; foundation *a3 = nil; firebase *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SKProduct *a0 = nil; SKPaymentQueue *a1 = nil; FirebaseApp *a2 = nil; foundation *a3 = nil; firebase *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("SKProduct", "nil", "SKPaymentQueue", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SKProduct *a0 = nil; SKPaymentQueue *a1 = nil; FirebaseApp *a2 = nil; foundation *a3 = nil; firebase *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SKProduct *a0 = nil; SKPaymentQueue *a1 = nil; FirebaseApp *a2 = nil; foundation *a3 = nil; firebase *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun firebase429DartCsHtmlPythonConfirm() {
        // v0.1.429 firebase audit: Dart InAppPurchase dyes as before and FirebaseApp stays plain, C# Fitness dyes as before; HTML data-firebase and firebase dye as before, Python FirebaseApp stays plain and Tk dyes as before.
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
            keywords("var a0: InAppPurchase = x; var a1: PurchaseDetails = x; var a2: FirebaseApp = x; var a3: flutter = x; var a4: dart = x; var a5: firebase = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: InAppPurchase = x; var a1: PurchaseDetails = x; var a2: FirebaseApp = x; var a3: flutter = x; var a4: dart = x; var a5: firebase = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "InAppPurchase", "var", "PurchaseDetails", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: InAppPurchase = x; var a1: PurchaseDetails = x; var a2: FirebaseApp = x; var a3: flutter = x; var a4: dart = x; var a5: firebase = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: InAppPurchase = x; var a1: PurchaseDetails = x; var a2: FirebaseApp = x; var a3: flutter = x; var a4: dart = x; var a5: firebase = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("Fitness", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Fitness a0 = null; FileOpenPicker a1 = null; FirebaseApp a2 = null; windows a3 = null; system a4 = null; firebase a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Fitness a0 = null; FileOpenPicker a1 = null; FirebaseApp a2 = null; windows a3 = null; system a4 = null; firebase a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("Fitness", "null", "FileOpenPicker", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("Fitness a0 = null; FileOpenPicker a1 = null; FirebaseApp a2 = null; windows a3 = null; system a4 = null; firebase a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("Fitness a0 = null; FileOpenPicker a1 = null; FirebaseApp a2 = null; windows a3 = null; system a4 = null; firebase a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-firebase", "firebase", "</div", "<script", "</script"),
            keywords("<div data-firebase=\"secret\" firebase=\"x\"></div><script>const a = firebase;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-firebase=\"secret\" firebase=\"x\"></div><script>const a = firebase;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-firebase", "firebase", "</div", "<script", "</script"),
            keywords("<div data-firebase=\"secret\" firebase=\"x\"></div><script>const a = firebase;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-firebase=\"secret\" firebase=\"x\"></div><script>const a = firebase;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = FirebaseApp\nb = firebase\nc = firestore\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = FirebaseApp\nb = firebase\nc = firestore\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = FirebaseApp\nb = firebase\nc = firestore\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = FirebaseApp\nb = firebase\nc = firestore\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: FirebaseScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: FirebaseScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 429\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 429\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 429\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 429\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = FirebaseScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = FirebaseScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 429; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 429; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 429\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 429\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 429\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 429\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 429; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 429; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 429; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 429; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: FirebaseScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: FirebaseScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 429\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 429\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 429\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 429\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = FirebaseScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = FirebaseScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 429; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 429; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 429\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 429\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 429\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 429\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 429; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 429; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 429; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 429; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("FirebaseScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("FirebaseScreen true", SyntaxLanguage.PLAIN)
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
            keywords("FirebaseScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("FirebaseScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
