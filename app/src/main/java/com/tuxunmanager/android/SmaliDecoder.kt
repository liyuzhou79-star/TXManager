package com.tuxunmanager.android

/**
 * Dalvik bytecode -> smali text, pure Kotlin, no Android dependency.
 *
 * Decodes one method's code_item (the u16 instruction stream) into
 * smali-style lines: registers as v0/v1..., references as
 * "L...;", "L...;->name:Type" and "L...;->name(params)ret", branches
 * as :cond_N / :goto_N labels, switch / fill-array payloads as
 * .packed-switch / .sparse-switch / .array-data blocks, and
 * try/catch as .catch lines at the end.
 *
 * The opcode table follows the Dalvik bytecode spec; the register
 * layouts were verified against the app's own dex with dexdump
 * (v0.1.17): 22t/22s/22c pack two registers as nibbles in the
 * second byte (A low, B high); 22b packs A in the second byte and
 * B + literal in the second unit; 35c packs C/D/E/F/G as nibbles
 * in the second unit plus the high nibble of the first; switch
 * payload targets are relative to the switch instruction.
 * Unknown opcodes do not abort the whole method: they render as a
 * "# unknown opcode 0x.." comment line and decoding continues one
 * unit further, so one odd byte cannot hide the rest of the method.
 */

enum class SmaliRef {
    NONE, STRING, TYPE, FIELD, METHOD, PROTO, CALL_SITE, METHOD_HANDLE, INLINE
}

enum class SmaliFmt(val units: Int) {
    F10x(1), F12x(1), F11n(1), F11x(1), F10t(1), F20t(2), F30t(3),
    F22x(2), F21t(2), F21s(2), F21h(2), F21c(2), F23x(2), F22b(2),
    F22t(2), F22s(2), F22c(2), F32x(3), F31i(3), F31t(3), F31c(3),
    F35c(3), F3rc(3), F51l(5), F35mi(3), F3rmi(3), F45cc(4), F4rcc(4)
}

data class SmaliOp(val name: String, val fmt: SmaliFmt, val ref: SmaliRef)

/** One catch handler: type is null for catch-all. */
data class SmaliCatch(val type: String?, val addr: Int)

/** One try range, with its handlers. */
data class SmaliTry(val startAddr: Int, val endAddr: Int, val handlers: List<SmaliCatch>)

/** What the decoder needs from the dex: resolve an index to text. */
interface SmaliResolver {
    fun stringAt(index: Int): String
    fun typeAt(index: Int): String
    fun fieldAt(index: Int): String
    fun methodAt(index: Int): String
    fun protoAt(index: Int): String
    /** One call site as "{handle, name, proto}"; index into call_site_ids. */
    fun callSiteAt(index: Int): String
    /** One method handle, e.g. "invoke-static LClass;->name(params)ret". */
    fun methodHandleAt(index: Int): String
}

data class SmaliDecodeResult(
    val registers: Int,
    val lines: List<String>,
    val instructionCount: Int,
    val unknownCount: Int,
    /** v0.1.48: the instruction pc each line belongs to, parallel
     *  to [lines] (-1 for header / .line / .catch lines, so a
     *  caller can scroll to the line of one instruction). */
    val pcByLine: List<Int> = emptyList()
)

/** v0.1.48: the line a reference jump should land on for [pc]:
 *  the instruction line at that pc. A label (e.g. :try_start_0)
 *  can sit at the same pc as the instruction, so prefer the
 *  indented instruction line; fall back to the first line with
 *  that pc. -1 when the pc has no line at all. */
fun smaliLineForPc(result: SmaliDecodeResult, pc: Int): Int {
    if (pc < 0) return -1
    val instr = result.lines.indices.firstOrNull {
        result.pcByLine[it] == pc && result.lines[it].startsWith("    ")
    }
    return instr ?: result.pcByLine.indexOfFirst { it == pc }
}

/** The opcode table: opcode -> (smali name, format, reference kind). */
private fun opcodeInfo(op: Int): SmaliOp? {
    val none = SmaliRef.NONE
    return when (op) {
        0x00 -> SmaliOp("nop", SmaliFmt.F10x, none)
        0x01 -> SmaliOp("move", SmaliFmt.F12x, none)
        0x02 -> SmaliOp("move/from16", SmaliFmt.F22x, none)
        0x03 -> SmaliOp("move/16", SmaliFmt.F32x, none)
        0x04 -> SmaliOp("move-wide", SmaliFmt.F12x, none)
        0x05 -> SmaliOp("move-wide/from16", SmaliFmt.F22x, none)
        0x06 -> SmaliOp("move-wide/16", SmaliFmt.F32x, none)
        0x07 -> SmaliOp("move-object", SmaliFmt.F12x, none)
        0x08 -> SmaliOp("move-object/from16", SmaliFmt.F22x, none)
        0x09 -> SmaliOp("move-object/16", SmaliFmt.F32x, none)
        0x0a -> SmaliOp("move-result", SmaliFmt.F11x, none)
        0x0b -> SmaliOp("move-result-wide", SmaliFmt.F11x, none)
        0x0c -> SmaliOp("move-result-object", SmaliFmt.F11x, none)
        0x0d -> SmaliOp("move-exception", SmaliFmt.F11x, none)
        0x0e -> SmaliOp("return-void", SmaliFmt.F10x, none)
        0x0f -> SmaliOp("return", SmaliFmt.F11x, none)
        0x10 -> SmaliOp("return-wide", SmaliFmt.F11x, none)
        0x11 -> SmaliOp("return-object", SmaliFmt.F11x, none)
        0x12 -> SmaliOp("const/4", SmaliFmt.F11n, none)
        0x13 -> SmaliOp("const/16", SmaliFmt.F21s, none)
        0x14 -> SmaliOp("const", SmaliFmt.F31i, none)
        0x15 -> SmaliOp("const/high16", SmaliFmt.F21h, none)
        0x16 -> SmaliOp("const-wide/16", SmaliFmt.F21s, none)
        0x17 -> SmaliOp("const-wide/32", SmaliFmt.F31i, none)
        0x18 -> SmaliOp("const-wide", SmaliFmt.F51l, none)
        0x19 -> SmaliOp("const-wide/high16", SmaliFmt.F21h, none)
        0x1a -> SmaliOp("const-string", SmaliFmt.F21c, SmaliRef.STRING)
        0x1b -> SmaliOp("const-string/jumbo", SmaliFmt.F31c, SmaliRef.STRING)
        0x1c -> SmaliOp("check-cast", SmaliFmt.F21c, SmaliRef.TYPE)
        0x1d -> SmaliOp("monitor-enter", SmaliFmt.F11x, none)
        0x1e -> SmaliOp("monitor-exit", SmaliFmt.F11x, none)
        0x1f -> SmaliOp("const-class", SmaliFmt.F21c, SmaliRef.TYPE)
        0x20 -> SmaliOp("instance-of", SmaliFmt.F22c, SmaliRef.TYPE)
        0x21 -> SmaliOp("array-length", SmaliFmt.F12x, none)
        0x22 -> SmaliOp("new-instance", SmaliFmt.F21c, SmaliRef.TYPE)
        0x23 -> SmaliOp("new-array", SmaliFmt.F22c, SmaliRef.TYPE)
        0x24 -> SmaliOp("filled-new-array", SmaliFmt.F35c, SmaliRef.TYPE)
        0x25 -> SmaliOp("filled-new-array/range", SmaliFmt.F3rc, SmaliRef.TYPE)
        0x26 -> SmaliOp("fill-array-data", SmaliFmt.F31t, none)
        0x27 -> SmaliOp("throw", SmaliFmt.F11x, none)
        0x28 -> SmaliOp("goto", SmaliFmt.F10t, none)
        0x29 -> SmaliOp("goto/16", SmaliFmt.F20t, none)
        0x2a -> SmaliOp("goto/32", SmaliFmt.F30t, none)
        0x2b -> SmaliOp("packed-switch", SmaliFmt.F31t, none)
        0x2c -> SmaliOp("sparse-switch", SmaliFmt.F31t, none)
        0x2d -> SmaliOp("cmpl-float", SmaliFmt.F23x, none)
        0x2e -> SmaliOp("cmpg-float", SmaliFmt.F23x, none)
        0x2f -> SmaliOp("cmpl-double", SmaliFmt.F23x, none)
        0x30 -> SmaliOp("cmpg-double", SmaliFmt.F23x, none)
        0x31 -> SmaliOp("cmp-long", SmaliFmt.F23x, none)
        0x32 -> SmaliOp("if-eq", SmaliFmt.F22t, none)
        0x33 -> SmaliOp("if-ne", SmaliFmt.F22t, none)
        0x34 -> SmaliOp("if-lt", SmaliFmt.F22t, none)
        0x35 -> SmaliOp("if-ge", SmaliFmt.F22t, none)
        0x36 -> SmaliOp("if-gt", SmaliFmt.F22t, none)
        0x37 -> SmaliOp("if-le", SmaliFmt.F22t, none)
        0x38 -> SmaliOp("if-eqz", SmaliFmt.F21t, none)
        0x39 -> SmaliOp("if-nez", SmaliFmt.F21t, none)
        0x3a -> SmaliOp("if-ltz", SmaliFmt.F21t, none)
        0x3b -> SmaliOp("if-gez", SmaliFmt.F21t, none)
        0x3c -> SmaliOp("if-gtz", SmaliFmt.F21t, none)
        0x3d -> SmaliOp("if-lez", SmaliFmt.F21t, none)
        0x44 -> SmaliOp("aget", SmaliFmt.F23x, none)
        0x45 -> SmaliOp("aget-wide", SmaliFmt.F23x, none)
        0x46 -> SmaliOp("aget-object", SmaliFmt.F23x, none)
        0x47 -> SmaliOp("aget-boolean", SmaliFmt.F23x, none)
        0x48 -> SmaliOp("aget-byte", SmaliFmt.F23x, none)
        0x49 -> SmaliOp("aget-char", SmaliFmt.F23x, none)
        0x4a -> SmaliOp("aget-short", SmaliFmt.F23x, none)
        0x4b -> SmaliOp("aput", SmaliFmt.F23x, none)
        0x4c -> SmaliOp("aput-wide", SmaliFmt.F23x, none)
        0x4d -> SmaliOp("aput-object", SmaliFmt.F23x, none)
        0x4e -> SmaliOp("aput-boolean", SmaliFmt.F23x, none)
        0x4f -> SmaliOp("aput-byte", SmaliFmt.F23x, none)
        0x50 -> SmaliOp("aput-char", SmaliFmt.F23x, none)
        0x51 -> SmaliOp("aput-short", SmaliFmt.F23x, none)
        0x52 -> SmaliOp("iget", SmaliFmt.F22c, SmaliRef.FIELD)
        0x53 -> SmaliOp("iget-wide", SmaliFmt.F22c, SmaliRef.FIELD)
        0x54 -> SmaliOp("iget-object", SmaliFmt.F22c, SmaliRef.FIELD)
        0x55 -> SmaliOp("iget-boolean", SmaliFmt.F22c, SmaliRef.FIELD)
        0x56 -> SmaliOp("iget-byte", SmaliFmt.F22c, SmaliRef.FIELD)
        0x57 -> SmaliOp("iget-char", SmaliFmt.F22c, SmaliRef.FIELD)
        0x58 -> SmaliOp("iget-short", SmaliFmt.F22c, SmaliRef.FIELD)
        0x59 -> SmaliOp("iput", SmaliFmt.F22c, SmaliRef.FIELD)
        0x5a -> SmaliOp("iput-wide", SmaliFmt.F22c, SmaliRef.FIELD)
        0x5b -> SmaliOp("iput-object", SmaliFmt.F22c, SmaliRef.FIELD)
        0x5c -> SmaliOp("iput-boolean", SmaliFmt.F22c, SmaliRef.FIELD)
        0x5d -> SmaliOp("iput-byte", SmaliFmt.F22c, SmaliRef.FIELD)
        0x5e -> SmaliOp("iput-char", SmaliFmt.F22c, SmaliRef.FIELD)
        0x5f -> SmaliOp("iput-short", SmaliFmt.F22c, SmaliRef.FIELD)
        0x60 -> SmaliOp("sget", SmaliFmt.F21c, SmaliRef.FIELD)
        0x61 -> SmaliOp("sget-wide", SmaliFmt.F21c, SmaliRef.FIELD)
        0x62 -> SmaliOp("sget-object", SmaliFmt.F21c, SmaliRef.FIELD)
        0x63 -> SmaliOp("sget-boolean", SmaliFmt.F21c, SmaliRef.FIELD)
        0x64 -> SmaliOp("sget-byte", SmaliFmt.F21c, SmaliRef.FIELD)
        0x65 -> SmaliOp("sget-char", SmaliFmt.F21c, SmaliRef.FIELD)
        0x66 -> SmaliOp("sget-short", SmaliFmt.F21c, SmaliRef.FIELD)
        0x67 -> SmaliOp("sput", SmaliFmt.F21c, SmaliRef.FIELD)
        0x68 -> SmaliOp("sput-wide", SmaliFmt.F21c, SmaliRef.FIELD)
        0x69 -> SmaliOp("sput-object", SmaliFmt.F21c, SmaliRef.FIELD)
        0x6a -> SmaliOp("sput-boolean", SmaliFmt.F21c, SmaliRef.FIELD)
        0x6b -> SmaliOp("sput-byte", SmaliFmt.F21c, SmaliRef.FIELD)
        0x6c -> SmaliOp("sput-char", SmaliFmt.F21c, SmaliRef.FIELD)
        0x6d -> SmaliOp("sput-short", SmaliFmt.F21c, SmaliRef.FIELD)
        0x6e -> SmaliOp("invoke-virtual", SmaliFmt.F35c, SmaliRef.METHOD)
        0x6f -> SmaliOp("invoke-super", SmaliFmt.F35c, SmaliRef.METHOD)
        0x70 -> SmaliOp("invoke-direct", SmaliFmt.F35c, SmaliRef.METHOD)
        0x71 -> SmaliOp("invoke-static", SmaliFmt.F35c, SmaliRef.METHOD)
        0x72 -> SmaliOp("invoke-interface", SmaliFmt.F35c, SmaliRef.METHOD)
        0x74 -> SmaliOp("invoke-virtual/range", SmaliFmt.F3rc, SmaliRef.METHOD)
        0x75 -> SmaliOp("invoke-super/range", SmaliFmt.F3rc, SmaliRef.METHOD)
        0x76 -> SmaliOp("invoke-direct/range", SmaliFmt.F3rc, SmaliRef.METHOD)
        0x77 -> SmaliOp("invoke-static/range", SmaliFmt.F3rc, SmaliRef.METHOD)
        0x78 -> SmaliOp("invoke-interface/range", SmaliFmt.F3rc, SmaliRef.METHOD)
        0x7b -> SmaliOp("neg-int", SmaliFmt.F12x, none)
        0x7c -> SmaliOp("not-int", SmaliFmt.F12x, none)
        0x7d -> SmaliOp("neg-long", SmaliFmt.F12x, none)
        0x7e -> SmaliOp("not-long", SmaliFmt.F12x, none)
        0x7f -> SmaliOp("neg-float", SmaliFmt.F12x, none)
        0x80 -> SmaliOp("neg-double", SmaliFmt.F12x, none)
        0x81 -> SmaliOp("int-to-long", SmaliFmt.F12x, none)
        0x82 -> SmaliOp("int-to-float", SmaliFmt.F12x, none)
        0x83 -> SmaliOp("int-to-double", SmaliFmt.F12x, none)
        0x84 -> SmaliOp("long-to-int", SmaliFmt.F12x, none)
        0x85 -> SmaliOp("long-to-float", SmaliFmt.F12x, none)
        0x86 -> SmaliOp("long-to-double", SmaliFmt.F12x, none)
        0x87 -> SmaliOp("float-to-int", SmaliFmt.F12x, none)
        0x88 -> SmaliOp("float-to-long", SmaliFmt.F12x, none)
        0x89 -> SmaliOp("float-to-double", SmaliFmt.F12x, none)
        0x8a -> SmaliOp("double-to-int", SmaliFmt.F12x, none)
        0x8b -> SmaliOp("double-to-long", SmaliFmt.F12x, none)
        0x8c -> SmaliOp("double-to-float", SmaliFmt.F12x, none)
        0x8d -> SmaliOp("int-to-byte", SmaliFmt.F12x, none)
        0x8e -> SmaliOp("int-to-char", SmaliFmt.F12x, none)
        0x8f -> SmaliOp("int-to-short", SmaliFmt.F12x, none)
        0x90 -> SmaliOp("add-int", SmaliFmt.F23x, none)
        0x91 -> SmaliOp("sub-int", SmaliFmt.F23x, none)
        0x92 -> SmaliOp("mul-int", SmaliFmt.F23x, none)
        0x93 -> SmaliOp("div-int", SmaliFmt.F23x, none)
        0x94 -> SmaliOp("rem-int", SmaliFmt.F23x, none)
        0x95 -> SmaliOp("and-int", SmaliFmt.F23x, none)
        0x96 -> SmaliOp("or-int", SmaliFmt.F23x, none)
        0x97 -> SmaliOp("xor-int", SmaliFmt.F23x, none)
        0x98 -> SmaliOp("shl-int", SmaliFmt.F23x, none)
        0x99 -> SmaliOp("shr-int", SmaliFmt.F23x, none)
        0x9a -> SmaliOp("ushr-int", SmaliFmt.F23x, none)
        0x9b -> SmaliOp("add-long", SmaliFmt.F23x, none)
        0x9c -> SmaliOp("sub-long", SmaliFmt.F23x, none)
        0x9d -> SmaliOp("mul-long", SmaliFmt.F23x, none)
        0x9e -> SmaliOp("div-long", SmaliFmt.F23x, none)
        0x9f -> SmaliOp("rem-long", SmaliFmt.F23x, none)
        0xa0 -> SmaliOp("and-long", SmaliFmt.F23x, none)
        0xa1 -> SmaliOp("or-long", SmaliFmt.F23x, none)
        0xa2 -> SmaliOp("xor-long", SmaliFmt.F23x, none)
        0xa3 -> SmaliOp("shl-long", SmaliFmt.F23x, none)
        0xa4 -> SmaliOp("shr-long", SmaliFmt.F23x, none)
        0xa5 -> SmaliOp("ushr-long", SmaliFmt.F23x, none)
        0xa6 -> SmaliOp("add-float", SmaliFmt.F23x, none)
        0xa7 -> SmaliOp("sub-float", SmaliFmt.F23x, none)
        0xa8 -> SmaliOp("mul-float", SmaliFmt.F23x, none)
        0xa9 -> SmaliOp("div-float", SmaliFmt.F23x, none)
        0xaa -> SmaliOp("rem-float", SmaliFmt.F23x, none)
        0xab -> SmaliOp("add-double", SmaliFmt.F23x, none)
        0xac -> SmaliOp("sub-double", SmaliFmt.F23x, none)
        0xad -> SmaliOp("mul-double", SmaliFmt.F23x, none)
        0xae -> SmaliOp("div-double", SmaliFmt.F23x, none)
        0xaf -> SmaliOp("rem-double", SmaliFmt.F23x, none)
        0xb0 -> SmaliOp("add-int/2addr", SmaliFmt.F12x, none)
        0xb1 -> SmaliOp("sub-int/2addr", SmaliFmt.F12x, none)
        0xb2 -> SmaliOp("mul-int/2addr", SmaliFmt.F12x, none)
        0xb3 -> SmaliOp("div-int/2addr", SmaliFmt.F12x, none)
        0xb4 -> SmaliOp("rem-int/2addr", SmaliFmt.F12x, none)
        0xb5 -> SmaliOp("and-int/2addr", SmaliFmt.F12x, none)
        0xb6 -> SmaliOp("or-int/2addr", SmaliFmt.F12x, none)
        0xb7 -> SmaliOp("xor-int/2addr", SmaliFmt.F12x, none)
        0xb8 -> SmaliOp("shl-int/2addr", SmaliFmt.F12x, none)
        0xb9 -> SmaliOp("shr-int/2addr", SmaliFmt.F12x, none)
        0xba -> SmaliOp("ushr-int/2addr", SmaliFmt.F12x, none)
        0xbb -> SmaliOp("add-long/2addr", SmaliFmt.F12x, none)
        0xbc -> SmaliOp("sub-long/2addr", SmaliFmt.F12x, none)
        0xbd -> SmaliOp("mul-long/2addr", SmaliFmt.F12x, none)
        0xbe -> SmaliOp("div-long/2addr", SmaliFmt.F12x, none)
        0xbf -> SmaliOp("rem-long/2addr", SmaliFmt.F12x, none)
        0xc0 -> SmaliOp("and-long/2addr", SmaliFmt.F12x, none)
        0xc1 -> SmaliOp("or-long/2addr", SmaliFmt.F12x, none)
        0xc2 -> SmaliOp("xor-long/2addr", SmaliFmt.F12x, none)
        0xc3 -> SmaliOp("shl-long/2addr", SmaliFmt.F12x, none)
        0xc4 -> SmaliOp("shr-long/2addr", SmaliFmt.F12x, none)
        0xc5 -> SmaliOp("ushr-long/2addr", SmaliFmt.F12x, none)
        0xc6 -> SmaliOp("add-float/2addr", SmaliFmt.F12x, none)
        0xc7 -> SmaliOp("sub-float/2addr", SmaliFmt.F12x, none)
        0xc8 -> SmaliOp("mul-float/2addr", SmaliFmt.F12x, none)
        0xc9 -> SmaliOp("div-float/2addr", SmaliFmt.F12x, none)
        0xca -> SmaliOp("rem-float/2addr", SmaliFmt.F12x, none)
        0xcb -> SmaliOp("add-double/2addr", SmaliFmt.F12x, none)
        0xcc -> SmaliOp("sub-double/2addr", SmaliFmt.F12x, none)
        0xcd -> SmaliOp("mul-double/2addr", SmaliFmt.F12x, none)
        0xce -> SmaliOp("div-double/2addr", SmaliFmt.F12x, none)
        0xcf -> SmaliOp("rem-double/2addr", SmaliFmt.F12x, none)
        0xd0 -> SmaliOp("add-int/lit16", SmaliFmt.F22s, none)
        0xd1 -> SmaliOp("rsub-int", SmaliFmt.F22s, none)
        0xd2 -> SmaliOp("mul-int/lit16", SmaliFmt.F22s, none)
        0xd3 -> SmaliOp("div-int/lit16", SmaliFmt.F22s, none)
        0xd4 -> SmaliOp("rem-int/lit16", SmaliFmt.F22s, none)
        0xd5 -> SmaliOp("and-int/lit16", SmaliFmt.F22s, none)
        0xd6 -> SmaliOp("or-int/lit16", SmaliFmt.F22s, none)
        0xd7 -> SmaliOp("xor-int/lit16", SmaliFmt.F22s, none)
        0xd8 -> SmaliOp("add-int/lit8", SmaliFmt.F22b, none)
        0xd9 -> SmaliOp("rsub-int/lit8", SmaliFmt.F22b, none)
        0xda -> SmaliOp("mul-int/lit8", SmaliFmt.F22b, none)
        0xdb -> SmaliOp("div-int/lit8", SmaliFmt.F22b, none)
        0xdc -> SmaliOp("rem-int/lit8", SmaliFmt.F22b, none)
        0xdd -> SmaliOp("and-int/lit8", SmaliFmt.F22b, none)
        0xde -> SmaliOp("or-int/lit8", SmaliFmt.F22b, none)
        0xdf -> SmaliOp("xor-int/lit8", SmaliFmt.F22b, none)
        0xe0 -> SmaliOp("shl-int/lit8", SmaliFmt.F22b, none)
        0xe1 -> SmaliOp("shr-int/lit8", SmaliFmt.F22b, none)
        0xe2 -> SmaliOp("ushr-int/lit8", SmaliFmt.F22b, none)
        0xee -> SmaliOp("execute-inline", SmaliFmt.F35mi, SmaliRef.INLINE)
        0xef -> SmaliOp("execute-inline/range", SmaliFmt.F3rmi, SmaliRef.INLINE)
        // v0.1.97: the real opcodes are 0xfa-0xff (AOSP Dalvik
        // bytecode reference); 0xf0-0xf5 are unused. 45cc/4rcc
        // proto is the 4th unit (pc+3), not pc+2.
        0xfa -> SmaliOp("invoke-polymorphic", SmaliFmt.F45cc, SmaliRef.METHOD)
        0xfb -> SmaliOp("invoke-polymorphic/range", SmaliFmt.F4rcc, SmaliRef.METHOD)
        0xfc -> SmaliOp("invoke-custom", SmaliFmt.F35c, SmaliRef.CALL_SITE)
        0xfd -> SmaliOp("invoke-custom/range", SmaliFmt.F3rc, SmaliRef.CALL_SITE)
        0xfe -> SmaliOp("const-method-handle", SmaliFmt.F21c, SmaliRef.METHOD_HANDLE)
        0xff -> SmaliOp("const-method-type", SmaliFmt.F21c, SmaliRef.PROTO)
        else -> null
    }
}

private fun s16(v: Int): Int = if (v and 0x8000 != 0) v - 0x10000 else v
private fun s32(lo: Int, hi: Int): Int = lo or (hi shl 16)
private fun s8(v: Int): Int = if (v and 0x80 != 0) v - 0x100 else v

/** Hex like baksmali: non-negative as 0x.., negative as -0x... */
// v0.1.97: -Long.MIN_VALUE overflows back to Long.MIN_VALUE, so
// it gets its own branch instead of rendering "-0x-8000...".
private fun formatLit(value: Long): String =
    when {
        value == Long.MIN_VALUE -> "-0x8000000000000000"
        value < 0 -> "-0x${(-value).toString(16)}"
        else -> "0x${value.toString(16)}"
    }

private fun escapeSmaliString(s: String): String {
    val sb = StringBuilder()
    for (ch in s) {
        when (ch) {
            '"' -> sb.append("\\\"")
            '\\' -> sb.append("\\\\")
            '\n' -> sb.append("\\n")
            '\r' -> sb.append("\\r")
            '\t' -> sb.append("\\t")
            else -> if (ch.code < 0x20 || ch.code == 0x7F) {
                sb.append("\\u")
                sb.append(ch.code.toString(16).padStart(4, '0'))
            } else {
                sb.append(ch)
            }
        }
    }
    return sb.toString()
}

private data class ParsedInsn(
    val pc: Int,
    val op: Int,
    val info: SmaliOp?,
    val regs: List<Int>,
    val lit: Long,
    val refText: String?,
    val protoText: String?,
    val target: Int?,
    val width: Int
)

private data class ParsedPayload(
    val pc: Int,
    /** 0 = packed-switch, 1 = sparse-switch, 2 = array-data */
    val kind: Int,
    val size: Int,
    val firstKey: Int,
    val keys: IntArray,
    val targets: IntArray,
    val elemWidth: Int,
    val values: LongArray
)

object SmaliDecoder {

    /**
     * Decode one method body.
     *
     * @param registers registers_size from the code_item
     * @param insns the instruction stream as u16 values
     * @param tries try ranges with their catch handlers
     * @param resolver turns string/type/field/method/proto indices into text
     * @param lineByPc source line per instruction address, from
     * debug_info (empty when the method has no debug info); a
     * ".line N" directive is emitted before an instruction whenever
     * its line differs from the previous instruction's line
     * @throws DexParseException when the stream is truncated or a
     * reference index is out of range
     */
    fun decode(
        registers: Int,
        insns: IntArray,
        tries: List<SmaliTry>,
        resolver: SmaliResolver,
        lineByPc: Map<Int, Int> = emptyMap()
    ): SmaliDecodeResult {
        val parsed = ArrayList<ParsedInsn>()
        val payloads = ArrayList<ParsedPayload>()
        // payload address -> the switch instruction that references it
        val payloadRefKind = HashMap<Int, Int>()
        var pc = 0
        var unknown = 0
        while (pc < insns.size) {
            val unit = insns[pc]
            if (unit == 0x0100 || unit == 0x0200 || unit == 0x0300) {
                val payload = parsePayload(insns, pc)
                payloads.add(payload)
                pc += payloadUnits(insns, pc)
                continue
            }
            val op = unit and 0xFF
            val info = opcodeInfo(op)
            if (info == null) {
                unknown++
                parsed.add(
                    ParsedInsn(pc, op, null, emptyList(), 0L, null, null, null, 1)
                )
                pc += 1
                continue
            }
            val width = info.fmt.units
            if (pc + width > insns.size) {
                throw DexParseException("truncated instruction at offset $pc")
            }
            val parsedInsn = parseInsn(insns, pc, op, info, resolver)
            if (info.name == "packed-switch" || info.name == "sparse-switch" ||
                info.name == "fill-array-data"
            ) {
                val target = parsedInsn.target
                if (target != null) {
                    val kind = when (info.name) {
                        "packed-switch" -> 0
                        "sparse-switch" -> 1
                        else -> 2
                    }
                    payloadRefKind[target] = kind
                }
            }
            parsed.add(parsedInsn)
            pc += width
        }

        // ---- labels: one counter per kind, in address order ----
        val labelAt = HashMap<Int, MutableList<String>>()
        fun addLabel(addr: Int, label: String) {
            labelAt.getOrPut(addr) { ArrayList() }.add(label)
        }
        var condN = 0
        var gotoN = 0
        var pswitchN = 0
        var sswitchN = 0
        // Branch targets, in address order so numbering is stable.
        // Two branches to the same address share one label.
        val branchTargets = LinkedHashMap<Pair<Int, String>, Unit>()
        for (insn in parsed) {
            val target = insn.target ?: continue
            when (insn.info?.fmt) {
                SmaliFmt.F21t, SmaliFmt.F22t -> branchTargets[Pair(target, "cond")] = Unit
                SmaliFmt.F10t, SmaliFmt.F20t, SmaliFmt.F30t -> branchTargets[Pair(target, "goto")] = Unit
                else -> Unit
            }
        }
        for ((key, _) in branchTargets.entries.sortedBy { it.key.first }) {
            when (key.second) {
                "cond" -> addLabel(key.first, ":cond_${condN++}")
                "goto" -> addLabel(key.first, ":goto_${gotoN++}")
            }
        }
        // Switch payload targets are relative to the switch instruction.
        // They need labels too, numbered per kind in address order.
        val switchTargets = LinkedHashMap<Pair<Int, Int>, Unit>()
        for (payload in payloads) {
            val switchPc = findReferringSwitch(parsed, payload.pc)
            val base = switchPc ?: payload.pc
            for (t in payload.targets) {
                switchTargets[Pair(base + t, payload.kind)] = Unit
            }
        }
        for ((key, _) in switchTargets.entries.sortedBy { it.key.first }) {
            when (key.second) {
                0 -> addLabel(key.first, ":pswitch_${pswitchN++}")
                1 -> addLabel(key.first, ":sswitch_${sswitchN++}")
            }
        }
        // Payload data labels.
        var pswitchDataN = 0
        var sswitchDataN = 0
        var arrayN = 0
        val payloadLabel = HashMap<Int, String>()
        for (payload in payloads.sortedBy { it.pc }) {
            val kind = payloadRefKind[payload.pc] ?: payload.kind
            val label = when (kind) {
                0 -> ":pswitch_data_${pswitchDataN++}"
                1 -> ":sswitch_data_${sswitchDataN++}"
                else -> ":array_${arrayN++}"
            }
            payloadLabel[payload.pc] = label
            addLabel(payload.pc, label)
        }
        // Try ranges and handler addresses.
        var tryN = 0
        val handlerLabel = HashMap<Int, String>()
        var handlerN = 0
        for (t in tries) {
            addLabel(t.startAddr, ":try_start_${tryN}")
            addLabel(t.endAddr, ":try_end_${tryN}")
            tryN++
            for (h in t.handlers) {
                if (!handlerLabel.containsKey(h.addr)) {
                    handlerLabel[h.addr] = ":handler_${handlerN++}"
                }
                addLabel(h.addr, handlerLabel[h.addr]!!)
            }
        }
        // A label per address, in a fixed order: data labels first,
        // then try labels, then branch labels, so the same address
        // always renders the same way.
        val orderedLabelAt = HashMap<Int, List<String>>()
        for ((addr, labels) in labelAt) {
            val order = mapOf(
                "pswitch_data" to 0, "sswitch_data" to 1, "array" to 2,
                "try_start" to 3, "try_end" to 4, "handler" to 5,
                "cond" to 6, "goto" to 7, "pswitch" to 8, "sswitch" to 9
            )
            fun labelKey(label: String): String {
                val body = label.removePrefix(":")
                return when {
                    body.startsWith("pswitch_data") -> "pswitch_data"
                    body.startsWith("sswitch_data") -> "sswitch_data"
                    body.startsWith("try_start") -> "try_start"
                    body.startsWith("try_end") -> "try_end"
                    body.startsWith("handler") -> "handler"
                    body.startsWith("cond") -> "cond"
                    body.startsWith("goto") -> "goto"
                    body.startsWith("pswitch") -> "pswitch"
                    body.startsWith("sswitch") -> "sswitch"
                    body.startsWith("array") -> "array"
                    else -> body
                }
            }
            orderedLabelAt[addr] = labels.sortedBy { label ->
                order[labelKey(label)] ?: 10
            }.distinct()
        }
        // The switch instruction itself references the payload label.
        val payloadLabelByAddr = payloadLabel

        val lines = ArrayList<String>()
        // v0.1.48: the pc each line belongs to, parallel to lines.
        val pcByLine = ArrayList<Int>()
        fun addLine(text: String, pc: Int) {
            lines.add(text)
            pcByLine.add(pc)
        }
        addLine(".registers $registers", -1)
        // Walk addresses in order, emitting labels then the item there.
        val insnByPc = parsed.associateBy { it.pc }
        val payloadByPc = payloads.associateBy { it.pc }
        var addr = 0
        var lastSrcLine: Int? = null
        while (addr < insns.size) {
            val labels = orderedLabelAt[addr]
            if (labels != null) {
                for (label in labels) addLine(label, addr)
            }
            val payload = payloadByPc[addr]
            if (payload != null) {
                val switchPc = findReferringSwitch(parsed, payload.pc)
                for (line in renderPayload(payload, switchPc, orderedLabelAt)) {
                    addLine(line, payload.pc)
                }
                addr += payloadUnits(insns, addr)
                continue
            }
            val insn = insnByPc[addr]
            if (insn != null) {
                val srcLine = lineByPc[insn.pc]
                if (srcLine != null && srcLine != lastSrcLine) {
                    addLine(".line $srcLine", -1)
                    lastSrcLine = srcLine
                }
                addLine(
                    "    " + renderInsn(insn, orderedLabelAt, payloadLabelByAddr, payloadRefKind),
                    insn.pc
                )
                addr += insn.width
                continue
            }
            // No instruction starts here: an unknown-opcode unit was
            // already recorded as a 1-wide parsed item, so this should
            // not happen; skip one unit to stay in sync.
            addr += 1
        }
        // Labels at the very end (a try range ending at the last
        // instruction) have no instruction after them; emit them here.
        val endLabels = orderedLabelAt[insns.size]
        if (endLabels != null) {
            for (label in endLabels) addLine(label, insns.size)
        }
        // Catch directives at the end, like baksmali.
        var tryIdx = 0
        for (t in tries) {
            for (h in t.handlers) {
                val handler = handlerLabel[h.addr] ?: ":handler_?"
                if (h.type == null) {
                    addLine(".catch-all {:try_start_$tryIdx .. :try_end_$tryIdx} $handler", -1)
                } else {
                    addLine(".catch ${h.type} {:try_start_$tryIdx .. :try_end_$tryIdx} $handler", -1)
                }
            }
            tryIdx++
        }
        return SmaliDecodeResult(
            registers = registers,
            lines = lines,
            instructionCount = parsed.size,
            unknownCount = unknown,
            pcByLine = pcByLine
        )
    }

    private fun findReferringSwitch(parsed: List<ParsedInsn>, payloadPc: Int): Int? {
        for (insn in parsed) {
            if (insn.target == payloadPc &&
                (insn.info?.name == "packed-switch" ||
                    insn.info?.name == "sparse-switch" ||
                    insn.info?.name == "fill-array-data")
            ) {
                return insn.pc
            }
        }
        return null
    }

    private fun payloadUnits(insns: IntArray, pc: Int): Int {
        return when (insns[pc]) {
            0x0100 -> {
                val size = insns[pc + 1]
                4 + size * 2
            }
            0x0200 -> {
                val size = insns[pc + 1]
                2 + size * 4
            }
            else -> {
                val width = insns[pc + 1]
                val size = s32(insns[pc + 2], insns[pc + 3])
                // v0.1.97: same Long arithmetic as parsePayload
                // (only reached after parsePayload validated, but
                // cheap to keep the two in step).
                if (size < 0) {
                    throw DexParseException(
                        "fill-array-data payload has a negative element count: $size"
                    )
                }
                (4 + (size.toLong() * width + 1) / 2).toInt()
            }
        }
    }

    private fun parsePayload(insns: IntArray, pc: Int): ParsedPayload {
        return when (insns[pc]) {
            0x0100 -> {
                if (pc + 4 > insns.size) {
                    throw DexParseException("truncated packed-switch payload at $pc")
                }
                val size = insns[pc + 1]
                if (pc + 4 + size * 2 > insns.size) {
                    throw DexParseException("packed-switch payload runs past end of code")
                }
                val firstKey = s32(insns[pc + 2], insns[pc + 3])
                val targets = IntArray(size) { i ->
                    s32(insns[pc + 4 + i * 2], insns[pc + 5 + i * 2])
                }
                ParsedPayload(pc, 0, size, firstKey, IntArray(0), targets, 0, LongArray(0))
            }
            0x0200 -> {
                if (pc + 2 > insns.size) {
                    throw DexParseException("truncated sparse-switch payload at $pc")
                }
                val size = insns[pc + 1]
                if (pc + 2 + size * 4 > insns.size) {
                    throw DexParseException("sparse-switch payload runs past end of code")
                }
                val keys = IntArray(size) { i ->
                    s32(insns[pc + 2 + i * 2], insns[pc + 3 + i * 2])
                }
                val targets = IntArray(size) { i ->
                    s32(insns[pc + 2 + size * 2 + i * 2], insns[pc + 3 + size * 2 + i * 2])
                }
                ParsedPayload(pc, 1, size, 0, keys, targets, 0, LongArray(0))
            }
            else -> {
                if (pc + 4 > insns.size) {
                    throw DexParseException("truncated fill-array-data payload at $pc")
                }
                val width = insns[pc + 1]
                val size = s32(insns[pc + 2], insns[pc + 3])
                // v0.1.97: Long arithmetic — size * width overflows
                // Int for huge sizes (0x40000000 x 8 wraps to 0,
                // the bounds check passes, LongArray then tries an
                // 8GB allocation). A negative size is corrupt, not
                // an empty array.
                if (size < 0) {
                    throw DexParseException(
                        "fill-array-data payload has a negative element count: $size"
                    )
                }
                if (width != 1 && width != 2 && width != 4 && width != 8) {
                    throw DexParseException("bad fill-array-data element width: $width")
                }
                val dataUnits = (size.toLong() * width + 1) / 2
                if (pc + 4L + dataUnits > insns.size) {
                    throw DexParseException("fill-array-data payload runs past end of code")
                }
                val values = LongArray(size) { i ->
                    val byteOff = i * width
                    var v = 0L
                    for (b in 0 until width) {
                        val unitIdx = pc + 4 + (byteOff + b) / 2
                        val byteVal = if ((byteOff + b) % 2 == 0) {
                            insns[unitIdx] and 0xFF
                        } else {
                            (insns[unitIdx] ushr 8) and 0xFF
                        }
                        v = v or (byteVal.toLong() shl (b * 8))
                    }
                    // Sign-extend to the element width.
                    when (width) {
                        1 -> if (v and 0x80L != 0L) v - 0x100L else v
                        2 -> if (v and 0x8000L != 0L) v - 0x10000L else v
                        4 -> if (v and 0x80000000L != 0L) v - 0x100000000L else v
                        else -> v
                    }
                }
                ParsedPayload(pc, 2, size, 0, IntArray(0), IntArray(0), width, values)
            }
        }
    }

    private fun parseInsn(
        insns: IntArray,
        pc: Int,
        op: Int,
        info: SmaliOp,
        resolver: SmaliResolver
    ): ParsedInsn {
        val unit0 = insns[pc]
        val b1 = (unit0 ushr 8) and 0xFF
        val u1 = if (insns.size > pc + 1) insns[pc + 1] else 0
        val u2 = if (insns.size > pc + 2) insns[pc + 2] else 0
        val u3 = if (insns.size > pc + 3) insns[pc + 3] else 0
        val u4 = if (insns.size > pc + 4) insns[pc + 4] else 0
        var regs = emptyList<Int>()
        var lit = 0L
        var refText: String? = null
        var protoText: String? = null
        var target: Int? = null
        when (info.fmt) {
            SmaliFmt.F10x -> Unit
            SmaliFmt.F12x -> regs = listOf(b1 and 0x0F, (b1 ushr 4) and 0x0F)
            SmaliFmt.F11n -> {
                regs = listOf(b1 and 0x0F)
                val nibble = (b1 ushr 4) and 0x0F
                lit = if (nibble >= 8) (nibble - 16).toLong() else nibble.toLong()
            }
            SmaliFmt.F11x -> regs = listOf(b1)
            SmaliFmt.F10t -> target = pc + s8(b1)
            SmaliFmt.F20t -> target = pc + s16(u1)
            SmaliFmt.F30t -> target = pc + s32(u1, u2)
            SmaliFmt.F22x -> regs = listOf(b1, u1)
            SmaliFmt.F21t -> {
                regs = listOf(b1)
                target = pc + s16(u1)
            }
            SmaliFmt.F21s -> {
                regs = listOf(b1)
                lit = s16(u1).toLong()
            }
            SmaliFmt.F21h -> {
                regs = listOf(b1)
                lit = (u1.toLong() shl 16)
            }
            SmaliFmt.F21c -> {
                regs = listOf(b1)
                refText = resolveRef(info.ref, u1, resolver)
            }
            SmaliFmt.F23x -> regs = listOf(b1, u1 and 0xFF, (u1 ushr 8) and 0xFF)
            SmaliFmt.F22b -> {
                regs = listOf(b1, u1 and 0xFF)
                lit = s8((u1 ushr 8) and 0xFF).toLong()
            }
            SmaliFmt.F22t -> {
                regs = listOf(b1 and 0x0F, (b1 ushr 4) and 0x0F)
                target = pc + s16(u1)
            }
            SmaliFmt.F22s -> {
                regs = listOf(b1 and 0x0F, (b1 ushr 4) and 0x0F)
                lit = s16(u1).toLong()
            }
            SmaliFmt.F22c -> {
                regs = listOf(b1 and 0x0F, (b1 ushr 4) and 0x0F)
                refText = resolveRef(info.ref, u1, resolver)
            }
            SmaliFmt.F32x -> regs = listOf(u1, u2)
            SmaliFmt.F31i -> {
                regs = listOf(b1)
                lit = s32(u1, u2).toLong()
            }
            SmaliFmt.F31t -> {
                regs = listOf(b1)
                target = pc + s32(u1, u2)
            }
            SmaliFmt.F31c -> {
                regs = listOf(b1)
                refText = resolveRef(info.ref, s32(u1, u2), resolver)
            }
            SmaliFmt.F35c, SmaliFmt.F35mi -> {
                val count = b1 and 0x0F
                val g = (b1 ushr 4) and 0x0F
                val c = u2 and 0x0F
                val d = (u2 ushr 4) and 0x0F
                val e = (u2 ushr 8) and 0x0F
                val f = (u2 ushr 12) and 0x0F
                regs = listOf(c, d, e, f, g).take(count)
                refText = resolveRef(info.ref, u1, resolver)
            }
            SmaliFmt.F3rc, SmaliFmt.F3rmi -> {
                val count = b1
                val first = u2
                regs = (0 until count).map { first + it }
                refText = resolveRef(info.ref, u1, resolver)
            }
            SmaliFmt.F51l -> {
                regs = listOf(b1)
                lit = u1.toLong() or (u2.toLong() shl 16) or
                    (u3.toLong() shl 32) or (u4.toLong() shl 48)
            }
            SmaliFmt.F45cc -> {
                val count = b1 and 0x0F
                val g = (b1 ushr 4) and 0x0F
                val c = u2 and 0x0F
                val d = (u2 ushr 4) and 0x0F
                val e = (u2 ushr 8) and 0x0F
                val f = (u2 ushr 12) and 0x0F
                regs = listOf(c, d, e, f, g).take(count)
                refText = resolveRef(info.ref, u1, resolver)
                protoText = resolver.protoAt(u3)
            }
            SmaliFmt.F4rcc -> {
                val count = b1
                val first = u2
                regs = (0 until count).map { first + it }
                refText = resolveRef(info.ref, u1, resolver)
                protoText = resolver.protoAt(u3)
            }
        }
        return ParsedInsn(pc, op, info, regs, lit, refText, protoText, target, info.fmt.units)
    }

    private fun resolveRef(ref: SmaliRef, index: Int, resolver: SmaliResolver): String {
        return when (ref) {
            SmaliRef.NONE -> ""
            SmaliRef.STRING -> "\"" + escapeSmaliString(resolver.stringAt(index)) + "\""
            SmaliRef.TYPE -> resolver.typeAt(index)
            SmaliRef.FIELD -> resolver.fieldAt(index)
            SmaliRef.METHOD -> resolver.methodAt(index)
            SmaliRef.PROTO -> resolver.protoAt(index)
            SmaliRef.CALL_SITE -> resolver.callSiteAt(index)
            SmaliRef.METHOD_HANDLE -> resolver.methodHandleAt(index)
            SmaliRef.INLINE -> "inline@$index"
        }
    }

    private fun renderInsn(
        insn: ParsedInsn,
        labelAt: Map<Int, List<String>>,
        payloadLabelByAddr: Map<Int, String>,
        payloadRefKind: Map<Int, Int>
    ): String {
        val info = insn.info
        if (info == null) {
            return "# unknown opcode 0x${insn.op.toString(16)}"
        }
        val name = info.name
        val v = { r: Int -> "v$r" }
        return when (info.fmt) {
            SmaliFmt.F10x -> name
            SmaliFmt.F12x -> "$name ${v(insn.regs[0])}, ${v(insn.regs[1])}"
            SmaliFmt.F11n -> "$name ${v(insn.regs[0])}, ${formatLit(insn.lit)}"
            SmaliFmt.F11x -> "$name ${v(insn.regs[0])}"
            SmaliFmt.F10t, SmaliFmt.F20t, SmaliFmt.F30t -> {
                "$name ${labelFor(insn.target!!, labelAt, ":goto_?")}"
            }
            SmaliFmt.F22x -> "$name ${v(insn.regs[0])}, ${v(insn.regs[1])}"
            SmaliFmt.F21t -> "$name ${v(insn.regs[0])}, ${labelFor(insn.target!!, labelAt, ":cond_?")}"
            SmaliFmt.F21s -> "$name ${v(insn.regs[0])}, ${formatLit(insn.lit)}"
            SmaliFmt.F21h -> "$name ${v(insn.regs[0])}, ${formatLit(insn.lit)}"
            SmaliFmt.F21c -> "$name ${v(insn.regs[0])}, ${insn.refText}"
            SmaliFmt.F23x -> "$name ${v(insn.regs[0])}, ${v(insn.regs[1])}, ${v(insn.regs[2])}"
            SmaliFmt.F22b -> "$name ${v(insn.regs[0])}, ${v(insn.regs[1])}, ${formatLit(insn.lit)}"
            SmaliFmt.F22t -> {
                "$name ${v(insn.regs[0])}, ${v(insn.regs[1])}, " +
                    labelFor(insn.target!!, labelAt, ":cond_?")
            }
            SmaliFmt.F22s -> "$name ${v(insn.regs[0])}, ${v(insn.regs[1])}, ${formatLit(insn.lit)}"
            SmaliFmt.F22c -> "$name ${v(insn.regs[0])}, ${v(insn.regs[1])}, ${insn.refText}"
            SmaliFmt.F32x -> "$name ${v(insn.regs[0])}, ${v(insn.regs[1])}"
            SmaliFmt.F31i -> "$name ${v(insn.regs[0])}, ${formatLit(insn.lit)}"
            SmaliFmt.F31t -> {
                val label = payloadLabelByAddr[insn.target!!] ?: ":data_?"
                "$name ${v(insn.regs[0])}, $label"
            }
            SmaliFmt.F31c -> "$name ${v(insn.regs[0])}, ${insn.refText}"
            SmaliFmt.F35c, SmaliFmt.F35mi -> {
                val regsText = insn.regs.joinToString(", ") { v(it) }
                "$name {$regsText}, ${insn.refText}"
            }
            SmaliFmt.F3rc, SmaliFmt.F3rmi -> {
                val regsText = if (insn.regs.isEmpty()) {
                    "{}"
                } else {
                    val first = insn.regs.first()
                    val last = insn.regs.last()
                    if (first == last) "{${v(first)}}" else "{${v(first)} .. ${v(last)}}"
                }
                "$name $regsText, ${insn.refText}"
            }
            SmaliFmt.F51l -> "$name ${v(insn.regs[0])}, ${formatLit(insn.lit)}"
            SmaliFmt.F45cc -> {
                val regsText = insn.regs.joinToString(", ") { v(it) }
                "$name {$regsText}, ${insn.refText}, ${insn.protoText}"
            }
            SmaliFmt.F4rcc -> {
                val regsText = if (insn.regs.isEmpty()) {
                    "{}"
                } else {
                    val first = insn.regs.first()
                    val last = insn.regs.last()
                    if (first == last) "{${v(first)}}" else "{${v(first)} .. ${v(last)}}"
                }
                "$name $regsText, ${insn.refText}, ${insn.protoText}"
            }
        }
    }

    /** Find the label that was placed at [addr], preferring [prefix]. */
    private fun labelFor(addr: Int, labelAt: Map<Int, List<String>>, fallback: String): String {
        val labels = labelAt[addr] ?: return fallback
        return labels.firstOrNull { it.startsWith(":cond") || it.startsWith(":goto") }
            ?: labels.firstOrNull()
            ?: fallback
    }

    private fun renderPayload(
        payload: ParsedPayload,
        switchPc: Int?,
        labelAt: Map<Int, List<String>>
    ): List<String> {
        val lines = ArrayList<String>()
        // Payload targets are relative to the switch instruction.
        val base = switchPc ?: payload.pc
        fun targetLabel(offset: Int, prefix: String): String {
            val addr = base + offset
            val labels = labelAt[addr]
            return labels?.firstOrNull { it.startsWith(prefix) }
                ?: ":${prefix}_?"
        }
        when (payload.kind) {
            0 -> {
                lines.add(".packed-switch ${formatLit(payload.firstKey.toLong())}")
                for (i in 0 until payload.size) {
                    lines.add("    " + targetLabel(payload.targets[i], ":pswitch"))
                }
                lines.add(".end packed-switch")
            }
            1 -> {
                lines.add(".sparse-switch")
                for (i in 0 until payload.size) {
                    lines.add(
                        "    ${formatLit(payload.keys[i].toLong())} -> " +
                            targetLabel(payload.targets[i], ":sswitch")
                    )
                }
                lines.add(".end sparse-switch")
            }
            else -> {
                lines.add(".array-data ${payload.elemWidth}")
                for (value in payload.values) {
                    val suffix = when (payload.elemWidth) {
                        1 -> "t"
                        2 -> "s"
                        8 -> "L"
                        else -> ""
                    }
                    lines.add("    ${formatLit(value)}$suffix")
                }
                lines.add(".end array-data")
            }
        }
        return lines
    }
}
