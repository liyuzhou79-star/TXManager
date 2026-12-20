package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageQuickTileTest: quicktile audit tests
 * in v0.1.395 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageQuickTileTest {

    @Test
    fun quicktile395KotlinJavaScala() {
        // v0.1.395 quicktile audit: Kotlin qsTile and requestAddTileService, Java Tile, Scala qsTile, TileService dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "TileService", "val", "Tile", "val", "ControlsProviderService", "val", "Control", "val", "ControlTemplate", "val", "ToggleTemplate", "val", "RangeTemplate", "val", "DeviceTypes", "val", "ControlButton", "val", "qsTile", "val", "val", "val", "StatusBarManager", "val", "val", "val", "val", "StatelessBuilder", "val", "StatefulBuilder", "val", "StatelessTemplate", "val", "TemperatureControlTemplate", "val", "ToggleRangeTemplate", "val", "ControlAction", "val", "BooleanAction", "val", "FloatAction", "val", "ModeAction", "val", "CommandAction", "val", "onTileAdded", "val", "onTileRemoved", "val", "onStartListening", "val", "onStopListening", "val", "updateTile", "val", "startActivityAndCollapse", "val", "unlockAndRun", "val", "getQsTile", "val", "requestAddTileService", "val", "requestListeningState", "val", "expandNotificationsPanel", "val", "expandSettingsPanel", "val", "collapsePanels", "val", "createPublisherForAllAvailable", "val", "createPublisherFor", "val", "performControlAction", "val", "getSubtitle", "val", "setSubtitle", "val", "getStateDescription", "val", "setStateDescription", "val", "setStructure", "val", "setZone", "val", "setControlTemplate", "val", "setCustomIcon", "val", "setCustomColor", "val", "setAuthRequired", "val", "setDeviceType", "val", "setAppIntent", "val", "getControlId", "val", "getStructure", "val", "getZone", "val", "getDeviceType", "val", "getCustomIcon", "val", "getCustomColor", "val", "isAuthRequired", "val", "getAppIntent", "val", "getControlTemplate", "val", "getNewState", "val", "getNewValue", "val", "getNewMode", "val", "getCommand", "val", "getMinValue", "val", "getMaxValue", "val", "getCurrentValue", "val", "getStepValue", "val", "getFormatString", "val", "getButton", "val", "getCurrentMode", "val", "getCurrentActiveMode", "val", "getModes", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: TileService = x; val a1: Tile = x; val a2: ControlsProviderService = x; val a3: Control = x; val a4: ControlTemplate = x; val a5: ToggleTemplate = x; val a6: RangeTemplate = x; val a7: DeviceTypes = x; val a8: ControlButton = x; val a9: qsTile = x; val a10: QuickSettingsTile = x; val a11: TileServiceCompat = x; val a12: StatusBarManager = x; val a13: StatusBarPanel = x; val a14: ControlsPanel = x; val a15: DeviceControls = x; val a16: StatelessBuilder = x; val a17: StatefulBuilder = x; val a18: StatelessTemplate = x; val a19: TemperatureControlTemplate = x; val a20: ToggleRangeTemplate = x; val a21: ControlAction = x; val a22: BooleanAction = x; val a23: FloatAction = x; val a24: ModeAction = x; val a25: CommandAction = x; val a26: onTileAdded = x; val a27: onTileRemoved = x; val a28: onStartListening = x; val a29: onStopListening = x; val a30: updateTile = x; val a31: startActivityAndCollapse = x; val a32: unlockAndRun = x; val a33: getQsTile = x; val a34: requestAddTileService = x; val a35: requestListeningState = x; val a36: expandNotificationsPanel = x; val a37: expandSettingsPanel = x; val a38: collapsePanels = x; val a39: createPublisherForAllAvailable = x; val a40: createPublisherFor = x; val a41: performControlAction = x; val a42: getSubtitle = x; val a43: setSubtitle = x; val a44: getStateDescription = x; val a45: setStateDescription = x; val a46: setStructure = x; val a47: setZone = x; val a48: setControlTemplate = x; val a49: setCustomIcon = x; val a50: setCustomColor = x; val a51: setAuthRequired = x; val a52: setDeviceType = x; val a53: setAppIntent = x; val a54: getControlId = x; val a55: getStructure = x; val a56: getZone = x; val a57: getDeviceType = x; val a58: getCustomIcon = x; val a59: getCustomColor = x; val a60: isAuthRequired = x; val a61: getAppIntent = x; val a62: getControlTemplate = x; val a63: getNewState = x; val a64: getNewValue = x; val a65: getNewMode = x; val a66: getCommand = x; val a67: getMinValue = x; val a68: getMaxValue = x; val a69: getCurrentValue = x; val a70: getStepValue = x; val a71: getFormatString = x; val a72: getButton = x; val a73: getCurrentMode = x; val a74: getCurrentActiveMode = x; val a75: getModes = x; val a76: tile = x; val a77: control = x; val a78: panel = x; val a79: android = x; val a80: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: TileService = x; val a1: Tile = x; val a2: ControlsProviderService = x; val a3: Control = x; val a4: ControlTemplate = x; val a5: ToggleTemplate = x; val a6: RangeTemplate = x; val a7: DeviceTypes = x; val a8: ControlButton = x; val a9: qsTile = x; val a10: QuickSettingsTile = x; val a11: TileServiceCompat = x; val a12: StatusBarManager = x; val a13: StatusBarPanel = x; val a14: ControlsPanel = x; val a15: DeviceControls = x; val a16: StatelessBuilder = x; val a17: StatefulBuilder = x; val a18: StatelessTemplate = x; val a19: TemperatureControlTemplate = x; val a20: ToggleRangeTemplate = x; val a21: ControlAction = x; val a22: BooleanAction = x; val a23: FloatAction = x; val a24: ModeAction = x; val a25: CommandAction = x; val a26: onTileAdded = x; val a27: onTileRemoved = x; val a28: onStartListening = x; val a29: onStopListening = x; val a30: updateTile = x; val a31: startActivityAndCollapse = x; val a32: unlockAndRun = x; val a33: getQsTile = x; val a34: requestAddTileService = x; val a35: requestListeningState = x; val a36: expandNotificationsPanel = x; val a37: expandSettingsPanel = x; val a38: collapsePanels = x; val a39: createPublisherForAllAvailable = x; val a40: createPublisherFor = x; val a41: performControlAction = x; val a42: getSubtitle = x; val a43: setSubtitle = x; val a44: getStateDescription = x; val a45: setStateDescription = x; val a46: setStructure = x; val a47: setZone = x; val a48: setControlTemplate = x; val a49: setCustomIcon = x; val a50: setCustomColor = x; val a51: setAuthRequired = x; val a52: setDeviceType = x; val a53: setAppIntent = x; val a54: getControlId = x; val a55: getStructure = x; val a56: getZone = x; val a57: getDeviceType = x; val a58: getCustomIcon = x; val a59: getCustomColor = x; val a60: isAuthRequired = x; val a61: getAppIntent = x; val a62: getControlTemplate = x; val a63: getNewState = x; val a64: getNewValue = x; val a65: getNewMode = x; val a66: getCommand = x; val a67: getMinValue = x; val a68: getMaxValue = x; val a69: getCurrentValue = x; val a70: getStepValue = x; val a71: getFormatString = x; val a72: getButton = x; val a73: getCurrentMode = x; val a74: getCurrentActiveMode = x; val a75: getModes = x; val a76: tile = x; val a77: control = x; val a78: panel = x; val a79: android = x; val a80: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "ACTION_QS_TILE", "val", "ACTION_QS_TILE_PREFERENCES", "val", "META_DATA_ACTIVE_TILE", "val", "META_DATA_TOGGLEABLE_TILE", "val", "TOGGLEABLE_TILE", "val", "ACTION_ADD_CONTROL", "val", "META_DATA_PANEL_ACTIVITY", "val", "EXTRA_USE_PANEL", "val", "STATE_ACTIVE", "val", "STATE_INACTIVE", "val", "STATE_UNAVAILABLE", "val", "STATUS_OK", "val", "STATUS_NOT_FOUND", "val", "STATUS_ERROR", "val", "STATUS_DISABLED", "val", "STATUS_UNKNOWN", "val", "RESPONSE_OK", "val", "RESPONSE_FAIL", "val", "RESPONSE_UNKNOWN", "val", "TILE_ADD_REQUEST_RESULT_TILE_ADDED", "val", "TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED", "val", "TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED", "val", "TILE_ADD_REQUEST_ERROR_NOT_CURRENT_USER", "val", "TILE_ADD_REQUEST_ERROR_BAD_COMPONENT", "val", "TILE_ADD_REQUEST_ERROR_MISMATCHED_PACKAGE", "val", "TILE_ADD_REQUEST_ERROR_REQUEST_IN_PROGRESS", "val", "TILE_ADD_REQUEST_ERROR_APP_NOT_IN_FOREGROUND", "val", "TILE_ADD_REQUEST_ERROR_NO_STATUS_BAR_SERVICE", "val", "MODE_UNKNOWN", "val", "MODE_OFF", "val", "MODE_HEAT", "val", "MODE_COOL", "val", "MODE_HEAT_COOL", "val", "MODE_ECO", "val", "FLAG_MODE_OFF", "val", "FLAG_MODE_HEAT", "val", "FLAG_MODE_COOL", "val", "FLAG_MODE_HEAT_COOL", "val", "FLAG_MODE_ECO", "val", "TYPE_GENERIC_ON_OFF", "val", "TYPE_GENERIC_START_STOP", "val", "TYPE_GENERIC_LOCK_UNLOCK", "val", "TYPE_GENERIC_OPEN_CLOSE", "val", "TYPE_GENERIC_ARM_DISARM", "val", "TYPE_GENERIC_TEMP_SETTING", "val", "TYPE_GENERIC_RANGE", "val", "TYPE_LIGHT", "val", "TYPE_OUTLET", "val", "TYPE_SWITCH", "val", "TYPE_THERMOSTAT", "val", "TYPE_FAN", "val", "val", "TYPE_HEATER", "val", "TYPE_CAMERA", "val", "TYPE_DOOR", "val", "TYPE_GARAGE", "val", "TYPE_LOCK", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "TYPE_SENSOR", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "DISABLE_EXPAND", "val", "DISABLE_NOTIFICATION_ICONS", "val", "DISABLE_NOTIFICATION_ALERTS", "val", "DISABLE_SYSTEM_INFO", "val", "DISABLE_HOME", "val", "DISABLE_BACK", "val", "DISABLE_RECENT", "val", "DISABLE_CLOCK", "val", "DISABLE_SEARCH", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: ACTION_QS_TILE = x; val a1: ACTION_QS_TILE_PREFERENCES = x; val a2: META_DATA_ACTIVE_TILE = x; val a3: META_DATA_TOGGLEABLE_TILE = x; val a4: TOGGLEABLE_TILE = x; val a5: ACTION_ADD_CONTROL = x; val a6: META_DATA_PANEL_ACTIVITY = x; val a7: EXTRA_USE_PANEL = x; val a8: STATE_ACTIVE = x; val a9: STATE_INACTIVE = x; val a10: STATE_UNAVAILABLE = x; val a11: STATUS_OK = x; val a12: STATUS_NOT_FOUND = x; val a13: STATUS_ERROR = x; val a14: STATUS_DISABLED = x; val a15: STATUS_UNKNOWN = x; val a16: RESPONSE_OK = x; val a17: RESPONSE_FAIL = x; val a18: RESPONSE_UNKNOWN = x; val a19: TILE_ADD_REQUEST_RESULT_TILE_ADDED = x; val a20: TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED = x; val a21: TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED = x; val a22: TILE_ADD_REQUEST_ERROR_NOT_CURRENT_USER = x; val a23: TILE_ADD_REQUEST_ERROR_BAD_COMPONENT = x; val a24: TILE_ADD_REQUEST_ERROR_MISMATCHED_PACKAGE = x; val a25: TILE_ADD_REQUEST_ERROR_REQUEST_IN_PROGRESS = x; val a26: TILE_ADD_REQUEST_ERROR_APP_NOT_IN_FOREGROUND = x; val a27: TILE_ADD_REQUEST_ERROR_NO_STATUS_BAR_SERVICE = x; val a28: MODE_UNKNOWN = x; val a29: MODE_OFF = x; val a30: MODE_HEAT = x; val a31: MODE_COOL = x; val a32: MODE_HEAT_COOL = x; val a33: MODE_ECO = x; val a34: FLAG_MODE_OFF = x; val a35: FLAG_MODE_HEAT = x; val a36: FLAG_MODE_COOL = x; val a37: FLAG_MODE_HEAT_COOL = x; val a38: FLAG_MODE_ECO = x; val a39: TYPE_GENERIC_ON_OFF = x; val a40: TYPE_GENERIC_START_STOP = x; val a41: TYPE_GENERIC_LOCK_UNLOCK = x; val a42: TYPE_GENERIC_OPEN_CLOSE = x; val a43: TYPE_GENERIC_ARM_DISARM = x; val a44: TYPE_GENERIC_TEMP_SETTING = x; val a45: TYPE_GENERIC_RANGE = x; val a46: TYPE_LIGHT = x; val a47: TYPE_OUTLET = x; val a48: TYPE_SWITCH = x; val a49: TYPE_THERMOSTAT = x; val a50: TYPE_FAN = x; val a51: TYPE_AIR_CONDITIONER = x; val a52: TYPE_HEATER = x; val a53: TYPE_CAMERA = x; val a54: TYPE_DOOR = x; val a55: TYPE_GARAGE = x; val a56: TYPE_LOCK = x; val a57: TYPE_WINDOW = x; val a58: TYPE_BLINDS = x; val a59: TYPE_CURTAIN = x; val a60: TYPE_TV = x; val a61: TYPE_REMOTE_CONTROL = x; val a62: TYPE_REFRIGERATOR = x; val a63: TYPE_WASHER = x; val a64: TYPE_DRYER = x; val a65: TYPE_DISHWASHER = x; val a66: TYPE_OVEN = x; val a67: TYPE_MICROWAVE = x; val a68: TYPE_COFFEE_MAKER = x; val a69: TYPE_KETTLE = x; val a70: TYPE_VACUUM = x; val a71: TYPE_MOWER = x; val a72: TYPE_SPRINKLER = x; val a73: TYPE_SHOWER = x; val a74: TYPE_TOILET = x; val a75: TYPE_FAUCET = x; val a76: TYPE_VALVE = x; val a77: TYPE_SENSOR = x; val a78: TYPE_MOTION_SENSOR = x; val a79: TYPE_TEMPERATURE_SENSOR = x; val a80: TYPE_HUMIDITY_SENSOR = x; val a81: TYPE_LIGHT_SENSOR = x; val a82: TYPE_SMOKE_DETECTOR = x; val a83: TYPE_CARBON_MONOXIDE_DETECTOR = x; val a84: TYPE_WATER_LEAK_DETECTOR = x; val a85: TYPE_AIR_QUALITY_SENSOR = x; val a86: TYPE_SECURITY_SYSTEM = x; val a87: TYPE_SET_TOP_BOX = x; val a88: TYPE_STREAMING_BOX = x; val a89: TYPE_GAME_CONSOLE = x; val a90: TYPE_ROUTER = x; val a91: TYPE_HUB = x; val a92: DISABLE_NONE = x; val a93: DISABLE_EXPAND = x; val a94: DISABLE_NOTIFICATION_ICONS = x; val a95: DISABLE_NOTIFICATION_ALERTS = x; val a96: DISABLE_SYSTEM_INFO = x; val a97: DISABLE_HOME = x; val a98: DISABLE_BACK = x; val a99: DISABLE_RECENT = x; val a100: DISABLE_CLOCK = x; val a101: DISABLE_SEARCH = x; val a102: tile = x; val a103: control = x; val a104: panel = x; val a105: android = x; val a106: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ACTION_QS_TILE = x; val a1: ACTION_QS_TILE_PREFERENCES = x; val a2: META_DATA_ACTIVE_TILE = x; val a3: META_DATA_TOGGLEABLE_TILE = x; val a4: TOGGLEABLE_TILE = x; val a5: ACTION_ADD_CONTROL = x; val a6: META_DATA_PANEL_ACTIVITY = x; val a7: EXTRA_USE_PANEL = x; val a8: STATE_ACTIVE = x; val a9: STATE_INACTIVE = x; val a10: STATE_UNAVAILABLE = x; val a11: STATUS_OK = x; val a12: STATUS_NOT_FOUND = x; val a13: STATUS_ERROR = x; val a14: STATUS_DISABLED = x; val a15: STATUS_UNKNOWN = x; val a16: RESPONSE_OK = x; val a17: RESPONSE_FAIL = x; val a18: RESPONSE_UNKNOWN = x; val a19: TILE_ADD_REQUEST_RESULT_TILE_ADDED = x; val a20: TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED = x; val a21: TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED = x; val a22: TILE_ADD_REQUEST_ERROR_NOT_CURRENT_USER = x; val a23: TILE_ADD_REQUEST_ERROR_BAD_COMPONENT = x; val a24: TILE_ADD_REQUEST_ERROR_MISMATCHED_PACKAGE = x; val a25: TILE_ADD_REQUEST_ERROR_REQUEST_IN_PROGRESS = x; val a26: TILE_ADD_REQUEST_ERROR_APP_NOT_IN_FOREGROUND = x; val a27: TILE_ADD_REQUEST_ERROR_NO_STATUS_BAR_SERVICE = x; val a28: MODE_UNKNOWN = x; val a29: MODE_OFF = x; val a30: MODE_HEAT = x; val a31: MODE_COOL = x; val a32: MODE_HEAT_COOL = x; val a33: MODE_ECO = x; val a34: FLAG_MODE_OFF = x; val a35: FLAG_MODE_HEAT = x; val a36: FLAG_MODE_COOL = x; val a37: FLAG_MODE_HEAT_COOL = x; val a38: FLAG_MODE_ECO = x; val a39: TYPE_GENERIC_ON_OFF = x; val a40: TYPE_GENERIC_START_STOP = x; val a41: TYPE_GENERIC_LOCK_UNLOCK = x; val a42: TYPE_GENERIC_OPEN_CLOSE = x; val a43: TYPE_GENERIC_ARM_DISARM = x; val a44: TYPE_GENERIC_TEMP_SETTING = x; val a45: TYPE_GENERIC_RANGE = x; val a46: TYPE_LIGHT = x; val a47: TYPE_OUTLET = x; val a48: TYPE_SWITCH = x; val a49: TYPE_THERMOSTAT = x; val a50: TYPE_FAN = x; val a51: TYPE_AIR_CONDITIONER = x; val a52: TYPE_HEATER = x; val a53: TYPE_CAMERA = x; val a54: TYPE_DOOR = x; val a55: TYPE_GARAGE = x; val a56: TYPE_LOCK = x; val a57: TYPE_WINDOW = x; val a58: TYPE_BLINDS = x; val a59: TYPE_CURTAIN = x; val a60: TYPE_TV = x; val a61: TYPE_REMOTE_CONTROL = x; val a62: TYPE_REFRIGERATOR = x; val a63: TYPE_WASHER = x; val a64: TYPE_DRYER = x; val a65: TYPE_DISHWASHER = x; val a66: TYPE_OVEN = x; val a67: TYPE_MICROWAVE = x; val a68: TYPE_COFFEE_MAKER = x; val a69: TYPE_KETTLE = x; val a70: TYPE_VACUUM = x; val a71: TYPE_MOWER = x; val a72: TYPE_SPRINKLER = x; val a73: TYPE_SHOWER = x; val a74: TYPE_TOILET = x; val a75: TYPE_FAUCET = x; val a76: TYPE_VALVE = x; val a77: TYPE_SENSOR = x; val a78: TYPE_MOTION_SENSOR = x; val a79: TYPE_TEMPERATURE_SENSOR = x; val a80: TYPE_HUMIDITY_SENSOR = x; val a81: TYPE_LIGHT_SENSOR = x; val a82: TYPE_SMOKE_DETECTOR = x; val a83: TYPE_CARBON_MONOXIDE_DETECTOR = x; val a84: TYPE_WATER_LEAK_DETECTOR = x; val a85: TYPE_AIR_QUALITY_SENSOR = x; val a86: TYPE_SECURITY_SYSTEM = x; val a87: TYPE_SET_TOP_BOX = x; val a88: TYPE_STREAMING_BOX = x; val a89: TYPE_GAME_CONSOLE = x; val a90: TYPE_ROUTER = x; val a91: TYPE_HUB = x; val a92: DISABLE_NONE = x; val a93: DISABLE_EXPAND = x; val a94: DISABLE_NOTIFICATION_ICONS = x; val a95: DISABLE_NOTIFICATION_ALERTS = x; val a96: DISABLE_SYSTEM_INFO = x; val a97: DISABLE_HOME = x; val a98: DISABLE_BACK = x; val a99: DISABLE_RECENT = x; val a100: DISABLE_CLOCK = x; val a101: DISABLE_SEARCH = x; val a102: tile = x; val a103: control = x; val a104: panel = x; val a105: android = x; val a106: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("TileService", "null", "Tile", "null", "ControlsProviderService", "null", "Control", "null", "ControlTemplate", "null", "ToggleTemplate", "null", "RangeTemplate", "null", "DeviceTypes", "null", "ControlButton", "null", "qsTile", "null", "null", "null", "StatusBarManager", "null", "null", "null", "null", "StatelessBuilder", "null", "StatefulBuilder", "null", "StatelessTemplate", "null", "TemperatureControlTemplate", "null", "ToggleRangeTemplate", "null", "ControlAction", "null", "BooleanAction", "null", "FloatAction", "null", "ModeAction", "null", "CommandAction", "null", "onTileAdded", "null", "onTileRemoved", "null", "onStartListening", "null", "onStopListening", "null", "updateTile", "null", "startActivityAndCollapse", "null", "unlockAndRun", "null", "getQsTile", "null", "requestAddTileService", "null", "requestListeningState", "null", "expandNotificationsPanel", "null", "expandSettingsPanel", "null", "collapsePanels", "null", "createPublisherForAllAvailable", "null", "createPublisherFor", "null", "performControlAction", "null", "getSubtitle", "null", "setSubtitle", "null", "getStateDescription", "null", "setStateDescription", "null", "setStructure", "null", "setZone", "null", "setControlTemplate", "null", "setCustomIcon", "null", "setCustomColor", "null", "setAuthRequired", "null", "setDeviceType", "null", "setAppIntent", "null", "getControlId", "null", "getStructure", "null", "getZone", "null", "getDeviceType", "null", "getCustomIcon", "null", "getCustomColor", "null", "isAuthRequired", "null", "getAppIntent", "null", "getControlTemplate", "null", "getNewState", "null", "getNewValue", "null", "getNewMode", "null", "getCommand", "null", "getMinValue", "null", "getMaxValue", "null", "getCurrentValue", "null", "getStepValue", "null", "getFormatString", "null", "getButton", "null", "getCurrentMode", "null", "getCurrentActiveMode", "null", "getModes", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("TileService a0 = null; Tile a1 = null; ControlsProviderService a2 = null; Control a3 = null; ControlTemplate a4 = null; ToggleTemplate a5 = null; RangeTemplate a6 = null; DeviceTypes a7 = null; ControlButton a8 = null; qsTile a9 = null; QuickSettingsTile a10 = null; TileServiceCompat a11 = null; StatusBarManager a12 = null; StatusBarPanel a13 = null; ControlsPanel a14 = null; DeviceControls a15 = null; StatelessBuilder a16 = null; StatefulBuilder a17 = null; StatelessTemplate a18 = null; TemperatureControlTemplate a19 = null; ToggleRangeTemplate a20 = null; ControlAction a21 = null; BooleanAction a22 = null; FloatAction a23 = null; ModeAction a24 = null; CommandAction a25 = null; onTileAdded a26 = null; onTileRemoved a27 = null; onStartListening a28 = null; onStopListening a29 = null; updateTile a30 = null; startActivityAndCollapse a31 = null; unlockAndRun a32 = null; getQsTile a33 = null; requestAddTileService a34 = null; requestListeningState a35 = null; expandNotificationsPanel a36 = null; expandSettingsPanel a37 = null; collapsePanels a38 = null; createPublisherForAllAvailable a39 = null; createPublisherFor a40 = null; performControlAction a41 = null; getSubtitle a42 = null; setSubtitle a43 = null; getStateDescription a44 = null; setStateDescription a45 = null; setStructure a46 = null; setZone a47 = null; setControlTemplate a48 = null; setCustomIcon a49 = null; setCustomColor a50 = null; setAuthRequired a51 = null; setDeviceType a52 = null; setAppIntent a53 = null; getControlId a54 = null; getStructure a55 = null; getZone a56 = null; getDeviceType a57 = null; getCustomIcon a58 = null; getCustomColor a59 = null; isAuthRequired a60 = null; getAppIntent a61 = null; getControlTemplate a62 = null; getNewState a63 = null; getNewValue a64 = null; getNewMode a65 = null; getCommand a66 = null; getMinValue a67 = null; getMaxValue a68 = null; getCurrentValue a69 = null; getStepValue a70 = null; getFormatString a71 = null; getButton a72 = null; getCurrentMode a73 = null; getCurrentActiveMode a74 = null; getModes a75 = null; tile a76 = null; control a77 = null; panel a78 = null; android a79 = null; androidx a80 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("TileService a0 = null; Tile a1 = null; ControlsProviderService a2 = null; Control a3 = null; ControlTemplate a4 = null; ToggleTemplate a5 = null; RangeTemplate a6 = null; DeviceTypes a7 = null; ControlButton a8 = null; qsTile a9 = null; QuickSettingsTile a10 = null; TileServiceCompat a11 = null; StatusBarManager a12 = null; StatusBarPanel a13 = null; ControlsPanel a14 = null; DeviceControls a15 = null; StatelessBuilder a16 = null; StatefulBuilder a17 = null; StatelessTemplate a18 = null; TemperatureControlTemplate a19 = null; ToggleRangeTemplate a20 = null; ControlAction a21 = null; BooleanAction a22 = null; FloatAction a23 = null; ModeAction a24 = null; CommandAction a25 = null; onTileAdded a26 = null; onTileRemoved a27 = null; onStartListening a28 = null; onStopListening a29 = null; updateTile a30 = null; startActivityAndCollapse a31 = null; unlockAndRun a32 = null; getQsTile a33 = null; requestAddTileService a34 = null; requestListeningState a35 = null; expandNotificationsPanel a36 = null; expandSettingsPanel a37 = null; collapsePanels a38 = null; createPublisherForAllAvailable a39 = null; createPublisherFor a40 = null; performControlAction a41 = null; getSubtitle a42 = null; setSubtitle a43 = null; getStateDescription a44 = null; setStateDescription a45 = null; setStructure a46 = null; setZone a47 = null; setControlTemplate a48 = null; setCustomIcon a49 = null; setCustomColor a50 = null; setAuthRequired a51 = null; setDeviceType a52 = null; setAppIntent a53 = null; getControlId a54 = null; getStructure a55 = null; getZone a56 = null; getDeviceType a57 = null; getCustomIcon a58 = null; getCustomColor a59 = null; isAuthRequired a60 = null; getAppIntent a61 = null; getControlTemplate a62 = null; getNewState a63 = null; getNewValue a64 = null; getNewMode a65 = null; getCommand a66 = null; getMinValue a67 = null; getMaxValue a68 = null; getCurrentValue a69 = null; getStepValue a70 = null; getFormatString a71 = null; getButton a72 = null; getCurrentMode a73 = null; getCurrentActiveMode a74 = null; getModes a75 = null; tile a76 = null; control a77 = null; panel a78 = null; android a79 = null; androidx a80 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("ACTION_QS_TILE", "null", "ACTION_QS_TILE_PREFERENCES", "null", "META_DATA_ACTIVE_TILE", "null", "META_DATA_TOGGLEABLE_TILE", "null", "TOGGLEABLE_TILE", "null", "ACTION_ADD_CONTROL", "null", "META_DATA_PANEL_ACTIVITY", "null", "EXTRA_USE_PANEL", "null", "STATE_ACTIVE", "null", "STATE_INACTIVE", "null", "STATE_UNAVAILABLE", "null", "STATUS_OK", "null", "STATUS_NOT_FOUND", "null", "STATUS_ERROR", "null", "STATUS_DISABLED", "null", "STATUS_UNKNOWN", "null", "RESPONSE_OK", "null", "RESPONSE_FAIL", "null", "RESPONSE_UNKNOWN", "null", "TILE_ADD_REQUEST_RESULT_TILE_ADDED", "null", "TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED", "null", "TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED", "null", "TILE_ADD_REQUEST_ERROR_NOT_CURRENT_USER", "null", "TILE_ADD_REQUEST_ERROR_BAD_COMPONENT", "null", "TILE_ADD_REQUEST_ERROR_MISMATCHED_PACKAGE", "null", "TILE_ADD_REQUEST_ERROR_REQUEST_IN_PROGRESS", "null", "TILE_ADD_REQUEST_ERROR_APP_NOT_IN_FOREGROUND", "null", "TILE_ADD_REQUEST_ERROR_NO_STATUS_BAR_SERVICE", "null", "MODE_UNKNOWN", "null", "MODE_OFF", "null", "MODE_HEAT", "null", "MODE_COOL", "null", "MODE_HEAT_COOL", "null", "MODE_ECO", "null", "FLAG_MODE_OFF", "null", "FLAG_MODE_HEAT", "null", "FLAG_MODE_COOL", "null", "FLAG_MODE_HEAT_COOL", "null", "FLAG_MODE_ECO", "null", "TYPE_GENERIC_ON_OFF", "null", "TYPE_GENERIC_START_STOP", "null", "TYPE_GENERIC_LOCK_UNLOCK", "null", "TYPE_GENERIC_OPEN_CLOSE", "null", "TYPE_GENERIC_ARM_DISARM", "null", "TYPE_GENERIC_TEMP_SETTING", "null", "TYPE_GENERIC_RANGE", "null", "TYPE_LIGHT", "null", "TYPE_OUTLET", "null", "TYPE_SWITCH", "null", "TYPE_THERMOSTAT", "null", "TYPE_FAN", "null", "null", "TYPE_HEATER", "null", "TYPE_CAMERA", "null", "TYPE_DOOR", "null", "TYPE_GARAGE", "null", "TYPE_LOCK", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "TYPE_SENSOR", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "DISABLE_EXPAND", "null", "DISABLE_NOTIFICATION_ICONS", "null", "DISABLE_NOTIFICATION_ALERTS", "null", "DISABLE_SYSTEM_INFO", "null", "DISABLE_HOME", "null", "DISABLE_BACK", "null", "DISABLE_RECENT", "null", "DISABLE_CLOCK", "null", "DISABLE_SEARCH", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("ACTION_QS_TILE a0 = null; ACTION_QS_TILE_PREFERENCES a1 = null; META_DATA_ACTIVE_TILE a2 = null; META_DATA_TOGGLEABLE_TILE a3 = null; TOGGLEABLE_TILE a4 = null; ACTION_ADD_CONTROL a5 = null; META_DATA_PANEL_ACTIVITY a6 = null; EXTRA_USE_PANEL a7 = null; STATE_ACTIVE a8 = null; STATE_INACTIVE a9 = null; STATE_UNAVAILABLE a10 = null; STATUS_OK a11 = null; STATUS_NOT_FOUND a12 = null; STATUS_ERROR a13 = null; STATUS_DISABLED a14 = null; STATUS_UNKNOWN a15 = null; RESPONSE_OK a16 = null; RESPONSE_FAIL a17 = null; RESPONSE_UNKNOWN a18 = null; TILE_ADD_REQUEST_RESULT_TILE_ADDED a19 = null; TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED a20 = null; TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED a21 = null; TILE_ADD_REQUEST_ERROR_NOT_CURRENT_USER a22 = null; TILE_ADD_REQUEST_ERROR_BAD_COMPONENT a23 = null; TILE_ADD_REQUEST_ERROR_MISMATCHED_PACKAGE a24 = null; TILE_ADD_REQUEST_ERROR_REQUEST_IN_PROGRESS a25 = null; TILE_ADD_REQUEST_ERROR_APP_NOT_IN_FOREGROUND a26 = null; TILE_ADD_REQUEST_ERROR_NO_STATUS_BAR_SERVICE a27 = null; MODE_UNKNOWN a28 = null; MODE_OFF a29 = null; MODE_HEAT a30 = null; MODE_COOL a31 = null; MODE_HEAT_COOL a32 = null; MODE_ECO a33 = null; FLAG_MODE_OFF a34 = null; FLAG_MODE_HEAT a35 = null; FLAG_MODE_COOL a36 = null; FLAG_MODE_HEAT_COOL a37 = null; FLAG_MODE_ECO a38 = null; TYPE_GENERIC_ON_OFF a39 = null; TYPE_GENERIC_START_STOP a40 = null; TYPE_GENERIC_LOCK_UNLOCK a41 = null; TYPE_GENERIC_OPEN_CLOSE a42 = null; TYPE_GENERIC_ARM_DISARM a43 = null; TYPE_GENERIC_TEMP_SETTING a44 = null; TYPE_GENERIC_RANGE a45 = null; TYPE_LIGHT a46 = null; TYPE_OUTLET a47 = null; TYPE_SWITCH a48 = null; TYPE_THERMOSTAT a49 = null; TYPE_FAN a50 = null; TYPE_AIR_CONDITIONER a51 = null; TYPE_HEATER a52 = null; TYPE_CAMERA a53 = null; TYPE_DOOR a54 = null; TYPE_GARAGE a55 = null; TYPE_LOCK a56 = null; TYPE_WINDOW a57 = null; TYPE_BLINDS a58 = null; TYPE_CURTAIN a59 = null; TYPE_TV a60 = null; TYPE_REMOTE_CONTROL a61 = null; TYPE_REFRIGERATOR a62 = null; TYPE_WASHER a63 = null; TYPE_DRYER a64 = null; TYPE_DISHWASHER a65 = null; TYPE_OVEN a66 = null; TYPE_MICROWAVE a67 = null; TYPE_COFFEE_MAKER a68 = null; TYPE_KETTLE a69 = null; TYPE_VACUUM a70 = null; TYPE_MOWER a71 = null; TYPE_SPRINKLER a72 = null; TYPE_SHOWER a73 = null; TYPE_TOILET a74 = null; TYPE_FAUCET a75 = null; TYPE_VALVE a76 = null; TYPE_SENSOR a77 = null; TYPE_MOTION_SENSOR a78 = null; TYPE_TEMPERATURE_SENSOR a79 = null; TYPE_HUMIDITY_SENSOR a80 = null; TYPE_LIGHT_SENSOR a81 = null; TYPE_SMOKE_DETECTOR a82 = null; TYPE_CARBON_MONOXIDE_DETECTOR a83 = null; TYPE_WATER_LEAK_DETECTOR a84 = null; TYPE_AIR_QUALITY_SENSOR a85 = null; TYPE_SECURITY_SYSTEM a86 = null; TYPE_SET_TOP_BOX a87 = null; TYPE_STREAMING_BOX a88 = null; TYPE_GAME_CONSOLE a89 = null; TYPE_ROUTER a90 = null; TYPE_HUB a91 = null; DISABLE_NONE a92 = null; DISABLE_EXPAND a93 = null; DISABLE_NOTIFICATION_ICONS a94 = null; DISABLE_NOTIFICATION_ALERTS a95 = null; DISABLE_SYSTEM_INFO a96 = null; DISABLE_HOME a97 = null; DISABLE_BACK a98 = null; DISABLE_RECENT a99 = null; DISABLE_CLOCK a100 = null; DISABLE_SEARCH a101 = null; tile a102 = null; control a103 = null; panel a104 = null; android a105 = null; androidx a106 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("ACTION_QS_TILE a0 = null; ACTION_QS_TILE_PREFERENCES a1 = null; META_DATA_ACTIVE_TILE a2 = null; META_DATA_TOGGLEABLE_TILE a3 = null; TOGGLEABLE_TILE a4 = null; ACTION_ADD_CONTROL a5 = null; META_DATA_PANEL_ACTIVITY a6 = null; EXTRA_USE_PANEL a7 = null; STATE_ACTIVE a8 = null; STATE_INACTIVE a9 = null; STATE_UNAVAILABLE a10 = null; STATUS_OK a11 = null; STATUS_NOT_FOUND a12 = null; STATUS_ERROR a13 = null; STATUS_DISABLED a14 = null; STATUS_UNKNOWN a15 = null; RESPONSE_OK a16 = null; RESPONSE_FAIL a17 = null; RESPONSE_UNKNOWN a18 = null; TILE_ADD_REQUEST_RESULT_TILE_ADDED a19 = null; TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED a20 = null; TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED a21 = null; TILE_ADD_REQUEST_ERROR_NOT_CURRENT_USER a22 = null; TILE_ADD_REQUEST_ERROR_BAD_COMPONENT a23 = null; TILE_ADD_REQUEST_ERROR_MISMATCHED_PACKAGE a24 = null; TILE_ADD_REQUEST_ERROR_REQUEST_IN_PROGRESS a25 = null; TILE_ADD_REQUEST_ERROR_APP_NOT_IN_FOREGROUND a26 = null; TILE_ADD_REQUEST_ERROR_NO_STATUS_BAR_SERVICE a27 = null; MODE_UNKNOWN a28 = null; MODE_OFF a29 = null; MODE_HEAT a30 = null; MODE_COOL a31 = null; MODE_HEAT_COOL a32 = null; MODE_ECO a33 = null; FLAG_MODE_OFF a34 = null; FLAG_MODE_HEAT a35 = null; FLAG_MODE_COOL a36 = null; FLAG_MODE_HEAT_COOL a37 = null; FLAG_MODE_ECO a38 = null; TYPE_GENERIC_ON_OFF a39 = null; TYPE_GENERIC_START_STOP a40 = null; TYPE_GENERIC_LOCK_UNLOCK a41 = null; TYPE_GENERIC_OPEN_CLOSE a42 = null; TYPE_GENERIC_ARM_DISARM a43 = null; TYPE_GENERIC_TEMP_SETTING a44 = null; TYPE_GENERIC_RANGE a45 = null; TYPE_LIGHT a46 = null; TYPE_OUTLET a47 = null; TYPE_SWITCH a48 = null; TYPE_THERMOSTAT a49 = null; TYPE_FAN a50 = null; TYPE_AIR_CONDITIONER a51 = null; TYPE_HEATER a52 = null; TYPE_CAMERA a53 = null; TYPE_DOOR a54 = null; TYPE_GARAGE a55 = null; TYPE_LOCK a56 = null; TYPE_WINDOW a57 = null; TYPE_BLINDS a58 = null; TYPE_CURTAIN a59 = null; TYPE_TV a60 = null; TYPE_REMOTE_CONTROL a61 = null; TYPE_REFRIGERATOR a62 = null; TYPE_WASHER a63 = null; TYPE_DRYER a64 = null; TYPE_DISHWASHER a65 = null; TYPE_OVEN a66 = null; TYPE_MICROWAVE a67 = null; TYPE_COFFEE_MAKER a68 = null; TYPE_KETTLE a69 = null; TYPE_VACUUM a70 = null; TYPE_MOWER a71 = null; TYPE_SPRINKLER a72 = null; TYPE_SHOWER a73 = null; TYPE_TOILET a74 = null; TYPE_FAUCET a75 = null; TYPE_VALVE a76 = null; TYPE_SENSOR a77 = null; TYPE_MOTION_SENSOR a78 = null; TYPE_TEMPERATURE_SENSOR a79 = null; TYPE_HUMIDITY_SENSOR a80 = null; TYPE_LIGHT_SENSOR a81 = null; TYPE_SMOKE_DETECTOR a82 = null; TYPE_CARBON_MONOXIDE_DETECTOR a83 = null; TYPE_WATER_LEAK_DETECTOR a84 = null; TYPE_AIR_QUALITY_SENSOR a85 = null; TYPE_SECURITY_SYSTEM a86 = null; TYPE_SET_TOP_BOX a87 = null; TYPE_STREAMING_BOX a88 = null; TYPE_GAME_CONSOLE a89 = null; TYPE_ROUTER a90 = null; TYPE_HUB a91 = null; DISABLE_NONE a92 = null; DISABLE_EXPAND a93 = null; DISABLE_NOTIFICATION_ICONS a94 = null; DISABLE_NOTIFICATION_ALERTS a95 = null; DISABLE_SYSTEM_INFO a96 = null; DISABLE_HOME a97 = null; DISABLE_BACK a98 = null; DISABLE_RECENT a99 = null; DISABLE_CLOCK a100 = null; DISABLE_SEARCH a101 = null; tile a102 = null; control a103 = null; panel a104 = null; android a105 = null; androidx a106 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "TileService", "null", "val", "Tile", "null", "val", "ControlsProviderService", "null", "val", "Control", "null", "val", "ControlTemplate", "null", "val", "ToggleTemplate", "null", "val", "RangeTemplate", "null", "val", "DeviceTypes", "null", "val", "ControlButton", "null", "val", "qsTile", "null", "val", "null", "val", "null", "val", "StatusBarManager", "null", "val", "null", "val", "null", "val", "null", "val", "StatelessBuilder", "null", "val", "StatefulBuilder", "null", "val", "StatelessTemplate", "null", "val", "TemperatureControlTemplate", "null", "val", "ToggleRangeTemplate", "null", "val", "ControlAction", "null", "val", "BooleanAction", "null", "val", "FloatAction", "null", "val", "ModeAction", "null", "val", "CommandAction", "null", "val", "onTileAdded", "null", "val", "onTileRemoved", "null", "val", "onStartListening", "null", "val", "onStopListening", "null", "val", "updateTile", "null", "val", "startActivityAndCollapse", "null", "val", "unlockAndRun", "null", "val", "getQsTile", "null", "val", "requestAddTileService", "null", "val", "requestListeningState", "null", "val", "expandNotificationsPanel", "null", "val", "expandSettingsPanel", "null", "val", "collapsePanels", "null", "val", "createPublisherForAllAvailable", "null", "val", "createPublisherFor", "null", "val", "performControlAction", "null", "val", "getSubtitle", "null", "val", "setSubtitle", "null", "val", "getStateDescription", "null", "val", "setStateDescription", "null", "val", "setStructure", "null", "val", "setZone", "null", "val", "setControlTemplate", "null", "val", "setCustomIcon", "null", "val", "setCustomColor", "null", "val", "setAuthRequired", "null", "val", "setDeviceType", "null", "val", "setAppIntent", "null", "val", "getControlId", "null", "val", "getStructure", "null", "val", "getZone", "null", "val", "getDeviceType", "null", "val", "getCustomIcon", "null", "val", "getCustomColor", "null", "val", "isAuthRequired", "null", "val", "getAppIntent", "null", "val", "getControlTemplate", "null", "val", "getNewState", "null", "val", "getNewValue", "null", "val", "getNewMode", "null", "val", "getCommand", "null", "val", "getMinValue", "null", "val", "getMaxValue", "null", "val", "getCurrentValue", "null", "val", "getStepValue", "null", "val", "getFormatString", "null", "val", "getButton", "null", "val", "getCurrentMode", "null", "val", "getCurrentActiveMode", "null", "val", "getModes", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: TileService = null; val a1: Tile = null; val a2: ControlsProviderService = null; val a3: Control = null; val a4: ControlTemplate = null; val a5: ToggleTemplate = null; val a6: RangeTemplate = null; val a7: DeviceTypes = null; val a8: ControlButton = null; val a9: qsTile = null; val a10: QuickSettingsTile = null; val a11: TileServiceCompat = null; val a12: StatusBarManager = null; val a13: StatusBarPanel = null; val a14: ControlsPanel = null; val a15: DeviceControls = null; val a16: StatelessBuilder = null; val a17: StatefulBuilder = null; val a18: StatelessTemplate = null; val a19: TemperatureControlTemplate = null; val a20: ToggleRangeTemplate = null; val a21: ControlAction = null; val a22: BooleanAction = null; val a23: FloatAction = null; val a24: ModeAction = null; val a25: CommandAction = null; val a26: onTileAdded = null; val a27: onTileRemoved = null; val a28: onStartListening = null; val a29: onStopListening = null; val a30: updateTile = null; val a31: startActivityAndCollapse = null; val a32: unlockAndRun = null; val a33: getQsTile = null; val a34: requestAddTileService = null; val a35: requestListeningState = null; val a36: expandNotificationsPanel = null; val a37: expandSettingsPanel = null; val a38: collapsePanels = null; val a39: createPublisherForAllAvailable = null; val a40: createPublisherFor = null; val a41: performControlAction = null; val a42: getSubtitle = null; val a43: setSubtitle = null; val a44: getStateDescription = null; val a45: setStateDescription = null; val a46: setStructure = null; val a47: setZone = null; val a48: setControlTemplate = null; val a49: setCustomIcon = null; val a50: setCustomColor = null; val a51: setAuthRequired = null; val a52: setDeviceType = null; val a53: setAppIntent = null; val a54: getControlId = null; val a55: getStructure = null; val a56: getZone = null; val a57: getDeviceType = null; val a58: getCustomIcon = null; val a59: getCustomColor = null; val a60: isAuthRequired = null; val a61: getAppIntent = null; val a62: getControlTemplate = null; val a63: getNewState = null; val a64: getNewValue = null; val a65: getNewMode = null; val a66: getCommand = null; val a67: getMinValue = null; val a68: getMaxValue = null; val a69: getCurrentValue = null; val a70: getStepValue = null; val a71: getFormatString = null; val a72: getButton = null; val a73: getCurrentMode = null; val a74: getCurrentActiveMode = null; val a75: getModes = null; val a76: tile = null; val a77: control = null; val a78: panel = null; val a79: android = null; val a80: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: TileService = null; val a1: Tile = null; val a2: ControlsProviderService = null; val a3: Control = null; val a4: ControlTemplate = null; val a5: ToggleTemplate = null; val a6: RangeTemplate = null; val a7: DeviceTypes = null; val a8: ControlButton = null; val a9: qsTile = null; val a10: QuickSettingsTile = null; val a11: TileServiceCompat = null; val a12: StatusBarManager = null; val a13: StatusBarPanel = null; val a14: ControlsPanel = null; val a15: DeviceControls = null; val a16: StatelessBuilder = null; val a17: StatefulBuilder = null; val a18: StatelessTemplate = null; val a19: TemperatureControlTemplate = null; val a20: ToggleRangeTemplate = null; val a21: ControlAction = null; val a22: BooleanAction = null; val a23: FloatAction = null; val a24: ModeAction = null; val a25: CommandAction = null; val a26: onTileAdded = null; val a27: onTileRemoved = null; val a28: onStartListening = null; val a29: onStopListening = null; val a30: updateTile = null; val a31: startActivityAndCollapse = null; val a32: unlockAndRun = null; val a33: getQsTile = null; val a34: requestAddTileService = null; val a35: requestListeningState = null; val a36: expandNotificationsPanel = null; val a37: expandSettingsPanel = null; val a38: collapsePanels = null; val a39: createPublisherForAllAvailable = null; val a40: createPublisherFor = null; val a41: performControlAction = null; val a42: getSubtitle = null; val a43: setSubtitle = null; val a44: getStateDescription = null; val a45: setStateDescription = null; val a46: setStructure = null; val a47: setZone = null; val a48: setControlTemplate = null; val a49: setCustomIcon = null; val a50: setCustomColor = null; val a51: setAuthRequired = null; val a52: setDeviceType = null; val a53: setAppIntent = null; val a54: getControlId = null; val a55: getStructure = null; val a56: getZone = null; val a57: getDeviceType = null; val a58: getCustomIcon = null; val a59: getCustomColor = null; val a60: isAuthRequired = null; val a61: getAppIntent = null; val a62: getControlTemplate = null; val a63: getNewState = null; val a64: getNewValue = null; val a65: getNewMode = null; val a66: getCommand = null; val a67: getMinValue = null; val a68: getMaxValue = null; val a69: getCurrentValue = null; val a70: getStepValue = null; val a71: getFormatString = null; val a72: getButton = null; val a73: getCurrentMode = null; val a74: getCurrentActiveMode = null; val a75: getModes = null; val a76: tile = null; val a77: control = null; val a78: panel = null; val a79: android = null; val a80: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "ACTION_QS_TILE", "null", "val", "ACTION_QS_TILE_PREFERENCES", "null", "val", "META_DATA_ACTIVE_TILE", "null", "val", "META_DATA_TOGGLEABLE_TILE", "null", "val", "TOGGLEABLE_TILE", "null", "val", "ACTION_ADD_CONTROL", "null", "val", "META_DATA_PANEL_ACTIVITY", "null", "val", "EXTRA_USE_PANEL", "null", "val", "STATE_ACTIVE", "null", "val", "STATE_INACTIVE", "null", "val", "STATE_UNAVAILABLE", "null", "val", "STATUS_OK", "null", "val", "STATUS_NOT_FOUND", "null", "val", "STATUS_ERROR", "null", "val", "STATUS_DISABLED", "null", "val", "STATUS_UNKNOWN", "null", "val", "RESPONSE_OK", "null", "val", "RESPONSE_FAIL", "null", "val", "RESPONSE_UNKNOWN", "null", "val", "TILE_ADD_REQUEST_RESULT_TILE_ADDED", "null", "val", "TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED", "null", "val", "TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED", "null", "val", "TILE_ADD_REQUEST_ERROR_NOT_CURRENT_USER", "null", "val", "TILE_ADD_REQUEST_ERROR_BAD_COMPONENT", "null", "val", "TILE_ADD_REQUEST_ERROR_MISMATCHED_PACKAGE", "null", "val", "TILE_ADD_REQUEST_ERROR_REQUEST_IN_PROGRESS", "null", "val", "TILE_ADD_REQUEST_ERROR_APP_NOT_IN_FOREGROUND", "null", "val", "TILE_ADD_REQUEST_ERROR_NO_STATUS_BAR_SERVICE", "null", "val", "MODE_UNKNOWN", "null", "val", "MODE_OFF", "null", "val", "MODE_HEAT", "null", "val", "MODE_COOL", "null", "val", "MODE_HEAT_COOL", "null", "val", "MODE_ECO", "null", "val", "FLAG_MODE_OFF", "null", "val", "FLAG_MODE_HEAT", "null", "val", "FLAG_MODE_COOL", "null", "val", "FLAG_MODE_HEAT_COOL", "null", "val", "FLAG_MODE_ECO", "null", "val", "TYPE_GENERIC_ON_OFF", "null", "val", "TYPE_GENERIC_START_STOP", "null", "val", "TYPE_GENERIC_LOCK_UNLOCK", "null", "val", "TYPE_GENERIC_OPEN_CLOSE", "null", "val", "TYPE_GENERIC_ARM_DISARM", "null", "val", "TYPE_GENERIC_TEMP_SETTING", "null", "val", "TYPE_GENERIC_RANGE", "null", "val", "TYPE_LIGHT", "null", "val", "TYPE_OUTLET", "null", "val", "TYPE_SWITCH", "null", "val", "TYPE_THERMOSTAT", "null", "val", "TYPE_FAN", "null", "val", "null", "val", "TYPE_HEATER", "null", "val", "TYPE_CAMERA", "null", "val", "TYPE_DOOR", "null", "val", "TYPE_GARAGE", "null", "val", "TYPE_LOCK", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "TYPE_SENSOR", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "DISABLE_EXPAND", "null", "val", "DISABLE_NOTIFICATION_ICONS", "null", "val", "DISABLE_NOTIFICATION_ALERTS", "null", "val", "DISABLE_SYSTEM_INFO", "null", "val", "DISABLE_HOME", "null", "val", "DISABLE_BACK", "null", "val", "DISABLE_RECENT", "null", "val", "DISABLE_CLOCK", "null", "val", "DISABLE_SEARCH", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: ACTION_QS_TILE = null; val a1: ACTION_QS_TILE_PREFERENCES = null; val a2: META_DATA_ACTIVE_TILE = null; val a3: META_DATA_TOGGLEABLE_TILE = null; val a4: TOGGLEABLE_TILE = null; val a5: ACTION_ADD_CONTROL = null; val a6: META_DATA_PANEL_ACTIVITY = null; val a7: EXTRA_USE_PANEL = null; val a8: STATE_ACTIVE = null; val a9: STATE_INACTIVE = null; val a10: STATE_UNAVAILABLE = null; val a11: STATUS_OK = null; val a12: STATUS_NOT_FOUND = null; val a13: STATUS_ERROR = null; val a14: STATUS_DISABLED = null; val a15: STATUS_UNKNOWN = null; val a16: RESPONSE_OK = null; val a17: RESPONSE_FAIL = null; val a18: RESPONSE_UNKNOWN = null; val a19: TILE_ADD_REQUEST_RESULT_TILE_ADDED = null; val a20: TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED = null; val a21: TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED = null; val a22: TILE_ADD_REQUEST_ERROR_NOT_CURRENT_USER = null; val a23: TILE_ADD_REQUEST_ERROR_BAD_COMPONENT = null; val a24: TILE_ADD_REQUEST_ERROR_MISMATCHED_PACKAGE = null; val a25: TILE_ADD_REQUEST_ERROR_REQUEST_IN_PROGRESS = null; val a26: TILE_ADD_REQUEST_ERROR_APP_NOT_IN_FOREGROUND = null; val a27: TILE_ADD_REQUEST_ERROR_NO_STATUS_BAR_SERVICE = null; val a28: MODE_UNKNOWN = null; val a29: MODE_OFF = null; val a30: MODE_HEAT = null; val a31: MODE_COOL = null; val a32: MODE_HEAT_COOL = null; val a33: MODE_ECO = null; val a34: FLAG_MODE_OFF = null; val a35: FLAG_MODE_HEAT = null; val a36: FLAG_MODE_COOL = null; val a37: FLAG_MODE_HEAT_COOL = null; val a38: FLAG_MODE_ECO = null; val a39: TYPE_GENERIC_ON_OFF = null; val a40: TYPE_GENERIC_START_STOP = null; val a41: TYPE_GENERIC_LOCK_UNLOCK = null; val a42: TYPE_GENERIC_OPEN_CLOSE = null; val a43: TYPE_GENERIC_ARM_DISARM = null; val a44: TYPE_GENERIC_TEMP_SETTING = null; val a45: TYPE_GENERIC_RANGE = null; val a46: TYPE_LIGHT = null; val a47: TYPE_OUTLET = null; val a48: TYPE_SWITCH = null; val a49: TYPE_THERMOSTAT = null; val a50: TYPE_FAN = null; val a51: TYPE_AIR_CONDITIONER = null; val a52: TYPE_HEATER = null; val a53: TYPE_CAMERA = null; val a54: TYPE_DOOR = null; val a55: TYPE_GARAGE = null; val a56: TYPE_LOCK = null; val a57: TYPE_WINDOW = null; val a58: TYPE_BLINDS = null; val a59: TYPE_CURTAIN = null; val a60: TYPE_TV = null; val a61: TYPE_REMOTE_CONTROL = null; val a62: TYPE_REFRIGERATOR = null; val a63: TYPE_WASHER = null; val a64: TYPE_DRYER = null; val a65: TYPE_DISHWASHER = null; val a66: TYPE_OVEN = null; val a67: TYPE_MICROWAVE = null; val a68: TYPE_COFFEE_MAKER = null; val a69: TYPE_KETTLE = null; val a70: TYPE_VACUUM = null; val a71: TYPE_MOWER = null; val a72: TYPE_SPRINKLER = null; val a73: TYPE_SHOWER = null; val a74: TYPE_TOILET = null; val a75: TYPE_FAUCET = null; val a76: TYPE_VALVE = null; val a77: TYPE_SENSOR = null; val a78: TYPE_MOTION_SENSOR = null; val a79: TYPE_TEMPERATURE_SENSOR = null; val a80: TYPE_HUMIDITY_SENSOR = null; val a81: TYPE_LIGHT_SENSOR = null; val a82: TYPE_SMOKE_DETECTOR = null; val a83: TYPE_CARBON_MONOXIDE_DETECTOR = null; val a84: TYPE_WATER_LEAK_DETECTOR = null; val a85: TYPE_AIR_QUALITY_SENSOR = null; val a86: TYPE_SECURITY_SYSTEM = null; val a87: TYPE_SET_TOP_BOX = null; val a88: TYPE_STREAMING_BOX = null; val a89: TYPE_GAME_CONSOLE = null; val a90: TYPE_ROUTER = null; val a91: TYPE_HUB = null; val a92: DISABLE_NONE = null; val a93: DISABLE_EXPAND = null; val a94: DISABLE_NOTIFICATION_ICONS = null; val a95: DISABLE_NOTIFICATION_ALERTS = null; val a96: DISABLE_SYSTEM_INFO = null; val a97: DISABLE_HOME = null; val a98: DISABLE_BACK = null; val a99: DISABLE_RECENT = null; val a100: DISABLE_CLOCK = null; val a101: DISABLE_SEARCH = null; val a102: tile = null; val a103: control = null; val a104: panel = null; val a105: android = null; val a106: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: ACTION_QS_TILE = null; val a1: ACTION_QS_TILE_PREFERENCES = null; val a2: META_DATA_ACTIVE_TILE = null; val a3: META_DATA_TOGGLEABLE_TILE = null; val a4: TOGGLEABLE_TILE = null; val a5: ACTION_ADD_CONTROL = null; val a6: META_DATA_PANEL_ACTIVITY = null; val a7: EXTRA_USE_PANEL = null; val a8: STATE_ACTIVE = null; val a9: STATE_INACTIVE = null; val a10: STATE_UNAVAILABLE = null; val a11: STATUS_OK = null; val a12: STATUS_NOT_FOUND = null; val a13: STATUS_ERROR = null; val a14: STATUS_DISABLED = null; val a15: STATUS_UNKNOWN = null; val a16: RESPONSE_OK = null; val a17: RESPONSE_FAIL = null; val a18: RESPONSE_UNKNOWN = null; val a19: TILE_ADD_REQUEST_RESULT_TILE_ADDED = null; val a20: TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED = null; val a21: TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED = null; val a22: TILE_ADD_REQUEST_ERROR_NOT_CURRENT_USER = null; val a23: TILE_ADD_REQUEST_ERROR_BAD_COMPONENT = null; val a24: TILE_ADD_REQUEST_ERROR_MISMATCHED_PACKAGE = null; val a25: TILE_ADD_REQUEST_ERROR_REQUEST_IN_PROGRESS = null; val a26: TILE_ADD_REQUEST_ERROR_APP_NOT_IN_FOREGROUND = null; val a27: TILE_ADD_REQUEST_ERROR_NO_STATUS_BAR_SERVICE = null; val a28: MODE_UNKNOWN = null; val a29: MODE_OFF = null; val a30: MODE_HEAT = null; val a31: MODE_COOL = null; val a32: MODE_HEAT_COOL = null; val a33: MODE_ECO = null; val a34: FLAG_MODE_OFF = null; val a35: FLAG_MODE_HEAT = null; val a36: FLAG_MODE_COOL = null; val a37: FLAG_MODE_HEAT_COOL = null; val a38: FLAG_MODE_ECO = null; val a39: TYPE_GENERIC_ON_OFF = null; val a40: TYPE_GENERIC_START_STOP = null; val a41: TYPE_GENERIC_LOCK_UNLOCK = null; val a42: TYPE_GENERIC_OPEN_CLOSE = null; val a43: TYPE_GENERIC_ARM_DISARM = null; val a44: TYPE_GENERIC_TEMP_SETTING = null; val a45: TYPE_GENERIC_RANGE = null; val a46: TYPE_LIGHT = null; val a47: TYPE_OUTLET = null; val a48: TYPE_SWITCH = null; val a49: TYPE_THERMOSTAT = null; val a50: TYPE_FAN = null; val a51: TYPE_AIR_CONDITIONER = null; val a52: TYPE_HEATER = null; val a53: TYPE_CAMERA = null; val a54: TYPE_DOOR = null; val a55: TYPE_GARAGE = null; val a56: TYPE_LOCK = null; val a57: TYPE_WINDOW = null; val a58: TYPE_BLINDS = null; val a59: TYPE_CURTAIN = null; val a60: TYPE_TV = null; val a61: TYPE_REMOTE_CONTROL = null; val a62: TYPE_REFRIGERATOR = null; val a63: TYPE_WASHER = null; val a64: TYPE_DRYER = null; val a65: TYPE_DISHWASHER = null; val a66: TYPE_OVEN = null; val a67: TYPE_MICROWAVE = null; val a68: TYPE_COFFEE_MAKER = null; val a69: TYPE_KETTLE = null; val a70: TYPE_VACUUM = null; val a71: TYPE_MOWER = null; val a72: TYPE_SPRINKLER = null; val a73: TYPE_SHOWER = null; val a74: TYPE_TOILET = null; val a75: TYPE_FAUCET = null; val a76: TYPE_VALVE = null; val a77: TYPE_SENSOR = null; val a78: TYPE_MOTION_SENSOR = null; val a79: TYPE_TEMPERATURE_SENSOR = null; val a80: TYPE_HUMIDITY_SENSOR = null; val a81: TYPE_LIGHT_SENSOR = null; val a82: TYPE_SMOKE_DETECTOR = null; val a83: TYPE_CARBON_MONOXIDE_DETECTOR = null; val a84: TYPE_WATER_LEAK_DETECTOR = null; val a85: TYPE_AIR_QUALITY_SENSOR = null; val a86: TYPE_SECURITY_SYSTEM = null; val a87: TYPE_SET_TOP_BOX = null; val a88: TYPE_STREAMING_BOX = null; val a89: TYPE_GAME_CONSOLE = null; val a90: TYPE_ROUTER = null; val a91: TYPE_HUB = null; val a92: DISABLE_NONE = null; val a93: DISABLE_EXPAND = null; val a94: DISABLE_NOTIFICATION_ICONS = null; val a95: DISABLE_NOTIFICATION_ALERTS = null; val a96: DISABLE_SYSTEM_INFO = null; val a97: DISABLE_HOME = null; val a98: DISABLE_BACK = null; val a99: DISABLE_RECENT = null; val a100: DISABLE_CLOCK = null; val a101: DISABLE_SEARCH = null; val a102: tile = null; val a103: control = null; val a104: panel = null; val a105: android = null; val a106: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun quicktile395JsSwiftGroovyObjc() {
        // v0.1.395 quicktile audit: JS window dyes as before and TileService stays plain, Swift TileService stays plain and ControlWidget dyes as before, Groovy Tile dyes, ObjC TileService stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "window", "const", "navigator", "const", "const", "const", "const", "true"),
            keywords("const a0 = TileService; const a1 = ControlsProviderService; const a2 = ControlWidget; const a3 = window; const a4 = navigator; const a5 = tile; const a6 = control; const a7 = panel; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = TileService; const a1 = ControlsProviderService; const a2 = ControlWidget; const a3 = window; const a4 = navigator; const a5 = tile; const a6 = control; const a7 = panel; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = TileService; const a1 = qsTile; const a2 = ACTION_QS_TILE_PREFERENCES; const a3 = requestAddTileService; const a4 = ControlsProviderService; const a5 = tile; const a6 = control; const a7 = panel; const a8 = window; const a9 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = TileService; const a1 = qsTile; const a2 = ACTION_QS_TILE_PREFERENCES; const a3 = requestAddTileService; const a4 = ControlsProviderService; const a5 = tile; const a6 = control; const a7 = panel; const a8 = window; const a9 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "window", "let", "navigator", "let", "let", "let", "const", "boolean", "true"),
            keywords("let a0: TileService = x; let a1: ControlsProviderService = x; let a2: ControlWidget = x; let a3: window = x; let a4: navigator = x; let a5: tile = x; let a6: control = x; let a7: panel = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: TileService = x; let a1: ControlsProviderService = x; let a2: ControlWidget = x; let a3: window = x; let a4: navigator = x; let a5: tile = x; let a6: control = x; let a7: panel = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: TileService = x; let a1: qsTile = x; let a2: ACTION_QS_TILE_PREFERENCES = x; let a3: requestAddTileService = x; let a4: ControlsProviderService = x; let a5: tile = x; let a6: control = x; let a7: panel = x; let a8: window = x; let a9: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: TileService = x; let a1: qsTile = x; let a2: ACTION_QS_TILE_PREFERENCES = x; let a3: requestAddTileService = x; let a4: ControlsProviderService = x; let a5: tile = x; let a6: control = x; let a7: panel = x; let a8: window = x; let a9: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "ControlWidget", "var", "ControlWidgetButton", "var", "ControlWidgetToggle", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: ControlWidget = x; var a1: ControlWidgetButton = x; var a2: ControlWidgetToggle = x; var a3: ControlCenter = x; var a4: TileService = x; var a5: ControlsProviderService = x; var a6: tile = x; var a7: control = x; var a8: panel = x; var a9: foundation = x; var a10: widgetkit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ControlWidget = x; var a1: ControlWidgetButton = x; var a2: ControlWidgetToggle = x; var a3: ControlCenter = x; var a4: TileService = x; var a5: ControlsProviderService = x; var a6: tile = x; var a7: control = x; var a8: panel = x; var a9: foundation = x; var a10: widgetkit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "ControlWidget", "var", "ControlWidgetButton", "var", "ControlWidgetToggle", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: ControlWidget = x; var a1: ControlWidgetButton = x; var a2: ControlWidgetToggle = x; var a3: TileService = x; var a4: qsTile = x; var a5: tile = x; var a6: control = x; var a7: panel = x; var a8: foundation = x; var a9: widgetkit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ControlWidget = x; var a1: ControlWidgetButton = x; var a2: ControlWidgetToggle = x; var a3: TileService = x; var a4: qsTile = x; var a5: tile = x; var a6: control = x; var a7: panel = x; var a8: foundation = x; var a9: widgetkit = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("TileService", "null", "Tile", "null", "ControlsProviderService", "null", "Control", "null", "ControlTemplate", "null", "ToggleTemplate", "null", "RangeTemplate", "null", "DeviceTypes", "null", "ControlButton", "null", "qsTile", "null", "null", "null", "StatusBarManager", "null", "null", "null", "null", "StatelessBuilder", "null", "StatefulBuilder", "null", "StatelessTemplate", "null", "TemperatureControlTemplate", "null", "ToggleRangeTemplate", "null", "ControlAction", "null", "BooleanAction", "null", "FloatAction", "null", "ModeAction", "null", "CommandAction", "null", "onTileAdded", "null", "onTileRemoved", "null", "onStartListening", "null", "onStopListening", "null", "updateTile", "null", "startActivityAndCollapse", "null", "unlockAndRun", "null", "getQsTile", "null", "requestAddTileService", "null", "requestListeningState", "null", "expandNotificationsPanel", "null", "expandSettingsPanel", "null", "collapsePanels", "null", "createPublisherForAllAvailable", "null", "createPublisherFor", "null", "performControlAction", "null", "getSubtitle", "null", "setSubtitle", "null", "getStateDescription", "null", "setStateDescription", "null", "setStructure", "null", "setZone", "null", "setControlTemplate", "null", "setCustomIcon", "null", "setCustomColor", "null", "setAuthRequired", "null", "setDeviceType", "null", "setAppIntent", "null", "getControlId", "null", "getStructure", "null", "getZone", "null", "getDeviceType", "null", "getCustomIcon", "null", "getCustomColor", "null", "isAuthRequired", "null", "getAppIntent", "null", "getControlTemplate", "null", "getNewState", "null", "getNewValue", "null", "getNewMode", "null", "getCommand", "null", "getMinValue", "null", "getMaxValue", "null", "getCurrentValue", "null", "getStepValue", "null", "getFormatString", "null", "getButton", "null", "getCurrentMode", "null", "getCurrentActiveMode", "null", "getModes", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("TileService a0 = null; Tile a1 = null; ControlsProviderService a2 = null; Control a3 = null; ControlTemplate a4 = null; ToggleTemplate a5 = null; RangeTemplate a6 = null; DeviceTypes a7 = null; ControlButton a8 = null; qsTile a9 = null; QuickSettingsTile a10 = null; TileServiceCompat a11 = null; StatusBarManager a12 = null; StatusBarPanel a13 = null; ControlsPanel a14 = null; DeviceControls a15 = null; StatelessBuilder a16 = null; StatefulBuilder a17 = null; StatelessTemplate a18 = null; TemperatureControlTemplate a19 = null; ToggleRangeTemplate a20 = null; ControlAction a21 = null; BooleanAction a22 = null; FloatAction a23 = null; ModeAction a24 = null; CommandAction a25 = null; onTileAdded a26 = null; onTileRemoved a27 = null; onStartListening a28 = null; onStopListening a29 = null; updateTile a30 = null; startActivityAndCollapse a31 = null; unlockAndRun a32 = null; getQsTile a33 = null; requestAddTileService a34 = null; requestListeningState a35 = null; expandNotificationsPanel a36 = null; expandSettingsPanel a37 = null; collapsePanels a38 = null; createPublisherForAllAvailable a39 = null; createPublisherFor a40 = null; performControlAction a41 = null; getSubtitle a42 = null; setSubtitle a43 = null; getStateDescription a44 = null; setStateDescription a45 = null; setStructure a46 = null; setZone a47 = null; setControlTemplate a48 = null; setCustomIcon a49 = null; setCustomColor a50 = null; setAuthRequired a51 = null; setDeviceType a52 = null; setAppIntent a53 = null; getControlId a54 = null; getStructure a55 = null; getZone a56 = null; getDeviceType a57 = null; getCustomIcon a58 = null; getCustomColor a59 = null; isAuthRequired a60 = null; getAppIntent a61 = null; getControlTemplate a62 = null; getNewState a63 = null; getNewValue a64 = null; getNewMode a65 = null; getCommand a66 = null; getMinValue a67 = null; getMaxValue a68 = null; getCurrentValue a69 = null; getStepValue a70 = null; getFormatString a71 = null; getButton a72 = null; getCurrentMode a73 = null; getCurrentActiveMode a74 = null; getModes a75 = null; tile a76 = null; control a77 = null; panel a78 = null; android a79 = null; androidx a80 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("TileService a0 = null; Tile a1 = null; ControlsProviderService a2 = null; Control a3 = null; ControlTemplate a4 = null; ToggleTemplate a5 = null; RangeTemplate a6 = null; DeviceTypes a7 = null; ControlButton a8 = null; qsTile a9 = null; QuickSettingsTile a10 = null; TileServiceCompat a11 = null; StatusBarManager a12 = null; StatusBarPanel a13 = null; ControlsPanel a14 = null; DeviceControls a15 = null; StatelessBuilder a16 = null; StatefulBuilder a17 = null; StatelessTemplate a18 = null; TemperatureControlTemplate a19 = null; ToggleRangeTemplate a20 = null; ControlAction a21 = null; BooleanAction a22 = null; FloatAction a23 = null; ModeAction a24 = null; CommandAction a25 = null; onTileAdded a26 = null; onTileRemoved a27 = null; onStartListening a28 = null; onStopListening a29 = null; updateTile a30 = null; startActivityAndCollapse a31 = null; unlockAndRun a32 = null; getQsTile a33 = null; requestAddTileService a34 = null; requestListeningState a35 = null; expandNotificationsPanel a36 = null; expandSettingsPanel a37 = null; collapsePanels a38 = null; createPublisherForAllAvailable a39 = null; createPublisherFor a40 = null; performControlAction a41 = null; getSubtitle a42 = null; setSubtitle a43 = null; getStateDescription a44 = null; setStateDescription a45 = null; setStructure a46 = null; setZone a47 = null; setControlTemplate a48 = null; setCustomIcon a49 = null; setCustomColor a50 = null; setAuthRequired a51 = null; setDeviceType a52 = null; setAppIntent a53 = null; getControlId a54 = null; getStructure a55 = null; getZone a56 = null; getDeviceType a57 = null; getCustomIcon a58 = null; getCustomColor a59 = null; isAuthRequired a60 = null; getAppIntent a61 = null; getControlTemplate a62 = null; getNewState a63 = null; getNewValue a64 = null; getNewMode a65 = null; getCommand a66 = null; getMinValue a67 = null; getMaxValue a68 = null; getCurrentValue a69 = null; getStepValue a70 = null; getFormatString a71 = null; getButton a72 = null; getCurrentMode a73 = null; getCurrentActiveMode a74 = null; getModes a75 = null; tile a76 = null; control a77 = null; panel a78 = null; android a79 = null; androidx a80 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("ACTION_QS_TILE", "null", "ACTION_QS_TILE_PREFERENCES", "null", "META_DATA_ACTIVE_TILE", "null", "META_DATA_TOGGLEABLE_TILE", "null", "TOGGLEABLE_TILE", "null", "ACTION_ADD_CONTROL", "null", "META_DATA_PANEL_ACTIVITY", "null", "EXTRA_USE_PANEL", "null", "STATE_ACTIVE", "null", "STATE_INACTIVE", "null", "STATE_UNAVAILABLE", "null", "STATUS_OK", "null", "STATUS_NOT_FOUND", "null", "STATUS_ERROR", "null", "STATUS_DISABLED", "null", "STATUS_UNKNOWN", "null", "RESPONSE_OK", "null", "RESPONSE_FAIL", "null", "RESPONSE_UNKNOWN", "null", "TILE_ADD_REQUEST_RESULT_TILE_ADDED", "null", "TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED", "null", "TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED", "null", "TILE_ADD_REQUEST_ERROR_NOT_CURRENT_USER", "null", "TILE_ADD_REQUEST_ERROR_BAD_COMPONENT", "null", "TILE_ADD_REQUEST_ERROR_MISMATCHED_PACKAGE", "null", "TILE_ADD_REQUEST_ERROR_REQUEST_IN_PROGRESS", "null", "TILE_ADD_REQUEST_ERROR_APP_NOT_IN_FOREGROUND", "null", "TILE_ADD_REQUEST_ERROR_NO_STATUS_BAR_SERVICE", "null", "MODE_UNKNOWN", "null", "MODE_OFF", "null", "MODE_HEAT", "null", "MODE_COOL", "null", "MODE_HEAT_COOL", "null", "MODE_ECO", "null", "FLAG_MODE_OFF", "null", "FLAG_MODE_HEAT", "null", "FLAG_MODE_COOL", "null", "FLAG_MODE_HEAT_COOL", "null", "FLAG_MODE_ECO", "null", "TYPE_GENERIC_ON_OFF", "null", "TYPE_GENERIC_START_STOP", "null", "TYPE_GENERIC_LOCK_UNLOCK", "null", "TYPE_GENERIC_OPEN_CLOSE", "null", "TYPE_GENERIC_ARM_DISARM", "null", "TYPE_GENERIC_TEMP_SETTING", "null", "TYPE_GENERIC_RANGE", "null", "TYPE_LIGHT", "null", "TYPE_OUTLET", "null", "TYPE_SWITCH", "null", "TYPE_THERMOSTAT", "null", "TYPE_FAN", "null", "null", "TYPE_HEATER", "null", "TYPE_CAMERA", "null", "TYPE_DOOR", "null", "TYPE_GARAGE", "null", "TYPE_LOCK", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "TYPE_SENSOR", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "DISABLE_EXPAND", "null", "DISABLE_NOTIFICATION_ICONS", "null", "DISABLE_NOTIFICATION_ALERTS", "null", "DISABLE_SYSTEM_INFO", "null", "DISABLE_HOME", "null", "DISABLE_BACK", "null", "DISABLE_RECENT", "null", "DISABLE_CLOCK", "null", "DISABLE_SEARCH", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("ACTION_QS_TILE a0 = null; ACTION_QS_TILE_PREFERENCES a1 = null; META_DATA_ACTIVE_TILE a2 = null; META_DATA_TOGGLEABLE_TILE a3 = null; TOGGLEABLE_TILE a4 = null; ACTION_ADD_CONTROL a5 = null; META_DATA_PANEL_ACTIVITY a6 = null; EXTRA_USE_PANEL a7 = null; STATE_ACTIVE a8 = null; STATE_INACTIVE a9 = null; STATE_UNAVAILABLE a10 = null; STATUS_OK a11 = null; STATUS_NOT_FOUND a12 = null; STATUS_ERROR a13 = null; STATUS_DISABLED a14 = null; STATUS_UNKNOWN a15 = null; RESPONSE_OK a16 = null; RESPONSE_FAIL a17 = null; RESPONSE_UNKNOWN a18 = null; TILE_ADD_REQUEST_RESULT_TILE_ADDED a19 = null; TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED a20 = null; TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED a21 = null; TILE_ADD_REQUEST_ERROR_NOT_CURRENT_USER a22 = null; TILE_ADD_REQUEST_ERROR_BAD_COMPONENT a23 = null; TILE_ADD_REQUEST_ERROR_MISMATCHED_PACKAGE a24 = null; TILE_ADD_REQUEST_ERROR_REQUEST_IN_PROGRESS a25 = null; TILE_ADD_REQUEST_ERROR_APP_NOT_IN_FOREGROUND a26 = null; TILE_ADD_REQUEST_ERROR_NO_STATUS_BAR_SERVICE a27 = null; MODE_UNKNOWN a28 = null; MODE_OFF a29 = null; MODE_HEAT a30 = null; MODE_COOL a31 = null; MODE_HEAT_COOL a32 = null; MODE_ECO a33 = null; FLAG_MODE_OFF a34 = null; FLAG_MODE_HEAT a35 = null; FLAG_MODE_COOL a36 = null; FLAG_MODE_HEAT_COOL a37 = null; FLAG_MODE_ECO a38 = null; TYPE_GENERIC_ON_OFF a39 = null; TYPE_GENERIC_START_STOP a40 = null; TYPE_GENERIC_LOCK_UNLOCK a41 = null; TYPE_GENERIC_OPEN_CLOSE a42 = null; TYPE_GENERIC_ARM_DISARM a43 = null; TYPE_GENERIC_TEMP_SETTING a44 = null; TYPE_GENERIC_RANGE a45 = null; TYPE_LIGHT a46 = null; TYPE_OUTLET a47 = null; TYPE_SWITCH a48 = null; TYPE_THERMOSTAT a49 = null; TYPE_FAN a50 = null; TYPE_AIR_CONDITIONER a51 = null; TYPE_HEATER a52 = null; TYPE_CAMERA a53 = null; TYPE_DOOR a54 = null; TYPE_GARAGE a55 = null; TYPE_LOCK a56 = null; TYPE_WINDOW a57 = null; TYPE_BLINDS a58 = null; TYPE_CURTAIN a59 = null; TYPE_TV a60 = null; TYPE_REMOTE_CONTROL a61 = null; TYPE_REFRIGERATOR a62 = null; TYPE_WASHER a63 = null; TYPE_DRYER a64 = null; TYPE_DISHWASHER a65 = null; TYPE_OVEN a66 = null; TYPE_MICROWAVE a67 = null; TYPE_COFFEE_MAKER a68 = null; TYPE_KETTLE a69 = null; TYPE_VACUUM a70 = null; TYPE_MOWER a71 = null; TYPE_SPRINKLER a72 = null; TYPE_SHOWER a73 = null; TYPE_TOILET a74 = null; TYPE_FAUCET a75 = null; TYPE_VALVE a76 = null; TYPE_SENSOR a77 = null; TYPE_MOTION_SENSOR a78 = null; TYPE_TEMPERATURE_SENSOR a79 = null; TYPE_HUMIDITY_SENSOR a80 = null; TYPE_LIGHT_SENSOR a81 = null; TYPE_SMOKE_DETECTOR a82 = null; TYPE_CARBON_MONOXIDE_DETECTOR a83 = null; TYPE_WATER_LEAK_DETECTOR a84 = null; TYPE_AIR_QUALITY_SENSOR a85 = null; TYPE_SECURITY_SYSTEM a86 = null; TYPE_SET_TOP_BOX a87 = null; TYPE_STREAMING_BOX a88 = null; TYPE_GAME_CONSOLE a89 = null; TYPE_ROUTER a90 = null; TYPE_HUB a91 = null; DISABLE_NONE a92 = null; DISABLE_EXPAND a93 = null; DISABLE_NOTIFICATION_ICONS a94 = null; DISABLE_NOTIFICATION_ALERTS a95 = null; DISABLE_SYSTEM_INFO a96 = null; DISABLE_HOME a97 = null; DISABLE_BACK a98 = null; DISABLE_RECENT a99 = null; DISABLE_CLOCK a100 = null; DISABLE_SEARCH a101 = null; tile a102 = null; control a103 = null; panel a104 = null; android a105 = null; androidx a106 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("ACTION_QS_TILE a0 = null; ACTION_QS_TILE_PREFERENCES a1 = null; META_DATA_ACTIVE_TILE a2 = null; META_DATA_TOGGLEABLE_TILE a3 = null; TOGGLEABLE_TILE a4 = null; ACTION_ADD_CONTROL a5 = null; META_DATA_PANEL_ACTIVITY a6 = null; EXTRA_USE_PANEL a7 = null; STATE_ACTIVE a8 = null; STATE_INACTIVE a9 = null; STATE_UNAVAILABLE a10 = null; STATUS_OK a11 = null; STATUS_NOT_FOUND a12 = null; STATUS_ERROR a13 = null; STATUS_DISABLED a14 = null; STATUS_UNKNOWN a15 = null; RESPONSE_OK a16 = null; RESPONSE_FAIL a17 = null; RESPONSE_UNKNOWN a18 = null; TILE_ADD_REQUEST_RESULT_TILE_ADDED a19 = null; TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED a20 = null; TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED a21 = null; TILE_ADD_REQUEST_ERROR_NOT_CURRENT_USER a22 = null; TILE_ADD_REQUEST_ERROR_BAD_COMPONENT a23 = null; TILE_ADD_REQUEST_ERROR_MISMATCHED_PACKAGE a24 = null; TILE_ADD_REQUEST_ERROR_REQUEST_IN_PROGRESS a25 = null; TILE_ADD_REQUEST_ERROR_APP_NOT_IN_FOREGROUND a26 = null; TILE_ADD_REQUEST_ERROR_NO_STATUS_BAR_SERVICE a27 = null; MODE_UNKNOWN a28 = null; MODE_OFF a29 = null; MODE_HEAT a30 = null; MODE_COOL a31 = null; MODE_HEAT_COOL a32 = null; MODE_ECO a33 = null; FLAG_MODE_OFF a34 = null; FLAG_MODE_HEAT a35 = null; FLAG_MODE_COOL a36 = null; FLAG_MODE_HEAT_COOL a37 = null; FLAG_MODE_ECO a38 = null; TYPE_GENERIC_ON_OFF a39 = null; TYPE_GENERIC_START_STOP a40 = null; TYPE_GENERIC_LOCK_UNLOCK a41 = null; TYPE_GENERIC_OPEN_CLOSE a42 = null; TYPE_GENERIC_ARM_DISARM a43 = null; TYPE_GENERIC_TEMP_SETTING a44 = null; TYPE_GENERIC_RANGE a45 = null; TYPE_LIGHT a46 = null; TYPE_OUTLET a47 = null; TYPE_SWITCH a48 = null; TYPE_THERMOSTAT a49 = null; TYPE_FAN a50 = null; TYPE_AIR_CONDITIONER a51 = null; TYPE_HEATER a52 = null; TYPE_CAMERA a53 = null; TYPE_DOOR a54 = null; TYPE_GARAGE a55 = null; TYPE_LOCK a56 = null; TYPE_WINDOW a57 = null; TYPE_BLINDS a58 = null; TYPE_CURTAIN a59 = null; TYPE_TV a60 = null; TYPE_REMOTE_CONTROL a61 = null; TYPE_REFRIGERATOR a62 = null; TYPE_WASHER a63 = null; TYPE_DRYER a64 = null; TYPE_DISHWASHER a65 = null; TYPE_OVEN a66 = null; TYPE_MICROWAVE a67 = null; TYPE_COFFEE_MAKER a68 = null; TYPE_KETTLE a69 = null; TYPE_VACUUM a70 = null; TYPE_MOWER a71 = null; TYPE_SPRINKLER a72 = null; TYPE_SHOWER a73 = null; TYPE_TOILET a74 = null; TYPE_FAUCET a75 = null; TYPE_VALVE a76 = null; TYPE_SENSOR a77 = null; TYPE_MOTION_SENSOR a78 = null; TYPE_TEMPERATURE_SENSOR a79 = null; TYPE_HUMIDITY_SENSOR a80 = null; TYPE_LIGHT_SENSOR a81 = null; TYPE_SMOKE_DETECTOR a82 = null; TYPE_CARBON_MONOXIDE_DETECTOR a83 = null; TYPE_WATER_LEAK_DETECTOR a84 = null; TYPE_AIR_QUALITY_SENSOR a85 = null; TYPE_SECURITY_SYSTEM a86 = null; TYPE_SET_TOP_BOX a87 = null; TYPE_STREAMING_BOX a88 = null; TYPE_GAME_CONSOLE a89 = null; TYPE_ROUTER a90 = null; TYPE_HUB a91 = null; DISABLE_NONE a92 = null; DISABLE_EXPAND a93 = null; DISABLE_NOTIFICATION_ICONS a94 = null; DISABLE_NOTIFICATION_ALERTS a95 = null; DISABLE_SYSTEM_INFO a96 = null; DISABLE_HOME a97 = null; DISABLE_BACK a98 = null; DISABLE_RECENT a99 = null; DISABLE_CLOCK a100 = null; DISABLE_SEARCH a101 = null; tile a102 = null; control a103 = null; panel a104 = null; android a105 = null; androidx a106 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("ControlWidget *a0 = nil; TileService *a1 = nil; ControlsProviderService *a2 = nil; tile *a3 = nil; control *a4 = nil; panel *a5 = nil; foundation *a6 = nil; widgetkit *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("ControlWidget *a0 = nil; TileService *a1 = nil; ControlsProviderService *a2 = nil; tile *a3 = nil; control *a4 = nil; panel *a5 = nil; foundation *a6 = nil; widgetkit *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("ControlWidget *a0 = nil; TileService *a1 = nil; qsTile *a2 = nil; tile *a3 = nil; control *a4 = nil; panel *a5 = nil; foundation *a6 = nil; widgetkit *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("ControlWidget *a0 = nil; TileService *a1 = nil; qsTile *a2 = nil; tile *a3 = nil; control *a4 = nil; panel *a5 = nil; foundation *a6 = nil; widgetkit *a7 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun quicktile395DartCsHtmlPythonConfirm() {
        // v0.1.395 quicktile audit: Dart TileService stays plain, C# TileService stays plain; HTML data-tile and tile dye as before, Python TileService stays plain and Tk dyes as before.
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
            keywords("var a0: TileService = x; var a1: ControlsProviderService = x; var a2: QuickSettingsTile = x; var a3: ControlWidget = x; var a4: tile = x; var a5: control = x; var a6: panel = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: TileService = x; var a1: ControlsProviderService = x; var a2: QuickSettingsTile = x; var a3: ControlWidget = x; var a4: tile = x; var a5: control = x; var a6: panel = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: TileService = x; var a1: qsTile = x; var a2: requestAddTileService = x; var a3: ControlsProviderService = x; var a4: tile = x; var a5: control = x; var a6: panel = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: TileService = x; var a1: qsTile = x; var a2: requestAddTileService = x; var a3: ControlsProviderService = x; var a4: tile = x; var a5: control = x; var a6: panel = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("TileService a0 = null; ControlsProviderService a1 = null; QuickSettingsTile a2 = null; ControlWidget a3 = null; tile a4 = null; control a5 = null; panel a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("TileService a0 = null; ControlsProviderService a1 = null; QuickSettingsTile a2 = null; ControlWidget a3 = null; tile a4 = null; control a5 = null; panel a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("TileService a0 = null; qsTile a1 = null; requestAddTileService a2 = null; ControlsProviderService a3 = null; tile a4 = null; control a5 = null; panel a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("TileService a0 = null; qsTile a1 = null; requestAddTileService a2 = null; ControlsProviderService a3 = null; tile a4 = null; control a5 = null; panel a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-tile", "tile", "</div", "<script", "</script"),
            keywords("<div data-tile=\"app\" tile=\"x\"></div><script>const a = tile;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-tile=\"app\" tile=\"x\"></div><script>const a = tile;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-tile", "tile", "</div", "<script", "</script"),
            keywords("<div data-tile=\"app\" tile=\"x\"></div><script>const a = tile;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-tile=\"app\" tile=\"x\"></div><script>const a = tile;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = TileService\nb = qsTile\nc = tile\nd = control\ne = panel\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = TileService\nb = qsTile\nc = tile\nd = control\ne = panel\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = TileService\nb = qsTile\nc = tile\nd = control\ne = panel\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = TileService\nb = qsTile\nc = tile\nd = control\ne = panel\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: TileService = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: TileService = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 395\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 395\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 395\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 395\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = TileService\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = TileService\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 395; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 395; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 395\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 395\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 395\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 395\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 395; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 395; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 395; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 395; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: TileService = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: TileService = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 395\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 395\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 395\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 395\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = TileService\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = TileService\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 395; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 395; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 395\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 395\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 395\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 395\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 395; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 395; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 395; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 395; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("TileService true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("TileService true", SyntaxLanguage.PLAIN)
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
            keywords("TileService true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("TileService true", SyntaxLanguage.PLAIN)
        )
    }
}
