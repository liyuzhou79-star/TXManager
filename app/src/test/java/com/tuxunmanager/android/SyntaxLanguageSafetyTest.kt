package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageSafetyTest: safety audit tests
 * in v0.1.388 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class). */
class SyntaxLanguageSafetyTest {

    @Test
    fun safety388KotlinJavaScala() {
        // v0.1.388 safety audit: Kotlin SafetyCenterManager and ContentSafetyManager, Java SafetyCenterManager, Scala SafetyCenterManager, LocusId dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "SafetyCenterManager", "val", "SafetyCenterData", "val", "SafetyCenterEntry", "val", "SafetyCenterEntryGroup", "val", "SafetyCenterIssue", "val", "SafetyCenterStaticEntry", "val", "SafetyCenterStaticEntryGroup", "val", "SafetySourceData", "val", "SafetySourceStatus", "val", "SafetySourceIssue", "val", "SafetySourceErrorDetails", "val", "SafetyEvent", "val", "OnSafetyCenterDataChangedListener", "val", "ContentSafetyManager", "val", "ClassifiableContent", "val", "ContentClassificationResult", "val", "ContentClassificationCallback", "val", "LocusId", "val", "IconAction", "val", "ConfirmationDialogDetails", "val", "SeverityLevel", "val", "IssueCategory", "val", "RefreshReason", "val", "SafetyCenterConfig", "val", "SafetySource", "val", "SafetySourcesGroup", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: SafetyCenterManager = x; val a1: SafetyCenterData = x; val a2: SafetyCenterEntry = x; val a3: SafetyCenterEntryGroup = x; val a4: SafetyCenterIssue = x; val a5: SafetyCenterStaticEntry = x; val a6: SafetyCenterStaticEntryGroup = x; val a7: SafetySourceData = x; val a8: SafetySourceStatus = x; val a9: SafetySourceIssue = x; val a10: SafetySourceErrorDetails = x; val a11: SafetyEvent = x; val a12: OnSafetyCenterDataChangedListener = x; val a13: ContentSafetyManager = x; val a14: ClassifiableContent = x; val a15: ContentClassificationResult = x; val a16: ContentClassificationCallback = x; val a17: LocusId = x; val a18: IconAction = x; val a19: ConfirmationDialogDetails = x; val a20: SeverityLevel = x; val a21: IssueCategory = x; val a22: RefreshReason = x; val a23: SafetyCenterConfig = x; val a24: SafetySource = x; val a25: SafetySourcesGroup = x; val a26: safety = x; val a27: content = x; val a28: android = x; val a29: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: SafetyCenterManager = x; val a1: SafetyCenterData = x; val a2: SafetyCenterEntry = x; val a3: SafetyCenterEntryGroup = x; val a4: SafetyCenterIssue = x; val a5: SafetyCenterStaticEntry = x; val a6: SafetyCenterStaticEntryGroup = x; val a7: SafetySourceData = x; val a8: SafetySourceStatus = x; val a9: SafetySourceIssue = x; val a10: SafetySourceErrorDetails = x; val a11: SafetyEvent = x; val a12: OnSafetyCenterDataChangedListener = x; val a13: ContentSafetyManager = x; val a14: ClassifiableContent = x; val a15: ContentClassificationResult = x; val a16: ContentClassificationCallback = x; val a17: LocusId = x; val a18: IconAction = x; val a19: ConfirmationDialogDetails = x; val a20: SeverityLevel = x; val a21: IssueCategory = x; val a22: RefreshReason = x; val a23: SafetyCenterConfig = x; val a24: SafetySource = x; val a25: SafetySourcesGroup = x; val a26: safety = x; val a27: content = x; val a28: android = x; val a29: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "getSafetyCenterData", "val", "addOnSafetyCenterDataChangedListener", "val", "removeOnSafetyCenterDataChangedListener", "val", "onSafetyCenterDataChanged", "val", "refreshSafetySources", "val", "dismissSafetyCenterIssue", "val", "executeSafetyCenterIssueAction", "val", "setSafetySourceData", "val", "clearSafetySourceData", "val", "getSafetySourceData", "val", "reportSafetySourceError", "val", "isSafetyCenterEnabled", "val", "getSafetyCenterConfig", "val", "createContentRestrictedIntent", "val", "isContentSafetyEnabled", "val", "requestContentClassification", "val", "onContentClassification", "val", "getEntriesOrGroups", "val", "getStaticEntryGroups", "val", "getSafetySourceIds", "val", "getIssueCategory", "val", "getOnDismissPendingIntent", "val", "getIssueTypeId", "val", "getDeduplicationGroup", "val", "getCustomNotification", "val", "getConfirmationDialogDetails", "val", "isDismissible", "val", "shouldConfirmDismissal", "val", "getDismissalPendingIntent", "val", "willResolve", "val", "getSuccessMessage", "val", "isInFlight", "val", "getRefreshBroadcastId", "val", "getOriginatingPackageName", "val", "getLocusId", "val", "val", "val", "val", "val", "setSubtitle", "val", "setIssueCategory", "val", "setActions", "val", "addAction", "val", "setOnDismissPendingIntent", "val", "setIssueTypeId", "val", "setDeduplicationGroup", "val", "setCustomNotification", "val", "setSeverityLevel", "val", "setIconAction", "val", "setSeverityUnspecifiedIconType", "val", "getSeverityLevel", "val", "getIconAction", "val", "getSeverityUnspecifiedIconType", "val", "getErrorMessage", "val", "ACTION_SAFETY_CENTER_ENABLED_CHANGED", "val", "ACTION_REFRESH_SAFETY_SOURCES", "val", "EXTRA_REFRESH_SAFETY_SOURCES_BROADCAST_ID", "val", "EXTRA_SAFETY_SOURCE_ID", "val", "EXTRA_SAFETY_SOURCES_GROUP_ID", "val", "EXTRA_SAFETY_SOURCE_ISSUE_ID", "val", "EXTRA_SAFETY_SOURCE_ISSUE_ACTION_ID", "val", "REFRESH_REASON_PAGE_OPEN", "val", "REFRESH_REASON_RESCAN_BUTTON_CLICK", "val", "REFRESH_REASON_DEVICE_REBOOT", "val", "REFRESH_REASON_PERIODIC", "val", "REFRESH_REASON_OTHER", "val", "SAFETY_EVENT_TYPE_SOURCE_STATE_CHANGED", "val", "SAFETY_EVENT_TYPE_REFRESH_REQUESTED", "val", "SAFETY_EVENT_TYPE_DEVICE_REBOOTED", "val", "SAFETY_EVENT_TYPE_RESOLVING_ACTION_SUCCEEDED", "val", "SAFETY_EVENT_TYPE_RESOLVING_ACTION_FAILED", "val", "SEVERITY_LEVEL_UNSPECIFIED", "val", "SEVERITY_LEVEL_INFORMATION", "val", "SEVERITY_LEVEL_RECOMMENDATION", "val", "SEVERITY_LEVEL_CRITICAL_WARNING", "val", "ISSUE_CATEGORY_DEVICE", "val", "ISSUE_CATEGORY_ACCOUNT", "val", "ISSUE_CATEGORY_GENERAL", "val", "ACTION_SHOW_RESTRICTED_CONTENT_DETAILS", "val", "EXTRA_CONTENT_LOCUS_ID", "val", "ROLE_CONTENT_SAFETY", "val", "SAFETY_CENTER_SERVICE", "val", "CONTENT_RESTRICTION_SERVICE", "val", "MANAGE_SAFETY_CENTER", "val", "READ_SAFETY_CENTER_STATUS", "val", "SEND_SAFETY_CENTER_UPDATE", "val", "val", "val", "val", "val", "CONTENT_SENSITIVITY_AUTO", "val", "CONTENT_SENSITIVITY_SENSITIVE", "val", "CONTENT_SENSITIVITY_NOT_SENSITIVE", "val", "setContentSensitivity", "val", "getContentSensitivity", "val", "val", "val", "getTitle", "val", "getSummary", "val", "val", "val", "getStatus", "val", "val", "val", "setTitle", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: getSafetyCenterData = x; val a1: addOnSafetyCenterDataChangedListener = x; val a2: removeOnSafetyCenterDataChangedListener = x; val a3: onSafetyCenterDataChanged = x; val a4: refreshSafetySources = x; val a5: dismissSafetyCenterIssue = x; val a6: executeSafetyCenterIssueAction = x; val a7: setSafetySourceData = x; val a8: clearSafetySourceData = x; val a9: getSafetySourceData = x; val a10: reportSafetySourceError = x; val a11: isSafetyCenterEnabled = x; val a12: getSafetyCenterConfig = x; val a13: createContentRestrictedIntent = x; val a14: isContentSafetyEnabled = x; val a15: requestContentClassification = x; val a16: onContentClassification = x; val a17: getEntriesOrGroups = x; val a18: getStaticEntryGroups = x; val a19: getSafetySourceIds = x; val a20: getIssueCategory = x; val a21: getOnDismissPendingIntent = x; val a22: getIssueTypeId = x; val a23: getDeduplicationGroup = x; val a24: getCustomNotification = x; val a25: getConfirmationDialogDetails = x; val a26: isDismissible = x; val a27: shouldConfirmDismissal = x; val a28: getDismissalPendingIntent = x; val a29: willResolve = x; val a30: getSuccessMessage = x; val a31: isInFlight = x; val a32: getRefreshBroadcastId = x; val a33: getOriginatingPackageName = x; val a34: getLocusId = x; val a35: setStatus = x; val a36: addIssue = x; val a37: setIssues = x; val a38: setExtras = x; val a39: setSubtitle = x; val a40: setIssueCategory = x; val a41: setActions = x; val a42: addAction = x; val a43: setOnDismissPendingIntent = x; val a44: setIssueTypeId = x; val a45: setDeduplicationGroup = x; val a46: setCustomNotification = x; val a47: setSeverityLevel = x; val a48: setIconAction = x; val a49: setSeverityUnspecifiedIconType = x; val a50: getSeverityLevel = x; val a51: getIconAction = x; val a52: getSeverityUnspecifiedIconType = x; val a53: getErrorMessage = x; val a54: ACTION_SAFETY_CENTER_ENABLED_CHANGED = x; val a55: ACTION_REFRESH_SAFETY_SOURCES = x; val a56: EXTRA_REFRESH_SAFETY_SOURCES_BROADCAST_ID = x; val a57: EXTRA_SAFETY_SOURCE_ID = x; val a58: EXTRA_SAFETY_SOURCES_GROUP_ID = x; val a59: EXTRA_SAFETY_SOURCE_ISSUE_ID = x; val a60: EXTRA_SAFETY_SOURCE_ISSUE_ACTION_ID = x; val a61: REFRESH_REASON_PAGE_OPEN = x; val a62: REFRESH_REASON_RESCAN_BUTTON_CLICK = x; val a63: REFRESH_REASON_DEVICE_REBOOT = x; val a64: REFRESH_REASON_PERIODIC = x; val a65: REFRESH_REASON_OTHER = x; val a66: SAFETY_EVENT_TYPE_SOURCE_STATE_CHANGED = x; val a67: SAFETY_EVENT_TYPE_REFRESH_REQUESTED = x; val a68: SAFETY_EVENT_TYPE_DEVICE_REBOOTED = x; val a69: SAFETY_EVENT_TYPE_RESOLVING_ACTION_SUCCEEDED = x; val a70: SAFETY_EVENT_TYPE_RESOLVING_ACTION_FAILED = x; val a71: SEVERITY_LEVEL_UNSPECIFIED = x; val a72: SEVERITY_LEVEL_INFORMATION = x; val a73: SEVERITY_LEVEL_RECOMMENDATION = x; val a74: SEVERITY_LEVEL_CRITICAL_WARNING = x; val a75: ISSUE_CATEGORY_DEVICE = x; val a76: ISSUE_CATEGORY_ACCOUNT = x; val a77: ISSUE_CATEGORY_GENERAL = x; val a78: ACTION_SHOW_RESTRICTED_CONTENT_DETAILS = x; val a79: EXTRA_CONTENT_LOCUS_ID = x; val a80: ROLE_CONTENT_SAFETY = x; val a81: SAFETY_CENTER_SERVICE = x; val a82: CONTENT_RESTRICTION_SERVICE = x; val a83: MANAGE_SAFETY_CENTER = x; val a84: READ_SAFETY_CENTER_STATUS = x; val a85: SEND_SAFETY_CENTER_UPDATE = x; val a86: TYPE_ALLOWED = x; val a87: TYPE_WARNING = x; val a88: TYPE_BLOCKED = x; val a89: TYPE_UNCLASSIFIED = x; val a90: CONTENT_SENSITIVITY_AUTO = x; val a91: CONTENT_SENSITIVITY_SENSITIVE = x; val a92: CONTENT_SENSITIVITY_NOT_SENSITIVE = x; val a93: setContentSensitivity = x; val a94: getContentSensitivity = x; val a95: safety = x; val a96: content = x; val a97: getTitle = x; val a98: getSummary = x; val a99: getId = x; val a100: getType = x; val a101: getStatus = x; val a102: getIssues = x; val a103: getExtras = x; val a104: setTitle = x; val a105: setSummary = x; val a106: setEnabled = x; val a107: getEnabled = x; val a108: builder = x; val a109: build = x; val a110: create = x; val a111: android = x; val a112: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: getSafetyCenterData = x; val a1: addOnSafetyCenterDataChangedListener = x; val a2: removeOnSafetyCenterDataChangedListener = x; val a3: onSafetyCenterDataChanged = x; val a4: refreshSafetySources = x; val a5: dismissSafetyCenterIssue = x; val a6: executeSafetyCenterIssueAction = x; val a7: setSafetySourceData = x; val a8: clearSafetySourceData = x; val a9: getSafetySourceData = x; val a10: reportSafetySourceError = x; val a11: isSafetyCenterEnabled = x; val a12: getSafetyCenterConfig = x; val a13: createContentRestrictedIntent = x; val a14: isContentSafetyEnabled = x; val a15: requestContentClassification = x; val a16: onContentClassification = x; val a17: getEntriesOrGroups = x; val a18: getStaticEntryGroups = x; val a19: getSafetySourceIds = x; val a20: getIssueCategory = x; val a21: getOnDismissPendingIntent = x; val a22: getIssueTypeId = x; val a23: getDeduplicationGroup = x; val a24: getCustomNotification = x; val a25: getConfirmationDialogDetails = x; val a26: isDismissible = x; val a27: shouldConfirmDismissal = x; val a28: getDismissalPendingIntent = x; val a29: willResolve = x; val a30: getSuccessMessage = x; val a31: isInFlight = x; val a32: getRefreshBroadcastId = x; val a33: getOriginatingPackageName = x; val a34: getLocusId = x; val a35: setStatus = x; val a36: addIssue = x; val a37: setIssues = x; val a38: setExtras = x; val a39: setSubtitle = x; val a40: setIssueCategory = x; val a41: setActions = x; val a42: addAction = x; val a43: setOnDismissPendingIntent = x; val a44: setIssueTypeId = x; val a45: setDeduplicationGroup = x; val a46: setCustomNotification = x; val a47: setSeverityLevel = x; val a48: setIconAction = x; val a49: setSeverityUnspecifiedIconType = x; val a50: getSeverityLevel = x; val a51: getIconAction = x; val a52: getSeverityUnspecifiedIconType = x; val a53: getErrorMessage = x; val a54: ACTION_SAFETY_CENTER_ENABLED_CHANGED = x; val a55: ACTION_REFRESH_SAFETY_SOURCES = x; val a56: EXTRA_REFRESH_SAFETY_SOURCES_BROADCAST_ID = x; val a57: EXTRA_SAFETY_SOURCE_ID = x; val a58: EXTRA_SAFETY_SOURCES_GROUP_ID = x; val a59: EXTRA_SAFETY_SOURCE_ISSUE_ID = x; val a60: EXTRA_SAFETY_SOURCE_ISSUE_ACTION_ID = x; val a61: REFRESH_REASON_PAGE_OPEN = x; val a62: REFRESH_REASON_RESCAN_BUTTON_CLICK = x; val a63: REFRESH_REASON_DEVICE_REBOOT = x; val a64: REFRESH_REASON_PERIODIC = x; val a65: REFRESH_REASON_OTHER = x; val a66: SAFETY_EVENT_TYPE_SOURCE_STATE_CHANGED = x; val a67: SAFETY_EVENT_TYPE_REFRESH_REQUESTED = x; val a68: SAFETY_EVENT_TYPE_DEVICE_REBOOTED = x; val a69: SAFETY_EVENT_TYPE_RESOLVING_ACTION_SUCCEEDED = x; val a70: SAFETY_EVENT_TYPE_RESOLVING_ACTION_FAILED = x; val a71: SEVERITY_LEVEL_UNSPECIFIED = x; val a72: SEVERITY_LEVEL_INFORMATION = x; val a73: SEVERITY_LEVEL_RECOMMENDATION = x; val a74: SEVERITY_LEVEL_CRITICAL_WARNING = x; val a75: ISSUE_CATEGORY_DEVICE = x; val a76: ISSUE_CATEGORY_ACCOUNT = x; val a77: ISSUE_CATEGORY_GENERAL = x; val a78: ACTION_SHOW_RESTRICTED_CONTENT_DETAILS = x; val a79: EXTRA_CONTENT_LOCUS_ID = x; val a80: ROLE_CONTENT_SAFETY = x; val a81: SAFETY_CENTER_SERVICE = x; val a82: CONTENT_RESTRICTION_SERVICE = x; val a83: MANAGE_SAFETY_CENTER = x; val a84: READ_SAFETY_CENTER_STATUS = x; val a85: SEND_SAFETY_CENTER_UPDATE = x; val a86: TYPE_ALLOWED = x; val a87: TYPE_WARNING = x; val a88: TYPE_BLOCKED = x; val a89: TYPE_UNCLASSIFIED = x; val a90: CONTENT_SENSITIVITY_AUTO = x; val a91: CONTENT_SENSITIVITY_SENSITIVE = x; val a92: CONTENT_SENSITIVITY_NOT_SENSITIVE = x; val a93: setContentSensitivity = x; val a94: getContentSensitivity = x; val a95: safety = x; val a96: content = x; val a97: getTitle = x; val a98: getSummary = x; val a99: getId = x; val a100: getType = x; val a101: getStatus = x; val a102: getIssues = x; val a103: getExtras = x; val a104: setTitle = x; val a105: setSummary = x; val a106: setEnabled = x; val a107: getEnabled = x; val a108: builder = x; val a109: build = x; val a110: create = x; val a111: android = x; val a112: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("SafetyCenterManager", "null", "SafetyCenterData", "null", "SafetyCenterEntry", "null", "SafetyCenterEntryGroup", "null", "SafetyCenterIssue", "null", "SafetyCenterStaticEntry", "null", "SafetyCenterStaticEntryGroup", "null", "SafetySourceData", "null", "SafetySourceStatus", "null", "SafetySourceIssue", "null", "SafetySourceErrorDetails", "null", "SafetyEvent", "null", "OnSafetyCenterDataChangedListener", "null", "ContentSafetyManager", "null", "ClassifiableContent", "null", "ContentClassificationResult", "null", "ContentClassificationCallback", "null", "LocusId", "null", "IconAction", "null", "ConfirmationDialogDetails", "null", "SeverityLevel", "null", "IssueCategory", "null", "RefreshReason", "null", "SafetyCenterConfig", "null", "SafetySource", "null", "SafetySourcesGroup", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("SafetyCenterManager a0 = null; SafetyCenterData a1 = null; SafetyCenterEntry a2 = null; SafetyCenterEntryGroup a3 = null; SafetyCenterIssue a4 = null; SafetyCenterStaticEntry a5 = null; SafetyCenterStaticEntryGroup a6 = null; SafetySourceData a7 = null; SafetySourceStatus a8 = null; SafetySourceIssue a9 = null; SafetySourceErrorDetails a10 = null; SafetyEvent a11 = null; OnSafetyCenterDataChangedListener a12 = null; ContentSafetyManager a13 = null; ClassifiableContent a14 = null; ContentClassificationResult a15 = null; ContentClassificationCallback a16 = null; LocusId a17 = null; IconAction a18 = null; ConfirmationDialogDetails a19 = null; SeverityLevel a20 = null; IssueCategory a21 = null; RefreshReason a22 = null; SafetyCenterConfig a23 = null; SafetySource a24 = null; SafetySourcesGroup a25 = null; safety a26 = null; content a27 = null; android a28 = null; androidx a29 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("SafetyCenterManager a0 = null; SafetyCenterData a1 = null; SafetyCenterEntry a2 = null; SafetyCenterEntryGroup a3 = null; SafetyCenterIssue a4 = null; SafetyCenterStaticEntry a5 = null; SafetyCenterStaticEntryGroup a6 = null; SafetySourceData a7 = null; SafetySourceStatus a8 = null; SafetySourceIssue a9 = null; SafetySourceErrorDetails a10 = null; SafetyEvent a11 = null; OnSafetyCenterDataChangedListener a12 = null; ContentSafetyManager a13 = null; ClassifiableContent a14 = null; ContentClassificationResult a15 = null; ContentClassificationCallback a16 = null; LocusId a17 = null; IconAction a18 = null; ConfirmationDialogDetails a19 = null; SeverityLevel a20 = null; IssueCategory a21 = null; RefreshReason a22 = null; SafetyCenterConfig a23 = null; SafetySource a24 = null; SafetySourcesGroup a25 = null; safety a26 = null; content a27 = null; android a28 = null; androidx a29 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("getSafetyCenterData", "null", "addOnSafetyCenterDataChangedListener", "null", "removeOnSafetyCenterDataChangedListener", "null", "onSafetyCenterDataChanged", "null", "refreshSafetySources", "null", "dismissSafetyCenterIssue", "null", "executeSafetyCenterIssueAction", "null", "setSafetySourceData", "null", "clearSafetySourceData", "null", "getSafetySourceData", "null", "reportSafetySourceError", "null", "isSafetyCenterEnabled", "null", "getSafetyCenterConfig", "null", "createContentRestrictedIntent", "null", "isContentSafetyEnabled", "null", "requestContentClassification", "null", "onContentClassification", "null", "getEntriesOrGroups", "null", "getStaticEntryGroups", "null", "getSafetySourceIds", "null", "getIssueCategory", "null", "getOnDismissPendingIntent", "null", "getIssueTypeId", "null", "getDeduplicationGroup", "null", "getCustomNotification", "null", "getConfirmationDialogDetails", "null", "isDismissible", "null", "shouldConfirmDismissal", "null", "getDismissalPendingIntent", "null", "willResolve", "null", "getSuccessMessage", "null", "isInFlight", "null", "getRefreshBroadcastId", "null", "getOriginatingPackageName", "null", "getLocusId", "null", "null", "null", "null", "null", "setSubtitle", "null", "setIssueCategory", "null", "setActions", "null", "addAction", "null", "setOnDismissPendingIntent", "null", "setIssueTypeId", "null", "setDeduplicationGroup", "null", "setCustomNotification", "null", "setSeverityLevel", "null", "setIconAction", "null", "setSeverityUnspecifiedIconType", "null", "getSeverityLevel", "null", "getIconAction", "null", "getSeverityUnspecifiedIconType", "null", "getErrorMessage", "null", "ACTION_SAFETY_CENTER_ENABLED_CHANGED", "null", "ACTION_REFRESH_SAFETY_SOURCES", "null", "EXTRA_REFRESH_SAFETY_SOURCES_BROADCAST_ID", "null", "EXTRA_SAFETY_SOURCE_ID", "null", "EXTRA_SAFETY_SOURCES_GROUP_ID", "null", "EXTRA_SAFETY_SOURCE_ISSUE_ID", "null", "EXTRA_SAFETY_SOURCE_ISSUE_ACTION_ID", "null", "REFRESH_REASON_PAGE_OPEN", "null", "REFRESH_REASON_RESCAN_BUTTON_CLICK", "null", "REFRESH_REASON_DEVICE_REBOOT", "null", "REFRESH_REASON_PERIODIC", "null", "REFRESH_REASON_OTHER", "null", "SAFETY_EVENT_TYPE_SOURCE_STATE_CHANGED", "null", "SAFETY_EVENT_TYPE_REFRESH_REQUESTED", "null", "SAFETY_EVENT_TYPE_DEVICE_REBOOTED", "null", "SAFETY_EVENT_TYPE_RESOLVING_ACTION_SUCCEEDED", "null", "SAFETY_EVENT_TYPE_RESOLVING_ACTION_FAILED", "null", "SEVERITY_LEVEL_UNSPECIFIED", "null", "SEVERITY_LEVEL_INFORMATION", "null", "SEVERITY_LEVEL_RECOMMENDATION", "null", "SEVERITY_LEVEL_CRITICAL_WARNING", "null", "ISSUE_CATEGORY_DEVICE", "null", "ISSUE_CATEGORY_ACCOUNT", "null", "ISSUE_CATEGORY_GENERAL", "null", "ACTION_SHOW_RESTRICTED_CONTENT_DETAILS", "null", "EXTRA_CONTENT_LOCUS_ID", "null", "ROLE_CONTENT_SAFETY", "null", "SAFETY_CENTER_SERVICE", "null", "CONTENT_RESTRICTION_SERVICE", "null", "MANAGE_SAFETY_CENTER", "null", "READ_SAFETY_CENTER_STATUS", "null", "SEND_SAFETY_CENTER_UPDATE", "null", "null", "null", "null", "null", "CONTENT_SENSITIVITY_AUTO", "null", "CONTENT_SENSITIVITY_SENSITIVE", "null", "CONTENT_SENSITIVITY_NOT_SENSITIVE", "null", "setContentSensitivity", "null", "getContentSensitivity", "null", "null", "null", "getTitle", "null", "getSummary", "null", "null", "null", "getStatus", "null", "null", "null", "setTitle", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("getSafetyCenterData a0 = null; addOnSafetyCenterDataChangedListener a1 = null; removeOnSafetyCenterDataChangedListener a2 = null; onSafetyCenterDataChanged a3 = null; refreshSafetySources a4 = null; dismissSafetyCenterIssue a5 = null; executeSafetyCenterIssueAction a6 = null; setSafetySourceData a7 = null; clearSafetySourceData a8 = null; getSafetySourceData a9 = null; reportSafetySourceError a10 = null; isSafetyCenterEnabled a11 = null; getSafetyCenterConfig a12 = null; createContentRestrictedIntent a13 = null; isContentSafetyEnabled a14 = null; requestContentClassification a15 = null; onContentClassification a16 = null; getEntriesOrGroups a17 = null; getStaticEntryGroups a18 = null; getSafetySourceIds a19 = null; getIssueCategory a20 = null; getOnDismissPendingIntent a21 = null; getIssueTypeId a22 = null; getDeduplicationGroup a23 = null; getCustomNotification a24 = null; getConfirmationDialogDetails a25 = null; isDismissible a26 = null; shouldConfirmDismissal a27 = null; getDismissalPendingIntent a28 = null; willResolve a29 = null; getSuccessMessage a30 = null; isInFlight a31 = null; getRefreshBroadcastId a32 = null; getOriginatingPackageName a33 = null; getLocusId a34 = null; setStatus a35 = null; addIssue a36 = null; setIssues a37 = null; setExtras a38 = null; setSubtitle a39 = null; setIssueCategory a40 = null; setActions a41 = null; addAction a42 = null; setOnDismissPendingIntent a43 = null; setIssueTypeId a44 = null; setDeduplicationGroup a45 = null; setCustomNotification a46 = null; setSeverityLevel a47 = null; setIconAction a48 = null; setSeverityUnspecifiedIconType a49 = null; getSeverityLevel a50 = null; getIconAction a51 = null; getSeverityUnspecifiedIconType a52 = null; getErrorMessage a53 = null; ACTION_SAFETY_CENTER_ENABLED_CHANGED a54 = null; ACTION_REFRESH_SAFETY_SOURCES a55 = null; EXTRA_REFRESH_SAFETY_SOURCES_BROADCAST_ID a56 = null; EXTRA_SAFETY_SOURCE_ID a57 = null; EXTRA_SAFETY_SOURCES_GROUP_ID a58 = null; EXTRA_SAFETY_SOURCE_ISSUE_ID a59 = null; EXTRA_SAFETY_SOURCE_ISSUE_ACTION_ID a60 = null; REFRESH_REASON_PAGE_OPEN a61 = null; REFRESH_REASON_RESCAN_BUTTON_CLICK a62 = null; REFRESH_REASON_DEVICE_REBOOT a63 = null; REFRESH_REASON_PERIODIC a64 = null; REFRESH_REASON_OTHER a65 = null; SAFETY_EVENT_TYPE_SOURCE_STATE_CHANGED a66 = null; SAFETY_EVENT_TYPE_REFRESH_REQUESTED a67 = null; SAFETY_EVENT_TYPE_DEVICE_REBOOTED a68 = null; SAFETY_EVENT_TYPE_RESOLVING_ACTION_SUCCEEDED a69 = null; SAFETY_EVENT_TYPE_RESOLVING_ACTION_FAILED a70 = null; SEVERITY_LEVEL_UNSPECIFIED a71 = null; SEVERITY_LEVEL_INFORMATION a72 = null; SEVERITY_LEVEL_RECOMMENDATION a73 = null; SEVERITY_LEVEL_CRITICAL_WARNING a74 = null; ISSUE_CATEGORY_DEVICE a75 = null; ISSUE_CATEGORY_ACCOUNT a76 = null; ISSUE_CATEGORY_GENERAL a77 = null; ACTION_SHOW_RESTRICTED_CONTENT_DETAILS a78 = null; EXTRA_CONTENT_LOCUS_ID a79 = null; ROLE_CONTENT_SAFETY a80 = null; SAFETY_CENTER_SERVICE a81 = null; CONTENT_RESTRICTION_SERVICE a82 = null; MANAGE_SAFETY_CENTER a83 = null; READ_SAFETY_CENTER_STATUS a84 = null; SEND_SAFETY_CENTER_UPDATE a85 = null; TYPE_ALLOWED a86 = null; TYPE_WARNING a87 = null; TYPE_BLOCKED a88 = null; TYPE_UNCLASSIFIED a89 = null; CONTENT_SENSITIVITY_AUTO a90 = null; CONTENT_SENSITIVITY_SENSITIVE a91 = null; CONTENT_SENSITIVITY_NOT_SENSITIVE a92 = null; setContentSensitivity a93 = null; getContentSensitivity a94 = null; safety a95 = null; content a96 = null; getTitle a97 = null; getSummary a98 = null; getId a99 = null; getType a100 = null; getStatus a101 = null; getIssues a102 = null; getExtras a103 = null; setTitle a104 = null; setSummary a105 = null; setEnabled a106 = null; getEnabled a107 = null; builder a108 = null; build a109 = null; create a110 = null; android a111 = null; androidx a112 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("getSafetyCenterData a0 = null; addOnSafetyCenterDataChangedListener a1 = null; removeOnSafetyCenterDataChangedListener a2 = null; onSafetyCenterDataChanged a3 = null; refreshSafetySources a4 = null; dismissSafetyCenterIssue a5 = null; executeSafetyCenterIssueAction a6 = null; setSafetySourceData a7 = null; clearSafetySourceData a8 = null; getSafetySourceData a9 = null; reportSafetySourceError a10 = null; isSafetyCenterEnabled a11 = null; getSafetyCenterConfig a12 = null; createContentRestrictedIntent a13 = null; isContentSafetyEnabled a14 = null; requestContentClassification a15 = null; onContentClassification a16 = null; getEntriesOrGroups a17 = null; getStaticEntryGroups a18 = null; getSafetySourceIds a19 = null; getIssueCategory a20 = null; getOnDismissPendingIntent a21 = null; getIssueTypeId a22 = null; getDeduplicationGroup a23 = null; getCustomNotification a24 = null; getConfirmationDialogDetails a25 = null; isDismissible a26 = null; shouldConfirmDismissal a27 = null; getDismissalPendingIntent a28 = null; willResolve a29 = null; getSuccessMessage a30 = null; isInFlight a31 = null; getRefreshBroadcastId a32 = null; getOriginatingPackageName a33 = null; getLocusId a34 = null; setStatus a35 = null; addIssue a36 = null; setIssues a37 = null; setExtras a38 = null; setSubtitle a39 = null; setIssueCategory a40 = null; setActions a41 = null; addAction a42 = null; setOnDismissPendingIntent a43 = null; setIssueTypeId a44 = null; setDeduplicationGroup a45 = null; setCustomNotification a46 = null; setSeverityLevel a47 = null; setIconAction a48 = null; setSeverityUnspecifiedIconType a49 = null; getSeverityLevel a50 = null; getIconAction a51 = null; getSeverityUnspecifiedIconType a52 = null; getErrorMessage a53 = null; ACTION_SAFETY_CENTER_ENABLED_CHANGED a54 = null; ACTION_REFRESH_SAFETY_SOURCES a55 = null; EXTRA_REFRESH_SAFETY_SOURCES_BROADCAST_ID a56 = null; EXTRA_SAFETY_SOURCE_ID a57 = null; EXTRA_SAFETY_SOURCES_GROUP_ID a58 = null; EXTRA_SAFETY_SOURCE_ISSUE_ID a59 = null; EXTRA_SAFETY_SOURCE_ISSUE_ACTION_ID a60 = null; REFRESH_REASON_PAGE_OPEN a61 = null; REFRESH_REASON_RESCAN_BUTTON_CLICK a62 = null; REFRESH_REASON_DEVICE_REBOOT a63 = null; REFRESH_REASON_PERIODIC a64 = null; REFRESH_REASON_OTHER a65 = null; SAFETY_EVENT_TYPE_SOURCE_STATE_CHANGED a66 = null; SAFETY_EVENT_TYPE_REFRESH_REQUESTED a67 = null; SAFETY_EVENT_TYPE_DEVICE_REBOOTED a68 = null; SAFETY_EVENT_TYPE_RESOLVING_ACTION_SUCCEEDED a69 = null; SAFETY_EVENT_TYPE_RESOLVING_ACTION_FAILED a70 = null; SEVERITY_LEVEL_UNSPECIFIED a71 = null; SEVERITY_LEVEL_INFORMATION a72 = null; SEVERITY_LEVEL_RECOMMENDATION a73 = null; SEVERITY_LEVEL_CRITICAL_WARNING a74 = null; ISSUE_CATEGORY_DEVICE a75 = null; ISSUE_CATEGORY_ACCOUNT a76 = null; ISSUE_CATEGORY_GENERAL a77 = null; ACTION_SHOW_RESTRICTED_CONTENT_DETAILS a78 = null; EXTRA_CONTENT_LOCUS_ID a79 = null; ROLE_CONTENT_SAFETY a80 = null; SAFETY_CENTER_SERVICE a81 = null; CONTENT_RESTRICTION_SERVICE a82 = null; MANAGE_SAFETY_CENTER a83 = null; READ_SAFETY_CENTER_STATUS a84 = null; SEND_SAFETY_CENTER_UPDATE a85 = null; TYPE_ALLOWED a86 = null; TYPE_WARNING a87 = null; TYPE_BLOCKED a88 = null; TYPE_UNCLASSIFIED a89 = null; CONTENT_SENSITIVITY_AUTO a90 = null; CONTENT_SENSITIVITY_SENSITIVE a91 = null; CONTENT_SENSITIVITY_NOT_SENSITIVE a92 = null; setContentSensitivity a93 = null; getContentSensitivity a94 = null; safety a95 = null; content a96 = null; getTitle a97 = null; getSummary a98 = null; getId a99 = null; getType a100 = null; getStatus a101 = null; getIssues a102 = null; getExtras a103 = null; setTitle a104 = null; setSummary a105 = null; setEnabled a106 = null; getEnabled a107 = null; builder a108 = null; build a109 = null; create a110 = null; android a111 = null; androidx a112 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "SafetyCenterManager", "null", "val", "SafetyCenterData", "null", "val", "SafetyCenterEntry", "null", "val", "SafetyCenterEntryGroup", "null", "val", "SafetyCenterIssue", "null", "val", "SafetyCenterStaticEntry", "null", "val", "SafetyCenterStaticEntryGroup", "null", "val", "SafetySourceData", "null", "val", "SafetySourceStatus", "null", "val", "SafetySourceIssue", "null", "val", "SafetySourceErrorDetails", "null", "val", "SafetyEvent", "null", "val", "OnSafetyCenterDataChangedListener", "null", "val", "ContentSafetyManager", "null", "val", "ClassifiableContent", "null", "val", "ContentClassificationResult", "null", "val", "ContentClassificationCallback", "null", "val", "LocusId", "null", "val", "IconAction", "null", "val", "ConfirmationDialogDetails", "null", "val", "SeverityLevel", "null", "val", "IssueCategory", "null", "val", "RefreshReason", "null", "val", "SafetyCenterConfig", "null", "val", "SafetySource", "null", "val", "SafetySourcesGroup", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: SafetyCenterManager = null; val a1: SafetyCenterData = null; val a2: SafetyCenterEntry = null; val a3: SafetyCenterEntryGroup = null; val a4: SafetyCenterIssue = null; val a5: SafetyCenterStaticEntry = null; val a6: SafetyCenterStaticEntryGroup = null; val a7: SafetySourceData = null; val a8: SafetySourceStatus = null; val a9: SafetySourceIssue = null; val a10: SafetySourceErrorDetails = null; val a11: SafetyEvent = null; val a12: OnSafetyCenterDataChangedListener = null; val a13: ContentSafetyManager = null; val a14: ClassifiableContent = null; val a15: ContentClassificationResult = null; val a16: ContentClassificationCallback = null; val a17: LocusId = null; val a18: IconAction = null; val a19: ConfirmationDialogDetails = null; val a20: SeverityLevel = null; val a21: IssueCategory = null; val a22: RefreshReason = null; val a23: SafetyCenterConfig = null; val a24: SafetySource = null; val a25: SafetySourcesGroup = null; val a26: safety = null; val a27: content = null; val a28: android = null; val a29: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: SafetyCenterManager = null; val a1: SafetyCenterData = null; val a2: SafetyCenterEntry = null; val a3: SafetyCenterEntryGroup = null; val a4: SafetyCenterIssue = null; val a5: SafetyCenterStaticEntry = null; val a6: SafetyCenterStaticEntryGroup = null; val a7: SafetySourceData = null; val a8: SafetySourceStatus = null; val a9: SafetySourceIssue = null; val a10: SafetySourceErrorDetails = null; val a11: SafetyEvent = null; val a12: OnSafetyCenterDataChangedListener = null; val a13: ContentSafetyManager = null; val a14: ClassifiableContent = null; val a15: ContentClassificationResult = null; val a16: ContentClassificationCallback = null; val a17: LocusId = null; val a18: IconAction = null; val a19: ConfirmationDialogDetails = null; val a20: SeverityLevel = null; val a21: IssueCategory = null; val a22: RefreshReason = null; val a23: SafetyCenterConfig = null; val a24: SafetySource = null; val a25: SafetySourcesGroup = null; val a26: safety = null; val a27: content = null; val a28: android = null; val a29: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "getSafetyCenterData", "null", "val", "addOnSafetyCenterDataChangedListener", "null", "val", "removeOnSafetyCenterDataChangedListener", "null", "val", "onSafetyCenterDataChanged", "null", "val", "refreshSafetySources", "null", "val", "dismissSafetyCenterIssue", "null", "val", "executeSafetyCenterIssueAction", "null", "val", "setSafetySourceData", "null", "val", "clearSafetySourceData", "null", "val", "getSafetySourceData", "null", "val", "reportSafetySourceError", "null", "val", "isSafetyCenterEnabled", "null", "val", "getSafetyCenterConfig", "null", "val", "createContentRestrictedIntent", "null", "val", "isContentSafetyEnabled", "null", "val", "requestContentClassification", "null", "val", "onContentClassification", "null", "val", "getEntriesOrGroups", "null", "val", "getStaticEntryGroups", "null", "val", "getSafetySourceIds", "null", "val", "getIssueCategory", "null", "val", "getOnDismissPendingIntent", "null", "val", "getIssueTypeId", "null", "val", "getDeduplicationGroup", "null", "val", "getCustomNotification", "null", "val", "getConfirmationDialogDetails", "null", "val", "isDismissible", "null", "val", "shouldConfirmDismissal", "null", "val", "getDismissalPendingIntent", "null", "val", "willResolve", "null", "val", "getSuccessMessage", "null", "val", "isInFlight", "null", "val", "getRefreshBroadcastId", "null", "val", "getOriginatingPackageName", "null", "val", "getLocusId", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "setSubtitle", "null", "val", "setIssueCategory", "null", "val", "setActions", "null", "val", "addAction", "null", "val", "setOnDismissPendingIntent", "null", "val", "setIssueTypeId", "null", "val", "setDeduplicationGroup", "null", "val", "setCustomNotification", "null", "val", "setSeverityLevel", "null", "val", "setIconAction", "null", "val", "setSeverityUnspecifiedIconType", "null", "val", "getSeverityLevel", "null", "val", "getIconAction", "null", "val", "getSeverityUnspecifiedIconType", "null", "val", "getErrorMessage", "null", "val", "ACTION_SAFETY_CENTER_ENABLED_CHANGED", "null", "val", "ACTION_REFRESH_SAFETY_SOURCES", "null", "val", "EXTRA_REFRESH_SAFETY_SOURCES_BROADCAST_ID", "null", "val", "EXTRA_SAFETY_SOURCE_ID", "null", "val", "EXTRA_SAFETY_SOURCES_GROUP_ID", "null", "val", "EXTRA_SAFETY_SOURCE_ISSUE_ID", "null", "val", "EXTRA_SAFETY_SOURCE_ISSUE_ACTION_ID", "null", "val", "REFRESH_REASON_PAGE_OPEN", "null", "val", "REFRESH_REASON_RESCAN_BUTTON_CLICK", "null", "val", "REFRESH_REASON_DEVICE_REBOOT", "null", "val", "REFRESH_REASON_PERIODIC", "null", "val", "REFRESH_REASON_OTHER", "null", "val", "SAFETY_EVENT_TYPE_SOURCE_STATE_CHANGED", "null", "val", "SAFETY_EVENT_TYPE_REFRESH_REQUESTED", "null", "val", "SAFETY_EVENT_TYPE_DEVICE_REBOOTED", "null", "val", "SAFETY_EVENT_TYPE_RESOLVING_ACTION_SUCCEEDED", "null", "val", "SAFETY_EVENT_TYPE_RESOLVING_ACTION_FAILED", "null", "val", "SEVERITY_LEVEL_UNSPECIFIED", "null", "val", "SEVERITY_LEVEL_INFORMATION", "null", "val", "SEVERITY_LEVEL_RECOMMENDATION", "null", "val", "SEVERITY_LEVEL_CRITICAL_WARNING", "null", "val", "ISSUE_CATEGORY_DEVICE", "null", "val", "ISSUE_CATEGORY_ACCOUNT", "null", "val", "ISSUE_CATEGORY_GENERAL", "null", "val", "ACTION_SHOW_RESTRICTED_CONTENT_DETAILS", "null", "val", "EXTRA_CONTENT_LOCUS_ID", "null", "val", "ROLE_CONTENT_SAFETY", "null", "val", "SAFETY_CENTER_SERVICE", "null", "val", "CONTENT_RESTRICTION_SERVICE", "null", "val", "MANAGE_SAFETY_CENTER", "null", "val", "READ_SAFETY_CENTER_STATUS", "null", "val", "SEND_SAFETY_CENTER_UPDATE", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "CONTENT_SENSITIVITY_AUTO", "null", "val", "CONTENT_SENSITIVITY_SENSITIVE", "null", "val", "CONTENT_SENSITIVITY_NOT_SENSITIVE", "null", "val", "setContentSensitivity", "null", "val", "getContentSensitivity", "null", "val", "null", "val", "null", "val", "getTitle", "null", "val", "getSummary", "null", "val", "null", "val", "null", "val", "getStatus", "null", "val", "null", "val", "null", "val", "setTitle", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: getSafetyCenterData = null; val a1: addOnSafetyCenterDataChangedListener = null; val a2: removeOnSafetyCenterDataChangedListener = null; val a3: onSafetyCenterDataChanged = null; val a4: refreshSafetySources = null; val a5: dismissSafetyCenterIssue = null; val a6: executeSafetyCenterIssueAction = null; val a7: setSafetySourceData = null; val a8: clearSafetySourceData = null; val a9: getSafetySourceData = null; val a10: reportSafetySourceError = null; val a11: isSafetyCenterEnabled = null; val a12: getSafetyCenterConfig = null; val a13: createContentRestrictedIntent = null; val a14: isContentSafetyEnabled = null; val a15: requestContentClassification = null; val a16: onContentClassification = null; val a17: getEntriesOrGroups = null; val a18: getStaticEntryGroups = null; val a19: getSafetySourceIds = null; val a20: getIssueCategory = null; val a21: getOnDismissPendingIntent = null; val a22: getIssueTypeId = null; val a23: getDeduplicationGroup = null; val a24: getCustomNotification = null; val a25: getConfirmationDialogDetails = null; val a26: isDismissible = null; val a27: shouldConfirmDismissal = null; val a28: getDismissalPendingIntent = null; val a29: willResolve = null; val a30: getSuccessMessage = null; val a31: isInFlight = null; val a32: getRefreshBroadcastId = null; val a33: getOriginatingPackageName = null; val a34: getLocusId = null; val a35: setStatus = null; val a36: addIssue = null; val a37: setIssues = null; val a38: setExtras = null; val a39: setSubtitle = null; val a40: setIssueCategory = null; val a41: setActions = null; val a42: addAction = null; val a43: setOnDismissPendingIntent = null; val a44: setIssueTypeId = null; val a45: setDeduplicationGroup = null; val a46: setCustomNotification = null; val a47: setSeverityLevel = null; val a48: setIconAction = null; val a49: setSeverityUnspecifiedIconType = null; val a50: getSeverityLevel = null; val a51: getIconAction = null; val a52: getSeverityUnspecifiedIconType = null; val a53: getErrorMessage = null; val a54: ACTION_SAFETY_CENTER_ENABLED_CHANGED = null; val a55: ACTION_REFRESH_SAFETY_SOURCES = null; val a56: EXTRA_REFRESH_SAFETY_SOURCES_BROADCAST_ID = null; val a57: EXTRA_SAFETY_SOURCE_ID = null; val a58: EXTRA_SAFETY_SOURCES_GROUP_ID = null; val a59: EXTRA_SAFETY_SOURCE_ISSUE_ID = null; val a60: EXTRA_SAFETY_SOURCE_ISSUE_ACTION_ID = null; val a61: REFRESH_REASON_PAGE_OPEN = null; val a62: REFRESH_REASON_RESCAN_BUTTON_CLICK = null; val a63: REFRESH_REASON_DEVICE_REBOOT = null; val a64: REFRESH_REASON_PERIODIC = null; val a65: REFRESH_REASON_OTHER = null; val a66: SAFETY_EVENT_TYPE_SOURCE_STATE_CHANGED = null; val a67: SAFETY_EVENT_TYPE_REFRESH_REQUESTED = null; val a68: SAFETY_EVENT_TYPE_DEVICE_REBOOTED = null; val a69: SAFETY_EVENT_TYPE_RESOLVING_ACTION_SUCCEEDED = null; val a70: SAFETY_EVENT_TYPE_RESOLVING_ACTION_FAILED = null; val a71: SEVERITY_LEVEL_UNSPECIFIED = null; val a72: SEVERITY_LEVEL_INFORMATION = null; val a73: SEVERITY_LEVEL_RECOMMENDATION = null; val a74: SEVERITY_LEVEL_CRITICAL_WARNING = null; val a75: ISSUE_CATEGORY_DEVICE = null; val a76: ISSUE_CATEGORY_ACCOUNT = null; val a77: ISSUE_CATEGORY_GENERAL = null; val a78: ACTION_SHOW_RESTRICTED_CONTENT_DETAILS = null; val a79: EXTRA_CONTENT_LOCUS_ID = null; val a80: ROLE_CONTENT_SAFETY = null; val a81: SAFETY_CENTER_SERVICE = null; val a82: CONTENT_RESTRICTION_SERVICE = null; val a83: MANAGE_SAFETY_CENTER = null; val a84: READ_SAFETY_CENTER_STATUS = null; val a85: SEND_SAFETY_CENTER_UPDATE = null; val a86: TYPE_ALLOWED = null; val a87: TYPE_WARNING = null; val a88: TYPE_BLOCKED = null; val a89: TYPE_UNCLASSIFIED = null; val a90: CONTENT_SENSITIVITY_AUTO = null; val a91: CONTENT_SENSITIVITY_SENSITIVE = null; val a92: CONTENT_SENSITIVITY_NOT_SENSITIVE = null; val a93: setContentSensitivity = null; val a94: getContentSensitivity = null; val a95: safety = null; val a96: content = null; val a97: getTitle = null; val a98: getSummary = null; val a99: getId = null; val a100: getType = null; val a101: getStatus = null; val a102: getIssues = null; val a103: getExtras = null; val a104: setTitle = null; val a105: setSummary = null; val a106: setEnabled = null; val a107: getEnabled = null; val a108: builder = null; val a109: build = null; val a110: create = null; val a111: android = null; val a112: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: getSafetyCenterData = null; val a1: addOnSafetyCenterDataChangedListener = null; val a2: removeOnSafetyCenterDataChangedListener = null; val a3: onSafetyCenterDataChanged = null; val a4: refreshSafetySources = null; val a5: dismissSafetyCenterIssue = null; val a6: executeSafetyCenterIssueAction = null; val a7: setSafetySourceData = null; val a8: clearSafetySourceData = null; val a9: getSafetySourceData = null; val a10: reportSafetySourceError = null; val a11: isSafetyCenterEnabled = null; val a12: getSafetyCenterConfig = null; val a13: createContentRestrictedIntent = null; val a14: isContentSafetyEnabled = null; val a15: requestContentClassification = null; val a16: onContentClassification = null; val a17: getEntriesOrGroups = null; val a18: getStaticEntryGroups = null; val a19: getSafetySourceIds = null; val a20: getIssueCategory = null; val a21: getOnDismissPendingIntent = null; val a22: getIssueTypeId = null; val a23: getDeduplicationGroup = null; val a24: getCustomNotification = null; val a25: getConfirmationDialogDetails = null; val a26: isDismissible = null; val a27: shouldConfirmDismissal = null; val a28: getDismissalPendingIntent = null; val a29: willResolve = null; val a30: getSuccessMessage = null; val a31: isInFlight = null; val a32: getRefreshBroadcastId = null; val a33: getOriginatingPackageName = null; val a34: getLocusId = null; val a35: setStatus = null; val a36: addIssue = null; val a37: setIssues = null; val a38: setExtras = null; val a39: setSubtitle = null; val a40: setIssueCategory = null; val a41: setActions = null; val a42: addAction = null; val a43: setOnDismissPendingIntent = null; val a44: setIssueTypeId = null; val a45: setDeduplicationGroup = null; val a46: setCustomNotification = null; val a47: setSeverityLevel = null; val a48: setIconAction = null; val a49: setSeverityUnspecifiedIconType = null; val a50: getSeverityLevel = null; val a51: getIconAction = null; val a52: getSeverityUnspecifiedIconType = null; val a53: getErrorMessage = null; val a54: ACTION_SAFETY_CENTER_ENABLED_CHANGED = null; val a55: ACTION_REFRESH_SAFETY_SOURCES = null; val a56: EXTRA_REFRESH_SAFETY_SOURCES_BROADCAST_ID = null; val a57: EXTRA_SAFETY_SOURCE_ID = null; val a58: EXTRA_SAFETY_SOURCES_GROUP_ID = null; val a59: EXTRA_SAFETY_SOURCE_ISSUE_ID = null; val a60: EXTRA_SAFETY_SOURCE_ISSUE_ACTION_ID = null; val a61: REFRESH_REASON_PAGE_OPEN = null; val a62: REFRESH_REASON_RESCAN_BUTTON_CLICK = null; val a63: REFRESH_REASON_DEVICE_REBOOT = null; val a64: REFRESH_REASON_PERIODIC = null; val a65: REFRESH_REASON_OTHER = null; val a66: SAFETY_EVENT_TYPE_SOURCE_STATE_CHANGED = null; val a67: SAFETY_EVENT_TYPE_REFRESH_REQUESTED = null; val a68: SAFETY_EVENT_TYPE_DEVICE_REBOOTED = null; val a69: SAFETY_EVENT_TYPE_RESOLVING_ACTION_SUCCEEDED = null; val a70: SAFETY_EVENT_TYPE_RESOLVING_ACTION_FAILED = null; val a71: SEVERITY_LEVEL_UNSPECIFIED = null; val a72: SEVERITY_LEVEL_INFORMATION = null; val a73: SEVERITY_LEVEL_RECOMMENDATION = null; val a74: SEVERITY_LEVEL_CRITICAL_WARNING = null; val a75: ISSUE_CATEGORY_DEVICE = null; val a76: ISSUE_CATEGORY_ACCOUNT = null; val a77: ISSUE_CATEGORY_GENERAL = null; val a78: ACTION_SHOW_RESTRICTED_CONTENT_DETAILS = null; val a79: EXTRA_CONTENT_LOCUS_ID = null; val a80: ROLE_CONTENT_SAFETY = null; val a81: SAFETY_CENTER_SERVICE = null; val a82: CONTENT_RESTRICTION_SERVICE = null; val a83: MANAGE_SAFETY_CENTER = null; val a84: READ_SAFETY_CENTER_STATUS = null; val a85: SEND_SAFETY_CENTER_UPDATE = null; val a86: TYPE_ALLOWED = null; val a87: TYPE_WARNING = null; val a88: TYPE_BLOCKED = null; val a89: TYPE_UNCLASSIFIED = null; val a90: CONTENT_SENSITIVITY_AUTO = null; val a91: CONTENT_SENSITIVITY_SENSITIVE = null; val a92: CONTENT_SENSITIVITY_NOT_SENSITIVE = null; val a93: setContentSensitivity = null; val a94: getContentSensitivity = null; val a95: safety = null; val a96: content = null; val a97: getTitle = null; val a98: getSummary = null; val a99: getId = null; val a100: getType = null; val a101: getStatus = null; val a102: getIssues = null; val a103: getExtras = null; val a104: setTitle = null; val a105: setSummary = null; val a106: setEnabled = null; val a107: getEnabled = null; val a108: builder = null; val a109: build = null; val a110: create = null; val a111: android = null; val a112: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun safety388JsSwiftGroovyObjc() {
        // v0.1.388 safety audit: JS window dyes as before and SafetyCenterManager stays plain, Swift SCSensitivityAnalyzer stays plain, Groovy SafetyCenterManager dyes, ObjC SCSensitivityAnalyzer stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = SafetyCenterManager; const a1 = ContentSafetyManager; const a2 = ClassifiableContent; const a3 = ContentClassificationResult; const a4 = SCSensitivityAnalyzer; const a5 = safety; const a6 = content; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = SafetyCenterManager; const a1 = ContentSafetyManager; const a2 = ClassifiableContent; const a3 = ContentClassificationResult; const a4 = SCSensitivityAnalyzer; const a5 = safety; const a6 = content; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "const", "window", "const", "navigator", "const", "true"),
            keywords("const a0 = SafetyCenterManager; const a1 = ContentSafetyManager; const a2 = ClassifiableContent; const a3 = ContentClassificationResult; const a4 = SCSensitivityAnalyzer; const a5 = safety; const a6 = content; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = SafetyCenterManager; const a1 = ContentSafetyManager; const a2 = ClassifiableContent; const a3 = ContentClassificationResult; const a4 = SCSensitivityAnalyzer; const a5 = safety; const a6 = content; const a7 = window; const a8 = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: SafetyCenterManager = x; let a1: ContentSafetyManager = x; let a2: ClassifiableContent = x; let a3: ContentClassificationResult = x; let a4: SCSensitivityAnalyzer = x; let a5: safety = x; let a6: content = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: SafetyCenterManager = x; let a1: ContentSafetyManager = x; let a2: ClassifiableContent = x; let a3: ContentClassificationResult = x; let a4: SCSensitivityAnalyzer = x; let a5: safety = x; let a6: content = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "let", "window", "let", "navigator", "const", "boolean", "true"),
            keywords("let a0: SafetyCenterManager = x; let a1: ContentSafetyManager = x; let a2: ClassifiableContent = x; let a3: ContentClassificationResult = x; let a4: SCSensitivityAnalyzer = x; let a5: safety = x; let a6: content = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: SafetyCenterManager = x; let a1: ContentSafetyManager = x; let a2: ClassifiableContent = x; let a3: ContentClassificationResult = x; let a4: SCSensitivityAnalyzer = x; let a5: safety = x; let a6: content = x; let a7: window = x; let a8: navigator = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: SCSensitivityAnalyzer = x; var a1: SCSensitivityAnalysis = x; var a2: SCVideoStreamAnalyzer = x; var a3: SensitiveContentAnalysis = x; var a4: ContentSafetyManager = x; var a5: SafetyCenterManager = x; var a6: safety = x; var a7: content = x; var a8: sensitivecontentanalysis = x; var a9: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SCSensitivityAnalyzer = x; var a1: SCSensitivityAnalysis = x; var a2: SCVideoStreamAnalyzer = x; var a3: SensitiveContentAnalysis = x; var a4: ContentSafetyManager = x; var a5: SafetyCenterManager = x; var a6: safety = x; var a7: content = x; var a8: sensitivecontentanalysis = x; var a9: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: SCSensitivityAnalyzer = x; var a1: SCSensitivityAnalysis = x; var a2: SCVideoStreamAnalyzer = x; var a3: SensitiveContentAnalysis = x; var a4: ContentSafetyManager = x; var a5: SafetyCenterManager = x; var a6: safety = x; var a7: content = x; var a8: sensitivecontentanalysis = x; var a9: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SCSensitivityAnalyzer = x; var a1: SCSensitivityAnalysis = x; var a2: SCVideoStreamAnalyzer = x; var a3: SensitiveContentAnalysis = x; var a4: ContentSafetyManager = x; var a5: SafetyCenterManager = x; var a6: safety = x; var a7: content = x; var a8: sensitivecontentanalysis = x; var a9: foundation = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("SafetyCenterManager", "null", "SafetyCenterData", "null", "SafetyCenterEntry", "null", "SafetyCenterEntryGroup", "null", "SafetyCenterIssue", "null", "SafetyCenterStaticEntry", "null", "SafetyCenterStaticEntryGroup", "null", "SafetySourceData", "null", "SafetySourceStatus", "null", "SafetySourceIssue", "null", "SafetySourceErrorDetails", "null", "SafetyEvent", "null", "OnSafetyCenterDataChangedListener", "null", "ContentSafetyManager", "null", "ClassifiableContent", "null", "ContentClassificationResult", "null", "ContentClassificationCallback", "null", "LocusId", "null", "IconAction", "null", "ConfirmationDialogDetails", "null", "SeverityLevel", "null", "IssueCategory", "null", "RefreshReason", "null", "SafetyCenterConfig", "null", "SafetySource", "null", "SafetySourcesGroup", "null", "null", "null", "null", "null", "def", "true"),
            keywords("SafetyCenterManager a0 = null; SafetyCenterData a1 = null; SafetyCenterEntry a2 = null; SafetyCenterEntryGroup a3 = null; SafetyCenterIssue a4 = null; SafetyCenterStaticEntry a5 = null; SafetyCenterStaticEntryGroup a6 = null; SafetySourceData a7 = null; SafetySourceStatus a8 = null; SafetySourceIssue a9 = null; SafetySourceErrorDetails a10 = null; SafetyEvent a11 = null; OnSafetyCenterDataChangedListener a12 = null; ContentSafetyManager a13 = null; ClassifiableContent a14 = null; ContentClassificationResult a15 = null; ContentClassificationCallback a16 = null; LocusId a17 = null; IconAction a18 = null; ConfirmationDialogDetails a19 = null; SeverityLevel a20 = null; IssueCategory a21 = null; RefreshReason a22 = null; SafetyCenterConfig a23 = null; SafetySource a24 = null; SafetySourcesGroup a25 = null; safety a26 = null; content a27 = null; android a28 = null; androidx a29 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("SafetyCenterManager a0 = null; SafetyCenterData a1 = null; SafetyCenterEntry a2 = null; SafetyCenterEntryGroup a3 = null; SafetyCenterIssue a4 = null; SafetyCenterStaticEntry a5 = null; SafetyCenterStaticEntryGroup a6 = null; SafetySourceData a7 = null; SafetySourceStatus a8 = null; SafetySourceIssue a9 = null; SafetySourceErrorDetails a10 = null; SafetyEvent a11 = null; OnSafetyCenterDataChangedListener a12 = null; ContentSafetyManager a13 = null; ClassifiableContent a14 = null; ContentClassificationResult a15 = null; ContentClassificationCallback a16 = null; LocusId a17 = null; IconAction a18 = null; ConfirmationDialogDetails a19 = null; SeverityLevel a20 = null; IssueCategory a21 = null; RefreshReason a22 = null; SafetyCenterConfig a23 = null; SafetySource a24 = null; SafetySourcesGroup a25 = null; safety a26 = null; content a27 = null; android a28 = null; androidx a29 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("getSafetyCenterData", "null", "addOnSafetyCenterDataChangedListener", "null", "removeOnSafetyCenterDataChangedListener", "null", "onSafetyCenterDataChanged", "null", "refreshSafetySources", "null", "dismissSafetyCenterIssue", "null", "executeSafetyCenterIssueAction", "null", "setSafetySourceData", "null", "clearSafetySourceData", "null", "getSafetySourceData", "null", "reportSafetySourceError", "null", "isSafetyCenterEnabled", "null", "getSafetyCenterConfig", "null", "createContentRestrictedIntent", "null", "isContentSafetyEnabled", "null", "requestContentClassification", "null", "onContentClassification", "null", "getEntriesOrGroups", "null", "getStaticEntryGroups", "null", "getSafetySourceIds", "null", "getIssueCategory", "null", "getOnDismissPendingIntent", "null", "getIssueTypeId", "null", "getDeduplicationGroup", "null", "getCustomNotification", "null", "getConfirmationDialogDetails", "null", "isDismissible", "null", "shouldConfirmDismissal", "null", "getDismissalPendingIntent", "null", "willResolve", "null", "getSuccessMessage", "null", "isInFlight", "null", "getRefreshBroadcastId", "null", "getOriginatingPackageName", "null", "getLocusId", "null", "null", "null", "null", "null", "setSubtitle", "null", "setIssueCategory", "null", "setActions", "null", "addAction", "null", "setOnDismissPendingIntent", "null", "setIssueTypeId", "null", "setDeduplicationGroup", "null", "setCustomNotification", "null", "setSeverityLevel", "null", "setIconAction", "null", "setSeverityUnspecifiedIconType", "null", "getSeverityLevel", "null", "getIconAction", "null", "getSeverityUnspecifiedIconType", "null", "getErrorMessage", "null", "ACTION_SAFETY_CENTER_ENABLED_CHANGED", "null", "ACTION_REFRESH_SAFETY_SOURCES", "null", "EXTRA_REFRESH_SAFETY_SOURCES_BROADCAST_ID", "null", "EXTRA_SAFETY_SOURCE_ID", "null", "EXTRA_SAFETY_SOURCES_GROUP_ID", "null", "EXTRA_SAFETY_SOURCE_ISSUE_ID", "null", "EXTRA_SAFETY_SOURCE_ISSUE_ACTION_ID", "null", "REFRESH_REASON_PAGE_OPEN", "null", "REFRESH_REASON_RESCAN_BUTTON_CLICK", "null", "REFRESH_REASON_DEVICE_REBOOT", "null", "REFRESH_REASON_PERIODIC", "null", "REFRESH_REASON_OTHER", "null", "SAFETY_EVENT_TYPE_SOURCE_STATE_CHANGED", "null", "SAFETY_EVENT_TYPE_REFRESH_REQUESTED", "null", "SAFETY_EVENT_TYPE_DEVICE_REBOOTED", "null", "SAFETY_EVENT_TYPE_RESOLVING_ACTION_SUCCEEDED", "null", "SAFETY_EVENT_TYPE_RESOLVING_ACTION_FAILED", "null", "SEVERITY_LEVEL_UNSPECIFIED", "null", "SEVERITY_LEVEL_INFORMATION", "null", "SEVERITY_LEVEL_RECOMMENDATION", "null", "SEVERITY_LEVEL_CRITICAL_WARNING", "null", "ISSUE_CATEGORY_DEVICE", "null", "ISSUE_CATEGORY_ACCOUNT", "null", "ISSUE_CATEGORY_GENERAL", "null", "ACTION_SHOW_RESTRICTED_CONTENT_DETAILS", "null", "EXTRA_CONTENT_LOCUS_ID", "null", "ROLE_CONTENT_SAFETY", "null", "SAFETY_CENTER_SERVICE", "null", "CONTENT_RESTRICTION_SERVICE", "null", "MANAGE_SAFETY_CENTER", "null", "READ_SAFETY_CENTER_STATUS", "null", "SEND_SAFETY_CENTER_UPDATE", "null", "null", "null", "null", "null", "CONTENT_SENSITIVITY_AUTO", "null", "CONTENT_SENSITIVITY_SENSITIVE", "null", "CONTENT_SENSITIVITY_NOT_SENSITIVE", "null", "setContentSensitivity", "null", "getContentSensitivity", "null", "null", "null", "getTitle", "null", "getSummary", "null", "null", "null", "getStatus", "null", "null", "null", "setTitle", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("getSafetyCenterData a0 = null; addOnSafetyCenterDataChangedListener a1 = null; removeOnSafetyCenterDataChangedListener a2 = null; onSafetyCenterDataChanged a3 = null; refreshSafetySources a4 = null; dismissSafetyCenterIssue a5 = null; executeSafetyCenterIssueAction a6 = null; setSafetySourceData a7 = null; clearSafetySourceData a8 = null; getSafetySourceData a9 = null; reportSafetySourceError a10 = null; isSafetyCenterEnabled a11 = null; getSafetyCenterConfig a12 = null; createContentRestrictedIntent a13 = null; isContentSafetyEnabled a14 = null; requestContentClassification a15 = null; onContentClassification a16 = null; getEntriesOrGroups a17 = null; getStaticEntryGroups a18 = null; getSafetySourceIds a19 = null; getIssueCategory a20 = null; getOnDismissPendingIntent a21 = null; getIssueTypeId a22 = null; getDeduplicationGroup a23 = null; getCustomNotification a24 = null; getConfirmationDialogDetails a25 = null; isDismissible a26 = null; shouldConfirmDismissal a27 = null; getDismissalPendingIntent a28 = null; willResolve a29 = null; getSuccessMessage a30 = null; isInFlight a31 = null; getRefreshBroadcastId a32 = null; getOriginatingPackageName a33 = null; getLocusId a34 = null; setStatus a35 = null; addIssue a36 = null; setIssues a37 = null; setExtras a38 = null; setSubtitle a39 = null; setIssueCategory a40 = null; setActions a41 = null; addAction a42 = null; setOnDismissPendingIntent a43 = null; setIssueTypeId a44 = null; setDeduplicationGroup a45 = null; setCustomNotification a46 = null; setSeverityLevel a47 = null; setIconAction a48 = null; setSeverityUnspecifiedIconType a49 = null; getSeverityLevel a50 = null; getIconAction a51 = null; getSeverityUnspecifiedIconType a52 = null; getErrorMessage a53 = null; ACTION_SAFETY_CENTER_ENABLED_CHANGED a54 = null; ACTION_REFRESH_SAFETY_SOURCES a55 = null; EXTRA_REFRESH_SAFETY_SOURCES_BROADCAST_ID a56 = null; EXTRA_SAFETY_SOURCE_ID a57 = null; EXTRA_SAFETY_SOURCES_GROUP_ID a58 = null; EXTRA_SAFETY_SOURCE_ISSUE_ID a59 = null; EXTRA_SAFETY_SOURCE_ISSUE_ACTION_ID a60 = null; REFRESH_REASON_PAGE_OPEN a61 = null; REFRESH_REASON_RESCAN_BUTTON_CLICK a62 = null; REFRESH_REASON_DEVICE_REBOOT a63 = null; REFRESH_REASON_PERIODIC a64 = null; REFRESH_REASON_OTHER a65 = null; SAFETY_EVENT_TYPE_SOURCE_STATE_CHANGED a66 = null; SAFETY_EVENT_TYPE_REFRESH_REQUESTED a67 = null; SAFETY_EVENT_TYPE_DEVICE_REBOOTED a68 = null; SAFETY_EVENT_TYPE_RESOLVING_ACTION_SUCCEEDED a69 = null; SAFETY_EVENT_TYPE_RESOLVING_ACTION_FAILED a70 = null; SEVERITY_LEVEL_UNSPECIFIED a71 = null; SEVERITY_LEVEL_INFORMATION a72 = null; SEVERITY_LEVEL_RECOMMENDATION a73 = null; SEVERITY_LEVEL_CRITICAL_WARNING a74 = null; ISSUE_CATEGORY_DEVICE a75 = null; ISSUE_CATEGORY_ACCOUNT a76 = null; ISSUE_CATEGORY_GENERAL a77 = null; ACTION_SHOW_RESTRICTED_CONTENT_DETAILS a78 = null; EXTRA_CONTENT_LOCUS_ID a79 = null; ROLE_CONTENT_SAFETY a80 = null; SAFETY_CENTER_SERVICE a81 = null; CONTENT_RESTRICTION_SERVICE a82 = null; MANAGE_SAFETY_CENTER a83 = null; READ_SAFETY_CENTER_STATUS a84 = null; SEND_SAFETY_CENTER_UPDATE a85 = null; TYPE_ALLOWED a86 = null; TYPE_WARNING a87 = null; TYPE_BLOCKED a88 = null; TYPE_UNCLASSIFIED a89 = null; CONTENT_SENSITIVITY_AUTO a90 = null; CONTENT_SENSITIVITY_SENSITIVE a91 = null; CONTENT_SENSITIVITY_NOT_SENSITIVE a92 = null; setContentSensitivity a93 = null; getContentSensitivity a94 = null; safety a95 = null; content a96 = null; getTitle a97 = null; getSummary a98 = null; getId a99 = null; getType a100 = null; getStatus a101 = null; getIssues a102 = null; getExtras a103 = null; setTitle a104 = null; setSummary a105 = null; setEnabled a106 = null; getEnabled a107 = null; builder a108 = null; build a109 = null; create a110 = null; android a111 = null; androidx a112 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("getSafetyCenterData a0 = null; addOnSafetyCenterDataChangedListener a1 = null; removeOnSafetyCenterDataChangedListener a2 = null; onSafetyCenterDataChanged a3 = null; refreshSafetySources a4 = null; dismissSafetyCenterIssue a5 = null; executeSafetyCenterIssueAction a6 = null; setSafetySourceData a7 = null; clearSafetySourceData a8 = null; getSafetySourceData a9 = null; reportSafetySourceError a10 = null; isSafetyCenterEnabled a11 = null; getSafetyCenterConfig a12 = null; createContentRestrictedIntent a13 = null; isContentSafetyEnabled a14 = null; requestContentClassification a15 = null; onContentClassification a16 = null; getEntriesOrGroups a17 = null; getStaticEntryGroups a18 = null; getSafetySourceIds a19 = null; getIssueCategory a20 = null; getOnDismissPendingIntent a21 = null; getIssueTypeId a22 = null; getDeduplicationGroup a23 = null; getCustomNotification a24 = null; getConfirmationDialogDetails a25 = null; isDismissible a26 = null; shouldConfirmDismissal a27 = null; getDismissalPendingIntent a28 = null; willResolve a29 = null; getSuccessMessage a30 = null; isInFlight a31 = null; getRefreshBroadcastId a32 = null; getOriginatingPackageName a33 = null; getLocusId a34 = null; setStatus a35 = null; addIssue a36 = null; setIssues a37 = null; setExtras a38 = null; setSubtitle a39 = null; setIssueCategory a40 = null; setActions a41 = null; addAction a42 = null; setOnDismissPendingIntent a43 = null; setIssueTypeId a44 = null; setDeduplicationGroup a45 = null; setCustomNotification a46 = null; setSeverityLevel a47 = null; setIconAction a48 = null; setSeverityUnspecifiedIconType a49 = null; getSeverityLevel a50 = null; getIconAction a51 = null; getSeverityUnspecifiedIconType a52 = null; getErrorMessage a53 = null; ACTION_SAFETY_CENTER_ENABLED_CHANGED a54 = null; ACTION_REFRESH_SAFETY_SOURCES a55 = null; EXTRA_REFRESH_SAFETY_SOURCES_BROADCAST_ID a56 = null; EXTRA_SAFETY_SOURCE_ID a57 = null; EXTRA_SAFETY_SOURCES_GROUP_ID a58 = null; EXTRA_SAFETY_SOURCE_ISSUE_ID a59 = null; EXTRA_SAFETY_SOURCE_ISSUE_ACTION_ID a60 = null; REFRESH_REASON_PAGE_OPEN a61 = null; REFRESH_REASON_RESCAN_BUTTON_CLICK a62 = null; REFRESH_REASON_DEVICE_REBOOT a63 = null; REFRESH_REASON_PERIODIC a64 = null; REFRESH_REASON_OTHER a65 = null; SAFETY_EVENT_TYPE_SOURCE_STATE_CHANGED a66 = null; SAFETY_EVENT_TYPE_REFRESH_REQUESTED a67 = null; SAFETY_EVENT_TYPE_DEVICE_REBOOTED a68 = null; SAFETY_EVENT_TYPE_RESOLVING_ACTION_SUCCEEDED a69 = null; SAFETY_EVENT_TYPE_RESOLVING_ACTION_FAILED a70 = null; SEVERITY_LEVEL_UNSPECIFIED a71 = null; SEVERITY_LEVEL_INFORMATION a72 = null; SEVERITY_LEVEL_RECOMMENDATION a73 = null; SEVERITY_LEVEL_CRITICAL_WARNING a74 = null; ISSUE_CATEGORY_DEVICE a75 = null; ISSUE_CATEGORY_ACCOUNT a76 = null; ISSUE_CATEGORY_GENERAL a77 = null; ACTION_SHOW_RESTRICTED_CONTENT_DETAILS a78 = null; EXTRA_CONTENT_LOCUS_ID a79 = null; ROLE_CONTENT_SAFETY a80 = null; SAFETY_CENTER_SERVICE a81 = null; CONTENT_RESTRICTION_SERVICE a82 = null; MANAGE_SAFETY_CENTER a83 = null; READ_SAFETY_CENTER_STATUS a84 = null; SEND_SAFETY_CENTER_UPDATE a85 = null; TYPE_ALLOWED a86 = null; TYPE_WARNING a87 = null; TYPE_BLOCKED a88 = null; TYPE_UNCLASSIFIED a89 = null; CONTENT_SENSITIVITY_AUTO a90 = null; CONTENT_SENSITIVITY_SENSITIVE a91 = null; CONTENT_SENSITIVITY_NOT_SENSITIVE a92 = null; setContentSensitivity a93 = null; getContentSensitivity a94 = null; safety a95 = null; content a96 = null; getTitle a97 = null; getSummary a98 = null; getId a99 = null; getType a100 = null; getStatus a101 = null; getIssues a102 = null; getExtras a103 = null; setTitle a104 = null; setSummary a105 = null; setEnabled a106 = null; getEnabled a107 = null; builder a108 = null; build a109 = null; create a110 = null; android a111 = null; androidx a112 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SCSensitivityAnalyzer *a0 = nil; SCSensitivityAnalysis *a1 = nil; SCVideoStreamAnalyzer *a2 = nil; SafetyCenterManager *a3 = nil; ContentSafetyManager *a4 = nil; safety *a5 = nil; content *a6 = nil; sensitivecontentanalysis *a7 = nil; foundation *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SCSensitivityAnalyzer *a0 = nil; SCSensitivityAnalysis *a1 = nil; SCVideoStreamAnalyzer *a2 = nil; SafetyCenterManager *a3 = nil; ContentSafetyManager *a4 = nil; safety *a5 = nil; content *a6 = nil; sensitivecontentanalysis *a7 = nil; foundation *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("SCSensitivityAnalyzer *a0 = nil; SCSensitivityAnalysis *a1 = nil; SCVideoStreamAnalyzer *a2 = nil; SafetyCenterManager *a3 = nil; ContentSafetyManager *a4 = nil; safety *a5 = nil; content *a6 = nil; sensitivecontentanalysis *a7 = nil; foundation *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("SCSensitivityAnalyzer *a0 = nil; SCSensitivityAnalysis *a1 = nil; SCVideoStreamAnalyzer *a2 = nil; SafetyCenterManager *a3 = nil; ContentSafetyManager *a4 = nil; safety *a5 = nil; content *a6 = nil; sensitivecontentanalysis *a7 = nil; foundation *a8 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun safety388DartCsHtmlPythonConfirm() {
        // v0.1.388 safety audit: Dart SafetyCenterManager stays plain, C# ContentSafetyManager stays plain; HTML data-safety and safety dye as before, Python SafetyCenterManager stays plain.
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
            keywords("var a0: SafetyCenterManager = x; var a1: ContentSafetyManager = x; var a2: ClassifiableContent = x; var a3: SCSensitivityAnalyzer = x; var a4: SensitivityAnalysisResult = x; var a5: safety = x; var a6: content = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SafetyCenterManager = x; var a1: ContentSafetyManager = x; var a2: ClassifiableContent = x; var a3: SCSensitivityAnalyzer = x; var a4: SensitivityAnalysisResult = x; var a5: safety = x; var a6: content = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "var", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: SafetyCenterManager = x; var a1: ContentSafetyManager = x; var a2: ClassifiableContent = x; var a3: SCSensitivityAnalyzer = x; var a4: SensitivityAnalysisResult = x; var a5: safety = x; var a6: content = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: SafetyCenterManager = x; var a1: ContentSafetyManager = x; var a2: ClassifiableContent = x; var a3: SCSensitivityAnalyzer = x; var a4: SensitivityAnalysisResult = x; var a5: safety = x; var a6: content = x; var a7: flutter = x; var a8: dart = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("ContentSafetyManager a0 = null; SafetyCenterManager a1 = null; ClassifiableContent a2 = null; ContentClassificationResult a3 = null; SCSensitivityAnalyzer a4 = null; safety a5 = null; content a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ContentSafetyManager a0 = null; SafetyCenterManager a1 = null; ClassifiableContent a2 = null; ContentClassificationResult a3 = null; SCSensitivityAnalyzer a4 = null; safety a5 = null; content a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("ContentSafetyManager a0 = null; SafetyCenterManager a1 = null; ClassifiableContent a2 = null; ContentClassificationResult a3 = null; SCSensitivityAnalyzer a4 = null; safety a5 = null; content a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("ContentSafetyManager a0 = null; SafetyCenterManager a1 = null; ClassifiableContent a2 = null; ContentClassificationResult a3 = null; SCSensitivityAnalyzer a4 = null; safety a5 = null; content a6 = null; windows a7 = null; system a8 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-safety", "safety", "</div", "<script", "</script"),
            keywords("<div data-safety=\"app\" safety=\"x\"></div><script>const a = safety;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-safety=\"app\" safety=\"x\"></div><script>const a = safety;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-safety", "safety", "</div", "<script", "</script"),
            keywords("<div data-safety=\"app\" safety=\"x\"></div><script>const a = safety;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"app\"", "\"x\""),
            strings("<div data-safety=\"app\" safety=\"x\"></div><script>const a = safety;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = SafetyCenterManager\nb = ContentSafetyManager\nc = SCSensitivityAnalyzer\nd = safety\ne = content\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SafetyCenterManager\nb = ContentSafetyManager\nc = SCSensitivityAnalyzer\nd = safety\ne = content\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = SafetyCenterManager\nb = ContentSafetyManager\nc = SCSensitivityAnalyzer\nd = safety\ne = content\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SafetyCenterManager\nb = ContentSafetyManager\nc = SCSensitivityAnalyzer\nd = safety\ne = content\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: SafetyCenterManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SafetyCenterManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 388\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 388\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 388\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 388\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SafetyCenterManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SafetyCenterManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 388; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 388; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 388\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 388\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 388\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 388\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 388; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 388; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 388; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 388; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: SafetyCenterManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: SafetyCenterManager = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 388\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 388\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 388\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 388\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = SafetyCenterManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = SafetyCenterManager\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 388; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 388; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 388\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 388\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 388\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 388\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 388; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 388; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 388; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 388; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("SafetyManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SafetyManager true", SyntaxLanguage.PLAIN)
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
            keywords("SafetyManager true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("SafetyManager true", SyntaxLanguage.PLAIN)
        )
    }
}
