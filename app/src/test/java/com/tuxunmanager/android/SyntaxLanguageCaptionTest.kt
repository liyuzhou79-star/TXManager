package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageCaptionTest: caption audit tests
 * in v0.1.423 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageCaptionTest {

    @Test
    fun caption423KotlinJavaScala() {
        // v0.1.423 caption audit: Kotlin CaptioningManager and getCaptionStyle, Java CaptioningChangeListener, Scala CaptioningManager, MediaPlayer dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "MediaPlayer", "val", "SubtitleView", "val", "CueGroup", "val", "TextTrack", "val", "SubtitleTrack", "val", "selectTrack", "val", "Builder", "val", "CaptioningManager", "val", "CaptionStyle", "val", "CaptioningChangeListener", "val", "getCaptionStyle", "val", "getRawCaptionStyle", "val", "captionStyle", "val", "rawCaptionStyle", "val", "addCaptioningChangeListener", "val", "removeCaptioningChangeListener", "val", "onEnabledChanged", "val", "onCaptionStyleChanged", "val", "onLocaleChanged", "val", "onFontScaleChanged", "val", "getFontScale", "val", "fontScale", "val", "EDGE_TYPE_NONE", "val", "EDGE_TYPE_OUTLINE", "val", "EDGE_TYPE_DROP_SHADOW", "val", "EDGE_TYPE_RAISED", "val", "EDGE_TYPE_DEPRESSED", "val", "COLOR_UNSPECIFIED", "val", "foregroundColor", "val", "backgroundColor", "val", "edgeType", "val", "edgeColor", "val", "windowColor", "val", "TimedText", "val", "OnTimedTextListener", "val", "addTimedTextSource", "val", "onTimedText", "val", "MEDIA_TRACK_TYPE_TIMEDTEXT", "val", "MEDIA_TRACK_TYPE_SUBTITLE", "val", "deselectTrack", "val", "getSelectedTrack", "val", "getTrackInfo", "val", "ACCESSIBILITY_CAPTIONING_ENABLED", "val", "ACCESSIBILITY_CAPTIONING_LOCALE", "val", "ACCESSIBILITY_CAPTIONING_FONT_SCALE", "val", "ACCESSIBILITY_CAPTIONING_PRESET", "val", "ACCESSIBILITY_CAPTIONING_BACKGROUND_COLOR", "val", "ACCESSIBILITY_CAPTIONING_FOREGROUND_COLOR", "val", "ACCESSIBILITY_CAPTIONING_EDGE_TYPE", "val", "ACCESSIBILITY_CAPTIONING_EDGE_COLOR", "val", "ACCESSIBILITY_CAPTIONING_WINDOW_COLOR", "val", "ACCESSIBILITY_CAPTIONING_TYPEFACE", "val", "SubtitleConfiguration", "val", "SubtitleParser", "val", "DefaultSubtitleParserFactory", "val", "WebvttParser", "val", "TtmlParser", "val", "SubripParser", "val", "SsaParser", "val", "Mp4WebvttParser", "val", "Tx3gParser", "val", "Cea608Parser", "val", "Cea708Parser", "val", "CaptionStyleCompat", "val", "TextOutput", "val", "onCues", "val", "TEXT_VTT", "val", "APPLICATION_TTML", "val", "APPLICATION_MP4VTT", "val", "APPLICATION_SUBRIP", "val", "APPLICATION_TX3G", "val", "APPLICATION_CEA608", "val", "APPLICATION_CEA708", "val", "APPLICATION_DVBSUBS", "val", "APPLICATION_PGS", "val", "APPLICATION_VOBSUB", "val", "APPLICATION_SSA", "val", "ROLE_FLAG_CAPTION", "val", "ROLE_FLAG_SUBTITLE", "val", "SELECTION_FLAG_FORCED", "val", "WebVTT", "val", "TTML", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: MediaPlayer = x; val a1: SubtitleView = x; val a2: CueGroup = x; val a3: TextTrack = x; val a4: SubtitleTrack = x; val a5: selectTrack = x; val a6: Builder = x; val a7: CaptioningManager = x; val a8: CaptionStyle = x; val a9: CaptioningChangeListener = x; val a10: getCaptionStyle = x; val a11: getRawCaptionStyle = x; val a12: captionStyle = x; val a13: rawCaptionStyle = x; val a14: addCaptioningChangeListener = x; val a15: removeCaptioningChangeListener = x; val a16: onEnabledChanged = x; val a17: onCaptionStyleChanged = x; val a18: onLocaleChanged = x; val a19: onFontScaleChanged = x; val a20: getFontScale = x; val a21: fontScale = x; val a22: EDGE_TYPE_NONE = x; val a23: EDGE_TYPE_OUTLINE = x; val a24: EDGE_TYPE_DROP_SHADOW = x; val a25: EDGE_TYPE_RAISED = x; val a26: EDGE_TYPE_DEPRESSED = x; val a27: COLOR_UNSPECIFIED = x; val a28: foregroundColor = x; val a29: backgroundColor = x; val a30: edgeType = x; val a31: edgeColor = x; val a32: windowColor = x; val a33: TimedText = x; val a34: OnTimedTextListener = x; val a35: addTimedTextSource = x; val a36: onTimedText = x; val a37: MEDIA_TRACK_TYPE_TIMEDTEXT = x; val a38: MEDIA_TRACK_TYPE_SUBTITLE = x; val a39: deselectTrack = x; val a40: getSelectedTrack = x; val a41: getTrackInfo = x; val a42: ACCESSIBILITY_CAPTIONING_ENABLED = x; val a43: ACCESSIBILITY_CAPTIONING_LOCALE = x; val a44: ACCESSIBILITY_CAPTIONING_FONT_SCALE = x; val a45: ACCESSIBILITY_CAPTIONING_PRESET = x; val a46: ACCESSIBILITY_CAPTIONING_BACKGROUND_COLOR = x; val a47: ACCESSIBILITY_CAPTIONING_FOREGROUND_COLOR = x; val a48: ACCESSIBILITY_CAPTIONING_EDGE_TYPE = x; val a49: ACCESSIBILITY_CAPTIONING_EDGE_COLOR = x; val a50: ACCESSIBILITY_CAPTIONING_WINDOW_COLOR = x; val a51: ACCESSIBILITY_CAPTIONING_TYPEFACE = x; val a52: SubtitleConfiguration = x; val a53: SubtitleParser = x; val a54: DefaultSubtitleParserFactory = x; val a55: WebvttParser = x; val a56: TtmlParser = x; val a57: SubripParser = x; val a58: SsaParser = x; val a59: Mp4WebvttParser = x; val a60: Tx3gParser = x; val a61: Cea608Parser = x; val a62: Cea708Parser = x; val a63: CaptionStyleCompat = x; val a64: TextOutput = x; val a65: onCues = x; val a66: TEXT_VTT = x; val a67: APPLICATION_TTML = x; val a68: APPLICATION_MP4VTT = x; val a69: APPLICATION_SUBRIP = x; val a70: APPLICATION_TX3G = x; val a71: APPLICATION_CEA608 = x; val a72: APPLICATION_CEA708 = x; val a73: APPLICATION_DVBSUBS = x; val a74: APPLICATION_PGS = x; val a75: APPLICATION_VOBSUB = x; val a76: APPLICATION_SSA = x; val a77: ROLE_FLAG_CAPTION = x; val a78: ROLE_FLAG_SUBTITLE = x; val a79: SELECTION_FLAG_FORCED = x; val a80: WebVTT = x; val a81: TTML = x; val a82: caption = x; val a83: subtitle = x; val a84: track = x; val a85: locale = x; val a86: android = x; val a87: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MediaPlayer = x; val a1: SubtitleView = x; val a2: CueGroup = x; val a3: TextTrack = x; val a4: SubtitleTrack = x; val a5: selectTrack = x; val a6: Builder = x; val a7: CaptioningManager = x; val a8: CaptionStyle = x; val a9: CaptioningChangeListener = x; val a10: getCaptionStyle = x; val a11: getRawCaptionStyle = x; val a12: captionStyle = x; val a13: rawCaptionStyle = x; val a14: addCaptioningChangeListener = x; val a15: removeCaptioningChangeListener = x; val a16: onEnabledChanged = x; val a17: onCaptionStyleChanged = x; val a18: onLocaleChanged = x; val a19: onFontScaleChanged = x; val a20: getFontScale = x; val a21: fontScale = x; val a22: EDGE_TYPE_NONE = x; val a23: EDGE_TYPE_OUTLINE = x; val a24: EDGE_TYPE_DROP_SHADOW = x; val a25: EDGE_TYPE_RAISED = x; val a26: EDGE_TYPE_DEPRESSED = x; val a27: COLOR_UNSPECIFIED = x; val a28: foregroundColor = x; val a29: backgroundColor = x; val a30: edgeType = x; val a31: edgeColor = x; val a32: windowColor = x; val a33: TimedText = x; val a34: OnTimedTextListener = x; val a35: addTimedTextSource = x; val a36: onTimedText = x; val a37: MEDIA_TRACK_TYPE_TIMEDTEXT = x; val a38: MEDIA_TRACK_TYPE_SUBTITLE = x; val a39: deselectTrack = x; val a40: getSelectedTrack = x; val a41: getTrackInfo = x; val a42: ACCESSIBILITY_CAPTIONING_ENABLED = x; val a43: ACCESSIBILITY_CAPTIONING_LOCALE = x; val a44: ACCESSIBILITY_CAPTIONING_FONT_SCALE = x; val a45: ACCESSIBILITY_CAPTIONING_PRESET = x; val a46: ACCESSIBILITY_CAPTIONING_BACKGROUND_COLOR = x; val a47: ACCESSIBILITY_CAPTIONING_FOREGROUND_COLOR = x; val a48: ACCESSIBILITY_CAPTIONING_EDGE_TYPE = x; val a49: ACCESSIBILITY_CAPTIONING_EDGE_COLOR = x; val a50: ACCESSIBILITY_CAPTIONING_WINDOW_COLOR = x; val a51: ACCESSIBILITY_CAPTIONING_TYPEFACE = x; val a52: SubtitleConfiguration = x; val a53: SubtitleParser = x; val a54: DefaultSubtitleParserFactory = x; val a55: WebvttParser = x; val a56: TtmlParser = x; val a57: SubripParser = x; val a58: SsaParser = x; val a59: Mp4WebvttParser = x; val a60: Tx3gParser = x; val a61: Cea608Parser = x; val a62: Cea708Parser = x; val a63: CaptionStyleCompat = x; val a64: TextOutput = x; val a65: onCues = x; val a66: TEXT_VTT = x; val a67: APPLICATION_TTML = x; val a68: APPLICATION_MP4VTT = x; val a69: APPLICATION_SUBRIP = x; val a70: APPLICATION_TX3G = x; val a71: APPLICATION_CEA608 = x; val a72: APPLICATION_CEA708 = x; val a73: APPLICATION_DVBSUBS = x; val a74: APPLICATION_PGS = x; val a75: APPLICATION_VOBSUB = x; val a76: APPLICATION_SSA = x; val a77: ROLE_FLAG_CAPTION = x; val a78: ROLE_FLAG_SUBTITLE = x; val a79: SELECTION_FLAG_FORCED = x; val a80: WebVTT = x; val a81: TTML = x; val a82: caption = x; val a83: subtitle = x; val a84: track = x; val a85: locale = x; val a86: android = x; val a87: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "getLocale", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "Builder", "val", "true"),
            keywords("val a0: isEnabled = x; val a1: getLocale = x; val a2: Caption = x; val a3: CaptionRegion = x; val a4: CaptionWindow = x; val a5: LiveCaption = x; val a6: ClosedCaption = x; val a7: closedCaptions = x; val a8: subtitles = x; val a9: captions = x; val a10: liveCaptions = x; val a11: accessibilityCaptions = x; val a12: setCaptionStyle = x; val a13: userStyle = x; val a14: getTextTracks = x; val a15: getTimedTextTracks = x; val a16: addTextTrack = x; val a17: onSystemUiVisibilityChanged = x; val a18: SRT = x; val a19: createFromCaptionStyle = x; val a20: setCues = x; val a21: getCues = x; val a22: activeCues = x; val a23: cuechange = x; val a24: TextTrackCue = x; val a25: VTTCue = x; val a26: typeface = x; val a27: preset = x; val a28: caption = x; val a29: subtitle = x; val a30: track = x; val a31: locale = x; val a32: android = x; val a33: androidx = x; val a34: Builder = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: isEnabled = x; val a1: getLocale = x; val a2: Caption = x; val a3: CaptionRegion = x; val a4: CaptionWindow = x; val a5: LiveCaption = x; val a6: ClosedCaption = x; val a7: closedCaptions = x; val a8: subtitles = x; val a9: captions = x; val a10: liveCaptions = x; val a11: accessibilityCaptions = x; val a12: setCaptionStyle = x; val a13: userStyle = x; val a14: getTextTracks = x; val a15: getTimedTextTracks = x; val a16: addTextTrack = x; val a17: onSystemUiVisibilityChanged = x; val a18: SRT = x; val a19: createFromCaptionStyle = x; val a20: setCues = x; val a21: getCues = x; val a22: activeCues = x; val a23: cuechange = x; val a24: TextTrackCue = x; val a25: VTTCue = x; val a26: typeface = x; val a27: preset = x; val a28: caption = x; val a29: subtitle = x; val a30: track = x; val a31: locale = x; val a32: android = x; val a33: androidx = x; val a34: Builder = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("MediaPlayer", "null", "SubtitleView", "null", "CueGroup", "null", "TextTrack", "null", "SubtitleTrack", "null", "selectTrack", "null", "Builder", "null", "CaptioningManager", "null", "CaptionStyle", "null", "CaptioningChangeListener", "null", "getCaptionStyle", "null", "getRawCaptionStyle", "null", "captionStyle", "null", "rawCaptionStyle", "null", "addCaptioningChangeListener", "null", "removeCaptioningChangeListener", "null", "onEnabledChanged", "null", "onCaptionStyleChanged", "null", "onLocaleChanged", "null", "onFontScaleChanged", "null", "getFontScale", "null", "fontScale", "null", "EDGE_TYPE_NONE", "null", "EDGE_TYPE_OUTLINE", "null", "EDGE_TYPE_DROP_SHADOW", "null", "EDGE_TYPE_RAISED", "null", "EDGE_TYPE_DEPRESSED", "null", "COLOR_UNSPECIFIED", "null", "foregroundColor", "null", "backgroundColor", "null", "edgeType", "null", "edgeColor", "null", "windowColor", "null", "TimedText", "null", "OnTimedTextListener", "null", "addTimedTextSource", "null", "onTimedText", "null", "MEDIA_TRACK_TYPE_TIMEDTEXT", "null", "MEDIA_TRACK_TYPE_SUBTITLE", "null", "deselectTrack", "null", "getSelectedTrack", "null", "getTrackInfo", "null", "ACCESSIBILITY_CAPTIONING_ENABLED", "null", "ACCESSIBILITY_CAPTIONING_LOCALE", "null", "ACCESSIBILITY_CAPTIONING_FONT_SCALE", "null", "ACCESSIBILITY_CAPTIONING_PRESET", "null", "ACCESSIBILITY_CAPTIONING_BACKGROUND_COLOR", "null", "ACCESSIBILITY_CAPTIONING_FOREGROUND_COLOR", "null", "ACCESSIBILITY_CAPTIONING_EDGE_TYPE", "null", "ACCESSIBILITY_CAPTIONING_EDGE_COLOR", "null", "ACCESSIBILITY_CAPTIONING_WINDOW_COLOR", "null", "ACCESSIBILITY_CAPTIONING_TYPEFACE", "null", "SubtitleConfiguration", "null", "SubtitleParser", "null", "DefaultSubtitleParserFactory", "null", "WebvttParser", "null", "TtmlParser", "null", "SubripParser", "null", "SsaParser", "null", "Mp4WebvttParser", "null", "Tx3gParser", "null", "Cea608Parser", "null", "Cea708Parser", "null", "CaptionStyleCompat", "null", "TextOutput", "null", "onCues", "null", "TEXT_VTT", "null", "APPLICATION_TTML", "null", "APPLICATION_MP4VTT", "null", "APPLICATION_SUBRIP", "null", "APPLICATION_TX3G", "null", "APPLICATION_CEA608", "null", "APPLICATION_CEA708", "null", "APPLICATION_DVBSUBS", "null", "APPLICATION_PGS", "null", "APPLICATION_VOBSUB", "null", "APPLICATION_SSA", "null", "ROLE_FLAG_CAPTION", "null", "ROLE_FLAG_SUBTITLE", "null", "SELECTION_FLAG_FORCED", "null", "WebVTT", "null", "TTML", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("MediaPlayer a0 = null; SubtitleView a1 = null; CueGroup a2 = null; TextTrack a3 = null; SubtitleTrack a4 = null; selectTrack a5 = null; Builder a6 = null; CaptioningManager a7 = null; CaptionStyle a8 = null; CaptioningChangeListener a9 = null; getCaptionStyle a10 = null; getRawCaptionStyle a11 = null; captionStyle a12 = null; rawCaptionStyle a13 = null; addCaptioningChangeListener a14 = null; removeCaptioningChangeListener a15 = null; onEnabledChanged a16 = null; onCaptionStyleChanged a17 = null; onLocaleChanged a18 = null; onFontScaleChanged a19 = null; getFontScale a20 = null; fontScale a21 = null; EDGE_TYPE_NONE a22 = null; EDGE_TYPE_OUTLINE a23 = null; EDGE_TYPE_DROP_SHADOW a24 = null; EDGE_TYPE_RAISED a25 = null; EDGE_TYPE_DEPRESSED a26 = null; COLOR_UNSPECIFIED a27 = null; foregroundColor a28 = null; backgroundColor a29 = null; edgeType a30 = null; edgeColor a31 = null; windowColor a32 = null; TimedText a33 = null; OnTimedTextListener a34 = null; addTimedTextSource a35 = null; onTimedText a36 = null; MEDIA_TRACK_TYPE_TIMEDTEXT a37 = null; MEDIA_TRACK_TYPE_SUBTITLE a38 = null; deselectTrack a39 = null; getSelectedTrack a40 = null; getTrackInfo a41 = null; ACCESSIBILITY_CAPTIONING_ENABLED a42 = null; ACCESSIBILITY_CAPTIONING_LOCALE a43 = null; ACCESSIBILITY_CAPTIONING_FONT_SCALE a44 = null; ACCESSIBILITY_CAPTIONING_PRESET a45 = null; ACCESSIBILITY_CAPTIONING_BACKGROUND_COLOR a46 = null; ACCESSIBILITY_CAPTIONING_FOREGROUND_COLOR a47 = null; ACCESSIBILITY_CAPTIONING_EDGE_TYPE a48 = null; ACCESSIBILITY_CAPTIONING_EDGE_COLOR a49 = null; ACCESSIBILITY_CAPTIONING_WINDOW_COLOR a50 = null; ACCESSIBILITY_CAPTIONING_TYPEFACE a51 = null; SubtitleConfiguration a52 = null; SubtitleParser a53 = null; DefaultSubtitleParserFactory a54 = null; WebvttParser a55 = null; TtmlParser a56 = null; SubripParser a57 = null; SsaParser a58 = null; Mp4WebvttParser a59 = null; Tx3gParser a60 = null; Cea608Parser a61 = null; Cea708Parser a62 = null; CaptionStyleCompat a63 = null; TextOutput a64 = null; onCues a65 = null; TEXT_VTT a66 = null; APPLICATION_TTML a67 = null; APPLICATION_MP4VTT a68 = null; APPLICATION_SUBRIP a69 = null; APPLICATION_TX3G a70 = null; APPLICATION_CEA608 a71 = null; APPLICATION_CEA708 a72 = null; APPLICATION_DVBSUBS a73 = null; APPLICATION_PGS a74 = null; APPLICATION_VOBSUB a75 = null; APPLICATION_SSA a76 = null; ROLE_FLAG_CAPTION a77 = null; ROLE_FLAG_SUBTITLE a78 = null; SELECTION_FLAG_FORCED a79 = null; WebVTT a80 = null; TTML a81 = null; caption a82 = null; subtitle a83 = null; track a84 = null; locale a85 = null; android a86 = null; androidx a87 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaPlayer a0 = null; SubtitleView a1 = null; CueGroup a2 = null; TextTrack a3 = null; SubtitleTrack a4 = null; selectTrack a5 = null; Builder a6 = null; CaptioningManager a7 = null; CaptionStyle a8 = null; CaptioningChangeListener a9 = null; getCaptionStyle a10 = null; getRawCaptionStyle a11 = null; captionStyle a12 = null; rawCaptionStyle a13 = null; addCaptioningChangeListener a14 = null; removeCaptioningChangeListener a15 = null; onEnabledChanged a16 = null; onCaptionStyleChanged a17 = null; onLocaleChanged a18 = null; onFontScaleChanged a19 = null; getFontScale a20 = null; fontScale a21 = null; EDGE_TYPE_NONE a22 = null; EDGE_TYPE_OUTLINE a23 = null; EDGE_TYPE_DROP_SHADOW a24 = null; EDGE_TYPE_RAISED a25 = null; EDGE_TYPE_DEPRESSED a26 = null; COLOR_UNSPECIFIED a27 = null; foregroundColor a28 = null; backgroundColor a29 = null; edgeType a30 = null; edgeColor a31 = null; windowColor a32 = null; TimedText a33 = null; OnTimedTextListener a34 = null; addTimedTextSource a35 = null; onTimedText a36 = null; MEDIA_TRACK_TYPE_TIMEDTEXT a37 = null; MEDIA_TRACK_TYPE_SUBTITLE a38 = null; deselectTrack a39 = null; getSelectedTrack a40 = null; getTrackInfo a41 = null; ACCESSIBILITY_CAPTIONING_ENABLED a42 = null; ACCESSIBILITY_CAPTIONING_LOCALE a43 = null; ACCESSIBILITY_CAPTIONING_FONT_SCALE a44 = null; ACCESSIBILITY_CAPTIONING_PRESET a45 = null; ACCESSIBILITY_CAPTIONING_BACKGROUND_COLOR a46 = null; ACCESSIBILITY_CAPTIONING_FOREGROUND_COLOR a47 = null; ACCESSIBILITY_CAPTIONING_EDGE_TYPE a48 = null; ACCESSIBILITY_CAPTIONING_EDGE_COLOR a49 = null; ACCESSIBILITY_CAPTIONING_WINDOW_COLOR a50 = null; ACCESSIBILITY_CAPTIONING_TYPEFACE a51 = null; SubtitleConfiguration a52 = null; SubtitleParser a53 = null; DefaultSubtitleParserFactory a54 = null; WebvttParser a55 = null; TtmlParser a56 = null; SubripParser a57 = null; SsaParser a58 = null; Mp4WebvttParser a59 = null; Tx3gParser a60 = null; Cea608Parser a61 = null; Cea708Parser a62 = null; CaptionStyleCompat a63 = null; TextOutput a64 = null; onCues a65 = null; TEXT_VTT a66 = null; APPLICATION_TTML a67 = null; APPLICATION_MP4VTT a68 = null; APPLICATION_SUBRIP a69 = null; APPLICATION_TX3G a70 = null; APPLICATION_CEA608 a71 = null; APPLICATION_CEA708 a72 = null; APPLICATION_DVBSUBS a73 = null; APPLICATION_PGS a74 = null; APPLICATION_VOBSUB a75 = null; APPLICATION_SSA a76 = null; ROLE_FLAG_CAPTION a77 = null; ROLE_FLAG_SUBTITLE a78 = null; SELECTION_FLAG_FORCED a79 = null; WebVTT a80 = null; TTML a81 = null; caption a82 = null; subtitle a83 = null; track a84 = null; locale a85 = null; android a86 = null; androidx a87 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "getLocale", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "Builder", "null", "boolean", "true"),
            keywords("isEnabled a0 = null; getLocale a1 = null; Caption a2 = null; CaptionRegion a3 = null; CaptionWindow a4 = null; LiveCaption a5 = null; ClosedCaption a6 = null; closedCaptions a7 = null; subtitles a8 = null; captions a9 = null; liveCaptions a10 = null; accessibilityCaptions a11 = null; setCaptionStyle a12 = null; userStyle a13 = null; getTextTracks a14 = null; getTimedTextTracks a15 = null; addTextTrack a16 = null; onSystemUiVisibilityChanged a17 = null; SRT a18 = null; createFromCaptionStyle a19 = null; setCues a20 = null; getCues a21 = null; activeCues a22 = null; cuechange a23 = null; TextTrackCue a24 = null; VTTCue a25 = null; typeface a26 = null; preset a27 = null; caption a28 = null; subtitle a29 = null; track a30 = null; locale a31 = null; android a32 = null; androidx a33 = null; Builder a34 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("isEnabled a0 = null; getLocale a1 = null; Caption a2 = null; CaptionRegion a3 = null; CaptionWindow a4 = null; LiveCaption a5 = null; ClosedCaption a6 = null; closedCaptions a7 = null; subtitles a8 = null; captions a9 = null; liveCaptions a10 = null; accessibilityCaptions a11 = null; setCaptionStyle a12 = null; userStyle a13 = null; getTextTracks a14 = null; getTimedTextTracks a15 = null; addTextTrack a16 = null; onSystemUiVisibilityChanged a17 = null; SRT a18 = null; createFromCaptionStyle a19 = null; setCues a20 = null; getCues a21 = null; activeCues a22 = null; cuechange a23 = null; TextTrackCue a24 = null; VTTCue a25 = null; typeface a26 = null; preset a27 = null; caption a28 = null; subtitle a29 = null; track a30 = null; locale a31 = null; android a32 = null; androidx a33 = null; Builder a34 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "MediaPlayer", "null", "val", "SubtitleView", "null", "val", "CueGroup", "null", "val", "TextTrack", "null", "val", "SubtitleTrack", "null", "val", "selectTrack", "null", "val", "Builder", "null", "val", "CaptioningManager", "null", "val", "CaptionStyle", "null", "val", "CaptioningChangeListener", "null", "val", "getCaptionStyle", "null", "val", "getRawCaptionStyle", "null", "val", "captionStyle", "null", "val", "rawCaptionStyle", "null", "val", "addCaptioningChangeListener", "null", "val", "removeCaptioningChangeListener", "null", "val", "onEnabledChanged", "null", "val", "onCaptionStyleChanged", "null", "val", "onLocaleChanged", "null", "val", "onFontScaleChanged", "null", "val", "getFontScale", "null", "val", "fontScale", "null", "val", "EDGE_TYPE_NONE", "null", "val", "EDGE_TYPE_OUTLINE", "null", "val", "EDGE_TYPE_DROP_SHADOW", "null", "val", "EDGE_TYPE_RAISED", "null", "val", "EDGE_TYPE_DEPRESSED", "null", "val", "COLOR_UNSPECIFIED", "null", "val", "foregroundColor", "null", "val", "backgroundColor", "null", "val", "edgeType", "null", "val", "edgeColor", "null", "val", "windowColor", "null", "val", "TimedText", "null", "val", "OnTimedTextListener", "null", "val", "addTimedTextSource", "null", "val", "onTimedText", "null", "val", "MEDIA_TRACK_TYPE_TIMEDTEXT", "null", "val", "MEDIA_TRACK_TYPE_SUBTITLE", "null", "val", "deselectTrack", "null", "val", "getSelectedTrack", "null", "val", "getTrackInfo", "null", "val", "ACCESSIBILITY_CAPTIONING_ENABLED", "null", "val", "ACCESSIBILITY_CAPTIONING_LOCALE", "null", "val", "ACCESSIBILITY_CAPTIONING_FONT_SCALE", "null", "val", "ACCESSIBILITY_CAPTIONING_PRESET", "null", "val", "ACCESSIBILITY_CAPTIONING_BACKGROUND_COLOR", "null", "val", "ACCESSIBILITY_CAPTIONING_FOREGROUND_COLOR", "null", "val", "ACCESSIBILITY_CAPTIONING_EDGE_TYPE", "null", "val", "ACCESSIBILITY_CAPTIONING_EDGE_COLOR", "null", "val", "ACCESSIBILITY_CAPTIONING_WINDOW_COLOR", "null", "val", "ACCESSIBILITY_CAPTIONING_TYPEFACE", "null", "val", "SubtitleConfiguration", "null", "val", "SubtitleParser", "null", "val", "DefaultSubtitleParserFactory", "null", "val", "WebvttParser", "null", "val", "TtmlParser", "null", "val", "SubripParser", "null", "val", "SsaParser", "null", "val", "Mp4WebvttParser", "null", "val", "Tx3gParser", "null", "val", "Cea608Parser", "null", "val", "Cea708Parser", "null", "val", "CaptionStyleCompat", "null", "val", "TextOutput", "null", "val", "onCues", "null", "val", "TEXT_VTT", "null", "val", "APPLICATION_TTML", "null", "val", "APPLICATION_MP4VTT", "null", "val", "APPLICATION_SUBRIP", "null", "val", "APPLICATION_TX3G", "null", "val", "APPLICATION_CEA608", "null", "val", "APPLICATION_CEA708", "null", "val", "APPLICATION_DVBSUBS", "null", "val", "APPLICATION_PGS", "null", "val", "APPLICATION_VOBSUB", "null", "val", "APPLICATION_SSA", "null", "val", "ROLE_FLAG_CAPTION", "null", "val", "ROLE_FLAG_SUBTITLE", "null", "val", "SELECTION_FLAG_FORCED", "null", "val", "WebVTT", "null", "val", "TTML", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: MediaPlayer = null; val a1: SubtitleView = null; val a2: CueGroup = null; val a3: TextTrack = null; val a4: SubtitleTrack = null; val a5: selectTrack = null; val a6: Builder = null; val a7: CaptioningManager = null; val a8: CaptionStyle = null; val a9: CaptioningChangeListener = null; val a10: getCaptionStyle = null; val a11: getRawCaptionStyle = null; val a12: captionStyle = null; val a13: rawCaptionStyle = null; val a14: addCaptioningChangeListener = null; val a15: removeCaptioningChangeListener = null; val a16: onEnabledChanged = null; val a17: onCaptionStyleChanged = null; val a18: onLocaleChanged = null; val a19: onFontScaleChanged = null; val a20: getFontScale = null; val a21: fontScale = null; val a22: EDGE_TYPE_NONE = null; val a23: EDGE_TYPE_OUTLINE = null; val a24: EDGE_TYPE_DROP_SHADOW = null; val a25: EDGE_TYPE_RAISED = null; val a26: EDGE_TYPE_DEPRESSED = null; val a27: COLOR_UNSPECIFIED = null; val a28: foregroundColor = null; val a29: backgroundColor = null; val a30: edgeType = null; val a31: edgeColor = null; val a32: windowColor = null; val a33: TimedText = null; val a34: OnTimedTextListener = null; val a35: addTimedTextSource = null; val a36: onTimedText = null; val a37: MEDIA_TRACK_TYPE_TIMEDTEXT = null; val a38: MEDIA_TRACK_TYPE_SUBTITLE = null; val a39: deselectTrack = null; val a40: getSelectedTrack = null; val a41: getTrackInfo = null; val a42: ACCESSIBILITY_CAPTIONING_ENABLED = null; val a43: ACCESSIBILITY_CAPTIONING_LOCALE = null; val a44: ACCESSIBILITY_CAPTIONING_FONT_SCALE = null; val a45: ACCESSIBILITY_CAPTIONING_PRESET = null; val a46: ACCESSIBILITY_CAPTIONING_BACKGROUND_COLOR = null; val a47: ACCESSIBILITY_CAPTIONING_FOREGROUND_COLOR = null; val a48: ACCESSIBILITY_CAPTIONING_EDGE_TYPE = null; val a49: ACCESSIBILITY_CAPTIONING_EDGE_COLOR = null; val a50: ACCESSIBILITY_CAPTIONING_WINDOW_COLOR = null; val a51: ACCESSIBILITY_CAPTIONING_TYPEFACE = null; val a52: SubtitleConfiguration = null; val a53: SubtitleParser = null; val a54: DefaultSubtitleParserFactory = null; val a55: WebvttParser = null; val a56: TtmlParser = null; val a57: SubripParser = null; val a58: SsaParser = null; val a59: Mp4WebvttParser = null; val a60: Tx3gParser = null; val a61: Cea608Parser = null; val a62: Cea708Parser = null; val a63: CaptionStyleCompat = null; val a64: TextOutput = null; val a65: onCues = null; val a66: TEXT_VTT = null; val a67: APPLICATION_TTML = null; val a68: APPLICATION_MP4VTT = null; val a69: APPLICATION_SUBRIP = null; val a70: APPLICATION_TX3G = null; val a71: APPLICATION_CEA608 = null; val a72: APPLICATION_CEA708 = null; val a73: APPLICATION_DVBSUBS = null; val a74: APPLICATION_PGS = null; val a75: APPLICATION_VOBSUB = null; val a76: APPLICATION_SSA = null; val a77: ROLE_FLAG_CAPTION = null; val a78: ROLE_FLAG_SUBTITLE = null; val a79: SELECTION_FLAG_FORCED = null; val a80: WebVTT = null; val a81: TTML = null; val a82: caption = null; val a83: subtitle = null; val a84: track = null; val a85: locale = null; val a86: android = null; val a87: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MediaPlayer = null; val a1: SubtitleView = null; val a2: CueGroup = null; val a3: TextTrack = null; val a4: SubtitleTrack = null; val a5: selectTrack = null; val a6: Builder = null; val a7: CaptioningManager = null; val a8: CaptionStyle = null; val a9: CaptioningChangeListener = null; val a10: getCaptionStyle = null; val a11: getRawCaptionStyle = null; val a12: captionStyle = null; val a13: rawCaptionStyle = null; val a14: addCaptioningChangeListener = null; val a15: removeCaptioningChangeListener = null; val a16: onEnabledChanged = null; val a17: onCaptionStyleChanged = null; val a18: onLocaleChanged = null; val a19: onFontScaleChanged = null; val a20: getFontScale = null; val a21: fontScale = null; val a22: EDGE_TYPE_NONE = null; val a23: EDGE_TYPE_OUTLINE = null; val a24: EDGE_TYPE_DROP_SHADOW = null; val a25: EDGE_TYPE_RAISED = null; val a26: EDGE_TYPE_DEPRESSED = null; val a27: COLOR_UNSPECIFIED = null; val a28: foregroundColor = null; val a29: backgroundColor = null; val a30: edgeType = null; val a31: edgeColor = null; val a32: windowColor = null; val a33: TimedText = null; val a34: OnTimedTextListener = null; val a35: addTimedTextSource = null; val a36: onTimedText = null; val a37: MEDIA_TRACK_TYPE_TIMEDTEXT = null; val a38: MEDIA_TRACK_TYPE_SUBTITLE = null; val a39: deselectTrack = null; val a40: getSelectedTrack = null; val a41: getTrackInfo = null; val a42: ACCESSIBILITY_CAPTIONING_ENABLED = null; val a43: ACCESSIBILITY_CAPTIONING_LOCALE = null; val a44: ACCESSIBILITY_CAPTIONING_FONT_SCALE = null; val a45: ACCESSIBILITY_CAPTIONING_PRESET = null; val a46: ACCESSIBILITY_CAPTIONING_BACKGROUND_COLOR = null; val a47: ACCESSIBILITY_CAPTIONING_FOREGROUND_COLOR = null; val a48: ACCESSIBILITY_CAPTIONING_EDGE_TYPE = null; val a49: ACCESSIBILITY_CAPTIONING_EDGE_COLOR = null; val a50: ACCESSIBILITY_CAPTIONING_WINDOW_COLOR = null; val a51: ACCESSIBILITY_CAPTIONING_TYPEFACE = null; val a52: SubtitleConfiguration = null; val a53: SubtitleParser = null; val a54: DefaultSubtitleParserFactory = null; val a55: WebvttParser = null; val a56: TtmlParser = null; val a57: SubripParser = null; val a58: SsaParser = null; val a59: Mp4WebvttParser = null; val a60: Tx3gParser = null; val a61: Cea608Parser = null; val a62: Cea708Parser = null; val a63: CaptionStyleCompat = null; val a64: TextOutput = null; val a65: onCues = null; val a66: TEXT_VTT = null; val a67: APPLICATION_TTML = null; val a68: APPLICATION_MP4VTT = null; val a69: APPLICATION_SUBRIP = null; val a70: APPLICATION_TX3G = null; val a71: APPLICATION_CEA608 = null; val a72: APPLICATION_CEA708 = null; val a73: APPLICATION_DVBSUBS = null; val a74: APPLICATION_PGS = null; val a75: APPLICATION_VOBSUB = null; val a76: APPLICATION_SSA = null; val a77: ROLE_FLAG_CAPTION = null; val a78: ROLE_FLAG_SUBTITLE = null; val a79: SELECTION_FLAG_FORCED = null; val a80: WebVTT = null; val a81: TTML = null; val a82: caption = null; val a83: subtitle = null; val a84: track = null; val a85: locale = null; val a86: android = null; val a87: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "getLocale", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "Builder", "null", "val", "true"),
            keywords("val a0: isEnabled = null; val a1: getLocale = null; val a2: Caption = null; val a3: CaptionRegion = null; val a4: CaptionWindow = null; val a5: LiveCaption = null; val a6: ClosedCaption = null; val a7: closedCaptions = null; val a8: subtitles = null; val a9: captions = null; val a10: liveCaptions = null; val a11: accessibilityCaptions = null; val a12: setCaptionStyle = null; val a13: userStyle = null; val a14: getTextTracks = null; val a15: getTimedTextTracks = null; val a16: addTextTrack = null; val a17: onSystemUiVisibilityChanged = null; val a18: SRT = null; val a19: createFromCaptionStyle = null; val a20: setCues = null; val a21: getCues = null; val a22: activeCues = null; val a23: cuechange = null; val a24: TextTrackCue = null; val a25: VTTCue = null; val a26: typeface = null; val a27: preset = null; val a28: caption = null; val a29: subtitle = null; val a30: track = null; val a31: locale = null; val a32: android = null; val a33: androidx = null; val a34: Builder = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: isEnabled = null; val a1: getLocale = null; val a2: Caption = null; val a3: CaptionRegion = null; val a4: CaptionWindow = null; val a5: LiveCaption = null; val a6: ClosedCaption = null; val a7: closedCaptions = null; val a8: subtitles = null; val a9: captions = null; val a10: liveCaptions = null; val a11: accessibilityCaptions = null; val a12: setCaptionStyle = null; val a13: userStyle = null; val a14: getTextTracks = null; val a15: getTimedTextTracks = null; val a16: addTextTrack = null; val a17: onSystemUiVisibilityChanged = null; val a18: SRT = null; val a19: createFromCaptionStyle = null; val a20: setCues = null; val a21: getCues = null; val a22: activeCues = null; val a23: cuechange = null; val a24: TextTrackCue = null; val a25: VTTCue = null; val a26: typeface = null; val a27: preset = null; val a28: caption = null; val a29: subtitle = null; val a30: track = null; val a31: locale = null; val a32: android = null; val a33: androidx = null; val a34: Builder = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun caption423JsSwiftGroovyObjc() {
        // v0.1.423 caption audit: JS CaptioningManager stays plain and window dyes as before, Swift CaptioningManager stays plain, Groovy CaptioningChangeListener dyes, ObjC CaptioningManager stays plain.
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
            keywords("const a0 = CaptioningManager; const a1 = window; const a2 = navigator; const a3 = caption; const a4 = subtitle; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = CaptioningManager; const a1 = window; const a2 = navigator; const a3 = caption; const a4 = subtitle; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "window", "const", "navigator", "const", "const", "const", "true"),
            keywords("const a0 = CaptioningManager; const a1 = window; const a2 = navigator; const a3 = caption; const a4 = subtitle; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = CaptioningManager; const a1 = window; const a2 = navigator; const a3 = caption; const a4 = subtitle; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: CaptioningManager = x; let a1: window = x; let a2: navigator = x; let a3: caption = x; let a4: subtitle = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: CaptioningManager = x; let a1: window = x; let a2: navigator = x; let a3: caption = x; let a4: subtitle = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "window", "let", "navigator", "let", "let", "const", "boolean", "true"),
            keywords("let a0: CaptioningManager = x; let a1: window = x; let a2: navigator = x; let a3: caption = x; let a4: subtitle = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: CaptioningManager = x; let a1: window = x; let a2: navigator = x; let a3: caption = x; let a4: subtitle = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "PKSecureElementPass", "var", "var", "let", "true"),
            keywords("var a0: CaptioningManager = x; var a1: PKSecureElementPass = x; var a2: foundation = x; var a3: caption = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CaptioningManager = x; var a1: PKSecureElementPass = x; var a2: foundation = x; var a3: caption = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "PKSecureElementPass", "var", "var", "let", "true"),
            keywords("var a0: CaptioningManager = x; var a1: PKSecureElementPass = x; var a2: foundation = x; var a3: caption = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CaptioningManager = x; var a1: PKSecureElementPass = x; var a2: foundation = x; var a3: caption = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("MediaPlayer", "null", "SubtitleView", "null", "CueGroup", "null", "TextTrack", "null", "SubtitleTrack", "null", "selectTrack", "null", "Builder", "null", "CaptioningManager", "null", "CaptionStyle", "null", "CaptioningChangeListener", "null", "getCaptionStyle", "null", "getRawCaptionStyle", "null", "captionStyle", "null", "rawCaptionStyle", "null", "addCaptioningChangeListener", "null", "removeCaptioningChangeListener", "null", "onEnabledChanged", "null", "onCaptionStyleChanged", "null", "onLocaleChanged", "null", "onFontScaleChanged", "null", "getFontScale", "null", "fontScale", "null", "EDGE_TYPE_NONE", "null", "EDGE_TYPE_OUTLINE", "null", "EDGE_TYPE_DROP_SHADOW", "null", "EDGE_TYPE_RAISED", "null", "EDGE_TYPE_DEPRESSED", "null", "COLOR_UNSPECIFIED", "null", "foregroundColor", "null", "backgroundColor", "null", "edgeType", "null", "edgeColor", "null", "windowColor", "null", "TimedText", "null", "OnTimedTextListener", "null", "addTimedTextSource", "null", "onTimedText", "null", "MEDIA_TRACK_TYPE_TIMEDTEXT", "null", "MEDIA_TRACK_TYPE_SUBTITLE", "null", "deselectTrack", "null", "getSelectedTrack", "null", "getTrackInfo", "null", "ACCESSIBILITY_CAPTIONING_ENABLED", "null", "ACCESSIBILITY_CAPTIONING_LOCALE", "null", "ACCESSIBILITY_CAPTIONING_FONT_SCALE", "null", "ACCESSIBILITY_CAPTIONING_PRESET", "null", "ACCESSIBILITY_CAPTIONING_BACKGROUND_COLOR", "null", "ACCESSIBILITY_CAPTIONING_FOREGROUND_COLOR", "null", "ACCESSIBILITY_CAPTIONING_EDGE_TYPE", "null", "ACCESSIBILITY_CAPTIONING_EDGE_COLOR", "null", "ACCESSIBILITY_CAPTIONING_WINDOW_COLOR", "null", "ACCESSIBILITY_CAPTIONING_TYPEFACE", "null", "SubtitleConfiguration", "null", "SubtitleParser", "null", "DefaultSubtitleParserFactory", "null", "WebvttParser", "null", "TtmlParser", "null", "SubripParser", "null", "SsaParser", "null", "Mp4WebvttParser", "null", "Tx3gParser", "null", "Cea608Parser", "null", "Cea708Parser", "null", "CaptionStyleCompat", "null", "TextOutput", "null", "onCues", "null", "TEXT_VTT", "null", "APPLICATION_TTML", "null", "APPLICATION_MP4VTT", "null", "APPLICATION_SUBRIP", "null", "APPLICATION_TX3G", "null", "APPLICATION_CEA608", "null", "APPLICATION_CEA708", "null", "APPLICATION_DVBSUBS", "null", "APPLICATION_PGS", "null", "APPLICATION_VOBSUB", "null", "APPLICATION_SSA", "null", "ROLE_FLAG_CAPTION", "null", "ROLE_FLAG_SUBTITLE", "null", "SELECTION_FLAG_FORCED", "null", "WebVTT", "null", "TTML", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("MediaPlayer a0 = null; SubtitleView a1 = null; CueGroup a2 = null; TextTrack a3 = null; SubtitleTrack a4 = null; selectTrack a5 = null; Builder a6 = null; CaptioningManager a7 = null; CaptionStyle a8 = null; CaptioningChangeListener a9 = null; getCaptionStyle a10 = null; getRawCaptionStyle a11 = null; captionStyle a12 = null; rawCaptionStyle a13 = null; addCaptioningChangeListener a14 = null; removeCaptioningChangeListener a15 = null; onEnabledChanged a16 = null; onCaptionStyleChanged a17 = null; onLocaleChanged a18 = null; onFontScaleChanged a19 = null; getFontScale a20 = null; fontScale a21 = null; EDGE_TYPE_NONE a22 = null; EDGE_TYPE_OUTLINE a23 = null; EDGE_TYPE_DROP_SHADOW a24 = null; EDGE_TYPE_RAISED a25 = null; EDGE_TYPE_DEPRESSED a26 = null; COLOR_UNSPECIFIED a27 = null; foregroundColor a28 = null; backgroundColor a29 = null; edgeType a30 = null; edgeColor a31 = null; windowColor a32 = null; TimedText a33 = null; OnTimedTextListener a34 = null; addTimedTextSource a35 = null; onTimedText a36 = null; MEDIA_TRACK_TYPE_TIMEDTEXT a37 = null; MEDIA_TRACK_TYPE_SUBTITLE a38 = null; deselectTrack a39 = null; getSelectedTrack a40 = null; getTrackInfo a41 = null; ACCESSIBILITY_CAPTIONING_ENABLED a42 = null; ACCESSIBILITY_CAPTIONING_LOCALE a43 = null; ACCESSIBILITY_CAPTIONING_FONT_SCALE a44 = null; ACCESSIBILITY_CAPTIONING_PRESET a45 = null; ACCESSIBILITY_CAPTIONING_BACKGROUND_COLOR a46 = null; ACCESSIBILITY_CAPTIONING_FOREGROUND_COLOR a47 = null; ACCESSIBILITY_CAPTIONING_EDGE_TYPE a48 = null; ACCESSIBILITY_CAPTIONING_EDGE_COLOR a49 = null; ACCESSIBILITY_CAPTIONING_WINDOW_COLOR a50 = null; ACCESSIBILITY_CAPTIONING_TYPEFACE a51 = null; SubtitleConfiguration a52 = null; SubtitleParser a53 = null; DefaultSubtitleParserFactory a54 = null; WebvttParser a55 = null; TtmlParser a56 = null; SubripParser a57 = null; SsaParser a58 = null; Mp4WebvttParser a59 = null; Tx3gParser a60 = null; Cea608Parser a61 = null; Cea708Parser a62 = null; CaptionStyleCompat a63 = null; TextOutput a64 = null; onCues a65 = null; TEXT_VTT a66 = null; APPLICATION_TTML a67 = null; APPLICATION_MP4VTT a68 = null; APPLICATION_SUBRIP a69 = null; APPLICATION_TX3G a70 = null; APPLICATION_CEA608 a71 = null; APPLICATION_CEA708 a72 = null; APPLICATION_DVBSUBS a73 = null; APPLICATION_PGS a74 = null; APPLICATION_VOBSUB a75 = null; APPLICATION_SSA a76 = null; ROLE_FLAG_CAPTION a77 = null; ROLE_FLAG_SUBTITLE a78 = null; SELECTION_FLAG_FORCED a79 = null; WebVTT a80 = null; TTML a81 = null; caption a82 = null; subtitle a83 = null; track a84 = null; locale a85 = null; android a86 = null; androidx a87 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaPlayer a0 = null; SubtitleView a1 = null; CueGroup a2 = null; TextTrack a3 = null; SubtitleTrack a4 = null; selectTrack a5 = null; Builder a6 = null; CaptioningManager a7 = null; CaptionStyle a8 = null; CaptioningChangeListener a9 = null; getCaptionStyle a10 = null; getRawCaptionStyle a11 = null; captionStyle a12 = null; rawCaptionStyle a13 = null; addCaptioningChangeListener a14 = null; removeCaptioningChangeListener a15 = null; onEnabledChanged a16 = null; onCaptionStyleChanged a17 = null; onLocaleChanged a18 = null; onFontScaleChanged a19 = null; getFontScale a20 = null; fontScale a21 = null; EDGE_TYPE_NONE a22 = null; EDGE_TYPE_OUTLINE a23 = null; EDGE_TYPE_DROP_SHADOW a24 = null; EDGE_TYPE_RAISED a25 = null; EDGE_TYPE_DEPRESSED a26 = null; COLOR_UNSPECIFIED a27 = null; foregroundColor a28 = null; backgroundColor a29 = null; edgeType a30 = null; edgeColor a31 = null; windowColor a32 = null; TimedText a33 = null; OnTimedTextListener a34 = null; addTimedTextSource a35 = null; onTimedText a36 = null; MEDIA_TRACK_TYPE_TIMEDTEXT a37 = null; MEDIA_TRACK_TYPE_SUBTITLE a38 = null; deselectTrack a39 = null; getSelectedTrack a40 = null; getTrackInfo a41 = null; ACCESSIBILITY_CAPTIONING_ENABLED a42 = null; ACCESSIBILITY_CAPTIONING_LOCALE a43 = null; ACCESSIBILITY_CAPTIONING_FONT_SCALE a44 = null; ACCESSIBILITY_CAPTIONING_PRESET a45 = null; ACCESSIBILITY_CAPTIONING_BACKGROUND_COLOR a46 = null; ACCESSIBILITY_CAPTIONING_FOREGROUND_COLOR a47 = null; ACCESSIBILITY_CAPTIONING_EDGE_TYPE a48 = null; ACCESSIBILITY_CAPTIONING_EDGE_COLOR a49 = null; ACCESSIBILITY_CAPTIONING_WINDOW_COLOR a50 = null; ACCESSIBILITY_CAPTIONING_TYPEFACE a51 = null; SubtitleConfiguration a52 = null; SubtitleParser a53 = null; DefaultSubtitleParserFactory a54 = null; WebvttParser a55 = null; TtmlParser a56 = null; SubripParser a57 = null; SsaParser a58 = null; Mp4WebvttParser a59 = null; Tx3gParser a60 = null; Cea608Parser a61 = null; Cea708Parser a62 = null; CaptionStyleCompat a63 = null; TextOutput a64 = null; onCues a65 = null; TEXT_VTT a66 = null; APPLICATION_TTML a67 = null; APPLICATION_MP4VTT a68 = null; APPLICATION_SUBRIP a69 = null; APPLICATION_TX3G a70 = null; APPLICATION_CEA608 a71 = null; APPLICATION_CEA708 a72 = null; APPLICATION_DVBSUBS a73 = null; APPLICATION_PGS a74 = null; APPLICATION_VOBSUB a75 = null; APPLICATION_SSA a76 = null; ROLE_FLAG_CAPTION a77 = null; ROLE_FLAG_SUBTITLE a78 = null; SELECTION_FLAG_FORCED a79 = null; WebVTT a80 = null; TTML a81 = null; caption a82 = null; subtitle a83 = null; track a84 = null; locale a85 = null; android a86 = null; androidx a87 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "getLocale", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "Builder", "null", "def", "true"),
            keywords("isEnabled a0 = null; getLocale a1 = null; Caption a2 = null; CaptionRegion a3 = null; CaptionWindow a4 = null; LiveCaption a5 = null; ClosedCaption a6 = null; closedCaptions a7 = null; subtitles a8 = null; captions a9 = null; liveCaptions a10 = null; accessibilityCaptions a11 = null; setCaptionStyle a12 = null; userStyle a13 = null; getTextTracks a14 = null; getTimedTextTracks a15 = null; addTextTrack a16 = null; onSystemUiVisibilityChanged a17 = null; SRT a18 = null; createFromCaptionStyle a19 = null; setCues a20 = null; getCues a21 = null; activeCues a22 = null; cuechange a23 = null; TextTrackCue a24 = null; VTTCue a25 = null; typeface a26 = null; preset a27 = null; caption a28 = null; subtitle a29 = null; track a30 = null; locale a31 = null; android a32 = null; androidx a33 = null; Builder a34 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("isEnabled a0 = null; getLocale a1 = null; Caption a2 = null; CaptionRegion a3 = null; CaptionWindow a4 = null; LiveCaption a5 = null; ClosedCaption a6 = null; closedCaptions a7 = null; subtitles a8 = null; captions a9 = null; liveCaptions a10 = null; accessibilityCaptions a11 = null; setCaptionStyle a12 = null; userStyle a13 = null; getTextTracks a14 = null; getTimedTextTracks a15 = null; addTextTrack a16 = null; onSystemUiVisibilityChanged a17 = null; SRT a18 = null; createFromCaptionStyle a19 = null; setCues a20 = null; getCues a21 = null; activeCues a22 = null; cuechange a23 = null; TextTrackCue a24 = null; VTTCue a25 = null; typeface a26 = null; preset a27 = null; caption a28 = null; subtitle a29 = null; track a30 = null; locale a31 = null; android a32 = null; androidx a33 = null; Builder a34 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "PKSecureElementPass", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CaptioningManager *a0 = nil; PKSecureElementPass *a1 = nil; foundation *a2 = nil; caption *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CaptioningManager *a0 = nil; PKSecureElementPass *a1 = nil; foundation *a2 = nil; caption *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "PKSecureElementPass", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("CaptioningManager *a0 = nil; PKSecureElementPass *a1 = nil; foundation *a2 = nil; caption *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("CaptioningManager *a0 = nil; PKSecureElementPass *a1 = nil; foundation *a2 = nil; caption *a3 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun caption423DartCsHtmlPythonConfirm() {
        // v0.1.423 caption audit: Dart ImagePicker dyes as before and CaptioningManager stays plain, C# FileOpenPicker dyes as before; HTML data-caption and caption dye as before, Python CaptioningManager stays plain and Tk dyes as before.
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
            keywords("var a0: CaptioningManager = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: caption = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CaptioningManager = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: caption = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: CaptioningManager = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: caption = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: CaptioningManager = x; var a1: ImagePicker = x; var a2: flutter = x; var a3: dart = x; var a4: caption = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("CaptioningManager a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; caption a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("CaptioningManager a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; caption a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("CaptioningManager a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; caption a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("CaptioningManager a0 = null; FileOpenPicker a1 = null; windows a2 = null; system a3 = null; caption a4 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-caption", "caption", "</div", "<script", "</script"),
            keywords("<div data-caption=\"secret\" caption=\"x\"></div><script>const a = caption;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-caption=\"secret\" caption=\"x\"></div><script>const a = caption;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-caption", "caption", "</div", "<script", "</script"),
            keywords("<div data-caption=\"secret\" caption=\"x\"></div><script>const a = caption;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-caption=\"secret\" caption=\"x\"></div><script>const a = caption;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = CaptioningManager\nb = caption\nc = subtitle\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CaptioningManager\nb = caption\nc = subtitle\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = CaptioningManager\nb = caption\nc = subtitle\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CaptioningManager\nb = caption\nc = subtitle\nd = Tk\ne = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: CaptionScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: CaptionScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 423\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 423\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 423\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 423\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = CaptionScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CaptionScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 423; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 423; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 423\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 423\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 423\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 423\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 423; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 423; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 423; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 423; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: CaptionScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: CaptionScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 423\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 423\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 423\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 423\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = CaptionScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = CaptionScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 423; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 423; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 423\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 423\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 423\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 423\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 423; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 423; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 423; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 423; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("CaptionScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("CaptionScreen true", SyntaxLanguage.PLAIN)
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
            keywords("CaptionScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("CaptionScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
