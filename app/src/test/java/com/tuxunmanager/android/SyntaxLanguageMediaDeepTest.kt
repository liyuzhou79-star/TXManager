package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageMediaDeepTest: mediadeep audit tests
 * in v0.1.441 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageMediaDeepTest {

    @Test
    fun mediadeep441KotlinJavaScala() {
        // v0.1.441 mediadeep audit: Kotlin onSkipToQueueItem and onGetLibraryRoot, Java onSkipToQueueItem, Scala onSkipToQueueItem, MediaSession dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "MediaSession", "val", "MediaController", "val", "PlaybackState", "val", "MediaMetadata", "val", "setCallback", "val", "getTransportControls", "val", "SearchCallback", "val", "getErrorCode", "val", "setSubtitle", "val", "getSubtitle", "val", "getUid", "val", "MediaLibraryService", "val", "onSkipToQueueItem", "val", "onSessionEvent", "val", "getSessionActivity", "val", "getCurrentControllerInfo", "val", "isTrustedForMediaControl", "val", "OnActiveSessionsChangedListener", "val", "ConnectionCallback", "val", "SubscriptionCallback", "val", "ItemCallback", "val", "onConnected", "val", "onConnectionSuspended", "val", "onConnectionFailed", "val", "onChildrenLoaded", "val", "onItemLoaded", "val", "onSearchResultLoaded", "val", "onGetRoot", "val", "onLoadChildren", "val", "onLoadItem", "val", "notifyChildrenChanged", "val", "getCurrentBrowserInfo", "val", "detach", "val", "sendResult", "val", "sendError", "val", "addCustomAction", "val", "setActiveQueueItemId", "val", "getBufferedPosition", "val", "PLAYBACK_POSITION_UNKNOWN", "val", "ERROR_CODE_NOT_SUPPORTED", "val", "ERROR_CODE_UNKNOWN_ERROR", "val", "ERROR_CODE_APP_ERROR", "val", "ERROR_CODE_AUTHENTICATION_EXPIRED", "val", "ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED", "val", "ERROR_CODE_CONCURRENT_STREAM_LIMIT", "val", "ERROR_CODE_PARENTAL_CONTROL_RESTRICTED", "val", "ERROR_CODE_NOT_AVAILABLE_IN_REGION", "val", "ERROR_CODE_SKIP_LIMIT_REACHED", "val", "ERROR_CODE_ACTION_ABORTED", "val", "ERROR_CODE_END_OF_QUEUE", "val", "putText", "val", "containsKey", "val", "keySet", "val", "METADATA_KEY_DISPLAY_ICON_URI", "val", "METADATA_KEY_BROWSABLE", "val", "METADATA_KEY_PLAYABLE", "val", "newHeartRating", "val", "newThumbRating", "val", "newStarRating", "val", "newPercentageRating", "val", "newUnratedRating", "val", "getQueueId", "val", "CustomAction", "val", "onGetSession", "val", "onGetLibraryRoot", "val", "onGetSearchResult", "val", "onSubscribe", "val", "onUnsubscribe", "val", "onAddMediaItems", "val", "LibraryParams", "val", "SessionError", "val", "onDisconnected", "val", "onPostConnect", "val", "getConnectedControllers", "val", "setCustomLayout", "val", "setMediaButtonPreferences", "val", "onSetCustomLayout", "val", "onCustomCommand", "val", "getSessionExtras", "val", "setSessionExtras", "val", "updateSessionExtras", "val", "broadcastCustomCommand", "val", "sendCustomCommand", "val", "getPid", "val", "val", "val", "val", "true"),
            keywords("val a0: MediaSession = x; val a1: MediaController = x; val a2: PlaybackState = x; val a3: MediaMetadata = x; val a4: setCallback = x; val a5: getTransportControls = x; val a6: SearchCallback = x; val a7: getErrorCode = x; val a8: setSubtitle = x; val a9: getSubtitle = x; val a10: getUid = x; val a11: MediaLibraryService = x; val a12: onSkipToQueueItem = x; val a13: onSessionEvent = x; val a14: getSessionActivity = x; val a15: getCurrentControllerInfo = x; val a16: isTrustedForMediaControl = x; val a17: OnActiveSessionsChangedListener = x; val a18: ConnectionCallback = x; val a19: SubscriptionCallback = x; val a20: ItemCallback = x; val a21: onConnected = x; val a22: onConnectionSuspended = x; val a23: onConnectionFailed = x; val a24: onChildrenLoaded = x; val a25: onItemLoaded = x; val a26: onSearchResultLoaded = x; val a27: onGetRoot = x; val a28: onLoadChildren = x; val a29: onLoadItem = x; val a30: notifyChildrenChanged = x; val a31: getCurrentBrowserInfo = x; val a32: detach = x; val a33: sendResult = x; val a34: sendError = x; val a35: addCustomAction = x; val a36: setActiveQueueItemId = x; val a37: getBufferedPosition = x; val a38: PLAYBACK_POSITION_UNKNOWN = x; val a39: ERROR_CODE_NOT_SUPPORTED = x; val a40: ERROR_CODE_UNKNOWN_ERROR = x; val a41: ERROR_CODE_APP_ERROR = x; val a42: ERROR_CODE_AUTHENTICATION_EXPIRED = x; val a43: ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED = x; val a44: ERROR_CODE_CONCURRENT_STREAM_LIMIT = x; val a45: ERROR_CODE_PARENTAL_CONTROL_RESTRICTED = x; val a46: ERROR_CODE_NOT_AVAILABLE_IN_REGION = x; val a47: ERROR_CODE_SKIP_LIMIT_REACHED = x; val a48: ERROR_CODE_ACTION_ABORTED = x; val a49: ERROR_CODE_END_OF_QUEUE = x; val a50: putText = x; val a51: containsKey = x; val a52: keySet = x; val a53: METADATA_KEY_DISPLAY_ICON_URI = x; val a54: METADATA_KEY_BROWSABLE = x; val a55: METADATA_KEY_PLAYABLE = x; val a56: newHeartRating = x; val a57: newThumbRating = x; val a58: newStarRating = x; val a59: newPercentageRating = x; val a60: newUnratedRating = x; val a61: getQueueId = x; val a62: CustomAction = x; val a63: onGetSession = x; val a64: onGetLibraryRoot = x; val a65: onGetSearchResult = x; val a66: onSubscribe = x; val a67: onUnsubscribe = x; val a68: onAddMediaItems = x; val a69: LibraryParams = x; val a70: SessionError = x; val a71: onDisconnected = x; val a72: onPostConnect = x; val a73: getConnectedControllers = x; val a74: setCustomLayout = x; val a75: setMediaButtonPreferences = x; val a76: onSetCustomLayout = x; val a77: onCustomCommand = x; val a78: getSessionExtras = x; val a79: setSessionExtras = x; val a80: updateSessionExtras = x; val a81: broadcastCustomCommand = x; val a82: sendCustomCommand = x; val a83: getPid = x; val a84: mediaSession = x; val a85: android = x; val a86: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MediaSession = x; val a1: MediaController = x; val a2: PlaybackState = x; val a3: MediaMetadata = x; val a4: setCallback = x; val a5: getTransportControls = x; val a6: SearchCallback = x; val a7: getErrorCode = x; val a8: setSubtitle = x; val a9: getSubtitle = x; val a10: getUid = x; val a11: MediaLibraryService = x; val a12: onSkipToQueueItem = x; val a13: onSessionEvent = x; val a14: getSessionActivity = x; val a15: getCurrentControllerInfo = x; val a16: isTrustedForMediaControl = x; val a17: OnActiveSessionsChangedListener = x; val a18: ConnectionCallback = x; val a19: SubscriptionCallback = x; val a20: ItemCallback = x; val a21: onConnected = x; val a22: onConnectionSuspended = x; val a23: onConnectionFailed = x; val a24: onChildrenLoaded = x; val a25: onItemLoaded = x; val a26: onSearchResultLoaded = x; val a27: onGetRoot = x; val a28: onLoadChildren = x; val a29: onLoadItem = x; val a30: notifyChildrenChanged = x; val a31: getCurrentBrowserInfo = x; val a32: detach = x; val a33: sendResult = x; val a34: sendError = x; val a35: addCustomAction = x; val a36: setActiveQueueItemId = x; val a37: getBufferedPosition = x; val a38: PLAYBACK_POSITION_UNKNOWN = x; val a39: ERROR_CODE_NOT_SUPPORTED = x; val a40: ERROR_CODE_UNKNOWN_ERROR = x; val a41: ERROR_CODE_APP_ERROR = x; val a42: ERROR_CODE_AUTHENTICATION_EXPIRED = x; val a43: ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED = x; val a44: ERROR_CODE_CONCURRENT_STREAM_LIMIT = x; val a45: ERROR_CODE_PARENTAL_CONTROL_RESTRICTED = x; val a46: ERROR_CODE_NOT_AVAILABLE_IN_REGION = x; val a47: ERROR_CODE_SKIP_LIMIT_REACHED = x; val a48: ERROR_CODE_ACTION_ABORTED = x; val a49: ERROR_CODE_END_OF_QUEUE = x; val a50: putText = x; val a51: containsKey = x; val a52: keySet = x; val a53: METADATA_KEY_DISPLAY_ICON_URI = x; val a54: METADATA_KEY_BROWSABLE = x; val a55: METADATA_KEY_PLAYABLE = x; val a56: newHeartRating = x; val a57: newThumbRating = x; val a58: newStarRating = x; val a59: newPercentageRating = x; val a60: newUnratedRating = x; val a61: getQueueId = x; val a62: CustomAction = x; val a63: onGetSession = x; val a64: onGetLibraryRoot = x; val a65: onGetSearchResult = x; val a66: onSubscribe = x; val a67: onUnsubscribe = x; val a68: onAddMediaItems = x; val a69: LibraryParams = x; val a70: SessionError = x; val a71: onDisconnected = x; val a72: onPostConnect = x; val a73: getConnectedControllers = x; val a74: setCustomLayout = x; val a75: setMediaButtonPreferences = x; val a76: onSetCustomLayout = x; val a77: onCustomCommand = x; val a78: getSessionExtras = x; val a79: setSessionExtras = x; val a80: updateSessionExtras = x; val a81: broadcastCustomCommand = x; val a82: sendCustomCommand = x; val a83: getPid = x; val a84: mediaSession = x; val a85: android = x; val a86: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "isConnected", "val", "val", "val", "setTitle", "val", "getTitle", "val", "setDescription", "val", "getDescription", "val", "setFlags", "val", "val", "val", "putString", "val", "getString", "val", "putLong", "val", "getLong", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: mediaSession = x; val a1: android = x; val a2: androidx = x; val a3: getRoot = x; val a4: subscribe = x; val a5: unsubscribe = x; val a6: isConnected = x; val a7: connect = x; val a8: disconnect = x; val a9: setTitle = x; val a10: getTitle = x; val a11: setDescription = x; val a12: getDescription = x; val a13: setFlags = x; val a14: getExtras = x; val a15: setExtras = x; val a16: putString = x; val a17: getString = x; val a18: putLong = x; val a19: getLong = x; val a20: build = x; val a21: play = x; val a22: pause = x; val a23: stop = x; val a24: prepare = x; val a25: MediaSessionCompatImpl = x; val a26: SessionTokenImpl = x; val a27: onSetPlaybackSpeed = x; val a28: ACTION_SET_PLAYBACK_SPEED = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: mediaSession = x; val a1: android = x; val a2: androidx = x; val a3: getRoot = x; val a4: subscribe = x; val a5: unsubscribe = x; val a6: isConnected = x; val a7: connect = x; val a8: disconnect = x; val a9: setTitle = x; val a10: getTitle = x; val a11: setDescription = x; val a12: getDescription = x; val a13: setFlags = x; val a14: getExtras = x; val a15: setExtras = x; val a16: putString = x; val a17: getString = x; val a18: putLong = x; val a19: getLong = x; val a20: build = x; val a21: play = x; val a22: pause = x; val a23: stop = x; val a24: prepare = x; val a25: MediaSessionCompatImpl = x; val a26: SessionTokenImpl = x; val a27: onSetPlaybackSpeed = x; val a28: ACTION_SET_PLAYBACK_SPEED = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("MediaSession", "null", "MediaController", "null", "PlaybackState", "null", "MediaMetadata", "null", "setCallback", "null", "getTransportControls", "null", "SearchCallback", "null", "getErrorCode", "null", "setSubtitle", "null", "getSubtitle", "null", "getUid", "null", "MediaLibraryService", "null", "onSkipToQueueItem", "null", "onSessionEvent", "null", "getSessionActivity", "null", "getCurrentControllerInfo", "null", "isTrustedForMediaControl", "null", "OnActiveSessionsChangedListener", "null", "ConnectionCallback", "null", "SubscriptionCallback", "null", "ItemCallback", "null", "onConnected", "null", "onConnectionSuspended", "null", "onConnectionFailed", "null", "onChildrenLoaded", "null", "onItemLoaded", "null", "onSearchResultLoaded", "null", "onGetRoot", "null", "onLoadChildren", "null", "onLoadItem", "null", "notifyChildrenChanged", "null", "getCurrentBrowserInfo", "null", "detach", "null", "sendResult", "null", "sendError", "null", "addCustomAction", "null", "setActiveQueueItemId", "null", "getBufferedPosition", "null", "PLAYBACK_POSITION_UNKNOWN", "null", "ERROR_CODE_NOT_SUPPORTED", "null", "ERROR_CODE_UNKNOWN_ERROR", "null", "ERROR_CODE_APP_ERROR", "null", "ERROR_CODE_AUTHENTICATION_EXPIRED", "null", "ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED", "null", "ERROR_CODE_CONCURRENT_STREAM_LIMIT", "null", "ERROR_CODE_PARENTAL_CONTROL_RESTRICTED", "null", "ERROR_CODE_NOT_AVAILABLE_IN_REGION", "null", "ERROR_CODE_SKIP_LIMIT_REACHED", "null", "ERROR_CODE_ACTION_ABORTED", "null", "ERROR_CODE_END_OF_QUEUE", "null", "putText", "null", "containsKey", "null", "keySet", "null", "METADATA_KEY_DISPLAY_ICON_URI", "null", "METADATA_KEY_BROWSABLE", "null", "METADATA_KEY_PLAYABLE", "null", "newHeartRating", "null", "newThumbRating", "null", "newStarRating", "null", "newPercentageRating", "null", "newUnratedRating", "null", "getQueueId", "null", "CustomAction", "null", "onGetSession", "null", "onGetLibraryRoot", "null", "onGetSearchResult", "null", "onSubscribe", "null", "onUnsubscribe", "null", "onAddMediaItems", "null", "LibraryParams", "null", "SessionError", "null", "onDisconnected", "null", "onPostConnect", "null", "getConnectedControllers", "null", "setCustomLayout", "null", "setMediaButtonPreferences", "null", "onSetCustomLayout", "null", "onCustomCommand", "null", "getSessionExtras", "null", "setSessionExtras", "null", "updateSessionExtras", "null", "broadcastCustomCommand", "null", "sendCustomCommand", "null", "getPid", "null", "null", "null", "null", "boolean", "true"),
            keywords("MediaSession a0 = null; MediaController a1 = null; PlaybackState a2 = null; MediaMetadata a3 = null; setCallback a4 = null; getTransportControls a5 = null; SearchCallback a6 = null; getErrorCode a7 = null; setSubtitle a8 = null; getSubtitle a9 = null; getUid a10 = null; MediaLibraryService a11 = null; onSkipToQueueItem a12 = null; onSessionEvent a13 = null; getSessionActivity a14 = null; getCurrentControllerInfo a15 = null; isTrustedForMediaControl a16 = null; OnActiveSessionsChangedListener a17 = null; ConnectionCallback a18 = null; SubscriptionCallback a19 = null; ItemCallback a20 = null; onConnected a21 = null; onConnectionSuspended a22 = null; onConnectionFailed a23 = null; onChildrenLoaded a24 = null; onItemLoaded a25 = null; onSearchResultLoaded a26 = null; onGetRoot a27 = null; onLoadChildren a28 = null; onLoadItem a29 = null; notifyChildrenChanged a30 = null; getCurrentBrowserInfo a31 = null; detach a32 = null; sendResult a33 = null; sendError a34 = null; addCustomAction a35 = null; setActiveQueueItemId a36 = null; getBufferedPosition a37 = null; PLAYBACK_POSITION_UNKNOWN a38 = null; ERROR_CODE_NOT_SUPPORTED a39 = null; ERROR_CODE_UNKNOWN_ERROR a40 = null; ERROR_CODE_APP_ERROR a41 = null; ERROR_CODE_AUTHENTICATION_EXPIRED a42 = null; ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED a43 = null; ERROR_CODE_CONCURRENT_STREAM_LIMIT a44 = null; ERROR_CODE_PARENTAL_CONTROL_RESTRICTED a45 = null; ERROR_CODE_NOT_AVAILABLE_IN_REGION a46 = null; ERROR_CODE_SKIP_LIMIT_REACHED a47 = null; ERROR_CODE_ACTION_ABORTED a48 = null; ERROR_CODE_END_OF_QUEUE a49 = null; putText a50 = null; containsKey a51 = null; keySet a52 = null; METADATA_KEY_DISPLAY_ICON_URI a53 = null; METADATA_KEY_BROWSABLE a54 = null; METADATA_KEY_PLAYABLE a55 = null; newHeartRating a56 = null; newThumbRating a57 = null; newStarRating a58 = null; newPercentageRating a59 = null; newUnratedRating a60 = null; getQueueId a61 = null; CustomAction a62 = null; onGetSession a63 = null; onGetLibraryRoot a64 = null; onGetSearchResult a65 = null; onSubscribe a66 = null; onUnsubscribe a67 = null; onAddMediaItems a68 = null; LibraryParams a69 = null; SessionError a70 = null; onDisconnected a71 = null; onPostConnect a72 = null; getConnectedControllers a73 = null; setCustomLayout a74 = null; setMediaButtonPreferences a75 = null; onSetCustomLayout a76 = null; onCustomCommand a77 = null; getSessionExtras a78 = null; setSessionExtras a79 = null; updateSessionExtras a80 = null; broadcastCustomCommand a81 = null; sendCustomCommand a82 = null; getPid a83 = null; mediaSession a84 = null; android a85 = null; androidx a86 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaSession a0 = null; MediaController a1 = null; PlaybackState a2 = null; MediaMetadata a3 = null; setCallback a4 = null; getTransportControls a5 = null; SearchCallback a6 = null; getErrorCode a7 = null; setSubtitle a8 = null; getSubtitle a9 = null; getUid a10 = null; MediaLibraryService a11 = null; onSkipToQueueItem a12 = null; onSessionEvent a13 = null; getSessionActivity a14 = null; getCurrentControllerInfo a15 = null; isTrustedForMediaControl a16 = null; OnActiveSessionsChangedListener a17 = null; ConnectionCallback a18 = null; SubscriptionCallback a19 = null; ItemCallback a20 = null; onConnected a21 = null; onConnectionSuspended a22 = null; onConnectionFailed a23 = null; onChildrenLoaded a24 = null; onItemLoaded a25 = null; onSearchResultLoaded a26 = null; onGetRoot a27 = null; onLoadChildren a28 = null; onLoadItem a29 = null; notifyChildrenChanged a30 = null; getCurrentBrowserInfo a31 = null; detach a32 = null; sendResult a33 = null; sendError a34 = null; addCustomAction a35 = null; setActiveQueueItemId a36 = null; getBufferedPosition a37 = null; PLAYBACK_POSITION_UNKNOWN a38 = null; ERROR_CODE_NOT_SUPPORTED a39 = null; ERROR_CODE_UNKNOWN_ERROR a40 = null; ERROR_CODE_APP_ERROR a41 = null; ERROR_CODE_AUTHENTICATION_EXPIRED a42 = null; ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED a43 = null; ERROR_CODE_CONCURRENT_STREAM_LIMIT a44 = null; ERROR_CODE_PARENTAL_CONTROL_RESTRICTED a45 = null; ERROR_CODE_NOT_AVAILABLE_IN_REGION a46 = null; ERROR_CODE_SKIP_LIMIT_REACHED a47 = null; ERROR_CODE_ACTION_ABORTED a48 = null; ERROR_CODE_END_OF_QUEUE a49 = null; putText a50 = null; containsKey a51 = null; keySet a52 = null; METADATA_KEY_DISPLAY_ICON_URI a53 = null; METADATA_KEY_BROWSABLE a54 = null; METADATA_KEY_PLAYABLE a55 = null; newHeartRating a56 = null; newThumbRating a57 = null; newStarRating a58 = null; newPercentageRating a59 = null; newUnratedRating a60 = null; getQueueId a61 = null; CustomAction a62 = null; onGetSession a63 = null; onGetLibraryRoot a64 = null; onGetSearchResult a65 = null; onSubscribe a66 = null; onUnsubscribe a67 = null; onAddMediaItems a68 = null; LibraryParams a69 = null; SessionError a70 = null; onDisconnected a71 = null; onPostConnect a72 = null; getConnectedControllers a73 = null; setCustomLayout a74 = null; setMediaButtonPreferences a75 = null; onSetCustomLayout a76 = null; onCustomCommand a77 = null; getSessionExtras a78 = null; setSessionExtras a79 = null; updateSessionExtras a80 = null; broadcastCustomCommand a81 = null; sendCustomCommand a82 = null; getPid a83 = null; mediaSession a84 = null; android a85 = null; androidx a86 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "isConnected", "null", "null", "null", "setTitle", "null", "getTitle", "null", "setDescription", "null", "getDescription", "null", "setFlags", "null", "null", "null", "putString", "null", "getString", "null", "putLong", "null", "getLong", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("mediaSession a0 = null; android a1 = null; androidx a2 = null; getRoot a3 = null; subscribe a4 = null; unsubscribe a5 = null; isConnected a6 = null; connect a7 = null; disconnect a8 = null; setTitle a9 = null; getTitle a10 = null; setDescription a11 = null; getDescription a12 = null; setFlags a13 = null; getExtras a14 = null; setExtras a15 = null; putString a16 = null; getString a17 = null; putLong a18 = null; getLong a19 = null; build a20 = null; play a21 = null; pause a22 = null; stop a23 = null; prepare a24 = null; MediaSessionCompatImpl a25 = null; SessionTokenImpl a26 = null; onSetPlaybackSpeed a27 = null; ACTION_SET_PLAYBACK_SPEED a28 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("mediaSession a0 = null; android a1 = null; androidx a2 = null; getRoot a3 = null; subscribe a4 = null; unsubscribe a5 = null; isConnected a6 = null; connect a7 = null; disconnect a8 = null; setTitle a9 = null; getTitle a10 = null; setDescription a11 = null; getDescription a12 = null; setFlags a13 = null; getExtras a14 = null; setExtras a15 = null; putString a16 = null; getString a17 = null; putLong a18 = null; getLong a19 = null; build a20 = null; play a21 = null; pause a22 = null; stop a23 = null; prepare a24 = null; MediaSessionCompatImpl a25 = null; SessionTokenImpl a26 = null; onSetPlaybackSpeed a27 = null; ACTION_SET_PLAYBACK_SPEED a28 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "MediaSession", "null", "val", "MediaController", "null", "val", "PlaybackState", "null", "val", "MediaMetadata", "null", "val", "setCallback", "null", "val", "getTransportControls", "null", "val", "SearchCallback", "null", "val", "getErrorCode", "null", "val", "setSubtitle", "null", "val", "getSubtitle", "null", "val", "getUid", "null", "val", "MediaLibraryService", "null", "val", "onSkipToQueueItem", "null", "val", "onSessionEvent", "null", "val", "getSessionActivity", "null", "val", "getCurrentControllerInfo", "null", "val", "isTrustedForMediaControl", "null", "val", "OnActiveSessionsChangedListener", "null", "val", "ConnectionCallback", "null", "val", "SubscriptionCallback", "null", "val", "ItemCallback", "null", "val", "onConnected", "null", "val", "onConnectionSuspended", "null", "val", "onConnectionFailed", "null", "val", "onChildrenLoaded", "null", "val", "onItemLoaded", "null", "val", "onSearchResultLoaded", "null", "val", "onGetRoot", "null", "val", "onLoadChildren", "null", "val", "onLoadItem", "null", "val", "notifyChildrenChanged", "null", "val", "getCurrentBrowserInfo", "null", "val", "detach", "null", "val", "sendResult", "null", "val", "sendError", "null", "val", "addCustomAction", "null", "val", "setActiveQueueItemId", "null", "val", "getBufferedPosition", "null", "val", "PLAYBACK_POSITION_UNKNOWN", "null", "val", "ERROR_CODE_NOT_SUPPORTED", "null", "val", "ERROR_CODE_UNKNOWN_ERROR", "null", "val", "ERROR_CODE_APP_ERROR", "null", "val", "ERROR_CODE_AUTHENTICATION_EXPIRED", "null", "val", "ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED", "null", "val", "ERROR_CODE_CONCURRENT_STREAM_LIMIT", "null", "val", "ERROR_CODE_PARENTAL_CONTROL_RESTRICTED", "null", "val", "ERROR_CODE_NOT_AVAILABLE_IN_REGION", "null", "val", "ERROR_CODE_SKIP_LIMIT_REACHED", "null", "val", "ERROR_CODE_ACTION_ABORTED", "null", "val", "ERROR_CODE_END_OF_QUEUE", "null", "val", "putText", "null", "val", "containsKey", "null", "val", "keySet", "null", "val", "METADATA_KEY_DISPLAY_ICON_URI", "null", "val", "METADATA_KEY_BROWSABLE", "null", "val", "METADATA_KEY_PLAYABLE", "null", "val", "newHeartRating", "null", "val", "newThumbRating", "null", "val", "newStarRating", "null", "val", "newPercentageRating", "null", "val", "newUnratedRating", "null", "val", "getQueueId", "null", "val", "CustomAction", "null", "val", "onGetSession", "null", "val", "onGetLibraryRoot", "null", "val", "onGetSearchResult", "null", "val", "onSubscribe", "null", "val", "onUnsubscribe", "null", "val", "onAddMediaItems", "null", "val", "LibraryParams", "null", "val", "SessionError", "null", "val", "onDisconnected", "null", "val", "onPostConnect", "null", "val", "getConnectedControllers", "null", "val", "setCustomLayout", "null", "val", "setMediaButtonPreferences", "null", "val", "onSetCustomLayout", "null", "val", "onCustomCommand", "null", "val", "getSessionExtras", "null", "val", "setSessionExtras", "null", "val", "updateSessionExtras", "null", "val", "broadcastCustomCommand", "null", "val", "sendCustomCommand", "null", "val", "getPid", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: MediaSession = null; val a1: MediaController = null; val a2: PlaybackState = null; val a3: MediaMetadata = null; val a4: setCallback = null; val a5: getTransportControls = null; val a6: SearchCallback = null; val a7: getErrorCode = null; val a8: setSubtitle = null; val a9: getSubtitle = null; val a10: getUid = null; val a11: MediaLibraryService = null; val a12: onSkipToQueueItem = null; val a13: onSessionEvent = null; val a14: getSessionActivity = null; val a15: getCurrentControllerInfo = null; val a16: isTrustedForMediaControl = null; val a17: OnActiveSessionsChangedListener = null; val a18: ConnectionCallback = null; val a19: SubscriptionCallback = null; val a20: ItemCallback = null; val a21: onConnected = null; val a22: onConnectionSuspended = null; val a23: onConnectionFailed = null; val a24: onChildrenLoaded = null; val a25: onItemLoaded = null; val a26: onSearchResultLoaded = null; val a27: onGetRoot = null; val a28: onLoadChildren = null; val a29: onLoadItem = null; val a30: notifyChildrenChanged = null; val a31: getCurrentBrowserInfo = null; val a32: detach = null; val a33: sendResult = null; val a34: sendError = null; val a35: addCustomAction = null; val a36: setActiveQueueItemId = null; val a37: getBufferedPosition = null; val a38: PLAYBACK_POSITION_UNKNOWN = null; val a39: ERROR_CODE_NOT_SUPPORTED = null; val a40: ERROR_CODE_UNKNOWN_ERROR = null; val a41: ERROR_CODE_APP_ERROR = null; val a42: ERROR_CODE_AUTHENTICATION_EXPIRED = null; val a43: ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED = null; val a44: ERROR_CODE_CONCURRENT_STREAM_LIMIT = null; val a45: ERROR_CODE_PARENTAL_CONTROL_RESTRICTED = null; val a46: ERROR_CODE_NOT_AVAILABLE_IN_REGION = null; val a47: ERROR_CODE_SKIP_LIMIT_REACHED = null; val a48: ERROR_CODE_ACTION_ABORTED = null; val a49: ERROR_CODE_END_OF_QUEUE = null; val a50: putText = null; val a51: containsKey = null; val a52: keySet = null; val a53: METADATA_KEY_DISPLAY_ICON_URI = null; val a54: METADATA_KEY_BROWSABLE = null; val a55: METADATA_KEY_PLAYABLE = null; val a56: newHeartRating = null; val a57: newThumbRating = null; val a58: newStarRating = null; val a59: newPercentageRating = null; val a60: newUnratedRating = null; val a61: getQueueId = null; val a62: CustomAction = null; val a63: onGetSession = null; val a64: onGetLibraryRoot = null; val a65: onGetSearchResult = null; val a66: onSubscribe = null; val a67: onUnsubscribe = null; val a68: onAddMediaItems = null; val a69: LibraryParams = null; val a70: SessionError = null; val a71: onDisconnected = null; val a72: onPostConnect = null; val a73: getConnectedControllers = null; val a74: setCustomLayout = null; val a75: setMediaButtonPreferences = null; val a76: onSetCustomLayout = null; val a77: onCustomCommand = null; val a78: getSessionExtras = null; val a79: setSessionExtras = null; val a80: updateSessionExtras = null; val a81: broadcastCustomCommand = null; val a82: sendCustomCommand = null; val a83: getPid = null; val a84: mediaSession = null; val a85: android = null; val a86: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MediaSession = null; val a1: MediaController = null; val a2: PlaybackState = null; val a3: MediaMetadata = null; val a4: setCallback = null; val a5: getTransportControls = null; val a6: SearchCallback = null; val a7: getErrorCode = null; val a8: setSubtitle = null; val a9: getSubtitle = null; val a10: getUid = null; val a11: MediaLibraryService = null; val a12: onSkipToQueueItem = null; val a13: onSessionEvent = null; val a14: getSessionActivity = null; val a15: getCurrentControllerInfo = null; val a16: isTrustedForMediaControl = null; val a17: OnActiveSessionsChangedListener = null; val a18: ConnectionCallback = null; val a19: SubscriptionCallback = null; val a20: ItemCallback = null; val a21: onConnected = null; val a22: onConnectionSuspended = null; val a23: onConnectionFailed = null; val a24: onChildrenLoaded = null; val a25: onItemLoaded = null; val a26: onSearchResultLoaded = null; val a27: onGetRoot = null; val a28: onLoadChildren = null; val a29: onLoadItem = null; val a30: notifyChildrenChanged = null; val a31: getCurrentBrowserInfo = null; val a32: detach = null; val a33: sendResult = null; val a34: sendError = null; val a35: addCustomAction = null; val a36: setActiveQueueItemId = null; val a37: getBufferedPosition = null; val a38: PLAYBACK_POSITION_UNKNOWN = null; val a39: ERROR_CODE_NOT_SUPPORTED = null; val a40: ERROR_CODE_UNKNOWN_ERROR = null; val a41: ERROR_CODE_APP_ERROR = null; val a42: ERROR_CODE_AUTHENTICATION_EXPIRED = null; val a43: ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED = null; val a44: ERROR_CODE_CONCURRENT_STREAM_LIMIT = null; val a45: ERROR_CODE_PARENTAL_CONTROL_RESTRICTED = null; val a46: ERROR_CODE_NOT_AVAILABLE_IN_REGION = null; val a47: ERROR_CODE_SKIP_LIMIT_REACHED = null; val a48: ERROR_CODE_ACTION_ABORTED = null; val a49: ERROR_CODE_END_OF_QUEUE = null; val a50: putText = null; val a51: containsKey = null; val a52: keySet = null; val a53: METADATA_KEY_DISPLAY_ICON_URI = null; val a54: METADATA_KEY_BROWSABLE = null; val a55: METADATA_KEY_PLAYABLE = null; val a56: newHeartRating = null; val a57: newThumbRating = null; val a58: newStarRating = null; val a59: newPercentageRating = null; val a60: newUnratedRating = null; val a61: getQueueId = null; val a62: CustomAction = null; val a63: onGetSession = null; val a64: onGetLibraryRoot = null; val a65: onGetSearchResult = null; val a66: onSubscribe = null; val a67: onUnsubscribe = null; val a68: onAddMediaItems = null; val a69: LibraryParams = null; val a70: SessionError = null; val a71: onDisconnected = null; val a72: onPostConnect = null; val a73: getConnectedControllers = null; val a74: setCustomLayout = null; val a75: setMediaButtonPreferences = null; val a76: onSetCustomLayout = null; val a77: onCustomCommand = null; val a78: getSessionExtras = null; val a79: setSessionExtras = null; val a80: updateSessionExtras = null; val a81: broadcastCustomCommand = null; val a82: sendCustomCommand = null; val a83: getPid = null; val a84: mediaSession = null; val a85: android = null; val a86: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "isConnected", "null", "val", "null", "val", "null", "val", "setTitle", "null", "val", "getTitle", "null", "val", "setDescription", "null", "val", "getDescription", "null", "val", "setFlags", "null", "val", "null", "val", "null", "val", "putString", "null", "val", "getString", "null", "val", "putLong", "null", "val", "getLong", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: mediaSession = null; val a1: android = null; val a2: androidx = null; val a3: getRoot = null; val a4: subscribe = null; val a5: unsubscribe = null; val a6: isConnected = null; val a7: connect = null; val a8: disconnect = null; val a9: setTitle = null; val a10: getTitle = null; val a11: setDescription = null; val a12: getDescription = null; val a13: setFlags = null; val a14: getExtras = null; val a15: setExtras = null; val a16: putString = null; val a17: getString = null; val a18: putLong = null; val a19: getLong = null; val a20: build = null; val a21: play = null; val a22: pause = null; val a23: stop = null; val a24: prepare = null; val a25: MediaSessionCompatImpl = null; val a26: SessionTokenImpl = null; val a27: onSetPlaybackSpeed = null; val a28: ACTION_SET_PLAYBACK_SPEED = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: mediaSession = null; val a1: android = null; val a2: androidx = null; val a3: getRoot = null; val a4: subscribe = null; val a5: unsubscribe = null; val a6: isConnected = null; val a7: connect = null; val a8: disconnect = null; val a9: setTitle = null; val a10: getTitle = null; val a11: setDescription = null; val a12: getDescription = null; val a13: setFlags = null; val a14: getExtras = null; val a15: setExtras = null; val a16: putString = null; val a17: getString = null; val a18: putLong = null; val a19: getLong = null; val a20: build = null; val a21: play = null; val a22: pause = null; val a23: stop = null; val a24: prepare = null; val a25: MediaSessionCompatImpl = null; val a26: SessionTokenImpl = null; val a27: onSetPlaybackSpeed = null; val a28: ACTION_SET_PLAYBACK_SPEED = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun mediadeep441JsSwiftGroovyObjc() {
        // v0.1.441 mediadeep audit: JS onSkipToQueueItem stays plain and MediaSession and window dye as before, Swift MPNowPlayingInfoCenter dyes as before, Groovy onSkipToQueueItem dyes, ObjC MPNowPlayingInfoCenter dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "MediaSession", "const", "window", "const", "navigator", "const", "mediaSession", "const", "true"),
            keywords("const a0 = onSkipToQueueItem; const a1 = MediaSession; const a2 = window; const a3 = navigator; const a4 = mediaSession; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = onSkipToQueueItem; const a1 = MediaSession; const a2 = window; const a3 = navigator; const a4 = mediaSession; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "MediaSession", "const", "window", "const", "navigator", "const", "mediaSession", "const", "true"),
            keywords("const a0 = onSkipToQueueItem; const a1 = MediaSession; const a2 = window; const a3 = navigator; const a4 = mediaSession; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = onSkipToQueueItem; const a1 = MediaSession; const a2 = window; const a3 = navigator; const a4 = mediaSession; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "MediaSession", "let", "window", "let", "navigator", "let", "mediaSession", "const", "boolean", "true"),
            keywords("let a0: onSkipToQueueItem = x; let a1: MediaSession = x; let a2: window = x; let a3: navigator = x; let a4: mediaSession = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: onSkipToQueueItem = x; let a1: MediaSession = x; let a2: window = x; let a3: navigator = x; let a4: mediaSession = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "MediaSession", "let", "window", "let", "navigator", "let", "mediaSession", "const", "boolean", "true"),
            keywords("let a0: onSkipToQueueItem = x; let a1: MediaSession = x; let a2: window = x; let a3: navigator = x; let a4: mediaSession = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: onSkipToQueueItem = x; let a1: MediaSession = x; let a2: window = x; let a3: navigator = x; let a4: mediaSession = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "MPNowPlayingInfoCenter", "var", "MPRemoteCommandCenter", "var", "var", "var", "let", "true"),
            keywords("var a0: MPNowPlayingInfoCenter = x; var a1: MPRemoteCommandCenter = x; var a2: onSkipToQueueItem = x; var a3: foundation = x; var a4: mediaSession = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MPNowPlayingInfoCenter = x; var a1: MPRemoteCommandCenter = x; var a2: onSkipToQueueItem = x; var a3: foundation = x; var a4: mediaSession = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "MPNowPlayingInfoCenter", "var", "MPRemoteCommandCenter", "var", "var", "var", "let", "true"),
            keywords("var a0: MPNowPlayingInfoCenter = x; var a1: MPRemoteCommandCenter = x; var a2: onSkipToQueueItem = x; var a3: foundation = x; var a4: mediaSession = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MPNowPlayingInfoCenter = x; var a1: MPRemoteCommandCenter = x; var a2: onSkipToQueueItem = x; var a3: foundation = x; var a4: mediaSession = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("MediaSession", "null", "MediaController", "null", "PlaybackState", "null", "MediaMetadata", "null", "setCallback", "null", "getTransportControls", "null", "SearchCallback", "null", "getErrorCode", "null", "setSubtitle", "null", "getSubtitle", "null", "getUid", "null", "MediaLibraryService", "null", "onSkipToQueueItem", "null", "onSessionEvent", "null", "getSessionActivity", "null", "getCurrentControllerInfo", "null", "isTrustedForMediaControl", "null", "OnActiveSessionsChangedListener", "null", "ConnectionCallback", "null", "SubscriptionCallback", "null", "ItemCallback", "null", "onConnected", "null", "onConnectionSuspended", "null", "onConnectionFailed", "null", "onChildrenLoaded", "null", "onItemLoaded", "null", "onSearchResultLoaded", "null", "onGetRoot", "null", "onLoadChildren", "null", "onLoadItem", "null", "notifyChildrenChanged", "null", "getCurrentBrowserInfo", "null", "detach", "null", "sendResult", "null", "sendError", "null", "addCustomAction", "null", "setActiveQueueItemId", "null", "getBufferedPosition", "null", "PLAYBACK_POSITION_UNKNOWN", "null", "ERROR_CODE_NOT_SUPPORTED", "null", "ERROR_CODE_UNKNOWN_ERROR", "null", "ERROR_CODE_APP_ERROR", "null", "ERROR_CODE_AUTHENTICATION_EXPIRED", "null", "ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED", "null", "ERROR_CODE_CONCURRENT_STREAM_LIMIT", "null", "ERROR_CODE_PARENTAL_CONTROL_RESTRICTED", "null", "ERROR_CODE_NOT_AVAILABLE_IN_REGION", "null", "ERROR_CODE_SKIP_LIMIT_REACHED", "null", "ERROR_CODE_ACTION_ABORTED", "null", "ERROR_CODE_END_OF_QUEUE", "null", "putText", "null", "containsKey", "null", "keySet", "null", "METADATA_KEY_DISPLAY_ICON_URI", "null", "METADATA_KEY_BROWSABLE", "null", "METADATA_KEY_PLAYABLE", "null", "newHeartRating", "null", "newThumbRating", "null", "newStarRating", "null", "newPercentageRating", "null", "newUnratedRating", "null", "getQueueId", "null", "CustomAction", "null", "onGetSession", "null", "onGetLibraryRoot", "null", "onGetSearchResult", "null", "onSubscribe", "null", "onUnsubscribe", "null", "onAddMediaItems", "null", "LibraryParams", "null", "SessionError", "null", "onDisconnected", "null", "onPostConnect", "null", "getConnectedControllers", "null", "setCustomLayout", "null", "setMediaButtonPreferences", "null", "onSetCustomLayout", "null", "onCustomCommand", "null", "getSessionExtras", "null", "setSessionExtras", "null", "updateSessionExtras", "null", "broadcastCustomCommand", "null", "sendCustomCommand", "null", "getPid", "null", "null", "null", "null", "def", "true"),
            keywords("MediaSession a0 = null; MediaController a1 = null; PlaybackState a2 = null; MediaMetadata a3 = null; setCallback a4 = null; getTransportControls a5 = null; SearchCallback a6 = null; getErrorCode a7 = null; setSubtitle a8 = null; getSubtitle a9 = null; getUid a10 = null; MediaLibraryService a11 = null; onSkipToQueueItem a12 = null; onSessionEvent a13 = null; getSessionActivity a14 = null; getCurrentControllerInfo a15 = null; isTrustedForMediaControl a16 = null; OnActiveSessionsChangedListener a17 = null; ConnectionCallback a18 = null; SubscriptionCallback a19 = null; ItemCallback a20 = null; onConnected a21 = null; onConnectionSuspended a22 = null; onConnectionFailed a23 = null; onChildrenLoaded a24 = null; onItemLoaded a25 = null; onSearchResultLoaded a26 = null; onGetRoot a27 = null; onLoadChildren a28 = null; onLoadItem a29 = null; notifyChildrenChanged a30 = null; getCurrentBrowserInfo a31 = null; detach a32 = null; sendResult a33 = null; sendError a34 = null; addCustomAction a35 = null; setActiveQueueItemId a36 = null; getBufferedPosition a37 = null; PLAYBACK_POSITION_UNKNOWN a38 = null; ERROR_CODE_NOT_SUPPORTED a39 = null; ERROR_CODE_UNKNOWN_ERROR a40 = null; ERROR_CODE_APP_ERROR a41 = null; ERROR_CODE_AUTHENTICATION_EXPIRED a42 = null; ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED a43 = null; ERROR_CODE_CONCURRENT_STREAM_LIMIT a44 = null; ERROR_CODE_PARENTAL_CONTROL_RESTRICTED a45 = null; ERROR_CODE_NOT_AVAILABLE_IN_REGION a46 = null; ERROR_CODE_SKIP_LIMIT_REACHED a47 = null; ERROR_CODE_ACTION_ABORTED a48 = null; ERROR_CODE_END_OF_QUEUE a49 = null; putText a50 = null; containsKey a51 = null; keySet a52 = null; METADATA_KEY_DISPLAY_ICON_URI a53 = null; METADATA_KEY_BROWSABLE a54 = null; METADATA_KEY_PLAYABLE a55 = null; newHeartRating a56 = null; newThumbRating a57 = null; newStarRating a58 = null; newPercentageRating a59 = null; newUnratedRating a60 = null; getQueueId a61 = null; CustomAction a62 = null; onGetSession a63 = null; onGetLibraryRoot a64 = null; onGetSearchResult a65 = null; onSubscribe a66 = null; onUnsubscribe a67 = null; onAddMediaItems a68 = null; LibraryParams a69 = null; SessionError a70 = null; onDisconnected a71 = null; onPostConnect a72 = null; getConnectedControllers a73 = null; setCustomLayout a74 = null; setMediaButtonPreferences a75 = null; onSetCustomLayout a76 = null; onCustomCommand a77 = null; getSessionExtras a78 = null; setSessionExtras a79 = null; updateSessionExtras a80 = null; broadcastCustomCommand a81 = null; sendCustomCommand a82 = null; getPid a83 = null; mediaSession a84 = null; android a85 = null; androidx a86 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaSession a0 = null; MediaController a1 = null; PlaybackState a2 = null; MediaMetadata a3 = null; setCallback a4 = null; getTransportControls a5 = null; SearchCallback a6 = null; getErrorCode a7 = null; setSubtitle a8 = null; getSubtitle a9 = null; getUid a10 = null; MediaLibraryService a11 = null; onSkipToQueueItem a12 = null; onSessionEvent a13 = null; getSessionActivity a14 = null; getCurrentControllerInfo a15 = null; isTrustedForMediaControl a16 = null; OnActiveSessionsChangedListener a17 = null; ConnectionCallback a18 = null; SubscriptionCallback a19 = null; ItemCallback a20 = null; onConnected a21 = null; onConnectionSuspended a22 = null; onConnectionFailed a23 = null; onChildrenLoaded a24 = null; onItemLoaded a25 = null; onSearchResultLoaded a26 = null; onGetRoot a27 = null; onLoadChildren a28 = null; onLoadItem a29 = null; notifyChildrenChanged a30 = null; getCurrentBrowserInfo a31 = null; detach a32 = null; sendResult a33 = null; sendError a34 = null; addCustomAction a35 = null; setActiveQueueItemId a36 = null; getBufferedPosition a37 = null; PLAYBACK_POSITION_UNKNOWN a38 = null; ERROR_CODE_NOT_SUPPORTED a39 = null; ERROR_CODE_UNKNOWN_ERROR a40 = null; ERROR_CODE_APP_ERROR a41 = null; ERROR_CODE_AUTHENTICATION_EXPIRED a42 = null; ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED a43 = null; ERROR_CODE_CONCURRENT_STREAM_LIMIT a44 = null; ERROR_CODE_PARENTAL_CONTROL_RESTRICTED a45 = null; ERROR_CODE_NOT_AVAILABLE_IN_REGION a46 = null; ERROR_CODE_SKIP_LIMIT_REACHED a47 = null; ERROR_CODE_ACTION_ABORTED a48 = null; ERROR_CODE_END_OF_QUEUE a49 = null; putText a50 = null; containsKey a51 = null; keySet a52 = null; METADATA_KEY_DISPLAY_ICON_URI a53 = null; METADATA_KEY_BROWSABLE a54 = null; METADATA_KEY_PLAYABLE a55 = null; newHeartRating a56 = null; newThumbRating a57 = null; newStarRating a58 = null; newPercentageRating a59 = null; newUnratedRating a60 = null; getQueueId a61 = null; CustomAction a62 = null; onGetSession a63 = null; onGetLibraryRoot a64 = null; onGetSearchResult a65 = null; onSubscribe a66 = null; onUnsubscribe a67 = null; onAddMediaItems a68 = null; LibraryParams a69 = null; SessionError a70 = null; onDisconnected a71 = null; onPostConnect a72 = null; getConnectedControllers a73 = null; setCustomLayout a74 = null; setMediaButtonPreferences a75 = null; onSetCustomLayout a76 = null; onCustomCommand a77 = null; getSessionExtras a78 = null; setSessionExtras a79 = null; updateSessionExtras a80 = null; broadcastCustomCommand a81 = null; sendCustomCommand a82 = null; getPid a83 = null; mediaSession a84 = null; android a85 = null; androidx a86 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "isConnected", "null", "null", "null", "setTitle", "null", "getTitle", "null", "setDescription", "null", "getDescription", "null", "setFlags", "null", "null", "null", "putString", "null", "getString", "null", "putLong", "null", "getLong", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("mediaSession a0 = null; android a1 = null; androidx a2 = null; getRoot a3 = null; subscribe a4 = null; unsubscribe a5 = null; isConnected a6 = null; connect a7 = null; disconnect a8 = null; setTitle a9 = null; getTitle a10 = null; setDescription a11 = null; getDescription a12 = null; setFlags a13 = null; getExtras a14 = null; setExtras a15 = null; putString a16 = null; getString a17 = null; putLong a18 = null; getLong a19 = null; build a20 = null; play a21 = null; pause a22 = null; stop a23 = null; prepare a24 = null; MediaSessionCompatImpl a25 = null; SessionTokenImpl a26 = null; onSetPlaybackSpeed a27 = null; ACTION_SET_PLAYBACK_SPEED a28 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("mediaSession a0 = null; android a1 = null; androidx a2 = null; getRoot a3 = null; subscribe a4 = null; unsubscribe a5 = null; isConnected a6 = null; connect a7 = null; disconnect a8 = null; setTitle a9 = null; getTitle a10 = null; setDescription a11 = null; getDescription a12 = null; setFlags a13 = null; getExtras a14 = null; setExtras a15 = null; putString a16 = null; getString a17 = null; putLong a18 = null; getLong a19 = null; build a20 = null; play a21 = null; pause a22 = null; stop a23 = null; prepare a24 = null; MediaSessionCompatImpl a25 = null; SessionTokenImpl a26 = null; onSetPlaybackSpeed a27 = null; ACTION_SET_PLAYBACK_SPEED a28 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("MPNowPlayingInfoCenter", "nil", "MPRemoteCommandCenter", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("MPNowPlayingInfoCenter *a0 = nil; MPRemoteCommandCenter *a1 = nil; onSkipToQueueItem *a2 = nil; foundation *a3 = nil; mediaSession *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("MPNowPlayingInfoCenter *a0 = nil; MPRemoteCommandCenter *a1 = nil; onSkipToQueueItem *a2 = nil; foundation *a3 = nil; mediaSession *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("MPNowPlayingInfoCenter", "nil", "MPRemoteCommandCenter", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("MPNowPlayingInfoCenter *a0 = nil; MPRemoteCommandCenter *a1 = nil; onSkipToQueueItem *a2 = nil; foundation *a3 = nil; mediaSession *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("MPNowPlayingInfoCenter *a0 = nil; MPRemoteCommandCenter *a1 = nil; onSkipToQueueItem *a2 = nil; foundation *a3 = nil; mediaSession *a4 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun mediadeep441DartCsHtmlPythonConfirm() {
        // v0.1.441 mediadeep audit: Dart AudioSession dyes as before and onSkipToQueueItem stays plain, C# MediaPlayer dyes as before; HTML data-media dyes as before, Python onSkipToQueueItem stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "AudioSession", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: AudioSession = x; var a1: MediaSession = x; var a2: onSkipToQueueItem = x; var a3: flutter = x; var a4: dart = x; var a5: mediaSession = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AudioSession = x; var a1: MediaSession = x; var a2: onSkipToQueueItem = x; var a3: flutter = x; var a4: dart = x; var a5: mediaSession = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "AudioSession", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: AudioSession = x; var a1: MediaSession = x; var a2: onSkipToQueueItem = x; var a3: flutter = x; var a4: dart = x; var a5: mediaSession = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AudioSession = x; var a1: MediaSession = x; var a2: onSkipToQueueItem = x; var a3: flutter = x; var a4: dart = x; var a5: mediaSession = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("MediaPlayer", "null", "SystemMediaTransportControls", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("MediaPlayer a0 = null; SystemMediaTransportControls a1 = null; onSkipToQueueItem a2 = null; windows a3 = null; system a4 = null; mediaSession a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaPlayer a0 = null; SystemMediaTransportControls a1 = null; onSkipToQueueItem a2 = null; windows a3 = null; system a4 = null; mediaSession a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("MediaPlayer", "null", "SystemMediaTransportControls", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("MediaPlayer a0 = null; SystemMediaTransportControls a1 = null; onSkipToQueueItem a2 = null; windows a3 = null; system a4 = null; mediaSession a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaPlayer a0 = null; SystemMediaTransportControls a1 = null; onSkipToQueueItem a2 = null; windows a3 = null; system a4 = null; mediaSession a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-media", "media", "</div", "<script", "</script"),
            keywords("<div data-media=\"secret\" media=\"x\"></div><script>const a = media;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-media=\"secret\" media=\"x\"></div><script>const a = media;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-media", "media", "</div", "<script", "</script"),
            keywords("<div data-media=\"secret\" media=\"x\"></div><script>const a = media;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-media=\"secret\" media=\"x\"></div><script>const a = media;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = onSkipToQueueItem\nb = mediaSession\nc = mediaSession\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = onSkipToQueueItem\nb = mediaSession\nc = mediaSession\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = onSkipToQueueItem\nb = mediaSession\nc = mediaSession\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = onSkipToQueueItem\nb = mediaSession\nc = mediaSession\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: MediaDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: MediaDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 441\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 441\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 441\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 441\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = MediaDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MediaDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 441; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 441; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 441\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 441\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 441\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 441\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 441; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 441; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 441; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 441; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: MediaDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: MediaDeepScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 441\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 441\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 441\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 441\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = MediaDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MediaDeepScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 441; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 441; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 441\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 441\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 441\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 441\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 441; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 441; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 441; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 441; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("MediaDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaDeepScreen true", SyntaxLanguage.PLAIN)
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
            keywords("MediaDeepScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaDeepScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
