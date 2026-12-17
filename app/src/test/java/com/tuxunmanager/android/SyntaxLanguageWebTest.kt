package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageWebTest: WebView and browser audit tests in
 * v0.1.324 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageWebTest {

    @Test
    fun web324KotlinJavaJsSwift() {
        // v0.1.324 WebView and browser audit: Kotlin WebView and WebViewClient, Java WebView and CookieManager, JS window and HTMLElement, Swift WKWebView and SFSafariViewController dye; AppWebView and WebKit stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "WebView", "val", "WebViewClient", "val", "WebChromeClient", "val", "WebSettings", "val", "WebResourceRequest", "val", "WebResourceResponse", "val", "WebResourceError", "val", "WebHistoryItem", "val", "WebBackForwardList", "val", "WebMessage", "val", "WebMessagePort", "val", "WebStorage", "val", "WebIconDatabase", "val", "WebViewDatabase", "val", "CookieManager", "val", "CookieSyncManager", "val", "JavascriptInterface", "val", "JsResult", "val", "JsPromptResult", "val", "ValueCallback", "val", "DownloadListener", "val", "WebViewFragment", "val", "CustomTabsIntent", "val", "CustomTabsService", "val", "CustomTabsSession", "val", "CustomTabsCallback", "val", "CustomTabsClient", "val", "WebViewAssetLoader", "val", "WebViewFeature", "val", "WebViewCompat", "val", "WebSettingsCompat", "val", "WebViewClientCompat", "val", "WebChromeClientCompat", "val", "ProxyController", "val", "ProxyConfig", "val", "SafeBrowsingResponseCompat", "val", "WebResourceErrorCompat", "val", "WebMessageCompat", "val", "WebMessagePortCompat", "val", "WebMessageListener", "val", "ScriptHandler", "val", "GeckoView", "val", "GeckoSession", "val", "GeckoRuntime", "val", "GeckoSessionSettings", "val", "GeckoResult", "val", "WebExtension", "val", "WebDriver", "val", "RemoteWebDriver", "val", "ChromeDriver", "val", "FirefoxDriver", "val", "EdgeDriver", "val", "SafariDriver", "val", "WebElement", "val", "WebDriverWait", "val", "ExpectedConditions", "val", "Capabilities", "val", "DesiredCapabilities", "val", "ChromeOptions", "val", "FirefoxOptions", "val", "EdgeOptions", "val", "SafariOptions", "val", "JavascriptExecutor", "val", "TakesScreenshot", "val", "SearchContext", "val", "rememberWebViewState", "val", "rememberWebViewNavigator", "val", "WebViewState", "val", "WebViewNavigator", "val", "WebContent", "val", "LoadingState", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: WebView = x; val a1: WebViewClient = x; val a2: WebChromeClient = x; val a3: WebSettings = x; val a4: WebResourceRequest = x; val a5: WebResourceResponse = x; val a6: WebResourceError = x; val a7: WebHistoryItem = x; val a8: WebBackForwardList = x; val a9: WebMessage = x; val a10: WebMessagePort = x; val a11: WebStorage = x; val a12: WebIconDatabase = x; val a13: WebViewDatabase = x; val a14: CookieManager = x; val a15: CookieSyncManager = x; val a16: JavascriptInterface = x; val a17: JsResult = x; val a18: JsPromptResult = x; val a19: ValueCallback = x; val a20: DownloadListener = x; val a21: WebViewFragment = x; val a22: CustomTabsIntent = x; val a23: CustomTabsService = x; val a24: CustomTabsSession = x; val a25: CustomTabsCallback = x; val a26: CustomTabsClient = x; val a27: WebViewAssetLoader = x; val a28: WebViewFeature = x; val a29: WebViewCompat = x; val a30: WebSettingsCompat = x; val a31: WebViewClientCompat = x; val a32: WebChromeClientCompat = x; val a33: ProxyController = x; val a34: ProxyConfig = x; val a35: SafeBrowsingResponseCompat = x; val a36: WebResourceErrorCompat = x; val a37: WebMessageCompat = x; val a38: WebMessagePortCompat = x; val a39: WebMessageListener = x; val a40: ScriptHandler = x; val a41: GeckoView = x; val a42: GeckoSession = x; val a43: GeckoRuntime = x; val a44: GeckoSessionSettings = x; val a45: GeckoResult = x; val a46: WebExtension = x; val a47: WebDriver = x; val a48: RemoteWebDriver = x; val a49: ChromeDriver = x; val a50: FirefoxDriver = x; val a51: EdgeDriver = x; val a52: SafariDriver = x; val a53: WebElement = x; val a54: WebDriverWait = x; val a55: ExpectedConditions = x; val a56: Capabilities = x; val a57: DesiredCapabilities = x; val a58: ChromeOptions = x; val a59: FirefoxOptions = x; val a60: EdgeOptions = x; val a61: SafariOptions = x; val a62: JavascriptExecutor = x; val a63: TakesScreenshot = x; val a64: SearchContext = x; val a65: rememberWebViewState = x; val a66: rememberWebViewNavigator = x; val a67: WebViewState = x; val a68: WebViewNavigator = x; val a69: WebContent = x; val a70: LoadingState = x; val a71: AppWebView = x; val a72: android = x; val a73: webkit = x; val a74: selenium = x; val a75: By = x; val a76: Cookie = x; val a77: Actions = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WebView = x; val a1: WebViewClient = x; val a2: WebChromeClient = x; val a3: WebSettings = x; val a4: WebResourceRequest = x; val a5: WebResourceResponse = x; val a6: WebResourceError = x; val a7: WebHistoryItem = x; val a8: WebBackForwardList = x; val a9: WebMessage = x; val a10: WebMessagePort = x; val a11: WebStorage = x; val a12: WebIconDatabase = x; val a13: WebViewDatabase = x; val a14: CookieManager = x; val a15: CookieSyncManager = x; val a16: JavascriptInterface = x; val a17: JsResult = x; val a18: JsPromptResult = x; val a19: ValueCallback = x; val a20: DownloadListener = x; val a21: WebViewFragment = x; val a22: CustomTabsIntent = x; val a23: CustomTabsService = x; val a24: CustomTabsSession = x; val a25: CustomTabsCallback = x; val a26: CustomTabsClient = x; val a27: WebViewAssetLoader = x; val a28: WebViewFeature = x; val a29: WebViewCompat = x; val a30: WebSettingsCompat = x; val a31: WebViewClientCompat = x; val a32: WebChromeClientCompat = x; val a33: ProxyController = x; val a34: ProxyConfig = x; val a35: SafeBrowsingResponseCompat = x; val a36: WebResourceErrorCompat = x; val a37: WebMessageCompat = x; val a38: WebMessagePortCompat = x; val a39: WebMessageListener = x; val a40: ScriptHandler = x; val a41: GeckoView = x; val a42: GeckoSession = x; val a43: GeckoRuntime = x; val a44: GeckoSessionSettings = x; val a45: GeckoResult = x; val a46: WebExtension = x; val a47: WebDriver = x; val a48: RemoteWebDriver = x; val a49: ChromeDriver = x; val a50: FirefoxDriver = x; val a51: EdgeDriver = x; val a52: SafariDriver = x; val a53: WebElement = x; val a54: WebDriverWait = x; val a55: ExpectedConditions = x; val a56: Capabilities = x; val a57: DesiredCapabilities = x; val a58: ChromeOptions = x; val a59: FirefoxOptions = x; val a60: EdgeOptions = x; val a61: SafariOptions = x; val a62: JavascriptExecutor = x; val a63: TakesScreenshot = x; val a64: SearchContext = x; val a65: rememberWebViewState = x; val a66: rememberWebViewNavigator = x; val a67: WebViewState = x; val a68: WebViewNavigator = x; val a69: WebContent = x; val a70: LoadingState = x; val a71: AppWebView = x; val a72: android = x; val a73: webkit = x; val a74: selenium = x; val a75: By = x; val a76: Cookie = x; val a77: Actions = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "WebView", "val", "WebViewClient", "val", "val", "CustomTabsIntent", "val", "true"),
            keywords("val a: WebView = f; val b: WebViewClient = s; val c: AppWebView = v; val d: CustomTabsIntent = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: WebView = f; val b: WebViewClient = s; val c: AppWebView = v; val d: CustomTabsIntent = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("WebView", "null", "WebViewClient", "null", "WebChromeClient", "null", "WebSettings", "null", "WebResourceRequest", "null", "WebResourceResponse", "null", "WebResourceError", "null", "WebHistoryItem", "null", "WebBackForwardList", "null", "WebMessage", "null", "WebMessagePort", "null", "WebStorage", "null", "WebIconDatabase", "null", "WebViewDatabase", "null", "CookieManager", "null", "CookieSyncManager", "null", "JavascriptInterface", "null", "JsResult", "null", "JsPromptResult", "null", "ValueCallback", "null", "DownloadListener", "null", "WebViewFragment", "null", "CustomTabsIntent", "null", "CustomTabsService", "null", "CustomTabsSession", "null", "CustomTabsCallback", "null", "CustomTabsClient", "null", "WebViewAssetLoader", "null", "WebViewFeature", "null", "WebViewCompat", "null", "WebSettingsCompat", "null", "WebViewClientCompat", "null", "WebChromeClientCompat", "null", "ProxyController", "null", "ProxyConfig", "null", "SafeBrowsingResponseCompat", "null", "WebResourceErrorCompat", "null", "WebMessageCompat", "null", "WebMessagePortCompat", "null", "WebMessageListener", "null", "ScriptHandler", "null", "GeckoView", "null", "GeckoSession", "null", "GeckoRuntime", "null", "GeckoSessionSettings", "null", "GeckoResult", "null", "WebExtension", "null", "WebDriver", "null", "RemoteWebDriver", "null", "ChromeDriver", "null", "FirefoxDriver", "null", "EdgeDriver", "null", "SafariDriver", "null", "WebElement", "null", "WebDriverWait", "null", "ExpectedConditions", "null", "Capabilities", "null", "DesiredCapabilities", "null", "ChromeOptions", "null", "FirefoxOptions", "null", "EdgeOptions", "null", "SafariOptions", "null", "JavascriptExecutor", "null", "TakesScreenshot", "null", "SearchContext", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("WebView a0 = null; WebViewClient a1 = null; WebChromeClient a2 = null; WebSettings a3 = null; WebResourceRequest a4 = null; WebResourceResponse a5 = null; WebResourceError a6 = null; WebHistoryItem a7 = null; WebBackForwardList a8 = null; WebMessage a9 = null; WebMessagePort a10 = null; WebStorage a11 = null; WebIconDatabase a12 = null; WebViewDatabase a13 = null; CookieManager a14 = null; CookieSyncManager a15 = null; JavascriptInterface a16 = null; JsResult a17 = null; JsPromptResult a18 = null; ValueCallback a19 = null; DownloadListener a20 = null; WebViewFragment a21 = null; CustomTabsIntent a22 = null; CustomTabsService a23 = null; CustomTabsSession a24 = null; CustomTabsCallback a25 = null; CustomTabsClient a26 = null; WebViewAssetLoader a27 = null; WebViewFeature a28 = null; WebViewCompat a29 = null; WebSettingsCompat a30 = null; WebViewClientCompat a31 = null; WebChromeClientCompat a32 = null; ProxyController a33 = null; ProxyConfig a34 = null; SafeBrowsingResponseCompat a35 = null; WebResourceErrorCompat a36 = null; WebMessageCompat a37 = null; WebMessagePortCompat a38 = null; WebMessageListener a39 = null; ScriptHandler a40 = null; GeckoView a41 = null; GeckoSession a42 = null; GeckoRuntime a43 = null; GeckoSessionSettings a44 = null; GeckoResult a45 = null; WebExtension a46 = null; WebDriver a47 = null; RemoteWebDriver a48 = null; ChromeDriver a49 = null; FirefoxDriver a50 = null; EdgeDriver a51 = null; SafariDriver a52 = null; WebElement a53 = null; WebDriverWait a54 = null; ExpectedConditions a55 = null; Capabilities a56 = null; DesiredCapabilities a57 = null; ChromeOptions a58 = null; FirefoxOptions a59 = null; EdgeOptions a60 = null; SafariOptions a61 = null; JavascriptExecutor a62 = null; TakesScreenshot a63 = null; SearchContext a64 = null; AppWebView a65 = null; android a66 = null; webkit a67 = null; selenium a68 = null; By a69 = null; Cookie a70 = null; Actions a71 = null; Alert a72 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("WebView a0 = null; WebViewClient a1 = null; WebChromeClient a2 = null; WebSettings a3 = null; WebResourceRequest a4 = null; WebResourceResponse a5 = null; WebResourceError a6 = null; WebHistoryItem a7 = null; WebBackForwardList a8 = null; WebMessage a9 = null; WebMessagePort a10 = null; WebStorage a11 = null; WebIconDatabase a12 = null; WebViewDatabase a13 = null; CookieManager a14 = null; CookieSyncManager a15 = null; JavascriptInterface a16 = null; JsResult a17 = null; JsPromptResult a18 = null; ValueCallback a19 = null; DownloadListener a20 = null; WebViewFragment a21 = null; CustomTabsIntent a22 = null; CustomTabsService a23 = null; CustomTabsSession a24 = null; CustomTabsCallback a25 = null; CustomTabsClient a26 = null; WebViewAssetLoader a27 = null; WebViewFeature a28 = null; WebViewCompat a29 = null; WebSettingsCompat a30 = null; WebViewClientCompat a31 = null; WebChromeClientCompat a32 = null; ProxyController a33 = null; ProxyConfig a34 = null; SafeBrowsingResponseCompat a35 = null; WebResourceErrorCompat a36 = null; WebMessageCompat a37 = null; WebMessagePortCompat a38 = null; WebMessageListener a39 = null; ScriptHandler a40 = null; GeckoView a41 = null; GeckoSession a42 = null; GeckoRuntime a43 = null; GeckoSessionSettings a44 = null; GeckoResult a45 = null; WebExtension a46 = null; WebDriver a47 = null; RemoteWebDriver a48 = null; ChromeDriver a49 = null; FirefoxDriver a50 = null; EdgeDriver a51 = null; SafariDriver a52 = null; WebElement a53 = null; WebDriverWait a54 = null; ExpectedConditions a55 = null; Capabilities a56 = null; DesiredCapabilities a57 = null; ChromeOptions a58 = null; FirefoxOptions a59 = null; EdgeOptions a60 = null; SafariOptions a61 = null; JavascriptExecutor a62 = null; TakesScreenshot a63 = null; SearchContext a64 = null; AppWebView a65 = null; android a66 = null; webkit a67 = null; selenium a68 = null; By a69 = null; Cookie a70 = null; Actions a71 = null; Alert a72 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("WebView", "null", "CookieManager", "null", "boolean", "true"),
            keywords("WebView a = null; CookieManager b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("WebView a = null; CookieManager b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "window", "const", "document", "const", "navigator", "const", "HTMLElement", "const", "HTMLDivElement", "const", "HTMLSpanElement", "const", "HTMLAnchorElement", "const", "HTMLButtonElement", "const", "HTMLInputElement", "const", "HTMLFormElement", "const", "HTMLImageElement", "const", "HTMLCanvasElement", "const", "HTMLVideoElement", "const", "HTMLAudioElement", "const", "HTMLTableElement", "const", "HTMLTableRowElement", "const", "HTMLTableCellElement", "const", "HTMLSelectElement", "const", "HTMLOptionElement", "const", "HTMLTextAreaElement", "const", "HTMLLabelElement", "const", "HTMLHeadingElement", "const", "HTMLParagraphElement", "const", "HTMLUListElement", "const", "HTMLOListElement", "const", "HTMLLIElement", "const", "HTMLBodyElement", "const", "HTMLHeadElement", "const", "HTMLHtmlElement", "const", "HTMLTitleElement", "const", "HTMLMetaElement", "const", "HTMLLinkElement", "const", "HTMLScriptElement", "const", "HTMLStyleElement", "const", "HTMLIFrameElement", "const", "HTMLMediaElement", "const", "HTMLSourceElement", "const", "HTMLTrackElement", "const", "HTMLTemplateElement", "const", "HTMLSlotElement", "const", "HTMLDialogElement", "const", "HTMLDetailsElement", "const", "HTMLSummaryElement", "const", "HTMLProgressElement", "const", "HTMLMeterElement", "const", "HTMLDataElement", "const", "HTMLTimeElement", "const", "HTMLPictureElement", "const", "HTMLAreaElement", "const", "HTMLMapElement", "const", "HTMLObjectElement", "const", "HTMLEmbedElement", "const", "HTMLFieldSetElement", "const", "HTMLLegendElement", "const", "HTMLDataListElement", "const", "HTMLOutputElement", "const", "HTMLBRElement", "const", "HTMLHRElement", "const", "HTMLPreElement", "const", "HTMLQuoteElement", "const", "HTMLModElement", "const", "HTMLFrameElement", "const", "HTMLFrameSetElement", "const", "HTMLMenuElement", "const", "HTMLUnknownElement", "const", "Document", "const", "Window", "const", "Navigator", "const", "MouseEvent", "const", "KeyboardEvent", "const", "TouchEvent", "const", "PointerEvent", "const", "WheelEvent", "const", "FocusEvent", "const", "InputEvent", "const", "CompositionEvent", "const", "DragEvent", "const", "ClipboardEvent", "const", "CustomEvent", "const", "MutationObserver", "const", "IntersectionObserver", "const", "ResizeObserver", "const", "PerformanceObserver", "const", "DOMParser", "const", "XMLSerializer", "const", "NodeList", "const", "HTMLCollection", "const", "NamedNodeMap", "const", "DOMTokenList", "const", "CSSStyleDeclaration", "const", "CSSStyleSheet", "const", "MediaQueryList", "const", "URLSearchParams", "const", "FormData", "const", "Headers", "const", "WebSocket", "const", "EventSource", "const", "BroadcastChannel", "const", "MessageChannel", "const", "MessagePort", "const", "localStorage", "const", "sessionStorage", "const", "XMLHttpRequest", "const", "AbortController", "const", "AbortSignal", "const", "FileReader", "const", "DataTransfer", "const", "const", "const", "const", "Event", "const", "const", "const", "Storage", "const", "const", "true"),
            keywords("const a0 = window; const a1 = document; const a2 = navigator; const a3 = HTMLElement; const a4 = HTMLDivElement; const a5 = HTMLSpanElement; const a6 = HTMLAnchorElement; const a7 = HTMLButtonElement; const a8 = HTMLInputElement; const a9 = HTMLFormElement; const a10 = HTMLImageElement; const a11 = HTMLCanvasElement; const a12 = HTMLVideoElement; const a13 = HTMLAudioElement; const a14 = HTMLTableElement; const a15 = HTMLTableRowElement; const a16 = HTMLTableCellElement; const a17 = HTMLSelectElement; const a18 = HTMLOptionElement; const a19 = HTMLTextAreaElement; const a20 = HTMLLabelElement; const a21 = HTMLHeadingElement; const a22 = HTMLParagraphElement; const a23 = HTMLUListElement; const a24 = HTMLOListElement; const a25 = HTMLLIElement; const a26 = HTMLBodyElement; const a27 = HTMLHeadElement; const a28 = HTMLHtmlElement; const a29 = HTMLTitleElement; const a30 = HTMLMetaElement; const a31 = HTMLLinkElement; const a32 = HTMLScriptElement; const a33 = HTMLStyleElement; const a34 = HTMLIFrameElement; const a35 = HTMLMediaElement; const a36 = HTMLSourceElement; const a37 = HTMLTrackElement; const a38 = HTMLTemplateElement; const a39 = HTMLSlotElement; const a40 = HTMLDialogElement; const a41 = HTMLDetailsElement; const a42 = HTMLSummaryElement; const a43 = HTMLProgressElement; const a44 = HTMLMeterElement; const a45 = HTMLDataElement; const a46 = HTMLTimeElement; const a47 = HTMLPictureElement; const a48 = HTMLAreaElement; const a49 = HTMLMapElement; const a50 = HTMLObjectElement; const a51 = HTMLEmbedElement; const a52 = HTMLFieldSetElement; const a53 = HTMLLegendElement; const a54 = HTMLDataListElement; const a55 = HTMLOutputElement; const a56 = HTMLBRElement; const a57 = HTMLHRElement; const a58 = HTMLPreElement; const a59 = HTMLQuoteElement; const a60 = HTMLModElement; const a61 = HTMLFrameElement; const a62 = HTMLFrameSetElement; const a63 = HTMLMenuElement; const a64 = HTMLUnknownElement; const a65 = Document; const a66 = Window; const a67 = Navigator; const a68 = MouseEvent; const a69 = KeyboardEvent; const a70 = TouchEvent; const a71 = PointerEvent; const a72 = WheelEvent; const a73 = FocusEvent; const a74 = InputEvent; const a75 = CompositionEvent; const a76 = DragEvent; const a77 = ClipboardEvent; const a78 = CustomEvent; const a79 = MutationObserver; const a80 = IntersectionObserver; const a81 = ResizeObserver; const a82 = PerformanceObserver; const a83 = DOMParser; const a84 = XMLSerializer; const a85 = NodeList; const a86 = HTMLCollection; const a87 = NamedNodeMap; const a88 = DOMTokenList; const a89 = CSSStyleDeclaration; const a90 = CSSStyleSheet; const a91 = MediaQueryList; const a92 = URLSearchParams; const a93 = FormData; const a94 = Headers; const a95 = WebSocket; const a96 = EventSource; const a97 = BroadcastChannel; const a98 = MessageChannel; const a99 = MessagePort; const a100 = localStorage; const a101 = sessionStorage; const a102 = XMLHttpRequest; const a103 = AbortController; const a104 = AbortSignal; const a105 = FileReader; const a106 = DataTransfer; const a107 = AppElement; const a108 = Element; const a109 = Node; const a110 = Event; const a111 = Location; const a112 = History; const a113 = Storage; const a114 = playwright; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = window; const a1 = document; const a2 = navigator; const a3 = HTMLElement; const a4 = HTMLDivElement; const a5 = HTMLSpanElement; const a6 = HTMLAnchorElement; const a7 = HTMLButtonElement; const a8 = HTMLInputElement; const a9 = HTMLFormElement; const a10 = HTMLImageElement; const a11 = HTMLCanvasElement; const a12 = HTMLVideoElement; const a13 = HTMLAudioElement; const a14 = HTMLTableElement; const a15 = HTMLTableRowElement; const a16 = HTMLTableCellElement; const a17 = HTMLSelectElement; const a18 = HTMLOptionElement; const a19 = HTMLTextAreaElement; const a20 = HTMLLabelElement; const a21 = HTMLHeadingElement; const a22 = HTMLParagraphElement; const a23 = HTMLUListElement; const a24 = HTMLOListElement; const a25 = HTMLLIElement; const a26 = HTMLBodyElement; const a27 = HTMLHeadElement; const a28 = HTMLHtmlElement; const a29 = HTMLTitleElement; const a30 = HTMLMetaElement; const a31 = HTMLLinkElement; const a32 = HTMLScriptElement; const a33 = HTMLStyleElement; const a34 = HTMLIFrameElement; const a35 = HTMLMediaElement; const a36 = HTMLSourceElement; const a37 = HTMLTrackElement; const a38 = HTMLTemplateElement; const a39 = HTMLSlotElement; const a40 = HTMLDialogElement; const a41 = HTMLDetailsElement; const a42 = HTMLSummaryElement; const a43 = HTMLProgressElement; const a44 = HTMLMeterElement; const a45 = HTMLDataElement; const a46 = HTMLTimeElement; const a47 = HTMLPictureElement; const a48 = HTMLAreaElement; const a49 = HTMLMapElement; const a50 = HTMLObjectElement; const a51 = HTMLEmbedElement; const a52 = HTMLFieldSetElement; const a53 = HTMLLegendElement; const a54 = HTMLDataListElement; const a55 = HTMLOutputElement; const a56 = HTMLBRElement; const a57 = HTMLHRElement; const a58 = HTMLPreElement; const a59 = HTMLQuoteElement; const a60 = HTMLModElement; const a61 = HTMLFrameElement; const a62 = HTMLFrameSetElement; const a63 = HTMLMenuElement; const a64 = HTMLUnknownElement; const a65 = Document; const a66 = Window; const a67 = Navigator; const a68 = MouseEvent; const a69 = KeyboardEvent; const a70 = TouchEvent; const a71 = PointerEvent; const a72 = WheelEvent; const a73 = FocusEvent; const a74 = InputEvent; const a75 = CompositionEvent; const a76 = DragEvent; const a77 = ClipboardEvent; const a78 = CustomEvent; const a79 = MutationObserver; const a80 = IntersectionObserver; const a81 = ResizeObserver; const a82 = PerformanceObserver; const a83 = DOMParser; const a84 = XMLSerializer; const a85 = NodeList; const a86 = HTMLCollection; const a87 = NamedNodeMap; const a88 = DOMTokenList; const a89 = CSSStyleDeclaration; const a90 = CSSStyleSheet; const a91 = MediaQueryList; const a92 = URLSearchParams; const a93 = FormData; const a94 = Headers; const a95 = WebSocket; const a96 = EventSource; const a97 = BroadcastChannel; const a98 = MessageChannel; const a99 = MessagePort; const a100 = localStorage; const a101 = sessionStorage; const a102 = XMLHttpRequest; const a103 = AbortController; const a104 = AbortSignal; const a105 = FileReader; const a106 = DataTransfer; const a107 = AppElement; const a108 = Element; const a109 = Node; const a110 = Event; const a111 = Location; const a112 = History; const a113 = Storage; const a114 = playwright; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "window", "const", "navigator", "const", "HTMLElement", "const", "true"),
            keywords("const a = window; const n = navigator; const e = HTMLElement; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a = window; const n = navigator; const e = HTMLElement; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "window", "let", "document", "let", "navigator", "let", "HTMLElement", "let", "HTMLDivElement", "let", "HTMLSpanElement", "let", "HTMLAnchorElement", "let", "HTMLButtonElement", "let", "HTMLInputElement", "let", "HTMLFormElement", "let", "HTMLImageElement", "let", "HTMLCanvasElement", "let", "HTMLVideoElement", "let", "HTMLAudioElement", "let", "HTMLTableElement", "let", "HTMLTableRowElement", "let", "HTMLTableCellElement", "let", "HTMLSelectElement", "let", "HTMLOptionElement", "let", "HTMLTextAreaElement", "let", "HTMLLabelElement", "let", "HTMLHeadingElement", "let", "HTMLParagraphElement", "let", "HTMLUListElement", "let", "HTMLOListElement", "let", "HTMLLIElement", "let", "HTMLBodyElement", "let", "HTMLHeadElement", "let", "HTMLHtmlElement", "let", "HTMLTitleElement", "let", "HTMLMetaElement", "let", "HTMLLinkElement", "let", "HTMLScriptElement", "let", "HTMLStyleElement", "let", "HTMLIFrameElement", "let", "HTMLMediaElement", "let", "HTMLSourceElement", "let", "HTMLTrackElement", "let", "HTMLTemplateElement", "let", "HTMLSlotElement", "let", "HTMLDialogElement", "let", "HTMLDetailsElement", "let", "HTMLSummaryElement", "let", "HTMLProgressElement", "let", "HTMLMeterElement", "let", "HTMLDataElement", "let", "HTMLTimeElement", "let", "HTMLPictureElement", "let", "HTMLAreaElement", "let", "HTMLMapElement", "let", "HTMLObjectElement", "let", "HTMLEmbedElement", "let", "HTMLFieldSetElement", "let", "HTMLLegendElement", "let", "HTMLDataListElement", "let", "HTMLOutputElement", "let", "HTMLBRElement", "let", "HTMLHRElement", "let", "HTMLPreElement", "let", "HTMLQuoteElement", "let", "HTMLModElement", "let", "HTMLFrameElement", "let", "HTMLFrameSetElement", "let", "HTMLMenuElement", "let", "HTMLUnknownElement", "let", "Document", "let", "Window", "let", "Navigator", "let", "MouseEvent", "let", "KeyboardEvent", "let", "TouchEvent", "let", "PointerEvent", "let", "WheelEvent", "let", "FocusEvent", "let", "InputEvent", "let", "CompositionEvent", "let", "DragEvent", "let", "ClipboardEvent", "let", "CustomEvent", "let", "MutationObserver", "let", "IntersectionObserver", "let", "ResizeObserver", "let", "PerformanceObserver", "let", "DOMParser", "let", "XMLSerializer", "let", "NodeList", "let", "HTMLCollection", "let", "NamedNodeMap", "let", "DOMTokenList", "let", "CSSStyleDeclaration", "let", "CSSStyleSheet", "let", "MediaQueryList", "let", "URLSearchParams", "let", "FormData", "let", "Headers", "let", "WebSocket", "let", "EventSource", "let", "BroadcastChannel", "let", "MessageChannel", "let", "MessagePort", "let", "localStorage", "let", "sessionStorage", "let", "XMLHttpRequest", "let", "AbortController", "let", "AbortSignal", "let", "FileReader", "let", "DataTransfer", "let", "let", "let", "let", "Event", "let", "let", "let", "Storage", "let", "const", "boolean", "true"),
            keywords("let a0: window = x; let a1: document = x; let a2: navigator = x; let a3: HTMLElement = x; let a4: HTMLDivElement = x; let a5: HTMLSpanElement = x; let a6: HTMLAnchorElement = x; let a7: HTMLButtonElement = x; let a8: HTMLInputElement = x; let a9: HTMLFormElement = x; let a10: HTMLImageElement = x; let a11: HTMLCanvasElement = x; let a12: HTMLVideoElement = x; let a13: HTMLAudioElement = x; let a14: HTMLTableElement = x; let a15: HTMLTableRowElement = x; let a16: HTMLTableCellElement = x; let a17: HTMLSelectElement = x; let a18: HTMLOptionElement = x; let a19: HTMLTextAreaElement = x; let a20: HTMLLabelElement = x; let a21: HTMLHeadingElement = x; let a22: HTMLParagraphElement = x; let a23: HTMLUListElement = x; let a24: HTMLOListElement = x; let a25: HTMLLIElement = x; let a26: HTMLBodyElement = x; let a27: HTMLHeadElement = x; let a28: HTMLHtmlElement = x; let a29: HTMLTitleElement = x; let a30: HTMLMetaElement = x; let a31: HTMLLinkElement = x; let a32: HTMLScriptElement = x; let a33: HTMLStyleElement = x; let a34: HTMLIFrameElement = x; let a35: HTMLMediaElement = x; let a36: HTMLSourceElement = x; let a37: HTMLTrackElement = x; let a38: HTMLTemplateElement = x; let a39: HTMLSlotElement = x; let a40: HTMLDialogElement = x; let a41: HTMLDetailsElement = x; let a42: HTMLSummaryElement = x; let a43: HTMLProgressElement = x; let a44: HTMLMeterElement = x; let a45: HTMLDataElement = x; let a46: HTMLTimeElement = x; let a47: HTMLPictureElement = x; let a48: HTMLAreaElement = x; let a49: HTMLMapElement = x; let a50: HTMLObjectElement = x; let a51: HTMLEmbedElement = x; let a52: HTMLFieldSetElement = x; let a53: HTMLLegendElement = x; let a54: HTMLDataListElement = x; let a55: HTMLOutputElement = x; let a56: HTMLBRElement = x; let a57: HTMLHRElement = x; let a58: HTMLPreElement = x; let a59: HTMLQuoteElement = x; let a60: HTMLModElement = x; let a61: HTMLFrameElement = x; let a62: HTMLFrameSetElement = x; let a63: HTMLMenuElement = x; let a64: HTMLUnknownElement = x; let a65: Document = x; let a66: Window = x; let a67: Navigator = x; let a68: MouseEvent = x; let a69: KeyboardEvent = x; let a70: TouchEvent = x; let a71: PointerEvent = x; let a72: WheelEvent = x; let a73: FocusEvent = x; let a74: InputEvent = x; let a75: CompositionEvent = x; let a76: DragEvent = x; let a77: ClipboardEvent = x; let a78: CustomEvent = x; let a79: MutationObserver = x; let a80: IntersectionObserver = x; let a81: ResizeObserver = x; let a82: PerformanceObserver = x; let a83: DOMParser = x; let a84: XMLSerializer = x; let a85: NodeList = x; let a86: HTMLCollection = x; let a87: NamedNodeMap = x; let a88: DOMTokenList = x; let a89: CSSStyleDeclaration = x; let a90: CSSStyleSheet = x; let a91: MediaQueryList = x; let a92: URLSearchParams = x; let a93: FormData = x; let a94: Headers = x; let a95: WebSocket = x; let a96: EventSource = x; let a97: BroadcastChannel = x; let a98: MessageChannel = x; let a99: MessagePort = x; let a100: localStorage = x; let a101: sessionStorage = x; let a102: XMLHttpRequest = x; let a103: AbortController = x; let a104: AbortSignal = x; let a105: FileReader = x; let a106: DataTransfer = x; let a107: AppElement = x; let a108: Element = x; let a109: Node = x; let a110: Event = x; let a111: Location = x; let a112: History = x; let a113: Storage = x; let a114: playwright = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: window = x; let a1: document = x; let a2: navigator = x; let a3: HTMLElement = x; let a4: HTMLDivElement = x; let a5: HTMLSpanElement = x; let a6: HTMLAnchorElement = x; let a7: HTMLButtonElement = x; let a8: HTMLInputElement = x; let a9: HTMLFormElement = x; let a10: HTMLImageElement = x; let a11: HTMLCanvasElement = x; let a12: HTMLVideoElement = x; let a13: HTMLAudioElement = x; let a14: HTMLTableElement = x; let a15: HTMLTableRowElement = x; let a16: HTMLTableCellElement = x; let a17: HTMLSelectElement = x; let a18: HTMLOptionElement = x; let a19: HTMLTextAreaElement = x; let a20: HTMLLabelElement = x; let a21: HTMLHeadingElement = x; let a22: HTMLParagraphElement = x; let a23: HTMLUListElement = x; let a24: HTMLOListElement = x; let a25: HTMLLIElement = x; let a26: HTMLBodyElement = x; let a27: HTMLHeadElement = x; let a28: HTMLHtmlElement = x; let a29: HTMLTitleElement = x; let a30: HTMLMetaElement = x; let a31: HTMLLinkElement = x; let a32: HTMLScriptElement = x; let a33: HTMLStyleElement = x; let a34: HTMLIFrameElement = x; let a35: HTMLMediaElement = x; let a36: HTMLSourceElement = x; let a37: HTMLTrackElement = x; let a38: HTMLTemplateElement = x; let a39: HTMLSlotElement = x; let a40: HTMLDialogElement = x; let a41: HTMLDetailsElement = x; let a42: HTMLSummaryElement = x; let a43: HTMLProgressElement = x; let a44: HTMLMeterElement = x; let a45: HTMLDataElement = x; let a46: HTMLTimeElement = x; let a47: HTMLPictureElement = x; let a48: HTMLAreaElement = x; let a49: HTMLMapElement = x; let a50: HTMLObjectElement = x; let a51: HTMLEmbedElement = x; let a52: HTMLFieldSetElement = x; let a53: HTMLLegendElement = x; let a54: HTMLDataListElement = x; let a55: HTMLOutputElement = x; let a56: HTMLBRElement = x; let a57: HTMLHRElement = x; let a58: HTMLPreElement = x; let a59: HTMLQuoteElement = x; let a60: HTMLModElement = x; let a61: HTMLFrameElement = x; let a62: HTMLFrameSetElement = x; let a63: HTMLMenuElement = x; let a64: HTMLUnknownElement = x; let a65: Document = x; let a66: Window = x; let a67: Navigator = x; let a68: MouseEvent = x; let a69: KeyboardEvent = x; let a70: TouchEvent = x; let a71: PointerEvent = x; let a72: WheelEvent = x; let a73: FocusEvent = x; let a74: InputEvent = x; let a75: CompositionEvent = x; let a76: DragEvent = x; let a77: ClipboardEvent = x; let a78: CustomEvent = x; let a79: MutationObserver = x; let a80: IntersectionObserver = x; let a81: ResizeObserver = x; let a82: PerformanceObserver = x; let a83: DOMParser = x; let a84: XMLSerializer = x; let a85: NodeList = x; let a86: HTMLCollection = x; let a87: NamedNodeMap = x; let a88: DOMTokenList = x; let a89: CSSStyleDeclaration = x; let a90: CSSStyleSheet = x; let a91: MediaQueryList = x; let a92: URLSearchParams = x; let a93: FormData = x; let a94: Headers = x; let a95: WebSocket = x; let a96: EventSource = x; let a97: BroadcastChannel = x; let a98: MessageChannel = x; let a99: MessagePort = x; let a100: localStorage = x; let a101: sessionStorage = x; let a102: XMLHttpRequest = x; let a103: AbortController = x; let a104: AbortSignal = x; let a105: FileReader = x; let a106: DataTransfer = x; let a107: AppElement = x; let a108: Element = x; let a109: Node = x; let a110: Event = x; let a111: Location = x; let a112: History = x; let a113: Storage = x; let a114: playwright = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "HTMLElement", "const", "true"),
            keywords("let a: HTMLElement = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: HTMLElement = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "WKWebView", "var", "WKNavigationDelegate", "var", "WKWebViewConfiguration", "var", "WKUserContentController", "var", "WKUserScript", "var", "WKScriptMessage", "var", "WKScriptMessageHandler", "var", "WKNavigation", "var", "WKNavigationAction", "var", "WKNavigationResponse", "var", "WKFrameInfo", "var", "WKWindowFeatures", "var", "WKUIDelegate", "var", "WKHTTPCookieStore", "var", "WKWebsiteDataStore", "var", "WKWebsiteDataRecord", "var", "WKPreferences", "var", "WKWebpagePreferences", "var", "WKContentWorld", "var", "WKDownload", "var", "WKDownloadDelegate", "var", "WKFindConfiguration", "var", "WKFindResult", "var", "WKBackForwardList", "var", "WKBackForwardListItem", "var", "SFSafariViewController", "var", "SFSafariViewControllerDelegate", "var", "SFContentBlockerManager", "var", "ASWebAuthenticationSession", "var", "WKURLSchemeHandler", "var", "WKURLSchemeTask", "var", "WKOpenPanelParameters", "var", "WKSecurityOrigin", "var", "WKContextMenuElementInfo", "var", "UIWebView", "var", "WebView", "var", "var", "var", "let", "true"),
            keywords("var a0: WKWebView = x; var a1: WKNavigationDelegate = x; var a2: WKWebViewConfiguration = x; var a3: WKUserContentController = x; var a4: WKUserScript = x; var a5: WKScriptMessage = x; var a6: WKScriptMessageHandler = x; var a7: WKNavigation = x; var a8: WKNavigationAction = x; var a9: WKNavigationResponse = x; var a10: WKFrameInfo = x; var a11: WKWindowFeatures = x; var a12: WKUIDelegate = x; var a13: WKHTTPCookieStore = x; var a14: WKWebsiteDataStore = x; var a15: WKWebsiteDataRecord = x; var a16: WKPreferences = x; var a17: WKWebpagePreferences = x; var a18: WKContentWorld = x; var a19: WKDownload = x; var a20: WKDownloadDelegate = x; var a21: WKFindConfiguration = x; var a22: WKFindResult = x; var a23: WKBackForwardList = x; var a24: WKBackForwardListItem = x; var a25: SFSafariViewController = x; var a26: SFSafariViewControllerDelegate = x; var a27: SFContentBlockerManager = x; var a28: ASWebAuthenticationSession = x; var a29: WKURLSchemeHandler = x; var a30: WKURLSchemeTask = x; var a31: WKOpenPanelParameters = x; var a32: WKSecurityOrigin = x; var a33: WKContextMenuElementInfo = x; var a34: UIWebView = x; var a35: WebView = x; var a36: AppWebView = x; var a37: WebKit = x; var a38: SafariServices = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WKWebView = x; var a1: WKNavigationDelegate = x; var a2: WKWebViewConfiguration = x; var a3: WKUserContentController = x; var a4: WKUserScript = x; var a5: WKScriptMessage = x; var a6: WKScriptMessageHandler = x; var a7: WKNavigation = x; var a8: WKNavigationAction = x; var a9: WKNavigationResponse = x; var a10: WKFrameInfo = x; var a11: WKWindowFeatures = x; var a12: WKUIDelegate = x; var a13: WKHTTPCookieStore = x; var a14: WKWebsiteDataStore = x; var a15: WKWebsiteDataRecord = x; var a16: WKPreferences = x; var a17: WKWebpagePreferences = x; var a18: WKContentWorld = x; var a19: WKDownload = x; var a20: WKDownloadDelegate = x; var a21: WKFindConfiguration = x; var a22: WKFindResult = x; var a23: WKBackForwardList = x; var a24: WKBackForwardListItem = x; var a25: SFSafariViewController = x; var a26: SFSafariViewControllerDelegate = x; var a27: SFContentBlockerManager = x; var a28: ASWebAuthenticationSession = x; var a29: WKURLSchemeHandler = x; var a30: WKURLSchemeTask = x; var a31: WKOpenPanelParameters = x; var a32: WKSecurityOrigin = x; var a33: WKContextMenuElementInfo = x; var a34: UIWebView = x; var a35: WebView = x; var a36: AppWebView = x; var a37: WebKit = x; var a38: SafariServices = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "WKWebView", "var", "WKNavigationDelegate", "var", "var", "SFSafariViewController", "let", "true"),
            keywords("var a: WKWebView = c; var b: WKNavigationDelegate = m; var c: WebKit = k; var d: SFSafariViewController = q; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: WKWebView = c; var b: WKNavigationDelegate = m; var c: WebKit = k; var d: SFSafariViewController = q; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun web324DartScalaCsGroovy() {
        // v0.1.324 WebView and browser audit: Dart WebViewController and InAppWebView, Scala WebView and WebDriver, C# WebView2 and CoreWebView2, Groovy WebView and WebDriver dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "WebViewController", "var", "WebViewWidget", "var", "WebView", "var", "NavigationDelegate", "var", "NavigationRequest", "var", "NavigationDecision", "var", "JavaScriptChannel", "var", "JavaScriptMessage", "var", "JavaScriptMode", "var", "InAppWebView", "var", "InAppWebViewController", "var", "InAppWebViewSettings", "var", "InAppBrowser", "var", "ChromeSafariBrowser", "var", "HeadlessInAppWebView", "var", "CookieManager", "var", "WebStorageManager", "var", "WebUri", "var", "URLRequest", "var", "WebResourceError", "var", "WebResourceResponse", "var", "HttpAuthChallenge", "var", "ClientCertRequest", "var", "ConsoleMessage", "var", "JsAlertResponse", "var", "JsConfirmResponse", "var", "JsPromptResponse", "var", "FindResult", "var", "PrintJobController", "var", "DownloadStartRequest", "var", "PermissionRequest", "var", "SafeBrowsingHit", "var", "RenderProcessGoneDetail", "var", "PlatformWebViewController", "var", "PlatformWebViewWidget", "var", "AndroidWebViewController", "var", "AndroidWebViewWidget", "var", "WKWebViewController", "var", "WKWebViewWidget", "var", "WebViewPlatform", "var", "WebViewCookieManager", "var", "WebViewPermissionRequest", "var", "HttpAuthRequest", "var", "ContextMenu", "var", "ContextMenuItemData", "var", "LoadResourceError", "var", "var", "var", "var", "true"),
            keywords("var a0: WebViewController = x; var a1: WebViewWidget = x; var a2: WebView = x; var a3: NavigationDelegate = x; var a4: NavigationRequest = x; var a5: NavigationDecision = x; var a6: JavaScriptChannel = x; var a7: JavaScriptMessage = x; var a8: JavaScriptMode = x; var a9: InAppWebView = x; var a10: InAppWebViewController = x; var a11: InAppWebViewSettings = x; var a12: InAppBrowser = x; var a13: ChromeSafariBrowser = x; var a14: HeadlessInAppWebView = x; var a15: CookieManager = x; var a16: WebStorageManager = x; var a17: WebUri = x; var a18: URLRequest = x; var a19: WebResourceError = x; var a20: WebResourceResponse = x; var a21: HttpAuthChallenge = x; var a22: ClientCertRequest = x; var a23: ConsoleMessage = x; var a24: JsAlertResponse = x; var a25: JsConfirmResponse = x; var a26: JsPromptResponse = x; var a27: FindResult = x; var a28: PrintJobController = x; var a29: DownloadStartRequest = x; var a30: PermissionRequest = x; var a31: SafeBrowsingHit = x; var a32: RenderProcessGoneDetail = x; var a33: PlatformWebViewController = x; var a34: PlatformWebViewWidget = x; var a35: AndroidWebViewController = x; var a36: AndroidWebViewWidget = x; var a37: WKWebViewController = x; var a38: WKWebViewWidget = x; var a39: WebViewPlatform = x; var a40: WebViewCookieManager = x; var a41: WebViewPermissionRequest = x; var a42: HttpAuthRequest = x; var a43: ContextMenu = x; var a44: ContextMenuItemData = x; var a45: LoadResourceError = x; var a46: AppWebView = x; var a47: webview_flutter = x; var a48: flutter_inappwebview = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: WebViewController = x; var a1: WebViewWidget = x; var a2: WebView = x; var a3: NavigationDelegate = x; var a4: NavigationRequest = x; var a5: NavigationDecision = x; var a6: JavaScriptChannel = x; var a7: JavaScriptMessage = x; var a8: JavaScriptMode = x; var a9: InAppWebView = x; var a10: InAppWebViewController = x; var a11: InAppWebViewSettings = x; var a12: InAppBrowser = x; var a13: ChromeSafariBrowser = x; var a14: HeadlessInAppWebView = x; var a15: CookieManager = x; var a16: WebStorageManager = x; var a17: WebUri = x; var a18: URLRequest = x; var a19: WebResourceError = x; var a20: WebResourceResponse = x; var a21: HttpAuthChallenge = x; var a22: ClientCertRequest = x; var a23: ConsoleMessage = x; var a24: JsAlertResponse = x; var a25: JsConfirmResponse = x; var a26: JsPromptResponse = x; var a27: FindResult = x; var a28: PrintJobController = x; var a29: DownloadStartRequest = x; var a30: PermissionRequest = x; var a31: SafeBrowsingHit = x; var a32: RenderProcessGoneDetail = x; var a33: PlatformWebViewController = x; var a34: PlatformWebViewWidget = x; var a35: AndroidWebViewController = x; var a36: AndroidWebViewWidget = x; var a37: WKWebViewController = x; var a38: WKWebViewWidget = x; var a39: WebViewPlatform = x; var a40: WebViewCookieManager = x; var a41: WebViewPermissionRequest = x; var a42: HttpAuthRequest = x; var a43: ContextMenu = x; var a44: ContextMenuItemData = x; var a45: LoadResourceError = x; var a46: AppWebView = x; var a47: webview_flutter = x; var a48: flutter_inappwebview = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "WebViewController", "var", "InAppWebView", "var", "var", "true"),
            keywords("var a: WebViewController = f; var b: InAppWebView = c; var c: AppWebView = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: WebViewController = f; var b: InAppWebView = c; var c: AppWebView = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "WebView", "null", "val", "WebViewClient", "null", "val", "WebChromeClient", "null", "val", "WebSettings", "null", "val", "WebResourceRequest", "null", "val", "WebResourceResponse", "null", "val", "WebResourceError", "null", "val", "WebHistoryItem", "null", "val", "WebBackForwardList", "null", "val", "WebMessage", "null", "val", "WebMessagePort", "null", "val", "WebStorage", "null", "val", "WebIconDatabase", "null", "val", "WebViewDatabase", "null", "val", "CookieManager", "null", "val", "CookieSyncManager", "null", "val", "JavascriptInterface", "null", "val", "JsResult", "null", "val", "JsPromptResult", "null", "val", "ValueCallback", "null", "val", "DownloadListener", "null", "val", "WebViewFragment", "null", "val", "CustomTabsIntent", "null", "val", "CustomTabsService", "null", "val", "CustomTabsSession", "null", "val", "CustomTabsCallback", "null", "val", "CustomTabsClient", "null", "val", "WebViewAssetLoader", "null", "val", "WebViewFeature", "null", "val", "WebViewCompat", "null", "val", "WebSettingsCompat", "null", "val", "WebViewClientCompat", "null", "val", "WebChromeClientCompat", "null", "val", "ProxyController", "null", "val", "ProxyConfig", "null", "val", "SafeBrowsingResponseCompat", "null", "val", "WebResourceErrorCompat", "null", "val", "WebMessageCompat", "null", "val", "WebMessagePortCompat", "null", "val", "WebMessageListener", "null", "val", "ScriptHandler", "null", "val", "GeckoView", "null", "val", "GeckoSession", "null", "val", "GeckoRuntime", "null", "val", "GeckoSessionSettings", "null", "val", "GeckoResult", "null", "val", "WebExtension", "null", "val", "WebDriver", "null", "val", "RemoteWebDriver", "null", "val", "ChromeDriver", "null", "val", "FirefoxDriver", "null", "val", "EdgeDriver", "null", "val", "SafariDriver", "null", "val", "WebElement", "null", "val", "WebDriverWait", "null", "val", "ExpectedConditions", "null", "val", "Capabilities", "null", "val", "DesiredCapabilities", "null", "val", "ChromeOptions", "null", "val", "FirefoxOptions", "null", "val", "EdgeOptions", "null", "val", "SafariOptions", "null", "val", "JavascriptExecutor", "null", "val", "TakesScreenshot", "null", "val", "SearchContext", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: WebView = null; val a1: WebViewClient = null; val a2: WebChromeClient = null; val a3: WebSettings = null; val a4: WebResourceRequest = null; val a5: WebResourceResponse = null; val a6: WebResourceError = null; val a7: WebHistoryItem = null; val a8: WebBackForwardList = null; val a9: WebMessage = null; val a10: WebMessagePort = null; val a11: WebStorage = null; val a12: WebIconDatabase = null; val a13: WebViewDatabase = null; val a14: CookieManager = null; val a15: CookieSyncManager = null; val a16: JavascriptInterface = null; val a17: JsResult = null; val a18: JsPromptResult = null; val a19: ValueCallback = null; val a20: DownloadListener = null; val a21: WebViewFragment = null; val a22: CustomTabsIntent = null; val a23: CustomTabsService = null; val a24: CustomTabsSession = null; val a25: CustomTabsCallback = null; val a26: CustomTabsClient = null; val a27: WebViewAssetLoader = null; val a28: WebViewFeature = null; val a29: WebViewCompat = null; val a30: WebSettingsCompat = null; val a31: WebViewClientCompat = null; val a32: WebChromeClientCompat = null; val a33: ProxyController = null; val a34: ProxyConfig = null; val a35: SafeBrowsingResponseCompat = null; val a36: WebResourceErrorCompat = null; val a37: WebMessageCompat = null; val a38: WebMessagePortCompat = null; val a39: WebMessageListener = null; val a40: ScriptHandler = null; val a41: GeckoView = null; val a42: GeckoSession = null; val a43: GeckoRuntime = null; val a44: GeckoSessionSettings = null; val a45: GeckoResult = null; val a46: WebExtension = null; val a47: WebDriver = null; val a48: RemoteWebDriver = null; val a49: ChromeDriver = null; val a50: FirefoxDriver = null; val a51: EdgeDriver = null; val a52: SafariDriver = null; val a53: WebElement = null; val a54: WebDriverWait = null; val a55: ExpectedConditions = null; val a56: Capabilities = null; val a57: DesiredCapabilities = null; val a58: ChromeOptions = null; val a59: FirefoxOptions = null; val a60: EdgeOptions = null; val a61: SafariOptions = null; val a62: JavascriptExecutor = null; val a63: TakesScreenshot = null; val a64: SearchContext = null; val a65: AppWebView = null; val a66: android = null; val a67: webkit = null; val a68: selenium = null; val a69: By = null; val a70: Cookie = null; val a71: Actions = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: WebView = null; val a1: WebViewClient = null; val a2: WebChromeClient = null; val a3: WebSettings = null; val a4: WebResourceRequest = null; val a5: WebResourceResponse = null; val a6: WebResourceError = null; val a7: WebHistoryItem = null; val a8: WebBackForwardList = null; val a9: WebMessage = null; val a10: WebMessagePort = null; val a11: WebStorage = null; val a12: WebIconDatabase = null; val a13: WebViewDatabase = null; val a14: CookieManager = null; val a15: CookieSyncManager = null; val a16: JavascriptInterface = null; val a17: JsResult = null; val a18: JsPromptResult = null; val a19: ValueCallback = null; val a20: DownloadListener = null; val a21: WebViewFragment = null; val a22: CustomTabsIntent = null; val a23: CustomTabsService = null; val a24: CustomTabsSession = null; val a25: CustomTabsCallback = null; val a26: CustomTabsClient = null; val a27: WebViewAssetLoader = null; val a28: WebViewFeature = null; val a29: WebViewCompat = null; val a30: WebSettingsCompat = null; val a31: WebViewClientCompat = null; val a32: WebChromeClientCompat = null; val a33: ProxyController = null; val a34: ProxyConfig = null; val a35: SafeBrowsingResponseCompat = null; val a36: WebResourceErrorCompat = null; val a37: WebMessageCompat = null; val a38: WebMessagePortCompat = null; val a39: WebMessageListener = null; val a40: ScriptHandler = null; val a41: GeckoView = null; val a42: GeckoSession = null; val a43: GeckoRuntime = null; val a44: GeckoSessionSettings = null; val a45: GeckoResult = null; val a46: WebExtension = null; val a47: WebDriver = null; val a48: RemoteWebDriver = null; val a49: ChromeDriver = null; val a50: FirefoxDriver = null; val a51: EdgeDriver = null; val a52: SafariDriver = null; val a53: WebElement = null; val a54: WebDriverWait = null; val a55: ExpectedConditions = null; val a56: Capabilities = null; val a57: DesiredCapabilities = null; val a58: ChromeOptions = null; val a59: FirefoxOptions = null; val a60: EdgeOptions = null; val a61: SafariOptions = null; val a62: JavascriptExecutor = null; val a63: TakesScreenshot = null; val a64: SearchContext = null; val a65: AppWebView = null; val a66: android = null; val a67: webkit = null; val a68: selenium = null; val a69: By = null; val a70: Cookie = null; val a71: Actions = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "WebView", "null", "val", "WebDriver", "null", "val", "true"),
            keywords("val a: WebView = null; val b: WebDriver = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: WebView = null; val b: WebDriver = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("WebView2", "null", "CoreWebView2", "null", "CoreWebView2Environment", "null", "CoreWebView2Controller", "null", "CoreWebView2Settings", "null", "CoreWebView2Profile", "null", "CoreWebView2Cookie", "null", "CoreWebView2CookieManager", "null", "CoreWebView2NavigationStartingEventArgs", "null", "CoreWebView2NavigationCompletedEventArgs", "null", "CoreWebView2WebMessageReceivedEventArgs", "null", "CoreWebView2WebResourceRequestedEventArgs", "null", "CoreWebView2WebResourceRequest", "null", "CoreWebView2WebResourceResponse", "null", "CoreWebView2WebResourceResponseView", "null", "CoreWebView2HistoryChangedEventArgs", "null", "CoreWebView2SourceChangedEventArgs", "null", "CoreWebView2DocumentTitleChangedEventArgs", "null", "CoreWebView2NewWindowRequestedEventArgs", "null", "CoreWebView2WindowCloseRequestedEventArgs", "null", "CoreWebView2PermissionRequestedEventArgs", "null", "CoreWebView2ScriptDialogOpeningEventArgs", "null", "CoreWebView2ContextMenuRequestedEventArgs", "null", "CoreWebView2DownloadStartingEventArgs", "null", "CoreWebView2DownloadOperation", "null", "CoreWebView2Frame", "null", "CoreWebView2FrameInfo", "null", "CoreWebView2ProcessFailedEventArgs", "null", "CoreWebView2DevToolsProtocolEventReceiver", "null", "CoreWebView2CreationProperties", "null", "CoreWebView2EnvironmentOptions", "null", "CoreWebView2ControllerOptions", "null", "CoreWebView2CompositionController", "null", "CoreWebView2PointerInfo", "null", "WebView", "null", "WebViewSource", "null", "HtmlWebViewSource", "null", "UrlWebViewSource", "null", "IWebDriver", "null", "RemoteWebDriver", "null", "ChromeDriver", "null", "FirefoxDriver", "null", "EdgeDriver", "null", "SafariDriver", "null", "IWebElement", "null", "WebDriverWait", "null", "ChromeOptions", "null", "FirefoxOptions", "null", "EdgeOptions", "null", "SafariOptions", "null", "DriverOptions", "null", "IJavaScriptExecutor", "null", "ITakesScreenshot", "null", "IAlert", "null", "ICookieJar", "null", "INavigation", "null", "IOptions", "null", "ITargetLocator", "null", "PageLoadStrategy", "null", "WebDriverException", "null", "NoSuchElementException", "null", "null", "null", "null", "null", "bool", "true"),
            keywords("WebView2 a0 = null; CoreWebView2 a1 = null; CoreWebView2Environment a2 = null; CoreWebView2Controller a3 = null; CoreWebView2Settings a4 = null; CoreWebView2Profile a5 = null; CoreWebView2Cookie a6 = null; CoreWebView2CookieManager a7 = null; CoreWebView2NavigationStartingEventArgs a8 = null; CoreWebView2NavigationCompletedEventArgs a9 = null; CoreWebView2WebMessageReceivedEventArgs a10 = null; CoreWebView2WebResourceRequestedEventArgs a11 = null; CoreWebView2WebResourceRequest a12 = null; CoreWebView2WebResourceResponse a13 = null; CoreWebView2WebResourceResponseView a14 = null; CoreWebView2HistoryChangedEventArgs a15 = null; CoreWebView2SourceChangedEventArgs a16 = null; CoreWebView2DocumentTitleChangedEventArgs a17 = null; CoreWebView2NewWindowRequestedEventArgs a18 = null; CoreWebView2WindowCloseRequestedEventArgs a19 = null; CoreWebView2PermissionRequestedEventArgs a20 = null; CoreWebView2ScriptDialogOpeningEventArgs a21 = null; CoreWebView2ContextMenuRequestedEventArgs a22 = null; CoreWebView2DownloadStartingEventArgs a23 = null; CoreWebView2DownloadOperation a24 = null; CoreWebView2Frame a25 = null; CoreWebView2FrameInfo a26 = null; CoreWebView2ProcessFailedEventArgs a27 = null; CoreWebView2DevToolsProtocolEventReceiver a28 = null; CoreWebView2CreationProperties a29 = null; CoreWebView2EnvironmentOptions a30 = null; CoreWebView2ControllerOptions a31 = null; CoreWebView2CompositionController a32 = null; CoreWebView2PointerInfo a33 = null; WebView a34 = null; WebViewSource a35 = null; HtmlWebViewSource a36 = null; UrlWebViewSource a37 = null; IWebDriver a38 = null; RemoteWebDriver a39 = null; ChromeDriver a40 = null; FirefoxDriver a41 = null; EdgeDriver a42 = null; SafariDriver a43 = null; IWebElement a44 = null; WebDriverWait a45 = null; ChromeOptions a46 = null; FirefoxOptions a47 = null; EdgeOptions a48 = null; SafariOptions a49 = null; DriverOptions a50 = null; IJavaScriptExecutor a51 = null; ITakesScreenshot a52 = null; IAlert a53 = null; ICookieJar a54 = null; INavigation a55 = null; IOptions a56 = null; ITargetLocator a57 = null; PageLoadStrategy a58 = null; WebDriverException a59 = null; NoSuchElementException a60 = null; AppWebView a61 = null; Microsoft a62 = null; WebView2Loader a63 = null; OpenQA a64 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("WebView2 a0 = null; CoreWebView2 a1 = null; CoreWebView2Environment a2 = null; CoreWebView2Controller a3 = null; CoreWebView2Settings a4 = null; CoreWebView2Profile a5 = null; CoreWebView2Cookie a6 = null; CoreWebView2CookieManager a7 = null; CoreWebView2NavigationStartingEventArgs a8 = null; CoreWebView2NavigationCompletedEventArgs a9 = null; CoreWebView2WebMessageReceivedEventArgs a10 = null; CoreWebView2WebResourceRequestedEventArgs a11 = null; CoreWebView2WebResourceRequest a12 = null; CoreWebView2WebResourceResponse a13 = null; CoreWebView2WebResourceResponseView a14 = null; CoreWebView2HistoryChangedEventArgs a15 = null; CoreWebView2SourceChangedEventArgs a16 = null; CoreWebView2DocumentTitleChangedEventArgs a17 = null; CoreWebView2NewWindowRequestedEventArgs a18 = null; CoreWebView2WindowCloseRequestedEventArgs a19 = null; CoreWebView2PermissionRequestedEventArgs a20 = null; CoreWebView2ScriptDialogOpeningEventArgs a21 = null; CoreWebView2ContextMenuRequestedEventArgs a22 = null; CoreWebView2DownloadStartingEventArgs a23 = null; CoreWebView2DownloadOperation a24 = null; CoreWebView2Frame a25 = null; CoreWebView2FrameInfo a26 = null; CoreWebView2ProcessFailedEventArgs a27 = null; CoreWebView2DevToolsProtocolEventReceiver a28 = null; CoreWebView2CreationProperties a29 = null; CoreWebView2EnvironmentOptions a30 = null; CoreWebView2ControllerOptions a31 = null; CoreWebView2CompositionController a32 = null; CoreWebView2PointerInfo a33 = null; WebView a34 = null; WebViewSource a35 = null; HtmlWebViewSource a36 = null; UrlWebViewSource a37 = null; IWebDriver a38 = null; RemoteWebDriver a39 = null; ChromeDriver a40 = null; FirefoxDriver a41 = null; EdgeDriver a42 = null; SafariDriver a43 = null; IWebElement a44 = null; WebDriverWait a45 = null; ChromeOptions a46 = null; FirefoxOptions a47 = null; EdgeOptions a48 = null; SafariOptions a49 = null; DriverOptions a50 = null; IJavaScriptExecutor a51 = null; ITakesScreenshot a52 = null; IAlert a53 = null; ICookieJar a54 = null; INavigation a55 = null; IOptions a56 = null; ITargetLocator a57 = null; PageLoadStrategy a58 = null; WebDriverException a59 = null; NoSuchElementException a60 = null; AppWebView a61 = null; Microsoft a62 = null; WebView2Loader a63 = null; OpenQA a64 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("WebView2", "null", "CoreWebView2", "null", "bool", "true"),
            keywords("WebView2 a = null; CoreWebView2 b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("WebView2 a = null; CoreWebView2 b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("WebView", "null", "WebViewClient", "null", "WebChromeClient", "null", "WebSettings", "null", "WebResourceRequest", "null", "WebResourceResponse", "null", "WebResourceError", "null", "WebHistoryItem", "null", "WebBackForwardList", "null", "WebMessage", "null", "WebMessagePort", "null", "WebStorage", "null", "WebIconDatabase", "null", "WebViewDatabase", "null", "CookieManager", "null", "CookieSyncManager", "null", "JavascriptInterface", "null", "JsResult", "null", "JsPromptResult", "null", "ValueCallback", "null", "DownloadListener", "null", "WebViewFragment", "null", "CustomTabsIntent", "null", "CustomTabsService", "null", "CustomTabsSession", "null", "CustomTabsCallback", "null", "CustomTabsClient", "null", "WebViewAssetLoader", "null", "WebViewFeature", "null", "WebViewCompat", "null", "WebSettingsCompat", "null", "WebViewClientCompat", "null", "WebChromeClientCompat", "null", "ProxyController", "null", "ProxyConfig", "null", "SafeBrowsingResponseCompat", "null", "WebResourceErrorCompat", "null", "WebMessageCompat", "null", "WebMessagePortCompat", "null", "WebMessageListener", "null", "ScriptHandler", "null", "GeckoView", "null", "GeckoSession", "null", "GeckoRuntime", "null", "GeckoSessionSettings", "null", "GeckoResult", "null", "WebExtension", "null", "WebDriver", "null", "RemoteWebDriver", "null", "ChromeDriver", "null", "FirefoxDriver", "null", "EdgeDriver", "null", "SafariDriver", "null", "WebElement", "null", "WebDriverWait", "null", "ExpectedConditions", "null", "Capabilities", "null", "DesiredCapabilities", "null", "ChromeOptions", "null", "FirefoxOptions", "null", "EdgeOptions", "null", "SafariOptions", "null", "JavascriptExecutor", "null", "TakesScreenshot", "null", "SearchContext", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("WebView a0 = null; WebViewClient a1 = null; WebChromeClient a2 = null; WebSettings a3 = null; WebResourceRequest a4 = null; WebResourceResponse a5 = null; WebResourceError a6 = null; WebHistoryItem a7 = null; WebBackForwardList a8 = null; WebMessage a9 = null; WebMessagePort a10 = null; WebStorage a11 = null; WebIconDatabase a12 = null; WebViewDatabase a13 = null; CookieManager a14 = null; CookieSyncManager a15 = null; JavascriptInterface a16 = null; JsResult a17 = null; JsPromptResult a18 = null; ValueCallback a19 = null; DownloadListener a20 = null; WebViewFragment a21 = null; CustomTabsIntent a22 = null; CustomTabsService a23 = null; CustomTabsSession a24 = null; CustomTabsCallback a25 = null; CustomTabsClient a26 = null; WebViewAssetLoader a27 = null; WebViewFeature a28 = null; WebViewCompat a29 = null; WebSettingsCompat a30 = null; WebViewClientCompat a31 = null; WebChromeClientCompat a32 = null; ProxyController a33 = null; ProxyConfig a34 = null; SafeBrowsingResponseCompat a35 = null; WebResourceErrorCompat a36 = null; WebMessageCompat a37 = null; WebMessagePortCompat a38 = null; WebMessageListener a39 = null; ScriptHandler a40 = null; GeckoView a41 = null; GeckoSession a42 = null; GeckoRuntime a43 = null; GeckoSessionSettings a44 = null; GeckoResult a45 = null; WebExtension a46 = null; WebDriver a47 = null; RemoteWebDriver a48 = null; ChromeDriver a49 = null; FirefoxDriver a50 = null; EdgeDriver a51 = null; SafariDriver a52 = null; WebElement a53 = null; WebDriverWait a54 = null; ExpectedConditions a55 = null; Capabilities a56 = null; DesiredCapabilities a57 = null; ChromeOptions a58 = null; FirefoxOptions a59 = null; EdgeOptions a60 = null; SafariOptions a61 = null; JavascriptExecutor a62 = null; TakesScreenshot a63 = null; SearchContext a64 = null; AppWebView a65 = null; android a66 = null; webkit a67 = null; selenium a68 = null; By a69 = null; Cookie a70 = null; Actions a71 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("WebView a0 = null; WebViewClient a1 = null; WebChromeClient a2 = null; WebSettings a3 = null; WebResourceRequest a4 = null; WebResourceResponse a5 = null; WebResourceError a6 = null; WebHistoryItem a7 = null; WebBackForwardList a8 = null; WebMessage a9 = null; WebMessagePort a10 = null; WebStorage a11 = null; WebIconDatabase a12 = null; WebViewDatabase a13 = null; CookieManager a14 = null; CookieSyncManager a15 = null; JavascriptInterface a16 = null; JsResult a17 = null; JsPromptResult a18 = null; ValueCallback a19 = null; DownloadListener a20 = null; WebViewFragment a21 = null; CustomTabsIntent a22 = null; CustomTabsService a23 = null; CustomTabsSession a24 = null; CustomTabsCallback a25 = null; CustomTabsClient a26 = null; WebViewAssetLoader a27 = null; WebViewFeature a28 = null; WebViewCompat a29 = null; WebSettingsCompat a30 = null; WebViewClientCompat a31 = null; WebChromeClientCompat a32 = null; ProxyController a33 = null; ProxyConfig a34 = null; SafeBrowsingResponseCompat a35 = null; WebResourceErrorCompat a36 = null; WebMessageCompat a37 = null; WebMessagePortCompat a38 = null; WebMessageListener a39 = null; ScriptHandler a40 = null; GeckoView a41 = null; GeckoSession a42 = null; GeckoRuntime a43 = null; GeckoSessionSettings a44 = null; GeckoResult a45 = null; WebExtension a46 = null; WebDriver a47 = null; RemoteWebDriver a48 = null; ChromeDriver a49 = null; FirefoxDriver a50 = null; EdgeDriver a51 = null; SafariDriver a52 = null; WebElement a53 = null; WebDriverWait a54 = null; ExpectedConditions a55 = null; Capabilities a56 = null; DesiredCapabilities a57 = null; ChromeOptions a58 = null; FirefoxOptions a59 = null; EdgeOptions a60 = null; SafariOptions a61 = null; JavascriptExecutor a62 = null; TakesScreenshot a63 = null; SearchContext a64 = null; AppWebView a65 = null; android a66 = null; webkit a67 = null; selenium a68 = null; By a69 = null; Cookie a70 = null; Actions a71 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("WebView", "null", "WebDriver", "null", "def", "true"),
            keywords("WebView a = null; WebDriver b = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("WebView a = null; WebDriver b = null; def y = true", SyntaxLanguage.GROOVY)
        )
    }

    @Test
    fun web324ObjcHtmlPythonConfirm() {
        // v0.1.324 WebView and browser audit: ObjC WKWebView and UIWebView dye; HTML embed and object and type dye as before, Python WebDriver stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("WKWebView", "nil", "UIWebView", "nil", "WKWebViewConfiguration", "nil", "WKUserContentController", "nil", "WKUserScript", "nil", "WKScriptMessage", "nil", "WKNavigation", "nil", "WKNavigationAction", "nil", "WKNavigationResponse", "nil", "WKFrameInfo", "nil", "WKWindowFeatures", "nil", "WKPreferences", "nil", "WKWebpagePreferences", "nil", "WKWebsiteDataStore", "nil", "WKHTTPCookieStore", "nil", "WKBackForwardList", "nil", "WKBackForwardListItem", "nil", "WKDownload", "nil", "WKFindConfiguration", "nil", "WKFindResult", "nil", "SFSafariViewController", "nil", "ASWebAuthenticationSession", "nil", "WKContentWorld", "nil", "WKSecurityOrigin", "nil", "WKOpenPanelParameters", "nil", "WKNavigationDelegate", "nil", "WKUIDelegate", "nil", "WKScriptMessageHandler", "nil", "WKDownloadDelegate", "nil", "SFSafariViewControllerDelegate", "nil", "WKURLSchemeHandler", "nil", "WKWebsiteDataRecord", "nil", "SFContentBlockerManager", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("WKWebView *a0 = nil; UIWebView *a1 = nil; WKWebViewConfiguration *a2 = nil; WKUserContentController *a3 = nil; WKUserScript *a4 = nil; WKScriptMessage *a5 = nil; WKNavigation *a6 = nil; WKNavigationAction *a7 = nil; WKNavigationResponse *a8 = nil; WKFrameInfo *a9 = nil; WKWindowFeatures *a10 = nil; WKPreferences *a11 = nil; WKWebpagePreferences *a12 = nil; WKWebsiteDataStore *a13 = nil; WKHTTPCookieStore *a14 = nil; WKBackForwardList *a15 = nil; WKBackForwardListItem *a16 = nil; WKDownload *a17 = nil; WKFindConfiguration *a18 = nil; WKFindResult *a19 = nil; SFSafariViewController *a20 = nil; ASWebAuthenticationSession *a21 = nil; WKContentWorld *a22 = nil; WKSecurityOrigin *a23 = nil; WKOpenPanelParameters *a24 = nil; WKNavigationDelegate *a25 = nil; WKUIDelegate *a26 = nil; WKScriptMessageHandler *a27 = nil; WKDownloadDelegate *a28 = nil; SFSafariViewControllerDelegate *a29 = nil; WKURLSchemeHandler *a30 = nil; WKWebsiteDataRecord *a31 = nil; SFContentBlockerManager *a32 = nil; AppWebView *a33 = nil; WebKit *a34 = nil; SafariServices *a35 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("WKWebView *a0 = nil; UIWebView *a1 = nil; WKWebViewConfiguration *a2 = nil; WKUserContentController *a3 = nil; WKUserScript *a4 = nil; WKScriptMessage *a5 = nil; WKNavigation *a6 = nil; WKNavigationAction *a7 = nil; WKNavigationResponse *a8 = nil; WKFrameInfo *a9 = nil; WKWindowFeatures *a10 = nil; WKPreferences *a11 = nil; WKWebpagePreferences *a12 = nil; WKWebsiteDataStore *a13 = nil; WKHTTPCookieStore *a14 = nil; WKBackForwardList *a15 = nil; WKBackForwardListItem *a16 = nil; WKDownload *a17 = nil; WKFindConfiguration *a18 = nil; WKFindResult *a19 = nil; SFSafariViewController *a20 = nil; ASWebAuthenticationSession *a21 = nil; WKContentWorld *a22 = nil; WKSecurityOrigin *a23 = nil; WKOpenPanelParameters *a24 = nil; WKNavigationDelegate *a25 = nil; WKUIDelegate *a26 = nil; WKScriptMessageHandler *a27 = nil; WKDownloadDelegate *a28 = nil; SFSafariViewControllerDelegate *a29 = nil; WKURLSchemeHandler *a30 = nil; WKWebsiteDataRecord *a31 = nil; SFContentBlockerManager *a32 = nil; AppWebView *a33 = nil; WebKit *a34 = nil; SafariServices *a35 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("WKWebView", "nil", "UIWebView", "nil", "BOOL", "YES"),
            keywords("WKWebView *a = nil; UIWebView *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("WKWebView *a = nil; UIWebView *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("<embed", "type", "<object", "data", "</object", "<script", "</script"),
            keywords("<embed type=\"application/pdf\"><object data=\"x.pdf\"></object><script>const a = window;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"application/pdf\"", "\"x.pdf\""),
            strings("<embed type=\"application/pdf\"><object data=\"x.pdf\"></object><script>const a = window;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<embed", "type"),
            keywords("<embed type=\"application/pdf\">", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"application/pdf\""),
            strings("<embed type=\"application/pdf\">", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("from", "import", "from", "import", "True"),
            keywords("from selenium.webdriver import Chrome\nfrom playwright.sync_api import sync_playwright\ndriver = WebDriver\nbrowser = Browser\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("from selenium.webdriver import Chrome\nfrom playwright.sync_api import sync_playwright\ndriver = WebDriver\nbrowser = Browser\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("driver = WebDriver\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("driver = WebDriver\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: WebView = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: WebView = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 324\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 324\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 324\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 324\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = WebView\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = WebView\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 324; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 324; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 324\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 324\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 324\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 324\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 324; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 324; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 324; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 324; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("WebView true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("WebView true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("WebView true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("WebView true", SyntaxLanguage.PLAIN)
        )
    }
}
