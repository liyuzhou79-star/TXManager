package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** SyntaxLanguageTest: the manual language switch for v0.1.115. */
class SyntaxLanguageTest {

    @Test
    fun autoFollowsExtension() {
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("TEST.PY", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("README", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("Main.kt", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualChoiceBeatsExtension() {
        // A .txt read as Python, for a look.
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.PYTHON)
        )
        // A .py read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.PLAIN)
        )
    }

    @Test
    fun manualAutoFallsBackToExtension() {
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun resolvedLanguageDrivesSpans() {
        val text = "print(\"hi\")"
        // His file, auto: Python spans.
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("a.py", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        // A .txt, auto: no spans.
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("a.txt", SyntaxLanguage.AUTO)
            ).isEmpty()
        )
        // The same .txt switched to Python: spans appear.
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("a.txt", SyntaxLanguage.PYTHON)
            ).isNotEmpty()
        )
        // The .py switched to plain: spans go away.
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("a.py", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
    }

    @Test
    fun pythonSpansCoverKeywordAndString() {
        val text = "print(\"hi\")"
        val spans = spansForLanguage(text, SyntaxLanguage.PYTHON)
        assertTrue(spans.any { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.any { it.kind == PythonSpanKind.String })
        assertTrue(spansForLanguage(text, SyntaxLanguage.PLAIN).isEmpty())
    }
}
