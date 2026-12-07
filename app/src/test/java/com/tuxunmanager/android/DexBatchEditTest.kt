package com.tuxunmanager.android

import java.io.File
import java.security.MessageDigest
import java.util.zip.Adler32
import java.util.zip.ZipFile
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

/** Batch dex string edits (v0.1.71): three strings in one save,
 *  index tracking across a reorder, the two collision rules, and
 *  the real-package regression. The per-string write path itself
 *  (short edit in place, long edit rebuilds the pool, crossing a
 *  neighbour reorders) is DexEditorTest's; this file only proves
 *  the batch around it. */
class DexBatchEditTest {

    @get:Rule
    val temp = TemporaryFolder()

    private fun writeDex(bytes: ByteArray, name: String = "test.dex"): File {
        val file = File(temp.root, name)
        file.writeBytes(bytes)
        return file
    }

    /** The pool index of an exact string value, or -1. */
    private fun findString(dex: DexFile, value: String): Int {
        for (i in 0 until dex.stringCount) {
            if (dex.stringAt(i) == value) return i
        }
        return -1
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

    /** One class whose method const-strings four pool values:
     *  apple / banana / cherry / mango, in sort order. The pool
     *  also holds the descriptors and names the builder adds, so
     *  every test locates its targets with findString. */
    private fun batchDex(): ByteArray {
        return buildDex(
            listOf(
                TestClass(
                    "Lcom/example/Batch;",
                    methods = listOf(
                        TestMethod(
                            "load", "V",
                            codeTemplate = listOf(
                                ConstStrUnit("apple"),
                                ConstStrUnit("banana"),
                                ConstStrUnit("cherry"),
                                ConstStrUnit("mango"),
                                RawUnit(0x0e)
                            )
                        )
                    )
                )
            )
        )
    }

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
    fun batchEditsThreeStringsAtOnce() {
        val original = batchDex()
        val file = writeDex(original)
        val (apple, banana, cherry, mango) = DexFile.open(file).use { dex ->
            listOf(
                findString(dex, "apple"),
                findString(dex, "banana"),
                findString(dex, "cherry"),
                findString(dex, "mango")
            )
        }
        assertTrue(apple >= 0 && banana >= 0 && cherry >= 0 && mango >= 0)
        // banana -> "zebra" crosses cherry and mango, so the pool
        // reorders; cherry -> a longer value rebuilds the pool.
        // The second edit must still land on cherry, not on the
        // string that moved into its old slot.
        val errors = saveDexBatch(
            file,
            listOf(
                DexBatchEdit(apple, "pool #$apple", "apple", "apricot"),
                DexBatchEdit(banana, "pool #$banana", "banana", "zebra"),
                DexBatchEdit(cherry, "pool #$cherry", "cherry", "cherry-pie-that-is-longer")
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        DexFile.open(file).use { dex ->
            assertTrue(findString(dex, "apricot") >= 0)
            assertTrue(findString(dex, "zebra") >= 0)
            assertTrue(findString(dex, "cherry-pie-that-is-longer") >= 0)
            assertTrue(findString(dex, "mango") >= 0)
            assertEquals(-1, findString(dex, "apple"))
            assertEquals(-1, findString(dex, "banana"))
            assertEquals(-1, findString(dex, "cherry"))
            for (i in 0 until dex.stringCount - 1) {
                assertTrue(
                    "pool not sorted at $i",
                    dex.stringAt(i) <= dex.stringAt(i + 1)
                )
            }
        }
        assertChecksumsValid(file.readBytes())
        assertTrue(restoreDexBackup(file))
        assertArrayEquals(original, file.readBytes())
    }

    @Test
    fun batchDuplicateNewValueBlocksWholeBatch() {
        val original = batchDex()
        val file = writeDex(original)
        val (banana, cherry) = DexFile.open(file).use { dex ->
            listOf(findString(dex, "banana"), findString(dex, "cherry"))
        }
        val errors = saveDexBatch(
            file,
            listOf(
                DexBatchEdit(banana, "pool #$banana", "banana", "same"),
                DexBatchEdit(cherry, "pool #$cherry", "cherry", "same")
            )
        )
        assertEquals(mapOf(1 to BatchValueError.CONFLICT), errors)
        assertArrayEquals("nothing may be written on conflict", original, file.readBytes())
        assertFalse("no backup when validation fails", dexBackupFile(file).exists())
    }

    @Test
    fun batchNewValueCollidingWithUnchangedPoolStringBlocksWholeBatch() {
        val original = batchDex()
        val file = writeDex(original)
        val banana = DexFile.open(file).use { findString(it, "banana") }
        // "mango" stays in the pool: taking its value would land
        // as a duplicate.
        val errors = saveDexBatch(
            file,
            listOf(DexBatchEdit(banana, "pool #$banana", "banana", "mango"))
        )
        assertEquals(mapOf(0 to BatchValueError.CONFLICT), errors)
        assertArrayEquals("nothing may be written on conflict", original, file.readBytes())
        assertFalse("no backup when validation fails", dexBackupFile(file).exists())
    }

    @Test
    fun batchNewValueEqualToAnotherItemsOldValueIsAllowed() {
        val original = batchDex()
        val file = writeDex(original)
        val (banana, cherry) = DexFile.open(file).use { dex ->
            listOf(findString(dex, "banana"), findString(dex, "cherry"))
        }
        // banana takes cherry's old value; cherry moves away, so
        // no duplicate remains.
        val errors = saveDexBatch(
            file,
            listOf(
                DexBatchEdit(banana, "pool #$banana", "banana", "cherry"),
                DexBatchEdit(cherry, "pool #$cherry", "cherry", "cherry-pie")
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        DexFile.open(file).use { dex ->
            assertTrue(findString(dex, "cherry") >= 0)
            assertTrue(findString(dex, "cherry-pie") >= 0)
            assertEquals(-1, findString(dex, "banana"))
        }
        assertChecksumsValid(file.readBytes())
        assertTrue(restoreDexBackup(file))
        assertArrayEquals(original, file.readBytes())
    }

    @Test
    fun batchEmptyValueBlocksWholeBatch() {
        val original = batchDex()
        val file = writeDex(original)
        val (apple, banana) = DexFile.open(file).use { dex ->
            listOf(findString(dex, "apple"), findString(dex, "banana"))
        }
        val errors = saveDexBatch(
            file,
            listOf(
                DexBatchEdit(apple, "pool #$apple", "apple", "apricot"),
                DexBatchEdit(banana, "pool #$banana", "banana", "")
            )
        )
        assertEquals(mapOf(1 to BatchValueError.EMPTY), errors)
        assertArrayEquals("nothing may be written when one item fails", original, file.readBytes())
        assertFalse("no backup when validation fails", dexBackupFile(file).exists())
    }

    @Test
    fun batchSkipsUnchangedItems() {
        val original = batchDex()
        val file = writeDex(original)
        val (apple, banana) = DexFile.open(file).use { dex ->
            listOf(findString(dex, "apple"), findString(dex, "banana"))
        }
        val errors = saveDexBatch(
            file,
            listOf(
                DexBatchEdit(apple, "pool #$apple", "apple", "apple"),
                DexBatchEdit(banana, "pool #$banana", "banana", "banana")
            )
        )
        assertTrue("errors: $errors", errors.isEmpty())
        assertArrayEquals("unchanged rows must not write", original, file.readBytes())
        assertFalse("no backup when nothing changed", dexBackupFile(file).exists())
    }

    @Test
    fun batchItemsSnapshotFromSelection() {
        val file = writeDex(batchDex())
        DexFile.open(file).use { dex ->
            val (apple, banana) = listOf(
                findString(dex, "apple"), findString(dex, "banana")
            )
            val items = dexBatchItems(
                dex, linkedSetOf(apple, banana)
            ) { index -> "pool #$index" }
            assertEquals(2, items.size)
            assertEquals(listOf("apple", "banana"), items.map { it.oldValue })
            assertEquals(
                listOf("pool #$apple", "pool #$banana"),
                items.map { it.label }
            )
            // A stale index is skipped, not crashed on.
            assertTrue(
                dexBatchItems(dex, setOf(dex.stringCount + 5)) { "pool #$it" }.isEmpty()
            )
        }
    }

    // ---- real packages ----

    @Test
    fun batchRealSelfApkDex() {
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
        val original = dexFile.readBytes()
        // Three plain-word pool strings, none of them a type
        // descriptor. The new values are fresh strings that are
        // not in the pool yet; the middle one sorts last, so it
        // crosses neighbours and reorders the pool.
        val olds = DexFile.open(dexFile).use { dex ->
            val pool = dex.allStrings()
            pool.filter { value ->
                value.length in 3..20 && value.all { it in 'a'..'z' } &&
                    !value.startsWith("L")
            }.take(3)
        }
        assertEquals("need three plain-word pool strings", 3, olds.size)
        val news = listOf("batch-one-zz", "zzzz-batch-two-cross", "batch-three-zz")
        DexFile.open(dexFile).use { dex ->
            for (new in news) {
                assertEquals("new value already in pool: $new", -1, findString(dex, new))
            }
        }
        val indices = DexFile.open(dexFile).use { dex ->
            olds.map { findString(dex, it) }
        }
        val errors = saveDexBatch(
            dexFile,
            indices.mapIndexed { i, index ->
                DexBatchEdit(index, "pool #$index", olds[i], news[i])
            }
        )
        assertTrue("errors: $errors", errors.isEmpty())
        DexFile.open(dexFile).use { dex ->
            for (new in news) {
                assertTrue("new value not in pool: $new", findString(dex, new) >= 0)
            }
            for (old in olds) {
                assertEquals(-1, findString(dex, old))
            }
            for (i in 0 until dex.stringCount - 1) {
                assertTrue(
                    "pool not sorted at $i",
                    dex.stringAt(i) <= dex.stringAt(i + 1)
                )
            }
        }
        assertChecksumsValid(dexFile.readBytes())
        assertTrue(restoreDexBackup(dexFile))
        assertArrayEquals(original, dexFile.readBytes())
        println("REAL_PACKAGE_BATCH_DEX_OK")
    }
}
