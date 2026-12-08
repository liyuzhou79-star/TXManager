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
            SyntaxLanguage.KOTLIN,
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

    @Test
    fun autoKotlinExtension() {
        assertEquals(
            SyntaxLanguage.KOTLIN,
            resolveSyntaxLanguage("Main.kt", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.KOTLIN,
            resolveSyntaxLanguage("MAIN.KT", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.KOTLIN,
            resolveSyntaxLanguage("build.kts", SyntaxLanguage.AUTO)
        )
        // Python still wins its own extension.
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualKotlinBeatsExtension() {
        // A .txt read as Kotlin, for a look.
        assertEquals(
            SyntaxLanguage.KOTLIN,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.KOTLIN)
        )
        // A .kt read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("Main.kt", SyntaxLanguage.PLAIN)
        )
        // A .py read as Kotlin.
        assertEquals(
            SyntaxLanguage.KOTLIN,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.KOTLIN)
        )
    }

    @Test
    fun kotlinSpansCoverKeywordStringComment() {
        val text = "fun foo // hello"
        val spans = spansForLanguage(text, SyntaxLanguage.KOTLIN)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "fun"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// hello"
            }
        )
        val withString = "val x = \"hi\""
        val stringSpans = spansForLanguage(withString, SyntaxLanguage.KOTLIN)
        assertTrue(
            stringSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    withString.substring(it.start, it.end) == "val"
            }
        )
        assertTrue(
            stringSpans.any {
                it.kind == PythonSpanKind.String &&
                    withString.substring(it.start, it.end) == "\"hi\""
            }
        )
    }

    @Test
    fun kotlinBlockCommentNests() {
        val text = "/* a /* b */ c */ val y"
        val spans = spansForLanguage(text, SyntaxLanguage.KOTLIN)
        // One comment span covering the whole nested block.
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    it.start == 0 && it.end == 17
            }
        )
        // The val after the comment is still dyed.
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "val"
            }
        )
    }

    @Test
    fun kotlinTripleQuotedStringSpansLines() {
        val text = "\"\"\"a\nb\"\"\" val z"
        val spans = spansForLanguage(text, SyntaxLanguage.KOTLIN)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    it.start == 0 && it.end == 9
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "val"
            }
        )
    }

    @Test
    fun kotlinEscapedQuoteAndCharLiteral() {
        // An escaped quote does not end the string.
        val text = "val s = \"a\\\"b\" val t"
        val spans = spansForLanguage(text, SyntaxLanguage.KOTLIN)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"a\\\"b\""
            }
        )
        // A char literal is dyed like a string.
        val charText = "val c = 'a'"
        val charSpans = spansForLanguage(charText, SyntaxLanguage.KOTLIN)
        assertTrue(
            charSpans.any {
                it.kind == PythonSpanKind.String &&
                    charText.substring(it.start, it.end) == "'a'"
            }
        )
    }

    @Test
    fun kotlinAnnotationAndWordBoundary() {
        val text = "@Deprecated fun foo"
        val spans = spansForLanguage(text, SyntaxLanguage.KOTLIN)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "@Deprecated"
            }
        )
        // "fun" inside "funny" is not dyed.
        val funny = "funny"
        assertTrue(
            spansForLanguage(funny, SyntaxLanguage.KOTLIN)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        // A keyword inside a string is not dyed.
        val inString = "\"fun\""
        val stringSpans = spansForLanguage(inString, SyntaxLanguage.KOTLIN)
        assertTrue(stringSpans.size == 1)
        assertTrue(stringSpans[0].kind == PythonSpanKind.String)
    }

    @Test
    fun resolvedLanguageDrivesKotlinSpans() {
        val text = "fun foo"
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("Main.kt", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("Main.kt", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("notes.txt", SyntaxLanguage.KOTLIN)
            ).isNotEmpty()
        )
    }

    @Test
    fun autoJavaExtension() {
        assertEquals(
            SyntaxLanguage.JAVA,
            resolveSyntaxLanguage("Main.java", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.JAVA,
            resolveSyntaxLanguage("MAIN.JAVA", SyntaxLanguage.AUTO)
        )
        // Kotlin still wins its own extension.
        assertEquals(
            SyntaxLanguage.KOTLIN,
            resolveSyntaxLanguage("Main.kt", SyntaxLanguage.AUTO)
        )
        // Python still wins its own extension.
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualJavaBeatsExtension() {
        // A .txt read as Java, for a look.
        assertEquals(
            SyntaxLanguage.JAVA,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.JAVA)
        )
        // A .java read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("Main.java", SyntaxLanguage.PLAIN)
        )
        // A .py read as Java.
        assertEquals(
            SyntaxLanguage.JAVA,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.JAVA)
        )
    }

    @Test
    fun javaSpansCoverKeywordStringComment() {
        val text = "public class Foo // hello"
        val spans = spansForLanguage(text, SyntaxLanguage.JAVA)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "public"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// hello"
            }
        )
        val withString = "public String s = \"hi\""
        val stringSpans = spansForLanguage(withString, SyntaxLanguage.JAVA)
        assertTrue(
            stringSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    withString.substring(it.start, it.end) == "public"
            }
        )
        assertTrue(
            stringSpans.any {
                it.kind == PythonSpanKind.String &&
                    withString.substring(it.start, it.end) == "\"hi\""
            }
        )
    }

    @Test
    fun javaBlockCommentDoesNotNest() {
        // Java block comments do not nest: the first closing mark
        // ends it, and the class after it is dyed.
        val text = "/* a /* b */ class Foo"
        val spans = spansForLanguage(text, SyntaxLanguage.JAVA)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    it.start == 0 && it.end == 12
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "class"
            }
        )
        // An unclosed block comment runs to the end of the file.
        val unclosed = "/* oops class Foo"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.JAVA)
        assertTrue(unclosedSpans.size == 1)
        assertTrue(unclosedSpans[0].kind == PythonSpanKind.Comment)
        assertTrue(unclosedSpans[0].start == 0)
        assertTrue(unclosedSpans[0].end == unclosed.length)
    }

    @Test
    fun javaTripleQuotedTextBlockSpansLines() {
        val text = "\"\"\"a\nb\"\"\" class Foo"
        val spans = spansForLanguage(text, SyntaxLanguage.JAVA)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    it.start == 0 && it.end == 9
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "class"
            }
        )
    }

    @Test
    fun javaEscapedQuoteAndCharLiteral() {
        // An escaped quote does not end the string.
        val text = "String s = \"a\\\"b\" class Foo"
        val spans = spansForLanguage(text, SyntaxLanguage.JAVA)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"a\\\"b\""
            }
        )
        // A char literal is dyed like a string.
        val charText = "char c = 'a'"
        val charSpans = spansForLanguage(charText, SyntaxLanguage.JAVA)
        assertTrue(
            charSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    charText.substring(it.start, it.end) == "char"
            }
        )
        assertTrue(
            charSpans.any {
                it.kind == PythonSpanKind.String &&
                    charText.substring(it.start, it.end) == "'a'"
            }
        )
    }

    @Test
    fun javaAnnotationAndWordBoundary() {
        val text = "@Override public class Foo"
        val spans = spansForLanguage(text, SyntaxLanguage.JAVA)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "@Override"
            }
        )
        // "class" inside "classifier" is not dyed.
        val classifier = "classifier"
        assertTrue(
            spansForLanguage(classifier, SyntaxLanguage.JAVA)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        // A keyword inside a string is not dyed.
        val inString = "\"class\""
        val stringSpans = spansForLanguage(inString, SyntaxLanguage.JAVA)
        assertTrue(stringSpans.size == 1)
        assertTrue(stringSpans[0].kind == PythonSpanKind.String)
    }

    @Test
    fun resolvedLanguageDrivesJavaSpans() {
        val text = "public class Foo"
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("Main.java", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("Main.java", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("notes.txt", SyntaxLanguage.JAVA)
            ).isNotEmpty()
        )
    }
}
