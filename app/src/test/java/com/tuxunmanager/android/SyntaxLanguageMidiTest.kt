package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** SyntaxLanguageMidiTest: MIDI audit tests
 * in v0.1.418 (SyntaxLanguageTest hit the JVM class-size
 * limit in CI in v0.1.319, so new audit tests live in
 * their own class files). */
class SyntaxLanguageMidiTest {

    @Test
    fun midi418KotlinJavaScala() {
        // v0.1.418 midi profile audit: Kotlin MidiManager and FEATURE_MIDI, Java openDevice, Scala MidiManager, startRecording dyes as before.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("val", "startRecording", "val", "stopRecording", "val", "AudioManager", "val", "MediaPlayer", "val", "InputDevice", "val", "MidiManager", "val", "MidiDevice", "val", "MidiDeviceInfo", "val", "MidiInputPort", "val", "MidiOutputPort", "val", "MidiReceiver", "val", "MidiSender", "val", "MidiDeviceService", "val", "MidiUmpDeviceService", "val", "MidiDeviceStatus", "val", "MidiConnection", "val", "PortInfo", "val", "MidiSystem", "val", "MidiChannel", "val", "MidiEvent", "val", "MidiMessage", "val", "ShortMessage", "val", "MetaMessage", "val", "SysexMessage", "val", "Sequencer", "val", "Synthesizer", "val", "Soundbank", "val", "SoundbankResource", "val", "MidiFileFormat", "val", "MidiUnavailableException", "val", "InvalidMidiDataException", "val", "VoiceStatus", "val", "Instrument", "val", "Transmitter", "val", "FEATURE_MIDI", "val", "MIDI_SERVICE", "val", "BIND_MIDI_DEVICE_SERVICE", "val", "TRANSPORT_MIDI_BYTE_STREAM", "val", "TRANSPORT_UNIVERSAL_MIDI_PACKETS", "val", "getDevices", "val", "getDevicesForTransport", "val", "openDevice", "val", "openBluetoothDevice", "val", "registerDeviceCallback", "val", "unregisterDeviceCallback", "val", "onDeviceAdded", "val", "onDeviceRemoved", "val", "onDeviceStatusChanged", "val", "openInputPort", "val", "openOutputPort", "val", "connectPorts", "val", "getInputPortCount", "val", "getOutputPortCount", "val", "getPortNumber", "val", "isInputPortOpen", "val", "getOutputPortOpenCount", "val", "getInputPortReceivers", "val", "onGetInputPortReceivers", "val", "getOutputPortReceivers", "val", "onSend", "val", "getMidiDeviceInfo", "val", "getMidiDevice", "val", "getSequencer", "val", "getSynthesizer", "val", "getSoundbank", "val", "getDefaultSoundbank", "val", "getMidiFileFormat", "val", "getSequence", "val", "getChannels", "val", "loadAllInstruments", "val", "noteOn", "val", "noteOff", "val", "controlChange", "val", "programChange", "val", "setPitchBend", "val", "getPitchBend", "val", "allNotesOff", "val", "allSoundOff", "val", "resetAllControllers", "val", "setTempoInBPM", "val", "getTempoInBPM", "val", "setLoopCount", "val", "getTickPosition", "val", "setTickPosition", "val", "NOTE_ON", "val", "NOTE_OFF", "val", "CONTROL_CHANGE", "val", "PROGRAM_CHANGE", "val", "PITCH_BEND", "val", "CHANNEL_PRESSURE", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: startRecording = x; val a1: stopRecording = x; val a2: AudioManager = x; val a3: MediaPlayer = x; val a4: InputDevice = x; val a5: MidiManager = x; val a6: MidiDevice = x; val a7: MidiDeviceInfo = x; val a8: MidiInputPort = x; val a9: MidiOutputPort = x; val a10: MidiReceiver = x; val a11: MidiSender = x; val a12: MidiDeviceService = x; val a13: MidiUmpDeviceService = x; val a14: MidiDeviceStatus = x; val a15: MidiConnection = x; val a16: PortInfo = x; val a17: MidiSystem = x; val a18: MidiChannel = x; val a19: MidiEvent = x; val a20: MidiMessage = x; val a21: ShortMessage = x; val a22: MetaMessage = x; val a23: SysexMessage = x; val a24: Sequencer = x; val a25: Synthesizer = x; val a26: Soundbank = x; val a27: SoundbankResource = x; val a28: MidiFileFormat = x; val a29: MidiUnavailableException = x; val a30: InvalidMidiDataException = x; val a31: VoiceStatus = x; val a32: Instrument = x; val a33: Transmitter = x; val a34: FEATURE_MIDI = x; val a35: MIDI_SERVICE = x; val a36: BIND_MIDI_DEVICE_SERVICE = x; val a37: TRANSPORT_MIDI_BYTE_STREAM = x; val a38: TRANSPORT_UNIVERSAL_MIDI_PACKETS = x; val a39: getDevices = x; val a40: getDevicesForTransport = x; val a41: openDevice = x; val a42: openBluetoothDevice = x; val a43: registerDeviceCallback = x; val a44: unregisterDeviceCallback = x; val a45: onDeviceAdded = x; val a46: onDeviceRemoved = x; val a47: onDeviceStatusChanged = x; val a48: openInputPort = x; val a49: openOutputPort = x; val a50: connectPorts = x; val a51: getInputPortCount = x; val a52: getOutputPortCount = x; val a53: getPortNumber = x; val a54: isInputPortOpen = x; val a55: getOutputPortOpenCount = x; val a56: getInputPortReceivers = x; val a57: onGetInputPortReceivers = x; val a58: getOutputPortReceivers = x; val a59: onSend = x; val a60: getMidiDeviceInfo = x; val a61: getMidiDevice = x; val a62: getSequencer = x; val a63: getSynthesizer = x; val a64: getSoundbank = x; val a65: getDefaultSoundbank = x; val a66: getMidiFileFormat = x; val a67: getSequence = x; val a68: getChannels = x; val a69: loadAllInstruments = x; val a70: noteOn = x; val a71: noteOff = x; val a72: controlChange = x; val a73: programChange = x; val a74: setPitchBend = x; val a75: getPitchBend = x; val a76: allNotesOff = x; val a77: allSoundOff = x; val a78: resetAllControllers = x; val a79: setTempoInBPM = x; val a80: getTempoInBPM = x; val a81: setLoopCount = x; val a82: getTickPosition = x; val a83: setTickPosition = x; val a84: NOTE_ON = x; val a85: NOTE_OFF = x; val a86: CONTROL_CHANGE = x; val a87: PROGRAM_CHANGE = x; val a88: PITCH_BEND = x; val a89: CHANNEL_PRESSURE = x; val a90: midi = x; val a91: device = x; val a92: port = x; val a93: channel = x; val a94: track = x; val a95: android = x; val a96: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: startRecording = x; val a1: stopRecording = x; val a2: AudioManager = x; val a3: MediaPlayer = x; val a4: InputDevice = x; val a5: MidiManager = x; val a6: MidiDevice = x; val a7: MidiDeviceInfo = x; val a8: MidiInputPort = x; val a9: MidiOutputPort = x; val a10: MidiReceiver = x; val a11: MidiSender = x; val a12: MidiDeviceService = x; val a13: MidiUmpDeviceService = x; val a14: MidiDeviceStatus = x; val a15: MidiConnection = x; val a16: PortInfo = x; val a17: MidiSystem = x; val a18: MidiChannel = x; val a19: MidiEvent = x; val a20: MidiMessage = x; val a21: ShortMessage = x; val a22: MetaMessage = x; val a23: SysexMessage = x; val a24: Sequencer = x; val a25: Synthesizer = x; val a26: Soundbank = x; val a27: SoundbankResource = x; val a28: MidiFileFormat = x; val a29: MidiUnavailableException = x; val a30: InvalidMidiDataException = x; val a31: VoiceStatus = x; val a32: Instrument = x; val a33: Transmitter = x; val a34: FEATURE_MIDI = x; val a35: MIDI_SERVICE = x; val a36: BIND_MIDI_DEVICE_SERVICE = x; val a37: TRANSPORT_MIDI_BYTE_STREAM = x; val a38: TRANSPORT_UNIVERSAL_MIDI_PACKETS = x; val a39: getDevices = x; val a40: getDevicesForTransport = x; val a41: openDevice = x; val a42: openBluetoothDevice = x; val a43: registerDeviceCallback = x; val a44: unregisterDeviceCallback = x; val a45: onDeviceAdded = x; val a46: onDeviceRemoved = x; val a47: onDeviceStatusChanged = x; val a48: openInputPort = x; val a49: openOutputPort = x; val a50: connectPorts = x; val a51: getInputPortCount = x; val a52: getOutputPortCount = x; val a53: getPortNumber = x; val a54: isInputPortOpen = x; val a55: getOutputPortOpenCount = x; val a56: getInputPortReceivers = x; val a57: onGetInputPortReceivers = x; val a58: getOutputPortReceivers = x; val a59: onSend = x; val a60: getMidiDeviceInfo = x; val a61: getMidiDevice = x; val a62: getSequencer = x; val a63: getSynthesizer = x; val a64: getSoundbank = x; val a65: getDefaultSoundbank = x; val a66: getMidiFileFormat = x; val a67: getSequence = x; val a68: getChannels = x; val a69: loadAllInstruments = x; val a70: noteOn = x; val a71: noteOff = x; val a72: controlChange = x; val a73: programChange = x; val a74: setPitchBend = x; val a75: getPitchBend = x; val a76: allNotesOff = x; val a77: allSoundOff = x; val a78: resetAllControllers = x; val a79: setTempoInBPM = x; val a80: getTempoInBPM = x; val a81: setLoopCount = x; val a82: getTickPosition = x; val a83: setTickPosition = x; val a84: NOTE_ON = x; val a85: NOTE_OFF = x; val a86: CONTROL_CHANGE = x; val a87: PROGRAM_CHANGE = x; val a88: PITCH_BEND = x; val a89: CHANNEL_PRESSURE = x; val a90: midi = x; val a91: device = x; val a92: port = x; val a93: channel = x; val a94: track = x; val a95: android = x; val a96: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "Sequence", "val", "val", "val", "val", "val", "val", "TYPE_BLUETOOTH", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "val", "true"),
            keywords("val a0: midi = x; val a1: device = x; val a2: port = x; val a3: channel = x; val a4: track = x; val a5: MidiTrack = x; val a6: MidiFile = x; val a7: Receiver = x; val a8: Patch = x; val a9: Sequence = x; val a10: Track = x; val a11: registerUmpDeviceCallback = x; val a12: unregisterUmpDeviceCallback = x; val a13: MidiDeviceCallback = x; val a14: TYPE_USB = x; val a15: TYPE_BLUETOOTH = x; val a16: TYPE_VIRTUAL = x; val a17: PROTOCOL_UMP = x; val a18: onstatechange = x; val a19: manufacturer = x; val a20: inputs = x; val a21: outputs = x; val a22: sysex = x; val a23: note = x; val a24: velocity = x; val a25: pitchBend = x; val a26: tempo = x; val a27: tick = x; val a28: sequencer = x; val a29: synthesizer = x; val a30: soundbank = x; val a31: android = x; val a32: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: midi = x; val a1: device = x; val a2: port = x; val a3: channel = x; val a4: track = x; val a5: MidiTrack = x; val a6: MidiFile = x; val a7: Receiver = x; val a8: Patch = x; val a9: Sequence = x; val a10: Track = x; val a11: registerUmpDeviceCallback = x; val a12: unregisterUmpDeviceCallback = x; val a13: MidiDeviceCallback = x; val a14: TYPE_USB = x; val a15: TYPE_BLUETOOTH = x; val a16: TYPE_VIRTUAL = x; val a17: PROTOCOL_UMP = x; val a18: onstatechange = x; val a19: manufacturer = x; val a20: inputs = x; val a21: outputs = x; val a22: sysex = x; val a23: note = x; val a24: velocity = x; val a25: pitchBend = x; val a26: tempo = x; val a27: tick = x; val a28: sequencer = x; val a29: synthesizer = x; val a30: soundbank = x; val a31: android = x; val a32: androidx = x; val y = true", SyntaxLanguage.KOTLIN)
        )
        assertEquals(
            listOf("startRecording", "null", "stopRecording", "null", "AudioManager", "null", "MediaPlayer", "null", "InputDevice", "null", "MidiManager", "null", "MidiDevice", "null", "MidiDeviceInfo", "null", "MidiInputPort", "null", "MidiOutputPort", "null", "MidiReceiver", "null", "MidiSender", "null", "MidiDeviceService", "null", "MidiUmpDeviceService", "null", "MidiDeviceStatus", "null", "MidiConnection", "null", "PortInfo", "null", "MidiSystem", "null", "MidiChannel", "null", "MidiEvent", "null", "MidiMessage", "null", "ShortMessage", "null", "MetaMessage", "null", "SysexMessage", "null", "Sequencer", "null", "Synthesizer", "null", "Soundbank", "null", "SoundbankResource", "null", "MidiFileFormat", "null", "MidiUnavailableException", "null", "InvalidMidiDataException", "null", "VoiceStatus", "null", "Instrument", "null", "Transmitter", "null", "FEATURE_MIDI", "null", "MIDI_SERVICE", "null", "BIND_MIDI_DEVICE_SERVICE", "null", "TRANSPORT_MIDI_BYTE_STREAM", "null", "TRANSPORT_UNIVERSAL_MIDI_PACKETS", "null", "getDevices", "null", "getDevicesForTransport", "null", "openDevice", "null", "openBluetoothDevice", "null", "registerDeviceCallback", "null", "unregisterDeviceCallback", "null", "onDeviceAdded", "null", "onDeviceRemoved", "null", "onDeviceStatusChanged", "null", "openInputPort", "null", "openOutputPort", "null", "connectPorts", "null", "getInputPortCount", "null", "getOutputPortCount", "null", "getPortNumber", "null", "isInputPortOpen", "null", "getOutputPortOpenCount", "null", "getInputPortReceivers", "null", "onGetInputPortReceivers", "null", "getOutputPortReceivers", "null", "onSend", "null", "getMidiDeviceInfo", "null", "getMidiDevice", "null", "getSequencer", "null", "getSynthesizer", "null", "getSoundbank", "null", "getDefaultSoundbank", "null", "getMidiFileFormat", "null", "getSequence", "null", "getChannels", "null", "loadAllInstruments", "null", "noteOn", "null", "noteOff", "null", "controlChange", "null", "programChange", "null", "setPitchBend", "null", "getPitchBend", "null", "allNotesOff", "null", "allSoundOff", "null", "resetAllControllers", "null", "setTempoInBPM", "null", "getTempoInBPM", "null", "setLoopCount", "null", "getTickPosition", "null", "setTickPosition", "null", "NOTE_ON", "null", "NOTE_OFF", "null", "CONTROL_CHANGE", "null", "PROGRAM_CHANGE", "null", "PITCH_BEND", "null", "CHANNEL_PRESSURE", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("startRecording a0 = null; stopRecording a1 = null; AudioManager a2 = null; MediaPlayer a3 = null; InputDevice a4 = null; MidiManager a5 = null; MidiDevice a6 = null; MidiDeviceInfo a7 = null; MidiInputPort a8 = null; MidiOutputPort a9 = null; MidiReceiver a10 = null; MidiSender a11 = null; MidiDeviceService a12 = null; MidiUmpDeviceService a13 = null; MidiDeviceStatus a14 = null; MidiConnection a15 = null; PortInfo a16 = null; MidiSystem a17 = null; MidiChannel a18 = null; MidiEvent a19 = null; MidiMessage a20 = null; ShortMessage a21 = null; MetaMessage a22 = null; SysexMessage a23 = null; Sequencer a24 = null; Synthesizer a25 = null; Soundbank a26 = null; SoundbankResource a27 = null; MidiFileFormat a28 = null; MidiUnavailableException a29 = null; InvalidMidiDataException a30 = null; VoiceStatus a31 = null; Instrument a32 = null; Transmitter a33 = null; FEATURE_MIDI a34 = null; MIDI_SERVICE a35 = null; BIND_MIDI_DEVICE_SERVICE a36 = null; TRANSPORT_MIDI_BYTE_STREAM a37 = null; TRANSPORT_UNIVERSAL_MIDI_PACKETS a38 = null; getDevices a39 = null; getDevicesForTransport a40 = null; openDevice a41 = null; openBluetoothDevice a42 = null; registerDeviceCallback a43 = null; unregisterDeviceCallback a44 = null; onDeviceAdded a45 = null; onDeviceRemoved a46 = null; onDeviceStatusChanged a47 = null; openInputPort a48 = null; openOutputPort a49 = null; connectPorts a50 = null; getInputPortCount a51 = null; getOutputPortCount a52 = null; getPortNumber a53 = null; isInputPortOpen a54 = null; getOutputPortOpenCount a55 = null; getInputPortReceivers a56 = null; onGetInputPortReceivers a57 = null; getOutputPortReceivers a58 = null; onSend a59 = null; getMidiDeviceInfo a60 = null; getMidiDevice a61 = null; getSequencer a62 = null; getSynthesizer a63 = null; getSoundbank a64 = null; getDefaultSoundbank a65 = null; getMidiFileFormat a66 = null; getSequence a67 = null; getChannels a68 = null; loadAllInstruments a69 = null; noteOn a70 = null; noteOff a71 = null; controlChange a72 = null; programChange a73 = null; setPitchBend a74 = null; getPitchBend a75 = null; allNotesOff a76 = null; allSoundOff a77 = null; resetAllControllers a78 = null; setTempoInBPM a79 = null; getTempoInBPM a80 = null; setLoopCount a81 = null; getTickPosition a82 = null; setTickPosition a83 = null; NOTE_ON a84 = null; NOTE_OFF a85 = null; CONTROL_CHANGE a86 = null; PROGRAM_CHANGE a87 = null; PITCH_BEND a88 = null; CHANNEL_PRESSURE a89 = null; midi a90 = null; device a91 = null; port a92 = null; channel a93 = null; track a94 = null; android a95 = null; androidx a96 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("startRecording a0 = null; stopRecording a1 = null; AudioManager a2 = null; MediaPlayer a3 = null; InputDevice a4 = null; MidiManager a5 = null; MidiDevice a6 = null; MidiDeviceInfo a7 = null; MidiInputPort a8 = null; MidiOutputPort a9 = null; MidiReceiver a10 = null; MidiSender a11 = null; MidiDeviceService a12 = null; MidiUmpDeviceService a13 = null; MidiDeviceStatus a14 = null; MidiConnection a15 = null; PortInfo a16 = null; MidiSystem a17 = null; MidiChannel a18 = null; MidiEvent a19 = null; MidiMessage a20 = null; ShortMessage a21 = null; MetaMessage a22 = null; SysexMessage a23 = null; Sequencer a24 = null; Synthesizer a25 = null; Soundbank a26 = null; SoundbankResource a27 = null; MidiFileFormat a28 = null; MidiUnavailableException a29 = null; InvalidMidiDataException a30 = null; VoiceStatus a31 = null; Instrument a32 = null; Transmitter a33 = null; FEATURE_MIDI a34 = null; MIDI_SERVICE a35 = null; BIND_MIDI_DEVICE_SERVICE a36 = null; TRANSPORT_MIDI_BYTE_STREAM a37 = null; TRANSPORT_UNIVERSAL_MIDI_PACKETS a38 = null; getDevices a39 = null; getDevicesForTransport a40 = null; openDevice a41 = null; openBluetoothDevice a42 = null; registerDeviceCallback a43 = null; unregisterDeviceCallback a44 = null; onDeviceAdded a45 = null; onDeviceRemoved a46 = null; onDeviceStatusChanged a47 = null; openInputPort a48 = null; openOutputPort a49 = null; connectPorts a50 = null; getInputPortCount a51 = null; getOutputPortCount a52 = null; getPortNumber a53 = null; isInputPortOpen a54 = null; getOutputPortOpenCount a55 = null; getInputPortReceivers a56 = null; onGetInputPortReceivers a57 = null; getOutputPortReceivers a58 = null; onSend a59 = null; getMidiDeviceInfo a60 = null; getMidiDevice a61 = null; getSequencer a62 = null; getSynthesizer a63 = null; getSoundbank a64 = null; getDefaultSoundbank a65 = null; getMidiFileFormat a66 = null; getSequence a67 = null; getChannels a68 = null; loadAllInstruments a69 = null; noteOn a70 = null; noteOff a71 = null; controlChange a72 = null; programChange a73 = null; setPitchBend a74 = null; getPitchBend a75 = null; allNotesOff a76 = null; allSoundOff a77 = null; resetAllControllers a78 = null; setTempoInBPM a79 = null; getTempoInBPM a80 = null; setLoopCount a81 = null; getTickPosition a82 = null; setTickPosition a83 = null; NOTE_ON a84 = null; NOTE_OFF a85 = null; CONTROL_CHANGE a86 = null; PROGRAM_CHANGE a87 = null; PITCH_BEND a88 = null; CHANNEL_PRESSURE a89 = null; midi a90 = null; device a91 = null; port a92 = null; channel a93 = null; track a94 = null; android a95 = null; androidx a96 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "TYPE_BLUETOOTH", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "boolean", "true"),
            keywords("midi a0 = null; device a1 = null; port a2 = null; channel a3 = null; track a4 = null; MidiTrack a5 = null; MidiFile a6 = null; Receiver a7 = null; Patch a8 = null; Sequence a9 = null; Track a10 = null; registerUmpDeviceCallback a11 = null; unregisterUmpDeviceCallback a12 = null; MidiDeviceCallback a13 = null; TYPE_USB a14 = null; TYPE_BLUETOOTH a15 = null; TYPE_VIRTUAL a16 = null; PROTOCOL_UMP a17 = null; onstatechange a18 = null; manufacturer a19 = null; inputs a20 = null; outputs a21 = null; sysex a22 = null; note a23 = null; velocity a24 = null; pitchBend a25 = null; tempo a26 = null; tick a27 = null; sequencer a28 = null; synthesizer a29 = null; soundbank a30 = null; android a31 = null; androidx a32 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf<String>(),
            strings("midi a0 = null; device a1 = null; port a2 = null; channel a3 = null; track a4 = null; MidiTrack a5 = null; MidiFile a6 = null; Receiver a7 = null; Patch a8 = null; Sequence a9 = null; Track a10 = null; registerUmpDeviceCallback a11 = null; unregisterUmpDeviceCallback a12 = null; MidiDeviceCallback a13 = null; TYPE_USB a14 = null; TYPE_BLUETOOTH a15 = null; TYPE_VIRTUAL a16 = null; PROTOCOL_UMP a17 = null; onstatechange a18 = null; manufacturer a19 = null; inputs a20 = null; outputs a21 = null; sysex a22 = null; note a23 = null; velocity a24 = null; pitchBend a25 = null; tempo a26 = null; tick a27 = null; sequencer a28 = null; synthesizer a29 = null; soundbank a30 = null; android a31 = null; androidx a32 = null; boolean y = true;", SyntaxLanguage.JAVA)
        )
        assertEquals(
            listOf("val", "startRecording", "null", "val", "stopRecording", "null", "val", "AudioManager", "null", "val", "MediaPlayer", "null", "val", "InputDevice", "null", "val", "MidiManager", "null", "val", "MidiDevice", "null", "val", "MidiDeviceInfo", "null", "val", "MidiInputPort", "null", "val", "MidiOutputPort", "null", "val", "MidiReceiver", "null", "val", "MidiSender", "null", "val", "MidiDeviceService", "null", "val", "MidiUmpDeviceService", "null", "val", "MidiDeviceStatus", "null", "val", "MidiConnection", "null", "val", "PortInfo", "null", "val", "MidiSystem", "null", "val", "MidiChannel", "null", "val", "MidiEvent", "null", "val", "MidiMessage", "null", "val", "ShortMessage", "null", "val", "MetaMessage", "null", "val", "SysexMessage", "null", "val", "Sequencer", "null", "val", "Synthesizer", "null", "val", "Soundbank", "null", "val", "SoundbankResource", "null", "val", "MidiFileFormat", "null", "val", "MidiUnavailableException", "null", "val", "InvalidMidiDataException", "null", "val", "VoiceStatus", "null", "val", "Instrument", "null", "val", "Transmitter", "null", "val", "FEATURE_MIDI", "null", "val", "MIDI_SERVICE", "null", "val", "BIND_MIDI_DEVICE_SERVICE", "null", "val", "TRANSPORT_MIDI_BYTE_STREAM", "null", "val", "TRANSPORT_UNIVERSAL_MIDI_PACKETS", "null", "val", "getDevices", "null", "val", "getDevicesForTransport", "null", "val", "openDevice", "null", "val", "openBluetoothDevice", "null", "val", "registerDeviceCallback", "null", "val", "unregisterDeviceCallback", "null", "val", "onDeviceAdded", "null", "val", "onDeviceRemoved", "null", "val", "onDeviceStatusChanged", "null", "val", "openInputPort", "null", "val", "openOutputPort", "null", "val", "connectPorts", "null", "val", "getInputPortCount", "null", "val", "getOutputPortCount", "null", "val", "getPortNumber", "null", "val", "isInputPortOpen", "null", "val", "getOutputPortOpenCount", "null", "val", "getInputPortReceivers", "null", "val", "onGetInputPortReceivers", "null", "val", "getOutputPortReceivers", "null", "val", "onSend", "null", "val", "getMidiDeviceInfo", "null", "val", "getMidiDevice", "null", "val", "getSequencer", "null", "val", "getSynthesizer", "null", "val", "getSoundbank", "null", "val", "getDefaultSoundbank", "null", "val", "getMidiFileFormat", "null", "val", "getSequence", "null", "val", "getChannels", "null", "val", "loadAllInstruments", "null", "val", "noteOn", "null", "val", "noteOff", "null", "val", "controlChange", "null", "val", "programChange", "null", "val", "setPitchBend", "null", "val", "getPitchBend", "null", "val", "allNotesOff", "null", "val", "allSoundOff", "null", "val", "resetAllControllers", "null", "val", "setTempoInBPM", "null", "val", "getTempoInBPM", "null", "val", "setLoopCount", "null", "val", "getTickPosition", "null", "val", "setTickPosition", "null", "val", "NOTE_ON", "null", "val", "NOTE_OFF", "null", "val", "CONTROL_CHANGE", "null", "val", "PROGRAM_CHANGE", "null", "val", "PITCH_BEND", "null", "val", "CHANNEL_PRESSURE", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: startRecording = null; val a1: stopRecording = null; val a2: AudioManager = null; val a3: MediaPlayer = null; val a4: InputDevice = null; val a5: MidiManager = null; val a6: MidiDevice = null; val a7: MidiDeviceInfo = null; val a8: MidiInputPort = null; val a9: MidiOutputPort = null; val a10: MidiReceiver = null; val a11: MidiSender = null; val a12: MidiDeviceService = null; val a13: MidiUmpDeviceService = null; val a14: MidiDeviceStatus = null; val a15: MidiConnection = null; val a16: PortInfo = null; val a17: MidiSystem = null; val a18: MidiChannel = null; val a19: MidiEvent = null; val a20: MidiMessage = null; val a21: ShortMessage = null; val a22: MetaMessage = null; val a23: SysexMessage = null; val a24: Sequencer = null; val a25: Synthesizer = null; val a26: Soundbank = null; val a27: SoundbankResource = null; val a28: MidiFileFormat = null; val a29: MidiUnavailableException = null; val a30: InvalidMidiDataException = null; val a31: VoiceStatus = null; val a32: Instrument = null; val a33: Transmitter = null; val a34: FEATURE_MIDI = null; val a35: MIDI_SERVICE = null; val a36: BIND_MIDI_DEVICE_SERVICE = null; val a37: TRANSPORT_MIDI_BYTE_STREAM = null; val a38: TRANSPORT_UNIVERSAL_MIDI_PACKETS = null; val a39: getDevices = null; val a40: getDevicesForTransport = null; val a41: openDevice = null; val a42: openBluetoothDevice = null; val a43: registerDeviceCallback = null; val a44: unregisterDeviceCallback = null; val a45: onDeviceAdded = null; val a46: onDeviceRemoved = null; val a47: onDeviceStatusChanged = null; val a48: openInputPort = null; val a49: openOutputPort = null; val a50: connectPorts = null; val a51: getInputPortCount = null; val a52: getOutputPortCount = null; val a53: getPortNumber = null; val a54: isInputPortOpen = null; val a55: getOutputPortOpenCount = null; val a56: getInputPortReceivers = null; val a57: onGetInputPortReceivers = null; val a58: getOutputPortReceivers = null; val a59: onSend = null; val a60: getMidiDeviceInfo = null; val a61: getMidiDevice = null; val a62: getSequencer = null; val a63: getSynthesizer = null; val a64: getSoundbank = null; val a65: getDefaultSoundbank = null; val a66: getMidiFileFormat = null; val a67: getSequence = null; val a68: getChannels = null; val a69: loadAllInstruments = null; val a70: noteOn = null; val a71: noteOff = null; val a72: controlChange = null; val a73: programChange = null; val a74: setPitchBend = null; val a75: getPitchBend = null; val a76: allNotesOff = null; val a77: allSoundOff = null; val a78: resetAllControllers = null; val a79: setTempoInBPM = null; val a80: getTempoInBPM = null; val a81: setLoopCount = null; val a82: getTickPosition = null; val a83: setTickPosition = null; val a84: NOTE_ON = null; val a85: NOTE_OFF = null; val a86: CONTROL_CHANGE = null; val a87: PROGRAM_CHANGE = null; val a88: PITCH_BEND = null; val a89: CHANNEL_PRESSURE = null; val a90: midi = null; val a91: device = null; val a92: port = null; val a93: channel = null; val a94: track = null; val a95: android = null; val a96: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: startRecording = null; val a1: stopRecording = null; val a2: AudioManager = null; val a3: MediaPlayer = null; val a4: InputDevice = null; val a5: MidiManager = null; val a6: MidiDevice = null; val a7: MidiDeviceInfo = null; val a8: MidiInputPort = null; val a9: MidiOutputPort = null; val a10: MidiReceiver = null; val a11: MidiSender = null; val a12: MidiDeviceService = null; val a13: MidiUmpDeviceService = null; val a14: MidiDeviceStatus = null; val a15: MidiConnection = null; val a16: PortInfo = null; val a17: MidiSystem = null; val a18: MidiChannel = null; val a19: MidiEvent = null; val a20: MidiMessage = null; val a21: ShortMessage = null; val a22: MetaMessage = null; val a23: SysexMessage = null; val a24: Sequencer = null; val a25: Synthesizer = null; val a26: Soundbank = null; val a27: SoundbankResource = null; val a28: MidiFileFormat = null; val a29: MidiUnavailableException = null; val a30: InvalidMidiDataException = null; val a31: VoiceStatus = null; val a32: Instrument = null; val a33: Transmitter = null; val a34: FEATURE_MIDI = null; val a35: MIDI_SERVICE = null; val a36: BIND_MIDI_DEVICE_SERVICE = null; val a37: TRANSPORT_MIDI_BYTE_STREAM = null; val a38: TRANSPORT_UNIVERSAL_MIDI_PACKETS = null; val a39: getDevices = null; val a40: getDevicesForTransport = null; val a41: openDevice = null; val a42: openBluetoothDevice = null; val a43: registerDeviceCallback = null; val a44: unregisterDeviceCallback = null; val a45: onDeviceAdded = null; val a46: onDeviceRemoved = null; val a47: onDeviceStatusChanged = null; val a48: openInputPort = null; val a49: openOutputPort = null; val a50: connectPorts = null; val a51: getInputPortCount = null; val a52: getOutputPortCount = null; val a53: getPortNumber = null; val a54: isInputPortOpen = null; val a55: getOutputPortOpenCount = null; val a56: getInputPortReceivers = null; val a57: onGetInputPortReceivers = null; val a58: getOutputPortReceivers = null; val a59: onSend = null; val a60: getMidiDeviceInfo = null; val a61: getMidiDevice = null; val a62: getSequencer = null; val a63: getSynthesizer = null; val a64: getSoundbank = null; val a65: getDefaultSoundbank = null; val a66: getMidiFileFormat = null; val a67: getSequence = null; val a68: getChannels = null; val a69: loadAllInstruments = null; val a70: noteOn = null; val a71: noteOff = null; val a72: controlChange = null; val a73: programChange = null; val a74: setPitchBend = null; val a75: getPitchBend = null; val a76: allNotesOff = null; val a77: allSoundOff = null; val a78: resetAllControllers = null; val a79: setTempoInBPM = null; val a80: getTempoInBPM = null; val a81: setLoopCount = null; val a82: getTickPosition = null; val a83: setTickPosition = null; val a84: NOTE_ON = null; val a85: NOTE_OFF = null; val a86: CONTROL_CHANGE = null; val a87: PROGRAM_CHANGE = null; val a88: PITCH_BEND = null; val a89: CHANNEL_PRESSURE = null; val a90: midi = null; val a91: device = null; val a92: port = null; val a93: channel = null; val a94: track = null; val a95: android = null; val a96: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf("val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "TYPE_BLUETOOTH", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "null", "val", "true"),
            keywords("val a0: midi = null; val a1: device = null; val a2: port = null; val a3: channel = null; val a4: track = null; val a5: MidiTrack = null; val a6: MidiFile = null; val a7: Receiver = null; val a8: Patch = null; val a9: Sequence = null; val a10: Track = null; val a11: registerUmpDeviceCallback = null; val a12: unregisterUmpDeviceCallback = null; val a13: MidiDeviceCallback = null; val a14: TYPE_USB = null; val a15: TYPE_BLUETOOTH = null; val a16: TYPE_VIRTUAL = null; val a17: PROTOCOL_UMP = null; val a18: onstatechange = null; val a19: manufacturer = null; val a20: inputs = null; val a21: outputs = null; val a22: sysex = null; val a23: note = null; val a24: velocity = null; val a25: pitchBend = null; val a26: tempo = null; val a27: tick = null; val a28: sequencer = null; val a29: synthesizer = null; val a30: soundbank = null; val a31: android = null; val a32: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
        assertEquals(
            listOf<String>(),
            strings("val a0: midi = null; val a1: device = null; val a2: port = null; val a3: channel = null; val a4: track = null; val a5: MidiTrack = null; val a6: MidiFile = null; val a7: Receiver = null; val a8: Patch = null; val a9: Sequence = null; val a10: Track = null; val a11: registerUmpDeviceCallback = null; val a12: unregisterUmpDeviceCallback = null; val a13: MidiDeviceCallback = null; val a14: TYPE_USB = null; val a15: TYPE_BLUETOOTH = null; val a16: TYPE_VIRTUAL = null; val a17: PROTOCOL_UMP = null; val a18: onstatechange = null; val a19: manufacturer = null; val a20: inputs = null; val a21: outputs = null; val a22: sysex = null; val a23: note = null; val a24: velocity = null; val a25: pitchBend = null; val a26: tempo = null; val a27: tick = null; val a28: sequencer = null; val a29: synthesizer = null; val a30: soundbank = null; val a31: android = null; val a32: androidx = null; val y = true", SyntaxLanguage.SCALA)
        )
    }

    @Test
    fun midi418JsSwiftGroovyObjc() {
        // v0.1.418 midi profile audit: JS requestMIDIAccess dyes and MidiManager stays plain, Swift MidiManager stays plain, Groovy openDevice dyes, ObjC MidiManager stays plain.
        fun keywords(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.Keyword }
                .map { text.substring(it.start, it.end) }
        fun strings(text: String, lang: SyntaxLanguage) =
            spansForLanguage(text, lang)
                .filter { it.kind == PythonSpanKind.String }
                .map { text.substring(it.start, it.end) }
        assertEquals(
            listOf("const", "requestMIDIAccess", "const", "MIDIAccess", "const", "MIDIInput", "const", "MIDIOutput", "const", "MIDIPort", "const", "MIDIMessageEvent", "const", "MIDIConnectionEvent", "const", "MIDIInputMap", "const", "MIDIOutputMap", "const", "MIDIOptions", "const", "onmidimessage", "const", "sysexEnabled", "const", "const", "const", "window", "const", "navigator", "const", "const", "true"),
            keywords("const a0 = requestMIDIAccess; const a1 = MIDIAccess; const a2 = MIDIInput; const a3 = MIDIOutput; const a4 = MIDIPort; const a5 = MIDIMessageEvent; const a6 = MIDIConnectionEvent; const a7 = MIDIInputMap; const a8 = MIDIOutputMap; const a9 = MIDIOptions; const a10 = onmidimessage; const a11 = sysexEnabled; const a12 = MidiManager; const a13 = midi; const a14 = window; const a15 = navigator; const a16 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = requestMIDIAccess; const a1 = MIDIAccess; const a2 = MIDIInput; const a3 = MIDIOutput; const a4 = MIDIPort; const a5 = MIDIMessageEvent; const a6 = MIDIConnectionEvent; const a7 = MIDIInputMap; const a8 = MIDIOutputMap; const a9 = MIDIOptions; const a10 = onmidimessage; const a11 = sysexEnabled; const a12 = MidiManager; const a13 = midi; const a14 = window; const a15 = navigator; const a16 = keyboard; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("const", "const", "const", "window", "const", "navigator", "const", "const", "const", "const", "const", "const", "true"),
            keywords("const a0 = MidiManager; const a1 = midi; const a2 = window; const a3 = navigator; const a4 = keyboard; const a5 = onstatechange; const a6 = manufacturer; const a7 = inputs; const a8 = outputs; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("const a0 = MidiManager; const a1 = midi; const a2 = window; const a3 = navigator; const a4 = keyboard; const a5 = onstatechange; const a6 = manufacturer; const a7 = inputs; const a8 = outputs; const y = true;", SyntaxLanguage.JAVASCRIPT)
        )
        assertEquals(
            listOf("let", "requestMIDIAccess", "let", "MIDIAccess", "let", "MIDIInput", "let", "MIDIOutput", "let", "MIDIPort", "let", "MIDIMessageEvent", "let", "MIDIConnectionEvent", "let", "MIDIInputMap", "let", "MIDIOutputMap", "let", "MIDIOptions", "let", "onmidimessage", "let", "sysexEnabled", "let", "let", "let", "window", "let", "navigator", "let", "const", "boolean", "true"),
            keywords("let a0: requestMIDIAccess = x; let a1: MIDIAccess = x; let a2: MIDIInput = x; let a3: MIDIOutput = x; let a4: MIDIPort = x; let a5: MIDIMessageEvent = x; let a6: MIDIConnectionEvent = x; let a7: MIDIInputMap = x; let a8: MIDIOutputMap = x; let a9: MIDIOptions = x; let a10: onmidimessage = x; let a11: sysexEnabled = x; let a12: MidiManager = x; let a13: midi = x; let a14: window = x; let a15: navigator = x; let a16: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: requestMIDIAccess = x; let a1: MIDIAccess = x; let a2: MIDIInput = x; let a3: MIDIOutput = x; let a4: MIDIPort = x; let a5: MIDIMessageEvent = x; let a6: MIDIConnectionEvent = x; let a7: MIDIInputMap = x; let a8: MIDIOutputMap = x; let a9: MIDIOptions = x; let a10: onmidimessage = x; let a11: sysexEnabled = x; let a12: MidiManager = x; let a13: midi = x; let a14: window = x; let a15: navigator = x; let a16: keyboard = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("let", "let", "let", "window", "let", "navigator", "let", "let", "let", "let", "let", "const", "boolean", "true"),
            keywords("let a0: MidiManager = x; let a1: midi = x; let a2: window = x; let a3: navigator = x; let a4: keyboard = x; let a5: onstatechange = x; let a6: manufacturer = x; let a7: inputs = x; let a8: outputs = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf<String>(),
            strings("let a0: MidiManager = x; let a1: midi = x; let a2: window = x; let a3: navigator = x; let a4: keyboard = x; let a5: onstatechange = x; let a6: manufacturer = x; let a7: inputs = x; let a8: outputs = x; const y: boolean = true;", SyntaxLanguage.TYPESCRIPT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: MidiManager = x; var a1: requestMIDIAccess = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: midi = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MidiManager = x; var a1: requestMIDIAccess = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: midi = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("var", "var", "var", "PKSecureElementPass", "var", "var", "var", "var", "var", "let", "true"),
            keywords("var a0: MidiManager = x; var a1: requestMIDIAccess = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: midi = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MidiManager = x; var a1: requestMIDIAccess = x; var a2: PKSecureElementPass = x; var a3: PKAddSecureElementPassConfiguration = x; var a4: PKShareSecureElementPassViewController = x; var a5: secureElementPass = x; var a6: foundation = x; var a7: midi = x; let y = true", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            listOf("startRecording", "null", "stopRecording", "null", "AudioManager", "null", "MediaPlayer", "null", "InputDevice", "null", "MidiManager", "null", "MidiDevice", "null", "MidiDeviceInfo", "null", "MidiInputPort", "null", "MidiOutputPort", "null", "MidiReceiver", "null", "MidiSender", "null", "MidiDeviceService", "null", "MidiUmpDeviceService", "null", "MidiDeviceStatus", "null", "MidiConnection", "null", "PortInfo", "null", "MidiSystem", "null", "MidiChannel", "null", "MidiEvent", "null", "MidiMessage", "null", "ShortMessage", "null", "MetaMessage", "null", "SysexMessage", "null", "Sequencer", "null", "Synthesizer", "null", "Soundbank", "null", "SoundbankResource", "null", "MidiFileFormat", "null", "MidiUnavailableException", "null", "InvalidMidiDataException", "null", "VoiceStatus", "null", "Instrument", "null", "Transmitter", "null", "FEATURE_MIDI", "null", "MIDI_SERVICE", "null", "BIND_MIDI_DEVICE_SERVICE", "null", "TRANSPORT_MIDI_BYTE_STREAM", "null", "TRANSPORT_UNIVERSAL_MIDI_PACKETS", "null", "getDevices", "null", "getDevicesForTransport", "null", "openDevice", "null", "openBluetoothDevice", "null", "registerDeviceCallback", "null", "unregisterDeviceCallback", "null", "onDeviceAdded", "null", "onDeviceRemoved", "null", "onDeviceStatusChanged", "null", "openInputPort", "null", "openOutputPort", "null", "connectPorts", "null", "getInputPortCount", "null", "getOutputPortCount", "null", "getPortNumber", "null", "isInputPortOpen", "null", "getOutputPortOpenCount", "null", "getInputPortReceivers", "null", "onGetInputPortReceivers", "null", "getOutputPortReceivers", "null", "onSend", "null", "getMidiDeviceInfo", "null", "getMidiDevice", "null", "getSequencer", "null", "getSynthesizer", "null", "getSoundbank", "null", "getDefaultSoundbank", "null", "getMidiFileFormat", "null", "getSequence", "null", "getChannels", "null", "loadAllInstruments", "null", "noteOn", "null", "noteOff", "null", "controlChange", "null", "programChange", "null", "setPitchBend", "null", "getPitchBend", "null", "allNotesOff", "null", "allSoundOff", "null", "resetAllControllers", "null", "setTempoInBPM", "null", "getTempoInBPM", "null", "setLoopCount", "null", "getTickPosition", "null", "setTickPosition", "null", "NOTE_ON", "null", "NOTE_OFF", "null", "CONTROL_CHANGE", "null", "PROGRAM_CHANGE", "null", "PITCH_BEND", "null", "CHANNEL_PRESSURE", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("startRecording a0 = null; stopRecording a1 = null; AudioManager a2 = null; MediaPlayer a3 = null; InputDevice a4 = null; MidiManager a5 = null; MidiDevice a6 = null; MidiDeviceInfo a7 = null; MidiInputPort a8 = null; MidiOutputPort a9 = null; MidiReceiver a10 = null; MidiSender a11 = null; MidiDeviceService a12 = null; MidiUmpDeviceService a13 = null; MidiDeviceStatus a14 = null; MidiConnection a15 = null; PortInfo a16 = null; MidiSystem a17 = null; MidiChannel a18 = null; MidiEvent a19 = null; MidiMessage a20 = null; ShortMessage a21 = null; MetaMessage a22 = null; SysexMessage a23 = null; Sequencer a24 = null; Synthesizer a25 = null; Soundbank a26 = null; SoundbankResource a27 = null; MidiFileFormat a28 = null; MidiUnavailableException a29 = null; InvalidMidiDataException a30 = null; VoiceStatus a31 = null; Instrument a32 = null; Transmitter a33 = null; FEATURE_MIDI a34 = null; MIDI_SERVICE a35 = null; BIND_MIDI_DEVICE_SERVICE a36 = null; TRANSPORT_MIDI_BYTE_STREAM a37 = null; TRANSPORT_UNIVERSAL_MIDI_PACKETS a38 = null; getDevices a39 = null; getDevicesForTransport a40 = null; openDevice a41 = null; openBluetoothDevice a42 = null; registerDeviceCallback a43 = null; unregisterDeviceCallback a44 = null; onDeviceAdded a45 = null; onDeviceRemoved a46 = null; onDeviceStatusChanged a47 = null; openInputPort a48 = null; openOutputPort a49 = null; connectPorts a50 = null; getInputPortCount a51 = null; getOutputPortCount a52 = null; getPortNumber a53 = null; isInputPortOpen a54 = null; getOutputPortOpenCount a55 = null; getInputPortReceivers a56 = null; onGetInputPortReceivers a57 = null; getOutputPortReceivers a58 = null; onSend a59 = null; getMidiDeviceInfo a60 = null; getMidiDevice a61 = null; getSequencer a62 = null; getSynthesizer a63 = null; getSoundbank a64 = null; getDefaultSoundbank a65 = null; getMidiFileFormat a66 = null; getSequence a67 = null; getChannels a68 = null; loadAllInstruments a69 = null; noteOn a70 = null; noteOff a71 = null; controlChange a72 = null; programChange a73 = null; setPitchBend a74 = null; getPitchBend a75 = null; allNotesOff a76 = null; allSoundOff a77 = null; resetAllControllers a78 = null; setTempoInBPM a79 = null; getTempoInBPM a80 = null; setLoopCount a81 = null; getTickPosition a82 = null; setTickPosition a83 = null; NOTE_ON a84 = null; NOTE_OFF a85 = null; CONTROL_CHANGE a86 = null; PROGRAM_CHANGE a87 = null; PITCH_BEND a88 = null; CHANNEL_PRESSURE a89 = null; midi a90 = null; device a91 = null; port a92 = null; channel a93 = null; track a94 = null; android a95 = null; androidx a96 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("startRecording a0 = null; stopRecording a1 = null; AudioManager a2 = null; MediaPlayer a3 = null; InputDevice a4 = null; MidiManager a5 = null; MidiDevice a6 = null; MidiDeviceInfo a7 = null; MidiInputPort a8 = null; MidiOutputPort a9 = null; MidiReceiver a10 = null; MidiSender a11 = null; MidiDeviceService a12 = null; MidiUmpDeviceService a13 = null; MidiDeviceStatus a14 = null; MidiConnection a15 = null; PortInfo a16 = null; MidiSystem a17 = null; MidiChannel a18 = null; MidiEvent a19 = null; MidiMessage a20 = null; ShortMessage a21 = null; MetaMessage a22 = null; SysexMessage a23 = null; Sequencer a24 = null; Synthesizer a25 = null; Soundbank a26 = null; SoundbankResource a27 = null; MidiFileFormat a28 = null; MidiUnavailableException a29 = null; InvalidMidiDataException a30 = null; VoiceStatus a31 = null; Instrument a32 = null; Transmitter a33 = null; FEATURE_MIDI a34 = null; MIDI_SERVICE a35 = null; BIND_MIDI_DEVICE_SERVICE a36 = null; TRANSPORT_MIDI_BYTE_STREAM a37 = null; TRANSPORT_UNIVERSAL_MIDI_PACKETS a38 = null; getDevices a39 = null; getDevicesForTransport a40 = null; openDevice a41 = null; openBluetoothDevice a42 = null; registerDeviceCallback a43 = null; unregisterDeviceCallback a44 = null; onDeviceAdded a45 = null; onDeviceRemoved a46 = null; onDeviceStatusChanged a47 = null; openInputPort a48 = null; openOutputPort a49 = null; connectPorts a50 = null; getInputPortCount a51 = null; getOutputPortCount a52 = null; getPortNumber a53 = null; isInputPortOpen a54 = null; getOutputPortOpenCount a55 = null; getInputPortReceivers a56 = null; onGetInputPortReceivers a57 = null; getOutputPortReceivers a58 = null; onSend a59 = null; getMidiDeviceInfo a60 = null; getMidiDevice a61 = null; getSequencer a62 = null; getSynthesizer a63 = null; getSoundbank a64 = null; getDefaultSoundbank a65 = null; getMidiFileFormat a66 = null; getSequence a67 = null; getChannels a68 = null; loadAllInstruments a69 = null; noteOn a70 = null; noteOff a71 = null; controlChange a72 = null; programChange a73 = null; setPitchBend a74 = null; getPitchBend a75 = null; allNotesOff a76 = null; allSoundOff a77 = null; resetAllControllers a78 = null; setTempoInBPM a79 = null; getTempoInBPM a80 = null; setLoopCount a81 = null; getTickPosition a82 = null; setTickPosition a83 = null; NOTE_ON a84 = null; NOTE_OFF a85 = null; CONTROL_CHANGE a86 = null; PROGRAM_CHANGE a87 = null; PITCH_BEND a88 = null; CHANNEL_PRESSURE a89 = null; midi a90 = null; device a91 = null; port a92 = null; channel a93 = null; track a94 = null; android a95 = null; androidx a96 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "TYPE_BLUETOOTH", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "null", "def", "true"),
            keywords("midi a0 = null; device a1 = null; port a2 = null; channel a3 = null; track a4 = null; MidiTrack a5 = null; MidiFile a6 = null; Receiver a7 = null; Patch a8 = null; Sequence a9 = null; Track a10 = null; registerUmpDeviceCallback a11 = null; unregisterUmpDeviceCallback a12 = null; MidiDeviceCallback a13 = null; TYPE_USB a14 = null; TYPE_BLUETOOTH a15 = null; TYPE_VIRTUAL a16 = null; PROTOCOL_UMP a17 = null; onstatechange a18 = null; manufacturer a19 = null; inputs a20 = null; outputs a21 = null; sysex a22 = null; note a23 = null; velocity a24 = null; pitchBend a25 = null; tempo a26 = null; tick a27 = null; sequencer a28 = null; synthesizer a29 = null; soundbank a30 = null; android a31 = null; androidx a32 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf<String>(),
            strings("midi a0 = null; device a1 = null; port a2 = null; channel a3 = null; track a4 = null; MidiTrack a5 = null; MidiFile a6 = null; Receiver a7 = null; Patch a8 = null; Sequence a9 = null; Track a10 = null; registerUmpDeviceCallback a11 = null; unregisterUmpDeviceCallback a12 = null; MidiDeviceCallback a13 = null; TYPE_USB a14 = null; TYPE_BLUETOOTH a15 = null; TYPE_VIRTUAL a16 = null; PROTOCOL_UMP a17 = null; onstatechange a18 = null; manufacturer a19 = null; inputs a20 = null; outputs a21 = null; sysex a22 = null; note a23 = null; velocity a24 = null; pitchBend a25 = null; tempo a26 = null; tick a27 = null; sequencer a28 = null; synthesizer a29 = null; soundbank a30 = null; android a31 = null; androidx a32 = null; def y = true", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("MidiManager *a0 = nil; requestMIDIAccess *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; midi *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("MidiManager *a0 = nil; requestMIDIAccess *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; midi *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf("nil", "nil", "PKSecureElementPass", "nil", "nil", "nil", "nil", "nil", "BOOL", "YES"),
            keywords("MidiManager *a0 = nil; requestMIDIAccess *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; midi *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
        assertEquals(
            listOf<String>(),
            strings("MidiManager *a0 = nil; requestMIDIAccess *a1 = nil; PKSecureElementPass *a2 = nil; PKAddSecureElementPassConfiguration *a3 = nil; secureElementPass *a4 = nil; foundation *a5 = nil; midi *a6 = nil; BOOL y = YES;", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun midi418DartCsHtmlPythonConfirm() {
        // v0.1.418 midi profile audit: Dart ImagePicker dyes as before and MidiManager stays plain, C# FileOpenPicker dyes as before; HTML data-midi and midi dye as before, Python MidiManager stays plain and Tk dyes as before.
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
            keywords("var a0: MidiManager = x; var a1: requestMIDIAccess = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: midi = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MidiManager = x; var a1: requestMIDIAccess = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: midi = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("var", "var", "var", "ImagePicker", "var", "var", "var", "var", "true"),
            keywords("var a0: MidiManager = x; var a1: requestMIDIAccess = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: midi = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf<String>(),
            strings("var a0: MidiManager = x; var a1: requestMIDIAccess = x; var a2: ImagePicker = x; var a3: flutter = x; var a4: dart = x; var a5: midi = x; var y = true;", SyntaxLanguage.DART)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("MidiManager a0 = null; requestMIDIAccess a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; midi a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("MidiManager a0 = null; requestMIDIAccess a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; midi a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("null", "null", "FileOpenPicker", "null", "null", "null", "null", "bool", "true"),
            keywords("MidiManager a0 = null; requestMIDIAccess a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; midi a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf<String>(),
            strings("MidiManager a0 = null; requestMIDIAccess a1 = null; FileOpenPicker a2 = null; windows a3 = null; system a4 = null; midi a5 = null; bool y = true;", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            listOf("<div", "data-midi", "midi", "</div", "<script", "</script"),
            keywords("<div data-midi=\"secret\" midi=\"x\"></div><script>const a = midi;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-midi=\"secret\" midi=\"x\"></div><script>const a = midi;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("<div", "data-midi", "midi", "</div", "<script", "</script"),
            keywords("<div data-midi=\"secret\" midi=\"x\"></div><script>const a = midi;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("\"secret\"", "\"x\""),
            strings("<div data-midi=\"secret\" midi=\"x\"></div><script>const a = midi;</script>", SyntaxLanguage.HTML)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = MidiManager\nb = requestMIDIAccess\nc = midi\nd = device\ne = startRecording\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MidiManager\nb = requestMIDIAccess\nc = midi\nd = device\ne = startRecording\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("Tk", "socket", "True"),
            keywords("a = MidiManager\nb = requestMIDIAccess\nc = midi\nd = device\ne = startRecording\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MidiManager\nb = requestMIDIAccess\nc = midi\nd = device\ne = startRecording\nf = Tk\ng = socket\ny = True", SyntaxLanguage.PYTHON)
        )
        assertEquals(
            listOf("let", "let", "true"),
            keywords("let a: MidiScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: MidiScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 418\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 418\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 418\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 418\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = MidiScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MidiScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 418; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 418; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 418\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 418\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 418\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 418\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 418; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 418; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 418; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 418; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("let a: MidiScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf<String>(),
            strings("let a: MidiScreen = x; let y = true;", SyntaxLanguage.RUST)
        )
        assertEquals(
            listOf("var", "var", "true"),
            keywords("var a = 418\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf<String>(),
            strings("var a = 418\nvar y = true", SyntaxLanguage.GO)
        )
        assertEquals(
            listOf("True"),
            keywords("a = 418\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 418\nz = True", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            listOf("true"),
            keywords("a = MidiScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf<String>(),
            strings("a = MidiScreen\ny = true", SyntaxLanguage.RUBY)
        )
        assertEquals(
            listOf("<?php", "\$a", "\$y", "true"),
            keywords("<?php \$a = 418; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf<String>(),
            strings("<?php \$a = 418; \$y = true;", SyntaxLanguage.PHP)
        )
        assertEquals(
            listOf("local", "local", "true"),
            keywords("local a = 418\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf<String>(),
            strings("local a = 418\nlocal y = true", SyntaxLanguage.LUA)
        )
        assertEquals(
            listOf("true"),
            keywords("a = 418\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf<String>(),
            strings("a = 418\ny = true", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 418; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 418; bool y = true;", SyntaxLanguage.C)
        )
        assertEquals(
            listOf("int", "bool", "true"),
            keywords("int a = 418; bool y = true;", SyntaxLanguage.CPLUSPLUS)
        )
        assertEquals(
            listOf<String>(),
            strings("int a = 418; bool y = true;", SyntaxLanguage.CPLUSPLUS)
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
            keywords("MidiScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("MidiScreen true", SyntaxLanguage.PLAIN)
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
            keywords("MidiScreen true", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            listOf<String>(),
            strings("MidiScreen true", SyntaxLanguage.PLAIN)
        )
    }
}
