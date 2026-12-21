package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageGameModeTest: game mode audit tests
 * in v0.1.415 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageGameModeTest {

    @Test
    fun gamemode415KotlinJavaScala() {
        // v0.1.415 game mode audit: Kotlin GameManager and GameState, Java setGameMode, Scala GameManager, InputDevice dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "val", "InputDevice", "val", "PowerManager", "val", "BatteryManager", "val", "WindowManager", "val", "getMode", "val", "MODE_UNKNOWN", "val", "GameManager", "val", "GameState", "val", "GameMode", "val", "GameModeInfo", "val", "GameModeConfiguration", "val", "GameModeIntervention", "val", "GameDashboard", "val", "GameOverlay", "val", "GameTool", "val", "GameTools", "val", "GameSession", "val", "GameService", "val", "GamesService", "val", "GameStateListener", "val", "GameModeListener", "val", "GameModeCallback", "val", "GameDashboardOverlay", "val", "GameOptimization", "val", "GamePerformance", "val", "GameBatteryMode", "val", "GamePerformanceMode", "val", "GameStandardMode", "val", "GameCustomMode", "val", "GameModeConfig", "val", "GameInterventionConfig", "val", "GameModeSettings", "val", "GameDashboardSettings", "val", "GameOverlayService", "val", "GameManagerService", "val", "AndroidGame", "val", "getGameMode", "val", "setGameMode", "val", "setGameState", "val", "getGameModeInfo", "val", "updateGameModeConfiguration", "val", "getGameModeConfiguration", "val", "isGameModeEnabled", "val", "setGameModeEnabled", "val", "supportsBatteryGameMode", "val", "supportsPerformanceGameMode", "val", "supportsCustomGameMode", "val", "isGame", "val", "gameMode", "val", "gameState", "val", "selectedGameMode", "val", "downscaleFactor", "val", "fpsThrottle", "val", "isGameDashboardEnabled", "val", "openGameDashboard", "val", "showGameDashboard", "val", "hideGameDashboard", "val", "gameDashboard", "val", "gameOverlay", "val", "GAME_MODE_UNSUPPORTED", "val", "GAME_MODE_STANDARD", "val", "GAME_MODE_PERFORMANCE", "val", "GAME_MODE_BATTERY", "val", "GAME_MODE_CUSTOM", "val", "GAME_SERVICE", "val", "MANAGE_GAME_MODE", "val", "CATEGORY_GAME", "val", "FLAG_IS_GAME", "val", "MODE_NONE", "val", "MODE_CONTENT", "val", "MODE_GAMEPLAY_INTERRUPTIBLE", "val", "MODE_GAMEPLAY_UNINTERRUPTIBLE", "val", "GAME_MODE_CONFIG", "val", "GAME_DASHBOARD", "val", "GameOptimizationWidget", "val", "GameModeWidget", "val", "GameDashboardWidget", "val", "setGameModeConfig", "val", "getGameState", "val", "setGameDashboard", "val", "isGameDashboardSupported", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: Gamepad = x; val a1: InputDevice = x; val a2: PowerManager = x; val a3: BatteryManager = x; val a4: WindowManager = x; val a5: getMode = x; val a6: MODE_UNKNOWN = x; val a7: GameManager = x; val a8: GameState = x; val a9: GameMode = x; val a10: GameModeInfo = x; val a11: GameModeConfiguration = x; val a12: GameModeIntervention = x; val a13: GameDashboard = x; val a14: GameOverlay = x; val a15: GameTool = x; val a16: GameTools = x; val a17: GameSession = x; val a18: GameService = x; val a19: GamesService = x; val a20: GameStateListener = x; val a21: GameModeListener = x; val a22: GameModeCallback = x; val a23: GameDashboardOverlay = x; val a24: GameOptimization = x; val a25: GamePerformance = x; val a26: GameBatteryMode = x; val a27: GamePerformanceMode = x; val a28: GameStandardMode = x; val a29: GameCustomMode = x; val a30: GameModeConfig = x; val a31: GameInterventionConfig = x; val a32: GameModeSettings = x; val a33: GameDashboardSettings = x; val a34: GameOverlayService = x; val a35: GameManagerService = x; val a36: AndroidGame = x; val a37: getGameMode = x; val a38: setGameMode = x; val a39: setGameState = x; val a40: getGameModeInfo = x; val a41: updateGameModeConfiguration = x; val a42: getGameModeConfiguration = x; val a43: isGameModeEnabled = x; val a44: setGameModeEnabled = x; val a45: supportsBatteryGameMode = x; val a46: supportsPerformanceGameMode = x; val a47: supportsCustomGameMode = x; val a48: isGame = x; val a49: gameMode = x; val a50: gameState = x; val a51: selectedGameMode = x; val a52: downscaleFactor = x; val a53: fpsThrottle = x; val a54: isGameDashboardEnabled = x; val a55: openGameDashboard = x; val a56: showGameDashboard = x; val a57: hideGameDashboard = x; val a58: gameDashboard = x; val a59: gameOverlay = x; val a60: GAME_MODE_UNSUPPORTED = x; val a61: GAME_MODE_STANDARD = x; val a62: GAME_MODE_PERFORMANCE = x; val a63: GAME_MODE_BATTERY = x; val a64: GAME_MODE_CUSTOM = x; val a65: GAME_SERVICE = x; val a66: MANAGE_GAME_MODE = x; val a67: CATEGORY_GAME = x; val a68: FLAG_IS_GAME = x; val a69: MODE_NONE = x; val a70: MODE_CONTENT = x; val a71: MODE_GAMEPLAY_INTERRUPTIBLE = x; val a72: MODE_GAMEPLAY_UNINTERRUPTIBLE = x; val a73: GAME_MODE_CONFIG = x; val a74: GAME_DASHBOARD = x; val a75: GameOptimizationWidget = x; val a76: GameModeWidget = x; val a77: GameDashboardWidget = x; val a78: setGameModeConfig = x; val a79: getGameState = x; val a80: setGameDashboard = x; val a81: isGameDashboardSupported = x; val a82: game = x; val a83: mode = x; val a84: performance = x; val a85: battery = x; val a86: standard = x; val a87: custom = x; val a88: dashboard = x; val a89: overlay = x; val a90: tool = x; val a91: session = x; val a92: service = x; val a93: state = x; val a94: android = x; val a95: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: Gamepad = x; val a1: InputDevice = x; val a2: PowerManager = x; val a3: BatteryManager = x; val a4: WindowManager = x; val a5: getMode = x; val a6: MODE_UNKNOWN = x; val a7: GameManager = x; val a8: GameState = x; val a9: GameMode = x; val a10: GameModeInfo = x; val a11: GameModeConfiguration = x; val a12: GameModeIntervention = x; val a13: GameDashboard = x; val a14: GameOverlay = x; val a15: GameTool = x; val a16: GameTools = x; val a17: GameSession = x; val a18: GameService = x; val a19: GamesService = x; val a20: GameStateListener = x; val a21: GameModeListener = x; val a22: GameModeCallback = x; val a23: GameDashboardOverlay = x; val a24: GameOptimization = x; val a25: GamePerformance = x; val a26: GameBatteryMode = x; val a27: GamePerformanceMode = x; val a28: GameStandardMode = x; val a29: GameCustomMode = x; val a30: GameModeConfig = x; val a31: GameInterventionConfig = x; val a32: GameModeSettings = x; val a33: GameDashboardSettings = x; val a34: GameOverlayService = x; val a35: GameManagerService = x; val a36: AndroidGame = x; val a37: getGameMode = x; val a38: setGameMode = x; val a39: setGameState = x; val a40: getGameModeInfo = x; val a41: updateGameModeConfiguration = x; val a42: getGameModeConfiguration = x; val a43: isGameModeEnabled = x; val a44: setGameModeEnabled = x; val a45: supportsBatteryGameMode = x; val a46: supportsPerformanceGameMode = x; val a47: supportsCustomGameMode = x; val a48: isGame = x; val a49: gameMode = x; val a50: gameState = x; val a51: selectedGameMode = x; val a52: downscaleFactor = x; val a53: fpsThrottle = x; val a54: isGameDashboardEnabled = x; val a55: openGameDashboard = x; val a56: showGameDashboard = x; val a57: hideGameDashboard = x; val a58: gameDashboard = x; val a59: gameOverlay = x; val a60: GAME_MODE_UNSUPPORTED = x; val a61: GAME_MODE_STANDARD = x; val a62: GAME_MODE_PERFORMANCE = x; val a63: GAME_MODE_BATTERY = x; val a64: GAME_MODE_CUSTOM = x; val a65: GAME_SERVICE = x; val a66: MANAGE_GAME_MODE = x; val a67: CATEGORY_GAME = x; val a68: FLAG_IS_GAME = x; val a69: MODE_NONE = x; val a70: MODE_CONTENT = x; val a71: MODE_GAMEPLAY_INTERRUPTIBLE = x; val a72: MODE_GAMEPLAY_UNINTERRUPTIBLE = x; val a73: GAME_MODE_CONFIG = x; val a74: GAME_DASHBOARD = x; val a75: GameOptimizationWidget = x; val a76: GameModeWidget = x; val a77: GameDashboardWidget = x; val a78: setGameModeConfig = x; val a79: getGameState = x; val a80: setGameDashboard = x; val a81: isGameDashboardSupported = x; val a82: game = x; val a83: mode = x; val a84: performance = x; val a85: battery = x; val a86: standard = x; val a87: custom = x; val a88: dashboard = x; val a89: overlay = x; val a90: tool = x; val a91: session = x; val a92: service = x; val a93: state = x; val a94: android = x; val a95: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: FEATURE_GAME_MODE = x; val a1: GameModes = x; val a2: GameModeManager = x; val a3: GameDashboardManager = x; val a4: isGameModeSupported = x; val a5: enableGameMode = x; val a6: disableGameMode = x; val a7: toggleGameMode = x; val a8: game_mode_config = x; val a9: game_overlay = x; val a10: performanceMode = x; val a11: batteryMode = x; val a12: standardMode = x; val a13: customMode = x; val a14: GameStateMode = x; val a15: GameplayInterruptible = x; val a16: GameplayUninterruptible = x; val a17: gameManager = x; val a18: dashboard = x; val a19: overlay = x; val a20: performance = x; val a21: battery = x; val a22: game = x; val a23: mode = x; val a24: android = x; val a25: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: FEATURE_GAME_MODE = x; val a1: GameModes = x; val a2: GameModeManager = x; val a3: GameDashboardManager = x; val a4: isGameModeSupported = x; val a5: enableGameMode = x; val a6: disableGameMode = x; val a7: toggleGameMode = x; val a8: game_mode_config = x; val a9: game_overlay = x; val a10: performanceMode = x; val a11: batteryMode = x; val a12: standardMode = x; val a13: customMode = x; val a14: GameStateMode = x; val a15: GameplayInterruptible = x; val a16: GameplayUninterruptible = x; val a17: gameManager = x; val a18: dashboard = x; val a19: overlay = x; val a20: performance = x; val a21: battery = x; val a22: game = x; val a23: mode = x; val a24: android = x; val a25: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("null", "InputDevice", "null", "PowerManager", "null", "BatteryManager", "null", "WindowManager", "null", "getMode", "null", "MODE_UNKNOWN", "null", "GameManager", "null", "GameState", "null", "GameMode", "null", "GameModeInfo", "null", "GameModeConfiguration", "null", "GameModeIntervention", "null", "GameDashboard", "null", "GameOverlay", "null", "GameTool", "null", "GameTools", "null", "GameSession", "null", "GameService", "null", "GamesService", "null", "GameStateListener", "null", "GameModeListener", "null", "GameModeCallback", "null", "GameDashboardOverlay", "null", "GameOptimization", "null", "GamePerformance", "null", "GameBatteryMode", "null", "GamePerformanceMode", "null", "GameStandardMode", "null", "GameCustomMode", "null", "GameModeConfig", "null", "GameInterventionConfig", "null", "GameModeSettings", "null", "GameDashboardSettings", "null", "GameOverlayService", "null", "GameManagerService", "null", "AndroidGame", "null", "getGameMode", "null", "setGameMode", "null", "setGameState", "null", "getGameModeInfo", "null", "updateGameModeConfiguration", "null", "getGameModeConfiguration", "null", "isGameModeEnabled", "null", "setGameModeEnabled", "null", "supportsBatteryGameMode", "null", "supportsPerformanceGameMode", "null", "supportsCustomGameMode", "null", "isGame", "null", "gameMode", "null", "gameState", "null", "selectedGameMode", "null", "downscaleFactor", "null", "fpsThrottle", "null", "isGameDashboardEnabled", "null", "openGameDashboard", "null", "showGameDashboard", "null", "hideGameDashboard", "null", "gameDashboard", "null", "gameOverlay", "null", "GAME_MODE_UNSUPPORTED", "null", "GAME_MODE_STANDARD", "null", "GAME_MODE_PERFORMANCE", "null", "GAME_MODE_BATTERY", "null", "GAME_MODE_CUSTOM", "null", "GAME_SERVICE", "null", "MANAGE_GAME_MODE", "null", "CATEGORY_GAME", "null", "FLAG_IS_GAME", "null", "MODE_NONE", "null", "MODE_CONTENT", "null", "MODE_GAMEPLAY_INTERRUPTIBLE", "null", "MODE_GAMEPLAY_UNINTERRUPTIBLE", "null", "GAME_MODE_CONFIG", "null", "GAME_DASHBOARD", "null", "GameOptimizationWidget", "null", "GameModeWidget", "null", "GameDashboardWidget", "null", "setGameModeConfig", "null", "getGameState", "null", "setGameDashboard", "null", "isGameDashboardSupported", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("Gamepad a0 = null; InputDevice a1 = null; PowerManager a2 = null; BatteryManager a3 = null; WindowManager a4 = null; getMode a5 = null; MODE_UNKNOWN a6 = null; GameManager a7 = null; GameState a8 = null; GameMode a9 = null; GameModeInfo a10 = null; GameModeConfiguration a11 = null; GameModeIntervention a12 = null; GameDashboard a13 = null; GameOverlay a14 = null; GameTool a15 = null; GameTools a16 = null; GameSession a17 = null; GameService a18 = null; GamesService a19 = null; GameStateListener a20 = null; GameModeListener a21 = null; GameModeCallback a22 = null; GameDashboardOverlay a23 = null; GameOptimization a24 = null; GamePerformance a25 = null; GameBatteryMode a26 = null; GamePerformanceMode a27 = null; GameStandardMode a28 = null; GameCustomMode a29 = null; GameModeConfig a30 = null; GameInterventionConfig a31 = null; GameModeSettings a32 = null; GameDashboardSettings a33 = null; GameOverlayService a34 = null; GameManagerService a35 = null; AndroidGame a36 = null; getGameMode a37 = null; setGameMode a38 = null; setGameState a39 = null; getGameModeInfo a40 = null; updateGameModeConfiguration a41 = null; getGameModeConfiguration a42 = null; isGameModeEnabled a43 = null; setGameModeEnabled a44 = null; supportsBatteryGameMode a45 = null; supportsPerformanceGameMode a46 = null; supportsCustomGameMode a47 = null; isGame a48 = null; gameMode a49 = null; gameState a50 = null; selectedGameMode a51 = null; downscaleFactor a52 = null; fpsThrottle a53 = null; isGameDashboardEnabled a54 = null; openGameDashboard a55 = null; showGameDashboard a56 = null; hideGameDashboard a57 = null; gameDashboard a58 = null; gameOverlay a59 = null; GAME_MODE_UNSUPPORTED a60 = null; GAME_MODE_STANDARD a61 = null; GAME_MODE_PERFORMANCE a62 = null; GAME_MODE_BATTERY a63 = null; GAME_MODE_CUSTOM a64 = null; GAME_SERVICE a65 = null; MANAGE_GAME_MODE a66 = null; CATEGORY_GAME a67 = null; FLAG_IS_GAME a68 = null; MODE_NONE a69 = null; MODE_CONTENT a70 = null; MODE_GAMEPLAY_INTERRUPTIBLE a71 = null; MODE_GAMEPLAY_UNINTERRUPTIBLE a72 = null; GAME_MODE_CONFIG a73 = null; GAME_DASHBOARD a74 = null; GameOptimizationWidget a75 = null; GameModeWidget a76 = null; GameDashboardWidget a77 = null; setGameModeConfig a78 = null; getGameState a79 = null; setGameDashboard a80 = null; isGameDashboardSupported a81 = null; game a82 = null; mode a83 = null; performance a84 = null; battery a85 = null; standard a86 = null; custom a87 = null; dashboard a88 = null; overlay a89 = null; tool a90 = null; session a91 = null; service a92 = null; state a93 = null; android a94 = null; androidx a95 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("Gamepad a0 = null; InputDevice a1 = null; PowerManager a2 = null; BatteryManager a3 = null; WindowManager a4 = null; getMode a5 = null; MODE_UNKNOWN a6 = null; GameManager a7 = null; GameState a8 = null; GameMode a9 = null; GameModeInfo a10 = null; GameModeConfiguration a11 = null; GameModeIntervention a12 = null; GameDashboard a13 = null; GameOverlay a14 = null; GameTool a15 = null; GameTools a16 = null; GameSession a17 = null; GameService a18 = null; GamesService a19 = null; GameStateListener a20 = null; GameModeListener a21 = null; GameModeCallback a22 = null; GameDashboardOverlay a23 = null; GameOptimization a24 = null; GamePerformance a25 = null; GameBatteryMode a26 = null; GamePerformanceMode a27 = null; GameStandardMode a28 = null; GameCustomMode a29 = null; GameModeConfig a30 = null; GameInterventionConfig a31 = null; GameModeSettings a32 = null; GameDashboardSettings a33 = null; GameOverlayService a34 = null; GameManagerService a35 = null; AndroidGame a36 = null; getGameMode a37 = null; setGameMode a38 = null; setGameState a39 = null; getGameModeInfo a40 = null; updateGameModeConfiguration a41 = null; getGameModeConfiguration a42 = null; isGameModeEnabled a43 = null; setGameModeEnabled a44 = null; supportsBatteryGameMode a45 = null; supportsPerformanceGameMode a46 = null; supportsCustomGameMode a47 = null; isGame a48 = null; gameMode a49 = null; gameState a50 = null; selectedGameMode a51 = null; downscaleFactor a52 = null; fpsThrottle a53 = null; isGameDashboardEnabled a54 = null; openGameDashboard a55 = null; showGameDashboard a56 = null; hideGameDashboard a57 = null; gameDashboard a58 = null; gameOverlay a59 = null; GAME_MODE_UNSUPPORTED a60 = null; GAME_MODE_STANDARD a61 = null; GAME_MODE_PERFORMANCE a62 = null; GAME_MODE_BATTERY a63 = null; GAME_MODE_CUSTOM a64 = null; GAME_SERVICE a65 = null; MANAGE_GAME_MODE a66 = null; CATEGORY_GAME a67 = null; FLAG_IS_GAME a68 = null; MODE_NONE a69 = null; MODE_CONTENT a70 = null; MODE_GAMEPLAY_INTERRUPTIBLE a71 = null; MODE_GAMEPLAY_UNINTERRUPTIBLE a72 = null; GAME_MODE_CONFIG a73 = null; GAME_DASHBOARD a74 = null; GameOptimizationWidget a75 = null; GameModeWidget a76 = null; GameDashboardWidget a77 = null; setGameModeConfig a78 = null; getGameState a79 = null; setGameDashboard a80 = null; isGameDashboardSupported a81 = null; game a82 = null; mode a83 = null; performance a84 = null; battery a85 = null; standard a86 = null; custom a87 = null; dashboard a88 = null; overlay a89 = null; tool a90 = null; session a91 = null; service a92 = null; state a93 = null; android a94 = null; androidx a95 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("FEATURE_GAME_MODE a0 = null; GameModes a1 = null; GameModeManager a2 = null; GameDashboardManager a3 = null; isGameModeSupported a4 = null; enableGameMode a5 = null; disableGameMode a6 = null; toggleGameMode a7 = null; game_mode_config a8 = null; game_overlay a9 = null; performanceMode a10 = null; batteryMode a11 = null; standardMode a12 = null; customMode a13 = null; GameStateMode a14 = null; GameplayInterruptible a15 = null; GameplayUninterruptible a16 = null; gameManager a17 = null; dashboard a18 = null; overlay a19 = null; performance a20 = null; battery a21 = null; game a22 = null; mode a23 = null; android a24 = null; androidx a25 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("FEATURE_GAME_MODE a0 = null; GameModes a1 = null; GameModeManager a2 = null; GameDashboardManager a3 = null; isGameModeSupported a4 = null; enableGameMode a5 = null; disableGameMode a6 = null; toggleGameMode a7 = null; game_mode_config a8 = null; game_overlay a9 = null; performanceMode a10 = null; batteryMode a11 = null; standardMode a12 = null; customMode a13 = null; GameStateMode a14 = null; GameplayInterruptible a15 = null; GameplayUninterruptible a16 = null; gameManager a17 = null; dashboard a18 = null; overlay a19 = null; performance a20 = null; battery a21 = null; game a22 = null; mode a23 = null; android a24 = null; androidx a25 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "null", "val", "InputDevice", "null", "val", "PowerManager", "null", "val", "BatteryManager", "null", "val", "WindowManager", "null", "val", "getMode", "null", "val", "MODE_UNKNOWN", "null", "val", "GameManager", "null", "val", "GameState", "null", "val", "GameMode", "null", "val", "GameModeInfo", "null", "val", "GameModeConfiguration", "null", "val", "GameModeIntervention", "null", "val", "GameDashboard", "null", "val", "GameOverlay", "null", "val", "GameTool", "null", "val", "GameTools", "null", "val", "GameSession", "null", "val", "GameService", "null", "val", "GamesService", "null", "val", "GameStateListener", "null", "val", "GameModeListener", "null", "val", "GameModeCallback", "null", "val", "GameDashboardOverlay", "null", "val", "GameOptimization", "null", "val", "GamePerformance", "null", "val", "GameBatteryMode", "null", "val", "GamePerformanceMode", "null", "val", "GameStandardMode", "null", "val", "GameCustomMode", "null", "val", "GameModeConfig", "null", "val", "GameInterventionConfig", "null", "val", "GameModeSettings", "null", "val", "GameDashboardSettings", "null", "val", "GameOverlayService", "null", "val", "GameManagerService", "null", "val", "AndroidGame", "null", "val", "getGameMode", "null", "val", "setGameMode", "null", "val", "setGameState", "null", "val", "getGameModeInfo", "null", "val", "updateGameModeConfiguration", "null", "val", "getGameModeConfiguration", "null", "val", "isGameModeEnabled", "null", "val", "setGameModeEnabled", "null", "val", "supportsBatteryGameMode", "null", "val", "supportsPerformanceGameMode", "null", "val", "supportsCustomGameMode", "null", "val", "isGame", "null", "val", "gameMode", "null", "val", "gameState", "null", "val", "selectedGameMode", "null", "val", "downscaleFactor", "null", "val", "fpsThrottle", "null", "val", "isGameDashboardEnabled", "null", "val", "openGameDashboard", "null", "val", "showGameDashboard", "null", "val", "hideGameDashboard", "null", "val", "gameDashboard", "null", "val", "gameOverlay", "null", "val", "GAME_MODE_UNSUPPORTED", "null", "val", "GAME_MODE_STANDARD", "null", "val", "GAME_MODE_PERFORMANCE", "null", "val", "GAME_MODE_BATTERY", "null", "val", "GAME_MODE_CUSTOM", "null", "val", "GAME_SERVICE", "null", "val", "MANAGE_GAME_MODE", "null", "val", "CATEGORY_GAME", "null", "val", "FLAG_IS_GAME", "null", "val", "MODE_NONE", "null", "val", "MODE_CONTENT", "null", "val", "MODE_GAMEPLAY_INTERRUPTIBLE", "null", "val", "MODE_GAMEPLAY_UNINTERRUPTIBLE", "null", "val", "GAME_MODE_CONFIG", "null", "val", "GAME_DASHBOARD", "null", "val", "GameOptimizationWidget", "null", "val", "GameModeWidget", "null", "val", "GameDashboardWidget", "null", "val", "setGameModeConfig", "null", "val", "getGameState", "null", "val", "setGameDashboard", "null", "val", "isGameDashboardSupported", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: Gamepad = null; val a1: InputDevice = null; val a2: PowerManager = null; val a3: BatteryManager = null; val a4: WindowManager = null; val a5: getMode = null; val a6: MODE_UNKNOWN = null; val a7: GameManager = null; val a8: GameState = null; val a9: GameMode = null; val a10: GameModeInfo = null; val a11: GameModeConfiguration = null; val a12: GameModeIntervention = null; val a13: GameDashboard = null; val a14: GameOverlay = null; val a15: GameTool = null; val a16: GameTools = null; val a17: GameSession = null; val a18: GameService = null; val a19: GamesService = null; val a20: GameStateListener = null; val a21: GameModeListener = null; val a22: GameModeCallback = null; val a23: GameDashboardOverlay = null; val a24: GameOptimization = null; val a25: GamePerformance = null; val a26: GameBatteryMode = null; val a27: GamePerformanceMode = null; val a28: GameStandardMode = null; val a29: GameCustomMode = null; val a30: GameModeConfig = null; val a31: GameInterventionConfig = null; val a32: GameModeSettings = null; val a33: GameDashboardSettings = null; val a34: GameOverlayService = null; val a35: GameManagerService = null; val a36: AndroidGame = null; val a37: getGameMode = null; val a38: setGameMode = null; val a39: setGameState = null; val a40: getGameModeInfo = null; val a41: updateGameModeConfiguration = null; val a42: getGameModeConfiguration = null; val a43: isGameModeEnabled = null; val a44: setGameModeEnabled = null; val a45: supportsBatteryGameMode = null; val a46: supportsPerformanceGameMode = null; val a47: supportsCustomGameMode = null; val a48: isGame = null; val a49: gameMode = null; val a50: gameState = null; val a51: selectedGameMode = null; val a52: downscaleFactor = null; val a53: fpsThrottle = null; val a54: isGameDashboardEnabled = null; val a55: openGameDashboard = null; val a56: showGameDashboard = null; val a57: hideGameDashboard = null; val a58: gameDashboard = null; val a59: gameOverlay = null; val a60: GAME_MODE_UNSUPPORTED = null; val a61: GAME_MODE_STANDARD = null; val a62: GAME_MODE_PERFORMANCE = null; val a63: GAME_MODE_BATTERY = null; val a64: GAME_MODE_CUSTOM = null; val a65: GAME_SERVICE = null; val a66: MANAGE_GAME_MODE = null; val a67: CATEGORY_GAME = null; val a68: FLAG_IS_GAME = null; val a69: MODE_NONE = null; val a70: MODE_CONTENT = null; val a71: MODE_GAMEPLAY_INTERRUPTIBLE = null; val a72: MODE_GAMEPLAY_UNINTERRUPTIBLE = null; val a73: GAME_MODE_CONFIG = null; val a74: GAME_DASHBOARD = null; val a75: GameOptimizationWidget = null; val a76: GameModeWidget = null; val a77: GameDashboardWidget = null; val a78: setGameModeConfig = null; val a79: getGameState = null; val a80: setGameDashboard = null; val a81: isGameDashboardSupported = null; val a82: game = null; val a83: mode = null; val a84: performance = null; val a85: battery = null; val a86: standard = null; val a87: custom = null; val a88: dashboard = null; val a89: overlay = null; val a90: tool = null; val a91: session = null; val a92: service = null; val a93: state = null; val a94: android = null; val a95: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: Gamepad = null; val a1: InputDevice = null; val a2: PowerManager = null; val a3: BatteryManager = null; val a4: WindowManager = null; val a5: getMode = null; val a6: MODE_UNKNOWN = null; val a7: GameManager = null; val a8: GameState = null; val a9: GameMode = null; val a10: GameModeInfo = null; val a11: GameModeConfiguration = null; val a12: GameModeIntervention = null; val a13: GameDashboard = null; val a14: GameOverlay = null; val a15: GameTool = null; val a16: GameTools = null; val a17: GameSession = null; val a18: GameService = null; val a19: GamesService = null; val a20: GameStateListener = null; val a21: GameModeListener = null; val a22: GameModeCallback = null; val a23: GameDashboardOverlay = null; val a24: GameOptimization = null; val a25: GamePerformance = null; val a26: GameBatteryMode = null; val a27: GamePerformanceMode = null; val a28: GameStandardMode = null; val a29: GameCustomMode = null; val a30: GameModeConfig = null; val a31: GameInterventionConfig = null; val a32: GameModeSettings = null; val a33: GameDashboardSettings = null; val a34: GameOverlayService = null; val a35: GameManagerService = null; val a36: AndroidGame = null; val a37: getGameMode = null; val a38: setGameMode = null; val a39: setGameState = null; val a40: getGameModeInfo = null; val a41: updateGameModeConfiguration = null; val a42: getGameModeConfiguration = null; val a43: isGameModeEnabled = null; val a44: setGameModeEnabled = null; val a45: supportsBatteryGameMode = null; val a46: supportsPerformanceGameMode = null; val a47: supportsCustomGameMode = null; val a48: isGame = null; val a49: gameMode = null; val a50: gameState = null; val a51: selectedGameMode = null; val a52: downscaleFactor = null; val a53: fpsThrottle = null; val a54: isGameDashboardEnabled = null; val a55: openGameDashboard = null; val a56: showGameDashboard = null; val a57: hideGameDashboard = null; val a58: gameDashboard = null; val a59: gameOverlay = null; val a60: GAME_MODE_UNSUPPORTED = null; val a61: GAME_MODE_STANDARD = null; val a62: GAME_MODE_PERFORMANCE = null; val a63: GAME_MODE_BATTERY = null; val a64: GAME_MODE_CUSTOM = null; val a65: GAME_SERVICE = null; val a66: MANAGE_GAME_MODE = null; val a67: CATEGORY_GAME = null; val a68: FLAG_IS_GAME = null; val a69: MODE_NONE = null; val a70: MODE_CONTENT = null; val a71: MODE_GAMEPLAY_INTERRUPTIBLE = null; val a72: MODE_GAMEPLAY_UNINTERRUPTIBLE = null; val a73: GAME_MODE_CONFIG = null; val a74: GAME_DASHBOARD = null; val a75: GameOptimizationWidget = null; val a76: GameModeWidget = null; val a77: GameDashboardWidget = null; val a78: setGameModeConfig = null; val a79: getGameState = null; val a80: setGameDashboard = null; val a81: isGameDashboardSupported = null; val a82: game = null; val a83: mode = null; val a84: performance = null; val a85: battery = null; val a86: standard = null; val a87: custom = null; val a88: dashboard = null; val a89: overlay = null; val a90: tool = null; val a91: session = null; val a92: service = null; val a93: state = null; val a94: android = null; val a95: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: FEATURE_GAME_MODE = null; val a1: GameModes = null; val a2: GameModeManager = null; val a3: GameDashboardManager = null; val a4: isGameModeSupported = null; val a5: enableGameMode = null; val a6: disableGameMode = null; val a7: toggleGameMode = null; val a8: game_mode_config = null; val a9: game_overlay = null; val a10: performanceMode = null; val a11: batteryMode = null; val a12: standardMode = null; val a13: customMode = null; val a14: GameStateMode = null; val a15: GameplayInterruptible = null; val a16: GameplayUninterruptible = null; val a17: gameManager = null; val a18: dashboard = null; val a19: overlay = null; val a20: performance = null; val a21: battery = null; val a22: game = null; val a23: mode = null; val a24: android = null; val a25: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: FEATURE_GAME_MODE = null; val a1: GameModes = null; val a2: GameModeManager = null; val a3: GameDashboardManager = null; val a4: isGameModeSupported = null; val a5: enableGameMode = null; val a6: disableGameMode = null; val a7: toggleGameMode = null; val a8: game_mode_config = null; val a9: game_overlay = null; val a10: performanceMode = null; val a11: batteryMode = null; val a12: standardMode = null; val a13: customMode = null; val a14: GameStateMode = null; val a15: GameplayInterruptible = null; val a16: GameplayUninterruptible = null; val a17: gameManager = null; val a18: dashboard = null; val a19: overlay = null; val a20: performance = null; val a21: battery = null; val a22: game = null; val a23: mode = null; val a24: android = null; val a25: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun gamemode415JsSwiftGroovyObjc() {
        // v0.1.415 game mode audit: JS window dyes as before and GameManager stays plain, Swift GameManager stays plain, Groovy setGameMode dyes, ObjC GameManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = GameManager; const a1 = GameState; const a2 = GAME_MODE_PERFORMANCE; const a3 = game; const a4 = mode; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = GameManager; const a1 = GameState; const a2 = GAME_MODE_PERFORMANCE; const a3 = game; const a4 = mode; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = GameManager; const a1 = GameState; const a2 = GAME_MODE_PERFORMANCE; const a3 = game; const a4 = mode; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = GameManager; const a1 = GameState; const a2 = GAME_MODE_PERFORMANCE; const a3 = game; const a4 = mode; const a5 = window; const a6 = navigator; const a7 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: GameManager = x; let a1: GameState = x; let a2: GAME_MODE_PERFORMANCE = x; let a3: game = x; let a4: mode = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: GameManager = x; let a1: GameState = x; let a2: GAME_MODE_PERFORMANCE = x; let a3: game = x; let a4: mode = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: GameManager = x; let a1: GameState = x; let a2: GAME_MODE_PERFORMANCE = x; let a3: game = x; let a4: mode = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: GameManager = x; let a1: GameState = x; let a2: GAME_MODE_PERFORMANCE = x; let a3: game = x; let a4: mode = x; let a5: window = x; let a6: navigator = x; let a7: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: GameManager = x; var a1: GameState = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: game = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: GameManager = x; var a1: GameState = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: game = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: GameManager = x; var a1: GameState = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: game = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: GameManager = x; var a1: GameState = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: game = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("null", "InputDevice", "null", "PowerManager", "null", "BatteryManager", "null", "WindowManager", "null", "getMode", "null", "MODE_UNKNOWN", "null", "GameManager", "null", "GameState", "null", "GameMode", "null", "GameModeInfo", "null", "GameModeConfiguration", "null", "GameModeIntervention", "null", "GameDashboard", "null", "GameOverlay", "null", "GameTool", "null", "GameTools", "null", "GameSession", "null", "GameService", "null", "GamesService", "null", "GameStateListener", "null", "GameModeListener", "null", "GameModeCallback", "null", "GameDashboardOverlay", "null", "GameOptimization", "null", "GamePerformance", "null", "GameBatteryMode", "null", "GamePerformanceMode", "null", "GameStandardMode", "null", "GameCustomMode", "null", "GameModeConfig", "null", "GameInterventionConfig", "null", "GameModeSettings", "null", "GameDashboardSettings", "null", "GameOverlayService", "null", "GameManagerService", "null", "AndroidGame", "null", "getGameMode", "null", "setGameMode", "null", "setGameState", "null", "getGameModeInfo", "null", "updateGameModeConfiguration", "null", "getGameModeConfiguration", "null", "isGameModeEnabled", "null", "setGameModeEnabled", "null", "supportsBatteryGameMode", "null", "supportsPerformanceGameMode", "null", "supportsCustomGameMode", "null", "isGame", "null", "gameMode", "null", "gameState", "null", "selectedGameMode", "null", "downscaleFactor", "null", "fpsThrottle", "null", "isGameDashboardEnabled", "null", "openGameDashboard", "null", "showGameDashboard", "null", "hideGameDashboard", "null", "gameDashboard", "null", "gameOverlay", "null", "GAME_MODE_UNSUPPORTED", "null", "GAME_MODE_STANDARD", "null", "GAME_MODE_PERFORMANCE", "null", "GAME_MODE_BATTERY", "null", "GAME_MODE_CUSTOM", "null", "GAME_SERVICE", "null", "MANAGE_GAME_MODE", "null", "CATEGORY_GAME", "null", "FLAG_IS_GAME", "null", "MODE_NONE", "null", "MODE_CONTENT", "null", "MODE_GAMEPLAY_INTERRUPTIBLE", "null", "MODE_GAMEPLAY_UNINTERRUPTIBLE", "null", "GAME_MODE_CONFIG", "null", "GAME_DASHBOARD", "null", "GameOptimizationWidget", "null", "GameModeWidget", "null", "GameDashboardWidget", "null", "setGameModeConfig", "null", "getGameState", "null", "setGameDashboard", "null", "isGameDashboardSupported", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("Gamepad a0 = null; InputDevice a1 = null; PowerManager a2 = null; BatteryManager a3 = null; WindowManager a4 = null; getMode a5 = null; MODE_UNKNOWN a6 = null; GameManager a7 = null; GameState a8 = null; GameMode a9 = null; GameModeInfo a10 = null; GameModeConfiguration a11 = null; GameModeIntervention a12 = null; GameDashboard a13 = null; GameOverlay a14 = null; GameTool a15 = null; GameTools a16 = null; GameSession a17 = null; GameService a18 = null; GamesService a19 = null; GameStateListener a20 = null; GameModeListener a21 = null; GameModeCallback a22 = null; GameDashboardOverlay a23 = null; GameOptimization a24 = null; GamePerformance a25 = null; GameBatteryMode a26 = null; GamePerformanceMode a27 = null; GameStandardMode a28 = null; GameCustomMode a29 = null; GameModeConfig a30 = null; GameInterventionConfig a31 = null; GameModeSettings a32 = null; GameDashboardSettings a33 = null; GameOverlayService a34 = null; GameManagerService a35 = null; AndroidGame a36 = null; getGameMode a37 = null; setGameMode a38 = null; setGameState a39 = null; getGameModeInfo a40 = null; updateGameModeConfiguration a41 = null; getGameModeConfiguration a42 = null; isGameModeEnabled a43 = null; setGameModeEnabled a44 = null; supportsBatteryGameMode a45 = null; supportsPerformanceGameMode a46 = null; supportsCustomGameMode a47 = null; isGame a48 = null; gameMode a49 = null; gameState a50 = null; selectedGameMode a51 = null; downscaleFactor a52 = null; fpsThrottle a53 = null; isGameDashboardEnabled a54 = null; openGameDashboard a55 = null; showGameDashboard a56 = null; hideGameDashboard a57 = null; gameDashboard a58 = null; gameOverlay a59 = null; GAME_MODE_UNSUPPORTED a60 = null; GAME_MODE_STANDARD a61 = null; GAME_MODE_PERFORMANCE a62 = null; GAME_MODE_BATTERY a63 = null; GAME_MODE_CUSTOM a64 = null; GAME_SERVICE a65 = null; MANAGE_GAME_MODE a66 = null; CATEGORY_GAME a67 = null; FLAG_IS_GAME a68 = null; MODE_NONE a69 = null; MODE_CONTENT a70 = null; MODE_GAMEPLAY_INTERRUPTIBLE a71 = null; MODE_GAMEPLAY_UNINTERRUPTIBLE a72 = null; GAME_MODE_CONFIG a73 = null; GAME_DASHBOARD a74 = null; GameOptimizationWidget a75 = null; GameModeWidget a76 = null; GameDashboardWidget a77 = null; setGameModeConfig a78 = null; getGameState a79 = null; setGameDashboard a80 = null; isGameDashboardSupported a81 = null; game a82 = null; mode a83 = null; performance a84 = null; battery a85 = null; standard a86 = null; custom a87 = null; dashboard a88 = null; overlay a89 = null; tool a90 = null; session a91 = null; service a92 = null; state a93 = null; android a94 = null; androidx a95 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("Gamepad a0 = null; InputDevice a1 = null; PowerManager a2 = null; BatteryManager a3 = null; WindowManager a4 = null; getMode a5 = null; MODE_UNKNOWN a6 = null; GameManager a7 = null; GameState a8 = null; GameMode a9 = null; GameModeInfo a10 = null; GameModeConfiguration a11 = null; GameModeIntervention a12 = null; GameDashboard a13 = null; GameOverlay a14 = null; GameTool a15 = null; GameTools a16 = null; GameSession a17 = null; GameService a18 = null; GamesService a19 = null; GameStateListener a20 = null; GameModeListener a21 = null; GameModeCallback a22 = null; GameDashboardOverlay a23 = null; GameOptimization a24 = null; GamePerformance a25 = null; GameBatteryMode a26 = null; GamePerformanceMode a27 = null; GameStandardMode a28 = null; GameCustomMode a29 = null; GameModeConfig a30 = null; GameInterventionConfig a31 = null; GameModeSettings a32 = null; GameDashboardSettings a33 = null; GameOverlayService a34 = null; GameManagerService a35 = null; AndroidGame a36 = null; getGameMode a37 = null; setGameMode a38 = null; setGameState a39 = null; getGameModeInfo a40 = null; updateGameModeConfiguration a41 = null; getGameModeConfiguration a42 = null; isGameModeEnabled a43 = null; setGameModeEnabled a44 = null; supportsBatteryGameMode a45 = null; supportsPerformanceGameMode a46 = null; supportsCustomGameMode a47 = null; isGame a48 = null; gameMode a49 = null; gameState a50 = null; selectedGameMode a51 = null; downscaleFactor a52 = null; fpsThrottle a53 = null; isGameDashboardEnabled a54 = null; openGameDashboard a55 = null; showGameDashboard a56 = null; hideGameDashboard a57 = null; gameDashboard a58 = null; gameOverlay a59 = null; GAME_MODE_UNSUPPORTED a60 = null; GAME_MODE_STANDARD a61 = null; GAME_MODE_PERFORMANCE a62 = null; GAME_MODE_BATTERY a63 = null; GAME_MODE_CUSTOM a64 = null; GAME_SERVICE a65 = null; MANAGE_GAME_MODE a66 = null; CATEGORY_GAME a67 = null; FLAG_IS_GAME a68 = null; MODE_NONE a69 = null; MODE_CONTENT a70 = null; MODE_GAMEPLAY_INTERRUPTIBLE a71 = null; MODE_GAMEPLAY_UNINTERRUPTIBLE a72 = null; GAME_MODE_CONFIG a73 = null; GAME_DASHBOARD a74 = null; GameOptimizationWidget a75 = null; GameModeWidget a76 = null; GameDashboardWidget a77 = null; setGameModeConfig a78 = null; getGameState a79 = null; setGameDashboard a80 = null; isGameDashboardSupported a81 = null; game a82 = null; mode a83 = null; performance a84 = null; battery a85 = null; standard a86 = null; custom a87 = null; dashboard a88 = null; overlay a89 = null; tool a90 = null; session a91 = null; service a92 = null; state a93 = null; android a94 = null; androidx a95 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("FEATURE_GAME_MODE a0 = null; GameModes a1 = null; GameModeManager a2 = null; GameDashboardManager a3 = null; isGameModeSupported a4 = null; enableGameMode a5 = null; disableGameMode a6 = null; toggleGameMode a7 = null; game_mode_config a8 = null; game_overlay a9 = null; performanceMode a10 = null; batteryMode a11 = null; standardMode a12 = null; customMode a13 = null; GameStateMode a14 = null; GameplayInterruptible a15 = null; GameplayUninterruptible a16 = null; gameManager a17 = null; dashboard a18 = null; overlay a19 = null; performance a20 = null; battery a21 = null; game a22 = null; mode a23 = null; android a24 = null; androidx a25 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("FEATURE_GAME_MODE a0 = null; GameModes a1 = null; GameModeManager a2 = null; GameDashboardManager a3 = null; isGameModeSupported a4 = null; enableGameMode a5 = null; disableGameMode a6 = null; toggleGameMode a7 = null; game_mode_config a8 = null; game_overlay a9 = null; performanceMode a10 = null; batteryMode a11 = null; standardMode a12 = null; customMode a13 = null; GameStateMode a14 = null; GameplayInterruptible a15 = null; GameplayUninterruptible a16 = null; gameManager a17 = null; dashboard a18 = null; overlay a19 = null; performance a20 = null; battery a21 = null; game a22 = null; mode a23 = null; android a24 = null; androidx a25 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("GameManager *a0 = nil; GameState *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; game *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("GameManager *a0 = nil; GameState *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; game *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("GameManager *a0 = nil; GameState *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; game *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("GameManager *a0 = nil; GameState *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; game *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun gamemode415DartCsHtmlPythonConfirm() {
        // v0.1.415 game mode audit: Dart ImagePicker dyes as before and GameManager stays plain, C# FileOpenPicker dyes as before; HTML data-gamemode and gamemode dye as before, Python GameManager stays plain and Tk dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: GameManager = x; var a1: GameState = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: game = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: GameManager = x; var a1: GameState = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: game = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: GameManager = x; var a1: GameState = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: game = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: GameManager = x; var a1: GameState = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: game = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("GameManager a0 = null; GameState a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; game a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("GameManager a0 = null; GameState a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; game a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("GameManager a0 = null; GameState a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; game a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("GameManager a0 = null; GameState a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; game a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-gamemode", "gamemode", "</div", "<script", "</script"),
            keywords("<div data-gamemode=\"secret\" gamemode=\"x\"></div><script>const a = game;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-gamemode=\"secret\" gamemode=\"x\"></div><script>const a = game;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-gamemode", "gamemode", "</div", "<script", "</script"),
            keywords("<div data-gamemode=\"secret\" gamemode=\"x\"></div><script>const a = game;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-gamemode=\"secret\" gamemode=\"x\"></div><script>const a = game;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = GameManager\nb = GameState\nc = game\nd = mode\ne = Gamepad\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = GameManager\nb = GameState\nc = game\nd = mode\ne = Gamepad\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = GameManager\nb = GameState\nc = game\nd = mode\ne = Gamepad\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = GameManager\nb = GameState\nc = game\nd = mode\ne = Gamepad\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: GameModeScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: GameModeScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 415\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 415\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 415\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 415\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = GameModeScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = GameModeScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 415; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 415; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 415\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 415\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 415\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 415\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 415; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 415; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 415; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 415; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: GameModeScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: GameModeScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 415\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 415\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 415\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 415\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = GameModeScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = GameModeScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 415; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 415; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 415\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 415\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 415\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 415\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 415; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 415; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 415; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 415; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("GameModeScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("GameModeScreen true", SyntaxLanguage.PLAIN)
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
            keywords("GameModeScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("GameModeScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
