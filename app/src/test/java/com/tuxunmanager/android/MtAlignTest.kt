package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import java.nio.file.Files

/** v0.1.12 MT 对齐：压缩／解压、符号链接、权限串、用量统计。 */
class MtAlignTest {

    private fun tempDir(): File {
        return Files.createTempDirectory("mt-align").toFile()
    }

    @Test
    fun zipAndUnzipRoundTrip() {
        val root = tempDir()
        val src = File(root, "src").apply { mkdirs() }
        File(src, "a.txt").writeText("hello")
        File(src, "sub").apply { mkdirs() }
        File(src, "sub/b.txt").writeText("world")
        File(src, "empty").apply { mkdirs() }
        val dest = File(root, "out.zip")
        zipFiles(listOf(src), dest)
        assertTrue(dest.exists())
        assertTrue(dest.length() > 0)
        val entries = listZipEntries(dest).map { it.name }
        assertTrue(entries.contains("src/a.txt"))
        assertTrue(entries.contains("src/sub/b.txt"))
        assertTrue(entries.contains("src/empty/"))
        val outDir = File(root, "out")
        unzipTo(dest, outDir)
        assertEquals("hello", File(outDir, "src/a.txt").readText())
        assertEquals("world", File(outDir, "src/sub/b.txt").readText())
        assertTrue(File(outDir, "src/empty").isDirectory)
    }

    @Test
    fun unzipSkipsZipSlipEntries() {
        val root = tempDir()
        val dest = File(root, "evil.zip")
        java.util.zip.ZipOutputStream(dest.outputStream()).use { out ->
            out.putNextEntry(java.util.zip.ZipEntry("../escape.txt"))
            out.write("x".toByteArray())
            out.closeEntry()
            out.putNextEntry(java.util.zip.ZipEntry("ok.txt"))
            out.write("ok".toByteArray())
            out.closeEntry()
        }
        val outDir = File(root, "out")
        unzipTo(dest, outDir)
        assertEquals("ok", File(outDir, "ok.txt").readText())
        assertTrue(!File(root, "escape.txt").exists())
    }

    @Test
    fun symlinkTargetRead() {
        val root = tempDir()
        val real = File(root, "real.txt").apply { writeText("x") }
        val link = File(root, "link.txt")
        try {
            Files.createSymbolicLink(link.toPath(), real.toPath())
        } catch (_: Exception) {
            // Filesystems without symlink support: nothing to assert.
            return
        }
        assertEquals(real.absolutePath, symlinkTarget(link))
        assertNull(symlinkTarget(real))
    }

    @Test
    fun permissionStringShape() {
        val root = tempDir()
        val file = File(root, "a.txt").apply { writeText("x") }
        val perms = permissionString(file)
        assertEquals(9, perms.length)
        assertTrue(perms.matches(Regex("[rwx-]{9}")))
        assertTrue(perms.startsWith("rw-"))
    }

    @Test
    fun storageStatsForTempDir() {
        val stats = storageStatsFor(tempDir())
        // In a plain JVM unit test android.os.StatFs is a stub that
        // throws, so null is a legitimate answer here; on a device
        // it must come back as a sane pair.
        if (stats != null) {
            assertTrue(stats.first > 0)
            assertTrue(stats.second >= 0)
            assertTrue(stats.second <= stats.first)
        }
    }

    @Test
    fun formatDateTimeShape() {
        val text = formatDateTime(1_700_000_000_000L)
        assertTrue(text.matches(Regex("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}")))
    }
}
