package com.tuxunmanager.android

import java.io.File
import java.io.FileInputStream
import java.security.MessageDigest
import java.util.zip.Adler32
import java.util.zip.ZipFile
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

class DexDeadTypeTest {

    @get:Rule
    val temp = TemporaryFolder()

    private fun writeDex(bytes: ByteArray, name: String = "test.dex"): File {
        val file = File(temp.root, name)
        file.writeBytes(bytes)
        return file
    }

    private fun sha256(file: File): String {
        val digest = MessageDigest.getInstance("SHA-256")
        FileInputStream(file).use { input ->
            val buffer = ByteArray(8192)
            while (true) {
                val read = input.read(buffer)
                if (read < 0) break
                digest.update(buffer, 0, read)
            }
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }

    private fun assertChecksumsValid(bytes: ByteArray) {
        val storedSig = bytes.copyOfRange(12, 32)
        val sha1 = MessageDigest.getInstance("SHA-1")
        sha1.update(bytes, 32, bytes.size - 32)
        assertTrue(sha1.digest().contentEquals(storedSig))
        val stored = (bytes[8].toInt() and 0xFF) or
            ((bytes[9].toInt() and 0xFF) shl 8) or
            ((bytes[10].toInt() and 0xFF) shl 16) or
            ((bytes[11].toInt() and 0xFF) shl 24)
        val adler = Adler32()
        adler.update(bytes, 12, bytes.size - 12)
        assertEquals(adler.value.toInt(), stored)
    }

    /** Little-endian u32 straight off the bytes. */
    private fun u32le(bytes: ByteArray, off: Int): Int =
        (bytes[off].toInt() and 0xFF) or
            ((bytes[off + 1].toInt() and 0xFF) shl 8) or
            ((bytes[off + 2].toInt() and 0xFF) shl 16) or
            ((bytes[off + 3].toInt() and 0xFF) shl 24)

    private fun readUleb(bytes: ByteArray, pos: Int): Pair<Int, Int> {
        var result = 0
        var shift = 0
        var p = pos
        while (true) {
            val b = bytes[p++].toInt() and 0xFF
            result = result or ((b and 0x7F) shl shift)
            if (b and 0x80 == 0) break
            shift += 7
        }
        return result to p
    }

    /** The type table descriptors, read straight off the bytes. */
    private fun rawTypeDescriptors(bytes: ByteArray): List<String> {
        val typeIdsOff = u32le(bytes, 68)
        val typeIdsSize = u32le(bytes, 64)
        val stringIdsOff = u32le(bytes, 60)
        return List(typeIdsSize) { i ->
            val stringIdx = u32le(bytes, typeIdsOff + i * 4)
            val dataOff = u32le(bytes, stringIdsOff + stringIdx * 4)
            val (len, p) = readUleb(bytes, dataOff)
            String(bytes, p, len, Charsets.UTF_8)
        }
    }

    /** (value, width) of every code_off in the first class's
     *  class_data, read straight off the bytes (same helper as
     *  DexSignatureTest). */
    private fun rawCodeOffs(bytes: ByteArray): List<Pair<Int, Int>> {
        val classDefsOff = u32le(bytes, 100)
        var p = u32le(bytes, classDefsOff + 24)
        fun nextUleb(): Pair<Int, Int> {
            val (v, n) = readUleb(bytes, p)
            val w = n - p
            p = n
            return v to w
        }
        val staticFields = nextUleb().first
        val instanceFields = nextUleb().first
        val directMethods = nextUleb().first
        nextUleb() // virtual methods
        repeat(staticFields + instanceFields) { nextUleb(); nextUleb() }
        val out = ArrayList<Pair<Int, Int>>()
        repeat(directMethods) {
            nextUleb() // method_idx delta
            nextUleb() // access_flags
            out.add(nextUleb()) // code_off (value, width)
        }
        return out
    }

    /** Every rendered method / field / proto / class in the dex,
     *  so a cleanup can be checked for changing nothing but the
     *  type table itself. */
    private fun renders(dex: DexFile): Triple<List<String>, List<String>, List<String>> {
        val methods = (0 until dex.methodCount).map { dex.methodAt(it) }
        val fields = (0 until dex.fieldCount).map { dex.fieldAt(it) }
        val protos = (0 until dex.protoCount).map { dex.protoAt(it) }
        return Triple(methods, fields, protos)
    }

    // ---- fixture: every type live through exactly one kind of
    // reference (interfaces have no fixture support — the builder
    // always writes interfaces_off 0 — so that source is covered
    // by the real-dex regression below, which has 1,860 interface
    // references). The classes are built so first-use order IS
    // sorted (method annotations resolve before code, class
    // annotations and static values after the methods, the second
    // class last). Types, in table order: LA; (class), LAA;
    // (superclass), LB; (field type only), LC; (return type
    // only), LD; (parameter type only), Lcom/test/OnlyAnn;
    // (method annotation type only), Lcom/test/OnlyCode;
    // (const-class only), Lcom/test/OnlyStatic; (class annotation
    // type only), Ljava/lang/String; (static_values VALUE_TYPE
    // only, plus a return type), Lz; (superclass of LAA;). */
    private fun liveDex(): ByteArray {
        val builder = DexBuilder()
        builder.addClass(
            TestClass(
                "LA;",
                superDescriptor = "LAA;",
                fields = listOf(TestField("f", "LB;")),
                methods = listOf(
                    TestMethod(
                        "m", "LC;", listOf("LD;"),
                        codeTemplate = listOf(
                            ConstClassUnit("Lcom/test/OnlyCode;"),
                            RawUnit(0x0e00)
                        ),
                        annotations = listOf(
                            TestAnnotation("Lcom/test/OnlyAnn;")
                        )
                    )
                ),
                classAnnotations = listOf(
                    TestAnnotation("Lcom/test/OnlyStatic;")
                ),
                staticValues = listOf(TestType("Ljava/lang/String;"))
            )
        )
        builder.addClass(
            TestClass(
                "LAA;",
                superDescriptor = "Lz;",
                methods = listOf(
                    TestMethod(
                        "n", "Ljava/lang/String;", emptyList(),
                        codeInsns = intArrayOf(0x0e00)
                    )
                )
            )
        )
        builder.addCallSite(listOf(CallSiteInt(0)))
        return builder.build()
    }

    @Test
    fun `live dex has no dead types and cleanup leaves it untouched`() {
        val file = writeDex(liveDex())
        val beforeSha = sha256(file)
        DexFile.open(file).use { dex ->
            assertEquals(10, dex.typeCount)
            assertTrue(dex.typesSorted())
        }
        assertEquals(0, dexDeleteDeadTypes(file))
        assertEquals(beforeSha, sha256(file))
    }

    @Test
    fun `planted dead type is deleted and live renders do not move`() {
        val file = writeDex(liveDex())
        val before = DexFile.open(file).use { renders(it) }
        val planted = dexPlantDeadType(file, "Lcom/test/Dead;")
        DexFile.open(file).use { dex ->
            assertEquals(11, dex.typeCount)
            assertEquals("Lcom/test/Dead;", dex.typeAt(planted))
            assertTrue(dex.typesSorted())
        }
        assertEquals(1, dexDeleteDeadTypes(file))
        DexFile.open(file).use { dex ->
            assertEquals(10, dex.typeCount)
            assertTrue(dex.typesSorted())
            assertEquals(before, renders(dex))
            assertEquals(
                listOf(
                    "LA;", "LAA;", "LB;", "LC;", "LD;",
                    "Lcom/test/OnlyAnn;", "Lcom/test/OnlyCode;",
                    "Lcom/test/OnlyStatic;", "Ljava/lang/String;", "Lz;"
                ),
                (0 until dex.typeCount).map { dex.typeAt(it) }
            )
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `delete at index zero and at the end in one pass`() {
        val file = writeDex(liveDex())
        val before = DexFile.open(file).use { renders(it) }
        // "L0;" sorts before every type in the fixture; "Lzzz/Dead;"
        // sorts after all of them.
        val first = dexPlantDeadType(file, "L0;")
        val last = dexPlantDeadType(file, "Lzzz/Dead;")
        DexFile.open(file).use { dex ->
            assertEquals(0, first)
            assertEquals(11, last)
            assertEquals(12, dex.typeCount)
            assertTrue(dex.typesSorted())
        }
        assertEquals(2, dexDeleteDeadTypes(file))
        DexFile.open(file).use { dex ->
            assertEquals(10, dex.typeCount)
            assertTrue(dex.typesSorted())
            assertEquals(before, renders(dex))
            assertChecksumsValid(file.readBytes())
        }
    }

    @Test
    fun `cleanup is idempotent and a second pass deletes nothing`() {
        val file = writeDex(liveDex())
        dexPlantDeadType(file, "Lcom/test/Dead;")
        assertEquals(1, dexDeleteDeadTypes(file))
        val afterFirstSha = sha256(file)
        assertEquals(0, dexDeleteDeadTypes(file))
        assertEquals(afterFirstSha, sha256(file))
    }

    // ---- code_off narrowing (same shape as the proto-delete
    // narrowing test, but a type delete only shifts by 4) ----

    private fun narrowingDex(fillerLen: Int): ByteArray {
        val builder = DexBuilder()
        builder.alignStrings = false
        builder.addClass(
            TestClass(
                "LA;",
                superDescriptor = "LAA;",
                methods = listOf(
                    TestMethod(
                        "m0", "Ljava/lang/String;",
                        listOf("Ljava/lang/String;"),
                        codeTemplate = listOf(
                            ConstStrUnit("x".repeat(fillerLen)),
                            RawUnit(0x0e00)
                        )
                    ),
                    TestMethod(
                        "m1", "Ljava/lang/String;",
                        listOf("Ljava/lang/String;"),
                        codeInsns = intArrayOf(0x0e00)
                    )
                )
            )
        )
        builder.addCallSite(listOf(CallSiteInt(0)))
        return builder.build()
    }

    @Test
    fun `type delete narrows a code offset on the boundary`() {
        var fillerLen = 16000
        var valueBefore = -1
        var file: File? = null
        // Tune the filler until m1's code_off lands in the window
        // (measured after planting, which is when the delete runs).
        // Deleting one type shifts by 4, so the window is
        // 16384..16387: 3 bytes before, 2 bytes after.
        for (round in 0 until 10) {
            val candidate = writeDex(narrowingDex(fillerLen), "narrow$round.dex")
            dexPlantDeadType(candidate, "Lcom/test/Dead;")
            val offs = rawCodeOffs(candidate.readBytes())
            valueBefore = offs[1].first
            if (valueBefore in 16384..16387) {
                file = candidate
                break
            }
            fillerLen += 16385 - valueBefore
            if (fillerLen < 0) throw AssertionError("filler went negative")
        }
        val target = file ?: throw AssertionError("code_off never landed in the window")
        val widthBefore = rawCodeOffs(target.readBytes())[1].second
        assertEquals(3, widthBefore)
        assertEquals(1, dexDeleteDeadTypes(target))
        val offsAfter = rawCodeOffs(target.readBytes())
        assertEquals(2, offsAfter[1].second)
        assertEquals(valueBefore - 4, offsAfter[1].first)
        DexFile.open(target).use { dex ->
            val entry = dex.methodsWithCode("LA;")
                .first { it.sig.name == "m1" }
            val code = dex.readCode(entry.codeOff)
            assertTrue(intArrayOf(0x0e00).contentEquals(code.insns))
            assertChecksumsValid(target.readBytes())
        }
    }

    // ---- real-APK regression (same pattern as DexSignatureTest) ----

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

    /** The 56 dead types of the v0.1.44 dex, from the independent
     *  Python probe (hidden/ci-0.1.45/probe45.py). */
    private val expectedDead45 = setOf(
        "Landroid/content/ActivityNotFoundException;",
        "Landroid/os/RemoteException;",
        "Landroid/text/PrecomputedText;",
        "Ljava/io/FileNotFoundException;",
        "Ljava/lang/AbstractMethodError;",
        "Ljava/lang/ArrayIndexOutOfBoundsException;",
        "Ljava/lang/ClassNotFoundException;",
        "Ljava/lang/CloneNotSupportedException;",
        "Ljava/lang/IllegalAccessException;",
        "Ljava/lang/InstantiationException;",
        "Ljava/lang/NoSuchFieldError;",
        "Ljava/lang/NoSuchMethodError;",
        "Ljava/lang/NoSuchMethodException;",
        "Ljava/lang/ReflectiveOperationException;",
        "Ljava/util/zip/DataFormatException;",
        "[Landroid/graphics/RectF;",
        "[Landroidx/activity/result/ActivityResult;",
        "[Landroidx/compose/animation/core/InfiniteTransition\$TransitionAnimationState;",
        "[Landroidx/compose/foundation/gestures/ContentInViewNode\$Request;",
        "[Landroidx/compose/foundation/lazy/layout/DefaultLazyKey;",
        "[Landroidx/compose/foundation/lazy/layout/IntervalList\$Interval;",
        "[Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo\$Interval;",
        "[Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState\$PrefetchHandle;",
        "[Landroidx/compose/foundation/lazy/layout/PrefetchHandleProvider\$HandleAndRequestImpl;",
        "[Landroidx/compose/foundation/relocation/BringIntoViewRequesterNode;",
        "[Landroidx/compose/runtime/ComposerImpl\$derivedStateObserver\$1;",
        "[Landroidx/compose/runtime/CompositionImpl;",
        "[Landroidx/compose/runtime/DerivedSnapshotState;",
        "[Landroidx/compose/runtime/ParcelableSnapshotMutableFloatState;",
        "[Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;",
        "[Landroidx/compose/runtime/ParcelableSnapshotMutableLongState;",
        "[Landroidx/compose/runtime/ParcelableSnapshotMutableState;",
        "[Landroidx/compose/runtime/snapshots/SnapshotStateObserver\$ObservedScopeMap;",
        "[Landroidx/compose/ui/Modifier\$Element;",
        "[Landroidx/compose/ui/Modifier\$Node;",
        "[Landroidx/compose/ui/Modifier;",
        "[Landroidx/compose/ui/focus/FocusRequesterModifierNode;",
        "[Landroidx/compose/ui/focus/FocusTargetNode;",
        "[Landroidx/compose/ui/input/pointer/Node;",
        "[Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNodeImpl\$PointerEventHandlerCoroutine;",
        "[Landroidx/compose/ui/modifier/ProvidableModifierLocal;",
        "[Landroidx/compose/ui/node/BackwardsCompatNode;",
        "[Landroidx/compose/ui/node/LayoutNodeLayoutDelegate\$LookaheadPassDelegate;",
        "[Landroidx/compose/ui/node/LayoutNodeLayoutDelegate\$MeasurePassDelegate;",
        "[Landroidx/compose/ui/node/MeasureAndLayoutDelegate\$PostponedRequest;",
        "[Landroidx/compose/ui/scrollcapture/ScrollCaptureCandidate;",
        "[Landroidx/compose/ui/text/font/FontWeight;",
        "[Landroidx/versionedparcelable/ParcelImpl;",
        "[Ljava/lang/ref/Reference;",
        "[Ljava/lang/ref/WeakReference;",
        "[Lkotlin/Triple;",
        "[Lkotlin/jvm/functions/Function0;",
        "[Lkotlinx/coroutines/CancellableContinuation;",
        "[Lkotlinx/coroutines/CoroutineExceptionHandler;",
        "[Lkotlinx/coroutines/channels/ChannelSegment;",
        "[Lkotlinx/coroutines/flow/SharedFlowSlot;"
    )

    @Test
    fun `real v0144 dex loses exactly the 56 dead types`() {
        val apk = findSelfApk() ?: return
        val dexFile = File(temp.root, "classes.dex")
        ZipFile(apk).use { zip ->
            zip.getInputStream(zip.getEntry("classes.dex")).use { input ->
                dexFile.outputStream().use { output -> input.copyTo(output) }
            }
        }
        val beforeTypes: List<String>
        val beforeRenders: Triple<List<String>, List<String>, List<String>>
        DexFile.open(dexFile).use { dex ->
            // Only the v0.1.44 dex has this exact table; a newer
            // APK has already been cleaned, so skip instead of
            // failing on it.
            assumeTrue(dex.typeCount == 3838)
            beforeTypes = (0 until dex.typeCount).map { dex.typeAt(it) }
            beforeRenders = renders(dex)
        }
        assertEquals(56, dexDeleteDeadTypes(dexFile))
        DexFile.open(dexFile).use { dex ->
            assertEquals(3782, dex.typeCount)
            assertTrue(dex.typesSorted())
            val afterTypes = (0 until dex.typeCount).map { dex.typeAt(it) }
            assertEquals(beforeTypes.toSet() - expectedDead45, afterTypes.toSet())
            assertEquals(expectedDead45, beforeTypes.toSet() - afterTypes.toSet())
            assertEquals(beforeRenders, renders(dex))
            assertChecksumsValid(dexFile.readBytes())
        }
    }
}
