package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageWidgetTest: widget audit tests in
 * v0.1.353 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageWidgetTest {

    @Test
    fun widget353KotlinJavaJsSwift() {
        // v0.1.353 widget audit: Kotlin AppWidgetProvider and GlanceAppWidget, Java AppWidgetManager, JS WidgetDefinition and getByTag dye, Swift WidgetCenter and TimelineProvider dye; widget stays plain, RemoteViews dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "AppWidgetProvider", "val", "AppWidgetManager", "val", "AppWidgetHost", "val", "AppWidgetHostView", "val", "AppWidgetProviderInfo", "val", "RemoteViews", "val", "RemoteViewsService", "val", "RemoteViewsFactory", "val", "GlanceAppWidget", "val", "GlanceAppWidgetReceiver", "val", "GlanceAppWidgetManager", "val", "GlanceId", "val", "GlanceModifier", "val", "GlanceTheme", "val", "ImageProvider", "val", "onUpdate", "val", "onEnabled", "val", "onDisabled", "val", "onDeleted", "val", "onAppWidgetOptionsChanged", "val", "onRestored", "val", "provideGlance", "val", "updateAll", "val", "getAppWidgetIds", "val", "updateAppWidget", "val", "partiallyUpdateAppWidget", "val", "notifyAppWidgetViewDataChanged", "val", "bindAppWidgetIdIfAllowed", "val", "getAppWidgetInfo", "val", "getInstalledProviders", "val", "getInstalledProvidersForPackage", "val", "requestPinAppWidget", "val", "isRequestPinAppWidgetSupported", "val", "getAppWidgetOptions", "val", "updateAppWidgetOptions", "val", "allocateAppWidgetId", "val", "deleteAppWidgetId", "val", "setTextViewText", "val", "setImageViewResource", "val", "setImageViewBitmap", "val", "setImageViewUri", "val", "setOnClickPendingIntent", "val", "setPendingIntentTemplate", "val", "setOnClickFillInIntent", "val", "val", "setChronometer", "val", "setChronometerCountDown", "val", "setProgressBar", "val", "setRemoteAdapter", "val", "setEmptyView", "val", "val", "val", "setTextViewTextSize", "val", "setTextViewCompoundDrawables", "val", "removeAllViews", "val", "val", "val", "setDisplayedChild", "val", "setScrollPosition", "val", "setRelativeScrollPosition", "val", "setLightBackgroundLayoutId", "val", "setDarkBackgroundLayoutId", "val", "val", "ACTION_APPWIDGET_UPDATE", "val", "ACTION_APPWIDGET_DELETED", "val", "ACTION_APPWIDGET_ENABLED", "val", "ACTION_APPWIDGET_DISABLED", "val", "ACTION_APPWIDGET_OPTIONS_CHANGED", "val", "ACTION_APPWIDGET_RESTORED", "val", "ACTION_APPWIDGET_CONFIGURE", "val", "EXTRA_APPWIDGET_ID", "val", "EXTRA_APPWIDGET_IDS", "val", "EXTRA_APPWIDGET_PROVIDER", "val", "EXTRA_APPWIDGET_OPTIONS", "val", "OPTION_APPWIDGET_MIN_WIDTH", "val", "OPTION_APPWIDGET_MIN_HEIGHT", "val", "OPTION_APPWIDGET_MAX_WIDTH", "val", "OPTION_APPWIDGET_MAX_HEIGHT", "val", "OPTION_APPWIDGET_HOST_CATEGORY", "val", "OPTION_APPWIDGET_RESIZE_MODE", "val", "INVALID_APPWIDGET_ID", "val", "WIDGET_CATEGORY_HOME_SCREEN", "val", "WIDGET_CATEGORY_KEYGUARD", "val", "WIDGET_CATEGORY_SEARCHBOX", "val", "WIDGET_FEATURE_RECONFIGURABLE", "val", "WIDGET_FEATURE_HIDE_FROM_PICKER", "val", "WIDGET_FEATURE_CONFIGURATION_OPTIONAL", "val", "val", "val", "targetCellWidth", "val", "targetCellHeight", "val", "maxResizeWidth", "val", "maxResizeHeight", "val", "minResizeWidth", "val", "minResizeHeight", "val", "updatePeriodMillis", "val", "initialLayout", "val", "initialKeyguardLayout", "val", "previewImage", "val", "previewLayout", "val", "descriptionRes", "val", "widgetCategory", "val", "widgetFeatures", "val", "resizeMode", "val", "autoAdvanceViewId", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: AppWidgetProvider = x; val a1: AppWidgetManager = x; val a2: AppWidgetHost = x; val a3: AppWidgetHostView = x; val a4: AppWidgetProviderInfo = x; val a5: RemoteViews = x; val a6: RemoteViewsService = x; val a7: RemoteViewsFactory = x; val a8: GlanceAppWidget = x; val a9: GlanceAppWidgetReceiver = x; val a10: GlanceAppWidgetManager = x; val a11: GlanceId = x; val a12: GlanceModifier = x; val a13: GlanceTheme = x; val a14: ImageProvider = x; val a15: onUpdate = x; val a16: onEnabled = x; val a17: onDisabled = x; val a18: onDeleted = x; val a19: onAppWidgetOptionsChanged = x; val a20: onRestored = x; val a21: provideGlance = x; val a22: updateAll = x; val a23: getAppWidgetIds = x; val a24: updateAppWidget = x; val a25: partiallyUpdateAppWidget = x; val a26: notifyAppWidgetViewDataChanged = x; val a27: bindAppWidgetIdIfAllowed = x; val a28: getAppWidgetInfo = x; val a29: getInstalledProviders = x; val a30: getInstalledProvidersForPackage = x; val a31: requestPinAppWidget = x; val a32: isRequestPinAppWidgetSupported = x; val a33: getAppWidgetOptions = x; val a34: updateAppWidgetOptions = x; val a35: allocateAppWidgetId = x; val a36: deleteAppWidgetId = x; val a37: setTextViewText = x; val a38: setImageViewResource = x; val a39: setImageViewBitmap = x; val a40: setImageViewUri = x; val a41: setOnClickPendingIntent = x; val a42: setPendingIntentTemplate = x; val a43: setOnClickFillInIntent = x; val a44: setViewVisibility = x; val a45: setChronometer = x; val a46: setChronometerCountDown = x; val a47: setProgressBar = x; val a48: setRemoteAdapter = x; val a49: setEmptyView = x; val a50: setViewPadding = x; val a51: setTextColor = x; val a52: setTextViewTextSize = x; val a53: setTextViewCompoundDrawables = x; val a54: removeAllViews = x; val a55: showNext = x; val a56: showPrevious = x; val a57: setDisplayedChild = x; val a58: setScrollPosition = x; val a59: setRelativeScrollPosition = x; val a60: setLightBackgroundLayoutId = x; val a61: setDarkBackgroundLayoutId = x; val a62: getLayoutId = x; val a63: ACTION_APPWIDGET_UPDATE = x; val a64: ACTION_APPWIDGET_DELETED = x; val a65: ACTION_APPWIDGET_ENABLED = x; val a66: ACTION_APPWIDGET_DISABLED = x; val a67: ACTION_APPWIDGET_OPTIONS_CHANGED = x; val a68: ACTION_APPWIDGET_RESTORED = x; val a69: ACTION_APPWIDGET_CONFIGURE = x; val a70: EXTRA_APPWIDGET_ID = x; val a71: EXTRA_APPWIDGET_IDS = x; val a72: EXTRA_APPWIDGET_PROVIDER = x; val a73: EXTRA_APPWIDGET_OPTIONS = x; val a74: OPTION_APPWIDGET_MIN_WIDTH = x; val a75: OPTION_APPWIDGET_MIN_HEIGHT = x; val a76: OPTION_APPWIDGET_MAX_WIDTH = x; val a77: OPTION_APPWIDGET_MAX_HEIGHT = x; val a78: OPTION_APPWIDGET_HOST_CATEGORY = x; val a79: OPTION_APPWIDGET_RESIZE_MODE = x; val a80: INVALID_APPWIDGET_ID = x; val a81: WIDGET_CATEGORY_HOME_SCREEN = x; val a82: WIDGET_CATEGORY_KEYGUARD = x; val a83: WIDGET_CATEGORY_SEARCHBOX = x; val a84: WIDGET_FEATURE_RECONFIGURABLE = x; val a85: WIDGET_FEATURE_HIDE_FROM_PICKER = x; val a86: WIDGET_FEATURE_CONFIGURATION_OPTIONAL = x; val a87: minWidth = x; val a88: minHeight = x; val a89: targetCellWidth = x; val a90: targetCellHeight = x; val a91: maxResizeWidth = x; val a92: maxResizeHeight = x; val a93: minResizeWidth = x; val a94: minResizeHeight = x; val a95: updatePeriodMillis = x; val a96: initialLayout = x; val a97: initialKeyguardLayout = x; val a98: previewImage = x; val a99: previewLayout = x; val a100: descriptionRes = x; val a101: widgetCategory = x; val a102: widgetFeatures = x; val a103: resizeMode = x; val a104: autoAdvanceViewId = x; val a105: appwidget = x; val a106: remoteviews = x; val a107: glance = x; val a108: widget = x; val a109: provider = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AppWidgetProvider = x; val a1: AppWidgetManager = x; val a2: AppWidgetHost = x; val a3: AppWidgetHostView = x; val a4: AppWidgetProviderInfo = x; val a5: RemoteViews = x; val a6: RemoteViewsService = x; val a7: RemoteViewsFactory = x; val a8: GlanceAppWidget = x; val a9: GlanceAppWidgetReceiver = x; val a10: GlanceAppWidgetManager = x; val a11: GlanceId = x; val a12: GlanceModifier = x; val a13: GlanceTheme = x; val a14: ImageProvider = x; val a15: onUpdate = x; val a16: onEnabled = x; val a17: onDisabled = x; val a18: onDeleted = x; val a19: onAppWidgetOptionsChanged = x; val a20: onRestored = x; val a21: provideGlance = x; val a22: updateAll = x; val a23: getAppWidgetIds = x; val a24: updateAppWidget = x; val a25: partiallyUpdateAppWidget = x; val a26: notifyAppWidgetViewDataChanged = x; val a27: bindAppWidgetIdIfAllowed = x; val a28: getAppWidgetInfo = x; val a29: getInstalledProviders = x; val a30: getInstalledProvidersForPackage = x; val a31: requestPinAppWidget = x; val a32: isRequestPinAppWidgetSupported = x; val a33: getAppWidgetOptions = x; val a34: updateAppWidgetOptions = x; val a35: allocateAppWidgetId = x; val a36: deleteAppWidgetId = x; val a37: setTextViewText = x; val a38: setImageViewResource = x; val a39: setImageViewBitmap = x; val a40: setImageViewUri = x; val a41: setOnClickPendingIntent = x; val a42: setPendingIntentTemplate = x; val a43: setOnClickFillInIntent = x; val a44: setViewVisibility = x; val a45: setChronometer = x; val a46: setChronometerCountDown = x; val a47: setProgressBar = x; val a48: setRemoteAdapter = x; val a49: setEmptyView = x; val a50: setViewPadding = x; val a51: setTextColor = x; val a52: setTextViewTextSize = x; val a53: setTextViewCompoundDrawables = x; val a54: removeAllViews = x; val a55: showNext = x; val a56: showPrevious = x; val a57: setDisplayedChild = x; val a58: setScrollPosition = x; val a59: setRelativeScrollPosition = x; val a60: setLightBackgroundLayoutId = x; val a61: setDarkBackgroundLayoutId = x; val a62: getLayoutId = x; val a63: ACTION_APPWIDGET_UPDATE = x; val a64: ACTION_APPWIDGET_DELETED = x; val a65: ACTION_APPWIDGET_ENABLED = x; val a66: ACTION_APPWIDGET_DISABLED = x; val a67: ACTION_APPWIDGET_OPTIONS_CHANGED = x; val a68: ACTION_APPWIDGET_RESTORED = x; val a69: ACTION_APPWIDGET_CONFIGURE = x; val a70: EXTRA_APPWIDGET_ID = x; val a71: EXTRA_APPWIDGET_IDS = x; val a72: EXTRA_APPWIDGET_PROVIDER = x; val a73: EXTRA_APPWIDGET_OPTIONS = x; val a74: OPTION_APPWIDGET_MIN_WIDTH = x; val a75: OPTION_APPWIDGET_MIN_HEIGHT = x; val a76: OPTION_APPWIDGET_MAX_WIDTH = x; val a77: OPTION_APPWIDGET_MAX_HEIGHT = x; val a78: OPTION_APPWIDGET_HOST_CATEGORY = x; val a79: OPTION_APPWIDGET_RESIZE_MODE = x; val a80: INVALID_APPWIDGET_ID = x; val a81: WIDGET_CATEGORY_HOME_SCREEN = x; val a82: WIDGET_CATEGORY_KEYGUARD = x; val a83: WIDGET_CATEGORY_SEARCHBOX = x; val a84: WIDGET_FEATURE_RECONFIGURABLE = x; val a85: WIDGET_FEATURE_HIDE_FROM_PICKER = x; val a86: WIDGET_FEATURE_CONFIGURATION_OPTIONAL = x; val a87: minWidth = x; val a88: minHeight = x; val a89: targetCellWidth = x; val a90: targetCellHeight = x; val a91: maxResizeWidth = x; val a92: maxResizeHeight = x; val a93: minResizeWidth = x; val a94: minResizeHeight = x; val a95: updatePeriodMillis = x; val a96: initialLayout = x; val a97: initialKeyguardLayout = x; val a98: previewImage = x; val a99: previewLayout = x; val a100: descriptionRes = x; val a101: widgetCategory = x; val a102: widgetFeatures = x; val a103: resizeMode = x; val a104: autoAdvanceViewId = x; val a105: appwidget = x; val a106: remoteviews = x; val a107: glance = x; val a108: widget = x; val a109: provider = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "GlanceStateDefinition", "val", "PreferencesGlanceStateDefinition", "val", "SingleFileGlanceStateDefinition", "val", "ActionCallback", "val", "ActionParameters", "val", "SizeMode", "val", "DpSize", "val", "LocalSize", "val", "LocalState", "val", "provideContent", "val", "getGlanceIds", "val", "getGlanceIdBy", "val", "updateAppWidgetState", "val", "getAppWidgetState", "val", "deleteAppWidgetState", "val", "currentState", "val", "actionRunCallback", "val", "actionStartActivity", "val", "actionSendBroadcast", "val", "val", "val", "val", "val", "val", "setColorStateList", "val", "setViewOutlinePreferredRadius", "val", "setViewOutlinePreferredRadiusDimen", "val", "addView", "val", "removeView", "val", "onReceive", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: GlanceStateDefinition = x; val a1: PreferencesGlanceStateDefinition = x; val a2: SingleFileGlanceStateDefinition = x; val a3: ActionCallback = x; val a4: ActionParameters = x; val a5: SizeMode = x; val a6: DpSize = x; val a7: LocalSize = x; val a8: LocalState = x; val a9: provideContent = x; val a10: getGlanceIds = x; val a11: getGlanceIdBy = x; val a12: updateAppWidgetState = x; val a13: getAppWidgetState = x; val a14: deleteAppWidgetState = x; val a15: currentState = x; val a16: actionRunCallback = x; val a17: actionStartActivity = x; val a18: actionSendBroadcast = x; val a19: setBoolean = x; val a20: setInt = x; val a21: setFloat = x; val a22: setString = x; val a23: setUri = x; val a24: setColorStateList = x; val a25: setViewOutlinePreferredRadius = x; val a26: setViewOutlinePreferredRadiusDimen = x; val a27: addView = x; val a28: removeView = x; val a29: onReceive = x; val a30: apply = x; val a31: reapply = x; val a32: appwidget = x; val a33: glance = x; val a34: widget = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: GlanceStateDefinition = x; val a1: PreferencesGlanceStateDefinition = x; val a2: SingleFileGlanceStateDefinition = x; val a3: ActionCallback = x; val a4: ActionParameters = x; val a5: SizeMode = x; val a6: DpSize = x; val a7: LocalSize = x; val a8: LocalState = x; val a9: provideContent = x; val a10: getGlanceIds = x; val a11: getGlanceIdBy = x; val a12: updateAppWidgetState = x; val a13: getAppWidgetState = x; val a14: deleteAppWidgetState = x; val a15: currentState = x; val a16: actionRunCallback = x; val a17: actionStartActivity = x; val a18: actionSendBroadcast = x; val a19: setBoolean = x; val a20: setInt = x; val a21: setFloat = x; val a22: setString = x; val a23: setUri = x; val a24: setColorStateList = x; val a25: setViewOutlinePreferredRadius = x; val a26: setViewOutlinePreferredRadiusDimen = x; val a27: addView = x; val a28: removeView = x; val a29: onReceive = x; val a30: apply = x; val a31: reapply = x; val a32: appwidget = x; val a33: glance = x; val a34: widget = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("AppWidgetProvider", "null", "AppWidgetManager", "null", "AppWidgetHost", "null", "AppWidgetHostView", "null", "AppWidgetProviderInfo", "null", "RemoteViews", "null", "RemoteViewsService", "null", "RemoteViewsFactory", "null", "GlanceAppWidget", "null", "GlanceAppWidgetReceiver", "null", "GlanceAppWidgetManager", "null", "GlanceId", "null", "GlanceModifier", "null", "GlanceTheme", "null", "ImageProvider", "null", "onUpdate", "null", "onEnabled", "null", "onDisabled", "null", "onDeleted", "null", "onAppWidgetOptionsChanged", "null", "onRestored", "null", "provideGlance", "null", "updateAll", "null", "getAppWidgetIds", "null", "updateAppWidget", "null", "partiallyUpdateAppWidget", "null", "notifyAppWidgetViewDataChanged", "null", "bindAppWidgetIdIfAllowed", "null", "getAppWidgetInfo", "null", "getInstalledProviders", "null", "getInstalledProvidersForPackage", "null", "requestPinAppWidget", "null", "isRequestPinAppWidgetSupported", "null", "getAppWidgetOptions", "null", "updateAppWidgetOptions", "null", "allocateAppWidgetId", "null", "deleteAppWidgetId", "null", "setTextViewText", "null", "setImageViewResource", "null", "setImageViewBitmap", "null", "setImageViewUri", "null", "setOnClickPendingIntent", "null", "setPendingIntentTemplate", "null", "setOnClickFillInIntent", "null", "null", "setChronometer", "null", "setChronometerCountDown", "null", "setProgressBar", "null", "setRemoteAdapter", "null", "setEmptyView", "null", "null", "null", "setTextViewTextSize", "null", "setTextViewCompoundDrawables", "null", "removeAllViews", "null", "null", "null", "setDisplayedChild", "null", "setScrollPosition", "null", "setRelativeScrollPosition", "null", "setLightBackgroundLayoutId", "null", "setDarkBackgroundLayoutId", "null", "null", "ACTION_APPWIDGET_UPDATE", "null", "ACTION_APPWIDGET_DELETED", "null", "ACTION_APPWIDGET_ENABLED", "null", "ACTION_APPWIDGET_DISABLED", "null", "ACTION_APPWIDGET_OPTIONS_CHANGED", "null", "ACTION_APPWIDGET_RESTORED", "null", "ACTION_APPWIDGET_CONFIGURE", "null", "EXTRA_APPWIDGET_ID", "null", "EXTRA_APPWIDGET_IDS", "null", "EXTRA_APPWIDGET_PROVIDER", "null", "EXTRA_APPWIDGET_OPTIONS", "null", "OPTION_APPWIDGET_MIN_WIDTH", "null", "OPTION_APPWIDGET_MIN_HEIGHT", "null", "OPTION_APPWIDGET_MAX_WIDTH", "null", "OPTION_APPWIDGET_MAX_HEIGHT", "null", "OPTION_APPWIDGET_HOST_CATEGORY", "null", "OPTION_APPWIDGET_RESIZE_MODE", "null", "INVALID_APPWIDGET_ID", "null", "WIDGET_CATEGORY_HOME_SCREEN", "null", "WIDGET_CATEGORY_KEYGUARD", "null", "WIDGET_CATEGORY_SEARCHBOX", "null", "WIDGET_FEATURE_RECONFIGURABLE", "null", "WIDGET_FEATURE_HIDE_FROM_PICKER", "null", "WIDGET_FEATURE_CONFIGURATION_OPTIONAL", "null", "null", "null", "targetCellWidth", "null", "targetCellHeight", "null", "maxResizeWidth", "null", "maxResizeHeight", "null", "minResizeWidth", "null", "minResizeHeight", "null", "updatePeriodMillis", "null", "initialLayout", "null", "initialKeyguardLayout", "null", "previewImage", "null", "previewLayout", "null", "descriptionRes", "null", "widgetCategory", "null", "widgetFeatures", "null", "resizeMode", "null", "autoAdvanceViewId", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("AppWidgetProvider a0 = null; AppWidgetManager a1 = null; AppWidgetHost a2 = null; AppWidgetHostView a3 = null; AppWidgetProviderInfo a4 = null; RemoteViews a5 = null; RemoteViewsService a6 = null; RemoteViewsFactory a7 = null; GlanceAppWidget a8 = null; GlanceAppWidgetReceiver a9 = null; GlanceAppWidgetManager a10 = null; GlanceId a11 = null; GlanceModifier a12 = null; GlanceTheme a13 = null; ImageProvider a14 = null; onUpdate a15 = null; onEnabled a16 = null; onDisabled a17 = null; onDeleted a18 = null; onAppWidgetOptionsChanged a19 = null; onRestored a20 = null; provideGlance a21 = null; updateAll a22 = null; getAppWidgetIds a23 = null; updateAppWidget a24 = null; partiallyUpdateAppWidget a25 = null; notifyAppWidgetViewDataChanged a26 = null; bindAppWidgetIdIfAllowed a27 = null; getAppWidgetInfo a28 = null; getInstalledProviders a29 = null; getInstalledProvidersForPackage a30 = null; requestPinAppWidget a31 = null; isRequestPinAppWidgetSupported a32 = null; getAppWidgetOptions a33 = null; updateAppWidgetOptions a34 = null; allocateAppWidgetId a35 = null; deleteAppWidgetId a36 = null; setTextViewText a37 = null; setImageViewResource a38 = null; setImageViewBitmap a39 = null; setImageViewUri a40 = null; setOnClickPendingIntent a41 = null; setPendingIntentTemplate a42 = null; setOnClickFillInIntent a43 = null; setViewVisibility a44 = null; setChronometer a45 = null; setChronometerCountDown a46 = null; setProgressBar a47 = null; setRemoteAdapter a48 = null; setEmptyView a49 = null; setViewPadding a50 = null; setTextColor a51 = null; setTextViewTextSize a52 = null; setTextViewCompoundDrawables a53 = null; removeAllViews a54 = null; showNext a55 = null; showPrevious a56 = null; setDisplayedChild a57 = null; setScrollPosition a58 = null; setRelativeScrollPosition a59 = null; setLightBackgroundLayoutId a60 = null; setDarkBackgroundLayoutId a61 = null; getLayoutId a62 = null; ACTION_APPWIDGET_UPDATE a63 = null; ACTION_APPWIDGET_DELETED a64 = null; ACTION_APPWIDGET_ENABLED a65 = null; ACTION_APPWIDGET_DISABLED a66 = null; ACTION_APPWIDGET_OPTIONS_CHANGED a67 = null; ACTION_APPWIDGET_RESTORED a68 = null; ACTION_APPWIDGET_CONFIGURE a69 = null; EXTRA_APPWIDGET_ID a70 = null; EXTRA_APPWIDGET_IDS a71 = null; EXTRA_APPWIDGET_PROVIDER a72 = null; EXTRA_APPWIDGET_OPTIONS a73 = null; OPTION_APPWIDGET_MIN_WIDTH a74 = null; OPTION_APPWIDGET_MIN_HEIGHT a75 = null; OPTION_APPWIDGET_MAX_WIDTH a76 = null; OPTION_APPWIDGET_MAX_HEIGHT a77 = null; OPTION_APPWIDGET_HOST_CATEGORY a78 = null; OPTION_APPWIDGET_RESIZE_MODE a79 = null; INVALID_APPWIDGET_ID a80 = null; WIDGET_CATEGORY_HOME_SCREEN a81 = null; WIDGET_CATEGORY_KEYGUARD a82 = null; WIDGET_CATEGORY_SEARCHBOX a83 = null; WIDGET_FEATURE_RECONFIGURABLE a84 = null; WIDGET_FEATURE_HIDE_FROM_PICKER a85 = null; WIDGET_FEATURE_CONFIGURATION_OPTIONAL a86 = null; minWidth a87 = null; minHeight a88 = null; targetCellWidth a89 = null; targetCellHeight a90 = null; maxResizeWidth a91 = null; maxResizeHeight a92 = null; minResizeWidth a93 = null; minResizeHeight a94 = null; updatePeriodMillis a95 = null; initialLayout a96 = null; initialKeyguardLayout a97 = null; previewImage a98 = null; previewLayout a99 = null; descriptionRes a100 = null; widgetCategory a101 = null; widgetFeatures a102 = null; resizeMode a103 = null; autoAdvanceViewId a104 = null; appwidget a105 = null; remoteviews a106 = null; glance a107 = null; widget a108 = null; provider a109 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("AppWidgetProvider a0 = null; AppWidgetManager a1 = null; AppWidgetHost a2 = null; AppWidgetHostView a3 = null; AppWidgetProviderInfo a4 = null; RemoteViews a5 = null; RemoteViewsService a6 = null; RemoteViewsFactory a7 = null; GlanceAppWidget a8 = null; GlanceAppWidgetReceiver a9 = null; GlanceAppWidgetManager a10 = null; GlanceId a11 = null; GlanceModifier a12 = null; GlanceTheme a13 = null; ImageProvider a14 = null; onUpdate a15 = null; onEnabled a16 = null; onDisabled a17 = null; onDeleted a18 = null; onAppWidgetOptionsChanged a19 = null; onRestored a20 = null; provideGlance a21 = null; updateAll a22 = null; getAppWidgetIds a23 = null; updateAppWidget a24 = null; partiallyUpdateAppWidget a25 = null; notifyAppWidgetViewDataChanged a26 = null; bindAppWidgetIdIfAllowed a27 = null; getAppWidgetInfo a28 = null; getInstalledProviders a29 = null; getInstalledProvidersForPackage a30 = null; requestPinAppWidget a31 = null; isRequestPinAppWidgetSupported a32 = null; getAppWidgetOptions a33 = null; updateAppWidgetOptions a34 = null; allocateAppWidgetId a35 = null; deleteAppWidgetId a36 = null; setTextViewText a37 = null; setImageViewResource a38 = null; setImageViewBitmap a39 = null; setImageViewUri a40 = null; setOnClickPendingIntent a41 = null; setPendingIntentTemplate a42 = null; setOnClickFillInIntent a43 = null; setViewVisibility a44 = null; setChronometer a45 = null; setChronometerCountDown a46 = null; setProgressBar a47 = null; setRemoteAdapter a48 = null; setEmptyView a49 = null; setViewPadding a50 = null; setTextColor a51 = null; setTextViewTextSize a52 = null; setTextViewCompoundDrawables a53 = null; removeAllViews a54 = null; showNext a55 = null; showPrevious a56 = null; setDisplayedChild a57 = null; setScrollPosition a58 = null; setRelativeScrollPosition a59 = null; setLightBackgroundLayoutId a60 = null; setDarkBackgroundLayoutId a61 = null; getLayoutId a62 = null; ACTION_APPWIDGET_UPDATE a63 = null; ACTION_APPWIDGET_DELETED a64 = null; ACTION_APPWIDGET_ENABLED a65 = null; ACTION_APPWIDGET_DISABLED a66 = null; ACTION_APPWIDGET_OPTIONS_CHANGED a67 = null; ACTION_APPWIDGET_RESTORED a68 = null; ACTION_APPWIDGET_CONFIGURE a69 = null; EXTRA_APPWIDGET_ID a70 = null; EXTRA_APPWIDGET_IDS a71 = null; EXTRA_APPWIDGET_PROVIDER a72 = null; EXTRA_APPWIDGET_OPTIONS a73 = null; OPTION_APPWIDGET_MIN_WIDTH a74 = null; OPTION_APPWIDGET_MIN_HEIGHT a75 = null; OPTION_APPWIDGET_MAX_WIDTH a76 = null; OPTION_APPWIDGET_MAX_HEIGHT a77 = null; OPTION_APPWIDGET_HOST_CATEGORY a78 = null; OPTION_APPWIDGET_RESIZE_MODE a79 = null; INVALID_APPWIDGET_ID a80 = null; WIDGET_CATEGORY_HOME_SCREEN a81 = null; WIDGET_CATEGORY_KEYGUARD a82 = null; WIDGET_CATEGORY_SEARCHBOX a83 = null; WIDGET_FEATURE_RECONFIGURABLE a84 = null; WIDGET_FEATURE_HIDE_FROM_PICKER a85 = null; WIDGET_FEATURE_CONFIGURATION_OPTIONAL a86 = null; minWidth a87 = null; minHeight a88 = null; targetCellWidth a89 = null; targetCellHeight a90 = null; maxResizeWidth a91 = null; maxResizeHeight a92 = null; minResizeWidth a93 = null; minResizeHeight a94 = null; updatePeriodMillis a95 = null; initialLayout a96 = null; initialKeyguardLayout a97 = null; previewImage a98 = null; previewLayout a99 = null; descriptionRes a100 = null; widgetCategory a101 = null; widgetFeatures a102 = null; resizeMode a103 = null; autoAdvanceViewId a104 = null; appwidget a105 = null; remoteviews a106 = null; glance a107 = null; widget a108 = null; provider a109 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("GlanceStateDefinition", "null", "PreferencesGlanceStateDefinition", "null", "SingleFileGlanceStateDefinition", "null", "ActionCallback", "null", "ActionParameters", "null", "SizeMode", "null", "DpSize", "null", "LocalSize", "null", "LocalState", "null", "provideContent", "null", "getGlanceIds", "null", "getGlanceIdBy", "null", "updateAppWidgetState", "null", "getAppWidgetState", "null", "deleteAppWidgetState", "null", "currentState", "null", "actionRunCallback", "null", "actionStartActivity", "null", "actionSendBroadcast", "null", "null", "null", "null", "null", "null", "setColorStateList", "null", "setViewOutlinePreferredRadius", "null", "setViewOutlinePreferredRadiusDimen", "null", "addView", "null", "removeView", "null", "onReceive", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("GlanceStateDefinition a0 = null; PreferencesGlanceStateDefinition a1 = null; SingleFileGlanceStateDefinition a2 = null; ActionCallback a3 = null; ActionParameters a4 = null; SizeMode a5 = null; DpSize a6 = null; LocalSize a7 = null; LocalState a8 = null; provideContent a9 = null; getGlanceIds a10 = null; getGlanceIdBy a11 = null; updateAppWidgetState a12 = null; getAppWidgetState a13 = null; deleteAppWidgetState a14 = null; currentState a15 = null; actionRunCallback a16 = null; actionStartActivity a17 = null; actionSendBroadcast a18 = null; setBoolean a19 = null; setInt a20 = null; setFloat a21 = null; setString a22 = null; setUri a23 = null; setColorStateList a24 = null; setViewOutlinePreferredRadius a25 = null; setViewOutlinePreferredRadiusDimen a26 = null; addView a27 = null; removeView a28 = null; onReceive a29 = null; apply a30 = null; reapply a31 = null; appwidget a32 = null; glance a33 = null; widget a34 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("GlanceStateDefinition a0 = null; PreferencesGlanceStateDefinition a1 = null; SingleFileGlanceStateDefinition a2 = null; ActionCallback a3 = null; ActionParameters a4 = null; SizeMode a5 = null; DpSize a6 = null; LocalSize a7 = null; LocalState a8 = null; provideContent a9 = null; getGlanceIds a10 = null; getGlanceIdBy a11 = null; updateAppWidgetState a12 = null; getAppWidgetState a13 = null; deleteAppWidgetState a14 = null; currentState a15 = null; actionRunCallback a16 = null; actionStartActivity a17 = null; actionSendBroadcast a18 = null; setBoolean a19 = null; setInt a20 = null; setFloat a21 = null; setString a22 = null; setUri a23 = null; setColorStateList a24 = null; setViewOutlinePreferredRadius a25 = null; setViewOutlinePreferredRadiusDimen a26 = null; addView a27 = null; removeView a28 = null; onReceive a29 = null; apply a30 = null; reapply a31 = null; appwidget a32 = null; glance a33 = null; widget a34 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "WidgetDefinition", "const", "WidgetInstance", "const", "getByTag", "const", "updateByTag", "const", "const", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = WidgetDefinition; const a1 = WidgetInstance; const a2 = getByTag; const a3 = updateByTag; const a4 = matchAll; const a5 = widgets; const a6 = navigator; const a7 = widget; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = WidgetDefinition; const a1 = WidgetInstance; const a2 = getByTag; const a3 = updateByTag; const a4 = matchAll; const a5 = widgets; const a6 = navigator; const a7 = widget; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "getByHostId", "const", "updateByInstanceId", "const", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = getByHostId; const a1 = updateByInstanceId; const a2 = widgets; const a3 = navigator; const a4 = widget; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = getByHostId; const a1 = updateByInstanceId; const a2 = widgets; const a3 = navigator; const a4 = widget; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "WidgetDefinition", "let", "WidgetInstance", "let", "getByTag", "let", "updateByTag", "let", "let", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: WidgetDefinition = x; let a1: WidgetInstance = x; let a2: getByTag = x; let a3: updateByTag = x; let a4: matchAll = x; let a5: widgets = x; let a6: navigator = x; let a7: widget = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: WidgetDefinition = x; let a1: WidgetInstance = x; let a2: getByTag = x; let a3: updateByTag = x; let a4: matchAll = x; let a5: widgets = x; let a6: navigator = x; let a7: widget = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "getByHostId", "let", "updateByInstanceId", "let", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: getByHostId = x; let a1: updateByInstanceId = x; let a2: widgets = x; let a3: navigator = x; let a4: widget = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: getByHostId = x; let a1: updateByInstanceId = x; let a2: widgets = x; let a3: navigator = x; let a4: widget = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "Widget", "var", "WidgetBundle", "var", "WidgetConfiguration", "var", "StaticConfiguration", "var", "IntentConfiguration", "var", "AppIntentConfiguration", "var", "TimelineProvider", "var", "AppIntentTimelineProvider", "var", "IntentTimelineProvider", "var", "Timeline", "var", "TimelineEntry", "var", "TimelineReloadPolicy", "var", "WidgetCenter", "var", "WidgetFamily", "var", "WidgetPreviewContext", "var", "WidgetInfo", "var", "var", "getSnapshot", "var", "getTimeline", "var", "supportedFamilies", "var", "configurationDisplayName", "var", "reloadAllTimelines", "var", "reloadTimelines", "var", "getCurrentConfigurations", "var", "containerBackground", "var", "widgetURL", "var", "widgetAccentable", "var", "var", "systemSmall", "var", "systemMedium", "var", "systemLarge", "var", "systemExtraLarge", "var", "accessoryCircular", "var", "accessoryRectangular", "var", "accessoryInline", "var", "accessoryCorner", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: Widget = x; var a1: WidgetBundle = x; var a2: WidgetConfiguration = x; var a3: StaticConfiguration = x; var a4: IntentConfiguration = x; var a5: AppIntentConfiguration = x; var a6: TimelineProvider = x; var a7: AppIntentTimelineProvider = x; var a8: IntentTimelineProvider = x; var a9: Timeline = x; var a10: TimelineEntry = x; var a11: TimelineReloadPolicy = x; var a12: WidgetCenter = x; var a13: WidgetFamily = x; var a14: WidgetPreviewContext = x; var a15: WidgetInfo = x; var a16: placeholder = x; var a17: getSnapshot = x; var a18: getTimeline = x; var a19: supportedFamilies = x; var a20: configurationDisplayName = x; var a21: reloadAllTimelines = x; var a22: reloadTimelines = x; var a23: getCurrentConfigurations = x; var a24: containerBackground = x; var a25: widgetURL = x; var a26: widgetAccentable = x; var a27: relevance = x; var a28: systemSmall = x; var a29: systemMedium = x; var a30: systemLarge = x; var a31: systemExtraLarge = x; var a32: accessoryCircular = x; var a33: accessoryRectangular = x; var a34: accessoryInline = x; var a35: accessoryCorner = x; var a36: atEnd = x; var a37: widgetkit = x; var a38: swiftui = x; var a39: widget = x; var a40: timeline = x; var a41: family = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: Widget = x; var a1: WidgetBundle = x; var a2: WidgetConfiguration = x; var a3: StaticConfiguration = x; var a4: IntentConfiguration = x; var a5: AppIntentConfiguration = x; var a6: TimelineProvider = x; var a7: AppIntentTimelineProvider = x; var a8: IntentTimelineProvider = x; var a9: Timeline = x; var a10: TimelineEntry = x; var a11: TimelineReloadPolicy = x; var a12: WidgetCenter = x; var a13: WidgetFamily = x; var a14: WidgetPreviewContext = x; var a15: WidgetInfo = x; var a16: placeholder = x; var a17: getSnapshot = x; var a18: getTimeline = x; var a19: supportedFamilies = x; var a20: configurationDisplayName = x; var a21: reloadAllTimelines = x; var a22: reloadTimelines = x; var a23: getCurrentConfigurations = x; var a24: containerBackground = x; var a25: widgetURL = x; var a26: widgetAccentable = x; var a27: relevance = x; var a28: systemSmall = x; var a29: systemMedium = x; var a30: systemLarge = x; var a31: systemExtraLarge = x; var a32: accessoryCircular = x; var a33: accessoryRectangular = x; var a34: accessoryInline = x; var a35: accessoryCorner = x; var a36: atEnd = x; var a37: widgetkit = x; var a38: swiftui = x; var a39: widget = x; var a40: timeline = x; var a41: family = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "ControlWidget", "var", "ControlWidgetButton", "var", "ControlWidgetToggle", "var", "ControlWidgetConfiguration", "var", "StaticControlConfiguration", "var", "AppIntentControlConfiguration", "var", "AppIntentControlValueProvider", "var", "ControlValueProvider", "var", "WidgetPushHandler", "var", "WidgetPushInfo", "var", "promptsForUserConfiguration", "var", "contentMarginsDisabled", "var", "disfavoredLocations", "var", "var", "var", "let", "true"),
            keywords("var a0: ControlWidget = x; var a1: ControlWidgetButton = x; var a2: ControlWidgetToggle = x; var a3: ControlWidgetConfiguration = x; var a4: StaticControlConfiguration = x; var a5: AppIntentControlConfiguration = x; var a6: AppIntentControlValueProvider = x; var a7: ControlValueProvider = x; var a8: WidgetPushHandler = x; var a9: WidgetPushInfo = x; var a10: promptsForUserConfiguration = x; var a11: contentMarginsDisabled = x; var a12: disfavoredLocations = x; var a13: widgetkit = x; var a14: control = x; var a15: widget = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: ControlWidget = x; var a1: ControlWidgetButton = x; var a2: ControlWidgetToggle = x; var a3: ControlWidgetConfiguration = x; var a4: StaticControlConfiguration = x; var a5: AppIntentControlConfiguration = x; var a6: AppIntentControlValueProvider = x; var a7: ControlValueProvider = x; var a8: WidgetPushHandler = x; var a9: WidgetPushInfo = x; var a10: promptsForUserConfiguration = x; var a11: contentMarginsDisabled = x; var a12: disfavoredLocations = x; var a13: widgetkit = x; var a14: control = x; var a15: widget = x; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun widget353DartScalaGroovyObjc() {
        // v0.1.353 widget audit: Dart HomeWidget and updateWidget, Scala AppWidgetProvider and GlanceAppWidget, Groovy AppWidgetProvider and GlanceAppWidget, ObjC NCWidgetProviding and NCWidgetController dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "HomeWidget", "var", "saveWidgetData", "var", "getWidgetData", "var", "updateWidget", "var", "setAppGroupId", "var", "registerInteractivityCallback", "var", "initiallyLaunchedFromHomeWidget", "var", "widgetClicked", "var", "setBackgroundCallback", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: HomeWidget = x; var a1: saveWidgetData = x; var a2: getWidgetData = x; var a3: updateWidget = x; var a4: setAppGroupId = x; var a5: registerInteractivityCallback = x; var a6: initiallyLaunchedFromHomeWidget = x; var a7: widgetClicked = x; var a8: setBackgroundCallback = x; var a9: home = x; var a10: widget = x; var a11: flutter = x; var a12: dart = x; var a13: homewidget = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: HomeWidget = x; var a1: saveWidgetData = x; var a2: getWidgetData = x; var a3: updateWidget = x; var a4: setAppGroupId = x; var a5: registerInteractivityCallback = x; var a6: initiallyLaunchedFromHomeWidget = x; var a7: widgetClicked = x; var a8: setBackgroundCallback = x; var a9: home = x; var a10: widget = x; var a11: flutter = x; var a12: dart = x; var a13: homewidget = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "HomeWidgetBackgroundIntent", "var", "HomeWidgetBackgroundReceiver", "var", "HomeWidgetLaunchIntent", "var", "HomeWidgetProvider", "var", "HomeWidgetGlanceWidgetReceiver", "var", "HomeWidgetGlanceState", "var", "StatelessWidget", "var", "StatefulWidget", "var", "InheritedWidget", "var", "var", "var", "var", "true"),
            keywords("var a0: HomeWidgetBackgroundIntent = x; var a1: HomeWidgetBackgroundReceiver = x; var a2: HomeWidgetLaunchIntent = x; var a3: HomeWidgetProvider = x; var a4: HomeWidgetGlanceWidgetReceiver = x; var a5: HomeWidgetGlanceState = x; var a6: StatelessWidget = x; var a7: StatefulWidget = x; var a8: InheritedWidget = x; var a9: home = x; var a10: widget = x; var a11: flutter = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: HomeWidgetBackgroundIntent = x; var a1: HomeWidgetBackgroundReceiver = x; var a2: HomeWidgetLaunchIntent = x; var a3: HomeWidgetProvider = x; var a4: HomeWidgetGlanceWidgetReceiver = x; var a5: HomeWidgetGlanceState = x; var a6: StatelessWidget = x; var a7: StatefulWidget = x; var a8: InheritedWidget = x; var a9: home = x; var a10: widget = x; var a11: flutter = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "AppWidgetProvider", "null", "val", "AppWidgetManager", "null", "val", "AppWidgetHost", "null", "val", "AppWidgetHostView", "null", "val", "AppWidgetProviderInfo", "null", "val", "RemoteViews", "null", "val", "RemoteViewsService", "null", "val", "RemoteViewsFactory", "null", "val", "GlanceAppWidget", "null", "val", "GlanceAppWidgetReceiver", "null", "val", "GlanceAppWidgetManager", "null", "val", "GlanceId", "null", "val", "GlanceModifier", "null", "val", "GlanceTheme", "null", "val", "ImageProvider", "null", "val", "onUpdate", "null", "val", "onEnabled", "null", "val", "onDisabled", "null", "val", "onDeleted", "null", "val", "onAppWidgetOptionsChanged", "null", "val", "onRestored", "null", "val", "provideGlance", "null", "val", "updateAll", "null", "val", "getAppWidgetIds", "null", "val", "updateAppWidget", "null", "val", "partiallyUpdateAppWidget", "null", "val", "notifyAppWidgetViewDataChanged", "null", "val", "bindAppWidgetIdIfAllowed", "null", "val", "getAppWidgetInfo", "null", "val", "getInstalledProviders", "null", "val", "getInstalledProvidersForPackage", "null", "val", "requestPinAppWidget", "null", "val", "isRequestPinAppWidgetSupported", "null", "val", "getAppWidgetOptions", "null", "val", "updateAppWidgetOptions", "null", "val", "allocateAppWidgetId", "null", "val", "deleteAppWidgetId", "null", "val", "setTextViewText", "null", "val", "setImageViewResource", "null", "val", "setImageViewBitmap", "null", "val", "setImageViewUri", "null", "val", "setOnClickPendingIntent", "null", "val", "setPendingIntentTemplate", "null", "val", "setOnClickFillInIntent", "null", "val", "null", "val", "setChronometer", "null", "val", "setChronometerCountDown", "null", "val", "setProgressBar", "null", "val", "setRemoteAdapter", "null", "val", "setEmptyView", "null", "val", "null", "val", "null", "val", "setTextViewTextSize", "null", "val", "setTextViewCompoundDrawables", "null", "val", "removeAllViews", "null", "val", "null", "val", "null", "val", "setDisplayedChild", "null", "val", "setScrollPosition", "null", "val", "setRelativeScrollPosition", "null", "val", "setLightBackgroundLayoutId", "null", "val", "setDarkBackgroundLayoutId", "null", "val", "null", "val", "ACTION_APPWIDGET_UPDATE", "null", "val", "ACTION_APPWIDGET_DELETED", "null", "val", "ACTION_APPWIDGET_ENABLED", "null", "val", "ACTION_APPWIDGET_DISABLED", "null", "val", "ACTION_APPWIDGET_OPTIONS_CHANGED", "null", "val", "ACTION_APPWIDGET_RESTORED", "null", "val", "ACTION_APPWIDGET_CONFIGURE", "null", "val", "EXTRA_APPWIDGET_ID", "null", "val", "EXTRA_APPWIDGET_IDS", "null", "val", "EXTRA_APPWIDGET_PROVIDER", "null", "val", "EXTRA_APPWIDGET_OPTIONS", "null", "val", "OPTION_APPWIDGET_MIN_WIDTH", "null", "val", "OPTION_APPWIDGET_MIN_HEIGHT", "null", "val", "OPTION_APPWIDGET_MAX_WIDTH", "null", "val", "OPTION_APPWIDGET_MAX_HEIGHT", "null", "val", "OPTION_APPWIDGET_HOST_CATEGORY", "null", "val", "OPTION_APPWIDGET_RESIZE_MODE", "null", "val", "INVALID_APPWIDGET_ID", "null", "val", "WIDGET_CATEGORY_HOME_SCREEN", "null", "val", "WIDGET_CATEGORY_KEYGUARD", "null", "val", "WIDGET_CATEGORY_SEARCHBOX", "null", "val", "WIDGET_FEATURE_RECONFIGURABLE", "null", "val", "WIDGET_FEATURE_HIDE_FROM_PICKER", "null", "val", "WIDGET_FEATURE_CONFIGURATION_OPTIONAL", "null", "val", "null", "val", "null", "val", "targetCellWidth", "null", "val", "targetCellHeight", "null", "val", "maxResizeWidth", "null", "val", "maxResizeHeight", "null", "val", "minResizeWidth", "null", "val", "minResizeHeight", "null", "val", "updatePeriodMillis", "null", "val", "initialLayout", "null", "val", "initialKeyguardLayout", "null", "val", "previewImage", "null", "val", "previewLayout", "null", "val", "descriptionRes", "null", "val", "widgetCategory", "null", "val", "widgetFeatures", "null", "val", "resizeMode", "null", "val", "autoAdvanceViewId", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: AppWidgetProvider = null; val a1: AppWidgetManager = null; val a2: AppWidgetHost = null; val a3: AppWidgetHostView = null; val a4: AppWidgetProviderInfo = null; val a5: RemoteViews = null; val a6: RemoteViewsService = null; val a7: RemoteViewsFactory = null; val a8: GlanceAppWidget = null; val a9: GlanceAppWidgetReceiver = null; val a10: GlanceAppWidgetManager = null; val a11: GlanceId = null; val a12: GlanceModifier = null; val a13: GlanceTheme = null; val a14: ImageProvider = null; val a15: onUpdate = null; val a16: onEnabled = null; val a17: onDisabled = null; val a18: onDeleted = null; val a19: onAppWidgetOptionsChanged = null; val a20: onRestored = null; val a21: provideGlance = null; val a22: updateAll = null; val a23: getAppWidgetIds = null; val a24: updateAppWidget = null; val a25: partiallyUpdateAppWidget = null; val a26: notifyAppWidgetViewDataChanged = null; val a27: bindAppWidgetIdIfAllowed = null; val a28: getAppWidgetInfo = null; val a29: getInstalledProviders = null; val a30: getInstalledProvidersForPackage = null; val a31: requestPinAppWidget = null; val a32: isRequestPinAppWidgetSupported = null; val a33: getAppWidgetOptions = null; val a34: updateAppWidgetOptions = null; val a35: allocateAppWidgetId = null; val a36: deleteAppWidgetId = null; val a37: setTextViewText = null; val a38: setImageViewResource = null; val a39: setImageViewBitmap = null; val a40: setImageViewUri = null; val a41: setOnClickPendingIntent = null; val a42: setPendingIntentTemplate = null; val a43: setOnClickFillInIntent = null; val a44: setViewVisibility = null; val a45: setChronometer = null; val a46: setChronometerCountDown = null; val a47: setProgressBar = null; val a48: setRemoteAdapter = null; val a49: setEmptyView = null; val a50: setViewPadding = null; val a51: setTextColor = null; val a52: setTextViewTextSize = null; val a53: setTextViewCompoundDrawables = null; val a54: removeAllViews = null; val a55: showNext = null; val a56: showPrevious = null; val a57: setDisplayedChild = null; val a58: setScrollPosition = null; val a59: setRelativeScrollPosition = null; val a60: setLightBackgroundLayoutId = null; val a61: setDarkBackgroundLayoutId = null; val a62: getLayoutId = null; val a63: ACTION_APPWIDGET_UPDATE = null; val a64: ACTION_APPWIDGET_DELETED = null; val a65: ACTION_APPWIDGET_ENABLED = null; val a66: ACTION_APPWIDGET_DISABLED = null; val a67: ACTION_APPWIDGET_OPTIONS_CHANGED = null; val a68: ACTION_APPWIDGET_RESTORED = null; val a69: ACTION_APPWIDGET_CONFIGURE = null; val a70: EXTRA_APPWIDGET_ID = null; val a71: EXTRA_APPWIDGET_IDS = null; val a72: EXTRA_APPWIDGET_PROVIDER = null; val a73: EXTRA_APPWIDGET_OPTIONS = null; val a74: OPTION_APPWIDGET_MIN_WIDTH = null; val a75: OPTION_APPWIDGET_MIN_HEIGHT = null; val a76: OPTION_APPWIDGET_MAX_WIDTH = null; val a77: OPTION_APPWIDGET_MAX_HEIGHT = null; val a78: OPTION_APPWIDGET_HOST_CATEGORY = null; val a79: OPTION_APPWIDGET_RESIZE_MODE = null; val a80: INVALID_APPWIDGET_ID = null; val a81: WIDGET_CATEGORY_HOME_SCREEN = null; val a82: WIDGET_CATEGORY_KEYGUARD = null; val a83: WIDGET_CATEGORY_SEARCHBOX = null; val a84: WIDGET_FEATURE_RECONFIGURABLE = null; val a85: WIDGET_FEATURE_HIDE_FROM_PICKER = null; val a86: WIDGET_FEATURE_CONFIGURATION_OPTIONAL = null; val a87: minWidth = null; val a88: minHeight = null; val a89: targetCellWidth = null; val a90: targetCellHeight = null; val a91: maxResizeWidth = null; val a92: maxResizeHeight = null; val a93: minResizeWidth = null; val a94: minResizeHeight = null; val a95: updatePeriodMillis = null; val a96: initialLayout = null; val a97: initialKeyguardLayout = null; val a98: previewImage = null; val a99: previewLayout = null; val a100: descriptionRes = null; val a101: widgetCategory = null; val a102: widgetFeatures = null; val a103: resizeMode = null; val a104: autoAdvanceViewId = null; val a105: appwidget = null; val a106: remoteviews = null; val a107: glance = null; val a108: widget = null; val a109: provider = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: AppWidgetProvider = null; val a1: AppWidgetManager = null; val a2: AppWidgetHost = null; val a3: AppWidgetHostView = null; val a4: AppWidgetProviderInfo = null; val a5: RemoteViews = null; val a6: RemoteViewsService = null; val a7: RemoteViewsFactory = null; val a8: GlanceAppWidget = null; val a9: GlanceAppWidgetReceiver = null; val a10: GlanceAppWidgetManager = null; val a11: GlanceId = null; val a12: GlanceModifier = null; val a13: GlanceTheme = null; val a14: ImageProvider = null; val a15: onUpdate = null; val a16: onEnabled = null; val a17: onDisabled = null; val a18: onDeleted = null; val a19: onAppWidgetOptionsChanged = null; val a20: onRestored = null; val a21: provideGlance = null; val a22: updateAll = null; val a23: getAppWidgetIds = null; val a24: updateAppWidget = null; val a25: partiallyUpdateAppWidget = null; val a26: notifyAppWidgetViewDataChanged = null; val a27: bindAppWidgetIdIfAllowed = null; val a28: getAppWidgetInfo = null; val a29: getInstalledProviders = null; val a30: getInstalledProvidersForPackage = null; val a31: requestPinAppWidget = null; val a32: isRequestPinAppWidgetSupported = null; val a33: getAppWidgetOptions = null; val a34: updateAppWidgetOptions = null; val a35: allocateAppWidgetId = null; val a36: deleteAppWidgetId = null; val a37: setTextViewText = null; val a38: setImageViewResource = null; val a39: setImageViewBitmap = null; val a40: setImageViewUri = null; val a41: setOnClickPendingIntent = null; val a42: setPendingIntentTemplate = null; val a43: setOnClickFillInIntent = null; val a44: setViewVisibility = null; val a45: setChronometer = null; val a46: setChronometerCountDown = null; val a47: setProgressBar = null; val a48: setRemoteAdapter = null; val a49: setEmptyView = null; val a50: setViewPadding = null; val a51: setTextColor = null; val a52: setTextViewTextSize = null; val a53: setTextViewCompoundDrawables = null; val a54: removeAllViews = null; val a55: showNext = null; val a56: showPrevious = null; val a57: setDisplayedChild = null; val a58: setScrollPosition = null; val a59: setRelativeScrollPosition = null; val a60: setLightBackgroundLayoutId = null; val a61: setDarkBackgroundLayoutId = null; val a62: getLayoutId = null; val a63: ACTION_APPWIDGET_UPDATE = null; val a64: ACTION_APPWIDGET_DELETED = null; val a65: ACTION_APPWIDGET_ENABLED = null; val a66: ACTION_APPWIDGET_DISABLED = null; val a67: ACTION_APPWIDGET_OPTIONS_CHANGED = null; val a68: ACTION_APPWIDGET_RESTORED = null; val a69: ACTION_APPWIDGET_CONFIGURE = null; val a70: EXTRA_APPWIDGET_ID = null; val a71: EXTRA_APPWIDGET_IDS = null; val a72: EXTRA_APPWIDGET_PROVIDER = null; val a73: EXTRA_APPWIDGET_OPTIONS = null; val a74: OPTION_APPWIDGET_MIN_WIDTH = null; val a75: OPTION_APPWIDGET_MIN_HEIGHT = null; val a76: OPTION_APPWIDGET_MAX_WIDTH = null; val a77: OPTION_APPWIDGET_MAX_HEIGHT = null; val a78: OPTION_APPWIDGET_HOST_CATEGORY = null; val a79: OPTION_APPWIDGET_RESIZE_MODE = null; val a80: INVALID_APPWIDGET_ID = null; val a81: WIDGET_CATEGORY_HOME_SCREEN = null; val a82: WIDGET_CATEGORY_KEYGUARD = null; val a83: WIDGET_CATEGORY_SEARCHBOX = null; val a84: WIDGET_FEATURE_RECONFIGURABLE = null; val a85: WIDGET_FEATURE_HIDE_FROM_PICKER = null; val a86: WIDGET_FEATURE_CONFIGURATION_OPTIONAL = null; val a87: minWidth = null; val a88: minHeight = null; val a89: targetCellWidth = null; val a90: targetCellHeight = null; val a91: maxResizeWidth = null; val a92: maxResizeHeight = null; val a93: minResizeWidth = null; val a94: minResizeHeight = null; val a95: updatePeriodMillis = null; val a96: initialLayout = null; val a97: initialKeyguardLayout = null; val a98: previewImage = null; val a99: previewLayout = null; val a100: descriptionRes = null; val a101: widgetCategory = null; val a102: widgetFeatures = null; val a103: resizeMode = null; val a104: autoAdvanceViewId = null; val a105: appwidget = null; val a106: remoteviews = null; val a107: glance = null; val a108: widget = null; val a109: provider = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "GlanceStateDefinition", "null", "val", "PreferencesGlanceStateDefinition", "null", "val", "SingleFileGlanceStateDefinition", "null", "val", "ActionCallback", "null", "val", "ActionParameters", "null", "val", "SizeMode", "null", "val", "DpSize", "null", "val", "LocalSize", "null", "val", "LocalState", "null", "val", "provideContent", "null", "val", "getGlanceIds", "null", "val", "getGlanceIdBy", "null", "val", "updateAppWidgetState", "null", "val", "getAppWidgetState", "null", "val", "deleteAppWidgetState", "null", "val", "currentState", "null", "val", "actionRunCallback", "null", "val", "actionStartActivity", "null", "val", "actionSendBroadcast", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "setColorStateList", "null", "val", "setViewOutlinePreferredRadius", "null", "val", "setViewOutlinePreferredRadiusDimen", "null", "val", "addView", "null", "val", "removeView", "null", "val", "onReceive", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: GlanceStateDefinition = null; val a1: PreferencesGlanceStateDefinition = null; val a2: SingleFileGlanceStateDefinition = null; val a3: ActionCallback = null; val a4: ActionParameters = null; val a5: SizeMode = null; val a6: DpSize = null; val a7: LocalSize = null; val a8: LocalState = null; val a9: provideContent = null; val a10: getGlanceIds = null; val a11: getGlanceIdBy = null; val a12: updateAppWidgetState = null; val a13: getAppWidgetState = null; val a14: deleteAppWidgetState = null; val a15: currentState = null; val a16: actionRunCallback = null; val a17: actionStartActivity = null; val a18: actionSendBroadcast = null; val a19: setBoolean = null; val a20: setInt = null; val a21: setFloat = null; val a22: setString = null; val a23: setUri = null; val a24: setColorStateList = null; val a25: setViewOutlinePreferredRadius = null; val a26: setViewOutlinePreferredRadiusDimen = null; val a27: addView = null; val a28: removeView = null; val a29: onReceive = null; val a30: apply = null; val a31: reapply = null; val a32: appwidget = null; val a33: glance = null; val a34: widget = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: GlanceStateDefinition = null; val a1: PreferencesGlanceStateDefinition = null; val a2: SingleFileGlanceStateDefinition = null; val a3: ActionCallback = null; val a4: ActionParameters = null; val a5: SizeMode = null; val a6: DpSize = null; val a7: LocalSize = null; val a8: LocalState = null; val a9: provideContent = null; val a10: getGlanceIds = null; val a11: getGlanceIdBy = null; val a12: updateAppWidgetState = null; val a13: getAppWidgetState = null; val a14: deleteAppWidgetState = null; val a15: currentState = null; val a16: actionRunCallback = null; val a17: actionStartActivity = null; val a18: actionSendBroadcast = null; val a19: setBoolean = null; val a20: setInt = null; val a21: setFloat = null; val a22: setString = null; val a23: setUri = null; val a24: setColorStateList = null; val a25: setViewOutlinePreferredRadius = null; val a26: setViewOutlinePreferredRadiusDimen = null; val a27: addView = null; val a28: removeView = null; val a29: onReceive = null; val a30: apply = null; val a31: reapply = null; val a32: appwidget = null; val a33: glance = null; val a34: widget = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("AppWidgetProvider", "null", "AppWidgetManager", "null", "AppWidgetHost", "null", "AppWidgetHostView", "null", "AppWidgetProviderInfo", "null", "RemoteViews", "null", "RemoteViewsService", "null", "RemoteViewsFactory", "null", "GlanceAppWidget", "null", "GlanceAppWidgetReceiver", "null", "GlanceAppWidgetManager", "null", "GlanceId", "null", "GlanceModifier", "null", "GlanceTheme", "null", "ImageProvider", "null", "onUpdate", "null", "onEnabled", "null", "onDisabled", "null", "onDeleted", "null", "onAppWidgetOptionsChanged", "null", "onRestored", "null", "provideGlance", "null", "updateAll", "null", "getAppWidgetIds", "null", "updateAppWidget", "null", "partiallyUpdateAppWidget", "null", "notifyAppWidgetViewDataChanged", "null", "bindAppWidgetIdIfAllowed", "null", "getAppWidgetInfo", "null", "getInstalledProviders", "null", "getInstalledProvidersForPackage", "null", "requestPinAppWidget", "null", "isRequestPinAppWidgetSupported", "null", "getAppWidgetOptions", "null", "updateAppWidgetOptions", "null", "allocateAppWidgetId", "null", "deleteAppWidgetId", "null", "setTextViewText", "null", "setImageViewResource", "null", "setImageViewBitmap", "null", "setImageViewUri", "null", "setOnClickPendingIntent", "null", "setPendingIntentTemplate", "null", "setOnClickFillInIntent", "null", "null", "setChronometer", "null", "setChronometerCountDown", "null", "setProgressBar", "null", "setRemoteAdapter", "null", "setEmptyView", "null", "null", "null", "setTextViewTextSize", "null", "setTextViewCompoundDrawables", "null", "removeAllViews", "null", "null", "null", "setDisplayedChild", "null", "setScrollPosition", "null", "setRelativeScrollPosition", "null", "setLightBackgroundLayoutId", "null", "setDarkBackgroundLayoutId", "null", "null", "ACTION_APPWIDGET_UPDATE", "null", "ACTION_APPWIDGET_DELETED", "null", "ACTION_APPWIDGET_ENABLED", "null", "ACTION_APPWIDGET_DISABLED", "null", "ACTION_APPWIDGET_OPTIONS_CHANGED", "null", "ACTION_APPWIDGET_RESTORED", "null", "ACTION_APPWIDGET_CONFIGURE", "null", "EXTRA_APPWIDGET_ID", "null", "EXTRA_APPWIDGET_IDS", "null", "EXTRA_APPWIDGET_PROVIDER", "null", "EXTRA_APPWIDGET_OPTIONS", "null", "OPTION_APPWIDGET_MIN_WIDTH", "null", "OPTION_APPWIDGET_MIN_HEIGHT", "null", "OPTION_APPWIDGET_MAX_WIDTH", "null", "OPTION_APPWIDGET_MAX_HEIGHT", "null", "OPTION_APPWIDGET_HOST_CATEGORY", "null", "OPTION_APPWIDGET_RESIZE_MODE", "null", "INVALID_APPWIDGET_ID", "null", "WIDGET_CATEGORY_HOME_SCREEN", "null", "WIDGET_CATEGORY_KEYGUARD", "null", "WIDGET_CATEGORY_SEARCHBOX", "null", "WIDGET_FEATURE_RECONFIGURABLE", "null", "WIDGET_FEATURE_HIDE_FROM_PICKER", "null", "WIDGET_FEATURE_CONFIGURATION_OPTIONAL", "null", "null", "null", "targetCellWidth", "null", "targetCellHeight", "null", "maxResizeWidth", "null", "maxResizeHeight", "null", "minResizeWidth", "null", "minResizeHeight", "null", "updatePeriodMillis", "null", "initialLayout", "null", "initialKeyguardLayout", "null", "previewImage", "null", "previewLayout", "null", "descriptionRes", "null", "widgetCategory", "null", "widgetFeatures", "null", "resizeMode", "null", "autoAdvanceViewId", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("AppWidgetProvider a0 = null; AppWidgetManager a1 = null; AppWidgetHost a2 = null; AppWidgetHostView a3 = null; AppWidgetProviderInfo a4 = null; RemoteViews a5 = null; RemoteViewsService a6 = null; RemoteViewsFactory a7 = null; GlanceAppWidget a8 = null; GlanceAppWidgetReceiver a9 = null; GlanceAppWidgetManager a10 = null; GlanceId a11 = null; GlanceModifier a12 = null; GlanceTheme a13 = null; ImageProvider a14 = null; onUpdate a15 = null; onEnabled a16 = null; onDisabled a17 = null; onDeleted a18 = null; onAppWidgetOptionsChanged a19 = null; onRestored a20 = null; provideGlance a21 = null; updateAll a22 = null; getAppWidgetIds a23 = null; updateAppWidget a24 = null; partiallyUpdateAppWidget a25 = null; notifyAppWidgetViewDataChanged a26 = null; bindAppWidgetIdIfAllowed a27 = null; getAppWidgetInfo a28 = null; getInstalledProviders a29 = null; getInstalledProvidersForPackage a30 = null; requestPinAppWidget a31 = null; isRequestPinAppWidgetSupported a32 = null; getAppWidgetOptions a33 = null; updateAppWidgetOptions a34 = null; allocateAppWidgetId a35 = null; deleteAppWidgetId a36 = null; setTextViewText a37 = null; setImageViewResource a38 = null; setImageViewBitmap a39 = null; setImageViewUri a40 = null; setOnClickPendingIntent a41 = null; setPendingIntentTemplate a42 = null; setOnClickFillInIntent a43 = null; setViewVisibility a44 = null; setChronometer a45 = null; setChronometerCountDown a46 = null; setProgressBar a47 = null; setRemoteAdapter a48 = null; setEmptyView a49 = null; setViewPadding a50 = null; setTextColor a51 = null; setTextViewTextSize a52 = null; setTextViewCompoundDrawables a53 = null; removeAllViews a54 = null; showNext a55 = null; showPrevious a56 = null; setDisplayedChild a57 = null; setScrollPosition a58 = null; setRelativeScrollPosition a59 = null; setLightBackgroundLayoutId a60 = null; setDarkBackgroundLayoutId a61 = null; getLayoutId a62 = null; ACTION_APPWIDGET_UPDATE a63 = null; ACTION_APPWIDGET_DELETED a64 = null; ACTION_APPWIDGET_ENABLED a65 = null; ACTION_APPWIDGET_DISABLED a66 = null; ACTION_APPWIDGET_OPTIONS_CHANGED a67 = null; ACTION_APPWIDGET_RESTORED a68 = null; ACTION_APPWIDGET_CONFIGURE a69 = null; EXTRA_APPWIDGET_ID a70 = null; EXTRA_APPWIDGET_IDS a71 = null; EXTRA_APPWIDGET_PROVIDER a72 = null; EXTRA_APPWIDGET_OPTIONS a73 = null; OPTION_APPWIDGET_MIN_WIDTH a74 = null; OPTION_APPWIDGET_MIN_HEIGHT a75 = null; OPTION_APPWIDGET_MAX_WIDTH a76 = null; OPTION_APPWIDGET_MAX_HEIGHT a77 = null; OPTION_APPWIDGET_HOST_CATEGORY a78 = null; OPTION_APPWIDGET_RESIZE_MODE a79 = null; INVALID_APPWIDGET_ID a80 = null; WIDGET_CATEGORY_HOME_SCREEN a81 = null; WIDGET_CATEGORY_KEYGUARD a82 = null; WIDGET_CATEGORY_SEARCHBOX a83 = null; WIDGET_FEATURE_RECONFIGURABLE a84 = null; WIDGET_FEATURE_HIDE_FROM_PICKER a85 = null; WIDGET_FEATURE_CONFIGURATION_OPTIONAL a86 = null; minWidth a87 = null; minHeight a88 = null; targetCellWidth a89 = null; targetCellHeight a90 = null; maxResizeWidth a91 = null; maxResizeHeight a92 = null; minResizeWidth a93 = null; minResizeHeight a94 = null; updatePeriodMillis a95 = null; initialLayout a96 = null; initialKeyguardLayout a97 = null; previewImage a98 = null; previewLayout a99 = null; descriptionRes a100 = null; widgetCategory a101 = null; widgetFeatures a102 = null; resizeMode a103 = null; autoAdvanceViewId a104 = null; appwidget a105 = null; remoteviews a106 = null; glance a107 = null; widget a108 = null; provider a109 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("AppWidgetProvider a0 = null; AppWidgetManager a1 = null; AppWidgetHost a2 = null; AppWidgetHostView a3 = null; AppWidgetProviderInfo a4 = null; RemoteViews a5 = null; RemoteViewsService a6 = null; RemoteViewsFactory a7 = null; GlanceAppWidget a8 = null; GlanceAppWidgetReceiver a9 = null; GlanceAppWidgetManager a10 = null; GlanceId a11 = null; GlanceModifier a12 = null; GlanceTheme a13 = null; ImageProvider a14 = null; onUpdate a15 = null; onEnabled a16 = null; onDisabled a17 = null; onDeleted a18 = null; onAppWidgetOptionsChanged a19 = null; onRestored a20 = null; provideGlance a21 = null; updateAll a22 = null; getAppWidgetIds a23 = null; updateAppWidget a24 = null; partiallyUpdateAppWidget a25 = null; notifyAppWidgetViewDataChanged a26 = null; bindAppWidgetIdIfAllowed a27 = null; getAppWidgetInfo a28 = null; getInstalledProviders a29 = null; getInstalledProvidersForPackage a30 = null; requestPinAppWidget a31 = null; isRequestPinAppWidgetSupported a32 = null; getAppWidgetOptions a33 = null; updateAppWidgetOptions a34 = null; allocateAppWidgetId a35 = null; deleteAppWidgetId a36 = null; setTextViewText a37 = null; setImageViewResource a38 = null; setImageViewBitmap a39 = null; setImageViewUri a40 = null; setOnClickPendingIntent a41 = null; setPendingIntentTemplate a42 = null; setOnClickFillInIntent a43 = null; setViewVisibility a44 = null; setChronometer a45 = null; setChronometerCountDown a46 = null; setProgressBar a47 = null; setRemoteAdapter a48 = null; setEmptyView a49 = null; setViewPadding a50 = null; setTextColor a51 = null; setTextViewTextSize a52 = null; setTextViewCompoundDrawables a53 = null; removeAllViews a54 = null; showNext a55 = null; showPrevious a56 = null; setDisplayedChild a57 = null; setScrollPosition a58 = null; setRelativeScrollPosition a59 = null; setLightBackgroundLayoutId a60 = null; setDarkBackgroundLayoutId a61 = null; getLayoutId a62 = null; ACTION_APPWIDGET_UPDATE a63 = null; ACTION_APPWIDGET_DELETED a64 = null; ACTION_APPWIDGET_ENABLED a65 = null; ACTION_APPWIDGET_DISABLED a66 = null; ACTION_APPWIDGET_OPTIONS_CHANGED a67 = null; ACTION_APPWIDGET_RESTORED a68 = null; ACTION_APPWIDGET_CONFIGURE a69 = null; EXTRA_APPWIDGET_ID a70 = null; EXTRA_APPWIDGET_IDS a71 = null; EXTRA_APPWIDGET_PROVIDER a72 = null; EXTRA_APPWIDGET_OPTIONS a73 = null; OPTION_APPWIDGET_MIN_WIDTH a74 = null; OPTION_APPWIDGET_MIN_HEIGHT a75 = null; OPTION_APPWIDGET_MAX_WIDTH a76 = null; OPTION_APPWIDGET_MAX_HEIGHT a77 = null; OPTION_APPWIDGET_HOST_CATEGORY a78 = null; OPTION_APPWIDGET_RESIZE_MODE a79 = null; INVALID_APPWIDGET_ID a80 = null; WIDGET_CATEGORY_HOME_SCREEN a81 = null; WIDGET_CATEGORY_KEYGUARD a82 = null; WIDGET_CATEGORY_SEARCHBOX a83 = null; WIDGET_FEATURE_RECONFIGURABLE a84 = null; WIDGET_FEATURE_HIDE_FROM_PICKER a85 = null; WIDGET_FEATURE_CONFIGURATION_OPTIONAL a86 = null; minWidth a87 = null; minHeight a88 = null; targetCellWidth a89 = null; targetCellHeight a90 = null; maxResizeWidth a91 = null; maxResizeHeight a92 = null; minResizeWidth a93 = null; minResizeHeight a94 = null; updatePeriodMillis a95 = null; initialLayout a96 = null; initialKeyguardLayout a97 = null; previewImage a98 = null; previewLayout a99 = null; descriptionRes a100 = null; widgetCategory a101 = null; widgetFeatures a102 = null; resizeMode a103 = null; autoAdvanceViewId a104 = null; appwidget a105 = null; remoteviews a106 = null; glance a107 = null; widget a108 = null; provider a109 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("GlanceStateDefinition", "null", "PreferencesGlanceStateDefinition", "null", "SingleFileGlanceStateDefinition", "null", "ActionCallback", "null", "ActionParameters", "null", "SizeMode", "null", "DpSize", "null", "LocalSize", "null", "LocalState", "null", "provideContent", "null", "getGlanceIds", "null", "getGlanceIdBy", "null", "updateAppWidgetState", "null", "getAppWidgetState", "null", "deleteAppWidgetState", "null", "currentState", "null", "actionRunCallback", "null", "actionStartActivity", "null", "actionSendBroadcast", "null", "null", "null", "null", "null", "null", "setColorStateList", "null", "setViewOutlinePreferredRadius", "null", "setViewOutlinePreferredRadiusDimen", "null", "addView", "null", "removeView", "null", "onReceive", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("GlanceStateDefinition a0 = null; PreferencesGlanceStateDefinition a1 = null; SingleFileGlanceStateDefinition a2 = null; ActionCallback a3 = null; ActionParameters a4 = null; SizeMode a5 = null; DpSize a6 = null; LocalSize a7 = null; LocalState a8 = null; provideContent a9 = null; getGlanceIds a10 = null; getGlanceIdBy a11 = null; updateAppWidgetState a12 = null; getAppWidgetState a13 = null; deleteAppWidgetState a14 = null; currentState a15 = null; actionRunCallback a16 = null; actionStartActivity a17 = null; actionSendBroadcast a18 = null; setBoolean a19 = null; setInt a20 = null; setFloat a21 = null; setString a22 = null; setUri a23 = null; setColorStateList a24 = null; setViewOutlinePreferredRadius a25 = null; setViewOutlinePreferredRadiusDimen a26 = null; addView a27 = null; removeView a28 = null; onReceive a29 = null; apply a30 = null; reapply a31 = null; appwidget a32 = null; glance a33 = null; widget a34 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("GlanceStateDefinition a0 = null; PreferencesGlanceStateDefinition a1 = null; SingleFileGlanceStateDefinition a2 = null; ActionCallback a3 = null; ActionParameters a4 = null; SizeMode a5 = null; DpSize a6 = null; LocalSize a7 = null; LocalState a8 = null; provideContent a9 = null; getGlanceIds a10 = null; getGlanceIdBy a11 = null; updateAppWidgetState a12 = null; getAppWidgetState a13 = null; deleteAppWidgetState a14 = null; currentState a15 = null; actionRunCallback a16 = null; actionStartActivity a17 = null; actionSendBroadcast a18 = null; setBoolean a19 = null; setInt a20 = null; setFloat a21 = null; setString a22 = null; setUri a23 = null; setColorStateList a24 = null; setViewOutlinePreferredRadius a25 = null; setViewOutlinePreferredRadiusDimen a26 = null; addView a27 = null; removeView a28 = null; onReceive a29 = null; apply a30 = null; reapply a31 = null; appwidget a32 = null; glance a33 = null; widget a34 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("NCWidgetProviding", "nil", "NCUpdateResult", "nil", "NCWidgetDisplayMode", "nil", "widgetPerformUpdateWithCompletionHandler", "nil", "widgetActiveDisplayModeDidChange", "nil", "widgetMarginInsetsForProposedMarginInsets", "nil", "setHasContent", "nil", "NCUpdateResultNewData", "nil", "NCUpdateResultNoData", "nil", "NCUpdateResultFailed", "nil", "NCWidgetDisplayModeCompact", "nil", "NCWidgetDisplayModeExpanded", "nil", "nil", "activeDisplayMode", "nil", "largestAvailableDisplayMode", "nil", "setLargestAvailableDisplayMode", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NCWidgetProviding *a0 = nil; NCUpdateResult *a1 = nil; NCWidgetDisplayMode *a2 = nil; widgetPerformUpdateWithCompletionHandler *a3 = nil; widgetActiveDisplayModeDidChange *a4 = nil; widgetMarginInsetsForProposedMarginInsets *a5 = nil; setHasContent *a6 = nil; NCUpdateResultNewData *a7 = nil; NCUpdateResultNoData *a8 = nil; NCUpdateResultFailed *a9 = nil; NCWidgetDisplayModeCompact *a10 = nil; NCWidgetDisplayModeExpanded *a11 = nil; hasContent *a12 = nil; activeDisplayMode *a13 = nil; largestAvailableDisplayMode *a14 = nil; setLargestAvailableDisplayMode *a15 = nil; widgetkit *a16 = nil; notificationcenter *a17 = nil; widget *a18 = nil; extension *a19 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NCWidgetProviding *a0 = nil; NCUpdateResult *a1 = nil; NCWidgetDisplayMode *a2 = nil; widgetPerformUpdateWithCompletionHandler *a3 = nil; widgetActiveDisplayModeDidChange *a4 = nil; widgetMarginInsetsForProposedMarginInsets *a5 = nil; setHasContent *a6 = nil; NCUpdateResultNewData *a7 = nil; NCUpdateResultNoData *a8 = nil; NCUpdateResultFailed *a9 = nil; NCWidgetDisplayModeCompact *a10 = nil; NCWidgetDisplayModeExpanded *a11 = nil; hasContent *a12 = nil; activeDisplayMode *a13 = nil; largestAvailableDisplayMode *a14 = nil; setLargestAvailableDisplayMode *a15 = nil; widgetkit *a16 = nil; notificationcenter *a17 = nil; widget *a18 = nil; extension *a19 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("NCWidgetController", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NCWidgetController *a0 = nil; widgetkit *a1 = nil; widget *a2 = nil; extension *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NCWidgetController *a0 = nil; widgetkit *a1 = nil; widget *a2 = nil; extension *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun widget353CsHtmlPythonConfirm() {
        // v0.1.353 widget audit: C# WidgetManager stays plain; HTML data-widget and lang dye as before, Python AppWidgetProvider stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("WidgetManager a0 = null; WidgetContext a1 = null; WidgetInfo a2 = null; WidgetSize a3 = null; GetWidgetInfos a4 = null; CreateWidget a5 = null; DeleteWidget a6 = null; UpdateWidget a7 = null; windows a8 = null; widget a9 = null; microsoft a10 = null; widgets a11 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("WidgetManager a0 = null; WidgetContext a1 = null; WidgetInfo a2 = null; WidgetSize a3 = null; GetWidgetInfos a4 = null; CreateWidget a5 = null; DeleteWidget a6 = null; UpdateWidget a7 = null; windows a8 = null; widget a9 = null; microsoft a10 = null; widgets a11 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "bool", "true"),
            keywords("WidgetUpdateRequestOptions a0 = null; WidgetCustomState a1 = null; windows a2 = null; widget a3 = null; microsoft a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("WidgetUpdateRequestOptions a0 = null; WidgetCustomState a1 = null; windows a2 = null; widget a3 = null; microsoft a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-widget", "lang", "</div", "<script", "</script"),
            keywords("<div data-widget=\"app\" lang=\"en\"></div><script>const a = widget;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-widget=\"app\" lang=\"en\"></div><script>const a = widget;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-widget", "lang", "</div"),
            keywords("<div data-widget=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"en\""),
            strings("<div data-widget=\"app\" lang=\"en\"></div>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = AppWidgetProvider\nb = WidgetCenter\nc = HomeWidget\nd = WidgetManager\ne = homeWidget\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AppWidgetProvider\nb = WidgetCenter\nc = HomeWidget\nd = WidgetManager\ne = homeWidget\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = AppWidgetProvider\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AppWidgetProvider\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: AppWidgetProvider = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: AppWidgetProvider = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 353\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 353\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 353\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 353\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = AppWidgetProvider\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = AppWidgetProvider\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 353; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 353; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 353\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 353\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 353\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 353\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 353; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 353; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 353; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 353; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            listOf("inc", "eax", "ret"),
            keywords("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            strings("lock inc %eax\nfsin\nfcos\nret", SyntaxLanguage.ASSEMBLY)
        )
        assertEquals(
            listOf<String>(),
            keywords("AppWidgetProvider true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AppWidgetProvider true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("AppWidgetProvider true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("AppWidgetProvider true", SyntaxLanguage.PLAIN)
        )
    }
}
