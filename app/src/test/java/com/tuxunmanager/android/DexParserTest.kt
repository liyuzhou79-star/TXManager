package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.io.ByteArrayOutputStream
import java.io.File

private data class TestMethod(
    val name: String,
    val returnType: String,
    val params: List<String> = emptyList()
)

private data class TestClass(
    val descriptor: String,
    val methods: List<TestMethod> = emptyList(),
    val superDescriptor: String = "Ljava/lang/Object;"
)

/** Little-endian writer for building a synthetic dex file. */
private class LEWriter {
    private val out = ByteArrayOutputStream()
    fun u8(v: Int) {
        out.write(v)
    }
    fun u16(v: Int) {
        out.write(v and 0xFF)
        out.write((v ushr 8) and 0xFF)
    }
    fun u32(v: Int) {
        out.write(v and 0xFF)
        out.write((v ushr 8) and 0xFF)
        out.write((v ushr 16) and 0xFF)
        out.write((v ushr 24) and 0xFF)
    }
    fun bytes(b: ByteArray) {
        out.write(b)
    }
    fun uleb128(v: Int) {
        var x = v
        do {
            var b = x and 0x7F
            x = x ushr 7
            if (x != 0) b = b or 0x80
            out.write(b)
        } while (x != 0)
    }
    fun size(): Int = out.size()
    fun toByteArray(): ByteArray = out.toByteArray()
    fun padTo4() {
        while (size() % 4 != 0) out.write(0)
    }
}

private data class ProtoKey(val returnType: String, val params: List<String>)
private data class MethodKey(val classTypeIdx: Int, val protoIdx: Int, val nameStrIdx: Int)
private data class ClassDefData(
    val classTypeIdx: Int,
    val superTypeIdx: Int,
    val methodIndices: List<Int>
)

private fun shortyChar(desc: String): Char = when (desc) {
    "V" -> 'V'
    "Z" -> 'Z'
    "B" -> 'B'
    "S" -> 'S'
    "C" -> 'C'
    "I" -> 'I'
    "J" -> 'J'
    "F" -> 'F'
    "D" -> 'D'
    else -> 'L'
}

private fun shortyOf(returnType: String, params: List<String>): String =
    shortyChar(returnType).toString() +
        params.joinToString("") { shortyChar(it).toString() }

/** Builds a minimal but structurally valid dex file from test classes. */
private class DexBuilder {
    private val strings = ArrayList<String>()
    private val stringIndex = HashMap<String, Int>()
    private val types = ArrayList<String>()
    private val typeIndex = HashMap<String, Int>()
    private val protos = ArrayList<ProtoKey>()
    private val protoIndex = HashMap<ProtoKey, Int>()
    private val methods = ArrayList<MethodKey>()
    private val classDefs = ArrayList<ClassDefData>()

    private fun str(s: String): Int =
        stringIndex.getOrPut(s) { strings.add(s); strings.size - 1 }

    private fun type(desc: String): Int =
        typeIndex.getOrPut(desc) { str(desc); types.add(desc); types.size - 1 }

    private fun proto(returnType: String, params: List<String>): Int {
        val key = ProtoKey(returnType, params)
        return protoIndex.getOrPut(key) {
            str(shortyOf(returnType, params))
            type(returnType)
            params.forEach { type(it) }
            protos.add(key)
            protos.size - 1
        }
    }

    fun addClass(cls: TestClass) {
        val classTypeIdx = type(cls.descriptor)
        val superTypeIdx = type(cls.superDescriptor)
        val methodIndices = ArrayList<Int>()
        for (m in cls.methods) {
            val protoIdx = proto(m.returnType, m.params)
            val nameIdx = str(m.name)
            methods.add(MethodKey(classTypeIdx, protoIdx, nameIdx))
            methodIndices.add(methods.size - 1)
        }
        classDefs.add(ClassDefData(classTypeIdx, superTypeIdx, methodIndices))
    }

    fun build(): ByteArray {
        // Data section first: string data, type lists, class data.
        val data = LEWriter()
        val stringDataRel = IntArray(strings.size)
        for (i in strings.indices) {
            data.padTo4()
            stringDataRel[i] = data.size()
            val s = strings[i]
            data.uleb128(s.length)
            data.bytes(s.toByteArray(Charsets.UTF_8))
            data.u8(0)
        }
        val protoParamsRel = IntArray(protos.size) { -1 }
        for (i in protos.indices) {
            val params = protos[i].params
            if (params.isEmpty()) continue
            data.padTo4()
            protoParamsRel[i] = data.size()
            data.u32(params.size)
            for (p in params) data.u16(typeIndex[p]!!)
        }
        val classDataRel = IntArray(classDefs.size) { -1 }
        for (i in classDefs.indices) {
            val def = classDefs[i]
            if (def.methodIndices.isEmpty()) continue
            data.padTo4()
            classDataRel[i] = data.size()
            data.uleb128(0) // static fields
            data.uleb128(0) // instance fields
            data.uleb128(def.methodIndices.size) // direct methods
            data.uleb128(0) // virtual methods
            var prev = 0
            for (methodIdx in def.methodIndices) {
                data.uleb128(methodIdx - prev)
                prev = methodIdx
                data.uleb128(1) // public
                data.uleb128(0) // code off
            }
        }
        val dataBytes = data.toByteArray()

        val headerSize = 112
        val stringIdsOff = headerSize
        val typeIdsOff = stringIdsOff + strings.size * 4
        val protoIdsOff = typeIdsOff + types.size * 4
        val methodIdsOff = protoIdsOff + protos.size * 12
        val classDefsOff = methodIdsOff + methods.size * 8
        val dataOff = classDefsOff + classDefs.size * 32
        val fileSize = dataOff + dataBytes.size

        val out = LEWriter()
        out.bytes("dex\n035\u0000".toByteArray(Charsets.US_ASCII))
        out.u32(0) // checksum (not verified by the parser)
        repeat(20) { out.u8(0) } // signature
        out.u32(fileSize)
        out.u32(112)
        out.u32(0x12345678)
        out.u32(0) // link_size
        out.u32(0) // link_off
        out.u32(0) // map_off
        out.u32(strings.size)
        out.u32(stringIdsOff)
        out.u32(types.size)
        out.u32(typeIdsOff)
        out.u32(protos.size)
        out.u32(protoIdsOff)
        out.u32(0)
        out.u32(0) // field ids
        out.u32(methods.size)
        out.u32(methodIdsOff)
        out.u32(classDefs.size)
        out.u32(classDefsOff)
        out.u32(dataBytes.size)
        out.u32(dataOff)
        for (i in strings.indices) out.u32(dataOff + stringDataRel[i])
        for (t in types) out.u32(stringIndex[t]!!)
        for (i in protos.indices) {
            out.u32(stringIndex[shortyOf(protos[i].returnType, protos[i].params)]!!)
            out.u32(typeIndex[protos[i].returnType]!!)
            val rel = protoParamsRel[i]
            out.u32(if (rel < 0) 0 else dataOff + rel)
        }
        for (m in methods) {
            out.u16(m.classTypeIdx)
            out.u16(m.protoIdx)
            out.u32(m.nameStrIdx)
        }
        for (i in classDefs.indices) {
            val def = classDefs[i]
            out.u32(def.classTypeIdx)
            out.u32(1) // access flags: public
            out.u32(def.superTypeIdx)
            out.u32(0) // interfaces_off
            out.u32(0) // source_file_idx
            out.u32(0) // annotations_off
            val rel = classDataRel[i]
            out.u32(if (rel < 0) 0 else dataOff + rel)
            out.u32(0) // static_values_off
        }
        out.bytes(dataBytes)
        return out.toByteArray()
    }
}

private fun buildDex(classes: List<TestClass>): ByteArray {
    val builder = DexBuilder()
    for (cls in classes) builder.addClass(cls)
    return builder.build()
}

class DexParserTest {

    @get:Rule
    val temp = TemporaryFolder()

    private fun writeDex(bytes: ByteArray): File {
        val file = File(temp.root, "test.dex")
        file.writeBytes(bytes)
        return file
    }

    private fun sampleDex(): ByteArray = buildDex(
        listOf(
            TestClass(
                "Lcom/example/Foo;",
                listOf(
                    TestMethod("onCreate", "V", listOf("Landroid/os/Bundle;")),
                    TestMethod("getName", "Ljava/lang/String;")
                )
            ),
            TestClass("Lcom/example/Bar;"),
            TestClass(
                "LOther;",
                listOf(
                    TestMethod("run", "V", listOf("I", "[Ljava/lang/String;"))
                )
            )
        )
    )

    @Test
    fun `parses classes grouped by package`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            assertEquals(3, dex.classCount)
            assertEquals(3, dex.methodCount)
            val packages = dex.packages()
            assertEquals(listOf("", "com.example"), packages.map { it.name })
            assertEquals(listOf("LOther;"), packages[0].classes)
            assertEquals(
                listOf("Lcom/example/Bar;", "Lcom/example/Foo;"),
                packages[1].classes
            )
        }
    }

    @Test
    fun `method signatures render in Java style`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            val methods = dex.methodsOfClass("Lcom/example/Foo;")
            assertEquals(
                listOf(
                    "void onCreate(android.os.Bundle)",
                    "java.lang.String getName()"
                ),
                methods.map { it.render() }
            )
            val other = dex.methodsOfClass("LOther;")
            assertEquals(
                listOf("void run(int, java.lang.String[])"),
                other.map { it.render() }
            )
        }
    }

    @Test
    fun `class without methods returns an empty list`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            assertTrue(dex.methodsOfClass("Lcom/example/Bar;").isEmpty())
            assertTrue(dex.methodsOfClass("Lcom/example/Nope;").isEmpty())
        }
    }

    @Test
    fun `search finds classes by substring case-insensitively`() {
        DexFile.open(writeDex(sampleDex())).use { dex ->
            // Search returns classes in class-def order, not sorted.
            assertEquals(
                listOf("Lcom/example/Foo;", "Lcom/example/Bar;"),
                dex.searchClasses("example", 10)
            )
            assertEquals(
                listOf("Lcom/example/Foo;"),
                dex.searchClasses("FOO", 10)
            )
            assertTrue(dex.searchClasses("zzz", 10).isEmpty())
        }
    }

    @Test
    fun `paging returns slices of a big package`() {
        val many = (0 until 250).map { TestClass("Lcom/many/C$it;") }
        DexFile.open(writeDex(buildDex(many))).use { dex ->
            assertEquals(250, dex.classCount)
            val pkg = dex.packages().single()
            assertEquals("com.many", pkg.name)
            assertEquals(100, dex.classesInPackage(pkg, 0, 100).size)
            assertEquals(100, dex.classesInPackage(pkg, 100, 100).size)
            assertEquals(50, dex.classesInPackage(pkg, 200, 100).size)
            assertTrue(dex.classesInPackage(pkg, 250, 100).isEmpty())
            assertEquals("Lcom/many/C0;", dex.classesInPackage(pkg, 0, 1).single())
        }
    }

    @Test
    fun `bad magic throws DexParseException`() {
        val file = File(temp.root, "bad.dex")
        file.writeBytes("NOPE-NOPE-NOPE".toByteArray(Charsets.US_ASCII))
        assertThrows(DexParseException::class.java) { DexFile.open(file) }
    }

    @Test
    fun `empty dex opens with zero classes`() {
        DexFile.open(writeDex(buildDex(emptyList()))).use { dex ->
            assertEquals(0, dex.classCount)
            assertEquals(0, dex.methodCount)
            assertTrue(dex.packages().isEmpty())
        }
    }

    @Test
    fun `descriptorToJava renders primitives and arrays`() {
        assertEquals("int[]", descriptorToJava("[I"))
        assertEquals("java.lang.String[]", descriptorToJava("[Ljava/lang/String;"))
        assertEquals("void", descriptorToJava("V"))
        assertEquals("boolean", descriptorToJava("Z"))
        assertEquals("java.lang.String", descriptorToJava("Ljava/lang/String;"))
    }
}
