package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguagePlayGamesTest: playgames audit tests
 * in v0.1.426 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguagePlayGamesTest {

    @Test
    fun playgames426KotlinJavaScala() {
        // v0.1.426 playgames audit: Kotlin PlayGames and AchievementsClient, Java LeaderboardsClient, Scala PlayGames, SnapshotMetadata dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "signIn", "val", "increment", "val", "open", "val", "writeBytes", "val", "SnapshotMetadata", "val", "Player", "val", "PlayerBuffer", "val", "Event", "val", "PlayGames", "val", "PlayGamesSdk", "val", "GamesSignInClient", "val", "isAuthenticated", "val", "requestServerSideAccess", "val", "getGamesSignInClient", "val", "getAchievementsClient", "val", "getLeaderboardsClient", "val", "getSnapshotsClient", "val", "getPlayersClient", "val", "getEventsClient", "val", "getVideosClient", "val", "getRecallClient", "val", "AchievementsClient", "val", "unlock", "val", "unlockImmediate", "val", "incrementImmediate", "val", "reveal", "val", "revealImmediate", "val", "setSteps", "val", "setStepsImmediate", "val", "getAchievementsIntent", "val", "loadAchievements", "val", "Achievement", "val", "AchievementBuffer", "val", "STATE_UNLOCKED", "val", "STATE_HIDDEN", "val", "STATE_REVEALED", "val", "TYPE_INCREMENTAL", "val", "TYPE_STANDARD", "val", "LeaderboardsClient", "val", "submitScore", "val", "submitScoreImmediate", "val", "getLeaderboardIntent", "val", "getAllLeaderboardsIntent", "val", "loadCurrentPlayerLeaderboardScore", "val", "loadTopScores", "val", "loadPlayerCenteredScores", "val", "Leaderboard", "val", "LeaderboardScore", "val", "LeaderboardVariant", "val", "TIME_SPAN_DAILY", "val", "TIME_SPAN_WEEKLY", "val", "TIME_SPAN_ALL_TIME", "val", "COLLECTION_PUBLIC", "val", "COLLECTION_SOCIAL", "val", "SnapshotsClient", "val", "commitAndClose", "val", "discardAndClose", "val", "getSelectSnapshotIntent", "val", "Snapshot", "val", "SnapshotMetadataChange", "val", "SnapshotContents", "val", "readFully", "val", "STATUS_SNAPSHOT_CONFLICT", "val", "STATUS_SNAPSHOT_FOLDER_UNAVAILABLE", "val", "STATUS_SNAPSHOT_NOT_FOUND", "val", "PlayersClient", "val", "getCurrentPlayer", "val", "loadFriends", "val", "EventsClient", "val", "incrementEvent", "val", "loadEvents", "val", "VideosClient", "val", "getCaptureState", "val", "isCaptureAvailable", "val", "RecallClient", "val", "requestRecallAccess", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: signIn = x; val a1: increment = x; val a2: open = x; val a3: writeBytes = x; val a4: SnapshotMetadata = x; val a5: Player = x; val a6: PlayerBuffer = x; val a7: Event = x; val a8: PlayGames = x; val a9: PlayGamesSdk = x; val a10: GamesSignInClient = x; val a11: isAuthenticated = x; val a12: requestServerSideAccess = x; val a13: getGamesSignInClient = x; val a14: getAchievementsClient = x; val a15: getLeaderboardsClient = x; val a16: getSnapshotsClient = x; val a17: getPlayersClient = x; val a18: getEventsClient = x; val a19: getVideosClient = x; val a20: getRecallClient = x; val a21: AchievementsClient = x; val a22: unlock = x; val a23: unlockImmediate = x; val a24: incrementImmediate = x; val a25: reveal = x; val a26: revealImmediate = x; val a27: setSteps = x; val a28: setStepsImmediate = x; val a29: getAchievementsIntent = x; val a30: loadAchievements = x; val a31: Achievement = x; val a32: AchievementBuffer = x; val a33: STATE_UNLOCKED = x; val a34: STATE_HIDDEN = x; val a35: STATE_REVEALED = x; val a36: TYPE_INCREMENTAL = x; val a37: TYPE_STANDARD = x; val a38: LeaderboardsClient = x; val a39: submitScore = x; val a40: submitScoreImmediate = x; val a41: getLeaderboardIntent = x; val a42: getAllLeaderboardsIntent = x; val a43: loadCurrentPlayerLeaderboardScore = x; val a44: loadTopScores = x; val a45: loadPlayerCenteredScores = x; val a46: Leaderboard = x; val a47: LeaderboardScore = x; val a48: LeaderboardVariant = x; val a49: TIME_SPAN_DAILY = x; val a50: TIME_SPAN_WEEKLY = x; val a51: TIME_SPAN_ALL_TIME = x; val a52: COLLECTION_PUBLIC = x; val a53: COLLECTION_SOCIAL = x; val a54: SnapshotsClient = x; val a55: commitAndClose = x; val a56: discardAndClose = x; val a57: getSelectSnapshotIntent = x; val a58: Snapshot = x; val a59: SnapshotMetadataChange = x; val a60: SnapshotContents = x; val a61: readFully = x; val a62: STATUS_SNAPSHOT_CONFLICT = x; val a63: STATUS_SNAPSHOT_FOLDER_UNAVAILABLE = x; val a64: STATUS_SNAPSHOT_NOT_FOUND = x; val a65: PlayersClient = x; val a66: getCurrentPlayer = x; val a67: loadFriends = x; val a68: EventsClient = x; val a69: incrementEvent = x; val a70: loadEvents = x; val a71: VideosClient = x; val a72: getCaptureState = x; val a73: isCaptureAvailable = x; val a74: RecallClient = x; val a75: requestRecallAccess = x; val a76: game = x; val a77: score = x; val a78: player = x; val a79: event = x; val a80: android = x; val a81: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: signIn = x; val a1: increment = x; val a2: open = x; val a3: writeBytes = x; val a4: SnapshotMetadata = x; val a5: Player = x; val a6: PlayerBuffer = x; val a7: Event = x; val a8: PlayGames = x; val a9: PlayGamesSdk = x; val a10: GamesSignInClient = x; val a11: isAuthenticated = x; val a12: requestServerSideAccess = x; val a13: getGamesSignInClient = x; val a14: getAchievementsClient = x; val a15: getLeaderboardsClient = x; val a16: getSnapshotsClient = x; val a17: getPlayersClient = x; val a18: getEventsClient = x; val a19: getVideosClient = x; val a20: getRecallClient = x; val a21: AchievementsClient = x; val a22: unlock = x; val a23: unlockImmediate = x; val a24: incrementImmediate = x; val a25: reveal = x; val a26: revealImmediate = x; val a27: setSteps = x; val a28: setStepsImmediate = x; val a29: getAchievementsIntent = x; val a30: loadAchievements = x; val a31: Achievement = x; val a32: AchievementBuffer = x; val a33: STATE_UNLOCKED = x; val a34: STATE_HIDDEN = x; val a35: STATE_REVEALED = x; val a36: TYPE_INCREMENTAL = x; val a37: TYPE_STANDARD = x; val a38: LeaderboardsClient = x; val a39: submitScore = x; val a40: submitScoreImmediate = x; val a41: getLeaderboardIntent = x; val a42: getAllLeaderboardsIntent = x; val a43: loadCurrentPlayerLeaderboardScore = x; val a44: loadTopScores = x; val a45: loadPlayerCenteredScores = x; val a46: Leaderboard = x; val a47: LeaderboardScore = x; val a48: LeaderboardVariant = x; val a49: TIME_SPAN_DAILY = x; val a50: TIME_SPAN_WEEKLY = x; val a51: TIME_SPAN_ALL_TIME = x; val a52: COLLECTION_PUBLIC = x; val a53: COLLECTION_SOCIAL = x; val a54: SnapshotsClient = x; val a55: commitAndClose = x; val a56: discardAndClose = x; val a57: getSelectSnapshotIntent = x; val a58: Snapshot = x; val a59: SnapshotMetadataChange = x; val a60: SnapshotContents = x; val a61: readFully = x; val a62: STATUS_SNAPSHOT_CONFLICT = x; val a63: STATUS_SNAPSHOT_FOLDER_UNAVAILABLE = x; val a64: STATUS_SNAPSHOT_NOT_FOUND = x; val a65: PlayersClient = x; val a66: getCurrentPlayer = x; val a67: loadFriends = x; val a68: EventsClient = x; val a69: incrementEvent = x; val a70: loadEvents = x; val a71: VideosClient = x; val a72: getCaptureState = x; val a73: isCaptureAvailable = x; val a74: RecallClient = x; val a75: requestRecallAccess = x; val a76: game = x; val a77: score = x; val a78: player = x; val a79: event = x; val a80: android = x; val a81: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "open", "val", "unlock", "val", "signIn", "val", "val", "val", "val", "STATUS_OK", "val", "val", "val", "val", "getScore", "val", "val", "getDisplayName", "val", "val", "val", "true"),
            keywords("val a0: playGames = x; val a1: achievements = x; val a2: leaderboards = x; val a3: snapshots = x; val a4: players = x; val a5: events = x; val a6: recall = x; val a7: gameCenter = x; val a8: GameCenter = x; val a9: GKLocalPlayer = x; val a10: GKAchievement = x; val a11: GKLeaderboard = x; val a12: GKScore = x; val a13: GKPlayer = x; val a14: GKAccessPoint = x; val a15: game = x; val a16: score = x; val a17: player = x; val a18: event = x; val a19: open = x; val a20: unlock = x; val a21: signIn = x; val a22: achievement = x; val a23: leaderboard = x; val a24: snapshot = x; val a25: STATUS_OK = x; val a26: SIGN_IN_REQUIRED = x; val a27: getName = x; val a28: getId = x; val a29: getScore = x; val a30: getRank = x; val a31: getDisplayName = x; val a32: isFriend = x; val a33: loadMoreScores = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: playGames = x; val a1: achievements = x; val a2: leaderboards = x; val a3: snapshots = x; val a4: players = x; val a5: events = x; val a6: recall = x; val a7: gameCenter = x; val a8: GameCenter = x; val a9: GKLocalPlayer = x; val a10: GKAchievement = x; val a11: GKLeaderboard = x; val a12: GKScore = x; val a13: GKPlayer = x; val a14: GKAccessPoint = x; val a15: game = x; val a16: score = x; val a17: player = x; val a18: event = x; val a19: open = x; val a20: unlock = x; val a21: signIn = x; val a22: achievement = x; val a23: leaderboard = x; val a24: snapshot = x; val a25: STATUS_OK = x; val a26: SIGN_IN_REQUIRED = x; val a27: getName = x; val a28: getId = x; val a29: getScore = x; val a30: getRank = x; val a31: getDisplayName = x; val a32: isFriend = x; val a33: loadMoreScores = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("signIn", "null", "increment", "null", "null", "writeBytes", "null", "SnapshotMetadata", "null", "Player", "null", "PlayerBuffer", "null", "Event", "null", "PlayGames", "null", "PlayGamesSdk", "null", "GamesSignInClient", "null", "isAuthenticated", "null", "requestServerSideAccess", "null", "getGamesSignInClient", "null", "getAchievementsClient", "null", "getLeaderboardsClient", "null", "getSnapshotsClient", "null", "getPlayersClient", "null", "getEventsClient", "null", "getVideosClient", "null", "getRecallClient", "null", "AchievementsClient", "null", "unlock", "null", "unlockImmediate", "null", "incrementImmediate", "null", "reveal", "null", "revealImmediate", "null", "setSteps", "null", "setStepsImmediate", "null", "getAchievementsIntent", "null", "loadAchievements", "null", "Achievement", "null", "AchievementBuffer", "null", "STATE_UNLOCKED", "null", "STATE_HIDDEN", "null", "STATE_REVEALED", "null", "TYPE_INCREMENTAL", "null", "TYPE_STANDARD", "null", "LeaderboardsClient", "null", "submitScore", "null", "submitScoreImmediate", "null", "getLeaderboardIntent", "null", "getAllLeaderboardsIntent", "null", "loadCurrentPlayerLeaderboardScore", "null", "loadTopScores", "null", "loadPlayerCenteredScores", "null", "Leaderboard", "null", "LeaderboardScore", "null", "LeaderboardVariant", "null", "TIME_SPAN_DAILY", "null", "TIME_SPAN_WEEKLY", "null", "TIME_SPAN_ALL_TIME", "null", "COLLECTION_PUBLIC", "null", "COLLECTION_SOCIAL", "null", "SnapshotsClient", "null", "commitAndClose", "null", "discardAndClose", "null", "getSelectSnapshotIntent", "null", "Snapshot", "null", "SnapshotMetadataChange", "null", "SnapshotContents", "null", "readFully", "null", "STATUS_SNAPSHOT_CONFLICT", "null", "STATUS_SNAPSHOT_FOLDER_UNAVAILABLE", "null", "STATUS_SNAPSHOT_NOT_FOUND", "null", "PlayersClient", "null", "getCurrentPlayer", "null", "loadFriends", "null", "EventsClient", "null", "incrementEvent", "null", "loadEvents", "null", "VideosClient", "null", "getCaptureState", "null", "isCaptureAvailable", "null", "RecallClient", "null", "requestRecallAccess", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("signIn a0 = null; increment a1 = null; open a2 = null; writeBytes a3 = null; SnapshotMetadata a4 = null; Player a5 = null; PlayerBuffer a6 = null; Event a7 = null; PlayGames a8 = null; PlayGamesSdk a9 = null; GamesSignInClient a10 = null; isAuthenticated a11 = null; requestServerSideAccess a12 = null; getGamesSignInClient a13 = null; getAchievementsClient a14 = null; getLeaderboardsClient a15 = null; getSnapshotsClient a16 = null; getPlayersClient a17 = null; getEventsClient a18 = null; getVideosClient a19 = null; getRecallClient a20 = null; AchievementsClient a21 = null; unlock a22 = null; unlockImmediate a23 = null; incrementImmediate a24 = null; reveal a25 = null; revealImmediate a26 = null; setSteps a27 = null; setStepsImmediate a28 = null; getAchievementsIntent a29 = null; loadAchievements a30 = null; Achievement a31 = null; AchievementBuffer a32 = null; STATE_UNLOCKED a33 = null; STATE_HIDDEN a34 = null; STATE_REVEALED a35 = null; TYPE_INCREMENTAL a36 = null; TYPE_STANDARD a37 = null; LeaderboardsClient a38 = null; submitScore a39 = null; submitScoreImmediate a40 = null; getLeaderboardIntent a41 = null; getAllLeaderboardsIntent a42 = null; loadCurrentPlayerLeaderboardScore a43 = null; loadTopScores a44 = null; loadPlayerCenteredScores a45 = null; Leaderboard a46 = null; LeaderboardScore a47 = null; LeaderboardVariant a48 = null; TIME_SPAN_DAILY a49 = null; TIME_SPAN_WEEKLY a50 = null; TIME_SPAN_ALL_TIME a51 = null; COLLECTION_PUBLIC a52 = null; COLLECTION_SOCIAL a53 = null; SnapshotsClient a54 = null; commitAndClose a55 = null; discardAndClose a56 = null; getSelectSnapshotIntent a57 = null; Snapshot a58 = null; SnapshotMetadataChange a59 = null; SnapshotContents a60 = null; readFully a61 = null; STATUS_SNAPSHOT_CONFLICT a62 = null; STATUS_SNAPSHOT_FOLDER_UNAVAILABLE a63 = null; STATUS_SNAPSHOT_NOT_FOUND a64 = null; PlayersClient a65 = null; getCurrentPlayer a66 = null; loadFriends a67 = null; EventsClient a68 = null; incrementEvent a69 = null; loadEvents a70 = null; VideosClient a71 = null; getCaptureState a72 = null; isCaptureAvailable a73 = null; RecallClient a74 = null; requestRecallAccess a75 = null; game a76 = null; score a77 = null; player a78 = null; event a79 = null; android a80 = null; androidx a81 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("signIn a0 = null; increment a1 = null; open a2 = null; writeBytes a3 = null; SnapshotMetadata a4 = null; Player a5 = null; PlayerBuffer a6 = null; Event a7 = null; PlayGames a8 = null; PlayGamesSdk a9 = null; GamesSignInClient a10 = null; isAuthenticated a11 = null; requestServerSideAccess a12 = null; getGamesSignInClient a13 = null; getAchievementsClient a14 = null; getLeaderboardsClient a15 = null; getSnapshotsClient a16 = null; getPlayersClient a17 = null; getEventsClient a18 = null; getVideosClient a19 = null; getRecallClient a20 = null; AchievementsClient a21 = null; unlock a22 = null; unlockImmediate a23 = null; incrementImmediate a24 = null; reveal a25 = null; revealImmediate a26 = null; setSteps a27 = null; setStepsImmediate a28 = null; getAchievementsIntent a29 = null; loadAchievements a30 = null; Achievement a31 = null; AchievementBuffer a32 = null; STATE_UNLOCKED a33 = null; STATE_HIDDEN a34 = null; STATE_REVEALED a35 = null; TYPE_INCREMENTAL a36 = null; TYPE_STANDARD a37 = null; LeaderboardsClient a38 = null; submitScore a39 = null; submitScoreImmediate a40 = null; getLeaderboardIntent a41 = null; getAllLeaderboardsIntent a42 = null; loadCurrentPlayerLeaderboardScore a43 = null; loadTopScores a44 = null; loadPlayerCenteredScores a45 = null; Leaderboard a46 = null; LeaderboardScore a47 = null; LeaderboardVariant a48 = null; TIME_SPAN_DAILY a49 = null; TIME_SPAN_WEEKLY a50 = null; TIME_SPAN_ALL_TIME a51 = null; COLLECTION_PUBLIC a52 = null; COLLECTION_SOCIAL a53 = null; SnapshotsClient a54 = null; commitAndClose a55 = null; discardAndClose a56 = null; getSelectSnapshotIntent a57 = null; Snapshot a58 = null; SnapshotMetadataChange a59 = null; SnapshotContents a60 = null; readFully a61 = null; STATUS_SNAPSHOT_CONFLICT a62 = null; STATUS_SNAPSHOT_FOLDER_UNAVAILABLE a63 = null; STATUS_SNAPSHOT_NOT_FOUND a64 = null; PlayersClient a65 = null; getCurrentPlayer a66 = null; loadFriends a67 = null; EventsClient a68 = null; incrementEvent a69 = null; loadEvents a70 = null; VideosClient a71 = null; getCaptureState a72 = null; isCaptureAvailable a73 = null; RecallClient a74 = null; requestRecallAccess a75 = null; game a76 = null; score a77 = null; player a78 = null; event a79 = null; android a80 = null; androidx a81 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "unlock", "null", "signIn", "null", "null", "null", "null", "STATUS_OK", "null", "null", "null", "null", "getScore", "null", "null", "getDisplayName", "null", "null", "null", "boolean", "true"),
            keywords("playGames a0 = null; achievements a1 = null; leaderboards a2 = null; snapshots a3 = null; players a4 = null; events a5 = null; recall a6 = null; gameCenter a7 = null; GameCenter a8 = null; GKLocalPlayer a9 = null; GKAchievement a10 = null; GKLeaderboard a11 = null; GKScore a12 = null; GKPlayer a13 = null; GKAccessPoint a14 = null; game a15 = null; score a16 = null; player a17 = null; event a18 = null; open a19 = null; unlock a20 = null; signIn a21 = null; achievement a22 = null; leaderboard a23 = null; snapshot a24 = null; STATUS_OK a25 = null; SIGN_IN_REQUIRED a26 = null; getName a27 = null; getId a28 = null; getScore a29 = null; getRank a30 = null; getDisplayName a31 = null; isFriend a32 = null; loadMoreScores a33 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("playGames a0 = null; achievements a1 = null; leaderboards a2 = null; snapshots a3 = null; players a4 = null; events a5 = null; recall a6 = null; gameCenter a7 = null; GameCenter a8 = null; GKLocalPlayer a9 = null; GKAchievement a10 = null; GKLeaderboard a11 = null; GKScore a12 = null; GKPlayer a13 = null; GKAccessPoint a14 = null; game a15 = null; score a16 = null; player a17 = null; event a18 = null; open a19 = null; unlock a20 = null; signIn a21 = null; achievement a22 = null; leaderboard a23 = null; snapshot a24 = null; STATUS_OK a25 = null; SIGN_IN_REQUIRED a26 = null; getName a27 = null; getId a28 = null; getScore a29 = null; getRank a30 = null; getDisplayName a31 = null; isFriend a32 = null; loadMoreScores a33 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "signIn", "null", "val", "increment", "null", "val", "null", "val", "writeBytes", "null", "val", "SnapshotMetadata", "null", "val", "Player", "null", "val", "PlayerBuffer", "null", "val", "Event", "null", "val", "PlayGames", "null", "val", "PlayGamesSdk", "null", "val", "GamesSignInClient", "null", "val", "isAuthenticated", "null", "val", "requestServerSideAccess", "null", "val", "getGamesSignInClient", "null", "val", "getAchievementsClient", "null", "val", "getLeaderboardsClient", "null", "val", "getSnapshotsClient", "null", "val", "getPlayersClient", "null", "val", "getEventsClient", "null", "val", "getVideosClient", "null", "val", "getRecallClient", "null", "val", "AchievementsClient", "null", "val", "unlock", "null", "val", "unlockImmediate", "null", "val", "incrementImmediate", "null", "val", "reveal", "null", "val", "revealImmediate", "null", "val", "setSteps", "null", "val", "setStepsImmediate", "null", "val", "getAchievementsIntent", "null", "val", "loadAchievements", "null", "val", "Achievement", "null", "val", "AchievementBuffer", "null", "val", "STATE_UNLOCKED", "null", "val", "STATE_HIDDEN", "null", "val", "STATE_REVEALED", "null", "val", "TYPE_INCREMENTAL", "null", "val", "TYPE_STANDARD", "null", "val", "LeaderboardsClient", "null", "val", "submitScore", "null", "val", "submitScoreImmediate", "null", "val", "getLeaderboardIntent", "null", "val", "getAllLeaderboardsIntent", "null", "val", "loadCurrentPlayerLeaderboardScore", "null", "val", "loadTopScores", "null", "val", "loadPlayerCenteredScores", "null", "val", "Leaderboard", "null", "val", "LeaderboardScore", "null", "val", "LeaderboardVariant", "null", "val", "TIME_SPAN_DAILY", "null", "val", "TIME_SPAN_WEEKLY", "null", "val", "TIME_SPAN_ALL_TIME", "null", "val", "COLLECTION_PUBLIC", "null", "val", "COLLECTION_SOCIAL", "null", "val", "SnapshotsClient", "null", "val", "commitAndClose", "null", "val", "discardAndClose", "null", "val", "getSelectSnapshotIntent", "null", "val", "Snapshot", "null", "val", "SnapshotMetadataChange", "null", "val", "SnapshotContents", "null", "val", "readFully", "null", "val", "STATUS_SNAPSHOT_CONFLICT", "null", "val", "STATUS_SNAPSHOT_FOLDER_UNAVAILABLE", "null", "val", "STATUS_SNAPSHOT_NOT_FOUND", "null", "val", "PlayersClient", "null", "val", "getCurrentPlayer", "null", "val", "loadFriends", "null", "val", "EventsClient", "null", "val", "incrementEvent", "null", "val", "loadEvents", "null", "val", "VideosClient", "null", "val", "getCaptureState", "null", "val", "isCaptureAvailable", "null", "val", "RecallClient", "null", "val", "requestRecallAccess", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: signIn = null; val a1: increment = null; val a2: open = null; val a3: writeBytes = null; val a4: SnapshotMetadata = null; val a5: Player = null; val a6: PlayerBuffer = null; val a7: Event = null; val a8: PlayGames = null; val a9: PlayGamesSdk = null; val a10: GamesSignInClient = null; val a11: isAuthenticated = null; val a12: requestServerSideAccess = null; val a13: getGamesSignInClient = null; val a14: getAchievementsClient = null; val a15: getLeaderboardsClient = null; val a16: getSnapshotsClient = null; val a17: getPlayersClient = null; val a18: getEventsClient = null; val a19: getVideosClient = null; val a20: getRecallClient = null; val a21: AchievementsClient = null; val a22: unlock = null; val a23: unlockImmediate = null; val a24: incrementImmediate = null; val a25: reveal = null; val a26: revealImmediate = null; val a27: setSteps = null; val a28: setStepsImmediate = null; val a29: getAchievementsIntent = null; val a30: loadAchievements = null; val a31: Achievement = null; val a32: AchievementBuffer = null; val a33: STATE_UNLOCKED = null; val a34: STATE_HIDDEN = null; val a35: STATE_REVEALED = null; val a36: TYPE_INCREMENTAL = null; val a37: TYPE_STANDARD = null; val a38: LeaderboardsClient = null; val a39: submitScore = null; val a40: submitScoreImmediate = null; val a41: getLeaderboardIntent = null; val a42: getAllLeaderboardsIntent = null; val a43: loadCurrentPlayerLeaderboardScore = null; val a44: loadTopScores = null; val a45: loadPlayerCenteredScores = null; val a46: Leaderboard = null; val a47: LeaderboardScore = null; val a48: LeaderboardVariant = null; val a49: TIME_SPAN_DAILY = null; val a50: TIME_SPAN_WEEKLY = null; val a51: TIME_SPAN_ALL_TIME = null; val a52: COLLECTION_PUBLIC = null; val a53: COLLECTION_SOCIAL = null; val a54: SnapshotsClient = null; val a55: commitAndClose = null; val a56: discardAndClose = null; val a57: getSelectSnapshotIntent = null; val a58: Snapshot = null; val a59: SnapshotMetadataChange = null; val a60: SnapshotContents = null; val a61: readFully = null; val a62: STATUS_SNAPSHOT_CONFLICT = null; val a63: STATUS_SNAPSHOT_FOLDER_UNAVAILABLE = null; val a64: STATUS_SNAPSHOT_NOT_FOUND = null; val a65: PlayersClient = null; val a66: getCurrentPlayer = null; val a67: loadFriends = null; val a68: EventsClient = null; val a69: incrementEvent = null; val a70: loadEvents = null; val a71: VideosClient = null; val a72: getCaptureState = null; val a73: isCaptureAvailable = null; val a74: RecallClient = null; val a75: requestRecallAccess = null; val a76: game = null; val a77: score = null; val a78: player = null; val a79: event = null; val a80: android = null; val a81: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: signIn = null; val a1: increment = null; val a2: open = null; val a3: writeBytes = null; val a4: SnapshotMetadata = null; val a5: Player = null; val a6: PlayerBuffer = null; val a7: Event = null; val a8: PlayGames = null; val a9: PlayGamesSdk = null; val a10: GamesSignInClient = null; val a11: isAuthenticated = null; val a12: requestServerSideAccess = null; val a13: getGamesSignInClient = null; val a14: getAchievementsClient = null; val a15: getLeaderboardsClient = null; val a16: getSnapshotsClient = null; val a17: getPlayersClient = null; val a18: getEventsClient = null; val a19: getVideosClient = null; val a20: getRecallClient = null; val a21: AchievementsClient = null; val a22: unlock = null; val a23: unlockImmediate = null; val a24: incrementImmediate = null; val a25: reveal = null; val a26: revealImmediate = null; val a27: setSteps = null; val a28: setStepsImmediate = null; val a29: getAchievementsIntent = null; val a30: loadAchievements = null; val a31: Achievement = null; val a32: AchievementBuffer = null; val a33: STATE_UNLOCKED = null; val a34: STATE_HIDDEN = null; val a35: STATE_REVEALED = null; val a36: TYPE_INCREMENTAL = null; val a37: TYPE_STANDARD = null; val a38: LeaderboardsClient = null; val a39: submitScore = null; val a40: submitScoreImmediate = null; val a41: getLeaderboardIntent = null; val a42: getAllLeaderboardsIntent = null; val a43: loadCurrentPlayerLeaderboardScore = null; val a44: loadTopScores = null; val a45: loadPlayerCenteredScores = null; val a46: Leaderboard = null; val a47: LeaderboardScore = null; val a48: LeaderboardVariant = null; val a49: TIME_SPAN_DAILY = null; val a50: TIME_SPAN_WEEKLY = null; val a51: TIME_SPAN_ALL_TIME = null; val a52: COLLECTION_PUBLIC = null; val a53: COLLECTION_SOCIAL = null; val a54: SnapshotsClient = null; val a55: commitAndClose = null; val a56: discardAndClose = null; val a57: getSelectSnapshotIntent = null; val a58: Snapshot = null; val a59: SnapshotMetadataChange = null; val a60: SnapshotContents = null; val a61: readFully = null; val a62: STATUS_SNAPSHOT_CONFLICT = null; val a63: STATUS_SNAPSHOT_FOLDER_UNAVAILABLE = null; val a64: STATUS_SNAPSHOT_NOT_FOUND = null; val a65: PlayersClient = null; val a66: getCurrentPlayer = null; val a67: loadFriends = null; val a68: EventsClient = null; val a69: incrementEvent = null; val a70: loadEvents = null; val a71: VideosClient = null; val a72: getCaptureState = null; val a73: isCaptureAvailable = null; val a74: RecallClient = null; val a75: requestRecallAccess = null; val a76: game = null; val a77: score = null; val a78: player = null; val a79: event = null; val a80: android = null; val a81: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "unlock", "null", "val", "signIn", "null", "val", "null", "val", "null", "val", "null", "val", "STATUS_OK", "null", "val", "null", "val", "null", "val", "null", "val", "getScore", "null", "val", "null", "val", "getDisplayName", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: playGames = null; val a1: achievements = null; val a2: leaderboards = null; val a3: snapshots = null; val a4: players = null; val a5: events = null; val a6: recall = null; val a7: gameCenter = null; val a8: GameCenter = null; val a9: GKLocalPlayer = null; val a10: GKAchievement = null; val a11: GKLeaderboard = null; val a12: GKScore = null; val a13: GKPlayer = null; val a14: GKAccessPoint = null; val a15: game = null; val a16: score = null; val a17: player = null; val a18: event = null; val a19: open = null; val a20: unlock = null; val a21: signIn = null; val a22: achievement = null; val a23: leaderboard = null; val a24: snapshot = null; val a25: STATUS_OK = null; val a26: SIGN_IN_REQUIRED = null; val a27: getName = null; val a28: getId = null; val a29: getScore = null; val a30: getRank = null; val a31: getDisplayName = null; val a32: isFriend = null; val a33: loadMoreScores = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: playGames = null; val a1: achievements = null; val a2: leaderboards = null; val a3: snapshots = null; val a4: players = null; val a5: events = null; val a6: recall = null; val a7: gameCenter = null; val a8: GameCenter = null; val a9: GKLocalPlayer = null; val a10: GKAchievement = null; val a11: GKLeaderboard = null; val a12: GKScore = null; val a13: GKPlayer = null; val a14: GKAccessPoint = null; val a15: game = null; val a16: score = null; val a17: player = null; val a18: event = null; val a19: open = null; val a20: unlock = null; val a21: signIn = null; val a22: achievement = null; val a23: leaderboard = null; val a24: snapshot = null; val a25: STATUS_OK = null; val a26: SIGN_IN_REQUIRED = null; val a27: getName = null; val a28: getId = null; val a29: getScore = null; val a30: getRank = null; val a31: getDisplayName = null; val a32: isFriend = null; val a33: loadMoreScores = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun playgames426JsSwiftGroovyObjc() {
        // v0.1.426 playgames audit: JS PlayGames stays plain and window dyes as before, Swift GKLocalPlayer stays plain, Groovy LeaderboardsClient dyes, ObjC GKLocalPlayer stays plain.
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
            keywords("const a0 = PlayGames; const a1 = window; const a2 = navigator; const a3 = game; const a4 = score; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PlayGames; const a1 = window; const a2 = navigator; const a3 = game; const a4 = score; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = PlayGames; const a1 = window; const a2 = navigator; const a3 = game; const a4 = score; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = PlayGames; const a1 = window; const a2 = navigator; const a3 = game; const a4 = score; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: PlayGames = x; let a1: window = x; let a2: navigator = x; let a3: game = x; let a4: score = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PlayGames = x; let a1: window = x; let a2: navigator = x; let a3: game = x; let a4: score = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: PlayGames = x; let a1: window = x; let a2: navigator = x; let a3: game = x; let a4: score = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: PlayGames = x; let a1: window = x; let a2: navigator = x; let a3: game = x; let a4: score = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: GameCenter = x; var a1: GKLocalPlayer = x; var a2: GKAchievement = x; var a3: GKLeaderboard = x; var a4: GKScore = x; var a5: GKPlayer = x; var a6: GKAccessPoint = x; var a7: GKGameCenterViewController = x; var a8: foundation = x; var a9: game = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: GameCenter = x; var a1: GKLocalPlayer = x; var a2: GKAchievement = x; var a3: GKLeaderboard = x; var a4: GKScore = x; var a5: GKPlayer = x; var a6: GKAccessPoint = x; var a7: GKGameCenterViewController = x; var a8: foundation = x; var a9: game = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: GameCenter = x; var a1: GKLocalPlayer = x; var a2: GKAchievement = x; var a3: GKLeaderboard = x; var a4: GKScore = x; var a5: GKPlayer = x; var a6: GKAccessPoint = x; var a7: GKGameCenterViewController = x; var a8: foundation = x; var a9: game = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: GameCenter = x; var a1: GKLocalPlayer = x; var a2: GKAchievement = x; var a3: GKLeaderboard = x; var a4: GKScore = x; var a5: GKPlayer = x; var a6: GKAccessPoint = x; var a7: GKGameCenterViewController = x; var a8: foundation = x; var a9: game = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("signIn", "null", "increment", "null", "null", "writeBytes", "null", "SnapshotMetadata", "null", "Player", "null", "PlayerBuffer", "null", "Event", "null", "PlayGames", "null", "PlayGamesSdk", "null", "GamesSignInClient", "null", "isAuthenticated", "null", "requestServerSideAccess", "null", "getGamesSignInClient", "null", "getAchievementsClient", "null", "getLeaderboardsClient", "null", "getSnapshotsClient", "null", "getPlayersClient", "null", "getEventsClient", "null", "getVideosClient", "null", "getRecallClient", "null", "AchievementsClient", "null", "unlock", "null", "unlockImmediate", "null", "incrementImmediate", "null", "reveal", "null", "revealImmediate", "null", "setSteps", "null", "setStepsImmediate", "null", "getAchievementsIntent", "null", "loadAchievements", "null", "Achievement", "null", "AchievementBuffer", "null", "STATE_UNLOCKED", "null", "STATE_HIDDEN", "null", "STATE_REVEALED", "null", "TYPE_INCREMENTAL", "null", "TYPE_STANDARD", "null", "LeaderboardsClient", "null", "submitScore", "null", "submitScoreImmediate", "null", "getLeaderboardIntent", "null", "getAllLeaderboardsIntent", "null", "loadCurrentPlayerLeaderboardScore", "null", "loadTopScores", "null", "loadPlayerCenteredScores", "null", "Leaderboard", "null", "LeaderboardScore", "null", "LeaderboardVariant", "null", "TIME_SPAN_DAILY", "null", "TIME_SPAN_WEEKLY", "null", "TIME_SPAN_ALL_TIME", "null", "COLLECTION_PUBLIC", "null", "COLLECTION_SOCIAL", "null", "SnapshotsClient", "null", "commitAndClose", "null", "discardAndClose", "null", "getSelectSnapshotIntent", "null", "Snapshot", "null", "SnapshotMetadataChange", "null", "SnapshotContents", "null", "readFully", "null", "STATUS_SNAPSHOT_CONFLICT", "null", "STATUS_SNAPSHOT_FOLDER_UNAVAILABLE", "null", "STATUS_SNAPSHOT_NOT_FOUND", "null", "PlayersClient", "null", "getCurrentPlayer", "null", "loadFriends", "null", "EventsClient", "null", "incrementEvent", "null", "loadEvents", "null", "VideosClient", "null", "getCaptureState", "null", "isCaptureAvailable", "null", "RecallClient", "null", "requestRecallAccess", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("signIn a0 = null; increment a1 = null; open a2 = null; writeBytes a3 = null; SnapshotMetadata a4 = null; Player a5 = null; PlayerBuffer a6 = null; Event a7 = null; PlayGames a8 = null; PlayGamesSdk a9 = null; GamesSignInClient a10 = null; isAuthenticated a11 = null; requestServerSideAccess a12 = null; getGamesSignInClient a13 = null; getAchievementsClient a14 = null; getLeaderboardsClient a15 = null; getSnapshotsClient a16 = null; getPlayersClient a17 = null; getEventsClient a18 = null; getVideosClient a19 = null; getRecallClient a20 = null; AchievementsClient a21 = null; unlock a22 = null; unlockImmediate a23 = null; incrementImmediate a24 = null; reveal a25 = null; revealImmediate a26 = null; setSteps a27 = null; setStepsImmediate a28 = null; getAchievementsIntent a29 = null; loadAchievements a30 = null; Achievement a31 = null; AchievementBuffer a32 = null; STATE_UNLOCKED a33 = null; STATE_HIDDEN a34 = null; STATE_REVEALED a35 = null; TYPE_INCREMENTAL a36 = null; TYPE_STANDARD a37 = null; LeaderboardsClient a38 = null; submitScore a39 = null; submitScoreImmediate a40 = null; getLeaderboardIntent a41 = null; getAllLeaderboardsIntent a42 = null; loadCurrentPlayerLeaderboardScore a43 = null; loadTopScores a44 = null; loadPlayerCenteredScores a45 = null; Leaderboard a46 = null; LeaderboardScore a47 = null; LeaderboardVariant a48 = null; TIME_SPAN_DAILY a49 = null; TIME_SPAN_WEEKLY a50 = null; TIME_SPAN_ALL_TIME a51 = null; COLLECTION_PUBLIC a52 = null; COLLECTION_SOCIAL a53 = null; SnapshotsClient a54 = null; commitAndClose a55 = null; discardAndClose a56 = null; getSelectSnapshotIntent a57 = null; Snapshot a58 = null; SnapshotMetadataChange a59 = null; SnapshotContents a60 = null; readFully a61 = null; STATUS_SNAPSHOT_CONFLICT a62 = null; STATUS_SNAPSHOT_FOLDER_UNAVAILABLE a63 = null; STATUS_SNAPSHOT_NOT_FOUND a64 = null; PlayersClient a65 = null; getCurrentPlayer a66 = null; loadFriends a67 = null; EventsClient a68 = null; incrementEvent a69 = null; loadEvents a70 = null; VideosClient a71 = null; getCaptureState a72 = null; isCaptureAvailable a73 = null; RecallClient a74 = null; requestRecallAccess a75 = null; game a76 = null; score a77 = null; player a78 = null; event a79 = null; android a80 = null; androidx a81 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("signIn a0 = null; increment a1 = null; open a2 = null; writeBytes a3 = null; SnapshotMetadata a4 = null; Player a5 = null; PlayerBuffer a6 = null; Event a7 = null; PlayGames a8 = null; PlayGamesSdk a9 = null; GamesSignInClient a10 = null; isAuthenticated a11 = null; requestServerSideAccess a12 = null; getGamesSignInClient a13 = null; getAchievementsClient a14 = null; getLeaderboardsClient a15 = null; getSnapshotsClient a16 = null; getPlayersClient a17 = null; getEventsClient a18 = null; getVideosClient a19 = null; getRecallClient a20 = null; AchievementsClient a21 = null; unlock a22 = null; unlockImmediate a23 = null; incrementImmediate a24 = null; reveal a25 = null; revealImmediate a26 = null; setSteps a27 = null; setStepsImmediate a28 = null; getAchievementsIntent a29 = null; loadAchievements a30 = null; Achievement a31 = null; AchievementBuffer a32 = null; STATE_UNLOCKED a33 = null; STATE_HIDDEN a34 = null; STATE_REVEALED a35 = null; TYPE_INCREMENTAL a36 = null; TYPE_STANDARD a37 = null; LeaderboardsClient a38 = null; submitScore a39 = null; submitScoreImmediate a40 = null; getLeaderboardIntent a41 = null; getAllLeaderboardsIntent a42 = null; loadCurrentPlayerLeaderboardScore a43 = null; loadTopScores a44 = null; loadPlayerCenteredScores a45 = null; Leaderboard a46 = null; LeaderboardScore a47 = null; LeaderboardVariant a48 = null; TIME_SPAN_DAILY a49 = null; TIME_SPAN_WEEKLY a50 = null; TIME_SPAN_ALL_TIME a51 = null; COLLECTION_PUBLIC a52 = null; COLLECTION_SOCIAL a53 = null; SnapshotsClient a54 = null; commitAndClose a55 = null; discardAndClose a56 = null; getSelectSnapshotIntent a57 = null; Snapshot a58 = null; SnapshotMetadataChange a59 = null; SnapshotContents a60 = null; readFully a61 = null; STATUS_SNAPSHOT_CONFLICT a62 = null; STATUS_SNAPSHOT_FOLDER_UNAVAILABLE a63 = null; STATUS_SNAPSHOT_NOT_FOUND a64 = null; PlayersClient a65 = null; getCurrentPlayer a66 = null; loadFriends a67 = null; EventsClient a68 = null; incrementEvent a69 = null; loadEvents a70 = null; VideosClient a71 = null; getCaptureState a72 = null; isCaptureAvailable a73 = null; RecallClient a74 = null; requestRecallAccess a75 = null; game a76 = null; score a77 = null; player a78 = null; event a79 = null; android a80 = null; androidx a81 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "unlock", "null", "signIn", "null", "null", "null", "null", "STATUS_OK", "null", "null", "null", "null", "getScore", "null", "null", "getDisplayName", "null", "null", "null", "def", "true"),
            keywords("playGames a0 = null; achievements a1 = null; leaderboards a2 = null; snapshots a3 = null; players a4 = null; events a5 = null; recall a6 = null; gameCenter a7 = null; GameCenter a8 = null; GKLocalPlayer a9 = null; GKAchievement a10 = null; GKLeaderboard a11 = null; GKScore a12 = null; GKPlayer a13 = null; GKAccessPoint a14 = null; game a15 = null; score a16 = null; player a17 = null; event a18 = null; open a19 = null; unlock a20 = null; signIn a21 = null; achievement a22 = null; leaderboard a23 = null; snapshot a24 = null; STATUS_OK a25 = null; SIGN_IN_REQUIRED a26 = null; getName a27 = null; getId a28 = null; getScore a29 = null; getRank a30 = null; getDisplayName a31 = null; isFriend a32 = null; loadMoreScores a33 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("playGames a0 = null; achievements a1 = null; leaderboards a2 = null; snapshots a3 = null; players a4 = null; events a5 = null; recall a6 = null; gameCenter a7 = null; GameCenter a8 = null; GKLocalPlayer a9 = null; GKAchievement a10 = null; GKLeaderboard a11 = null; GKScore a12 = null; GKPlayer a13 = null; GKAccessPoint a14 = null; game a15 = null; score a16 = null; player a17 = null; event a18 = null; open a19 = null; unlock a20 = null; signIn a21 = null; achievement a22 = null; leaderboard a23 = null; snapshot a24 = null; STATUS_OK a25 = null; SIGN_IN_REQUIRED a26 = null; getName a27 = null; getId a28 = null; getScore a29 = null; getRank a30 = null; getDisplayName a31 = null; isFriend a32 = null; loadMoreScores a33 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("GameCenter *a0 = nil; GKLocalPlayer *a1 = nil; GKAchievement *a2 = nil; GKLeaderboard *a3 = nil; GKScore *a4 = nil; GKPlayer *a5 = nil; GKAccessPoint *a6 = nil; foundation *a7 = nil; game *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("GameCenter *a0 = nil; GKLocalPlayer *a1 = nil; GKAchievement *a2 = nil; GKLeaderboard *a3 = nil; GKScore *a4 = nil; GKPlayer *a5 = nil; GKAccessPoint *a6 = nil; foundation *a7 = nil; game *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("GameCenter *a0 = nil; GKLocalPlayer *a1 = nil; GKAchievement *a2 = nil; GKLeaderboard *a3 = nil; GKScore *a4 = nil; GKPlayer *a5 = nil; GKAccessPoint *a6 = nil; foundation *a7 = nil; game *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("GameCenter *a0 = nil; GKLocalPlayer *a1 = nil; GKAchievement *a2 = nil; GKLeaderboard *a3 = nil; GKScore *a4 = nil; GKPlayer *a5 = nil; GKAccessPoint *a6 = nil; foundation *a7 = nil; game *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun playgames426DartCsHtmlPythonConfirm() {
        // v0.1.426 playgames audit: Dart ImagePicker dyes as before and PlayGames stays plain, C# FileOpenPicker dyes as before; HTML data-playgames and playgames dye as before, Python PlayGames stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: PlayGames = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: game = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PlayGames = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: game = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: PlayGames = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: game = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: PlayGames = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: game = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("PlayGames a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; game a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PlayGames a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; game a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("PlayGames a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; game a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("PlayGames a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; game a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-playgames", "playgames", "</div", "<script", "</script"),
            keywords("<div data-playgames=\"secret\" playgames=\"x\"></div><script>const a = playgames;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-playgames=\"secret\" playgames=\"x\"></div><script>const a = playgames;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-playgames", "playgames", "</div", "<script", "</script"),
            keywords("<div data-playgames=\"secret\" playgames=\"x\"></div><script>const a = playgames;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-playgames=\"secret\" playgames=\"x\"></div><script>const a = playgames;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = PlayGames\nb = game\nc = score\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PlayGames\nb = game\nc = score\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = PlayGames\nb = game\nc = score\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PlayGames\nb = game\nc = score\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: PlayGamesScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PlayGamesScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 426\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 426\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 426\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 426\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = PlayGamesScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PlayGamesScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 426; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 426; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 426\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 426\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 426\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 426\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 426; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 426; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 426; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 426; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: PlayGamesScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: PlayGamesScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 426\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 426\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 426\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 426\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = PlayGamesScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = PlayGamesScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 426; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 426; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 426\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 426\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 426\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 426\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 426; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 426; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 426; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 426; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("PlayGamesScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PlayGamesScreen true", SyntaxLanguage.PLAIN)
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
            keywords("PlayGamesScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("PlayGamesScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
