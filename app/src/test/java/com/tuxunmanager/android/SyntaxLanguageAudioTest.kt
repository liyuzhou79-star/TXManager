package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageAudioTest: audio playback and recording audit tests in
 * v0.1.326 (SyntaxLanguageTest hit the JVM class-size limit in CI
 * in v0.1.319, so new audit tests live in their own class). */
class SyntaxLanguageAudioTest {

    @Test
    fun audio326KotlinJavaJsSwift() {
        // v0.1.326 audio audit: Kotlin MediaPlayer and ExoPlayer, Java MediaPlayer and AudioRecord, JS AudioContext and MediaRecorder, Swift AVAudioPlayer and AVAudioSession dye; AppAudio and AVFoundation stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "MediaPlayer", "val", "MediaRecorder", "val", "AudioTrack", "val", "AudioRecord", "val", "AudioManager", "val", "SoundPool", "val", "AudioAttributes", "val", "AudioFormat", "val", "AudioFocusRequest", "val", "AudioDeviceInfo", "val", "AudioDeviceCallback", "val", "AudioPlaybackConfiguration", "val", "AudioRecordingConfiguration", "val", "AudioPolicy", "val", "AudioRouting", "val", "AudioEffect", "val", "Equalizer", "val", "BassBoost", "val", "Virtualizer", "val", "PresetReverb", "val", "EnvironmentalReverb", "val", "LoudnessEnhancer", "val", "Visualizer", "val", "MediaMetadata", "val", "MediaMetadataRetriever", "val", "MediaSession", "val", "MediaController", "val", "MediaBrowser", "val", "MediaBrowserService", "val", "MediaDescription", "val", "MediaRouter", "val", "MediaRouteSelector", "val", "MediaRouteProvider", "val", "PlaybackState", "val", "Rating", "val", "VolumeProvider", "val", "MediaScannerConnection", "val", "Ringtone", "val", "RingtoneManager", "val", "ToneGenerator", "val", "AudioTimestamp", "val", "AudioPresentation", "val", "AudioShaper", "val", "ExoPlayer", "val", "SimpleExoPlayer", "val", "Player", "val", "MediaItem", "val", "MediaSource", "val", "ProgressiveMediaSource", "val", "DashMediaSource", "val", "HlsMediaSource", "val", "SmoothStreamingMediaSource", "val", "RtspMediaSource", "val", "ConcatenatingMediaSource", "val", "MergingMediaSource", "val", "ClippingMediaSource", "val", "LoopingMediaSource", "val", "DefaultDataSource", "val", "DefaultHttpDataSource", "val", "CacheDataSource", "val", "SimpleCache", "val", "DefaultRenderersFactory", "val", "DefaultTrackSelector", "val", "TrackSelector", "val", "LoadControl", "val", "DefaultLoadControl", "val", "BandwidthMeter", "val", "DefaultBandwidthMeter", "val", "AnalyticsListener", "val", "PlayerView", "val", "StyledPlayerView", "val", "PlayerControlView", "val", "MediaSessionService", "val", "MediaLibraryService", "val", "DefaultMediaNotificationProvider", "val", "AudioSink", "val", "DefaultAudioSink", "val", "AudioProcessor", "val", "SonicAudioProcessor", "val", "SilenceSkippingAudioProcessor", "val", "MediaCodecAudioRenderer", "val", "MediaCodecVideoRenderer", "val", "TextRenderer", "val", "MetadataRenderer", "val", "Renderer", "val", "RenderersFactory", "val", "TrackSelection", "val", "TrackSelectionParameters", "val", "ExoPlaybackException", "val", "PlaybackException", "val", "Timeline", "val", "Tracks", "val", "TrackGroup", "val", "Format", "val", "Metadata", "val", "Cue", "val", "Subtitle", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: MediaPlayer = x; val a1: MediaRecorder = x; val a2: AudioTrack = x; val a3: AudioRecord = x; val a4: AudioManager = x; val a5: SoundPool = x; val a6: AudioAttributes = x; val a7: AudioFormat = x; val a8: AudioFocusRequest = x; val a9: AudioDeviceInfo = x; val a10: AudioDeviceCallback = x; val a11: AudioPlaybackConfiguration = x; val a12: AudioRecordingConfiguration = x; val a13: AudioPolicy = x; val a14: AudioRouting = x; val a15: AudioEffect = x; val a16: Equalizer = x; val a17: BassBoost = x; val a18: Virtualizer = x; val a19: PresetReverb = x; val a20: EnvironmentalReverb = x; val a21: LoudnessEnhancer = x; val a22: Visualizer = x; val a23: MediaMetadata = x; val a24: MediaMetadataRetriever = x; val a25: MediaSession = x; val a26: MediaController = x; val a27: MediaBrowser = x; val a28: MediaBrowserService = x; val a29: MediaDescription = x; val a30: MediaRouter = x; val a31: MediaRouteSelector = x; val a32: MediaRouteProvider = x; val a33: PlaybackState = x; val a34: Rating = x; val a35: VolumeProvider = x; val a36: MediaScannerConnection = x; val a37: Ringtone = x; val a38: RingtoneManager = x; val a39: ToneGenerator = x; val a40: AudioTimestamp = x; val a41: AudioPresentation = x; val a42: AudioShaper = x; val a43: ExoPlayer = x; val a44: SimpleExoPlayer = x; val a45: Player = x; val a46: MediaItem = x; val a47: MediaSource = x; val a48: ProgressiveMediaSource = x; val a49: DashMediaSource = x; val a50: HlsMediaSource = x; val a51: SmoothStreamingMediaSource = x; val a52: RtspMediaSource = x; val a53: ConcatenatingMediaSource = x; val a54: MergingMediaSource = x; val a55: ClippingMediaSource = x; val a56: LoopingMediaSource = x; val a57: DefaultDataSource = x; val a58: DefaultHttpDataSource = x; val a59: CacheDataSource = x; val a60: SimpleCache = x; val a61: DefaultRenderersFactory = x; val a62: DefaultTrackSelector = x; val a63: TrackSelector = x; val a64: LoadControl = x; val a65: DefaultLoadControl = x; val a66: BandwidthMeter = x; val a67: DefaultBandwidthMeter = x; val a68: AnalyticsListener = x; val a69: PlayerView = x; val a70: StyledPlayerView = x; val a71: PlayerControlView = x; val a72: MediaSessionService = x; val a73: MediaLibraryService = x; val a74: DefaultMediaNotificationProvider = x; val a75: AudioSink = x; val a76: DefaultAudioSink = x; val a77: AudioProcessor = x; val a78: SonicAudioProcessor = x; val a79: SilenceSkippingAudioProcessor = x; val a80: MediaCodecAudioRenderer = x; val a81: MediaCodecVideoRenderer = x; val a82: TextRenderer = x; val a83: MetadataRenderer = x; val a84: Renderer = x; val a85: RenderersFactory = x; val a86: TrackSelection = x; val a87: TrackSelectionParameters = x; val a88: ExoPlaybackException = x; val a89: PlaybackException = x; val a90: Timeline = x; val a91: Tracks = x; val a92: TrackGroup = x; val a93: Format = x; val a94: Metadata = x; val a95: Cue = x; val a96: Subtitle = x; val a97: AppAudio = x; val a98: android = x; val a99: media = x; val a100: audio = x; val a101: player = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MediaPlayer = x; val a1: MediaRecorder = x; val a2: AudioTrack = x; val a3: AudioRecord = x; val a4: AudioManager = x; val a5: SoundPool = x; val a6: AudioAttributes = x; val a7: AudioFormat = x; val a8: AudioFocusRequest = x; val a9: AudioDeviceInfo = x; val a10: AudioDeviceCallback = x; val a11: AudioPlaybackConfiguration = x; val a12: AudioRecordingConfiguration = x; val a13: AudioPolicy = x; val a14: AudioRouting = x; val a15: AudioEffect = x; val a16: Equalizer = x; val a17: BassBoost = x; val a18: Virtualizer = x; val a19: PresetReverb = x; val a20: EnvironmentalReverb = x; val a21: LoudnessEnhancer = x; val a22: Visualizer = x; val a23: MediaMetadata = x; val a24: MediaMetadataRetriever = x; val a25: MediaSession = x; val a26: MediaController = x; val a27: MediaBrowser = x; val a28: MediaBrowserService = x; val a29: MediaDescription = x; val a30: MediaRouter = x; val a31: MediaRouteSelector = x; val a32: MediaRouteProvider = x; val a33: PlaybackState = x; val a34: Rating = x; val a35: VolumeProvider = x; val a36: MediaScannerConnection = x; val a37: Ringtone = x; val a38: RingtoneManager = x; val a39: ToneGenerator = x; val a40: AudioTimestamp = x; val a41: AudioPresentation = x; val a42: AudioShaper = x; val a43: ExoPlayer = x; val a44: SimpleExoPlayer = x; val a45: Player = x; val a46: MediaItem = x; val a47: MediaSource = x; val a48: ProgressiveMediaSource = x; val a49: DashMediaSource = x; val a50: HlsMediaSource = x; val a51: SmoothStreamingMediaSource = x; val a52: RtspMediaSource = x; val a53: ConcatenatingMediaSource = x; val a54: MergingMediaSource = x; val a55: ClippingMediaSource = x; val a56: LoopingMediaSource = x; val a57: DefaultDataSource = x; val a58: DefaultHttpDataSource = x; val a59: CacheDataSource = x; val a60: SimpleCache = x; val a61: DefaultRenderersFactory = x; val a62: DefaultTrackSelector = x; val a63: TrackSelector = x; val a64: LoadControl = x; val a65: DefaultLoadControl = x; val a66: BandwidthMeter = x; val a67: DefaultBandwidthMeter = x; val a68: AnalyticsListener = x; val a69: PlayerView = x; val a70: StyledPlayerView = x; val a71: PlayerControlView = x; val a72: MediaSessionService = x; val a73: MediaLibraryService = x; val a74: DefaultMediaNotificationProvider = x; val a75: AudioSink = x; val a76: DefaultAudioSink = x; val a77: AudioProcessor = x; val a78: SonicAudioProcessor = x; val a79: SilenceSkippingAudioProcessor = x; val a80: MediaCodecAudioRenderer = x; val a81: MediaCodecVideoRenderer = x; val a82: TextRenderer = x; val a83: MetadataRenderer = x; val a84: Renderer = x; val a85: RenderersFactory = x; val a86: TrackSelection = x; val a87: TrackSelectionParameters = x; val a88: ExoPlaybackException = x; val a89: PlaybackException = x; val a90: Timeline = x; val a91: Tracks = x; val a92: TrackGroup = x; val a93: Format = x; val a94: Metadata = x; val a95: Cue = x; val a96: Subtitle = x; val a97: AppAudio = x; val a98: android = x; val a99: media = x; val a100: audio = x; val a101: player = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "MediaPlayer", "val", "ExoPlayer", "val", "val", "AudioManager", "val", "true"),
            keywords("val a: MediaPlayer = f; val b: ExoPlayer = s; val c: AppAudio = v; val d: AudioManager = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: MediaPlayer = f; val b: ExoPlayer = s; val c: AppAudio = v; val d: AudioManager = m; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("MediaPlayer", "null", "MediaRecorder", "null", "AudioTrack", "null", "AudioRecord", "null", "AudioManager", "null", "SoundPool", "null", "AudioAttributes", "null", "AudioFormat", "null", "AudioFocusRequest", "null", "AudioDeviceInfo", "null", "AudioDeviceCallback", "null", "AudioPlaybackConfiguration", "null", "AudioRecordingConfiguration", "null", "AudioPolicy", "null", "AudioRouting", "null", "AudioEffect", "null", "Equalizer", "null", "BassBoost", "null", "Virtualizer", "null", "PresetReverb", "null", "EnvironmentalReverb", "null", "LoudnessEnhancer", "null", "Visualizer", "null", "MediaMetadata", "null", "MediaMetadataRetriever", "null", "MediaSession", "null", "MediaController", "null", "MediaBrowser", "null", "MediaBrowserService", "null", "MediaDescription", "null", "MediaRouter", "null", "MediaRouteSelector", "null", "MediaRouteProvider", "null", "PlaybackState", "null", "Rating", "null", "VolumeProvider", "null", "MediaScannerConnection", "null", "Ringtone", "null", "RingtoneManager", "null", "ToneGenerator", "null", "AudioTimestamp", "null", "AudioPresentation", "null", "AudioShaper", "null", "ExoPlayer", "null", "SimpleExoPlayer", "null", "Player", "null", "MediaItem", "null", "MediaSource", "null", "ProgressiveMediaSource", "null", "DashMediaSource", "null", "HlsMediaSource", "null", "SmoothStreamingMediaSource", "null", "RtspMediaSource", "null", "ConcatenatingMediaSource", "null", "MergingMediaSource", "null", "ClippingMediaSource", "null", "LoopingMediaSource", "null", "DefaultDataSource", "null", "DefaultHttpDataSource", "null", "CacheDataSource", "null", "SimpleCache", "null", "DefaultRenderersFactory", "null", "DefaultTrackSelector", "null", "TrackSelector", "null", "LoadControl", "null", "DefaultLoadControl", "null", "BandwidthMeter", "null", "DefaultBandwidthMeter", "null", "AnalyticsListener", "null", "PlayerView", "null", "StyledPlayerView", "null", "PlayerControlView", "null", "MediaSessionService", "null", "MediaLibraryService", "null", "DefaultMediaNotificationProvider", "null", "AudioSink", "null", "DefaultAudioSink", "null", "AudioProcessor", "null", "SonicAudioProcessor", "null", "SilenceSkippingAudioProcessor", "null", "MediaCodecAudioRenderer", "null", "MediaCodecVideoRenderer", "null", "TextRenderer", "null", "MetadataRenderer", "null", "Renderer", "null", "RenderersFactory", "null", "TrackSelection", "null", "TrackSelectionParameters", "null", "ExoPlaybackException", "null", "PlaybackException", "null", "Timeline", "null", "Tracks", "null", "TrackGroup", "null", "Format", "null", "Metadata", "null", "Cue", "null", "Subtitle", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("MediaPlayer a0 = null; MediaRecorder a1 = null; AudioTrack a2 = null; AudioRecord a3 = null; AudioManager a4 = null; SoundPool a5 = null; AudioAttributes a6 = null; AudioFormat a7 = null; AudioFocusRequest a8 = null; AudioDeviceInfo a9 = null; AudioDeviceCallback a10 = null; AudioPlaybackConfiguration a11 = null; AudioRecordingConfiguration a12 = null; AudioPolicy a13 = null; AudioRouting a14 = null; AudioEffect a15 = null; Equalizer a16 = null; BassBoost a17 = null; Virtualizer a18 = null; PresetReverb a19 = null; EnvironmentalReverb a20 = null; LoudnessEnhancer a21 = null; Visualizer a22 = null; MediaMetadata a23 = null; MediaMetadataRetriever a24 = null; MediaSession a25 = null; MediaController a26 = null; MediaBrowser a27 = null; MediaBrowserService a28 = null; MediaDescription a29 = null; MediaRouter a30 = null; MediaRouteSelector a31 = null; MediaRouteProvider a32 = null; PlaybackState a33 = null; Rating a34 = null; VolumeProvider a35 = null; MediaScannerConnection a36 = null; Ringtone a37 = null; RingtoneManager a38 = null; ToneGenerator a39 = null; AudioTimestamp a40 = null; AudioPresentation a41 = null; AudioShaper a42 = null; ExoPlayer a43 = null; SimpleExoPlayer a44 = null; Player a45 = null; MediaItem a46 = null; MediaSource a47 = null; ProgressiveMediaSource a48 = null; DashMediaSource a49 = null; HlsMediaSource a50 = null; SmoothStreamingMediaSource a51 = null; RtspMediaSource a52 = null; ConcatenatingMediaSource a53 = null; MergingMediaSource a54 = null; ClippingMediaSource a55 = null; LoopingMediaSource a56 = null; DefaultDataSource a57 = null; DefaultHttpDataSource a58 = null; CacheDataSource a59 = null; SimpleCache a60 = null; DefaultRenderersFactory a61 = null; DefaultTrackSelector a62 = null; TrackSelector a63 = null; LoadControl a64 = null; DefaultLoadControl a65 = null; BandwidthMeter a66 = null; DefaultBandwidthMeter a67 = null; AnalyticsListener a68 = null; PlayerView a69 = null; StyledPlayerView a70 = null; PlayerControlView a71 = null; MediaSessionService a72 = null; MediaLibraryService a73 = null; DefaultMediaNotificationProvider a74 = null; AudioSink a75 = null; DefaultAudioSink a76 = null; AudioProcessor a77 = null; SonicAudioProcessor a78 = null; SilenceSkippingAudioProcessor a79 = null; MediaCodecAudioRenderer a80 = null; MediaCodecVideoRenderer a81 = null; TextRenderer a82 = null; MetadataRenderer a83 = null; Renderer a84 = null; RenderersFactory a85 = null; TrackSelection a86 = null; TrackSelectionParameters a87 = null; ExoPlaybackException a88 = null; PlaybackException a89 = null; Timeline a90 = null; Tracks a91 = null; TrackGroup a92 = null; Format a93 = null; Metadata a94 = null; Cue a95 = null; Subtitle a96 = null; AppAudio a97 = null; android a98 = null; media a99 = null; exoplayer a100 = null; audio a101 = null; player a102 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaPlayer a0 = null; MediaRecorder a1 = null; AudioTrack a2 = null; AudioRecord a3 = null; AudioManager a4 = null; SoundPool a5 = null; AudioAttributes a6 = null; AudioFormat a7 = null; AudioFocusRequest a8 = null; AudioDeviceInfo a9 = null; AudioDeviceCallback a10 = null; AudioPlaybackConfiguration a11 = null; AudioRecordingConfiguration a12 = null; AudioPolicy a13 = null; AudioRouting a14 = null; AudioEffect a15 = null; Equalizer a16 = null; BassBoost a17 = null; Virtualizer a18 = null; PresetReverb a19 = null; EnvironmentalReverb a20 = null; LoudnessEnhancer a21 = null; Visualizer a22 = null; MediaMetadata a23 = null; MediaMetadataRetriever a24 = null; MediaSession a25 = null; MediaController a26 = null; MediaBrowser a27 = null; MediaBrowserService a28 = null; MediaDescription a29 = null; MediaRouter a30 = null; MediaRouteSelector a31 = null; MediaRouteProvider a32 = null; PlaybackState a33 = null; Rating a34 = null; VolumeProvider a35 = null; MediaScannerConnection a36 = null; Ringtone a37 = null; RingtoneManager a38 = null; ToneGenerator a39 = null; AudioTimestamp a40 = null; AudioPresentation a41 = null; AudioShaper a42 = null; ExoPlayer a43 = null; SimpleExoPlayer a44 = null; Player a45 = null; MediaItem a46 = null; MediaSource a47 = null; ProgressiveMediaSource a48 = null; DashMediaSource a49 = null; HlsMediaSource a50 = null; SmoothStreamingMediaSource a51 = null; RtspMediaSource a52 = null; ConcatenatingMediaSource a53 = null; MergingMediaSource a54 = null; ClippingMediaSource a55 = null; LoopingMediaSource a56 = null; DefaultDataSource a57 = null; DefaultHttpDataSource a58 = null; CacheDataSource a59 = null; SimpleCache a60 = null; DefaultRenderersFactory a61 = null; DefaultTrackSelector a62 = null; TrackSelector a63 = null; LoadControl a64 = null; DefaultLoadControl a65 = null; BandwidthMeter a66 = null; DefaultBandwidthMeter a67 = null; AnalyticsListener a68 = null; PlayerView a69 = null; StyledPlayerView a70 = null; PlayerControlView a71 = null; MediaSessionService a72 = null; MediaLibraryService a73 = null; DefaultMediaNotificationProvider a74 = null; AudioSink a75 = null; DefaultAudioSink a76 = null; AudioProcessor a77 = null; SonicAudioProcessor a78 = null; SilenceSkippingAudioProcessor a79 = null; MediaCodecAudioRenderer a80 = null; MediaCodecVideoRenderer a81 = null; TextRenderer a82 = null; MetadataRenderer a83 = null; Renderer a84 = null; RenderersFactory a85 = null; TrackSelection a86 = null; TrackSelectionParameters a87 = null; ExoPlaybackException a88 = null; PlaybackException a89 = null; Timeline a90 = null; Tracks a91 = null; TrackGroup a92 = null; Format a93 = null; Metadata a94 = null; Cue a95 = null; Subtitle a96 = null; AppAudio a97 = null; android a98 = null; media a99 = null; exoplayer a100 = null; audio a101 = null; player a102 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("MediaPlayer", "null", "AudioRecord", "null", "boolean", "true"),
            keywords("MediaPlayer a = null; AudioRecord b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaPlayer a = null; AudioRecord b = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("const", "AudioContext", "const", "OfflineAudioContext", "const", "BaseAudioContext", "const", "AudioNode", "const", "AudioParam", "const", "AudioBuffer", "const", "AudioBufferSourceNode", "const", "AudioDestinationNode", "const", "AudioListener", "const", "AudioScheduledSourceNode", "const", "AudioWorklet", "const", "AudioWorkletNode", "const", "AudioWorkletProcessor", "const", "AnalyserNode", "const", "BiquadFilterNode", "const", "ChannelMergerNode", "const", "ChannelSplitterNode", "const", "ConstantSourceNode", "const", "ConvolverNode", "const", "DelayNode", "const", "DynamicsCompressorNode", "const", "GainNode", "const", "IIRFilterNode", "const", "MediaElementAudioSourceNode", "const", "MediaStreamAudioDestinationNode", "const", "MediaStreamAudioSourceNode", "const", "MediaStreamTrackAudioSourceNode", "const", "OscillatorNode", "const", "PannerNode", "const", "PeriodicWave", "const", "ScriptProcessorNode", "const", "StereoPannerNode", "const", "WaveShaperNode", "const", "MediaRecorder", "const", "HTMLAudioElement", "const", "HTMLMediaElement", "const", "Audio", "const", "webkitAudioContext", "const", "MediaDevices", "const", "MediaStream", "const", "MediaStreamTrack", "const", "MediaRecorderErrorEvent", "const", "BlobEvent", "const", "AudioProcessingEvent", "const", "OfflineAudioCompletionEvent", "const", "SpeechSynthesis", "const", "SpeechSynthesisUtterance", "const", "SpeechRecognition", "const", "webkitSpeechRecognition", "const", "AudioTrack", "const", "AudioTrackList", "const", "Howler", "const", "Howl", "const", "WaveSurfer", "const", "const", "const", "const", "navigator", "const", "document", "const", "true"),
            keywords("const a0 = AudioContext; const a1 = OfflineAudioContext; const a2 = BaseAudioContext; const a3 = AudioNode; const a4 = AudioParam; const a5 = AudioBuffer; const a6 = AudioBufferSourceNode; const a7 = AudioDestinationNode; const a8 = AudioListener; const a9 = AudioScheduledSourceNode; const a10 = AudioWorklet; const a11 = AudioWorkletNode; const a12 = AudioWorkletProcessor; const a13 = AnalyserNode; const a14 = BiquadFilterNode; const a15 = ChannelMergerNode; const a16 = ChannelSplitterNode; const a17 = ConstantSourceNode; const a18 = ConvolverNode; const a19 = DelayNode; const a20 = DynamicsCompressorNode; const a21 = GainNode; const a22 = IIRFilterNode; const a23 = MediaElementAudioSourceNode; const a24 = MediaStreamAudioDestinationNode; const a25 = MediaStreamAudioSourceNode; const a26 = MediaStreamTrackAudioSourceNode; const a27 = OscillatorNode; const a28 = PannerNode; const a29 = PeriodicWave; const a30 = ScriptProcessorNode; const a31 = StereoPannerNode; const a32 = WaveShaperNode; const a33 = MediaRecorder; const a34 = HTMLAudioElement; const a35 = HTMLMediaElement; const a36 = Audio; const a37 = webkitAudioContext; const a38 = MediaDevices; const a39 = MediaStream; const a40 = MediaStreamTrack; const a41 = MediaRecorderErrorEvent; const a42 = BlobEvent; const a43 = AudioProcessingEvent; const a44 = OfflineAudioCompletionEvent; const a45 = SpeechSynthesis; const a46 = SpeechSynthesisUtterance; const a47 = SpeechRecognition; const a48 = webkitSpeechRecognition; const a49 = AudioTrack; const a50 = AudioTrackList; const a51 = Howler; const a52 = Howl; const a53 = WaveSurfer; const a54 = AppAudio; const a55 = audio; const a56 = media; const a57 = navigator; const a58 = document; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = AudioContext; const a1 = OfflineAudioContext; const a2 = BaseAudioContext; const a3 = AudioNode; const a4 = AudioParam; const a5 = AudioBuffer; const a6 = AudioBufferSourceNode; const a7 = AudioDestinationNode; const a8 = AudioListener; const a9 = AudioScheduledSourceNode; const a10 = AudioWorklet; const a11 = AudioWorkletNode; const a12 = AudioWorkletProcessor; const a13 = AnalyserNode; const a14 = BiquadFilterNode; const a15 = ChannelMergerNode; const a16 = ChannelSplitterNode; const a17 = ConstantSourceNode; const a18 = ConvolverNode; const a19 = DelayNode; const a20 = DynamicsCompressorNode; const a21 = GainNode; const a22 = IIRFilterNode; const a23 = MediaElementAudioSourceNode; const a24 = MediaStreamAudioDestinationNode; const a25 = MediaStreamAudioSourceNode; const a26 = MediaStreamTrackAudioSourceNode; const a27 = OscillatorNode; const a28 = PannerNode; const a29 = PeriodicWave; const a30 = ScriptProcessorNode; const a31 = StereoPannerNode; const a32 = WaveShaperNode; const a33 = MediaRecorder; const a34 = HTMLAudioElement; const a35 = HTMLMediaElement; const a36 = Audio; const a37 = webkitAudioContext; const a38 = MediaDevices; const a39 = MediaStream; const a40 = MediaStreamTrack; const a41 = MediaRecorderErrorEvent; const a42 = BlobEvent; const a43 = AudioProcessingEvent; const a44 = OfflineAudioCompletionEvent; const a45 = SpeechSynthesis; const a46 = SpeechSynthesisUtterance; const a47 = SpeechRecognition; const a48 = webkitSpeechRecognition; const a49 = AudioTrack; const a50 = AudioTrackList; const a51 = Howler; const a52 = Howl; const a53 = WaveSurfer; const a54 = AppAudio; const a55 = audio; const a56 = media; const a57 = navigator; const a58 = document; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "AudioContext", "const", "MediaRecorder", "const", "HTMLAudioElement", "const", "true"),
            keywords("const a = AudioContext; const n = MediaRecorder; const e = HTMLAudioElement; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a = AudioContext; const n = MediaRecorder; const e = HTMLAudioElement; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "AudioContext", "let", "OfflineAudioContext", "let", "BaseAudioContext", "let", "AudioNode", "let", "AudioParam", "let", "AudioBuffer", "let", "AudioBufferSourceNode", "let", "AudioDestinationNode", "let", "AudioListener", "let", "AudioScheduledSourceNode", "let", "AudioWorklet", "let", "AudioWorkletNode", "let", "AudioWorkletProcessor", "let", "AnalyserNode", "let", "BiquadFilterNode", "let", "ChannelMergerNode", "let", "ChannelSplitterNode", "let", "ConstantSourceNode", "let", "ConvolverNode", "let", "DelayNode", "let", "DynamicsCompressorNode", "let", "GainNode", "let", "IIRFilterNode", "let", "MediaElementAudioSourceNode", "let", "MediaStreamAudioDestinationNode", "let", "MediaStreamAudioSourceNode", "let", "MediaStreamTrackAudioSourceNode", "let", "OscillatorNode", "let", "PannerNode", "let", "PeriodicWave", "let", "ScriptProcessorNode", "let", "StereoPannerNode", "let", "WaveShaperNode", "let", "MediaRecorder", "let", "HTMLAudioElement", "let", "HTMLMediaElement", "let", "Audio", "let", "webkitAudioContext", "let", "MediaDevices", "let", "MediaStream", "let", "MediaStreamTrack", "let", "MediaRecorderErrorEvent", "let", "BlobEvent", "let", "AudioProcessingEvent", "let", "OfflineAudioCompletionEvent", "let", "SpeechSynthesis", "let", "SpeechSynthesisUtterance", "let", "SpeechRecognition", "let", "webkitSpeechRecognition", "let", "AudioTrack", "let", "AudioTrackList", "let", "Howler", "let", "Howl", "let", "WaveSurfer", "let", "let", "let", "let", "navigator", "let", "document", "const", "boolean", "true"),
            keywords("let a0: AudioContext = x; let a1: OfflineAudioContext = x; let a2: BaseAudioContext = x; let a3: AudioNode = x; let a4: AudioParam = x; let a5: AudioBuffer = x; let a6: AudioBufferSourceNode = x; let a7: AudioDestinationNode = x; let a8: AudioListener = x; let a9: AudioScheduledSourceNode = x; let a10: AudioWorklet = x; let a11: AudioWorkletNode = x; let a12: AudioWorkletProcessor = x; let a13: AnalyserNode = x; let a14: BiquadFilterNode = x; let a15: ChannelMergerNode = x; let a16: ChannelSplitterNode = x; let a17: ConstantSourceNode = x; let a18: ConvolverNode = x; let a19: DelayNode = x; let a20: DynamicsCompressorNode = x; let a21: GainNode = x; let a22: IIRFilterNode = x; let a23: MediaElementAudioSourceNode = x; let a24: MediaStreamAudioDestinationNode = x; let a25: MediaStreamAudioSourceNode = x; let a26: MediaStreamTrackAudioSourceNode = x; let a27: OscillatorNode = x; let a28: PannerNode = x; let a29: PeriodicWave = x; let a30: ScriptProcessorNode = x; let a31: StereoPannerNode = x; let a32: WaveShaperNode = x; let a33: MediaRecorder = x; let a34: HTMLAudioElement = x; let a35: HTMLMediaElement = x; let a36: Audio = x; let a37: webkitAudioContext = x; let a38: MediaDevices = x; let a39: MediaStream = x; let a40: MediaStreamTrack = x; let a41: MediaRecorderErrorEvent = x; let a42: BlobEvent = x; let a43: AudioProcessingEvent = x; let a44: OfflineAudioCompletionEvent = x; let a45: SpeechSynthesis = x; let a46: SpeechSynthesisUtterance = x; let a47: SpeechRecognition = x; let a48: webkitSpeechRecognition = x; let a49: AudioTrack = x; let a50: AudioTrackList = x; let a51: Howler = x; let a52: Howl = x; let a53: WaveSurfer = x; let a54: AppAudio = x; let a55: audio = x; let a56: media = x; let a57: navigator = x; let a58: document = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: AudioContext = x; let a1: OfflineAudioContext = x; let a2: BaseAudioContext = x; let a3: AudioNode = x; let a4: AudioParam = x; let a5: AudioBuffer = x; let a6: AudioBufferSourceNode = x; let a7: AudioDestinationNode = x; let a8: AudioListener = x; let a9: AudioScheduledSourceNode = x; let a10: AudioWorklet = x; let a11: AudioWorkletNode = x; let a12: AudioWorkletProcessor = x; let a13: AnalyserNode = x; let a14: BiquadFilterNode = x; let a15: ChannelMergerNode = x; let a16: ChannelSplitterNode = x; let a17: ConstantSourceNode = x; let a18: ConvolverNode = x; let a19: DelayNode = x; let a20: DynamicsCompressorNode = x; let a21: GainNode = x; let a22: IIRFilterNode = x; let a23: MediaElementAudioSourceNode = x; let a24: MediaStreamAudioDestinationNode = x; let a25: MediaStreamAudioSourceNode = x; let a26: MediaStreamTrackAudioSourceNode = x; let a27: OscillatorNode = x; let a28: PannerNode = x; let a29: PeriodicWave = x; let a30: ScriptProcessorNode = x; let a31: StereoPannerNode = x; let a32: WaveShaperNode = x; let a33: MediaRecorder = x; let a34: HTMLAudioElement = x; let a35: HTMLMediaElement = x; let a36: Audio = x; let a37: webkitAudioContext = x; let a38: MediaDevices = x; let a39: MediaStream = x; let a40: MediaStreamTrack = x; let a41: MediaRecorderErrorEvent = x; let a42: BlobEvent = x; let a43: AudioProcessingEvent = x; let a44: OfflineAudioCompletionEvent = x; let a45: SpeechSynthesis = x; let a46: SpeechSynthesisUtterance = x; let a47: SpeechRecognition = x; let a48: webkitSpeechRecognition = x; let a49: AudioTrack = x; let a50: AudioTrackList = x; let a51: Howler = x; let a52: Howl = x; let a53: WaveSurfer = x; let a54: AppAudio = x; let a55: audio = x; let a56: media = x; let a57: navigator = x; let a58: document = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "AudioContext", "const", "true"),
            keywords("let a: AudioContext = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: AudioContext = x; const y = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "AVAudioPlayer", "var", "AVAudioRecorder", "var", "AVAudioSession", "var", "AVPlayer", "var", "AVPlayerItem", "var", "AVPlayerLayer", "var", "AVQueuePlayer", "var", "AVAudioEngine", "var", "AVAudioNode", "var", "AVAudioUnit", "var", "AVAudioUnitEffect", "var", "AVAudioUnitEQ", "var", "AVAudioUnitReverb", "var", "AVAudioUnitDelay", "var", "AVAudioUnitDistortion", "var", "AVAudioUnitTimePitch", "var", "AVAudioUnitVarispeed", "var", "AVAudioUnitSampler", "var", "AVAudioUnitMIDIInstrument", "var", "AVAudioMixerNode", "var", "AVAudioInputNode", "var", "AVAudioOutputNode", "var", "AVAudioPlayerNode", "var", "AVAudioPCMBuffer", "var", "AVAudioBuffer", "var", "AVAudioCompressedBuffer", "var", "AVAudioFormat", "var", "AVAudioChannelLayout", "var", "AVAudioConverter", "var", "AVAudioFile", "var", "AVAudioTime", "var", "AVAudioSessionRouteDescription", "var", "AVAudioSessionPortDescription", "var", "AVAudioSessionChannelDescription", "var", "AVAudioSessionDataSourceDescription", "var", "AVAudioRecorderDelegate", "var", "AVAudioPlayerDelegate", "var", "AVPlayerItemOutput", "var", "AVPlayerItemVideoOutput", "var", "AVPlayerItemMetadataOutput", "var", "AVPlayerItemLegibleOutput", "var", "AVPlayerItemTrack", "var", "AVAsset", "var", "AVURLAsset", "var", "AVAssetTrack", "var", "AVAssetReader", "var", "AVAssetWriter", "var", "AVAssetExportSession", "var", "AVMetadataItem", "var", "AVSpeechSynthesizer", "var", "AVSpeechUtterance", "var", "AVSpeechSynthesisVoice", "var", "SFSpeechRecognizer", "var", "MPMusicPlayerController", "var", "MPRemoteCommandCenter", "var", "MPNowPlayingInfoCenter", "var", "MPVolumeView", "var", "AVRoutePickerView", "var", "AVPictureInPictureController", "var", "AVPlayerViewController", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: AVAudioPlayer = x; var a1: AVAudioRecorder = x; var a2: AVAudioSession = x; var a3: AVPlayer = x; var a4: AVPlayerItem = x; var a5: AVPlayerLayer = x; var a6: AVQueuePlayer = x; var a7: AVAudioEngine = x; var a8: AVAudioNode = x; var a9: AVAudioUnit = x; var a10: AVAudioUnitEffect = x; var a11: AVAudioUnitEQ = x; var a12: AVAudioUnitReverb = x; var a13: AVAudioUnitDelay = x; var a14: AVAudioUnitDistortion = x; var a15: AVAudioUnitTimePitch = x; var a16: AVAudioUnitVarispeed = x; var a17: AVAudioUnitSampler = x; var a18: AVAudioUnitMIDIInstrument = x; var a19: AVAudioMixerNode = x; var a20: AVAudioInputNode = x; var a21: AVAudioOutputNode = x; var a22: AVAudioPlayerNode = x; var a23: AVAudioPCMBuffer = x; var a24: AVAudioBuffer = x; var a25: AVAudioCompressedBuffer = x; var a26: AVAudioFormat = x; var a27: AVAudioChannelLayout = x; var a28: AVAudioConverter = x; var a29: AVAudioFile = x; var a30: AVAudioTime = x; var a31: AVAudioSessionRouteDescription = x; var a32: AVAudioSessionPortDescription = x; var a33: AVAudioSessionChannelDescription = x; var a34: AVAudioSessionDataSourceDescription = x; var a35: AVAudioRecorderDelegate = x; var a36: AVAudioPlayerDelegate = x; var a37: AVPlayerItemOutput = x; var a38: AVPlayerItemVideoOutput = x; var a39: AVPlayerItemMetadataOutput = x; var a40: AVPlayerItemLegibleOutput = x; var a41: AVPlayerItemTrack = x; var a42: AVAsset = x; var a43: AVURLAsset = x; var a44: AVAssetTrack = x; var a45: AVAssetReader = x; var a46: AVAssetWriter = x; var a47: AVAssetExportSession = x; var a48: AVMetadataItem = x; var a49: AVSpeechSynthesizer = x; var a50: AVSpeechUtterance = x; var a51: AVSpeechSynthesisVoice = x; var a52: SFSpeechRecognizer = x; var a53: MPMusicPlayerController = x; var a54: MPRemoteCommandCenter = x; var a55: MPNowPlayingInfoCenter = x; var a56: MPVolumeView = x; var a57: AVRoutePickerView = x; var a58: AVPictureInPictureController = x; var a59: AVPlayerViewController = x; var a60: AppAudio = x; var a61: AVFoundation = x; var a62: AudioToolbox = x; var a63: MediaPlayer = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AVAudioPlayer = x; var a1: AVAudioRecorder = x; var a2: AVAudioSession = x; var a3: AVPlayer = x; var a4: AVPlayerItem = x; var a5: AVPlayerLayer = x; var a6: AVQueuePlayer = x; var a7: AVAudioEngine = x; var a8: AVAudioNode = x; var a9: AVAudioUnit = x; var a10: AVAudioUnitEffect = x; var a11: AVAudioUnitEQ = x; var a12: AVAudioUnitReverb = x; var a13: AVAudioUnitDelay = x; var a14: AVAudioUnitDistortion = x; var a15: AVAudioUnitTimePitch = x; var a16: AVAudioUnitVarispeed = x; var a17: AVAudioUnitSampler = x; var a18: AVAudioUnitMIDIInstrument = x; var a19: AVAudioMixerNode = x; var a20: AVAudioInputNode = x; var a21: AVAudioOutputNode = x; var a22: AVAudioPlayerNode = x; var a23: AVAudioPCMBuffer = x; var a24: AVAudioBuffer = x; var a25: AVAudioCompressedBuffer = x; var a26: AVAudioFormat = x; var a27: AVAudioChannelLayout = x; var a28: AVAudioConverter = x; var a29: AVAudioFile = x; var a30: AVAudioTime = x; var a31: AVAudioSessionRouteDescription = x; var a32: AVAudioSessionPortDescription = x; var a33: AVAudioSessionChannelDescription = x; var a34: AVAudioSessionDataSourceDescription = x; var a35: AVAudioRecorderDelegate = x; var a36: AVAudioPlayerDelegate = x; var a37: AVPlayerItemOutput = x; var a38: AVPlayerItemVideoOutput = x; var a39: AVPlayerItemMetadataOutput = x; var a40: AVPlayerItemLegibleOutput = x; var a41: AVPlayerItemTrack = x; var a42: AVAsset = x; var a43: AVURLAsset = x; var a44: AVAssetTrack = x; var a45: AVAssetReader = x; var a46: AVAssetWriter = x; var a47: AVAssetExportSession = x; var a48: AVMetadataItem = x; var a49: AVSpeechSynthesizer = x; var a50: AVSpeechUtterance = x; var a51: AVSpeechSynthesisVoice = x; var a52: SFSpeechRecognizer = x; var a53: MPMusicPlayerController = x; var a54: MPRemoteCommandCenter = x; var a55: MPNowPlayingInfoCenter = x; var a56: MPVolumeView = x; var a57: AVRoutePickerView = x; var a58: AVPictureInPictureController = x; var a59: AVPlayerViewController = x; var a60: AppAudio = x; var a61: AVFoundation = x; var a62: AudioToolbox = x; var a63: MediaPlayer = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "AVAudioPlayer", "var", "AVAudioSession", "var", "var", "AVPlayer", "let", "true"),
            keywords("var a: AVAudioPlayer = c; var b: AVAudioSession = m; var c: AVFoundation = k; var d: AVPlayer = q; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: AVAudioPlayer = c; var b: AVAudioSession = m; var c: AVFoundation = k; var d: AVPlayer = q; let y = true", SyntaxLanguage.SWIFT)
        )
    }

    @Test
    fun audio326DartScalaCsGroovy() {
        // v0.1.326 audio audit: Dart AudioPlayer and AudioRecorder, Scala MediaPlayer and ExoPlayer, C# MediaPlayer and WaveOutEvent, Groovy MediaPlayer and ExoPlayer dye.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("var", "AudioPlayer", "var", "AudioRecorder", "var", "Record", "var", "AudioSource", "var", "ConcatenatingAudioSource", "var", "ClippingAudioSource", "var", "SilenceAudioSource", "var", "UriAudioSource", "var", "StreamAudioSource", "var", "LockCachingAudioSource", "var", "AudioLoadConfiguration", "var", "AndroidLoadControl", "var", "DarwinLoadControl", "var", "PlayerState", "var", "ProcessingState", "var", "LoopMode", "var", "ShuffleMode", "var", "PlaybackEvent", "var", "IcyMetadata", "var", "IcyInfo", "var", "PositionData", "var", "AudioSession", "var", "AudioSessionConfiguration", "var", "AndroidAudioManager", "var", "RecordConfig", "var", "Amplitude", "var", "InputDevice", "var", "AudioEncoder", "var", "AudioInterruptionEvent", "var", "AudioBecomingNoisyEvent", "var", "AudioDevicesChangedEvent", "var", "AndroidAudioFocusGainType", "var", "AndroidAudioAttributes", "var", "AndroidAudioUsage", "var", "AndroidAudioContentType", "var", "AndroidAudioFlags", "var", "AVAudioSessionCategory", "var", "AVAudioSessionMode", "var", "AVAudioSessionCategoryOptions", "var", "AVAudioSessionRouteSharingPolicy", "var", "AVAudioSessionSetActiveOptions", "var", "FlutterSoundPlayer", "var", "FlutterSoundRecorder", "var", "AssetsAudioPlayer", "var", "Audio", "var", "Audios", "var", "Metas", "var", "Playlist", "var", "Playing", "var", "RealtimePlayingInfos", "var", "var", "var", "var", "var", "var", "true"),
            keywords("var a0: AudioPlayer = x; var a1: AudioRecorder = x; var a2: Record = x; var a3: AudioSource = x; var a4: ConcatenatingAudioSource = x; var a5: ClippingAudioSource = x; var a6: SilenceAudioSource = x; var a7: UriAudioSource = x; var a8: StreamAudioSource = x; var a9: LockCachingAudioSource = x; var a10: AudioLoadConfiguration = x; var a11: AndroidLoadControl = x; var a12: DarwinLoadControl = x; var a13: PlayerState = x; var a14: ProcessingState = x; var a15: LoopMode = x; var a16: ShuffleMode = x; var a17: PlaybackEvent = x; var a18: IcyMetadata = x; var a19: IcyInfo = x; var a20: PositionData = x; var a21: AudioSession = x; var a22: AudioSessionConfiguration = x; var a23: AndroidAudioManager = x; var a24: RecordConfig = x; var a25: Amplitude = x; var a26: InputDevice = x; var a27: AudioEncoder = x; var a28: AudioInterruptionEvent = x; var a29: AudioBecomingNoisyEvent = x; var a30: AudioDevicesChangedEvent = x; var a31: AndroidAudioFocusGainType = x; var a32: AndroidAudioAttributes = x; var a33: AndroidAudioUsage = x; var a34: AndroidAudioContentType = x; var a35: AndroidAudioFlags = x; var a36: AVAudioSessionCategory = x; var a37: AVAudioSessionMode = x; var a38: AVAudioSessionCategoryOptions = x; var a39: AVAudioSessionRouteSharingPolicy = x; var a40: AVAudioSessionSetActiveOptions = x; var a41: FlutterSoundPlayer = x; var a42: FlutterSoundRecorder = x; var a43: AssetsAudioPlayer = x; var a44: Audio = x; var a45: Audios = x; var a46: Metas = x; var a47: Playlist = x; var a48: Playing = x; var a49: RealtimePlayingInfos = x; var a50: AppAudio = x; var a51: just_audio = x; var a52: audioplayers = x; var a53: record = x; var a54: audio_session = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: AudioPlayer = x; var a1: AudioRecorder = x; var a2: Record = x; var a3: AudioSource = x; var a4: ConcatenatingAudioSource = x; var a5: ClippingAudioSource = x; var a6: SilenceAudioSource = x; var a7: UriAudioSource = x; var a8: StreamAudioSource = x; var a9: LockCachingAudioSource = x; var a10: AudioLoadConfiguration = x; var a11: AndroidLoadControl = x; var a12: DarwinLoadControl = x; var a13: PlayerState = x; var a14: ProcessingState = x; var a15: LoopMode = x; var a16: ShuffleMode = x; var a17: PlaybackEvent = x; var a18: IcyMetadata = x; var a19: IcyInfo = x; var a20: PositionData = x; var a21: AudioSession = x; var a22: AudioSessionConfiguration = x; var a23: AndroidAudioManager = x; var a24: RecordConfig = x; var a25: Amplitude = x; var a26: InputDevice = x; var a27: AudioEncoder = x; var a28: AudioInterruptionEvent = x; var a29: AudioBecomingNoisyEvent = x; var a30: AudioDevicesChangedEvent = x; var a31: AndroidAudioFocusGainType = x; var a32: AndroidAudioAttributes = x; var a33: AndroidAudioUsage = x; var a34: AndroidAudioContentType = x; var a35: AndroidAudioFlags = x; var a36: AVAudioSessionCategory = x; var a37: AVAudioSessionMode = x; var a38: AVAudioSessionCategoryOptions = x; var a39: AVAudioSessionRouteSharingPolicy = x; var a40: AVAudioSessionSetActiveOptions = x; var a41: FlutterSoundPlayer = x; var a42: FlutterSoundRecorder = x; var a43: AssetsAudioPlayer = x; var a44: Audio = x; var a45: Audios = x; var a46: Metas = x; var a47: Playlist = x; var a48: Playing = x; var a49: RealtimePlayingInfos = x; var a50: AppAudio = x; var a51: just_audio = x; var a52: audioplayers = x; var a53: record = x; var a54: audio_session = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "AudioPlayer", "var", "AudioRecorder", "var", "var", "true"),
            keywords("var a: AudioPlayer = f; var b: AudioRecorder = c; var c: AppAudio = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a: AudioPlayer = f; var b: AudioRecorder = c; var c: AppAudio = g; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("val", "MediaPlayer", "null", "val", "MediaRecorder", "null", "val", "AudioTrack", "null", "val", "AudioRecord", "null", "val", "AudioManager", "null", "val", "SoundPool", "null", "val", "AudioAttributes", "null", "val", "AudioFormat", "null", "val", "AudioFocusRequest", "null", "val", "AudioDeviceInfo", "null", "val", "AudioDeviceCallback", "null", "val", "AudioPlaybackConfiguration", "null", "val", "AudioRecordingConfiguration", "null", "val", "AudioPolicy", "null", "val", "AudioRouting", "null", "val", "AudioEffect", "null", "val", "Equalizer", "null", "val", "BassBoost", "null", "val", "Virtualizer", "null", "val", "PresetReverb", "null", "val", "EnvironmentalReverb", "null", "val", "LoudnessEnhancer", "null", "val", "Visualizer", "null", "val", "MediaMetadata", "null", "val", "MediaMetadataRetriever", "null", "val", "MediaSession", "null", "val", "MediaController", "null", "val", "MediaBrowser", "null", "val", "MediaBrowserService", "null", "val", "MediaDescription", "null", "val", "MediaRouter", "null", "val", "MediaRouteSelector", "null", "val", "MediaRouteProvider", "null", "val", "PlaybackState", "null", "val", "Rating", "null", "val", "VolumeProvider", "null", "val", "MediaScannerConnection", "null", "val", "Ringtone", "null", "val", "RingtoneManager", "null", "val", "ToneGenerator", "null", "val", "AudioTimestamp", "null", "val", "AudioPresentation", "null", "val", "AudioShaper", "null", "val", "ExoPlayer", "null", "val", "SimpleExoPlayer", "null", "val", "Player", "null", "val", "MediaItem", "null", "val", "MediaSource", "null", "val", "ProgressiveMediaSource", "null", "val", "DashMediaSource", "null", "val", "HlsMediaSource", "null", "val", "SmoothStreamingMediaSource", "null", "val", "RtspMediaSource", "null", "val", "ConcatenatingMediaSource", "null", "val", "MergingMediaSource", "null", "val", "ClippingMediaSource", "null", "val", "LoopingMediaSource", "null", "val", "DefaultDataSource", "null", "val", "DefaultHttpDataSource", "null", "val", "CacheDataSource", "null", "val", "SimpleCache", "null", "val", "DefaultRenderersFactory", "null", "val", "DefaultTrackSelector", "null", "val", "TrackSelector", "null", "val", "LoadControl", "null", "val", "DefaultLoadControl", "null", "val", "BandwidthMeter", "null", "val", "DefaultBandwidthMeter", "null", "val", "AnalyticsListener", "null", "val", "PlayerView", "null", "val", "StyledPlayerView", "null", "val", "PlayerControlView", "null", "val", "MediaSessionService", "null", "val", "MediaLibraryService", "null", "val", "DefaultMediaNotificationProvider", "null", "val", "AudioSink", "null", "val", "DefaultAudioSink", "null", "val", "AudioProcessor", "null", "val", "SonicAudioProcessor", "null", "val", "SilenceSkippingAudioProcessor", "null", "val", "MediaCodecAudioRenderer", "null", "val", "MediaCodecVideoRenderer", "null", "val", "TextRenderer", "null", "val", "MetadataRenderer", "null", "val", "Renderer", "null", "val", "RenderersFactory", "null", "val", "TrackSelection", "null", "val", "TrackSelectionParameters", "null", "val", "ExoPlaybackException", "null", "val", "PlaybackException", "null", "val", "Timeline", "null", "val", "Tracks", "null", "val", "TrackGroup", "null", "val", "Format", "null", "val", "Metadata", "null", "val", "Cue", "null", "val", "Subtitle", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: MediaPlayer = null; val a1: MediaRecorder = null; val a2: AudioTrack = null; val a3: AudioRecord = null; val a4: AudioManager = null; val a5: SoundPool = null; val a6: AudioAttributes = null; val a7: AudioFormat = null; val a8: AudioFocusRequest = null; val a9: AudioDeviceInfo = null; val a10: AudioDeviceCallback = null; val a11: AudioPlaybackConfiguration = null; val a12: AudioRecordingConfiguration = null; val a13: AudioPolicy = null; val a14: AudioRouting = null; val a15: AudioEffect = null; val a16: Equalizer = null; val a17: BassBoost = null; val a18: Virtualizer = null; val a19: PresetReverb = null; val a20: EnvironmentalReverb = null; val a21: LoudnessEnhancer = null; val a22: Visualizer = null; val a23: MediaMetadata = null; val a24: MediaMetadataRetriever = null; val a25: MediaSession = null; val a26: MediaController = null; val a27: MediaBrowser = null; val a28: MediaBrowserService = null; val a29: MediaDescription = null; val a30: MediaRouter = null; val a31: MediaRouteSelector = null; val a32: MediaRouteProvider = null; val a33: PlaybackState = null; val a34: Rating = null; val a35: VolumeProvider = null; val a36: MediaScannerConnection = null; val a37: Ringtone = null; val a38: RingtoneManager = null; val a39: ToneGenerator = null; val a40: AudioTimestamp = null; val a41: AudioPresentation = null; val a42: AudioShaper = null; val a43: ExoPlayer = null; val a44: SimpleExoPlayer = null; val a45: Player = null; val a46: MediaItem = null; val a47: MediaSource = null; val a48: ProgressiveMediaSource = null; val a49: DashMediaSource = null; val a50: HlsMediaSource = null; val a51: SmoothStreamingMediaSource = null; val a52: RtspMediaSource = null; val a53: ConcatenatingMediaSource = null; val a54: MergingMediaSource = null; val a55: ClippingMediaSource = null; val a56: LoopingMediaSource = null; val a57: DefaultDataSource = null; val a58: DefaultHttpDataSource = null; val a59: CacheDataSource = null; val a60: SimpleCache = null; val a61: DefaultRenderersFactory = null; val a62: DefaultTrackSelector = null; val a63: TrackSelector = null; val a64: LoadControl = null; val a65: DefaultLoadControl = null; val a66: BandwidthMeter = null; val a67: DefaultBandwidthMeter = null; val a68: AnalyticsListener = null; val a69: PlayerView = null; val a70: StyledPlayerView = null; val a71: PlayerControlView = null; val a72: MediaSessionService = null; val a73: MediaLibraryService = null; val a74: DefaultMediaNotificationProvider = null; val a75: AudioSink = null; val a76: DefaultAudioSink = null; val a77: AudioProcessor = null; val a78: SonicAudioProcessor = null; val a79: SilenceSkippingAudioProcessor = null; val a80: MediaCodecAudioRenderer = null; val a81: MediaCodecVideoRenderer = null; val a82: TextRenderer = null; val a83: MetadataRenderer = null; val a84: Renderer = null; val a85: RenderersFactory = null; val a86: TrackSelection = null; val a87: TrackSelectionParameters = null; val a88: ExoPlaybackException = null; val a89: PlaybackException = null; val a90: Timeline = null; val a91: Tracks = null; val a92: TrackGroup = null; val a93: Format = null; val a94: Metadata = null; val a95: Cue = null; val a96: Subtitle = null; val a97: AppAudio = null; val a98: android = null; val a99: media = null; val a100: audio = null; val a101: player = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: MediaPlayer = null; val a1: MediaRecorder = null; val a2: AudioTrack = null; val a3: AudioRecord = null; val a4: AudioManager = null; val a5: SoundPool = null; val a6: AudioAttributes = null; val a7: AudioFormat = null; val a8: AudioFocusRequest = null; val a9: AudioDeviceInfo = null; val a10: AudioDeviceCallback = null; val a11: AudioPlaybackConfiguration = null; val a12: AudioRecordingConfiguration = null; val a13: AudioPolicy = null; val a14: AudioRouting = null; val a15: AudioEffect = null; val a16: Equalizer = null; val a17: BassBoost = null; val a18: Virtualizer = null; val a19: PresetReverb = null; val a20: EnvironmentalReverb = null; val a21: LoudnessEnhancer = null; val a22: Visualizer = null; val a23: MediaMetadata = null; val a24: MediaMetadataRetriever = null; val a25: MediaSession = null; val a26: MediaController = null; val a27: MediaBrowser = null; val a28: MediaBrowserService = null; val a29: MediaDescription = null; val a30: MediaRouter = null; val a31: MediaRouteSelector = null; val a32: MediaRouteProvider = null; val a33: PlaybackState = null; val a34: Rating = null; val a35: VolumeProvider = null; val a36: MediaScannerConnection = null; val a37: Ringtone = null; val a38: RingtoneManager = null; val a39: ToneGenerator = null; val a40: AudioTimestamp = null; val a41: AudioPresentation = null; val a42: AudioShaper = null; val a43: ExoPlayer = null; val a44: SimpleExoPlayer = null; val a45: Player = null; val a46: MediaItem = null; val a47: MediaSource = null; val a48: ProgressiveMediaSource = null; val a49: DashMediaSource = null; val a50: HlsMediaSource = null; val a51: SmoothStreamingMediaSource = null; val a52: RtspMediaSource = null; val a53: ConcatenatingMediaSource = null; val a54: MergingMediaSource = null; val a55: ClippingMediaSource = null; val a56: LoopingMediaSource = null; val a57: DefaultDataSource = null; val a58: DefaultHttpDataSource = null; val a59: CacheDataSource = null; val a60: SimpleCache = null; val a61: DefaultRenderersFactory = null; val a62: DefaultTrackSelector = null; val a63: TrackSelector = null; val a64: LoadControl = null; val a65: DefaultLoadControl = null; val a66: BandwidthMeter = null; val a67: DefaultBandwidthMeter = null; val a68: AnalyticsListener = null; val a69: PlayerView = null; val a70: StyledPlayerView = null; val a71: PlayerControlView = null; val a72: MediaSessionService = null; val a73: MediaLibraryService = null; val a74: DefaultMediaNotificationProvider = null; val a75: AudioSink = null; val a76: DefaultAudioSink = null; val a77: AudioProcessor = null; val a78: SonicAudioProcessor = null; val a79: SilenceSkippingAudioProcessor = null; val a80: MediaCodecAudioRenderer = null; val a81: MediaCodecVideoRenderer = null; val a82: TextRenderer = null; val a83: MetadataRenderer = null; val a84: Renderer = null; val a85: RenderersFactory = null; val a86: TrackSelection = null; val a87: TrackSelectionParameters = null; val a88: ExoPlaybackException = null; val a89: PlaybackException = null; val a90: Timeline = null; val a91: Tracks = null; val a92: TrackGroup = null; val a93: Format = null; val a94: Metadata = null; val a95: Cue = null; val a96: Subtitle = null; val a97: AppAudio = null; val a98: android = null; val a99: media = null; val a100: audio = null; val a101: player = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "MediaPlayer", "null", "val", "ExoPlayer", "null", "val", "true"),
            keywords("val a: MediaPlayer = null; val b: ExoPlayer = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a: MediaPlayer = null; val b: ExoPlayer = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("MediaPlayer", "null", "MediaElement", "null", "WaveOutEvent", "null", "WaveInEvent", "null", "WaveFileReader", "null", "WaveFileWriter", "null", "Mp3FileReader", "null", "AudioFileReader", "null", "WaveStream", "null", "WaveFormat", "null", "WaveChannel32", "null", "WaveMixerStream32", "null", "WaveOut", "null", "WaveIn", "null", "AsioOut", "null", "WasapiOut", "null", "WasapiCapture", "null", "DirectSoundOut", "null", "BufferedWaveProvider", "null", "MixingSampleProvider", "null", "SampleChannel", "null", "VolumeSampleProvider", "null", "PanningSampleProvider", "null", "MeteringSampleProvider", "null", "ISampleProvider", "null", "IWaveProvider", "null", "IWavePlayer", "null", "IWaveIn", "null", "SoundPlayer", "null", "SystemSounds", "null", "MediaPlayerElement", "null", "MediaTransportControls", "null", "AudioGraph", "null", "AudioDeviceInputNode", "null", "AudioDeviceOutputNode", "null", "AudioFileInputNode", "null", "AudioFileOutputNode", "null", "AudioFrameInputNode", "null", "AudioFrameOutputNode", "null", "AudioSubmixNode", "null", "AudioEmitter", "null", "AudioListener", "null", "SpeechSynthesizer", "null", "SpeechRecognizer", "null", "WindowsMediaPlayer", "null", "AxWindowsMediaPlayer", "null", "LibVLC", "null", "IMediaManager", "null", "MediaItem", "null", "MediaNotificationManager", "null", "IAudioManager", "null", "IAudioPlayer", "null", "IAudioRecorder", "null", "AudioRecorderOptions", "null", "AudioStream", "null", "null", "null", "null", "Windows", "null", "null", "bool", "true"),
            keywords("MediaPlayer a0 = null; MediaElement a1 = null; WaveOutEvent a2 = null; WaveInEvent a3 = null; WaveFileReader a4 = null; WaveFileWriter a5 = null; Mp3FileReader a6 = null; AudioFileReader a7 = null; WaveStream a8 = null; WaveFormat a9 = null; WaveChannel32 a10 = null; WaveMixerStream32 a11 = null; WaveOut a12 = null; WaveIn a13 = null; AsioOut a14 = null; WasapiOut a15 = null; WasapiCapture a16 = null; DirectSoundOut a17 = null; BufferedWaveProvider a18 = null; MixingSampleProvider a19 = null; SampleChannel a20 = null; VolumeSampleProvider a21 = null; PanningSampleProvider a22 = null; MeteringSampleProvider a23 = null; ISampleProvider a24 = null; IWaveProvider a25 = null; IWavePlayer a26 = null; IWaveIn a27 = null; SoundPlayer a28 = null; SystemSounds a29 = null; MediaPlayerElement a30 = null; MediaTransportControls a31 = null; AudioGraph a32 = null; AudioDeviceInputNode a33 = null; AudioDeviceOutputNode a34 = null; AudioFileInputNode a35 = null; AudioFileOutputNode a36 = null; AudioFrameInputNode a37 = null; AudioFrameOutputNode a38 = null; AudioSubmixNode a39 = null; AudioEmitter a40 = null; AudioListener a41 = null; SpeechSynthesizer a42 = null; SpeechRecognizer a43 = null; WindowsMediaPlayer a44 = null; AxWindowsMediaPlayer a45 = null; LibVLC a46 = null; IMediaManager a47 = null; MediaItem a48 = null; MediaNotificationManager a49 = null; IAudioManager a50 = null; IAudioPlayer a51 = null; IAudioRecorder a52 = null; AudioRecorderOptions a53 = null; AudioStream a54 = null; AppAudio a55 = null; NAudio a56 = null; Microsoft a57 = null; Windows a58 = null; Plugin a59 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaPlayer a0 = null; MediaElement a1 = null; WaveOutEvent a2 = null; WaveInEvent a3 = null; WaveFileReader a4 = null; WaveFileWriter a5 = null; Mp3FileReader a6 = null; AudioFileReader a7 = null; WaveStream a8 = null; WaveFormat a9 = null; WaveChannel32 a10 = null; WaveMixerStream32 a11 = null; WaveOut a12 = null; WaveIn a13 = null; AsioOut a14 = null; WasapiOut a15 = null; WasapiCapture a16 = null; DirectSoundOut a17 = null; BufferedWaveProvider a18 = null; MixingSampleProvider a19 = null; SampleChannel a20 = null; VolumeSampleProvider a21 = null; PanningSampleProvider a22 = null; MeteringSampleProvider a23 = null; ISampleProvider a24 = null; IWaveProvider a25 = null; IWavePlayer a26 = null; IWaveIn a27 = null; SoundPlayer a28 = null; SystemSounds a29 = null; MediaPlayerElement a30 = null; MediaTransportControls a31 = null; AudioGraph a32 = null; AudioDeviceInputNode a33 = null; AudioDeviceOutputNode a34 = null; AudioFileInputNode a35 = null; AudioFileOutputNode a36 = null; AudioFrameInputNode a37 = null; AudioFrameOutputNode a38 = null; AudioSubmixNode a39 = null; AudioEmitter a40 = null; AudioListener a41 = null; SpeechSynthesizer a42 = null; SpeechRecognizer a43 = null; WindowsMediaPlayer a44 = null; AxWindowsMediaPlayer a45 = null; LibVLC a46 = null; IMediaManager a47 = null; MediaItem a48 = null; MediaNotificationManager a49 = null; IAudioManager a50 = null; IAudioPlayer a51 = null; IAudioRecorder a52 = null; AudioRecorderOptions a53 = null; AudioStream a54 = null; AppAudio a55 = null; NAudio a56 = null; Microsoft a57 = null; Windows a58 = null; Plugin a59 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("MediaPlayer", "null", "WaveOutEvent", "null", "bool", "true"),
            keywords("MediaPlayer a = null; WaveOutEvent b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaPlayer a = null; WaveOutEvent b = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("MediaPlayer", "null", "MediaRecorder", "null", "AudioTrack", "null", "AudioRecord", "null", "AudioManager", "null", "SoundPool", "null", "AudioAttributes", "null", "AudioFormat", "null", "AudioFocusRequest", "null", "AudioDeviceInfo", "null", "AudioDeviceCallback", "null", "AudioPlaybackConfiguration", "null", "AudioRecordingConfiguration", "null", "AudioPolicy", "null", "AudioRouting", "null", "AudioEffect", "null", "Equalizer", "null", "BassBoost", "null", "Virtualizer", "null", "PresetReverb", "null", "EnvironmentalReverb", "null", "LoudnessEnhancer", "null", "Visualizer", "null", "MediaMetadata", "null", "MediaMetadataRetriever", "null", "MediaSession", "null", "MediaController", "null", "MediaBrowser", "null", "MediaBrowserService", "null", "MediaDescription", "null", "MediaRouter", "null", "MediaRouteSelector", "null", "MediaRouteProvider", "null", "PlaybackState", "null", "Rating", "null", "VolumeProvider", "null", "MediaScannerConnection", "null", "Ringtone", "null", "RingtoneManager", "null", "ToneGenerator", "null", "AudioTimestamp", "null", "AudioPresentation", "null", "AudioShaper", "null", "ExoPlayer", "null", "SimpleExoPlayer", "null", "Player", "null", "MediaItem", "null", "MediaSource", "null", "ProgressiveMediaSource", "null", "DashMediaSource", "null", "HlsMediaSource", "null", "SmoothStreamingMediaSource", "null", "RtspMediaSource", "null", "ConcatenatingMediaSource", "null", "MergingMediaSource", "null", "ClippingMediaSource", "null", "LoopingMediaSource", "null", "DefaultDataSource", "null", "DefaultHttpDataSource", "null", "CacheDataSource", "null", "SimpleCache", "null", "DefaultRenderersFactory", "null", "DefaultTrackSelector", "null", "TrackSelector", "null", "LoadControl", "null", "DefaultLoadControl", "null", "BandwidthMeter", "null", "DefaultBandwidthMeter", "null", "AnalyticsListener", "null", "PlayerView", "null", "StyledPlayerView", "null", "PlayerControlView", "null", "MediaSessionService", "null", "MediaLibraryService", "null", "DefaultMediaNotificationProvider", "null", "AudioSink", "null", "DefaultAudioSink", "null", "AudioProcessor", "null", "SonicAudioProcessor", "null", "SilenceSkippingAudioProcessor", "null", "MediaCodecAudioRenderer", "null", "MediaCodecVideoRenderer", "null", "TextRenderer", "null", "MetadataRenderer", "null", "Renderer", "null", "RenderersFactory", "null", "TrackSelection", "null", "TrackSelectionParameters", "null", "ExoPlaybackException", "null", "PlaybackException", "null", "Timeline", "null", "Tracks", "null", "TrackGroup", "null", "Format", "null", "Metadata", "null", "Cue", "null", "Subtitle", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("MediaPlayer a0 = null; MediaRecorder a1 = null; AudioTrack a2 = null; AudioRecord a3 = null; AudioManager a4 = null; SoundPool a5 = null; AudioAttributes a6 = null; AudioFormat a7 = null; AudioFocusRequest a8 = null; AudioDeviceInfo a9 = null; AudioDeviceCallback a10 = null; AudioPlaybackConfiguration a11 = null; AudioRecordingConfiguration a12 = null; AudioPolicy a13 = null; AudioRouting a14 = null; AudioEffect a15 = null; Equalizer a16 = null; BassBoost a17 = null; Virtualizer a18 = null; PresetReverb a19 = null; EnvironmentalReverb a20 = null; LoudnessEnhancer a21 = null; Visualizer a22 = null; MediaMetadata a23 = null; MediaMetadataRetriever a24 = null; MediaSession a25 = null; MediaController a26 = null; MediaBrowser a27 = null; MediaBrowserService a28 = null; MediaDescription a29 = null; MediaRouter a30 = null; MediaRouteSelector a31 = null; MediaRouteProvider a32 = null; PlaybackState a33 = null; Rating a34 = null; VolumeProvider a35 = null; MediaScannerConnection a36 = null; Ringtone a37 = null; RingtoneManager a38 = null; ToneGenerator a39 = null; AudioTimestamp a40 = null; AudioPresentation a41 = null; AudioShaper a42 = null; ExoPlayer a43 = null; SimpleExoPlayer a44 = null; Player a45 = null; MediaItem a46 = null; MediaSource a47 = null; ProgressiveMediaSource a48 = null; DashMediaSource a49 = null; HlsMediaSource a50 = null; SmoothStreamingMediaSource a51 = null; RtspMediaSource a52 = null; ConcatenatingMediaSource a53 = null; MergingMediaSource a54 = null; ClippingMediaSource a55 = null; LoopingMediaSource a56 = null; DefaultDataSource a57 = null; DefaultHttpDataSource a58 = null; CacheDataSource a59 = null; SimpleCache a60 = null; DefaultRenderersFactory a61 = null; DefaultTrackSelector a62 = null; TrackSelector a63 = null; LoadControl a64 = null; DefaultLoadControl a65 = null; BandwidthMeter a66 = null; DefaultBandwidthMeter a67 = null; AnalyticsListener a68 = null; PlayerView a69 = null; StyledPlayerView a70 = null; PlayerControlView a71 = null; MediaSessionService a72 = null; MediaLibraryService a73 = null; DefaultMediaNotificationProvider a74 = null; AudioSink a75 = null; DefaultAudioSink a76 = null; AudioProcessor a77 = null; SonicAudioProcessor a78 = null; SilenceSkippingAudioProcessor a79 = null; MediaCodecAudioRenderer a80 = null; MediaCodecVideoRenderer a81 = null; TextRenderer a82 = null; MetadataRenderer a83 = null; Renderer a84 = null; RenderersFactory a85 = null; TrackSelection a86 = null; TrackSelectionParameters a87 = null; ExoPlaybackException a88 = null; PlaybackException a89 = null; Timeline a90 = null; Tracks a91 = null; TrackGroup a92 = null; Format a93 = null; Metadata a94 = null; Cue a95 = null; Subtitle a96 = null; AppAudio a97 = null; android a98 = null; media a99 = null; audio a100 = null; player a101 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaPlayer a0 = null; MediaRecorder a1 = null; AudioTrack a2 = null; AudioRecord a3 = null; AudioManager a4 = null; SoundPool a5 = null; AudioAttributes a6 = null; AudioFormat a7 = null; AudioFocusRequest a8 = null; AudioDeviceInfo a9 = null; AudioDeviceCallback a10 = null; AudioPlaybackConfiguration a11 = null; AudioRecordingConfiguration a12 = null; AudioPolicy a13 = null; AudioRouting a14 = null; AudioEffect a15 = null; Equalizer a16 = null; BassBoost a17 = null; Virtualizer a18 = null; PresetReverb a19 = null; EnvironmentalReverb a20 = null; LoudnessEnhancer a21 = null; Visualizer a22 = null; MediaMetadata a23 = null; MediaMetadataRetriever a24 = null; MediaSession a25 = null; MediaController a26 = null; MediaBrowser a27 = null; MediaBrowserService a28 = null; MediaDescription a29 = null; MediaRouter a30 = null; MediaRouteSelector a31 = null; MediaRouteProvider a32 = null; PlaybackState a33 = null; Rating a34 = null; VolumeProvider a35 = null; MediaScannerConnection a36 = null; Ringtone a37 = null; RingtoneManager a38 = null; ToneGenerator a39 = null; AudioTimestamp a40 = null; AudioPresentation a41 = null; AudioShaper a42 = null; ExoPlayer a43 = null; SimpleExoPlayer a44 = null; Player a45 = null; MediaItem a46 = null; MediaSource a47 = null; ProgressiveMediaSource a48 = null; DashMediaSource a49 = null; HlsMediaSource a50 = null; SmoothStreamingMediaSource a51 = null; RtspMediaSource a52 = null; ConcatenatingMediaSource a53 = null; MergingMediaSource a54 = null; ClippingMediaSource a55 = null; LoopingMediaSource a56 = null; DefaultDataSource a57 = null; DefaultHttpDataSource a58 = null; CacheDataSource a59 = null; SimpleCache a60 = null; DefaultRenderersFactory a61 = null; DefaultTrackSelector a62 = null; TrackSelector a63 = null; LoadControl a64 = null; DefaultLoadControl a65 = null; BandwidthMeter a66 = null; DefaultBandwidthMeter a67 = null; AnalyticsListener a68 = null; PlayerView a69 = null; StyledPlayerView a70 = null; PlayerControlView a71 = null; MediaSessionService a72 = null; MediaLibraryService a73 = null; DefaultMediaNotificationProvider a74 = null; AudioSink a75 = null; DefaultAudioSink a76 = null; AudioProcessor a77 = null; SonicAudioProcessor a78 = null; SilenceSkippingAudioProcessor a79 = null; MediaCodecAudioRenderer a80 = null; MediaCodecVideoRenderer a81 = null; TextRenderer a82 = null; MetadataRenderer a83 = null; Renderer a84 = null; RenderersFactory a85 = null; TrackSelection a86 = null; TrackSelectionParameters a87 = null; ExoPlaybackException a88 = null; PlaybackException a89 = null; Timeline a90 = null; Tracks a91 = null; TrackGroup a92 = null; Format a93 = null; Metadata a94 = null; Cue a95 = null; Subtitle a96 = null; AppAudio a97 = null; android a98 = null; media a99 = null; audio a100 = null; player a101 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("MediaPlayer", "null", "ExoPlayer", "null", "def", "true"),
            keywords("MediaPlayer a = null; ExoPlayer b = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaPlayer a = null; ExoPlayer b = null; def y = true", SyntaxLanguage.GROOVY)
        )
    }

    @Test
    fun audio326ObjcHtmlPythonConfirm() {
        // v0.1.326 audio audit: ObjC AVAudioPlayer and AVAudioSession dye; HTML audio and controls and embed dye as before, Python MediaPlayer stays plain, assembly fsin and fcos stay plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("AVAudioPlayer", "nil", "AVAudioRecorder", "nil", "AVAudioSession", "nil", "AVPlayer", "nil", "AVPlayerItem", "nil", "AVPlayerLayer", "nil", "AVQueuePlayer", "nil", "AVAudioEngine", "nil", "AVAudioNode", "nil", "AVAudioUnit", "nil", "AVAudioMixerNode", "nil", "AVAudioInputNode", "nil", "AVAudioOutputNode", "nil", "AVAudioPlayerNode", "nil", "AVAudioPCMBuffer", "nil", "AVAudioBuffer", "nil", "AVAudioFormat", "nil", "AVAudioConverter", "nil", "AVAudioFile", "nil", "AVAudioTime", "nil", "AVAudioSessionRouteDescription", "nil", "AVAudioSessionPortDescription", "nil", "AVAsset", "nil", "AVURLAsset", "nil", "AVAssetTrack", "nil", "AVAssetReader", "nil", "AVAssetWriter", "nil", "AVAssetExportSession", "nil", "AVMetadataItem", "nil", "AVSpeechSynthesizer", "nil", "AVSpeechUtterance", "nil", "MPMusicPlayerController", "nil", "MPRemoteCommandCenter", "nil", "MPNowPlayingInfoCenter", "nil", "MPVolumeView", "nil", "AVRoutePickerView", "nil", "AVPictureInPictureController", "nil", "AVPlayerViewController", "nil", "AVAudioPlayerDelegate", "nil", "AVAudioRecorderDelegate", "nil", "SFSpeechRecognizer", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("AVAudioPlayer *a0 = nil; AVAudioRecorder *a1 = nil; AVAudioSession *a2 = nil; AVPlayer *a3 = nil; AVPlayerItem *a4 = nil; AVPlayerLayer *a5 = nil; AVQueuePlayer *a6 = nil; AVAudioEngine *a7 = nil; AVAudioNode *a8 = nil; AVAudioUnit *a9 = nil; AVAudioMixerNode *a10 = nil; AVAudioInputNode *a11 = nil; AVAudioOutputNode *a12 = nil; AVAudioPlayerNode *a13 = nil; AVAudioPCMBuffer *a14 = nil; AVAudioBuffer *a15 = nil; AVAudioFormat *a16 = nil; AVAudioConverter *a17 = nil; AVAudioFile *a18 = nil; AVAudioTime *a19 = nil; AVAudioSessionRouteDescription *a20 = nil; AVAudioSessionPortDescription *a21 = nil; AVAsset *a22 = nil; AVURLAsset *a23 = nil; AVAssetTrack *a24 = nil; AVAssetReader *a25 = nil; AVAssetWriter *a26 = nil; AVAssetExportSession *a27 = nil; AVMetadataItem *a28 = nil; AVSpeechSynthesizer *a29 = nil; AVSpeechUtterance *a30 = nil; MPMusicPlayerController *a31 = nil; MPRemoteCommandCenter *a32 = nil; MPNowPlayingInfoCenter *a33 = nil; MPVolumeView *a34 = nil; AVRoutePickerView *a35 = nil; AVPictureInPictureController *a36 = nil; AVPlayerViewController *a37 = nil; AVAudioPlayerDelegate *a38 = nil; AVAudioRecorderDelegate *a39 = nil; SFSpeechRecognizer *a40 = nil; AppAudio *a41 = nil; AVFoundation *a42 = nil; AudioToolbox *a43 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("AVAudioPlayer *a0 = nil; AVAudioRecorder *a1 = nil; AVAudioSession *a2 = nil; AVPlayer *a3 = nil; AVPlayerItem *a4 = nil; AVPlayerLayer *a5 = nil; AVQueuePlayer *a6 = nil; AVAudioEngine *a7 = nil; AVAudioNode *a8 = nil; AVAudioUnit *a9 = nil; AVAudioMixerNode *a10 = nil; AVAudioInputNode *a11 = nil; AVAudioOutputNode *a12 = nil; AVAudioPlayerNode *a13 = nil; AVAudioPCMBuffer *a14 = nil; AVAudioBuffer *a15 = nil; AVAudioFormat *a16 = nil; AVAudioConverter *a17 = nil; AVAudioFile *a18 = nil; AVAudioTime *a19 = nil; AVAudioSessionRouteDescription *a20 = nil; AVAudioSessionPortDescription *a21 = nil; AVAsset *a22 = nil; AVURLAsset *a23 = nil; AVAssetTrack *a24 = nil; AVAssetReader *a25 = nil; AVAssetWriter *a26 = nil; AVAssetExportSession *a27 = nil; AVMetadataItem *a28 = nil; AVSpeechSynthesizer *a29 = nil; AVSpeechUtterance *a30 = nil; MPMusicPlayerController *a31 = nil; MPRemoteCommandCenter *a32 = nil; MPNowPlayingInfoCenter *a33 = nil; MPVolumeView *a34 = nil; AVRoutePickerView *a35 = nil; AVPictureInPictureController *a36 = nil; AVPlayerViewController *a37 = nil; AVAudioPlayerDelegate *a38 = nil; AVAudioRecorderDelegate *a39 = nil; SFSpeechRecognizer *a40 = nil; AppAudio *a41 = nil; AVFoundation *a42 = nil; AudioToolbox *a43 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("AVAudioPlayer", "nil", "AVAudioSession", "nil", "BOOL", "YES"),
            keywords("AVAudioPlayer *a = nil; AVAudioSession *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("AVAudioPlayer *a = nil; AVAudioSession *b = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("<audio", "controls", "src", "</audio", "<embed", "type", "<object", "data", "</object", "<script", "</script"),
            keywords("<audio controls src=\"x.mp3\"></audio><embed type=\"application/pdf\"><object data=\"x.pdf\"></object><script>const a = window;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"x.mp3\"", "\"application/pdf\"", "\"x.pdf\""),
            strings("<audio controls src=\"x.mp3\"></audio><embed type=\"application/pdf\"><object data=\"x.pdf\"></object><script>const a = window;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<audio", "controls", "</audio"),
            keywords("<audio controls></audio>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf<String>(),
            strings("<audio controls></audio>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("import", "import", "True"),
            keywords("import pyaudio\nimport sounddevice\nplayer = MediaPlayer\nseg = AudioSegment\npy = PyAudio\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("import pyaudio\nimport sounddevice\nplayer = MediaPlayer\nseg = AudioSegment\npy = PyAudio\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("True"),
            keywords("player = MediaPlayer\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("player = MediaPlayer\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: MediaPlayer = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: MediaPlayer = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 326\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 326\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 326\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 326\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = MediaPlayer\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MediaPlayer\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 326; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 326; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 326\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 326\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 326\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 326\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 326; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 326; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 326; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 326; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("MediaPlayer true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaPlayer true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            keywords("MediaPlayer true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("MediaPlayer true", SyntaxLanguage.PLAIN)
        )
    }
}
