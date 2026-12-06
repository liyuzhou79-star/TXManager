package com.tuxunmanager.android

import java.io.File
import java.util.zip.ZipFile
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

// v0.1.48: reference lookup ("who uses it"). Synthetic dex files
// exercise every group (code / types / annotations / handles);
// the real-dex tests only assert build-independent invariants
// (exact counts live in the E2E48 script, like E2E47).
class DexRefsTest {

    @get:Rule
    val temp = TemporaryFolder()

    private fun writeDex(bytes: ByteArray, name: String = "test.dex"): File {
        val file = File(temp.root, name)
        file.writeBytes(bytes)
        return file
    }

    private fun findMethod(dex: DexFile, sig: String): Int =
        (0 until dex.methodCount).firstOrNull { dex.methodAt(it) == sig }
            ?: throw AssertionError("method not found: $sig")

    private fun findField(dex: DexFile, sig: String): Int =
        (0 until dex.fieldCount).firstOrNull { dex.fieldAt(it) == sig }
            ?: throw AssertionError("field not found: $sig")

    private fun findString(dex: DexFile, value: String): Int =
        (0 until dex.stringCount).firstOrNull { dex.stringAt(it) == value }
            ?: throw AssertionError("string not found: $value")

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
            .flatMap { it.listFiles { f -> f.name.endsWith(".apk") }?.toList() ?: emptyList() }
            .sortedByDescending { it.lastModified() }
        return apks.firstOrNull()
    }

    // LA; is the target class: two methods (foo is called, unused
    // is not), one field (x is read and written). LB; uses all of
    // them.
    private fun twoClassDex(): ByteArray = buildDex(
        listOf(
            TestClass(
                "LA;",
                methods = listOf(
                    TestMethod("foo", "V"),
                    TestMethod("unused", "V")
                ),
                fields = listOf(TestField("x", "I"))
            ),
            TestClass(
                "LB;",
                methods = listOf(
                    TestMethod(
                        "call", "V",
                        codeTemplate = listOf(
                            InvokeUnit("LA;", "foo", "V"),
                            InvokeUnit("LA;", "foo", "V", isRange = true)
                        )
                    ),
                    TestMethod(
                        "touch", "V",
                        codeTemplate = listOf(
                            FieldAccessUnit("LA;", "x"),
                            FieldAccessUnit("LA;", "x", isWrite = true)
                        )
                    ),
                    TestMethod(
                        "bar", "V",
                        codeInsns = intArrayOf(0x0e00),
                        annotations = listOf(
                            TestAnnotation(
                                "LAnno;",
                                members = listOf(
                                    "v" to TestMethodRef("LA;", "foo", "V")
                                )
                            )
                        )
                    )
                )
            )
        )
    )

    @Test
    fun `method called twice lists two code refs with ordinals`() {
        val file = writeDex(twoClassDex())
        val foo = DexFile.open(file).use { findMethod(it, "LA;->foo()V") }
        val refs = dexFindMethodRefs(file, foo)
        // 2 code calls + 1 annotation (bar's @LAnno).
        assertEquals(3, refs.size)
        val code = refs.filter { it.kind == DexRefKind.CODE_CALL }
        assertEquals(2, code.size)
        assertEquals("LB;", code[0].ownerClass)
        assertEquals("LB;", code[1].ownerClass)
        assertEquals("invoke-virtual", code[0].opName)
        assertEquals("invoke-virtual/range", code[1].opName)
        // First invoke at pc 0 (3 units), second at pc 3.
        assertEquals(0, code[0].pc)
        assertEquals(3, code[1].pc)
        assertEquals(1, code[0].ordinal)
        assertEquals(2, code[1].ordinal)
        assertTrue(code[0].codeOff != 0L)
        assertEquals(code[0].ownerMethod, code[1].ownerMethod)
    }

    @Test
    fun `field read and write are told apart`() {
        val file = writeDex(twoClassDex())
        val x = DexFile.open(file).use { findField(it, "LA;->x:I") }
        val refs = dexFindFieldRefs(file, x)
        assertEquals(2, refs.size)
        val read = refs.first { it.kind == DexRefKind.CODE_FIELD_READ }
        val write = refs.first { it.kind == DexRefKind.CODE_FIELD_WRITE }
        assertEquals("iget", read.opName)
        assertEquals("iput", write.opName)
        assertEquals(0, read.pc)
        assertEquals(2, write.pc)
        assertEquals(1, read.ordinal)
        assertEquals(2, write.ordinal)
    }

    @Test
    fun `method named only in an annotation lists an annotation ref`() {
        val file = writeDex(twoClassDex())
        val foo = DexFile.open(file).use { findMethod(it, "LA;->foo()V") }
        val bar = DexFile.open(file).use { findMethod(it, "LB;->bar()V") }
        val refs = dexFindMethodRefs(file, foo)
        val ann = refs.filter { it.kind == DexRefKind.ANNOTATION }
        assertEquals(1, ann.size)
        assertEquals("LB;", ann[0].ownerClass)
        assertEquals(bar, ann[0].ownerMethod)
        assertEquals("LAnno;", ann[0].detail)
        assertEquals(-1, ann[0].pc)
        // bar has code, so the row can jump to its smali.
        assertTrue(ann[0].codeOff != 0L)
    }

    @Test
    fun `method named only by a handle lists a handle ref`() {
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "LA;",
                methods = listOf(
                    TestMethod(
                        "m", "V",
                        codeInsns = intArrayOf(0x0e00)
                    )
                )
            )
        )
        // LA;->m is the first method built: global index 0.
        builder.addMethodHandle(4, 0)
        val file = writeDex(builder.build())
        val refs = dexFindMethodRefs(file, 0)
        assertEquals(1, refs.size)
        assertEquals(DexRefKind.HANDLE, refs[0].kind)
        assertEquals("invoke-static #0", refs[0].detail)
        assertEquals("", refs[0].ownerClass)
        assertEquals(-1, refs[0].ownerMethod)
        assertEquals(-1, refs[0].pc)
    }

    @Test
    fun `field named only in annotations lists annotation refs`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        fields = listOf(
                            TestField(
                                "x", "I",
                                annotations = listOf(
                                    TestAnnotation(
                                        "LAnno;",
                                        members = listOf(
                                            "v" to TestFieldRef("LA;", "x")
                                        )
                                    )
                                )
                            ),
                            TestField(
                                "y", "I",
                                annotations = listOf(
                                    TestAnnotation(
                                        "LAnno2;",
                                        members = listOf(
                                            "e" to TestEnumField(1)
                                        )
                                    )
                                )
                            )
                        )
                    )
                )
            )
        )
        val x = DexFile.open(file).use { findField(it, "LA;->x:I") }
        val y = DexFile.open(file).use { findField(it, "LA;->y:I") }
        // VALUE_FIELD (0x19) on x…
        val refsX = dexFindFieldRefs(file, x)
        assertEquals(1, refsX.size)
        assertEquals(DexRefKind.ANNOTATION, refsX[0].kind)
        assertEquals("LAnno;", refsX[0].detail)
        assertEquals("LA;", refsX[0].ownerClass)
        // …and VALUE_ENUM (0x1b) on y (field index 1).
        val refsY = dexFindFieldRefs(file, y)
        assertEquals(1, refsY.size)
        assertEquals(DexRefKind.ANNOTATION, refsY[0].kind)
        assertEquals("LAnno2;", refsY[0].detail)
    }

    @Test
    fun `class refs list declarations and code but not own members`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        methods = listOf(
                            TestMethod("foo", "V"),
                            TestMethod("unused", "V")
                        ),
                        fields = listOf(TestField("x", "I"))
                    ),
                    TestClass(
                        "LB;",
                        superDescriptor = "LA;",
                        methods = listOf(
                            TestMethod(
                                "take", "V",
                                params = listOf("LA;"),
                                codeTemplate = listOf(
                                    ConstClassUnit("LA;"),
                                    FilledNewArrayRangeUnit("LA;")
                                )
                            ),
                            TestMethod(
                                "fill", "V",
                                codeTemplate = listOf(
                                    // fill-array-data (0x26, 31t) with
                                    // a deliberately out-of-range
                                    // offset low word (0xFFFF): its
                                    // pc+1 is a branch offset, never
                                    // a type index. The old code read
                                    // it as one and threw "code type
                                    // index out of range" here; the
                                    // fixed finder/counter never read
                                    // it, so this method adds no row.
                                    // The payload itself sits right
                                    // after the instruction so the
                                    // linear scan can skip it.
                                    RawUnit(0x0026),
                                    RawUnit(0xFFFF),
                                    RawUnit(0x0000),
                                    RawUnit(0x0300),
                                    RawUnit(1),
                                    RawUnit(1),
                                    RawUnit(0),
                                    RawUnit(0x0001),
                                    RawUnit(0x000e)
                                )
                            )
                        ),
                        fields = listOf(TestField("f", "LA;"))
                    ),
                    TestClass(
                        "LC;",
                        classAnnotations = listOf(TestAnnotation("LA;"))
                    )
                )
            )
        )
        val refs = dexFindClassRefs(file, "LA;")
        // superclass + field type + proto param + const-class +
        // filled-new-array/range + annotation type = 6. LA's own
        // 1 field + 2 methods are not references and must not
        // appear; neither does the fill-array-data in "fill"
        // (0x26 has no type operand).
        assertEquals(6, refs.size)
        val kinds = refs.map { it.kind }.toSet()
        assertEquals(
            setOf(
                DexRefKind.TYPE_DECL,
                DexRefKind.CODE_TYPE,
                DexRefKind.ANNOTATION
            ),
            kinds
        )
        val decls = refs.filter { it.kind == DexRefKind.TYPE_DECL }
        assertEquals(3, decls.size)
        assertEquals(
            setOf("superclass", "field-type", "proto-param"),
            decls.map { it.detail.split(" ").first() }.toSet()
        )
        assertTrue(refs.any { it.kind == DexRefKind.CODE_TYPE && it.opName == "const-class" })
        assertTrue(refs.any { it.kind == DexRefKind.CODE_TYPE && it.opName == "filled-new-array/range" })
        assertTrue(refs.none { it.opName == "fill-array-data" })
        assertTrue(refs.any { it.kind == DexRefKind.ANNOTATION && it.ownerClass == "LC;" })
        assertTrue(refs.none { it.ownerClass == "LA;" })
        // The delete counter is conservative: it also counts LA's
        // own 1 field + 2 method declarations as type sites.
        assertEquals(6 + 3, dexCountClassRefs(file, "LA;"))
    }

    @Test
    fun `instance-of and new-array list as code type refs`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        methods = listOf(TestMethod("foo", "V"))
                    ),
                    TestClass(
                        "LB;",
                        methods = listOf(
                            TestMethod(
                                "check", "V",
                                codeTemplate = listOf(
                                    // instance-of (0x20, 22c) at pc 0,
                                    // new-array (0x23, 22c) at pc 2:
                                    // both two units, type index at pc+1.
                                    InstanceOfUnit("LA;"),
                                    NewArrayUnit("[LA;")
                                )
                            )
                        )
                    )
                )
            )
        )
        val refs = dexFindClassRefs(file, "LA;")
        assertEquals(1, refs.size)
        assertEquals(DexRefKind.CODE_TYPE, refs[0].kind)
        assertEquals("instance-of", refs[0].opName)
        assertEquals("LB;", refs[0].ownerClass)
        assertEquals(0, refs[0].pc)
        assertEquals(1, refs[0].ordinal)
        val arrayRefs = dexFindClassRefs(file, "[LA;")
        assertEquals(1, arrayRefs.size)
        assertEquals(DexRefKind.CODE_TYPE, arrayRefs[0].kind)
        assertEquals("new-array", arrayRefs[0].opName)
        assertEquals(2, arrayRefs[0].pc)
        assertEquals(2, arrayRefs[0].ordinal)
    }

    // v0.1.50: string references (who loads it with
    // const-string / const-string/jumbo).
    @Test
    fun `const-string and const-string jumbo list as code string refs`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        methods = listOf(TestMethod("foo", "V"))
                    ),
                    TestClass(
                        "LB;",
                        methods = listOf(
                            TestMethod(
                                "load", "V",
                                codeTemplate = listOf(
                                    // const-string (0x1a, 21c) at pc 0,
                                    // const-string/jumbo (0x1b, 31c) at
                                    // pc 2: the string index sits at
                                    // pc+1 (jumbo spans pc+1 and pc+2).
                                    ConstStrUnit("hello"),
                                    ConstStrJumboUnit("hello")
                                )
                            )
                        )
                    )
                )
            )
        )
        val idx = DexFile.open(file).use { findString(it, "hello") }
        val refs = dexFindStringRefs(file, idx)
        assertEquals(2, refs.size)
        assertEquals(DexRefKind.CODE_STRING, refs[0].kind)
        assertEquals("const-string", refs[0].opName)
        assertEquals("LB;", refs[0].ownerClass)
        assertEquals(0, refs[0].pc)
        assertEquals(1, refs[0].ordinal)
        assertEquals(DexRefKind.CODE_STRING, refs[1].kind)
        assertEquals("const-string/jumbo", refs[1].opName)
        assertEquals(2, refs[1].pc)
        assertEquals(2, refs[1].ordinal)
        // A string that only exists as a type descriptor is never
        // loaded by const-string: the empty list is the "no one
        // uses it" case.
        val descIdx = DexFile.open(file).use { findString(it, "LA;") }
        assertEquals(emptyList<DexRef>(), dexFindStringRefs(file, descIdx))
    }

    @Test
    fun `const-string jumbo reads the full 32-bit index`() {
        // Raw 0x1b whose low half is a real string index and whose
        // high half is not zero: the full index is 0x10001, out of
        // range for this tiny dex. Code that only read the low half
        // would happily match that real string instead of throwing.
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        methods = listOf(TestMethod("foo", "V"))
                    ),
                    TestClass(
                        "LB;",
                        methods = listOf(
                            TestMethod(
                                "load", "V",
                                codeTemplate = listOf(
                                    RawUnit(0x1b), RawUnit(1), RawUnit(1)
                                )
                            )
                        )
                    )
                )
            )
        )
        val idx = DexFile.open(file).use { findString(it, "LA;") }
        assertThrows(DexEditException::class.java) {
            dexFindStringRefs(file, idx)
        }
    }

    @Test
    fun `out-of-range const-string index throws instead of misreading`() {
        // Raw 0x1a with index 0xFFFF: far past this tiny dex's
        // string pool. The scan must throw, not silently match some
        // other string or walk off the end.
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        methods = listOf(TestMethod("foo", "V"))
                    ),
                    TestClass(
                        "LB;",
                        methods = listOf(
                            TestMethod(
                                "load", "V",
                                codeTemplate = listOf(
                                    RawUnit(0x1a), RawUnit(0xFFFF)
                                )
                            )
                        )
                    )
                )
            )
        )
        val idx = DexFile.open(file).use { findString(it, "LA;") }
        assertThrows(DexEditException::class.java) {
            dexFindStringRefs(file, idx)
        }
        // The public entry also refuses a bad target index before
        // it even opens the file.
        assertThrows(DexEditException::class.java) {
            dexFindStringRefs(file, 0xFFFF)
        }
    }

    @Test
    fun `annotation VALUE_STRING lists one row per element with the outer annotation type`() {
        // v0.1.51: the same string as a VALUE_STRING member on a
        // class, a field, a method and a method parameter.
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        classAnnotations = listOf(
                            TestAnnotation(
                                "LAnno;",
                                members = listOf("v" to TestStr("hello"))
                            )
                        ),
                        fields = listOf(
                            TestField(
                                "x", "I",
                                annotations = listOf(
                                    TestAnnotation(
                                        "LAnno;",
                                        members = listOf("v" to TestStr("hello"))
                                    )
                                )
                            )
                        ),
                        methods = listOf(
                            TestMethod(
                                "foo", "V",
                                params = listOf("I"),
                                codeInsns = intArrayOf(0x0e00),
                                annotations = listOf(
                                    TestAnnotation(
                                        "LAnno;",
                                        members = listOf("v" to TestStr("hello"))
                                    )
                                ),
                                paramAnnotations = listOf(
                                    listOf(
                                        TestAnnotation(
                                            "LAnno;",
                                            members = listOf("v" to TestStr("hello"))
                                        )
                                    )
                                )
                            )
                        )
                    )
                )
            )
        )
        val idx = DexFile.open(file).use { findString(it, "hello") }
        val foo = DexFile.open(file).use { findMethod(it, "LA;->foo(I)V") }
        val refs = dexFindStringRefs(file, idx)
        val ann = refs.filter { it.kind == DexRefKind.ANNOTATION }
        assertEquals(4, ann.size)
        assertTrue(ann.all { it.detail == "LAnno;" })
        assertTrue(ann.all { it.pc == -1 && it.ordinal == -1 })
        // Class and field annotations: no method, no code.
        val noMethod = ann.filter { it.ownerMethod == -1 }
        assertEquals(2, noMethod.size)
        assertTrue(noMethod.all { it.codeOff == 0L })
        // Method and parameter annotations: jumpable to foo.
        val onMethod = ann.filter { it.ownerMethod == foo }
        assertEquals(2, onMethod.size)
        assertTrue(onMethod.all { it.codeOff != 0L })
    }

    @Test
    fun `field annotation rows carry the field index, others carry -1`() {
        // v0.1.52: the dex viewer needs the field to expand, so a
        // field annotation row records its field_ids index; a
        // class annotation row and a static-values row record -1.
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        classAnnotations = listOf(
                            TestAnnotation(
                                "LAnno;",
                                members = listOf("v" to TestStr("hello"))
                            )
                        ),
                        fields = listOf(
                            TestField(
                                "x", "I",
                                annotations = listOf(
                                    TestAnnotation(
                                        "LAnno;",
                                        members = listOf("v" to TestStr("hello"))
                                    )
                                )
                            )
                        ),
                        staticValues = listOf(TestStr("hello"))
                    )
                )
            )
        )
        val xIdx = DexFile.open(file).use { findField(it, "LA;->x:I") }
        val idx = DexFile.open(file).use { findString(it, "hello") }
        val refs = dexFindStringRefs(file, idx)
        val ann = refs.filter { it.kind == DexRefKind.ANNOTATION }
        assertEquals(3, ann.size)
        val fieldRow = ann.single { it.ownerField >= 0 }
        assertEquals(xIdx, fieldRow.ownerField)
        assertEquals("LA;", fieldRow.ownerClass)
        assertEquals("LAnno;", fieldRow.detail)
        assertTrue(
            ann.filter { it.ownerField == -1 }.size == 2
        )
        assertTrue(
            ann.filter { it.detail == "static-values" }
                .all { it.ownerField == -1 }
        )
        assertTrue(
            ann.filter { it.detail == "LAnno;" && it.ownerField == -1 }
                .all { it.ownerClass == "LA;" }
        )
    }

    @Test
    fun `same string twice in one annotation lists two rows`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        classAnnotations = listOf(
                            TestAnnotation(
                                "LAnno;",
                                members = listOf(
                                    "a" to TestStr("hello"),
                                    "b" to TestStr("hello")
                                )
                            )
                        )
                    )
                )
            )
        )
        val idx = DexFile.open(file).use { findString(it, "hello") }
        val refs = dexFindStringRefs(file, idx)
        val ann = refs.filter { it.kind == DexRefKind.ANNOTATION }
        assertEquals(2, ann.size)
        assertTrue(ann.all { it.detail == "LAnno;" })
    }

    @Test
    fun `string inside a nested annotation still carries the outer annotation type`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        classAnnotations = listOf(
                            TestAnnotation(
                                "LOuter;",
                                members = listOf(
                                    "n" to TestNested(
                                        TestAnnotation(
                                            "LInner;",
                                            members = listOf(
                                                "v" to TestStr("hello")
                                            )
                                        )
                                    )
                                )
                            )
                        )
                    )
                )
            )
        )
        val idx = DexFile.open(file).use { findString(it, "hello") }
        val refs = dexFindStringRefs(file, idx)
        val ann = refs.filter { it.kind == DexRefKind.ANNOTATION }
        assertEquals(1, ann.size)
        assertEquals("LOuter;", ann[0].detail)
    }

    @Test
    fun `an annotation member name is not a string value`() {
        // The member is NAMED "hello" but its value is an int:
        // names are uleb128 name_idx, not VALUE_STRING values.
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        classAnnotations = listOf(
                            TestAnnotation(
                                "LAnno;",
                                members = listOf("hello" to TestInt(1))
                            )
                        )
                    )
                )
            )
        )
        val idx = DexFile.open(file).use { findString(it, "hello") }
        assertEquals(emptyList<DexRef>(), dexFindStringRefs(file, idx))
    }

    @Test
    fun `static values list string values with static-values detail`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        staticValues = listOf(
                            TestStr("hello"), TestStr("hello")
                        )
                    )
                )
            )
        )
        val idx = DexFile.open(file).use { findString(it, "hello") }
        val refs = dexFindStringRefs(file, idx)
        val ann = refs.filter { it.kind == DexRefKind.ANNOTATION }
        assertEquals(2, ann.size)
        assertTrue(ann.all { it.detail == "static-values" })
        assertTrue(ann.all { it.ownerClass == "LA;" })
        assertTrue(ann.all { it.ownerMethod == -1 && it.codeOff == 0L })
    }

    @Test
    fun `call site arrays list string values with call-site detail`() {
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "LA;",
                methods = listOf(TestMethod("foo", "V"))
            )
        )
        builder.addCallSite(listOf(CallSiteString("hello")))
        builder.addCallSite(
            listOf(CallSiteInt(1), CallSiteString("hello"))
        )
        val file = writeDex(builder.build())
        val idx = DexFile.open(file).use { findString(it, "hello") }
        val refs = dexFindStringRefs(file, idx)
        val ann = refs.filter { it.kind == DexRefKind.ANNOTATION }
        assertEquals(2, ann.size)
        assertEquals("call-site #0", ann[0].detail)
        assertEquals("call-site #1", ann[1].detail)
        assertTrue(ann.all { it.ownerClass == "" })
        assertTrue(ann.all { it.ownerMethod == -1 && it.codeOff == 0L })
    }

    @Test
    fun `out-of-range VALUE_STRING index in an annotation throws instead of misreading`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        methods = listOf(
                            TestMethod(
                                "foo", "V",
                                codeInsns = intArrayOf(0x0e00),
                                annotations = listOf(
                                    TestAnnotation(
                                        "LAnno;",
                                        members = listOf("v" to TestStr("hello"))
                                    )
                                )
                            )
                        )
                    )
                )
            )
        )
        val bytes = file.readBytes()
        val (typeIdx, nameIdx, strIdx) = DexFile.open(file).use { dex ->
            Triple(
                (0 until dex.typeCount).first { dex.typeAt(it) == "LAnno;" },
                findString(dex, "v"),
                findString(dex, "hello")
            )
        }
        // The annotation item is: visibility 0x01, type uleb,
        // member count uleb, member name uleb, 0x17 header, string
        // index. All three indices are single-byte ulebs in this
        // tiny dex, so the item is one exact 6-byte sequence.
        val item = byteArrayOf(
            0x01, typeIdx.toByte(), 0x01, nameIdx.toByte(),
            0x17, strIdx.toByte()
        )
        val at = bytes.indices.filter { i ->
            i + item.size <= bytes.size &&
                item.indices.all { j -> bytes[i + j] == item[j] }
        }
        assertEquals(1, at.size)
        val patched = bytes.copyOf()
        patched[at[0] + 5] = 0x7F
        val bad = writeDex(patched, "bad.dex")
        assertThrows(DexEditException::class.java) {
            dexFindStringRefs(bad, strIdx)
        }
    }

    @Test
    fun `class counter agrees with finder for instance-of and new-array`() {
        val file = writeDex(
            buildDex(
                listOf(
                    TestClass(
                        "LA;",
                        methods = listOf(TestMethod("foo", "V"))
                    ),
                    TestClass(
                        "LB;",
                        methods = listOf(
                            TestMethod(
                                "check", "V",
                                codeTemplate = listOf(
                                    InstanceOfUnit("LA;"),
                                    NewArrayUnit("[LA;")
                                )
                            )
                        )
                    )
                )
            )
        )
        // LA; has 1 own method declaration, counted by the
        // conservative delete counter but not listed by the
        // finder; [LA; is not a class at all, so own is 0.
        assertEquals(1, dexFindClassRefs(file, "LA;").size)
        assertEquals(2, dexCountClassRefs(file, "LA;"))
        assertEquals(1, dexFindClassRefs(file, "[LA;").size)
        assertEquals(1, dexCountClassRefs(file, "[LA;"))
    }

    @Test
    fun `remapping a type moves instance-of and new-array operands`() {
        // intArrayOf: 0x20 instance-of type 2; 0x23 new-array
        // type 3; 0x0e return-void. The type map moves 2 -> 5
        // and 3 -> 7; without a type map both stay put.
        val insns = intArrayOf(0x20, 2, 0x23, 3, 0x0e)
        val typeOldToNew = intArrayOf(0, 1, 5, 7)
        val remapped = dexRemapInsns(insns, intArrayOf(), typeOldToNew)
        assertEquals(listOf(0x20, 5, 0x23, 7, 0x0e), remapped.toList())
        val untouched = dexRemapInsns(insns, intArrayOf())
        assertEquals(insns.toList(), untouched.toList())
    }

    @Test
    fun `counts agree with the delete counters`() {
        val file = writeDex(twoClassDex())
        val (foo, x) = DexFile.open(file).use {
            findMethod(it, "LA;->foo()V") to findField(it, "LA;->x:I")
        }
        val methodCounts = dexCountMethodRefs(file, foo)
        assertEquals(
            methodCounts.code + methodCounts.handles + methodCounts.annotations,
            dexFindMethodRefs(file, foo).size
        )
        val fieldCounts = dexCountFieldRefs(file, x)
        assertEquals(
            fieldCounts.code + fieldCounts.handles + fieldCounts.annotations,
            dexFindFieldRefs(file, x).size
        )
    }

    @Test
    fun `unreferenced method lists nothing`() {
        val file = writeDex(twoClassDex())
        val unused = DexFile.open(file).use { findMethod(it, "LA;->unused()V") }
        assertEquals(emptyList<DexRef>(), dexFindMethodRefs(file, unused))
        assertEquals(emptyList<DexRef>(), dexFindClassRefs(file, "LNope;"))
    }

    @Test
    fun `smali pcByLine maps lines to pcs`() {
        val file = writeDex(twoClassDex())
        DexFile.open(file).use { dex ->
            val entry = dex.methodsWithCode("LB;")
                .first { it.sig.name == "call" }
            val code = dex.readCode(entry.codeOff)
            val decoded = SmaliDecoder.decode(
                code.registers, code.insns, code.tries, dex, code.lineByPc
            )
            assertEquals(decoded.lines.size, decoded.pcByLine.size)
            // Line 0 is ".registers", no pc.
            assertEquals(-1, decoded.pcByLine[0])
            val invokeLine = decoded.lines.indexOfFirst {
                it.contains("invoke-virtual")
            }
            assertTrue(invokeLine >= 0)
            assertEquals(0, decoded.pcByLine[invokeLine])
            val rangeLine = decoded.lines.indexOfFirst {
                it.contains("invoke-virtual/range")
            }
            assertTrue(rangeLine >= 0)
            assertEquals(3, decoded.pcByLine[rangeLine])
        }
    }

    // ---- real-dex invariants (exact counts live in E2E48) ----

    @Test
    fun `real dex refs are consistent with the file`() {
        val apk = findSelfApk() ?: return
        val dexFile = File(temp.root, "classes.dex")
        ZipFile(apk).use { zip ->
            zip.getInputStream(zip.getEntry("classes.dex")).use { input ->
                dexFile.outputStream().use { out -> input.copyTo(out) }
            }
        }
        DexFile.open(dexFile).use { dex ->
            val knownClasses = dex.classDescriptors().toSet()
            // ApkInfo is a stable app class: its refs must all name
            // owners that exist in this dex, and the finder total
            // must be the delete counter minus the class's own
            // field / method declarations (which are not uses).
            val classRefs = dexFindClassRefs(
                dexFile, "Lcom/tuxunmanager/android/ApkInfo;"
            )
            assertTrue(classRefs.isNotEmpty())
            for (ref in classRefs) {
                if (ref.ownerClass.isNotEmpty()) {
                    assertTrue(
                        "unknown owner class ${ref.ownerClass}",
                        ref.ownerClass in knownClasses
                    )
                }
            }
            val ownMembers = dex.fieldsOfClass(
                "Lcom/tuxunmanager/android/ApkInfo;"
            ).size + dex.methodsOfClass(
                "Lcom/tuxunmanager/android/ApkInfo;"
            ).size
            assertEquals(
                dexCountClassRefs(
                    dexFile, "Lcom/tuxunmanager/android/ApkInfo;"
                ) - ownMembers,
                classRefs.size
            )
            // A method that owns one of those code refs and is itself
            // called somewhere: every code ref must point at a real
            // invoke instruction in its owner, and the finder total
            // must agree with the delete counter. (Owning a class
            // ref does not mean the method itself is called, so
            // scan the owners until one with refs shows up.)
            var checked = false
            for (ownerMethod in classRefs
                .filter { it.kind == DexRefKind.CODE_TYPE && it.ownerMethod >= 0 }
                .map { it.ownerMethod }
                .distinct()
            ) {
                val refs = dexFindMethodRefs(dexFile, ownerMethod)
                if (refs.isEmpty()) continue
                checked = true
                for (ref in refs.filter { it.kind == DexRefKind.CODE_CALL }) {
                    assertTrue(ref.pc >= 0)
                    assertTrue(ref.ordinal >= 1)
                    val owner = dex.methodsWithCode(ref.ownerClass)
                        .first { it.methodIndex == ref.ownerMethod }
                    val code = dex.readCode(owner.codeOff)
                    val op = code.insns[ref.pc] and 0xFF
                    assertTrue(
                        "pc ${ref.pc} in ${dex.methodAt(ref.ownerMethod)} " +
                            "is not an invoke (op 0x${op.toString(16)})",
                        op in 0x6e..0x72 || op in 0x74..0x78 || op == 0xfa
                    )
                }
                val counts = dexCountMethodRefs(dexFile, ownerMethod)
                assertEquals(
                    counts.code + counts.handles + counts.annotations,
                    refs.size
                )
                break
            }
            assertTrue("no called method among class-ref owners", checked)
        }
    }
}
