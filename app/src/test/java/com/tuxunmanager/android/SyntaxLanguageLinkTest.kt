package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageLinkTest: deep-link audit tests in
 * v0.1.332 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageLinkTest {

    @Test
    fun link332KotlinJavaJsSwift() {
        // v0.1.332 link audit: Kotlin DeepLink and AppLinks, Java DeepLink, JS Linking stays plain, Swift NSUserActivity and UniversalLink dye; AppDeepLink and Foundation stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "NavController", "val", "NavHostController", "val", "NavGraph", "val", "NavDestination", "val", "NavDeepLink", "val", "NavDeepLinkBuilder", "val", "NavDeepLinkRequest", "val", "NavOptions", "val", "NavOptionsBuilder", "val", "NavDirections", "val", "NavArgs", "val", "NavBackStackEntry", "val", "NavHostFragment", "val", "NavGraphBuilder", "val", "DeepLink", "val", "DeepLinks", "val", "DeepLinkEntry", "val", "DeepLinkHandler", "val", "DeepLinkMethodResult", "val", "DeepLinkParamType", "val", "DeepLinkDelegate", "val", "DeepLinkActivity", "val", "DeepLinkUri", "val", "DeepLinkConfig", "val", "DeepLinkHandlerResult", "val", "DeepLinkResult", "val", "DeepLinkManager", "val", "DeepLinkRequest", "val", "DeepLinkCallback", "val", "DeepLinkListener", "val", "DeepLinkParser", "val", "DeepLinkRouter", "val", "DeepLinkRegistry", "val", "DeepLinker", "val", "AppLink", "val", "AppLinks", "val", "AppLinkData", "val", "AppLinkResolver", "val", "AppLinkNavigation", "val", "AppLinksManager", "val", "UniversalLink", "val", "UniversalLinks", "val", "FirebaseDynamicLinks", "val", "DynamicLink", "val", "DynamicLinkParameters", "val", "DynamicLinkComponents", "val", "ShortDynamicLink", "val", "PendingDynamicLinkData", "val", "Branch", "val", "BranchUniversalObject", "val", "BranchLinkProperties", "val", "BranchEvent", "val", "AppsFlyerLib", "val", "Intent", "val", "IntentFilter", "val", "Uri", "val", "UriMatcher", "val", "CustomTabsIntent", "val", "val", "val", "val", "navigation", "val", "val", "true"),
            keywords("val a0: NavController = x; val a1: NavHostController = x; val a2: NavGraph = x; val a3: NavDestination = x; val a4: NavDeepLink = x; val a5: NavDeepLinkBuilder = x; val a6: NavDeepLinkRequest = x; val a7: NavOptions = x; val a8: NavOptionsBuilder = x; val a9: NavDirections = x; val a10: NavArgs = x; val a11: NavBackStackEntry = x; val a12: NavHostFragment = x; val a13: NavGraphBuilder = x; val a14: DeepLink = x; val a15: DeepLinks = x; val a16: DeepLinkEntry = x; val a17: DeepLinkHandler = x; val a18: DeepLinkMethodResult = x; val a19: DeepLinkParamType = x; val a20: DeepLinkDelegate = x; val a21: DeepLinkActivity = x; val a22: DeepLinkUri = x; val a23: DeepLinkConfig = x; val a24: DeepLinkHandlerResult = x; val a25: DeepLinkResult = x; val a26: DeepLinkManager = x; val a27: DeepLinkRequest = x; val a28: DeepLinkCallback = x; val a29: DeepLinkListener = x; val a30: DeepLinkParser = x; val a31: DeepLinkRouter = x; val a32: DeepLinkRegistry = x; val a33: DeepLinker = x; val a34: AppLink = x; val a35: AppLinks = x; val a36: AppLinkData = x; val a37: AppLinkResolver = x; val a38: AppLinkNavigation = x; val a39: AppLinksManager = x; val a40: UniversalLink = x; val a41: UniversalLinks = x; val a42: FirebaseDynamicLinks = x; val a43: DynamicLink = x; val a44: DynamicLinkParameters = x; val a45: DynamicLinkComponents = x; val a46: ShortDynamicLink = x; val a47: PendingDynamicLinkData = x; val a48: Branch = x; val a49: BranchUniversalObject = x; val a50: BranchLinkProperties = x; val a51: BranchEvent = x; val a52: AppsFlyerLib = x; val a53: Intent = x; val a54: IntentFilter = x; val a55: Uri = x; val a56: UriMatcher = x; val a57: CustomTabsIntent = x; val a58: AppDeepLink = x; val a59: android = x; val a60: androidx = x; val a61: navigation = x; val a62: deeplink = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: NavController = x; val a1: NavHostController = x; val a2: NavGraph = x; val a3: NavDestination = x; val a4: NavDeepLink = x; val a5: NavDeepLinkBuilder = x; val a6: NavDeepLinkRequest = x; val a7: NavOptions = x; val a8: NavOptionsBuilder = x; val a9: NavDirections = x; val a10: NavArgs = x; val a11: NavBackStackEntry = x; val a12: NavHostFragment = x; val a13: NavGraphBuilder = x; val a14: DeepLink = x; val a15: DeepLinks = x; val a16: DeepLinkEntry = x; val a17: DeepLinkHandler = x; val a18: DeepLinkMethodResult = x; val a19: DeepLinkParamType = x; val a20: DeepLinkDelegate = x; val a21: DeepLinkActivity = x; val a22: DeepLinkUri = x; val a23: DeepLinkConfig = x; val a24: DeepLinkHandlerResult = x; val a25: DeepLinkResult = x; val a26: DeepLinkManager = x; val a27: DeepLinkRequest = x; val a28: DeepLinkCallback = x; val a29: DeepLinkListener = x; val a30: DeepLinkParser = x; val a31: DeepLinkRouter = x; val a32: DeepLinkRegistry = x; val a33: DeepLinker = x; val a34: AppLink = x; val a35: AppLinks = x; val a36: AppLinkData = x; val a37: AppLinkResolver = x; val a38: AppLinkNavigation = x; val a39: AppLinksManager = x; val a40: UniversalLink = x; val a41: UniversalLinks = x; val a42: FirebaseDynamicLinks = x; val a43: DynamicLink = x; val a44: DynamicLinkParameters = x; val a45: DynamicLinkComponents = x; val a46: ShortDynamicLink = x; val a47: PendingDynamicLinkData = x; val a48: Branch = x; val a49: BranchUniversalObject = x; val a50: BranchLinkProperties = x; val a51: BranchEvent = x; val a52: AppsFlyerLib = x; val a53: Intent = x; val a54: IntentFilter = x; val a55: Uri = x; val a56: UriMatcher = x; val a57: CustomTabsIntent = x; val a58: AppDeepLink = x; val a59: android = x; val a60: androidx = x; val a61: navigation = x; val a62: deeplink = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "NavController", "val", "NavDeepLinkBuilder", "val", "val", "AppLinkData", "val", "true"),
            keywords("val a: NavController = f; val b: NavDeepLinkBuilder = s; val c: AppDeepLink = v; val d: AppLinkData = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: NavController = f; val b: NavDeepLinkBuilder = s; val c: AppDeepLink = v; val d: AppLinkData = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("NavController", "null", "NavHostController", "null", "NavGraph", "null", "NavDestination", "null", "NavDeepLink", "null", "NavDeepLinkBuilder", "null", "NavDeepLinkRequest", "null", "NavOptions", "null", "NavOptionsBuilder", "null", "NavDirections", "null", "NavArgs", "null", "NavBackStackEntry", "null", "NavHostFragment", "null", "NavGraphBuilder", "null", "DeepLink", "null", "DeepLinks", "null", "DeepLinkEntry", "null", "DeepLinkHandler", "null", "DeepLinkMethodResult", "null", "DeepLinkParamType", "null", "DeepLinkDelegate", "null", "DeepLinkActivity", "null", "DeepLinkUri", "null", "DeepLinkConfig", "null", "DeepLinkHandlerResult", "null", "DeepLinkResult", "null", "DeepLinkManager", "null", "DeepLinkRequest", "null", "DeepLinkCallback", "null", "DeepLinkListener", "null", "DeepLinkParser", "null", "DeepLinkRouter", "null", "DeepLinkRegistry", "null", "DeepLinker", "null", "AppLink", "null", "AppLinks", "null", "AppLinkData", "null", "AppLinkResolver", "null", "AppLinkNavigation", "null", "AppLinksManager", "null", "UniversalLink", "null", "UniversalLinks", "null", "FirebaseDynamicLinks", "null", "DynamicLink", "null", "DynamicLinkParameters", "null", "DynamicLinkComponents", "null", "ShortDynamicLink", "null", "PendingDynamicLinkData", "null", "Branch", "null", "BranchUniversalObject", "null", "BranchLinkProperties", "null", "BranchEvent", "null", "AppsFlyerLib", "null", "Intent", "null", "IntentFilter", "null", "Uri", "null", "UriMatcher", "null", "CustomTabsIntent", "null", "null", "null", "null", "navigation", "null", "null", "null", "boolean", "true"),
            keywords("NavController a0 = null; NavHostController a1 = null; NavGraph a2 = null; NavDestination a3 = null; NavDeepLink a4 = null; NavDeepLinkBuilder a5 = null; NavDeepLinkRequest a6 = null; NavOptions a7 = null; NavOptionsBuilder a8 = null; NavDirections a9 = null; NavArgs a10 = null; NavBackStackEntry a11 = null; NavHostFragment a12 = null; NavGraphBuilder a13 = null; DeepLink a14 = null; DeepLinks a15 = null; DeepLinkEntry a16 = null; DeepLinkHandler a17 = null; DeepLinkMethodResult a18 = null; DeepLinkParamType a19 = null; DeepLinkDelegate a20 = null; DeepLinkActivity a21 = null; DeepLinkUri a22 = null; DeepLinkConfig a23 = null; DeepLinkHandlerResult a24 = null; DeepLinkResult a25 = null; DeepLinkManager a26 = null; DeepLinkRequest a27 = null; DeepLinkCallback a28 = null; DeepLinkListener a29 = null; DeepLinkParser a30 = null; DeepLinkRouter a31 = null; DeepLinkRegistry a32 = null; DeepLinker a33 = null; AppLink a34 = null; AppLinks a35 = null; AppLinkData a36 = null; AppLinkResolver a37 = null; AppLinkNavigation a38 = null; AppLinksManager a39 = null; UniversalLink a40 = null; UniversalLinks a41 = null; FirebaseDynamicLinks a42 = null; DynamicLink a43 = null; DynamicLinkParameters a44 = null; DynamicLinkComponents a45 = null; ShortDynamicLink a46 = null; PendingDynamicLinkData a47 = null; Branch a48 = null; BranchUniversalObject a49 = null; BranchLinkProperties a50 = null; BranchEvent a51 = null; AppsFlyerLib a52 = null; Intent a53 = null; IntentFilter a54 = null; Uri a55 = null; UriMatcher a56 = null; CustomTabsIntent a57 = null; AppDeepLink a58 = null; android a59 = null; androidx a60 = null; navigation a61 = null; deeplink a62 = null; applink a63 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("NavController a0 = null; NavHostController a1 = null; NavGraph a2 = null; NavDestination a3 = null; NavDeepLink a4 = null; NavDeepLinkBuilder a5 = null; NavDeepLinkRequest a6 = null; NavOptions a7 = null; NavOptionsBuilder a8 = null; NavDirections a9 = null; NavArgs a10 = null; NavBackStackEntry a11 = null; NavHostFragment a12 = null; NavGraphBuilder a13 = null; DeepLink a14 = null; DeepLinks a15 = null; DeepLinkEntry a16 = null; DeepLinkHandler a17 = null; DeepLinkMethodResult a18 = null; DeepLinkParamType a19 = null; DeepLinkDelegate a20 = null; DeepLinkActivity a21 = null; DeepLinkUri a22 = null; DeepLinkConfig a23 = null; DeepLinkHandlerResult a24 = null; DeepLinkResult a25 = null; DeepLinkManager a26 = null; DeepLinkRequest a27 = null; DeepLinkCallback a28 = null; DeepLinkListener a29 = null; DeepLinkParser a30 = null; DeepLinkRouter a31 = null; DeepLinkRegistry a32 = null; DeepLinker a33 = null; AppLink a34 = null; AppLinks a35 = null; AppLinkData a36 = null; AppLinkResolver a37 = null; AppLinkNavigation a38 = null; AppLinksManager a39 = null; UniversalLink a40 = null; UniversalLinks a41 = null; FirebaseDynamicLinks a42 = null; DynamicLink a43 = null; DynamicLinkParameters a44 = null; DynamicLinkComponents a45 = null; ShortDynamicLink a46 = null; PendingDynamicLinkData a47 = null; Branch a48 = null; BranchUniversalObject a49 = null; BranchLinkProperties a50 = null; BranchEvent a51 = null; AppsFlyerLib a52 = null; Intent a53 = null; IntentFilter a54 = null; Uri a55 = null; UriMatcher a56 = null; CustomTabsIntent a57 = null; AppDeepLink a58 = null; android a59 = null; androidx a60 = null; navigation a61 = null; deeplink a62 = null; applink a63 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("NavDeepLinkBuilder", "null", "AppLinkData", "null", "boolean", "true"),
            keywords("NavDeepLinkBuilder a = null; AppLinkData b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("NavDeepLinkBuilder a = null; AppLinkData b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "const", "const", "const", "const", "const", "const", "navigator", "const", "const", "const", "const", "const", "const", "true"),
            keywords("const a0 = Linking; const a1 = DeepLink; const a2 = AppLink; const a3 = UniversalLink; const a4 = DeepLinkHandler; const a5 = AppLinks; const a6 = navigator; const a7 = AppDeepLink; const a8 = linking; const a9 = deeplink; const a10 = applink; const a11 = universalLink; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = Linking; const a1 = DeepLink; const a2 = AppLink; const a3 = UniversalLink; const a4 = DeepLinkHandler; const a5 = AppLinks; const a6 = navigator; const a7 = AppDeepLink; const a8 = linking; const a9 = deeplink; const a10 = applink; const a11 = universalLink; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "navigator", "const", "true"),
            keywords("const a = Linking; const n = DeepLink; const e = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a = Linking; const n = DeepLink; const e = navigator; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "let", "let", "let", "let", "navigator", "let", "let", "let", "let", "let", "const", "boolean", "true"),
            keywords("let a0: Linking = x; let a1: DeepLink = x; let a2: AppLink = x; let a3: UniversalLink = x; let a4: DeepLinkHandler = x; let a5: AppLinks = x; let a6: navigator = x; let a7: AppDeepLink = x; let a8: linking = x; let a9: deeplink = x; let a10: applink = x; let a11: universalLink = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: Linking = x; let a1: DeepLink = x; let a2: AppLink = x; let a3: UniversalLink = x; let a4: DeepLinkHandler = x; let a5: AppLinks = x; let a6: navigator = x; let a7: AppDeepLink = x; let a8: linking = x; let a9: deeplink = x; let a10: applink = x; let a11: universalLink = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "const", "true"),
            keywords("let a: DeepLink = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: DeepLink = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "NSUserActivity", "var", "NSURL", "var", "URL", "var", "URLComponents", "var", "UIApplication", "var", "UIApplicationDelegate", "var", "UIScene", "var", "UISceneSession", "var", "UISceneConnectionOptions", "var", "UIOpenURLContext", "var", "UIWindowScene", "var", "UIWindowSceneDelegate", "var", "UISceneDelegate", "var", "CSSearchableItem", "var", "CSSearchableItemAttributeSet", "var", "INInteraction", "var", "INIntent", "var", "LPLinkMetadata", "var", "LPLinkView", "var", "UniversalLink", "var", "UniversalLinks", "var", "DeepLink", "var", "DeepLinks", "var", "DeepLinkHandler", "var", "DeepLinkManager", "var", "DeepLinkRouter", "var", "DeepLinkParser", "var", "DeepLinkConfig", "var", "DeepLinkEntry", "var", "DeepLinkResult", "var", "DeepLinkCallback", "var", "DeepLinkListener", "var", "DeepLinkDelegate", "var", "DeepLinkRequest", "var", "AppLink", "var", "AppLinks", "var", "DynamicLinks", "var", "DynamicLink", "var", "DynamicLinkComponents", "var", "DynamicLinkParameters", "var", "DynamicLinkOptions", "var", "DynamicLinkSocialMetaTagParameters", "var", "DynamicLinkIOSParameters", "var", "DynamicLinkAndroidParameters", "var", "DynamicLinkNavigationInfoParameters", "var", "DynamicLinkGoogleAnalyticsParameters", "var", "DynamicLinkITunesConnectAnalyticsParameters", "var", "ShortDynamicLink", "var", "PendingDynamicLinkData", "var", "Branch", "var", "BranchUniversalObject", "var", "BranchLinkProperties", "var", "BranchEvent", "var", "BranchSession", "var", "AppsFlyerLib", "var", "DeepLinkStatus", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: NSUserActivity = x; var a1: NSURL = x; var a2: URL = x; var a3: URLComponents = x; var a4: UIApplication = x; var a5: UIApplicationDelegate = x; var a6: UIScene = x; var a7: UISceneSession = x; var a8: UISceneConnectionOptions = x; var a9: UIOpenURLContext = x; var a10: UIWindowScene = x; var a11: UIWindowSceneDelegate = x; var a12: UISceneDelegate = x; var a13: CSSearchableItem = x; var a14: CSSearchableItemAttributeSet = x; var a15: INInteraction = x; var a16: INIntent = x; var a17: LPLinkMetadata = x; var a18: LPLinkView = x; var a19: UniversalLink = x; var a20: UniversalLinks = x; var a21: DeepLink = x; var a22: DeepLinks = x; var a23: DeepLinkHandler = x; var a24: DeepLinkManager = x; var a25: DeepLinkRouter = x; var a26: DeepLinkParser = x; var a27: DeepLinkConfig = x; var a28: DeepLinkEntry = x; var a29: DeepLinkResult = x; var a30: DeepLinkCallback = x; var a31: DeepLinkListener = x; var a32: DeepLinkDelegate = x; var a33: DeepLinkRequest = x; var a34: AppLink = x; var a35: AppLinks = x; var a36: DynamicLinks = x; var a37: DynamicLink = x; var a38: DynamicLinkComponents = x; var a39: DynamicLinkParameters = x; var a40: DynamicLinkOptions = x; var a41: DynamicLinkSocialMetaTagParameters = x; var a42: DynamicLinkIOSParameters = x; var a43: DynamicLinkAndroidParameters = x; var a44: DynamicLinkNavigationInfoParameters = x; var a45: DynamicLinkGoogleAnalyticsParameters = x; var a46: DynamicLinkITunesConnectAnalyticsParameters = x; var a47: ShortDynamicLink = x; var a48: PendingDynamicLinkData = x; var a49: Branch = x; var a50: BranchUniversalObject = x; var a51: BranchLinkProperties = x; var a52: BranchEvent = x; var a53: BranchSession = x; var a54: AppsFlyerLib = x; var a55: DeepLinkStatus = x; var a56: AppDeepLink = x; var a57: Foundation = x; var a58: UIKit = x; var a59: CoreSpotlight = x; var a60: deeplink = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: NSUserActivity = x; var a1: NSURL = x; var a2: URL = x; var a3: URLComponents = x; var a4: UIApplication = x; var a5: UIApplicationDelegate = x; var a6: UIScene = x; var a7: UISceneSession = x; var a8: UISceneConnectionOptions = x; var a9: UIOpenURLContext = x; var a10: UIWindowScene = x; var a11: UIWindowSceneDelegate = x; var a12: UISceneDelegate = x; var a13: CSSearchableItem = x; var a14: CSSearchableItemAttributeSet = x; var a15: INInteraction = x; var a16: INIntent = x; var a17: LPLinkMetadata = x; var a18: LPLinkView = x; var a19: UniversalLink = x; var a20: UniversalLinks = x; var a21: DeepLink = x; var a22: DeepLinks = x; var a23: DeepLinkHandler = x; var a24: DeepLinkManager = x; var a25: DeepLinkRouter = x; var a26: DeepLinkParser = x; var a27: DeepLinkConfig = x; var a28: DeepLinkEntry = x; var a29: DeepLinkResult = x; var a30: DeepLinkCallback = x; var a31: DeepLinkListener = x; var a32: DeepLinkDelegate = x; var a33: DeepLinkRequest = x; var a34: AppLink = x; var a35: AppLinks = x; var a36: DynamicLinks = x; var a37: DynamicLink = x; var a38: DynamicLinkComponents = x; var a39: DynamicLinkParameters = x; var a40: DynamicLinkOptions = x; var a41: DynamicLinkSocialMetaTagParameters = x; var a42: DynamicLinkIOSParameters = x; var a43: DynamicLinkAndroidParameters = x; var a44: DynamicLinkNavigationInfoParameters = x; var a45: DynamicLinkGoogleAnalyticsParameters = x; var a46: DynamicLinkITunesConnectAnalyticsParameters = x; var a47: ShortDynamicLink = x; var a48: PendingDynamicLinkData = x; var a49: Branch = x; var a50: BranchUniversalObject = x; var a51: BranchLinkProperties = x; var a52: BranchEvent = x; var a53: BranchSession = x; var a54: AppsFlyerLib = x; var a55: DeepLinkStatus = x; var a56: AppDeepLink = x; var a57: Foundation = x; var a58: UIKit = x; var a59: CoreSpotlight = x; var a60: deeplink = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "NSUserActivity", "var", "UniversalLink", "var", "var", "DeepLink", "let", "true"),
            keywords("var a: NSUserActivity = c; var b: UniversalLink = m; var c: Foundation = k; var d: DeepLink = q; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: NSUserActivity = c; var b: UniversalLink = m; var c: Foundation = k; var d: DeepLink = q; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun link332DartScalaCsGroovy() {
        // v0.1.332 link audit: Dart AppLinks and DeepLink, Scala DeepLink, C# AppLinkEntry and AppLinks, Groovy DeepLink dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "AppLinks", "var", "AppLink", "var", "DeepLink", "var", "DeepLinks", "var", "DeepLinkHandler", "var", "DeepLinkManager", "var", "DeepLinkRouter", "var", "DeepLinkParser", "var", "DeepLinkConfig", "var", "DeepLinkEntry", "var", "DeepLinkResult", "var", "DeepLinkCallback", "var", "DeepLinkListener", "var", "DeepLinkDelegate", "var", "DeepLinkRequest", "var", "UniversalLink", "var", "UniversalLinks", "var", "FirebaseDynamicLinks", "var", "PendingDynamicLinkData", "var", "DynamicLinkParameters", "var", "ShortDynamicLink", "var", "DynamicLink", "var", "Branch", "var", "BranchUniversalObject", "var", "BranchLinkProperties", "var", "AppsFlyer", "var", "AppsFlyerOptions", "var", "OneLink", "var", "GoRouter", "var", "GoRoute", "var", "GoRouterState", "var", "ShellRoute", "var", "StatefulShellRoute", "var", "RouteInformation", "var", "RouteInformationParser", "var", "RouterDelegate", "var", "Uri", "var", "AppLinksPlatform", "var", "MethodChannelAppLinks", "var", "UniLinks", "var", "Link", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: AppLinks = x; var a1: AppLink = x; var a2: DeepLink = x; var a3: DeepLinks = x; var a4: DeepLinkHandler = x; var a5: DeepLinkManager = x; var a6: DeepLinkRouter = x; var a7: DeepLinkParser = x; var a8: DeepLinkConfig = x; var a9: DeepLinkEntry = x; var a10: DeepLinkResult = x; var a11: DeepLinkCallback = x; var a12: DeepLinkListener = x; var a13: DeepLinkDelegate = x; var a14: DeepLinkRequest = x; var a15: UniversalLink = x; var a16: UniversalLinks = x; var a17: FirebaseDynamicLinks = x; var a18: PendingDynamicLinkData = x; var a19: DynamicLinkParameters = x; var a20: ShortDynamicLink = x; var a21: DynamicLink = x; var a22: Branch = x; var a23: BranchUniversalObject = x; var a24: BranchLinkProperties = x; var a25: AppsFlyer = x; var a26: AppsFlyerOptions = x; var a27: OneLink = x; var a28: GoRouter = x; var a29: GoRoute = x; var a30: GoRouterState = x; var a31: ShellRoute = x; var a32: StatefulShellRoute = x; var a33: RouteInformation = x; var a34: RouteInformationParser = x; var a35: RouterDelegate = x; var a36: Uri = x; var a37: AppLinksPlatform = x; var a38: MethodChannelAppLinks = x; var a39: UniLinks = x; var a40: Link = x; var a41: AppDeepLink = x; var a42: app_links = x; var a43: uni_links = x; var a44: go_router = x; var a45: deeplink = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AppLinks = x; var a1: AppLink = x; var a2: DeepLink = x; var a3: DeepLinks = x; var a4: DeepLinkHandler = x; var a5: DeepLinkManager = x; var a6: DeepLinkRouter = x; var a7: DeepLinkParser = x; var a8: DeepLinkConfig = x; var a9: DeepLinkEntry = x; var a10: DeepLinkResult = x; var a11: DeepLinkCallback = x; var a12: DeepLinkListener = x; var a13: DeepLinkDelegate = x; var a14: DeepLinkRequest = x; var a15: UniversalLink = x; var a16: UniversalLinks = x; var a17: FirebaseDynamicLinks = x; var a18: PendingDynamicLinkData = x; var a19: DynamicLinkParameters = x; var a20: ShortDynamicLink = x; var a21: DynamicLink = x; var a22: Branch = x; var a23: BranchUniversalObject = x; var a24: BranchLinkProperties = x; var a25: AppsFlyer = x; var a26: AppsFlyerOptions = x; var a27: OneLink = x; var a28: GoRouter = x; var a29: GoRoute = x; var a30: GoRouterState = x; var a31: ShellRoute = x; var a32: StatefulShellRoute = x; var a33: RouteInformation = x; var a34: RouteInformationParser = x; var a35: RouterDelegate = x; var a36: Uri = x; var a37: AppLinksPlatform = x; var a38: MethodChannelAppLinks = x; var a39: UniLinks = x; var a40: Link = x; var a41: AppDeepLink = x; var a42: app_links = x; var a43: uni_links = x; var a44: go_router = x; var a45: deeplink = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "AppLinks", "var", "DeepLink", "var", "var", "true"),
            keywords("var a: AppLinks = f; var b: DeepLink = c; var c: AppDeepLink = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: AppLinks = f; var b: DeepLink = c; var c: AppDeepLink = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "NavController", "null", "val", "NavHostController", "null", "val", "NavGraph", "null", "val", "NavDestination", "null", "val", "NavDeepLink", "null", "val", "NavDeepLinkBuilder", "null", "val", "NavDeepLinkRequest", "null", "val", "NavOptions", "null", "val", "NavOptionsBuilder", "null", "val", "NavDirections", "null", "val", "NavArgs", "null", "val", "NavBackStackEntry", "null", "val", "NavHostFragment", "null", "val", "NavGraphBuilder", "null", "val", "DeepLink", "null", "val", "DeepLinks", "null", "val", "DeepLinkEntry", "null", "val", "DeepLinkHandler", "null", "val", "DeepLinkMethodResult", "null", "val", "DeepLinkParamType", "null", "val", "DeepLinkDelegate", "null", "val", "DeepLinkActivity", "null", "val", "DeepLinkUri", "null", "val", "DeepLinkConfig", "null", "val", "DeepLinkHandlerResult", "null", "val", "DeepLinkResult", "null", "val", "DeepLinkManager", "null", "val", "DeepLinkRequest", "null", "val", "DeepLinkCallback", "null", "val", "DeepLinkListener", "null", "val", "DeepLinkParser", "null", "val", "DeepLinkRouter", "null", "val", "DeepLinkRegistry", "null", "val", "DeepLinker", "null", "val", "AppLink", "null", "val", "AppLinks", "null", "val", "AppLinkData", "null", "val", "AppLinkResolver", "null", "val", "AppLinkNavigation", "null", "val", "AppLinksManager", "null", "val", "UniversalLink", "null", "val", "UniversalLinks", "null", "val", "FirebaseDynamicLinks", "null", "val", "DynamicLink", "null", "val", "DynamicLinkParameters", "null", "val", "DynamicLinkComponents", "null", "val", "ShortDynamicLink", "null", "val", "PendingDynamicLinkData", "null", "val", "Branch", "null", "val", "BranchUniversalObject", "null", "val", "BranchLinkProperties", "null", "val", "BranchEvent", "null", "val", "AppsFlyerLib", "null", "val", "Intent", "null", "val", "IntentFilter", "null", "val", "Uri", "null", "val", "UriMatcher", "null", "val", "CustomTabsIntent", "null", "val", "null", "val", "null", "val", "null", "val", "navigation", "null", "val", "null", "val", "true"),
            keywords("val a0: NavController = null; val a1: NavHostController = null; val a2: NavGraph = null; val a3: NavDestination = null; val a4: NavDeepLink = null; val a5: NavDeepLinkBuilder = null; val a6: NavDeepLinkRequest = null; val a7: NavOptions = null; val a8: NavOptionsBuilder = null; val a9: NavDirections = null; val a10: NavArgs = null; val a11: NavBackStackEntry = null; val a12: NavHostFragment = null; val a13: NavGraphBuilder = null; val a14: DeepLink = null; val a15: DeepLinks = null; val a16: DeepLinkEntry = null; val a17: DeepLinkHandler = null; val a18: DeepLinkMethodResult = null; val a19: DeepLinkParamType = null; val a20: DeepLinkDelegate = null; val a21: DeepLinkActivity = null; val a22: DeepLinkUri = null; val a23: DeepLinkConfig = null; val a24: DeepLinkHandlerResult = null; val a25: DeepLinkResult = null; val a26: DeepLinkManager = null; val a27: DeepLinkRequest = null; val a28: DeepLinkCallback = null; val a29: DeepLinkListener = null; val a30: DeepLinkParser = null; val a31: DeepLinkRouter = null; val a32: DeepLinkRegistry = null; val a33: DeepLinker = null; val a34: AppLink = null; val a35: AppLinks = null; val a36: AppLinkData = null; val a37: AppLinkResolver = null; val a38: AppLinkNavigation = null; val a39: AppLinksManager = null; val a40: UniversalLink = null; val a41: UniversalLinks = null; val a42: FirebaseDynamicLinks = null; val a43: DynamicLink = null; val a44: DynamicLinkParameters = null; val a45: DynamicLinkComponents = null; val a46: ShortDynamicLink = null; val a47: PendingDynamicLinkData = null; val a48: Branch = null; val a49: BranchUniversalObject = null; val a50: BranchLinkProperties = null; val a51: BranchEvent = null; val a52: AppsFlyerLib = null; val a53: Intent = null; val a54: IntentFilter = null; val a55: Uri = null; val a56: UriMatcher = null; val a57: CustomTabsIntent = null; val a58: AppDeepLink = null; val a59: android = null; val a60: androidx = null; val a61: navigation = null; val a62: deeplink = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: NavController = null; val a1: NavHostController = null; val a2: NavGraph = null; val a3: NavDestination = null; val a4: NavDeepLink = null; val a5: NavDeepLinkBuilder = null; val a6: NavDeepLinkRequest = null; val a7: NavOptions = null; val a8: NavOptionsBuilder = null; val a9: NavDirections = null; val a10: NavArgs = null; val a11: NavBackStackEntry = null; val a12: NavHostFragment = null; val a13: NavGraphBuilder = null; val a14: DeepLink = null; val a15: DeepLinks = null; val a16: DeepLinkEntry = null; val a17: DeepLinkHandler = null; val a18: DeepLinkMethodResult = null; val a19: DeepLinkParamType = null; val a20: DeepLinkDelegate = null; val a21: DeepLinkActivity = null; val a22: DeepLinkUri = null; val a23: DeepLinkConfig = null; val a24: DeepLinkHandlerResult = null; val a25: DeepLinkResult = null; val a26: DeepLinkManager = null; val a27: DeepLinkRequest = null; val a28: DeepLinkCallback = null; val a29: DeepLinkListener = null; val a30: DeepLinkParser = null; val a31: DeepLinkRouter = null; val a32: DeepLinkRegistry = null; val a33: DeepLinker = null; val a34: AppLink = null; val a35: AppLinks = null; val a36: AppLinkData = null; val a37: AppLinkResolver = null; val a38: AppLinkNavigation = null; val a39: AppLinksManager = null; val a40: UniversalLink = null; val a41: UniversalLinks = null; val a42: FirebaseDynamicLinks = null; val a43: DynamicLink = null; val a44: DynamicLinkParameters = null; val a45: DynamicLinkComponents = null; val a46: ShortDynamicLink = null; val a47: PendingDynamicLinkData = null; val a48: Branch = null; val a49: BranchUniversalObject = null; val a50: BranchLinkProperties = null; val a51: BranchEvent = null; val a52: AppsFlyerLib = null; val a53: Intent = null; val a54: IntentFilter = null; val a55: Uri = null; val a56: UriMatcher = null; val a57: CustomTabsIntent = null; val a58: AppDeepLink = null; val a59: android = null; val a60: androidx = null; val a61: navigation = null; val a62: deeplink = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "NavDeepLinkBuilder", "null", "val", "AppLinkData", "null", "val", "true"),
            keywords("val a: NavDeepLinkBuilder = null; val b: AppLinkData = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: NavDeepLinkBuilder = null; val b: AppLinkData = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("AppLinkEntry", "null", "AppLinks", "null", "IAppLinks", "null", "AppLink", "null", "DeepLink", "null", "DeepLinks", "null", "DeepLinkHandler", "null", "DeepLinkManager", "null", "DeepLinkRouter", "null", "DeepLinkParser", "null", "DeepLinkConfig", "null", "DeepLinkEntry", "null", "DeepLinkResult", "null", "DeepLinkCallback", "null", "DeepLinkListener", "null", "DeepLinkDelegate", "null", "DeepLinkRequest", "null", "UniversalLink", "null", "UniversalLinks", "null", "FirebaseDynamicLinks", "null", "DynamicLink", "null", "DynamicLinkParameters", "null", "ShortDynamicLink", "null", "PendingDynamicLinkData", "null", "Branch", "null", "BranchUniversalObject", "null", "BranchLinkProperties", "null", "AppsFlyerLib", "null", "NavDeepLink", "null", "NavDeepLinkBuilder", "null", "NavDeepLinkRequest", "null", "NSUserActivity", "null", "UIOpenURLContext", "null", "UISceneConnectionOptions", "null", "Intent", "null", "Uri", "null", "ProtocolActivatedEventArgs", "null", "IProtocolActivatedEventArgs", "null", "LaunchActivatedEventArgs", "null", "Link", "null", "Hyperlink", "null", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("AppLinkEntry a0 = null; AppLinks a1 = null; IAppLinks a2 = null; AppLink a3 = null; DeepLink a4 = null; DeepLinks a5 = null; DeepLinkHandler a6 = null; DeepLinkManager a7 = null; DeepLinkRouter a8 = null; DeepLinkParser a9 = null; DeepLinkConfig a10 = null; DeepLinkEntry a11 = null; DeepLinkResult a12 = null; DeepLinkCallback a13 = null; DeepLinkListener a14 = null; DeepLinkDelegate a15 = null; DeepLinkRequest a16 = null; UniversalLink a17 = null; UniversalLinks a18 = null; FirebaseDynamicLinks a19 = null; DynamicLink a20 = null; DynamicLinkParameters a21 = null; ShortDynamicLink a22 = null; PendingDynamicLinkData a23 = null; Branch a24 = null; BranchUniversalObject a25 = null; BranchLinkProperties a26 = null; AppsFlyerLib a27 = null; NavDeepLink a28 = null; NavDeepLinkBuilder a29 = null; NavDeepLinkRequest a30 = null; NSUserActivity a31 = null; UIOpenURLContext a32 = null; UISceneConnectionOptions a33 = null; Intent a34 = null; Uri a35 = null; ProtocolActivatedEventArgs a36 = null; IProtocolActivatedEventArgs a37 = null; LaunchActivatedEventArgs a38 = null; Link a39 = null; Hyperlink a40 = null; AppDeepLink a41 = null; Microsoft a42 = null; Maui a43 = null; Essentials a44 = null; deeplink a45 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("AppLinkEntry a0 = null; AppLinks a1 = null; IAppLinks a2 = null; AppLink a3 = null; DeepLink a4 = null; DeepLinks a5 = null; DeepLinkHandler a6 = null; DeepLinkManager a7 = null; DeepLinkRouter a8 = null; DeepLinkParser a9 = null; DeepLinkConfig a10 = null; DeepLinkEntry a11 = null; DeepLinkResult a12 = null; DeepLinkCallback a13 = null; DeepLinkListener a14 = null; DeepLinkDelegate a15 = null; DeepLinkRequest a16 = null; UniversalLink a17 = null; UniversalLinks a18 = null; FirebaseDynamicLinks a19 = null; DynamicLink a20 = null; DynamicLinkParameters a21 = null; ShortDynamicLink a22 = null; PendingDynamicLinkData a23 = null; Branch a24 = null; BranchUniversalObject a25 = null; BranchLinkProperties a26 = null; AppsFlyerLib a27 = null; NavDeepLink a28 = null; NavDeepLinkBuilder a29 = null; NavDeepLinkRequest a30 = null; NSUserActivity a31 = null; UIOpenURLContext a32 = null; UISceneConnectionOptions a33 = null; Intent a34 = null; Uri a35 = null; ProtocolActivatedEventArgs a36 = null; IProtocolActivatedEventArgs a37 = null; LaunchActivatedEventArgs a38 = null; Link a39 = null; Hyperlink a40 = null; AppDeepLink a41 = null; Microsoft a42 = null; Maui a43 = null; Essentials a44 = null; deeplink a45 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("AppLinkEntry", "null", "AppLinks", "null", "bool", "true"),
            keywords("AppLinkEntry a = null; AppLinks b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("AppLinkEntry a = null; AppLinks b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("NavController", "null", "NavHostController", "null", "NavGraph", "null", "NavDestination", "null", "NavDeepLink", "null", "NavDeepLinkBuilder", "null", "NavDeepLinkRequest", "null", "NavOptions", "null", "NavOptionsBuilder", "null", "NavDirections", "null", "NavArgs", "null", "NavBackStackEntry", "null", "NavHostFragment", "null", "NavGraphBuilder", "null", "DeepLink", "null", "DeepLinks", "null", "DeepLinkEntry", "null", "DeepLinkHandler", "null", "DeepLinkMethodResult", "null", "DeepLinkParamType", "null", "DeepLinkDelegate", "null", "DeepLinkActivity", "null", "DeepLinkUri", "null", "DeepLinkConfig", "null", "DeepLinkHandlerResult", "null", "DeepLinkResult", "null", "DeepLinkManager", "null", "DeepLinkRequest", "null", "DeepLinkCallback", "null", "DeepLinkListener", "null", "DeepLinkParser", "null", "DeepLinkRouter", "null", "DeepLinkRegistry", "null", "DeepLinker", "null", "AppLink", "null", "AppLinks", "null", "AppLinkData", "null", "AppLinkResolver", "null", "AppLinkNavigation", "null", "AppLinksManager", "null", "UniversalLink", "null", "UniversalLinks", "null", "FirebaseDynamicLinks", "null", "DynamicLink", "null", "DynamicLinkParameters", "null", "DynamicLinkComponents", "null", "ShortDynamicLink", "null", "PendingDynamicLinkData", "null", "Branch", "null", "BranchUniversalObject", "null", "BranchLinkProperties", "null", "BranchEvent", "null", "AppsFlyerLib", "null", "Intent", "null", "IntentFilter", "null", "Uri", "null", "UriMatcher", "null", "CustomTabsIntent", "null", "null", "null", "null", "navigation", "null", "null", "def", "true"),
            keywords("NavController a0 = null; NavHostController a1 = null; NavGraph a2 = null; NavDestination a3 = null; NavDeepLink a4 = null; NavDeepLinkBuilder a5 = null; NavDeepLinkRequest a6 = null; NavOptions a7 = null; NavOptionsBuilder a8 = null; NavDirections a9 = null; NavArgs a10 = null; NavBackStackEntry a11 = null; NavHostFragment a12 = null; NavGraphBuilder a13 = null; DeepLink a14 = null; DeepLinks a15 = null; DeepLinkEntry a16 = null; DeepLinkHandler a17 = null; DeepLinkMethodResult a18 = null; DeepLinkParamType a19 = null; DeepLinkDelegate a20 = null; DeepLinkActivity a21 = null; DeepLinkUri a22 = null; DeepLinkConfig a23 = null; DeepLinkHandlerResult a24 = null; DeepLinkResult a25 = null; DeepLinkManager a26 = null; DeepLinkRequest a27 = null; DeepLinkCallback a28 = null; DeepLinkListener a29 = null; DeepLinkParser a30 = null; DeepLinkRouter a31 = null; DeepLinkRegistry a32 = null; DeepLinker a33 = null; AppLink a34 = null; AppLinks a35 = null; AppLinkData a36 = null; AppLinkResolver a37 = null; AppLinkNavigation a38 = null; AppLinksManager a39 = null; UniversalLink a40 = null; UniversalLinks a41 = null; FirebaseDynamicLinks a42 = null; DynamicLink a43 = null; DynamicLinkParameters a44 = null; DynamicLinkComponents a45 = null; ShortDynamicLink a46 = null; PendingDynamicLinkData a47 = null; Branch a48 = null; BranchUniversalObject a49 = null; BranchLinkProperties a50 = null; BranchEvent a51 = null; AppsFlyerLib a52 = null; Intent a53 = null; IntentFilter a54 = null; Uri a55 = null; UriMatcher a56 = null; CustomTabsIntent a57 = null; AppDeepLink a58 = null; android a59 = null; androidx a60 = null; navigation a61 = null; deeplink a62 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("NavController a0 = null; NavHostController a1 = null; NavGraph a2 = null; NavDestination a3 = null; NavDeepLink a4 = null; NavDeepLinkBuilder a5 = null; NavDeepLinkRequest a6 = null; NavOptions a7 = null; NavOptionsBuilder a8 = null; NavDirections a9 = null; NavArgs a10 = null; NavBackStackEntry a11 = null; NavHostFragment a12 = null; NavGraphBuilder a13 = null; DeepLink a14 = null; DeepLinks a15 = null; DeepLinkEntry a16 = null; DeepLinkHandler a17 = null; DeepLinkMethodResult a18 = null; DeepLinkParamType a19 = null; DeepLinkDelegate a20 = null; DeepLinkActivity a21 = null; DeepLinkUri a22 = null; DeepLinkConfig a23 = null; DeepLinkHandlerResult a24 = null; DeepLinkResult a25 = null; DeepLinkManager a26 = null; DeepLinkRequest a27 = null; DeepLinkCallback a28 = null; DeepLinkListener a29 = null; DeepLinkParser a30 = null; DeepLinkRouter a31 = null; DeepLinkRegistry a32 = null; DeepLinker a33 = null; AppLink a34 = null; AppLinks a35 = null; AppLinkData a36 = null; AppLinkResolver a37 = null; AppLinkNavigation a38 = null; AppLinksManager a39 = null; UniversalLink a40 = null; UniversalLinks a41 = null; FirebaseDynamicLinks a42 = null; DynamicLink a43 = null; DynamicLinkParameters a44 = null; DynamicLinkComponents a45 = null; ShortDynamicLink a46 = null; PendingDynamicLinkData a47 = null; Branch a48 = null; BranchUniversalObject a49 = null; BranchLinkProperties a50 = null; BranchEvent a51 = null; AppsFlyerLib a52 = null; Intent a53 = null; IntentFilter a54 = null; Uri a55 = null; UriMatcher a56 = null; CustomTabsIntent a57 = null; AppDeepLink a58 = null; android a59 = null; androidx a60 = null; navigation a61 = null; deeplink a62 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("NavDeepLinkBuilder", "null", "AppLinkData", "null", "def", "true"),
            keywords("NavDeepLinkBuilder a = null; AppLinkData b = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("NavDeepLinkBuilder a = null; AppLinkData b = null; def y = true", SyntaxLanguage.GROOVY)
        )
    }

    @Test
    fun link332ObjcHtmlPythonConfirm() {
        // v0.1.332 link audit: ObjC NSUserActivity and DeepLink dye; HTML input and type dye as before, Python DeepLink stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("NSUserActivity", "nil", "NSURL", "nil", "UIApplication", "nil", "UIApplicationDelegate", "nil", "UIScene", "nil", "UISceneSession", "nil", "UISceneConnectionOptions", "nil", "UIOpenURLContext", "nil", "UIWindowScene", "nil", "CSSearchableItem", "nil", "CSSearchableItemAttributeSet", "nil", "INInteraction", "nil", "INIntent", "nil", "LPLinkMetadata", "nil", "LPLinkView", "nil", "UniversalLink", "nil", "UniversalLinks", "nil", "DeepLink", "nil", "DeepLinks", "nil", "DeepLinkHandler", "nil", "DeepLinkManager", "nil", "DeepLinkRouter", "nil", "DeepLinkParser", "nil", "DeepLinkConfig", "nil", "DeepLinkEntry", "nil", "DeepLinkResult", "nil", "DeepLinkCallback", "nil", "DeepLinkListener", "nil", "DeepLinkDelegate", "nil", "DeepLinkRequest", "nil", "AppLink", "nil", "AppLinks", "nil", "FIRDynamicLinks", "nil", "FIRDynamicLink", "nil", "FIRDynamicLinkComponents", "nil", "FIRDynamicLinkParameters", "nil", "FIRDynamicLinkOptions", "nil", "FIRShortDynamicLink", "nil", "FIRPendingDynamicLinkData", "nil", "DynamicLinks", "nil", "DynamicLink", "nil", "ShortDynamicLink", "nil", "PendingDynamicLinkData", "nil", "Branch", "nil", "BranchUniversalObject", "nil", "BranchLinkProperties", "nil", "BranchEvent", "nil", "AppsFlyerLib", "nil", "DeepLinkStatus", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("NSUserActivity *a0 = nil; NSURL *a1 = nil; UIApplication *a2 = nil; UIApplicationDelegate *a3 = nil; UIScene *a4 = nil; UISceneSession *a5 = nil; UISceneConnectionOptions *a6 = nil; UIOpenURLContext *a7 = nil; UIWindowScene *a8 = nil; CSSearchableItem *a9 = nil; CSSearchableItemAttributeSet *a10 = nil; INInteraction *a11 = nil; INIntent *a12 = nil; LPLinkMetadata *a13 = nil; LPLinkView *a14 = nil; UniversalLink *a15 = nil; UniversalLinks *a16 = nil; DeepLink *a17 = nil; DeepLinks *a18 = nil; DeepLinkHandler *a19 = nil; DeepLinkManager *a20 = nil; DeepLinkRouter *a21 = nil; DeepLinkParser *a22 = nil; DeepLinkConfig *a23 = nil; DeepLinkEntry *a24 = nil; DeepLinkResult *a25 = nil; DeepLinkCallback *a26 = nil; DeepLinkListener *a27 = nil; DeepLinkDelegate *a28 = nil; DeepLinkRequest *a29 = nil; AppLink *a30 = nil; AppLinks *a31 = nil; FIRDynamicLinks *a32 = nil; FIRDynamicLink *a33 = nil; FIRDynamicLinkComponents *a34 = nil; FIRDynamicLinkParameters *a35 = nil; FIRDynamicLinkOptions *a36 = nil; FIRShortDynamicLink *a37 = nil; FIRPendingDynamicLinkData *a38 = nil; DynamicLinks *a39 = nil; DynamicLink *a40 = nil; ShortDynamicLink *a41 = nil; PendingDynamicLinkData *a42 = nil; Branch *a43 = nil; BranchUniversalObject *a44 = nil; BranchLinkProperties *a45 = nil; BranchEvent *a46 = nil; AppsFlyerLib *a47 = nil; DeepLinkStatus *a48 = nil; AppDeepLink *a49 = nil; Foundation *a50 = nil; UIKit *a51 = nil; deeplink *a52 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NSUserActivity *a0 = nil; NSURL *a1 = nil; UIApplication *a2 = nil; UIApplicationDelegate *a3 = nil; UIScene *a4 = nil; UISceneSession *a5 = nil; UISceneConnectionOptions *a6 = nil; UIOpenURLContext *a7 = nil; UIWindowScene *a8 = nil; CSSearchableItem *a9 = nil; CSSearchableItemAttributeSet *a10 = nil; INInteraction *a11 = nil; INIntent *a12 = nil; LPLinkMetadata *a13 = nil; LPLinkView *a14 = nil; UniversalLink *a15 = nil; UniversalLinks *a16 = nil; DeepLink *a17 = nil; DeepLinks *a18 = nil; DeepLinkHandler *a19 = nil; DeepLinkManager *a20 = nil; DeepLinkRouter *a21 = nil; DeepLinkParser *a22 = nil; DeepLinkConfig *a23 = nil; DeepLinkEntry *a24 = nil; DeepLinkResult *a25 = nil; DeepLinkCallback *a26 = nil; DeepLinkListener *a27 = nil; DeepLinkDelegate *a28 = nil; DeepLinkRequest *a29 = nil; AppLink *a30 = nil; AppLinks *a31 = nil; FIRDynamicLinks *a32 = nil; FIRDynamicLink *a33 = nil; FIRDynamicLinkComponents *a34 = nil; FIRDynamicLinkParameters *a35 = nil; FIRDynamicLinkOptions *a36 = nil; FIRShortDynamicLink *a37 = nil; FIRPendingDynamicLinkData *a38 = nil; DynamicLinks *a39 = nil; DynamicLink *a40 = nil; ShortDynamicLink *a41 = nil; PendingDynamicLinkData *a42 = nil; Branch *a43 = nil; BranchUniversalObject *a44 = nil; BranchLinkProperties *a45 = nil; BranchEvent *a46 = nil; AppsFlyerLib *a47 = nil; DeepLinkStatus *a48 = nil; AppDeepLink *a49 = nil; Foundation *a50 = nil; UIKit *a51 = nil; deeplink *a52 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("NSUserActivity", "nil", "DeepLink", "nil", "BOOL", "YES"),
            keywords("NSUserActivity *a = nil; DeepLink *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("NSUserActivity *a = nil; DeepLink *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("<input", "type", "<script", "</script"),
            keywords("<input type=\"file\"><script>const a = window;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"file\""),
            strings("<input type=\"file\"><script>const a = window;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<input", "type"),
            keywords("<input type=\"file\">", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"file\""),
            strings("<input type=\"file\">", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("True"),
            keywords("a = DeepLink\nb = AppLink\nc = AppDeepLink\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = DeepLink\nb = AppLink\nc = AppDeepLink\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("a = DeepLink\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = DeepLink\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: DeepLink = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: DeepLink = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 332\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 332\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 332\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 332\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = DeepLink\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = DeepLink\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 332; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 332; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 332\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 332\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 332\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 332\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 332; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 332; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 332; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 332; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            listOf("a", "color"),
            keywords("a { color: black; }", SyntaxLanguage.CSS)
        )
        assertEquals(
            listOf<String>(),
            strings("a { color: black; }", SyntaxLanguage.CSS)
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
            keywords("DeepLink true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("DeepLink true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("DeepLink true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("DeepLink true", SyntaxLanguage.PLAIN)
        )
    }
}
