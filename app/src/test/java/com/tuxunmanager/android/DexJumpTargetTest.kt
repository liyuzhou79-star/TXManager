package com.tuxunmanager.android

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

// v0.1.52: the refs-page jump into the dex viewer — which rows
// land where, and what the landing needs. The hand-built rows
// pin the mapping; the finder-driven test proves the finder
// records what the jump needs (ownerField on field annotation
// rows, -1 everywhere else).
class DexJumpTargetTest {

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

    private fun annRef(
        ownerClass: String,
        ownerMethod: Int = -1,
        codeOff: Long = 0,
        detail: String,
        ownerField: Int = -1
    ) = DexRef(
        DexRefKind.ANNOTATION, ownerClass, ownerMethod, codeOff,
        -1, -1, "", detail, ownerField
    )

    @Test
    fun `class annotation row jumps to the class annotation`() {
        val target = dexJumpTargetForRef(annRef("LA;", detail = "LAnno;"))
        assertEquals(
            DexJumpTarget("LA;", DexJumpKind.CLASS_ANNOTATION, "LAnno;"),
            target
        )
    }

    @Test
    fun `field annotation row jumps to the field annotation`() {
        val target = dexJumpTargetForRef(
            annRef("LA;", detail = "LAnno;", ownerField = 7)
        )
        assertEquals(
            DexJumpTarget(
                "LA;", DexJumpKind.FIELD_ANNOTATION, "LAnno;", 7
            ),
            target
        )
    }

    @Test
    fun `static values row jumps to the static values block`() {
        val target = dexJumpTargetForRef(
            annRef("LA;", detail = "static-values")
        )
        assertEquals(
            DexJumpTarget("LA;", DexJumpKind.STATIC_VALUES),
            target
        )
    }

    @Test
    fun `call site row jumps to the call site entry`() {
        assertEquals(
            DexJumpTarget("", DexJumpKind.CALL_SITE, callSiteIndex = 0),
            dexJumpTargetForRef(annRef("", detail = "call-site #0"))
        )
        assertEquals(
            DexJumpTarget("", DexJumpKind.CALL_SITE, callSiteIndex = 12),
            dexJumpTargetForRef(annRef("", detail = "call-site #12"))
        )
    }

    @Test
    fun `call site row without a readable index has no dex jump`() {
        assertNull(
            dexJumpTargetForRef(annRef("", detail = "call-site"))
        )
        assertNull(
            dexJumpTargetForRef(annRef("", detail = "call-site #x"))
        )
    }

    @Test
    fun `call site row with a negative index has no dex jump`() {
        // v0.1.97: a negative call-site index has no page to land
        // on; the viewer would index call_site_ids at -1.
        assertNull(
            dexJumpTargetForRef(annRef("", detail = "call-site #-1"))
        )
    }

    @Test
    fun `method annotation row has no dex jump`() {
        // With code it jumps to smali; without code it jumps
        // nowhere. Either way the dex viewer is not the landing.
        assertNull(
            dexJumpTargetForRef(
                annRef("LA;", ownerMethod = 2, codeOff = 1234, detail = "LAnno;")
            )
        )
        assertNull(
            dexJumpTargetForRef(
                annRef("LA;", ownerMethod = 2, codeOff = 0, detail = "LAnno;")
            )
        )
    }

    @Test
    fun `code row has no dex jump`() {
        assertNull(
            dexJumpTargetForRef(
                DexRef(
                    DexRefKind.CODE_STRING, "LB;", 1, 100, 4, 3,
                    "const-string", ""
                )
            )
        )
    }

    @Test
    fun `annotation type is read out of the rendered line`() {
        assertEquals(
            "LAnno;",
            dexAnnotationTypeOf("@LAnno;{v=\"hello\"}")
        )
        assertEquals(
            "Ldalvik/annotation/Signature;",
            dexAnnotationTypeOf(
                "@Ldalvik/annotation/Signature;{value=[\"(I)V\"]}"
            )
        )
        assertEquals("LAnno;", dexAnnotationTypeOf("@LAnno;"))
        assertEquals("", dexAnnotationTypeOf("hello"))
        assertEquals("", dexAnnotationTypeOf(""))
        assertEquals("", dexAnnotationTypeOf("@{v=1}"))
    }

    @Test
    fun `package name follows the dex package rule`() {
        assertEquals(
            "androidx.compose.ui",
            dexPackageOf("Landroidx/compose/ui/View;")
        )
        assertEquals("", dexPackageOf("LFoo;"))
        assertEquals("a.b", dexPackageOf("La/b/C;"))
    }

    @Test
    fun `finder rows map to the right jumps`() {
        // One string in five places: a class annotation, a field
        // annotation, a method annotation, the static values, and
        // a call site.
        val builder = DexBuilder()
        builder.addClass(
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
                        codeInsns = intArrayOf(0x0e00),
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
        builder.addCallSite(listOf(CallSiteString("hello")))
        val file = writeDex(builder.build())
        val xIdx = DexFile.open(file).use { findField(it, "LA;->x:I") }
        val idx = DexFile.open(file).use { findString(it, "hello") }
        val refs = dexFindStringRefs(file, idx)
        val ann = refs.filter { it.kind == DexRefKind.ANNOTATION }
        assertEquals(5, ann.size)
        val jumps = ann.map { dexJumpTargetForRef(it) }
        // Class annotation: no method, no field.
        val classJump = jumps.filter {
            it?.kind == DexJumpKind.CLASS_ANNOTATION
        }
        assertEquals(1, classJump.size)
        assertEquals(
            DexJumpTarget("LA;", DexJumpKind.CLASS_ANNOTATION, "LAnno;"),
            classJump.single()
        )
        // Field annotation: the row carries the field index, and
        // the jump carries it too.
        val fieldJump = jumps.filter {
            it?.kind == DexJumpKind.FIELD_ANNOTATION
        }
        assertEquals(1, fieldJump.size)
        assertEquals(
            DexJumpTarget(
                "LA;", DexJumpKind.FIELD_ANNOTATION, "LAnno;", xIdx
            ),
            fieldJump.single()
        )
        // Static values: the class's own block.
        val staticJump = jumps.filter {
            it?.kind == DexJumpKind.STATIC_VALUES
        }
        assertEquals(1, staticJump.size)
        assertEquals(
            DexJumpTarget("LA;", DexJumpKind.STATIC_VALUES),
            staticJump.single()
        )
        // Method annotation: no dex jump. Call site: the
        // call_site group, entry 0.
        assertEquals(1, jumps.count { it == null })
        val callSiteJump = jumps.filter {
            it?.kind == DexJumpKind.CALL_SITE
        }
        assertEquals(1, callSiteJump.size)
        assertEquals(
            DexJumpTarget("", DexJumpKind.CALL_SITE, callSiteIndex = 0),
            callSiteJump.single()
        )
        assertTrue(
            ann.filter { dexJumpTargetForRef(it) == null }
                .all { it.ownerMethod >= 0 || it.ownerClass.isEmpty() }
        )
    }
}
