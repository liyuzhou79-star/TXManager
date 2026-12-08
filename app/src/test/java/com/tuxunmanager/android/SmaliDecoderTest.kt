package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.File
import java.util.zip.ZipFile
import org.junit.Assume.assumeTrue

private class FakeResolver : SmaliResolver {
    override fun stringAt(index: Int): String = when (index) {
        0 -> "hi"
        1 -> "a\"b\nc\\d"
        else -> "s$index"
    }
    override fun typeAt(index: Int): String = when (index) {
        0 -> "Ljava/lang/String;"
        else -> "LI;"
    }
    override fun fieldAt(index: Int): String = "Lcom/Foo;->bar:I"
    override fun methodAt(index: Int): String = "Ljava/lang/String;->length()I"
    override fun protoAt(index: Int): String = "(I)Ljava/lang/String;"
    override fun callSiteAt(index: Int): String =
        "{invoke-static Ljava/lang/String;->length()I, \"run\", ()V}"
    override fun methodHandleAt(index: Int): String =
        "invoke-static Ljava/lang/String;->length()I"
}

class SmaliDecoderTest {

    private val resolver = FakeResolver()

    private fun decode(
        registers: Int,
        insns: IntArray,
        tries: List<SmaliTry> = emptyList(),
        lineByPc: Map<Int, Int> = emptyMap()
    ): SmaliDecodeResult = SmaliDecoder.decode(registers, insns, tries, resolver, lineByPc)

    @Test
    fun `move const and return decode`() {
        val result = decode(2, intArrayOf(0x2101, 0x1212, 0x020f))
        assertEquals(
            listOf(
                ".registers 2",
                "    move v1, v2",
                "    const/4 v2, 0x1",
                "    return v2"
            ),
            result.lines
        )
        assertEquals(3, result.instructionCount)
        assertEquals(0, result.unknownCount)
    }

    @Test
    fun `jump prefers the instruction line over a label at the same pc`() {
        // v0.1.48: a try starting at pc 0 puts a :try_start_0 label
        // line at pc 0 next to the first instruction line (also
        // pc 0). A reference jump must land on the instruction,
        // not the label (caught by E2E48 on ArscFile.<init> pc 441).
        val result = decode(
            1,
            intArrayOf(0x000e),
            tries = listOf(SmaliTry(0, 1, listOf(SmaliCatch(null, 1))))
        )
        val labelLine = result.lines.indexOfFirst { it == ":try_start_0" }
        assertTrue(labelLine >= 0)
        val instrLine = result.lines.indexOfFirst { it == "    return-void" }
        assertTrue(instrLine >= 0)
        assertEquals(0, result.pcByLine[labelLine])
        assertEquals(0, result.pcByLine[instrLine])
        assertEquals(instrLine, smaliLineForPc(result, 0))
        assertEquals(-1, smaliLineForPc(result, 99))
        assertEquals(-1, smaliLineForPc(result, -1))
    }

    @Test
    fun `check-cast and const-class are not swapped`() {
        // v0.1.48: the opcode table had 0x1c/0x1f backwards, so
        // every check-cast rendered as const-class and vice versa
        // (caught by E2E48 against the real dex).
        val result = decode(
            1,
            intArrayOf(0x001c, 0, 0x001f, 0, 0x000e)
        )
        assertEquals(
            listOf(
                ".registers 1",
                "    check-cast v0, Ljava/lang/String;",
                "    const-class v0, Ljava/lang/String;",
                "    return-void"
            ),
            result.lines
        )
    }

    @Test
    fun `return void and negative const-4`() {
        val result = decode(1, intArrayOf(0xf312, 0x000e))
        assertEquals(
            listOf(".registers 1", "    const/4 v3, -0x1", "    return-void"),
            result.lines
        )
    }

    @Test
    fun `invoke-virtual renders method reference and register list`() {
        val result = decode(2, intArrayOf(0x026e, 0, 0x0010))
        assertEquals(
            listOf(
                ".registers 2",
                "    invoke-virtual {v0, v1}, Ljava/lang/String;->length()I"
            ),
            result.lines
        )
    }

    @Test
    fun `invoke-static range renders a register range`() {
        val result = decode(3, intArrayOf(0x0377, 0, 0x0000))
        assertEquals(
            listOf(
                ".registers 3",
                "    invoke-static/range {v0 .. v2}, Ljava/lang/String;->length()I"
            ),
            result.lines
        )
    }

    @Test
    fun `iget and sget render field references`() {
        val result = decode(
            4,
            intArrayOf(0x2352, 0, 0x0160, 0)
        )
        assertEquals(
            listOf(
                ".registers 4",
                "    iget v3, v2, Lcom/Foo;->bar:I",
                "    sget v1, Lcom/Foo;->bar:I"
            ),
            result.lines
        )
    }

    @Test
    fun `const-string escapes quotes newlines and backslashes`() {
        val result = decode(1, intArrayOf(0x001a, 1))
        assertEquals(
            listOf(".registers 1", "    const-string v0, \"a\\\"b\\nc\\\\d\""),
            result.lines
        )
    }

    @Test
    fun `if-eq and goto get labels`() {
        val result = decode(
            1,
            intArrayOf(0x1032, 4, 0x0012, 0x0228, 0x1212, 0x000e)
        )
        assertEquals(
            listOf(
                ".registers 1",
                "    if-eq v0, v1, :cond_0",
                "    const/4 v0, 0x0",
                "    goto :goto_0",
                ":cond_0",
                "    const/4 v2, 0x1",
                ":goto_0",
                "    return-void"
            ),
            result.lines
        )
    }

    @Test
    fun `packed-switch decodes the payload block`() {
        val result = decode(
            1,
            intArrayOf(
                0x002b, 6, 0, // packed-switch v0, payload at 6
                0x000e, // return-void
                0x1212, // const/4 v0, 0x1
                0x000e, // return-void
                0x0100, 1, 0, 0, 4, 0 // payload: size 1, first key 0, target +4
            )
        )
        assertEquals(
            listOf(
                ".registers 1",
                "    packed-switch v0, :pswitch_data_0",
                "    return-void",
                ":pswitch_0",
                "    const/4 v2, 0x1",
                "    return-void",
                ":pswitch_data_0",
                ".packed-switch 0x0",
                "    :pswitch_0",
                ".end packed-switch"
            ),
            result.lines
        )
    }

    @Test
    fun `sparse-switch decodes keys and targets`() {
        val result = decode(
            1,
            intArrayOf(
                0x002c, 6, 0, // sparse-switch v0, payload at 6
                0x000e,
                0x1212,
                0x000e,
                0x0200, 1, 7, 0, 4, 0 // payload: size 1, key 7, target +4
            )
        )
        assertEquals(
            listOf(
                ".registers 1",
                "    sparse-switch v0, :sswitch_data_0",
                "    return-void",
                ":sswitch_0",
                "    const/4 v2, 0x1",
                "    return-void",
                ":sswitch_data_0",
                ".sparse-switch",
                "    0x7 -> :sswitch_0",
                ".end sparse-switch"
            ),
            result.lines
        )
    }

    @Test
    fun `fill-array-data decodes byte values`() {
        val result = decode(
            1,
            intArrayOf(
                0x0026, 3, 0, // fill-array-data v0, payload at 3
                0x0300, 1, 3, 0, 0x0201, 0x00ff
            )
        )
        assertEquals(
            listOf(
                ".registers 1",
                "    fill-array-data v0, :array_0",
                ":array_0",
                ".array-data 1",
                "    0x1t",
                "    0x2t",
                "    -0x1t",
                ".end array-data"
            ),
            result.lines
        )
    }

    @Test
    fun `wide registers and const-wide decode`() {
        val result = decode(
            14,
            intArrayOf(
                0x0003, 300, 400, // move/16 v300, v400
                0x0d18, 0x7788, 0x5566, 0x3344, 0x1122 // const-wide v13, 0x1122334455667788
            )
        )
        assertEquals(
            listOf(
                ".registers 14",
                "    move/16 v300, v400",
                "    const-wide v13, 0x1122334455667788"
            ),
            result.lines
        )
    }

    @Test
    fun `lit16 lit8 and 2addr decode`() {
        val result = decode(
            14,
            intArrayOf(
                0xddd0, 0x0400, // and-int/lit16 v13, v13, 0x400
                0x03d8, 0x0103, // add-int/lit8 v3, v3, 0x1
                0x21b0 // add-int/2addr v1, v2
            )
        )
        assertEquals(
            listOf(
                ".registers 14",
                "    add-int/lit16 v13, v13, 0x400",
                "    add-int/lit8 v3, v3, 0x1",
                "    add-int/2addr v1, v2"
            ),
            result.lines
        )
    }

    @Test
    fun `try catch renders try labels and catch directives`() {
        val result = decode(
            1,
            intArrayOf(0x000e),
            listOf(SmaliTry(0, 1, listOf(SmaliCatch("Ljava/lang/Exception;", 0))))
        )
        assertEquals(
            listOf(
                ".registers 1",
                ":try_start_0",
                ":handler_0",
                "    return-void",
                ":try_end_0",
                ".catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :handler_0"
            ),
            result.lines
        )
    }

    @Test
    fun `catch-all renders catch-all`() {
        val result = decode(
            1,
            intArrayOf(0x000e),
            listOf(SmaliTry(0, 1, listOf(SmaliCatch(null, 0))))
        )
        assertTrue(
            result.lines.contains(
                ".catch-all {:try_start_0 .. :try_end_0} :handler_0"
            )
        )
    }

    @Test
    fun `unknown opcode renders a comment and decoding continues`() {
        // v0.1.97: 0xf0 is genuinely unused (the real
        // invoke-polymorphic is 0xfa); 0xff used to be the
        // unknown-opcode stand-in here and is const-method-type now.
        val result = decode(1, intArrayOf(0x00f0, 0x000e))
        assertEquals(
            listOf(
                ".registers 1",
                "    # unknown opcode 0xf0",
                "    return-void"
            ),
            result.lines
        )
        assertEquals(1, result.unknownCount)
        assertEquals(2, result.instructionCount)
    }

    @Test
    fun `truncated instruction throws`() {
        assertThrows(DexParseException::class.java) {
            decode(2, intArrayOf(0x026e))
        }
    }

    @Test
    fun `truncated payload throws`() {
        assertThrows(DexParseException::class.java) {
            decode(1, intArrayOf(0x002b, 6, 0, 0x000e, 0x0100, 1))
        }
    }

    @Test
    fun `invoke-polymorphic renders method and proto`() {
        val result = decode(
            2,
            intArrayOf(0x02fa, 0, 0x0010, 0)
        )
        assertEquals(
            listOf(
                ".registers 2",
                "    invoke-polymorphic {v0, v1}, Ljava/lang/String;->length()I, (I)Ljava/lang/String;"
            ),
            result.lines
        )
    }

    @Test
    fun `invoke-polymorphic-range renders method and proto`() {
        val result = decode(
            2,
            intArrayOf(0x02fb, 0, 0, 0)
        )
        assertEquals(
            listOf(
                ".registers 2",
                "    invoke-polymorphic/range {v0 .. v1}, Ljava/lang/String;->length()I, (I)Ljava/lang/String;"
            ),
            result.lines
        )
    }

    @Test
    fun `invoke-custom renders the expanded call site`() {
        val result = decode(1, intArrayOf(0x01fc, 0, 0x0000))
        assertEquals(
            listOf(
                ".registers 1",
                "    invoke-custom {v0}, " +
                    "{invoke-static Ljava/lang/String;->length()I, \"run\", ()V}"
            ),
            result.lines
        )
    }

    @Test
    fun `invoke-custom-range renders the expanded call site`() {
        val result = decode(1, intArrayOf(0x01fd, 0, 0))
        assertEquals(
            listOf(
                ".registers 1",
                "    invoke-custom/range {v0}, " +
                    "{invoke-static Ljava/lang/String;->length()I, \"run\", ()V}"
            ),
            result.lines
        )
    }

    @Test
    fun `const-method-handle renders the expanded handle`() {
        val result = decode(1, intArrayOf(0x00fe, 0))
        assertEquals(
            listOf(
                ".registers 1",
                "    const-method-handle v0, invoke-static Ljava/lang/String;->length()I"
            ),
            result.lines
        )
    }

    @Test
    fun `const-method-type renders the proto`() {
        val result = decode(1, intArrayOf(0x00ff, 0))
        assertEquals(
            listOf(
                ".registers 1",
                "    const-method-type v0, (I)Ljava/lang/String;"
            ),
            result.lines
        )
    }

    @Test
    fun `fill-array-data with a negative size throws`() {
        assertThrows(DexParseException::class.java) {
            decode(1, intArrayOf(0x0300, 1, 0xFFFF, 0xFFFF))
        }
    }

    @Test
    fun `fill-array-data with a huge size throws instead of allocating`() {
        // 0x40000000 elements of 8 bytes would overflow Int math
        // and try an 8 GiB array; the parser must refuse it.
        assertThrows(DexParseException::class.java) {
            decode(1, intArrayOf(0x0300, 8, 0x0000, 0x4000))
        }
    }

    @Test
    fun `const-wide Long MIN_VALUE renders`() {
        val result = decode(1, intArrayOf(0x0018, 0, 0, 0, 0x8000))
        assertTrue(
            result.lines.any { it.contains("-0x8000000000000000") }
        )
        assertTrue(
            result.lines.none { it.contains("-0x-8000000000000000") }
        )
    }

    @Test
    fun `line directives appear when the source line changes`() {
        val result = decode(
            1,
            intArrayOf(0x000e, 0x000e, 0x000e),
            lineByPc = mapOf(0 to 10, 1 to 10, 2 to 12)
        )
        assertEquals(
            listOf(
                ".registers 1",
                ".line 10",
                "    return-void",
                "    return-void",
                ".line 12",
                "    return-void"
            ),
            result.lines
        )
    }

    @Test
    fun `no line directives without debug info`() {
        val result = decode(1, intArrayOf(0x000e, 0x000e))
        assertTrue(result.lines.none { it.startsWith(".line ") })
    }

    @Test
    fun `line directives are skipped for instructions before the first position`() {
        val result = decode(
            1,
            intArrayOf(0x000e, 0x000e),
            lineByPc = mapOf(1 to 7)
        )
        assertEquals(
            listOf(
                ".registers 1",
                "    return-void",
                ".line 7",
                "    return-void"
            ),
            result.lines
        )
    }

    // ---- real dex regression (local only, skipped in CI) ----

    @get:Rule
    val temp = TemporaryFolder()

    /** Same self-APK lookup as the other real-table regression tests. */
    private fun findSelfApk(): File? {
        val prop = System.getProperty("txmanager.selfApk", "")
        if (prop.isNotEmpty()) {
            val f = File(prop)
            if (f.isFile) return f
        }
        val dirs = listOf(
            File("../../release-staging"),
            File("../../../release-staging"),
            File(
                (System.getenv("HOME") ?: System.getProperty("user.home")) +
                    "/workspace/manager-project/release-staging"
            )
        )
        val apks = dirs.filter { it.isDirectory }
            .flatMap { dir -> dir.listFiles()?.toList().orEmpty() }
            .filter { it.isFile && it.name.startsWith("TXManager-v") && it.name.endsWith(".apk") }
        if (apks.isEmpty()) return null
        fun versionKey(name: String): String {
            val v = name.removePrefix("TXManager-v").removeSuffix(".apk")
            return v.split(".", "-")
                .joinToString(".") { (it.toIntOrNull() ?: 0).toString().padStart(6, '0') }
        }
        return apks.maxByOrNull { versionKey(it.name) }
    }

    @Test
    fun `whole self dex decodes with no unknown opcodes`() {
        val apk = findSelfApk()
        assumeTrue("self APK not present (local-only regression test)", apk != null)
        val dexFile = temp.newFile("classes.dex")
        ZipFile(apk).use { zip ->
            val entry = zip.getEntry("classes.dex")
            assertTrue("APK has no classes.dex", entry != null)
            zip.getInputStream(entry).use { input ->
                dexFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        DexFile.open(dexFile).use { dex ->
            var methods = 0
            var instructions = 0
            var unknowns = 0
            var hasInvoke = false
            var hasBranch = false
            var methodsWithLines = 0
            var lineDirectives = 0
            for (descriptor in dex.classDescriptors()) {
                for (entry in dex.methodsWithCode(descriptor)) {
                    if (entry.codeOff == 0L) continue
                    methods++
                    val code = dex.readCode(entry.codeOff)
                    if (code.lineByPc.isNotEmpty()) methodsWithLines++
                    val decoded = SmaliDecoder.decode(
                        code.registers, code.insns, code.tries, dex, code.lineByPc
                    )
                    instructions += decoded.instructionCount
                    unknowns += decoded.unknownCount
                    lineDirectives += decoded.lines.count { it.startsWith(".line ") }
                    // A wrong instruction width anywhere would either
                    // throw (truncated stream) or desync into unknown
                    // opcodes, so a clean full-dex walk is the check.
                    // Match the comment at the start of a line: the
                    // literal string "# unknown opcode 0x" also shows
                    // up as a const-string inside renderInsn itself.
                    assertTrue(
                        "unknown-opcode line in ${entry.sig.render()}",
                        decoded.lines.none {
                            it.trimStart().startsWith("# unknown opcode")
                        }
                    )
                    // Call sites and method handles must come out
                    // expanded now, never as a bare index. Only the
                    // two instructions that can carry them are
                    // checked: the literal strings "call_site@" and
                    // "method_handle@" also show up as const-string
                    // operands inside resolveRef itself (v0.1.17).
                    assertTrue(
                        "unexpanded call_site in ${entry.sig.render()}",
                        decoded.lines.none {
                            val t = it.trimStart()
                            t.startsWith("invoke-custom") && t.contains("call_site@")
                        }
                    )
                    assertTrue(
                        "unexpanded method_handle in ${entry.sig.render()}",
                        decoded.lines.none {
                            val t = it.trimStart()
                            t.startsWith("const-method-handle") &&
                                t.contains("method_handle@")
                        }
                    )
                    if (decoded.lines.any { it.contains("invoke-") }) hasInvoke = true
                    if (decoded.lines.any { it.contains(":cond_") }) hasBranch = true
                }
            }
            assertTrue("no methods with code found", methods > 100)
            assertTrue("no instructions decoded", instructions > 1000)
            assertEquals("unknown opcodes in self dex", 0, unknowns)
            assertTrue("no invoke found in self dex", hasInvoke)
            assertTrue("no branch found in self dex", hasBranch)
            assertTrue("no method has debug line info", methodsWithLines > 0)
            assertTrue("no .line directives emitted", lineDirectives > 0)
        }
    }
}
